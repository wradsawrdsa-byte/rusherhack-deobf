/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.shaders.ShaderType
 *  net.minecraft.class_2960
 *  net.minecraft.class_3298
 */
package org.rusherhack.client.impl.render;

import com.mojang.blaze3d.shaders.ShaderType;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import net.minecraft.class_2960;
import net.minecraft.class_3298;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.utils.Version;

public final class Ο
extends Record
implements IFeature {
    public final class_3298 Y;
    public final class_2960 Ӆ;
    public final ShaderType ӄ;
    public final String ȱ;
    private static String[] ӥ;

    @Override
    public final boolean equals(Object object) {
        Ο ο = object2;
        Object object2 = object;
        object = ο;
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{Ο.class, "ȱ;Ӆ;Y;ӄ", "ȱ", "Ӆ", "Y", "ӄ"}, object, object2);
    }

    @Override
    public String getDescription() {
        return "";
    }

    public String ˁ() {
        return this.ȱ;
    }

    public class_3298 Ѹ() {
        return this.Y;
    }

    public ShaderType Ǵ() {
        return this.ӄ;
    }

    public class_2960 ͻ() {
        return this.Ӆ;
    }

    @Override
    public String getName() {
        return this.ȱ;
    }

    public Ο(String string, class_2960 class_29602, class_3298 class_32982, ShaderType object) {
        Ο ο = ο2;
        Ο ο2 = object;
        Object object2 = object = ο;
        Object object3 = object;
        object3.ȱ = string;
        object3.Ӆ = class_29602;
        object2.Y = class_32982;
        object2.ӄ = ο2;
    }

    @Override
    public String getDisplayName() {
        Ο ο = this;
        String string = ο.ȱ;
        int n = String.indexOf(Version.$("B"));
        if (n != -1) {
            String string2 = ο.ȱ;
            return String.substring(n + (3 & 5));
        }
        return IFeature.super.getDisplayName();
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{Ο.class, "ȱ;Ӆ;Y;ӄ", "ȱ", "Ӆ", "Y", "ӄ"}, this);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{Ο.class, "ȱ;Ӆ;Y;ӄ", "ȱ", "Ӆ", "Y", "ӄ"}, this);
    }

    public static void Ǭ(String[] stringArray) {
        ӥ = stringArray;
    }

    public static String[] Ȝ() {
        return ӥ;
    }

    static {
        if (Ο.Ȝ() != null) {
            Ο.Ǭ(new String[2]);
        }
    }
}

