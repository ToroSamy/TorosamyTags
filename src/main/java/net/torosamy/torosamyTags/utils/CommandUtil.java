package net.torosamy.torosamyTags.utils;


import net.torosamy.torosamyCore.commands.CommandManager;
import net.torosamy.torosamyTags.TorosamyTags;
import net.torosamy.torosamyTags.commands.AdminCommand;
import net.torosamy.torosamyTags.commands.PlayerCommand;

public class CommandUtil {
    private static final CommandManager commandManager = new CommandManager(TorosamyTags.getInstance());

    public static final AdminCommand ADMIN_COMMAND = new AdminCommand();
    public static final PlayerCommand PLAYER_COMMAND = new PlayerCommand();

    public static void registerCommand() {
        commandManager.annotationParser.parse(PLAYER_COMMAND);
        commandManager.annotationParser.parse(ADMIN_COMMAND);
    }
}
