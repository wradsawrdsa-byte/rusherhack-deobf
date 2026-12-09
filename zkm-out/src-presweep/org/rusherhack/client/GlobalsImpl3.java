package org.rusherhack.client;

import it.unimi.dsi.fastutil.doubles.DoubleArrayList;
import it.unimi.dsi.fastutil.doubles.DoubleList;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectArrayMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import net.minecraft.class_1282;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1511;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2484;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_2791;
import net.minecraft.class_2806;
import net.minecraft.class_2826;
import net.minecraft.class_3532;
import net.minecraft.class_3726;
import net.minecraft.class_3965;
import net.minecraft.class_4048;
import net.minecraft.class_4739;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_8111;
import net.minecraft.class_2338.class_2339;
import net.minecraft.class_239.class_240;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.entity.IMixinEntity;
import org.rusherhack.client.api.accessors.world.IMixinDamageSources;
import org.rusherhack.core.setting.Setting;

public final class GlobalsImpl3 implements Globals {
   private static final class_1282 à;
   private static final Long2ObjectMap<class_2680> Module_812EEF = new Long2ObjectArrayMap();
   private static final ThreadLocal<Rusherhack$68> ShortListHudElementImpl5 = ThreadLocal.withInitial(Rusherhack$68::new);
   private static final Int2ObjectMap<double[]> Rusherhack$9 = new Int2ObjectOpenHashMap();

   public static class_2680 Ɛ(class_2338 var0) {
      int var3 = GlobalsImpl11.Ĳ();
      class_2338 var4 = var0;
      class_2680 var5;
      Object var10002 = var5 = (class_2680)Long2ObjectMap.get(class_2338.method_10063());
      if (var3 != 0) {
         if (var10002 != null) {
            return var5;
         }

         var10002 = var4;
         class_2338.method_10263();
         Module_CC6D98(class_2338.method_10264(), (int)var4, class_2338.method_10260());
      }

      return (class_2680)var10002;
   }

   private static boolean Š(double var0, double var2, double var4, class_243 var6, class_3726 var7, boolean var8) {
      int var11;
      class_243 var26;
      double var10000;
      double var10001;
      var11 = GlobalsImpl11.Վ();
      var26 = var6;
      var10000 = var0;
      var10001 = var26.field_1352;
      label188:
      if (var11 == 0) {
         if (Double.compare(var0, var26.field_1352) == 0) {
            var10000 = var2;
            var10001 = var26.field_1351;
            if (var11 != 0) {
               break label188;
            }

            if (Double.compare(var2, var26.field_1351) == 0) {
               var10000 = var4;
               var10001 = var26.field_1350;
               if (var11 != 0) {
                  break label188;
               }

               if (Double.compare(var4, var26.field_1350) == 0) {
                  int var10002 = 2 ^ 3;
                  return true ^ true;
               }
            }
         }

         var10000 = -1.0E-7;
         var10001 = var26.field_1352;
      }

      double var12 = class_3532.method_16436(var10000, var10001, var0);
      double var14 = class_3532.method_16436(-1.0E-7, var26.field_1351, var2);
      double var16 = class_3532.method_16436(-1.0E-7, var26.field_1350, var4);
      double var18 = class_3532.method_16436(-1.0E-7, var0, var26.field_1352);
      double var20 = class_3532.method_16436(-1.0E-7, var2, var26.field_1351);
      double var22 = class_3532.method_16436(-1.0E-7, var4, var26.field_1350);
      int var24 = class_3532.method_15357(var18);
      int var25 = class_3532.method_15357(var20);
      int var44 = class_3532.method_15357(var22);
      class_2339 var27 = new class_2339(var24, var25, var44);
      boolean var38 = var8;
      class_3726 var39 = var7;
      class_2339 var40 = var27;
      class_3965 var28;
      if (var11 == 0 && (var28 = C_0257(var0, var2, var4, var26, var40, var39, var38)) == null) {
         int var29;
         int var30;
         int var31;
         label174: {
            var12 -= var18;
            var14 -= var20;
            var16 -= var22;
            var29 = class_3532.method_17822(var12);
            var30 = class_3532.method_17822(var14);
            var31 = class_3532.method_17822(var16);
            int var54 = var29;
            if (var11 == 0) {
               if (var29 == 0) {
                  var10000 = Double.MAX_VALUE;
                  break label174;
               }

               var54 = var29;
            }

            var10000 = var54 / var12;
         }

         double var32;
         label168: {
            var32 = var10000;
            int var56 = var30;
            if (var11 == 0) {
               if (var30 == 0) {
                  var10000 = Double.MAX_VALUE;
                  break label168;
               }

               var56 = var30;
            }

            var10000 = var56 / var14;
         }

         label162: {
            var12 = var10000;
            int var58 = var31;
            if (var11 == 0) {
               if (var31 == 0) {
                  var10000 = Double.MAX_VALUE;
                  break label162;
               }

               var58 = var31;
            }

            var10000 = var58 / var16;
         }

         var14 = var10000;
         var16 = var32 * (var29 > 0 ? 1.0 - class_3532.method_15385(var18) : class_3532.method_15385(var18));
         var18 = var12 * (var30 > 0 ? 1.0 - class_3532.method_15385(var20) : class_3532.method_15385(var20));
         var20 = var14 * (var31 > 0 ? 1.0 - class_3532.method_15385(var22) : class_3532.method_15385(var22));

         while (true) {
            label153: {
               if (!(var16 <= 1.0)) {
                  double var67;
                  var60 = (var67 = var18 - 1.0) == 0.0 ? 0 : (var67 < 0.0 ? -1 : 1);
                  if (var11 != 0) {
                     break label153;
                  }

                  if (var60 > 0) {
                     double var68;
                     var61 = (var68 = var20 - 1.0) == 0.0 ? 0 : (var68 < 0.0 ? -1 : 1);
                     if (var11 != 0) {
                        break;
                     }

                     if (var61 > 0) {
                        var61 = 1;
                        boolean var64 = true;
                        break;
                     }
                  }
               }

               double var69;
               var60 = (var69 = var16 - var18) == 0.0 ? 0 : (var69 < 0.0 ? -1 : 1);
            }

            label193: {
               if (var11 == 0) {
                  if (var60 < 0) {
                     double var70;
                     int var62 = (var70 = var16 - var20) == 0.0 ? 0 : (var70 < 0.0 ? -1 : 1);
                     if (var11 == 0) {
                        if (var62 < 0) {
                           var24 += var29;
                           var16 += var32;
                           break label193;
                        }

                        var62 = var44 + var31;
                     }

                     var44 = var62;
                     var20 += var14;
                     break label193;
                  }

                  double var71;
                  var60 = (var71 = var18 - var20) == 0.0 ? 0 : (var71 < 0.0 ? -1 : 1);
               }

               if (var11 == 0) {
                  if (var60 < 0) {
                     var25 += var30;
                     var18 += var12;
                     break label193;
                  }

                  var60 = var44 + var31;
               }

               var44 = var60;
               var20 += var14;
            }

            class_2339 var10005 = class_2339.method_10103(var24, var25, var44);
            boolean var41 = var8;
            class_3726 var42 = var7;
            class_2339 var43 = var10005;
            class_3965 var63 = var28 = C_0257(var2, var4, (double)var26, (class_243)var27, var43, var42, var41);

            while (var63 != null) {
               var63 = var28;
               if (var11 == 0) {
                  if (class_3965.method_17783() == class_240.field_1333) {
                     int var66 = 4 ^ 5;
                     return true ^ true;
                  }

                  boolean var10004 = true;
                  return false;
               }
            }
         }

         return (var61 != 0);
      } else if (class_3965.method_17783() == class_240.field_1333) {
         int var65 = 5 >> 2;
         return (5 >> 2 != 0);
      } else {
         boolean var10003 = true;
         return false;
      }
   }

   public static float ColorSetting$10(class_1511 var0, class_1309 var1, boolean var2, int var3) {
      int var15 = var3;
      class_243 var10001 = class_1511.method_73189();
      int var10 = var15;
      boolean var11 = var2;
      class_1309 var12 = var1;
      class_1282 var13 = à;
      float var14 = 6.0F;
      return Ս(var10001, var14, var13, var12, var11, var10);
   }

   public static class_2680 Module_CC6D98(int var0, int var1, int var2) {
      int var5 = GlobalsImpl11.Ĳ();
      int var6 = var0;
      if (var5 != 0) {
         if (class_638.method_31601(var1)) {
            return class_2248.method_9564();
         }

         ThreadLocal.get();
      }

      label95: {
         Rusherhack$68 var10000 = var27 = (Rusherhack$68)Globals.mc.field_1687;
         if (var5 != 0) {
            if (var10000.RusherhackImpl19 == Globals.mc.field_1687) {
               break label95;
            }

            var10000 = var27;
         }

         class_638 var13 = Globals.mc.field_1687;
         var27.RusherhackImpl19 = var13;
         Object var14 = null;
         var27.RusherhackImpl10 = (class_2791)var14;
         Object var15 = null;
         var27.Module_0285D3 = (class_2826)var15;
         int var16;
         int var10002 = var16 = Integer.MIN_VALUE;
         var10000.Ц = var16;
         int var17;
         int var10001 = var17 = var10002;
         var27.Ѯ = var17;
         int var18 = var10001;
         var10000.Ғ = var18;
      }

      label89: {
         int var7;
         int var8;
         label88: {
            boolean var10003 = true;
            var7 = var6 >> 4;
            var10003 = true;
            var8 = var2 >> 4;
            int var30 = var7;
            int var31 = var27.Ғ;
            if (var5 != 0) {
               if (var7 != var27.Ғ) {
                  break label88;
               }

               var30 = var8;
               var31 = var27.Ѯ;
            }

            if (var30 == var31) {
               break label89;
            }
         }

         int var19 = var7;
         var27.Ғ = var19;
         int var20 = var8;
         var27.Ѯ = var20;
         class_638 var36 = Globals.mc.field_1687;
         int var10007 = 3 ^ 3;
         boolean var10009 = true;
         int var21 = var10007;
         class_2791 var22 = class_638.method_8402(var7, var8, class_2806.field_12803, (var21 != 0));
         ((Rusherhack$68)var36).RusherhackImpl10 = var22;
         Rusherhack$68 var23 = var27;
         ((Rusherhack$68)Integer.MIN_VALUE).Ц = (int)var23;
      }

      if (var27.RusherhackImpl10 == null) {
         return class_2248.method_9564();
      }

      int var28;
      if ((var28 = class_638.method_31602(var1)) != var27.Ц) {
         Rusherhack$68 var33;
         label77: {
            label76: {
               class_2826[] var29 = class_2791.method_12006();
               int var32 = var28;
               if (var5 != 0) {
                  if (var28 < 0) {
                     break label76;
                  }

                  var32 = var28;
               }

               if (var32 < var29.length) {
                  var33 = var27;
                  class_2826 var24 = var29[var28];
                  var27.Module_0285D3 = var24;
                  break label77;
               }
            }

            var33 = var27;
            Object var25 = null;
            var27.Module_0285D3 = (class_2826)var25;
         }

         int var26 = var28;
         var33.Ц = var26;
      }

      if ((var5 == 0 || var27.Module_0285D3 != null) && (var5 == 0 || !class_2826.method_38292())) {
         boolean var10005 = true;
         int var34 = var6 & 15;
         boolean var10006 = true;
         int var37 = var1 & 15;
         boolean var38 = true;
         return class_2826.method_12254(var34, var37, var2 & 15);
      } else {
         return class_2248.method_9564();
      }
   }

   private static class_3965 C_0257(double var0, double var2, double var4, class_243 var6, class_2338 var7, class_3726 var8, boolean var9) {
      int var12 = GlobalsImpl11.Վ();
      class_243 var13 = var6;
      class_2680 var22 = Ɛ(var7);
      Object var10001 = class_2680.method_26215();
      if (var12 == 0) {
         if (var10001 != 0) {
            return null;
         }

         var10001 = var9;
      }

      label49:
      if (var12 == 0) {
         if (var10001 != 0) {
            var10001 = var22;
            class_2680.method_26204();
            float var25;
            int var10003 = (var25 = class_2248.method_9520() - 1200.0F) == 0.0F ? 0 : (var25 < 0.0F ? -1 : 1);
            if (var12 != 0) {
               break label49;
            }

            if (var10003 < 0) {
               return null;
            }
         }

         var10001 = var13;
         double var26;
         int var10002 = (var26 = class_243.method_1028(var0, var2, var4) - 1.0E-7) == 0.0 ? 0 : (var26 < 0.0 ? -1 : 1);
      }

      if (var10001 < 0) {
         return null;
      }

      class_3726 var18 = var8;
      class_2338 var19 = var7;
      class_265 var23 = class_2680.method_26194(Globals.mc.field_1687, var19, var18);
      if (var12 == 0 && class_265.method_1110()) {
         return null;
      }

      class_243 var24 = new class_243(var0, var2, var4);
      class_2338 var20 = var7;
      class_243 var21 = var13;
      return class_265.method_1092(var24, var21, var20);
   }

   private static float Rusherhack$141(class_243 var0, class_1309 var1, boolean var2, int var3) {
      int var6 = GlobalsImpl11.Վ();
      class_243 var9 = var0;
      IMixinEntity.getDimensions();
      int var14 = var3;
      double[] var7;
      class_238 var20;
      if ((var7 = ListItemContent$6(var20 = class_4048.method_30757(GlobalsImpl2.Rusherhack$99(var1, var14)))).length == 0) {
         return 0.0F;
      }

      class_3726 var19 = class_3726.method_16195(var1);
      int var10002 = 5 >> 3;
      boolean var10004 = true;
      int var8 = var10002;
      var10002 = 2 & 5;
      var10004 = true;

      for (int var17 = var10002; var10002 < var7.length; var10002 = var17) {
         double var22 = var7[var17] + var20.field_1323;
         int var10007 = 5 >> 2;
         double var10003 = var7[var17 + (5 >> 2)] + var20.field_1322;
         boolean var10008 = true;
         double var25 = var7[var17 + 2] + var20.field_1321;
         boolean var15 = var2;
         class_3726 var16 = var19;
         if (Š(var22, var10003, var25, var9, var16, var15)) {
            var8++;
         }

         var17 += 3;
      }

      var10002 = var7.length;
      boolean var10005 = true;
      int var18 = var10002 / 3;
      return (float)var8 / var18;
   }

   static {
      IMixinDamageSources var10001 = (IMixinDamageSources)class_638.method_48963();
      class_746 var17 = Globals.mc.field_1724;
      Object var18 = null;
      à = IMixinDamageSources.invokeSource(class_8111.field_42332, (class_1297)var18, var17);
   }

   public static class_2338[] ȱ(class_2338 var0, boolean var1) {
      int var4;
      class_2338 var5;
      class_2680 var10002;
      var4 = GlobalsImpl11.Ĳ();
      var5 = var0;
      class_2680 var6 = class_638.method_8320(var5);
      var10002 = class_2680.method_26215();
      label52:
      if (var4 != 0) {
         label50:
         if (var10002 == false) {
            label55: {
               var10002 = var6;
               class_2680 var10003 = class_2680.method_26204() instanceof class_4739;
               if (var4 != 0) {
                  if (var10003 != false) {
                     break label55;
                  }

                  var10003 = var6;
                  boolean var10004 = class_2680.method_26204() instanceof class_2484;
               }

               if (var4 == 0) {
                  break label52;
               }

               if (var10003 == false) {
                  break label50;
               }
            }

            var5 = class_2338.method_10084();
         }

         var10002 = (class_2680)var1;
      }

      if (var4 != 0) {
         if (var10002 != false) {
            int var13 = 1;
            class_2338[] var9 = new class_2338[5];
            var13 = true;
            var13 = 2 & 5;
            int var18 = 1;
            var9[var13] = var5;
            var13 = 3 & 5;
            var18 = 3 & 5;
            ((Object[])var5)[class_2350.field_11043] = class_2338.method_10081(class_2350.method_62675());
            boolean var20 = true;
            ((Object[])var5)[class_2350.field_11035] = class_2338.method_10081(class_2350.method_62675());
            int var10007 = 2;
            boolean var22 = true;
            ((Object[])var5)[class_2350.field_11039] = class_2338.method_10081(class_2350.method_62675());
            int var21 = 3;
            boolean var23 = true;
            ((Object[])var5)[class_2350.field_11034] = class_2338.method_10081(class_2350.method_62675());
            return 4;
         }

         var10002 = 4;
         boolean var10 = true;
      }

      class_2338[] var8 = new class_2338[var10002];
      int var11 = 1;
      var11 = 3 & 4;
      int var10006 = 1;
      ((Object[])var5)[class_2350.field_11043] = class_2338.method_10081(class_2350.method_62675());
      var10006 = 3 >> 1;
      int var10008 = 3 >> 1;
      ((Object[])var5)[class_2350.field_11035] = class_2338.method_10081(class_2350.method_62675());
      boolean var10010 = true;
      ((Object[])var5)[class_2350.field_11039] = class_2338.method_10081(class_2350.method_62675());
      int var10009 = 2;
      boolean var10012 = true;
      ((Object[])var5)[class_2350.field_11034] = class_2338.method_10081(class_2350.method_62675());
      if (!Setting.ResizeableWindowImpl3()) {
         GlobalsImpl11.EventImpl6(++var4);
      }

      return 3;
   }

   public static float Ս(class_243 param0, float param1, class_1282 param2, class_1309 param3, boolean param4, int param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IllegalStateException: Invalid switch case set: [[const(1)], [const(2)], [const(3), const(4)], [null]] for selector of type Lnet/minecraft/class_1267;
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
      // 000: invokestatic org/rusherhack/client/GlobalsImpl11.Վ ()I
      // 003: istore 8
      // 005: aload 0
      // 006: fload 1
      // 007: fstore 0
      // 008: astore 1
      // 009: aload 3
      // 00a: instanceof net/minecraft/class_1657
      // 00d: iload 8
      // 00f: ifne 048
      // 012: ifeq 044
      // 015: goto 01f
      // 018: checkcast java/lang/MatchException
      // 01b: invokestatic org/rusherhack/client/GlobalsImpl3.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 01e: athrow
      // 01f: aload 3
      // 020: checkcast net/minecraft/class_1657
      // 023: dup
      // 024: astore 9
      // 026: invokestatic net/minecraft/class_1657.method_68878 ()Z
      // 029: iload 8
      // 02b: ifne 048
      // 02e: ifeq 044
      // 031: goto 03b
      // 034: checkcast java/lang/MatchException
      // 037: invokestatic org/rusherhack/client/GlobalsImpl3.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 03a: athrow
      // 03b: fconst_0
      // 03c: freturn
      // 03d: checkcast java/lang/MatchException
      // 040: invokestatic org/rusherhack/client/GlobalsImpl3.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 043: athrow
      // 044: aload 3
      // 045: instanceof net/minecraft/class_7260
      // 048: iload 8
      // 04a: ifne 088
      // 04d: ifeq 07a
      // 050: goto 05a
      // 053: checkcast java/lang/MatchException
      // 056: invokestatic org/rusherhack/client/GlobalsImpl3.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 059: athrow
      // 05a: aload 3
      // 05b: checkcast net/minecraft/class_7260
      // 05e: dup
      // 05f: astore 9
      // 061: aconst_null
      // 062: checkcast net/minecraft/class_1927
      // 065: invokestatic net/minecraft/class_7260.method_5659 (Lnet/minecraft/class_1927;)Z
      // 068: iload 8
      // 06a: ifne 088
      // 06d: ifne 08b
      // 070: goto 07a
      // 073: checkcast java/lang/MatchException
      // 076: invokestatic org/rusherhack/client/GlobalsImpl3.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 079: athrow
      // 07a: aload 3
      // 07b: instanceof net/minecraft/class_1531
      // 07e: goto 088
      // 081: checkcast java/lang/MatchException
      // 084: invokestatic org/rusherhack/client/GlobalsImpl3.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 087: athrow
      // 088: ifeq 094
      // 08b: fconst_0
      // 08c: freturn
      // 08d: checkcast java/lang/MatchException
      // 090: invokestatic org/rusherhack/client/GlobalsImpl3.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 093: athrow
      // 094: fload 0
      // 095: fconst_2
      // 096: fmul
      // 097: fstore 9
      // 099: aload 1
      // 09a: aload 3
      // 09b: invokestatic net/minecraft/class_1309.method_73189 ()Lnet/minecraft/class_243;
      // 09e: checkcast net/minecraft/class_243
      // 0a1: invokestatic net/minecraft/class_243.method_1025 (Lnet/minecraft/class_243;)D
      // 0a4: fload 9
      // 0a6: dup
      // 0a7: fmul
      // 0a8: f2d
      // 0a9: dcmpl
      // 0aa: ifle 0b6
      // 0ad: fconst_0
      // 0ae: freturn
      // 0af: checkcast java/lang/MatchException
      // 0b2: invokestatic org/rusherhack/client/GlobalsImpl3.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0b5: athrow
      // 0b6: aload 3
      // 0b7: dup
      // 0b8: iload 5
      // 0ba: istore 16
      // 0bc: checkcast net/minecraft/class_1309
      // 0bf: iload 16
      // 0c1: invokestatic org/rusherhack/client/GlobalsImpl2.Rusherhack$99 (Lnet/minecraft/class_1309;I)Lnet/minecraft/class_243;
      // 0c4: aload 1
      // 0c5: checkcast net/minecraft/class_243
      // 0c8: invokestatic net/minecraft/class_243.method_1025 (Lnet/minecraft/class_243;)D
      // 0cb: invokestatic java/lang/Math.sqrt (D)D
      // 0ce: fload 9
      // 0d0: f2d
      // 0d1: ddiv
      // 0d2: dstore 10
      // 0d4: dconst_1
      // 0d5: dload 10
      // 0d7: dsub
      // 0d8: aload 1
      // 0d9: aload 3
      // 0da: iload 4
      // 0dc: iload 5
      // 0de: istore 17
      // 0e0: istore 18
      // 0e2: astore 19
      // 0e4: checkcast net/minecraft/class_243
      // 0e7: aload 19
      // 0e9: checkcast net/minecraft/class_1309
      // 0ec: iload 18
      // 0ee: iload 17
      // 0f0: invokestatic org/rusherhack/client/GlobalsImpl3.Rusherhack$141 (Lnet/minecraft/class_243;Lnet/minecraft/class_1309;ZI)F
      // 0f3: f2d
      // 0f4: dmul
      // 0f5: dup2
      // 0f6: dstore 10
      // 0f8: dup2
      // 0f9: dmul
      // 0fa: dload 10
      // 0fc: dadd
      // 0fd: ldc2_w 2.0
      // 100: ddiv
      // 101: ldc2_w 7.0
      // 104: dmul
      // 105: fload 9
      // 107: f2d
      // 108: dmul
      // 109: dconst_1
      // 10a: dadd
      // 10b: d2i
      // 10c: i2f
      // 10d: fstore 0
      // 10e: instanceof net/minecraft/class_1657
      // 111: iload 8
      // 113: ifne 1dc
      // 116: ifeq 1d2
      // 119: goto 123
      // 11c: checkcast java/lang/MatchException
      // 11f: invokestatic org/rusherhack/client/GlobalsImpl3.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 122: athrow
      // 123: aload 2
      // 124: invokestatic net/minecraft/class_1282.method_5514 ()Z
      // 127: iload 8
      // 129: ifne 1b7
      // 12c: goto 136
      // 12f: checkcast java/lang/MatchException
      // 132: invokestatic org/rusherhack/client/GlobalsImpl3.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 135: athrow
      // 136: ifeq 1b4
      // 139: goto 143
      // 13c: checkcast java/lang/MatchException
      // 13f: invokestatic org/rusherhack/client/GlobalsImpl3.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 142: athrow
      // 143: getstatic org/rusherhack/client/Rusherhack$117.ʑ [I
      // 146: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 149: checkcast net/minecraft/class_310
      // 14c: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 14f: invokestatic net/minecraft/class_638.method_8407 ()Lnet/minecraft/class_1267;
      // 152: invokestatic net/minecraft/class_1267.ordinal ()I
      // 155: iaload
      // 156: tableswitch 37 1 4 54 70 86 86
      // 174: checkcast java/lang/MatchException
      // 177: invokestatic org/rusherhack/client/GlobalsImpl3.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 17a: athrow
      // 17b: new java/lang/MatchException
      // 17e: dup
      // 17f: aconst_null
      // 180: dup
      // 181: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 184: athrow
      // 185: checkcast java/lang/MatchException
      // 188: invokestatic org/rusherhack/client/GlobalsImpl3.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 18b: athrow
      // 18c: fload 0
      // 18d: bipush 0
      // 18e: ifne 1a2
      // 191: fconst_2
      // 192: fdiv
      // 193: fconst_1
      // 194: fadd
      // 195: fload 0
      // 196: invokestatic java/lang/Math.min (FF)F
      // 199: goto 1b3
      // 19c: fload 0
      // 19d: iload 8
      // 19f: ifeq 1b3
      // 1a2: goto 18d
      // 1a5: checkcast java/lang/MatchException
      // 1a8: invokestatic org/rusherhack/client/GlobalsImpl3.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1ab: athrow
      // 1ac: fload 0
      // 1ad: ldc_w 3.0
      // 1b0: fmul
      // 1b1: fconst_2
      // 1b2: fdiv
      // 1b3: fstore 0
      // 1b4: fload 0
      // 1b5: fconst_0
      // 1b6: fcmpl
      // 1b7: iload 8
      // 1b9: ifne 1dc
      // 1bc: ifne 1d2
      // 1bf: goto 1c9
      // 1c2: checkcast java/lang/MatchException
      // 1c5: invokestatic org/rusherhack/client/GlobalsImpl3.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1c8: athrow
      // 1c9: fconst_0
      // 1ca: freturn
      // 1cb: checkcast java/lang/MatchException
      // 1ce: invokestatic org/rusherhack/client/GlobalsImpl3.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1d1: athrow
      // 1d2: aload 2
      // 1d3: getstatic net/minecraft/class_8103.field_42241 Lnet/minecraft/class_6862;
      // 1d6: checkcast net/minecraft/class_6862
      // 1d9: invokestatic net/minecraft/class_1282.method_48789 (Lnet/minecraft/class_6862;)Z
      // 1dc: iload 8
      // 1de: ifne 225
      // 1e1: ifne 21b
      // 1e4: goto 1ee
      // 1e7: checkcast java/lang/MatchException
      // 1ea: invokestatic org/rusherhack/client/GlobalsImpl3.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1ed: athrow
      // 1ee: fload 0
      // 1ef: aload 2
      // 1f0: aload 3
      // 1f1: dup_x2
      // 1f2: invokestatic net/minecraft/class_1309.method_6096 ()I
      // 1f5: i2f
      // 1f6: aload 3
      // 1f7: getstatic net/minecraft/class_5134.field_23725 Lnet/minecraft/class_6880;
      // 1fa: checkcast net/minecraft/class_6880
      // 1fd: invokestatic net/minecraft/class_1309.method_45325 (Lnet/minecraft/class_6880;)D
      // 200: d2f
      // 201: fstore 20
      // 203: fstore 21
      // 205: astore 22
      // 207: fstore 23
      // 209: checkcast net/minecraft/class_1309
      // 20c: fload 23
      // 20e: aload 22
      // 210: checkcast net/minecraft/class_1282
      // 213: fload 21
      // 215: fload 20
      // 217: invokestatic net/minecraft/class_1280.method_5496 (Lnet/minecraft/class_1309;FLnet/minecraft/class_1282;FF)F
      // 21a: fstore 0
      // 21b: aload 2
      // 21c: getstatic net/minecraft/class_8103.field_42243 Lnet/minecraft/class_6862;
      // 21f: checkcast net/minecraft/class_6862
      // 222: invokestatic net/minecraft/class_1282.method_48789 (Lnet/minecraft/class_6862;)Z
      // 225: iload 8
      // 227: ifne 24b
      // 22a: ifne 30b
      // 22d: goto 237
      // 230: checkcast java/lang/MatchException
      // 233: invokestatic org/rusherhack/client/GlobalsImpl3.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 236: athrow
      // 237: aload 3
      // 238: getstatic net/minecraft/class_1294.field_5907 Lnet/minecraft/class_6880;
      // 23b: checkcast net/minecraft/class_6880
      // 23e: invokestatic net/minecraft/class_1309.method_6059 (Lnet/minecraft/class_6880;)Z
      // 241: goto 24b
      // 244: checkcast java/lang/MatchException
      // 247: invokestatic org/rusherhack/client/GlobalsImpl3.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 24a: athrow
      // 24b: iload 8
      // 24d: ifne 2b1
      // 250: ifeq 2ae
      // 253: goto 25d
      // 256: checkcast java/lang/MatchException
      // 259: invokestatic org/rusherhack/client/GlobalsImpl3.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 25c: athrow
      // 25d: aload 2
      // 25e: getstatic net/minecraft/class_8103.field_42244 Lnet/minecraft/class_6862;
      // 261: checkcast net/minecraft/class_6862
      // 264: invokestatic net/minecraft/class_1282.method_48789 (Lnet/minecraft/class_6862;)Z
      // 267: iload 8
      // 269: ifne 2b1
      // 26c: goto 276
      // 26f: checkcast java/lang/MatchException
      // 272: invokestatic org/rusherhack/client/GlobalsImpl3.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 275: athrow
      // 276: ifne 2ae
      // 279: goto 283
      // 27c: checkcast java/lang/MatchException
      // 27f: invokestatic org/rusherhack/client/GlobalsImpl3.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 282: athrow
      // 283: fload 0
      // 284: bipush 25
      // 286: bipush 1
      // 287: dup
      // 288: pop2
      // 289: aload 3
      // 28a: getstatic net/minecraft/class_1294.field_5907 Lnet/minecraft/class_6880;
      // 28d: checkcast net/minecraft/class_6880
      // 290: invokestatic net/minecraft/class_1309.method_6112 (Lnet/minecraft/class_6880;)Lnet/minecraft/class_1293;
      // 293: invokestatic net/minecraft/class_1293.method_5578 ()I
      // 296: bipush 2
      // 297: bipush 3
      // 298: ixor
      // 299: dup
      // 29a: dup
      // 29b: pop2
      // 29c: iadd
      // 29d: bipush 5
      // 29e: bipush 1
      // 29f: dup
      // 2a0: pop2
      // 2a1: imul
      // 2a2: isub
      // 2a3: i2f
      // 2a4: fmul
      // 2a5: ldc_w 25.0
      // 2a8: fdiv
      // 2a9: fconst_0
      // 2aa: invokestatic java/lang/Math.max (FF)F
      // 2ad: fstore 0
      // 2ae: fload 0
      // 2af: fconst_0
      // 2b0: fcmpg
      // 2b1: iload 8
      // 2b3: ifne 2d6
      // 2b6: ifgt 2cc
      // 2b9: goto 2c3
      // 2bc: checkcast java/lang/MatchException
      // 2bf: invokestatic org/rusherhack/client/GlobalsImpl3.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 2c2: athrow
      // 2c3: fconst_0
      // 2c4: freturn
      // 2c5: checkcast java/lang/MatchException
      // 2c8: invokestatic org/rusherhack/client/GlobalsImpl3.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 2cb: athrow
      // 2cc: aload 2
      // 2cd: getstatic net/minecraft/class_8103.field_42245 Lnet/minecraft/class_6862;
      // 2d0: checkcast net/minecraft/class_6862
      // 2d3: invokestatic net/minecraft/class_1282.method_48789 (Lnet/minecraft/class_6862;)Z
      // 2d6: ifne 30b
      // 2d9: aload 3
      // 2da: aload 2
      // 2db: astore 24
      // 2dd: checkcast net/minecraft/class_1309
      // 2e0: aload 24
      // 2e2: checkcast net/minecraft/class_1282
      // 2e5: invokestatic org/rusherhack/client/GlobalsImpl14.F (Lnet/minecraft/class_1309;Lnet/minecraft/class_1282;)F
      // 2e8: dup
      // 2e9: fstore 2
      // 2ea: fconst_0
      // 2eb: iload 8
      // 2ed: ifne 30d
      // 2f0: fcmpl
      // 2f1: ifle 30b
      // 2f4: goto 2fe
      // 2f7: checkcast java/lang/MatchException
      // 2fa: invokestatic org/rusherhack/client/GlobalsImpl3.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 2fd: athrow
      // 2fe: fload 0
      // 2ff: fload 2
      // 300: invokestatic net/minecraft/class_1280.method_5497 (FF)F
      // 303: freturn
      // 304: checkcast java/lang/MatchException
      // 307: invokestatic org/rusherhack/client/GlobalsImpl3.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 30a: athrow
      // 30b: fload 0
      // 30c: fconst_0
      // 30d: invokestatic java/lang/Math.max (FF)F
      // 310: freturn
   }

   public static double[] ListItemContent$6(class_238 var0) {
      int var32;
      class_238 var11 = var0;
      GlobalsImpl11.Վ();
      class_238 var30;
      double var4 = 1.0 / (((var30 = class_238.method_989(-var11.field_1323, -var11.field_1322, -var11.field_1321)).field_1320 - var30.field_1323) * 2.0 + 1.0);
      class_238 var3 = var11;
      Object var6 = 1.0 / ((var30.field_1325 - var30.field_1322) * 2.0 + 1.0);
      double var8 = 1.0 / ((var30.field_1324 - var30.field_1321) * 2.0 + 1.0);
      double var39;
      var32 = (var39 = var4 - 0.0) == 0.0 ? 0 : (var39 < 0.0 ? -1 : 1);
      label71:
      if (var3 == false) {
         if (var32 >= 0) {
            double var40;
            var32 = (var40 = var6 - 0.0) == 0.0 ? 0 : (var40 < 0.0 ? -1 : 1);
            if (var3 != false) {
               break label71;
            }

            label78:
            if (var32 >= 0) {
               double var41;
               class_238 var33 = (var41 = var8 - 0.0) == 0.0 ? 0 : (var41 < 0.0 ? -1 : 1);
               if (var3 == false) {
                  if (var33 < 0) {
                     break label78;
                  }

                  var33 = var30;
                  class_238.hashCode();
               }

               class_238 var10 = var33;
               double[] var28;
               double[] var35 = var28 = (double[])Int2ObjectMap.get((int)var10);
               if (var3 == false) {
                  if (var35 == null) {
                     double var12 = (1.0 - Math.floor(1.0 / var4) * var4) / 2.0;
                     double var14 = (1.0 - Math.floor(1.0 / var8) * var8) / 2.0;
                     DoubleArrayList var29 = new DoubleArrayList();
                     double var16;
                     DoubleArrayList var36 = var16 = 0.0;

                     while (var36 <= 1.0) {
                        double var18 = class_3532.method_16436(var16, var30.field_1323, var30.field_1320) + var12;
                        Object var20;
                        var36 = (DoubleArrayList)(var20 = 0.0);

                        double var10003;
                        label60:
                        while (true) {
                           if (!(var36 <= 1.0)) {
                              var36 = var16 + var4;
                              var10003 = var16 + var4;
                              break;
                           }

                           double var22 = class_3532.method_16436((double)var20, var30.field_1322, var30.field_1325);
                           var36 = 0.0;
                           var10003 = 0.0;
                           if (var3 != false) {
                              break;
                           }

                           double var24 = 0.0;

                           while (var36 <= 1.0) {
                              double var26 = class_3532.method_16436(var24, var30.field_1321, var30.field_1324) + var14;
                              var36 = var29;
                              DoubleList.add(var18);
                              DoubleList.add(var22);
                              DoubleList.add(var26);
                              var24 += var8;
                              if (var3 != false) {
                                 continue label60;
                              }
                           }

                           var36 = (DoubleArrayList)(var20 += var6);
                        }

                        var16 = var10003;
                     }

                     double[] var31 = DoubleList.toDoubleArray();
                     Int2ObjectMap.put((int)var10, var31);
                     return var31;
                  }

                  var35 = var28;
               }

               return var35;
            }
         }

         var32 = 0;
         boolean var37 = true;
      }

      double[] var34 = new double[var32];
      boolean var38 = true;
      return var34;
   }

   public static float ÿ(class_2338 var0, class_1309 var1, boolean var2, int var3) {
      int var17 = var3;
      class_2338 var18 = var0;
      double var10 = 1.0;
      class_243 var19 = class_243.method_26410(var18, var10);
      int var12 = var17;
      boolean var13 = var2;
      class_1309 var14 = var1;
      class_1282 var15 = à;
      float var16 = 6.0F;
      return Ս(var19, var16, var15, var14, var13, var12);
   }

   public static void C_0584(class_2338 var0, class_2680 var1) {
      int var4 = GlobalsImpl11.Ĳ();
      class_2680 var5 = var1;
      if (var4 != 0) {
         if (var5 == null) {
            Long2ObjectMap.remove(class_2338.method_10063());
            return;
         }

         Long2ObjectMap.put(class_2338.method_10063(), var5);
      }
   }

   private static MatchException a(MatchException var0) {
      return var0;
   }
}
