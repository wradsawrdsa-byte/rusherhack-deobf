/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_11767$class_12238
 *  net.minecraft.class_11768
 *  net.minecraft.class_2583
 *  net.minecraft.class_379
 */
package org.rusherhack.mixin.util;

import net.minecraft.class_11767;
import net.minecraft.class_11768;
import net.minecraft.class_2583;
import net.minecraft.class_379;
import org.rusherhack.mixin.util.ȟ;

public final class ControlCharacterGlyph
implements class_11768 {
    private final class_379 ũ;
    public static final ControlCharacterGlyph INSTANCE = new ControlCharacterGlyph(9.0f);

    public class_11767.class_12238 method_73399(float f, float f2, int n, int n2, class_2583 object, float f3, float f4) {
        ControlCharacterGlyph controlCharacterGlyph = controlCharacterGlyph2;
        ControlCharacterGlyph controlCharacterGlyph2 = object;
        object = controlCharacterGlyph;
        int n3 = ȟ.Մ();
        class_379 class_3792 = ((ControlCharacterGlyph)object).ũ;
        float f5 = class_379.method_16798((boolean)class_2583.method_10984());
        return new ȟ(f, f2, f5, (class_2583)controlCharacterGlyph2);
    }

    public class_379 method_73398() {
        return this.ũ;
    }

    private ControlCharacterGlyph(float f) {
        float f2 = f;
        ControlCharacterGlyph controlCharacterGlyph = this;
        controlCharacterGlyph.ũ = class_379.method_73329((float)f2);
    }
}

