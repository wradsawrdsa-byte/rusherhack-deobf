/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_437
 */
package org.rusherhack.client.api.events.client.screen;

import net.minecraft.class_437;
import org.rusherhack.core.event.type.Event;

public abstract class EventScreen
extends Event {
    private final class_437 Њ;
    private static String С;

    public class_437 getScreen() {
        return this.Њ;
    }

    public EventScreen(class_437 object) {
        EventScreen eventScreen = eventScreen2;
        EventScreen eventScreen2 = object;
        object = eventScreen;
        object.Њ = eventScreen2;
    }

    public static void Ϫ(String string) {
        С = string;
    }

    public static String Ϲ() {
        return С;
    }

    static {
        if (EventScreen.Ϲ() != null) {
            EventScreen.Ϫ("Gme8mc");
        }
    }
}

