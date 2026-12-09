/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.feature.hud;

public final class HudElement$SnapPoint
extends Enum<HudElement$SnapPoint> {
    public static final /* enum */ HudElement$SnapPoint TOP_RIGHT;
    private static final /* synthetic */ HudElement$SnapPoint[] ю;
    public final double x;
    public static final /* enum */ HudElement$SnapPoint BOTTOM_LEFT;
    public static final /* enum */ HudElement$SnapPoint BOTTOM_RIGHT;
    public static final /* enum */ HudElement$SnapPoint TOP_CENTER;
    public final double y;
    public static final /* enum */ HudElement$SnapPoint TOP_LEFT;

    static {
        TOP_LEFT = new HudElement$SnapPoint(0.0, 0.0);
        TOP_CENTER = new HudElement$SnapPoint(0.5, 0.0);
        TOP_RIGHT = new HudElement$SnapPoint(1.0, 0.0);
        BOTTOM_LEFT = new HudElement$SnapPoint(0.0, 1.0);
        BOTTOM_RIGHT = new HudElement$SnapPoint(1.0, 1.0);
        ю = HudElement$SnapPoint.մ();
    }

    public static HudElement$SnapPoint valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(HudElement$SnapPoint.class, string2);
    }

    public static HudElement$SnapPoint[] values() {
        return (HudElement$SnapPoint[])ю.clone();
    }

    private static HudElement$SnapPoint[] մ() {
        HudElement$SnapPoint[] hudElement$SnapPointArray = new HudElement$SnapPoint[5];
        hudElement$SnapPointArray[2 & 5] = TOP_LEFT;
        hudElement$SnapPointArray[2 ^ 3] = TOP_CENTER;
        hudElement$SnapPointArray[2] = TOP_RIGHT;
        hudElement$SnapPointArray[3] = BOTTOM_LEFT;
        hudElement$SnapPointArray[4] = BOTTOM_RIGHT;
        return hudElement$SnapPointArray;
    }

    private HudElement$SnapPoint(double d2, double d3) {
        HudElement$SnapPoint hudElement$SnapPoint;
        int n2 = n;
        HudElement$SnapPoint hudElement$SnapPoint2 = hudElement$SnapPoint = this;
        hudElement$SnapPoint2.x = d2;
        hudElement$SnapPoint2.y = d3;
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

