/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.setting;

public final class ColorSetting$RainbowMode
extends Enum<ColorSetting$RainbowMode> {
    public static final /* enum */ ColorSetting$RainbowMode RAINBOW;
    public static final /* enum */ ColorSetting$RainbowMode DEFAULT;
    public static final /* enum */ ColorSetting$RainbowMode GRADIENT;
    private static final /* synthetic */ ColorSetting$RainbowMode[] ң;

    public static ColorSetting$RainbowMode valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(ColorSetting$RainbowMode.class, string2);
    }

    private ColorSetting$RainbowMode() {
        int n2 = n;
        ColorSetting$RainbowMode colorSetting$RainbowMode = this;
    }

    private static ColorSetting$RainbowMode[] ʪ() {
        ColorSetting$RainbowMode[] colorSetting$RainbowModeArray = new ColorSetting$RainbowMode[3];
        colorSetting$RainbowModeArray[2 & 5] = DEFAULT;
        colorSetting$RainbowModeArray[4 ^ 5] = RAINBOW;
        colorSetting$RainbowModeArray[2] = GRADIENT;
        return colorSetting$RainbowModeArray;
    }

    public static ColorSetting$RainbowMode[] values() {
        return (ColorSetting$RainbowMode[])ң.clone();
    }

    static {
        DEFAULT = new ColorSetting$RainbowMode();
        RAINBOW = new ColorSetting$RainbowMode();
        GRADIENT = new ColorSetting$RainbowMode();
        ң = ColorSetting$RainbowMode.ʪ();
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

