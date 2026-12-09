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
import org.rusherhack.client.api.feature.command.arg.BlockReference;
import org.rusherhack.client.impl.C_78E698;
import org.rusherhack.client.impl.C_A4B63F;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.local.LocalAccess;

public final class BlockListSetting$2 extends AbstractCommand {
   private static final long a = C_D10D50.a(-4414873954669417089L, 8979190005993865074L, MethodHandles.lookup().lookupClass()).a(37850800419224L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final Object[] g = new Object[22];
   private static final String[] h = new String[22];

   public BlockListSetting$2(BlockListSetting var1, AbstractCommand var2, String var3, String var4) {
      super(var2, var3, var4);
      this.this$0 = var1;
   }

   @CommandExecutor
   @CommandExecutor$Argument({"block"})
   public String removeBlock(BlockReference var1) {
      long var2 = a ^ 92675891762703L;
      BlockListSetting$2 var4 = this;
      long var10001 = -451578032963692572L;
      String var6 = var1.description();

      try {
         var10001 = -451128313977783787L;
         long var10002 = -451148589474914608L;
         if (b<"M">(var4.this$0, var1.blocks(), -451554300534600106L, var2)) {
            short var8 = 882;
            var10001 = 2584377213359439219L ^ var2;
            var10001 = -451756127438500849L;
            String var9 = C_78E698.ġ("U0j:q0cue9h6lu\"&'3u:jus=bu\"&'9n&s");
            int var21 = 1;
            Object[] var17 = new Object[2];
            var21 = (boolean)1;
            var21 = 3 >> 2;
            int var28 = 1;
            var17[var21] = var6;
            var21 = 2 ^ 3;
            var28 = 2 ^ 3;
            long var30 = -451128313977783787L;
            long var31 = -451258368327665411L;
            var17[var21] = var4.this$0.getDisplayString();
            return b<"¢">(var9, var17, -451414149658559025L, var2);
         }
      } catch (class_151 var5) {
         var10001 = -451442862295092470L;
         throw a(var5);
      }

      short var10000 = 20137;
      var10001 = 672974082208133289L ^ var2;
      var10001 = -451280661912523016L;
      String var7 = C_A4B63F.U("<enc:289a70a>");
      int var10003 = 1;
      Object[] var14 = new Object[2];
      var10003 = (boolean)1;
      var10003 = 3 >> 2;
      int var10005 = 1;
      var14[var10003] = var6;
      var10003 = 4 ^ 5;
      var10005 = 4 ^ 5;
      long var26 = -451128313977783787L;
      long var27 = -451258368327665411L;
      var14[var10003] = this.this$0.getDisplayString();
      return b<"¢">(var7, var14, -451414149658559025L, var2);
   }

   static {
      a();
      long var0 = a ^ 24665305895571L;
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
      String var6 = "Òª¨\u0084læð\u009dÞ \u0081\u0003\u0091\u009e¥þ\tL¯w\r(?êþÊ§\u0089\u0098dã@å\u0094¬8ò\b\u0096øÉÆ\u008bÇûävYi_]\u0099 8åDs\u009czdÅM;¤8\nµß\u000b\u0002®\u0004ð\u0098°a\u0001}Il\u00839\u0096à\f\u0097Ó\u0092/\u008bì_%!v\u000f«´ø\u0015n\u0016µ\u009cß\b\u001c\t®U7S\u0097N%Ç6O»®±";
      int var8 = "Òª¨\u0084læð\u009dÞ \u0081\u0003\u0091\u009e¥þ\tL¯w\r(?êþÊ§\u0089\u0098dã@å\u0094¬8ò\b\u0096øÉÆ\u008bÇûävYi_]\u0099 8åDs\u009czdÅM;¤8\nµß\u000b\u0002®\u0004ð\u0098°a\u0001}Il\u00839\u0096à\f\u0097Ó\u0092/\u008bì_%!v\u000f«´ø\u0015n\u0016µ\u009cß\b\u001c\t®U7S\u0097N%Ç6O»®±"
         .length();
      char var5 = '@';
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 18361;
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
            throw new RuntimeException("org/rusherhack/client/api/setting/BlockListSetting$2", var10);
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
         throw new RuntimeException("org/rusherhack/client/api/setting/BlockListSetting$2" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 45;
               case 1 -> 0;
               case 2 -> 28;
               case 3 -> 63;
               case 4 -> 61;
               case 5 -> 43;
               case 6 -> 57;
               case 7 -> 19;
               case 8 -> 11;
               case 9 -> 23;
               case 10 -> 22;
               case 11 -> 38;
               case 12 -> 29;
               case 13 -> 27;
               case 14 -> 48;
               case 15 -> 8;
               case 16 -> 2;
               case 17 -> 31;
               case 18 -> 17;
               case 19 -> 39;
               case 20 -> 56;
               case 21 -> 50;
               case 22 -> 60;
               case 23 -> 4;
               case 24 -> 15;
               case 25 -> 12;
               case 26 -> 54;
               case 27 -> 42;
               case 28 -> 59;
               case 29 -> 34;
               case 30 -> 18;
               case 31 -> 9;
               case 32 -> 14;
               case 33 -> 36;
               case 34 -> 47;
               case 35 -> 35;
               case 36 -> 10;
               case 37 -> 41;
               case 38 -> 37;
               case 39 -> 53;
               case 40 -> 55;
               case 41 -> 33;
               case 42 -> 44;
               case 43 -> 5;
               case 44 -> 7;
               case 45 -> 32;
               case 46 -> 26;
               case 47 -> 13;
               case 48 -> 24;
               case 49 -> 40;
               case 50 -> 49;
               case 51 -> 46;
               case 52 -> 52;
               case 53 -> 58;
               case 54 -> 6;
               case 55 -> 51;
               case 56 -> 62;
               case 57 -> 1;
               case 58 -> 30;
               case 59 -> 3;
               case 60 -> 20;
               case 61 -> 25;
               case 62 -> 16;
               default -> 21;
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
      g[0] = "\u0011v\u000fs\u007fh\rl\r/e|\u001doF>bo\u001b*\u001b8yi\u0017j\u000fsAt\rp;8yi\u0017j\u000f";
      g[1] = "qa\u0006S;y\u0004A\r\\*6eO\u0006W.l\u0011";
      g[2] = boolean.class;
      h[2] = "java/lang/Boolean";
      g[3] = "JhR\u001bU\u001aVrPGO\u000eFq\u001bVK\u0006@tA\u001bN\u0002Uv\u001bΜ";
      g[4] = "C\u0013zC\u0005\u0012H\u001ck\fx\n[\u001bbE";
      g[5] = "9XwzLj%Bu&V~5A>7Rv3Ddz_o?\u0004c1Jk?Dwz|s9I{\u0018Wl\"yu Jv8M4f";
      g[6] = "\u0007v\u007f\u0005N\b\u001bl}YT\u001c\u000bo6HP\u0014\rjl\u0005]\r\u0001*kNH\t\u0001j\u007f\u0005~\u0011\u0007gsgU\u000e\u001cW}_H\u0014\u0006c";
      g[7] = "aIJ~/K}SH\"5_mP\u000331WkUY~4S~W\u0003Ĭ";
      g[8] = "i_x]\fpuEz\u0001\u0016deF1\u0010\u0012lcCk]\u001fuo\u0003y\u0016\u001fqs_z]\u001djk@~\u001d\u001a+g_x]<iiNt!\u001bcc_z\u001d\u001d`";
      g[9] = "p5\u0012;eA\u0005\u0015\u00194t\u000ed\u001b\u0012?pT\u0010";
      g[10] = "\u0011iPr.\n\u0011iG.\"\u0005\u000b\"G0\"\u0010\fS\u0015ir";
      g[11] = "\u0004\u0014Q7>N21Q7)\u0012>>K|)\f>+L\rxRk`\u0004";
      g[12] = ";7 :nz081u\u000ft;35/";
      g[13] = "hQ*e;c+P0|IĬUSte'gkX0|9\u0005nP(o+;e\u00141qI";
      g[14] = "5wT^z:0j\u0016;<(5}\u0010V\u000f!4\u001aPVx{ob\nT=#P#\u0011\u0003\"=3 \u0013C=E";
      g[15] = "%PV\u0012\u001f\u0013\"V\u001b\u0019#Ov\u0017\rSB[g\r\u0001O#\u0018#\b\bK\u001d\u0013g\u0011\u0016)";
      g[16] = "|=f\u001a\u001bVwy\u007f\u0004y\u0006 \u007fg\u001d\u0005h|=f\u001a\u001bVwy\u007f\u0004yV*;<K\u0001\f(~dtBP#k`JI\u0014:u\u0002";
      g[17] = "\u0013ou>fE\u0011,wg\u001bQ(\"r9!\u0000Jz~h}8\u0017|(8#ZOpyd\u001b";
      g[18] = "\u001c@\u0018\u001abn\u0019]Z\u007f1|\u0005aC\u0004&u\u0010\\y\u0003$p\u001fB\"Dfu\u0017O\u001cO\"l\t-";
      g[19] = "P;Bo\u0002{Q?NusXj;\u0019w\u001dgT0]n\u0003\u0005Q8E}\u0011;Z|\\cs";
      g[20] = "o^KV\tWm\u001dI\u000ftV4MVFL*h\u0013A\u0001\u0017HhCH[";
      g[21] = "R\u0015(1(\u000eU\u0013e:\u0014T\bNsio>SRehmX\u000eJd2\u0014";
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
               var12 = b(896925796692796L, 0L);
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
               var23 = b(896925796692796L, 0L);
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
               var23 = b(896925796692796L, 0L);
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
         if (var8 != 'T' && var8 != 234 && var8 != 'm' && var8 != 230) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'M') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 162) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'T') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 234) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'm') {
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
         throw new RuntimeException("org/rusherhack/client/api/setting/BlockListSetting$2" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
