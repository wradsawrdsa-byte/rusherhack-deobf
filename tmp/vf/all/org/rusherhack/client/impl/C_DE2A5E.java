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
import java.util.function.Function;
import java.util.function.Supplier;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1299;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.event.subscribe.SubscriberBase;
import org.rusherhack.local.LocalAccess;

public final class C_DE2A5E extends AbstractCommand {
   private static final long a = C_D10D50.a(203236508147487018L, -1627080598742525956L, MethodHandles.lookup().lookupClass()).a(176278948149108L);
   private static final String b;
   private static final Object[] c = new Object[30];
   private static final String[] d = new String[30];

   public C_DE2A5E(C_5A93B8 var1, AbstractCommand var2, String var3, String var4) {
      super(var2, var3, var4);
      this.ǧ = var1;
   }

   @CommandExecutor
   @CommandExecutor$Argument({"entity type", "color"})
   public String ɾ(class_1299<?> var1, Optional<Color> var2) {
      long var3 = a ^ 95587481441914L;
      Function var10001 = Color::getRGB;
      long var10002 = -4926158929765903856L;
      Optional var9 = var2.map(var10001);
      var10002 = -4926560693401242218L;
      var10002 = -4926406043946873114L;
      var10002 = -4926217055854105357L;
      long var10003 = -4926353082222394361L;
      Supplier var12 = this.ǧ.ȳ.Ӻ::getValueRGB;
      var10002 = -4925812986598260777L;
      Integer var10 = (Integer)var9.orElseGet(var12);
      long var13 = -4925905641655433753L;
      int var8 = var10;
      var10002 = -4926560693401242218L;
      a<"ß">(this.ǧ, var1, var8, -4926293233038936107L, var3);
      long var14 = -4926560693401242218L;
      String var6 = a<"ß">(this.ǧ, var1, -4926888379948562871L, var3);
      long var15 = -4926826595634449785L;
      String var11 = SubscriberBase.$(b);
      boolean var22 = true;
      Object[] var16 = new Object[2];
      boolean var23 = true;
      int var24 = 3 & 4;
      int var10005 = 1;
      var16[var24] = var6;
      int var25 = 5 >> 2;
      var10005 = 5 >> 2;
      long var27 = -4926560693401242218L;
      long var28 = -4926513083494754788L;
      var16[var25] = this.ǧ.getDisplayString();
      return a<"W">(var11, var16, -4926656144121964110L, var3);
   }

   static {
      a();
      long var0 = a ^ 100655275184418L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("ÚÛ'JH¡z\nü\u0084\u001bèÞÀ\u000f\u009a@¨î\u008a^Æh\u0014KÞ¬l~\u0083º\u0006D=r4\u001el¼\u0012".getBytes("ISO-8859-1"));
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
               case 0 -> 57;
               case 1 -> 42;
               case 2 -> 11;
               case 3 -> 55;
               case 4 -> 33;
               case 5 -> 2;
               case 6 -> 53;
               case 7 -> 16;
               case 8 -> 45;
               case 9 -> 36;
               case 10 -> 59;
               case 11 -> 1;
               case 12 -> 34;
               case 13 -> 12;
               case 14 -> 63;
               case 15 -> 62;
               case 16 -> 32;
               case 17 -> 8;
               case 18 -> 3;
               case 19 -> 54;
               case 20 -> 25;
               case 21 -> 21;
               case 22 -> 14;
               case 23 -> 43;
               case 24 -> 24;
               case 25 -> 22;
               case 26 -> 23;
               case 27 -> 52;
               case 28 -> 17;
               case 29 -> 49;
               case 30 -> 10;
               case 31 -> 9;
               case 32 -> 47;
               case 33 -> 37;
               case 34 -> 0;
               case 35 -> 38;
               case 36 -> 40;
               case 37 -> 19;
               case 38 -> 4;
               case 39 -> 30;
               case 40 -> 60;
               case 41 -> 56;
               case 42 -> 13;
               case 43 -> 44;
               case 44 -> 58;
               case 45 -> 20;
               case 46 -> 6;
               case 47 -> 29;
               case 48 -> 18;
               case 49 -> 46;
               case 50 -> 41;
               case 51 -> 5;
               case 52 -> 26;
               case 53 -> 35;
               case 54 -> 61;
               case 55 -> 7;
               case 56 -> 31;
               case 57 -> 28;
               case 58 -> 51;
               case 59 -> 50;
               case 60 -> 27;
               case 61 -> 39;
               case 62 -> 15;
               default -> 48;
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
      c[0] = "gsk<\t1y{qsh4y{r3F(";
      c[1] = ".)0%\u0018_0!*jP_*+2-YDj\u001b34FF--4";
      c[2] = "|>\u0012}D\u0012w1\u00032%\u001c|:\u0007h";
      c[3] = "me\u0015vXMq\u007f\u0017*BYa|\\;FQgy\u0006vCUr{\\ȹ";
      c[4] = "\u0000RKadG\u0000R\\=hH\u001a\u0019\\#h]\u001dh\u000e}0\u0017";
      c[5] = int.class;
      d[5] = "java/lang/Integer";
      c[6] = void.class;
      d[6] = "java/lang/Void";
      c[7] = "/-l[\u0016Q1%v\u0014wF/)yNK";
      c[8] = "N?\u000b:,:R%\tf6.B&Bw2&D#\u0018:7\"Q!Bμ";
      c[9] = "+J\u001b>3w E\nqTu5N\n:o";
      c[10] = "\u0001\u001d-I\u0003(\u001f\u00157\u0006K(\u0005\u001f/AB3E:.FN)\u0002\u00135";
      c[11] = "ku\u0002IC=wo\u0000\u0015Y)glK\u0004]!ai\u0011IX%tkK̗";
      c[12] = "!a6V1(={4\n+<-x\u007f\u001b/4+}%V\"-'=\"\u001d7)'}6V\u00002\"|#+&):z?\u001f";
      c[13] = ")\u000br\t{K\"\u0004cF\u0006S1\u0003j\u000f";
      c[14] = "&\u0012\u00150`mS2\u001e?q\"2<\u00154uxF";
      c[15] = "#vZr$O?lX.>[/o\u0013?9H)*N9\"N%jZr\u001aS?pn9\"N%jZ";
      c[16] = "Nmv\u0016\r\u0002RwtJ\u0017\u0016Bt?[\u0010\u0005D1tN\u001a\u0019U1bM\u001d\u0004BmxZ\u001aYrjsK\u001c\u0005H}tJ=\u0016Rz";
      c[17] = "%jG\u000f\u0005&9pES\u001f2)s\u000eB\u001b:/vT\u000f\u0016##6SD\u0003'#vG\u000f2=>qTX#*:}lH\u0004'\u0019}TU\u001e=-";
      c[18] = "7\"$\u000fcHv'h1g\u0002D=\"\\O\u0015uY#_g\tn)!^qx090\f}\u0000c';@\u0000";
      c[19] = "\u0004\u001fNZ\u0019U\u0005N\u0010V}P\\\b~B\u0019LWt\u001bIFC\u0005\u0006J\u0015BU:";
      c[20] = "XiS\u0002?XYj]\u0019Rղb+\u0017\u0002)M\u001b`P\u0015=<Yr\u0014\u0000mN\b.\u0010\u0016R\u0000\u000f}\u0012J*]\\lWr";
      c[21] = "1zUr\u0002p4>^yax`}O\"\u001boKcT\u0005\u001cfi\u0004\u000b#\b?p|X=\u0003s\r=R*\\\u007funL!\u0010\u0002";
      c[22] = "\rN!OrELKmqt\u001cK5cOk\u0010QW8\u0000|\u00123\u000b'\f/\u0016\u0003J\"@\u0011";
      c[23] = ";*P\u0001t6ih\u0005\u0016\u0017ҿ\u000b%\rSywni_\u0005q";
      c[24] = "e'DG[h\"z\u0000Fgǣ[&\u0006\u0003\u0017a?'\u0005\r\f";
      c[25] = "\u0004{\u0010sq\u000e\b%\u000b \u001b\u0002R`\u000b+gl\u0004{\u0010sq\u000e\b%\u000b \u001b\u0005\ru\u0016=j\u0003\rf\u000bB*\rK+\u0004 &SPxn";
      c[26] = "8\u0011W=2B9\u0012Y&_ȝ\u0002X\u0014s6Ey\nV&!";
      c[27] = "b\u0002\u0016XF'5\u0019\u0010\u000f<sf\u001eeRGdo\u000bXh@fj\u0004F3\r}uSCQ\u0001#n\u0000)";
      c[28] = "O73\u0005\u0005\u0017Ime\u000by[%:m\u0012H\u001dG63\t\u001bw\u0014jr]\u0013\u0015\u00184i\u000ey";
      c[29] = "Z|``ZPX) ze\u0007\\?\u001dz\b\r\\%,R\u0004\u0013I'9o#\u0001T.P%]\u0018J2)n\u001a\u000f^Ca\u007f\u001bY[!m!\u0000\n1";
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
               var12 = b(150315207177598L, 0L);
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
               var23 = b(150315207177598L, 0L);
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
               var23 = b(150315207177598L, 0L);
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
         if (var8 != 'q' && var8 != 197 && var8 != 'o' && var8 != 'O') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 223) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'W') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'q') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 197) {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_DE2A5E" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
