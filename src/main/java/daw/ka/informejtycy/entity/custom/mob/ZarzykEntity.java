package daw.ka.informejtycy.entity.custom.mob;

import daw.ka.informejtycy.entity.CustomEntities;
import daw.ka.informejtycy.item.CustomItems;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityReference;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.NeutralMob;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.sheep.Sheep;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.npc.villager.Villager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

public class ZarzykEntity extends Animal implements NeutralMob {
    public static final int MAX_HEALTH = 10;
    public static final int ATTACK_DAMAGE = 12;
    public static final int KNOCKBACK_STRENGTH = 2;
    public static final double FOLLOW_RANGE = 20f;
    public static final double SCALE = 0.45f;
    public static final double MOVEMENT_SPEED = 0.4f;
    public static final double ANGRY_MOVEMENT_SPEED = 0.67f;

    private static final byte STATUS_ATTACK = 116;

    private static final TargetingConditions.Selector ENTITY_IS_CHILD =
            (entity, _) -> entity.isBaby();

    public final AnimationState idleAnimationState = new AnimationState();
    public final AnimationState attackAnimationState = new AnimationState();
    public final AnimationState walkAnimationState = new AnimationState();

    private static final int idleAnimationDuration = 20;
    private static final int walkAnimationDuration = 20;
    private static final int breedingAnimationInterval = 8;
    private static final double breedingAnimationRange = 3.0;

   private long persistentAngerEndTime;
   private @Nullable EntityReference<LivingEntity> persistentAngerTarget;

    private long idleAnimationTimer = -1;
    private long walkAnimationTimer = -1;

    public ZarzykEntity(final EntityType<? extends ZarzykEntity> type, final Level level) {
        super(type, level);
        this.setPersistenceRequired();
        this.startPersistentAngerTimer();
        this.refreshDimensions();
    }
    
    public @Nullable AgeableMob getBreedOffspring(final @NonNull ServerLevel level, final @NonNull AgeableMob partner) {
        return CustomEntities.ZARZYK.create(level, EntitySpawnReason.BREEDING);
    }

    @Override
    public void finalizeSpawnChildFromBreeding(final @NonNull ServerLevel level, final @NonNull Animal partner, final @NonNull AgeableMob baby) {
        super.finalizeSpawnChildFromBreeding(level, partner, baby);
        if (this.random.nextFloat() < 0.25f)
            level.addFreshEntity(new ItemEntity(level, this.getX(), this.getY(), this.getZ(), new ItemStack(CustomItems.NEW_TESTAMENT)));
        int gold = this.random.nextInt(5);
        if (gold > 0)
            level.addFreshEntity(new ItemEntity(level, this.getX(), this.getY(), this.getZ(), new ItemStack(Items.GOLD_INGOT, gold)));
    }

    public boolean isFood(final ItemStack itemStack) {
        return itemStack.is(CustomItems.LIGHT_FOOD);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new BreedGoal(this, ANGRY_MOVEMENT_SPEED));
        this.goalSelector.addGoal(2, new MeleeAttackGoal(this, ANGRY_MOVEMENT_SPEED, false));
        this.goalSelector.addGoal(7, new RandomStrollGoal(this, MOVEMENT_SPEED));
        this.goalSelector.addGoal(8, new LookAtPlayerGoal(this, Player.class, 10f));
        this.goalSelector.addGoal(8, new RandomLookAroundGoal(this));
        this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, Player.class, true));
        this.targetSelector.addGoal(4, new NearestAttackableTargetGoal<>(this, Sheep.class, true, true));
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Villager.class, 0, false, false, ENTITY_IS_CHILD));
    }

    @Override
    public void setTarget(@Nullable LivingEntity target) {
        super.setTarget(this.isBaby() ? null : target);
    }

    @Override
    public void tick() {
        super.tick();

        if (this.level().isClientSide()) {
            if (isMoving()) {
                this.idleAnimationState.stop();
                this.idleAnimationTimer = -1;

                if (this.walkAnimationTimer <= 0) {
                    this.walkAnimationTimer = walkAnimationDuration;
                    this.walkAnimationState.start(this.tickCount);
                } else {
                    this.walkAnimationTimer--;
                }
            }
            else {
                this.walkAnimationState.stop();
                this.walkAnimationTimer = -1;

                if (this.idleAnimationTimer <= 0) {
                    this.idleAnimationTimer = idleAnimationDuration;
                    this.idleAnimationState.start(this.tickCount);
                } else {
                    this.idleAnimationTimer--;
                }
            }
        }
        else if (this.tickCount % breedingAnimationInterval == 0 && this.isInLove() && hasMateNearby()) {
            this.level().broadcastEntityEvent(this, STATUS_ATTACK);
        }
    }

    private boolean hasMateNearby() {
        return !this.level().getEntitiesOfClass(ZarzykEntity.class, this.getBoundingBox().inflate(breedingAnimationRange),
                this::canMate).isEmpty();
    }

    @Override
    public void handleEntityEvent(byte status) {
        super.handleEntityEvent(status);

        if (status == STATUS_ATTACK)
            this.attackAnimationState.start(this.tickCount);
    }

    @Override
    public boolean doHurtTarget(ServerLevel world, @NonNull Entity target) {
        world.broadcastEntityEvent(this, STATUS_ATTACK);
        boolean bl = super.doHurtTarget(world, target);
        if (bl && target instanceof Player && this.random.nextBoolean()) {
            this.spawnAtLocation(world, new ItemStack(CustomItems.ZARZYK_GEL));
        }
        return bl;
    }

    @Override
    protected void dropFromLootTable(@NonNull ServerLevel world, @NonNull DamageSource damageSource, boolean causedByPlayer) {
        this.spawnAtLocation(world, new ItemStack(Items.RABBIT_FOOT));
        super.dropFromLootTable(world, damageSource, causedByPlayer);
    }

    private boolean isMoving() {
        return this.getDeltaMovement().horizontalDistanceSqr() >= 0.00002;
    }

    @Override
    public boolean requiresCustomPersistence() {
        return true;
    }

    public void startPersistentAngerTimer() {
        this.setTimeToRemainAngry(Long.MAX_VALUE);
    }

    public void setPersistentAngerEndTime(final long endTime) {
        this.persistentAngerEndTime = endTime;
    }

    public long getPersistentAngerEndTime() {
        return this.persistentAngerEndTime;
    }

    public void setPersistentAngerTarget(final @Nullable EntityReference<LivingEntity> persistentAngerTarget) {
        this.persistentAngerTarget = persistentAngerTarget;
    }

    public @Nullable EntityReference<LivingEntity> getPersistentAngerTarget() {
        return this.persistentAngerTarget;
    }

    public static AttributeSupplier.Builder createZarzykAttributes() {
        return Animal.createAnimalAttributes()
                .add(Attributes.MAX_HEALTH, MAX_HEALTH)
                .add(Attributes.ATTACK_DAMAGE, ATTACK_DAMAGE)
                .add(Attributes.ATTACK_KNOCKBACK, KNOCKBACK_STRENGTH)
                .add(Attributes.FOLLOW_RANGE, FOLLOW_RANGE)
                .add(Attributes.SCALE, SCALE)
                .add(Attributes.MOVEMENT_SPEED, MOVEMENT_SPEED);
    }
}
