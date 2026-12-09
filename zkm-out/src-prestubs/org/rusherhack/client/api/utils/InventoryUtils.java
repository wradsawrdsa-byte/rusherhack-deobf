package org.rusherhack.client.api.utils;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.BiFunction;
import java.util.function.Predicate;
import net.minecraft.class_1304;
import net.minecraft.class_151;
import net.minecraft.class_1661;
import net.minecraft.class_1713;
import net.minecraft.class_1723;
import net.minecraft.class_1735;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_310;
import net.minecraft.class_636;
import net.minecraft.class_746;
import org.rusherhack.client.api.Globals;

public final class InventoryUtils implements Globals {
   private static final Map d = new HashMap(13);

   public static int findItem(Predicate<class_1799> var0, Comparator<class_1799> var1, boolean var2, boolean var3) {
      String var6 = ItemUtils.C_04AF();
      Predicate var7 = var0;
      Predicate var10002 = Predicate.test(class_746.method_6047());
      if (var6 == null) {
         if (var10002 != false) {
            int var23 = getSelectedHotbarSlot();
            boolean var26 = true;
            return var23 + 36;
         }

         var10002 = (Predicate)var3;
      }

      label42: {
         if (var6 == null) {
            if (var10002 == false) {
               break label42;
            }

            var10002 = var7;
            Predicate.test(class_746.method_6079());
         }

         if (var6 != null) {
            return (int)var10002;
         }

         if (var10002 != false) {
            boolean var10004 = true;
            return 45;
         }
      }

      AtomicReference var21 = new AtomicReference();
      int var10006 = 1;
      AtomicInteger var20 = new AtomicInteger(-1);
      AtomicReference var19 = var21;
      AtomicInteger var18 = var20;
      Comparator var17 = var1;
      Predicate var16 = var7;
      BiFunction var22 = (var4, var5) -> lambda$findItem$1(var16, var17, var18, var19, (Integer)var4, (class_1799)var5);
      int var24 = 1;
      int var10003 = 2 & 5;
      boolean var10005 = true;
      var24 = 4 ^ 5;
      var10006 = 4 ^ 5;
      boolean var12 = var2;
      int var13 = var24;
      int var14 = var10003;
      int var15 = var10006;
      loopInventory(var22, (var15 != 0), (var14 != 0), (var13 != 0), var12);
      return AtomicInteger.get();
   }

   public static void swapSlots(int var0, int var1) {
      String var4 = ItemUtils.C_04AF();
      int var10 = var1;
      var1 = var0;
      class_310 var12 = Globals.mc;
      if (var4 == null) {
         if (Globals.mc.field_1724 == null) {
            return;
         }

         var12 = Globals.mc;
      }

      if (var4 == null) {
         if (var12.field_1761 == null) {
            return;
         }

         class_746 var9 = Globals.mc.field_1724;
         class_636.method_2906(Globals.mc.field_1724.field_7512.field_7763, var1, var10, class_1713.field_7791, var9);
      }

      class_636.method_2927();
   }

   public static class_1304 getEquipmentSlot(int var0) {
      switch (var0) {
         case 5:
            while (false) {
            }

            return class_1304.field_6169;
         case 6:
            return class_1304.field_6174;
         case 7:
            return class_1304.field_6172;
         case 8:
            return class_1304.field_6166;
         case 45:
            return class_1304.field_6171;
         default:
            return class_1304.field_6173;
      }
   }

   public static boolean isInventoryFull() {
      String var2 = ItemUtils.C_04AF();
      Predicate var10000 = class_1799::method_7960;
      int var10001 = 5 >> 3;
      boolean var10003 = true;
      int var10002 = 3 ^ 3;
      boolean var10004 = true;
      int var7 = var10002;
      int var8 = var10001;
      int var9 = findItem(var10000, (var8 != 0), (var7 != 0));
      var10003 = true;
      if (var9 == -1) {
         var10002 = 4 ^ 5;
         return true ^ true;
      } else {
         boolean var10 = true;
         return false;
      }
   }

   public static int findItemHotbar(class_1792 var0) {
      return findItemHotbar(var1 -> lambda$findItemHotbar$2(var0, var1));
   }

   public static void loopInventory(BiFunction<Integer, class_1799, Boolean> var0, boolean var1, boolean var2, boolean var3, boolean var4) {
      String var7;
      Object var10000;
      label121: {
         var7 = ItemUtils.C_04AF();
         var10000 = var1;
         if (var7 == null) {
            if (var1 != 0) {
               var10000 = 9;
               boolean var18 = true;
               break label121;
            }

            var10000 = 36;
         }

         boolean var10002 = true;
      }

      label115: {
         var1 = var10000;
         var10000 = var2;
         if (var7 == null) {
            if (var2 == 0) {
               var10000 = 45;
               boolean var20 = true;
               break label115;
            }

            var10000 = 46;
         }

         boolean var19 = true;
      }

      var2 = var10000;
      var10000 = var4;
      if (var7 == null) {
         if (var4 != 0) {
            int var10003 = 3 >> 1;
            var10000 = var2 - (3 >> 1);
         } else {
            var10000 = var1;
         }
      }

      Object var10 = var10000;
      var10000 = var4;

      while (true) {
         label125: {
            Object var10001;
            if (var10000 != 0) {
               var10000 = var10;
               if (var7 != null) {
                  break label125;
               }

               var10001 = var1;
               if (var7 == null) {
                  if (var10 < var1) {
                     break;
                  }

                  var10000 = var3;
                  break label125;
               }
            } else {
               var10000 = var10;
               var10001 = var2;
            }

            if (var10000 >= var10001) {
               break;
            }

            var10000 = var3;
         }

         Object var10004;
         label126: {
            label98:
            if (var10000 == 0) {
               var10000 = var10;
               int var17 = 36;
               boolean var21 = true;
               if (var7 == null) {
                  if (var10 < 36) {
                     break label98;
                  }

                  var10000 = var10;
                  if (var7 != null) {
                     break label126;
                  }

                  var17 = 44;
                  var21 = true;
               }

               if (var10000 <= var17) {
                  var10000 = var10;
                  break label126;
               }
            }

            var10000 = Globals.mc.field_1724.field_7498;
            class_1723.method_7611((int)var10);
            class_1799 var9 = class_1735.method_7677();
            Boolean var23 = (Boolean)BiFunction.apply(Integer.valueOf((int)var10), var9);
            if (Boolean.booleanValue()) {
               return;
            }

            var10004 = var10;
         }

         Object var10005 = var4;
         if (var7 == null) {
            if (var4 != false) {
               var10005 = -1;
               boolean var10007 = true;
            } else {
               var10005 = true;
            }
         }

         var10 = var10004 + var10005;
         var10004 = var4;
      }
   }

   public static int findItemHotbar(Predicate<class_1799> var0, Comparator<class_1799> var1) {
      String var4 = ItemUtils.C_04AF();
      Predicate var6 = var0;
      if (Predicate.test(class_746.method_6047())) {
         return getSelectedHotbarSlot();
      }

      AtomicReference var5 = new AtomicReference();
      boolean var10006 = true;
      AtomicInteger var19 = new AtomicInteger(-1);
      AtomicReference var18 = var5;
      AtomicInteger var17 = var19;
      Comparator var16 = var1;
      Predicate var15 = var6;
      BiFunction var10002 = (var4x, var5x) -> lambda$findItemHotbar$3(var15, var16, var17, var18, (Integer)var4x, (class_1799)var5x);
      boolean var10004 = true;
      var10004 = true;
      int var10003 = 3 & 5;
      int var10005 = 3 & 5;
      var10005 = 3 ^ 3;
      boolean var10008 = true;
      int var11 = var10005;
      int var12 = var10003;
      int var13 = var10005;
      int var14 = var10005;
      loopInventory(var10002, (var14 != 0), (var13 != 0), (var12 != 0), (var11 != 0));
      return AtomicInteger.get();
   }

   public static int getItemCount(class_1792 var0, boolean var1, boolean var2) {
      boolean var12 = var2;
      class_1792 var13 = var0;
      class_1792 var11 = var13;
      Predicate var14 = var1x -> lambda$getItemCount$4(var11, (class_1799)var1x);
      boolean var9 = var12;
      boolean var10 = var1;
      return getItemCount(var14, var10, var9);
   }

   public static void clickSlot(int var0, boolean var1) {
      String var4 = ItemUtils.C_04AF();
      boolean var10 = (var1 != 0);
      var1 = var0;
      if (Globals.mc.field_1724 != null && Globals.mc.field_1761 != null) {
         int var10003 = 5 >> 3;
         boolean var10005 = true;
         class_1713 var10004 = var10 ? class_1713.field_7794 : class_1713.field_7790;
         class_746 var9 = Globals.mc.field_1724;
         class_636.method_2906(Globals.mc.field_1724.field_7512.field_7763, var1, var10003, var10004, var9);
         class_636.method_2927();
      }
   }

   public static boolean isInventoryEmpty() {
      int var10004 = 4 ^ 5;
      AtomicBoolean var2;
      AtomicBoolean var11 = var2 = new AtomicBoolean(true ^ true);
      BiFunction var10000 = (var1, var2x) -> lambda$isInventoryEmpty$7(var11, (Integer)var1, (class_1799)var2x);
      boolean var10002 = true;
      int var10001 = 2 & 5;
      int var10003 = 1;
      var10004 = 3 >> 1;
      var10003 = 3 >> 1;
      int var16 = 3 & 4;
      boolean var10006 = true;
      int var7 = var16;
      int var8 = var10003;
      int var9 = var10001;
      int var10 = var10004;
      loopInventory(var10000, (var10 != 0), (var9 != 0), (var8 != 0), (var7 != 0));
      return AtomicBoolean.get();
   }

   public static int findItemHotbar(Predicate<class_1799> var0) {
      Object var7 = null;
      return findItemHotbar(var0, (Comparator<class_1799>)var7);
   }

   public static int findItem(class_1792 var0, boolean var1, boolean var2) {
      boolean var12 = var2;
      class_1792 var13 = var0;
      class_1792 var11 = var13;
      Predicate var14 = var1x -> lambda$findItem$0(var11, (class_1799)var1x);
      boolean var9 = var12;
      boolean var10 = var1;
      return findItem(var14, var10, var9);
   }

   public static int getItemCount(Predicate<class_1799> var0, boolean var1, boolean var2) {
      Predicate var6 = var0;
      ItemUtils.C_04AF();
      int var10003 = 5 >> 3;
      boolean var10005 = true;
      AtomicInteger var17 = new AtomicInteger(var10003);
      AtomicInteger var16 = var17;
      Predicate var15 = var6;
      BiFunction var10000 = (var2x, var3) -> lambda$getItemCount$5(var15, var16, (Integer)var2x, (class_1799)var3);
      int var10001;
      boolean var10002;
      if (!var1) {
         var10001 = 4 ^ 5;
         var10003 = 4 ^ 5;
         var10002 = var2;
      } else {
         var10001 = 0;
         boolean var19 = true;
         var10002 = var2;
      }

      var10005 = true;
      int var10004 = 3 >> 2;
      boolean var10006 = true;
      int var11 = var10004;
      boolean var12 = true;
      boolean var13 = var10002;
      int var14 = var10001;
      loopInventory(var10000, (var14 != 0), var13, var12, (var11 != 0));
      return AtomicInteger.get();
   }

   public static int getSelectedHotbarSlot() {
      class_746.method_31548();
      return class_1661.method_67532();
   }

   public static int getStackCount(Predicate<class_1799> var0, boolean var1, boolean var2) {
      Predicate var6 = var0;
      ItemUtils.C_04AF();
      int var10003 = 3 & 4;
      boolean var10005 = true;
      AtomicInteger var17 = new AtomicInteger(var10003);
      AtomicInteger var16 = var17;
      Predicate var15 = var6;
      BiFunction var10000 = (var2x, var3) -> lambda$getStackCount$6(var15, var16, (Integer)var2x, (class_1799)var3);
      int var10001;
      boolean var10002;
      if (!var1) {
         var10001 = 3 >> 1;
         var10003 = 3 >> 1;
         var10002 = var2;
      } else {
         var10001 = 0;
         boolean var19 = true;
         var10002 = var2;
      }

      var10005 = true;
      int var10004 = 3 & 4;
      boolean var10006 = true;
      int var11 = var10004;
      boolean var12 = true;
      boolean var13 = var10002;
      int var14 = var10001;
      loopInventory(var10000, (var14 != 0), var13, var12, (var11 != 0));
      return AtomicInteger.get();
   }

   public static void setHotbarSlot(int var0) {
      class_746.method_31548();
      class_1661.method_61496(var0);
   }

   public static int findItem(Predicate<class_1799> var0, boolean var1, boolean var2) {
      boolean var12 = var2;
      Predicate var13 = var0;
      boolean var9 = var12;
      boolean var10 = var1;
      Object var11 = null;
      return findItem(var13, (Comparator<class_1799>)var11, var10, var9);
   }

   public static int hotbarToInvSlot(int var0) {
      String var3 = ItemUtils.C_04AF();
      boolean var10003 = true;
      if (var0 == 40) {
         boolean var7 = true;
         return 45;
      }

      if (class_1661.method_7380(var0)) {
         var10003 = true;
         return var0 + 36;
      }

      switch (var0) {
         case 36:
            while (false) {
            }

            boolean var6 = true;
            return 8;
         case 37:
            boolean var5 = true;
            return 7;
         case 38:
            boolean var4 = true;
            return 6;
         case 39:
            boolean var10002 = true;
            return 5;
         default:
            return var0;
      }
   }

   public static int getInventorySlot(class_1304 param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IllegalStateException: Invalid switch case set: [[const(1)], [const(2)], [const(3)], [const(4)], [const(5)], [const(6)], [null]] for selector of type Lnet/minecraft/class_1304;
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchHeadExprent.checkExprTypeBounds(SwitchHeadExprent.java:63)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarTypeProcessor.checkTypeExpr(VarTypeProcessor.java:156)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarTypeProcessor.checkTypeExprent(VarTypeProcessor.java:137)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarTypeProcessor.lambda$processVarTypes$2(VarTypeProcessor.java:125)
      //   at org.jetbrains.java.decompiler.modules.decompiler.flow.DirectGraph.iterateExprents(DirectGraph.java:114)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarTypeProcessor.processVarTypes(VarTypeProcessor.java:125)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarTypeProcessor.calculateVarTypes(VarTypeProcessor.java:44)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarVersionsProcessor.setVarVersions(VarVersionsProcessor.java:68)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarProcessor.setVarVersions(VarProcessor.java:47)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:241)
      //
      // Bytecode:
      // 00: invokestatic org/rusherhack/client/api/utils/ItemUtils.ү ()Ljava/lang/String;
      // 03: astore 3
      // 04: getstatic org/rusherhack/client/api/utils/InventoryUtils$1.$SwitchMap$net$minecraft$world$entity$EquipmentSlot [I
      // 07: aload 0
      // 08: invokestatic net/minecraft/class_1304.ordinal ()I
      // 0b: iaload
      // 0c: tableswitch 86 1 6 40 54 60 65 71 80
      // 34: invokestatic org/rusherhack/client/api/utils/InventoryUtils.getSelectedHotbarSlot ()I
      // 37: bipush 0
      // 38: ifne 59
      // 3b: bipush 36
      // 3d: bipush 1
      // 3e: dup
      // 3f: pop2
      // 40: iadd
      // 41: ireturn
      // 42: bipush 45
      // 44: bipush 1
      // 45: dup
      // 46: pop2
      // 47: ireturn
      // 48: bipush 5
      // 49: bipush 1
      // 4a: dup
      // 4b: pop2
      // 4c: ireturn
      // 4d: bipush 6
      // 4f: bipush 1
      // 50: dup
      // 51: pop2
      // 52: ireturn
      // 53: bipush 7
      // 55: bipush 1
      // 56: dup
      // 57: pop2
      // 58: ireturn
      // 59: goto 37
      // 5c: bipush 8
      // 5e: bipush 1
      // 5f: dup
      // 60: pop2
      // 61: ireturn
      // 62: bipush -1
      // 63: bipush 1
      // 64: dup
      // 65: pop2
      // 66: ireturn
   }

   public static int invToHotbarSlot(int var0) {
      String var3 = ItemUtils.C_04AF();
      boolean var10003 = true;
      if (var0 == 45) {
         boolean var7 = true;
         return 40;
      }

      if (class_1723.method_36211(var0)) {
         var10003 = true;
         return var0 % 9;
      }

      switch (var0) {
         case 5:
            while (false) {
            }

            boolean var6 = true;
            return 39;
         case 6:
            boolean var5 = true;
            return 38;
         case 7:
            boolean var4 = true;
            return 37;
         case 8:
            boolean var10002 = true;
            return 36;
         default:
            return var0;
      }
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }
}
