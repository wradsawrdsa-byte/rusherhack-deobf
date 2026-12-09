/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_2248
 */
package org.rusherhack.client.impl.events.game;

import net.minecraft.class_2248;
import org.rusherhack.core.event.type.Event;

public final class Ȼ
extends Event {
    private final class_2248 Ŏ;
    private float ɵ;

    public void Ǐ(float f) {
        float f2;
        float f3 = f;
        Ȼ ȼ = this;
        ȼ.ɵ = f2 = f3;
    }

    public class_2248 ҭ() {
        return this.Ŏ;
    }

    public Ȼ(class_2248 class_22482, float f) {
        float f2;
        Ȼ ȼ;
        float f3 = f;
        Ȼ ȼ2 = ȼ = this;
        ȼ2.Ŏ = class_22482;
        ȼ2.ɵ = f2 = f3;
    }

    public float A() {
        return this.ɵ;
    }
}

