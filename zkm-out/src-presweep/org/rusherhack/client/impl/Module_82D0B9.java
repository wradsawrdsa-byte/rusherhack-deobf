package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.DrawMode;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.EnumSetting;

public final class Module_82D0B9 extends ToggleableModule {
   private float Ɉ;
   private float ʲ;
   private final EnumSetting<C_0104> Ɨ = new EnumSetting<>(DrawMode.$("Ih`b"), C_0104.NORMAL);
   private static final long a = 71854654774732L;
   private static final Map e = new HashMap(13);
   private static final long f;

   public Module_82D0B9() {
      super(
         DrawMode.$("IkAkugbVhpfpb"),
         org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56(
            "H\u0007}\u0003}\u001bl\u00068\u0001p\u00108\u0006}\u0007n\u0010jU~\u0007w\u00188\u0007w\u0001y\u0001q\u001b\u007fUa\u001am"
         ),
         ModuleCategory.MISC
      );
   }

   @Subscribe(stage = Stage.ALL)
   private void Rusherhack$105(EventPacket$Receive param1) {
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
      // 000: invokestatic org/rusherhack/client/impl/RusherhackImpl33.RusherhackImpl10 ()I
      // 003: istore 4
      // 005: aload 0
      // 006: astore 5
      // 008: aload 1
      // 009: invokestatic org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 00c: dup
      // 00d: astore 0
      // 00e: iload 4
      // 010: ifne 02e
      // 013: instanceof net/minecraft/class_2708
      // 016: ifeq 037
      // 019: goto 023
      // 01c: checkcast net/minecraft/class_151
      // 01f: invokestatic org/rusherhack/client/impl/Module_82D0B9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 022: athrow
      // 023: aload 0
      // 024: goto 02e
      // 027: checkcast net/minecraft/class_151
      // 02a: invokestatic org/rusherhack/client/impl/Module_82D0B9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 02d: athrow
      // 02e: checkcast net/minecraft/class_2708
      // 031: pop
      // 032: iload 4
      // 034: ifeq 03f
      // 037: return
      // 038: checkcast net/minecraft/class_151
      // 03b: invokestatic org/rusherhack/client/impl/Module_82D0B9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 03e: athrow
      // 03f: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 042: checkcast net/minecraft/class_310
      // 045: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 048: iload 4
      // 04a: ifne 06d
      // 04d: ifnull 08c
      // 050: goto 05a
      // 053: checkcast net/minecraft/class_151
      // 056: invokestatic org/rusherhack/client/impl/Module_82D0B9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 059: athrow
      // 05a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 05d: checkcast net/minecraft/class_310
      // 060: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 063: goto 06d
      // 066: checkcast net/minecraft/class_151
      // 069: invokestatic org/rusherhack/client/impl/Module_82D0B9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 06c: athrow
      // 06d: checkcast net/minecraft/class_746
      // 070: getfield net/minecraft/class_746.field_6012 I
      // 073: iload 4
      // 075: ifne 09f
      // 078: getstatic org/rusherhack/client/impl/Module_82D0B9.f J
      // 07b: l2i
      // 07c: bipush 1
      // 07d: dup
      // 07e: pop2
      // 07f: if_icmpge 094
      // 082: goto 08c
      // 085: checkcast net/minecraft/class_151
      // 088: invokestatic org/rusherhack/client/impl/Module_82D0B9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 08b: athrow
      // 08c: return
      // 08d: checkcast net/minecraft/class_151
      // 090: invokestatic org/rusherhack/client/impl/Module_82D0B9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 093: athrow
      // 094: getstatic org/rusherhack/client/impl/Ӓ.Ѩ [I
      // 097: aload 1
      // 098: invokestatic org/rusherhack/core/event/type/Event.getStage ()Lorg/rusherhack/core/event/stage/Stage;
      // 09b: invokestatic org/rusherhack/core/event/stage/Stage.ordinal ()I
      // 09e: iaload
      // 09f: lookupswitch 100 2 1 25 2 87
      // 0b8: aload 5
      // 0ba: bipush 0
      // 0bb: ifne 0f3
      // 0be: dup
      // 0bf: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0c2: checkcast net/minecraft/class_310
      // 0c5: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0c8: invokestatic net/minecraft/class_746.method_36454 ()F
      // 0cb: fstore 10
      // 0cd: checkcast org/rusherhack/client/impl/Module_82D0B9
      // 0d0: fload 10
      // 0d2: putfield org/rusherhack/client/impl/Module_82D0B9.Ɉ F
      // 0d5: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0d8: checkcast net/minecraft/class_310
      // 0db: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0de: invokestatic net/minecraft/class_746.method_36455 ()F
      // 0e1: fstore 11
      // 0e3: checkcast org/rusherhack/client/impl/Module_82D0B9
      // 0e6: fload 11
      // 0e8: putfield org/rusherhack/client/impl/Module_82D0B9.ʲ F
      // 0eb: return
      // 0ec: checkcast net/minecraft/class_151
      // 0ef: invokestatic org/rusherhack/client/impl/Module_82D0B9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0f2: athrow
      // 0f3: goto 0ba
      // 0f6: aload 5
      // 0f8: invokedynamic run (Lorg/rusherhack/client/impl/Module_82D0B9;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, org/rusherhack/client/impl/Module_82D0B9.lambda$onPacketReceive$0 ()V, ()V ]
      // 0fd: checkcast java/lang/Runnable
      // 100: invokestatic org/rusherhack/client/api/RusherHackAPI.schedule (Ljava/lang/Runnable;)V
      // 103: return
   }

   static {
      long var5 = a ^ 81213459940679L;
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = 2424601884825736884L;
      int var4 = (int)var0.doFinal(new byte[]{(byte)(var2 >>> 56), (byte)(var2 >>> 48), (byte)(var2 >>> 40), (byte)(var2 >>> 32), (byte)(var2 >>> 24), (byte)(var2 >>> 16), (byte)(var2 >>> 8), (byte)var2});
      long var7 = (((Object[])var4)[0] & 255L) << 56 | (((Object[])var4)[1] & 255L) << 48 | (((Object[])var4)[2] & 255L) << 40 | (((Object[])var4)[3] & 255L) << 32 | (((Object[])var4)[4] & 255L) << 24 | (((Object[])var4)[5] & 255L) << 16 | (((Object[])var4)[6] & 255L) << 8 | ((Object[])var4)[7] & 255L;
      int var10001 = -1;
      f = var7;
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
