/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_332
 *  net.minecraft.class_342
 */
package org.rusherhack.client.impl.events.game.render;

import net.minecraft.class_332;
import net.minecraft.class_342;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;

public final class π
extends EventCancellable {
    private final class_342 Ë;
    private final class_332 ď;

    public π(class_332 class_3322, class_342 object) {
        π π2 = π3;
        π π3 = object;
        Object object2 = object = π2;
        object2.ď = class_3322;
        object2.Ë = π3;
    }

    public class_332 ϐ() {
        return this.ď;
    }

    @Override
    public Stage getStage() {
        return super.getStage();
    }

    public class_342 ϵ() {
        return this.Ë;
    }
}

