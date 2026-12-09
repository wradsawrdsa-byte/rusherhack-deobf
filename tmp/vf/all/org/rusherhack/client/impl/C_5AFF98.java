package org.rusherhack.client.impl;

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
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.local.LocalAccess;

public final class C_5AFF98 extends C_8509E6 {
   private final Window І;
   private static final long a = C_D10D50.a(7775359382555374272L, -4747324416632833926L, MethodHandles.lookup().lookupClass()).a(20548113741533L);
   private static final long c;
   private static final Object[] e = new Object[71];
   private static final String[] f = new String[71];

   @Override
   public boolean ϕ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_5AFF98.a J
      // 03: ldc2_w 89074280678540
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -6482511900343433490
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_75C3F6.l ()[I
      // 11: astore 3
      // 12: aload 0
      // 13: ldc2_w -6479197136943745474
      // 16: lload 1
      // 17: pop2
      // 18: pop2
      // 19: getfield org/rusherhack/client/impl/C_5AFF98.І Lorg/rusherhack/client/api/feature/window/Window;
      // 1c: ldc2_w -6479841254061452416
      // 1f: lload 1
      // 20: pop2
      // 21: pop2
      // 22: invokevirtual org/rusherhack/client/api/feature/window/Window.isHidden ()Z
      // 25: aload 3
      // 26: ifnull 54
      // 29: ifne 50
      // 2c: goto 3c
      // 2f: ldc2_w -6478586143591216681
      // 32: lload 1
      // 33: pop2
      // 34: pop2
      // 35: checkcast net/minecraft/class_151
      // 38: invokestatic org/rusherhack/client/impl/C_5AFF98.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3b: athrow
      // 3c: bipush 3
      // 3d: bipush 5
      // 3e: iand
      // 3f: dup
      // 40: dup
      // 41: pop2
      // 42: ireturn
      // 43: ldc2_w -6478586143591216681
      // 46: lload 1
      // 47: pop2
      // 48: pop2
      // 49: checkcast net/minecraft/class_151
      // 4c: invokestatic org/rusherhack/client/impl/C_5AFF98.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4f: athrow
      // 50: bipush 0
      // 51: bipush 1
      // 52: dup
      // 53: pop2
      // 54: ireturn
   }

   @Override
   public void ц() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_5AFF98.a J
      // 03: ldc2_w 17791678566939
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 3503304531393646713
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_75C3F6.l ()[I
      // 11: astore 3
      // 12: aload 0
      // 13: dup
      // 14: ldc2_w 3495362468979990697
      // 17: lload 1
      // 18: pop2
      // 19: pop2
      // 1a: getfield org/rusherhack/client/impl/C_5AFF98.І Lorg/rusherhack/client/api/feature/window/Window;
      // 1d: swap
      // 1e: ldc2_w 3495362468979990697
      // 21: lload 1
      // 22: pop2
      // 23: pop2
      // 24: getfield org/rusherhack/client/impl/C_5AFF98.І Lorg/rusherhack/client/api/feature/window/Window;
      // 27: ldc2_w 3496406961204446487
      // 2a: lload 1
      // 2b: pop2
      // 2c: pop2
      // 2d: invokevirtual org/rusherhack/client/api/feature/window/Window.isHidden ()Z
      // 30: aload 3
      // 31: ifnull 5e
      // 34: ifne 5d
      // 37: goto 47
      // 3a: ldc2_w 3494847287607156544
      // 3d: lload 1
      // 3e: pop2
      // 3f: pop2
      // 40: checkcast net/minecraft/class_151
      // 43: invokestatic org/rusherhack/client/impl/C_5AFF98.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 46: athrow
      // 47: bipush 3
      // 48: bipush 1
      // 49: ishr
      // 4a: dup
      // 4b: dup
      // 4c: pop2
      // 4d: goto 61
      // 50: ldc2_w 3494847287607156544
      // 53: lload 1
      // 54: pop2
      // 55: pop2
      // 56: checkcast net/minecraft/class_151
      // 59: invokestatic org/rusherhack/client/impl/C_5AFF98.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5c: athrow
      // 5d: bipush 0
      // 5e: bipush 1
      // 5f: dup
      // 60: pop2
      // 61: ldc2_w 3495687710865979209
      // 64: lload 1
      // 65: pop2
      // 66: pop2
      // 67: invokevirtual org/rusherhack/client/api/feature/window/Window.setHidden (Z)V
      // 6a: aload 0
      // 6b: invokedynamic run (Lorg/rusherhack/client/impl/C_5AFF98;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, org/rusherhack/client/impl/C_5AFF98.lambda$onClick$0 ()V, ()V ]
      // 70: ldc2_w 3495336773396207221
      // 73: lload 1
      // 74: pop2
      // 75: pop2
      // 76: checkcast java/lang/Runnable
      // 79: invokestatic org/rusherhack/client/api/RusherHackAPI.schedule (Ljava/lang/Runnable;)V
      // 7c: return
   }

   public C_5AFF98(C_426697 var1, C_426697 var2, Window var3) {
      super(var2);
      this.Ə = var1;
      this.І = var3;
   }

   @Override
   public void render(RenderContext param1, double param2, double param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_5AFF98.a J
      // 003: ldc2_w 123600403811271
      // 006: lxor
      // 007: lstore 6
      // 009: ldc2_w -6250331424248067675
      // 00c: lload 6
      // 00e: invokedynamic q (JJ)[I bsm=org/rusherhack/client/impl/C_5AFF98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: astore 8
      // 015: aload 0
      // 016: aload 1
      // 017: astore 0
      // 018: astore 1
      // 019: aload 1
      // 01a: dup
      // 01b: dup2
      // 01c: dup2
      // 01d: dup2
      // 01e: ldc2_w -6243439293854819028
      // 021: lload 6
      // 023: invokedynamic x (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/IRenderer2D; bsm=org/rusherhack/client/impl/C_5AFF98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 028: astore 2
      // 029: ldc2_w -6243212525614243264
      // 02c: lload 6
      // 02e: invokedynamic x (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/font/IFontRenderer; bsm=org/rusherhack/client/impl/C_5AFF98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 033: astore 3
      // 034: aload 0
      // 035: ldc2_w -6242816595463930930
      // 038: lload 6
      // 03a: invokedynamic x (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=org/rusherhack/client/impl/C_5AFF98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03f: astore 0
      // 040: ldc2_w -6250114870410756609
      // 043: lload 6
      // 045: invokedynamic x (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_5AFF98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: dstore 9
      // 04c: ldc2_w -6242951210917672243
      // 04f: lload 6
      // 051: invokedynamic x (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_5AFF98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 056: dstore 11
      // 058: ldc2_w -6243516483735582462
      // 05b: lload 6
      // 05d: invokedynamic x (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_5AFF98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 062: pop2
      // 063: ldc2_w -6243594068754903147
      // 066: lload 6
      // 068: invokedynamic x (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_5AFF98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d: dstore 13
      // 06f: ldc2_w -6243993294836776779
      // 072: lload 6
      // 074: invokedynamic Î (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_426697; bsm=org/rusherhack/client/impl/C_5AFF98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: ldc2_w -6242032564262816513
      // 07c: lload 6
      // 07e: invokedynamic x (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_5AFF98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 083: dstore 15
      // 085: dload 9
      // 087: aload 1
      // 088: ldc2_w -6243993294836776779
      // 08b: lload 6
      // 08d: invokedynamic Î (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_426697; bsm=org/rusherhack/client/impl/C_5AFF98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 092: ldc2_w -6243946043474542879
      // 095: lload 6
      // 097: invokedynamic q (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_5AFF98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: i2d
      // 09d: dadd
      // 09e: dstore 17
      // 0a0: dload 11
      // 0a2: aload 1
      // 0a3: ldc2_w -6243993294836776779
      // 0a6: lload 6
      // 0a8: invokedynamic Î (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_426697; bsm=org/rusherhack/client/impl/C_5AFF98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ad: ldc2_w -6242208220651829375
      // 0b0: lload 6
      // 0b2: invokedynamic q (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_5AFF98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b7: i2d
      // 0b8: dadd
      // 0b9: dstore 19
      // 0bb: ldc2_w -6242440008120174219
      // 0be: lload 6
      // 0c0: invokedynamic Î (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/feature/window/Window; bsm=org/rusherhack/client/impl/C_5AFF98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5: dload 17
      // 0c7: dload 19
      // 0c9: dload 15
      // 0cb: dup2
      // 0cc: ldc2_w -6242329521045528170
      // 0cf: lload 6
      // 0d1: invokedynamic x (Ljava/lang/Object;DDDDJJ)Z bsm=org/rusherhack/client/impl/C_5AFF98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: ifeq 0e8
      // 0d9: aload 0
      // 0da: goto 155
      // 0dd: ldc2_w -6243025575266990436
      // 0e0: lload 6
      // 0e2: invokedynamic q (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_5AFF98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: athrow
      // 0e8: aload 2
      // 0e9: dup
      // 0ea: dload 17
      // 0ec: dload 19
      // 0ee: dload 15
      // 0f0: dup2
      // 0f1: ldc2_w -6249981982578059968
      // 0f4: lload 6
      // 0f6: invokedynamic a (JJ)Lorg/rusherhack/client/C_D4316F; bsm=org/rusherhack/client/impl/C_5AFF98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb: ldc2_w -6243644043318665645
      // 0fe: lload 6
      // 100: invokedynamic x (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_B4FC8B; bsm=org/rusherhack/client/impl/C_5AFF98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: ldc2_w -6243089390198683722
      // 108: lload 6
      // 10a: invokedynamic x (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/ui/theme/ITheme; bsm=org/rusherhack/client/impl/C_5AFF98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: ldc2_w -6242531350978873174
      // 112: lload 6
      // 114: invokedynamic x (Ljava/lang/Object;JJ)Ljava/awt/Color; bsm=org/rusherhack/client/impl/C_5AFF98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 119: ldc2_w -6242386334011770389
      // 11c: lload 6
      // 11e: invokedynamic x (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_5AFF98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 123: ldc 0.5
      // 125: ldc2_w -6243316312218678426
      // 128: lload 6
      // 12a: invokedynamic q (IFJJ)I bsm=org/rusherhack/client/impl/C_5AFF98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12f: ldc2_w -6242733326106641436
      // 132: lload 6
      // 134: invokedynamic x (Ljava/lang/Object;DDDDIJJ)V bsm=org/rusherhack/client/impl/C_5AFF98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 139: ldc2_w -6242597450037572625
      // 13c: lload 6
      // 13e: invokedynamic a (JJ)Lorg/rusherhack/client/api/render/graphic/IGraphic; bsm=org/rusherhack/client/impl/C_5AFF98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 143: dload 17
      // 145: dload 19
      // 147: dload 15
      // 149: dup2
      // 14a: ldc2_w -6250179025269406630
      // 14d: lload 6
      // 14f: invokedynamic x (Ljava/lang/Object;Ljava/lang/Object;DDDDJJ)V bsm=org/rusherhack/client/impl/C_5AFF98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 154: aload 0
      // 155: ldc2_w -6249877345473692952
      // 158: lload 6
      // 15a: invokedynamic x (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=org/rusherhack/client/impl/C_5AFF98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15f: aload 0
      // 160: dload 9
      // 162: dload 15
      // 164: dadd
      // 165: ldc2_w 5.0
      // 168: dadd
      // 169: d2f
      // 16a: dload 11
      // 16c: dload 13
      // 16e: aload 3
      // 16f: ldc2_w -6250384289306614677
      // 172: lload 6
      // 174: invokedynamic x (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_5AFF98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 179: ldc2_w 0.8
      // 17c: dmul
      // 17d: dsub
      // 17e: ldc2_w 2.0
      // 181: ddiv
      // 182: dadd
      // 183: d2f
      // 184: ldc2_w -6250072976672065548
      // 187: lload 6
      // 189: invokedynamic x (Ljava/lang/Object;FFJJ)Lorg/joml/Matrix3x2f; bsm=org/rusherhack/client/impl/C_5AFF98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18e: aload 0
      // 18f: ldc_w 0.8
      // 192: dup
      // 193: ldc2_w -6242870056806037805
      // 196: lload 6
      // 198: invokedynamic x (Ljava/lang/Object;FFJJ)Lorg/joml/Matrix3x2f; bsm=org/rusherhack/client/impl/C_5AFF98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19d: aload 0
      // 19e: aload 3
      // 19f: aload 1
      // 1a0: ldc2_w -6242440008120174219
      // 1a3: lload 6
      // 1a5: invokedynamic Î (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/feature/window/Window; bsm=org/rusherhack/client/impl/C_5AFF98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1aa: ldc2_w -6244177735030725588
      // 1ad: lload 6
      // 1af: invokedynamic x (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_5AFF98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b4: dconst_0
      // 1b5: dup2
      // 1b6: bipush -1
      // 1b7: bipush 1
      // 1b8: dup
      // 1b9: pop2
      // 1ba: ldc2_w -6244146396216159068
      // 1bd: lload 6
      // 1bf: invokedynamic x (Ljava/lang/Object;Ljava/lang/Object;DDIJJ)D bsm=org/rusherhack/client/impl/C_5AFF98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c4: pop2
      // 1c5: ldc2_w -6243361772162095166
      // 1c8: lload 6
      // 1ca: invokedynamic x (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=org/rusherhack/client/impl/C_5AFF98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cf: pop2
      // 1d0: pop2
      // 1d1: aload 8
      // 1d3: ifnonnull 20b
      // 1d6: ldc2_w -6244060693089634934
      // 1d9: lload 6
      // 1db: invokedynamic q (JJ)Z bsm=org/rusherhack/client/impl/C_5AFF98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e0: ifeq 200
      // 1e3: goto 1f1
      // 1e6: ldc2_w -6243025575266990436
      // 1e9: lload 6
      // 1eb: invokedynamic q (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_5AFF98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f0: athrow
      // 1f1: bipush 0
      // 1f2: goto 201
      // 1f5: ldc2_w -6243025575266990436
      // 1f8: lload 6
      // 1fa: invokedynamic q (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_5AFF98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ff: athrow
      // 200: bipush 1
      // 201: ldc2_w -6243782804519586345
      // 204: lload 6
      // 206: invokedynamic q (ZJJ)V bsm=org/rusherhack/client/impl/C_5AFF98.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20b: return
   }

   @Override
   public double getHeight() {
      long var1 = a ^ 87973219509185L;
      int var10000 = (int)c;
      boolean var10002 = true;
      long var3 = -4512957274028562253L;
      long var4 = -4513238189540468368L;
      int var10001 = C_426697.Э(this.Ə);
      boolean var10004 = true;
      return (double)(var10000 + var10001 * 2);
   }

   @Override
   public double getWidth() {
      long var1 = a ^ 86091011135019L;
      long var10001 = 8409591644279512409L;
      var10001 = 8409239490337761449L;
      return this.Ə.ա();
   }

   static {
      b();
      long var0 = a ^ 87333166076923L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = -5751082440884008886L;
      byte[] var6 = var2.doFinal(
         new byte[]{
            (byte)((int)(var4 >>> 56)),
            (byte)((int)(var4 >>> 48)),
            (byte)((int)(var4 >>> 40)),
            (byte)((int)(var4 >>> 32)),
            (byte)((int)(var4 >>> 24)),
            (byte)((int)(var4 >>> 16)),
            (byte)((int)(var4 >>> 8)),
            (byte)((int)var4)
         }
      );
      long var7 = ((long)var6[0] & 255L) << 56
         | ((long)var6[1] & 255L) << 48
         | ((long)var6[2] & 255L) << 40
         | ((long)var6[3] & 255L) << 32
         | ((long)var6[4] & 255L) << 24
         | ((long)var6[5] & 255L) << 16
         | ((long)var6[6] & 255L) << 8
         | (long)var6[7] & 255L;
      byte var10001 = -1;
      c = var7;
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (f[var4] != null) {
         return var4;
      } else {
         Object var5 = e[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 11;
               case 1 -> 9;
               case 2 -> 49;
               case 3 -> 29;
               case 4 -> 3;
               case 5 -> 38;
               case 6 -> 51;
               case 7 -> 8;
               case 8 -> 63;
               case 9 -> 36;
               case 10 -> 60;
               case 11 -> 1;
               case 12 -> 35;
               case 13 -> 13;
               case 14 -> 20;
               case 15 -> 10;
               case 16 -> 56;
               case 17 -> 28;
               case 18 -> 52;
               case 19 -> 0;
               case 20 -> 32;
               case 21 -> 59;
               case 22 -> 17;
               case 23 -> 53;
               case 24 -> 24;
               case 25 -> 54;
               case 26 -> 7;
               case 27 -> 18;
               case 28 -> 44;
               case 29 -> 34;
               case 30 -> 41;
               case 31 -> 21;
               case 32 -> 4;
               case 33 -> 23;
               case 34 -> 40;
               case 35 -> 2;
               case 36 -> 6;
               case 37 -> 16;
               case 38 -> 55;
               case 39 -> 58;
               case 40 -> 61;
               case 41 -> 47;
               case 42 -> 39;
               case 43 -> 48;
               case 44 -> 62;
               case 45 -> 57;
               case 46 -> 14;
               case 47 -> 37;
               case 48 -> 27;
               case 49 -> 31;
               case 50 -> 43;
               case 51 -> 46;
               case 52 -> 42;
               case 53 -> 19;
               case 54 -> 26;
               case 55 -> 15;
               case 56 -> 30;
               case 57 -> 5;
               case 58 -> 50;
               case 59 -> 22;
               case 60 -> 45;
               case 61 -> 25;
               case 62 -> 12;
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

            f[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      e[0] = ".^M>\u0018n2DOb\u0002z\"G\u0004s\u0006r$B^>\u0003v1@\u0004о";
      e[1] = "\u0012K\u0012^Q\u0005\u000eQ\u0010\u0002K\u0011\u001eR[\u0013O\u0019\u0018W\u0001^J\u001d\rU[¯";
      e[2] = double.class;
      f[2] = "java/lang/Double";
      e[3] = "F\r0R2&Z\u00172\u000e(2J\u0014y\u001f,:L\u0011#R)>Y\u0013yƍ";
      e[4] = "@0Ce\rO\\*A9\u0017[L)\n(\u0013SJ,Pe\u001eJFlB.\u001eNZ0Ae\bSA&K<QmF,@$\b";
      e[5] = void.class;
      f[5] = "java/lang/Void";
      e[6] = "#95\u001e3l?#7B)x/ |S-p)%&\u001eО";
      e[7] = boolean.class;
      f[7] = "java/lang/Boolean";
      e[8] = "\u000e\u0015Fw\u00057\u0012\u000fD+\u001f#\u0002\f\u000f:\u001b+\u0004\tUw\u00162\bIs,\u0004*\u0004\u0015i8\u0014) 7h";
      e[9] = "\u0013kS\u0003\"6\u0018dBL^/\u0017dD\u0000`?";
      e[10] = "{\u001cj\u0014\u0007`{\u001c}H\u000boaW}V\u000bzf&/\u000f[";
      e[11] = "F\ff\u000bO Z\u0016dWU4J\u0015/FQ<L\u0010u\u000bT8Y\u0012/э";
      e[12] = "O<";
      e[13] = int.class;
      f[13] = "java/lang/Integer";
      e[14] = "C68\u0017< _,:K&4O/qZ!'Ij*M'9_j\u001cV\":^\u0011+P\"&";
      e[15] = float.class;
      f[15] = "java/lang/Float";
      e[16] = "{4\u001du*\u001ay*T\u0016!\u0001f/\u0002h8Gr\u0015\u000e:#\u001e";
      e[17] = "\u0004g\u0003\bvH\u0018}\u0001Tl\\\b~JEhT\u000e{\u0010\bmP\u001byJÕ";
      e[18] = "\b\u0007i\u001a\bn\u0014\u001dkF\u0012z\u0004\u001e W\u0016r\u0002\u001bz\u001a\u001bk\u000e[|Q\u0014\u007f\u0002\u0007 R\u0015u\u0013[Gr\u0015u\u0013'kZ\u001e~\u0015\u0010|";
      e[19] = ",d^R>J0~\\\u000e$^ }\u0017\u001f V&xMR%R3z\u0017Ӝ";
      e[20] = "dW%\u0001+VxM']1BhNlL5JnK6\u00018Sb\u000b0J7GnWlf\u000bFeA']<Q9a";
      e[21] = "h(\u0001C\u0013mt2\u0003\u001f\tyd1H\u000e\u000ejbt\u0015\b\u0015ln4\u0001C2}s.\u000f\u0003\u0006";
      e[22] = "\u0002tlj\u0004O\t{}%yW\u001a|tl";
      e[23] = "ujMK3\u0011ipO\u0017)\u0005ys\u0004\u0006-\r\u007fv^K \u0014s6_\fo\u0010r}G\u0000o-NpO\b$";
      e[24] = "#=kG,;>(3em6&.";
      e[25] = "ZTzS\u00035FNx\u000f\u0019!VM3\u001e\u001d)PHiS\u00100\\\bo\u0018\u001f$PT3/\u0014.QCo>\u001e.ACe\t";
      e[26] = "c*b\u0016w\u0001\u007f0`Jm\u0015o3+[i\u001di6q\u0016l\u0019|4+͂";
      e[27] = "G>L:H\r[$NfR\u0019K'\u0005wV\u0011M\"_:[\bAbYqT\u001cM>\u0005sH\u0019X$Bw\u00141o>JdR\u0011K";
      e[28] = "M#/=DDO=f^O_P80 V\u0019D";
      e[29] = "dxGDHWxbE\u0018RCha\u000e\tVKndTD[Rb$U\u0003\u0014ggoM\u000fTVIkS\u000f";
      e[30] = "\u0017P\u00186\u0015o\u001c_\tyta\u0017T\r#";
      e[31] = "yp]Ec=zy\u0013\u0005\u001a?$a\u000e%}\u0006$gcCj6<}RGh;=\u001f_B~$;d\n\u001a!jC";
      e[32] = ">z\u0019#Qx?c\r~)pua\u0012.U|b{\u0006N\u0018~i9\f'O#?:}'F#w<\u001b\u007fE~r\u0000L*O#~i\u001bw\u0019 \u000f";
      e[33] = "sA\"vWhd\u0019$|o+~\u0006]p\u0013)x\u000e\u0018sPivF#d\bo|~";
      e[34] = "}\u0016*I\u0000\u0017*Fg\u0017qуDEp\u001e\u0016\u00175\u0012 SHfu\u0018|\u0017\u0000\u000f\"E*\u0014q";
      e[35] = "3I^lk5fE\no\u000fc5\u0004(wip\u0002\u0015\u0000|bv5\u0002f{vt9\u0004\u001clcn=x";
      e[36] = "\u0004\u000f/d1TB\u00131X'\\E3?9'QEsk%vZX\u0010##+Q9";
      e[37] = "\u0002sgIN8\\$rI0ս>tqF\r,[(!HYB";
      e[38] = "911*Gsl=e)#%?|S;E&?zd,#'?=c:Y0>phV";
      e[39] = "\u000f,\u001c,\u007frI0\u0002\u0010izN\u000f\u0000|zw2i\u001c.mvQ!\u001asf\u0017";
      e[40] = "\u001f1x?\u000eRAfm?pĹ#`hcLQDca-\f(";
      e[41] = "!\fojtiv\\\"4\u0005ō\u0018_5=bii\bep<\u0018)\u000294tq~_o7\u0005";
      e[42] = "\"\u001bsGDb&\u0019~F&2c+~TJ>~k\"\tDocS\u007f]\u00181\u0018";
      e[43] = "mW~ii\u0019`\u0011v\"\u0017Ɔ\u0003S&1+\u0019;\u000ermub?Us-o\u0019j\r,c\u0017";
      e[44] = "ib\u00054\u000e\u0004~w\u001f0r\u0012xr\u0002\u000e\u000e\u0004c}\u0012U\u001c\u0014|q\u001e<\u0013\u0012|v}l\u000f@iz\u001e$\t\u001db\u001bD(L\u0015cx\f.\u0011\u001e\u0002*\u00193K\u000fk}DeH~;fC>\u0013\u001ds`\u001e5r";
      e[45] = "Q1\u0002=\b~U3\u000f<j \u0006=\"#\u00117\u000f(\u001f\u0004\u0003*\u0006A\u0000(\u0014%\b(\u000f.\u0014\"k";
      e[46] = "i,0`mB/0.\\Ɠ'm:};eV:j0e";
      e[47] = "Vf:liL[ 2'\u0017Զ8bb4+L\u0000?6hu7";
      e[48] = "1Z\u001b_h\u00005X\u0016^\nJfV7Af]fLw\u001d;S7QO@o\u000fi*K\u001bnOsQ\u001eC1\u0001\u000b";
      e[49] = "YtV`\\c\u000e$\u001b>-Ϻ`'\f7Jc\u0011p\\z\u0014\u0012Qz\u0000>\\{\u0006'V=-";
      e[50] = "J\u000e^4\u0007\u0016\u001d^\u0013jvŚs]\u0013m\u001d\u0006\u0010\u0015\u00150\u0016g";
      e[51] = "!\u0013>#g\u0005vCs}\u0016ԝ\u0018@sz}\u0015{\bu'vt";
      e[52] = "7O\u0019oisqS\u0007SО\u00160C\b,r'4A\u0005-";
      e[53] = "\u000f>m\u0006tF\u001ff3\u0006\u0014\u0015\ry\u0004\u001du\u001f\t\u007f-,s\u001e\u0007\u007f\\\u0007*\u001d\u0003a<]l\u0019\u001c\u0005";
      e[54] = "\r!u}9>\t#x|[uZ7uo!N\\6\u007f\u0002br\t:xa*tT1\u0019;&1\\0zs lWQ \u007fedV2hy8o7hd<0nT ba;\u000f\n`{> 7W4'`[";
      e[55] = "\"\n`IgJxLdV\u0003E/H]eI*sPa\u0013rC$\r7\u0010\u0003";
      e[56] = "s\u0010/S\u0002\nd\u0011bXn\u001cd\u0014mc\u0003\u001bb\u0014tV\n\u001d\u001eDo\u0007\u0005\u0011}\fiZ\u000ep'\u0000,R\u000f\u0013o\u0006qYnIcCyX\r\u0001e\u001er9W\r \u0016sZ\u001f\u000b}\u001d\u0012\b\n\u0016'\f{_W@$}.\u0002\n\u000ef\u0006{ZU@\u001e";
      e[57] = "P=\f\u0010u\u0015I+\u0001\u000b\u000b\u000bW<\u001eaaL\n(KZv\u0014\f\"s";
      e[58] = "Y*^\u001agxE*\u0002C\u001dȶ8/JA-xX>GVt";
      e[59] = "kT|\u0006U\u000b?Tn\u0006<\u0012>\u000e{SA\r8n(EZ\f6\u0012q_XSUR-[B\u0011.\u0007u\u0004\fi";
      e[60] = "USswR~\u0013OmKB\u001bWKlp@q\u000f\u0010hq+$\fM5 A|WI4K";
      e[61] = "(\u0011 7->tA.cC4)\u0004\u0012k%7#\u00076V#6!\u0015Mexj%\u0018qu 4%x";
      e[62] = "],Bs\u0000bJtDy8\"\\z\u001cq80X*\u0000 ^h[w\u0005\u001cQ6\u000ekDz\t5Snx~\\e\tc\u0000%G>Z\u0013";
      e[63] = "y%`\u0005Gb&/=_9ow6\u0000a\u0000}$!0\u0002H{y*Q";
      e[64] = "U\u001egv\u0003.BFa|;iEH;b_|CL]pT,G\u001d;(WqB!4v\u0002m\u0003Glu_h?C9%\u0005eG\u0018\"~V\u0015";
      e[65] = "\u001aXNCnqER\u0013\u0019\u0010|\u0014K/')nG\\\u001eDah\u001aW\u007f";
      e[66] = "\u001d\tjX\u0013\u0004\nQlR+G\nM0rBC\rW 7A\u0000MYh\fVXKSP";
      e[67] = "|3}\t,\u0007\"dh\tRε@di\u00140\u0003::>\u00010";
      e[68] = "H\u000f!9. \u0015\u000f94\u0015>wO9|%&I\u0019ktdZ";
      e[69] = "\tw|5+\u000f\u001ebf1W\u001a\u000frJ31\t\"ce;7\tb7yj<\u0014\u0001\u007f\u007f77u";
      e[70] = "@nHgD=Wo\u0005l(+Wj\nBR.Uc\u0014fr*F\u007f\u001ckG#@\u0003\u0014\u007fNwQc\u0005rY.-:\b3C&Nr\u000enHG\u0014~KfI$\\x\u0016m(~P=\u001elK6V`\u0015\r\u0011:\u0013h\u0014nY<Ncu1\u0013#S{\u000edK|\u001d\u0003";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4]);
            e[var4] = var5;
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = f[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               e[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     e[var4] = var13;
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
               var12 = f(2133516948727187L, 0L);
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = f[var4];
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
               e[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f(2133516948727187L, 0L);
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
                     e[var4] = var19;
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
               var23 = f(2133516948727187L, 0L);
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
         if (var8 != 206 && var8 != 213 && var8 != 'a' && var8 != 235) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'x') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'q') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 206) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 213) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'a') {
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

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_5AFF98" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
