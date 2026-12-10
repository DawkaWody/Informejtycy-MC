package daw.ka.informejtycy.item.custom;

import daw.ka.informejtycy.InformejtycyRegistry;
import daw.ka.informejtycy.entity.custom.boss.ZmysioEntity;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.advancements.AdvancementProgress;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class NewTestamentItem extends Item {
	private static final int COOLDOWN = 200;

	public NewTestamentItem(Properties settings) {
		super(settings);
	}

	@Override
	public InteractionResult interactLivingEntity(ItemStack stack, Player user, LivingEntity entity, InteractionHand hand) {
		if (user.getCooldowns().isOnCooldown(stack)) return InteractionResult.FAIL;
		if (!(user.level() instanceof ServerLevel world)) return InteractionResult.SUCCESS;

		if (entity instanceof Player target) interactPlayer(target, world, stack);
		else if (entity instanceof ZmysioEntity target) interactZmysio(target, user, world);
		else return InteractionResult.PASS;

		user.getCooldowns().addCooldown(stack, COOLDOWN);
		stack.consume(1, user);
		world.playSound(null, user.getX(), user.getY(), user.getZ(), SoundEvents.BOOK_PAGE_TURN, user.getSoundSource(), 1.0F, 1.0F);

		return InteractionResult.SUCCESS_SERVER;
	}

	private void interactPlayer(Player target, ServerLevel world, ItemStack stack) {
		Inventory inventory = target.getInventory();
		int slot = world.getRandom().nextInt(Inventory.INVENTORY_SIZE);
		ItemStack replaced = inventory.getItem(slot);
		inventory.setItem(slot, stack.copyWithCount(1));

		if (!replaced.isEmpty()) {
			ItemEntity dropped = target.createItemStackToDrop(replaced, true, false);
			if (dropped != null) world.addFreshEntity(dropped);
		}
	}

	private void interactZmysio(ZmysioEntity target, Player user, ServerLevel world) {
		if (!world.getRandom().nextBoolean()) return;
		ItemEntity dropped = target.createItemStackToDrop(new ItemStack(Items.TOTEM_OF_UNDYING, 1), true, false);
		if (dropped != null) world.addFreshEntity(dropped);
		AdvancementHolder advancement = world.getServer().getAdvancements()
				.get(InformejtycyRegistry.id("use_testament_on_zmysio"));
		if (advancement == null) return;

		ServerPlayer player = (ServerPlayer) user;
		AdvancementProgress progress = player.getAdvancements().getOrStartProgress(advancement);
		for (String criterion : progress.getRemainingCriteria()) {
			player.getAdvancements().award(advancement, criterion);
		}
	}
}
