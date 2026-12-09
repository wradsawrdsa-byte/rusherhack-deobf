package org.rusherhack.client.impl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import net.minecraft.class_151;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.hud.IHudElement;
import org.rusherhack.client.api.feature.module.IModule;
import org.rusherhack.core.bind.BindManagerBase;
import org.rusherhack.core.command.CommandData$ArgumentData;
import org.rusherhack.core.command.argument.parser.IArg;
import org.rusherhack.core.command.exceptions.ArgumentException;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.feature.IFeatureManager;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.setting.Setting;

public final class ArgImpl15 implements IArg {
   @Override
   public Object parse(CommandProcessingSink var1, String var2) {
      String var10 = var2;
      String var9 = var10;
      return C_0203(var1, var9);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   @Override
   public List<String> getSuggestions(CommandProcessingSink var1, CommandData$ArgumentData var2, String var3) {
      boolean var10000 = Ҥ.Ĭ();
      ArrayList var14 = new ArrayList();
      boolean var6 = var10000;
      RusherHackAPI.getModuleManager();
      IFeatureManager.getFeatures();
      Iterator var15 = Iterable.iterator();

      label177:
      while (true) {
         Iterator var10003 = Iterator.hasNext();

         label175:
         while (true) {
            String[] var7;
            int var8;
            Object var11;
            Object var10005;
            if (var10003 != false) {
               var10003 = var15;
               IModule var10004 = (IModule)Iterator.next();
               var8 = (var7 = INamed.getAliases()).length;
               var10005 = 3 >> 2;
               boolean var10007 = true;
               if (!var6) {
                  var11 = var10005;

                  while (true) {
                     if (var10005 >= var8) {
                        continue label177;
                     }

                     String var10;
                     var10005 = var10 = var7[var11];
                     String.toLowerCase();
                     boolean var10008 = String.contains(String.toLowerCase());
                     if (var6) {
                        continue label175;
                     }

                     if (!var6) {
                        if (var10008) {
                           List.add(var10);
                           if (!var6) {
                              continue label177;
                           }
                        }

                        var11++;
                     }
                  }
               }

               var11 = (String)var10005;
            } else {
               RusherHackAPI.getHudManager();
               IFeatureManager.getFeatures();
               var15 = Iterable.iterator();
               var10005 = var15;
               Iterator var10006 = Iterator.hasNext();

               label171:
               while (true) {
                  if (var10006 == false) {
                     RusherHackAPI.getWindowManager();
                     IFeatureManager.getFeatures();
                     var15 = Iterable.iterator();
                     if (!Iterator.hasNext()) {
                        if (Setting.ԉ()) {
                           Ҥ.Game$5(!var6);
                        }

                        return var14;
                     }

                     IFeature var23 = (IFeature)Iterator.next();
                     var8 = (var7 = INamed.getAliases()).length;
                     Object var26 = 3 & 4;
                     boolean var10013 = true;
                     var11 = (String)var26;
                     break;
                  }

                  var10006 = var15;
                  IHudElement var18 = (IHudElement)Iterator.next();
                  var8 = (var7 = INamed.getAliases()).length;
                  String var20 = 3 >> 2;
                  boolean var10010 = true;
                  if (var6) {
                     var11 = var20;
                     break;
                  }

                  var11 = var20;

                  while (var20 < var8) {
                     String var16;
                     var20 = var16 = var7[var11];
                     String.toLowerCase();
                     boolean var10011 = String.contains(String.toLowerCase());
                     if (var6) {
                        continue label171;
                     }

                     if (!var6) {
                        if (var10011) {
                           List.add(var16);
                           if (!var6) {
                              Iterator.hasNext();
                              continue label171;
                           }

                           var11++;
                        } else {
                           var11++;
                        }
                     }
                  }

                  Iterator.hasNext();
               }
            }

            while (true) {
               while (var10005 >= var8) {
                  var10005 = var15;
                  if (!Iterator.hasNext()) {
                     if (Setting.ԉ()) {
                        Ҥ.Game$5(!var6);
                     }

                     return var14;
                  }

                  IFeature var19 = (IFeature)Iterator.next();
                  var8 = (var7 = INamed.getAliases()).length;
                  Object var21 = 3 & 4;
                  boolean var24 = true;
                  var11 = (String)var21;
               }

               String var17;
               var10005 = var17 = var7[var11];
               String.toLowerCase();
               boolean var22 = String.contains(String.toLowerCase());
               if (!var6) {
                  if (!var6) {
                     if (var22) {
                        List.add(var17);
                        if (var6) {
                           var11++;
                        } else {
                           if (!Iterator.hasNext()) {
                              if (Setting.ԉ()) {
                                 Ҥ.Game$5(!var6);
                              }

                              return var14;
                           }

                           IFeature var27 = (IFeature)Iterator.next();
                           var8 = (var7 = INamed.getAliases()).length;
                           Object var10012 = 3 & 4;
                           boolean var10014 = true;
                           var11 = (String)var10012;
                        }
                     } else {
                        var11++;
                     }
                  }
               } else {
                  if (!var22) {
                     if (Setting.ԉ()) {
                        Ҥ.Game$5(!var6);
                     }

                     return var14;
                  }

                  IFeature var10009 = (IFeature)Iterator.next();
                  var8 = (var7 = INamed.getAliases()).length;
                  Object var25 = 3 & 4;
                  boolean var28 = true;
                  var11 = (String)var25;
               }
            }
         }
      }
   }

   public IFeature C_0203(CommandProcessingSink var1, String var2) {
      boolean var5 = Ҥ.Ĭ();
      RusherHackAPI.getModuleManager();
      Optional var11 = IFeatureManager.getFeature(var2);
      IFeatureManager var10002 = Optional.isPresent();
      if (!var5) {
         if (var10002 != false) {
            return (IFeature)Optional.get();
         }

         var10002 = RusherHackAPI.getHudManager();
         Optional var12 = IFeatureManager.getFeature(var2);
         Optional.isPresent();
      }

      if (!var5) {
         if (var10002 != false) {
            return (IFeature)Optional.get();
         }

         var10002 = RusherHackAPI.getWindowManager();
         Optional var13 = IFeatureManager.getFeature(var2);
         Optional.isPresent();
      }

      if (!var5) {
         if (var10002 != false) {
            return (IFeature)Optional.get();
         }

         var10002 = RusherHackAPI.getCommandManager();
         Optional var14;
         Optional var10003 = var14 = IFeatureManager.getFeature(var2);
         if (var5) {
            return (IFeature)var10003;
         }

         Optional.isPresent();
      }

      if (var10002 == false) {
         String var10004 = BindManagerBase.$("\u0004\u001e#\u000f7\t'[`^1Yb\u0015-\u000fb\u001d-\u000e,\u001f");
         int var10007 = 3 >> 1;
         Object[] var10005 = new Object[3 >> 1];
         int var15 = 1;
         var15 = 3 ^ 3;
         boolean var10009 = true;
         var10005[var15] = var2;
         Object[] var10 = var10005;
         throw new ArgumentException(String.format(var10004, var10));
      } else {
         return (IFeature)Optional.get();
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
