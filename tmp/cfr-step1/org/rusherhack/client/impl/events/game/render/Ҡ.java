/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_2394
 *  net.minecraft.class_703
 *  org.jetbrains.annotations.Nullable
 */
package org.rusherhack.client.impl.events.game.render;

import net.minecraft.class_2394;
import net.minecraft.class_703;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.client.impl.events.game.render.ɶ;

public final class Ҡ
extends ɶ {
    private final double Ә;
    private final double ј;
    @Nullable
    private final class_2394 ɔ;
    @Nullable
    private final class_703 ƫ;
    private final double Ն;

    public double Ֆ() {
        return this.Ә;
    }

    public class_703 ƚ() {
        return this.ƫ;
    }

    public class_2394 Ӗ() {
        return this.ɔ;
    }

    public Ҡ(class_703 object, double d2, double d3, double d4) {
        Ҡ ҡ = ҡ2;
        Ҡ ҡ2 = object;
        Object object2 = object = ҡ;
        Object object3 = object;
        object.ɔ = null;
        object3.ƫ = ҡ2;
        object3.Ն = d2;
        object2.ј = d3;
        object2.Ә = d4;
    }

    public Ҡ(class_2394 object, double d2, double d3, double d4) {
        Ҡ ҡ = ҡ2;
        Ҡ ҡ2 = object;
        Object object2 = object = ҡ;
        Object object3 = object;
        object.ɔ = ҡ2;
        object3.ƫ = null;
        object3.Ն = d2;
        object2.ј = d3;
        object2.Ә = d4;
    }

    public double Ҹ() {
        return this.Ն;
    }

    public double c() {
        return this.ј;
    }
}

