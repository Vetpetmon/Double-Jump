package com.vetpetmon.doublejump.common.event;

import com.vetpetmon.doublejump.DoubleJump;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

// IMPORTANT: This is disabled, and is to be used as an example for other mods to use the OnPlayerJumpEvent.

//@Mod.EventBusSubscriber(modid = DoubleJump.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class ExampleOnPlayerJump {
//    @SubscribeEvent
    public static void onPlayerJump(OnPlayerJumpEvent event) {
        // Example: Log a message when the player jumps
        System.out.println("Player " + event.getEntity().getName().getString() + " jumped! Ground jump: " + event.isGroundJump());
    }
}
