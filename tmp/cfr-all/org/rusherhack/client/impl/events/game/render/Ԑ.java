/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1735
 *  net.minecraft.class_332
 */
package org.rusherhack.client.impl.events.game.render;

import net.minecraft.class_1735;
import net.minecraft.class_332;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;

public final class Ԑ
extends EventCancellable {
    private final class_332 Ŷ;
    private final class_1735 в;

    public class_1735 Ĺ() {
        return this.в;
    }

    @Override
    public Stage getPreferredStage() {
        return Stage.POST;
    }

    public class_332 φ() {
        return this.Ŷ;
    }

    public Ԑ(class_332 class_3322, class_1735 object) {
        Ԑ ԑ = ԑ2;
        Ԑ ԑ2 = object;
        Object object2 = object = ԑ;
        object2.Ŷ = class_3322;
        object2.в = ԑ2;
    }
}

