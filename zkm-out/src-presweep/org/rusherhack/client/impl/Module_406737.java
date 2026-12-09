package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_151;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.objects.Scrollbar;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;

public final class Module_406737 extends ToggleableModule {
   private final EnumSetting<Ư> È;
   private static final Map e = new HashMap(13);

   public Module_406737() {
      int var10001 = 2 ^ 3;
      super(Scrollbar.$("\u000fR:U\u0002Y8U:]:U!R"), org.rusherhack.client.RusherhackImpl15.CommandImpl4("OPpZkPn\u0015i]x\u0015qPk\\iTi\\r[=P{SxVi"), ModuleCategory.PLAYER);
      this.È = new EnumSetting<>(Scrollbar.$("\u0003S*Y"), org.rusherhack.client.RusherhackImpl15.CommandImpl4("t~AtZs\u0015iTvPs\u0015j]x[=YxCtA|AtZs\u0015tF=T~AtCx"), Ư.REMOVE);
      int var10003 = 1;
      Setting[] var1 = new Setting[var10001];
      var10003 = true;
      var10003 = 5 >> 3;
      boolean var10005 = true;
      var1[var10003] = this.È;
      Module.registerSettings(var1);
   }

   @Override
   public String getMetadata() {
      return EnumSetting.getDisplayValue();
   }

   @Subscribe
   private void Module_83DB6A(EventUpdate param1) {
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
      // 000: invokestatic org/rusherhack/client/impl/AutoEat.Ō ()I
      // 003: istore 4
      // 005: aload 0
      // 006: aload 1
      // 007: astore 0
      // 008: astore 1
      // 009: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 00c: checkcast net/minecraft/class_310
      // 00f: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 012: getstatic net/minecraft/class_1294.field_5902 Lnet/minecraft/class_6880;
      // 015: checkcast net/minecraft/class_6880
      // 018: invokestatic net/minecraft/class_746.method_6059 (Lnet/minecraft/class_6880;)Z
      // 01b: iload 4
      // 01d: ifne 047
      // 020: ifeq 18d
      // 023: goto 02d
      // 026: checkcast net/minecraft/class_151
      // 029: invokestatic org/rusherhack/client/impl/Module_406737.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 02c: athrow
      // 02d: aload 1
      // 02e: checkcast org/rusherhack/client/impl/Module_406737
      // 031: getfield org/rusherhack/client/impl/Module_406737.È Lorg/rusherhack/core/setting/EnumSetting;
      // 034: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 037: checkcast org/rusherhack/client/impl/Ư
      // 03a: invokestatic org/rusherhack/client/impl/Ư.ordinal ()I
      // 03d: goto 047
      // 040: checkcast net/minecraft/class_151
      // 043: invokestatic org/rusherhack/client/impl/Module_406737.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 046: athrow
      // 047: lookupswitch 326 2 0 25 1 56
      // 060: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 063: bipush 0
      // 064: ifne 063
      // 067: checkcast net/minecraft/class_310
      // 06a: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 06d: getstatic net/minecraft/class_1294.field_5902 Lnet/minecraft/class_6880;
      // 070: checkcast net/minecraft/class_6880
      // 073: invokestatic net/minecraft/class_746.method_6016 (Lnet/minecraft/class_6880;)Z
      // 076: pop
      // 077: return
      // 078: checkcast net/minecraft/class_151
      // 07b: invokestatic org/rusherhack/client/impl/Module_406737.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 07e: athrow
      // 07f: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 082: checkcast net/minecraft/class_310
      // 085: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 088: invokestatic net/minecraft/class_746.method_31549 ()Lnet/minecraft/class_1656;
      // 08b: bipush 3
      // 08c: bipush 3
      // 08d: ixor
      // 08e: bipush 1
      // 08f: dup
      // 090: pop2
      // 091: istore 11
      // 093: checkcast net/minecraft/class_1656
      // 096: iload 11
      // 098: putfield net/minecraft/class_1656.field_7479 Z
      // 09b: dconst_0
      // 09c: dstore 5
      // 09e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0a1: checkcast net/minecraft/class_310
      // 0a4: getfield net/minecraft/class_310.field_1690 Lnet/minecraft/class_315;
      // 0a7: checkcast net/minecraft/class_315
      // 0aa: getfield net/minecraft/class_315.field_1903 Lnet/minecraft/class_304;
      // 0ad: invokestatic net/minecraft/class_304.method_1434 ()Z
      // 0b0: iload 4
      // 0b2: ifne 125
      // 0b5: ifeq 0fa
      // 0b8: goto 0c2
      // 0bb: checkcast net/minecraft/class_151
      // 0be: invokestatic org/rusherhack/client/impl/Module_406737.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c1: athrow
      // 0c2: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0c5: checkcast net/minecraft/class_310
      // 0c8: getfield net/minecraft/class_310.field_1690 Lnet/minecraft/class_315;
      // 0cb: checkcast net/minecraft/class_315
      // 0ce: getfield net/minecraft/class_315.field_1832 Lnet/minecraft/class_304;
      // 0d1: invokestatic net/minecraft/class_304.method_1434 ()Z
      // 0d4: iload 4
      // 0d6: ifne 125
      // 0d9: goto 0e3
      // 0dc: checkcast net/minecraft/class_151
      // 0df: invokestatic org/rusherhack/client/impl/Module_406737.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e2: athrow
      // 0e3: ifne 0fa
      // 0e6: goto 0f0
      // 0e9: checkcast net/minecraft/class_151
      // 0ec: invokestatic org/rusherhack/client/impl/Module_406737.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ef: athrow
      // 0f0: ldc2_w 0.1
      // 0f3: dstore 5
      // 0f5: iload 4
      // 0f7: ifeq 15b
      // 0fa: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0fd: iload 4
      // 0ff: ifne 15e
      // 102: goto 10c
      // 105: checkcast net/minecraft/class_151
      // 108: invokestatic org/rusherhack/client/impl/Module_406737.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 10b: athrow
      // 10c: checkcast net/minecraft/class_310
      // 10f: getfield net/minecraft/class_310.field_1690 Lnet/minecraft/class_315;
      // 112: checkcast net/minecraft/class_315
      // 115: getfield net/minecraft/class_315.field_1832 Lnet/minecraft/class_304;
      // 118: invokestatic net/minecraft/class_304.method_1434 ()Z
      // 11b: goto 125
      // 11e: checkcast net/minecraft/class_151
      // 121: invokestatic org/rusherhack/client/impl/Module_406737.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 124: athrow
      // 125: ifeq 15b
      // 128: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 12b: iload 4
      // 12d: ifne 15e
      // 130: goto 13a
      // 133: checkcast net/minecraft/class_151
      // 136: invokestatic org/rusherhack/client/impl/Module_406737.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 139: athrow
      // 13a: checkcast net/minecraft/class_310
      // 13d: getfield net/minecraft/class_310.field_1690 Lnet/minecraft/class_315;
      // 140: checkcast net/minecraft/class_315
      // 143: getfield net/minecraft/class_315.field_1903 Lnet/minecraft/class_304;
      // 146: invokestatic net/minecraft/class_304.method_1434 ()Z
      // 149: ifne 15b
      // 14c: goto 156
      // 14f: checkcast net/minecraft/class_151
      // 152: invokestatic org/rusherhack/client/impl/Module_406737.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 155: athrow
      // 156: ldc2_w -0.15
      // 159: dstore 5
      // 15b: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 15e: checkcast net/minecraft/class_310
      // 161: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 164: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 167: checkcast net/minecraft/class_310
      // 16a: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 16d: invokestatic net/minecraft/class_746.method_18798 ()Lnet/minecraft/class_243;
      // 170: checkcast net/minecraft/class_243
      // 173: getfield net/minecraft/class_243.field_1352 D
      // 176: dload 5
      // 178: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 17b: checkcast net/minecraft/class_310
      // 17e: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 181: invokestatic net/minecraft/class_746.method_18798 ()Lnet/minecraft/class_243;
      // 184: checkcast net/minecraft/class_243
      // 187: getfield net/minecraft/class_243.field_1350 D
      // 18a: invokestatic net/minecraft/class_746.method_18800 (DDD)V
      // 18d: return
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
