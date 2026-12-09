package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;

public final class Module_B413A4 extends ToggleableModule {
   private float ĭ;
   private final NumberSetting<Float> Module_DF8A46;
   private final BooleanSetting ѹ;
   private final NumberSetting<Float> Rusherhack$54;
   private final EnumSetting<C_02B0> C_0573 = new EnumSetting<>(org.rusherhack.client.impl.RusherhackImpl38.U("\u007f~Q"), C_02B0.JITTER);
   private float Rusherhack$284;
   private final NumberSetting<Float> Բ;
   private final EnumSetting<C_0236> Ѩ = new EnumSetting<>(org.rusherhack.client.impl.render.RenderImpl7.C_022D("Oyksw"), C_0236.DOWN);
   private static final long a = 127589864812709L;
   private static final Map e = new HashMap(13);
   private static final long f;

   @Subscribe(priority = 50)
   public void C_04A7(EventUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.modules.decompiler.exps.Exprent.getAllExprents()" because "exprent" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:255)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:256)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:147)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:47)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:440)
      //
      // Bytecode:
      // 000: invokestatic org/rusherhack/client/impl/RusherhackImpl33.RusherhackImpl10 ()I
      // 003: istore 4
      // 005: aload 0
      // 006: aload 1
      // 007: astore 0
      // 008: astore 1
      // 009: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 00c: checkcast net/minecraft/class_310
      // 00f: getfield net/minecraft/class_310.field_1690 Lnet/minecraft/class_315;
      // 012: checkcast net/minecraft/class_315
      // 015: getfield net/minecraft/class_315.field_1886 Lnet/minecraft/class_304;
      // 018: invokestatic net/minecraft/class_304.method_1434 ()Z
      // 01b: iload 4
      // 01d: ifne 058
      // 020: ifne 05b
      // 023: goto 02d
      // 026: checkcast java/lang/MatchException
      // 029: invokestatic org/rusherhack/client/impl/Module_B413A4.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 02c: athrow
      // 02d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 030: checkcast net/minecraft/class_310
      // 033: getfield net/minecraft/class_310.field_1690 Lnet/minecraft/class_315;
      // 036: checkcast net/minecraft/class_315
      // 039: getfield net/minecraft/class_315.field_1904 Lnet/minecraft/class_304;
      // 03c: iload 4
      // 03e: ifne 075
      // 041: goto 04b
      // 044: checkcast java/lang/MatchException
      // 047: invokestatic org/rusherhack/client/impl/Module_B413A4.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 04a: athrow
      // 04b: invokestatic net/minecraft/class_304.method_1434 ()Z
      // 04e: goto 058
      // 051: checkcast java/lang/MatchException
      // 054: invokestatic org/rusherhack/client/impl/Module_B413A4.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 057: athrow
      // 058: ifeq 05c
      // 05b: return
      // 05c: aload 1
      // 05d: iload 4
      // 05f: ifne 0ad
      // 062: checkcast org/rusherhack/client/impl/Module_B413A4
      // 065: getfield org/rusherhack/client/impl/Module_B413A4.C_0573 Lorg/rusherhack/core/setting/EnumSetting;
      // 068: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 06b: goto 075
      // 06e: checkcast java/lang/MatchException
      // 071: invokestatic org/rusherhack/client/impl/Module_B413A4.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 074: athrow
      // 075: getstatic org/rusherhack/client/impl/C_02B0.OFF Lorg/rusherhack/client/impl/C_02B0;
      // 078: if_acmpne 0ac
      // 07b: aload 1
      // 07c: iload 4
      // 07e: ifne 0ad
      // 081: goto 08b
      // 084: checkcast java/lang/MatchException
      // 087: invokestatic org/rusherhack/client/impl/Module_B413A4.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 08a: athrow
      // 08b: checkcast org/rusherhack/client/impl/Module_B413A4
      // 08e: getfield org/rusherhack/client/impl/Module_B413A4.Ѩ Lorg/rusherhack/core/setting/EnumSetting;
      // 091: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 094: getstatic org/rusherhack/client/impl/C_0236.OFF Lorg/rusherhack/client/impl/C_0236;
      // 097: if_acmpne 0ac
      // 09a: goto 0a4
      // 09d: checkcast java/lang/MatchException
      // 0a0: invokestatic org/rusherhack/client/impl/Module_B413A4.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0a3: athrow
      // 0a4: return
      // 0a5: checkcast java/lang/MatchException
      // 0a8: invokestatic org/rusherhack/client/impl/Module_B413A4.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0ab: athrow
      // 0ac: aload 1
      // 0ad: dup
      // 0ae: checkcast org/rusherhack/client/impl/Module_B413A4
      // 0b1: getfield org/rusherhack/client/impl/Module_B413A4.C_0573 Lorg/rusherhack/core/setting/EnumSetting;
      // 0b4: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0b7: checkcast org/rusherhack/client/impl/C_02B0
      // 0ba: invokestatic org/rusherhack/client/impl/C_02B0.ordinal ()I
      // 0bd: tableswitch 39 0 5 75 56 104 132 145 166
      // 0e4: new java/lang/MatchException
      // 0e7: dup
      // 0e8: aconst_null
      // 0e9: dup
      // 0ea: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 0ed: athrow
      // 0ee: checkcast java/lang/MatchException
      // 0f1: invokestatic org/rusherhack/client/impl/Module_B413A4.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0f4: athrow
      // 0f5: aload 1
      // 0f6: checkcast org/rusherhack/client/impl/Module_B413A4
      // 0f9: getfield org/rusherhack/client/impl/Module_B413A4.Module_DF8A46 Lorg/rusherhack/core/setting/NumberSetting;
      // 0fc: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0ff: checkcast java/lang/Float
      // 102: invokestatic java/lang/Float.floatValue ()F
      // 105: goto 16f
      // 108: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 10b: bipush 0
      // 10c: ifne 160
      // 10f: checkcast net/minecraft/class_310
      // 112: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 115: invokestatic net/minecraft/class_746.method_36454 ()F
      // 118: ldc 180.0
      // 11a: fadd
      // 11b: goto 16f
      // 11e: checkcast java/lang/MatchException
      // 121: invokestatic org/rusherhack/client/impl/Module_B413A4.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 124: athrow
      // 125: aload 1
      // 126: dup
      // 127: checkcast org/rusherhack/client/impl/Module_B413A4
      // 12a: getfield org/rusherhack/client/impl/Module_B413A4.ĭ F
      // 12d: swap
      // 12e: checkcast org/rusherhack/client/impl/Module_B413A4
      // 131: getfield org/rusherhack/client/impl/Module_B413A4.Բ Lorg/rusherhack/core/setting/NumberSetting;
      // 134: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 137: checkcast java/lang/Float
      // 13a: invokestatic java/lang/Float.floatValue ()F
      // 13d: fadd
      // 13e: goto 16f
      // 141: aload 1
      // 142: checkcast org/rusherhack/client/impl/Module_B413A4
      // 145: getfield org/rusherhack/client/impl/Module_B413A4.ĭ F
      // 148: ldc 180.0
      // 14a: fadd
      // 14b: goto 16f
      // 14e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 151: checkcast net/minecraft/class_310
      // 154: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 157: invokestatic net/minecraft/class_746.method_36454 ()F
      // 15a: ldc 90.0
      // 15c: fsub
      // 15d: goto 16f
      // 160: goto 10b
      // 163: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 166: checkcast net/minecraft/class_310
      // 169: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 16c: invokestatic net/minecraft/class_746.method_36454 ()F
      // 16f: fstore 9
      // 171: checkcast org/rusherhack/client/impl/Module_B413A4
      // 174: fload 9
      // 176: putfield org/rusherhack/client/impl/Module_B413A4.ĭ F
      // 179: aload 1
      // 17a: dup
      // 17b: checkcast org/rusherhack/client/impl/Module_B413A4
      // 17e: getfield org/rusherhack/client/impl/Module_B413A4.Ѩ Lorg/rusherhack/core/setting/EnumSetting;
      // 181: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 184: checkcast org/rusherhack/client/impl/C_0236
      // 187: invokestatic org/rusherhack/client/impl/C_0236.ordinal ()I
      // 18a: tableswitch 38 0 5 55 85 103 108 113 156
      // 1b0: new java/lang/MatchException
      // 1b3: dup
      // 1b4: aconst_null
      // 1b5: dup
      // 1b6: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 1b9: athrow
      // 1ba: checkcast java/lang/MatchException
      // 1bd: invokestatic org/rusherhack/client/impl/Module_B413A4.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1c0: athrow
      // 1c1: aload 1
      // 1c2: bipush 0
      // 1c3: ifne 223
      // 1c6: checkcast org/rusherhack/client/impl/Module_B413A4
      // 1c9: getfield org/rusherhack/client/impl/Module_B413A4.Rusherhack$54 Lorg/rusherhack/core/setting/NumberSetting;
      // 1cc: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1cf: checkcast java/lang/Float
      // 1d2: invokestatic java/lang/Float.floatValue ()F
      // 1d5: goto 232
      // 1d8: checkcast java/lang/MatchException
      // 1db: invokestatic org/rusherhack/client/impl/Module_B413A4.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1de: athrow
      // 1df: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1e2: checkcast net/minecraft/class_310
      // 1e5: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 1e8: invokestatic net/minecraft/class_746.method_36455 ()F
      // 1eb: ldc 180.0
      // 1ed: fadd
      // 1ee: goto 232
      // 1f1: ldc 90.0
      // 1f3: goto 232
      // 1f6: ldc -90.0
      // 1f8: goto 232
      // 1fb: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1fe: checkcast net/minecraft/class_310
      // 201: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 204: checkcast net/minecraft/class_746
      // 207: getfield net/minecraft/class_746.field_6012 I
      // 20a: bipush 2
      // 20b: bipush 1
      // 20c: dup
      // 20d: pop2
      // 20e: irem
      // 20f: ifne 21e
      // 212: ldc 90.0
      // 214: goto 232
      // 217: checkcast java/lang/MatchException
      // 21a: invokestatic org/rusherhack/client/impl/Module_B413A4.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 21d: athrow
      // 21e: ldc -45.0
      // 220: goto 232
      // 223: goto 1c2
      // 226: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 229: checkcast net/minecraft/class_310
      // 22c: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 22f: invokestatic net/minecraft/class_746.method_36455 ()F
      // 232: fstore 10
      // 234: checkcast org/rusherhack/client/impl/Module_B413A4
      // 237: fload 10
      // 239: putfield org/rusherhack/client/impl/Module_B413A4.Rusherhack$284 F
      // 23c: iload 4
      // 23e: ifne 296
      // 241: aload 1
      // 242: checkcast org/rusherhack/client/impl/Module_B413A4
      // 245: getfield org/rusherhack/client/impl/Module_B413A4.ѹ Lorg/rusherhack/core/setting/BooleanSetting;
      // 248: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 24b: checkcast java/lang/Boolean
      // 24e: invokestatic java/lang/Boolean.booleanValue ()Z
      // 251: ifeq 281
      // 254: goto 25e
      // 257: checkcast java/lang/MatchException
      // 25a: invokestatic org/rusherhack/client/impl/Module_B413A4.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 25d: athrow
      // 25e: aload 1
      // 25f: dup
      // 260: checkcast org/rusherhack/client/impl/Module_B413A4
      // 263: getfield org/rusherhack/client/impl/Module_B413A4.Rusherhack$284 F
      // 266: ldc -90.0
      // 268: ldc 90.0
      // 26a: invokestatic net/minecraft/class_3532.method_15363 (FFF)F
      // 26d: fstore 11
      // 26f: checkcast org/rusherhack/client/impl/Module_B413A4
      // 272: fload 11
      // 274: putfield org/rusherhack/client/impl/Module_B413A4.Rusherhack$284 F
      // 277: goto 281
      // 27a: checkcast java/lang/MatchException
      // 27d: invokestatic org/rusherhack/client/impl/Module_B413A4.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 280: athrow
      // 281: invokestatic org/rusherhack/client/api/RusherHackAPI.getRotationManager ()Lorg/rusherhack/client/api/system/IRotationManager;
      // 284: aload 1
      // 285: dup
      // 286: checkcast org/rusherhack/client/impl/Module_B413A4
      // 289: getfield org/rusherhack/client/impl/Module_B413A4.ĭ F
      // 28c: swap
      // 28d: checkcast org/rusherhack/client/impl/Module_B413A4
      // 290: getfield org/rusherhack/client/impl/Module_B413A4.Rusherhack$284 F
      // 293: invokestatic org/rusherhack/client/api/system/IRotationManager.updateRotation (FF)V
      // 296: return
   }

   public Module_B413A4() {
      super(org.rusherhack.client.impl.RusherhackImpl38.U("gqRvgvK"), org.rusherhack.client.impl.render.RenderImpl7.C_022D("]~{zc?ipe?|p\u007ft0|b~jf"), ModuleCategory.MISC);
      (new NumberSetting<Float>(org.rusherhack.client.impl.RusherhackImpl38.U("uoOquoCzB"), 5.0F, -30.0F, 30.0F)).Բ = NumberSetting.setVisibility(() -> {
         if (Setting.getValue() == C_02B0.SPIN) {
            int var1x = 2 ^ 3;
            return true ^ true;
         } else {
            boolean var10003 = true;
            return false;
         }
      });
      (new NumberSetting<Float>(org.rusherhack.client.impl.render.RenderImpl7.C_022D("\\eldp}Fqh"), 180.0F, 0.0F, 360.0F)).Module_DF8A46 = NumberSetting.setVisibility(() -> {
         if (Setting.getValue() == C_02B0.CUSTOM) {
            int var1x = 3 & 5;
            return true & true;
         } else {
            boolean var10003 = true;
            return false;
         }
      });
      (new NumberSetting<Float>(org.rusherhack.client.impl.RusherhackImpl38.U("ejUkIrvvR|N"), -90.0F, 0.0F, 90.0F)).Rusherhack$54 = NumberSetting.setVisibility(() -> {
         if (Setting.getValue() == C_0236.CUSTOM) {
            int var1x = 4 ^ 5;
            return true ^ true;
         } else {
            boolean var10003 = true;
            return false;
         }
      });
      String var10005 = org.rusherhack.client.impl.render.RenderImpl7.C_022D("\"}\"k");
      int var10008 = 3 >> 1;
      (new BooleanSetting(var10005, Boolean.valueOf((3 >> 1 != 0)))).ѹ = BooleanSetting.setVisibility(() -> {
         if (Setting.getValue() != C_0236.OFF) {
            int var1x = 4 ^ 5;
            return true ^ true;
         } else {
            boolean var10003 = true;
            return false;
         }
      });
      int var1 = (int)f;
      int var10007 = 1;
      Setting[] var2 = new Setting[var1];
      var10007 = true;
      var10007 = 5 >> 3;
      int var10009 = 1;
      var2[var10007] = this.C_0573;
      var10009 = 3 & 5;
      var2[3 & 5] = this.Ѩ;
      boolean var6 = true;
      var2[2] = this.Բ;
      var6 = true;
      var2[3] = this.Module_DF8A46;
      var6 = true;
      var2[4] = this.Rusherhack$54;
      var6 = true;
      var2[5] = this.ѹ;
      Module.registerSettings(var2);
   }

   static {
      long var5 = a ^ 63787376224501L;
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = -259219396295663668L;
      int var4 = (int)var0.doFinal(new byte[]{(byte)(var2 >>> 56), (byte)(var2 >>> 48), (byte)(var2 >>> 40), (byte)(var2 >>> 32), (byte)(var2 >>> 24), (byte)(var2 >>> 16), (byte)(var2 >>> 8), (byte)var2});
      long var7 = (((Object[])var4)[0] & 255L) << 56 | (((Object[])var4)[1] & 255L) << 48 | (((Object[])var4)[2] & 255L) << 40 | (((Object[])var4)[3] & 255L) << 32 | (((Object[])var4)[4] & 255L) << 24 | (((Object[])var4)[5] & 255L) << 16 | (((Object[])var4)[6] & 255L) << 8 | ((Object[])var4)[7] & 255L;
      int var10001 = -1;
      f = var7;
   }

   private static MatchException a(MatchException var0) {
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
