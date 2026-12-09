package org.rusherhack.core.setting;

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
import org.rusherhack.client.api.utils.objects.Scrollbar;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.local.LocalAccess;

public final class ListSetting$6 extends AbstractCommand {
   private static final long a = C_D10D50.a(8906889634570332066L, -1165533924330719896L, MethodHandles.lookup().lookupClass()).a(63668676976839L);
   private static final String b;
   private static final Object[] c = new Object[14];
   private static final String[] d = new String[14];

   @CommandExecutor
   private String Æ() {
      long var1 = a ^ 132720752301061L;
      String var10000 = b;
      long var10002 = 1004062947830202457L;
      var10002 = 1004138888689990488L;
      Collection var10001 = this.this$0.getList();
      var10002 = 1004217789386163865L;
      var10001.clear();
      long var4 = 1003848435888081296L;
      var10000 = Scrollbar.$(var10000);
      int var10003 = 2 ^ 3;
      Object[] var5 = new Object[2 ^ 3];
      int var8 = 1;
      var8 = 2 & 5;
      boolean var10005 = true;
      long var10 = 1004062947830202457L;
      long var11 = 1003798639083558759L;
      var5[var8] = this.this$0.getDisplayString();
      return a<"Õ">(var10000, var5, 1004294523918832245L, var1);
   }

   public ListSetting$6(ListSetting var1, AbstractCommand var2, String var3, String var4) {
      super(var2, var3, var4);
      this.this$0 = var1;
   }

   static {
      a();
      long var0 = a ^ 121654029491799L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("ä%\u0017bÂA¾N¸$\u0011Ä\u001c¼P×".getBytes("ISO-8859-1"));
      String var5 = b(var4).intern();
      byte var10001 = -1;
      b = var5;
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
               case 0 -> 24;
               case 1 -> 37;
               case 2 -> 36;
               case 3 -> 23;
               case 4 -> 39;
               case 5 -> 59;
               case 6 -> 5;
               case 7 -> 22;
               case 8 -> 61;
               case 9 -> 12;
               case 10 -> 32;
               case 11 -> 63;
               case 12 -> 62;
               case 13 -> 57;
               case 14 -> 42;
               case 15 -> 55;
               case 16 -> 17;
               case 17 -> 40;
               case 18 -> 13;
               case 19 -> 41;
               case 20 -> 26;
               case 21 -> 53;
               case 22 -> 3;
               case 23 -> 46;
               case 24 -> 58;
               case 25 -> 16;
               case 26 -> 8;
               case 27 -> 44;
               case 28 -> 52;
               case 29 -> 10;
               case 30 -> 15;
               case 31 -> 28;
               case 32 -> 31;
               case 33 -> 0;
               case 34 -> 43;
               case 35 -> 47;
               case 36 -> 9;
               case 37 -> 2;
               case 38 -> 60;
               case 39 -> 33;
               case 40 -> 27;
               case 41 -> 34;
               case 42 -> 45;
               case 43 -> 54;
               case 44 -> 14;
               case 45 -> 1;
               case 46 -> 38;
               case 47 -> 21;
               case 48 -> 49;
               case 49 -> 56;
               case 50 -> 18;
               case 51 -> 50;
               case 52 -> 29;
               case 53 -> 25;
               case 54 -> 19;
               case 55 -> 30;
               case 56 -> 35;
               case 57 -> 20;
               case 58 -> 4;
               case 59 -> 6;
               case 60 -> 48;
               case 61 -> 7;
               case 62 -> 11;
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

            d[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      c[0] = "|J|SKpbBf\u001c&jzGoQ\u0011lyE";
      c[1] = void.class;
      d[1] = "java/lang/Void";
      c[2] = "Kz`\u0015f\u001fW`bI|\u000bGc)X{\u0018A&t^`\u001eMf`\u0015X\u0003W|T^`\u001eMf`\u001f\"";
      c[3] = "HRm\u0002B_THo^XKDK$O_XB\u000eyID^NNm\u0002|CTTYID^NNm";
      c[4] = "&\u0001}1\"E-\u000el~_]>\te7";
      c[5] = "l\u0000mR\u0002\u007f\u0019 f]\u00130x.mV\u0017j\f";
      c[6] = "t\fL:I8h\u0016NfS,x\u0015\u0005wW$~\u0010_:Z=rP^`R!hPDvQ(x\nX:h.i\u0011GxY,i";
      c[7] = "_B.\u000f\ttTM?@hz_F;\u001a";
      c[8] = "\u001573};\u0013Hv 8V\u0003L+'/n\u007f\u0016,:\u007f8\u0019W'?:";
      c[9] = "eW+J'g$\\.\u000fIn2M\tW2}_V'Gr:.Uv\u000eI";
      c[10] = "l^\f:&\no\u000fE\u0001v\u001ff]\u0007\u0001g\u0007:OG{z\u0015v4";
      c[11] = ")J;r\u007fU{Cdx\u0004\u0003u^gwxm)J;r\u007fU{Cdx\u0004Q/\u0018mw=\u000bsYs\u001e?\u0003+Hy&m\ntB\u0002";
      c[12] = "\u001d\u0002\u0015\u0014\u0011\"\\\t\u0010Q\u007f+J\u0018?\t\u0004<C\r\u00023\u0003>F\u0002\u001chD*\u001e\b\bP\u0016#A\u0002s";
      c[13] = "BSR]\u0001\u0005\u001fQ\u0007FpI~\r\u0000\u001e\u001c\u001eF_\tA\u0016eEXWK\u000b]\u0017Q\bAp";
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
               var12 = b(496108470529097L, 0L);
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
               var23 = b(496108470529097L, 0L);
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
               var23 = b(496108470529097L, 0L);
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
         if (var8 != 219 && var8 != 207 && var8 != 'O' && var8 != 248) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 246) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 213) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 219) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 207) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'O') {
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
         throw new RuntimeException("org/rusherhack/core/setting/ListSetting$6" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
