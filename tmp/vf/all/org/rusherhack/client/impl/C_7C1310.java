package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1291;
import net.minecraft.class_1293;
import net.minecraft.class_151;
import net.minecraft.class_2561;
import net.minecraft.class_6880;
import org.rusherhack.client.api.feature.hud.ListHudElement;
import org.rusherhack.client.api.feature.hud.ListHudElement$ListItem;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.local.LocalAccess;

public final class C_7C1310 extends ListHudElement$ListItem {
   private class_1293 Ǫ;
   private final class_6880<class_1291> ɢ;
   private static final long b = C_D10D50.a(-2772473424184931685L, -4639111555945776803L, MethodHandles.lookup().lookupClass()).a(276679864313548L);
   private static final long[] c;
   private static final Integer[] d;
   private static final Map e = new HashMap(13);
   private static final Object[] j = new Object[105];
   private static final String[] k = new String[105];

   public C_7C1310(C_87C01E var1, ListHudElement var2, class_1293 var3) {
      long var4 = b ^ 93501370709802L;
      this.ˢ = var1;
      super(var1, var2);
      long var10004 = 8530201992091334069L;
      this.ɢ = var3.method_5579();
      long var10002 = 8537148935026921356L;
      this.Ǫ = var3;
   }

   @Override
   public boolean shouldRemove() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_7C1310.b J
      // 03: ldc2_w 35378141451237
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 1345140299145840878
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_7A0C66.ʊ ()[Lorg/rusherhack/core/setting/Setting;
      // 11: astore 3
      // 12: ldc2_w 1342264389899941485
      // 15: lload 1
      // 16: pop2
      // 17: pop2
      // 18: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1b: ldc2_w 1345698924388790355
      // 1e: lload 1
      // 1f: pop2
      // 20: pop2
      // 21: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 24: aload 3
      // 25: ifnonnull 5d
      // 28: ifnull 8a
      // 2b: goto 3b
      // 2e: ldc2_w 1346132713481923941
      // 31: lload 1
      // 32: pop2
      // 33: pop2
      // 34: checkcast net/minecraft/class_151
      // 37: invokestatic org/rusherhack/client/impl/C_7C1310.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3a: athrow
      // 3b: ldc2_w 1342264389899941485
      // 3e: lload 1
      // 3f: pop2
      // 40: pop2
      // 41: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 44: ldc2_w 1345698924388790355
      // 47: lload 1
      // 48: pop2
      // 49: pop2
      // 4a: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 4d: goto 5d
      // 50: ldc2_w 1346132713481923941
      // 53: lload 1
      // 54: pop2
      // 55: pop2
      // 56: checkcast net/minecraft/class_151
      // 59: invokestatic org/rusherhack/client/impl/C_7C1310.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5c: athrow
      // 5d: aload 0
      // 5e: ldc2_w 1348505157786618343
      // 61: lload 1
      // 62: pop2
      // 63: pop2
      // 64: getfield org/rusherhack/client/impl/C_7C1310.ɢ Lnet/minecraft/class_6880;
      // 67: ldc2_w 1344937222770421294
      // 6a: lload 1
      // 6b: pop2
      // 6c: pop2
      // 6d: checkcast net/minecraft/class_6880
      // 70: invokevirtual net/minecraft/class_1309.method_6059 (Lnet/minecraft/class_6880;)Z
      // 73: aload 3
      // 74: ifnonnull a0
      // 77: ifne 9c
      // 7a: goto 8a
      // 7d: ldc2_w 1346132713481923941
      // 80: lload 1
      // 81: pop2
      // 82: pop2
      // 83: checkcast net/minecraft/class_151
      // 86: invokestatic org/rusherhack/client/impl/C_7C1310.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 89: athrow
      // 8a: bipush 1
      // 8b: dup
      // 8c: dup
      // 8d: pop2
      // 8e: ireturn
      // 8f: ldc2_w 1346132713481923941
      // 92: lload 1
      // 93: pop2
      // 94: pop2
      // 95: checkcast net/minecraft/class_151
      // 98: invokestatic org/rusherhack/client/impl/C_7C1310.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 9b: athrow
      // 9c: bipush 0
      // 9d: bipush 1
      // 9e: dup
      // 9f: pop2
      // a0: ireturn
   }

   @Override
   public void render(RenderContext param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_7C1310.b J
      // 003: ldc2_w 126593836040560
      // 006: lxor
      // 007: lstore 3
      // 008: ldc2_w 17934092662971003
      // 00b: lload 3
      // 00c: invokedynamic D (JJ)[Lorg/rusherhack/core/setting/Setting; bsm=org/rusherhack/client/impl/C_7C1310.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 5
      // 013: aload 0
      // 014: astore 6
      // 016: aload 6
      // 018: dup
      // 019: ldc2_w 16288844731977881
      // 01c: lload 3
      // 01d: invokedynamic E (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/feature/hud/ListHudElement; bsm=org/rusherhack/client/impl/C_7C1310.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 022: ldc2_w 16604805069688790
      // 025: lload 3
      // 026: invokedynamic E (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment; bsm=org/rusherhack/client/impl/C_7C1310.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b: astore 0
      // 02c: ldc2_w 17963803621948089
      // 02f: lload 3
      // 030: invokedynamic x (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_87C01E; bsm=org/rusherhack/client/impl/C_7C1310.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 035: ldc2_w 16140475807606690
      // 038: lload 3
      // 039: invokedynamic x (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/C_7C1310.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03e: ldc2_w 9412853239767412
      // 041: lload 3
      // 042: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_7C1310.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 047: checkcast java/lang/Boolean
      // 04a: ldc2_w 9967620849640296
      // 04d: lload 3
      // 04e: invokedynamic E (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_7C1310.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053: aload 5
      // 055: ifnonnull 0b2
      // 058: ifeq 0b1
      // 05b: goto 068
      // 05e: ldc2_w 16676971173019632
      // 061: lload 3
      // 062: invokedynamic D (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7C1310.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 067: athrow
      // 068: aload 6
      // 06a: ldc2_w 9057306855487958
      // 06d: lload 3
      // 06e: invokedynamic x (Ljava/lang/Object;JJ)Lnet/minecraft/class_1293; bsm=org/rusherhack/client/impl/C_7C1310.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 073: ldc2_w 14907434428283030
      // 076: lload 3
      // 077: invokedynamic E (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_7C1310.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c: aload 5
      // 07e: ifnonnull 0b2
      // 081: goto 08e
      // 084: ldc2_w 16676971173019632
      // 087: lload 3
      // 088: invokedynamic D (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7C1310.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: athrow
      // 08e: ifeq 0b1
      // 091: goto 09e
      // 094: ldc2_w 16676971173019632
      // 097: lload 3
      // 098: invokedynamic D (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7C1310.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: athrow
      // 09e: bipush 2
      // 09f: bipush 3
      // 0a0: ixor
      // 0a1: dup
      // 0a2: dup
      // 0a3: pop2
      // 0a4: goto 0b5
      // 0a7: ldc2_w 16676971173019632
      // 0aa: lload 3
      // 0ab: invokedynamic D (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7C1310.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: athrow
      // 0b1: bipush 0
      // 0b2: bipush 1
      // 0b3: dup
      // 0b4: pop2
      // 0b5: istore 7
      // 0b7: iload 7
      // 0b9: aload 5
      // 0bb: ifnonnull 182
      // 0be: ifeq 181
      // 0c1: goto 0ce
      // 0c4: ldc2_w 16676971173019632
      // 0c7: lload 3
      // 0c8: invokedynamic D (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7C1310.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd: athrow
      // 0ce: aload 0
      // 0cf: ldc2_w 16761175378662347
      // 0d2: lload 3
      // 0d3: invokedynamic ç (JJ)Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment; bsm=org/rusherhack/client/impl/C_7C1310.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: ldc2_w 16068195039065141
      // 0db: lload 3
      // 0dc: invokedynamic E (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_7C1310.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: aload 5
      // 0e3: ifnonnull 17e
      // 0e6: goto 0f3
      // 0e9: ldc2_w 16676971173019632
      // 0ec: lload 3
      // 0ed: invokedynamic D (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7C1310.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2: athrow
      // 0f3: ifne 16d
      // 0f6: goto 103
      // 0f9: ldc2_w 16676971173019632
      // 0fc: lload 3
      // 0fd: invokedynamic D (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7C1310.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102: athrow
      // 103: aload 0
      // 104: ldc2_w 9776944647550325
      // 107: lload 3
      // 108: invokedynamic ç (JJ)Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment; bsm=org/rusherhack/client/impl/C_7C1310.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10d: ldc2_w 16068195039065141
      // 110: lload 3
      // 111: invokedynamic E (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_7C1310.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 116: aload 5
      // 118: ifnonnull 17e
      // 11b: goto 128
      // 11e: ldc2_w 16676971173019632
      // 121: lload 3
      // 122: invokedynamic D (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7C1310.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 127: athrow
      // 128: ifne 16d
      // 12b: goto 138
      // 12e: ldc2_w 16676971173019632
      // 131: lload 3
      // 132: invokedynamic D (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7C1310.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 137: athrow
      // 138: aload 0
      // 139: ldc2_w 15813491108930174
      // 13c: lload 3
      // 13d: invokedynamic ç (JJ)Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment; bsm=org/rusherhack/client/impl/C_7C1310.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 142: ldc2_w 16068195039065141
      // 145: lload 3
      // 146: invokedynamic E (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_7C1310.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14b: aload 5
      // 14d: ifnonnull 182
      // 150: goto 15d
      // 153: ldc2_w 16676971173019632
      // 156: lload 3
      // 157: invokedynamic D (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7C1310.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15c: athrow
      // 15d: ifeq 181
      // 160: goto 16d
      // 163: ldc2_w 16676971173019632
      // 166: lload 3
      // 167: invokedynamic D (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7C1310.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16c: athrow
      // 16d: bipush 1
      // 16e: dup
      // 16f: dup
      // 170: pop2
      // 171: goto 17e
      // 174: ldc2_w 16676971173019632
      // 177: lload 3
      // 178: invokedynamic D (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7C1310.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17d: athrow
      // 17e: goto 185
      // 181: bipush 0
      // 182: bipush 1
      // 183: dup
      // 184: pop2
      // 185: istore 8
      // 187: aload 6
      // 189: ldc2_w 15923776870231565
      // 18c: lload 3
      // 18d: invokedynamic E (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/font/IFontRenderer; bsm=org/rusherhack/client/impl/C_7C1310.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 192: aload 6
      // 194: ldc2_w 16452737762732384
      // 197: lload 3
      // 198: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_2561; bsm=org/rusherhack/client/impl/C_7C1310.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19d: iload 8
      // 19f: ifeq 1b2
      // 1a2: ldc2_w 10.0
      // 1a5: goto 1b3
      // 1a8: ldc2_w 16676971173019632
      // 1ab: lload 3
      // 1ac: invokedynamic D (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7C1310.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b1: athrow
      // 1b2: dconst_0
      // 1b3: dconst_0
      // 1b4: aload 6
      // 1b6: iload 2
      // 1b7: ldc2_w 17396894134796864
      // 1ba: lload 3
      // 1bb: invokedynamic E (Ljava/lang/Object;IJJ)I bsm=org/rusherhack/client/impl/C_7C1310.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c0: ldc2_w 17548292849109770
      // 1c3: lload 3
      // 1c4: invokedynamic E (Ljava/lang/Object;Ljava/lang/Object;DDIJJ)D bsm=org/rusherhack/client/impl/C_7C1310.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c9: pop2
      // 1ca: iload 7
      // 1cc: ifeq 295
      // 1cf: aload 1
      // 1d0: dup
      // 1d1: ldc2_w 9444672148586995
      // 1d4: lload 3
      // 1d5: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_332; bsm=org/rusherhack/client/impl/C_7C1310.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1da: astore 1
      // 1db: ldc2_w 17101209261468516
      // 1de: lload 3
      // 1df: invokedynamic E (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=org/rusherhack/client/impl/C_7C1310.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e4: astore 2
      // 1e5: aload 6
      // 1e7: ldc2_w 9057306855487958
      // 1ea: lload 3
      // 1eb: invokedynamic x (Ljava/lang/Object;JJ)Lnet/minecraft/class_1293; bsm=org/rusherhack/client/impl/C_7C1310.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f0: ldc2_w 16743016378303471
      // 1f3: lload 3
      // 1f4: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_6880; bsm=org/rusherhack/client/impl/C_7C1310.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f9: ldc2_w 14664192762595489
      // 1fc: lload 3
      // 1fd: invokedynamic D (Ljava/lang/Object;JJ)Lnet/minecraft/class_2960; bsm=org/rusherhack/client/impl/C_7C1310.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 202: astore 0
      // 203: iload 8
      // 205: aload 2
      // 206: dup_x1
      // 207: ldc2_w 17615780657474910
      // 20a: lload 3
      // 20b: invokedynamic E (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=org/rusherhack/client/impl/C_7C1310.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 210: pop
      // 211: ifeq 222
      // 214: fconst_0
      // 215: goto 232
      // 218: ldc2_w 16676971173019632
      // 21b: lload 3
      // 21c: invokedynamic D (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_7C1310.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 221: athrow
      // 222: aload 6
      // 224: ldc2_w 14810423947870092
      // 227: lload 3
      // 228: invokedynamic E (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_7C1310.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22d: ldc2_w 10.0
      // 230: dsub
      // 231: d2f
      // 232: fconst_0
      // 233: ldc2_w 17502277461312321
      // 236: lload 3
      // 237: invokedynamic E (Ljava/lang/Object;FFJJ)Lorg/joml/Matrix3x2f; bsm=org/rusherhack/client/impl/C_7C1310.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23c: aload 2
      // 23d: ldc 0.5
      // 23f: dup
      // 240: ldc2_w 17378844134704334
      // 243: lload 3
      // 244: invokedynamic E (Ljava/lang/Object;FFJJ)Lorg/joml/Matrix3x2f; bsm=org/rusherhack/client/impl/C_7C1310.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 249: aload 2
      // 24a: aload 1
      // 24b: ldc2_w 14955760196891393
      // 24e: lload 3
      // 24f: invokedynamic ç (JJ)Lcom/mojang/blaze3d/pipeline/RenderPipeline; bsm=org/rusherhack/client/impl/C_7C1310.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 254: aload 0
      // 255: bipush 3
      // 256: bipush 2
      // 257: ishr
      // 258: bipush 1
      // 259: dup
      // 25a: pop2
      // 25b: bipush 2
      // 25c: bipush 5
      // 25d: iand
      // 25e: bipush 1
      // 25f: dup
      // 260: pop2
      // 261: sipush 29600
      // 264: ldc2_w 7967667974260280501
      // 267: lload 3
      // 268: lxor
      // 269: invokedynamic l (IJ)I bsm=org/rusherhack/client/impl/C_7C1310.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26e: bipush 1
      // 26f: dup
      // 270: pop2
      // 271: sipush 32708
      // 274: ldc2_w 1781367715988750546
      // 277: lload 3
      // 278: lxor
      // 279: invokedynamic l (IJ)I bsm=org/rusherhack/client/impl/C_7C1310.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27e: bipush 1
      // 27f: dup
      // 280: pop2
      // 281: ldc2_w 16922213075574921
      // 284: lload 3
      // 285: invokedynamic E (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IIIIJJ)V bsm=org/rusherhack/client/impl/C_7C1310.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28a: ldc2_w 16025278317485501
      // 28d: lload 3
      // 28e: invokedynamic E (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=org/rusherhack/client/impl/C_7C1310.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 293: pop
      // 294: pop2
      // 295: return
   }

   @Override
   public double getWidth() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_7C1310.b J
      // 03: ldc2_w 39788714316933
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 1570315792447541134
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_7A0C66.ʊ ()[Lorg/rusherhack/core/setting/Setting;
      // 11: astore 3
      // 12: aload 0
      // 13: ldc2_w 1571129023589465080
      // 16: lload 1
      // 17: pop2
      // 18: pop2
      // 19: invokevirtual org/rusherhack/client/api/feature/hud/ListHudElement$ListItem.getFontRenderer ()Lorg/rusherhack/client/api/render/font/IFontRenderer;
      // 1c: aload 0
      // 1d: ldc2_w 1572515059289256690
      // 20: lload 1
      // 21: pop2
      // 22: pop2
      // 23: invokevirtual org/rusherhack/client/api/feature/hud/ListHudElement$ListItem.toString ()Ljava/lang/String;
      // 26: ldc2_w 1573856523690468477
      // 29: lload 1
      // 2a: pop2
      // 2b: pop2
      // 2c: checkcast java/lang/String
      // 2f: invokeinterface org/rusherhack/client/api/render/font/IFontRenderer.getStringWidth (Ljava/lang/String;)D 2
      // 34: aload 0
      // 35: ldc2_w 1570215755666779980
      // 38: lload 1
      // 39: pop2
      // 3a: pop2
      // 3b: getfield org/rusherhack/client/impl/C_7C1310.ˢ Lorg/rusherhack/client/impl/C_87C01E;
      // 3e: ldc2_w 1570631193530643031
      // 41: lload 1
      // 42: pop2
      // 43: pop2
      // 44: getfield org/rusherhack/client/impl/C_87C01E.ǫ Lorg/rusherhack/core/setting/BooleanSetting;
      // 47: ldc2_w 1572926022702331009
      // 4a: lload 1
      // 4b: pop2
      // 4c: pop2
      // 4d: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 50: checkcast java/lang/Boolean
      // 53: ldc2_w 1573513759688865437
      // 56: lload 1
      // 57: pop2
      // 58: pop2
      // 59: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 5c: aload 3
      // 5d: ifnonnull ce
      // 60: ifeq cd
      // 63: goto 73
      // 66: ldc2_w 1571308283560225285
      // 69: lload 1
      // 6a: pop2
      // 6b: pop2
      // 6c: checkcast net/minecraft/class_151
      // 6f: invokestatic org/rusherhack/client/impl/C_7C1310.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 72: athrow
      // 73: aload 0
      // 74: ldc2_w 1573298336909241379
      // 77: lload 1
      // 78: pop2
      // 79: pop2
      // 7a: getfield org/rusherhack/client/impl/C_7C1310.Ǫ Lnet/minecraft/class_1293;
      // 7d: ldc2_w 1567711344530173283
      // 80: lload 1
      // 81: pop2
      // 82: pop2
      // 83: invokevirtual net/minecraft/class_1293.method_5592 ()Z
      // 86: aload 3
      // 87: ifnonnull ce
      // 8a: goto 9a
      // 8d: ldc2_w 1571308283560225285
      // 90: lload 1
      // 91: pop2
      // 92: pop2
      // 93: checkcast net/minecraft/class_151
      // 96: invokestatic org/rusherhack/client/impl/C_7C1310.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 99: athrow
      // 9a: ifeq cd
      // 9d: goto ad
      // a0: ldc2_w 1571308283560225285
      // a3: lload 1
      // a4: pop2
      // a5: pop2
      // a6: checkcast net/minecraft/class_151
      // a9: invokestatic org/rusherhack/client/impl/C_7C1310.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // ac: athrow
      // ad: sipush 9839
      // b0: ldc2_w 333218302866164878
      // b3: lload 1
      // b4: lxor
      // b5: invokedynamic l (IJ)I bsm=org/rusherhack/client/impl/C_7C1310.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ba: bipush 1
      // bb: dup
      // bc: pop2
      // bd: goto d1
      // c0: ldc2_w 1571308283560225285
      // c3: lload 1
      // c4: pop2
      // c5: pop2
      // c6: checkcast net/minecraft/class_151
      // c9: invokestatic org/rusherhack/client/impl/C_7C1310.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // cc: athrow
      // cd: bipush 0
      // ce: bipush 1
      // cf: dup
      // d0: pop2
      // d1: i2d
      // d2: dadd
      // d3: dreturn
   }

   @Override
   public class_2561 getText() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_7C1310.b J
      // 003: ldc2_w 85537571238915
      // 006: lxor
      // 007: lstore 1
      // 008: aload 0
      // 009: astore 5
      // 00b: ldc2_w -5382777785764335864
      // 00e: lload 1
      // 00f: pop2
      // 010: pop2
      // 011: invokestatic org/rusherhack/client/impl/C_7A0C66.ʊ ()[Lorg/rusherhack/core/setting/Setting;
      // 014: ldc2_w -5384842279114132657
      // 017: lload 1
      // 018: pop2
      // 019: pop2
      // 01a: invokestatic net/minecraft/class_2561.method_43473 ()Lnet/minecraft/class_5250;
      // 01d: aload 5
      // 01f: ldc2_w -5380935707595207515
      // 022: lload 1
      // 023: invokedynamic x (Ljava/lang/Object;JJ)Lnet/minecraft/class_1293; bsm=org/rusherhack/client/impl/C_7C1310.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 028: ldc2_w -5384456059955095547
      // 02b: lload 1
      // 02c: invokedynamic D (Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=org/rusherhack/client/impl/C_7C1310.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 031: ldc2_w -5382343283259547300
      // 034: lload 1
      // 035: pop2
      // 036: pop2
      // 037: checkcast net/minecraft/class_2561
      // 03a: invokevirtual net/minecraft/class_5250.method_10852 (Lnet/minecraft/class_2561;)Lnet/minecraft/class_5250;
      // 03d: astore 4
      // 03f: astore 3
      // 040: aload 5
      // 042: ldc2_w -5382664590307897398
      // 045: lload 1
      // 046: pop2
      // 047: pop2
      // 048: getfield org/rusherhack/client/impl/C_7C1310.ˢ Lorg/rusherhack/client/impl/C_87C01E;
      // 04b: ldc2_w -5381874138413157382
      // 04e: lload 1
      // 04f: pop2
      // 050: pop2
      // 051: checkcast org/rusherhack/client/impl/C_87C01E
      // 054: invokestatic org/rusherhack/client/impl/C_87C01E.Ǉ (Lorg/rusherhack/client/impl/C_87C01E;)Lorg/rusherhack/core/setting/EnumSetting;
      // 057: ldc2_w -5381152733233327097
      // 05a: lload 1
      // 05b: pop2
      // 05c: pop2
      // 05d: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 060: checkcast org/rusherhack/client/api/feature/hud/ListHudElement$ColorMode
      // 063: ldc2_w -5384523682011040550
      // 066: lload 1
      // 067: pop2
      // 068: pop2
      // 069: getstatic org/rusherhack/client/api/feature/hud/ListHudElement$ColorMode.DYNAMIC Lorg/rusherhack/client/api/feature/hud/ListHudElement$ColorMode;
      // 06c: ldc2_w -5380982081150912122
      // 06f: lload 1
      // 070: pop2
      // 071: pop2
      // 072: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 075: aload 3
      // 076: ifnonnull 125
      // 079: ifeq 0e8
      // 07c: goto 08c
      // 07f: ldc2_w -5384051753461298557
      // 082: lload 1
      // 083: pop2
      // 084: pop2
      // 085: checkcast net/minecraft/class_151
      // 088: invokestatic org/rusherhack/client/impl/C_7C1310.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 08b: athrow
      // 08c: aload 4
      // 08e: ldc2_w -5382921519738331123
      // 091: lload 1
      // 092: pop2
      // 093: pop2
      // 094: getstatic net/minecraft/class_2583.field_24360 Lnet/minecraft/class_2583;
      // 097: aload 5
      // 099: ldc2_w -5380935707595207515
      // 09c: lload 1
      // 09d: invokedynamic x (Ljava/lang/Object;JJ)Lnet/minecraft/class_1293; bsm=org/rusherhack/client/impl/C_7C1310.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2: ldc2_w -5383977185698761060
      // 0a5: lload 1
      // 0a6: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_6880; bsm=org/rusherhack/client/impl/C_7C1310.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: ldc2_w -5383136020536949754
      // 0ae: lload 1
      // 0af: pop2
      // 0b0: pop2
      // 0b1: invokeinterface net/minecraft/class_6880.comp_349 ()Ljava/lang/Object; 1
      // 0b6: checkcast net/minecraft/class_1291
      // 0b9: ldc2_w -5381561678175730992
      // 0bc: lload 1
      // 0bd: invokedynamic E (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_7C1310.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: ldc2_w -5383840157491718823
      // 0c5: lload 1
      // 0c6: pop2
      // 0c7: pop2
      // 0c8: invokevirtual net/minecraft/class_2583.method_36139 (I)Lnet/minecraft/class_2583;
      // 0cb: ldc2_w -5383611901641800296
      // 0ce: lload 1
      // 0cf: pop2
      // 0d0: pop2
      // 0d1: checkcast net/minecraft/class_2583
      // 0d4: invokevirtual net/minecraft/class_5250.method_27696 (Lnet/minecraft/class_2583;)Lnet/minecraft/class_5250;
      // 0d7: pop
      // 0d8: goto 0e8
      // 0db: ldc2_w -5384051753461298557
      // 0de: lload 1
      // 0df: pop2
      // 0e0: pop2
      // 0e1: checkcast net/minecraft/class_151
      // 0e4: invokestatic org/rusherhack/client/impl/C_7C1310.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e7: athrow
      // 0e8: aload 5
      // 0ea: aload 3
      // 0eb: ifnonnull 12a
      // 0ee: ldc2_w -5382664590307897398
      // 0f1: lload 1
      // 0f2: pop2
      // 0f3: pop2
      // 0f4: getfield org/rusherhack/client/impl/C_7C1310.ˢ Lorg/rusherhack/client/impl/C_87C01E;
      // 0f7: ldc2_w -5382285438590118863
      // 0fa: lload 1
      // 0fb: pop2
      // 0fc: pop2
      // 0fd: getfield org/rusherhack/client/impl/C_87C01E.Ș Lorg/rusherhack/core/setting/BooleanSetting;
      // 100: ldc2_w -5381152733233327097
      // 103: lload 1
      // 104: pop2
      // 105: pop2
      // 106: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 109: checkcast java/lang/Boolean
      // 10c: ldc2_w -5381705249799858661
      // 10f: lload 1
      // 110: pop2
      // 111: pop2
      // 112: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 115: goto 125
      // 118: ldc2_w -5384051753461298557
      // 11b: lload 1
      // 11c: pop2
      // 11d: pop2
      // 11e: checkcast net/minecraft/class_151
      // 121: invokestatic org/rusherhack/client/impl/C_7C1310.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 124: athrow
      // 125: ifeq 28a
      // 128: aload 5
      // 12a: ldc2_w -5380935707595207515
      // 12d: lload 1
      // 12e: invokedynamic x (Ljava/lang/Object;JJ)Lnet/minecraft/class_1293; bsm=org/rusherhack/client/impl/C_7C1310.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 133: fconst_1
      // 134: ldc2_w -5384401079307480693
      // 137: lload 1
      // 138: pop2
      // 139: pop2
      // 13a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 13d: ldc2_w -5381258846025090060
      // 140: lload 1
      // 141: invokedynamic x (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/C_7C1310.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 146: ldc2_w -5381201414355876235
      // 149: lload 1
      // 14a: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_8921; bsm=org/rusherhack/client/impl/C_7C1310.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14f: ldc2_w -5381762167689737258
      // 152: lload 1
      // 153: pop2
      // 154: pop2
      // 155: invokevirtual net/minecraft/class_8921.method_54748 ()F
      // 158: ldc2_w -5384226951306326506
      // 15b: lload 1
      // 15c: invokedynamic D (Ljava/lang/Object;FFJJ)Lnet/minecraft/class_2561; bsm=org/rusherhack/client/impl/C_7C1310.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 161: astore 0
      // 162: ldc2_w -5384842279114132657
      // 165: lload 1
      // 166: pop2
      // 167: pop2
      // 168: invokestatic net/minecraft/class_2561.method_43473 ()Lnet/minecraft/class_5250;
      // 16b: aload 5
      // 16d: ldc2_w -5382664590307897398
      // 170: lload 1
      // 171: pop2
      // 172: pop2
      // 173: getfield org/rusherhack/client/impl/C_7C1310.ˢ Lorg/rusherhack/client/impl/C_87C01E;
      // 176: ldc2_w -5383764020959405292
      // 179: lload 1
      // 17a: pop2
      // 17b: pop2
      // 17c: getfield org/rusherhack/client/impl/C_87C01E.ȓ Lorg/rusherhack/core/setting/BooleanSetting;
      // 17f: ldc2_w -5381152733233327097
      // 182: lload 1
      // 183: pop2
      // 184: pop2
      // 185: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 188: checkcast java/lang/Boolean
      // 18b: ldc2_w -5381705249799858661
      // 18e: lload 1
      // 18f: pop2
      // 190: pop2
      // 191: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 194: ifeq 1b6
      // 197: ldc_w "j"
      // 19a: ldc2_w -5380872109609196720
      // 19d: lload 1
      // 19e: pop2
      // 19f: pop2
      // 1a0: checkcast java/lang/String
      // 1a3: invokestatic org/rusherhack/client/impl/C_86EDD6.p (Ljava/lang/String;)Ljava/lang/String;
      // 1a6: goto 1b9
      // 1a9: ldc2_w -5384051753461298557
      // 1ac: lload 1
      // 1ad: pop2
      // 1ae: pop2
      // 1af: checkcast net/minecraft/class_151
      // 1b2: invokestatic org/rusherhack/client/impl/C_7C1310.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1b5: athrow
      // 1b6: ldc_w ""
      // 1b9: ldc2_w -5380721438063023529
      // 1bc: lload 1
      // 1bd: pop2
      // 1be: pop2
      // 1bf: checkcast java/lang/String
      // 1c2: invokevirtual net/minecraft/class_5250.method_27693 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 1c5: aload 0
      // 1c6: ldc2_w -5382343283259547300
      // 1c9: lload 1
      // 1ca: pop2
      // 1cb: pop2
      // 1cc: checkcast net/minecraft/class_2561
      // 1cf: invokevirtual net/minecraft/class_5250.method_10852 (Lnet/minecraft/class_2561;)Lnet/minecraft/class_5250;
      // 1d2: aload 5
      // 1d4: ldc2_w -5382664590307897398
      // 1d7: lload 1
      // 1d8: pop2
      // 1d9: pop2
      // 1da: getfield org/rusherhack/client/impl/C_7C1310.ˢ Lorg/rusherhack/client/impl/C_87C01E;
      // 1dd: ldc2_w -5383764020959405292
      // 1e0: lload 1
      // 1e1: pop2
      // 1e2: pop2
      // 1e3: getfield org/rusherhack/client/impl/C_87C01E.ȓ Lorg/rusherhack/core/setting/BooleanSetting;
      // 1e6: ldc2_w -5381152733233327097
      // 1e9: lload 1
      // 1ea: pop2
      // 1eb: pop2
      // 1ec: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1ef: checkcast java/lang/Boolean
      // 1f2: ldc2_w -5381705249799858661
      // 1f5: lload 1
      // 1f6: pop2
      // 1f7: pop2
      // 1f8: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 1fb: ifeq 21a
      // 1fe: ldc_w "4"
      // 201: ldc2_w -5381951599840139756
      // 204: lload 1
      // 205: pop2
      // 206: pop2
      // 207: checkcast java/lang/String
      // 20a: goto 21d
      // 20d: ldc2_w -5384051753461298557
      // 210: lload 1
      // 211: pop2
      // 212: pop2
      // 213: checkcast net/minecraft/class_151
      // 216: invokestatic org/rusherhack/client/impl/C_7C1310.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 219: athrow
      // 21a: ldc_w ""
      // 21d: ldc2_w -5380721438063023529
      // 220: lload 1
      // 221: pop2
      // 222: pop2
      // 223: checkcast java/lang/String
      // 226: invokevirtual net/minecraft/class_5250.method_27693 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 229: ldc2_w -5382921519738331123
      // 22c: lload 1
      // 22d: pop2
      // 22e: pop2
      // 22f: getstatic net/minecraft/class_2583.field_24360 Lnet/minecraft/class_2583;
      // 232: aload 5
      // 234: ldc2_w -5382664590307897398
      // 237: lload 1
      // 238: pop2
      // 239: pop2
      // 23a: getfield org/rusherhack/client/impl/C_7C1310.ˢ Lorg/rusherhack/client/impl/C_87C01E;
      // 23d: ldc2_w -5380812779296376759
      // 240: lload 1
      // 241: pop2
      // 242: pop2
      // 243: getfield org/rusherhack/client/impl/C_87C01E.Ϙ Lorg/rusherhack/client/api/setting/ColorSetting;
      // 246: ldc2_w -5381433031570635618
      // 249: lload 1
      // 24a: pop2
      // 24b: pop2
      // 24c: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getValueRGB ()I
      // 24f: ldc2_w -5383840157491718823
      // 252: lload 1
      // 253: pop2
      // 254: pop2
      // 255: invokevirtual net/minecraft/class_2583.method_36139 (I)Lnet/minecraft/class_2583;
      // 258: ldc2_w -5383611901641800296
      // 25b: lload 1
      // 25c: pop2
      // 25d: pop2
      // 25e: checkcast net/minecraft/class_2583
      // 261: invokevirtual net/minecraft/class_5250.method_27696 (Lnet/minecraft/class_2583;)Lnet/minecraft/class_5250;
      // 264: astore 0
      // 265: aload 4
      // 267: ldc2_w -5382426307971058758
      // 26a: lload 1
      // 26b: pop2
      // 26c: pop2
      // 26d: getstatic net/minecraft/class_5244.field_41874 Lnet/minecraft/class_2561;
      // 270: ldc2_w -5382343283259547300
      // 273: lload 1
      // 274: pop2
      // 275: pop2
      // 276: checkcast net/minecraft/class_2561
      // 279: invokevirtual net/minecraft/class_5250.method_10852 (Lnet/minecraft/class_2561;)Lnet/minecraft/class_5250;
      // 27c: aload 0
      // 27d: ldc2_w -5382343283259547300
      // 280: lload 1
      // 281: pop2
      // 282: pop2
      // 283: checkcast net/minecraft/class_2561
      // 286: invokevirtual net/minecraft/class_5250.method_10852 (Lnet/minecraft/class_2561;)Lnet/minecraft/class_5250;
      // 289: pop
      // 28a: aload 4
      // 28c: areturn
   }

   static {
      b();
      long var0 = b ^ 6431962469297L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[3];
      int var5 = 0;
      String var6 = "\u009cîë¼-x@¼\u0081¹`T\fã¢Ðöç§5«u\u00854";
      int var7 = "\u009cîë¼-x@¼\u0081¹`T\fã¢Ðöç§5«u\u00854".length();
      byte var4 = 0;

      do {
         int var10001 = var4;
         var4 += 8;
         byte[] var9 = var6.substring(var10001, var4).getBytes("ISO-8859-1");
         var10001 = var5++;
         long var10 = ((long)var9[0] & 255L) << 56
            | ((long)var9[1] & 255L) << 48
            | ((long)var9[2] & 255L) << 40
            | ((long)var9[3] & 255L) << 32
            | ((long)var9[4] & 255L) << 24
            | ((long)var9[5] & 255L) << 16
            | ((long)var9[6] & 255L) << 8
            | (long)var9[7] & 255L;
         byte[] var12 = var2.doFinal(
            new byte[]{
               (byte)((int)(var10 >>> 56)),
               (byte)((int)(var10 >>> 48)),
               (byte)((int)(var10 >>> 40)),
               (byte)((int)(var10 >>> 32)),
               (byte)((int)(var10 >>> 24)),
               (byte)((int)(var10 >>> 16)),
               (byte)((int)(var10 >>> 8)),
               (byte)((int)var10)
            }
         );
         long var10004 = ((long)var12[0] & 255L) << 56
            | ((long)var12[1] & 255L) << 48
            | ((long)var12[2] & 255L) << 40
            | ((long)var12[3] & 255L) << 32
            | ((long)var12[4] & 255L) << 24
            | ((long)var12[5] & 255L) << 16
            | ((long)var12[6] & 255L) << 8
            | (long)var12[7] & 255L;
         byte var14 = -1;
         var8[var10001] = var10004;
      } while (var4 < var7);

      c = var8;
      d = new Integer[3];
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 16184;
      if (d[var3] == null) {
         byte[] var4 = new byte[]{
            (byte)((int)(var1 >>> 56)),
            (byte)((int)(var1 >>> 48)),
            (byte)((int)(var1 >>> 40)),
            (byte)((int)(var1 >>> 32)),
            (byte)((int)(var1 >>> 24)),
            (byte)((int)(var1 >>> 16)),
            (byte)((int)(var1 >>> 8)),
            (byte)((int)var1)
         };
         long var5 = c[var3];
         byte[] var7 = new byte[]{
            (byte)((int)(var5 >>> 56)),
            (byte)((int)(var5 >>> 48)),
            (byte)((int)(var5 >>> 40)),
            (byte)((int)(var5 >>> 32)),
            (byte)((int)(var5 >>> 24)),
            (byte)((int)(var5 >>> 16)),
            (byte)((int)(var5 >>> 8)),
            (byte)((int)var5)
         };
         Long var8 = Thread.currentThread().threadId();
         Object[] var9 = (Object[])e.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               e.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("org/rusherhack/client/impl/C_7C1310", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         d[var3] = var15;
      }

      return d[var3];
   }

   private static int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = a(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_7C1310" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (k[var4] != null) {
         return var4;
      } else {
         Object var5 = j[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 22;
               case 1 -> 26;
               case 2 -> 8;
               case 3 -> 33;
               case 4 -> 47;
               case 5 -> 7;
               case 6 -> 61;
               case 7 -> 9;
               case 8 -> 59;
               case 9 -> 2;
               case 10 -> 46;
               case 11 -> 56;
               case 12 -> 5;
               case 13 -> 3;
               case 14 -> 52;
               case 15 -> 30;
               case 16 -> 48;
               case 17 -> 40;
               case 18 -> 19;
               case 19 -> 41;
               case 20 -> 13;
               case 21 -> 54;
               case 22 -> 37;
               case 23 -> 27;
               case 24 -> 63;
               case 25 -> 62;
               case 26 -> 14;
               case 27 -> 24;
               case 28 -> 58;
               case 29 -> 36;
               case 30 -> 29;
               case 31 -> 16;
               case 32 -> 50;
               case 33 -> 49;
               case 34 -> 0;
               case 35 -> 60;
               case 36 -> 12;
               case 37 -> 11;
               case 38 -> 53;
               case 39 -> 42;
               case 40 -> 57;
               case 41 -> 38;
               case 42 -> 17;
               case 43 -> 34;
               case 44 -> 10;
               case 45 -> 32;
               case 46 -> 6;
               case 47 -> 35;
               case 48 -> 39;
               case 49 -> 18;
               case 50 -> 28;
               case 51 -> 1;
               case 52 -> 25;
               case 53 -> 43;
               case 54 -> 45;
               case 55 -> 15;
               case 56 -> 4;
               case 57 -> 21;
               case 58 -> 51;
               case 59 -> 31;
               case 60 -> 44;
               case 61 -> 55;
               case 62 -> 20;
               default -> 23;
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

            k[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      j[0] = "Z~\n\r+tFd\bQ1`VgC@5hPb\u0019\r0lE`CƲ";
      j[1] = "\u0011[\u0005r/C\rA\u0007.5W\u001dBL?1_\u001bG\u0016r4[\u000eELч";
      j[2] = "<P\\U\u001cC J^\t\u0006W0I\u0015\u0018\u0002_6LOU\u000fF:\f]\u001e\u000fB&P^U\u0006C7\fw\u0012\u001dB\u001bW_>\u0002S>GU\u000fJz:QO2\u001aS>";
      j[3] = "!\u0014\u00128\u0012k*\u001b\u0003wos9\u001c\n>";
      j[4] = ",Te|b\\0Ng xH M,1|@&Hv|qY*\bp7~M&T,4\u007fG7\bK\u0014\u007fG7tg<tL1Cp";
      j[5] = "g,yk \u001bg,n7,\u0014}gn),\u0001z\u0016<wtA";
      j[6] = "Nc\u0004sc{Ry\u0006/yoBzM>~|D?\u00108ezH\u007f\u0004sSaN}\u0006<\u007f]De\u00174\u007fi";
      j[7] = "\u0013e I\u0006z\u000f\u007f\"\u0015\u001cn\u001f|i\u0004\u001b}\u001994\u0002\u0000{\u0015y I'j\bc.\t\u0013";
      j[8] = "e\u0019C^M6n\u0016R\u0011,8e\u001dVK";
      j[9] = boolean.class;
      k[9] = "java/lang/Boolean";
      j[10] = double.class;
      k[10] = "java/lang/Double";
      j[11] = "\\(\u001fY?6W'\u000e\u0016S5Y%\fY\u007f";
      j[12] = "!\u000el9XY!\u000e{eTV;E{{TC<4)\"\u0004";
      j[13] = "yDkkC\u001de^i7Y\tu]\"&]\u0001sXxkX\u0005fZ\"Ѡ";
      j[14] = "@.\u0016G/\"i\u0017\n]-~s\u0003\u001a^fot\u0010\u001c\u001b;io\u0016\u0010[/\"H\u0007\rA!b|Y";
      j[15] = "DcT\u000f/6XyVS5\"Hz\u001dB1*N\u007fG\u000f<3B?UD<7^cV\u000f56O?{T9\u0006Gt^D37\u000fP_H:-Ft]U";
      j[16] = "\rq_\u0018A<\u000fo\u0016{J'\u0010j@\u0005Sa\u0004PLWH8";
      j[17] = "pzBT6sl`@\b,g|c\u000b\u0019(ozfQT%vv&C\u001f%rjz@T,s{&i\u00137rW}A?(crmK\u000e";
      j[18] = "3\bp,C\u000e/\u0012rpY\u001a?\u00119a]\u00129\u0014c,P\u000b5Teg_\u001f9\b9PT\u00158\u001feA^\u0015(\u001fov";
      j[19] = "\r\u001dISib\r\u001d^\u000fem\u0017V^\u0011ex\u0010'\u000eN6";
      j[20] = "\u001b\"\r\u001f_f\u001b\"\u001aCSi\u0001i\u001a]S|\u0006\u0018K\u0004\u0004>";
      j[21] = "\u0013\tA\"Ji\u001a\u0007Bk\td\u001c\u0007Vi\u0014b^\u0016E|Bj\u0019\bI\"uc\u001e\u0002I~wo\u0000\u0003@eIc";
      j[22] = "\u0011+E\u001e\u0001-\u0011+RB\r\"\u000b`R\\\r7\f\u0011\u0003\tZt";
      j[23] = int.class;
      k[23] = "java/lang/Integer";
      j[24] = void.class;
      k[24] = "java/lang/Void";
      j[25] = "vdP^>4j~R\u0002$ z}\u0019\u0013 (|xC^-1p8Q\u0015-5ldR^$4}8\u007f\u0005(\u0004usZ\u0015\"5";
      j[26] = "_rA2\u007fI_rVnsFE9VpsSBH\u0003$*\u0010";
      j[27] = "\r*2\u001an&\r*%Fb)\u0017a%Xb<\u0010\u0010u\u0006:";
      j[28] = "[^nM4\u0014[^y\u00118\u001bA\u0015y\u000f8\u000eFd+SnD\f";
      j[29] = float.class;
      k[29] = "java/lang/Float";
      j[30] = "-\u001bb5&\r/\u0005+V-\u00160\u0000}(4P$";
      j[31] = "e\\\u000e>Ube\\\u0019bYm\u007f\u0017\u0019|YxxfO#\f3";
      j[32] = "6gS\u0012\u000f\u0012*}QN\u0015\u0006:~\u001a_\u0011\u000e<{@\u0012\u0014\n)y\u001aδ";
      j[33] = "\u0006\u001eDdiV\u001a\u0004F8sB\n\u0007\r)wJ\f\u0002WdzS\u0000BP/oW\u0000\u0002DdXL\u0005\u0003Q\u0019~W\u001d\u0005M-";
      j[34] = "\u0010A\u0012{B\u0017\u0010A\u0005'N\u0018\n\n\u00059N\r\r{Sg\u001aN";
      j[35] = "\u000e\u0000/W?\u0003\u000e\u00008\u000b3\f\u0014K8\u00153\u0019\u0013:mJj";
      j[36] = "z\u0012V\u000fK\u000fz\u0012ASG\u0000`YAMG\u0015g(\u001a\u0018\u0014W";
      j[37] = "q\u001dVoZ7m\u0007T3@#}\u0004\u001f\"D+{\u0001EoI2wAW$I6k\u001dTo@7zA}([6V\u001aU\u0004D's\n_5\f\u0001q\u0003^3e-z\n";
      j[38] = ",\u001f\u001f:PI,\u001f\bf\\F6T\bx\\S1%Y!\u0005\u0013";
      j[39] = "_%j\u001b\u000bh_%}G\u0007gEn}Y\u0007rB\u001f-\u0004V";
      j[40] = "TLYHbPTLN\u0014n_N\u0007N\nnJIv\u001cT6\b";
      j[41] = "`D\u0014\u001b\u0016@`D\u0003G\u001aOz\u000f\u0003Y\u001aZ}~Q\u0007B\u001b";
      j[42] = "9R3U\u0000\u007f%H1\t\u001ak5Kz\u0018\u001dx3\u000e5\u0015\u001bg7T=\u0014\u001c$\u0017N=\u0016\u0013~?O:";
      j[43] = "\u0005>Rtm\u000e\u0019$P(w\u001a\t'\u001b9p\t\u000fbF?k\u000f\u0003\"RtZ\u0015\u001f!f?k\u000f\u0003\"R";
      j[44] = "\u001d*ZJ\u00079\u001d*M\u0016\u000b6\u0007aM\b\u000b#\u0000\u0010\u001bV^d";
      j[45] = "&\u0006/\u0017o\u0012:\u001c-Ku\u0006*\u001ffZq\u000e,\u001a<\u0017|\u0017 Z\u000fUr\u0005(\u0018;";
      j[46] = "9_\u0006\u0012U\u00069_\u0011NY\t#\u0014\u0011PY\u001c$eE\b\u000e";
      j[47] = "V0;~V/\u001e:&n2c\b\u001b>oSy\u0000@x)\rm\u00152$i\nbo";
      j[48] = "\fmo\u0002]\u001b\u001apy\u007fƄ}P`mN\u0006L\u001b>q\u001a";
      j[49] = "x\u001b2\u0004g\u0013\"[s\u001e\u001c\u0007\u001dX7Fn\u0005o\u0004wAa\u007f'^4\u000bf\r{\u001e3\u0004\u001c";
      j[50] = "\u0004\u000feh\r1\r^n,i΅=\u0001{*\u000e)^\u0006a,R";
      j[51] = "{P+.udmX<.\u000f<pO,\"c\u000e'\frt4Y'\u000fs7u+{Ot8\u000f?~T'?2)vC'E";
      j[52] = "H\u0013\u0013EbmCF\u001b\u001cXyB\u0005\u0001C4K\u0012E^\u001di\u001cH\b\u0001I*s^C\u001bKX";
      j[53] = "\u0019\u007f\u0000/\\*If\f-\"'IbnzF5I\u001e\rwF8FpNkZ7$";
      j[54] = "9X\u0018ZG`)Y\u001b@\u007f4(H\u0002G\u001e0)!\u0016K\u001879Z\u001bXFcR";
      j[55] = "ct\u0002!\u000f\u000e'8\u0017~uXc7\u0013y\u000e5'.\u001em\u0017[d2\u0002bu\u000bu7\u0019g\u001fOeu\u0010\u001d";
      j[56] = "ly(w31'z?eMa:j\u0018k7o1y\u001cv!r7\u0016y+r|-d%kusW)ze=s.($tt\u000e";
      j[57] = "'\u001ef\u0006?B \u0004`ZCN/\u001dG\b'\\/;V+CN'\u000b\"Q9\u001c(\u000eya";
      j[58] = "~P\u0007xW\u0010-\u001d\u0012*9tPx QtfK \u001eeIEy\u0018M(\\\u0017";
      j[59] = "F/\"$hIMst8\u0014L]! (C\u001b\u0002|{DsHN-~5x\u001dFt";
      j[60] = "\bq77\u001d\u0014\u001e:-5o\u001e\u0002|7=\u0003,R<hf_{\fkh;\u0000\u001c\u0005c5eo";
      j[61] = "iX\u000e;C\u00129TK\"*B>V\u00123CN\u0007X\u0012#G(g^\u000b=PB#NI4*";
      j[62] = "\b>:W\u0018=\u001e#,*ɉ[\u000eog\u0010\u001ab\u001eb;M";
      j[63] = "]ja%m\u001c\u001f3{)S\u0016K\u007f{)?$\u001b>&pS\u001cCi ~)NLl{N";
      j[64] = "\u001dFaMH|\u0010U?\u0019#b\u001cVfFOPL\u00109\u0019\u001d\u0007\u001f\u0017}]YuNG=G#i\rGvDLdJDa!Lb\u001b\u00116[\u001em\u001eJ\u0006NFmJ\u001a|\u001cIh\u0011*iDI<AP;KLgqEcK\u00187\u000b\u0017lNC\u0007\u001eRt@\u001e:KXb\u0011#";
      j[65] = "4:u4\u0007$-pkex1H0+`\ng:lkg\u0005\u001dr6(-\u0002o.v/\"x";
      j[66] = "?+kC\u000f\u00176z`\u0007kƼ\u0006ya\u001fV\u0017bp0\u0014\u0012s{p7\u0000\r\u0013m24Nk";
      j[67] = "\u0006\u001cR\u000bw\n\u0016\u001dQ\u0011OI\n\u001e]v%P\u0006\u0004Z\u000f1IV\u001d0";
      j[68] = "\u0007\u001fh;QK\u0011\u0017\u007f;+\u0013\f\u0000o7G!XD?m\u0011v\f\u001do!\u0013L\u001a\u001c0 +\u0010\u0002\u001bd*\u0016\u0006\n\fdP";
      j[69] = "\r\u000b_\u001dh\\\u0004ZTY\fȨ4\\RRpJU]\u000fF`";
      j[70] = "Is- 2X]j}9XZH{\",XBH-'.?K@pyA;J\u001cs)&2BA-F%dCNn(z*]\u0013\u0012";
      j[71] = "L\u0013]*\u0007k\u0004\u0019@:c4\u0018\u001fo&\u0007<\u000fcK$\t`E\u0019\u0019+\f;u\fA+Xk\u000f^N.\u0003[";
      j[72] = "zne<c\u0019nw5%\t\u001cjfh&m\tlb\u000e>b_q`i7j\u0002/\u000fm66\u0001\u007fhd>k_\u0010k2?d\u001c~4|!9`";
      j[73] = "\u0003^kz\u0018IH]|hf\u001aBX\u007fA\u001a\fYWo\u001a\u0002\u0006\\Oqw\u0007\u0017DX\u0000%_\u0004HLy$\u0001\u0015\u00011?#\u0014\u0006EH>}\u0005O8^ep]FB\fju\u0006v\u0007\brj\u001b\u000f\u0006Vc#f";
      j[74] = "\u0016\u0015:s8\u0003\u0002\fjjR\u0002\u0001\u000f1W;\u0006\u0006\u0015!\u00128\u001b\u0017\u0015;k,\u0002G\fQ";
      j[75] = "\u001c\tu1Ag\bKi9p6\u0000\u0018`l'dXE;<p5\u0000\u0015u8J#\u0001Jt";
      j[76] = "X\u0000Y\u0003\u001d4\u001a\u0011\u000e\u0018 6@\f\u0007\u0017wb\u001dZ]C !@[\u001bFLcQ\f\u0000";
      j[77] = "\"\n\u0014sX=;\u0019A(251\u0004\u0010%^\u0007b@Ms21`IJ{\u000b!m\u0015\u0017B\f?!\u001b\n(H/c\u0012p";
      j[78] = "J\u0002\u0014 \u0017?\u001dU\u000b)+ˌ{\t\u0000q\u001b5\u0004@\na\u0010N";
      j[79] = "\u000b\u007fk=Gz\u001db}@ʖ\u001cUyf}\u0018x\\(m9";
      j[80] = "oTO7Y}<\u0019Ze7\u0019A|h\u0011z\u0003ZieZ^5vIQb\rxc\u001b";
      j[81] = "f66a\u0012+v;j<+y`o\u007f\f\u0010.6\n:?Obedy#Sm\u0007";
      j[82] = "}c6wL]5i+g(\u0002)o\u0001{N\u0011\u001e~)pE\u0017)iO'G\u0006$mplD\u00116\u0013";
      j[83] = "8DFhm\u0014,]\u0016q\u0007\u00155]h`{\u00173U-cf\u00063OTw\u007fV*%";
      j[84] = "=gV\t\u0006!n*C[ht-jO\u0000\u0013\u0019isB\u0014\nw*o^\u001bh';jE\u001e\u0002c+(Ld";
      j[85] = "-=[6P\u0017$lPr4Ɛ\u0014jVyH\u0001uk\u000bmX";
      j[86] = "*%.<W+!yx +.1+,0|yo|t\\U24w\"1L!a,";
      j[87] = "SX\u0007j\u00166\u001bR\u001azri\u0007T&h\bk\fT~jM9\u000fU\u0012nN}\t(";
      j[88] = "P\bR36%YYYwRɚi__|.3\b^\u0002h>";
      j[89] = "x\u0001\u001eQ\tZn\u001c\b,]Qc0\u001f\\N<r\r\u0012]\n\u0006d\fM\\2";
      j[90] = "p+\r\u0012%\bf#\u001a\u0012_P{4\n\u001e3b,wTHa5o)P\u0001bY-8\u0007\u001a_Su/\u0001\u0003bE}8\u0001y";
      j[91] = "\ta)JnE\u0000js\n\u0013\u0011\u0004{]\u0015r\u0011\u000fby\u0017o~\u0000wd\u001c}FS:qN\u0013";
      j[92] = "\u0001ZigwO\u0017G\u007f\u001a%)W\u000f<p*[\u0003\fk L\u0018^\u000eo|>L]Y?\u001a";
      j[93] = "Bz$)!<\t$8}Ah\u0014f*\u007f-ZD'u)AlE+p!x|Hw-\u0018";
      j[94] = "1|J7}kb1_e\u0013\u0019\u001fPf\u001dV\u0004\u001cAt\u0006\u0013:(|W4+iei\u0005";
      j[95] = "F?#>\tf\u0004.t%4oR\"y!X]\u0004` }\u0005\nP;s}\u0004p\u00024v&4s^da{X1O3zF";
      j[96] = "\n,|8\u0005@Vxmf\u007f\u001e\u0005mwd\u0013,W()?C{\t-&9FB\u0019 zd\u007f\u0015\u0014|gf\u0010\u0018S\u007fp\u0003";
      j[97] = "g@5%1j{Qw4NtqGn<\"F!\u00061dN*|U?;\u007fa\"Ik[-z#Za<$r~\u0004\u000e8%.}Ti1-s#;c:.`$\u0001u;qa\u001c";
      j[98] = "\u0007\u001fX)~\u0000\u0011\u0002NT*\u000b\u001c-U89\u0006`M\r&5\u001b\u0019LS7|f";
      j[99] = "Y\u0001xxV>\u0012_d,6j\u000f\u001dv.ZX_\\'s61\r\u001cu3\\u\u001d^|I";
      j[100] = "k_\r\u0007}`pD\u0003\u000f@ihW\u0018\u0000\u0017:7\nLW@i4A\u0000\u001628d\u0001\u001a";
      j[101] = "-\t`h-RiEu7W%\u0005qQ\u0011\u0016\"TN&,k\u0013o\nj94";
      j[102] = "\u0017\u0002.L<<\u001eS%\bXů.R/\u001fi8\u001f\u0019q\u0003=XH\n(\u001a\"e^\u0002?\u001aX";
      j[103] = "\u001a-.p#9\u000f22{M=\u000fJ/v+8\u0018!$*}$";
      j[104] = "|\f\f\bmSj\rS\tU\f|\u0011\f\u001e9>-VPFniw\u000e\u000b\u0012/Ta\u0006\u001c\u0012U";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = j[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(k[var4]);
            j[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field c(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field d(Class var0, String var1, Class var2) {
      Field var3 = c(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = d(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field g(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = k[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               j[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     j[var4] = var13;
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
               var12 = f(568761748193012L, 0L);
            }
         }
      }
   }

   private static Method c(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method d(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = c(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = d(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method h(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = k[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = f(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = c(var23, var10, var15, var13, var14);
            if (var26 != null) {
               j[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f(568761748193012L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = d(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     j[var4] = var19;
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
               var23 = f(568761748193012L, 0L);
            }
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'x' && var8 != 'L' && var8 != 231 && var8 != 216) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'E') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'D') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'x') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'L') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 231) {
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

   private static Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = b(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_7C1310" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
