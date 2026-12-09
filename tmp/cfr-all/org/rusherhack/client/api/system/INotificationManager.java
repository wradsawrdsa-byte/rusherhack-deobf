/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_2561
 *  net.minecraft.class_2583
 *  net.minecraft.class_5250
 */
package org.rusherhack.client.api.system;

import java.awt.Color;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_5250;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.system.Colors;
import org.rusherhack.core.logging.ILog;
import org.rusherhack.core.notification.NotificationType;

public interface INotificationManager
extends ILog {
    default public void send(NotificationType notificationType, String string, String object) {
        INotificationManager iNotificationManager = object2;
        Object object2 = object;
        Object object3 = object = iNotificationManager;
        NotificationType notificationType2 = notificationType;
        NotificationType notificationType3 = notificationType2;
        int n = NotificationType.getTypeID();
        NotificationType notificationType4 = notificationType2;
        Object object4 = object2;
        INotificationManager.send((NotificationType)((Object)string), (String)object4, (String)((Object)notificationType4), n);
    }

    default public void send(NotificationType notificationType, class_2561 class_25612, int n) {
        INotificationManager iNotificationManager;
        int n2 = n;
        INotificationManager iNotificationManager2 = iNotificationManager = this;
        int n3 = n2;
        class_2561 class_25613 = class_25612;
        String string = "";
        INotificationManager.send(notificationType, string, class_25613, n3);
    }

    @Override
    default public void debug(String object) {
        INotificationManager iNotificationManager = object2;
        Object object2 = object;
        Object object3 = object = iNotificationManager;
        Object object4 = object2;
        INotificationManager.send(NotificationType.DEBUG, (String)object4);
    }

    default public void chat(String string, class_2583 object) {
        INotificationManager iNotificationManager = iNotificationManager2;
        INotificationManager iNotificationManager2 = object;
        Object object2 = object = iNotificationManager;
        class_5250 class_52502 = class_2561.method_43470((String)string);
        INotificationManager.chat((class_2561)class_5250.method_27696((class_2583)((class_2583)iNotificationManager2)));
    }

    default public void chat(String object) {
        INotificationManager iNotificationManager = object2;
        Object object2 = object;
        Object object3 = object = iNotificationManager;
        class_2583 class_25832 = class_2583.field_24360;
        INotificationManager.chat((String)object2, class_25832);
    }

    default public void chat(class_2561 class_25612) {
        INotificationManager iNotificationManager = this;
        Colors colors = RusherHackAPI.colors();
        ColorSetting colorSetting = Colors.primaryColor();
        Color color = ColorSetting.getRealValue();
        int n = Color.getRGB();
        INotificationManager iNotificationManager2 = iNotificationManager;
        class_2561 class_25613 = class_25612;
        int n2 = n;
        int n3 = 3 ^ 3;
        class_2583 class_25832 = class_2583.method_36139((int)n2);
        class_2583 class_25833 = class_2583.field_24360;
        INotificationManager.chat((class_2561)n2, (int)class_25833, class_25832, n3);
    }

    default public void send(NotificationType notificationType, String object) {
        INotificationManager iNotificationManager = object2;
        Object object2 = object;
        Object object3 = object = iNotificationManager;
        Object object4 = object2;
        String string = "";
        INotificationManager.send(notificationType, string, (String)object4);
    }

    @Override
    default public void error(String object) {
        INotificationManager iNotificationManager = object2;
        Object object2 = object;
        Object object3 = object = iNotificationManager;
        Object object4 = object2;
        INotificationManager.send(NotificationType.ERROR, (String)object4);
    }

    @Override
    default public void info(String object) {
        INotificationManager iNotificationManager = object2;
        Object object2 = object;
        Object object3 = object = iNotificationManager;
        Object object4 = object2;
        INotificationManager.send(NotificationType.INFO, (String)object4);
    }

    default public void send(NotificationType notificationType, class_2561 object) {
        INotificationManager iNotificationManager = iNotificationManager2;
        INotificationManager iNotificationManager2 = object;
        Object object2 = object = iNotificationManager;
        INotificationManager iNotificationManager3 = iNotificationManager2;
        String string = "";
        INotificationManager.send(notificationType, string, (class_2561)iNotificationManager3);
    }

    public boolean shouldNotifyModuleToggles();

    default public void send(NotificationType notificationType, String string, int n) {
        INotificationManager iNotificationManager;
        int n2 = n;
        INotificationManager iNotificationManager2 = iNotificationManager = this;
        int n3 = n2;
        String string2 = string;
        String string3 = "";
        INotificationManager.send(notificationType, string3, string2, n3);
    }

    @Override
    default public void warn(String object) {
        INotificationManager iNotificationManager = object2;
        Object object2 = object;
        Object object3 = object = iNotificationManager;
        Object object4 = object2;
        INotificationManager.send(NotificationType.WARNING, (String)object4);
    }

    public void send(NotificationType var1, String var2, class_2561 var3, int var4);

    public void chat(class_2561 var1, int var2, class_2583 var3, int var4);

    default public void send(NotificationType notificationType, String string, class_2561 object) {
        INotificationManager iNotificationManager = iNotificationManager2;
        INotificationManager iNotificationManager2 = object;
        Object object2 = object = iNotificationManager;
        NotificationType notificationType2 = notificationType;
        NotificationType notificationType3 = notificationType2;
        int n = NotificationType.getTypeID();
        NotificationType notificationType4 = notificationType2;
        INotificationManager iNotificationManager3 = iNotificationManager2;
        INotificationManager.send((NotificationType)((Object)string), (String)((Object)iNotificationManager3), (class_2561)notificationType4, n);
    }

    default public void send(NotificationType notificationType, String string, String string2, int n) {
        INotificationManager iNotificationManager;
        int n2 = n;
        INotificationManager iNotificationManager2 = iNotificationManager = this;
        int n3 = n2;
        class_5250 class_52502 = class_2561.method_43470((String)string2);
        String string3 = string;
        INotificationManager.send(notificationType, string3, (class_2561)class_52502, n3);
    }
}

