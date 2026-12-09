/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.utils.objects;

public final class PlayerRelation$State
extends Enum<PlayerRelation$State> {
    public static final /* enum */ PlayerRelation$State NEUTRAL;
    public static final /* enum */ PlayerRelation$State ENEMY;
    private static final /* synthetic */ PlayerRelation$State[] à;
    public static final /* enum */ PlayerRelation$State FRIEND;

    private static PlayerRelation$State[] Ͽ() {
        PlayerRelation$State[] playerRelation$StateArray = new PlayerRelation$State[3];
        playerRelation$StateArray[3 ^ 3] = FRIEND;
        playerRelation$StateArray[3 & 5] = ENEMY;
        playerRelation$StateArray[2] = NEUTRAL;
        return playerRelation$StateArray;
    }

    public static PlayerRelation$State valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(PlayerRelation$State.class, string2);
    }

    private PlayerRelation$State() {
        int n2 = n;
        PlayerRelation$State playerRelation$State = this;
    }

    static {
        FRIEND = new PlayerRelation$State();
        ENEMY = new PlayerRelation$State();
        NEUTRAL = new PlayerRelation$State();
        à = PlayerRelation$State.Ͽ();
    }

    public static PlayerRelation$State[] values() {
        return (PlayerRelation$State[])à.clone();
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

