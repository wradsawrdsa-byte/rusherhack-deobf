package org.rusherhack.client.impl.events.game;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.Setting;

public abstract class EventCancellableImpl19 extends EventCancellable {
   @Nullable
   private final Direction Module_83DB6A;
   private final BlockPos member_0198;
   private static Setting[] member_01EB;

   public Direction member_0214() {
      return this.Module_83DB6A;
   }

   public BlockPos member_0373() {
      return this.member_0198;
   }

   public EventCancellableImpl19(BlockPos var1, Direction var2) {
      Direction var3 = var2;
      EventCancellableImpl19 var4 = this;
      super();
      var4.member_0198 = var1;
      var4.Module_83DB6A = var3;
   }

   public static void member_0262(Setting[] var0) {
      member_01EB = var0;
   }

   public static Setting[] j() {
      return member_01EB;
   }

   static {
      if (j() != null) {
         member_0262(new Setting[1]);
      }
   }
}
