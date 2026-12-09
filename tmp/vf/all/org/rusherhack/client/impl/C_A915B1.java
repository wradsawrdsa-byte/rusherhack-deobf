package org.rusherhack.client.impl;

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
import java.util.function.Function;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.graphic.IGraphic;
import org.rusherhack.local.LocalAccess;

public final class C_A915B1 extends C_204AD9 {
   private final IGraphic Ƹ;
   private final C_12A66E в;
   private final double ʥ;
   private final String Ć;
   private final Function<C_12A66E, Boolean> Ǡ;
   private long ҋ;
   private static final long a = C_D10D50.a(769033063471625060L, 5491944007690017288L, MethodHandles.lookup().lookupClass()).a(130101243732863L);
   private static final long[] c;
   private static final Long[] e;
   private static final Map f = new HashMap(13);
   private static final Object[] i = new Object[51];
   private static final String[] j = new String[51];

   @Override
   public void render(RenderContext var1, double var2, double var4) {
      long var6 = a ^ 38941155384889L;
      C_A915B1 var14 = this;
      int var10000 = c<"£">(-6245189492695308751L, var6);
      IRenderer2D var13 = c<"ß">(this, -6243945780298809434L, var6);
      c<"ß">(
         var13,
         c<"Ç">(this, -6245316700524865151L, var6),
         c<"Ç">(this, -6243986529228292459L, var6),
         c<"ß">(this, -6243169808032195784L, var6),
         c<"ß">(this, -6245026803810099057L, var6),
         2.0F,
         c<"ß">(c<"G">(-6244141648223602902L, var6), -6243678601767178386L, var6),
         c<"ß">(c<"ß">(c<"G">(-6245109952126013838L, var6), -6243194745679463685L, var6), -6243678601767178386L, var6),
         -6244221055423640447L,
         var6
      );
      c<"ß">(
         var13,
         c<"Ç">(this, -6242201295836280228L, var6),
         c<"Ç">(this, -6245316700524865151L, var6),
         c<"Ç">(this, -6243986529228292459L, var6),
         c<"ß">(this, -6243169808032195784L, var6),
         c<"ß">(this, -6245026803810099057L, var6),
         -6242141928522245044L,
         var6
      );
      boolean var8 = (boolean)var10000;
      long var9;
      long var16 = var9 = c<"£">(-6243422281127110602L, var6) - c<"Ç">(this, -6244066514847984778L, var6);

      label29: {
         label28: {
            try {
               long var18;
               var10000 = (var18 = var16 - a<"m">(27760, 7770316754866478755L ^ var6)) == 0L ? 0 : (var18 < 0L ? -1 : 1);
               if (!var8) {
                  break label29;
               }

               if (var10000 > 0) {
                  break label28;
               }
            } catch (class_151 var12) {
               throw c<"£">(var12, -6243564830641804390L, var6);
            }

            float var15 = 1.0F - (float)(var9 - a<"m">(6534, 923763087130356564L ^ var6)) / 1000.0F;
            c<"ß">(
               var13,
               c<"G">(-6244911407224810406L, var6),
               c<"Ç">(this, -6245316700524865151L, var6),
               c<"Ç">(this, -6243986529228292459L, var6),
               c<"ß">(this, -6243169808032195784L, var6),
               c<"ß">(this, -6245026803810099057L, var6),
               var15,
               0.0,
               -6245013118689884936L,
               var6
            );
         }

         var10000 = c<"ß">(this, var2, var4, -6243641093533764333L, var6);
      }

      try {
         if (var10000 != 0) {
            c<"ß">(c<"G">(-6245109952126013838L, var6), c<"Ç">(var14, -6242048023611672506L, var6), -6244871772548546739L, var6);
         }
      } catch (class_151 var11) {
         throw c<"£">(var11, -6243564830641804390L, var6);
      }
   }

   @Override
   public boolean isHovered(double param1, double param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_A915B1.a J
      // 003: ldc2_w 54865273825486
      // 006: lxor
      // 007: lstore 5
      // 009: ldc2_w 6890994101182367721
      // 00c: lload 5
      // 00e: pop2
      // 00f: pop2
      // 010: invokestatic org/rusherhack/client/impl/C_204AD9.ĕ ()Z
      // 013: istore 7
      // 015: dload 1
      // 016: aload 0
      // 017: ldc2_w 6891451476846695482
      // 01a: lload 5
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/client/impl/C_204AD9.Ƣ Lorg/rusherhack/client/impl/C_5A063F;
      // 021: ldc2_w 6894656107495942158
      // 024: lload 5
      // 026: pop2
      // 027: pop2
      // 028: invokevirtual org/rusherhack/client/impl/C_007646.Ʈ ()D
      // 02b: aload 0
      // 02c: ldc2_w 6891421124777045878
      // 02f: lload 5
      // 031: pop2
      // 032: pop2
      // 033: getfield org/rusherhack/client/impl/C_A915B1.ʥ D
      // 036: dadd
      // 037: dcmpl
      // 038: iload 7
      // 03a: ifne 169
      // 03d: iflt 165
      // 040: goto 051
      // 043: ldc2_w 6894294496518528365
      // 046: lload 5
      // 048: pop2
      // 049: pop2
      // 04a: checkcast net/minecraft/class_151
      // 04d: invokestatic org/rusherhack/client/impl/C_A915B1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 050: athrow
      // 051: dload 1
      // 052: aload 0
      // 053: ldc2_w 6891451476846695482
      // 056: lload 5
      // 058: pop2
      // 059: pop2
      // 05a: getfield org/rusherhack/client/impl/C_204AD9.Ƣ Lorg/rusherhack/client/impl/C_5A063F;
      // 05d: ldc2_w 6894656107495942158
      // 060: lload 5
      // 062: pop2
      // 063: pop2
      // 064: invokevirtual org/rusherhack/client/impl/C_007646.Ʈ ()D
      // 067: aload 0
      // 068: ldc2_w 6891421124777045878
      // 06b: lload 5
      // 06d: pop2
      // 06e: pop2
      // 06f: getfield org/rusherhack/client/impl/C_A915B1.ʥ D
      // 072: dadd
      // 073: aload 0
      // 074: ldc2_w 6894127777119727055
      // 077: lload 5
      // 079: pop2
      // 07a: pop2
      // 07b: invokevirtual org/rusherhack/client/impl/C_A915B1.Ө ()D
      // 07e: dadd
      // 07f: dcmpg
      // 080: iload 7
      // 082: ifne 169
      // 085: goto 096
      // 088: ldc2_w 6894294496518528365
      // 08b: lload 5
      // 08d: pop2
      // 08e: pop2
      // 08f: checkcast net/minecraft/class_151
      // 092: invokestatic org/rusherhack/client/impl/C_A915B1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 095: athrow
      // 096: ifgt 165
      // 099: goto 0aa
      // 09c: ldc2_w 6894294496518528365
      // 09f: lload 5
      // 0a1: pop2
      // 0a2: pop2
      // 0a3: checkcast net/minecraft/class_151
      // 0a6: invokestatic org/rusherhack/client/impl/C_A915B1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0a9: athrow
      // 0aa: dload 3
      // 0ab: aload 0
      // 0ac: ldc2_w 6891451476846695482
      // 0af: lload 5
      // 0b1: pop2
      // 0b2: pop2
      // 0b3: getfield org/rusherhack/client/impl/C_204AD9.Ƣ Lorg/rusherhack/client/impl/C_5A063F;
      // 0b6: ldc2_w 6891057329221169147
      // 0b9: lload 5
      // 0bb: pop2
      // 0bc: pop2
      // 0bd: invokevirtual org/rusherhack/client/impl/C_007646.ü ()D
      // 0c0: aload 0
      // 0c1: ldc2_w 6894999869293201506
      // 0c4: lload 5
      // 0c6: pop2
      // 0c7: pop2
      // 0c8: getfield org/rusherhack/client/impl/C_204AD9.Ɣ D
      // 0cb: dadd
      // 0cc: dcmpl
      // 0cd: iload 7
      // 0cf: ifne 169
      // 0d2: goto 0e3
      // 0d5: ldc2_w 6894294496518528365
      // 0d8: lload 5
      // 0da: pop2
      // 0db: pop2
      // 0dc: checkcast net/minecraft/class_151
      // 0df: invokestatic org/rusherhack/client/impl/C_A915B1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e2: athrow
      // 0e3: iflt 165
      // 0e6: goto 0f7
      // 0e9: ldc2_w 6894294496518528365
      // 0ec: lload 5
      // 0ee: pop2
      // 0ef: pop2
      // 0f0: checkcast net/minecraft/class_151
      // 0f3: invokestatic org/rusherhack/client/impl/C_A915B1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0f6: athrow
      // 0f7: dload 3
      // 0f8: aload 0
      // 0f9: ldc2_w 6891451476846695482
      // 0fc: lload 5
      // 0fe: pop2
      // 0ff: pop2
      // 100: getfield org/rusherhack/client/impl/C_204AD9.Ƣ Lorg/rusherhack/client/impl/C_5A063F;
      // 103: ldc2_w 6891057329221169147
      // 106: lload 5
      // 108: pop2
      // 109: pop2
      // 10a: invokevirtual org/rusherhack/client/impl/C_007646.ü ()D
      // 10d: aload 0
      // 10e: ldc2_w 6894999869293201506
      // 111: lload 5
      // 113: pop2
      // 114: pop2
      // 115: getfield org/rusherhack/client/impl/C_204AD9.Ɣ D
      // 118: dadd
      // 119: aload 0
      // 11a: ldc2_w 6891114056468977272
      // 11d: lload 5
      // 11f: pop2
      // 120: pop2
      // 121: invokevirtual org/rusherhack/client/impl/C_A915B1.ƣ ()D
      // 124: dadd
      // 125: dcmpg
      // 126: iload 7
      // 128: ifne 169
      // 12b: goto 13c
      // 12e: ldc2_w 6894294496518528365
      // 131: lload 5
      // 133: pop2
      // 134: pop2
      // 135: checkcast net/minecraft/class_151
      // 138: invokestatic org/rusherhack/client/impl/C_A915B1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 13b: athrow
      // 13c: ifgt 165
      // 13f: goto 150
      // 142: ldc2_w 6894294496518528365
      // 145: lload 5
      // 147: pop2
      // 148: pop2
      // 149: checkcast net/minecraft/class_151
      // 14c: invokestatic org/rusherhack/client/impl/C_A915B1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 14f: athrow
      // 150: bipush 3
      // 151: bipush 5
      // 152: iand
      // 153: dup
      // 154: dup
      // 155: pop2
      // 156: ireturn
      // 157: ldc2_w 6894294496518528365
      // 15a: lload 5
      // 15c: pop2
      // 15d: pop2
      // 15e: checkcast net/minecraft/class_151
      // 161: invokestatic org/rusherhack/client/impl/C_A915B1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 164: athrow
      // 165: bipush 0
      // 166: bipush 1
      // 167: dup
      // 168: pop2
      // 169: ireturn
   }

   @Override
   public double ƣ() {
      return 12.0;
   }

   @Override
   public double Ө() {
      return 12.0;
   }

   @Override
   public boolean mouseClicked(double param1, double param3, int param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_A915B1.a J
      // 03: ldc2_w 28647552036363
      // 06: lxor
      // 07: lstore 6
      // 09: ldc2_w -2781368207096244733
      // 0c: lload 6
      // 0e: pop2
      // 0f: pop2
      // 10: invokestatic org/rusherhack/client/impl/C_204AD9.З ()Z
      // 13: istore 8
      // 15: aload 0
      // 16: iload 5
      // 18: istore 0
      // 19: astore 5
      // 1b: aload 5
      // 1d: dup
      // 1e: ldc2_w -2780815260741613750
      // 21: lload 6
      // 23: pop2
      // 24: pop2
      // 25: getfield org/rusherhack/client/impl/C_A915B1.Ǡ Ljava/util/function/Function;
      // 28: swap
      // 29: ldc2_w -2780557180337794784
      // 2c: lload 6
      // 2e: pop2
      // 2f: pop2
      // 30: getfield org/rusherhack/client/impl/C_A915B1.в Lorg/rusherhack/client/impl/C_12A66E;
      // 33: ldc2_w -2780023099690746288
      // 36: lload 6
      // 38: pop2
      // 39: pop2
      // 3a: invokeinterface java/util/function/Function.apply (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 3f: checkcast java/lang/Boolean
      // 42: ldc2_w -2780659668622460115
      // 45: lload 6
      // 47: pop2
      // 48: pop2
      // 49: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 4c: iload 8
      // 4e: ifeq 90
      // 51: ifeq 8c
      // 54: goto 65
      // 57: ldc2_w -2780867519581561944
      // 5a: lload 6
      // 5c: pop2
      // 5d: pop2
      // 5e: checkcast net/minecraft/class_151
      // 61: invokestatic org/rusherhack/client/impl/C_A915B1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 64: athrow
      // 65: aload 5
      // 67: ldc2_w -2780741979427133436
      // 6a: lload 6
      // 6c: pop2
      // 6d: pop2
      // 6e: invokestatic java/lang/System.currentTimeMillis ()J
      // 71: ldc2_w -2780225158332193980
      // 74: lload 6
      // 76: pop2
      // 77: pop2
      // 78: putfield org/rusherhack/client/impl/C_A915B1.ҋ J
      // 7b: goto 8c
      // 7e: ldc2_w -2780867519581561944
      // 81: lload 6
      // 83: pop2
      // 84: pop2
      // 85: checkcast net/minecraft/class_151
      // 88: invokestatic org/rusherhack/client/impl/C_A915B1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 8b: athrow
      // 8c: bipush 1
      // 8d: dup
      // 8e: dup
      // 8f: pop2
      // 90: ireturn
   }

   public C_A915B1(String var1, double var2, double param4, C_5A063F param6, C_12A66E var7, Function<C_12A66E, Boolean> var8, IGraphic var9, IGraphic var10) {
      long var11 = a ^ 94434277540183L;
      super(var1, var5, var7);
      long var10012 = 3906564950201043992L;
      this.ҋ = 0L;
      this.Ć = var2;
      this.ʥ = var3;
      this.в = var8;
      this.Ǡ = var9;
      this.Ƹ = var10;
   }

   static {
      b();
      long var0 = a ^ 20335799582421L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[2];
      int var5 = 0;
      String var6 = "\u009e 7,\u000f2)±\u001dà±COyY\u0090";
      int var7 = "\u009e 7,\u000f2)±\u001dà±COyY\u0090".length();
      byte var4 = 0;

      do {
         int var10001 = var4;
         var4 += 8;
         byte[] var9 = var6.substring(var10001, var4).getBytes("ISO-8859-1");
         var10001 = var5++;
         long var10 = ((long)var9[0] & 255L) << 56
            | ((long)var9[1] & 255L) << 48
            | ((long)var9[2] & 255L) << 40
            | ((long)var9[3] & 255L) << 32
            | ((long)var9[4] & 255L) << 24
            | ((long)var9[5] & 255L) << 16
            | ((long)var9[6] & 255L) << 8
            | (long)var9[7] & 255L;
         byte[] var12 = var2.doFinal(
            new byte[]{
               (byte)((int)(var10 >>> 56)),
               (byte)((int)(var10 >>> 48)),
               (byte)((int)(var10 >>> 40)),
               (byte)((int)(var10 >>> 32)),
               (byte)((int)(var10 >>> 24)),
               (byte)((int)(var10 >>> 16)),
               (byte)((int)(var10 >>> 8)),
               (byte)((int)var10)
            }
         );
         long var10004 = ((long)var12[0] & 255L) << 56
            | ((long)var12[1] & 255L) << 48
            | ((long)var12[2] & 255L) << 40
            | ((long)var12[3] & 255L) << 32
            | ((long)var12[4] & 255L) << 24
            | ((long)var12[5] & 255L) << 16
            | ((long)var12[6] & 255L) << 8
            | (long)var12[7] & 255L;
         byte var14 = -1;
         var8[var10001] = var10004;
      } while (var4 < var7);

      c = var8;
      e = new Long[2];
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static long a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 23425;
      if (e[var3] == null) {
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
         long var5 = c[var3];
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
         Object[] var9 = (Object[])f.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               f.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("org/rusherhack/client/impl/C_A915B1", var14);
         }

         long var15 = ((long)var10[0] & 255L) << 56
            | ((long)var10[1] & 255L) << 48
            | ((long)var10[2] & 255L) << 40
            | ((long)var10[3] & 255L) << 32
            | ((long)var10[4] & 255L) << 24
            | ((long)var10[5] & 255L) << 16
            | ((long)var10[6] & 255L) << 8
            | (long)var10[7] & 255L;
         e[var3] = var15;
      }

      return e[var3];
   }

   private static long a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      long var7 = a(var4, var5);
      MethodHandle var9 = MethodHandles.constant(long.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var9, 0, int.class, long.class));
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
         throw new RuntimeException("org/rusherhack/client/impl/C_A915B1" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (j[var4] != null) {
         return var4;
      } else {
         Object var5 = i[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 12;
               case 1 -> 43;
               case 2 -> 6;
               case 3 -> 62;
               case 4 -> 40;
               case 5 -> 26;
               case 6 -> 27;
               case 7 -> 11;
               case 8 -> 39;
               case 9 -> 10;
               case 10 -> 14;
               case 11 -> 35;
               case 12 -> 31;
               case 13 -> 52;
               case 14 -> 38;
               case 15 -> 54;
               case 16 -> 7;
               case 17 -> 4;
               case 18 -> 48;
               case 19 -> 61;
               case 20 -> 16;
               case 21 -> 15;
               case 22 -> 0;
               case 23 -> 58;
               case 24 -> 13;
               case 25 -> 53;
               case 26 -> 47;
               case 27 -> 34;
               case 28 -> 46;
               case 29 -> 9;
               case 30 -> 49;
               case 31 -> 17;
               case 32 -> 45;
               case 33 -> 63;
               case 34 -> 56;
               case 35 -> 22;
               case 36 -> 23;
               case 37 -> 5;
               case 38 -> 33;
               case 39 -> 19;
               case 40 -> 28;
               case 41 -> 55;
               case 42 -> 1;
               case 43 -> 25;
               case 44 -> 30;
               case 45 -> 60;
               case 46 -> 32;
               case 47 -> 18;
               case 48 -> 24;
               case 49 -> 44;
               case 50 -> 41;
               case 51 -> 29;
               case 52 -> 37;
               case 53 -> 3;
               case 54 -> 57;
               case 55 -> 36;
               case 56 -> 59;
               case 57 -> 42;
               case 58 -> 2;
               case 59 -> 20;
               case 60 -> 51;
               case 61 -> 21;
               case 62 -> 50;
               default -> 8;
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

            j[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      i[0] = "PYLe3bLCN9)v\\@\u0005(-~ZE_e(zOG\u0005Ė";
      i[1] = double.class;
      j[1] = "java/lang/Double";
      i[2] = "OZ},\u0013\u001dS@\u007fp\t\tCC4a\r\u0001EFn,\b\u0005PD4Ī";
      i[3] = boolean.class;
      j[3] = "java/lang/Boolean";
      i[4] = "*Nn\n\u0007f6TlV\u001dr&W'G\u0019z R}\n\u001c~5P'К";
      i[5] = "\u001aY\u001e?\fj\u0006C\u001cc\u0016~\u0016@Wr\u0012v\u0010E\r?\u0017r\u0005GW\u0558";
      i[6] = "\u0012Rk\nA2\u0012R|VM=\b\u0019|HM(\u000fh.\u0011\u001d";
      i[7] = long.class;
      j[7] = "java/lang/Long";
      i[8] = "\u0002l|2s~\u001ev~nij\u000eu5\u007fmb\bpo2`{\u00040iyoo\bl5USn\u0003z~ndy_Z";
      i[9] = "\u0016d\u0011HG\u0016\n~\u0013\u0014]\u0002\u001a}X\u0005Y\n\u001cx\u0002HT\u0013\u00108\u0004\u0003[\u0007\u001cdX\u0001G\u0002\t~\u001f\u0005\u001b*>d\u0017\u0016]\n\u001a";
      i[10] = float.class;
      j[10] = "java/lang/Float";
      i[11] = void.class;
      j[11] = "java/lang/Void";
      i[12] = "G\u0000/-Q0L\u000f>b,%^\u0015<!";
      i[13] = "<5Y5\\\r /[iF\u00190,\u0010xB\u00116)J5G\u0015#+\u0010՟";
      i[14] = "\u0013Ty,h]\u0018[hc\tS\u0013Pl9";
      i[15] = "\u0007s;' W\u001afc\u0005aZ\u0002`";
      i[16] = int.class;
      j[16] = "java/lang/Integer";
      i[17] = "\u001dBtrP\u0017\u0001Xv.J\u0003\u0011[=?N\u000b\u0017^grC\u0012\u001b\u001ef5\f\u0016\u001aU~9\f6\u001aU~9`\u0003\u0001U";
      i[18] = "\u0005\u0016\f[z\u001f\u000e\u0019\u001d\u0014\u0007\u0007\u001d\u001e\u0014]";
      i[19] = "2\tHG$\u0001,\u0001R\bl\u00016\u000bJOe\u001av.KHi\u00001\u0007P";
      i[20] = "4\fI DW(\u0016K|^C8\u0015\u0000mZK>\u0010Z _O+\u0012\u0000Ǩ";
      i[21] = "tyk:nF\u007fvzu\u0002Eqtx:.";
      i[22] = "(\u0013xC{')S\u001fÑE<6\u0018\"A8t;O\u001f";
      i[23] = ">H=vjLxJ\"!\u0003Ľ\u0007\nc~}Ov\\1u} ";
      i[24] = "i\u0001\n\u001aFu*UT\u0011=a.\fM$Gd,\u0005S\u0000g`?\u0019[\rRi9e\f\tWi%\u0014\fVPwT\u001d\\Z\u0000i)UQ\r=u:T\u000f\u000f@=7\u00032\u0013S<i\u0001O[^kT\u001d\\Z\u0000i)UQ\r=2j\u0005S\nRn9\u0000]kEceXV\u0016\rn2e\r\u0011A<>XT\u0004\u0006kT";
      i[25] = "`LB\u001e7t;\u0017YC^Ƽ[\tOLcs&AB\u001b^";
      i[26] = "i\u007fgBuO$e{[\u0004қX/kThL9t$Rgvgdi\u0003nK>q.T\u0004";
      i[27] = "z>3\u0004h)~>0\u0003XȌAg2\u0000<&0gm\u0007\"";
      i[28] = "$\u00047s\u0019\u001bb\u0006($pǝ\u001dG>|\u001eGcC>\u007f\u0019";
      i[29] = "K$u^3(\u0010\u007fn\u0003Z˦pax\fg/\r)u[";
      i[30] = "T\u001egI\u000e;\u0019\u0004{P\u007f\u0558eNtK\u000fs\\\u0003nW\u0016";
      i[31] = "i=>p\u0004M/?!'mоP\u007f`x\u0013N!)2s\u0013!";
      i[32] = "L'\u0011\u0011\u000bp\u0017|\nLbЩww\u001cH\u0002t\u000b}M\u000f\u001a";
      i[33] = "-\u0010v?<b#\u0014l6\u0002p'\u000bp>k|\u001e\u0005p.o\u001az\\p-mk,\u000e{-\u0002";
      i[34] = "\u0005\u0017gYID^L|\u0004 Ӈ>Rj\u000b\u001dCC\u001ag\\ ";
      i[35] = "X`{\b~:Mr/\t\u0002l^qJ\rcfZwc<egTw\u0012\u001eaf\u000e7i\u001e;lY\r";
      i[36] = "Q\u0010YD\u001bU\nKB\u0019r_j\u0011\u0004\u0019O_\u0018\u0016\u0000WN6V\u0013\u0004\u001a\u001bDQ\u0017J\u001br";
      i[37] = "5N\n8Y+n\u0015\u0011e0)u3\u000e%]2c\u001fi#^y3\u0017\u0014kS.\u000e\u000b\u0007j\r,sC\n=0r>\u0017\u00174A$l\u001c\u0017[";
      i[38] = "7\\]V;4aV\u001f\tC-zM\u001e\u0003%:[V\u0001\u0003\u0006'cS\u0005\u0015C{>W\u001d\u0015;#hX\bn";
      i[39] = "f>:\u0014~e=e!I\u0017Ǯ]ohM)t:x \u0013&";
      i[40] = "\u0006.a!9I\u0011f?.KG\u0012g?nK\u001f\u0014y7%*D[\u007f8\u001fzP\fsa~!\u001f\n|[";
      i[41] = "\u0000CJFE\bFAU\u0011,\u000bTG~GJ\bTAIP,Y]\u0003UQT\u001a\t]^*";
      i[42] = "z\u0000W|\u007f\rzZ]+E\u0019~\u001fh\u000e\u000fvy_H./\u0017)\n_>E";
      i[43] = "F!&mZLGaAƭdWX*|o\u0019\u001fU}A";
      i[44] = "6W\u0013c'!6\r\u00194\u001d\u0010\u001b}=\u001d\u001d3<QKdf3f[\u001c";
      i[45] = "}YV oS>\r\b+\u0014G:T\u0011\u000by@<T\b>pF@E\u0000`)O=\r\r7\u0014S.\fS5i\u001b#[n)z\u001a}Y\u0013awM@E\u0000`)O=\r\r7\u0014\u0014~]\u000f0{H-X\u0001Q~\u0017:R\u00040.B-Bn;(Q/W\u000fk}F?=Q+h\u001a*\u0000\b>/M@";
      i[46] = "xW\u001dR}W>U\u0002\u0005\u0014ƧAW\u001d\u000f)_<\u001f\u0010X";
      i[47] = "\tjC\u0003+\u0010R1X^BӰ2j\u0019\u0000;\bJ2O\u000f.";
      i[48] = "^\u0012\u0002\t_\u0011\u001dF\\\u0002$\u0005\u0019\u001fE7^\u0000\u001b\u0016[\u0013~\u0004\b\nS\u001eK\r\u000ev\u0004\u001aN\r\u0012\u0007\u0004EI\u0013c\u000eTI\u0019\r\u001eFY\u001e$\u0011\rG\u0007\u001cYY\u0000\u0010:\u0000JX^\u0012GHG\u000fc\u000eTI\u0019\r\u001eFY\u001e$V\u0019\n\u000b\u0012\u0019\u000f\fM\\x";
      i[49] = "V2Py#`\riK$JƳm1Qp.r\u001c1\u000ew0";
      i[50] = "o06\u0012e\u001c4k-O\fűTf,\u0013f\u0014n2(\u0003<";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = i[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(j[var4]);
            i[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field c(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field d(Class var0, String var1, Class var2) {
      Field var3 = c(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = d(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field g(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = j[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               i[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     i[var4] = var13;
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
               var12 = f(1003324842782408L, 0L);
            }
         }
      }
   }

   private static Method c(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method d(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = c(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = d(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method h(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = j[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = f(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = c(var23, var10, var15, var13, var14);
            if (var26 != null) {
               i[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f(1003324842782408L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = d(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     i[var4] = var19;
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
               var23 = f(1003324842782408L, 0L);
            }
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 199 && var8 != 193 && var8 != 'G' && var8 != 'p') {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 223) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 163) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 199) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 193) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'G') {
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

   private static Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = b(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_A915B1" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
