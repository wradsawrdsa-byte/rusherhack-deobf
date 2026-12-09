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
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.events.game.render.C_DBF8AA;
import org.rusherhack.client.impl.render.C_1DE792;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Module_B954EF extends ToggleableModule {
   public final NumberSetting<Double> Ѱ;
   private static final long a = C_D10D50.a(2599711835394030774L, -5976859957944321139L, MethodHandles.lookup().lookupClass()).a(72098934039288L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[24];
   private static final String[] g = new String[24];

   public Module_B954EF() {
      long var1 = a ^ 42946229562803L;
      int var10001 = 4 ^ 5;
      short var10004 = 2342;
      long var10005 = 3075533613795947895L ^ var1;
      String var7 = C_1DE792.Ǥ("VmesChit");
      short var8 = 17849;
      long var10006 = 402576354698787307L ^ var1;
      var10006 = 3743520772453161628L;
      super(var7, "Ignores block collision for the camera in third person", ModuleCategory.RENDER);
      short var9 = 15751;
      var10006 = 6647534710978675159L ^ var1;
      var10006 = 3744127546060828586L;
      String var10 = C_1DE792.Ǥ("<enc:7d518749>");
      long var10007 = 3743710785592861003L;
      Double var17 = 4.0;
      long var10008 = 3743710785592861003L;
      Double var18 = 1.0;
      long var10009 = 3743710785592861003L;
      NumberSetting var10003 = new NumberSetting<>(var10, var17, var18, 20.0);
      var10005 = 3743611431518783786L;
      this.Ѱ = var10003.incremental(0.1);
      boolean var4 = true;
      Setting[] var3 = new Setting[var10001];
      boolean var5 = true;
      int var6 = 3 ^ 3;
      boolean var12 = true;
      var10005 = 3743902121302105655L;
      var3[var6] = this.Ѱ;
      d<"h">(this, var3, 3743889829985211841L, var1);
   }

   @Override
   public String getMetadata() {
      long var1 = a ^ 1669206375979L;
      long var10001 = 2336565216176311727L;
      var10001 = 2336672976964108439L;
      Object var10000 = this.Ѱ.getValue();
      var10001 = 2336257728216888342L;
      return String.valueOf(var10000);
   }

   @Subscribe(
      priority = 999
   )
   private void Ȇ(C_DBF8AA var1) {
      long var2 = a ^ 7640876393770L;
      long var10001 = -329850358988548434L;
      var10001 = -329747082129073258L;
      Double var8 = this.Ѱ.getValue();
      var10001 = -329788151926822894L;
      double var4 = var8;
      float var11 = (float)var4;
      long var10002 = -329402070332505702L;
      var1.Ξ(var11);
   }

   static {
      b();
      long var0 = a ^ 94984686423665L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[3];
      int var7 = 0;
      String var6 = "Å\u008cÚNï\u008ck\u008fxº\u0086è\u0095¹\u0084láÚ\u0080Ø\u0089c0©ô\u009a\u0001eEÚn@ j\u0087-@\u0017û°\u0091p\u0096ÆD¶\u00adu6\r'üÙÑ7q\u000f\u0092|SW`^ÖuX\u0090Ñs}s\u0089êÖª!\u0096íXÉDÜÐvª±à\u007f\u009d¬ú6?Àâ\u0087`JºéÚ=¨ük¯ñ\u008d\u00ad\u0082{1â¾a\u0084\u0089ôÔ\u009fÐTaà³zà®òQ\u0005ü\u0000¸c-Î\u0005py\u009f{7Ñ2u¡Ï#\u001aV ¡M";
      int var8 = "Å\u008cÚNï\u008ck\u008fxº\u0086è\u0095¹\u0084láÚ\u0080Ø\u0089c0©ô\u009a\u0001eEÚn@ j\u0087-@\u0017û°\u0091p\u0096ÆD¶\u00adu6\r'üÙÑ7q\u000f\u0092|SW`^ÖuX\u0090Ñs}s\u0089êÖª!\u0096íXÉDÜÐvª±à\u007f\u009d¬ú6?Àâ\u0087`JºéÚ=¨ük¯ñ\u008d\u00ad\u0082{1â¾a\u0084\u0089ôÔ\u009fÐTaà³zà®òQ\u0005ü\u0000¸c-Î\u0005py\u009f{7Ñ2u¡Ï#\u001aV ¡M"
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
            c = new String[3];
            return;
         }

         var5 = var6.charAt(var4);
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

   private static String c(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 4000;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_B954EF", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_B954EF" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 37;
               case 1 -> 18;
               case 2 -> 50;
               case 3 -> 17;
               case 4 -> 49;
               case 5 -> 27;
               case 6 -> 59;
               case 7 -> 54;
               case 8 -> 29;
               case 9 -> 23;
               case 10 -> 58;
               case 11 -> 2;
               case 12 -> 40;
               case 13 -> 28;
               case 14 -> 45;
               case 15 -> 6;
               case 16 -> 61;
               case 17 -> 31;
               case 18 -> 5;
               case 19 -> 9;
               case 20 -> 35;
               case 21 -> 39;
               case 22 -> 7;
               case 23 -> 60;
               case 24 -> 46;
               case 25 -> 19;
               case 26 -> 20;
               case 27 -> 16;
               case 28 -> 41;
               case 29 -> 15;
               case 30 -> 1;
               case 31 -> 24;
               case 32 -> 57;
               case 33 -> 51;
               case 34 -> 53;
               case 35 -> 42;
               case 36 -> 26;
               case 37 -> 34;
               case 38 -> 11;
               case 39 -> 21;
               case 40 -> 14;
               case 41 -> 56;
               case 42 -> 4;
               case 43 -> 30;
               case 44 -> 43;
               case 45 -> 12;
               case 46 -> 55;
               case 47 -> 3;
               case 48 -> 13;
               case 49 -> 62;
               case 50 -> 32;
               case 51 -> 33;
               case 52 -> 52;
               case 53 -> 38;
               case 54 -> 25;
               case 55 -> 63;
               case 56 -> 0;
               case 57 -> 36;
               case 58 -> 10;
               case 59 -> 48;
               case 60 -> 47;
               case 61 -> 44;
               case 62 -> 22;
               default -> 8;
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
      f[0] = "2D\u0003i}\u0014.^\u00015g\u0000>]J$c\b8X\u0010if\f-ZJ\"y\u00043B\u0017ih\u00000SJ5j\u000f9S\u0016iÆ";
      f[1] = float.class;
      g[1] = "java/lang/Float";
      f[2] = void.class;
      g[2] = "java/lang/Void";
      f[3] = "\u0019p\u0006oib\u0005j\u00043sv\u0015iO\"w~\u0013l\u0015orz\u0006nOՃ";
      f[4] = "NhU>CmRrWbYyBq\u001cs^jD4AuElHtU>\u007fmLxWbb}Un[~V";
      f[5] = "R\u0013uQ=\u0010N\tw\r'\u0004^\n<\u001c \u0017XOa\u001a;\u0011T\u000fuQ\u001c\u0000I\u0015{\u0011(";
      f[6] = "?~azR:4qp534?zto";
      f[7] = "n;*HgQe4;\u0007\rRq80L";
      f[8] = double.class;
      g[8] = "java/lang/Double";
      f[9] = "VL2V<cJV0\n&wZU{\u001b\"\u007f\\P!V/fP\u00103\u001d/bLL0V#y]K9\u001d`[VZ \u0014+UXJ0\u001f!d@";
      f[10] = "b\u0003j{MR~\u0019h'WFn\u001a#6SNh\u001fy{VJ}\u001d#'ZIi\u0014\u007f{Ԟ";
      f[11] = "\u001fC:=&*\u0014L+r[2\u0007K\";";
      f[12] = "ff_N\u0017\u000bz|]\u0012\r\u001fj\u007f\u0016\u0003\t\u0017lzLN\u0004\u000e`:^\u0005\u0004\n|f]N\b\u0011maT\u0005K3fpM\f\u0000";
      f[13] = "\u001d\u001eUWOJ4'IMM\u0016.3YN\u0006\u0007) _\u000b[\u00012&SKOJ\u00157NQA\n!i";
      f[14] = "\u00113\u001b#^~\u0011(\n;<\u001cb\u000e:\ffF\u00113\u001b#^~\u0011(\n;";
      f[15] = "?LP\u000b\u001ejzH\nLe;b\u0019J\u001e\u00007b\u000eY\u0017eg}\u0002Y\u0012\u0017:fLSs^dd\nKC\u001b`>M0";
      f[16] = "cgC?\u0011\u000473Ym.\n:3U<i\u001aSkM:\u0011Ej-Z8\u0014tcgC?\u0011\u000473Ym.";
      f[17] = "y@>3qm+Glg\nn-E~nM~D\u001czscq6Aa=i\u0010y@>3qm+Glg\n";
      f[18] = "k\u000e<\b\u0006:i\u0011\u007f8ϾV\u007fO!T\u0002ocJ>8Q7n\u0014=T\u0002'lMD";
      f[19] = ";EKjp0aAS{\u0015pfWOmigqcCjikmWU\u0016$chVN+~v4F./taoAB|dc68";
      f[20] = "$\u0001\u0012@?T%\u0002GHAх\u001eZ\u0012B9F.\u001f\u0016\u0018~";
      f[21] = "3vzp}\u0016aq($\u0006\u0007ij-$k5gs:-\u0006Vwg.!t\u000bl)$@";
      f[22] = "\u0000\u00162)=%F\u0016k;\u0001 V\u0017\f<e2Vkn0jp\nR('hu;";
      f[23] = "\u0014\u001bnEh^Y\u001a<\u0017\u001aǐ+HeBt\u0003[\u001c1X&<\u001bH>G%LO\u001c$\u0015\u001a";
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
               var12 = D(469260399263834L, 0L);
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
               var23 = D(469260399263834L, 0L);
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
               var23 = D(469260399263834L, 0L);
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
         if (var8 != 233 && var8 != 232 && var8 != 'O' && var8 != 245) {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'h') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 244) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 233) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 232) {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_B954EF" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
