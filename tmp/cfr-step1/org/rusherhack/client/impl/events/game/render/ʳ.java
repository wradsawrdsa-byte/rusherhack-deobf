/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_332
 */
package org.rusherhack.client.impl.events.game.render;

import net.minecraft.class_332;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;

public final class ʳ
extends EventCancellable {
    private final class_332 ҹ;
    private final int о;
    private final int ȶ;
    private final int Е;

    public class_332 Ȯ() {
        return this.ҹ;
    }

    public int ş() {
        return this.о;
    }

    public ʳ(class_332 class_3322, int n, int n2, int n3) {
        ʳ ʳ2;
        int n4 = n3;
        ʳ ʳ3 = ʳ2 = this;
        ʳ ʳ4 = ʳ2;
        ʳ4.ҹ = class_3322;
        ʳ4.о = n;
        ʳ3.ȶ = n2;
        ʳ3.Е = n4;
    }

    @Override
    public Stage getPreferredStage() {
        return Stage.PRE;
    }

    public int ҳ() {
        return this.Е;
    }

    public int γ() {
        return this.ȶ;
    }
}

