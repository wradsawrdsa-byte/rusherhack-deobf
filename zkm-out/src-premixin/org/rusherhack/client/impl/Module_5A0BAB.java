package org.rusherhack.client.impl;

import java.awt.Color;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.world.entity.PositionMoveRotation;
import net.minecraft.world.entity.Entity;
import net.minecraft.IdentifierException;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.world.phys.Vec3;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ClientboundSoundPacket;
import net.minecraft.network.protocol.game.ClientboundTeleportEntityPacket;
import net.minecraft.network.protocol.game.ServerboundAcceptTeleportationPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.Holder;
import net.minecraft.client.player.LocalPlayer;
import org.rusherhack.client.B;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.bind.key.KeyboardKey;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.IRenderer3D;
import org.rusherhack.client.api.setting.BindSetting;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.client.api.utils.InputBuilder;
import org.rusherhack.core.bind.key.IKey;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;

public final class Module_5A0BAB extends ToggleableModule {
   private final BooleanSetting Rusherhack$41;
   private final BooleanSetting member_03F4;
   private BlockPos member_015B;
   private ClientboundPlayerPositionPacket GlobalsImpl8;
   private final BooleanSetting member_01E3;
   private boolean C_0258;
   private final ColorSetting member_01AB;
   private final BindSetting V;
   private static final Map e = new HashMap(13);

   @Subscribe(stage = Stage.ALL)
   private void Rusherhack$3(EventUpdate var1) {
      int var4 = AutoEat.Rusherhack$107();
      Module_5A0BAB var15 = this;
      if (EventUpdate.getStage() == Stage.ON) {
         Module_5A0BAB var16;
         label62: {
            LocalPlayer.getUseItem();
            var10003 = ItemStack.a(class_1802.CHORUS_FRUIT);
            label56:
            if (var4 != 0) {
               if (var10003 != false) {
                  var10003 = Globals.mc.player;
                  int var10004 = LocalPlayer.gd();
                  if (var4 == 0) {
                     break label56;
                  }

                  boolean var10007 = true;
                  if (var10004 > 15) {
                     int var9 = 5 >> 2;
                     var15.C_0258 = (var9 != 0);
                  }
               }

               var16 = var15;
               if (var4 == 0) {
                  break label62;
               }

               var10003 = var15.C_0258;
            }

            if (var10003 == false) {
               return;
            }

            var16 = var15;
         }

         if (var4 != 0) {
            if (var16.GlobalsImpl8 == null) {
               return;
            }

            Setting.getValue();
         }

         if (IKey.isKeyDown()) {
            ClientPacketListener.handleMovePlayer(var15.GlobalsImpl8);
            int var10008 = 2 & 5;
            boolean var10010 = true;
            int var10 = var10008;
            var15.C_0258 = (var10 != 0);
            Object var11 = null;
            var15.GlobalsImpl8 = (ClientboundPlayerPositionPacket)var11;
            return;
         }
      } else if (Globals.mc.level == null) {
         int var10006 = 5 >> 3;
         boolean var18 = true;
         int var12 = var10006;
         var15.C_0258 = (var12 != 0);
         Object var13 = null;
         var15.GlobalsImpl8 = (ClientboundPlayerPositionPacket)var13;
         Object var14 = null;
         var15.member_015B = (BlockPos)var14;
      }
   }

   @Override
   public void onDisable() {
      Module_5A0BAB var11;
      label53: {
         label58: {
            int var3 = AutoEat.method_014C();
            var11 = this;
            if (var3 == 0) {
               if (!this.C_0258) {
                  var11 = this;
                  if (var3 != 0) {
                     break label53;
                  }

                  if (this.GlobalsImpl8 == null) {
                     break label58;
                  }
               }

               var11 = this;
            }

            if (var3 == 0) {
               if (var11.GlobalsImpl8 != null && (var3 != 0 || Globals.mc.player != null)) {
                  ClientPacketListener.handleMovePlayer(this.GlobalsImpl8);
               }

               var11 = this;
            }

            int var10003 = 3 ^ 3;
            boolean var10005 = true;
            int var8 = var10003;
            this.C_0258 = (var8 != 0);
            Object var9 = null;
            var11.GlobalsImpl8 = (ClientboundPlayerPositionPacket)var9;
         }

         var11 = this;
      }

      Object var10 = null;
      var11.member_015B = (BlockPos)var10;
   }

   @Subscribe
   private void member_0106(EventPacket$Send var1) {
      label40: {
         int var4 = AutoEat.Rusherhack$107();
         EventPacket$Send var5 = var1;
         Module_5A0BAB var6 = this;
         EventPacket$Send var7 = var6.C_0258;
         if (var4 != 0) {
            if (!var6.C_0258) {
               return;
            }

            var7 = var5;
            if (var4 == 0) {
               break label40;
            }

            boolean var10001 = EventPacket.getPacket() instanceof ServerboundAcceptTeleportationPacket;
         }

         if (var7 == false && var4 != 0 && !(EventPacket.getPacket() instanceof ServerboundMovePlayerPacket)) {
            return;
         }
      }

      int var10003 = 3 & 5;
      EventCancellable.setCancelled(true & true);
   }

   public Module_5A0BAB() {
      super(InputBuilder.$("j\\FF\\Gj[G@[[E"), ElementBase.$("_+{242| f 4&|*f0ger7a,`ec,x)41q)q5{7`em*a"), ModuleCategory.PLAYER);
      String var10009 = InputBuilder.$("uJWLD]");
      boolean var10014 = true;
      this.V = new BindSetting(var10009, new KeyboardKey(257));
      String var10008 = ElementBase.$("\n`-q7g");
      int var8 = 3 ^ 3;
      boolean var10011 = true;
      this.Rusherhack$41 = new BooleanSetting(var10008, Boolean.valueOf((var8 != 0)));
      String var10007 = InputBuilder.$("k[Q");
      int var10010 = 3 & 5;
      this.member_03F4 = new BooleanSetting(var10007, true & true);
      String var10006 = ElementBase.$("\u0011f$w f");
      int var7 = 3 & 4;
      boolean var9 = true;
      this.member_01E3 = new BooleanSetting(var10006, Boolean.valueOf((var7 != 0)));
      this.member_01AB = new ColorSetting(InputBuilder.$("j[E[["), Color.GREEN);
      int var10003 = 1;
      Setting[] var10001 = new Setting[5];
      var10003 = true;
      var10003 = 5 >> 3;
      int var10005 = 1;
      var10001[var10003] = this.V;
      var10005 = 2 ^ 3;
      var10001[2 ^ 3] = this.Rusherhack$41;
      boolean var4 = true;
      var10001[2] = this.member_03F4;
      var4 = true;
      var10001[3] = this.member_01E3;
      var4 = true;
      var10001[4] = this.member_01AB;
      Module.registerSettings(var10001);
   }

   @Subscribe
   private void RusherhackImpl25(EventRender3D var1) {
      Module_5A0BAB var5 = this;
      AutoEat.Rusherhack$107();
      IRenderer3D var16 = EventRender3D.getRenderer();
      EventRender3D var4 = var1;
      IRenderer3D.begin(EventRender3D.getMatrixStack());
      Setting var10004 = ((Module_5A0BAB)var1).member_01AB;
      int var10005 = ColorSetting.getValueRGB();
      int var10008 = 1;
      int var17 = ColorUtils.transparency(var10005, 64);
      if (var4 != false) {
         var10004 = ((Module_5A0BAB)var10004).Rusherhack$41;
         Boolean var18 = (Boolean)Setting.getValue();
         if (Boolean.booleanValue() && var4 != false && var5.member_015B != null) {
            boolean var10009 = true;
            var10008 = 5 >> 2;
            int var10010 = 5 >> 2;
            int var11 = var17;
            int var12 = var10008;
            int var13 = var10010;
            IRenderer3D.drawBox(var5.member_015B, (var13 != 0), (var12 != 0), var11);
         }
      }

      if (var4 == false || ((Module_5A0BAB)var10004).GlobalsImpl8 != null) {
         ClientboundPlayerPositionPacket.change();
         Vec3 var6 = PositionMoveRotation.position();
         Boolean var10007 = (Boolean)Setting.getValue();
         BooleanSetting var20 = Boolean.booleanValue();
         if (var4 != false) {
            if (var20 != false) {
               boolean var10016 = true;
               IRenderer3D.drawBox(var6.x, var6.y, var6.z, 1.0, 2.0, 1.0, (3 >> 1 != 0), (3 >> 1 != 0), var17);
            }

            var20 = var5.member_01E3;
            Boolean var21 = (Boolean)Setting.getValue();
            Boolean.booleanValue();
         }

         if (var20 != false) {
            Float var22 = (Float)Setting.getValue();
            IRenderer3D.setLineWidth(Float.floatValue());
            Module_6E2431.Module_ADEFEA();
            Vec3 var10014 = Vec3.add(0.5, 1.0, 0.5);
            int var14 = var17;
            Vec3 var15 = var10014;
            IRenderer3D.drawLine(var6, var15, var14);
         }
      }

      IRenderer3D.end();
   }

   @Subscribe
   private void member_00D4(EventPacket$Receive var1) {
      int var4 = AutoEat.method_014C();
      Module_5A0BAB var6 = this;
      Packet var14;
      Object var10001 = (var14 = EventPacket.getPacket()) instanceof ClientboundPlayerPositionPacket;
      if (var4 == 0) {
         if (var10001 != 0) {
            ClientboundPlayerPositionPacket var18 = (ClientboundPlayerPositionPacket)var14;
            if (var4 != 0) {
               return;
            }

            if (var6.C_0258) {
               int var24 = 5 >> 2;
               ClientboundPlayerPositionPacket var11 = var18;
               var6.GlobalsImpl8 = var11;
               boolean var10004 = true;
               EventCancellable.setCancelled((var24 != 0));
               return;
            }

            return;
         }

         var10001 = var1;
         boolean var10002 = (var14 = EventPacket.getPacket()) instanceof ClientboundSoundPacket;
      }

      label94: {
         label79:
         if (var4 == 0) {
            if (var10001 != 0) {
               ClientboundSoundPacket var5 = (ClientboundSoundPacket)var14;
               var10001 = var6.Rusherhack$41;
               Boolean var20 = (Boolean)Setting.getValue();
               boolean var10003 = Boolean.booleanValue();
               if (var4 != 0) {
                  break label79;
               }

               if (var10003) {
                  ClientboundSoundPacket.getSound();
                  if (Holder.value() == SoundEvents.CHORUS_FRUIT_TELEPORT) {
                     new BlockPos();
                     Object var10008 = (int)ClientboundSoundPacket.getX();
                     this((int)ClientboundSoundPacket.getY(), (int)var5, (int)ClientboundSoundPacket.getZ());
                     Object var15 = var10008;
                     if (B.T((Vec3i)var10008) <= 1.0F) {
                        return;
                     }

                     Object var12 = var15;
                     var6.member_015B = (BlockPos)var12;
                     return;
                  }

                  return;
               }
            }

            var10001 = var1;
            Packet var21 = var14 = EventPacket.getPacket();
            if (var4 != 0) {
               break label94;
            }

            boolean var22 = var21 instanceof ClientboundTeleportEntityPacket;
         }

         if (var10001 == 0) {
            return;
         }

         var10001 = var14;
      }

      ClientboundTeleportEntityPacket var17 = (ClientboundTeleportEntityPacket)var10001;
      IFeature var19 = var6;
      if (var4 == 0) {
         var19 = var6.Rusherhack$41;
         Boolean var23 = (Boolean)Setting.getValue();
         if (!Boolean.booleanValue()) {
            return;
         }
      }

      Entity var16;
      if (((Module_5A0BAB)var19).member_015B != null && (var4 != 0 || (var16 = ClientLevel.a(ClientboundTeleportEntityPacket.id())) != null)) {
         double var10005 = BlockPos.getX();
         if (Math.sqrt(Entity.h(BlockPos.getY(), (double)var6.member_015B, BlockPos.getZ())) <= 1.0) {
            Object var13 = null;
            var6.member_015B = (BlockPos)var13;
         }
      }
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
