package me.aden.silkprotectiondrop;

import org.bukkit.Material;
import org.bukkit.ChatColor;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.ItemStack;

public class BlockBreakListener implements Listener {

    private final SilkProtectionDrop plugin;

    public BlockBreakListener(SilkProtectionDrop plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onBreak(BlockBreakEvent event) {
        Block block = event.getBlock();
        Player player = event.getPlayer();

        Material protection = Material.matchMaterial(plugin.getConfig().getString("protection-block", "DIAMOND_ORE"));
        if (protection == null || block.getType() != protection) {
            return;
        }

        ItemStack tool = player.getInventory().getItemInMainHand();
        boolean silk = tool.containsEnchantment(Enchantment.SILK_TOUCH);

        event.setDropItems(false);

        Material drop = silk ? protection :
                Material.matchMaterial(plugin.getConfig().getString("normal-drop", "DIAMOND"));

        if (drop != null) {
            block.getWorld().dropItemNaturally(block.getLocation(), new ItemStack(drop));
        }

        String key = silk ? "messages.silk" : "messages.normal";
        String msg = plugin.getConfig().getString(key);
        if (msg != null) {
            player.sendMessage(ChatColor.translateAlternateColorCodes('&', msg));
        }
    }
}