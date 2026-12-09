package org.rusherhack.client.impl;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.config.JsonConfiguration;
import org.rusherhack.core.logging.ILog;
import org.rusherhack.core.serialize.ISerializable;
import org.rusherhack.core.serialize.JsonSerializable;

public abstract class JsonConfigurationImpl extends JsonConfiguration implements JsonSerializable {
   private final List EventCancellableImpl5;
   private static final Map m = new HashMap(13);

   public JsonElement C_0407() {
      boolean var10000 = ConfigManagerImpl.Module_BE0AEA();
      JsonArray var4 = new JsonArray();
      boolean var3 = var10000;
      Iterator var5 = List.iterator();

      while (Iterator.hasNext()) {
         JsonSerializable var14;
         if (!var3 && (var14 = (JsonSerializable)Iterator.next()) != null) {
            try {
               JsonArray.add((JsonElement & JsonElement)ISerializable.serialize());
            } catch (Exception var13) {
               String var10001 = "Failed to serialize list item: " + var14;
               int var10004 = 3 & 5;
               Object[] var10002 = new Object[3 & 5];
               int var15 = 1;
               var15 = 3 >> 2;
               boolean var10006 = true;
               var10002[var15] = var13;
               Object[] var12 = var10002;
               ILog.error(var10001, var12);
               if (var3) {
                  break;
               }
            }
         }
      }

      return var4;
   }

   public List ɖ() {
      return this.EventCancellableImpl5;
   }

   public JsonConfigurationImpl(String var1) {
      String var2 = var1;
      JsonConfigurationImpl var3 = this;
      this(RusherHackAPI.getConfigPath().resolve(var2 + ".json").toFile());
      var3.EventCancellableImpl5 = new ArrayList();
   }

   public JsonConfigurationImpl(File var1) {
      File var2 = var1;
      JsonConfigurationImpl var3 = this;
      this(var2);
      var3.EventCancellableImpl5 = new ArrayList();
   }

   public void ý(JsonSerializable var1) {
      JsonSerializable var2 = var1;
      List.add(var2);
   }

   public JsonConfigurationImpl(String var1, String var2) {
      String var3 = var2;
      JsonConfigurationImpl var4 = this;
      this(var1 + "/" + var3, RusherHackAPI.getConfigPath().resolve(var1).resolve(var3 + ".json").toFile());
      var4.EventCancellableImpl5 = new ArrayList();
   }

   public boolean C_026D(JsonElement var1) {
      ConfigManagerImpl.Ë();
      List.clear();
      JsonArray var10003 = JsonElement.getAsJsonArray();
      Iterator var13 = JsonArray.iterator();
      JsonArray var4 = var10003;

      Iterator var10004;
      while (true) {
         if (!Iterator.hasNext()) {
            var10004 = true;
            boolean var19 = true;
            break;
         }

         var10004 = var13;
         JsonElement var5 = (JsonElement)Iterator.next();

         try {
            List.add(Module_653C6C(var5));
            if (var4 == false) {
               break;
            }
         } catch (Exception var12) {
            String var10001 = "Failed to deserialize list item: " + var5;
            int var16 = 3 & 5;
            Object[] var10002 = new Object[3 & 5];
            boolean var17 = true;
            int var18 = 3 & 4;
            boolean var10006 = true;
            var10002[var18] = var12;
            Object[] var11 = var10002;
            ILog.error(var10001, var11);
            int var14 = 3 >> 2;
            boolean var15 = true;
            return (var14 != 0);
         }
      }

      return (boolean)var10004;
   }

   public abstract JsonSerializable Module_653C6C(JsonElement var1);

   public JsonConfigurationImpl(String var1, File var2) {
      File var3 = var2;
      JsonConfigurationImpl var4 = this;
      this(var1, var3);
      var4.EventCancellableImpl5 = new ArrayList();
   }

   @Override
   public Object serialize() {
      return C_0407();
   }

   @Override
   public boolean deserialize(Object var1) {
      Object var2 = var1;
      return C_026D((JsonElement & JsonElement)var2);
   }

   static {
      int[] var10000 = new int[2];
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
