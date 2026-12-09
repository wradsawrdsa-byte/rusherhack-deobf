package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_151;
import org.rusherhack.client.api.render.IRenderable2D;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.ui.panel.PanelBase;
import org.rusherhack.core.interfaces.IClickable;
import org.rusherhack.core.interfaces.ITypeable;
import org.rusherhack.local.LocalAccess;

public abstract class C_204AD9 implements IClickable, ITypeable, IRenderable2D {
   public final C_5A063F Ƣ;
   public final double Ɣ;
   private static boolean Ι;
   private static final long b = C_D10D50.a(-119342211784971808L, -3192690790157634655L, MethodHandles.lookup().lookupClass()).a(5673235225457L);
   private static final Object[] g = new Object[30];
   private static final String[] h = new String[30];

   @Override
   public boolean charTyped(char var1) {
      int var10000 = 3 ^ 3;
      boolean var10002 = true;
      return (boolean)var10000;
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
      // 000: getstatic org/rusherhack/client/impl/C_204AD9.b J
      // 003: ldc2_w 136127708690564
      // 006: lxor
      // 007: lstore 5
      // 009: ldc2_w 6890832756454653056
      // 00c: lload 5
      // 00e: pop2
      // 00f: pop2
      // 010: invokestatic org/rusherhack/client/impl/C_204AD9.З ()Z
      // 013: istore 7
      // 015: dload 1
      // 016: aload 0
      // 017: ldc2_w 6890707835724445006
      // 01a: lload 5
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/client/impl/C_204AD9.Ƣ Lorg/rusherhack/client/impl/C_5A063F;
      // 021: ldc2_w 6890893049006961980
      // 024: lload 5
      // 026: pop2
      // 027: pop2
      // 028: invokevirtual org/rusherhack/client/impl/C_007646.Ʈ ()D
      // 02b: dcmpl
      // 02c: iload 7
      // 02e: ifeq 151
      // 031: iflt 14d
      // 034: goto 045
      // 037: ldc2_w 6891142010912748021
      // 03a: lload 5
      // 03c: pop2
      // 03d: pop2
      // 03e: checkcast net/minecraft/class_151
      // 041: invokestatic org/rusherhack/client/impl/C_204AD9.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 044: athrow
      // 045: dload 1
      // 046: aload 0
      // 047: ldc2_w 6890707835724445006
      // 04a: lload 5
      // 04c: pop2
      // 04d: pop2
      // 04e: getfield org/rusherhack/client/impl/C_204AD9.Ƣ Lorg/rusherhack/client/impl/C_5A063F;
      // 051: ldc2_w 6890893049006961980
      // 054: lload 5
      // 056: pop2
      // 057: pop2
      // 058: invokevirtual org/rusherhack/client/impl/C_007646.Ʈ ()D
      // 05b: aload 0
      // 05c: ldc2_w 6891047231323854995
      // 05f: lload 5
      // 061: pop2
      // 062: pop2
      // 063: invokevirtual org/rusherhack/client/impl/C_204AD9.Ө ()D
      // 066: dadd
      // 067: dcmpg
      // 068: iload 7
      // 06a: ifeq 151
      // 06d: goto 07e
      // 070: ldc2_w 6891142010912748021
      // 073: lload 5
      // 075: pop2
      // 076: pop2
      // 077: checkcast net/minecraft/class_151
      // 07a: invokestatic org/rusherhack/client/impl/C_204AD9.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 07d: athrow
      // 07e: ifgt 14d
      // 081: goto 092
      // 084: ldc2_w 6891142010912748021
      // 087: lload 5
      // 089: pop2
      // 08a: pop2
      // 08b: checkcast net/minecraft/class_151
      // 08e: invokestatic org/rusherhack/client/impl/C_204AD9.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 091: athrow
      // 092: dload 3
      // 093: aload 0
      // 094: ldc2_w 6890707835724445006
      // 097: lload 5
      // 099: pop2
      // 09a: pop2
      // 09b: getfield org/rusherhack/client/impl/C_204AD9.Ƣ Lorg/rusherhack/client/impl/C_5A063F;
      // 09e: ldc2_w 6892540948088885036
      // 0a1: lload 5
      // 0a3: pop2
      // 0a4: pop2
      // 0a5: invokevirtual org/rusherhack/client/impl/C_007646.ü ()D
      // 0a8: aload 0
      // 0a9: ldc2_w 6891395051666624490
      // 0ac: lload 5
      // 0ae: pop2
      // 0af: pop2
      // 0b0: getfield org/rusherhack/client/impl/C_204AD9.Ɣ D
      // 0b3: dadd
      // 0b4: dcmpl
      // 0b5: iload 7
      // 0b7: ifeq 151
      // 0ba: goto 0cb
      // 0bd: ldc2_w 6891142010912748021
      // 0c0: lload 5
      // 0c2: pop2
      // 0c3: pop2
      // 0c4: checkcast net/minecraft/class_151
      // 0c7: invokestatic org/rusherhack/client/impl/C_204AD9.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ca: athrow
      // 0cb: iflt 14d
      // 0ce: goto 0df
      // 0d1: ldc2_w 6891142010912748021
      // 0d4: lload 5
      // 0d6: pop2
      // 0d7: pop2
      // 0d8: checkcast net/minecraft/class_151
      // 0db: invokestatic org/rusherhack/client/impl/C_204AD9.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0de: athrow
      // 0df: dload 3
      // 0e0: aload 0
      // 0e1: ldc2_w 6890707835724445006
      // 0e4: lload 5
      // 0e6: pop2
      // 0e7: pop2
      // 0e8: getfield org/rusherhack/client/impl/C_204AD9.Ƣ Lorg/rusherhack/client/impl/C_5A063F;
      // 0eb: ldc2_w 6892540948088885036
      // 0ee: lload 5
      // 0f0: pop2
      // 0f1: pop2
      // 0f2: invokevirtual org/rusherhack/client/impl/C_007646.ü ()D
      // 0f5: aload 0
      // 0f6: ldc2_w 6891395051666624490
      // 0f9: lload 5
      // 0fb: pop2
      // 0fc: pop2
      // 0fd: getfield org/rusherhack/client/impl/C_204AD9.Ɣ D
      // 100: dadd
      // 101: aload 0
      // 102: ldc2_w 6890563288166573970
      // 105: lload 5
      // 107: pop2
      // 108: pop2
      // 109: invokevirtual org/rusherhack/client/impl/C_204AD9.ƣ ()D
      // 10c: dadd
      // 10d: dcmpg
      // 10e: iload 7
      // 110: ifeq 151
      // 113: goto 124
      // 116: ldc2_w 6891142010912748021
      // 119: lload 5
      // 11b: pop2
      // 11c: pop2
      // 11d: checkcast net/minecraft/class_151
      // 120: invokestatic org/rusherhack/client/impl/C_204AD9.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 123: athrow
      // 124: ifgt 14d
      // 127: goto 138
      // 12a: ldc2_w 6891142010912748021
      // 12d: lload 5
      // 12f: pop2
      // 130: pop2
      // 131: checkcast net/minecraft/class_151
      // 134: invokestatic org/rusherhack/client/impl/C_204AD9.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 137: athrow
      // 138: bipush 3
      // 139: bipush 5
      // 13a: iand
      // 13b: dup
      // 13c: dup
      // 13d: pop2
      // 13e: ireturn
      // 13f: ldc2_w 6891142010912748021
      // 142: lload 5
      // 144: pop2
      // 145: pop2
      // 146: checkcast net/minecraft/class_151
      // 149: invokestatic org/rusherhack/client/impl/C_204AD9.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 14c: athrow
      // 14d: bipush 0
      // 14e: bipush 1
      // 14f: dup
      // 150: pop2
      // 151: ireturn
   }

   public double ı() {
      long var1 = b ^ 139509498827677L;
      long var10001 = -812298964914150157L;
      long var10002 = -812556817717359477L;
      return this.Ɣ + this.ƣ() + 1.0;
   }

   @Override
   public boolean keyTyped(int var1, int var2, int var3) {
      int var10000 = 2 & 5;
      boolean var10002 = true;
      return (boolean)var10000;
   }

   @Override
   public IRenderer2D getRenderer() {
      long var1 = b ^ 73430313309356L;
      long var10001 = -5509996626172782234L;
      var10001 = -5509916064206548059L;
      PanelBase var10000 = this.Ƣ.getPanel();
      var10001 = -5509226578028369314L;
      return var10000.getRenderer();
   }

   @Override
   public IFontRenderer getFontRenderer() {
      long var1 = b ^ 135241938995890L;
      long var10001 = -5938358353287133320L;
      var10001 = -5938311389641306693L;
      PanelBase var10000 = this.Ƣ.getPanel();
      var10001 = -5939069548101901620L;
      return var10000.getFontRenderer();
   }

   public double Ө() {
      long var1 = b ^ 31783039677411L;
      long var10001 = 1497395620970331689L;
      var10001 = 1496777896983221786L;
      return this.Ƣ.getWidth() - 2.0;
   }

   public abstract double ƣ();

   public C_204AD9(C_5A063F var1, double var2, C_5A063F var4) {
      this.Ⱦ = var1;
      this.Ɣ = var2;
      this.Ƣ = var4;
   }

   @Override
   public boolean mouseClicked(double var1, double var3, int var5) {
      long var6 = b ^ 88127993151041L;
      long var10001 = -2781090305792364046L;
      var10001 = -2782499851370277432L;
      int var10002 = 3 >> 2;
      int var10000 = 3 >> 2;
      boolean var10004 = true;
      long var10003 = -2781928152390063409L;
      this.Ⱦ.Ȏ.setThemeSync((boolean)var10002);
      boolean var9 = true;
      return (boolean)var10000;
   }

   public static void Ȍ(boolean var0) {
      Ι = var0;
   }

   public static boolean З() {
      return Ι;
   }

   public static boolean ĕ() {
      boolean var0 = З();

      try {
         return !var0;
      } catch (class_151 var1) {
         throw b(var1);
      }
   }

   static {
      long var0 = b ^ 139029985045781L;
      a();
      long var10000 = 736037375984892421L;
      if (ĕ()) {
         long var10001 = 734460007296640319L;
         Ȍ(true);
      }
   }

   private static class_151 b(class_151 var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (h[var4] != null) {
         return var4;
      } else {
         Object var5 = g[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 27;
               case 1 -> 63;
               case 2 -> 14;
               case 3 -> 40;
               case 4 -> 3;
               case 5 -> 26;
               case 6 -> 16;
               case 7 -> 35;
               case 8 -> 56;
               case 9 -> 57;
               case 10 -> 5;
               case 11 -> 22;
               case 12 -> 15;
               case 13 -> 48;
               case 14 -> 25;
               case 15 -> 29;
               case 16 -> 38;
               case 17 -> 41;
               case 18 -> 62;
               case 19 -> 6;
               case 20 -> 46;
               case 21 -> 33;
               case 22 -> 7;
               case 23 -> 34;
               case 24 -> 23;
               case 25 -> 12;
               case 26 -> 39;
               case 27 -> 32;
               case 28 -> 59;
               case 29 -> 21;
               case 30 -> 52;
               case 31 -> 17;
               case 32 -> 18;
               case 33 -> 1;
               case 34 -> 4;
               case 35 -> 53;
               case 36 -> 2;
               case 37 -> 50;
               case 38 -> 47;
               case 39 -> 42;
               case 40 -> 9;
               case 41 -> 37;
               case 42 -> 58;
               case 43 -> 49;
               case 44 -> 44;
               case 45 -> 36;
               case 46 -> 28;
               case 47 -> 11;
               case 48 -> 43;
               case 49 -> 8;
               case 50 -> 24;
               case 51 -> 13;
               case 52 -> 54;
               case 53 -> 45;
               case 54 -> 0;
               case 55 -> 19;
               case 56 -> 30;
               case 57 -> 20;
               case 58 -> 61;
               case 59 -> 10;
               case 60 -> 55;
               case 61 -> 31;
               case 62 -> 51;
               default -> 60;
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

            h[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      g[0] = "0c~gjB,y|;pV<z7*t^:\u007fmgqZ/}7š";
      g[1] = double.class;
      h[1] = "java/lang/Double";
      g[2] = "\nRor\"d\u0016Hm.8p\u0006K&?<x\u0000N|r9|\u0015L&ԕ";
      g[3] = "1Lyo>]-V{3$I=U0\" A;Pjo-X7\u0010m$8\\7Pyo\u000fG2Ql\u0012)\\*Wp&";
      g[4] = boolean.class;
      h[4] = "java/lang/Boolean";
      g[5] = "\n,2S\u001fP\u001660\u000f\u0005D\u00065{\u001e\u0001L\u00000!S\fU\fp \u0014CU\u000400\u0011Cu\u000400\u0011$Q\u00003\u0017\u001c\u001e@";
      g[6] = "\u000e\u007fW\u0011ih\u0012eUMs|\u0002f\u001e\\wt\u0004cD\u0011zm\b#EV5m\u0000cUS5M\u0000cUSY|\u0012h";
      g[7] = "\u0017\nR@>=\u000b\u0010P\u001c$)\u001b\u0013\u001b\r !\u001d\u0016A@-8\u0011VG\u000b\",\u001d\n\u001b'\u001e-\u0016\u001cP\u001c):J<";
      g[8] = "M'\u00057\u0016\u001dQ=\u0007k\f\tA>Lz\b\u0001G;\u00167\r\u0005R9Lń";
      g[9] = "I}\u000btALI}\u001c(MCS6\u001c6MVTGNo\u001d";
      g[10] = "nwjD8\u001crmh\u0018\"\bbn#\t&\u0000dkyD+\u0019h+\u007f\u000f$\rdw#\f%\u0007u+D,%\u0007uWh\u0004.\fs`\u007f";
      g[11] = void.class;
      h[11] = "java/lang/Void";
      g[12] = "@8o(/OK7~gNA@<z=";
      g[13] = "/qMJ\u0017h+d\u0011\u0000{¦\u00128\u001b\u0012Fh}yL\u0010\u0016R";
      g[14] = "6:6S\"l7>9oś\u00162:(\n{'h37\u0003F";
      g[15] = "y\u001bZL\u0002\u0002xN@\u0007kɽ@E\u0016ZSC{F\u0010W\u0004";
      g[16] = "\u0015v\u0005I-\u001f\u0014r\nuɍe\u0011v\u001b\u0010tTK\u007f\u0004\u0019IU\u001b\u007f\u001fMv\u001cIiYu";
      g[17] = "\u0000\u0015=N\u0005]\u0001\u00112rǊ'\u0006\u00116O[HGF4\u001fa";
      g[18] = "aDXw\bK*JWn4B7HpcR@>4\u0014l\rD6[GmE\u0013Z";
      g[19] = "+>\u001f^.%*:\u0010bǠ_-4\f\u0012#&,a\u0016Y";
      g[20] = "4U\fjAZ0@P -ǆ\t\u001cZ2\u0010Zf]\r0@`";
      g[21] = "\"Qn@,l#Ua|ї\u0016&Qp\u0019u'|Xo\u0010H";
      g[22] = "\u0010\u0013\rn\u0010W\u0011\u0017\u0002RҔ-\u0016\u0017\u0006oNBW@\u0004?t";
      g[23] = "JH]!W\u001dINPvo]\u001d\tgy\u0002C\u001d.J\u007f\u0004&K\u001bG|R\u0017\u0011\u0012Xuo\u001cM\u0013\u0003!T\u001fK\u001eT\u0019";
      g[24] = "\t\u0011\\F;>\b\u0015Sz5D\b\u0000]\u0013c%I\u0003R\u001b_zI\u001cWF>;J\u0013_z";
      g[25] = "k\u0011@i\u0011R8\u0010\b>}R:\u000b7g\u001bA\r\u001a\u001fl\u0010G:\ry?BQ0\u001e\u00170\u0014\u0003(w";
      g[26] = "Z \u0015:ge^5Ip\u000b0\n,vjg#\u0007P\u0010abb]?Q6`2g";
      g[27] = ";<\u0002\u0014H\u0014:8\r(Țn=6\u0011XE\u0017<c\u000b\u0013";
      g[28] = "\u0010f8>G%Cgpi+%A|[:M&Azl-+w\u0011f`,\u0014vMpgW";
      g[29] = "?RyZv:>VvfƎ@9Vr[(/x\u0001p\u000b";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = g[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(h[var4]);
            g[var4] = var5;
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = h[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               g[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     g[var4] = var13;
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
               var12 = b(904694482229459L, 0L);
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = h[var4];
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
               g[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(904694482229459L, 0L);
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
                     g[var4] = var19;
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
               var23 = b(904694482229459L, 0L);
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
         if (var8 != 'h' && var8 != 207 && var8 != 218 && var8 != 'x') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'O') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 210) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'h') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 207) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 218) {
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

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_204AD9" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
