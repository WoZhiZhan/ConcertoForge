package com.wzz.forever_love_sword.concerto.screen.netease;

import net.minecraft.network.chat.Component;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.components.Button;
import com.wzz.forever_love_sword.concerto.ConcertoClient;
import com.wzz.forever_love_sword.concerto.http.netease.NeteaseCloudApiClient;
import com.wzz.forever_love_sword.concerto.screen.ConcertoScreen;
import com.wzz.forever_love_sword.concerto.screen.login.CookieLoginScreen;
import com.wzz.forever_love_sword.concerto.util.QRCodeRenderer;
import com.wzz.forever_love_sword.concerto.screen.login.CaptchaLoginScreen;
import com.wzz.forever_love_sword.concerto.screen.login.PasswordLoginScreen;
import com.wzz.forever_love_sword.concerto.screen.login.QRCodeLoginScreen;
import com.wzz.forever_love_sword.concerto.util.Pair;
import com.wzz.forever_love_sword.concerto.util.TextUtil;

import java.util.List;

public class NeteaseCloudLoginScreens extends ConcertoScreen {

    public static Component SOURCE_TEXT = Component.translatable("concerto.source.netease_cloud");

    public NeteaseCloudLoginScreens(Screen parent) {
        super(Component.literal(Component.translatable("concerto.screen.login").getString() + SOURCE_TEXT.getString()), parent);
    }

    @Override
    public void init() {
        super.init();
        this.addRenderableWidget(Button.builder(Component.translatable("concerto.screen.login.type.password"),
                button -> Minecraft.getInstance().setScreen(this.passwordLogin())
        ).bounds(this.width / 2 - 50, 40, 100, 20).build());
        this.addRenderableWidget(Button.builder(Component.translatable("concerto.screen.login.type.captcha"),
                button -> Minecraft.getInstance().setScreen(this.captchaLogin())
        ).bounds(this.width / 2 - 50, 70, 100, 20).build());
        this.addRenderableWidget(Button.builder(Component.translatable("concerto.screen.login.type.qrcode"),
                button -> Minecraft.getInstance().setScreen(this.qrCodeLogin())
        ).bounds(this.width / 2 - 50, 100, 100, 20).build());
        this.addRenderableWidget(Button.builder(Component.translatable("concerto.screen.login.type.cookie"),
                button -> Minecraft.getInstance().setScreen(this.cookieLogin())
        ).bounds(this.width / 2 - 50, 130, 100, 20).build());
    }

    private static boolean loginChecker() {
        return NeteaseCloudApiClient.LOCAL_USER.loggedIn;
    }

    public PasswordLoginScreen passwordLogin() {
        return new PasswordLoginScreen(
                NeteaseCloudLoginScreens::loginChecker,
                (username, password) -> {
                    try {
                        Pair<Integer, String> message = TextUtil.isDigit(username) ?
                                NeteaseCloudApiClient.INSTANCE.cellphoneLogin(username, false, password) :
                                NeteaseCloudApiClient.INSTANCE.emailPasswordLogin(username, password);
                        if (message.getFirst() == 200) {
                            return Component.translatable("concerto.login.163.success");
                        } else {
                            return Component.translatable("concerto.login.163.failed", message.getSecond());
                        }
                    } catch (Exception e) {
                        return Component.translatable("concerto.login.163.error");
                    }
                },
                SOURCE_TEXT,
                this
        );
    }

    public CaptchaLoginScreen captchaLogin() {
        return new CaptchaLoginScreen(
                phone -> {
                    try {
                        NeteaseCloudApiClient.INSTANCE.sendPhoneCaptcha(phone);
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                },
                NeteaseCloudLoginScreens::loginChecker,
                (username, password) -> {
                    try {
                        Pair<Integer, String> message = NeteaseCloudApiClient.INSTANCE.cellphoneLogin(username, true, password);
                        if (message.getFirst() == 200) {
                            return Component.translatable("concerto.login.163.success");
                        } else {
                            return Component.translatable("concerto.login.163.failed", message.getSecond());
                        }
                    } catch (Exception e) {
                        return Component.translatable("concerto.login.163.error");
                    }
                },
                SOURCE_TEXT,
                this
        );
    }

    public QRCodeLoginScreen qrCodeLogin() {
        return new QRCodeLoginScreen(
                () -> {
                    try {
                        return NeteaseCloudApiClient.INSTANCE.generateQRCodeKey();
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                },
                url -> QRCodeRenderer.generateQRCode(NeteaseCloudApiClient.INSTANCE.getQRCodeLoginLink(url)),
                key -> {
                    try {
                        Pair<Integer, String> pair = NeteaseCloudApiClient.INSTANCE.getQRCodeStatus(key);
                        int code = pair.getFirst();
                        if (code == 801 || code == 802) {
                            return QRCodeLoginScreen.Status.WAITING;
                        } else if (code == 800) {
                            return QRCodeLoginScreen.Status.EXPIRED;
                        } else if (code == 803) {
                            NeteaseCloudApiClient.LOCAL_USER.updateLoginStatus();
                            return QRCodeLoginScreen.Status.SUCCESS;
                        } else {
                            return QRCodeLoginScreen.Status.EMPTY;
                        }
                    } catch (Exception e) {
                        ConcertoClient.LOGGER.error("Error in Netease QR Login", e);
                        throw new RuntimeException(e);
                    }
                },
                110, 110,
                SOURCE_TEXT,
                this
        );
    }

    public CookieLoginScreen cookieLogin() {
        return new CookieLoginScreen(
                NeteaseCloudApiClient.LOCAL_USER::updateLoginStatus,
                List.of("http://music.163.com"),
                NeteaseCloudApiClient.INSTANCE,
                SOURCE_TEXT,
                this
        );
    }
}
