package org.rusherhack.client.impl.events.game;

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
import net.minecraft.class_1750;
import net.minecraft.class_2680;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.command.argument.StringCapture;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class C_661859 extends C_ED5F54 {
   private final class_2680 ʙ;
   private final class_1750 Ο;
   private static final long b = C_D10D50.a(-8807842652946016530L, 9031068355772248840L, MethodHandles.lookup().lookupClass()).a(116611841763438L);
   private static final String e;
   private static final Object[] l = new Object[20];
   private static final String[] m = new String[20];

   public class_1750 Ǽ() {
      long var1 = b ^ 4087546202117L;
      long var10001 = 2094733290765780962L;
      return this.Ο;
   }

   @Override
   public void setCancelled(boolean var1) {
      long var2 = b ^ 118382517644281L;
      long var10003 = 4533588483782550361L;
      throw new UnsupportedOperationException(StringCapture.$(e));
   }

   public C_661859(class_1750 var1, class_2680 var2) {
      long var3 = b ^ 43383444270420L;
      long var9 = -5167988410792224155L;
      C_ED5F54.j();
      super(var1.method_8037(), var1.method_8038());
      this.Ο = var1;
      this.ʙ = var2;

      try {
         var9 = -5170075193591134328L;
         if (!Setting.ϓ()) {
            d<"o">(new Setting[1], -5169979490100109521L, var3);
         }
      } catch (UnsupportedOperationException var6) {
         long var10001 = -5170008340783495356L;
         throw a(var6);
      }
   }

   public class_2680 ո() {
      long var1 = b ^ 102991745252245L;
      long var10001 = -5871001585685019931L;
      return this.ʙ;
   }

   static {
      d();
      long var0 = b ^ 55651147290229L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("LÄîþbÀÀèuû-Ç\u001e\u0011Ïf©ÏÅ&ôó\u0002Â".getBytes("ISO-8859-1"));
      String var5 = a(var4).intern();
      byte var10001 = -1;
      e = var5;
   }

   private static UnsupportedOperationException a(UnsupportedOperationException var0) {
      return var0;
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

   private static int m(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (m[var4] != null) {
         return var4;
      } else {
         Object var5 = l[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 23;
               case 1 -> 30;
               case 2 -> 55;
               case 3 -> 1;
               case 4 -> 62;
               case 5 -> 33;
               case 6 -> 36;
               case 7 -> 4;
               case 8 -> 59;
               case 9 -> 13;
               case 10 -> 5;
               case 11 -> 35;
               case 12 -> 43;
               case 13 -> 60;
               case 14 -> 31;
               case 15 -> 50;
               case 16 -> 29;
               case 17 -> 37;
               case 18 -> 20;
               case 19 -> 9;
               case 20 -> 46;
               case 21 -> 21;
               case 22 -> 54;
               case 23 -> 10;
               case 24 -> 28;
               case 25 -> 57;
               case 26 -> 44;
               case 27 -> 56;
               case 28 -> 12;
               case 29 -> 14;
               case 30 -> 22;
               case 31 -> 39;
               case 32 -> 52;
               case 33 -> 6;
               case 34 -> 24;
               case 35 -> 42;
               case 36 -> 8;
               case 37 -> 3;
               case 38 -> 0;
               case 39 -> 25;
               case 40 -> 15;
               case 41 -> 18;
               case 42 -> 38;
               case 43 -> 49;
               case 44 -> 17;
               case 45 -> 51;
               case 46 -> 47;
               case 47 -> 58;
               case 48 -> 45;
               case 49 -> 41;
               case 50 -> 32;
               case 51 -> 63;
               case 52 -> 26;
               case 53 -> 40;
               case 54 -> 48;
               case 55 -> 53;
               case 56 -> 7;
               case 57 -> 16;
               case 58 -> 34;
               case 59 -> 19;
               case 60 -> 11;
               case 61 -> 2;
               case 62 -> 61;
               default -> 27;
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

            m[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void d() {
      l[0] = "#/Qy.c?5S%4w/6\u001840\u007f)3By5{<1\u00182*s\")Ey;w!8\u0018Ո";
      l[1] = "s\u00115\u001b4qs\u0011\"G8~iZ\"Y8kn+p\u0002l(";
      l[2] = "\u0018ATZu\u0012\u0018AC\u0006y\u001d\u0002\nC\u0018y\b\u0005{\u0012B K";
      l[3] = ">\u0018w5X3\"\u0002uiB'2\u0001>xE44DstG+0\u0004t5K46\u001f}~D2\u007f9diC(6)qk^3#\u000f";
      l[4] = "$*\u0014HV{/%\u0005\u0007+c<\"\fN";
      l[5] = "\u0013o=hNs\u000fu?4Tg\u001fvt%St\u00193)#Hr\u0015s=hoc\bi3([";
      l[6] = boolean.class;
      m[6] = "java/lang/Boolean";
      l[7] = "n~\u001f1!\u0019rd\u001dm;\rbgV|?\u0005db\f1:\u0001q`Vz%\tox\u000b14\rliVó";
      l[8] = "v=\u001fhQF_\u0004\u0003rS\u001aE\u0010\u0013q\u0018\u000bB\u0003\u00154E\rY\u0005\u0019tQF~\u0014\u0004n_\u0006JJ";
      l[9] = void.class;
      m[9] = "java/lang/Void";
      l[10] = "\u0003\u0012}ul\u0019*+aonE0?ql%T7,w)xR,*{il\u0019\u000b;fsbY?e";
      l[11] = "AE\u0004\u000e7\u0018JJ\u0015AL\u001aXQ\u0002\u001fv\u0006_A\u0016 i\u0011YE\u0006\u0006v\u001an\\\u0011\ni\u0000BK\u001c";
      l[12] = "\"x*V=/)w;\u0019\\!\"|?C";
      l[13] = "cU41384R9\t˓ZdA!n}j#U+j";
      l[14] = "m?\u0017V\two\u007f\u0012\b4sP>\u0010E[ni>O\tZ\u0011";
      l[15] = "B\u0013g-b\u007fBC85\u00134xI0b.b\u0006K'fc\u0018C\u001c`aifA\u000bd,\u0013";
      l[16] = "\rt\u000b\u001b\u0017L]6\u000f\u001dhϾ66\u001a\u0005YGD0[\u0011R%";
      l[17] = "+@/c.3|G\"[6Q%\u0014bfn<p\u0013=:_a*\u0014`j24-K<[";
      l[18] = "\u00039f/}\u000b\u0001ycq@ȇ>8a</\u0012\u00078>p.m\u0000`5 \"\tUv) @";
      l[19] = "\u0001UIFt%VRD~ΒGB\u0005U\u001d5{QBG";
   }

   private static Class n(long var0, long var2) {
      Class var5 = null;
      int var4 = m(var0, var2);
      Object var6 = l[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(m[var4]);
            l[var4] = var5;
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
      Object var5 = l[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = m[var4];
         int var7 = var6.indexOf(8);
         Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = n(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = g(var12, var10, var11);
            if (var13 != null) {
               l[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = h(var14[var15], var10, var11);
                  if (var13 != null) {
                     l[var4] = var13;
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
               var12 = n(877830582750151L, 0L);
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
      Object var5 = l[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = m[var4];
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
               l[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = n(877830582750151L, 0L);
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
                     l[var4] = var19;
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
               var23 = n(877830582750151L, 0L);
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
         if (var8 != 'V' && var8 != 'O' && var8 != 214 && var8 != 'x') {
            var11 = p(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'z') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'o') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'V') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'O') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 214) {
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
         throw new RuntimeException("org/rusherhack/client/impl/events/game/C_661859" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
