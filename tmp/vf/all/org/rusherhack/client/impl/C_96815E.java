package org.rusherhack.client.impl;

import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Optional;
import java.util.function.Supplier;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_2248;
import org.rusherhack.client.api.feature.command.arg.BlockReference;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.local.LocalAccess;

public final class C_96815E extends AbstractCommand {
   private static final long a = C_D10D50.a(4525218743684213585L, -3214596229538358043L, MethodHandles.lookup().lookupClass()).a(30534932011228L);
   private static final String b;
   private static final Object[] c = new Object[30];
   private static final String[] d = new String[30];

   public C_96815E(C_2568C5 var1, AbstractCommand var2, String var3, String var4) {
      super(var2, var3, var4);
      this.Ǯ = var1;
   }

   @CommandExecutor
   @CommandExecutor$Argument({"block", "color"})
   public String Ձ(BlockReference var1, Optional<Color> var2) {
      long var3 = a ^ 7560676450524L;
      C_96815E var7 = this;
      String var11 = a<"Û">(var1, -6109016022073277679L, var3);
      class_2248[] var8;
      int var6 = (var8 = a<"Û">(var1, -6108768878652419705L, var3)).length;
      int var12 = 3 ^ 3;
      boolean var10002 = true;

      for (int var10 = var12; var12 < var6; var12 = var10) {
         class_2248 var5 = var8[var10];
         int var9 = a<"Û">((Integer)a<"Û">(a<"Û">(var2, Color::getRGB, -6109107920583926196L, var3), (Supplier<Integer>)() -> {
            long var2x = a ^ 96472002232176L;
            long var10001x = -822406201898525048L;
            var10001x = -821973584038879219L;
            long var10002x = -822305880310514556L;
            int var6x = this.Ǯ.ʜ.ʂ(var5);
            var10001x = -822081745716337940L;
            return var6x;
         }, -6108360790525770165L, var3), -6108024272593316969L, var3);
         C_2568C5 var13 = a<"Ø">(var7, -6108454807997923036L, var3);
         var10++;
         a<"Û">(var13, var5, var9, -6108843359387910516L, var3);
      }

      String var14 = a<"Â">(b, -6108195533953429659L, var3);
      int var10003 = 1;
      Object[] var10001 = new Object[2];
      var10003 = (boolean)1;
      var10003 = 2 & 5;
      int var10005 = 1;
      var10001[var10003] = var11;
      var10005 = 5 >> 2;
      var10001[5 >> 2] = a<"Û">(a<"Ø">(var7, -6108454807997923036L, var3), -6108879086182179910L, var3);
      return a<"Â">(var14, var10001, -6108941325739043728L, var3);
   }

   static {
      a();
      long var0 = a ^ 44131562669881L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("ò» ¶®ì×WX$ÛeÌ\f(iÎ·9*Zf\rhÝ8«´uïÒ¯".getBytes("ISO-8859-1"));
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
               case 0 -> 9;
               case 1 -> 1;
               case 2 -> 50;
               case 3 -> 30;
               case 4 -> 44;
               case 5 -> 40;
               case 6 -> 52;
               case 7 -> 22;
               case 8 -> 63;
               case 9 -> 28;
               case 10 -> 3;
               case 11 -> 59;
               case 12 -> 2;
               case 13 -> 58;
               case 14 -> 53;
               case 15 -> 6;
               case 16 -> 31;
               case 17 -> 17;
               case 18 -> 55;
               case 19 -> 14;
               case 20 -> 48;
               case 21 -> 61;
               case 22 -> 10;
               case 23 -> 27;
               case 24 -> 23;
               case 25 -> 46;
               case 26 -> 20;
               case 27 -> 16;
               case 28 -> 25;
               case 29 -> 43;
               case 30 -> 37;
               case 31 -> 12;
               case 32 -> 49;
               case 33 -> 19;
               case 34 -> 60;
               case 35 -> 13;
               case 36 -> 35;
               case 37 -> 24;
               case 38 -> 36;
               case 39 -> 4;
               case 40 -> 38;
               case 41 -> 42;
               case 42 -> 47;
               case 43 -> 18;
               case 44 -> 11;
               case 45 -> 34;
               case 46 -> 32;
               case 47 -> 45;
               case 48 -> 29;
               case 49 -> 7;
               case 50 -> 54;
               case 51 -> 21;
               case 52 -> 51;
               case 53 -> 0;
               case 54 -> 8;
               case 55 -> 5;
               case 56 -> 15;
               case 57 -> 41;
               case 58 -> 26;
               case 59 -> 62;
               case 60 -> 57;
               case 61 -> 39;
               case 62 -> 33;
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

            d[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      c[0] = "m!h|\u0001rq;j \u001bfa8!1\u001fng={|\u001ajr?!լ";
      c[1] = "2\u0017\u0010>Z\u0019.\r\u0012b@\r>\u000eYsD\u00058\u000b\u0003>A\u0001-\tYů";
      c[2] = ",&9WC=2.#\u0018\"82. X\f$";
      c[3] = "gq\nU\u0018$yy\u0010\u001aP$cs\b]Y?#C\tDF=du\u000e";
      c[4] = "eXP\u0019AqnWAV \u007fe\\E\f";
      c[5] = "|ZwmGG`@u1]SpC> Y[vFdmTBz\u0006e7\\^`\u0006\u007f!_Wp\\cme^rQu1xW`[q$P";
      c[6] = "Bp09\u000faI\u007f!vryZx(?";
      c[7] = "Z\u00058\u0012P`Q\n)]7bD\u0001)\u0016\f";
      c[8] = int.class;
      d[8] = "java/lang/Integer";
      c[9] = "\u0004\u0003\u001ax\u001e\u000e\u001a\u000b\u00007V\u000e\u0000\u0001\u0018p_\u0015@$\u0019wS\u000f\u0007\r\u0002";
      c[10] = ">`.v.e\"z,*4q2yg;0y4|=v=`8</==d$`,v?\u007f<\u007f(68>0`.v\u001e|>q\"\n9v4`,6?u";
      c[11] = "2\"s2R*G\u0002x=Ce&\fs6G?R";
      c[12] = "\u0013;Y)YC\u000f![uCW\u001f\"\u0010dDD\u0019gMb_B\u0015'Y)g_\u000f=mb_B\u0015'Y";
      c[13] = "SBe\u000bA.SBrWM!I\trIM4Nx#\u0017\u0018\u007f";
      c[14] = void.class;
      d[14] = "java/lang/Void";
      c[15] = "\u000ba3:9K=D3:.\u00171K)q.\t1^.\u0000\u007fWd\u0015f";
      c[16] = "Qb2n\u001dgMx02\u0007s]{{#\u0003{[~!n\u0006\u007fN|{̰";
      c[17] = "o4=<Hpn.9^Ǔ\u000bh$cnNw(,:9";
      c[18] = "Na<DW>I%cO0<\rV?Y]\u0014\u001ag[\u0018V\"\u0016''\u001cZ*O\u001ba^Rd\u0005j&\u001c\t\"w";
      c[19] = "10faC5!=!:sʃ[fph\u001an<.v9\u000e\tf5\u007f?\u0010qg:t's";
      c[20] = "\r\u001aW\u001b\u000f,[\u0018H\u0003\u007f?YDX\r8/0\u001dG\u0004\u0019\"H\u001cH\u000f\u0001A\r\u001aW\u001b\u000f,[\u0018H\u0003\u007f";
      c[21] = "h_\bw\u001d(.N\u0013o%dS\u001fOgU:>D\u001awNHo\u001c\u0000gW%4I\u0010|%";
      c[22] = "L \u001e]v\u000f\f(G\n\r˧u&\u001c\u00105CI6\u0011Wn";
      c[23] = "{=,\u0004(m-?3\u001cXa {\u0000\u0016<}+\u0007c\u001d<f%\u007fb\u00127~F";
      c[24] = "+Azy;1,\u0005%r\\1{C\u001d!>5`\u0007toa/w;$e;2u^#!d9\u0012";
      c[25] = "/\u001803S{!\u001bsm1|}\r -Phl\u0017,11,/\u0006;%\\wz\u0016 W";
      c[26] = "C^\r\u001f.A\u0018\u000b\u001d\u0004\\B\u0018\u001b\u0018\u0006 ,C^\r\u001f.A\u0018\u000b\u001d\u0004\\\u0013\u000f]\u0011\u0004-\u001c\u0013Z\u001bo`\u0013\u000f\u0011\u000f\u0002;F\u001f\n}";
      c[27] = "F}&(\u0013p\u001fjuq+!\u001b}WtP6\u0012hjNW4\u0017gt\u0015\u0017q\u0006qixL$\u0016j\u001b";
      c[28] = "_.\u0001\u0007~`\u001f&XP\u0005Փfs\u000f\u0006l{\u0001;\tWx\u001c[ \u0000QfdZ/\u000bI\u0005u^,^]n-[2\u000f7";
      c[29] = "R\u0005F\u007f<y\\\u0006\u0005!^x\t\fVx%\u0012\u0004\u0017Z#%y\u0001\f@~^";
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
               var12 = b(286438432077854L, 0L);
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
               var23 = b(286438432077854L, 0L);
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
               var23 = b(286438432077854L, 0L);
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
         if (var8 != 216 && var8 != 'q' && var8 != 170 && var8 != 250) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 219) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 194) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 216) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'q') {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_96815E" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
