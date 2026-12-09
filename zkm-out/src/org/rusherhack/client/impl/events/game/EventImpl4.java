package org.rusherhack.client.impl.events.game;

import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.world.entity.player.PlayerSkin;
import org.rusherhack.core.event.type.Event;

public final class EventImpl4 extends Event {
   private final class_640 GoalBlock;
   private PlayerSkin Module_249EE9;
   private final AbstractClientPlayer member_0123;
   private boolean member_053A;

   public EventImpl4(PlayerSkin var1, AbstractClientPlayer var2, class_640 var3) {
      class_640 var13 = var3;
      EventImpl4 var14 = this;
      EventCancellableImpl18.ModuleCommand$4();
      int var10008 = 3 & 4;
      super();
      boolean var10010 = true;
      int var11 = var10008;
      var14.member_053A = (var11 != 0);
      PlayerSkin var12 = var1;
      var14.Module_249EE9 = var12;
      var14.member_0123 = var2;
      var14.GoalBlock = var13;
   }

   public void member_01CA(PlayerSkin var1) {
      PlayerSkin var10 = var1;
      EventImpl4 var11 = this;
      int var10001 = 3 & 5;
      PlayerSkin var8 = var10;
      var11.Module_249EE9 = var8;
      boolean var10003 = true;
      int var9 = var10001;
      var11.member_053A = (var9 != 0);
   }

   public boolean Render$17() {
      return this.member_053A;
   }

   public class_640 Module_1ECB3E() {
      return this.GoalBlock;
   }

   public PlayerSkin C_0478() {
      return this.Module_249EE9;
   }

   public AbstractClientPlayer Rusherhack$96() {
      return this.member_0123;
   }
}
