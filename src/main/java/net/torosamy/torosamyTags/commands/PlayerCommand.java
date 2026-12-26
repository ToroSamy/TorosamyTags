package net.torosamy.torosamyTags.commands;

import net.kyori.adventure.text.Component;
import net.torosamy.torosamyCore.utils.MessageUtil;
import net.torosamy.torosamyTags.api.TorosamyTagsAPI;
import net.torosamy.torosamyTags.tags.Tag;
import net.torosamy.torosamyTags.utils.ConfigUtil;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.incendo.cloud.annotations.Argument;
import org.incendo.cloud.annotations.Command;
import org.incendo.cloud.annotations.CommandDescription;
import org.incendo.cloud.annotations.Permission;

public class PlayerCommand {
    @Command(value = "tags set <tag> <player>")
    @Permission("torosamytags.set.other")
    @CommandDescription("佩戴成就")
    public void setTag(CommandSender sender, @Argument("tag") String tagName, @Argument("player") Player player) {
        Tag newTag = TorosamyTagsAPI.getTag(tagName);
        Tag oldTag = TorosamyTagsAPI.getTag(player);

        if (newTag == null || oldTag == null) {
            sender.sendMessage(MessageUtil.component(ConfigUtil.langConfig.tagNotFound));
            return;
        }
        
        if (!player.hasPermission(newTag.getPermission())) {
            sender.sendMessage(MessageUtil.component(ConfigUtil.langConfig.refuseSetTag));
            return;
        }


        TorosamyTagsAPI.setTag(player.getName(), tagName);

        String message = ConfigUtil.langConfig.setTagSuccessful
                .replace("%old_tag%", oldTag.getTag())
                .replace("%new_tag%", newTag.getTag());


        Component component = MessageUtil.component(message);
        sender.sendMessage(component);
        if (!sender.getName().equals(player.getName())) {
            player.sendMessage(component);
        }
    }
    
    @Command(value = "tags set <tag>")
    @Permission("torosamytags.set")
    @CommandDescription("佩戴成就")
    public void setTag(Player sender, @Argument("tag") String tagName) {
        setTag(sender, tagName, sender);
    }

    @Command(value = "tags clear <player>")
    @Permission("torosamytags.clear")
    @CommandDescription("卸载成就")
    public void clearTag(CommandSender sender, @Argument("player") Player player) {
        Tag oldTag = TorosamyTagsAPI.getTag(player);

        String oldHolder = oldTag == null ? ConfigUtil.mainConfig.notSetHolder : oldTag.getTag();

        TorosamyTagsAPI.clearTag(player.getName());

        String message = ConfigUtil.langConfig.setTagSuccessful
                .replace("%old_tag%", oldHolder)
                .replace("%new_tag%", ConfigUtil.mainConfig.notSetHolder);

        Component component = MessageUtil.component(message);
        sender.sendMessage(component);
        if (!sender.getName().equals(player.getName())) {
            player.sendMessage(component);
        }
    }
}
