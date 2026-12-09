/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import org.rusherhack.client.impl.ə_0;
import org.rusherhack.client.impl.ͽ;
import org.rusherhack.core.command.exceptions.DispatchException;
import org.rusherhack.core.setting.Setting;

/*
 * Renamed from org.rusherhack.client.impl.ԝ
 */
public final class ԝ_0
extends ə_0 {
    public final /* synthetic */ ͽ Ɓ;

    public ԝ_0(ͽ ͽ2, String object) {
        ԝ_0 ԝ_02 = object2;
        Object object2 = object;
        object = ԝ_02;
        ((ԝ_0)object).Ɓ = ͽ2;
        ((ə_0)object)((String)object2);
    }

    @Override
    public String ə() {
        Setting[] settingArray = ə_0.ʋ();
        if (this.Ɓ.ɸ == -1) {
            return DispatchException.$("?((1");
        }
        return String.valueOf(this.Ɓ.ɸ);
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

