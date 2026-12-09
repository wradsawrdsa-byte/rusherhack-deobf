package org.rusherhack.core.utils;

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
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public final class Version implements Comparable<Version> {
   private final int Η;
   private final int Ζ;
   private final int ɀ;
   private static int[] Ӈ;
   private static final long a = C_D10D50.a(3561958563198445128L, 1664125618264486091L, MethodHandles.lookup().lookupClass()).a(220105496295777L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;
   private static final Object[] h = new Object[34];
   private static final String[] i = new String[34];

   @Override
   public int hashCode() {
      long var1 = a ^ 86229099395768L;
      long var10001 = -8248625598544864745L;
      int var10000 = this.Ζ;
      int var5 = b<"t">(520, 698824254064125389L ^ var1);
      boolean var10003 = true;
      var10000 *= var5;
      long var10002 = -8248707966754348995L;
      int var6 = this.Η;
      int var7 = b<"t">(21736, 6543241148524933932L ^ var1);
      boolean var10004 = true;
      var10000 += var6 * var7;
      var10002 = -8249257344331778683L;
      return var10000 + this.ɀ;
   }

   public int getPatch() {
      long var1 = a ^ 132686325963547L;
      long var10001 = 7793469154028655654L;
      return this.ɀ;
   }

   public static Version fromString(String var0) {
      long var1 = a ^ 134491846510831L;
      int var10001 = 32674;
      long var10002 = 843022087771475728L ^ var1;
      var10002 = -4621454541347618637L;
      String var10 = "[^0-9.]";
      long var10003 = -4625187844855859777L;
      String var10000 = var0.replaceAll(var10, "");
      var10001 = (short)13114;
      var10002 = 5771550802529026953L ^ var1;
      var10002 = -4621476884731046103L;
      String var12 = "ml";
      var10002 = -4623341662063888240L;
      String[] var3 = var10000.split(var12);
      boolean var19 = true;
      int[] var8 = new int[3];
      boolean var20 = true;
      int[] var7 = var8;
      int var9 = 3 & 4;
      boolean var21 = true;
      int var5 = var9;

      try {
         while (var9 < var3.length) {
            var10001 = var5;
            String var22 = var3[var5];
            var10003 = -4624495742032945887L;
            int var23 = Integer.parseInt(var22);
            var5++;
            var7[var10001] = var23;
            var9 = var5;
         }
      } catch (class_151 var6) {
         long var13 = -4625040848574863231L;
         throw a(var6);
      }

      int var26 = 3 >> 2;
      boolean var10005 = true;
      int var24 = var7[var26];
      int var10006 = 2 ^ 3;
      int var27 = var7[2 ^ 3];
      boolean var10007 = true;
      return new Version(var24, var27, var7[2]);
   }

   public static String $(String param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/core/utils/Version.a J
      // 03: ldc2_w 40275854654148
      // 06: lxor
      // 07: lstore 1
      // 08: aload 0
      // 09: astore 5
      // 0b: bipush 3
      // 0c: bipush 5
      // 0d: ixor
      // 0e: bipush 4
      // 0f: ishl
      // 10: bipush 3
      // 11: bipush 2
      // 12: ishl
      // 13: bipush 2
      // 14: bipush 3
      // 15: ixor
      // 16: ixor
      // 17: ixor
      // 18: bipush 3
      // 19: bipush 5
      // 1a: ixor
      // 1b: bipush 4
      // 1c: ishl
      // 1d: bipush 3
      // 1e: bipush 2
      // 1f: bipush 3
      // 20: ixor
      // 21: ishl
      // 22: ixor
      // 23: bipush 2
      // 24: bipush 5
      // 25: ixor
      // 26: bipush 4
      // 27: ishl
      // 28: bipush 4
      // 29: bipush 5
      // 2a: bipush 2
      // 2b: ishr
      // 2c: ishl
      // 2d: ixor
      // 2e: aload 5
      // 30: checkcast java/lang/String
      // 33: dup
      // 34: astore 5
      // 36: ldc2_w 5618354744836286463
      // 39: lload 1
      // 3a: pop2
      // 3b: pop2
      // 3c: invokevirtual java/lang/String.length ()I
      // 3f: dup
      // 40: newarray 5
      // 42: bipush 1
      // 43: dup
      // 44: pop2
      // 45: swap
      // 46: bipush 4
      // 47: bipush 5
      // 48: ixor
      // 49: isub
      // 4a: dup_x2
      // 4b: istore 0
      // 4c: astore 3
      // 4d: istore 6
      // 4f: dup_x2
      // 50: pop2
      // 51: istore 4
      // 53: iflt a7
      // 56: aload 3
      // 57: aload 5
      // 59: iload 0
      // 5a: dup_x1
      // 5b: ldc2_w 5618837053119938941
      // 5e: lload 1
      // 5f: pop2
      // 60: pop2
      // 61: invokevirtual java/lang/String.charAt (I)C
      // 64: iinc 0 -1
      // 67: iload 4
      // 69: ixor
      // 6a: i2c
      // 6b: castore
      // 6c: iload 0
      // 6d: iflt a7
      // 70: goto 80
      // 73: ldc2_w 5619317141371673258
      // 76: lload 1
      // 77: pop2
      // 78: pop2
      // 79: checkcast net/minecraft/class_151
      // 7c: invokestatic org/rusherhack/core/utils/Version.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 7f: athrow
      // 80: aload 3
      // 81: aload 5
      // 83: iload 0
      // 84: iinc 0 -1
      // 87: dup_x1
      // 88: ldc2_w 5618837053119938941
      // 8b: lload 1
      // 8c: pop2
      // 8d: pop2
      // 8e: invokevirtual java/lang/String.charAt (I)C
      // 91: iload 6
      // 93: ixor
      // 94: i2c
      // 95: castore
      // 96: iload 0
      // 97: goto 53
      // 9a: ldc2_w 5619317141371673258
      // 9d: lload 1
      // 9e: pop2
      // 9f: pop2
      // a0: checkcast net/minecraft/class_151
      // a3: invokestatic org/rusherhack/core/utils/Version.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // a6: athrow
      // a7: new java/lang/String
      // aa: dup
      // ab: aload 3
      // ac: invokespecial java/lang/String.<init> ([C)V
      // af: areturn
   }

   public int getMinor() {
      long var1 = a ^ 39052445397151L;
      long var10001 = -8673407150059935206L;
      return this.Η;
   }

   public int compareTo(Version param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/core/utils/Version.a J
      // 003: ldc2_w 82068219588941
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 5075572874181214602
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/core/utils/Timer.Џ ()I
      // 011: istore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 1
      // 018: ldc2_w 5076676596540101090
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/core/utils/Version.Ζ I
      // 021: aload 0
      // 022: ldc2_w 5076676596540101090
      // 025: lload 2
      // 026: pop2
      // 027: pop2
      // 028: getfield org/rusherhack/core/utils/Version.Ζ I
      // 02b: iload 4
      // 02d: ifeq 07a
      // 030: if_icmpeq 066
      // 033: goto 043
      // 036: ldc2_w 5076327711118053667
      // 039: lload 2
      // 03a: pop2
      // 03b: pop2
      // 03c: checkcast net/minecraft/class_151
      // 03f: invokestatic org/rusherhack/core/utils/Version.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 042: athrow
      // 043: aload 1
      // 044: ldc2_w 5076676596540101090
      // 047: lload 2
      // 048: pop2
      // 049: pop2
      // 04a: getfield org/rusherhack/core/utils/Version.Ζ I
      // 04d: aload 0
      // 04e: ldc2_w 5076676596540101090
      // 051: lload 2
      // 052: pop2
      // 053: pop2
      // 054: getfield org/rusherhack/core/utils/Version.Ζ I
      // 057: isub
      // 058: ireturn
      // 059: ldc2_w 5076327711118053667
      // 05c: lload 2
      // 05d: pop2
      // 05e: pop2
      // 05f: checkcast net/minecraft/class_151
      // 062: invokestatic org/rusherhack/core/utils/Version.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 065: athrow
      // 066: aload 1
      // 067: ldc2_w 5076602423933004744
      // 06a: lload 2
      // 06b: pop2
      // 06c: pop2
      // 06d: getfield org/rusherhack/core/utils/Version.Η I
      // 070: aload 0
      // 071: ldc2_w 5076602423933004744
      // 074: lload 2
      // 075: pop2
      // 076: pop2
      // 077: getfield org/rusherhack/core/utils/Version.Η I
      // 07a: iload 4
      // 07c: ifeq 0c9
      // 07f: if_icmpeq 0b5
      // 082: goto 092
      // 085: ldc2_w 5076327711118053667
      // 088: lload 2
      // 089: pop2
      // 08a: pop2
      // 08b: checkcast net/minecraft/class_151
      // 08e: invokestatic org/rusherhack/core/utils/Version.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 091: athrow
      // 092: aload 1
      // 093: ldc2_w 5076602423933004744
      // 096: lload 2
      // 097: pop2
      // 098: pop2
      // 099: getfield org/rusherhack/core/utils/Version.Η I
      // 09c: aload 0
      // 09d: ldc2_w 5076602423933004744
      // 0a0: lload 2
      // 0a1: pop2
      // 0a2: pop2
      // 0a3: getfield org/rusherhack/core/utils/Version.Η I
      // 0a6: isub
      // 0a7: ireturn
      // 0a8: ldc2_w 5076327711118053667
      // 0ab: lload 2
      // 0ac: pop2
      // 0ad: pop2
      // 0ae: checkcast net/minecraft/class_151
      // 0b1: invokestatic org/rusherhack/core/utils/Version.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b4: athrow
      // 0b5: aload 1
      // 0b6: ldc2_w 5076054763848056432
      // 0b9: lload 2
      // 0ba: pop2
      // 0bb: pop2
      // 0bc: getfield org/rusherhack/core/utils/Version.ɀ I
      // 0bf: aload 0
      // 0c0: ldc2_w 5076054763848056432
      // 0c3: lload 2
      // 0c4: pop2
      // 0c5: pop2
      // 0c6: getfield org/rusherhack/core/utils/Version.ɀ I
      // 0c9: iload 4
      // 0cb: ifeq 106
      // 0ce: if_icmpeq 104
      // 0d1: goto 0e1
      // 0d4: ldc2_w 5076327711118053667
      // 0d7: lload 2
      // 0d8: pop2
      // 0d9: pop2
      // 0da: checkcast net/minecraft/class_151
      // 0dd: invokestatic org/rusherhack/core/utils/Version.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e0: athrow
      // 0e1: aload 1
      // 0e2: ldc2_w 5076054763848056432
      // 0e5: lload 2
      // 0e6: pop2
      // 0e7: pop2
      // 0e8: getfield org/rusherhack/core/utils/Version.ɀ I
      // 0eb: aload 0
      // 0ec: ldc2_w 5076054763848056432
      // 0ef: lload 2
      // 0f0: pop2
      // 0f1: pop2
      // 0f2: getfield org/rusherhack/core/utils/Version.ɀ I
      // 0f5: isub
      // 0f6: ireturn
      // 0f7: ldc2_w 5076327711118053667
      // 0fa: lload 2
      // 0fb: pop2
      // 0fc: pop2
      // 0fd: checkcast net/minecraft/class_151
      // 100: invokestatic org/rusherhack/core/utils/Version.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 103: athrow
      // 104: bipush 0
      // 105: bipush 1
      // 106: dup
      // 107: pop2
      // 108: ireturn
   }

   public Version(int var1, int var2, int var3) {
      this.Ζ = var1;
      this.Η = var2;
      this.ɀ = var3;
   }

   public String getString(boolean param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/core/utils/Version.a J
      // 03: ldc2_w 26088654819151
      // 06: lxor
      // 07: lstore 2
      // 08: aload 0
      // 09: astore 5
      // 0b: ldc2_w -544280542481367160
      // 0e: lload 2
      // 0f: pop2
      // 10: pop2
      // 11: invokestatic org/rusherhack/core/utils/Timer.Џ ()I
      // 14: new java/lang/StringBuilder
      // 17: dup
      // 18: invokespecial java/lang/StringBuilder.<init> ()V
      // 1b: astore 0
      // 1c: istore 4
      // 1e: iload 1
      // 1f: aload 0
      // 20: aload 5
      // 22: ldc2_w -544469987530870816
      // 25: lload 2
      // 26: pop2
      // 27: pop2
      // 28: getfield org/rusherhack/core/utils/Version.Ζ I
      // 2b: ldc2_w -543850986870782660
      // 2e: lload 2
      // 2f: pop2
      // 30: pop2
      // 31: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 34: aload 0
      // 35: ldc "\u0012"
      // 37: ldc2_w -541234051518806253
      // 3a: lload 2
      // 3b: pop2
      // 3c: pop2
      // 3d: checkcast java/lang/String
      // 40: ldc2_w -544762484973354673
      // 43: lload 2
      // 44: pop2
      // 45: pop2
      // 46: checkcast java/lang/String
      // 49: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 4c: aload 0
      // 4d: aload 5
      // 4f: ldc2_w -544396690288126518
      // 52: lload 2
      // 53: pop2
      // 54: pop2
      // 55: getfield org/rusherhack/core/utils/Version.Η I
      // 58: ldc2_w -543850986870782660
      // 5b: lload 2
      // 5c: pop2
      // 5d: pop2
      // 5e: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 61: pop
      // 62: pop2
      // 63: iload 4
      // 65: ifeq 96
      // 68: ifne 99
      // 6b: goto 7b
      // 6e: ldc2_w -544689051123683551
      // 71: lload 2
      // 72: pop2
      // 73: pop2
      // 74: checkcast net/minecraft/class_151
      // 77: invokestatic org/rusherhack/core/utils/Version.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 7a: athrow
      // 7b: aload 5
      // 7d: ldc2_w -543921873348198286
      // 80: lload 2
      // 81: pop2
      // 82: pop2
      // 83: getfield org/rusherhack/core/utils/Version.ɀ I
      // 86: goto 96
      // 89: ldc2_w -544689051123683551
      // 8c: lload 2
      // 8d: pop2
      // 8e: pop2
      // 8f: checkcast net/minecraft/class_151
      // 92: invokestatic org/rusherhack/core/utils/Version.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 95: athrow
      // 96: ifeq d7
      // 99: aload 0
      // 9a: ldc "l"
      // 9c: ldc2_w -541176695561842551
      // 9f: lload 2
      // a0: pop2
      // a1: pop2
      // a2: checkcast java/lang/String
      // a5: ldc2_w -544762484973354673
      // a8: lload 2
      // a9: pop2
      // aa: pop2
      // ab: checkcast java/lang/String
      // ae: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // b1: aload 0
      // b2: aload 5
      // b4: ldc2_w -543921873348198286
      // b7: lload 2
      // b8: pop2
      // b9: pop2
      // ba: getfield org/rusherhack/core/utils/Version.ɀ I
      // bd: ldc2_w -543850986870782660
      // c0: lload 2
      // c1: pop2
      // c2: pop2
      // c3: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // c6: pop2
      // c7: goto d7
      // ca: ldc2_w -544689051123683551
      // cd: lload 2
      // ce: pop2
      // cf: pop2
      // d0: checkcast net/minecraft/class_151
      // d3: invokestatic org/rusherhack/core/utils/Version.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // d6: athrow
      // d7: aload 0
      // d8: ldc2_w -544525068523354533
      // db: lload 2
      // dc: pop2
      // dd: pop2
      // de: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // e1: areturn
   }

   public int getMajor() {
      long var1 = a ^ 1235099365158L;
      long var10001 = -7487038890923782263L;
      return this.Ζ;
   }

   @Override
   public String toString() {
      long var1 = a ^ 11332675304824L;
      int var10001 = 5 >> 2;
      int var10003 = 5 >> 2;
      long var10002 = -3871948212640275393L;
      return this.getString((boolean)var10001);
   }

   @Override
   public boolean equals(Object param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/core/utils/Version.a J
      // 03: ldc2_w 134419295089195
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -8857334020064115609
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/core/utils/Timer.ƫ ()I
      // 11: istore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 0
      // 18: instanceof org/rusherhack/core/utils/Version
      // 1b: iload 4
      // 1d: ifne f9
      // 20: ifeq f5
      // 23: goto 33
      // 26: ldc2_w -8857298662201552315
      // 29: lload 2
      // 2a: pop2
      // 2b: pop2
      // 2c: checkcast net/minecraft/class_151
      // 2f: invokestatic org/rusherhack/core/utils/Version.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 32: athrow
      // 33: aload 0
      // 34: checkcast org/rusherhack/core/utils/Version
      // 37: astore 0
      // 38: aload 1
      // 39: ldc2_w -8856950352851168636
      // 3c: lload 2
      // 3d: pop2
      // 3e: pop2
      // 3f: getfield org/rusherhack/core/utils/Version.Ζ I
      // 42: aload 0
      // 43: ldc2_w -8856950352851168636
      // 46: lload 2
      // 47: pop2
      // 48: pop2
      // 49: getfield org/rusherhack/core/utils/Version.Ζ I
      // 4c: iload 4
      // 4e: ifne f2
      // 51: if_icmpne f0
      // 54: goto 64
      // 57: ldc2_w -8857298662201552315
      // 5a: lload 2
      // 5b: pop2
      // 5c: pop2
      // 5d: checkcast net/minecraft/class_151
      // 60: invokestatic org/rusherhack/core/utils/Version.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 63: athrow
      // 64: aload 1
      // 65: ldc2_w -8857023683643889490
      // 68: lload 2
      // 69: pop2
      // 6a: pop2
      // 6b: getfield org/rusherhack/core/utils/Version.Η I
      // 6e: aload 0
      // 6f: ldc2_w -8857023683643889490
      // 72: lload 2
      // 73: pop2
      // 74: pop2
      // 75: getfield org/rusherhack/core/utils/Version.Η I
      // 78: iload 4
      // 7a: ifne f2
      // 7d: goto 8d
      // 80: ldc2_w -8857298662201552315
      // 83: lload 2
      // 84: pop2
      // 85: pop2
      // 86: checkcast net/minecraft/class_151
      // 89: invokestatic org/rusherhack/core/utils/Version.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 8c: athrow
      // 8d: if_icmpne f0
      // 90: goto a0
      // 93: ldc2_w -8857298662201552315
      // 96: lload 2
      // 97: pop2
      // 98: pop2
      // 99: checkcast net/minecraft/class_151
      // 9c: invokestatic org/rusherhack/core/utils/Version.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 9f: athrow
      // a0: aload 1
      // a1: ldc2_w -8856341814340125418
      // a4: lload 2
      // a5: pop2
      // a6: pop2
      // a7: getfield org/rusherhack/core/utils/Version.ɀ I
      // aa: aload 0
      // ab: ldc2_w -8856341814340125418
      // ae: lload 2
      // af: pop2
      // b0: pop2
      // b1: getfield org/rusherhack/core/utils/Version.ɀ I
      // b4: iload 4
      // b6: ifne f2
      // b9: goto c9
      // bc: ldc2_w -8857298662201552315
      // bf: lload 2
      // c0: pop2
      // c1: pop2
      // c2: checkcast net/minecraft/class_151
      // c5: invokestatic org/rusherhack/core/utils/Version.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // c8: athrow
      // c9: if_icmpne f0
      // cc: goto dc
      // cf: ldc2_w -8857298662201552315
      // d2: lload 2
      // d3: pop2
      // d4: pop2
      // d5: checkcast net/minecraft/class_151
      // d8: invokestatic org/rusherhack/core/utils/Version.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // db: athrow
      // dc: bipush 3
      // dd: bipush 5
      // de: iand
      // df: dup
      // e0: dup
      // e1: pop2
      // e2: ireturn
      // e3: ldc2_w -8857298662201552315
      // e6: lload 2
      // e7: pop2
      // e8: pop2
      // e9: checkcast net/minecraft/class_151
      // ec: invokestatic org/rusherhack/core/utils/Version.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // ef: athrow
      // f0: bipush 0
      // f1: bipush 1
      // f2: dup
      // f3: pop2
      // f4: ireturn
      // f5: bipush 0
      // f6: bipush 1
      // f7: dup
      // f8: pop2
      // f9: ireturn
   }

   public static void ʪ(int[] var0) {
      Ӈ = var0;
   }

   public static int[] п() {
      return Ӈ;
   }

   static {
      long var20 = a ^ 82868397993522L;
      a();
      c<"w">(null, -2805801480462802488L, var20);
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var20 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)((int)(var20 << var12 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[2];
      int var16 = 0;
      String var15 = "\u009e¤\u009d\"\u0084Õ\u008a\u0013·§r\u008dRûË\u0099\u0010\u0099\f^ù\u008d\u007fSº¦)^\u0090£\u000b\u0091V";
      int var17 = "\u009e¤\u009d\"\u0084Õ\u008a\u0013·§r\u008dRûË\u0099\u0010\u0099\f^ù\u008d\u007fSº¦)^\u0090£\u000b\u0091V".length();
      char var14 = 16;
      int var13 = -1;

      while (true) {
         byte[] var19 = var11.doFinal(var15.substring(++var13, var13 + var14).getBytes("ISO-8859-1"));
         String var27 = a(var19).intern();
         int var10001 = -1;
         var18[var16++] = var27;
         if ((var13 += var14) >= var17) {
            b = var18;
            c = new String[2];
            g = new HashMap(13);
            Cipher var0;
            var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)((int)(var20 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

            for (int var1 = 1; var1 < 8; var1++) {
               var10003[var1] = (byte)((int)(var20 << var1 * 8 >>> 56));
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long[] var6 = new long[2];
            int var3 = 0;
            String var4 = "ýø\"¤ËüæP¾ê¥Î\\ë1Z";
            int var5 = "ýø\"¤ËüæP¾ê¥Î\\ë1Z".length();
            byte var2 = 0;

            do {
               var10001 = var2;
               var2 += 8;
               byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
               var10001 = var3++;
               long var8 = ((long)var7[0] & 255L) << 56
                  | ((long)var7[1] & 255L) << 48
                  | ((long)var7[2] & 255L) << 40
                  | ((long)var7[3] & 255L) << 32
                  | ((long)var7[4] & 255L) << 24
                  | ((long)var7[5] & 255L) << 16
                  | ((long)var7[6] & 255L) << 8
                  | (long)var7[7] & 255L;
               byte[] var10 = var0.doFinal(
                  new byte[]{
                     (byte)((int)(var8 >>> 56)),
                     (byte)((int)(var8 >>> 48)),
                     (byte)((int)(var8 >>> 40)),
                     (byte)((int)(var8 >>> 32)),
                     (byte)((int)(var8 >>> 24)),
                     (byte)((int)(var8 >>> 16)),
                     (byte)((int)(var8 >>> 8)),
                     (byte)((int)var8)
                  }
               );
               long var10004 = ((long)var10[0] & 255L) << 56
                  | ((long)var10[1] & 255L) << 48
                  | ((long)var10[2] & 255L) << 40
                  | ((long)var10[3] & 255L) << 32
                  | ((long)var10[4] & 255L) << 24
                  | ((long)var10[5] & 255L) << 16
                  | ((long)var10[6] & 255L) << 8
                  | (long)var10[7] & 255L;
               byte var31 = -1;
               var6[var10001] = var10004;
            } while (var2 < var5);

            e = var6;
            f = new Integer[2];
            return;
         }

         var14 = var15.charAt(var13);
      }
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

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 3942;
      if (c[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])d.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               d.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/core/utils/Version", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = b[var5].getBytes("ISO-8859-1");
         c[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return c[var5];
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = a(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/core/utils/Version" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 27206;
      if (f[var3] == null) {
         byte[] var4 = new byte[]{
            (byte)((int)(var1 >>> 56)),
            (byte)((int)(var1 >>> 48)),
            (byte)((int)(var1 >>> 40)),
            (byte)((int)(var1 >>> 32)),
            (byte)((int)(var1 >>> 24)),
            (byte)((int)(var1 >>> 16)),
            (byte)((int)(var1 >>> 8)),
            (byte)((int)var1)
         };
         long var5 = e[var3];
         byte[] var7 = new byte[]{
            (byte)((int)(var5 >>> 56)),
            (byte)((int)(var5 >>> 48)),
            (byte)((int)(var5 >>> 40)),
            (byte)((int)(var5 >>> 32)),
            (byte)((int)(var5 >>> 24)),
            (byte)((int)(var5 >>> 16)),
            (byte)((int)(var5 >>> 8)),
            (byte)((int)var5)
         };
         Long var8 = Thread.currentThread().threadId();
         Object[] var9 = (Object[])g.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("org/rusherhack/core/utils/Version", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         f[var3] = var15;
      }

      return f[var3];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = b(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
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
         throw new RuntimeException("org/rusherhack/core/utils/Version" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (i[var4] != null) {
         return var4;
      } else {
         Object var5 = h[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 0;
               case 1 -> 19;
               case 2 -> 60;
               case 3 -> 61;
               case 4 -> 63;
               case 5 -> 10;
               case 6 -> 49;
               case 7 -> 44;
               case 8 -> 53;
               case 9 -> 56;
               case 10 -> 39;
               case 11 -> 38;
               case 12 -> 13;
               case 13 -> 20;
               case 14 -> 43;
               case 15 -> 47;
               case 16 -> 7;
               case 17 -> 31;
               case 18 -> 27;
               case 19 -> 46;
               case 20 -> 32;
               case 21 -> 9;
               case 22 -> 50;
               case 23 -> 54;
               case 24 -> 58;
               case 25 -> 25;
               case 26 -> 14;
               case 27 -> 2;
               case 28 -> 30;
               case 29 -> 8;
               case 30 -> 37;
               case 31 -> 62;
               case 32 -> 12;
               case 33 -> 51;
               case 34 -> 6;
               case 35 -> 36;
               case 36 -> 52;
               case 37 -> 21;
               case 38 -> 18;
               case 39 -> 45;
               case 40 -> 33;
               case 41 -> 42;
               case 42 -> 4;
               case 43 -> 41;
               case 44 -> 40;
               case 45 -> 23;
               case 46 -> 24;
               case 47 -> 11;
               case 48 -> 59;
               case 49 -> 16;
               case 50 -> 17;
               case 51 -> 48;
               case 52 -> 35;
               case 53 -> 5;
               case 54 -> 1;
               case 55 -> 15;
               case 56 -> 55;
               case 57 -> 22;
               case 58 -> 34;
               case 59 -> 57;
               case 60 -> 28;
               case 61 -> 3;
               case 62 -> 26;
               default -> 29;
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

            i[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      h[0] = "@,Q0%\u0003K#@\u007fX\u001bX$I6";
      h[1] = int.class;
      i[1] = "java/lang/Integer";
      h[2] = char.class;
      i[2] = "java/lang/Character";
      h[3] = "(\u0014:=B\u001c4\u000e8aX\b$\rsp_\u001b\"H(gY\u00054H\u000bvB\u001a.\t3";
      h[4] = "z\u0007\nw&\u0017z\u0007\u001d+*\u0018`L\u001d5*\rg=Olz";
      h[5] = "\u0003,\r2HZ\u001f6\u000fnRN\u000f5D\u007fU]\tp\u001fhSC\u001fp>uWJ\u001e";
      h[6] = "\u0012xKw\u0015\\gX@x\u0004\u0013\u001a@S\u007f\rZr";
      h[7] = "\r#6EMI\u0006,'\n*K\u0013''A\u0011";
      h[8] = "p&.8Rdl<,dHp|?guLxz:=8Aavz<bI}lz&tJt| :8srm;%zBpm";
      h[9] = "\u001f)\u001d\u0019\u007f,\u00033\u001fEe8\u00130TTa0\u00155\u000e\u0019l)\u0019u\u001cRl-\u0005)\u001f\u0019n6\u001d6\u001bYiw\u0011)\u001d\u0019H7\u00133\u001bYy\u000b\u0015=\u001fEh7\u0013>";
      h[10] = boolean.class;
      i[10] = "java/lang/Boolean";
      h[11] = "\u0007Z5U]V\fU$\u001a N\u001fR-S1O\u0004W'Q\u0001";
      h[12] = "*o";
      h[13] = void.class;
      i[13] = "java/lang/Void";
      h[14] = "7&CjZ~<)R%;p7\"V\u007f";
      h[15] = "\u0011SRkHWM\b\u0001\u0012\fF\u0012RG\u0012\u0010^\u001fJ\u0004{L\u0005L3\u0007}KF\u0018\u000eJ`\u000bTv";
      h[16] = "@\u0011q]j&\u001cJ\"$>/N\u000bQXUv\u001dH|Ih0\u001d\u0001q$l>[\r\u007f\u001e/6\u001f\u0000\u0018";
      h[17] = "ewi\u001e?g0e`\u001dTz=Tz\u001a5`5\u000fa\u0000=\u007fef=[n\u0006";
      h[18] = "\u001b%KCHhN!\u000b\u000f+Ο!#HGOl\u001ceH\u000eB";
      h[19] = "Y\u007f&_@n\f{f\u0013#Θcy%[Gj^?%\u0012J";
      h[20] = "/\u001a\u0003;;Qh\u001b\u001a5Bƕ\u0013\u001f\\=&[.Y\\t+6";
      h[21] = "6&.Q:\u0002j}}(\u007f\u0006)\".Ch\"5\"GOe\u0002(y.\u0013>QQ!'A|T8}|\u0012\u0005\f1/>\u0017lPj|G";
      h[22] = "k\u001cz|9K>\u000es\u007fRC,\u001cxd>*3\u0004|{mCo_/\u0002mR;\u001a~c8@2\u0019\u0015";
      h[23] = "|f\u0000?u%)b@s\u0016%Fb\u0000sf=(iUddL}`Hrg\"v5_p\u0016";
      h[24] = "\\\b\u0002\r^7\t\fBA=1\u000bK`LG?\u0000X;\u000f^g\u0014O\\\nL#\u001a7\\PT'Y^\u0000\u000b\u0007^";
      h[25] = "Mq\u007f\r\u0001\u0002\u0011*,tZ\u0006L~j\u0014>R\u0010(r\u0019\u0003\u0014\u0010a\u007ft";
      h[26] = "iY|m\u000e\u001d<]<!mȼS_\u007fi\t\u0019n\u0019\u007f \u0004";
      h[27] = "O$rk>E\u001a6{hUM\b$ps9$If$q8\u0019\u000ffm|U\u001b\b3c~4N\u001a:`\u0015";
      h[28] = "wA(FI\u000eu]/E9\u0010#W8Tx\u000e6-$YP\u0011uDx\u0002\u0003hs\u0017z]TU5\u00173P9";
      h[29] = "\u0013x\bJv\u001aTy\u0011D\u000fѺ/}WLk\u0010\u0012;W\u0005f}";
      h[30] = "SV\u000b!\"y\u0006RKmAʲiY_n0j\u001b\f_&:\u0010X\u000e\b&\"!\u0003\u0018T#A";
      h[31] = "9\\\u0005A00lXE\rS2d\u0006D\u0015)4_\u0004<Fl`>\u0000U\u0013h rc\u0005Fj=n^CF#0\u0003";
      h[32] = "!:u\u0006\u000b\u000ey~;\u0005vB\u001fbk\u0013\u000fQv>0@v\t\u007flrE\u001fU$?\u000b";
      h[33] = "y\u001aA@\"Iz\u0014IA\u001b\u001aGLP\u0018b\t.\u0010\u000bK\u001bQ'BINr\r|\u00110";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = h[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4]);
            h[var4] = var5;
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               h[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     h[var4] = var13;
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
               var12 = b(988792607850526L, 0L);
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = i[var4];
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
               h[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(988792607850526L, 0L);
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
                     h[var4] = var19;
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
               var23 = b(988792607850526L, 0L);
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
         if (var8 != 223 && var8 != 'f' && var8 != 162 && var8 != 235) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'K') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'w') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 223) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'f') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 162) {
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
         throw new RuntimeException("org/rusherhack/core/utils/Version" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
