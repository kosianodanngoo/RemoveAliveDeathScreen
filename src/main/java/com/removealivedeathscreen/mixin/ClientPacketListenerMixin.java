package com.removealivedeathscreen.mixin;

import com.removealivedeathscreen.Config;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.protocol.game.ClientboundPlayerCombatKillPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPacketListener.class)
public class ClientPacketListenerMixin {
    @Inject(method = "handlePlayerCombatKill", at = @At("HEAD"), cancellable = true)
    public void handlePlayerCombatKillMixin(ClientboundPlayerCombatKillPacket p_171775_, CallbackInfo ci) {
        if (!Config.IS_ENABLED.get()) {
            return;
        }
        LocalPlayer player = Minecraft.getInstance().player;
        if(player != null && player.getHealth() <= 0.0F) {
            return;
        }
        ci.cancel();
    }
}
