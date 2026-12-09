package org.rusherhack.client.api.feature.command;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.class_151;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.feature.IFeatureConfigurable;
import org.rusherhack.core.setting.Setting;

public class FeatureCommand extends Command {
   private final IFeatureConfigurable Module_425F2B;
   private static final Map i = new HashMap(13);

   @Override
   public boolean isHidden() {
      int var10002 = 4 ^ 5;
      return true ^ true;
   }

   public FeatureCommand(IFeatureConfigurable var1) {
      IFeatureConfigurable var7 = var1;
      FeatureCommand var9 = this;
      Command.Ӌ();
      this(var7.getName().toLowerCase(), "Configure the " + var7.getName() + " feature");
      var9.Module_425F2B = var7;
      List var10002 = IFeatureConfigurable.getSettings();
      Iterator var8 = List.iterator();
      List var4 = var10002;

      label48:
      while (Iterator.hasNext()) {
         Object var10004 = Iterator.next();

         while (true) {
            Setting var5;
            var10004 = var5 = (Setting)var10004;
            AbstractCommand var6;
            if ((var6 = Setting.createCommand(var9)) != null) {
               AbstractCommand.registerSubCommand(var6);
            }

            Setting.getAllSubSettings();
            Iterator var10 = List.iterator();

            while (true) {
               if (!Iterator.hasNext()) {
                  continue label48;
               }

               if (var4 != null) {
                  Setting var10009 = (Setting)Iterator.next();
                  AbstractCommand var10010 = var6 = Setting.createCommand(var9);
                  if (var4 == null || var4 == null) {
                     break;
                  }

                  if (var10010 != null) {
                     AbstractCommand.registerSubCommand(var6);
                     if (var4 == null) {
                        Setting.Ǭ(!Setting.ԉ());
                        return;
                     }
                  }
               }
            }
         }
      }
   }

   public IFeatureConfigurable getFeature() {
      return this.Module_425F2B;
   }

   private static class_151 a(class_151 var0) {
      return var0;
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
