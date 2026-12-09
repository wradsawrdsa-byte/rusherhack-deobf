package org.rusherhack.client.api.utils;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashSet;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_124;
import net.minecraft.class_151;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_5250;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.command.exceptions.CommandException;
import org.rusherhack.core.command.exceptions.DispatchException;
import org.rusherhack.local.LocalAccess;

public final class ChatUtils implements Globals {
   public static final HashSet<String> REPLY_COMMANDS;
   public static final String SECTION_SIGN = "§";
   public static final HashSet<String> MESSAGE_COMMANDS;
   private static boolean ϐ;
   private static final long a = C_D10D50.a(8924189857911863037L, 3622818255775272142L, MethodHandles.lookup().lookupClass()).a(211241308503337L);
   private static final Object[] b = new Object[38];
   private static final String[] c = new String[38];

   public static void print(class_2561 var0) {
      long var1 = a ^ 95599381053126L;
      int var4 = a<"Þ">(a<"Þ">(a<"Þ">(a<"ý">(5990464157254134690L, var1), 5990374031056210795L, var1), 5990864933802537294L, var1), 5990289853567326072L, var1);
      class_2583 var10002 = a<"Þ">(a<"ß">(5993328948227163074L, var1), var4, 5990161488794273697L, var1);
      int var10003 = 3 >> 2;
      boolean var10005 = true;
      a<"ý">(var0, var4, var10002, var10003, 5993425972677164311L, var1);
   }

   public static void print(String var0, class_2583 var1) {
      long var2 = a ^ 83914081437022L;
      long var10001 = -6288280183212914308L;
      class_5250 var6 = class_2561.method_43470(var0);
      long var10002 = -6288501190314256261L;
      var6 = var6.method_27696(var1);
      var10001 = -6288348757624466967L;
      print((class_2561)var6);
   }

   public static String stripFormatting(String var0) {
      long var1 = a ^ 35758273817571L;
      long var10001 = -4177003263072811242L;
      return class_124.method_539(var0);
   }

   static {
      long var9 = a ^ 16560453071160L;
      b();
      long var10000 = -7146324776784693637L;
      if (ǘ()) {
         long var10001 = -7146573126348077362L;
         Ѧ(true);
      }

      Cipher var1;
      Cipher var13 = var1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var9 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var2 = 1; var2 < 8; var2++) {
         var10003[var2] = (byte)((int)(var9 << var2 * 8 >>> 56));
      }

      var13.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var0 = new String[8];
      int var6 = 0;
      String var5 = "iñý\u0017\u0085X³'\b?ïÄ\b\u0011\u009fõ\u0092\b\u0080>\u0092ï\u0091\rfo\b\u008f0\f0i¾\u0091M\b?ïÄ\b\u0011\u009fõ\u0092\b\u009a(®Ã\u0084-F\\";
      int var7 = "iñý\u0017\u0085X³'\b?ïÄ\b\u0011\u009fõ\u0092\b\u0080>\u0092ï\u0091\rfo\b\u008f0\f0i¾\u0091M\b?ïÄ\b\u0011\u009fõ\u0092\b\u009a(®Ã\u0084-F\\"
         .length();
      char var4 = '\b';
      int var12 = -1;

      label32:
      while (true) {
         String var14 = var5.substring(++var12, var12 + var4);
         byte var16 = -1;

         while (true) {
            byte[] var8 = var1.doFinal(var14.getBytes("ISO-8859-1"));
            String var21 = a(var8).intern();
            switch (var16) {
               case 0:
                  var0[var6++] = var21;
                  if ((var12 += var4) >= var7) {
                     long var26 = -7143481310538700855L;
                     String var24 = "\u001d";
                     String var27 = var0[6];
                     long var10004 = -7146614456914756203L;
                     String var28 = var27;
                     String var32 = var0[0];
                     long var10005 = -7143481310538700855L;
                     String var33 = var32;
                     long var10006 = -7146614456914756203L;
                     String var36 = "f";
                     String var40 = var0[5];
                     long var10007 = -7143481310538700855L;
                     String var41 = var40;
                     String var44 = var0[2];
                     long var10008 = -7146614456914756203L;
                     String var45 = var44;
                     long var10009 = -7143481310538700855L;
                     String var46 = DispatchException.$("\u0018");
                     String var47 = var0[1];
                     long var10010 = -7146614456914756203L;
                     String var48 = CommandException.$(var47);
                     long var10011 = -7143481310538700855L;
                     String var49 = DispatchException.$("\u0006");
                     String var50 = var0[7];
                     long var10012 = -7146614456914756203L;
                     String var51 = CommandException.$(var50);
                     var10012 = -7142886761475371682L;
                     MESSAGE_COMMANDS = new HashSet<>(List.of(var24, var28, var33, var36, var41, var45, var46, var48, var49, var51));
                     long var29 = -7143481310538700855L;
                     String var25 = DispatchException.$("\u0018");
                     String var30 = var0[4];
                     var10004 = -7146614456914756203L;
                     String var31 = CommandException.$(var30);
                     var10005 = -7143481310538700855L;
                     String var35 = DispatchException.$("\u0006");
                     String var38 = var0[3];
                     var10006 = -7146614456914756203L;
                     String var39 = CommandException.$(var38);
                     var10006 = -7143128415028145748L;
                     REPLY_COMMANDS = new HashSet<>(List.of(var25, var31, var35, var39));
                     return;
                  }

                  var4 = var5.charAt(var12);
                  break;
               default:
                  var0[var6++] = var21;
                  if ((var12 += var4) < var7) {
                     var4 = var5.charAt(var12);
                     continue label32;
                  }

                  var5 = "\u009f6Þ\u0019m_Æ-\b\u008f0\f0i¾\u0091M";
                  var7 = "\u009f6Þ\u0019m_Æ-\b\u008f0\f0i¾\u0091M".length();
                  var4 = '\b';
                  var12 = -1;
            }

            var14 = var5.substring(++var12, var12 + var4);
            var16 = 0;
         }
      }
   }

   public static void print(class_2561 var0, int var1, class_2583 var2, int var3) {
      long var4 = a ^ 43974972923509L;
      a<"Þ">(a<"ý">(8327687401232938097L, var4), var0, var1, var2, var3, 8328250671738924574L, var4);
   }

   public static void print(String var0) {
      long var1 = a ^ 130255893084830L;
      a<"ý">(var0, a<"ß">(1690174124346574746L, var1), 1691585349702607528L, var1);
   }

   public static void Ѧ(boolean var0) {
      ϐ = var0;
   }

   public static boolean ǘ() {
      return ϐ;
   }

   public static boolean З() {
      boolean var0 = ǘ();

      try {
         return !var0;
      } catch (class_151 var1) {
         throw a(var1);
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

   private static int e(long var0, long var2) {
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
               case 0 -> 41;
               case 1 -> 22;
               case 2 -> 23;
               case 3 -> 10;
               case 4 -> 17;
               case 5 -> 54;
               case 6 -> 57;
               case 7 -> 11;
               case 8 -> 20;
               case 9 -> 9;
               case 10 -> 1;
               case 11 -> 38;
               case 12 -> 36;
               case 13 -> 50;
               case 14 -> 28;
               case 15 -> 48;
               case 16 -> 44;
               case 17 -> 59;
               case 18 -> 53;
               case 19 -> 12;
               case 20 -> 62;
               case 21 -> 18;
               case 22 -> 61;
               case 23 -> 8;
               case 24 -> 15;
               case 25 -> 24;
               case 26 -> 37;
               case 27 -> 0;
               case 28 -> 25;
               case 29 -> 19;
               case 30 -> 34;
               case 31 -> 29;
               case 32 -> 5;
               case 33 -> 47;
               case 34 -> 35;
               case 35 -> 45;
               case 36 -> 32;
               case 37 -> 6;
               case 38 -> 16;
               case 39 -> 52;
               case 40 -> 21;
               case 41 -> 2;
               case 42 -> 13;
               case 43 -> 60;
               case 44 -> 14;
               case 45 -> 30;
               case 46 -> 51;
               case 47 -> 58;
               case 48 -> 40;
               case 49 -> 56;
               case 50 -> 26;
               case 51 -> 49;
               case 52 -> 63;
               case 53 -> 55;
               case 54 -> 3;
               case 55 -> 27;
               case 56 -> 42;
               case 57 -> 4;
               case 58 -> 33;
               case 59 -> 31;
               case 60 -> 43;
               case 61 -> 7;
               case 62 -> 46;
               default -> 39;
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

   private static void b() {
      b[0] = "G\b?K&1G\b(\u0017*>]C(\t*+Z2yPsk";
      b[1] = int.class;
      c[1] = "java/lang/Integer";
      b[2] = "d\u001aTuE/y\u000f\fW\u0004\"a\t";
      b[3] = "\u007fRb\u00029pcH`^#dsK+O'luNq\u0002*uy\u000evU8quM+o$i\u007fRv";
      b[4] = "!n5mY`=t71Ct-w| G|+r&mJe'2!&_a'r5mhz\"s \u0010Na:u<$";
      b[5] = "{H\u0003\u000eLhgR\u0001RV|wQJCRtqT\u0010\u000e_m}\u00146UMuqH,A]vUj-";
      b[6] = "#$\u0013u(r?>\u0011)2f/=Z86n)8\u0000u;w%x\u0001/3k?x73;s\u0019\"\u001d7)";
      b[7] = "y@0\u001c9xy@'@5wc\u000b'^5bdzv\u0007b ";
      b[8] = void.class;
      c[8] = "java/lang/Void";
      b[9] = "\u0016\u00001\u0010\u0005\u000b\n\u001a3L\u001f\u001f\u001a\u0019x]\u001b\u0017\u001c\u001c\"\u0010\u0016\u000e\u0010\\%G\u0004\n\u001c\u001fxw9\u0011\r\u001b0W\u0014\u001f\r\u001b9P:\u001f\u0017\u00131[\u0005";
      b[10] = "2?,^+?2?;\u0002'0(t;\u001c'%/\u0005mBsf";
      b[11] = " $\u000fe0\u000f++\u001e*M\u00178,\u0017c";
      b[12] = "(A|E'p(Ak\u0019+\u007f2\nk\u0007+j5{9Y~";
      b[13] = "r\u0001\u0019oh@l\t\u0003 \n\\k\u0014";
      b[14] = "c\u0010QPJxh\u001f@\u001f+vc\u0014DE";
      b[15] = "\u0013\u00160H$Z\u000f\f2\u0014>N\u001f\u000fy\u00059]\u0019J4\t;B\u001d\n3H3W\u001f\u0001'\u0012?@\u0012\u0017y\"?\\\f\u0005#\u0005>j\u0004\u00072\u0016\"F\u0013\n";
      b[16] = boolean.class;
      c[16] = "java/lang/Boolean";
      b[17] = "c\nZy\\;\u007f\u0010X%F/o\u0013\u00134A<iV^8C#m\u0016YyK6o\u001dM#G!b\u000b\u0013\u0014A#a\u0019S3k6o\u001dM#G!b";
      b[18] = "\u0017\u001dc\u001cn)\u0016C\u007f\u001c\u00049IDn&9;WQj\u0016=\"\u0018P\u0012\u001fo(COtA= F-/L9hUUh\u0018}R\u0010FhLf4N\u0014`I\u0004oWKjFk/ROt&";
      b[19] = "\n\u0016\u0002{\u000b*RNW~a*U*Yr\u001f$AL\tz\u0005\";\u001b\u0019}\b7]K\u0011g\u000eM\n[\u0016j\u001b+ZS\fla|JT\u0001y\u0007,BN\u0007\u0003PqQR\u0002d\b)\u0004Wh";
      b[20] = "W|P+p\u001c\u000f$\u0005.\u001a\u001c\b@\u000b\"d\u0012\u001c&[*~\u0014fqK-s\u0001\u0000!C7u{W1D:`\u001d\u00079^<\u001aJ\u0017>S)|\u001a\u001f$US+\n\u0018)@5{\u0002\u0002/:bk\u0005\u000f:\\2c\u001f\t@\u000b\"d\u0012\u001c&[*~\u0014fqK-s\u0001\u0000!C7u{W1D:`\u001d\u00079^<\u001aJ\u0017>S)|\u001a\u001f$US+G\f8P4s\u001fY=:";
      b[21] = "W )\u0000\t)\u0010tm:\u0010<\u0016*sV\"jTs/\u000buh\u00010~X\u00136S8{:H;WphB\u000fo\u0013J";
      b[22] = "V//o\u0004?\tsi}n?\u0010~1lnwSsgi\u000b8P.l\u0010S-W%+h\u0014y\u0013\u001fjn\b?\np*k\f!j";
      b[23] = "J+Sv\u0005sOg^-e&\u001e+u\u0000/IJ<U%\u0007/\u0014n] e";
      b[24] = "In8:d\u0010\u000fix>\u000fV\tv\"ou_8p#au.IkwosLIk=w\u000f";
      b[25] = "z\u001cXV5\u001a:ONMP\u000e!APP+e|\\H\u0016;[:[\b\u0012P";
      b[26] = "\u001ena*\r@^=w1hPO+H1\u0014^L6e?\u0014^E1K?\u000eVM:tVV\u000fSmd-WQOm\u000e";
      b[27] = "v\u000fe\u0018Aw5M&B8{%\u00019\u0018TIrBgN\u0006\u001eu\u0017dEDf2C \u007f\u0006lt\u001a \u0016E.7@Y";
      b[28] = "\u001ds\u0019\u001c\bh\u00162@\u0016d-t;\u001a\u001bTx\u0011t\u0019F_\u0001D2OG\u001dd\u000b1\u0012Ld";
      b[29] = "\u0005R\u00038$YZ\u000eE*NYC\u0003\u001d;N\u001cP\u001c\u0007?~\u0018IS\u0006Gs__\u001a\u001b(3Z[\u0004{";
      b[30] = "WbSdd)S{\u001ce\u001c|\u0007wM\u007fpNV0\u0011'$\u0019Z2A(e|\u00151\u001c#\u001c'\u00187JaudZt\u0010\u0018";
      b[31] = "\rK\u001b_xX\rKQG\u0004UZKq[m^i^OKi:\u000eKW\u000fd\u0000\u000b\u0007ZT\u0004";
      b[32] = "[%&\"\u007f\r\u0004y`0\u0015Лg\u007f;6*\u000f\fz<!uuZk8%u\u001a\u001an<;\u0015";
      b[33] = "V#g\u0015.$A-v\u001aJk=}.\u0014z>X2-IqG\rt{H3\"Bw&CJ";
      b[34] = "'mgYh\u0011`9#cz\bwc64.U!9bc)\u0003'=&\u001bnWc";
      b[35] = "5zx2Luj&> &us+f1&0`4|5\u00164y{}M\u001ffs b+A4{%\u0000pL036x7\u0018t\tsk7Loo-9?I\r44f5Fbt1b+&";
      b[36] = "sr\u00193dC-'R|T\u001c.a\u000be8.~&Z\u0002d@/-\u0012g+Cr&k2m\u0015sd\u000e}nHx\u001d";
      b[37] = "\u0001ET;R\f^\u0019\u0012)8Ƥ=\u001fI/\u0007\u000eV\u001aN8Xt";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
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

   private static Field c(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field d(Class var0, String var1, Class var2) {
      Field var3 = c(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = d(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field g(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = c[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               b[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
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
               var12 = f(1012410075871780L, 0L);
            }
         }
      }
   }

   private static Method c(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method d(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = c(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = d(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method h(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = c[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = f(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = c(var23, var10, var15, var13, var14);
            if (var26 != null) {
               b[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f(1012410075871780L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = d(var27[var18], var10, var15, var13, var14);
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
               var23 = f(1012410075871780L, 0L);
            }
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 210 && var8 != 'E' && var8 != 223 && var8 != 252) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 222) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 253) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 210) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'E') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 223) {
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

   private static Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = b(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/api/utils/ChatUtils" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
