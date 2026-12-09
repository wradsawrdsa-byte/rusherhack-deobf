/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import org.rusherhack.client.api.render.DrawMode;
import org.rusherhack.client.impl.Ե;
import org.rusherhack.core.setting.StringSetting;

public final class Ċ
extends StringSetting {
    @Override
    public String getDisplayValue() {
        String string = super.getDisplayValue();
        String string2 = "";
        return String.replace(DrawMode.$("injbgueap="), string2);
    }

    public Ċ(Ե ե, String string, String object) {
        Ċ ċ = object2;
        Object object2 = object;
        object = ċ;
        ((StringSetting)object)(string, (String)object2);
    }

    private static String b(byte[] byArray) {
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

