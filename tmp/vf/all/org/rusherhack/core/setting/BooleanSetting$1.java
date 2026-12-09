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

public final class BooleanSetting$1 extends Setting$SettingCommand<BooleanSetting> {
   private static final long a = C_D10D50.a(4846164211224376856L, -9127152464868709843L, MethodHandles.lookup().lookupClass()).a(21999494468915L);
   private static final String c;
   private static final Object[] h = new Object[25];
   private static final String[] i = new String[25];

   @CommandExecutor
   @CommandExecutor$Argument({"true/false"})
   private String ƈ(Optional<Boolean> param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/core/setting/BooleanSetting$1.a J
      // 03: ldc2_w 109683106197942
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -4441894554279680131
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/core/setting/BooleanSetting.i ()Z
      // 11: istore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 1
      // 18: ldc2_w -4441631109508293401
      // 1b: lload 2
      // 1c: pop2
      // 1d: pop2
      // 1e: getfield org/rusherhack/core/setting/Setting$SettingCommand.setting Lorg/rusherhack/core/setting/Setting;
      // 21: checkcast org/rusherhack/core/setting/BooleanSetting
      // 24: aload 0
      // 25: aload 1
      // 26: ldc2_w -4441631109508293401
      // 29: lload 2
      // 2a: pop2
      // 2b: pop2
      // 2c: getfield org/rusherhack/core/setting/Setting$SettingCommand.setting Lorg/rusherhack/core/setting/Setting;
      // 2f: checkcast org/rusherhack/core/setting/BooleanSetting
      // 32: ldc2_w -4441276756617591535
      // 35: lload 2
      // 36: pop2
      // 37: pop2
      // 38: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 3b: checkcast java/lang/Boolean
      // 3e: ldc2_w -4441743725844545000
      // 41: lload 2
      // 42: pop2
      // 43: pop2
      // 44: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 47: iload 4
      // 49: ifeq 76
      // 4c: ifne 75
      // 4f: goto 5f
      // 52: ldc2_w -4441759653306493953
      // 55: lload 2
      // 56: pop2
      // 57: pop2
      // 58: checkcast net/minecraft/class_151
      // 5b: invokestatic org/rusherhack/core/setting/BooleanSetting$1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5e: athrow
      // 5f: bipush 3
      // 60: bipush 1
      // 61: ishr
      // 62: dup
      // 63: dup
      // 64: pop2
      // 65: goto 79
      // 68: ldc2_w -4441759653306493953
      // 6b: lload 2
      // 6c: pop2
      // 6d: pop2
      // 6e: checkcast net/minecraft/class_151
      // 71: invokestatic org/rusherhack/core/setting/BooleanSetting$1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 74: athrow
      // 75: bipush 0
      // 76: bipush 1
      // 77: dup
      // 78: pop2
      // 79: ldc2_w -4441366433882272968
      // 7c: lload 2
      // 7d: pop2
      // 7e: pop2
      // 7f: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 82: ldc2_w -4441477932610350580
      // 85: lload 2
      // 86: pop2
      // 87: pop2
      // 88: invokevirtual java/util/Optional.orElse (Ljava/lang/Object;)Ljava/lang/Object;
      // 8b: checkcast java/lang/Boolean
      // 8e: ldc2_w -4441558976618642358
      // 91: lload 2
      // 92: pop2
      // 93: pop2
      // 94: invokevirtual org/rusherhack/core/setting/Setting.setValue (Ljava/lang/Object;)V
      // 97: getstatic org/rusherhack/core/setting/BooleanSetting$1.c Ljava/lang/String;
      // 9a: ldc2_w -4441032483561786033
      // 9d: lload 2
      // 9e: pop2
      // 9f: pop2
      // a0: checkcast java/lang/String
      // a3: invokestatic org/rusherhack/client/api/utils/objects/PlayerMessage.$ (Ljava/lang/String;)Ljava/lang/String;
      // a6: bipush 2
      // a7: bipush 1
      // a8: dup
      // a9: pop2
      // aa: anewarray 94
      // ad: bipush 1
      // ae: dup
      // af: pop2
      // b0: dup
      // b1: bipush 2
      // b2: bipush 5
      // b3: iand
      // b4: bipush 1
      // b5: dup
      // b6: pop2
      // b7: aload 1
      // b8: ldc2_w -4441631109508293401
      // bb: lload 2
      // bc: pop2
      // bd: pop2
      // be: getfield org/rusherhack/core/setting/Setting$SettingCommand.setting Lorg/rusherhack/core/setting/Setting;
      // c1: checkcast org/rusherhack/core/setting/BooleanSetting
      // c4: ldc2_w -4441175778375024488
      // c7: lload 2
      // c8: pop2
      // c9: pop2
      // ca: invokevirtual org/rusherhack/core/setting/Setting.getName ()Ljava/lang/String;
      // cd: aastore
      // ce: dup
      // cf: bipush 5
      // d0: bipush 2
      // d1: ishr
      // d2: dup
      // d3: dup
      // d4: pop2
      // d5: aload 1
      // d6: ldc2_w -4441631109508293401
      // d9: lload 2
      // da: pop2
      // db: pop2
      // dc: getfield org/rusherhack/core/setting/Setting$SettingCommand.setting Lorg/rusherhack/core/setting/Setting;
      // df: checkcast org/rusherhack/core/setting/BooleanSetting
      // e2: ldc2_w -4441437345143501911
      // e5: lload 2
      // e6: pop2
      // e7: pop2
      // e8: invokevirtual org/rusherhack/core/setting/BooleanSetting.getDisplayValue ()Ljava/lang/String;
      // eb: aastore
      // ec: ldc2_w -4441232103392513109
      // ef: lload 2
      // f0: invokedynamic t (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/core/setting/BooleanSetting$1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // f5: areturn
   }

   public BooleanSetting$1(BooleanSetting var1, AbstractCommand var2, BooleanSetting var3) {
      super(var2, var3);
   }

   static {
      c();
      long var0 = a ^ 128546656695046L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("SñÊÁÜûÞ¿¦(`ª\u0006v\u008d\u0019".getBytes("ISO-8859-1"));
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
               case 0 -> 12;
               case 1 -> 24;
               case 2 -> 8;
               case 3 -> 4;
               case 4 -> 5;
               case 5 -> 10;
               case 6 -> 20;
               case 7 -> 15;
               case 8 -> 34;
               case 9 -> 33;
               case 10 -> 61;
               case 11 -> 29;
               case 12 -> 44;
               case 13 -> 58;
               case 14 -> 50;
               case 15 -> 31;
               case 16 -> 21;
               case 17 -> 43;
               case 18 -> 45;
               case 19 -> 32;
               case 20 -> 2;
               case 21 -> 51;
               case 22 -> 27;
               case 23 -> 7;
               case 24 -> 48;
               case 25 -> 25;
               case 26 -> 22;
               case 27 -> 6;
               case 28 -> 11;
               case 29 -> 60;
               case 30 -> 54;
               case 31 -> 14;
               case 32 -> 37;
               case 33 -> 59;
               case 34 -> 46;
               case 35 -> 35;
               case 36 -> 49;
               case 37 -> 62;
               case 38 -> 52;
               case 39 -> 63;
               case 40 -> 23;
               case 41 -> 40;
               case 42 -> 17;
               case 43 -> 1;
               case 44 -> 47;
               case 45 -> 39;
               case 46 -> 0;
               case 47 -> 57;
               case 48 -> 42;
               case 49 -> 18;
               case 50 -> 41;
               case 51 -> 26;
               case 52 -> 53;
               case 53 -> 56;
               case 54 -> 36;
               case 55 -> 55;
               case 56 -> 28;
               case 57 -> 19;
               case 58 -> 3;
               case 59 -> 38;
               case 60 -> 16;
               case 61 -> 13;
               case 62 -> 9;
               default -> 30;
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
      h[0] = "Vg5Q\u0013mJ}7\r\tyZ~|\u001c\u000ej\\;!\u001a\u0015lP{5Q#wVy7\u001e\u000fK\\a&\u0016\u000f\u007f\u001d$";
      h[1] = "ojMLAEojZ\u0010MJu!Z\u000eM_rP\bW\u001d";
      h[2] = "F\u0005\u007fYlbZ\u001f}\u0005vvJ\u001c6\u0014qeLYk\u0012jc@\u0019\u007fYMr]\u0003q\u0019y";
      h[3] = ")E \u0016_J\"J1Y>D)A5\u0003";
      h[4] = void.class;
      i[4] = "java/lang/Void";
      h[5] = "p\u0014<I/yl\u000e>\u00155m|\ru\u00042~zH(\u0002)xv\b<I\u000eik\u00122\t:(L\u0003/\u00134bx%4\n0mq\u0002";
      h[6] = "\f\u0017z+Oh\u0010\rxwU|\u0000\u000e3fRo\u0006Kn`Ii\n\u000bz+\u007fr\f\txdSN\u0006\u0011ilSz";
      h[7] = " -\u001d99~+\"\fvDf8%\u0005?";
      h[8] = "+C4\t3@5K.FRE5K-\u0006|Y";
      h[9] = "`Sl\u0011\u007fFk\\}^\u0013Ee^\u007f\u0011?";
      h[10] = boolean.class;
      i[10] = "java/lang/Boolean";
      h[11] = "F/c\u0016:\u0013Z5aJ \u0007J6*[$\u000fL3p\u0016)\u0016@sqL!\nZskZ\"\u0003J)w\u0016\u0018\nH$aJ\u0005\u0003Z.e_-";
      h[12] = "T\"#\u0010\u000e_!\u0002(\u001f\u001f\u0010@\f#\u0014\u001bJ4";
      h[13] = "X:\n(t^\u0006)\u0013+\u0006\u0000djC0=\\U:\u0002lma";
      h[14] = "Ex\u0019]+vAx\u0017PU\u007f\u001c`CZ<s%nCJ8\u0015D<G\fh$\u0014}\u001b\\U";
      h[15] = "J}Qw=;J:\u0001\u0015d\u0001\u0012}\u001anpqH!Z\u007f\r8\u00149\u001ah}bHy\u000b\u0015";
      h[16] = "B>\u0016+\t\u001cEt\u001e$c\u0002\u0015x'2\u0007\u0004\u0015\u0004C4\f\u0003\u0006z\u001b2\f\bx?G!\u0013\u0018Ej\u000bk\u0000y";
      h[17] = "8\u0019\u0011\u0019^\\~W\u0003\u001f,Un\u0014\u0007\u0003JA\u0003RA\r\\DfU\u000b\u0005S";
      h[18] = "[\u0000wL/\u0004\u0005\u0013nO]T\n\u0013IU&C\u0003\u0006tj4_\u001a\u0002\u0005\t?\n\u0003\u0011tE \u0001Wo";
      h[19] = "\u0005VW:4_VU\fd\nYBbUzg>\u0002@^{t@ZF^p\n\u0004W@K\u007ft\\Q@@\u0001";
      h[20] = "|\u0017]V\u000fE{]UYeO+QlO\u0001]+-\bI\nZ8SPO\nQF";
      h[21] = "<z\"@)F8z,MW[kaaG\u0010K\u0002:'Jl\u00183jf\u0016<%<z\"@)F8z,MW";
      h[22] = "\u0000\bm|5\u007f\u0007Bes_uWNDe:w:\u000f`=;dKC\u007f6o\u001a";
      h[23] = "t>>sZE8!5'$Z.&j~X4t>>sZE8!5'$\u0004+2i+FYu=7\u0017\u0019Vx8qfUIsl\u000f";
      h[24] = "*?N>!\u0013\"b\u0004.^[\u001a?Wn:\tksHenw'`\u0004; \u0006k\u007f\u000fo^";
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
               var12 = j(249572199024322L, 0L);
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
               var23 = j(249572199024322L, 0L);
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
               var23 = j(249572199024322L, 0L);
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
         if (var8 != 195 && var8 != 'J' && var8 != 240 && var8 != 235) {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 200) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 't') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 195) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'J') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 240) {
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
         throw new RuntimeException("org/rusherhack/core/setting/BooleanSetting$1" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
