package org.rusherhack.client.impl;

import java.awt.Color;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_151;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_4050;
import net.minecraft.class_9779;
import org.rusherhack.client.api.system.Colors$ColorMode;
import org.rusherhack.client.api.utils.EntityUtils;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;

public final class Rusherhack$26 implements INamed$2 {
   private final class_1297 C_02B3;

   @Override
   public class_243 È() {
      class_9779 var10002 = class_310.method_61966();
      int var10003 = 3 ^ 3;
      boolean var10005 = true;
      float var7 = class_9779.method_60637((var10003 != 0));
      return EntityUtils.interpolateEntityVec((class_1297)var10002, var7);
   }

   @Override
   public class_238 b() {
      String var3 = Ͱ.Շ();
      Rusherhack$26 var5 = this;
      class_1297.method_5829();
      double var10004 = -class_1297.method_23317();
      class_1297 var10005 = var5.C_02B3;
      class_238 var4 = class_238.method_989(-class_1297.method_23318(), (double)var5.C_02B3, -class_1297.method_23321());
      class_1297 var6;
      if (var3 != null && (var6 = ((Rusherhack$26)var10005).C_02B3) instanceof class_1309) {
         class_1309 var12 = (class_1309)var6;
         if (var3 != null && class_1309.method_6113()) {
            var4 = class_1309.method_24833(class_4050.field_18076);
         }
      }

      class_9779 var10007 = class_310.method_61966();
      int var10008 = 5 >> 3;
      boolean var10010 = true;
      float var11 = class_9779.method_60637((var10008 != 0));
      double[] var13 = EntityUtils.interpolateEntityPosition((class_1297)var10007, var11);
      int var10009 = 3 ^ 3;
      boolean var10011 = true;
      double var15 = var13[var10009];
      int var10012 = 5 >> 2;
      double var16 = var13[5 >> 2];
      boolean var10013 = true;
      return class_238.method_989(var15, var16, var13[2]);
   }

   public Rusherhack$26(Ǒ var1, class_1297 var2) {
      class_1297 var3 = var2;
      Rusherhack$26 var4 = this;
      var4.Ӥ = var1;
      super();
      var4.C_02B3 = var3;
   }

   @Override
   public String getName() {
      return EntityUtils.getNameForEntity(this.C_02B3);
   }

   @Override
   public int ը() {
      EnumSetting var10002 = this.Ӥ.Module_2B0DD0;
      Colors$ColorMode var7 = (Colors$ColorMode)Setting.getValue();
      Ŧ.getEntityColor((class_1297)var10002, var7);
      return Color.getRGB();
   }

   public class_1297 Module_704912() {
      return this.C_02B3;
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }
}
