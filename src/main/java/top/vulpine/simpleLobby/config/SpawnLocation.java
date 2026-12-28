package top.vulpine.simpleLobby.config;

import eu.okaeri.configs.OkaeriConfig;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;

/**
 * A location that remembers its world by name.
 *
 * <p>A Bukkit {@link Location} holds the world itself, which does not exist yet if
 * another plugin loads it after this one. Reading the config at that point lost the
 * world, and saving it back wrote the loss to disk.</p>
 */
public class SpawnLocation extends OkaeriConfig {

    public String world;
    public double x;
    public double y;
    public double z;
    public float yaw;
    public float pitch;

    public static SpawnLocation of(final Location location) {

        SpawnLocation spawn = new SpawnLocation();
        spawn.world = location.getWorld().getName();
        spawn.x = location.getX();
        spawn.y = location.getY();
        spawn.z = location.getZ();
        spawn.yaw = location.getYaw();
        spawn.pitch = location.getPitch();

        return spawn;
    }

    /**
     * @return the location, or null if its world is missing or not loaded right now
     */
    public Location resolve() {

        World loaded = world == null ? null : Bukkit.getWorld(world);

        return loaded == null ? null : new Location(loaded, x, y, z, yaw, pitch);
    }
}
