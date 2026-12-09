package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import net.minecraft.class_1309;
import net.minecraft.class_151;
import net.minecraft.class_2244;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2490;
import net.minecraft.class_2596;
import net.minecraft.class_2828;
import net.minecraft.class_634;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_2828.class_2829;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.entity.IMixinLocalPlayer;
import org.rusherhack.client.api.events.client.EventQuit;
import org.rusherhack.client.api.events.client.EventTimerSpeed;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.events.player.EventMove;
import org.rusherhack.client.api.events.player.EventMove$FallOnBlock;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.api.utils.PlayerUtils;
import org.rusherhack.client.api.utils.objects.PlayerInput;
import org.rusherhack.client.api.utils.objects.PlayerMessage;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;

public final class Module_C74C76 extends ToggleableModule {
   private final BooleanSetting Ɩ;
   private final NumberSetting<Float> C_00DC;
   private boolean Rusherhack$25;
   private boolean ԙ;
   private final ConcurrentLinkedQueue<class_2596<?>> Rusherhack$92;
   private final BooleanSetting ÿ;
   private final BooleanSetting Ъ;
   private final double[] Ε;
   private final NumberSetting<Integer> Պ;
   private final BooleanSetting Ѕ;
   private int ɖ;
   private final double[] ResizeableHudElementImpl2;
   private final NumberSetting<Float> Ȁ;
   private final double[] Ӧ;
   private final NumberSetting<Float> ColorSetting$8;
   private double Ԝ;
   private final double[] C_025F;
   private final EnumSetting<C_0175> Rusherhack$101;
   private final BooleanSetting Ш;
   private float k;
   private static final Map e = new HashMap(13);

   public Module_C74C76() {
      super(PlayerMessage.$(";5\r1"), ItemUtils.$("g\u0007_\u0011]\u001eORE\u0006S\u0002\u0016\u001dXRT\u001eY\u0011]\u0001"), ModuleCategory.MOVEMENT);
      String var10007 = PlayerMessage.$("\u0014\u00186\t3\f2");
      int var10010 = 5 >> 2;
      this.Ѕ = new BooleanSetting(var10007, Boolean.valueOf((5 >> 2 != 0)));
      (new NumberSetting<Float>(ItemUtils.$("~\u0017_\u0015^\u0006"), 2.0F, 1.0F, 2.5F)).Ȁ = NumberSetting.incremental(0.5);
      String var10006 = PlayerMessage.$(":(\f(\u0006&");
      int var10009 = 2 ^ 3;
      this.Ъ = new BooleanSetting(var10006, true ^ true);
      this.Rusherhack$101 = new EnumSetting<>(ItemUtils.$("{\u001dR\u0017"), C_0175.NCP);
      String var10004 = PlayerMessage.$("\u0015\u0001,\r3");
      int var10005 = 2 & 5;
      boolean var11 = true;
      (new BooleanSetting(var10004, Boolean.valueOf((var10005 != 0)))).Ш = BooleanSetting.setVisibility(() -> {
         if (Setting.getValue() == C_0175.NCP) {
            int var1 = 4 ^ 5;
            return true ^ true;
         } else {
            boolean var10003 = true;
            return false;
         }
      });
      var10004 = ItemUtils.$("f\u0013U\u0019S\u0006d\u0013B\u0017");
      boolean var12 = true;
      Integer var9 = 4;
      boolean var10008 = true;
      Integer var10 = 2;
      int var17 = 1;
      (new NumberSetting<Integer>(var10004, var9, var10, 10)).Պ = NumberSetting.setVisibility(() -> {
         if (Setting.getValue() == C_0175.NCP) {
            int var1 = 3 & 5;
            return true & true;
         } else {
            boolean var10003 = true;
            return false;
         }
      });
      String var14 = PlayerMessage.$("\u0013\r7\r3\u001b$");
      var17 = 5 >> 3;
      int var10011 = 1;
      this.Ɩ = new BooleanSetting(var14, Boolean.valueOf((var17 != 0)));
      String var15 = ItemUtils.$("e\u0006D\u001bU\u0006");
      var17 = 5 >> 3;
      var10011 = true;
      this.ÿ = new BooleanSetting(var15, Boolean.valueOf((var17 != 0)));
      (new NumberSetting<Float>(PlayerMessage.$(" $\u0001&\u00005"), 2.0F, 0.5F, 10.0F)).C_00DC = NumberSetting.incremental(0.5);
      new NumberSetting<>(ItemUtils.$("!F\u0017S\u0016"), 10.0F, 0.1F, 10.0F);
      NumberSetting.incremental(0.1).ColorSetting$8 = NumberSetting.setVisibility(() -> {
         Setting[] var3 = Ű.Ã();
         Boolean var10001 = (Boolean)Setting.getValue();
         if (!Boolean.booleanValue()) {
            int var4 = 2 ^ 3;
            return true ^ true;
         } else {
            boolean var10004x = true;
            return false;
         }
      });
      int var10019 = 1;
      double[] var10017 = new double[3];
      var10019 = true;
      var10019 = 2 & 5;
      int var10021 = 1;
      var10017[var10019] = 0.42;
      var10021 = 3 & 5;
      var10017[3 & 5] = 0.75;
      boolean var77 = true;
      var10017[2] = 1.0;
      this.C_025F = var10017;
      boolean var57 = true;
      double[] var10015 = new double[6];
      boolean var58 = true;
      int var59 = 3 ^ 3;
      int var70 = 1;
      var10015[var59] = 0.42;
      var70 = 3 & 5;
      var10015[3 & 5] = 0.75;
      boolean var72 = true;
      var10015[2] = 1.0;
      var72 = true;
      var10015[3] = 1.16;
      var72 = true;
      var10015[4] = 1.23;
      var72 = true;
      var10015[5] = 1.2;
      this.Ε = var10015;
      boolean var44 = true;
      double[] var10013 = new double[8];
      boolean var45 = true;
      int var46 = 5 >> 3;
      boolean var60 = true;
      var10013[var46] = 0.42;
      int var61 = 5 >> 2;
      var10013[5 >> 2] = 0.78;
      boolean var62 = true;
      var10013[2] = 0.63;
      boolean var63 = true;
      var10013[3] = 0.51;
      boolean var64 = true;
      var10013[4] = 0.9;
      boolean var65 = true;
      var10013[5] = 1.21;
      boolean var66 = true;
      var10013[6] = 1.45;
      boolean var67 = true;
      var10013[7] = 1.43;
      this.Ӧ = var10013;
      boolean var39 = true;
      double[] var28 = new double[10];
      boolean var40 = true;
      int var41 = 2 & 5;
      boolean var47 = true;
      var28[var41] = 0.42;
      int var48 = 5 >> 2;
      var28[5 >> 2] = 0.821;
      boolean var49 = true;
      var28[2] = 0.699;
      boolean var50 = true;
      var28[3] = 0.599;
      boolean var51 = true;
      var28[4] = 1.022;
      boolean var52 = true;
      var28[5] = 1.372;
      boolean var53 = true;
      var28[6] = 1.652;
      boolean var54 = true;
      var28[7] = 1.869;
      boolean var55 = true;
      var28[8] = 2.019;
      boolean var56 = true;
      var28[9] = 1.907;
      this.ResizeableHudElementImpl2 = var28;
      this.Rusherhack$92 = new ConcurrentLinkedQueue<>();
      float var7 = 1.0F;
      this.k = var7;
      int var20 = 1;
      Setting[] var13 = new Setting[5];
      var20 = true;
      var20 = 2 & 5;
      var10011 = true;
      var13[var20] = this.Ȁ;
      var10011 = 4 ^ 5;
      var13[4 ^ 5] = this.Ъ;
      int var31 = 1;
      var13[2] = this.Rusherhack$101;
      var31 = true;
      var13[3] = this.Ш;
      var31 = true;
      var13[4] = this.Պ;
      Setting.addSubSettings(var13);
      int var24 = 1;
      Setting[] var16 = new Setting[3];
      var24 = true;
      var24 = 3 >> 2;
      int var10012 = 1;
      var16[var24] = this.ÿ;
      var10012 = 2 ^ 3;
      var16[2 ^ 3] = this.C_00DC;
      boolean var38 = true;
      var16[2] = this.ColorSetting$8;
      Setting.addSubSettings(var16);
      var31 = true;
      Setting[] var23 = new Setting[2];
      var31 = true;
      var31 = 2 & 5;
      boolean var42 = true;
      var23[var31] = this.Ѕ;
      int var43 = 5 >> 2;
      var23[5 >> 2] = this.Ɩ;
      Module.registerSettings(var23);
   }

   private void Ƶ(double[] var1, double var2) {
      Setting[] var6 = Ű.Ã();
      Module_C74C76 var7 = this;
      class_2829 var10000 = 3 ^ 3;
      boolean var10002 = true;
      class_2829 var16 = var10000;

      Object var18;
      while (true) {
         if (var10000 < var1.length) {
            double var8 = var1[var16] * Math.min(var2, 1.0);
            var10000 = new class_2829();
            class_746.method_23317();
            class_746 var10004 = Globals.mc.field_1724;
            this((double)Globals.mc.field_1724, class_746.method_23321(), (double)Globals.mc.field_1724, class_746.method_24828(), Globals.mc.field_1724.field_5976);
            class_746 var17 = var10004;
            var18 = var16;
            if (var6 != null) {
               label37: {
                  label36: {
                     if (var6 != null) {
                        if ((Integer)Setting.getValue() <= Integer.intValue()) {
                           break label36;
                        }

                        ConcurrentLinkedQueue.add(var17);
                     }

                     if (var6 != null) {
                        break label37;
                     }
                  }

                  class_634.method_52787((class_2596<?>)var17);
               }

               var18 = ++var16;
               continue;
            }
         } else {
            if (var6 == null) {
               break;
            }

            Boolean var10001 = (Boolean)Setting.getValue();
            Boolean.booleanValue();
         }

         if (var18 == 0) {
            return;
         }

         float var14 = 1.0F / var1.length;
         var7.k = var14;
         var18 = var7;
         break;
      }

      int var15 = 4 ^ 5;
      ((Module_C74C76)var18).ɖ = var15;
   }

   @Override
   public void onDisable() {
      float var7 = 1.0F;
      this.k = var7;
      int var10001 = 3 >> 2;
      boolean var10003 = true;
      IRusherhack2.reloadCommand((var10001 != 0));
   }

   @Override
   public String getMetadata() {
      return EnumSetting.getDisplayValue();
   }

   @Subscribe
   private void ResizeableHudElementImpl4(EventTimerSpeed var1) {
      Setting[] var4 = Ű.Ã();
      EventTimerSpeed var5 = var1;
      Module_C74C76 var6 = this;
      float var9;
      int var7 = (var9 = var6.k - 1.0F) == 0.0F ? 0 : (var9 < 0.0F ? -1 : 1);
      if (var4 != null) {
         if (!var7) {
            return;
         }

         var7 = 3 & 5;
      }

      EventTimerSpeed.setSpeed(var6.k);
      boolean var10004 = true;
      EventTimerSpeed.setOverrideTimer((boolean)var5);
   }

   @Subscribe
   private void Ђ(org.rusherhack.client.impl.events.game.C_0448 var1) {
      ConcurrentLinkedQueue.clear();
   }

   @Subscribe
   private void C(org.rusherhack.client.impl.events.game.Game$2 var1) {
      Setting[] var4 = Ű.Ã();
      Module_C74C76 var5 = this;
      class_1309 var6;
      if ((var6 = org.rusherhack.client.impl.events.game.EventImpl5.Rusherhack$9()) != null && (var4 == null || Globals.mc.field_1724 != null)) {
         label57: {
            BooleanSetting var10002 = class_1309.equals(Globals.mc.field_1724);
            if (var4 != null) {
               if (var10002 != false) {
                  break label57;
               }

               var10002 = var5.Ъ;
               Boolean var10003 = (Boolean)Setting.getValue();
               Boolean.booleanValue();
            }

            if (var10002 == false || (var4 == null || class_746.method_49694() != null) && !class_1309.equals(class_746.method_49694())) {
               return;
            }
         }

         Float var10006 = (Float)Setting.getValue();
         org.rusherhack.client.impl.events.game.Game$2.Rusherhack$155(Float.floatValue());
      }
   }

   @Override
   public void onEnable() {
      ConcurrentLinkedQueue.clear();
   }

   @Subscribe
   private void RusherhackImpl8(EventMove$FallOnBlock var1) {
      Setting[] var4 = Ű.Ã();
      EventMove$FallOnBlock var10 = var1;
      Module_C74C76 var11 = this;
      EventMove$FallOnBlock var12 = var11.Rusherhack$25;
      if (var4 != null) {
         if (!var11.Rusherhack$25) {
            return;
         }

         var12 = var10;
         double var15;
         int var10001 = (var15 = EventMove.getY() - 0.0) == 0.0 ? 0 : (var15 < 0.0 ? -1 : 1);
      }

      label52: {
         if (var4 != null) {
            if (var12 >= 0) {
               return;
            }

            int var13 = 3 ^ 3;
            boolean var10003 = true;
            int var9 = var13;
            var11.Rusherhack$25 = (var9 != 0);
            var12 = var10;
            if (var4 == null) {
               break label52;
            }

            boolean var14 = EventMove$FallOnBlock.getBlock() instanceof class_2490;
         }

         if (var12 == false && var4 != null && !(EventMove$FallOnBlock.getBlock() instanceof class_2244)) {
            return;
         }
      }

      EventMove.setY(0.0);
   }

   @Subscribe
   private void C_02C1(EventPacket$Send var1) {
      Setting[] var4 = Ű.Ã();
      Module_C74C76 var6 = this;
      class_2596 var7;
      class_2596 var10001 = var7 = EventPacket.getPacket();
      if (var4 != null) {
         if (!(var10001 instanceof class_2828)) {
            return;
         }

         var10001 = var7;
      }

      class_2828 var5 = (class_2828)var10001;
      ConcurrentLinkedQueue var10002 = ConcurrentLinkedQueue.isEmpty();
      if (var4 != null) {
         if (var10002 != false) {
            return;
         }

         var10002 = var6.Rusherhack$92;
         ConcurrentLinkedQueue.contains(var5);
      }

      if (var10002 == false) {
         int var10005 = 2 ^ 3;
         EventCancellable.setCancelled(true ^ true);
      }
   }

   @Subscribe(stage = Stage.ALL)
   private void C_0439(org.rusherhack.client.impl.events.game.EventImpl5 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IllegalStateException: Invalid switch case set: [[const(1)], [const(2)], [const(3), null]] for selector of type Lorg/rusherhack/core/setting/BooleanSetting;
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
      // 008: aload 1
      // 009: invokestatic org/rusherhack/client/impl/events/game/Rusherhack$114.Rusherhack$9 ()Lnet/minecraft/class_1309;
      // 00c: dup
      // 00d: astore 0
      // 00e: ifnull 036
      // 011: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 014: checkcast net/minecraft/class_310
      // 017: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 01a: aload 4
      // 01c: ifnull 038
      // 01f: goto 029
      // 022: checkcast net/minecraft/class_151
      // 025: invokestatic org/rusherhack/client/impl/Module_C74C76.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 028: athrow
      // 029: ifnonnull 037
      // 02c: goto 036
      // 02f: checkcast net/minecraft/class_151
      // 032: invokestatic org/rusherhack/client/impl/Module_C74C76.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 035: athrow
      // 036: return
      // 037: aload 0
      // 038: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 03b: checkcast net/minecraft/class_310
      // 03e: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 041: invokestatic net/minecraft/class_1309.equals (Ljava/lang/Object;)Z
      // 044: aload 4
      // 046: ifnull 0d4
      // 049: ifne 0c9
      // 04c: goto 056
      // 04f: checkcast net/minecraft/class_151
      // 052: invokestatic org/rusherhack/client/impl/Module_C74C76.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 055: athrow
      // 056: aload 5
      // 058: checkcast org/rusherhack/client/impl/Module_C74C76
      // 05b: getfield org/rusherhack/client/impl/Module_C74C76.Ъ Lorg/rusherhack/core/setting/BooleanSetting;
      // 05e: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 061: checkcast java/lang/Boolean
      // 064: invokestatic java/lang/Boolean.booleanValue ()Z
      // 067: ifeq 0c8
      // 06a: goto 074
      // 06d: checkcast net/minecraft/class_151
      // 070: invokestatic org/rusherhack/client/impl/Module_C74C76.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 073: athrow
      // 074: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 077: checkcast net/minecraft/class_310
      // 07a: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 07d: aload 4
      // 07f: ifnull 0a7
      // 082: goto 08c
      // 085: checkcast net/minecraft/class_151
      // 088: invokestatic org/rusherhack/client/impl/Module_C74C76.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 08b: athrow
      // 08c: invokestatic net/minecraft/class_746.method_49694 ()Lnet/minecraft/class_1297;
      // 08f: ifnull 0c9
      // 092: goto 09c
      // 095: checkcast net/minecraft/class_151
      // 098: invokestatic org/rusherhack/client/impl/Module_C74C76.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 09b: athrow
      // 09c: aload 0
      // 09d: goto 0a7
      // 0a0: checkcast net/minecraft/class_151
      // 0a3: invokestatic org/rusherhack/client/impl/Module_C74C76.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0a6: athrow
      // 0a7: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0aa: checkcast net/minecraft/class_310
      // 0ad: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0b0: invokestatic net/minecraft/class_746.method_49694 ()Lnet/minecraft/class_1297;
      // 0b3: invokestatic net/minecraft/class_1309.equals (Ljava/lang/Object;)Z
      // 0b6: aload 4
      // 0b8: ifnull 0d4
      // 0bb: ifne 0c9
      // 0be: goto 0c8
      // 0c1: checkcast net/minecraft/class_151
      // 0c4: invokestatic org/rusherhack/client/impl/Module_C74C76.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c7: athrow
      // 0c8: return
      // 0c9: getstatic org/rusherhack/client/impl/Ɠ.ր [I
      // 0cc: aload 1
      // 0cd: invokestatic org/rusherhack/core/event/type/Event.getStage ()Lorg/rusherhack/core/event/stage/Stage;
      // 0d0: invokestatic org/rusherhack/core/event/stage/Stage.ordinal ()I
      // 0d3: iaload
      // 0d4: tableswitch 437 1 3 28 155 437
      // 0f0: aload 5
      // 0f2: bipush 0
      // 0f3: ifne 286
      // 0f6: dup
      // 0f7: aload 0
      // 0f8: getstatic net/minecraft/class_5134.field_47761 Lnet/minecraft/class_6880;
      // 0fb: checkcast net/minecraft/class_6880
      // 0fe: invokestatic net/minecraft/class_1309.method_45325 (Lnet/minecraft/class_6880;)D
      // 101: dstore 12
      // 103: checkcast org/rusherhack/client/impl/Module_C74C76
      // 106: dload 12
      // 108: putfield org/rusherhack/client/impl/Module_C74C76.Ԝ D
      // 10b: checkcast org/rusherhack/client/impl/Module_C74C76
      // 10e: getfield org/rusherhack/client/impl/Module_C74C76.Ѕ Lorg/rusherhack/core/setting/BooleanSetting;
      // 111: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 114: checkcast java/lang/Boolean
      // 117: invokestatic java/lang/Boolean.booleanValue ()Z
      // 11a: aload 4
      // 11c: ifnull 14b
      // 11f: goto 129
      // 122: checkcast net/minecraft/class_151
      // 125: invokestatic org/rusherhack/client/impl/Module_C74C76.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 128: athrow
      // 129: ifeq 16e
      // 12c: goto 136
      // 12f: checkcast net/minecraft/class_151
      // 132: invokestatic org/rusherhack/client/impl/Module_C74C76.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 135: athrow
      // 136: aload 5
      // 138: checkcast org/rusherhack/client/impl/Module_C74C76
      // 13b: getfield org/rusherhack/client/impl/Module_C74C76.Rusherhack$92 Ljava/util/concurrent/ConcurrentLinkedQueue;
      // 13e: invokestatic java/util/concurrent/ConcurrentLinkedQueue.isEmpty ()Z
      // 141: goto 14b
      // 144: checkcast net/minecraft/class_151
      // 147: invokestatic org/rusherhack/client/impl/Module_C74C76.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 14a: athrow
      // 14b: aload 4
      // 14d: ifnull 16b
      // 150: ifeq 16e
      // 153: goto 15d
      // 156: checkcast net/minecraft/class_151
      // 159: invokestatic org/rusherhack/client/impl/Module_C74C76.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 15c: athrow
      // 15d: aload 0
      // 15e: invokestatic net/minecraft/class_1309.method_24828 ()Z
      // 161: goto 16b
      // 164: checkcast net/minecraft/class_151
      // 167: invokestatic org/rusherhack/client/impl/Module_C74C76.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 16a: athrow
      // 16b: ifne 289
      // 16e: return
      // 16f: aload 1
      // 170: invokestatic org/rusherhack/client/impl/events/game/Rusherhack$114.Rusherhack$134 ()F
      // 173: f2d
      // 174: dstore 6
      // 176: aload 5
      // 178: checkcast org/rusherhack/client/impl/Module_C74C76
      // 17b: getfield org/rusherhack/client/impl/Module_C74C76.Rusherhack$101 Lorg/rusherhack/core/setting/EnumSetting;
      // 17e: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 181: getstatic org/rusherhack/client/impl/C_0175.NCP Lorg/rusherhack/client/impl/C_0175;
      // 184: if_acmpne 289
      // 187: aload 0
      // 188: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 18b: checkcast net/minecraft/class_310
      // 18e: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 191: invokestatic net/minecraft/class_1309.equals (Ljava/lang/Object;)Z
      // 194: aload 4
      // 196: ifnull 1c5
      // 199: goto 1a3
      // 19c: checkcast net/minecraft/class_151
      // 19f: invokestatic org/rusherhack/client/impl/Module_C74C76.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1a2: athrow
      // 1a3: ifeq 289
      // 1a6: goto 1b0
      // 1a9: checkcast net/minecraft/class_151
      // 1ac: invokestatic org/rusherhack/client/impl/Module_C74C76.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1af: athrow
      // 1b0: dload 6
      // 1b2: aload 5
      // 1b4: checkcast org/rusherhack/client/impl/Module_C74C76
      // 1b7: getfield org/rusherhack/client/impl/Module_C74C76.Ԝ D
      // 1ba: dcmpl
      // 1bb: goto 1c5
      // 1be: checkcast net/minecraft/class_151
      // 1c1: invokestatic org/rusherhack/client/impl/Module_C74C76.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1c4: athrow
      // 1c5: aload 4
      // 1c7: ifnull 1e5
      // 1ca: ifle 289
      // 1cd: goto 1d7
      // 1d0: checkcast net/minecraft/class_151
      // 1d3: invokestatic org/rusherhack/client/impl/Module_C74C76.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1d6: athrow
      // 1d7: dload 6
      // 1d9: dconst_1
      // 1da: dcmpg
      // 1db: goto 1e5
      // 1de: checkcast net/minecraft/class_151
      // 1e1: invokestatic org/rusherhack/client/impl/Module_C74C76.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1e4: athrow
      // 1e5: aload 4
      // 1e7: ifnull 21a
      // 1ea: ifgt 214
      // 1ed: goto 1f7
      // 1f0: checkcast net/minecraft/class_151
      // 1f3: invokestatic org/rusherhack/client/impl/Module_C74C76.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1f6: athrow
      // 1f7: aload 5
      // 1f9: dup
      // 1fa: checkcast org/rusherhack/client/impl/Module_C74C76
      // 1fd: getfield org/rusherhack/client/impl/Module_C74C76.C_025F [D
      // 200: dload 6
      // 202: astore 14
      // 204: checkcast [D
      // 207: aload 14
      // 209: invokestatic org/rusherhack/client/impl/Module_C74C76.Ƶ ([DD)V
      // 20c: return
      // 20d: checkcast net/minecraft/class_151
      // 210: invokestatic org/rusherhack/client/impl/Module_C74C76.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 213: athrow
      // 214: dload 6
      // 216: ldc2_w 1.5
      // 219: dcmpg
      // 21a: aload 4
      // 21c: ifnull 24f
      // 21f: ifgt 249
      // 222: goto 22c
      // 225: checkcast net/minecraft/class_151
      // 228: invokestatic org/rusherhack/client/impl/Module_C74C76.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 22b: athrow
      // 22c: aload 5
      // 22e: dup
      // 22f: checkcast org/rusherhack/client/impl/Module_C74C76
      // 232: getfield org/rusherhack/client/impl/Module_C74C76.Ε [D
      // 235: dload 6
      // 237: astore 15
      // 239: checkcast [D
      // 23c: aload 15
      // 23e: invokestatic org/rusherhack/client/impl/Module_C74C76.Ƶ ([DD)V
      // 241: return
      // 242: checkcast net/minecraft/class_151
      // 245: invokestatic org/rusherhack/client/impl/Module_C74C76.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 248: athrow
      // 249: dload 6
      // 24b: ldc2_w 2.0
      // 24e: dcmpg
      // 24f: aload 5
      // 251: swap
      // 252: ifgt 271
      // 255: aload 5
      // 257: checkcast org/rusherhack/client/impl/Module_C74C76
      // 25a: getfield org/rusherhack/client/impl/Module_C74C76.Ӧ [D
      // 25d: dload 6
      // 25f: astore 16
      // 261: checkcast [D
      // 264: aload 16
      // 266: invokestatic org/rusherhack/client/impl/Module_C74C76.Ƶ ([DD)V
      // 269: return
      // 26a: checkcast net/minecraft/class_151
      // 26d: invokestatic org/rusherhack/client/impl/Module_C74C76.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 270: athrow
      // 271: aload 5
      // 273: checkcast org/rusherhack/client/impl/Module_C74C76
      // 276: getfield org/rusherhack/client/impl/Module_C74C76.ResizeableHudElementImpl2 [D
      // 279: dload 6
      // 27b: astore 17
      // 27d: checkcast [D
      // 280: aload 17
      // 282: invokestatic org/rusherhack/client/impl/Module_C74C76.Ƶ ([DD)V
      // 285: return
      // 286: goto 0f2
      // 289: return
   }

   @Subscribe
   private void C_03B6(EventQuit var1) {
      ConcurrentLinkedQueue.clear();
   }

   @Subscribe(stage = Stage.ALL)
   private void Game$7(EventPlayerUpdate var1) {
      Setting[] var4 = Ű.Ã();
      Module_C74C76 var5 = this;
      if (!var5.ԙ) {
         if (EventPlayerUpdate.getStage() == Stage.POST) {
            Module_C74C76 var25;
            label266: {
               BooleanSetting var10001 = var5.ɖ;
               if (var4 != null) {
                  if (var5.ɖ > 0) {
                     int var28 = 3 >> 1;
                     int var14 = var5.ɖ - (3 >> 1);
                     var5.ɖ = var14;
                     return;
                  }

                  var25 = var5;
                  if (var4 == null) {
                     break label266;
                  }

                  var10001 = var5.Ш;
                  Boolean var10002 = (Boolean)Setting.getValue();
                  Boolean.booleanValue();
               }

               if (var10001 == 0) {
                  return;
               }

               var25 = var5;
            }

            float var15 = 1.0F;
            var25.k = var15;
         } else {
            Object var10003;
            int var10004 = 4 ^ 5;
            IRusherhack2.reloadCommand(true ^ true);
            var10003 = ConcurrentLinkedQueue.isEmpty();
            label262:
            if (var4 != null) {
               label260: {
                  if (var10003 == 0) {
                     var10003 = var5.ɖ;
                     if (var4 == null) {
                        break label262;
                     }

                     if (var5.ɖ <= 0) {
                        var10003 = 3 & 4;
                        boolean var10005 = true;

                        for (Object var19 = var10003; (Integer)Setting.getValue() < Integer.intValue(); var19++) {
                           class_2596 var6;
                           class_2596 var10006 = var6 = (class_2596)ConcurrentLinkedQueue.peek();
                           if (var4 == null) {
                              break label260;
                           }

                           if (var4 != null && var10006 != null) {
                              class_634.method_52787(var6);
                              ConcurrentLinkedQueue.poll();
                           }
                        }
                     }
                  }

                  var10003 = var5.Ɩ;
                  Setting.getValue();
               }

               Boolean.booleanValue();
            }

            if (var4 != null) {
               if (var10003 == 0) {
                  return;
               }

               var10003 = (IMixinLocalPlayer)Globals.mc.field_1724;
               IMixinLocalPlayer.wasLastOnGround();
            }

            label270: {
               if (var4 != null) {
                  if (var10003 == 0) {
                     return;
                  }

                  var10003 = Globals.mc.field_1724;
                  if (var4 == null) {
                     break label270;
                  }

                  class_746.method_24828();
               }

               if (var10003 != 0) {
                  return;
               }
            }

            class_243 var20;
            double var34;
            var10004 = (var34 = (var20 = class_746.method_18798()).field_1351 - 0.0) == 0.0 ? 0 : (var34 < 0.0 ? -1 : 1);
            if (var4 != null) {
               if (var10004 > 0) {
                  return;
               }

               var10004 = (int)PlayerUtils.getInput();
               PlayerInput.jumping();
            }

            if (var4 != null) {
               if (var10004 != 0) {
                  return;
               }

               var10004 = (int)Globals.mc.field_1724;
               class_746.method_5799();
            }

            if (var4 != null) {
               if (var10004 != 0) {
                  return;
               }

               var10004 = (int)Globals.mc.field_1724;
               class_746.method_5771();
            }

            if (var4 != null) {
               if (var10004 != 0) {
                  return;
               }

               var10004 = (int)Globals.mc.field_1724;
               class_746.method_6101();
            }

            label274: {
               Object var27;
               label275: {
                  if (var4 != null) {
                     if (var10004 != 0) {
                        return;
                     }

                     var10004 = (int)Module_271E7A.Ň;
                     var27 = var4;
                     if (var4 == null) {
                        break label275;
                     }

                     ToggleableModule.isToggled();
                  }

                  if (var10004 == 0) {
                     break label274;
                  }

                  var27 = Setting.getValue();
               }

               Object var29 = C_022A.STRAFE;
               if (var4 != null) {
                  if (var27 == C_022A.STRAFE) {
                     return;
                  }

                  var27 = Module_271E7A.Ň.C_0247;
                  var29 = Setting.getValue();
               }

               if (var27 == var29) {
                  return;
               }
            }

            double var22 = 0.0;
            double var8 = 0.0;

            BooleanSetting var10009;
            while (true) {
               double var30;
               if ((Float)Setting.getValue() <= Float.floatValue() + 0.1) {
                  class_746.method_5829();
                  var10009 = class_638.method_18026(class_238.method_989(0.0, -var8, 0.0));
                  if (var4 == null) {
                     break;
                  }

                  if (var10009 != 0) {
                     var30 = var8 += 0.1;
                     continue;
                  }

                  var30 = var8;
               }

               double var35;
               var10009 = (var35 = var30 - 0.5) == 0.0 ? 0 : (var35 < 0.0 ? -1 : 1);
               break;
            }

            label278: {
               if (var4 != null) {
                  if (var10009 < 0) {
                     return;
                  }

                  var31 = var5;
                  if (var4 == null) {
                     break label278;
                  }

                  var10009 = var5.ÿ;
                  Boolean var10010 = (Boolean)Setting.getValue();
                  Boolean.booleanValue();
               }

               if (var10009 != 0) {
                  int var16 = 4 ^ 5;
                  var5.ԙ = (var16 != 0);
                  IMixinLocalPlayer.invokeSendPosition();
                  int var10015 = 3 >> 1;
                  EventCancellable.setCancelled((3 >> 1 != 0));
                  var8 = ((class_243)var1).field_1352;
                  var22 = var20.field_1350;
                  class_746 var10011 = 2 & 5;
                  int var10013 = 1;
                  class_746 var21 = var10011;

                  do {
                     boolean var10014 = true;
                     if (!(var10011 < 2)) {
                        class_746.method_18800(var8, var20.field_1351, var22);
                        var10013 = 2 & 5;
                        boolean var33 = true;
                        int var17 = var10013;
                        var5.ԙ = (var17 != 0);
                        break;
                     }

                     var10011 = Globals.mc.field_1724;
                     class_746.method_18800(0.0, var20.field_1351, 0.0);
                     var21++;
                     class_746.method_5773();
                  } while (var4 != null);

                  return;
               }

               var31 = var5;
            }

            int var18 = 2 ^ 3;
            var31.Rusherhack$25 = (var18 != 0);
            class_746.method_18800((double)((Float)Setting.getValue()), -Float.floatValue(), var20.field_1350);
         }
      }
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
