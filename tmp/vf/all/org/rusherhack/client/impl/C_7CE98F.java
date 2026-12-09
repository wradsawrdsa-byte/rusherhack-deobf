package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_151;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.ui.panel.PanelBase;
import org.rusherhack.core.setting.StringSetting;
import org.rusherhack.local.LocalAccess;

public final class C_7CE98F extends ԁ<StringSetting> {
   private String Ę;
   private boolean Ҩ;
   private static final long j = C_D10D50.a(-833090894837273532L, -8516682446110108072L, MethodHandles.lookup().lookupClass()).a(119496347753938L);
   private static final Object[] l = new Object[40];
   private static final String[] m = new String[40];

   @Override
   public String Ъ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_7CE98F.j J
      // 03: ldc2_w 102008554133657
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 6762993198601391906
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_1842E9.Д ()Z
      // 11: istore 3
      // 12: aload 0
      // 13: iload 3
      // 14: ifeq 44
      // 17: ldc2_w 6762124367585156788
      // 1a: lload 1
      // 1b: pop2
      // 1c: pop2
      // 1d: getfield org/rusherhack/client/impl/C_7CE98F.Ҩ Z
      // 20: ifeq 43
      // 23: goto 33
      // 26: ldc2_w 6761773668808010562
      // 29: lload 1
      // 2a: pop2
      // 2b: pop2
      // 2c: checkcast net/minecraft/class_151
      // 2f: invokestatic org/rusherhack/client/impl/C_7CE98F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 32: athrow
      // 33: ldc ""
      // 35: areturn
      // 36: ldc2_w 6761773668808010562
      // 39: lload 1
      // 3a: pop2
      // 3b: pop2
      // 3c: checkcast net/minecraft/class_151
      // 3f: invokestatic org/rusherhack/client/impl/C_7CE98F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 42: athrow
      // 43: aload 0
      // 44: ldc2_w 6763111314478254242
      // 47: lload 1
      // 48: pop2
      // 49: pop2
      // 4a: getfield org/rusherhack/client/impl/C_A80DA6.ƀ Lorg/rusherhack/core/setting/Setting;
      // 4d: checkcast org/rusherhack/core/setting/StringSetting
      // 50: ldc2_w 6762504974628679121
      // 53: lload 1
      // 54: pop2
      // 55: pop2
      // 56: invokevirtual org/rusherhack/core/setting/StringSetting.getDisplayValue ()Ljava/lang/String;
      // 59: areturn
   }

   @Override
   public boolean charTyped(char param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_7CE98F.j J
      // 03: ldc2_w 6140020409905
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 248440323114176906
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_1842E9.Д ()Z
      // 11: istore 4
      // 13: aload 0
      // 14: iload 1
      // 15: istore 0
      // 16: astore 1
      // 17: aload 1
      // 18: ldc2_w 252128031491178524
      // 1b: lload 2
      // 1c: pop2
      // 1d: pop2
      // 1e: getfield org/rusherhack/client/impl/C_7CE98F.Ҩ Z
      // 21: iload 4
      // 23: ifeq 6c
      // 26: ifeq 67
      // 29: goto 39
      // 2c: ldc2_w 251915709045175786
      // 2f: lload 2
      // 30: pop2
      // 31: pop2
      // 32: checkcast net/minecraft/class_151
      // 35: invokestatic org/rusherhack/client/impl/C_7CE98F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 38: athrow
      // 39: aload 1
      // 3a: dup
      // 3b: ldc2_w 252183650818154530
      // 3e: lload 2
      // 3f: pop2
      // 40: pop2
      // 41: getfield org/rusherhack/client/impl/C_7CE98F.Ę Ljava/lang/String;
      // 44: iload 0
      // 45: invokedynamic makeConcatWithConstants (Ljava/lang/String;C)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 4a: ldc2_w 252183650818154530
      // 4d: lload 2
      // 4e: pop2
      // 4f: pop2
      // 50: putfield org/rusherhack/client/impl/C_7CE98F.Ę Ljava/lang/String;
      // 53: bipush 3
      // 54: bipush 5
      // 55: iand
      // 56: dup
      // 57: dup
      // 58: pop2
      // 59: ireturn
      // 5a: ldc2_w 251915709045175786
      // 5d: lload 2
      // 5e: pop2
      // 5f: pop2
      // 60: checkcast net/minecraft/class_151
      // 63: invokestatic org/rusherhack/client/impl/C_7CE98F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 66: athrow
      // 67: aload 1
      // 68: iload 0
      // 69: invokespecial org/rusherhack/client/impl/C_A80DA6.charTyped (C)Z
      // 6c: ireturn
   }

   @Override
   public boolean keyTyped(int param1, int param2, int param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_7CE98F.j J
      // 003: ldc2_w 102979859738227
      // 006: lxor
      // 007: lstore 4
      // 009: ldc2_w 3115763100468830007
      // 00c: lload 4
      // 00e: pop2
      // 00f: pop2
      // 010: invokestatic org/rusherhack/client/impl/C_1842E9.İ ()Z
      // 013: istore 6
      // 015: aload 0
      // 016: iload 1
      // 017: istore 0
      // 018: astore 1
      // 019: aload 1
      // 01a: ldc2_w 3115898471043459166
      // 01d: lload 4
      // 01f: pop2
      // 020: pop2
      // 021: getfield org/rusherhack/client/impl/C_7CE98F.Ҩ Z
      // 024: iload 6
      // 026: ifne 149
      // 029: ifeq 142
      // 02c: goto 03d
      // 02f: ldc2_w 3115545628004015528
      // 032: lload 4
      // 034: pop2
      // 035: pop2
      // 036: checkcast net/minecraft/class_151
      // 039: invokestatic org/rusherhack/client/impl/C_7CE98F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 03c: athrow
      // 03d: iload 0
      // 03e: iload 6
      // 040: ifne 141
      // 043: goto 054
      // 046: ldc2_w 3115545628004015528
      // 049: lload 4
      // 04b: pop2
      // 04c: pop2
      // 04d: checkcast net/minecraft/class_151
      // 050: invokestatic org/rusherhack/client/impl/C_7CE98F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 053: athrow
      // 054: tableswitch 233 256 259 46 46 233 99
      // 074: ldc2_w 3115545628004015528
      // 077: lload 4
      // 079: pop2
      // 07a: pop2
      // 07b: checkcast net/minecraft/class_151
      // 07e: invokestatic org/rusherhack/client/impl/C_7CE98F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 081: athrow
      // 082: aload 1
      // 083: bipush 0
      // 084: ifne 083
      // 087: dup
      // 088: bipush 2
      // 089: bipush 5
      // 08a: iand
      // 08b: bipush 1
      // 08c: dup
      // 08d: pop2
      // 08e: ldc2_w 3115898471043459166
      // 091: lload 4
      // 093: pop2
      // 094: pop2
      // 095: putfield org/rusherhack/client/impl/C_7CE98F.Ҩ Z
      // 098: ldc2_w 3112337384425513824
      // 09b: lload 4
      // 09d: pop2
      // 09e: pop2
      // 09f: invokevirtual org/rusherhack/client/impl/C_7CE98F.ŷ ()V
      // 0a2: bipush 3
      // 0a3: bipush 1
      // 0a4: ishr
      // 0a5: dup
      // 0a6: dup
      // 0a7: pop2
      // 0a8: ireturn
      // 0a9: ldc2_w 3115545628004015528
      // 0ac: lload 4
      // 0ae: pop2
      // 0af: pop2
      // 0b0: checkcast net/minecraft/class_151
      // 0b3: invokestatic org/rusherhack/client/impl/C_7CE98F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b6: athrow
      // 0b7: aload 1
      // 0b8: ldc2_w 3115848333250545760
      // 0bb: lload 4
      // 0bd: pop2
      // 0be: pop2
      // 0bf: getfield org/rusherhack/client/impl/C_7CE98F.Ę Ljava/lang/String;
      // 0c2: ldc2_w 3115443750235028660
      // 0c5: lload 4
      // 0c7: pop2
      // 0c8: pop2
      // 0c9: invokevirtual java/lang/String.isEmpty ()Z
      // 0cc: iload 6
      // 0ce: ifne 13c
      // 0d1: ifne 138
      // 0d4: goto 0e5
      // 0d7: ldc2_w 3115545628004015528
      // 0da: lload 4
      // 0dc: pop2
      // 0dd: pop2
      // 0de: checkcast net/minecraft/class_151
      // 0e1: invokestatic org/rusherhack/client/impl/C_7CE98F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e4: athrow
      // 0e5: aload 1
      // 0e6: ldc2_w 3115848333250545760
      // 0e9: lload 4
      // 0eb: pop2
      // 0ec: pop2
      // 0ed: getfield org/rusherhack/client/impl/C_7CE98F.Ę Ljava/lang/String;
      // 0f0: bipush 3
      // 0f1: bipush 2
      // 0f2: ishr
      // 0f3: bipush 1
      // 0f4: dup
      // 0f5: pop2
      // 0f6: aload 1
      // 0f7: dup_x2
      // 0f8: ldc2_w 3115848333250545760
      // 0fb: lload 4
      // 0fd: pop2
      // 0fe: pop2
      // 0ff: getfield org/rusherhack/client/impl/C_7CE98F.Ę Ljava/lang/String;
      // 102: ldc2_w 3115431870058462376
      // 105: lload 4
      // 107: pop2
      // 108: pop2
      // 109: invokevirtual java/lang/String.length ()I
      // 10c: bipush 2
      // 10d: bipush 3
      // 10e: ixor
      // 10f: dup
      // 110: dup
      // 111: pop2
      // 112: isub
      // 113: ldc2_w 3113040429042254619
      // 116: lload 4
      // 118: pop2
      // 119: pop2
      // 11a: invokevirtual java/lang/String.substring (II)Ljava/lang/String;
      // 11d: ldc2_w 3115848333250545760
      // 120: lload 4
      // 122: pop2
      // 123: pop2
      // 124: putfield org/rusherhack/client/impl/C_7CE98F.Ę Ljava/lang/String;
      // 127: goto 138
      // 12a: ldc2_w 3115545628004015528
      // 12d: lload 4
      // 12f: pop2
      // 130: pop2
      // 131: checkcast net/minecraft/class_151
      // 134: invokestatic org/rusherhack/client/impl/C_7CE98F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 137: athrow
      // 138: bipush 1
      // 139: dup
      // 13a: dup
      // 13b: pop2
      // 13c: ireturn
      // 13d: bipush 1
      // 13e: dup
      // 13f: dup
      // 140: pop2
      // 141: ireturn
      // 142: aload 1
      // 143: iload 0
      // 144: iload 2
      // 145: iload 3
      // 146: invokespecial org/rusherhack/client/impl/C_A80DA6.keyTyped (III)Z
      // 149: ireturn
   }

   public String Ϊ() {
      long var1 = j ^ 16182152648507L;
      long var10001 = -7893151449270128344L;
      return this.Ę;
   }

   @Override
   public boolean ф() {
      int var10000 = 3 & 4;
      boolean var10002 = true;
      return (boolean)var10000;
   }

   public C_7CE98F(PanelBase<?> var1, C_007646 var2, StringSetting var3) {
      long var4 = j ^ 72784884179905L;
      int var10003 = 3 ^ 3;
      super(var1, var2, var3);
      boolean var10005 = true;
      long var10004 = -1832970834694265364L;
      this.Ҩ = (boolean)var10003;
      long var10002 = -1833061708093225518L;
      this.Ę = "";
   }

   @Override
   public void render(RenderContext var1, double var2, double var4) {
      long var6 = j ^ 62922642484244L;
      long var10004 = -6244605761362101126L;
      PanelBase var10003 = this.getPanel();
      var10004 = -6243545418007773653L;
      var10003.getRenderer();
      long var11 = -6244605761362101126L;
      PanelBase var10002 = this.getPanel();
      long var12 = -6243199038129996369L;
      var10002.getFontRenderer();
      var10004 = -6244530181126952272L;
      int var10 = this.ԏ(var2, var4);
      long var13 = -6244974303456638143L;
      super.Ƈ = var10;
      super.render(var1, var2, var4);
   }

   public boolean Ѷ() {
      long var1 = j ^ 65046519537846L;
      long var10001 = -6487290511588596069L;
      return this.Ҩ;
   }

   private void ŷ() {
      long var1 = j ^ 79258204429207L;
      long var10001 = -7001565545424614484L;
      StringSetting var10000 = (StringSetting)super.ƀ;
      long var10002 = -7000385811924386428L;
      var10002 = -7000866543008672950L;
      var10000.setValue(this.Ę);
   }

   @Override
   public boolean mouseClicked(double param1, double param3, int param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_7CE98F.j J
      // 003: ldc2_w 407607876646
      // 006: lxor
      // 007: lstore 6
      // 009: ldc2_w -2780911205352395422
      // 00c: lload 6
      // 00e: pop2
      // 00f: pop2
      // 010: invokestatic org/rusherhack/client/impl/C_1842E9.İ ()Z
      // 013: istore 8
      // 015: aload 0
      // 016: iload 5
      // 018: istore 0
      // 019: astore 5
      // 01b: aload 5
      // 01d: dload 1
      // 01e: dload 3
      // 01f: ldc2_w -2781017722876345541
      // 022: lload 6
      // 024: pop2
      // 025: pop2
      // 026: invokevirtual org/rusherhack/client/impl/C_007646.ͷ (DD)Z
      // 029: iload 8
      // 02b: ifne 12f
      // 02e: ifeq 10d
      // 031: goto 042
      // 034: ldc2_w -2780416640958550019
      // 037: lload 6
      // 039: pop2
      // 03a: pop2
      // 03b: checkcast net/minecraft/class_151
      // 03e: invokestatic org/rusherhack/client/impl/C_7CE98F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 041: athrow
      // 042: aload 5
      // 044: dup
      // 045: ldc2_w -2780769563588060661
      // 048: lload 6
      // 04a: pop2
      // 04b: pop2
      // 04c: getfield org/rusherhack/client/impl/C_7CE98F.Ҩ Z
      // 04f: iload 8
      // 051: ifne 091
      // 054: goto 065
      // 057: ldc2_w -2780416640958550019
      // 05a: lload 6
      // 05c: pop2
      // 05d: pop2
      // 05e: checkcast net/minecraft/class_151
      // 061: invokestatic org/rusherhack/client/impl/C_7CE98F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 064: athrow
      // 065: ifne 090
      // 068: goto 079
      // 06b: ldc2_w -2780416640958550019
      // 06e: lload 6
      // 070: pop2
      // 071: pop2
      // 072: checkcast net/minecraft/class_151
      // 075: invokestatic org/rusherhack/client/impl/C_7CE98F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 078: athrow
      // 079: bipush 3
      // 07a: bipush 5
      // 07b: iand
      // 07c: dup
      // 07d: dup
      // 07e: pop2
      // 07f: goto 094
      // 082: ldc2_w -2780416640958550019
      // 085: lload 6
      // 087: pop2
      // 088: pop2
      // 089: checkcast net/minecraft/class_151
      // 08c: invokestatic org/rusherhack/client/impl/C_7CE98F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 08f: athrow
      // 090: bipush 0
      // 091: bipush 1
      // 092: dup
      // 093: pop2
      // 094: ldc2_w -2780769563588060661
      // 097: lload 6
      // 099: pop2
      // 09a: pop2
      // 09b: putfield org/rusherhack/client/impl/C_7CE98F.Ҩ Z
      // 09e: aload 5
      // 0a0: iload 8
      // 0a2: ifne 10a
      // 0a5: ldc2_w -2780769563588060661
      // 0a8: lload 6
      // 0aa: pop2
      // 0ab: pop2
      // 0ac: getfield org/rusherhack/client/impl/C_7CE98F.Ҩ Z
      // 0af: ifeq 0fd
      // 0b2: goto 0c3
      // 0b5: ldc2_w -2780416640958550019
      // 0b8: lload 6
      // 0ba: pop2
      // 0bb: pop2
      // 0bc: checkcast net/minecraft/class_151
      // 0bf: invokestatic org/rusherhack/client/impl/C_7CE98F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c2: athrow
      // 0c3: aload 5
      // 0c5: dup
      // 0c6: ldc2_w -2782035516020339683
      // 0c9: lload 6
      // 0cb: pop2
      // 0cc: pop2
      // 0cd: getfield org/rusherhack/client/impl/C_A80DA6.ƀ Lorg/rusherhack/core/setting/Setting;
      // 0d0: checkcast org/rusherhack/core/setting/StringSetting
      // 0d3: ldc2_w -2781227114089546711
      // 0d6: lload 6
      // 0d8: pop2
      // 0d9: pop2
      // 0da: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0dd: checkcast java/lang/String
      // 0e0: ldc2_w -2780714956708660683
      // 0e3: lload 6
      // 0e5: pop2
      // 0e6: pop2
      // 0e7: putfield org/rusherhack/client/impl/C_7CE98F.Ę Ljava/lang/String;
      // 0ea: aload 5
      // 0ec: goto 162
      // 0ef: ldc2_w -2780416640958550019
      // 0f2: lload 6
      // 0f4: pop2
      // 0f5: pop2
      // 0f6: checkcast net/minecraft/class_151
      // 0f9: invokestatic org/rusherhack/client/impl/C_7CE98F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0fc: athrow
      // 0fd: aload 5
      // 0ff: dup
      // 100: ldc2_w -2781989086913752779
      // 103: lload 6
      // 105: pop2
      // 106: pop2
      // 107: invokevirtual org/rusherhack/client/impl/C_7CE98F.ŷ ()V
      // 10a: goto 162
      // 10d: aload 5
      // 10f: iload 8
      // 111: ifne 156
      // 114: ldc2_w -2780769563588060661
      // 117: lload 6
      // 119: pop2
      // 11a: pop2
      // 11b: getfield org/rusherhack/client/impl/C_7CE98F.Ҩ Z
      // 11e: goto 12f
      // 121: ldc2_w -2780416640958550019
      // 124: lload 6
      // 126: pop2
      // 127: pop2
      // 128: checkcast net/minecraft/class_151
      // 12b: invokestatic org/rusherhack/client/impl/C_7CE98F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 12e: athrow
      // 12f: ifeq 160
      // 132: aload 5
      // 134: dup
      // 135: bipush 5
      // 136: bipush 3
      // 137: ishr
      // 138: bipush 1
      // 139: dup
      // 13a: pop2
      // 13b: ldc2_w -2780769563588060661
      // 13e: lload 6
      // 140: pop2
      // 141: pop2
      // 142: putfield org/rusherhack/client/impl/C_7CE98F.Ҩ Z
      // 145: goto 156
      // 148: ldc2_w -2780416640958550019
      // 14b: lload 6
      // 14d: pop2
      // 14e: pop2
      // 14f: checkcast net/minecraft/class_151
      // 152: invokestatic org/rusherhack/client/impl/C_7CE98F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 155: athrow
      // 156: ldc2_w -2781989086913752779
      // 159: lload 6
      // 15b: pop2
      // 15c: pop2
      // 15d: invokevirtual org/rusherhack/client/impl/C_7CE98F.ŷ ()V
      // 160: aload 5
      // 162: dload 1
      // 163: dload 3
      // 164: iload 0
      // 165: invokespecial org/rusherhack/client/impl/C_A80DA6.mouseClicked (DDI)Z
      // 168: ireturn
   }

   @Override
   public String Қ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_7CE98F.j J
      // 03: ldc2_w 51055754205812
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -6973955059840119345
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_1842E9.Д ()Z
      // 11: istore 3
      // 12: aload 0
      // 13: ldc2_w -6973095179526284199
      // 16: lload 1
      // 17: pop2
      // 18: pop2
      // 19: getfield org/rusherhack/client/impl/C_7CE98F.Ҩ Z
      // 1c: iload 3
      // 1d: ifeq 7a
      // 20: ifeq 50
      // 23: goto 33
      // 26: ldc2_w -6972742127644972625
      // 29: lload 1
      // 2a: pop2
      // 2b: pop2
      // 2c: checkcast net/minecraft/class_151
      // 2f: invokestatic org/rusherhack/client/impl/C_7CE98F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 32: athrow
      // 33: aload 0
      // 34: ldc2_w -6973045244740305817
      // 37: lload 1
      // 38: pop2
      // 39: pop2
      // 3a: getfield org/rusherhack/client/impl/C_7CE98F.Ę Ljava/lang/String;
      // 3d: invokedynamic makeConcatWithConstants (Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001_" ]
      // 42: areturn
      // 43: ldc2_w -6972742127644972625
      // 46: lload 1
      // 47: pop2
      // 48: pop2
      // 49: checkcast net/minecraft/class_151
      // 4c: invokestatic org/rusherhack/client/impl/C_7CE98F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4f: athrow
      // 50: aload 0
      // 51: ldc2_w -6974361402373633457
      // 54: lload 1
      // 55: pop2
      // 56: pop2
      // 57: getfield org/rusherhack/client/impl/C_A80DA6.ƀ Lorg/rusherhack/core/setting/Setting;
      // 5a: checkcast org/rusherhack/core/setting/StringSetting
      // 5d: iload 3
      // 5e: ifeq 9a
      // 61: ldc2_w -6974946806519449024
      // 64: lload 1
      // 65: pop2
      // 66: pop2
      // 67: invokevirtual org/rusherhack/core/setting/StringSetting.isNameVisible ()Z
      // 6a: goto 7a
      // 6d: ldc2_w -6972742127644972625
      // 70: lload 1
      // 71: pop2
      // 72: pop2
      // 73: checkcast net/minecraft/class_151
      // 76: invokestatic org/rusherhack/client/impl/C_7CE98F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 79: athrow
      // 7a: ifeq a4
      // 7d: aload 0
      // 7e: ldc2_w -6974361402373633457
      // 81: lload 1
      // 82: pop2
      // 83: pop2
      // 84: getfield org/rusherhack/client/impl/C_A80DA6.ƀ Lorg/rusherhack/core/setting/Setting;
      // 87: checkcast org/rusherhack/core/setting/StringSetting
      // 8a: goto 9a
      // 8d: ldc2_w -6972742127644972625
      // 90: lload 1
      // 91: pop2
      // 92: pop2
      // 93: checkcast net/minecraft/class_151
      // 96: invokestatic org/rusherhack/client/impl/C_7CE98F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 99: athrow
      // 9a: ldc2_w -6974508064742151911
      // 9d: lload 1
      // 9e: pop2
      // 9f: pop2
      // a0: invokevirtual org/rusherhack/core/setting/Setting.getDisplayName ()Ljava/lang/String;
      // a3: areturn
      // a4: ldc ""
      // a6: areturn
   }

   static {
      j();
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static int G(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (m[var4] != null) {
         return var4;
      } else {
         Object var5 = l[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 33;
               case 1 -> 0;
               case 2 -> 1;
               case 3 -> 42;
               case 4 -> 56;
               case 5 -> 41;
               case 6 -> 2;
               case 7 -> 37;
               case 8 -> 26;
               case 9 -> 11;
               case 10 -> 10;
               case 11 -> 30;
               case 12 -> 46;
               case 13 -> 4;
               case 14 -> 48;
               case 15 -> 60;
               case 16 -> 9;
               case 17 -> 3;
               case 18 -> 54;
               case 19 -> 29;
               case 20 -> 31;
               case 21 -> 5;
               case 22 -> 20;
               case 23 -> 57;
               case 24 -> 32;
               case 25 -> 21;
               case 26 -> 63;
               case 27 -> 43;
               case 28 -> 6;
               case 29 -> 36;
               case 30 -> 8;
               case 31 -> 52;
               case 32 -> 49;
               case 33 -> 34;
               case 34 -> 58;
               case 35 -> 16;
               case 36 -> 18;
               case 37 -> 15;
               case 38 -> 38;
               case 39 -> 35;
               case 40 -> 14;
               case 41 -> 17;
               case 42 -> 62;
               case 43 -> 23;
               case 44 -> 28;
               case 45 -> 13;
               case 46 -> 12;
               case 47 -> 50;
               case 48 -> 40;
               case 49 -> 7;
               case 50 -> 27;
               case 51 -> 24;
               case 52 -> 39;
               case 53 -> 25;
               case 54 -> 45;
               case 55 -> 55;
               case 56 -> 53;
               case 57 -> 19;
               case 58 -> 44;
               case 59 -> 47;
               case 60 -> 51;
               case 61 -> 59;
               case 62 -> 61;
               default -> 22;
            };
            int[] var7 = new int[6];

            for (int var8 = 0; var8 < 6; var8++) {
               int var9 = 7 * (5 - var8);
               int var10 = (int)(var0 >>> var9 & 127L);
               var10 -= var6;
               if (var10 < 0) {
                  var10 += 128;
               }

               var7[var8] = var10;
            }

            char[] var13 = ((String)var5).toCharArray();

            for (int var14 = 0; var14 < var13.length; var14++) {
               int var16 = var7[var14 % var7.length];
               if (var16 == 0) {
                  break;
               }

               var13[var14] = (char)(var13[var14] ^ var16);
            }

            m[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void j() {
      l[0] = "`\"vr1I|8t.+]l;??/Uj>er*Q\u007f<?ɿ";
      l[1] = boolean.class;
      m[1] = "java/lang/Boolean";
      l[2] = "-y\u0019\u0018%\u001d1c\u001bD?\t!`PU;\u0001'e\n\u0018>\u00052gPӒ";
      l[3] = "<f\u0007\u0005Z\u0004<f\u0010YV\u000b&-\u0010GV\u001e!\\B\u001e\u0006";
      l[4] = ";\u0004\u0011}\u000790\u000b\u00002z!#\f\t{";
      l[5] = "\u001d\u0013\rf\u00007\u0001\t\u000f:\u001a#\u0011\nD+\u001e+\u0017\u000f\u001ef\u001b/\u0002\rDՉ";
      l[6] = "@2\u0011Q$\u0015\\(\u0013\r>\u0001L+X\u001c9\u0012Jn\u0005\u001a\"\u0014F.\u0011Q\u0005\u0005[4\u001f\u00111";
      l[7] = "3BXTdz/XZ\b~n?[\u0011\u0019y}9\u001eL\u001fb{5^XTE{.YQ\u001dEj(DV\u0014q";
      l[8] = void.class;
      m[8] = "java/lang/Void";
      l[9] = int.class;
      m[9] = "java/lang/Integer";
      l[10] = "B\u0006_\u0019=GI\tNV\\IB\u0002J\f";
      l[11] = "))KV\fO53I\n\u0016[%0\u0002\u001b\u0012S#5XV\u0017W67\u0002ĥ";
      l[12] = double.class;
      m[12] = "java/lang/Double";
      l[13] = "Nga0-,R}cl78B~(}30D{r064Qy(D";
      l[14] = "g\u001735\"t{\r1i8`k\u000ezx<hm\u000b 51qaK!r~qi\u000b1w~Qi\u000b1w\u0019um\b\u0016z#d";
      l[15] = "n\u007fed\bereg8\u0012qbf,)\u0016ydcvd\u001b`h#w#T``cg&T@`cg&8qrh";
      l[16] = ";\fBR4\u001a'\u0016@\u000e.\u000e7\u0015\u000b\u001f*\u00061\u0010QR/\u0002$\u0012\u000bɞ";
      l[17] = "H\u0003=\u001b\u0016tT\u0019?G\f`D\u001atV\bhB\u001f.\u001b\u0005qN_(P\neB\u0003tS\u000boS_\u0013s\u000boS#?[\u0000dU\u0014(";
      l[18] = "\u000e\u0012\u0013R3?\u0012\b\u0011\u000e)+\u0002\u000bZ\u001f-#\u0004\u000e\u0000R :\bN\u0006\u0019/.\u0004\u0012Z5\u0013/\u000f\u0004\u0011\u000e$8S$";
      l[19] = "\\c(K%\u001f^p9;ІaFah[x\u0019]p#;";
      l[20] = "d\u000e@g\u0013\n/\u000bJ,~ō]_\u001c1\u0010Mg\u0018^=\u00042";
      l[21] = "\u001fsg5W\u000eVjjw*Ǵ$)3tHF_$7<G";
      l[22] = "@u[}9@\u000bp\u0014=^Խq,\u0018}b^\u001a$\u0015d`:An\u00138:QIc\n:^\u0004\u001fg\u001byfS\u0018&\u0001\u0004";
      l[23] = "#_RDhzy\u0010\u000b\u001b\u001av\u007fScJ|tv/RMf(sD\u0004A&\u007f\u0012";
      l[24] = "a}(@i\u001alc3G\u0017Ǫ\u000b\"/Qf\u00183u(\u0010|";
      l[25] = "O4\u0004\u0016\u0004GB0L\u0019>S\u001e!`\u001dZA\u001e]\u0001IAA\u00131\u0002MPQs";
      l[26] = "]\u001bFs\u0016.\u001bXUq-̼bWDx\u0011'\t_Ia\u0013CR\u0015O=I(Z\u0018V?->\t]VcU%\u0018\u00166";
      l[27] = "e&s_dgh\";P^s43\u0005\\%d=&8{7y4Or\u0003.d$~uS \u007fY";
      l[28] = "\u0018Er=)\u000fF[$)N\u0012HW\u0003!5\u0005AB>\u001e'\u0019XFO{p\r]V~| \u0003F+";
      l[29] = "n\\k\fp20B=\u0018\u0017!(t?\u0014z\u001e2I7\u001bs-SO=Kw\"+T,\u0000\u0017";
      l[30] = "=-~\u00137\u0018:}p\bJR{yu\u00170H`|\u000eU$Rwn6\u0002#\u0013m\u00130\u00051X{+g\u0002pB\u0006(0\u001b2T7/`\u0015))";
      l[31] = "Lc\b\ng}\u0012}^\u001e\u0000t\u001cqk\u001edr\u001c\r\u000eIpw\f<\t\u0019~lq3\u000e\u001bnpKtL\u0017z\u000f";
      l[32] = "\u0011\u0015\u000f\u001d`;\u0016E\u0001\u0006\u001dnGM\u0010\u0019}\n\u0014E\u0004\u0014`2CBE\u000e\u001d";
      l[33] = "q<\b$nUvl\u0006?\u0013\u00051O\u001d$o\u0015J\u007f\u0013fs\u00062d\u0002-\u0013";
      l[34] = "&iy\u000b\u0004 mls@iq\u001f<rL\u0019%b`lM\u0016\u0018%jcATeytbNi";
      l[35] = "MF\u0018Ag\u0002\u001bJX\u0016\u0006\u0006IT*\u0017`\u0015~E\u0002\u001ck\u0013IRd\u001b:U@S\u001eN<\u0015\u001a(";
      l[36] = "dsF\u0005d42\u007f\u0006R\u00050`a`Yc3`gWN\u00054rpKTfos}\u00054";
      l[37] = ".CtWs),Pe'ŴW4A4G.//P\u007f'";
      l[38] = "&*\u0011im&m/\u001b\"\u0000Ď\u001f~H#xc.y\u0018-c";
      l[39] = "r\u0017*\u0016,\u001d9\u0012 ]A҅K\u0005&\u0016!G3\u001e7]";
   }

   private static Class H(long var0, long var2) {
      Class var5 = null;
      int var4 = G(var0, var2);
      Object var6 = l[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(m[var4]);
            l[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field q(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field r(Class var0, String var1, Class var2) {
      Field var3 = q(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = r(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field I(long var0, long var2) {
      int var4 = G(var0, var2);
      Object var5 = l[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = m[var4];
         int var7 = var6.indexOf(8);
         Class var8 = H(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = H(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = q(var12, var10, var11);
            if (var13 != null) {
               l[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = r(var14[var15], var10, var11);
                  if (var13 != null) {
                     l[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals("java.lang.Object")) {
               StringBuffer var19 = new StringBuffer();
               var19.append("NoSuchFieldException in ").append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = H(727599252885818L, 0L);
            }
         }
      }
   }

   private static Method q(Class var0, String var1, Class var2, int var3, Class[] var4) {
      label33:
      for (Method var8 : var0.getDeclaredMethods()) {
         if (var8.getName().equals(var1) && var8.getReturnType() == var2) {
            Class[] var9 = var8.getParameterTypes();
            if (var9.length == var3) {
               for (int var10 = 0; var10 < var3; var10++) {
                  if (var9[var10] != var4[var10]) {
                     continue label33;
                  }
               }

               return var8;
            }
         }
      }

      return null;
   }

   private static Method r(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = q(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = r(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method J(long var0, long var2) {
      int var4 = G(var0, var2);
      Object var5 = l[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = m[var4];
         int var7 = var6.indexOf(8);
         Class var8 = H(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         int var11 = -1;
         int var12 = var9;

         do {
            var11++;
            var12++;
         } while ((var12 = var6.indexOf(8, var12)) > -1);

         int var13;
         Class[] var14 = new Class[var13 = var11 - 1];
         Class var15 = null;
         var12 = var9 + 1;

         for (int var16 = 0; var16 < var11; var16++) {
            int var17 = var6.indexOf(8, var12);
            var15 = H(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = q(var23, var10, var15, var13, var14);
            if (var26 != null) {
               l[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = H(727599252885818L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = r(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     l[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals("java.lang.Object")) {
               StringBuffer var28 = new StringBuffer();
               var28.append("NoSuchMethodException in ").append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append(", ");
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = H(727599252885818L, 0L);
            }
         }
      }
   }

   private static MethodHandle i(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'S' && var8 != 194 && var8 != 'B' && var8 != 'z') {
            var11 = J(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 231) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 224) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = I(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'S') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 194) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'B') {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append(" : ")
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : " null "))
            .append(" : ")
            .append(var15.toString());
         throw new RuntimeException(var13.toString());
      }
   }

   private static Object i(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = i(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("i".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_7CE98F" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
