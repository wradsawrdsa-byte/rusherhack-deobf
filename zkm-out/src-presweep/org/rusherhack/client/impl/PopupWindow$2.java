package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Predicate;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_746;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.feature.window.PopupWindow;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.system.waypoint.Waypoint;
import org.rusherhack.client.api.ui.window.content.ComboContent;
import org.rusherhack.client.api.ui.window.content.PaddingContent;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.content.component.ButtonComponent;
import org.rusherhack.client.api.ui.window.content.component.ComboBoxComponent;
import org.rusherhack.client.api.ui.window.content.component.TextComponent;
import org.rusherhack.client.api.ui.window.content.component.TextFieldComponent;
import org.rusherhack.client.api.utils.objects.Dimension;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.MathUtils;
import org.rusherhack.core.utils.Version;

public final class PopupWindow$2 extends PopupWindow {
   private static final Map j = new HashMap(13);

   public PopupWindow$2(Window var1, @Nullable Waypoint var2) {
      boolean var5 = ResizeableWindowImpl3.Σ();
      Window var29 = var1;
      var1 = this;
      String var10001;
      Window var10002;
      if (var2 != null) {
         var10001 = "Edit " + var2.getName();
         var10002 = var29;
      } else {
         var10001 = MathUtils.$("RCk\u0006KGeVsOrR");
         var10002 = var29;
      }

      this(var10001, var10002, 150.0, 120.0);
      ComboContent var30 = new ComboContent(var1);
      TextFieldComponent var8 = new TextFieldComponent(var1, 100.0);
      ComboContent.addContent(new TextComponent(var1, Version.$("6\f\u0015\bBM")));
      ComboContent.addContent(var30);
      PopupWindow.addContent(var30);
      ComboContent var31 = new ComboContent(var1);
      TextFieldComponent var7;
      TextFieldComponent var10006 = var7 = new TextFieldComponent(var1, 100.0);
      ComboContent.addContent(new TextComponent(var1, MathUtils.$("OCnPyT&\u0006")));
      ComboContent.addContent(var31);
      PopupWindow.addContent(var10006);
      Predicate var32 = var0 -> {
         boolean var3 = ResizeableWindowImpl3.Σ();
         boolean var10001x = Character.isDigit(Character.charValue());
         if (var3) {
            if (!var10001x) {
               int var10002x = Character.charValue();
               boolean var10005 = true;
               if (!var3) {
                  return (boolean)var0;
               }

               if (var10002x != 46) {
                  char var10003 = Character.charValue();
                  int var10004 = 45;
                  boolean var10006x = true;
                  if (!var3) {
                     return (var10003 != 0);
                  }

                  if (var10003 != '-') {
                     boolean var5x = true;
                     return false;
                  }
               }
            }

            boolean var4 = true;
            return true;
         } else {
            return var10001x;
         }
      };
      ComboContent var6 = new ComboContent(var1);
      TextFieldComponent var9 = new TextFieldComponent(var1, 100.0);
      TextFieldComponent.setCharacterFilter(var32);
      ComboContent.addContent(new TextComponent(var1, Version.$("5BM")));
      ComboContent.addContent(var6);
      PopupWindow.addContent(var6);
      var6 = new ComboContent(var1);
      TextFieldComponent var10 = new TextFieldComponent(var1, 100.0);
      TextFieldComponent.setCharacterFilter(var32);
      ComboContent.addContent(new TextComponent(var1, MathUtils.$("\u007f&\u0006")));
      ComboContent.addContent(var6);
      PopupWindow.addContent(var10);
      var6 = new ComboContent(var1);
      TextFieldComponent var11 = new TextFieldComponent(var1, 100.0);
      TextFieldComponent.setCharacterFilter(var32);
      ComboContent.addContent(new TextComponent(var1, Version.$("7BM")));
      ComboContent.addContent(var6);
      PopupWindow.addContent(var11);
      ComboContent var33 = new ComboContent(var1);
      int var10023 = 1;
      String[] var10021 = new String[3];
      var10023 = true;
      var10023 = 3 & 4;
      int var10025 = 1;
      var10021[var10023] = MathUtils.$("ijCnQsTpB");
      var10025 = 5 >> 2;
      var10021[5 >> 2] = Version.$("6\b\f\u0005\u001d\u001f");
      boolean var45 = true;
      var10021[2] = MathUtils.$("crB");
      ComboBoxComponent var41 = new ComboBoxComponent(var1, var10021);
      ComboContent.addContent(new TextComponent(var1, Version.$(")\u0011\u0000\u001d\u0003\u000b\u0004\u0017\u0003BM")));
      ComboContent.addContent(var33);
      PopupWindow.addContent(var33);
      PopupWindow.addContent(new PaddingContent(var1, 5.0, 8.0));
      if (var5 && var1 == null) {
         label58: {
            class_310 var10022 = Globals.mc;
            if (var5) {
               if (Globals.mc.field_1724 == null) {
                  break label58;
               }

               var10022 = Globals.mc;
            }

            if (!var5 || var10022.field_1687 != null) {
               class_2338 var35 = class_746.method_24515();
               TextFieldComponent.setValue(C_023F.getServerIP());
               TextFieldComponent.setValue(String.valueOf(class_2338.method_10263()));
               TextFieldComponent.setValue(String.valueOf(class_2338.method_10264()));
               TextFieldComponent.setValue(String.valueOf(class_2338.method_10260()));
               Dimension.getLoaded();
               ComboBoxComponent.setSelected(Dimension.name());
            }
         }

         String var47 = Version.$(",\u001c\t");
         ComboBoxComponent var26 = var41;
         TextFieldComponent var25 = var11;
         TextFieldComponent var24 = var10;
         TextFieldComponent var23 = var9;
         TextFieldComponent var22 = var7;
         TextFieldComponent var21 = var8;
         PopupWindow$2 var20 = var1;
         ButtonComponent var36 = new ButtonComponent(var1, var47, () -> var20.lambda$new$2(var21, var22, var23, var24, var25, var26));
         TextFieldComponent var28 = var7;
         TextFieldComponent var27 = var8;
         ButtonComponent.setPredicate(var2x -> lambda$new$3(var27, var28, var2x));
         ButtonComponent.setHeight(14.0);
         ButtonComponent.setWidth((double)var36);
         PopupWindow.addContent((WindowContent)100.0);
         if (!var5) {
            Setting.Ǭ(!Setting.ResizeableWindowImpl3());
         }
      } else {
         class_243 var34 = Waypoint.getPos();
         TextFieldComponent.setValue(Waypoint.getName());
         TextFieldComponent.setValue(Waypoint.getServer());
         boolean var10037 = true;
         TextFieldComponent.setValue(String.valueOf(MathUtils.round(((class_243)var2).field_1352, 2)));
         boolean var10036 = true;
         TextFieldComponent.setValue(String.valueOf(MathUtils.round(((class_243)var8).field_1351, 2)));
         boolean var10035 = true;
         TextFieldComponent.setValue(String.valueOf(MathUtils.round(((class_243)var2).field_1350, 2)));
         Waypoint.getDimension();
         ComboBoxComponent.setSelected(Dimension.name());
         String var46 = MathUtils.$("_Ir@uTq\u0006YBuR");
         ComboBoxComponent var19 = var41;
         TextFieldComponent var18 = var11;
         TextFieldComponent var17 = var10;
         TextFieldComponent var16 = var9;
         Waypoint var15 = var2;
         TextFieldComponent var14 = var7;
         TextFieldComponent var13 = var8;
         PopupWindow$2 var12 = var1;
         ButtonComponent var38 = new ButtonComponent(var1, var46, () -> var12.lambda$new$1(var13, var14, var15, var16, var17, var18, var19));
         ButtonComponent.setWidth(100.0);
         ButtonComponent.setHeight((double)var38);
         PopupWindow.addContent((WindowContent)14.0);
      }
   }

   private static Throwable a(Throwable var0) {
      return var0;
   }

   private static String d(byte[] var0) {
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
