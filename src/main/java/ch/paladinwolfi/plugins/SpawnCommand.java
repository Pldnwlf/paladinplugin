package ch.paladinwolfi.plugins;

import org.bukkit.Location;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class SpawnCommand implements CommandExecutor {
    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (sender instanceof Player player) {
            player.teleport(new Location(player.getWorld(), 0, 64, 0));
            player.sendMessage("§aZum Spawn teleportiert!");
        }
        return true;
    }
}