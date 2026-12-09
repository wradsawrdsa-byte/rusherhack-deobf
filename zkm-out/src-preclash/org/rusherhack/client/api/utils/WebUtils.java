package org.rusherhack.client.api.utils;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpClient.Redirect;
import java.net.http.HttpRequest.BodyPublisher;
import java.net.http.HttpRequest.BodyPublishers;
import java.net.http.HttpRequest.Builder;
import java.net.http.HttpResponse.BodyHandler;
import java.time.Duration;
import java.util.UUID;
import java.util.regex.Pattern;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.SharedConstants;
import net.minecraft.WorldVersion;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.core.command.exceptions.CommandException;
import org.rusherhack.core.utils.MathUtils;
import org.rusherhack.local.LocalHttp;

public final class WebUtils {
   public static final String USER_AGENT;
   public static final Gson GSON;
   public static final HttpClient HTTP_CLIENT;
   public static final String LEGIT_USER_AGENT;
   public static final Pattern URL_PATTERN;
   private static final long keyCodec = 49691686076451L;
   private static final long e;

   public static Builder newJsonPostRequest(URI var0, String var1) {
      String var9 = var1;
      URI var10 = var0;
      newRequestBuilder(var10);
      Builder.POST(BodyPublishers.ofString(var9));
      String var10002 = CommandException.$("y}Tf_|N?nkJw");
      String var8 = MathUtils.$("GlVpO\u007fGhOsH3LoIr\u001d<EtGnUyR!Sh@1\u001e");
      return Builder.header(var10002, var8);
   }

   static {
      long var21 = keyCodec ^ 77884752226858L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var21 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)(var21 << var8 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var9 = 778746451593032021L;
      int var11 = (int)var7.doFinal(new byte[]{(byte)(var9 >>> 56), (byte)(var9 >>> 48), (byte)(var9 >>> 40), (byte)(var9 >>> 32), (byte)(var9 >>> 24), (byte)(var9 >>> 16), (byte)(var9 >>> 8), (byte)var9});
      long var32 = (((Object[])var11)[0] & 255L) << 56 | (((Object[])var11)[1] & 255L) << 48 | (((Object[])var11)[2] & 255L) << 40 | (((Object[])var11)[3] & 255L) << 32 | (((Object[])var11)[4] & 255L) << 24 | (((Object[])var11)[5] & 255L) << 16 | (((Object[])var11)[6] & 255L) << 8 | ((Object[])var11)[7] & 255L;
      int var10001 = -1;
      e = var32;
      Cipher var2;
      var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var21 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var21 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = 9172115043981651930L;
      int var6 = (int)var2.doFinal(new byte[]{(byte)(var4 >>> 56), (byte)(var4 >>> 48), (byte)(var4 >>> 40), (byte)(var4 >>> 32), (byte)(var4 >>> 24), (byte)(var4 >>> 16), (byte)(var4 >>> 8), (byte)var4});
      long var34 = (((Object[])var6)[0] & 255L) << 56 | (((Object[])var6)[1] & 255L) << 48 | (((Object[])var6)[2] & 255L) << 40 | (((Object[])var6)[3] & 255L) << 32 | (((Object[])var6)[4] & 255L) << 24 | (((Object[])var6)[5] & 255L) << 16 | (((Object[])var6)[6] & 255L) << 8 | ((Object[])var6)[7] & 255L;
      var10001 = -1;
      long var0 = var34;
      String var30 = CommandException.$("\u0012:\u0005(as\u0017h\n?\u0003OA \u0016o\u0000N\u0015N\u0015;\u0005:\u0005(\u0012-\u0000I\n?\u0003OA#\u0016!GN\u0014;A!GI\n?\u0003OA#\u0016!Gn\u0012-\u0000I\u0017NMMgi\u000b>GN\u0014I[?@OA \u0016o\u0005;\u0013:\u0005(\u0000I\n?\u0003OA#\u0016'G;\u0005<\u0010-\u0012-\u0007I\u001b0\u009d20OF6\u0013;");
      boolean var36 = true;
      int var27 = 2;
      URL_PATTERN = Pattern.compile(var30, var27);
      new GsonBuilder();
      WebUtils$UUIDSerializer var28 = new WebUtils$UUIDSerializer();
      GsonBuilder.registerTypeAdapter(UUID.class, var28);
      GSON = GsonBuilder.create();
      RusherHackAPI.getVersion();
      USER_AGENT = "RusherHack-Client/" + SharedConstants.getCurrentVersion() + "/" + WorldVersion.name();
      HttpClient.newBuilder();
      java.net.http.HttpClient.Builder.connectTimeout(Duration.ofSeconds(var0));
      java.net.http.HttpClient.Builder.followRedirects(Redirect.NORMAL);
      HTTP_CLIENT = java.net.http.HttpClient.Builder.build();
   }

   public static <T> HttpResponse<T> sendCheckedGetRequest(URI var0, BodyHandler<T> var1) {
      return LocalHttp.get(var0, var1);
   }

   public static <T> HttpResponse<T> sendRequest(HttpRequest var0, BodyHandler<T> var1) {
      return LocalHttp.read(var0, var1);
   }

   public static Builder newRequestBuilder(URI var0) {
      HttpRequest.newBuilder(var0);
      String var10001 = MathUtils.$("IUyT1g{CrR");
      String var7 = USER_AGENT;
      return Builder.header(var10001, var7);
   }

   public static <T> HttpResponse<T> sendPostRequest(URI var0, BodyPublisher var1, BodyHandler<T> var2) {
      return LocalHttp.post(var0, var1, var2);
   }

   public static <T> HttpResponse<T> sendGetRequest(URI var0, BodyHandler<T> var1) {
      return LocalHttp.get(var0, var1);
   }

   public static BodyHandler<JsonElement> ofJson() {
      return ofJson(JsonElement.class);
   }

   public static Builder newFormPostRequest(URI var0, WebUtils$FormBuilder var1) {
      URI var9 = var0;
      newRequestBuilder(var9);
      Builder.POST(BodyPublishers.ofString(WebUtils$FormBuilder.build()));
      String var10003 = CommandException.$("y}Tf_|N?nkJw");
      String var8 = MathUtils.$("}VlJuE}RuIr\td\u000bkQk\u000bzInK1SnJyH\u007fIxCx\u001d<EtGnUyR!Sh@1\u001e");
      return Builder.header(var10003, var8);
   }

   public static Builder newJsonPostRequest(URI var0, JsonElement var1) {
      JsonElement var9 = var1;
      Gson var10001 = GSON;
      String var8 = Gson.toJson(var9);
      return newJsonPostRequest((URI)var10001, var8);
   }

   public static <T> BodyHandler<T> ofJson(Class<T> var0) {
      return var1 -> lambda$ofJson$1(var0, var1);
   }

   private static String keyCodec(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = 255 & var0[var4]) < 192) {
            var3[var1++] = (char)var5;
         } else if (var5 < 224) {
            int var6 = (char)((char)(var5 & 31) << 6);
            var5 = var0[++var4];
            var6 = (char)(var6 | (char)(var5 & 63));
            var3[var1++] = (char)var6;
         } else if (var4 < var2 - 2) {
            int var12 = (char)((char)(var5 & 15) << '\f');
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63) << 6);
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63));
            var3[var1++] = (char)var12;
         }
      }

      return new String(var3, 0, var1);
   }
}
