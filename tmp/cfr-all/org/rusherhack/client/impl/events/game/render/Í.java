/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_11659
 *  net.minecraft.class_4587
 */
package org.rusherhack.client.impl.events.game.render;

import net.minecraft.class_11659;
import net.minecraft.class_4587;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;

public final class Í
extends EventCancellable {
    private final float Ӕ;
    private final class_4587 Є;
    private class_11659 Р;

    public void ԇ(class_11659 object) {
        Í í2 = í3;
        Í í3 = object;
        object = í2;
        Í í4 = í3;
        ((Í)object).Р = í4;
    }

    @Override
    public Stage getPreferredStage() {
        return Stage.PRE;
    }

    public class_11659 Õ() {
        return this.Р;
    }

    public class_4587 º() {
        return this.Є;
    }

    public float Ǵ() {
        return this.Ӕ;
    }

    public Í(class_4587 class_45872, float f, class_11659 object) {
        Í í2 = í3;
        Í í3 = object;
        Object object2 = object = í2;
        object.Є = class_45872;
        object2.Ӕ = f;
        Í í4 = í3;
        ((Í)object2).Р = í4;
    }

    @Override
    public Stage getStage() {
        return super.getStage();
    }
}

