package org.rusherhack.client.impl;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_1299;
import net.minecraft.class_151;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.setting.EntityTypeListSetting;
import org.rusherhack.client.api.utils.InputBuilder;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.argument.StringCapture;

public final class EntityTypeListSetting$4 extends EntityTypeListSetting {
   private final HashMap<class_1299<?>, Integer> Rusherhack$24;
   private static final Map p = new HashMap(13);

   @Override
   public boolean add(Object var1) {
      Object var2 = var1;
      return ɢ((class_1299<?>)var2);
   }

   public void Ն(class_1299<?> var1, int var2) {
      String var5 = Ͱ.Շ();
      class_1299 var6 = var1;
      if (var5 != null && ɢ(var6)) {
         HashMap.put(var6, var2);
      }
   }

   @Override
   public String[] getElementAttributes(class_1299<?> var1) {
      class_1299 var5 = var1;
      EntityTypeListSetting$4 var6 = this;
      if (var5 == null) {
         int var10002 = 1;
         String[] var7 = new String[2];
         var10002 = true;
         var10002 = 5 >> 3;
         int var10004 = 1;
         var7[var10002] = InputBuilder.$("lZ]]]M\t`PDL");
         var10004 = 5 >> 2;
         var7[5 >> 2] = StringCapture.$("\f # =");
         return var7;
      } else {
         int var4 = Ŧ(var5);
         int var10003 = 1;
         String[] var10001 = new String[2];
         var10003 = true;
         var10003 = 2 & 5;
         boolean var10005 = true;
         ((Object[])var10003)[var6] = (int)EntityTypeListSetting.getElementDisplayName(var5);
         int var10006 = 3 & 5;
         var10001[3 & 5] = Integer.toHexString(var4);
         return var10001;
      }
   }

   public int Ŧ(class_1299<?> var1) {
      EntityTypeListSetting$4 var2 = this;
      Integer var10002 = HashMap.getOrDefault(var2.Rusherhack$65.Ӻ, ColorSetting.getValueRGB());
      return Integer.intValue();
   }

   @Override
   public JsonElement serializeElement(class_1299<?> var1) {
      EntityTypeListSetting$4 var5 = this;
      JsonElement var4 = var5.serializeElement(var1);
      JsonObject var12 = new JsonObject();
      String var10002 = ", # =";
      String var10004 = InputBuilder.$("LZ]]]Mv@PDL");
      JsonElement var10 = var4;
      JsonObject.add(var10004, var10);
      String var10003 = StringCapture.$((String)var12);
      Integer var11 = Ŧ(var1);
      JsonObject.addProperty((String)var5, var11);
      return var10003;
   }

   @Override
   public AbstractCommand createAddCommand(AbstractCommand var1) {
      AbstractCommand var2 = var1;
      EntityTypeListSetting$4 var3 = this;
      return new Ψ(var3, var2, InputBuilder.$("HPM"), StringCapture.$("\u000e++<o.!o*!;&;6o;6?*o; o;'*o#&<;"));
   }

   @Override
   public class_1299<?> deserializeElement(JsonElement var1) {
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
      if (!JsonObject.has(InputBuilder.$("LZ]]]Mv@PDL"))) {
         return null;
      }

      class_1299 var7;
      if ((var7 = var5.deserializeElement(JsonObject.get(StringCapture.$("*!;&;6\u0010;6?*")))) == null) {
         return null;
      }

      if (var4 != null && JsonObject.has(InputBuilder.$("J[E[["))) {
         HashMap.put(JsonObject.get(StringCapture.$(", # =")), JsonElement.getAsInt());
      }

      return var7;
   }

   @Override
   public void reset(boolean var1) {
      boolean var2 = var1;
      EntityTypeListSetting$4 var3 = this;
      var3.reset(var2);
      HashMap.clear();
   }

   public EntityTypeListSetting$4(Ͱ var1, String var2, String var3) {
      String var4 = var3;
      EntityTypeListSetting$4 var5 = this;
      var5.Rusherhack$65 = var1;
      boolean var10004 = true;
      int var10003 = 3 ^ 3;
      int var10005 = 2 ^ 3;
      class_1299[] var6 = new class_1299[var10003];
      boolean var10006 = true;
      this(var2, var4, (var10005 != 0), var6);
      var5.Rusherhack$24 = new HashMap<>();
   }

   public boolean ɢ(class_1299<?> var1) {
      class_1299 var2 = var1;
      EntityTypeListSetting$4 var3 = this;
      return var3.add(var2);
   }

   @Override
   public void clear() {
      HashMap var10001 = this.Rusherhack$24;
      HashMap.clear();
      var10001.clear();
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
