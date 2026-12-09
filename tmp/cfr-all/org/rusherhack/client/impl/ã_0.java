/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

/*
 * Renamed from org.rusherhack.client.impl.ã
 */
public final class ã_0
extends Enum<ã_0> {
    public static final /* enum */ ã_0 X = new ã_0();
    private static final /* synthetic */ ã_0[] ό;
    public static final /* enum */ ã_0 Y = new ã_0();

    private static ã_0[] ӂ() {
        ã_0[] ã_0Array = new ã_0[2];
        ã_0Array[2 & 5] = X;
        ã_0Array[4 ^ 5] = Y;
        return ã_0Array;
    }

    static {
        ό = ã_0.ӂ();
    }

    private ã_0() {
        int n2 = n;
        ã_0 ã_02 = this;
    }

    public static ã_0 valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(ã_0.class, string2);
    }

    public static ã_0[] values() {
        return (ã_0[])ό.clone();
    }
}

