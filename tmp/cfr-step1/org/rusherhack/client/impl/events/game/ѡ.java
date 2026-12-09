/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1011
 */
package org.rusherhack.client.impl.events.game;

import net.minecraft.class_1011;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.Setting;

public final class ѡ
extends EventCancellable {
    private final class_1011 Í;
    private static Setting[] E;

    public ѡ(class_1011 object) {
        ѡ ѡ2 = ѡ3;
        ѡ ѡ3 = object;
        object = ѡ2;
        Setting[] settingArray = ѡ.Ï();
        object.Í = ѡ3;
        Setting[] settingArray2 = settingArray;
    }

    public class_1011 Ѩ() {
        return this.Í;
    }

    public static void Ə(Setting[] settingArray) {
        E = settingArray;
    }

    public static Setting[] Ï() {
        return E;
    }

    static {
        if (ѡ.Ï() != null) {
            ѡ.Ə(new Setting[5]);
        }
    }
}

