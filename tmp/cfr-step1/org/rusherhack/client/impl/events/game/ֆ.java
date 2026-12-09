/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_304
 */
package org.rusherhack.client.impl.events.game;

import net.minecraft.class_304;
import org.rusherhack.core.event.type.Event;

public abstract class ֆ
extends Event {
    private final class_304 ր;
    private static boolean Ŏ;

    public class_304 Ŷ() {
        return this.ր;
    }

    public ֆ(class_304 object) {
        ֆ ֆ2 = ֆ3;
        ֆ ֆ3 = object;
        object = ֆ2;
        ֆ.ʤ();
        object.ր = ֆ3;
    }

    public static void ľ(boolean bl) {
        Ŏ = bl;
    }

    public static boolean д() {
        return Ŏ;
    }

    public static boolean ʤ() {
        boolean bl = ֆ.д();
        return !bl;
    }

    static {
        if (!ֆ.ʤ()) {
            ֆ.ľ(true);
        }
    }
}

