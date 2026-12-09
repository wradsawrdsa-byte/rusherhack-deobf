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
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.local.LocalAccess;

public final class C_3F4F98 extends Command {
   private static final long b = C_D10D50.a(4573110341710680184L, -2730337772730911115L, MethodHandles.lookup().lookupClass()).a(272991733608834L);
   private static final String[] c;
   private static final String[] d;
   private static final Map g = new HashMap(13);
   private static final Object[] h = new Object[14];
   private static final String[] i = new String[14];

   @CommandExecutor
   public String Ⱦ() {
      long var1 = b ^ 115308395769217L;
      long var10000 = -8009338723582584889L;
      long var10001 = -8009449611183505465L;
      Globals.mc.method_1592();
      short var3 = 18455;
      var10001 = 4948948106225140164L ^ var1;
      var10001 = -8009546501728700348L;
      return "Stopping";
   }

   public C_3F4F98() {
      long var1 = b ^ 33629864647163L;
      short var10003 = 1534;
      long var10004 = 4662617217091270739L ^ var1;
      short var7 = 8436;
      long var10005 = 8578282350794661210L ^ var1;
      super("shutdown", "Stop the client");
      int var3 = 1;
      String[] var10001 = new String[3];
      var3 = (boolean)1;
      var3 = 2 & 5;
      boolean var11 = true;
      short var8 = 24326;
      var10005 = 6234889459755983530L ^ var1;
      var10005 = 7251689973399039800L;
      var10001[var3] = "wskw";
      var3 = 4 ^ 5;
      int var14 = 4 ^ 5;
      short var9 = 13666;
      var10005 = 5729177423882963146L ^ var1;
      var10005 = 7251404176845311038L;
      var10001[var3] = "end";
      boolean var17 = true;
      short var10 = 32013;
      var10005 = 4340124517198102690L ^ var1;
      var10005 = 7251689973399039800L;
      var10001[2] = "exit";
      b<"U">(this, var10001, 7251526983200761802L, var1);
   }

   static {
      d();
      long var0 = b ^ 99567950198568L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[6];
      int var7 = 0;
      String var6 = "ÄÉ¿\u0096\bZ4iàI\u0016d\u0080Ê=ê ºïE\u000e\u008aQ\u0093h?H{kq;(¶b\u0095-\u0012¶-\u0087Èty\u0087Ø^eþî ùF\rD,¨\u0015zZZí®ÁPP+\u008d\u0002v\u0092Æ#¬\u0000\b®\tÁQÇ\u00ad¹\u0010fÂ×\u0095X\b\u000f\u0088\u0000\u0014K^ò\u0088\u0000~";
      int var8 = "ÄÉ¿\u0096\bZ4iàI\u0016d\u0080Ê=ê ºïE\u000e\u008aQ\u0093h?H{kq;(¶b\u0095-\u0012¶-\u0087Èty\u0087Ø^eþî ùF\rD,¨\u0015zZZí®ÁPP+\u008d\u0002v\u0092Æ#¬\u0000\b®\tÁQÇ\u00ad¹\u0010fÂ×\u0095X\b\u000f\u0088\u0000\u0014K^ò\u0088\u0000~"
         .length();
      char var5 = 16;
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var6.substring(++var12, var12 + var5);
         byte var10001 = -1;

         while (true) {
            byte[] var10 = var2.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = b(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var19;
                  if ((var12 += var5) >= var8) {
                     c = var9;
                     d = new String[6];
                     return;
                  }

                  var5 = var6.charAt(var12);
                  break;
               default:
                  var9[var7++] = var19;
                  if ((var12 += var5) < var8) {
                     var5 = var6.charAt(var12);
                     continue label27;
                  }

                  var6 = "³Ø&\u0004o¨ÄªEëÎ%\n=ùc\u0018Ì#ÐRt \u0081n\u008f|\u00adtð\u0004\u00ad\u008bÛ\u001fÍj\u0090gmH";
                  var8 = "³Ø&\u0004o¨ÄªEëÎ%\n=ùc\u0018Ì#ÐRt \u0081n\u008f|\u00adtð\u0004\u00ad\u008bÛ\u001fÍj\u0090gmH".length();
                  var5 = 16;
                  var12 = -1;
            }

            var13 = var6.substring(++var12, var12 + var5);
            var10001 = 0;
         }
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 6412;
      if (d[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])g.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/C_3F4F98", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = c[var5].getBytes("ISO-8859-1");
         d[var5] = b(((Cipher)var4[0]).doFinal(var9));
      }

      return d[var5];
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
         throw new RuntimeException("org/rusherhack/client/impl/C_3F4F98" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int m(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (i[var4] != null) {
         return var4;
      } else {
         Object var5 = h[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 28;
               case 1 -> 63;
               case 2 -> 34;
               case 3 -> 20;
               case 4 -> 58;
               case 5 -> 14;
               case 6 -> 21;
               case 7 -> 50;
               case 8 -> 1;
               case 9 -> 26;
               case 10 -> 29;
               case 11 -> 27;
               case 12 -> 33;
               case 13 -> 9;
               case 14 -> 52;
               case 15 -> 19;
               case 16 -> 42;
               case 17 -> 60;
               case 18 -> 25;
               case 19 -> 51;
               case 20 -> 53;
               case 21 -> 10;
               case 22 -> 61;
               case 23 -> 30;
               case 24 -> 56;
               case 25 -> 49;
               case 26 -> 38;
               case 27 -> 17;
               case 28 -> 54;
               case 29 -> 0;
               case 30 -> 22;
               case 31 -> 3;
               case 32 -> 37;
               case 33 -> 15;
               case 34 -> 55;
               case 35 -> 40;
               case 36 -> 43;
               case 37 -> 46;
               case 38 -> 7;
               case 39 -> 45;
               case 40 -> 8;
               case 41 -> 62;
               case 42 -> 57;
               case 43 -> 4;
               case 44 -> 31;
               case 45 -> 2;
               case 46 -> 59;
               case 47 -> 36;
               case 48 -> 32;
               case 49 -> 44;
               case 50 -> 5;
               case 51 -> 6;
               case 52 -> 16;
               case 53 -> 41;
               case 54 -> 35;
               case 55 -> 12;
               case 56 -> 13;
               case 57 -> 48;
               case 58 -> 39;
               case 59 -> 11;
               case 60 -> 47;
               case 61 -> 23;
               case 62 -> 18;
               default -> 24;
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

            i[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void d() {
      h[0] = "Ss\bl{\u0004Oi\n0a\u0010_jA!f\u0003Y/\r+g\u0015\u0012C\u0006,m<]o\u000e%l\u0003~`\u001c'";
      h[1] = "1+B!\\):$Sn!1)#Z'";
      h[2] = ">\u0012@{\u000e{>\u0012W'\u0002t$YW9\u0002a#(\u0007dS";
      h[3] = void.class;
      i[3] = "java/lang/Void";
      h[4] = "P$\u0010ED\u0003L>\u0012\u0019^\u0017\\=Y\bZ\u001fZ8\u0003EW\u0006Vx0\u0007Y\u0014^:\u0004";
      h[5] = "\u0007RM?K]\u001bHOcQI\u000bK\u0004rVZ\r\u000eI~TE\tNN?xJ\u001bTXpZ\\+OG|XF\f";
      h[6] = "PYS\u00020Q%yX\r!\u001eXaK\n(W0";
      h[7] = "\u0000A;V*/\u001c[9\n0;\fXr\u001b43\n](V9*\u0006\u001d.\u001d6>\nAr<*;\u0018~3\u001c=";
      h[8] = "&\b:cy|-\u0007+,\u0018r&\f/v";
      h[9] = "W`X'\"`\\5\u0017@d\u0005L#T;/>D#\u000b@8w\u0001*\u000e{0w^Q";
      h[10] = "3\u0016tz\u0012\ns\u001c~n/\u000bg\u0010zlC93Q+1/T5\u0002qa\u0015\u00126\u0011w\u000b";
      h[11] = "|9/'\u001e0-x{tr?++\\|\u0013?<*n\u0018N6v(d%\u0002-yz\u0015\"M8,-/dN+*G";
      h[12] = "4V\u0019\u0005\u00166}V\u0005\u0017{odh_\u0012\u0015{2\f\u001f\u0018\u001fo";
      h[13] = "({*\u0002DGu#/ByV\u00157fF\u0002\u001d.?f\u0019y\ngzo\u001cB\u0002g%\u0014";
   }

   private static Class n(long var0, long var2) {
      Class var5 = null;
      int var4 = m(var0, var2);
      Object var6 = h[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4]);
            h[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field g(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field h(Class var0, String var1, Class var2) {
      Field var3 = g(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = h(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field o(long var0, long var2) {
      int var4 = m(var0, var2);
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = n(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = g(var12, var10, var11);
            if (var13 != null) {
               h[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = h(var14[var15], var10, var11);
                  if (var13 != null) {
                     h[var4] = var13;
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
               var12 = n(610540022397485L, 0L);
            }
         }
      }
   }

   private static Method g(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method h(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = g(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = h(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method p(long var0, long var2) {
      int var4 = m(var0, var2);
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = n(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = g(var23, var10, var15, var13, var14);
            if (var26 != null) {
               h[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = n(610540022397485L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = h(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     h[var4] = var19;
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
               var23 = n(610540022397485L, 0L);
            }
         }
      }
   }

   private static MethodHandle d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'X' && var8 != 'c' && var8 != 209 && var8 != 192) {
            var11 = p(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'U') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 201) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'X') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'c') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 209) {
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

   private static Object d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = d(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_3F4F98" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
