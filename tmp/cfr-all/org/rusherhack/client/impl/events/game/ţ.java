/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1309
 *  net.minecraft.class_1799
 */
package org.rusherhack.client.impl.events.game;

import net.minecraft.class_1309;
import net.minecraft.class_1799;
import org.rusherhack.client.impl.events.game.ľ;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.Event;
import org.rusherhack.core.setting.Setting;

public final class ţ
extends Event {
    private final class_1799 Р;
    private final class_1309 Ů;

    @Override
    public Stage getPreferredStage() {
        return Stage.ON;
    }

    public class_1309 ϩ() {
        return this.Ů;
    }

    public class_1799 L() {
        return this.Р;
    }

    public ţ(class_1309 class_13092, class_1799 object) {
        ţ ţ2 = ţ3;
        ţ ţ3 = object;
        object = ţ2;
        Setting[] settingArray = ľ.Ƴ();
        Object object2 = object;
        object2.Ů = class_13092;
        object2.Р = ţ3;
        Setting[] settingArray2 = settingArray;
    }
}

