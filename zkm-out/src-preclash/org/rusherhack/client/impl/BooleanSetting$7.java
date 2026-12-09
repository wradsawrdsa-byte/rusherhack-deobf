package org.rusherhack.client.impl;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.stream.Stream;
import net.minecraft.IdentifierException;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;

public final class BooleanSetting$7 extends BooleanSetting {
   @Override
   public void setValue(Object var1) {
      Object var2 = var1;
      member_0516((Boolean)var2);
   }

   public BooleanSetting$7(s var1, String var2, Boolean var3) {
      Boolean var4 = var3;
      BooleanSetting$7 var5 = this;
      var5.Module_BFD738 = var1;
      this(var2, var4);
   }

   public void member_0516(Boolean var1) {
      HashMap.values();
      Collection.stream();
      boolean var6 = Stream.anyMatch(var0 -> {
         int var3 = RusherhackImpl33.member_04C5();
         Boolean var10001 = (Boolean)Setting.getValue();
         if (!Boolean.booleanValue()) {
            int var4 = 3 >> 1;
            return (3 >> 1 != 0);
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

   private static IdentifierException c(IdentifierException var0) {
      return var0;
   }
}
