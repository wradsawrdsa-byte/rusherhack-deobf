package org.rusherhack.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.mojang.authlib.GameProfile;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.PrimitiveCodec;
import java.awt.Color;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.function.Function;
import java.util.stream.Stream;
import net.minecraft.class_10017;
import net.minecraft.class_10042;
import net.minecraft.class_1011;
import net.minecraft.class_10185;
import net.minecraft.class_10209;
import net.minecraft.class_10255;
import net.minecraft.class_1041;
import net.minecraft.class_11659;
import net.minecraft.class_11743;
import net.minecraft.class_11954;
import net.minecraft.class_12197;
import net.minecraft.class_12206;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1297;
import net.minecraft.class_1306;
import net.minecraft.class_1309;
import net.minecraft.class_1452;
import net.minecraft.class_1657;
import net.minecraft.class_1659;
import net.minecraft.class_1735;
import net.minecraft.class_1750;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1922;
import net.minecraft.class_1923;
import net.minecraft.class_1934;
import net.minecraft.class_1937;
import net.minecraft.class_20;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_239;
import net.minecraft.class_2394;
import net.minecraft.class_241;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_2586;
import net.minecraft.class_259;
import net.minecraft.class_2596;
import net.minecraft.class_2598;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_2818;
import net.minecraft.class_2824;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_315;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_342;
import net.minecraft.class_3486;
import net.minecraft.class_3532;
import net.minecraft.class_3545;
import net.minecraft.class_364;
import net.minecraft.class_3695;
import net.minecraft.class_3726;
import net.minecraft.class_3965;
import net.minecraft.class_3966;
import net.minecraft.class_4068;
import net.minecraft.class_408;
import net.minecraft.class_4184;
import net.minecraft.class_437;
import net.minecraft.class_4587;
import net.minecraft.class_4604;
import net.minecraft.class_5250;
import net.minecraft.class_5481;
import net.minecraft.class_5684;
import net.minecraft.class_634;
import net.minecraft.class_636;
import net.minecraft.class_638;
import net.minecraft.class_639;
import net.minecraft.class_640;
import net.minecraft.class_642;
import net.minecraft.class_703;
import net.minecraft.class_7172;
import net.minecraft.class_742;
import net.minecraft.class_744;
import net.minecraft.class_746;
import net.minecraft.class_757;
import net.minecraft.class_761;
import net.minecraft.class_765;
import net.minecraft.class_8000;
import net.minecraft.class_8685;
import net.minecraft.class_9145;
import net.minecraft.class_9323;
import net.minecraft.class_9334;
import net.minecraft.class_9779;
import net.minecraft.class_1297.class_5529;
import net.minecraft.class_303.class_7590;
import net.minecraft.class_338.class_12233;
import net.minecraft.class_7172.class_7174;
import net.minecraft.class_7172.class_7277;
import net.minecraft.class_7172.class_7303;
import net.minecraft.class_758.class_4596;
import org.joml.Matrix3x2fStack;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.joml.Vector4fc;
import org.lwjgl.glfw.GLFW;
import org.rusherhack.client.RusherhackImpl49;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.accessors.client.IMixinClientInput;
import org.rusherhack.client.api.accessors.client.IMixinKeyMapping;
import org.rusherhack.client.api.accessors.client.IMixinOptions;
import org.rusherhack.client.api.accessors.gui.IMixinChatComponent$DrawingBackgroundGraphicsAccess;
import org.rusherhack.client.api.accessors.gui.IMixinChatComponent$DrawingFocusedGraphicsAccess;
import org.rusherhack.client.api.accessors.render.IMixinLightTexture;
import org.rusherhack.client.api.accessors.world.IMixinLevel;
import org.rusherhack.client.api.events.client.EventQuit;
import org.rusherhack.client.api.events.client.EventQuit$Reason;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.client.chat.EventAddChat;
import org.rusherhack.client.api.events.client.chat.EventChatCommand;
import org.rusherhack.client.api.events.client.chat.EventChatMessage;
import org.rusherhack.client.api.events.client.input.EventInputTick;
import org.rusherhack.client.api.events.client.input.EventKeyboard;
import org.rusherhack.client.api.events.client.input.EventMouse$Key;
import org.rusherhack.client.api.events.client.input.EventMouse$Move;
import org.rusherhack.client.api.events.client.input.EventMouse$Scroll;
import org.rusherhack.client.api.events.client.screen.EventResizeDisplay;
import org.rusherhack.client.api.events.client.screen.EventScreen$BuildButtons;
import org.rusherhack.client.api.events.client.screen.EventScreen$Change;
import org.rusherhack.client.api.events.client.screen.EventScreen$Initialize;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.events.network.EventPlayerConnection;
import org.rusherhack.client.api.events.network.EventPlayerConnection$Action;
import org.rusherhack.client.api.events.player.EventInteract;
import org.rusherhack.client.api.events.player.EventInteract$Action;
import org.rusherhack.client.api.events.player.EventMove;
import org.rusherhack.client.api.events.player.EventMove$FallOnBlock;
import org.rusherhack.client.api.events.player.EventMove$Mount;
import org.rusherhack.client.api.events.player.EventTravel;
import org.rusherhack.client.api.events.player.EventTravel$Action;
import org.rusherhack.client.api.events.render.EventRender2D;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.events.render.EventRenderBlockEntity;
import org.rusherhack.client.api.events.render.EventRenderEntity;
import org.rusherhack.client.api.events.render.EventRenderEntity$Armor;
import org.rusherhack.client.api.events.render.EventRenderEntity$ItemFrameParts;
import org.rusherhack.client.api.events.render.EventRenderEntity$ItemFrameParts$Part;
import org.rusherhack.client.api.events.render.EventRenderEntity$Nametag;
import org.rusherhack.client.api.events.render.EventRenderEntity$Nametag$Check;
import org.rusherhack.client.api.events.render.EventRenderEntity$State;
import org.rusherhack.client.api.events.render.EventRenderScreen;
import org.rusherhack.client.api.events.render.EventRenderScreen$Background;
import org.rusherhack.client.api.events.world.EventChunk$Load;
import org.rusherhack.client.api.events.world.EventChunk$Unload;
import org.rusherhack.client.api.events.world.EventEntity$Add;
import org.rusherhack.client.api.events.world.EventEntity$Remove;
import org.rusherhack.client.api.events.world.EventLoadWorld;
import org.rusherhack.client.api.feature.command.arg.BlockReference;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.utils.ChatUtils;
import org.rusherhack.client.api.utils.PlayerUtils;
import org.rusherhack.client.api.utils.objects.PlayerInput;
import org.rusherhack.client.api.utils.objects.PlayerInput$Builder;
import org.rusherhack.client.impl.b;
import org.rusherhack.client.impl.Module_3A39C1;
import org.rusherhack.client.impl.Module_6562B6;
import org.rusherhack.client.impl.Ē;
import org.rusherhack.client.impl.Module_CDEB30;
import org.rusherhack.client.impl.Ž;
import org.rusherhack.client.impl.Module_DDD435;
import org.rusherhack.client.impl.Ʃ;
import org.rusherhack.client.impl.Ǒ;
import org.rusherhack.client.impl.Ȗ;
import org.rusherhack.client.impl.Ɉ;
import org.rusherhack.client.impl.Module_474312;
import org.rusherhack.client.impl.Module_8B4286;
import org.rusherhack.client.impl.Module_E42AA4;
import org.rusherhack.client.impl.Module_0FEF57;
import org.rusherhack.client.impl.Module_1ECB3E;
import org.rusherhack.client.impl.Ε;
import org.rusherhack.client.impl.Module_CC6D98;
import org.rusherhack.client.impl.EventImpl7;
import org.rusherhack.client.impl.Module_425F2B;
import org.rusherhack.client.impl.Module_0285D3;
import org.rusherhack.client.impl.Н;
import org.rusherhack.client.impl.Х;
import org.rusherhack.client.impl.RusherhackImpl4;
import org.rusherhack.client.impl.Module_7C0FA7;
import org.rusherhack.client.impl.Module_43DA93;
import org.rusherhack.client.impl.Render$18;
import org.rusherhack.client.impl.Module_E99F29;
import org.rusherhack.client.impl.Ӹ;
import org.rusherhack.client.impl.Module_E56D34;
import org.rusherhack.client.impl.Բ;
import org.rusherhack.client.impl.Module_B1E7B6;
import org.rusherhack.client.impl.Module_ADEFEA;
import org.rusherhack.client.impl.events.game.D;
import org.rusherhack.client.impl.events.game.EventImpl5;
import org.rusherhack.client.impl.events.game.EventImpl12;
import org.rusherhack.client.impl.events.game.Game$7;
import org.rusherhack.client.impl.events.game.EventCancellableImpl16;
import org.rusherhack.client.impl.events.game.EventImpl3;
import org.rusherhack.client.impl.events.game.EventImpl11;
import org.rusherhack.client.impl.events.game.EventCancellableImpl20;
import org.rusherhack.client.impl.events.game.EventCancellableImpl10;
import org.rusherhack.client.impl.events.game.Game$6;
import org.rusherhack.client.impl.events.game.EventImpl;
import org.rusherhack.client.impl.events.game.C_0247;
import org.rusherhack.client.impl.events.game.EventImpl4;
import org.rusherhack.client.impl.events.game.EventCancellableImpl17;
import org.rusherhack.client.impl.events.game.Game$4;
import org.rusherhack.client.impl.events.game.C_02B3;
import org.rusherhack.client.impl.events.game.Μ;
import org.rusherhack.client.impl.events.game.EventCancellableImpl9;
import org.rusherhack.client.impl.events.game.EventCancellableImpl18;
import org.rusherhack.client.impl.events.game.EventCancellableImpl5;
import org.rusherhack.client.impl.events.game.C_0448;
import org.rusherhack.client.impl.events.game.Game$2;
import org.rusherhack.client.impl.events.game.EventCancellableImpl6;
import org.rusherhack.client.impl.events.game.EventImpl6;
import org.rusherhack.client.impl.events.game.Game$5;
import org.rusherhack.client.impl.events.game.C_0550;
import org.rusherhack.client.impl.events.game.Game$3;
import org.rusherhack.client.impl.events.game.render.EventRenderFog;
import org.rusherhack.client.impl.events.game.render.Render$25;
import org.rusherhack.client.impl.events.game.render.EventCancellableImpl;
import org.rusherhack.client.impl.events.game.render.Event$3;
import org.rusherhack.client.impl.events.game.render.C_015E;
import org.rusherhack.client.impl.events.game.render.C_016D;
import org.rusherhack.client.impl.events.game.render.C_0257;
import org.rusherhack.client.impl.events.game.render.Event$2;
import org.rusherhack.client.impl.events.game.render.EventCancellable$3;
import org.rusherhack.client.impl.events.game.render.C_03B6;
import org.rusherhack.client.impl.events.game.render.EventCancellable$4;
import org.rusherhack.client.impl.events.game.render.C_0407;
import org.rusherhack.client.impl.events.game.render.EventCancellableImpl14;
import org.rusherhack.client.impl.events.game.render.EventCancellableImpl12;
import org.rusherhack.client.impl.events.game.render.EventCancellableImpl4;
import org.rusherhack.client.impl.events.game.render.C_0473;
import org.rusherhack.client.impl.events.game.render.Render$27;
import org.rusherhack.client.impl.events.game.render.EventCancellable$2;
import org.rusherhack.client.impl.events.game.render.EventCancellableImpl2;
import org.rusherhack.client.impl.events.game.render.C_0531;
import org.rusherhack.client.impl.events.game.render.C_0543;
import org.rusherhack.client.impl.events.game.render.Render$17;
import org.rusherhack.client.impl.render.RenderImpl4;
import org.rusherhack.client.impl.render.Renderer3DImpl;
import org.rusherhack.core.event.EventBus;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.Event;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.core.utils.MathUtils;
import org.rusherhack.mixin.duck.ExtBlockEntityRenderState;
import org.rusherhack.mixin.duck.ExtEntityRenderState;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

public final class MixinHelper implements Globals {
   private static boolean JsonSerializableImpl2;
   private static final boolean Game$7 = String.equalsIgnoreCase(BlockReference.$("#\u001c\"\u000b"));
   private static boolean Ѱ;
   public static boolean ShortListHudElementImpl7;
   private static class_1297 Module_F4C8D7 = null;
   private static final HashMap<String, class_3545<Runnable, Runnable>> б = new HashMap<>();
   private static boolean Մ;
   private static double П;
   private static double Rusherhack$46;
   private static double C_03B6;
   public static Color EventCancellableImpl14 = null;
   public static boolean C_01D6;
   private static class_1297 Ε = null;
   private static float CommandImpl;
   private static boolean Render$4;
   private static boolean Ŕ;
   private static float ȏ;
   private static boolean C_022D;
   private static String[] ӳ;
   private static final Map d = new HashMap(13);
   private static final String gPJN = "803cc37e68e9bdab3d82a87d802b6b4114816b03";

   public static void onEntityFallOnBlock(class_1297 var0, class_2248 var1) {
      class_2248 var9 = var1;
      if (class_1297.equals(Globals.mc.field_1724)) {
         EventMove$FallOnBlock var10002 = new EventMove$FallOnBlock();
         this(Globals.mc.field_1724, class_746.method_18798());
         EventMove$FallOnBlock var10 = var10002;
         Stage var8 = Stage.PRE;
         EventBus.post(var10, var8);
         class_746.method_18799(EventMove.getMotion());
      }
   }

   public static void onEntityStep(class_1297 var0, double var1, int var3) {
      String[] var6 = C_00CC();
      class_1297 var7 = var0;
      class_1297 var10000 = var7;
      if (var6 == null) {
         if (!(var7 instanceof class_1309)) {
            return;
         }

         var10000 = var7;
      }

      var0 = (class_1309)var10000;
      EventImpl5 var10001 = new EventImpl5(var0, (float)var1);
      Stage var12 = Stage.getStage(var3);
      EventBus.post(var10001, var12);
   }

   public static boolean shouldTridentBoost() {
      String[] var2 = C_00CC();
      boolean var10001 = ToggleableModule.isToggled();
      if (var2 == null) {
         if (var10001) {
            BooleanSetting var4 = Module_474312.EventCancellableImpl9.Module_6E2431;
            Boolean var10002 = (Boolean)Setting.getValue();
            boolean var10003 = Boolean.booleanValue();
            if (var2 != null) {
               return (boolean)var4;
            }

            if (var10003) {
               int var10005 = 5 >> 2;
               return (5 >> 2 != 0);
            }
         }

         var10001 = false;
         boolean var3 = true;
      }

      return var10001;
   }

   public static void sendPacket(class_2596<?> var0, CallbackInfo var1, boolean var2) {
      String[] var5 = C_00CC();
      class_2596 var6 = var0;
      if (var6 != null) {
         class_310 var10000 = Globals.mc;
         if (var5 == null) {
            if (Globals.mc.field_1724 == null) {
               return;
            }

            var10000 = Globals.mc;
         }

         if (var10000.field_1687 != null) {
            Stage var13 = var2 ? Stage.POST : Stage.PRE;
            EventPacket$Send var12 = new EventPacket$Send(var6);
            Stage var11 = var13;
            EventBus.post(var12, var11);
            if (EventCancellable.isCancelled()) {
               CallbackInfo.cancel();
            }

            return;
         }
      }
   }

   public static void Ϯ(CallbackInfoReturnable<Float> var0) {
      String[] var3 = C_00CC();
      BooleanSetting var10001 = ToggleableModule.isToggled();
      if (var3 == null) {
         if (var10001 == false) {
            return;
         }

         var10001 = Render$18.TextHudElementImpl.Щ;
         Boolean var10002 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      if (var10001 != false) {
         CallbackInfoReturnable.setReturnValue(1.0F);
      }
   }

   public static void spawnItemParticles(class_1799 var0, CallbackInfo var1) {
      class_1799.method_57353();
      if (class_9323.method_57832(class_9334.field_50075)) {
         C_015E var5 = new C_015E();
         EventBus.post(var5);
         if (EventCancellable.isCancelled()) {
            CallbackInfo.cancel();
         }
      }
   }

   public static void onScreenInit(class_437 var0, List<class_4068> var1, int var2, boolean var3) {
      List var14 = var1;
      class_437 var16 = var0;
      String[] var18 = C_00CC();
      EventScreen$BuildButtons var15 = new EventScreen$BuildButtons(var16, var14);
      String[] var6 = var18;
      if (var6 == null) {
         if (!var3) {
            EventScreen$Initialize var17 = new EventScreen$Initialize(var16);
            Stage var12 = Stage.getStage(var2);
            EventBus.post(var17, var12);
            Stage var13 = Stage.getStage(var2);
            EventBus.post(var15, var13);
            return;
         }

         Stage var11 = Stage.getStage(var2);
         EventBus.post(var15, var11);
      }
   }

   public static class_11743 getEndFlashState(class_11743 var0) {
      String[] var3 = C_00CC();
      if (var3 != null || Module_6562B6.Module_DDD435 != null) {
         BooleanSetting var10001 = ToggleableModule.isToggled();
         if (var3 == null) {
            if (var10001 == false) {
               return var0;
            }

            var10001 = Module_6562B6.Module_DDD435.C_03F3;
            Boolean var10002 = (Boolean)Setting.getValue();
            Boolean.booleanValue();
         }

         if (var10001 != false) {
            return null;
         }
      }

      return var0;
   }

   public static boolean isUsingPortalGui() {
      return ToggleableModule.isToggled();
   }

   public static void onContainerClose(CallbackInfoReturnable<Boolean> var0) {
      EventCancellableImpl20 var4 = new EventCancellableImpl20();
      EventBus.post(var4);
      if (EventCancellable.isCancelled()) {
         int var10005 = 3 & 5;
         CallbackInfoReturnable.setReturnValue(true & true);
      }
   }

   public static boolean shouldAddExplosionEffect() {
      C_0531 var3 = new C_0531();
      C_00CC();
      EventBus var10001 = RusherhackImpl49.Վ;
      EventBus.post(var3);
      EventBus var2 = var10001;
      boolean var10002 = EventCancellable.isCancelled();
      if (var2 == null) {
         if (!var10002) {
            int var4 = 2 ^ 3;
            return true ^ true;
         }

         var10002 = false;
         boolean var10004 = true;
      }

      return var10002;
   }

   public static boolean shouldCancelBaseFeatureRendering() {
      return ShortListHudElementImpl7;
   }

   public static void resizeDisplay() {
      EventBus.post(new EventResizeDisplay());
   }

   public static Object[] shouldRenderChatBackground(class_7590 var0, class_332 var1, int var2, int var3, int var4, int var5, int var6) {
      class_332 var10 = var1;
      class_7590 var12 = var0;
      C_00CC();
      EventCancellable$2 var11 = new EventCancellable$2(var12, var10, var2, var3, var4, var5, var6);
      EventBus.post(var11);
      int var10003 = 1;
      Object[] var10001 = new Object[3];
      var10003 = true;
      var10003 = 3 ^ 3;
      int var10005 = 1;
      if (!EventCancellable.isCancelled()) {
         var10005 = 5 >> 2;
         int var10007 = 5 >> 2;
      } else {
         var10005 = 0;
         boolean var19 = true;
      }

      ((Object[])var10003)[var11] = (int)Boolean.valueOf((var10005 != 0));
      boolean var16 = true;
      int var10006 = 1;
      int[] var10004 = new int[4];
      var10006 = true;
      var10006 = 3 & 4;
      int var10008 = 1;
      ((Object[])var10006)[var11] = EventCancellable$2.ƥ();
      var10008 = 4 ^ 5;
      boolean var10010 = true;
      ((Object[])var10008)[var11] = EventCancellable$2.Ћ();
      boolean var10011 = true;
      ((Object[])2)[var11] = (Object)EventCancellable$2.C_03D8();
      boolean var10012 = true;
      ((Object[])3)[var11] = (Object)EventCancellable$2.Ж();
      var10004[var10004] = (int)var10004;
      var10010 = true;
      ((Object[])2)[var11] = (Object)EventCancellable$2.C_04E7();
      return var10004;
   }

   public static void onRenderBeaconBeam(CallbackInfo var0) {
      String[] var3 = C_00CC();
      if (var3 != null || ToggleableModule.isToggled()) {
         Module_6562B6.Render$21(var0);
      }
   }

   public static boolean isUsingNoSlowSneak() {
      return Module_CC6D98.JsonConfigurationImpl2();
   }

   public static void onRegisterPacket(class_2598 var0, class_9145 var1) {
      String[] var4 = C_00CC();
      class_9145 var5 = var1;
      class_2598 var6 = var0;
      if (var6 == class_2598.field_11942) {
         RusherhackImpl4.Rusherhack$97(var5);
      } else {
         if (var6 == class_2598.field_11941) {
            RusherhackImpl4.CommandImpl(var5);
         }
      }
   }

   public static int getTabListItemColor(class_315 var0, int var1) {
      String[] var4 = C_00CC();
      int var5 = var1;
      class_315 var6 = var0;
      class_315 var10001 = ToggleableModule.isToggled();
      if (var4 == null) {
         if (var10001 != 0) {
            BooleanSetting var7 = Module_43DA93.v.ϑ;
            Boolean var10002 = (Boolean)Setting.getValue();
            boolean var10003 = Boolean.booleanValue();
            if (var4 != null) {
               return (int)var7;
            }

            if (var10003) {
               return ColorSetting.getValueRGB();
            }
         }

         var10001 = var6;
         class_315.method_19344(var5);
      }

      return (int)var10001;
   }

   public static void onTick(int var0) {
      String[] var3 = C_00CC();
      Object var4 = var0;
      class_3695 var10000 = (class_3695)var4;
      if (var3 == null) {
         if (var4 == 0) {
            class_310 var11 = Globals.mc;
            if (var3 == null) {
               if (Globals.mc.field_1687 == null) {
                  return;
               }

               var11 = Globals.mc;
            }

            if (var11.field_1724 == null) {
               return;
            }
         }

         var10000 = class_10209.method_64146();
         class_3695.method_15396(BlockReference.$("\u001c\"\u001d?\u000b%\u00066\r<1#\u00074\u0005"));
      }

      Stage var10 = Stage.getStage((int)var10000);
      EventUpdate var10001 = new EventUpdate();
      Stage var9 = var10;
      EventBus.post(var10001, var9);
      class_10209.method_64146();
      class_3695.method_15407();
   }

   public static void onGameShutdown() {
      RusherhackImpl49.a();
   }

   public static void addParticle(class_2394 var0, double var1, double var3, double var5, CallbackInfoReturnable<class_703> var7) {
      class_2394 var9 = var0;
      Render$27 var8 = new Render$27(var9, var1, var3, var5);
      EventBus.post(var8);
      if (EventCancellable.isCancelled()) {
         CallbackInfoReturnable.setReturnValue(null);
      }
   }

   public static void getMapDecorations(CallbackInfoReturnable<Iterable<class_20>> var0) {
      String[] var3 = C_00CC();
      if (var3 != null || ToggleableModule.isToggled()) {
         Module_6562B6.JsonConfigurationImpl(var0);
      }
   }

   public static void onRenderTooltip(class_332 var0, List<class_5684> var1, int var2, int var3, class_8000 var4, int var5, CallbackInfo var6) {
      List var14 = var1;
      class_332 var16 = var0;
      EventCancellableImpl12 var15 = new EventCancellableImpl12(var16, var14, var2, var3, var4);
      Stage var13 = Stage.getStage(var5);
      EventBus.post(var15, var13);
      if (EventCancellable.isCancelled()) {
         CallbackInfo.cancel();
      }
   }

   public static void getBlockCollisionShape(class_2338 var0, class_2680 var1, class_3726 var2, CallbackInfoReturnable<class_265> var3) {
      String[] var6 = C_00CC();
      class_2680 var7 = var1;
      class_2338 var9 = var0;
      if (Մ) {
         class_310 var10 = Globals.mc;
         if (var6 == null) {
            if (Globals.mc.field_1724 == null) {
               return;
            }

            var10 = Globals.mc;
         }

         if (var10.field_1687 != null) {
            EventCancellableImpl9 var10001 = new EventCancellableImpl9();
            this(var7, var2, var3, (class_265)CallbackInfoReturnable.getReturnValue());
            EventCancellableImpl9 var8 = var10001;
            EventBus.post(var8);
            if (var6 == null) {
               if (EventCancellable.isCancelled()) {
                  CallbackInfoReturnable.setReturnValue(class_259.method_1073());
                  return;
               }

               CallbackInfoReturnable.setReturnValue(EventCancellableImpl9.C_044B());
            }

            return;
         }
      }
   }

   public static void multiTaskHook(int var0, CallbackInfoReturnable<Boolean> var1) {
      String[] var4 = C_00CC();
      int var5 = var0;
      int var10001 = ToggleableModule.isToggled();
      if (var4 == null) {
         if (var10001 == 0) {
            return;
         }

         var10001 = var5;
      }

      label54: {
         int var10002 = -1;
         int var10004 = 1;
         if (var4 == null) {
            if (var10001 == -1) {
               Render$4 = ((2 ^ 3) != 0);
               return;
            }

            var10001 = var5;
            if (var4 != null) {
               break label54;
            }

            var10002 = 2 ^ 3;
            var10004 = 2 ^ 3;
         }

         if (var10001 == var10002) {
            var10001 = 3 & 4;
            boolean var10003 = true;
            Render$4 = (var10001 != 0);
            return;
         }

         var10001 = var5;
      }

      if (var4 == null) {
         if (var10001 != 0) {
            return;
         }

         var10001 = Render$4;
      }

      if (var10001 != 0) {
         int var7 = 5 >> 3;
         boolean var9 = true;
         CallbackInfoReturnable.setReturnValue(Boolean.valueOf((var7 != 0)));
      }
   }

   public static EventRenderFog onSetupFog(
      class_4596 var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10
   ) {
      float var11 = var1;
      class_4596 var13 = var0;
      EventRenderFog var12 = new EventRenderFog(var13, var5, var6, var7, var8, var9, var10, var11, var2, var3, var4);
      EventBus.post(var12);
      return var12;
   }

   public static void onRenderEntityState(class_1297 var0, float var1, CallbackInfoReturnable<class_10017> var2) {
      float var3 = var1;
      class_1297 var5 = var0;
      EventRenderEntity$State var10001 = new EventRenderEntity$State();
      this(var2, (class_10017)CallbackInfoReturnable.getReturnValue(), var3);
      EventRenderEntity$State var4 = var10001;
      EventBus.post(var4);
   }

   public static void onHitBlock(class_2338 var0, class_2350 var1, CallbackInfoReturnable<Boolean> var2, int var3) {
      label29: {
         class_2350 var12 = var1;
         class_2338 var14 = var0;
         String[] var15 = C_00CC();
         Game$7 var13 = new Game$7(var14, var12);
         String[] var6 = var15;
         Stage var11 = Stage.getStage(var3);
         EventBus.post(var13, var11);
         CallbackInfoReturnable var10002 = EventCancellable.isCancelled();
         if (var6 == null) {
            if (var10002 == false) {
               return;
            }

            var10002 = var2;
            if (var6 != null) {
               break label29;
            }

            CallbackInfoReturnable.isCancellable();
         }

         if (var10002 == false) {
            return;
         }
      }

      int var10005 = 3 & 5;
      CallbackInfoReturnable.setReturnValue(true & true);
   }

   public static boolean isSpectator(boolean var0) {
      String[] var3 = C_00CC();
      boolean var4 = var0;
      if (Game$7) {
         return var4;
      } else {
         C_0407 var5 = new C_0407();
         EventBus.post(var5);
         if (EventCancellable.isCancelled()) {
            int var10004 = 4 ^ 5;
            return true ^ true;
         } else {
            return var4;
         }
      }
   }

   public static void onCameraSetup(class_4184 var0, class_1297 var1, int var2) {
      Object var14;
      label40: {
         class_4184 var6 = var0;
         C_00CC();
         Render$17 var12 = new Render$17(var6, var1);
         EventBus var10001 = RusherhackImpl49.Վ;
         Stage var11 = Stage.getStage(var2);
         EventBus.post(var12, var11);
         EventBus var5 = var10001;
         int var13 = var2;
         var14 = -1;
         int var10004 = 1;
         if (var5 == null) {
            if (var2 == -1) {
               var14 = Render$17.ʄ();
               if (var5 != null) {
                  break label40;
               }

               if (var14 != var1) {
                  var14 = Globals.mc;
                  class_310.method_1560();
                  break label40;
               }

               return;
            }

            var13 = var2;
            var14 = 3 & 5;
            var10004 = 3 & 5;
         }

         if (var13 == var14 && Ε != null) {
            class_310.method_1504(Ε);
            Ε = null;
         }

         return;
      }

      Ε = (class_1297)var14;
      class_310.method_1504(Render$17.ʄ());
   }

   public static void getMaxInventoryArmorSlotStackSize(CallbackInfoReturnable<Integer> var0) {
      String[] var3 = C_00CC();
      BooleanSetting var10001 = ToggleableModule.isToggled();
      if (var3 == null) {
         if (var10001 == false) {
            return;
         }

         var10001 = Module_E56D34.կ.Module_B25C0B;
         Boolean var10002 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      if (var10001 != false) {
         boolean var10004 = true;
         CallbackInfoReturnable.setReturnValue(64);
      }
   }

   public static void preStupidArrowKeyShitInScreens(CallbackInfoReturnable<Boolean> var0) {
      String[] var3 = C_00CC();
      if (var3 != null || ToggleableModule.isToggled()) {
         Module_E99F29.ResizeableWindowImpl4(var0);
      }
   }

   public static void onScreenshot(class_1011 var0, CallbackInfo var1) {
      class_1011 var4 = var0;
      EventCancellableImpl6 var5 = new EventCancellableImpl6(var4);
      EventBus.post(var5);
      if (EventCancellable.isCancelled()) {
         CallbackInfo.cancel();
      }
   }

   public static void onUnloadChunk(int var0, int var1, CallbackInfo var2) {
      int var3 = var1;
      var1 = var0;
      EventBus.post(new EventChunk$Unload(new class_1923(var1, var3)));
   }

   public static class_1297 getCurrentRenderEntity() {
      return Module_F4C8D7;
   }

   public static void onEntityPushed(class_1297 var0, double var1, double var3, double var5, CallbackInfo var7) {
      if (class_1297.equals(Globals.mc.field_1724)) {
         EventCancellableImpl10 var8 = new EventCancellableImpl10(C_02B3.ENTITY);
         EventBus.post(var8);
         if (EventCancellable.isCancelled()) {
            CallbackInfo.cancel();
         }
      }
   }

   public static void getDayTime(CallbackInfoReturnable<Long> var0) {
      String[] var3 = C_00CC();
      if ((var3 != null || Module_8B4286.ȓ != null) && ToggleableModule.isToggled()) {
         CallbackInfoReturnable.setReturnValue(Module_8B4286.Render$24());
      }
   }

   public static void onRender2D(class_332 var0, float var1, int var2) {
      int var10 = var2;
      class_332 var13 = var0;
      Stage var11 = Stage.getStage(var10);
      class_10209.method_64146();
      class_3695.method_15396("rusherhack_render2d_" + Stage.name());
      class_332.method_51448();
      Matrix3x2fStack.pushMatrix();
      EventRender2D var12 = new EventRender2D(var13, var1);
      Stage var9 = var11;
      EventBus.post(var12, var9);
      class_332.method_51448();
      Matrix3x2fStack.popMatrix();
      class_10209.method_64146();
      class_3695.method_15407();
   }

   public static boolean onRenderEntity(
      class_1297 var0, class_10017 var1, double var2, double var4, double var6, class_4587 var8, class_11659 var9, CallbackInfo var10, int var11
   ) {
      String[] var14;
      class_1297 var17;
      float var25;
      label66: {
         var14 = C_00CC();
         var17 = var0;
         class_10017 var10000 = var1;
         if (var14 == null) {
            if (!(var1 instanceof class_10042)) {
               var25 = 0.0F;
               break label66;
            }

            var10000 = var1;
         }

         var25 = ((class_10042)var10000).field_53447;
      }

      float var15;
      String[] var10001;
      label60: {
         var15 = var25;
         class_10017 var26 = var1;
         var10001 = var14;
         if (var14 == null) {
            if (!(var1 instanceof ExtEntityRenderState)) {
               var25 = 0.0F;
               break label60;
            }

            var26 = var1;
         }

         ExtEntityRenderState var23 = (ExtEntityRenderState)var26;
         var10001 = ExtEntityRenderState.rusherhack$getPartialTick();
      }

      label69: {
         String[] var16 = var10001;
         var24 = new EventRenderEntity(var17, var1, var2, var4, var6, var15, (float)var16, var8, var9, var1.field_61820);
         Stage var22 = Stage.getStage(var11);
         EventBus.post(var24, var22);
         int var10002 = var11;
         int var10003 = -1;
         int var10005 = 1;
         if (var14 == null) {
            if (var11 == -1) {
               Module_F4C8D7 = var17;
               break label69;
            }

            var10002 = var11;
            var10003 = 2 ^ 3;
            var10005 = 2 ^ 3;
         }

         if (var10002 == var10003) {
            Module_F4C8D7 = null;
         }
      }

      EventRenderEntity var28 = EventCancellable.isCancelled();
      if (var14 == null) {
         if (var28 != false) {
            CallbackInfo.cancel();
         }

         var28 = var24;
         EventRenderEntity.shouldRenderModel();
      }

      if (!Setting.ResizeableWindowImpl3()) {
         X(new String[1]);
      }

      return (boolean)var28;
   }

   public static void onInteract(class_1657 var0, class_1297 var1, class_3966 var2, class_1268 var3, CallbackInfoReturnable<class_1269> var4, int var5) {
      String[] var8 = C_00CC();
      class_3966 var23 = var2;
      class_1657 var25 = var0;
      EventInteract var10001 = new EventInteract();
      boolean var10005 = class_1657.method_21823();
      EventInteract$Action var10006;
      class_3966 var10007;
      if (var23 == null) {
         var10006 = EventInteract$Action.INTERACT;
         var10007 = var23;
      } else {
         var10006 = EventInteract$Action.INTERACT_AT;
         var10007 = var23;
      }

      this(var3, var25, var10005, var10006, var10007);
      EventInteract var9 = var10001;
      Stage var14 = Stage.getStage((int)var5);
      EventBus.post(var9, var14);
      EventInteract var10003 = EventCancellable.isCancelled();
      if (var8 == null) {
         if (var10003 != 0) {
            CallbackInfoReturnable.setReturnValue(class_1269.field_5814);
            CallbackInfoReturnable.cancel();
            return;
         }

         var10003 = (EventInteract)var5;
      }

      int var10004 = -1;
      boolean var26 = true;
      if (var8 == null) {
         if (var10003 != -1) {
            return;
         }

         var10003 = var9;
         var10004 = EventInteract.isUsingSecondaryAction();
         class_1657.method_21823();
      }

      if (var10003 != var10004) {
         if (var8 == null && var23 == null) {
            boolean var27 = EventInteract.isUsingSecondaryAction();
            class_1268 var15 = var3;
            boolean var16 = var27;
            class_634.method_52787(class_2824.method_34207((class_1297)var9, var16, var15));
            Object var28;
            if (class_636.method_2920() == class_1934.field_9219) {
               var28 = class_1269.field_5811;
            } else {
               var28 = var25;
               class_1268 var17 = var3;
               class_1657.method_7287(var1, var17);
            }

            CallbackInfoReturnable.setReturnValue(var28);
         } else {
            class_3966.method_17784();
            class_1297.method_23317();
            class_243 var24 = class_243.method_1023(class_1297.method_23318(), (double)var1, class_1297.method_23321());
            boolean var10011 = EventInteract.isUsingSecondaryAction();
            class_243 var18 = var24;
            class_1268 var19 = var3;
            boolean var20 = var10011;
            class_634.method_52787(class_2824.method_34208((class_1297)var9, var20, var19, var18));
            Object var10012;
            if (class_636.method_2920() == class_1934.field_9219) {
               var10012 = class_1269.field_5811;
            } else {
               var10012 = var1;
               class_1268 var21 = var3;
               class_243 var22 = var24;
               class_1297.method_5664(var25, var22, var21);
            }

            CallbackInfoReturnable.setReturnValue(var10012);
         }

         CallbackInfoReturnable.cancel();
      }
   }

   public static Vector4fc getGlintColorModulator(Vector4fc var0, String var1) {
      String[] var4 = C_00CC();
      String var5 = var1;
      Vector4fc var7 = var0;
      if ((var4 != null || Module_0FEF57.DataOutputImpl != null) && ToggleableModule.isToggled() && (var4 != null || var5 != null)) {
         ColorSetting var10002 = String.contains(BlockReference.$("\t;\u00079\u001a"));
         if (var4 == null) {
            if (var10002 == 0) {
               return var7;
            }

            var10002 = Module_0FEF57.r;
            ColorSetting.getValueRGB();
         }

         float[] var6 = ColorUtils.getRGBA((int)var10002);
         Boolean var10003 = (Boolean)Setting.getValue();
         if (Boolean.booleanValue()) {
            int var11 = 2 & 5;
            boolean var13 = true;
            float var8 = 0.35F + var6[var11] * 1.65F;
            int var14 = 4 ^ 5;
            float var9 = 0.35F + var6[4 ^ 5] * 1.65F;
            boolean var16 = true;
            float var12 = 0.35F + var6[2] * 1.65F;
            var16 = true;
            return new Vector4f(var8, var9, var12, var6[3]);
         } else {
            int var10008 = 5 >> 3;
            boolean var10010 = true;
            float var10006 = (1.0F + var6[var10008]) * 0.5F;
            int var10011 = 5 >> 2;
            float var10007 = (1.0F + var6[5 >> 2]) * 0.5F;
            boolean var10012 = true;
            float var10 = (1.0F + var6[2]) * 0.5F;
            var10012 = true;
            return new Vector4f(var10006, var10007, var10, var6[3]);
         }
      } else {
         return var7;
      }
   }

   public static void onRenderHotbarItem(class_332 var0, int var1, int var2, float var3, class_1799 var4, CallbackInfo var5, int var6) {
      int var14 = var1;
      class_332 var16 = var0;
      Event$2 var15 = new Event$2(var16, var14, var2, var3, var4);
      Stage var13 = Stage.getStage(var6);
      EventBus.post(var15, var13);
   }

   public static class_2561 onRenderEntityNametag(class_1297 var0, class_2561 var1, class_4587 var2, class_11659 var3, int var4, CallbackInfo var5, int var6) {
      String[] var9 = C_00CC();
      class_2561 var15 = var1;
      class_1297 var17 = var0;
      if (var17 == null) {
         return var15;
      }

      EventRenderEntity$Nametag var16 = new EventRenderEntity$Nametag(var17, var15, var2, var3, var4);
      Stage var14 = Stage.getStage(var6);
      EventBus.post(var16, var14);
      if (var9 == null && EventCancellable.isCancelled()) {
         CallbackInfo.cancel();
      }

      return EventRenderEntity$Nametag.getDisplayName();
   }

   public static class_1297 getCameraEntityForPick(class_310 var0) {
      String[] var3 = C_00CC();
      if (var3 != null || Module_E42AA4.հ != null) {
         Module_E42AA4 var10001 = ToggleableModule.isToggled();
         if (var3 == null) {
            if (var10001 == false) {
               return class_310.method_1560();
            }

            var10001 = Module_E42AA4.հ;
            Module_E42AA4.Module_704912();
         }

         if (var10001 != false) {
            return var0.field_1724;
         }
      }

      return class_310.method_1560();
   }

   public static void loadWorld(boolean var0) {
      EventLoadWorld var10001 = new EventLoadWorld();
      Stage var7 = var0 ? Stage.PRE : Stage.POST;
      EventBus.post(var10001, var7);
   }

   public static void getPlayerSkin(CallbackInfoReturnable<class_8685> var0, class_742 var1, class_640 var2) {
      class_742 var3 = var1;
      CallbackInfoReturnable var5 = var0;
      if (var2 != null) {
         EventImpl4 var10001 = new EventImpl4();
         this((class_8685)CallbackInfoReturnable.getReturnValue(), var3, var2);
         EventImpl4 var4 = var10001;
         EventBus.post(var4);
         if (EventImpl4.Render$17()) {
            CallbackInfoReturnable.setReturnValue(EventImpl4.C_0478());
         }
      }
   }

   public static void onCompleteUsingItem(class_1309 var0, class_1799 var1, int var2) {
      class_1799 var10 = var1;
      class_1309 var12 = var0;
      EventImpl12 var11 = new EventImpl12(var12, var10);
      Stage var9 = Stage.getStage(var2);
      EventBus.post(var11, var9);
   }

   public static double getEntityReach(double param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IllegalStateException: Invalid switch case set: [[const(1)], [const(2)], [null]] for selector of type [I
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchHeadExprent.checkExprTypeBounds(SwitchHeadExprent.java:63)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarTypeProcessor.checkTypeExpr(VarTypeProcessor.java:156)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarTypeProcessor.checkTypeExprent(VarTypeProcessor.java:137)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarTypeProcessor.lambda$processVarTypes$2(VarTypeProcessor.java:125)
      //   at org.jetbrains.java.decompiler.modules.decompiler.flow.DirectGraph.iterateExprents(DirectGraph.java:114)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarTypeProcessor.processVarTypes(VarTypeProcessor.java:125)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarTypeProcessor.calculateVarTypes(VarTypeProcessor.java:44)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarVersionsProcessor.setVarVersions(VarVersionsProcessor.java:68)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarProcessor.setVarVersions(VarProcessor.java:47)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:241)
      //
      // Bytecode:
      // 00: invokestatic org/rusherhack/mixin/MixinHelper.C_00CC ()[Ljava/lang/String;
      // 03: astore 4
      // 05: getstatic org/rusherhack/client/impl/ʤ.Ų Lorg/rusherhack/client/impl/ʤ;
      // 08: invokestatic org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 0b: aload 4
      // 0d: ifnonnull 3d
      // 10: ifeq 8c
      // 13: goto 1d
      // 16: checkcast java/lang/MatchException
      // 19: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1c: athrow
      // 1d: getstatic org/rusherhack/mixin/Mixin.k [I
      // 20: getstatic org/rusherhack/client/impl/ʤ.Ų Lorg/rusherhack/client/impl/ʤ;
      // 23: checkcast org/rusherhack/client/impl/ʤ
      // 26: getfield org/rusherhack/client/impl/ʤ.Ȳ Lorg/rusherhack/core/setting/EnumSetting;
      // 29: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2c: checkcast org/rusherhack/client/impl/C_0183
      // 2f: invokestatic org/rusherhack/client/impl/C_0183.ordinal ()I
      // 32: iaload
      // 33: goto 3d
      // 36: checkcast java/lang/MatchException
      // 39: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 3c: athrow
      // 3d: lookupswitch 27 2 1 44 2 75
      // 58: new java/lang/MatchException
      // 5b: dup
      // 5c: aconst_null
      // 5d: dup
      // 5e: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 61: athrow
      // 62: checkcast java/lang/MatchException
      // 65: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 68: athrow
      // 69: getstatic org/rusherhack/client/impl/ʤ.Ų Lorg/rusherhack/client/impl/ʤ;
      // 6c: bipush 0
      // 6d: ifne 6c
      // 70: checkcast org/rusherhack/client/impl/ʤ
      // 73: getfield org/rusherhack/client/impl/ʤ.ț Lorg/rusherhack/core/setting/NumberSetting;
      // 76: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 79: checkcast java/lang/Float
      // 7c: invokestatic java/lang/Float.floatValue ()F
      // 7f: f2d
      // 80: dreturn
      // 81: checkcast java/lang/MatchException
      // 84: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 87: athrow
      // 88: ldc2_w 128.0
      // 8b: dreturn
      // 8c: dload 0
      // 8d: dreturn
   }

   public static boolean shouldRenderString(class_12233 var0, class_332 var1, class_327 var2, class_5481 var3, int var4, int var5, int var6, class_7590 var7) {
      class_332 var11 = var1;
      class_12233 var13 = var0;
      C_00CC();
      EventCancellable$3 var12 = new EventCancellable$3(var13, var11, var3, var7, var4, var5, var6);
      EventBus.post(var12);
      if (!EventCancellable.isCancelled()) {
         int var14 = 4 ^ 5;
         return true ^ true;
      } else {
         boolean var10004 = true;
         return false;
      }
   }

   public static class_1297 getEntityRenderStateEntity(class_10017 var0) {
      String[] var3 = C_00CC();
      return var0 instanceof ExtEntityRenderState var5 && Globals.mc.field_1687 != null
         ? class_638.method_8469(ExtEntityRenderState.rusherhack$getEntityId())
         : null;
   }

   public static void shouldRenderBlockFace(class_2680 var0, CallbackInfoReturnable<Boolean> var1) {
      String[] var4 = C_00CC();
      if (Մ && (var4 != null || b.Rusherhack$26 != null) && ToggleableModule.isToggled()) {
         CallbackInfoReturnable.setReturnValue(b.ǡ(class_2680.method_26204()));
      }
   }

   public static void onApplyItemTransforms(class_4587 var0, class_1306 var1, boolean var2, CallbackInfo var3) {
      class_1306 var4 = var1;
      class_4587 var6 = var0;
      Event$3 var5 = new Event$3(var6, var4, var2);
      EventBus.post(var5);
   }

   public static void onRenderScreenBackground(class_437 var0, class_332 var1, CallbackInfo var2) {
      class_332 var3 = var1;
      class_437 var5 = var0;
      EventRenderScreen$Background var4 = new EventRenderScreen$Background(var5, var3);
      EventBus.post(var4);
      if (EventCancellable.isCancelled()) {
         CallbackInfo.cancel();
      }
   }

   public static void setBoatInput(class_10255 var0, boolean var1, boolean var2, CallbackInfo var3) {
      String[] var6 = C_00CC();
      class_10255 var7 = var0;
      if (!Ѱ) {
         if (Globals.mc.field_1724 != null) {
            IFeature var10002 = class_10255.equals(class_746.method_49694());
            if (var6 == null) {
               if (var10002 == false) {
                  return;
               }

               var10002 = Module_7C0FA7.helpCommand;
               ToggleableModule.isToggled();
            }

            if (var6 == null) {
               if (var10002 == false) {
                  return;
               }

               var10002 = Module_7C0FA7.helpCommand.JsonSerializableImpl;
               Boolean var10003 = (Boolean)Setting.getValue();
               Boolean.booleanValue();
            }

            if (var6 == null) {
               if (var10002 == false) {
                  return;
               }

               var10002 = 3 >> 1;
               int var10004 = 3 >> 1;
            }

            Ѱ = (boolean)var10002;
            int var8 = 3 ^ 3;
            int var10006 = 1;
            var10006 = 3 >> 2;
            boolean var10008 = true;
            class_10255.method_64487((var8 != 0), (var10006 != 0), var1, var2);
            boolean var10 = true;
            Ѱ = (boolean)var7;
            CallbackInfo.cancel();
         }
      }
   }

   public static void getSwingSpeed(class_1309 var0, CallbackInfoReturnable<Integer> var1) {
      String[] var4 = C_00CC();
      class_1309 var5 = var0;
      if (var4 != null || var5 != null) {
         label52: {
            Object var10002;
            label53: {
               Module_0285D3 var10001 = class_1309.equals(Globals.mc.field_1724);
               if (var4 == null) {
                  if (var10001 == false) {
                     return;
                  }

                  var10001 = Module_0285D3.C_03DA;
                  var10002 = var4;
                  if (var4 != null) {
                     break label53;
                  }

                  ToggleableModule.isToggled();
               }

               if (var10001 == false) {
                  return;
               }

               if (var4 != null) {
                  break label52;
               }

               var10002 = CallbackInfoReturnable.getReturnValue();
            }

            if (var10002 == null) {
               return;
            }
         }

         Integer var10003 = (Integer)CallbackInfoReturnable.getReturnValue();
         float var10004 = Integer.intValue();
         CallbackInfoReturnable.setReturnValue((int)((Float)Setting.getValue() / Float.floatValue()));
      }
   }

   public static void onRenderPanorama(class_332 var0, CallbackInfo var1) {
      class_332 var4 = var0;
      EventCancellableImpl4 var5 = new EventCancellableImpl4(var4);
      EventBus.post(var5);
      if (EventCancellable.isCancelled()) {
         CallbackInfo.cancel();
      }
   }

   public static void getPigInput(class_1452 var0, CallbackInfoReturnable<class_243> var1) {
      String[] var4 = C_00CC();
      if (Globals.mc.field_1724 != null) {
         IFeature var10002 = class_1452.equals(class_746.method_5854());
         if (var4 == null) {
            if (var10002 == false) {
               return;
            }

            var10002 = EventImpl7.Ε;
            ToggleableModule.isToggled();
         }

         if (var4 == null) {
            if (var10002 == false) {
               return;
            }

            var10002 = EventImpl7.Ε.ConfigManagerImpl;
            Boolean var10003 = (Boolean)Setting.getValue();
            Boolean.booleanValue();
         }

         if (var10002 != false) {
            PlayerInput var6 = PlayerUtils.getInput();
            new class_243();
            this(0.0, (double)var6, PlayerInput.y());
            CallbackInfoReturnable.setReturnValue(var6);
         }
      }
   }

   public static void sendChatCommand(String var0, CallbackInfo var1, class_634 var2) {
      String var4 = var0;
      EventChatCommand var3 = new EventChatCommand(var4);
      EventBus.post(var3);
      if (EventCancellable.isCancelled()) {
         CallbackInfo.cancel();
      }
   }

   public static void onMouseScroll(long var0, double var2, double var4, CallbackInfo var6) {
      EventMouse$Scroll var1 = new EventMouse$Scroll(var2, var4);
      EventBus.post(var1);
      if (EventCancellable.isCancelled()) {
         CallbackInfo.cancel();
      }
   }

   public static void getTabListPlayers(CallbackInfoReturnable<List<class_640>> var0, Comparator<class_640> var1) {
      Comparator var2 = var1;
      if (ToggleableModule.isToggled()) {
         class_634.method_45732();
         Collection.stream();
         Stream.sorted(var2);
         CallbackInfoReturnable.setReturnValue(Module_43DA93.C_0239(Stream.toList()));
      }
   }

   public static void addParticle(class_703 var0, double var1, double var3, double var5, CallbackInfo var7) {
      class_703 var9 = var0;
      Render$27 var8 = new Render$27(var9, var1, var3, var5);
      EventBus.post(var8);
      if (EventCancellable.isCancelled()) {
         CallbackInfo.cancel();
      }
   }

   public static void isKeyMappingDown(CallbackInfoReturnable<Boolean> var0, class_304 var1) {
      class_304 var2 = var1;
      CallbackInfoReturnable var4 = var0;
      new D();
      this((Boolean)CallbackInfoReturnable.getReturnValue(), Boolean.booleanValue());
      class_304 var3 = var2;
      EventBus.post((Event)var3);
      D.Module_BA5656();
      if (var4 != CallbackInfoReturnable.getReturnValueZ()) {
         CallbackInfoReturnable.setReturnValue(D.Module_BA5656());
      }
   }

   public static void getPigPassenger(class_1452 var0, CallbackInfoReturnable<class_1309> var1) {
      String[] var4 = C_00CC();
      if (Globals.mc.field_1724 != null) {
         IFeature var10002 = class_1452.equals(class_746.method_5854());
         if (var4 == null) {
            if (var10002 == false) {
               return;
            }

            var10002 = EventImpl7.Ε;
            ToggleableModule.isToggled();
         }

         if (var4 == null) {
            if (var10002 == false) {
               return;
            }

            var10002 = EventImpl7.Ε.ConfigManagerImpl;
            Boolean var10003 = (Boolean)Setting.getValue();
            Boolean.booleanValue();
         }

         if (var10002 != false) {
            CallbackInfoReturnable.setReturnValue(Globals.mc.field_1724);
         }
      }
   }

   public static void mayInteractWithInventoryArmorSlot(CallbackInfoReturnable<Boolean> var0) {
      String[] var3 = C_00CC();
      BooleanSetting var10001 = ToggleableModule.isToggled();
      if (var3 == null) {
         if (var10001 == false) {
            return;
         }

         var10001 = Module_E56D34.կ.Module_B25C0B;
         Boolean var10002 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      if (var10001 != false) {
         int var10004 = 3 & 5;
         CallbackInfoReturnable.setReturnValue(true & true);
      }
   }

   public static void getFramerateLimit(CallbackInfoReturnable<Integer> var0) {
      String[] var3 = C_00CC();
      if (Մ && (var3 != null || Ē.reloadCommand != null)) {
         class_310 var10001 = ToggleableModule.isToggled();
         if (var3 == null) {
            if (var10001 == false) {
               return;
            }

            var10001 = Globals.mc;
            class_310.method_1569();
         }

         if (var10001 == false) {
            CallbackInfoReturnable.setReturnValue((Integer)Setting.getValue());
         }
      }
   }

   public static void getBlockShadeBrightness(CallbackInfoReturnable<Float> var0) {
      String[] var3 = C_00CC();
      if (Մ && (var3 != null || b.Rusherhack$26 != null) && ToggleableModule.isToggled()) {
         CallbackInfoReturnable.setReturnValue(1.0F);
      }
   }

   public static boolean isUsingNoSlowItems() {
      return Module_CC6D98.C_01B2();
   }

   public static boolean onRenderScreen(
      class_437 var0, class_332 var1, CallbackInfoReturnable<Integer> var2, CallbackInfoReturnable<Integer> var3, float var4, int var5
   ) {
      class_332 var14 = var1;
      class_437 var16 = var0;
      C_00CC();
      EventRenderScreen var10002 = new EventRenderScreen();
      this(var2, CallbackInfoReturnable.getReturnValueI(), (int)var3, CallbackInfoReturnable.getReturnValueI(), var4);
      var0 = var16;
      EventRenderScreen var8 = var10002;
      Stage var13 = Stage.getStage(var5);
      EventBus.post((Event)var0, var13);
      CallbackInfoReturnable.setReturnValue(EventRenderScreen.getMouseX());
      CallbackInfoReturnable.setReturnValue(EventRenderScreen.getMouseY());
      boolean var10008 = EventCancellable.isCancelled();
      if (var8 == null) {
         if (!var10008) {
            int var17 = 3 >> 1;
            return (3 >> 1 != 0);
         }

         var10008 = false;
         boolean var10010 = true;
      }

      return var10008;
   }

   public static void onRenderBlock(class_2680 var0, CallbackInfo var1) {
      String[] var4 = C_00CC();
      if (Մ && (var4 != null || b.Rusherhack$26 != null)) {
         b var10001 = ToggleableModule.isToggled();
         if (var4 == null) {
            if (var10001 == false) {
               return;
            }

            var10001 = b.Rusherhack$26;
            b.ǡ(class_2680.method_26204());
         }

         if (var10001 == false) {
            CallbackInfo.cancel();
         }
      }
   }

   public static void onTurn(class_1297 var0, double var1, double var3, CallbackInfo var5) {
      class_1297 var7 = var0;
      if (class_1297.equals(Globals.mc.field_1724)) {
         EventCancellableImpl18 var6 = new EventCancellableImpl18(var7, var1, var3);
         EventBus.post(var6);
         if (EventCancellable.isCancelled()) {
            CallbackInfo.cancel();
         }
      }
   }

   public static void getItemTooltip(class_1799 var0, CallbackInfoReturnable<List<class_2561>> var1) {
      class_1799 var4 = var0;
      EventImpl6 var10001 = new EventImpl6();
      ArrayList var10003 = new ArrayList();
      this((Collection)CallbackInfoReturnable.getReturnValue());
      this(var10003, var10003);
      EventImpl6 var5 = var10001;
      EventBus.post(var5);
      CallbackInfoReturnable.setReturnValue(EventImpl6.Rusherhack$134());
   }

   public static class_327 getChatFont(class_327 var0) {
      return Module_DDD435.Rusherhack$141(var0);
   }

   public static void onUpdateLightmapTexture(Vector3f var0) {
      Vector3f var3 = var0;
      if (JsonSerializableImpl2) {
         Color var11 = ColorSetting.getValue();
         float var8 = Color.getRed() / 255.0F;
         ((Vector3f)var11).x = var8;
         float var9 = Color.getGreen() / 255.0F;
         var3.y = var9;
         float var10 = Color.getBlue() / 255.0F;
         ((Vector3f)var11).z = var10;
      }
   }

   public static boolean shouldCancelItemFramePart(int var0) {
      int var3 = var0;
      EventRenderEntity$ItemFrameParts$Part var4 = var3 == 0 ? EventRenderEntity$ItemFrameParts$Part.ENTITY : EventRenderEntity$ItemFrameParts$Part.ITEM;
      EventRenderEntity$ItemFrameParts var5 = new EventRenderEntity$ItemFrameParts(var4);
      EventBus.post(var5);
      return EventCancellable.isCancelled();
   }

   public static void postGameStart() {
      RusherhackImpl49.RenderImpl8();
      Մ = ((4 ^ 5) != 0);
   }

   public static void onBoatScale(class_4587 var0) {
      String[] var3 = C_00CC();
      if (var3 != null || ToggleableModule.isToggled()) {
         Module_7C0FA7.Φ(var0);
      }
   }

   public static void forcePlaceItemHook(class_746 var0, class_1268 var1) {
      label29: {
         String[] var4 = C_00CC();
         var10 = var1;
         Module_3A39C1 var10001 = class_746.equals(Globals.mc.field_1724);
         if (var4 == null) {
            if (var10001 == false) {
               return;
            }

            var10001 = Module_3A39C1.RusherhackImpl32;
            if (var4 != null) {
               break label29;
            }

            ToggleableModule.isToggled();
         }

         if (var10001 == false) {
            return;
         }
      }

      class_1799 var10003 = class_746.method_5998(var10);
      class_1792 var9 = class_1799.method_7909();
      ((Module_3A39C1)var10003).C_03E3 = var9;
   }

   public static void onEntityAdd(int var0, class_1297 var1, CallbackInfo var2, int var3) {
      class_1297 var11 = var1;
      EventEntity$Add var12 = new EventEntity$Add(var11);
      Stage var10 = Stage.getStage(var3);
      EventBus.post(var12, var10);
      if (EventCancellable.isCancelled()) {
         CallbackInfo.cancel();
      }
   }

   static {
      X((String[])null);
      String var10000 = BlockReference.$("%\u001b$\u00062\u001c?\u000f4\u0005y\n2\f\"\ty\u001c2\u00003\u000b%1d\n");
      String var26 = RenderImpl4.Module_1A2A56("~\u0014t\u0006}");
      System.getProperty(var10000, var26);
      int var10001 = 3 >> 2;
      boolean var10003 = true;
      Մ = (var10001 != 0);
      var10001 = 3 >> 2;
      var10003 = true;
      JsonSerializableImpl2 = (var10001 != 0);
      var10001 = 5 >> 3;
      var10003 = true;
      Render$4 = (var10001 != 0);
      var10001 = 5 >> 3;
      var10003 = true;
      C_01D6 = (var10001 != 0);
      var10001 = 3 & 4;
      var10003 = true;
      ShortListHudElementImpl7 = (var10001 != 0);
   }

   public static void getBlockSpeedFactor(class_2248 var0, CallbackInfoReturnable<Float> var1) {
      class_2248 var4 = var0;
      new EventImpl();
      this((Float)CallbackInfoReturnable.getReturnValue(), Float.floatValue());
      var0 = var4;
      EventBus.post((Event)var0);
      EventImpl.A();
      if (var1 != CallbackInfoReturnable.getReturnValueF()) {
         CallbackInfoReturnable.setReturnValue(EventImpl.A());
      }
   }

   public static class_437 onSetScreen(class_437 var0, CallbackInfo var1, int var2) {
      class_437 var6 = var0;
      String[] var10000 = C_00CC();
      EventScreen$Change var12 = new EventScreen$Change(Globals.mc.field_1755, var6);
      String[] var5 = var10000;
      Stage var11 = Stage.getStage(var2);
      EventBus.post(var12, var11);
      if (var5 == null && EventCancellable.isCancelled()) {
         Object var10002 = null;
         CallbackInfo.cancel();
         return var1;
      } else {
         return EventScreen$Change.getTo();
      }
   }

   public static void initOptions(class_315 var0) {
      class_7172 var10002 = new class_7172();
      String var10003 = RenderImpl4.Module_1A2A56("w\u0005l\u001cw\u001bk[~\u001an");
      class_7277 var10004 = class_7172.method_42399();
      class_7303 var10005 = (var0x, var1) -> {
         Integer var11 = var1;
         class_2561 var12 = var0x;
         switch (Integer.intValue()) {
            case 70:
               while (false) {
               }

               class_5250 var8x = class_2561.method_43471(BlockReference.$("\u0001'\u001a>\u00019\u001dy\b8\u0018y\u0003>\u0000"));
               return class_315.method_41783(var12, var8x);
            case 110:
               class_5250 var9x = class_2561.method_43471(RenderImpl4.Module_1A2A56("w\u0005l\u001cw\u001bk[~\u001an[u\u0014`"));
               return class_315.method_41783(var12, var9x);
            default:
               int var10 = Integer.intValue();
               return class_315.method_41782((class_2561)var11, var10);
         }
      };
      boolean var10010 = true;
      boolean var10011 = true;
      class_7174 var10006 = new class_7174(30, 160);
      PrimitiveCodec var10007 = Codec.DOUBLE;
      Function var10008 = var0x -> (int)(Double.doubleValue() * 40.0 + 70.0);
      Function var7 = var0x -> (Integer.intValue() - 70.0) / 40.0;
      Codec var8 = PrimitiveCodec.xmap(var10008, var7);
      var10011 = true;
      this(var10004, var10005, var10006, var10007, var8, 70, var0x -> class_761.method_3292());
      IMixinOptions.setFov(var10002);
   }

   public static void onMousePress(long var0, int var2, int var3, int var4, CallbackInfo var5, int var6) {
      int var14 = var6;
      var6 = var2;
      EventMouse$Key var1 = new EventMouse$Key(var6, var3, var4);
      Stage var13 = Stage.getStage(var14);
      EventBus.post(var1, var13);
      if (EventCancellable.isCancelled()) {
         CallbackInfo.cancel();
      }
   }

   public static class_11659 onRenderEntityMain(class_1297 var0, class_10017 var1, class_4587 var2, class_11659 var3) {
      String[] var6;
      float var19;
      label42: {
         var6 = C_00CC();
         var15 = var1;
         var16 = var0;
         class_10017 var18 = var15;
         if (var6 == null) {
            if (!(var15 instanceof class_10042)) {
               var19 = 0.0F;
               break label42;
            }

            var18 = var15;
         }

         var19 = ((class_10042)var18).field_53447;
      }

      float var7;
      String[] var10001;
      label36: {
         var7 = var19;
         class_10017 var20 = var15;
         var10001 = var6;
         if (var6 == null) {
            if (!(var15 instanceof ExtEntityRenderState)) {
               var19 = 0.0F;
               break label36;
            }

            var20 = var15;
         }

         ExtEntityRenderState var9 = (ExtEntityRenderState)var20;
         var10001 = ExtEntityRenderState.rusherhack$getPartialTick();
      }

      String[] var8 = var10001;
      new EventRenderEntity();
      this(class_1297.method_23317(), var16, class_1297.method_23318(), (double)var16, class_1297.method_23321(), var7, (float)var8, var2, var3, var15.field_61820);
      class_10017 var17 = var15;
      Stage var14 = Stage.ON;
      EventBus.post((Event)var17, var14);
      class_11659 var10006 = EventRenderEntity.getNodeCollector();
      if (var6 == null) {
         if (var10006 != null) {
            return EventRenderEntity.getNodeCollector();
         }

         var10006 = var3;
      }

      return var10006;
   }

   public static void onRenderSignText(CallbackInfo var0) {
      String[] var3 = C_00CC();
      if (var3 != null || ToggleableModule.isToggled()) {
         Module_6562B6.C_03DA(var0);
      }
   }

   public static void isPlayerPushedByFluid(class_1657 var0, CallbackInfoReturnable<Boolean> var1) {
      if (class_1657.equals(Globals.mc.field_1724)) {
         EventCancellableImpl10 var5 = new EventCancellableImpl10(C_02B3.WATER);
         EventBus.post(var5);
         if (EventCancellable.isCancelled()) {
            int var10004 = 3 ^ 3;
            boolean var10006 = true;
            CallbackInfoReturnable.setReturnValue(Boolean.valueOf((var10004 != 0)));
         }
      }
   }

   public static float getLightmapBrightness(float var0) {
      String[] var3 = C_00CC();
      b var10001 = ToggleableModule.isToggled();
      if (var3 == null) {
         if (var10001 != false) {
            BooleanSetting var4 = Module_CDEB30.CommandImpl8.Rusherhack$43;
            Boolean var10002 = (Boolean)Setting.getValue();
            boolean var10003 = Boolean.booleanValue();
            if (var3 != null) {
               return var4 == false ? var0 : 1.0F;
            }

            if (!var10003) {
               return 1.0F;
            }
         }

         var10001 = b.Rusherhack$26;
         ToggleableModule.isToggled();
      }

      return var10001 == false ? var0 : 1.0F;
   }

   public static void mayPlaceInShulkerSlot(CallbackInfoReturnable<Boolean> var0) {
      String[] var3 = C_00CC();
      if ((var3 != null || Ʃ.RusherhackImpl41 != null) && ToggleableModule.isToggled()) {
         int var10004 = 5 >> 2;
         CallbackInfoReturnable.setReturnValue(Boolean.valueOf((5 >> 2 != 0)));
      }
   }

   public static void onPushOutOfBlocks(class_746 var0, CallbackInfo var1) {
      if (class_746.equals(Globals.mc.field_1724)) {
         EventCancellableImpl10 var5 = new EventCancellableImpl10(C_02B3.BLOCK);
         EventBus.post(var5);
         if (EventCancellable.isCancelled()) {
            CallbackInfo.cancel();
         }
      }
   }

   public static void postChatEdited(class_342 var0) {
      class_364 var10000;
      label30: {
         String[] var3 = C_00CC();
         class_364 var6 = Globals.mc.field_1755;
         var10000 = Globals.mc.field_1755 instanceof class_408;
         if (var3 == null) {
            if (var10000 == false) {
               return;
            }

            var10000 = var6;
            class_364 var10001 = var6 = class_437.method_25399();
            if (var3 != null) {
               break label30;
            }

            boolean var7 = var10001 instanceof class_342;
         }

         if (var10000 == false) {
            return;
         }

         var10000 = var6;
      }

      class_342 var5 = (class_342)var10000;
      if (class_342.method_20315()) {
         RusherhackImpl49.ü();
         Ӹ.ӎ();
         Н.Ҿ(var5);
      }
   }

   public static void sendChatMessage(String var0, CallbackInfo var1, class_634 var2) {
      String[] var5 = C_00CC();
      String var6 = var0;
      RusherhackImpl49 var10000 = C_022D;
      if (var5 == null) {
         if (C_022D) {
            return;
         }

         var10000 = RusherhackImpl49.EventCancellable$4;
         RusherhackImpl49.ü();
         var0 = Ӹ.getPrefix();
         String.startsWith(var0);
      }

      if (var5 == null) {
         if (var10000 != false) {
            CallbackInfo.cancel();
            RusherhackImpl49.ü();
            String var10005 = String.substring(String.length());
            int var11 = 4 ^ 5;
            Ӹ.Rusherhack$3(var10005, (var11 != 0));
            return;
         }

         var10000 = C_022D;
      }

      if (var10000 == false) {
         EventChatMessage var13 = new EventChatMessage(var6);
         EventBus.post(var13);
         EventChatMessage var10002 = EventCancellable.isCancelled();
         if (var5 == null) {
            if (var10002 != false) {
               CallbackInfo.cancel();
               return;
            }

            var10002 = var13;
            EventChatMessage.getMessage();
            String.equals(var6);
         }

         if (var5 == null) {
            if (var10002 != false) {
               return;
            }

            var10002 = 3 ^ 3;
            int var10004 = 2 ^ 3;
            CallbackInfo.cancel();
            boolean var10007 = true;
            C_022D = (boolean)var1;
            class_634.method_45729(EventChatMessage.getMessage());
            var10007 = true;
         }

         C_022D = (boolean)var10002;
      }
   }

   public static int getBlockEntityViewDistance(int var0) {
      String[] var3 = C_00CC();
      int var10001 = ToggleableModule.isToggled();
      if (var3 == null) {
         if (var10001 != 0) {
            BooleanSetting var4 = Ǒ.Ǌ.Rusherhack$154;
            Boolean var10002 = (Boolean)Setting.getValue();
            boolean var10003 = Boolean.booleanValue();
            if (var3 != null) {
               return (int)var4;
            }

            if (var10003) {
               Double var10004 = (Double)Setting.getValue();
               return class_3532.method_15384(Double.doubleValue());
            }
         }

         var10001 = var0;
      }

      return var10001;
   }

   public static void updateMatrices(class_4184 var0, Matrix4f var1, Matrix4f var2, Matrix4f var3, class_4604 var4) {
      class_4604 var15 = var4;
      class_4184 var16 = var0;
      class_4604 var11 = var15;
      Matrix4f var12 = var3;
      Matrix4f var13 = var2;
      Matrix4f var14 = var1;
      Renderer3DImpl.RusherhackImpl11(var16, var14, var13, var12, var11);
   }

   public static class_11659 onRenderHands(float var0, class_4587 var1, class_11659 var2, class_746 var3, int var4, CallbackInfo var5, int var6) {
      class_4587 var15 = var1;
      float var17 = var0;
      String[] var18 = C_00CC();
      EventCancellableImpl var16 = new EventCancellableImpl(var15, var17, var2);
      String[] var9 = var18;
      Stage var14 = Stage.getStage(var6);
      EventBus.post(var16, var14);
      if (var9 == null && EventCancellable.isCancelled()) {
         CallbackInfo.cancel();
      }

      return EventCancellableImpl.Õ();
   }

   private static boolean o() {
      String[] var2 = C_00CC();
      if (var2 != null || Render$18.TextHudElementImpl != null) {
         boolean var10001 = ToggleableModule.isToggled();
         if (var2 != null) {
            return var10001;
         }

         if (var10001) {
            BooleanSetting var4 = Render$18.TextHudElementImpl.ColorSetting$10;
            Boolean var10002 = (Boolean)Setting.getValue();
            boolean var10003 = Boolean.booleanValue();
            if (var2 != null) {
               return (boolean)var4;
            }

            if (var10003) {
               int var10005 = 3 >> 1;
               return (3 >> 1 != 0);
            }
         }
      }

      boolean var3 = true;
      return false;
   }

   public static void decorateName(class_640 var0, CallbackInfoReturnable<class_2561> var1) {
      String[] var4 = C_00CC();
      class_640 var11 = var0;
      if (var4 == null) {
         if (!ToggleableModule.isToggled()) {
            return;
         }

         CallbackInfoReturnable.getReturnValue();
      }

      Object var10001;
      label24: {
         if (var4 == null) {
            if (Module_43DA93.v == null) {
               var10001 = class_640.method_2966();
               class_2561.method_43470(GameProfile.name());
               break label24;
            }

            CallbackInfoReturnable.getReturnValue();
         }

         var10001 = class_2561.method_27661();
      }

      Object var5 = var10001;
      Object var10 = var5;
      CallbackInfoReturnable.setReturnValue(Module_43DA93.ѹ(var11, (class_5250)var10));
   }

   public static void onClearChatMessages(CallbackInfo var0, boolean var1) {
      String[] var4 = C_00CC();
      Object var5 = var1;
      IFeature var10000 = (IFeature)var5;
      if (var4 == null) {
         if (var5 == false) {
            return;
         }

         var10000 = Module_DDD435.ā;
         ToggleableModule.isToggled();
      }

      if (var4 == null) {
         if (var10000 == false) {
            return;
         }

         var10000 = Module_DDD435.ā.Ȁ;
         Boolean var10001 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      if (var10000 != false) {
         CallbackInfo.cancel();
      }
   }

   public static void onReleaseKey(class_304 var0) {
      String[] var3 = C_00CC();
      if (var3 == null) {
         label45:
         if (Մ && (var3 != null || Module_E99F29.ϭ != null)) {
            Object var10001 = ToggleableModule.isToggled();
            if (var3 == null) {
               if (var10001 == 0) {
                  break label45;
               }

               var10001 = Module_E99F29.ϭ;
               int var10002 = 3 & 4;
               boolean var10004 = true;
               Module_E99F29.C_03E3((var10002 != 0));
            }

            if (var3 == null) {
               if (var10001 == 0) {
                  break label45;
               }

               var10001 = Module_E99F29.ArgImpl7;
               List.contains(var0);
            }

            if (var10001 != 0) {
               return;
            }
         }

         IMixinKeyMapping.invokeReleaseKey();
      }
   }

   public static void getCameraDistance(class_4184 var0, CallbackInfoReturnable<Float> var1) {
      class_4184 var4 = var0;
      Render$25 var10001 = new Render$25();
      this(var1, CallbackInfoReturnable.getReturnValueF());
      Render$25 var5 = var10001;
      EventBus.post(var5);
      float var6 = Render$25.ͳ();
      if (var1 != CallbackInfoReturnable.getReturnValueF()) {
         CallbackInfoReturnable.setReturnValue(var6);
      }
   }

   public static void setBlockEntityRenderStateBlockEntity(class_11954 var0, class_2586 var1, float var2) {
      String[] var5 = C_00CC();
      class_11954 var6 = var0;
      class_11954 var10000 = var6;
      if (var5 == null) {
         if (!(var6 instanceof ExtBlockEntityRenderState)) {
            return;
         }

         var10000 = var6;
      }

      ExtBlockEntityRenderState var7 = (ExtBlockEntityRenderState)var10000;
      if (var1 != null) {
         ExtBlockEntityRenderState.rusherhack$setBlockEntityPos(class_2586.method_11016());
         ExtBlockEntityRenderState.rusherhack$setPartialTick((float)var1);
      }
   }

   public static void testCommand(CallbackInfoReturnable<Integer> param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IllegalStateException: Invalid switch case set: [[const(1)], [const(2)], [const(3)], [null]] for selector of type Lorg/rusherhack/client/api/utils/objects/Dimension;
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchHeadExprent.checkExprTypeBounds(SwitchHeadExprent.java:63)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarTypeProcessor.checkTypeExpr(VarTypeProcessor.java:156)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarTypeProcessor.checkTypeExprent(VarTypeProcessor.java:137)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarTypeProcessor.lambda$processVarTypes$2(VarTypeProcessor.java:125)
      //   at org.jetbrains.java.decompiler.modules.decompiler.flow.DirectGraph.iterateExprents(DirectGraph.java:114)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarTypeProcessor.processVarTypes(VarTypeProcessor.java:125)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarTypeProcessor.calculateVarTypes(VarTypeProcessor.java:44)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarVersionsProcessor.setVarVersions(VarVersionsProcessor.java:68)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarProcessor.setVarVersions(VarProcessor.java:47)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:241)
      //
      // Bytecode:
      // 000: invokestatic org/rusherhack/mixin/MixinHelper.C_00CC ()[Ljava/lang/String;
      // 003: astore 3
      // 004: aload 0
      // 005: astore 4
      // 007: getstatic org/rusherhack/client/impl/Render$18.TextHudElementImpl Lorg/rusherhack/client/impl/Render$18;
      // 00a: invokestatic org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 00d: aload 3
      // 00e: ifnonnull 03a
      // 011: ifeq 03d
      // 014: goto 01e
      // 017: checkcast java/lang/MatchException
      // 01a: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 01d: athrow
      // 01e: getstatic org/rusherhack/client/impl/Render$18.TextHudElementImpl Lorg/rusherhack/client/impl/Render$18;
      // 021: checkcast org/rusherhack/client/impl/Render$18
      // 024: getfield org/rusherhack/client/impl/Render$18.Щ Lorg/rusherhack/core/setting/BooleanSetting;
      // 027: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 02a: checkcast java/lang/Boolean
      // 02d: invokestatic java/lang/Boolean.booleanValue ()Z
      // 030: goto 03a
      // 033: checkcast java/lang/MatchException
      // 036: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 039: athrow
      // 03a: ifne 03e
      // 03d: return
      // 03e: invokestatic org/rusherhack/client/api/utils/objects/Dimension.getLoaded ()Lorg/rusherhack/client/api/utils/objects/Dimension;
      // 041: dup
      // 042: astore 0
      // 043: ifnonnull 047
      // 046: return
      // 047: getstatic org/rusherhack/mixin/Mixin.EventImpl8 [I
      // 04a: aload 0
      // 04b: invokestatic org/rusherhack/client/api/utils/objects/Dimension.ordinal ()I
      // 04e: iaload
      // 04f: tableswitch 201 1 3 25 98 150
      // 068: getstatic org/rusherhack/client/impl/Render$18.TextHudElementImpl Lorg/rusherhack/client/impl/Render$18;
      // 06b: goto 075
      // 06e: checkcast java/lang/MatchException
      // 071: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 074: athrow
      // 075: bipush 0
      // 076: ifne 0e2
      // 079: checkcast org/rusherhack/client/impl/Render$18
      // 07c: getfield org/rusherhack/client/impl/Render$18.C_04C4 Lorg/rusherhack/core/setting/BooleanSetting;
      // 07f: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 082: checkcast java/lang/Boolean
      // 085: invokestatic java/lang/Boolean.booleanValue ()Z
      // 088: ifeq 118
      // 08b: goto 095
      // 08e: checkcast java/lang/MatchException
      // 091: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 094: athrow
      // 095: aload 4
      // 097: getstatic org/rusherhack/client/impl/Render$18.TextHudElementImpl Lorg/rusherhack/client/impl/Render$18;
      // 09a: checkcast org/rusherhack/client/impl/Render$18
      // 09d: getfield org/rusherhack/client/impl/Render$18.Ƶ Lorg/rusherhack/client/api/setting/ColorSetting;
      // 0a0: invokestatic org/rusherhack/client/api/setting/ColorSetting.getValueRGB ()I
      // 0a3: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0a6: invokestatic org/spongepowered/asm/mixin/injection/callback/CallbackInfoReturnable.setReturnValue (Ljava/lang/Object;)V
      // 0a9: return
      // 0aa: checkcast java/lang/MatchException
      // 0ad: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0b0: athrow
      // 0b1: getstatic org/rusherhack/client/impl/Render$18.TextHudElementImpl Lorg/rusherhack/client/impl/Render$18;
      // 0b4: checkcast org/rusherhack/client/impl/Render$18
      // 0b7: getfield org/rusherhack/client/impl/Render$18.Э Lorg/rusherhack/core/setting/BooleanSetting;
      // 0ba: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0bd: checkcast java/lang/Boolean
      // 0c0: invokestatic java/lang/Boolean.booleanValue ()Z
      // 0c3: ifeq 118
      // 0c6: aload 4
      // 0c8: getstatic org/rusherhack/client/impl/Render$18.TextHudElementImpl Lorg/rusherhack/client/impl/Render$18;
      // 0cb: checkcast org/rusherhack/client/impl/Render$18
      // 0ce: getfield org/rusherhack/client/impl/Render$18.C_03CE Lorg/rusherhack/client/api/setting/ColorSetting;
      // 0d1: invokestatic org/rusherhack/client/api/setting/ColorSetting.getValueRGB ()I
      // 0d4: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0d7: invokestatic org/spongepowered/asm/mixin/injection/callback/CallbackInfoReturnable.setReturnValue (Ljava/lang/Object;)V
      // 0da: return
      // 0db: checkcast java/lang/MatchException
      // 0de: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0e1: athrow
      // 0e2: goto 075
      // 0e5: getstatic org/rusherhack/client/impl/Render$18.TextHudElementImpl Lorg/rusherhack/client/impl/Render$18;
      // 0e8: checkcast org/rusherhack/client/impl/Render$18
      // 0eb: getfield org/rusherhack/client/impl/Render$18.C_01A0 Lorg/rusherhack/core/setting/BooleanSetting;
      // 0ee: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0f1: checkcast java/lang/Boolean
      // 0f4: invokestatic java/lang/Boolean.booleanValue ()Z
      // 0f7: ifeq 118
      // 0fa: aload 4
      // 0fc: getstatic org/rusherhack/client/impl/Render$18.TextHudElementImpl Lorg/rusherhack/client/impl/Render$18;
      // 0ff: checkcast org/rusherhack/client/impl/Render$18
      // 102: getfield org/rusherhack/client/impl/Render$18.l Lorg/rusherhack/client/api/setting/ColorSetting;
      // 105: invokestatic org/rusherhack/client/api/setting/ColorSetting.getValueRGB ()I
      // 108: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 10b: invokestatic org/spongepowered/asm/mixin/injection/callback/CallbackInfoReturnable.setReturnValue (Ljava/lang/Object;)V
      // 10e: goto 118
      // 111: checkcast java/lang/MatchException
      // 114: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 117: athrow
      // 118: return
   }

   public static class_243 onPlayerMove(class_746 var0, class_243 var1, int var2) {
      String[] var5 = C_00CC();
      class_243 var11 = var1;
      if (!class_746.equals(Globals.mc.field_1724)) {
         return var11;
      }

      if (var11 == null) {
         return null;
      }

      Stage var13 = Stage.getStage(var2);
      EventMove var12 = new EventMove(var11);
      Stage var10 = var13;
      EventBus.post(var12, var10);
      return var5 == null && EventCancellable.isCancelled() ? class_243.field_1353 : EventMove.getMotion();
   }

   public static void getBlockFriction(class_2248 var0, CallbackInfoReturnable<Float> var1) {
      class_2248 var4 = var0;
      new EventImpl11();
      this((Float)CallbackInfoReturnable.getReturnValue(), Float.floatValue());
      var0 = var4;
      EventBus.post((Event)var0);
      EventImpl11.ResizeableWindowImpl7();
      if (var1 != CallbackInfoReturnable.getReturnValueF()) {
         CallbackInfoReturnable.setReturnValue(EventImpl11.ResizeableWindowImpl7());
      }
   }

   public static void onRenderTablistPingIcon(class_332 var0, int var1, int var2, class_640 var3, CallbackInfo var4) {
      String[] var7 = C_00CC();
      class_640 var16 = var3;
      Object var10001 = ToggleableModule.isToggled();
      if (var7 == null) {
         if (var10001 == 0) {
            return;
         }

         var10001 = Module_43DA93.v.Module_10B7E8;
         Բ var10002 = (Բ)Setting.getValue();
         Բ.equals(Բ.NORMAL);
      }

      if (var7 == null) {
         if (var10001 != 0) {
            return;
         }

         var10001 = var4;
         CallbackInfo.cancel();
         Բ var10003 = (Բ)Setting.getValue();
         Բ.equals(Բ.NUMBER);
      }

      if (var7 == null) {
         if (var10001 == 0) {
            return;
         }

         var10001 = var16;
         class_640.method_2959();
      }

      Object var17 = var10001;
      Color.getRGB();
      Color var20 = Color.RED;
      int var10004 = Color.getRGB();
      int var10006 = 2 & 5;
      boolean var10008 = true;
      boolean var10009 = true;
      int var19 = ColorUtils.interpolateColor((int)var20, var10004, MathUtils.clamp((int)var17, var10006, 200) / 200.0F);
      String var18 = String.valueOf((int)var17);
      int var10007 = Globals.mc.field_1772 - class_327.method_1727(var18);
      int var12 = var19;
      int var13 = var2;
      int var14 = var10007;
      Object var15 = var1;
      class_332.method_25303((class_327)var18, (String)var15, var14, var13, var12);
   }

   public static boolean shouldAddEatEffect() {
      C_015E var3 = new C_015E();
      C_00CC();
      EventBus var10001 = RusherhackImpl49.Վ;
      EventBus.post(var3);
      EventBus var2 = var10001;
      boolean var10002 = EventCancellable.isCancelled();
      if (var2 == null) {
         if (!var10002) {
            int var4 = 2 ^ 3;
            return true ^ true;
         }

         var10002 = false;
         boolean var10004 = true;
      }

      return var10002;
   }

   public static boolean ColorSetting$5(class_1937 var0) {
      String[] var3 = C_00CC();
      boolean var10001 = class_1937.method_8419();
      if (var3 == null) {
         label27:
         if (!var10001) {
            double var4;
            int var10002 = (var4 = IMixinLevel.getRainLevel() - 0.2) == 0.0 ? 0 : (var4 < 0.0 ? -1 : 1);
            if (var3 == null) {
               if (var10002 > 0) {
                  break label27;
               }

               var10002 = 0;
               boolean var10004 = true;
            }

            return (var10002 != 0);
         }

         var10001 = true;
         boolean var10003 = true;
      }

      return var10001;
   }

   public static void onReleaseUseItem(CallbackInfo var0) {
      C_0550 var4 = new C_0550();
      EventBus.post(var4);
      if (EventCancellable.isCancelled()) {
         CallbackInfo.cancel();
      }
   }

   public static class_332 unwrapChatGraphics(class_12233 var0) {
      String[] var3 = C_00CC();
      if (var0 instanceof IMixinChatComponent$DrawingBackgroundGraphicsAccess) {
         return IMixinChatComponent$DrawingBackgroundGraphicsAccess.rusherhack$getGraphics();
      } else {
         return var0 instanceof IMixinChatComponent$DrawingFocusedGraphicsAccess
            ? IMixinChatComponent$DrawingFocusedGraphicsAccess.rusherhack$getGraphics()
            : null;
      }
   }

   public static void Rusherhack$52(CallbackInfoReturnable<Integer> var0) {
      String[] var3 = C_00CC();
      BooleanSetting var10001 = ToggleableModule.isToggled();
      if (var3 == null) {
         if (var10001 == false) {
            return;
         }

         var10001 = Render$18.TextHudElementImpl.Щ;
         Boolean var10002 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      if (var10001 != false) {
         int var4 = 5 >> 3;
         boolean var10004 = true;
         CallbackInfoReturnable.setReturnValue(var4);
      }
   }

   public static EventRenderBlockEntity onRenderBlockEntity(class_2586 var0, class_11954 var1, class_4587 var2, class_11659 var3, int var4) {
      String[] var10001;
      label23: {
         String[] var7 = C_00CC();
         var15 = var1;
         var17 = var0;
         class_11954 var19 = var15;
         var10001 = var7;
         if (var7 == null) {
            if (!(var15 instanceof ExtBlockEntityRenderState)) {
               float var20 = 0.0F;
               break label23;
            }

            var19 = var15;
         }

         ExtBlockEntityRenderState var9 = (ExtBlockEntityRenderState)var19;
         var10001 = ExtBlockEntityRenderState.rusherhack$getPartialTick();
      }

      String[] var8 = var10001;
      int var10002;
      if (Globals.mc.field_1773 == class_757.method_72910()) {
         var10002 = 2 ^ 3;
         int var10004 = 2 ^ 3;
      } else {
         var10002 = 0;
         boolean var21 = true;
      }

      int var18 = var10002;
      EventRenderBlockEntity var16 = new EventRenderBlockEntity(var17, var15, (float)var8, var2, var3, var15.field_62676, (var18 != 0));
      Stage var14 = Stage.getStage(var4);
      EventBus.post(var16, var14);
      return var16;
   }

   public static void onDestroyBlock(class_2338 var0, CallbackInfoReturnable<Boolean> var1) {
      class_2338 var3 = var0;
      Game$4 var2 = new Game$4(var3);
      EventBus.post(var2);
   }

   public static void isElytraFlying(class_1309 var0, CallbackInfoReturnable<Boolean> var1, int var2) {
      String[] var5 = C_00CC();
      if (class_1309.equals(Globals.mc.field_1724)) {
         EventCancellableImpl5 var10002 = new EventCancellableImpl5();
         this(CallbackInfoReturnable.getReturnValueZ());
         EventCancellableImpl5 var12 = var10002;
         Stage var11 = Stage.getStage(var2);
         EventBus.post(var12, var11);
         int var10004 = EventCancellable.isCancelled();
         if (var5 == null) {
            if (var10004 != 0) {
               int var10005 = 3 ^ 3;
               boolean var10007 = true;
               CallbackInfoReturnable.setReturnValue(Boolean.valueOf((var10005 != 0)));
               return;
            }

            var10004 = var2;
         }

         if (var5 == null) {
            if (var10004 != 0) {
               return;
            }

            EventCancellableImpl5.m();
         }

         if (var1 != CallbackInfoReturnable.getReturnValueZ()) {
            CallbackInfoReturnable.setReturnValue(EventCancellableImpl5.m());
         }
      }
   }

   public static void onRenderArmorLayer(CallbackInfo var0) {
      EventRenderEntity$Armor var4 = new EventRenderEntity$Armor();
      EventBus.post(var4);
      if (EventCancellable.isCancelled()) {
         CallbackInfo.cancel();
      }
   }

   private static void Ĭ(String var0) {
      String[] var3 = C_00CC();
      if (var3 == null) {
         if (C_01D6) {
            return;
         }

         class_3545 var10001 = (class_3545)HashMap.get(var0);
         Runnable var10002 = (Runnable)class_3545.method_15442();
         Runnable.run();
      }
   }

   public static float getTimerSpeed() {
      return Module_ADEFEA.C_0478;
   }

   public static boolean canStartSprintingWhileElytraFlying(boolean var0) {
      String[] var3 = C_00CC();
      boolean var10000 = var0;
      if (var3 == null) {
         label27:
         if (!var0) {
            boolean var10001 = ToggleableModule.isToggled();
            if (var3 == null) {
               if (var10001) {
                  break label27;
               }

               var10001 = false;
               boolean var10003 = true;
            }

            return var10001;
         }

         var10000 = true;
         boolean var10002 = true;
      }

      return var10000;
   }

   public static int getChatLineLimit(int var0) {
      String[] var3 = C_00CC();
      int var10000 = Մ;
      if (var3 == null) {
         if (Մ) {
            Module_DDD435 var4 = Module_DDD435.ā;
            boolean var10001 = ToggleableModule.isToggled();
            if (var3 != null) {
               return (int)var4;
            }

            if (var10001) {
               Integer var10002 = (Integer)Setting.getValue();
               return Integer.intValue();
            }
         }

         var10000 = var0;
      }

      return var10000;
   }

   public static void onPlayerTick(class_746 param0, int param1, CallbackInfo param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IllegalStateException: Invalid switch case set: [[const(1)], [const(2)], [null]] for selector of type Lorg/rusherhack/core/event/stage/Stage;
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchHeadExprent.checkExprTypeBounds(SwitchHeadExprent.java:63)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarTypeProcessor.checkTypeExpr(VarTypeProcessor.java:156)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarTypeProcessor.checkTypeExprent(VarTypeProcessor.java:137)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarTypeProcessor.lambda$processVarTypes$2(VarTypeProcessor.java:125)
      //   at org.jetbrains.java.decompiler.modules.decompiler.flow.DirectGraph.iterateExprents(DirectGraph.java:114)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarTypeProcessor.processVarTypes(VarTypeProcessor.java:125)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarTypeProcessor.calculateVarTypes(VarTypeProcessor.java:44)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarVersionsProcessor.setVarVersions(VarVersionsProcessor.java:68)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarProcessor.setVarVersions(VarProcessor.java:47)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:241)
      //
      // Bytecode:
      // 000: aload 0
      // 001: astore 6
      // 003: invokestatic org/rusherhack/mixin/MixinHelper.C_00CC ()[Ljava/lang/String;
      // 006: iload 1
      // 007: invokestatic org/rusherhack/core/event/stage/Stage.getStage (I)Lorg/rusherhack/core/event/stage/Stage;
      // 00a: astore 1
      // 00b: astore 5
      // 00d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 010: aload 5
      // 012: ifnonnull 035
      // 015: checkcast net/minecraft/class_310
      // 018: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 01b: ifnull 03e
      // 01e: goto 028
      // 021: checkcast java/lang/MatchException
      // 024: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 027: athrow
      // 028: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 02b: goto 035
      // 02e: checkcast java/lang/MatchException
      // 031: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 034: athrow
      // 035: checkcast net/minecraft/class_310
      // 038: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 03b: ifnonnull 046
      // 03e: return
      // 03f: checkcast java/lang/MatchException
      // 042: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 045: athrow
      // 046: invokestatic net/minecraft/class_10209.method_64146 ()Lnet/minecraft/class_3695;
      // 049: ldc_w "\u0007m\u0006p\u0010j\u001dy\u0016s*l\u001c{\u001eG\u0005t\u0014a\u0010j"
      // 04c: checkcast java/lang/String
      // 04f: invokestatic org/rusherhack/client/impl/render/RenderImpl4.Module_1A2A56 (Ljava/lang/String;)Ljava/lang/String;
      // 052: checkcast java/lang/String
      // 055: invokestatic net/minecraft/class_3695.method_15396 (Ljava/lang/String;)V
      // 058: new org/rusherhack/client/api/events/player/EventPlayerUpdate
      // 05b: dup
      // 05c: aload 6
      // 05e: invokespecial org/rusherhack/client/api/events/player/EventPlayerUpdate.<init> (Lnet/minecraft/class_746;)V
      // 061: astore 0
      // 062: getstatic org/rusherhack/client/RusherhackImpl49.Վ Lorg/rusherhack/core/event/EventBus;
      // 065: aload 0
      // 066: aload 1
      // 067: astore 11
      // 069: checkcast org/rusherhack/core/event/type/Event
      // 06c: aload 11
      // 06e: checkcast org/rusherhack/core/event/stage/Stage
      // 071: invokestatic org/rusherhack/core/event/EventBus.post (Lorg/rusherhack/core/event/type/Event;Lorg/rusherhack/core/event/stage/Stage;)V
      // 074: invokestatic net/minecraft/class_10209.method_64146 ()Lnet/minecraft/class_3695;
      // 077: invokestatic net/minecraft/class_3695.method_15407 ()V
      // 07a: aload 0
      // 07b: invokestatic org/rusherhack/core/event/type/EventCancellable.isCancelled ()Z
      // 07e: aload 5
      // 080: ifnonnull 0a3
      // 083: ifeq 09c
      // 086: goto 090
      // 089: checkcast java/lang/MatchException
      // 08c: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 08f: athrow
      // 090: aload 2
      // 091: invokestatic org/spongepowered/asm/mixin/injection/callback/CallbackInfo.cancel ()V
      // 094: return
      // 095: checkcast java/lang/MatchException
      // 098: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 09b: athrow
      // 09c: aload 1
      // 09d: getstatic org/rusherhack/core/event/stage/Stage.PRE Lorg/rusherhack/core/event/stage/Stage;
      // 0a0: invokestatic org/rusherhack/core/event/stage/Stage.equals (Ljava/lang/Object;)Z
      // 0a3: aload 5
      // 0a5: ifnonnull 0f0
      // 0a8: ifeq 0e8
      // 0ab: goto 0b5
      // 0ae: checkcast java/lang/MatchException
      // 0b1: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0b4: athrow
      // 0b5: aload 6
      // 0b7: dup
      // 0b8: dup2
      // 0b9: dup2
      // 0ba: invokestatic net/minecraft/class_746.method_36454 ()F
      // 0bd: putstatic org/rusherhack/mixin/MixinHelper.CommandImpl F
      // 0c0: invokestatic net/minecraft/class_746.method_36455 ()F
      // 0c3: putstatic org/rusherhack/mixin/MixinHelper.ȏ F
      // 0c6: invokestatic net/minecraft/class_746.method_23317 ()D
      // 0c9: putstatic org/rusherhack/mixin/MixinHelper.C_03B6 D
      // 0cc: invokestatic net/minecraft/class_746.method_23318 ()D
      // 0cf: putstatic org/rusherhack/mixin/MixinHelper.П D
      // 0d2: invokestatic net/minecraft/class_746.method_23321 ()D
      // 0d5: putstatic org/rusherhack/mixin/MixinHelper.Rusherhack$46 D
      // 0d8: invokestatic net/minecraft/class_746.method_24828 ()Z
      // 0db: putstatic org/rusherhack/mixin/MixinHelper.Ŕ Z
      // 0de: goto 0e8
      // 0e1: checkcast java/lang/MatchException
      // 0e4: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0e7: athrow
      // 0e8: getstatic org/rusherhack/mixin/Mixin.C_0473 [I
      // 0eb: aload 1
      // 0ec: invokestatic org/rusherhack/core/event/stage/Stage.ordinal ()I
      // 0ef: iaload
      // 0f0: lookupswitch 126 2 1 28 2 89
      // 10c: aload 6
      // 10e: bipush 0
      // 10f: ifne 146
      // 112: aload 0
      // 113: aload 6
      // 115: dup_x1
      // 116: aload 6
      // 118: aload 0
      // 119: dup_x1
      // 11a: invokestatic org/rusherhack/client/api/events/player/EventPlayerUpdate.getYaw ()F
      // 11d: invokestatic net/minecraft/class_746.method_36456 (F)V
      // 120: invokestatic org/rusherhack/client/api/events/player/EventPlayerUpdate.getPitch ()F
      // 123: invokestatic net/minecraft/class_746.method_36457 (F)V
      // 126: invokestatic org/rusherhack/client/api/events/player/EventPlayerUpdate.getX ()D
      // 129: aload 0
      // 12a: invokestatic org/rusherhack/client/api/events/player/EventPlayerUpdate.getY ()D
      // 12d: aload 0
      // 12e: invokestatic org/rusherhack/client/api/events/player/EventPlayerUpdate.getZ ()D
      // 131: invokestatic net/minecraft/class_746.method_5814 (DDD)V
      // 134: checkcast org/rusherhack/client/api/accessors/entity/IMixinEntity
      // 137: aload 0
      // 138: invokestatic org/rusherhack/client/api/events/player/EventPlayerUpdate.isOnGround ()Z
      // 13b: invokestatic org/rusherhack/client/api/accessors/entity/IMixinEntity.setOnGround (Z)V
      // 13e: return
      // 13f: checkcast java/lang/MatchException
      // 142: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 145: athrow
      // 146: goto 10e
      // 149: aload 6
      // 14b: dup
      // 14c: dup2
      // 14d: getstatic org/rusherhack/mixin/MixinHelper.CommandImpl F
      // 150: invokestatic net/minecraft/class_746.method_36456 (F)V
      // 153: getstatic org/rusherhack/mixin/MixinHelper.ȏ F
      // 156: invokestatic net/minecraft/class_746.method_36457 (F)V
      // 159: getstatic org/rusherhack/mixin/MixinHelper.C_03B6 D
      // 15c: getstatic org/rusherhack/mixin/MixinHelper.П D
      // 15f: getstatic org/rusherhack/mixin/MixinHelper.Rusherhack$46 D
      // 162: invokestatic net/minecraft/class_746.method_5814 (DDD)V
      // 165: checkcast org/rusherhack/client/api/accessors/entity/IMixinEntity
      // 168: getstatic org/rusherhack/mixin/MixinHelper.Ŕ Z
      // 16b: invokestatic org/rusherhack/client/api/accessors/entity/IMixinEntity.setOnGround (Z)V
      // 16e: return
   }

   public static Object getCameraEntity(Object var0) {
      String[] var3 = C_00CC();
      return var3 == null && ToggleableModule.isToggled() && var3 == null && Globals.mc.field_1724 != null && var3 == null && class_746.equals(var0)
         ? null
         : Module_E42AA4.հ;
   }

   public static void onHealthUpdate(float var0) {
      if (var0 <= 0.0F) {
         EventBus.post(new C_0448());
      }
   }

   public static void onDamageBlock(class_2338 var0, class_2350 var1, CallbackInfoReturnable<Boolean> var2, int var3) {
      class_2350 var12 = var1;
      class_2338 var14 = var0;
      String[] var15 = C_00CC();
      Game$6 var13 = new Game$6(var14, var12);
      String[] var6 = var15;
      Stage var11 = Stage.getStage(var3);
      EventBus.post(var13, var11);
      CallbackInfoReturnable var10002 = EventCancellable.isCancelled();
      if (var6 == null) {
         if (var10002 == false) {
            return;
         }

         var10002 = var2;
         CallbackInfoReturnable.isCancellable();
      }

      if (var10002 != false) {
         int var10005 = 2 ^ 3;
         EventCancellable.setCancelled(true ^ true);
      }
   }

   public static void onDisconnect(int var0, CallbackInfo var1) {
      int var6 = var0;
      Stage var5 = Stage.getStage(var6);
      String[] var10000 = C_00CC();
      EventQuit var12 = new EventQuit(EventQuit$Reason.DISCONNECT);
      String[] var4 = var10000;
      Stage var11 = var5;
      EventBus.post(var12, var11);
      if (EventCancellable.isCancelled() && (var4 != null || var1 != null)) {
         CallbackInfo.cancel();
      }
   }

   public static class_2561 onAddMessage(class_2561 var0) {
      class_2561 var4 = var0;
      C_00CC();
      EventAddChat var5 = new EventAddChat(var4);
      EventBus var10001 = RusherhackImpl49.Վ;
      EventBus.post(var5);
      EventBus var3 = var10001;
      return var3 == null && EventCancellable.isCancelled() ? null : EventAddChat.getChatComponent();
   }

   public static void onLoadChunk(int var0, int var1, class_2818 var2, CallbackInfoReturnable<class_2818> var3, int var4) {
      int var12 = var1;
      var1 = var0;
      EventChunk$Load var13 = new EventChunk$Load(new class_1923(var1, var12), var2);
      Stage var11 = Stage.getStage(var4);
      EventBus.post(var13, var11);
   }

   public static void onRenderItemSlot(class_332 var0, class_1735 var1, int var2, CallbackInfo var3) {
      class_1735 var11 = var1;
      class_332 var13 = var0;
      EventCancellableImpl2 var12 = new EventCancellableImpl2(var13, var11);
      Stage var10 = Stage.getStage(var2);
      EventBus.post(var12, var10);
      if (EventCancellable.isCancelled()) {
         CallbackInfo.cancel();
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void onRenderLevel(class_9779 var0, class_765 var1, Operation<Void> var2) {
      String[] var5 = C_00CC();
      class_9779 var6 = var0;
      boolean var11;
      Operation var10000 = var11 = o();
      if (var5 == null) {
         if (var10000 != false) {
            int var10003 = 3 & 5;
            IMixinLightTexture.setUpdateLightTexture(true & true);
         }

         JsonSerializableImpl2 = var11;
         boolean var9 = false /* VF: Semaphore variable */;

         try {
            var9 = true;
            var10000 = var2;
            int var16 = 3 >> 1;
            Object[] var10001 = new Object[3 >> 1];
            int var17 = 1;
            var17 = 2 & 5;
            boolean var10005 = true;
            var10001[var17] = var6;
            Operation.call(var10001);
            var9 = false;
         } finally {
            if (var9) {
               int var14 = 5 >> 3;
               boolean var10002 = true;
               JsonSerializableImpl2 = (var14 != 0);
            }
         }

         int var15 = 3 >> 2;
         boolean var19 = true;
         JsonSerializableImpl2 = (var15 != 0);
      }

      if (var10000 != false) {
         int var20 = 5 >> 2;
         IMixinLightTexture.setUpdateLightTexture((5 >> 2 != 0));
         class_765.method_3313(1.0F);
      }
   }

   public static void isPlayerControllingCamera(class_746 var0, CallbackInfoReturnable<Boolean> var1) {
      String[] var4 = C_00CC();
      Module_E42AA4 var10001 = class_746.equals(Globals.mc.field_1724);
      if (var4 == null) {
         if (var10001 == false) {
            return;
         }

         var10001 = Module_E42AA4.հ;
         ToggleableModule.isToggled();
      }

      if (var10001 != false) {
         int var10004 = 3 >> 1;
         CallbackInfoReturnable.setReturnValue(Boolean.valueOf((3 >> 1 != 0)));
      }
   }

   public static void onReceivePacket(class_2596<?> var0, CallbackInfo var1, boolean var2) {
      String[] var5 = C_00CC();
      Object var12 = var2;
      class_2596 var14 = var0;
      if (var14 != null) {
         class_310 var15 = Globals.mc;
         if (var5 == null) {
            if (Globals.mc.field_1724 == null) {
               return;
            }

            var15 = Globals.mc;
         }

         if (var15.field_1687 != null) {
            var16 = (Module_425F2B)var12;
            label66:
            if (var5 == null) {
               label64:
               if (var12 == false) {
                  var16 = Module_425F2B.ShortListHudElementImpl2;
                  if (var5 == null) {
                     if (Module_425F2B.ShortListHudElementImpl2 == null) {
                        break label64;
                     }

                     var16 = Module_425F2B.ShortListHudElementImpl2;
                  }

                  boolean var10001 = ToggleableModule.isToggled();
                  if (var5 != null) {
                     break label66;
                  }

                  if (var10001) {
                     boolean var10002 = Module_425F2B.ą(var14);
                     if (var5 != null) {
                        break label66;
                     }

                     if (var10002) {
                        CallbackInfo.cancel();
                        return;
                     }
                  }
               }

               var16 = (Module_425F2B)var12;
            }

            Stage var13 = var16 != false ? Stage.POST : Stage.PRE;
            EventPacket$Receive var6 = new EventPacket$Receive(var14);
            Stage var11 = var13;
            EventBus.post(var6, var11);
            if (EventCancellable.isCancelled()) {
               CallbackInfo.cancel();
            }

            return;
         }
      }
   }

   public static void onRenderChat(class_332 var0, int var1, int var2, int var3, int var4, CallbackInfo var5) {
      int var13 = var1;
      class_332 var15 = var0;
      class_315.method_42539();
      if (class_7172.method_41753() != class_1659.field_7536) {
         Stage var16 = Stage.getStage(var4);
         org.rusherhack.client.impl.events.game.render.EventCancellableImpl3 var14 = new org.rusherhack.client.impl.events.game.render.EventCancellableImpl3(var15, var13, var2, var3);
         Stage var12 = var16;
         EventBus.post(var14, var12);
         if (EventCancellable.isCancelled()) {
            CallbackInfo.cancel();
         }
      }
   }

   public static void modifyTridentCollision(Args var0, class_1309 var1) {
      String[] var4 = C_00CC();
      class_1309 var5 = var1;
      Module_474312 var10000 = var5 instanceof class_746;
      if (var4 == null) {
         if (var10000 == false) {
            return;
         }

         var10000 = Module_474312.EventCancellableImpl9;
         ToggleableModule.isToggled();
      }

      if (var10000 != false) {
         int var10001 = 3 & 4;
         boolean var10003 = true;
         Args.set(var10001, 1.0);
      }
   }

   public static void onBlockPlacePacket(class_1268 var0, class_3965 var1, class_1269 var2) {
      String[] var5 = C_00CC();
      class_1269 var12 = var2;
      class_1268 var13 = var0;
      if (var5 != null || ToggleableModule.isToggled()) {
         class_1269 var10 = var12;
         class_3965 var11 = var1;
         Ɉ.C_0254(var13, var11, var10);
      }
   }

   public static void getEntityStepHeight(class_1297 var0, CallbackInfoReturnable<Float> var1) {
      String[] var4 = C_00CC();
      class_1297 var5 = var0;
      class_1297 var10000 = var5;
      if (var4 == null) {
         if (!(var5 instanceof class_1309)) {
            return;
         }

         var10000 = var5;
      }

      var0 = (class_1309)var10000;
      Game$2 var10001 = new Game$2();
      this(var1, CallbackInfoReturnable.getReturnValueF());
      Game$2 var7 = var10001;
      EventBus.post(var7);
      CallbackInfoReturnable.setReturnValue(EventImpl5.Rusherhack$134());
   }

   private static void Module_8EDE0D(String var0) {
      String[] var3 = C_00CC();
      if (var3 == null) {
         if (C_01D6) {
            return;
         }

         class_3545 var10001 = (class_3545)HashMap.get(var0);
         Runnable var10002 = (Runnable)class_3545.method_15441();
         Runnable.run();
      }
   }

   public static void onHotbarScroll(double var0, CallbackInfo var2) {
      EventCancellableImpl17 var1 = new EventCancellableImpl17(var0);
      EventBus.post(var1);
      if (EventCancellable.isCancelled()) {
         CallbackInfo.cancel();
      }
   }

   public static void forcePlaceHook(class_1657 var0, CallbackInfoReturnable<Boolean> var1) {
      String[] var4 = C_00CC();
      class_1657 var5 = var0;
      Module_3A39C1 var10001 = class_1657.equals(Globals.mc.field_1724);
      if (var4 == null) {
         if (var10001 == false) {
            return;
         }

         var10001 = Module_3A39C1.RusherhackImpl32;
         ToggleableModule.isToggled();
      }

      if (var10001 != false) {
         class_239 var8 = Globals.mc.field_1765;
         if ((var4 != null || Globals.mc.field_1765 instanceof class_3965) && var4 == null) {
            class_1268[] var11;
            int var7 = (var11 = class_1268.values()).length;
            class_1657 var12 = 3 >> 2;
            boolean var10003 = true;
            class_1657 var6 = var12;

            while (var12 < var7) {
               class_1268 var9 = var11[var6];
               var12 = var5;
               class_1799 var10 = class_1657.method_5998(var9);
               class_1799 var10004 = Module_3A39C1.ResizeableHudElementImpl4(class_1799.method_7909());
               if (var4 == null) {
                  if (var10004 != false) {
                     int var10007 = 2 ^ 3;
                     CallbackInfoReturnable.setReturnValue(true ^ true);
                     return;
                  }

                  var10004 = var10;
                  class_1799.method_7960();
               }

               if (var4 == null) {
                  if (var10004 == false) {
                     return;
                  }

                  var6++;
               }
            }

            return;
         }
      }
   }

   public static boolean onClickCommand(String var0) {
      String[] var3 = C_00CC();
      if (String.startsWith(BlockReference.$("%\u001b$\u00062\u001c?\u000f4\u0005y\r?\u000f#T"))) {
         int var10001 = 3 & 5;
         String var4 = RenderImpl4.Module_1A2A56("\u0007m\u0006p\u0010j\u001dy\u0016s[{\u001dy\u0001\"");
         ChatUtils.print(String.substring(String.length()));
         boolean var10005 = true;
         return (boolean)var4;
      } else {
         boolean var10003 = true;
         return false;
      }
   }

   public static void getCameraFov(class_4184 var0, float var1, boolean var2, CallbackInfoReturnable<Float> var3) {
      String[] var6 = C_00CC();
      Module_B1E7B6 var10000 = (Module_B1E7B6)var2;
      if (var6 == null) {
         if (var2 != false) {
            Float var10002 = (Float)CallbackInfoReturnable.getReturnValue();
            Float.floatValue();
            CallbackInfoReturnable.setReturnValue(Ȗ.Module_E23B24 / Ȗ.C_04A8());
            return;
         }

         var10000 = Module_B1E7B6.Ŗ;
         ToggleableModule.isToggled();
      }

      if (var6 == null) {
         if (var10000 == false) {
            return;
         }

         var10000 = (Module_B1E7B6)var2;
      }

      if (var10000 == false) {
         CallbackInfoReturnable.setReturnValue((Float)Setting.getValue());
      }
   }

   public static void isNoGravity(class_1297 var0, CallbackInfoReturnable<Boolean> var1) {
      String[] var4 = C_00CC();
      if (var4 != null || Globals.mc.field_1724 != null) {
         Module_7C0FA7 var10002 = class_1297.equals(class_746.method_49694());
         if (var4 == null) {
            if (var10002 == false) {
               return;
            }

            var10002 = Module_7C0FA7.helpCommand;
            ToggleableModule.isToggled();
         }

         if (var10002 != false) {
            int var10005 = 3 & 5;
            CallbackInfoReturnable.setReturnValue(true & true);
         }
      }
   }

   public static void onStopDestroyBlock(CallbackInfo var0) {
      if (org.rusherhack.client.impl.Ε.Rusherhack$98()) {
         CallbackInfo.cancel();
      }
   }

   public static void onRender3D(class_4587 var0, float var1, int var2) {
      int var10 = var2;
      class_4587 var13 = var0;
      Stage var11 = Stage.getStage(var10);
      class_10209.method_64146();
      class_3695.method_15396("rusherhack_render3d_" + Stage.name());
      class_4587.method_22903();
      EventRender3D var12 = new EventRender3D(RusherHackAPI.getRenderer3D(), var13, var1);
      Stage var9 = var11;
      EventBus.post(var12, var9);
      class_4587.method_22909();
      class_10209.method_64146();
      class_3695.method_15407();
   }

   public static boolean shouldUseStrongGlint() {
      String[] var2 = C_00CC();
      if (var2 != null || Module_0FEF57.DataOutputImpl != null) {
         boolean var10001 = ToggleableModule.isToggled();
         if (var2 != null) {
            return var10001;
         }

         if (var10001) {
            BooleanSetting var4 = Module_0FEF57.ResizeableWindowImpl8;
            Boolean var10002 = (Boolean)Setting.getValue();
            boolean var10003 = Boolean.booleanValue();
            if (var2 != null) {
               return (boolean)var4;
            }

            if (var10003) {
               int var10005 = 3 >> 1;
               return (3 >> 1 != 0);
            }
         }
      }

      boolean var3 = true;
      return false;
   }

   public static void onInputTick(class_744 var0, int var1) {
      class_744 var5 = var0;
      String[] var10000 = C_00CC();
      Stage var18 = Stage.getStage((int)var1);
      String[] var4 = var10000;
      if (var5.equals(Globals.mc.field_1724.field_3913)) {
         PlayerInput$Builder var7 = new PlayerInput$Builder(var5.field_54155);
         if (var1 <= 0) {
            PlayerInput$Builder.forward(class_304.method_1434());
            PlayerInput$Builder.backwards(class_304.method_1434());
            PlayerInput$Builder.left(class_304.method_1434());
            PlayerInput$Builder.right(class_304.method_1434());
            PlayerInput$Builder.jump(class_304.method_1434());
            PlayerInput$Builder.sneak(class_304.method_1434());
         }

         PlayerInput var6 = PlayerInput$Builder.build();
         EventInputTick var21 = new EventInputTick(var7);
         Stage var16 = var18;
         EventBus.post(var21, var16);
         PlayerInput var19 = PlayerInput$Builder.build();
         boolean var10004 = PlayerInput.equals(var19);
         if (var4 == null) {
            if (var10004) {
               return;
            }

            PlayerInput.forward();
         }

         PlayerInput var10005 = var19;
         boolean var10006 = PlayerInput.forward();
         if (var4 == null) {
            if (var19 != var10006) {
               var10005 = 4 ^ 5;
               int var10007 = 4 ^ 5;
            } else {
               var10005 = false;
               var10006 = true;
            }
         }

         PlayerInput var22 = var10005;
         PlayerInput.backwards();
         PlayerInput var24 = var19;
         boolean var10008 = PlayerInput.backwards();
         if (var4 == null) {
            if (var19 != var10008) {
               var24 = 5 >> 2;
               int var10009 = 5 >> 2;
            } else {
               var24 = false;
               var10008 = true;
            }
         }

         PlayerInput var8 = var24;
         PlayerInput.left();
         PlayerInput var26 = var19;
         boolean var10010 = PlayerInput.left();
         if (var4 == null) {
            if (var19 != var10010) {
               var26 = 5 >> 2;
               int var10011 = 5 >> 2;
            } else {
               var26 = false;
               var10010 = true;
            }
         }

         PlayerInput var9 = var26;
         PlayerInput.right();
         PlayerInput var28 = var19;
         boolean var10012 = PlayerInput.right();
         if (var4 == null) {
            if (var19 != var10012) {
               var28 = 3 >> 1;
               int var10013 = 3 >> 1;
            } else {
               var28 = false;
               var10012 = true;
            }
         }

         PlayerInput var10 = var28;
         PlayerInput.jumping();
         PlayerInput var30 = var19;
         boolean var10014 = PlayerInput.jumping();
         if (var4 == null) {
            if (var19 != var10014) {
               var30 = 4 ^ 5;
               int var10015 = 4 ^ 5;
            } else {
               var30 = false;
               var10014 = true;
            }
         }

         PlayerInput var11 = var30;
         PlayerInput.sneaking();
         PlayerInput var32 = var19;
         boolean var10016 = PlayerInput.sneaking();
         if (var4 == null) {
            if (var19 != var10016) {
               var32 = 2 ^ 3;
               int var10017 = 2 ^ 3;
            } else {
               var32 = false;
               var10016 = true;
            }
         }

         var6 = var32;
         var32 = (PlayerInput)var1;
         if (var4 == null) {
            if (var1 > 0) {
               new class_10185();
               PlayerInput.forward();
               PlayerInput.backwards();
               Object var10024 = PlayerInput.left();
               this(PlayerInput.right(), (boolean)var19, PlayerInput.jumping(), (boolean)var19, PlayerInput.sneaking(), (boolean)var5.field_54155, class_10185.comp_3165());
               Object var17 = var10024;
               ((class_744)var19).field_54155 = (class_10185)var17;
               IMixinClientInput.setMoveVector(PlayerInput.horizontalVector());
               return;
            }

            var32 = var22;
         }

         if (var4 == null) {
            if (var32 != false) {
               class_304.method_23481(PlayerInput.forward());
            }

            var32 = var8;
         }

         if (var4 == null) {
            if (var32 != false) {
               class_304.method_23481(PlayerInput.backwards());
            }

            var32 = var9;
         }

         if (var4 == null) {
            if (var32 != false) {
               class_304.method_23481(PlayerInput.left());
            }

            var32 = var10;
         }

         if (var4 == null) {
            if (var32 != false) {
               class_304.method_23481(PlayerInput.right());
            }

            var32 = var11;
         }

         if (var4 == null) {
            if (var32 != false) {
               class_304.method_23481(PlayerInput.jumping());
            }

            var32 = var6;
         }

         if (var32 != false) {
            class_304.method_23481(PlayerInput.sneaking());
         }
      }
   }

   public static boolean stopFireworkBoost() {
      Μ var2 = new Μ();
      EventBus.post(var2);
      return EventCancellable.isCancelled();
   }

   public static boolean shouldUseCustomSky() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IllegalStateException: Invalid switch case set: [[const(1)], [const(2)], [const(3)], [null]] for selector of type Lorg/rusherhack/client/api/utils/objects/Dimension;
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchHeadExprent.checkExprTypeBounds(SwitchHeadExprent.java:63)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarTypeProcessor.checkTypeExpr(VarTypeProcessor.java:156)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarTypeProcessor.checkTypeExprent(VarTypeProcessor.java:137)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarTypeProcessor.lambda$processVarTypes$2(VarTypeProcessor.java:125)
      //   at org.jetbrains.java.decompiler.modules.decompiler.flow.DirectGraph.iterateExprents(DirectGraph.java:114)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarTypeProcessor.processVarTypes(VarTypeProcessor.java:125)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarTypeProcessor.calculateVarTypes(VarTypeProcessor.java:44)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarVersionsProcessor.setVarVersions(VarVersionsProcessor.java:68)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarProcessor.setVarVersions(VarProcessor.java:47)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:241)
      //
      // Bytecode:
      // 000: invokestatic org/rusherhack/mixin/MixinHelper.C_00CC ()[Ljava/lang/String;
      // 003: astore 2
      // 004: getstatic org/rusherhack/client/impl/Render$18.TextHudElementImpl Lorg/rusherhack/client/impl/Render$18;
      // 007: aload 2
      // 008: ifnonnull 01b
      // 00b: ifnull 05c
      // 00e: goto 018
      // 011: checkcast java/lang/MatchException
      // 014: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 017: athrow
      // 018: getstatic org/rusherhack/client/impl/Render$18.TextHudElementImpl Lorg/rusherhack/client/impl/Render$18;
      // 01b: invokestatic org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 01e: aload 2
      // 01f: ifnonnull 06a
      // 022: ifeq 05c
      // 025: goto 02f
      // 028: checkcast java/lang/MatchException
      // 02b: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 02e: athrow
      // 02f: getstatic org/rusherhack/client/impl/Render$18.TextHudElementImpl Lorg/rusherhack/client/impl/Render$18;
      // 032: checkcast org/rusherhack/client/impl/Render$18
      // 035: getfield org/rusherhack/client/impl/Render$18.Щ Lorg/rusherhack/core/setting/BooleanSetting;
      // 038: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 03b: checkcast java/lang/Boolean
      // 03e: invokestatic java/lang/Boolean.booleanValue ()Z
      // 041: aload 2
      // 042: ifnonnull 06a
      // 045: goto 04f
      // 048: checkcast java/lang/MatchException
      // 04b: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 04e: athrow
      // 04f: ifne 06b
      // 052: goto 05c
      // 055: checkcast java/lang/MatchException
      // 058: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 05b: athrow
      // 05c: bipush 0
      // 05d: bipush 1
      // 05e: dup
      // 05f: pop2
      // 060: goto 06a
      // 063: checkcast java/lang/MatchException
      // 066: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 069: athrow
      // 06a: ireturn
      // 06b: invokestatic org/rusherhack/client/api/utils/objects/Dimension.getLoaded ()Lorg/rusherhack/client/api/utils/objects/Dimension;
      // 06e: dup
      // 06f: astore 3
      // 070: ifnonnull 081
      // 073: bipush 3
      // 074: bipush 4
      // 075: iand
      // 076: bipush 1
      // 077: dup
      // 078: pop2
      // 079: ireturn
      // 07a: checkcast java/lang/MatchException
      // 07d: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 080: athrow
      // 081: getstatic org/rusherhack/mixin/Mixin.EventImpl8 [I
      // 084: aload 3
      // 085: invokestatic org/rusherhack/client/api/utils/objects/Dimension.ordinal ()I
      // 088: iaload
      // 089: aload 2
      // 08a: ifnonnull 106
      // 08d: tableswitch 34 1 3 51 81 103
      // 0a8: checkcast java/lang/MatchException
      // 0ab: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0ae: athrow
      // 0af: new java/lang/MatchException
      // 0b2: dup
      // 0b3: aconst_null
      // 0b4: dup
      // 0b5: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 0b8: athrow
      // 0b9: checkcast java/lang/MatchException
      // 0bc: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0bf: athrow
      // 0c0: getstatic org/rusherhack/client/impl/Render$18.TextHudElementImpl Lorg/rusherhack/client/impl/Render$18;
      // 0c3: bipush 0
      // 0c4: ifne 0f1
      // 0c7: checkcast org/rusherhack/client/impl/Render$18
      // 0ca: getfield org/rusherhack/client/impl/Render$18.C_04C4 Lorg/rusherhack/core/setting/BooleanSetting;
      // 0cd: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0d0: checkcast java/lang/Boolean
      // 0d3: invokestatic java/lang/Boolean.booleanValue ()Z
      // 0d6: ireturn
      // 0d7: checkcast java/lang/MatchException
      // 0da: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0dd: athrow
      // 0de: getstatic org/rusherhack/client/impl/Render$18.TextHudElementImpl Lorg/rusherhack/client/impl/Render$18;
      // 0e1: checkcast org/rusherhack/client/impl/Render$18
      // 0e4: getfield org/rusherhack/client/impl/Render$18.Э Lorg/rusherhack/core/setting/BooleanSetting;
      // 0e7: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0ea: checkcast java/lang/Boolean
      // 0ed: invokestatic java/lang/Boolean.booleanValue ()Z
      // 0f0: ireturn
      // 0f1: goto 0c3
      // 0f4: getstatic org/rusherhack/client/impl/Render$18.TextHudElementImpl Lorg/rusherhack/client/impl/Render$18;
      // 0f7: checkcast org/rusherhack/client/impl/Render$18
      // 0fa: getfield org/rusherhack/client/impl/Render$18.C_01A0 Lorg/rusherhack/core/setting/BooleanSetting;
      // 0fd: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 100: checkcast java/lang/Boolean
      // 103: invokestatic java/lang/Boolean.booleanValue ()Z
      // 106: ireturn
   }

   public static void shouldShowEntityNametag(class_1297 var0, CallbackInfoReturnable<Boolean> var1) {
      class_1297 var4 = var0;
      EventRenderEntity$Nametag$Check var10001 = new EventRenderEntity$Nametag$Check();
      this(var1, CallbackInfoReturnable.getReturnValueZ());
      EventRenderEntity$Nametag$Check var5 = var10001;
      EventBus.post(var5);
      EventRenderEntity$Nametag$Check.shouldShowName();
      if (var1 != CallbackInfoReturnable.getReturnValueZ()) {
         CallbackInfoReturnable.setReturnValue(EventRenderEntity$Nametag$Check.shouldShowName());
      }
   }

   public static <Value> void getEnvironmentAttribute(class_12197<Value> var0, CallbackInfoReturnable<Value> var1) {
      String[] var4 = C_00CC();
      CallbackInfoReturnable var5 = var1;
      class_12197 var6 = var0;
      if (Render$18.TextHudElementImpl != null) {
         if (var6 == class_12206.field_63746) {
            testCommand(var5);
         } else if (var6 == class_12206.field_64126) {
            ArgImpl10(var5);
         } else {
            if (var6 == class_12206.field_64339) {
               Rusherhack$52(var5);
            }
         }
      }
   }

   public static void onConnectToServer(class_639 var0, class_642 var1) {
      class_642 var2 = var1;
      class_639 var3 = var0;
      EventBus.post(new org.rusherhack.client.impl.events.game.EventImpl7(var3, var2));
   }

   public static double getBlockReach(double param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IllegalStateException: Invalid switch case set: [[const(1)], [const(2)], [null]] for selector of type [I
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchHeadExprent.checkExprTypeBounds(SwitchHeadExprent.java:63)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarTypeProcessor.checkTypeExpr(VarTypeProcessor.java:156)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarTypeProcessor.checkTypeExprent(VarTypeProcessor.java:137)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarTypeProcessor.lambda$processVarTypes$2(VarTypeProcessor.java:125)
      //   at org.jetbrains.java.decompiler.modules.decompiler.flow.DirectGraph.iterateExprents(DirectGraph.java:114)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarTypeProcessor.processVarTypes(VarTypeProcessor.java:125)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarTypeProcessor.calculateVarTypes(VarTypeProcessor.java:44)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarVersionsProcessor.setVarVersions(VarVersionsProcessor.java:68)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarProcessor.setVarVersions(VarProcessor.java:47)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:241)
      //
      // Bytecode:
      // 00: invokestatic org/rusherhack/mixin/MixinHelper.C_00CC ()[Ljava/lang/String;
      // 03: astore 4
      // 05: getstatic org/rusherhack/client/impl/ʤ.Ų Lorg/rusherhack/client/impl/ʤ;
      // 08: invokestatic org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 0b: aload 4
      // 0d: ifnonnull 3d
      // 10: ifeq 8c
      // 13: goto 1d
      // 16: checkcast java/lang/MatchException
      // 19: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1c: athrow
      // 1d: getstatic org/rusherhack/mixin/Mixin.k [I
      // 20: getstatic org/rusherhack/client/impl/ʤ.Ų Lorg/rusherhack/client/impl/ʤ;
      // 23: checkcast org/rusherhack/client/impl/ʤ
      // 26: getfield org/rusherhack/client/impl/ʤ.Ȳ Lorg/rusherhack/core/setting/EnumSetting;
      // 29: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2c: checkcast org/rusherhack/client/impl/C_0183
      // 2f: invokestatic org/rusherhack/client/impl/C_0183.ordinal ()I
      // 32: iaload
      // 33: goto 3d
      // 36: checkcast java/lang/MatchException
      // 39: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 3c: athrow
      // 3d: lookupswitch 27 2 1 44 2 75
      // 58: new java/lang/MatchException
      // 5b: dup
      // 5c: aconst_null
      // 5d: dup
      // 5e: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 61: athrow
      // 62: checkcast java/lang/MatchException
      // 65: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 68: athrow
      // 69: getstatic org/rusherhack/client/impl/ʤ.Ų Lorg/rusherhack/client/impl/ʤ;
      // 6c: bipush 0
      // 6d: ifne 6c
      // 70: checkcast org/rusherhack/client/impl/ʤ
      // 73: getfield org/rusherhack/client/impl/ʤ.Ҟ Lorg/rusherhack/core/setting/NumberSetting;
      // 76: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 79: checkcast java/lang/Float
      // 7c: invokestatic java/lang/Float.floatValue ()F
      // 7f: f2d
      // 80: dreturn
      // 81: checkcast java/lang/MatchException
      // 84: invokestatic org/rusherhack/mixin/MixinHelper.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 87: athrow
      // 88: ldc2_w 128.0
      // 8b: dreturn
      // 8c: dload 0
      // 8d: dreturn
   }

   public static boolean shouldCancelElytraSpin() {
      return Х.Ǵ;
   }

   public static void onRenderEffect(CallbackInfo var0, int var1) {
      String[] var10000 = C_00CC();
      C_0257 var6 = null;
      String[] var4 = var10000;
      switch (var1) {
         case 0:
            var6 = new C_0257();
         default:
            if (var4 == null) {
               if (var6 == null) {
                  return;
               }

               EventBus.post(var6);
            }

            if (EventCancellable.isCancelled()) {
               CallbackInfo.cancel();
            }
      }
   }

   public static void onRenderOverlay(CallbackInfo var0, int var1) {
      int var2 = var1;
      C_0543 var3 = C_0543.ύ(var2);
      EventCancellableImpl14 var4 = new EventCancellableImpl14(var3);
      EventBus.post(var4);
      if (EventCancellable.isCancelled()) {
         CallbackInfo.cancel();
      }
   }

   public static void onKeyPress(long var0, int var2, int var3, int var4, int var5, CallbackInfo var6, int var7) {
      int var15 = var7;
      var7 = var2;
      Stage var1 = Stage.getStage(var15);
      EventKeyboard var17 = new EventKeyboard(var7, var3, var4, var5);
      Stage var14 = var1;
      EventBus.post(var17, var14);
      if (EventCancellable.isCancelled()) {
         CallbackInfo.cancel();
      }
   }

   public static void onViewTransform(CallbackInfo var0, int var1) {
      C_03B6 var5 = null;
      C_03B6 var10000;
      switch (var1) {
         case 1:
            var10000 = var5 = new C_0473();
            break;
         case 2:
            var5 = new C_016D();
         default:
            var10000 = var5;
      }

      if (var10000 != null) {
         EventBus.post(var5);
         if (EventCancellable.isCancelled()) {
            CallbackInfo.cancel();
         }
      }
   }

   public static void onAttack(class_1657 var0, class_1297 var1, CallbackInfo var2, int var3) {
      class_1657 var8 = var0;
      C_00CC();
      boolean var7 = class_1657.method_5715();
      EventInteract var15 = new EventInteract(var1, class_1268.field_5808, var7, EventInteract$Action.ATTACK, null);
      class_1657 var6 = var8;
      Stage var13 = Stage.getStage((int)var3);
      EventBus.post(var15, var13);
      EventInteract var10003 = EventCancellable.isCancelled();
      if (var6 == null) {
         if (var10003 != 0) {
            CallbackInfo.cancel();
            return;
         }

         var10003 = (EventInteract)var3;
      }

      int var10004 = -1;
      boolean var10006 = true;
      if (var6 == null) {
         if (var10003 != -1) {
            return;
         }

         var10003 = var15;
         var10004 = EventInteract.isUsingSecondaryAction();
      }

      if (var10003 != var10004) {
         boolean var14 = EventInteract.isUsingSecondaryAction();
         class_634.method_52787(class_2824.method_34206((class_1297)var15, var14));
         if (var6 == null) {
            if (class_636.method_2920() != class_1934.field_9219) {
               class_1657.method_7324(var1);
               class_1657.method_7350();
            }

            CallbackInfo.cancel();
         }
      }
   }

   public static boolean onRenderChatInput(class_332 var0, int var1, class_342 var2) {
      class_342 var10 = var2;
      class_332 var13 = var0;
      Stage var12 = Stage.getStage(var1);
      EventCancellable$4 var11 = new EventCancellable$4(var13, var10);
      Stage var9 = var12;
      EventBus.post(var11, var9);
      return EventCancellable.isCancelled();
   }

   public static void getLiquidBlockShape(class_2680 var0, class_1922 var1, class_2338 var2, class_3726 var3, CallbackInfoReturnable<class_265> var4) {
      String[] var7 = C_00CC();
      if (var7 != null || Ž.С != null) {
         class_746 var10001 = ToggleableModule.isToggled();
         if (var7 == null) {
            if (var10001 == false) {
               return;
            }

            var10001 = Globals.mc.field_1724;
            class_746.method_5777(class_3486.field_15517);
         }

         if (var7 == null) {
            if (var10001 != false) {
               return;
            }

            var10001 = Globals.mc.field_1724;
            class_746.method_5777(class_3486.field_15518);
         }

         if (var10001 == false) {
            CallbackInfoReturnable.setReturnValue(class_259.method_1077());
         }
      }
   }

   public static void onEntityRemove(class_1297 var0, class_5529 var1, CallbackInfo var2, int var3) {
      class_5529 var11 = var1;
      class_1297 var13 = var0;
      EventEntity$Remove var12 = new EventEntity$Remove(var13, var11);
      Stage var10 = Stage.getStage(var3);
      EventBus.post(var12, var10);
      if (EventCancellable.isCancelled()) {
         CallbackInfo.cancel();
      }
   }

   public static void onGameStop(CallbackInfo var0) {
      String[] var10000 = C_00CC();
      EventQuit var10 = new EventQuit(EventQuit$Reason.GAME_QUIT);
      String[] var3 = var10000;
      Stage var9 = Stage.PRE;
      EventBus.post(var10, var9);
      if (var3 == null) {
         if (!EventCancellable.isCancelled()) {
            return;
         }

         class_310.method_22683();
         long var10004 = class_1041.method_4490();
         int var10005 = 5 >> 3;
         boolean var10007 = true;
         GLFW.glfwSetWindowShouldClose(var10004, (var10005 != 0));
      }

      CallbackInfo.cancel();
   }

   public static void getWeatherLevel(CallbackInfoReturnable<Float> var0, int var1) {
      int var2 = var1;
      C_0247 var3 = var2 == 0 ? C_0247.RAINSNOW : C_0247.THUNDER;
      EventCancellableImpl16 var4 = new EventCancellableImpl16(var3);
      EventBus.post(var4);
      if (EventCancellable.isCancelled()) {
         CallbackInfoReturnable.setReturnValue(0.0F);
      }
   }

   public static void onBlockChange(class_2338 var0, class_2680 var1, int var2, CallbackInfoReturnable<Boolean> var3, int var4) {
      class_2680 var12 = var1;
      class_2338 var14 = var0;
      if (Մ && Globals.mc.field_1687 != null && var14 != null && var12 != null) {
         Game$3 var13 = new Game$3(var14, var12, var2);
         Stage var11 = Stage.getStage(var4);
         EventBus.post(var13, var11);
         if (EventCancellable.isCancelled()) {
            int var10003 = 2 & 5;
            boolean var10005 = true;
            CallbackInfoReturnable.setReturnValue(Boolean.valueOf((var10003 != 0)));
         }
      }
   }

   public static void setEntityRenderStateEntity(class_10017 var0, class_1297 var1, float var2) {
      String[] var5 = C_00CC();
      class_10017 var6 = var0;
      class_10017 var10000 = var6;
      if (var5 == null) {
         if (!(var6 instanceof ExtEntityRenderState)) {
            return;
         }

         var10000 = var6;
      }

      ExtEntityRenderState var7 = (ExtEntityRenderState)var10000;
      if (var1 != null) {
         int var8 = 3 & 5;
         ExtEntityRenderState.rusherhack$setEntityId(class_1297.method_5628());
         ExtEntityRenderState.rusherhack$setPartialTick((float)var1);
         boolean var10006 = true;
         ExtEntityRenderState.rusherhack$setShouldRenderModel((boolean)var7);
      }
   }

   public static void onSocialManagerRemovePlayer(UUID var0, String var1) {
      String var2 = var1;
      UUID var4 = var0;
      EventPlayerConnection var5 = new EventPlayerConnection();
      Serializable var10004;
      if (var2 != null) {
         var10004 = var2;
      } else {
         var10004 = var4;
         UUID.toString();
      }

      this(EventPlayerConnection$Action.LEAVE, var4, var10004, null);
      EventPlayerConnection var3 = var5;
      EventBus.post(var3);
   }

   public static int getTabListBackgroundColor(int var0) {
      String[] var3 = C_00CC();
      int var10001 = ToggleableModule.isToggled();
      if (var3 == null) {
         if (var10001 != 0) {
            BooleanSetting var4 = Module_43DA93.v.ϑ;
            Boolean var10002 = (Boolean)Setting.getValue();
            boolean var10003 = Boolean.booleanValue();
            if (var3 != null) {
               return (int)var4;
            }

            if (var10003) {
               return ColorSetting.getValueRGB();
            }
         }

         var10001 = var0;
      }

      return var10001;
   }

   public static void onUpdateHitResult(float var0) {
      float var3 = var0;
      if (Մ && Globals.mc.field_1724 != null) {
         EventImpl3 var4 = new EventImpl3(var3);
         EventBus.post(var4);
      }
   }

   public static void onMouseMove(long var0, double var2, double var4, CallbackInfo var6) {
      EventMouse$Move var1 = new EventMouse$Move(var2, var4);
      EventBus.post(var1);
      if (EventCancellable.isCancelled()) {
         CallbackInfo.cancel();
      }
   }

   public static int getTabListHeight(int var0) {
      String[] var3 = C_00CC();
      if (ToggleableModule.isToggled()) {
         Integer var10002 = (Integer)Setting.getValue();
         return Integer.intValue();
      } else {
         return var0;
      }
   }

   public static void playerHasForwardImpulse(CallbackInfoReturnable<Boolean> var0) {
      String[] var3 = C_00CC();
      IFeature var10001 = ToggleableModule.isToggled();
      if (var3 == null) {
         if (var10001 == false) {
            return;
         }

         var10001 = Module_1ECB3E.Module_45F40C.ű;
         Boolean var10002 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      if (var3 == null) {
         if (var10001 == false) {
            return;
         }

         var10001 = Module_1ECB3E.Module_45F40C;
         Module_1ECB3E.Լ();
      }

      if (var10001 != false) {
         int var10004 = 3 >> 1;
         CallbackInfoReturnable.setReturnValue(Boolean.valueOf((3 >> 1 != 0)));
      }
   }

   public static boolean isPlayerDestroyingBlock(class_636 var0) {
      String[] var3 = C_00CC();
      class_636 var10001 = org.rusherhack.client.impl.Ε.Rusherhack$98();
      if (var3 == null) {
         if (var10001 != false) {
            int var4 = 2 & 5;
            boolean var10003 = true;
            return (var4 != 0);
         }

         var10001 = var0;
         class_636.method_2923();
      }

      return (boolean)var10001;
   }

   public static void onSocialManagerAddPlayer(class_640 var0) {
      String[] var3 = C_00CC();
      class_640 var4 = var0;
      if (Globals.mc.field_1724 != null && Globals.mc.field_1687 != null) {
         boolean var10003 = true;
         if (Globals.mc.field_1724.field_6012 >= 20) {
            GameProfile var5 = class_640.method_2966();
            new EventPlayerConnection();
            EventPlayerConnection$Action var7 = EventPlayerConnection$Action.JOIN;
            this(GameProfile.id(), var5, GameProfile.name(), var4);
            EventPlayerConnection$Action var6 = var7;
            EventBus.post((Event)var6);
            return;
         }
      }
   }

   public static void canOccludeBlock(CallbackInfoReturnable<Boolean> var0) {
      String[] var3 = C_00CC();
      if (Մ && (var3 != null || b.Rusherhack$26 != null) && ToggleableModule.isToggled()) {
         int var10002 = 3 & 4;
         boolean var10004 = true;
         CallbackInfoReturnable.setReturnValue(Boolean.valueOf((var10002 != 0)));
      }
   }

   public static void onPlaceBlock(class_1750 var0, class_2680 var1, CallbackInfoReturnable<Boolean> var2) {
      class_2680 var3 = var1;
      class_1750 var5 = var0;
      Game$5 var4 = new Game$5(var5, var3);
      EventBus.post(var4);
   }

   public static class_241 onPlayerTravel(class_241 var0, boolean var1, int var2) {
      boolean var10 = var1;
      class_241 var12 = var0;
      EventTravel var11 = new EventTravel(var12, var10 ? EventTravel$Action.JUMP : EventTravel$Action.MOVE);
      Stage var9 = Stage.getStage(var2);
      EventBus.post(var11, var9);
      return EventTravel.getRotationVector();
   }

   public static void noSlowHook(int var0, CallbackInfo var1) {
      String[] var4 = C_00CC();
      CallbackInfo var5 = var1;
      int var6 = var0;
      int var10001 = ToggleableModule.isToggled();
      if (var4 == null) {
         if (var10001 == 0) {
            return;
         }

         var10001 = Module_CC6D98.Rusherhack$138.Module_EE8105;
      }

      if (var4 == null) {
         if (var10001 == 0) {
            return;
         }

         var10001 = var6;
      }

      label85: {
         int var10002 = -1;
         int var10004 = 1;
         if (var4 == null) {
            if (var10001 == -1) {
               Render$4 = (3 >> 1 != 0);
               return;
            }

            var10001 = var6;
            if (var4 != null) {
               break label85;
            }

            var10002 = 5 >> 2;
            var10004 = 5 >> 2;
         }

         if (var10001 == var10002) {
            var10001 = 5 >> 3;
            boolean var10003 = true;
            Render$4 = (var10001 != 0);
            return;
         }

         var10001 = var6;
      }

      if (var4 == null) {
         if (var10001 != 0) {
            return;
         }

         var10001 = Render$4;
      }

      label88: {
         if (var4 == null) {
            if (var10001 == 0) {
               return;
            }

            if (var4 != null) {
               break label88;
            }

            var10001 = var5 instanceof CallbackInfoReturnable;
         }

         if (var10001 == 0) {
            return;
         }
      }

      int var8 = 2 & 5;
      boolean var10 = true;
      CallbackInfoReturnable.setReturnValue(Boolean.valueOf((var8 != 0)));
   }

   public static void isMobSaddled(CallbackInfoReturnable<Boolean> var0) {
      String[] var3 = C_00CC();
      BooleanSetting var10001 = ToggleableModule.isToggled();
      if (var3 == null) {
         if (var10001 == false) {
            return;
         }

         var10001 = EventImpl7.Ε.ConfigManagerImpl;
         Boolean var10002 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      if (var10001 != false) {
         int var10004 = 3 >> 1;
         CallbackInfoReturnable.setReturnValue(Boolean.valueOf((3 >> 1 != 0)));
      }
   }

   public static void ArgImpl10(CallbackInfoReturnable<Integer> var0) {
      String[] var3 = C_00CC();
      BooleanSetting var10001 = ToggleableModule.isToggled();
      if (var3 == null) {
         if (var10001 == false) {
            return;
         }

         var10001 = Render$18.TextHudElementImpl.Х;
         Boolean var10002 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      if (var10001 != false) {
         CallbackInfoReturnable.setReturnValue(ColorSetting.getValueRGB());
      }
   }

   public static Color getCurrentModelColor() {
      return EventCancellableImpl14;
   }

   public static class_2586 getBlockEntityRenderStateBlockEntity(class_11954 var0) {
      String[] var3 = C_00CC();
      return var0 instanceof ExtBlockEntityRenderState var5 && Globals.mc.field_1687 != null
         ? class_638.method_8321(ExtBlockEntityRenderState.rusherhack$getBlockEntityPos())
         : null;
   }

   public static class_243 onEntityMove(class_1297 var0, class_243 var1) {
      String[] var4 = C_00CC();
      class_243 var10 = var1;
      class_1297 var12 = var0;
      class_746 var13 = Globals.mc.field_1724;
      if (var4 == null) {
         if (Globals.mc.field_1724 == null) {
            return var10;
         }

         var13 = Globals.mc.field_1724;
         class_746.method_49694();
      }

      if (var4 == null) {
         if (var13 == null) {
            return var10;
         }

         class_746.method_49694();
      }

      if (class_1297.equals(var12)) {
         EventMove$Mount var11 = new EventMove$Mount(var12, var10);
         Stage var9 = Stage.PRE;
         EventBus.post(var11, var9);
         return var4 == null && EventCancellable.isCancelled() ? class_243.field_1353 : EventMove.getMotion();
      } else {
         return var10;
      }
   }

   public static boolean shouldInstantTrident() {
      String[] var2 = C_00CC();
      boolean var10001 = ToggleableModule.isToggled();
      if (var2 == null) {
         if (var10001) {
            BooleanSetting var4 = Module_474312.EventCancellableImpl9.RusherhackImpl9;
            Boolean var10002 = (Boolean)Setting.getValue();
            boolean var10003 = Boolean.booleanValue();
            if (var2 != null) {
               return (boolean)var4;
            }

            if (var10003) {
               int var10005 = 3 >> 1;
               return (3 >> 1 != 0);
            }
         }

         var10001 = false;
         boolean var3 = true;
      }

      return var10001;
   }

   public static void X(String[] var0) {
      ӳ = var0;
   }

   public static String[] C_00CC() {
      return ӳ;
   }

   private static MatchException a(MatchException var0) {
      return var0;
   }

   private static String a(byte[] var0) {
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
