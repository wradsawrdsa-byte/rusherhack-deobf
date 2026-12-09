package org.rusherhack.client.impl;

import net.minecraft.class_1041;
import net.minecraft.class_11909;
import net.minecraft.class_151;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_437;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.graphic.IGraphic;
import org.rusherhack.client.api.utils.objects.PlayerInput;
import org.rusherhack.client.api.utils.objects.Scrollbar;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.interfaces.IReferenceable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;

public abstract class ē extends class_437 implements Globals, INamed, IReferenceable {
   private class_437 Ȑ;
   private IGraphic ķ;
   private final String ē;
   private String ǎ;
   private static int ҙ;

   public void ȉ() {
      int var3 = ϵ();
      Boolean var10001 = (Boolean)Setting.getValue();
      BooleanSetting var10002 = Boolean.booleanValue();
      if (var3 != 0) {
         if (var10002 == false) {
            return;
         }

         var10002 = Մ.ԡ;
         Boolean var10003 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      if (var10002 != false) {
         org.rusherhack.client.impl.render.ɭ.ӑ();
         float var10005 = 0.0F;
         class_310.method_22683();
         org.rusherhack.client.impl.render.ɭ.ʭ(class_1041.method_4486(), (float)Globals.mc, (float)class_310.method_22683(), class_1041.method_4502());
         org.rusherhack.client.impl.render.ɭ.Ż();
         Integer var10011 = (Integer)Setting.getValue();
         org.rusherhack.client.impl.render.ɭ.Դ(Integer.intValue());
      }
   }

   @Override
   public void method_25426() {
      org.rusherhack.client.џ.Է();
      Ҡ.b();
      int var10005 = 3 >> 1;
      Ӳ.ӣ((3 >> 1 != 0));
      super.method_25426();
   }

   @Override
   public String getName() {
      return this.ē;
   }

   public void ȓ(class_332 var1, int var2, int var3, float var4) {
      float var14 = var4;
      org.rusherhack.client.џ.Է();
      Ҡ.b();
      RenderContext var10003 = new RenderContext(var1, var14);
      double var10004 = var2;
      double var11 = var3;
      double var13 = var10004;
      Ӳ.render(var10003, var13, var11);
   }

   public void Ŝ(String var1) {
      String var9 = var1;
      ē var10 = this;
      String var8 = var9;
      var10.ǎ = var8;
   }

   public void R(IGraphic var1) {
      IGraphic var9 = var1;
      ē var10 = this;
      IGraphic var8 = var9;
      var10.ķ = var8;
   }

   public ē(String var1, IGraphic var2) {
      String var13 = var1;
      ē var14 = this;
      Object var10001 = null;
      this(class_2561.method_43470(var13));
      String var10008 = Scrollbar.$("\u001c");
      String var9 = PlayerInput.$("b");
      String.replace(var10008, var9).ē = String.toLowerCase();
      String var10 = var13;
      var14.ǎ = var10;
      String var11 = var13;
      var14.ķ = var11;
      IGraphic var12 = var2;
      var14.Ȑ = var12;
   }

   @Override
   public String getDisplayName() {
      return this.ǎ;
   }

   @Override
   public String getReferenceKey() {
      Scrollbar.$(";U`O-N+Y \u0012kO");
      int var10003 = 5 >> 2;
      Object[] var10001 = new Object[5 >> 2];
      int var8 = 1;
      var8 = 5 >> 3;
      boolean var10005 = true;
      ((Object[])var8)[this] = (int)getName();
      Object[] var7 = var10001;
      return String.format((String)var10001, var7);
   }

   public float Ǩ() {
      return 1.0F;
   }

   @Override
   public void method_25419() {
      org.rusherhack.client.џ.Է();
      Ҡ.b();
      int var10003 = 3 >> 2;
      boolean var10005 = true;
      Ӳ.ӣ((var10003 != 0));
      class_310.method_1507(this.Ȑ);
      Object var7 = null;
      this.Ȑ = (class_437)var7;
   }

   @Override
   public boolean method_25402(class_11909 var1, boolean var2) {
      ē var11 = this;
      Ғ();
      double var6 = class_11909.comp_4798();
      double var8 = class_11909.comp_4799();
      int var10 = class_11909.method_74245();
      class_11909 var5 = var1;
      org.rusherhack.client.џ.Է();
      Ѩ var12 = Ҡ.b();
      boolean var10006 = Ӳ.isHovered(var6, var8);
      if (var5 == false) {
         if (var10006) {
            boolean var10007 = ҿ.mouseClicked(var6, var8, var10);
            if (var5 != false) {
               return (boolean)var12;
            }

            if (var10007) {
               int var10009 = 4 ^ 5;
               return true ^ true;
            }
         }

         var10006 = var11.method_25402(var1, var2);
      }

      return var10006;
   }

   @Override
   public boolean method_25421() {
      int var3 = Ғ();
      if (this.Ȑ != null) {
         return class_437.method_25421();
      }

      boolean var10002 = true;
      return false;
   }

   @Override
   public void method_25410(int var1, int var2) {
      int var5 = Ғ();
      int var6 = var2;
      ē var7 = this;
      ē var8 = var7;
      if (var5 == 0) {
         if (var7.Ȑ != null) {
            class_437.method_25410(var1, var6);
         }

         var8 = var7;
      }

      var8.method_25410(var1, var6);
   }

   @Override
   public void method_25394(class_332 var1, int var2, int var3, float var4) {
      int var7 = ϵ();
      float var21 = var4;
      ē var22 = this;
      if (var7 != 0 && var22.Ȑ != null) {
         float var12 = var21;
         int var13 = var3;
         Object var14 = var2;
         class_437.method_25420(var1, (int)var14, var13, var12);
         boolean var10005 = true;
         boolean var10006 = true;
         float var15 = var21;
         int var16 = -1;
         int var17 = -1;
         class_437.method_25394(var1, var17, var16, var15);
      }

      ȉ();
      var1.method_25394((class_332)var2, (int)var22, var3, var21);
      float var18 = var21;
      int var19 = var3;
      ē var20 = var22;
      ȓ((class_332)var2, (int)var20, var19, var18);
   }

   public void ʰ(class_437 var1) {
      int var4 = Ғ();
      class_437 var10 = var1;
      var1 = this;
      if (var10 instanceof ē) {
         var10 = ((ē)var10).Ȑ;
      }

      class_437 var9 = var10;
      var1.Ȑ = var9;
   }

   public ē(String var1) {
      String var2 = var1;
      ē var3 = this;
      this(var2, null);
   }

   @Override
   public void method_25393() {
      int var3 = ϵ();
      ē var10000 = this;
      if (var3 != 0) {
         if (this.Ȑ != null) {
            class_437.method_25393();
         }

         var10000 = this;
      }

      var10000.method_25393();
   }

   @Override
   public boolean method_25403(class_11909 var1, double var2, double var4) {
      class_11909 var6 = var1;
      ē var7 = this;
      return var7.method_25403(var6, var2, var4);
   }

   public IGraphic Ƚ() {
      return this.ķ;
   }

   @Override
   public void method_25420(class_332 var1, int var2, int var3, float var4) {
   }

   @Override
   public boolean method_25406(class_11909 var1) {
      class_11909 var2 = var1;
      ē var3 = this;
      return var3.method_25406(var2);
   }

   public static void Ψ(int var0) {
      ҙ = var0;
   }

   public static int Ғ() {
      return ҙ;
   }

   public static int ϵ() {
      int var0 = Ғ();
      return var0 == 0 ? 66 : 0;
   }

   static {
      if (ϵ() == 0) {
         Ψ(59);
      }
   }

   private static class_151 b(class_151 var0) {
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
