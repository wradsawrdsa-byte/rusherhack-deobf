package org.rusherhack.client.impl;

import java.awt.Color;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_151;
import net.minecraft.class_310;
import net.minecraft.class_315;
import net.minecraft.class_340;
import net.minecraft.class_5498;
import net.minecraft.class_746;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.render.EventRender2D;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.impl.events.game.render.C_0543;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Version;

public final class Module_F4C8D7 extends ToggleableModule {
   private int Rusherhack$81;
   private final NumberSetting<Float> Ӄ;
   private final NumberSetting<Float> M;
   private boolean TextHudElementImpl6;
   private final NumberSetting<Float> Module_D18B59;
   private final NumberSetting<Float> j;
   private final EnumSetting<Ϧ> Ҫ = new EnumSetting<>(Version.$("5\u0002\u001c\b"), Ϧ.CSGO);
   private final NumberSetting<Float> Ȇ;
   private final BooleanSetting C_01D6;
   private final ColorSetting Module_BE0AEA;
   private final BooleanSetting ӊ;
   private final NumberSetting<Float> Ǒ;
   private static final Map e = new HashMap(13);

   public Module_F4C8D7() {
      super(
         Version.$(".\n\u0002\u000b\u001e\u0010\f\u0011\u001f"),
         Version.$(";\u0018\u000b\u0019\u0017\u0000X\u000e\n\u0002\u000b\u001e\u0010\f\u0011\u001f"),
         ModuleCategory.RENDER
      );
      String var10003 = Version.$(")\u0001\u0003\u0019\u0000\u0011\u000e");
      String var10004 = Version.$(
         "=\u0015\b\f\u0016\t\u000bM\f\u0005\u001dM\u001b\u001f\u0017\u001e\u000b\u0005\u0019\u0004\nM\u000f\u0005\u0011\u0001\u001dM\u0015\u0002\u000e\u0004\u0016\n"
      );
      int var10005 = 3 & 4;
      boolean var10007 = true;
      (new BooleanSetting(var10003, var10004, Boolean.valueOf((var10005 != 0)))).ӊ = BooleanSetting.setVisibility(() -> {
         Ϧ var10001 = (Ϧ)Setting.getValue();
         return Ϧ.equals(Ϧ.CSGO);
      });
      (new NumberSetting<Float>(Version.$("4\b\u0016\n\f\u0005"), 4.0F, 0.0F, 100.0F)).Ȇ = NumberSetting.setVisibility(() -> {
         Ϧ var10001 = (Ϧ)Setting.getValue();
         return Ϧ.equals(Ϧ.CSGO);
      });
      (new NumberSetting<Float>(Version.$(":\u0011\t\f\u0005"), 1.0F, 0.0F, 10.0F)).Ӄ = NumberSetting.setVisibility(() -> {
         Ϧ var10001 = (Ϧ)Setting.getValue();
         return Ϧ.equals(Ϧ.CSGO);
      });
      (new NumberSetting<Float>(Version.$("*\u0019\u001d"), 1.0F, 0.0F, 10.0F)).j = NumberSetting.setVisibility(() -> {
         Ϧ var10001 = (Ϧ)Setting.getValue();
         return Ϧ.equals(Ϧ.CSGO);
      });
      (new NumberSetting<Float>(Version.$("<\u0014\u0016\f\u0015\u0004\u001b*\u0019\u001d"), 2.0F, 0.0F, 10.0F)).Module_D18B59 = NumberSetting.setVisibility(() -> {
         String var3x = Ͱ.Շ();
         Ϧ var10001 = (Ϧ)Setting.getValue();
         boolean var10002 = Ϧ.equals(Ϧ.CSGO);
         if (var3x != null) {
            if (var10002) {
               BooleanSetting var5x = this.ӊ;
               Boolean var10003x = (Boolean)Setting.getValue();
               boolean var10004x = Boolean.booleanValue();
               if (var3x == null) {
                  return (boolean)var5x;
               }

               if (var10004x) {
                  int var10006 = 4 ^ 5;
                  return true ^ true;
               }
            }

            var10002 = false;
            boolean var4x = true;
         }

         return var10002;
      });
      (new ColorSetting(Version.$(".\u0017\u0001\u0017\u001f"), Color.CYAN)).Module_BE0AEA = ColorSetting.setVisibility(() -> {
         Ϧ var10001 = (Ϧ)Setting.getValue();
         return Ϧ.equals(Ϧ.CSGO);
      });
      String var10008 = Version.$("\"\r\u0019\u0014\u0004\u0016\b");
      int var10011 = 3 & 5;
      (new BooleanSetting(var10008, true & true)).C_01D6 = BooleanSetting.setVisibility(() -> {
         Ϧ var10001 = (Ϧ)Setting.getValue();
         return Ϧ.equals(Ϧ.CSGO);
      });
      int var1 = 10;
      (new NumberSetting<Float>(Version.$("%7\u000b\u001e\u001e\u001d\u0019"), 0.0F, -10.0F, 10.0F)).M = NumberSetting.incremental(1.0);
      (new NumberSetting<Float>(Version.$(";7\u000b\u001e\u001e\u001d\u0019"), 0.0F, -10.0F, 10.0F)).Ǒ = NumberSetting.incremental(1.0);
      int var10012 = 1;
      Setting[] var10010 = new Setting[this];
      var10012 = true;
      var10012 = 2 & 5;
      int var10014 = 1;
      var10010[var10012] = this.Ҫ;
      var10014 = 5 >> 2;
      var10010[5 >> 2] = this.ӊ;
      boolean var5 = true;
      var10010[2] = this.Ȇ;
      var5 = true;
      var10010[3] = this.Ӄ;
      var5 = true;
      var10010[4] = this.j;
      var5 = true;
      var10010[5] = this.Module_D18B59;
      var5 = true;
      var10010[6] = this.Module_BE0AEA;
      var5 = true;
      var10010[7] = this.C_01D6;
      var5 = true;
      var10010[8] = this.M;
      var5 = true;
      var10010[9] = this.Ǒ;
      Module.registerSettings(var10010);
   }

   @Subscribe
   private void ListItemContent$4(org.rusherhack.client.impl.events.game.render.EventCancellableImpl14 var1) {
      String var4 = Ͱ.Շ();
      org.rusherhack.client.impl.events.game.render.EventCancellableImpl14.Ӏ();
      Object var10002 = C_0543.equals(C_0543.CROSSHAIR);
      if (var4 != null) {
         if (var10002 == 0) {
            return;
         }

         var10002 = Globals.mc.field_1690;
         class_315.method_31044();
         class_5498.method_31034();
      }

      if (var4 != null) {
         if (var10002 == 0) {
            return;
         }

         var10002 = Globals.mc;
         class_310.method_53526();
         class_340.method_53536();
      }

      if (var10002 == 0) {
         int var10005 = 4 ^ 5;
         EventCancellable.setCancelled(true ^ true);
      }
   }

   @Subscribe(priority = -1)
   public void RusherhackImpl25(EventUpdate var1) {
      String var4;
      Module_E42AA4 var10001;
      label75: {
         label74: {
            label78: {
               var4 = Ͱ.Շ();
               var14 = this;
               var10001 = class_746.method_3144();
               if (var4 != null) {
                  if (var10001 != false) {
                     break label78;
                  }

                  var10001 = Globals.mc.field_1724.field_6252;
               }

               if (var4 != null) {
                  if (var10001 != false) {
                     break label78;
                  }

                  var10001 = Module_E42AA4.հ;
                  ToggleableModule.isToggled();
               }

               if (var4 == null) {
                  break label75;
               }

               if (var10001 == false) {
                  break label74;
               }
            }

            int var10002 = 2 & 5;
            int var9 = 4 ^ 5;
            var14.TextHudElementImpl6 = (var9 != 0);
            boolean var10004 = true;
            int var10 = var10002;
            var14.Rusherhack$81 = var10;
         }

         var10001 = var14.TextHudElementImpl6;
      }

      if (var4 != null) {
         if (var10001 != false) {
            int var10005 = 3 >> 1;
            int var11 = var14.Rusherhack$81 + (3 >> 1);
            var14.Rusherhack$81 = var11;
         }

         var10001 = var14.Rusherhack$81;
      }

      if (var4 != null) {
         boolean var15 = true;
         if (!(var10001 >= 6)) {
            return;
         }

         var10001 = var14.TextHudElementImpl6;
      }

      if (var4 != null) {
         if (var10001 == false) {
            return;
         }

         var10001 = 3 ^ 3;
      }

      int var16 = 3 ^ 3;
      boolean var10006 = true;
      int var12 = var16;
      var14.TextHudElementImpl6 = (var12 != 0);
      boolean var17 = true;
      Module_E42AA4 var13 = var10001;
      var14.Rusherhack$81 = (int)var13;
   }

   @Subscribe(priority = -99)
   private void ʶ(EventRender2D param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 000: invokestatic org/rusherhack/client/impl/Ͱ.Շ ()Ljava/lang/String;
      // 003: astore 4
      // 005: aload 0
      // 006: astore 5
      // 008: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 00b: checkcast net/minecraft/class_310
      // 00e: getfield net/minecraft/class_310.field_1690 Lnet/minecraft/class_315;
      // 011: invokestatic net/minecraft/class_315.method_31044 ()Lnet/minecraft/class_5498;
      // 014: invokestatic net/minecraft/class_5498.method_31034 ()Z
      // 017: aload 4
      // 019: ifnull 03c
      // 01c: ifeq 03f
      // 01f: goto 029
      // 022: checkcast net/minecraft/class_151
      // 025: invokestatic org/rusherhack/client/impl/Module_F4C8D7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 028: athrow
      // 029: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 02c: invokestatic net/minecraft/class_310.method_53526 ()Lnet/minecraft/class_340;
      // 02f: invokestatic net/minecraft/class_340.method_53536 ()Z
      // 032: goto 03c
      // 035: checkcast net/minecraft/class_151
      // 038: invokestatic org/rusherhack/client/impl/Module_F4C8D7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 03b: athrow
      // 03c: ifeq 040
      // 03f: return
      // 040: aload 1
      // 041: invokestatic org/rusherhack/client/api/events/render/EventRender2D.getGraphics ()Lnet/minecraft/class_332;
      // 044: astore 1
      // 045: aload 5
      // 047: checkcast org/rusherhack/client/impl/Module_F4C8D7
      // 04a: getfield org/rusherhack/client/impl/Module_F4C8D7.Module_BE0AEA Lorg/rusherhack/client/api/setting/ColorSetting;
      // 04d: invokestatic org/rusherhack/client/api/setting/ColorSetting.getValue ()Ljava/awt/Color;
      // 050: invokestatic java/awt/Color.getRGB ()I
      // 053: istore 9
      // 055: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 058: invokestatic net/minecraft/class_310.method_22683 ()Lnet/minecraft/class_1041;
      // 05b: invokestatic net/minecraft/class_1041.method_4486 ()I
      // 05e: i2f
      // 05f: fconst_2
      // 060: fdiv
      // 061: aload 5
      // 063: checkcast org/rusherhack/client/impl/Module_F4C8D7
      // 066: getfield org/rusherhack/client/impl/Module_F4C8D7.M Lorg/rusherhack/core/setting/NumberSetting;
      // 069: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 06c: checkcast java/lang/Float
      // 06f: invokestatic java/lang/Float.floatValue ()F
      // 072: fadd
      // 073: fstore 8
      // 075: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 078: invokestatic net/minecraft/class_310.method_22683 ()Lnet/minecraft/class_1041;
      // 07b: invokestatic net/minecraft/class_1041.method_4502 ()I
      // 07e: i2f
      // 07f: fconst_2
      // 080: fdiv
      // 081: aload 5
      // 083: checkcast org/rusherhack/client/impl/Module_F4C8D7
      // 086: getfield org/rusherhack/client/impl/Module_F4C8D7.Ǒ Lorg/rusherhack/core/setting/NumberSetting;
      // 089: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 08c: checkcast java/lang/Float
      // 08f: invokestatic java/lang/Float.floatValue ()F
      // 092: fadd
      // 093: fstore 7
      // 095: aload 5
      // 097: checkcast org/rusherhack/client/impl/Module_F4C8D7
      // 09a: getfield org/rusherhack/client/impl/Module_F4C8D7.ӊ Lorg/rusherhack/core/setting/BooleanSetting;
      // 09d: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0a0: checkcast java/lang/Boolean
      // 0a3: invokestatic java/lang/Boolean.booleanValue ()Z
      // 0a6: aload 4
      // 0a8: ifnull 110
      // 0ab: ifeq 10f
      // 0ae: goto 0b8
      // 0b1: checkcast net/minecraft/class_151
      // 0b4: invokestatic org/rusherhack/client/impl/Module_F4C8D7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b7: athrow
      // 0b8: invokestatic org/rusherhack/client/api/utils/PlayerUtils.getInput ()Lorg/rusherhack/client/api/utils/objects/PlayerInput;
      // 0bb: invokestatic org/rusherhack/client/api/utils/objects/PlayerInput.hasHorizontalInput ()Z
      // 0be: aload 4
      // 0c0: ifnull 10c
      // 0c3: goto 0cd
      // 0c6: checkcast net/minecraft/class_151
      // 0c9: invokestatic org/rusherhack/client/impl/Module_F4C8D7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0cc: athrow
      // 0cd: ifne 0fe
      // 0d0: goto 0da
      // 0d3: checkcast net/minecraft/class_151
      // 0d6: invokestatic org/rusherhack/client/impl/Module_F4C8D7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d9: athrow
      // 0da: aload 5
      // 0dc: checkcast org/rusherhack/client/impl/Module_F4C8D7
      // 0df: getfield org/rusherhack/client/impl/Module_F4C8D7.TextHudElementImpl6 Z
      // 0e2: aload 4
      // 0e4: ifnull 110
      // 0e7: goto 0f1
      // 0ea: checkcast net/minecraft/class_151
      // 0ed: invokestatic org/rusherhack/client/impl/Module_F4C8D7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0f0: athrow
      // 0f1: ifeq 10f
      // 0f4: goto 0fe
      // 0f7: checkcast net/minecraft/class_151
      // 0fa: invokestatic org/rusherhack/client/impl/Module_F4C8D7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0fd: athrow
      // 0fe: bipush 1
      // 0ff: dup
      // 100: dup
      // 101: pop2
      // 102: goto 10c
      // 105: checkcast net/minecraft/class_151
      // 108: invokestatic org/rusherhack/client/impl/Module_F4C8D7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 10b: athrow
      // 10c: goto 113
      // 10f: bipush 0
      // 110: bipush 1
      // 111: dup
      // 112: pop2
      // 113: istore 6
      // 115: aload 5
      // 117: checkcast org/rusherhack/client/impl/Module_F4C8D7
      // 11a: getfield org/rusherhack/client/impl/Module_F4C8D7.j Lorg/rusherhack/core/setting/NumberSetting;
      // 11d: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 120: checkcast java/lang/Float
      // 123: invokestatic java/lang/Float.floatValue ()F
      // 126: iload 6
      // 128: ifeq 146
      // 12b: aload 5
      // 12d: checkcast org/rusherhack/client/impl/Module_F4C8D7
      // 130: getfield org/rusherhack/client/impl/Module_F4C8D7.Module_D18B59 Lorg/rusherhack/core/setting/NumberSetting;
      // 133: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 136: checkcast java/lang/Float
      // 139: invokestatic java/lang/Float.floatValue ()F
      // 13c: goto 147
      // 13f: checkcast net/minecraft/class_151
      // 142: invokestatic org/rusherhack/client/impl/Module_F4C8D7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 145: athrow
      // 146: fconst_0
      // 147: fadd
      // 148: fstore 6
      // 14a: aload 5
      // 14c: checkcast org/rusherhack/client/impl/Module_F4C8D7
      // 14f: getfield org/rusherhack/client/impl/Module_F4C8D7.Ҫ Lorg/rusherhack/core/setting/EnumSetting;
      // 152: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 155: checkcast org/rusherhack/client/impl/Ϧ
      // 158: aload 4
      // 15a: ifnull 4ab
      // 15d: invokestatic org/rusherhack/client/impl/Ϧ.ordinal ()I
      // 160: lookupswitch 828 2 0 35 1 796
      // 17c: checkcast net/minecraft/class_151
      // 17f: invokestatic org/rusherhack/client/impl/Module_F4C8D7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 182: athrow
      // 183: invokestatic org/rusherhack/client/api/RusherHackAPI.getRenderer2D ()Lorg/rusherhack/client/api/render/IRenderer2D;
      // 186: goto 190
      // 189: checkcast net/minecraft/class_151
      // 18c: invokestatic org/rusherhack/client/impl/Module_F4C8D7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 18f: athrow
      // 190: bipush 0
      // 191: ifne 479
      // 194: astore 0
      // 195: aload 4
      // 197: ifnull 472
      // 19a: aload 5
      // 19c: aload 0
      // 19d: aload 1
      // 19e: checkcast net/minecraft/class_332
      // 1a1: invokestatic org/rusherhack/client/api/render/IRenderer2D.begin (Lnet/minecraft/class_332;)V
      // 1a4: checkcast org/rusherhack/client/impl/Module_F4C8D7
      // 1a7: getfield org/rusherhack/client/impl/Module_F4C8D7.C_01D6 Lorg/rusherhack/core/setting/BooleanSetting;
      // 1aa: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1ad: checkcast java/lang/Boolean
      // 1b0: invokestatic java/lang/Boolean.booleanValue ()Z
      // 1b3: aload 0
      // 1b4: swap
      // 1b5: ifeq 329
      // 1b8: goto 1c2
      // 1bb: checkcast net/minecraft/class_151
      // 1be: invokestatic org/rusherhack/client/impl/Module_F4C8D7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1c1: athrow
      // 1c2: fload 8
      // 1c4: aload 5
      // 1c6: checkcast org/rusherhack/client/impl/Module_F4C8D7
      // 1c9: getfield org/rusherhack/client/impl/Module_F4C8D7.Ӄ Lorg/rusherhack/core/setting/NumberSetting;
      // 1cc: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1cf: checkcast java/lang/Float
      // 1d2: invokestatic java/lang/Float.floatValue ()F
      // 1d5: fconst_2
      // 1d6: fdiv
      // 1d7: fsub
      // 1d8: f2d
      // 1d9: fload 7
      // 1db: fload 6
      // 1dd: fsub
      // 1de: aload 5
      // 1e0: checkcast org/rusherhack/client/impl/Module_F4C8D7
      // 1e3: getfield org/rusherhack/client/impl/Module_F4C8D7.Ȇ Lorg/rusherhack/core/setting/NumberSetting;
      // 1e6: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1e9: checkcast java/lang/Float
      // 1ec: invokestatic java/lang/Float.floatValue ()F
      // 1ef: fsub
      // 1f0: f2d
      // 1f1: aload 5
      // 1f3: checkcast org/rusherhack/client/impl/Module_F4C8D7
      // 1f6: getfield org/rusherhack/client/impl/Module_F4C8D7.Ӄ Lorg/rusherhack/core/setting/NumberSetting;
      // 1f9: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1fc: checkcast java/lang/Float
      // 1ff: invokestatic java/lang/Float.floatValue ()F
      // 202: f2d
      // 203: aload 5
      // 205: checkcast org/rusherhack/client/impl/Module_F4C8D7
      // 208: getfield org/rusherhack/client/impl/Module_F4C8D7.Ȇ Lorg/rusherhack/core/setting/NumberSetting;
      // 20b: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 20e: checkcast java/lang/Float
      // 211: invokestatic java/lang/Float.floatValue ()F
      // 214: f2d
      // 215: ldc_w 0.5
      // 218: iload 9
      // 21a: ldc_w -1442840576
      // 21d: invokestatic org/rusherhack/client/api/render/IRenderer2D.drawOutlinedRectangle (DDDDFII)V
      // 220: aload 0
      // 221: fload 8
      // 223: fload 6
      // 225: fsub
      // 226: aload 5
      // 228: checkcast org/rusherhack/client/impl/Module_F4C8D7
      // 22b: getfield org/rusherhack/client/impl/Module_F4C8D7.Ȇ Lorg/rusherhack/core/setting/NumberSetting;
      // 22e: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 231: checkcast java/lang/Float
      // 234: invokestatic java/lang/Float.floatValue ()F
      // 237: fsub
      // 238: f2d
      // 239: fload 7
      // 23b: aload 5
      // 23d: checkcast org/rusherhack/client/impl/Module_F4C8D7
      // 240: getfield org/rusherhack/client/impl/Module_F4C8D7.Ӄ Lorg/rusherhack/core/setting/NumberSetting;
      // 243: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 246: checkcast java/lang/Float
      // 249: invokestatic java/lang/Float.floatValue ()F
      // 24c: fconst_2
      // 24d: fdiv
      // 24e: fsub
      // 24f: f2d
      // 250: aload 5
      // 252: checkcast org/rusherhack/client/impl/Module_F4C8D7
      // 255: getfield org/rusherhack/client/impl/Module_F4C8D7.Ȇ Lorg/rusherhack/core/setting/NumberSetting;
      // 258: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 25b: checkcast java/lang/Float
      // 25e: invokestatic java/lang/Float.floatValue ()F
      // 261: f2d
      // 262: aload 5
      // 264: checkcast org/rusherhack/client/impl/Module_F4C8D7
      // 267: getfield org/rusherhack/client/impl/Module_F4C8D7.Ӄ Lorg/rusherhack/core/setting/NumberSetting;
      // 26a: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 26d: checkcast java/lang/Float
      // 270: invokestatic java/lang/Float.floatValue ()F
      // 273: f2d
      // 274: ldc_w 0.5
      // 277: iload 9
      // 279: ldc_w -1442840576
      // 27c: invokestatic org/rusherhack/client/api/render/IRenderer2D.drawOutlinedRectangle (DDDDFII)V
      // 27f: aload 0
      // 280: fload 8
      // 282: fload 6
      // 284: fadd
      // 285: f2d
      // 286: fload 7
      // 288: aload 5
      // 28a: checkcast org/rusherhack/client/impl/Module_F4C8D7
      // 28d: getfield org/rusherhack/client/impl/Module_F4C8D7.Ӄ Lorg/rusherhack/core/setting/NumberSetting;
      // 290: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 293: checkcast java/lang/Float
      // 296: invokestatic java/lang/Float.floatValue ()F
      // 299: fconst_2
      // 29a: fdiv
      // 29b: fsub
      // 29c: f2d
      // 29d: aload 5
      // 29f: checkcast org/rusherhack/client/impl/Module_F4C8D7
      // 2a2: getfield org/rusherhack/client/impl/Module_F4C8D7.Ȇ Lorg/rusherhack/core/setting/NumberSetting;
      // 2a5: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2a8: checkcast java/lang/Float
      // 2ab: invokestatic java/lang/Float.floatValue ()F
      // 2ae: f2d
      // 2af: aload 5
      // 2b1: checkcast org/rusherhack/client/impl/Module_F4C8D7
      // 2b4: getfield org/rusherhack/client/impl/Module_F4C8D7.Ӄ Lorg/rusherhack/core/setting/NumberSetting;
      // 2b7: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2ba: checkcast java/lang/Float
      // 2bd: invokestatic java/lang/Float.floatValue ()F
      // 2c0: f2d
      // 2c1: ldc_w 0.5
      // 2c4: iload 9
      // 2c6: ldc_w -1442840576
      // 2c9: invokestatic org/rusherhack/client/api/render/IRenderer2D.drawOutlinedRectangle (DDDDFII)V
      // 2cc: aload 0
      // 2cd: fload 8
      // 2cf: aload 5
      // 2d1: checkcast org/rusherhack/client/impl/Module_F4C8D7
      // 2d4: getfield org/rusherhack/client/impl/Module_F4C8D7.Ӄ Lorg/rusherhack/core/setting/NumberSetting;
      // 2d7: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2da: checkcast java/lang/Float
      // 2dd: invokestatic java/lang/Float.floatValue ()F
      // 2e0: fconst_2
      // 2e1: fdiv
      // 2e2: fsub
      // 2e3: f2d
      // 2e4: fload 7
      // 2e6: fload 6
      // 2e8: fadd
      // 2e9: f2d
      // 2ea: aload 5
      // 2ec: checkcast org/rusherhack/client/impl/Module_F4C8D7
      // 2ef: getfield org/rusherhack/client/impl/Module_F4C8D7.Ӄ Lorg/rusherhack/core/setting/NumberSetting;
      // 2f2: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2f5: checkcast java/lang/Float
      // 2f8: invokestatic java/lang/Float.floatValue ()F
      // 2fb: f2d
      // 2fc: aload 5
      // 2fe: checkcast org/rusherhack/client/impl/Module_F4C8D7
      // 301: getfield org/rusherhack/client/impl/Module_F4C8D7.Ȇ Lorg/rusherhack/core/setting/NumberSetting;
      // 304: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 307: checkcast java/lang/Float
      // 30a: invokestatic java/lang/Float.floatValue ()F
      // 30d: f2d
      // 30e: ldc_w 0.5
      // 311: iload 9
      // 313: ldc_w -1442840576
      // 316: invokestatic org/rusherhack/client/api/render/IRenderer2D.drawOutlinedRectangle (DDDDFII)V
      // 319: aload 0
      // 31a: aload 4
      // 31c: ifnonnull 473
      // 31f: goto 329
      // 322: checkcast net/minecraft/class_151
      // 325: invokestatic org/rusherhack/client/impl/Module_F4C8D7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 328: athrow
      // 329: fload 8
      // 32b: aload 5
      // 32d: checkcast org/rusherhack/client/impl/Module_F4C8D7
      // 330: getfield org/rusherhack/client/impl/Module_F4C8D7.Ӄ Lorg/rusherhack/core/setting/NumberSetting;
      // 333: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 336: checkcast java/lang/Float
      // 339: invokestatic java/lang/Float.floatValue ()F
      // 33c: fconst_2
      // 33d: fdiv
      // 33e: fsub
      // 33f: f2d
      // 340: fload 7
      // 342: fload 6
      // 344: fsub
      // 345: aload 5
      // 347: checkcast org/rusherhack/client/impl/Module_F4C8D7
      // 34a: getfield org/rusherhack/client/impl/Module_F4C8D7.Ȇ Lorg/rusherhack/core/setting/NumberSetting;
      // 34d: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 350: checkcast java/lang/Float
      // 353: invokestatic java/lang/Float.floatValue ()F
      // 356: fsub
      // 357: f2d
      // 358: aload 5
      // 35a: checkcast org/rusherhack/client/impl/Module_F4C8D7
      // 35d: getfield org/rusherhack/client/impl/Module_F4C8D7.Ӄ Lorg/rusherhack/core/setting/NumberSetting;
      // 360: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 363: checkcast java/lang/Float
      // 366: invokestatic java/lang/Float.floatValue ()F
      // 369: f2d
      // 36a: aload 5
      // 36c: checkcast org/rusherhack/client/impl/Module_F4C8D7
      // 36f: getfield org/rusherhack/client/impl/Module_F4C8D7.Ȇ Lorg/rusherhack/core/setting/NumberSetting;
      // 372: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 375: checkcast java/lang/Float
      // 378: invokestatic java/lang/Float.floatValue ()F
      // 37b: f2d
      // 37c: iload 9
      // 37e: invokestatic org/rusherhack/client/api/render/IRenderer2D.drawRectangle (DDDDI)V
      // 381: aload 0
      // 382: fload 8
      // 384: fload 6
      // 386: fsub
      // 387: aload 5
      // 389: checkcast org/rusherhack/client/impl/Module_F4C8D7
      // 38c: getfield org/rusherhack/client/impl/Module_F4C8D7.Ȇ Lorg/rusherhack/core/setting/NumberSetting;
      // 38f: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 392: checkcast java/lang/Float
      // 395: invokestatic java/lang/Float.floatValue ()F
      // 398: fsub
      // 399: f2d
      // 39a: fload 7
      // 39c: aload 5
      // 39e: checkcast org/rusherhack/client/impl/Module_F4C8D7
      // 3a1: getfield org/rusherhack/client/impl/Module_F4C8D7.Ӄ Lorg/rusherhack/core/setting/NumberSetting;
      // 3a4: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 3a7: checkcast java/lang/Float
      // 3aa: invokestatic java/lang/Float.floatValue ()F
      // 3ad: fconst_2
      // 3ae: fdiv
      // 3af: fsub
      // 3b0: f2d
      // 3b1: aload 5
      // 3b3: checkcast org/rusherhack/client/impl/Module_F4C8D7
      // 3b6: getfield org/rusherhack/client/impl/Module_F4C8D7.Ȇ Lorg/rusherhack/core/setting/NumberSetting;
      // 3b9: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 3bc: checkcast java/lang/Float
      // 3bf: invokestatic java/lang/Float.floatValue ()F
      // 3c2: f2d
      // 3c3: aload 5
      // 3c5: checkcast org/rusherhack/client/impl/Module_F4C8D7
      // 3c8: getfield org/rusherhack/client/impl/Module_F4C8D7.Ӄ Lorg/rusherhack/core/setting/NumberSetting;
      // 3cb: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 3ce: checkcast java/lang/Float
      // 3d1: invokestatic java/lang/Float.floatValue ()F
      // 3d4: f2d
      // 3d5: iload 9
      // 3d7: invokestatic org/rusherhack/client/api/render/IRenderer2D.drawRectangle (DDDDI)V
      // 3da: aload 0
      // 3db: fload 8
      // 3dd: fload 6
      // 3df: fadd
      // 3e0: f2d
      // 3e1: fload 7
      // 3e3: aload 5
      // 3e5: checkcast org/rusherhack/client/impl/Module_F4C8D7
      // 3e8: getfield org/rusherhack/client/impl/Module_F4C8D7.Ӄ Lorg/rusherhack/core/setting/NumberSetting;
      // 3eb: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 3ee: checkcast java/lang/Float
      // 3f1: invokestatic java/lang/Float.floatValue ()F
      // 3f4: fconst_2
      // 3f5: fdiv
      // 3f6: fsub
      // 3f7: f2d
      // 3f8: aload 5
      // 3fa: checkcast org/rusherhack/client/impl/Module_F4C8D7
      // 3fd: getfield org/rusherhack/client/impl/Module_F4C8D7.Ȇ Lorg/rusherhack/core/setting/NumberSetting;
      // 400: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 403: checkcast java/lang/Float
      // 406: invokestatic java/lang/Float.floatValue ()F
      // 409: f2d
      // 40a: aload 5
      // 40c: checkcast org/rusherhack/client/impl/Module_F4C8D7
      // 40f: getfield org/rusherhack/client/impl/Module_F4C8D7.Ӄ Lorg/rusherhack/core/setting/NumberSetting;
      // 412: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 415: checkcast java/lang/Float
      // 418: invokestatic java/lang/Float.floatValue ()F
      // 41b: f2d
      // 41c: iload 9
      // 41e: invokestatic org/rusherhack/client/api/render/IRenderer2D.drawRectangle (DDDDI)V
      // 421: aload 0
      // 422: fload 8
      // 424: aload 5
      // 426: checkcast org/rusherhack/client/impl/Module_F4C8D7
      // 429: getfield org/rusherhack/client/impl/Module_F4C8D7.Ӄ Lorg/rusherhack/core/setting/NumberSetting;
      // 42c: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 42f: checkcast java/lang/Float
      // 432: invokestatic java/lang/Float.floatValue ()F
      // 435: fconst_2
      // 436: fdiv
      // 437: fsub
      // 438: f2d
      // 439: fload 7
      // 43b: fload 6
      // 43d: fadd
      // 43e: f2d
      // 43f: aload 5
      // 441: checkcast org/rusherhack/client/impl/Module_F4C8D7
      // 444: getfield org/rusherhack/client/impl/Module_F4C8D7.Ӄ Lorg/rusherhack/core/setting/NumberSetting;
      // 447: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 44a: checkcast java/lang/Float
      // 44d: invokestatic java/lang/Float.floatValue ()F
      // 450: f2d
      // 451: aload 5
      // 453: checkcast org/rusherhack/client/impl/Module_F4C8D7
      // 456: getfield org/rusherhack/client/impl/Module_F4C8D7.Ȇ Lorg/rusherhack/core/setting/NumberSetting;
      // 459: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 45c: checkcast java/lang/Float
      // 45f: invokestatic java/lang/Float.floatValue ()F
      // 462: f2d
      // 463: iload 9
      // 465: invokestatic org/rusherhack/client/api/render/IRenderer2D.drawRectangle (DDDDI)V
      // 468: goto 472
      // 46b: checkcast net/minecraft/class_151
      // 46e: invokestatic org/rusherhack/client/impl/Module_F4C8D7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 471: athrow
      // 472: aload 0
      // 473: invokestatic org/rusherhack/client/api/render/IRenderer2D.end ()V
      // 476: goto 49c
      // 479: goto 190
      // 47c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 47f: checkcast net/minecraft/class_310
      // 482: getfield net/minecraft/class_310.field_1773 Lnet/minecraft/class_757;
      // 485: invokestatic net/minecraft/class_757.method_19418 ()Lnet/minecraft/class_4184;
      // 488: astore 0
      // 489: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 48c: checkcast net/minecraft/class_310
      // 48f: getfield net/minecraft/class_310.field_1705 Lnet/minecraft/class_329;
      // 492: invokestatic net/minecraft/class_329.method_53531 ()Lnet/minecraft/class_340;
      // 495: aload 0
      // 496: checkcast net/minecraft/class_4184
      // 499: invokestatic net/minecraft/class_340.method_67545 (Lnet/minecraft/class_4184;)V
      // 49c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 49f: checkcast net/minecraft/class_310
      // 4a2: getfield net/minecraft/class_310.field_1690 Lnet/minecraft/class_315;
      // 4a5: invokestatic net/minecraft/class_315.method_42565 ()Lnet/minecraft/class_7172;
      // 4a8: invokestatic net/minecraft/class_7172.method_41753 ()Ljava/lang/Object;
      // 4ab: getstatic net/minecraft/class_4061.field_18152 Lnet/minecraft/class_4061;
      // 4ae: if_acmpne 592
      // 4b1: aload 1
      // 4b2: dup
      // 4b3: invokestatic net/minecraft/class_332.method_51421 ()I
      // 4b6: bipush 2
      // 4b7: bipush 1
      // 4b8: dup
      // 4b9: pop2
      // 4ba: idiv
      // 4bb: bipush 8
      // 4bd: bipush 1
      // 4be: dup
      // 4bf: pop2
      // 4c0: isub
      // 4c1: istore 0
      // 4c2: aload 4
      // 4c4: ifnull 53c
      // 4c7: invokestatic net/minecraft/class_332.method_51443 ()I
      // 4ca: bipush 2
      // 4cb: bipush 1
      // 4cc: dup
      // 4cd: pop2
      // 4ce: idiv
      // 4cf: bipush 4
      // 4d0: bipush 1
      // 4d1: dup
      // 4d2: pop2
      // 4d3: iadd
      // 4d4: aload 5
      // 4d6: checkcast org/rusherhack/client/impl/Module_F4C8D7
      // 4d9: getfield org/rusherhack/client/impl/Module_F4C8D7.Ȇ Lorg/rusherhack/core/setting/NumberSetting;
      // 4dc: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 4df: checkcast java/lang/Float
      // 4e2: invokestatic java/lang/Float.floatValue ()F
      // 4e5: fload 6
      // 4e7: fadd
      // 4e8: f2i
      // 4e9: iadd
      // 4ea: istore 9
      // 4ec: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 4ef: checkcast net/minecraft/class_310
      // 4f2: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 4f5: fconst_0
      // 4f6: invokestatic net/minecraft/class_746.method_7261 (F)F
      // 4f9: dup
      // 4fa: fstore 8
      // 4fc: fconst_1
      // 4fd: fcmpg
      // 4fe: ifge 592
      // 501: aload 1
      // 502: dup
      // 503: getstatic net/minecraft/class_10799.field_56890 Lcom/mojang/blaze3d/pipeline/RenderPipeline;
      // 506: getstatic net/minecraft/class_329.field_45306 Lnet/minecraft/class_2960;
      // 509: iload 0
      // 50a: iload 9
      // 50c: bipush 16
      // 50e: bipush 1
      // 50f: dup
      // 510: pop2
      // 511: bipush 4
      // 512: bipush 1
      // 513: dup
      // 514: pop2
      // 515: istore 14
      // 517: istore 15
      // 519: istore 16
      // 51b: astore 17
      // 51d: astore 18
      // 51f: checkcast com/mojang/blaze3d/pipeline/RenderPipeline
      // 522: aload 18
      // 524: checkcast net/minecraft/class_2960
      // 527: aload 17
      // 529: iload 16
      // 52b: iload 15
      // 52d: iload 14
      // 52f: invokestatic net/minecraft/class_332.method_52706 (Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/class_2960;IIII)V
      // 532: goto 53c
      // 535: checkcast net/minecraft/class_151
      // 538: invokestatic org/rusherhack/client/impl/Module_F4C8D7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 53b: athrow
      // 53c: getstatic net/minecraft/class_10799.field_56890 Lcom/mojang/blaze3d/pipeline/RenderPipeline;
      // 53f: getstatic net/minecraft/class_329.field_45307 Lnet/minecraft/class_2960;
      // 542: bipush 16
      // 544: bipush 1
      // 545: dup
      // 546: pop2
      // 547: bipush 4
      // 548: bipush 1
      // 549: dup
      // 54a: pop2
      // 54b: bipush 3
      // 54c: bipush 3
      // 54d: ixor
      // 54e: bipush 1
      // 54f: dup
      // 550: pop2
      // 551: bipush 5
      // 552: bipush 3
      // 553: ishr
      // 554: bipush 1
      // 555: dup
      // 556: pop2
      // 557: iload 0
      // 558: iload 9
      // 55a: fload 8
      // 55c: ldc_w 17.0
      // 55f: fmul
      // 560: f2i
      // 561: bipush 4
      // 562: bipush 1
      // 563: dup
      // 564: pop2
      // 565: istore 19
      // 567: istore 20
      // 569: istore 21
      // 56b: istore 22
      // 56d: istore 23
      // 56f: istore 24
      // 571: istore 25
      // 573: astore 26
      // 575: astore 27
      // 577: checkcast com/mojang/blaze3d/pipeline/RenderPipeline
      // 57a: aload 27
      // 57c: checkcast net/minecraft/class_2960
      // 57f: aload 26
      // 581: iload 25
      // 583: iload 24
      // 585: iload 23
      // 587: iload 22
      // 589: iload 21
      // 58b: iload 20
      // 58d: iload 19
      // 58f: invokestatic net/minecraft/class_332.method_70846 (Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/class_2960;IIIIIIII)V
      // 592: return
   }

   @Override
   public String getMetadata() {
      return EnumSetting.getDisplayValue();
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
