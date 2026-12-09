/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1309
 */
package org.rusherhack.client.impl.events.game;

import net.minecraft.class_1309;
import org.rusherhack.client.impl.events.game.ľ;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.Event;
import org.rusherhack.core.setting.Setting;

public class ï
extends Event {
    public float Λ;
    public final class_1309 R;

    public float ǯ() {
        return this.Λ;
    }

    public ï(class_1309 class_13092, float f) {
        float f2;
        float f3 = f;
        ï ï2 = this;
        Setting[] settingArray = ľ.Ƴ();
        ï ï3 = ï2;
        ï3.R = class_13092;
        ï3.Λ = f2 = f3;
        Setting[] settingArray2 = settingArray;
    }

    public class_1309 ĳ() {
        return this.R;
    }

    @Override
    public Stage getPreferredStage() {
        return Stage.PRE;
    }
}

