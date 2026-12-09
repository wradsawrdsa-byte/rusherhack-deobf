package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_1304;
import net.minecraft.class_151;
import net.minecraft.class_1799;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_3532;
import net.minecraft.class_746;
import org.rusherhack.client.B;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.client.input.EventInputTick;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.utils.ChatUtils;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.api.utils.objects.PlayerInput$Builder;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;

public final class Module_940F2C extends ToggleableModule {
   private final NumberSetting<Float> Ӓ;
   private final BooleanSetting Rusherhack$123;
   private final BooleanSetting a;
   private final EnumSetting<C_01F9> М;
   private final BooleanSetting Ŗ;
   public static Module_940F2C BindSetting$2;
   private final BooleanSetting FeatureManagerImpl;
   private static final Map f = new HashMap(13);

   @Subscribe
   private void П(EventInputTick var1) {
      Setting[] var4 = Ű.Ã();
      Module_940F2C var5 = this;
      EnumSetting var10001 = Rusherhack$44();
      if (var4 != null) {
         if (var10001 == false) {
            return;
         }

         var10001 = var5.М;
         C_01F9 var10002 = (C_01F9)Setting.getValue();
         C_01F9.equals(C_01F9.NORMAL);
      }

      if (var10001 != false) {
         EventInputTick.getInput();
         int var10005 = 3 & 5;
         PlayerInput$Builder.forward(true & true);
      }
   }

   @Subscribe
   private void CommandImpl9(EventUpdate var1) {
      Setting[] var4 = Ű.Ã();
      Module_940F2C var8 = this;
      C_01F9 var10001 = (C_01F9)Setting.getValue();
      int var10002 = C_01F9.equals(C_01F9.BARITONE);
      if (var4 != null) {
         if (var10002 == 0) {
            return;
         }

         var10002 = (int)var8;
         Rusherhack$44();
      }

      if (var4 != null) {
         if (var10002 == 0) {
            return;
         }

         boolean var10005 = true;
         var10002 = Globals.mc.field_1724.field_6012 % 20;
      }

      if (var4 != null) {
         if (var10002 != 0) {
            return;
         }

         var10002 = 45;
         boolean var10004 = true;
         var10002 = (int)Globals.mc.field_1724;
         int var10003 = Math.round(class_746.method_36454() / 45.0F);
         boolean var10006 = true;
         var10003 *= 45;
      }

      class_243 var6 = B.Ƀ((float)var10002, 10.0F);
      class_746.method_73189();
      class_243 var5 = class_243.method_1031(0.0, 0.2, 0.0);
      new class_2338(class_3532.method_15357(var5.field_1352), class_3532.method_15357(var5.field_1351), class_3532.method_15357(var5.field_1350));
      int var11 = (int)var6.field_1352;
      int var12 = 3 ^ 3;
      boolean var10008 = true;
      class_2338 var7 = class_2338.method_10069(var11, var12, (int)var6.field_1350);
      IRusherhack2.χ(var7);
   }

   public Module_940F2C() {
      Ű.Ã();
      super(org.rusherhack.client.RusherhackImpl15.CommandImpl4("thArb|Yv"), RenderContext.$("K0~*g$~,i$f)se}$f.y"), ModuleCategory.MOVEMENT);
      this.М = new EnumSetting<>(org.rusherhack.client.RusherhackImpl15.CommandImpl4("xrQx"), C_01F9.NORMAL);
      String var10009 = RenderContext.$("\nd)s\u0000f<~7k");
      int var10010 = 3 ^ 3;
      boolean var10012 = true;
      this.Ŗ = new BooleanSetting(var10009, Boolean.valueOf((var10010 != 0)));
      String var10008 = org.rusherhack.client.RusherhackImpl15.CommandImpl4("e|@nPJ]tYxp|At[z");
      int var10011 = 2 ^ 3;
      this.a = new BooleanSetting(var10008, true ^ true);
      String var10007 = RenderContext.$("\u0015k0y E+F$m");
      int var21 = 3 ^ 3;
      boolean var23 = true;
      this.Rusherhack$123 = new BooleanSetting(var10007, Boolean.valueOf((var21 != 0)));
      this.Ӓ = new NumberSetting<>(org.rusherhack.client.RusherhackImpl15.CommandImpl4("YPqTd"), 2.0F, 0.0F, 5.0F);
      String var10005 = RenderContext.$("N h0m");
      int var10006 = 5 >> 3;
      boolean var22 = true;
      BooleanSetting var10003 = new BooleanSetting(var10005, Boolean.valueOf((var10006 != 0)));
      var10006 = 3 & 5;
      var10003.FeatureManagerImpl = BooleanSetting.setHidden(true & true);
      BindSetting$2 = this;
      Module_940F2C var3 = this;
      if (var3 != null) {
         if (org.rusherhack.client.RusherhackImpl49.Ƴ) {
            int var10004 = 3 & 5;
            Setting[] var10002 = new Setting[3 & 5];
            int var6 = 1;
            var6 = 3 & 4;
            boolean var15 = true;
            var10002[var6] = this.М;
            Module.registerSettings(var10002);
         }

         int var8 = 2 ^ 3;
         Setting[] var4 = new Setting[2 ^ 3];
         int var9 = 1;
         var9 = 3 & 4;
         boolean var16 = true;
         var4[var9] = this.Ӓ;
         Setting.addSubSettings(var4);
         boolean var11 = true;
         Setting[] var5 = new Setting[4];
         boolean var12 = true;
         int var13 = 3 >> 2;
         boolean var17 = true;
         var5[var13] = this.Ŗ;
         int var18 = 5 >> 2;
         var5[5 >> 2] = this.a;
         boolean var19 = true;
         var5[2] = this.Rusherhack$123;
         boolean var20 = true;
         var5[3] = this.FeatureManagerImpl;
         Module.registerSettings(var5);
      }
   }

   public boolean Rusherhack$44() {
      Setting[] var3 = Ű.Ã();
      Module_940F2C var4 = this;
      int var10001 = ToggleableModule.isToggled();
      if (var3 != null) {
         if (var10001 != 0) {
            label106:
            if (Globals.mc.field_1724 != null) {
               Object var10002 = Ϻ();
               if (var3 != null) {
                  if (var10002 != 0) {
                     break label106;
                  }

                  var10002 = var4.М;
                  C_01F9 var6 = (C_01F9)Setting.getValue();
                  C_01F9.equals(C_01F9.NORMAL);
               }

               label114: {
                  label115: {
                     if (var3 != null) {
                        if (var10002 == 0) {
                           break label115;
                        }

                        var10002 = RusherhackImpl44.C_02C1;
                        IRusherhack2.ListHudElementImpl5();
                     }

                     if (var3 == null) {
                        break label114;
                     }

                     if (var10002 != 0) {
                        var10002 = var4.FeatureManagerImpl;
                        Boolean var7 = (Boolean)Setting.getValue();
                        Boolean.booleanValue();
                        break label114;
                     }
                  }

                  BooleanSetting var10005;
                  class_1799 var5 = class_746.method_6118(class_1304.field_6174);
                  Boolean var9 = (Boolean)Setting.getValue();
                  var10005 = Boolean.booleanValue();
                  label86:
                  if (var3 != null) {
                     if (var10005 != false) {
                        var10005 = ItemUtils.isGlideable(var5);
                        if (var3 == null) {
                           break label86;
                        }

                        if (var10005 != false) {
                           int var10 = 5 >> 3;
                           boolean var10007 = true;
                           return (var10 != 0);
                        }
                     }

                     var10005 = var4.a;
                     Boolean var10006 = (Boolean)Setting.getValue();
                     Boolean.booleanValue();
                  }

                  if (var3 != null) {
                     if (var10005 != false) {
                        AutoEat var14 = AutoEat.č;
                        int var11 = AutoEat.Փ();
                        if (var3 == null) {
                           return (boolean)var14;
                        }

                        if (var11) {
                           var11 = 3 ^ 3;
                           boolean var10008 = true;
                           return (var11 != 0);
                        }
                     }

                     var10005 = true;
                     boolean var13 = true;
                  }

                  return (boolean)var10005;
               }

               if (var3 != null) {
                  if (var10002 != 0) {
                     ChatUtils.print("baritone active " + RusherhackImpl13.C_04A8());
                  }

                  var10002 = false;
                  boolean var10004 = true;
               }

               return (boolean)var10002;
            }

            boolean var8 = true;
            return false;
         }

         var10001 = 3 & 4;
         boolean var10003 = true;
      }

      return (var10001 != 0);
   }

   private boolean Ϻ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: Invalid argument: OBJECT
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ConstExprent.getZeroConstant(ConstExprent.java:614)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:391)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:256)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:147)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:47)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:327)
      //
      // Bytecode:
      // 00: invokestatic org/rusherhack/client/impl/Ű.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 03: astore 3
      // 04: aload 0
      // 05: checkcast org/rusherhack/client/impl/Module_940F2C
      // 08: getfield org/rusherhack/client/impl/Module_940F2C.Rusherhack$123 Lorg/rusherhack/core/setting/BooleanSetting;
      // 0b: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0e: checkcast java/lang/Boolean
      // 11: invokestatic java/lang/Boolean.booleanValue ()Z
      // 14: aload 3
      // 15: ifnull 72
      // 18: ifeq 6e
      // 1b: goto 25
      // 1e: checkcast net/minecraft/class_151
      // 21: invokestatic org/rusherhack/client/impl/Module_940F2C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 24: athrow
      // 25: invokestatic java/lang/System.currentTimeMillis ()J
      // 28: getstatic org/rusherhack/client/impl/C_023F.ѣ Lorg/rusherhack/client/impl/C_023F;
      // 2b: invokestatic org/rusherhack/client/impl/C_023F.getLastUpdate ()J
      // 2e: lsub
      // 2f: l2f
      // 30: aload 0
      // 31: checkcast org/rusherhack/client/impl/Module_940F2C
      // 34: getfield org/rusherhack/client/impl/Module_940F2C.Ӓ Lorg/rusherhack/core/setting/NumberSetting;
      // 37: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 3a: checkcast java/lang/Float
      // 3d: invokestatic java/lang/Float.floatValue ()F
      // 40: ldc_w 1000.0
      // 43: fmul
      // 44: fcmpl
      // 45: aload 3
      // 46: ifnull 72
      // 49: goto 53
      // 4c: checkcast net/minecraft/class_151
      // 4f: invokestatic org/rusherhack/client/impl/Module_940F2C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 52: athrow
      // 53: ifle 6e
      // 56: goto 60
      // 59: checkcast net/minecraft/class_151
      // 5c: invokestatic org/rusherhack/client/impl/Module_940F2C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5f: athrow
      // 60: bipush 4
      // 61: bipush 5
      // 62: ixor
      // 63: dup
      // 64: dup
      // 65: pop2
      // 66: ireturn
      // 67: checkcast net/minecraft/class_151
      // 6a: invokestatic org/rusherhack/client/impl/Module_940F2C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6d: athrow
      // 6e: bipush 0
      // 6f: bipush 1
      // 70: dup
      // 71: pop2
      // 72: ireturn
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
