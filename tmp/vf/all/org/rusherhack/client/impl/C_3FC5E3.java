package org.rusherhack.client.impl;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import java.io.File;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.config.JsonConfiguration;
import org.rusherhack.core.logging.Logger;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.local.LocalAccess;

public abstract class C_3FC5E3<T extends JsonSerializable> extends JsonConfiguration implements JsonSerializable {
   private final List<T> Ѓ = new ArrayList<>();
   private static int[] ѕ;
   private static final long d = C_D10D50.a(-2455378822751066504L, 5843778108026377247L, MethodHandles.lookup().lookupClass()).a(76031576981448L);
   private static final String[] k;
   private static final String[] l;
   private static final Map m = new HashMap(13);
   private static final Object[] x = new Object[36];
   private static final String[] y = new String[36];

   public JsonElement Ї() {
      long var1 = d ^ 64234799580558L;
      boolean var10000 = h<"º">(4314039768638426286L, var1);
      JsonArray var4 = new JsonArray();
      boolean var3 = var10000;
      Iterator var5 = h<"P">(h<"n">(this, 4310124026898397960L, var1), 4310426486890782748L, var1);

      while (true) {
         Iterator var10 = var5;

         do {
            if (!h<"P">(var10, 4313943221737408481L, var1)) {
               return var4;
            }

            var10 = var5;
         } while (var3);

         JsonSerializable var9;
         if ((var9 = (JsonSerializable)h<"P">(var5, 4311021619795550461L, var1)) != null) {
            try {
               h<"P">(var4, (JsonElement)h<"P">(var9, 4310017668808214406L, var1), 4310888628361751417L, var1);
            } catch (Exception var8) {
               Logger var11 = h<"t">(4310225498453010920L, var1);
               String var10001 = c<"n">(831, 8741059173442593613L ^ var1) + h<"º">(var9, 4310604867095882464L, var1);
               int var10004 = 3 & 5;
               Object[] var10002 = new Object[3 & 5];
               int var12 = 1;
               var12 = 3 >> 2;
               boolean var10006 = true;
               var10002[var12] = var8;
               h<"P">(var11, var10001, var10002, 4310682203692615307L, var1);
               if (var3) {
                  return var4;
               }
            }
         }
      }
   }

   public List<T> ɖ() {
      long var1 = d ^ 120221702505153L;
      return h<"n">(this, 4368480419936582727L, var1);
   }

   public C_3FC5E3(String var1) {
      long var2 = d ^ 134384727547143L;
      super(RusherHackAPI.getConfigPath().resolve(var1 + c<"n">(3127, 605918515412546765L ^ var2)).toFile());
      this.Ѓ = new ArrayList<>();
   }

   public C_3FC5E3(File var1) {
      super(var1);
   }

   public void ý(T var1) {
      long var2 = d ^ 41009480816835L;
      h<"P">(h<"n">(this, 2782588850110178885L, var2), var1, 2782723495552435027L, var2);
   }

   public C_3FC5E3(String var1, String var2) {
      long var3 = d ^ 138945097279088L;
      super(var1 + "/" + var2, RusherHackAPI.getConfigPath().resolve(var1).resolve(var2 + c<"n">(22627, 5916749749955107820L ^ var3)).toFile());
      this.Ѓ = new ArrayList<>();
   }

   public boolean ɭ(JsonElement var1) {
      long var2 = d ^ 10683860522901L;
      C_3FC5E3 var10 = this;
      int var11 = h<"º">(7621618244110410262L, var2);
      h<"P">(h<"n">(this, 7623346409113708819L, var2), 7621720906561037671L, var2);
      Iterator var9 = h<"P">(h<"P">(var1, 7623009157076004052L, var2), 7623220155148431487L, var2);
      boolean var4 = (boolean)var11;

      while (true) {
         if (!h<"P">(var9, 7621506041800529402L, var2)) {
            var11 = (boolean)1;
            boolean var16 = true;
            break;
         }

         JsonElement var5 = (JsonElement)h<"P">(var9, 7622589273458225894L, var2);

         try {
            var11 = h<"P">(h<"n">(var10, 7623346409113708819L, var2), h<"P">(var10, var5, 7623154869196151969L, var2), 7622365172660046853L, var2);
            if (!var4) {
               break;
            }
         } catch (Exception var7) {
            Logger var12 = h<"t">(7623411770190740467L, var2);
            String var10001 = c<"n">(19263, 8857875030053402964L ^ var2) + h<"º">(var5, 7622742135981127931L, var2);
            int var10004 = 3 & 5;
            Object[] var10002 = new Object[3 & 5];
            int var17 = 1;
            var17 = 3 & 4;
            boolean var10006 = true;
            var10002[var17] = var7;
            h<"P">(var12, var10001, var10002, 7622814593486492816L, var2);
            var11 = 3 >> 2;
            boolean var15 = true;
            return (boolean)var11;
         }
      }

      return var11;
   }

   public abstract T ƀ(JsonElement var1);

   public C_3FC5E3(String var1, File var2) {
      super(var1, var2);
   }

   public static void Ц(int[] var0) {
      ѕ = var0;
   }

   public static int[] ɫ() {
      return ѕ;
   }

   static {
      long var9 = d ^ 31697674049483L;
      c();
      int[] var10000 = new int[2];
      h<"º">(var10000, 7607713843049364044L, var9);
      Cipher var0;
      Cipher var13 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var9 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)((int)(var9 << var1 * 8 >>> 56));
      }

      var13.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[4];
      int var5 = 0;
      String var4 = "\u0081jêÙ÷¸\\í+då³\u0080°À8Äñãn}äpí¦\u0095ø\u0006(q\u0015RP|<R¡x\u008e¢\u0010\u0099;¾\u0093ÞÚ\u001aUhRÚ \f\u0092?g\föhâí\nB\u0010¢)\u0007 âó]\n.ù©$mm\f(";
      int var6 = "\u0081jêÙ÷¸\\í+då³\u0080°À8Äñãn}äpí¦\u0095ø\u0006(q\u0015RP|<R¡x\u008e¢\u0010\u0099;¾\u0093ÞÚ\u001aUhRÚ \f\u0092?g\föhâí\nB\u0010¢)\u0007 âó]\n.ù©$mm\f("
         .length();
      char var3 = '@';
      int var12 = -1;

      label27:
      while (true) {
         String var14 = var4.substring(++var12, var12 + var3);
         byte var10001 = -1;

         while (true) {
            byte[] var8 = var0.doFinal(var14.getBytes("ISO-8859-1"));
            String var20 = c(var8).intern();
            switch (var10001) {
               case 0:
                  var7[var5++] = var20;
                  if ((var12 += var3) >= var6) {
                     k = var7;
                     l = new String[4];
                     return;
                  }

                  var3 = var4.charAt(var12);
                  break;
               default:
                  var7[var5++] = var20;
                  if ((var12 += var3) < var6) {
                     var3 = var4.charAt(var12);
                     continue label27;
                  }

                  var4 = "x7ÞÏÊ\u0094Û¤ÒØ¥ñUå¼ÿ\u009bîQ$°\u0095$@r±E®¹\u00ad³ß0u÷2MÚÁ\u008e°å\u0096îýnº$\u009e1¡ÖºÖIM\u0010\u0004Ð(Ñ.6|C»¬p\u0080yÝÞø";
                  var6 = "x7ÞÏÊ\u0094Û¤ÒØ¥ñUå¼ÿ\u009bîQ$°\u0095$@r±E®¹\u00ad³ß0u÷2MÚÁ\u008e°å\u0096îýnº$\u009e1¡ÖºÖIM\u0010\u0004Ð(Ñ.6|C»¬p\u0080yÝÞø".length();
                  var3 = '8';
                  var12 = -1;
            }

            var14 = var4.substring(++var12, var12 + var3);
            var10001 = 0;
         }
      }
   }

   private static String c(byte[] var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 7078;
      if (l[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])m.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               m.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/C_3FC5E3", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = k[var5].getBytes("ISO-8859-1");
         l[var5] = c(((Cipher)var4[0]).doFinal(var9));
      }

      return l[var5];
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
         throw new RuntimeException("org/rusherhack/client/impl/C_3FC5E3" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (y[var4] != null) {
         return var4;
      } else {
         Object var5 = x[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 50;
               case 1 -> 21;
               case 2 -> 27;
               case 3 -> 23;
               case 4 -> 58;
               case 5 -> 0;
               case 6 -> 62;
               case 7 -> 44;
               case 8 -> 28;
               case 9 -> 39;
               case 10 -> 51;
               case 11 -> 43;
               case 12 -> 12;
               case 13 -> 47;
               case 14 -> 26;
               case 15 -> 55;
               case 16 -> 16;
               case 17 -> 10;
               case 18 -> 32;
               case 19 -> 33;
               case 20 -> 24;
               case 21 -> 9;
               case 22 -> 34;
               case 23 -> 1;
               case 24 -> 38;
               case 25 -> 49;
               case 26 -> 29;
               case 27 -> 57;
               case 28 -> 8;
               case 29 -> 2;
               case 30 -> 56;
               case 31 -> 46;
               case 32 -> 20;
               case 33 -> 42;
               case 34 -> 13;
               case 35 -> 35;
               case 36 -> 5;
               case 37 -> 52;
               case 38 -> 7;
               case 39 -> 53;
               case 40 -> 37;
               case 41 -> 45;
               case 42 -> 11;
               case 43 -> 6;
               case 44 -> 63;
               case 45 -> 59;
               case 46 -> 18;
               case 47 -> 40;
               case 48 -> 17;
               case 49 -> 31;
               case 50 -> 19;
               case 51 -> 4;
               case 52 -> 41;
               case 53 -> 3;
               case 54 -> 15;
               case 55 -> 54;
               case 56 -> 61;
               case 57 -> 48;
               case 58 -> 25;
               case 59 -> 22;
               case 60 -> 36;
               case 61 -> 60;
               case 62 -> 30;
               default -> 14;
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

            y[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void c() {
      x[0] = "\u001b_CCP=\u0010PR\f-%\u0003W[E";
      x[1] = "ER?\u000fopN].@\u000e~EV*\u001a";
      x[2] = "-oO\u0000:q1uM\\ e!v\u0006M'v'3DA/c+sO\u0000\u0001H-z";
      x[3] = "d!\u001dYl/\u0011\u0001\u0016V}`p\u000f\u001d]y:\u0004";
      x[4] = void.class;
      y[4] = "java/lang/Void";
      x[5] = "\u001dEV8=.\u0003MLw_2\u0004P";
      x[6] = boolean.class;
      y[6] = "java/lang/Boolean";
      x[7] = ",7F.&42?\\aA5#$Q;g3";
      x[8] = "\u001f\u0014j\u0004t\n\u0013\u001ckO=\u0002\u000f\u0014i\u0004Y\u0016\u0013\u0015FXa\u0004\u0005";
      x[9] = "a&vz1,}<t&+8m??7/0k:ez*4~8?˔";
      x[10] = "\u0011\u00119\\\\{\r\u000b;\u0000Fo\u001d\bp\u0011Bg\u001b\r*\\ѱ";
      x[11] = "\u000b;j\u0019,3\u0017!hE6'\u0007\"#T14\u0001gaX9!\r'j\u0019\u0012)\u0003.hE";
      x[12] = "\u0007\u007f/|v@\u000bw.7?H\u0017\u007f,|[\\\u000b~\u0007>tB\u0001~6";
      x[13] = "(Yr73C4Cpk)W$@;z.D\"\u0005f|3_&G|c$\u0018\rXzw\u0012S5Btu(L&Iy|";
      x[14] = "\u001fXIb2}\u0003BK>(i\u0013A\u0000/,a\u0015DZb)e\u0000F\u0000·";
      x[15] = "Q1]\u001e# M+_B94](\u0014S>'[mIU#<_/SJ4{w\u0010_B84R*@Q39[";
      x[16] = "\u0015_";
      x[17] = "\u001f\u001312\u001ee\u001f\u0013sI\u0002i\u001b\u000e.\u000e\u0012\u0000FB?y\u001a}B\u0019\u007f4|`\u001f\u00018+\u0019`\u001fCC";
      x[18] = "WIu6\u0012=\u0010Gh+`.\u0014Sc=`#\u000e[\u007f%\u0005#\u000e\u0019\u0004}\u000e}Q\u0013f5\u001b<R)?(_s\b\u0015u6[sn";
      x[19] = "YE'\u001cyJ\u0017L!H\u0019лgE(KcS\u000b\u0010hG(4";
      x[20] = "=\u001ekoh\u007f;\u0016k=\u0011wj\u0014Vj b6\u001e+n{\"{xjmr};\u0012?kaw\u0006";
      x[21] = "\u000f\u0015qr\u00016UJ1%{`]@O)\nnKK#|Jb\u0000,tvD9W\u0010>h@91";
      x[22] = "|sZ&zM2z\\r\u001aɖBsUq`T.&\u0015}+3~}Gu'Y+{T\u007f\u001a";
      x[23] = ">(OP\n\u0001~8\u0014Xr\u0001o&T9KV~fNDO\r>+(";
      x[24] = "4TOzj n\u000b\u000f-\u0010~v\u0000\u000bxlxpmMowvr\u000b\r\u007f,~\n";
      x[25] = "[&C*/+\u000b2IuOl_.Rx+v@93(~k\u00022N,%+OT";
      x[26] = "~\"n4?B0+h`_з@)v9cE!/~91";
      x[27] = "\u0002!A$a\u001dX$W/\u001dԋ=,Vsa\u0017\u0002&Y)~";
      x[28] = "73K[z<y:M\u000f\u001aѬ\ti_\u0016t-2?E\u001b}B2l\n[|~xr\u000e[\u001a";
      x[29] = "A'\"\u0005\u0005\u001d\u0014g.Nb\u001e\u001c*\f\u0004 \n\u00160\f\u0005\u0018\u0018\u0000V{F\\\u001a\u000bi!\u0019\u001cMq";
      x[30] = "[\fW$C,]\u0004Wv:,\u001c\u0007\u0010qF*\u001ajVf]$\u0018\f\u0016v\u0006,`";
      x[31] = "{f^NFF5oX\u001a&ưEfQ\u0019\\_)3\u0011\u0015\u00178t=\u001aAKQ*l\u001f\u0004&";
      x[32] = "6\u001e<@N\u0013v\u000egH6\u0015c\u001b\u001dDF\t\n\\eJUH`\tcY_u";
      x[33] = "{Pd67\u0011&\u001et'WèJ\u001c5?4\u0016 I3,>+";
      x[34] = "\"PCW\u000b_\u007f\u001eSFkТ\u0013\u001c\u0012^\bXyI\u0014M\u0002e";
      x[35] = "kU\u000f_\u0012\u001dm]\u000f\rk\u00174^[\u0019kG?\f\u0002\u0005W\r!\b\u0002c";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = x[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(y[var4]);
            x[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field e(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field f(Class var0, String var1, Class var2) {
      Field var3 = e(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = f(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field k(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = x[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = y[var4];
         int var7 = var6.indexOf(8);
         Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = e(var12, var10, var11);
            if (var13 != null) {
               x[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = f(var14[var15], var10, var11);
                  if (var13 != null) {
                     x[var4] = var13;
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
               var12 = j(129241362211230L, 0L);
            }
         }
      }
   }

   private static Method e(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method f(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = e(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = f(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method l(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = x[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = y[var4];
         int var7 = var6.indexOf(8);
         Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = j(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = e(var23, var10, var15, var13, var14);
            if (var26 != null) {
               x[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = j(129241362211230L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = f(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     x[var4] = var19;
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
               var23 = j(129241362211230L, 0L);
            }
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'n' && var8 != 208 && var8 != 't' && var8 != 'G') {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'P') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 186) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'n') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 208) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 't') {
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

   private static Object c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = c(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite h(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_3FC5E3" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
