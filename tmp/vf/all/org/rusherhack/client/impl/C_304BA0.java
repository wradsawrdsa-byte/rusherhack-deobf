package org.rusherhack.client.impl;

import java.awt.Color;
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
import org.rusherhack.client.api.render.IRenderable2D;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.ui.ScaledElementBase;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.animation.Easing;
import org.rusherhack.core.interfaces.IClickable;
import org.rusherhack.core.interfaces.ITickable;
import org.rusherhack.core.interfaces.ITypeable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public abstract class C_304BA0 extends ScaledElementBase implements IRenderable2D, IClickable, ITypeable, ITickable {
   public static final Color Ы;
   private Enum_F9269C Д;
   public final Animation Ǉ;
   private boolean Պ;
   private boolean ә;
   private boolean К;
   private static final long a = C_D10D50.a(-1090625567964705805L, 6394576784468524011L, MethodHandles.lookup().lookupClass()).a(230528371187456L);
   private static final long j;
   private static final Object[] k = new Object[88];
   private static final String[] l = new String[88];

   public abstract void Ԙ(RenderContext var1, double var2, double var4, double var6, double var8);

   public boolean ѳ() {
      int var10002 = 2 ^ 3;
      return (boolean)(2 ^ 3);
   }

   public boolean ё() {
      long var1 = a ^ 6850880269434L;
      long var10001 = 4337502808617148635L;
      return this.Պ;
   }

   public void ԃ(boolean var1) {
      long var2 = a ^ 60198301369666L;
      long var10002 = 6130722311846967591L;
      this.К = var1;
   }

   public double Ϯ() {
      return 3.0;
   }

   public double ǖ() {
      long var1 = a ^ 15419998557350L;
      long var10001 = -8869219941675243346L;
      var10001 = -8867224790399521403L;
      return this.Ǉ.get();
   }

   @Override
   public boolean charTyped(char var1) {
      int var10000 = 3 >> 2;
      boolean var10002 = true;
      return (boolean)var10000;
   }

   public boolean ϩ() {
      int var10002 = 3 & 5;
      return (boolean)(3 & 5);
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
      // 000: getstatic org/rusherhack/client/impl/C_304BA0.a J
      // 003: ldc2_w 86109326833943
      // 006: lxor
      // 007: lstore 6
      // 009: ldc2_w -6250741109734489495
      // 00c: lload 6
      // 00e: invokedynamic Ø (JJ)[Ljava/lang/String; bsm=org/rusherhack/client/impl/C_304BA0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: astore 8
      // 015: aload 0
      // 016: astore 14
      // 018: aload 14
      // 01a: ldc2_w -6250269268237776523
      // 01d: lload 6
      // 01f: invokedynamic a (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_304BA0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 024: ifeq 1db
      // 027: ldc2_w -6249099133824388835
      // 02a: lload 6
      // 02c: invokedynamic Ö (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/C_304BA0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 031: ldc2_w -6242648448339703258
      // 034: lload 6
      // 036: invokedynamic a (Ljava/lang/Object;JJ)Lnet/minecraft/class_1041; bsm=org/rusherhack/client/impl/C_304BA0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03b: astore 9
      // 03d: aload 14
      // 03f: aload 9
      // 041: dup
      // 042: ldc2_w -6243676376336459657
      // 045: lload 6
      // 047: invokedynamic a (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_304BA0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04c: i2d
      // 04d: ldc2_w 2.0
      // 050: ddiv
      // 051: dstore 10
      // 053: ldc2_w -6249041258916350754
      // 056: lload 6
      // 058: invokedynamic a (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_304BA0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d: i2d
      // 05e: ldc2_w 2.0
      // 061: ddiv
      // 062: dstore 12
      // 064: ldc2_w -6243063657085113050
      // 067: lload 6
      // 069: invokedynamic a (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/Enum_F9269C; bsm=org/rusherhack/client/impl/C_304BA0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06e: dup
      // 06f: astore 0
      // 070: ldc2_w -6242425048811569252
      // 073: lload 6
      // 075: invokedynamic a (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_304BA0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07a: tableswitch 353 0 3 30 107 180 310
      // 098: aload 14
      // 09a: goto 0a8
      // 09d: ldc2_w -6250179815361909749
      // 0a0: lload 6
      // 0a2: invokedynamic Ø (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_304BA0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: athrow
      // 0a8: bipush 0
      // 0a9: ifne 1ad
      // 0ac: dload 12
      // 0ae: aload 14
      // 0b0: dup_x2
      // 0b1: dconst_0
      // 0b2: ldc2_w -6250577417904477938
      // 0b5: lload 6
      // 0b7: invokedynamic a (Ljava/lang/Object;DJJ)V bsm=org/rusherhack/client/impl/C_304BA0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc: aload 14
      // 0be: ldc2_w -6250000694184933136
      // 0c1: lload 6
      // 0c3: invokedynamic a (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_304BA0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: ldc2_w 2.0
      // 0cb: ddiv
      // 0cc: dsub
      // 0cd: ldc2_w -6242708377205469084
      // 0d0: lload 6
      // 0d2: invokedynamic a (Ljava/lang/Object;DJJ)V bsm=org/rusherhack/client/impl/C_304BA0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d7: goto 1dd
      // 0da: ldc2_w -6250179815361909749
      // 0dd: lload 6
      // 0df: invokedynamic Ø (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_304BA0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e4: athrow
      // 0e5: aload 14
      // 0e7: dload 12
      // 0e9: aload 14
      // 0eb: dup_x2
      // 0ec: aload 9
      // 0ee: ldc2_w -6243676376336459657
      // 0f1: lload 6
      // 0f3: invokedynamic a (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_304BA0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f8: i2d
      // 0f9: aload 14
      // 0fb: ldc2_w -6250688800262057997
      // 0fe: lload 6
      // 100: invokedynamic a (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_304BA0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: dsub
      // 106: ldc2_w -6250577417904477938
      // 109: lload 6
      // 10b: invokedynamic a (Ljava/lang/Object;DJJ)V bsm=org/rusherhack/client/impl/C_304BA0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 110: aload 14
      // 112: ldc2_w -6250000694184933136
      // 115: lload 6
      // 117: invokedynamic a (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_304BA0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11c: ldc2_w 2.0
      // 11f: ddiv
      // 120: dsub
      // 121: ldc2_w -6242708377205469084
      // 124: lload 6
      // 126: invokedynamic a (Ljava/lang/Object;DJJ)V bsm=org/rusherhack/client/impl/C_304BA0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12b: goto 1dd
      // 12e: aload 14
      // 130: aload 9
      // 132: dload 10
      // 134: aload 14
      // 136: dup_x2
      // 137: ldc2_w -6250688800262057997
      // 13a: lload 6
      // 13c: invokedynamic a (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_304BA0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 141: ldc2_w 2.0
      // 144: ddiv
      // 145: dsub
      // 146: ldc2_w -6250577417904477938
      // 149: lload 6
      // 14b: invokedynamic a (Ljava/lang/Object;DJJ)V bsm=org/rusherhack/client/impl/C_304BA0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 150: ldc2_w -6249041258916350754
      // 153: lload 6
      // 155: invokedynamic a (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_304BA0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15a: i2d
      // 15b: aload 14
      // 15d: dup_x2
      // 15e: ldc2_w -6250000694184933136
      // 161: lload 6
      // 163: invokedynamic a (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_304BA0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 168: dsub
      // 169: ldc2_w -6242708377205469084
      // 16c: lload 6
      // 16e: invokedynamic a (Ljava/lang/Object;DJJ)V bsm=org/rusherhack/client/impl/C_304BA0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 173: aload 8
      // 175: ifnonnull 1dd
      // 178: ldc2_w -6242001521818977220
      // 17b: lload 6
      // 17d: invokedynamic Ø (JJ)Z bsm=org/rusherhack/client/impl/C_304BA0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 182: ifeq 1a2
      // 185: goto 193
      // 188: ldc2_w -6250179815361909749
      // 18b: lload 6
      // 18d: invokedynamic Ø (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_304BA0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 192: athrow
      // 193: bipush 0
      // 194: goto 1a3
      // 197: ldc2_w -6250179815361909749
      // 19a: lload 6
      // 19c: invokedynamic Ø (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_304BA0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a1: athrow
      // 1a2: bipush 1
      // 1a3: ldc2_w -6244179745753609646
      // 1a6: lload 6
      // 1a8: invokedynamic Ø (ZJJ)V bsm=org/rusherhack/client/impl/C_304BA0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ad: goto 0a8
      // 1b0: aload 14
      // 1b2: dconst_0
      // 1b3: dload 10
      // 1b5: aload 14
      // 1b7: dup_x2
      // 1b8: ldc2_w -6250688800262057997
      // 1bb: lload 6
      // 1bd: invokedynamic a (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_304BA0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c2: ldc2_w 2.0
      // 1c5: ddiv
      // 1c6: dsub
      // 1c7: ldc2_w -6250577417904477938
      // 1ca: lload 6
      // 1cc: invokedynamic a (Ljava/lang/Object;DJJ)V bsm=org/rusherhack/client/impl/C_304BA0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d1: ldc2_w -6242708377205469084
      // 1d4: lload 6
      // 1d6: invokedynamic a (Ljava/lang/Object;DJJ)V bsm=org/rusherhack/client/impl/C_304BA0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1db: aload 14
      // 1dd: ldc2_w -6242153716061858906
      // 1e0: lload 6
      // 1e2: invokedynamic a (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_304BA0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e7: dstore 9
      // 1e9: aload 14
      // 1eb: dup
      // 1ec: dup_x1
      // 1ed: dup2
      // 1ee: dload 2
      // 1ef: dload 4
      // 1f1: ldc2_w -6245303957133695807
      // 1f4: lload 6
      // 1f6: invokedynamic a (Ljava/lang/Object;DDJJ)Z bsm=org/rusherhack/client/impl/C_304BA0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fb: ldc2_w -6242921773323717194
      // 1fe: lload 6
      // 200: invokedynamic n (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/C_304BA0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 205: ldc2_w -6243196707433278683
      // 208: lload 6
      // 20a: invokedynamic a (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_304BA0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20f: istore 12
      // 211: ldc2_w -6250385422097647041
      // 214: lload 6
      // 216: invokedynamic a (Ljava/lang/Object;JJ)Ljava/awt/Color; bsm=org/rusherhack/client/impl/C_304BA0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21b: ldc2_w -6250843190278809664
      // 21e: lload 6
      // 220: invokedynamic a (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_304BA0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 225: fconst_1
      // 226: ldc2_w -6249908713961321437
      // 229: lload 6
      // 22b: invokedynamic Ø (IFJJ)I bsm=org/rusherhack/client/impl/C_304BA0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 230: istore 13
      // 232: ldc2_w -6245111619155229927
      // 235: lload 6
      // 237: invokedynamic a (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/IRenderer2D; bsm=org/rusherhack/client/impl/C_304BA0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23c: astore 0
      // 23d: aload 1
      // 23e: ldc2_w -6242317203248929135
      // 241: lload 6
      // 243: invokedynamic a (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=org/rusherhack/client/impl/C_304BA0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 248: astore 11
      // 24a: aload 0
      // 24b: ldc2_w -6242594409299827006
      // 24e: lload 6
      // 250: invokedynamic a (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_304BA0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 255: dup
      // 256: istore 15
      // 258: aload 8
      // 25a: ifnull 32f
      // 25d: ifne 29e
      // 260: goto 26e
      // 263: ldc2_w -6250179815361909749
      // 266: lload 6
      // 268: invokedynamic Ø (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_304BA0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26d: athrow
      // 26e: aload 0
      // 26f: aload 1
      // 270: ldc2_w -6243532538055377666
      // 273: lload 6
      // 275: invokedynamic a (Ljava/lang/Object;JJ)Lnet/minecraft/class_332; bsm=org/rusherhack/client/impl/C_304BA0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27a: aload 14
      // 27c: ldc2_w -6243716043635378925
      // 27f: lload 6
      // 281: invokedynamic a (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/font/IFontRenderer; bsm=org/rusherhack/client/impl/C_304BA0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 286: ldc2_w -6243597734747908479
      // 289: lload 6
      // 28b: invokedynamic a (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_304BA0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 290: goto 29e
      // 293: ldc2_w -6250179815361909749
      // 296: lload 6
      // 298: invokedynamic Ø (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_304BA0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29d: athrow
      // 29e: aload 11
      // 2a0: ldc2_w -6242902021415411630
      // 2a3: lload 6
      // 2a5: invokedynamic a (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=org/rusherhack/client/impl/C_304BA0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2aa: aload 11
      // 2ac: aload 14
      // 2ae: ldc2_w -6244088249207316357
      // 2b1: lload 6
      // 2b3: invokedynamic a (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_304BA0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b8: d2f
      // 2b9: aload 14
      // 2bb: ldc2_w -6248839760601009816
      // 2be: lload 6
      // 2c0: invokedynamic a (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_304BA0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c5: d2f
      // 2c6: ldc2_w -6242988596930304953
      // 2c9: lload 6
      // 2cb: invokedynamic a (Ljava/lang/Object;FFJJ)Lorg/joml/Matrix3x2f; bsm=org/rusherhack/client/impl/C_304BA0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d0: aload 11
      // 2d2: dload 9
      // 2d4: d2f
      // 2d5: dload 9
      // 2d7: d2f
      // 2d8: ldc2_w -6242373652659463681
      // 2db: lload 6
      // 2dd: invokedynamic a (Ljava/lang/Object;FFJJ)Lorg/joml/Matrix3x2f; bsm=org/rusherhack/client/impl/C_304BA0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e2: aload 11
      // 2e4: aload 14
      // 2e6: aload 1
      // 2e7: aload 14
      // 2e9: dconst_0
      // 2ea: dup2_x1
      // 2eb: dconst_0
      // 2ec: aload 14
      // 2ee: ldc2_w -6250074839036165205
      // 2f1: lload 6
      // 2f3: invokedynamic a (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_304BA0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f8: aload 14
      // 2fa: ldc2_w -6250522096585132361
      // 2fd: lload 6
      // 2ff: invokedynamic a (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_304BA0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 304: iload 12
      // 306: iload 13
      // 308: aload 0
      // 309: ldc2_w -6243868080920288796
      // 30c: lload 6
      // 30e: invokedynamic a (Ljava/lang/Object;DDDDIILjava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_304BA0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 313: dconst_0
      // 314: dload 2
      // 315: dload 4
      // 317: ldc2_w -6243956985672792369
      // 31a: lload 6
      // 31c: invokedynamic a (Ljava/lang/Object;Ljava/lang/Object;DDDDJJ)V bsm=org/rusherhack/client/impl/C_304BA0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 321: ldc2_w -6250350821438441332
      // 324: lload 6
      // 326: invokedynamic a (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=org/rusherhack/client/impl/C_304BA0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32b: pop2
      // 32c: pop2
      // 32d: iload 15
      // 32f: ifne 34b
      // 332: aload 0
      // 333: ldc2_w -6242250277907482384
      // 336: lload 6
      // 338: invokedynamic a (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_304BA0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33d: goto 34b
      // 340: ldc2_w -6250179815361909749
      // 343: lload 6
      // 345: invokedynamic Ø (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_304BA0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34a: athrow
      // 34b: return
   }

   @Override
   public void tick() {
   }

   public abstract Color þ();

   @Override
   public boolean mouseClicked(double param1, double param3, int param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_304BA0.a J
      // 03: ldc2_w 131066652526885
      // 06: lxor
      // 07: lstore 6
      // 09: ldc2_w -2777927738251922853
      // 0c: lload 6
      // 0e: pop2
      // 0f: pop2
      // 10: invokestatic org/rusherhack/client/impl/C_78E698.Ţ ()[Ljava/lang/String;
      // 13: astore 8
      // 15: aload 0
      // 16: iload 5
      // 18: istore 0
      // 19: astore 5
      // 1b: aload 5
      // 1d: ldc2_w -2781376565759689721
      // 20: lload 6
      // 22: pop2
      // 23: pop2
      // 24: invokevirtual org/rusherhack/client/impl/C_304BA0.ё ()Z
      // 27: aload 8
      // 29: ifnull 9e
      // 2c: ifeq 76
      // 2f: goto 40
      // 32: ldc2_w -2778474722070160327
      // 35: lload 6
      // 37: pop2
      // 38: pop2
      // 39: checkcast net/minecraft/class_151
      // 3c: invokestatic org/rusherhack/client/impl/C_304BA0.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3f: athrow
      // 40: bipush 4
      // 41: bipush 5
      // 42: ixor
      // 43: dup
      // 44: aload 5
      // 46: dup_x1
      // 47: bipush 5
      // 48: bipush 2
      // 49: ishr
      // 4a: dup
      // 4b: dup
      // 4c: pop2
      // 4d: ldc2_w -2779842615132427445
      // 50: lload 6
      // 52: pop2
      // 53: pop2
      // 54: invokevirtual org/rusherhack/client/impl/C_304BA0.ӣ (Z)V
      // 57: bipush 1
      // 58: dup
      // 59: pop2
      // 5a: ldc2_w -2780337307374200257
      // 5d: lload 6
      // 5f: pop2
      // 60: pop2
      // 61: invokevirtual org/rusherhack/client/impl/C_304BA0.ԃ (Z)V
      // 64: bipush 1
      // 65: dup
      // 66: pop2
      // 67: ireturn
      // 68: ldc2_w -2778474722070160327
      // 6b: lload 6
      // 6d: pop2
      // 6e: pop2
      // 6f: checkcast net/minecraft/class_151
      // 72: invokestatic org/rusherhack/client/impl/C_304BA0.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 75: athrow
      // 76: aload 5
      // 78: aload 5
      // 7a: bipush 5
      // 7b: bipush 3
      // 7c: ishr
      // 7d: dup_x1
      // 7e: bipush 1
      // 7f: dup
      // 80: pop2
      // 81: ldc2_w -2779842615132427445
      // 84: lload 6
      // 86: pop2
      // 87: pop2
      // 88: invokevirtual org/rusherhack/client/impl/C_304BA0.ӣ (Z)V
      // 8b: bipush 1
      // 8c: dup
      // 8d: pop2
      // 8e: ldc2_w -2780337307374200257
      // 91: lload 6
      // 93: pop2
      // 94: pop2
      // 95: invokevirtual org/rusherhack/client/impl/C_304BA0.ԃ (Z)V
      // 98: bipush 2
      // 99: bipush 5
      // 9a: iand
      // 9b: bipush 1
      // 9c: dup
      // 9d: pop2
      // 9e: ireturn
   }

   public boolean ұ() {
      long var1 = a ^ 89505089203021L;
      long var10001 = -352029956220957897L;
      return this.ә;
   }

   @Override
   public boolean keyTyped(int var1, int var2, int var3) {
      int var10000 = 2 & 5;
      boolean var10002 = true;
      return (boolean)var10000;
   }

   public boolean í() {
      int var10000 = 2 & 5;
      boolean var10002 = true;
      return (boolean)var10000;
   }

   public void ӣ(boolean param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_304BA0.a J
      // 03: ldc2_w 133978528828218
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -7246890352616902588
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_78E698.Ţ ()[Ljava/lang/String;
      // 11: astore 4
      // 13: aload 0
      // 14: iload 1
      // 15: istore 0
      // 16: astore 1
      // 17: aload 1
      // 18: aload 4
      // 1a: ifnull 54
      // 1d: ldc2_w -7247841959418188992
      // 20: lload 2
      // 21: pop2
      // 22: pop2
      // 23: getfield org/rusherhack/client/impl/C_304BA0.ә Z
      // 26: iload 0
      // 27: if_icmpne 48
      // 2a: goto 3a
      // 2d: ldc2_w -7246343374167253466
      // 30: lload 2
      // 31: pop2
      // 32: pop2
      // 33: checkcast net/minecraft/class_151
      // 36: invokestatic org/rusherhack/client/impl/C_304BA0.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 39: athrow
      // 3a: return
      // 3b: ldc2_w -7246343374167253466
      // 3e: lload 2
      // 3f: pop2
      // 40: pop2
      // 41: checkcast net/minecraft/class_151
      // 44: invokestatic org/rusherhack/client/impl/C_304BA0.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 47: athrow
      // 48: aload 1
      // 49: dup
      // 4a: iload 0
      // 4b: ldc2_w -7247841959418188992
      // 4e: lload 2
      // 4f: pop2
      // 50: pop2
      // 51: putfield org/rusherhack/client/impl/C_304BA0.ә Z
      // 54: ldc2_w -7244527461349329102
      // 57: lload 2
      // 58: pop2
      // 59: pop2
      // 5a: getfield org/rusherhack/client/impl/C_304BA0.Ǉ Lorg/rusherhack/core/animation/Animation;
      // 5d: iload 0
      // 5e: aload 4
      // 60: ifnull 8d
      // 63: ifne 8c
      // 66: goto 76
      // 69: ldc2_w -7246343374167253466
      // 6c: lload 2
      // 6d: pop2
      // 6e: pop2
      // 6f: checkcast net/minecraft/class_151
      // 72: invokestatic org/rusherhack/client/impl/C_304BA0.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 75: athrow
      // 76: bipush 5
      // 77: bipush 2
      // 78: ishr
      // 79: dup
      // 7a: dup
      // 7b: pop2
      // 7c: goto 90
      // 7f: ldc2_w -7246343374167253466
      // 82: lload 2
      // 83: pop2
      // 84: pop2
      // 85: checkcast net/minecraft/class_151
      // 88: invokestatic org/rusherhack/client/impl/C_304BA0.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 8b: athrow
      // 8c: bipush 0
      // 8d: bipush 1
      // 8e: dup
      // 8f: pop2
      // 90: ldc2_w -7245024821724253467
      // 93: lload 2
      // 94: pop2
      // 95: pop2
      // 96: invokevirtual org/rusherhack/core/animation/Animation.setDirection (Z)Lorg/rusherhack/core/animation/Animation;
      // 99: ldc2_w -7245545036984045181
      // 9c: lload 2
      // 9d: pop2
      // 9e: pop2
      // 9f: invokevirtual org/rusherhack/core/animation/Animation.play ()Lorg/rusherhack/core/animation/Animation;
      // a2: pop
      // a3: return
   }

   public C_304BA0() {
      long var1 = a ^ 96011885585412L;
      long var10000 = 8382308410319413114L;
      String[] var3 = C_78E698.Ţ();
      int var10002 = 3 ^ 3;
      int var10004 = 3 & 4;
      int var10006 = 3 & 4;
      super();
      long var10008 = 8379184195852743231L;
      long var10009 = 8382572595391570125L;
      this.Д = Enum_F9269C.TOP;
      boolean var8 = true;
      long var10007 = 8382413504774063230L;
      this.ә = (boolean)var10006;
      boolean var7 = true;
      long var10005 = 8381118347411925157L;
      this.Պ = (boolean)var10004;
      boolean var6 = true;
      long var10003 = 8381993747918362721L;
      this.К = (boolean)var10002;
      var10003 = 8382347964884143681L;
      this.Ǉ = new Animation(Easing.LINEAR, j);
      var10000 = 8380334336549577007L;
      if (Setting.ԉ()) {
         b<"Ø">(new String[2], 8382734940370708762L, var1);
      }
   }

   static {
      a();
      long var0 = a ^ 65531529131526L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = 2015179293443149872L;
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
      j = var7;
      Ы = new Color(0.0F, 0.0F, 0.0F, 0.5F);
   }

   public Enum_F9269C Փ() {
      long var1 = a ^ 47726891150959L;
      long var10001 = 9097162834093812390L;
      return this.Д;
   }

   @Override
   public double getX() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_304BA0.a J
      // 03: ldc2_w 109688755245719
      // 06: lxor
      // 07: lstore 1
      // 08: aload 0
      // 09: dup
      // 0a: invokespecial org/rusherhack/client/api/ui/ScaledElementBase.getX ()D
      // 0d: dstore 3
      // 0e: ldc2_w 199121136279627819
      // 11: lload 1
      // 12: pop2
      // 13: pop2
      // 14: invokevirtual org/rusherhack/client/api/ui/ElementBase.getWidth ()D
      // 17: aload 0
      // 18: dup_x2
      // 19: ldc2_w 205701568199505753
      // 1c: lload 1
      // 1d: pop2
      // 1e: pop2
      // 1f: invokevirtual org/rusherhack/client/impl/C_304BA0.Ϯ ()D
      // 22: dsub
      // 23: dstore 5
      // 25: ldc2_w 206043240759477926
      // 28: lload 1
      // 29: pop2
      // 2a: pop2
      // 2b: invokevirtual org/rusherhack/client/impl/C_304BA0.Փ ()Lorg/rusherhack/client/impl/Enum_F9269C;
      // 2e: ldc2_w 206707017388741660
      // 31: lload 1
      // 32: pop2
      // 33: pop2
      // 34: invokevirtual java/lang/Enum.ordinal ()I
      // 37: lookupswitch 96 2 0 25 1 77
      // 50: dload 3
      // 51: goto 61
      // 54: ldc2_w 198944537229772683
      // 57: lload 1
      // 58: pop2
      // 59: pop2
      // 5a: checkcast net/minecraft/class_151
      // 5d: invokestatic org/rusherhack/client/impl/C_304BA0.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 60: athrow
      // 61: bipush 0
      // 62: ifne 61
      // 65: dload 5
      // 67: dsub
      // 68: dload 5
      // 6a: aload 0
      // 6b: ldc2_w 205192036972027876
      // 6e: lload 1
      // 6f: pop2
      // 70: pop2
      // 71: invokevirtual org/rusherhack/client/impl/C_304BA0.ǖ ()D
      // 74: dmul
      // 75: dadd
      // 76: dreturn
      // 77: ldc2_w 198944537229772683
      // 7a: lload 1
      // 7b: pop2
      // 7c: pop2
      // 7d: checkcast net/minecraft/class_151
      // 80: invokestatic org/rusherhack/client/impl/C_304BA0.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 83: athrow
      // 84: dload 3
      // 85: dload 5
      // 87: dadd
      // 88: dload 5
      // 8a: aload 0
      // 8b: ldc2_w 205192036972027876
      // 8e: lload 1
      // 8f: pop2
      // 90: pop2
      // 91: invokevirtual org/rusherhack/client/impl/C_304BA0.ǖ ()D
      // 94: dmul
      // 95: dsub
      // 96: dreturn
      // 97: dload 3
      // 98: dreturn
   }

   @Override
   public boolean isHovered(double param1, double param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_304BA0.a J
      // 003: ldc2_w 102100017450976
      // 006: lxor
      // 007: lstore 5
      // 009: ldc2_w 6897256889307608222
      // 00c: lload 5
      // 00e: pop2
      // 00f: pop2
      // 010: invokestatic org/rusherhack/client/impl/C_78E698.Ţ ()[Ljava/lang/String;
      // 013: astore 7
      // 015: dload 1
      // 016: aload 0
      // 017: ldc2_w 6894897079850456716
      // 01a: lload 5
      // 01c: pop2
      // 01d: pop2
      // 01e: invokevirtual org/rusherhack/client/impl/C_304BA0.getX ()D
      // 021: dcmpl
      // 022: aload 7
      // 024: ifnull 111
      // 027: iflt 10d
      // 02a: goto 03b
      // 02d: ldc2_w 6896686815208184572
      // 030: lload 5
      // 032: pop2
      // 033: pop2
      // 034: checkcast net/minecraft/class_151
      // 037: invokestatic org/rusherhack/client/impl/C_304BA0.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 03a: athrow
      // 03b: dload 1
      // 03c: aload 0
      // 03d: ldc2_w 6894897079850456716
      // 040: lload 5
      // 042: pop2
      // 043: pop2
      // 044: invokevirtual org/rusherhack/client/impl/C_304BA0.getX ()D
      // 047: aload 0
      // 048: ldc2_w 6896705564731898116
      // 04b: lload 5
      // 04d: pop2
      // 04e: pop2
      // 04f: invokevirtual org/rusherhack/client/api/ui/ScaledElementBase.getScaledWidth ()D
      // 052: dadd
      // 053: dcmpg
      // 054: aload 7
      // 056: ifnull 111
      // 059: goto 06a
      // 05c: ldc2_w 6896686815208184572
      // 05f: lload 5
      // 061: pop2
      // 062: pop2
      // 063: checkcast net/minecraft/class_151
      // 066: invokestatic org/rusherhack/client/impl/C_304BA0.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 069: athrow
      // 06a: ifgt 10d
      // 06d: goto 07e
      // 070: ldc2_w 6896686815208184572
      // 073: lload 5
      // 075: pop2
      // 076: pop2
      // 077: checkcast net/minecraft/class_151
      // 07a: invokestatic org/rusherhack/client/impl/C_304BA0.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 07d: athrow
      // 07e: dload 3
      // 07f: aload 0
      // 080: ldc2_w 6895217551188019103
      // 083: lload 5
      // 085: pop2
      // 086: pop2
      // 087: invokevirtual org/rusherhack/client/impl/C_304BA0.getY ()D
      // 08a: dcmpl
      // 08b: aload 7
      // 08d: ifnull 111
      // 090: goto 0a1
      // 093: ldc2_w 6896686815208184572
      // 096: lload 5
      // 098: pop2
      // 099: pop2
      // 09a: checkcast net/minecraft/class_151
      // 09d: invokestatic org/rusherhack/client/impl/C_304BA0.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0a0: athrow
      // 0a1: iflt 10d
      // 0a4: goto 0b5
      // 0a7: ldc2_w 6896686815208184572
      // 0aa: lload 5
      // 0ac: pop2
      // 0ad: pop2
      // 0ae: checkcast net/minecraft/class_151
      // 0b1: invokestatic org/rusherhack/client/impl/C_304BA0.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b4: athrow
      // 0b5: dload 3
      // 0b6: aload 0
      // 0b7: ldc2_w 6895217551188019103
      // 0ba: lload 5
      // 0bc: pop2
      // 0bd: pop2
      // 0be: invokevirtual org/rusherhack/client/impl/C_304BA0.getY ()D
      // 0c1: aload 0
      // 0c2: ldc2_w 6896308416344129031
      // 0c5: lload 5
      // 0c7: pop2
      // 0c8: pop2
      // 0c9: invokevirtual org/rusherhack/client/api/ui/ScaledElementBase.getScaledHeight ()D
      // 0cc: dadd
      // 0cd: dcmpg
      // 0ce: aload 7
      // 0d0: ifnull 111
      // 0d3: goto 0e4
      // 0d6: ldc2_w 6896686815208184572
      // 0d9: lload 5
      // 0db: pop2
      // 0dc: pop2
      // 0dd: checkcast net/minecraft/class_151
      // 0e0: invokestatic org/rusherhack/client/impl/C_304BA0.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e3: athrow
      // 0e4: ifgt 10d
      // 0e7: goto 0f8
      // 0ea: ldc2_w 6896686815208184572
      // 0ed: lload 5
      // 0ef: pop2
      // 0f0: pop2
      // 0f1: checkcast net/minecraft/class_151
      // 0f4: invokestatic org/rusherhack/client/impl/C_304BA0.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0f7: athrow
      // 0f8: bipush 3
      // 0f9: bipush 5
      // 0fa: iand
      // 0fb: dup
      // 0fc: dup
      // 0fd: pop2
      // 0fe: ireturn
      // 0ff: ldc2_w 6896686815208184572
      // 102: lload 5
      // 104: pop2
      // 105: pop2
      // 106: checkcast net/minecraft/class_151
      // 109: invokestatic org/rusherhack/client/impl/C_304BA0.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 10c: athrow
      // 10d: bipush 0
      // 10e: bipush 1
      // 10f: dup
      // 110: pop2
      // 111: ireturn
   }

   public int θ() {
      long var1 = a ^ 64956802574917L;
      long var10000 = 8795934759983045408L;
      long var10001 = 8796372846511244434L;
      return Ы.getRGB();
   }

   public void Ƀ(double param1, double param3, double param5, double param7, int param9, int param10, IRenderer2D param11) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_304BA0.a J
      // 003: ldc2_w 8605911859422
      // 006: lxor
      // 007: lstore 12
      // 009: ldc2_w 1191661247416761248
      // 00c: lload 12
      // 00e: pop2
      // 00f: pop2
      // 010: invokestatic org/rusherhack/client/impl/C_78E698.Ţ ()[Ljava/lang/String;
      // 013: astore 14
      // 015: aload 0
      // 016: aload 11
      // 018: astore 0
      // 019: astore 11
      // 01b: aload 14
      // 01d: ifnull 120
      // 020: aload 11
      // 022: ldc2_w 1193285687707157345
      // 025: lload 12
      // 027: pop2
      // 028: pop2
      // 029: invokevirtual org/rusherhack/client/impl/C_304BA0.ϩ ()Z
      // 02c: ifeq 108
      // 02f: goto 040
      // 032: ldc2_w 1192239018089043394
      // 035: lload 12
      // 037: pop2
      // 038: pop2
      // 039: checkcast net/minecraft/class_151
      // 03c: invokestatic org/rusherhack/client/impl/C_304BA0.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 03f: athrow
      // 040: aload 11
      // 042: dup
      // 043: ldc2_w 1194483515935073552
      // 046: lload 12
      // 048: pop2
      // 049: pop2
      // 04a: invokevirtual org/rusherhack/client/impl/C_304BA0.Ϯ ()D
      // 04d: dstore 15
      // 04f: ldc2_w 1194974719154967791
      // 052: lload 12
      // 054: pop2
      // 055: pop2
      // 056: invokevirtual org/rusherhack/client/impl/C_304BA0.Փ ()Lorg/rusherhack/client/impl/Enum_F9269C;
      // 059: ldc2_w 1195489091757688405
      // 05c: lload 12
      // 05e: pop2
      // 05f: pop2
      // 060: invokevirtual java/lang/Enum.ordinal ()I
      // 063: tableswitch 103 0 3 29 66 77 91
      // 080: dload 1
      // 081: goto 092
      // 084: ldc2_w 1192239018089043394
      // 087: lload 12
      // 089: pop2
      // 08a: pop2
      // 08b: checkcast net/minecraft/class_151
      // 08e: invokestatic org/rusherhack/client/impl/C_304BA0.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 091: athrow
      // 092: bipush 0
      // 093: ifne 0bb
      // 096: dload 15
      // 098: dsub
      // 099: dstore 1
      // 09a: dload 5
      // 09c: dload 15
      // 09e: dadd
      // 09f: dstore 5
      // 0a1: aload 0
      // 0a2: goto 0cb
      // 0a5: dload 5
      // 0a7: dload 15
      // 0a9: dadd
      // 0aa: dstore 5
      // 0ac: aload 0
      // 0ad: goto 0cb
      // 0b0: dload 7
      // 0b2: dload 15
      // 0b4: dadd
      // 0b5: dstore 7
      // 0b7: aload 0
      // 0b8: goto 0cb
      // 0bb: goto 092
      // 0be: dload 3
      // 0bf: dload 15
      // 0c1: dsub
      // 0c2: dstore 3
      // 0c3: dload 7
      // 0c5: dload 15
      // 0c7: dadd
      // 0c8: dstore 7
      // 0ca: aload 0
      // 0cb: dload 1
      // 0cc: dload 3
      // 0cd: dload 5
      // 0cf: dload 7
      // 0d1: dload 15
      // 0d3: aload 11
      // 0d5: ldc2_w 1194150313063796745
      // 0d8: lload 12
      // 0da: pop2
      // 0db: pop2
      // 0dc: invokevirtual org/rusherhack/client/impl/C_304BA0.í ()Z
      // 0df: ifeq 0f6
      // 0e2: fconst_1
      // 0e3: iload 9
      // 0e5: goto 0f9
      // 0e8: ldc2_w 1192239018089043394
      // 0eb: lload 12
      // 0ed: pop2
      // 0ee: pop2
      // 0ef: checkcast net/minecraft/class_151
      // 0f2: invokestatic org/rusherhack/client/impl/C_304BA0.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0f5: athrow
      // 0f6: fconst_0
      // 0f7: iload 9
      // 0f9: iload 10
      // 0fb: ldc2_w 1191496634720151068
      // 0fe: lload 12
      // 100: pop2
      // 101: pop2
      // 102: invokeinterface org/rusherhack/client/api/render/IRenderer2D.drawRoundedRectangle (DDDDDFII)V 14
      // 107: return
      // 108: aload 0
      // 109: dload 1
      // 10a: dload 3
      // 10b: dload 5
      // 10d: dload 7
      // 10f: fconst_1
      // 110: iload 9
      // 112: iload 10
      // 114: ldc2_w 1194684065341419368
      // 117: lload 12
      // 119: pop2
      // 11a: pop2
      // 11b: invokeinterface org/rusherhack/client/api/render/IRenderer2D.drawRectangle (DDDDFII)V 12
      // 120: return
   }

   public void ϛ(Enum_F9269C var1) {
      long var2 = a ^ 13878146974272L;
      long var10002 = -7921626612134721911L;
      this.Д = var1;
   }

   public boolean ϓ() {
      long var1 = a ^ 120837563547281L;
      long var10001 = 3370918290839913204L;
      return this.К;
   }

   @Override
   public double getY() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_304BA0.a J
      // 03: ldc2_w 121413094915799
      // 06: lxor
      // 07: lstore 1
      // 08: aload 0
      // 09: dup
      // 0a: invokespecial org/rusherhack/client/api/ui/ScaledElementBase.getY ()D
      // 0d: dstore 3
      // 0e: ldc2_w 7962803367227617655
      // 11: lload 1
      // 12: pop2
      // 13: pop2
      // 14: invokevirtual org/rusherhack/client/api/ui/ElementBase.getHeight ()D
      // 17: aload 0
      // 18: dup_x2
      // 19: ldc2_w 7969895601786313497
      // 1c: lload 1
      // 1d: pop2
      // 1e: pop2
      // 1f: invokevirtual org/rusherhack/client/impl/C_304BA0.Ϯ ()D
      // 22: dsub
      // 23: dstore 5
      // 25: ldc2_w 7970261460951018214
      // 28: lload 1
      // 29: pop2
      // 2a: pop2
      // 2b: invokevirtual org/rusherhack/client/impl/C_304BA0.Փ ()Lorg/rusherhack/client/impl/Enum_F9269C;
      // 2e: ldc2_w 7970899932337354844
      // 31: lload 1
      // 32: pop2
      // 33: pop2
      // 34: invokevirtual java/lang/Enum.ordinal ()I
      // 37: lookupswitch 96 2 2 25 3 77
      // 50: dload 3
      // 51: goto 61
      // 54: ldc2_w 7963145545809898443
      // 57: lload 1
      // 58: pop2
      // 59: pop2
      // 5a: checkcast net/minecraft/class_151
      // 5d: invokestatic org/rusherhack/client/impl/C_304BA0.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 60: athrow
      // 61: bipush 0
      // 62: ifne 61
      // 65: dload 5
      // 67: dadd
      // 68: dload 5
      // 6a: aload 0
      // 6b: ldc2_w 7969384232442835876
      // 6e: lload 1
      // 6f: pop2
      // 70: pop2
      // 71: invokevirtual org/rusherhack/client/impl/C_304BA0.ǖ ()D
      // 74: dmul
      // 75: dsub
      // 76: dreturn
      // 77: ldc2_w 7963145545809898443
      // 7a: lload 1
      // 7b: pop2
      // 7c: pop2
      // 7d: checkcast net/minecraft/class_151
      // 80: invokestatic org/rusherhack/client/impl/C_304BA0.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 83: athrow
      // 84: dload 3
      // 85: dload 5
      // 87: dsub
      // 88: dload 5
      // 8a: aload 0
      // 8b: ldc2_w 7969384232442835876
      // 8e: lload 1
      // 8f: pop2
      // 90: pop2
      // 91: invokevirtual org/rusherhack/client/impl/C_304BA0.ǖ ()D
      // 94: dmul
      // 95: dadd
      // 96: dreturn
      // 97: dload 3
      // 98: dreturn
   }

   private static class_151 b(class_151 var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (l[var4] != null) {
         return var4;
      } else {
         Object var5 = k[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 29;
               case 1 -> 57;
               case 2 -> 52;
               case 3 -> 17;
               case 4 -> 62;
               case 5 -> 34;
               case 6 -> 25;
               case 7 -> 9;
               case 8 -> 30;
               case 9 -> 16;
               case 10 -> 44;
               case 11 -> 53;
               case 12 -> 63;
               case 13 -> 18;
               case 14 -> 8;
               case 15 -> 26;
               case 16 -> 43;
               case 17 -> 59;
               case 18 -> 45;
               case 19 -> 7;
               case 20 -> 11;
               case 21 -> 54;
               case 22 -> 55;
               case 23 -> 32;
               case 24 -> 20;
               case 25 -> 38;
               case 26 -> 22;
               case 27 -> 24;
               case 28 -> 37;
               case 29 -> 56;
               case 30 -> 1;
               case 31 -> 40;
               case 32 -> 60;
               case 33 -> 12;
               case 34 -> 51;
               case 35 -> 21;
               case 36 -> 3;
               case 37 -> 15;
               case 38 -> 2;
               case 39 -> 13;
               case 40 -> 46;
               case 41 -> 36;
               case 42 -> 61;
               case 43 -> 39;
               case 44 -> 0;
               case 45 -> 6;
               case 46 -> 41;
               case 47 -> 35;
               case 48 -> 33;
               case 49 -> 49;
               case 50 -> 23;
               case 51 -> 28;
               case 52 -> 27;
               case 53 -> 48;
               case 54 -> 5;
               case 55 -> 31;
               case 56 -> 19;
               case 57 -> 42;
               case 58 -> 58;
               case 59 -> 50;
               case 60 -> 4;
               case 61 -> 47;
               case 62 -> 10;
               default -> 14;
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

            l[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      k[0] = "g\u0010kJ^D{\ni\u0016DPk\t\"\u0007@Xm\fxJE\\x\u000e\"Җ";
      k[1] = double.class;
      l[1] = "java/lang/Double";
      k[2] = "@\u000b^l?-\\\u0011\\0%9L\u0012\u0017!!1J\u0017Ml$5_\u0015\u0017ɣ";
      k[3] = int.class;
      l[3] = "java/lang/Integer";
      k[4] = "~3v\u0017d;~3aKh4dxaUh!c\t3\f8";
      k[5] = "\u0011Bb\u001a{D\rX`FaP\u001d[+WeX\u001b^q\u001ahA\u0017\u001ep]'t\u0012UhQgE<QvQ";
      k[6] = "G\b\u001eN\u0004[[\u0012\u001c\u0012\u001eOK\u0011W\u0003\u0019\\MT\u0018\u000e\u001fCI\u000e\u0010\u000f\u0018\u0000i\u0014\u0010\r\u0017ZA\u0015\u0017";
      k[7] = "@\u001aj7/J\\\u0000hk5^L\u0003#z2MJF~|)KF\u0006j7\u000eZ[\u001cdw:";
      k[8] = boolean.class;
      l[8] = "java/lang/Boolean";
      k[9] = "n\u0015=A%fr\u000f?\u001d?rb\ft\f;zd\t.A>~q\u000btē";
      k[10] = "\u0018W\u001a\u0005Uimw\u0011\nD&\u0010o\u0002\rMox";
      k[11] = "fq\u00003y\u0007zk\u0002oc\u0013jhI~d\u0000l-\u0006sb\u001fhw\u000ere\\Lb\u0014te\u0015";
      k[12] = "7\u001e7\f\u0013\\B><\u0003\u0002\u0013?&/\u0004\u000bZW";
      k[13] = void.class;
      l[13] = "java/lang/Void";
      k[14] = "H}^fUHTg\\:O\\Dd\u0017+KTBaMfFMN!K-IYB}\u0017\u0001uXIk\\:BO\u0015K";
      k[15] = float.class;
      l[15] = "java/lang/Float";
      k[16] = ",E  \u0012M0_\"|\bY \\im\fQ&Y3 \u0001H*\u00195k\u000e\\&EiG2]-S\"|\u0001Z/RuJ";
      k[17] = "\u000e {u<^\u0012:y)&J\u0002928\"B\u0004<hu/[\b|i2`x\u00023p>*n\r7q> _#3o>";
      k[18] = "!!\u000fS%p#?F0.k<:\u0010N7-(\u0000\u001c\u001c,t";
      k[19] = ",I\r}S[1\\U_\u0012V)Z";
      k[20] = "\"$\u001fJ>V\"$\b\u00162Y8o\b\b2L?\u001eXWa";
      k[21] = "\t\u0011\u001ajHA\u0015\u000b\u00186RU\u0005\bS'V]\u0003\r\tj[D\u000fM\u000f!TP\u0003\u0011S\"UZ\u0012M4\u0002UZ\u00121\u0018*^Q\u0014\u0006\u000f";
      k[22] = "c(v^,Kc(a\u0002 Dyca\u001c Q~\u00123@u\u0013";
      k[23] = "=cz<+N!yx`1Z1z3q5R7\u007fi<8K;?ow7_7c3@<U6toQ6U&tef";
      k[24] = "fz\u0017/KEdd^L@^{a\b2Y\u0018o";
      k[25] = "5QS?\n.5QDc\u0006!/\u001aD}\u00064(k\u0014 W";
      k[26] = "!y\u0017|Zf=c\u0015 @r-`^1Dz+e\u0004|Ic'%7>Gq/g\u0003";
      k[27] = ".\\&zXU2F$&BA\"Eo7ER$\u00004 CL2\u0000\u0002;FO3{5=FS";
      k[28] = "iSi\u0004mqb\\xK\f\u007fiW|\u0011";
      k[29] = "^Te\u0014\u0015\u001d\u0016N>l\u0019\u0014/I~\u0001\u0002\u0002\u0003.x\u0006@\u0010RSc\u0006\u0005o\u0017D8\u0013E\u0012\fD}lE\f\tWmR\u0012\u000f\u0013S\u0000";
      k[30] = "S,/y)p\u00030o0Y T=\u0005d?#T;2sY&\t,o2ip\u0006z/\t";
      k[31] = "KOP|J1\u0003U\u000b\u0004ѾCGVS}J}\u0010UIy'";
      k[32] = "'ch\u0005Aboy3}ǣ\u0010*(rAH{(wj\u001d";
      k[33] = "D>|\u001e1\u001c\f$'f¹nH'\u007f\u001f1P\u001f$e\u001b\\";
      k[34] = "m8yUt\n8\u007fi\u0010\u000e-\u0013\u001d\u0002\u0014s\n,?yA4\u001ai";
      k[35] = "^`K>= \u0016z\u0010FϠRU'K6 o_q\u0012?P";
      k[36] = "\b\u0010O\u000es+^\u001f\u0019NHq\fOCXHv_\\^\u0004+f^FY>%a\u000f\\\u001aL4k\u0006N\"\u000fr+^@\u0012Y3w[ ";
      k[37] = "|/1\u0012\u001bS('?OiN\u007f7 \u0010\u0005|.wpIi\u0011/.0\u0007T\u001byw9w";
      k[38] = "0p3H\frxjh0·\u0000y`nO\\}b`+0";
      k[39] = "D\u007fik+'\u0010ze,\u0015xQ||rt|P\u0015i,ik\u0011vy-sl+";
      k[40] = "\u0012\u0017E`\u0000qZ\r\u001e\u0018Ȧ\u0003[\u0007\u0018gP~@\u0007]\u0018\u0015i\u001b\u0012\u001de\u000ei^mXrU|\u001e\u0010Cr\u0010\u0003[\u0007\u0018gP~@\u0007]\u0018W>F\u001dP%]h\u001f\u0014 \"PfS\u001d\u001d(\u0006?ZmI(\u00003\u0018]\u001f'Vs#\\\u001a(Rc\u0013\n[tW\u0003";
      k[41] = "V^;O;a\u001eD`7Ն\u0013\bN3Nh#\\K?\tVk\r\u001c!\n+p\rY^O<+\u0018\u0019#T<ng\\4\u000f).\u001aG4JVk\r\u001c!\n+p\rY^\u0006l#XDnP-\u007f]$";
      k[42] = "\u001a9W\u0010l+J%\u0017Y\u001c{\u001d(i\u0007zh*9A\fqn\u001d.'\rfz\flU\u001cls\u001eT";
      k[43] = "\u0006,6E[\u001c\u0004s.\u0019?\fWa\u0005\u0018E\u001aQa(\u001eYw\u0007~/\u0000RIP}5\u0004?K\u000bbu\u001dTITz)y";
      k[44] = ">\n;C\f;v\u0010`;ժI2\u00138B\fwe\u0010\"Fax5@a[Q.t\u001cd;";
      k[45] = "\u000bw;[\n\u001b_%6X7Ɩ6u'\u0000N\u001f\b\"$\u001aJr\u0007rtYWBQ3(\\7";
      k[46] = "P])2\u0018\u0000\u0018GrJƫr\u0019Mt5H\u000f\u0002M1J";
      k[47] = "Q\u001c)\u0010k^\u0019\u0006rhiA\u001c6L\u0010l\u0014\u001f[1\u000blQ`";
      k[48] = "\"\u0010V\u0000CQ/\b\u0007\u0015?P%\u0012f\u0001V[%nE\u0000\u0007@u\u0013^\u0000B?";
      k[49] = "\u0003e4*>5Ujbj\u0005h\f9Y+?5U5i}~iPU";
      k[50] = ";I\n\\ ;o\u001b\u0007_\u001dՓ\u0006K\u0016\u0007d?8\u001c\u0015\u001d`R";
      k[51] = "\\obVw ^0z\n\u00133\u00047lj/z\u001fby\u0001-%\u0007>\u001d";
      k[52] = "\u0014\u000b-%\u000bhAL=`qtW\u001a7;\u0018w-Lk8\u0001c\u0010F=a\b\u0013";
      k[53] = "\u000fP\u000eu\\\u0005GJU\rӚw\u0003I\rt\\ITJ\u0017p1F\u0004\u001aTm\u0001\u0010EFQ\r";
      k[54] = ":M\u0012 N#nH\u001egpk2\\\u0012Y\u001bomD\u001c+\t/+H\u007f";
      k[55] = "\u000fkdX7]\u001d+\"TTT\u000f~8VTE]ld\u00038M\u0005i9;>\u0016\u001f/dW6N\u001ar\\[dH\u0006y2\u0001%\u0010\u0001\u0017";
      k[56] = "h%\u0010_\u0007bi3O\u00026p>\"ybNak!\u0015\u001fUa.^\u0019X\u000643nO\u0019Z1S";
      k[57] = "%w\f\u001aTbsxZZo>6.\u001ep\u000290.\u0007E\u000b?L?\u000b\u0012\u0010o1$\u000bWo*&\u007f\u001e\u0017\u00121&:aR\u0005j3z\u001cI\u0005/L?\u000b\u0012\u0010o1$\u000bWo8u<Y\u0012\u00030-9\u0004*Uo)7\u0011\u0017_9p>a\u0010R7<7\\\u001a\u0004n5GP\u0010_m,w\u0006Q\u0003hL";
      k[58] = "\u000b?\u0007(B[]0Qhy\n\u0019E\u0017y\u001d\u0007\u0003i\u0005\u0018D\b\u0004v\u0007&\u0013\u000b\u001erj";
      k[59] = "L\u000b}IZ7W\u0013a\u0015#7A\u000f{\u0012O\u0005\u0016I%E\u0018RB\u0017j\u0010Q*\u0016\u001fdM#";
      k[60] = "Wf+g\r\u001aE&mkn\u0014Fsu\u007f\n\u0001@w\u0013nW\u0013\u0004\"\u007ff\u000f\u0016Y\u001ay=\u0015P\u0004vqe\u0010\r<z#c\f\u0006R b;\u000bh";
      k[61] = "\u0014!k17E\\;0Iԁ7\u001c&u1 LIaetZ";
      k[62] = "40\u00001\u0002\"&pF=a(\"7X\u0017\b,%-HR\n,g/[ \u0018l!#8";
      k[63] = "(=\b\rlO`'SuՃ=$$\u000b\fl\u0003s'\u0011\b";
      k[64] = "n|\u0001\u0007\u0002?oj^Z398{f[_*5\u0007AP\u000b)hzZPNV";
      k[65] = "N\rf\u000e\u007f\u0003\u0006\u0017=vбq\u0013\u0015c\u0010k\tD\u000bh\u001a";
      k[66] = "\u0004\r&>W?\u0019O/n.8\u001cTy/V-\u001cPy?_D\\\u0000z$^yVV#-.._F'lB&\u0007CzT\u0014y\u0003Moi\u001e/ZD\u001f";
      k[67] = "w&X\u0016Kyz>\t\u00037xp$h\u0017^sp4s\u0011Vx}$3\u0004]/beN\u001f]j\u001d";
      k[68] = "{ks(\u000fZi+5$lPwo\u000e\"\u0010RqgK \u0010\u0010st92PV\u007f\u0017";
      k[69] = "\u0000 Z\n~\u001bH:\u0001råi]8_\u0014j\u0011\n&T\u001e\u0013";
      k[70] = "nK\f\u001e\u00181&QWf\u001fCeJ\u0002^\u001erg[\u000b\u0004uy$ZQ\rD{5S\u000bf";
      k[71] = "g\u0014Hfk\u000e/\u000e\u0013\u001eѽ|k\rKgkB<\u000eQc\u0006";
      k[72] = "\\\u001f*J~E]\tu\u0017OW\n\u0018Bw7F_\u001b/\n,F\u001ad#M\u007f\u0013\u0007Tu\f#\u0016g";
      k[73] = "HwklAnEo:y=oOu[mTdOe_gQ|B\txl\u0005\u007f\u001ftcl@\u0000";
      k[74] = "sNfA=[;T=9т)\u007fWe@=\u0017(T\u007fD";
      k[75] = "\u001d~\u0014[6U\u001chK\u0006\u0007SKyl\u000bfSFy,\u001em\u0004Y8Q\u0005mA&";
      k[76] = "\u0013l+EVFEc}\u0005m\u001a\u000059/\n\u000b\u001c0+\u00197\u001b\u0011 /\u0013\u0002\u0012\u0017\\>\u001fU\tG!%\u001f\u0010v\u00026~\nP\u000b\u00196;u\u0015\u001cB#{\b\u000e\u001c\u0007\\>\u001fU\tG!%\u001f\u0010v\u00026~\nP\u000b\u00196;u\u0007O\u0001d~\u0019\u000f\u0017\u00049FOP\u0013\n,{E\u0006J\u0003\\|H\b\u0006\nav\u001eQ\u000fzm|ER\u0016J;=\u0019Wv";
      k[77] = "l_\u001bpA!n\u0000\u0003,%%=\u0012d4Or/S\u0019/O7P";
      k[78] = "\u0007\u0013\u0018\u000f0U_\u001eOE[ŕ9\u0012LH*\u0001FP\u001b\f;?";
      k[79] = ")H\u0004 \b\u007f~V\u000f*qh(V>\t;\u0007\u007f\u0017\u00016\u0001:uAX?q";
      k[80] = "}@W\u001bD\u00055Z\fcӸwqYT\u001aDI&ZN\u001e";
      k[81] = "GHoRJ>O\u0014b]4\u000563\u0012enAGHoRJ>O\u0014b]";
      k[82] = "892\u0019\b+p#iaѹY0>,\u0019\u001f\"ey<\\";
      k[83] = ";\">+pZs8eSrEv\t[+w\u0010ue&0wU\n";
      k[84] = "\"vQp{Zz{\u0006:\u0010϶\u001cw\u00057a\u000ec5Rsp0-}Xtp\u0000{<\u0004q\u0010";
      k[85] = "\tNW\u0019\u0014?AT\faΘM\u0005WT\u0018\u0014sRTN\u001cy";
      k[86] = "'dncr*sl`>\u00007$|\u007fal\u0005u='<\u0000hteov=b\"<f\u0006";
      k[87] = "\u000e/\u0010Q\ry\u000em\u0011\nwp\u0004\u0011\u001e\u0015\u0011)\u0016t\u0005\r\ru";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = k[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(l[var4]);
            k[var4] = var5;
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
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = l[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               k[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     k[var4] = var13;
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
               var12 = b(1971445680877626L, 0L);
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
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = l[var4];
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
               k[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(1971445680877626L, 0L);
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
                     k[var4] = var19;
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
               var23 = b(1971445680877626L, 0L);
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
         if (var8 != 239 && var8 != 'n' && var8 != 214 && var8 != 'f') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'a') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 216) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 239) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'n') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 214) {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_304BA0" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
