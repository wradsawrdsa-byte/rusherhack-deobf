package org.rusherhack.client.impl;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.function.Supplier;
import net.minecraft.class_2596;
import net.minecraft.class_2960;
import net.minecraft.class_3965;
import net.minecraft.class_5321;
import net.minecraft.class_9094;
import net.minecraft.class_9145;
import net.minecraft.class_9152;
import net.minecraft.class_6880.class_6883;
import org.rusherhack.core.setting.Setting;

public final class RusherhackImpl4 {
   public static final HashMap<class_9145<?>, Supplier<String>> Module_EA7FD4 = new HashMap<>();
   public static final HashMap<class_9145<?>, Supplier<String>> Ћ = new HashMap<>();
   private static final Map d = new HashMap(13);

   static {
      class_9094 var11 = new class_9094();
      class_9152 var12 = new class_9152();
      var11.equals(var12);
   }

   public static String Բ(class_2596<?> var0, boolean var1) {
      String var4;
      label101: {
         class_2596 var5 = var0;
         Class var17 = var5.getClass();
         FieldRegistryImpl.C_04E7();
         StringBuilder var6 = new StringBuilder();
         String var10002 = Class.getName();
         String var10003 = org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("6");
         String var13 = org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("7");
         String var7 = String.replace(var10003, var13);
         var4 = var10002;
         var7 = Map.getOrDefault(var7, var7);
         int var8;
         StringBuilder var10004 = var8 = String.lastIndexOf(org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("7"));
         if (var4 == null) {
            if (var10004 >= 0) {
               int var10008 = 2 ^ 3;
               String.substring(var8 + (2 ^ 3));
               String var10006 = org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("<");
               String var14 = org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("6");
               var7 = String.replace(var10006, var14);
            }

            var10004 = var6;
            StringBuilder.append(var7);
            if (var4 != null) {
               break label101;
            }
         }

         label59:
         if (var10004 != 0) {
            ArrayList var20 = new ArrayList();
            Class var18;
            var10004 = var18 = var17;

            while (true) {
               if (var10004 == null) {
                  break;
               }

               if (var4 != null) {
                  break label59;
               }

               var10004 = var18;
               if (var4 == null) {
                  if (var18 == class_2596.class) {
                     break;
                  }

                  var10004 = var20;
                  Field[] var15 = Class.getDeclaredFields();
                  Collections.addAll((Collection<? super Field>)var18, var15);
                  var18 = Class.getSuperclass();
               }
            }

            List.removeIf(var0x -> Modifier.isStatic(Field.getModifiers()));
            StringBuilder.append(org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("8\u000e\u0012"));
            Iterator var21 = List.iterator();

            while (true) {
               if (!Iterator.hasNext()) {
                  StringBuilder.append(org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("e"));
                  break;
               }

               Field var19 = (Field)Iterator.next();
               String var10010 = "U8";
               int var10014 = 4 ^ 5;
               Field.setAccessible(true ^ true);
               StringBuilder.append(org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56((String)var19));
               var7 = Field.getName();
               var7 = Map.getOrDefault(var7, var7);
               StringBuilder.append(var7);
               StringBuilder.append(org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("O8"));

               label65: {
                  try {
                     Object var10017 = Field.get(var5);
                     int var10018 = 3 & 4;
                     boolean var10020 = true;
                     StringBuilder.append(ʯ(var10017, var10018));
                  } catch (IllegalAccessException var16) {
                     break label65;
                  }

                  if (var4 != null) {
                     break;
                  }
               }

               StringBuilder.append(org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("\u0012"));
            }
         }
      }

      String var10005 = StringBuilder.toString();
      if (var4 != null) {
         Setting.Ǭ(!Setting.ԉ());
      }

      return var10005;
   }

   public static String ʯ(Object var0, int var1) {
      String[] var4 = FieldRegistryImpl.C_04E7();
      Object var5 = var0;
      if (var5 == null) {
         return org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("\u001bm\u0019t");
      }

      org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("U8");
      var0 = String.repeat(var1);
      boolean var10001 = var5 instanceof List;
      if (var4 == null) {
         if (var10001) {
            List var7 = (List)var5;
            StringBuilder var19 = new StringBuilder();
            StringBuilder.append(var0);
            StringBuilder.append(org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56(".\u0012"));
            Iterator var20 = List.iterator();

            while (Iterator.hasNext()) {
               Object var21 = Iterator.next();
               StringBuilder.append(var0);
               int var10013 = 3 >> 1;
               StringBuilder.append(ʯ(var21, var1 + (3 >> 1)));
               StringBuilder.append(org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("\u0012"));
            }

            StringBuilder.append(var0);
            StringBuilder.append(org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("E"));
            return StringBuilder.toString();
         }

         var10001 = var5 instanceof Map;
      }

      if (var4 == null) {
         if (var10001) {
            Map var17 = (Map)var5;
            StringBuilder var18 = new StringBuilder();
            StringBuilder.append(var0);
            StringBuilder.append(org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("\u000e\u0012"));
            Map.entrySet();
            Iterator var8 = Set.iterator();

            while (Iterator.hasNext()) {
               Entry var9 = (Entry)Iterator.next();
               StringBuilder.append(var0);
               Object var10011 = Entry.getKey();
               int var10012 = 2 & 5;
               boolean var10014 = true;
               StringBuilder.append(ʯ(var10011, var10012));
               StringBuilder.append(org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("O8"));
               Object var24 = Entry.getValue();
               int var10015 = 2 & 5;
               boolean var10017 = true;
               StringBuilder.append(ʯ(var24, var10015));
               StringBuilder.append(org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("\u0012"));
            }

            StringBuilder.append(var0);
            StringBuilder.append(org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("e"));
            return StringBuilder.toString();
         }

         var10001 = var5 instanceof class_3965;
      }

      if (var4 == null) {
         if (var10001) {
            class_3965 var16 = (class_3965)var5;
            StringBuilder var6 = new StringBuilder();
            StringBuilder.append(var0);
            StringBuilder.append(org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("\u000e\u0012"));
            StringBuilder.append(var0);
            StringBuilder.append(org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("\u0019w\u0016y\u0001q\u001avO8"));
            StringBuilder.append(class_3965.method_17784());
            StringBuilder.append(org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("\u0012"));
            StringBuilder.append(var0);
            StringBuilder.append(org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("\u0017t\u001a{\u001eH\u001akO8"));
            StringBuilder.append(class_3965.method_17777());
            StringBuilder.append(org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("\u0012"));
            StringBuilder.append(var0);
            StringBuilder.append(org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("|\u001cj\u0010{\u0001q\u001avO8"));
            StringBuilder.append(class_3965.method_17780());
            StringBuilder.append(org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("\u0012"));
            StringBuilder.append(var0);
            StringBuilder.append(org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("e"));
            return StringBuilder.toString();
         }

         var10001 = var5 instanceof class_6883;
      }

      if (var4 == null) {
         if (var10001) {
            class_6883.method_40237();
            class_5321.method_29177();
            return class_2960.toString();
         }

         if (var4 != null) {
            return var5.toString();
         }

         var10001 = var5 instanceof class_2596;
      }

      if (var10001) {
         class_2596 var23 = (class_2596)var5;
         int var14 = 3 & 5;
         return Բ(var23, (var14 != 0));
      } else {
         return var5.toString();
      }
   }

   public static void CommandImpl(class_9145<?> var0) {
      class_9145 var1 = var0;
      HashMap.put(var0, () -> {
         class_9145.comp_2231();
         return class_2960.method_12832();
      });
   }

   public static void Rusherhack$97(class_9145<?> var0) {
      class_9145 var1 = var0;
      HashMap.put(var0, () -> {
         class_9145.comp_2231();
         return class_2960.method_12832();
      });
   }

   private static Exception a(Exception var0) {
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
