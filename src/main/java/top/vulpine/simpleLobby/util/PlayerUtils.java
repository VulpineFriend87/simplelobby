package top.vulpine.simpleLobby.util;

import org.bukkit.Location;
import org.bukkit.entity.Player;
import top.vulpine.simpleLobby.SimpleLobby;
import top.vulpine.simpleLobby.config.SpawnLocation;
import top.vulpine.commons.log.Logger;

/**
 * Utility class for player-related operations in the SimpleLobby plugin.
 */
public class PlayerUtils {

    /**
     * Finds the spawn location, logging why if there is none to use.
     *
     * @param plugin The SimpleLobby plugin instance.
     * @return the spawn, or null if it is not set or its world is not loaded
     */
    public static Location resolveSpawn(SimpleLobby plugin) {

        SpawnLocation spawn = plugin.getConfiguration().spawn.location;

        if (spawn == null || spawn.world == null) {
            Logger.warn("The spawn location is not set. Use '/sl setspawn' to set it.");
            return null;
        }

        Location location = spawn.resolve();

        if (location == null) {
            Logger.warn("The spawn is in world '" + spawn.world + "', which is not loaded.");
        }

        return location;
    }

    /**
     * Teleports a player to the spawn location defined in the plugin's configuration.
     *
     * @param plugin The SimpleLobby plugin instance.
     * @param player The player to teleport.
     * @return false if there is no usable spawn to teleport to
     */
    public static boolean teleportPlayer(SimpleLobby plugin, Player player) {

        Location spawn = resolveSpawn(plugin);

        if (spawn == null) {
            Logger.warn("Skipping spawn teleport for " + player.getName() + ".");
            return false;
        }

        plugin.getScheduler().teleportAsync(player, spawn);

        Logger.debug("Teleported player " + player.getName() + " to spawn at " + spawn.getWorld().getName() + " (" +
                spawn.getX() + ", " + spawn.getY() + ", " + spawn.getZ() + ")");

        return true;
    }

}
