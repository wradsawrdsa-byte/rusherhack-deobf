package org.rusherhack.core.setting;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import net.minecraft.class_151;

public abstract class OptionSetting<T> extends Setting<T> {
   public final ArrayList<T> options;

   public OptionSetting(String var1, T var2, T... var3) {
      Object[] var4 = var3;
      OptionSetting var5 = this;
      this(var1, "", (T)var2, (T[])var4);
   }

   public OptionSetting(String var1, String var2, T var3, T... var4) {
      Object var5 = var3;
      var3 = this;
      this(var1, var2, (T)var5);
      var3.options = new ArrayList<>();
      if (var5 != null) {
         ArrayList.add(var5);
      }

      ArrayList.addAll(Arrays.asList(var4));
   }

   public OptionSetting<T> onChange(Runnable var1) {
      Runnable var2 = var1;
      OptionSetting var3 = this;
      return (OptionSetting<T>)var3.onChange(var2);
   }

   public void sort(Comparator<T> var1) {
      Comparator var2 = var1;
      ArrayList.sort(var2);
   }

   public OptionSetting<T> setVisibility(BooleanSupplier var1) {
      BooleanSupplier var2 = var1;
      OptionSetting var3 = this;
      return (OptionSetting<T>)var3.setVisibility(var2);
   }

   public OptionSetting<T> onChange(Consumer<T> var1) {
      Consumer var2 = var1;
      OptionSetting var3 = this;
      return (OptionSetting<T>)var3.onChange(var2);
   }

   public OptionSetting<T> setShouldSerialize(boolean var1) {
      boolean var2 = var1;
      OptionSetting var3 = this;
      return (OptionSetting<T>)var3.setShouldSerialize(var2);
   }

   public OptionSetting<T> setDescription(String var1) {
      String var2 = var1;
      OptionSetting var3 = this;
      return (OptionSetting<T>)var3.setDescription(var2);
   }

   public OptionSetting<T> addOption(T var1) {
      boolean var4 = BooleanSetting.i();
      Object var5 = var1;
      var1 = this;
      Object var7 = var1;
      if (var4) {
         var7 = var1.options;
         if (ArrayList.contains(var5)) {
            return var1;
         }

         ArrayList.add(var5);
      }

      return (OptionSetting<T>)var7;
   }

   public OptionSetting<T> setHidden(boolean var1) {
      boolean var2 = var1;
      OptionSetting var3 = this;
      return (OptionSetting<T>)var3.setHidden(var2);
   }

   public ArrayList<T> getOptions() {
      return this.options;
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }
}
