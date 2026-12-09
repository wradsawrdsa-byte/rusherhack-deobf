package org.rusherhack.client.impl;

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
import java.util.List;
import java.util.Map;
import java.util.function.ToIntFunction;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.api.feature.window.ResizeableWindow;
import org.rusherhack.client.api.ui.window.content.component.ParagraphComponent;
import org.rusherhack.client.api.ui.window.view.ListView;
import org.rusherhack.client.api.ui.window.view.ListView$Column;
import org.rusherhack.client.api.ui.window.view.TabbedView;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.local.LocalAccess;

public final class C_F0113D extends ResizeableWindow {
   private final ListView<C_360478> Ї;
   private final TabbedView Ѳ;
   private final ListView$Column Ȝ;
   public final List<C_360478> ҝ;
   private final ListView$Column ù;
   private static final long c = C_D10D50.a(1865190173397703208L, -5104804233605738286L, MethodHandles.lookup().lookupClass()).a(260645126261134L);
   private static final String[] e;
   private static final String[] p;
   private static final Map q = new HashMap(13);
   private static final long r;
   private static final Object[] s = new Object[26];
   private static final String[] t = new String[26];

   @Override
   public WindowView getRootView() {
      long var1 = c ^ 137935167623059L;
      long var10001 = 3558917201021720775L;
      return this.Ѳ;
   }

   public C_F0113D() {
      long var1 = c ^ 99843153748280L;
      C_F0113D var3 = this;
      short var10006 = 8475;
      long var10007 = 8208777436628190885L ^ var1;
      super("ListTest", 300.0, 300.0, 300.0, 200.0);
      this.ҝ = new ArrayList<>();
      short var16 = 12773;
      long var10008 = 5440504712914998873L ^ var1;
      this.Ї = new ListView<>(e<"G">("ExampleList", 6902698606419407217L, var1), this, e<"µ">(this, 6902269670767698793L, var1));
      ListView var10003 = e<"µ">(this, 6902179032016955155L, var1);
      short var10004 = 1136;
      long var10005 = 974572366577083338L ^ var1;
      this.Ȝ = e<"h">(var10003, e<"G">("Name", 6901840108314864253L, var1), 6902072657855710478L, var1);
      ListView var10001 = e<"µ">(this, 6902179032016955155L, var1);
      short var10002 = 23216;
      long var11 = 144698969061195021L ^ var1;
      this.ù = e<"h">(var10001, e<"G">("Year", 6902698606419407217L, var1), e<"G">((ToIntFunction<C_360478>)var0 -> {
         long var1x = c ^ 123070699109235L;
         long var10001x = 5009609908887868607L;
         return var0.ϵ;
      }, 6902628270852233025L, var1), 0.4, 6901959835826351729L, var1);
      int var10000 = 3 ^ 3;
      short var9 = 1;
      int var5 = var10000;

      while (true) {
         int var8 = (int)r;
         boolean var12 = true;
         if (var10000 >= var8) {
            ArrayList var6;
            e<"h">(var6 = new ArrayList(), e<"µ">(var3, 6902179032016955155L, var1), 6902213631503638113L, var1);
            short var14 = 7561;
            long var15 = 8502391413233236530L ^ var1;
            e<"h">(
               var6,
               new ParagraphComponent(var3, e<"G">("This is some persistent content that is rendered below the listview", 6901840108314864253L, var1)),
               6902213631503638113L,
               var1
            );
            var3.Ѳ = new TabbedView(var3, var6);
            return;
         }

         C_360478 var4;
         C_360478 var7 = var4 = new C_360478(var3, var3, e<"µ">(var3, 6902179032016955155L, var1));
         var9 = 15704;
         long var13 = 2531111592127535847L ^ var1;
         e<"ð">(var7, "Example " + var5, 6901808698452339527L, var1);
         var5++;
         e<"h">(e<"µ">(var3, 6902269670767698793L, var1), var4, 6902213631503638113L, var1);
         var10000 = var5;
      }
   }

   static {
      j();
      long var5 = c ^ 55727092242097L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var5 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)((int)(var5 << var8 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var14 = new String[6];
      int var12 = 0;
      String var11 = "y\fL\u0014*ÕÕ3nz À cp!\u0002ªZ\u0094\\P\u0000\u00ad s,\u009a\u0092¦BM¾o2×\u0097Æ\u0093à\u0087wø\u0087c\u0000&ô½üÐÓ\u0017ÑçUï\u0010Û]¾B¯½\u0002\u0017±a¬M\u0002\u0093Í+ !\u001bèæ\u0098ÐNs\b\u0084Ð#[\u0017Ò/¹u\u0010oo¢6\u0083\u001c\u0019¡Ð½ñ®s";
      int var13 = "y\fL\u0014*ÕÕ3nz À cp!\u0002ªZ\u0094\\P\u0000\u00ad s,\u009a\u0092¦BM¾o2×\u0097Æ\u0093à\u0087wø\u0087c\u0000&ô½üÐÓ\u0017ÑçUï\u0010Û]¾B¯½\u0002\u0017±a¬M\u0002\u0093Í+ !\u001bèæ\u0098ÐNs\b\u0084Ð#[\u0017Ò/¹u\u0010oo¢6\u0083\u001c\u0019¡Ð½ñ®s"
         .length();
      char var10 = 24;
      int var17 = -1;

      label37:
      while (true) {
         String var18 = var11.substring(++var17, var17 + var10);
         byte var10001 = -1;

         while (true) {
            byte[] var15 = var7.doFinal(var18.getBytes("ISO-8859-1"));
            String var26 = f(var15).intern();
            switch (var10001) {
               case 0:
                  var14[var12++] = var26;
                  if ((var17 += var10) >= var13) {
                     e = var14;
                     p = new String[6];
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var5 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var5 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = -2504745754918038933L;
                     byte[] var4 = var0.doFinal(
                        new byte[]{
                           (byte)((int)(var2 >>> 56)),
                           (byte)((int)(var2 >>> 48)),
                           (byte)((int)(var2 >>> 40)),
                           (byte)((int)(var2 >>> 32)),
                           (byte)((int)(var2 >>> 24)),
                           (byte)((int)(var2 >>> 16)),
                           (byte)((int)(var2 >>> 8)),
                           (byte)((int)var2)
                        }
                     );
                     long var30 = ((long)var4[0] & 255L) << 56
                        | ((long)var4[1] & 255L) << 48
                        | ((long)var4[2] & 255L) << 40
                        | ((long)var4[3] & 255L) << 32
                        | ((long)var4[4] & 255L) << 24
                        | ((long)var4[5] & 255L) << 16
                        | ((long)var4[6] & 255L) << 8
                        | (long)var4[7] & 255L;
                     var10001 = -1;
                     r = var30;
                     return;
                  }

                  var10 = var11.charAt(var17);
                  break;
               default:
                  var14[var12++] = var26;
                  if ((var17 += var10) < var13) {
                     var10 = var11.charAt(var17);
                     continue label37;
                  }

                  var11 = "füP1Þmýþ\u0092Ø\u000bâG¡.=\u0089ñÑà¿\u008cR¸Ä\u0082¹ý®´FÂº6JÑ\u0010\u0010Ý\u0011X'E\"]\u008fî$Ò´å9p¦9ø@§C\n,¨\u0099\u001bvé=\bì¸$\u008fP+\u0002'\u0080Ó³L~æ\"ï\u0004à\u009dÅ\u009d?m\u0010Ò\u0005itÓ\u000e\u0010\ni'ïä\u008b\u0018\u009d\u001b©@^\u009a\u0010z\u0097\b4\u0019w´à'Æ±£\u0090\u0095GP";
                  var13 = "füP1Þmýþ\u0092Ø\u000bâG¡.=\u0089ñÑà¿\u008cR¸Ä\u0082¹ý®´FÂº6JÑ\u0010\u0010Ý\u0011X'E\"]\u008fî$Ò´å9p¦9ø@§C\n,¨\u0099\u001bvé=\bì¸$\u008fP+\u0002'\u0080Ó³L~æ\"ï\u0004à\u009dÅ\u009d?m\u0010Ò\u0005itÓ\u000e\u0010\ni'ïä\u008b\u0018\u009d\u001b©@^\u009a\u0010z\u0097\b4\u0019w´à'Æ±£\u0090\u0095GP"
                     .length();
                  var10 = 'p';
                  var17 = -1;
            }

            var18 = var11.substring(++var17, var17 + var10);
            var10001 = 0;
         }
      }
   }

   private static String f(byte[] var0) {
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

   private static String d(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 30834;
      if (p[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])q.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               q.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/C_F0113D", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = e[var5].getBytes("ISO-8859-1");
         p[var5] = f(((Cipher)var4[0]).doFinal(var9));
      }

      return p[var5];
   }

   private static Object d(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = d(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_F0113D" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int K(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (t[var4] != null) {
         return var4;
      } else {
         Object var5 = s[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 28;
               case 1 -> 39;
               case 2 -> 24;
               case 3 -> 30;
               case 4 -> 19;
               case 5 -> 18;
               case 6 -> 54;
               case 7 -> 51;
               case 8 -> 11;
               case 9 -> 27;
               case 10 -> 46;
               case 11 -> 6;
               case 12 -> 3;
               case 13 -> 17;
               case 14 -> 32;
               case 15 -> 48;
               case 16 -> 26;
               case 17 -> 59;
               case 18 -> 12;
               case 19 -> 37;
               case 20 -> 53;
               case 21 -> 41;
               case 22 -> 0;
               case 23 -> 60;
               case 24 -> 22;
               case 25 -> 23;
               case 26 -> 29;
               case 27 -> 52;
               case 28 -> 16;
               case 29 -> 20;
               case 30 -> 45;
               case 31 -> 38;
               case 32 -> 55;
               case 33 -> 49;
               case 34 -> 1;
               case 35 -> 9;
               case 36 -> 40;
               case 37 -> 14;
               case 38 -> 42;
               case 39 -> 7;
               case 40 -> 34;
               case 41 -> 5;
               case 42 -> 8;
               case 43 -> 44;
               case 44 -> 33;
               case 45 -> 10;
               case 46 -> 56;
               case 47 -> 35;
               case 48 -> 13;
               case 49 -> 4;
               case 50 -> 25;
               case 51 -> 21;
               case 52 -> 50;
               case 53 -> 36;
               case 54 -> 61;
               case 55 -> 31;
               case 56 -> 63;
               case 57 -> 58;
               case 58 -> 47;
               case 59 -> 57;
               case 60 -> 62;
               case 61 -> 43;
               case 62 -> 2;
               default -> 15;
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

            t[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void j() {
      s[0] = "\u0001A\u0003\r T\u001d[\u0001Q:@\rXJ@>H\u000b]\u0010\r;L\u001e_Jī";
      s[1] = int.class;
      t[1] = "java/lang/Integer";
      s[2] = "\u0010\u0011\u0014u!\u0012\f\u000b\u0016);\u0006\u001c\b]8?\u000e\u001a\r\u0007u:\n\u000f\u000f]ɼ";
      s[3] = "-8\u001a&m31\"\u0018zw'!!Sks/'$\t&~6+d\ba11+$\u0019ghh4#\u0018\u007f1\n+9\t^v#5";
      s[4] = "Ne0)BYEj!f?AVm(/";
      s[5] = "I\u001d\u000fyp[U\u0007\r%jOE\u0004F4nGC\u0001\u001cyc^OA\u001d>,YO\u0001\f8u\u0000P\u0006\r ,bO\u001c\u001c\u0001kKQK+8n[K\u0001";
      s[6] = "\u0010TG(K.\u000e\\]g)2\tA";
      s[7] = "@wO/E.Kx^`$ @sZ:";
      s[8] = boolean.class;
      t[8] = "java/lang/Boolean";
      s[9] = "D'Z;eOZ/@t\bUC6M(*NA4";
      s[10] = double.class;
      t[10] = "java/lang/Double";
      s[11] = "\u000fdH4-p\u0013~Jh7d\u0003}\u0001y3l\u0005x[4>u\t8Zn6i\u00138@x5`\u0003b\\4\u000fi\u0001oJh\u0012`\u0013eN}:";
      s[12] = "\u001dU\u0007H-\u001c\u0001O\u0005\u00147\b\u0011LN\u00050\u001b\u0017\t\u000e\t+\u0000\u0014N\u0003\u0007+\u0000\u001dIN\u0012&\u0019\u0017\t.\t+\u0000\u0014N\u0003\u0007+\u0000\u001dI";
      s[13] = "\u0017-5B(p\t%/\r`p\u0013/7JikS\u0018,jhq;9-@rl\u0012\"";
      s[14] = "]^L%1\u0011ADNy+\u0005QG\u0005h/\rWB_%\"\u0014[\u0002^bm\u0013[BOd4JDEN|m0SNIn'2[I\\";
      s[15] = "X.5fg*Om2\u000f϶\u0012\u0007h<pn.]k'5";
      s[16] = "L\fS;5RH\u000b\r}Kзv\u000f^=._LS\fzu";
      s[17] = ":\bG F\u0005fZ\u0000{!Vl\u000er\"EBe\u00049\u007fZ\\:XB:K\u0003`b\u0002;AFm\u001f_#@S\u0000";
      s[18] = "Vc\u00175\u001dtRdIscҋlfN|\u0004z\u0002b\u0014p\u000e";
      s[19] = "N{{#\u0006uJ!w)br\u001e)JyZ\"\u0002>0-\u0001q\u0018Ew\"\u0004tC\"7|\u0005#r";
      s[20] = "IA$-^JFSt}0Yy\u000b3/\nO\u0002N\"pPuCJ+v\n\u000e\u0006[t,0";
      s[21] = "3\\W\u0014Xm$\u001fP}ԙUo]_G\u000e.*L\u0000\u001d";
      s[22] = "\u0003AfU={\u0007F8\u0013Cѫ9\u0011>L,lP\u001aeR{";
      s[23] = "H\u0011!\u0007JL\u0014Cf\\-\u001f\u001e\u0017\u0014\u0005I\u000b\u0017\u001d_XV\u0015HA$\u001dGJ\u0012{a\u0018\\\u000eN\u0017c[O\u001brDo\rA\u0007\r\u0016bY\u0015vI\u0005?\u001b@\u000b\u0014\u001d>\u000e-";
      s[24] = "\u001dS)P$FH\u001b.\u0010B\r\"\u0011oJx\u001bYT~\u0015\"!\u0018Pw\u0013xZ]A(IB";
      s[25] = "?\u000fg\u000bh3=Lt\u001eT4f\u0010n\u001a.>g\u001aW\u0015(_0\u0010sM43z\u001f{\u001aTa{\u0004nO8c8\u0017{s";
   }

   private static Class L(long var0, long var2) {
      Class var5 = null;
      int var4 = K(var0, var2);
      Object var6 = s[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(t[var4]);
            s[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field s(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field t(Class var0, String var1, Class var2) {
      Field var3 = s(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = t(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field M(long var0, long var2) {
      int var4 = K(var0, var2);
      Object var5 = s[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = t[var4];
         int var7 = var6.indexOf(8);
         Class var8 = L(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = L(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = s(var12, var10, var11);
            if (var13 != null) {
               s[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = t(var14[var15], var10, var11);
                  if (var13 != null) {
                     s[var4] = var13;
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
               var12 = L(507951720218711L, 0L);
            }
         }
      }
   }

   private static Method s(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method t(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = s(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = t(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method N(long var0, long var2) {
      int var4 = K(var0, var2);
      Object var5 = s[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = t[var4];
         int var7 = var6.indexOf(8);
         Class var8 = L(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = L(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = s(var23, var10, var15, var13, var14);
            if (var26 != null) {
               s[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = L(507951720218711L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = t(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     s[var4] = var19;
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
               var23 = L(507951720218711L, 0L);
            }
         }
      }
   }

   private static MethodHandle j(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 181 && var8 != 240 && var8 != 248 && var8 != 205) {
            var11 = N(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'h') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'G') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = M(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 181) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 240) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 248) {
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

   private static Object j(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = j(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("j".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_F0113D" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
