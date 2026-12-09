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
import net.minecraft.class_1299;
import net.minecraft.class_151;
import net.minecraft.class_2561;
import net.minecraft.class_2568;
import net.minecraft.class_2583;
import net.minecraft.class_5250;
import net.minecraft.class_2568.class_10613;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.local.LocalAccess;

public final class EntityTypeListSetting$3 extends AbstractCommand {
   private static final long a = C_D10D50.a(-6361626464170834087L, 7025720474553909800L, MethodHandles.lookup().lookupClass()).a(193102220153274L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final Object[] g = new Object[43];
   private static final String[] h = new String[43];

   @CommandExecutor
   private class_2561 Ё() {
      long var1 = a ^ 26536808025465L;
      EntityTypeListSetting$3 var3 = this;
      int var10000 = 18302;
      long var10001 = 6984635790843858540L ^ var1;
      var10001 = -3881733682165319198L;
      String var13 = "Hq";
      var10001 = -3878051179638931722L;
      class_5250 var7 = class_2561.method_43470(var13);
      long var10003 = -3878003972602885737L;
      var10003 = -3881620874205923782L;
      ArrayList var4;
      ArrayList var14 = var4 = new ArrayList(this.this$0.getList());
      long var10002 = -3878003972602885737L;
      Function var25 = this.this$0::getElementDisplayName;
      var10002 = -3882022143893269259L;
      Comparator var26 = Comparator.comparing(var25);
      var10002 = -3881226263250319596L;
      var14.sort(var26);
      var10000 = (short)3426;
      var10001 = 4361879561354773617L ^ var1;
      var10001 = -3881098063008133516L;
      String var16 = "%s {%s}: ";
      boolean var48 = true;
      Object[] var29 = new Object[2];
      boolean var49 = true;
      int var50 = 3 & 4;
      int var10005 = 1;
      long var54 = -3878003972602885737L;
      long var55 = -3881866132037468529L;
      var29[var50] = this.this$0.getDisplayString();
      int var51 = 2 ^ 3;
      var10005 = 2 ^ 3;
      long var57 = -3877930916439455485L;
      int var10004 = var4.size();
      long var58 = -3877827720567928641L;
      var29[var51] = var10004;
      String var17 = b<"æ">(var16, var29, -3882067934070495537L, var1);
      var10001 = -3878051179638931722L;
      class_5250 var5 = class_2561.method_43470(var17);
      var10000 = 2 & 5;
      boolean var37 = true;
      int var6 = var10000;

      while (true) {
         var10002 = -3877930916439455485L;
         if (var10000 >= var4.size()) {
            return var5;
         }

         var10002 = -3877770719704305718L;
         class_1299 var10 = (class_1299)var4.get(var6);

         try {
            if (var6 != 0) {
               var10002 = -3877686743388573077L;
               var5.method_10852((class_2561)var7);
            }
         } catch (class_151 var9) {
            var10001 = -3881606329222793862L;
            throw a(var9);
         }

         var10003 = -3878141682719727914L;
         String var41 = var10.method_5882();
         var10003 = -3878051179638931722L;
         class_10613 var8 = new class_10613(class_2561.method_43470(var41));
         long var19 = -3881920588585669359L;
         var10002 = -3878485606764728967L;
         class_2583 var20 = class_2583.field_24360.method_10949((class_2568)var8);
         var10001 = -3881814344075382904L;
         var10002 = -3878540688029387447L;
         class_2583 var12 = var20.method_10977(class_124.field_1060);
         var10001 = -3878003972602885737L;
         var10002 = -3881140326489777084L;
         String var21 = var3.this$0.getElementDisplayName(var10);
         var10001 = -3878051179638931722L;
         class_5250 var22 = class_2561.method_43470(var21);
         var10002 = -3877662135643139089L;
         class_5250 var11 = var22.method_27696(var12);
         var6++;
         var10002 = -3877686743388573077L;
         var5.method_10852((class_2561)var11);
         var10000 = var6;
      }
   }

   public EntityTypeListSetting$3(EntityTypeListSetting var1, AbstractCommand var2, String var3, String var4) {
      super(var2, var3, var4);
      this.this$0 = var1;
   }

   static {
      a();
      long var0 = a ^ 8235022584309L;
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
      String var6 = "º\u0007ö\u0007¬\u001e·:3'Qf5½á\u008a&\u009f²Sÿ\u008c\u0087Üm\u008fh&uõÏ\t\u0010ø/VIîY\u0083zBühå\u0086V¨½";
      int var8 = "º\u0007ö\u0007¬\u001e·:3'Qf5½á\u008a&\u009f²Sÿ\u008c\u0087Üm\u008fh&uõÏ\t\u0010ø/VIîY\u0083zBühå\u0086V¨½".length();
      char var5 = ' ';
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 17210;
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
            throw new RuntimeException("org/rusherhack/client/api/setting/EntityTypeListSetting$3", var10);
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
         throw new RuntimeException("org/rusherhack/client/api/setting/EntityTypeListSetting$3" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 19;
               case 1 -> 34;
               case 2 -> 35;
               case 3 -> 5;
               case 4 -> 59;
               case 5 -> 22;
               case 6 -> 17;
               case 7 -> 36;
               case 8 -> 52;
               case 9 -> 4;
               case 10 -> 13;
               case 11 -> 27;
               case 12 -> 11;
               case 13 -> 39;
               case 14 -> 12;
               case 15 -> 0;
               case 16 -> 23;
               case 17 -> 63;
               case 18 -> 1;
               case 19 -> 45;
               case 20 -> 49;
               case 21 -> 62;
               case 22 -> 28;
               case 23 -> 15;
               case 24 -> 7;
               case 25 -> 40;
               case 26 -> 50;
               case 27 -> 10;
               case 28 -> 2;
               case 29 -> 47;
               case 30 -> 3;
               case 31 -> 14;
               case 32 -> 38;
               case 33 -> 32;
               case 34 -> 48;
               case 35 -> 8;
               case 36 -> 18;
               case 37 -> 46;
               case 38 -> 24;
               case 39 -> 57;
               case 40 -> 31;
               case 41 -> 26;
               case 42 -> 42;
               case 43 -> 54;
               case 44 -> 61;
               case 45 -> 25;
               case 46 -> 29;
               case 47 -> 20;
               case 48 -> 51;
               case 49 -> 37;
               case 50 -> 16;
               case 51 -> 30;
               case 52 -> 56;
               case 53 -> 55;
               case 54 -> 33;
               case 55 -> 21;
               case 56 -> 60;
               case 57 -> 43;
               case 58 -> 58;
               case 59 -> 6;
               case 60 -> 9;
               case 61 -> 44;
               case 62 -> 53;
               default -> 41;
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
      g[0] = "\u001b\u0004k]\u000bU\u001b\u0004|\u0001\u0007Z\u0001O|\u001f\u0007O\u0006>-F^\u000f";
      g[1] = "?\u0006X\u0013+/?\u0006OO' %MOQ'5\"<\u001d\u000fr";
      g[2] = "]?i\u000bwD]?~W{KGt~I{^@\u0005/\u0010,\u0015";
      g[3] = "r8\b\"\u00079y7\u0019m`;l<\u0019&[";
      g[4] = int.class;
      h[4] = "java/lang/Integer";
      g[5] = "<5\u0004p\u0003W\"=\u001e?lP$5\u000b]DQ\"";
      g[6] = "5\u000eF\u0015|\u0018>\u0001WZ\u001d\u00165\nS\u0000";
      g[7] = "1.[GNX1.L\u001bBW+eL\u0005BB,\u0014\u001a[\u0016\u0001";
      g[8] = "d8\u0018k 3d8\u000f7,<~s\u000f),)y\u0002^p{k";
      g[9] = "\u00194\u001c@\u0006\u0000\u00194\u000b\u001c\n\u000f\u0003\u007f\u000b\u0002\n\u001a\u0004\u000eY\\RP";
      g[10] = "(h\u0006\r\u001aO#g\u0017BgW0`\u001e\u000b";
      g[11] = "IcB`fxUy@<|lEz\u000b-xdC\u007fQ`u}O?V+`yO\u007fB`QcRxQ7@tVti'gyutQ:}cA5\u0016";
      g[12] = "\ro\b9W\u007f\u0011u\neMk\u0001vAtIc\u0007s\u001b9Dz\u000b3\u001crQ~\u000bs\b9`d\u0016t\u001bnqs\u0012x#~V~1x\u001bcLd\u0005";
      g[13] = "s:9v>\u0019o ;*$\r\u007f#p;#\u001eyf+,%\u0000of\r,>\u0005r/\u000b,%\u0000o";
      g[14] = "E@{#-eYZy\u007f7qIY2n0bO\u001coh+dC\\{#\u0013yYFOh+dC\\{";
      g[15] = "uw3@z`k\u007f)\u000f\u0017zsz B |px";
      g[16] = "2\u0007\u0012l\u0004r2\u0007\u00050\b}(L\u0005.\bh/=WwX";
      g[17] = "\u0001\u0015CIykt5HFh$\u0015;CMl~a";
      g[18] = "2^:;'%,V tJ?5O-(h$7M";
      g[19] = "E\u0002r!\n[[\nhnB[A\u0000p)K@\u0001%q.GZF\fj";
      g[20] = void.class;
      h[20] = "java/lang/Void";
      g[21] = "~\u0001E\u0013@\u0016b\u001bGOZ\u0002r\u0018\f^^\nt\u001dV\u0013S\u0013x]DXS\u0017d\u0001G\u0013Q\f|\u001eCSVMp\u0001E\u0013b\u000fp\nGO`\u0006w\u0016PX\\\u0000t";
      g[22] = "2Y' {OmB;B%OqI=.\u0017\u001b5\u0018e}@\\2D&#}]}KZ}0_o\u00127\"+C\r";
      g[23] = "qY_\u0007%}.BCe{}2IE\tI)v\u0018\u001eT\u001e)7\u0015\u0012Yu}rGKe!`3K\u0019\b~{/)";
      g[24] = "\u000bz8jKs[/f q|X *=6l1\u007f<aJ?\u0001{10\b\u0002\u000bz8jKs[/f q";
      g[25] = "\u0002y+&3nOys!I>S=J\"\"`\u0005|z&/1GAvb; X1vr8`>";
      g[26] = "\u001a$ss\"\u0012Cspf[HJ6+q7z\u001er{+a-\u001a02j`WG42q[\u0010Ir.odI\u001eq;\u0016";
      g[27] = "Opr$d\u001f\u0016'q1\u001dE\u001fb*&qwH!tp# Mn7#&M\u0012u+A NJ{3~y\u0019InJ";
      g[28] = "0t\n\u0018+Vd>Q\u0011\u0010\u0003cs\r\u001c|13?]A\u0010Ycd\u0002\n \rai\r{";
      g[29] = "ff}Yl';b}BW86`dB;\ng'8\u001ao]dqoJ&m0sbEW`5$a\\h9b't%";
      g[30] = "'\u000b:e_ug\u0003rhojw\u00038%W\u0016'\u0019rqP(/[.g";
      g[31] = "Y~\u0016E\u0017>\u0014~NBmz\u00044\u001azVjT}JJRg\u0005?w";
      g[32] = "|np{/)}!\u007f\u0007 uo5qPw,<i\u001dyqy~0 x>v";
      g[33] = "E\u0017*<Na\nWi! (t\u0015::OuDA87@\u0004KG<>Q4\u001fE11 ";
      g[34] = "\u001b<JP\u001d\u0015\f4\u0005Tl\u0018\u001f*qI\u0017\u000br?GC\u0005M\u0013kSI]w";
      g[35] = "\u0019+\u0017\nV(Y#_\u0007f\")(\u0014\u0003\\u\u00103\r\nYKC8\u000b\\XrX!\u0002Yf";
      g[36] = "\u00125[J:hF7VEK6J\"UL7X\u00125[J:hF7VEK3C`ZB'4@\"@%t5F7A\u0015 7K80";
      g[37] = ";_sJB6<O|K.&7KaOT,6A\u0019JT'h\u0015pBE\").rWD!<UuGK P";
      g[38] = "r`\u0007\u0006+g-{\u001bd~k t\u00163*6v.Bd/z0rA\tpa,";
      g[39] = "r\u0004:E-{e\fuA\\vv\u0012\t\\'a\u007f\u00074f cz\b*=ctp\u00014\r7v}\u000eE";
      g[40] = "`D#\u007fv\u0010-D{x\fT;\u0006>@g^6\u0010.;`N9\u0011B,rDd\u001f~z|H1|";
      g[41] = "\u0010k\u0013\u0010\u0012P\u0018)O\u0006-\u0001Mlo\f@\u000bMv^$L\u0015XtK\u0019k\u0007E}\"VV\tC+\u0012\u0002\u001cRJ\u0010\u001d\u0005F\u0001Q I\u0007K\u000e ";
      g[42] = "\u00077!'F0\u0017f3dxai42r\u0017<Y`0\u007f\u0018MVf4v\t}\u0002d9yx";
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
               var12 = b(488049106778001L, 0L);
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
               var23 = b(488049106778001L, 0L);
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
               var23 = b(488049106778001L, 0L);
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
         if (var8 != 'O' && var8 != 203 && var8 != 'R' && var8 != 'P') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 210) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 230) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'O') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 203) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'R') {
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
         throw new RuntimeException("org/rusherhack/client/api/setting/EntityTypeListSetting$3" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
