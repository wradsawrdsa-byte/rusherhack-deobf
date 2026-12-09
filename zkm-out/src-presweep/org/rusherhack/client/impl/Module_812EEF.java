package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_151;
import net.minecraft.class_1656;
import net.minecraft.class_1934;
import net.minecraft.class_2596;
import net.minecraft.class_2743;
import net.minecraft.class_636;
import net.minecraft.class_746;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.player.EventMove;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.PlayerUtils;
import org.rusherhack.client.api.utils.objects.PlayerInput;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;

public final class Module_812EEF extends ToggleableModule {
   private final NumberSetting<Double> ListHudElementImpl2;
   private final NumberSetting<Float> ÿ;
   private final BooleanSetting Rusherhack$105;
   private int C_04A5;
   private final NumberSetting<Double> helpCommand;
   private final NumberSetting<Float> Ѳ;
   private final BooleanSetting testCommand;
   private final BooleanSetting Ѝ;
   private double Ř;
   private int C_01D6;
   private final EnumSetting<C_01A0> Module_374534 = new EnumSetting<>(org.rusherhack.client.impl.render.RenderImpl7.C_022D("]ptz"), C_01A0.NORMAL);
   private static final Map e = new HashMap(13);

   public Module_812EEF() {
      super(org.rusherhack.client.impl.render.RenderImpl7.C_022D("Vsyxxk"), Á.Ӿ("\u0011+.g;.<\"w&w%>53"), ModuleCategory.MOVEMENT);
      (new NumberSetting<Float>(Á.Ӿ("\u000472\"3"), 1.0F, 0.1F, 10.0F)).Ѳ = NumberSetting.incremental(0.1);
      (new NumberSetting<Float>(org.rusherhack.client.impl.render.RenderImpl7.C_022D("Iumdvs~|L`zu{"), 1.0F, 0.1F, 10.0F)).ÿ = NumberSetting.setVisibility(() -> {
         if (Setting.getValue() == C_01A0.NORMAL) {
            int var1 = 2 ^ 3;
            return true ^ true;
         } else {
            boolean var10003x = true;
            return false;
         }
      });
      int var10003 = 2 & 5;
      String var10013 = Á.Ӿ("\u000693>\f>$<");
      int var10016 = 2 ^ 3;
      this.Ѝ = new BooleanSetting(var10013, true ^ true);
      var10013 = org.rusherhack.client.impl.render.RenderImpl7.C_022D("RprYyg");
      var10016 = 3 & 5;
      BooleanSetting var10011 = new BooleanSetting(var10013, true & true);
      int var10014 = 3 >> 1;
      var10011.testCommand = BooleanSetting.setHidden((3 >> 1 != 0));
      var10013 = Á.Ӿ("\u00064$2+2563>(9");
      var10014 = 2 & 5;
      boolean var29 = true;
      this.Rusherhack$105 = new BooleanSetting(var10013, Boolean.valueOf((var10014 != 0)));
      (new NumberSetting<Double>(org.rusherhack.client.impl.render.RenderImpl7.C_022D("L`zu{"), 1.0, 0.0, 2.0)).ListHudElementImpl2 = NumberSetting.incremental(0.05);
      (new NumberSetting<Double>(Á.Ӿ("\n6?\u000472\"3"), 2.0, 1.0, 10.0)).helpCommand = NumberSetting.incremental(0.1);
      Module_812EEF var7 = this;
      this.Ř = (double)var7;
      int var10009 = 1;
      Module_812EEF var9 = this;
      ((Module_812EEF)0.0).C_01D6 = (int)var9;
      int var10008 = 1;
      Setting[] var10006 = new Setting[2];
      var10008 = true;
      var10008 = 3 ^ 3;
      int var10010 = 1;
      var10006[var10008] = this.ListHudElementImpl2;
      var10010 = 2 ^ 3;
      var10006[2 ^ 3] = this.helpCommand;
      Setting.addSubSettings(var10006);
      var10009 = 5 >> 2;
      Setting[] var10007 = new Setting[5 >> 2];
      int var14 = 1;
      var14 = 3 >> 2;
      boolean var20 = true;
      var10007[var14] = this.testCommand;
      Setting.addSubSettings(var10007);
      int var17 = 1;
      Setting[] var12 = new Setting[5];
      var17 = true;
      var17 = 3 >> 2;
      int var10012 = 1;
      var12[var17] = this.Module_374534;
      var10012 = 2 ^ 3;
      var12[2 ^ 3] = this.Ѳ;
      boolean var22 = true;
      var12[2] = this.ÿ;
      var22 = true;
      var12[3] = this.Ѝ;
      var22 = true;
      var12[4] = this.Rusherhack$105;
      Module.registerSettings(var12);
   }

   private double Ɣ() {
      Setting[] var3 = Ű.Ã();
      Boolean var10001 = (Boolean)Setting.getValue();
      int var10002 = Boolean.booleanValue();
      if (var3 != null) {
         if (var10002 != 0) {
            PlayerInput var4 = PlayerUtils.getInput();
            boolean var10003 = PlayerInput.hasHorizontalInput();
            if (var3 == null) {
               return var4 == false ? 0.04 : -0.04;
            }

            if (!var10003) {
               switch (this.C_04A5) {
                  case 0:
                     while (false) {
                     }

                     return -0.04;
                  case 1:
                     return 0.04;
                  default:
                     return 0.0;
               }
            }
         }

         boolean var10005 = true;
         var10002 = Globals.mc.field_1724.field_6012 % 2;
      }

      return var10002 == 0 ? 0.04 : -0.04;
   }

   @Override
   public String getMetadata() {
      return EnumSetting.getDisplayValue();
   }

   @Subscribe
   private void C_043F(EventMove param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 000: invokestatic org/rusherhack/client/impl/Ű.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 003: astore 4
      // 005: aload 0
      // 006: astore 5
      // 008: getstatic org/rusherhack/client/impl/RusherhackImpl44.C_02C1 Lorg/rusherhack/client/impl/IRusherhack2;
      // 00b: invokestatic org/rusherhack/client/impl/IRusherhack2.ListHudElementImpl5 ()Z
      // 00e: aload 4
      // 010: ifnull 032
      // 013: ifne 035
      // 016: goto 020
      // 019: checkcast net/minecraft/class_151
      // 01c: invokestatic org/rusherhack/client/impl/Module_812EEF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 01f: athrow
      // 020: aload 5
      // 022: checkcast org/rusherhack/client/impl/Module_812EEF
      // 025: getfield org/rusherhack/client/impl/Module_812EEF.C_01D6 I
      // 028: goto 032
      // 02b: checkcast net/minecraft/class_151
      // 02e: invokestatic org/rusherhack/client/impl/Module_812EEF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 031: athrow
      // 032: ifle 036
      // 035: return
      // 036: invokestatic org/rusherhack/client/api/utils/PlayerUtils.getInput ()Lorg/rusherhack/client/api/utils/objects/PlayerInput;
      // 039: astore 0
      // 03a: aload 5
      // 03c: dup
      // 03d: checkcast org/rusherhack/client/impl/Module_812EEF
      // 040: getfield org/rusherhack/client/impl/Module_812EEF.Ѳ Lorg/rusherhack/core/setting/NumberSetting;
      // 043: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 046: checkcast java/lang/Float
      // 049: invokestatic java/lang/Float.floatValue ()F
      // 04c: f2d
      // 04d: invokestatic org/rusherhack/client/impl/Module_812EEF.ResizeableWindowImpl (D)D
      // 050: dstore 6
      // 052: aload 5
      // 054: checkcast org/rusherhack/client/impl/Module_812EEF
      // 057: getfield org/rusherhack/client/impl/Module_812EEF.Module_374534 Lorg/rusherhack/core/setting/EnumSetting;
      // 05a: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 05d: checkcast org/rusherhack/client/impl/C_01A0
      // 060: invokestatic org/rusherhack/client/impl/C_01A0.ordinal ()I
      // 063: lookupswitch 276 2 0 25 1 221
      // 07c: bipush 0
      // 07d: goto 087
      // 080: checkcast net/minecraft/class_151
      // 083: invokestatic org/rusherhack/client/impl/Module_812EEF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 086: athrow
      // 087: bipush 0
      // 088: ifne 087
      // 08b: bipush 1
      // 08c: aload 4
      // 08e: ifnull 088
      // 091: dup
      // 092: pop2
      // 093: istore 8
      // 095: aload 0
      // 096: invokestatic org/rusherhack/client/api/utils/objects/PlayerInput.jumping ()Z
      // 099: aload 4
      // 09b: ifnull 0b2
      // 09e: ifeq 0ae
      // 0a1: goto 0ab
      // 0a4: checkcast net/minecraft/class_151
      // 0a7: invokestatic org/rusherhack/client/impl/Module_812EEF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0aa: athrow
      // 0ab: iinc 8 1
      // 0ae: aload 0
      // 0af: invokestatic org/rusherhack/client/api/utils/objects/PlayerInput.sneaking ()Z
      // 0b2: aload 4
      // 0b4: ifnull 0c9
      // 0b7: ifeq 0c7
      // 0ba: goto 0c4
      // 0bd: checkcast net/minecraft/class_151
      // 0c0: invokestatic org/rusherhack/client/impl/Module_812EEF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c3: athrow
      // 0c4: iinc 8 -1
      // 0c7: iload 8
      // 0c9: aload 4
      // 0cb: ifnull 0f6
      // 0ce: ifne 0f9
      // 0d1: goto 0db
      // 0d4: checkcast net/minecraft/class_151
      // 0d7: invokestatic org/rusherhack/client/impl/Module_812EEF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0da: athrow
      // 0db: aload 5
      // 0dd: checkcast org/rusherhack/client/impl/Module_812EEF
      // 0e0: getfield org/rusherhack/client/impl/Module_812EEF.Ѝ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0e3: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0e6: checkcast java/lang/Boolean
      // 0e9: invokestatic java/lang/Boolean.booleanValue ()Z
      // 0ec: goto 0f6
      // 0ef: checkcast net/minecraft/class_151
      // 0f2: invokestatic org/rusherhack/client/impl/Module_812EEF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0f5: athrow
      // 0f6: ifne 11d
      // 0f9: aload 1
      // 0fa: iload 8
      // 0fc: i2f
      // 0fd: aload 5
      // 0ff: checkcast org/rusherhack/client/impl/Module_812EEF
      // 102: getfield org/rusherhack/client/impl/Module_812EEF.ÿ Lorg/rusherhack/core/setting/NumberSetting;
      // 105: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 108: checkcast java/lang/Float
      // 10b: invokestatic java/lang/Float.floatValue ()F
      // 10e: fmul
      // 10f: f2d
      // 110: invokestatic org/rusherhack/client/api/events/player/EventMove.setY (D)V
      // 113: goto 11d
      // 116: checkcast net/minecraft/class_151
      // 119: invokestatic org/rusherhack/client/impl/Module_812EEF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 11c: athrow
      // 11d: dload 6
      // 11f: invokestatic org/rusherhack/client/api/utils/PlayerUtils.getDirectionalSpeed (D)[D
      // 122: astore 0
      // 123: aload 5
      // 125: aload 0
      // 126: bipush 5
      // 127: bipush 2
      // 128: ishr
      // 129: aload 1
      // 12a: dup_x2
      // 12b: aload 0
      // 12c: bipush 3
      // 12d: bipush 2
      // 12e: ishr
      // 12f: bipush 1
      // 130: dup
      // 131: pop2
      // 132: daload
      // 133: invokestatic org/rusherhack/client/api/events/player/EventMove.setX (D)V
      // 136: bipush 1
      // 137: dup
      // 138: pop2
      // 139: daload
      // 13a: invokestatic org/rusherhack/client/api/events/player/EventMove.setZ (D)V
      // 13d: goto 179
      // 140: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 143: checkcast net/minecraft/class_310
      // 146: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 149: invokestatic net/minecraft/class_746.method_31549 ()Lnet/minecraft/class_1656;
      // 14c: dup
      // 14d: astore 8
      // 14f: dup
      // 150: bipush 3
      // 151: bipush 1
      // 152: ishr
      // 153: dup
      // 154: dup
      // 155: pop2
      // 156: dup_x1
      // 157: istore 13
      // 159: checkcast net/minecraft/class_1656
      // 15c: iload 13
      // 15e: putfield net/minecraft/class_1656.field_7479 Z
      // 161: istore 14
      // 163: checkcast net/minecraft/class_1656
      // 166: iload 14
      // 168: putfield net/minecraft/class_1656.field_7478 Z
      // 16b: aload 8
      // 16d: ldc2_w 0.05000000074505806
      // 170: dload 6
      // 172: dmul
      // 173: d2f
      // 174: invokestatic net/minecraft/class_1656.method_7248 (F)V
      // 177: aload 5
      // 179: checkcast org/rusherhack/client/impl/Module_812EEF
      // 17c: getfield org/rusherhack/client/impl/Module_812EEF.Ѝ Lorg/rusherhack/core/setting/BooleanSetting;
      // 17f: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 182: checkcast java/lang/Boolean
      // 185: invokestatic java/lang/Boolean.booleanValue ()Z
      // 188: aload 4
      // 18a: ifnull 1b0
      // 18d: ifeq 224
      // 190: goto 19a
      // 193: checkcast net/minecraft/class_151
      // 196: invokestatic org/rusherhack/client/impl/Module_812EEF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 199: athrow
      // 19a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 19d: checkcast net/minecraft/class_310
      // 1a0: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 1a3: invokestatic net/minecraft/class_746.method_24828 ()Z
      // 1a6: goto 1b0
      // 1a9: checkcast net/minecraft/class_151
      // 1ac: invokestatic org/rusherhack/client/impl/Module_812EEF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1af: athrow
      // 1b0: aload 4
      // 1b2: ifnull 1e1
      // 1b5: ifne 224
      // 1b8: goto 1c2
      // 1bb: checkcast net/minecraft/class_151
      // 1be: invokestatic org/rusherhack/client/impl/Module_812EEF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1c1: athrow
      // 1c2: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1c5: checkcast net/minecraft/class_310
      // 1c8: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 1cb: checkcast net/minecraft/class_746
      // 1ce: getfield net/minecraft/class_746.field_6012 I
      // 1d1: bipush 20
      // 1d3: bipush 1
      // 1d4: dup
      // 1d5: pop2
      // 1d6: irem
      // 1d7: goto 1e1
      // 1da: checkcast net/minecraft/class_151
      // 1dd: invokestatic org/rusherhack/client/impl/Module_812EEF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1e0: athrow
      // 1e1: aload 4
      // 1e3: ifnull 21a
      // 1e6: ifne 224
      // 1e9: goto 1f3
      // 1ec: checkcast net/minecraft/class_151
      // 1ef: invokestatic org/rusherhack/client/impl/Module_812EEF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1f2: athrow
      // 1f3: aload 1
      // 1f4: aload 4
      // 1f6: ifnull 21e
      // 1f9: goto 203
      // 1fc: checkcast net/minecraft/class_151
      // 1ff: invokestatic org/rusherhack/client/impl/Module_812EEF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 202: athrow
      // 203: invokestatic org/rusherhack/client/api/events/player/EventMove.getY ()D
      // 206: dconst_0
      // 207: aload 5
      // 209: invokestatic org/rusherhack/client/impl/Module_812EEF.Ɣ ()D
      // 20c: invokestatic java/lang/Math.max (DD)D
      // 20f: dcmpl
      // 210: goto 21a
      // 213: checkcast net/minecraft/class_151
      // 216: invokestatic org/rusherhack/client/impl/Module_812EEF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 219: athrow
      // 21a: ifle 224
      // 21d: aload 1
      // 21e: ldc2_w -0.04
      // 221: invokestatic org/rusherhack/client/api/events/player/EventMove.setY (D)V
      // 224: return
   }

   @Subscribe(stage = Stage.POST, priority = -100)
   private void GlobalsImpl(EventPacket$Receive var1) {
      Setting[] var4 = Ű.Ã();
      Module_812EEF var5 = this;
      class_2596 var13;
      class_2743 var10001 = (var13 = EventPacket.getPacket()) instanceof class_2743;
      if (var4 != null) {
         if (var10001 == false) {
            return;
         }

         var10001 = (class_2743)var13;
         class_2743.method_11818();
      }

      if (var4 != null) {
         if (Globals.mc.field_1724 != class_746.method_5628()) {
            return;
         }

         EventCancellable.isCancelled();
      }

      if (var4 != null) {
         if (var10001 != false) {
            return;
         }

         var10001 = 4;
      }

      double var10 = 0.0;
      var5.Ř = var10;
      boolean var10004 = true;
      class_2743 var12 = var10001;
      var5.C_01D6 = (int)var12;
   }

   private double ResizeableWindowImpl(double var1) {
      Setting[] var10000 = Ű.Ã();
      double var6 = var1;
      Setting[] var5 = var10000;
      IFeature var20 = this;
      if (var5 != null) {
         var20 = this.Rusherhack$105;
         Boolean var10001 = (Boolean)Setting.getValue();
         if (Boolean.booleanValue()) {
            double var21;
            PlayerInput var10002 = (var21 = this.Ř - var1) == 0.0 ? 0 : (var21 < 0.0 ? -1 : 1);
            if (var5 != null) {
               if (var10002 > 0) {
                  var1 = this.Ř;
               }

               var10002 = PlayerUtils.getInput();
               PlayerInput.hasHorizontalInput();
            }

            if (var10002 != 0) {
               var1 = (Double)Setting.getValue() + Double.doubleValue() / 20.0;
               if ((Double)Setting.getValue() > Double.doubleValue()) {
                  Double var10007 = (Double)Setting.getValue();
                  var1 = Double.doubleValue();
               }

               double var14 = var1;
               this.Ř = var14;
               return var1;
            }

            double var12 = var6;
            this.Ř = var12;
            return var6;
         }
      }

      double var16 = var6;
      ((Module_812EEF)var20).Ř = var16;
      return var1;
   }

   @Override
   public void onDisable() {
      Setting[] var3 = Ű.Ã();
      Module_812EEF var4 = this;
      if (var3 != null) {
         if (Globals.mc.field_1724 == null) {
            return;
         }

         int var10003 = 5 >> 3;
         boolean var10005 = true;
         int var9 = var10003;
         var4.C_01D6 = var9;
         Float var10002 = (Float)Setting.getValue();
         double var10 = Float.floatValue();
         ((Module_812EEF)var10002).Ř = var10;
      }

      class_1656 var12 = class_746.method_31549();
      class_636.method_2920();
      class_1934.method_8382(var12);
      class_1656.method_7248(0.05F);
      class_746.method_18800(0.0, 0.0, 0.0);
   }

   @Subscribe
   private void Rusherhack$67(EventUpdate var1) {
      Setting[] var4 = Ű.Ã();
      Module_812EEF var15 = this;
      Object var10001 = IRusherhack2.ListHudElementImpl5();
      if (var4 != null) {
         if (var10001 != 0) {
            double var9 = 0.0;
            var15.Ř = var9;
            boolean var18 = true;
            int var11 = 4;
            var15.C_01D6 = var11;
            return;
         }

         var10001 = var15.C_01D6;
      }

      if (var4 != null) {
         if (var10001 > 0) {
            int var19 = 5 >> 2;
            int var12 = var15.C_01D6 - (5 >> 2);
            var15.C_01D6 = var12;
            return;
         }

         var10001 = var15.Ѝ;
         Boolean var10002 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      if (var4 != null) {
         if (var10001 == 0) {
            return;
         }

         var10001 = Globals.mc.field_1724;
         class_746.method_24828();
      }

      label66: {
         if (var4 != null) {
            if (var10001 != 0) {
               return;
            }

            int var10005 = 5 >> 2;
            int var13 = var15.C_04A5 + (5 >> 2);
            var15.C_04A5 = var13;
            if (var4 == null) {
               break label66;
            }

            boolean var10004 = true;
            var10001 = Globals.mc.field_1724.field_6012 % 20;
         }

         if (var10001 == 0) {
            int var16 = 3 & 4;
            boolean var17 = true;
            int var14 = var16;
            var15.C_04A5 = var14;
         }
      }

      class_746.method_18800(Ɣ(), (double)Globals.mc.field_1724, class_746.method_18798().field_1350);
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
