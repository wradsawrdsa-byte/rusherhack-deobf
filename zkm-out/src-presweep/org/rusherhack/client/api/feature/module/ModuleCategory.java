package org.rusherhack.client.api.feature.module;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.class_151;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.command.arg.EnchantReference;
import org.rusherhack.client.api.system.IRusherHackRegistry;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.interfaces.IReferenceable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;

public final class ModuleCategory implements INamed, IReferenceable {
   public static final ModuleCategory MOVEMENT = new ModuleCategory(EnchantReference.$("|-G'\\'_6"));
   public static final ModuleCategory EXTERNAL = new ModuleCategory(Timer.$("\u000f@>]8V+T"));
   public static final ModuleCategory COMBAT = new ModuleCategory(EnchantReference.$("r-\\ P6"));
   private static final List<ModuleCategory> ң = new ArrayList<>();
   public static final ModuleCategory CHAT = new ModuleCategory(Timer.$("\tP+L"));
   public static final ModuleCategory MISC = new ModuleCategory(Timer.$("u#K)]&T+V/W?K"));
   public static final ModuleCategory PLAYER = new ModuleCategory(Timer.$("\u001aT+A/J"));
   public static final ModuleCategory WORLD = new ModuleCategory(Timer.$("o%J&\\"));
   private String Module_D18B59;
   public static final ModuleCategory RENDER = new ModuleCategory(EnchantReference.$("c'_&T0"));
   public static final ModuleCategory CLIENT = new ModuleCategory(EnchantReference.$("r.X'_6"));
   private final String Ӌ;
   private static final Map d = new HashMap(13);

   @Deprecated
   public static ModuleCategory[] values() {
      int var10001 = 3 ^ 3;
      boolean var10003 = true;
      ModuleCategory[] var0 = new ModuleCategory[var10001];
      var10003 = true;
      return List.toArray(var0);
   }

   public static ModuleCategory getCategoryByName(String var0) {
      String var5 = var0;
      Module.Ϧ();
      List var10001 = getCategories();
      Iterator var4 = List.iterator();
      List var3 = var10001;

      label43:
      while (true) {
         Iterator var10002 = Iterator.hasNext();

         label41:
         while (var10002 != false) {
            var10002 = var4;
            ModuleCategory var8 = (ModuleCategory)Iterator.next();
            String[] var6;
            int var7 = (var6 = INamed.getAliases()).length;
            String var10004 = 3 >> 2;
            boolean var10006 = true;

            while (true) {
               var0 = var10004;

               while (true) {
                  if (!(var10004 < var7)) {
                     continue label43;
                  }

                  var10004 = var6[var0];
                  boolean var10005 = String.equalsIgnoreCase(var5);
                  if (var3 == null) {
                     break;
                  }

                  if (var3 == null) {
                     continue label41;
                  }

                  if (var3 != null) {
                     if (var10005) {
                        return var8;
                     }

                     var0++;
                  }
               }
            }
         }

         return null;
      }
   }

   @Override
   public String getReferenceKey() {
      EnchantReference.$("\\-U7]'\u001f!P6T%^0Hl\u00141");
      int var10003 = 3 & 5;
      Object[] var10001 = new Object[3 & 5];
      boolean var9 = true;
      Object var10 = 3 ^ 3;
      boolean var10005 = true;
      String var11 = getName();
      String var10006 = Timer.$("\u0018");
      String var7 = EnchantReference.$("\u001d");
      ((Object[])var11)[String.replace(var10006, var7)] = String.toLowerCase();
      ModuleCategory var8 = this;
      return String.format((String)var10, (Object[])var8);
   }

   public boolean isDefaultCategory() {
      Setting[] var3 = Module.Ϧ();
      if (this != CHAT && this != COMBAT && this != MISC && this != MOVEMENT && this != PLAYER && this != RENDER && this != WORLD && this != CLIENT) {
         boolean var4 = true;
         return false;
      } else {
         boolean var10002 = true;
         return true;
      }
   }

   @Override
   public String getName() {
      return this.Ӌ;
   }

   public ModuleCategory(String var1) {
      String var9 = var1;
      ModuleCategory var10 = this;
      super();
      String var8;
      String var10001 = var8 = var9;
      var10.Module_D18B59 = var8;
      var10.Ӌ = var10001;
   }

   @Override
   public String getDisplayName() {
      return this.Module_D18B59;
   }

   static {
      boolean var10000 = false;
   }

   public static ModuleCategory register(String var0) {
      ModuleCategory var10000 = new ModuleCategory(var0);
      RusherhackImpl10(var10000);
      return var10000;
   }

   private static void RusherhackImpl10(ModuleCategory var0) {
      RusherHackAPI.getRegistry();
      IRusherHackRegistry.register(var0);
      List.add(var0);
   }

   public static List<ModuleCategory> getCategories() {
      return ImmutableList.copyOf(ң);
   }

   public void setDisplayName(String var1) {
      String var9 = var1;
      ModuleCategory var10 = this;
      String var8 = var9;
      var10.Module_D18B59 = var8;
   }

   public static void initializeCategories() {
      List.clear();
      RusherhackImpl10(CHAT);
      Setting[] var10001 = Module.Ϧ();
      RusherhackImpl10(COMBAT);
      RusherhackImpl10(MISC);
      RusherhackImpl10(MOVEMENT);
      RusherhackImpl10(PLAYER);
      RusherhackImpl10(RENDER);
      RusherhackImpl10(WORLD);
      Setting[] var2 = var10001;
      RusherhackImpl10(CLIENT);
      if (var2 != null && RusherHackAPI.PLUGINS_ENABLED) {
         List.add(EXTERNAL);
      }
   }

   public static ModuleCategory getOrRegister(String var0) {
      Setting[] var3 = Module.Ϧ();
      String var4 = var0;
      ModuleCategory var5;
      return (var5 = getCategoryByName(var4)) != null ? var5 : register(var4);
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
