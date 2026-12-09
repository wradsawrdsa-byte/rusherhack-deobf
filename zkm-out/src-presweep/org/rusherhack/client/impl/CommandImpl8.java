package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.StringJoiner;
import net.minecraft.class_124;
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.api.feature.module.IModule;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.interfaces.INamed;

public final class CommandImpl8 extends Command {
   private static final Map g = new HashMap(13);

   @CommandExecutor
   private String RusherhackImpl41() {
      Rusherhack$130.ɖ();
      org.rusherhack.client.RusherhackImpl49 var10001 = org.rusherhack.client.RusherhackImpl49.EventCancellable$4;
      FeatureManagerImpl var4 = org.rusherhack.client.RusherhackImpl49.Ū();
      org.rusherhack.client.RusherhackImpl49 var3 = var10001;
      StringJoiner var7 = new StringJoiner(Á.Ӿ("kw"));
      int var17 = 3 >> 2;
      boolean var10003 = true;
      int var6 = var17;
      FeatureManagerImpl.ListItemContent$3();
      Iterator var16 = List.iterator();

      while (Iterator.hasNext()) {
         IModule var15;
         IModule var10005 = var15 = (IModule)Iterator.next();
         if (var3 == null || IModule.getCategory() != ModuleCategory.CLIENT) {
            var10005 = var10005 instanceof ToggleableModule;
            label67:
            if (var3 != null) {
               label64:
               if (var10005 != false) {
                  var10005 = (ToggleableModule)var15;
                  boolean var10006 = ToggleableModule.isToggled();
                  if (var3 != null) {
                     if (var10006) {
                        break label64;
                     }

                     var10006 = false;
                  }

                  boolean var10008 = true;
                  break label67;
               }

               var10005 = true;
               boolean var10007 = true;
            }

            Object[] var21;
            int var26;
            Object var30;
            label56: {
               ToggleableModule var8 = var10005;
               Object _unused = "%s%s" + class_124.field_1070;
               boolean var10009 = true;
               var21 = new Object[2];
               var10009 = true;
               var26 = 3 & 4;
               boolean var10011 = true;
               var30 = var8;
               if (var3 != null) {
                  if (var8 != false) {
                     var30 = var15;
                     if (!IModule.isDrawn()) {
                        ;
                     }
                     break label56;
                  }

                  var30 = var15;
                  IModule.isDrawn();
               }

               var30 = var30 != false ? class_124.field_1061 : class_124.field_1079;
            }

            var21[var26] = var30;
            var26 = 5 >> 2;
            int var31 = 5 >> 2;
            String var32 = INamed.getName();
            var6++;
            ((Object[])var26)[var15] = (int)var32;
            Object[] var13 = var21;
            StringJoiner.add(String.format((String)var21, var13));
         }
      }

      String var10004 = RusherhackImpl25.C_0121("\u0018h1r9b&'.\"&zo'pt");
      int var22 = 1;
      Object[] var19 = new Object[2];
      var22 = true;
      var22 = 2 & 5;
      int var28 = 1;
      var19[var22] = var6;
      var28 = 2 ^ 3;
      var19[2 ^ 3] = var7;
      Object[] var14 = var19;
      return String.format(var10004, var14);
   }

   public CommandImpl8() {
      super(Á.Ӿ(":(32;\"$"), RusherhackImpl25.C_0121("\u0012b!tufuk<t!':auj:c k0t"));
      int var10003 = 1;
      String[] var10001 = new String[2];
      var10003 = true;
      var10003 = 3 & 4;
      int var10005 = 1;
      var10001[var10003] = Á.Ӿ("*8#\"+2+>4#");
      var10005 = 3 >> 1;
      var10001[3 >> 1] = RusherhackImpl25.C_0121("8h1r9b");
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
