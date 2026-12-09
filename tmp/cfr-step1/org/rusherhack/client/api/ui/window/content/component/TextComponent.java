/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.ui.window.content.component;

import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.core.interfaces.IScrollable;

public class TextComponent
extends WindowContent {
    public String text;
    private static int[] ɍ;

    public TextComponent(Window window, String object) {
        TextComponent textComponent = object2;
        Object object2 = object;
        object = textComponent;
        ((TextComponent)object)(window, (String)object2, (2 & 5) != 0);
    }

    @Override
    public boolean mouseScrolled(double d2, double d3, double d4) {
        return 5 >> 3;
    }

    @Override
    public void renderContent(double d2, double d3, WindowView windowContent) {
        TextComponent textComponent = windowContent2;
        WindowContent windowContent2 = windowContent;
        WindowContent windowContent3 = windowContent = textComponent;
        IFontRenderer iFontRenderer = WindowContent.getFontRenderer();
        WindowContent windowContent4 = windowContent;
        int n = -1;
        double d4 = ((WindowContent)windowContent).y;
        double d5 = ((WindowContent)windowContent).x;
        IFontRenderer.drawString(TextComponent.getText(), d5, d4, n);
    }

    @Override
    public double getHeight() {
        TextComponent textComponent = this;
        IFontRenderer iFontRenderer = WindowContent.getFontRenderer();
        return IFontRenderer.getFontHeight();
    }

    @Override
    public boolean mouseClicked(double d2, double d3, int n) {
        int n2 = n;
        TextComponent textComponent = this;
        return 5 >> 3;
    }

    public void setText(String object) {
        Object object2;
        TextComponent textComponent = object3;
        Object object3 = object;
        object = textComponent;
        ((TextComponent)object).text = object2 = object3;
    }

    @Override
    public double getWidth() {
        TextComponent textComponent = this;
        IFontRenderer iFontRenderer = WindowContent.getFontRenderer();
        TextComponent textComponent2 = this;
        return IFontRenderer.getStringWidth(TextComponent.getText());
    }

    public String getText() {
        return this.text;
    }

    public TextComponent(Window window, String object, boolean bl) {
        Object object2;
        String string;
        TextComponent textComponent = object3;
        Object object3 = object;
        Object object4 = object = textComponent;
        ((WindowContent)object)(window);
        ((TextComponent)object4).text = string = "";
        ((TextComponent)object4).text = object2 = object3;
    }

    public TextComponent(Window iScrollable) {
        String string;
        TextComponent textComponent = iScrollable2;
        IScrollable iScrollable2 = iScrollable;
        iScrollable = textComponent;
        super((Window)iScrollable2);
        ((TextComponent)iScrollable).text = string = "";
    }

    @Override
    public boolean keyTyped(int n, int n2, int n3) {
        int n4 = n3;
        TextComponent textComponent = this;
        return (2 & 5) != 0;
    }

    @Override
    public boolean charTyped(char c2) {
        char c3 = c2;
        TextComponent textComponent = this;
        return (3 & 4) != 0;
    }

    public static void ӛ(int[] nArray) {
        ɍ = nArray;
    }

    public static int[] æ() {
        return ɍ;
    }

    static {
        if (TextComponent.æ() != null) {
            TextComponent.ӛ(new int[1]);
        }
    }
}

