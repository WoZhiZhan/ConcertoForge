package com.wzz.forever_love_sword.concerto.util;

import net.minecraft.network.chat.HoverEvent;
import net.minecraft.network.chat.ClickEvent;

import net.minecraft.network.chat.Style;

import net.minecraft.network.chat.Component;
import com.mojang.brigadier.context.CommandContext;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.ChatFormatting;
import com.wzz.forever_love_sword.concerto.config.ClientConfig;
import com.wzz.forever_love_sword.concerto.enums.TextAlignment;

import java.nio.charset.StandardCharsets;
import java.util.Base64;

public class TextUtil {

    public static Component PAGE_SPLIT = Component.literal("==============================================").withStyle(ChatFormatting.DARK_AQUA);

    public static String getTranslatable(String key) {
        return Component.translatable(key).getString();
    }

    public static void commandMessageServer(CommandContext<CommandSourceStack> context, Component text) {
        ServerPlayer player = context.getSource().getPlayer();
        if (player != null) player.sendSystemMessage(text);
    }

    public static int getTextRenderX(Component text, TextAlignment align, Font renderer, int x) {
        int realX = x, textWidth = renderer.width(text);
        if (align == TextAlignment.CENTER) {
            realX -= textWidth / 2;
        } else if (align == TextAlignment.RIGHT) {
            realX -= textWidth;
        }
        return realX;
    }

    public static void renderText(Component text, TextAlignment align, int x, int y, GuiGraphics matrices, Font renderer, int color) {
        matrices.drawString(renderer, text, getTextRenderX(text, align, renderer, x), y, color, ClientConfig.INSTANCE.options.textShadow);
    }

    public static Style getRunCommandStyle(String command) {
        return Style.EMPTY.withClickEvent(new ClickEvent(ClickEvent.Action.RUN_COMMAND, command))
                .withHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, Component.literal(command).withStyle(ChatFormatting.AQUA)));
    }

    public static boolean isDigit(String str) {
        for (char ch : str.toCharArray()) {
            if (!Character.isDigit(ch)) return false;
        }
        return true;
    }

    public static String getCurrentTime() {
        return String.valueOf(System.currentTimeMillis());
    }

    public static String toBase64(String str) {
        return Base64.getEncoder().encodeToString(str.getBytes(StandardCharsets.UTF_8));
    }

    public static String fromBase64(String str) {
        return new String(Base64.getDecoder().decode(str), StandardCharsets.UTF_8);
    }

    public static String trimSurrounding(String s, String r1, String r2) {
        s = s.trim();
        if (s.startsWith(r1) && s.endsWith(r2)) {
            if (s.length() <= r1.length() + r2.length()) return "";
            return s.substring(r1.length(), s.length() - r2.length());
        }
        return s;
    }
}
