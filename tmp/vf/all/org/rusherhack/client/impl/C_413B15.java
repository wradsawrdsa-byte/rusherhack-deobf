package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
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
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.window.view.RichTextView;
import org.rusherhack.core.utils.MathUtils;
import org.rusherhack.local.LocalAccess;

public final class C_413B15 extends RichTextView {
   private static final SimpleDateFormat M;
   private static final long f = C_D10D50.a(7969316233566422501L, 4701141780719142150L, MethodHandles.lookup().lookupClass()).a(31282398314669L);
   private static final String[] h;
   private static final String[] i;
   private static final Map j = new HashMap(13);
   private static final Object[] z = new Object[33];
   private static final String[] A = new String[33];

   @Override
   public void add(String var1, int var2) {
      long var3 = f ^ 8854112721703L;
      h<"R">(this, h<"j">(var1, 3302252535836428237L, var3), var2, 3301597986872599843L, var3);
   }

   public C_413B15(C_4DBC7D var1, String var2, Window var3) {
      super(var2, var3);
      this.ӿ = var1;
   }

   static {
      long var9 = f ^ 119164201910799L;
      f();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var9 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)((int)(var9 << var1 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[3];
      int var5 = 0;
      String var4 = "Æ¤£¬ä1\u0004÷\u001a»¸´«$æ\u009e8/\u0093ïp6\u0006f·\u0092ë]&?82ÒÏo¡Ú!,\u0012ïlT\u0015\u008b`â\u0089\u0004Z\u0095V±\fÈ\u0092y:%\u0002\rNhûp\u0017\u0006ï\nL*¦º þ)\u0080°4\u0012Z7èèµ\u0099z\u009f\u00adO¨RfÍ\u000f\u0006Co÷\u0081\u0004\u0093K£\u0094)";
      int var6 = "Æ¤£¬ä1\u0004÷\u001a»¸´«$æ\u009e8/\u0093ïp6\u0006f·\u0092ë]&?82ÒÏo¡Ú!,\u0012ïlT\u0015\u008b`â\u0089\u0004Z\u0095V±\fÈ\u0092y:%\u0002\rNhûp\u0017\u0006ï\nL*¦º þ)\u0080°4\u0012Z7èèµ\u0099z\u009f\u00adO¨RfÍ\u000f\u0006Co÷\u0081\u0004\u0093K£\u0094)"
         .length();
      char var3 = 16;
      int var2 = -1;

      while (true) {
         byte[] var8 = var0.doFinal(var4.substring(++var2, var2 + var3).getBytes("ISO-8859-1"));
         String var13 = b(var8).intern();
         byte var10001 = -1;
         var7[var5++] = var13;
         if ((var2 += var3) >= var6) {
            h = var7;
            i = new String[3];
            short var15 = 10406;
            long var16 = 7927239480198580607L ^ var9;
            long var17 = -5405707622715228320L;
            M = new SimpleDateFormat(MathUtils.$("HH:mm:ss.SSS"));
            return;
         }

         var3 = var4.charAt(var2);
      }
   }

   public C_413B15(C_4DBC7D var1, Window var2) {
      super(var2);
      this.ӿ = var1;
   }

   @Override
   public void add(class_2561 var1, int var2) {
      long var3 = f ^ 127070934181068L;
      long var10000 = -3297955967630265065L;
      boolean var5 = C_4DBC7D.Σ();
      Object var9 = var1;
      C_413B15 var10 = this;

      label52: {
         try {
            long var20 = -3298582381940395931L;
            var20 = -3298136976157919183L;
            var12 = var10.ӿ.µ;
            if (!var5) {
               break label52;
            }

            if (var10.ӿ.µ) {
               return;
            }
         } catch (class_151 var8) {
            long var10001 = -3297784334148846062L;
            throw e(var8);
         }

         long var22 = -3298347685762060691L;
         String var13 = var1.getString();
         short var23 = 4925;
         long var10002 = 5021751074216547365L ^ var3;
         var10002 = -3298870793283855965L;
         String var24 = "\\\\u0000";
         var10002 = -3298511938987942386L;
         var12 = var13.contains(var24);
      }

      label57: {
         label41: {
            label40: {
               try {
                  if (!var5) {
                     break label41;
                  }

                  if (!var12) {
                     break label40;
                  }
               } catch (class_151 var7) {
                  long var25 = -3297784334148846062L;
                  throw e(var7);
               }

               short var14 = 20648;
               long var26 = 6567169443966375857L ^ var3;
               var26 = -3299436040176481025L;
               String var15 = "8rjffka'ph$uai`bv'pomt$tpumic9";
               var26 = -3298729836474583002L;
               var9 = class_2561.method_43470(var15);
            }

            try {
               var16 = var10;
               if (!var5) {
                  break label57;
               }

               long var30 = -3298582381940395931L;
               var30 = -3298753222046167021L;
               var30 = -3297990381589908620L;
               Boolean var17 = (Boolean)var10.ӿ.Ў.getValue();
               var30 = -3298644172842165961L;
               var12 = var17;
            } catch (class_151 var6) {
               long var29 = -3297784334148846062L;
               throw e(var6);
            }
         }

         if (var12) {
            var10000 = -3298409130677290269L;
            long var34 = -3298232390733979853L;
            class_5250 var19 = Module_BA5656.A.ͽ();
            long var37 = -3297865244035227748L;
            var9 = var19.method_10852((class_2561)var9);
         }

         var16 = this;
      }

      var16.add((class_2561)var9, var2);
   }

   private static class_151 e(class_151 var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 21798;
      if (i[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])j.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               j.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/C_413B15", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = h[var5].getBytes("ISO-8859-1");
         i[var5] = b(((Cipher)var4[0]).doFinal(var9));
      }

      return i[var5];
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
         throw new RuntimeException("org/rusherhack/client/impl/C_413B15" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int u(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (A[var4] != null) {
         return var4;
      } else {
         Object var5 = z[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 20;
               case 1 -> 28;
               case 2 -> 21;
               case 3 -> 18;
               case 4 -> 59;
               case 5 -> 6;
               case 6 -> 26;
               case 7 -> 34;
               case 8 -> 62;
               case 9 -> 10;
               case 10 -> 60;
               case 11 -> 39;
               case 12 -> 25;
               case 13 -> 58;
               case 14 -> 5;
               case 15 -> 41;
               case 16 -> 51;
               case 17 -> 56;
               case 18 -> 63;
               case 19 -> 14;
               case 20 -> 31;
               case 21 -> 50;
               case 22 -> 30;
               case 23 -> 57;
               case 24 -> 44;
               case 25 -> 53;
               case 26 -> 47;
               case 27 -> 61;
               case 28 -> 15;
               case 29 -> 54;
               case 30 -> 11;
               case 31 -> 29;
               case 32 -> 55;
               case 33 -> 36;
               case 34 -> 22;
               case 35 -> 40;
               case 36 -> 9;
               case 37 -> 2;
               case 38 -> 0;
               case 39 -> 33;
               case 40 -> 13;
               case 41 -> 16;
               case 42 -> 42;
               case 43 -> 37;
               case 44 -> 17;
               case 45 -> 19;
               case 46 -> 43;
               case 47 -> 38;
               case 48 -> 23;
               case 49 -> 49;
               case 50 -> 45;
               case 51 -> 8;
               case 52 -> 32;
               case 53 -> 7;
               case 54 -> 12;
               case 55 -> 1;
               case 56 -> 35;
               case 57 -> 27;
               case 58 -> 46;
               case 59 -> 48;
               case 60 -> 24;
               case 61 -> 4;
               case 62 -> 52;
               default -> 3;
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

            A[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void f() {
      z[0] = "w,Q(\u001b\u001ak6St\u0001\u000e{5\u0018e\u0005\u0006}0B(\u0000\u0002h2\u0018ѕ";
      z[1] = "\u00110\u000e'[P\u00110\u0019{W_\u000b{\u0019eWJ\f\nO;\u0003\t";
      z[2] = "\u001b\\ yZJ\u0007F\"%@^\u0017Ei4DV\u0011@3yAR\u0004Bi΄";
      z[3] = boolean.class;
      A[3] = "java/lang/Boolean";
      z[4] = "\\{ni,h@al56|Pb'$1oV'z\"*iZgni\rxG}`)9";
      z[5] = "t)\u0004<,x\u007f&\u0015sMvt-\u0011)";
      z[6] = "w7\u0000v *w7\u0017*,%m|\u00174,0j\rFm{r";
      z[7] = "7\u001c\b\t\u001dT+\u0006\nU\u0007@;\u0005AD\u0003H=\u0000\u001b\t\u0006L(\u0002Aӏ";
      z[8] = "F|T\rJfF|CQFi\\7COF|[F\u0011\u0016\u0016";
      z[9] = "14N69=-.Lj#)=-\u0007{$:;h\\l\"$-hdy? \u000b2@t8";
      z[10] = "kc.w\u0005G`l?8x_sk6q";
      z[11] = "\u0007\u001c%\n[5\u001b\u0006'VA!\u000b\u0005lGF2\r@1A]4\u0001\u0000%\nk/\u0007\u0002'EG\u0013\r\u001a6MG'";
      z[12] = "x\f\\\rD\u001fs\u0003MB(\u001c}\u0001O\r\u0004";
      z[13] = "H/\".M\u007fC 3a {C<\u0007*\u0012fG 7*";
      z[14] = "FN=B3ZZT?\u001e)NJWt\u000f-FLR.B _@\u0012(\t/KLNt(3N^q5\b$";
      z[15] = int.class;
      A[15] = "java/lang/Integer";
      z[16] = void.class;
      A[16] = "java/lang/Void";
      z[17] = "|\u0002%\u001d^<\u007f\u0001*}̕S`@&\u000f\u001bcpAq}";
      z[18] = "D:-NA\bC~\u007fS'ß}~!\u0014[R\u0017y+\u0017E";
      z[19] = "\\5z\u007f!M\u0004rth\u0018\u0014\f&K1c\u0017\u001b/wu#\u000f\u0001J\"kd\u0005\u0019q%jf\u001d` th)G]293e}";
      z[20] = "6\u0018^_0`q\u000f\f\u0011\u000ei`\r8Hj{`q]\\5ak\u001d]\u001b?}\r";
      z[21] = "\u0006Z\u000fha\b\u0001\u001e]u\u0007ω?\u001e\u00032{RU\u0019\t1eb";
      z[22] = "\u0004RY(x*\u0014S\u000eZfw\u0003NQ6T#G\u001e\u000b`\u0003&\u0004DM??bD\\WZxf\u0010\\MjhgG.";
      z[23] = "qT\u000f/\u0019D)\u0013\u00018 \u0019M\u0016D\"F\u000e/R\u00017XtpQA;Z\u00164\u0014T% ";
      z[24] = "b$7\fd|f!+\\\n,\\y \\7j-'t\u000bu\u0000c)#\r`q=}tO\n";
      z[25] = "_\u0017#+\trXSq6oОfYp&Si\u0018\u00079 \r";
      z[26] = "ni zS6*)8`6o?n*fZ]n)v>\u000e\nm}&<\\{3)q~6q.}8z\u0006a/*J";
      z[27] = "\u0011{PDdJ\u0019$\u0000\u0014\u0002\u001fF}U\u0010k\u0013\u007fsU\u0000ou\u001b}\t\u00012\u001f\u001cw\n\u001f\u0002";
      z[28] = "0O\u001d<8\u0018h\b\u0013+\u0001ӟ\f\tR%cNf\u000e\u0016w~";
      z[29] = ")Z\u0003=\u001bhw\u000eT\u007fqrqS\u0013i\u0010\u007fm5^k\u0018toX\u0013|H~\u0016\u000f\b8\r)|\b\u0002;\u0013\u0019";
      z[30] = "5\nHd\b-6\tG\u0004\u007fB5\nHd\b-6\tG";
      z[31] = "\n\b>>%\u0017NH&$@D[\u000f\u000f9:JP\u001cTz/G\u000b\u0019%${\u0010Is";
      z[32] = "t\u000b\u0018c\u001a\u001af@Dc \b\u001d\rN?\u001dNlS\u001ah_$\"]MnJU|\t\u001a, ";
   }

   private static Class v(long var0, long var2) {
      Class var5 = null;
      int var4 = u(var0, var2);
      Object var6 = z[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(A[var4]);
            z[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field k(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field l(Class var0, String var1, Class var2) {
      Field var3 = k(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = l(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field w(long var0, long var2) {
      int var4 = u(var0, var2);
      Object var5 = z[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = A[var4];
         int var7 = var6.indexOf(8);
         Class var8 = v(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = v(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = k(var12, var10, var11);
            if (var13 != null) {
               z[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = l(var14[var15], var10, var11);
                  if (var13 != null) {
                     z[var4] = var13;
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
               var12 = v(389601915197248L, 0L);
            }
         }
      }
   }

   private static Method k(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method l(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = k(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = l(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method x(long var0, long var2) {
      int var4 = u(var0, var2);
      Object var5 = z[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = A[var4];
         int var7 = var6.indexOf(8);
         Class var8 = v(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = v(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = k(var23, var10, var15, var13, var14);
            if (var26 != null) {
               z[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = v(389601915197248L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = l(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     z[var4] = var19;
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
               var23 = v(389601915197248L, 0L);
            }
         }
      }
   }

   private static MethodHandle f(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 224 && var8 != 198 && var8 != 'b' && var8 != 254) {
            var11 = x(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'R') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'j') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = w(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 224) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 198) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'b') {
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

   private static Object f(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = f(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite h(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("f".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_413B15" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
