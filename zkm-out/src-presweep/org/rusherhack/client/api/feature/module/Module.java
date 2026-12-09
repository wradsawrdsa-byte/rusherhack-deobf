package org.rusherhack.client.api.feature.module;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.class_151;
import net.minecraft.class_2561;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.command.ModuleCommand;
import org.rusherhack.client.api.feature.command.arg.BlockReference;
import org.rusherhack.client.api.system.INotificationManager;
import org.rusherhack.client.api.utils.objects.PlayerMessage;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.event.listener.EventListener;
import org.rusherhack.core.feature.IFeatureConfigurable;
import org.rusherhack.core.logging.ILoggable;
import org.rusherhack.core.logging.ILogger;
import org.rusherhack.core.notification.NotificationType;
import org.rusherhack.core.setting.Setting;

public abstract class Module implements IModule, EventListener, ILoggable, Globals {
   private final String χ;
   private final List<String> Β;
   private boolean Ӡ;
   private boolean RusherhackImpl38;
   private final List<Setting<?>> ԇ;
   public final ILogger logger;
   private boolean h;
   private final ModuleCategory Y;
   private String Հ;
   private String Rusherhack$70;
   private boolean C_04EB;
   private static Setting[] Module_9862F5;
   private static final Map hb = new HashMap(13);

   @Override
   public boolean isListening() {
      return this.RusherhackImpl38;
   }

   public void setListening(boolean var1) {
      boolean var9 = var1;
      Module var10 = this;
      boolean var8 = var9;
      var10.RusherhackImpl38 = var8;
   }

   @Override
   public String getName() {
      return this.χ;
   }

   public AbstractCommand createCommand() {
      return new ModuleCommand(this);
   }

   @Override
   public boolean isDrawn() {
      Setting[] var3 = Ϧ();
      if (!isHidden() && this.C_04EB) {
         int var4 = 3 & 5;
         return true & true;
      } else {
         boolean var10003 = true;
         return false;
      }
   }

   public Module(String var1, String var2, ModuleCategory var3) {
      ModuleCategory var17 = var3;
      Module var18 = this;
      Ϧ();
      int var10006 = 4 ^ 5;
      int var10008 = 3 >> 1;
      int var10010 = 3 >> 1;
      int var10012 = 5 >> 3;
      super();
      var18.Β = new ArrayList<>();
      boolean var10014 = true;
      int var11 = var10012;
      var18.h = (var11 != 0);
      boolean var24 = true;
      int var12 = var10010;
      var18.C_04EB = (var12 != 0);
      boolean var23 = true;
      int var13 = var10008;
      var18.Ӡ = (var13 != 0);
      boolean var22 = true;
      int var14 = var10006;
      var18.RusherhackImpl38 = (var14 != 0);
      var18.ԇ = new ArrayList<>();
      String var15;
      String var10002 = var15 = var1;
      var18.Հ = var15;
      var18.χ = var10002;
      int var10001 = 5 >> 2;
      String var16 = var2;
      var18.Rusherhack$70 = var16;
      var18.Y = var17;
      var18.logger = RusherHackAPI.createLogger(var18.χ);
      int var10003 = 1;
      String[] var19 = new String[var10001];
      var10003 = true;
      var10003 = 3 & 4;
      boolean var10005 = true;
      var19[var10003] = var18.χ;
      addAliases(var19);
   }

   @Override
   public String getReferenceKey() {
      return "feature.module." + IModule.super.getReferenceKey();
   }

   public Module(String var1, ModuleCategory var2) {
      ModuleCategory var3 = var2;
      Module var4 = this;
      this(var1, "", var3);
   }

   @Override
   public void setDrawn(boolean var1) {
      boolean var9 = var1;
      Module var10 = this;
      boolean var8 = var9;
      var10.C_04EB = var8;
   }

   @Override
   public ModuleCategory getCategory() {
      return this.Y;
   }

   public void sendNotification(NotificationType var1, class_2561 var2, int var3) {
      int var13 = var3;
      Module var14 = this;
      if (shouldNotify()) {
         RusherHackAPI.getNotificationManager();
         String var10004 = getName();
         int var10 = var13;
         class_2561 var11 = var2;
         String var12 = var10004;
         INotificationManager.send((NotificationType)var14, var12, var11, var10);
      }
   }

   public void sendNotification(NotificationType var1, class_2561 var2) {
      class_2561 var11 = var2;
      Module var12 = this;
      if (shouldNotify()) {
         RusherHackAPI.getNotificationManager();
         String var10004 = getName();
         class_2561 var9 = var11;
         String var10 = var10004;
         INotificationManager.send((NotificationType)var12, var10, var9);
      }
   }

   @Override
   public void sendNotification(NotificationType var1, String var2, int var3) {
      int var13 = var3;
      Module var14 = this;
      if (shouldNotify()) {
         RusherHackAPI.getNotificationManager();
         String var10004 = getName();
         int var10 = var13;
         String var11 = var2;
         String var12 = var10004;
         INotificationManager.send((NotificationType)var14, var12, var11, var10);
      }
   }

   public void addAliases(String... var1) {
      String[] var2 = var1;
      List.addAll(Arrays.asList(var2));
   }

   @Override
   public String getDisplayName() {
      return this.Հ;
   }

   public JsonElement serialize() {
      Module var4 = this;
      Setting[] var10000 = Ϧ();
      JsonObject var16 = new JsonObject();
      Setting[] var3 = var10000;
      String var10001 = "\u00008\u001a>\b>\r6\u001a>\u00019\u001d";
      String var10005 = BlockReference.$("9\u000f:\u000b");
      String var12 = var4.χ;
      JsonObject.addProperty(var10005, var12);
      String var10004 = PlayerMessage.$((String)var16);
      Boolean var13 = var4.C_04EB;
      JsonObject.addProperty(var10004, var13);
      var10004 = BlockReference.$("%\u001a \u001f/");
      Boolean var14 = var4.Ӡ;
      JsonObject.addProperty(var10004, var14);
      if (!List.isEmpty()) {
         JsonArray var5 = new JsonArray();
         Iterator var6 = List.iterator();

         label28:
         while (true) {
            Iterator var10006 = Iterator.hasNext();

            int var10008;
            do {
               if (var10006 == false) {
                  break label28;
               }

               var10006 = var6;
               Setting var7 = (Setting)Iterator.next();
               var10008 = 3 & 4;
               boolean var10010 = true;
            } while (var3 == null);

            if (Setting.shouldSerialize((var10008 != 0))) {
               JsonArray.add(Setting.serialize());
               if (var3 == null) {
                  break;
               }
            }
         }

         String var10007 = PlayerMessage.$("\u001b$\u001c5\u0001/\u000f2");
         JsonArray var15 = var5;
         JsonObject.add(var10007, (JsonElement)var15);
      }

      if (Setting.ԉ()) {
         ď(new Setting[2]);
      }

      return var16;
   }

   public boolean deserialize(JsonElement var1) {
      Setting[] var4 = Ϧ();
      boolean var10001 = JsonElement.isJsonObject();
      if (var4 != null) {
         if (var10001 && (var4 == null || !JsonElement.isJsonNull())) {
            JsonObject var14 = JsonElement.getAsJsonObject();
            JsonObject var17 = JsonObject.has(BlockReference.$("9\u000f:\u000b"));
            if (var4 != null) {
               if (var17 == false) {
                  int var18 = 3 >> 2;
                  boolean var20 = true;
                  return (var18 != 0);
               }

               var17 = var14;
               JsonObject.has(PlayerMessage.$("\u0000(\f%\r/"));
            }

            label140: {
               if (var4 != null) {
                  if (var17 != false) {
                     JsonElement var19;
                     int var10006;
                     label116: {
                        var19 = JsonObject.get(BlockReference.$("?\u00073\n2\u0000"));
                        var10006 = JsonElement.getAsBoolean();
                        if (var4 != null) {
                           if (var10006 == 0) {
                              var10006 = 4 ^ 5;
                              int var23 = 4 ^ 5;
                              break label116;
                           }

                           var10006 = 0;
                        }

                        boolean var10008 = true;
                     }

                     int var11 = var10006;
                     ((Module)var19).C_04EB = (var11 != 0);
                     break label140;
                  }

                  var17 = var14;
                  JsonObject.has(PlayerMessage.$("%\u001a \u001f/"));
               }

               if (var17 != false) {
                  JsonElement var10005 = JsonObject.get(BlockReference.$("\n%\u000f \u0000"));
                  boolean var12 = JsonElement.getAsBoolean();
                  ((Module)var10005).C_04EB = var12;
               }
            }

            JsonObject var10004 = JsonObject.has(PlayerMessage.$("/\u00075\u0001'\u0001\"\t5\u0001.\u00062"));
            if (var4 != null) {
               if (var10004 != false) {
                  JsonElement var21 = JsonObject.get(BlockReference.$("\u00008\u001a>\b>\r6\u001a>\u00019\u001d"));
                  boolean var13 = JsonElement.getAsBoolean();
                  ((Module)var21).Ӡ = var13;
               }

               var10004 = var14;
               JsonObject.has(PlayerMessage.$("\u001b$\u001c5\u0001/\u000f2"));
            }

            if (var4 != null) {
               if (var10004 != false) {
                  JsonObject.get(BlockReference.$("$\u000b#\u001a>\u00000\u001d"));
                  JsonElement.getAsJsonArray();
                  Iterator var15 = JsonArray.iterator();

                  label105:
                  while (true) {
                     JsonElement var5;
                     while (true) {
                        if (!Iterator.hasNext()) {
                           break label105;
                        }

                        var5 = (JsonElement)Iterator.next();
                        if (var4 == null) {
                           break;
                        }

                        boolean var10010 = JsonElement.isJsonObject();
                        if (var4 == null) {
                           return (boolean)var14;
                        }

                        if (var10010) {
                           JsonElement.getAsJsonObject();
                           JsonObject.get(PlayerMessage.$("\u0006 \u0005$"));
                           break;
                        }
                     }

                     String var6 = JsonElement.getAsString();
                     Setting var16;
                     if (var4 == null || (var16 = IFeatureConfigurable.getSetting(var6)) != null) {
                        Setting.deserialize(var5);
                        if (var4 == null) {
                           break;
                        }
                     }
                  }
               }

               var10004 = true;
               boolean var22 = true;
            }

            return (boolean)var10004;
         }

         var10001 = false;
         boolean var10003 = true;
      }

      return var10001;
   }

   @Deprecated(forRemoval = true)
   public void setNotifications(boolean var1) {
      boolean var2 = var1;
      setNotify(var2);
   }

   @Override
   public void sendNotification(NotificationType var1, String var2) {
      String var11 = var2;
      Module var12 = this;
      if (shouldNotify()) {
         RusherHackAPI.getNotificationManager();
         String var10004 = getName();
         String var9 = var11;
         String var10 = var10004;
         INotificationManager.send((NotificationType)var12, var10, var9);
      }
   }

   @Override
   public ILogger getLogger() {
      return this.logger;
   }

   @Override
   public String getDescription() {
      return this.Rusherhack$70;
   }

   @Override
   public boolean isHidden() {
      return this.h;
   }

   @Override
   public List<Setting<?>> getSettings() {
      return this.ԇ;
   }

   public boolean shouldNotify() {
      return this.Ӡ;
   }

   public void setDescription(String var1) {
      String var9 = var1;
      Module var10 = this;
      String var8 = var9;
      var10.Rusherhack$70 = var8;
   }

   @Override
   public void registerSettings(Setting<?>... var1) {
      Setting[] var2 = var1;
      Module var3 = this;
      var3.registerSettings(var2);
   }

   public void setHidden(boolean var1) {
      boolean var9 = var1;
      Module var10 = this;
      boolean var8 = var9;
      var10.h = var8;
   }

   @Deprecated(forRemoval = true)
   public boolean areNotificationsEnabled() {
      return shouldNotify();
   }

   public void setNotify(boolean var1) {
      boolean var9 = var1;
      Module var10 = this;
      boolean var8 = var9;
      var10.Ӡ = var8;
   }

   @Override
   public String[] getAliases() {
      int var10001 = 3 ^ 3;
      boolean var10003 = true;
      String[] var1 = new String[var10001];
      var10003 = true;
      return List.toArray(var1);
   }

   public void setDisplayName(String var1) {
      String var9 = var1;
      Module var10 = this;
      int var10001 = 3 & 5;
      String var8 = var9;
      var10.Հ = var8;
      int var10003 = 1;
      String[] var11 = new String[var10001];
      var10003 = true;
      var10003 = 3 >> 2;
      boolean var10005 = true;
      var11[var10003] = var9;
      addAliases(var11);
   }

   public static void ď(Setting[] var0) {
      Module_9862F5 = var0;
   }

   public static Setting[] Ϧ() {
      return Module_9862F5;
   }

   static {
      Setting[] var10000 = new Setting[1];
      ď(var10000);
   }

   private static class_151 b(class_151 var0) {
      return var0;
   }

   private static String d(byte[] var0) {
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
