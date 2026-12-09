package org.rusherhack.core.command.argument.parser.impl;

import java.awt.Color;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.rusherhack.core.command.CommandData$ArgumentData;
import org.rusherhack.core.command.argument.parser.IArg;
import org.rusherhack.core.command.exceptions.ArgumentException;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.core.utils.ColorUtils;

public final class ColorArg implements IArg<Color> {
   public Color parse(CommandProcessingSink var1, String var2) {
      int var5 = StringCapturerArg.member_054C();
      String var6 = var2;
      Color var7;
      if ((var7 = ColorUtils.parseColor(var6)) == null) {
         throw new ArgumentException("Invalid color: " + var6);
      } else {
         return var7;
      }
   }

   @Override
   public List<String> getSuggestions(CommandProcessingSink var1, CommandData$ArgumentData var2, String var3) {
      ArrayList var5 = new ArrayList();
      HashMap.keySet();
      Iterator var4 = Set.iterator();

      while (Iterator.hasNext()) {
         String[] var6 = (String[])Iterator.next();
         int var10007 = 2 & 5;
         boolean var10009 = true;
         List.add(var6[var10007]);
      }

      return var5;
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
