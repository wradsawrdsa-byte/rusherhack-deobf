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
import net.minecraft.class_2561;
import net.minecraft.class_5250;
import org.rusherhack.client.api.events.client.chat.EventAddChat;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.render.C_1DE792;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.local.LocalAccess;

public final class Module_EE8105 extends ToggleableModule {
   private static final long a = C_D10D50.a(8022541539943009841L, -134260734612851660L, MethodHandles.lookup().lookupClass()).a(157602302365990L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[23];
   private static final String[] g = new String[23];

   public Module_EE8105() {
      long var1 = a ^ 19087643497682L;
      short var10001 = 18551;
      long var10002 = 2550181980450701171L ^ var1;
      String var3 = C_78E698.ġ("NZlFN]a]\\u007FA");
      short var4 = 15209;
      long var10003 = 2643469752569744492L ^ var1;
      String var5 = C_1DE792.Ǥ("Shows chat colors in chat clientside");
      var10003 = 2916713579686591887L;
      super(var3, var5, ModuleCategory.CHAT);
   }

   @Subscribe
   private void Þ(EventAddChat var1) {
      long var2 = a ^ 78317709367568L;
      long var10001 = -1891634852848170695L;
      class_2561 var10000 = var1.getChatComponent();
      var10001 = -1891957550398700191L;
      String var6;
      String var7 = var6 = var10000.getString();

      try {
         long var10002 = -1891575181386036773L;
         String var10 = C_78E698.ġ("!");
         var10002 = -1891669722571290144L;
         if (var7.contains(var10)) {
            long var10003 = -1892023315909081451L;
            String var14 = C_1DE792.Ǥ("\u0013");
            long var10004 = -1893520428679234347L;
            String var11 = var6.replace(var14, "§");
            var10002 = -1893562189750673436L;
            class_5250 var12 = class_2561.method_43470(var11);
            var10002 = -1891902355574092463L;
            var1.setChatComponent((class_2561)var12);
         }
      } catch (class_151 var5) {
         var10001 = -1891788930057290563L;
         throw a(var5);
      }
   }

   static {
      b();
      long var0 = a ^ 117694585538701L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[2];
      int var7 = 0;
      String var6 = "Õúd@h·L\u008c{ÄæÄ\u009fCËXåR¹\u0083\u0003pâÚi\u001f6æ\u000f#JÜ@TÓ¥ùg\u0017Âã¢\\UÙ<@58\u009dLx\u000bý7ÅùA\u0090m_ûE³EYý0í\u0002¼©èÙPV\u0014'Û\u0019]\u0089AÉ¯^Å\u008d×9ðrÝ\u0094v\u008er";
      int var8 = "Õúd@h·L\u008c{ÄæÄ\u009fCËXåR¹\u0083\u0003pâÚi\u001f6æ\u000f#JÜ@TÓ¥ùg\u0017Âã¢\\UÙ<@58\u009dLx\u000bý7ÅùA\u0090m_ûE³EYý0í\u0002¼©èÙPV\u0014'Û\u0019]\u0089AÉ¯^Å\u008d×9ðrÝ\u0094v\u008er"
         .length();
      char var5 = ' ';
      int var4 = -1;

      while (true) {
         byte[] var10 = var2.doFinal(var6.substring(++var4, var4 + var5).getBytes("ISO-8859-1"));
         String var13 = a(var10).intern();
         byte var10001 = -1;
         var9[var7++] = var13;
         if ((var4 += var5) >= var8) {
            b = var9;
            c = new String[2];
            return;
         }

         var5 = var6.charAt(var4);
      }
   }

   private static class_151 a(class_151 var0) {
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

   private static String c(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 24445;
      if (c[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])e.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               e.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/Module_EE8105", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = b[var5].getBytes("ISO-8859-1");
         c[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return c[var5];
   }

   private static Object c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = c(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/Module_EE8105" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int C(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (g[var4] != null) {
         return var4;
      } else {
         Object var5 = f[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 30;
               case 1 -> 62;
               case 2 -> 24;
               case 3 -> 45;
               case 4 -> 11;
               case 5 -> 21;
               case 6 -> 49;
               case 7 -> 29;
               case 8 -> 23;
               case 9 -> 18;
               case 10 -> 22;
               case 11 -> 56;
               case 12 -> 25;
               case 13 -> 59;
               case 14 -> 31;
               case 15 -> 50;
               case 16 -> 44;
               case 17 -> 63;
               case 18 -> 10;
               case 19 -> 57;
               case 20 -> 58;
               case 21 -> 46;
               case 22 -> 12;
               case 23 -> 55;
               case 24 -> 48;
               case 25 -> 20;
               case 26 -> 34;
               case 27 -> 7;
               case 28 -> 26;
               case 29 -> 36;
               case 30 -> 3;
               case 31 -> 60;
               case 32 -> 42;
               case 33 -> 19;
               case 34 -> 39;
               case 35 -> 38;
               case 36 -> 15;
               case 37 -> 14;
               case 38 -> 8;
               case 39 -> 28;
               case 40 -> 2;
               case 41 -> 13;
               case 42 -> 41;
               case 43 -> 9;
               case 44 -> 37;
               case 45 -> 0;
               case 46 -> 61;
               case 47 -> 4;
               case 48 -> 6;
               case 49 -> 16;
               case 50 -> 35;
               case 51 -> 5;
               case 52 -> 27;
               case 53 -> 40;
               case 54 -> 47;
               case 55 -> 32;
               case 56 -> 17;
               case 57 -> 33;
               case 58 -> 51;
               case 59 -> 52;
               case 60 -> 53;
               case 61 -> 1;
               case 62 -> 54;
               default -> 43;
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

            g[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      f[0] = "r\u000ebvp)n\u0014`*j=~\u0017+;n5x\u0012qvc,tR`.g2i\u000f+;n5x\u0012qva4|\b+\u001dt9s\bD<f\u001fu\u001dq";
      f[1] = "o!Vl\\^o!A0PQujA.PDr\u001b\u0010w\u0007\u0006";
      f[2] = "vIRz\u0017\u0015jSP&\r\u0001zP\u001b7\t\t|UAz\f\riW\u001b&\u0000\u000e}^GzՄ";
      f[3] = "~\u0013e>QBu\u001ctq,Zf\u001b}8";
      f[4] = void.class;
      g[4] = "java/lang/Void";
      f[5] = "~P.K:\u0019~P9\u00176\u0016d\u001b9\t6\u0003cjoWb@";
      f[6] = "\u0006\u0014r\t\u0005o\r\u001bcFhk\r\u0007W\rZv\t\u001bg\r";
      f[7] = "\u0019X@\u0017\t\u001c\u0005BBK\u0013\b\u0015A\tZ\u0017\u0000\u0013DS\u0017\u0012\u0004\u0006F\tǙ";
      f[8] = "[i;^\u001e\n[i,\u0002\u0012\u0005A\",\u001c\u0012\u0010FS~EB";
      f[9] = boolean.class;
      g[9] = "java/lang/Boolean";
      f[10] = "c\u001cUsb\u0017\u007f\u0006W/x\u0003o\u0005\u001c>|\u000bi\u0000Fsy\u000f|\u0002\u001cġ";
      f[11] = "-)c[C~13a\u0007Yj!0*\u0016]b'5p[P{+ub\u0010P\u007f7)a[\\d&.h\u0010\u001fF-?q\u0019TH#/a\u0012^y;";
      f[12] = "@\u0011Y\u0002x9K\u001eHM\u00197@\u0015L\u0017";
      f[13] = "nlVX=6=3\fJ\u0001\u0017\u001e\u001bh51b<?\b_b=f-";
      f[14] = "\u0013n'+\u0011/V=74|2G.63\u0010\u0000\u0016ijkDW\u0010?:1\u000eg\u0017b-)|lU\"<kL.\u0013mhT";
      f[15] = "q*i!hvvw~9\u001a<&?a-q+K{4|{~r|<~{Fwv=%\"\u007fp~?%\u001a|&+`6*{{<xD";
      f[16] = ")G'\u0014n\rd\u0013pL\u001c\t\u0014EzNvYm\u0002g\\-`)\u001bzG%\u0019n\u0006h\u001c\u001c";
      f[17] = "\u001c'07Dy\u001bz'/6\"A, ;W/]J`c\u000e(\u001esgk\f(&t==M;_#5h\nI";
      f[18] = "Zr>dxB[q=\u0006-\u0016CZbo>0Xtza$\u0016Ym\u0002?~\n@|zz-\u001a_\u0011";
      f[19] = "N8'\u0003 d\u000f<xQ@űq?)R%*A8tE=XKh([2hL5?C@";
      f[20] = "Vbl*m\u0011\u000fyj\"\u0006ƒo n-c\f_'3:{~Uwo$tNR*x<\u0006";
      f[21] = "^\u0018\t\u0002zH\u001bK\u0019\u001d\u0017_\nX#\u0001mQ\u0001KxGz\\\u0002VH@'K\u001a$";
      f[22] = ".h\"Y\u0007\u007f/k!;F+7@~RA\r,nf\\[+-w\u001e\u0002\u000174ffGR'+\u000b$KOz33 \u0002\u0006vK";
   }

   private static Class D(long var0, long var2) {
      Class var5 = null;
      int var4 = C(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4]);
            f[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field o(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field p(Class var0, String var1, Class var2) {
      Field var3 = o(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = p(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field E(long var0, long var2) {
      int var4 = C(var0, var2);
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = g[var4];
         int var7 = var6.indexOf(8);
         Class var8 = D(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = D(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = o(var12, var10, var11);
            if (var13 != null) {
               f[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = p(var14[var15], var10, var11);
                  if (var13 != null) {
                     f[var4] = var13;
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
               var12 = D(860616344732034L, 0L);
            }
         }
      }
   }

   private static Method o(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method p(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = o(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = p(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method F(long var0, long var2) {
      int var4 = C(var0, var2);
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = g[var4];
         int var7 = var6.indexOf(8);
         Class var8 = D(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = D(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = o(var23, var10, var15, var13, var14);
            if (var26 != null) {
               f[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = D(860616344732034L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = p(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     f[var4] = var19;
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
               var23 = D(860616344732034L, 0L);
            }
         }
      }
   }

   private static MethodHandle h(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 170 && var8 != 'S' && var8 != 255 && var8 != 207) {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 246) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 248) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 170) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'S') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 255) {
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

   private static Object h(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = h(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("h".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/Module_EE8105" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
