package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_151;
import org.rusherhack.client.api.ui.panel.PanelBase;
import org.rusherhack.core.setting.Setting;

public class RusherhackImpl41<T extends Setting<?>> extends C_0515 {
   private double Rusherhack$157;
   private long з;
   private int ȑ;
   public final T Module_653C6C;
   private boolean y;
   private static final Map w = new HashMap(13);

   public T Ց() {
      return this.Module_653C6C;
   }

   @Override
   public void ArgImpl(double param1, double param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: Invalid argument: OBJECT
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ConstExprent.getZeroConstant(ConstExprent.java:614)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:391)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:256)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:147)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:47)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:327)
      //
      // Bytecode:
      // 000: invokestatic org/rusherhack/client/impl/BindSetting$2.Ȁ ()I
      // 003: istore 7
      // 005: aload 0
      // 006: astore 8
      // 008: aload 8
      // 00a: dup
      // 00b: invokestatic org/rusherhack/client/api/ui/panel/PanelItemBase.getPanel ()Lorg/rusherhack/client/api/ui/panel/PanelBase;
      // 00e: invokestatic org/rusherhack/client/api/ui/panel/PanelBase.getFontRenderer ()Lorg/rusherhack/client/api/render/font/IFontRenderer;
      // 011: astore 0
      // 012: invokestatic org/rusherhack/client/impl/RusherhackImpl41.Ъ ()Ljava/lang/String;
      // 015: dup
      // 016: astore 11
      // 018: invokestatic java/lang/String.isBlank ()Z
      // 01b: ifne 0ac
      // 01e: ldc2_w 2.0
      // 021: aload 0
      // 022: aload 8
      // 024: invokestatic org/rusherhack/client/impl/RusherhackImpl41.Қ ()Ljava/lang/String;
      // 027: checkcast java/lang/String
      // 02a: invokestatic org/rusherhack/client/api/render/font/IFontRenderer.getStringWidth (Ljava/lang/String;)D
      // 02d: dadd
      // 02e: dstore 12
      // 030: aload 8
      // 032: invokestatic org/rusherhack/client/impl/PanelItemBaseImpl.getWidth ()D
      // 035: aload 0
      // 036: aload 11
      // 038: checkcast java/lang/String
      // 03b: invokestatic org/rusherhack/client/api/render/font/IFontRenderer.getStringWidth (Ljava/lang/String;)D
      // 03e: dsub
      // 03f: ldc2_w 2.0
      // 042: dsub
      // 043: dstore 14
      // 045: dload 12
      // 047: dload 14
      // 049: ldc2_w 2.0
      // 04c: dsub
      // 04d: iload 7
      // 04f: ifeq 07b
      // 052: dcmpl
      // 053: ifle 070
      // 056: goto 060
      // 059: checkcast net/minecraft/class_151
      // 05c: invokestatic org/rusherhack/client/impl/RusherhackImpl41.f (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 05f: athrow
      // 060: dload 12
      // 062: dload 14
      // 064: dup2_x2
      // 065: dsub
      // 066: dadd
      // 067: dup2
      // 068: dstore 14
      // 06a: ldc2_w 2.0
      // 06d: dadd
      // 06e: dstore 14
      // 070: dload 14
      // 072: aload 0
      // 073: aload 11
      // 075: checkcast java/lang/String
      // 078: invokestatic org/rusherhack/client/api/render/font/IFontRenderer.getStringWidth (Ljava/lang/String;)D
      // 07b: dadd
      // 07c: dstore 9
      // 07e: aload 0
      // 07f: dup
      // 080: aload 11
      // 082: dload 14
      // 084: aload 8
      // 086: checkcast org/rusherhack/client/impl/RusherhackImpl41
      // 089: getfield org/rusherhack/client/impl/RusherhackImpl41.Rusherhack$157 D
      // 08c: dsub
      // 08d: ldc2_w 2.0
      // 090: getstatic java/awt/Color.LIGHT_GRAY Ljava/awt/Color;
      // 093: invokestatic java/awt/Color.getRGB ()I
      // 096: dstore 20
      // 098: dstore 22
      // 09a: astore 24
      // 09c: checkcast java/lang/String
      // 09f: aload 24
      // 0a1: dload 22
      // 0a3: dload 20
      // 0a5: invokestatic org/rusherhack/client/api/render/font/IFontRenderer.drawString (Ljava/lang/String;DDI)D
      // 0a8: pop2
      // 0a9: goto 0bf
      // 0ac: ldc2_w 2.0
      // 0af: aload 0
      // 0b0: aload 8
      // 0b2: invokestatic org/rusherhack/client/impl/RusherhackImpl41.Қ ()Ljava/lang/String;
      // 0b5: checkcast java/lang/String
      // 0b8: invokestatic org/rusherhack/client/api/render/font/IFontRenderer.getStringWidth (Ljava/lang/String;)D
      // 0bb: dadd
      // 0bc: dstore 9
      // 0be: aload 0
      // 0bf: aload 8
      // 0c1: invokestatic org/rusherhack/client/impl/RusherhackImpl41.Қ ()Ljava/lang/String;
      // 0c4: ldc2_w 2.0
      // 0c7: aload 8
      // 0c9: checkcast org/rusherhack/client/impl/RusherhackImpl41
      // 0cc: getfield org/rusherhack/client/impl/RusherhackImpl41.Rusherhack$157 D
      // 0cf: dsub
      // 0d0: ldc2_w 2.0
      // 0d3: bipush -1
      // 0d4: bipush 1
      // 0d5: dup
      // 0d6: pop2
      // 0d7: dstore 25
      // 0d9: dstore 27
      // 0db: astore 29
      // 0dd: checkcast java/lang/String
      // 0e0: aload 29
      // 0e2: dload 27
      // 0e4: dload 25
      // 0e6: invokestatic org/rusherhack/client/api/render/font/IFontRenderer.drawString (Ljava/lang/String;DDI)D
      // 0e9: pop2
      // 0ea: dload 9
      // 0ec: aload 8
      // 0ee: invokestatic org/rusherhack/client/impl/PanelItemBaseImpl.getWidth ()D
      // 0f1: dcmpl
      // 0f2: iload 7
      // 0f4: ifeq 124
      // 0f7: ifle 34d
      // 0fa: goto 104
      // 0fd: checkcast net/minecraft/class_151
      // 100: invokestatic org/rusherhack/client/impl/RusherhackImpl41.f (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 103: athrow
      // 104: aload 8
      // 106: iload 7
      // 108: ifeq 34f
      // 10b: goto 115
      // 10e: checkcast net/minecraft/class_151
      // 111: invokestatic org/rusherhack/client/impl/RusherhackImpl41.f (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 114: athrow
      // 115: dload 1
      // 116: dload 3
      // 117: invokestatic org/rusherhack/client/api/ui/panel/IPanelItem.isHovered (DD)Z
      // 11a: goto 124
      // 11d: checkcast net/minecraft/class_151
      // 120: invokestatic org/rusherhack/client/impl/RusherhackImpl41.f (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 123: athrow
      // 124: ifeq 34d
      // 127: aload 8
      // 129: dup
      // 12a: dup
      // 12b: checkcast org/rusherhack/client/impl/RusherhackImpl41
      // 12e: getfield org/rusherhack/client/impl/RusherhackImpl41.ȑ I
      // 131: bipush 4
      // 132: bipush 5
      // 133: ixor
      // 134: dup
      // 135: dup
      // 136: pop2
      // 137: iadd
      // 138: istore 30
      // 13a: checkcast org/rusherhack/client/impl/RusherhackImpl41
      // 13d: iload 30
      // 13f: putfield org/rusherhack/client/impl/RusherhackImpl41.ȑ I
      // 142: checkcast org/rusherhack/client/impl/RusherhackImpl41
      // 145: getfield org/rusherhack/client/impl/RusherhackImpl41.ȑ I
      // 148: i2d
      // 149: invokestatic net/minecraft/class_310.method_1551 ()Lnet/minecraft/class_310;
      // 14c: invokestatic net/minecraft/class_310.method_47599 ()I
      // 14f: i2d
      // 150: ldc2_w 1.5
      // 153: ddiv
      // 154: dcmpl
      // 155: iload 7
      // 157: ifeq 183
      // 15a: goto 164
      // 15d: checkcast net/minecraft/class_151
      // 160: invokestatic org/rusherhack/client/impl/RusherhackImpl41.f (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 163: athrow
      // 164: ifle 37d
      // 167: goto 171
      // 16a: checkcast net/minecraft/class_151
      // 16d: invokestatic org/rusherhack/client/impl/RusherhackImpl41.f (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 170: athrow
      // 171: aload 8
      // 173: checkcast org/rusherhack/client/impl/RusherhackImpl41
      // 176: getfield org/rusherhack/client/impl/RusherhackImpl41.y Z
      // 179: goto 183
      // 17c: checkcast net/minecraft/class_151
      // 17f: invokestatic org/rusherhack/client/impl/RusherhackImpl41.f (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 182: athrow
      // 183: iload 7
      // 185: ifeq 284
      // 188: ifeq 26f
      // 18b: goto 195
      // 18e: checkcast net/minecraft/class_151
      // 191: invokestatic org/rusherhack/client/impl/RusherhackImpl41.f (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 194: athrow
      // 195: dload 9
      // 197: aload 8
      // 199: checkcast org/rusherhack/client/impl/RusherhackImpl41
      // 19c: getfield org/rusherhack/client/impl/RusherhackImpl41.Rusherhack$157 D
      // 19f: dsub
      // 1a0: dload 9
      // 1a2: dcmpl
      // 1a3: iload 7
      // 1a5: ifeq 217
      // 1a8: goto 1b2
      // 1ab: checkcast net/minecraft/class_151
      // 1ae: invokestatic org/rusherhack/client/impl/RusherhackImpl41.f (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1b1: athrow
      // 1b2: iflt 207
      // 1b5: goto 1bf
      // 1b8: checkcast net/minecraft/class_151
      // 1bb: invokestatic org/rusherhack/client/impl/RusherhackImpl41.f (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1be: athrow
      // 1bf: invokestatic java/lang/System.currentTimeMillis ()J
      // 1c2: aload 8
      // 1c4: checkcast org/rusherhack/client/impl/RusherhackImpl41
      // 1c7: getfield org/rusherhack/client/impl/RusherhackImpl41.з J
      // 1ca: lsub
      // 1cb: ldc2_w 1000
      // 1ce: lcmp
      // 1cf: iload 7
      // 1d1: ifeq 217
      // 1d4: goto 1de
      // 1d7: checkcast net/minecraft/class_151
      // 1da: invokestatic org/rusherhack/client/impl/RusherhackImpl41.f (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1dd: athrow
      // 1de: ifle 207
      // 1e1: goto 1eb
      // 1e4: checkcast net/minecraft/class_151
      // 1e7: invokestatic org/rusherhack/client/impl/RusherhackImpl41.f (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1ea: athrow
      // 1eb: aload 8
      // 1ed: bipush 3
      // 1ee: bipush 2
      // 1ef: ishr
      // 1f0: bipush 1
      // 1f1: dup
      // 1f2: pop2
      // 1f3: istore 31
      // 1f5: checkcast org/rusherhack/client/impl/RusherhackImpl41
      // 1f8: iload 31
      // 1fa: putfield org/rusherhack/client/impl/RusherhackImpl41.y Z
      // 1fd: goto 207
      // 200: checkcast net/minecraft/class_151
      // 203: invokestatic org/rusherhack/client/impl/RusherhackImpl41.f (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 206: athrow
      // 207: invokestatic java/lang/System.currentTimeMillis ()J
      // 20a: aload 8
      // 20c: checkcast org/rusherhack/client/impl/RusherhackImpl41
      // 20f: getfield org/rusherhack/client/impl/RusherhackImpl41.з J
      // 212: lsub
      // 213: ldc2_w 28
      // 216: lcmp
      // 217: iload 7
      // 219: ifeq 241
      // 21c: ifle 37d
      // 21f: goto 229
      // 222: checkcast net/minecraft/class_151
      // 225: invokestatic org/rusherhack/client/impl/RusherhackImpl41.f (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 228: athrow
      // 229: dload 9
      // 22b: aload 8
      // 22d: checkcast org/rusherhack/client/impl/RusherhackImpl41
      // 230: getfield org/rusherhack/client/impl/RusherhackImpl41.Rusherhack$157 D
      // 233: dsub
      // 234: dload 9
      // 236: dcmpg
      // 237: goto 241
      // 23a: checkcast net/minecraft/class_151
      // 23d: invokestatic org/rusherhack/client/impl/RusherhackImpl41.f (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 240: athrow
      // 241: ifge 37d
      // 244: aload 8
      // 246: dup
      // 247: invokestatic java/lang/System.currentTimeMillis ()J
      // 24a: lstore 32
      // 24c: checkcast org/rusherhack/client/impl/RusherhackImpl41
      // 24f: lload 32
      // 251: putfield org/rusherhack/client/impl/RusherhackImpl41.з J
      // 254: dup
      // 255: checkcast org/rusherhack/client/impl/RusherhackImpl41
      // 258: getfield org/rusherhack/client/impl/RusherhackImpl41.Rusherhack$157 D
      // 25b: dconst_1
      // 25c: dsub
      // 25d: dstore 34
      // 25f: checkcast org/rusherhack/client/impl/RusherhackImpl41
      // 262: dload 34
      // 264: putfield org/rusherhack/client/impl/RusherhackImpl41.Rusherhack$157 D
      // 267: return
      // 268: checkcast net/minecraft/class_151
      // 26b: invokestatic org/rusherhack/client/impl/RusherhackImpl41.f (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 26e: athrow
      // 26f: dload 9
      // 271: ldc2_w 4.0
      // 274: dadd
      // 275: aload 8
      // 277: checkcast org/rusherhack/client/impl/RusherhackImpl41
      // 27a: getfield org/rusherhack/client/impl/RusherhackImpl41.Rusherhack$157 D
      // 27d: dsub
      // 27e: aload 8
      // 280: invokestatic org/rusherhack/client/impl/PanelItemBaseImpl.getWidth ()D
      // 283: dcmpg
      // 284: iload 7
      // 286: ifeq 2ee
      // 289: ifgt 2de
      // 28c: goto 296
      // 28f: checkcast net/minecraft/class_151
      // 292: invokestatic org/rusherhack/client/impl/RusherhackImpl41.f (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 295: athrow
      // 296: invokestatic java/lang/System.currentTimeMillis ()J
      // 299: aload 8
      // 29b: checkcast org/rusherhack/client/impl/RusherhackImpl41
      // 29e: getfield org/rusherhack/client/impl/RusherhackImpl41.з J
      // 2a1: lsub
      // 2a2: ldc2_w 1000
      // 2a5: lcmp
      // 2a6: iload 7
      // 2a8: ifeq 2ee
      // 2ab: goto 2b5
      // 2ae: checkcast net/minecraft/class_151
      // 2b1: invokestatic org/rusherhack/client/impl/RusherhackImpl41.f (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2b4: athrow
      // 2b5: ifle 2de
      // 2b8: goto 2c2
      // 2bb: checkcast net/minecraft/class_151
      // 2be: invokestatic org/rusherhack/client/impl/RusherhackImpl41.f (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2c1: athrow
      // 2c2: aload 8
      // 2c4: bipush 3
      // 2c5: bipush 5
      // 2c6: iand
      // 2c7: dup
      // 2c8: dup
      // 2c9: pop2
      // 2ca: istore 36
      // 2cc: checkcast org/rusherhack/client/impl/RusherhackImpl41
      // 2cf: iload 36
      // 2d1: putfield org/rusherhack/client/impl/RusherhackImpl41.y Z
      // 2d4: goto 2de
      // 2d7: checkcast net/minecraft/class_151
      // 2da: invokestatic org/rusherhack/client/impl/RusherhackImpl41.f (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2dd: athrow
      // 2de: invokestatic java/lang/System.currentTimeMillis ()J
      // 2e1: aload 8
      // 2e3: checkcast org/rusherhack/client/impl/RusherhackImpl41
      // 2e6: getfield org/rusherhack/client/impl/RusherhackImpl41.з J
      // 2e9: lsub
      // 2ea: ldc2_w 28
      // 2ed: lcmp
      // 2ee: iload 7
      // 2f0: ifeq 31f
      // 2f3: ifle 37d
      // 2f6: goto 300
      // 2f9: checkcast net/minecraft/class_151
      // 2fc: invokestatic org/rusherhack/client/impl/RusherhackImpl41.f (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2ff: athrow
      // 300: dload 9
      // 302: aload 8
      // 304: checkcast org/rusherhack/client/impl/RusherhackImpl41
      // 307: getfield org/rusherhack/client/impl/RusherhackImpl41.Rusherhack$157 D
      // 30a: dsub
      // 30b: ldc2_w 4.0
      // 30e: dadd
      // 30f: aload 8
      // 311: invokestatic org/rusherhack/client/impl/PanelItemBaseImpl.getWidth ()D
      // 314: dcmpl
      // 315: goto 31f
      // 318: checkcast net/minecraft/class_151
      // 31b: invokestatic org/rusherhack/client/impl/RusherhackImpl41.f (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 31e: athrow
      // 31f: ifle 37d
      // 322: aload 8
      // 324: dup
      // 325: invokestatic java/lang/System.currentTimeMillis ()J
      // 328: lstore 37
      // 32a: checkcast org/rusherhack/client/impl/RusherhackImpl41
      // 32d: lload 37
      // 32f: putfield org/rusherhack/client/impl/RusherhackImpl41.з J
      // 332: dup
      // 333: checkcast org/rusherhack/client/impl/RusherhackImpl41
      // 336: getfield org/rusherhack/client/impl/RusherhackImpl41.Rusherhack$157 D
      // 339: dconst_1
      // 33a: dadd
      // 33b: dstore 39
      // 33d: checkcast org/rusherhack/client/impl/RusherhackImpl41
      // 340: dload 39
      // 342: putfield org/rusherhack/client/impl/RusherhackImpl41.Rusherhack$157 D
      // 345: return
      // 346: checkcast net/minecraft/class_151
      // 349: invokestatic org/rusherhack/client/impl/RusherhackImpl41.f (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 34c: athrow
      // 34d: aload 8
      // 34f: bipush 3
      // 350: bipush 3
      // 351: ixor
      // 352: dconst_0
      // 353: aload 8
      // 355: dup_x2
      // 356: bipush 3
      // 357: bipush 2
      // 358: ishr
      // 359: bipush 1
      // 35a: dup
      // 35b: pop2
      // 35c: istore 41
      // 35e: checkcast org/rusherhack/client/impl/RusherhackImpl41
      // 361: iload 41
      // 363: putfield org/rusherhack/client/impl/RusherhackImpl41.ȑ I
      // 366: dstore 42
      // 368: checkcast org/rusherhack/client/impl/RusherhackImpl41
      // 36b: dload 42
      // 36d: putfield org/rusherhack/client/impl/RusherhackImpl41.Rusherhack$157 D
      // 370: bipush 1
      // 371: dup
      // 372: pop2
      // 373: istore 44
      // 375: checkcast org/rusherhack/client/impl/RusherhackImpl41
      // 378: iload 44
      // 37a: putfield org/rusherhack/client/impl/RusherhackImpl41.y Z
      // 37d: iload 7
      // 37f: ifne 3a1
      // 382: invokestatic org/rusherhack/core/setting/Setting.ResizeableWindowImpl3 ()Z
      // 385: ifeq 39d
      // 388: goto 392
      // 38b: checkcast net/minecraft/class_151
      // 38e: invokestatic org/rusherhack/client/impl/RusherhackImpl41.f (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 391: athrow
      // 392: bipush 0
      // 393: goto 39e
      // 396: checkcast net/minecraft/class_151
      // 399: invokestatic org/rusherhack/client/impl/RusherhackImpl41.f (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 39c: athrow
      // 39d: bipush 1
      // 39e: invokestatic org/rusherhack/core/setting/Setting.Ǭ (Z)V
      // 3a1: return
   }

   public String Ъ() {
      return "";
   }

   public RusherhackImpl41(PanelBase<?> var1, PanelItemBaseImpl var2, T var3) {
      Setting var16 = var3;
      RusherhackImpl41 var17 = this;
      BindSetting$2.Ȁ();
      int var10009 = 2 & 5;
      this(var1, var2, var16);
      boolean var10011 = true;
      int var11 = var10009;
      var17.ȑ = var11;
      double var12 = 0.0;
      var17.Rusherhack$157 = var12;
      long var14 = System.currentTimeMillis();
      var17.з = var14;
      var17.Module_653C6C = (T)var16;
      C_0515.C_044B(Setting.getSubSettings());
   }

   @Override
   public boolean BooleanSetting$2() {
      int var10002 = 3 >> 1;
      return (3 >> 1 != 0);
   }

   @Override
   public String Қ() {
      return Setting.getDisplayName();
   }

   private static class_151 f(class_151 var0) {
      return var0;
   }
}
