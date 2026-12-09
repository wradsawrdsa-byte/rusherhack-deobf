package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Predicate;
import net.minecraft.IdentifierException;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.system.IChunkProcessor$Processee;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.ListSetting;
import org.rusherhack.core.setting.Setting;

public final class Rusherhack$65 implements IChunkProcessor$Processee {
   private static final Map d = new HashMap(13);

   @Override
   public boolean isActive() {
      String var3 = field_0370.member_0547();
      if (var3 == null || field_0370.C_04A0 != null) {
         boolean var10001 = ToggleableModule.isToggled();
         if (var3 == null) {
            return var10001;
         }

         if (var10001) {
            BlockListSetting$4 var4 = field_0370.C_04A0.Module_E96276;
            boolean var10002 = ListSetting.isToggled();
            if (var3 == null) {
               return (boolean)var4;
            }

            if (var10002) {
               int var10004 = 3 >> 1;
               return (3 >> 1 != 0);
            }
         }
      }

      boolean var10003 = true;
      return false;
   }

   @Override
   public void process(ChunkPos var1, boolean var2) {
      ChunkPos var13 = var1;
      org.rusherhack.client.RusherhackImpl49.C_0234();
      Predicate var10003 = var0 -> {
         String var3 = field_0370.member_0547();
         boolean var10002 = ListSetting.contains(BlockState.getBlock());
         if (var3 != null) {
            label48:
            if (!var10002) {
               BooleanSetting var7 = field_0370.C_04A0.member_019A;
               Boolean var10003x = (Boolean)Setting.getValue();
               BooleanSetting var10004 = Boolean.booleanValue();
               if (var3 != null) {
                  if (var10004 != false) {
                     boolean var10005 = BlockState.getBlock().equals(class_2246.BEDROCK);
                     if (var3 == null) {
                        return (boolean)var7;
                     }

                     if (var10005) {
                        break label48;
                     }
                  }

                  var10004 = field_0370.C_04A0.member_048D;
                  Boolean var5 = (Boolean)Setting.getValue();
                  Boolean.booleanValue();
               }

               if (var3 != null) {
                  if (var10004 != false) {
                     boolean var6 = BlockState.getBlock().equals(class_2246.SPAWNER);
                     if (var3 == null) {
                        return (boolean)var0;
                     }

                     if (var6) {
                        break label48;
                     }
                  }

                  var10004 = false;
                  boolean var10006 = true;
               }

               return (boolean)var10004;
            }

            var10002 = true;
            boolean var4 = true;
         }

         return var10002;
      };
      boolean var12 = var2;
      ChunkPos var11 = var13;
      Consumer var9 = var2x -> lambda$process$3(var11, var12, (HashMap)var2x);
      Predicate var10 = var10003;
      org.rusherhack.client.GlobalsImpl5.scanChunk(var13, var10, var9);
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
