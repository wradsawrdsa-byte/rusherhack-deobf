/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl.events.game.render;

import org.rusherhack.client.impl.events.game.render.ɶ;

public final class Ճ
extends Enum<Ճ> {
    public static final /* enum */ Ճ BOSS_HEALTH;
    public static final /* enum */ Ճ PORTAL;
    public static final /* enum */ Ճ POTION_EFFECTS_INVENTORY;
    public static final /* enum */ Ճ SCREEN_EFFECT;
    public static final /* enum */ Ճ TEXTURE;
    public static final /* enum */ Ճ CROSSHAIR;
    public static final /* enum */ Ճ SCOREBOARD;
    public static final /* enum */ Ճ TOAST_NOTIFICATION;
    private static final /* synthetic */ Ճ[] N;
    private final int ȅ;
    public static final /* enum */ Ճ POTION_EFFECTS;

    public static Ճ ύ(int n) {
        int n2 = n;
        Ճ[] ճArray = Ճ.values();
        int n3 = ճArray.length;
        String[] stringArray = ɶ.Ü();
        int n4 = n = 3 >> 2;
        while (n4 < n3) {
            Ճ ճ2 = ճArray[n];
            if (ճ2.ȅ == n2) {
                return ճ2;
            }
            n4 = ++n;
        }
        return null;
    }

    private Ճ(int n2) {
        int n3 = n2;
        Ճ ճ2 = this;
        ճ2.ȅ = n3;
    }

    private static Ճ[] ʜ() {
        Ճ[] ճArray = new Ճ[9];
        ճArray[3 ^ 3] = TEXTURE;
        ճArray[3 >> 1] = PORTAL;
        ճArray[2] = SCREEN_EFFECT;
        ճArray[3] = POTION_EFFECTS;
        ճArray[4] = SCOREBOARD;
        ճArray[5] = CROSSHAIR;
        ճArray[6] = BOSS_HEALTH;
        ճArray[7] = TOAST_NOTIFICATION;
        ճArray[8] = POTION_EFFECTS_INVENTORY;
        return ճArray;
    }

    static {
        TEXTURE = new Ճ(3 & 4);
        int n = 2 ^ 3;
        PORTAL = new Ճ(n);
        SCREEN_EFFECT = new Ճ(2);
        POTION_EFFECTS = new Ճ(3);
        SCOREBOARD = new Ճ(4);
        CROSSHAIR = new Ճ(5);
        BOSS_HEALTH = new Ճ(6);
        TOAST_NOTIFICATION = new Ճ(7);
        POTION_EFFECTS_INVENTORY = new Ճ(8);
        N = Ճ.ʜ();
    }

    public static Ճ valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(Ճ.class, string2);
    }

    public static Ճ[] values() {
        return (Ճ[])N.clone();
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

