package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.command.arg.ItemReference;
import org.rusherhack.core.serialize.TextSerializable;
import org.rusherhack.local.LocalAccess;

public final class C_3EA385 implements TextSerializable {
   private List<String> ő;
   private static final long a = C_D10D50.a(-9169696799022288758L, 3921392784510578169L, MethodHandles.lookup().lookupClass()).a(17754823396614L);
   private static final Object[] b = new Object[36];
   private static final String[] c = new String[36];

   public String Ģ() {
      long var1 = a ^ 115597093494630L;
      long var10000 = 7291683149179348094L;
      String var9 = Module_A8CD24.i();
      StringBuilder var4 = new StringBuilder();
      String var3 = var9;
      long var10001 = 7291981809165273657L;
      var10001 = 7291575088493214252L;
      Iterator var8;
      Iterator var10 = var8 = this.ő.iterator();

      while (true) {
         label21: {
            try {
               var10001 = 7295592564751776505L;
               if (var10.hasNext()) {
                  var10001 = 7291656350278748623L;
                  var11 = (String)var8.next();
                  if (var3 != null) {
                     break;
                  }
                  break label21;
               }
            } catch (class_151 var7) {
               var10001 = 7291841449570083420L;
               throw a(var7);
            }

            var10001 = 7292112393305095495L;
            var11 = var4.toString();
            break;
         }

         String var6 = var11;
         var10 = var8;
         long var10003 = 7291444699788470480L;
         StringBuilder var17 = var4.append(var6);
         var10003 = 7291500812390611963L;
         String var10002 = "|";
         var10003 = 7291444699788470480L;
         var17.append(var10002);
      }

      return var11;
   }

   public void Ɯ(String... var1) {
      long var2 = a ^ 97820075961195L;
      long var10001 = -7980551132244541900L;
      List var6 = this.ő;
      List var7 = a<"þ">(var1, -7981330162483788253L, var2);
      long var10002 = -7984244909211815710L;
      var6.addAll(var7);
   }

   public C_3EA385() {
      long var1 = a ^ 58813883418680L;
      super();
      ArrayList var10001 = new ArrayList();
      long var10002 = -5590077038637032089L;
      this.ő = var10001;
   }

   public List<String> ӑ() {
      long var1 = a ^ 18796870451266L;
      long var10003 = -426105935252908771L;
      ArrayList var4;
      ArrayList var10000 = var4 = new ArrayList<>(this.ő);
      Predicate var10001 = String::isBlank;
      long var10002 = -426076676264909515L;
      var10000.removeIf(var10001);
      return var4;
   }

   public boolean Қ(String var1) {
      long var2 = a ^ 37850179832458L;
      long var10004 = -5702091920283541547L;
      var10004 = -5705035300459397320L;
      this.ő.clear();
      long var10003 = -5704988189638853043L;
      String var10002 = "\u0019";
      var10004 = -5702610609357743340L;
      String var10001 = var1.replace(var10002, "");
      var10003 = -5702447640341090793L;
      var10002 = ItemReference.$("|");
      var10003 = -5701661390168722869L;
      String[] var5 = var10001.split(var10002);
      long var8 = -5702091920283541547L;
      List var7 = this.ő;
      List var9 = a<"þ">(var5, -5702150752283383870L, var2);
      long var11 = -5705153537926606589L;
      var7.addAll(var9);
      int var12 = 5 >> 2;
      return (boolean)(5 >> 2);
   }

   static {
      a();
   }

   private static class_151 a(class_151 var0) {
      return var0;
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
               case 0 -> 57;
               case 1 -> 35;
               case 2 -> 49;
               case 3 -> 30;
               case 4 -> 62;
               case 5 -> 26;
               case 6 -> 14;
               case 7 -> 24;
               case 8 -> 3;
               case 9 -> 27;
               case 10 -> 18;
               case 11 -> 32;
               case 12 -> 51;
               case 13 -> 5;
               case 14 -> 40;
               case 15 -> 17;
               case 16 -> 29;
               case 17 -> 34;
               case 18 -> 12;
               case 19 -> 48;
               case 20 -> 8;
               case 21 -> 44;
               case 22 -> 58;
               case 23 -> 16;
               case 24 -> 20;
               case 25 -> 21;
               case 26 -> 22;
               case 27 -> 54;
               case 28 -> 63;
               case 29 -> 47;
               case 30 -> 43;
               case 31 -> 41;
               case 32 -> 19;
               case 33 -> 7;
               case 34 -> 38;
               case 35 -> 36;
               case 36 -> 45;
               case 37 -> 42;
               case 38 -> 37;
               case 39 -> 0;
               case 40 -> 56;
               case 41 -> 10;
               case 42 -> 55;
               case 43 -> 23;
               case 44 -> 39;
               case 45 -> 50;
               case 46 -> 52;
               case 47 -> 13;
               case 48 -> 6;
               case 49 -> 2;
               case 50 -> 33;
               case 51 -> 11;
               case 52 -> 60;
               case 53 -> 25;
               case 54 -> 1;
               case 55 -> 59;
               case 56 -> 46;
               case 57 -> 9;
               case 58 -> 53;
               case 59 -> 28;
               case 60 -> 4;
               case 61 -> 31;
               case 62 -> 15;
               default -> 61;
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
      b[0] = "46/)`9(,-uz-8/fd~%>*<){!+(fԀ";
      b[1] = "s>/A\u0003fm65\u000eazj+";
      b[2] = "y#ms\f=g+w<c:a#ba";
      b[3] = "!b\b\u0015\u0006\bTB\u0003\u001a\u0017G5L\b\u0011\u0013\u001dA";
      b[4] = "R*\u001a +{L\"\u0000oFaT'\t\"qgW%";
      b[5] = boolean.class;
      c[5] = "java/lang/Boolean";
      b[6] = "f@Lt\u0000fmO];}~~HTr";
      b[7] = "\u001beM\"\u0002q\u0005mWmJq\u001fgO*Cj_TI&Hm\u0012eO&";
      b[8] = "Fy\u001e\u000b2\u007fMv\u000fDOg^q\u0006\r^fEt\f\u000fn";
      b[9] = "E<\u0012\u0007=\u001bY&\u0010['\u000fI%[J#\u0007O \u0001\u0007&\u0003Z\"[Ȁ";
      b[10] = "R\u000f\u0014S\u0010\u0011L\u0007\u000e\u001cw\u0010]\u001c\u0003FQ\u0016";
      b[11] = "pR\u000f]9}{]\u001e\u0012XspV\u001aH";
      b[12] = "\u000e2u\u00064\u0013\u000e2bZ8\u001c\u0014ybD8\t\u0013\b0\u001dh";
      b[13] = "r\u0012\u007fB>sn\b}\u001e$g~\u000b6\u000f ox\u000elB-vtN~\t-rh\u0012}B/ip\ry\u0002((|\u0012\u007fB\u0005rx\rJ\t*co\u0005v\u000f)";
      b[14] = "Iw2\u000bt\r<W9\u0004eBAO*\u0003l\u000b)";
      b[15] = "ZxOLBWQw^\u0003/SQkjH\u001dNUwZH";
      b[16] = void.class;
      c[16] = "java/lang/Void";
      b[17] = "$6DWE\b8,F\u000b_\u001c(/\r\u001a[\u0014.*WWV\r\"jV\u0010\u00198'!N\u001cY\t\t%P\u001c";
      b[18] = "j\u0011m}\u000e\n(\u0019~qi\u001f.Da1iXgM0*\u0007\u001ao^<MX\u00194Q~.\u0003\u0000-O\u0000";
      b[19] = "|FU'p\fvL\u0013[ĥ4{FGkhZ9NTg\u000f";
      b[20] = "<x{\\.96r= Ĉ\u0001>pv\u001bh9ep9R";
      b[21] = "\u000eo@\b5\\Uo\u000fA\f\u001eZ3UMa%YV\u000fYs\u0015Ol\u000eLiT7mWLo^\\8\b^}d";
      b[22] = "S\\\u0016\u0010vl\u0002\u0003\u0006T\u0011-\n<\u0004Wp7\u0002gD\u001c|a\n\t\u0006\u0014omm";
      b[23] = "rPyX%.xZ?$ӈ\u0016uPk\u0014=x7Xx\u0018Z-,\u001ee\u001e1xs\fw$";
      b[24] = ";:Un\u0017\u001b>2_boG\u0005d^h_Ak&V{S&";
      b[25] = "Sx;L\u001f=\u001e7i\u0011!&\u00019~-\u001e?V'~WA)U$\u0002";
      b[26] = "J-+O+\t@'m3=1A|6To\u000b\rle\u000fT\u0001\u0011~3\bnM\u0001-h3";
      b[27] = "2nu.o\u0000rwg$\u0005\u0019pOz2yp14x.5Mww%\"\u0005I2y p=\u001226iI";
      b[28] = "P\u001c81\u0012|\u0001C(uu(\u0016_;j\u0019AR\u0016;<\u0012/\u0010\u001e(0u\u007fUIkkH.\nY/\f";
      b[29] = "R$\u000e>N\u007f\u0010,\u001d2)k\u0003m\u0007gB|n|\u001e|BwSk^\u007fN\u0011\u0007h\u0011eO,\u0010(\u0012i)-_xSiGoWk_\u000e";
      b[30] = "}_.W\u0006$&_a\u001e?}8\u000b&\u0005C{>fc]\u0006}z\u001b.\u0012T D";
      b[31] = "o/6\rKK.)w\u001c&\u0019^vv\u0011\u0016R04~\u0002\u001a5b{*LA[ s9@&";
      b[32] = "ZtM2\u0018\u000e\u0001t\u0002{!_\u000f!vmE6Y0P`\u0011W\u001e2Oe!\r\u00062\\3JXY N\t";
      b[33] = "Mk@\u0003\u0014D\u0000$\u0012^*Y\u001b!?\u000fZEra\u001c\u001dI\u0003\u00194C\u000f[9";
      b[34] = "?sS\rH\rds\u001cDq^b'HLq_`2\u001fD\u001e\u000f;.J6";
      b[35] = "xudk\u0017\u000e\"4%,gL\u0013xj~W\u0007}:bm[`/u6#\u0000\u000em}%/g";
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
               var12 = b(801386393455634L, 0L);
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
               var23 = b(801386393455634L, 0L);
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
               var23 = b(801386393455634L, 0L);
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
         if (var8 != 'q' && var8 != 'b' && var8 != 224 && var8 != 't') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 221) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 254) {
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
            } else if (var8 == 'b') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 224) {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_3EA385" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
