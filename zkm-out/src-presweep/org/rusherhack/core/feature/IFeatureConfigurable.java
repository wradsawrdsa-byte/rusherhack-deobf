package org.rusherhack.core.feature;

import java.util.Iterator;
import java.util.List;
import net.minecraft.class_151;
import org.rusherhack.core.command.exceptions.DispatchException;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.setting.NullSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Pair;

public interface IFeatureConfigurable extends IFeature {
   String eb = "\u001aD";

   default void registerSettings(Setting<?>... var1) {
      IFeatureConfigurable var5 = this;
      Setting[] var8 = null;
      int var6 = (var8 = var1).length;
      IFeatureConfigurable var10000 = 2 & 5;
      boolean var10002 = true;
      this = var10000;

      while (var10000 < var6) {
         Setting var4 = var8[this];
         var10000 = var5;
         getSettings();
         List.add(var4);
         this++;
         Setting.setAttachedFeature(var5);
      }
   }

   List<Setting<?>> getSettings();

   default Setting<?> getSetting(String var1) {
      NullSetting.Ħ();
      String var10002 = DispatchException.$("P");
      String var16 = Pair.$("\u0007");
      String.replace(var10002, var16);
      String[] var11 = null;
      String[] var10003 = var11 = String.split(DispatchException.$(eb));
      int var10004 = 5 >> 3;
      boolean var10006 = true;
      String var6 = var10003[var10004];
      List var18 = getSettings();
      Iterator var7 = List.iterator();
      List var4 = var18;

      label49:
      while (true) {
         Iterator var10005 = Iterator.hasNext();

         label47:
         while (var10005 != false) {
            var10005 = var7;
            Setting var17 = (Setting)Iterator.next();
            String[] var9 = null;
            int var10 = (var9 = INamed.getAliases()).length;
            String var10007 = 3 >> 2;
            int var10009 = 1;

            while (true) {
               String var5 = var10007;

               while (true) {
                  if (!(var10007 < var10)) {
                     continue label49;
                  }

                  var10007 = var9[var5];
                  int var10008 = String.equalsIgnoreCase(var6);
                  if (var4 == null) {
                     break;
                  }

                  if (var4 == null) {
                     continue label47;
                  }

                  if (var4 != null) {
                     if (var10008) {
                        var10008 = var11.length;
                        var10009 = 3 & 5;
                        int var10011 = 3 & 5;
                        if (var10008 > var10009) {
                           var10011 = String.length();
                           int var10014 = 3 & 5;
                           return Setting.getSubSetting(String.substring(var10011 + (3 & 5)));
                        }

                        return var17;
                     }

                     var5++;
                  }
               }
            }
         }

         return null;
      }
   }

   @Override
   default boolean reset() {
      int[] var3 = NullSetting.Ħ();
      getSettings();
      Iterator var5 = List.iterator();

      Iterator var10003 = null;
      do {
         if (!Iterator.hasNext()) {
            var10003 = true;
            boolean var10005 = true;
            break;
         }

         var10003 = var5;
         Setting var10004 = (Setting)Iterator.next();
         Setting.reset();
      } while (var3 != null);

      return (boolean)var10003;
   }

   private static class_151 f(class_151 var0) {
      return var0;
   }

   private static String c(byte[] var0) {
      int var1 = 0;
      int var2 = 0;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5 = 0;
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
