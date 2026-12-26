package net.torosamy.torosamyTags.commands;

import net.torosamy.torosamyCore.utils.MessageUtil;
import net.torosamy.torosamyTags.api.TorosamyTagsAPI;
import net.torosamy.torosamyTags.utils.ConfigUtil;
import org.bukkit.command.CommandSender;
import org.incendo.cloud.annotations.Command;
import org.incendo.cloud.annotations.CommandDescription;
import org.incendo.cloud.annotations.Permission;

public class AdminCommand {
    @Command(value = "tags reload")
    @Permission("torosamytags.reload")
    @CommandDescription("重载TorosamyTags配置文件")
    public void reloadConfig(CommandSender sender) {
        ConfigUtil.reloadConfig();

        TorosamyTagsAPI.loadTags();
        TorosamyTagsAPI.loadPlayers();
        
        sender.sendMessage(MessageUtil.component(ConfigUtil.langConfig.reloadMessage));
    }
}
