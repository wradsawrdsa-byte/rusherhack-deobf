package org.rusherhack.client.impl;

import net.minecraft.IdentifierException;
import org.rusherhack.client.api.feature.module.IModule;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.ui.panel.PanelHandlerBase;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.setting.Setting;

public class RusherhackImpl35 implements member_015C {
   private final IModule Rusherhack$133;
   private static String member_01A7;

   @Override
   public Runnable CommandImpl5() {
      return () -> {
         String var3 = method_0291();
         RusherhackImpl35 var4 = this;
         org.rusherhack.client.RusherhackImpl49.method_0537();
         PanelHandlerBase var10;
         if (var3 == null || (var10 = C_04A0.getClickGuiHandler()) instanceof RusherhackImpl32) {
            Object var9 = null;
            member_048A.Module_45F40C(var4.Rusherhack$133, (Setting<?>)var9);
         }
      };
   }

   public IModule member_03E9() {
      return this.Rusherhack$133;
   }

   public RusherhackImpl35(IModule var1) {
      IModule var2 = var1;
      RusherhackImpl35 var3 = this;
      super();
      var3.Rusherhack$133 = var2;
   }

   @Override
   public String Rusherhack$120() {
      IModule.getCategory();
      ModuleCategory.getDisplayName();
      return this.Rusherhack$133 + " -> " + INamed.getDisplayName();
   }

   public static void JsonSerializableImpl(String var0) {
      member_01A7 = var0;
   }

   public static String method_0291() {
      return member_01A7;
   }

   static {
      if (method_0291() == null) {
         JsonSerializableImpl("PymA9");
      }
   }

   private static IdentifierException elementCodec(IdentifierException var0) {
      return var0;
   }

   private static String keyCodec(byte[] var0) {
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
