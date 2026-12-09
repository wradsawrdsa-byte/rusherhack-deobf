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
import java.util.Optional;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.local.LocalAccess;

public final class C_4B4109 extends Command {
   private static final long b = C_D10D50.a(2167058253230708245L, 920761884615558412L, MethodHandles.lookup().lookupClass()).a(38223532205026L);
   private static final String[] c;
   private static final String[] d;
   private static final Map g = new HashMap(13);
   private static final Object[] h = new Object[18];
   private static final String[] i = new String[18];

   public C_4B4109() {
      long var1 = b ^ 62045225551268L;
      short var10001 = 3230;
      long var10002 = 1584701369508172237L ^ var1;
      String var3 = C_7B66BF.Ӿ("7%\"1./");
      short var4 = 5865;
      long var10003 = 8168215625896823739L ^ var1;
      super(var3, "Change the chat command prefix");
   }

   @CommandExecutor
   @CommandExecutor$Argument({"prefix"})
   private String ʂ(Optional<String> param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_4B4109.b J
      // 03: ldc2_w 132837025628878
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 8807246731708445626
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_BA455E.ɖ ()Ljava/lang/String;
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 0
      // 18: aload 4
      // 1a: ifnull 7e
      // 1d: ldc2_w 8807084734813554606
      // 20: lload 2
      // 21: pop2
      // 22: pop2
      // 23: invokevirtual java/util/Optional.isEmpty ()Z
      // 26: ifeq 74
      // 29: goto 39
      // 2c: ldc2_w 8808574360254778844
      // 2f: lload 2
      // 30: pop2
      // 31: pop2
      // 32: checkcast net/minecraft/class_151
      // 35: invokestatic org/rusherhack/client/impl/C_4B4109.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 38: athrow
      // 39: ldc2_w 8808547667036143034
      // 3c: lload 2
      // 3d: pop2
      // 3e: pop2
      // 3f: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 42: ldc2_w 8807283458256113168
      // 45: lload 2
      // 46: pop2
      // 47: pop2
      // 48: invokevirtual org/rusherhack/client/C_D4316F.ü ()Lorg/rusherhack/client/impl/C_6C712C;
      // 4b: ldc2_w 8806961216597204769
      // 4e: lload 2
      // 4f: pop2
      // 50: pop2
      // 51: invokevirtual org/rusherhack/client/impl/C_6C712C.getPrefix ()Ljava/lang/String;
      // 54: sipush 16632
      // 57: ldc2_w 8853774086715972290
      // 5a: lload 2
      // 5b: lxor
      // 5c: pop2
      // 5d: pop
      // 5e: ldc "Current command prefix is "
      // 60: swap
      // 61: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 66: areturn
      // 67: ldc2_w 8808574360254778844
      // 6a: lload 2
      // 6b: pop2
      // 6c: pop2
      // 6d: checkcast net/minecraft/class_151
      // 70: invokestatic org/rusherhack/client/impl/C_4B4109.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 73: athrow
      // 74: aload 0
      // 75: ldc2_w 8807017029273648140
      // 78: lload 2
      // 79: pop2
      // 7a: pop2
      // 7b: invokevirtual java/util/Optional.get ()Ljava/lang/Object;
      // 7e: checkcast java/lang/String
      // 81: astore 0
      // 82: ldc2_w 8808547667036143034
      // 85: lload 2
      // 86: pop2
      // 87: pop2
      // 88: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 8b: ldc2_w 8807283458256113168
      // 8e: lload 2
      // 8f: pop2
      // 90: pop2
      // 91: invokevirtual org/rusherhack/client/C_D4316F.ü ()Lorg/rusherhack/client/impl/C_6C712C;
      // 94: aload 0
      // 95: ldc2_w 8807145517202393337
      // 98: lload 2
      // 99: pop2
      // 9a: pop2
      // 9b: checkcast java/lang/String
      // 9e: invokevirtual org/rusherhack/client/impl/C_6C712C.ɽ (Ljava/lang/String;)V
      // a1: aload 0
      // a2: sipush 11695
      // a5: ldc2_w 9027410147172317076
      // a8: lload 2
      // a9: lxor
      // aa: pop2
      // ab: pop
      // ac: ldc "Set command prefix to "
      // ae: swap
      // af: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // b4: areturn
   }

   static {
      d();
      long var0 = b ^ 64418136649946L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[4];
      int var7 = 0;
      String var6 = "\u0006ÿeM¢\u0088û\u0017I¦\u0092êEO+6æJõa\u008c\touÔhHÒþÑ³LÔD\u008e·\u009c\u0010>\t$Å\u000bË\u0094\u008c¿IhîÍ\u001a\u0083¾dD\u0005ÔðÞB\u008a·2\u0010F`\u0098e×j¦&O7]üÐÅ[÷";
      int var8 = "\u0006ÿeM¢\u0088û\u0017I¦\u0092êEO+6æJõa\u008c\touÔhHÒþÑ³LÔD\u008e·\u009c\u0010>\t$Å\u000bË\u0094\u008c¿IhîÍ\u001a\u0083¾dD\u0005ÔðÞB\u008a·2\u0010F`\u0098e×j¦&O7]üÐÅ[÷"
         .length();
      char var5 = '@';
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var6.substring(++var12, var12 + var5);
         byte var10001 = -1;

         while (true) {
            byte[] var10 = var2.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = b(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var19;
                  if ((var12 += var5) >= var8) {
                     c = var9;
                     d = new String[4];
                     return;
                  }

                  var5 = var6.charAt(var12);
                  break;
               default:
                  var9[var7++] = var19;
                  if ((var12 += var5) < var8) {
                     var5 = var6.charAt(var12);
                     continue label27;
                  }

                  var6 = "\u0016¼JüsÇk\u000e§\u000e)\u0097\u001aïF\u0099z,dÕµ&)Y\u008c\u0094ÍY¡\u007f<YØ\u0006f6\u0098Ln\fp\u001aMô\u001e4h\u0000\u0099\nÑ}X#@â(E\u0005\u000e_7ª\u008c°UûmÝ{,©#¬\u0098ñ²\u009aPè\u0084[}@KÊ\u008dC;ª¨<iqL<\u0095";
                  var8 = "\u0016¼JüsÇk\u000e§\u000e)\u0097\u001aïF\u0099z,dÕµ&)Y\u008c\u0094ÍY¡\u007f<YØ\u0006f6\u0098Ln\fp\u001aMô\u001e4h\u0000\u0099\nÑ}X#@â(E\u0005\u000e_7ª\u008c°UûmÝ{,©#¬\u0098ñ²\u009aPè\u0084[}@KÊ\u008dC;ª¨<iqL<\u0095"
                     .length();
                  var5 = '8';
                  var12 = -1;
            }

            var13 = var6.substring(++var12, var12 + var5);
            var10001 = 0;
         }
      }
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

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 8194;
      if (d[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])g.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/C_4B4109", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = c[var5].getBytes("ISO-8859-1");
         d[var5] = b(((Cipher)var4[0]).doFinal(var9));
      }

      return d[var5];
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
         throw new RuntimeException("org/rusherhack/client/impl/C_4B4109" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int m(long var0, long var2) {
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
               case 0 -> 46;
               case 1 -> 24;
               case 2 -> 34;
               case 3 -> 32;
               case 4 -> 62;
               case 5 -> 12;
               case 6 -> 26;
               case 7 -> 43;
               case 8 -> 33;
               case 9 -> 0;
               case 10 -> 5;
               case 11 -> 18;
               case 12 -> 2;
               case 13 -> 53;
               case 14 -> 60;
               case 15 -> 23;
               case 16 -> 55;
               case 17 -> 47;
               case 18 -> 29;
               case 19 -> 41;
               case 20 -> 51;
               case 21 -> 3;
               case 22 -> 8;
               case 23 -> 52;
               case 24 -> 30;
               case 25 -> 56;
               case 26 -> 15;
               case 27 -> 20;
               case 28 -> 19;
               case 29 -> 35;
               case 30 -> 40;
               case 31 -> 14;
               case 32 -> 63;
               case 33 -> 38;
               case 34 -> 37;
               case 35 -> 1;
               case 36 -> 22;
               case 37 -> 6;
               case 38 -> 59;
               case 39 -> 57;
               case 40 -> 49;
               case 41 -> 45;
               case 42 -> 4;
               case 43 -> 58;
               case 44 -> 50;
               case 45 -> 21;
               case 46 -> 54;
               case 47 -> 31;
               case 48 -> 48;
               case 49 -> 25;
               case 50 -> 9;
               case 51 -> 42;
               case 52 -> 17;
               case 53 -> 13;
               case 54 -> 16;
               case 55 -> 36;
               case 56 -> 7;
               case 57 -> 28;
               case 58 -> 61;
               case 59 -> 10;
               case 60 -> 39;
               case 61 -> 27;
               case 62 -> 44;
               default -> 11;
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

   private static void d() {
      h[0] = " ciLuz<yk\u0010on,z \u0001kf*\u007fzLnb?} Қ";
      h[1] = "\u001dNI@``\u0016AX\u000f\u001dx\u0005FQF";
      h[2] = "B? /4\u000b^%\"s.\u001fN&ib*\u0017H#3//\u0013]!i»";
      h[3] = "ls;Devpi9\u0018\u007fb`jr\t{jfo(Dш";
      h[4] = "Y>KAj\tE$I\u001dp\u001dU'\u0002\ft\u0015S\"XAq\u0011F \u0002ƺ";
      h[5] = "Wrn<DxWry`HwM9y~HbJH+'\u0018";
      h[6] = "\u0010\u0000&L!\u0012\u000e\b<\u0003@\u0017\u000e\b?Cn\u000b";
      h[7] = "P_\u0007r!e[P\u0016=@kP[\u0012g";
      h[8] = boolean.class;
      i[8] = "java/lang/Boolean";
      h[9] = void.class;
      i[9] = "java/lang/Void";
      h[10] = "i5!<r$o7`W#p|\b+:\"|pPh<!\"r,55&`\u0000";
      h[11] = "i8J~@%ie\u0016u{z8'tx\u0010qj'\u001b>Bjn[";
      h[12] = "\\~T]PD\\#\bVk\u0015\u001bP\u000f\u001e\u0017\u0005`#W\u0016\u0007\u001fX\"\u001b\t\u0010t";
      h[13] = "\u0011iOV\n+\u0017k\u000e=Ɂ\u0012AgR\u0002Fn\u001cnU@4,\u0017p\u0006LJc\u0000lQ=";
      h[14] = "&\u001a\u0006`;\u0005$\u0010@6\u0007Ȫ\u001fMRf8\u0006c\u0010[azt";
      h[15] = "-lU,fS'fB'WÝ\u0017k^6<\u0017.m\\wW";
      h[16] = "\u000ec\u0007Wc9\u0004i\u0010\\R\u038b47\u0007S8rN=\rD3";
      h[17] = "\u0005dTJNW@o\u0011\u000e3S>e\u0011\r\f\n[%\u0010\u0001O:\u0005'\u0016L\u0003_E&\u001a\u000f3";
   }

   private static Class n(long var0, long var2) {
      Class var5 = null;
      int var4 = m(var0, var2);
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = n(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = g(var12, var10, var11);
            if (var13 != null) {
               h[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = h(var14[var15], var10, var11);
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
               var12 = n(543315768855699L, 0L);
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = i[var4];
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
               h[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = n(543315768855699L, 0L);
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
               var23 = n(543315768855699L, 0L);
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
         if (var8 != 196 && var8 != 'N' && var8 != 'R' && var8 != 'B') {
            var11 = p(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 226) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 222) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 196) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'N') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'R') {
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

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_4B4109" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
