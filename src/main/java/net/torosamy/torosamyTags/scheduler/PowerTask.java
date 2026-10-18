package net.torosamy.torosamyTags.scheduler;

import net.torosamy.torosamyTags.api.TorosamyTagsAPI;
import net.torosamy.torosamyTags.tags.Tag;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

public class PowerTask extends BukkitRunnable {
    @Override
    public void run() {
        for (Player player : Bukkit.getOnlinePlayers()) {
            Tag tag = TorosamyTagsAPI.getTag(player.getName());
            
            if (tag == null) {
                continue;
            }
            
            tag.execute(player);
        }
    }
}
