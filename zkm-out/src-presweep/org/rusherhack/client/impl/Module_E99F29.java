package org.rusherhack.client.impl;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import net.minecraft.class_1041;
import net.minecraft.class_10938;
import net.minecraft.class_151;
import net.minecraft.class_1703;
import net.minecraft.class_1713;
import net.minecraft.class_1735;
import net.minecraft.class_1799;
import net.minecraft.class_2596;
import net.minecraft.class_2645;
import net.minecraft.class_2813;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_342;
import net.minecraft.class_3489;
import net.minecraft.class_364;
import net.minecraft.class_3675;
import net.minecraft.class_408;
import net.minecraft.class_433;
import net.minecraft.class_437;
import net.minecraft.class_465;
import net.minecraft.class_746;
import net.minecraft.class_3675.class_306;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.client.IMixinKeyMapping;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.events.game.EventCancellableImpl20;
import org.rusherhack.core.command.argument.StringCapture;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NullSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

public final class Module_E99F29 extends ToggleableModule {
   private final BooleanSetting C_022E;
   private final BooleanSetting Ń;
   private final NullSetting Render$6;
   private final Queue<class_2813> NamedImpl2;
   private final BooleanSetting C_021A;
   private final BooleanSetting Ǐ;
   private long һ;
   private final BooleanSetting C_04B3;
   private final BooleanSetting Module_77BB41;
   public static Module_E99F29 ϭ;
   private final NumberSetting<Float> ClickableImpl;
   private final EnumSetting<C_022D> ResizeableWindowImpl4 = new EnumSetting<>(StringCapture.$("\u0002 +*"), C_022D.NEW_GRIM);
   private final BooleanSetting Rusherhack$116;
   public static final List<class_304> ArgImpl7 = List.of(
      Globals.mc.field_1690.field_1894,
      Globals.mc.field_1690.field_1881,
      Globals.mc.field_1690.field_1913,
      Globals.mc.field_1690.field_1849,
      Globals.mc.field_1690.field_1903,
      Globals.mc.field_1690.field_1867
   );
   private final BooleanSetting PopupWindow$2;
   private static final Map e = new HashMap(13);

   @Subscribe
   private void x(EventPacket$Send param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 000: invokestatic org/rusherhack/client/impl/Ű.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 003: astore 4
      // 005: aload 0
      // 006: astore 6
      // 008: aload 1
      // 009: invokestatic org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 00c: dup
      // 00d: astore 0
      // 00e: aload 4
      // 010: ifnull 02e
      // 013: instanceof net/minecraft/class_2813
      // 016: ifeq 21d
      // 019: goto 023
      // 01c: checkcast net/minecraft/class_151
      // 01f: invokestatic org/rusherhack/client/impl/Module_E99F29.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 022: athrow
      // 023: aload 0
      // 024: goto 02e
      // 027: checkcast net/minecraft/class_151
      // 02a: invokestatic org/rusherhack/client/impl/Module_E99F29.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 02d: athrow
      // 02e: checkcast net/minecraft/class_2813
      // 031: astore 5
      // 033: aload 6
      // 035: checkcast org/rusherhack/client/impl/Module_E99F29
      // 038: getfield org/rusherhack/client/impl/Module_E99F29.ResizeableWindowImpl4 Lorg/rusherhack/core/setting/EnumSetting;
      // 03b: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 03e: checkcast org/rusherhack/client/impl/C_022D
      // 041: invokestatic org/rusherhack/client/impl/C_022D.ordinal ()I
      // 044: lookupswitch 473 2 0 28 1 118
      // 060: aload 6
      // 062: goto 06c
      // 065: checkcast net/minecraft/class_151
      // 068: invokestatic org/rusherhack/client/impl/Module_E99F29.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 06b: athrow
      // 06c: bipush 0
      // 06d: ifne 06c
      // 070: aload 5
      // 072: checkcast net/minecraft/class_2813
      // 075: invokestatic org/rusherhack/client/impl/Module_E99F29.Ն (Lnet/minecraft/class_2813;)Z
      // 078: aload 4
      // 07a: ifnull 0b8
      // 07d: goto 087
      // 080: checkcast net/minecraft/class_151
      // 083: invokestatic org/rusherhack/client/impl/Module_E99F29.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 086: athrow
      // 087: ifne 0a1
      // 08a: goto 094
      // 08d: checkcast net/minecraft/class_151
      // 090: invokestatic org/rusherhack/client/impl/Module_E99F29.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 093: athrow
      // 094: aload 6
      // 096: invokestatic org/rusherhack/client/impl/Module_E99F29.Module_9F780A ()V
      // 099: return
      // 09a: checkcast net/minecraft/class_151
      // 09d: invokestatic org/rusherhack/client/impl/Module_E99F29.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0a0: athrow
      // 0a1: aload 6
      // 0a3: checkcast org/rusherhack/client/impl/Module_E99F29
      // 0a6: getfield org/rusherhack/client/impl/Module_E99F29.NamedImpl2 Ljava/util/Queue;
      // 0a9: aload 5
      // 0ab: invokestatic java/util/Queue.add (Ljava/lang/Object;)Z
      // 0ae: aload 1
      // 0af: bipush 5
      // 0b0: bipush 2
      // 0b1: ishr
      // 0b2: dup
      // 0b3: dup
      // 0b4: pop2
      // 0b5: invokestatic org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // 0b8: pop
      // 0b9: return
      // 0ba: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0bd: checkcast net/minecraft/class_310
      // 0c0: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0c3: invokestatic net/minecraft/class_746.method_5624 ()Z
      // 0c6: aload 4
      // 0c8: ifnull 10b
      // 0cb: ifeq 10a
      // 0ce: goto 0d8
      // 0d1: checkcast net/minecraft/class_151
      // 0d4: invokestatic org/rusherhack/client/impl/Module_E99F29.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d7: athrow
      // 0d8: invokestatic org/rusherhack/client/api/RusherHackAPI.getServerState ()Lorg/rusherhack/client/api/system/IServerState;
      // 0db: invokestatic org/rusherhack/client/api/system/IServerState.isPlayerSprinting ()Z
      // 0de: aload 4
      // 0e0: ifnull 10b
      // 0e3: goto 0ed
      // 0e6: checkcast net/minecraft/class_151
      // 0e9: invokestatic org/rusherhack/client/impl/Module_E99F29.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ec: athrow
      // 0ed: ifeq 10a
      // 0f0: goto 0fa
      // 0f3: checkcast net/minecraft/class_151
      // 0f6: invokestatic org/rusherhack/client/impl/Module_E99F29.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0f9: athrow
      // 0fa: bipush 2
      // 0fb: bipush 3
      // 0fc: ixor
      // 0fd: dup
      // 0fe: dup
      // 0ff: pop2
      // 100: goto 10e
      // 103: checkcast net/minecraft/class_151
      // 106: invokestatic org/rusherhack/client/impl/Module_E99F29.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 109: athrow
      // 10a: bipush 0
      // 10b: bipush 1
      // 10c: dup
      // 10d: pop2
      // 10e: istore 0
      // 10f: iload 0
      // 110: aload 4
      // 112: ifnull 160
      // 115: ifeq 154
      // 118: goto 122
      // 11b: checkcast net/minecraft/class_151
      // 11e: invokestatic org/rusherhack/client/impl/Module_E99F29.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 121: athrow
      // 122: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 125: checkcast net/minecraft/class_310
      // 128: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 12b: checkcast net/minecraft/class_746
      // 12e: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 131: new net/minecraft/class_2848
      // 134: dup
      // 135: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 138: checkcast net/minecraft/class_310
      // 13b: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 13e: getstatic net/minecraft/class_2848$class_2849.field_12985 Lnet/minecraft/class_2848$class_2849;
      // 141: invokespecial net/minecraft/class_2848.<init> (Lnet/minecraft/class_1297;Lnet/minecraft/class_2848$class_2849;)V
      // 144: checkcast net/minecraft/class_2596
      // 147: invokestatic net/minecraft/class_634.method_52787 (Lnet/minecraft/class_2596;)V
      // 14a: goto 154
      // 14d: checkcast net/minecraft/class_151
      // 150: invokestatic org/rusherhack/client/impl/Module_E99F29.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 153: athrow
      // 154: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 157: checkcast net/minecraft/class_310
      // 15a: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 15d: invokestatic net/minecraft/class_746.method_24828 ()Z
      // 160: aload 4
      // 162: ifnull 1de
      // 165: ifeq 1d5
      // 168: goto 172
      // 16b: checkcast net/minecraft/class_151
      // 16e: invokestatic org/rusherhack/client/impl/Module_E99F29.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 171: athrow
      // 172: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 175: checkcast net/minecraft/class_310
      // 178: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 17b: checkcast net/minecraft/class_746
      // 17e: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 181: new net/minecraft/class_2828$class_2829
      // 184: dup
      // 185: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 188: checkcast net/minecraft/class_310
      // 18b: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 18e: invokestatic net/minecraft/class_746.method_23317 ()D
      // 191: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 194: checkcast net/minecraft/class_310
      // 197: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 19a: invokestatic net/minecraft/class_746.method_23318 ()D
      // 19d: ldc2_w 0.1
      // 1a0: dadd
      // 1a1: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1a4: checkcast net/minecraft/class_310
      // 1a7: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 1aa: invokestatic net/minecraft/class_746.method_23321 ()D
      // 1ad: bipush 3
      // 1ae: bipush 3
      // 1af: ixor
      // 1b0: bipush 1
      // 1b1: dup
      // 1b2: pop2
      // 1b3: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1b6: checkcast net/minecraft/class_310
      // 1b9: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 1bc: checkcast net/minecraft/class_746
      // 1bf: getfield net/minecraft/class_746.field_5976 Z
      // 1c2: invokespecial net/minecraft/class_2828$class_2829.<init> (DDDZZ)V
      // 1c5: checkcast net/minecraft/class_2596
      // 1c8: invokestatic net/minecraft/class_634.method_52787 (Lnet/minecraft/class_2596;)V
      // 1cb: goto 1d5
      // 1ce: checkcast net/minecraft/class_151
      // 1d1: invokestatic org/rusherhack/client/impl/Module_E99F29.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1d4: athrow
      // 1d5: aload 5
      // 1d7: checkcast net/minecraft/class_2596
      // 1da: invokestatic org/rusherhack/client/impl/Module_425F2B.ScaledElementBaseImpl (Lnet/minecraft/class_2596;)V
      // 1dd: iload 0
      // 1de: ifeq 213
      // 1e1: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1e4: checkcast net/minecraft/class_310
      // 1e7: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 1ea: checkcast net/minecraft/class_746
      // 1ed: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 1f0: new net/minecraft/class_2848
      // 1f3: dup
      // 1f4: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1f7: checkcast net/minecraft/class_310
      // 1fa: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 1fd: getstatic net/minecraft/class_2848$class_2849.field_12981 Lnet/minecraft/class_2848$class_2849;
      // 200: invokespecial net/minecraft/class_2848.<init> (Lnet/minecraft/class_1297;Lnet/minecraft/class_2848$class_2849;)V
      // 203: checkcast net/minecraft/class_2596
      // 206: invokestatic net/minecraft/class_634.method_52787 (Lnet/minecraft/class_2596;)V
      // 209: goto 213
      // 20c: checkcast net/minecraft/class_151
      // 20f: invokestatic org/rusherhack/client/impl/Module_E99F29.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 212: athrow
      // 213: aload 1
      // 214: bipush 5
      // 215: bipush 2
      // 216: ishr
      // 217: dup
      // 218: dup
      // 219: pop2
      // 21a: invokestatic org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // 21d: return
   }

   private boolean Ն(class_2813 var1) {
      Setting[] var4 = Ű.Ã();
      class_2813 var5 = var1;
      if (var4 != null && class_2813.comp_3844() < 0) {
         int var8 = 5 >> 3;
         boolean var11 = true;
         return (var8 != 0);
      }

      if (var4 != null && class_2813.comp_3846() != class_1713.field_7790) {
         int var7 = 2 & 5;
         boolean var10 = true;
         return (var7 != 0);
      }

      class_2813 var10001 = class_2813.comp_3848().equals(class_10938.field_58176);
      if (var4 != null) {
         if (var10001 != false) {
            int var6 = 2 & 5;
            boolean var10003 = true;
            return (var6 != 0);
         }

         var10001 = var5;
         class_2813.comp_3845();
      }

      int var10002 = 3 & 5;
      int var10004 = 3 & 5;
      if (var4 != null) {
         if (var10001 == var10002) {
            class_1703 var13 = Globals.mc.field_1724.field_7512;
            class_1703.method_7611(class_2813.comp_3844());
            class_1735.method_7677();
            int var10005 = class_1799.method_31573(class_3489.field_54294);
            if (var4 == null) {
               return (boolean)var13;
            }

            if (var10005) {
               var10005 = 3 & 4;
               boolean var10007 = true;
               return (var10005 != 0);
            }
         }

         var10001 = true;
         boolean var9 = true;
      }

      return (boolean)var10001;
   }

   public Module_E99F29() {
      super(StringCapture.$("\u0006!9*!; =6\u0002 9*"), RusherhackImpl25.C_0121("J:q0'4i1'9h:luf'h i1'\"o<k0'<iuf;'<i#b;s:u,'&d'b0i"), ModuleCategory.MOVEMENT);
      String var10016 = RusherhackImpl25.C_0121("\u0019h:l");
      int var10019 = 4 ^ 5;
      this.C_04B3 = new BooleanSetting(var10016, true ^ true);
      String var10015 = StringCapture.$("\u000e#8.6<");
      int var32 = 2 & 5;
      boolean var10018 = true;
      this.Ń = new BooleanSetting(var10015, Boolean.valueOf((var32 != 0)));
      this.ClickableImpl = new NumberSetting<>(RusherhackImpl25.C_0121("T%b0c"), 8.0F, 1.0F, 20.0F);
      this.Render$6 = new NullSetting(StringCapture.$("\u001c,=**!<"));
      String var10012 = RusherhackImpl25.C_0121("\u0016h;s4n;b't");
      int var31 = 2 ^ 3;
      this.C_021A = new BooleanSetting(var10012, true ^ true);
      String var10011 = StringCapture.$("\f#&,$\b:&");
      int var10014 = 5 >> 2;
      this.Rusherhack$116 = new BooleanSetting(var10011, Boolean.valueOf((5 >> 2 != 0)));
      String var10010 = RusherhackImpl25.C_0121("O c\u0010c<s:u");
      int var10013 = 2 ^ 3;
      this.C_022E = new BooleanSetting(var10010, true ^ true);
      String var10009 = StringCapture.$("\u0018&!+ 8<");
      int var27 = 5 >> 3;
      boolean var30 = true;
      this.Ǐ = new BooleanSetting(var10009, Boolean.valueOf((var27 != 0)));
      String var10008 = RusherhackImpl25.C_0121("\u0010t6f%b\u0018b;r");
      int var29 = 2 ^ 3;
      this.Module_77BB41 = new BooleanSetting(var10008, true ^ true);
      String var10007 = StringCapture.$("\u0000;'*=<");
      int var26 = 3 & 4;
      boolean var28 = true;
      this.PopupWindow$2 = new BooleanSetting(var10007, Boolean.valueOf((var26 != 0)));
      this.NamedImpl2 = new ArrayDeque<>();
      long var7 = System.currentTimeMillis();
      this.һ = var7;
      ϭ = this;
      int var10003 = 1;
      Setting[] var10001 = new Setting[6];
      var10003 = true;
      var10003 = 2 & 5;
      int var10005 = 1;
      var10001[var10003] = this.C_021A;
      var10005 = 4 ^ 5;
      var10001[4 ^ 5] = this.Rusherhack$116;
      int var15 = 1;
      var10001[2] = this.C_022E;
      var15 = true;
      var10001[3] = this.Ǐ;
      var15 = true;
      var10001[4] = this.Module_77BB41;
      var15 = true;
      var10001[5] = this.PopupWindow$2;
      Setting.addSubSettings(var10001);
      int var10004 = 1;
      Setting[] var10002 = new Setting[2];
      var10004 = true;
      var10004 = 3 & 4;
      int var10006 = 1;
      var10002[var10004] = this.Ń;
      var10006 = 3 >> 1;
      var10002[3 >> 1] = this.ClickableImpl;
      Setting.addSubSettings(var10002);
      var15 = true;
      Setting[] var11 = new Setting[3];
      var15 = true;
      var15 = 3 & 4;
      boolean var23 = true;
      var11[var15] = this.ResizeableWindowImpl4;
      int var24 = 5 >> 2;
      var11[5 >> 2] = this.C_04B3;
      boolean var25 = true;
      var11[2] = this.Render$6;
      Module.registerSettings(var11);
   }

   @Subscribe
   private void Ŀ(EventRender3D var1) {
      Setting[] var4 = Ű.Ã();
      Module_E99F29 var23 = this;
      IFeature var10000 = var23;
      if (var4 != null) {
         var10000 = var23.C_04B3;
         Boolean var10001 = (Boolean)Setting.getValue();
         label87:
         if (Boolean.booleanValue()) {
            label92: {
               Boolean var10003 = (Boolean)Setting.getValue();
               Module_E99F29 var10004 = Boolean.booleanValue();
               if (var4 != null) {
                  if (var10004 != false) {
                     break label92;
                  }

                  var10004 = var23;
                  if (var4 == null) {
                     break label87;
                  }

                  int var10007 = 3 >> 1;
                  C_03E3((3 >> 1 != 0));
               }

               if (var10004 == false) {
                  break label87;
               }
            }

            class_1041 var21 = class_310.method_22683();
            double var5 = 0.0;
            double var7 = 0.0;
            boolean var10008 = true;
            int var15 = 265;
            int var10005 = class_3675.method_15987(var21, var15);
            if (var4 != null) {
               if (var10005) {
                  var7 = (Float)Setting.getValue() - Float.floatValue();
               }

               var10008 = true;
               int var16 = 264;
               var10005 = class_3675.method_15987(var21, var16);
            }

            if (var4 != null) {
               if (var10005) {
                  var7 = (Float)Setting.getValue() + Float.floatValue();
               }

               var10008 = true;
               int var17 = 263;
               var10005 = class_3675.method_15987(var21, var17);
            }

            if (var4 != null) {
               if (var10005) {
                  var5 = (Float)Setting.getValue() - Float.floatValue();
               }

               var10008 = true;
               int var18 = 262;
               var10005 = class_3675.method_15987(var21, var18);
            }

            if (var4 != null) {
               if (var10005) {
                  var5 = (Float)Setting.getValue() + Float.floatValue();
               }

               double var27;
               var10005 = (var27 = var7 - 0.0) == 0.0 ? 0 : (var27 < 0.0 ? -1 : 1);
            }

            label72: {
               label71: {
                  if (var4 != null) {
                     if (var10005) {
                        break label71;
                     }

                     double var28;
                     var10005 = (var28 = var5 - 0.0) == 0.0 ? 0 : (var28 < 0.0 ? -1 : 1);
                  }

                  if (!var10005) {
                     break label72;
                  }
               }

               float var22 = (float)(System.currentTimeMillis() - var23.һ) / 1000.0F;
               class_746.method_5872(var5 * 100.0 * var22, var7 * 100.0 * var22);
            }

            long var19 = System.currentTimeMillis();
            var23.һ = var19;
            return;
         }
      }

      long var13 = System.currentTimeMillis();
      ((Module_E99F29)var10000).һ = var13;
   }

   private void Module_9F780A() {
      Object var10000 = this;

      while (true) {
         var10000 = ((Module_E99F29)var10000).NamedImpl2;
         if (Queue.isEmpty()) {
            return;
         }

         Module_425F2B.ScaledElementBaseImpl((class_2596<?> & class_2596)Queue.poll());
      }
   }

   public boolean C_03E3(boolean var1) {
      label126: {
         Setting[] var4 = Ű.Ã();
         Module_E99F29 var5 = this;
         class_437 var7;
         class_437 var10000 = var7 = Globals.mc.field_1755;
         if (var4 != null) {
            if (Globals.mc.field_1755 == null) {
               break label126;
            }

            var10000 = var7;
         }

         Object var9 = var10000 instanceof class_408;
         if (var4 != null) {
            if (var9 != 0) {
               break label126;
            }

            var9 = var1;
         }

         label114:
         if (var4 != null) {
            if (var9 != 0) {
               var9 = var7;
               class_437.method_25396();
               Iterator var8 = List.iterator();

               label109:
               while (Iterator.hasNext()) {
                  class_364 var6;
                  class_342 var10004 = (var6 = (class_364)Iterator.next()) instanceof class_342;

                  do {
                     if (var4 != null) {
                        if (var10004 == false) {
                           continue label109;
                        }

                        var10004 = (class_342)var6;
                        class_342.method_25370();
                     }

                     if (var10004 == false) {
                        continue label109;
                     }

                     var10004 = 3 >> 2;
                     boolean var10006 = true;
                  } while (var4 == null);

                  return (boolean)var10004;
               }

               if (var4 == null) {
                  break label114;
               }

               if (RusherhackImpl39.Ƌ) {
                  int var10003 = 2 & 5;
                  boolean var10005 = true;
                  return (var10003 != 0);
               }
            }

            var9 = var7 instanceof class_465;
         }

         if (var4 != null) {
            if (var9 != 0) {
               Boolean var14 = (Boolean)Setting.getValue();
               return Boolean.booleanValue();
            }

            var9 = var7 instanceof RusherhackImpl39;
         }

         if (var4 != null) {
            if (var9 != 0) {
               Boolean var13 = (Boolean)Setting.getValue();
               return Boolean.booleanValue();
            }

            var9 = var7 instanceof RusherhackImpl54;
         }

         if (var4 != null) {
            if (var9 != 0) {
               Boolean var12 = (Boolean)Setting.getValue();
               return Boolean.booleanValue();
            }

            var9 = var7 instanceof RusherhackImpl3;
         }

         if (var4 != null) {
            if (var9 != 0) {
               Boolean var11 = (Boolean)Setting.getValue();
               return Boolean.booleanValue();
            }

            var9 = var7 instanceof class_433;
         }

         if (var4 != null) {
            if (var9 != 0) {
               Boolean var10 = (Boolean)Setting.getValue();
               return Boolean.booleanValue();
            }

            var9 = var5.PopupWindow$2;
            Boolean var10001 = (Boolean)Setting.getValue();
            Boolean.booleanValue();
         }

         return (boolean)var9;
      }

      boolean var10002 = true;
      return false;
   }

   @Subscribe
   private void EventCancellableImpl18(EventPacket$Receive var1) {
      Setting[] var4 = Ű.Ã();
      if (Setting.getValue() == C_022D.NEW_GRIM) {
         class_2596 var7;
         class_2596 var10002 = var7 = EventPacket.getPacket();
         if (var4 != null) {
            if (!(var10002 instanceof class_2645)) {
               return;
            }

            var10002 = var7;
         }

         class_2645 var5 = (class_2645)var10002;
         class_2645 var10003 = class_746.method_29504();
         if (var4 != null) {
            if (var10003 != false) {
               return;
            }

            var10003 = var5;
            class_2645.method_36148();
         }

         if (var10003 == false) {
            int var10006 = 3 >> 1;
            EventCancellable.setCancelled((3 >> 1 != 0));
            class_1703.method_7595(Globals.mc.field_1724);
         }
      }
   }

   public void ResizeableWindowImpl4(CallbackInfoReturnable<Boolean> var1) {
      Boolean var10001 = (Boolean)Setting.getValue();
      if (Boolean.booleanValue()) {
         int var10004 = 3 >> 2;
         boolean var10006 = true;
         CallbackInfoReturnable.setReturnValue(Boolean.valueOf((var10004 != 0)));
         CallbackInfoReturnable.cancel();
      }
   }

   @Subscribe(stage = Stage.PRE)
   private void Module_ADB0EF(EventUpdate var1) {
      Setting[] var4 = Ű.Ã();
      int var10001 = 2 ^ 3;
      int var10003 = 2 ^ 3;
      if (C_03E3((var10001 != 0))) {
         Iterator var15 = List.iterator();

         while (Iterator.hasNext()) {
            class_304 var5 = (class_304)Iterator.next();
            if (var4 == null || !class_304.method_1415()) {
               class_306 var6 = IMixinKeyMapping.getKey();
               class_1041 var10008 = class_310.method_22683();
               int var11 = class_306.method_1444();
               boolean var12 = class_3675.method_15987((class_1041)var6, var11);
               class_304.method_1416((class_306)var10008, var12);
            }
         }
      } else {
         Iterator var16 = List.iterator();

         while (true) {
            while (true) {
               if (!Iterator.hasNext()) {
                  return;
               }

               class_304 var17 = (class_304)Iterator.next();
               if (var4 == null) {
                  break;
               }

               if (!class_304.method_1415()) {
                  break;
               }
            }

            class_306 var18 = IMixinKeyMapping.getKey();
            if (var4 != null) {
               class_310.method_22683();
               int var13 = class_306.method_1444();
               if (class_3675.method_15987((class_1041)var18, var13)) {
                  continue;
               }

               int var19 = 3 ^ 3;
               boolean var10010 = true;
               int var14 = var19;
               class_304.method_1416(var18, (var14 != 0));
            }

            if (var4 == null) {
               break;
            }
         }
      }
   }

   @Subscribe
   private void М(EventCancellableImpl20 var1) {
      Module_9F780A();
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
