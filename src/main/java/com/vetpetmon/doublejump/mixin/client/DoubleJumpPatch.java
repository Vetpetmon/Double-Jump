package com.vetpetmon.doublejump.mixin.client;

import com.mojang.authlib.GameProfile;
import com.vetpetmon.doublejump.DoubleJumpConfig;
import com.vetpetmon.doublejump.common.event.EventFactory;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ElytraItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LocalPlayer.class)
public abstract class DoubleJumpPatch extends AbstractClientPlayer {
    @Shadow public abstract void playSound(@NotNull SoundEvent soundEvent, float volume, float pitch);

    @Unique
    private int double_Jump$jumps =0;
    @Unique
    private boolean double_Jump$lastJumped =false;

    public DoubleJumpPatch(ClientLevel clientLevel, GameProfile gameProfile) {
        super(clientLevel,gameProfile);
    }

    @Inject(method = "aiStep()V", at = @At("HEAD"))
    private void doubleJump(CallbackInfo info) {
        LocalPlayer player = (LocalPlayer) (Object) this;
        if (player.onGround() || player.onClimbable()) double_Jump$jumps = DoubleJumpConfig.extraJumps;
        else if (!double_Jump$lastJumped && double_Jump$jumps > 0 && player.getDeltaMovement().y < 0) {
            if (player.input.jumping && !player.getAbilities().flying) {
                if (double_Jump$canPerformJump(player)) {
                    --double_Jump$jumps;
                    player.jumpFromGround();
                }
            }
        }
        double_Jump$lastJumped = player.input.jumping;
    }

    @Unique
    private boolean double_Jump$canPerformJump(LocalPlayer player) {
        ItemStack chestItemStack = player.getItemBySlot(EquipmentSlot.CHEST);
        return  (chestItemStack.getItem() != Items.ELYTRA && !ElytraItem.isFlyEnabled(chestItemStack)) && !player.isFallFlying() && !player.isPassenger()
                && !player.isInWater() && !player.hasEffect(MobEffects.LEVITATION);
    }
}
