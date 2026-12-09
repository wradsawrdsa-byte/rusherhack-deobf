package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Iterator;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_151;
import net.minecraft.class_1542;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_2561;
import org.rusherhack.local.LocalAccess;

public final class C_77FF12 extends C_C7689E {
   private int ʮ;
   private final class_1792 Þ;
   private static final long c = C_D10D50.a(4124259458092089901L, 1062515332424412720L, MethodHandles.lookup().lookupClass()).a(75372269077213L);
   private static final String e;
   private static final Object[] l = new Object[64];
   private static final String[] m = new String[64];

   public C_77FF12(C_3677EA var1, class_1792 var2) {
      long var3 = c ^ 60749773446465L;
      C_3677EA var10003 = this.ρ = var1;
      long var10004 = 9017687651882188769L;
      super(var10003, class_1299.field_6052);
      this.Þ = var2;
   }

   @Override
   public class_2561 getText() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_77FF12.c J
      // 003: ldc2_w 15394791970096
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w -5381261898917785784
      // 00b: lload 1
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_3677EA.Ϸ ()[Ljava/lang/String;
      // 011: astore 3
      // 012: aload 0
      // 013: astore 5
      // 015: aload 5
      // 017: dup
      // 018: ldc2_w -5381357356457592671
      // 01b: lload 1
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/client/impl/C_77FF12.Þ Lnet/minecraft/class_1792;
      // 021: ldc2_w -5381496431515505928
      // 024: lload 1
      // 025: pop2
      // 026: pop2
      // 027: invokevirtual net/minecraft/class_1792.method_63680 ()Lnet/minecraft/class_2561;
      // 02a: ldc2_w -5380385798599260369
      // 02d: lload 1
      // 02e: pop2
      // 02f: pop2
      // 030: invokeinterface net/minecraft/class_2561.method_27661 ()Lnet/minecraft/class_5250; 1
      // 035: astore 8
      // 037: ldc2_w -5381767452190778718
      // 03a: lload 1
      // 03b: pop2
      // 03c: pop2
      // 03d: getfield org/rusherhack/client/impl/C_77FF12.ρ Lorg/rusherhack/client/impl/C_3677EA;
      // 040: ldc2_w -5381212673826502654
      // 043: lload 1
      // 044: pop2
      // 045: pop2
      // 046: getfield org/rusherhack/client/impl/C_3677EA.Ā Lorg/rusherhack/core/setting/BooleanSetting;
      // 049: ldc2_w -5379766965418832540
      // 04c: lload 1
      // 04d: pop2
      // 04e: pop2
      // 04f: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 052: checkcast java/lang/Boolean
      // 055: ldc2_w -5380251763345666480
      // 058: lload 1
      // 059: pop2
      // 05a: pop2
      // 05b: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 05e: ifeq 283
      // 061: new java/util/StringJoiner
      // 064: dup
      // 065: getstatic org/rusherhack/client/impl/C_77FF12.e Ljava/lang/String;
      // 068: ldc2_w -5379679954034937326
      // 06b: lload 1
      // 06c: pop2
      // 06d: pop2
      // 06e: checkcast java/lang/String
      // 071: invokespecial java/util/StringJoiner.<init> (Ljava/lang/CharSequence;)V
      // 074: astore 0
      // 075: aload 5
      // 077: ldc2_w -5381767452190778718
      // 07a: lload 1
      // 07b: pop2
      // 07c: pop2
      // 07d: getfield org/rusherhack/client/impl/C_77FF12.ρ Lorg/rusherhack/client/impl/C_3677EA;
      // 080: ldc2_w -5381555689123439065
      // 083: lload 1
      // 084: pop2
      // 085: pop2
      // 086: getfield org/rusherhack/client/impl/C_3677EA.ϵ Lorg/rusherhack/core/setting/BooleanSetting;
      // 089: ldc2_w -5379766965418832540
      // 08c: lload 1
      // 08d: pop2
      // 08e: pop2
      // 08f: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 092: checkcast java/lang/Boolean
      // 095: ldc2_w -5380251763345666480
      // 098: lload 1
      // 099: pop2
      // 09a: pop2
      // 09b: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 09e: aload 3
      // 09f: ifnonnull 10c
      // 0a2: ifeq 0e3
      // 0a5: goto 0b5
      // 0a8: ldc2_w -5381058442266090830
      // 0ab: lload 1
      // 0ac: pop2
      // 0ad: pop2
      // 0ae: checkcast net/minecraft/class_151
      // 0b1: invokestatic org/rusherhack/client/impl/C_77FF12.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b4: athrow
      // 0b5: aload 0
      // 0b6: aload 5
      // 0b8: ldc2_w -5380698489174642800
      // 0bb: lload 1
      // 0bc: pop2
      // 0bd: pop2
      // 0be: getfield org/rusherhack/client/impl/C_77FF12.ʮ I
      // 0c1: invokedynamic makeConcatWithConstants (I)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "x\u0001" ]
      // 0c6: ldc2_w -5381616099556443910
      // 0c9: lload 1
      // 0ca: pop2
      // 0cb: pop2
      // 0cc: checkcast java/lang/CharSequence
      // 0cf: invokevirtual java/util/StringJoiner.add (Ljava/lang/CharSequence;)Ljava/util/StringJoiner;
      // 0d2: pop
      // 0d3: goto 0e3
      // 0d6: ldc2_w -5381058442266090830
      // 0d9: lload 1
      // 0da: pop2
      // 0db: pop2
      // 0dc: checkcast net/minecraft/class_151
      // 0df: invokestatic org/rusherhack/client/impl/C_77FF12.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e2: athrow
      // 0e3: aload 5
      // 0e5: ldc2_w -5381767452190778718
      // 0e8: lload 1
      // 0e9: pop2
      // 0ea: pop2
      // 0eb: getfield org/rusherhack/client/impl/C_77FF12.ρ Lorg/rusherhack/client/impl/C_3677EA;
      // 0ee: ldc2_w -5379872980024564856
      // 0f1: lload 1
      // 0f2: pop2
      // 0f3: pop2
      // 0f4: getfield org/rusherhack/client/impl/C_3677EA.R Lorg/rusherhack/core/setting/BooleanSetting;
      // 0f7: ldc2_w -5379766965418832540
      // 0fa: lload 1
      // 0fb: pop2
      // 0fc: pop2
      // 0fd: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 100: checkcast java/lang/Boolean
      // 103: ldc2_w -5380251763345666480
      // 106: lload 1
      // 107: pop2
      // 108: pop2
      // 109: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 10c: aload 3
      // 10d: ifnonnull 16a
      // 110: ifeq 160
      // 113: goto 123
      // 116: ldc2_w -5381058442266090830
      // 119: lload 1
      // 11a: pop2
      // 11b: pop2
      // 11c: checkcast net/minecraft/class_151
      // 11f: invokestatic org/rusherhack/client/impl/C_77FF12.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 122: athrow
      // 123: aload 0
      // 124: aload 5
      // 126: ldc2_w -5380749906154023248
      // 129: lload 1
      // 12a: pop2
      // 12b: pop2
      // 12c: invokevirtual org/rusherhack/client/impl/C_C7689E.Ԙ ()D
      // 12f: bipush 5
      // 130: bipush 2
      // 131: ishr
      // 132: dup
      // 133: dup
      // 134: pop2
      // 135: ldc2_w -5380139083732432759
      // 138: lload 1
      // 139: pop2
      // 13a: pop2
      // 13b: invokestatic org/rusherhack/core/utils/MathUtils.round (DI)D
      // 13e: invokedynamic makeConcatWithConstants (D)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001m" ]
      // 143: ldc2_w -5381616099556443910
      // 146: lload 1
      // 147: pop2
      // 148: pop2
      // 149: checkcast java/lang/CharSequence
      // 14c: invokevirtual java/util/StringJoiner.add (Ljava/lang/CharSequence;)Ljava/util/StringJoiner;
      // 14f: pop
      // 150: goto 160
      // 153: ldc2_w -5381058442266090830
      // 156: lload 1
      // 157: pop2
      // 158: pop2
      // 159: checkcast net/minecraft/class_151
      // 15c: invokestatic org/rusherhack/client/impl/C_77FF12.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 15f: athrow
      // 160: aload 0
      // 161: ldc2_w -5381027056960110393
      // 164: lload 1
      // 165: pop2
      // 166: pop2
      // 167: invokevirtual java/util/StringJoiner.length ()I
      // 16a: ifle 283
      // 16d: ldc2_w -5381722834084590257
      // 170: lload 1
      // 171: pop2
      // 172: pop2
      // 173: getstatic net/minecraft/class_2583.field_24360 Lnet/minecraft/class_2583;
      // 176: ldc2_w -5379947298254987314
      // 179: lload 1
      // 17a: pop2
      // 17b: pop2
      // 17c: getstatic net/minecraft/class_124.field_1080 Lnet/minecraft/class_124;
      // 17f: ldc2_w -5379338781406861968
      // 182: lload 1
      // 183: pop2
      // 184: pop2
      // 185: checkcast net/minecraft/class_124
      // 188: invokevirtual net/minecraft/class_2583.method_10977 (Lnet/minecraft/class_124;)Lnet/minecraft/class_2583;
      // 18b: astore 6
      // 18d: ldc2_w -5381722834084590257
      // 190: lload 1
      // 191: pop2
      // 192: pop2
      // 193: getstatic net/minecraft/class_2583.field_24360 Lnet/minecraft/class_2583;
      // 196: aload 5
      // 198: ldc2_w -5381767452190778718
      // 19b: lload 1
      // 19c: pop2
      // 19d: pop2
      // 19e: getfield org/rusherhack/client/impl/C_77FF12.ρ Lorg/rusherhack/client/impl/C_3677EA;
      // 1a1: ldc2_w -5379726394165867720
      // 1a4: lload 1
      // 1a5: pop2
      // 1a6: pop2
      // 1a7: getfield org/rusherhack/client/impl/C_3677EA.ƕ Lorg/rusherhack/client/api/setting/ColorSetting;
      // 1aa: ldc2_w -5379575280723794023
      // 1ad: lload 1
      // 1ae: pop2
      // 1af: pop2
      // 1b0: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getValueRGB ()I
      // 1b3: ldc2_w -5381124195669359167
      // 1b6: lload 1
      // 1b7: pop2
      // 1b8: pop2
      // 1b9: invokevirtual net/minecraft/class_2583.method_36139 (I)Lnet/minecraft/class_2583;
      // 1bc: astore 7
      // 1be: ldc "\t"
      // 1c0: ldc2_w -5379448532293853096
      // 1c3: lload 1
      // 1c4: pop2
      // 1c5: pop2
      // 1c6: checkcast java/lang/String
      // 1c9: ldc2_w -5380322026378747320
      // 1cc: lload 1
      // 1cd: pop2
      // 1ce: pop2
      // 1cf: checkcast java/lang/String
      // 1d2: invokestatic net/minecraft/class_2561.method_43470 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 1d5: dup
      // 1d6: astore 4
      // 1d8: ldc "5"
      // 1da: ldc2_w -5379679954034937326
      // 1dd: lload 1
      // 1de: pop2
      // 1df: pop2
      // 1e0: checkcast java/lang/String
      // 1e3: ldc2_w -5380322026378747320
      // 1e6: lload 1
      // 1e7: pop2
      // 1e8: pop2
      // 1e9: checkcast java/lang/String
      // 1ec: invokestatic net/minecraft/class_2561.method_43470 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 1ef: aload 6
      // 1f1: ldc2_w -5380083872925188178
      // 1f4: lload 1
      // 1f5: pop2
      // 1f6: pop2
      // 1f7: checkcast net/minecraft/class_2583
      // 1fa: invokevirtual net/minecraft/class_5250.method_27696 (Lnet/minecraft/class_2583;)Lnet/minecraft/class_5250;
      // 1fd: ldc2_w -5381415384277549761
      // 200: lload 1
      // 201: pop2
      // 202: pop2
      // 203: checkcast net/minecraft/class_2561
      // 206: invokevirtual net/minecraft/class_5250.method_10852 (Lnet/minecraft/class_2561;)Lnet/minecraft/class_5250;
      // 209: aload 4
      // 20b: aload 0
      // 20c: ldc2_w -5379327331850898473
      // 20f: lload 1
      // 210: pop2
      // 211: pop2
      // 212: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 215: ldc2_w -5380322026378747320
      // 218: lload 1
      // 219: pop2
      // 21a: pop2
      // 21b: checkcast java/lang/String
      // 21e: invokestatic net/minecraft/class_2561.method_43470 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 221: aload 7
      // 223: ldc2_w -5380083872925188178
      // 226: lload 1
      // 227: pop2
      // 228: pop2
      // 229: checkcast net/minecraft/class_2583
      // 22c: invokevirtual net/minecraft/class_5250.method_27696 (Lnet/minecraft/class_2583;)Lnet/minecraft/class_5250;
      // 22f: ldc2_w -5381415384277549761
      // 232: lload 1
      // 233: pop2
      // 234: pop2
      // 235: checkcast net/minecraft/class_2561
      // 238: invokevirtual net/minecraft/class_5250.method_10852 (Lnet/minecraft/class_2561;)Lnet/minecraft/class_5250;
      // 23b: aload 4
      // 23d: ldc "t"
      // 23f: ldc2_w -5379448532293853096
      // 242: lload 1
      // 243: pop2
      // 244: pop2
      // 245: checkcast java/lang/String
      // 248: invokestatic org/rusherhack/core/utils/Pair.$ (Ljava/lang/String;)Ljava/lang/String;
      // 24b: ldc2_w -5380322026378747320
      // 24e: lload 1
      // 24f: pop2
      // 250: pop2
      // 251: checkcast java/lang/String
      // 254: invokestatic net/minecraft/class_2561.method_43470 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 257: aload 6
      // 259: ldc2_w -5380083872925188178
      // 25c: lload 1
      // 25d: pop2
      // 25e: pop2
      // 25f: checkcast net/minecraft/class_2583
      // 262: invokevirtual net/minecraft/class_5250.method_27696 (Lnet/minecraft/class_2583;)Lnet/minecraft/class_5250;
      // 265: ldc2_w -5381415384277549761
      // 268: lload 1
      // 269: pop2
      // 26a: pop2
      // 26b: checkcast net/minecraft/class_2561
      // 26e: invokevirtual net/minecraft/class_5250.method_10852 (Lnet/minecraft/class_2561;)Lnet/minecraft/class_5250;
      // 271: aload 8
      // 273: aload 4
      // 275: ldc2_w -5381415384277549761
      // 278: lload 1
      // 279: pop2
      // 27a: pop2
      // 27b: checkcast net/minecraft/class_2561
      // 27e: invokevirtual net/minecraft/class_5250.method_10852 (Lnet/minecraft/class_2561;)Lnet/minecraft/class_5250;
      // 281: pop2
      // 282: pop2
      // 283: aload 8
      // 285: areturn
   }

   @Override
   public void tick() {
      long var1 = c ^ 2180801963614L;
      C_77FF12 var3 = this;
      int var10002 = 5 >> 3;
      super.tick();
      boolean var10004 = true;
      long var10003 = -4161918963750150914L;
      this.ʮ = var10002;
      long var10001 = -4162103155298296343L;
      var10001 = -4162953004344282580L;
      Iterator var5;
      Iterator var10000 = var5 = super.ԝ.iterator();

      while (true) {
         var10001 = -4162872332901510921L;
         if (!var10000.hasNext()) {
            return;
         }

         var10001 = -4163444813472730891L;
         class_1542 var4 = (class_1542)((class_1297)var5.next());
         var10000 = var5;
         var10003 = -4161918963750150914L;
         var10002 = var3.ʮ;
         long var14 = -4162081238146584545L;
         class_1799 var12 = var4.method_6983();
         long var15 = -4162752159635478841L;
         var10002 += var12.method_7947();
         var10003 = -4161918963750150914L;
         var3.ʮ = var10002;
      }
   }

   static {
      c();
      long var0 = c ^ 104863776657523L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("\u0089\u0004¬½\u0017|pí".getBytes("ISO-8859-1"));
      String var5 = b(var4).intern();
      byte var10001 = -1;
      e = var5;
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

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (m[var4] != null) {
         return var4;
      } else {
         Object var5 = l[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 3;
               case 1 -> 27;
               case 2 -> 42;
               case 3 -> 45;
               case 4 -> 50;
               case 5 -> 47;
               case 6 -> 5;
               case 7 -> 39;
               case 8 -> 51;
               case 9 -> 4;
               case 10 -> 55;
               case 11 -> 11;
               case 12 -> 53;
               case 13 -> 59;
               case 14 -> 38;
               case 15 -> 33;
               case 16 -> 22;
               case 17 -> 25;
               case 18 -> 18;
               case 19 -> 13;
               case 20 -> 30;
               case 21 -> 62;
               case 22 -> 28;
               case 23 -> 48;
               case 24 -> 58;
               case 25 -> 12;
               case 26 -> 19;
               case 27 -> 40;
               case 28 -> 17;
               case 29 -> 21;
               case 30 -> 29;
               case 31 -> 41;
               case 32 -> 15;
               case 33 -> 0;
               case 34 -> 20;
               case 35 -> 46;
               case 36 -> 37;
               case 37 -> 1;
               case 38 -> 63;
               case 39 -> 56;
               case 40 -> 34;
               case 41 -> 54;
               case 42 -> 24;
               case 43 -> 7;
               case 44 -> 26;
               case 45 -> 14;
               case 46 -> 8;
               case 47 -> 16;
               case 48 -> 57;
               case 49 -> 6;
               case 50 -> 31;
               case 51 -> 52;
               case 52 -> 44;
               case 53 -> 49;
               case 54 -> 32;
               case 55 -> 43;
               case 56 -> 10;
               case 57 -> 2;
               case 58 -> 35;
               case 59 -> 23;
               case 60 -> 36;
               case 61 -> 61;
               case 62 -> 60;
               default -> 9;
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

            m[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void c() {
      l[0] = "\u0014MN$kh\bWLxq|\u0018T\u0007ivo\u001e\u0011\\~pq\b\u0011ykpo";
      l[1] = "\u000110\b,D\n>!GQ\\\u00199(\u000e";
      l[2] = "/VwU)^/V`\t%Q5\u001d`\u0017%D2l1N|\u0004";
      l[3] = "E[D*[-E[SvW\"_\u0010ShW7Xa\u00016\u0002";
      l[4] = "\"kx\u0001xT)diN\u0019Z\"om\u0014";
      l[5] = "U\t(/S\u0005I\u0013*sI\u0011Y\u0010abN\u0002_U<dU\u0004S\u0015(/r\u0015N\u000f&oF";
      l[6] = "FLDr\u0007\u007fZVF.\u001dkJU\r?\u0019cLPWr\u001cgYR\r҂";
      l[7] = "/mz/q\u001a3wxsk\u000e#t3bo\u0006%qi/b\u001f)1ndw\u001b)qz/@\u0000,poRf\u001b4vsf";
      l[8] = "m<\u0012o\"~q&\u001038ja%[\"<bg \u0001o1{k`\u0013$1\u007fw<\u0010o3do#\u0014/4%c<\u0012o\u0012gm-\u001e\u00135mg<\u0010/3n";
      l[9] = int.class;
      m[9] = "java/lang/Integer";
      l[10] = "\u0007k@pw#\u0007kW,{,\u001d W2{9\u001aQ\u0001l/z";
      l[11] = "0\u000b;}*U,\u00119!0A<\u0012r07R:W/6,T6\u0017;}\u001aO0\u0015926s:\r(:6G";
      l[12] = "-\u0006\u0015i8I-\u0006\u000254F7M\u0002+4S0<Src\u0011";
      l[13] = "\u0014\\bgM4\u001fSs(!7\u0011Qqg\r";
      l[14] = boolean.class;
      m[14] = "java/lang/Boolean";
      l[15] = "\b+5Hm[\u001417\u0014wO\u00042|\u0005p\\\u0002w'\u0012vB\u0014w\u001f\u0007kF2-;\nl";
      l[16] = double.class;
      m[16] = "java/lang/Double";
      l[17] = "C!r\u0004Oc_;pXUwO8;IQ\u007fI=a\u0004T{\\?;կ";
      l[18] = "\u0019t$D\f\u007f\u0005n&\u0018\u0016k\u0015mm\t\u0012c\u0013h7D\u0017g\u0006jmȦ";
      l[19] = "w.[\u0011\u0007Ew.LM\u000bJmeLS\u000b_j\u0014\u001e\n[";
      l[20] = "$\u0000\u0007/kC:\b\u001d`\u0016B<\b\u001f)\u000fY'\u000f\u0014<";
      l[21] = "\u0010#xDHQ\u0010#o\u0018D^\nho\u0006DK\r\u0019=]\u001c\n";
      l[22] = "^gn;tt+Ge4e;V_v3lr>";
      l[23] = "\u001dLGV$\u0010\u0016CV\u0019I\u0014\u0016_bR{\t\u0012CRR";
      l[24] = "Z\u00044iF#D\f.&!\"U\u0017#|\u0007$";
      l[25] = "RY(\u001b5zLQ2TWfKL";
      l[26] = "\u0018VA;9\b\u0018VVg5\u0007\u0002\u001dVy5\u0012\u0005l\u0004\"mX";
      l[27] = "|zB>\u00120|zUb\u001e?f1U|\u001e*a@\u0007%Kk";
      l[28] = "~\u0006I\n!,~\u0006^V-#dM^H-6c<\f\u0016u|";
      l[29] = "7Et5v:dS>\u0004%V%\u001ca=0)0Wa\u0004yf0\u0015={l-0,";
      l[30] = "r\u0019r7\u000b\u001e+W=7`\u001a&\u001bbj\f(r_32_\u007fq\nyp\u000eOz_rg`F5\u00178f\u0001\u001f{X8\r";
      l[31] = "SMA\n[\u0012F\u0006A3\u001c\u0004G\u0000It\fm\u0018\u0016\u001c_\u0013S^\u0007]Wb\u001d\u0013\u0018\u001d\n\u001d\bX\u0018$";
      l[32] = "p(~[\u000eE(hp\u0012cQ!lK\u0003\u0007C!\u0010.\u0001[R=.h\u0010\u001aZL";
      l[33] = "wrG\"<G-y[5[ƫK$Zb\"Prv\u0017d7";
      l[34] = "(,Y9\u001e_l']0~\u0011\u0015,\u000f'G\u0004j9D'~M%9\u0006{\u0001Xn9?";
      l[35] = "KcDYh\u0016\u0019.BL\u000e@\u001ao\"IjR\u001aI3j\u000e\u0011\u0012c\u0005\u001fjQNx\u0016 ";
      l[36] = "-#\u0000YZ)|~\u0001@g&\u007fgQN\u000b\u0014($\u000f\u0018YC+eA\u0013\f\"r+\u000e\u0013g|**A\u0014\r-w+X)";
      l[37] = "rr\u0012ZC>h,\u0013\u001b'h\u007f2Q*\u001ce*.\\\u0014Ztk&-";
      l[38] = "\u000eZT\u001c!;\u0005\u000f_\u000bOeUZK\r\u00182\f\u0007\u0017aufOJAQ~3D]";
      l[39] = "?d\u001a%\u001ebeo\u00062yI\u00031\u00074Gb{n\u000f=\u0012";
      l[40] = "HZMv\u0007\u0019\u0015\u000e\u000e1h\u0001\u0015HWh\u00043B\u000b\t1QdG\f\u0006\u007fU\u000e\u0016Q\u0007fh";
      l[41] = "Brw}\u0013(\u001f&4:|0\u001f`mc\u0010\u0002N'1;DU\u0002,h=E*\u0017gh\u0004CmCl0n\u00120Bu\r";
      l[42] = ",\u0003M\u0011=[qDM\u001a\\\u000fzY\u0012F5\u0003CW\u0012V1e,A\fT8\u001d~E\u0016Y\\";
      l[43] = "\t\u0002\u0011\u0004*E\u0005M\u0003[TE\u0007\u0000\n\nTU\u000fGQ\u0005$\u000fP\u0011\u000bfjZ\u0010\u0004S\u0002*\u0006\u000b\u0017l\f;\u0005]\u001e\u001cVdS\u0007}";
      l[44] = "*m6\u007fT\u00074+'\u007f1\u00076y#xM\u00010\u00149!\u000e\u0016.$#\u007f\u000fWJ";
      l[45] = "E<V\n\u0013\u0005X2\u001b[aUF3O\r6\u0005\u001fc\u0011a\u0003YZ5Y_\u001eW\u0017d";
      l[46] = ".\t\u0003\u0006J\u00074W\u0002G.W'Bz\u001b^KN\bC\fQS6ZG\u0016\\7";
      l[47] = "\u0004U\u0004'>\r\u0004Y\u000fy\u0000P\bK\u000bxlbZ\u0006W \u0000\u000b\u0000G\u0012 dK\\\\\u0001\u001f";
      l[48] = "Nl\u0011nw\u0016N1Ue\rԻ%`SpcKD~\u0015ac";
      l[49] = "^4;b;w\u0007g9%KhQu#z'Z\u00028s&Kl^f{#slRm%\u001d";
      l[50] = "3\u001a\u0004c}\u00073G@h\u0007ԯX\u001cP(:\\(F\u000f~`?";
      l[51] = "\"\f]`\u007fX'P\u0002k\u001eʞITZag\u0007-\u0014\u0006zt";
      l[52] = "\u000eQCvP[TZ_a7Ģ2\u0004^g\t[J[Vn\\";
      l[53] = "E!\u0010\u000f,e\u001co_\u000fGa\u0011#\u0000R+SGaY\u000ev\u0004B:\u0010Lx`\u0002f\u000b_G=\u0002/Z^&dL`Z5";
      l[54] = "\u000e\u001aOOI6\u000bF\u0010D(=e\u0010@[X,\n\u0002\u0016\u0000LV\t\u0011HNR9\u001bG\u0013Z(";
      l[55] = "daJX\u000e?c1L\u001dibd>\u001c^\t\u00067=\u0003[Vbwa\u0018Hi";
      l[56] = "\u0019!ahu\u001d\u001e:g~\f\u0001\u0019/dc`3Jh:44dD=~}c\u0019\u0019i=:\f";
      l[57] = "\u00009d6RUQde/oZR}5!\u0003h\u00069e{U?\u000fo/?\u0000BR;lxo\u0000\u00070%{\u0005QZ1<F";
      l[58] = "=Q[\u0002h\f8\r\u0004\t\tºVZK\u0016e\u0015/]P\u0010s";
      l[59] = "\nsG\u0004:\u0001Px[\u0013]Ώ6wE\u0019'\u001aYv\u0011\u001cgp";
      l[60] = "%8\u0014\rW4 dK\u00066ΝNb\u001c\u0011N3?8\u0017\rY";
      l[61] = "YE&.\u0007m\u0000\u000bi.lb\u0001V2x;6\\\u0000h,l5\u001eKl\u007f\rlP\u0004l";
      l[62] = "\u001bIzxh \u001c\u0019|=\u000fp\u001a\u001cCm2k\nO-{1r\np.;6c\u0011I)k0&v";
      l[63] = "_?D\u001b\"\u0016\u00054X\fEΚcjY\n{\u0016\u001b5Q\u0003.";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = l[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(m[var4]);
            l[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field e(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field f(Class var0, String var1, Class var2) {
      Field var3 = e(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = f(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field k(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = l[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = m[var4];
         int var7 = var6.indexOf(8);
         Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = e(var12, var10, var11);
            if (var13 != null) {
               l[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = f(var14[var15], var10, var11);
                  if (var13 != null) {
                     l[var4] = var13;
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
               var12 = j(338563554428397L, 0L);
            }
         }
      }
   }

   private static Method e(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method f(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = e(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = f(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method l(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = l[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = m[var4];
         int var7 = var6.indexOf(8);
         Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = j(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = e(var23, var10, var15, var13, var14);
            if (var26 != null) {
               l[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = j(338563554428397L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = f(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     l[var4] = var19;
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
               var23 = j(338563554428397L, 0L);
            }
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 229 && var8 != 163 && var8 != 'M' && var8 != 214) {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'N') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 192) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 229) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 163) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'M') {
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

   private static Object c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = c(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_77FF12" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
