package org.rusherhack.client.api.utils;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpRequest.BodyPublisher;
import java.net.http.HttpRequest.Builder;
import java.net.http.HttpResponse.BodyHandler;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.function.Function;
import java.util.regex.Pattern;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;
import org.rusherhack.local.LocalHttp;

public final class WebUtils {
   public static final String USER_AGENT;
   public static final Gson GSON;
   public static final HttpClient HTTP_CLIENT;
   public static final String LEGIT_USER_AGENT;
   public static final Pattern URL_PATTERN;
   private static final long a = C_D10D50.a(-5906594949717416042L, -7876749413941169394L, MethodHandles.lookup().lookupClass()).a(111203673224371L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long e;
   private static final Object[] f = new Object[71];
   private static final String[] g = new String[71];

   public static Builder newJsonPostRequest(URI var0, String var1) {
      long var2 = a ^ 128596802795049L;
      return b<"î">(
         b<"î">(b<"E">(var0, -718387231520671881L, var2), b<"E">(var1, -720168012760062631L, var2), -719685876996101729L, var2),
         b<"E">(a<"o">(3612, 6925113421284111339L ^ var2), -712960234903596271L, var2),
         b<"E">(a<"o">(2976, 3944795014149862993L ^ var2), -718988301934700528L, var2),
         -712696726245200052L,
         var2
      );
   }

   static {
      long var21 = a ^ 77884752226858L;
      a();
      Cipher var12;
      Cipher var10000 = var12 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var21 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var13 = 1; var13 < 8; var13++) {
         var10003[var13] = (byte)((int)(var21 << var13 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var19 = new String[9];
      int var17 = 0;
      String var16 = "\u000eÈ\u0092ÂZ\u0098$\u0091`y\u0010êØ.æ\u0018\u009fe\u001d\txúÄ\u001bÝ\u0017wpàø,\u009d\fÿOÄ\u0003D\u00169\u0092\u0099\u0089\u008dw_Ú¶ýÊ\u0084é\u0019 ¨\u0089\u00181Aø\r\u001e\u0002\u009aYó\u0099Ík\u0089dÑ'J\u0013ü\u0085ê\u0006i*(\u00813Ü¢\u008c\u0089Ï\u0096\u0097sê°\u000eD×Xü\u009dC[õå\u0084ÿ\u0097¶\u000f4 9[vL)½mkXe\r \u000e\u0011P¦\u0096;ô\u0017.¥d e³A\u0013Á\u0088\u000f]¥¼ó\u0002Ñè\u0007\u0090H\u0012\u0084g0þ\u007f\\çW4¶+\u0090ÅLd\u00ad%q,wj{ +C¨®&T\u0081Su)\u0098\u009d\u0019\b-ö\u001e®ñ\\\u009a\u0086\u0091\u0084GíQä¸·±\u008b\u0019ú\u001deï§>ÇîV\u000eçpÉòt(\\YD\u0093\u0001\u008cB\u0002Àô\u0007ÅW\u0094\u0004kóp¯\u0098ª¡\u0094]0r\u0094tèª;\u00ad¥\u0088;ñ?7ß&¿¹øÝL\u0015Xü\u00ad¤¶i¢B\u008e$®\fgÅã¿!\u001dPOpsçÕð,\u001f\u0087·LQ\u0091\u008f\u0017L\u0007å\u0093Ñ×cÀ¡òQYÙ\u0093û4dÈâ\u008c¼\t\u0093û¼5Ù L\u0017þn\u0092\u001e8\u0094éà©}¥]È>ý\u001eÉÍº\u0010AjïéZ\u0094\u0017ú\u0088Îã\u000b~\u0005ÛÑá'ý¦É{@\u008d)m4\rf¶\u0090\u0087\u0090\u009f \u0017\u001a\u009e\u0019oëp\u0011=t¬bÓ(\u008bb¤ÅÆÐî?\r\u0094\u009e\u009a\u0099}a*-Æ";
      int var18 = "\u000eÈ\u0092ÂZ\u0098$\u0091`y\u0010êØ.æ\u0018\u009fe\u001d\txúÄ\u001bÝ\u0017wpàø,\u009d\fÿOÄ\u0003D\u00169\u0092\u0099\u0089\u008dw_Ú¶ýÊ\u0084é\u0019 ¨\u0089\u00181Aø\r\u001e\u0002\u009aYó\u0099Ík\u0089dÑ'J\u0013ü\u0085ê\u0006i*(\u00813Ü¢\u008c\u0089Ï\u0096\u0097sê°\u000eD×Xü\u009dC[õå\u0084ÿ\u0097¶\u000f4 9[vL)½mkXe\r \u000e\u0011P¦\u0096;ô\u0017.¥d e³A\u0013Á\u0088\u000f]¥¼ó\u0002Ñè\u0007\u0090H\u0012\u0084g0þ\u007f\\çW4¶+\u0090ÅLd\u00ad%q,wj{ +C¨®&T\u0081Su)\u0098\u009d\u0019\b-ö\u001e®ñ\\\u009a\u0086\u0091\u0084GíQä¸·±\u008b\u0019ú\u001deï§>ÇîV\u000eçpÉòt(\\YD\u0093\u0001\u008cB\u0002Àô\u0007ÅW\u0094\u0004kóp¯\u0098ª¡\u0094]0r\u0094tèª;\u00ad¥\u0088;ñ?7ß&¿¹øÝL\u0015Xü\u00ad¤¶i¢B\u008e$®\fgÅã¿!\u001dPOpsçÕð,\u001f\u0087·LQ\u0091\u008f\u0017L\u0007å\u0093Ñ×cÀ¡òQYÙ\u0093û4dÈâ\u008c¼\t\u0093û¼5Ù L\u0017þn\u0092\u001e8\u0094éà©}¥]È>ý\u001eÉÍº\u0010AjïéZ\u0094\u0017ú\u0088Îã\u000b~\u0005ÛÑá'ý¦É{@\u008d)m4\rf¶\u0090\u0087\u0090\u009f \u0017\u001a\u009e\u0019oëp\u0011=t¬bÓ(\u008bb¤ÅÆÐî?\r\u0094\u009e\u009a\u0099}a*-Æ"
         .length();
      char var15 = '8';
      int var24 = -1;

      label49:
      while (true) {
         String var25 = var16.substring(++var24, var24 + var15);
         byte var10001 = -1;

         while (true) {
            byte[] var20 = var12.doFinal(var25.getBytes("ISO-8859-1"));
            String var36 = a(var20).intern();
            switch (var10001) {
               case 0:
                  var19[var17++] = var36;
                  if ((var24 += var15) >= var18) {
                     b = var19;
                     c = new String[9];
                     LEGIT_USER_AGENT = a<"o">(20215, 1777128242825015040L ^ var21);
                     Cipher var7;
                     var10000 = var7 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var21 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var8 = 1; var8 < 8; var8++) {
                        var10003[var8] = (byte)((int)(var21 << var8 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var9 = 778746451593032021L;
                     byte[] var11 = var7.doFinal(
                        new byte[]{
                           (byte)((int)(var9 >>> 56)),
                           (byte)((int)(var9 >>> 48)),
                           (byte)((int)(var9 >>> 40)),
                           (byte)((int)(var9 >>> 32)),
                           (byte)((int)(var9 >>> 24)),
                           (byte)((int)(var9 >>> 16)),
                           (byte)((int)(var9 >>> 8)),
                           (byte)((int)var9)
                        }
                     );
                     long var40 = ((long)var11[0] & 255L) << 56
                        | ((long)var11[1] & 255L) << 48
                        | ((long)var11[2] & 255L) << 40
                        | ((long)var11[3] & 255L) << 32
                        | ((long)var11[4] & 255L) << 24
                        | ((long)var11[5] & 255L) << 16
                        | ((long)var11[6] & 255L) << 8
                        | (long)var11[7] & 255L;
                     var10001 = -1;
                     e = var40;
                     Cipher var2;
                     var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var21 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var3 = 1; var3 < 8; var3++) {
                        var10003[var3] = (byte)((int)(var21 << var3 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var4 = 9172115043981651930L;
                     byte[] var6 = var2.doFinal(
                        new byte[]{
                           (byte)((int)(var4 >>> 56)),
                           (byte)((int)(var4 >>> 48)),
                           (byte)((int)(var4 >>> 40)),
                           (byte)((int)(var4 >>> 32)),
                           (byte)((int)(var4 >>> 24)),
                           (byte)((int)(var4 >>> 16)),
                           (byte)((int)(var4 >>> 8)),
                           (byte)((int)var4)
                        }
                     );
                     long var42 = ((long)var6[0] & 255L) << 56
                        | ((long)var6[1] & 255L) << 48
                        | ((long)var6[2] & 255L) << 40
                        | ((long)var6[3] & 255L) << 32
                        | ((long)var6[4] & 255L) << 24
                        | ((long)var6[5] & 255L) << 16
                        | ((long)var6[6] & 255L) << 8
                        | (long)var6[7] & 255L;
                     var10001 = -1;
                     long var0 = var42;
                     String var29 = b<"E">(a<"o">(1938, 5382420167539943016L ^ var21), 7644926686753263378L, var21);
                     boolean var45 = true;
                     URL_PATTERN = b<"E">(var29, 2, 7639167224073213399L, var21);
                     GSON = b<"î">(
                        b<"î">(new GsonBuilder(), UUID.class, new WebUtils$UUIDSerializer(), 7644969142100556061L, var21), 7645296071755482668L, var21
                     );
                     USER_AGENT = a<"o">(30339, 2669679373899405171L ^ var21)
                        + b<"E">(7639851069629134182L, var21)
                        + "/"
                        + b<"î">(b<"E">(7640334615906873262L, var21), 7639725879995657243L, var21);
                     HTTP_CLIENT = b<"î">(
                        b<"î">(
                           b<"î">(b<"E">(7640072620092115110L, var21), b<"E">(var0, 7639085775812639473L, var21), 7638952344433945053L, var21),
                           b<"c">(7645385247331702024L, var21),
                           7638327280104681660L,
                           var21
                        ),
                        7639554291929008146L,
                        var21
                     );
                     return;
                  }

                  var15 = var16.charAt(var24);
                  break;
               default:
                  var19[var17++] = var36;
                  if ((var24 += var15) < var18) {
                     var15 = var16.charAt(var24);
                     continue label49;
                  }

                  var16 = "¸.QIs\u001aØ Öð¾Ð*£Ãæpb\u001a\u008eV\f%5x/0èïFªÜÈ*àj¬\u0003\u008f\u0005\u0083\u0010Üä\n¶PSðÿt\u0001\u0002¶(>=u\u0000ÉÂ§éÑ`1¢\u0087!n\t\u009d:¾þgwÃ\f/\u0006\u0006:Rã¹E»È5\u0091W\u001a®íîå`vz\t8÷ºnáÀX\u0090|dIBu÷\u0014\u008e7o0Q\u0012`|yü:\u009b§]¯tÃºr\u001a\t´ut\u0091L\u001cá÷O\u0084Èü(i½ <ÇÏwëJ³å/ú!¨F\u00ad(\u0014òrÓ\u008b\u008f!DÌ%n\tJÜb\u00ad#'B=L:7Fë÷µûý)*\u009e\u0085ï\u0019ü\bB2\u001d³3¼4\u0006\u0082\u0084ã.w\u0093G<Ý\u009eù#hý\u0010Z£\u009aùRÇ¦³ùÎÄæ³Ã\u0097)i\"\u00adºU\u0013þA\u0005\u008cßP7 %_&e;{\u0081§XfæÅqë1X8â¦V\u0000\u0089\u0084y7æÇ±ÝO\u0007";
                  var18 = "¸.QIs\u001aØ Öð¾Ð*£Ãæpb\u001a\u008eV\f%5x/0èïFªÜÈ*àj¬\u0003\u008f\u0005\u0083\u0010Üä\n¶PSðÿt\u0001\u0002¶(>=u\u0000ÉÂ§éÑ`1¢\u0087!n\t\u009d:¾þgwÃ\f/\u0006\u0006:Rã¹E»È5\u0091W\u001a®íîå`vz\t8÷ºnáÀX\u0090|dIBu÷\u0014\u008e7o0Q\u0012`|yü:\u009b§]¯tÃºr\u001a\t´ut\u0091L\u001cá÷O\u0084Èü(i½ <ÇÏwëJ³å/ú!¨F\u00ad(\u0014òrÓ\u008b\u008f!DÌ%n\tJÜb\u00ad#'B=L:7Fë÷µûý)*\u009e\u0085ï\u0019ü\bB2\u001d³3¼4\u0006\u0082\u0084ã.w\u0093G<Ý\u009eù#hý\u0010Z£\u009aùRÇ¦³ùÎÄæ³Ã\u0097)i\"\u00adºU\u0013þA\u0005\u008cßP7 %_&e;{\u0081§XfæÅqë1X8â¦V\u0000\u0089\u0084y7æÇ±ÝO\u0007"
                     .length();
                  var15 = 'X';
                  var24 = -1;
            }

            var25 = var16.substring(++var24, var24 + var15);
            var10001 = 0;
         }
      }
   }

   public static <T> HttpResponse<T> sendCheckedGetRequest(URI var0, BodyHandler<T> var1) {
      return LocalHttp.get(var0, var1);
   }

   public static <T> HttpResponse<T> sendRequest(HttpRequest var0, BodyHandler<T> var1) {
      return LocalHttp.read(var0, var1);
   }

   public static Builder newRequestBuilder(URI var0) {
      long var1 = a ^ 51256431647646L;
      return b<"î">(
         b<"E">(var0, -7226443586366274521L, var1),
         b<"E">(a<"o">(23354, 7256044109532679037L ^ var1), -7227440013391415897L, var1),
         b<"c">(-7227728571481191825L, var1),
         -7229222495922208005L,
         var1
      );
   }

   public static <T> HttpResponse<T> sendPostRequest(URI var0, BodyPublisher var1, BodyHandler<T> var2) {
      return LocalHttp.post(var0, var1, var2);
   }

   public static <T> HttpResponse<T> sendGetRequest(URI var0, BodyHandler<T> var1) {
      return LocalHttp.get(var0, var1);
   }

   public static BodyHandler<JsonElement> ofJson() {
      long var0 = a ^ 23660953306464L;
      return b<"E">(JsonElement.class, -8840795047191758063L, var0);
   }

   public static Builder newFormPostRequest(URI var0, WebUtils$FormBuilder var1) {
      long var2 = a ^ 137136896921151L;
      return b<"î">(
         b<"î">(
            b<"E">(var0, -3597867223459197087L, var2),
            b<"E">(b<"î">(var1, -3599460198255813877L, var2), -3596270198628328113L, var2),
            -3596931554754883191L,
            var2
         ),
         b<"E">(a<"o">(27543, 4690180252564663923L ^ var2), -3599213666237502713L, var2),
         b<"E">(a<"o">(13079, 5856758227350943479L ^ var2), -3597342844618252282L, var2),
         -3598949675468908710L,
         var2
      );
   }

   public static Builder newJsonPostRequest(URI var0, JsonElement var1) {
      long var2 = a ^ 81728295250975L;
      return b<"E">(var0, b<"î">(b<"c">(-6037294256728173703L, var2), var1, -6038657779137813510L, var2), -6040326816264094477L, var2);
   }

   public static <T> BodyHandler<T> ofJson(Class<T> var0) {
      return var1 -> {
         long var2 = a ^ 84746227465838L;
         return b<"E">(b<"E">(b<"c">(-4736754780526205578L, var2), -4737586103526879849L, var2), (Function<String, >)var1x -> {
            long var2x = a ^ 138792133401589L;
            return b<"î">(b<"c">(2007774974281557139L, var2x), var1x, var0, 2007313422896474532L, var2x);
         }, -4736572828095777196L, var2);
      };
   }

   private static class_151 a(class_151 var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 3067;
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
            throw new RuntimeException("org/rusherhack/client/api/utils/WebUtils", var10);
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
         c[var5] = a(((Cipher)var4[0]).doFinal(var9));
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
         throw new RuntimeException("org/rusherhack/client/api/utils/WebUtils" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (g[var4] != null) {
         return var4;
      } else {
         Object var5 = f[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 46;
               case 1 -> 11;
               case 2 -> 28;
               case 3 -> 12;
               case 4 -> 3;
               case 5 -> 55;
               case 6 -> 32;
               case 7 -> 61;
               case 8 -> 24;
               case 9 -> 29;
               case 10 -> 0;
               case 11 -> 41;
               case 12 -> 35;
               case 13 -> 63;
               case 14 -> 25;
               case 15 -> 49;
               case 16 -> 45;
               case 17 -> 48;
               case 18 -> 33;
               case 19 -> 58;
               case 20 -> 56;
               case 21 -> 31;
               case 22 -> 62;
               case 23 -> 21;
               case 24 -> 13;
               case 25 -> 20;
               case 26 -> 44;
               case 27 -> 10;
               case 28 -> 57;
               case 29 -> 14;
               case 30 -> 27;
               case 31 -> 16;
               case 32 -> 38;
               case 33 -> 18;
               case 34 -> 37;
               case 35 -> 6;
               case 36 -> 5;
               case 37 -> 15;
               case 38 -> 22;
               case 39 -> 26;
               case 40 -> 60;
               case 41 -> 1;
               case 42 -> 47;
               case 43 -> 52;
               case 44 -> 50;
               case 45 -> 19;
               case 46 -> 30;
               case 47 -> 54;
               case 48 -> 39;
               case 49 -> 4;
               case 50 -> 23;
               case 51 -> 51;
               case 52 -> 2;
               case 53 -> 7;
               case 54 -> 17;
               case 55 -> 9;
               case 56 -> 43;
               case 57 -> 34;
               case 58 -> 36;
               case 59 -> 59;
               case 60 -> 42;
               case 61 -> 8;
               case 62 -> 40;
               default -> 53;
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

            g[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      f[0] = "\u0019G\u0001!o\u0010\u0016RY(5\n\u0003\b?45\u000e0J\u001e%/\nWd\u0002)-\u001a\u0016T";
      f[1] = "aE*QoRnPrX5H{\n\u0014D5LHH5U/H/v9T(NnG(";
      f[2] = "v9\u0003pd\u001bv9\u0014,h\u0014lr\u00142h\u0001k\u0003Fk<";
      f[3] = "|\u0007!\u001e\b\\|\u00076B\u0004SfL6\\\u0004Fa=c\u0004]\f";
      f[4] = "yY\"\u001b(AzU1TB@aY \u0013i[";
      f[5] = long.class;
      g[5] = "java/lang/Long";
      f[6] = "SX\u0018D\u000b\u0013MP\u0002\u000bW\u0003^\\\u0016\u000bu\u0007MM\u000bWK";
      f[7] = "\u0010\u00032|F?\u001b\f#3;'\b\u000b*z";
      f[8] = int.class;
      g[8] = "java/lang/Integer";
      f[9] = "z$\u001a%%if>\u0018y?}v=Sh;up8\t%6l|x/~$tp$5j4wT\u00064";
      f[10] = "p\u0001PJ'\u001b\u007f\u0014\bC}\u0001jNn_}\u0005Y\fONg\u0001";
      f[11] = "m@\u0012V\u0015,aH\u0013\u001d\\$}@\u0011V50aA=\r\u001b/jJ\r";
      f[12] = "K E\n,\fG(DAe\u0004[ F\n\f\u0010G!";
      f[13] = "NlfUV\fEcw\u001a\n\u0005BauW\fNpt`Q";
      f[14] = "~%\u001d<\t-u*\fsh#~!\b)";
      f[15] = "\fIi\u001e8\u000f\u0010SkB\"\u001b\u0000P S%\b\u0006\u0015m_'\u0017\u0002Uj\u001e/\u0002\u0000^~D#\u0015\rH s%\u0017\u000eZ`T\u000f\u0002\u0000^~D#\u0015\r";
      f[16] = ".!<z652;>&,!\"8u7()$=/z%0(}. -,2}\f1&\u00155:7'";
      f[17] = "Isy,)UFf!%sOS<G9sKqw~8bHW6M8nWGw}";
      f[18] = "v4Br`cy!\u001a{:yl{|g:}N0Ef+~h";
      f[19] = "+V/>\n\\$Cw7PF1\u0019\u0011+PB\u0013R(*AA5\u0013\u001b0@K\u0011B;3MA)R+";
      f[20] = "\u000b:B; M\u0004/\u001a\u000f\\j";
      f[21] = "VY\u0015@>\nYLMId\u0010L\u0016+Ud\u0014n]\u0010Q\u007f\nO]Gc\u007f\u0000Ep\u0002Ot\bYJ";
      f[22] = "\u0012QFBz\u0002\u001dD\u001eK \u0018\b\u001exW \u001c*UCS;\u0002\u000bU";
      f[23] = "\u0015N.<\u001e\n\u001a[v5D\u0010\u000f\u0001\u0010)D\u0014-J+-_\n\fJ|\u001f_\u0000\u0006|-?C\u0007\rF:8B\u0017";
      f[24] = "#=\u007f\tZ(,('\u0000\u000029rA\u001c\u00006\u001b9z\u0018\u001b(:9-*\u001b\"0\u000f|\n\u0007%;5k\r\u0006";
      f[25] = "\u0000w1J\u0000\n\u001e\u007f+\u0005H\n\u0004u3BA\u0011DP2EM\u000b\u0003y)";
      f[26] = "P\u0007c]XPS\t;_\u001e_H\u0015pHX}R\u0007gO\u0013J";
      f[27] = "cl^,6t`b\u0006.p{{~M96I}lF)yhmN@,jily[";
      f[28] = "_\"~@TRS*\u007f\u000b\u001dZO\"}@yNS#V\u0002VPY#g";
      f[29] = "N1\u001e<6'E>\u000fs['E#\u001b";
      f[30] = "\u000b]&aE6\u0017G$=_\"\u0007Do,X1\u0001\u00014;^/\u0017\u0001\f.C+1[(#D";
      f[31] = "z- [cku8xR9q`b\u001eN9uB)'O(vdh\u0014U)|@94V$vx)$I";
      f[32] = "z\u000bU49Of\u0011Wh#[v\u0012\u001cy'Sp\u0017F4*J|WGn\"VfWe\u007f)oa\u0010^io|z\u000b_X>Sy\u001dWh";
      f[33] = "\u001bM~\u0005\u0017K\u0007W|Y\r_\u0017T7H\tW\u0011Qm\u0005\u0004N\u001d\u0011l_\fR\u0007\u0011P_\u0000S!KpG\u0016";
      f[34] = "\u001f\u0015|\u0000\f&\u001f\u0015k\\\u0000)\u0005^kB\u0000<\u0002/9\u001bP";
      f[35] = "\u0014i>\nh~\u0011k\"_V\u0001\"S\nb\u001d\u0005?B\u0014iV~N})U'0\u001e0i";
      f[36] = "\u0003\u0012\r\u0017\u000f\u0019W\u0014\u0004\u0012e\u001b\u0005\u0005\u0005M\u0003\u0011l\u0012\rE\u0004N\u0014\u001fG\u0017\u001c~\f\u001cM]\\F\u0012@\u0001Ne\u0011\u001c\u0014\u001c\u001c\u001d\u001cVF\u0004,";
      f[37] = "-B\bEr+8_VU\u000e\f\u0000el>b={\\KTu+,F0Trl<BOAo2,>";
      f[38] = "M{.8\u0016\u000e\r/-C\u001f\u0016\u0012up<+\u001c\u001apm.\u001a\r\r\u0011l'\b\u0003F,ly\u0015qM{.8\u0016\u000e\r/-C";
      f[39] = "8E,d[[v\u0015a$;Qj\u00132\u001fPQd\u00182$QSw\u0007^q\u0003Md\u001e?.IK`u0t\u000bO9\u00071a\u0007J\u0007";
      f[40] = "tWg\u0002\\(wDs]b. }cY\u0005/\"]\u000e\t\u00061/]|\u000b^3'&4C\u000bypG7P\u001f&N";
      f[41] = "Ni\u0010\u007f4_\u000e=\u0013\u00048G\u0013eDo/|\u0014fDc.\\u9Xmc\u001e\u0014:Ky< Ni\u0010\u007f4_\u000e=\u0013\u0004";
      f[42] = "?\u0007z\"=OaP&(CId\td;'O\u0003Q}9(\u001bjVy*\u007f\">\u0011\"7-\u0019>\r{<C\u001eh\nd$.@?VnZ";
      f[43] = "3MNK\r~6OR\u001e3:4MN;^=\u0003F[\t^:%+O\u0015\fx0GH\t]yYE\u001a\u0013P*8\u001aP\u0015TA7@\u0012\u0011\r36U\u001e\u00143";
      f[44] = "4\u0017A\u007fI7n\u001e@'.<><]dO=?g\u001c\u007fM0i\u000e\u001b{^gP\u000bH\"L :\u001c^uV[";
      f[45] = "\u0000\u0013\u001an_\u0007\u0005\u0011\u0006;aw120QQW\fI\u000bk\u001cXP\u0013";
      f[46] = "\u000b$Y]}G\n&JB\u0011\u001a\r pMp\u0018\f2@0|\u001d_fS\\{\u0001\u000eg:ZmD\u001b#EOp\u001a\u000b_";
      f[47] = "sK^3&qvIBf\u0018'\u0019KK3i6t\u0016Sw%N\u007fT\r}`#\"LI1\u0018";
      f[48] = "Ho<xs,Mm -MtLK+ +\u0013A6;~+-\u001a3m M}\u001an3,,\"Ph7G";
      f[49] = "M\u0018\u000f\u0005e\u0016\rL\f~h\u0014\u0017\u0016Z~=Y\u0004\tV\u000fs\tII6";
      f[50] = "9\u0007'?3\u000e>U=`U\u0000d\u0001/TiS9YW>4\bh]>90\u001b?d";
      f[51] = "\u0004&`GO\u001f\u0001$|\u0012q}5\rV/8o#\u0006PxLA\r+5\u0011KE\u001e|";
      f[52] = "[1io>k\u0016>55C?\u00119j\u001186\r^22 :R7563mk=08z7Uf5n$QZ\"6m38\u001bc2\"C";
      f[53] = "\u00102 ^E\u000e\u0005/~N9\u001b\u0007/|I9\u001a\u0001-uI\u0002\u001b\u0003>j%";
      f[54] = "3`Ad^T6b]1`\r4yw6\u0019\u00164}Q\u0011\u001d\n=j@!`\u000689\u00142\f\u0001$h\u0015[\n\u0017a}Q$\u001f\n?m-";
      f[55] = ")\u001d\u0010\b\u0002<}\u001b\u0019\rh<()\u001cI\t=)r\u0001Z\u0016;$\u001eYCPgF\u001d\u0010Z\tk>\u0010Z\b\u0011[";
      f[56] = "HA\u0003Ta\t\u0005N_\u000e\u001cO\u001fl\u001e\u000fz3\u001a_\f\u0010wH\u0000BT\u0003\u001c\u000e\u0019M\u000eQu\t\u001d^Yh";
      f[57] = "l?PH\u000eqa.]Voҹ\nb\fM\u0004'ce\b^S\u001e";
      f[58] = "PB\tf\u001fx\u000b^\u000e%ml\u0004O\u000e{\u0001^P\rP#V\tSP\u001e \u000blT\u0002\u0004\u007fm";
      f[59] = "*q}T.I)tcZ\u0017q\u0014\u0005N[\u0017M!5y\t{\u00158s%";
      f[60] = "o\u001cqPjSn\t}UTZ}\u001e=H/jf\u001b,5i\\?\u001a/\u000ei@f\u0011A";
      f[61] = "_%6\u001fC9\u0000u I!=\f2\u0001H[)\u0000)9%\u001c3\u0002%fL\u001b7\u0011r_";
      f[62] = "\bhF:^YF8\u000bz>NZ'~<_L[5NA\u0005B\u000e#S>E\u0016\rX";
      f[63] = "uOy\u0005F\u001a.[*\u0003<V\u0016\frYWC\u007f\u000bvJ\u0000z+PpQ\u0005\u0013,Tc\u0006<";
      f[64] = "\u001fDme\\/\u001aFq0bv\u0018]C!\u0005v-Ez&8}\f_l!\u001e\u0010\u0018C>c\u000b|\u001f_obb-\u0014Ajc\u000b*\u0010R=Z\blMY}%\u001dq\u0013I\u0001";
      f[65] = "\u000e-\u00027ljZ=\u0006k\u0014k\u0016-Za\u0014<\n/U4};\u000e<\u0002\r";
      f[66] = "N^h}S[N\u0000u\u000f%!o\u007fXKc\u001dQCc?^\u001d\u000f^";
      f[67] = "jV\b0G73\u000fLg>` \u000b\u001f S\u000bj\t\u0010`C1'\u0006L:>";
      f[68] = "=1Bb{Ldh\u00065\u0002\n`n]u~\u001dw]Mvo9ahDro\n\r0\u00025m\u0019qzPhop<}\u00050r\u0019}<\u0001\u007f\u0002@=\u007fPw>\u0019d;\u0007\u000e";
      f[69] = "6[\u0019\u0018^\u0016e^\u0006\u0015#X_\u0002\u001d\u0019HM6\u0005\u0019\n\u001ftb^\u001f\u0011\u001a\u001deZ\fF#";
      f[70] = "\u0018\u0013\u0002uE2\r\u000e\\e9-\u001f\u0006VcCMO\u000eYe\u0000$H\nJ29p\u0013\fQ7Pw\u0017\u001f\u0006\u000eS1J\u0014FqF,\u0014\u0004:";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4]);
            f[var4] = var5;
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = g[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               f[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     f[var4] = var13;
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
               var12 = b(995945235916390L, 0L);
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = g[var4];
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
               f[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(995945235916390L, 0L);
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
                     f[var4] = var19;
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
               var23 = b(995945235916390L, 0L);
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
         if (var8 != 'u' && var8 != 'X' && var8 != 'c' && var8 != 211) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 238) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'E') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'u') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'X') {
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
         throw new RuntimeException("org/rusherhack/client/api/utils/WebUtils" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
