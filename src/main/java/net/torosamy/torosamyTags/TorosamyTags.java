package net.torosamy.torosamyTags;

import net.torosamy.torosamyCore.utils.MessageUtil;
import net.torosamy.torosamyTags.api.TagPlaceholderAPI;
import net.torosamy.torosamyTags.api.TorosamyTagsAPI;
import net.torosamy.torosamyTags.scheduler.PowerTask;
import net.torosamy.torosamyTags.utils.CommandUtil;
import net.torosamy.torosamyTags.utils.ConfigUtil;
import net.torosamy.torosamyTags.utils.ListenerUtil;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

public final class TorosamyTags extends JavaPlugin {
    public static TorosamyTags instance;

    public static final TagPlaceholderAPI TAG_PLACEHOLDER_API = new TagPlaceholderAPI();
    
    @Override
    public void onEnable() {
        instance = this;
        ConfigUtil.initConfig();
        ConfigUtil.reloadConfig();
        CommandUtil.registerCommand();
        TorosamyTagsAPI.loadTags();
        TorosamyTagsAPI.loadPlayers();
        ListenerUtil.registerListener();
        TAG_PLACEHOLDER_API.register();
        new PowerTask().runTaskTimer(this, 0L, 20L);
        
        Bukkit.getConsoleSender().sendMessage(MessageUtil.format("&b[服务器娘]&a插件 &eTorosamyTags &a成功开启喵~"));
    }

    @Override
    public void onDisable() {
        ConfigUtil.saveConfig();
        TorosamyTagsAPI.savePlayers();
        TAG_PLACEHOLDER_API.unregister();
        Bukkit.getConsoleSender().sendMessage(MessageUtil.format("&b[服务器娘]&c插件 &eTorosamyTags &c成功关闭喵~"));
        Bukkit.getConsoleSender().sendMessage(MessageUtil.format("&b[服务器娘]&c作者 &eTorosamy|yweiyang"));
    }
}
