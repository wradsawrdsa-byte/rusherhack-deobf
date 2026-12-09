/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_640
 *  net.minecraft.class_742
 *  net.minecraft.class_8685
 */
package org.rusherhack.client.impl.events.game;

import net.minecraft.class_640;
import net.minecraft.class_742;
import net.minecraft.class_8685;
import org.rusherhack.client.impl.events.game.ϗ;
import org.rusherhack.core.event.type.Event;

public final class ʊ
extends Event {
    private final class_640 ʌ;
    private class_8685 ҵ;
    private final class_742 ģ;
    private boolean Ժ;

    public ʊ(class_8685 class_86852, class_742 class_7422, class_640 object) {
        class_8685 class_86853;
        ʊ ʊ2 = ʊ3;
        ʊ ʊ3 = object;
        object = ʊ2;
        int[] nArray = ϗ.ɝ();
        Object object2 = object;
        Object object3 = object;
        int n = 3 & 4;
        ((ʊ)object3).Ժ = n;
        ((ʊ)object3).ҵ = class_86853 = class_86852;
        object2.ģ = class_7422;
        object2.ʌ = ʊ3;
        int[] nArray2 = nArray;
    }

    public void Ǌ(class_8685 object) {
        ʊ ʊ2 = ʊ3;
        ʊ ʊ3 = object;
        Object object2 = object = ʊ2;
        ʊ ʊ4 = ʊ3;
        ((ʊ)object2).ҵ = ʊ4;
        int n = 3 & 5;
        ((ʊ)object2).Ժ = n;
    }

    public boolean խ() {
        return this.Ժ;
    }

    public class_640 ʬ() {
        return this.ʌ;
    }

    public class_8685 Ѹ() {
        return this.ҵ;
    }

    public class_742 բ() {
        return this.ģ;
    }
}

