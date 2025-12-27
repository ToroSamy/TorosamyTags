package net.torosamy.torosamyTags.api;

import net.torosamy.torosamyCore.config.ConfigFile;
import net.torosamy.torosamyCore.utils.MessageUtil;
import net.torosamy.torosamyTags.TorosamyTags;
import net.torosamy.torosamyTags.tags.Tag;
import net.torosamy.torosamyTags.utils.ConfigUtil;
import org.bukkit.Bukkit;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class TorosamyTagsAPI {
    private static final Map<String, Tag> tags = new HashMap<>();
    
    private static final ConfigFile tagConfigFile = new ConfigFile(TorosamyTags.instance, "tags.yml");
    
    private static final Map<String, String> players = new HashMap<>();
    
    private static final ConfigFile playerConfigFile = new ConfigFile(TorosamyTags.instance, "player.yml");
    
    public static void setTag(String playerName, String tagName) {
        players.put(playerName, tagName);
    }
    
    public static Tag getTag(String tagName) {
        return tags.get(tagName);
    }
    
    public static void clearTag(String playerName) {
        players.remove(playerName);
    }
    
    public static void loadPlayer(String playerName) {
        YamlConfiguration config = playerConfigFile.getConfig();
        String tagName = config.getString(playerName);
        if (tagName == null) {
            players.remove(playerName);
            return;
        }
        Tag tag = tags.get(tagName);
        
        if (tag == null) {
            players.remove(playerName);
            return;
        }

        players.put(playerName, tag.getName());
    }

    public static void savePlayer(String playerName) {
        YamlConfiguration config = playerConfigFile.getConfig();
        String tagName = players.get(playerName);
        
        if (tagName == null || tags.get(tagName) == null) {
            config.set(playerName, null);
        } else {
            config.set(playerName, tagName);
        }

        File file = playerConfigFile.getFile();
        try {
            config.save(file);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    
    public static String getHolder(String playerName) {
        String tagName = players.get(playerName);

        if (tagName == null) {
            return ConfigUtil.mainConfig.notSetHolder;
        }
        
        Tag tag = tags.get(tagName);
        if (tag == null) {
            players.remove(playerName);
            return ConfigUtil.mainConfig.notSetHolder;
        }
        
        return tag.getTag();
    }
    
    public static void loadPlayers() {
        players.clear();
        YamlConfiguration config = playerConfigFile.getConfig();

        for (String it : config.getKeys(false)) {
            String name = config.getString(it, null);
            if (name == null) {
                continue;
            }

            Tag tag = tags.get(name);
            if (tag == null) {
                continue;
            }
            
            players.put(it, name);
        }
    }

    public static void savePlayers() {
        YamlConfiguration config = playerConfigFile.getConfig();

        for (String it : players.keySet()) {
            config.set(it, players.get(it));
        }
        
        File file = playerConfigFile.getFile();
        try {
            config.save(file);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    
    public static void loadTags() {
        tags.clear();
        YamlConfiguration config = tagConfigFile.getConfig();
        for (String it : config.getKeys(false)) {
            tags.put(it, new Tag(config.getConfigurationSection(it), it));
        }
        Bukkit.getConsoleSender().sendMessage(MessageUtil.format(ConfigUtil.langConfig.loadTagsMessage.replace("%amount%", String.valueOf(tags.size()))));
    }
    
    public static void saveItems() {
        YamlConfiguration config = tagConfigFile.getConfig();
        
        for (Tag tag : tags.values()) {
            config.set(tag.getName(), tag.generateConfig());
        }
        
        File file = tagConfigFile.getFile();
        try {
            config.save(file);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
