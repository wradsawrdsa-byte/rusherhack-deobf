/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_243
 *  net.minecraft.class_3532
 *  net.minecraft.class_746
 */
package org.rusherhack.client.api.utils;

import net.minecraft.class_243;
import net.minecraft.class_3532;
import net.minecraft.class_746;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.core.setting.Setting;

public final class RotationUtils
implements Globals {
    public static float[] getRotations(class_243 class_2432, class_243 class_2433) {
        class_243 class_2434 = class_2432;
        class_2432 = class_2433;
        class_2433 = class_2434;
        String string = ItemUtils.ү();
        class_746 class_7462 = Globals.mc.field_1724;
        float f = class_746.method_36454();
        float f2 = class_746.method_36455();
        class_746 class_7463 = Globals.mc.field_1724;
        class_243 class_2435 = class_2432;
        float f3 = (float)(class_2435.field_1352 - class_2433.field_1352);
        float f4 = (float)(class_2435.field_1351 - class_2433.field_1351);
        float f5 = (float)(class_2435.field_1350 - class_2433.field_1350);
        float f6 = f3;
        float f7 = f5;
        float f8 = class_3532.method_15355((float)(f6 * f6 + f7 * f7));
        f3 = (float)Math.toDegrees(class_3532.method_15349((double)f5, (double)f3)) - 90.0f;
        f4 = (float)(-Math.toDegrees(class_3532.method_15349((double)f4, (double)f8)));
        float[] fArray = new float[2];
        float f9 = f;
        fArray[5 >> 3] = f9 + class_3532.method_15393((float)(f3 - f9));
        float f10 = f2;
        fArray[2 ^ 3] = f10 + class_3532.method_15393((float)(f4 - f10));
        if (class_7463 != null) {
            Setting.Ǭ(false);
        }
        return fArray;
    }

    public static float[] getRotations(class_243 class_2432) {
        class_746 class_7462 = Globals.mc.field_1724;
        class_243 class_2433 = class_2432;
        return RotationUtils.getRotations(class_746.method_33571(), class_2433);
    }
}

