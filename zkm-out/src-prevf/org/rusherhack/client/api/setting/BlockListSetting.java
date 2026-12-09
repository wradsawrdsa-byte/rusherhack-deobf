package org.rusherhack.client.api.setting;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import net.minecraft.class_151;
import net.minecraft.class_2248;
import net.minecraft.class_5250;
import org.rusherhack.client.api.ui.window.WindowViewHandlerBase;
import org.rusherhack.client.api.utils.registry.BlockRegistry;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.setting.ListSetting;
import org.rusherhack.core.utils.Pair;

public class BlockListSetting extends ListSetting<class_2248> {
   private static final Map m = new HashMap(13);

   public class_2248 parseElement(String var1) {
      String var4 = ColorSetting.CommandImpl5();
      String var5 = var1;
      class_2248[] var6;
      if ((var6 = BlockRegistry.getBlocks(var5)).length == 0) {
         return null;
      }

      int var10001 = 3 & 4;
      boolean var10003 = true;
      return var6[var10001];
   }

   public String[] getElementAttributes(class_2248 var1) {
      class_2248 var2 = var1;
      BlockListSetting var3 = this;
      if (var2 == null) {
         int var8 = 3 & 5;
         String[] var5 = new String[3 & 5];
         int var9 = 1;
         var9 = 3 & 4;
         boolean var11 = true;
         var5[var9] = Pair.$("k$F+B");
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

   @Override
   public AbstractCommand createListCommand(AbstractCommand var1) {
      AbstractCommand var2 = var1;
      BlockListSetting var3 = this;
      return new BlockListSetting$3(var3, var2, Pair.$("$@;]"), WindowViewHandlerBase.$("%p\u001amIm\u0001|I{\u0005v\nr\u001a9\u0000wIm\u0001|Iu\u0000j\u001d"));
   }

   @Override
   public AbstractCommand createRemoveCommand(AbstractCommand var1) {
      AbstractCommand var5 = var1;
      BlockListSetting var7 = this;
      ColorSetting.CommandImpl5();
      BlockListSetting$2 var6 = new BlockListSetting$2(var7, var5, WindowViewHandlerBase.$("k\ft\u0006o\f"), Pair.$("{-D'_-ZhHhK$F+BhO:F%\t<A-\t$@;]"));
      int var10004 = 1;
      String[] var10002 = new String[3];
      var10004 = true;
      var10004 = 3 >> 2;
      int var10006 = 1;
      var10002[var10004] = WindowViewHandlerBase.$("k\u0004");
      var10006 = 3 >> 1;
      var10002[3 >> 1] = Pair.$(",L$L<L");
      boolean var11 = true;
      var10002[2] = WindowViewHandlerBase.$("\r|\u0005");
      AbstractCommand.addAliases(var10002);
      return var6;
   }

   @Override
   public Collection<class_2248> getPossibleElements() {
      return Map.values();
   }

   public String getElementDisplayName(class_2248 var1) {
      class_2248.method_9518();
      return class_5250.getString();
   }

   @Override
   public AbstractCommand createCommand(AbstractCommand var1) {
      AbstractCommand var2 = var1;
      BlockListSetting var3 = this;
      return var3.createCommand(var2);
   }

   public BlockListSetting(String var1, String var2, class_2248... var3) {
      class_2248[] var4 = var3;
      BlockListSetting var5 = this;
      this(var1, var2, new HashSet<>(List.of(var4)));
   }

   @Override
   public AbstractCommand createAddCommand(AbstractCommand var1) {
      AbstractCommand var2 = var1;
      BlockListSetting var3 = this;
      return new BlockListSetting$1(var3, var2, WindowViewHandlerBase.$("\b}\r"), Pair.$("\tM,ZhHhK$F+Bh]'\t<A-\t$@;]"));
   }

   public class_2248 deserializeElement(JsonElement var1) {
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

   public BlockListSetting(String var1, class_2248... var2) {
      class_2248[] var3 = var2;
      BlockListSetting var4 = this;
      this(var1, "", new HashSet<>(List.of(var3)));
   }

   public JsonElement serializeElement(class_2248 var1) {
      class_2248 var2 = var1;
      return new JsonPrimitive(BlockRegistry.getID(var2));
   }

   public BlockListSetting(String var1, String var2, boolean var3, class_2248... var4) {
      class_2248[] var5 = var4;
      BlockListSetting var6 = this;
      this(var1, var2, var3, new HashSet<>(List.of(var5)));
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
