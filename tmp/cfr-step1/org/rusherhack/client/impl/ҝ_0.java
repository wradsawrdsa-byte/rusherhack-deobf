/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import org.rusherhack.client.api.utils.objects.Dimension;
import org.rusherhack.client.impl.Á;
import org.rusherhack.client.impl.ə_0;
import org.rusherhack.client.impl.ͽ;
import org.rusherhack.core.setting.Setting;

/*
 * Renamed from org.rusherhack.client.impl.ҝ
 */
public final class ҝ_0
extends ə_0 {
    public ҝ_0(ͽ ͽ2, String object) {
        ҝ_0 ҝ_02 = object2;
        Object object2 = object;
        object = ҝ_02;
        ((ə_0)object)((String)object2);
    }

    @Override
    public String ə() {
        Setting[] settingArray = ə_0.ʋ();
        ҝ_0 ҝ_02 = object;
        Object object = Dimension.getLoaded();
        if (object == null) {
            return Á.Ӿ(")<)809");
        }
        Object object2 = object;
        return Dimension.getDisplayName();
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

