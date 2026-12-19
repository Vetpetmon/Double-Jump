package com.vetpetmon.doublejump.common.event;

import net.minecraft.world.entity.player.Player;
import net.minecraftforge.common.MinecraftForge;

public class EventFactory {
    public static void createOnPlayerJumpEvent(Player player, boolean isGroundJump) {
        MinecraftForge.EVENT_BUS.post(new OnPlayerJumpEvent(player, isGroundJump));
    }
}
