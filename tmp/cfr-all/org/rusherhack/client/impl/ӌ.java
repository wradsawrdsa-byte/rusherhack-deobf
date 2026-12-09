/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

public final class ӌ
extends Enum<ӌ> {
    public static final /* enum */ ӌ CROSSHAIR_PRIORITY;
    private static final /* synthetic */ ӌ[] Ѵ;
    public static final /* enum */ ӌ ENTITIES_BLOCKING;
    public static final /* enum */ ӌ DAMAGE_PRIORITY;
    public static final /* enum */ ӌ OUT_OF_RANGE;
    public static final /* enum */ ӌ INVALID_BLOCK;
    public static final /* enum */ ӌ SUCCESS;
    public static final /* enum */ ӌ SELF_DAMAGE;
    public static final /* enum */ ӌ DAMAGE_RATIO;
    public static final /* enum */ ӌ ABOVE_NOT_EMPTY;
    public static final /* enum */ ӌ INVALID_FACES;
    public static final /* enum */ ӌ OUT_OF_WALL_RANGE;

    static {
        INVALID_BLOCK = new ӌ();
        ABOVE_NOT_EMPTY = new ӌ();
        OUT_OF_RANGE = new ӌ();
        OUT_OF_WALL_RANGE = new ӌ();
        INVALID_FACES = new ӌ();
        ENTITIES_BLOCKING = new ӌ();
        SELF_DAMAGE = new ӌ();
        DAMAGE_RATIO = new ӌ();
        CROSSHAIR_PRIORITY = new ӌ();
        DAMAGE_PRIORITY = new ӌ();
        SUCCESS = new ӌ();
        Ѵ = ӌ.Ǻ();
    }

    public static ӌ valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(ӌ.class, string2);
    }

    private static ӌ[] Ǻ() {
        ӌ[] ӌArray = new ӌ[11];
        ӌArray[3 & 4] = INVALID_BLOCK;
        ӌArray[5 >> 2] = ABOVE_NOT_EMPTY;
        ӌArray[2] = OUT_OF_RANGE;
        ӌArray[3] = OUT_OF_WALL_RANGE;
        ӌArray[4] = INVALID_FACES;
        ӌArray[5] = ENTITIES_BLOCKING;
        ӌArray[6] = SELF_DAMAGE;
        ӌArray[7] = DAMAGE_RATIO;
        ӌArray[8] = CROSSHAIR_PRIORITY;
        ӌArray[9] = DAMAGE_PRIORITY;
        ӌArray[10] = SUCCESS;
        return ӌArray;
    }

    public static ӌ[] values() {
        return (ӌ[])Ѵ.clone();
    }

    private ӌ() {
        int n2 = n;
        ӌ ӌ2 = this;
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

