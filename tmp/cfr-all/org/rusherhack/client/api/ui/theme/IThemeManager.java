/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_437
 */
package org.rusherhack.client.api.ui.theme;

import net.minecraft.class_437;
import org.rusherhack.client.api.ui.hud.HudHandlerBase;
import org.rusherhack.client.api.ui.panel.PanelHandlerBase;
import org.rusherhack.client.api.ui.theme.ITheme;
import org.rusherhack.client.api.ui.window.WindowHandlerBase;

public interface IThemeManager {
    public ITheme getDefaultTheme();

    public void registerTheme(ITheme var1);

    public class_437 getClickGuiScreen();

    public class_437 getWindowsScreen();

    default public PanelHandlerBase<?> getClickGuiHandler() {
        IThemeManager iThemeManager = this;
        ITheme iTheme = IThemeManager.getClickGuiTheme();
        return ITheme.getClickGuiHandler();
    }

    public ITheme getHudTheme();

    @Deprecated
    default public ITheme getCurrentTheme() {
        IThemeManager iThemeManager = this;
        return IThemeManager.getClickGuiTheme();
    }

    default public HudHandlerBase getHudHandler() {
        IThemeManager iThemeManager = this;
        ITheme iTheme = IThemeManager.getHudTheme();
        return ITheme.getHudHandler();
    }

    default public WindowHandlerBase getWindowHandler() {
        IThemeManager iThemeManager = this;
        ITheme iTheme = IThemeManager.getWindowsTheme();
        return ITheme.getWindowHandler();
    }

    public ITheme getWindowsTheme();

    public class_437 getHudEditorScreen();

    public ITheme getClickGuiTheme();
}

