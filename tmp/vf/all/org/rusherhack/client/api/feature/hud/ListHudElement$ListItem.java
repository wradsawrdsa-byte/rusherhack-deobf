package org.rusherhack.client.api.feature.hud;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_2561;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.utils.ChatUtils;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.animation.Easing;
import org.rusherhack.local.LocalAccess;

public abstract class ListHudElement$ListItem {
   private double ɟ;
   private final Animation ҙ;
   private boolean Վ;
   private class_2561 ĵ;
   private final ListHudElement ȥ;
   private static final long a = C_D10D50.a(-2233178449561626364L, -4773065021595298899L, MethodHandles.lookup().lookupClass()).a(6600463947915L);
   private static final long f;
   private static final long g;
   private static final Object[] h = new Object[60];
   private static final String[] i = new String[60];

   public void tick() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/api/feature/hud/ListHudElement$ListItem.a J
      // 003: ldc2_w 58371533929217
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w -4163186450459092736
      // 00b: lload 1
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/api/feature/hud/HudElement.ŗ ()[I
      // 011: astore 3
      // 012: aload 0
      // 013: dup
      // 014: dup2
      // 015: ldc2_w -4162950540902192647
      // 018: lload 1
      // 019: pop2
      // 01a: pop2
      // 01b: invokevirtual org/rusherhack/client/api/feature/hud/ListHudElement$ListItem.getText ()Lnet/minecraft/class_2561;
      // 01e: ldc2_w -4162345311987453403
      // 021: lload 1
      // 022: pop2
      // 023: pop2
      // 024: putfield org/rusherhack/client/api/feature/hud/ListHudElement$ListItem.ĵ Lnet/minecraft/class_2561;
      // 027: ldc2_w -4162694292605165243
      // 02a: lload 1
      // 02b: pop2
      // 02c: pop2
      // 02d: getfield org/rusherhack/client/api/feature/hud/ListHudElement$ListItem.ҙ Lorg/rusherhack/core/animation/Animation;
      // 030: ldc2_w -4161931427758250737
      // 033: lload 1
      // 034: pop2
      // 035: pop2
      // 036: invokevirtual org/rusherhack/core/animation/Animation.get ()D
      // 039: dstore 4
      // 03b: ldc2_w -4163027325633421309
      // 03e: lload 1
      // 03f: pop2
      // 040: pop2
      // 041: invokevirtual org/rusherhack/client/api/feature/hud/ListHudElement$ListItem.shouldRemove ()Z
      // 044: aload 3
      // 045: ifnonnull 108
      // 048: ifeq 104
      // 04b: goto 05b
      // 04e: ldc2_w -4162614619783148113
      // 051: lload 1
      // 052: pop2
      // 053: pop2
      // 054: checkcast net/minecraft/class_151
      // 057: invokestatic org/rusherhack/client/api/feature/hud/ListHudElement$ListItem.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 05a: athrow
      // 05b: dload 4
      // 05d: aload 0
      // 05e: bipush 3
      // 05f: bipush 5
      // 060: iand
      // 061: dup
      // 062: dup
      // 063: pop2
      // 064: ldc2_w -4163815285264285827
      // 067: lload 1
      // 068: pop2
      // 069: pop2
      // 06a: putfield org/rusherhack/client/api/feature/hud/ListHudElement$ListItem.Վ Z
      // 06d: dconst_1
      // 06e: dcmpl
      // 06f: aload 3
      // 070: ifnonnull 0cd
      // 073: goto 083
      // 076: ldc2_w -4162614619783148113
      // 079: lload 1
      // 07a: pop2
      // 07b: pop2
      // 07c: checkcast net/minecraft/class_151
      // 07f: invokestatic org/rusherhack/client/api/feature/hud/ListHudElement$ListItem.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 082: athrow
      // 083: ifeq 0d0
      // 086: goto 096
      // 089: ldc2_w -4162614619783148113
      // 08c: lload 1
      // 08d: pop2
      // 08e: pop2
      // 08f: checkcast net/minecraft/class_151
      // 092: invokestatic org/rusherhack/client/api/feature/hud/ListHudElement$ListItem.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 095: athrow
      // 096: aload 0
      // 097: ldc2_w -4162694292605165243
      // 09a: lload 1
      // 09b: pop2
      // 09c: pop2
      // 09d: getfield org/rusherhack/client/api/feature/hud/ListHudElement$ListItem.ҙ Lorg/rusherhack/core/animation/Animation;
      // 0a0: aload 3
      // 0a1: ifnonnull 102
      // 0a4: goto 0b4
      // 0a7: ldc2_w -4162614619783148113
      // 0aa: lload 1
      // 0ab: pop2
      // 0ac: pop2
      // 0ad: checkcast net/minecraft/class_151
      // 0b0: invokestatic org/rusherhack/client/api/feature/hud/ListHudElement$ListItem.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b3: athrow
      // 0b4: ldc2_w -4163388729961252828
      // 0b7: lload 1
      // 0b8: pop2
      // 0b9: pop2
      // 0ba: invokevirtual org/rusherhack/core/animation/Animation.isPlaying ()Z
      // 0bd: goto 0cd
      // 0c0: ldc2_w -4162614619783148113
      // 0c3: lload 1
      // 0c4: pop2
      // 0c5: pop2
      // 0c6: checkcast net/minecraft/class_151
      // 0c9: invokestatic org/rusherhack/client/api/feature/hud/ListHudElement$ListItem.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0cc: athrow
      // 0cd: ifeq 1d6
      // 0d0: aload 0
      // 0d1: ldc2_w -4162694292605165243
      // 0d4: lload 1
      // 0d5: pop2
      // 0d6: pop2
      // 0d7: getfield org/rusherhack/client/api/feature/hud/ListHudElement$ListItem.ҙ Lorg/rusherhack/core/animation/Animation;
      // 0da: bipush 4
      // 0db: bipush 5
      // 0dc: ixor
      // 0dd: dup
      // 0de: dup
      // 0df: pop2
      // 0e0: ldc2_w -4163468137312383407
      // 0e3: lload 1
      // 0e4: pop2
      // 0e5: pop2
      // 0e6: invokevirtual org/rusherhack/core/animation/Animation.setDirection (Z)Lorg/rusherhack/core/animation/Animation;
      // 0e9: ldc2_w -4162032974873827293
      // 0ec: lload 1
      // 0ed: pop2
      // 0ee: pop2
      // 0ef: invokevirtual org/rusherhack/core/animation/Animation.play ()Lorg/rusherhack/core/animation/Animation;
      // 0f2: goto 102
      // 0f5: ldc2_w -4162614619783148113
      // 0f8: lload 1
      // 0f9: pop2
      // 0fa: pop2
      // 0fb: checkcast net/minecraft/class_151
      // 0fe: invokestatic org/rusherhack/client/api/feature/hud/ListHudElement$ListItem.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 101: athrow
      // 102: pop
      // 103: return
      // 104: dload 4
      // 106: dconst_0
      // 107: dcmpl
      // 108: aload 3
      // 109: ifnonnull 156
      // 10c: ifeq 193
      // 10f: goto 11f
      // 112: ldc2_w -4162614619783148113
      // 115: lload 1
      // 116: pop2
      // 117: pop2
      // 118: checkcast net/minecraft/class_151
      // 11b: invokestatic org/rusherhack/client/api/feature/hud/ListHudElement$ListItem.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 11e: athrow
      // 11f: aload 0
      // 120: ldc2_w -4162694292605165243
      // 123: lload 1
      // 124: pop2
      // 125: pop2
      // 126: getfield org/rusherhack/client/api/feature/hud/ListHudElement$ListItem.ҙ Lorg/rusherhack/core/animation/Animation;
      // 129: aload 3
      // 12a: ifnonnull 1c5
      // 12d: goto 13d
      // 130: ldc2_w -4162614619783148113
      // 133: lload 1
      // 134: pop2
      // 135: pop2
      // 136: checkcast net/minecraft/class_151
      // 139: invokestatic org/rusherhack/client/api/feature/hud/ListHudElement$ListItem.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 13c: athrow
      // 13d: ldc2_w -4162789574016876150
      // 140: lload 1
      // 141: pop2
      // 142: pop2
      // 143: invokevirtual org/rusherhack/core/animation/Animation.isReversed ()Z
      // 146: goto 156
      // 149: ldc2_w -4162614619783148113
      // 14c: lload 1
      // 14d: pop2
      // 14e: pop2
      // 14f: checkcast net/minecraft/class_151
      // 152: invokestatic org/rusherhack/client/api/feature/hud/ListHudElement$ListItem.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 155: athrow
      // 156: ifne 193
      // 159: aload 0
      // 15a: aload 3
      // 15b: ifnonnull 1c7
      // 15e: goto 16e
      // 161: ldc2_w -4162614619783148113
      // 164: lload 1
      // 165: pop2
      // 166: pop2
      // 167: checkcast net/minecraft/class_151
      // 16a: invokestatic org/rusherhack/client/api/feature/hud/ListHudElement$ListItem.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 16d: athrow
      // 16e: ldc2_w -4162694292605165243
      // 171: lload 1
      // 172: pop2
      // 173: pop2
      // 174: getfield org/rusherhack/client/api/feature/hud/ListHudElement$ListItem.ҙ Lorg/rusherhack/core/animation/Animation;
      // 177: ldc2_w -4163388729961252828
      // 17a: lload 1
      // 17b: pop2
      // 17c: pop2
      // 17d: invokevirtual org/rusherhack/core/animation/Animation.isPlaying ()Z
      // 180: ifeq 1c6
      // 183: goto 193
      // 186: ldc2_w -4162614619783148113
      // 189: lload 1
      // 18a: pop2
      // 18b: pop2
      // 18c: checkcast net/minecraft/class_151
      // 18f: invokestatic org/rusherhack/client/api/feature/hud/ListHudElement$ListItem.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 192: athrow
      // 193: aload 0
      // 194: ldc2_w -4162694292605165243
      // 197: lload 1
      // 198: pop2
      // 199: pop2
      // 19a: getfield org/rusherhack/client/api/feature/hud/ListHudElement$ListItem.ҙ Lorg/rusherhack/core/animation/Animation;
      // 19d: bipush 3
      // 19e: bipush 4
      // 19f: iand
      // 1a0: bipush 1
      // 1a1: dup
      // 1a2: pop2
      // 1a3: ldc2_w -4163468137312383407
      // 1a6: lload 1
      // 1a7: pop2
      // 1a8: pop2
      // 1a9: invokevirtual org/rusherhack/core/animation/Animation.setDirection (Z)Lorg/rusherhack/core/animation/Animation;
      // 1ac: ldc2_w -4162032974873827293
      // 1af: lload 1
      // 1b0: pop2
      // 1b1: pop2
      // 1b2: invokevirtual org/rusherhack/core/animation/Animation.play ()Lorg/rusherhack/core/animation/Animation;
      // 1b5: goto 1c5
      // 1b8: ldc2_w -4162614619783148113
      // 1bb: lload 1
      // 1bc: pop2
      // 1bd: pop2
      // 1be: checkcast net/minecraft/class_151
      // 1c1: invokestatic org/rusherhack/client/api/feature/hud/ListHudElement$ListItem.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1c4: athrow
      // 1c5: pop
      // 1c6: aload 0
      // 1c7: bipush 3
      // 1c8: bipush 4
      // 1c9: iand
      // 1ca: bipush 1
      // 1cb: dup
      // 1cc: pop2
      // 1cd: ldc2_w -4163815285264285827
      // 1d0: lload 1
      // 1d1: pop2
      // 1d2: pop2
      // 1d3: putfield org/rusherhack/client/api/feature/hud/ListHudElement$ListItem.Վ Z
      // 1d6: return
   }

   public abstract boolean shouldRemove();

   private class_2561 ƭ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/feature/hud/ListHudElement$ListItem.a J
      // 03: ldc2_w 88190214222471
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -8088738877289410426
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/api/feature/hud/HudElement.ŗ ()[I
      // 11: astore 3
      // 12: aload 0
      // 13: ldc2_w -8090147328862258269
      // 16: lload 1
      // 17: pop2
      // 18: pop2
      // 19: getfield org/rusherhack/client/api/feature/hud/ListHudElement$ListItem.ĵ Lnet/minecraft/class_2561;
      // 1c: aload 3
      // 1d: ifnonnull 61
      // 20: ifnonnull 57
      // 23: goto 33
      // 26: ldc2_w -8089299266707323863
      // 29: lload 1
      // 2a: pop2
      // 2b: pop2
      // 2c: checkcast net/minecraft/class_151
      // 2f: invokestatic org/rusherhack/client/api/feature/hud/ListHudElement$ListItem.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 32: athrow
      // 33: aload 0
      // 34: dup
      // 35: ldc2_w -8089485647503531905
      // 38: lload 1
      // 39: pop2
      // 3a: pop2
      // 3b: invokevirtual org/rusherhack/client/api/feature/hud/ListHudElement$ListItem.getText ()Lnet/minecraft/class_2561;
      // 3e: ldc2_w -8090147328862258269
      // 41: lload 1
      // 42: pop2
      // 43: pop2
      // 44: putfield org/rusherhack/client/api/feature/hud/ListHudElement$ListItem.ĵ Lnet/minecraft/class_2561;
      // 47: goto 57
      // 4a: ldc2_w -8089299266707323863
      // 4d: lload 1
      // 4e: pop2
      // 4f: pop2
      // 50: checkcast net/minecraft/class_151
      // 53: invokestatic org/rusherhack/client/api/feature/hud/ListHudElement$ListItem.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 56: athrow
      // 57: aload 0
      // 58: ldc2_w -8090147328862258269
      // 5b: lload 1
      // 5c: pop2
      // 5d: pop2
      // 5e: getfield org/rusherhack/client/api/feature/hud/ListHudElement$ListItem.ĵ Lnet/minecraft/class_2561;
      // 61: areturn
   }

   public double getWidth() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/feature/hud/ListHudElement$ListItem.a J
      // 03: ldc2_w 91357223823593
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 1572044322587429608
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/api/feature/hud/HudElement.ŗ ()[I
      // 11: astore 3
      // 12: aload 0
      // 13: ldc2_w 1575747448641022441
      // 16: lload 1
      // 17: pop2
      // 18: pop2
      // 19: getfield org/rusherhack/client/api/feature/hud/ListHudElement$ListItem.ɟ D
      // 1c: aload 3
      // 1d: ifnonnull 7c
      // 20: ldc2_w -1.0
      // 23: dcmpl
      // 24: ifeq 4f
      // 27: goto 37
      // 2a: ldc2_w 1572611752924716615
      // 2d: lload 1
      // 2e: pop2
      // 2f: pop2
      // 30: checkcast net/minecraft/class_151
      // 33: invokestatic org/rusherhack/client/api/feature/hud/ListHudElement$ListItem.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 36: athrow
      // 37: aload 0
      // 38: ldc2_w 1575747448641022441
      // 3b: lload 1
      // 3c: pop2
      // 3d: pop2
      // 3e: getfield org/rusherhack/client/api/feature/hud/ListHudElement$ListItem.ɟ D
      // 41: dreturn
      // 42: ldc2_w 1572611752924716615
      // 45: lload 1
      // 46: pop2
      // 47: pop2
      // 48: checkcast net/minecraft/class_151
      // 4b: invokestatic org/rusherhack/client/api/feature/hud/ListHudElement$ListItem.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4e: athrow
      // 4f: aload 0
      // 50: ldc2_w 1576235099330150195
      // 53: lload 1
      // 54: pop2
      // 55: pop2
      // 56: invokevirtual org/rusherhack/client/api/feature/hud/ListHudElement$ListItem.getFontRenderer ()Lorg/rusherhack/client/api/render/font/IFontRenderer;
      // 59: aload 0
      // 5a: ldc2_w 1573275545755115283
      // 5d: lload 1
      // 5e: pop2
      // 5f: pop2
      // 60: invokevirtual org/rusherhack/client/api/feature/hud/ListHudElement$ListItem.ƭ ()Lnet/minecraft/class_2561;
      // 63: ldc2_w 1573963906447029242
      // 66: lload 1
      // 67: pop2
      // 68: pop2
      // 69: invokeinterface net/minecraft/class_2561.getString ()Ljava/lang/String; 1
      // 6e: ldc2_w 1572157679908201984
      // 71: lload 1
      // 72: pop2
      // 73: pop2
      // 74: checkcast java/lang/String
      // 77: invokeinterface org/rusherhack/client/api/render/font/IFontRenderer.getStringWidth (Ljava/lang/String;)D 2
      // 7c: dreturn
   }

   public int getColor(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/feature/hud/ListHudElement$ListItem.a J
      // 03: ldc2_w 98835079505307
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -7448092804092278886
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/api/feature/hud/HudElement.ŗ ()[I
      // 11: astore 4
      // 13: aload 0
      // 14: iload 1
      // 15: istore 0
      // 16: astore 1
      // 17: aload 1
      // 18: ldc2_w -7448904044548505488
      // 1b: lload 2
      // 1c: pop2
      // 1d: pop2
      // 1e: getfield org/rusherhack/client/api/feature/hud/ListHudElement$ListItem.this$0 Lorg/rusherhack/client/api/feature/hud/ListHudElement;
      // 21: ldc2_w -7448425843553319571
      // 24: lload 2
      // 25: pop2
      // 26: pop2
      // 27: getfield org/rusherhack/client/api/feature/hud/ListHudElement.colorMode Lorg/rusherhack/core/setting/EnumSetting;
      // 2a: ldc2_w -7445493428965457664
      // 2d: lload 2
      // 2e: pop2
      // 2f: pop2
      // 30: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 33: checkcast org/rusherhack/client/api/feature/hud/ListHudElement$ColorMode
      // 36: ldc2_w -7447370138224791050
      // 39: lload 2
      // 3a: pop2
      // 3b: pop2
      // 3c: getstatic org/rusherhack/client/api/feature/hud/ListHudElement$ColorMode.STATIC Lorg/rusherhack/client/api/feature/hud/ListHudElement$ColorMode;
      // 3f: ldc2_w -7445318125254096144
      // 42: lload 2
      // 43: pop2
      // 44: pop2
      // 45: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 48: aload 4
      // 4a: ifnonnull d0
      // 4d: ifne a4
      // 50: goto 60
      // 53: ldc2_w -7448671227675208907
      // 56: lload 2
      // 57: pop2
      // 58: pop2
      // 59: checkcast net/minecraft/class_151
      // 5c: invokestatic org/rusherhack/client/api/feature/hud/ListHudElement$ListItem.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5f: athrow
      // 60: aload 1
      // 61: ldc2_w -7448904044548505488
      // 64: lload 2
      // 65: pop2
      // 66: pop2
      // 67: getfield org/rusherhack/client/api/feature/hud/ListHudElement$ListItem.this$0 Lorg/rusherhack/client/api/feature/hud/ListHudElement;
      // 6a: ldc2_w -7446727296539273435
      // 6d: lload 2
      // 6e: pop2
      // 6f: pop2
      // 70: getfield org/rusherhack/client/api/feature/hud/ListHudElement.color Lorg/rusherhack/client/api/setting/ColorSetting;
      // 73: ldc2_w -7445423026900746159
      // 76: lload 2
      // 77: pop2
      // 78: pop2
      // 79: invokevirtual org/rusherhack/client/api/setting/ColorSetting.isRainbow ()Z
      // 7c: aload 4
      // 7e: ifnonnull f6
      // 81: goto 91
      // 84: ldc2_w -7448671227675208907
      // 87: lload 2
      // 88: pop2
      // 89: pop2
      // 8a: checkcast net/minecraft/class_151
      // 8d: invokestatic org/rusherhack/client/api/feature/hud/ListHudElement$ListItem.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 90: athrow
      // 91: ifne d1
      // 94: goto a4
      // 97: ldc2_w -7448671227675208907
      // 9a: lload 2
      // 9b: pop2
      // 9c: pop2
      // 9d: checkcast net/minecraft/class_151
      // a0: invokestatic org/rusherhack/client/api/feature/hud/ListHudElement$ListItem.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // a3: athrow
      // a4: aload 1
      // a5: ldc2_w -7448904044548505488
      // a8: lload 2
      // a9: pop2
      // aa: pop2
      // ab: getfield org/rusherhack/client/api/feature/hud/ListHudElement$ListItem.this$0 Lorg/rusherhack/client/api/feature/hud/ListHudElement;
      // ae: ldc2_w -7446727296539273435
      // b1: lload 2
      // b2: pop2
      // b3: pop2
      // b4: getfield org/rusherhack/client/api/feature/hud/ListHudElement.color Lorg/rusherhack/client/api/setting/ColorSetting;
      // b7: ldc2_w -7447849731063287230
      // ba: lload 2
      // bb: pop2
      // bc: pop2
      // bd: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getValueRGB ()I
      // c0: goto d0
      // c3: ldc2_w -7448671227675208907
      // c6: lload 2
      // c7: pop2
      // c8: pop2
      // c9: checkcast net/minecraft/class_151
      // cc: invokestatic org/rusherhack/client/api/feature/hud/ListHudElement$ListItem.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // cf: athrow
      // d0: ireturn
      // d1: aload 1
      // d2: ldc2_w -7448904044548505488
      // d5: lload 2
      // d6: pop2
      // d7: pop2
      // d8: getfield org/rusherhack/client/api/feature/hud/ListHudElement$ListItem.this$0 Lorg/rusherhack/client/api/feature/hud/ListHudElement;
      // db: ldc2_w -7446727296539273435
      // de: lload 2
      // df: pop2
      // e0: pop2
      // e1: getfield org/rusherhack/client/api/feature/hud/ListHudElement.color Lorg/rusherhack/client/api/setting/ColorSetting;
      // e4: iload 0
      // e5: getstatic org/rusherhack/client/api/feature/hud/ListHudElement$ListItem.f J
      // e8: l2i
      // e9: bipush 1
      // ea: dup
      // eb: pop2
      // ec: imul
      // ed: ldc2_w -7447042936697826465
      // f0: lload 2
      // f1: pop2
      // f2: pop2
      // f3: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getRainbowWithOffset (I)I
      // f6: ireturn
   }

   public ListHudElement getParent() {
      long var1 = a ^ 5073079911423L;
      long var10001 = -87321050755791978L;
      return this.ȥ;
   }

   @Override
   public String toString() {
      long var1 = a ^ 28384348428172L;
      long var10001 = -1535675780664385418L;
      class_2561 var10000 = this.ƭ();
      var10001 = -1534991817767826273L;
      String var3 = var10000.getString();
      var10001 = -1533786033705342575L;
      return ChatUtils.stripFormatting(var3);
   }

   public void render(RenderContext var1, int var2) {
      long var3 = a ^ 4415869271324L;
      b<"j">(
         this,
         b<"Õ">(
            b<"Õ">(this, 12031313085033158L, var3),
            b<"Õ">(this, 9063098556402406L, var3),
            0.0,
            0.0,
            b<"Õ">(this, var2, 9559657643749603L, var3),
            9572435889037678L,
            var3
         ),
         12238553727106076L,
         var3
      );
   }

   public abstract class_2561 getText();

   public IRenderer2D getRenderer() {
      long var1 = a ^ 38123279866742L;
      long var10001 = 7368139433744538399L;
      var10001 = 7367963073728275087L;
      return this.ȥ.getRenderer();
   }

   @Override
   public boolean equals(Object param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/feature/hud/ListHudElement$ListItem.a J
      // 03: ldc2_w 28922120832571
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -4971045312323066822
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/api/feature/hud/HudElement.ŗ ()[I
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 0
      // 18: instanceof org/rusherhack/client/api/feature/hud/ListHudElement$ListItem
      // 1b: aload 4
      // 1d: ifnonnull 81
      // 20: ifeq 7d
      // 23: goto 33
      // 26: ldc2_w -4971618478859734891
      // 29: lload 2
      // 2a: pop2
      // 2b: pop2
      // 2c: checkcast net/minecraft/class_151
      // 2f: invokestatic org/rusherhack/client/api/feature/hud/ListHudElement$ListItem.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 32: athrow
      // 33: aload 0
      // 34: checkcast org/rusherhack/client/api/feature/hud/ListHudElement$ListItem
      // 37: astore 0
      // 38: aload 1
      // 39: ldc2_w -4971949999979539261
      // 3c: lload 2
      // 3d: pop2
      // 3e: pop2
      // 3f: invokevirtual org/rusherhack/client/api/feature/hud/ListHudElement$ListItem.getText ()Lnet/minecraft/class_2561;
      // 42: aload 0
      // 43: ldc2_w -4971949999979539261
      // 46: lload 2
      // 47: pop2
      // 48: pop2
      // 49: invokevirtual org/rusherhack/client/api/feature/hud/ListHudElement$ListItem.getText ()Lnet/minecraft/class_2561;
      // 4c: invokeinterface net/minecraft/class_2561.equals (Ljava/lang/Object;)Z 2
      // 51: aload 4
      // 53: ifnonnull 81
      // 56: ifeq 7d
      // 59: goto 69
      // 5c: ldc2_w -4971618478859734891
      // 5f: lload 2
      // 60: pop2
      // 61: pop2
      // 62: checkcast net/minecraft/class_151
      // 65: invokestatic org/rusherhack/client/api/feature/hud/ListHudElement$ListItem.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 68: athrow
      // 69: bipush 5
      // 6a: bipush 2
      // 6b: ishr
      // 6c: dup
      // 6d: dup
      // 6e: pop2
      // 6f: ireturn
      // 70: ldc2_w -4971618478859734891
      // 73: lload 2
      // 74: pop2
      // 75: pop2
      // 76: checkcast net/minecraft/class_151
      // 79: invokestatic org/rusherhack/client/api/feature/hud/ListHudElement$ListItem.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 7c: athrow
      // 7d: bipush 0
      // 7e: bipush 1
      // 7f: dup
      // 80: pop2
      // 81: ireturn
   }

   public Animation getAnimation() {
      long var1 = a ^ 117576822516830L;
      long var10001 = -3358422664605649382L;
      return this.ҙ;
   }

   public double getHeight() {
      long var1 = a ^ 31456827775545L;
      long var10001 = 2814651852149706211L;
      IFontRenderer var10000 = this.getFontRenderer();
      var10001 = 2812331186627217347L;
      return var10000.getFontHeight();
   }

   public IFontRenderer getFontRenderer() {
      long var1 = a ^ 19604271576942L;
      long var10001 = 745575256530188039L;
      var10001 = 744649312520221273L;
      return this.ȥ.getFontRenderer();
   }

   public ListHudElement$ListItem(ListHudElement var1, ListHudElement var2) {
      long var3 = a ^ 84512938410394L;
      this.this$0 = var1;
      super();
      long var10003 = -241144494557535344L;
      Easing var8 = Easing.LINEAR;
      long var10005 = -242851322908040079L;
      var10005 = -242227239116024657L;
      var10005 = -239431771708447487L;
      Boolean var10004 = (Boolean)this.this$0.animations.getValue();
      var10005 = -242176162594318314L;
      this.ҙ = new Animation(var8, var10004 ? g : 1L);
      int var10008 = 3 & 4;
      boolean var10010 = true;
      long var10009 = -239726775513528858L;
      this.Վ = (boolean)var10008;
      long var10007 = -241196333252310850L;
      this.ĵ = null;
      var10005 = -239479957900099430L;
      this.ɟ = -1.0;
      this.ȥ = var2;
      long var10001 = -243095066919429154L;
      var10001 = -241500289888562504L;
      this.ҙ.play();
   }

   private boolean Ҋ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/feature/hud/ListHudElement$ListItem.a J
      // 03: ldc2_w 105840270774397
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -5961298404836380036
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/api/feature/hud/HudElement.ŗ ()[I
      // 11: astore 3
      // 12: aload 0
      // 13: ldc2_w -5959531850382732287
      // 16: lload 1
      // 17: pop2
      // 18: pop2
      // 19: getfield org/rusherhack/client/api/feature/hud/ListHudElement$ListItem.Վ Z
      // 1c: aload 3
      // 1d: ifnonnull d5
      // 20: ifeq d1
      // 23: goto 33
      // 26: ldc2_w -5960732519873698093
      // 29: lload 1
      // 2a: pop2
      // 2b: pop2
      // 2c: checkcast net/minecraft/class_151
      // 2f: invokestatic org/rusherhack/client/api/feature/hud/ListHudElement$ListItem.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 32: athrow
      // 33: aload 0
      // 34: ldc2_w -5961054388934445674
      // 37: lload 1
      // 38: pop2
      // 39: pop2
      // 3a: getfield org/rusherhack/client/api/feature/hud/ListHudElement$ListItem.this$0 Lorg/rusherhack/client/api/feature/hud/ListHudElement;
      // 3d: ldc2_w -5961566322650086072
      // 40: lload 1
      // 41: pop2
      // 42: pop2
      // 43: getfield org/rusherhack/client/api/feature/hud/ListHudElement.animations Lorg/rusherhack/core/setting/BooleanSetting;
      // 46: ldc2_w -5959825204481723162
      // 49: lload 1
      // 4a: pop2
      // 4b: pop2
      // 4c: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 4f: checkcast java/lang/Boolean
      // 52: ldc2_w -5961443676135765519
      // 55: lload 1
      // 56: pop2
      // 57: pop2
      // 58: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 5b: aload 3
      // 5c: ifnonnull d0
      // 5f: goto 6f
      // 62: ldc2_w -5960732519873698093
      // 65: lload 1
      // 66: pop2
      // 67: pop2
      // 68: checkcast net/minecraft/class_151
      // 6b: invokestatic org/rusherhack/client/api/feature/hud/ListHudElement$ListItem.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6e: athrow
      // 6f: ifeq bc
      // 72: goto 82
      // 75: ldc2_w -5960732519873698093
      // 78: lload 1
      // 79: pop2
      // 7a: pop2
      // 7b: checkcast net/minecraft/class_151
      // 7e: invokestatic org/rusherhack/client/api/feature/hud/ListHudElement$ListItem.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 81: athrow
      // 82: aload 0
      // 83: ldc2_w -5960664959203653063
      // 86: lload 1
      // 87: pop2
      // 88: pop2
      // 89: getfield org/rusherhack/client/api/feature/hud/ListHudElement$ListItem.ҙ Lorg/rusherhack/core/animation/Animation;
      // 8c: ldc2_w -5961365857660693672
      // 8f: lload 1
      // 90: pop2
      // 91: pop2
      // 92: invokevirtual org/rusherhack/core/animation/Animation.isPlaying ()Z
      // 95: aload 3
      // 96: ifnonnull d5
      // 99: goto a9
      // 9c: ldc2_w -5960732519873698093
      // 9f: lload 1
      // a0: pop2
      // a1: pop2
      // a2: checkcast net/minecraft/class_151
      // a5: invokestatic org/rusherhack/client/api/feature/hud/ListHudElement$ListItem.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // a8: athrow
      // a9: ifne d1
      // ac: goto bc
      // af: ldc2_w -5960732519873698093
      // b2: lload 1
      // b3: pop2
      // b4: pop2
      // b5: checkcast net/minecraft/class_151
      // b8: invokestatic org/rusherhack/client/api/feature/hud/ListHudElement$ListItem.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // bb: athrow
      // bc: bipush 1
      // bd: dup
      // be: dup
      // bf: pop2
      // c0: goto d0
      // c3: ldc2_w -5960732519873698093
      // c6: lload 1
      // c7: pop2
      // c8: pop2
      // c9: checkcast net/minecraft/class_151
      // cc: invokestatic org/rusherhack/client/api/feature/hud/ListHudElement$ListItem.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // cf: athrow
      // d0: ireturn
      // d1: bipush 0
      // d2: bipush 1
      // d3: dup
      // d4: pop2
      // d5: ireturn
   }

   static {
      a();
      long var5 = a ^ 43515968890384L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var5 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)((int)(var5 << var8 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var9 = 6149343208673314156L;
      byte[] var11 = var7.doFinal(
         new byte[]{
            (byte)((int)(var9 >>> 56)),
            (byte)((int)(var9 >>> 48)),
            (byte)((int)(var9 >>> 40)),
            (byte)((int)(var9 >>> 32)),
            (byte)((int)(var9 >>> 24)),
            (byte)((int)(var9 >>> 16)),
            (byte)((int)(var9 >>> 8)),
            (byte)((int)var9)
         }
      );
      long var14 = ((long)var11[0] & 255L) << 56
         | ((long)var11[1] & 255L) << 48
         | ((long)var11[2] & 255L) << 40
         | ((long)var11[3] & 255L) << 32
         | ((long)var11[4] & 255L) << 24
         | ((long)var11[5] & 255L) << 16
         | ((long)var11[6] & 255L) << 8
         | (long)var11[7] & 255L;
      byte var10001 = -1;
      f = var14;
      Cipher var0;
      var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)((int)(var5 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)((int)(var5 << var1 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = 5134723967622287858L;
      byte[] var4 = var0.doFinal(
         new byte[]{
            (byte)((int)(var2 >>> 56)),
            (byte)((int)(var2 >>> 48)),
            (byte)((int)(var2 >>> 40)),
            (byte)((int)(var2 >>> 32)),
            (byte)((int)(var2 >>> 24)),
            (byte)((int)(var2 >>> 16)),
            (byte)((int)(var2 >>> 8)),
            (byte)((int)var2)
         }
      );
      long var16 = ((long)var4[0] & 255L) << 56
         | ((long)var4[1] & 255L) << 48
         | ((long)var4[2] & 255L) << 40
         | ((long)var4[3] & 255L) << 32
         | ((long)var4[4] & 255L) << 24
         | ((long)var4[5] & 255L) << 16
         | ((long)var4[6] & 255L) << 8
         | (long)var4[7] & 255L;
      var10001 = -1;
      g = var16;
   }

   private static class_151 b(class_151 var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (i[var4] != null) {
         return var4;
      } else {
         Object var5 = h[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 60;
               case 1 -> 55;
               case 2 -> 5;
               case 3 -> 16;
               case 4 -> 15;
               case 5 -> 56;
               case 6 -> 9;
               case 7 -> 40;
               case 8 -> 46;
               case 9 -> 24;
               case 10 -> 10;
               case 11 -> 52;
               case 12 -> 31;
               case 13 -> 42;
               case 14 -> 36;
               case 15 -> 35;
               case 16 -> 53;
               case 17 -> 62;
               case 18 -> 28;
               case 19 -> 38;
               case 20 -> 51;
               case 21 -> 1;
               case 22 -> 63;
               case 23 -> 50;
               case 24 -> 3;
               case 25 -> 8;
               case 26 -> 30;
               case 27 -> 32;
               case 28 -> 37;
               case 29 -> 6;
               case 30 -> 58;
               case 31 -> 34;
               case 32 -> 29;
               case 33 -> 7;
               case 34 -> 4;
               case 35 -> 44;
               case 36 -> 45;
               case 37 -> 18;
               case 38 -> 47;
               case 39 -> 23;
               case 40 -> 54;
               case 41 -> 12;
               case 42 -> 21;
               case 43 -> 11;
               case 44 -> 14;
               case 45 -> 61;
               case 46 -> 49;
               case 47 -> 43;
               case 48 -> 25;
               case 49 -> 26;
               case 50 -> 22;
               case 51 -> 48;
               case 52 -> 59;
               case 53 -> 27;
               case 54 -> 20;
               case 55 -> 0;
               case 56 -> 2;
               case 57 -> 57;
               case 58 -> 13;
               case 59 -> 19;
               case 60 -> 17;
               case 61 -> 39;
               case 62 -> 41;
               default -> 33;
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

            i[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      h[0] = "@vSO5G\\lQ\u0013/SLo\u001a\u0002(@J*G\u00043FFjSO\u0014W[p]\u000f ";
      h[1] = "Bt_rsvI{N=\u0012xBpJg";
      h[2] = "s\u0013z7Jao\txkPu\u007f\n3zT}y\u000fi7YduO{|Y`i\u0013x7PaxOQpK`T\u0014y\\Tqq\u0004sm";
      h[3] = "#=4&Xg?'6zBs/$}kF{)!'&Kb%a m^f%!4&i}  ![Of8&=o";
      h[4] = "Z*\u000e\u007f\u001e7F0\f#\u0004#V3G2\u0000+P6\u001d\u007f\r2\\v\u000f4\r6@*\f\u007f\u00047Qv%8\u001f6}-\r\u0014\u0000'X=\u0007%H\u0001Z4\u0006#!-Q=";
      h[5] = boolean.class;
      i[5] = "java/lang/Boolean";
      h[6] = "N/l\u001d\u000brR5nA\u0011fB6%P\u0015nD3\u007f\u001d\u0018wHsmV\u0018sT/n\u001d\u0011rEsCF\u001dBM8fV\u0017s";
      h[7] = "\fh";
      h[8] = int.class;
      i[8] = "java/lang/Integer";
      h[9] = "0c^Q8n,y\\\r\"z<z\u0017\u001c&r:\u007fMQ+k6?_\u001a+o*c\\Q\"n;?u\u00169o\u0017d]:&~2tW\u000bnW6bM6>~2";
      h[10] = "O\u001c\u0006\\[\u001fO\u001c\u0011\u0000W\u0010UW\u0011\u001eW\u0005R&CG\u0007";
      h[11] = "/2!V\u0010'3(#\n\n3#+h\u001b\r %n5\u001d\u0016&).!V'<5-\u0015\u001d\u0016&).!";
      h[12] = "EtSeX`YnQ9BtIm\u001a(EgO(U%CxKr]$D;kh]&KaCiZ";
      h[13] = "m=fk?Bq'd7%Va$/&!^g!uk,Gkas #Sg=/#\"YvaH\u0003\"Yv\u001dd+)Rp*s";
      h[14] = "\u000fh9\u0016dB\u000fh.JhM\u0015#.ThX\u0012R\u007f\r?\u001a";
      h[15] = double.class;
      i[15] = "java/lang/Double";
      h[16] = "2t*EX+2t=\u0019T$(?=\u0007T1/NkX\u0001z";
      h[17] = "RNF|\u0005=YAW3x%JF^z";
      h[18] = "}\u007f\u0016DuGae\u0014\u0018oSqf_\tk[wc\u0005DfB{#\u0003\u000fiVw\u007f_#UW|i\u0014\u0018fP~hC.";
      h[19] = "RdfX*DN~d\u00040P^}/\u00154XXxuX9AT8s\u00136UXd/?\nTSrd\u0004=C\u000fR";
      h[20] = "\u0002N\u0017\u0003;\u0015\u001eT\u0015_!\u0001\u000eW^N&\u0012\b\u0012\u0011C \r\fH\u0019B'N(]\u0003D'\u0007";
      h[21] = "KKsHk7WQq\u0014q#GR:\u0005v0A\u0017g\u0003m6MWsH[-KUq\u0007w\u0011AM`\u000fw%";
      h[22] = "!It+w\u001a*Fed\u001b\u0019$Dg+7";
      h[23] = "Sh\u007f\u000b\u0010XOr}W\nL_q6F\u000eDYtl\u000b\u0003]U4mQ\u000bAO4[M\u0003YinqI\u0011";
      h[24] = "t/\u001e:Ko6r\\43՛JuA$\ts+rQ>A";
      h[25] = "MFv_&|\u001d\u0003sJGhL\u0001II!kL\u0007~^Gk\u001f\u000fyJ8eM\u0000)$";
      h[26] = "W\"$LoN\u0015\u007ffB\u0017S\u0004?UTq@3.}_zF\u00049\u001b\u0002p\u0007\u000f~w\u0003eEPC";
      h[27] = "UQ\u0017&\u0016?\u0017\fU(nɠk\tP7\r1\u0005OI0\u001c";
      h[28] = "\u0017n=\tZQJuvfIC\n[%\u0002[Cv< VICHkw\u0017\u001a.";
      h[29] = "HPI$\u0000R\n\r\u000b*xɷvX\u00167@GKM\u00199\u001e";
      h[30] = "\u0012\u000f8Hu/\u0017\u001e\u007fI\u0007#Q\u000elL|N\u0011\u001f5GjpFHt\u0014\u0007uH\u0012?FfrX\bw(";
      h[31] = "Xdv\u0010\u007f\u0007\u0003a/A\u0013\r\u0019Z\"@u\u0006\u0005\u007fK\u001as\rXn*\u001dc\u0017\u0010\u0000";
      h[32] = ";E\f8z%:PNgG&g^l\"=(lMh?+5j\"\\`:75\u001e\n>8x\nKW2\u007f.7^X<!I";
      h[33] = "U\u007f\u0011q)x\n\u007fRf\u0010Ŝi\"L.l9\u000fbYi/\u0003";
      h[34] = "e(:3.=>-cbB920Yk&+2\u0016HHBk'sb?&f0-a\u0002";
      h[35] = "lR+,Hd.\u000fi\"0m2Ti7\\L?Vs-]\u0016iSui^wnCo!0";
      h[36] = "?!\u001cgX\u0007y8\u001bv$\u0000`8\u0017mX\ba?\t\u0004JQ9$\u0003`H\u00028i";
      h[37] = "c\u00059j\u0002Jn\u001c#ybI>\u001e\u000bf\u0018_8\u001e&`\u00042h\u0002&=\fSo\u0012<ub\u00024\u001c*g\u001a\u000f-\u00069\u0007";
      h[38] = "c}V@7\bndLSW\u0011(BLD&\u00115u(\u00167\u0011itI\u0011'\u000b!\u001a";
      h[39] = "\u000bI<\u000eQH_\u0016:\u0010;D\u0002N?\u0012RH;@?\u0002V.^I:EUOYY \r;";
      h[40] = "M\u001dy\fN\u001e\u000f@;\u00026ӽsL!\r[\f\u000bA8\u0017H";
      h[41] = "rB@&\u0012\u00130\u001f\u0002(j\u000bL\u001c\u001e$\u0012\u00076DB>QasB\u0002!\f\u001b+\u001e\u0018bj";
      h[42] = "\u001ckdvqvZrcg\rsBwmoH\u007fI~\n*u!FjtihzZ";
      h[43] = "yfDC)Lk~\n\u0018E\u0007j~\u001bX\u000b\u001bla\u0013\\9\u001dpkzK{\u0001h;F\u001d%\u0003'\u0004\u0011\u001e8\u0002)8G@:M\u0016";
      h[44] = "G\u001ctDWj\u0005A6J/w\u0014\u0001\u0017V_dy\u0014t\\Ch\u001eG$\u0006\u0015\u0018";
      h[45] = "\u0017\u001ecpaAUC!~\u0019OI\u001e'#!3\u0010\u00072le]V\u001e5}";
      h[46] = "36WDu(l6\u0014SL<b*(E*/U;\u0000N!)b,f\u0013+hik\n\u0012>*6V";
      h[47] = "\\d?\u0011eIQ}%\u0002\u0005P\u0017Y,\u0002hK\u0017n-|>Q\r9/\u001d9A\u0017qA";
      h[48] = "zHN\u0014\u0011l8\u0015\f\u001aiƻD@N\f\u0005n#\u0013\u001eVS\u001e";
      h[49] = "\u001e.)DA/\u001373W!/J &)\u00110P$7Q\u001c)J7W";
      h[50] = "U\u0018&u~\u001f\u0013\u0001!d\u0002\u001a\u000b\u0004/l\u0002K\b]yzi\u0010\r\u0004(";
      h[51] = "\u0016\u0015CNwg\u001b\fY]\u0017pK\u000e=Jws\u001e\u0015\u0000_x}@r";
      h[52] = "GyWBn#W)]\u001e\u001e^k\u0002}7D\u001aGyWBn#W)]\u001e";
      h[53] = "wE\u0015\u00142\u00145\u0018W\u001aJśIM\u0015\f&\u0016.\u001eEVp";
      h[54] = "dp@jw\u0013?u\u0019;\u001b\u00173h'2z\u001e4s\u0002\u0004z\u0004>S\u00135`\u0015\"\u0014@#$\u001dcpM4z\u001e^)\u0005d~E:$\u0012:}x";
      h[55] = "1\u0003wz$8s^5t\\%b\u001e\u0003b8-ubu}c/2\u0006xj=,\u000f_0:9wkR'd:J";
      h[56] = "IU`f/~H@\"9\u0012~\u0002[$[nh\u0019T4\u0000xt\u0016C+;*hAU[ir~@Uf|}p\u001e22`~*\u001f\u000f'optx\u000f#?w/\u001c\u00024at\u0012\u0011R78u/\u0004]9f\u0012";
      h[57] = "\u001am9N\u0014N\u001bx{\u0011)MFvLOO^kgcGI^+cbD\u0011E\u0016vmJO\"";
      h[58] = "Jr5\u000fMc\u0019\"oY=kN1\t\u001fGeE\"R\b\u0003y]rn^]{\u0012M";
      h[59] = "X2\u0014\u0019*2]#S\u0018X\b>\u0007u8\u0013SX2\u0014\u0019*2]#S\u0018";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = h[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4]);
            h[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field b(Class var0, String var1, Class var2) {
      Field var3 = a(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = b(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field c(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               h[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     h[var4] = var13;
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
               var12 = b(138896984604604L, 0L);
            }
         }
      }
   }

   private static Method a(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method b(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = a(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = b(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method d(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = b(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = a(var23, var10, var15, var13, var14);
            if (var26 != null) {
               h[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(138896984604604L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = b(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     h[var4] = var19;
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
               var23 = b(138896984604604L, 0L);
            }
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 210 && var8 != 'j' && var8 != 'Q' && var8 != 'C') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 213) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'a') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 210) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'j') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'Q') {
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

   private static Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = a(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/api/feature/hud/ListHudElement$ListItem" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
