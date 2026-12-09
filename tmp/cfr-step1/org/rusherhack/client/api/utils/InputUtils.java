/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1041
 *  net.minecraft.class_310
 *  net.minecraft.class_312
 */
package org.rusherhack.client.api.utils;

import net.minecraft.class_1041;
import net.minecraft.class_310;
import net.minecraft.class_312;
import org.rusherhack.client.api.Globals;

public final class InputUtils
implements Globals {
    public static double getMouseY() {
        class_312 class_3122 = Globals.mc.field_1729;
        double d2 = class_312.method_1604();
        class_310 class_3102 = Globals.mc;
        reference v3 = class_310.method_22683() * (double)class_1041.method_4502();
        class_310 class_3103 = Globals.mc;
        return (double)(class_310.method_22683() / (double)class_1041.method_4507());
    }

    public static double getMouseX() {
        class_312 class_3122 = Globals.mc.field_1729;
        double d2 = class_312.method_1603();
        class_310 class_3102 = Globals.mc;
        reference v3 = class_310.method_22683() * (double)class_1041.method_4486();
        class_310 class_3103 = Globals.mc;
        return (double)(class_310.method_22683() / (double)class_1041.method_4480());
    }
}

