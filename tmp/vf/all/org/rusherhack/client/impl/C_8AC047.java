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
import java.util.function.BooleanSupplier;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.C_6D1B3F;
import org.rusherhack.client.api.feature.hud.HudElement$SnapPoint;
import org.rusherhack.client.api.feature.hud.TextHudElement;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.setting.StringSetting;
import org.rusherhack.local.LocalAccess;

public final class C_8AC047 extends TextHudElement {
   private final StringSetting π;
   private final BooleanSetting Ք;
   private static final long e = C_D10D50.a(3620104183998580268L, 7088202000514692519L, MethodHandles.lookup().lookupClass()).a(38054139398897L);
   private static final String[] f;
   private static final String[] o;
   private static final Map p = new HashMap(13);
   private static final Object[] q = new Object[32];
   private static final String[] u = new String[32];

   public C_8AC047() {
      long var1 = e ^ 105672891558449L;
      short var10002 = 31683;
      long var10003 = 4502044120302102586L ^ var1;
      int var7 = 3 ^ 3;
      short var10005 = 1;
      super("Watermark", (boolean)var7);
      int var10004 = 9066;
      long var24 = 1622911902979027089L ^ var1;
      long var25 = -7190336743267522905L;
      String var18 = "Text";
      var10005 = 3136;
      long var10006 = 9004913163096121272L ^ var1;
      this.π = new StringSetting(var18, "rusherhack");
      short var8 = 3265;
      long var19 = 7899969792038821691L ^ var1;
      long var20 = -7191066554219805461L;
      String var9 = "Show Git Hash";
      var10004 = 3 >> 1;
      int var33 = 3 >> 1;
      long var27 = -7190548698376050391L;
      BooleanSetting var10001 = new BooleanSetting(var9, Boolean.valueOf((boolean)var10004));
      BooleanSupplier var6 = () -> {
         int var10000 = 3 >> 2;
         boolean var10002x = true;
         return (boolean)var10000;
      };
      var10003 = -7190660062215202938L;
      this.Ք = var10001.setVisibility(var6);
      int var3 = 5 >> 2;
      var10004 = 2 ^ 3;
      short var34 = 11036;
      long var10007 = 6136930546654116065L ^ var1;
      var10007 = -7190336743267522905L;
      String var35 = "RusherHack's watermark";
      var10007 = -7190363501831437659L;
      this.setDescription(var35);
      boolean var36 = true;
      long var28 = -7190059857949040930L;
      this.setToggled((boolean)var10004);
      var10003 = -7190446854149717129L;
      long var23 = -7190929183770956290L;
      this.setSnapPoint(HudElement$SnapPoint.TOP_LEFT);
      boolean var12 = true;
      Setting[] var4 = new Setting[var3];
      boolean var13 = true;
      int var14 = 3 >> 2;
      boolean var29 = true;
      long var30 = -7190778146853199909L;
      var4[var14] = this.π;
      e<"z">(this, var4, -7190579759703631013L, var1);
      int var15 = 5 >> 2;
      Setting[] var5 = new Setting[5 >> 2];
      boolean var16 = true;
      int var17 = 5 >> 3;
      var29 = true;
      long var32 = -7190874322018359428L;
      var5[var17] = this.Ք;
      e<"z">(this, var5, -7190579759703631013L, var1);
   }

   @Override
   public String getText() {
      long var1 = e ^ 100716910002292L;
      long var10001 = -5300733610341337698L;
      var10001 = -5300021269390381348L;
      String var5 = (String)this.π.getValue();
      long var10000 = -5300347481903062314L;
      String var4 = C_6D1B3F.þ;
      long var10002 = -5300445856719933778L;
      String var7 = "d";
      long var10003 = -5300618125415848722L;
      return var5.replace(var7, "") + " cracked by sub5larp [" + var4 + "]";
   }

   static {
      l();
      long var0 = e ^ 78822971426545L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[5];
      int var7 = 0;
      String var6 = "\u0093f@¸§WñÞsçÞë½\u008a²=\u007fH©ÃG\u0085²º Ùc\u0095¡VWLß¬\u008eV\u0017[ÒõG\u0085\u0091#80C}«DÎi|ÇÁN&\u0010-Fý-ã\u0094ÞÎdà+\u0097«3÷7";
      int var8 = "\u0093f@¸§WñÞsçÞë½\u008a²=\u007fH©ÃG\u0085²º Ùc\u0095¡VWLß¬\u008eV\u0017[ÒõG\u0085\u0091#80C}«DÎi|ÇÁN&\u0010-Fý-ã\u0094ÞÎdà+\u0097«3÷7"
         .length();
      char var5 = 24;
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var6.substring(++var12, var12 + var5);
         byte var10001 = -1;

         while (true) {
            byte[] var10 = var2.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = e(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var19;
                  if ((var12 += var5) >= var8) {
                     f = var9;
                     o = new String[5];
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

                  var6 = "!8\u000f\u008cÂ\u0083vb\u0084Í^¼ÐLá,Yä\u008c·Í+Ê÷\u00137\u0087\u0003æ\u0001ä^(\u001cÇ¸\u0017.äµ>\u009aïÛ\u0001i¾ó\u008b¾Äé\u0016â\u0088âþøâ¹íS\u0094¼M1\u0085\n³f\u008bÎð";
                  var8 = "!8\u000f\u008cÂ\u0083vb\u0084Í^¼ÐLá,Yä\u008c·Í+Ê÷\u00137\u0087\u0003æ\u0001ä^(\u001cÇ¸\u0017.äµ>\u009aïÛ\u0001i¾ó\u008b¾Äé\u0016â\u0088âþøâ¹íS\u0094¼M1\u0085\n³f\u008bÎð"
                     .length();
                  var5 = ' ';
                  var12 = -1;
            }

            var13 = var6.substring(++var12, var12 + var5);
            var10001 = 0;
         }
      }
   }

   private static String e(byte[] var0) {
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

   private static String c(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 20426;
      if (o[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])p.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               p.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/C_8AC047", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = f[var5].getBytes("ISO-8859-1");
         o[var5] = e(((Cipher)var4[0]).doFinal(var9));
      }

      return o[var5];
   }

   private static Object c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = c(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_8AC047" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int S(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (u[var4] != null) {
         return var4;
      } else {
         Object var5 = q[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 24;
               case 1 -> 22;
               case 2 -> 41;
               case 3 -> 50;
               case 4 -> 17;
               case 5 -> 2;
               case 6 -> 55;
               case 7 -> 62;
               case 8 -> 42;
               case 9 -> 57;
               case 10 -> 58;
               case 11 -> 51;
               case 12 -> 19;
               case 13 -> 52;
               case 14 -> 32;
               case 15 -> 3;
               case 16 -> 39;
               case 17 -> 28;
               case 18 -> 6;
               case 19 -> 45;
               case 20 -> 4;
               case 21 -> 27;
               case 22 -> 33;
               case 23 -> 44;
               case 24 -> 21;
               case 25 -> 36;
               case 26 -> 15;
               case 27 -> 20;
               case 28 -> 25;
               case 29 -> 5;
               case 30 -> 46;
               case 31 -> 40;
               case 32 -> 59;
               case 33 -> 61;
               case 34 -> 38;
               case 35 -> 37;
               case 36 -> 23;
               case 37 -> 13;
               case 38 -> 63;
               case 39 -> 29;
               case 40 -> 60;
               case 41 -> 10;
               case 42 -> 1;
               case 43 -> 12;
               case 44 -> 48;
               case 45 -> 9;
               case 46 -> 53;
               case 47 -> 7;
               case 48 -> 54;
               case 49 -> 14;
               case 50 -> 34;
               case 51 -> 8;
               case 52 -> 16;
               case 53 -> 35;
               case 54 -> 43;
               case 55 -> 49;
               case 56 -> 56;
               case 57 -> 18;
               case 58 -> 47;
               case 59 -> 26;
               case 60 -> 11;
               case 61 -> 30;
               case 62 -> 0;
               default -> 31;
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

            u[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void l() {
      q[0] = "\u0012l\u0002)k\u000b\u000ev\u0000uq\u001f\u001euKdu\u0017\u0018p\u0011)x\u000e\u00140\u0003bx\n\bl\u0000)q\u000b\u00190-r};\u0011{\bbw\n";
      q[1] = boolean.class;
      u[1] = "java/lang/Boolean";
      q[2] = void.class;
      u[2] = "java/lang/Void";
      q[3] = "\u00190\u0014\u0019Lb\u0012?\u0005V a\u001c=\u0007\u0019\f";
      q[4] = "j\u001d?y\r\u0019v\u0007=%\u0017\rf\u0004v4\u0013\u0005`\u0001,y\u001e\u001clA>2\u001e\u0018p\u001d=y\u0017\u0019aA\u0010\"\u001b)i\n52\u0011\u0018!<66\u000f<j\u00066#";
      q[5] = "\u0017\rOj8\u0016\u001c\u0002^%E\u000e\u000f\u0005Wl";
      q[6] = "B\b\u0000\u001e3\u0000^\u0012\u0002B)\u0014N\u0011IS-\u001cH\u0014\u0013\u001e \u0005DT\u0001U \u0001X\b\u0002\u001e\"\u001a@\u0017\u0006^%[L\b\u0000\u001e\u0003\u0019B\u0019\fb$\u0013H\b\u0002^\"\u0010";
      q[7] = "P\u0011T\u001a\u0011\u000eL\u000bVF\u000b\u001a\\\b\u001dW\u000f\u0012Z\rG\u001a\n\u0016O\u000f\u001dЫ";
      q[8] = "VI3I}'JS1\u0015g3ZPz\u0004` \\\u0015'\u0002{&PU3I\\&KR:\u0000\\7MO=\th";
      q[9] = "p\u0014>\u000e(Ql\u000e<R2E|\rwC5VzH*E.Pv\b>\u000e\u0018Kp\n<A4wz\u0012-I4C";
      q[10] = "v\u001f\u0011Z\u0006Kh\u0017\u000b\u0015NKr\u001d\u0013RGP2<\bTD[}\u00104NXNp\u0017\u0002I";
      q[11] = "\u0017=\u001b;/}\u000b'\u0019g5i\u001b$Rv2z\u001da\u001ap<|\r=\u0019;\u0014N\u001d.\b`/m; \u0012s4o\r=\u001dw1m";
      q[12] = "\u0015P8^\rw<i$D\u000f+&}4GD:!n2\u0002\u0019<:h>B\rw\u001dy#X\u00037)'";
      q[13] = ">8#Y$\u0010\"\"!\u0005>\u00042!j\u00149\u00174d'\u0018;\b0$ Y7\u00176?)\u00128\u0011\u007f\u00190\u0005?\u000b6\t%\u0007\"\u0010#/";
      q[14] = "T\u0000XJE^H\u001aZ\u0016_JX\u0019\u0011\u0007XY^\\L\u0001C_R\u001cXJdNO\u0006V\nP";
      q[15] = "<>`%}(71qj\u001c&<:u0";
      q[16] = "0(n_\u0015k;'\u007f\u0010xo;;K[Jr?'{[";
      q[17] = "Y\\\u000fd4kEF\r8.\u007fUEF)*wS@\u001cdП";
      q[18] = "\r@.\fy=\u0015\ntY\u0004b\t\r@^`p\tqt\u000e=g\u0001\u001eqFnjd";
      q[19] = "\u0007}\u001a\u0018m^\u0001uC!v\b\u0016YFNb\u0001\u0007i!P0_\f~\u0010E\u007f\u0007j<C\u001f4^\r;\u001cPwe";
      q[20] = "q\u0018\u0007\u0012\u000f\b)PV\u0014>\u0010\"\u0005@\u0014y\u0000K\u0010\u0000CX\u0015z\u0005O\u001b>T2[VHX\fz\nPy";
      q[21] = "p\u0000[-wM%\u0019\u001a3\u0015w\r#0\fXe\u0016{]3)N(\u001d\b*hP";
      q[22] = "1\u000f\u0005;pB7\u0007\\\u0002k\u0014 ;Sy{\u0003=\u000fBcw\u001f\\LO8v\b\"\u0014\\<.ye\u0015\u0000;+\u001ebJOx\u0010";
      q[23] = "z\u001f\nZ \u0011{O\u001eU_RF\u001a\u000b\u00049\u000f8B\u0018\u0000a~}P@X.\u0000%CD\u0000_";
      q[24] = "2\u0005\f\u0005\u00168v\u0014\t\u0007yΒ\u000fXB\u0017H0a\u001dI\u0019F";
      q[25] = "\u0015]\u001e)hrMN\u001aq\u0019vCT@&ra.FI&h7O^A? \fDAM>\"m\\ITv\u00197_\u0016B>goL\u0012\u001aO";
      q[26] = "Y\u0004;U(\u001c\t\u0003,\u0007P\u0005\n\u001b\u000fV+\u001f\r\u00065V,\u000fgX;G1\u0012\n\u001d/];~Y\u0004;U(\u001c\t\u0003,\u0007P";
      q[27] = "G<tJF2O<iRv*\u001akwP\n=\r_{W\n1\u0011km+F3\u000ez&ONj\u001e4\u0016\u0012\u0014nN?q\u0015K!\r\u0004";
      q[28] = "\u001bFd\tKD\u0014\u0018k\u001dw\u0002*\u001csW\u0011_TD`SI.\u0011V8\u000b\u0006PIE<Sw";
      q[29] = "\u0001\u0003\u0014w1\u0004\u001aD\u001ag\r\u0082kE\u00010k\u0005\u0015\u001d\u001243";
      q[30] = "tMNvV\u001brE\u0017OMMen\u0013&Nx~T\u001336\u001ab\t\u0010-PO{H\u000eO\u000fB'\fN(\b\u001dhOu";
      q[31] = "l1\\q\"t( YsMՊQo\u0000{/n3?\u0007l}";
   }

   private static Class T(long var0, long var2) {
      Class var5 = null;
      int var4 = S(var0, var2);
      Object var6 = q[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(u[var4]);
            q[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field w(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field x(Class var0, String var1, Class var2) {
      Field var3 = w(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = x(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field U(long var0, long var2) {
      int var4 = S(var0, var2);
      Object var5 = q[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = u[var4];
         int var7 = var6.indexOf(8);
         Class var8 = T(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = T(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = w(var12, var10, var11);
            if (var13 != null) {
               q[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = x(var14[var15], var10, var11);
                  if (var13 != null) {
                     q[var4] = var13;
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
               var12 = T(1120084299950532L, 0L);
            }
         }
      }
   }

   private static Method w(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method x(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = w(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = x(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method V(long var0, long var2) {
      int var4 = S(var0, var2);
      Object var5 = q[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = u[var4];
         int var7 = var6.indexOf(8);
         Class var8 = T(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = T(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = w(var23, var10, var15, var13, var14);
            if (var26 != null) {
               q[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = T(1120084299950532L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = x(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     q[var4] = var19;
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
               var23 = T(1120084299950532L, 0L);
            }
         }
      }
   }

   private static MethodHandle l(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'a' && var8 != 'H' && var8 != 'h' && var8 != 'p') {
            var11 = V(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'z') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 210) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = U(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'a') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'H') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'h') {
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

   private static Object l(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = l(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("l".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_8AC047" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
