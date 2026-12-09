package org.rusherhack.client.impl;

import java.io.Serializable;
import java.util.HashMap;
import net.minecraft.class_151;
import org.rusherhack.client.api.system.IFieldRegistry;
import org.rusherhack.client.api.system.IFieldRegistry$Accessor;
import org.rusherhack.core.setting.Setting;

public final class FieldRegistryImpl implements IFieldRegistry {
   private final HashMap<Object, HashMap<String, IFieldRegistry$Accessor>> ǣ = new HashMap<>();
   private static String[] CommandImpl14;

   @Override
   public void registerField(Object var1, String var2, IFieldRegistry$Accessor var3) {
      String[] var6 = C_04E7();
      Object var7 = var1;
      var1 = this;
      HashMap var10001 = (HashMap)var7;
      if (var6 == null) {
         if (!HashMap.containsKey(var7)) {
            HashMap.put(var7, new HashMap());
         }

         var10001 = var1.ǣ;
      }

      var10001 = (HashMap)HashMap.get(var10001);
      HashMap.put(var2, var3);
      if (!Setting.ResizeableWindowImpl3()) {
         Module_8B4286(new String[3]);
      }
   }

   @Override
   public <T> T accessField(Object var1, String var2) {
      String[] var5 = C_04E7();
      Object var6 = var1;
      var1 = this;
      Object var10001 = var6;
      if (var5 == null) {
         if (!HashMap.containsKey(var6)) {
            return null;
         }

         var10001 = var1.ǣ;
      }

      HashMap var7 = (HashMap)HashMap.get(var10001);
      Serializable var10002 = var2;
      if (var5 == null) {
         if (!HashMap.containsKey(var2)) {
            return null;
         }

         var10002 = var7;
      }

      IFieldRegistry$Accessor var9 = (IFieldRegistry$Accessor)HashMap.get(var10002);
      return (T)IFieldRegistry$Accessor.getValue();
   }

   public static void Module_8B4286(String[] var0) {
      CommandImpl14 = var0;
   }

   public static String[] C_04E7() {
      return CommandImpl14;
   }

   static {
      if (C_04E7() != null) {
         Module_8B4286(new String[2]);
      }
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }
}
