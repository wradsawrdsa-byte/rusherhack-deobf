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

public final class EnumSetting$1 extends Setting$SettingCommand<EnumSetting<T>> {
   private static final long a = C_D10D50.a(940240471058166238L, 2611154163504846960L, MethodHandles.lookup().lookupClass()).a(85712231305899L);
   private static final String c;
   private static final Object[] h = new Object[26];
   private static final String[] i = new String[26];

   public EnumSetting$1(EnumSetting var1, AbstractCommand var2, EnumSetting var3) {
      super(var2, var3);
   }

   @CommandExecutor
   @CommandExecutor$Argument({"value"})
   private String Ԍ(Optional<Setting$ValueHolder> param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/core/setting/EnumSetting$1.a J
      // 03: ldc2_w 1978095581874
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -403379434416715610
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/core/setting/BooleanSetting.ʴ ()Z
      // 11: istore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: iload 4
      // 19: ifne 75
      // 1c: aload 0
      // 1d: ldc2_w -403122176092727953
      // 20: lload 2
      // 21: pop2
      // 22: pop2
      // 23: invokevirtual java/util/Optional.isPresent ()Z
      // 26: ifeq 7a
      // 29: goto 39
      // 2c: ldc2_w -404140972638745683
      // 2f: lload 2
      // 30: pop2
      // 31: pop2
      // 32: checkcast net/minecraft/class_151
      // 35: invokestatic org/rusherhack/core/setting/EnumSetting$1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 38: athrow
      // 39: aload 1
      // 3a: ldc2_w -403435835752807222
      // 3d: lload 2
      // 3e: pop2
      // 3f: pop2
      // 40: getfield org/rusherhack/core/setting/Setting$SettingCommand.setting Lorg/rusherhack/core/setting/Setting;
      // 43: checkcast org/rusherhack/core/setting/EnumSetting
      // 46: aload 0
      // 47: ldc2_w -403531682359321740
      // 4a: lload 2
      // 4b: pop2
      // 4c: pop2
      // 4d: invokevirtual java/util/Optional.get ()Ljava/lang/Object;
      // 50: checkcast org/rusherhack/core/setting/Setting$ValueHolder
      // 53: ldc2_w -404849135947859799
      // 56: lload 2
      // 57: pop2
      // 58: pop2
      // 59: invokevirtual org/rusherhack/core/setting/Setting$ValueHolder.value ()Ljava/lang/Object;
      // 5c: ldc2_w -403594065863168711
      // 5f: lload 2
      // 60: pop2
      // 61: pop2
      // 62: invokevirtual org/rusherhack/core/setting/Setting.setValueObj (Ljava/lang/Object;)V
      // 65: goto 75
      // 68: ldc2_w -404140972638745683
      // 6b: lload 2
      // 6c: pop2
      // 6d: pop2
      // 6e: checkcast net/minecraft/class_151
      // 71: invokestatic org/rusherhack/core/setting/EnumSetting$1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 74: athrow
      // 75: iload 4
      // 77: ifeq a0
      // 7a: aload 1
      // 7b: ldc2_w -403435835752807222
      // 7e: lload 2
      // 7f: pop2
      // 80: pop2
      // 81: getfield org/rusherhack/core/setting/Setting$SettingCommand.setting Lorg/rusherhack/core/setting/Setting;
      // 84: checkcast org/rusherhack/core/setting/EnumSetting
      // 87: ldc2_w -404815265611017392
      // 8a: lload 2
      // 8b: pop2
      // 8c: pop2
      // 8d: invokevirtual org/rusherhack/core/setting/EnumSetting.increment ()V
      // 90: goto a0
      // 93: ldc2_w -404140972638745683
      // 96: lload 2
      // 97: pop2
      // 98: pop2
      // 99: checkcast net/minecraft/class_151
      // 9c: invokestatic org/rusherhack/core/setting/EnumSetting$1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 9f: athrow
      // a0: getstatic org/rusherhack/core/setting/EnumSetting$1.c Ljava/lang/String;
      // a3: ldc2_w -404070782418470057
      // a6: lload 2
      // a7: pop2
      // a8: pop2
      // a9: checkcast java/lang/String
      // ac: invokestatic org/rusherhack/client/api/feature/command/arg/EnchantReference.$ (Ljava/lang/String;)Ljava/lang/String;
      // af: bipush 2
      // b0: bipush 1
      // b1: dup
      // b2: pop2
      // b3: anewarray 99
      // b6: bipush 1
      // b7: dup
      // b8: pop2
      // b9: dup
      // ba: bipush 5
      // bb: bipush 3
      // bc: ishr
      // bd: bipush 1
      // be: dup
      // bf: pop2
      // c0: aload 1
      // c1: ldc2_w -403435835752807222
      // c4: lload 2
      // c5: pop2
      // c6: pop2
      // c7: getfield org/rusherhack/core/setting/Setting$SettingCommand.setting Lorg/rusherhack/core/setting/Setting;
      // ca: checkcast org/rusherhack/core/setting/EnumSetting
      // cd: ldc2_w -403216447657393113
      // d0: lload 2
      // d1: pop2
      // d2: pop2
      // d3: invokevirtual org/rusherhack/core/setting/Setting.getName ()Ljava/lang/String;
      // d6: aastore
      // d7: dup
      // d8: bipush 3
      // d9: bipush 5
      // da: iand
      // db: dup
      // dc: dup
      // dd: pop2
      // de: aload 1
      // df: ldc2_w -403435835752807222
      // e2: lload 2
      // e3: pop2
      // e4: pop2
      // e5: getfield org/rusherhack/core/setting/Setting$SettingCommand.setting Lorg/rusherhack/core/setting/Setting;
      // e8: checkcast org/rusherhack/core/setting/EnumSetting
      // eb: ldc2_w -403309950038209283
      // ee: lload 2
      // ef: pop2
      // f0: pop2
      // f1: invokevirtual org/rusherhack/core/setting/EnumSetting.getDisplayValue ()Ljava/lang/String;
      // f4: aastore
      // f5: ldc2_w -403182295567488212
      // f8: lload 2
      // f9: invokedynamic õ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/core/setting/EnumSetting$1.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // fe: areturn
   }

   static {
      c();
      long var0 = a ^ 126769469735691L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal(";5]ôVh)!õ\u009cý}ç\u0000@À".getBytes("ISO-8859-1"));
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
               case 0 -> 8;
               case 1 -> 62;
               case 2 -> 59;
               case 3 -> 48;
               case 4 -> 61;
               case 5 -> 33;
               case 6 -> 27;
               case 7 -> 13;
               case 8 -> 41;
               case 9 -> 20;
               case 10 -> 7;
               case 11 -> 53;
               case 12 -> 56;
               case 13 -> 21;
               case 14 -> 31;
               case 15 -> 5;
               case 16 -> 25;
               case 17 -> 11;
               case 18 -> 3;
               case 19 -> 60;
               case 20 -> 49;
               case 21 -> 46;
               case 22 -> 6;
               case 23 -> 23;
               case 24 -> 24;
               case 25 -> 39;
               case 26 -> 22;
               case 27 -> 40;
               case 28 -> 12;
               case 29 -> 37;
               case 30 -> 32;
               case 31 -> 43;
               case 32 -> 4;
               case 33 -> 51;
               case 34 -> 0;
               case 35 -> 44;
               case 36 -> 18;
               case 37 -> 54;
               case 38 -> 57;
               case 39 -> 34;
               case 40 -> 35;
               case 41 -> 16;
               case 42 -> 38;
               case 43 -> 14;
               case 44 -> 10;
               case 45 -> 26;
               case 46 -> 2;
               case 47 -> 52;
               case 48 -> 19;
               case 49 -> 55;
               case 50 -> 58;
               case 51 -> 17;
               case 52 -> 30;
               case 53 -> 42;
               case 54 -> 28;
               case 55 -> 45;
               case 56 -> 29;
               case 57 -> 1;
               case 58 -> 9;
               case 59 -> 47;
               case 60 -> 15;
               case 61 -> 36;
               case 62 -> 50;
               default -> 63;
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
      h[0] = "8\u0019\u0015XHy$\u0003\u0017\u0004Rm4\u0000\\\u0015U~2E\u0001\u0013Nx>\u0005\u0015X\u007fb\"\u0006!\u0013Nx>\u0005\u0015";
      h[1] = void.class;
      i[1] = "java/lang/Void";
      h[2] = "e rr2Ry:p.(Fi9;?/Uo|f94Sc<rr\u0013B~&|2'";
      h[3] = "\u0010&\u0003#K\r\u001b)\u0012l*\u0003\u0010\"\u00166";
      h[4] = "R\u001bJB?\u001cN\u0001H\u001e%\b^\u0002\u0003\u000f\"\u001bXG^\t9\u001dT\u0007JB\u001e\fI\u001dD\u0002*Mn\fY\u0018$\u0007Z*B\u0001 \bS\r";
      h[5] = "52\\5@5>=Mz=--:D3";
      h[6] = "':&C\r[92<\fl^92?LBB";
      h[7] = boolean.class;
      i[7] = "java/lang/Boolean";
      h[8] = "\u0001XF\b\u0007J\u001dBDT\u001d^\rA\u000fE\u001aM\u000b\u0004RC\u0001K\u0007DF\b&Z\u001a^HH\u0012\u001b8KMS\u0010w\u0001FEC\u0007";
      h[9] = "b\u0016D\u007f\u000eo~\fF#\u0014{n\u000f\r2\u0013hhJP4\bnd\nD\u007f>ub\bF0\u0012Ih\u0010W8\u0012}";
      h[10] = "\u0016$]\u0013~=c\u0004V\u001cor\u0002\n]\u0017k(v";
      h[11] = "ctU\f>$\u007fnWP$0om\u001cA##i(AG8%ehU\f\t?ykaG8%ehU\u0006}";
      h[12] = "\u0012|Y$?/\u0012|Nx3 \b7Nf35\u000fF\u001c?c";
      h[13] = "\f,\u0005k9\u0011\u00106\u00077#\u0005\u00005L&'\r\u00060\u0016k*\u0014\np\u0004 *\u0010\u0016,\u0007k(\u000b\u000e3\u0003+/J\u0002,\u0005k\u000e\n\u00006\u0003+?6\u00068\u00077.\n\u0000;";
      h[14] = "y\u0006_\fr9z\u001fV\u0018\r=-\u001bH\u000e\ry \u0019P\u00197;|F^c";
      h[15] = "`r~ <Di-/\\ G:9\"9,G-C=3>D+!*,,!";
      h[16] = "$|0\u0014O\"```L. pgTFJ&p\\`M.ay}oU\u0014#%\"a/\\4b~pMK+p\u001b";
      h[17] = "azxY\u0010\u000e9$/C*\u001108\u001e\u0004N\u00188>$F\u0012G6D";
      h[18] = "My\u001b\f[!\u0010t\u000b\u0007ce\u001bo\u0018\u0016\u0005qv*\u0003MX\u007f\u000fn\u001f\u001d\u0000";
      h[19] = "#2q!cJan5p\\ʇ\u001dn*.9Uf?(r`;";
      h[20] = "\u0001<1)\u0010z\bc`U\u0002rLAa.\u0015{Y|^<\tb]\r;1\u0014#\u000fh0:U{0";
      h[21] = "\u0018L~+\u001fN\\P.s~XLW\u0002y\u001bZ!\u0010 iB\bD\u001b+(\u001a7";
      h[22] = "*\u0017\u0016\u001fYw!\u001cWGf|v\t\nJ\u001a\u0012*\u0017\u0016\u001fYw!\u001cWGf-z\u0016WJ\u001c*a\u001c\u0014#]vhOPFV})\u0017o";
      h[23] = "whY\u0014\b\u0011/6\u000e\u000e2\u00000\u000eE\u001eI\f-*?NRP.8D\u001fP\fwV";
      h[24] = "\u0011@\u0011PuF]\u0016X\u0000JO!LE\u0000.OPMD\ru&\u0011\u0019K\u000f#W\u0010\u0018FTJ";
      h[25] = "\u0018+\u001c8fmV(H.\\#)}H0`0LvCq8\u000f\u0012\"Uucj\u0019)\u0014-\\";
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
               var12 = j(264215123491440L, 0L);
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
               var23 = j(264215123491440L, 0L);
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
               var23 = j(264215123491440L, 0L);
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
         if (var8 != 'E' && var8 != 201 && var8 != 170 && var8 != 'u') {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'o') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 245) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'E') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 201) {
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
         throw new RuntimeException("org/rusherhack/core/setting/EnumSetting$1" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
