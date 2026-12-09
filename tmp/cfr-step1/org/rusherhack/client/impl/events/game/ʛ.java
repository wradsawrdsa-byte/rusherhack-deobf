/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_2338
 */
package org.rusherhack.client.impl.events.game;

import net.minecraft.class_2338;
import org.rusherhack.client.impl.events.game.ì;
import org.rusherhack.core.utils.Timer;

public final class ʛ
extends ì {
    @Override
    public void setCancelled(boolean bl) {
        boolean bl2 = bl;
        ʛ ʛ2 = this;
        throw new UnsupportedOperationException(Timer.$("v%LjA/LjQ'H&]']$L/\\"));
    }

    public ʛ(class_2338 object) {
        ʛ ʛ2 = ʛ3;
        ʛ ʛ3 = object;
        object = ʛ2;
        super((class_2338)ʛ3, null);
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

