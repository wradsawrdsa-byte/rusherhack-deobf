package org.rusherhack.client.impl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.class_151;
import org.rusherhack.core.command.CommandData$ArgumentData;
import org.rusherhack.core.command.argument.parser.IArg;
import org.rusherhack.core.command.exceptions.ArgumentException;
import org.rusherhack.core.command.processing.CommandProcessingSink;

public final class ArgImpl7 implements IArg {
   @Override
   public List<String> getSuggestions(CommandProcessingSink var1, CommandData$ArgumentData var2, String var3) {
      boolean var10000 = Ҥ.Ĭ();
      ArrayList var9 = new ArrayList();
      boolean var6 = var10000;
      org.rusherhack.client.RusherhackImpl49.C_0450();
      RusherhackImpl38.Game$7();
      Iterator var8 = List.iterator();

      while (Iterator.hasNext()) {
         JsonSerializableImpl2 var7 = (JsonSerializableImpl2)Iterator.next();
         JsonSerializableImpl2.getName();
         String.toLowerCase();
         boolean var10009 = String.contains(String.toLowerCase());
         if (!var6) {
            if (!var10009) {
               continue;
            }

            List.add(JsonSerializableImpl2.getName());
         }

         if (var6) {
            break;
         }
      }

      return var9;
   }

   @Override
   public Object parse(CommandProcessingSink var1, String var2) {
      String var10 = var2;
      String var9 = var10;
      return Module_C1821F(var1, var9);
   }

   public JsonSerializableImpl2 Module_C1821F(CommandProcessingSink var1, String var2) {
      boolean var5 = Ҥ.Ĭ();
      String var6 = var2;
      org.rusherhack.client.RusherhackImpl49.C_0450();
      JsonSerializableImpl2 var7;
      if ((var7 = RusherhackImpl38.Rusherhack$90(var6)) == null) {
         throw new ArgumentException("Unknown macro: " + var6);
      } else {
         return var7;
      }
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
