package net.torosamy.torosamyTags.utils;


import net.torosamy.torosamyTags.TorosamyTags;
import net.torosamy.torosamyTags.listener.UpdateListener;

public class ListenerUtil {
    public static void registerListener() {
        TorosamyTags.instance.getServer().getPluginManager().registerEvents(new UpdateListener(), TorosamyTags.instance);
    }
}
