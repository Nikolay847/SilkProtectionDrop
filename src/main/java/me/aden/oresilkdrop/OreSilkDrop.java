package me.aden.oresilkdrop;

import org.bukkit.plugin.java.JavaPlugin;

public class OreSilkDrop extends JavaPlugin {
    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(new OreListener(), this);
        getLogger().info("OreSilkDrop enabled");
    }
}