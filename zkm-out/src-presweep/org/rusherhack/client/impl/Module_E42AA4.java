package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_10185;
import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_239;
import net.minecraft.class_2596;
import net.minecraft.class_2885;
import net.minecraft.class_310;
import net.minecraft.class_3965;
import net.minecraft.class_3966;
import net.minecraft.class_634;
import net.minecraft.class_638;
import net.minecraft.class_743;
import net.minecraft.class_746;
import net.minecraft.class_8143;
import net.minecraft.class_1297.class_5529;
import net.minecraft.class_2828.class_2831;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.EventQuit;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.client.input.EventInputTick;
import org.rusherhack.client.api.events.client.input.EventMouse$Key;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.events.player.EventInteract;
import org.rusherhack.client.api.events.player.EventMove;
import org.rusherhack.client.api.events.render.EventRender2D;
import org.rusherhack.client.api.events.world.EventLoadWorld;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.BindSetting;
import org.rusherhack.client.api.system.IRotationManager;
import org.rusherhack.client.api.utils.ChatUtils;
import org.rusherhack.client.api.utils.RotationUtils;
import org.rusherhack.client.impl.events.game.EventCancellableImpl18;
import org.rusherhack.core.bind.key.IKey;
import org.rusherhack.core.bind.key.NullKey;
import org.rusherhack.core.command.exceptions.DispatchException;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.subscribe.SubscriberBase;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;

public final class Module_E42AA4 extends ToggleableModule {
   private final BindSetting ե;
   private final BooleanSetting Ɨ;
   private final BooleanSetting Module_C30314;
   public static Module_E42AA4 հ;
   private Ϻ Ղ;
   private final BooleanSetting ж;
   public final NumberSetting<Double> JsonConfigurationImpl = new NumberSetting<>(SubscriberBase.$("\u00148\"-#"), 1.0, 0.1, 10.0);
   private final class_743 ҍ;
   private long ғ;
   private final BooleanSetting ʲ;
   private class_1297 C_038E;
   private class_1297 C_03E7;
   private final P À;
   private static final long a = 123519660915341L;
   private static final Map e = new HashMap(13);
   private static final long j;

   @Subscribe(priority = 100)
   private void â(EventInputTick var1) {
      Boolean var4;
      Module_E42AA4 var5;
      Object var16;
      label73: {
         var5 = this;
         Ͱ.Շ();
         Boolean var10002 = (Boolean)Setting.getValue();
         var15 = Boolean.booleanValue();
         var4 = var10002;
         var16 = var5;
         if (var4 != null) {
            var16 = var5.ե;
            IKey var10003 = (IKey)Setting.getValue();
            if (IKey.isKeyDown()) {
               break label73;
            }
         }

         var16 = ((Module_E42AA4)var16).Ղ;
      }

      Object var14 = var16;
      if (var4 != null && !class_746.equals(var5.Ղ)) {
         ;
      }

      Object var6 = var14;
      boolean var17 = var15;
      if (var4 != null) {
         if (var15) {
            ChatUtils.print("ce: " + var14 + " nie: " + var6);
         }

         var17 = ((class_746)var14).field_3913 instanceof class_743;
      }

      if (var4 != null) {
         if (!var17) {
            if (var15) {
               ChatUtils.print(DispatchException.$("%\u000fwJ"));
            }

            class_743 var11 = var5.ҍ;
            ((class_746)var14).field_3913 = var11;
         }

         var17 = ((class_746)var6).field_3913 instanceof class_743;
      }

      if (var4 != null) {
         if (!var17) {
            return;
         }

         var17 = var15;
      }

      if (var17) {
         ChatUtils.print(SubscriberBase.$(")!\"yg"));
      }

      class_10185 var12 = class_10185.field_54098;
      var5.À.field_54155 = var12;
      P var13 = var5.À;
      ((class_746)var6).field_3913 = var13;
   }

   public boolean Module_704912() {
      IKey var10001 = (IKey)Setting.getValue();
      return IKey.isKeyDown();
   }

   @Override
   public void onEnable() {
      String var3 = Ͱ.Շ();
      if (var3 != null) {
         label27:
         if (Globals.mc.field_1724 != null) {
            if (var3 != null) {
               if (Globals.mc.field_1687 == null) {
                  break label27;
               }

               class_310 var10002 = Globals.mc;
               class_1297 var8 = class_310.method_1560();
               ((Module_E42AA4)var10002).C_038E = var8;
               Ϻ var9 = new Ϻ();
               this.Ղ = var9;
               Ϻ.method_5838(-42069);
               class_310.method_1504(this.Ղ);
            }

            class_638.method_53875(this.Ղ);
            return;
         }

         ToggleableModule.toggle();
      }
   }

   @Subscribe(ignoreCancelled = true, priority = -50)
   private void Module_10B7E8(EventPacket$Send var1) {
      String var4 = Ͱ.Շ();
      Module_E42AA4 var6 = this;
      Boolean var10001 = (Boolean)Setting.getValue();
      if (Boolean.booleanValue()) {
         class_2596 var7;
         class_2596 var10003 = var7 = EventPacket.getPacket();
         if (var4 != null) {
            if (!(var10003 instanceof class_2885)) {
               return;
            }

            var10003 = var7;
         }

         class_2885 var5 = (class_2885)var10003;
         if (class_2885.method_12543() != null) {
            if (System.currentTimeMillis() - var6.ғ > j) {
               return;
            }

            class_3965 var8 = class_2885.method_12543();
            org.rusherhack.client.RusherhackImpl49.А();
            if (IRotationManager.isLookingAt(var8)) {
               return;
            }

            float[] var9 = RotationUtils.getRotations(class_3965.method_17784());
            class_2831 var10010 = new class_2831();
            int var10012 = 3 & 4;
            boolean var10014 = true;
            float var10011 = var9[var10012];
            int var10015 = 2 ^ 3;
            this(var9[2 ^ 3], (float)Globals.mc.field_1724, class_746.method_24828(), Globals.mc.field_1724.field_5976);
            class_634.method_52787(var10010);
            return;
         }
      }
   }

   static {
      long var25 = a ^ 113289451846613L;
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var25 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var25 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = 5687447453604091587L;
      int var4 = (int)var0.doFinal(new byte[]{(byte)(var2 >>> 56), (byte)(var2 >>> 48), (byte)(var2 >>> 40), (byte)(var2 >>> 32), (byte)(var2 >>> 24), (byte)(var2 >>> 16), (byte)(var2 >>> 8), (byte)var2});
      long var27 = (((Object[])var4)[0] & 255L) << 56 | (((Object[])var4)[1] & 255L) << 48 | (((Object[])var4)[2] & 255L) << 40 | (((Object[])var4)[3] & 255L) << 32 | (((Object[])var4)[4] & 255L) << 24 | (((Object[])var4)[5] & 255L) << 16 | (((Object[])var4)[6] & 255L) << 8 | ((Object[])var4)[7] & 255L;
      int var10001 = -1;
      j = var27;
      հ = null;
   }

   @Subscribe
   private void Є(EventMove var1) {
   }

   @Subscribe
   private void ό(EventMouse$Key var1) {
      String var4 = Ͱ.Շ();
      EventMouse$Key var11 = var1;
      Module_E42AA4 var12 = this;
      EventMouse$Key var10001 = EventMouse$Key.getAction();
      int var10002 = 3 & 5;
      int var10004 = 3 & 5;
      if (var4 != null) {
         if (var10001 != var10002) {
            return;
         }

         var10001 = var11;
         var10002 = EventMouse$Key.getButton();
         int var10005 = 2 ^ 3;
      }

      if (var10001 == var10002) {
         long var9 = System.currentTimeMillis();
         var12.ғ = var9;
      }
   }

   @Subscribe
   private void namemcCommand(EventInteract var1) {
      String var4 = Ͱ.Շ();
      if (var4 == null || EventInteract.getTargetEntity() instanceof class_746) {
         int var10003 = 2 ^ 3;
         EventCancellable.setCancelled(true ^ true);
      }
   }

   public Module_E42AA4() {
      super(
         SubscriberBase.$("\u0001:\"-$)*"),
         DispatchException.$(
            "))\u00042\u0018)\u0006f\u001e.\u000ff\t'\u0007#\u0018'J5\u000f6\u000b4\u000b2\u000f*\u0013f\f4\u0005+J2\u0002#J6\u0006'\u0013#\u0018"
         ),
         ModuleCategory.RENDER
      );
      String var10004 = DispatchException.$("\u0014\u00052\u000b2\u000f");
      String var10005 = SubscriberBase.$("\u001a(<&<\";g?/-)h>'2h3:>h2;.& h&h%$(+,");
      int var10006 = 3 & 4;
      boolean var10008 = true;
      this.Ɨ = new BooleanSetting(var10004, var10005, Boolean.valueOf((var10006 != 0)));
      String var10003 = DispatchException.$("\u0015\u001a#\t2\u000b2\u000f");
      var10004 = SubscriberBase.$("\u000b-3;g1(=g;7-$<&<\"h!:(%g))1g-)<.<>o4h\u0017\u0007\u0011");
      int var14 = 2 & 5;
      int var10007 = 1;
      (new BooleanSetting(var10003, var10004, Boolean.valueOf((var14 != 0)))).ʲ = BooleanSetting.onChange(var1 -> {
         String var4 = Ͱ.Շ();
         Module_E42AA4 var10x = this;
         Object var10000 = var10x;
         if (var4 != null) {
            if (var10x.C_03E7 == null) {
               return;
            }

            var10000 = Globals.mc;
            class_310.method_1504(var10x.Ղ);
         }

         Object var9x = null;
         ((Module_E42AA4)var10000).C_03E7 = (class_1297)var9x;
      });
      int var10002 = 6;
      this.ե = new BindSetting(
         DispatchException.$("))\u00042\u0018)\u0006"), SubscriberBase.$("\u0013-*8(:&:.$>h$')<5'+h3 \"h7$&1\":g?/!+-g</!4h,->h.;g \"$#"), NullKey.INSTANCE
      );
      String var10018 = DispatchException.$("\u0002\u00035\u000b$\u0006#%(.+\r");
      int var10019 = 5 >> 3;
      boolean var10021 = true;
      this.Module_C30314 = new BooleanSetting(var10018, Boolean.valueOf((var10019 != 0)));
      String var10017 = SubscriberBase.$("\u0003-%= ");
      int var24 = 3 >> 2;
      boolean var10020 = true;
      BooleanSetting var10015 = new BooleanSetting(var10017, Boolean.valueOf((var24 != 0)));
      int var25 = 4 ^ 5;
      var10015.ж = BooleanSetting.setHidden(true ^ true);
      this.ҍ = new class_743(Globals.mc.field_1690);
      this.À = new P();
      Module_E42AA4 var7 = this;
      ((Module_E42AA4)null).C_038E = var7;
      Module_E42AA4 var8 = this;
      ((Module_E42AA4)null).C_03E7 = var8;
      Module_E42AA4 var9 = this;
      ((Module_E42AA4)null).Ղ = var9;
      Module_E42AA4 var10 = this;
      ((Module_E42AA4)0L).ғ = (long)var10;
      հ = this;
      boolean var15 = true;
      Setting[] var12 = new Setting[this];
      boolean var16 = true;
      int var17 = 3 >> 2;
      var10007 = true;
      var12[var17] = this.JsonConfigurationImpl;
      var10007 = 3 & 5;
      var12[3 & 5] = this.Ɨ;
      boolean var20 = true;
      var12[2] = this.ʲ;
      var20 = true;
      var12[3] = this.ե;
      var20 = true;
      var12[4] = this.Module_C30314;
      var20 = true;
      var12[5] = this.ж;
      Module.registerSettings(var12);
   }

   @Subscribe
   private void Ժ(EventUpdate var1) {
   }

   @Subscribe
   private void ä(EventLoadWorld var1) {
      ToggleableModule.toggle();
   }

   @Subscribe
   private void Rusherhack$70(EventQuit var1) {
      ToggleableModule.toggle();
   }

   @Override
   public void onDisable() {
      String var3 = Ͱ.Շ();
      class_310 var10000 = Globals.mc;
      if (var3 != null) {
         if (Globals.mc.field_1724 == null) {
            return;
         }

         var10000 = Globals.mc;
      }

      if (var3 != null) {
         if (var10000.field_1687 == null) {
            return;
         }

         class_310.method_1504(this.C_038E);
      }

      class_638.method_2945(-42069, class_5529.field_26999);
      Ϻ var10004 = this.Ղ;
      Ϻ.method_5650(class_5529.field_26999);
      Ϻ var8 = var10004;
      ((Module_E42AA4)null).Ղ = var8;
      class_743 var9 = this.ҍ;
      Globals.mc.field_1724.field_3913 = var9;
      Module_E42AA4 var10 = this;
      this.C_03E7 = var10;
   }

   @Subscribe
   private void ӂ(EventMouse$Key var1) {
      String var4 = Ͱ.Շ();
      EventMouse$Key var11 = var1;
      Module_E42AA4 var13 = this;
      Boolean var10001 = (Boolean)Setting.getValue();
      EventMouse$Key var10002 = Boolean.booleanValue();
      if (var4 != null) {
         if (var10002 == false) {
            return;
         }

         var10002 = var11;
         EventMouse$Key.getButton();
      }

      int var10003 = 2;
      boolean var10005 = true;
      if (var4 != null) {
         if (var10002 != 2) {
            return;
         }

         var10002 = var11;
         var10003 = EventMouse$Key.getAction();
         int var10006 = 5 >> 2;
      }

      if (var10002 == var10003) {
         label36: {
            class_239 var5;
            class_239 var14 = var5 = Globals.mc.field_1765;
            if (var4 != null) {
               if (!(Globals.mc.field_1765 instanceof class_3966)) {
                  break label36;
               }

               var14 = var5;
            }

            class_3966 var12 = (class_3966)var14;
            class_3966.method_17782();
            if (!class_1297.equals(Globals.mc.field_1724)) {
               class_1297 var10;
               class_1297 var15 = var10 = class_3966.method_17782();
               ((Module_E42AA4)var12).C_03E7 = var10;
               class_310.method_1504(var15);
               return;
            }
         }

         class_310.method_1504(var13.Ղ);
      }
   }

   @Subscribe
   private void Module_D18B59(EventCancellableImpl18 var1) {
      String var4 = Ͱ.Շ();
      EventCancellableImpl18 var5 = var1;
      if (var4 != null) {
         IKey var10001 = (IKey)Setting.getValue();
         if (IKey.isKeyDown()) {
            return;
         }

         int var10005 = 5 >> 2;
         EventCancellable.setCancelled((5 >> 2 != 0));
      }

      EventCancellableImpl18.EventCancellableImpl10();
      Ϻ.method_5872((double)var5, EventCancellableImpl18.Ԡ());
   }

   @Subscribe
   private void Module_E99F29(EventPacket$Receive var1) {
      String var4 = Ͱ.Շ();
      Boolean var10001 = (Boolean)Setting.getValue();
      if (Boolean.booleanValue()) {
         class_2596 var5;
         boolean var10003 = (var5 = EventPacket.getPacket()) instanceof class_8143;
         if (var4 != null) {
            if (!var10003) {
               return;
            }

            class_8143.comp_1267();
         }

         if (Globals.mc.field_1724 == class_746.method_5628()) {
            ToggleableModule.toggle();
            return;
         }
      }
   }

   @Subscribe(stage = Stage.ALL)
   private void EventImpl3(EventRender2D param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IllegalStateException: Invalid switch case set: [[const(1)], [const(2), const(3)], [null]] for selector of type Lorg/rusherhack/core/event/stage/Stage;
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
      // 00: invokestatic org/rusherhack/client/impl/Ͱ.Շ ()Ljava/lang/String;
      // 03: astore 4
      // 05: aload 0
      // 06: aload 1
      // 07: astore 0
      // 08: astore 1
      // 09: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0c: checkcast net/minecraft/class_310
      // 0f: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 12: aload 4
      // 14: ifnull 35
      // 17: ifnull 38
      // 1a: goto 24
      // 1d: checkcast net/minecraft/class_151
      // 20: invokestatic org/rusherhack/client/impl/Module_E42AA4.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 23: athrow
      // 24: aload 1
      // 25: checkcast org/rusherhack/client/impl/Module_E42AA4
      // 28: getfield org/rusherhack/client/impl/Module_E42AA4.C_03E7 Lnet/minecraft/class_1297;
      // 2b: goto 35
      // 2e: checkcast net/minecraft/class_151
      // 31: invokestatic org/rusherhack/client/impl/Module_E42AA4.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 34: athrow
      // 35: ifnull 39
      // 38: return
      // 39: getstatic org/rusherhack/client/impl/Ұ.GlobalsImpl7 [I
      // 3c: aload 0
      // 3d: invokestatic org/rusherhack/client/api/events/render/EventRender2D.getStage ()Lorg/rusherhack/core/event/stage/Stage;
      // 40: invokestatic org/rusherhack/core/event/stage/Stage.ordinal ()I
      // 43: iaload
      // 44: tableswitch 84 1 3 28 68 68
      // 60: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 63: goto 6d
      // 66: checkcast net/minecraft/class_151
      // 69: invokestatic org/rusherhack/client/impl/Module_E42AA4.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6c: athrow
      // 6d: bipush 0
      // 6e: ifne 6d
      // 71: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 74: checkcast net/minecraft/class_310
      // 77: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 7a: checkcast net/minecraft/class_1297
      // 7d: invokestatic net/minecraft/class_310.method_1504 (Lnet/minecraft/class_1297;)V
      // 80: return
      // 81: checkcast net/minecraft/class_151
      // 84: invokestatic org/rusherhack/client/impl/Module_E42AA4.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 87: athrow
      // 88: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 8b: aload 1
      // 8c: checkcast org/rusherhack/client/impl/Module_E42AA4
      // 8f: getfield org/rusherhack/client/impl/Module_E42AA4.Ղ Lorg/rusherhack/client/impl/Ϻ;
      // 92: checkcast net/minecraft/class_1297
      // 95: invokestatic net/minecraft/class_310.method_1504 (Lnet/minecraft/class_1297;)V
      // 98: return
   }

   @Subscribe
   private void C_0221(org.rusherhack.client.impl.events.game.C_0448 var1) {
      ToggleableModule.toggle();
   }

   @Subscribe
   private void BindSetting$2(org.rusherhack.client.impl.events.game.render.C_0407 var1) {
      int var10003 = 3 >> 1;
      EventCancellable.setCancelled((3 >> 1 != 0));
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
