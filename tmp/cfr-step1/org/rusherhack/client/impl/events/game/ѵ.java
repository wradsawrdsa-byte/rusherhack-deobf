/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1799
 *  net.minecraft.class_2561
 */
package org.rusherhack.client.impl.events.game;

import java.util.List;
import net.minecraft.class_1799;
import net.minecraft.class_2561;
import org.rusherhack.client.impl.events.game.ѡ;
import org.rusherhack.core.event.type.Event;
import org.rusherhack.core.setting.Setting;

public final class ѵ
extends Event {
    private final List<class_2561> И;
    private final class_1799 Ļ;

    public class_1799 ģ() {
        return this.Ļ;
    }

    public List<class_2561> ǯ() {
        return this.И;
    }

    public ѵ(class_1799 class_17992, List<class_2561> object) {
        ѵ ѵ2 = object2;
        Object object2 = object;
        Object object3 = object = ѵ2;
        ((Event)object)();
        ((ѵ)object3).Ļ = class_17992;
        ((ѵ)object3).И = object2;
        Setting[] settingArray = ѡ.Ï();
    }
}

