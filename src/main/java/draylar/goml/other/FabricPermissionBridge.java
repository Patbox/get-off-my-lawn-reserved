package draylar.goml.other;

import net.fabricmc.fabric.api.permission.v1.PermissionContextOwner;
import net.fabricmc.fabric.api.permission.v1.PermissionNode;
import net.fabricmc.fabric.api.permission.v1.PermissionPredicates;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.resources.Identifier;
import net.minecraft.server.permissions.PermissionLevel;
import net.minecraft.world.entity.player.Player;

import java.util.OptionalInt;
import java.util.function.Predicate;

public class FabricPermissionBridge {


    public static boolean checkPermission(PermissionContextOwner player, Identifier permission, PermissionLevel level) {
        return player.checkPermission(permission, level);
    }

    public static Predicate<CommandSourceStack> require(Identifier permission, PermissionLevel level) {
        return PermissionPredicates.require(permission, level);
    }

    public static Predicate<CommandSourceStack> require(Identifier permission, boolean def) {
        return PermissionPredicates.require(permission, def);
    }

    public static OptionalInt checkPermissionInteger(Player player, Identifier permission) {
        var res = player.checkPermission(PermissionNode.ofInteger(permission));
        if (res != null) {
            return OptionalInt.of(res);
        }
        return OptionalInt.empty();
    }
}