package org.rusherhack.client.impl;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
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
import net.minecraft.class_2248;
import net.minecraft.class_2960;
import net.minecraft.class_7923;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.local.LocalAccess;

public record C_BA9177() implements JsonSerializable {
   private final class_2248 ɚ;
   private static String[] Յ;
   private static final long a = C_D10D50.a(-825633321788026618L, -6693215744054087112L, MethodHandles.lookup().lookupClass()).a(187233747745892L);
   private static final String b;
   private static final Object[] c = new Object[24];
   private static final String[] d = new String[24];

   public C_BA9177(class_2248 var1) {
      this.ɚ = var1;
   }

   public JsonElement Ö() {
      long var1 = a ^ 103609157707031L;
      JsonObject var10000 = new JsonObject();
      long var10003 = 6894666763164707766L;
      String var10002 = Animation.$(b);
      var10003 = 6894837078276733840L;
      long var10005 = 6894549058545697893L;
      var10005 = 6893306875137180530L;
      class_2960 var4 = class_7923.field_41175.method_10221(this.ɚ);
      long var10004 = 6894902139379758991L;
      String var5 = var4.toString();
      var10004 = 6894952800400165074L;
      var10000.addProperty(var10002, var5);
      return var10000;
   }

   public boolean х(JsonElement var1) {
      int var10000 = 5 >> 3;
      boolean var10002 = true;
      return (boolean)var10000;
   }

   public class_2248 Ҟ() {
      long var1 = a ^ 3493474996116L;
      long var10001 = 3831726283981762278L;
      return this.ɚ;
   }

   public static void Ϋ(String[] var0) {
      Յ = var0;
   }

   public static String[] Ղ() {
      return Յ;
   }

   static {
      long var3 = a ^ 70314401926569L;
      a();
      long var10000 = 3968059437462344544L;
      if (Ղ() == null) {
         a<"ð">(new String[2], 3967943172636527411L, var3);
      }

      Cipher var0;
      Cipher var5 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var3 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)((int)(var3 << var1 * 8 >>> 56));
      }

      var5.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var2 = var0.doFinal("\u0018\u001dx?5íÞ\u0089".getBytes("ISO-8859-1"));
      String var6 = a(var2).intern();
      byte var10001 = -1;
      b = var6;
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
      if (d[var4] != null) {
         return var4;
      } else {
         Object var5 = c[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 50;
               case 1 -> 47;
               case 2 -> 8;
               case 3 -> 58;
               case 4 -> 0;
               case 5 -> 13;
               case 6 -> 26;
               case 7 -> 2;
               case 8 -> 9;
               case 9 -> 20;
               case 10 -> 49;
               case 11 -> 30;
               case 12 -> 3;
               case 13 -> 44;
               case 14 -> 45;
               case 15 -> 5;
               case 16 -> 38;
               case 17 -> 56;
               case 18 -> 21;
               case 19 -> 34;
               case 20 -> 17;
               case 21 -> 33;
               case 22 -> 54;
               case 23 -> 22;
               case 24 -> 43;
               case 25 -> 7;
               case 26 -> 41;
               case 27 -> 27;
               case 28 -> 40;
               case 29 -> 23;
               case 30 -> 60;
               case 31 -> 14;
               case 32 -> 53;
               case 33 -> 11;
               case 34 -> 4;
               case 35 -> 39;
               case 36 -> 18;
               case 37 -> 37;
               case 38 -> 48;
               case 39 -> 6;
               case 40 -> 16;
               case 41 -> 12;
               case 42 -> 35;
               case 43 -> 31;
               case 44 -> 61;
               case 45 -> 46;
               case 46 -> 19;
               case 47 -> 1;
               case 48 -> 42;
               case 49 -> 63;
               case 50 -> 10;
               case 51 -> 51;
               case 52 -> 15;
               case 53 -> 25;
               case 54 -> 52;
               case 55 -> 24;
               case 56 -> 59;
               case 57 -> 55;
               case 58 -> 36;
               case 59 -> 32;
               case 60 -> 28;
               case 61 -> 57;
               case 62 -> 29;
               default -> 62;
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

            d[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      c[0] = "\u000bI\u000fVV=\u0017S\r\nL)\u0007PF\u001bH!\u0001U\u001cVM%\u0014WFβ";
      c[1] = ")<nV,)%4o\u001de!9<mV\u00015%=F\u0014.+/=w";
      c[2] = boolean.class;
      d[2] = "java/lang/Boolean";
      c[3] = ",\u001bj,a\u0000,\u001b}pm\u000f6P}nm\u001a1!,08Q";
      c[4] = "e#\u007f\u0006^u\u0010\u0003t\tO:m\u001bg\u000eFs\u0005";
      c[5] = "\u0019X}@\u0005+lxvO\u0014d\u0011`eH\u001d-y";
      c[6] = void.class;
      d[6] = "java/lang/Void";
      c[7] = "\u0013>dw[\u000f\u0013>s+W\u0000\tus5W\u0015\u000e\u0004'`\u0004T";
      c[8] = "P\u0018MP b[\u0017\\\u001fAlP\u001cXE";
      c[9] = "jv>a\u000fNjv)=\u0003Ap=)#\u0003TwLxvT\u0017";
      c[10] = "\u001d\u001d\u0013\u001e.H\u0001\u0007\u0011B4\\\u0011\u0004ZS3O\u0017A\u0015^5P\u0013\u001b\u001d_2\u00133\u0001\u001d]=I\u001b\u0000\u001a";
      c[11] = "6n\u000f%&6=a\u001ej[..f\u0017#";
      c[12] = "\b\u0006\u0017<F}\b\u0006\u0000`Jr\u0012M\u0000~Jg\u0015<T+\u0019'";
      c[13] = "\u0003qMT\bm\u000fyL\u001fAe\u0013qNT%q\u000fpo\u0018\u0005g\u0003j";
      c[14] = "\u0016(\f\\|XJ+\u0016\b\u0012TFi\u0017\n~f\u0012-MW+1\u0016p\u001aWrO@n\u0013\\\u0012\u000fGp\u0006\u0006h]Yd\u0017m";
      c[15] = "F\t-\u0005j4FI6~ЗTXH`A\"m\u001d@:~c/[\u0013)\u000f3$O\u001fP";
      c[16] = "!.p`0H!nk\u001bɒ(y&2j~E1.pu";
      c[17] = "\u0017\u001epxqr\u0017^k\u0003\u009f\u0012\t_=<9+LWg\u0003";
      c[18] = "\u001bau!UX^g{q0H$2bnV\u0015Vde Ud\u001bslxA\u0016Mt\"{0";
      c[19] = ",7w*Vu,wlQυ\u0015rz1j\u0001(!!x(f)2-mlWd\"-kQ";
      c[20] = "\f.BA%@_2I[KS]3JW\u001c\u0001\u0005g\u0011\u0006K\u0000\u0001%\u001fU\"\\\u0002?K";
      c[21] = "h\u001c,\u0004\n6h\\7\u007fհV6QjD]ke\n#\u0006:";
      c[22] = "\u0005J-Qx!^\u001c(\u0005\u00012XH\u0016\u0013f#Y^2\u0018\u0001dJT(\u0018s2M\u001a+i>%DB?\u001bh\"\nANU}0S\u0019\u007f\u0018m0U$";
      c[23] = "B8-$E\t\u0010&95.\u000f\u001b\u000f4/O\u0015\u0013Tw+^\u0015\r&!,\u0010\u0016|";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4]);
            c[var4] = var5;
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = d[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               c[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     c[var4] = var13;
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
               var12 = b(570966733758141L, 0L);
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = d[var4];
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
               c[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(570966733758141L, 0L);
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
                     c[var4] = var19;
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
               var23 = b(570966733758141L, 0L);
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
         if (var8 != 'M' && var8 != 's' && var8 != 'W' && var8 != 227) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'X') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 240) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'M') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 's') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'W') {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_BA9177" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
