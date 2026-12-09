package org.rusherhack.client.api.utils.registry;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import net.minecraft.class_1299;
import net.minecraft.class_151;
import net.minecraft.class_2960;
import net.minecraft.class_3483;
import net.minecraft.class_7922;
import org.rusherhack.client.api.feature.command.arg.BlockReference;
import org.rusherhack.client.api.ui.window.context.ContextAction;
import org.rusherhack.core.setting.Setting;

public final class EntityTypeRegistry {
   public static final HashMap<String[], class_1299<?>[]> WILD_CARDS = new HashMap<>();
   public static final Map<String, class_1299<?>> ENTITY_TYPES = new HashMap<>();

   static {
      ArrayList var11 = new ArrayList();
      Iterator var12 = class_7922.iterator();

      while (Iterator.hasNext()) {
         class_1299 var13 = (class_1299)Iterator.next();
         class_7922.method_10221(var13);
         Map.put(class_2960.method_12832(), var13);
         if (class_1299.method_20210(class_3483.field_54404)) {
            List.add(var13);
         }
      }

      int var10005 = 5 >> 2;
      String[] var10003 = new String[5 >> 2];
      int var14 = 1;
      var14 = 5 >> 3;
      boolean var10007 = true;
      var10003[var14] = ContextAction.$("\u0013F\u0010]\u0002");
      var14 = 3 ^ 3;
      var10007 = true;
      class_1299[] var17 = new class_1299[var14];
      var10007 = true;
      HashMap.put(var11, List.toArray(var17));
   }

   public static String getID(class_1299<?> var0) {
      class_7922.method_10221(var0);
      return class_2960.method_12832();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public static class_1299<?>[] findEntityTypes(String var0) {
      String var3;
      String var5;
      label84: {
         var3 = BlockRegistry.V();
         var5 = String.toLowerCase();
         String var10002 = ContextAction.$("D\u0018G\u0014J\u0003H\u0017]K");
         if (var3 != null) {
            if (!String.startsWith(var10002)) {
               break label84;
            }

            BlockReference.$(":\u00079\u000b4\u001c6\b#T");
         }

         var5 = String.substring(String.length());
      }

      HashSet var4 = new HashSet();
      Map.entrySet();
      Iterator var11 = Set.iterator();

      Iterator var10009;
      while (true) {
         if (Iterator.hasNext()) {
            Entry var6 = (Entry)Iterator.next();
            String var7 = (String)Entry.getKey();
            var10009 = String.contains(var5);
            if (var3 == null) {
               break;
            }

            if (var3 != null) {
               if (var10009 == false) {
                  continue;
               }

               HashSet.add((class_1299)Entry.getValue());
            }

            if (var3 != null) {
               continue;
            }
         }

         HashMap.entrySet();
         var11 = Set.iterator();
         var10009 = Iterator.hasNext();
         break;
      }

      label71:
      while (var10009 != false) {
         var10009 = var11;
         Entry var12 = (Entry)Iterator.next();
         String[] var13;
         int var8 = (var13 = (String[])Entry.getKey()).length;
         String var10011 = 3 ^ 3;
         boolean var10013 = true;

         label67:
         while (true) {
            String var9 = var10011;

            while (var10011 < var8) {
               String var10 = var13[var9];
               var10011 = var5;
               boolean var10012 = String.contains(var10);
               if (var3 == null) {
                  continue label67;
               }

               if (var3 == null) {
                  continue label71;
               }

               if (var3 != null) {
                  if (var10012) {
                     HashSet.addAll(Arrays.asList((class_1299[])Entry.getValue()));
                  }

                  var9++;
               }
            }

            Iterator.hasNext();
            break;
         }
      }

      int var10010 = 2 & 5;
      boolean var16 = true;
      class_1299[] var14 = new class_1299[var10010];
      var16 = true;
      class_1299[] var15 = HashSet.toArray(var14);
      if (!Setting.ResizeableWindowImpl3()) {
         BlockRegistry.έ("EI0c5");
      }

      return var15;
   }

   public static class_1299<?>[] getEntityTypes(String var0) {
      String var3 = BlockRegistry.V();
      String var5 = String.toLowerCase();
      Map var10002 = String.startsWith(ContextAction.$("D\u0018G\u0014J\u0003H\u0017]K"));
      if (var3 != null) {
         if (var10002 != false) {
            BlockReference.$(":\u00079\u000b4\u001c6\b#T");
            var5 = String.substring(String.length());
         }

         var10002 = ENTITY_TYPES;
         Map.containsKey(var5);
      }

      if (var3 != null) {
         if (var10002 == false) {
            HashMap.entrySet();
            Iterator var4 = Set.iterator();

            label57:
            while (true) {
               Iterator var10005 = Iterator.hasNext();

               label55:
               while (var10005 != false) {
                  var10005 = var4;
                  Entry var8 = (Entry)Iterator.next();
                  String[] var6;
                  int var7 = (var6 = (String[])Entry.getKey()).length;
                  String var10007 = 5 >> 3;
                  boolean var10009 = true;

                  while (true) {
                     var0 = var10007;

                     while (true) {
                        if (!(var10007 < var7)) {
                           continue label57;
                        }

                        String var9 = var6[var0];
                        var10007 = var5;
                        boolean var10008 = String.equalsIgnoreCase(var9);
                        if (var3 == null) {
                           break;
                        }

                        if (var3 == null) {
                           continue label55;
                        }

                        if (var3 != null) {
                           if (var10008) {
                              return (class_1299<?>[])Entry.getValue();
                           }

                           var0++;
                        }
                     }
                  }
               }

               boolean var15 = true;
               class_1299[] var14 = new class_1299[0];
               var15 = true;
               return var14;
            }
         }

         var10002 = 5 >> 2;
         int var10004 = 5 >> 2;
      }

      class_1299[] var11 = new class_1299[var10002];
      int var12 = 1;
      var12 = 3 >> 2;
      boolean var10006 = true;
      ((Object[])var12)[ENTITY_TYPES] = (int)((class_1299)Map.get(var5));
      return var11;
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
