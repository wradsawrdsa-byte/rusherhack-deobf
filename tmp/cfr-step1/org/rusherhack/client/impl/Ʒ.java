/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import org.rusherhack.client.api.ui.window.WindowViewHandlerBase;
import org.rusherhack.client.impl.ə_0;
import org.rusherhack.client.impl.ͽ;
import org.rusherhack.core.setting.Setting;

public final class Ʒ
extends ə_0 {
    public final /* synthetic */ ͽ Ɏ;

    public Ʒ(ͽ ͽ2, String object) {
        Ʒ ʒ = object2;
        Object object2 = object;
        object = ʒ;
        ((Ʒ)object).Ɏ = ͽ2;
        ((ə_0)object)((String)object2);
    }

    @Override
    public String ə() {
        Setting[] settingArray = ə_0.ʋ();
        if (this.Ɏ.ϩ == -1) {
            return WindowViewHandlerBase.$("<wwn");
        }
        return String.valueOf(this.Ɏ.ϩ);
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

