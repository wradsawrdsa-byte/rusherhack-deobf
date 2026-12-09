package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_1796;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1934;
import net.minecraft.class_2561;
import net.minecraft.class_636;
import net.minecraft.class_746;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.internal.EventBaritoneControl;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.system.IFieldRegistry$Accessor;
import org.rusherhack.client.api.system.IRotationManager;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;

public final class Module_03EAC8 extends ToggleableModule {
   private final BooleanSetting ď;
   private final BooleanSetting ґ;
   private final BooleanSetting Ҳ;
   private class_1297 Module_9F780A;
   private final BooleanSetting İ;
   private final EnumSetting<C_04EF> ƕ;
   private final BooleanSetting C_0401;
   private final BooleanSetting C_0109;
   private final Timer Module_C1821F;
   private final NumberSetting<Integer> Module_BFD738;
   private final NumberSetting<Float> њ;
   private final EnumSetting<C_045F> Œ;
   private final NumberSetting<Float> ModuleCommand$6 = new NumberSetting<>(RusherhackImpl31.p("\u0010/#)*"), 3.0F, 0.0F, 6.0F);
   public static Module_03EAC8 RusherhackImpl21;
   private final BooleanSetting Module_6E2431;
   public final BooleanSetting Rusherhack$128;
   private final C_0207 C_04A7;
   private final EnumSetting<Э> Ѝ;
   private final NumberSetting<Float> Rusherhack$33;
   private final BooleanSetting Module_D75BB4;
   private final BooleanSetting CommandImpl6;
   private static final Map e = new HashMap(13);

   public Module_03EAC8() {
      super(RusherhackImpl31.p("\u000b78#"), ElementBase.$("\u0004a1{(u1}&u)x<4$`1u&\u007feq+`,`,q64+q$f'm"), ModuleCategory.COMBAT);
      String var10005 = ElementBase.$("\r}1P x$m");
      int var10008 = 5 >> 2;
      this.İ = new BooleanSetting(var10005, Boolean.valueOf((5 >> 2 != 0)));
      this.Ѝ = new EnumSetting<>(RusherhackImpl31.p("\u0007-.'"), Э.MULTIPLIER);
      new NumberSetting<>(ElementBase.$("\ba)`,d)} f"), 1.0F, 0.0F, 1.0F);
      NumberSetting.incremental(0.1).њ = NumberSetting.setVisibility(() -> {
         Э var10001 = (Э)Setting.getValue();
         return Э.equals(Э.MULTIPLIER);
      });
      String var10004 = RusherhackImpl31.p("\u0016#!!1");
      int var10007 = 3 >> 1;
      Integer var10 = 3 >> 1;
      int var10006 = 3 ^ 3;
      boolean var13 = true;
      Integer var12 = var10006;
      boolean var10009 = true;
      (new NumberSetting<Integer>(var10004, var10, var12, 20)).Module_BFD738 = NumberSetting.setVisibility(() -> {
         Э var10001 = (Э)Setting.getValue();
         return Э.equals(Э.TICK);
      });
      Object var11 = null;
      String var10021 = ElementBase.$("\u0011D\u00164\u0016m+w");
      String var10022 = RusherhackImpl31.p("\u00113,)b+6>#))j1:'/&j5#6\"b9'84/0j6:1");
      int var10023 = 5 >> 3;
      int var10025 = 1;
      this.Module_6E2431 = new BooleanSetting(var10021, var10022, Boolean.valueOf((var10023 != 0)));
      var10021 = ElementBase.$("U0`*V){&\u007f");
      var10022 = RusherhackImpl31.p("\u000b7>-'#>+)#&.3b(.%!!b=+>*j;%78b9*#'&&");
      var10025 = 3 & 5;
      this.C_0401 = new BooleanSetting(var10021, var10022, true & true);
      String var10020 = ElementBase.$("\u000eq d\u0016d7}+`");
      var10021 = RusherhackImpl31.p("\u00128'<'$69b>*/b-#''j$8-'b)#$!/.&+$%j;%78b928+$6");
      int var10024 = 4 ^ 5;
      this.ď = new BooleanSetting(var10020, var10021, true ^ true);
      String var10019 = ElementBase.$("C u5{+W-q&\u007f");
      var10020 = RusherhackImpl31.p("\u0005,&;j#>6+!!b=*#./b\"-&&#,-b+b='+2%,");
      int var63 = 2 & 5;
      boolean var66 = true;
      this.ґ = new BooleanSetting(var10019, var10020, Boolean.valueOf((var63 != 0)));
      String var10018 = ElementBase.$("\u0017{1u1q");
      int var64 = 4 ^ 5;
      this.Ҳ = new BooleanSetting(var10018, true ^ true);
      (new NumberSetting<Float>(RusherhackImpl31.p("\u0011:'/&"), 180.0F, 20.0F, 180.0F)).Rusherhack$33 = NumberSetting.incremental(1.0);
      this.ƕ = new EnumSetting<>(ElementBase.$("\u0011}(}+s"), RusherhackImpl31.p("\u001e+'+$%j//6\"-.b?1/&j$%0j#>6+!!+$%"), C_04EF.VANILLA);
      String var10016 = ElementBase.$("U7y*f\u0016`$z!g");
      int var10017 = 3 >> 2;
      boolean var59 = true;
      this.Rusherhack$128 = new BooleanSetting(var10016, Boolean.valueOf((var10017 != 0)));
      C_0122 var10013 = new C_0122(this);
      int var10015 = 1;
      C_0207 var10014 = C_0207.Є(true ^ true, (3 >> 2 != 0));
      var10017 = 2 ^ 3;
      var10014.C_04A7 = C_0207.ŕ(true ^ true);
      var10013.Œ = new EnumSetting<>(RusherhackImpl31.p("\u001a0#-8+>;"), C_045F.ANGLE);
      String var37 = ElementBase.$("\u0015u0g C-})q\u0000u1}+s");
      int var58 = 4 ^ 5;
      this.C_0109 = new BooleanSetting(var37, true ^ true);
      String var25 = RusherhackImpl31.p("\u000e+9#(./\r$\u0006/#>*");
      var10017 = 3 >> 1;
      this.Module_D75BB4 = new BooleanSetting(var25, Boolean.valueOf((3 >> 1 != 0)));
      String var20 = ElementBase.$("D$a6q\u0007u7}1{+q");
      int var26 = 3 ^ 3;
      boolean var43 = true;
      this.CommandImpl6 = new BooleanSetting(var20, Boolean.valueOf((var26 != 0)));
      this.Module_C1821F = new Timer();
      Module_03EAC8 var8 = this;
      this.Module_9F780A = var8;
      RusherhackImpl21 = this;
      org.rusherhack.client.RusherhackImpl49.Ɣ();
      String var14 = RusherhackImpl31.p(">#8%/6");
      IFieldRegistry$Accessor var9 = this::ResizeableWindowImpl3;
      FieldRegistryImpl.registerField(this, var14, var9);
      org.rusherhack.client.impl.Module_9862F5.ƒ();
      int var10012 = 1;
      Setting[] var10010 = new Setting[4];
      var10012 = true;
      var10012 = 2 & 5;
      boolean var27 = true;
      var10010[var10012] = this.Ѝ;
      int var28 = 4 ^ 5;
      var10010[4 ^ 5] = this.њ;
      boolean var29 = true;
      var10010[2] = this.Module_BFD738;
      boolean var30 = true;
      var10010[3] = this.Module_6E2431;
      Setting.addSubSettings(var10010);
      boolean var21 = true;
      Setting[] var10011 = new Setting[2];
      boolean var22 = true;
      int var23 = 5 >> 3;
      var10015 = true;
      var10011[var23] = this.Rusherhack$33;
      var10015 = 3 & 5;
      var10011[3 & 5] = this.ƕ;
      Setting.addSubSettings(var10011);
      C_0207 var15 = this.C_04A7;
      boolean var31 = true;
      Setting[] var18 = new Setting[2];
      boolean var32 = true;
      int var33 = 3 >> 2;
      boolean var44 = true;
      var18[var33] = this.Rusherhack$128;
      int var45 = 5 >> 2;
      var18[5 >> 2] = this.Œ;
      Setting.addSubSettings(var18);
      C_0207 var3 = var15;
      boolean var34 = true;
      IFeature var19 = new Setting[9];
      boolean var35 = true;
      int var36 = 5 >> 3;
      boolean var46 = true;
      ((Object[])var19)[var36] = this.ModuleCommand$6;
      int var47 = 2 ^ 3;
      ((Object[])var19)[2 ^ 3] = this.İ;
      boolean var48 = true;
      ((Object[])var19)[2] = this.C_0401;
      boolean var49 = true;
      ((Object[])var19)[3] = this.ď;
      boolean var50 = true;
      ((Object[])var19)[4] = this.ґ;
      boolean var51 = true;
      ((Object[])var19)[5] = this.Ҳ;
      boolean var52 = true;
      ((Object[])var19)[6] = this.C_04A7;
      boolean var53 = true;
      ((Object[])var19)[7] = this.C_0109;
      boolean var54 = true;
      ((Object[])var19)[8] = this.Module_D75BB4;
      if (var3 == null) {
         Module.registerSettings((Setting<?>[])var19);
         if (!org.rusherhack.client.RusherhackImpl49.Ƴ) {
            return;
         }

         var19 = this;
         var10015 = 3 >> 1;
         Setting[] var24 = new Setting[3 >> 1];
         int var41 = 1;
         var41 = 2 & 5;
         boolean var57 = true;
         var24[var41] = this.CommandImpl6;
      }

      Module.registerSettings((Setting<?>[])var19);
   }

   public class_1297 ResizeableWindowImpl3() {
      int[] var3 = org.rusherhack.client.impl.Module_9862F5.ƒ();
      return var3 == null && !ToggleableModule.isToggled() ? null : this.Module_9F780A;
   }

   @Subscribe(stage = Stage.POST, priority = -100)
   private void Ѳ(EventPlayerUpdate var1) {
      int[] var4 = org.rusherhack.client.impl.Module_9862F5.ƒ();
      Module_03EAC8 var10 = this;
      if (var4 != null || var10.Module_9F780A != null) {
         Object var10001 = Ƣ();
         if (var4 == null) {
            label80: {
               if (var10001 != 0) {
                  var10001 = var10.ƕ;
                  Object var10002 = Setting.getValue();
                  if (var4 != null) {
                     break label80;
                  }

                  if (var10002 == C_04EF.SEQUENTIAL) {
                     C_0407(var10.Module_9F780A);
                  }
               }

               var10001 = var10.C_0401;
               Setting.getValue();
            }

            Boolean.booleanValue();
         }

         if (var4 == null) {
            if (var10001 == 0) {
               return;
            }

            var10001 = Globals.mc.field_1724;
            class_746.method_6079();
            class_1799.method_31574(class_1802.field_8255);
         }

         if (var4 == null) {
            if (var10001 == 0) {
               return;
            }

            var10001 = Globals.mc.field_1724;
            class_746.method_6115();
         }

         label87: {
            if (var4 == null) {
               if (var10001 != 0) {
                  return;
               }

               if (var4 != null) {
                  break label87;
               }

               var10001 = Globals.mc.field_1724;
               class_746.method_7357();
               class_1796.method_7904(class_746.method_6079());
            }

            if (var10001 != 0) {
               return;
            }
         }

         class_1268 var9 = class_1268.field_5810;
         class_636.method_2919(Globals.mc.field_1724, var9);
      }
   }

   @Subscribe(priority = -1)
   private void ґ(EventUpdate var1) {
      int[] var4;
      label163: {
         class_746 var10002;
         var4 = org.rusherhack.client.impl.Module_9862F5.ƒ();
         var14 = this;
         Boolean var10001 = (Boolean)Setting.getValue();
         var10002 = Boolean.booleanValue();
         label158:
         if (var4 == null) {
            if (var10002 != false) {
               var10002 = Globals.mc.field_1724;
               double var21;
               int var10003 = (var21 = class_746.method_6032() - 0.0) == 0.0 ? 0 : (var21 < 0.0 ? -1 : 1);
               if (var4 != null) {
                  break label158;
               }

               if (var10003 <= 0) {
                  ToggleableModule.toggle();
                  return;
               }
            }

            if (var4 != null) {
               break label163;
            }

            var10002 = Globals.mc.field_1724;
            class_746.method_7325();
         }

         if (var10002 != false) {
            return;
         }
      }

      if (var4 != null || class_636.method_2920() != class_1934.field_9219) {
         Object var10005;
         class_1799 var12 = class_746.method_6047();
         Boolean var10004 = (Boolean)Setting.getValue();
         var10005 = Boolean.booleanValue();
         label141:
         if (var4 == null) {
            label138:
            if (var10005 != false) {
               var10005 = ItemUtils.isMeleeWeapon(var12);
               if (var4 == null) {
                  if (var10005 != false) {
                     break label138;
                  }

                  var10005 = false;
               }

               boolean var10007 = true;
               break label141;
            }

            var10005 = true;
            boolean var15 = true;
         }

         Object var5;
         AutoEat var16;
         var5 = var10005;
         Boolean var10006 = (Boolean)Setting.getValue();
         var16 = Boolean.booleanValue();
         label130:
         if (var4 == null) {
            label127:
            if (var16 != false) {
               var16 = AutoEat.č;
               boolean var10008 = AutoEat.Փ();
               if (var4 == null) {
                  if (!var10008) {
                     break label127;
                  }

                  var10008 = false;
               }

               boolean var10010 = true;
               break label130;
            }

            var16 = true;
            boolean var10009 = true;
         }

         AutoEat var13 = var16;
         var16 = (AutoEat)var5;
         if (var4 == null) {
            if (var5 == false) {
               return;
            }

            var16 = var13;
         }

         if (var16 != false) {
            class_1297 var10 = Module_20654F();
            var14.Module_9F780A = var10;
            if (var4 == null) {
               if (var14.Module_9F780A == null) {
                  return;
               }

               Setting.getValue();
            }

            IFeature var19;
            label168: {
               Object var20;
               label169: {
                  var19 = Boolean.booleanValue();
                  if (var4 == null) {
                     if (var19 != false) {
                        RusherHackAPI.getRotationManager();
                        Float var10012 = (Float)Setting.getValue();
                        float var11 = Float.floatValue();
                        IRotationManager.updateRotation((class_1297)var10012, var11);
                     }

                     var19 = var14;
                     var20 = var4;
                     if (var4 != null) {
                        break label169;
                     }

                     Ƣ();
                  }

                  if (var19 == false) {
                     return;
                  }

                  var19 = var14;
                  if (var4 != null) {
                     break label168;
                  }

                  var19 = var14.ƕ;
                  var20 = Setting.getValue();
               }

               if (var20 != C_04EF.VANILLA) {
                  return;
               }
            }

            C_0407(((Module_03EAC8)var19).Module_9F780A);
         }
      }
   }

   @Override
   public String getMetadata() {
      int[] var3 = org.rusherhack.client.impl.Module_9862F5.ƒ();
      if (this.Module_9F780A != null) {
         class_1297.method_5477();
         return class_2561.getString();
      } else {
         return "";
      }
   }

   private boolean Ƣ() {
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
      // 000: invokestatic org/rusherhack/client/impl/Module_9862F5.ƒ ()[I
      // 003: astore 3
      // 004: aload 0
      // 005: astore 5
      // 007: getstatic org/rusherhack/client/impl/Е.C_0455 Lorg/rusherhack/client/impl/Е;
      // 00a: invokestatic org/rusherhack/client/impl/Е.Ԅ ()Z
      // 00d: aload 3
      // 00e: ifnonnull 03d
      // 011: ifeq 02c
      // 014: goto 01e
      // 017: checkcast net/minecraft/class_151
      // 01a: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 01d: athrow
      // 01e: bipush 5
      // 01f: bipush 3
      // 020: ishr
      // 021: bipush 1
      // 022: dup
      // 023: pop2
      // 024: ireturn
      // 025: checkcast net/minecraft/class_151
      // 028: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 02b: athrow
      // 02c: aload 5
      // 02e: checkcast org/rusherhack/client/impl/Module_03EAC8
      // 031: getfield org/rusherhack/client/impl/Module_03EAC8.İ Lorg/rusherhack/core/setting/BooleanSetting;
      // 034: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 037: checkcast java/lang/Boolean
      // 03a: invokestatic java/lang/Boolean.booleanValue ()Z
      // 03d: aload 3
      // 03e: ifnonnull 06b
      // 041: ifne 05c
      // 044: goto 04e
      // 047: checkcast net/minecraft/class_151
      // 04a: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 04d: athrow
      // 04e: bipush 3
      // 04f: bipush 1
      // 050: ishr
      // 051: dup
      // 052: dup
      // 053: pop2
      // 054: ireturn
      // 055: checkcast net/minecraft/class_151
      // 058: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 05b: athrow
      // 05c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 05f: checkcast net/minecraft/class_310
      // 062: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 065: checkcast org/rusherhack/client/api/accessors/entity/IMixinLivingEntity
      // 068: invokestatic org/rusherhack/client/api/accessors/entity/IMixinLivingEntity.getAttackStrengthTicker ()I
      // 06b: istore 4
      // 06d: aload 5
      // 06f: checkcast org/rusherhack/client/impl/Module_03EAC8
      // 072: getfield org/rusherhack/client/impl/Module_03EAC8.Module_6E2431 Lorg/rusherhack/core/setting/BooleanSetting;
      // 075: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 078: checkcast java/lang/Boolean
      // 07b: invokestatic java/lang/Boolean.booleanValue ()Z
      // 07e: ifeq 094
      // 081: getstatic org/rusherhack/client/impl/C_023F.ѣ Lorg/rusherhack/client/impl/C_023F;
      // 084: invokestatic org/rusherhack/client/api/system/IServerState.getTPS ()F
      // 087: ldc 20.0
      // 089: fdiv
      // 08a: goto 095
      // 08d: checkcast net/minecraft/class_151
      // 090: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 093: athrow
      // 094: fconst_1
      // 095: fstore 0
      // 096: aload 5
      // 098: checkcast org/rusherhack/client/impl/Module_03EAC8
      // 09b: getfield org/rusherhack/client/impl/Module_03EAC8.Ѝ Lorg/rusherhack/core/setting/EnumSetting;
      // 09e: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0a1: checkcast org/rusherhack/client/impl/Э
      // 0a4: getstatic org/rusherhack/client/impl/Э.TICK Lorg/rusherhack/client/impl/Э;
      // 0a7: invokestatic org/rusherhack/client/impl/Э.equals (Ljava/lang/Object;)Z
      // 0aa: aload 3
      // 0ab: ifnonnull 129
      // 0ae: ifeq 101
      // 0b1: goto 0bb
      // 0b4: checkcast net/minecraft/class_151
      // 0b7: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ba: athrow
      // 0bb: iload 4
      // 0bd: i2f
      // 0be: aload 5
      // 0c0: checkcast org/rusherhack/client/impl/Module_03EAC8
      // 0c3: getfield org/rusherhack/client/impl/Module_03EAC8.Module_BFD738 Lorg/rusherhack/core/setting/NumberSetting;
      // 0c6: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0c9: checkcast java/lang/Integer
      // 0cc: invokestatic java/lang/Integer.intValue ()I
      // 0cf: i2f
      // 0d0: fload 0
      // 0d1: fmul
      // 0d2: fcmpl
      // 0d3: aload 3
      // 0d4: ifnonnull 100
      // 0d7: goto 0e1
      // 0da: checkcast net/minecraft/class_151
      // 0dd: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e0: athrow
      // 0e1: iflt 0fc
      // 0e4: goto 0ee
      // 0e7: checkcast net/minecraft/class_151
      // 0ea: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ed: athrow
      // 0ee: bipush 4
      // 0ef: bipush 5
      // 0f0: ixor
      // 0f1: dup
      // 0f2: dup
      // 0f3: pop2
      // 0f4: ireturn
      // 0f5: checkcast net/minecraft/class_151
      // 0f8: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0fb: athrow
      // 0fc: bipush 0
      // 0fd: bipush 1
      // 0fe: dup
      // 0ff: pop2
      // 100: ireturn
      // 101: fconst_0
      // 102: iload 4
      // 104: i2f
      // 105: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 108: checkcast net/minecraft/class_310
      // 10b: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 10e: invokestatic net/minecraft/class_746.method_7279 ()F
      // 111: fdiv
      // 112: invokestatic java/lang/Math.max (FF)F
      // 115: fload 0
      // 116: fmul
      // 117: aload 5
      // 119: checkcast org/rusherhack/client/impl/Module_03EAC8
      // 11c: getfield org/rusherhack/client/impl/Module_03EAC8.њ Lorg/rusherhack/core/setting/NumberSetting;
      // 11f: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 122: checkcast java/lang/Float
      // 125: invokestatic java/lang/Float.floatValue ()F
      // 128: fcmpl
      // 129: aload 3
      // 12a: ifnonnull 14c
      // 12d: iflt 148
      // 130: goto 13a
      // 133: checkcast net/minecraft/class_151
      // 136: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 139: athrow
      // 13a: bipush 5
      // 13b: bipush 2
      // 13c: ishr
      // 13d: dup
      // 13e: dup
      // 13f: pop2
      // 140: ireturn
      // 141: checkcast net/minecraft/class_151
      // 144: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 147: athrow
      // 148: bipush 0
      // 149: bipush 1
      // 14a: dup
      // 14b: pop2
      // 14c: ireturn
   }

   private class_1297 Module_20654F() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IllegalStateException: Invalid switch case set: [[const(0)], [const(1)], [const(2)], [null]] for selector of type Lorg/rusherhack/core/setting/EnumSetting;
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
      // 000: aload 0
      // 001: astore 4
      // 003: invokestatic org/rusherhack/client/impl/Module_9862F5.ƒ ()[I
      // 006: aconst_null
      // 007: astore 10
      // 009: astore 3
      // 00a: ldc_w 999.0
      // 00d: fstore 11
      // 00f: ldc_w 999.0
      // 012: fstore 8
      // 014: ldc_w 999.0
      // 017: fstore 7
      // 019: bipush 5
      // 01a: bipush 3
      // 01b: ishr
      // 01c: bipush 1
      // 01d: dup
      // 01e: pop2
      // 01f: istore 6
      // 021: invokestatic org/rusherhack/client/api/utils/WorldUtils.getEntities ()Ljava/util/List;
      // 024: invokestatic java/util/List.iterator ()Ljava/util/Iterator;
      // 027: astore 9
      // 029: aload 9
      // 02b: invokestatic java/util/Iterator.hasNext ()Z
      // 02e: ifeq 2a2
      // 031: aload 9
      // 033: invokestatic java/util/Iterator.next ()Ljava/lang/Object;
      // 036: checkcast net/minecraft/class_1297
      // 039: dup
      // 03a: astore 0
      // 03b: aload 3
      // 03c: ifnonnull 2a4
      // 03f: ifnull 029
      // 042: goto 04c
      // 045: checkcast net/minecraft/class_151
      // 048: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 04b: athrow
      // 04c: aload 4
      // 04e: checkcast org/rusherhack/client/impl/Module_03EAC8
      // 051: getfield org/rusherhack/client/impl/Module_03EAC8.C_04A7 Lorg/rusherhack/client/impl/C_0207;
      // 054: aload 0
      // 055: checkcast net/minecraft/class_1297
      // 058: invokestatic org/rusherhack/client/impl/C_0207.f (Lnet/minecraft/class_1297;)Z
      // 05b: aload 3
      // 05c: ifnonnull 07c
      // 05f: ifne 078
      // 062: goto 06c
      // 065: checkcast net/minecraft/class_151
      // 068: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 06b: athrow
      // 06c: aload 9
      // 06e: goto 02b
      // 071: checkcast net/minecraft/class_151
      // 074: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 077: athrow
      // 078: bipush 0
      // 079: bipush 1
      // 07a: dup
      // 07b: pop2
      // 07c: istore 5
      // 07e: aload 0
      // 07f: instanceof net/minecraft/class_1657
      // 082: aload 3
      // 083: ifnonnull 0ca
      // 086: ifeq 0c8
      // 089: goto 093
      // 08c: checkcast net/minecraft/class_151
      // 08f: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 092: athrow
      // 093: aload 0
      // 094: checkcast net/minecraft/class_1657
      // 097: astore 12
      // 099: aload 4
      // 09b: checkcast org/rusherhack/client/impl/Module_03EAC8
      // 09e: getfield org/rusherhack/client/impl/Module_03EAC8.C_04A7 Lorg/rusherhack/client/impl/C_0207;
      // 0a1: invokestatic org/rusherhack/client/impl/C_0207.EnumSetting$2 ()Z
      // 0a4: aload 3
      // 0a5: ifnonnull 0ca
      // 0a8: ifeq 0c8
      // 0ab: goto 0b5
      // 0ae: checkcast net/minecraft/class_151
      // 0b1: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b4: athrow
      // 0b5: invokestatic org/rusherhack/client/api/RusherHackAPI.getRelationManager ()Lorg/rusherhack/client/api/system/IRelationManager;
      // 0b8: aload 12
      // 0ba: invokestatic net/minecraft/class_1657.method_5477 ()Lnet/minecraft/class_2561;
      // 0bd: invokestatic net/minecraft/class_2561.getString ()Ljava/lang/String;
      // 0c0: checkcast java/lang/String
      // 0c3: invokestatic org/rusherhack/client/api/system/IRelationManager.isEnemy (Ljava/lang/String;)Z
      // 0c6: istore 5
      // 0c8: iload 5
      // 0ca: aload 3
      // 0cb: ifnonnull 0dd
      // 0ce: ifne 0ec
      // 0d1: goto 0db
      // 0d4: checkcast net/minecraft/class_151
      // 0d7: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0da: athrow
      // 0db: iload 6
      // 0dd: ifeq 0ec
      // 0e0: aload 9
      // 0e2: goto 02b
      // 0e5: checkcast net/minecraft/class_151
      // 0e8: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0eb: athrow
      // 0ec: aload 0
      // 0ed: checkcast net/minecraft/class_1297
      // 0f0: invokestatic org/rusherhack/client/Module_CC334E.Ʀ (Lnet/minecraft/class_1297;)F
      // 0f3: dup
      // 0f4: fstore 12
      // 0f6: aload 4
      // 0f8: checkcast org/rusherhack/client/impl/Module_03EAC8
      // 0fb: getfield org/rusherhack/client/impl/Module_03EAC8.ModuleCommand$6 Lorg/rusherhack/core/setting/NumberSetting;
      // 0fe: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 101: checkcast java/lang/Float
      // 104: invokestatic java/lang/Float.floatValue ()F
      // 107: fcmpl
      // 108: aload 3
      // 109: ifnonnull 136
      // 10c: ifle 125
      // 10f: goto 119
      // 112: checkcast net/minecraft/class_151
      // 115: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 118: athrow
      // 119: aload 9
      // 11b: goto 02b
      // 11e: checkcast net/minecraft/class_151
      // 121: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 124: athrow
      // 125: aload 4
      // 127: checkcast org/rusherhack/client/impl/Module_03EAC8
      // 12a: getfield org/rusherhack/client/impl/Module_03EAC8.Œ Lorg/rusherhack/core/setting/EnumSetting;
      // 12d: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 130: checkcast org/rusherhack/client/impl/C_045F
      // 133: invokestatic org/rusherhack/client/impl/C_045F.ordinal ()I
      // 136: tableswitch 360 0 2 26 139 226
      // 150: aload 0
      // 151: bipush 0
      // 152: ifne 215
      // 155: invokestatic net/minecraft/class_1297.method_5829 ()Lnet/minecraft/class_238;
      // 158: invokestatic net/minecraft/class_238.method_1005 ()Lnet/minecraft/class_243;
      // 15b: bipush 3
      // 15c: bipush 3
      // 15d: ixor
      // 15e: bipush 1
      // 15f: dup
      // 160: pop2
      // 161: istore 18
      // 163: checkcast net/minecraft/class_243
      // 166: iload 18
      // 168: invokestatic org/rusherhack/client/B.ListHudElementImpl5 (Lnet/minecraft/class_243;Z)F
      // 16b: dup
      // 16c: fstore 13
      // 16e: fload 11
      // 170: fcmpg
      // 171: aload 3
      // 172: ifnonnull 1b8
      // 175: iflt 1b2
      // 178: goto 182
      // 17b: checkcast net/minecraft/class_151
      // 17e: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 181: athrow
      // 182: iload 5
      // 184: aload 3
      // 185: ifnonnull 1a1
      // 188: goto 192
      // 18b: checkcast net/minecraft/class_151
      // 18e: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 191: athrow
      // 192: ifeq 029
      // 195: goto 19f
      // 198: checkcast net/minecraft/class_151
      // 19b: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 19e: athrow
      // 19f: iload 6
      // 1a1: aload 3
      // 1a2: ifnonnull 1b8
      // 1a5: ifne 029
      // 1a8: goto 1b2
      // 1ab: checkcast net/minecraft/class_151
      // 1ae: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1b1: athrow
      // 1b2: fload 13
      // 1b4: fstore 11
      // 1b6: iload 5
      // 1b8: istore 6
      // 1ba: aload 0
      // 1bb: astore 10
      // 1bd: aload 3
      // 1be: ifnull 029
      // 1c1: fload 12
      // 1c3: fload 7
      // 1c5: fcmpg
      // 1c6: aload 3
      // 1c7: ifnonnull 20d
      // 1ca: iflt 207
      // 1cd: goto 1d7
      // 1d0: checkcast net/minecraft/class_151
      // 1d3: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1d6: athrow
      // 1d7: iload 5
      // 1d9: aload 3
      // 1da: ifnonnull 1f6
      // 1dd: goto 1e7
      // 1e0: checkcast net/minecraft/class_151
      // 1e3: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1e6: athrow
      // 1e7: ifeq 029
      // 1ea: goto 1f4
      // 1ed: checkcast net/minecraft/class_151
      // 1f0: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1f3: athrow
      // 1f4: iload 6
      // 1f6: aload 3
      // 1f7: ifnonnull 20d
      // 1fa: ifne 029
      // 1fd: goto 207
      // 200: checkcast net/minecraft/class_151
      // 203: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 206: athrow
      // 207: fload 12
      // 209: fstore 7
      // 20b: iload 5
      // 20d: istore 6
      // 20f: aload 0
      // 210: astore 10
      // 212: goto 029
      // 215: goto 151
      // 218: aload 0
      // 219: aload 3
      // 21a: ifnonnull 238
      // 21d: instanceof net/minecraft/class_1309
      // 220: ifeq 24a
      // 223: goto 22d
      // 226: checkcast net/minecraft/class_151
      // 229: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 22c: athrow
      // 22d: aload 0
      // 22e: goto 238
      // 231: checkcast net/minecraft/class_151
      // 234: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 237: athrow
      // 238: checkcast net/minecraft/class_1309
      // 23b: dup
      // 23c: astore 12
      // 23e: invokestatic net/minecraft/class_1309.method_6032 ()F
      // 241: aload 12
      // 243: invokestatic net/minecraft/class_1309.method_6067 ()F
      // 246: fadd
      // 247: goto 24b
      // 24a: fconst_1
      // 24b: fstore 13
      // 24d: fload 13
      // 24f: fload 8
      // 251: fcmpg
      // 252: aload 3
      // 253: ifnonnull 299
      // 256: iflt 293
      // 259: goto 263
      // 25c: checkcast net/minecraft/class_151
      // 25f: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 262: athrow
      // 263: iload 5
      // 265: aload 3
      // 266: ifnonnull 282
      // 269: goto 273
      // 26c: checkcast net/minecraft/class_151
      // 26f: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 272: athrow
      // 273: ifeq 029
      // 276: goto 280
      // 279: checkcast net/minecraft/class_151
      // 27c: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 27f: athrow
      // 280: iload 6
      // 282: aload 3
      // 283: ifnonnull 299
      // 286: ifne 029
      // 289: goto 293
      // 28c: checkcast net/minecraft/class_151
      // 28f: invokestatic org/rusherhack/client/impl/Module_03EAC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 292: athrow
      // 293: fload 13
      // 295: fstore 8
      // 297: iload 5
      // 299: istore 6
      // 29b: aload 0
      // 29c: astore 10
      // 29e: aload 3
      // 29f: ifnull 029
      // 2a2: aload 10
      // 2a4: areturn
   }

   private void C_0407(class_1297 var1) {
      int[] var4;
      Object var10002;
      var4 = org.rusherhack.client.impl.Module_9862F5.ƒ();
      Boolean var10001 = (Boolean)Setting.getValue();
      var10002 = Boolean.booleanValue();
      label38:
      if (var4 == null) {
         if (var10002 != 0) {
            var10002 = RusherHackAPI.getRotationManager();
            boolean var10003 = IRotationManager.isLookingAt(var1);
            if (var4 != null) {
               break label38;
            }

            if (!var10003) {
               return;
            }
         }

         var10002 = Globals.mc.field_1724;
         class_746.method_5624();
      }

      Object var11 = var10002;
      class_1297 var10 = var1;
      class_636.method_2918(Globals.mc.field_1724, var10);
      class_746.method_6104(class_1268.field_5808);
      if (var4 == null) {
         Boolean var10005 = (Boolean)Setting.getValue();
         if (Boolean.booleanValue() && !Е.ɂ()) {
            class_746.method_5728((boolean)var11);
         }
      }

      Timer.reset();
   }

   @Subscribe
   private void C_03D8(EventBaritoneControl var1) {
      int[] var4 = org.rusherhack.client.impl.Module_9862F5.ƒ();
      Module_03EAC8 var5 = this;
      IFeature var10000 = var5;
      if (var4 == null) {
         var10000 = var5.CommandImpl6;
         Boolean var10001 = (Boolean)Setting.getValue();
         if (!Boolean.booleanValue()) {
            return;
         }
      }

      if (((Module_03EAC8)var10000).Module_9F780A != null) {
         int var10003 = 5 >> 2;
         EventCancellable.setCancelled((5 >> 2 != 0));
      }
   }

   @Override
   public void onDisable() {
      Object var7 = null;
      this.Module_9F780A = (class_1297)var7;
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
