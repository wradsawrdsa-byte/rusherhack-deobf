/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_639
 *  net.minecraft.class_642
 */
package org.rusherhack.client.impl.events.game;

import net.minecraft.class_639;
import net.minecraft.class_642;
import org.rusherhack.core.event.type.Event;

public final class Ϣ
extends Event {
    private final class_639 Š;
    private final class_642 ԏ;
    private static boolean ԋ;

    public class_642 Ɏ() {
        return this.ԏ;
    }

    public Ϣ(class_639 class_6392, class_642 object) {
        Ϣ ϣ = ϣ2;
        Ϣ ϣ2 = object;
        object = ϣ;
        boolean bl = Ϣ.ș();
        Object object2 = object;
        object2.Š = class_6392;
        object2.ԏ = ϣ2;
        boolean bl2 = bl;
    }

    public class_639 ȥ() {
        return this.Š;
    }

    public static void ǹ(boolean bl) {
        ԋ = bl;
    }

    public static boolean ș() {
        return ԋ;
    }

    public static boolean Ԑ() {
        boolean bl = Ϣ.ș();
        return !bl;
    }

    static {
        if (Ϣ.Ԑ()) {
            Ϣ.ǹ(true);
        }
    }
}

