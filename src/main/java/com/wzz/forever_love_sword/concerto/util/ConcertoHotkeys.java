package com.wzz.forever_love_sword.concerto.util;

import com.mojang.blaze3d.platform.InputConstants;
import com.wzz.forever_love_sword.ModMain;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.lwjgl.glfw.GLFW;
import com.wzz.forever_love_sword.concerto.player.MusicPlayer;
import com.wzz.forever_love_sword.concerto.screen.ConcertoIndexScreen;
import com.wzz.forever_love_sword.concerto.screen.GeneralPlaylistScreen;

public class ConcertoHotkeys {

    public static String CATEGORY = "concerto.hotkey";

    public static KeyMapping GENERAL_PLAYLIST, INDEX_SCREEN, NEXT_MUSIC, PAUSE_RESUME;

    @Mod.EventBusSubscriber(modid = ModMain.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ModBusEvents {
        @SubscribeEvent
        public static void registerKeyMappings(RegisterKeyMappingsEvent event) {
            GENERAL_PLAYLIST = new KeyMapping(
                    "concerto.hotkey.general_music_list",
                    InputConstants.Type.KEYSYM,
                    GLFW.GLFW_KEY_U,
                    CATEGORY
            );
            INDEX_SCREEN = new KeyMapping(
                    "concerto.hotkey.index",
                    InputConstants.Type.KEYSYM,
                    GLFW.GLFW_KEY_I,
                    CATEGORY
            );
            NEXT_MUSIC = new KeyMapping(
                    "concerto.screen.next",
                    InputConstants.Type.KEYSYM,
                    GLFW.GLFW_KEY_N,
                    CATEGORY
            );
            PAUSE_RESUME = new KeyMapping(
                    "concerto.screen.pause_resume",
                    InputConstants.Type.KEYSYM,
                    GLFW.GLFW_KEY_P,
                    CATEGORY
            );
            
            event.register(GENERAL_PLAYLIST);
            event.register(INDEX_SCREEN);
            event.register(NEXT_MUSIC);
            event.register(PAUSE_RESUME);
        }
    }

    @Mod.EventBusSubscriber(modid = ModMain.MODID, value = Dist.CLIENT)
    public static class ForgeBusEvents {
        @SubscribeEvent
        public static void onClientTick(TickEvent.ClientTickEvent event) {
            if (event.phase != TickEvent.Phase.END) return;
            
            Minecraft client = Minecraft.getInstance();
            if (GENERAL_PLAYLIST.consumeClick()) {
                client.setScreen(new GeneralPlaylistScreen(null));
            } else if (INDEX_SCREEN.consumeClick()) {
                client.setScreen(new ConcertoIndexScreen(null));
            } else if (NEXT_MUSIC.consumeClick()) {
                if (!MusicPlayer.INSTANCE.started) MusicPlayer.INSTANCE.start();
                else if (!MusicPlayer.INSTANCE.playNextLock.get()) MusicPlayer.INSTANCE.playNext(1);
            } else if (PAUSE_RESUME.consumeClick()) {
                if (MusicPlayer.INSTANCE.started) {
                    if (MusicPlayer.INSTANCE.forcePaused) MusicPlayer.INSTANCE.forceResume();
                    else MusicPlayer.INSTANCE.forcePause();
                }
            }
        }
    }

    public static void register() {
        // 注册在事件总线上进行
    }
}
