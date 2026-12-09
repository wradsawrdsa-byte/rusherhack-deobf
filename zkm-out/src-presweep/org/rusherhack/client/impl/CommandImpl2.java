package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.api.feature.module.IModule;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.interfaces.IToggleable;

public final class CommandImpl2 extends Command {
   private static final Map g = new HashMap(13);

   @CommandExecutor
   private String C_0217() {
      Rusherhack$130.ɖ();
      org.rusherhack.client.RusherhackImpl49.Ū();
      List var10003 = FeatureManagerImpl.ListItemContent$3();
      Iterator var4 = List.iterator();
      List var3 = var10003;

      while (Iterator.hasNext()) {
         label36: {
            IModule var6 = (IModule)Iterator.next();
            boolean var10006 = IModule.getCategory().equals(ModuleCategory.CLIENT);
            if (var3 != null) {
               if (var10006) {
                  continue;
               }

               if (var3 == null) {
                  break label36;
               }

               var10006 = var6 instanceof IToggleable;
            }

            if (!var10006) {
               continue;
            }
         }

         int var10007 = 5 >> 3;
         boolean var10009 = true;
         IToggleable.setToggled((var10007 != 0));
         if (var3 == null) {
            break;
         }
      }

      return RusherhackImpl25.C_0121("S:`2k0cuh3auf9kuj:c k0t");
   }

   public CommandImpl2() {
      super(RusherhackImpl25.C_0121("w4i<d"), ItemUtils.$("b\u0007D\u001c\u0016\u001dP\u0014\u0016\u0013Z\u001e\u0016\u001fY\u0016C\u001eS\u0001"));
      int var10003 = 1;
      String[] var10001 = new String[2];
      var10003 = true;
      var10003 = 5 >> 3;
      int var10005 = 1;
      var10001[var10003] = RusherhackImpl25.C_0121("4k9h3a");
      var10005 = 2 ^ 3;
      var10001[2 ^ 3] = ItemUtils.$("\u0016_\u0001W\u0010Z\u0017");
      AbstractCommand.addAliases(var10001);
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
