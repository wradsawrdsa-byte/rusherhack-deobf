package org.rusherhack.client.api.utils;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import net.minecraft.IdentifierException;
import org.rusherhack.client.api.ui.window.WindowViewHandlerBase;
import org.rusherhack.client.api.utils.objects.Scrollbar;

public final class WebUtils$UUIDSerializer extends TypeAdapter<UUID> {
   private static final Map d = new HashMap(13);

   public void write(JsonWriter var1, UUID var2) {
      UUID var3 = var2;
      JsonWriter.value(fromUUID(var3));
   }

   public UUID read(JsonReader var1) {
      return fromString(JsonReader.nextString());
   }

   public static UUID fromString(String var0) {
      String var3 = ItemUtils.member_04AF();
      if (var3 != null || var0 != null) {
         String var10001 = "";
         if (var3 == null) {
            if (String.equals("")) {
               return null;
            }

            var10001 = var0;
            Scrollbar.$("f`9GvAg\u0014\u0012K5\b3\u0015f`9GzAg\u0014\u0012K5\b3\u0015f`9G\u007f\u000e3\u0015");
         }

         String var8 = WindowViewHandlerBase.$("=X4M+D=Z4M-D=\\");
         return UUID.fromString(String.replaceFirst(var10001, var8));
      } else {
         return null;
      }
   }

   public static String fromUUID(UUID var0) {
      String var3 = ItemUtils.member_04AF();
      if (var0 == null) {
         return "";
      }

      UUID.toString();
      String var10002 = Scrollbar.$("\u0011");
      String var8 = "";
      return String.replace(var10002, var8);
   }

   private static IdentifierException keyCodec(IdentifierException var0) {
      return var0;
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
