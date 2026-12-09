/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_2596
 */
package org.rusherhack.client.api.events.network;

import net.minecraft.class_2596;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;

public abstract class EventPacket
extends EventCancellable {
    private final class_2596<?> i;
    private static String į;

    @Override
    public Stage getPreferredStage() {
        return Stage.PRE;
    }

    public class_2596<?> getPacket() {
        return this.i;
    }

    public EventPacket(class_2596<?> class_25962) {
        class_2596<?> class_25963 = class_25964;
        class_2596<?> class_25964 = class_25962;
        class_25962 = class_25963;
        String string = EventPacket.î();
        class_25962.i = class_25964;
        String string2 = string;
    }

    public static void Ь(String string) {
        į = string;
    }

    public static String î() {
        return į;
    }

    static {
        if (EventPacket.î() == null) {
            EventPacket.Ь("PS9cRb");
        }
    }
}

