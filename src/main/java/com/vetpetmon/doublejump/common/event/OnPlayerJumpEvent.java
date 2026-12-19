package com.vetpetmon.doublejump.common.event;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.entity.player.PlayerEvent;

/**
 * A forge subscriber event that is called when a player jumps.
 * This event is fired on the server side and can be used to trigger custom behavior when a player jumps.
 * This is left blank on purpose, outside mods can subscribe to this event and add their own functionality when a player jumps.
 * Forge has a LivingJumpEvent, but we need to only run this when the player jumps.
 * <br>
 * Things this event will detect:
 * <ul>- If this was a jump from the ground</ul>
 * <ul>- If this was a mid-air jump</ul>
 * <br>
 * For example, for my future use...
 * <ul> To create Apoli powers that trigger on jumps, to implement jump sounds. Detects a ground jump to play one sound, then subsequent jumps play a different sound. </ul>
 */
public class OnPlayerJumpEvent extends PlayerEvent {
    private boolean isGroundJump;

    public OnPlayerJumpEvent(Player player, boolean isGroundJump) {
        super(player);
        this.isGroundJump = isGroundJump;
    }

    public boolean isGroundJump() {return isGroundJump;}
    public boolean isMidAirJump() {return !isGroundJump;}
    public void setGroundJump(boolean isGroundJump) {this.isGroundJump = isGroundJump;}

}
