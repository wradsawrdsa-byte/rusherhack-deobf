package org.rusherhack.client;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.class_151;
import net.minecraft.class_2583;
import net.minecraft.class_5224;
import net.minecraft.class_5251;

public final class RusherhackImpl20 implements class_5224 {
   public final List<Rusherhack$45> Ř;
   private final int RusherhackImpl45;
   private StringBuilder ҏ;
   private class_5251 А;
   private final StringBuilder Ԅ;
   private static final Map d = new HashMap(13);

   public RusherhackImpl20(int var1) {
      int var11 = var1;
      RusherhackImpl20 var12 = this;
      AutoCloseableImpl.Rusherhack$42();
      super();
      var12.Ř = new ArrayList<>();
      Object var9 = null;
      var12.А = (class_5251)var9;
      StringBuilder var10 = new StringBuilder();
      var12.ҏ = var10;
      var12.Ԅ = new StringBuilder();
      var12.RusherhackImpl45 = var11;
   }

   public String C_0573() {
      return StringBuilder.toString();
   }

   public List<Rusherhack$45> Ћ() {
      int[] var3 = AutoCloseableImpl.Rusherhack$42();
      Object var10000 = this;
      if (var3 != null) {
         var10000 = this.ҏ;
         if (!StringBuilder.isEmpty()) {
            Rusherhack$45 var10003 = new Rusherhack$45();
            StringBuilder var10004 = this.ҏ;
            String var10005 = StringBuilder.toString();
            class_5251 var10006;
            if (this.А == null) {
               var10006 = this.RusherhackImpl45;
            } else {
               var10006 = this.А;
               class_5251.method_27716();
            }

            this(var10005, (int)var10006);
            List.add(var10003);
         }
      }

      return ((RusherhackImpl20)var10000).Ř;
   }

   @Override
   public boolean accept(int param1, class_2583 param2, int param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IllegalStateException: Invalid switch case set: [[const(9)], [const(13)], [null]] for selector of type --null--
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
      // 001: aload 2
      // 002: astore 0
      // 003: astore 2
      // 004: invokestatic org/rusherhack/client/AutoCloseableImpl.Rusherhack$42 ()[I
      // 007: iload 3
      // 008: i2c
      // 009: istore 1
      // 00a: astore 6
      // 00c: aload 0
      // 00d: invokestatic net/minecraft/class_2583.method_10973 ()Lnet/minecraft/class_5251;
      // 010: dup
      // 011: astore 0
      // 012: aload 2
      // 013: checkcast org/rusherhack/client/RusherhackImpl20
      // 016: getfield org/rusherhack/client/RusherhackImpl20.А Lnet/minecraft/class_5251;
      // 019: if_acmpeq 0ae
      // 01c: aload 2
      // 01d: aload 6
      // 01f: ifnull 0a3
      // 022: goto 02c
      // 025: checkcast net/minecraft/class_151
      // 028: invokestatic org/rusherhack/client/RusherhackImpl20.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 02b: athrow
      // 02c: checkcast org/rusherhack/client/RusherhackImpl20
      // 02f: getfield org/rusherhack/client/RusherhackImpl20.ҏ Ljava/lang/StringBuilder;
      // 032: invokestatic java/lang/StringBuilder.isEmpty ()Z
      // 035: ifne 0a2
      // 038: goto 042
      // 03b: checkcast net/minecraft/class_151
      // 03e: invokestatic org/rusherhack/client/RusherhackImpl20.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 041: athrow
      // 042: aload 2
      // 043: checkcast org/rusherhack/client/RusherhackImpl20
      // 046: getfield org/rusherhack/client/RusherhackImpl20.Ř Ljava/util/List;
      // 049: new org/rusherhack/client/Rusherhack$45
      // 04c: dup
      // 04d: aload 2
      // 04e: checkcast org/rusherhack/client/RusherhackImpl20
      // 051: getfield org/rusherhack/client/RusherhackImpl20.ҏ Ljava/lang/StringBuilder;
      // 054: invokestatic java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 057: aload 2
      // 058: checkcast org/rusherhack/client/RusherhackImpl20
      // 05b: getfield org/rusherhack/client/RusherhackImpl20.А Lnet/minecraft/class_5251;
      // 05e: ifnonnull 07c
      // 061: goto 06b
      // 064: checkcast net/minecraft/class_151
      // 067: invokestatic org/rusherhack/client/RusherhackImpl20.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 06a: athrow
      // 06b: aload 2
      // 06c: checkcast org/rusherhack/client/RusherhackImpl20
      // 06f: getfield org/rusherhack/client/RusherhackImpl20.RusherhackImpl45 I
      // 072: goto 086
      // 075: checkcast net/minecraft/class_151
      // 078: invokestatic org/rusherhack/client/RusherhackImpl20.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 07b: athrow
      // 07c: aload 2
      // 07d: checkcast org/rusherhack/client/RusherhackImpl20
      // 080: getfield org/rusherhack/client/RusherhackImpl20.А Lnet/minecraft/class_5251;
      // 083: invokestatic net/minecraft/class_5251.method_27716 ()I
      // 086: invokespecial org/rusherhack/client/Rusherhack$45.<init> (Ljava/lang/String;I)V
      // 089: invokestatic java/util/List.add (Ljava/lang/Object;)Z
      // 08c: new java/lang/StringBuilder
      // 08f: aload 2
      // 090: dup_x1
      // 091: dup
      // 092: pop2
      // 093: dup
      // 094: invokespecial java/lang/StringBuilder.<init> ()V
      // 097: astore 11
      // 099: checkcast org/rusherhack/client/RusherhackImpl20
      // 09c: aload 11
      // 09e: putfield org/rusherhack/client/RusherhackImpl20.ҏ Ljava/lang/StringBuilder;
      // 0a1: pop
      // 0a2: aload 2
      // 0a3: aload 0
      // 0a4: astore 12
      // 0a6: checkcast org/rusherhack/client/RusherhackImpl20
      // 0a9: aload 12
      // 0ab: putfield org/rusherhack/client/RusherhackImpl20.А Lnet/minecraft/class_5251;
      // 0ae: iload 3
      // 0af: aload 6
      // 0b1: ifnull 136
      // 0b4: lookupswitch 101 2 9 35 13 96
      // 0d0: checkcast net/minecraft/class_151
      // 0d3: invokestatic org/rusherhack/client/RusherhackImpl20.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d6: athrow
      // 0d7: aload 2
      // 0d8: bipush 0
      // 0d9: ifne 0d8
      // 0dc: checkcast org/rusherhack/client/RusherhackImpl20
      // 0df: getfield org/rusherhack/client/RusherhackImpl20.ҏ Ljava/lang/StringBuilder;
      // 0e2: ldc "MXM"
      // 0e4: checkcast java/lang/String
      // 0e7: invokestatic org/rusherhack/core/utils/Version.$ (Ljava/lang/String;)Ljava/lang/String;
      // 0ea: checkcast java/lang/String
      // 0ed: invokestatic java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0f0: aload 2
      // 0f1: checkcast org/rusherhack/client/RusherhackImpl20
      // 0f4: getfield org/rusherhack/client/RusherhackImpl20.Ԅ Ljava/lang/StringBuilder;
      // 0f7: ldc "\u001cn\u001c"
      // 0f9: checkcast java/lang/String
      // 0fc: invokestatic org/rusherhack/client/api/utils/objects/Scrollbar.$ (Ljava/lang/String;)Ljava/lang/String;
      // 0ff: checkcast java/lang/String
      // 102: invokestatic java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 105: pop2
      // 106: bipush 2
      // 107: bipush 3
      // 108: ixor
      // 109: dup
      // 10a: dup
      // 10b: pop2
      // 10c: ireturn
      // 10d: checkcast net/minecraft/class_151
      // 110: invokestatic org/rusherhack/client/RusherhackImpl20.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 113: athrow
      // 114: bipush 1
      // 115: dup
      // 116: dup
      // 117: pop2
      // 118: ireturn
      // 119: aload 2
      // 11a: checkcast org/rusherhack/client/RusherhackImpl20
      // 11d: getfield org/rusherhack/client/RusherhackImpl20.ҏ Ljava/lang/StringBuilder;
      // 120: iload 1
      // 121: invokestatic java/lang/StringBuilder.append (C)Ljava/lang/StringBuilder;
      // 124: aload 2
      // 125: checkcast org/rusherhack/client/RusherhackImpl20
      // 128: getfield org/rusherhack/client/RusherhackImpl20.Ԅ Ljava/lang/StringBuilder;
      // 12b: iload 1
      // 12c: invokestatic java/lang/StringBuilder.append (C)Ljava/lang/StringBuilder;
      // 12f: pop2
      // 130: bipush 2
      // 131: bipush 3
      // 132: ixor
      // 133: dup
      // 134: dup
      // 135: pop2
      // 136: ireturn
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
