package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_243;
import org.rusherhack.client.C_50E836;
import org.rusherhack.client.C_D4316F;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.impl.events.game.C_BBF07A;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.local.LocalAccess;

public final class C_6E9AC7 extends Command {
   private class_243 ƿ;
   private final DecimalFormat ϗ;
   private static final long b = C_D10D50.a(-8855233433257312732L, 3930975184693959221L, MethodHandles.lookup().lookupClass()).a(95066941721065L);
   private static final String[] c;
   private static final String[] d;
   private static final Map g = new HashMap(13);
   private static final Object[] h = new Object[34];
   private static final String[] i = new String[34];

   public C_6E9AC7() {
      long var1 = b ^ 4073932470508L;
      short var10004 = 17447;
      long var10005 = 2419034159671482865L ^ var1;
      short var8 = 22308;
      long var10006 = 6445004644043557620L ^ var1;
      super("deathcoords", C_50E836.ˤ("Tells you where you last died"));
      short var9 = 24473;
      var10006 = 2320428976910860872L ^ var1;
      var10006 = 5122925486459399295L;
      this.ϗ = new DecimalFormat("vDvZ");
      int var10003 = 1;
      String[] var10001 = new String[2];
      var10003 = (boolean)1;
      var10003 = 5 >> 3;
      boolean var10 = true;
      var10004 = 9311;
      var10005 = 2797155920533256588L ^ var1;
      var10005 = 5123312401913086048L;
      var10001[var10003] = C_50E836.ˤ("yP|Au");
      var10003 = 2 ^ 3;
      int var13 = 2 ^ 3;
      var10004 = 31207;
      var10005 = 5343471854242112560L ^ var1;
      var10005 = 5122925486459399295L;
      var10001[var10003] = "deathpos";
      b<"ç">(this, var10001, 5123848866195653982L, var1);
      long var10000 = 5122371090958288632L;
      long var10002 = 5123594476812501596L;
      C_D4316F.Վ.subscribe(this);
   }

   @Subscribe
   private void э(C_BBF07A var1) {
      long var2 = b ^ 45511713730156L;
      long var10001 = -3343595786195365973L;
      long var10002 = -3342835181544394215L;
      var10002 = -3343772087988089748L;
      class_243 var4 = Globals.mc.field_1724.method_73189();
      var10002 = -3343084741967110573L;
      this.ƿ = var4;
   }

   @CommandExecutor
   private String П() {
      long var1 = b ^ 50024642675489L;

      try {
         long var6 = -227433737580924130L;
         if (this.ƿ == null) {
            short var5 = 31279;
            var6 = 5687402825609223216L ^ var1;
            var6 = -228408457263268947L;
            return C_50E836.ˤ("<enc:6fe2f6a0>");
         }
      } catch (class_151 var3) {
         long var10001 = -228225721466060488L;
         throw a(var3);
      }

      short var10000 = 31107;
      long var7 = 4363982741467045786L ^ var1;
      var7 = -228162554105981006L;
      String var4 = "You last died at X: %s, Y: %s, Z: %s";
      int var10003 = 1;
      Object[] var9 = new Object[3];
      var10003 = (boolean)1;
      var10003 = 3 >> 2;
      int var10005 = 1;
      long var10006 = -227855954683419030L;
      var10006 = -227433737580924130L;
      var10006 = -227940543548633878L;
      var10006 = -226524371945465988L;
      var9[var10003] = this.ϗ.format(this.ƿ.field_1352);
      var10003 = 4 ^ 5;
      var10005 = 4 ^ 5;
      var10006 = -227855954683419030L;
      var10006 = -227433737580924130L;
      var10006 = -228037867375531612L;
      var10006 = -226524371945465988L;
      var9[var10003] = this.ϗ.format(this.ƿ.field_1351);
      boolean var16 = true;
      var10006 = -227855954683419030L;
      var10006 = -227433737580924130L;
      var10006 = -228290383042530237L;
      var10006 = -226524371945465988L;
      var9[2] = this.ϗ.format(this.ƿ.field_1350);
      return b<"È">(var4, var9, -228485410206679497L, var1);
   }

   static {
      d();
      long var0 = b ^ 11791052211419L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[7];
      int var7 = 0;
      String var6 = "\u0090ü?(Îe\u009764Ñ³\u0013@ye¸ò\u000f_\u00822òwþ2bèÌÊÂË\u0010\u0010 sOXÍÃCË´°\u0016µ6¹ýÆ8\u000b\u0095dDr\n\u009cIg]tÞ\u0092ª\u0092Ur\u0086Yù1½Ý\u0092ä\u0007Q 9\u0080mí3Yz[fO¼\u0006½\r\u00919*\u0001\u0097\u0004\u0016ê\u00ad@²Á!\u0096\u0010åÿ³?Ct¢\u0005\u0000³-F\u0015\"ô\\\u0018.Å\u0001ZÁ$Àô¿×\u0019Ç1\u009auã:Ý\u0097~Èÿ\u001cÞ";
      int var8 = "\u0090ü?(Îe\u009764Ñ³\u0013@ye¸ò\u000f_\u00822òwþ2bèÌÊÂË\u0010\u0010 sOXÍÃCË´°\u0016µ6¹ýÆ8\u000b\u0095dDr\n\u009cIg]tÞ\u0092ª\u0092Ur\u0086Yù1½Ý\u0092ä\u0007Q 9\u0080mí3Yz[fO¼\u0006½\r\u00919*\u0001\u0097\u0004\u0016ê\u00ad@²Á!\u0096\u0010åÿ³?Ct¢\u0005\u0000³-F\u0015\"ô\\\u0018.Å\u0001ZÁ$Àô¿×\u0019Ç1\u009auã:Ý\u0097~Èÿ\u001cÞ"
         .length();
      char var5 = ' ';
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
                     d = new String[7];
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

                  var6 = "0[ã\u0014\u0089'\u0010\u0007\u009fÓ%T\u0089^Â9`^=\u001epvxÙ\u001f\u0087;R¬¡4Ô@öK\u0092*\u001b±\u001d\u0098ö!f\u00195%\u00190Ý<åÌ¾fz\u0018uóî!Ì\u0004\u008biñ»\u0087ö=\u001dë\u0088¡Å:\u001f¯z\u009fçs>J[&vò\u0088\u009b§º`\u0095 ,^";
                  var8 = "0[ã\u0014\u0089'\u0010\u0007\u009fÓ%T\u0089^Â9`^=\u001epvxÙ\u001f\u0087;R¬¡4Ô@öK\u0092*\u001b±\u001d\u0098ö!f\u00195%\u00190Ý<åÌ¾fz\u0018uóî!Ì\u0004\u008biñ»\u0087ö=\u001dë\u0088¡Å:\u001f¯z\u009fçs>J[&vò\u0088\u009b§º`\u0095 ,^"
                     .length();
                  var5 = ' ';
                  var12 = -1;
            }

            var13 = var6.substring(++var12, var12 + var5);
            var10001 = 0;
         }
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 6860;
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
            throw new RuntimeException("org/rusherhack/client/impl/C_6E9AC7", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/C_6E9AC7" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 44;
               case 1 -> 62;
               case 2 -> 8;
               case 3 -> 32;
               case 4 -> 61;
               case 5 -> 55;
               case 6 -> 7;
               case 7 -> 10;
               case 8 -> 47;
               case 9 -> 41;
               case 10 -> 4;
               case 11 -> 52;
               case 12 -> 24;
               case 13 -> 58;
               case 14 -> 0;
               case 15 -> 17;
               case 16 -> 16;
               case 17 -> 36;
               case 18 -> 2;
               case 19 -> 38;
               case 20 -> 57;
               case 21 -> 14;
               case 22 -> 19;
               case 23 -> 15;
               case 24 -> 20;
               case 25 -> 45;
               case 26 -> 25;
               case 27 -> 50;
               case 28 -> 46;
               case 29 -> 3;
               case 30 -> 11;
               case 31 -> 1;
               case 32 -> 54;
               case 33 -> 42;
               case 34 -> 21;
               case 35 -> 49;
               case 36 -> 37;
               case 37 -> 22;
               case 38 -> 56;
               case 39 -> 51;
               case 40 -> 13;
               case 41 -> 26;
               case 42 -> 43;
               case 43 -> 28;
               case 44 -> 18;
               case 45 -> 23;
               case 46 -> 48;
               case 47 -> 53;
               case 48 -> 30;
               case 49 -> 5;
               case 50 -> 35;
               case 51 -> 40;
               case 52 -> 59;
               case 53 -> 29;
               case 54 -> 9;
               case 55 -> 60;
               case 56 -> 39;
               case 57 -> 63;
               case 58 -> 33;
               case 59 -> 31;
               case 60 -> 27;
               case 61 -> 34;
               case 62 -> 6;
               default -> 12;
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
      h[0] = "s`7\u001f#\u001eoz5C9\n\u007fy~R=\u0002y|$\u001f8\u0006l~~x";
      h[1] = "`@I\u007f(\u001c`@^#$\u0013z\u000b^=$\u0006}z\u000fev";
      h[2] = "\u0012C7R\u0019f\u0012C \u000e\u0015i\b\b \u0010\u0015|\u000fypMD";
      h[3] = "xr\u001bn[~xr\f2Wqb9\f,WdeHXt\u0000";
      h[4] = "\u0001\n~%>*\u001d\u0010|y$>\r\u00137h 6\u000b\u0016m%-/\u0007V^g#=\u000f\u0014j";
      h[5] = "\tX:N\u001e%\u0015B8\u0012\u00041\u0005As\u0003\u0003\"\u0003\u00048\u0016\t>\u0012\u0004\u0018\u0016\t>\u0012h(\u0013";
      h[6] = ",\u001eeB\u0014A'\u0011t\ruO,\u001apW";
      h[7] = void.class;
      i[7] = "java/lang/Void";
      h[8] = "tf=[Eyh|?\u0007_mx\u007ft\u0016X~~:9\u001aZazz>[vnh`(\u0014TxX{7\u0018Vb\u007f";
      h[9] = "<hb\u0010h\bIHi\u001fyG4Pz\u0018p\u000e\\";
      h[10] = "CP0\u0004K,_J2XQ8OIyIV+I\f4ET4ML3\u0004\\!OG'^P6BQynP*\\C#IQ\u001cTA2ZM0CL";
      h[11] = "\u000fA\u000ewQ\u0015\u0004N\u001f8,\r\u0017I\u0016q";
      h[12] = "u$V$\u000e\u0010i>Tx\u0014\u0004y=\u001fi\u0010\f\u007f8E$θ";
      h[13] = "(x\u0005'\u0013Y4b\u0007{\tM$aLj\rE\"d\u0016'о";
      h[14] = "T.3g(n[71(B\u007f]&(gj\\Q=(gr";
      h[15] = double.class;
      i[15] = "java/lang/Double";
      h[16] = "Y2Oex~Y2X9tqCyX'tdD\b\n~$";
      h[17] = "cT\u0006\u000f>\u001a\u0016t\r\u0000/Uwz\u0006\u000b+\u000f\u0003";
      h[18] = "TI[(\u0001s\u0007\u0017\u0017XǕ\u0010WDG9\u0010w\u0002DO5";
      h[19] = "t&T\u001a0N:r\u001c\n\rN5w_\u001bwT\"p$LpW3-]\u000bcV9\u001d\u0018\u0001pX&x[\fuOH";
      h[20] = ";r@ROCh,\f\"ϳ h.YY\u0010\u0010:.MP";
      h[21] = "vFjsHd#Fb\u007f:m.@o~m:t\u00101\u0012Sm~Fz(Hyv\u0010";
      h[22] = "u\u000eA\u0002{,\"I_D\u0007)-\u001aEWP~sM\u001d;=y*\u001cD]6!s\u001a";
      h[23] = "(G\u0000E\u001b^zQP^pUyW#@\u0011UnV\u0011$NYoDZG\u0017\u0001z\u0005j\u0018\u0001AxU\u000f[\fDo;";
      h[24] = "9h\u001a3X\u000bm*@s%\u001c\u0006o_pDUj,L$Z09,\u001b)@\\z?O7%";
      h[25] = "\u001d\"7\u001b\"RN|{k(1M&'\u001a~\u0001\u00185wTA[E);Tq\u000eVyuk";
      h[26] = "=8S\u007f\bPh8[szYe>Vr-\u000e?n\u000b\u001e\u0013Y58C$\bM=n";
      h[27] = "eq\u00112~$n)H4\u001b'23\u0017>w\u0015`tNi*Bf$\u00168i%3$\u001e4\u001b";
      h[28] = "\b=Q\u001f4\\K.\u0005\u0001Q^P;\f\u0017-0\b=Q\u001f4\\K.\u0005\u0001Q[\r+\u0000BkQS|\u0000~nL\u000f \f\u0012-_[>i";
      h[29] = "q\u000em|rm0Wzw\u0002n!>.db26Uy#|t";
      h[30] = "\u001c4<Z\u0005\u0011I44Vw\u0018D29W O\u001ebe;\u001e\u0018\u00144,\u0001\u0005\f\u001cb";
      h[31] = "\u001dXi\u0002e\u001e]I6\t\u0001ʝ-\u0017u\u0000`\u0014ATfT~q\u0012T1Yd\u001dQGeG\u0001";
      h[32] = "$\u001dIF\u0018,k\fR\u000fzԛ\u0015@\r\u0006\u0010`n\u000eYN\u0000";
      h[33] = "\u000bt7:x\u001cYt#3DB\u000546(8,\u000b b*5\u0016\u00104j|D\u0013\u001ev2$(P\r\",A";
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
               var12 = n(492423521646562L, 0L);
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
               var23 = n(492423521646562L, 0L);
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
               var23 = n(492423521646562L, 0L);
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
         if (var8 != 's' && var8 != 'U' && var8 != 198 && var8 != 'm') {
            var11 = p(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 231) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 200) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 's') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'U') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 198) {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_6E9AC7" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
