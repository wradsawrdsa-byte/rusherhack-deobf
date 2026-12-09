/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.system;

public final class Colors$ColorMode
extends Enum<Colors$ColorMode> {
    public static final /* enum */ Colors$ColorMode STATIC;
    public static final /* enum */ Colors$ColorMode DISTANCE;
    private static final /* synthetic */ Colors$ColorMode[] Ñ;
    private static boolean Զ;

    private Colors$ColorMode() {
        int n2 = n;
        Colors$ColorMode colors$ColorMode = this;
    }

    public static Colors$ColorMode valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(Colors$ColorMode.class, string2);
    }

    private static Colors$ColorMode[] Ó() {
        Colors$ColorMode[] colors$ColorModeArray = new Colors$ColorMode[2];
        colors$ColorModeArray[3 >> 2] = STATIC;
        colors$ColorModeArray[3 >> 1] = DISTANCE;
        return colors$ColorModeArray;
    }

    static {
        if (Colors$ColorMode.S()) {
            Colors$ColorMode.В(true);
        }
        STATIC = new Colors$ColorMode();
        DISTANCE = new Colors$ColorMode();
        Ñ = Colors$ColorMode.Ó();
    }

    public static Colors$ColorMode[] values() {
        return (Colors$ColorMode[])Ñ.clone();
    }

    public static void В(boolean bl) {
        Զ = bl;
    }

    public static boolean S() {
        return Զ;
    }

    public static boolean ɻ() {
        boolean bl = Colors$ColorMode.S();
        return true;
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

