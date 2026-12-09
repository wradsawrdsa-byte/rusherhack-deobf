package org.rusherhack.client.impl;

import it.unimi.dsi.fastutil.objects.Object2ObjectMap;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.ObjectSet;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.class_151;
import org.rusherhack.client.api.bind.IBindManager;
import org.rusherhack.core.bind.BindManagerBase;
import org.rusherhack.core.bind.IBindable;
import org.rusherhack.core.setting.Setting;

public final class RusherhackImpl38 {
   private static Setting[] Ȗ;

   public boolean Ƽ(String var1) {
      Setting[] var4 = Rusherhack$43();
      String var5 = var1;
      JsonSerializableImpl2 var6;
      JsonSerializableImpl2 var10001 = var6 = Rusherhack$90(var5);
      if (var4 != null) {
         if (var10001 == null) {
            int var7 = 3 >> 2;
            boolean var8 = true;
            return (var7 != 0);
         }

         org.rusherhack.client.RusherhackImpl49.Module_A8B988();
         BindManagerBase.getBindRegistry();
         Object2ObjectMap.remove(var6);
      }

      int var10003 = 4 ^ 5;
      return true ^ true;
   }

   public List<JsonSerializableImpl2> Game$7() {
      Setting[] var10000 = Rusherhack$43();
      ArrayList var4 = new ArrayList();
      Setting[] var3 = var10000;
      org.rusherhack.client.RusherhackImpl49.Module_A8B988();
      BindManagerBase.getBindRegistry();
      Object2ObjectMap.keySet();
      ObjectIterator var5 = ObjectSet.iterator();

      while (Iterator.hasNext()) {
         IBindable var7;
         IBindable var10006 = var7 = (IBindable)Iterator.next();
         if (var3 != null) {
            if (!(var10006 instanceof JsonSerializableImpl2)) {
               continue;
            }

            var10006 = var7;
         }

         JsonSerializableImpl2 var8 = (JsonSerializableImpl2)var10006;
         List.add(var8);
         if (var3 == null) {
            break;
         }
      }

      if (!Setting.ResizeableWindowImpl3()) {
         Š(new Setting[4]);
      }

      return var4;
   }

   public JsonSerializableImpl2 Õ(String var1) {
      Setting[] var4 = Rusherhack$43();
      if (Rusherhack$90(var1) != null) {
         return null;
      }

      JsonSerializableImpl2 var6 = new JsonSerializableImpl2();
      JsonSerializableImpl2.б(var1);
      BindManagerBaseImpl var10004 = org.rusherhack.client.RusherhackImpl49.Module_A8B988();
      IBindManager.register(var6);
      return var10004;
   }

   public boolean ƛ(JsonSerializableImpl2 var1) {
      JsonSerializableImpl2 var2 = var1;
      org.rusherhack.client.RusherhackImpl49.Module_A8B988();
      BindManagerBase.unregister(var2);
      int var10004 = 3 & 5;
      return true & true;
   }

   public JsonSerializableImpl2 Rusherhack$90(String var1) {
      Rusherhack$43();
      List var10002 = Game$7();
      Iterator var7 = List.iterator();
      List var4 = var10002;

      label19:
      while (Iterator.hasNext()) {
         JsonSerializableImpl2 var6 = (JsonSerializableImpl2)Iterator.next();

         do {
            JsonSerializableImpl2.getName();
            if (!String.equalsIgnoreCase(var1)) {
               continue label19;
            }
         } while (var4 == null);

         return var6;
      }

      return null;
   }

   public static String U(String var0) {
      String var5 = var0;
      int var10000 = 4 << 3 ^ 3 ^ 5;
      int var10001 = 4 << 4 ^ (2 ^ 3) << (2 ^ 3);
      int var10002 = 3 << 3 ^ 2 ^ 5;
      String var9;
      String var10003 = var9 = var5;
      int var10004 = String.length();
      int var10005 = (int)(new char[var10004]);
      boolean var10007 = true;
      Object var7;
      Object var13 = var7 = var10004 - (3 & 5);
      char[] var3 = (char[])var10005;
      String var6 = var10003;
      Object var10 = var13;
      int var4 = var10001;

      while (var10 >= 0) {
         var10 = var3;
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

   public static void Š(Setting[] var0) {
      Ȗ = var0;
   }

   public static Setting[] Rusherhack$43() {
      return Ȗ;
   }

   static {
      if (Rusherhack$43() == null) {
         Š(new Setting[3]);
      }
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }
}
