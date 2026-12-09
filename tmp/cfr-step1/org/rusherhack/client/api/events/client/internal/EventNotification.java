/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_2561
 */
package org.rusherhack.client.api.events.client.internal;

import net.minecraft.class_2561;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.notification.NotificationType;

public final class EventNotification
extends EventCancellable {
    private final boolean ӛ;
    private final NotificationType ǔ;
    private final class_2561 Ñ;
    private final boolean Մ;
    private static String[] թ;

    public EventNotification(NotificationType notificationType, class_2561 class_25612, boolean bl, boolean bl2) {
        boolean bl3 = bl2;
        EventNotification eventNotification = this;
        String[] stringArray = EventNotification.ǧ();
        EventNotification eventNotification2 = eventNotification;
        EventNotification eventNotification3 = eventNotification;
        eventNotification3.ǔ = notificationType;
        eventNotification3.Ñ = class_25612;
        eventNotification2.Մ = bl;
        eventNotification2.ӛ = bl3;
        String[] stringArray2 = stringArray;
    }

    public NotificationType getType() {
        return this.ǔ;
    }

    public class_2561 getText() {
        return this.Ñ;
    }

    public boolean isChat() {
        return this.Մ;
    }

    public boolean isHud() {
        return this.ӛ;
    }

    public static void Ƨ(String[] stringArray) {
        թ = stringArray;
    }

    public static String[] ǧ() {
        return թ;
    }

    static {
        if (EventNotification.ǧ() != null) {
            EventNotification.Ƨ(new String[1]);
        }
    }
}

