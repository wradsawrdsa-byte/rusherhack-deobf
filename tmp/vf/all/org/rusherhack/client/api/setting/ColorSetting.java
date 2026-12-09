package org.rusherhack.client.api.setting;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public class ColorSetting extends Setting<Color> {
   private ColorSetting$RainbowMode ȇ;
   private boolean э;
   private int ҁ;
   private boolean Ё;
   private boolean Ά;
   private boolean Ȩ;
   private boolean ʆ;
   private static String Ŭ;
   private static final long b = C_D10D50.a(2908021286771670863L, -983815462624009249L, MethodHandles.lookup().lookupClass()).a(259905243155126L);
   private static final String[] c;
   private static final String[] h;
   private static final Map i = new HashMap(13);
   private static final long j;
   private static final Object[] k = new Object[85];
   private static final String[] l = new String[85];

   public float getSaturation() {
      long var1 = b ^ 8638130200550L;
      long var10001 = 1002018820346412295L;
      int var10000 = this.getRed();
      long var10002 = 1007820816579452234L;
      int var4 = this.getGreen();
      long var10003 = 1005963607371535931L;
      float[] var3 = c<"à">(var10000, var4, this.getBlue(), null, 1006800694270050664L, var1);
      int var5 = 4 ^ 5;
      return var3[4 ^ 5];
   }

   public float getBrightness() {
      long var1 = b ^ 104063411119603L;
      long var10001 = -580195033177061614L;
      int var10000 = this.getRed();
      long var10002 = -582892004262828193L;
      int var4 = this.getGreen();
      long var10003 = -585256930481525714L;
      float[] var3 = c<"à">(var10000, var4, this.getBlue(), null, -581660773569479811L, var1);
      boolean var5 = true;
      return var3[2];
   }

   public int getValueRGB() {
      long var1 = b ^ 109841983833432L;
      long var10001 = 1678686142348732098L;
      Color var10000 = this.getValue();
      var10001 = 1684140089441846556L;
      return var10000.getRGB();
   }

   public void setRainbowOffset(int var1) {
      long var2 = b ^ 84444851159939L;
      long var10002 = -3343414331392760108L;
      this.ҁ = var1;
   }

   public float getHue() {
      long var1 = b ^ 59551049507207L;
      long var10001 = 8324573218350859110L;
      int var10000 = this.getRed();
      long var10002 = 8330900935895032619L;
      int var4 = this.getGreen();
      long var10003 = 8328518419403090010L;
      float[] var3 = c<"à">(var10000, var4, this.getBlue(), null, 8329950772009451273L, var1);
      int var5 = 5 >> 3;
      boolean var6 = true;
      return var3[var5];
   }

   public ColorSetting setRainbowAllowed(boolean var1) {
      long var2 = b ^ 47222908686361L;
      long var10003 = 152208454821404844L;
      this.Ё = var1;
      return this;
   }

   public int getAlpha() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/setting/ColorSetting.b J
      // 03: ldc2_w 66035019534460
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 4789695013096387929
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/api/setting/ColorSetting.ʚ ()Ljava/lang/String;
      // 11: astore 3
      // 12: aload 0
      // 13: ldc2_w 4782876540774087905
      // 16: lload 1
      // 17: pop2
      // 18: pop2
      // 19: invokevirtual org/rusherhack/client/api/setting/ColorSetting.isAlphaAllowed ()Z
      // 1c: aload 3
      // 1d: ifnull 58
      // 20: ifeq 51
      // 23: goto 33
      // 26: ldc2_w 4790175681357072559
      // 29: lload 1
      // 2a: pop2
      // 2b: pop2
      // 2c: checkcast net/minecraft/class_151
      // 2f: invokestatic org/rusherhack/client/api/setting/ColorSetting.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 32: athrow
      // 33: aload 0
      // 34: invokespecial org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 37: checkcast java/awt/Color
      // 3a: ldc2_w 4784516926096593012
      // 3d: lload 1
      // 3e: pop2
      // 3f: pop2
      // 40: invokevirtual java/awt/Color.getAlpha ()I
      // 43: ireturn
      // 44: ldc2_w 4790175681357072559
      // 47: lload 1
      // 48: pop2
      // 49: pop2
      // 4a: checkcast net/minecraft/class_151
      // 4d: invokestatic org/rusherhack/client/api/setting/ColorSetting.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 50: athrow
      // 51: getstatic org/rusherhack/client/api/setting/ColorSetting.j J
      // 54: l2i
      // 55: bipush 1
      // 56: dup
      // 57: pop2
      // 58: ireturn
   }

   public void setRed(int var1) {
      long var2 = b ^ 129948271128805L;
      Color var10004 = (Color)super.getValue();
      long var10005 = -6702214075598592822L;
      int var6 = var10004.getGreen();
      Color var7 = (Color)super.getValue();
      long var10006 = -6710107110673400220L;
      int var8 = var7.getBlue();
      long var10007 = -6703735466640007708L;
      Color var10001 = new Color(var1, var6, var8, this.getAlpha());
      long var10002 = -6709860562784719664L;
      this.setValue(var10001);
   }

   public int getRed() {
      long var1 = b ^ 115821115031323L;
      long var10001 = -5978266172421333887L;
      Color var10000 = this.getValue();
      var10001 = -5980760784474886844L;
      return var10000.getRed();
   }

   public boolean isThemeSyncAllowed() {
      long var1 = b ^ 94662367536749L;
      long var10001 = -835367823890446531L;
      return this.э;
   }

   public boolean isAlphaAllowed() {
      long var1 = b ^ 135826332639665L;
      long var10001 = 8334402429776458197L;
      return this.ʆ;
   }

   public ColorSetting setThemeSyncAllowed(boolean var1) {
      long var2 = b ^ 68753701457640L;
      long var10003 = 6696085171130707896L;
      this.э = var1;
      return this;
   }

   public int getRainbowWithOffset(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/setting/ColorSetting.b J
      // 03: ldc2_w 134546353776955
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -342506201261585378
      // 0b: lload 2
      // 0c: invokedynamic à (JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/setting/ColorSetting.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 0
      // 14: iload 1
      // 15: istore 0
      // 16: astore 1
      // 17: aload 1
      // 18: ldc2_w -350806710409023912
      // 1b: lload 2
      // 1c: invokedynamic H (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/setting/ColorSetting.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21: aload 4
      // 23: ifnull 75
      // 26: ifeq 61
      // 29: goto 36
      // 2c: ldc2_w -343019902216539672
      // 2f: lload 2
      // 30: invokedynamic à (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/setting/ColorSetting.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: ldc2_w -351127215198104942
      // 39: lload 2
      // 3a: invokedynamic à (JJ)Lorg/rusherhack/client/api/system/Colors; bsm=org/rusherhack/client/api/setting/ColorSetting.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: ldc2_w -349624123397732767
      // 42: lload 2
      // 43: invokedynamic H (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/setting/ColorSetting; bsm=org/rusherhack/client/api/setting/ColorSetting.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: iload 0
      // 49: ldc2_w -342865993829575263
      // 4c: lload 2
      // 4d: invokedynamic H (Ljava/lang/Object;IJJ)I bsm=org/rusherhack/client/api/setting/ColorSetting.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52: dup
      // 53: pop
      // 54: goto 77
      // 57: ldc2_w -343019902216539672
      // 5a: lload 2
      // 5b: invokedynamic à (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/setting/ColorSetting.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60: athrow
      // 61: ldc2_w -351127215198104942
      // 64: lload 2
      // 65: invokedynamic à (JJ)Lorg/rusherhack/client/api/system/Colors; bsm=org/rusherhack/client/api/setting/ColorSetting.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a: aload 1
      // 6b: iload 0
      // 6c: ldc2_w -348744699866654405
      // 6f: lload 2
      // 70: invokedynamic H (Ljava/lang/Object;Ljava/lang/Object;IJJ)I bsm=org/rusherhack/client/api/setting/ColorSetting.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75: dup
      // 76: pop
      // 77: aload 1
      // 78: ldc2_w -348606290074188742
      // 7b: lload 2
      // 7c: invokedynamic H (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/api/setting/ColorSetting.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 81: ldc2_w -349028982877511481
      // 84: lload 2
      // 85: invokedynamic à (IIJJ)I bsm=org/rusherhack/client/api/setting/ColorSetting.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8a: ireturn
   }

   public void setRainbowMode(ColorSetting$RainbowMode var1) {
      long var2 = b ^ 97937987432550L;
      long var10002 = -2132472275659195390L;
      this.ȇ = var1;
   }

   public boolean isRainbow() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/setting/ColorSetting.b J
      // 03: ldc2_w 85746772171106
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -3790311463498449849
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/api/setting/ColorSetting.ʚ ()Ljava/lang/String;
      // 11: astore 3
      // 12: aload 0
      // 13: ldc2_w -3785107789080879615
      // 16: lload 1
      // 17: pop2
      // 18: pop2
      // 19: invokevirtual org/rusherhack/client/api/setting/ColorSetting.isThemeSync ()Z
      // 1c: aload 3
      // 1d: ifnull 68
      // 20: ifeq 5e
      // 23: goto 33
      // 26: ldc2_w -3790783397509185103
      // 29: lload 1
      // 2a: pop2
      // 2b: pop2
      // 2c: checkcast net/minecraft/class_151
      // 2f: invokestatic org/rusherhack/client/api/setting/ColorSetting.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 32: athrow
      // 33: ldc2_w -3784787258522000693
      // 36: lload 1
      // 37: pop2
      // 38: pop2
      // 39: invokestatic org/rusherhack/client/api/RusherHackAPI.colors ()Lorg/rusherhack/client/api/system/Colors;
      // 3c: ldc2_w -3783915301976754632
      // 3f: lload 1
      // 40: pop2
      // 41: pop2
      // 42: invokeinterface org/rusherhack/client/api/system/Colors.primaryColor ()Lorg/rusherhack/client/api/setting/ColorSetting; 1
      // 47: ldc2_w -3784896320060565140
      // 4a: lload 1
      // 4b: pop2
      // 4c: pop2
      // 4d: invokevirtual org/rusherhack/client/api/setting/ColorSetting.isRainbow ()Z
      // 50: ireturn
      // 51: ldc2_w -3790783397509185103
      // 54: lload 1
      // 55: pop2
      // 56: pop2
      // 57: checkcast net/minecraft/class_151
      // 5a: invokestatic org/rusherhack/client/api/setting/ColorSetting.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5d: athrow
      // 5e: aload 0
      // 5f: ldc2_w -3789876092426835497
      // 62: lload 1
      // 63: pop2
      // 64: pop2
      // 65: getfield org/rusherhack/client/api/setting/ColorSetting.Ё Z
      // 68: aload 3
      // 69: ifnull c8
      // 6c: ifeq c4
      // 6f: goto 7f
      // 72: ldc2_w -3790783397509185103
      // 75: lload 1
      // 76: pop2
      // 77: pop2
      // 78: checkcast net/minecraft/class_151
      // 7b: invokestatic org/rusherhack/client/api/setting/ColorSetting.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 7e: athrow
      // 7f: aload 0
      // 80: ldc2_w -3783241967451391148
      // 83: lload 1
      // 84: pop2
      // 85: pop2
      // 86: getfield org/rusherhack/client/api/setting/ColorSetting.Ȩ Z
      // 89: aload 3
      // 8a: ifnull c8
      // 8d: goto 9d
      // 90: ldc2_w -3790783397509185103
      // 93: lload 1
      // 94: pop2
      // 95: pop2
      // 96: checkcast net/minecraft/class_151
      // 99: invokestatic org/rusherhack/client/api/setting/ColorSetting.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 9c: athrow
      // 9d: ifeq c4
      // a0: goto b0
      // a3: ldc2_w -3790783397509185103
      // a6: lload 1
      // a7: pop2
      // a8: pop2
      // a9: checkcast net/minecraft/class_151
      // ac: invokestatic org/rusherhack/client/api/setting/ColorSetting.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // af: athrow
      // b0: bipush 4
      // b1: bipush 5
      // b2: ixor
      // b3: dup
      // b4: dup
      // b5: pop2
      // b6: ireturn
      // b7: ldc2_w -3790783397509185103
      // ba: lload 1
      // bb: pop2
      // bc: pop2
      // bd: checkcast net/minecraft/class_151
      // c0: invokestatic org/rusherhack/client/api/setting/ColorSetting.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // c3: athrow
      // c4: bipush 0
      // c5: bipush 1
      // c6: dup
      // c7: pop2
      // c8: ireturn
   }

   public boolean isThemeSync() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/setting/ColorSetting.b J
      // 03: ldc2_w 92856664351007
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -929146416309320646
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/api/setting/ColorSetting.ʚ ()Ljava/lang/String;
      // 11: astore 3
      // 12: aload 0
      // 13: ldc2_w -929378660408098737
      // 16: lload 1
      // 17: pop2
      // 18: pop2
      // 19: getfield org/rusherhack/client/api/setting/ColorSetting.э Z
      // 1c: aload 3
      // 1d: ifnull 7c
      // 20: ifeq 78
      // 23: goto 33
      // 26: ldc2_w -929580894478435892
      // 29: lload 1
      // 2a: pop2
      // 2b: pop2
      // 2c: checkcast net/minecraft/class_151
      // 2f: invokestatic org/rusherhack/client/api/setting/ColorSetting.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 32: athrow
      // 33: aload 0
      // 34: ldc2_w -935852757519641007
      // 37: lload 1
      // 38: pop2
      // 39: pop2
      // 3a: getfield org/rusherhack/client/api/setting/ColorSetting.Ά Z
      // 3d: aload 3
      // 3e: ifnull 7c
      // 41: goto 51
      // 44: ldc2_w -929580894478435892
      // 47: lload 1
      // 48: pop2
      // 49: pop2
      // 4a: checkcast net/minecraft/class_151
      // 4d: invokestatic org/rusherhack/client/api/setting/ColorSetting.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 50: athrow
      // 51: ifeq 78
      // 54: goto 64
      // 57: ldc2_w -929580894478435892
      // 5a: lload 1
      // 5b: pop2
      // 5c: pop2
      // 5d: checkcast net/minecraft/class_151
      // 60: invokestatic org/rusherhack/client/api/setting/ColorSetting.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 63: athrow
      // 64: bipush 2
      // 65: bipush 3
      // 66: ixor
      // 67: dup
      // 68: dup
      // 69: pop2
      // 6a: ireturn
      // 6b: ldc2_w -929580894478435892
      // 6e: lload 1
      // 6f: pop2
      // 70: pop2
      // 71: checkcast net/minecraft/class_151
      // 74: invokestatic org/rusherhack/client/api/setting/ColorSetting.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 77: athrow
      // 78: bipush 0
      // 79: bipush 1
      // 7a: dup
      // 7b: pop2
      // 7c: ireturn
   }

   public ColorSetting setDescription(String var1) {
      return (ColorSetting)super.setDescription(var1);
   }

   @Override
   public boolean deserializeValue(JsonElement param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/api/setting/ColorSetting.b J
      // 003: ldc2_w 66625799828284
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 2393780483290928665
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/api/setting/ColorSetting.ʚ ()Ljava/lang/String;
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 0
      // 018: aload 4
      // 01a: ifnull 04e
      // 01d: ldc2_w 2388349086415743928
      // 020: lload 2
      // 021: pop2
      // 022: pop2
      // 023: invokevirtual com/google/gson/JsonElement.isJsonObject ()Z
      // 026: ifne 04d
      // 029: goto 039
      // 02c: ldc2_w 2394261273555545071
      // 02f: lload 2
      // 030: pop2
      // 031: pop2
      // 032: checkcast net/minecraft/class_151
      // 035: invokestatic org/rusherhack/client/api/setting/ColorSetting.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 038: athrow
      // 039: bipush 5
      // 03a: bipush 3
      // 03b: ishr
      // 03c: bipush 1
      // 03d: dup
      // 03e: pop2
      // 03f: ireturn
      // 040: ldc2_w 2394261273555545071
      // 043: lload 2
      // 044: pop2
      // 045: pop2
      // 046: checkcast net/minecraft/class_151
      // 049: invokestatic org/rusherhack/client/api/setting/ColorSetting.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 04c: athrow
      // 04d: aload 0
      // 04e: ldc2_w 2387376626602663346
      // 051: lload 2
      // 052: pop2
      // 053: pop2
      // 054: invokevirtual com/google/gson/JsonElement.getAsJsonObject ()Lcom/google/gson/JsonObject;
      // 057: dup
      // 058: astore 0
      // 059: aload 4
      // 05b: ifnull 0a8
      // 05e: sipush 13755
      // 061: ldc2_w 3557988174519770343
      // 064: lload 2
      // 065: lxor
      // 066: pop2
      // 067: pop
      // 068: ldc_w "rgba"
      // 06b: ldc2_w 2387878462293763647
      // 06e: lload 2
      // 06f: pop2
      // 070: pop2
      // 071: checkcast java/lang/String
      // 074: ldc2_w 2394489971022515640
      // 077: lload 2
      // 078: pop2
      // 079: pop2
      // 07a: checkcast java/lang/String
      // 07d: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 080: ifne 0a7
      // 083: goto 093
      // 086: ldc2_w 2394261273555545071
      // 089: lload 2
      // 08a: pop2
      // 08b: pop2
      // 08c: checkcast net/minecraft/class_151
      // 08f: invokestatic org/rusherhack/client/api/setting/ColorSetting.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 092: athrow
      // 093: bipush 3
      // 094: bipush 3
      // 095: ixor
      // 096: bipush 1
      // 097: dup
      // 098: pop2
      // 099: ireturn
      // 09a: ldc2_w 2394261273555545071
      // 09d: lload 2
      // 09e: pop2
      // 09f: pop2
      // 0a0: checkcast net/minecraft/class_151
      // 0a3: invokestatic org/rusherhack/client/api/setting/ColorSetting.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0a6: athrow
      // 0a7: aload 0
      // 0a8: dup
      // 0a9: sipush 30130
      // 0ac: ldc2_w 2419731083788475618
      // 0af: lload 2
      // 0b0: lxor
      // 0b1: pop2
      // 0b2: pop
      // 0b3: ldc_w "=(-."
      // 0b6: ldc2_w 2387128503641574501
      // 0b9: lload 2
      // 0ba: pop2
      // 0bb: pop2
      // 0bc: checkcast java/lang/String
      // 0bf: ldc2_w 2394731222476680880
      // 0c2: lload 2
      // 0c3: pop2
      // 0c4: pop2
      // 0c5: checkcast java/lang/String
      // 0c8: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 0cb: ldc2_w 2394606369340713315
      // 0ce: lload 2
      // 0cf: pop2
      // 0d0: pop2
      // 0d1: invokevirtual com/google/gson/JsonElement.getAsInt ()I
      // 0d4: istore 5
      // 0d6: new java/awt/Color
      // 0d9: aload 1
      // 0da: dup_x1
      // 0db: dup
      // 0dc: pop2
      // 0dd: dup
      // 0de: iload 5
      // 0e0: bipush 2
      // 0e1: bipush 3
      // 0e2: ixor
      // 0e3: dup
      // 0e4: dup
      // 0e5: pop2
      // 0e6: invokespecial java/awt/Color.<init> (IZ)V
      // 0e9: ldc2_w 2393808239259807497
      // 0ec: lload 2
      // 0ed: pop2
      // 0ee: pop2
      // 0ef: invokevirtual org/rusherhack/core/setting/Setting.setValue (Ljava/lang/Object;)V
      // 0f2: sipush 22253
      // 0f5: ldc2_w 1968280898399829936
      // 0f8: lload 2
      // 0f9: lxor
      // 0fa: pop2
      // 0fb: pop
      // 0fc: ldc_w "themeSync"
      // 0ff: ldc2_w 2387878462293763647
      // 102: lload 2
      // 103: pop2
      // 104: pop2
      // 105: checkcast java/lang/String
      // 108: ldc2_w 2394489971022515640
      // 10b: lload 2
      // 10c: pop2
      // 10d: pop2
      // 10e: checkcast java/lang/String
      // 111: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 114: aload 4
      // 116: ifnull 195
      // 119: ifeq 172
      // 11c: goto 12c
      // 11f: ldc2_w 2394261273555545071
      // 122: lload 2
      // 123: pop2
      // 124: pop2
      // 125: checkcast net/minecraft/class_151
      // 128: invokestatic org/rusherhack/client/api/setting/ColorSetting.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 12b: athrow
      // 12c: aload 1
      // 12d: aload 0
      // 12e: sipush 15914
      // 131: ldc2_w 2406343676125058937
      // 134: lload 2
      // 135: lxor
      // 136: pop2
      // 137: pop
      // 138: ldc_w "themeSync"
      // 13b: ldc2_w 2387128503641574501
      // 13e: lload 2
      // 13f: pop2
      // 140: pop2
      // 141: checkcast java/lang/String
      // 144: ldc2_w 2394731222476680880
      // 147: lload 2
      // 148: pop2
      // 149: pop2
      // 14a: checkcast java/lang/String
      // 14d: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 150: ldc2_w 2395167390696848943
      // 153: lload 2
      // 154: pop2
      // 155: pop2
      // 156: invokevirtual com/google/gson/JsonElement.getAsBoolean ()Z
      // 159: ldc2_w 2386984817689822322
      // 15c: lload 2
      // 15d: pop2
      // 15e: pop2
      // 15f: putfield org/rusherhack/client/api/setting/ColorSetting.Ά Z
      // 162: goto 172
      // 165: ldc2_w 2394261273555545071
      // 168: lload 2
      // 169: pop2
      // 16a: pop2
      // 16b: checkcast net/minecraft/class_151
      // 16e: invokestatic org/rusherhack/client/api/setting/ColorSetting.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 171: athrow
      // 172: aload 0
      // 173: sipush 9337
      // 176: ldc2_w 1320702380789533985
      // 179: lload 2
      // 17a: lxor
      // 17b: pop2
      // 17c: pop
      // 17d: ldc_w "rainbow"
      // 180: ldc2_w 2387878462293763647
      // 183: lload 2
      // 184: pop2
      // 185: pop2
      // 186: checkcast java/lang/String
      // 189: ldc2_w 2394489971022515640
      // 18c: lload 2
      // 18d: pop2
      // 18e: pop2
      // 18f: checkcast java/lang/String
      // 192: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 195: aload 4
      // 197: ifnull 216
      // 19a: ifeq 1f3
      // 19d: goto 1ad
      // 1a0: ldc2_w 2394261273555545071
      // 1a3: lload 2
      // 1a4: pop2
      // 1a5: pop2
      // 1a6: checkcast net/minecraft/class_151
      // 1a9: invokestatic org/rusherhack/client/api/setting/ColorSetting.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1ac: athrow
      // 1ad: aload 1
      // 1ae: aload 0
      // 1af: sipush 2678
      // 1b2: ldc2_w 5618409577264128801
      // 1b5: lload 2
      // 1b6: lxor
      // 1b7: pop2
      // 1b8: pop
      // 1b9: ldc_w "=.&!- 8"
      // 1bc: ldc2_w 2387128503641574501
      // 1bf: lload 2
      // 1c0: pop2
      // 1c1: pop2
      // 1c2: checkcast java/lang/String
      // 1c5: ldc2_w 2394731222476680880
      // 1c8: lload 2
      // 1c9: pop2
      // 1ca: pop2
      // 1cb: checkcast java/lang/String
      // 1ce: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 1d1: ldc2_w 2395167390696848943
      // 1d4: lload 2
      // 1d5: pop2
      // 1d6: pop2
      // 1d7: invokevirtual com/google/gson/JsonElement.getAsBoolean ()Z
      // 1da: ldc2_w 2387268568492364042
      // 1dd: lload 2
      // 1de: pop2
      // 1df: pop2
      // 1e0: putfield org/rusherhack/client/api/setting/ColorSetting.Ȩ Z
      // 1e3: goto 1f3
      // 1e6: ldc2_w 2394261273555545071
      // 1e9: lload 2
      // 1ea: pop2
      // 1eb: pop2
      // 1ec: checkcast net/minecraft/class_151
      // 1ef: invokestatic org/rusherhack/client/api/setting/ColorSetting.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1f2: athrow
      // 1f3: aload 0
      // 1f4: sipush 27676
      // 1f7: ldc2_w 2959018785330480455
      // 1fa: lload 2
      // 1fb: lxor
      // 1fc: pop2
      // 1fd: pop
      // 1fe: ldc_w "rainbowMode"
      // 201: ldc2_w 2387878462293763647
      // 204: lload 2
      // 205: pop2
      // 206: pop2
      // 207: checkcast java/lang/String
      // 20a: ldc2_w 2394489971022515640
      // 20d: lload 2
      // 20e: pop2
      // 20f: pop2
      // 210: checkcast java/lang/String
      // 213: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 216: aload 4
      // 218: ifnull 2a3
      // 21b: ifeq 280
      // 21e: goto 22e
      // 221: ldc2_w 2394261273555545071
      // 224: lload 2
      // 225: pop2
      // 226: pop2
      // 227: checkcast net/minecraft/class_151
      // 22a: invokestatic org/rusherhack/client/api/setting/ColorSetting.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 22d: athrow
      // 22e: aload 1
      // 22f: aload 0
      // 230: sipush 10486
      // 233: ldc2_w 5074344327839842729
      // 236: lload 2
      // 237: lxor
      // 238: pop2
      // 239: pop
      // 23a: ldc_w "rainbowMode"
      // 23d: ldc2_w 2387128503641574501
      // 240: lload 2
      // 241: pop2
      // 242: pop2
      // 243: checkcast java/lang/String
      // 246: ldc2_w 2394731222476680880
      // 249: lload 2
      // 24a: pop2
      // 24b: pop2
      // 24c: checkcast java/lang/String
      // 24f: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 252: ldc2_w 2388153379741581229
      // 255: lload 2
      // 256: pop2
      // 257: pop2
      // 258: invokevirtual com/google/gson/JsonElement.getAsString ()Ljava/lang/String;
      // 25b: ldc2_w 2394667683945174686
      // 25e: lload 2
      // 25f: pop2
      // 260: pop2
      // 261: checkcast java/lang/String
      // 264: invokestatic org/rusherhack/client/api/setting/ColorSetting$RainbowMode.valueOf (Ljava/lang/String;)Lorg/rusherhack/client/api/setting/ColorSetting$RainbowMode;
      // 267: ldc2_w 2395222623138365272
      // 26a: lload 2
      // 26b: pop2
      // 26c: pop2
      // 26d: putfield org/rusherhack/client/api/setting/ColorSetting.ȇ Lorg/rusherhack/client/api/setting/ColorSetting$RainbowMode;
      // 270: goto 280
      // 273: ldc2_w 2394261273555545071
      // 276: lload 2
      // 277: pop2
      // 278: pop2
      // 279: checkcast net/minecraft/class_151
      // 27c: invokestatic org/rusherhack/client/api/setting/ColorSetting.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 27f: athrow
      // 280: aload 0
      // 281: sipush 5333
      // 284: ldc2_w 7404946984731000192
      // 287: lload 2
      // 288: lxor
      // 289: pop2
      // 28a: pop
      // 28b: ldc_w "rainbowOffset"
      // 28e: ldc2_w 2387878462293763647
      // 291: lload 2
      // 292: pop2
      // 293: pop2
      // 294: checkcast java/lang/String
      // 297: ldc2_w 2394489971022515640
      // 29a: lload 2
      // 29b: pop2
      // 29c: pop2
      // 29d: checkcast java/lang/String
      // 2a0: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 2a3: aload 4
      // 2a5: ifnull 305
      // 2a8: ifeq 301
      // 2ab: goto 2bb
      // 2ae: ldc2_w 2394261273555545071
      // 2b1: lload 2
      // 2b2: pop2
      // 2b3: pop2
      // 2b4: checkcast net/minecraft/class_151
      // 2b7: invokestatic org/rusherhack/client/api/setting/ColorSetting.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2ba: athrow
      // 2bb: aload 1
      // 2bc: aload 0
      // 2bd: sipush 17948
      // 2c0: ldc2_w 2342087426683825994
      // 2c3: lload 2
      // 2c4: lxor
      // 2c5: pop2
      // 2c6: pop
      // 2c7: ldc_w "rainbowOffset"
      // 2ca: ldc2_w 2387128503641574501
      // 2cd: lload 2
      // 2ce: pop2
      // 2cf: pop2
      // 2d0: checkcast java/lang/String
      // 2d3: ldc2_w 2394731222476680880
      // 2d6: lload 2
      // 2d7: pop2
      // 2d8: pop2
      // 2d9: checkcast java/lang/String
      // 2dc: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 2df: ldc2_w 2394606369340713315
      // 2e2: lload 2
      // 2e3: pop2
      // 2e4: pop2
      // 2e5: invokevirtual com/google/gson/JsonElement.getAsInt ()I
      // 2e8: ldc2_w 2388805786774574699
      // 2eb: lload 2
      // 2ec: pop2
      // 2ed: pop2
      // 2ee: putfield org/rusherhack/client/api/setting/ColorSetting.ҁ I
      // 2f1: goto 301
      // 2f4: ldc2_w 2394261273555545071
      // 2f7: lload 2
      // 2f8: pop2
      // 2f9: pop2
      // 2fa: checkcast net/minecraft/class_151
      // 2fd: invokestatic org/rusherhack/client/api/setting/ColorSetting.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 300: athrow
      // 301: bipush 1
      // 302: dup
      // 303: dup
      // 304: pop2
      // 305: ireturn
   }

   public ColorSetting setHidden(boolean var1) {
      return (ColorSetting)super.setHidden(var1);
   }

   public ColorSetting setShouldSerialize(boolean var1) {
      return (ColorSetting)super.setShouldSerialize(var1);
   }

   @Override
   public JsonElement serializeValue() {
      long var1 = b ^ 35018939014467L;
      JsonObject var4;
      JsonObject var10000 = var4 = new JsonObject();
      short var10001 = 6837;
      long var10002 = 2605891650715983256L ^ var1;
      c<"H">(
         var10000,
         c<"à">("rgba", 1106849281632454720L, var1),
         c<"à">(c<"H">((Color)super.getValue(), 1100066068999380231L, var1), 1103808915398732664L, var1),
         1107026285448944471L,
         var1
      );
      short var5 = 25314;
      long var6 = 6070553603680626124L ^ var1;
      short var10004 = 4241;
      long var10005 = 6144292320176183226L ^ var1;
      short var7 = 5552;
      long var10006 = 4352232087547679382L ^ var1;
      short var10008 = 4786;
      long var10009 = 7146290860475553171L ^ var1;
      c<"H">(
         var4,
         c<"à">("themeSync", 1107863483750162970L, var1),
         c<"à">(c<"W">(this, 1107715404054997517L, var1), 1107123972813788626L, var1),
         1099785528113726561L,
         var1
      );
      c<"H">(
         var4,
         c<"à">("Gk\\\\dWeB", 1106849281632454720L, var1),
         c<"à">(c<"W">(this, 1107440603882028917L, var1), 1107123972813788626L, var1),
         1099785528113726561L,
         var1
      );
      c<"H">(
         var4,
         c<"à">("Gk\\\\dWeBGZnP", 1107863483750162970L, var1),
         c<"H">(c<"W">(this, 1099627114991063335L, var1), 1106775848806114023L, var1),
         1106335762523322955L,
         var1
      );
      c<"H">(
         var4,
         c<"à">("rainbowOffset", 1106849281632454720L, var1),
         c<"à">(c<"W">(this, 1106088309774530580L, var1), 1103808915398732664L, var1),
         1107026285448944471L,
         var1
      );
      return var4;
   }

   public ColorSetting onChange(Runnable var1) {
      return (ColorSetting)super.onChange(var1);
   }

   public void setHue(float var1) {
      long var2 = b ^ 109080672868240L;
      float[] var5 = c<"à">(
         c<"H">((Color)super.getValue(), -8823928658472172081L, var2),
         c<"H">((Color)super.getValue(), -8824268194549431361L, var2),
         c<"H">((Color)super.getValue(), -8820866974244071151L, var2),
         null,
         -8822908960698152674L,
         var2
      );
      int var10004 = 4 ^ 5;
      float var10001 = var5[4 ^ 5];
      boolean var10005 = true;
      c<"H">(
         this,
         c<"à">(c<"à">(var1, var10001, var5[2], -8821247079730586563L, var2), c<"H">(this, -8826324065272448367L, var2), -8822151079177220720L, var2),
         -8821183581392450651L,
         var2
      );
   }

   public int getGreen() {
      long var1 = b ^ 7496124049185L;
      long var10001 = 3833268141848462523L;
      Color var10000 = this.getValue();
      var10001 = 3834959326969541390L;
      return var10000.getGreen();
   }

   public ColorSetting setThemeSync(boolean var1) {
      long var2 = b ^ 84220017519764L;
      long var10003 = -4717461188903134246L;
      this.Ά = var1;
      return this;
   }

   public boolean isRainbowAllowed() {
      long var1 = b ^ 70304416599771L;
      long var10001 = -7143036889161433490L;
      return this.Ё;
   }

   public ColorSetting$RainbowMode getRainbowMode() {
      long var1 = b ^ 112971069246519L;
      long var10001 = 6788842662082789459L;
      return this.ȇ;
   }

   public void setBlue(int var1) {
      long var2 = b ^ 72688995839821L;
      Color var10003 = (Color)super.getValue();
      long var10004 = 4419784455391296786L;
      int var7 = var10003.getRed();
      Color var8 = (Color)super.getValue();
      long var10005 = 4419377024169032546L;
      int var9 = var8.getGreen();
      long var10007 = 4422455873854538316L;
      Color var6 = new Color(var7, var9, var1, this.getAlpha());
      long var10002 = 4416339556884607864L;
      this.setValue(var6);
   }

   @Override
   public String getDisplayValue() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/setting/ColorSetting.b J
      // 03: ldc2_w 69446402232054
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 6697531162548693971
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/api/setting/ColorSetting.ʚ ()Ljava/lang/String;
      // 11: astore 3
      // 12: aload 0
      // 13: ldc2_w 6696054454595931896
      // 16: lload 1
      // 17: pop2
      // 18: pop2
      // 19: invokevirtual org/rusherhack/client/api/setting/ColorSetting.isRainbow ()Z
      // 1c: aload 3
      // 1d: ifnull 6a
      // 20: ifeq 57
      // 23: goto 33
      // 26: ldc2_w 6696883709834155557
      // 29: lload 1
      // 2a: pop2
      // 2b: pop2
      // 2c: checkcast net/minecraft/class_151
      // 2f: invokestatic org/rusherhack/client/api/setting/ColorSetting.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 32: athrow
      // 33: sipush 14629
      // 36: ldc2_w 3603107143153872309
      // 39: lload 1
      // 3a: lxor
      // 3b: pop2
      // 3c: pop
      // 3d: ldc_w "Rainbow"
      // 40: ldc2_w 6695387032262767023
      // 43: lload 1
      // 44: pop2
      // 45: pop2
      // 46: checkcast java/lang/String
      // 49: areturn
      // 4a: ldc2_w 6696883709834155557
      // 4d: lload 1
      // 4e: pop2
      // 4f: pop2
      // 50: checkcast net/minecraft/class_151
      // 53: invokestatic org/rusherhack/client/api/setting/ColorSetting.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 56: athrow
      // 57: aload 0
      // 58: ldc2_w 6693959731223883116
      // 5b: lload 1
      // 5c: pop2
      // 5d: pop2
      // 5e: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getValue ()Ljava/awt/Color;
      // 61: ldc2_w 6697161277206318770
      // 64: lload 1
      // 65: pop2
      // 66: pop2
      // 67: invokevirtual java/awt/Color.getRGB ()I
      // 6a: ldc2_w 6696938874697968141
      // 6d: lload 1
      // 6e: pop2
      // 6f: pop2
      // 70: invokestatic java/lang/Integer.toHexString (I)Ljava/lang/String;
      // 73: areturn
   }

   @Deprecated
   public void setAlphaAllowed(int var1) {
      long var2 = b ^ 135427573030719L;
      long var10002 = -8269893079709620682L;
      this.setAlpha(var1);
   }

   public ColorSetting onChange(Consumer<Color> var1) {
      return (ColorSetting)super.onChange(var1);
   }

   public ColorSetting(String var1, String var2, int var3) {
      this(var1, var2, new Color(var3));
   }

   public Color getValue() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/setting/ColorSetting.b J
      // 03: ldc2_w 104334618510094
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 5839489584138806827
      // 0b: lload 1
      // 0c: invokedynamic à (JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/setting/ColorSetting.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: ldc2_w 5842448123460289645
      // 16: lload 1
      // 17: invokedynamic H (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/setting/ColorSetting.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c: aload 3
      // 1d: ifnull 84
      // 20: ifeq 69
      // 23: goto 30
      // 26: ldc2_w 5839054964269177821
      // 29: lload 1
      // 2a: invokedynamic à (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/setting/ColorSetting.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f: athrow
      // 30: ldc2_w 5842768586437146791
      // 33: lload 1
      // 34: invokedynamic à (JJ)Lorg/rusherhack/client/api/system/Colors; bsm=org/rusherhack/client/api/setting/ColorSetting.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: ldc2_w 5841386473818434644
      // 3c: lload 1
      // 3d: invokedynamic H (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/setting/ColorSetting; bsm=org/rusherhack/client/api/setting/ColorSetting.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42: ldc2_w 5845066648018706580
      // 45: lload 1
      // 46: invokedynamic H (Ljava/lang/Object;JJ)Ljava/awt/Color; bsm=org/rusherhack/client/api/setting/ColorSetting.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: aload 0
      // 4c: ldc2_w 5844727663266754063
      // 4f: lload 1
      // 50: invokedynamic H (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/api/setting/ColorSetting.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: ldc2_w 5840976872519620878
      // 58: lload 1
      // 59: invokedynamic à (Ljava/lang/Object;IJJ)Ljava/awt/Color; bsm=org/rusherhack/client/api/setting/ColorSetting.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: areturn
      // 5f: ldc2_w 5839054964269177821
      // 62: lload 1
      // 63: invokedynamic à (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/setting/ColorSetting.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68: athrow
      // 69: aload 0
      // 6a: aload 3
      // 6b: ifnull b7
      // 6e: ldc2_w 5842659386318766848
      // 71: lload 1
      // 72: invokedynamic H (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/setting/ColorSetting.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77: goto 84
      // 7a: ldc2_w 5839054964269177821
      // 7d: lload 1
      // 7e: invokedynamic à (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/setting/ColorSetting.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 83: athrow
      // 84: ifeq b3
      // 87: new java/awt/Color
      // 8a: dup
      // 8b: aload 0
      // 8c: dup
      // 8d: ldc2_w 5842536819121907289
      // 90: lload 1
      // 91: invokedynamic W (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/api/setting/ColorSetting.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 96: ldc2_w 5839129720443813780
      // 99: lload 1
      // 9a: invokedynamic H (Ljava/lang/Object;IJJ)I bsm=org/rusherhack/client/api/setting/ColorSetting.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9f: bipush 4
      // a0: bipush 5
      // a1: ixor
      // a2: dup
      // a3: dup
      // a4: pop2
      // a5: invokespecial java/awt/Color.<init> (IZ)V
      // a8: areturn
      // a9: ldc2_w 5839054964269177821
      // ac: lload 1
      // ad: invokedynamic à (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/setting/ColorSetting.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b2: athrow
      // b3: aload 0
      // b4: invokespecial org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // b7: checkcast java/awt/Color
      // ba: areturn
   }

   public ColorSetting(String var1, String var2, Color var3) {
      long var4 = b ^ 116655909446764L;
      int var10001 = 2 ^ 3;
      int var10003 = 5 >> 3;
      int var10005 = 3 & 5;
      int var10007 = 2 & 5;
      int var10010 = 3 >> 1;
      int var10012 = 3 >> 2;
      super(var1, var2, var3);
      boolean var10014 = true;
      long var10013 = -5300421626958199206L;
      this.Ȩ = (boolean)var10012;
      boolean var13 = true;
      long var10011 = -5302566196765698855L;
      this.Ё = (boolean)var10010;
      long var10009 = -5300340159301282095L;
      long var12 = -5301338432125097976L;
      this.ȇ = ColorSetting$RainbowMode.DEFAULT;
      boolean var11 = true;
      long var10008 = -5298792045535428293L;
      this.ҁ = var10007;
      boolean var10 = true;
      long var10006 = -5299418121969355768L;
      this.ʆ = (boolean)var10005;
      boolean var9 = true;
      long var10004 = -5300718572571618526L;
      this.Ά = (boolean)var10003;
      boolean var8 = true;
      long var10002 = -5302687970443573956L;
      this.э = (boolean)var10001;
   }

   public Color parseValue(String param1, boolean param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/setting/ColorSetting.b J
      // 03: ldc2_w 27831869919446
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -4408373802190735885
      // 0b: lload 3
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/api/setting/ColorSetting.ʚ ()Ljava/lang/String;
      // 11: astore 5
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 0
      // 18: ldc2_w -4412393507028796297
      // 1b: lload 3
      // 1c: pop2
      // 1d: pop2
      // 1e: checkcast java/lang/String
      // 21: invokestatic org/rusherhack/core/utils/ColorUtils.parseColor (Ljava/lang/String;)Ljava/awt/Color;
      // 24: dup
      // 25: astore 0
      // 26: aload 5
      // 28: ifnull 6e
      // 2b: ifnull 6d
      // 2e: goto 3e
      // 31: ldc2_w -4408960014440904699
      // 34: lload 3
      // 35: pop2
      // 36: pop2
      // 37: checkcast net/minecraft/class_151
      // 3a: invokestatic org/rusherhack/client/api/setting/ColorSetting.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3d: athrow
      // 3e: iload 2
      // 3f: ifeq 6d
      // 42: goto 52
      // 45: ldc2_w -4408960014440904699
      // 48: lload 3
      // 49: pop2
      // 4a: pop2
      // 4b: checkcast net/minecraft/class_151
      // 4e: invokestatic org/rusherhack/client/api/setting/ColorSetting.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 51: athrow
      // 52: aload 1
      // 53: aload 0
      // 54: ldc2_w -4408278421442786077
      // 57: lload 3
      // 58: pop2
      // 59: pop2
      // 5a: invokevirtual org/rusherhack/core/setting/Setting.setValue (Ljava/lang/Object;)V
      // 5d: goto 6d
      // 60: ldc2_w -4408960014440904699
      // 63: lload 3
      // 64: pop2
      // 65: pop2
      // 66: checkcast net/minecraft/class_151
      // 69: invokestatic org/rusherhack/client/api/setting/ColorSetting.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6c: athrow
      // 6d: aload 0
      // 6e: areturn
   }

   public ColorSetting setAlphaAllowed(boolean var1) {
      long var2 = b ^ 75365044760720L;
      long var10003 = 2488381567207743732L;
      this.ʆ = var1;
      return this;
   }

   public int getRainbowOffset() {
      long var1 = b ^ 89500491160455L;
      long var10001 = 692942782586863312L;
      return this.ҁ;
   }

   public int getBlue() {
      long var1 = b ^ 181034291285L;
      long var10001 = -9059404153968610353L;
      Color var10000 = this.getValue();
      var10001 = -9056563857676624172L;
      return var10000.getBlue();
   }

   public void setAlpha(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/setting/ColorSetting.b J
      // 03: ldc2_w 45405311750032
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -2480217334815757643
      // 0b: lload 2
      // 0c: invokedynamic à (JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/setting/ColorSetting.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 0
      // 14: iload 1
      // 15: istore 0
      // 16: astore 1
      // 17: aload 1
      // 18: aload 4
      // 1a: ifnull 44
      // 1d: ldc2_w -2482567947877817587
      // 20: lload 2
      // 21: invokedynamic H (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/setting/ColorSetting.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26: ifeq 5e
      // 29: goto 36
      // 2c: ldc2_w -2479783402105252029
      // 2f: lload 2
      // 30: invokedynamic à (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/setting/ColorSetting.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: aload 1
      // 37: goto 44
      // 3a: ldc2_w -2479783402105252029
      // 3d: lload 2
      // 3e: invokedynamic à (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/setting/ColorSetting.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43: athrow
      // 44: dup
      // 45: invokespecial org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 48: checkcast java/awt/Color
      // 4b: iload 0
      // 4c: ldc2_w -2481159952515181168
      // 4f: lload 2
      // 50: invokedynamic à (Ljava/lang/Object;IJJ)Ljava/awt/Color; bsm=org/rusherhack/client/api/setting/ColorSetting.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: ldc2_w -2480192318500498523
      // 58: lload 2
      // 59: invokedynamic H (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/setting/ColorSetting.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: return
   }

   public ColorSetting(String var1, Color var2) {
      this(var1, "", var2);
   }

   public void setGreen(int var1) {
      long var2 = b ^ 27781406310244L;
      Color var10003 = (Color)super.getValue();
      long var10004 = 3278446616548748603L;
      int var7 = var10003.getRed();
      Color var10005 = (Color)super.getValue();
      long var10006 = 3270042455812977125L;
      int var8 = var10005.getBlue();
      long var10007 = 3276055882536620645L;
      Color var6 = new Color(var7, var1, var8, this.getAlpha());
      long var10002 = 3269796080237208401L;
      this.setValue(var6);
   }

   public ColorSetting setVisibility(BooleanSupplier var1) {
      return (ColorSetting)super.setVisibility(var1);
   }

   public Color getRealValue() {
      return (Color)super.getValue();
   }

   public ColorSetting setRainbow(boolean var1) {
      long var2 = b ^ 104911092608827L;
      long var10003 = -205428425836950259L;
      this.Ȩ = var1;
      return this;
   }

   public static void ԡ(String var0) {
      Ŭ = var0;
   }

   public static String ʚ() {
      return Ŭ;
   }

   static {
      long var14 = b ^ 2035313877851L;
      a();
      long var10001 = -5673103528648584462L;
      ԡ("aBAnV");
      Cipher var5;
      Cipher var10000 = var5 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var14 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var6 = 1; var6 < 8; var6++) {
         var10003[var6] = (byte)((int)(var14 << var6 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var12 = new String[16];
      int var10 = 0;
      String var9 = "¸ØKc¯\u001ck\u0084\u001fÆ\u008b~ç¶n× ¬.hó2K\u0086\u001cv¥wÝ\u0093\u0010\u0012·Is\u0006X®ÁSìÒÚ\u0092R]í;'\u0010'AðH\u0082$®'}¦ÂÀ\u0086c?%\u0010\n\u0087A8\u0010Lc \u0000\u0000f\u001c\u009f\u0080\u0088ß ×Ûût\u008e\u0006Rzè\u0085n\u0012\u0093ù\u0004\u0010k\u001b\u0015ú¢¸A\f\u008d/\u000f: O{\u0007 JÐáß»Á\u0098Ü\u0082\u001cì}.Ì©¿Çå|\u008e>,@\u007f\u0090\u009dx²eMt\u008f\u0010A\u001fOo°(Zk¥¦_Æ´\u0006FJ \u0092µ\u0083\u0099¿\u008dÁ\tæ\u001cn\"\u000e$\u008e{´%d#w\u0006\u0090Á?8p\u0003º{}\u0002\u0010£'Ø1R*ûqïúÖø\u0019ùâ0\u0018\u0087Lú³§übã\u009eÄ\u0090{Ñ\u00122-õ\u008a!0\u0083BcÚ\u0010¡â?\u0084¬fæUþ;&_}\u009a\u009f\u0004 \u008bR\u0010V;\u0000$U\u0084\u001eÏÕ\b\u009d0+`/¥2ª\u0003\u009b\u0006¢ÏÎ\u0093\u008d¬T1 {(b·å\u0085\u008fÀ\u0007 ÙÏ¨\r,\u001eêÃþ`\u0018\\ÔTKÈ\u0084\u0014jRi©\u0010¨BtOjdà¡2bévX\u0094û<";
      int var11 = "¸ØKc¯\u001ck\u0084\u001fÆ\u008b~ç¶n× ¬.hó2K\u0086\u001cv¥wÝ\u0093\u0010\u0012·Is\u0006X®ÁSìÒÚ\u0092R]í;'\u0010'AðH\u0082$®'}¦ÂÀ\u0086c?%\u0010\n\u0087A8\u0010Lc \u0000\u0000f\u001c\u009f\u0080\u0088ß ×Ûût\u008e\u0006Rzè\u0085n\u0012\u0093ù\u0004\u0010k\u001b\u0015ú¢¸A\f\u008d/\u000f: O{\u0007 JÐáß»Á\u0098Ü\u0082\u001cì}.Ì©¿Çå|\u008e>,@\u007f\u0090\u009dx²eMt\u008f\u0010A\u001fOo°(Zk¥¦_Æ´\u0006FJ \u0092µ\u0083\u0099¿\u008dÁ\tæ\u001cn\"\u000e$\u008e{´%d#w\u0006\u0090Á?8p\u0003º{}\u0002\u0010£'Ø1R*ûqïúÖø\u0019ùâ0\u0018\u0087Lú³§übã\u009eÄ\u0090{Ñ\u00122-õ\u008a!0\u0083BcÚ\u0010¡â?\u0084¬fæUþ;&_}\u009a\u009f\u0004 \u008bR\u0010V;\u0000$U\u0084\u001eÏÕ\b\u009d0+`/¥2ª\u0003\u009b\u0006¢ÏÎ\u0093\u008d¬T1 {(b·å\u0085\u008fÀ\u0007 ÙÏ¨\r,\u001eêÃþ`\u0018\\ÔTKÈ\u0084\u0014jRi©\u0010¨BtOjdà¡2bévX\u0094û<"
         .length();
      char var8 = 16;
      int var17 = -1;

      label37:
      while (true) {
         String var18 = var9.substring(++var17, var17 + var8);
         byte var21 = -1;

         while (true) {
            byte[] var13 = var5.doFinal(var18.getBytes("ISO-8859-1"));
            String var27 = b(var13).intern();
            switch (var21) {
               case 0:
                  var12[var10++] = var27;
                  if ((var17 += var8) >= var11) {
                     c = var12;
                     h = new String[16];
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var14 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var14 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = 7288801834763621594L;
                     byte[] var4 = var0.doFinal(
                        new byte[]{
                           (byte)((int)(var2 >>> 56)),
                           (byte)((int)(var2 >>> 48)),
                           (byte)((int)(var2 >>> 40)),
                           (byte)((int)(var2 >>> 32)),
                           (byte)((int)(var2 >>> 24)),
                           (byte)((int)(var2 >>> 16)),
                           (byte)((int)(var2 >>> 8)),
                           (byte)((int)var2)
                        }
                     );
                     long var31 = ((long)var4[0] & 255L) << 56
                        | ((long)var4[1] & 255L) << 48
                        | ((long)var4[2] & 255L) << 40
                        | ((long)var4[3] & 255L) << 32
                        | ((long)var4[4] & 255L) << 24
                        | ((long)var4[5] & 255L) << 16
                        | ((long)var4[6] & 255L) << 8
                        | (long)var4[7] & 255L;
                     byte var25 = -1;
                     j = var31;
                     return;
                  }

                  var8 = var9.charAt(var17);
                  break;
               default:
                  var12[var10++] = var27;
                  if ((var17 += var8) < var11) {
                     var8 = var9.charAt(var17);
                     continue label37;
                  }

                  var9 = "q\u000f34Ý)N÷ð£\u0087yýO\u008c\u008d\u008c4éÓ¦lc!´M\u0003Æ\u0089nÌ»\u0018>¾Å\\ÛvØ-®õ¸ú+\u0013\u0016\n\u001b\u0011ß;\u0010\u008dT\u0012";
                  var11 = "q\u000f34Ý)N÷ð£\u0087yýO\u008c\u008d\u008c4éÓ¦lc!´M\u0003Æ\u0089nÌ»\u0018>¾Å\\ÛvØ-®õ¸ú+\u0013\u0016\n\u001b\u0011ß;\u0010\u008dT\u0012"
                     .length();
                  var8 = ' ';
                  var17 = -1;
            }

            var18 = var9.substring(++var17, var17 + var8);
            var21 = 0;
         }
      }
   }

   private static class_151 c(class_151 var0) {
      return var0;
   }

   private static String b(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = 255 & var0[var4]) < 192) {
            var3[var1++] = (char)var5;
         } else if (var5 < 224) {
            char var6 = (char)((char)(var5 & 31) << 6);
            byte var8 = var0[++var4];
            var6 = (char)(var6 | (char)(var8 & 63));
            var3[var1++] = var6;
         } else if (var4 < var2 - 2) {
            char var12 = (char)((char)(var5 & 15) << '\f');
            byte var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63) << 6);
            var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63));
            var3[var1++] = var12;
         }
      }

      return new String(var3, 0, var1);
   }

   private static String b(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 2163;
      if (h[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])i.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               i.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/api/setting/ColorSetting", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = c[var5].getBytes("ISO-8859-1");
         h[var5] = b(((Cipher)var4[0]).doFinal(var9));
      }

      return h[var5];
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = b(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/api/setting/ColorSetting" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (l[var4] != null) {
         return var4;
      } else {
         Object var5 = k[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 24;
               case 1 -> 17;
               case 2 -> 19;
               case 3 -> 43;
               case 4 -> 16;
               case 5 -> 38;
               case 6 -> 13;
               case 7 -> 1;
               case 8 -> 59;
               case 9 -> 63;
               case 10 -> 23;
               case 11 -> 10;
               case 12 -> 37;
               case 13 -> 41;
               case 14 -> 2;
               case 15 -> 60;
               case 16 -> 0;
               case 17 -> 33;
               case 18 -> 40;
               case 19 -> 11;
               case 20 -> 57;
               case 21 -> 8;
               case 22 -> 3;
               case 23 -> 27;
               case 24 -> 39;
               case 25 -> 35;
               case 26 -> 53;
               case 27 -> 21;
               case 28 -> 9;
               case 29 -> 14;
               case 30 -> 45;
               case 31 -> 51;
               case 32 -> 32;
               case 33 -> 49;
               case 34 -> 61;
               case 35 -> 4;
               case 36 -> 12;
               case 37 -> 55;
               case 38 -> 18;
               case 39 -> 20;
               case 40 -> 44;
               case 41 -> 47;
               case 42 -> 56;
               case 43 -> 5;
               case 44 -> 26;
               case 45 -> 42;
               case 46 -> 28;
               case 47 -> 46;
               case 48 -> 48;
               case 49 -> 58;
               case 50 -> 30;
               case 51 -> 29;
               case 52 -> 34;
               case 53 -> 25;
               case 54 -> 31;
               case 55 -> 54;
               case 56 -> 36;
               case 57 -> 15;
               case 58 -> 22;
               case 59 -> 62;
               case 60 -> 52;
               case 61 -> 6;
               case 62 -> 7;
               default -> 50;
            };
            int[] var7 = new int[6];

            for (int var8 = 0; var8 < 6; var8++) {
               int var9 = 7 * (5 - var8);
               int var10 = (int)(var0 >>> var9 & 127L);
               var10 -= var6;
               if (var10 < 0) {
                  var10 += 128;
               }

               var7[var8] = var10;
            }

            char[] var13 = ((String)var5).toCharArray();

            for (int var14 = 0; var14 < var13.length; var14++) {
               int var16 = var7[var14 % var7.length];
               if (var16 == 0) {
                  break;
               }

               var13[var14] = (char)(var13[var14] ^ var16);
            }

            l[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      k[0] = "z`M/j\"fzOsp6vy\u0004bt>p|^/y'|<Ydl#||M/[8y}XR}#a{Df";
      k[1] = int.class;
      l[1] = "java/lang/Integer";
      k[2] = "f s\u0000\u0015\u0015z:q\\\u000f\u0001j9:M\b\u0012l|gK\u0013\u0014`<s\u00004\u0005}&}@\u0000";
      k[3] = "\u0015\u0011.\u0017\ft\u001e\u001e?Xmz\u0015\u0015;\u0002";
      k[4] = void.class;
      l[4] = "java/lang/Void";
      k[5] = "w&\u0015G{\u0019j3Me:\u0014r5";
      k[6] = "`{\\/=2|a^s'&lb\u0015b 5j'Nu&+|'xn#(}\\Oh#4";
      k[7] = "U\rBd\u0011H^\u0002S+lPM\u0005Zb";
      k[8] = "\tN\u0019\t:.\tN\u000eU6!\u0013\u0005\u000eK64\u0014t\\\u0012f";
      k[9] = "@M*lhbKB;#\u0014{DB=o*k";
      k[10] = "\u0000m{=HC\u001cwyaRW\ft2pV_\nqh=[F\u00061ojIB\nr2PUZ\u0000mo";
      k[11] = "\u001a\"\r\u001c\u0000 \u00068\u000f@\u001a4\u0016;DQ\u001e<\u0010>\u001e\u001c\u0013%\u001c~8G\u0001=\u0010\"\"S\u0011>4\u0000#";
      k[12] = boolean.class;
      l[12] = "java/lang/Boolean";
      k[13] = "(|";
      k[14] = "kS";
      k[15] = "\u000b \b\u000f`&\u0017:\nSz2\u00079AB~:\u0001<\u001b\u000fs#\r|\u001cDf'\r<\b\u000fQ<\b=\u001drw'\u0010;\u0001F6\u0001\u0005;\u0001C}$)=\u000bD";
      k[16] = "\u00149Eq(S\u00181D:a[\u00049Fq\u0005O\u00188m3*Q\u00128\\";
      k[17] = "\u001cR/{\u0006_\u0010Z.0OW\fR,{+C\u0010S\r7\u000bU\u001cI";
      k[18] = "[\u0003jlGPG\u0019h0]DW\u001a#!ZWQ_n-XHU\u001filTWS\u0004`'[Q\u001a\"y0\\KS2l2APF\u0014";
      k[19] = "y\u000b\u001b'L*e\u0011\u0019{V>u\u0012RjR6s\u0017\b'_/\u007fW\t`\u0010(\u007f\u0017\u0018fIqA\u0010\u0012mQ(U\u0016\u0012}[1b1\u001dgZ3s\u000b>hM:";
      k[20] = float.class;
      l[20] = "java/lang/Float";
      k[21] = "C\u0004\u001d\u001b#;H\u000b\fTC\"D\u0007\u000e\b";
      k[22] = "@\u0015\u001c\u00127eK\u001a\r]Pg^\u0011\r\u0016k";
      k[23] = "\u001c7\u0017s\u001bn\u00178\u0006<wm\u0019:\u0004s[";
      k[24] = "aZ\u0012}eQ\u007fR\b2-QeX\u0010u$J%y\u000bs'AjU7i;TgR\u0001n";
      k[25] = "\u000f\u0003\u001b \u0013~\u0011\u000b\u0001o[~\u000b\u0001\u0019(ReK!\u0002/N~\b\u0007\u001f";
      k[26] = "F3&[$\u0002\u001a01 (\u001e]\u0001*D:\u001e!c~\u001bxO[<-\u0019!s";
      k[27] = "\n?i\u007f[8V<~\u0004W$\u0011\u0019hyUI\u0016\"6:]&\u0014l0\u0004";
      k[28] = "[\\ma\rS[CcvdS\u000eEyf/L\u0003Xx\u000bYAWU;h[\u0012\u000bZ\u00027Y\u0010X\u0003xh\n\u0012\u0001?";
      k[29] = "\u000f6b\u001c%_@vq\t\u0015\t]w@\u001ct\u0000Zle>r\u0002Wq\u001a\u0012y\u0003KhkNz\u00140pkO+\u0003_r%I\u0015\u001dA1$\u0010z\u001f\u000f7\u001a";
      k[30] = "sw=1X> s'9 xtj %gh\u001du,r\u001ecrwbt hdn$0\u0018;`t,H";
      k[31] = "0C\u0004\u00011\tl@\u0013z=\u0015+f\u0005\u00022\u0011WT\u0010@l\u001d8V^FR";
      k[32] = "bPSc^m4FW`<_Fb~PxO\u000bEKiRqu\u0013]mQ";
      k[33] = "/s<\u000b wsp+pɣ\u0006x}&J<i2sfN";
      k[34] = "tH2NCq!X1\u0014}ps[ET?dyAKE\u001fru[\fD\u0010ra\u001ft^@$n'";
      k[35] = "\u001eZ_\u0012t\u0002BYHil\u001e\u0005mZ\u000ej\u0017\u0015mW\u0013v\u001a\u001dWH\u0004\u0017C\u001bI\u0000\u0016x\t\u0015\t\u0004ip\u001f\u001cMY\u0018,\u001c\u000b6";
      k[36] = "V[\u001fm<\u001b\nX\b\u0016>\u0011xS\u0002v6#US\u001di2\u00061\u0007\u0018ie\u0015^M\u0016)aj";
      k[37] = "\u001fB\u0004^HMCA\u0013%Υ<HL\u001e\u001fTS\u0002B^\u001b";
      k[38] = "iQ!qB%iN/f+!/[(`S4/_(pZ].Ct%N2,\rr\u001bP,o\f+tRbi25j\u0011c0]7$\u0017]";
      k[39] = "`K-|{|`\u0017*(\u0014*\u000b\u0012'\"~?h\u0010t~q\u00066E}x-e4\u0016!w\u0014";
      k[40] = "2jhr\"hd|lq@p2sa\u001c}|k|5\u007f\u007f/7s\f";
      k[41] = "cekD18n5j\u0012\u000e*\u000f21Ed?l0b\u0019k\u00062ek\u001f7e067\u0010\u000e";
      k[42] = "%\u0012\u0017\u0004\u0018Zy\u0011\u0000\u007f\u0003B8\u0005\u001f!\u0012O?\u0013rB\u0011\u001b(G\u0011@BG'~B\u001d\u0004\u0011=\u0011\b\u0013D\u0015BBODD\u00178\u001d\u001cF\u001d+";
      k[43] = "\n#M\\\u0012\u000b\u0010s\u001bS*\u001a\r\"xYM\u000b\f4\\R*N\u000b~J\u001aILX\"E#DK\u0003>M\u0018H\u0002\u0004- \u0018@\b\u0005pZD\u0017L^N";
      k[44] = "hc2Ewh4`%>Խ\u00192egT-z06;[\u0014\"et3\u0000n~20h>";
      k[45] = " -\u00154\u001b\u001ev-\r<\"\u000f&'\b:e\u001fOs\u0017(\u0018\u000e 9\u0019h\u001cq -\u00154\u001b\u001ev-\r<\"";
      k[46] = "\u000fkoPb\u001e@+|ER_J7rP(V{1s^('W:rB1V\u000b9e9";
      k[47] = "&^vF]\u0019y\rt\u001fa9U)1\u001e!8Pc6\b[]\u007f\f4F]ca\u0012wG\u0004\fc\\qy\u001a\u0012 ](\u0016\u0018\\&c$G[\u0004e\u001a<\u0018\u001f\u0003\u001a\nsC\u0006\u001cc\u0012,\u0007\u0001c";
      k[48] = "ho*n%i=\u007f)4\u001bfyBoh}@hbydg\u00072bk5dhxl+1\u001b";
      k[49] = "\"W+7\r\u00008\u0007}85\u0011%V\u001e2R\u0000$@:95E#\n,qVGpV#H\b\u0012yP\u007f+\nA%_Fs_\u0003-\u0004</\bGv:";
      k[50] = "Qy=/LT\u000e*?vpA\u00008Ij\u001dC\u000bD}aJ\u0010\b+\u007f/L.";
      k[51] = "\u0018\u001cgS.!D\u001fp(6=\u0003<oS&*\u001e\b~I*6\u007fMh\u0018'i\u001cO;D(P\u0018\u001cgS.!D\u001fp(";
      k[52] = "v+MH1Q*(Z3)Mm\u0007I_>MwG\u0018Q-\u001an(R_m\u001e\u0011 DV)C`|GAR";
      k[53] = "G-n]#:\u0012=m\u0007\u001d;@>\u0019GF(W#6S\u001diGr:\u0005~k\u0014.5<";
      k[54] = "\u0001\u000eh\u000eJ7]\r\u007fuN -\u0002d\u0013F+f\\d\u0007\u0011&\u001f\u000bq\u000b\u0012F\u0001\u000eh\u000eJ7]\r\u007fu";
      k[55] = "VG6\u0015%B\nD!nˈ3\u0001I,T9\\KGlP";
      k[56] = "Y`\rx\u0012\t\u0005c\u001a\u0003\u0010\u0003de\te\u001b\u001fA\fXa\u000eBAc\u0012oNF>";
      k[57] = "\u0004Wq*mQ[\u0004ssQDU\u0016\u0010x=+C\u001bp+4DAUv\u0015";
      k[58] = "\u0013\u001f/BP]O\u001c89HA\b-+BRF\u0015\u0017+EB,\u001b\u000fuF\f\u0013\u0019\u000fpB3K\u0018\u00161ZB\u0017\u001b\u0001J";
      k[59] = "]2o$XS\u0007oee5E\nklcN.R2sp\u0005\u0017\u001dr`e5";
      k[60] = "\u0016Z\u0011h]\u0010I\t\u00131a\u0005G\u001bc3\u0019\nCgQ&[TO\bSh]j";
      k[61] = "NTFu\u0011k\u0012WQ\u000e\u001dwUwYc\u001f|)CR4L\u007fFA\u001c2r";
      k[62] = "\u0011F.k7IME9\u0010ӝ8\r[q.1W\u000f\u0015w";
      k[63] = "\".AAf ~-V:d*\u0019\"I_h\n4$O:53:x[U\u007f=z|$";
      k[64] = ",q\u007fk&$prh\u0010\"3\u0000}sv*8K}g 'l9mus*U,q\u007fk&$prh\u0010";
      k[65] = "lEy\u0013Tg0FnhѲ\u0016;KcRHyqE#V";
      k[66] = "GOAV<\u0011\u0018\u001cC\u000f\u0000\u0004\u0016\u000e0\r}\u0006{\t\u000bS>\u000e\u0014\u000bEU\u0000";
      k[67] = "!Es`z\u0015}Fd\u001bАdvKi!f\u000b<E)%";
      k[68] = "~II\f-u\"J^w5ielH\u000f.m\u0019^]Mpav\\\u0013KN?s^HI4c$\u001a\u0013w";
      k[69] = "\u0017\"5p\b\\K!\"\u000b˹-M$`aRNOw<nk";
      k[70] = "M^\n\u0011\f\u0016\u0006\bJAe\u0002\u0019Mi\u0019\u0001\u0004\u00191\r\t\u0019\u0015M\u0000\u0007M\bCt\n]\u000b\u0001G\u000eV\nOZy";
      k[71] = "`zCA k?)A\u0018\u001c~1;8%VZ;#\u001f\u0004\u001c|3&\u0017\u001bl.'#\u0018~q~=(\u001d\u000e#j8'x\u0013sp3\"\bAgu<GDC'.`=\u001b\u0010%w\\";
      k[72] = "N:9'\\g\u0011i;~`r\u001f{XW*\u001d\tv8&\u0005r\u000b8>\u0018";
      k[73] = "^\f-1kq\u000b\u001c.kUpY\u001fZ+\u0014yHch!o!Q\fjoi\u001f";
      k[74] = "[[Z'/{\rM^$M{[CC$\nk2\u001aTy'<Q\u0018\u0007%(\u0005[[Z'/{\rM^$M";
      k[75] = "\u001cc\ftQ+\u00063Z{i<\u001ara6\u0003c\u001d7\u00024P?\u0012\u000e\u000bdW2I`^tThw";
      k[76] = "I\u000e$;x=\u0015\r3@pL\u0013\u0007\"8auS\u0003||\u001bqK\u00019:\"1O_}@";
      k[77] = "^\t-~H\t\r\r7v0MW0 wkMJ\u0011+h0JAJsb_H\u000fLM:Z\u0001ZI.8\t]Up";
      k[78] = "\u00180=YG'D3*\"K;\u0003\u00061CB<\u0018#\u0007CX6826YI*\u007f')\u0018\u001a3\u0010%g\u001e$-\u000effGK/@`X";
      k[79] = "i/\n<\u000b\u0003s\u007f\\33\u001bk9g~YKh{\u0004|\n\u0017gBW!LA}-\u001d/\fE\u0002";
      k[80] = "7?Q\u0002\u000b\u001f7 _\u0015b\u001bq5X\u0013\u001a\u000eq1X\u0003\u0013g7a\u0005W^\u001dh2\u0007\u000eb\u001czf\u0000\r\r\u001e4`>T_\\4`D\u000b\f^m\\";
      k[81] = "F\u0011d\u0002=5\u0013\u0001gX\u00034A\u0002\u0013\u0018I<K\u001a7\ne[\u001c\u001c%Y|4V\u0012e]\u0003";
      k[82] = "u\u0001B \\\u0015)\u0002U[Ȱd{\u0011C5]\u001a-\u0007G6";
      k[83] = "Z\u0019\u00126D;\u0006\u001a\u0005MH'A/\u001a!'1LOI(H3\u0002Iw";
      k[84] = "\u0002\u0002\f\rj\u000b\u0018RZ\u0002R\u001a\u0005\u00039\b5\u000b\u0004\u0015\u001d\u0003RN\u0003_\u000bK1LP\u0003\u0004r=\u001d\t\fX\u001dk\u001d\u0011\u0004aI8\b\rQ\u001b\u0015oLVo";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = k[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(l[var4]);
            k[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field b(Class var0, String var1, Class var2) {
      Field var3 = a(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = b(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field c(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = l[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               k[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     k[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals("java.lang.Object")) {
               StringBuffer var19 = new StringBuffer();
               var19.append("NoSuchFieldException in ").append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = b(278769705822794L, 0L);
            }
         }
      }
   }

   private static Method a(Class var0, String var1, Class var2, int var3, Class[] var4) {
      label33:
      for (Method var8 : var0.getDeclaredMethods()) {
         if (var8.getName().equals(var1) && var8.getReturnType() == var2) {
            Class[] var9 = var8.getParameterTypes();
            if (var9.length == var3) {
               for (int var10 = 0; var10 < var3; var10++) {
                  if (var9[var10] != var4[var10]) {
                     continue label33;
                  }
               }

               return var8;
            }
         }
      }

      return null;
   }

   private static Method b(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = a(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = b(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method d(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = l[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         int var11 = -1;
         int var12 = var9;

         do {
            var11++;
            var12++;
         } while ((var12 = var6.indexOf(8, var12)) > -1);

         int var13;
         Class[] var14 = new Class[var13 = var11 - 1];
         Class var15 = null;
         var12 = var9 + 1;

         for (int var16 = 0; var16 < var11; var16++) {
            int var17 = var6.indexOf(8, var12);
            var15 = b(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = a(var23, var10, var15, var13, var14);
            if (var26 != null) {
               k[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(278769705822794L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = b(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     k[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals("java.lang.Object")) {
               StringBuffer var28 = new StringBuffer();
               var28.append("NoSuchMethodException in ").append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append(", ");
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(278769705822794L, 0L);
            }
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'W' && var8 != 'X' && var8 != 228 && var8 != 200) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'H') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 224) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'W') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'X') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 228) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append(" : ")
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : " null "))
            .append(" : ")
            .append(var15.toString());
         throw new RuntimeException(var13.toString());
      }
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = a(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/api/setting/ColorSetting" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
