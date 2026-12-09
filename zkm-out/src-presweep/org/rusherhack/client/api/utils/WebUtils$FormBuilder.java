package org.rusherhack.client.api.utils;

import java.net.URLEncoder;
import java.net.http.HttpRequest.BodyPublisher;
import java.net.http.HttpRequest.BodyPublishers;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import java.util.Map.Entry;
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.command.arg.ItemReference;
import org.rusherhack.client.api.utils.objects.PlayerMessage;

public final class WebUtils$FormBuilder {
   private final LinkedHashMap<String, String> reloadCommand = new LinkedHashMap<>();

   public WebUtils$FormBuilder add(String var1, String var2) {
      String var3 = var2;
      WebUtils$FormBuilder var4 = this;
      LinkedHashMap var10001 = var4.reloadCommand;
      LinkedHashMap.put(var1, var3);
      return var10001;
   }

   public static WebUtils$FormBuilder create() {
      return new WebUtils$FormBuilder();
   }

   public BodyPublisher buildPublisher() {
      return BodyPublishers.ofString(build());
   }

   private WebUtils$FormBuilder() {
   }

   public String build() {
      String var10000 = ItemUtils.ү();
      StringBuilder var13 = new StringBuilder();
      String var3 = var10000;
      LinkedHashMap.entrySet();
      Iterator var5 = Set.iterator();

      while (true) {
         if (!Iterator.hasNext()) {
            break;
         }

         Entry var6 = (Entry)Iterator.next();
         if (var3 != null) {
            break;
         }

         if (var3 == null) {
            if (!StringBuilder.isEmpty()) {
               StringBuilder.append(PlayerMessage.$("g"));
            }

            String var10007 = (String)Entry.getKey();
            Charset var11 = StandardCharsets.UTF_8;
            StringBuilder.append(URLEncoder.encode(var10007, var11));
            StringBuilder.append(ItemReference.$("K"));
            String var10010 = (String)Entry.getValue();
            Charset var12 = StandardCharsets.UTF_8;
            StringBuilder.append(URLEncoder.encode(var10010, var12));
         }
      }

      return StringBuilder.toString();
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }
}
