package org.rusherhack.core.event.stage;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.client.impl.render.C_1DE792;
import org.rusherhack.core.notification.type.Notification;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public enum Stage {
   ON,
   POST,
   ALL,
   PRE,
   DEFAULT;

   // $VF: synthetic field
   private static final Stage[] ѻ;
   private final int Ⱥ;
   private static Setting[] Ӄ;
   private static final long a = C_D10D50.a(-5426653047632174858L, 2288521347355139357L, MethodHandles.lookup().lookupClass()).a(78022536035040L);
   private static final Object[] b = new Object[28];
   private static final String[] c = new String[28];

   public int getId() {
      long var1 = a ^ 15890192799185L;
      long var10001 = 5300064683238068266L;
      return this.Ⱥ;
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var20 = a ^ 110600795381030L;
      a();
      long var10000 = -9117364974666622567L;
      if (ɕ() == null) {
         a<"y">(new Setting[5], -9116677812527315876L, var20);
      }

      Cipher var12;
      Cipher var24 = var12 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var20 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var13 = 1; var13 < 8; var13++) {
         var10003[var13] = (byte)((int)(var20 << var13 * 8 >>> 56));
      }

      var24.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var11 = new String[5];
      int var17 = 0;
      String var16 = "\u0016I;_\u00adÝb9\bµ\u0085ÈJt\u0086ÐÛ\b?\u001b\u0091E¤?\u001bÆ";
      int var18 = "\u0016I;_\u00adÝb9\bµ\u0085ÈJt\u0086ÐÛ\b?\u001b\u0091E¤?\u001bÆ".length();
      char var15 = '\b';
      int var23 = -1;

      label51:
      while (true) {
         String var25 = var16.substring(++var23, var23 + var15);
         int var10001 = -1;

         while (true) {
            byte[] var19 = var12.doFinal(var25.getBytes("ISO-8859-1"));
            String var35 = a(var19).intern();
            switch (var10001) {
               case 0:
                  var11[var17++] = var35;
                  if ((var23 += var15) >= var18) {
                     Cipher var1;
                     Cipher var27 = var1 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var20 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var2 = 1; var2 < 8; var2++) {
                        var10003[var2] = (byte)((int)(var20 << var2 * 8 >>> 56));
                     }

                     var27.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var0 = new long[2];
                     int var4 = 0;
                     String var5 = "8ðZ}Ô²Bô\u0092\u001c\u0017ÈQ\u0093Í\b";
                     int var6 = "8ðZ}Ô²Bô\u0092\u001c\u0017ÈQ\u0093Í\b".length();
                     byte var3 = 0;

                     do {
                        var10001 = var3;
                        var3 += 8;
                        byte[] var7 = var5.substring(var10001, var3).getBytes("ISO-8859-1");
                        var10001 = var4++;
                        long var8 = ((long)var7[0] & 255L) << 56
                           | ((long)var7[1] & 255L) << 48
                           | ((long)var7[2] & 255L) << 40
                           | ((long)var7[3] & 255L) << 32
                           | ((long)var7[4] & 255L) << 24
                           | ((long)var7[5] & 255L) << 16
                           | ((long)var7[6] & 255L) << 8
                           | (long)var7[7] & 255L;
                        byte[] var10 = var1.doFinal(
                           new byte[]{
                              (byte)((int)(var8 >>> 56)),
                              (byte)((int)(var8 >>> 48)),
                              (byte)((int)(var8 >>> 40)),
                              (byte)((int)(var8 >>> 32)),
                              (byte)((int)(var8 >>> 24)),
                              (byte)((int)(var8 >>> 16)),
                              (byte)((int)(var8 >>> 8)),
                              (byte)((int)var8)
                           }
                        );
                        long var10004 = ((long)var10[0] & 255L) << 56
                           | ((long)var10[1] & 255L) << 48
                           | ((long)var10[2] & 255L) << 40
                           | ((long)var10[3] & 255L) << 32
                           | ((long)var10[4] & 255L) << 24
                           | ((long)var10[5] & 255L) << 16
                           | ((long)var10[6] & 255L) << 8
                           | (long)var10[7] & 255L;
                        byte var50 = -1;
                        var0[var10001] = var10004;
                     } while (var3 < var6);

                     String var39 = var11[1];
                     long var51 = -9116478515699101815L;
                     String var40 = Notification.$(var39);
                     int var52 = 3 & 4;
                     boolean var10005 = true;
                     int var10006 = 1;
                     PRE = new Stage(-1);
                     String var41 = var11[0];
                     long var53 = -9115963263896440290L;
                     String var42 = C_1DE792.Ǥ(var41);
                     int var57 = 1;
                     ON = new Stage(3 ^ 3);
                     String var43 = var11[4];
                     long var54 = -9116478515699101815L;
                     String var44 = Notification.$(var43);
                     var10005 = true;
                     var10006 = 4 ^ 5;
                     POST = new Stage(4 ^ 5);
                     String var45 = var11[2];
                     long var55 = -9115963263896440290L;
                     String var46 = C_1DE792.Ǥ(var45);
                     var10005 = true;
                     var57 = (int)var0[1];
                     boolean var64 = true;
                     ALL = new Stage(var57);
                     String var47 = var11[3];
                     long var56 = -9116478515699101815L;
                     String var48 = Notification.$(var47);
                     var10005 = true;
                     var57 = (int)var0[0];
                     var64 = true;
                     DEFAULT = new Stage(var57);
                     var10000 = -9117517413698630867L;
                     return;
                  }

                  var15 = var16.charAt(var23);
                  break;
               default:
                  var11[var17++] = var35;
                  if ((var23 += var15) < var18) {
                     var15 = var16.charAt(var23);
                     continue label51;
                  }

                  var16 = "ä\u0013Û\u009b\u009a³\u001e$\b.\u009dÞ³\u008c\tô\u008d";
                  var18 = "ä\u0013Û\u009b\u009a³\u001e$\b.\u009dÞ³\u008c\tô\u008d".length();
                  var15 = '\b';
                  var23 = -1;
            }

            var25 = var16.substring(++var23, var23 + var15);
            var10001 = 0;
         }
      }
   }

   private Stage(int var3) {
      this.Ⱥ = var3;
   }

   public static Stage getStage(int var0) {
      long var1 = a ^ 140324214265292L;

      label34: {
         label33: {
            Stage var7;
            try {
               switch (var0) {
                  case -1:
                     long var6 = -8532089964319665877L;
                     var7 = PRE;
                     break;
                  case 0:
                     break label34;
                  case 1:
                     break label33;
                  default:
                     return null;
               }
            } catch (class_151 var4) {
               long var10001 = -8534177832011612039L;
               throw a(var4);
            }

            try {
               while (false) {
               }

               return var7;
            } catch (class_151 var3) {
               long var8 = -8534177832011612039L;
               throw a(var3);
            }
         }

         long var10000 = -8533487886366988055L;
         return POST;
      }

      long var5 = -8534195295357596441L;
      return ON;
   }

   public static void Δ(Setting[] var0) {
      Ӄ = var0;
   }

   public static Setting[] ɕ() {
      return Ӄ;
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
               case 0 -> 28;
               case 1 -> 24;
               case 2 -> 50;
               case 3 -> 33;
               case 4 -> 35;
               case 5 -> 21;
               case 6 -> 40;
               case 7 -> 16;
               case 8 -> 8;
               case 9 -> 63;
               case 10 -> 58;
               case 11 -> 30;
               case 12 -> 46;
               case 13 -> 42;
               case 14 -> 44;
               case 15 -> 60;
               case 16 -> 7;
               case 17 -> 38;
               case 18 -> 57;
               case 19 -> 52;
               case 20 -> 59;
               case 21 -> 26;
               case 22 -> 45;
               case 23 -> 15;
               case 24 -> 20;
               case 25 -> 51;
               case 26 -> 31;
               case 27 -> 6;
               case 28 -> 25;
               case 29 -> 47;
               case 30 -> 32;
               case 31 -> 41;
               case 32 -> 43;
               case 33 -> 17;
               case 34 -> 18;
               case 35 -> 39;
               case 36 -> 27;
               case 37 -> 62;
               case 38 -> 5;
               case 39 -> 54;
               case 40 -> 19;
               case 41 -> 36;
               case 42 -> 29;
               case 43 -> 11;
               case 44 -> 37;
               case 45 -> 61;
               case 46 -> 2;
               case 47 -> 14;
               case 48 -> 23;
               case 49 -> 22;
               case 50 -> 9;
               case 51 -> 4;
               case 52 -> 0;
               case 53 -> 48;
               case 54 -> 56;
               case 55 -> 1;
               case 56 -> 34;
               case 57 -> 3;
               case 58 -> 12;
               case 59 -> 13;
               case 60 -> 10;
               case 61 -> 53;
               case 62 -> 55;
               default -> 49;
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
      b[0] = "HTx-\u0006\u0017TNzq\u001c\u0003DM1`\u001b\u0010B\bzu\u0011\fS\blw\u0015\u0005B\bLw\u0015\u0005B";
      b[1] = "d]f\u0004\rLd]qX\u0001C~\u0016qF\u0001Vyg#\u001fQ";
      b[2] = "bGE\u000b,g~]GW6sn^\fF2{h[V\u000b7\u007f}Y\fW;|iPP\u000bտ";
      b[3] = "\u0018HkqrT\u0013Gz>\u000fL\u0000@sw";
      b[4] = "\u00159.\u0012-\u0010<\u00002\b/L&\u0014\"\u000bd]!\u0007$N9[:\u0001(\u000e-\u0010\u001d\u00105\u0014#P)N";
      b[5] = void.class;
      c[5] = "java/lang/Void";
      b[6] = "\u00036\u0007\fFB\u001f,\u0005P\\V\u000f/NA[E\tj\u000eM@^\n-\u0003C@^\u0003*NVMG\tj.M@^\n-\u0003C@^\u0003*";
      b[7] = "\\\u0004p!\u0013\u0014u=l;\u0011Ho)|8ZYh:z}\u0011Lb&k}\u0007Nf/z}'Nf/zh";
      b[8] = "\u0011Q$v_r8h8l].\"|(o\u0016?%o.*K9>i\"j_r\u0019x?pQ2-&";
      b[9] = "V(,}\r7]'=2f5I$";
      b[10] = "\u001e\u0019N,y1\u0015\u0016_c\u00141\u0015\u000bK";
      b[11] = "\u000fB^((\u0006&{B2*Z<oR1aK;|Tt*^1`Et<\\5iTt\u001c\\5iTa";
      b[12] = int.class;
      c[12] = "java/lang/Integer";
      b[13] = "EEx\u001d|\u001dNJiR\u001d\u0013EAm\b";
      b[14] = ";X8kx./R`\u0007ZJ\u0019#l|9|.\u001dxva";
      b[15] = "\u001aaT\u0018;j\u0018#K\fQƷ# \\\n3gSsN[.[\u0019sZ\u0007m+Ja\u000b\u001aQ";
      b[16] = ">UE\u0011\u0015f*_\u001d}(\u001eQA\u0005F\u0003\"oU\u000f\u001e";
      b[17] = ".1Y\n\u0016-:;\u0001f%W\u0005J\r\u001dW\u007f;t\u0019\u0017\u000f";
      b[18] = "98:\u0000~J-2blȶtf |\fh\u001b&8n\u0016";
      b[19] = "Y4Hy\u0003}M>\u0010\u0015\u0010C\u000fq\u001aw\b!Jq\f\u007fyz\b&\u0011d\u001b?\b0\u0019\u0015";
      b[20] = "i_-F[\u0006}Uu*ђ89Xp\u0013QS;Y-Q";
      b[21] = "\"(!v)E6\"y\u001aϏ{p!%#.\u0005-ob{S@28*x1\u0019|.`\u001a";
      b[22] = "\u001eKtS/\u0001\u0018\\kU\u0013Q\"\u001dlBqARN~\u0013l}\u0018NjO/\rK\\;R\u0013";
      b[23] = "&\\]\u0002A|\u007fK\bH/3qH\u001c^h#\u0018\u0013\u000e\u000fU hE\u0011P\u001fM\"E\u000eQ\u0013=qW_L/sh\u0010P]\u001e*\u007fE\u001a3";
      b[24] = "\u0011'~46T\u0005-&X\u0000'0\u0015\u0018\u001c\u0010j\u0011'~46T\u0005-&";
      b[25] = "\rVm\u0003\u0007\u0002\u0019\\5o\u008c<]Q0V\rW_Pm\u0014}";
      b[26] = "5Q\u0004$v\t![\\HTp\u0001v?'w\f6P\u00013}T";
      b[27] = "5z8x\\R!p`\u0014ɻlgs<-[\u0012:={u&";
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
               var12 = b(944364916998046L, 0L);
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
               var23 = b(944364916998046L, 0L);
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
               var23 = b(944364916998046L, 0L);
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
         if (var8 != 204 && var8 != 197 && var8 != 211 && var8 != 243) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'z') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'y') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 204) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 197) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 211) {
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
         throw new RuntimeException("org/rusherhack/core/event/stage/Stage" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
