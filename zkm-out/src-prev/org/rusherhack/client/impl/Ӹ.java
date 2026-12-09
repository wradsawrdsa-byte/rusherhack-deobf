package org.rusherhack.client.impl;

import net.minecraft.class_151;
import org.rusherhack.client.api.feature.module.IModule;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.ui.panel.PanelHandlerBase;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.setting.Setting;

public class ӹ implements Ŝ {
   private final IModule Ӛ;
   private static String Ƨ;

   @Override
   public Runnable ʚ() {
      return () -> {
         String var3 = ʑ();
         ӹ var4 = this;
         org.rusherhack.client.џ.Է();
         PanelHandlerBase var10;
         if (var3 == null || (var10 = Ҡ.getClickGuiHandler()) instanceof Î) {
            Object var9 = null;
            Ҋ.Ý(var4.Ӛ, (Setting<?>)var9);
         }
      };
   }

   public IModule ϩ() {
      return this.Ӛ;
   }

   public ӹ(IModule var1) {
      IModule var2 = var1;
      ӹ var3 = this;
      super();
      var3.Ӛ = var2;
   }

   @Override
   public String љ() {
      IModule.getCategory();
      ModuleCategory.getDisplayName();
      return this.Ӛ + " -> " + INamed.getDisplayName();
   }

   public static void Ѽ(String var0) {
      Ƨ = var0;
   }

   public static String ʑ() {
      return Ƨ;
   }

   static {
      if (ʑ() == null) {
         Ѽ("PymA9");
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
