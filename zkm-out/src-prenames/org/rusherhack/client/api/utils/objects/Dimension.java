package org.rusherhack.client.api.utils.objects;

import net.minecraft.class_151;
import net.minecraft.class_638;
import net.minecraft.class_6880;
import net.minecraft.class_7134;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.feature.command.arg.PlayerReference;
import org.rusherhack.core.notification.type.Notification;

public enum Dimension {
   NETHER,
   OVERWORLD,
   END;

   private final String ӳ;

   Dimension(String var3) {
      String var4 = var3;
      Dimension var5 = this;
      this(var1, var2);
      var5.ӳ = var4;
   }

   public boolean isEnd() {
      if (this == END) {
         int var1 = 4 ^ 5;
         return true ^ true;
      } else {
         boolean var10002 = true;
         return false;
      }
   }

   public boolean isOverworld() {
      if (this == OVERWORLD) {
         int var1 = 5 >> 2;
         return (5 >> 2 != 0);
      } else {
         boolean var10002 = true;
         return false;
      }
   }

   public boolean isLoaded() {
      return equals(getLoaded());
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      String var10002 = Notification.$("l\u000ef\nt\u0017q\u0014g");
      int var10003 = 3 ^ 3;
      int var10005 = 1;
      OVERWORLD = new Dimension(PlayerReference.$("2\u0002\u0003J)\u001c\u0003\u0018\u0011\u0005\u0014\u0006\u0002"));
      var10002 = Notification.$("\u0016f\fk\u001dq");
      var10005 = 3 & 5;
      NETHER = new Dimension(PlayerReference.$(">\u000e\u000fF$\u0003\u001e\u000e\u000f\u0014"));
      var10002 = Notification.$("f\u0016g");
      boolean var3 = true;
      END = new Dimension(PlayerReference.$("2\u0002\u0003J#\u0004\u0002"));
   }

   public String getDisplayName() {
      return this.ӳ;
   }

   public static Dimension getLoaded() {
      String var2 = PlayerInput.Օ();
      if (var2 == null && Globals.mc.field_1687 == null) {
         return null;
      }

      class_6880 var3 = class_638.method_40134();
      class_6880 var10002 = class_6880.method_40225(class_7134.field_37667);
      if (var2 == null) {
         if (var10002 != false) {
            return NETHER;
         }

         var10002 = var3;
         class_6880.method_40225(class_7134.field_37668);
      }

      return var10002 != false ? END : OVERWORLD;
   }

   private static Dimension[] Ȉ() {
      int var10002 = 1;
      Dimension[] var10000 = new Dimension[3];
      var10002 = true;
      var10002 = 3 >> 2;
      int var10004 = 1;
      var10000[var10002] = OVERWORLD;
      var10004 = 3 >> 1;
      var10000[3 >> 1] = NETHER;
      boolean var3 = true;
      var10000[2] = END;
      return var10000;
   }

   public boolean isNether() {
      if (this == NETHER) {
         int var1 = 3 >> 1;
         return (3 >> 1 != 0);
      } else {
         boolean var10002 = true;
         return false;
      }
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = 255 & var0[var4]) < 192) {
            var3[var1++] = (char)var5;
         } else if (var5 < 224) {
            int var6 = (char)((char)(var5 & 31) << 6);
            var5 = var0[++var4];
            var6 = (char)(var6 | (char)(var5 & 63));
            var3[var1++] = (char)var6;
         } else if (var4 < var2 - 2) {
            int var12 = (char)((char)(var5 & 15) << '\f');
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63) << 6);
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63));
            var3[var1++] = (char)var12;
         }
      }

      return new String(var3, 0, var1);
   }
}
