package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_1041;
import net.minecraft.class_151;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_437;
import org.joml.Matrix3x2fStack;
import org.rusherhack.client.api.Globals;
import org.rusherhack.core.setting.Setting;

public abstract class ў extends class_437 {
   private final class_437 Í;
   private static final Map e = new HashMap(13);

   @Override
   public void method_25393() {
      int var3 = ē.Ғ();
      ў var10000 = this;
      if (var3 == 0) {
         if (this.Í != null) {
            class_437.method_25393();
         }

         var10000 = this;
      }

      var10000.method_25393();
   }

   @Override
   public void method_25419() {
      class_310.method_1507(this.Í);
   }

   @Override
   public void method_25394(class_332 var1, int var2, int var3, float var4) {
      int var7 = ē.ϵ();
      class_332 var18 = var1;
      ў var19 = this;
      if (var7 != 0) {
         if (var19.Í != null) {
            boolean var10004 = true;
            boolean var10005 = true;
            float var12 = var4;
            int var13 = -1;
            int var14 = -1;
            class_437.method_25394(var18, var14, var13, var12);
         }

         class_332.method_51448();
         Matrix3x2fStack.translate(0.0F, 0.0F);
         float var15 = var4;
         int var16 = var3;
         int var17 = var2;
         method_25420(var18, var17, var16, var15);
      }
   }

   @Override
   public boolean method_25421() {
      int var3 = ē.Ғ();
      if (this.Í != null) {
         return class_437.method_25421();
      }

      boolean var10002 = true;
      return false;
   }

   @Override
   public void method_25420(class_332 var1, int var2, int var3, float var4) {
      int var7 = ē.Ғ();
      ў var8 = this;
      if (var7 == 0) {
         Boolean var10001 = (Boolean)Setting.getValue();
         if (Boolean.booleanValue()) {
            Boolean var10003 = (Boolean)Setting.getValue();
            if (Boolean.booleanValue()) {
               org.rusherhack.client.impl.render.ɭ.ӑ();
               float var10007 = 0.0F;
               class_310.method_22683();
               org.rusherhack.client.impl.render.ɭ.ʭ(class_1041.method_4486(), (float)Globals.mc, (float)class_310.method_22683(), class_1041.method_4502());
               org.rusherhack.client.impl.render.ɭ.Ż();
               Integer var10013 = (Integer)Setting.getValue();
               org.rusherhack.client.impl.render.ɭ.Դ(Integer.intValue());
               return;
            }
         }

         int var9 = 3 >> 2;
         boolean var10005 = true;
         int var10004 = 3 >> 2;
         boolean var10006 = true;
         class_332.method_25296(var9, var10004, var8.field_22789, var8.field_22790, -1072689136, -804253680);
      }
   }

   public ў(class_2561 var1, class_437 var2) {
      class_437 var3 = var2;
      var2 = this;
      this(var1);
      var2.Í = var3;
   }

   @Override
   public void method_25410(int var1, int var2) {
      int var5 = ē.Ғ();
      int var6 = var2;
      ў var7 = this;
      ў var8 = var7;
      if (var5 == 0) {
         if (var7.Í != null) {
            class_437.method_25410(var7.field_22789, var7.field_22790);
         }

         var8 = var7;
      }

      var8.method_25410(var1, var6);
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }
}
