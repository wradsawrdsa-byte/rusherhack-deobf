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
import net.minecraft.class_2185;
import net.minecraft.class_2190;
import net.minecraft.class_2199;
import net.minecraft.class_2244;
import net.minecraft.class_2248;
import net.minecraft.class_2281;
import net.minecraft.class_2478;
import net.minecraft.class_2480;
import net.minecraft.class_2960;
import net.minecraft.class_7922;
import org.rusherhack.client.api.ui.window.context.ContextAction;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.core.setting.Setting;

public final class BlockRegistry {
   public static final HashMap<String[], class_2248[]> WILD_CARDS = new HashMap<>();
   public static final Map<String, class_2248> BLOCKS = new HashMap<>();
   private static String EventImpl12;
   private static final Map d = new HashMap(13);

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public static class_2248[] findBlocks(String var0) {
      String var3;
      String var5;
      label87: {
         var3 = V();
         var5 = String.toLowerCase();
         String var10002 = ContextAction.$("D\u0018G\u0014J\u0003H\u0017]K");
         if (var3 != null) {
            if (!String.startsWith(var10002)) {
               break label87;
            }

            ItemUtils.$("[\u001bX\u0017U\u0000W\u0014BH");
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

               HashSet.add((class_2248)Entry.getValue());
            }

            if (var3 != null) {
               continue;
            }

            Setting.Ǭ(!Setting.ResizeableWindowImpl3());
         }

         HashMap.entrySet();
         var11 = Set.iterator();
         var10009 = Iterator.hasNext();
         break;
      }

      label74:
      while (var10009 != false) {
         var10009 = var11;
         Entry var12 = (Entry)Iterator.next();
         String[] var13;
         int var8 = (var13 = (String[])Entry.getKey()).length;
         String var10011 = 3 & 4;
         boolean var10013 = true;

         label70:
         while (true) {
            String var9 = var10011;

            while (var10011 < var8) {
               String var10 = var13[var9];
               var10011 = var5;
               boolean var10012 = String.contains(var10);
               if (var3 == null) {
                  continue label70;
               }

               if (var3 == null) {
                  continue label74;
               }

               if (var3 != null) {
                  if (var10012) {
                     HashSet.addAll(Arrays.asList((class_2248[])Entry.getValue()));
                  }

                  var9++;
               }
            }

            Iterator.hasNext();
            break;
         }
      }

      int var10010 = 2 & 5;
      boolean var15 = true;
      class_2248[] var14 = new class_2248[var10010];
      var15 = true;
      return HashSet.toArray(var14);
   }

   public static String getID(class_2248 var0) {
      class_7922.method_10221(var0);
      return class_2960.method_12832();
   }

   static {
      έ("zkaVFc");
      ArrayList var11 = new ArrayList();
      ArrayList var12 = new ArrayList();
      ArrayList var13 = new ArrayList();
      ArrayList var14 = new ArrayList();
      ArrayList var15 = new ArrayList();
      ArrayList var16 = new ArrayList();
      ArrayList var17 = new ArrayList();
      ArrayList var18 = new ArrayList();
      ArrayList var19 = new ArrayList();
      ArrayList var20 = new ArrayList();
      ArrayList var21 = new ArrayList();
      ArrayList var22 = new ArrayList();
      ArrayList var23 = new ArrayList();
      ArrayList var24 = new ArrayList();
      Iterator var25 = class_7922.iterator();

      while (Iterator.hasNext()) {
         class_2248 var26;
         if ((var26 = (class_2248)Iterator.next()) instanceof class_2281) {
            List.add(var26);
         } else if (var26 instanceof class_2480) {
            List.add(var26);
         } else if (var26 instanceof class_2199) {
            List.add(var26);
         } else if (var26 instanceof class_2244) {
            List.add(var26);
         } else if (var26 instanceof class_2478) {
            List.add(var26);
         } else if (var26 instanceof class_2185) {
            List.add(var26);
         } else if (var26 instanceof class_2190) {
            List.add(var26);
         }

         class_2248.method_63499();
         if (String.endsWith(ContextAction.$("v\u001e[\u0014"))) {
            List.add(var26);
         }

         class_2248.method_63499();
         if (String.endsWith(ItemUtils.$("-A\u001dY\u0016"))) {
            List.add(var26);
         }

         class_2248.method_63499();
         if (String.endsWith(ContextAction.$("v\u001dF\u0016"))) {
            List.add(var26);
            List.add(var26);
         }

         class_2248.method_63499();
         if (String.endsWith(ItemUtils.$("-F\u001eW\u001c]\u0001"))) {
            List.add(var26);
            List.add(var26);
         }

         class_2248.method_63499();
         if (String.endsWith(ContextAction.$("v\u0002H\u0001E\u0018G\u0016"))) {
            List.add(var26);
         }

         class_2248.method_63499();
         if (String.endsWith(ItemUtils.$("-A\u001dY\u001e"))) {
            List.add(var26);
         }

         class_2248.method_63499();
         if (String.endsWith(ContextAction.$(".]\u0014[\u0003H\u0012F\u0005]\u0010"))) {
            List.add(var26);
         }

         class_7922.method_10221(var26);
         Map.put(class_2960.method_12832(), var26);
      }

      int var10005 = 5 >> 2;
      String[] var10003 = new String[5 >> 2];
      int var27 = 1;
      var27 = 5 >> 3;
      int var10007 = 1;
      var10003[var27] = ItemUtils.$("A\u001dY\u0016");
      var27 = 3 ^ 3;
      var10007 = true;
      class_2248[] var30 = new class_2248[var27];
      var10007 = true;
      HashMap.put(var11, List.toArray(var30));
      var10007 = 5 >> 2;
      String[] var31 = new String[5 >> 2];
      int var35 = 1;
      var35 = 3 >> 2;
      int var10009 = 1;
      var31[var35] = ContextAction.$("\u0006F\u001eM\u0014G.E\u001eN\u0002");
      var35 = 3 & 4;
      var10009 = true;
      class_2248[] var38 = new class_2248[var35];
      var10009 = true;
      HashMap.put(var12, List.toArray(var38));
      var10009 = 3 & 5;
      String[] var39 = new String[3 & 5];
      int var43 = 1;
      var43 = 3 ^ 3;
      int var10011 = 1;
      var39[var43] = ItemUtils.$("\u0005Y\u001dR\u0017X-F\u001eW\u001c]\u0001");
      var43 = 3 ^ 3;
      var10011 = true;
      class_2248[] var46 = new class_2248[var43];
      var10011 = true;
      HashMap.put(var13, List.toArray(var46));
      var10011 = 3 & 5;
      String[] var47 = new String[3 & 5];
      int var51 = 1;
      var51 = 3 & 4;
      int var10013 = 1;
      var47[var51] = ContextAction.$("Z\u0010Y\u001d@\u001fN\u0002");
      var51 = 3 ^ 3;
      var10013 = true;
      class_2248[] var54 = new class_2248[var51];
      var10013 = true;
      HashMap.put(var14, List.toArray(var54));
      var10013 = 2 ^ 3;
      String[] var55 = new String[2 ^ 3];
      int var59 = 1;
      var59 = 3 ^ 3;
      int var10015 = 1;
      var55[var59] = ItemUtils.$("Y\u0000S\u0001");
      var59 = 2 & 5;
      var10015 = true;
      class_2248[] var62 = new class_2248[var59];
      var10015 = true;
      HashMap.put(var15, List.toArray(var62));
      var10015 = 5 >> 2;
      String[] var63 = new String[5 >> 2];
      int var67 = 1;
      var67 = 3 >> 2;
      int var10017 = 1;
      var63[var67] = ContextAction.$("^\u001eF\u001d");
      var67 = 3 ^ 3;
      var10017 = true;
      class_2248[] var70 = new class_2248[var67];
      var10017 = true;
      HashMap.put(var16, List.toArray(var70));
      var10017 = 2 ^ 3;
      String[] var71 = new String[2 ^ 3];
      int var75 = 1;
      var75 = 3 >> 2;
      int var10019 = 1;
      var71[var75] = ItemUtils.$("B\u0017D\u0000W\u0011Y\u0006B\u0013");
      var75 = 5 >> 3;
      var10019 = true;
      class_2248[] var78 = new class_2248[var75];
      var10019 = true;
      HashMap.put(var17, List.toArray(var78));
      var10019 = true;
      String[] var79 = new String[4];
      var10019 = true;
      var10019 = 2 & 5;
      int var10021 = 1;
      var79[var10019] = ContextAction.$("Z\u0019\\\u001dB\u0014[\u0013F\tL\u0002");
      var10021 = 5 >> 2;
      var79[5 >> 2] = ItemUtils.$("E\u001aC\u001e]\u0017D\u0001");
      int var89 = 1;
      var79[2] = ContextAction.$("\u0002A\u0004E\u001aL\u0003");
      var89 = true;
      var79[3] = ItemUtils.$("E\u001aC\u001e]\u0017D\u0010Y\n");
      var10019 = 2 & 5;
      var89 = true;
      class_2248[] var86 = new class_2248[var10019];
      var89 = true;
      HashMap.put(var19, List.toArray(var86));
      var89 = 5 >> 2;
      String[] var87 = new String[5 >> 2];
      int var94 = 1;
      var94 = 5 >> 3;
      int var10023 = 1;
      var87[var94] = ContextAction.$("J\u0019L\u0002]\u0002");
      var94 = 3 & 4;
      var10023 = true;
      class_2248[] var97 = new class_2248[var94];
      var10023 = true;
      HashMap.put(var18, List.toArray(var97));
      var10023 = 5 >> 2;
      String[] var98 = new String[5 >> 2];
      int var102 = 1;
      var102 = 3 & 4;
      int var10025 = 1;
      var98[var102] = ItemUtils.$("W\u001c@\u001bZ\u0001");
      var102 = 3 & 4;
      var10025 = true;
      class_2248[] var105 = new class_2248[var102];
      var10025 = true;
      HashMap.put(var20, List.toArray(var105));
      var10025 = true;
      String[] var106 = new String[2];
      var10025 = true;
      var10025 = 3 & 4;
      int var10027 = 1;
      var106[var10025] = ContextAction.$("K\u0014M\u0002");
      var10027 = 4 ^ 5;
      var106[4 ^ 5] = ItemUtils.$("\u0010S\u0016");
      var10025 = 3 & 4;
      int var116 = 1;
      class_2248[] var113 = new class_2248[var10025];
      var116 = true;
      HashMap.put(var21, List.toArray(var113));
      var116 = true;
      String[] var114 = new String[2];
      var116 = true;
      var116 = 2 & 5;
      int var10029 = 1;
      var114[var116] = ContextAction.$("\u0002@\u0016G\u0002");
      var10029 = 2 ^ 3;
      var114[2 ^ 3] = ItemUtils.$("E\u001bQ\u001c");
      var116 = 2 & 5;
      int var125 = 1;
      class_2248[] var122 = new class_2248[var116];
      var125 = true;
      HashMap.put(var22, List.toArray(var122));
      var125 = true;
      String[] var123 = new String[2];
      var125 = true;
      var125 = 3 & 4;
      int var10031 = 1;
      var123[var125] = ContextAction.$("\u0013H\u001fG\u0014[\u0002");
      var10031 = 3 >> 1;
      var123[3 >> 1] = ItemUtils.$("T\u0013X\u001cS\u0000");
      var125 = 2 & 5;
      int var134 = 1;
      class_2248[] var131 = new class_2248[var125];
      var134 = true;
      HashMap.put(var23, List.toArray(var131));
      var134 = true;
      String[] var132 = new String[4];
      var134 = true;
      var134 = 3 & 4;
      int var10033 = 1;
      var132[var134] = ContextAction.$("\u0019L\u0010M\u0002");
      var10033 = 3 >> 1;
      var132[3 >> 1] = ItemUtils.$("^\u0017W\u0016");
      boolean var142 = true;
      var132[2] = ContextAction.$("Z\u001a\\\u001dE\u0002");
      var142 = true;
      var132[3] = ItemUtils.$("\u0001]\u0007Z\u001e");
      var134 = 5 >> 3;
      var142 = true;
      class_2248[] var140 = new class_2248[var134];
      var142 = true;
      HashMap.put(var24, List.toArray(var140));
   }

   public static class_2248[] getBlocks(String var0) {
      String var3 = V();
      String var5 = String.toLowerCase();
      Map var10002 = String.startsWith(ContextAction.$("D\u0018G\u0014J\u0003H\u0017]K"));
      if (var3 != null) {
         if (var10002 != false) {
            ItemUtils.$("[\u001bX\u0017U\u0000W\u0014BH");
            var5 = String.substring(String.length());
         }

         var10002 = BLOCKS;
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
                  String var10007 = 3 ^ 3;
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
                              return (class_2248[])Entry.getValue();
                           }

                           var0++;
                        }
                     }
                  }
               }

               boolean var15 = true;
               class_2248[] var14 = new class_2248[0];
               var15 = true;
               return var14;
            }
         }

         var10002 = 5 >> 2;
         int var10004 = 5 >> 2;
      }

      class_2248[] var11 = new class_2248[var10002];
      int var12 = 1;
      var12 = 2 & 5;
      boolean var10006 = true;
      ((Object[])var12)[BLOCKS] = (int)((class_2248)Map.get(var5));
      return var11;
   }

   public static void έ(String var0) {
      EventImpl12 = var0;
   }

   public static String V() {
      return EventImpl12;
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
