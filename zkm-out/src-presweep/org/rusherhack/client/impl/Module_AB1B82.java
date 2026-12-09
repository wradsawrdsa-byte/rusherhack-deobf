package org.rusherhack.client.impl;

import java.awt.Color;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_151;
import net.minecraft.class_310;
import net.minecraft.class_634;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.render.EventRender2D;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.DrawMode;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.utils.objects.Scrollbar;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.notification.NotificationType;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;

public final class Module_AB1B82 extends ToggleableModule {
   private final BooleanSetting Ͱ;
   private boolean C_045C;
   private final ColorSetting Պ;
   private final BooleanSetting Ȕ;
   private final NumberSetting<Float> C_03CE;
   private final DecimalFormat Module_3A39C1;
   private final BooleanSetting Rusherhack$53;
   private static final Map e = new HashMap(13);

   @Override
   public boolean isListening() {
      String var3 = Module_A8CD24.i();
      boolean var10000 = super.isListening();
      if (var3 == null) {
         if (var10000) {
            class_310 var4 = Globals.mc;
            boolean var10001 = class_310.method_1542();
            if (var3 != null) {
               return (boolean)var4;
            }

            if (!var10001) {
               int var10003 = 5 >> 2;
               return (5 >> 2 != 0);
            }
         }

         var10000 = false;
         boolean var10002 = true;
      }

      return var10000;
   }

   @Subscribe
   private void ǭ(EventRender2D param1) {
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
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:47)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:327)
      //
      // Bytecode:
      // 000: invokestatic org/rusherhack/client/impl/Module_A8CD24.i ()Ljava/lang/String;
      // 003: astore 4
      // 005: aload 0
      // 006: astore 7
      // 008: invokestatic java/lang/System.currentTimeMillis ()J
      // 00b: getstatic org/rusherhack/client/impl/C_023F.ѣ Lorg/rusherhack/client/impl/C_023F;
      // 00e: invokestatic org/rusherhack/client/impl/C_023F.getLastUpdate ()J
      // 011: lsub
      // 012: dup2
      // 013: lstore 5
      // 015: l2f
      // 016: aload 7
      // 018: checkcast org/rusherhack/client/impl/Module_AB1B82
      // 01b: getfield org/rusherhack/client/impl/Module_AB1B82.C_03CE Lorg/rusherhack/core/setting/NumberSetting;
      // 01e: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 021: checkcast java/lang/Float
      // 024: invokestatic java/lang/Float.floatValue ()F
      // 027: ldc 1000.0
      // 029: fmul
      // 02a: fcmpg
      // 02b: aload 4
      // 02d: ifnonnull 0d2
      // 030: ifge 0c1
      // 033: goto 03d
      // 036: checkcast net/minecraft/class_151
      // 039: invokestatic org/rusherhack/client/impl/Module_AB1B82.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 03c: athrow
      // 03d: aload 7
      // 03f: aload 4
      // 041: ifnonnull 0b0
      // 044: goto 04e
      // 047: checkcast net/minecraft/class_151
      // 04a: invokestatic org/rusherhack/client/impl/Module_AB1B82.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 04d: athrow
      // 04e: checkcast org/rusherhack/client/impl/Module_AB1B82
      // 051: getfield org/rusherhack/client/impl/Module_AB1B82.Ȕ Lorg/rusherhack/core/setting/BooleanSetting;
      // 054: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 057: checkcast java/lang/Boolean
      // 05a: invokestatic java/lang/Boolean.booleanValue ()Z
      // 05d: ifeq 0ae
      // 060: goto 06a
      // 063: checkcast net/minecraft/class_151
      // 066: invokestatic org/rusherhack/client/impl/Module_AB1B82.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 069: athrow
      // 06a: aload 7
      // 06c: aload 4
      // 06e: ifnonnull 0b0
      // 071: goto 07b
      // 074: checkcast net/minecraft/class_151
      // 077: invokestatic org/rusherhack/client/impl/Module_AB1B82.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 07a: athrow
      // 07b: checkcast org/rusherhack/client/impl/Module_AB1B82
      // 07e: getfield org/rusherhack/client/impl/Module_AB1B82.C_045C Z
      // 081: ifeq 0ae
      // 084: goto 08e
      // 087: checkcast net/minecraft/class_151
      // 08a: invokestatic org/rusherhack/client/impl/Module_AB1B82.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 08d: athrow
      // 08e: aload 7
      // 090: bipush 3
      // 091: bipush 4
      // 092: iand
      // 093: bipush 1
      // 094: dup
      // 095: pop2
      // 096: ldc "Taurbv'mt$ik'hhj`au$ke`cnj`"
      // 098: checkcast java/lang/String
      // 09b: invokestatic org/rusherhack/client/api/render/DrawMode.$ (Ljava/lang/String;)Ljava/lang/String;
      // 09e: checkcast java/lang/String
      // 0a1: invokestatic org/rusherhack/client/impl/Module_AB1B82.Rusherhack$88 (ZLjava/lang/String;)V
      // 0a4: goto 0ae
      // 0a7: checkcast net/minecraft/class_151
      // 0aa: invokestatic org/rusherhack/client/impl/Module_AB1B82.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ad: athrow
      // 0ae: aload 7
      // 0b0: bipush 3
      // 0b1: bipush 3
      // 0b2: ixor
      // 0b3: bipush 1
      // 0b4: dup
      // 0b5: pop2
      // 0b6: istore 13
      // 0b8: checkcast org/rusherhack/client/impl/Module_AB1B82
      // 0bb: iload 13
      // 0bd: putfield org/rusherhack/client/impl/Module_AB1B82.C_045C Z
      // 0c0: return
      // 0c1: aload 7
      // 0c3: checkcast org/rusherhack/client/impl/Module_AB1B82
      // 0c6: getfield org/rusherhack/client/impl/Module_AB1B82.Ȕ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0c9: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0cc: checkcast java/lang/Boolean
      // 0cf: invokestatic java/lang/Boolean.booleanValue ()Z
      // 0d2: aload 4
      // 0d4: ifnonnull 14a
      // 0d7: ifeq 128
      // 0da: goto 0e4
      // 0dd: checkcast net/minecraft/class_151
      // 0e0: invokestatic org/rusherhack/client/impl/Module_AB1B82.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e3: athrow
      // 0e4: aload 7
      // 0e6: checkcast org/rusherhack/client/impl/Module_AB1B82
      // 0e9: getfield org/rusherhack/client/impl/Module_AB1B82.C_045C Z
      // 0ec: aload 4
      // 0ee: ifnonnull 14a
      // 0f1: goto 0fb
      // 0f4: checkcast net/minecraft/class_151
      // 0f7: invokestatic org/rusherhack/client/impl/Module_AB1B82.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0fa: athrow
      // 0fb: ifne 128
      // 0fe: goto 108
      // 101: checkcast net/minecraft/class_151
      // 104: invokestatic org/rusherhack/client/impl/Module_AB1B82.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 107: athrow
      // 108: aload 7
      // 10a: bipush 3
      // 10b: bipush 5
      // 10c: iand
      // 10d: dup
      // 10e: dup
      // 10f: pop2
      // 110: ldc "\u001dY<J+NnT/OnO:]<H+XnP/[)U ["
      // 112: checkcast java/lang/String
      // 115: invokestatic org/rusherhack/client/api/utils/objects/Scrollbar.$ (Ljava/lang/String;)Ljava/lang/String;
      // 118: checkcast java/lang/String
      // 11b: invokestatic org/rusherhack/client/impl/Module_AB1B82.Rusherhack$88 (ZLjava/lang/String;)V
      // 11e: goto 128
      // 121: checkcast net/minecraft/class_151
      // 124: invokestatic org/rusherhack/client/impl/Module_AB1B82.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 127: athrow
      // 128: aload 7
      // 12a: dup
      // 12b: bipush 3
      // 12c: bipush 1
      // 12d: ishr
      // 12e: dup
      // 12f: dup
      // 130: pop2
      // 131: istore 14
      // 133: checkcast org/rusherhack/client/impl/Module_AB1B82
      // 136: iload 14
      // 138: putfield org/rusherhack/client/impl/Module_AB1B82.C_045C Z
      // 13b: checkcast org/rusherhack/client/impl/Module_AB1B82
      // 13e: getfield org/rusherhack/client/impl/Module_AB1B82.Ͱ Lorg/rusherhack/core/setting/BooleanSetting;
      // 141: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 144: checkcast java/lang/Boolean
      // 147: invokestatic java/lang/Boolean.booleanValue ()Z
      // 14a: ifne 14e
      // 14d: return
      // 14e: invokestatic org/rusherhack/client/api/RusherHackAPI.fonts ()Lorg/rusherhack/client/api/system/Fonts;
      // 151: invokestatic org/rusherhack/client/api/system/Fonts.getHudFontRenderer ()Lorg/rusherhack/client/api/render/font/IFontRenderer;
      // 154: astore 0
      // 155: aload 7
      // 157: checkcast org/rusherhack/client/impl/Module_AB1B82
      // 15a: getfield org/rusherhack/client/impl/Module_AB1B82.Module_3A39C1 Ljava/text/DecimalFormat;
      // 15d: lload 5
      // 15f: l2d
      // 160: ldc2_w 1000.0
      // 163: ddiv
      // 164: invokestatic java/text/DecimalFormat.format (D)Ljava/lang/String;
      // 167: ldc "Server has been lagging for "
      // 169: swap
      // 16a: ldc " seconds"
      // 16c: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001" ]
      // 171: astore 8
      // 173: lload 5
      // 175: l2f
      // 176: aload 7
      // 178: checkcast org/rusherhack/client/impl/Module_AB1B82
      // 17b: getfield org/rusherhack/client/impl/Module_AB1B82.C_03CE Lorg/rusherhack/core/setting/NumberSetting;
      // 17e: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 181: checkcast java/lang/Float
      // 184: invokestatic java/lang/Float.floatValue ()F
      // 187: ldc 1000.0
      // 189: fmul
      // 18a: fsub
      // 18b: ldc 500.0
      // 18d: invokestatic java/lang/Math.min (FF)F
      // 190: f2d
      // 191: ldc2_w 500.0
      // 194: ddiv
      // 195: ldc2_w 10.0
      // 198: dmul
      // 199: dstore 5
      // 19b: aload 8
      // 19d: aload 1
      // 19e: aload 0
      // 19f: dup_x2
      // 1a0: aload 1
      // 1a1: invokestatic org/rusherhack/client/api/events/render/EventRender2D.getGraphics ()Lnet/minecraft/class_332;
      // 1a4: checkcast net/minecraft/class_332
      // 1a7: invokestatic org/rusherhack/client/api/render/font/IFontRenderer.begin (Lnet/minecraft/class_332;)V
      // 1aa: invokestatic org/rusherhack/client/api/events/render/EventRender2D.getGraphics ()Lnet/minecraft/class_332;
      // 1ad: invokestatic net/minecraft/class_332.method_51421 ()I
      // 1b0: i2f
      // 1b1: fconst_2
      // 1b2: fdiv
      // 1b3: f2d
      // 1b4: aload 0
      // 1b5: aload 8
      // 1b7: checkcast java/lang/String
      // 1ba: invokestatic org/rusherhack/client/api/render/font/IFontRenderer.getStringWidth (Ljava/lang/String;)D
      // 1bd: ldc2_w 2.0
      // 1c0: ddiv
      // 1c1: dsub
      // 1c2: d2f
      // 1c3: f2d
      // 1c4: dload 5
      // 1c6: aload 7
      // 1c8: checkcast org/rusherhack/client/impl/Module_AB1B82
      // 1cb: getfield org/rusherhack/client/impl/Module_AB1B82.Պ Lorg/rusherhack/client/api/setting/ColorSetting;
      // 1ce: invokestatic org/rusherhack/client/api/setting/ColorSetting.getValueRGB ()I
      // 1d1: dstore 15
      // 1d3: dstore 17
      // 1d5: astore 19
      // 1d7: checkcast java/lang/String
      // 1da: aload 19
      // 1dc: dload 17
      // 1de: dload 15
      // 1e0: invokestatic org/rusherhack/client/api/render/font/IFontRenderer.drawString (Ljava/lang/String;DDI)D
      // 1e3: aload 0
      // 1e4: invokestatic org/rusherhack/client/api/render/font/IFontRenderer.end ()V
      // 1e7: pop2
      // 1e8: return
   }

   private void Rusherhack$88(boolean var1, String var2) {
      String var5 = Module_A8CD24.i();
      String var12 = var2;
      Module_AB1B82 var13 = this;
      if (var5 == null) {
         Boolean var10001 = (Boolean)Setting.getValue();
         if (Boolean.booleanValue()) {
            NotificationType var10003;
            String var10004;
            if (var1) {
               var10003 = NotificationType.WARNING;
               var10004 = var12;
            } else {
               var10003 = NotificationType.INFO;
               var10004 = var12;
            }

            int var10 = var13.Ȕ.hashCode();
            String var11 = var10004;
            Module.sendNotification(var10003, var11, var10);
            return;
         }

         class_634.method_45729(var12);
      }
   }

   public Module_AB1B82() {
      int var10002 = 2 & 5;
      super(Scrollbar.$("p/[\nY:Y-H!N"), DrawMode.$("Wvnjsw'e'ibwte`a'mi$dlfp(ki$tguabj'soai$slb$taurbv'mt$ke`cnj`"), ModuleCategory.CHAT);
      this.C_03CE = new NumberSetting<>(Scrollbar.$("x+P/E"), 1.5F, 0.0F, 5.0F);
      String var10010 = DrawMode.$("Vbjcau");
      String var10011 = Scrollbar.$("\nN/K=\u001c:Y6HnS \u001c7S;NnO-N+Y \u001c9T+RnH&YnO+N8Y<\u001c'OnP/[)U [");
      int var10014 = 3 & 5;
      this.Ͱ = new BooleanSetting(var10010, var10011, true & true);
      this.Պ = new ColorSetting(DrawMode.$("Dkkku"), Color.WHITE);
      String var10008 = Scrollbar.$("\u0000S:U(U-]:U!R");
      int var10009 = 5 >> 3;
      boolean var18 = true;
      this.Ȕ = new BooleanSetting(var10008, Boolean.valueOf((var10009 != 0)));
      String var10007 = DrawMode.$("Gkmbjswn`b");
      int var17 = 5 >> 2;
      this.Rusherhack$53 = new BooleanSetting(var10007, Boolean.valueOf((5 >> 2 != 0)));
      this.Module_3A39C1 = new DecimalFormat(Scrollbar.$("\u001f`\u001f"));
      int var10004 = 1;
      int var7 = var10002;
      this.C_045C = (var7 != 0);
      int var10003 = 2 ^ 3;
      Setting[] var10001 = new Setting[2 ^ 3];
      int var9 = 1;
      var9 = 5 >> 3;
      boolean var10005 = true;
      var10001[var9] = this.Պ;
      Setting.addSubSettings(var10001);
      var10004 = true;
      Setting[] var8 = new Setting[4];
      var10004 = true;
      var10004 = 5 >> 3;
      int var10006 = 1;
      var8[var10004] = this.C_03CE;
      var10006 = 4 ^ 5;
      var8[4 ^ 5] = this.Ͱ;
      boolean var15 = true;
      var8[2] = this.Ȕ;
      var15 = true;
      var8[3] = this.Rusherhack$53;
      Module.registerSettings(var8);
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
