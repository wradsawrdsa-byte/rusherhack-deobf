package org.rusherhack.core.command.argument.parser.impl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.class_151;
import org.rusherhack.core.command.CommandData$ArgumentData;
import org.rusherhack.core.command.CommandData$MethodData;
import org.rusherhack.core.command.argument.parser.IArg;
import org.rusherhack.core.command.exceptions.ArgumentException;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.core.command.processing.CommandProcessingSink$MethodProcessor;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.StringUtils;

public final class EnumArg<T extends Enum<T>> implements IArg<T> {
   private static final Map e = new HashMap(13);

   public T parse(CommandProcessingSink var1, String var2) {
      int var5 = StringCapturerArg.BooleanSetting$8();
      CommandProcessingSink.getCurrentEntry();
      CommandProcessingSink$MethodProcessor.getMethodData();
      CommandData$MethodData.arguments();
      CommandProcessingSink.getCurrentEntry();
      CommandProcessingSink$MethodProcessor.getParsedArguments();
      CommandData$ArgumentData var10007 = (CommandData$ArgumentData)List.get(LinkedHashMap.size());
      Class var10 = CommandData$ArgumentData.type();
      if (var5 == 0 && !Class.isEnum()) {
         ArgumentException var10010 = new ArgumentException();
         this("Invalid enum type: " + Class.getSimpleName());
         throw var10010;
      }

      Enum[] var11;
      int var7 = (var11 = (Enum[])Class.getEnumConstants()).length;
      Enum var10009 = 3 ^ 3;
      boolean var10011 = true;
      Enum var6 = var10009;

      Enum var8;
      while (true) {
         if (!(var10009 < var7)) {
            throw new ArgumentException("Could not find enum constant: " + var2);
         }

         var10009 = var8 = var11[var6];
         String var9 = Enum.name();
         String var12 = String.equalsIgnoreCase(var2);
         if (var5 == 0) {
            if (var12 != false) {
               break;
            }

            var12 = StringUtils.toTitleCase(var9);
            String.equalsIgnoreCase(var2);
         }

         if (var5 == 0) {
            if (var12 != false) {
               break;
            }

            var6++;
         }
      }

      if (var5 != 0) {
         Setting.Ǭ(!Setting.ԉ());
      }

      return (T)var8;
   }

   @Override
   public List<String> getSuggestions(CommandProcessingSink var1, CommandData$ArgumentData var2, String var3) {
      int var10000 = StringCapturerArg.Ռ();
      ArrayList var11 = new ArrayList();
      int var6 = var10000;
      Class var9 = CommandData$ArgumentData.type();
      if (var6 == 0 || Class.isEnum()) {
         Enum[] var10;
         int var12 = (var10 = (Enum[])Class.getEnumConstants()).length;
         ArrayList var10002 = 2 & 5;
         boolean var10004 = true;
         ArrayList var7 = var10002;

         while (var10002 < var12) {
            Enum var8 = var10[var7];
            var10002 = var11;
            if (var6 == 0) {
               return var11;
            }

            var7++;
            ArrayList.add(StringUtils.toTitleCase(Enum.name()));
         }
      }

      return var11;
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
