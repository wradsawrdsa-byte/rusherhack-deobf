package org.rusherhack.client.impl;

import com.mojang.authlib.GameProfile;
import java.io.File;
import java.nio.file.Path;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.function.Predicate;
import java.util.stream.Stream;
import net.minecraft.class_151;
import net.minecraft.class_634;
import net.minecraft.class_640;
import net.minecraft.class_746;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.config.Configuration;
import org.rusherhack.client.api.config.TextConfiguration;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.command.ModuleCommand;
import org.rusherhack.client.api.feature.command.arg.EnchantReference;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.system.IRelationManager;
import org.rusherhack.client.api.ui.window.WindowViewHandlerBase;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.setting.StringSetting;
import org.rusherhack.core.utils.Timer;

public final class Module_A8CD24 extends ToggleableModule {
   private int ϥ;
   private TextConfiguration TextHudElementImpl17;
   private final EnumSetting<C_0584> RusherhackImpl44;
   private final Ն Rusherhack$154;
   private final NumberSetting<Double> C_0584;
   private final StringSetting Ӧ;
   private final Timer ǫ;
   private final BooleanSetting Ź;
   private final StringSetting ɦ;
   private final NumberSetting<Double> Rusherhack$284;
   private static String Rusherhack$3;
   private static final Map e = new HashMap(13);

   @Override
   public String getMetadata() {
      return Ն.Ʉ() + "/" + List.size();
   }

   @Override
   public AbstractCommand createCommand() {
      return Օ();
   }

   @Override
   public void onDisable() {
      int var10001 = 2 & 5;
      boolean var10003 = true;
      int var7 = var10001;
      this.ϥ = var7;
   }

   private String Rusherhack$33(Predicate<class_640> var1) {
      String var4;
      Predicate var5;
      label27: {
         Predicate var6 = var1;
         String var10000 = i();
         var5 = var0 -> {
            String var3 = i();
            class_640.method_2966();
            if (!GameProfile.equals(class_746.method_7334())) {
               int var4x = 3 >> 1;
               return (3 >> 1 != 0);
            } else {
               boolean var10005 = true;
               return false;
            }
         };
         var4 = var10000;
         Predicate var8 = var6;
         if (var4 == null) {
            if (var6 == null) {
               break label27;
            }

            var8 = var5;
            Predicate.and(var6);
         }

         var5 = var8;
      }

      C_023F.getOnlinePlayers();
      Collection.stream();
      Stream.filter(var5);
      List var7 = Stream.toList();
      if (var4 == null) {
         if (List.isEmpty()) {
            return null;
         }

         new Random();
         List.get(Random.nextInt(List.size()));
      }

      class_640.method_2966();
      return GameProfile.name();
   }

   public void ArgImpl3(boolean var1) {
      String var4 = i();
      Object var13 = var1;
      Module_A8CD24 var14 = this;
      Module_A8CD24 var15 = (Module_A8CD24)var13;
      if (var4 == null) {
         if (var13 != false) {
            TextConfiguration.write(var14.Rusherhack$154);
         }

         var15 = var14;
         WindowViewHandlerBase.$("\u001ai\bt\u0004|\u001b");
         String var10003 = (String)Setting.getValue();
         String var10004 = EnchantReference.$("\u001f6I6");
         String var9 = "";
         String var10 = String.replace(var10004, var9);
         TextConfiguration var16 = TextConfiguration.createConfiguration(var10003, var10);
         TextConfiguration var11 = TextConfiguration.allowNewLines();
         ((Module_A8CD24)var16).TextHudElementImpl17 = var11;
         int var17 = 5 >> 3;
      }

      TextConfiguration var10002 = var14.TextHudElementImpl17;
      TextConfiguration.read(var14.Rusherhack$154);
      boolean var18 = true;
      TextConfiguration var12 = var10002;
      var15.ϥ = (int)var12;
   }

   @Subscribe
   private void C_0442(EventUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IllegalStateException: Invalid switch case set: [[const(0)], [const(1)], [null]] for selector of type Lorg/rusherhack/core/setting/EnumSetting;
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
      // 000: invokestatic org/rusherhack/client/impl/Module_A8CD24.i ()Ljava/lang/String;
      // 003: astore 4
      // 005: aload 0
      // 006: aload 1
      // 007: astore 0
      // 008: astore 1
      // 009: aload 1
      // 00a: aload 4
      // 00c: ifnonnull 05f
      // 00f: dup
      // 010: checkcast org/rusherhack/client/impl/Module_A8CD24
      // 013: getfield org/rusherhack/client/impl/Module_A8CD24.ǫ Lorg/rusherhack/core/utils/Timer;
      // 016: swap
      // 017: checkcast org/rusherhack/client/impl/Module_A8CD24
      // 01a: getfield org/rusherhack/client/impl/Module_A8CD24.C_0584 Lorg/rusherhack/core/setting/NumberSetting;
      // 01d: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 020: checkcast java/lang/Double
      // 023: invokestatic java/lang/Double.doubleValue ()D
      // 026: new java/util/Random
      // 029: dup
      // 02a: invokespecial java/util/Random.<init> ()V
      // 02d: invokestatic java/util/Random.nextDouble ()D
      // 030: aload 1
      // 031: checkcast org/rusherhack/client/impl/Module_A8CD24
      // 034: getfield org/rusherhack/client/impl/Module_A8CD24.Rusherhack$284 Lorg/rusherhack/core/setting/NumberSetting;
      // 037: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 03a: checkcast java/lang/Double
      // 03d: invokestatic java/lang/Double.doubleValue ()D
      // 040: dmul
      // 041: dadd
      // 042: ldc2_w 1000.0
      // 045: dmul
      // 046: invokestatic org/rusherhack/core/utils/Timer.passed (D)Z
      // 049: ifne 05e
      // 04c: goto 056
      // 04f: checkcast net/minecraft/class_151
      // 052: invokestatic org/rusherhack/client/impl/Module_A8CD24.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 055: athrow
      // 056: return
      // 057: checkcast net/minecraft/class_151
      // 05a: invokestatic org/rusherhack/client/impl/Module_A8CD24.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 05d: athrow
      // 05e: aload 1
      // 05f: checkcast org/rusherhack/client/impl/Module_A8CD24
      // 062: getfield org/rusherhack/client/impl/Module_A8CD24.Rusherhack$154 Lorg/rusherhack/client/impl/Ն;
      // 065: invokestatic org/rusherhack/client/impl/Ն.Ʉ ()Ljava/util/List;
      // 068: dup
      // 069: astore 0
      // 06a: invokestatic java/util/List.isEmpty ()Z
      // 06d: aload 4
      // 06f: ifnonnull 090
      // 072: ifeq 080
      // 075: goto 07f
      // 078: checkcast net/minecraft/class_151
      // 07b: invokestatic org/rusherhack/client/impl/Module_A8CD24.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 07e: athrow
      // 07f: return
      // 080: aload 1
      // 081: checkcast org/rusherhack/client/impl/Module_A8CD24
      // 084: getfield org/rusherhack/client/impl/Module_A8CD24.RusherhackImpl44 Lorg/rusherhack/core/setting/EnumSetting;
      // 087: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 08a: checkcast org/rusherhack/client/impl/C_0584
      // 08d: invokestatic org/rusherhack/client/impl/C_0584.ordinal ()I
      // 090: lookupswitch 247 2 0 28 1 216
      // 0ac: aload 1
      // 0ad: bipush 0
      // 0ae: ifne 15e
      // 0b1: checkcast org/rusherhack/client/impl/Module_A8CD24
      // 0b4: getfield org/rusherhack/client/impl/Module_A8CD24.ϥ I
      // 0b7: aload 0
      // 0b8: invokestatic java/util/List.size ()I
      // 0bb: aload 4
      // 0bd: ifnonnull 13a
      // 0c0: goto 0ca
      // 0c3: checkcast net/minecraft/class_151
      // 0c6: invokestatic org/rusherhack/client/impl/Module_A8CD24.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c9: athrow
      // 0ca: if_icmplt 0f2
      // 0cd: goto 0d7
      // 0d0: checkcast net/minecraft/class_151
      // 0d3: invokestatic org/rusherhack/client/impl/Module_A8CD24.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d6: athrow
      // 0d7: aload 1
      // 0d8: bipush 5
      // 0d9: bipush 3
      // 0da: ishr
      // 0db: bipush 1
      // 0dc: dup
      // 0dd: pop2
      // 0de: istore 9
      // 0e0: checkcast org/rusherhack/client/impl/Module_A8CD24
      // 0e3: iload 9
      // 0e5: putfield org/rusherhack/client/impl/Module_A8CD24.ϥ I
      // 0e8: goto 0f2
      // 0eb: checkcast net/minecraft/class_151
      // 0ee: invokestatic org/rusherhack/client/impl/Module_A8CD24.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0f1: athrow
      // 0f2: aload 1
      // 0f3: aload 0
      // 0f4: aload 1
      // 0f5: checkcast org/rusherhack/client/impl/Module_A8CD24
      // 0f8: getfield org/rusherhack/client/impl/Module_A8CD24.ϥ I
      // 0fb: invokestatic java/util/List.get (I)Ljava/lang/Object;
      // 0fe: checkcast java/lang/String
      // 101: checkcast java/lang/String
      // 104: invokestatic org/rusherhack/client/impl/Module_A8CD24.BindManagerBaseImpl (Ljava/lang/String;)V
      // 107: aload 1
      // 108: dup
      // 109: dup
      // 10a: checkcast org/rusherhack/client/impl/Module_A8CD24
      // 10d: getfield org/rusherhack/client/impl/Module_A8CD24.ϥ I
      // 110: bipush 4
      // 111: bipush 5
      // 112: ixor
      // 113: dup
      // 114: dup
      // 115: pop2
      // 116: iadd
      // 117: istore 10
      // 119: checkcast org/rusherhack/client/impl/Module_A8CD24
      // 11c: iload 10
      // 11e: putfield org/rusherhack/client/impl/Module_A8CD24.ϥ I
      // 121: aload 4
      // 123: ifnonnull 159
      // 126: checkcast org/rusherhack/client/impl/Module_A8CD24
      // 129: getfield org/rusherhack/client/impl/Module_A8CD24.ϥ I
      // 12c: aload 0
      // 12d: invokestatic java/util/List.size ()I
      // 130: goto 13a
      // 133: checkcast net/minecraft/class_151
      // 136: invokestatic org/rusherhack/client/impl/Module_A8CD24.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 139: athrow
      // 13a: if_icmplt 187
      // 13d: aload 1
      // 13e: dup
      // 13f: bipush 3
      // 140: bipush 2
      // 141: ishr
      // 142: bipush 1
      // 143: dup
      // 144: pop2
      // 145: istore 11
      // 147: checkcast org/rusherhack/client/impl/Module_A8CD24
      // 14a: iload 11
      // 14c: putfield org/rusherhack/client/impl/Module_A8CD24.ϥ I
      // 14f: goto 159
      // 152: checkcast net/minecraft/class_151
      // 155: invokestatic org/rusherhack/client/impl/Module_A8CD24.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 158: athrow
      // 159: aload 4
      // 15b: ifnull 188
      // 15e: goto 0ad
      // 161: checkcast net/minecraft/class_151
      // 164: invokestatic org/rusherhack/client/impl/Module_A8CD24.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 167: athrow
      // 168: aload 1
      // 169: new java/util/Random
      // 16c: aload 0
      // 16d: dup
      // 16e: pop2
      // 16f: dup
      // 170: invokespecial java/util/Random.<init> ()V
      // 173: aload 0
      // 174: dup_x1
      // 175: invokestatic java/util/List.size ()I
      // 178: invokestatic java/util/Random.nextInt (I)I
      // 17b: invokestatic java/util/List.get (I)Ljava/lang/Object;
      // 17e: checkcast java/lang/String
      // 181: checkcast java/lang/String
      // 184: invokestatic org/rusherhack/client/impl/Module_A8CD24.BindManagerBaseImpl (Ljava/lang/String;)V
      // 187: aload 1
      // 188: checkcast org/rusherhack/client/impl/Module_A8CD24
      // 18b: getfield org/rusherhack/client/impl/Module_A8CD24.ǫ Lorg/rusherhack/core/utils/Timer;
      // 18e: invokestatic org/rusherhack/core/utils/Timer.reset ()V
      // 191: return
   }

   @Override
   public void onEnable() {
      int var10002 = 3 ^ 3;
      boolean var10004 = true;
      ArgImpl3((var10002 != 0));
      Render$9();
   }

   public void Render$9() {
      i();
      LinkedHashSet var10002 = StringSetting.getOptions();
      LinkedHashSet.clear();
      LinkedHashSet var3 = var10002;
      Path.resolve(WindowViewHandlerBase.$("\u001ai\bt\u0004|\u001b"));
      File var8 = Path.toFile();
      if (var3 != null || File.exists()) {
         File[] var9;
         int var5 = (var9 = File.listFiles()).length;
         File var10005 = 2 & 5;
         boolean var10007 = true;
         File var6 = var10005;

         while (var10005 < var5) {
            File var7;
            var10005 = var7 = var9[var6];
            File.getName();
            var10007 = String.endsWith(EnchantReference.$("\u001f6I6"));
            if (var3 == null) {
               if (var10007) {
                  int var10010 = 3 >> 1;
                  String[] var10008 = new String[3 >> 1];
                  int var11 = 1;
                  var11 = 3 ^ 3;
                  boolean var10012 = true;
                  ((Object[])var11)[var7] = (int)File.getName();
                  StringSetting.addOptions(var10008);
               }

               var6++;
            }
         }
      }
   }

   public Module_A8CD24() {
      int var15;
      label15: {
         super(WindowViewHandlerBase.$(":i\bt\u0004|\u001b"), EnchantReference.$("b2P/BbR*P6"), ModuleCategory.CHAT);
         (new StringSetting(
               WindowViewHandlerBase.$("_\u0000u\f"),
               EnchantReference.$("r*^-B'\u00115Y+R*\u0011$X.TbE-\u00117B'\u0011$^0\u00111A#\\/T0"),
               WindowViewHandlerBase.$("\r|\u000fx\u001cu\u001d7\u001da\u001d")
            ))
            .Ӧ = StringSetting.onChange(var1 -> {
            int var10002 = 3 & 4;
            boolean var10004x = true;
            ArgImpl3((var10002 != 0));
            Render$9();
         });
         i();
         int var10007 = 3 >> 2;
         this.RusherhackImpl44 = new EnumSetting<>(
            EnchantReference.$("|-U'"),
            WindowViewHandlerBase.$(
               "Z\u0001v\u0006j\f9\u0001v\u001e9\u0004|\u001aj\b~\fjIx\u001b|Ii\u0000z\u0002|\r9\u000fk\u0006tIm\u0001|Ij\u0019x\u0004t\fkI\u007f\u0000u\f"
            ),
            org.rusherhack.client.impl.C_0584.IN_ORDER
         );
         String var10015 = EnchantReference.$("\u0015Y+B2T0");
         String var10016 = WindowViewHandlerBase.$(
            "9k\u0000o\bm\fu\u00109\u0004|\u001aj\b~\f9\u0019u\b`\fk\u001a9\u0006wIm\u0001|Ij\fk\u001f|\u001b9\u001bx\u001dq\fkIm\u0001x\u00079\u0019v\u001amIp\u00079\u0019l\u000bu\u0000zIz\u0001x\u001d"
         );
         int var10017 = 3 & 4;
         boolean var10019 = true;
         this.Ź = new BooleanSetting(var10015, var10016, Boolean.valueOf((var10017 != 0)));
         this.ɦ = new StringSetting(EnchantReference.$("\u0001^/\\#_&"), WindowViewHandlerBase.$("\u0004j\u000e"));
         this.C_0584 = new NumberSetting<>(EnchantReference.$("\u0006T.P;"), 5.0, 0.1, 30.0);
         this.Rusherhack$284 = new NumberSetting<>(WindowViewHandlerBase.$(";x\u0007}\u0006t-|\u0005x\u0010"), 0.0, 0.0, 10.0);
         this.ǫ = new Timer();
         boolean var10009 = true;
         int var8 = var10007;
         this.ϥ = var8;
         this.Rusherhack$154 = new Ն();
         String var10004 = EnchantReference.$("1A#\\/T0");
         String var9 = WindowViewHandlerBase.$("\r|\u000fx\u001cu\u001d");
         TextConfiguration var11 = TextConfiguration.createConfiguration(var10004, var9);
         TextConfiguration var10 = TextConfiguration.allowNewLines();
         ((Module_A8CD24)var11).TextHudElementImpl17 = var10;
         BooleanSetting var10003 = this.Ź;
         var15 = 4 ^ 5;
         Setting[] var12 = new Setting[4 ^ 5];
         int var13 = 1;
         var13 = 5 >> 3;
         int var10008 = 1;
         var12[var13] = this.ɦ;
         Setting.addSubSettings(var12);
         BooleanSetting var3 = var10003;
         Configuration.getFile();
         var15 = File.exists();
         if (var3 == null) {
            if (var15 == 0) {
               var15 = 5 >> 2;
               var10008 = 5 >> 2;
               break label15;
            }

            var15 = 0;
         }

         boolean var17 = true;
      }

      ArgImpl3((var15 != 0));
      int var16 = 5;
      Render$9();
      int var10010 = 1;
      Setting[] var19 = new Setting[this];
      var10010 = true;
      var10010 = 5 >> 3;
      int var10012 = 1;
      var19[var10010] = this.Ӧ;
      var10012 = 5 >> 2;
      var19[5 >> 2] = this.RusherhackImpl44;
      boolean var23 = true;
      var19[2] = this.Ź;
      var23 = true;
      var19[3] = this.C_0584;
      var23 = true;
      var19[4] = this.Rusherhack$284;
      Module.registerSettings(var19);
   }

   private void BindManagerBaseImpl(String var1) {
      String var4 = i();
      String var14 = var1;
      Module_A8CD24 var15 = this;
      Object var10001 = String.contains(EnchantReference.$("~C#_&^/n2]#H'C|"));
      if (var4 == null) {
         label107: {
            if (var10001 != 0) {
               var10001 = var15;
               String var5;
               String var10002 = var5 = Rusherhack$33((Predicate<class_640>)null);
               if (var4 != null) {
                  break label107;
               }

               if (var10002 != null) {
                  String var10003 = WindowViewHandlerBase.$("Uk\bw\rv\u0004F\u0019u\b`\fkW");
                  String var10 = var5;
                  var14 = String.replace(var10003, var10);
               }
            }

            var10001 = var14;
         }

         String.contains(EnchantReference.$("\r0P,U-\\\u001dA.P;T0n$C+T,U|"));
      }

      if (var4 == null) {
         label99: {
            if (var10001 != 0) {
               var10001 = var15;
               String var16;
               String var20 = var16 = Rusherhack$33(var0 -> {
                  RusherHackAPI.getRelationManager();
                  class_640.method_2966();
                  return IRelationManager.isFriend(GameProfile.name());
               });
               if (var4 != null) {
                  break label99;
               }

               if (var20 != null) {
                  String var24 = WindowViewHandlerBase.$("%\u001bx\u0007}\u0006t6i\u0005x\u0010|\u001bF\u000fk\u0000|\u0007}W");
                  String var11 = var16;
                  var14 = String.replace(var24, var11);
               }
            }

            var10001 = var14;
         }

         String.contains(EnchantReference.$("~C#_&^/n2]#H'C\u001d_-_$C+T,U|"));
      }

      if (var4 == null) {
         label91: {
            if (var10001 != 0) {
               var10001 = var15;
               String var17;
               String var21 = var17 = Rusherhack$33(var0 -> {
                  String var3 = i();
                  RusherHackAPI.getRelationManager();
                  class_640.method_2966();
                  if (!IRelationManager.isFriend(GameProfile.name())) {
                     int var4x = 2 ^ 3;
                     return true ^ true;
                  } else {
                     boolean var10005x = true;
                     return false;
                  }
               });
               if (var4 != null) {
                  break label91;
               }

               if (var21 != null) {
                  String var25 = WindowViewHandlerBase.$("Uk\bw\rv\u0004F\u0019u\b`\fk6w\u0006w\u000fk\u0000|\u0007}W");
                  String var12 = var17;
                  var14 = String.replace(var25, var12);
               }
            }

            var10001 = var14;
         }

         String.contains(EnchantReference.$("~C#_&^/n2]#H'C\u001dT,T/H|"));
      }

      if (var4 == null) {
         label83: {
            if (var10001 != 0) {
               var10001 = var15;
               String var18;
               String var22 = var18 = Rusherhack$33(var0 -> {
                  RusherHackAPI.getRelationManager();
                  class_640.method_2966();
                  return IRelationManager.isEnemy(GameProfile.name());
               });
               if (var4 != null) {
                  break label83;
               }

               if (var22 != null) {
                  String var26 = WindowViewHandlerBase.$("Uk\bw\rv\u0004F\u0019u\b`\fk6|\u0007|\u0004`W");
                  String var13 = var18;
                  var14 = String.replace(var26, var13);
               }
            }

            var10001 = var15.Ź;
            Setting.getValue();
         }

         Boolean.booleanValue();
      }

      if (var4 == null) {
         if (var10001 != 0) {
            String var19 = Rusherhack$33((Predicate<class_640>)null);
            class_634.method_45730((String)Setting.getValue() + " " + var19 + " " + var14);
            return;
         }

         var10001 = var14;
         String.startsWith(EnchantReference.$("m"));
      }

      label76: {
         if (var4 == null) {
            if (var10001 == 0) {
               break label76;
            }

            var10001 = var14;
            String.length();
         }

         int var23 = 2 ^ 3;
         int var10004 = 2 ^ 3;
         if (var10001 > var23) {
            int var10005 = 3 & 5;
            class_634.method_45730(String.substring(3 & 5));
            return;
         }
      }

      class_634.method_45729(var14);
   }

   public ModuleCommand Օ() {
      return new ModuleCommand$6(this, this);
   }

   public static void Џ(String var0) {
      Rusherhack$3 = var0;
   }

   public static String i() {
      return Rusherhack$3;
   }

   static {
      Џ((String)null);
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
