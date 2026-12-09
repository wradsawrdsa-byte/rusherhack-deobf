package org.rusherhack.client.api.feature.module;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.awt.Color;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_5250;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.bind.IBindManager;
import org.rusherhack.client.api.system.IHudManager;
import org.rusherhack.client.api.system.INotificationManager;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.bind.IBindable;
import org.rusherhack.core.event.subscribe.SubscriberBase;
import org.rusherhack.core.interfaces.IToggleable;
import org.rusherhack.core.logging.ILog;
import org.rusherhack.core.notification.NotificationType;
import org.rusherhack.core.setting.Setting;

public abstract class ToggleableModule extends Module implements IToggleable, IBindable {
   private boolean RichTextView$2;
   private static final long P = 64765999168447L;
   private static final Map kb = new HashMap(13);

   @Override
   public void onDisable() {
   }

   @Override
   public boolean deserialize(JsonElement var1) {
      ToggleableModule var5 = this;
      Module.Ϧ();
      boolean var7 = var5.deserialize(var1);
      JsonObject var6 = JsonElement.getAsJsonObject();
      JsonElement var4 = var1;
      boolean var8 = var7;
      if (var4 != null) {
         if (var7) {
            int var10002 = JsonObject.has(Animation.$("i\rz\u0005q\u0007y"));
            if (var4 == null) {
               return (boolean)var6;
            }

            if (var10002) {
               var10002 = 5 >> 2;
               JsonElement var10005 = JsonObject.get(SubscriberBase.$("3' /+-#"));
               setToggled(JsonElement.getAsBoolean());
               boolean var10007 = true;
               return (boolean)var10005;
            }
         }

         var8 = false;
         boolean var10003 = true;
      }

      return var8;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   @Override
   public void setToggled(boolean var1) {
      label45: {
         Setting[] var4 = Module.Ϧ();
         boolean var15 = var1;
         var16 = this;
         boolean var20 = var16.RichTextView$2;
         if (var4 != null) {
            if (var16.RichTextView$2 == var15) {
               return;
            }

            boolean var9 = var15;
            var16.RichTextView$2 = var9;

            try {
               if (var4 == null) {
                  break label45;
               }

               var20 = var15;
            } catch (Throwable var13) {
               Module.getLogger();
               Animation.$("X\u0010o\roBj\nt\u000exBi\rz\u0005q\u000bs\u0005=\u000fr\u0006h\u000exBfR`");
               int var10005 = 1;
               Object[] var10003 = new Object[2];
               var10005 = true;
               var10005 = 5 >> 3;
               boolean var10007 = true;
               ((Object[])var10005)[var16] = (int)Module.getName();
               int var10008 = 4 ^ 5;
               var10003[4 ^ 5] = var13;
               Object[] var10 = var10003;
               ILog.error((String)var10003, var10);
               return;
            }
         }

         try {
            if (var20) {
               onEnable();
               return;
            }
         } catch (Throwable var14) {
            Module.getLogger();
            Animation.$("X\u0010o\roBj\nt\u000exBi\rz\u0005q\u000bs\u0005=\u000fr\u0006h\u000exBfR`");
            int var26 = 1;
            Object[] var21 = new Object[2];
            var26 = true;
            var26 = 5 >> 3;
            boolean var35 = true;
            ((Object[])var26)[var16] = (int)Module.getName();
            int var38 = 4 ^ 5;
            var21[4 ^ 5] = var14;
            Object[] var17 = var21;
            ILog.error((String)var21, var17);
            return;
         }

         try {
            onDisable();
         } catch (Throwable var12) {
            Module.getLogger();
            Animation.$("X\u0010o\roBj\nt\u000exBi\rz\u0005q\u000bs\u0005=\u000fr\u0006h\u000exBfR`");
            int var29 = 1;
            Object[] var22 = new Object[2];
            var29 = true;
            var29 = 5 >> 3;
            boolean var36 = true;
            ((Object[])var29)[var16] = (int)Module.getName();
            int var39 = 4 ^ 5;
            var22[4 ^ 5] = var12;
            Object[] var18 = var22;
            ILog.error((String)var22, var18);
            return;
         }
      }

      try {
         ;
      } catch (Throwable var11) {
         Module.getLogger();
         Animation.$("X\u0010o\roBj\nt\u000exBi\rz\u0005q\u000bs\u0005=\u000fr\u0006h\u000exBfR`");
         int var32 = 1;
         Object[] var23 = new Object[2];
         var32 = true;
         var32 = 5 >> 3;
         boolean var37 = true;
         ((Object[])var32)[var16] = (int)Module.getName();
         int var40 = 4 ^ 5;
         var23[4 ^ 5] = var11;
         Object[] var19 = var23;
         ILog.error((String)var23, var19);
      }
   }

   public ToggleableModule(String var1, ModuleCategory var2) {
      ModuleCategory var3 = var2;
      ToggleableModule var4 = this;
      this(var1, "", var3);
   }

   public ToggleableModule(String var1, String var2, ModuleCategory var3) {
      ModuleCategory var11 = var3;
      ToggleableModule var12 = this;
      int var10001 = 3 & 4;
      this(var1, var2, var11);
      boolean var10003 = true;
      int var10 = var10001;
      var12.RichTextView$2 = (var10 != 0);
      RusherHackAPI.getBindManager();
      IBindManager.register(var12);
   }

   @Override
   public JsonElement serialize() {
      super.serialize();
      JsonObject var10002 = JsonElement.getAsJsonObject();
      String var10003 = SubscriberBase.$("3' /+-#");
      Boolean var7 = this.RichTextView$2;
      JsonObject.addProperty(var10003, var7);
      return var10002;
   }

   @Override
   public void toggle() {
      Setting[] var3 = Module.Ϧ();
      int var10001;
      if (!this.RichTextView$2) {
         var10001 = 2 ^ 3;
         int var10003 = 2 ^ 3;
      } else {
         var10001 = 0;
         boolean var4 = true;
      }

      setToggled((var10001 != 0));
   }

   @Override
   public boolean isListening() {
      Setting[] var3 = Module.Ϧ();
      if (super.isListening() && this.RichTextView$2) {
         int var4 = 3 & 5;
         return true & true;
      } else {
         boolean var10002 = true;
         return false;
      }
   }

   @Override
   public boolean isToggled() {
      return this.RichTextView$2;
   }

   @Override
   public void onKeybindEvent() {
      long var1 = P ^ 115385082962291L;
      Setting[] var3 = Module.Ϧ();
      ToggleableModule var4 = this;
      toggle();
      INotificationManager var10002 = Module.shouldNotify();
      if (var3 != null) {
         if (var10002 == false) {
            return;
         }

         var10002 = RusherHackAPI.getNotificationManager();
         INotificationManager.shouldNotifyModuleToggles();
      }

      if (var3 != null) {
         if (var10002 == false) {
            return;
         }

         var10002 = var4.RichTextView$2;
      }

      class_2561.method_43470(var10002 != false ? SubscriberBase.$("\"&&*+-#") : Animation.$("\u0006t\u0011|\u0000q\u0007y"));
      RusherHackAPI.getHudManager();
      IHudManager.getModuleToggleColor(var4.RichTextView$2);
      class_5250 var12 = class_5250.method_27696(class_2583.method_36139(Color.getRGB()));
      int var10006 = 14750;
      long var10007 = 3086678410066915700L ^ var1;
      SubscriberBase.$("m4h/)4h%-\"&g");
      int var10009 = 4 ^ 5;
      Object[] var14 = new Object[4 ^ 5];
      int var15 = 1;
      var15 = 2 & 5;
      boolean var10011 = true;
      ((Object[])var15)[var4] = (int)Module.getDisplayName();
      Object[] var9 = var14;
      class_2561.method_43470(String.format((String)var14, var9));
      class_5250 var13 = class_5250.method_10852(var12);
      RusherHackAPI.getNotificationManager();
      NotificationType var17 = NotificationType.INFO;
      int var10 = var4.hashCode();
      class_5250 var11 = var13;
      INotificationManager.send(var17, var11, var10);
   }

   @Override
   public void onEnable() {
   }

   @Override
   public String getBindReference() {
      Animation.$("\u0004x\u0003i\u0017o\u0007B\u000fr\u0006h\u000ex=i\rz\u0005q\u0007BGn");
      int var10003 = 5 >> 2;
      Object[] var10001 = new Object[5 >> 2];
      boolean var8 = true;
      var8 = (3 >> 2 != 0);
      boolean var10005 = true;
      ((Object[])this)[Module.getName()] = String.toLowerCase();
      Object var7 = var8;
      return String.format((String)var10001, (Object[])var7);
   }

   static {
      int[] var10000 = new int[1];
   }

   private static Throwable b(Throwable var0) {
      return var0;
   }

   private static String f(byte[] var0) {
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
