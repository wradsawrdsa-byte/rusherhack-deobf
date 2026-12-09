package org.rusherhack.client.impl;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.Object2ObjectMap.Entry;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.C_50E836;
import org.rusherhack.client.api.bind.key.GLFWConstants;
import org.rusherhack.core.bind.IBindable;
import org.rusherhack.core.bind.key.IKey;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public abstract class C_06A278 implements JsonSerializable {
   private static final long a = C_D10D50.a(581200948364189948L, 7085200025884757750L, MethodHandles.lookup().lookupClass()).a(80928966431675L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final Object[] i = new Object[53];
   private static final String[] j = new String[53];

   public JsonElement η() {
      long var1 = a ^ 98985282821660L;
      C_06A278 var5 = this;
      c<"Õ">(2517514570061011410L, var1);
      JsonArray var4 = new JsonArray();
      ObjectIterator var12;
      ObjectIterator var10000 = var12 = c<"s">(
         c<"s">(c<"s">(c<"T">(this, 2518114913551579629L, var1), 2521796960842433483L, var1), 2518504020523951529L, var1), 2521990323641583808L, var1
      );

      while (c<"s">(var10000, 2517872984618931512L, var1)) {
         IBindable var7;
         Entry var9;
         String var8 = c<"s">(
            var7 = (IBindable)c<"s">(var9 = (Entry)c<"s">(var12, 2521876813315221422L, var1), 2521506541479642487L, var1), 2518723498302163177L, var1
         );

         try {
            if (!c<"s">(var5, var8, 2519038985635214165L, var1)) {
               var10000 = var12;
               continue;
            }
         } catch (class_151 var11) {
            throw c<"Õ">(var11, 2521542239197702390L, var1);
         }

         JsonObject var6 = new JsonObject();
         short var13 = 27663;
         long var10001 = 2436103684297345583L ^ var1;
         short var10003 = 12248;
         long var10004 = 850923480362224121L ^ var1;
         c<"s">(var6, c<"Õ">("bindable", 2518024484710037754L, var1), var8, 2518433251295050934L, var1);
         String var14 = c<"Õ">("<enc:1534fd96>", 2518803257842380689L, var1);
         IKey var10002 = (IKey)c<"s">(var9, 2517659981171252492L, var1);
         int var10005 = 4 ^ 5;
         c<"s">(var6, var14, c<"s">(var10002, (boolean)(4 ^ 5), 2518851329089014971L, var1), 2518433251295050934L, var1);
         var10000 = var12;
         c<"s">(var5, var7, var6, 2518658231159728144L, var1);
         c<"s">(var4, var6, 2521873047359692347L, var1);
      }

      try {
         if (!c<"Õ">(2518298806130109938L, var1)) {
            c<"Õ">(new Setting[1], 2518201426338351170L, var1);
         }

         return var4;
      } catch (class_151 var10) {
         throw c<"Õ">(var10, 2521542239197702390L, var1);
      }
   }

   public void ͼ(IBindable var1, JsonObject var2) {
   }

   public boolean ը(JsonElement var1) {
      long var2 = a ^ 60845403566130L;
      C_06A278 var8 = this;
      long var10001 = -8296290727562633481L;
      JsonArray var9 = var1.getAsJsonArray();
      var10001 = -8296139957947837756L;
      Iterator var7;
      Iterator var10 = var7 = var9.iterator();

      while (true) {
         var10001 = -8295870809386829034L;
         if (!var10.hasNext()) {
            boolean var30 = true;
            return true;
         }

         var10001 = -8299592286832555648L;
         JsonElement var11 = (JsonElement)var7.next();
         var10001 = -8296020416442924178L;
         JsonObject var12 = var11.getAsJsonObject();
         short var10002 = 1811;
         long var10003 = 38629783258009375L ^ var2;
         var10003 = -8295704464886327596L;
         String var24 = "bindable";
         var10003 = -8296349819153580587L;
         JsonElement var19 = var12.get(var24);
         long var25 = -8299940959246906652L;
         String var4 = var19.getAsString();
         short var20 = 23680;
         long var26 = 1101446404888417421L ^ var2;
         long var27 = -8297042940975513153L;
         String var21 = C_50E836.ˤ("vPd");
         long var28 = -8296349819153580587L;
         JsonElement var13 = var12.get(var21);
         var10001 = -8299940959246906652L;
         String var14 = var13.getAsString();
         var10001 = -8299917323929884916L;
         IKey var5 = GLFWConstants.fromLabel(var14);
         var10 = var7;
         long var29 = -8296675614452197437L;
         long var10004 = -8295684957963470976L;
         var8.Ν.setBind(var4, (String)var5);
      }
   }

   public C_06A278(C_2EDE41 var1) {
      this.Ν = var1;
   }

   public abstract boolean ǖ(String var1);

   static {
      a();
      long var0 = a ^ 120245227114015L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[4];
      int var7 = 0;
      String var6 = "±:\tÆø\u001cº\u009f7\u008aÿúÊe3\u001eI]ldh¤Ê\u001b\u009eªÔê_7a\u0005\u0010¦§6ÅTøüÓ\u0096D\u009e\u0001Ü<V\u0095";
      int var8 = "±:\tÆø\u001cº\u009f7\u008aÿúÊe3\u001eI]ldh¤Ê\u001b\u009eªÔê_7a\u0005\u0010¦§6ÅTøüÓ\u0096D\u009e\u0001Ü<V\u0095".length();
      char var5 = ' ';
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var6.substring(++var12, var12 + var5);
         byte var10001 = -1;

         while (true) {
            byte[] var10 = var2.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = a(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var19;
                  if ((var12 += var5) >= var8) {
                     c = var9;
                     d = new String[4];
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

                  var6 = "âì%\u001blÕÝ³Kâ\u0084S¶\u009el\u0002 O\u0002ê\u00115V`3LëIVÑègIå´³ñ1ýµCû;\u0082cü\u009fìq";
                  var8 = "âì%\u001blÕÝ³Kâ\u0084S¶\u009el\u0002 O\u0002ê\u00115V`3LëIVÑègIå´³ñ1ýµCû;\u0082cü\u009fìq".length();
                  var5 = 16;
                  var12 = -1;
            }

            var13 = var6.substring(++var12, var12 + var5);
            var10001 = 0;
         }
      }
   }

   private static class_151 b(class_151 var0) {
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

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 1241;
      if (d[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])e.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               e.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/C_06A278", var10);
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
         d[var5] = a(((Cipher)var4[0]).doFinal(var9));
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
         throw new RuntimeException("org/rusherhack/client/impl/C_06A278" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (j[var4] != null) {
         return var4;
      } else {
         Object var5 = i[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 59;
               case 1 -> 1;
               case 2 -> 54;
               case 3 -> 20;
               case 4 -> 17;
               case 5 -> 12;
               case 6 -> 50;
               case 7 -> 21;
               case 8 -> 36;
               case 9 -> 29;
               case 10 -> 49;
               case 11 -> 22;
               case 12 -> 23;
               case 13 -> 56;
               case 14 -> 26;
               case 15 -> 43;
               case 16 -> 27;
               case 17 -> 62;
               case 18 -> 10;
               case 19 -> 16;
               case 20 -> 30;
               case 21 -> 5;
               case 22 -> 39;
               case 23 -> 55;
               case 24 -> 38;
               case 25 -> 52;
               case 26 -> 53;
               case 27 -> 51;
               case 28 -> 37;
               case 29 -> 48;
               case 30 -> 45;
               case 31 -> 4;
               case 32 -> 40;
               case 33 -> 47;
               case 34 -> 28;
               case 35 -> 13;
               case 36 -> 24;
               case 37 -> 31;
               case 38 -> 18;
               case 39 -> 2;
               case 40 -> 0;
               case 41 -> 60;
               case 42 -> 58;
               case 43 -> 63;
               case 44 -> 11;
               case 45 -> 7;
               case 46 -> 15;
               case 47 -> 61;
               case 48 -> 9;
               case 49 -> 46;
               case 50 -> 32;
               case 51 -> 44;
               case 52 -> 57;
               case 53 -> 41;
               case 54 -> 33;
               case 55 -> 35;
               case 56 -> 8;
               case 57 -> 25;
               case 58 -> 6;
               case 59 -> 34;
               case 60 -> 42;
               case 61 -> 3;
               case 62 -> 14;
               default -> 19;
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

            j[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      i[0] = " }!)\u0016],u b_U0}\");A,|\tk\u0014_&|8";
      i[1] = "O\\m=X/DS|r%7WTu;";
      i[2] = "@uet\u001f;\\og(\u0005/Ll,9\u0001'Jivt\f>F)`3\u0003*\u0001lg#C\tcAU\u0019\u0002 \\sc4\u0019=";
      i[3] = "^mx%_fBwzyErRt1hBaT1}bCw\u001ftzr\u0003Zzzf";
      i[4] = "$`O1\u001b\u00158zMm\u0001\u0001(y\u0006|\u0005\t.|\\1\u0000\r;~\u0006Ɛ";
      i[5] = "\u0012TJ\u0019hs\u000eNHErg\u001eM\u0003Tvo\u0018HY\u0019sk\rJ\u0003ķ";
      i[6] = "L^\u0000\u000e\u0005\u000eRV\u001aAb\u000fCM\u0017\u001bD\t";
      i[7] = "!_q\u001a\b<*P`Ui2![d\u000f";
      i[8] = "\f9U\u001b\fe\u00001TPEm\u001c9V\u001b!y\u00008yG\u0019k\u0016";
      i[9] = "f=yMd<j5x\u0006-4v=zMI j<[\u0001i6f&";
      i[10] = boolean.class;
      j[10] = "java/lang/Boolean";
      i[11] = "\u007f\u0007=0M5c\u001d?lW!s\u001et}S)u\u001b.0ϻ";
      i[12] = "\u0010\u0016\u001f<N,\f\f\u001d`T8\u001c\u000fVqP0\u001a\n\f<])\u0016J\r{\u0012.\u0016\n\u001c}Kw(\r\u0016vS.<\u000b\u0016fY7\u000b,\u0019|X5\u001a\u0016:sO<";
      i[13] = "Fk\u0012\u007foWZq\u0010#uCJr[2rPL7\u00178sF\u0007[\u001c?yoHw\u00146xPkx\u00064";
      i[14] = void.class;
      j[14] = "java/lang/Void";
      i[15] = ";f\u0000I^\u000e;f\u0017\u0015R\u0001!-\u0017\u000bR\u0014&\\ER\u0002";
      i[16] = "fq$6\u000b3bl$'\u00163!ck0\u0011/{lfm\n8e`i7\u0016t@g`&\u0006.=Jh)\u00009{Hk3A\u001faqx:";
      i[17] = "\nW\b\u0004\u001aY#n\u0014\u001e\u0018\u00059z\u0004\u001dS\u0014>i\u0002X\u000e\u0012%o\u000e\u0018\u001aY\u0002~\u0013\u0002\u0014\u00196 ";
      i[18] = "6\u0012\u000e\"\r`2\u000f\u000e3\u0010`q\u0000A$\u0017|+\u000fLy\fk5\u0003C#\u0010'\u0010\u0004J2\u0000}m)B=\u0006j++A'";
      i[19] = "\u0000\rmoBC\u001c\u0017o3XW\f\u0014$\"_D\nQy$DB\u0006\u0011mocS\u001b\u000bc/W";
      i[20] = "\u0012mdK:;\u0016pdZ';U\u007f+M '\u000fp&\u0010;0\u0011|)J'|4{ [7&(|>";
      i[21] = "d\u0016^q\rJ`\u000b^`\u0010J#\u0004\u0011w\u0017Vy\u000b\u001c*\fAg\u0007\u0013p\u0010\rB\u0000\u001aa\u0000WD\u0016\u0015v\u0002Wb\u0010";
      i[22] = " \u0012]hh^\t+Arj\u0002\u0013?Qq!\u0013\u0014,W4|\u0015\u000f*[th^(;Fnf\u001e\u001ce";
      i[23] = "\u0002m\u0004?d\u0012\u001ew\u0006c~\u0006\u000etMry\u0015\b1\u0001xx\u0003CV!xx\u0003\f}\u000ft";
      i[24] = "{G4F7D&\u0005,\u0006\u000b\u001fAT;]q\u000b\"]w_vu(O)Gu\u0016!\u0003+@\u000b";
      i[25] = "&Tg\u0018Y\u0007t\b1[\"\r!M\u0015\u000fSbq\u0001m\u000fR\u0006.Q?\u001d\"";
      i[26] = "mz$:Pil(.\\\u0003op\u0003>\u0007\u0010xm,*\\Uk=u96\r9|4E";
      i[27] = "Ge\\O8=\u001bd\rZY2\u0004zTa06\u0013y1\u001c0mAa[Db,\u0000\u001d\u000bJad\u0001b\fU$>~";
      i[28] = "=\n\f\u0012|obZY[Fyo\\gBvqe\f\fC${\u0003\u0001\u001cO6soY\u0002^%\u0010";
      i[29] = "\u00061s]}q]=j^\u001daZ}\\]{bmly]frMp\u0016P!vN;gGapN\u0001";
      i[30] = "J(~\"v\u0014]%3)\u0012\u0017[t;{n\u0011]\u0019,mm\fEf<\"cO'";
      i[31] = "\u0003\u0012\u001csl*C\u001c\u001b\u007f\t#RS\u0004\u00194u\u0004N\b}k%V\\x";
      i[32] = "\u0001,]w\u0015\n^|\b>/\u0014C{L/S\u0012E\u0016\nwK\u001fZyJyL\u0013?";
      i[33] = "(n~I:mlr`JSљ\u0013qpCm`l'`Tm\u0007";
      i[34] = "\u0003O)y N\u0002\u001d#\u001fsH\u001e63]gB\u00048\"}qN\u001e\u007fv/c\u0018\\\u00034fv\u001fb";
      i[35] = "ro\u0002K\"+ 3T\bY!uvmX=3u\n\u000e\u0001b#hnQQ01\u0018";
      i[36] = "ug6JTm5i1F1b -\u0014MA~Ii;DA2r;9DR\u0002";
      i[37] = "\r]\u001e\u0015ziP\u001f\u0006UFԸ7FS\u000f d\\G\u0001\u0005Fg^C\u0013^}5\\C\u0000n";
      i[38] = "\u000e+s\r(SB7%\n\u0014N>op\u0003+\u001eT7\"Bjb\u0007?(\rh\b_miL\u0014";
      i[39] = "73Jw\u00069l?Stf=k\u007few\u0000*\u0006:F'Y:lb\u0014f\u0018F<l\u0017.\u00199;sRtfw}o_u\n/c~L\u0016";
      i[40] = "\"\u0013~\\_Af\u000f`_6Ȫ\u0019\fpV\bLfZ`A\b+(\u0019}OUGp\u0007l\\6";
      i[41] = "pIit6X-\u000bq4\nϼJ\be`i\u0000 Ly~j";
      i[42] = "f\u0016y(:\u00043\r`1\nν\nBv+zV1\u0010t+if";
      i[43] = "\u0019\b\")w<DJ:iKβ#\u0013o3-1H\u0012=9K";
      i[44] = "rGg\u0006\r90\u000er\u00013, \u001b@AT=!\rdJ3|%F'GY$w\u0007f;\n,}HdQR~<\t\u0018\nH)<\u0014tRV8/w";
      i[45] = "\u001fc\u0006\u0005\u001d8]*\u0013\u0002#+L/y\u0001Ju\u001e/\u0013Y\u00184_S\u0018\bB\"\u001d8\u0019ZHD";
      i[46] = "e#h\u001c<fdqbzo`xZr8{jbZs\u0000i|\u0004-3\u001117{rcDx\r";
      i[47] = "gJ\u001dwRZp\n\u001bwhLa\u0014\be\u0014\u0011L\u001c\u0007c\u0003WF\u0010\u0019t\u0019pf\necY\u0014;\u0012\u0007tTY0v";
      i[48] = "U\u0004#Uu\u0017[\r%\u0014H\u001aW\u0012\rN.\u0019`\u0003)B2\u0018\\\u0005*/q\u001c\u000bQ;E)NJ\u0010G";
      i[49] = ")S>3Cst\u0011&s\u007f̶\u0013F),\u0005\u007fqH *DB-\u0019<uA>oP)r\u007fshE3+\u0013+vT H";
      i[50] = "\u0017bd4Cl\u0010}!n<|@q\u0018eV~I\rceXc\u001d61gXp-45=\u0003oGlg|B\u0013";
      i[51] = "4\u001f\ba\bv{\u001bGbyʤ\u0004\u0018\u001ehF4n@L)\u0007H=HFf\u0005\"e\u001a\u0007'y";
      i[52] = "x ,C9.%b4\u0003\u0005ǁBc8\t:c(;jH{\u001f}35H5$/15[\u0005";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = i[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(j[var4]);
            i[var4] = var5;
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
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = j[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               i[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     i[var4] = var13;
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
               var12 = b(530636261611352L, 0L);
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
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = j[var4];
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
               i[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(530636261611352L, 0L);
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
                     i[var4] = var19;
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
               var23 = b(530636261611352L, 0L);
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
         if (var8 != 'T' && var8 != 220 && var8 != 226 && var8 != 201) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 's') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 213) {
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
            } else if (var8 == 220) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 226) {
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

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_06A278" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
