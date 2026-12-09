package org.rusherhack.core.setting;

import com.google.gson.JsonElement;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.utils.Timer;

public class NullSetting extends Setting<Object> {
   private static int[] ɪ;

   public NullSetting(String var1) {
      String var2 = var1;
      NullSetting var3 = this;
      this(var2, null);
   }

   public NullSetting setVisibility(BooleanSupplier var1) {
      BooleanSupplier var2 = var1;
      NullSetting var3 = this;
      return (NullSetting)var3.setVisibility(var2);
   }

   public NullSetting onChange(Consumer<Object> var1) {
      Consumer var2 = var1;
      NullSetting var3 = this;
      return (NullSetting)var3.onChange(var2);
   }

   @Override
   public String getDisplayValue() {
      return Timer.$("$M&T");
   }

   @Override
   public AbstractCommand createCommand(AbstractCommand var1) {
      return null;
   }

   @Override
   public boolean deserializeValue(JsonElement var1) {
      int var10000 = 3 ^ 3;
      boolean var10002 = true;
      return (var10000 != 0);
   }

   public NullSetting onChange(Runnable var1) {
      Runnable var2 = var1;
      NullSetting var3 = this;
      return (NullSetting)var3.onChange(var2);
   }

   public NullSetting setHidden(boolean var1) {
      boolean var2 = var1;
      NullSetting var3 = this;
      return (NullSetting)var3.setHidden(var2);
   }

   @Override
   public JsonElement serializeValue() {
      return null;
   }

   public NullSetting setShouldSerialize(boolean var1) {
      boolean var2 = var1;
      NullSetting var3 = this;
      return (NullSetting)var3.setShouldSerialize(var2);
   }

   @Override
   public Object parseValue(String var1, boolean var2) {
      return null;
   }

   @Override
   public void setValue(Object var1) {
   }

   public NullSetting setDescription(String var1) {
      String var2 = var1;
      NullSetting var3 = this;
      return (NullSetting)var3.setDescription(var2);
   }

   public NullSetting(String var1, String var2) {
      String var3 = var2;
      NullSetting var4 = this;
      this(var1, var3, null);
   }

   public static void Ԧ(int[] var0) {
      ɪ = var0;
   }

   public static int[] Ħ() {
      return ɪ;
   }

   static {
      if (Ħ() == null) {
         Ԧ(new int[4]);
      }
   }

   private static String b(byte[] var0) {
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
