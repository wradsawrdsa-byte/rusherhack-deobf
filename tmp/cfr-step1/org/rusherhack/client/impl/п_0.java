/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.util.Comparator;
import org.rusherhack.client.api.feature.hud.ListHudElement$ListItem;
import org.rusherhack.client.impl.Ř;

/*
 * Renamed from org.rusherhack.client.impl.п
 */
public final class п_0
extends Enum<п_0> {
    private static final /* synthetic */ п_0[] σ;
    public static final /* enum */ п_0 ALPHABETICAL;
    public final Comparator<Ř> comparator;
    public static final /* enum */ п_0 DISTANCE_CLOSEST;
    public static final /* enum */ п_0 LEXICOGRAPHICAL;
    public static final /* enum */ п_0 DISTANCE_FURTHEST;
    public static final /* enum */ п_0 NONE;

    public static п_0 valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(п_0.class, string2);
    }

    private static п_0[] Ӵ() {
        п_0[] п_0Array = new п_0[5];
        п_0Array[3 ^ 3] = LEXICOGRAPHICAL;
        п_0Array[3 & 5] = ALPHABETICAL;
        п_0Array[2] = DISTANCE_CLOSEST;
        п_0Array[3] = DISTANCE_FURTHEST;
        п_0Array[4] = NONE;
        return п_0Array;
    }

    private п_0(Comparator<Ř> object) {
        п_0 п_02 = object2;
        Object object2 = object;
        object = п_02;
        ((п_0)((Object)object)).comparator = object2;
    }

    public static п_0[] values() {
        return (п_0[])σ.clone();
    }

    static {
        LEXICOGRAPHICAL = new п_0(Comparator.comparingDouble(ř -> {
            Ř ř2 = ř;
            return -ListHudElement$ListItem.getWidth();
        }));
        ALPHABETICAL = new п_0(Comparator.comparing(ListHudElement$ListItem::toString));
        DISTANCE_CLOSEST = new п_0(Comparator.comparingDouble(Ř::Ԙ));
        DISTANCE_FURTHEST = new п_0(Comparator.comparingDouble(ř -> {
            Ř ř2 = ř;
            return -Ř.Ԙ();
        }));
        NONE = new п_0(null);
        σ = п_0.Ӵ();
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

