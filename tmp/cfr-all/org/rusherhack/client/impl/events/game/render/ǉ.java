/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_4184
 */
package org.rusherhack.client.impl.events.game.render;

import net.minecraft.class_4184;
import org.rusherhack.core.event.type.Event;

public abstract class ǉ
extends Event {
    private final class_4184 ύ;

    public ǉ(class_4184 object) {
        ǉ ǉ2 = ǉ3;
        ǉ ǉ3 = object;
        object = ǉ2;
        object.ύ = ǉ3;
    }

    public class_4184 á() {
        return this.ύ;
    }
}

