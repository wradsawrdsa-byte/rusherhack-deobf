/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import org.rusherhack.client.api.feature.window.PopupWindow;
import org.rusherhack.client.api.ui.window.content.component.TextComponent;
import org.rusherhack.client.api.ui.window.view.SimpleView;
import org.rusherhack.client.impl.render.ę;
import org.rusherhack.core.command.exceptions.CommandException;

public final class ց
extends PopupWindow {
    private static final Map j = new HashMap(13);

    public ց() {
        ց ց2 = this;
        ց ց3 = ց2;
        super(CommandException.$("j]jGj3"), null, 150.0, 50.0);
        SimpleView simpleView = (SimpleView)PopupWindow.getRootView();
        SimpleView.setTopPadding(20.0);
        ց ց4 = this;
        ց ց5 = this;
        ց ց6 = ց5;
        PopupWindow.addContent(new TextComponent(ց5, ę.ӭ("pkUq88wm9")));
    }

    private static String d(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c2;
            int n3 = 0xFF & byArray[i];
            if (n3 < 192) {
                cArray[n++] = (char)n3;
                continue;
            }
            if (n3 < 224) {
                c2 = (char)((char)(n3 & 0x1F) << 6);
                n3 = byArray[++i];
                c2 = (char)(c2 | (char)(n3 & 0x3F));
                cArray[n++] = c2;
                continue;
            }
            if (i >= n2 - 2) continue;
            c2 = (char)((char)(n3 & 0xF) << 12);
            n3 = byArray[++i];
            c2 = (char)(c2 | (char)(n3 & 0x3F) << 6);
            n3 = byArray[++i];
            c2 = (char)(c2 | (char)(n3 & 0x3F));
            cArray[n++] = c2;
        }
        return new String(cArray, 0, n);
    }
}

