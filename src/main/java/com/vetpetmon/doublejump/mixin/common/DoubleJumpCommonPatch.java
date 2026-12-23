package com.vetpetmon.doublejump.mixin.common;

import com.vetpetmon.doublejump.common.event.EventFactory;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Player.class)
public class DoubleJumpCommonPatch {

    @Inject(method = "jumpFromGround()V", at = @At("HEAD"))
    protected void doubleJump$jumpFromGround(CallbackInfo ci) {
        // get the player instance from the mixin
        Player player = (Player) (Object) this;
        // ensure that the player is not null and is on the server side
        if (player != null || !player.level().isClientSide) {
            // This is where we fire the event for other mods to use
            EventFactory.createOnPlayerJumpEvent(player, player.onGround());
        }
    }
}
