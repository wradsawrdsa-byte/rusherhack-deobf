package org.rusherhack.core.setting;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.StringJoiner;
import java.util.function.Function;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.local.LocalAccess;

public final class ListSetting$5 extends AbstractCommand {
   private static final long a = C_D10D50.a(4521953120929896286L, 2031086996750806913L, MethodHandles.lookup().lookupClass()).a(101312684669852L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final Object[] g = new Object[36];
   private static final String[] h = new String[36];

   @CommandExecutor
   private String Ɇ() {
      long var1 = a ^ 140702733244619L;
      ListSetting$5 var4 = this;
      short var10002 = 14824;
      long var10003 = 2806122676371435710L ^ var1;
      var10003 = 9002389533764641065L;
      StringJoiner var3 = new StringJoiner("i4");
      var10003 = 8998235366722998544L;
      var10003 = 8998462076055218714L;
      ArrayList var7;
      ArrayList var10000 = var7 = new ArrayList(this.this$0.getList());
      long var15 = 8998235366722998544L;
      Function var10001 = this.this$0::getElementDisplayName;
      long var16 = 8998739863355945498L;
      Comparator var11 = Comparator.comparing(var10001);
      long var17 = 9002285802521159086L;
      var10000.sort(var11);
      var10002 = 17241;
      var10003 = 6732384396785273358L ^ var1;
      var10003 = 8999062973794828688L;
      String var19 = "%s {%s}: ";
      int var10005 = 1;
      Object[] var28 = new Object[2];
      var10005 = (boolean)1;
      var10005 = 2 & 5;
      int var10007 = 1;
      long var34 = 8998235366722998544L;
      long var35 = 9002147722768215414L;
      var28[var10005] = this.this$0.getDisplayString();
      var10005 = 3 >> 1;
      var10007 = 3 >> 1;
      long var37 = 8998373979578171517L;
      int var10006 = var7.size();
      long var38 = 8999109851244371060L;
      var28[var10005] = var10006;
      StringBuilder var5 = new StringBuilder(b<"J">(var19, var28, 8998656802762011365L, var1));
      long var12 = 8999021719482273903L;
      Iterator var8;
      Iterator var9 = var8 = var7.iterator();

      while (true) {
         long var13 = 8998564262217692028L;
         if (!var9.hasNext()) {
            long var22 = 8998476188541014186L;
            StringBuilder var10 = var5.append(var3);
            long var14 = 8999215754410879695L;
            return var10.toString();
         }

         var9 = var8;
         long var20 = 8998282600517144991L;
         Object var6 = var8.next();
         var10003 = 8998235366722998544L;
         long var10004 = 8999302423863667091L;
         String var21 = var4.this$0.getElementDisplayName(var6);
         var10003 = 9002248624443749016L;
         var3.add(var21);
      }
   }

   public ListSetting$5(ListSetting var1, AbstractCommand var2, String var3, String var4) {
      super(var2, var3, var4);
      this.this$0 = var1;
   }

   static {
      a();
      long var0 = a ^ 126721433171797L;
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
      String var6 = "\u00036G\u000f\\ \u0080\u0013¹\u001f\u000fpj\u0013ÏÎ\u0018\u0095³X\ræWL@\u0097¾{æ6\u008d\u008e{\u001bþ\u0012\u0096\u000e3Þy";
      int var8 = "\u00036G\u000f\\ \u0080\u0013¹\u001f\u000fpj\u0013ÏÎ\u0018\u0095³X\ræWL@\u0097¾{æ6\u008d\u008e{\u001bþ\u0012\u0096\u000e3Þy".length();
      char var5 = 16;
      int var4 = -1;

      while (true) {
         byte[] var10 = var2.doFinal(var6.substring(++var4, var4 + var5).getBytes("ISO-8859-1"));
         String var13 = b(var10).intern();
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

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 30128;
      if (c[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])d.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               d.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/core/setting/ListSetting$5", var10);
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
         c[var5] = b(((Cipher)var4[0]).doFinal(var9));
      }

      return c[var5];
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = a(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/core/setting/ListSetting$5" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (h[var4] != null) {
         return var4;
      } else {
         Object var5 = g[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 39;
               case 1 -> 17;
               case 2 -> 28;
               case 3 -> 6;
               case 4 -> 32;
               case 5 -> 3;
               case 6 -> 26;
               case 7 -> 49;
               case 8 -> 2;
               case 9 -> 18;
               case 10 -> 7;
               case 11 -> 27;
               case 12 -> 62;
               case 13 -> 4;
               case 14 -> 46;
               case 15 -> 47;
               case 16 -> 53;
               case 17 -> 48;
               case 18 -> 59;
               case 19 -> 41;
               case 20 -> 9;
               case 21 -> 25;
               case 22 -> 36;
               case 23 -> 54;
               case 24 -> 44;
               case 25 -> 29;
               case 26 -> 10;
               case 27 -> 42;
               case 28 -> 55;
               case 29 -> 22;
               case 30 -> 16;
               case 31 -> 5;
               case 32 -> 34;
               case 33 -> 31;
               case 34 -> 0;
               case 35 -> 20;
               case 36 -> 12;
               case 37 -> 33;
               case 38 -> 52;
               case 39 -> 8;
               case 40 -> 21;
               case 41 -> 45;
               case 42 -> 23;
               case 43 -> 13;
               case 44 -> 35;
               case 45 -> 50;
               case 46 -> 24;
               case 47 -> 15;
               case 48 -> 37;
               case 49 -> 51;
               case 50 -> 56;
               case 51 -> 19;
               case 52 -> 57;
               case 53 -> 1;
               case 54 -> 40;
               case 55 -> 38;
               case 56 -> 14;
               case 57 -> 43;
               case 58 -> 58;
               case 59 -> 61;
               case 60 -> 63;
               case 61 -> 60;
               case 62 -> 11;
               default -> 30;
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

            h[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      g[0] = "\r{\bQ:c\u0013s\u0012\u001eUd\u0015{\u0007|}e\u0013";
      g[1] = "|e2V9/bm(\u0019^.sv%Cx(";
      g[2] = "\u001a\bJ67M\u0006\u0012Hj-Y\u0016\u0011\u0003{)Q\u0010\u0014Y6$H\u001cT_}+\\\u0010\b\u0003J V\u0011\u001f_[*V\u0001\u001fUl";
      g[3] = "\u0019\u0014\u007fHRf\u0012\u001bn\u0007/~\u0001\u001cgN";
      g[4] = "\u00190r*U\u000f\u0012?ce2\r\u00074c.\t";
      g[5] = int.class;
      h[5] = "java/lang/Integer";
      g[6] = "hiqxiRcf`7\u0014Jpai~\u0005Kkdc|5";
      g[7] = "\u0001x\u000e}8b\u001db\f!\"v\raG0%e\u000b$\u001a6>c\u0007d\u000e}\u0006~\u001d~:6>c\u0007d\u000e";
      g[8] = "9\u007f1sP\u001e2p <1\u00109{$f";
      g[9] = "./8 tf25:|nr\"6qmia$s,krg(38 Jz2)\fkrg(38*3";
      g[10] = "Kxg^3YUp}\u0011^CMut\\iENw";
      g[11] = boolean.class;
      h[11] = "java/lang/Boolean";
      g[12] = "%T)8c^Pt\"7r\u00111z)<vKE";
      g[13] = "\u001c.zc*s\u0002&`,Gi\u001b?mper\u0019=";
      g[14] = "_\u001e}\u001f\u001bIA\u0016gPSI[\u001c\u007f\u0017ZR\u001b9~\u0010VH\\\u0010e";
      g[15] = "b)\u0003`[z|!\u0019/&{z!\u001bf?`a&\u0010s";
      g[16] = "B=6!SgI2'n>cI.\u0013%\f~M2#%";
      g[17] = void.class;
      h[17] = "java/lang/Void";
      g[18] = "[\u0017\u0001M\\vG\r\u0003\u0011FbW\u000eH\u0000BjQ\u000b\u0012MOs]K\u0013\n\u0000FX\u0000\u000b\u0006@wv\u0004\u0015\u0006";
      g[19] = "0}=\b`xs(ox1|l<j\u00047z\u0001\u007f?\b9?gz|\u001b3\u0000";
      g[20] = "\u001d:\u0010\"} Z<\u0014aCc$~A|'&\u0019/Io}O\u001e/Ky*rO'X#C";
      g[21] = "AT\u0014%AL\u001d\u0001@>,\u0003\u0013ZS7k\u0013z\u0005_>\u0013\u0003\u0019@_k\u0016}AT\u0014%AL\u001d\u0001@>,";
      g[22] = ".w\u001c8>yc)R;\u0005~uOQ;dd}\u0014\u0017*df{)F\"w<\u0012";
      g[23] = "WKnQX\u001eT\u0017<\u0001!\u0013\u0007\u000b\u0013^L\u0019\u0007\u0011\"v@\u0007\u0012\u00137Kg\u0015\u000f\u001a^\u0007Y\u0016\u0003\u001e0T\u001c\u0002\u0001wdQ@\u0018\u0003J5YSBj";
      g[24] = ";z_*D:nxT*<;e~Md\u0004G8#\u0006#E%;\u007fTs";
      g[25] = "LdC\u0006s\rI'P\fL\r\u0018(Ooq\u0013\u001f1Z\u0001\"V\u000b33";
      g[26] = "m1EGo\t.d\u00177$\u0010.g{\f.\u0015ct\u0018I.@f\n";
      g[27] = "\u0004@a$\u0005)\u0007\u001c3t|$T\u0000\u0015.\u000779C:!M B\u0016#(MK";
      g[28] = "7+3OuIzu}LN[s0oP\"260h_'\\eu|]N\u000ehy{\r5C67x6";
      g[29] = "C,\u00144>jFo\u0007>\u0001l\u0013k\"0qpz Z1=p\u0005{^ee\f";
      g[30] = "Y\u000bGs\u001bT\b\u0003T)r\u0007\u0004\u001aC~\u000eiY\u000bGs\u001bT\b\u0003T)rY\u0003\u0010Fn\u0011S\u0001\u000eD\u0017H\u0002\u0002\u0004O*\u0019\n\u0011^&";
      g[31] = "'oZ}kJ\u007f\"\bq\u0014\u0018q7Hfn\u0012p=0>kCs2Qk(\u0015}R\u00012~\u0001ikY\u007f,\r\u0016";
      g[32] = "SY\\xmcP\u0005\u000e(\u0014n\u0003\u0019 roy\n\f\u001dHh{\u000f\u0003\u0003\u0013.j\u000f\u0001\u0005.\u007fb\u001c[l";
      g[33] = "-\u0016tq\u001cmt\u001cvr{4(\u001fNwF1|\u0002 xD8's'xA1#C~rC2D";
      g[34] = "\u000b 9m\u001dKHuk\u001dVT@g\u0007,\u0010YHd>t]\u000bD\u001blqAHP'lcKT:";
      g[35] = "4y}\u000bMHczg\u0007 \u0018_ o\u0014D]bqg\u0007\u001e4eqe\u0011I\t4yvK ";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = g[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(h[var4]);
            g[var4] = var5;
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = h[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               g[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     g[var4] = var13;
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
               var12 = b(579211935220344L, 0L);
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = h[var4];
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
               g[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(579211935220344L, 0L);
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
                     g[var4] = var19;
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
               var23 = b(579211935220344L, 0L);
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
         if (var8 != 224 && var8 != 163 && var8 != 228 && var8 != 223) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 225) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'J') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 224) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 163) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 228) {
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

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/core/setting/ListSetting$5" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
