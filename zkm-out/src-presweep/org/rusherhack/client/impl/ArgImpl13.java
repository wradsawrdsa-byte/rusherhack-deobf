package org.rusherhack.client.impl;

import com.mojang.authlib.GameProfile;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import net.minecraft.class_151;
import net.minecraft.class_640;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.feature.command.arg.PlayerReference;
import org.rusherhack.core.command.CommandData$ArgumentData;
import org.rusherhack.core.command.argument.parser.IArg;
import org.rusherhack.core.command.processing.CommandProcessingSink;

public final class ArgImpl13 implements IArg {
   public PlayerReference Ȑ(CommandProcessingSink var1, String var2) {
      boolean var10000 = Ҥ.Ĭ();
      class_640 var9 = null;
      boolean var5 = var10000;
      if (Globals.mc.field_1724 != null) {
         C_023F.getOnlinePlayers();
         Iterator var8 = Collection.iterator();

         label21:
         while (Iterator.hasNext()) {
            class_640 var7 = (class_640)Iterator.next();

            do {
               class_640.method_2966();
               GameProfile.name();
               if (!String.equalsIgnoreCase(var2)) {
                  continue label21;
               }
            } while (var5);

            var9 = var7;
            break;
         }
      }

      return new PlayerReference(var2, var9);
   }

   @Override
   public Object parse(CommandProcessingSink var1, String var2) {
      String var10 = var2;
      String var9 = var10;
      return Ȑ(var1, var9);
   }

   @Override
   public List<String> getSuggestions(CommandProcessingSink var1, CommandData$ArgumentData var2, String var3) {
      boolean var10000 = Ҥ.Ĭ();
      ArrayList var9 = new ArrayList();
      boolean var6 = var10000;
      if (Globals.mc.field_1724 != null) {
         C_023F.getOnlinePlayers();
         Iterator var8 = Collection.iterator();

         while (Iterator.hasNext()) {
            class_640 var7 = (class_640)Iterator.next();
            class_640.method_2966();
            GameProfile.name();
            String.toLowerCase();
            boolean var10009 = String.contains(String.toLowerCase());
            if (!var6) {
               if (!var10009) {
                  continue;
               }

               class_640.method_2966();
               List.add(GameProfile.name());
            }

            if (var6) {
               break;
            }
         }
      }

      return var9;
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }
}
