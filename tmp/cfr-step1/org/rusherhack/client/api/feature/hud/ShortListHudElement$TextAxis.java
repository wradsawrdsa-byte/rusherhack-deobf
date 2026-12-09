/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.feature.hud;

public final class ShortListHudElement$TextAxis
extends Enum<ShortListHudElement$TextAxis> {
    public static final /* enum */ ShortListHudElement$TextAxis X = new ShortListHudElement$TextAxis();
    public static final /* enum */ ShortListHudElement$TextAxis Y = new ShortListHudElement$TextAxis();
    private static final /* synthetic */ ShortListHudElement$TextAxis[] Ģ;

    static {
        Ģ = ShortListHudElement$TextAxis.ɨ();
    }

    public static ShortListHudElement$TextAxis valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(ShortListHudElement$TextAxis.class, string2);
    }

    private ShortListHudElement$TextAxis() {
        int n2 = n;
        ShortListHudElement$TextAxis shortListHudElement$TextAxis = this;
    }

    public static ShortListHudElement$TextAxis[] values() {
        return (ShortListHudElement$TextAxis[])Ģ.clone();
    }

    private static ShortListHudElement$TextAxis[] ɨ() {
        ShortListHudElement$TextAxis[] shortListHudElement$TextAxisArray = new ShortListHudElement$TextAxis[2];
        shortListHudElement$TextAxisArray[3 ^ 3] = X;
        shortListHudElement$TextAxisArray[3 >> 1] = Y;
        return shortListHudElement$TextAxisArray;
    }
}

