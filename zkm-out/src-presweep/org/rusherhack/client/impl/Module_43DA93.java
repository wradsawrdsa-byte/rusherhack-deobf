package org.rusherhack.client.impl;

import com.mojang.authlib.GameProfile;
import java.awt.Color;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.class_151;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_327;
import net.minecraft.class_329;
import net.minecraft.class_355;
import net.minecraft.class_5250;
import net.minecraft.class_640;
import net.minecraft.class_746;
import net.minecraft.class_3675.class_306;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.client.IMixinKeyMapping;
import org.rusherhack.client.api.events.client.input.EventKeyboard;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.impl.events.game.D;
import org.rusherhack.client.impl.events.game.EventImpl8;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Version;

public final class Module_43DA93 extends ToggleableModule {
   public final NumberSetting<Integer> Rusherhack$73;
   public final EnumSetting<C_0299> C_027A;
   private static final Comparator<class_640> enemyCommand = Comparator.comparing(var0 -> {
      class_329.method_1750();
      class_355.method_1918(var0);
      return class_327.method_1727(class_2561.getString());
   });
   public static Module_43DA93 v;
   public final BooleanSetting Ƞ;
   private boolean Rusherhack$130;
   public final ColorSetting Ū;
   public final BooleanSetting Rusherhack$25;
   public final BooleanSetting ĭ;
   public final BooleanSetting BlockListSetting$4;
   public final EnumSetting<Բ> Module_10B7E8;
   public final ColorSetting Module_20654F;
   public final BooleanSetting ϑ;
   public final ColorSetting Rusherhack$90;
   public final NumberSetting<Integer> Rusherhack$150;
   public final BooleanSetting č;
   private final BooleanSetting Module_C8F3C2;
   private static final Comparator<class_640> Ҟ = Comparator.comparing(class_640::method_2959);
   public final BooleanSetting Ȩ;
   public final ColorSetting FeatureManagerImpl;
   private static final Map e = new HashMap(13);

   public Module_43DA93() {
      Object var10003 = 3 & 4;
      super(Version.$("=\u0015\f\u001f\u00199\u0019\u000f"), RenderContext.$("\be!c#c&k1c*d6*1ee~-oe~$h)c6~"), ModuleCategory.MISC);
      this.C_027A = new EnumSetting<>(Version.$(">\u0017\u001f\f\u0004\u0016\n"), C_0299.NORMAL);
      this.Module_10B7E8 = new EnumSetting<>(RenderContext.$("\u0015c+m"), Բ.NORMAL);
      String var10020 = Version.$("7\u0003\u0014\u0014+\u0005\u0017\u001a");
      int var10021 = 3 ^ 3;
      boolean var10023 = true;
      this.BlockListSetting$4 = new BooleanSetting(var10020, Boolean.valueOf((var10021 != 0)));
      String var10019 = RenderContext.$("L7c d!y");
      int var10022 = 3 >> 1;
      this.Ȩ = new BooleanSetting(var10019, Boolean.valueOf((3 >> 1 != 0)));
      String var10018 = Version.$("(\u0016\b\u0015\u0004\u001d\u001e");
      var10021 = 3 >> 1;
      this.ĭ = new BooleanSetting(var10018, Boolean.valueOf((3 >> 1 != 0)));
      String var10017 = RenderContext.$("Z)k<o7y");
      boolean var54 = true;
      Integer var46 = 180;
      int var50 = 3 & 4;
      boolean var57 = true;
      Integer var51 = var50;
      boolean var59 = true;
      this.Rusherhack$150 = new NumberSetting<>(var10017, var46, var51, 500);
      String var10016 = Version.$(" \u0019\u00150\b\u0011\n\u0010\u0019");
      var10017 = RenderContext.$("\u0006b$d\"oe~-oeg$r,g0ged0g'o7**lex*}6*'o#e7oei7o$~,d\"*$*+o2*&e)\u007f(d");
      boolean var55 = true;
      Integer var47 = 20;
      var57 = true;
      Integer var52 = 5;
      var59 = true;
      this.Rusherhack$73 = new NumberSetting<>(var10016, var10017, var47, var52, 100);
      String var10015 = Version.$(",\u0002\u001f\n\u0014\b");
      int var42 = 3 & 4;
      boolean var48 = true;
      this.Module_C8F3C2 = new BooleanSetting(var10015, Boolean.valueOf((var42 != 0)));
      String var10014 = RenderContext.$("\u0006e)e7y");
      int var45 = 5 >> 2;
      this.ϑ = new BooleanSetting(var10014, Boolean.valueOf((5 >> 2 != 0)));
      String var10013 = Version.$(":\f\u001b\u0006\u001f\u001f\u0017\u0018\u0016\t");
      int var53 = 3 >> 1;
      this.Rusherhack$90 = new ColorSetting(var10013, new Color(Integer.MIN_VALUE, (3 >> 1 != 0)));
      String var10012 = RenderContext.$("\f~ g");
      int var49 = 5 >> 2;
      this.Module_20654F = new ColorSetting(var10012, new Color(553648127, (5 >> 2 != 0)));
      String var10011 = Version.$("#\u0019\u0000\u001d\u001e");
      boolean var43 = true;
      this.Ū = new ColorSetting(var10011, new Color(-1));
      String var10010 = RenderContext.$("\u0016o)l");
      int var41 = 5 >> 2;
      this.Rusherhack$25 = new BooleanSetting(var10010, Boolean.valueOf((5 >> 2 != 0)));
      ColorSetting var10007 = new ColorSetting(Version.$(".\u0017\u0001\u0017\u001f"), Color.CYAN);
      int var31 = 3 >> 1;
      var10007.FeatureManagerImpl = ColorSetting.setRainbow((3 >> 1 != 0));
      String var10009 = RenderContext.$("L7c d!y");
      int var40 = 5 >> 2;
      this.č = new BooleanSetting(var10009, Boolean.valueOf((5 >> 2 != 0)));
      String var10008 = Version.$("(\u0016\b\u0015\u0004\u001d\u001e");
      int var39 = 3 & 5;
      this.Ƞ = new BooleanSetting(var10008, true & true);
      int var10006 = 1;
      Module_43DA93 var8 = this;
      ((Module_43DA93)var10003).Rusherhack$130 = (boolean)var8;
      v = this;
      int var10004 = 2 ^ 3;
      Setting[] var10002 = new Setting[2 ^ 3];
      int var9 = 1;
      var9 = 3 & 4;
      var10006 = true;
      var10002[var9] = this.FeatureManagerImpl;
      Setting.addSubSettings(var10002);
      RusherhackImpl33.Ӆ();
      var10006 = true;
      Setting[] var11 = new Setting[2];
      var10006 = true;
      var10006 = 3 & 4;
      boolean var20 = true;
      var11[var10006] = this.Ȩ;
      int var21 = 3 & 5;
      var11[3 & 5] = this.ĭ;
      Setting.addSubSettings(var11);
      boolean var17 = true;
      Setting[] var10005 = new Setting[6];
      boolean var18 = true;
      int var19 = 3 >> 2;
      boolean var25 = true;
      var10005[var19] = this.Rusherhack$90;
      int var26 = 2 ^ 3;
      var10005[2 ^ 3] = this.Module_20654F;
      boolean var27 = true;
      var10005[2] = this.Ū;
      boolean var28 = true;
      var10005[3] = this.Rusherhack$25;
      boolean var29 = true;
      var10005[4] = this.č;
      boolean var30 = true;
      var10005[5] = this.Ƞ;
      Setting.addSubSettings(var10005);
      boolean var22 = true;
      Setting[] var16 = new Setting[7];
      boolean var23 = true;
      int var24 = 3 & 4;
      boolean var32 = true;
      var16[var24] = this.C_027A;
      int var33 = 5 >> 2;
      var16[5 >> 2] = this.Module_10B7E8;
      boolean var34 = true;
      var16[2] = this.BlockListSetting$4;
      boolean var35 = true;
      var16[3] = this.Rusherhack$150;
      boolean var36 = true;
      var16[4] = this.Rusherhack$73;
      boolean var37 = true;
      var16[5] = this.Module_C8F3C2;
      boolean var38 = true;
      var16[6] = this.ϑ;
      Module.registerSettings(var16);
   }

   public class_5250 ѹ(class_640 var1, class_5250 var2) {
      int var5 = RusherhackImpl33.Ӆ();
      class_5250 var6 = var2;
      Module_43DA93 var8 = this;
      Boolean var10001 = (Boolean)Setting.getValue();
      if (!Boolean.booleanValue()) {
         return var6;
      }

      Object var10006;
      class_640.method_2966();
      var7 = GameProfile.name();
      Boolean var10005 = (Boolean)Setting.getValue();
      var10006 = Boolean.booleanValue();
      label75:
      if (var5 != 0) {
         if (var10006 != 0) {
            var10006 = var7;
            class_746.method_7334();
            boolean var10009 = String.equals(GameProfile.name());
            if (var5 == 0) {
               break label75;
            }

            if (var10009) {
               class_2561.method_43470(class_5250.getString());
               return class_5250.method_27696(class_2583.method_36139(ColorSetting.getValueRGB()));
            }
         }

         var10006 = var8.č;
         Boolean var10007 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      label68:
      if (var5 != 0) {
         if (var10006 != 0) {
            var10006 = org.rusherhack.client.RusherhackImpl49.EventCancellable$4;
            org.rusherhack.client.RusherhackImpl49.Ӗ();
            boolean var10008 = Ƽ.isFriend(var7);
            if (var5 == 0) {
               break label68;
            }

            if (var10008) {
               class_2561.method_43470(class_5250.getString());
               return class_5250.method_27696(class_2583.method_36139(ColorSetting.getValueRGB()));
            }
         }

         var10006 = var8.Ƞ;
         Boolean var9 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      if (var5 != 0) {
         if (var10006 != 0) {
            var10006 = org.rusherhack.client.RusherhackImpl49.EventCancellable$4;
            org.rusherhack.client.RusherhackImpl49.Ӗ();
            boolean var10 = Ƽ.isEnemy(var7);
            if (var5 == 0) {
               return var10006 != 0 ? var6 : class_5250.method_27696(class_2583.method_36139(ColorSetting.getValueRGB()));
            }

            if (var10) {
               class_2561.method_43470(class_5250.getString());
               return class_5250.method_27696(class_2583.method_36139(ColorSetting.getValueRGB()));
            }
         }

         var10006 = var8.Ū;
         ColorSetting.getValue();
         Color.equals(Color.WHITE);
      }

      return var10006 != 0 ? var6 : class_5250.method_27696(class_2583.method_36139(ColorSetting.getValueRGB()));
   }

   @Override
   public void onEnable() {
      int var10001 = 5 >> 3;
      boolean var10003 = true;
      int var7 = var10001;
      this.Rusherhack$130 = (var7 != 0);
   }

   @Subscribe
   private void Rusherhack$95(EventKeyboard var1) {
      int var4 = RusherhackImpl33.Ӆ();
      EventKeyboard var11 = var1;
      Module_43DA93 var12 = this;
      Boolean var10001 = (Boolean)Setting.getValue();
      EventKeyboard var10002 = Boolean.booleanValue();
      if (var4 != 0) {
         if (var10002 == false) {
            int var10003 = 3 & 4;
            boolean var10005 = true;
            int var9 = var10003;
            var12.Rusherhack$130 = (var9 != 0);
         }

         var10002 = var11;
         EventKeyboard.getAction();
      }

      int var13 = 3 >> 1;
      int var15 = 3 >> 1;
      if (var4 != 0) {
         if (var10002 != var13) {
            return;
         }

         var10002 = var11;
         var13 = EventKeyboard.getKey();
         IMixinKeyMapping.getKey();
         class_306.method_1444();
      }

      if (var10002 == var13) {
         label39: {
            var13 = var12.Rusherhack$130;
            if (var4 != 0) {
               if (!var12.Rusherhack$130) {
                  var13 = 5 >> 2;
                  var15 = 5 >> 2;
                  break label39;
               }

               var13 = 0;
            }

            boolean var16 = true;
         }

         int var10 = var13;
         var12.Rusherhack$130 = (var10 != 0);
      }
   }

   public List<class_640> C_0239(List<class_640> param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IllegalStateException: Invalid switch case set: [[const(2)], [null], [const(3)]] for selector of type Lorg/rusherhack/core/setting/BooleanSetting;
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
      // 004: invokestatic org/rusherhack/client/impl/RusherhackImpl33.Ӆ ()I
      // 007: new java/util/ArrayList
      // 00a: dup
      // 00b: aload 0
      // 00c: invokespecial java/util/ArrayList.<init> (Ljava/util/Collection;)V
      // 00f: astore 0
      // 010: istore 4
      // 012: aload 1
      // 013: checkcast org/rusherhack/client/impl/Module_43DA93
      // 016: getfield org/rusherhack/client/impl/Module_43DA93.C_027A Lorg/rusherhack/core/setting/EnumSetting;
      // 019: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 01c: checkcast org/rusherhack/client/impl/C_0299
      // 01f: getstatic org/rusherhack/client/impl/C_0299.FRIENDS Lorg/rusherhack/client/impl/C_0299;
      // 022: invokestatic org/rusherhack/client/impl/C_0299.equals (Ljava/lang/Object;)Z
      // 025: iload 4
      // 027: ifeq 0c3
      // 02a: ifeq 0b3
      // 02d: goto 037
      // 030: checkcast net/minecraft/class_151
      // 033: invokestatic org/rusherhack/client/impl/Module_43DA93.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 036: athrow
      // 037: new java/util/ArrayList
      // 03a: dup
      // 03b: invokespecial java/util/ArrayList.<init> ()V
      // 03e: astore 5
      // 040: aload 0
      // 041: invokestatic java/util/List.iterator ()Ljava/util/Iterator;
      // 044: astore 6
      // 046: aload 6
      // 048: invokestatic java/util/Iterator.hasNext ()Z
      // 04b: ifeq 09a
      // 04e: aload 6
      // 050: invokestatic java/util/Iterator.next ()Ljava/lang/Object;
      // 053: checkcast net/minecraft/class_640
      // 056: astore 7
      // 058: getstatic org/rusherhack/client/C_045F.EventCancellable$4 Lorg/rusherhack/client/C_045F;
      // 05b: invokestatic org/rusherhack/client/C_045F.Ӗ ()Lorg/rusherhack/client/impl/Ƽ;
      // 05e: aload 7
      // 060: invokestatic net/minecraft/class_640.method_2966 ()Lcom/mojang/authlib/GameProfile;
      // 063: invokestatic com/mojang/authlib/GameProfile.name ()Ljava/lang/String;
      // 066: checkcast java/lang/String
      // 069: invokestatic org/rusherhack/client/impl/Ƽ.isFriend (Ljava/lang/String;)Z
      // 06c: iload 4
      // 06e: ifeq 0a3
      // 071: iload 4
      // 073: ifeq 094
      // 076: goto 080
      // 079: checkcast net/minecraft/class_151
      // 07c: invokestatic org/rusherhack/client/impl/Module_43DA93.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 07f: athrow
      // 080: ifeq 046
      // 083: goto 08d
      // 086: checkcast net/minecraft/class_151
      // 089: invokestatic org/rusherhack/client/impl/Module_43DA93.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 08c: athrow
      // 08d: aload 5
      // 08f: aload 7
      // 091: invokestatic java/util/List.add (Ljava/lang/Object;)Z
      // 094: pop
      // 095: iload 4
      // 097: ifne 046
      // 09a: aload 0
      // 09b: aload 5
      // 09d: checkcast java/util/Collection
      // 0a0: invokestatic java/util/List.removeAll (Ljava/util/Collection;)Z
      // 0a3: aload 0
      // 0a4: bipush 2
      // 0a5: bipush 5
      // 0a6: iand
      // 0a7: bipush 1
      // 0a8: dup
      // 0a9: pop2
      // 0aa: aload 5
      // 0ac: checkcast java/util/Collection
      // 0af: invokestatic java/util/List.addAll (ILjava/util/Collection;)Z
      // 0b2: pop2
      // 0b3: aload 1
      // 0b4: checkcast org/rusherhack/client/impl/Module_43DA93
      // 0b7: getfield org/rusherhack/client/impl/Module_43DA93.BlockListSetting$4 Lorg/rusherhack/core/setting/BooleanSetting;
      // 0ba: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0bd: checkcast java/lang/Boolean
      // 0c0: invokestatic java/lang/Boolean.booleanValue ()Z
      // 0c3: iload 4
      // 0c5: ifeq 0fd
      // 0c8: ifeq 0ed
      // 0cb: goto 0d5
      // 0ce: checkcast net/minecraft/class_151
      // 0d1: invokestatic org/rusherhack/client/impl/Module_43DA93.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d4: athrow
      // 0d5: aload 0
      // 0d6: aload 1
      // 0d7: invokedynamic test (Lorg/rusherhack/client/impl/Module_43DA93;)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, org/rusherhack/client/impl/Module_43DA93.lambda$getTablistPlayers$1 (Lnet/minecraft/class_640;)Z, (Lnet/minecraft/class_640;)Z ]
      // 0dc: checkcast java/util/function/Predicate
      // 0df: invokestatic java/util/List.removeIf (Ljava/util/function/Predicate;)Z
      // 0e2: pop
      // 0e3: goto 0ed
      // 0e6: checkcast net/minecraft/class_151
      // 0e9: invokestatic org/rusherhack/client/impl/Module_43DA93.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ec: athrow
      // 0ed: aload 1
      // 0ee: checkcast org/rusherhack/client/impl/Module_43DA93
      // 0f1: getfield org/rusherhack/client/impl/Module_43DA93.C_027A Lorg/rusherhack/core/setting/EnumSetting;
      // 0f4: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0f7: checkcast org/rusherhack/client/impl/C_0299
      // 0fa: invokestatic org/rusherhack/client/impl/C_0299.ordinal ()I
      // 0fd: lookupswitch 72 2 2 48 3 27
      // 118: aload 0
      // 119: dup
      // 11a: getstatic org/rusherhack/client/impl/Module_43DA93.enemyCommand Ljava/util/Comparator;
      // 11d: checkcast java/util/Comparator
      // 120: invokestatic java/util/List.sort (Ljava/util/Comparator;)V
      // 123: goto 146
      // 126: checkcast net/minecraft/class_151
      // 129: invokestatic org/rusherhack/client/impl/Module_43DA93.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 12c: athrow
      // 12d: aload 0
      // 12e: bipush 0
      // 12f: ifne 12e
      // 132: getstatic org/rusherhack/client/impl/Module_43DA93.Ҟ Ljava/util/Comparator;
      // 135: checkcast java/util/Comparator
      // 138: invokestatic java/util/List.sort (Ljava/util/Comparator;)V
      // 13b: goto 145
      // 13e: checkcast net/minecraft/class_151
      // 141: invokestatic org/rusherhack/client/impl/Module_43DA93.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 144: athrow
      // 145: aload 0
      // 146: bipush 0
      // 147: bipush 1
      // 148: dup
      // 149: pop2
      // 14a: aload 1
      // 14b: checkcast org/rusherhack/client/impl/Module_43DA93
      // 14e: getfield org/rusherhack/client/impl/Module_43DA93.Rusherhack$150 Lorg/rusherhack/core/setting/NumberSetting;
      // 151: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 154: checkcast java/lang/Integer
      // 157: invokestatic java/lang/Integer.intValue ()I
      // 15a: bipush 3
      // 15b: bipush 3
      // 15c: ixor
      // 15d: bipush 1
      // 15e: dup
      // 15f: pop2
      // 160: aload 0
      // 161: invokestatic java/util/List.size ()I
      // 164: invokestatic org/rusherhack/core/utils/MathUtils.clamp (III)I
      // 167: invokestatic java/util/List.subList (II)Ljava/util/List;
      // 16a: areturn
   }

   @Subscribe
   private void С(D var1) {
      int var4 = RusherhackImpl33.RusherhackImpl10();
      Module_43DA93 var5 = this;
      BooleanSetting var10001 = EventImpl8.GlobalsImpl14().equals(Globals.mc.field_1690.field_1907);
      if (var4 == 0) {
         if (var10001 == false) {
            return;
         }

         var10001 = var5.Module_C8F3C2;
         Boolean var10002 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      if (var4 == 0) {
         if (var10001 == false) {
            return;
         }

         var10001 = var5.Rusherhack$130;
      }

      if (var10001 != false) {
         int var10004 = 3 >> 1;
         D.Ļ((3 >> 1 != 0));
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
