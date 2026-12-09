package org.rusherhack.client.impl;

import java.awt.Color;
import net.minecraft.class_151;
import net.minecraft.class_1922;
import net.minecraft.class_2338;
import net.minecraft.class_2378;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_2586;
import net.minecraft.class_259;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_2960;
import net.minecraft.class_5250;
import org.rusherhack.client.api.system.Colors$ColorMode;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;

public final class Rusherhack$129 implements INamed$2 {
   private final class_2586 C_057B;

   @Override
   public int member_0568() {
      EnumSetting var10002 = this.member_0404.Module_7C0FA7;
      Colors$ColorMode var7 = (Colors$ColorMode)Setting.getValue();
      member_0166.getBlockEntityColor((class_2586)var10002, var7);
      return Color.getRGB();
   }

   public class_2586 member_041F() {
      return this.C_057B;
   }

   @Override
   public class_238 b() {
      String var3 = field_0370.member_0547();
      Rusherhack$129 var4 = this;
      class_2586.method_11010();
      class_2586 var10003 = var4.C_057B;
      class_2338 var9 = class_2586.method_11016();
      class_265 var10 = class_2680.method_26218((class_1922)var10003, var9);
      if (var3 != null && class_265.method_1110()) {
         class_259.method_1077();
         class_265.method_1107();
         return class_238.method_996(class_2586.method_11016());
      } else {
         class_265.method_1107();
         return class_238.method_996(class_2586.method_11016());
      }
   }

   @Override
   public String getName() {
      class_2378.method_10221(class_2586.method_11017());
      class_2561.method_43471(class_2960.method_42094());
      return class_5250.getString();
   }

   @Override
   public class_243 member_00C8() {
      class_2586.method_11016();
      return class_2338.method_46558();
   }

   public Rusherhack$129(field_01D1 var1, class_2586 var2) {
      class_2586 var3 = var2;
      Rusherhack$129 var4 = this;
      var4.member_0404 = var1;
      super();
      var4.C_057B = var3;
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }
}
