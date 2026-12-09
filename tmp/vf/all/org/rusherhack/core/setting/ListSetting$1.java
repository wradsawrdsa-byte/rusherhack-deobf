package org.rusherhack.core.setting;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Optional;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.local.LocalAccess;

public final class ListSetting$1 extends Setting$SettingCommand<ListSetting<T>> {
   private static final long a = C_D10D50.a(3358708133052732645L, -8585184441218395480L, MethodHandles.lookup().lookupClass()).a(36212922130350L);
   private static final String c;
   private static final Object[] h = new Object[22];
   private static final String[] i = new String[22];

   @CommandExecutor
   @CommandExecutor$Argument({"true/false"})
   private String ͳ(Optional<Boolean> param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/core/setting/ListSetting$1.a J
      // 03: ldc2_w 105756768952862
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -607585866032666813
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/core/setting/BooleanSetting.ʴ ()Z
      // 11: istore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 1
      // 18: dup
      // 19: ldc2_w -606075163274298936
      // 1c: lload 2
      // 1d: pop2
      // 1e: pop2
      // 1f: getfield org/rusherhack/core/setting/ListSetting$1.this$0 Lorg/rusherhack/core/setting/ListSetting;
      // 22: swap
      // 23: ldc2_w -606075163274298936
      // 26: lload 2
      // 27: pop2
      // 28: pop2
      // 29: getfield org/rusherhack/core/setting/ListSetting$1.this$0 Lorg/rusherhack/core/setting/ListSetting;
      // 2c: ldc2_w -606107055132788381
      // 2f: lload 2
      // 30: pop2
      // 31: pop2
      // 32: invokevirtual org/rusherhack/core/setting/ListSetting.isToggled ()Z
      // 35: iload 4
      // 37: ifne 64
      // 3a: ifne 63
      // 3d: goto 4d
      // 40: ldc2_w -606214278958951702
      // 43: lload 2
      // 44: pop2
      // 45: pop2
      // 46: checkcast net/minecraft/class_151
      // 49: invokestatic org/rusherhack/core/setting/ListSetting$1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4c: athrow
      // 4d: bipush 2
      // 4e: bipush 3
      // 4f: ixor
      // 50: dup
      // 51: dup
      // 52: pop2
      // 53: goto 67
      // 56: ldc2_w -606214278958951702
      // 59: lload 2
      // 5a: pop2
      // 5b: pop2
      // 5c: checkcast net/minecraft/class_151
      // 5f: invokestatic org/rusherhack/core/setting/ListSetting$1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 62: athrow
      // 63: bipush 0
      // 64: bipush 1
      // 65: dup
      // 66: pop2
      // 67: ldc2_w -606257819733281605
      // 6a: lload 2
      // 6b: pop2
      // 6c: pop2
      // 6d: invokevirtual org/rusherhack/core/setting/ListSetting.setToggled (Z)V
      // 70: getstatic org/rusherhack/core/setting/ListSetting$1.c Ljava/lang/String;
      // 73: ldc2_w -607884980483455668
      // 76: lload 2
      // 77: pop2
      // 78: pop2
      // 79: checkcast java/lang/String
      // 7c: invokestatic org/rusherhack/core/utils/Timer.$ (Ljava/lang/String;)Ljava/lang/String;
      // 7f: bipush 2
      // 80: bipush 1
      // 81: dup
      // 82: pop2
      // 83: anewarray 75
      // 86: bipush 1
      // 87: dup
      // 88: pop2
      // 89: dup
      // 8a: bipush 2
      // 8b: bipush 5
      // 8c: iand
      // 8d: bipush 1
      // 8e: dup
      // 8f: pop2
      // 90: aload 1
      // 91: ldc2_w -607636072993663172
      // 94: lload 2
      // 95: pop2
      // 96: pop2
      // 97: getfield org/rusherhack/core/setting/Setting$SettingCommand.setting Lorg/rusherhack/core/setting/Setting;
      // 9a: checkcast org/rusherhack/core/setting/ListSetting
      // 9d: ldc2_w -607531205612760308
      // a0: lload 2
      // a1: pop2
      // a2: pop2
      // a3: invokevirtual org/rusherhack/core/setting/Setting.getName ()Ljava/lang/String;
      // a6: aastore
      // a7: dup
      // a8: bipush 3
      // a9: bipush 1
      // aa: ishr
      // ab: dup
      // ac: dup
      // ad: pop2
      // ae: aload 1
      // af: ldc2_w -607636072993663172
      // b2: lload 2
      // b3: pop2
      // b4: pop2
      // b5: getfield org/rusherhack/core/setting/Setting$SettingCommand.setting Lorg/rusherhack/core/setting/Setting;
      // b8: checkcast org/rusherhack/core/setting/ListSetting
      // bb: ldc2_w -607938703239328710
      // be: lload 2
      // bf: pop2
      // c0: pop2
      // c1: invokevirtual org/rusherhack/core/setting/ListSetting.getDisplayValue ()Ljava/lang/String;
      // c4: aastore
      // c5: ldc2_w -607485311318203936
      // c8: lload 2
      // c9: invokedynamic M (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/core/setting/ListSetting$1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ce: areturn
   }

   public ListSetting$1(ListSetting var1, AbstractCommand var2, ListSetting var3) {
      super(var2, var3);
      this.this$0 = var1;
   }

   static {
      c();
      long var0 = a ^ 43424579263968L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("\u008c=xg]\u0002¾\u0084\u001f\u0099ö¶%\u0086ãð".getBytes("ISO-8859-1"));
      String var5 = b(var4).intern();
      byte var10001 = -1;
      c = var5;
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

   private static int i(long var0, long var2) {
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
               case 0 -> 32;
               case 1 -> 3;
               case 2 -> 13;
               case 3 -> 57;
               case 4 -> 60;
               case 5 -> 5;
               case 6 -> 0;
               case 7 -> 31;
               case 8 -> 33;
               case 9 -> 58;
               case 10 -> 26;
               case 11 -> 50;
               case 12 -> 44;
               case 13 -> 30;
               case 14 -> 23;
               case 15 -> 1;
               case 16 -> 2;
               case 17 -> 41;
               case 18 -> 46;
               case 19 -> 53;
               case 20 -> 36;
               case 21 -> 16;
               case 22 -> 22;
               case 23 -> 54;
               case 24 -> 63;
               case 25 -> 21;
               case 26 -> 8;
               case 27 -> 7;
               case 28 -> 6;
               case 29 -> 20;
               case 30 -> 27;
               case 31 -> 43;
               case 32 -> 10;
               case 33 -> 55;
               case 34 -> 25;
               case 35 -> 15;
               case 36 -> 24;
               case 37 -> 61;
               case 38 -> 42;
               case 39 -> 17;
               case 40 -> 49;
               case 41 -> 11;
               case 42 -> 38;
               case 43 -> 19;
               case 44 -> 29;
               case 45 -> 34;
               case 46 -> 35;
               case 47 -> 14;
               case 48 -> 39;
               case 49 -> 9;
               case 50 -> 40;
               case 51 -> 48;
               case 52 -> 18;
               case 53 -> 62;
               case 54 -> 12;
               case 55 -> 47;
               case 56 -> 45;
               case 57 -> 51;
               case 58 -> 4;
               case 59 -> 52;
               case 60 -> 37;
               case 61 -> 28;
               case 62 -> 59;
               default -> 56;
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

   private static void c() {
      h[0] = "7T\u001e/5\u0018+N\u001cs/\f;MWb(\u001f=\b\nd3\u00191H\u001e/\u000b\u0004+R*d3\u00191H\u001e";
      h[1] = boolean.class;
      i[1] = "java/lang/Boolean";
      h[2] = "k\u0004\u0011Wegw\u001e\u0013\u000b\u007fsg\u001dX\u001ax`aX\u0005\u001ccfm\u0018\u0011W[{w\u0002%\u001ccfm\u0018\u0011]&";
      h[3] = "59\u0003>@\u0016)#\u0001bZ\u00029 Js]\u0011?e\u0017uF\u00173%\u0003>a\u0006.?\r~UG\t.\u0010d[\r=\b\u000b}_\u00024/";
      h[4] = "FSE('SZIGt=GJJ\fe:TL\u000fQc!R@OE(\u0006C]UKh2";
      h[5] = "\u001cC;~-S\u0017L*1PK\u0004K#x";
      h[6] = void.class;
      i[6] = "java/lang/Void";
      h[7] = "Aq[{S1AqL'_>[:L9_+\\K\u001e`\u000f";
      h[8] = "\u0013m&lI{\u000fw$0So\u001fto!T|\u001912'Oz\u0015q&lya\u0013s$#U]\u0019k5+Ui";
      h[9] = "wI\u0019e\u0013(\u0002i\u0012j\u0002gcg\u0019a\u0006=\u0017";
      h[10] = "\t_b*M0\u0015E`vW$\u0005F+gP7\u0003\u0003ppV)\u0015\u0003QmR \u0014";
      h[11] = "\tX\u0001+ A\u0002W\u0010dAO\t\\\u0014>";
      h[12] = "jyS*dAzrCRpNyWZ=dGhg=k0H;tZclJ{\u000b\u0001;kAanT;{\u001e\u0005";
      h[13] = "7KF`/Ns\u001d_~K\u0019\u000e\u0010Tm+J7M\u0007j p3DAqqIn\u0017FzK";
      h[14] = "\u0004y\u0015 c7\u0014r\u0005Xm.7l\u00147h8\u0007\u000bBcgk\u0014lJ?e+k";
      h[15] = "\u0019?Rv\u0004\u001f]iKh`]@8R+X!O+G\u007f\u000fC_ W";
      h[16] = "\u0013\u0011K?+\\@\u000f\u000e+IZD\u000b\f1/N)LHl2]\u0014\r\u001a)+";
      h[17] = "RZyY\u0000R\t@xNdʕo\u001e9UZV\b\u0016eW\u001a)";
      h[18] = "\u0001giARC@5,X.\u0011W#\u0013SK\u0013:d)GC\u0002\u0005.nX_~";
      h[19] = "S\u0007'L\u000b\u007f\u0019@8Pw.\u000f\u0001?H\u000b@S\u0007'L\u000b\u007f\u0019@8Pw~\u0012\u0007d@\u0015zYF0!L<\u0015\u0016&\u001e\u0006{\n\nZ";
      h[20] = "\u0018\u001agIY\u001c\b\u0011w1Y\u0013\u000b$hJN\u001a\u001e\u0019WXR\u0003\u001ah2MK\u0013\u000bWx\nT\u000fw";
      h[21] = "E\u001c^GUZA\u0011\u0019X2\nz\u001a\u001d]_ZEPZBC&A]\u001cMN\u0019\u000b\u001a\u0003Q2";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = e(var12, var10, var11);
            if (var13 != null) {
               h[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = f(var14[var15], var10, var11);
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
               var12 = j(823254323274081L, 0L);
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = i[var4];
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
               h[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = j(823254323274081L, 0L);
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
               var23 = j(823254323274081L, 0L);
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
         if (var8 != 201 && var8 != 237 && var8 != 'p' && var8 != 'j') {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'N') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'M') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 201) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 237) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'p') {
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

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/core/setting/ListSetting$1" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
