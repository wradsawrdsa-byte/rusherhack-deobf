package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Collection;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.command.arg.PlayerReference;
import org.rusherhack.client.api.ui.panel.PanelBase;
import org.rusherhack.core.setting.ListSetting;
import org.rusherhack.local.LocalAccess;

public final class C_DA556C extends C_CB2D30 {
   private static final long h = C_D10D50.a(2165168512118963321L, 992590431001726789L, MethodHandles.lookup().lookupClass()).a(61718963836364L);
   private static final String i;
   private static final Object[] j = new Object[33];
   private static final String[] l = new String[33];

   public C_DA556C(PanelBase<?> var1, C_007646 var2, C_007646 var3) {
      super(var2, var3);
      this.ǆ = var1;
   }

   @Override
   public boolean ф() {
      int var10002 = 2 ^ 3;
      return (boolean)(2 ^ 3);
   }

   @Override
   public String Қ() {
      long var1 = h ^ 70348451081368L;
      long var10001 = -6972864494283814802L;
      String var10000 = PlayerReference.$(i);
      int var10003 = 2 ^ 3;
      Object[] var3 = new Object[2 ^ 3];
      int var4 = 1;
      var4 = 3 >> 2;
      boolean var10005 = true;
      long var8 = -6974849201538635754L;
      long var9 = -6974306763144690775L;
      ListSetting var10004 = (ListSetting)C_4E4229.Ř(this.ǆ);
      long var10 = -6974408438443364258L;
      Collection var6 = var10004.getList();
      long var11 = -6974461805875953035L;
      int var7 = var6.size();
      long var12 = -6974240069447221861L;
      var3[var4] = var7;
      return a<"d">(var10000, var3, -6974909846619341386L, var1);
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
      // 00: getstatic org/rusherhack/client/impl/C_DA556C.h J
      // 03: ldc2_w 19563461389002
      // 06: lxor
      // 07: lstore 6
      // 09: ldc2_w -2781369461374859210
      // 0c: lload 6
      // 0e: pop2
      // 0f: pop2
      // 10: invokestatic org/rusherhack/client/impl/C_1842E9.İ ()Z
      // 13: istore 8
      // 15: aload 0
      // 16: iload 5
      // 18: istore 0
      // 19: astore 5
      // 1b: aload 5
      // 1d: dload 1
      // 1e: dload 3
      // 1f: ldc2_w -2781164223063409250
      // 22: lload 6
      // 24: pop2
      // 25: pop2
      // 26: invokevirtual org/rusherhack/client/impl/C_007646.ͷ (DD)Z
      // 29: iload 8
      // 2b: ifne 93
      // 2e: ifeq 8b
      // 31: goto 42
      // 34: ldc2_w -2782098053316147411
      // 37: lload 6
      // 39: pop2
      // 3a: pop2
      // 3b: checkcast net/minecraft/class_151
      // 3e: invokestatic org/rusherhack/client/impl/C_DA556C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 41: athrow
      // 42: ldc2_w -2781295417264533703
      // 45: lload 6
      // 47: pop2
      // 48: pop2
      // 49: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 4c: ldc2_w -2781217315447401100
      // 4f: lload 6
      // 51: pop2
      // 52: pop2
      // 53: invokevirtual org/rusherhack/client/C_D4316F.ę ()Lorg/rusherhack/client/impl/C_00B3D6;
      // 56: new org/rusherhack/client/impl/C_1842E9
      // 59: dup
      // 5a: aload 5
      // 5c: ldc2_w -2781406343710757308
      // 5f: lload 6
      // 61: pop2
      // 62: pop2
      // 63: getfield org/rusherhack/client/impl/C_DA556C.ǆ Lorg/rusherhack/client/impl/C_4E4229;
      // 66: invokespecial org/rusherhack/client/impl/C_1842E9.<init> (Lorg/rusherhack/client/impl/C_4E4229;)V
      // 69: ldc2_w -2781837102420910296
      // 6c: lload 6
      // 6e: pop2
      // 6f: pop2
      // 70: checkcast org/rusherhack/client/api/feature/window/Window
      // 73: invokevirtual org/rusherhack/client/impl/C_00B3D6.popupWindow (Lorg/rusherhack/client/api/feature/window/Window;)V
      // 76: bipush 4
      // 77: bipush 5
      // 78: ixor
      // 79: dup
      // 7a: dup
      // 7b: pop2
      // 7c: ireturn
      // 7d: ldc2_w -2782098053316147411
      // 80: lload 6
      // 82: pop2
      // 83: pop2
      // 84: checkcast net/minecraft/class_151
      // 87: invokestatic org/rusherhack/client/impl/C_DA556C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 8a: athrow
      // 8b: aload 5
      // 8d: dload 1
      // 8e: dload 3
      // 8f: iload 0
      // 90: invokespecial org/rusherhack/client/impl/C_CB2D30.mouseClicked (DDI)Z
      // 93: ireturn
   }

   static {
      h();
      long var0 = h ^ 138004463823906L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("-s\u001f&\u009cá\u0095\u009e_\u008f8\u0080\u00ad\u0006'\u0099".getBytes("ISO-8859-1"));
      String var5 = b(var4).intern();
      byte var10001 = -1;
      i = var5;
   }

   private static class_151 a(class_151 var0) {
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

   private static int y(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (l[var4] != null) {
         return var4;
      } else {
         Object var5 = j[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 38;
               case 1 -> 32;
               case 2 -> 41;
               case 3 -> 11;
               case 4 -> 63;
               case 5 -> 52;
               case 6 -> 35;
               case 7 -> 60;
               case 8 -> 56;
               case 9 -> 42;
               case 10 -> 33;
               case 11 -> 46;
               case 12 -> 61;
               case 13 -> 54;
               case 14 -> 34;
               case 15 -> 1;
               case 16 -> 13;
               case 17 -> 43;
               case 18 -> 7;
               case 19 -> 40;
               case 20 -> 55;
               case 21 -> 5;
               case 22 -> 17;
               case 23 -> 49;
               case 24 -> 47;
               case 25 -> 45;
               case 26 -> 28;
               case 27 -> 30;
               case 28 -> 62;
               case 29 -> 23;
               case 30 -> 3;
               case 31 -> 53;
               case 32 -> 9;
               case 33 -> 15;
               case 34 -> 27;
               case 35 -> 51;
               case 36 -> 6;
               case 37 -> 21;
               case 38 -> 24;
               case 39 -> 37;
               case 40 -> 22;
               case 41 -> 10;
               case 42 -> 20;
               case 43 -> 19;
               case 44 -> 16;
               case 45 -> 4;
               case 46 -> 36;
               case 47 -> 31;
               case 48 -> 26;
               case 49 -> 25;
               case 50 -> 48;
               case 51 -> 59;
               case 52 -> 57;
               case 53 -> 14;
               case 54 -> 2;
               case 55 -> 44;
               case 56 -> 29;
               case 57 -> 39;
               case 58 -> 12;
               case 59 -> 50;
               case 60 -> 18;
               case 61 -> 58;
               case 62 -> 8;
               default -> 0;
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

   private static void h() {
      j[0] = "q=k\u0002}\u001cm'i^g\b}$\"Oc\u0000{!x\u0002f\u0004n#\"K";
      j[1] = "L9FnfkL9Q2jdVrQ,jqQ\u0003\u0003u:";
      j[2] = "m[\u001a\tt\u0001qA\u0018Un\u0015aBSDj\u001dgG\t\to\u0019rESǖ";
      j[3] = "\u001c(dTx5\u00002f\bb!\u00101-\u0019f)\u00164wTk0\u001ate\u001fk4\u0006(fT})\u001d>l\r$\u0017\u001a4g\u0015}";
      j[4] = void.class;
      l[4] = "java/lang/Void";
      j[5] = "d+ohWFx1m4MRh2&%IZn7|hL^{5&ě";
      j[6] = double.class;
      l[6] = "java/lang/Double";
      j[7] = boolean.class;
      l[7] = "java/lang/Boolean";
      j[8] = "I\u0002)\u0014\u001afU\u0018+H\u0000rE\u001b`Y\u0004zC\u001e:\u0014з";
      j[9] = "\u0003C%3\n\u0000\u001fY'o\u0010\u0014\u000fZl~\u0014\u001c\t_63\u0011\u0018\u001c]lѲ";
      j[10] = "\fF\u001fTn\u0011\u0010\\\u001d\bt\u0005\u0000_V\u0019p\r\u0006Z\fTu\t\u0013XVə";
      j[11] = ":$F0|\u0006&>Dlf\u00126=\u000f}a\u00010xR{z\u0007<8F0]\u0016!\"Hpi";
      j[12] = "Hy$3Z\\Cv5|=^V}57\u0006";
      j[13] = int.class;
      l[13] = "java/lang/Integer";
      j[14] = "8!x5iy$;zism481xt~2}l~ox>=x5We$'L~ox>=x";
      j[15] = "\u0007`\u0018-Wo\u0019h\u0002b:u\u0001m\u000b/\rs\u0002o";
      j[16] = "\u001a>\u0011u\u0011&\u00111\u0000:l>\u00026\ts";
      j[17] = "\u001dVke11hv`j ~\txka$$}";
      j[18] = "\u0014\u001a1\u001c=`\b\u00003@'t\u0018\u0003xQ#|\u001e\u0006\"\u001c.e\u0012F0W.a\u000e\u001a3\u001c,z\u0016\u00057\\+;\u001a\u001a1\u001c\u001fy\u001a\u00113@\u001dp\u001d\r$W!v\u001e";
      j[19] = "#\u001c|\u007f]W(\u0013m0<Y#\u0018ij";
      j[20] = "..]\n=@v$IO\u0007Ĩ\u0010h_\n}B(0U\u001e8x hL\u0017j\u0004l$X\u0014\u0007";
      j[21] = "\u0013?IG\u0019\b\re\u0019.N7Oj\u000bK[\u0007\u001ae\fQ'\u000eF&\u0012R\u0017[I!\b.";
      j[22] = "\":\u0011=\n]'0\u001f8qF|&\u001d8._}2\u0007?q\u0004a;\u00008\u0000X*2\u001b@KB%`\u0005q\u001b[*/`";
      j[23] = "[\rq\u0018J+\f\u0014m\u001d1j\u0002\u0016kNvzkC}A\tn\u000f\u0017m\u001b\u000f\u0014[\rq\u0018J+\f\u0014m\u001d1";
      j[24] = "QrI%>&W.\u0004;\u0002̷j/U3e0\u001aj\\|=HV\u007fH%z8\u0013v\u0007}\u0002uRwEz~v[c\bB";
      j[25] = "L`\fq\u0013Q\t\u007fGwaſq%\u0013c\u001c\u0015\u0012 \u0019m\u0019n";
      j[26] = "+#{d3S||<0]\u0003/a\u0003>&\u0010Bt9`\"\u00063|\u007f#<l";
      j[27] = "uQT\u0013NA}\u0017\u0017\r$K}]\u0006l\u0015[~\u0017\u0011\bAK$\u0011k";
      j[28] = "\u0014;R(\u000eX\na\u0002AǾgO&\u0016;\n_\u0017,\u0002~";
      j[29] = ")5\u0017\u000eS\u000e|\u007f\u0017F6\u0018$~\r\u001eJv)5\u0017\u000eS\u000e|\u007f\u0017F6\u001c1xSLZ\u0007(t\u001aw\\G<}\r\u000f\t\r<5h";
      j[30] = "\u0006\u0017m\u001enwC\b&\u0018\u001c\u0380;Vj\u0006\u007f:\u0004\u0013uMy";
      j[31] = "Y])f!&\u0019Vq:\u001cŹf\rqn`y\u001a\u000exz-A";
      j[32] = "JOM\u00196S\u001d\u0010\u0017\u001b\u0006\u0019!D\u001b\u000b\u007fPY\u0011Q\u000b75K\u001fU\rcM\u001eUUE\u0006";
   }

   private static Class z(long var0, long var2) {
      Class var5 = null;
      int var4 = y(var0, var2);
      Object var6 = j[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(l[var4]);
            j[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field m(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field n(Class var0, String var1, Class var2) {
      Field var3 = m(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = n(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field A(long var0, long var2) {
      int var4 = y(var0, var2);
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = l[var4];
         int var7 = var6.indexOf(8);
         Class var8 = z(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = z(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = m(var12, var10, var11);
            if (var13 != null) {
               j[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = n(var14[var15], var10, var11);
                  if (var13 != null) {
                     j[var4] = var13;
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
               var12 = z(1349971963253227L, 0L);
            }
         }
      }
   }

   private static Method m(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method n(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = m(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = n(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method B(long var0, long var2) {
      int var4 = y(var0, var2);
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = l[var4];
         int var7 = var6.indexOf(8);
         Class var8 = z(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = z(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = m(var23, var10, var15, var13, var14);
            if (var26 != null) {
               j[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = z(1349971963253227L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = n(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     j[var4] = var19;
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
               var23 = z(1349971963253227L, 0L);
            }
         }
      }
   }

   private static MethodHandle g(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 210 && var8 != 'H' && var8 != 'C' && var8 != 'L') {
            var11 = B(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 240) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'd') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = A(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 210) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'H') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'C') {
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

   private static Object g(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = g(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("g".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_DA556C" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
