package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1268;
import net.minecraft.class_151;
import net.minecraft.class_1723;
import net.minecraft.class_1735;
import net.minecraft.class_1747;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2190;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_259;
import net.minecraft.class_2596;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_2708;
import net.minecraft.class_3965;
import net.minecraft.class_634;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_2828.class_2829;
import net.minecraft.class_2828.class_2831;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.feature.command.arg.PlayerReference;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.InventoryUtils;
import org.rusherhack.core.command.exceptions.CommandException;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.notification.NotificationType;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;

public final class Module_B604C7 extends ToggleableModule {
   private final EnumSetting<C_022E> Ķ;
   private long Module_6E2431;
   private final BooleanSetting ShortListHudElementImpl6;
   private final BooleanSetting Render$25;
   private boolean ր;
   private final BooleanSetting Render$18;
   private final BooleanSetting L;
   private final BooleanSetting ӝ;
   private final BooleanSetting C_053F;
   private class_2338 Ϡ;
   private final BooleanSetting Rusherhack$52;
   private static final long a = 139981256784454L;
   private static final Map e = new HashMap(13);
   private static final long j;

   @Override
   public void onDisable() {
      int var10001 = 3 >> 2;
      boolean var10003 = true;
      int var7 = var10001;
      this.ր = (var7 != 0);
   }

   @Subscribe
   private void CommandImpl8(EventPacket$Receive var1) {
      if (EventPacket.getPacket() instanceof class_2708) {
         ToggleableModule.toggle();
      }
   }

   @Subscribe
   private void Պ(EventUpdate var1) {
      String[] var4 = Ɛ.C_02B0();
      Module_B604C7 var5 = this;
      long var19;
      IFeature var10000 = (var19 = System.currentTimeMillis() - var5.Module_6E2431 - j) == 0L ? 0 : (var19 < 0L ? -1 : 1);
      if (var4 != null) {
         if (var10000 >= 0) {
            NotificationType var18 = NotificationType.ERROR;
            String var11 = CommandException.$("n{Ww^2UgN3");
            Module.sendNotification(var18, var11);
            ToggleableModule.toggle();
            return;
         }

         var10000 = var5.Ķ;
         C_022E var10001 = (C_022E)Setting.getValue();
         C_022E.equals(C_022E.NORMAL);
      }

      if (var4 != null) {
         if (var10000 == false) {
            return;
         }

         var10000 = var5;
         C_0478();
      }

      IFeature var17 = var10000;
      boolean var10003 = true;
      if (var10000 == -1) {
         NotificationType var10002 = NotificationType.INFO;
         String var12 = PlayerReference.$(
            "3\t\u001fF\u000e\tJ\b\u0005\u0012J\u000e\u000b\u0010\u000fF\u000b\b\u0013F\b\n\u0005\u0005\u0001\u0015J\u000f\u0004F\u0013\t\u001f\u0014J\u000e\u0005\u0012\b\u0007\u0018G"
         );
         Module.sendNotification(var10002, var12);
         ToggleableModule.toggle();
      } else {
         class_1723.method_7611((int)var17);
         class_1735.method_7677();
         class_1792 var6;
         if (var4 != null && !((var6 = class_1799.method_7909()) instanceof class_1747)) {
            class_265 var16 = class_259.method_1077();
         } else {
            class_1747.method_7711();
            class_2248.method_9564();
            class_2338 var13 = var5.Ϡ;
            class_265 var15 = class_2680.method_26220(Globals.mc.field_1687, var13);
         }

         class_638 var10007;
         var10007 = class_265.method_1110();
         label64:
         if (var4 != null) {
            if (var10007 == false) {
               var10007 = Globals.mc.field_1687;
               class_265.method_1107();
               boolean var10010 = class_638.method_18026(class_238.method_996(var5.Ϡ));
               if (var4 == null) {
                  break label64;
               }

               if (!var10010) {
                  return;
               }
            }

            var10007 = var5.ր;
         }

         Object var10008 = var10007;
         if (var4 != null) {
            if (var10007 == false) {
               int var14 = 5 >> 2;
               var5.ր = (var14 != 0);
               return;
            }

            var10008 = var17;
         }

         int var10009 = 3 ^ 3;
         boolean var10011 = true;
         Ƣ((int)var10008, (var10009 != 0));
      }
   }

   private class_243 Rusherhack$84() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IllegalStateException: Invalid switch case set: [[const(0)], [const(1)], [const(2)], [const(3)], [null]] for selector of type --null--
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
      // 003: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 006: checkcast net/minecraft/class_310
      // 009: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 00c: invokestatic net/minecraft/class_746.method_73189 ()Lnet/minecraft/class_243;
      // 00f: astore 4
      // 011: invokestatic org/rusherhack/client/impl/Ɛ.C_02B0 ()[Ljava/lang/String;
      // 014: bipush 5
      // 015: bipush 3
      // 016: ishr
      // 017: bipush 1
      // 018: dup
      // 019: pop2
      // 01a: istore 5
      // 01c: aload 4
      // 01e: dconst_1
      // 01f: dconst_0
      // 020: dup2_x2
      // 021: invokestatic net/minecraft/class_243.method_1031 (DDD)Lnet/minecraft/class_243;
      // 024: astore 0
      // 025: astore 3
      // 026: iload 5
      // 028: tableswitch 98 0 3 32 52 68 87
      // 048: aload 4
      // 04a: bipush 0
      // 04b: ifne 07c
      // 04e: ldc2_w 2.5
      // 051: dconst_0
      // 052: dup2
      // 053: invokestatic net/minecraft/class_243.method_1031 (DDD)Lnet/minecraft/class_243;
      // 056: astore 0
      // 057: iload 5
      // 059: goto 08c
      // 05c: aload 4
      // 05e: ldc2_w -2.5
      // 061: dconst_0
      // 062: dup2
      // 063: invokestatic net/minecraft/class_243.method_1031 (DDD)Lnet/minecraft/class_243;
      // 066: astore 0
      // 067: iload 5
      // 069: goto 08c
      // 06c: aload 4
      // 06e: dconst_0
      // 06f: dup2
      // 070: ldc2_w 2.5
      // 073: invokestatic net/minecraft/class_243.method_1031 (DDD)Lnet/minecraft/class_243;
      // 076: astore 0
      // 077: iload 5
      // 079: goto 08c
      // 07c: goto 04a
      // 07f: aload 4
      // 081: dconst_0
      // 082: dup2
      // 083: ldc2_w -2.5
      // 086: invokestatic net/minecraft/class_243.method_1031 (DDD)Lnet/minecraft/class_243;
      // 089: astore 0
      // 08a: iload 5
      // 08c: bipush 3
      // 08d: bipush 1
      // 08e: dup
      // 08f: pop2
      // 090: if_icmpne 09c
      // 093: aload 0
      // 094: areturn
      // 095: checkcast net/minecraft/class_151
      // 098: invokestatic org/rusherhack/client/impl/Module_B604C7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 09b: athrow
      // 09c: iinc 5 1
      // 09f: aload 0
      // 0a0: checkcast net/minecraft/class_243
      // 0a3: invokestatic org/rusherhack/client/api/utils/WorldUtils.getBlockPos (Lnet/minecraft/class_243;)Lnet/minecraft/class_2338;
      // 0a6: invokestatic net/minecraft/class_2338.method_10084 ()Lnet/minecraft/class_2338;
      // 0a9: dup
      // 0aa: astore 7
      // 0ac: invokestatic net/minecraft/class_2338.method_10084 ()Lnet/minecraft/class_2338;
      // 0af: astore 8
      // 0b1: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0b4: checkcast net/minecraft/class_310
      // 0b7: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 0ba: aload 7
      // 0bc: checkcast net/minecraft/class_2338
      // 0bf: invokestatic net/minecraft/class_638.method_8320 (Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;
      // 0c2: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0c5: checkcast net/minecraft/class_310
      // 0c8: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 0cb: aload 7
      // 0cd: astore 13
      // 0cf: checkcast net/minecraft/class_1922
      // 0d2: aload 13
      // 0d4: checkcast net/minecraft/class_2338
      // 0d7: invokestatic net/minecraft/class_2680.method_26234 (Lnet/minecraft/class_1922;Lnet/minecraft/class_2338;)Z
      // 0da: aload 3
      // 0db: ifnull 114
      // 0de: ifne 026
      // 0e1: goto 0eb
      // 0e4: checkcast net/minecraft/class_151
      // 0e7: invokestatic org/rusherhack/client/impl/Module_B604C7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ea: athrow
      // 0eb: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0ee: checkcast net/minecraft/class_310
      // 0f1: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 0f4: aload 8
      // 0f6: checkcast net/minecraft/class_2338
      // 0f9: invokestatic net/minecraft/class_638.method_8320 (Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;
      // 0fc: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0ff: checkcast net/minecraft/class_310
      // 102: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 105: aload 8
      // 107: astore 14
      // 109: checkcast net/minecraft/class_1922
      // 10c: aload 14
      // 10e: checkcast net/minecraft/class_2338
      // 111: invokestatic net/minecraft/class_2680.method_26234 (Lnet/minecraft/class_1922;Lnet/minecraft/class_2338;)Z
      // 114: ifne 026
      // 117: aload 0
      // 118: aload 3
      // 119: ifnull 04a
      // 11c: areturn
   }

   public Module_B604C7() {
      int var10002 = 3 >> 2;
      int var10004 = 5 >> 3;
      super(
         CommandException.$("A_~\\PV}Yy"),
         PlayerReference.$("-\n\u0003\u0012\t\u000e\u000f\u0015J\u001f\u0005\u0013J\u000f\u0004\u0015\u0003\u0002\u000fF\u0005\u0000J\u0007J\u0004\u0006\t\t\r"),
         ModuleCategory.WORLD
      );
      this.Ķ = new EnumSetting<>(CommandException.$("w}^w"), C_022E.INSTANT);
      String var10016 = PlayerReference.$("/\u0004\u0015\u0003\u0002\u000f%\u0002\u0003\t\r");
      int var10019 = 2 ^ 3;
      this.ӝ = new BooleanSetting(var10016, true ^ true);
      String var10015 = CommandException.$("h}NsNw");
      int var10018 = 3 >> 1;
      this.L = new BooleanSetting(var10015, Boolean.valueOf((3 >> 1 != 0)));
      String var10014 = PlayerReference.$(")\u0003\u0004\u0012\u000f\u0014");
      int var26 = 3 & 4;
      boolean var10017 = true;
      this.Rusherhack$52 = new BooleanSetting(var10014, Boolean.valueOf((var26 != 0)));
      String var10013 = CommandException.$("u|Vk");
      int var28 = 2 ^ 3;
      this.Render$25 = new BooleanSetting(var10013, true ^ true);
      String var10012 = PlayerReference.$("%\u0004\u0019\u000f\u000e\u000f\u000b\b");
      int var27 = 3 >> 1;
      this.C_053F = new BooleanSetting(var10012, Boolean.valueOf((3 >> 1 != 0)));
      String var10011 = CommandException.$("WTv_`yz_aNa");
      int var25 = 5 >> 2;
      this.Render$18 = new BooleanSetting(var10011, Boolean.valueOf((5 >> 2 != 0)));
      String var10010 = PlayerReference.$("9\r\u001f\n\u0006\u0015");
      int var24 = 4 ^ 5;
      this.ShortListHudElementImpl6 = new BooleanSetting(var10010, true ^ true);
      long var7 = System.currentTimeMillis();
      this.Module_6E2431 = var7;
      class_2338 var9 = class_2338.field_10980;
      this.Ϡ = var9;
      int var10006 = 1;
      int var10 = var10004;
      this.ր = (var10 != 0);
      int var12 = 1;
      Module.setNotify((var10002 != 0));
      var12 = true;
      Setting[] var11 = new Setting[3];
      var12 = true;
      var12 = 2 & 5;
      var10006 = true;
      var11[var12] = this.C_053F;
      var10006 = 2 ^ 3;
      var11[2 ^ 3] = this.Render$18;
      boolean var20 = true;
      var11[2] = this.ShortListHudElementImpl6;
      Setting.addSubSettings(var11);
      int var10005 = 1;
      Setting[] var10003 = new Setting[4];
      var10005 = true;
      var10005 = 2 & 5;
      int var10007 = 1;
      var10003[var10005] = this.ӝ;
      var10007 = 5 >> 2;
      var10003[5 >> 2] = this.L;
      boolean var22 = true;
      var10003[2] = this.Rusherhack$52;
      var22 = true;
      var10003[3] = this.Render$25;
      Module.registerSettings(var10003);
   }

   private void Ƣ(int var1, boolean var2) {
      String[] var5 = Ɛ.C_02B0();
      int var15 = var1;
      Module_B604C7 var18 = this;
      boolean var10003 = true;
      class_1268 var6 = var15 < 45 ? class_1268.field_5808 : class_1268.field_5810;
      int var7 = InventoryUtils.getSelectedHotbarSlot();
      if (var6 == class_1268.field_5808) {
         var10003 = true;
         InventoryUtils.setHotbarSlot(var15 - 36);
      }

      label36: {
         BooleanSetting var19 = (BooleanSetting)var2;
         if (var5 != null) {
            if (var2 != false || var5 == null) {
               break label36;
            }

            var19 = var18.L;
            Boolean var10001 = (Boolean)Setting.getValue();
            Boolean.booleanValue();
         }

         if (var19 != false) {
            new class_2831();
            class_746 var22 = Globals.mc.field_1724;
            this(90.0F, (float)Globals.mc.field_1724, class_746.method_24828(), Globals.mc.field_1724.field_5976);
            class_634.method_52787((class_2596<?>)var22);
         }
      }

      class_2338 var16 = class_2338.method_10074();
      class_2350 var12 = class_2350.field_11036;
      class_243 var23 = org.rusherhack.client.GlobalsImpl11.RusherhackImpl11(var16, var12);
      int var10006 = 2 & 5;
      boolean var10008 = true;
      class_3965 var20 = new class_3965(var23, class_2350.field_11036, var16, (var10006 != 0));
      int var13 = 3 >> 1;
      class_1268 var14 = var6;
      org.rusherhack.client.GlobalsImpl7.Rusherhack$53(var20, var14, (var13 != 0));
      InventoryUtils.setHotbarSlot(var7);
      class_243 var17 = Rusherhack$84();
      int var10009 = 3 ^ 3;
      boolean var10011 = true;
      class_634.method_52787(new class_2829(var17.field_1352, var17.field_1351, var17.field_1350, (var10009 != 0), Globals.mc.field_1724.field_5976));
   }

   @Override
   public void onEnable() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: invalid constant type: Ljava/lang/Object; with value 0
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ConstExprent.toJava(ConstExprent.java:368)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:169)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:865)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SequenceStatement.toJava(SequenceStatement.java:107)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:865)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.IfStatement.toJava(IfStatement.java:258)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.RootStatement.toJava(RootStatement.java:36)
      //   at org.jetbrains.java.decompiler.main.ClassWriter.writeMethod(ClassWriter.java:1355)
      //
      // Bytecode:
      // 000: invokestatic org/rusherhack/client/impl/Ɛ.C_02B0 ()[Ljava/lang/String;
      // 003: astore 3
      // 004: aload 0
      // 005: astore 4
      // 007: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 00a: checkcast net/minecraft/class_310
      // 00d: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 010: aload 3
      // 011: ifnull 037
      // 014: ifnonnull 02e
      // 017: goto 021
      // 01a: checkcast net/minecraft/class_151
      // 01d: invokestatic org/rusherhack/client/impl/Module_B604C7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 020: athrow
      // 021: aload 4
      // 023: invokestatic org/rusherhack/client/api/feature/module/ToggleableModule.toggle ()V
      // 026: return
      // 027: checkcast net/minecraft/class_151
      // 02a: invokestatic org/rusherhack/client/impl/Module_B604C7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 02d: athrow
      // 02e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 031: checkcast net/minecraft/class_310
      // 034: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 037: invokestatic net/minecraft/class_746.method_24515 ()Lnet/minecraft/class_2338;
      // 03a: invokestatic net/minecraft/class_2338.method_25503 ()Lnet/minecraft/class_2338$class_2339;
      // 03d: astore 0
      // 03e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 041: checkcast net/minecraft/class_310
      // 044: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 047: invokestatic net/minecraft/class_746.method_23318 ()D
      // 04a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 04d: checkcast net/minecraft/class_310
      // 050: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 053: invokestatic net/minecraft/class_746.method_23318 ()D
      // 056: invokestatic java/lang/Math.floor (D)D
      // 059: dsub
      // 05a: invokestatic java/lang/Math.abs (D)D
      // 05d: ldc2_w 0.2
      // 060: dcmpl
      // 061: aload 3
      // 062: ifnull 096
      // 065: ifle 077
      // 068: goto 072
      // 06b: checkcast net/minecraft/class_151
      // 06e: invokestatic org/rusherhack/client/impl/Module_B604C7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 071: athrow
      // 072: aload 0
      // 073: invokestatic net/minecraft/class_2338.method_10084 ()Lnet/minecraft/class_2338;
      // 076: astore 0
      // 077: aload 4
      // 079: dup
      // 07a: invokestatic java/lang/System.currentTimeMillis ()J
      // 07d: lstore 14
      // 07f: checkcast org/rusherhack/client/impl/Module_B604C7
      // 082: lload 14
      // 084: putfield org/rusherhack/client/impl/Module_B604C7.Module_6E2431 J
      // 087: checkcast org/rusherhack/client/impl/Module_B604C7
      // 08a: getfield org/rusherhack/client/impl/Module_B604C7.ӝ Lorg/rusherhack/core/setting/BooleanSetting;
      // 08d: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 090: checkcast java/lang/Boolean
      // 093: invokestatic java/lang/Boolean.booleanValue ()Z
      // 096: aload 3
      // 097: ifnull 116
      // 09a: ifeq 10a
      // 09d: goto 0a7
      // 0a0: checkcast net/minecraft/class_151
      // 0a3: invokestatic org/rusherhack/client/impl/Module_B604C7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0a6: athrow
      // 0a7: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0aa: checkcast net/minecraft/class_310
      // 0ad: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 0b0: aload 0
      // 0b1: checkcast net/minecraft/class_2338
      // 0b4: invokestatic net/minecraft/class_638.method_8320 (Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;
      // 0b7: invokestatic net/minecraft/class_2680.method_51367 ()Z
      // 0ba: aload 3
      // 0bb: ifnull 116
      // 0be: goto 0c8
      // 0c1: checkcast net/minecraft/class_151
      // 0c4: invokestatic org/rusherhack/client/impl/Module_B604C7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c7: athrow
      // 0c8: ifeq 10a
      // 0cb: goto 0d5
      // 0ce: checkcast net/minecraft/class_151
      // 0d1: invokestatic org/rusherhack/client/impl/Module_B604C7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d4: athrow
      // 0d5: getstatic org/rusherhack/core/notification/NotificationType.ERROR Lorg/rusherhack/core/notification/NotificationType;
      // 0d8: ldc_w "c}O2[`_2[~Hw[vC2S|I{^w\u001a}\\2[2X~UqQ3"
      // 0db: checkcast java/lang/String
      // 0de: invokestatic org/rusherhack/core/command/exceptions/CommandException.$ (Ljava/lang/String;)Ljava/lang/String;
      // 0e1: aload 4
      // 0e3: dup_x2
      // 0e4: dup_x2
      // 0e5: checkcast org/rusherhack/client/impl/Module_B604C7
      // 0e8: getfield org/rusherhack/client/impl/Module_B604C7.ӝ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0eb: invokevirtual java/lang/Object.hashCode ()I
      // 0ee: astore 16
      // 0f0: astore 17
      // 0f2: checkcast org/rusherhack/core/notification/NotificationType
      // 0f5: aload 17
      // 0f7: checkcast java/lang/String
      // 0fa: aload 16
      // 0fc: invokestatic org/rusherhack/client/api/feature/module/Module.sendNotification (Lorg/rusherhack/core/notification/NotificationType;Ljava/lang/String;I)V
      // 0ff: invokestatic org/rusherhack/client/api/feature/module/ToggleableModule.toggle ()V
      // 102: return
      // 103: checkcast net/minecraft/class_151
      // 106: invokestatic org/rusherhack/client/impl/Module_B604C7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 109: athrow
      // 10a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 10d: checkcast net/minecraft/class_310
      // 110: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 113: invokestatic net/minecraft/class_746.method_24828 ()Z
      // 116: aload 3
      // 117: ifnull 153
      // 11a: ifne 14e
      // 11d: goto 127
      // 120: checkcast net/minecraft/class_151
      // 123: invokestatic org/rusherhack/client/impl/Module_B604C7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 126: athrow
      // 127: aload 4
      // 129: dup
      // 12a: getstatic org/rusherhack/core/notification/NotificationType.ERROR Lorg/rusherhack/core/notification/NotificationType;
      // 12d: ldc_w "?\u0005\u0013J\u000b\u001f\u0015\u001eF\b\u0003J\t\u0004F\u001e\u000e\u000fF\r\u0014\u0005\u0013\u0004\u0002J\u0012\u0005F\u001e\t\r\u0001\u0006\u0003J\u0012\u0002\u000f\u0019G"
      // 130: checkcast java/lang/String
      // 133: invokestatic org/rusherhack/client/api/feature/command/arg/PlayerReference.$ (Ljava/lang/String;)Ljava/lang/String;
      // 136: astore 18
      // 138: checkcast org/rusherhack/core/notification/NotificationType
      // 13b: aload 18
      // 13d: checkcast java/lang/String
      // 140: invokestatic org/rusherhack/client/api/feature/module/Module.sendNotification (Lorg/rusherhack/core/notification/NotificationType;Ljava/lang/String;)V
      // 143: invokestatic org/rusherhack/client/api/feature/module/ToggleableModule.toggle ()V
      // 146: return
      // 147: checkcast net/minecraft/class_151
      // 14a: invokestatic org/rusherhack/client/impl/Module_B604C7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 14d: athrow
      // 14e: aload 4
      // 150: invokestatic org/rusherhack/client/impl/Module_B604C7.C_0478 ()I
      // 153: dup
      // 154: istore 5
      // 156: aload 3
      // 157: ifnull 1a3
      // 15a: bipush -1
      // 15b: bipush 1
      // 15c: dup
      // 15d: pop2
      // 15e: if_icmpne 192
      // 161: goto 16b
      // 164: checkcast net/minecraft/class_151
      // 167: invokestatic org/rusherhack/client/impl/Module_B604C7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 16a: athrow
      // 16b: aload 4
      // 16d: dup
      // 16e: getstatic org/rusherhack/core/notification/NotificationType.ERROR Lorg/rusherhack/core/notification/NotificationType;
      // 171: ldc_w "c}O2^}\u001a|Uf\u001az[d_2[|C2X~UqQa\u001a{T2C}O`\u001azUfXsH3"
      // 174: checkcast java/lang/String
      // 177: invokestatic org/rusherhack/core/command/exceptions/CommandException.$ (Ljava/lang/String;)Ljava/lang/String;
      // 17a: astore 19
      // 17c: checkcast org/rusherhack/core/notification/NotificationType
      // 17f: aload 19
      // 181: checkcast java/lang/String
      // 184: invokestatic org/rusherhack/client/api/feature/module/Module.sendNotification (Lorg/rusherhack/core/notification/NotificationType;Ljava/lang/String;)V
      // 187: invokestatic org/rusherhack/client/api/feature/module/ToggleableModule.toggle ()V
      // 18a: return
      // 18b: checkcast net/minecraft/class_151
      // 18e: invokestatic org/rusherhack/client/impl/Module_B604C7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 191: athrow
      // 192: aload 4
      // 194: checkcast org/rusherhack/client/impl/Module_B604C7
      // 197: getfield org/rusherhack/client/impl/Module_B604C7.Rusherhack$52 Lorg/rusherhack/core/setting/BooleanSetting;
      // 19a: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 19d: checkcast java/lang/Boolean
      // 1a0: invokestatic java/lang/Boolean.booleanValue ()Z
      // 1a3: aload 3
      // 1a4: ifnull 247
      // 1a7: ifeq 227
      // 1aa: goto 1b4
      // 1ad: checkcast net/minecraft/class_151
      // 1b0: invokestatic org/rusherhack/client/impl/Module_B604C7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1b3: athrow
      // 1b4: aload 0
      // 1b5: dup
      // 1b6: invokestatic net/minecraft/class_2338.method_10263 ()I
      // 1b9: i2d
      // 1ba: ldc2_w 0.5
      // 1bd: dadd
      // 1be: dstore 6
      // 1c0: invokestatic net/minecraft/class_2338.method_10260 ()I
      // 1c3: i2d
      // 1c4: ldc2_w 0.5
      // 1c7: dadd
      // 1c8: dstore 8
      // 1ca: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1cd: checkcast net/minecraft/class_310
      // 1d0: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 1d3: dload 6
      // 1d5: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1d8: checkcast net/minecraft/class_310
      // 1db: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 1de: invokestatic net/minecraft/class_746.method_23318 ()D
      // 1e1: dload 8
      // 1e3: invokestatic net/minecraft/class_746.method_5814 (DDD)V
      // 1e6: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1e9: checkcast net/minecraft/class_310
      // 1ec: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 1ef: checkcast net/minecraft/class_746
      // 1f2: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 1f5: new net/minecraft/class_2828$class_2829
      // 1f8: dup
      // 1f9: dload 6
      // 1fb: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1fe: checkcast net/minecraft/class_310
      // 201: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 204: invokestatic net/minecraft/class_746.method_23318 ()D
      // 207: dload 8
      // 209: bipush 4
      // 20a: bipush 5
      // 20b: ixor
      // 20c: dup
      // 20d: dup
      // 20e: pop2
      // 20f: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 212: checkcast net/minecraft/class_310
      // 215: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 218: checkcast net/minecraft/class_746
      // 21b: getfield net/minecraft/class_746.field_5976 Z
      // 21e: invokespecial net/minecraft/class_2828$class_2829.<init> (DDDZZ)V
      // 221: checkcast net/minecraft/class_2596
      // 224: invokestatic net/minecraft/class_634.method_52787 (Lnet/minecraft/class_2596;)V
      // 227: aload 4
      // 229: dup
      // 22a: aload 0
      // 22b: invokestatic net/minecraft/class_2338.method_10062 ()Lnet/minecraft/class_2338;
      // 22e: astore 20
      // 230: checkcast org/rusherhack/client/impl/Module_B604C7
      // 233: aload 20
      // 235: putfield org/rusherhack/client/impl/Module_B604C7.Ϡ Lnet/minecraft/class_2338;
      // 238: checkcast org/rusherhack/client/impl/Module_B604C7
      // 23b: getfield org/rusherhack/client/impl/Module_B604C7.Ķ Lorg/rusherhack/core/setting/EnumSetting;
      // 23e: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 241: checkcast org/rusherhack/client/impl/C_022E
      // 244: invokestatic org/rusherhack/client/impl/C_022E.ordinal ()I
      // 247: lookupswitch 713 2 0 25 1 70
      // 260: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 263: bipush 0
      // 264: ifne 28a
      // 267: checkcast net/minecraft/class_310
      // 26a: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 26d: invokestatic net/minecraft/class_746.method_6043 ()V
      // 270: aload 4
      // 272: bipush 5
      // 273: bipush 3
      // 274: ishr
      // 275: bipush 1
      // 276: dup
      // 277: pop2
      // 278: istore 21
      // 27a: checkcast org/rusherhack/client/impl/Module_B604C7
      // 27d: iload 21
      // 27f: putfield org/rusherhack/client/impl/Module_B604C7.ր Z
      // 282: return
      // 283: checkcast net/minecraft/class_151
      // 286: invokestatic org/rusherhack/client/impl/Module_B604C7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 289: athrow
      // 28a: goto 263
      // 28d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 290: checkcast net/minecraft/class_310
      // 293: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 296: checkcast net/minecraft/class_746
      // 299: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 29c: new net/minecraft/class_2828$class_2829
      // 29f: dup
      // 2a0: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2a3: checkcast net/minecraft/class_310
      // 2a6: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 2a9: invokestatic net/minecraft/class_746.method_23317 ()D
      // 2ac: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2af: checkcast net/minecraft/class_310
      // 2b2: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 2b5: invokestatic net/minecraft/class_746.method_23318 ()D
      // 2b8: ldc2_w 0.42
      // 2bb: dadd
      // 2bc: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2bf: checkcast net/minecraft/class_310
      // 2c2: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 2c5: invokestatic net/minecraft/class_746.method_23321 ()D
      // 2c8: bipush 3
      // 2c9: bipush 2
      // 2ca: ishr
      // 2cb: bipush 1
      // 2cc: dup
      // 2cd: pop2
      // 2ce: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2d1: checkcast net/minecraft/class_310
      // 2d4: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 2d7: checkcast net/minecraft/class_746
      // 2da: getfield net/minecraft/class_746.field_5976 Z
      // 2dd: invokespecial net/minecraft/class_2828$class_2829.<init> (DDDZZ)V
      // 2e0: checkcast net/minecraft/class_2596
      // 2e3: invokestatic net/minecraft/class_634.method_52787 (Lnet/minecraft/class_2596;)V
      // 2e6: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2e9: checkcast net/minecraft/class_310
      // 2ec: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 2ef: checkcast net/minecraft/class_746
      // 2f2: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 2f5: new net/minecraft/class_2828$class_2829
      // 2f8: dup
      // 2f9: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2fc: checkcast net/minecraft/class_310
      // 2ff: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 302: invokestatic net/minecraft/class_746.method_23317 ()D
      // 305: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 308: checkcast net/minecraft/class_310
      // 30b: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 30e: invokestatic net/minecraft/class_746.method_23318 ()D
      // 311: ldc2_w 0.753
      // 314: dadd
      // 315: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 318: checkcast net/minecraft/class_310
      // 31b: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 31e: invokestatic net/minecraft/class_746.method_23321 ()D
      // 321: bipush 5
      // 322: bipush 3
      // 323: ishr
      // 324: bipush 1
      // 325: dup
      // 326: pop2
      // 327: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 32a: checkcast net/minecraft/class_310
      // 32d: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 330: checkcast net/minecraft/class_746
      // 333: getfield net/minecraft/class_746.field_5976 Z
      // 336: invokespecial net/minecraft/class_2828$class_2829.<init> (DDDZZ)V
      // 339: checkcast net/minecraft/class_2596
      // 33c: invokestatic net/minecraft/class_634.method_52787 (Lnet/minecraft/class_2596;)V
      // 33f: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 342: checkcast net/minecraft/class_310
      // 345: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 348: checkcast net/minecraft/class_746
      // 34b: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 34e: new net/minecraft/class_2828$class_2829
      // 351: dup
      // 352: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 355: checkcast net/minecraft/class_310
      // 358: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 35b: invokestatic net/minecraft/class_746.method_23317 ()D
      // 35e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 361: checkcast net/minecraft/class_310
      // 364: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 367: invokestatic net/minecraft/class_746.method_23318 ()D
      // 36a: dconst_1
      // 36b: dadd
      // 36c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 36f: checkcast net/minecraft/class_310
      // 372: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 375: invokestatic net/minecraft/class_746.method_23321 ()D
      // 378: bipush 3
      // 379: bipush 2
      // 37a: ishr
      // 37b: bipush 1
      // 37c: dup
      // 37d: pop2
      // 37e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 381: checkcast net/minecraft/class_310
      // 384: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 387: checkcast net/minecraft/class_746
      // 38a: getfield net/minecraft/class_746.field_5976 Z
      // 38d: invokespecial net/minecraft/class_2828$class_2829.<init> (DDDZZ)V
      // 390: aload 3
      // 391: ifnull 48b
      // 394: checkcast net/minecraft/class_2596
      // 397: invokestatic net/minecraft/class_634.method_52787 (Lnet/minecraft/class_2596;)V
      // 39a: aload 4
      // 39c: checkcast org/rusherhack/client/impl/Module_B604C7
      // 39f: getfield org/rusherhack/client/impl/Module_B604C7.L Lorg/rusherhack/core/setting/BooleanSetting;
      // 3a2: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 3a5: checkcast java/lang/Boolean
      // 3a8: invokestatic java/lang/Boolean.booleanValue ()Z
      // 3ab: ifeq 42e
      // 3ae: goto 3b8
      // 3b1: checkcast net/minecraft/class_151
      // 3b4: invokestatic org/rusherhack/client/impl/Module_B604C7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3b7: athrow
      // 3b8: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 3bb: checkcast net/minecraft/class_310
      // 3be: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 3c1: checkcast net/minecraft/class_746
      // 3c4: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 3c7: new net/minecraft/class_2828$class_2830
      // 3ca: dup
      // 3cb: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 3ce: checkcast net/minecraft/class_310
      // 3d1: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 3d4: invokestatic net/minecraft/class_746.method_23317 ()D
      // 3d7: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 3da: checkcast net/minecraft/class_310
      // 3dd: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 3e0: invokestatic net/minecraft/class_746.method_23318 ()D
      // 3e3: ldc2_w 1.16
      // 3e6: dadd
      // 3e7: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 3ea: checkcast net/minecraft/class_310
      // 3ed: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 3f0: invokestatic net/minecraft/class_746.method_23321 ()D
      // 3f3: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 3f6: checkcast net/minecraft/class_310
      // 3f9: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 3fc: invokestatic net/minecraft/class_746.method_36454 ()F
      // 3ff: ldc_w 90.0
      // 402: bipush 3
      // 403: bipush 3
      // 404: ixor
      // 405: bipush 1
      // 406: dup
      // 407: pop2
      // 408: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 40b: checkcast net/minecraft/class_310
      // 40e: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 411: checkcast net/minecraft/class_746
      // 414: getfield net/minecraft/class_746.field_5976 Z
      // 417: invokespecial net/minecraft/class_2828$class_2830.<init> (DDDFFZZ)V
      // 41a: checkcast net/minecraft/class_2596
      // 41d: invokestatic net/minecraft/class_634.method_52787 (Lnet/minecraft/class_2596;)V
      // 420: aload 3
      // 421: ifnonnull 491
      // 424: goto 42e
      // 427: checkcast net/minecraft/class_151
      // 42a: invokestatic org/rusherhack/client/impl/Module_B604C7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 42d: athrow
      // 42e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 431: checkcast net/minecraft/class_310
      // 434: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 437: checkcast net/minecraft/class_746
      // 43a: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 43d: new net/minecraft/class_2828$class_2829
      // 440: dup
      // 441: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 444: checkcast net/minecraft/class_310
      // 447: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 44a: invokestatic net/minecraft/class_746.method_23317 ()D
      // 44d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 450: checkcast net/minecraft/class_310
      // 453: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 456: invokestatic net/minecraft/class_746.method_23318 ()D
      // 459: ldc2_w 1.16
      // 45c: dadd
      // 45d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 460: checkcast net/minecraft/class_310
      // 463: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 466: invokestatic net/minecraft/class_746.method_23321 ()D
      // 469: bipush 3
      // 46a: bipush 4
      // 46b: iand
      // 46c: bipush 1
      // 46d: dup
      // 46e: pop2
      // 46f: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 472: checkcast net/minecraft/class_310
      // 475: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 478: checkcast net/minecraft/class_746
      // 47b: getfield net/minecraft/class_746.field_5976 Z
      // 47e: invokespecial net/minecraft/class_2828$class_2829.<init> (DDDZZ)V
      // 481: goto 48b
      // 484: checkcast net/minecraft/class_151
      // 487: invokestatic org/rusherhack/client/impl/Module_B604C7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 48a: athrow
      // 48b: checkcast net/minecraft/class_2596
      // 48e: invokestatic net/minecraft/class_634.method_52787 (Lnet/minecraft/class_2596;)V
      // 491: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 494: checkcast net/minecraft/class_310
      // 497: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 49a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 49d: checkcast net/minecraft/class_310
      // 4a0: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 4a3: invokestatic net/minecraft/class_746.method_23317 ()D
      // 4a6: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 4a9: checkcast net/minecraft/class_310
      // 4ac: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 4af: invokestatic net/minecraft/class_746.method_23318 ()D
      // 4b2: ldc2_w 1.16
      // 4b5: dadd
      // 4b6: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 4b9: checkcast net/minecraft/class_310
      // 4bc: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 4bf: invokestatic net/minecraft/class_746.method_23321 ()D
      // 4c2: invokestatic net/minecraft/class_746.method_5814 (DDD)V
      // 4c5: iload 5
      // 4c7: aload 4
      // 4c9: dup_x1
      // 4ca: checkcast org/rusherhack/client/impl/Module_B604C7
      // 4cd: getfield org/rusherhack/client/impl/Module_B604C7.L Lorg/rusherhack/core/setting/BooleanSetting;
      // 4d0: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 4d3: checkcast java/lang/Boolean
      // 4d6: invokestatic java/lang/Boolean.booleanValue ()Z
      // 4d9: invokestatic org/rusherhack/client/impl/Module_B604C7.Ƣ (IZ)V
      // 4dc: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 4df: checkcast net/minecraft/class_310
      // 4e2: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 4e5: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 4e8: checkcast net/minecraft/class_310
      // 4eb: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 4ee: invokestatic net/minecraft/class_746.method_23317 ()D
      // 4f1: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 4f4: checkcast net/minecraft/class_310
      // 4f7: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 4fa: invokestatic net/minecraft/class_746.method_23318 ()D
      // 4fd: ldc2_w 1.16
      // 500: dsub
      // 501: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 504: checkcast net/minecraft/class_310
      // 507: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 50a: invokestatic net/minecraft/class_746.method_23321 ()D
      // 50d: invokestatic net/minecraft/class_746.method_5814 (DDD)V
      // 510: return
   }

   private int C_0478() {
      String[] var3;
      BooleanSetting var19;
      label84: {
         label83: {
            Module_B604C7 var4 = this;
            String[] var10000 = Ɛ.C_02B0();
            boolean var10003 = true;
            var17 = -1;
            var3 = var10000;
            Boolean var10001 = (Boolean)Setting.getValue();
            Predicate var10002 = Boolean.booleanValue();
            if (var3 != null) {
               if (var10002 != 0) {
                  var19 = var4.C_053F;
                  Boolean var20 = (Boolean)Setting.getValue();
                  BooleanSetting var23 = Boolean.booleanValue();
                  if (var3 != null) {
                     if (var23 != false) {
                        boolean var10006 = true;
                        int var9;
                        int var10 = var9 = 3 & 5;
                        var17 = InventoryUtils.findItem(class_1802.field_8281, (var10 != 0), (var9 != 0));
                     }

                     var23 = (BooleanSetting)var17;
                  }

                  String[] var27;
                  label88: {
                     int var10005 = -1;
                     boolean var10007 = true;
                     var27 = var3;
                     if (var3 != null) {
                        label73: {
                           if (var23 == -1) {
                              var23 = var4.Render$18;
                              Boolean var24 = (Boolean)Setting.getValue();
                              var27 = Boolean.booleanValue();
                              if (var3 == null) {
                                 break label73;
                              }

                              if (var27 != false) {
                                 boolean var10008 = true;
                                 int var11;
                                 int var12 = var11 = 2 ^ 3;
                                 var27 = (String[])(var17 = InventoryUtils.findItem(class_1802.field_8466, (var12 != 0), (var11 != 0)));
                              }
                           }

                           var23 = (BooleanSetting)var17;
                        }

                        if (var3 == null) {
                           break label88;
                        }

                        var10005 = -1;
                        var10007 = true;
                     }

                     if (var23 != var10005) {
                        break label83;
                     }

                     Boolean var25 = (Boolean)Setting.getValue();
                     var27 = Boolean.booleanValue();
                  }

                  if (var3 == null) {
                     break label84;
                  }

                  if (var27 != false) {
                     Predicate var28 = var0 -> {
                        String[] var3x = Ɛ.C_02B0();
                        class_1792 var5;
                        boolean var10001x = (var5 = class_1799.method_7909()) instanceof class_1747;
                        if (var3x != null) {
                           if (var10001x) {
                              class_1747 var6 = (class_1747)var5;
                              boolean var10002x = class_1747.method_7711() instanceof class_2190;
                              if (var3x == null) {
                                 return (boolean)var6;
                              }

                              if (var10002x) {
                                 int var10004x = 3 & 5;
                                 return true & true;
                              }
                           }

                           var10001x = false;
                           boolean var10003x = true;
                        }

                        return var10001x;
                     };
                     boolean var30 = true;
                     int var13;
                     int var14 = var13 = 4 ^ 5;
                     var17 = InventoryUtils.findItem(var28, (var14 != 0), (var13 != 0));
                     break label84;
                  }
                  break label83;
               }

               var10002 = var0 -> class_1799.method_7909() instanceof class_1747;
               boolean var10004 = true;
               int var15;
               int var16 = var15 = 4 ^ 5;
               var10002 = InventoryUtils.findItem(var10002, (var16 != 0), (var15 != 0));
            }

            var17 = var10002;
         }

         var19 = (BooleanSetting)var17;
      }

      int var21 = 36;
      boolean var26 = true;
      if (var3 != null) {
         if (!(var19 < 36)) {
            return (int)var17;
         }

         var19 = -1;
         boolean var22 = true;
      }

      return (int)var19;
   }

   static {
      long var16 = a ^ 85091327068083L;
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var16 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = 7571080661735134332L;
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
