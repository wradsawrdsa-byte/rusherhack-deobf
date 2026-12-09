package org.rusherhack.client.impl;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import net.minecraft.class_1792;
import net.minecraft.class_2960;
import net.minecraft.class_5321;
import net.minecraft.class_7922;
import net.minecraft.class_7924;
import net.minecraft.class_6880.class_6883;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.core.command.argument.StringCapture;
import org.rusherhack.core.logging.ILog;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.core.utils.StringUtils;

public final class Rusherhack$123 extends JsonConfigurationImpl {
   private static final Map p = new HashMap(13);

   public void Ӡ(Rusherhack$73 var1) {
      Rusherhack$73 var2 = var1;
      JsonConfigurationImpl.ɖ();
      List.remove(var2);
      Int2ObjectMap.clear();
   }

   @Override
   public void ý(JsonSerializable var1) {
      JsonSerializable var2 = var1;
      Ӈ((Rusherhack$73)var2);
   }

   public void č() {
      JsonConfigurationImpl.ɖ();
      List.clear();
      Int2ObjectMap.clear();
   }

   @Override
   public JsonSerializable Module_653C6C(JsonElement var1) {
      JsonElement var2 = var1;
      return ListHudElement$ListItem$6(var2);
   }

   public Rusherhack$123(Module_C1821F var1, String var2) {
      String var3 = var2;
      Rusherhack$123 var4 = this;
      var4.C_0201 = var1;
      this(StringUtils.$("\u0005$\u0010>\u0010#\u00055\u0001#"), var3);
   }

   public Rusherhack$73 ListHudElement$ListItem$6(JsonElement var1) {
      RusherhackImpl33.RusherhackImpl10();
      JsonObject var20 = JsonElement.getAsJsonObject();
      JsonObject.get(StringCapture.$(")&=<;\u001b \u001c*##"));
      class_7922.method_10223(class_2960.method_12829(JsonElement.getAsString()));
      class_6883 var10006 = (class_6883)Optional.get();
      class_1792 var11 = (class_1792)class_6883.comp_349();
      JsonObject.get(StringUtils.$("7\r#\u0017%0>74\b=)0\u001c\u0001\u00168\u00074"));
      int var10 = JsonElement.getAsInt();
      JsonObject.get(StringCapture.$("<*, !+\u001b \u001c*##"));
      class_7922.method_10223(class_2960.method_12829(JsonElement.getAsString()));
      class_6883 var10013 = (class_6883)Optional.get();
      class_1792 var7 = (class_1792)class_6883.comp_349();
      JsonObject.get(StringUtils.$("\u00174\u0007>\n50>74\b=)0\u001c\u0001\u00168\u00074"));
      int var8 = JsonElement.getAsInt();
      JsonObject.get(StringCapture.$("; \r:6"));
      class_7922.method_10223(class_2960.method_12829(JsonElement.getAsString()));
      class_6883 var10020 = (class_6883)Optional.get();
      class_1792 var9 = (class_1792)class_6883.comp_349();
      int var10021 = 32767;
      boolean var10023 = true;
      class_6883 var4 = var10020;
      Object2IntOpenHashMap var6 = new Object2IntOpenHashMap();
      JsonElement var21;
      if (var4 != false || (var21 = JsonObject.get(StringUtils.$("%\u000b\u0013\u0011(!?\u00079\u0005?\u0010\""))) instanceof JsonArray) {
         Iterator var22 = JsonArray.iterator();

         while (Iterator.hasNext()) {
            JsonElement var5;
            JsonElement var10024 = var5 = (JsonElement)Iterator.next();
            if (var4 == false) {
               if (!(var10024 instanceof JsonObject)) {
                  continue;
               }

               var10024 = var5;
            }

            JsonObject var23 = (JsonObject)var10024;

            try {
               JsonObject.get(StringCapture.$("&+"));
               class_2960 var24 = class_2960.method_12829(JsonElement.getAsString());
               JsonObject.get(StringUtils.$("=\u0001'\u0001="));
               int var12 = JsonElement.getAsInt();
               class_2960 var17 = var24;
               Object2IntOpenHashMap.put(class_5321.method_29179(class_7924.field_41265, var17), var12);
            } catch (Exception var19) {
               Module.getLogger();
               String var10002 = StringCapture.$("\t.&#*+o; o+*, +*o*!,'.!;\"*!;");
               int var10005 = 5 >> 2;
               Object[] var10003 = new Object[5 >> 2];
               int var25 = 1;
               var25 = 3 & 4;
               boolean var10007 = true;
               var10003[var25] = var19;
               Object[] var18 = var10003;
               ILog.error(var10002, var18);
               if (var4 != false) {
                  break;
               }
            }
         }
      }

      boolean var10033 = true;
      return new Rusherhack$73(var11, var10, var7, var8, var9, var6, 32767);
   }

   public void Ӈ(Rusherhack$73 var1) {
      Rusherhack$73 var2 = var1;
      Rusherhack$123 var3 = this;
      var3.ý(var2);
      Int2ObjectMap.clear();
   }

   private static Exception b(Exception var0) {
      return var0;
   }

   private static String d(byte[] var0) {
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
