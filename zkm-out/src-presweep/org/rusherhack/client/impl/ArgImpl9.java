package org.rusherhack.client.impl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.command.FeatureCommand;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.core.bind.BindManagerBase;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.CommandData;
import org.rusherhack.core.command.CommandData$ArgumentData;
import org.rusherhack.core.command.argument.parser.IArg;
import org.rusherhack.core.command.exceptions.ArgumentException;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.core.command.processing.CommandProcessingSink$MethodProcessor;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.feature.IFeatureConfigurable;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.setting.NullSetting;
import org.rusherhack.core.setting.Setting;

public final class ArgImpl9 implements IArg {
   private static final Map e = new HashMap(13);

   private IFeatureConfigurable IRusherhack2(CommandProcessingSink var1) {
      boolean var4 = Ҥ.C_00E5();
      CommandProcessingSink.getCommandData();
      AbstractCommand var8;
      AbstractCommand var10002 = var8 = CommandData.getCommand();
      if (var4) {
         if (!(var10002 instanceof FeatureCommand)) {
            IFeatureConfigurable var11 = null;
            CommandProcessingSink.getCurrentEntry();
            CommandProcessingSink$MethodProcessor.getParsedArguments();
            LinkedHashMap.entrySet();
            Iterator var10 = Set.iterator();

            while (Iterator.hasNext()) {
               Object var10010;
               label57: {
                  var9 = (Entry)Iterator.next();
                  CommandData$ArgumentData var7 = (CommandData$ArgumentData)Entry.getKey();
                  var10010 = CommandData$ArgumentData.type().equals(IFeature.class);
                  label44:
                  if (var4) {
                     if (var10010 == 0) {
                        var10010 = var7;
                        boolean var10011 = CommandData$ArgumentData.type().equals(IFeatureConfigurable.class);
                        if (!var4) {
                           break label44;
                        }

                        if (!var10011) {
                           continue;
                        }
                     }

                     var10010 = var9;
                     Object var12 = var9 = Entry.getValue();
                     if (!var4) {
                        break label57;
                     }

                     var12 = var12 instanceof IFeatureConfigurable;
                  }

                  if (var10010 == 0) {
                     continue;
                  }

                  var10010 = var9;
               }

               var11 = (IFeatureConfigurable)var10010;
               if (!var4) {
                  break;
               }
            }

            return var11;
         }

         var10002 = var8;
      }

      FeatureCommand var6 = (FeatureCommand)var10002;
      return FeatureCommand.getFeature();
   }

   @Override
   public Object parse(CommandProcessingSink var1, String var2) {
      String var10 = var2;
      String var9 = var10;
      return ɬ(var1, var9);
   }

   @Override
   public List<String> getSuggestions(CommandProcessingSink var1, CommandData$ArgumentData var2, String var3) {
      boolean var10000 = Ҥ.Ĭ();
      ArrayList var19 = new ArrayList();
      boolean var6 = var10000;
      IFeatureConfigurable var17;
      IFeatureConfigurable var10001 = var17 = IRusherhack2(var1);
      if (!var6) {
         if (var10001 == null) {
            return var19;
         }

         String.toLowerCase();
         String var10003 = ElementBase.$(".");
         String var13 = BindManagerBase.$("U");
         String.replace(var10003, var13);
         String var10004 = ElementBase.$("4");
         String var14 = BindManagerBase.$("$");
         var3 = String.replace(var10004, var14);
      }

      IFeatureConfigurable.getSettings();
      Iterator var18 = List.iterator();

      label80:
      while (true) {
         Iterator var20 = Iterator.hasNext();

         while (var20 != false) {
            label90: {
               var20 = var18;
               Setting var10005 = (var15 = (Setting)Iterator.next()) instanceof NullSetting;
               if (!var6) {
                  if (var10005 != false) {
                     break label90;
                  }

                  var10005 = var15;
                  Setting.getName();
                  String.toLowerCase();
                  String.contains(var3);
               }

               if (!var6 && var10005 != false) {
                  List.add(Setting.getName());
               }
            }

            CommandImpl16(var15);
            Iterator var16 = List.iterator();

            while (true) {
               Iterator var10008 = Iterator.hasNext();

               Setting var8;
               Setting var10009;
               do {
                  if (var10008 == false) {
                     continue label80;
                  }

                  var10008 = var16;
                  var10009 = (var8 = (Setting)Iterator.next()) instanceof NullSetting;
               } while (var6);

               if (var6) {
                  break;
               }

               if (!var6) {
                  if (var10009 != false) {
                     continue;
                  }

                  var10009 = var8;
                  Setting.getFullName();
                  String.toLowerCase();
                  String.contains(var3);
               }

               if (!var6) {
                  if (var10009 == false) {
                     continue;
                  }

                  List.add(Setting.getFullName());
               }

               if (var6) {
                  return var19;
               }
            }
         }

         return var19;
      }
   }

   private List<Setting<?>> CommandImpl16(Setting<?> var1) {
      ArrayList var6 = new ArrayList();
      Setting.getSubSettings();
      Iterator var7 = List.iterator();

      while (Iterator.hasNext()) {
         Setting var5 = (Setting)Iterator.next();
         List.add(var5);
         List.addAll(CommandImpl16(var5));
      }

      return var6;
   }

   public Setting<?> ɬ(CommandProcessingSink var1, String var2) {
      boolean var5 = Ҥ.C_00E5();
      CommandProcessingSink var12 = var1;
      IFeatureConfigurable var13;
      if ((var13 = IRusherhack2(var12)) == null) {
         throw new ArgumentException(ElementBase.$("A+\u007f+{2zew*z1q=`"));
      }

      Setting var6;
      if ((var6 = IFeatureConfigurable.getSetting(var2)) != null) {
         return var6;
      }

      ArgumentException var10003 = new ArgumentException();
      String var10004 = BindManagerBase.$("('\u000f6\u0012,\u001cb^1[,\u00146[$\u00147\u0015&[$\u00140[$\u001e#\u000f7\t'[g\b");
      int var10007 = 1;
      Object[] var10005 = new Object[2];
      var10007 = true;
      var10007 = 3 & 4;
      int var10009 = 1;
      var10005[var10007] = var2;
      var10009 = 5 >> 2;
      ((Object[])(5 >> 2))[var13] = (int)INamed.getName();
      Object[] var11 = var10005;
      this(String.format((String)var10005, var11));
      throw var10003;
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
