package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_151;
import net.minecraft.class_1657;
import net.minecraft.class_1747;
import net.minecraft.class_1755;
import net.minecraft.class_1781;
import net.minecraft.class_1792;
import net.minecraft.class_1795;
import net.minecraft.class_1937;
import net.minecraft.class_3612;
import net.minecraft.class_3965;
import net.minecraft.class_746;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.world.IMixinBucketItem;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.events.player.EventInteract;
import org.rusherhack.client.api.events.player.EventInteract$Action;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.objects.PlayerInput;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;

public final class Module_3A39C1 extends ToggleableModule {
   private final BooleanSetting Ɉ;
   private final BooleanSetting Ձ;
   private boolean Module_8131F5;
   private final BooleanSetting C_022D;
   public static Module_3A39C1 RusherhackImpl32;
   public class_1792 C_03E3;
   private static final Map e = new HashMap(13);

   public Module_3A39C1() {
      super(
         PlayerInput.$("3R\u0007^\u0010m\u0019\\\u0016X"),
         PlayerInput.$(
            "%Q\u0014^\u0010NU\\U_\u0019R\u0016VUR\u001b\u001d\u0017Q\u001a^\u001eNUJ\u001dX\u0007XUD\u001aHUS\u001aO\u0018\\\u0019Q\f\u001d\u0002R\u0000Q\u0011\u001d\u001aM\u0010SU\\UZ\u0000TU_\f\u001d\u0006S\u0010\\\u001eT\u001bZ"
         ),
         ModuleCategory.WORLD
      );
      String var10008 = PlayerInput.$("7Q\u001a^\u001eN");
      String var10009 = PlayerInput.$("%Q\u0014^\u0010\u001d\u0017Q\u001a^\u001eNUR\u001b\u001d\u0016R\u001bI\u0014T\u001bX\u0007N");
      int var10012 = 4 ^ 5;
      this.C_022D = new BooleanSetting(var10008, var10009, true ^ true);
      String var10007 = PlayerInput.$("0S\u0001T\u0001T\u0010N");
      var10008 = PlayerInput.$(":M\u0010SUX\u001bI\u001cI\f\u001d\u0016R\u001bI\u0014T\u001bX\u0007N");
      int var8 = 3 & 4;
      boolean var10011 = true;
      this.Ձ = new BooleanSetting(var10007, var10008, Boolean.valueOf((var8 != 0)));
      String var10006 = PlayerInput.$("{\u001cO\u0010J\u001aO\u001eN");
      var10007 = PlayerInput.$("n\u0005\\\u0002SU[\u001cO\u0010J\u001aO\u001eNUR\u001b\u001d\u0016R\u001bI\u0014T\u001bX\u0007N");
      int var7 = 2 & 5;
      boolean var10010 = true;
      this.Ɉ = new BooleanSetting(var10006, var10007, Boolean.valueOf((var7 != 0)));
      RusherhackImpl32 = this;
      int var10003 = 1;
      Setting[] var10001 = new Setting[3];
      var10003 = true;
      var10003 = 3 >> 2;
      int var10005 = 1;
      var10001[var10003] = this.C_022D;
      var10005 = 4 ^ 5;
      var10001[4 ^ 5] = this.Ձ;
      boolean var4 = true;
      var10001[2] = this.Ɉ;
      Module.registerSettings(var10001);
   }

   @Subscribe
   public void Rusherhack$36(EventInteract var1) {
      String[] var4 = Ɛ.C_02B0();
      Boolean var10001 = (Boolean)Setting.getValue();
      if (Boolean.booleanValue() && (var4 == null || EventInteract.getAction() != EventInteract$Action.ATTACK)) {
         int var10005 = 4 ^ 5;
         EventInteract.setUsingSecondaryAction(true ^ true);
      }
   }

   public boolean ResizeableHudElementImpl4(class_1792 var1) {
      String[] var4;
      BooleanSetting var10002;
      var4 = Ɛ.C_02B0();
      var11 = var1;
      Module_3A39C1 var13 = this;
      Boolean var10001 = (Boolean)Setting.getValue();
      var10002 = Boolean.booleanValue();
      label77:
      if (var4 != null) {
         if (var10002 != false) {
            var10002 = var11 instanceof class_1781;
            if (var4 == null) {
               break label77;
            }

            if (var10002 != false) {
               int var10004 = 3 & 5;
               return true & true;
            }
         }

         var10002 = var13.C_022D;
         Boolean var10003 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      if (var4 != null) {
         if (var10002 != false) {
            boolean var20 = var11 instanceof class_1747;
            if (var4 != null) {
               if (var20) {
                  int var18 = 2 ^ 3;
                  return true ^ true;
               }

               var20 = var11 instanceof class_1795;
            }

            if (var4 != null) {
               if (var20) {
                  int var17 = 3 & 5;
                  return true & true;
               }

               var20 = var11 instanceof class_1755;
            }

            if (var4 == null) {
               return var20;
            }

            if (var20) {
               class_1755 var12 = (class_1755)var11;
               class_746 var14 = Globals.mc.field_1724;
               IMixinBucketItem var16 = (IMixinBucketItem)var12;
               class_242 var9 = IMixinBucketItem.getContent() == class_3612.field_15906 ? class_242.field_1345 : class_242.field_1348;
               IMixinBucketItem var10 = var16;
               class_1792.method_7872((class_1937)var14, (class_1657)var10, var9);
               if (class_3965.method_17783() != class_240.field_1333) {
                  int var19 = 2 ^ 3;
                  return true ^ true;
               }

               boolean var10006 = true;
               return false;
            }
         }

         var10002 = false;
         boolean var15 = true;
      }

      return (boolean)var10002;
   }

   @Subscribe(stage = Stage.ALL)
   private void ResizeableHudElementImpl(EventPacket$Send param1) {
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
      // 000: invokestatic org/rusherhack/client/impl/Ɛ.C_02B0 ()[Ljava/lang/String;
      // 003: astore 4
      // 005: aload 0
      // 006: astore 6
      // 008: aload 1
      // 009: invokestatic org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 00c: dup
      // 00d: astore 0
      // 00e: aload 4
      // 010: ifnull 02e
      // 013: instanceof net/minecraft/class_2885
      // 016: ifeq 038
      // 019: goto 023
      // 01c: checkcast net/minecraft/class_151
      // 01f: invokestatic org/rusherhack/client/impl/Module_3A39C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 022: athrow
      // 023: aload 0
      // 024: goto 02e
      // 027: checkcast net/minecraft/class_151
      // 02a: invokestatic org/rusherhack/client/impl/Module_3A39C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 02d: athrow
      // 02e: checkcast net/minecraft/class_2885
      // 031: astore 5
      // 033: aload 6
      // 035: goto 039
      // 038: return
      // 039: checkcast org/rusherhack/client/impl/Module_3A39C1
      // 03c: getfield org/rusherhack/client/impl/Module_3A39C1.C_03E3 Lnet/minecraft/class_1792;
      // 03f: ifnonnull 06f
      // 042: aload 6
      // 044: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 047: checkcast net/minecraft/class_310
      // 04a: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 04d: aload 5
      // 04f: invokestatic net/minecraft/class_2885.method_12546 ()Lnet/minecraft/class_1268;
      // 052: checkcast net/minecraft/class_1268
      // 055: invokestatic net/minecraft/class_746.method_5998 (Lnet/minecraft/class_1268;)Lnet/minecraft/class_1799;
      // 058: invokestatic net/minecraft/class_1799.method_7909 ()Lnet/minecraft/class_1792;
      // 05b: astore 11
      // 05d: checkcast org/rusherhack/client/impl/Module_3A39C1
      // 060: aload 11
      // 062: putfield org/rusherhack/client/impl/Module_3A39C1.C_03E3 Lnet/minecraft/class_1792;
      // 065: goto 06f
      // 068: checkcast net/minecraft/class_151
      // 06b: invokestatic org/rusherhack/client/impl/Module_3A39C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 06e: athrow
      // 06f: aload 6
      // 071: dup
      // 072: checkcast org/rusherhack/client/impl/Module_3A39C1
      // 075: getfield org/rusherhack/client/impl/Module_3A39C1.C_03E3 Lnet/minecraft/class_1792;
      // 078: checkcast net/minecraft/class_1792
      // 07b: invokestatic org/rusherhack/client/impl/Module_3A39C1.ResizeableHudElementImpl4 (Lnet/minecraft/class_1792;)Z
      // 07e: aload 4
      // 080: ifnull 0b0
      // 083: ifne 0a5
      // 086: goto 090
      // 089: checkcast net/minecraft/class_151
      // 08c: invokestatic org/rusherhack/client/impl/Module_3A39C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 08f: athrow
      // 090: aload 6
      // 092: aconst_null
      // 093: astore 12
      // 095: checkcast org/rusherhack/client/impl/Module_3A39C1
      // 098: aload 12
      // 09a: putfield org/rusherhack/client/impl/Module_3A39C1.C_03E3 Lnet/minecraft/class_1792;
      // 09d: return
      // 09e: checkcast net/minecraft/class_151
      // 0a1: invokestatic org/rusherhack/client/impl/Module_3A39C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0a4: athrow
      // 0a5: getstatic org/rusherhack/client/impl/Rusherhack$150.Ǚ [I
      // 0a8: aload 1
      // 0a9: invokestatic org/rusherhack/core/event/type/Event.getStage ()Lorg/rusherhack/core/event/stage/Stage;
      // 0ac: invokestatic org/rusherhack/core/event/stage/Stage.ordinal ()I
      // 0af: iaload
      // 0b0: lookupswitch 304 2 1 28 2 148
      // 0cc: invokestatic org/rusherhack/client/api/RusherHackAPI.getServerState ()Lorg/rusherhack/client/api/system/IServerState;
      // 0cf: bipush 0
      // 0d0: ifne 141
      // 0d3: invokestatic org/rusherhack/client/api/system/IServerState.isPlayerSneaking ()Z
      // 0d6: ifne 1e0
      // 0d9: goto 0e3
      // 0dc: checkcast net/minecraft/class_151
      // 0df: invokestatic org/rusherhack/client/impl/Module_3A39C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e2: athrow
      // 0e3: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0e6: checkcast net/minecraft/class_310
      // 0e9: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0ec: checkcast net/minecraft/class_746
      // 0ef: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 0f2: new net/minecraft/class_2851
      // 0f5: dup
      // 0f6: new org/rusherhack/client/api/utils/InputBuilder
      // 0f9: dup
      // 0fa: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0fd: checkcast net/minecraft/class_310
      // 100: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 103: checkcast net/minecraft/class_746
      // 106: getfield net/minecraft/class_746.field_3913 Lnet/minecraft/class_744;
      // 109: checkcast net/minecraft/class_744
      // 10c: getfield net/minecraft/class_744.field_54155 Lnet/minecraft/class_10185;
      // 10f: invokespecial org/rusherhack/client/api/utils/InputBuilder.<init> (Lnet/minecraft/class_10185;)V
      // 112: bipush 4
      // 113: bipush 5
      // 114: ixor
      // 115: dup
      // 116: dup
      // 117: pop2
      // 118: invokestatic org/rusherhack/client/api/utils/InputBuilder.shift (Z)Lorg/rusherhack/client/api/utils/InputBuilder;
      // 11b: invokestatic org/rusherhack/client/api/utils/InputBuilder.build ()Lnet/minecraft/class_10185;
      // 11e: invokespecial net/minecraft/class_2851.<init> (Lnet/minecraft/class_10185;)V
      // 121: checkcast net/minecraft/class_2596
      // 124: invokestatic net/minecraft/class_634.method_52787 (Lnet/minecraft/class_2596;)V
      // 127: aload 6
      // 129: bipush 3
      // 12a: bipush 5
      // 12b: iand
      // 12c: dup
      // 12d: dup
      // 12e: pop2
      // 12f: istore 13
      // 131: checkcast org/rusherhack/client/impl/Module_3A39C1
      // 134: iload 13
      // 136: putfield org/rusherhack/client/impl/Module_3A39C1.Module_8131F5 Z
      // 139: return
      // 13a: checkcast net/minecraft/class_151
      // 13d: invokestatic org/rusherhack/client/impl/Module_3A39C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 140: athrow
      // 141: goto 0cf
      // 144: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 147: checkcast net/minecraft/class_310
      // 14a: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 14d: invokestatic net/minecraft/class_746.method_5715 ()Z
      // 150: aload 4
      // 152: ifnull 183
      // 155: ifne 1d3
      // 158: goto 162
      // 15b: checkcast net/minecraft/class_151
      // 15e: invokestatic org/rusherhack/client/impl/Module_3A39C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 161: athrow
      // 162: aload 6
      // 164: aload 4
      // 166: ifnull 1d5
      // 169: goto 173
      // 16c: checkcast net/minecraft/class_151
      // 16f: invokestatic org/rusherhack/client/impl/Module_3A39C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 172: athrow
      // 173: checkcast org/rusherhack/client/impl/Module_3A39C1
      // 176: getfield org/rusherhack/client/impl/Module_3A39C1.Module_8131F5 Z
      // 179: goto 183
      // 17c: checkcast net/minecraft/class_151
      // 17f: invokestatic org/rusherhack/client/impl/Module_3A39C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 182: athrow
      // 183: ifeq 1d3
      // 186: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 189: checkcast net/minecraft/class_310
      // 18c: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 18f: checkcast net/minecraft/class_746
      // 192: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 195: new net/minecraft/class_2851
      // 198: dup
      // 199: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 19c: checkcast net/minecraft/class_310
      // 19f: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 1a2: checkcast net/minecraft/class_746
      // 1a5: getfield net/minecraft/class_746.field_3913 Lnet/minecraft/class_744;
      // 1a8: checkcast net/minecraft/class_744
      // 1ab: getfield net/minecraft/class_744.field_54155 Lnet/minecraft/class_10185;
      // 1ae: invokespecial net/minecraft/class_2851.<init> (Lnet/minecraft/class_10185;)V
      // 1b1: checkcast net/minecraft/class_2596
      // 1b4: invokestatic net/minecraft/class_634.method_52787 (Lnet/minecraft/class_2596;)V
      // 1b7: aload 6
      // 1b9: bipush 3
      // 1ba: bipush 4
      // 1bb: iand
      // 1bc: bipush 1
      // 1bd: dup
      // 1be: pop2
      // 1bf: istore 14
      // 1c1: checkcast org/rusherhack/client/impl/Module_3A39C1
      // 1c4: iload 14
      // 1c6: putfield org/rusherhack/client/impl/Module_3A39C1.Module_8131F5 Z
      // 1c9: goto 1d3
      // 1cc: checkcast net/minecraft/class_151
      // 1cf: invokestatic org/rusherhack/client/impl/Module_3A39C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1d2: athrow
      // 1d3: aload 6
      // 1d5: aconst_null
      // 1d6: astore 15
      // 1d8: checkcast org/rusherhack/client/impl/Module_3A39C1
      // 1db: aload 15
      // 1dd: putfield org/rusherhack/client/impl/Module_3A39C1.C_03E3 Lnet/minecraft/class_1792;
      // 1e0: return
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
