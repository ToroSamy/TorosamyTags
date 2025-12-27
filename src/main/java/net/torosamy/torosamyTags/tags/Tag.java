package net.torosamy.torosamyTags.tags;

import net.torosamy.torosamyTags.utils.ConfigUtil;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;

public class Tag {
    private final String name;
    
    private final String tag;
    
    private final String permission;
    
    public Tag(ConfigurationSection config, String name) {
        this.name = name;
        
        this.tag = config.getString("tag", ConfigUtil.mainConfig.defaultTagHolder);

        String permission = config.getString("permission", null);
        if (permission == null) {
            permission = ConfigUtil.mainConfig.defaultPermissionPrefix + "." + name;
        }
        this.permission =  permission;
    }
    
    public YamlConfiguration generateConfig() {
        YamlConfiguration config = new YamlConfiguration();
        config.set("name", name);
        config.set(name + ".tag", tag);
        config.set(name + ".permission", permission);
        return config;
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
