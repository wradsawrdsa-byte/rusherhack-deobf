/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.feature.hud;

public final class ListHudElement$ColorMode
extends Enum<ListHudElement$ColorMode> {
    public static final /* enum */ ListHudElement$ColorMode DYNAMIC = new ListHudElement$ColorMode();
    public static final /* enum */ ListHudElement$ColorMode STATIC = new ListHudElement$ColorMode();
    private static final /* synthetic */ ListHudElement$ColorMode[] b;

    public static ListHudElement$ColorMode[] values() {
        return (ListHudElement$ColorMode[])b.clone();
    }

    public static ListHudElement$ColorMode valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(ListHudElement$ColorMode.class, string2);
    }

    private static ListHudElement$ColorMode[] ɱ() {
        ListHudElement$ColorMode[] listHudElement$ColorModeArray = new ListHudElement$ColorMode[2];
        listHudElement$ColorModeArray[3 >> 2] = DYNAMIC;
        listHudElement$ColorModeArray[2 ^ 3] = STATIC;
        return listHudElement$ColorModeArray;
    }

    static {
        b = ListHudElement$ColorMode.ɱ();
    }

    private ListHudElement$ColorMode() {
        int n2 = n;
        ListHudElement$ColorMode listHudElement$ColorMode = this;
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

