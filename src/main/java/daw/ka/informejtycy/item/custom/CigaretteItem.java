package daw.ka.informejtycy.item.custom;

import daw.ka.informejtycy.sound.CustomSounds;
import daw.ka.informejtycy.world.dimension.IstanbulDimension;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.NonNull;

public class CigaretteItem extends Item {
    private static final int USE_DURATION = 32;
    // The last ticks of the drag are the exhale, so the smoke cloud is still on screen when the player is pulled away
    private static final int EXHALE_START = 25;
    // The nausea kicks in first and the player is pulled into Istanbul once the world is already spinning
    private static final int TELEPORT_DELAY = 60;
    private static final int NAUSEA_DURATION = 220;

    public CigaretteItem(Properties properties) {
        super(properties);
    }

    @Override
    public @NonNull InteractionResult use(@NonNull Level world, Player user, @NonNull InteractionHand hand) {
        // Already hallucinating, smoking another one does nothing
        if (world.dimension() == IstanbulDimension.LEVEL) return InteractionResult.FAIL;
        if (world instanceof ServerLevel serverWorld && IstanbulDimension.isDisabled(serverWorld)) {
            if (user instanceof ServerPlayer player) sendDisabledMessage(player);
            return InteractionResult.FAIL;
        }

        if (!world.isClientSide()) playSound(world, user, CustomSounds.CIGARETTE_LIGHT);
        user.startUsingItem(hand);
        return InteractionResult.CONSUME;
    }

    @Override
    public void onUseTick(@NonNull Level world, @NonNull LivingEntity user, @NonNull ItemStack stack, int remainingUseDuration) {
        if (!(world instanceof ServerLevel serverWorld)) return;

        int elapsed = USE_DURATION - remainingUseDuration;
        RandomSource random = user.getRandom();
        Vec3 tip = cigaretteTip(user);

        if (elapsed < EXHALE_START) {
            // The ember glows and smoulders while the player takes a drag
            serverWorld.sendParticles(ParticleTypes.SMOKE, tip.x, tip.y, tip.z, 2, 0.02, 0.02, 0.02, 0.01);
            if (elapsed % 3 == 0) serverWorld.sendParticles(ParticleTypes.WHITE_SMOKE, tip.x, tip.y + 0.05, tip.z, 1, 0.02, 0.03, 0.02, 0.01);
            if (random.nextInt(4) == 0) serverWorld.sendParticles(ParticleTypes.SMALL_FLAME, tip.x, tip.y, tip.z, 1, 0.01, 0.01, 0.01, 0.0);
            if (elapsed == 3) playSound(world, user, CustomSounds.CIGARETTE_INHALE);
            if (elapsed % 6 == 0) playSound(world, user, CustomSounds.CIGARETTE_CRACKLE);
            return;
        }

        if (elapsed == EXHALE_START) playSound(world, user, CustomSounds.CIGARETTE_EXHALE);
        // A cloud blown out of the mouth, drifting forward into the player's view
        Vec3 look = user.getLookAngle();
        Vec3 mouth = user.getEyePosition().add(look.scale(0.3)).add(0.0, -0.15, 0.0);
        for (int i = 0; i < 4; i++) {
            Vec3 drift = look.scale(0.08 + random.nextDouble() * 0.06)
                    .add(random.nextGaussian() * 0.015, 0.01 + random.nextDouble() * 0.015, random.nextGaussian() * 0.015);
            serverWorld.sendParticles(i % 2 == 0 ? ParticleTypes.CAMPFIRE_COSY_SMOKE : ParticleTypes.WHITE_SMOKE,
                    mouth.x, mouth.y, mouth.z, 0, drift.x, drift.y, drift.z, 1.0);
        }
    }

    @Override
    public @NonNull ItemStack finishUsingItem(@NonNull ItemStack stack, @NonNull Level world, @NonNull LivingEntity user) {
        if (world instanceof ServerLevel serverWorld && user instanceof ServerPlayer player) {
            // The rule may have been switched on while the player was smoking
            if (IstanbulDimension.isDisabled(serverWorld)) {
                sendDisabledMessage(player);
                return stack;
            }

            Vec3 eyes = user.getEyePosition();
            serverWorld.sendParticles(ParticleTypes.CAMPFIRE_COSY_SMOKE, eyes.x, eyes.y - 0.2, eyes.z, 10, 0.25, 0.15, 0.25, 0.01);

            stack.consume(1, player);
            player.addEffect(new MobEffectInstance(MobEffects.NAUSEA, NAUSEA_DURATION, 0));
            IstanbulDimension.enterAfter(player, TELEPORT_DELAY);
        }
        return stack;
    }

    @Override
    public int getUseDuration(@NonNull ItemStack stack, @NonNull LivingEntity user) {
        return USE_DURATION;
    }

    @Override
    public @NonNull ItemUseAnimation getUseAnimation(@NonNull ItemStack stack) {
        return ItemUseAnimation.TOOT_HORN;
    }

    /** Roughly where the lit end sits while the cigarette is held up to the mouth, on the side of the hand holding it. */
    private static Vec3 cigaretteTip(LivingEntity user) {
        HumanoidArm arm = user.getUsedItemHand() == InteractionHand.MAIN_HAND ? user.getMainArm() : user.getMainArm().getOpposite();
        Vec3 look = user.getLookAngle();
        Vec3 right = look.cross(new Vec3(0.0, 1.0, 0.0)).normalize().scale(arm == HumanoidArm.RIGHT ? 1.0 : -1.0);
        return user.getEyePosition().add(look.scale(0.5)).add(right.scale(0.2)).add(0.0, -0.05, 0.0);
    }

    private static void sendDisabledMessage(ServerPlayer player) {
        player.sendOverlayMessage(Component.translatable("message.informejtycy.istanbul_disabled"));
    }

    private static void playSound(Level world, LivingEntity user, SoundEvent sound) {
        world.playSound(null, user.getX(), user.getY(), user.getZ(), sound, user.getSoundSource(), 1.0F, 0.95F + user.getRandom().nextFloat() * 0.1F);
    }
}
