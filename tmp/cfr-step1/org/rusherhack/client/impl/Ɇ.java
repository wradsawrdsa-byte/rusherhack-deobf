/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.window.content.component.TextComponent;
import org.rusherhack.client.impl.ʁ;
import org.rusherhack.client.impl.х_0;
import org.rusherhack.client.џ_0;
import org.rusherhack.core.interfaces.IScrollable;

public final class Ɇ
extends TextComponent {
    public Ɇ(х_0 х_02, Window iScrollable) {
        Ɇ ɇ2 = iScrollable2;
        IScrollable iScrollable2 = iScrollable;
        iScrollable = ɇ2;
        super((Window)iScrollable2);
    }

    @Override
    public String getText() {
        џ_0 џ_02 = џ_0.π;
        ʁ ʁ2 = џ_0.Ū();
        return "Current Profile: " + ʁ.Я();
    }

    private static String a(byte[] byArray) {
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

