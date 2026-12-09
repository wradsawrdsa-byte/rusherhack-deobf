/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_2338
 *  net.minecraft.class_2350
 */
package org.rusherhack.client.impl.events.game;

import net.minecraft.class_2338;
import net.minecraft.class_2350;
import org.rusherhack.client.impl.events.game.ì;
import org.rusherhack.core.event.stage.Stage;

public final class Ŭ
extends ì {
    public Ŭ(class_2338 class_23382, class_2350 object) {
        Ŭ ŭ2 = ŭ3;
        Ŭ ŭ3 = object;
        object = ŭ2;
        super(class_23382, (class_2350)ŭ3);
    }

    @Override
    public Stage getPreferredStage() {
        return Stage.PRE;
    }

    @Override
    public Stage getStage() {
        return super.getStage();
    }
}

