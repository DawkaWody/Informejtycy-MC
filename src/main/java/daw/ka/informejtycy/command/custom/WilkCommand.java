package daw.ka.informejtycy.command.custom;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.FloatArgumentType;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import daw.ka.informejtycy.entity.CustomEntities;
import daw.ka.informejtycy.entity.custom.boss.alphawolf.AlphaWolfEntity;
import daw.ka.informejtycy.entity.custom.boss.alphawolf.AlphaWolfPhase;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiConsumer;

// /wilk [damage <multiplier> | health set|add <amount>] [targets]
// Without targets it acts on every loaded Alpha Wolf, so bosses already fighting change at once.
public class WilkCommand {
    private static final float MAX_MULTIPLIER = 100.0f;
    private static final float MAX_HEALTH = 1_000_000.0f;

    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(Commands.literal("wilk")
                .requires(Commands.hasPermission(Commands.LEVEL_GAMEMASTERS))
                .executes(ctx -> apply(ctx, false, (wolf, value) -> { }, 0f))
                .then(Commands.literal("damage")
                        .then(withTargets(Commands.argument("multiplier", FloatArgumentType.floatArg(0f, MAX_MULTIPLIER)),
                                "multiplier", (wolf, value) -> wolf.setDamageMultiplier(value))))
                .then(Commands.literal("health")
                        .then(Commands.literal("set")
                                .then(withTargets(Commands.argument("amount", FloatArgumentType.floatArg(1f, MAX_HEALTH)),
                                        "amount", AlphaWolfEntity::setBossHealth)))
                        .then(Commands.literal("add")
                                .then(withTargets(Commands.argument("amount", FloatArgumentType.floatArg(-MAX_HEALTH, MAX_HEALTH)),
                                        "amount", (wolf, value) -> wolf.setBossHealth(
                                                Math.clamp(wolf.getHealth() + value, 1f, MAX_HEALTH)))))));
    }

    private static RequiredArgumentBuilder<CommandSourceStack, Float> withTargets(
            RequiredArgumentBuilder<CommandSourceStack, Float> argument, String name, BiConsumer<AlphaWolfEntity, Float> change) {
        return argument
                .executes(ctx -> apply(ctx, false, change, FloatArgumentType.getFloat(ctx, name)))
                .then(Commands.argument("targets", EntityArgument.entities())
                        .executes(ctx -> apply(ctx, true, change, FloatArgumentType.getFloat(ctx, name))));
    }

    private static int apply(CommandContext<CommandSourceStack> ctx, boolean selected,
                             BiConsumer<AlphaWolfEntity, Float> change, float value) throws CommandSyntaxException {
        List<AlphaWolfEntity> wolves = selected ? selectedWolves(ctx) : loadedWolves(ctx.getSource());
        if (wolves.isEmpty()) {
            ctx.getSource().sendFailure(Component.translatableWithFallback("command.informejtycy.wilk.none", "No loaded Alpha Wolf found"));
            return 0;
        }

        for (AlphaWolfEntity wolf : wolves) {
            change.accept(wolf, value);
            ctx.getSource().sendSuccess(() -> Component.translatableWithFallback("command.informejtycy.wilk.status",
                    "Alpha Wolf at %s (%s): damage x%s, health %s/%s",
                    wolf.blockPosition().toShortString(), wolf.level().dimension().identifier().toString(),
                    format(wolf.getDamageMultiplier()), format(wolf.getHealth()), format(wolf.getMaxHealth())), true);
        }
        return wolves.size();
    }

    private static List<AlphaWolfEntity> loadedWolves(CommandSourceStack source) {
        List<AlphaWolfEntity> wolves = new ArrayList<>();
        for (ServerLevel level : source.getServer().getAllLevels()) {
            wolves.addAll(level.getEntities(CustomEntities.ALPHA_WOLF_BOSS, WilkCommand::alive));
        }
        return wolves;
    }

    private static List<AlphaWolfEntity> selectedWolves(CommandContext<CommandSourceStack> ctx) throws CommandSyntaxException {
        List<AlphaWolfEntity> wolves = new ArrayList<>();
        for (Entity entity : EntityArgument.getEntities(ctx, "targets")) {
            if (entity instanceof AlphaWolfEntity wolf && alive(wolf)) wolves.add(wolf);
        }
        return wolves;
    }

    // A dying boss is mid death animation; changing it would only confuse the reward.
    private static boolean alive(AlphaWolfEntity wolf) {
        return wolf.isAlive() && wolf.getPhase() != AlphaWolfPhase.DEAD;
    }

    private static String format(float value) {
        return value == Math.round(value) ? Integer.toString(Math.round(value)) : String.format(java.util.Locale.ROOT, "%.2f", value);
    }
}
