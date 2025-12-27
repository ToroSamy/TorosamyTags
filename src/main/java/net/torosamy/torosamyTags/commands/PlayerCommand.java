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
    @Permission("torosamytags.set")
    @CommandDescription("佩戴成就")
    public void setTag(CommandSender sender, @Argument("tag") String tagName, @Argument("player") Player player) {
        Tag tag = TorosamyTagsAPI.getTag(tagName);

        if (tag == null) {
            sender.sendMessage(MessageUtil.format(ConfigUtil.langConfig.tagNotFound));
            return;
        }
        
        if (!player.hasPermission(tag.getPermission())) {
            sender.sendMessage(MessageUtil.format(ConfigUtil.langConfig.refuseSetTag));
            return;
        }

        String oldHolder = TorosamyTagsAPI.getHolder(player.getName());

        TorosamyTagsAPI.setTag(player.getName(), tagName);

        Component component = MessageUtil.component(
                ConfigUtil.langConfig.setTagSuccessful
                        .replaceAll("%old_tag%", oldHolder)
                        .replaceAll("%new_tag%", tag.getTag())
        );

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
        String oldHolder = TorosamyTagsAPI.getHolder(player.getName());
        
        String newHolder = ConfigUtil.mainConfig.notSetHolder;
        
        TorosamyTagsAPI.clearTag(player.getName());
        
        Component component = MessageUtil.component(
                ConfigUtil.langConfig.setTagSuccessful
                        .replaceAll("%old_tag%", oldHolder)
                        .replaceAll("%new_tag%", newHolder)
        );

        sender.sendMessage(component);

        if (!sender.getName().equals(player.getName())) {
            player.sendMessage(component);
        }
    }
}
