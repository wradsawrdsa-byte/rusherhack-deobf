package org.rusherhack.client.impl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.class_151;
import net.minecraft.class_1792;
import org.rusherhack.client.api.feature.command.arg.ItemReference;
import org.rusherhack.client.api.utils.registry.ItemRegistry;
import org.rusherhack.core.command.CommandData$ArgumentData;
import org.rusherhack.core.command.argument.parser.IArg;
import org.rusherhack.core.command.exceptions.ArgumentException;
import org.rusherhack.core.command.processing.CommandProcessingSink;

public final class ArgImpl10 implements IArg {
   @Override
   public Object parse(CommandProcessingSink var1, String var2) {
      String var10 = var2;
      String var9 = var10;
      return Ȧ(var1, var9);
   }

   public ItemReference Ȧ(CommandProcessingSink var1, String var2) {
      String var3 = var2;
      class_1792[] var4;
      if ((var4 = ItemRegistry.getItems(var3)).length == 0) {
         throw new ArgumentException("Unknown item: " + var3);
      } else {
         return new ItemReference(var4, var3);
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   @Override
   public List<String> getSuggestions(CommandProcessingSink var1, CommandData$ArgumentData var2, String var3) {
      ArrayList var14 = new ArrayList();
      Ҥ.Ĭ();
      Set var10002 = HashMap.keySet();
      Iterator var12 = Set.iterator();
      Set var6 = var10002;

      label65:
      while (true) {
         Iterator var10003 = Iterator.hasNext();

         label63:
         while (true) {
            if (var10003 != false) {
               var10003 = var12;
               String[] var8 = (String[])Iterator.next();
               int var9 = var8.length;
               String var10004 = 3 >> 2;
               boolean var10006 = true;
               if (var6 == false) {
                  String var10 = var10004;

                  while (true) {
                     if (!(var10004 < var9)) {
                        continue label65;
                     }

                     String var11;
                     var10004 = var11 = var8[var10];
                     String.toLowerCase();
                     boolean var10007 = String.contains(String.toLowerCase());
                     if (var6 != false) {
                        continue label63;
                     }

                     if (var6 == false) {
                        if (var10007) {
                           List.add(var11);
                           if (var6 == false) {
                              continue label65;
                           }
                        }

                        var10++;
                     }
                  }
               }

               if (var10004 == 0) {
                  return var14;
               }
            } else {
               Map.keySet();
               Iterator var13 = Set.iterator();
               if (!Iterator.hasNext()) {
                  return var14;
               }
            }

            do {
               String var7 = (String)Iterator.next();
               boolean var15 = String.contains(String.toLowerCase());
               if (var6 == false) {
                  if (var15) {
                     List.add(var7);
                     if (var6 != false) {
                        return var14;
                     }
                  }
               } else if (var6 != false) {
                  return var14;
               }
            } while (Iterator.hasNext());

            return var14;
         }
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
