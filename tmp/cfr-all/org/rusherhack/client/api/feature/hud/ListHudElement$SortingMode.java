/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.feature.hud;

import java.util.Comparator;
import org.rusherhack.client.api.feature.hud.ListHudElement$ListItem;

public final class ListHudElement$SortingMode
extends Enum<ListHudElement$SortingMode> {
    public static final /* enum */ ListHudElement$SortingMode ALPHABETICAL;
    public static final /* enum */ ListHudElement$SortingMode LEXICOGRAPHICAL;
    public final Comparator<ListHudElement$ListItem> comparator;
    private static final /* synthetic */ ListHudElement$SortingMode[] Ұ;

    public static ListHudElement$SortingMode[] values() {
        return (ListHudElement$SortingMode[])Ұ.clone();
    }

    public static ListHudElement$SortingMode valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(ListHudElement$SortingMode.class, string2);
    }

    private ListHudElement$SortingMode(Comparator<ListHudElement$ListItem> object) {
        ListHudElement$SortingMode listHudElement$SortingMode = object2;
        Object object2 = object;
        object = listHudElement$SortingMode;
        ((ListHudElement$SortingMode)((Object)object)).comparator = object2;
    }

    private static ListHudElement$SortingMode[] Ө() {
        ListHudElement$SortingMode[] listHudElement$SortingModeArray = new ListHudElement$SortingMode[2];
        listHudElement$SortingModeArray[3 >> 2] = LEXICOGRAPHICAL;
        listHudElement$SortingModeArray[3 >> 1] = ALPHABETICAL;
        return listHudElement$SortingModeArray;
    }

    static {
        LEXICOGRAPHICAL = new ListHudElement$SortingMode(Comparator.comparingDouble(listHudElement$ListItem -> {
            ListHudElement$ListItem listHudElement$ListItem2 = listHudElement$ListItem;
            return -ListHudElement$ListItem.getWidth();
        }));
        ALPHABETICAL = new ListHudElement$SortingMode(Comparator.comparing(ListHudElement$ListItem::toString));
        Ұ = ListHudElement$SortingMode.Ө();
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

