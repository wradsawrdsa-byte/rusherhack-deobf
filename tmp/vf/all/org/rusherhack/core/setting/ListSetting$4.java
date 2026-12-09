package org.rusherhack.core.setting;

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
import org.rusherhack.client.impl.C_A4B63F;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.local.LocalAccess;

public final class ListSetting$4 extends AbstractCommand {
   private static final long a = C_D10D50.a(-8792058538691750446L, -4968990333128852856L, MethodHandles.lookup().lookupClass()).a(254595217839954L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final Object[] g = new Object[17];
   private static final String[] h = new String[17];

   @CommandExecutor
   @CommandExecutor$Argument({"element"})
   public String remove(T var1) {
      long var2 = a ^ 56232586141040L;
      ListSetting$4 var4 = this;
      ListSetting$4 var10000 = this;
      long var10002 = -2969315443825409196L;
      long var10003 = -2969056818392741595L;
      String var6 = this.this$0.getElementDisplayName(var1);

      try {
         long var12 = -2969315443825409196L;
         var10002 = -2969094351690761135L;
         if (var10000.this$0.remove(var1)) {
            short var10 = 6965;
            var12 = 5503698057157726372L ^ var2;
            var12 = -2968699207502171942L;
            String var11 = "F y*b pe164#f*ye`-qe164)}6`";
            boolean var24 = true;
            Object[] var18 = new Object[2];
            boolean var25 = true;
            int var26 = 3 >> 2;
            int var31 = 1;
            var18[var26] = var6;
            int var27 = 4 ^ 5;
            var31 = 4 ^ 5;
            long var33 = -2969315443825409196L;
            long var34 = -2969472628965390973L;
            var18[var27] = var4.this$0.getDisplayString();
            return b<"à">(var11, var18, -2969504103688843018L, var2);
         }
      } catch (class_151 var5) {
         long var10001 = -2969184453493887427L;
         throw a(var5);
      }

      short var8 = 22318;
      long var13 = 6240997407005547710L ^ var2;
      var13 = -2969418205177525255L;
      String var9 = C_A4B63F.U("<enc:746fbd08>");
      boolean var20 = true;
      Object[] var15 = new Object[2];
      boolean var21 = true;
      int var22 = 3 ^ 3;
      int var10005 = 1;
      var15[var22] = var6;
      int var23 = 3 >> 1;
      var10005 = 3 >> 1;
      long var29 = -2969315443825409196L;
      long var30 = -2969472628965390973L;
      var15[var23] = this.this$0.getDisplayString();
      return b<"à">(var9, var15, -2969504103688843018L, var2);
   }

   public ListSetting$4(ListSetting var1, AbstractCommand var2, String var3, String var4) {
      super(var2, var3, var4);
      this.this$0 = var1;
   }

   static {
      a();
      long var0 = a ^ 87231796042540L;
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
      String var6 = "Ô\u0088)úÙ¡\u0004\u0085\u0016_½¤\n´t@\u0085ùí\u009eW\fN&tåüL;ß\u0090æ`ÍäÙ\u0089)z ýÂTÒ\u0091\u0093kb\u0014\u000bÇ\u0085Øw`ý0u!ýX\u0006T\u001c¬SXÐ\u0084¼\u0084<+\u000e¨6%u«\u000bo\\JFR\u000evÑ§1vüôeëJg¼ÓZ0\u0098ÑlO";
      int var8 = "Ô\u0088)úÙ¡\u0004\u0085\u0016_½¤\n´t@\u0085ùí\u009eW\fN&tåüL;ß\u0090æ`ÍäÙ\u0089)z ýÂTÒ\u0091\u0093kb\u0014\u000bÇ\u0085Øw`ý0u!ýX\u0006T\u001c¬SXÐ\u0084¼\u0084<+\u000e¨6%u«\u000bo\\JFR\u000evÑ§1vüôeëJg¼ÓZ0\u0098ÑlO"
         .length();
      char var5 = '8';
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 7513;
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
            throw new RuntimeException("org/rusherhack/core/setting/ListSetting$4", var10);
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
         throw new RuntimeException("org/rusherhack/core/setting/ListSetting$4" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 33;
               case 1 -> 27;
               case 2 -> 6;
               case 3 -> 34;
               case 4 -> 62;
               case 5 -> 10;
               case 6 -> 5;
               case 7 -> 38;
               case 8 -> 42;
               case 9 -> 30;
               case 10 -> 60;
               case 11 -> 3;
               case 12 -> 12;
               case 13 -> 46;
               case 14 -> 2;
               case 15 -> 49;
               case 16 -> 43;
               case 17 -> 57;
               case 18 -> 51;
               case 19 -> 37;
               case 20 -> 39;
               case 21 -> 4;
               case 22 -> 40;
               case 23 -> 23;
               case 24 -> 14;
               case 25 -> 18;
               case 26 -> 15;
               case 27 -> 26;
               case 28 -> 53;
               case 29 -> 1;
               case 30 -> 45;
               case 31 -> 54;
               case 32 -> 24;
               case 33 -> 48;
               case 34 -> 11;
               case 35 -> 21;
               case 36 -> 7;
               case 37 -> 16;
               case 38 -> 50;
               case 39 -> 8;
               case 40 -> 13;
               case 41 -> 52;
               case 42 -> 61;
               case 43 -> 63;
               case 44 -> 20;
               case 45 -> 28;
               case 46 -> 25;
               case 47 -> 55;
               case 48 -> 22;
               case 49 -> 47;
               case 50 -> 59;
               case 51 -> 36;
               case 52 -> 0;
               case 53 -> 31;
               case 54 -> 41;
               case 55 -> 9;
               case 56 -> 19;
               case 57 -> 32;
               case 58 -> 17;
               case 59 -> 58;
               case 60 -> 56;
               case 61 -> 29;
               case 62 -> 35;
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
      g[0] = "mTB\t\u0005aqN@U\u001fuaM\u000bD\u0018fg\bVB\u0003`kHB\t;}qRvB\u0003`kHB\u0003C";
      g[1] = "\u0004o\\K\t;\u0004oK\u0017\u00054\u001e$K\t\u0005!\u0019U\u0019PU";
      g[2] = "\t#O(\u0012\n\u00159Mt\b\u001e\u0005:\u0006e\u000f\r\u0003\u007f[c\u0014\u000b\u000f?O(,\u0016\u0015%{c\u0014\u000b\u000f?O";
      g[3] = "CC3\u001fv\u001bHL\"P\u0017\u0015CG&\n";
      g[4] = "[dp=I\u001bPkar4\u0003Clh;";
      g[5] = "\bjp\u0002@}\u0014pr^Zi\u0004s9O^a\u0002vc\u0002[e\u0017t9΅";
      g[6] = boolean.class;
      h[6] = "java/lang/Boolean";
      g[7] = "lp\u007f\u0002\n\u0006\u0019Pt\r\u001bIx^\u007f\u0006\u001f\u0013\f";
      g[8] = "\u0016]De\u000f}\nGF9\u0015i\u001aD\r(\u0011a\u001cAWe\u001cx\u0010\u0001V\"SM\u0015JN.\u0013|;NP.";
      g[9] = "ZeVj\u000f\u0004\u0006$\u0006[\u0003m\u001fiV$\u0001\u0015\r(\u000e[\u0016\u0011Yj\u0007#\u0004P\u0001\u0015";
      g[10] = "\u0019k\u0006\u001f*y@t\u0003\u0010MzMh]\u0004 \u0000\u001aw\u000b\u00131:KfDEM<\u001f\u007fYB&xEsYz";
      g[11] = "v0H\u001aM>//M\u0015*(\"*9\u001bG\"\"0\b3K<72\u001d\u000el.*;tEPv&*N\u0014A9pVONI}\"<\u0006FK6O";
      g[12] = "\u0018=E\u0000\u000f\u007fQ5GKb{DvCS\u001e\u0015\u0018=E\u0000\u000f\u007fQ5GKb(I6X\u0000XhQ6\u001e:Y$@6KP\u0010,B}&";
      g[13] = ".fH\u000fcAwyM\u0000\u0004Wz|8\u000b\u007f@si\u00051xBvf\u001bj?\tt:\u0019\u0000v\u0001vqt";
      g[14] = "a\u001e_\u0019g\r0\u0005\u001b\u0012\u000b,Z]\u0012\u001a1\u001c0\u0014\u001a\u0018zqaW@Cf\u001b(_B\b\u000b";
      g[15] = "}Jl\u001fuk!\u000b<.lb%Az\u0016\u0010;\"\u00063Iib=\u0003<";
      g[16] = "u\b(d9~!V67H#HQgirb\"\u0018ok9\u000fs[50%e:S7{H";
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
               var12 = b(280018683593251L, 0L);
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
               var23 = b(280018683593251L, 0L);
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
               var23 = b(280018683593251L, 0L);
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
         if (var8 != 207 && var8 != 228 && var8 != 253 && var8 != 'z') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 231) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 224) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 207) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 228) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 253) {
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
         throw new RuntimeException("org/rusherhack/core/setting/ListSetting$4" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
