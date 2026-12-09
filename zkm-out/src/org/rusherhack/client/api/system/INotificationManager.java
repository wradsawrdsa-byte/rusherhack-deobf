package org.rusherhack.client.api.system;

import java.awt.Color;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.MutableComponent;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.core.logging.ILog;
import org.rusherhack.core.notification.NotificationType;

public interface INotificationManager extends ILog {
   default void send(NotificationType var1, String var2, String var3) {
      String var13 = var3;
      int var10 = NotificationType.getTypeID();
      NotificationType var11 = var1;
      String var12 = var13;
      send((NotificationType)var2, var12, (String)var11, var10);
   }

   default void send(NotificationType var1, Component var2, int var3) {
      int var13 = var3;
      int var10 = var13;
      Component var11 = var2;
      String var12 = "";
      send(var1, var12, var11, var10);
   }

   @Override
   default void debug(String var1) {
      String var9 = var1;
      String var8 = var9;
      send(NotificationType.DEBUG, var8);
   }

   default void chat(String var1, Style var2) {
      Style var3 = var2;
      Component.literal(var1);
      chat(MutableComponent.c(var3));
   }

   default void chat(String var1) {
      String var9 = var1;
      Style var8 = Style.EMPTY;
      chat(var9, var8);
   }

   default void chat(Component var1) {
      RusherHackAPI.colors();
      Colors.primaryColor();
      ColorSetting.getRealValue();
      Object var12 = Color.getRGB();
      Style var10006 = Style.EMPTY;
      Style var10007 = Style.withColor((int)var12);
      int var10008 = 3 ^ 3;
      boolean var10010 = true;
      int var9 = var10008;
      Style var10 = var10007;
      Style var11 = var10006;
      chat((Component)var12, (int)var11, var10, var9);
   }

   default void send(NotificationType var1, String var2) {
      String var11 = var2;
      String var9 = var11;
      String var10 = "";
      send(var1, var10, var9);
   }

   @Override
   default void error(String var1) {
      String var9 = var1;
      String var8 = var9;
      send(NotificationType.ERROR, var8);
   }

   @Override
   default void info(String var1) {
      String var9 = var1;
      String var8 = var9;
      send(NotificationType.INFO, var8);
   }

   default void send(NotificationType var1, Component var2) {
      Component var11 = var2;
      Component var9 = var11;
      String var10 = "";
      send(var1, var10, var9);
   }

   boolean shouldNotifyModuleToggles();

   default void send(NotificationType var1, String var2, int var3) {
      int var13 = var3;
      int var10 = var13;
      String var11 = var2;
      String var12 = "";
      send(var1, var12, var11, var10);
   }

   @Override
   default void warn(String var1) {
      String var9 = var1;
      String var8 = var9;
      send(NotificationType.WARNING, var8);
   }

   void send(NotificationType var1, String var2, Component var3, int var4);

   void chat(Component var1, int var2, Style var3, int var4);

   default void send(NotificationType var1, String var2, Component var3) {
      Component var13 = var3;
      int var10 = NotificationType.getTypeID();
      NotificationType var11 = var1;
      Component var12 = var13;
      send((NotificationType)var2, (String)var12, (Component)var11, var10);
   }

   default void send(NotificationType var1, String var2, String var3, int var4) {
      int var14 = var4;
      MutableComponent var10003 = Component.literal(var3);
      int var11 = var14;
      MutableComponent var12 = var10003;
      String var13 = var2;
      send(var1, var13, var12, var11);
   }
}
