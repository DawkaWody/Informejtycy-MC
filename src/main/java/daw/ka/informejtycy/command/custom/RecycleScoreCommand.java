package daw.ka.informejtycy.command.custom;

import com.mojang.brigadier.context.CommandContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.TextColor;
import net.minecraft.server.level.ServerPlayer;

import java.util.concurrent.atomic.AtomicInteger;

public class RecycleScoreCommand {

    public static int execute(CommandContext<CommandSourceStack> context) {
        ServerPlayer player = context.getSource().getPlayer();
        return execute(context, player);
    }

    public static int execute(CommandContext<CommandSourceStack> context, ServerPlayer player) {
        ServerPlayer sender = context.getSource().getPlayer();
        if (player == null || sender == null) return 0;

        long score = RecycleScoreData.get(context.getSource().getServer()).getScore(player.getUUID());
        sender.sendSystemMessage(Component.translatable("command.informejtycy.recycle_score.player", player.getName().getString(), score));
        return 1;
    }

    public static int top(CommandContext<CommandSourceStack> context) {
        ServerPlayer sender = context.getSource().getPlayer();
        if (sender == null) return 0;

        MutableComponent topScores = Component.empty();
        topScores.append(Component.translatable("command.informejtycy.recycle_score.header"));
        topScores.append(Component.literal("\n"));
        AtomicInteger a = new AtomicInteger(1);
        RecycleScoreData data = RecycleScoreData.get(context.getSource().getServer());
        data.scores().entrySet().stream()
                .sorted((e1, e2) -> Long.compare(e2.getValue(), e1.getValue()))
                .limit(5)
                .forEach(entry -> {
                    int place = a.getAndIncrement();
                    MutableComponent line = Component.literal(place + ". " + data.name(entry.getKey()) + " -> [" + entry.getValue() + "]\n");

                    if (place == 1) {
                        line.withStyle(style -> style.withColor(TextColor.GOLD));
                    } else if (place == 2) {
                        line.withStyle(style -> style.withColor(TextColor.fromRgb(0xC0C0C0)));
                    } else if (place == 3) {
                        line.withStyle(style -> style.withColor(TextColor.fromRgb(0xCD7F32)));
                    }

                    topScores.append(line);
                });

        sender.sendSystemMessage(topScores);
        return 1;
    }

    public static void incrementScore(ServerPlayer player) {
        RecycleScoreData.get(player.level().getServer()).increment(player.getUUID(), player.getName().getString());
    }
}
