/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.notification.type;

import org.rusherhack.core.interfaces.ITickable;
import org.rusherhack.core.notification.NotificationType;
import org.rusherhack.core.notification.type.Notification;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;

public abstract class LivingNotification
extends Notification
implements ITickable {
    private boolean ſ;
    private final Timer ҕ;
    private final long ͻ;

    public void kill() {
        int n = 2 ^ 3;
        this.ſ = n;
    }

    public boolean shouldKillSelf() {
        String string = Notification.Ի();
        LivingNotification livingNotification = this;
        Timer timer = livingNotification.ҕ;
        if (Timer.passed(livingNotification.ͻ) || this.ſ) {
            return true;
        }
        return false;
    }

    public long getLifeSpan() {
        return this.ͻ;
    }

    public Timer getTimer() {
        return this.ҕ;
    }

    public LivingNotification(String string, NotificationType object) {
        LivingNotification livingNotification = object2;
        Object object2 = object;
        object = livingNotification;
        String string2 = Notification.Ի();
        super(string, (NotificationType)((Object)object2));
        int n = 3 >> 2;
        ((LivingNotification)object).ſ = n;
        Object object3 = object;
        ((LivingNotification)object).ҕ = new Timer();
        object2.ͻ = NotificationType.getLifeSpan();
        Object object4 = object;
    }

    public LivingNotification(String string, NotificationType object, int n) {
        LivingNotification livingNotification = object2;
        Object object2 = object;
        object = livingNotification;
        String string2 = Notification.Ի();
        super(string, (NotificationType)((Object)object2), n);
        int n2 = 3 >> 2;
        ((LivingNotification)object).ſ = n2;
        Object object3 = object;
        ((LivingNotification)object).ҕ = new Timer();
        object2.ͻ = NotificationType.getLifeSpan();
        Object object4 = object;
        if (object4 == null) {
            Setting.Ǭ(true);
        }
    }
}

