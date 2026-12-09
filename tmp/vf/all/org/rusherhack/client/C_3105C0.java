package org.rusherhack.client;

import java.io.DataOutput;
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
import java.util.Objects;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public final class C_3105C0 implements DataOutput {
   private int Ә;
   public static final C_3105C0 ԛ;
   private static final long a = C_D10D50.a(-8414375106530772375L, -4605649532629112658L, MethodHandles.lookup().lookupClass()).a(205984621224735L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;
   private static final Object[] h = new Object[29];
   private static final String[] i = new String[29];

   @Override
   public void writeBoolean(boolean var1) {
      long var2 = a ^ 75870265417359L;
      int var10001 = 5 >> 2;
      int var10003 = 5 >> 2;
      long var10002 = 1041978418722044438L;
      this.Ղ(var10001);
   }

   @Override
   public void write(byte[] var1) {
      long var2 = a ^ 10488999957425L;
      long var10004 = -4374553336091791726L;
      String var10003 = "\u0018";
      var10004 = -4375155855575267402L;
      Objects.requireNonNull(var1, var10003);
      int var10001 = var1.length;
      long var10002 = -4374238428763965656L;
      this.Ղ(var10001);
   }

   public void ʷ() {
      long var1 = a ^ 69837450733158L;
      int var10001 = 3 >> 2;
      boolean var10003 = true;
      long var10002 = 8547340717714431832L;
      this.Ә = var10001;
   }

   @Override
   public void writeByte(int var1) {
      long var2 = a ^ 45810678486004L;
      int var10001 = 3 >> 1;
      int var10003 = 3 >> 1;
      long var10002 = -4391373080400545939L;
      this.Ղ(var10001);
   }

   @Override
   public void writeDouble(double var1) {
      long var3 = a ^ 51298800243868L;
      int var10001 = b<"i">(31910, 6275421364605059062L ^ var3);
      boolean var10003 = true;
      long var10002 = 317137081861206021L;
      this.Ղ(var10001);
   }

   @Override
   public void writeFloat(float var1) {
      long var2 = a ^ 85165703847313L;
      boolean var10003 = true;
      long var10002 = 5578783100700375304L;
      this.Ղ(4);
   }

   @Override
   public void writeShort(int var1) {
      long var2 = a ^ 17233377351023L;
      boolean var10003 = true;
      long var10002 = -4209296143858716170L;
      this.Ղ(2);
   }

   @Override
   public void writeBytes(String var1) {
      long var2 = a ^ 65223847763964L;
      long var10002 = -3528776796207799585L;
      String var10001 = "\t";
      var10002 = -3529308946954433541L;
      Objects.requireNonNull(var1, var10001);
      long var10003 = -3529350943393333442L;
      int var7 = var1.length();
      var10003 = -3528949042154161307L;
      this.Ղ(var7);
   }

   @Override
   public void writeInt(int var1) {
      long var2 = a ^ 29948736109902L;
      boolean var10003 = true;
      long var10002 = -1318279369261442601L;
      this.Ղ(4);
   }

   public int Җ() {
      long var1 = a ^ 10741390385269L;
      long var10001 = 3498583707343296843L;
      return this.Ә;
   }

   @Override
   public void writeChars(String var1) {
      long var2 = a ^ 110365002185281L;
      long var10002 = 3078635114775267394L;
      String var10001 = "\u0002";
      var10002 = 3078279633811713606L;
      Objects.requireNonNull(var1, var10001);
      long var10003 = 3078321629753727619L;
      int var7 = var1.length();
      boolean var10005 = true;
      long var10004 = 3078770625705429738L;
      int var8 = Math.multiplyExact(var7, 2);
      var10003 = 3079328245057117912L;
      this.Ղ(var8);
   }

   @Override
   public void writeChar(int var1) {
      long var2 = a ^ 45044657999131L;
      boolean var10003 = true;
      long var10002 = -2458485808460322430L;
      this.Ղ(2);
   }

   @Override
   public void writeUTF(String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/C_3105C0.a J
      // 003: ldc2_w 68033751575944
      // 006: lxor
      // 007: lstore 2
      // 008: aload 0
      // 009: astore 6
      // 00b: ldc2_w 9039374030874448183
      // 00e: lload 2
      // 00f: pop2
      // 010: pop2
      // 011: invokestatic org/rusherhack/client/C_A49CA6.ȉ ()[I
      // 014: aload 1
      // 015: ldc "\t"
      // 017: ldc2_w 9039642000788951211
      // 01a: lload 2
      // 01b: pop2
      // 01c: pop2
      // 01d: checkcast java/lang/String
      // 020: ldc2_w 9039118646142761359
      // 023: lload 2
      // 024: pop2
      // 025: pop2
      // 026: checkcast java/lang/String
      // 029: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
      // 02c: bipush 2
      // 02d: bipush 5
      // 02e: iand
      // 02f: bipush 1
      // 030: dup
      // 031: pop2
      // 032: istore 5
      // 034: bipush 3
      // 035: bipush 4
      // 036: iand
      // 037: bipush 1
      // 038: dup
      // 039: pop2
      // 03a: istore 0
      // 03b: pop
      // 03c: astore 4
      // 03e: iload 0
      // 03f: aload 1
      // 040: ldc2_w 9039072681110474058
      // 043: lload 2
      // 044: pop2
      // 045: pop2
      // 046: invokevirtual java/lang/String.length ()I
      // 049: if_icmpge 15d
      // 04c: aload 1
      // 04d: iload 0
      // 04e: ldc2_w 9040893160646224276
      // 051: lload 2
      // 052: pop2
      // 053: pop2
      // 054: invokevirtual java/lang/String.charAt (I)C
      // 057: dup
      // 058: istore 7
      // 05a: bipush 4
      // 05b: bipush 5
      // 05c: ixor
      // 05d: dup
      // 05e: dup
      // 05f: pop2
      // 060: aload 4
      // 062: ifnull 16c
      // 065: aload 4
      // 067: ifnull 128
      // 06a: goto 07a
      // 06d: ldc2_w 9039308271878105891
      // 070: lload 2
      // 071: pop2
      // 072: pop2
      // 073: checkcast net/minecraft/class_151
      // 076: invokestatic org/rusherhack/client/C_3105C0.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 079: athrow
      // 07a: if_icmplt 116
      // 07d: goto 08d
      // 080: ldc2_w 9039308271878105891
      // 083: lload 2
      // 084: pop2
      // 085: pop2
      // 086: checkcast net/minecraft/class_151
      // 089: invokestatic org/rusherhack/client/C_3105C0.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 08c: athrow
      // 08d: iload 7
      // 08f: sipush 27690
      // 092: ldc2_w 1584966124767975021
      // 095: lload 2
      // 096: lxor
      // 097: invokedynamic i (IJ)I bsm=org/rusherhack/client/C_3105C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: bipush 1
      // 09d: dup
      // 09e: pop2
      // 09f: aload 4
      // 0a1: ifnull 128
      // 0a4: goto 0b4
      // 0a7: ldc2_w 9039308271878105891
      // 0aa: lload 2
      // 0ab: pop2
      // 0ac: pop2
      // 0ad: checkcast net/minecraft/class_151
      // 0b0: invokestatic org/rusherhack/client/C_3105C0.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b3: athrow
      // 0b4: if_icmpgt 116
      // 0b7: goto 0c7
      // 0ba: ldc2_w 9039308271878105891
      // 0bd: lload 2
      // 0be: pop2
      // 0bf: pop2
      // 0c0: checkcast net/minecraft/class_151
      // 0c3: invokestatic org/rusherhack/client/C_3105C0.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c6: athrow
      // 0c7: iinc 5 1
      // 0ca: aload 4
      // 0cc: ifnonnull 156
      // 0cf: goto 0df
      // 0d2: ldc2_w 9039308271878105891
      // 0d5: lload 2
      // 0d6: pop2
      // 0d7: pop2
      // 0d8: checkcast net/minecraft/class_151
      // 0db: invokestatic org/rusherhack/client/C_3105C0.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0de: athrow
      // 0df: ldc2_w 9038786585410182564
      // 0e2: lload 2
      // 0e3: pop2
      // 0e4: pop2
      // 0e5: invokestatic org/rusherhack/core/setting/Setting.ϓ ()Z
      // 0e8: ifeq 10c
      // 0eb: goto 0fb
      // 0ee: ldc2_w 9039308271878105891
      // 0f1: lload 2
      // 0f2: pop2
      // 0f3: pop2
      // 0f4: checkcast net/minecraft/class_151
      // 0f7: invokestatic org/rusherhack/client/C_3105C0.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0fa: athrow
      // 0fb: bipush 0
      // 0fc: goto 10d
      // 0ff: ldc2_w 9039308271878105891
      // 102: lload 2
      // 103: pop2
      // 104: pop2
      // 105: checkcast net/minecraft/class_151
      // 108: invokestatic org/rusherhack/client/C_3105C0.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 10b: athrow
      // 10c: bipush 1
      // 10d: ldc2_w 9039238845816234895
      // 110: lload 2
      // 111: pop2
      // 112: pop2
      // 113: invokestatic org/rusherhack/core/setting/Setting.Ǭ (Z)V
      // 116: iload 7
      // 118: sipush 29358
      // 11b: ldc2_w 7779220603190937832
      // 11e: lload 2
      // 11f: lxor
      // 120: invokedynamic i (IJ)I bsm=org/rusherhack/client/C_3105C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 125: bipush 1
      // 126: dup
      // 127: pop2
      // 128: if_icmple 143
      // 12b: iinc 5 3
      // 12e: aload 4
      // 130: ifnonnull 156
      // 133: goto 143
      // 136: ldc2_w 9039308271878105891
      // 139: lload 2
      // 13a: pop2
      // 13b: pop2
      // 13c: checkcast net/minecraft/class_151
      // 13f: invokestatic org/rusherhack/client/C_3105C0.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 142: athrow
      // 143: iinc 5 2
      // 146: goto 156
      // 149: ldc2_w 9039308271878105891
      // 14c: lload 2
      // 14d: pop2
      // 14e: pop2
      // 14f: checkcast net/minecraft/class_151
      // 152: invokestatic org/rusherhack/client/C_3105C0.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 155: athrow
      // 156: iinc 0 1
      // 159: iload 0
      // 15a: goto 03f
      // 15d: iload 5
      // 15f: sipush 28959
      // 162: ldc2_w 413825646312262490
      // 165: lload 2
      // 166: lxor
      // 167: invokedynamic i (IJ)I bsm=org/rusherhack/client/C_3105C0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16c: if_icmple 1a4
      // 16f: new java/io/UTFDataFormatException
      // 172: dup
      // 173: iload 5
      // 175: sipush 7175
      // 178: ldc2_w 5810131955750648542
      // 17b: lload 2
      // 17c: lxor
      // 17d: pop2
      // 17e: pop
      // 17f: ldc "encoded string too long: "
      // 181: swap
      // 182: sipush 31397
      // 185: ldc2_w 6512126514403105917
      // 188: lload 2
      // 189: lxor
      // 18a: pop2
      // 18b: pop
      // 18c: ldc " bytes"
      // 18e: invokedynamic makeConcatWithConstants (Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001" ]
      // 193: invokespecial java/io/UTFDataFormatException.<init> (Ljava/lang/String;)V
      // 196: athrow
      // 197: ldc2_w 9039308271878105891
      // 19a: lload 2
      // 19b: pop2
      // 19c: pop2
      // 19d: checkcast net/minecraft/class_151
      // 1a0: invokestatic org/rusherhack/client/C_3105C0.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1a3: athrow
      // 1a4: aload 6
      // 1a6: bipush 2
      // 1a7: bipush 1
      // 1a8: dup
      // 1a9: pop2
      // 1aa: iload 5
      // 1ac: iadd
      // 1ad: ldc2_w 9039464669817637137
      // 1b0: lload 2
      // 1b1: pop2
      // 1b2: pop2
      // 1b3: invokevirtual org/rusherhack/client/C_3105C0.Ղ (I)V
      // 1b6: return
   }

   @Override
   public void write(int var1) {
      long var2 = a ^ 52607420856671L;
      int var10001 = 2 ^ 3;
      int var10003 = 2 ^ 3;
      long var10002 = -1610684472337556026L;
      this.Ղ(var10001);
   }

   private void Ղ(int var1) {
      long var2 = a ^ 79210529089454L;
      long var10002 = -624251479488045424L;
      long var10003 = -624681103008256790L;
      int var10001 = Math.addExact(this.Ә, var1);
      var10002 = -624251479488045424L;
      this.Ә = var10001;
   }

   static {
      a();
      long var11 = a ^ 52512942968676L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)((int)(var11 << var14 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[2];
      int var18 = 0;
      String var17 = "\u0092°à³>þ_\u0011=¼\ni³\u001a_ß8k~\u0016K\u008e|\u0005&qÕ¡\u0080\u0087Æy½Y\n\u0018Û\b\u0084{E\u009e1ø#V\u009cµ\u008eÎe³Ûé;5/yD\u0010\u0004\u0080ÍXÑ×¦2~'6@,";
      int var19 = "\u0092°à³>þ_\u0011=¼\ni³\u001a_ß8k~\u0016K\u008e|\u0005&qÕ¡\u0080\u0087Æy½Y\n\u0018Û\b\u0084{E\u009e1ø#V\u009cµ\u008eÎe³Ûé;5/yD\u0010\u0004\u0080ÍXÑ×¦2~'6@,"
         .length();
      char var16 = 16;
      int var15 = -1;

      while (true) {
         byte[] var21 = var13.doFinal(var17.substring(++var15, var15 + var16).getBytes("ISO-8859-1"));
         String var30 = a(var21).intern();
         int var10001 = -1;
         var20[var18++] = var30;
         if ((var15 += var16) >= var19) {
            b = var20;
            c = new String[2];
            g = new HashMap(13);
            Cipher var0;
            var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

            for (int var1 = 1; var1 < 8; var1++) {
               var10003[var1] = (byte)((int)(var11 << var1 * 8 >>> 56));
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long[] var6 = new long[5];
            int var3 = 0;
            String var4 = "í\u0090^±\n\u000bkß\u007fºé\u000eGàÆ6ª\u008f>\u008bu\u0082-(";
            int var5 = "í\u0090^±\n\u000bkß\u007fºé\u000eGàÆ6ª\u008f>\u008bu\u0082-(".length();
            byte var2 = 0;

            label32:
            while (true) {
               var10001 = var2;
               var2 += 8;
               byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
               long[] var25 = var6;
               var10001 = var3++;
               long var33 = ((long)var7[0] & 255L) << 56
                  | ((long)var7[1] & 255L) << 48
                  | ((long)var7[2] & 255L) << 40
                  | ((long)var7[3] & 255L) << 32
                  | ((long)var7[4] & 255L) << 24
                  | ((long)var7[5] & 255L) << 16
                  | ((long)var7[6] & 255L) << 8
                  | (long)var7[7] & 255L;
               byte var36 = -1;

               while (true) {
                  long var8 = var33;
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
                  long var38 = ((long)var10[0] & 255L) << 56
                     | ((long)var10[1] & 255L) << 48
                     | ((long)var10[2] & 255L) << 40
                     | ((long)var10[3] & 255L) << 32
                     | ((long)var10[4] & 255L) << 24
                     | ((long)var10[5] & 255L) << 16
                     | ((long)var10[6] & 255L) << 8
                     | (long)var10[7] & 255L;
                  switch (var36) {
                     case 0:
                        var25[var10001] = var38;
                        if (var2 >= var5) {
                           e = var6;
                           f = new Integer[5];
                           ԛ = new C_3105C0();
                           return;
                        }
                        break;
                     default:
                        var25[var10001] = var38;
                        if (var2 < var5) {
                           continue label32;
                        }

                        var4 = "·m¶ÑÀóÒa}\u009d\u0004:\u000fþù\"";
                        var5 = "·m¶ÑÀóÒa}\u009d\u0004:\u000fþù\"".length();
                        var2 = 0;
                  }

                  byte var29 = var2;
                  var2 += 8;
                  var7 = var4.substring(var29, var2).getBytes("ISO-8859-1");
                  var25 = var6;
                  var10001 = var3++;
                  var33 = ((long)var7[0] & 255L) << 56
                     | ((long)var7[1] & 255L) << 48
                     | ((long)var7[2] & 255L) << 40
                     | ((long)var7[3] & 255L) << 32
                     | ((long)var7[4] & 255L) << 24
                     | ((long)var7[5] & 255L) << 16
                     | ((long)var7[6] & 255L) << 8
                     | (long)var7[7] & 255L;
                  var36 = 0;
               }
            }
         }

         var16 = var17.charAt(var15);
      }
   }

   @Override
   public void writeLong(long var1) {
      long var3 = a ^ 135477388084189L;
      int var10001 = b<"i">(1691, 6977888972076192396L ^ var3);
      boolean var10003 = true;
      long var10002 = -7843045215544580284L;
      this.Ղ(var10001);
   }

   @Override
   public void write(byte[] var1, int var2, int var3) {
      long var4 = a ^ 44207945372285L;
      long var10003 = 4793463911977853054L;
      String var10002 = "\u0013";
      var10003 = 4793082694362449530L;
      Objects.requireNonNull(var1, var10002);
      int var8 = var1.length;
      var10003 = 4793103447618314422L;
      Objects.checkFromIndexSize(var2, var3, var8);
      var10003 = 4793999262609684196L;
      this.Ղ(var3);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 23468;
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
            throw new RuntimeException("org/rusherhack/client/C_3105C0", var10);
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
         throw new RuntimeException("org/rusherhack/client/C_3105C0" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 1842;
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
            throw new RuntimeException("org/rusherhack/client/C_3105C0", var14);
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
         throw new RuntimeException("org/rusherhack/client/C_3105C0" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 14;
               case 1 -> 38;
               case 2 -> 51;
               case 3 -> 61;
               case 4 -> 27;
               case 5 -> 60;
               case 6 -> 4;
               case 7 -> 63;
               case 8 -> 31;
               case 9 -> 58;
               case 10 -> 46;
               case 11 -> 21;
               case 12 -> 29;
               case 13 -> 55;
               case 14 -> 48;
               case 15 -> 56;
               case 16 -> 6;
               case 17 -> 39;
               case 18 -> 16;
               case 19 -> 34;
               case 20 -> 3;
               case 21 -> 30;
               case 22 -> 19;
               case 23 -> 18;
               case 24 -> 47;
               case 25 -> 15;
               case 26 -> 8;
               case 27 -> 36;
               case 28 -> 7;
               case 29 -> 37;
               case 30 -> 49;
               case 31 -> 50;
               case 32 -> 40;
               case 33 -> 24;
               case 34 -> 1;
               case 35 -> 32;
               case 36 -> 13;
               case 37 -> 11;
               case 38 -> 52;
               case 39 -> 62;
               case 40 -> 9;
               case 41 -> 12;
               case 42 -> 57;
               case 43 -> 26;
               case 44 -> 41;
               case 45 -> 44;
               case 46 -> 33;
               case 47 -> 28;
               case 48 -> 45;
               case 49 -> 20;
               case 50 -> 0;
               case 51 -> 35;
               case 52 -> 43;
               case 53 -> 25;
               case 54 -> 5;
               case 55 -> 23;
               case 56 -> 53;
               case 57 -> 22;
               case 58 -> 54;
               case 59 -> 42;
               case 60 -> 59;
               case 61 -> 2;
               case 62 -> 10;
               default -> 17;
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
      h[0] = "O\u001e\u0000\u001eM0S\u0004\u0002BW$C\u0007ISS,E\u0002\u0013\u001eģ";
      h[1] = int.class;
      i[1] = "java/lang/Integer";
      h[2] = void.class;
      i[2] = "java/lang/Void";
      h[3] = "DOL\u001cJYO@]S)TZF";
      h[4] = "A}\u0012g8\u0004Jr\u0003(E\u001cYu\na";
      h[5] = char.class;
      i[5] = "java/lang/Character";
      h[6] = "~Ce|K\bbYg Q\u001crZ,1V\u000ft\u001fq7M\tx_e|j\u0018eEk<^";
      h[7] = boolean.class;
      i[7] = "java/lang/Boolean";
      h[8] = "B&cPRd\\.y\u001f3sB\"vE\u000f";
      h[9] = "\u001fM\nm\r\u0002\u0014B\u001b\"l\f\u001fI\u001fx";
      h[10] = "E MT\r6Y:O\b\u0017\"I9\u0004\u0019\u0013*O<^Tɤ";
      h[11] = "/\f";
      h[12] = "\nmHIbF\nm_\u0015nI\u0010&_\u000bn\\\u0017W\rR>";
      h[13] = "\u001bo([fG\u0007u*\u0007|S\u0017va\u0016x[\u0011s;[uB\u001d3:\u001c:E\u001ds+\u001ac\u001c#t!\u0011{E7r!\u0001q\\\u0000U.\u001bp^\u0011o\r\u0014gW";
      h[14] = "DgB4\u000f\u0017X}@h\u0015\u0003H~\u000by\u0011\u000bN{Q4\u001c\u0012B;PsS\u0015B{Au\nLHzKn\u0018\u001a_;fu\u0013\u0016NmQ[\u001e\u0016BzK";
      h[15] = "\u0014AT[KX\u0014S]DtPNW\u0017w\b;R[\r\u0000\u0019D\\\u000e\u0002>OAI\u0006\u0003N\u0004\n\\Xm";
      h[16] = "\u0010[w\u0001f>\u0017D;?ӄ\u0003\u000eQ&\u0001y|\u0000\u0004)";
      h[17] = "\u0018\u0018\u0012;&@\u001b\u0006_$\u0017Ͻ$@O{g\u0019NGL(s&";
      h[18] = "k\u0014\\~[\u0004{EVb#A\u0002BL>FRaB^7Ym8\u0007\nb\u001c\u000e8\u0015\u0003}#";
      h[19] = "\u0003\fT\u0003|O\t\u0007\u0002B\u001dAD\u0001\u0015\u001be@H(\u0019\u0013vX9\u0019\f\u001a#IF\u0017Y\u0015\u001dX\\\u0005W\u0017bV\t\ni\u0006xD\u0007\b\u0016\b-K9";
      h[20] = "Ei$,\b\u0018\u001ae/<f\u0012\u0016,+\"\u001c\u0005=20\u0005\u001b\f\u001fUh!\u0006\u0016\u00009n-\fT{o)z\u0003W\u0018o;s\u001chE76=\u001d\u0004C;<\u007ff";
      h[21] = "\n>SLgE\n,ZSXB]'\u0005U8&L$\n\u00175YBq\u0005)";
      h[22] = ",'1\b\b\u0001/9|\u00179ƃ\u0010\u007flHIXzxo\u001b]g)?i\u0012P\u000e|/5\b9";
      h[23] = ":W\u000eAHYe[\u0005Q&Bd\u0006\u0017MhSc\u000e=HJDt0\u001d\\K)x\u000e\u001c\u0010KVv[\u0013.ZLdU\u0011QT\u0019kk\u0000KF\u0017i\u0014\u000e\u001eI)x\u000e\u001c\u0010KVv[\u0013.";
      h[24] = "`\u001be<I`e\u0019&9 Ț_J'1@yc\u0019a\"_\u001b";
      h[25] = "\u0018\u0019ZGg}\u001f\u0006\u0016y|@J\u0012\u001a@*$\u0018N\u0007\u0007\u0015p\u001e\u0007RFq\"B\u001a\u0015y";
      h[26] = "L`T`t}Fk\u0002!\u0015\u007f\u001ae$i|}\n\t\u0015|u(\u001bv\u001b)z\u0016\nl\t'xi\u00049\u0006\u0019is\u00167\u0004fg&\u0019\t";
      h[27] = "\nvG05y\ri\u000b\u000eԍD\u0014|\u00160*;\u001a)\u0019\u000e~9\r}\u001fg+)Qgv";
      h[28] = "n\u001c.{\u0011K$\u0016/d,\f_C3?I\u001f<C!6V e\u0006uc\u0013Ce\u0014||,";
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
               var12 = b(664362214201984L, 0L);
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
               var23 = b(664362214201984L, 0L);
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
               var23 = b(664362214201984L, 0L);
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
         if (var8 != 'W' && var8 != 'R' && var8 != 'D' && var8 != 218) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 210) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 237) {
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
            } else if (var8 == 'R') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'D') {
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
         throw new RuntimeException("org/rusherhack/client/C_3105C0" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
