package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.local.LocalAccess;

public final class C_8748A1 extends C_C07718 {
   private static final long b = C_D10D50.a(-6370872888907744493L, -1411800538058021464L, MethodHandles.lookup().lookupClass()).a(234499115529238L);
   private static final String m;
   private static final Object[] u = new Object[33];
   private static final String[] v = new String[33];

   @Override
   public void render(RenderContext param1, double param2, double param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_8748A1.b J
      // 003: ldc2_w 15702993801127
      // 006: lxor
      // 007: lstore 6
      // 009: aload 0
      // 00a: astore 9
      // 00c: ldc2_w -6245133629537032229
      // 00f: lload 6
      // 011: pop2
      // 012: pop2
      // 013: invokestatic org/rusherhack/client/impl/C_964CFF.ж ()I
      // 016: aload 9
      // 018: ldc2_w -6245351025553642731
      // 01b: lload 6
      // 01d: pop2
      // 01e: pop2
      // 01f: getfield org/rusherhack/client/impl/C_8748A1.ž Lorg/rusherhack/client/impl/C_88FB25;
      // 022: ldc2_w -6243273534101992303
      // 025: lload 6
      // 027: pop2
      // 028: pop2
      // 029: getfield org/rusherhack/client/impl/C_88FB25.ơ Ljava/util/HashMap;
      // 02c: ldc2_w -6244319640786180240
      // 02f: lload 6
      // 031: pop2
      // 032: pop2
      // 033: getstatic org/rusherhack/client/api/feature/module/ModuleCategory.CLIENT Lorg/rusherhack/client/api/feature/module/ModuleCategory;
      // 036: ldc2_w -6244579479119479759
      // 039: lload 6
      // 03b: pop2
      // 03c: pop2
      // 03d: invokevirtual java/util/HashMap.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 040: checkcast org/rusherhack/client/impl/C_C07718
      // 043: astore 0
      // 044: istore 8
      // 046: iload 8
      // 048: ifne 10c
      // 04b: ldc2_w -6244602120014571425
      // 04e: lload 6
      // 050: pop2
      // 051: pop2
      // 052: getstatic org/rusherhack/client/impl/C_632E92.և Lorg/rusherhack/core/setting/BooleanSetting;
      // 055: ldc2_w -6244688339802419100
      // 058: lload 6
      // 05a: pop2
      // 05b: pop2
      // 05c: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 05f: checkcast java/lang/Boolean
      // 062: ldc2_w -6244982720409082652
      // 065: lload 6
      // 067: pop2
      // 068: pop2
      // 069: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 06c: ifeq 103
      // 06f: goto 080
      // 072: ldc2_w -6244255270957735671
      // 075: lload 6
      // 077: pop2
      // 078: pop2
      // 079: checkcast net/minecraft/class_151
      // 07c: invokestatic org/rusherhack/client/impl/C_8748A1.e (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 07f: athrow
      // 080: aload 0
      // 081: iload 8
      // 083: ifne 0c7
      // 086: goto 097
      // 089: ldc2_w -6244255270957735671
      // 08c: lload 6
      // 08e: pop2
      // 08f: pop2
      // 090: checkcast net/minecraft/class_151
      // 093: invokestatic org/rusherhack/client/impl/C_8748A1.e (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 096: athrow
      // 097: ldc2_w -6245209547141526274
      // 09a: lload 6
      // 09c: pop2
      // 09d: pop2
      // 09e: invokevirtual org/rusherhack/client/api/ui/panel/PanelBase.isHidden ()Z
      // 0a1: ifne 103
      // 0a4: goto 0b5
      // 0a7: ldc2_w -6244255270957735671
      // 0aa: lload 6
      // 0ac: pop2
      // 0ad: pop2
      // 0ae: checkcast net/minecraft/class_151
      // 0b1: invokestatic org/rusherhack/client/impl/C_8748A1.e (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b4: athrow
      // 0b5: aload 0
      // 0b6: goto 0c7
      // 0b9: ldc2_w -6244255270957735671
      // 0bc: lload 6
      // 0be: pop2
      // 0bf: pop2
      // 0c0: checkcast net/minecraft/class_151
      // 0c3: invokestatic org/rusherhack/client/impl/C_8748A1.e (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c6: athrow
      // 0c7: aload 9
      // 0c9: dup_x1
      // 0ca: aload 0
      // 0cb: ldc2_w -6245255311938811506
      // 0ce: lload 6
      // 0d0: pop2
      // 0d1: pop2
      // 0d2: invokevirtual org/rusherhack/client/api/ui/ElementBase.getX ()D
      // 0d5: ldc2_w -6244929551026003103
      // 0d8: lload 6
      // 0da: pop2
      // 0db: pop2
      // 0dc: invokevirtual org/rusherhack/client/api/ui/ElementBase.setX (D)V
      // 0df: ldc2_w -6244855883780798840
      // 0e2: lload 6
      // 0e4: pop2
      // 0e5: pop2
      // 0e6: invokevirtual org/rusherhack/client/api/ui/ElementBase.getY ()D
      // 0e9: aload 0
      // 0ea: ldc2_w -6244788145928129239
      // 0ed: lload 6
      // 0ef: pop2
      // 0f0: pop2
      // 0f1: invokevirtual org/rusherhack/client/impl/C_C07718.getHeight ()D
      // 0f4: dadd
      // 0f5: ldc2_w 3.0
      // 0f8: dadd
      // 0f9: ldc2_w -6245081732511826209
      // 0fc: lload 6
      // 0fe: pop2
      // 0ff: pop2
      // 100: invokevirtual org/rusherhack/client/api/ui/ElementBase.setY (D)V
      // 103: aload 9
      // 105: aload 1
      // 106: dload 2
      // 107: dload 4
      // 109: invokespecial org/rusherhack/client/impl/C_C07718.render (Lorg/rusherhack/client/api/render/RenderContext;DD)V
      // 10c: return
   }

   public C_8748A1(C_88FB25 var1, C_88FB25 var2) {
      long var3 = b ^ 83507048702607L;
      String var10002 = m;
      this.ž = var1;
      super(var2, Animation.$(var10002));
   }

   static {
      c();
      long var0 = b ^ 19082857342875L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("ñKÀ\u0014¬ÇT](zXg\u008f!\u0014P".getBytes("ISO-8859-1"));
      String var5 = c(var4).intern();
      byte var10001 = -1;
      m = var5;
   }

   private static class_151 e(class_151 var0) {
      return var0;
   }

   private static String c(byte[] var0) {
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

   private static int m(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (v[var4] != null) {
         return var4;
      } else {
         Object var5 = u[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 38;
               case 1 -> 39;
               case 2 -> 50;
               case 3 -> 18;
               case 4 -> 60;
               case 5 -> 35;
               case 6 -> 25;
               case 7 -> 12;
               case 8 -> 57;
               case 9 -> 8;
               case 10 -> 36;
               case 11 -> 54;
               case 12 -> 45;
               case 13 -> 47;
               case 14 -> 51;
               case 15 -> 4;
               case 16 -> 56;
               case 17 -> 0;
               case 18 -> 32;
               case 19 -> 27;
               case 20 -> 28;
               case 21 -> 2;
               case 22 -> 49;
               case 23 -> 30;
               case 24 -> 1;
               case 25 -> 53;
               case 26 -> 10;
               case 27 -> 48;
               case 28 -> 59;
               case 29 -> 52;
               case 30 -> 62;
               case 31 -> 61;
               case 32 -> 58;
               case 33 -> 34;
               case 34 -> 24;
               case 35 -> 9;
               case 36 -> 6;
               case 37 -> 21;
               case 38 -> 40;
               case 39 -> 44;
               case 40 -> 63;
               case 41 -> 14;
               case 42 -> 5;
               case 43 -> 22;
               case 44 -> 31;
               case 45 -> 20;
               case 46 -> 19;
               case 47 -> 37;
               case 48 -> 17;
               case 49 -> 15;
               case 50 -> 23;
               case 51 -> 43;
               case 52 -> 55;
               case 53 -> 13;
               case 54 -> 29;
               case 55 -> 11;
               case 56 -> 7;
               case 57 -> 16;
               case 58 -> 3;
               case 59 -> 41;
               case 60 -> 42;
               case 61 -> 46;
               case 62 -> 33;
               default -> 26;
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

            v[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void c() {
      u[0] = "n&M>h:r<Obr.b?\u0004sv&d:^>s\"q8\u0004Ʉ";
      u[1] = "'pw\u0011~c'p`Mrl=;`Sry:J2\n\"";
      u[2] = "CqK)H\u0019_kIuR\rOh\u0002dV\u0005ImX)[\u001cE-Jb[\u0018YqI)W\u0003Hv@b\u0014!CgYk_/MwI`U\u001eU";
      u[3] = "3\u0010QO+Q/\nS\u00131E?\t\u0018\u00026V9LE\u0004-P5\fQO\nA(\u0016_\u000f>";
      u[4] = "*c7R\u0014H!l&\u001duF*g\"G";
      u[5] = "xEf\u0013:9d_dO -t\\/^$%rYu\u0013!!g[/Í";
      u[6] = double.class;
      v[6] = "java/lang/Double";
      u[7] = "H\u000f\u001fm\u000e\u0014V\u0007\u0005\"h\u0000Q\u0006$mP";
      u[8] = "HKzC$&TQx\u001f>2DR3\u000e::BWiC?>WU3ԩ";
      u[9] = "\u001c\u0011.\r\n%\u0000\u000b,Q\u00101\u0010\bg@\u0017\"\u0016M:F\f$\u001a\r.\r:?\u001c\u000f,B\u0016\u0003\u0016\u0017=J\u00167";
      u[10] = "\u0001XB=;L\nWSrWO\u0004UQ={";
      u[11] = boolean.class;
      v[11] = "java/lang/Boolean";
      u[12] = ">%\u001d`X\u001a\"?\u001f<B\u000e2<T-F\u000649\u000e`K\u001f8y\u000f'\u0004*=2\u0017+D\u001b\u00136\t+";
      u[13] = void.class;
      v[13] = "java/lang/Void";
      u[14] = "t \b5gHh:\ni}\\x9AxyT~<\u001b5|Pk>AÕ";
      u[15] = "\u00158H^\u0013\"\t\"J\u0002\t6\u0019!\u0001\u0013\r>\u001f$[^\b:\n&\u0001Ӻ";
      u[16] = int.class;
      v[16] = "java/lang/Integer";
      u[17] = "*hn Q@6rl|KT&q'mO\\ t} BE,4|g\rE$tlb\re$tlbaT6\u007f";
      u[18] = "gMB\u0003\u00128jY\u0007~\u001dJb\u0004G@L;:T\u0003Bpsb\u0001EB\u0001+2EG~";
      u[19] = "\u001d\byn3\u007fHA!f\u0003Q`9UF_\u001a\u001d\byn3\u007fHA!f";
      u[20] = "ii\u000bC\u0007I>i\u0000Z>\u001c>z4MZ\u000e>\u0006PYZ\u0019c7WGX\u001dS";
      u[21] = "y\u00018Kvv;\u0016(\u0017\f!/\u0004\tGm!\"\u0004I\u0016u\u007f|Ft\u0013b0~x";
      u[22] = "\u0016&\u000bH$&\u0011&\\W\u001e)Fd1\u000ec\"A(\u0000\t} E\u0018\u000bIz,\u001b)\fWx(+";
      u[23] = "\u001b sQ\u0002\u0013^`pT?צ%'oQTP\u001bc?DC";
      u[24] = " \u001eX!!Gn\u001dPc\u001bMxB^rrAAL^bv'/\u001dZ.yEt\u001aB%\u001b";
      u[25] = "\u0018J,BC&\u0012\u001e&Oy=ER\u000fsE?\u0019\u0010`N@(V\u0012^B\u0010vHL=\u001e\u001a\u007fZ.";
      u[26] = "&\u001bl\u0011h>,Of\u001cR1{\u0003O n''A \u001dk0hC\u001e";
      u[27] = "m\" \u0014Tlgv*\u0019nw0:\u0002%Rulxl\u0018Wb#zR\u0014\u0007<=$1H\r5/F";
      u[28] = "6\u000b\u0012{\u00079<_\u0018v=6k\u00130J\u0001 7Q^w\u00047xS`";
      u[29] = "|\u0016q\\:hq\u00024!Į\u001a)_p\u0019?\u007f=\b/Y";
      u[30] = "@UMKs\u000bWE\u0005F\u000fф)A]]r\u0016DHMPbz";
      u[31] = "K(EDq\u001d\u0019.A[\u0015\u0016[\u0004[Uy\u001aFD\n\u0001uFB&Q\u0006mM ";
      u[32] = "M0A\nGrYg\u001eJ ƾ$4G\b\\-D3G_C";
   }

   private static Class n(long var0, long var2) {
      Class var5 = null;
      int var4 = m(var0, var2);
      Object var6 = u[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(v[var4]);
            u[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field g(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field h(Class var0, String var1, Class var2) {
      Field var3 = g(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = h(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field o(long var0, long var2) {
      int var4 = m(var0, var2);
      Object var5 = u[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = v[var4];
         int var7 = var6.indexOf(8);
         Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = n(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = g(var12, var10, var11);
            if (var13 != null) {
               u[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = h(var14[var15], var10, var11);
                  if (var13 != null) {
                     u[var4] = var13;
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
               var12 = n(289423301718219L, 0L);
            }
         }
      }
   }

   private static Method g(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method h(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = g(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = h(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method p(long var0, long var2) {
      int var4 = m(var0, var2);
      Object var5 = u[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = v[var4];
         int var7 = var6.indexOf(8);
         Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = n(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = g(var23, var10, var15, var13, var14);
            if (var26 != null) {
               u[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = n(289423301718219L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = h(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     u[var4] = var19;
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
               var23 = n(289423301718219L, 0L);
            }
         }
      }
   }

   private static MethodHandle d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 254 && var8 != 162 && var8 != 170 && var8 != 243) {
            var11 = p(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'm') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 238) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 254) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 162) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 170) {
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

   private static Object d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = d(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite f(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_8748A1" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
