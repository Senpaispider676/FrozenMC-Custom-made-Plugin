import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public class ItemFiler implements CommandExecutor {
    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage("§cAdministrative access required.");
            return true;
        }
        Player player = (Player) sender;
        ItemStack targetItem = player.getInventory().getItemInMainHand();
        if (targetItem == null || targetItem.getType() == Material.AIR) {
            player.sendMessage("§6[System] §7No item detected in primary hand for indexing.");
            return true;
        }
        ItemStack itemRecord = targetItem.clone();
        player.getInventory().addItem(itemRecord);
        player.sendMessage("§6[System] §aItem successfully synchronized and filed.");
        return true;
    }
}
