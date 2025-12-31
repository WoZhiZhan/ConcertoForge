package com.wzz.forever_love_sword.concerto;

import com.wzz.forever_love_sword.ModMain;
import net.minecraft.client.Minecraft;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.ResourceManagerReloadListener;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterClientReloadListenersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.wzz.forever_love_sword.concerto.config.ClientConfig;
import com.wzz.forever_love_sword.concerto.config.ConfigFile;
import com.wzz.forever_love_sword.concerto.config.PresetPlaylistsConfig;
import com.wzz.forever_love_sword.concerto.http.kugou.KuGouMusicApiClient;
import com.wzz.forever_love_sword.concerto.http.netease.NeteaseCloudApiClient;
import com.wzz.forever_love_sword.concerto.http.qq.QQMusicApiClient;
import com.wzz.forever_love_sword.concerto.music.list.Playlist;
import com.wzz.forever_love_sword.concerto.player.MusicPlayer;
import com.wzz.forever_love_sword.concerto.util.ConcertoHotkeys;
import com.wzz.forever_love_sword.concerto.util.ConcertoOptions;
import com.wzz.forever_love_sword.concerto.util.ConcertoRunner;

import java.util.List;

@Mod.EventBusSubscriber(modid = ModMain.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ConcertoClient {

	public static final String MOD_ID = "concerto";

	public static final Logger LOGGER = LoggerFactory.getLogger("ConcertoClient");

	public static final ConfigFile MUSIC_CONFIG = new ConfigFile("Concerto/musics.json");

	// ======================================================
	// Server States

	public static ClientState clientState = ClientState.LOCAL;

	public static boolean serverAvailable = false;

	public static List<Playlist> presetRadios = List.of();

	public static boolean isServerAvailable() {
		return serverAvailable || !ClientConfig.INSTANCE.options.handshakeRequired ||
				Minecraft.getInstance().hasSingleplayerServer();
	}

	public enum ClientState {
		LOCAL,
		MUSIC_ROOM,
		MUSIC_AGENT
	}

	// ======================================================

	@SubscribeEvent
	public static void onClientSetup(FMLClientSetupEvent event) {
		event.enqueueWork(() -> {
			// 注册网络处理器
			// 网络功能已删除
			// 注册快捷键
			ConcertoHotkeys.register();
		});
	}

	@SubscribeEvent
	public static void onRegisterReloadListeners(RegisterClientReloadListenersEvent event) {
		event.registerReloadListener(new ResourceManagerReloadListener() {
			@Override
			public void onResourceManagerReload(ResourceManager resourceManager) {
				ConcertoRunner.run(() -> {
					ClientConfig.INSTANCE.readOptions();
					ConcertoOptions.INSTANCE.resetOptions();
					MusicPlayer.INSTANCE.reloadConfig(() -> LOGGER.info("Loaded general music playlist"));
					PresetPlaylistsConfig.LOCAL_PLAYLISTS.read();
					NeteaseCloudApiClient.LOCAL_USER.updateLoginStatus();
					QQMusicApiClient.LOCAL_USER.updateLoginStatus();

					// 酷狗音乐相关
					KuGouMusicApiClient.LOCAL_USER.updateLoginStatus();
					// 刷新 token, 延长 token 有效时间
					KuGouMusicApiClient.INSTANCE.refreshToken();
					// 更新 VIP 状态
					KuGouMusicApiClient.LOCAL_USER.updateVIPStatus();
					// 自动获取每日酷狗音乐 VIP
					if (ClientConfig.INSTANCE.options.kuGouMusicLite &&
							KuGouMusicApiClient.LOCAL_USER.isLoggedIn() &&
							ClientConfig.INSTANCE.options.autoGetKuGouDailyVIP) {
						KuGouMusicApiClient.INSTANCE.receiveVip();
					}
				});
			}
		});
	}
}
