package org.rusherhack.client.impl;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_151;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import org.rusherhack.client.api.setting.BlockListSetting;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.setting.ListSetting;
import org.rusherhack.core.utils.StringUtils;
import org.rusherhack.core.utils.Version;

public final class BlockListSetting$4 extends BlockListSetting {
   private final HashMap<class_2248, Integer> Ѝ;
   private static final Map p = new HashMap(13);

   public int oeaCommand(class_2248 var1) {
      class_2248 var2 = var1;
      BlockListSetting$4 var3 = this;
      Integer var10002 = HashMap.getOrDefault(var3.Module_E42AA4, Ͱ.C_0282(var2));
      return Integer.intValue();
   }

   @Override
   public boolean add(Object var1) {
      Object var2 = var1;
      return Ӣ((class_2248)var2);
   }

   public BlockListSetting$4(Ͱ var1, String var2, String var3) {
      String var4 = var3;
      BlockListSetting$4 var5 = this;
      var5.Module_E42AA4 = var1;
      boolean var10004 = true;
      int var10003 = 5 >> 2;
      class_2248[] var6 = new class_2248[2];
      int var10006 = 1;
      var10006 = 3 & 4;
      int var10008 = 1;
      var6[var10006] = class_2246.field_10316;
      var10008 = 3 >> 1;
      var6[3 >> 1] = class_2246.field_10027;
      this(var2, var4, (var10003 != 0), var6);
      var5.Ѝ = new HashMap<>();
      ListSetting.onChange(var1x -> {
         if (Rusherhack$65.isActive()) {
            org.rusherhack.client.RusherhackImpl49.C_0234();
            org.rusherhack.client.GlobalsImpl5.reloadChunks();
         }
      });
   }

   @Override
   public class_2248 deserializeElement(JsonElement var1) {
      String var4 = Ͱ.Շ();
      JsonElement var6 = var1;
      JsonElement var10000 = var6;
      if (var4 != null) {
         if (!(var6 instanceof JsonObject)) {
            return null;
         }

         var10000 = var6;
      }

      JsonObject var5 = (JsonObject)var10000;
      if (!JsonObject.has(Version.$("\u000f\u0014\u0002\u001b\u0006"))) {
         return null;
      }

      class_2248 var7;
      if ((var7 = var5.deserializeElement(JsonObject.get(StringUtils.$("3\b>\u0007:")))) == null) {
         return null;
      }

      if (var4 != null && JsonObject.has(Version.$("\u000e\u0017\u0001\u0017\u001f"))) {
         HashMap.put(JsonObject.get(StringUtils.$("2\u000b=\u000b#")), JsonElement.getAsInt());
      }

      return var7;
   }

   @Override
   public String[] getElementAttributes(class_2248 var1) {
      class_2248 var5 = var1;
      BlockListSetting$4 var6 = this;
      if (var5 == null) {
         int var10002 = 1;
         String[] var7 = new String[2];
         var10002 = true;
         var10002 = 3 & 4;
         int var10004 = 1;
         var7[var10002] = Version.$("/\u0014\u0002\u001b\u0006");
         var10004 = 3 >> 1;
         var7[3 >> 1] = StringUtils.$("\u0012\u000b=\u000b#");
         return var7;
      } else {
         int var4 = oeaCommand(var5);
         int var10003 = 1;
         String[] var10001 = new String[2];
         var10003 = true;
         var10003 = 3 >> 2;
         boolean var10005 = true;
         ((Object[])var10003)[var6] = (int)BlockListSetting.getElementDisplayName(var5);
         int var10006 = 3 & 5;
         var10001[3 & 5] = Integer.toHexString(var4);
         return var10001;
      }
   }

   @Override
   public AbstractCommand createAddCommand(AbstractCommand var1) {
      AbstractCommand var2 = var1;
      BlockListSetting$4 var3 = this;
      return new AbstractCommand$5(var3, var2, Version.$("\f\u001c\t"), StringUtils.$("%5\u0000\"D0D3\b>\u0007:D%\u000bq\u00109\u0001q\b8\u0017%"));
   }

   public boolean Ӣ(class_2248 var1) {
      class_2248 var2 = var1;
      BlockListSetting$4 var3 = this;
      return var3.add(var2);
   }

   @Override
   public void clear() {
      HashMap var10001 = this.Ѝ;
      HashMap.clear();
      var10001.clear();
   }

   @Override
   public void reset(boolean var1) {
      boolean var2 = var1;
      BlockListSetting$4 var3 = this;
      var3.reset(var2);
      HashMap.clear();
   }

   @Override
   public JsonElement serializeElement(class_2248 var1) {
      BlockListSetting$4 var5 = this;
      JsonElement var4 = var5.serializeElement(var1);
      JsonObject var12 = new JsonObject();
      String var10002 = "2\u000b=\u000b#";
      String var10004 = Version.$("\u000f\u0014\u0002\u001b\u0006");
      JsonElement var10 = var4;
      JsonObject.add(var10004, var10);
      String var10003 = StringUtils.$((String)var12);
      Integer var11 = oeaCommand(var1);
      JsonObject.addProperty((String)var5, var11);
      return var10003;
   }

   public void Շ(class_2248 var1, int var2) {
      String var5 = Ͱ.Շ();
      class_2248 var6 = var1;
      if (var5 != null && Ӣ(var6)) {
         HashMap.put(var6, var2);
      }
   }

   private static class_151 d(class_151 var0) {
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
