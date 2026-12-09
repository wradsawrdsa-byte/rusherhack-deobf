/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.ui.window;

public final class WindowHandlerBase$WindowSide
extends Enum<WindowHandlerBase$WindowSide> {
    public static final /* enum */ WindowHandlerBase$WindowSide BOTTOM;
    public static final /* enum */ WindowHandlerBase$WindowSide RIGHT;
    public static final /* enum */ WindowHandlerBase$WindowSide LEFT;
    public static final /* enum */ WindowHandlerBase$WindowSide TOP;
    private static final /* synthetic */ WindowHandlerBase$WindowSide[] ѕ;

    static {
        LEFT = new WindowHandlerBase$WindowSide();
        TOP = new WindowHandlerBase$WindowSide();
        RIGHT = new WindowHandlerBase$WindowSide();
        BOTTOM = new WindowHandlerBase$WindowSide();
        ѕ = WindowHandlerBase$WindowSide.Պ();
    }

    public static WindowHandlerBase$WindowSide[] values() {
        return (WindowHandlerBase$WindowSide[])ѕ.clone();
    }

    private static WindowHandlerBase$WindowSide[] Պ() {
        WindowHandlerBase$WindowSide[] windowHandlerBase$WindowSideArray = new WindowHandlerBase$WindowSide[4];
        windowHandlerBase$WindowSideArray[2 & 5] = LEFT;
        windowHandlerBase$WindowSideArray[3 & 5] = TOP;
        windowHandlerBase$WindowSideArray[2] = RIGHT;
        windowHandlerBase$WindowSideArray[3] = BOTTOM;
        return windowHandlerBase$WindowSideArray;
    }

    public static WindowHandlerBase$WindowSide valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(WindowHandlerBase$WindowSide.class, string2);
    }

    private WindowHandlerBase$WindowSide() {
        int n2 = n;
        WindowHandlerBase$WindowSide windowHandlerBase$WindowSide = this;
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

