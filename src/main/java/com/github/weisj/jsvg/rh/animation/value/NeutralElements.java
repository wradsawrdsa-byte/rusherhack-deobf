/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package com.github.weisj.jsvg.rh.animation.value;

import com.github.weisj.jsvg.rh.attributes.value.ConstantFloatList;
import com.github.weisj.jsvg.rh.attributes.value.ConstantLengthTransform;
import com.github.weisj.jsvg.rh.attributes.value.FloatListValue;
import com.github.weisj.jsvg.rh.attributes.value.LengthValue;
import com.github.weisj.jsvg.rh.attributes.value.PercentageValue;
import com.github.weisj.jsvg.rh.attributes.value.TransformValue;
import com.github.weisj.jsvg.rh.geometry.size.Length;
import com.github.weisj.jsvg.rh.geometry.size.Percentage;
import org.jetbrains.annotations.NotNull;

public final class NeutralElements {
    @NotNull
    public static final LengthValue NEUTRAL_LENGTH = Length.ZERO;
    @NotNull
    public static final PercentageValue NEUTRAL_PERCENTAGE = Percentage.ONE;
    @NotNull
    public static final TransformValue NEUTRAL_TRANSFORM = ConstantLengthTransform.IDENTITY;
    @NotNull
    public static final FloatListValue NEUTRAL_FLOAT_LIST = ConstantFloatList.EMPTY;

    private NeutralElements() {
    }
}

