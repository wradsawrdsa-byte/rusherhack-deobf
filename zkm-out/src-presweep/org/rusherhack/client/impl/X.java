package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_151;
import org.rusherhack.client.api.events.client.EventQuit;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;

public final class x extends ToggleableModule {
   private boolean þ;
   private final BooleanSetting TextHudElementImpl;
   private final BooleanSetting ɩ;
   private static final Map e = new HashMap(13);

   public x() {
      super(Animation.$("#s\u0016t3h\u000bi"), RenderContext.$("Z7o3o+~6*$i&c!o+~$fen,y&e+d i1yek+nem$g *&f*y y"), ModuleCategory.MISC);
      String var10006 = Animation.$("&t\u0011~\rs\fx\u0001i");
      int var10009 = 3 >> 1;
      this.TextHudElementImpl = new BooleanSetting(var10006, Boolean.valueOf((3 >> 1 != 0)));
      String var10005 = RenderContext.$("M$g I)e6o");
      int var10008 = 2 ^ 3;
      this.ɩ = new BooleanSetting(var10005, true ^ true);
      int var10003 = 1;
      Setting[] var10001 = new Setting[2];
      var10003 = true;
      var10003 = 3 & 4;
      boolean var3 = true;
      var10001[var10003] = this.TextHudElementImpl;
      int var4 = 3 & 5;
      var10001[3 & 5] = this.ɩ;
      Module.registerSettings(var10001);
   }

   @Subscribe(stage = Stage.PRE)
   private void Т(EventQuit param1) {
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
      // 000: invokestatic org/rusherhack/client/impl/RusherhackImpl33.Ӆ ()I
      // 003: istore 4
      // 005: aload 0
      // 006: astore 5
      // 008: aload 5
      // 00a: checkcast org/rusherhack/client/impl/x
      // 00d: getfield org/rusherhack/client/impl/x.þ Z
      // 010: iload 4
      // 012: ifeq 02e
      // 015: ifeq 023
      // 018: goto 022
      // 01b: checkcast net/minecraft/class_151
      // 01e: invokestatic org/rusherhack/client/impl/x.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 021: athrow
      // 022: return
      // 023: getstatic org/rusherhack/client/impl/Rusherhack$132.v [I
      // 026: aload 1
      // 027: invokestatic org/rusherhack/client/api/events/client/EventQuit.getReason ()Lorg/rusherhack/client/api/events/client/EventQuit$Reason;
      // 02a: invokestatic org/rusherhack/client/api/events/client/EventQuit$Reason.ordinal ()I
      // 02d: iaload
      // 02e: lookupswitch 263 2 1 26 2 155
      // 048: aload 5
      // 04a: bipush 0
      // 04b: ifne 0c6
      // 04e: checkcast org/rusherhack/client/impl/x
      // 051: getfield org/rusherhack/client/impl/x.TextHudElementImpl Lorg/rusherhack/core/setting/BooleanSetting;
      // 054: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 057: checkcast java/lang/Boolean
      // 05a: invokestatic java/lang/Boolean.booleanValue ()Z
      // 05d: ifne 072
      // 060: goto 06a
      // 063: checkcast net/minecraft/class_151
      // 066: invokestatic org/rusherhack/client/impl/x.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 069: athrow
      // 06a: return
      // 06b: checkcast net/minecraft/class_151
      // 06e: invokestatic org/rusherhack/client/impl/x.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 071: athrow
      // 072: aload 1
      // 073: bipush 5
      // 074: bipush 2
      // 075: ishr
      // 076: dup
      // 077: dup
      // 078: pop2
      // 079: invokestatic org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // 07c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 07f: checkcast net/minecraft/class_310
      // 082: getfield net/minecraft/class_310.field_1755 Lnet/minecraft/class_437;
      // 085: checkcast net/minecraft/class_433
      // 088: astore 0
      // 089: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 08c: new net/minecraft/class_410
      // 08f: dup
      // 090: aload 5
      // 092: aload 0
      // 093: astore 7
      // 095: astore 6
      // 097: aload 6
      // 099: aload 7
      // 09b: invokedynamic accept (Lorg/rusherhack/client/impl/x;Lnet/minecraft/class_433;)Lit/unimi/dsi/fastutil/booleans/BooleanConsumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Z)V, org/rusherhack/client/impl/x.lambda$wrap$0 (Lorg/rusherhack/client/impl/x;Lnet/minecraft/class_433;Z)V, (Z)V ]
      // 0a0: ldc "F\u0010h\u0011u\u0007o\n|\u0001v?=#s\u0016t3h\u000bi"
      // 0a2: checkcast java/lang/String
      // 0a5: invokestatic org/rusherhack/core/animation/Animation.$ (Ljava/lang/String;)Ljava/lang/String;
      // 0a8: checkcast java/lang/String
      // 0ab: invokestatic net/minecraft/class_2561.method_43470 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 0ae: ldc "\u0004x *<e0*6\u007f7oes*\u007fe}$d1*1een,y&e+d i15"
      // 0b0: checkcast java/lang/String
      // 0b3: invokestatic org/rusherhack/client/api/render/RenderContext.$ (Ljava/lang/String;)Ljava/lang/String;
      // 0b6: checkcast java/lang/String
      // 0b9: invokestatic net/minecraft/class_2561.method_43470 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 0bc: invokespecial net/minecraft/class_410.<init> (Lit/unimi/dsi/fastutil/booleans/BooleanConsumer;Lnet/minecraft/class_2561;Lnet/minecraft/class_2561;)V
      // 0bf: checkcast net/minecraft/class_437
      // 0c2: invokestatic net/minecraft/class_310.method_1507 (Lnet/minecraft/class_437;)V
      // 0c5: return
      // 0c6: goto 04a
      // 0c9: aload 5
      // 0cb: checkcast org/rusherhack/client/impl/x
      // 0ce: getfield org/rusherhack/client/impl/x.ɩ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0d1: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0d4: checkcast java/lang/Boolean
      // 0d7: invokestatic java/lang/Boolean.booleanValue ()Z
      // 0da: ifne 0e5
      // 0dd: return
      // 0de: checkcast net/minecraft/class_151
      // 0e1: invokestatic org/rusherhack/client/impl/x.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e4: athrow
      // 0e5: aload 1
      // 0e6: bipush 3
      // 0e7: bipush 5
      // 0e8: iand
      // 0e9: dup
      // 0ea: dup
      // 0eb: pop2
      // 0ec: invokestatic org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // 0ef: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0f2: checkcast net/minecraft/class_310
      // 0f5: getfield net/minecraft/class_310.field_1755 Lnet/minecraft/class_437;
      // 0f8: astore 0
      // 0f9: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0fc: new net/minecraft/class_410
      // 0ff: dup
      // 100: aload 5
      // 102: aload 0
      // 103: astore 9
      // 105: astore 8
      // 107: aload 8
      // 109: aload 9
      // 10b: invokedynamic accept (Lorg/rusherhack/client/impl/x;Lnet/minecraft/class_437;)Lit/unimi/dsi/fastutil/booleans/BooleanConsumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Z)V, org/rusherhack/client/impl/x.lambda$wrap$1 (Lorg/rusherhack/client/impl/x;Lnet/minecraft/class_437;Z)V, (Z)V ]
      // 110: ldc "F\u0010h\u0011u\u0007o\n|\u0001v?=#s\u0016t3h\u000bi"
      // 112: checkcast java/lang/String
      // 115: invokestatic org/rusherhack/core/animation/Animation.$ (Ljava/lang/String;)Ljava/lang/String;
      // 118: checkcast java/lang/String
      // 11b: invokestatic net/minecraft/class_2561.method_43470 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 11e: ldc "K7oes*\u007fey0x *<e0*2k+~e~**4\u007f,~e~-oem$g 5"
      // 120: checkcast java/lang/String
      // 123: invokestatic org/rusherhack/client/api/render/RenderContext.$ (Ljava/lang/String;)Ljava/lang/String;
      // 126: checkcast java/lang/String
      // 129: invokestatic net/minecraft/class_2561.method_43470 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 12c: invokespecial net/minecraft/class_410.<init> (Lit/unimi/dsi/fastutil/booleans/BooleanConsumer;Lnet/minecraft/class_2561;Lnet/minecraft/class_2561;)V
      // 12f: checkcast net/minecraft/class_437
      // 132: invokestatic net/minecraft/class_310.method_1507 (Lnet/minecraft/class_437;)V
      // 135: return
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
