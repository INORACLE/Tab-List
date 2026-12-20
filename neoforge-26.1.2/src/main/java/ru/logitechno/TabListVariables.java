package ru.logitechno;

import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;

public class TabListVariables {
    public static String tablistChars(String text, ServerPlayer player, MinecraftServer server) {
        if (server == null) return text;

        String result = text;
        result = result.replace("#TPS", format(getTPS(server)));
        result = result.replace("#MSPT", format(getMSPT(server)));
        result = result.replace("#PLAYERCOUNT", Integer.toString(getPlayerCount(server)));
        result = result.replace("#PING", Integer.toString(getPlayerPing(player)));
        result = result.replace("#N", "\n");
        result = result.replace("&", "\u00a7");
        return result;
    }

    private static String format(double value) {
        return String.valueOf(Math.round(value * 10.0) / 10.0);
    }

    /**
     * Rolling average tick duration, in milliseconds, over the last 100 ticks.
     * Vanilla clamps the reported value to 20 TPS worth of work; anything above that shows up in MSPT.
     */
    private static double getTPS(MinecraftServer server) {
        double mspt = getMSPT(server);
        if (mspt <= 0.0) return 20.0;
        return Math.min(20.0, 1000.0 / mspt);
    }

    private static double getMSPT(MinecraftServer server) {
        return server.getAverageTickTimeNanos() / 1_000_000.0;
    }

    private static int getPlayerCount(MinecraftServer server) {
        return server.getPlayerList().getPlayerCount();
    }

    private static int getPlayerPing(ServerPlayer player) {
        return player.connection.latency();
    }
}
