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
import net.minecraft.class_1792;
import org.rusherhack.client.api.feature.command.arg.ItemReference;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class C_505E56 extends AbstractCommand {
   private static final long a = C_D10D50.a(-5279569278660439651L, 405174093313440349L, MethodHandles.lookup().lookupClass()).a(151414375071761L);
   private static final String b;
   private static final Object[] c = new Object[32];
   private static final String[] d = new String[32];

   @CommandExecutor
   @CommandExecutor$Argument({"item", "color"})
   public String ѥ(ItemReference var1, Optional<Color> var2) {
      long var3 = a ^ 127296834669214L;
      C_505E56 var5 = this;
      long var10002 = 8726212056583820029L;
      String var11 = var1.description();
      long var10001 = 8726441040368372722L;
      class_1792[] var7;
      int var6 = (var7 = var1.items()).length;
      int var12 = 5 >> 3;
      boolean var22 = true;

      for (int var10 = var12; var12 < var6; var12 = var10) {
         class_1792 var8 = var7[var10];
         Function var16 = Color::getRGB;
         var10002 = 8726047388144632879L;
         Optional var13 = var2.map(var16);
         var10002 = 8725724469151980635L;
         var10002 = 8725928014041548839L;
         var10002 = 8726134738476088216L;
         long var10003 = 8726351548124203966L;
         Supplier var17 = var5.ɱ.k.Ӻ::getValueRGB;
         var10002 = 8726843070220948521L;
         Integer var14 = (Integer)var13.orElseGet(var17);
         var10001 = 8726528855397027926L;
         int var9 = var14;
         var10001 = 8725724469151980635L;
         var10++;
         a<"è">(var5.ɱ, var8, var9, 8726371580963688271L, var3);
      }

      var10001 = 8725981964542393824L;
      String var15 = Timer.$(b);
      int var28 = 1;
      Object[] var21 = new Object[2];
      var28 = (boolean)1;
      var28 = 5 >> 3;
      int var10005 = 1;
      var21[var28] = var11;
      var28 = 4 ^ 5;
      var10005 = 4 ^ 5;
      long var33 = 8725724469151980635L;
      long var34 = 8725860847896532809L;
      var21[var28] = var5.ɱ.getDisplayString();
      return a<"P">(var15, var21, 8726226131200927575L, var3);
   }

   public C_505E56(C_FBA8B8 var1, AbstractCommand var2, String var3, String var4) {
      super(var2, var3, var4);
      this.ɱ = var1;
   }

   static {
      a();
      long var0 = a ^ 59494893628938L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("®¡\u008aq\u001d´Ã\u0017¡ÿ\u0093¹!\u0091XW\u007f;`W;·\u0085~±aæ0ÞJ¯c".getBytes("ISO-8859-1"));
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
               case 0 -> 32;
               case 1 -> 34;
               case 2 -> 62;
               case 3 -> 10;
               case 4 -> 7;
               case 5 -> 9;
               case 6 -> 20;
               case 7 -> 51;
               case 8 -> 13;
               case 9 -> 29;
               case 10 -> 30;
               case 11 -> 24;
               case 12 -> 54;
               case 13 -> 53;
               case 14 -> 63;
               case 15 -> 2;
               case 16 -> 33;
               case 17 -> 39;
               case 18 -> 23;
               case 19 -> 49;
               case 20 -> 50;
               case 21 -> 25;
               case 22 -> 46;
               case 23 -> 11;
               case 24 -> 1;
               case 25 -> 31;
               case 26 -> 38;
               case 27 -> 21;
               case 28 -> 59;
               case 29 -> 8;
               case 30 -> 47;
               case 31 -> 6;
               case 32 -> 58;
               case 33 -> 55;
               case 34 -> 27;
               case 35 -> 5;
               case 36 -> 45;
               case 37 -> 15;
               case 38 -> 56;
               case 39 -> 43;
               case 40 -> 28;
               case 41 -> 61;
               case 42 -> 41;
               case 43 -> 35;
               case 44 -> 14;
               case 45 -> 4;
               case 46 -> 42;
               case 47 -> 26;
               case 48 -> 22;
               case 49 -> 37;
               case 50 -> 17;
               case 51 -> 16;
               case 52 -> 60;
               case 53 -> 40;
               case 54 -> 18;
               case 55 -> 0;
               case 56 -> 44;
               case 57 -> 48;
               case 58 -> 3;
               case 59 -> 36;
               case 60 -> 12;
               case 61 -> 19;
               case 62 -> 57;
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

            d[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      c[0] = "Q\bJ\u001e{[O\u0000PQ\u001a^O\u0000S\u00114B";
      c[1] = "Y\f,SZcG\u00046\u001c\u0012c]\u000e.[\u001bx\u001d>/B\u0004zZ\b(";
      c[2] = "&MrA\\?-Bc\u000e=1&IgT";
      c[3] = "\u0007\u0015F\t:'\u0019\u001d\\F[0\u0007\u0011S\u001cg";
      c[4] = "V2YK\u0011:J([\u0017\u000b.Z+\u0010\u0006\u000f&\\.JK\n\"I,\u0010˂";
      c[5] = "'\r\u001b7_\t'\r\fkS\u0006=F\fuS\u0013:7^.\u000bR";
      c[6] = int.class;
      d[6] = "java/lang/Integer";
      c[7] = void.class;
      d[7] = "java/lang/Void";
      c[8] = "vS!\u0017Q\u001ajI#KK\u000ezJhZO\u0006|O2\u0017B\u001fp\u000f \\B\u001blS#\u0017@\u0000tL'WGAxS!\u0017j\u001b|L\u0014\\E\nkD(ZF";
      c[9] = "b}3HxHTX3Ho\u0014XW)\u0003o\nXB.r=Q\u0000\u0003f";
      c[10] = "\\Km2r\u001bWD|}\u0015\u0019BO|6.";
      c[11] = "I\"\u0001#YNW*\u001bl\u0011NM \u0003+\u0018U\r\u0005\u0002,\u0014OJ,\u0019";
      c[12] = "bt&A\u0010!~n$\u001d\n5nmo\f\u000e=hh5A\u000b9}jo̟";
      c[13] = "S$\u0002\u0000[zO>\u0000\\An_=KMEfY8\u0011\u0000H\u007fUx\u0016K]{U8\u0002\u0000j`P9\u0017}L{H?\u000bI";
      c[14] = "e.\u0007BE4n!\u0016\r8,}&\u001fD";
      c[15] = "gk\r\u00116\u001a\u0012K\u0006\u001e'UsE\r\u0015#\u000f\u0007";
      c[16] = "\u0004:V\tf\u0002\u0018 TU|\u0016\b#\u001fDx\u001e\u000e&E\t}\u001a\u001b$\u001fʢ";
      c[17] = "JS\u0002#`\u001fVI\u0000\u007fz\u000bFJKn}\u0018@\u000f\u0016hf\u001eLO\u0002#^\u0003VU6hf\u001eLO\u0002";
      c[18] = "J\f\u0014Q^tV\u0016\u0016\rD`F\u0015]\u001cCs@P\u0006\u000bEmVP'\u0016AdW";
      c[19] = "\"me2\u0015o:unLIp\tcu!ag8\u00077w\\0?u4v\u0016nD>q!\u001ei)`2.G\n";
      c[20] = "N\u001eIR\u0010eEBI\u0014km\u0019V\r\b\u0011z2H\u0016/\u0016s\u0010/I\u0016\u0006'\u0017B\u0017U\t~t\u0016\u000f\u0004[t\u0019HL\u000b\u0002\u0017";
      c[21] = "\"eDT>AitJ\u001e]ɗ\u0018%]\u000b1\u0000w\u007f]\u001f,1$sZ^3VjbYY]\f&#_\ng\u0001d`Sd";
      c[22] = "}{iC\u000f\u0007)|nKh\u0001<il[h^<g0L\u0006Zz9p ";
      c[23] = "~\u001d%b6?$\u00170~Z '\u0002\u0015w><,~ws:{/\u00199b9|A";
      c[24] = "\u0013\u001drN^N\u000b\u0005y0\u0000B\rw&L\u001e\u001a\u0015\f{\b\u0000Uu\u0011s[\u001b\u0010\u0010\tkPe";
      c[25] = "e\u0017hK9>e\u0002k\u0010BҶUJ<\u0013!5>Dz\u0016|";
      c[26] = "\u001eCwOR'JDpG5,NG|VT8_]pJ5q\\\u0002kM\n{SYk,";
      c[27] = "\u0015Y\u001b@E\u000f\u001fV@@$^C\\@UX0\u0015Y\u001b@E\u000f\u001fV@@$YVK\u001d\f\u0015I\u0019V\\<\u0015O\u001aZD\u0003\u001f@AZ%";
      c[28] = "p\u0016\u00196\u001cE~\u0005\u0012= ɓ\u001aA\u000e:\u0010Ij\n\u001f4Z";
      c[29] = "kiM)OU~lN*%@m-e)^Wd8X\u0013YUa7FH\u0014P>-Hw\u001e_e-)";
      c[30] = "L \u001a\u0001#f\u00071\u0014K@uvk\b^!m\fk\u001d]z";
      c[31] = "5\b0\u0019\u00019d\u0006~\u001cm\u007f^Z1Y\u00112aP>\u0002\u0011So\u0014p\u001b\fle\u001b+\u001bm";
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
               var12 = b(192951220226806L, 0L);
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
               var23 = b(192951220226806L, 0L);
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
               var23 = b(192951220226806L, 0L);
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
         if (var8 != 241 && var8 != 'L' && var8 != 'E' && var8 != 245) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 232) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'P') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 241) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'L') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'E') {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_505E56" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
