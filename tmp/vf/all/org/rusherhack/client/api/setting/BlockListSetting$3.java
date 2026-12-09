package org.rusherhack.client.api.setting;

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
import java.util.Map;
import java.util.function.Function;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_124;
import net.minecraft.class_151;
import net.minecraft.class_2248;
import net.minecraft.class_2561;
import net.minecraft.class_2568;
import net.minecraft.class_2583;
import net.minecraft.class_5250;
import net.minecraft.class_2568.class_10613;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.local.LocalAccess;

public final class BlockListSetting$3 extends AbstractCommand {
   private static final long a = C_D10D50.a(3397299386680805408L, -5912828721976175942L, MethodHandles.lookup().lookupClass()).a(10608152286429L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final Object[] g = new Object[43];
   private static final String[] h = new String[43];

   @CommandExecutor
   private class_2561 Õ() {
      long var1 = a ^ 50119288675916L;
      BlockListSetting$3 var3 = this;
      int var10000 = 890;
      long var10001 = 5701446898248977144L ^ var1;
      var10001 = -3252891107065609621L;
      String var13 = "i4";
      var10001 = -3254244605135137255L;
      class_5250 var7 = class_2561.method_43470(var13);
      long var10003 = -3254148766700210426L;
      var10003 = -3253312117728979228L;
      ArrayList var4;
      ArrayList var14 = var4 = new ArrayList(this.this$0.getList());
      long var10002 = -3254148766700210426L;
      Function var25 = this.this$0::getElementDisplayName;
      var10002 = -3253766585129563320L;
      Comparator var26 = Comparator.comparing(var25);
      var10002 = -3253000084065648462L;
      var14.sort(var26);
      var10000 = (short)26800;
      var10001 = 761830722413027635L ^ var1;
      var10001 = -3254322026577738475L;
      String var16 = "%s {%s}: ";
      boolean var48 = true;
      Object[] var29 = new Object[2];
      boolean var49 = true;
      int var50 = 2 & 5;
      int var10005 = 1;
      long var54 = -3254148766700210426L;
      long var55 = -3253638324477953799L;
      var29[var50] = this.this$0.getDisplayString();
      int var51 = 2 ^ 3;
      var10005 = 2 ^ 3;
      long var57 = -3253534351567540126L;
      int var10004 = var4.size();
      long var58 = -3254101153818779661L;
      var29[var51] = var10004;
      String var17 = b<"Z">(var16, var29, -3253816848318797741L, var1);
      var10001 = -3254244605135137255L;
      class_5250 var5 = class_2561.method_43470(var17);
      var10000 = 5 >> 3;
      boolean var37 = true;
      int var6 = var10000;

      while (true) {
         var10002 = -3253534351567540126L;
         if (var10000 >= var4.size()) {
            return var5;
         }

         var10002 = -3254008014198497607L;
         class_2248 var10 = (class_2248)var4.get(var6);

         try {
            if (var6 != 0) {
               var10002 = -3253863994611989701L;
               var5.method_10852((class_2561)var7);
            }
         } catch (class_151 var9) {
            var10001 = -3253927248607719116L;
            throw a(var9);
         }

         var10003 = -3252809799753993653L;
         String var41 = var10.method_63499();
         var10003 = -3254244605135137255L;
         class_10613 var8 = new class_10613(class_2561.method_43470(var41));
         long var19 = -3253673752154506663L;
         var10002 = -3254696118813534120L;
         class_2583 var20 = class_2583.field_24360.method_10949((class_2568)var8);
         var10001 = -3253487780694103317L;
         var10002 = -3254813165658218781L;
         class_2583 var12 = var20.method_10977(class_124.field_1060);
         var10001 = -3254148766700210426L;
         var10002 = -3253361197011149892L;
         String var21 = var3.this$0.getElementDisplayName(var10);
         var10001 = -3254244605135137255L;
         class_5250 var22 = class_2561.method_43470(var21);
         var10002 = -3254366574420517505L;
         class_5250 var11 = var22.method_27696(var12);
         var6++;
         var10002 = -3253863994611989701L;
         var5.method_10852((class_2561)var11);
         var10000 = var6;
      }
   }

   public BlockListSetting$3(BlockListSetting var1, AbstractCommand var2, String var3, String var4) {
      super(var2, var3, var4);
      this.this$0 = var1;
   }

   static {
      a();
      long var0 = a ^ 24124552289994L;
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
      String var6 = "\u000eGÉ¡\u008c©\u008d»ýB\f§\u0081e\u00ad\u0086\u0018Ã\r\u0000?\u009cÅ\u0001\u0007ò\u0015RÖÛ³¡FRÂÈ§Õa».";
      int var8 = "\u000eGÉ¡\u008c©\u008d»ýB\f§\u0081e\u00ad\u0086\u0018Ã\r\u0000?\u009cÅ\u0001\u0007ò\u0015RÖÛ³¡FRÂÈ§Õa».".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 23379;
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
            throw new RuntimeException("org/rusherhack/client/api/setting/BlockListSetting$3", var10);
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
         throw new RuntimeException("org/rusherhack/client/api/setting/BlockListSetting$3" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 40;
               case 1 -> 0;
               case 2 -> 33;
               case 3 -> 14;
               case 4 -> 36;
               case 5 -> 3;
               case 6 -> 44;
               case 7 -> 32;
               case 8 -> 9;
               case 9 -> 55;
               case 10 -> 34;
               case 11 -> 52;
               case 12 -> 25;
               case 13 -> 41;
               case 14 -> 62;
               case 15 -> 61;
               case 16 -> 37;
               case 17 -> 35;
               case 18 -> 49;
               case 19 -> 15;
               case 20 -> 16;
               case 21 -> 13;
               case 22 -> 38;
               case 23 -> 50;
               case 24 -> 42;
               case 25 -> 46;
               case 26 -> 43;
               case 27 -> 31;
               case 28 -> 24;
               case 29 -> 11;
               case 30 -> 48;
               case 31 -> 23;
               case 32 -> 29;
               case 33 -> 22;
               case 34 -> 27;
               case 35 -> 45;
               case 36 -> 26;
               case 37 -> 2;
               case 38 -> 63;
               case 39 -> 28;
               case 40 -> 4;
               case 41 -> 21;
               case 42 -> 30;
               case 43 -> 18;
               case 44 -> 47;
               case 45 -> 53;
               case 46 -> 5;
               case 47 -> 7;
               case 48 -> 58;
               case 49 -> 54;
               case 50 -> 6;
               case 51 -> 39;
               case 52 -> 57;
               case 53 -> 56;
               case 54 -> 20;
               case 55 -> 10;
               case 56 -> 12;
               case 57 -> 51;
               case 58 -> 8;
               case 59 -> 1;
               case 60 -> 17;
               case 61 -> 59;
               case 62 -> 19;
               default -> 60;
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
      g[0] = "oyX9(royOe$}u2O{$hrC\u001e\"}(";
      g[1] = "%\u001d%fpW%\u001d2:|X?V2$|M8'`z)";
      g[2] = "\u0006[k\u007f\u0002(\u0006[|#\u000e'\u001c\u0010|=\u000e2\u001ba-dYy";
      g[3] = "sA6sJ6xN'<-4mE'w\u0016";
      g[4] = int.class;
      h[4] = "java/lang/Integer";
      g[5] = "a\u0000wv\u00102\u007f\bm9\u007f5y\u0000x[W4\u007f";
      g[6] = "\\MB}S4WBS22:\\IWh";
      g[7] = "L6%\u000fOnP,'SUz@/lBQrF*6\u000f\\kJj1DIoJ*%\u000f\u007fwL')mThW\u0017'UIrM#f\u0012";
      g[8] = ">.R\u001an}>.EFbr$eEXbg#\u0014\u0017\u00012";
      g[9] = "cR+BV\u0019cR<\u001eZ\u0016y\u0019<\u0000Z\u0003~hj^\u000e@";
      g[10] = "&)>\u000e\u0007m&))R\u000bb<b)L\u000bw;\u0013x\u0015\\5";
      g[11] = "\u0016j2l\u001cl\np00\u0006x\u001as{!\u0001k\u001c6 6\u0007u\n6\u0003'\u001cj\u0010w;";
      g[12] = "\\P\u0017!\u001dfW_\u0006n`~DX\u000f'";
      g[13] = "\u0006\u0010xCUm\u001a\nz\u001fOy\n\t1\u000eKq\f\fkCFh\u0000Ll\bSl\u0000\fxCet\u0006\u0001t!Nk\u001d1z\u0019Sq\u0007\u0005";
      g[14] = "G\u001bp\u0014L$G\u001bgH@+]PgV@>Z!6\b\u0015u";
      g[15] = "AZz-|g]@xqfsMC3`a`K\u0006nfzfGFz-B{]\\NfzfGFz";
      g[16] = "\u0007i[wO\u0007\u0019aA8\"\u001d\u0001dHu\u0015\u001b\u0002f";
      g[17] = "\tV-G\u0018\u0003|v&H\tL\u001dx-C\r\u0016i";
      g[18] = "sb4)Xlmj.f5vts#:\u0017mvq";
      g[19] = "]gN\u0014AqCoT[\tqYeL\u001c\u0000j\u0019@M\u001b\fp^iV";
      g[20] = void.class;
      h[20] = "java/lang/Void";
      g[21] = "n)e=B/r3gaX;b0,p\\3d5v=Q*huwz\u001e\u001fm>ov^.C:qv";
      g[22] = "O\u0002..\u007fFL\u0006 W|N\r\u00059;N\u001aITah\u0019Z\u001b[?'x\u001c\u000f\u0003^i~S\b\u0003;jz]q";
      g[23] = "\b\u0015\u001aa3<\u000b\u0011\u0014\u001804J\u0012\rt\u0002`\u000eCV)U`VK\u0016%%<VO\r\u0018k>F\u000b\f}h:Hr";
      g[24] = "[Y\u007f\u0000F\u001f\u001fSr\u001ay\u000f\b\u0006\u007f\b>\u001faXpXCN[\\x\t\u0019q[Y\u007f\u0000F\u001f\u001fSr\u001ay";
      g[25] = "Qb$R\u00132\u0016 oYz%\u0000%\u0015\t\bwWf/\r\u0000&\rY)V\u0013wS'+\r\u001e;m";
      g[26] = "\nIt\u0013\u0015yYA?Be*6\u0006y@\u0003<D\u0001-P[C\b\u0005&D\u001a1\u000fQ6\u001ce";
      g[27] = "bisq<5?.bq\u0007;1jypk\te.)*=^c{p.<;'z(z\u0007`#|\u007f,l=dm\u007f\u0017";
      g[28] = "\u0011}T_DeL:E_\u007fkB~^^\u0013Y\u0015=\u0000\bA\u000e\u0011eN@\u0019k\u0012a@9AqEd\u0005R\u001c6Td>";
      g[29] = "v!\u00169\u0005s>/\u0000`w0Fx\u001fc\u0018y(r\u001c9\t\u001cv/\u001bo\u0012r|,A~w";
      g[30] = "I\u0007ORit\r\u0006\u0017\u0006Rt\u001b\u0016F\f>FJQ\u001aTj\u0011F\rE\u00047\u007fL\u000e\u001f\u0015R/\t\u0000@P9rN\u0011@k";
      g[31] = "CBpmOq\u0010J;<?7\u001fR;p\u0007KNW13\\ \u0016\ry\"";
      g[32] = "\rJ('}zJ\bc,\u0014yP\u0003tF.p\fK&|*x]\u0011\u0019";
      g[33] = "]D%M>y\u001bP}, yIJw{w \u001a\u0016\u001bU$&E^z\u00130~";
      g[34] = "\t\u000bOG{\bQQ\u0007V\u0018\fU\u0013sLu\u0006U\tBdy\u0018@\u000bWY^\n]\u0002>Aq\u0006\\SWZxZUo\u000eO{\f]\u0001\u0004L!\u001d8";
      g[35] = "\u0015)\\) M\u001b%[uF\u001c\u0011)t)=\u000f|?\u0001*#\u000e\fn\\:?s";
      g[36] = "\u001eu&x!?\u0014v|iD?Ih ~8Q\u001eu&x!?\u0014v|iD:\u0010(;+;hD*:\u0017t6M} y~5\u0017lE";
      g[37] = "4t\"Y\u007f\u000eo?}]\r\b8k4\bw\u00029aL\rcY.33\u0019q_$\u000e'\u001bc[-c|P<__";
      g[38] = "F|C\nX\u0000ExMsP\u0004\u0015\u007f_$\u0004YC%\u000bs\u0000\u0002\bbU\u0016\u0003\u0006\u0006";
      g[39] = "Ii\u001bQ\"\u0016Ge\u001c\rDGMi;Q?PD|\u0006k8RAs\u00180tOCz\u0012^~L\u0019kw";
      g[40] = "X r\u0000\u0011_\u001fb9\u000bx\\\u0003a?a\u0013]\n#1\fH\u0016U'C\f@@\u000bx{\u0004\u001fZU\u001b";
      g[41] = "\r\u001a!O\u0004q\u001d]f\u0018t1`U:\u001c\u001bx\u000e_9F\n\u001dP\u0002>\u0010\u0011sZ\u0001d\u0001t";
      g[42] = "bd:}6:ymft\n6fq?~f\u000456c(;S;j<vo=1ifg\n";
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
               var12 = b(469099185343990L, 0L);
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
               var23 = b(469099185343990L, 0L);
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
               var23 = b(469099185343990L, 0L);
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
         if (var8 != 243 && var8 != 234 && var8 != 'c' && var8 != 'A') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'T') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'Z') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 243) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 234) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'c') {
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
         throw new RuntimeException("org/rusherhack/client/api/setting/BlockListSetting$3" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
