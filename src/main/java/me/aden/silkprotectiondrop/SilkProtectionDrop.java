package me.aden.silkprotectiondrop;

import org.bukkit.Material;
import org.bukkit.plugin.java.JavaPlugin;

public class SilkProtectionDrop extends JavaPlugin {

    private static SilkProtectionDrop instance;

    @Override
    public void onEnable() {
        instance = this;
        saveDefaultConfig();
        getServer().getPluginManager().registerEvents(new BlockBreakListener(this), this);
        getLogger().info("SilkProtectionDrop enabled");
    }

    public static SilkProtectionDrop getInstance() {
        return instance;
    }
}