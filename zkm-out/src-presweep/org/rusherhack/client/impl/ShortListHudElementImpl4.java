package org.rusherhack.client.impl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import net.minecraft.class_151;
import net.minecraft.class_2338;
import net.minecraft.class_2561;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.hud.ShortListHudElement;
import org.rusherhack.client.api.feature.module.IModule;
import org.rusherhack.client.api.system.IFieldRegistry;
import org.rusherhack.client.api.ui.window.context.ContextAction;
import org.rusherhack.core.command.CommandUtils;
import org.rusherhack.core.feature.IFeatureManager;
import org.rusherhack.core.setting.Setting;

public final class ShortListHudElementImpl4 extends ShortListHudElement {
   private static final Map p = new HashMap(13);

   public ShortListHudElementImpl4() {
      super(ContextAction.$("o\u0010Z\u0005k\u0003L\u0010B \\\u0014\\\u0014"));
   }

   @Override
   public class_2561[] getComponents() {
      Շ.C_03BB();
      RusherHackAPI.getModuleManager();
      Optional var10002 = IFeatureManager.getFeature(CommandUtils.$("g,R9c?D,J"));
      IModule var7 = (IModule)Optional.get();
      Optional var3 = var10002;
      RusherHackAPI.getFieldRegistry();
      LinkedList var8;
      if ((var8 = IFieldRegistry.accessField(var7, ContextAction.$("\u0001H\u0012B\u0014]<@\u001fL \\\u0014\\\u0014"))) == null) {
         int var10003 = 5 >> 3;
         boolean var10005 = true;
         class_2561[] var10 = new class_2561[var10003];
         var10005 = true;
         return var10;
      }

      ArrayList var5 = new ArrayList();
      Iterator var9 = LinkedList.iterator();

      while (Iterator.hasNext()) {
         class_2338 var6 = (class_2338)Iterator.next();
         List.add(class_2561.method_43470(class_2338.method_23854()));
      }

      int var10006 = 2 & 5;
      boolean var10008 = true;
      class_2561[] var12 = new class_2561[var10006];
      var10008 = true;
      class_2561[] var13 = List.toArray(var12);
      if (Setting.ԉ()) {
         Շ.C_014A(var3 == false);
      }

      return var13;
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static String e(byte[] var0) {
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
