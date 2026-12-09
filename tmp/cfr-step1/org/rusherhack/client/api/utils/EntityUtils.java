/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1297
 *  net.minecraft.class_1542
 *  net.minecraft.class_1799
 *  net.minecraft.class_243
 *  net.minecraft.class_2561
 */
package org.rusherhack.client.api.utils;

import net.minecraft.class_1297;
import net.minecraft.class_1542;
import net.minecraft.class_1799;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.core.utils.MathUtils;

public final class EntityUtils
implements Globals {
    public static String getNameForEntity(class_1297 object) {
        String string = ItemUtils.ү();
        class_1297 class_12972 = object;
        if (class_12972 instanceof class_1542) {
            class_1542 class_15422 = (class_1542)class_12972;
            class_1297 class_12973 = class_12972;
            class_2561 class_25612 = class_1297.method_5477();
            object = class_2561.getString();
            class_1542 class_15423 = class_15422;
            class_1799 class_17992 = class_1542.method_6983();
            int n = class_1799.method_7947();
            if (n > 5 >> 2) {
                object = (String)object + " x" + n;
            }
            return object;
        }
        class_1297 class_12974 = class_12972;
        class_2561 class_25613 = class_1297.method_5477();
        return class_2561.getString();
    }

    public static class_243 interpolateEntityVec(class_1297 class_12972, float f) {
        float f2 = f;
        class_1297 class_12973 = class_12972;
        float f3 = f2;
        double[] dArray = EntityUtils.interpolateEntityPosition(class_12973, f3);
        return new class_243(dArray[5 >> 3], dArray[5 >> 2], dArray[2]);
    }

    public static double[] interpolateEntityPosition(class_1297 class_12972, float f) {
        String string = ItemUtils.ү();
        float f2 = f;
        class_1297 class_12973 = class_12972;
        if (class_12973.field_6012 == 0) {
            double[] dArray = new double[3];
            double[] dArray2 = dArray;
            (3 & 4)[class_12973] = class_1297.method_23317();
            double[] dArray3 = dArray;
            (3 & 5)[class_12973] = class_1297.method_23318();
            double[] dArray4 = dArray;
            2[class_12973] = class_1297.method_23321();
            return dArray;
        }
        class_1297 class_12974 = class_12973;
        class_1297 class_12975 = class_12974;
        class_1297 class_12976 = class_12974;
        class_1297 class_12977 = class_12973;
        class_1297 class_12978 = class_12977;
        double d2 = MathUtils.interpolate(class_1297.method_23317(), class_12977.field_6014, f2);
        double d3 = MathUtils.interpolate(class_1297.method_23318(), class_12973.field_6036, f2);
        double d4 = MathUtils.interpolate(class_1297.method_23321(), class_12973.field_5969, f2);
        double[] dArray = new double[3];
        dArray[3 >> 2] = d2;
        dArray[5 >> 2] = d3;
        dArray[2] = d4;
        return dArray;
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

