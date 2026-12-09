package org.rusherhack.client.impl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.world.entity.EntityType;
import net.minecraft.IdentifierException;
import org.rusherhack.client.api.utils.registry.EntityTypeRegistry;
import org.rusherhack.core.command.CommandData$ArgumentData;
import org.rusherhack.core.command.argument.parser.IArg;
import org.rusherhack.core.command.exceptions.ArgumentException;
import org.rusherhack.core.command.processing.CommandProcessingSink;

public final class ArgImpl implements IArg {
   @Override
   public Object parse(CommandProcessingSink var1, String var2) {
      String var10 = var2;
      String var9 = var10;
      return method_056B(var1, var9);
   }

   public EntityType<?> method_056B(CommandProcessingSink var1, String var2) {
      boolean var5 = field_04A4.C_00E5();
      String var6 = var2;
      EntityType[] var7;
      if ((var7 = EntityTypeRegistry.getEntityTypes(var6)).length == 0) {
         throw new ArgumentException("Unknown block: " + var6);
      }

      int var10001 = 3 & 4;
      boolean var10003 = true;
      return var7[var10001];
   }

   @Override
   public List<String> getSuggestions(CommandProcessingSink var1, CommandData$ArgumentData var2, String var3) {
      boolean var10000 = field_04A4.C_00E5();
      ArrayList var9 = new ArrayList();
      boolean var6 = var10000;
      Map.keySet();
      Iterator var8 = Set.iterator();

      while (Iterator.hasNext()) {
         String var7 = (String)Iterator.next();
         boolean var10006 = String.contains(String.toLowerCase());
         if (var6) {
            if (!var10006) {
               continue;
            }

            List.add(var7);
         }

         if (!var6) {
            break;
         }
      }

      return var9;
   }

   private static IdentifierException keyCodec(IdentifierException var0) {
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
