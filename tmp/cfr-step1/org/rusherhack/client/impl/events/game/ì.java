/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_2338
 *  net.minecraft.class_2350
 *  org.jetbrains.annotations.Nullable
 */
package org.rusherhack.client.impl.events.game;

import net.minecraft.class_2338;
import net.minecraft.class_2350;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.Setting;

public abstract class ì
extends EventCancellable {
    @Nullable
    private final class_2350 ǎ;
    private final class_2338 Ƙ;
    private static Setting[] ǫ;

    public class_2350 Ȕ() {
        return this.ǎ;
    }

    public class_2338 ͳ() {
        return this.Ƙ;
    }

    public ì(class_2338 class_23382, class_2350 object) {
        ì ì2 = ì3;
        ì ì3 = object;
        Object object2 = object = ì2;
        object2.Ƙ = class_23382;
        object2.ǎ = ì3;
    }

    public static void ɢ(Setting[] settingArray) {
        ǫ = settingArray;
    }

    public static Setting[] j() {
        return ǫ;
    }

    static {
        if (ì.j() != null) {
            ì.ɢ(new Setting[1]);
        }
    }
}

