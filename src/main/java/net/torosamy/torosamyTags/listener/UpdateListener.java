package net.torosamy.torosamyTags.listener;


import net.torosamy.torosamyTags.api.TorosamyTagsAPI;
import net.torosamy.torosamyTags.utils.ConfigUtil;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;

public class UpdateListener implements Listener {
    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        if (ConfigUtil.mainConfig.joinRefresh) {
            TorosamyTagsAPI.loadPlayer(event.getPlayer().getName());
        }
        
    }
    
    @EventHandler
    public void onLeave(PlayerQuitEvent event) {
        if (ConfigUtil.mainConfig.quitRefresh) {
            TorosamyTagsAPI.savePlayer(event.getPlayer().getName());
        }
    }
}
