package org.rusherhack.core.notification.type;

import net.minecraft.class_151;
import org.rusherhack.core.notification.NotificationType;

public abstract class Notification {
   private final String Ҝ;
   private final NotificationType C_0236;
   private final int Р;
   private static String Ѯ;

   public NotificationType getType() {
      return this.C_0236;
   }

   public Notification(String var1, NotificationType var2, int var3) {
      int var4 = var3;
      Notification var5 = this;
      super();
      var5.Ҝ = var1;
      var5.C_0236 = var2;
      var5.Р = var4;
   }

   public Notification(String var1, NotificationType var2) {
      NotificationType var3 = var2;
      Notification var4 = this;
      this(var1, var3, var3.getTypeID());
   }

   public int getID() {
      return this.Р;
   }

   public String getText() {
      return this.Ҝ;
   }

   public static String $(String var0) {
      String var5 = var0;
      int var10000 = 2 << 3 ^ 4;
      int var10001 = 4 << 3 ^ 3;
      int var10002 = 5 << 4 ^ 4 << (2 ^ 3);
      String var9;
      String var10003 = var9 = var5;
      int var10004 = String.length();
      int var10005 = (int)(new char[var10004]);
      boolean var10007 = true;
      Object var7;
      Object var12 = var7 = var10004 - (5 >> 2);
      char[] var3 = (char[])var10005;
      String var6 = var10003;
      var10001 = (int)var12;
      int var4 = var10002;

      while (var10001 >= 0) {
         var10001 = (int)var3;
         var10002 = (int)var7;
         var10004 = String.charAt((int)var7);
         var7--;
         ((Object[])var10002)[var9] = (char)(var10004 ^ var4);
         if (var7 < 0) {
            break;
         }

         var10004 = (int)(var7--);
         ((Object[])var10004)[var9] = (char)(String.charAt(var10004) ^ var6);
      }

      return new String(var3);
   }

   public static void Rusherhack$53(String var0) {
      Ѯ = var0;
   }

   public static String friendCommand() {
      return Ѯ;
   }

   static {
      if (friendCommand() == null) {
         Rusherhack$53("gz0IO");
      }
   }

   private static class_151 d(class_151 var0) {
      return var0;
   }
}
