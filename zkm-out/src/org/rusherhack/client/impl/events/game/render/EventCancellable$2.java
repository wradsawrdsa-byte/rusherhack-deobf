package org.rusherhack.client.impl.events.game.render;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.GuiMessage.class_7590;
import org.rusherhack.core.event.type.EventCancellable;

public final class EventCancellable$2 extends EventCancellable {
   private int member_0491;
   private final GuiGraphics LogImpl;
   private int C_04B6;
   private final class_7590 ShortListHudElementImpl3;
   private int EventImpl2;
   private int EventCancellable$2;
   private int member_0541;

   public int member_0416() {
      return this.EventImpl2;
   }

   public void member_0391(int var1) {
      int var9 = var1;
      EventCancellable$2 var10 = this;
      int var8 = var9;
      var10.member_0491 = var8;
   }

   public int C_04E7() {
      return this.C_04B6;
   }

   public void member_0224(int var1) {
      int var9 = var1;
      EventCancellable$2 var10 = this;
      int var8 = var9;
      var10.EventImpl2 = var8;
   }

   public GuiGraphics Rusherhack$129() {
      return this.LogImpl;
   }

   public int C_03D8() {
      return this.member_0491;
   }

   public EventCancellable$2(class_7590 var1, GuiGraphics var2, int var3, int var4, int var5, int var6, int var7) {
      int var19 = var7;
      EventCancellable$2 var20 = this;
      super();
      var20.ShortListHudElementImpl3 = var1;
      var20.LogImpl = var2;
      int var14 = var3;
      var20.EventCancellable$2 = var14;
      int var15 = var4;
      var20.member_0541 = var15;
      int var16 = var5;
      var20.member_0491 = var16;
      int var17 = var6;
      var20.EventImpl2 = var17;
      int var18 = var19;
      var20.C_04B6 = var18;
   }

   public void GlobalsImpl9(int var1) {
      int var9 = var1;
      EventCancellable$2 var10 = this;
      int var8 = var9;
      var10.C_04B6 = var8;
   }

   public void A(int var1) {
      int var9 = var1;
      EventCancellable$2 var10 = this;
      int var8 = var9;
      var10.EventCancellable$2 = var8;
   }

   public void member_019F(int var1) {
      int var9 = var1;
      EventCancellable$2 var10 = this;
      int var8 = var9;
      var10.member_0541 = var8;
   }

   public class_7590 Rusherhack() {
      return this.ShortListHudElementImpl3;
   }

   public int member_01A5() {
      return this.EventCancellable$2;
   }

   public int member_040B() {
      return this.member_0541;
   }
}
