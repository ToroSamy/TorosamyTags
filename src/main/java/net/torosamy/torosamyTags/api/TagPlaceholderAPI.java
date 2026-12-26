package net.torosamy.torosamyTags.api;

import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import net.torosamy.torosamyCore.item.data.ToolData;
import net.torosamy.torosamyTags.TorosamyTags;
import net.torosamy.torosamyTags.tags.Tag;
import net.torosamy.torosamyTags.utils.ConfigUtil;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

public class TagPlaceholderAPI extends PlaceholderExpansion {
    @Override
    public @NonNull String getIdentifier() {
        return "deluxetags";
    }
 
    @Override
    public @NonNull String getAuthor() {
        return "Torosamy";
    }

    @Override
    public @NonNull String getVersion() {
        return TorosamyTags.getInstance().getDescription().getVersion();
    }

    @Override
    public @Nullable String onRequest(OfflinePlayer player, @NonNull String params) {
        if ("tag".equals(params)) {
            Tag tag = TorosamyTagsAPI.getTag(player);
            if (tag == null) {
                return ConfigUtil.mainConfig.notSetHolder;
            }
            return tag.getTag();
        }
        return null;
    }

    @Override
    public @Nullable String onPlaceholderRequest(Player player, @NonNull String params) {
        return onRequest(player, params);
    }
}
