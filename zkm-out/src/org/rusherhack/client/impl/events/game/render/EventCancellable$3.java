package org.rusherhack.client.impl.events.game.render;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.client.GuiMessage.Line;
import net.minecraft.client.gui.components.ChatComponent.ChatGraphicsAccess;
import org.rusherhack.core.event.type.EventCancellable;

public final class EventCancellable$3 extends EventCancellable {
   private final class_7590 Rusherhack$91;
   private final GuiGraphics member_043B;
   private final int travelCommand;
   private final FormattedCharSequence Rusherhack$76;
   private final class_12233 Module_653C6C;
   private final int Module_CDEB30;
   private final int Rusherhack$2;

   public class_12233 Rusherhack$9() {
      return this.Module_653C6C;
   }

   public GuiGraphics Module_20654F() {
      return this.member_043B;
   }

   public int member_0273() {
      return this.travelCommand;
   }

   public int member_0168() {
      return this.Module_CDEB30;
   }

   public EventCancellable$3(class_12233 var1, GuiGraphics var2, FormattedCharSequence var3, class_7590 var4, int var5, int var6, int var7) {
      int var11 = var7;
      EventCancellable$3 var12 = this;
      EventCancellableImpl11.C_00DC();
      super();
      var12.Module_653C6C = var1;
      var12.member_043B = var2;
      var12.Rusherhack$76 = var3;
      var12.Rusherhack$91 = var4;
      var12.travelCommand = var5;
      var12.Rusherhack$2 = var6;
      var12.Module_CDEB30 = var11;
   }

   public int Module_F870FC() {
      return this.Rusherhack$2;
   }

   public FormattedCharSequence member_02E2() {
      return this.Rusherhack$76;
   }

   public class_7590 member_0128() {
      return this.Rusherhack$91;
   }
}
