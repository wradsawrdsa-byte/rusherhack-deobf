/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1799
 *  net.minecraft.class_332
 */
package org.rusherhack.client.impl.events.game.render;

import net.minecraft.class_1799;
import net.minecraft.class_332;
import org.rusherhack.core.event.type.Event;

public final class ʰ
extends Event {
    private final int ŉ;
    private final int Ҕ;
    private final class_332 Ɋ;
    private final class_1799 ѧ;
    private final float Ɲ;

    public int ń() {
        return this.ŉ;
    }

    public class_332 Ƈ() {
        return this.Ɋ;
    }

    public float Ă() {
        return this.Ɲ;
    }

    public int є() {
        return this.Ҕ;
    }

    public ʰ(class_332 class_3322, int n, int n2, float f, class_1799 object) {
        ʰ ʰ2 = ʰ3;
        ʰ ʰ3 = object;
        Object object2 = object = ʰ2;
        Object object3 = object;
        object.Ɋ = class_3322;
        object3.ŉ = n;
        object3.Ҕ = n2;
        object2.Ɲ = f;
        object2.ѧ = ʰ3;
    }

    public class_1799 ʜ() {
        return this.ѧ;
    }
}

