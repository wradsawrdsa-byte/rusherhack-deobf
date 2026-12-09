package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.StringJoiner;
import net.minecraft.class_124;
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.api.feature.command.arg.EnchantReference;
import org.rusherhack.client.api.feature.hud.HudElement;
import org.rusherhack.client.api.feature.module.IModule;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.CommandData;
import org.rusherhack.core.command.CommandManager;
import org.rusherhack.core.command.CommandUtils;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.utils.StringUtils;

public final class helpCommand extends Command {
   private static final Map g = new HashMap(13);

   public helpCommand() {
      super(EnchantReference.$("Y']2"), StringUtils.$("79\u000b&\u0017q\u0005q\b8\u0017%D>\u0002q\u0005=\bq\u0007>\t<\u0005?\u0000\""));
   }

   @Override
   public boolean isHidden() {
      int var10002 = 2 ^ 3;
      return true ^ true;
   }

   @CommandExecutor
   @CommandExecutor$Argument("feature")
   private String RotationManagerImpl(IFeature var1) {
      String var4;
      label53: {
         String var10000 = Rusherhack$130.ɖ();
         String var13 = "";
         var4 = var10000;
         boolean var20 = var1 instanceof AbstractCommand;
         if (var4 != null) {
            if (var20) {
               String var16 = EnchantReference.$("\u0001^/\\#_&\u000bb");
               break label53;
            }

            var20 = var1 instanceof IModule;
         }

         if (var4 != null) {
            if (var20) {
               String var15 = StringUtils.$(")>\u0000$\b4^q");
               break label53;
            }

            var20 = var1 instanceof HudElement;
         }

         if (var20) {
            String var14 = EnchantReference.$("\nD&\u0011\u0007]'\\'_6\u000bb");
         }
      }

      String var17 = var1 + INamed.getName();
      String var10002 = var1 + "\nDescription: " + IFeature.getDescription();
      if (var4 != null) {
         Object var18 = var10002;
         if (var1 instanceof AbstractCommand) {
            var18 = var18 + "\nUsage: ";
            var10002 = org.rusherhack.client.RusherhackImpl49.EventCancellable$4;
            org.rusherhack.client.RusherhackImpl49.ü();
            CommandData var10004 = CommandManager.getCommandData((AbstractCommand)var1);
            boolean var10006 = true;
            int var11;
            int var12 = var11 = 5 >> 2;
            CommandUtils.generateSyntaxList(var10004, (var12 != 0), (var11 != 0));
            Iterator var19 = List.iterator();

            while (Iterator.hasNext()) {
               String var6 = (String)Iterator.next();
               String var10007 = var18 + "\n" + var6;
               if (var4 == null) {
                  return var10002;
               }

               var18 = var10007;
            }
         }

         var10002 = (String)var18;
      }

      return var10002;
   }

   @CommandExecutor
   private String J() {
      Ӹ var12 = org.rusherhack.client.RusherhackImpl49.ü();
      StringJoiner var4 = new StringJoiner(EnchantReference.$("\u001db"));
      int var10001 = 3 ^ 3;
      boolean var10003 = true;
      int var5 = var10001;
      CommandManager.getFeatures();
      Iterator var13 = List.iterator();

      while (Iterator.hasNext()) {
         AbstractCommand var6 = (AbstractCommand)Iterator.next();
         if (!AbstractCommand.isHidden()) {
            String.valueOf(class_124.field_1060);
            Object var10009 = AbstractCommand.getName();
            var5++;
            StringJoiner.add(var6 + var10009 + class_124.field_1070);
         }
      }

      String var10004 = StringUtils.$("\u0012\u000b<\t0\n5\u0017q\u001ft\u0017,^qA\"");
      int var10007 = 1;
      Object[] var10005 = new Object[2];
      var10007 = true;
      var10007 = 3 >> 2;
      int var16 = 1;
      var10005[var10007] = var5;
      var16 = 4 ^ 5;
      var10005[4 ^ 5] = var4;
      Object[] var11 = var10005;
      return String.format(var10004, var11);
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
