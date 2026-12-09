package org.rusherhack.client.impl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Stream;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.HolderLookup.RegistryLookup;
import org.rusherhack.client.api.feature.command.arg.EnchantReference;
import org.rusherhack.client.api.ui.window.context.ContextAction;
import org.rusherhack.core.command.CommandData$ArgumentData;
import org.rusherhack.core.command.argument.parser.IArg;
import org.rusherhack.core.command.exceptions.ArgumentException;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Pair;

public final class ArgImpl2 implements IArg {
   private static final Map e = new HashMap(13);

   public EnchantReference member_0397(CommandProcessingSink var1, String var2) {
      boolean var5;
      String var17;
      label59: {
         var5 = field_04A4.C_00E5();
         var13 = var2;
         var17 = ContextAction.$("L");
         if (var5) {
            if (!String.contains(var17)) {
               var17 = var13;
               break label59;
            }

            var17 = var13;
            Pair.$("\u0014");
         }

         String[] var16 = String.split(var17);
         int var10002 = 2 & 5;
         boolean var10004 = true;
         var17 = var16[var10002];
      }

      label53: {
         var15 = var17;
         var17 = var13;
         if (var5) {
            if (String.contains(ContextAction.$("L"))) {
               String[] var10003 = String.split(Pair.$("\u0014"));
               int var10006 = 3 >> 1;
               String var22 = var10003[3 >> 1];
               break label53;
            }

            String var20 = "A";
         }

         var17 = ContextAction.$(var13);
      }

      String var6 = var17;
      if (org.rusherhack.client.GlobalsImpl14.Module_DC0F83() == null) {
         throw new ArgumentException(Pair.$("\rG+A)G<D-G<\t:L/@;]:Ph@;\t&\\$E"));
      }

      ResourceKey var19 = Registries.ENCHANTMENT;
      Identifier var11 = Identifier.tryParse(var15);
      ResourceKey var14;
      org.rusherhack.client.GlobalsImpl14.ColorSetting$9(var14 = ResourceKey.a(var19, var11));
      if (Optional.isEmpty()) {
         throw new ArgumentException("Unknown enchantment: " + var15);
      }

      EnchantReference var21;
      try {
         var21 = new EnchantReference(var14, Integer.parseInt(var6));
      } catch (NumberFormatException var12) {
         throw new ArgumentException("Invalid level: " + var6);
      }

      if (!var5) {
         Setting.member_01EC(!Setting.member_0509());
      }

      return var21;
   }

   @Override
   public List<String> getSuggestions(CommandProcessingSink var1, CommandData$ArgumentData var2, String var3) {
      boolean var10000 = field_04A4.member_012C();
      ArrayList var8 = new ArrayList();
      boolean var6 = var10000;
      class_7226 var9 = org.rusherhack.client.GlobalsImpl14.Module_DC0F83();
      if (!var6) {
         if (var9 == null) {
            return var8;
         }

         org.rusherhack.client.GlobalsImpl14.Module_DC0F83();
      }

      class_7226.listElementIds();
      String var7 = var3;
      Stream.filter(var1x -> lambda$getSuggestions$0(var7, (ResourceKey)var1x));
      Stream.map(var0 -> {
         ResourceKey.identifier();
         return Identifier.toString();
      });
      Stream.forEach(var8::add);
      return var8;
   }

   @Override
   public Object parse(CommandProcessingSink var1, String var2) {
      String var10 = var2;
      String var9 = var10;
      return member_0397(var1, var9);
   }

   private static RuntimeException keyCodec(RuntimeException var0) {
      return var0;
   }

   private static String keyCodec(byte[] var0) {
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
