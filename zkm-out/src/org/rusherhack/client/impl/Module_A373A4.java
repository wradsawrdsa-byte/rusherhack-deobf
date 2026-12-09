package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.IdentifierException;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.IceBlock;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;

public final class Module_A373A4 extends ToggleableModule {
   private final NumberSetting<Float> C_01A0;
   private static final Map e = new HashMap(13);

   @Subscribe
   private void C_0290(org.rusherhack.client.impl.events.game.EventImpl var1) {
      org.rusherhack.client.impl.events.game.EventImpl var10001;
      Setting[] var4 = method_0170.member_00C3();
      org.rusherhack.client.impl.events.game.EventImpl var6 = var1;
      var10001 = org.rusherhack.client.impl.events.game.EventImpl.member_04AD() instanceof IceBlock;
      label44:
      if (var4 != null) {
         if (var10001 == false) {
            var10001 = var6;
            boolean var10002 = org.rusherhack.client.impl.events.game.EventImpl.member_04AD().equals(class_2246.PACKED_ICE);
            if (var4 == null) {
               break label44;
            }

            label38:
            if (!var10002) {
               boolean var10003 = org.rusherhack.client.impl.events.game.EventImpl.member_04AD().equals(class_2246.BLUE_ICE);
               if (var4 != null) {
                  if (var10003) {
                     break label38;
                  }

                  var10003 = false;
               }

               boolean var10005 = true;
               break label44;
            }
         }

         var10001 = true;
         boolean var8 = true;
      }

      org.rusherhack.client.impl.events.game.EventImpl var5 = var10001;
      if (var5 != false) {
         Float var9 = (Float)Setting.getValue();
         org.rusherhack.client.impl.events.game.EventImpl.member_01CF(Float.floatValue());
      }
   }

   public Module_A373A4() {
      int var10001 = 3 & 5;
      super(Timer.$("\u0003[/k:]/\\"), method_00C1.member_04FE("\u00008g1&$3w(9g>$2"), ModuleCategory.MOVEMENT);
      this.C_01A0 = new NumberSetting<>(Timer.$("k:]/\\"), 1.5F, 1.0F, 2.0F);
      int var10003 = 1;
      Setting[] var1 = new Setting[var10001];
      var10003 = true;
      var10003 = 3 & 4;
      boolean var10005 = true;
      var1[var10003] = this.C_01A0;
      Module.registerSettings(var1);
   }

   private static IdentifierException keyCodec(IdentifierException var0) {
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
