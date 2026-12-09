package org.rusherhack.client.impl;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.hud.HudElement;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.client.api.ui.ElementHandlerBase;
import org.rusherhack.client.api.ui.panel.IPanelItem;
import org.rusherhack.client.api.ui.panel.PanelBase;
import org.rusherhack.client.api.ui.panel.PanelHandlerBase;
import org.rusherhack.client.api.utils.objects.PlayerMessage;
import org.rusherhack.client.api.utils.objects.Scrollbar;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.animation.Easing;
import org.rusherhack.core.bind.BindManagerBase;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.interfaces.IDraggable;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;

public class C_00F0 extends PanelBase implements IDraggable {
   private int Ӯ;
   private double C_01F9;
   private PanelItemBaseImpl Й;
   private final Scrollbar Module_78B2C1;
   private int Module_425F2B;
   private boolean Rusherhack$57;
   private boolean Ι;
   private PanelItemBaseImpl Rusherhack$90;
   private PanelItemBaseImpl Ġ;
   private final Timer C_04B6;
   public static final int Ŗ;
   public static final Color C_0455;
   public static final int C_00F5;
   private double BooleanSetting$8;
   private final Animation AbstractCommand$5;
   private boolean TextHudElementImpl;
   private static String[] ɳ;
   private static final long c = 65122563318309L;
   private static final Map l = new HashMap(13);
   private static final long[] n;
   private static final Long[] o;
   private static final Map p;

   public boolean Ц() {
      return this.TextHudElementImpl;
   }

   @Override
   public boolean keyTyped(int var1, int var2, int var3) {
      ModuleCommand$4();
      List var10002 = Ձ();
      Iterator var9 = List.iterator();
      List var6 = var10002;

      label41:
      while (true) {
         Iterator var10003 = Iterator.hasNext();

         while (var10003 != false) {
            var10003 = var9;
            PanelItemBaseImpl var8 = (PanelItemBaseImpl)Iterator.next();
            PanelItemBaseImpl var10005 = PanelItemBaseImpl.Ļ();
            if (var6 == null) {
               return (boolean)var10005;
            }

            if (var6 != null) {
               if (var10005 != false) {
                  continue label41;
               }

               var10005 = var8;
               PanelItemBaseImpl.keyTyped(var1, var2, var3);
            }

            if (var10005 == false) {
               continue label41;
            }

            int var11 = 3 & 5;
            int var10007 = 3 & 5;
            if (var6 != null) {
               return (var11 != 0);
            }
         }

         boolean var10 = false;
         return true;
      }
   }

   @Override
   public void render(RenderContext param1, double param2, double param4) {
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
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:47)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:327)
      //
      // Bytecode:
      // 000: invokestatic org/rusherhack/client/impl/C_00F0.ModuleCommand$4 ()[Ljava/lang/String;
      // 003: astore 8
      // 005: aload 0
      // 006: astore 13
      // 008: aload 13
      // 00a: dup
      // 00b: dup_x1
      // 00c: aload 1
      // 00d: aload 13
      // 00f: dup_x2
      // 010: aconst_null
      // 011: aload 13
      // 013: bipush 3
      // 014: bipush 2
      // 015: ishr
      // 016: bipush 1
      // 017: dup
      // 018: pop2
      // 019: istore 32
      // 01b: checkcast org/rusherhack/client/impl/C_00F0
      // 01e: iload 32
      // 020: putfield org/rusherhack/client/impl/C_00F0.Ι Z
      // 023: astore 33
      // 025: checkcast org/rusherhack/client/impl/C_00F0
      // 028: aload 33
      // 02a: putfield org/rusherhack/client/impl/C_00F0.Ġ Lorg/rusherhack/client/impl/PanelItemBaseImpl;
      // 02d: invokestatic org/rusherhack/client/api/render/RenderContext.pose ()Lorg/joml/Matrix3x2fStack;
      // 030: astore 9
      // 032: invokestatic org/rusherhack/client/api/ui/panel/PanelBase.getRenderer ()Lorg/rusherhack/client/api/render/IRenderer2D;
      // 035: astore 10
      // 037: getstatic org/rusherhack/client/impl/Մ.Ւ Lorg/rusherhack/client/impl/Մ;
      // 03a: invokestatic org/rusherhack/client/api/ui/theme/ThemeBase.getPrimaryColor ()Ljava/awt/Color;
      // 03d: astore 11
      // 03f: invokestatic org/rusherhack/client/api/ui/panel/PanelBase.getFontRenderer ()Lorg/rusherhack/client/api/render/font/IFontRenderer;
      // 042: astore 12
      // 044: invokestatic org/rusherhack/client/api/ui/panel/PanelBase.getDisplayName ()Ljava/lang/String;
      // 047: astore 0
      // 048: invokestatic org/rusherhack/client/impl/C_00F0.Ц ()Z
      // 04b: aload 8
      // 04d: ifnull 092
      // 050: ifne 084
      // 053: goto 05d
      // 056: checkcast net/minecraft/class_151
      // 059: invokestatic org/rusherhack/client/impl/C_00F0.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 05c: athrow
      // 05d: aload 13
      // 05f: checkcast org/rusherhack/client/impl/C_00F0
      // 062: getfield org/rusherhack/client/impl/C_00F0.AbstractCommand$5 Lorg/rusherhack/core/animation/Animation;
      // 065: invokestatic org/rusherhack/core/animation/Animation.isPlaying ()Z
      // 068: aload 8
      // 06a: ifnull 096
      // 06d: goto 077
      // 070: checkcast net/minecraft/class_151
      // 073: invokestatic org/rusherhack/client/impl/C_00F0.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 076: athrow
      // 077: ifeq 095
      // 07a: goto 084
      // 07d: checkcast net/minecraft/class_151
      // 080: invokestatic org/rusherhack/client/impl/C_00F0.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 083: athrow
      // 084: bipush 1
      // 085: dup
      // 086: dup
      // 087: pop2
      // 088: goto 092
      // 08b: checkcast net/minecraft/class_151
      // 08e: invokestatic org/rusherhack/client/impl/C_00F0.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 091: athrow
      // 092: goto 099
      // 095: bipush 0
      // 096: bipush 1
      // 097: dup
      // 098: pop2
      // 099: istore 14
      // 09b: ldc2_w 14.0
      // 09e: dstore 15
      // 0a0: aload 13
      // 0a2: dload 2
      // 0a3: aload 10
      // 0a5: dconst_0
      // 0a6: dup2
      // 0a7: aload 13
      // 0a9: invokestatic org/rusherhack/client/impl/C_00F0.getWidth ()D
      // 0ac: aload 13
      // 0ae: invokestatic org/rusherhack/client/impl/C_00F0.getHeight ()D
      // 0b1: fconst_1
      // 0b2: getstatic org/rusherhack/client/impl/C_00F0.C_0455 Ljava/awt/Color;
      // 0b5: invokestatic java/awt/Color.getRGB ()I
      // 0b8: aload 11
      // 0ba: invokestatic java/awt/Color.getRGB ()I
      // 0bd: invokestatic org/rusherhack/client/api/render/IRenderer2D.drawRectangle (DDDDFII)V
      // 0c0: dload 4
      // 0c2: invokestatic org/rusherhack/client/impl/C_00F0.isHovered (DD)Z
      // 0c5: aload 8
      // 0c7: ifnull 10c
      // 0ca: ifeq 10b
      // 0cd: goto 0d7
      // 0d0: checkcast net/minecraft/class_151
      // 0d3: invokestatic org/rusherhack/client/impl/C_00F0.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d6: athrow
      // 0d7: aload 13
      // 0d9: dload 2
      // 0da: dload 4
      // 0dc: invokestatic org/rusherhack/client/impl/C_00F0.ė (DD)Z
      // 0df: aload 8
      // 0e1: ifnull 10c
      // 0e4: goto 0ee
      // 0e7: checkcast net/minecraft/class_151
      // 0ea: invokestatic org/rusherhack/client/impl/C_00F0.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ed: athrow
      // 0ee: ifeq 10b
      // 0f1: goto 0fb
      // 0f4: checkcast net/minecraft/class_151
      // 0f7: invokestatic org/rusherhack/client/impl/C_00F0.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0fa: athrow
      // 0fb: bipush 2
      // 0fc: bipush 3
      // 0fd: ixor
      // 0fe: dup
      // 0ff: dup
      // 100: pop2
      // 101: goto 10f
      // 104: checkcast net/minecraft/class_151
      // 107: invokestatic org/rusherhack/client/impl/C_00F0.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 10a: athrow
      // 10b: bipush 0
      // 10c: bipush 1
      // 10d: dup
      // 10e: pop2
      // 10f: istore 17
      // 111: aload 13
      // 113: dup
      // 114: checkcast org/rusherhack/client/impl/C_00F0
      // 117: getfield org/rusherhack/client/impl/C_00F0.Ӯ I
      // 11a: iload 17
      // 11c: aload 8
      // 11e: ifnull 141
      // 121: aload 11
      // 123: swap
      // 124: ifeq 144
      // 127: goto 131
      // 12a: checkcast net/minecraft/class_151
      // 12d: invokestatic org/rusherhack/client/impl/C_00F0.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 130: athrow
      // 131: invokestatic java/awt/Color.darker ()Ljava/awt/Color;
      // 134: invokestatic java/awt/Color.getRGB ()I
      // 137: goto 141
      // 13a: checkcast net/minecraft/class_151
      // 13d: invokestatic org/rusherhack/client/impl/C_00F0.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 140: athrow
      // 141: goto 147
      // 144: invokestatic java/awt/Color.getRGB ()I
      // 147: ldc2_w 0.30000001192092896
      // 14a: invokestatic org/rusherhack/core/utils/ColorUtils.interpolateColor (IID)I
      // 14d: dup_x1
      // 14e: istore 34
      // 150: checkcast org/rusherhack/client/impl/C_00F0
      // 153: iload 34
      // 155: putfield org/rusherhack/client/impl/C_00F0.Ӯ I
      // 158: istore 11
      // 15a: iload 14
      // 15c: aload 12
      // 15e: aload 0
      // 15f: aload 10
      // 161: dconst_0
      // 162: dup2
      // 163: aload 13
      // 165: invokestatic org/rusherhack/client/impl/C_00F0.getWidth ()D
      // 168: ldc2_w 12.0
      // 16b: iload 11
      // 16d: invokestatic org/rusherhack/client/api/render/IRenderer2D.drawRectangle (DDDDI)V
      // 170: aload 13
      // 172: invokestatic org/rusherhack/client/impl/C_00F0.getWidth ()D
      // 175: ldc2_w 2.0
      // 178: ddiv
      // 179: aload 12
      // 17b: aload 0
      // 17c: checkcast java/lang/String
      // 17f: invokestatic org/rusherhack/client/api/render/font/IFontRenderer.getStringWidth (Ljava/lang/String;)D
      // 182: ldc2_w 2.0
      // 185: ddiv
      // 186: dsub
      // 187: ldc2_w 2.0
      // 18a: bipush -1
      // 18b: bipush 1
      // 18c: dup
      // 18d: pop2
      // 18e: dstore 35
      // 190: dstore 37
      // 192: astore 39
      // 194: checkcast java/lang/String
      // 197: aload 39
      // 199: dload 37
      // 19b: dload 35
      // 19d: invokestatic org/rusherhack/client/api/render/font/IFontRenderer.drawString (Ljava/lang/String;DDI)D
      // 1a0: pop2
      // 1a1: ifeq 4f3
      // 1a4: aload 13
      // 1a6: dup
      // 1a7: dup2
      // 1a8: invokestatic org/rusherhack/client/impl/C_00F0.getHeight ()D
      // 1ab: dload 15
      // 1ad: dsub
      // 1ae: dstore 18
      // 1b0: invokestatic org/rusherhack/client/impl/C_00F0.Module_78B2C1 ()D
      // 1b3: dload 15
      // 1b5: dsub
      // 1b6: dstore 20
      // 1b8: checkcast org/rusherhack/client/impl/C_00F0
      // 1bb: getfield org/rusherhack/client/impl/C_00F0.Module_78B2C1 Lorg/rusherhack/client/api/utils/objects/Scrollbar;
      // 1be: invokestatic org/rusherhack/client/api/utils/objects/Scrollbar.update ()V
      // 1c1: checkcast org/rusherhack/client/impl/C_00F0
      // 1c4: getfield org/rusherhack/client/impl/C_00F0.Module_78B2C1 Lorg/rusherhack/client/api/utils/objects/Scrollbar;
      // 1c7: getstatic org/rusherhack/client/impl/Մ.Ӧ Lorg/rusherhack/core/setting/BooleanSetting;
      // 1ca: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1cd: checkcast java/lang/Boolean
      // 1d0: invokestatic java/lang/Boolean.booleanValue ()Z
      // 1d3: dconst_0
      // 1d4: dload 20
      // 1d6: dload 18
      // 1d8: dsub
      // 1d9: invokestatic org/rusherhack/client/api/utils/objects/Scrollbar.clamp (ZDD)V
      // 1dc: aload 10
      // 1de: aload 13
      // 1e0: dup
      // 1e1: dup_x1
      // 1e2: checkcast org/rusherhack/client/impl/C_00F0
      // 1e5: getfield org/rusherhack/client/impl/C_00F0.Module_78B2C1 Lorg/rusherhack/client/api/utils/objects/Scrollbar;
      // 1e8: invokestatic org/rusherhack/client/api/utils/objects/Scrollbar.getScrollOffset ()D
      // 1eb: dstore 22
      // 1ed: invokestatic org/rusherhack/client/api/ui/ElementBase.getX ()D
      // 1f0: ldc2_w 2.0
      // 1f3: dadd
      // 1f4: dstore 24
      // 1f6: invokestatic org/rusherhack/client/api/ui/ElementBase.getY ()D
      // 1f9: dload 15
      // 1fb: dadd
      // 1fc: dload 22
      // 1fe: dsub
      // 1ff: dstore 26
      // 201: dconst_0
      // 202: dload 15
      // 204: dconst_1
      // 205: dsub
      // 206: aload 13
      // 208: invokestatic org/rusherhack/client/impl/C_00F0.getWidth ()D
      // 20b: dload 18
      // 20d: aload 8
      // 20f: ifnull 260
      // 212: invokestatic org/rusherhack/client/api/render/IScissorable.scissorBox (DDDD)V
      // 215: dload 20
      // 217: dload 18
      // 219: ldc2_w 0.1
      // 21c: dadd
      // 21d: dcmpl
      // 21e: ifle 269
      // 221: goto 22b
      // 224: checkcast net/minecraft/class_151
      // 227: invokestatic org/rusherhack/client/impl/C_00F0.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 22a: athrow
      // 22b: aload 10
      // 22d: aload 13
      // 22f: invokestatic org/rusherhack/client/impl/C_00F0.getWidth ()D
      // 232: dconst_1
      // 233: dsub
      // 234: dload 15
      // 236: aload 13
      // 238: checkcast org/rusherhack/client/impl/C_00F0
      // 23b: getfield org/rusherhack/client/impl/C_00F0.Module_78B2C1 Lorg/rusherhack/client/api/utils/objects/Scrollbar;
      // 23e: dload 18
      // 240: dload 20
      // 242: invokestatic org/rusherhack/client/api/utils/objects/Scrollbar.getRenderOffset (DD)D
      // 245: dadd
      // 246: dconst_1
      // 247: aload 13
      // 249: checkcast org/rusherhack/client/impl/C_00F0
      // 24c: getfield org/rusherhack/client/impl/C_00F0.Module_78B2C1 Lorg/rusherhack/client/api/utils/objects/Scrollbar;
      // 24f: dload 18
      // 251: dload 20
      // 253: invokestatic org/rusherhack/client/api/utils/objects/Scrollbar.getRenderHeight (DD)D
      // 256: goto 260
      // 259: checkcast net/minecraft/class_151
      // 25c: invokestatic org/rusherhack/client/impl/C_00F0.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 25f: athrow
      // 260: getstatic java/awt/Color.WHITE Ljava/awt/Color;
      // 263: invokestatic java/awt/Color.getRGB ()I
      // 266: invokestatic org/rusherhack/client/api/render/IRenderer2D.drawRectangle (DDDDI)V
      // 269: aconst_null
      // 26a: astore 11
      // 26c: aload 9
      // 26e: invokestatic org/joml/Matrix3x2fStack.pushMatrix ()Lorg/joml/Matrix3x2fStack;
      // 271: aload 9
      // 273: fconst_2
      // 274: dload 15
      // 276: dload 22
      // 278: dsub
      // 279: d2f
      // 27a: invokestatic org/joml/Matrix3x2fStack.translate (FF)Lorg/joml/Matrix3x2f;
      // 27d: aload 13
      // 27f: invokestatic org/rusherhack/client/impl/C_00F0.Ձ ()Ljava/util/List;
      // 282: invokestatic java/util/List.iterator ()Ljava/util/Iterator;
      // 285: astore 12
      // 287: pop2
      // 288: aload 12
      // 28a: invokestatic java/util/Iterator.hasNext ()Z
      // 28d: ifeq 3e1
      // 290: aload 12
      // 292: invokestatic java/util/Iterator.next ()Ljava/lang/Object;
      // 295: checkcast org/rusherhack/client/impl/PanelItemBaseImpl
      // 298: astore 0
      // 299: bipush 3
      // 29a: bipush 3
      // 29b: ixor
      // 29c: bipush 1
      // 29d: dup
      // 29e: pop2
      // 29f: istore 14
      // 2a1: dload 26
      // 2a3: aload 0
      // 2a4: bipush 3
      // 2a5: bipush 5
      // 2a6: iand
      // 2a7: dup
      // 2a8: dup
      // 2a9: pop2
      // 2aa: invokestatic org/rusherhack/client/impl/PanelItemBaseImpl.getHeight (Z)D
      // 2ad: dadd
      // 2ae: aload 13
      // 2b0: invokestatic org/rusherhack/client/api/ui/ElementBase.getY ()D
      // 2b3: dload 15
      // 2b5: dadd
      // 2b6: dcmpg
      // 2b7: aload 8
      // 2b9: ifnull 4c6
      // 2bc: aload 8
      // 2be: ifnull 2f1
      // 2c1: goto 2cb
      // 2c4: checkcast net/minecraft/class_151
      // 2c7: invokestatic org/rusherhack/client/impl/C_00F0.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2ca: athrow
      // 2cb: ifge 2e0
      // 2ce: goto 2d8
      // 2d1: checkcast net/minecraft/class_151
      // 2d4: invokestatic org/rusherhack/client/impl/C_00F0.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2d7: athrow
      // 2d8: bipush 2
      // 2d9: bipush 3
      // 2da: ixor
      // 2db: dup
      // 2dc: dup
      // 2dd: pop2
      // 2de: istore 14
      // 2e0: dload 26
      // 2e2: aload 13
      // 2e4: invokestatic org/rusherhack/client/api/ui/ElementBase.getY ()D
      // 2e7: aload 13
      // 2e9: invokestatic org/rusherhack/client/impl/C_00F0.getHeight ()D
      // 2ec: dadd
      // 2ed: dload 15
      // 2ef: dadd
      // 2f0: dcmpl
      // 2f1: aload 8
      // 2f3: ifnull 324
      // 2f6: ifle 30b
      // 2f9: goto 303
      // 2fc: checkcast net/minecraft/class_151
      // 2ff: invokestatic org/rusherhack/client/impl/C_00F0.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 302: athrow
      // 303: bipush 5
      // 304: bipush 2
      // 305: ishr
      // 306: dup
      // 307: dup
      // 308: pop2
      // 309: istore 14
      // 30b: aload 0
      // 30c: dload 24
      // 30e: dload 26
      // 310: invokestatic org/rusherhack/client/impl/PanelItemBaseImpl.Rusherhack$84 (DD)V
      // 313: aload 8
      // 315: ifnull 3cb
      // 318: iload 14
      // 31a: goto 324
      // 31d: checkcast net/minecraft/class_151
      // 320: invokestatic org/rusherhack/client/impl/C_00F0.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 323: athrow
      // 324: ifne 3bd
      // 327: dload 2
      // 328: aload 0
      // 329: dup_x2
      // 32a: aload 1
      // 32b: dload 2
      // 32c: dload 4
      // 32e: dstore 40
      // 330: astore 42
      // 332: checkcast org/rusherhack/client/api/render/RenderContext
      // 335: aload 42
      // 337: dload 40
      // 339: invokestatic org/rusherhack/client/impl/PanelItemBaseImpl.render (Lorg/rusherhack/client/api/render/RenderContext;DD)V
      // 33c: dload 4
      // 33e: invokestatic org/rusherhack/client/impl/PanelItemBaseImpl.Render$4 (DD)Lorg/rusherhack/client/impl/PanelItemBaseImpl;
      // 341: dup
      // 342: astore 18
      // 344: aload 8
      // 346: ifnull 36f
      // 349: ifnull 36e
      // 34c: goto 356
      // 34f: checkcast net/minecraft/class_151
      // 352: invokestatic org/rusherhack/client/impl/C_00F0.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 355: athrow
      // 356: aload 13
      // 358: aload 18
      // 35a: astore 43
      // 35c: checkcast org/rusherhack/client/impl/C_00F0
      // 35f: aload 43
      // 361: putfield org/rusherhack/client/impl/C_00F0.Ġ Lorg/rusherhack/client/impl/PanelItemBaseImpl;
      // 364: goto 36e
      // 367: checkcast net/minecraft/class_151
      // 36a: invokestatic org/rusherhack/client/impl/C_00F0.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 36d: athrow
      // 36e: aload 0
      // 36f: aload 8
      // 371: ifnull 3be
      // 374: invokestatic org/rusherhack/client/impl/PanelItemBaseImpl.RusherhackImpl25 ()Z
      // 377: ifeq 3bd
      // 37a: goto 384
      // 37d: checkcast net/minecraft/class_151
      // 380: invokestatic org/rusherhack/client/impl/C_00F0.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 383: athrow
      // 384: aload 0
      // 385: aload 8
      // 387: ifnull 3be
      // 38a: goto 394
      // 38d: checkcast net/minecraft/class_151
      // 390: invokestatic org/rusherhack/client/impl/C_00F0.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 393: athrow
      // 394: dload 2
      // 395: dload 4
      // 397: bipush 4
      // 398: bipush 5
      // 399: ixor
      // 39a: dup
      // 39b: dup
      // 39c: pop2
      // 39d: invokestatic org/rusherhack/client/impl/PanelItemBaseImpl.isHovered (DDZ)Z
      // 3a0: ifeq 3bd
      // 3a3: goto 3ad
      // 3a6: checkcast net/minecraft/class_151
      // 3a9: invokestatic org/rusherhack/client/impl/C_00F0.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3ac: athrow
      // 3ad: aload 0
      // 3ae: astore 11
      // 3b0: aload 13
      // 3b2: aload 0
      // 3b3: astore 44
      // 3b5: checkcast org/rusherhack/client/impl/C_00F0
      // 3b8: aload 44
      // 3ba: putfield org/rusherhack/client/impl/C_00F0.Й Lorg/rusherhack/client/impl/PanelItemBaseImpl;
      // 3bd: aload 0
      // 3be: bipush 3
      // 3bf: bipush 5
      // 3c0: iand
      // 3c1: dup
      // 3c2: dup
      // 3c3: pop2
      // 3c4: invokestatic org/rusherhack/client/impl/PanelItemBaseImpl.getHeight (Z)D
      // 3c7: dconst_1
      // 3c8: dadd
      // 3c9: dstore 18
      // 3cb: aload 12
      // 3cd: aload 9
      // 3cf: fconst_0
      // 3d0: dload 18
      // 3d2: d2f
      // 3d3: invokestatic org/joml/Matrix3x2fStack.translate (FF)Lorg/joml/Matrix3x2f;
      // 3d6: dload 26
      // 3d8: dload 18
      // 3da: dadd
      // 3db: dstore 26
      // 3dd: pop
      // 3de: goto 28a
      // 3e1: aload 9
      // 3e3: invokestatic org/joml/Matrix3x2fStack.popMatrix ()Lorg/joml/Matrix3x2fStack;
      // 3e6: aload 10
      // 3e8: invokestatic org/rusherhack/client/api/render/IScissorable.popScissorBox ()V
      // 3eb: pop
      // 3ec: aload 11
      // 3ee: aload 13
      // 3f0: checkcast org/rusherhack/client/impl/C_00F0
      // 3f3: getfield org/rusherhack/client/impl/C_00F0.Rusherhack$90 Lorg/rusherhack/client/impl/PanelItemBaseImpl;
      // 3f6: if_acmpeq 40e
      // 3f9: aload 13
      // 3fb: checkcast org/rusherhack/client/impl/C_00F0
      // 3fe: getfield org/rusherhack/client/impl/C_00F0.C_04B6 Lorg/rusherhack/core/utils/Timer;
      // 401: invokestatic org/rusherhack/core/utils/Timer.reset ()V
      // 404: goto 40e
      // 407: checkcast net/minecraft/class_151
      // 40a: invokestatic org/rusherhack/client/impl/C_00F0.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 40d: athrow
      // 40e: aload 13
      // 410: dup
      // 411: checkcast org/rusherhack/client/impl/C_00F0
      // 414: getfield org/rusherhack/client/impl/C_00F0.Module_425F2B I
      // 417: aload 11
      // 419: ifnull 441
      // 41c: new java/awt/Color
      // 41f: dup
      // 420: fconst_0
      // 421: dup
      // 422: dup_x1
      // 423: getstatic org/rusherhack/client/impl/Մ.EventCancellableImpl16 Lorg/rusherhack/core/setting/NumberSetting;
      // 426: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 429: checkcast java/lang/Float
      // 42c: invokestatic java/lang/Float.floatValue ()F
      // 42f: invokespecial java/awt/Color.<init> (FFFF)V
      // 432: invokestatic java/awt/Color.getRGB ()I
      // 435: aload 13
      // 437: goto 456
      // 43a: checkcast net/minecraft/class_151
      // 43d: invokestatic org/rusherhack/client/impl/C_00F0.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 440: athrow
      // 441: getstatic java/awt/Color.BLACK Ljava/awt/Color;
      // 444: ldc_w 0.01
      // 447: fstore 45
      // 449: checkcast java/awt/Color
      // 44c: fload 45
      // 44e: invokestatic org/rusherhack/core/utils/ColorUtils.transparency (Ljava/awt/Color;F)Ljava/awt/Color;
      // 451: invokestatic java/awt/Color.getRGB ()I
      // 454: aload 13
      // 456: checkcast org/rusherhack/client/impl/C_00F0
      // 459: getfield org/rusherhack/client/impl/C_00F0.C_04B6 Lorg/rusherhack/core/utils/Timer;
      // 45c: invokestatic org/rusherhack/core/utils/Timer.getTime ()J
      // 45f: l2f
      // 460: ldc_w 500.0
      // 463: fdiv
      // 464: fconst_1
      // 465: invokestatic java/lang/Math.min (FF)F
      // 468: f2d
      // 469: invokestatic org/rusherhack/core/utils/ColorUtils.interpolateColor (IID)I
      // 46c: istore 46
      // 46e: checkcast org/rusherhack/client/impl/C_00F0
      // 471: iload 46
      // 473: putfield org/rusherhack/client/impl/C_00F0.Module_425F2B I
      // 476: aload 13
      // 478: aload 8
      // 47a: ifnull 4e7
      // 47d: checkcast org/rusherhack/client/impl/C_00F0
      // 480: getfield org/rusherhack/client/impl/C_00F0.Й Lorg/rusherhack/client/impl/PanelItemBaseImpl;
      // 483: ifnull 4e5
      // 486: goto 490
      // 489: checkcast net/minecraft/class_151
      // 48c: invokestatic org/rusherhack/client/impl/C_00F0.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 48f: athrow
      // 490: aload 11
      // 492: ifnonnull 4c9
      // 495: goto 49f
      // 498: checkcast net/minecraft/class_151
      // 49b: invokestatic org/rusherhack/client/impl/C_00F0.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 49e: athrow
      // 49f: aload 13
      // 4a1: aload 8
      // 4a3: ifnull 4e7
      // 4a6: goto 4b0
      // 4a9: checkcast net/minecraft/class_151
      // 4ac: invokestatic org/rusherhack/client/impl/C_00F0.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4af: athrow
      // 4b0: checkcast org/rusherhack/client/impl/C_00F0
      // 4b3: getfield org/rusherhack/client/impl/C_00F0.C_04B6 Lorg/rusherhack/core/utils/Timer;
      // 4b6: ldc2_w 500.0
      // 4b9: invokestatic org/rusherhack/core/utils/Timer.passed (D)Z
      // 4bc: goto 4c6
      // 4bf: checkcast net/minecraft/class_151
      // 4c2: invokestatic org/rusherhack/client/impl/C_00F0.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4c5: athrow
      // 4c6: ifne 4e5
      // 4c9: aload 13
      // 4cb: bipush 3
      // 4cc: bipush 5
      // 4cd: iand
      // 4ce: dup
      // 4cf: dup
      // 4d0: pop2
      // 4d1: istore 47
      // 4d3: checkcast org/rusherhack/client/impl/C_00F0
      // 4d6: iload 47
      // 4d8: putfield org/rusherhack/client/impl/C_00F0.Ι Z
      // 4db: goto 4e5
      // 4de: checkcast net/minecraft/class_151
      // 4e1: invokestatic org/rusherhack/client/impl/C_00F0.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4e4: athrow
      // 4e5: aload 13
      // 4e7: aload 11
      // 4e9: astore 48
      // 4eb: checkcast org/rusherhack/client/impl/C_00F0
      // 4ee: aload 48
      // 4f0: putfield org/rusherhack/client/impl/C_00F0.Rusherhack$90 Lorg/rusherhack/client/impl/PanelItemBaseImpl;
      // 4f3: aload 8
      // 4f5: ifnonnull 517
      // 4f8: invokestatic org/rusherhack/core/setting/Setting.ResizeableWindowImpl3 ()Z
      // 4fb: ifeq 513
      // 4fe: goto 508
      // 501: checkcast net/minecraft/class_151
      // 504: invokestatic org/rusherhack/client/impl/C_00F0.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 507: athrow
      // 508: bipush 0
      // 509: goto 514
      // 50c: checkcast net/minecraft/class_151
      // 50f: invokestatic org/rusherhack/client/impl/C_00F0.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 512: athrow
      // 513: bipush 1
      // 514: invokestatic org/rusherhack/core/setting/Setting.Ǭ (Z)V
      // 517: return
   }

   @Override
   public boolean mouseClicked(double var1, double var3, int var5) {
      String[] var8 = ModuleCommand$4();
      C_00F0 var9 = this;
      if (var8 != null && ė((double)var1, var3)) {
         int var10001 = var5;
         if (var8 != null) {
            if (var5 == 0) {
               var10001 = 3 & 5;
               int var15 = 2 ^ 3;
               var9.Rusherhack$57 = (var15 != 0);
               double var16 = var9 - ElementBase.getX();
               ((C_00F0)var1).BooleanSetting$8 = var16;
               double var18 = var9 - ElementBase.getY();
               var9.C_01F9 = var18;
               boolean var28 = true;
               return (boolean)var3;
            }

            var10001 = var5;
         }

         int var10002 = 5 >> 2;
         int var10004 = 5 >> 2;
         if (var8 == null) {
            return (var10004 != 0);
         }

         if (var10001 == var10002) {
            int var23;
            label75: {
               var23 = Ц();
               if (var8 != null) {
                  if (var23 == 0) {
                     var23 = 4 ^ 5;
                     int var26 = 4 ^ 5;
                     break label75;
                  }

                  var23 = 0;
               }

               boolean var25 = true;
            }

            int var27;
            label69: {
               Module_C30314((var23 != 0));
               var27 = Ц();
               if (var8 != null) {
                  if (var27 == 0) {
                     var27 = 4 ^ 5;
                     int var30 = 4 ^ 5;
                     break label69;
                  }

                  var27 = 0;
               }

               boolean var29 = true;
            }

            Animation.setDirection((var27 != 0));
            Animation.play();
            int var10008 = 5 >> 2;
            return (5 >> 2 != 0);
         }
      } else {
         Ձ();
         Iterator var20 = List.iterator();

         label101:
         while (true) {
            Iterator var10003 = Iterator.hasNext();

            int var24;
            do {
               if (var10003 == false) {
                  break label101;
               }

               var10003 = var20;
               PanelItemBaseImpl var10 = (PanelItemBaseImpl)Iterator.next();
               PanelItemBaseImpl var10005 = PanelItemBaseImpl.Ļ();
               if (var8 == null) {
                  return (boolean)var10005;
               }

               if (var8 != null) {
                  if (var10005 != 0) {
                     continue label101;
                  }

                  var10005 = var10;
                  PanelItemBaseImpl.mouseClicked((double)var1, var3, var5);
               }

               if (var10005 == 0) {
                  continue label101;
               }

               var24 = 4 ^ 5;
               int var10007 = 4 ^ 5;
            } while (var8 == null);

            return (var24 != 0);
         }
      }

      boolean var22 = false;
      return true;
   }

   @Override
   public double getWidth() {
      return 94.0;
   }

   public int ResizeableWindowImpl() {
      return this.Module_425F2B;
   }

   @Override
   public double getHeight() {
      Integer var10001 = (Integer)Setting.getValue();
      double var10002 = Integer.intValue();
      return Math.min((double)this, Module_78B2C1());
   }

   @Override
   public boolean deserialize(JsonElement var1) {
      String[] var4 = ModuleCommand$4();
      JsonElement var6 = var1;
      C_00F0 var8 = this;
      boolean var5;
      boolean var9 = var5 = var8.deserialize(var6);
      if (var4 != null) {
         if (var9) {
            var9 = var6 instanceof JsonObject;
            if (var4 == null) {
               return var9;
            }

            if (var9) {
               JsonObject var7;
               JsonObject var11 = var7 = (JsonObject)var6;
               boolean var10001 = JsonObject.has(PlayerMessage.$("\u00071\r/\r%"));
               if (var4 == null) {
                  return (boolean)var11;
               }

               if (var10001) {
                  JsonObject.get(BindManagerBase.$("-\u000b'\u0015'\u001f"));
                  Module_C30314(JsonElement.getAsBoolean());
               }
            }
         }

         var9 = var5;
      }

      return var9;
   }

   @Override
   public boolean isHovered(double var1, double var3) {
      double var11 = var3;
      double var13 = var1;
      return ElementHandlerBase.isElementHovered(this, var13, var11);
   }

   @Override
   public void sort() {
      List.sort(Comparator.comparing(var0 -> {
         String[] var3 = ModuleCommand$4();
         if (var0 instanceof C_0515) {
            C_0515.Y();
            return INamed.getDisplayName();
         } else {
            return null;
         }
      }));
   }

   @Override
   public boolean isDragging() {
      return this.Rusherhack$57;
   }

   static {
      long var31 = c ^ 53708820149496L;
      String[] var10000 = new String[4];
      Ћ(var10000);
      Cipher var12;
      Cipher var33 = var12 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var31 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var13 = 1; var13 < 8; var13++) {
         var10003[var13] = (byte)(var31 << var13 * 8 >>> 56);
      }

      var33.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var11 = new long[2];
      int var15 = 0;
      String var16 = "³\u0017z\r+IRÖiºÀí\r+\u0006\u008a";
      int var17 = "³\u0017z\r+IRÖiºÀí\r+\u0006\u008a".length();
      int var14 = 0;

      do {
         int var10001 = var14;
         var14 += 8;
         int var18 = (int)var16.substring(var10001, var14).getBytes("ISO-8859-1");
         var10001 = var15++;
         long var19 = (((Object[])var18)[0] & 255L) << 56 | (((Object[])var18)[1] & 255L) << 48 | (((Object[])var18)[2] & 255L) << 40 | (((Object[])var18)[3] & 255L) << 32 | (((Object[])var18)[4] & 255L) << 24 | (((Object[])var18)[5] & 255L) << 16 | (((Object[])var18)[6] & 255L) << 8 | ((Object[])var18)[7] & 255L;
         int var21 = (int)var12.doFinal(new byte[]{(byte)(var19 >>> 56), (byte)(var19 >>> 48), (byte)(var19 >>> 40), (byte)(var19 >>> 32), (byte)(var19 >>> 24), (byte)(var19 >>> 16), (byte)(var19 >>> 8), (byte)var19});
         long var10004 = (((Object[])var21)[0] & 255L) << 56 | (((Object[])var21)[1] & 255L) << 48 | (((Object[])var21)[2] & 255L) << 40 | (((Object[])var21)[3] & 255L) << 32 | (((Object[])var21)[4] & 255L) << 24 | (((Object[])var21)[5] & 255L) << 16 | (((Object[])var21)[6] & 255L) << 8 | ((Object[])var21)[7] & 255L;
         int var39 = -1;
         var11[var10001] = var10004;
      } while (var14 < var17);

      Ŗ = (int)var11[0];
      C_00F5 = (int)var11[1];
      p = new HashMap(13);
      Cipher var0;
      Cipher var34 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)(var31 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var31 << var1 * 8 >>> 56);
      }

      var34.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[2];
      int var3 = 0;
      String var4 = "=#\u0097®\u0082>Oj\u0017\u0005¡!/\u0094~Õ";
      int var5 = "=#\u0097®\u0082>Oj\u0017\u0005¡!/\u0094~Õ".length();
      int var2 = 0;

      do {
         int var36 = var2;
         var2 += 8;
         int var7 = (int)var4.substring(var36, var2).getBytes("ISO-8859-1");
         var36 = var3++;
         long var8 = (((Object[])var7)[0] & 255L) << 56 | (((Object[])var7)[1] & 255L) << 48 | (((Object[])var7)[2] & 255L) << 40 | (((Object[])var7)[3] & 255L) << 32 | (((Object[])var7)[4] & 255L) << 24 | (((Object[])var7)[5] & 255L) << 16 | (((Object[])var7)[6] & 255L) << 8 | ((Object[])var7)[7] & 255L;
         int var10 = (int)var0.doFinal(new byte[]{(byte)(var8 >>> 56), (byte)(var8 >>> 48), (byte)(var8 >>> 40), (byte)(var8 >>> 32), (byte)(var8 >>> 24), (byte)(var8 >>> 16), (byte)(var8 >>> 8), (byte)var8});
         long var42 = (((Object[])var10)[0] & 255L) << 56 | (((Object[])var10)[1] & 255L) << 48 | (((Object[])var10)[2] & 255L) << 40 | (((Object[])var10)[3] & 255L) << 32 | (((Object[])var10)[4] & 255L) << 24 | (((Object[])var10)[5] & 255L) << 16 | (((Object[])var10)[6] & 255L) << 8 | ((Object[])var10)[7] & 255L;
         int var41 = -1;
         var6[var36] = var42;
      } while (var2 < var5);

      n = var6;
      o = new Long[2];
      C_0455 = new Color(0.0F, 0.0F, 0.0F, 0.5F);
   }

   @Override
   public void mouseReleased(double var1, double var3, int var5) {
      C_00F0 var8 = this;
      if (var5 == 0) {
         int var10001 = 5 >> 3;
         boolean var10003 = true;
         int var13 = var10001;
         var8.Rusherhack$57 = (var13 != 0);
      }

      Ձ();
      Iterator var14 = List.iterator();

      while (Iterator.hasNext()) {
         PanelItemBaseImpl var10004 = (PanelItemBaseImpl)Iterator.next();
         PanelItemBaseImpl.mouseReleased(var1, var3, var5);
      }
   }

   public C_00F0(PanelHandlerBase<C_00F0> var1, String var2) {
      String var22 = var2;
      C_00F0 var23 = this;
      ModuleCommand$4();
      int var10003 = 2 & 5;
      Object var10011 = 5 >> 3;
      int var10013 = 3 ^ 3;
      double var10019 = (double)(3 & 4);
      int var10021 = 2 ^ 3;
      this(var1, var22);
      (new Animation(Easing.BEZIER_CURVE, 300L)).AbstractCommand$5 = Animation.play();
      Scrollbar var10024 = new Scrollbar();
      new Animation(Animation.play());
      var10024.Module_78B2C1 = var10024;
      boolean var10025 = true;
      C_00F0 var10 = var23;
      var23.TextHudElementImpl = (boolean)var10;
      boolean var10023 = true;
      int var11 = var10021;
      var23.Rusherhack$57 = (var11 != 0);
      double var12 = var10019;
      var23.BooleanSetting$8 = var12;
      double var14 = 0.0;
      var23.C_01F9 = var14;
      boolean var10017 = true;
      double var16 = 0.0;
      var23.Ӯ = (int)var16;
      boolean var10015 = true;
      int var17 = var10013;
      var23.Module_425F2B = var17;
      Object var18 = var10011;
      var23.Ġ = (PanelItemBaseImpl)var18;
      Object var19 = null;
      var23.Rusherhack$90 = (PanelItemBaseImpl)var19;
      Object var20 = null;
      var23.Й = (PanelItemBaseImpl)var20;
      boolean var10007 = true;
      Object var21 = null;
      var23.Ι = (boolean)var21;
      var10003.C_04B6 = new Timer();
   }

   public List<PanelItemBaseImpl> Ձ() {
      C_00F0 var3 = this;
      ArrayList var4 = new ArrayList(var3.items);
      List.removeIf(var0 -> {
         String[] var3x = ModuleCommand$4();
         if (!IPanelItem.isVisible()) {
            int var4x = 5 >> 2;
            return (5 >> 2 != 0);
         } else {
            boolean var10003 = true;
            return false;
         }
      });
      return var4;
   }

   private double Module_78B2C1() {
      String[] var3;
      double var4;
      C_00F0 var6;
      var6 = this;
      String[] var10000 = ModuleCommand$4();
      var4 = 0.0;
      var3 = var10000;
      label38:
      if (var3 != null) {
         if (!Ц()) {
            if (var3 == null) {
               break label38;
            }

            if (!Animation.isPlaying()) {
               return 12.0 + var4;
            }
         }

         var4 += 3.0;
      }

      Ձ();
      Iterator var8 = List.iterator();

      do {
         if (!Iterator.hasNext()) {
            if (Animation.isPlaying()) {
               var4 = var6.AbstractCommand$5 * Animation.get();
            }
            break;
         }

         PanelItemBaseImpl var7 = (PanelItemBaseImpl)Iterator.next();
         int var10008 = 3 >> 1;
         var4 = var7 + (PanelItemBaseImpl.getHeight((3 >> 1 != 0)) + 1.0);
      } while (var3 != null);

      return 12.0 + var4;
   }

   @Override
   public boolean mouseScrolled(double var1, double var3, double var5) {
      String[] var9 = ModuleCommand$4();
      if (isHovered(var1, var3)) {
         int var10001 = 3 & 5;
         Scrollbar var10002 = this.Module_78B2C1;
         Scrollbar.scroll(-var5 * 20.0);
         boolean var10004 = true;
         return (boolean)var10002;
      } else {
         boolean var10003 = true;
         return false;
      }
   }

   @Override
   public void mouseMoved(double var1, double var3) {
      if (isDragging()) {
         ElementBase.setX(Թ(var1 - this.BooleanSetting$8));
         ElementBase.setY(Թ(this - this.C_01F9));
      }
   }

   @Override
   public boolean charTyped(char var1) {
      ModuleCommand$4();
      List var10002 = Ձ();
      Iterator var7 = List.iterator();
      List var4 = var10002;

      label41:
      while (true) {
         Iterator var10003 = Iterator.hasNext();

         while (var10003 != false) {
            var10003 = var7;
            PanelItemBaseImpl var6 = (PanelItemBaseImpl)Iterator.next();
            PanelItemBaseImpl var10005 = PanelItemBaseImpl.Ļ();
            if (var4 == null) {
               return (boolean)var10005;
            }

            if (var4 != null) {
               if (var10005 != false) {
                  continue label41;
               }

               var10005 = var6;
               PanelItemBaseImpl.charTyped(var1);
            }

            if (var10005 == false) {
               continue label41;
            }

            int var9 = 2 ^ 3;
            int var10007 = 2 ^ 3;
            if (var4 != null) {
               return (var9 != 0);
            }
         }

         boolean var8 = false;
         return true;
      }
   }

   public PanelItemBaseImpl ƿ() {
      return this.Й;
   }

   public PanelItemBaseImpl V() {
      return this.Ġ;
   }

   @Override
   public IPanelItem createFeatureItem(IFeature var1) {
      IFeature var2 = var1;
      return GlobalsImpl15(var2);
   }

   public Scrollbar C_022A() {
      return this.Module_78B2C1;
   }

   public void Module_C30314(boolean var1) {
      String[] var4 = ModuleCommand$4();
      boolean var10 = var1;
      C_00F0 var11 = this;
      if (var11.TextHudElementImpl != var10) {
         boolean var9 = var10;
         var11.TextHudElementImpl = var9;
         int var10001;
         if (!var11.TextHudElementImpl) {
            var10001 = 3 & 5;
            int var10003 = 3 & 5;
         } else {
            var10001 = 0;
            boolean var12 = true;
         }

         Animation.setDirection((var10001 != 0));
         Animation.play();
      }
   }

   public PanelItemBaseImpl GlobalsImpl15(IFeature var1) {
      String[] var4 = ModuleCommand$4();
      IFeature var6 = var1;
      C_00F0 var8 = this;
      if (var6 instanceof Module var5) {
         return new RusherhackImpl23(var8, var5);
      } else {
         return var6 instanceof HudElement var7 ? new t(var8, var7) : null;
      }
   }

   private double Թ(double var1) {
      String[] var5 = ModuleCommand$4();
      float var7;
      return (var7 = ElementHandlerBase.getScale()) <= 0.0F ? var1 : (float)Math.round(var1 * var7) / var7;
   }

   public boolean Ӄ() {
      return this.Ι;
   }

   @Override
   public JsonElement serialize() {
      String[] var3 = ModuleCommand$4();
      C_00F0 var4 = this;
      JsonElement var10;
      JsonElement var10000 = var10 = var4.serialize();
      if (var3 != null) {
         if (var10000 instanceof JsonObject) {
            BindManagerBase.$("-\u000b'\u0015'\u001f");
            Boolean var9 = Ц();
            JsonObject.addProperty((String)var4, var9);
         }

         var10000 = var10;
      }

      return var10000;
   }

   private boolean ė(double var1, double var3) {
      String[] var7 = ModuleCommand$4();
      C_00F0 var8 = this;
      int var10001;
      if (var8 >= ElementBase.getX()) {
         var10001 = 3 >> 1;
         int var10003 = 3 >> 1;
      } else {
         var10001 = 0;
         boolean var12 = true;
      }

      int var9 = var10001;
      int var13;
      if (ElementBase.getX() <= var8 + getWidth()) {
         var13 = 2 ^ 3;
         int var10005 = 2 ^ 3;
      } else {
         var13 = 0;
         boolean var14 = true;
      }

      int var10 = var13;
      int var10004;
      if (var8 >= ElementBase.getY()) {
         var10004 = 3 & 5;
         int var10006 = 3 & 5;
      } else {
         var10004 = 0;
         boolean var16 = true;
      }

      int var2 = var10004;
      int var15;
      if (var8 <= ElementBase.getY() + 12.0) {
         var15 = 4 ^ 5;
         int var10007 = 4 ^ 5;
      } else {
         var15 = 0;
         boolean var17 = true;
      }

      int var11 = var15;
      if (var9 != 0 && var10 != 0 && var2 != 0 && var11 != 0) {
         int var19 = 5 >> 2;
         return (5 >> 2 != 0);
      } else {
         boolean var18 = true;
         return false;
      }
   }

   public static void Ћ(String[] var0) {
      ɳ = var0;
   }

   public static String[] ModuleCommand$4() {
      return ɳ;
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static String b(byte[] var0) {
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
