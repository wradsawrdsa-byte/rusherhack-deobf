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
import net.minecraft.class_1299;
import net.minecraft.class_151;
import org.rusherhack.client.impl.C_86EDD6;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.local.LocalAccess;

public final class EntityTypeListSetting$2 extends AbstractCommand {
   private static final long a = C_D10D50.a(4554414255990638064L, 4983852916269503787L, MethodHandles.lookup().lookupClass()).a(84370714923637L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final Object[] g = new Object[19];
   private static final String[] h = new String[19];

   public EntityTypeListSetting$2(EntityTypeListSetting var1, AbstractCommand var2, String var3, String var4) {
      super(var2, var3, var4);
      this.this$0 = var1;
   }

   @CommandExecutor
   @CommandExecutor$Argument({"entity type"})
   public String remove(class_1299<?> var1) {
      long var2 = a ^ 51213878997036L;
      EntityTypeListSetting$2 var4 = this;
      EntityTypeListSetting$2 var10000 = this;
      long var10002 = -4361506910407728278L;
      long var10003 = -4359583926758058438L;
      String var6 = this.this$0.getElementDisplayName(var1);

      try {
         long var12 = -4361506910407728278L;
         var10002 = -4361562696401326942L;
         if (var10000.this$0.remove(var1)) {
            short var10 = 6872;
            var12 = 3455244925485256282L ^ var2;
            var12 = -4361687542766063078L;
            String var11 = C_86EDD6.p("<enc:3d1319b>");
            boolean var24 = true;
            Object[] var18 = new Object[2];
            boolean var25 = true;
            int var26 = 5 >> 3;
            int var31 = 1;
            var18[var26] = var6;
            int var27 = 2 ^ 3;
            var31 = 2 ^ 3;
            long var33 = -4361506910407728278L;
            long var34 = -4359669038952499751L;
            var18[var27] = var4.this$0.getDisplayString();
            return b<"È">(var11, var18, -4359731256928186630L, var2);
         }
      } catch (class_151 var5) {
         long var10001 = -4361206886663774654L;
         throw a(var5);
      }

      short var8 = 5899;
      long var13 = 609699693372965768L ^ var2;
      var13 = -4361644185369365084L;
      String var9 = "j<o8.<o! ;o) :!+o&!o;'*oj<o#&<;";
      boolean var20 = true;
      Object[] var15 = new Object[2];
      boolean var21 = true;
      int var22 = 3 >> 2;
      int var10005 = 1;
      var15[var22] = var6;
      int var23 = 2 ^ 3;
      var10005 = 2 ^ 3;
      long var29 = -4361506910407728278L;
      long var30 = -4359669038952499751L;
      var15[var23] = this.this$0.getDisplayString();
      return b<"È">(var9, var15, -4359731256928186630L, var2);
   }

   static {
      a();
      long var0 = a ^ 11564436505371L;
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
      String var6 = "Z-ô\u009d\u0016Âv\u001eô\u0002¥(ÀE'\u001cCÓ«\u000f\u0011Dë+/§0Ú÷ùØjY`B\b\u0087Æ\u0084Z'=\u008e1ä0¡.@\u001eÎ\u0089Ù\u0088fÏ÷dØãxnQóvGÇ*\u000bí¦òL\bq²²Y\u0005O\u0006±±B~\u0096ýÖySÞ)\u0013\u0000ÍZ\u0098% \u0001G¶_\u0097\u0090\u0011\u0013\u001d\nåâ'\u0085";
      int var8 = "Z-ô\u009d\u0016Âv\u001eô\u0002¥(ÀE'\u001cCÓ«\u000f\u0011Dë+/§0Ú÷ùØjY`B\b\u0087Æ\u0084Z'=\u008e1ä0¡.@\u001eÎ\u0089Ù\u0088fÏ÷dØãxnQóvGÇ*\u000bí¦òL\bq²²Y\u0005O\u0006±±B~\u0096ýÖySÞ)\u0013\u0000ÍZ\u0098% \u0001G¶_\u0097\u0090\u0011\u0013\u001d\nåâ'\u0085"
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 22520;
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
            throw new RuntimeException("org/rusherhack/client/api/setting/EntityTypeListSetting$2", var10);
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
         throw new RuntimeException("org/rusherhack/client/api/setting/EntityTypeListSetting$2" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 62;
               case 1 -> 14;
               case 2 -> 8;
               case 3 -> 2;
               case 4 -> 15;
               case 5 -> 20;
               case 6 -> 7;
               case 7 -> 44;
               case 8 -> 60;
               case 9 -> 50;
               case 10 -> 9;
               case 11 -> 13;
               case 12 -> 54;
               case 13 -> 24;
               case 14 -> 61;
               case 15 -> 32;
               case 16 -> 63;
               case 17 -> 49;
               case 18 -> 51;
               case 19 -> 31;
               case 20 -> 6;
               case 21 -> 45;
               case 22 -> 40;
               case 23 -> 16;
               case 24 -> 18;
               case 25 -> 47;
               case 26 -> 53;
               case 27 -> 42;
               case 28 -> 30;
               case 29 -> 41;
               case 30 -> 43;
               case 31 -> 25;
               case 32 -> 22;
               case 33 -> 11;
               case 34 -> 5;
               case 35 -> 10;
               case 36 -> 36;
               case 37 -> 57;
               case 38 -> 17;
               case 39 -> 33;
               case 40 -> 59;
               case 41 -> 52;
               case 42 -> 56;
               case 43 -> 37;
               case 44 -> 39;
               case 45 -> 35;
               case 46 -> 3;
               case 47 -> 29;
               case 48 -> 12;
               case 49 -> 28;
               case 50 -> 0;
               case 51 -> 21;
               case 52 -> 58;
               case 53 -> 46;
               case 54 -> 26;
               case 55 -> 55;
               case 56 -> 19;
               case 57 -> 27;
               case 58 -> 38;
               case 59 -> 4;
               case 60 -> 23;
               case 61 -> 34;
               case 62 -> 48;
               default -> 1;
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
      g[0] = "M\\\u001baG/QF\u0019=];AER,Y3G@\ba\\7RBRχ";
      g[1] = "i=wzXBb2f5%Zq5o|";
      g[2] = "fb(7+Xzx*k1Lj{az5Dl~;78]`><|-Y`~(7\u001cC}y;`\rTyu\u0003p*YZu;m0Cn4}";
      g[3] = "Y!dW+oY!s\u000b'`Cjs\u0015'uD\u001b!Lw";
      g[4] = "P\u0016+Rw`L\f)\u000emt\\\u000fb\u001fjgZJ/\u0013hx^\n(RdgX\u0011!\u0019ka\u001178\u000el{X'-\fq`M\u0001";
      g[5] = "\u000eUmhzE\u0012Oo4`Q\u0002L$%gB\u0004\ty#|D\bImhDY\u0012SY#|D\bIm";
      g[6] = "!l\u0011!\rT*c\u0000nlZ!h\u00044";
      g[7] = boolean.class;
      h[7] = "java/lang/Boolean";
      g[8] = "um\u0019\u0002\u0012 iw\u001b^\b4ytPO\f<\u007fq\n\u0002\u0001%s1\rI\u0014!sq\u0019\u0002%;nv\nU4,jz2E\u0013!Iz\nX\t;}";
      g[9] = "f?JW/5\u0013\u001fAX>zr\u0011JS: \u0006";
      g[10] = "R`1S9ER`&\u000f5JH+&\u00115_OZtOm\u0015";
      g[11] = "}FEVHC%BJF&LD\u001c\u001c\u0005XWx\u001bCJY%~AEET\u0019y\u001e\nD&";
      g[12] = "\u0010qJQ\u000b=\tjM/\u0010WL:TM\b-\u001esVHhnLdQO\u0012<\u0005fT/";
      g[13] = "P0@n='\u001a\u007f\u0001aGek4\u0000v%)\u0011fIt IR4^s'3\u0000}\\vG";
      g[14] = "\u001c_E\u0006!Z\u001e\u0001\u0019\tJNJ]E\u0007'4\u001b_\u001c\u0016)T\u001cSX\u0019J\tJRLFvY^\u0002\u001dy";
      g[15] = "|\u0007\u001c.O\u0014$\u0003\u0013>!\u000e%\u0006Yo\u0019rx\u001bHx]\r7\u0005P{";
      g[16] = "Wh&\u001a\u0013\u0013\u0005!$\u001fs\u0007\t+$\u0011\u000fiWh&\u001a\u0013\u0013\u0005!$\u001fsW\r:-\u0017\u0003\n\u0011 :xJP\t3!\u0002\u0018\u0019\u000b6A";
      g[17] = "y\u0005/U!\u0011{[sZJ\u0010/\u001e\u0004K1\u0007&\u000b9q6\u0005#\u0004'*sF%\u0000(P!\u000f'\u0005H";
      g[18] = "\u000e*k\bkAA4s\u000b\u0017Q^*LWz[^0}\u007fvEK2hBQWV;\u0001\f+C],x\nfE\u000bV8\np\\S,jCrY3";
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
               var12 = b(474452715988061L, 0L);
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
               var23 = b(474452715988061L, 0L);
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
               var23 = b(474452715988061L, 0L);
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
         if (var8 != 'P' && var8 != 'p' && var8 != 231 && var8 != 'O') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 165) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 200) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'P') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'p') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 231) {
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
         throw new RuntimeException("org/rusherhack/client/api/setting/EntityTypeListSetting$2" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
