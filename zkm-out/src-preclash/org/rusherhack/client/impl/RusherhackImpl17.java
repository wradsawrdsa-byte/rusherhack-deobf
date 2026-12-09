package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.IdentifierException;
import org.rusherhack.client.api.feature.module.IModule;
import org.rusherhack.client.api.ui.panel.PanelHandlerBase;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.setting.Setting;

public final class RusherhackImpl17 extends RusherhackImpl35 {
   private final Setting<?> member_0194;
   private final String CommandDispatcherImpl;
   private static final Map f = new HashMap(13);

   public Setting<?> member_01E3() {
      return this.member_0194;
   }

   @Override
   public Runnable CommandImpl5() {
      return () -> {
         String var3 = RusherhackImpl35.method_0291();
         RusherhackImpl17 var4 = this;
         org.rusherhack.client.RusherhackImpl49.method_0537();
         PanelHandlerBase var11;
         PanelHandlerBase var10002 = var11 = C_04A0.getClickGuiHandler();
         if (var3 != null) {
            if (!(var10002 instanceof RusherhackImpl32)) {
               return;
            }

            var10002 = var11;
         }

         RusherhackImpl32 var12 = (RusherhackImpl32)var10002;
         IModule var10006 = RusherhackImpl35.member_03E9();
         Object var9 = null;
         member_048A.Module_45F40C(var10006, (Setting<?>)var9);
         var10006 = RusherhackImpl35.member_03E9();
         Setting var10 = var4.member_0194;
         member_048A.Module_45F40C(var10006, var10);
      };
   }

   public RusherhackImpl17(IModule var1, Setting<?> var2, String var3) {
      String var7 = var3;
      RusherhackImpl17 var8 = this;
      RusherhackImpl35.method_0291();
      this(var1);
      var8.member_0194 = var2;
      var8.CommandDispatcherImpl = var7;
   }

   @Override
   public String Rusherhack$120() {
      RusherhackImpl17 var5 = this;
      RusherhackImpl35.method_0291();
      StringBuilder var10001 = new StringBuilder();
      this(Setting.getDisplayName());
      StringBuilder var4 = var10001;
      StringBuilder var3 = var10001;
      Setting var6;
      Object var10002 = var6 = Setting.getParent();

      Object var7;
      while (true) {
         if (var10002 != null) {
            var10002 = var4;
            int var10003 = 3 >> 2;
            boolean var10005 = true;
            StringBuilder.insert((int)var6, Setting.getDisplayName() + " -> ");
            var6 = Setting.getParent();
            if (var3 != null) {
               var7 = var6;
               continue;
            }
         } else {
            if (var3 == null) {
               break;
            }

            if (!String.isEmpty()) {
               StringBuilder.append(Animation.$("B0\\="));
               StringBuilder.append(var5.CommandDispatcherImpl);
            }
         }

         var7 = var5.Rusherhack$120() + " -> " + var4;
         break;
      }

      if (var3 == null) {
         Setting.member_01EC(!Setting.ResizeableWindowImpl3());
      }

      return (String)var7;
   }

   public RusherhackImpl17(IModule var1, Setting<?> var2) {
      Setting var3 = var2;
      RusherhackImpl17 var4 = this;
      this(var1, var3, "");
   }

   private static IdentifierException keyCodec(IdentifierException var0) {
      return var0;
   }

   private static String elementCodec(byte[] var0) {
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
