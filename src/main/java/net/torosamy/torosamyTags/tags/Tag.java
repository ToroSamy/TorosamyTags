package net.torosamy.torosamyTags.tags;

import net.torosamy.torosamyCore.api.TorosamyCoreAPI;
import net.torosamy.torosamyTags.utils.ConfigUtil;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Tag {
    private final String name;
    
    private final String tag;
    
    private final String permission;
    
    private final List<String> commands = new ArrayList<>();
    
    private final Map<String, List<String>> denyCommands = new HashMap<>();

    private final Map<String, String> holders = new HashMap<>();
    
    public Tag(ConfigurationSection config, String name) {
        this.name = name;
        
        this.tag = config.getString("tag", ConfigUtil.mainConfig.defaultTagHolder);

        String permission = config.getString("permission", null);
        if (permission == null) {
            permission = ConfigUtil.mainConfig.defaultPermissionPrefix + "." + name;
        }
        this.permission =  permission;
        
        this.commands.addAll(config.getStringList("commands"));

        ConfigurationSection denySection = config.getConfigurationSection("denyCommands");
        if (denySection != null) {
            for (String key : denySection.getKeys(false)) {
                this.denyCommands.put(key, denySection.getStringList(key));
            }
        }

        ConfigurationSection holderSection = config.getConfigurationSection("holders");
        if (holderSection != null) {
            for (String key : holderSection.getKeys(false)) {
                String value = holderSection.getString(key, null);
                if (value != null) {
                    holders.put(key, value);
                }
            }
        }

    }
    
    public YamlConfiguration generateConfig() {
        YamlConfiguration config = new YamlConfiguration();
        config.set("name", name);
        config.set(name + ".tag", tag);
        config.set(name + ".permission", permission);
        return config;
    }
    
    public void execute(Player target) {
        TorosamyCoreAPI.runScripts(target, commands, denyCommands, holders);
    }

    public String getName() {
        return name;
    }

    public String getTag() {
        return tag;
    }

    public String getPermission() {
        return permission;
    }
}
