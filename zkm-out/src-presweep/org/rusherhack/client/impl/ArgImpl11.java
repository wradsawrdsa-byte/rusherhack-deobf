package org.rusherhack.client.impl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import net.minecraft.class_151;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.module.IModule;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.command.CommandData$ArgumentData;
import org.rusherhack.core.command.argument.parser.IArg;
import org.rusherhack.core.command.exceptions.ArgumentException;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.core.feature.IFeatureManager;
import org.rusherhack.core.interfaces.INamed;

public final class ArgImpl11 implements IArg {
   @Override
   public List<String> getSuggestions(CommandProcessingSink var1, CommandData$ArgumentData var2, String var3) {
      boolean var10000 = Ҥ.Ĭ();
      ArrayList var12 = new ArrayList();
      boolean var6 = var10000;
      RusherHackAPI.getModuleManager();
      IFeatureManager.getFeatures();
      Iterator var13 = Iterable.iterator();

      label36:
      while (true) {
         Iterator var10003 = Iterator.hasNext();

         while (var10003 != false) {
            var10003 = var13;
            IModule var10004 = (IModule)Iterator.next();
            String[] var7;
            int var8 = (var7 = INamed.getAliases()).length;
            String var10005 = 5 >> 3;
            boolean var10007 = true;
            String var11 = var10005;

            while (true) {
               if (!(var10005 < var8)) {
                  continue label36;
               }

               String var10;
               var10005 = var10 = var7[var11];
               String.toLowerCase();
               boolean var10008 = String.contains(String.toLowerCase());
               if (var6) {
                  break;
               }

               if (!var6) {
                  if (var10008) {
                     List.add(var10);
                     if (!var6) {
                        continue label36;
                     }
                  }

                  var11++;
               }
            }
         }

         return var12;
      }
   }

   @Override
   public Object parse(CommandProcessingSink var1, String var2) {
      String var10 = var2;
      String var9 = var10;
      return Ċ(var1, var9);
   }

   public IModule Ċ(CommandProcessingSink var1, String var2) {
      boolean var5 = Ҥ.C_00E5();
      String var11 = var2;
      RusherHackAPI.getModuleManager();
      Optional var12;
      Optional var10001 = var12 = IFeatureManager.getFeature(var11);
      if (var5) {
         if (!Optional.isPresent()) {
            String var10004 = Animation.$("P\ry\u0017q\u0007=@8\u0011?Bs\riB{\rh\fy");
            int var10007 = 5 >> 2;
            Object[] var10005 = new Object[5 >> 2];
            int var13 = 1;
            var13 = 2 & 5;
            boolean var10009 = true;
            var10005[var13] = var11;
            Object[] var10 = var10005;
            throw new ArgumentException(String.format(var10004, var10));
         }

         Optional.get();
      }

      return (IModule)var10001;
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static String a(byte[] var0) {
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
