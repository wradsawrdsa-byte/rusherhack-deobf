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
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class C_FFB7DA extends Command {
   private final boolean ȟ;
   private static Setting[] Ǘ;
   private static final long b = C_D10D50.a(4619038800442351595L, 2272100193007955015L, MethodHandles.lookup().lookupClass()).a(126419581801393L);
   private static final String[] c;
   private static final String[] d;
   private static final Map g = new HashMap(13);
   private static final Object[] h = new Object[22];
   private static final String[] i = new String[22];

   public C_FFB7DA() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_FFB7DA.b J
      // 03: ldc2_w 18559768661958
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 1639970767447459891
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_FFB7DA.Փ ()[Lorg/rusherhack/core/setting/Setting;
      // 11: bipush 2
      // 12: bipush 3
      // 13: ixor
      // 14: aload 0
      // 15: dup_x1
      // 16: dup_x2
      // 17: sipush 22369
      // 1a: ldc2_w 1672906708187315143
      // 1d: lload 1
      // 1e: lxor
      // 1f: pop2
      // 20: pop
      // 21: ldc "test"
      // 23: sipush 15121
      // 26: ldc2_w 7183542570691401652
      // 29: lload 1
      // 2a: lxor
      // 2b: pop2
      // 2c: pop
      // 2d: ldc "Testing command"
      // 2f: invokestatic org/rusherhack/client/impl/render/C_1F2043.ӭ (Ljava/lang/String;)Ljava/lang/String;
      // 32: invokespecial org/rusherhack/client/api/feature/command/Command.<init> (Ljava/lang/String;Ljava/lang/String;)V
      // 35: bipush 1
      // 36: dup
      // 37: pop2
      // 38: putfield org/rusherhack/client/impl/C_FFB7DA.ȟ Z
      // 3b: new org/rusherhack/client/impl/C_1F11C0
      // 3e: aload 0
      // 3f: dup
      // 40: pop2
      // 41: dup
      // 42: aload 0
      // 43: sipush 20322
      // 46: ldc2_w 4281272393972540357
      // 49: lload 1
      // 4a: lxor
      // 4b: pop2
      // 4c: pop
      // 4d: ldc "L0M-L"
      // 4f: ldc2_w 1640742323781300339
      // 52: lload 1
      // 53: pop2
      // 54: pop2
      // 55: checkcast java/lang/String
      // 58: invokestatic org/rusherhack/core/utils/Pair.$ (Ljava/lang/String;)Ljava/lang/String;
      // 5b: sipush 28504
      // 5e: ldc2_w 7830074006540502012
      // 61: lload 1
      // 62: lxor
      // 63: pop2
      // 64: pop
      // 65: ldc "<enc:63cb06df>"
      // 67: ldc2_w 1639925281216381507
      // 6a: lload 1
      // 6b: pop2
      // 6c: pop2
      // 6d: checkcast java/lang/String
      // 70: invokestatic org/rusherhack/client/impl/render/C_1F2043.ӭ (Ljava/lang/String;)Ljava/lang/String;
      // 73: invokespecial org/rusherhack/client/impl/C_1F11C0.<init> (Lorg/rusherhack/client/impl/C_FFB7DA;Ljava/lang/String;Ljava/lang/String;)V
      // 76: ldc2_w 1640067606415241915
      // 79: lload 1
      // 7a: pop2
      // 7b: pop2
      // 7c: checkcast org/rusherhack/core/command/AbstractCommand
      // 7f: invokevirtual org/rusherhack/core/command/AbstractCommand.registerSubCommand (Lorg/rusherhack/core/command/AbstractCommand;)V
      // 82: astore 3
      // 83: aload 3
      // 84: ifnonnull be
      // 87: ldc2_w 1640946231104131914
      // 8a: lload 1
      // 8b: pop2
      // 8c: pop2
      // 8d: invokestatic org/rusherhack/core/setting/Setting.ԉ ()Z
      // 90: ifeq b4
      // 93: goto a3
      // 96: ldc2_w 1640100079907303527
      // 99: lload 1
      // 9a: pop2
      // 9b: pop2
      // 9c: checkcast net/minecraft/class_151
      // 9f: invokestatic org/rusherhack/client/impl/C_FFB7DA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // a2: athrow
      // a3: bipush 0
      // a4: goto b5
      // a7: ldc2_w 1640100079907303527
      // aa: lload 1
      // ab: pop2
      // ac: pop2
      // ad: checkcast net/minecraft/class_151
      // b0: invokestatic org/rusherhack/client/impl/C_FFB7DA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // b3: athrow
      // b4: bipush 1
      // b5: ldc2_w 1640279930510070271
      // b8: lload 1
      // b9: pop2
      // ba: pop2
      // bb: invokestatic org/rusherhack/core/setting/Setting.Ǭ (Z)V
      // be: return
   }

   @CommandExecutor
   @CommandExecutor$Argument({"enum"})
   private String ɹ(Enum_5B0BDB var1) {
      long var2 = b ^ 52639224722447L;
      long var10001 = 7857845825984294906L;
      String var10000 = var1.name();
      short var4 = 27632;
      long var10002 = 8471556397071776921L ^ var2;
      return "Tested " + var10000;
   }

   public static void ɧ(Setting[] var0) {
      Ǘ = var0;
   }

   public static Setting[] Փ() {
      return Ǘ;
   }

   static {
      long var9 = b ^ 34156645573003L;
      d();
      Setting[] var10000 = new Setting[5];
      b<"ß">(var10000, -536490174473051875L, var9);
      Cipher var0;
      Cipher var13 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var9 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)((int)(var9 << var1 * 8 >>> 56));
      }

      var13.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[5];
      int var5 = 0;
      String var4 = "'U\u0097Q\u0005£\u0002ãk\u0080´Y[\"Ýwò¹§º\u0003\u0081P3nÉÇß®`¹R V~ä¾\u0091ÊÉÃìÑÖ²Hy×³ý2ms\u009aV±Zp×ô\u009fm ]R\u00100\u009b\u009f\u0090,½ÚcïÐú´]\u0091;Ì";
      int var6 = "'U\u0097Q\u0005£\u0002ãk\u0080´Y[\"Ýwò¹§º\u0003\u0081P3nÉÇß®`¹R V~ä¾\u0091ÊÉÃìÑÖ²Hy×³ý2ms\u009aV±Zp×ô\u009fm ]R\u00100\u009b\u009f\u0090,½ÚcïÐú´]\u0091;Ì"
         .length();
      char var3 = ' ';
      int var12 = -1;

      label27:
      while (true) {
         String var14 = var4.substring(++var12, var12 + var3);
         byte var10001 = -1;

         while (true) {
            byte[] var8 = var0.doFinal(var14.getBytes("ISO-8859-1"));
            String var20 = b(var8).intern();
            switch (var10001) {
               case 0:
                  var7[var5++] = var20;
                  if ((var12 += var3) >= var6) {
                     c = var7;
                     d = new String[5];
                     return;
                  }

                  var3 = var4.charAt(var12);
                  break;
               default:
                  var7[var5++] = var20;
                  if ((var12 += var3) < var6) {
                     var3 = var4.charAt(var12);
                     continue label27;
                  }

                  var4 = "\"ÔÆè)Íe¬£\u009e\u0095R\u008a·0g\u00106â^\u0094Ëå\u001b¯Å\u0086Þù\u0001 \r\u0000";
                  var6 = "\"ÔÆè)Íe¬£\u009e\u0095R\u008a·0g\u00106â^\u0094Ëå\u001b¯Å\u0086Þù\u0001 \r\u0000".length();
                  var3 = 16;
                  var12 = -1;
            }

            var14 = var4.substring(++var12, var12 + var3);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 14946;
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
            throw new RuntimeException("org/rusherhack/client/impl/C_FFB7DA", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/C_FFB7DA" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 10;
               case 1 -> 1;
               case 2 -> 38;
               case 3 -> 30;
               case 4 -> 61;
               case 5 -> 26;
               case 6 -> 36;
               case 7 -> 51;
               case 8 -> 24;
               case 9 -> 25;
               case 10 -> 6;
               case 11 -> 0;
               case 12 -> 40;
               case 13 -> 14;
               case 14 -> 23;
               case 15 -> 45;
               case 16 -> 41;
               case 17 -> 46;
               case 18 -> 63;
               case 19 -> 54;
               case 20 -> 5;
               case 21 -> 62;
               case 22 -> 8;
               case 23 -> 44;
               case 24 -> 58;
               case 25 -> 43;
               case 26 -> 21;
               case 27 -> 27;
               case 28 -> 9;
               case 29 -> 48;
               case 30 -> 34;
               case 31 -> 49;
               case 32 -> 47;
               case 33 -> 22;
               case 34 -> 3;
               case 35 -> 17;
               case 36 -> 18;
               case 37 -> 19;
               case 38 -> 15;
               case 39 -> 4;
               case 40 -> 33;
               case 41 -> 32;
               case 42 -> 16;
               case 43 -> 39;
               case 44 -> 57;
               case 45 -> 28;
               case 46 -> 56;
               case 47 -> 2;
               case 48 -> 35;
               case 49 -> 11;
               case 50 -> 50;
               case 51 -> 12;
               case 52 -> 20;
               case 53 -> 7;
               case 54 -> 55;
               case 55 -> 31;
               case 56 -> 59;
               case 57 -> 37;
               case 58 -> 53;
               case 59 -> 60;
               case 60 -> 42;
               case 61 -> 29;
               case 62 -> 13;
               default -> 52;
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
      h[0] = "\u000e/\u0004g)-\u00125\u0006;39\u00026M*71\u00043\u0017g25\u00111Mą";
      h[1] = "\u0018\u000f}?\";\u0013\u0000lp_#\u0000\u0007e9";
      h[2] = "P.\u001a\u0005o\u000fL4\u0018Yu\u001b\\7SHq\u0013Z2\t\u0005t\u0017O0SƢ";
      h[3] = "\u0003^gTA\u001f*g{NCC0skM\bR7`m\bUT,faHA\u001f\u000bw|RO_?)";
      h[4] = void.class;
      i[4] = "java/lang/Void";
      h[5] = "l\u0003FF\u001b`p\u0019D\u001a\u0001t`\u001a\u000f\u000b\u0006gf_T\u001c\u0000yp_q\t\u0000g";
      h[6] = "\u0017G\u001a\u0018\rs\u000b]\u0018D\u0017g\u001b^SU\u0010t\u001d\u001b\u000eS\u000br\u0011[\u001a\u0018,c\fA\u0014X\u0018";
      h[7] = boolean.class;
      i[7] = "java/lang/Boolean";
      h[8] = "`\u00003 Q\fI9/:SPS-?9\u0018AT>9|EGO85<Q\fh)(&_L\\w";
      h[9] = ">\u0016n'&\u000e\"\fl{<\u001a2\u000f'j8\u00124\n}'=\u0016!\b'{1\u00155\u0001{'ō";
      h[10] = "G7\u000e%O-G7\u0019yC\"]|\u0019gC7Z\rK>\u0013";
      h[11] = "B\u0006\u0015\u00186k^\u001c\u0017D,\u007fN\u001f\\U+lHZ\u0011Y)sL\u001a\u0016\u0018\u0005|^\u0000\u0000W'jn\u001b\u001f[%pI";
      h[12] = "i,wp\u0001<b#f?`2i(be";
      h[13] = "7(\u0017$kOj\u007f\u0015$\u0007S\u000b-U+y\u0005;p\f:v\u007f2/\u0004?}Oov\u00150\u0007";
      h[14] = "VdurJ\u001f\u0006mj*rղj>8|\u0010\b\u0012qg,Ls";
      h[15] = "\u0005k\fd\u001eXXn\u001a\\\u001f\u0000Z|beB\u0003AkR8\u001b\u0012N\u0011";
      h[16] = "E#=\u001ar>\u0005d>A\u0011Ԃ|c1I{9\u0011n(CjY";
      h[17] = "\u007fC\b7\u007f\u0005\"\u0018\u001d6\u0006҇A\u0019C2x\u0018qD\u001a#wbx\u001b\u0012&|R%B\u0003)\u0006";
      h[18] = "\u0005_D`W\u007fE\u0018G;4q<\u001d@2\u000bdYK[2\f\u0018\u0003IGaH}URGf4";
      h[19] = "THLjn8\u0005\u0007\u0010x\u0016!\t\u0019\u0010|j6\u001e-\fm]<\u0001\u0013\u0018az[THLjn8\u0005\u0007\u0010x\u0016`\rK\u001a{sf\u0002\u000e\u000e\u0007";
      h[20] = "?\u0007S'Vuo\u000eL\u007fnǽ\u0003]\u001e)\fb{\u0012AyP\u00198\t\u001cr\u0012|>\u0006Yfn";
      h[21] = "*:`\u0014\u0016\u000fj}cOuȇ\u0013zlG\u001f\b~wuM\u000eh(.2A\t\r.!wUu";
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
               var12 = n(844894984133850L, 0L);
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
               var23 = n(844894984133850L, 0L);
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
               var23 = n(844894984133850L, 0L);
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
         if (var8 != 'A' && var8 != 'l' && var8 != 220 && var8 != 224) {
            var11 = p(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'f') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 223) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'A') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'l') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 220) {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_FFB7DA" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
