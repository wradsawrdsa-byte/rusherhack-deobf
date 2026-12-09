package org.rusherhack.client.impl;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.client.api.ui.panel.IPanelItem;
import org.rusherhack.client.api.ui.panel.PanelBase;
import org.rusherhack.client.api.ui.panel.PanelItemBase;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.animation.Easing;
import org.rusherhack.core.interfaces.IHoverable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.core.utils.Version;

public abstract class PanelItemBaseImpl extends PanelItemBase<PanelItemBaseImpl> {
   private final Animation М;
   public static final Color Module_BFD738;
   public static final int B;
   private double Ē;
   private double Module_0CA42A;
   private boolean Ց;
   public static final Color C_0104;
   private static final long e = 45907649979400L;
   private static final long s;

   @Override
   public void render(RenderContext var1, double var2, double var4) {
      label40: {
         String[] var8 = C_00F0.ModuleCommand$4();
         var16 = var1;
         PanelItemBaseImpl var17 = this;
         PanelItemBaseImpl var10001 = Module_C30314();
         if (var8 != null) {
            if (var10001 == false) {
               return;
            }

            var10001 = var17;
            PanelItemBase.getPanel();
            Ǳ(PanelBase.getFontRenderer());
            if (var8 == null) {
               break label40;
            }
         }

         if (var10001 == false && var8 != null && !Animation.isPlaying()) {
            return;
         }
      }

      double var13 = var4;
      double var15 = var2;
      Ҫ(var16, var15, var13);
   }

   @Override
   public double getHeight(boolean var1) {
      Object var8 = var1;
      PanelItemBaseImpl var10 = this;
      String[] var11 = C_00F0.ModuleCommand$4();
      double var5 = 0.0;
      String[] var4 = var11;
      var11 = (String[])var8;
      if (var4 != null) {
         if (var8 == 0) {
            return 12.0 + var5;
         }

         var11 = var10.Ց;
      }

      label65: {
         label55:
         if (var4 != null) {
            if (var11 == 0) {
               var11 = var10.М;
               boolean var10001 = Animation.isPlaying();
               if (var4 == null) {
                  break label55;
               }

               if (!var10001) {
                  return 12.0 + var5;
               }
            }

            var11 = var10;
            if (var4 == null) {
               break label65;
            }

            Module_C30314();
         }

         if (var11 == 0) {
            return 12.0 + var5;
         }

         var5++;
      }

      c();
      Iterator var9 = List.iterator();

      do {
         if (!Iterator.hasNext()) {
            if (Animation.isPlaying()) {
               var5 = var10.М * Animation.get();
            }
            break;
         }

         IPanelItem var7 = (IPanelItem)Iterator.next();
         int var10008 = 2 ^ 3;
         var5 = var7 + (IPanelItem.getHeight(true ^ true) + 1.0);
      } while (var4 != null);

      return 12.0 + var5;
   }

   static {
      long var19 = e ^ 7857936509186L;
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var19 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var19 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = 653011538450241636L;
      int var4 = (int)var0.doFinal(new byte[]{(byte)(var2 >>> 56), (byte)(var2 >>> 48), (byte)(var2 >>> 40), (byte)(var2 >>> 32), (byte)(var2 >>> 24), (byte)(var2 >>> 16), (byte)(var2 >>> 8), (byte)var2});
      long var26 = (((Object[])var4)[0] & 255L) << 56 | (((Object[])var4)[1] & 255L) << 48 | (((Object[])var4)[2] & 255L) << 40 | (((Object[])var4)[3] & 255L) << 32 | (((Object[])var4)[4] & 255L) << 24 | (((Object[])var4)[5] & 255L) << 16 | (((Object[])var4)[6] & 255L) << 8 | ((Object[])var4)[7] & 255L;
      int var10001 = -1;
      s = var26;
      boolean var27 = true;
      int var25 = 50;
      C_0104 = ColorUtils.transparency(Color.BLACK, var25);
      int var10005 = 4 ^ 5;
      Module_BFD738 = new Color(1677721600, true ^ true);
   }

   public double ü() {
      return this.Module_0CA42A;
   }

   public void Ҫ(RenderContext param1, double param2, double param4) {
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
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:47)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:327)
      //
      // Bytecode:
      // 000: aload 0
      // 001: astore 11
      // 003: aload 1
      // 004: invokestatic org/rusherhack/client/api/render/RenderContext.pose ()Lorg/joml/Matrix3x2fStack;
      // 007: astore 9
      // 009: invokestatic org/rusherhack/client/impl/C_00F0.ModuleCommand$4 ()[Ljava/lang/String;
      // 00c: aload 11
      // 00e: dup
      // 00f: dup2
      // 010: invokestatic org/rusherhack/client/api/ui/panel/PanelItemBase.getPanel ()Lorg/rusherhack/client/api/ui/panel/PanelBase;
      // 013: invokestatic org/rusherhack/client/api/ui/panel/PanelBase.getRenderer ()Lorg/rusherhack/client/api/render/IRenderer2D;
      // 016: astore 10
      // 018: ldc 13.0
      // 01a: fstore 0
      // 01b: checkcast org/rusherhack/client/impl/PanelItemBaseImpl
      // 01e: getfield org/rusherhack/client/impl/PanelItemBaseImpl.Ē D
      // 021: ldc2_w 2.0
      // 024: dadd
      // 025: dstore 12
      // 027: checkcast org/rusherhack/client/impl/PanelItemBaseImpl
      // 02a: getfield org/rusherhack/client/impl/PanelItemBaseImpl.Module_0CA42A D
      // 02d: fload 0
      // 02e: f2d
      // 02f: dadd
      // 030: dstore 14
      // 032: bipush 3
      // 033: bipush 5
      // 034: iand
      // 035: dup
      // 036: dup
      // 037: pop2
      // 038: invokestatic org/rusherhack/client/impl/PanelItemBaseImpl.getHeight (Z)D
      // 03b: fload 0
      // 03c: f2d
      // 03d: dsub
      // 03e: dconst_1
      // 03f: dadd
      // 040: dstore 16
      // 042: aload 9
      // 044: dconst_0
      // 045: aload 10
      // 047: dup_x2
      // 048: dconst_0
      // 049: fload 0
      // 04a: fconst_1
      // 04b: fsub
      // 04c: f2d
      // 04d: aload 11
      // 04f: invokestatic org/rusherhack/client/impl/PanelItemBaseImpl.getWidth ()D
      // 052: dload 16
      // 054: invokestatic org/rusherhack/client/api/render/IScissorable.scissorBox (DDDD)V
      // 057: fload 0
      // 058: fconst_1
      // 059: fsub
      // 05a: f2d
      // 05b: aload 11
      // 05d: invokestatic org/rusherhack/client/impl/PanelItemBaseImpl.getWidth ()D
      // 060: dload 16
      // 062: ldc 855638016
      // 064: invokestatic org/rusherhack/client/api/render/IRenderer2D.drawRectangle (DDDDI)V
      // 067: invokestatic org/joml/Matrix3x2fStack.pushMatrix ()Lorg/joml/Matrix3x2fStack;
      // 06a: aload 9
      // 06c: fconst_2
      // 06d: fload 0
      // 06e: invokestatic org/joml/Matrix3x2fStack.translate (FF)Lorg/joml/Matrix3x2f;
      // 071: aload 11
      // 073: invokestatic org/rusherhack/client/impl/PanelItemBaseImpl.c ()Ljava/util/List;
      // 076: invokestatic java/util/List.iterator ()Ljava/util/Iterator;
      // 079: astore 16
      // 07b: pop2
      // 07c: astore 8
      // 07e: aload 16
      // 080: invokestatic java/util/Iterator.hasNext ()Z
      // 083: ifeq 173
      // 086: aload 16
      // 088: invokestatic java/util/Iterator.next ()Ljava/lang/Object;
      // 08b: checkcast org/rusherhack/client/impl/PanelItemBaseImpl
      // 08e: astore 17
      // 090: bipush 2
      // 091: bipush 5
      // 092: iand
      // 093: bipush 1
      // 094: dup
      // 095: pop2
      // 096: istore 18
      // 098: aload 8
      // 09a: ifnull 17e
      // 09d: dload 14
      // 09f: aload 17
      // 0a1: bipush 3
      // 0a2: bipush 5
      // 0a3: iand
      // 0a4: dup
      // 0a5: dup
      // 0a6: pop2
      // 0a7: invokestatic org/rusherhack/client/impl/PanelItemBaseImpl.getHeight (Z)D
      // 0aa: dadd
      // 0ab: aload 11
      // 0ad: invokestatic org/rusherhack/client/api/ui/panel/PanelItemBase.getPanel ()Lorg/rusherhack/client/api/ui/panel/PanelBase;
      // 0b0: invokestatic org/rusherhack/client/api/ui/ElementBase.getY ()D
      // 0b3: fload 0
      // 0b4: f2d
      // 0b5: dadd
      // 0b6: dcmpg
      // 0b7: aload 8
      // 0b9: ifnull 0f2
      // 0bc: goto 0c6
      // 0bf: checkcast net/minecraft/class_151
      // 0c2: invokestatic org/rusherhack/client/impl/PanelItemBaseImpl.g (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c5: athrow
      // 0c6: ifge 0db
      // 0c9: goto 0d3
      // 0cc: checkcast net/minecraft/class_151
      // 0cf: invokestatic org/rusherhack/client/impl/PanelItemBaseImpl.g (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d2: athrow
      // 0d3: bipush 4
      // 0d4: bipush 5
      // 0d5: ixor
      // 0d6: dup
      // 0d7: dup
      // 0d8: pop2
      // 0d9: istore 18
      // 0db: dload 14
      // 0dd: aload 11
      // 0df: invokestatic org/rusherhack/client/api/ui/panel/PanelItemBase.getPanel ()Lorg/rusherhack/client/api/ui/panel/PanelBase;
      // 0e2: invokestatic org/rusherhack/client/api/ui/ElementBase.getY ()D
      // 0e5: aload 11
      // 0e7: invokestatic org/rusherhack/client/api/ui/panel/PanelItemBase.getPanel ()Lorg/rusherhack/client/api/ui/panel/PanelBase;
      // 0ea: invokestatic org/rusherhack/client/api/ui/ElementBase.getHeight ()D
      // 0ed: dadd
      // 0ee: fload 0
      // 0ef: f2d
      // 0f0: dadd
      // 0f1: dcmpl
      // 0f2: aload 8
      // 0f4: ifnull 126
      // 0f7: ifle 10c
      // 0fa: goto 104
      // 0fd: checkcast net/minecraft/class_151
      // 100: invokestatic org/rusherhack/client/impl/PanelItemBaseImpl.g (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 103: athrow
      // 104: bipush 5
      // 105: bipush 2
      // 106: ishr
      // 107: dup
      // 108: dup
      // 109: pop2
      // 10a: istore 18
      // 10c: aload 17
      // 10e: dload 12
      // 110: dload 14
      // 112: invokestatic org/rusherhack/client/impl/PanelItemBaseImpl.Rusherhack$84 (DD)V
      // 115: aload 8
      // 117: ifnull 16e
      // 11a: iload 18
      // 11c: goto 126
      // 11f: checkcast net/minecraft/class_151
      // 122: invokestatic org/rusherhack/client/impl/PanelItemBaseImpl.g (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 125: athrow
      // 126: ifne 147
      // 129: aload 17
      // 12b: aload 1
      // 12c: dload 2
      // 12d: dload 4
      // 12f: dstore 23
      // 131: astore 25
      // 133: checkcast org/rusherhack/client/api/render/RenderContext
      // 136: aload 25
      // 138: dload 23
      // 13a: invokestatic org/rusherhack/client/impl/PanelItemBaseImpl.render (Lorg/rusherhack/client/api/render/RenderContext;DD)V
      // 13d: goto 147
      // 140: checkcast net/minecraft/class_151
      // 143: invokestatic org/rusherhack/client/impl/PanelItemBaseImpl.g (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 146: athrow
      // 147: aload 9
      // 149: fconst_0
      // 14a: aload 17
      // 14c: bipush 3
      // 14d: bipush 1
      // 14e: ishr
      // 14f: dup
      // 150: dup
      // 151: pop2
      // 152: invokestatic org/rusherhack/client/impl/PanelItemBaseImpl.getHeight (Z)D
      // 155: dconst_1
      // 156: dadd
      // 157: d2f
      // 158: invokestatic org/joml/Matrix3x2fStack.translate (FF)Lorg/joml/Matrix3x2f;
      // 15b: dload 14
      // 15d: aload 17
      // 15f: bipush 2
      // 160: bipush 3
      // 161: ixor
      // 162: dup
      // 163: dup
      // 164: pop2
      // 165: invokestatic org/rusherhack/client/impl/PanelItemBaseImpl.getHeight (Z)D
      // 168: dconst_1
      // 169: dadd
      // 16a: dadd
      // 16b: dstore 14
      // 16d: pop
      // 16e: aload 16
      // 170: goto 080
      // 173: aload 9
      // 175: invokestatic org/joml/Matrix3x2fStack.popMatrix ()Lorg/joml/Matrix3x2fStack;
      // 178: aload 10
      // 17a: invokestatic org/rusherhack/client/api/render/IScissorable.popScissorBox ()V
      // 17d: pop
      // 17e: return
   }

   public List<PanelItemBaseImpl> c() {
      PanelItemBaseImpl var3 = this;
      ArrayList var10001 = new ArrayList();
      this(PanelItemBase.getSubItemList());
      ArrayList var4 = var10001;
      List.removeIf(var0 -> {
         String[] var3x = C_00F0.ModuleCommand$4();
         if (!IPanelItem.isVisible()) {
            int var4x = 3 & 5;
            return true & true;
         } else {
            boolean var10003 = true;
            return false;
         }
      });
      return var4;
   }

   @Override
   public double getWidth() {
      String[] var3 = C_00F0.ModuleCommand$4();
      if (var3 == null || (this = (PanelItemBaseImpl)PanelItemBase.getParent()) == null) {
         PanelItemBase.getPanel();
         return ElementBase.getWidth() - 4.0;
      } else {
         return var3 != null && PanelItemBase.getParent() != null ? getWidth() - 2.0 : getWidth() - 3.0;
      }
   }

   @Override
   public void mouseReleased(double var1, double var3, int var5) {
      String[] var8 = C_00F0.ModuleCommand$4();
      PanelItemBaseImpl var9 = this;
      c();
      Iterator var10 = List.iterator();

      do {
         if (!Iterator.hasNext()) {
            var9.mouseReleased(var1, var3, var5);
            break;
         }

         PanelItemBaseImpl var10004 = (PanelItemBaseImpl)Iterator.next();
         mouseReleased(var1, var3, var5);
      } while (var8 != null);
   }

   public boolean Ļ() {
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
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:47)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:327)
      //
      // Bytecode:
      // 00: invokestatic org/rusherhack/client/impl/C_00F0.ModuleCommand$4 ()[Ljava/lang/String;
      // 03: astore 3
      // 04: aload 0
      // 05: invokestatic org/rusherhack/client/impl/PanelItemBaseImpl.ü ()D
      // 08: aload 0
      // 09: bipush 3
      // 0a: bipush 5
      // 0b: iand
      // 0c: dup
      // 0d: dup
      // 0e: pop2
      // 0f: invokestatic org/rusherhack/client/impl/PanelItemBaseImpl.getHeight (Z)D
      // 12: dadd
      // 13: aload 0
      // 14: invokestatic org/rusherhack/client/api/ui/panel/PanelItemBase.getPanel ()Lorg/rusherhack/client/api/ui/panel/PanelBase;
      // 17: invokestatic org/rusherhack/client/api/ui/ElementBase.getY ()D
      // 1a: dcmpg
      // 1b: aload 3
      // 1c: ifnull 69
      // 1f: iflt 5b
      // 22: goto 2c
      // 25: checkcast net/minecraft/class_151
      // 28: invokestatic org/rusherhack/client/impl/PanelItemBaseImpl.g (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2b: athrow
      // 2c: aload 0
      // 2d: invokestatic org/rusherhack/client/impl/PanelItemBaseImpl.ü ()D
      // 30: aload 0
      // 31: invokestatic org/rusherhack/client/api/ui/panel/PanelItemBase.getPanel ()Lorg/rusherhack/client/api/ui/panel/PanelBase;
      // 34: invokestatic org/rusherhack/client/api/ui/ElementBase.getY ()D
      // 37: aload 0
      // 38: invokestatic org/rusherhack/client/api/ui/panel/PanelItemBase.getPanel ()Lorg/rusherhack/client/api/ui/panel/PanelBase;
      // 3b: invokestatic org/rusherhack/client/api/ui/ElementBase.getHeight ()D
      // 3e: dadd
      // 3f: dcmpl
      // 40: aload 3
      // 41: ifnull 6e
      // 44: goto 4e
      // 47: checkcast net/minecraft/class_151
      // 4a: invokestatic org/rusherhack/client/impl/PanelItemBaseImpl.g (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4d: athrow
      // 4e: ifle 6a
      // 51: goto 5b
      // 54: checkcast net/minecraft/class_151
      // 57: invokestatic org/rusherhack/client/impl/PanelItemBaseImpl.g (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5a: athrow
      // 5b: bipush 1
      // 5c: dup
      // 5d: dup
      // 5e: pop2
      // 5f: goto 69
      // 62: checkcast net/minecraft/class_151
      // 65: invokestatic org/rusherhack/client/impl/PanelItemBaseImpl.g (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 68: athrow
      // 69: ireturn
      // 6a: bipush 0
      // 6b: bipush 1
      // 6c: dup
      // 6d: pop2
      // 6e: ireturn
   }

   public void Ŧ(boolean var1) {
      String[] var4 = C_00F0.ModuleCommand$4();
      boolean var10 = var1;
      PanelItemBaseImpl var11 = this;
      if (var11.Ց != var10) {
         boolean var9 = var10;
         var11.Ց = var9;
         int var10001;
         if (!var10) {
            var10001 = 5 >> 2;
            int var10003 = 5 >> 2;
         } else {
            var10001 = 0;
            boolean var12 = true;
         }

         Animation.setDirection((var10001 != 0));
         Animation.play();
      }
   }

   public boolean CommandImpl14(double var1, double var3) {
      int var10003 = 3 & 4;
      boolean var10005 = true;
      return isHovered(var1, var3, (var10003 != 0));
   }

   public boolean Module_C30314() {
      String[] var3 = C_00F0.ModuleCommand$4();
      c();
      if (!List.isEmpty()) {
         int var4 = 2 ^ 3;
         return true ^ true;
      } else {
         boolean var10004 = true;
         return false;
      }
   }

   public boolean RusherhackImpl25() {
      return this.Ց;
   }

   public void Rusherhack$84(double var1, double var3) {
      double var11 = var1;
      this.Ē = var11;
      double var13 = var3;
      this.Module_0CA42A = var13;
   }

   public PanelItemBaseImpl(PanelBase<?> var1, PanelItemBaseImpl var2) {
      PanelItemBaseImpl var10 = var2;
      var2 = this;
      int var10001 = 3 ^ 3;
      this(var1, var10);
      var2.М = new Animation(Easing.BEZIER_CURVE, s);
      boolean var10003 = true;
      int var9 = var10001;
      var2.Ց = (var9 != 0);
   }

   @Override
   public boolean mouseClicked(double var1, double var3, int var5) {
      String[] var8;
      PanelItemBaseImpl var10000;
      label87: {
         PanelItemBaseImpl var9;
         label90: {
            var8 = C_00F0.ModuleCommand$4();
            var9 = this;
            var10000 = (PanelItemBaseImpl)var5;
            if (var8 != null) {
               int var10001 = 2 ^ 3;
               int var10003 = 2 ^ 3;
               if (var5 != var10001) {
                  var10000 = (PanelItemBaseImpl)var5;
                  if (var8 == null) {
                     break label87;
                  }

                  boolean var13 = true;
                  if (var5 != 2) {
                     break label90;
                  }
               }

               var10000 = var9;
               Module_C30314();
            }

            if (var8 == null) {
               break label87;
            }

            if (var10000 != false) {
               var10000 = var9;
               boolean var11 = CommandImpl14(var1, var3);
               if (var8 == null) {
                  break label87;
               }

               if (var11) {
                  int var10002;
                  label55: {
                     var10002 = var9.Ց;
                     if (var8 != null) {
                        if (!var9.Ց) {
                           var10002 = 3 >> 1;
                           int var14 = 3 >> 1;
                           break label55;
                        }

                        var10002 = 0;
                     }

                     boolean var10004 = true;
                  }

                  Ŧ((var10002 != 0));
                  int var15 = 4 ^ 5;
                  return true ^ true;
               }
            }
         }

         var10000 = var9.Ց;
      }

      if (var8 != null) {
         if (var10000 != false) {
            c();
            Iterator var10 = List.iterator();

            while (Iterator.hasNext()) {
               PanelItemBaseImpl var16 = (PanelItemBaseImpl)Iterator.next();
               int var10005 = mouseClicked(var1, var3, (int)var5);

               while (var10005 != 0) {
                  var10005 = 3 & 5;
                  int var10007 = 3 & 5;
                  if (var8 != null) {
                     return (var10005 != 0);
                  }
               }
            }
         }

         var10000 = false;
         boolean var12 = true;
      }

      return (boolean)var10000;
   }

   public PanelItemBaseImpl Render$4(double var1, double var3) {
      String[] var7 = C_00F0.ModuleCommand$4();
      PanelItemBaseImpl var8 = this;
      if (var7 != null) {
         int var10003 = 5 >> 2;
         int var10005 = 5 >> 2;
         if (!isHovered(var1, var3, (var10003 != 0))) {
            return null;
         }
      }

      c();
      Iterator var10 = List.iterator();

      while (Iterator.hasNext()) {
         PanelItemBaseImpl var10004 = (PanelItemBaseImpl)Iterator.next();
         PanelItemBaseImpl var9;
         PanelItemBaseImpl var11 = var9 = Render$4(var1, var3);

         while (var11 != null) {
            var11 = var9;
            if (var7 != null) {
               return var9;
            }
         }
      }

      if (var7 == null) {
         return var8;
      } else {
         return CommandImpl14(var1, var3) ? var8 : null;
      }
   }

   @Override
   public boolean charTyped(char var1) {
      C_00F0.ModuleCommand$4();
      List var10002 = c();
      Iterator var6 = List.iterator();
      List var4 = var10002;

      while (Iterator.hasNext()) {
         PanelItemBaseImpl var10004 = (PanelItemBaseImpl)Iterator.next();
         int var10005 = charTyped(var1);

         while (var10005 != 0) {
            var10005 = 5 >> 2;
            int var10007 = 5 >> 2;
            if (var4 != null) {
               return (var10005 != 0);
            }
         }
      }

      boolean var7 = true;
      return false;
   }

   @Override
   public boolean keyTyped(int var1, int var2, int var3) {
      C_00F0.ModuleCommand$4();
      List var10002 = c();
      Iterator var8 = List.iterator();
      List var6 = var10002;

      while (Iterator.hasNext()) {
         PanelItemBaseImpl var10004 = (PanelItemBaseImpl)Iterator.next();
         int var10005 = keyTyped(var1, var2, var3);

         while (var10005 != 0) {
            var10005 = 3 >> 1;
            int var10007 = 3 >> 1;
            if (var6 != null) {
               return (var10005 != 0);
            }
         }
      }

      boolean var9 = true;
      return false;
   }

   public double EventImpl11() {
      return this.Ē;
   }

   public void Ǳ(IFontRenderer var1) {
      String[] var4 = C_00F0.ModuleCommand$4();
      PanelItemBaseImpl var5 = this;
      C_03CE var10001 = (C_03CE)Setting.getValue();
      boolean var10002 = C_03CE.equals(C_03CE.VERTICAL);
      if (var4 != null) {
         if (var10002) {
            IFontRenderer var24 = 3 >> 2;
            boolean var10004 = true;
            IFontRenderer var23 = var24;

            while (true) {
               int var10003;
               label35: {
                  if (var5.Ց) {
                     var10003 = 2 ^ 3;
                     int var10005 = 2 ^ 3;
                     if (var4 != null) {
                        break label35;
                     }
                  } else {
                     var10003 = 3;
                  }

                  boolean var25 = true;
               }

               if (!(var24 < var10003)) {
                  return;
               }

               var24 = var1;
               Version.$("C");
               double var26 = getWidth() - 5.0;
               int var10008 = 1;
               boolean var10009 = true;
               double var27 = 3 - 3 * var23;
               var10008 = 5 >> 2;
               var23++;
               int var12 = -1;
               double var14 = var27;
               double var16 = var26;
               IFontRenderer.drawString((String)var5, var16, var14, var12);
            }
         }

         var10002 = var5.Ց;
      }

      String var22 = var10002 ? RusherhackImpl25.C_0121(")") : Version.$("CVC");
      double var6 = IFontRenderer.getStringWidth(var22);
      double var10006 = getWidth() - var6 - 1.0;
      boolean var10010 = true;
      int var17 = -1;
      double var19 = 2.0;
      double var21 = var10006;
      IFontRenderer.drawString((String)var5, var21, var19, var17);
   }

   @Override
   public boolean isHovered(double var1, double var3, boolean var5) {
      String[] var8 = C_00F0.ModuleCommand$4();
      boolean var9 = var5;
      PanelItemBaseImpl var10 = this;
      PanelItemBase.getPanel();
      int var10002 = IHoverable.isHovered(var1, var3);
      if (var8 != null) {
         if (var10002) {
            double var13;
            var10002 = (var13 = var1 - var10.Ē) == 0.0 ? 0 : (var13 < 0.0 ? -1 : 1);
            if (var8 == null) {
               return (var10002 != 0);
            }

            if (var10002 >= 0) {
               double var14;
               int var10003 = (var14 = var10.Ē - (var10 + getWidth())) == 0.0 ? 0 : (var14 < 0.0 ? -1 : 1);
               if (var8 == null) {
                  return (boolean)var1;
               }

               if (var10003 <= 0) {
                  double var15;
                  var10003 = (var15 = var3 - var10.Module_0CA42A) == 0.0 ? 0 : (var15 < 0.0 ? -1 : 1);
                  if (var8 == null) {
                     return (boolean)var1;
                  }

                  if (var10003 >= 0) {
                     double var16;
                     int var10004 = (var16 = var10.Module_0CA42A - (var10 + getHeight(var9) + 0.5)) == 0.0 ? 0 : (var16 < 0.0 ? -1 : 1);
                     if (var8 == null) {
                        return (boolean)var1;
                     }

                     if (var10004 <= 0) {
                        int var10006 = 3 >> 1;
                        return (3 >> 1 != 0);
                     }
                  }
               }
            }
         }

         var10002 = 0;
         boolean var12 = true;
      }

      return (var10002 != 0);
   }

   private static class_151 g(class_151 var0) {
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
