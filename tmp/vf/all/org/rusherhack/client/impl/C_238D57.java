package org.rusherhack.client.impl;

import com.google.gson.JsonElement;
import java.io.File;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Iterator;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_1792;
import org.rusherhack.local.LocalAccess;

public final class C_238D57 extends ʀ<C_F7B658> {
   private static final long c = C_D10D50.a(-4202252272910306053L, 8688159954465054929L, MethodHandles.lookup().lookupClass()).a(38499225044283L);
   private static final String n;
   private static final Object[] o = new Object[44];
   private static final String[] p = new String[44];

   public boolean ą(class_1792 var1) {
      long var2 = c ^ 19195818756456L;
      C_238D57 var5 = this;
      String[] var10000 = d<"É">(4611432097376191418L, var2);
      Iterator var7 = d<"J">(d<"J">(this, 4607347761746292411L, var2), 4611130140258892806L, var2);
      String[] var4 = var10000;

      while (d<"J">(var7, 4610956544181016092L, var2)) {
         var10000 = (String[])d<"J">(var7, 4607270775569950673L, var2);

         C_F7B658 var6;
         while (d<"Ó">(var6 = (C_F7B658)var10000, 4607684575587394947L, var2) == var1) {
            var10000 = d<"J">(var5, 4607347761746292411L, var2);
            if (var4 != null) {
               return d<"J">(var10000, var6, 4611080771178736255L, var2);
            }
         }
      }

      boolean var10002 = true;
      return false;
   }

   public boolean Ք(class_1792 var1) {
      long var2 = c ^ 5337562055550L;
      Iterator var5 = d<"J">(d<"J">(this, -727749364572953427L, var2), -727309618430953968L, var2);

      while (d<"J">(var5, -726349321684591606L, var2)) {
         if (d<"Ó">((C_F7B658)d<"J">(var5, -727817376415191609L, var2), -727369708434215019L, var2) == var1) {
            int var10002 = 3 >> 1;
            return (boolean)(3 >> 1);
         }
      }

      boolean var6 = true;
      return false;
   }

   public void ԅ(class_1792 var1) {
      long var2 = c ^ 82794737492454L;
      d<"J">(this, var1, -7530404663313155497L, var2);
      d<"J">(d<"J">(this, -7530356845927758283L, var2), new C_F7B658(var1), -7530159394071565103L, var2);
   }

   public C_F7B658 Ճ(JsonElement param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_238D57.c J
      // 03: ldc2_w 87086624073435
      // 06: lxor
      // 07: lstore 2
      // 08: aload 0
      // 09: aload 1
      // 0a: astore 0
      // 0b: astore 1
      // 0c: ldc2_w -8048980032253662199
      // 0f: lload 2
      // 10: invokedynamic É (JJ)[Ljava/lang/String; bsm=org/rusherhack/client/impl/C_238D57.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15: aload 0
      // 16: ldc2_w -8048787248067252036
      // 19: lload 2
      // 1a: invokedynamic J (Ljava/lang/Object;JJ)Lcom/google/gson/JsonObject; bsm=org/rusherhack/client/impl/C_238D57.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f: getstatic org/rusherhack/client/impl/C_238D57.n Ljava/lang/String;
      // 22: ldc2_w -8051466649987083882
      // 25: lload 2
      // 26: invokedynamic É (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_238D57.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: ldc2_w -8049016067937829812
      // 2e: lload 2
      // 2f: invokedynamic J (Ljava/lang/Object;Ljava/lang/Object;JJ)Lcom/google/gson/JsonElement; bsm=org/rusherhack/client/impl/C_238D57.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34: ldc2_w -8051979275971020792
      // 37: lload 2
      // 38: invokedynamic J (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_238D57.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: astore 0
      // 3e: astore 4
      // 40: ldc2_w -8048240647154569385
      // 43: lload 2
      // 44: invokedynamic T (JJ)Lnet/minecraft/class_7922; bsm=org/rusherhack/client/impl/C_238D57.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: aload 0
      // 4a: ldc2_w -8051618064931237828
      // 4d: lload 2
      // 4e: invokedynamic É (Ljava/lang/Object;JJ)Lnet/minecraft/class_2960; bsm=org/rusherhack/client/impl/C_238D57.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: ldc2_w -8051822158455994633
      // 56: lload 2
      // 57: invokedynamic J (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/Optional; bsm=org/rusherhack/client/impl/C_238D57.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c: astore 0
      // 5d: new org/rusherhack/client/impl/C_F7B658
      // 60: dup
      // 61: aload 0
      // 62: ldc2_w -8048711609183923648
      // 65: lload 2
      // 66: invokedynamic J (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_238D57.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b: checkcast net/minecraft/class_6880$class_6883
      // 6e: ldc2_w -8048902197888636035
      // 71: lload 2
      // 72: invokedynamic J (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_238D57.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77: checkcast net/minecraft/class_1792
      // 7a: invokespecial org/rusherhack/client/impl/C_F7B658.<init> (Lnet/minecraft/class_1792;)V
      // 7d: aload 4
      // 7f: ifnonnull b3
      // 82: ldc2_w -8051881363404618320
      // 85: lload 2
      // 86: invokedynamic É (JJ)Z bsm=org/rusherhack/client/impl/C_238D57.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8b: ifeq a9
      // 8e: goto 9b
      // 91: ldc2_w -8048583701704988355
      // 94: lload 2
      // 95: invokedynamic É (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_238D57.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9a: athrow
      // 9b: bipush 0
      // 9c: goto aa
      // 9f: ldc2_w -8048583701704988355
      // a2: lload 2
      // a3: invokedynamic É (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_238D57.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a8: athrow
      // a9: bipush 1
      // aa: ldc2_w -8048377710776803873
      // ad: lload 2
      // ae: invokedynamic É (ZJJ)V bsm=org/rusherhack/client/impl/C_238D57.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b3: areturn
   }

   public C_238D57(String var1, File var2) {
      super(var1, var2);
   }

   public C_238D57(String var1, String var2) {
      super(var1, var2);
   }

   static {
      d();
      long var0 = c ^ 70417481796436L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal(">\bÃ\u0089\u0088;ÜÒ".getBytes("ISO-8859-1"));
      String var5 = d(var4).intern();
      byte var10001 = -1;
      n = var5;
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static String d(byte[] var0) {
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
      if (p[var4] != null) {
         return var4;
      } else {
         Object var5 = o[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 7;
               case 1 -> 5;
               case 2 -> 24;
               case 3 -> 3;
               case 4 -> 14;
               case 5 -> 2;
               case 6 -> 42;
               case 7 -> 30;
               case 8 -> 57;
               case 9 -> 37;
               case 10 -> 1;
               case 11 -> 8;
               case 12 -> 61;
               case 13 -> 9;
               case 14 -> 12;
               case 15 -> 25;
               case 16 -> 40;
               case 17 -> 15;
               case 18 -> 21;
               case 19 -> 60;
               case 20 -> 54;
               case 21 -> 47;
               case 22 -> 10;
               case 23 -> 49;
               case 24 -> 27;
               case 25 -> 35;
               case 26 -> 13;
               case 27 -> 44;
               case 28 -> 29;
               case 29 -> 53;
               case 30 -> 46;
               case 31 -> 31;
               case 32 -> 17;
               case 33 -> 18;
               case 34 -> 51;
               case 35 -> 19;
               case 36 -> 32;
               case 37 -> 16;
               case 38 -> 34;
               case 39 -> 50;
               case 40 -> 43;
               case 41 -> 6;
               case 42 -> 33;
               case 43 -> 62;
               case 44 -> 22;
               case 45 -> 38;
               case 46 -> 20;
               case 47 -> 36;
               case 48 -> 63;
               case 49 -> 39;
               case 50 -> 28;
               case 51 -> 48;
               case 52 -> 41;
               case 53 -> 56;
               case 54 -> 45;
               case 55 -> 11;
               case 56 -> 55;
               case 57 -> 58;
               case 58 -> 26;
               case 59 -> 23;
               case 60 -> 52;
               case 61 -> 4;
               case 62 -> 59;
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

            p[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void d() {
      o[0] = "CQa\u0011P-_KcMJ9OH(\\N1IMr\u0011K5\\O(ơ";
      o[1] = "\u0014S\\VL9\u0014SK\n@6\u000e\u0018K\u0014@#\ti\u0019O\u0018b";
      o[2] = "\u001bPKuKK\u0005XQ:,J\u0014C\\`\nL";
      o[3] = "(Im3}[#F||\u001cU(Mx&";
      o[4] = "(\u0014\u0019<GL4\u000e\u001b`]X$\rPqYP\"\b\n<\\T7\nPʒ";
      o[5] = "!L\u0006rm%?D\u001c=\u000f98Y";
      o[6] = boolean.class;
      p[6] = "java/lang/Boolean";
      o[7] = "MCck\\\\QYa7FHAZ*&B@G_pkGDR]*б";
      o[8] = "\u0015\r2\u0001A|\u0019\u00053J\bt\u0005\r1\u0001l`\u0019\f\u001aCC~\u0013\f+";
      o[9] = "\u0007>5\u001c(d\u001b$7@2p\u000b'|Q5c\rb!W.e\u0001\"5\u001c\tt\u001c8;\\=";
      o[10] = "yjcc\u0018irer,eqab{e";
      o[11] = ",Dd*CA,DsvON6\u000fshO[1~'=\u001c\u001a";
      o[12] = "?&\u0000C\u001en?&\u0017\u001f\u0012a%m\u0017\u0001\u0012t\"\u001cFTE7";
      o[13] = "\u0011S7\u0002@E\u000f[-M!@\u000f[.\r\u000f\\";
      o[14] = ";LUV\u0017#'VW\n\r77U\u001c\u001b\t?1PFV\u0004&=\u0010T\u001d\u0004\"!LWV\u000699SS\u0016\u0001x5LUV':;]Y*\u000001LW\u0016\u00063";
      o[15] = "Dj@#b6XpB\u007fx\"Hs\tn|*NvS#y.[t\tχ";
      o[16] = "v\u0001gh\u0005B\u0003!lg\u0014\r~9\u007f`\u001dD\u0016";
      o[17] = "8\u001f\u001e**64\u0017\u001fac>(\u001f\u001d*\u0007*4\u001e<f'<8\u0004";
      o[18] = "J3xUb\u001eJ3o\tn\u0011Pxo\u0017n\u0004W\t:C7G\u00005`\u001a|\u0004{`4C<";
      o[19] = "[%.\f\b\u0004[%9P\u0004\u000bAn9N\u0004\u001eF\u001fk\u0017T";
      o[20] = void.class;
      p[20] = "java/lang/Void";
      o[21] = "1&K?I-1&\\cE\"+m\\}E7,\u001c\b(\u0016w";
      o[22] = "+>S\u001fo\u0012q:\u0005I\u001fթ\u0015gUDd\u0018e2ZZeh";
      o[23] = "s\u0018\u0002\\<,r\u001bP\u001eM& Y&^\u001657D\tJMv,H\u000f\u001d0t|C\u0011%";
      o[24] = "r`.|\u001a\u007fq:m\"c}\"4Vx\u0005e%'?)_t(Xj#\u0001o>(?,\u001fnN";
      o[25] = "v\u001e;?n}v\u000b-;\tj$\u001b=3eXp_gn2\u000fy\u001abeqax\u0003?d\t>y\u0004/0{`0^'T";
      o[26] = "G2x}/1F+%|W:\u001a3'+;\bNuwvf_H.*,o\"J~!2Wo\npv49n\u0013-wL";
      o[27] = ".P^p\u0018F0\u0017H\u000fԄ4w\u0014Gs\u0015L*\u0016[>";
      o[28] = ";<\\($,>l]|N1R=\r*.%/?]!0\u001dmc\u0001'v`o3\n9N";
      o[29] = "\u0016dN3\u0010\u0001\u001e$M%|\u0004BjWZF\u0004^qT3\u0017^O|+";
      o[30] = "B\u007f\u001eW\\q\u001a(L\u0016gɏy{IQYh\u0012x\u0013\u0012\u0007\u0011";
      o[31] = "O5!OC\u0015\u001e\u007f+X(űr4wPT\u001d\niuL\u0019|Nl*[X\f\u001bc4Z(";
      o[32] = "%\u001aV\b\u0018 /\u001f\u000f_{ԊL\u0017T\u000f\u001a1<\u001cSM\u001c@";
      o[33] = ",\b{3^\u000e\"\u0011%0=\u0002+\u000fAs\\\u0000&K<q\f\u000b8s\u007fqP\u00147\u0016~r\u0002VF";
      o[34] = "x\u0006d&b?y\u00056d\u00135+G@$Q!!]N5q7-G\t5h`9Xj;q>:;";
      o[35] = "WWW*\u007fnJR\u0007aNj\\\nB\u0007u=\no\u00006?jD\u0006Ql.g;";
      o[36] = "O\n\u000fu,$LPL+U.\u000f_\r\")(\t2N50&\u001fQFu30s";
      o[37] = "&\u00024L:,xKnD^1zNW\u00048/|M>Ub>q2";
      o[38] = "YA\u001e\u0004[\u0000\b\u000b\u0014\u00130ԢdGJ\u0006I\u0018\u0001FIT\u000bi\u0004\u0002\u001e\u0014\\\u001b\u001aE\bk";
      o[39] = "tuJ\u00048\u0003%?@\u0013S\u0003I!C\u000e6\u00136<^\u0017oj%-F\u000e*\u001580_WS";
      o[40] = "t&. bh.\"xv\u0012ǶJ\u007f({ib:*'eh\u0012'~2)`w3x7 \u0012";
      o[41] = "ua}\u001ez]}!~\b\u0016^%d^\u001afBL#y\u0015mN<vv\u000bl>";
      o[42] = "4\t\\0\u001cf;LO~pk;YDc'9c\r\u001f?p:#RKh\u0002:6DO";
      o[43] = "\u0005{~cu\u0002\u0006!==\f\u0013T&a#ai\u0003%w6s\u0000R\u007ff;\fUX!}-|\u0000W?|]";
   }

   private static Class n(long var0, long var2) {
      Class var5 = null;
      int var4 = m(var0, var2);
      Object var6 = o[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(p[var4]);
            o[var4] = var5;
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
      Object var5 = o[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = p[var4];
         int var7 = var6.indexOf(8);
         Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = n(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = g(var12, var10, var11);
            if (var13 != null) {
               o[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = h(var14[var15], var10, var11);
                  if (var13 != null) {
                     o[var4] = var13;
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
               var12 = n(270697896455099L, 0L);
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
      Object var5 = o[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = p[var4];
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
               o[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = n(270697896455099L, 0L);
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
                     o[var4] = var19;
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
               var23 = n(270697896455099L, 0L);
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
         if (var8 != 211 && var8 != 'O' && var8 != 'T' && var8 != 'C') {
            var11 = p(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'J') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 201) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 211) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'O') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'T') {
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

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_238D57" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
