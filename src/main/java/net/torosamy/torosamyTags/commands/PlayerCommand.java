package net.torosamy.torosamyTags.commands;

import net.kyori.adventure.text.Component;
import net.torosamy.torosamyCore.utils.MessageUtil;
import net.torosamy.torosamyTags.api.TorosamyTagsAPI;
import net.torosamy.torosamyTags.tags.Tag;
import net.torosamy.torosamyTags.utils.ConfigUtil;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.incendo.cloud.annotations.*;
import org.incendo.cloud.annotations.suggestion.Suggestions;
import org.incendo.cloud.context.CommandContext;
import org.incendo.cloud.context.CommandInput;

import java.util.List;

public class PlayerCommand {
    @Command(value = "tags set <tag> <player> [force]")
    @Permission("torosamytags.set.other")
    @CommandDescription("佩戴成就")
    public void setTag(CommandSender sender, @Argument(value = "tag", suggestions = "tag") String tagName, @Argument("player") Player player, @Argument("force")@Default("false") Boolean force) {
        Tag newTag = TorosamyTagsAPI.getTag(tagName);
        if (newTag == null) {
            sender.sendMessage(MessageUtil.component(ConfigUtil.langConfig.tagNotFound));
            return;
        }

        if (!force && !player.hasPermission(newTag.getPermission())) {
            sender.sendMessage(MessageUtil.component(ConfigUtil.langConfig.refuseSetTag));
            return;
        }

        Tag oldTag = TorosamyTagsAPI.getTag(player);

        String oldHolder = oldTag == null ? ConfigUtil.mainConfig.notSetHolder : oldTag.getTag();

        TorosamyTagsAPI.setTag(player.getName(), tagName);

        String message = ConfigUtil.langConfig.setTagSuccessful
                .replace("%old_tag%", oldHolder)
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
    public void setTag(Player sender, @Argument(value = "tag", suggestions = "tag") String tagName) {
        setTag(sender, tagName, sender, false);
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

    @Suggestions("tag")
    public List<String> tags(CommandContext<CommandSender> context, CommandInput input) {
        return TorosamyTagsAPI.tagNames();
    }
}
