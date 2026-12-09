package org.rusherhack.client.impl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.class_151;
import org.rusherhack.client.api.ui.window.content.ListItemContent;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.context.ContextAction;
import org.rusherhack.client.api.ui.window.view.ListView;
import org.rusherhack.client.api.ui.window.view.ListView$Column;
import org.rusherhack.core.command.processing.CommandProcessingSink;

public final class ListItemContent$6 extends ListItemContent {
   public final JsonSerializableImpl A;
   private static final Map f = new HashMap(13);

   @Override
   public String getAsString(ListView$Column param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IllegalStateException: Invalid switch case set: [[const(0)], [const(1)], [null]] for selector of type Ljava/lang/String;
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
      // 004: invokestatic org/rusherhack/client/impl/ResizeableWindowImpl3.Σ ()Z
      // 007: aload 0
      // 008: invokestatic org/rusherhack/client/api/ui/window/view/ListView$Column.getName ()Ljava/lang/String;
      // 00b: invokestatic java/lang/String.toLowerCase ()Ljava/lang/String;
      // 00e: astore 0
      // 00f: istore 4
      // 011: bipush -1
      // 012: bipush 1
      // 013: dup
      // 014: pop2
      // 015: istore 5
      // 017: aload 0
      // 018: invokestatic java/lang/String.hashCode ()I
      // 01b: lookupswitch 139 2 3373707 25 1955165959 91
      // 034: aload 0
      // 035: goto 03f
      // 038: checkcast net/minecraft/class_151
      // 03b: invokestatic org/rusherhack/client/impl/ListItemContent$6.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 03e: athrow
      // 03f: bipush 0
      // 040: ifne 03f
      // 043: ldc "'\u0010$\u0014"
      // 045: checkcast java/lang/String
      // 048: invokestatic org/rusherhack/core/command/processing/CommandProcessingSink.$ (Ljava/lang/String;)Ljava/lang/String;
      // 04b: invokestatic java/lang/String.equals (Ljava/lang/Object;)Z
      // 04e: iload 4
      // 050: ifeq 073
      // 053: goto 05d
      // 056: checkcast net/minecraft/class_151
      // 059: invokestatic org/rusherhack/client/impl/ListItemContent$6.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 05c: athrow
      // 05d: ifeq 0a6
      // 060: goto 06a
      // 063: checkcast net/minecraft/class_151
      // 066: invokestatic org/rusherhack/client/impl/ListItemContent$6.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 069: athrow
      // 06a: bipush 3
      // 06b: bipush 2
      // 06c: ishr
      // 06d: bipush 1
      // 06e: dup
      // 06f: pop2
      // 070: dup
      // 071: istore 5
      // 073: goto 0a8
      // 076: aload 0
      // 077: ldc "Y9F,\u0015-F=Q"
      // 079: checkcast java/lang/String
      // 07c: invokestatic org/rusherhack/client/impl/render/ModuleCommand$2.Ǥ (Ljava/lang/String;)Ljava/lang/String;
      // 07f: invokestatic java/lang/String.equals (Ljava/lang/Object;)Z
      // 082: iload 4
      // 084: ifeq 0a4
      // 087: ifeq 0a6
      // 08a: goto 094
      // 08d: checkcast net/minecraft/class_151
      // 090: invokestatic org/rusherhack/client/impl/ListItemContent$6.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 093: athrow
      // 094: bipush 3
      // 095: bipush 1
      // 096: ishr
      // 097: dup
      // 098: dup
      // 099: pop2
      // 09a: goto 0a4
      // 09d: checkcast net/minecraft/class_151
      // 0a0: invokestatic org/rusherhack/client/impl/ListItemContent$6.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0a3: athrow
      // 0a4: istore 5
      // 0a6: iload 5
      // 0a8: lookupswitch 143 2 0 28 1 120
      // 0c4: aload 1
      // 0c5: bipush 0
      // 0c6: ifne 11d
      // 0c9: checkcast org/rusherhack/client/impl/ListItemContent$6
      // 0cc: getfield org/rusherhack/client/impl/ListItemContent$6.A Lorg/rusherhack/client/impl/JsonSerializableImpl;
      // 0cf: checkcast org/rusherhack/client/impl/JsonSerializableImpl
      // 0d2: getfield org/rusherhack/client/impl/JsonSerializableImpl.П Ljava/lang/String;
      // 0d5: iload 4
      // 0d7: ifeq 11c
      // 0da: goto 0e4
      // 0dd: checkcast net/minecraft/class_151
      // 0e0: invokestatic org/rusherhack/client/impl/ListItemContent$6.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e3: athrow
      // 0e4: ldc "1"
      // 0e6: checkcast java/lang/String
      // 0e9: invokestatic org/rusherhack/core/command/processing/CommandProcessingSink.$ (Ljava/lang/String;)Ljava/lang/String;
      // 0ec: checkcast java/lang/CharSequence
      // 0ef: invokestatic java/lang/String.contains (Ljava/lang/CharSequence;)Z
      // 0f2: ifeq 10f
      // 0f5: goto 0ff
      // 0f8: checkcast net/minecraft/class_151
      // 0fb: invokestatic org/rusherhack/client/impl/ListItemContent$6.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0fe: athrow
      // 0ff: ldc "rP5T1YxG=Q9V,P<\u001f"
      // 101: checkcast java/lang/String
      // 104: invokestatic org/rusherhack/client/impl/render/ModuleCommand$2.Ǥ (Ljava/lang/String;)Ljava/lang/String;
      // 107: areturn
      // 108: checkcast net/minecraft/class_151
      // 10b: invokestatic org/rusherhack/client/impl/ListItemContent$6.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 10e: athrow
      // 10f: aload 1
      // 110: checkcast org/rusherhack/client/impl/ListItemContent$6
      // 113: getfield org/rusherhack/client/impl/ListItemContent$6.A Lorg/rusherhack/client/impl/JsonSerializableImpl;
      // 116: checkcast org/rusherhack/client/impl/JsonSerializableImpl
      // 119: getfield org/rusherhack/client/impl/JsonSerializableImpl.П Ljava/lang/String;
      // 11c: areturn
      // 11d: goto 0c5
      // 120: getstatic org/rusherhack/client/impl/JsonSerializableImpl.Ы Ljava/text/SimpleDateFormat;
      // 123: aload 1
      // 124: checkcast org/rusherhack/client/impl/ListItemContent$6
      // 127: getfield org/rusherhack/client/impl/ListItemContent$6.A Lorg/rusherhack/client/impl/JsonSerializableImpl;
      // 12a: checkcast org/rusherhack/client/impl/JsonSerializableImpl
      // 12d: getfield org/rusherhack/client/impl/JsonSerializableImpl.Қ Ljava/util/Date;
      // 130: checkcast java/util/Date
      // 133: invokestatic java/text/SimpleDateFormat.format (Ljava/util/Date;)Ljava/lang/String;
      // 136: areturn
      // 137: ldc "'\u0004%\u001d"
      // 139: checkcast java/lang/String
      // 13c: invokestatic org/rusherhack/core/command/processing/CommandProcessingSink.$ (Ljava/lang/String;)Ljava/lang/String;
      // 13f: areturn
   }

   public ListItemContent$6(JsonSerializableImpl var1, ListView<ListItemContent$6> var2) {
      JsonSerializableImpl var3 = var1;
      ListItemContent$6 var5 = this;
      this(ResizeableWindowImpl.ƈ, var2);
      var5.A = var3;
      ArrayList var4 = new ArrayList();
      List.add(new ContextAction(CommandProcessingSink.$("=&\u0016 \u001f"), () -> {
         org.rusherhack.client.RusherhackImpl49.Module_4E234A();
         RusherhackImpl10.ClickableImpl(this.A);
      }));
      List.add(new ContextAction(org.rusherhack.client.impl.render.RenderImpl3.Ǥ("\u001cP4P,P"), () -> {
         org.rusherhack.client.RusherhackImpl49.Module_4E234A();
         RusherhackImpl10.namemcCommand(this.A);
      }));
      ContextAction var10003 = new ContextAction();
      String var10005;
      ListItemContent$6 var10006;
      if (var5.A.Ķ) {
         var10005 = CommandProcessingSink.$("#,\u001c&\u0007,Q/\u0003&\u001ci\u0017(\u0007&\u0003 \u0005,\u0002");
         var10006 = var5;
      } else {
         var10005 = org.rusherhack.client.impl.render.RenderImpl3.Ǥ("\u0019Q<\u0015,ZxS9C7G1A=F");
         var10006 = var5;
      }

      this(var10005, () -> {
         boolean var3x = ResizeableWindowImpl3.FileOutput$2();
         int var10001;
         if (!this.A.Ķ) {
            var10001 = 5 >> 2;
            int var10003x = 5 >> 2;
         } else {
            var10001 = 0;
            boolean var9 = true;
         }

         int var8 = var10001;
         this.A.Ķ = (var8 != 0);
         ResizeableWindowImpl.ColorSetting$10();
      });
      List.add(var10003);
      WindowContent.setContextMenu(var4);
   }

   @Override
   public void onDoubleClick() {
      org.rusherhack.client.RusherhackImpl49.Module_4E234A();
      RusherhackImpl10.ClickableImpl(this.A);
   }

   private static class_151 b(class_151 var0) {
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
