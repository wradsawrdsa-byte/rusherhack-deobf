/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1268
 *  net.minecraft.class_1297
 *  net.minecraft.class_2338
 *  net.minecraft.class_3965
 *  org.jetbrains.annotations.Nullable
 */
package org.rusherhack.client;

import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_2338;
import net.minecraft.class_3965;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.client.api.system.IInteractions;
import org.rusherhack.client.Ê;

public final class ʤ
implements IInteractions {
    public static final ʤ Ѓ = new ʤ();

    @Override
    @Nullable
    public class_3965 getBlockHitResult(class_2338 class_23382, boolean bl, boolean bl2, double d2) {
        boolean bl3 = bl2;
        ʤ ʤ2 = this;
        double d3 = d2;
        boolean bl4 = bl3;
        boolean bl5 = bl;
        return Ê.ѥ(class_23382, bl5, bl4, d3);
    }

    @Override
    public boolean useBlock(class_2338 class_23382, class_1268 class_12682, boolean bl, boolean bl2) {
        boolean bl3 = bl2;
        ʤ ʤ2 = this;
        boolean bl4 = bl3;
        boolean bl5 = bl;
        class_1268 class_12683 = class_12682;
        return Ê.ɭ(class_23382, class_12683, bl5, bl4);
    }

    @Override
    @Nullable
    public class_3965 getBlockPlaceHitResult(class_2338 class_23382, boolean bl, boolean bl2, double d2) {
        boolean bl3 = bl2;
        ʤ ʤ2 = this;
        double d3 = d2;
        boolean bl4 = bl3;
        boolean bl5 = bl;
        return Ê.Ɂ(class_23382, bl5, bl4, d3);
    }

    private ʤ() {
    }

    @Override
    public boolean placeBlock(class_2338 class_23382, class_1268 class_12682, boolean bl) {
        boolean bl2 = bl;
        ʤ ʤ2 = this;
        boolean bl3 = bl2;
        boolean bl4 = 3 & 5;
        class_1268 class_12683 = class_12682;
        return Ê.Š(class_23382, class_12683, bl4, bl3);
    }

    @Override
    public boolean useEntity(class_1297 class_12972, class_1268 object) {
        ʤ ʤ2 = ʤ3;
        ʤ ʤ3 = object;
        object = ʤ2;
        ʤ ʤ4 = ʤ3;
        return Ê.ћ(class_12972, (class_1268)ʤ4);
    }

    @Override
    public boolean useBlock(class_3965 class_39652, class_1268 class_12682, boolean bl) {
        boolean bl2 = bl;
        ʤ ʤ2 = this;
        boolean bl3 = bl2;
        class_1268 class_12683 = class_12682;
        return Ê.Ŏ(class_39652, class_12683, bl3);
    }
}

