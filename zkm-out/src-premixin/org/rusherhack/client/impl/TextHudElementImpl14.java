package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.IdentifierException;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.core.BlockPos;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.Holder;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.feature.hud.TextHudElement;
import org.rusherhack.client.api.ui.window.WindowViewHandlerBase;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.core.utils.Version;

public final class TextHudElementImpl14 extends TextHudElement {
   private static final Map p = new HashMap(13);

   @Override
   public String getText() {
      String[] var10000 = member_04DE.member_03F7();
      String var11 = Version.$(".\u0014\b\u0019\u001f");
      String[] var3 = var10000;
      boolean var12 = WorldUtils.isThundering();
      if (var3 == null) {
         if (var12) {
            return WindowViewHandlerBase.$("M\u0001l\u0007}\fk\u0000w\u000e");
         }

         var12 = WorldUtils.isRaining();
      }

      if (var12) {
         BlockPos var5 = LocalPlayer.blockPosition();
         ClientLevel.getBiome(var5);
         Biome var10003 = (Biome)Holder.value();
         ClientLevel var10005 = Globals.mc.level;
         int var10 = ClientLevel.getSeaLevel();
         var11 = Biome.warmEnoughToRain((BlockPos)var10005, var10)
            ? Version.$("?\u0019\u0004\u0016\u0004\u0016\n")
            : WindowViewHandlerBase.$(":w\u0006n\u0000w\u000e");
      }

      return var11;
   }

   public TextHudElementImpl14() {
      super(WindowViewHandlerBase.$(">|\bm\u0001|\u001b"));
   }

   private static IdentifierException elementCodec(IdentifierException var0) {
      return var0;
   }

   private static String e(byte[] var0) {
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
