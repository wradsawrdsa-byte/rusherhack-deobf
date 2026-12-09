package org.rusherhack.client.impl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.class_151;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_2386;
import net.minecraft.class_243;
import net.minecraft.class_2560;
import net.minecraft.class_2680;
import net.minecraft.class_2846;
import net.minecraft.class_3532;
import net.minecraft.class_3830;
import net.minecraft.class_5635;
import net.minecraft.class_634;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_2846.class_2847;
import org.rusherhack.client.api.events.client.input.EventInputTick;
import org.rusherhack.client.api.events.player.EventMove;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.PlayerUtils;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.client.api.utils.objects.PlayerMessage;
import org.rusherhack.client.impl.events.game.EventImpl11;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Version;

public final class Module_CC6D98 extends ToggleableModule {
   private final BooleanSetting C_0450;
   private final BooleanSetting Ǜ;
   public boolean Module_EE8105;
   private final BooleanSetting ResizeableWindowImpl3;
   public static Module_CC6D98 Rusherhack$138;
   private final BooleanSetting Module_B6AF48;
   private final EnumSetting<C_0292> Ǔ = new EnumSetting<>(PlayerMessage.$("%.\f$"), C_0292.NEW_GRIM);
   private final BooleanSetting ӈ;
   private final BooleanSetting Rusherhack$13;
   private final BooleanSetting Rusherhack$98;
   private static final Map e = new HashMap(13);

   @Override
   public void onDisable() {
      int var10001 = 3 ^ 3;
      boolean var10003 = true;
      int var7 = var10001;
      this.Module_EE8105 = (var7 != 0);
   }

   @Subscribe
   private void Render$20(EventMove var1) {
      Setting[] var4 = Ű.Ã();
      Module_CC6D98 var12 = this;
      Boolean var10001 = (Boolean)Setting.getValue();
      BooleanSetting var10002 = Boolean.booleanValue();
      if (var4 != null) {
         if (var10002 == false) {
            return;
         }

         var10002 = var12.Rusherhack$13;
         Boolean var10003 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      if (var4 != null) {
         if (var10002 == false) {
            return;
         }

         var10002 = PlayerUtils.isStuck();
      }

      if (var10002 != false) {
         class_243 var10 = class_243.field_1353;
         class_746.method_5844((class_2680)null, var10);
         if (var4 == null || Setting.getValue() == C_0292.GRIM) {
            HudManagerImpl();
            Iterator var11 = List.iterator();

            while (Iterator.hasNext()) {
               class_2338 var5 = (class_2338)Iterator.next();
               class_634.method_52787(new class_2846(class_2847.field_12973, var5, class_2350.field_11033));
            }
         }
      }
   }

   @Subscribe(priority = -100)
   private void Game$7(EventInputTick param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IllegalStateException: Invalid switch case set: [[const(1)], [const(2)], [null]] for selector of type Lnet/minecraft/class_1268;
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
      // 001: aload 1
      // 002: astore 0
      // 003: astore 1
      // 004: invokestatic org/rusherhack/client/impl/Ű.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 007: aload 1
      // 008: bipush 3
      // 009: bipush 2
      // 00a: ishr
      // 00b: bipush 1
      // 00c: dup
      // 00d: pop2
      // 00e: istore 9
      // 010: checkcast org/rusherhack/client/impl/Module_CC6D98
      // 013: iload 9
      // 015: putfield org/rusherhack/client/impl/Module_CC6D98.Module_EE8105 Z
      // 018: astore 4
      // 01a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 01d: checkcast net/minecraft/class_310
      // 020: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 023: invokestatic net/minecraft/class_746.method_5765 ()Z
      // 026: aload 4
      // 028: ifnull 049
      // 02b: ifeq 039
      // 02e: goto 038
      // 031: checkcast net/minecraft/class_151
      // 034: invokestatic org/rusherhack/client/impl/Module_CC6D98.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 037: athrow
      // 038: return
      // 039: aload 1
      // 03a: checkcast org/rusherhack/client/impl/Module_CC6D98
      // 03d: getfield org/rusherhack/client/impl/Module_CC6D98.ӈ Lorg/rusherhack/core/setting/BooleanSetting;
      // 040: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 043: checkcast java/lang/Boolean
      // 046: invokestatic java/lang/Boolean.booleanValue ()Z
      // 049: aload 4
      // 04b: ifnull 071
      // 04e: ifeq 083
      // 051: goto 05b
      // 054: checkcast net/minecraft/class_151
      // 057: invokestatic org/rusherhack/client/impl/Module_CC6D98.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 05a: athrow
      // 05b: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 05e: checkcast net/minecraft/class_310
      // 061: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 064: invokestatic net/minecraft/class_746.method_6115 ()Z
      // 067: goto 071
      // 06a: checkcast net/minecraft/class_151
      // 06d: invokestatic org/rusherhack/client/impl/Module_CC6D98.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 070: athrow
      // 071: aload 4
      // 073: ifnull 0a3
      // 076: ifne 084
      // 079: goto 083
      // 07c: checkcast net/minecraft/class_151
      // 07f: invokestatic org/rusherhack/client/impl/Module_CC6D98.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 082: athrow
      // 083: return
      // 084: aload 1
      // 085: aload 4
      // 087: ifnull 258
      // 08a: checkcast org/rusherhack/client/impl/Module_CC6D98
      // 08d: getfield org/rusherhack/client/impl/Module_CC6D98.Ǔ Lorg/rusherhack/core/setting/EnumSetting;
      // 090: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 093: checkcast org/rusherhack/client/impl/C_0292
      // 096: invokestatic org/rusherhack/client/impl/C_0292.ordinal ()I
      // 099: goto 0a3
      // 09c: checkcast net/minecraft/class_151
      // 09f: invokestatic org/rusherhack/client/impl/Module_CC6D98.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0a2: athrow
      // 0a3: tableswitch 436 0 2 25 150 405
      // 0bc: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0bf: bipush 0
      // 0c0: ifne 235
      // 0c3: checkcast net/minecraft/class_310
      // 0c6: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0c9: invokestatic net/minecraft/class_746.method_6048 ()I
      // 0cc: bipush 2
      // 0cd: bipush 1
      // 0ce: dup
      // 0cf: pop2
      // 0d0: aload 4
      // 0d2: ifnull 106
      // 0d5: goto 0df
      // 0d8: checkcast net/minecraft/class_151
      // 0db: invokestatic org/rusherhack/client/impl/Module_CC6D98.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0de: athrow
      // 0df: if_icmple 138
      // 0e2: goto 0ec
      // 0e5: checkcast net/minecraft/class_151
      // 0e8: invokestatic org/rusherhack/client/impl/Module_CC6D98.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0eb: athrow
      // 0ec: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0ef: checkcast net/minecraft/class_310
      // 0f2: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0f5: invokestatic net/minecraft/class_746.method_6048 ()I
      // 0f8: bipush 3
      // 0f9: bipush 1
      // 0fa: dup
      // 0fb: pop2
      // 0fc: goto 106
      // 0ff: checkcast net/minecraft/class_151
      // 102: invokestatic org/rusherhack/client/impl/Module_CC6D98.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 105: athrow
      // 106: irem
      // 107: aload 4
      // 109: ifnull 135
      // 10c: ifeq 138
      // 10f: goto 119
      // 112: checkcast net/minecraft/class_151
      // 115: invokestatic org/rusherhack/client/impl/Module_CC6D98.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 118: athrow
      // 119: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 11c: checkcast net/minecraft/class_310
      // 11f: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 122: invokestatic net/minecraft/class_746.method_6048 ()I
      // 125: bipush 7
      // 127: bipush 1
      // 128: dup
      // 129: pop2
      // 12a: irem
      // 12b: goto 135
      // 12e: checkcast net/minecraft/class_151
      // 131: invokestatic org/rusherhack/client/impl/Module_CC6D98.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 134: athrow
      // 135: ifne 257
      // 138: return
      // 139: getstatic org/rusherhack/client/impl/Rusherhack$135.ÿ [I
      // 13c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 13f: checkcast net/minecraft/class_310
      // 142: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 145: invokestatic net/minecraft/class_746.method_6058 ()Lnet/minecraft/class_1268;
      // 148: invokestatic net/minecraft/class_1268.ordinal ()I
      // 14b: iaload
      // 14c: lookupswitch 230 2 1 28 2 155
      // 168: getstatic net/minecraft/class_1268.field_5810 Lnet/minecraft/class_1268;
      // 16b: goto 175
      // 16e: checkcast net/minecraft/class_151
      // 171: invokestatic org/rusherhack/client/impl/Module_CC6D98.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 174: athrow
      // 175: bipush 0
      // 176: ifne 1e4
      // 179: astore 0
      // 17a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 17d: checkcast net/minecraft/class_310
      // 180: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 183: aload 4
      // 185: ifnull 1bb
      // 188: aload 0
      // 189: checkcast net/minecraft/class_1268
      // 18c: invokestatic net/minecraft/class_746.method_5998 (Lnet/minecraft/class_1268;)Lnet/minecraft/class_1799;
      // 18f: aconst_null
      // 190: astore 10
      // 192: checkcast net/minecraft/class_1799
      // 195: aload 10
      // 197: checkcast net/minecraft/class_239
      // 19a: invokestatic org/rusherhack/client/GlobalsImpl7.EventImpl8 (Lnet/minecraft/class_1799;Lnet/minecraft/class_239;)Z
      // 19d: ifeq 1b2
      // 1a0: goto 1aa
      // 1a3: checkcast net/minecraft/class_151
      // 1a6: invokestatic org/rusherhack/client/impl/Module_CC6D98.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1a9: athrow
      // 1aa: return
      // 1ab: checkcast net/minecraft/class_151
      // 1ae: invokestatic org/rusherhack/client/impl/Module_CC6D98.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1b1: athrow
      // 1b2: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1b5: checkcast net/minecraft/class_310
      // 1b8: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 1bb: checkcast net/minecraft/class_746
      // 1be: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 1c1: new net/minecraft/class_2886
      // 1c4: dup
      // 1c5: aload 0
      // 1c6: bipush 2
      // 1c7: bipush 5
      // 1c8: iand
      // 1c9: bipush 1
      // 1ca: dup
      // 1cb: pop2
      // 1cc: invokestatic org/rusherhack/client/api/RusherHackAPI.getServerState ()Lorg/rusherhack/client/api/system/IServerState;
      // 1cf: invokestatic org/rusherhack/client/api/system/IServerState.getPlayerYaw ()F
      // 1d2: invokestatic org/rusherhack/client/api/RusherHackAPI.getServerState ()Lorg/rusherhack/client/api/system/IServerState;
      // 1d5: invokestatic org/rusherhack/client/api/system/IServerState.getPlayerPitch ()F
      // 1d8: invokespecial net/minecraft/class_2886.<init> (Lnet/minecraft/class_1268;IFF)V
      // 1db: checkcast net/minecraft/class_2596
      // 1de: invokestatic net/minecraft/class_634.method_52787 (Lnet/minecraft/class_2596;)V
      // 1e1: goto 257
      // 1e4: goto 175
      // 1e7: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1ea: checkcast net/minecraft/class_310
      // 1ed: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 1f0: checkcast net/minecraft/class_746
      // 1f3: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 1f6: new net/minecraft/class_2868
      // 1f9: dup
      // 1fa: invokestatic org/rusherhack/client/api/utils/InventoryUtils.getSelectedHotbarSlot ()I
      // 1fd: bipush 8
      // 1ff: bipush 1
      // 200: dup
      // 201: pop2
      // 202: irem
      // 203: bipush 2
      // 204: bipush 3
      // 205: ixor
      // 206: dup
      // 207: dup
      // 208: pop2
      // 209: iadd
      // 20a: invokespecial net/minecraft/class_2868.<init> (I)V
      // 20d: checkcast net/minecraft/class_2596
      // 210: invokestatic net/minecraft/class_634.method_52787 (Lnet/minecraft/class_2596;)V
      // 213: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 216: checkcast net/minecraft/class_310
      // 219: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 21c: checkcast net/minecraft/class_746
      // 21f: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 222: new net/minecraft/class_2868
      // 225: dup
      // 226: invokestatic org/rusherhack/client/api/utils/InventoryUtils.getSelectedHotbarSlot ()I
      // 229: invokespecial net/minecraft/class_2868.<init> (I)V
      // 22c: checkcast net/minecraft/class_2596
      // 22f: invokestatic net/minecraft/class_634.method_52787 (Lnet/minecraft/class_2596;)V
      // 232: goto 257
      // 235: goto 0bf
      // 238: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 23b: checkcast net/minecraft/class_310
      // 23e: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 241: checkcast net/minecraft/class_746
      // 244: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 247: new net/minecraft/class_2868
      // 24a: dup
      // 24b: invokestatic org/rusherhack/client/api/utils/InventoryUtils.getSelectedHotbarSlot ()I
      // 24e: invokespecial net/minecraft/class_2868.<init> (I)V
      // 251: checkcast net/minecraft/class_2596
      // 254: invokestatic net/minecraft/class_634.method_52787 (Lnet/minecraft/class_2596;)V
      // 257: aload 1
      // 258: bipush 3
      // 259: bipush 1
      // 25a: ishr
      // 25b: dup
      // 25c: dup
      // 25d: pop2
      // 25e: istore 11
      // 260: checkcast org/rusherhack/client/impl/Module_CC6D98
      // 263: iload 11
      // 265: putfield org/rusherhack/client/impl/Module_CC6D98.Module_EE8105 Z
      // 268: return
   }

   @Subscribe
   private void Ö(org.rusherhack.client.impl.events.game.EventImpl var1) {
      Setting[] var4 = Ű.Ã();
      org.rusherhack.client.impl.events.game.EventImpl var5 = var1;
      Module_CC6D98 var6 = this;
      Boolean var10001 = (Boolean)Setting.getValue();
      Object var10002 = Boolean.booleanValue();
      if (var4 != null) {
         if (var10002 == 0) {
            return;
         }

         var10002 = var6.Ǜ;
         Boolean var10003 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      label40: {
         if (var4 != null) {
            if (var10002 == 0) {
               return;
            }

            var10002 = var5;
            if (var4 == null) {
               break label40;
            }

            org.rusherhack.client.impl.events.game.EventImpl.ҭ().equals(class_2246.field_10114);
         }

         if (var10002 == 0) {
            return;
         }
      }

      org.rusherhack.client.impl.events.game.EventImpl.Ǐ(1.0F);
   }

   public boolean C_01B2() {
      Setting[] var3 = Ű.Ã();
      if (ToggleableModule.isToggled() && this.Module_EE8105) {
         int var4 = 2 ^ 3;
         return true ^ true;
      } else {
         boolean var10003 = true;
         return false;
      }
   }

   @Subscribe
   private void GlobalsImpl15(EventImpl11 var1) {
      Setting[] var4 = Ű.Ã();
      EventImpl11 var6 = var1;
      Module_CC6D98 var7 = this;
      Boolean var10001 = (Boolean)Setting.getValue();
      BooleanSetting var10002 = Boolean.booleanValue();
      if (var4 != null) {
         if (var10002 == false) {
            return;
         }

         var10002 = var7.C_0450;
         Boolean var10003 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      EventImpl11 var10;
      label110: {
         label117: {
            label107:
            if (var4 != null) {
               if (var10002 != false) {
                  var10 = EventImpl11.Module_B413A4() instanceof class_2386;
                  if (var4 == null) {
                     break label110;
                  }

                  if (var10 != false) {
                     break label117;
                  }

                  var10 = var6;
                  boolean var10004 = EventImpl11.Module_B413A4().equals(class_2246.field_10225);
                  if (var4 == null) {
                     break label110;
                  }

                  if (var10004) {
                     break label117;
                  }

                  boolean var10005 = EventImpl11.Module_B413A4().equals(class_2246.field_10110);
                  if (var4 == null) {
                     break label110;
                  }

                  if (var10005) {
                     break label117;
                  }

                  boolean var10006 = EventImpl11.Module_B413A4().equals(class_2246.field_10384);
                  if (var4 == null) {
                     break label107;
                  }

                  if (var10006) {
                     break label117;
                  }
               }

               boolean var9 = false;
            }

            var10 = true;
            boolean var12 = true;
            break label110;
         }

         var10 = true;
         boolean var15 = true;
      }

      EventImpl11 var5 = var10;
      var10 = var5;
      if (var4 != null) {
         if (var5 != false) {
            EventImpl11.C_0121(0.6F);
            return;
         }

         var10 = var7.ResizeableWindowImpl3;
         Boolean var13 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      label84: {
         label83:
         if (var4 != null) {
            if (var10 != 0) {
               var10 = var6;
               boolean var14 = EventImpl11.Module_B413A4().equals(class_2246.field_10030);
               if (var4 == null) {
                  break label83;
               }

               if (var14) {
                  int var17 = 3 & 5;
                  break label84;
               }
            }

            var10 = false;
         }

         boolean var16 = true;
      }

      var5 = var10;
      if (var5 != 0) {
         EventImpl11.C_0121(0.6F);
      }
   }

   public Module_CC6D98() {
      super(
         PlayerMessage.$("&.;-\u00076"),
         Version.$("*\b\u0015\u0002\u000e\b\u000bM\u0011\u0019\u001d\u0000X\u001e\u0014\u0002\u000fM\u001c\u0002\u000f\u0003"),
         ModuleCategory.MOVEMENT
      );
      String var10011 = Version.$("$\f\b\u0015\u001e");
      int var10014 = 4 ^ 5;
      this.ӈ = new BooleanSetting(var10011, true ^ true);
      String var10010 = PlayerMessage.$("*-\u0007\"\u00032");
      int var10013 = 3 >> 1;
      this.Module_B6AF48 = new BooleanSetting(var10010, Boolean.valueOf((3 >> 1 != 0)));
      String var10009 = Version.$("$\u001b\b");
      int var18 = 3 & 4;
      boolean var10012 = true;
      this.C_0450 = new BooleanSetting(var10009, Boolean.valueOf((var18 != 0)));
      String var10008 = PlayerMessage.$("?$\n2");
      int var20 = 3 >> 1;
      this.Rusherhack$13 = new BooleanSetting(var10008, Boolean.valueOf((3 >> 1 != 0)));
      String var10007 = Version.$("+\u0002\r\u0001+\f\u0016\t");
      int var15 = 2 & 5;
      boolean var19 = true;
      this.Ǜ = new BooleanSetting(var10007, Boolean.valueOf((var15 != 0)));
      String var10006 = PlayerMessage.$("\u0012\u0004(\u0005$*-\u0007\"\u00032");
      int var14 = 3 >> 2;
      boolean var17 = true;
      this.ResizeableWindowImpl3 = new BooleanSetting(var10006, Boolean.valueOf((var14 != 0)));
      String var10005 = Version.$(">\u0016\b\u0019\u0006");
      int var9 = 3 & 4;
      boolean var16 = true;
      this.Rusherhack$98 = new BooleanSetting(var10005, Boolean.valueOf((var9 != 0)));
      Rusherhack$138 = this;
      int var10003 = 1;
      Setting[] var10001 = new Setting[4];
      var10003 = true;
      var10003 = 3 & 4;
      boolean var5 = true;
      var10001[var10003] = this.C_0450;
      int var6 = 5 >> 2;
      var10001[5 >> 2] = this.Rusherhack$13;
      boolean var7 = true;
      var10001[2] = this.Ǜ;
      boolean var8 = true;
      var10001[3] = this.ResizeableWindowImpl3;
      Setting.addSubSettings(var10001);
      int var10004 = 1;
      Setting[] var10002 = new Setting[4];
      var10004 = true;
      var10004 = 3 & 4;
      boolean var10 = true;
      var10002[var10004] = this.Ǔ;
      int var11 = 3 >> 1;
      var10002[3 >> 1] = this.ӈ;
      boolean var12 = true;
      var10002[2] = this.Module_B6AF48;
      boolean var13 = true;
      var10002[3] = this.Rusherhack$98;
      Module.registerSettings(var10002);
   }

   private List<class_2338> HudManagerImpl() {
      Setting[] var10000 = Ű.Ã();
      ArrayList var4 = new ArrayList();
      Setting[] var3 = var10000;
      class_238 var8;
      class_2338.method_10094(
         class_3532.method_15357((var8 = class_746.method_5829()).field_1323 - 1.0),
         class_3532.method_15357(var8.field_1322 - 1.0),
         class_3532.method_15357(var8.field_1321 - 1.0),
         class_3532.method_15357(var8.field_1320 + 1.0),
         class_3532.method_15357(var8.field_1325 + 1.0),
         class_3532.method_15357(var8.field_1324 + 1.0)
      );
      Iterator var9 = Iterable.iterator();

      while (Iterator.hasNext()) {
         class_2338 var6 = (class_2338)Iterator.next();
         class_746.method_5829();
         class_2338 var10006 = class_238.method_994(new class_238(var6));
         if (var3 != null) {
            if (var10006 == 0) {
               continue;
            }

            var10006 = var6;
            class_2338.method_10264();
         }

         int var10007 = WorldUtils.getMaxY();

         while (var10006 <= var10007) {
            var10006 = var6;
            var10007 = class_2338.method_10264();
            int var10008 = WorldUtils.getMinY();
            if (var3 != null) {
               if (var10007 < var10008) {
                  break;
               }

               class_638.method_8320(var6);
               class_2248 var7;
               boolean var10009 = (var7 = class_2680.method_26204()) instanceof class_5635;
               if (var3 != null) {
                  if (!var10009) {
                     var10009 = var7 instanceof class_3830;
                     if (var3 == null) {
                        break;
                     }

                     if (!var10009) {
                        var10009 = var7 instanceof class_2560;
                        if (var3 == null) {
                           break;
                        }

                        if (!var10009) {
                           break;
                        }
                     }
                  }

                  List.add(class_2338.method_10062());
               }
               break;
            }
         }
      }

      return var4;
   }

   @Override
   public String getMetadata() {
      return EnumSetting.getDisplayValue();
   }

   public boolean JsonConfigurationImpl2() {
      Setting[] var3 = Ű.Ã();
      boolean var10001 = ToggleableModule.isToggled();
      if (var3 != null) {
         if (var10001) {
            BooleanSetting var5 = this.Rusherhack$98;
            Boolean var10002 = (Boolean)Setting.getValue();
            boolean var10003 = Boolean.booleanValue();
            if (var3 == null) {
               return (boolean)var5;
            }

            if (var10003) {
               int var10005 = 5 >> 2;
               return (5 >> 2 != 0);
            }
         }

         var10001 = false;
         boolean var4 = true;
      }

      return var10001;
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
