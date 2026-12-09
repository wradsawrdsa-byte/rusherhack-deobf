/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_2561
 */
package org.rusherhack.client.api.ui.notification;

import net.minecraft.class_2561;
import org.rusherhack.client.api.render.IRenderable2D;
import org.rusherhack.client.api.utils.ChatUtils;
import org.rusherhack.core.interfaces.IClickable;
import org.rusherhack.core.notification.NotificationType;
import org.rusherhack.core.notification.type.LivingNotification;

public abstract class RenderableNotification
extends LivingNotification
implements IRenderable2D,
IClickable {
    private final class_2561 ɹ;
    private static String[] š;

    public RenderableNotification(String string, NotificationType notificationType, int n) {
        int n2 = n;
        RenderableNotification renderableNotification = this;
        renderableNotification((class_2561)class_2561.method_43470((String)string), notificationType, n2);
    }

    public class_2561 getComponent() {
        return this.ɹ;
    }

    public RenderableNotification(class_2561 object, NotificationType notificationType, int n) {
        RenderableNotification renderableNotification = renderableNotification2;
        RenderableNotification renderableNotification2 = object;
        object = renderableNotification;
        String[] stringArray = RenderableNotification.ӥ();
        super(ChatUtils.stripFormatting(renderableNotification2.getString()), notificationType, n);
        object.ɹ = renderableNotification2;
        String[] stringArray2 = stringArray;
    }

    public RenderableNotification(String string, NotificationType object) {
        RenderableNotification renderableNotification = object2;
        Object object2 = object;
        object = renderableNotification;
        super((class_2561)class_2561.method_43470((String)string), (NotificationType)((Object)object2));
    }

    public RenderableNotification(class_2561 object, NotificationType notificationType) {
        RenderableNotification renderableNotification = renderableNotification2;
        RenderableNotification renderableNotification2 = object;
        object = renderableNotification;
        String[] stringArray = RenderableNotification.ӥ();
        super(ChatUtils.stripFormatting(renderableNotification2.getString()), notificationType);
        object.ɹ = renderableNotification2;
        String[] stringArray2 = stringArray;
    }

    public static void շ(String[] stringArray) {
        š = stringArray;
    }

    public static String[] ӥ() {
        return š;
    }

    static {
        if (RenderableNotification.ӥ() == null) {
            RenderableNotification.շ(new String[3]);
        }
    }
}

