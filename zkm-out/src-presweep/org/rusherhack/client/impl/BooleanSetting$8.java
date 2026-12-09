package org.rusherhack.client.impl;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.stream.Stream;
import net.minecraft.class_151;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;

public final class BooleanSetting$8 extends BooleanSetting {
   @Override
   public void setValue(Object var1) {
      Object var2 = var1;
      C_03CE((Boolean)var2);
   }

   public BooleanSetting$8(Module_1AAE58 var1, String var2, Boolean var3) {
      Boolean var4 = var3;
      BooleanSetting$8 var5 = this;
      var5.Ȅ = var1;
      this(var2, var4);
   }

   public void C_03CE(Boolean var1) {
      HashMap.values();
      Collection.stream();
      boolean var6 = Stream.anyMatch(var0 -> {
         int var3 = AutoEat.Ō();
         Boolean var10001 = (Boolean)Setting.getValue();
         if (!Boolean.booleanValue()) {
            int var4 = 3 & 5;
            return true & true;
         } else {
            boolean var10004 = true;
            return false;
         }
      });
      HashMap.values();
      Iterator var5 = Collection.iterator();

      while (Iterator.hasNext()) {
         BooleanSetting var10007 = (BooleanSetting)Iterator.next();
         Setting.setValue(var6);
      }
   }

   private static class_151 c(class_151 var0) {
      return var0;
   }
}
