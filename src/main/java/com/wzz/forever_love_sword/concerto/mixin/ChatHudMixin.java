package com.wzz.forever_love_sword.concerto.mixin;

import net.minecraft.client.GuiMessageTag;
import net.minecraft.network.chat.Component;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.ChatComponent;
import net.minecraft.network.chat.MessageSignature;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import com.wzz.forever_love_sword.concerto.ConcertoClient;
import com.wzz.forever_love_sword.concerto.api.MusicJsonParsers;
import com.wzz.forever_love_sword.concerto.music.Music;
import com.wzz.forever_love_sword.concerto.screen.InGameHudRenderer;
import com.wzz.forever_love_sword.concerto.util.ConcertoRunner;
import com.wzz.forever_love_sword.concerto.util.JsonUtil;

import java.util.Base64;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Mixin(ChatComponent.class)
public class ChatHudMixin {
    @Unique
    private static final Pattern PATTERN = Pattern.compile("Concerto:Share:([a-zA-Z0-9+/=]+)");

    @Unique
    private static void handleMessage(Component text) {
        if (ConcertoClient.isServerAvailable()) return;
        Matcher matcher = PATTERN.matcher(text.getString());
        if (!matcher.find()) return;
        String code = new String(Base64.getDecoder().decode(matcher.group(1)));
        Music music = MusicJsonParsers.from(JsonUtil.from(code), false);
        if (music == null) return;
        music.getMeta();
        Minecraft client = Minecraft.getInstance();
        if (client.player == null) return;
        String[] authors = music.getMeta().getSource().split(",\\s");
        String sender = authors[authors.length - 1];
        if (client.player.getDisplayName() == null || client.player.getDisplayName().getString().equalsIgnoreCase(sender)) {
            try {
                // 网络功能已删除
            } catch (Exception e) {
                ConcertoClient.LOGGER.warn("Received an unsafe music data packet");
            }
        }
    }

    @Inject(method = "addMessage(Lnet/minecraft/network/chat/Component;)V", at = @At("HEAD"))
    public void addMessageInject1(Component message, CallbackInfo ci){
        ConcertoRunner.run(() -> handleMessage(message));
    }

    @Inject(method = "addMessage(Lnet/minecraft/network/chat/Component;Lnet/minecraft/network/chat/MessageSignature;Lnet/minecraft/client/GuiMessageTag;)V", at = @At("HEAD"))
    public void addMessageInject2(Component p_241484_, MessageSignature p_241323_, GuiMessageTag p_241297_, CallbackInfo ci){
        ConcertoRunner.run(() -> handleMessage(p_241484_));
    }

    @Inject(method = "render(Lnet/minecraft/client/gui/GuiGraphics;III)V", at = @At("HEAD"))
    public void renderInject(GuiGraphics context, int currentTick, int mouseX, int mouseY, CallbackInfo ci) {
        InGameHudRenderer.render(context, mouseX, mouseY, currentTick);
    }
}
