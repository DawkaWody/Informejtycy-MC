package daw.ka.informejtycy.item.custom;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public class NewTestamentItem extends Item {
	private static final int COOLDOWN = 200;

	public NewTestamentItem(Properties settings) {
		super(settings);
	}

	@Override
	public InteractionResult interactLivingEntity(ItemStack stack, Player user, LivingEntity entity, InteractionHand hand) {
		if (!(entity instanceof Player target) || target.isSpectator()) return InteractionResult.PASS;
		if (user.getCooldowns().isOnCooldown(stack)) return InteractionResult.FAIL;
		if (!(user.level() instanceof ServerLevel world)) return InteractionResult.SUCCESS;

		Inventory inventory = target.getInventory();
		int slot = world.getRandom().nextInt(Inventory.INVENTORY_SIZE);
		ItemStack replaced = inventory.getItem(slot);
		inventory.setItem(slot, stack.copyWithCount(1));

		if (!replaced.isEmpty()) {
			ItemEntity dropped = target.createItemStackToDrop(replaced, true, false);
			if (dropped != null) world.addFreshEntity(dropped);
		}

		user.getCooldowns().addCooldown(stack, COOLDOWN);
		stack.consume(1, user);
		world.playSound(null, target.getX(), target.getY(), target.getZ(), SoundEvents.BOOK_PAGE_TURN, user.getSoundSource(), 1.0F, 1.0F);

		return InteractionResult.SUCCESS_SERVER;
	}
}
