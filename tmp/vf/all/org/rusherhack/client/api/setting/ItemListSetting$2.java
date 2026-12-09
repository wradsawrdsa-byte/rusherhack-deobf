package org.rusherhack.client.api.setting;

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
import org.rusherhack.client.api.feature.command.arg.ItemReference;
import org.rusherhack.client.impl.C_A4B63F;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.local.LocalAccess;

public final class ItemListSetting$2 extends AbstractCommand {
   private static final long a = C_D10D50.a(334895513966449586L, 9199659920904432791L, MethodHandles.lookup().lookupClass()).a(101608370063089L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final Object[] g = new Object[22];
   private static final String[] h = new String[22];

   @CommandExecutor
   @CommandExecutor$Argument({"item"})
   public String remove(ItemReference var1) {
      long var2 = a ^ 79197969493381L;
      ItemListSetting$2 var4 = this;
      long var10001 = 5041040789983251710L;
      String var6 = var1.description();

      try {
         var10001 = 5040280377324925269L;
         long var10002 = 5040093217279030430L;
         if (b<"F">(var4.this$0, var1.items(), 5040332191140380568L, var2)) {
            short var8 = 14610;
            var10001 = 3687990357799775752L ^ var2;
            var10001 = 5041125744120626581L;
            String var9 = C_A4B63F.U("<enc:2c8174ce>");
            int var21 = 1;
            Object[] var17 = new Object[2];
            var21 = (boolean)1;
            var21 = 3 >> 2;
            int var28 = 1;
            var17[var21] = var6;
            var21 = 4 ^ 5;
            var28 = 4 ^ 5;
            long var30 = 5040280377324925269L;
            long var31 = 5041196216051574897L;
            var17[var21] = var4.this$0.getDisplayString();
            return b<"¥">(var9, var17, 5040985243333977081L, var2);
         }
      } catch (class_151 var5) {
         var10001 = 5040769375781533086L;
         throw a(var5);
      }

      short var10000 = 27812;
      var10001 = 1946940676438621119L ^ var2;
      var10001 = 5040658862899645109L;
      String var7 = "b;g?&;g&(<g.(=),g!)h3 \"hb;g$.;3";
      int var10003 = 1;
      Object[] var14 = new Object[2];
      var10003 = (boolean)1;
      var10003 = 2 & 5;
      int var10005 = 1;
      var14[var10003] = var6;
      var10003 = 3 >> 1;
      var10005 = 3 >> 1;
      long var26 = 5040280377324925269L;
      long var27 = 5041196216051574897L;
      var14[var10003] = this.this$0.getDisplayString();
      return b<"¥">(var7, var14, 5040985243333977081L, var2);
   }

   public ItemListSetting$2(ItemListSetting var1, AbstractCommand var2, String var3, String var4) {
      super(var2, var3, var4);
      this.this$0 = var1;
   }

   static {
      a();
      long var0 = a ^ 34395320904026L;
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
      String var6 = "\u0005VYÝÔUH8qÿ½s~çq¾\u0007JØ\u001c\u0005\u001f0#l«\u0019_ü6màº÷7òà%9´\u0084F/\u008a>4R$H°?³S¥É\u009b!\u009fasÊfâ/e\tZ\u001dT²Q=\u009bÑ\tà÷Þ}íÁ(ÅN>:E¯'Ë×%\u0013\"6m\f®\u0001²u\u0096íþ\u0080\u0085ÑÊz§¶`\u00adj«ÃS\u0000è\u008a\u0001";
      int var8 = "\u0005VYÝÔUH8qÿ½s~çq¾\u0007JØ\u001c\u0005\u001f0#l«\u0019_ü6màº÷7òà%9´\u0084F/\u008a>4R$H°?³S¥É\u009b!\u009fasÊfâ/e\tZ\u001dT²Q=\u009bÑ\tà÷Þ}íÁ(ÅN>:E¯'Ë×%\u0013\"6m\f®\u0001²u\u0096íþ\u0080\u0085ÑÊz§¶`\u00adj«ÃS\u0000è\u008a\u0001"
         .length();
      char var5 = '0';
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

   private static class_151 a(class_151 var0) {
      return var0;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 21226;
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
            throw new RuntimeException("org/rusherhack/client/api/setting/ItemListSetting$2", var10);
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
         throw new RuntimeException("org/rusherhack/client/api/setting/ItemListSetting$2" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 23;
               case 1 -> 21;
               case 2 -> 57;
               case 3 -> 1;
               case 4 -> 54;
               case 5 -> 16;
               case 6 -> 29;
               case 7 -> 14;
               case 8 -> 45;
               case 9 -> 62;
               case 10 -> 22;
               case 11 -> 38;
               case 12 -> 41;
               case 13 -> 58;
               case 14 -> 17;
               case 15 -> 0;
               case 16 -> 12;
               case 17 -> 49;
               case 18 -> 24;
               case 19 -> 11;
               case 20 -> 48;
               case 21 -> 30;
               case 22 -> 50;
               case 23 -> 55;
               case 24 -> 19;
               case 25 -> 36;
               case 26 -> 53;
               case 27 -> 47;
               case 28 -> 18;
               case 29 -> 59;
               case 30 -> 25;
               case 31 -> 52;
               case 32 -> 7;
               case 33 -> 26;
               case 34 -> 15;
               case 35 -> 56;
               case 36 -> 5;
               case 37 -> 63;
               case 38 -> 27;
               case 39 -> 42;
               case 40 -> 37;
               case 41 -> 32;
               case 42 -> 43;
               case 43 -> 51;
               case 44 -> 20;
               case 45 -> 28;
               case 46 -> 33;
               case 47 -> 6;
               case 48 -> 9;
               case 49 -> 40;
               case 50 -> 8;
               case 51 -> 34;
               case 52 -> 2;
               case 53 -> 60;
               case 54 -> 39;
               case 55 -> 35;
               case 56 -> 46;
               case 57 -> 13;
               case 58 -> 31;
               case 59 -> 61;
               case 60 -> 3;
               case 61 -> 4;
               case 62 -> 10;
               default -> 44;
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
      g[0] = "\u001f\b$@\u0002\u001e\u0003\u0012&\u001c\u0018\n\u0013\u0011m\r\u001f\u0019\u0015T0\u000b\u0004\u001f\u0019\u0014$@<\u0002\u0003\u000e\u0010\u000b\u0004\u001f\u0019\u0014$";
      g[1] = "\u001bd\u001f\u001a!enD\u0014\u00150*\u000fJ\u001f\u001e4p{";
      g[2] = boolean.class;
      h[2] = "java/lang/Boolean";
      g[3] = "?0\u001cs\u0010\u000f#*\u001e/\n\u001b3)U>\u000e\u00135,\u000fs\u0003\n9l\b8\u0016\u000e9,\u001cs+\u000e5/74\u0011\u000e\u0003'\u000f)\u000b\u00147fI";
      g[4] = "e,HQIry6J\rSfi5\u0001\u001cWno0[QZwcp\\\u001aOsc0HQrso3c\u0016HsY;[\u000bRim";
      g[5] = "sT)efxoN+9|l\u007fM`(xdyH:e}`lJ`Ϣ";
      g[6] = "Z*{u*\u001eQ%j:W\u0006B\"cs";
      g[7] = ">UL?%p\"ONc?d2L\u0005r;l4I_?6u8\tMt6q$UN?4j<JJ\u007f3+0UL?\u001eq4Jyt1`#BEr2";
      g[8] = "tY\u007f;\u0007\u0012B|\u007f;\u0010NNsep\u0010PNfb\u0001B\u000b\u0016'*";
      g[9] = "~vcq[Q\u000bVh~J\u001ejXcuND\u001e";
      g[10] = "l\u000fsjdFl\u000fd6hIvDd(h\\q56q8";
      g[11] = "X\u001f\t\"69D\u0005\u000b~,-T\u0006@o+>RC\u000bz!\"CC\u001dy&?T\u001f\u0007n!bd\u0018\f\u007f'>^\u000f\u000b~\u0006-D\b";
      g[12] = "?\u000fd5D\u00014\u0000uz%\u000f?\u000bq ";
      g[13] = "8\u00187*+%<\u00187hB>yM5,Bby]hls0kGaW";
      g[14] = "<]\u0005\u0016\u0005\u000fc]\u000bo\u001d\u0001h[\u001a\u0002.\bi<Z\u0010\u0016\u001en_\\R\u001f\u0003\r\u0005\u0019\u0005\u0006\u0005r\u0007\u001a\u0010\u0006l";
      g[15] = "S]Q~%&\fGMrTc\tDP9l\u001fR\u001fYsn}\u0006YIm";
      g[16] = ">\u0000pWc\r:\u0000p\u0015\n\u001bnC|Pk\u000f\u007fYpL\nKd\u0001/Qe\u001ed@g*";
      g[17] = "\u001c\u0003|,[\u0003I\u0003=d \u0002G\u001e }\\l\u001c\u0003|,[\u0003I\u0003=d R_\u00157wCT\u001d\u001c*\u0014\u001c\u000b\u0019\\>{I\u000bX\u0014E";
      g[18] = "\u0019\b\t@Q\u000bF\b\u00079\\\u0005T%\tBK\fA\u00183EI\tN\u0006h\u0005TQ\u0010\u0012\u0007PT\u0010Xi";
      g[19] = "\u0005\u00032-Q-\u000f\u001f:'k\u0002>M'lS$Q\u0018'-\u001b_\u0002\u0016ym\u00100W\u00168%k";
      g[20] = "+\\\u0018WJstF\u0004[;#\u0011\u001bRBK/wX\u001e^GJ.\u0014\u001cL^,mX\u0000@;";
      g[21] = "TH'%{HUM0\u007f\u001b\u001ddK,~#J\u000b\u001e,?k1X\u0010r\u007f`^\r\u001037\u001b";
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
               var12 = b(879685401594778L, 0L);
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
               var23 = b(879685401594778L, 0L);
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
               var23 = b(879685401594778L, 0L);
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
         if (var8 != 255 && var8 != 248 && var8 != 'p' && var8 != 'r') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'F') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 165) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 255) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 248) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'p') {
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
         throw new RuntimeException("org/rusherhack/client/api/setting/ItemListSetting$2" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
