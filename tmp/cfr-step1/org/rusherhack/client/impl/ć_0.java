/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import org.rusherhack.client.api.system.INotificationManager;
import org.rusherhack.client.impl.ʫ;
import org.rusherhack.core.logging.ILog;
import org.rusherhack.core.notification.NotificationType;

/*
 * Renamed from org.rusherhack.client.impl.ć
 */
public final class ć_0
implements ILog {
    private final ʫ í;

    @Override
    public void debug(String object) {
        ć_0 ć_02 = object2;
        Object object2 = object;
        object = ć_02;
        ʫ ʫ2 = ((ć_0)object).í;
        Object object3 = object2;
        INotificationManager.send(NotificationType.DEBUG, (String)object3);
    }

    @Override
    public void warn(String object) {
        ć_0 ć_02 = object2;
        Object object2 = object;
        object = ć_02;
        ʫ ʫ2 = ((ć_0)object).í;
        Object object3 = object2;
        INotificationManager.send(NotificationType.WARNING, (String)object3);
    }

    @Override
    public void error(String object) {
        ć_0 ć_02 = object2;
        Object object2 = object;
        object = ć_02;
        ʫ ʫ2 = ((ć_0)object).í;
        Object object3 = object2;
        INotificationManager.send(NotificationType.ERROR, (String)object3);
    }

    public ć_0(ʫ iLog) {
        ć_0 ć_02 = iLog2;
        ILog iLog2 = iLog;
        iLog = ć_02;
        ((ć_0)iLog).í = iLog2;
    }

    @Override
    public void info(String object) {
        ć_0 ć_02 = object2;
        Object object2 = object;
        object = ć_02;
        ʫ ʫ2 = ((ć_0)object).í;
        Object object3 = object2;
        INotificationManager.send(NotificationType.INFO, (String)object3);
    }
}

