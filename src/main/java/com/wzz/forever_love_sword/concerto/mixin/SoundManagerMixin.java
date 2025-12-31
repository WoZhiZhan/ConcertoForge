package com.wzz.forever_love_sword.concerto.mixin;

import net.minecraft.client.sounds.SoundManager;
import net.minecraft.sounds.SoundSource;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import com.wzz.forever_love_sword.concerto.player.MusicPlayer;

@Mixin(SoundManager.class)
public class SoundManagerMixin {

    @Inject(at = @At("HEAD"), method = "pause()V")
    private void pauseAllInject(CallbackInfo ci) {
        MusicPlayer.INSTANCE.pause();
    }

    @Inject(at = @At("HEAD"), method = "resume()V")
    private void resumeAllInject(CallbackInfo ci) {
        MusicPlayer.INSTANCE.resume();
    }

    @Inject(at = @At("TAIL"), method = "updateSourceVolume(Lnet/minecraft/sounds/SoundSource;F)V")
    private void updateSoundVolumeInject(SoundSource category, float volume, CallbackInfo ci) {
        if (category == SoundSource.MASTER || category == SoundSource.MUSIC) {
            MusicPlayer.INSTANCE.syncVolume();
        }
    }
}
