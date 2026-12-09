package org.rusherhack.client.api.render.font;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_151;
import net.minecraft.class_2477;
import net.minecraft.class_332;
import net.minecraft.class_4587;
import net.minecraft.class_5348;
import net.minecraft.class_5481;
import org.rusherhack.client.api.config.JsonConfiguration;
import org.rusherhack.client.api.render.IScissorable;
import org.rusherhack.client.api.utils.objects.PlayerMessage;
import org.rusherhack.core.command.CommandUtils;

public interface IFontRenderer extends IScissorable {
   double drawString(class_4587 var1, String var2, double var3, double var5, int var7, boolean var8);

   default double drawWrappedText(class_5348 var1, double var2, double var4, int var6, boolean var7, double var8, double var10) {
      boolean var28 = var7;
      double var18 = var10;
      double var20 = var8;
      boolean var21 = var28;
      int var22 = var6;
      double var24 = var4;
      double var26 = var2;
      class_5348 var27 = var1;
      return drawWrappedText((class_4587)null, var27, var26, var24, var22, var21, var20, var18);
   }

   double getFontHeight();

   default double drawString(class_5481 var1, double var2, double var4, int var6) {
      double var20 = var6;
      IFontRenderer var21 = this;
      Object var10001 = null;
      boolean var13 = getDefaultShadowState();
      IFontRenderer var14 = var21;
      double var16 = var20;
      double var18 = var4;
      Object var19 = var2;
      return drawString((class_4587)var1, (class_5481)var19, var18, var16, (int)var14, var13);
   }

   default double drawString(String var1, double var2, double var4, int var6) {
      double var20 = var6;
      IFontRenderer var21 = this;
      Object var10001 = null;
      boolean var13 = getDefaultShadowState();
      IFontRenderer var14 = var21;
      double var16 = var20;
      double var18 = var4;
      Object var19 = var2;
      return drawString((class_4587)var1, (String)var19, var18, var16, (int)var14, var13);
   }

   double drawWrappedText(class_4587 var1, String var2, double var3, double var5, int var7, boolean var8, double var9, double var11);

   void setDefaultShadowState(boolean var1);

   default String trimStringToWidth(String var1, double var2) {
      int var6 = JsonConfiguration.C_0473();
      if (getStringWidth(var1) <= var2) {
         return var1;
      }

      StringBuilder var10 = new StringBuilder();
      int var10001 = 2 & 5;
      boolean var10003 = true;
      int var8 = var10001;

      while (var1 < String.length()) {
         char var9 = String.charAt(var8);
         double var11 = 0.0;
         int var10005 = (var11 = getStringWidth(StringBuilder.toString() + var9) - var2) == 0.0 ? 0 : (var11 < 0.0 ? -1 : 1);
         if (var6 == 0) {
            if (var10005 > 0) {
               return StringBuilder.toString();
            }

            var8++;
            StringBuilder.append(var9);
         }
      }

      return StringBuilder.toString();
   }

   default double drawString(class_5348 var1, double var2, double var4, int var6) {
      double var20 = var6;
      IFontRenderer var21 = this;
      Object var10001 = null;
      class_2477.method_10517();
      class_5481 var10003 = class_2477.method_30934(var1);
      boolean var13 = getDefaultShadowState();
      IFontRenderer var14 = var21;
      double var16 = var20;
      double var18 = var4;
      Object var19 = var2;
      return drawString((class_4587)var10003, (class_5481)var19, var18, var16, (int)var14, var13);
   }

   double drawString(class_4587 var1, class_5481 var2, double var3, double var5, int var7, boolean var8);

   default double drawWrappedText(class_5348 var1, double var2, double var4, int var6, double var7, double var9) {
      double var27 = var6;
      IFontRenderer var28 = this;
      Object var10001 = null;
      boolean var10007 = getDefaultShadowState();
      double var17 = var9;
      double var19 = var7;
      boolean var20 = var10007;
      IFontRenderer var21 = var28;
      double var23 = var27;
      double var25 = var4;
      Object var26 = var2;
      return drawWrappedText((class_4587)var1, (class_5348)var26, var25, var23, (int)var21, var20, var19, var17);
   }

   default List<String> splitString(String var1, double var2) {
      IFontRenderer var9 = this;
      int var10000 = JsonConfiguration.C_027A();
      ArrayList var7 = new ArrayList();
      int var6 = var10000;
      String var10001 = PlayerMessage.$("K");
      if (var6 != 0) {
         if (String.contains(var10001)) {
            String[] var21 = null;
            int var18 = (var21 = String.split(CommandUtils.$("+"))).length;
            ArrayList var25 = 3 ^ 3;
            boolean var10004 = true;
            ArrayList var22 = var25;

            while (true) {
               if (!(var25 < var18)) {
                  var25 = var7;
                  break;
               }

               String var23 = var21[var22];
               var25 = var7;
               if (var6 == 0) {
                  break;
               }

               var22++;
               double var16 = var2;
               List.addAll(splitString(var23, var16));
            }

            return var25;
         }

         var10001 = var1;
         PlayerMessage.$("a");
      }

      String[] var8 = String.split(var10001);
      StringBuilder var17 = new StringBuilder();
      String[] var10 = var8;
      int var11 = var8.length;
      IFontRenderer var24 = 3 ^ 3;
      boolean var10003 = true;
      IFontRenderer var19 = var24;

      while (var24 < var11) {
         Serializable var20 = var10[var19];
         var24 = var9;
         double var26 = 0.0;
         int var10002 = (var26 = getStringWidth(var17 + var20) - var2) == 0.0 ? 0 : (var26 < 0.0 ? -1 : 1);
         if (var6 != 0) {
            if (var10002 > 0) {
               List.add(StringBuilder.toString());
               var17 = new StringBuilder();
            }

            StringBuilder.append((String)var20);
            var19++;
            StringBuilder.append(CommandUtils.$("\u0001"));
         }
      }

      List.add(StringBuilder.toString());
      return var17;
   }

   double getStringWidth(String var1);

   default double drawWrappedText(String var1, double var2, double var4, int var6, boolean var7, double var8, double var10) {
      boolean var28 = var7;
      double var18 = var10;
      double var20 = var8;
      boolean var21 = var28;
      int var22 = var6;
      double var24 = var4;
      double var26 = var2;
      String var27 = var1;
      return drawWrappedText((class_4587)null, var27, var26, var24, var22, var21, var20, var18);
   }

   double drawWrappedText(class_4587 var1, class_5348 var2, double var3, double var5, int var7, boolean var8, double var9, double var11);

   default double drawString(String var1, double var2, double var4, int var6, boolean var7) {
      boolean var21 = var7;
      boolean var14 = var21;
      int var15 = var6;
      double var17 = var4;
      double var19 = var2;
      String var20 = var1;
      return drawString((class_4587)null, var20, var19, var17, var15, var14);
   }

   default double drawWrappedText(String var1, double var2, double var4, int var6, double var7, double var9) {
      double var27 = var6;
      IFontRenderer var28 = this;
      Object var10001 = null;
      boolean var10007 = getDefaultShadowState();
      double var17 = var9;
      double var19 = var7;
      boolean var20 = var10007;
      IFontRenderer var21 = var28;
      double var23 = var27;
      double var25 = var4;
      Object var26 = var2;
      return drawWrappedText((class_4587)var1, (String)var26, var25, var23, (int)var21, var20, var19, var17);
   }

   boolean getDefaultShadowState();

   void begin(class_332 var1);

   void end();

   default double drawString(class_5348 var1, double var2, double var4, int var6, boolean var7) {
      boolean var21 = var7;
      Object var10001 = null;
      class_2477 var10002 = class_2477.method_10517();
      class_5481 var10003 = class_2477.method_30934(var1);
      boolean var14 = var21;
      int var15 = var6;
      double var17 = var4;
      double var19 = var2;
      class_5481 var20 = var10003;
      return drawString((class_4587)var10002, var20, var19, var17, var15, var14);
   }

   default double drawString(class_5481 var1, double var2, double var4, int var6, boolean var7) {
      boolean var21 = var7;
      boolean var14 = var21;
      int var15 = var6;
      double var17 = var4;
      double var19 = var2;
      class_5481 var20 = var1;
      return drawString((class_4587)null, var20, var19, var17, var15, var14);
   }

   boolean isBuilding();

   private static class_151 a(class_151 var0) {
      return var0;
   }
}
