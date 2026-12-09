package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_10185;
import net.minecraft.class_1041;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_243;
import net.minecraft.class_2596;
import net.minecraft.class_2692;
import net.minecraft.class_2708;
import net.minecraft.class_2793;
import net.minecraft.class_2824;
import net.minecraft.class_2833;
import net.minecraft.class_2836;
import net.minecraft.class_2851;
import net.minecraft.class_310;
import net.minecraft.class_3675;
import net.minecraft.class_3928;
import net.minecraft.class_4587;
import net.minecraft.class_634;
import net.minecraft.class_638;
import net.minecraft.class_746;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.packet.IMixinServerboundPlayerInputPacket;
import org.rusherhack.client.api.events.client.EventQuit;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.events.player.EventMove;
import org.rusherhack.client.api.events.player.EventMove$Mount;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.events.render.EventRenderEntity;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.InputBuilder;
import org.rusherhack.client.api.utils.PlayerUtils;
import org.rusherhack.client.api.utils.objects.PlayerInput;
import org.rusherhack.core.command.argument.StringCapture;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;

public final class Module_7C0FA7 extends ToggleableModule {
   private final BooleanSetting Ē;
   private final NumberSetting<Float> Ǣ;
   private final BooleanSetting Ҳ;
   private long CommandImpl12;
   private final NumberSetting<Integer> TextHudElementImpl16;
   private final NumberSetting<Float> ResizeableWindowImpl6;
   private final Timer Ȉ;
   private final NumberSetting<Float> Rusherhack$118;
   private final NumberSetting<Float> ShortListHudElementImpl6;
   private final NumberSetting<Integer> C_01D2;
   private final Timer Ŧ;
   public final BooleanSetting JsonSerializableImpl;
   private final NumberSetting<Integer> Module_BA5656;
   private final Timer Ǭ;
   private int ж;
   private int Ѷ;
   private final BooleanSetting Ι;
   private final NumberSetting<Float> CommandImpl16 = NumberSetting.incremental(0.1);
   private final EnumSetting<C_0450> Rusherhack$116;
   public static Module_7C0FA7 helpCommand;
   private boolean ѿ;
   private final BooleanSetting ǧ;
   private final NumberSetting<Integer> C_04CC;
   private boolean C_03EC;
   private final Timer Rusherhack$135;
   private final BooleanSetting RusherhackImpl12;
   private int Render$4;
   private static final long a = 45698392359671L;
   private static final Map e = new HashMap(13);
   private static final long j;

   @Override
   public void onDisable() {
   }

   @Subscribe
   private void ө(EventPlayerUpdate var1) {
      Module_7C0FA7 var12 = this;
      class_1297 var11 = class_746.method_49694();
      Boolean var10002 = (Boolean)Setting.getValue();
      if (Boolean.booleanValue() && var11 != null) {
         int var10006 = 3 & 4;
         boolean var10008 = true;
         int var10007 = 2 & 5;
         boolean var10009 = true;
         class_634.method_52787(new class_2836((var10006 != 0), (var10007 != 0)));
         new class_2833();
         class_1297.method_73189();
         this(var11, class_1297.method_36455(), (float)var11, class_1297.method_24828());
         class_634.method_52787((class_2596<?>)var11);
         int var10011 = 5 >> 3;
         int var10013 = 1;
         class_1268 var8 = class_1268.field_5810;
         int var9 = var10011;
         class_634.method_52787(class_2824.method_34207(var11, (var9 != 0), var8));
         var10013 = var12.Render$4;
         int var10018 = 3 & 5;
         int var10 = var12.Render$4 + (3 & 5);
         var12.Render$4 = var10;
         class_634.method_52787(new class_2793(var10013));
      }
   }

   @Subscribe
   private void Rusherhack$94(EventPacket$Send var1) {
      Setting[] var4 = Ű.Ã();
      Module_7C0FA7 var13 = this;
      if (class_746.method_49694() != null) {
         Object var10002 = EventPacket.getPacket() instanceof class_2836;
         if (var4 != null) {
            if (var10002 != 0) {
               var10002 = var13.ж;
               if (var4 != null) {
                  if (var13.ж > 0) {
                     return;
                  }

                  var10002 = var13.RusherhackImpl12;
                  Boolean var18 = (Boolean)Setting.getValue();
                  Boolean.booleanValue();
               }

               if (var10002 != 0) {
                  int var10005 = 5 >> 2;
                  EventCancellable.setCancelled((5 >> 2 != 0));
               }

               return;
            }

            var10002 = var13.Ē;
            Boolean var10003 = (Boolean)Setting.getValue();
            Boolean.booleanValue();
         }

         if (var4 != null) {
            if (var10002 == 0) {
               return;
            }

            var10002 = Globals.mc;
            class_1041 var15 = class_310.method_22683();
            boolean var10006 = true;
            int var9 = 342;
            class_3675.method_15987(var15, var9);
         }

         if (var4 != null) {
            if (var10002 != 0) {
               return;
            }

            var10002 = Globals.mc;
            class_1041 var16 = class_310.method_22683();
            boolean var19 = true;
            int var10 = 346;
            class_3675.method_15987(var16, var10);
         }

         class_2596 var11;
         if (var10002 == 0 && (var4 == null || (var11 = EventPacket.getPacket()) instanceof class_2851)) {
            class_10185 var12 = class_2851.comp_3139();
            new InputBuilder(var12);
            int var20 = 3 ^ 3;
            boolean var10008 = true;
            InputBuilder.shift((var20 != 0));
            IMixinServerboundPlayerInputPacket.setInput(InputBuilder.build());
         }
      }
   }

   public void Φ(class_4587 var1) {
      Setting[] var4 = Ű.Ã();
      Module_7C0FA7 var5 = this;
      if (var4 != null) {
         if (!var5.ѿ) {
            return;
         }

         Setting.getValue();
      }

      float var6 = Float.floatValue();
      class_4587.method_22905(var6, var6, var6);
   }

   @Subscribe
   private void C_057F(EventMove$Mount var1) {
      Object var10003;
      label65: {
         Module_7C0FA7 var5 = this;
         Ű.Ã();
         var16 = EventMove$Mount.getEntity();
         EventMove$Mount var4 = var1;
         PlayerInput var6 = PlayerUtils.getInput();
         Boolean var10002 = (Boolean)Setting.getValue();
         var10003 = Boolean.booleanValue();
         if (var4 != null) {
            if (var10003 != 0) {
               class_1297.method_36456(class_746.method_36454());
            }

            var10003 = var1;
            EventMove.setMotion(class_243.field_1353);
            if (var4 == null) {
               break label65;
            }
         }

         if (var10003 <= 0) {
            double var7;
            label70: {
               var7 = 0.0;
               Object var10004 = PlayerInput.jumping();
               if (var4 != null) {
                  if (var10004 != 0) {
                     Float var18 = (Float)Setting.getValue();
                     var7 = Float.floatValue();
                     break label70;
                  }

                  var10004 = var6;
                  PlayerInput.sneaking();
               }

               label68: {
                  if (var4 != null) {
                     if (var10004 == 0) {
                        break label70;
                     }

                     var10004 = var5.Ē;
                     Boolean var10005 = (Boolean)Setting.getValue();
                     if (var4 == null) {
                        break label68;
                     }

                     Boolean.booleanValue();
                  }

                  if (var10004 == 0) {
                     break label70;
                  }

                  Setting.getValue();
               }

               var7 = -Float.floatValue();
            }

            Float var19 = (Float)Setting.getValue();
            double[] var17 = PlayerUtils.getDirectionalSpeed(Float.floatValue());
            int var10008 = 3 ^ 3;
            boolean var10010 = true;
            double var10007 = var17[var10008];
            int var10012 = 3 & 5;
            EventMove.setMotion(var10007, var7, var17[3 & 5]);
            return;
         }

         var10003 = var5;
      }

      int var21 = 4 ^ 5;
      int var13 = ((Module_7C0FA7)var10003).ж - (4 ^ 5);
      ((Module_7C0FA7)var10003).ж = var13;
      int var20 = 5 >> 3;
      boolean var22 = true;
      class_1268 var14 = class_1268.field_5810;
      int var15 = var20;
      class_634.method_52787(class_2824.method_34207(var16, (var15 != 0), var14));
   }

   public Module_7C0FA7() {
      super(InputBuilder.$("k[H@oXP"), StringCapture.$("\t#6o8&;'o- .;<"), ModuleCategory.MOVEMENT);
      (new NumberSetting<Float>(StringCapture.$("\u0019*=;&,.#"), 1.0F, 0.0F, 10.0F)).Rusherhack$118 = NumberSetting.incremental(0.1);
      String var10012 = InputBuilder.$("r@LpU^");
      int var10015 = 2 ^ 3;
      this.JsonSerializableImpl = new BooleanSetting(var10012, true ^ true);
      String var10011 = StringCapture.$("\u000b:,$");
      int var34 = 2 & 5;
      boolean var10014 = true;
      this.Ē = new BooleanSetting(var10011, Boolean.valueOf((var34 != 0)));
      String var10010 = InputBuilder.$("gwy");
      int var25 = 3 ^ 3;
      int var10013 = 1;
      this.RusherhackImpl12 = new BooleanSetting(var10010, Boolean.valueOf((var25 != 0)));
      String var10009 = StringCapture.$("\u001b&,$<\u001b \u001f.:<*");
      boolean var35 = true;
      Integer var17 = 10;
      int var26 = 5 >> 3;
      var10013 = true;
      Integer var27 = var26;
      var10014 = true;
      this.C_04CC = new NumberSetting<>(var10009, var17, var27, 20);
      String var10008 = InputBuilder.$("j[GGLW\\@@BLxHSkUJ_Z");
      int var13 = 5 >> 3;
      boolean var28 = true;
      Integer var14 = var13;
      int var18 = 3 & 4;
      boolean var36 = true;
      Integer var19 = var18;
      var10013 = true;
      this.C_01D2 = new NumberSetting<>(var10008, var14, var19, 5);
      String var10007 = StringCapture.$("\u000e!;&\u0004&,$");
      int var20 = 3 & 5;
      this.Ι = new BooleanSetting(var10007, true & true);
      this.Rusherhack$116 = new EnumSetting<>(InputBuilder.$("yFPL"), C_0450.GLIDE);
      new NumberSetting<>(StringCapture.$("\b#&+*"), 0.1F, 0.0F, 5.0F);
      NumberSetting.setVisibility(() -> {
         C_0450 var10001 = (C_0450)Setting.getValue();
         return C_0450.equals(C_0450.GLIDE);
      }).ShortListHudElementImpl6 = NumberSetting.incremental(0.1);
      new NumberSetting<>(InputBuilder.$("{ORZQ]"), 0.05F, 0.0F, 1.0F);
      NumberSetting.setVisibility(() -> {
         Setting[] var3 = Ű.Ã();
         C_0450 var10001 = (C_0450)Setting.getValue();
         if (!C_0450.equals(C_0450.GLIDE)) {
            int var4 = 5 >> 2;
            return (5 >> 2 != 0);
         } else {
            boolean var10004 = true;
            return false;
         }
      }).Ǣ = NumberSetting.incremental(0.01);
      var10008 = StringCapture.$("\t=*>:*!,6");
      boolean var29 = true;
      Integer var15 = 5;
      int var21 = 2 & 5;
      boolean var37 = true;
      Integer var22 = var21;
      var10013 = true;
      (new NumberSetting<Integer>(var10008, var15, var22, 20)).TextHudElementImpl16 = NumberSetting.setVisibility(() -> {
         Setting[] var3 = Ű.Ã();
         C_0450 var10001 = (C_0450)Setting.getValue();
         if (!C_0450.equals(C_0450.GLIDE)) {
            int var4 = 5 >> 2;
            return (5 >> 2 != 0);
         } else {
            boolean var10004 = true;
            return false;
         }
      });
      Object var23 = 3 & 4;
      Object var52 = 3 >> 2;
      String var10023 = InputBuilder.$("hGJQGP@ZN");
      int var10026 = 5 >> 2;
      this.Ҳ = new BooleanSetting(var10023, Boolean.valueOf((5 >> 2 != 0)));
      var10023 = StringCapture.$("\t=*>:*!,6");
      boolean var74 = true;
      Integer var10024 = 10;
      int var10025 = 3 ^ 3;
      boolean var10027 = true;
      Integer var72 = var10025;
      boolean var10028 = true;
      this.Module_BA5656 = new NumberSetting<>(var10023, var10024, var72, 20);
      String var10022 = InputBuilder.$("`FSNXL{Gp@GJ[GZLW]");
      int var71 = 3 & 4;
      boolean var73 = true;
      this.ǧ = new BooleanSetting(var10022, Boolean.valueOf((var71 != 0)));
      (new NumberSetting<Float>(StringCapture.$("\r .;\u001c,.#*"), 1.0F, 0.0F, 3.0F)).ResizeableWindowImpl6 = NumberSetting.incremental(0.1);
      this.Ȉ = new Timer();
      this.Rusherhack$135 = new Timer();
      this.Ǭ = new Timer();
      int var10017 = 1;
      Module_7C0FA7 var8 = this;
      ((Module_7C0FA7)var52).C_03EC = (boolean)var8;
      long var9 = System.currentTimeMillis();
      this.CommandImpl12 = var9;
      this.Ŧ = new Timer();
      var10013 = true;
      Module_7C0FA7 var11 = this;
      ((Module_7C0FA7)var23).ѿ = (boolean)var11;
      helpCommand = this;
      boolean var30 = true;
      Setting[] var16 = new Setting[2];
      boolean var31 = true;
      int var32 = 2 & 5;
      var10013 = true;
      var16[var32] = this.C_04CC;
      var10013 = 3 & 5;
      var16[3 & 5] = this.C_01D2;
      Setting.addSubSettings(var16);
      int var38 = 4 ^ 5;
      Setting[] var24 = new Setting[4 ^ 5];
      boolean var39 = true;
      int var40 = 3 >> 2;
      boolean var53 = true;
      var24[var40] = this.Module_BA5656;
      Setting.addSubSettings(var24);
      int var47 = 1;
      Setting[] var33 = new Setting[5];
      var47 = true;
      var47 = 3 ^ 3;
      int var54 = 1;
      var33[var47] = this.Rusherhack$116;
      var54 = 3 >> 1;
      var33[3 >> 1] = this.ShortListHudElementImpl6;
      int var56 = 1;
      var33[2] = this.Ǣ;
      var56 = true;
      var33[3] = this.TextHudElementImpl16;
      var56 = true;
      var33[4] = this.Ҳ;
      Setting.addSubSettings(var33);
      Ű.Ã();
      var56 = true;
      Setting[] var50 = new Setting[8];
      var56 = true;
      var56 = 2 & 5;
      var10017 = true;
      var50[var56] = this.CommandImpl16;
      var10017 = 2 ^ 3;
      var50[2 ^ 3] = this.Rusherhack$118;
      boolean var64 = true;
      var50[2] = this.JsonSerializableImpl;
      var64 = true;
      var50[3] = this.Ē;
      var64 = true;
      var50[4] = this.RusherhackImpl12;
      var64 = true;
      var50[5] = this.Ι;
      var64 = true;
      var50[6] = this.ǧ;
      var64 = true;
      var50[7] = this.ResizeableWindowImpl6;
      Module.registerSettings(var50);
   }

   @Subscribe(priority = -901)
   private void Ь(EventMove$Mount param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IllegalStateException: Invalid switch case set: [[const(0)], [const(1)], [const(2)], [null]] for selector of type Lorg/rusherhack/client/api/utils/objects/PlayerInput;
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
      // 000: invokestatic org/rusherhack/client/impl/Ű.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 003: astore 4
      // 005: aload 0
      // 006: astore 5
      // 008: aload 5
      // 00a: checkcast org/rusherhack/client/impl/Module_7C0FA7
      // 00d: getfield org/rusherhack/client/impl/Module_7C0FA7.Ι Lorg/rusherhack/core/setting/BooleanSetting;
      // 010: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 013: checkcast java/lang/Boolean
      // 016: invokestatic java/lang/Boolean.booleanValue ()Z
      // 019: ifne 024
      // 01c: return
      // 01d: checkcast net/minecraft/class_151
      // 020: invokestatic org/rusherhack/client/impl/Module_7C0FA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 023: athrow
      // 024: invokestatic org/rusherhack/client/api/utils/PlayerUtils.getInput ()Lorg/rusherhack/client/api/utils/objects/PlayerInput;
      // 027: astore 0
      // 028: aload 1
      // 029: invokestatic org/rusherhack/client/api/events/player/EventMove.getMotion ()Lnet/minecraft/class_243;
      // 02c: astore 6
      // 02e: aload 5
      // 030: aload 4
      // 032: ifnull 105
      // 035: checkcast org/rusherhack/client/impl/Module_7C0FA7
      // 038: getfield org/rusherhack/client/impl/Module_7C0FA7.Ҳ Lorg/rusherhack/core/setting/BooleanSetting;
      // 03b: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 03e: checkcast java/lang/Boolean
      // 041: invokestatic java/lang/Boolean.booleanValue ()Z
      // 044: ifeq 103
      // 047: goto 051
      // 04a: checkcast net/minecraft/class_151
      // 04d: invokestatic org/rusherhack/client/impl/Module_7C0FA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 050: athrow
      // 051: aload 0
      // 052: invokestatic org/rusherhack/client/api/utils/objects/PlayerInput.jumping ()Z
      // 055: aload 4
      // 057: ifnull 085
      // 05a: goto 064
      // 05d: checkcast net/minecraft/class_151
      // 060: invokestatic org/rusherhack/client/impl/Module_7C0FA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 063: athrow
      // 064: ifeq 103
      // 067: goto 071
      // 06a: checkcast net/minecraft/class_151
      // 06d: invokestatic org/rusherhack/client/impl/Module_7C0FA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 070: athrow
      // 071: aload 6
      // 073: checkcast net/minecraft/class_243
      // 076: getfield net/minecraft/class_243.field_1351 D
      // 079: dconst_0
      // 07a: dcmpl
      // 07b: goto 085
      // 07e: checkcast net/minecraft/class_151
      // 081: invokestatic org/rusherhack/client/impl/Module_7C0FA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 084: athrow
      // 085: aload 4
      // 087: ifnull 0bd
      // 08a: iflt 103
      // 08d: goto 097
      // 090: checkcast net/minecraft/class_151
      // 093: invokestatic org/rusherhack/client/impl/Module_7C0FA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 096: athrow
      // 097: aload 5
      // 099: dup
      // 09a: checkcast org/rusherhack/client/impl/Module_7C0FA7
      // 09d: getfield org/rusherhack/client/impl/Module_7C0FA7.Rusherhack$135 Lorg/rusherhack/core/utils/Timer;
      // 0a0: swap
      // 0a1: checkcast org/rusherhack/client/impl/Module_7C0FA7
      // 0a4: getfield org/rusherhack/client/impl/Module_7C0FA7.Module_BA5656 Lorg/rusherhack/core/setting/NumberSetting;
      // 0a7: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0aa: checkcast java/lang/Integer
      // 0ad: invokestatic java/lang/Integer.intValue ()I
      // 0b0: invokestatic org/rusherhack/core/utils/Timer.ticksPassed (I)Z
      // 0b3: goto 0bd
      // 0b6: checkcast net/minecraft/class_151
      // 0b9: invokestatic org/rusherhack/client/impl/Module_7C0FA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0bc: athrow
      // 0bd: aload 4
      // 0bf: ifnull 0e3
      // 0c2: ifeq 10e
      // 0c5: goto 0cf
      // 0c8: checkcast net/minecraft/class_151
      // 0cb: invokestatic org/rusherhack/client/impl/Module_7C0FA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ce: athrow
      // 0cf: aload 6
      // 0d1: checkcast net/minecraft/class_243
      // 0d4: getfield net/minecraft/class_243.field_1351 D
      // 0d7: dconst_0
      // 0d8: dcmpl
      // 0d9: goto 0e3
      // 0dc: checkcast net/minecraft/class_151
      // 0df: invokestatic org/rusherhack/client/impl/Module_7C0FA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e2: athrow
      // 0e3: ifle 10e
      // 0e6: aload 0
      // 0e7: aload 5
      // 0e9: aload 1
      // 0ea: ldc2_w -0.05
      // 0ed: invokestatic org/rusherhack/client/api/events/player/EventMove.setY (D)V
      // 0f0: checkcast org/rusherhack/client/impl/Module_7C0FA7
      // 0f3: getfield org/rusherhack/client/impl/Module_7C0FA7.Rusherhack$135 Lorg/rusherhack/core/utils/Timer;
      // 0f6: invokestatic org/rusherhack/core/utils/Timer.reset ()V
      // 0f9: goto 10f
      // 0fc: checkcast net/minecraft/class_151
      // 0ff: invokestatic org/rusherhack/client/impl/Module_7C0FA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 102: athrow
      // 103: aload 5
      // 105: checkcast org/rusherhack/client/impl/Module_7C0FA7
      // 108: getfield org/rusherhack/client/impl/Module_7C0FA7.Rusherhack$135 Lorg/rusherhack/core/utils/Timer;
      // 10b: invokestatic org/rusherhack/core/utils/Timer.reset ()V
      // 10e: aload 0
      // 10f: invokestatic org/rusherhack/client/api/utils/objects/PlayerInput.jumping ()Z
      // 112: aload 4
      // 114: ifnull 132
      // 117: ifne 144
      // 11a: goto 124
      // 11d: checkcast net/minecraft/class_151
      // 120: invokestatic org/rusherhack/client/impl/Module_7C0FA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 123: athrow
      // 124: aload 0
      // 125: invokestatic org/rusherhack/client/api/utils/objects/PlayerInput.sneaking ()Z
      // 128: goto 132
      // 12b: checkcast net/minecraft/class_151
      // 12e: invokestatic org/rusherhack/client/impl/Module_7C0FA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 131: athrow
      // 132: aload 4
      // 134: ifnull 156
      // 137: ifeq 145
      // 13a: goto 144
      // 13d: checkcast net/minecraft/class_151
      // 140: invokestatic org/rusherhack/client/impl/Module_7C0FA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 143: athrow
      // 144: return
      // 145: aload 5
      // 147: checkcast org/rusherhack/client/impl/Module_7C0FA7
      // 14a: getfield org/rusherhack/client/impl/Module_7C0FA7.Rusherhack$116 Lorg/rusherhack/core/setting/EnumSetting;
      // 14d: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 150: checkcast org/rusherhack/client/impl/C_0450
      // 153: invokestatic org/rusherhack/client/impl/C_0450.ordinal ()I
      // 156: tableswitch 349 0 2 26 61 155
      // 170: aload 1
      // 171: bipush 0
      // 172: ifne 1ee
      // 175: aload 5
      // 177: checkcast org/rusherhack/client/impl/Module_7C0FA7
      // 17a: getfield org/rusherhack/client/impl/Module_7C0FA7.ShortListHudElementImpl6 Lorg/rusherhack/core/setting/NumberSetting;
      // 17d: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 180: checkcast java/lang/Float
      // 183: invokestatic java/lang/Float.floatValue ()F
      // 186: fneg
      // 187: f2d
      // 188: invokestatic org/rusherhack/client/api/events/player/EventMove.setY (D)V
      // 18b: return
      // 18c: checkcast net/minecraft/class_151
      // 18f: invokestatic org/rusherhack/client/impl/Module_7C0FA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 192: athrow
      // 193: aload 5
      // 195: aload 4
      // 197: ifnull 1e4
      // 19a: dup
      // 19b: checkcast org/rusherhack/client/impl/Module_7C0FA7
      // 19e: getfield org/rusherhack/client/impl/Module_7C0FA7.Ȉ Lorg/rusherhack/core/utils/Timer;
      // 1a1: swap
      // 1a2: checkcast org/rusherhack/client/impl/Module_7C0FA7
      // 1a5: getfield org/rusherhack/client/impl/Module_7C0FA7.TextHudElementImpl16 Lorg/rusherhack/core/setting/NumberSetting;
      // 1a8: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1ab: checkcast java/lang/Integer
      // 1ae: invokestatic java/lang/Integer.intValue ()I
      // 1b1: invokestatic org/rusherhack/core/utils/Timer.ticksPassed (I)Z
      // 1b4: ifeq 2b3
      // 1b7: goto 1c1
      // 1ba: checkcast net/minecraft/class_151
      // 1bd: invokestatic org/rusherhack/client/impl/Module_7C0FA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1c0: athrow
      // 1c1: aload 1
      // 1c2: aload 5
      // 1c4: checkcast org/rusherhack/client/impl/Module_7C0FA7
      // 1c7: getfield org/rusherhack/client/impl/Module_7C0FA7.Ǣ Lorg/rusherhack/core/setting/NumberSetting;
      // 1ca: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1cd: checkcast java/lang/Float
      // 1d0: invokestatic java/lang/Float.floatValue ()F
      // 1d3: fneg
      // 1d4: f2d
      // 1d5: invokestatic org/rusherhack/client/api/events/player/EventMove.setY (D)V
      // 1d8: aload 5
      // 1da: goto 1e4
      // 1dd: checkcast net/minecraft/class_151
      // 1e0: invokestatic org/rusherhack/client/impl/Module_7C0FA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1e3: athrow
      // 1e4: checkcast org/rusherhack/client/impl/Module_7C0FA7
      // 1e7: getfield org/rusherhack/client/impl/Module_7C0FA7.Ȉ Lorg/rusherhack/core/utils/Timer;
      // 1ea: invokestatic org/rusherhack/core/utils/Timer.reset ()V
      // 1ed: return
      // 1ee: goto 171
      // 1f1: aload 5
      // 1f3: dup
      // 1f4: aload 4
      // 1f6: ifnull 22c
      // 1f9: checkcast org/rusherhack/client/impl/Module_7C0FA7
      // 1fc: getfield org/rusherhack/client/impl/Module_7C0FA7.Ȉ Lorg/rusherhack/core/utils/Timer;
      // 1ff: swap
      // 200: checkcast org/rusherhack/client/impl/Module_7C0FA7
      // 203: getfield org/rusherhack/client/impl/Module_7C0FA7.TextHudElementImpl16 Lorg/rusherhack/core/setting/NumberSetting;
      // 206: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 209: checkcast java/lang/Integer
      // 20c: invokestatic java/lang/Integer.intValue ()I
      // 20f: invokestatic org/rusherhack/core/utils/Timer.ticksPassed (I)Z
      // 212: ifeq 2b3
      // 215: goto 21f
      // 218: checkcast net/minecraft/class_151
      // 21b: invokestatic org/rusherhack/client/impl/Module_7C0FA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 21e: athrow
      // 21f: aload 5
      // 221: dup
      // 222: goto 22c
      // 225: checkcast net/minecraft/class_151
      // 228: invokestatic org/rusherhack/client/impl/Module_7C0FA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 22b: athrow
      // 22c: checkcast org/rusherhack/client/impl/Module_7C0FA7
      // 22f: getfield org/rusherhack/client/impl/Module_7C0FA7.C_03EC Z
      // 232: aload 4
      // 234: ifnull 255
      // 237: ifne 254
      // 23a: goto 244
      // 23d: checkcast net/minecraft/class_151
      // 240: invokestatic org/rusherhack/client/impl/Module_7C0FA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 243: athrow
      // 244: bipush 5
      // 245: bipush 2
      // 246: ishr
      // 247: dup
      // 248: dup
      // 249: pop2
      // 24a: goto 258
      // 24d: checkcast net/minecraft/class_151
      // 250: invokestatic org/rusherhack/client/impl/Module_7C0FA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 253: athrow
      // 254: bipush 0
      // 255: bipush 1
      // 256: dup
      // 257: pop2
      // 258: istore 11
      // 25a: checkcast org/rusherhack/client/impl/Module_7C0FA7
      // 25d: iload 11
      // 25f: putfield org/rusherhack/client/impl/Module_7C0FA7.C_03EC Z
      // 262: aload 1
      // 263: aload 5
      // 265: checkcast org/rusherhack/client/impl/Module_7C0FA7
      // 268: getfield org/rusherhack/client/impl/Module_7C0FA7.Ǣ Lorg/rusherhack/core/setting/NumberSetting;
      // 26b: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 26e: checkcast java/lang/Float
      // 271: invokestatic java/lang/Float.floatValue ()F
      // 274: aload 5
      // 276: checkcast org/rusherhack/client/impl/Module_7C0FA7
      // 279: getfield org/rusherhack/client/impl/Module_7C0FA7.C_03EC Z
      // 27c: aload 4
      // 27e: ifnull 29f
      // 281: ifeq 29e
      // 284: goto 28e
      // 287: checkcast net/minecraft/class_151
      // 28a: invokestatic org/rusherhack/client/impl/Module_7C0FA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 28d: athrow
      // 28e: bipush 3
      // 28f: bipush 5
      // 290: iand
      // 291: dup
      // 292: dup
      // 293: pop2
      // 294: goto 2a2
      // 297: checkcast net/minecraft/class_151
      // 29a: invokestatic org/rusherhack/client/impl/Module_7C0FA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 29d: athrow
      // 29e: bipush -1
      // 29f: bipush 1
      // 2a0: dup
      // 2a1: pop2
      // 2a2: i2f
      // 2a3: fmul
      // 2a4: f2d
      // 2a5: invokestatic org/rusherhack/client/api/events/player/EventMove.setY (D)V
      // 2a8: aload 5
      // 2aa: checkcast org/rusherhack/client/impl/Module_7C0FA7
      // 2ad: getfield org/rusherhack/client/impl/Module_7C0FA7.Ȉ Lorg/rusherhack/core/utils/Timer;
      // 2b0: invokestatic org/rusherhack/core/utils/Timer.reset ()V
      // 2b3: return
   }

   @Subscribe(stage = Stage.ALL)
   private void Module_CC334E(EventRenderEntity var1) {
      Setting[] var4 = Ű.Ã();
      EventRenderEntity var11 = var1;
      Module_7C0FA7 var12 = this;
      EventRenderEntity.getEntity();
      EventRenderEntity var10003 = class_1297.equals(class_746.method_49694());
      if (var4 != null) {
         if (var10003 == false) {
            return;
         }

         var10003 = var11;
         EventRenderEntity.getStage();
         Stage.equals(Stage.PRE);
      }

      if (var4 != null) {
         if (var10003 != false) {
            int var9 = 4 ^ 5;
            var12.ѿ = (var9 != 0);
            return;
         }

         var10003 = var11;
         EventRenderEntity.getStage();
         Stage.equals(Stage.POST);
      }

      if (var10003 != false) {
         int var10004 = 3 ^ 3;
         boolean var10006 = true;
         int var10 = var10004;
         var12.ѿ = (var10 != 0);
      }
   }

   @Subscribe
   private void Р(EventQuit var1) {
      Setting[] var4 = Ű.Ã();
      if (var4 != null) {
         Boolean var10001 = (Boolean)Setting.getValue();
         if (!Boolean.booleanValue()) {
            return;
         }
      }

      ToggleableModule.toggle();
   }

   @Override
   public void onEnable() {
      int var10001 = 3 >> 2;
      boolean var10003 = true;
      int var7 = var10001;
      this.Ѷ = var7;
   }

   @Subscribe
   private void C_0430(EventPacket$Receive var1) {
      Setting[] var4 = Ű.Ã();
      Module_7C0FA7 var5 = this;
      class_1297 var18;
      class_1297 var10001 = var18 = class_746.method_49694();
      if (var4 != null) {
         if (var10001 == null) {
            return;
         }

         Setting.getValue();
      }

      if (Boolean.booleanValue()) {
         class_2596 var7;
         Object var10003 = (var7 = EventPacket.getPacket()) instanceof class_2708;
         if (var4 != null) {
            if (var10003 != 0) {
               class_2708 var6;
               label150: {
                  var6 = (class_2708)var7;
                  class_638 var21 = class_746.method_5805();
                  if (var4 != null) {
                     if (var21 == false) {
                        return;
                     }

                     var21 = Globals.mc.field_1687;
                     class_638.method_8477(class_746.method_24515());
                  }

                  if (var4 != null) {
                     if (var21 == false) {
                        return;
                     }

                     var21 = Globals.mc.field_1755 instanceof class_3928;
                  }

                  if (var4 != null) {
                     if (var21 != false) {
                        return;
                     }

                     if (var4 == null) {
                        break label150;
                     }

                     var21 = var5.Render$4;
                  }

                  if (!(var21 <= 0)) {
                     int var22 = 4 ^ 5;
                     EventCancellable.setCancelled(true ^ true);
                     return;
                  }
               }

               int var12 = class_2708.comp_3133();
               ((Module_7C0FA7)var6).Render$4 = var12;
               return;
            }

            var10003 = var1;
            boolean var10004 = EventPacket.getPacket() instanceof class_2692;
         }

         if (var4 != null) {
            if (var10003 == 0) {
               return;
            }

            var10003 = var5.C_01D2;
            Integer var19 = (Integer)Setting.getValue();
            Integer.intValue();
         }

         label142: {
            if (var4 != null) {
               if (var10003 == 0) {
                  break label142;
               }

               int var10007 = 3 >> 1;
               int var13 = var5.Ѷ + (3 >> 1);
               var5.Ѷ = var13;
               long var23;
               var10003 = (var23 = System.currentTimeMillis() - var5.CommandImpl12 - j) == 0L ? 0 : (var23 < 0L ? -1 : 1);
            }

            IFeature var20 = var5;
            if (var4 != null) {
               if (var10003 > 0) {
                  long var14 = System.currentTimeMillis();
                  var5.CommandImpl12 = var14;
                  if (var4 != null) {
                     break label142;
                  }
               }

               var20 = var5.C_01D2;
               Setting.getValue();
            }

            if ((Integer)var20 > Integer.intValue()) {
               Integer var10006 = (Integer)Setting.getValue();
               int var16 = Integer.intValue();
               ((Module_7C0FA7)var10006).ж = var16;
               return;
            }
         }

         if (var4 != null) {
            if (!Timer.passed(650.0)) {
               int var10008 = 3 & 5;
               EventCancellable.setCancelled(true & true);
               return;
            }

            new class_2833();
            class_1297.method_73189();
            this(var18, class_1297.method_36455(), (float)var18, class_1297.method_24828());
            class_634.method_52787((class_2596<?>)var18);
            Integer var10012 = (Integer)Setting.getValue();
            int var17 = Integer.intValue();
            ((Module_7C0FA7)var10012).ж = var17;
         }

         Timer.reset();
      }
   }

   static {
      long var16 = a ^ 75763080359070L;
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var16 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = -1243705491808864289L;
      int var4 = (int)var0.doFinal(new byte[]{(byte)(var2 >>> 56), (byte)(var2 >>> 48), (byte)(var2 >>> 40), (byte)(var2 >>> 32), (byte)(var2 >>> 24), (byte)(var2 >>> 16), (byte)(var2 >>> 8), (byte)var2});
      long var18 = (((Object[])var4)[0] & 255L) << 56 | (((Object[])var4)[1] & 255L) << 48 | (((Object[])var4)[2] & 255L) << 40 | (((Object[])var4)[3] & 255L) << 32 | (((Object[])var4)[4] & 255L) << 24 | (((Object[])var4)[5] & 255L) << 16 | (((Object[])var4)[6] & 255L) << 8 | ((Object[])var4)[7] & 255L;
      int var10001 = -1;
      j = var18;
   }

   private static class_151 a(class_151 var0) {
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
