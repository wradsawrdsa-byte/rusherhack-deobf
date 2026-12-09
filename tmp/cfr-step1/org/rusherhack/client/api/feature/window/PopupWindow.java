/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.feature.window;

import java.util.ArrayList;
import java.util.List;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.system.IWindowManager;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.view.SimpleView;
import org.rusherhack.client.api.ui.window.view.SimpleView$Alignment;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.core.interfaces.IScrollable;
import org.rusherhack.core.setting.Setting;

public abstract class PopupWindow
extends Window {
    public WindowView rootView;
    public final List<WindowContent> content;

    @Override
    public WindowView getRootView() {
        return this.rootView;
    }

    @Override
    public void onClose() {
        IWindowManager iWindowManager = RusherHackAPI.getWindowManager();
        IWindowManager.closePopup(this);
    }

    public PopupWindow(String string, Window window, double d2, double d3) {
        double d4;
        double d5;
        double d6;
        double d7;
        Setting[] settingArray = Window.ʧ();
        PopupWindow popupWindow = window2;
        Window window2 = window;
        window = popupWindow;
        if (window2 != null) {
            d7 = window2.getX() + window2.getWidth() / 2.0;
            d6 = d2;
        } else {
            d7 = (float)Globals.mc.method_22683().method_4486() / RusherHackAPI.getThemeManager().getWindowHandler().getScale() / 2.0f;
            d6 = d2;
        }
        double d8 = d7 - d6 / 2.0;
        if (window2 != null) {
            d5 = window2.getY() + window2.getHeight() / 2.0;
            d4 = d3;
        } else {
            d5 = (float)Globals.mc.method_22683().method_4502() / RusherHackAPI.getThemeManager().getWindowHandler().getScale() / 2.0f;
            d4 = d3;
        }
        window(string, d8, d5 - d4 / 2.0, d2, d3);
        Window window3 = window;
        ((PopupWindow)window).content = new ArrayList<WindowContent>();
        Window window4 = window;
        SimpleView simpleView = new SimpleView(window4, ((PopupWindow)window4).content);
        SimpleView.setAlignment(SimpleView$Alignment.CENTER);
        SimpleView simpleView2 = simpleView;
        ((PopupWindow)((Object)simpleView)).rootView = simpleView2;
    }

    public void addContent(WindowContent iScrollable) {
        PopupWindow popupWindow = iScrollable2;
        IScrollable iScrollable2 = iScrollable;
        iScrollable = popupWindow;
        List<WindowContent> list = ((PopupWindow)iScrollable).content;
        List.add(iScrollable2);
    }

    @Override
    public boolean shouldSerialize(boolean bl) {
        boolean bl2 = bl;
        PopupWindow popupWindow = this;
        return (2 & 5) != 0;
    }
}

