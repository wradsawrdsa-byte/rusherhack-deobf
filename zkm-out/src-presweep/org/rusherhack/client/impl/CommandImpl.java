package org.rusherhack.client.impl;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.stream.JsonWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.StringJoiner;
import java.util.concurrent.CopyOnWriteArrayList;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.api.feature.command.FeatureCommand;
import org.rusherhack.client.api.feature.hud.HudElement;
import org.rusherhack.client.api.feature.hud.IHudElement;
import org.rusherhack.client.api.feature.module.IModule;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.client.api.ui.hud.HudHandlerBase;
import org.rusherhack.client.api.ui.panel.PanelBase;
import org.rusherhack.client.api.ui.panel.PanelHandlerBase;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.CommandData;
import org.rusherhack.core.command.CommandManager;
import org.rusherhack.core.command.CommandUtils;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.feature.IFeatureConfigurable;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.interfaces.IReferenceable;
import org.rusherhack.core.logging.ILog;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.IOUtils;

public final class CommandImpl extends Command {
   private static final File ņ = new File(org.rusherhack.client.RusherhackImpl49.ˠ, ElementBase.$("w)} z1:/g*z"));
   private static final long b = 53067697256403L;

   private String ScaledElementBaseImpl(INamed var1) {
      Setting[] var4 = testCommand.Փ();
      INamed var10 = var1;
      if (var10 instanceof IReferenceable) {
         return IReferenceable.getReferenceKey();
      }

      INamed.getName();
      String.toLowerCase();
      String var10003 = ElementBase.$("4");
      String var9 = ElementBase.$("K");
      return String.replace(var10003, var9);
   }

   @CommandExecutor
   private void Rusherhack$38() {
      long var1 = b ^ 40474679959503L;
      CommandImpl var5 = this;
      JsonObject var10 = new JsonObject();
      testCommand.Փ();
      String var10002 = "!u1q";
      String var10004 = ElementBase.$("b f6}*z");
      String var18 = org.rusherhack.client.Rusherhack$74.þ;
      JsonObject.addProperty(var10004, var18);
      ElementBase.$((String)var10);
      Date var75 = Date.from(Instant.now());
      String var19 = Date.toGMTString();
      JsonObject.addProperty((String)var75, var19);
      FeatureManagerImpl var10005 = org.rusherhack.client.RusherhackImpl49.Ū();
      List var9 = FeatureManagerImpl.ListItemContent$3();
      FeatureManagerImpl var3 = var10005;
      JsonObject var8 = new JsonObject();
      Iterator var59 = List.iterator();

      label113:
      while (Iterator.hasNext()) {
         Object var10008 = Iterator.next();

         IModule var7;
         while ((var7 = (IModule)var10008) instanceof Module) {
            Module var6 = (Module)var7;
            int var79 = 6226;
            JsonObject var47 = new JsonObject();
            long var10009 = 8407951862927062653L ^ var1;
            String var81 = "&u1q\"{7m";
            var10008 = var47;
            String var10011 = "p g&f,d1}*z";
            String var10013 = ElementBase.$("+u(q");
            String var20 = Module.getDisplayName();
            JsonObject.addProperty((String)var6, var20);
            var10013 = ElementBase.$(var10013);
            String var21 = Module.getDescription();
            JsonObject.addProperty((String)var6, var21);
            ElementBase.$(var10013);
            ModuleCategory var10015 = Module.getCategory();
            String var22 = ModuleCategory.getName();
            JsonObject.addProperty((String)var10015, var22);
            JsonArray var4 = new JsonArray();
            Module.getSettings();
            List.iterator();
            if (var3 != null) {
               while (Iterator.hasNext()) {
                  Setting var12 = (Setting)Iterator.next();
                  JsonObject var13 = new JsonObject();
                  JsonObject var23 = var13;
                  Ҭ(var12, var23);
                  JsonArray.add((JsonElement)var5);
                  if (var3 == null) {
                     continue label113;
                  }
               }

               String var10019 = ElementBase.$("6q1`,z\"g");
               JsonArray var24 = var4;
               JsonObject.add(var10019, (JsonElement)var24);
               org.rusherhack.client.RusherhackImpl49.ü();
               CommandData var11;
               if ((var11 = CommandManager.getCommandData(Module.getName())) != null) {
                  JsonArray var66 = new JsonArray();
                  boolean var10024 = true;
                  int var25;
                  int var26 = var25 = 2 ^ 3;
                  List var70 = CommandUtils.generateSyntaxList(var11, (var26 != 0), (var25 != 0));
                  List.forEach(var66::add);
                  String var92 = ElementBase.$("&{(y$z!g");
                  JsonArray var27 = var66;
                  JsonObject.add(var92, (JsonElement)var27);
               }

               String var93 = Module.getName();
               JsonObject var28 = var47;
               JsonObject.add(var93, (JsonElement)var28);
               break;
            }
         }
      }

      String var80 = ElementBase.$("y*p0x g");
      JsonObject var29 = var8;
      JsonObject.add(var80, (JsonElement)var29);
      org.rusherhack.client.RusherhackImpl49.ü();
      var9 = CommandManager.getFeatures();
      JsonObject var55 = new JsonObject();
      Iterator var53 = List.iterator();

      label91:
      while (true) {
         Iterator var10012 = Iterator.hasNext();

         label85:
         while (var10012 != false) {
            var10012 = var53;
            AbstractCommand var48;
            if ((var48 = (AbstractCommand)Iterator.next()).equals(var5)) {
               continue label91;
            }

            boolean var83 = var48 instanceof FeatureCommand;
            if (var3 != null) {
               if (var83) {
                  continue label91;
               }

               JsonObject var50 = new JsonObject();
               ElementBase.$("+u(q");
               String var30 = AbstractCommand.getDisplayName();
               JsonObject.addProperty((String)var48, var30);
               JsonArray var64 = new JsonArray();
               String[] var67;
               int var71 = (var67 = AbstractCommand.getAliases()).length;
               JsonArray var10016 = 3 & 4;
               boolean var10018 = true;
               JsonArray var61 = var10016;

               while (var10016 < var71) {
                  String var57 = var67[var61];
                  var61++;
                  var10016 = var64;
                  JsonArray.add(var57);
                  if (var3 == null) {
                     continue label85;
                  }
               }

               String var10017 = "p g&f,d1}*z";
               String var87 = ElementBase.$("u)}$g g");
               JsonArray var31 = var64;
               JsonObject.add(var87, (JsonElement)var31);
               ElementBase.$((String)var50);
               String var32 = AbstractCommand.getDescription();
               JsonObject.addProperty((String)var48, var32);
               org.rusherhack.client.RusherhackImpl49.ü();
               CommandData var68;
               if ((var68 = CommandManager.getCommandData(var48)) != null) {
                  JsonArray var72 = new JsonArray();
                  boolean var10023 = true;
                  int var33;
                  int var34 = var33 = 2 ^ 3;
                  var9 = CommandUtils.generateSyntaxList(var68, (var34 != 0), (var33 != 0));
                  List.forEach(var72::add);
                  String var90 = ElementBase.$("6m+`$l");
                  JsonArray var35 = var72;
                  JsonObject.add(var90, (JsonElement)var35);
               }

               String var91 = AbstractCommand.getName();
               JsonObject var36 = var50;
               JsonObject.add(var91, (JsonElement)var36);
               continue label91;
            }
         }

         String var84 = ElementBase.$("&{(y$z!g");
         JsonObject var37 = var55;
         JsonObject.add(var84, (JsonElement)var37);
         org.rusherhack.client.RusherhackImpl49.C_00DC();
         CopyOnWriteArrayList var54 = HudManagerImpl.K();
         JsonObject var49 = new JsonObject();
         Iterator var51 = CopyOnWriteArrayList.iterator();

         label64:
         while (true) {
            if (!Iterator.hasNext()) {
               String var85 = ElementBase.$("|0p\u0000x y z1g");
               JsonObject var43 = var49;
               JsonObject.add(var85, (JsonElement)var43);
               break;
            }

            IHudElement var65 = (IHudElement)Iterator.next();
            int var86 = 2481;
            JsonObject var69 = new JsonObject();
            long var88 = 7122460535507773349L ^ var1;
            String var89 = "p g&f,d1}*z";
            String var10021 = ElementBase.$("+u(q");
            String var38 = INamed.getDisplayName();
            JsonObject.addProperty((String)var65, var38);
            ElementBase.$(var10021);
            String var39 = IFeature.getDescription();
            JsonObject.addProperty((String)var65, var39);
            JsonArray var73 = new JsonArray();
            if (var3 == null) {
               break;
            }

            IFeatureConfigurable.getSettings();
            Iterator var63 = List.iterator();

            while (Iterator.hasNext()) {
               Setting var58 = (Setting)Iterator.next();
               var55 = new JsonObject();
               JsonObject var40 = var55;
               Ҭ(var58, var40);
               JsonArray.add((JsonElement)var5);
               if (var3 == null) {
                  continue label64;
               }
            }

            String var10026 = ElementBase.$("6q1`,z\"g");
            JsonArray var41 = var73;
            JsonObject.add(var10026, (JsonElement)var41);
            String var10029 = INamed.getName();
            JsonObject var42 = var69;
            JsonObject.add(var10029, (JsonElement)var42);
         }

         try {
            JsonWriter var52 = Gson.newJsonWriter(new FileWriter(ņ));
            JsonWriter var44 = var52;
            Gson.toJson((JsonElement)var10, var44);
            JsonWriter.close();
            return;
         } catch (Exception var46) {
            String var10001 = ElementBase.$("\u0003u,x pe`*4!a(dew)} z14!u1u");
            int var76 = 4 ^ 5;
            Object[] var74 = new Object[4 ^ 5];
            boolean var77 = true;
            int var78 = 5 >> 3;
            boolean var10006 = true;
            var74[var78] = var46;
            Object[] var45 = var74;
            ILog.error(var10001, var45);
            return;
         }
      }
   }

   private void Ҭ(Setting<?> var1, JsonObject var2) {
      long var3;
      Setting[] var5;
      CommandImpl var6;
      String var7;
      Setting var43;
      label81: {
         label84: {
            var3 = b ^ 120664583086285L;
            var5 = testCommand.Փ();
            var6 = this;
            var36 = new JsonObject();
            String var10002 = ElementBase.$("+u(q");
            var43 = var10002;
            String var20 = Setting.getDisplayName();
            JsonObject.addProperty((String)var1, var20);
            var7 = Setting.getDescription();
            if (var5 != null) {
               if (var10002 instanceof EnumSetting) {
                  EnumSetting var8 = (EnumSetting)var1;
                  var7 = "(Enum) " + var7;
                  JsonObject var9 = new JsonObject();
                  JsonArray var10 = new JsonArray();
                  var43 = var8;
                  int var47 = 3 & 5;
                  String[] var11;
                  int var12 = (var11 = EnumSetting.getOptions(true & true)).length;
                  JsonObject var10004 = 5 >> 3;
                  boolean var48 = true;
                  JsonObject var13 = var10004;

                  while (var10004 < var12) {
                     String var14 = var11[var13];
                     JsonObject var15 = new JsonObject();
                     var10004 = var9;
                     String var10007 = ElementBase.$("+u(q");
                     var13++;
                     String var21 = var14;
                     JsonObject.addProperty(var10007, var21);
                     JsonObject var22 = var15;
                     JsonObject.add((String)var15, (JsonElement)var22);
                     if (var5 == null) {
                        break label81;
                     }
                  }

                  JsonArray.add((JsonElement)var9);
                  int var10005 = 30210;
                  long var49 = 5995649148755961623L ^ var3;
                  String var50 = "!q#u0x1B$x0q";
                  String var10010 = ElementBase.$("1m5q");
                  String var23 = ElementBase.$("\u0000z0y");
                  JsonObject.addProperty(var10010, var23);
                  String var10009 = ElementBase.$((String)var36);
                  JsonArray var24 = var10;
                  JsonObject.add(var10009, (JsonElement)var24);
                  ElementBase.$("q+a([5`,{+g");
                  Enum var54 = (Enum)Setting.getDefaultValue();
                  String var25 = Enum.name();
                  JsonObject.addProperty((String)var54, var25);
                  break label84;
               }

               var43 = var1;
               Setting.getValue();
            }

            if (var43 != null) {
               ElementBase.$("1m5q");
               Class var10006 = Setting.getValue().getClass();
               String var26 = Class.getSimpleName();
               JsonObject.addProperty((String)var10006, var26);
            }

            var43 = var1;
         }

         var43 = var43 instanceof NumberSetting;
      }

      label86: {
         if (var5 != null) {
            if (var43 != false) {
               NumberSetting var37 = (NumberSetting)var1;
               ElementBase.$("!q#u0x1B$x0q");
               Number var27 = (Number)Setting.getDefaultValue();
               JsonObject.addProperty((String)var37, var27);
               int var45 = 22954;
               long var51 = 5071644972532713645L ^ var3;
               String var52 = "y$l";
               String var53 = ElementBase.$("y,z");
               Number var28 = NumberSetting.getMinimum();
               JsonObject.addProperty((String)var37, var28);
               ElementBase.$(var53);
               Number var29 = NumberSetting.getMaximum();
               JsonObject.addProperty((String)var37, var29);
               break label86;
            }

            var43 = var1 instanceof BooleanSetting;
         }

         if (var43 != false) {
            BooleanSetting var39 = (BooleanSetting)var1;
            ElementBase.$("!q#u0x1B$x0q");
            Boolean var30 = (Boolean)Setting.getDefaultValue();
            JsonObject.addProperty((String)var39, var30);
         }
      }

      String var44 = ElementBase.$("p g&f,d1}*z");
      String var31 = var7;
      JsonObject.addProperty(var44, var31);
      Object var46 = ElementBase.$("-}!p z");
      if (var5 != null) {
         var46 = var36;
         Boolean var32 = Setting.isHiddenByDefault();
         JsonObject.addProperty((String)var1, var32);
         Setting.getSubSettings();
         if (!List.isEmpty()) {
            JsonArray var38 = new JsonArray();
            Setting.getSubSettings();
            Iterator var40 = List.iterator();

            while (Iterator.hasNext()) {
               Setting var41 = (Setting)Iterator.next();
               JsonObject var42 = new JsonObject();
               if (var5 == null) {
                  return;
               }

               JsonObject var33 = var42;
               Ҭ(var41, var33);
               JsonArray.add((JsonElement)var6);
            }

            String var10012 = ElementBase.$("g0v\u0016q1`,z\"g");
            JsonArray var34 = var38;
            JsonObject.add(var10012, (JsonElement)var34);
         }

         Setting.getName();
      }

      JsonObject var35 = var36;
      JsonObject.add((String)var46, (JsonElement)var35);
   }

   public CommandImpl() {
      testCommand.Փ();
      super(ElementBase.$("p v0s!a(d"), ElementBase.$("p g&f,d1}*z"));
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   @CommandExecutor(subCommand = "language")
   private void à() {
      CommandImpl var6 = this;
      testCommand.Փ();
      File var8;
      IOUtils.createFile(var8 = new File(org.rusherhack.client.RusherhackImpl49.ˠ, ElementBase.$(" zhA\u0016:)u+s")));
      HashMap var7 = new HashMap();
      StringJoiner var45;
      StringJoiner var10002 = var45 = new StringJoiner(ElementBase.$("\u001e"));
      StringJoiner.add(ElementBase.$("f4&u1q\"{7} g"));
      ModuleCategory.getCategories();
      Iterator var5 = List.iterator();
      StringJoiner var3 = var10002;

      Iterator var10025;
      label257:
      while (true) {
         Object var10013;
         if (Iterator.hasNext()) {
            ModuleCategory var4 = (ModuleCategory)Iterator.next();
            ElementBase.$("`gkz$y )`g");
            int var10008 = 1;
            Object[] var10006 = new Object[2];
            var10008 = true;
            var10008 = 3 ^ 3;
            boolean var10010 = true;
            ((Object[])var10008)[var6] = (int)ScaledElementBaseImpl(var4);
            int var10011 = 3 & 5;
            ((Object[])(3 & 5))[var4] = (int)ModuleCategory.getDisplayName();
            Object[] var20 = var10006;
            StringJoiner.add(String.format((String)var10006, var20));
            if (var3 != null) {
               continue;
            }
         } else {
            StringJoiner.add("");
            StringJoiner.add("");
            StringJoiner.add("");
            StringJoiner.add(ElementBase.$("f45u+q)g"));
            org.rusherhack.client.RusherhackImpl49.Է();
            var10013 = C_04A0.getClickGuiHandler();
            PanelHandlerBase.getElements();
            var5 = List.iterator();
         }

         while (true) {
            label262: {
               if (Iterator.hasNext()) {
                  ElementBase var46;
                  ElementBase var10009 = var46 = (ElementBase)Iterator.next();
                  if (var3 != null) {
                     boolean var73 = var10009 instanceof PanelBase;
                     if (var3 == null) {
                        break label262;
                     }

                     if (!var73) {
                        continue;
                     }

                     var10009 = var46;
                  }

                  PanelBase var9 = (PanelBase)var10009;
                  ElementBase.$("`gkz$y )`g");
                  var10013 = true;
                  Object[] var74 = new Object[2];
                  var10013 = true;
                  var10013 = 2 & 5;
                  boolean var10015 = true;
                  ((Object[])var10013)[var9] = PanelBase.getReferenceKey();
                  int var10016 = 3 >> 1;
                  ((Object[])(3 >> 1))[var9] = (int)PanelBase.getDisplayName();
                  Object[] var21 = var74;
                  String var10012 = (String)var74;
                  var10013 = var21;
                  StringJoiner.add(String.format(var10012, var21));
                  if (var3 != null) {
                     continue;
                  }
               }

               org.rusherhack.client.RusherhackImpl49.Է();
               C_04A0.getHudHandler();
               HudHandlerBase.getElements();
               var5 = List.iterator();
               var10013 = Iterator.hasNext();
            }

            for (; var10013 != 0; Iterator.hasNext()) {
               var10013 = var5;
               ElementBase var47;
               ElementBase var10014 = var47 = (ElementBase)Iterator.next();
               if (var3 != null) {
                  boolean var78 = var10014 instanceof PanelBase;
                  if (var3 == null) {
                     break label257;
                  }

                  if (!var78) {
                     continue;
                  }

                  var10014 = var47;
               }

               PanelBase var54 = (PanelBase)var10014;
               ElementBase.$("`gkz$y )`g");
               int var10018 = 1;
               Object[] var79 = new Object[2];
               var10018 = true;
               var10018 = 3 & 4;
               boolean var10020 = true;
               ((Object[])var10018)[var54] = (int)PanelBase.getReferenceKey();
               int var10021 = 5 >> 2;
               ((Object[])(5 >> 2))[var54] = (int)PanelBase.getDisplayName();
               Object[] var22 = var79;
               StringJoiner.add(String.format((String)var79, var22));
               if (var3 == null) {
                  StringJoiner.add("");
                  StringJoiner.add("");
                  StringJoiner.add("");
                  StringJoiner.add(ElementBase.$("7eg&f q+g"));
                  org.rusherhack.client.RusherhackImpl49.Է();
                  C_04A0.Ŧ();
                  var5 = List.iterator();
                  var10025 = Iterator.hasNext();
                  break label257;
               }
            }

            StringJoiner.add("");
            StringJoiner.add("");
            StringJoiner.add("");
            StringJoiner.add(ElementBase.$("7eg&f q+g"));
            org.rusherhack.client.RusherhackImpl49.Է();
            C_04A0.Ŧ();
            var5 = List.iterator();
            Iterator.hasNext();
            break label257;
         }
      }

      while (true) {
         if (var10025 == false) {
            StringJoiner.add("");
            StringJoiner.add("");
            StringJoiner.add("");
            StringJoiner.add(ElementBase.$("7ey*p0x g"));
            org.rusherhack.client.RusherhackImpl49.Ū();
            FeatureManagerImpl.ListItemContent$3();
            var5 = List.iterator();
            break;
         }

         var10025 = var5;
         GlobalsImpl8 var48 = (GlobalsImpl8)Iterator.next();
         ElementBase.$("`gkz$y )`g");
         int var10030 = 1;
         Object[] var10028 = new Object[2];
         var10030 = true;
         var10030 = 2 & 5;
         boolean var10032 = true;
         ((Object[])var10030)[var48] = (int)GlobalsImpl8.getReferenceKey();
         int var10033 = 3 & 5;
         ((Object[])(3 & 5))[var48] = (int)GlobalsImpl8.getDisplayName();
         Object[] var23 = var10028;
         StringJoiner.add(String.format((String)var10028, var23));
         if (var3 == null) {
            break;
         }

         Iterator.hasNext();
      }

      label209:
      while (true) {
         IModule var49;
         String var84;
         while (true) {
            Object var85;
            if (Iterator.hasNext()) {
               var49 = (IModule)Iterator.next();
               var84 = INamed.getName();
               if (var3 == null) {
                  break;
               }

               var85 = String.equalsIgnoreCase(ElementBase.$("p v0s"));
               if (var3 != null) {
                  if (var85 != 0) {
                     continue;
                  }

                  ScaledElementBaseImpl(var49);
                  break;
               }
            } else {
               StringJoiner.add("");
               var85 = StringJoiner.add("");
               StringJoiner.add("");
               StringJoiner.add(ElementBase.$("f4-a!4 x y z1g"));
               org.rusherhack.client.RusherhackImpl49.C_00DC();
               HudManagerImpl.K();
               var5 = CopyOnWriteArrayList.iterator();
               Iterator.hasNext();
            }

            while (var85 != 0) {
               var85 = var5;
               HudElement var50 = (HudElement)Iterator.next();
               String var56 = ScaledElementBaseImpl(var50);
               ElementBase.$("`gkz$y )`g");
               int var10039 = 1;
               Object[] var10037 = new Object[2];
               var10039 = true;
               var10039 = 5 >> 3;
               int var10041 = 1;
               var10037[var10039] = var56;
               var10041 = 3 >> 1;
               ((Object[])(3 >> 1))[var50] = (int)HudElement.getDisplayName();
               Object[] var30 = var10037;
               StringJoiner.add(String.format((String)var10037, var30));
               ElementBase.$("16:!q6w7}5`,{+)`g");
               int var99 = 1;
               Object[] var95 = new Object[2];
               var99 = true;
               var99 = 3 & 4;
               int var10043 = 1;
               var95[var99] = var56;
               var10043 = 2 ^ 3;
               ((Object[])(2 ^ 3))[var50] = (int)HudElement.getDescription();
               Object[] var31 = var95;
               StringJoiner.add(String.format((String)var95, var31));
               HudElement.getSettings();
               Iterator var59 = List.iterator();
               if (var3 == null) {
                  break label209;
               }

               label202:
               while (Iterator.hasNext()) {
                  Object var103 = Iterator.next();

                  while (true) {
                     Setting var61 = (Setting)var103;
                     var103 = var6;
                     String var63 = ScaledElementBaseImpl(var61);
                     ElementBase.$("`gkz$y )`g");
                     int var104 = 1;
                     Object[] var10046 = new Object[2];
                     var104 = true;
                     var104 = 5 >> 3;
                     int var111 = 1;
                     var10046[var104] = var63;
                     var111 = 3 & 5;
                     ((Object[])(3 & 5))[var61] = (int)Setting.getDisplayName();
                     Object[] var32 = var10046;
                     StringJoiner.add(String.format((String)var10046, var32));
                     ElementBase.$("16:!q6w7}5`,{+)`g");
                     int var113 = 1;
                     Object[] var107 = new Object[2];
                     var113 = true;
                     var113 = 3 >> 2;
                     int var120 = 1;
                     var107[var113] = var63;
                     var120 = 2 ^ 3;
                     ((Object[])(2 ^ 3))[var61] = (int)Setting.getDescription();
                     Object[] var33 = var107;
                     StringJoiner.add(String.format((String)var107, var33));
                     Setting.getAllSubSettings();
                     Iterator var65 = List.iterator();

                     while (true) {
                        if (!Iterator.hasNext()) {
                           continue label202;
                        }

                        Setting var67 = (Setting)Iterator.next();
                        String var69 = ScaledElementBaseImpl(var67);
                        ElementBase.$("`gkz$y )`g");
                        int var133 = 1;
                        Object[] var10055 = new Object[2];
                        var133 = true;
                        var133 = 3 ^ 3;
                        int var142 = 1;
                        var10055[var133] = var69;
                        var142 = 2 ^ 3;
                        ((Object[])(2 ^ 3))[var67] = (int)Setting.getDisplayName();
                        Object[] var34 = var10055;
                        StringJoiner.add(String.format((String)var10055, var34));
                        ElementBase.$("16:!q6w7}5`,{+)`g");
                        int var144 = 1;
                        Object[] var136 = new Object[2];
                        var144 = true;
                        var144 = 5 >> 3;
                        int var151 = 1;
                        var136[var144] = var69;
                        var151 = 5 >> 2;
                        ((Object[])(5 >> 2))[var67] = (int)Setting.getDescription();
                        Object[] var35 = var136;
                        StringJoiner.add(String.format((String)var136, var35));
                        if (var3 == null) {
                           break;
                        }

                        if (var3 == null) {
                           continue label202;
                        }
                     }
                  }
               }

               StringJoiner.add("");
               Iterator.hasNext();
            }

            StringJoiner.add("");
            break label209;
         }

         String var55 = var84;
         ElementBase.$("`gkz$y )`g");
         int var10036 = 1;
         Object[] var10034 = new Object[2];
         var10036 = true;
         var10036 = 3 >> 2;
         int var10038 = 1;
         var10034[var10036] = var55;
         var10038 = 2 ^ 3;
         ((Object[])(2 ^ 3))[var49] = (int)INamed.getDisplayName();
         Object[] var24 = var10034;
         StringJoiner.add(String.format((String)var10034, var24));
         ElementBase.$("16:!q6w7}5`,{+)`g");
         int var90 = 1;
         Object[] var88 = new Object[2];
         var90 = true;
         var90 = 3 ^ 3;
         int var10040 = 1;
         var88[var90] = var55;
         var10040 = 3 >> 1;
         ((Object[])(3 >> 1))[var49] = (int)IFeature.getDescription();
         Object[] var25 = var88;
         StringJoiner.add(String.format((String)var88, var25));
         HashMap.putIfAbsent(INamed.getDisplayName(), new ArrayList());
         List var97 = (List)HashMap.get(INamed.getDisplayName());
         List.add(var49);
         IFeatureConfigurable.getSettings();
         Iterator var10 = List.iterator();

         label176:
         while (true) {
            Iterator var10044 = Iterator.hasNext();

            label173:
            while (true) {
               if (var10044 != false) {
                  var10044 = var10;
                  Setting var11 = (Setting)Iterator.next();
                  String var12 = ScaledElementBaseImpl(var11);
                  ElementBase.$("`gkz$y )`g");
                  int var10050 = 1;
                  Object[] var10048 = new Object[2];
                  var10050 = true;
                  var10050 = 5 >> 3;
                  int var10052 = 1;
                  var10048[var10050] = var12;
                  var10052 = 4 ^ 5;
                  ((Object[])(4 ^ 5))[var11] = (int)Setting.getDisplayName();
                  Object[] var26 = var10048;
                  StringJoiner.add(String.format((String)var10048, var26));
                  ElementBase.$("16:!q6w7}5`,{+)`g");
                  int var117 = 1;
                  Object[] var110 = new Object[2];
                  var117 = true;
                  var117 = 5 >> 3;
                  int var10054 = 1;
                  var110[var117] = var12;
                  var10054 = 4 ^ 5;
                  ((Object[])(4 ^ 5))[var11] = (int)Setting.getDescription();
                  Object[] var27 = var110;
                  StringJoiner.add(String.format((String)var110, var27));
                  Setting.getAllSubSettings();
                  Iterator var13 = List.iterator();
                  if (var3 == null) {
                     continue label209;
                  }

                  while (true) {
                     if (!Iterator.hasNext()) {
                        continue label176;
                     }

                     Setting var14 = (Setting)Iterator.next();
                     boolean var124 = var49.equals(s.ConfigManagerImpl);
                     if (var3 == null) {
                        continue label173;
                     }

                     if (var3 != null) {
                        if (var124) {
                           continue label176;
                        }

                        var124 = var49.equals(Module_1AAE58.ÿ);
                     }

                     if (var124 && var3 != null) {
                        continue label176;
                     }

                     String var15 = ScaledElementBaseImpl(var14);
                     ElementBase.$("`gkz$y )`g");
                     int var10059 = 1;
                     Object[] var10057 = new Object[2];
                     var10059 = true;
                     var10059 = 3 & 4;
                     int var10061 = 1;
                     var10057[var10059] = var15;
                     var10061 = 2 ^ 3;
                     ((Object[])(2 ^ 3))[var14] = (int)Setting.getDisplayName();
                     Object[] var28 = var10057;
                     StringJoiner.add(String.format((String)var10057, var28));
                     ElementBase.$("16:!q6w7}5`,{+)`g");
                     int var148 = 1;
                     Object[] var141 = new Object[2];
                     var148 = true;
                     var148 = 3 & 4;
                     int var10063 = 1;
                     var141[var148] = var15;
                     var10063 = 3 >> 1;
                     ((Object[])(3 >> 1))[var14] = (int)Setting.getDescription();
                     Object[] var29 = var141;
                     StringJoiner.add(String.format((String)var141, var29));
                  }
               }

               StringJoiner.add("");
               continue label209;
            }
         }
      }

      StringJoiner.add("");
      StringJoiner.add("");
      StringJoiner.add(ElementBase.$("7ec,z!{2g"));
      org.rusherhack.client.RusherhackImpl49.FileOutput$2();
      Ǳ.getFeatures();
      var5 = Iterable.iterator();

      while (Iterator.hasNext()) {
         Window var51 = (Window)Iterator.next();
         String var57 = ScaledElementBaseImpl(var51);
         ElementBase.$("`gkz$y )`g");
         int var125 = 1;
         Object[] var122 = new Object[2];
         var125 = true;
         var125 = 5 >> 3;
         int var10056 = 1;
         var122[var125] = var57;
         var10056 = 5 >> 2;
         ((Object[])(5 >> 2))[var51] = (int)Window.getDisplayName();
         Object[] var36 = var122;
         StringJoiner.add(String.format((String)var122, var36));
         ElementBase.$("16:!q6w7}5`,{+)`g");
         int var130 = 1;
         Object[] var128 = new Object[2];
         var130 = true;
         var130 = 3 ^ 3;
         int var10058 = 1;
         var128[var130] = var57;
         var10058 = 2 ^ 3;
         ((Object[])(2 ^ 3))[var51] = (int)Window.getDescription();
         Object[] var37 = var128;
         StringJoiner.add(String.format((String)var128, var37));
         Window.getSettings();
         Iterator var60 = List.iterator();

         label142:
         while (Iterator.hasNext()) {
            Object var138 = Iterator.next();

            while (true) {
               Setting var62 = (Setting)var138;
               var138 = var6;
               String var64 = ScaledElementBaseImpl(var62);
               ElementBase.$("`gkz$y )`g");
               int var155 = 1;
               Object[] var153 = new Object[2];
               var155 = true;
               var155 = 2 & 5;
               int var10065 = 1;
               var153[var155] = var64;
               var10065 = 2 ^ 3;
               ((Object[])(2 ^ 3))[var62] = (int)Setting.getDisplayName();
               Object[] var38 = var153;
               StringJoiner.add(String.format((String)var153, var38));
               ElementBase.$("16:!q6w7}5`,{+)`g");
               int var160 = 1;
               Object[] var158 = new Object[2];
               var160 = true;
               var160 = 5 >> 3;
               int var10067 = 1;
               var158[var160] = var64;
               var10067 = 2 ^ 3;
               ((Object[])(2 ^ 3))[var62] = (int)Setting.getDescription();
               Object[] var39 = var158;
               StringJoiner.add(String.format((String)var158, var39));
               Setting.getAllSubSettings();
               Iterator var66 = List.iterator();

               while (true) {
                  if (!Iterator.hasNext()) {
                     continue label142;
                  }

                  Setting var68 = (Setting)Iterator.next();
                  String var70 = ScaledElementBaseImpl(var68);
                  ElementBase.$("`gkz$y )`g");
                  int var10072 = 1;
                  Object[] var10070 = new Object[2];
                  var10072 = true;
                  var10072 = 3 >> 2;
                  int var10074 = 1;
                  var10070[var10072] = var70;
                  var10074 = 5 >> 2;
                  ((Object[])(5 >> 2))[var68] = (int)Setting.getDisplayName();
                  Object[] var40 = var10070;
                  StringJoiner.add(String.format((String)var10070, var40));
                  ElementBase.$("16:!q6w7}5`,{+)`g");
                  int var168 = 1;
                  Object[] var166 = new Object[2];
                  var168 = true;
                  var168 = 2 & 5;
                  int var10076 = 1;
                  var166[var168] = var70;
                  var10076 = 3 >> 1;
                  ((Object[])(3 >> 1))[var68] = (int)Setting.getDescription();
                  Object[] var41 = var166;
                  StringJoiner.add(String.format((String)var166, var41));
                  if (var3 == null) {
                     break;
                  }

                  if (var3 == null) {
                     continue label142;
                  }
               }
            }
         }

         StringJoiner.add("");
      }

      try {
         int var10051 = 3 ^ 3;
         boolean var10053 = true;
         FileWriter var53 = new FileWriter(var8, (var10051 != 0));

         try {
            FileWriter.write(StringJoiner.toString());
         } catch (Throwable var43) {
            Object var10000;
            label116: {
               try {
                  var10000 = var53;
                  FileWriter.close();
               } catch (Throwable var42) {
                  var10000 = var42;
                  break label116;
               }

               if (var3 != null) {
                  throw var43;
               }
            }

            Object var58 = var10000;
            Throwable.addSuppressed((Throwable)var58);
            throw var43;
         }

         FileWriter.close();
      } catch (IOException var44) {
         throw new RuntimeException(var44);
      }
   }

   private static Throwable a(Throwable var0) {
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
