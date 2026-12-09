package org.rusherhack.client;

import com.mojang.authlib.GameProfile;
import java.util.UUID;
import net.minecraft.world.entity.Entity;
import net.minecraft.IdentifierException;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import net.minecraft.network.chat.Component;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.player.RemotePlayer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.entity.IMixinAbstractClientPlayer;

public class GlobalsImpl4 extends RemotePlayer implements Globals {
   private boolean member_04C5;

   public GlobalsImpl4(@Nullable Player var1, String var2) {
      int[] var5 = AutoCloseableImpl.Rusherhack$42();
      String var7 = var2;
      GlobalsImpl4 var9 = this;
      this(Globals.mc.level, new GameProfile(UUID.randomUUID(), var7));
      if (var5 == null || var1 != null) {
         if (var5 != null) {
            Player.getName();
            Component.getString();
            if (String.equals(var7)) {
               class_640 var10005 = new class_640();
               GameProfile var10007 = Player.getGameProfile();
               int var10008 = 3 >> 2;
               boolean var10010 = true;
               this(var10007, (var10008 != 0));
               IMixinAbstractClientPlayer.setPlayerInfo(var10005);
            }
         }

         Inventory var8 = Player.getInventory();
         int var10001 = 2 & 5;
         boolean var10003 = true;
         int var6 = var10001;

         do {
            if (!(var8 < Inventory.getContainerSize())) {
               Inventory var10009 = getInventory();
               Inventory.setSelectedSlot(Inventory.getSelectedSlot());
               copyPosition((Entity)var8);
               setYHeadRot(((Player)var10009).yHeadRot);
               setShiftKeyDown(Player.isShiftKeyDown());
               break;
            }

            getInventory();
            Inventory.setItem((int)Inventory.getItem(var6++), ItemStack.copy());
         } while (var5 != null);
      }
   }

   @Override
   public boolean isPushable() {
      int var10000 = 3 ^ 3;
      boolean var10002 = true;
      return (var10000 != 0);
   }

   public boolean member_012B() {
      return this.member_04C5;
   }

   public GlobalsImpl4(@NotNull Player var1) {
      Player var2 = var1;
      var1 = this;
      this(var2, var2.getName().getString());
   }

   public void method_00C1(boolean var1) {
      boolean var9 = var1;
      GlobalsImpl4 var10 = this;
      boolean var8 = var9;
      var10.member_04C5 = var8;
   }

   private static IdentifierException keyCodec(IdentifierException var0) {
      return var0;
   }
}
