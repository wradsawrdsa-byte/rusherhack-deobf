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
import net.minecraft.class_151;
import net.minecraft.class_1792;
import net.minecraft.class_2248;
import net.minecraft.class_2960;
import net.minecraft.class_7922;
import org.rusherhack.client.api.feature.command.arg.PlayerReference;
import org.rusherhack.client.api.utils.objects.Scrollbar;

public final class ItemRegistry {
   public static final HashMap<String[], class_1792[]> WILD_CARDS = new HashMap<>();
   public static final Map<String, class_1792> ITEMS = new HashMap<>();

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public static class_1792[] findItems(String var0) {
      String var3;
      String var5;
      label79: {
         var3 = BlockRegistry.V();
         var5 = String.toLowerCase();
         String var10002 = PlayerReference.$("\u0007\u000f\u0004\u0003\t\u0014\u000b\u0000\u001e\\");
         if (var3 != null) {
            if (!String.startsWith(var10002)) {
               break label79;
            }

            Scrollbar.$("#U Y-N/Z:\u0006");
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

               HashSet.add((class_1792)Entry.getValue());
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

      label66:
      while (var10009 != false) {
         var10009 = var11;
         Entry var12 = (Entry)Iterator.next();
         String[] var13;
         int var8 = (var13 = (String[])Entry.getKey()).length;
         String var10011 = 2 & 5;
         boolean var10013 = true;

         label62:
         while (true) {
            String var9 = var10011;

            while (var10011 < var8) {
               String var10 = var13[var9];
               var10011 = var5;
               boolean var10012 = String.contains(var10);
               if (var3 == null) {
                  continue label62;
               }

               if (var3 == null) {
                  continue label66;
               }

               if (var3 != null) {
                  if (var10012) {
                     HashSet.addAll(Arrays.asList((class_1792[])Entry.getValue()));
                  }

                  var9++;
               }
            }

            Iterator.hasNext();
            break;
         }
      }

      int var10010 = 3 ^ 3;
      boolean var15 = true;
      class_1792[] var14 = new class_1792[var10010];
      var15 = true;
      return HashSet.toArray(var14);
   }

   public static class_1792[] getItems(String var0) {
      String var3 = BlockRegistry.V();
      String var5 = String.toLowerCase();
      Map var10002 = String.startsWith(PlayerReference.$("\u0007\u000f\u0004\u0003\t\u0014\u000b\u0000\u001e\\"));
      if (var3 != null) {
         if (var10002 != false) {
            Scrollbar.$("#U Y-N/Z:\u0006");
            var5 = String.substring(String.length());
         }

         var10002 = ITEMS;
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
                  String var10007 = 2 & 5;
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
                              return (class_1792[])Entry.getValue();
                           }

                           var0++;
                        }
                     }
                  }
               }

               boolean var15 = true;
               class_1792[] var14 = new class_1792[0];
               var15 = true;
               return var14;
            }
         }

         var10002 = 4 ^ 5;
         int var10004 = 4 ^ 5;
      }

      class_1792[] var11 = new class_1792[var10002];
      int var12 = 1;
      var12 = 3 >> 2;
      boolean var10006 = true;
      ((Object[])var12)[ITEMS] = (int)((class_1792)Map.get(var5));
      return var11;
   }

   static {
      Iterator var11 = class_7922.iterator();

      while (Iterator.hasNext()) {
         class_1792 var12 = (class_1792)Iterator.next();
         class_7922.method_10221(var12);
         Map.put(class_2960.method_12832(), var12);
      }

      HashMap.forEach((var0, var1) -> {
         String var10000 = BlockRegistry.V();
         ArrayList var5 = new ArrayList();
         String var4 = var10000;
         class_2248[] var10;
         int var7 = (var10 = var1).length;
         ArrayList var11x = 2 & 5;
         boolean var10002 = true;
         ArrayList var9 = var11x;

         do {
            if (!(var11x < var7)) {
               int var10003 = 3 & 4;
               boolean var10005 = true;
               class_1792[] var12x = new class_1792[var10003];
               var10005 = true;
               HashMap.put(var5, List.toArray(var12x));
               break;
            }

            class_2248 var8 = var10[var9];
            var11x = var5;
            var9++;
            List.add(class_2248.method_8389());
         } while (var4 != null);
      });
   }

   public static String getID(class_1792 var0) {
      class_7922.method_10221(var0);
      return class_2960.method_12832();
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
