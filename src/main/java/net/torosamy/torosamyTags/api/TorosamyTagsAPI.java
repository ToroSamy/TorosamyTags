package net.torosamy.torosamyTags.api;

import net.torosamy.torosamyCore.config.ConfigFile;
import net.torosamy.torosamyCore.utils.MessageUtil;
import net.torosamy.torosamyTags.TorosamyTags;
import net.torosamy.torosamyTags.tags.Tag;
import net.torosamy.torosamyTags.utils.ConfigUtil;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TorosamyTagsAPI {
    private static final Map<String, Tag> tags = new HashMap<>();

    private static final Map<String, String> players = new HashMap<>();

    public static void setTag(String playerName, String tagName) {
        players.put(playerName, tagName);
    }

    public static void clearTag(@NonNull String playerName) {
        players.remove(playerName);
    }

    public static @Nullable Tag getTag(@NonNull String tagName) {
        return tags.get(tagName);
    }

    public static @Nullable Tag getTag(@NotNull OfflinePlayer player) {
        String tagName = players.get(player.getName());
        if (tagName == null) {
            players.remove(player.getName());
            return null;
        }

        Tag tag = tags.get(tagName);
        if (tag == null) {
            players.remove(player.getName());
            return null;
        }

        return tag;
    }

    public static void load(Player player) {
        YamlConfiguration config = new ConfigFile(TorosamyTags.getInstance(), "player.yml").getConfig();
        String tagName = config.getString(player.getName(), null);
        if (tagName == null) {
            players.remove(player.getName());
            return;
        }
        Tag tag = tags.get(tagName);

        if (tag == null) {
            players.remove(player.getName());
            return;
        }

        players.put(player.getName(), tag.getName());
    }

    public static void save(Player player) {
        ConfigFile configFile = new ConfigFile(TorosamyTags.getInstance(), "player.yml");

        YamlConfiguration config = configFile.getConfig();
        String tagName = players.get(player.getName());

        if (tagName == null || tags.get(tagName) == null) {
            config.set(player.getName(), null);
        } else {
            config.set(player.getName(), tagName);
        }

        configFile.save(config);
    }
    
    public static void loadPlayers() {
        players.clear();
        YamlConfiguration config = new ConfigFile(TorosamyTags.getInstance(), "player.yml").getConfig();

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

    public static void loadTags() {
        tags.clear();
        YamlConfiguration config = new ConfigFile(TorosamyTags.getInstance(), "tags.yml").getConfig();
        for (String it : config.getKeys(false)) {
            ConfigurationSection section = config.getConfigurationSection(it);
            if (section == null) {
                continue;
            }
            tags.put(it, new Tag(section, it));
        }
        Bukkit.getConsoleSender().sendMessage(MessageUtil.component(ConfigUtil.langConfig.loadTagsMessage.replace("%amount%", String.valueOf(tags.size()))));
    }

    public static void save() {
        YamlConfiguration config = new YamlConfiguration();

        for (String it : players.keySet()) {
            config.set(it, players.get(it));
        }

        new ConfigFile(TorosamyTags.getInstance(), "player.yml").save(config);
    }
    public static List<String> tagNames() {
        return tags.keySet().stream().toList();
    }
}
