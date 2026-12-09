package org.rusherhack.client.impl;

import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.objects.ObjectCollection;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.class_151;
import org.rusherhack.client.api.bind.key.GLFWConstants;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.bind.key.IKey;
import org.rusherhack.core.bind.key.NullKey;
import org.rusherhack.core.command.CommandData$ArgumentData;
import org.rusherhack.core.command.argument.parser.IArg;
import org.rusherhack.core.command.exceptions.ArgumentException;
import org.rusherhack.core.command.processing.CommandProcessingSink;

public final class ArgImpl5 implements IArg {
   private static final Map e = new HashMap(13);

   public IKey Module_BA5656(CommandProcessingSink var1, String var2) {
      boolean var5 = Ҥ.Ĭ();
      String var6 = var2;
      if (!var5 && String.equalsIgnoreCase(Animation.$(",R,X"))) {
         return NullKey.INSTANCE;
      }

      IKey var7;
      IKey var10000 = var7 = GLFWConstants.fromLabel(var6);
      if (!var5) {
         if (var10000 instanceof NullKey) {
            throw new ArgumentException("Unknown key: " + var6);
         }

         var10000 = var7;
      }

      return var10000;
   }

   @Override
   public List<String> getSuggestions(CommandProcessingSink var1, CommandData$ArgumentData var2, String var3) {
      boolean var10000 = Ҥ.Ĭ();
      ArrayList var12 = new ArrayList();
      boolean var6 = var10000;
      ArrayList var10001 = String.isBlank();
      if (!var6) {
         if (var10001 == false) {
            Int2ObjectMap.values();
            ObjectIterator var13 = ObjectCollection.iterator();

            label62:
            while (true) {
               ObjectIterator var10004 = Iterator.hasNext();

               label60:
               while (var10004 != false) {
                  var10004 = var13;
                  String[] var7 = (String[])Iterator.next();
                  int var8 = var7.length;
                  ArrayList var10005 = 2 & 5;
                  boolean var10007 = true;

                  while (true) {
                     ArrayList var9 = var10005;

                     while (true) {
                        if (!(var10005 < var8)) {
                           continue label62;
                        }

                        String var10 = var7[var9];
                        var10005 = var12;
                        var9++;
                        List.add("KEY_" + var10);
                        if (var6) {
                           break;
                        }

                        if (var6) {
                           continue label60;
                        }
                     }
                  }
               }

               Int2ObjectMap.values();
               ObjectIterator var14 = ObjectCollection.iterator();

               label45:
               while (true) {
                  ObjectIterator var19 = Iterator.hasNext();

                  label43:
                  while (var19 != false) {
                     var19 = var14;
                     String[] var15 = (String[])Iterator.next();
                     int var16 = var15.length;
                     ArrayList var10008 = 2 & 5;
                     boolean var10010 = true;

                     while (true) {
                        ArrayList var17 = var10008;

                        while (true) {
                           if (!(var10008 < var16)) {
                              continue label45;
                           }

                           String var18 = var15[var17];
                           var10008 = var12;
                           var17++;
                           List.add("MOUSE_" + var18);
                           if (var6) {
                              break;
                           }

                           if (var6) {
                              continue label43;
                           }
                        }
                     }
                  }

                  String var11 = var3;
                  List.removeIf(var1x -> lambda$getSuggestions$0(var11, (String)var1x));
                  return var12;
               }
            }
         }

         var10001 = var12;
         List.add("KEY");
      }

      List.add("MOUSE");
      return var10001;
   }

   @Override
   public Object parse(CommandProcessingSink var1, String var2) {
      String var10 = var2;
      String var9 = var10;
      return Module_BA5656(var1, var9);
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
