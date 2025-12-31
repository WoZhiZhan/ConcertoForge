package com.wzz.forever_love_sword.concerto.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import com.wzz.forever_love_sword.concerto.ConcertoClient;
import com.wzz.forever_love_sword.concerto.player.MusicPlayer;

@Mixin(Minecraft.class)
public class MinecraftClientMixin {

    @Inject(at = @At("TAIL"), method = "disconnect(Lnet/minecraft/client/gui/screen/Screen;)V")
    public void disconnectInject(Screen screen, CallbackInfo ci) {
        ConcertoClient.serverAvailable = false;
        // 网络功能已删除
        // 已删除
        MusicPlayer.INSTANCE.pause();
        // 网络功能已删除
        ConcertoClient.clientState = ConcertoClient.ClientState.LOCAL;
        ConcertoClient.LOGGER.info("Exited from server. Functions of server side are unavailable now.");
    }
}
