package com.wzz.forever_love_sword.concerto.mixin;

import net.minecraft.client.sounds.MusicManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import com.wzz.forever_love_sword.concerto.player.MusicPlayer;
import com.wzz.forever_love_sword.concerto.player.streamplayer.enums.Status;

@Mixin(MusicManager.class)
public class MusicTrackerMixin {
    @Inject(at = @At("HEAD"), method = "tick()V", cancellable = true)
    private void tickInject(CallbackInfo ci) {
        Status status = MusicPlayer.INSTANCE.getStatus();
        if (status != Status.NOT_SPECIFIED && status != Status.STOPPED && status != Status.PAUSED) {
            ci.cancel();
        }
    }
}
