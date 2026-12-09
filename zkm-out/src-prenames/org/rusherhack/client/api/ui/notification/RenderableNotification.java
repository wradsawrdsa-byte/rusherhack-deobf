package org.rusherhack.client.api.ui.notification;

import net.minecraft.class_2561;
import org.rusherhack.client.api.render.IRenderable2D;
import org.rusherhack.client.api.utils.ChatUtils;
import org.rusherhack.core.interfaces.IClickable;
import org.rusherhack.core.notification.NotificationType;
import org.rusherhack.core.notification.type.LivingNotification;

public abstract class RenderableNotification extends LivingNotification implements IRenderable2D, IClickable {
   private final class_2561 ɹ;
   private static String[] š;

   public RenderableNotification(String var1, NotificationType var2, int var3) {
      int var4 = var3;
      RenderableNotification var5 = this;
      this(class_2561.method_43470(var1), var2, var4);
   }

   public class_2561 getComponent() {
      return this.ɹ;
   }

   public RenderableNotification(class_2561 var1, NotificationType var2, int var3) {
      class_2561 var7 = var1;
      RenderableNotification var8 = this;
      ӥ();
      this(ChatUtils.stripFormatting(var7.getString()), var2, var3);
      var8.ɹ = var7;
   }

   public RenderableNotification(String var1, NotificationType var2) {
      NotificationType var3 = var2;
      RenderableNotification var4 = this;
      this(class_2561.method_43470(var1), var3);
   }

   public RenderableNotification(class_2561 var1, NotificationType var2) {
      class_2561 var6 = var1;
      RenderableNotification var7 = this;
      ӥ();
      this(ChatUtils.stripFormatting(var6.getString()), var2);
      var7.ɹ = var6;
   }

   public static void շ(String[] var0) {
      š = var0;
   }

   public static String[] ӥ() {
      return š;
   }

   static {
      if (ӥ() == null) {
         շ(new String[3]);
      }
   }
}
