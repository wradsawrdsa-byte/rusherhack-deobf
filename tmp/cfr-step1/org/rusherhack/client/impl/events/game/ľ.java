/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1657
 */
package org.rusherhack.client.impl.events.game;

import net.minecraft.class_1657;
import org.rusherhack.core.event.type.Event;
import org.rusherhack.core.setting.Setting;

public final class ľ
extends Event {
    private final class_1657 Ӡ;
    private static Setting[] ϸ;

    public class_1657 Ä() {
        return this.Ӡ;
    }

    public ľ(class_1657 object) {
        ľ ľ2 = ľ3;
        ľ ľ3 = object;
        object = ľ2;
        object.Ӡ = ľ3;
    }

    public int ɋ() {
        class_1657 class_16572 = this.Ӡ;
        return class_1657.method_5628();
    }

    public static void ϧ(Setting[] settingArray) {
        ϸ = settingArray;
    }

    public static Setting[] Ƴ() {
        return ϸ;
    }

    static {
        if (ľ.Ƴ() == null) {
            ľ.ϧ(new Setting[5]);
        }
    }
}

