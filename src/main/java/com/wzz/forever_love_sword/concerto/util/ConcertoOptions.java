package com.wzz.forever_love_sword.concerto.util;

import net.minecraft.network.chat.Component;

import net.minecraft.util.Mth;
import com.wzz.forever_love_sword.concerto.config.ClientConfig;
import com.wzz.forever_love_sword.concerto.enums.TextAlignment;

// 简化版本 - OptionInstance API在Forge中差异太大，暂时移除GUI选项功能
// TODO: 实现Forge兼容的选项界面
public class ConcertoOptions {
    public static final ConcertoOptions INSTANCE = new ConcertoOptions();
    
    private final ClientConfig config;

    private ConcertoOptions() {
        this.config = ClientConfig.INSTANCE;
    }

    // 占位方法 - 返回空数组因为暂时没有GUI选项
    public Object[] getOptions() {
        return new Object[0];
    }

    public void resetOptions() {
        this.config.resetOptions();
    }

    public void saveOptions() {
        this.config.writeOptions();
    }

    // 辅助方法
    private static Component getPixelValueText(Component prefix, int value) {
        return Component.translatable("options.pixel_value", prefix, value);
    }

    private static Component getPercentValueText(Component prefix, double value) {
        return Component.translatable("options.percent_add_value", prefix, (int)(value * 100.0));
    }
}
