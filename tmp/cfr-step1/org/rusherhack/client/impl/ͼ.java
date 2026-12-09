/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1799
 *  net.minecraft.class_327
 *  net.minecraft.class_332
 *  net.minecraft.class_5632
 *  net.minecraft.class_5684
 *  org.joml.Matrix3x2fStack
 */
package org.rusherhack.client.impl;

import java.util.function.Predicate;
import net.minecraft.class_1799;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_5632;
import net.minecraft.class_5684;
import org.joml.Matrix3x2fStack;
import org.rusherhack.client.api.utils.InputUtils;

public abstract class ͼ
implements class_5684,
class_5632 {
    private class_1799 ѯ;
    private final Predicate<class_1799> Ө;
    private static int ǡ;

    public abstract void դ(class_332 var1, Matrix3x2fStack var2, double var3, double var5, double var7, double var9);

    public ͼ(Predicate<class_1799> object) {
        class_1799 class_17992;
        ͼ ͼ2 = object2;
        Object object2 = object;
        object = ͼ2;
        object();
        ((ͼ)object).ѯ = class_17992 = class_1799.field_8037;
        ((ͼ)object).Ө = object2;
    }

    public boolean Ϗ(class_1799 object) {
        int n = ͼ.ǘ();
        ͼ ͼ2 = ͼ3;
        ͼ ͼ3 = object;
        object = ͼ2;
        Predicate<class_1799> predicate = ((ͼ)object).Ө;
        if (Predicate.test(ͼ3)) {
            ͼ ͼ4 = ͼ3;
            ((ͼ)object).ѯ = ͼ4;
            return (3 & 5) != 0;
        }
        return false;
    }

    public class_1799 Υ() {
        return this.ѯ;
    }

    public void method_32666(class_327 class_3272, int n, int n2, int n3, int n4, class_332 object) {
        ͼ ͼ2 = ͼ3;
        ͼ ͼ3 = object;
        object = ͼ2;
        ͼ ͼ4 = ͼ3;
        class_3272 = class_332.method_51448();
        double d2 = InputUtils.getMouseX();
        double d3 = InputUtils.getMouseY();
        Object object2 = object;
        double d4 = d3;
        double d5 = d2;
        double d6 = n2;
        double d7 = n;
        class_327 class_3273 = class_3272;
        ͼ.դ((class_332)ͼ3, (Matrix3x2fStack)class_3273, d7, d6, d5, d4);
    }

    public Predicate<class_1799> ĉ() {
        return this.Ө;
    }

    public float ѯ() {
        return 1.0f;
    }

    public static void ϝ(int n) {
        ǡ = n;
    }

    public static int ǘ() {
        return ǡ;
    }

    public static int Ӆ() {
        int n = ͼ.ǘ();
        if (n == 0) {
            return 29;
        }
        return 0;
    }

    static {
        if (ͼ.Ӆ() == 0) {
            ͼ.ϝ(2);
        }
    }
}

