/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1750
 *  net.minecraft.class_2680
 */
package org.rusherhack.client.impl.events.game;

import net.minecraft.class_1750;
import net.minecraft.class_2680;
import org.rusherhack.client.impl.events.game.ì;
import org.rusherhack.core.command.argument.StringCapture;
import org.rusherhack.core.setting.Setting;

public final class ԟ
extends ì {
    private final class_2680 ʙ;
    private final class_1750 Ο;

    public class_1750 Ǽ() {
        return this.Ο;
    }

    @Override
    public void setCancelled(boolean bl) {
        boolean bl2 = bl;
        ԟ ԟ2 = this;
        throw new UnsupportedOperationException(StringCapture.$(" ;o6*;o&\"?#*\"*!;*+"));
    }

    public ԟ(class_1750 object, class_2680 class_26802) {
        ԟ ԟ2 = ԟ3;
        ԟ ԟ3 = object;
        object = ԟ2;
        Setting[] settingArray = ì.j();
        Object object2 = object;
        ԟ ԟ4 = ԟ3;
        super(ԟ3.method_8037(), ԟ4.method_8038());
        object2.Ο = ԟ4;
        object2.ʙ = class_26802;
        Setting[] settingArray2 = settingArray;
    }

    public class_2680 ո() {
        return this.ʙ;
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

