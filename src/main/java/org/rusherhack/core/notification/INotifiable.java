/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.notification;

import org.rusherhack.core.notification.NotificationType;

public interface INotifiable {
    public void sendNotification(NotificationType var1, String var2);

    public void sendNotification(NotificationType var1, String var2, int var3);
}

