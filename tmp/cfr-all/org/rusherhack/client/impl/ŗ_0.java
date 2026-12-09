/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1702
 *  net.minecraft.class_746
 */
package org.rusherhack.client.impl;

import net.minecraft.class_1702;
import net.minecraft.class_746;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.utils.objects.Scrollbar;
import org.rusherhack.client.impl.ə_0;
import org.rusherhack.client.impl.ͽ;
import org.rusherhack.core.setting.Setting;

/*
 * Renamed from org.rusherhack.client.impl.ŗ
 */
public final class ŗ_0
extends ə_0 {
    @Override
    public String ə() {
        Setting[] settingArray = ə_0.ʋ();
        if (Globals.mc.field_1724 == null) {
            return Scrollbar.$("i W S9R");
        }
        class_746 class_7462 = Globals.mc.field_1724;
        class_1702 class_17022 = class_746.method_7344();
        return String.valueOf(class_1702.method_7589());
    }

    public ŗ_0(ͽ ͽ2, String object) {
        ŗ_0 ŗ_02 = object2;
        Object object2 = object;
        object = ŗ_02;
        ((ə_0)object)((String)object2);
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

