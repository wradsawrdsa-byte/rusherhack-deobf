package org.rusherhack.client.api.setting;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import net.minecraft.class_1299;
import net.minecraft.class_151;
import net.minecraft.class_2561;
import net.minecraft.class_5250;
import org.rusherhack.client.api.render.DrawMode;
import org.rusherhack.client.api.utils.registry.EntityTypeRegistry;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.core.setting.ListSetting;

public class EntityTypeListSetting extends ListSetting<class_1299<?>> {
   private static final Map m = new HashMap(13);

   public EntityTypeListSetting(String var1, String var2, class_1299<?>... var3) {
      class_1299[] var4 = var3;
      EntityTypeListSetting var5 = this;
      this(var1, var2, new HashSet<>(List.of(var4)));
   }

   @Override
   public Collection<class_1299<?>> getPossibleElements() {
      return Map.values();
   }

   public String[] getElementAttributes(class_1299<?> var1) {
      class_1299 var2 = var1;
      EntityTypeListSetting var3 = this;
      if (var2 == null) {
         int var8 = 3 & 5;
         String[] var5 = new String[3 & 5];
         int var9 = 1;
         var9 = 2 & 5;
         boolean var11 = true;
         var5[var9] = CommandProcessingSink.$("4'\u0005 \u00050Q\u001d\b9\u0014");
         return var5;
      } else {
         int var10002 = 1;
         String[] var4 = new String[1];
         var10002 = true;
         var10002 = 3 >> 2;
         boolean var10004 = true;
         ((Object[])var10002)[var3] = (int)getElementDisplayName(var2);
         return var4;
      }
   }

   public String getElementDisplayName(class_1299<?> var1) {
      class_2561.method_43471(class_1299.method_5882());
      return class_5250.getString();
   }

   public EntityTypeListSetting(String var1, class_1299<?>... var2) {
      class_1299[] var3 = var2;
      EntityTypeListSetting var4 = this;
      this(var1, "", new HashSet<>(List.of(var3)));
   }

   public JsonElement serializeElement(class_1299<?> var1) {
      class_1299 var2 = var1;
      return new JsonPrimitive(EntityTypeRegistry.getID(var2));
   }

   public class_1299<?> parseElement(String var1) {
      String var4 = ColorSetting.CommandImpl5();
      String var5 = var1;
      class_1299[] var6;
      if ((var6 = EntityTypeRegistry.getEntityTypes(var5)).length == 0) {
         return null;
      }

      int var10001 = 2 & 5;
      boolean var10003 = true;
      return var6[var10001];
   }

   public class_1299<?> deserializeElement(JsonElement var1) {
      String var4 = ColorSetting.CommandImpl5();
      JsonElement var10000 = var1;
      if (var4 != null) {
         if (!(var1 instanceof JsonPrimitive)) {
            return null;
         }

         var10000 = var1;
      }

      JsonPrimitive var6 = (JsonPrimitive)var10000;
      return JsonPrimitive.isString() ? parseElement(JsonPrimitive.getAsString()) : null;
   }

   @Override
   public AbstractCommand createCommand(AbstractCommand var1) {
      AbstractCommand var2 = var1;
      EntityTypeListSetting var3 = this;
      return var3.createCommand(var2);
   }

   @Override
   public AbstractCommand createRemoveCommand(AbstractCommand var1) {
      AbstractCommand var2 = var1;
      EntityTypeListSetting var4 = this;
      EntityTypeListSetting$2 var3 = new EntityTypeListSetting$2(
         var4,
         var2,
         DrawMode.$("vbihrb"),
         CommandProcessingSink.$("\u001b\u0014$\u001e?\u0014:Q(\u001fi\u0014'\u0005 \u00050Q=\b9\u0014i\u0017;\u001e$Q=\u0019,Q%\u0018:\u0005")
      );
      int var10003 = 1;
      String[] var10001 = new String[3];
      var10003 = true;
      var10003 = 3 ^ 3;
      int var10005 = 1;
      var10001[var10003] = DrawMode.$("vj");
      var10005 = 4 ^ 5;
      var10001[4 ^ 5] = CommandProcessingSink.$("-\u0014%\u0014=\u0014");
      boolean var8 = true;
      var10001[2] = DrawMode.$("cak");
      AbstractCommand.addAliases(var10001);
      return var3;
   }

   @Override
   public AbstractCommand createListCommand(AbstractCommand var1) {
      AbstractCommand var2 = var1;
      EntityTypeListSetting var3 = this;
      return new EntityTypeListSetting$3(var3, var2, CommandProcessingSink.$("%\u0018:\u0005"), DrawMode.$("Kmtp'poa'aipnp~$s}wat$nj'poa'hnws"));
   }

   public EntityTypeListSetting(String var1, String var2, boolean var3, class_1299<?>... var4) {
      class_1299[] var5 = var4;
      EntityTypeListSetting var6 = this;
      this(var1, var2, var3, new HashSet<>(List.of(var5)));
   }

   @Override
   public AbstractCommand createAddCommand(AbstractCommand var1) {
      AbstractCommand var2 = var1;
      EntityTypeListSetting var3 = this;
      return new EntityTypeListSetting$1(
         var3, var2, DrawMode.$("f`c"), CommandProcessingSink.$("0-\u0015:Q(\u001fi\u0014'\u0005 \u00050Q=\b9\u0014i\u0005&Q=\u0019,Q%\u0018:\u0005")
      );
   }

   private static class_151 c(class_151 var0) {
      return var0;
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
