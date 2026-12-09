package org.rusherhack.client.api.ui.notification;

import net.minecraft.class_2561;
import org.rusherhack.client.api.render.IRenderable2D;
import org.rusherhack.client.api.utils.ChatUtils;
import org.rusherhack.core.interfaces.IClickable;
import org.rusherhack.core.notification.NotificationType;
import org.rusherhack.core.notification.type.LivingNotification;

public abstract class RenderableNotification extends LivingNotification implements IRenderable2D, IClickable {
   private final class_2561 Module_20654F;
   private static String[] ShortListHudElementImpl4;

   public RenderableNotification(String var1, NotificationType var2, int var3) {
      int var4 = var3;
      RenderableNotification var5 = this;
      this(class_2561.method_43470(var1), var2, var4);
   }

   public class_2561 getComponent() {
      return this.Module_20654F;
   }

   public RenderableNotification(class_2561 var1, NotificationType var2, int var3) {
      class_2561 var7 = var1;
      RenderableNotification var8 = this;
      Rusherhack$78();
      this(ChatUtils.stripFormatting(var7.getString()), var2, var3);
      var8.Module_20654F = var7;
   }

   public RenderableNotification(String var1, NotificationType var2) {
      NotificationType var3 = var2;
      RenderableNotification var4 = this;
      this(class_2561.method_43470(var1), var3);
   }

   public RenderableNotification(class_2561 var1, NotificationType var2) {
      class_2561 var6 = var1;
      RenderableNotification var7 = this;
      Rusherhack$78();
      this(ChatUtils.stripFormatting(var6.getString()), var2);
      var7.Module_20654F = var6;
   }

   public static void Rusherhack$153(String[] var0) {
      ShortListHudElementImpl4 = var0;
   }

   public static String[] Rusherhack$78() {
      return ShortListHudElementImpl4;
   }

   static {
      if (Rusherhack$78() == null) {
         Rusherhack$153(new String[3]);
      }
   }
}
