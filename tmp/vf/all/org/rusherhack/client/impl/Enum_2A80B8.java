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
import net.minecraft.class_1792;
import org.rusherhack.local.LocalAccess;

public enum Enum_2A80B8 {
   CRYSTAL,
   CRAPPLE,
   SHIELD,
   GAPPLE;

   public final class_1792 item;
   // $VF: synthetic field
   private static final Enum_2A80B8[] µ;
   private static final long a = C_D10D50.a(-4451913028344861329L, 2132992645041491568L, MethodHandles.lookup().lookupClass()).a(65530651544614L);
   private static final Object[] b = new Object[24];
   private static final String[] c = new String[24];

   private Enum_2A80B8(class_1792 var3) {
      this.item = var3;
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var9 = a ^ 110998708842972L;
      a();
      Cipher var1;
      Cipher var10000 = var1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var9 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var2 = 1; var2 < 8; var2++) {
         var10003[var2] = (byte)((int)(var9 << var2 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var0 = new String[4];
      int var6 = 0;
      String var5 = "\u009aj\u0012àÇV\u0014ý\b¡\u0086\u0083»¯Õ\u0099H";
      int var7 = "\u009aj\u0012àÇV\u0014ý\b¡\u0086\u0083»¯Õ\u0099H".length();
      char var4 = '\b';
      int var12 = -1;

      label28:
      while (true) {
         String var13 = var5.substring(++var12, var12 + var4);
         byte var10001 = -1;

         while (true) {
            byte[] var8 = var1.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = a(var8).intern();
            switch (var10001) {
               case 0:
                  var0[var6++] = var19;
                  if ((var12 += var4) >= var7) {
                     String var22 = a<"A">(var0[2], -4663283276962818077L, var9);
                     int var26 = 2 & 5;
                     int var10005 = 1;
                     CRYSTAL = new Enum_2A80B8(a<"o">(-4661253293897888082L, var9));
                     String var23 = a<"A">(var0[0], -4661726019329344712L, var9);
                     var10005 = 5 >> 2;
                     GAPPLE = new Enum_2A80B8(a<"o">(-4663171787455388924L, var9));
                     String var24 = a<"A">(var0[3], -4663283276962818077L, var9);
                     boolean var28 = true;
                     CRAPPLE = new Enum_2A80B8(a<"o">(-4663459692017181853L, var9));
                     String var25 = a<"A">(var0[1], -4661726019329344712L, var9);
                     var28 = true;
                     SHIELD = new Enum_2A80B8(a<"o">(-4662947912606441382L, var9));
                     return;
                  }

                  var4 = var5.charAt(var12);
                  break;
               default:
                  var0[var6++] = var19;
                  if ((var12 += var4) < var7) {
                     var4 = var5.charAt(var12);
                     continue label28;
                  }

                  var5 = "w\u0085\u0094\u0096\u001e¤\u000bq\b~¹À\u001b!\u009f\rl";
                  var7 = "w\u0085\u0094\u0096\u001e¤\u000bq\b~¹À\u001b!\u009f\rl".length();
                  var4 = '\b';
                  var12 = -1;
            }

            var13 = var5.substring(++var12, var12 + var4);
            var10001 = 0;
         }
      }
   }

   private static String a(byte[] var0) {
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

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (c[var4] != null) {
         return var4;
      } else {
         Object var5 = b[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 20;
               case 1 -> 39;
               case 2 -> 34;
               case 3 -> 58;
               case 4 -> 16;
               case 5 -> 35;
               case 6 -> 11;
               case 7 -> 46;
               case 8 -> 59;
               case 9 -> 17;
               case 10 -> 45;
               case 11 -> 1;
               case 12 -> 60;
               case 13 -> 8;
               case 14 -> 26;
               case 15 -> 28;
               case 16 -> 53;
               case 17 -> 24;
               case 18 -> 12;
               case 19 -> 55;
               case 20 -> 47;
               case 21 -> 31;
               case 22 -> 30;
               case 23 -> 62;
               case 24 -> 54;
               case 25 -> 33;
               case 26 -> 38;
               case 27 -> 29;
               case 28 -> 21;
               case 29 -> 6;
               case 30 -> 15;
               case 31 -> 50;
               case 32 -> 63;
               case 33 -> 4;
               case 34 -> 18;
               case 35 -> 19;
               case 36 -> 48;
               case 37 -> 2;
               case 38 -> 43;
               case 39 -> 7;
               case 40 -> 27;
               case 41 -> 42;
               case 42 -> 32;
               case 43 -> 9;
               case 44 -> 23;
               case 45 -> 22;
               case 46 -> 57;
               case 47 -> 61;
               case 48 -> 10;
               case 49 -> 25;
               case 50 -> 37;
               case 51 -> 41;
               case 52 -> 0;
               case 53 -> 13;
               case 54 -> 14;
               case 55 -> 36;
               case 56 -> 44;
               case 57 -> 52;
               case 58 -> 49;
               case 59 -> 40;
               case 60 -> 3;
               case 61 -> 5;
               case 62 -> 56;
               default -> 51;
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

            c[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      b[0] = "8\u0012v2\u001f^$\btn\u0005J4\u000b?\u007f\u0001B2\u000ee2\u0004F'\f?Β";
      b[1] = "b5yUP*K\feORvQ\u0018uL\u0019gU\u0010sIC*P\u0014fK\u0019Ί\u0002";
      b[2] = "v;\u0012\u0001-r}4\u0003NFpi7";
      b[3] = "\n\u00155Y9T\u0001\u001a$\u0016TT\u0001\u00070";
      b[4] = "\u0007-zK_7\f\"k\u0004\"/\u001f%bM";
      b[5] = "I\u0007Gk-~I\u0007P7!qSLP)!dT=\u0002}p%";
      b[6] = "\u0005i\u0014:\u0004\u001b\u0005i\u0003f\b\u0014\u001f\"\u0003x\b\u0001\u0018SQ#P@";
      b[7] = "{I&)\u001e*gS$u\u0004>wPod\u0003-q\u00154s\u00053g\u0015\u0011f\u0005-";
      b[8] = "\u0019\u0013\u0006\u0018$-0*\u001a\u0002&q*>\n\u0001m`.6\f\u00047-+2\u0019\u0006m\u038dy";
      b[9] = "f}Q\\\u0018\u0012zgS\u0000\u0002\u0006jd\u0018\u0011\u0006\u000elaB\\\u000b\u0017`!C\u001bD\"ej[\u0017\u0004\u0013KnE\u0017";
      b[10] = "sV\u000b\u0015#exY\u001aZBksR\u001e\u0000";
      b[11] = "\f\u0016CBS\n\u000e\u0014A\u00116XQBELa\u0006\u000b\u0017\u0018 \nQ]FP\u0019\u000fN^S";
      b[12] = "M\n_\u001f\rkLQ\u0001\u0007mvp\u000fZ\u0019\u000f1KX\n\u001d\fZK\u000e\u0004\u001f\u0006a\u001c^\u0000\u001cm";
      b[13] = "VKr\u001b&\tL\u000b2}\rof`Q4\u00025VKr\u001b&\tL\u000b2";
      b[14] = ".0?dP[4p\u007f\u0002k'\u000e\r\u0004N0\u0006??&b\f\u001c\u007f\u007f";
      b[15] = "{\u0017\u0018VN'aWX0ԗ\u001b'\u0004\u0003N@&v\u0001\u0016N.";
      b[16] = "+B\u0016Zs\u001b)@\u0014\t\u0016Iv\u0016\u0010TA\u0017,EK8*@z\u0012\u0005\u0001/_y\u0007";
      b[17] = "OMA4,5\n\\Wr\u001dw\u001fRF#Zgv\f\\?wc\f]Xrb\tM\f_,v2\u001a\\[/\u001d0\rLA\u007f!u\u001cZ\u0007N";
      b[18] = "\u0004\u001e\r%P\f\u001e^MC\u008d0X\r\u0016=^\r\t\b\u0003=";
      b[19] = "8#\"UxZ:! \u0006\u001d\bew$[JV>'}7!\u0001is1\u000e$\u001ejf";
      b[20] = "\\0\u000f2A&^2\ra$t\u0001d\t<s*\\7VP\u0018}\r`\u001ci\u001db\u000eu";
      b[21] = "G\u0004=\u0017%N]D}q\u000e(o,\u001a5\brG\u0004=\u0017%N]D}";
      b[22] = "8\u000f\u00123-H}\u0007J2B\u0003\u0006R\u00119 D=\u0005A=#/=SO?)\u0014j\u0003K<B";
      b[23] = "\u001f\u0016lO:\u0019\u0005V,)\u0015l&>WdZD\u000e\u0019uIf^NY";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4]);
            b[var4] = var5;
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = c[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               b[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     b[var4] = var13;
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
               var12 = b(735589932386832L, 0L);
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = c[var4];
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
               b[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(735589932386832L, 0L);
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
                     b[var4] = var19;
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
               var23 = b(735589932386832L, 0L);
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
         if (var8 != 249 && var8 != 'c' && var8 != 'o' && var8 != 236) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 251) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'A') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 249) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'c') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'o') {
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

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/Enum_2A80B8" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
