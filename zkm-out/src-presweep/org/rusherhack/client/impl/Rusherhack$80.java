package org.rusherhack.client.impl;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.stream.Stream;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.ui.panel.PanelBase;
import org.rusherhack.client.api.ui.panel.PanelItemBase;
import org.rusherhack.core.interfaces.IHideable;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.OptionSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.setting.StringSetting;

public final class Rusherhack$80 extends PanelItemBaseImpl {
   private String[] ѿ;
   private static final long c = 47960716215433L;
   private static final long g;

   private String Rusherhack$88() {
      Rusherhack$80 var5 = this;
      boolean var10000 = ResizeableWindow$2.Д();
      String var4 = "";
      boolean var3 = var10000;
      Ӥ var6 = var5.Module_5F6448.Mixin;
      if (!var3 || var5.Module_5F6448.Mixin != null) {
         String var10002;
         if (var3 && Ӥ.Ѷ()) {
            var10002 = Ӥ.Ϊ();
         } else {
            StringSetting var10001 = (StringSetting)RusherhackImpl41.Ց();
            var10002 = StringSetting.getDisplayValue();
         }

         var4 = var10002;
      }

      return var4;
   }

   @Override
   public boolean mouseClicked(double param1, double param3, int param5) {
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
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:47)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:327)
      //
      // Bytecode:
      // 00: invokestatic org/rusherhack/client/impl/ResizeableWindow$2.İ ()Z
      // 03: istore 8
      // 05: aload 0
      // 06: astore 15
      // 08: aload 15
      // 0a: dload 1
      // 0b: dload 3
      // 0c: invokestatic org/rusherhack/client/impl/PanelItemBaseImpl.CommandImpl14 (DD)Z
      // 0f: iload 8
      // 11: ifne eb
      // 14: ifeq e2
      // 17: goto 21
      // 1a: checkcast net/minecraft/class_151
      // 1d: invokestatic org/rusherhack/client/impl/Rusherhack$80.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 20: athrow
      // 21: aload 15
      // 23: dup
      // 24: invokestatic org/rusherhack/client/api/ui/panel/PanelItemBase.getPanel ()Lorg/rusherhack/client/api/ui/panel/PanelBase;
      // 27: invokestatic org/rusherhack/client/api/ui/panel/PanelBase.getFontRenderer ()Lorg/rusherhack/client/api/render/font/IFontRenderer;
      // 2a: invokestatic org/rusherhack/client/api/render/font/IFontRenderer.getFontHeight ()D
      // 2d: dconst_1
      // 2e: dadd
      // 2f: dstore 9
      // 31: dconst_0
      // 32: dstore 11
      // 34: checkcast org/rusherhack/client/impl/Rusherhack$80
      // 37: getfield org/rusherhack/client/impl/Rusherhack$80.ѿ [Ljava/lang/String;
      // 3a: dup
      // 3b: astore 13
      // 3d: arraylength
      // 3e: istore 14
      // 40: bipush 2
      // 41: bipush 5
      // 42: iand
      // 43: bipush 1
      // 44: dup
      // 45: pop2
      // 46: dup
      // 47: istore 0
      // 48: iload 14
      // 4a: if_icmpge e2
      // 4d: aload 13
      // 4f: iload 0
      // 50: aaload
      // 51: astore 16
      // 53: dload 3
      // 54: aload 15
      // 56: invokestatic org/rusherhack/client/impl/PanelItemBaseImpl.ü ()D
      // 59: dload 11
      // 5b: dadd
      // 5c: dcmpl
      // 5d: iload 8
      // 5f: ifne eb
      // 62: iload 8
      // 64: ifne df
      // 67: goto 71
      // 6a: checkcast net/minecraft/class_151
      // 6d: invokestatic org/rusherhack/client/impl/Rusherhack$80.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 70: athrow
      // 71: iflt d4
      // 74: goto 7e
      // 77: checkcast net/minecraft/class_151
      // 7a: invokestatic org/rusherhack/client/impl/Rusherhack$80.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 7d: athrow
      // 7e: dload 3
      // 7f: aload 15
      // 81: invokestatic org/rusherhack/client/impl/PanelItemBaseImpl.ü ()D
      // 84: dload 11
      // 86: dadd
      // 87: dload 9
      // 89: dadd
      // 8a: dcmpg
      // 8b: iload 8
      // 8d: ifne df
      // 90: goto 9a
      // 93: checkcast net/minecraft/class_151
      // 96: invokestatic org/rusherhack/client/impl/Rusherhack$80.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 99: athrow
      // 9a: ifgt d4
      // 9d: goto a7
      // a0: checkcast net/minecraft/class_151
      // a3: invokestatic org/rusherhack/client/impl/Rusherhack$80.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // a6: athrow
      // a7: aload 15
      // a9: checkcast org/rusherhack/client/impl/Rusherhack$80
      // ac: getfield org/rusherhack/client/impl/Rusherhack$80.Module_5F6448 Lorg/rusherhack/client/impl/RusherhackImpl8;
      // af: checkcast org/rusherhack/client/impl/RusherhackImpl8
      // b2: invokestatic org/rusherhack/client/impl/RusherhackImpl8.ListHudElement$ListItem$2 (Lorg/rusherhack/client/impl/RusherhackImpl8;)Lorg/rusherhack/core/setting/Setting;
      // b5: aload 16
      // b7: bipush 3
      // b8: bipush 1
      // b9: ishr
      // ba: dup_x2
      // bb: bipush 1
      // bc: dup
      // bd: pop2
      // be: astore 21
      // c0: checkcast java/lang/String
      // c3: aload 21
      // c5: invokestatic org/rusherhack/core/setting/Setting.parseValue (Ljava/lang/String;Z)Ljava/lang/Object;
      // c8: pop
      // c9: bipush 1
      // ca: dup
      // cb: pop2
      // cc: ireturn
      // cd: checkcast net/minecraft/class_151
      // d0: invokestatic org/rusherhack/client/impl/Rusherhack$80.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // d3: athrow
      // d4: dload 11
      // d6: iinc 0 1
      // d9: dload 9
      // db: dadd
      // dc: dstore 11
      // de: iload 0
      // df: goto 48
      // e2: aload 15
      // e4: dload 1
      // e5: dload 3
      // e6: iload 5
      // e8: invokespecial org/rusherhack/client/impl/PanelItemBaseImpl.mouseClicked (DDI)Z
      // eb: ireturn
   }

   public Rusherhack$80(RusherhackImpl8 var1, PanelBase var2, PanelItemBaseImpl var3) {
      PanelItemBaseImpl var11 = var3;
      var3 = this;
      int var10001 = 3 ^ 3;
      var3.Module_5F6448 = var1;
      this(var2, var11);
      boolean var10003 = true;
      String[] var13 = new String[var10001];
      var10003 = true;
      String[] var10 = var13;
      var3.ѿ = var10;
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
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:47)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:327)
      //
      // Bytecode:
      // 000: aload 0
      // 001: astore 15
      // 003: invokestatic org/rusherhack/client/impl/ResizeableWindow$2.Д ()Z
      // 006: aload 15
      // 008: dup
      // 009: dup_x1
      // 00a: dup2
      // 00b: dup2
      // 00c: invokestatic org/rusherhack/client/impl/Rusherhack$80.Rusherhack$88 ()Ljava/lang/String;
      // 00f: checkcast java/lang/String
      // 012: invokestatic org/rusherhack/client/impl/Rusherhack$80.RusherhackImpl25 (Ljava/lang/String;)[Ljava/lang/String;
      // 015: astore 20
      // 017: checkcast org/rusherhack/client/impl/Rusherhack$80
      // 01a: aload 20
      // 01c: putfield org/rusherhack/client/impl/Rusherhack$80.ѿ [Ljava/lang/String;
      // 01f: invokestatic org/rusherhack/client/api/render/IRenderable2D.getRenderer ()Lorg/rusherhack/client/api/render/IRenderer2D;
      // 022: astore 1
      // 023: invokestatic org/rusherhack/client/api/render/IRenderable2D.getFontRenderer ()Lorg/rusherhack/client/api/render/font/IFontRenderer;
      // 026: astore 2
      // 027: checkcast org/rusherhack/client/impl/Rusherhack$80
      // 02a: getfield org/rusherhack/client/impl/Rusherhack$80.Module_5F6448 Lorg/rusherhack/client/impl/RusherhackImpl8;
      // 02d: invokestatic org/rusherhack/client/impl/RusherhackImpl8.Ъ ()Ljava/lang/String;
      // 030: astore 3
      // 031: aload 2
      // 032: aload 1
      // 033: dconst_0
      // 034: dup2
      // 035: aload 15
      // 037: invokestatic org/rusherhack/client/impl/PanelItemBaseImpl.getWidth ()D
      // 03a: ldc2_w 20.0
      // 03d: dadd
      // 03e: aload 15
      // 040: bipush 3
      // 041: bipush 4
      // 042: iand
      // 043: bipush 1
      // 044: dup
      // 045: pop2
      // 046: invokestatic org/rusherhack/client/impl/Rusherhack$80.getHeight (Z)D
      // 049: getstatic org/rusherhack/client/impl/Rusherhack$80.g J
      // 04c: l2i
      // 04d: invokestatic org/rusherhack/client/api/render/IRenderer2D.drawRectangle (DDDDI)V
      // 050: invokestatic org/rusherhack/client/api/render/font/IFontRenderer.getFontHeight ()D
      // 053: dconst_1
      // 054: dadd
      // 055: dstore 9
      // 057: getstatic org/rusherhack/client/impl/Մ.Ւ Lorg/rusherhack/client/impl/Մ;
      // 05a: invokestatic org/rusherhack/client/api/ui/theme/ThemeBase.getPrimaryColor ()Ljava/awt/Color;
      // 05d: invokestatic java/awt/Color.getRGB ()I
      // 060: istore 4
      // 062: dconst_0
      // 063: dstore 11
      // 065: checkcast org/rusherhack/client/impl/Rusherhack$80
      // 068: getfield org/rusherhack/client/impl/Rusherhack$80.ѿ [Ljava/lang/String;
      // 06b: dup
      // 06c: astore 5
      // 06e: arraylength
      // 06f: istore 13
      // 071: istore 8
      // 073: bipush 3
      // 074: bipush 2
      // 075: ishr
      // 076: bipush 1
      // 077: dup
      // 078: pop2
      // 079: dup
      // 07a: istore 14
      // 07c: iload 13
      // 07e: if_icmpge 143
      // 081: aload 5
      // 083: iload 14
      // 085: aaload
      // 086: astore 0
      // 087: aload 15
      // 089: invokestatic org/rusherhack/client/impl/PanelItemBaseImpl.ü ()D
      // 08c: dload 11
      // 08e: dadd
      // 08f: dload 9
      // 091: dadd
      // 092: aload 15
      // 094: invokestatic org/rusherhack/client/api/ui/panel/PanelItemBase.getPanel ()Lorg/rusherhack/client/api/ui/panel/PanelBase;
      // 097: invokestatic org/rusherhack/client/api/ui/ElementBase.getY ()D
      // 09a: dcmpg
      // 09b: iload 8
      // 09d: ifeq 0dd
      // 0a0: ifge 0b9
      // 0a3: goto 0ad
      // 0a6: checkcast net/minecraft/class_151
      // 0a9: invokestatic org/rusherhack/client/impl/Rusherhack$80.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ac: athrow
      // 0ad: dload 11
      // 0af: dload 9
      // 0b1: dadd
      // 0b2: dstore 11
      // 0b4: iload 8
      // 0b6: ifne 13b
      // 0b9: aload 15
      // 0bb: invokestatic org/rusherhack/client/impl/PanelItemBaseImpl.ü ()D
      // 0be: dload 11
      // 0c0: dadd
      // 0c1: aload 15
      // 0c3: invokestatic org/rusherhack/client/api/ui/panel/PanelItemBase.getPanel ()Lorg/rusherhack/client/api/ui/panel/PanelBase;
      // 0c6: invokestatic org/rusherhack/client/api/ui/ElementBase.getY ()D
      // 0c9: aload 15
      // 0cb: invokestatic org/rusherhack/client/api/ui/panel/PanelItemBase.getPanel ()Lorg/rusherhack/client/api/ui/panel/PanelBase;
      // 0ce: invokestatic org/rusherhack/client/api/ui/ElementBase.getHeight ()D
      // 0d1: dadd
      // 0d2: dcmpl
      // 0d3: goto 0dd
      // 0d6: checkcast net/minecraft/class_151
      // 0d9: invokestatic org/rusherhack/client/impl/Rusherhack$80.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0dc: athrow
      // 0dd: iload 8
      // 0df: ifeq 0f5
      // 0e2: ifle 0f0
      // 0e5: goto 0ef
      // 0e8: checkcast net/minecraft/class_151
      // 0eb: invokestatic org/rusherhack/client/impl/Rusherhack$80.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ee: athrow
      // 0ef: return
      // 0f0: aload 0
      // 0f1: aload 3
      // 0f2: invokestatic java/lang/String.equals (Ljava/lang/Object;)Z
      // 0f5: ifeq 114
      // 0f8: aload 1
      // 0f9: dconst_0
      // 0fa: dload 11
      // 0fc: dconst_1
      // 0fd: dadd
      // 0fe: aload 15
      // 100: invokestatic org/rusherhack/client/impl/PanelItemBaseImpl.getWidth ()D
      // 103: dload 9
      // 105: iload 4
      // 107: invokestatic org/rusherhack/client/api/render/IRenderer2D.drawRectangle (DDDDI)V
      // 10a: goto 114
      // 10d: checkcast net/minecraft/class_151
      // 110: invokestatic org/rusherhack/client/impl/Rusherhack$80.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 113: athrow
      // 114: aload 2
      // 115: aload 0
      // 116: dload 11
      // 118: ldc2_w 2.0
      // 11b: dup2_x2
      // 11c: dadd
      // 11d: bipush -1
      // 11e: bipush 1
      // 11f: dup
      // 120: pop2
      // 121: dstore 21
      // 123: dstore 23
      // 125: astore 25
      // 127: checkcast java/lang/String
      // 12a: aload 25
      // 12c: dload 23
      // 12e: dload 21
      // 130: invokestatic org/rusherhack/client/api/render/font/IFontRenderer.drawString (Ljava/lang/String;DDI)D
      // 133: dload 11
      // 135: dload 9
      // 137: dadd
      // 138: dstore 11
      // 13a: pop2
      // 13b: iinc 14 1
      // 13e: iload 14
      // 140: goto 07c
      // 143: return
   }

   @Override
   public double getHeight(boolean var1) {
      PanelItemBase.getPanel();
      IFontRenderer var10003 = PanelBase.getFontRenderer();
      double var4 = IFontRenderer.getFontHeight() + 1.0;
      return ((Rusherhack$80)var10003).ѿ.length * var4 + 3.0;
   }

   public String[] RusherhackImpl25(String var1) {
      boolean var4 = ResizeableWindow$2.İ();
      Rusherhack$80 var5 = this;
      Setting var8;
      if ((var8 = RusherhackImpl8.ԉ(var5.Module_5F6448)) instanceof EnumSetting) {
         int var10003 = 5 >> 2;
         return EnumSetting.getOptions((5 >> 2 != 0));
      } else {
         Setting var9;
         if ((var9 = RusherhackImpl8.ԑ(var5.Module_5F6448)) instanceof StringSetting) {
            StringSetting.getOptions();
            LinkedHashSet.stream();
            String var6 = var1;
            Stream.filter(var1x -> lambda$getOptions$0(var6, (String)var1x));
            return Stream.toArray(var0 -> {
               String[] var10000 = new String[var0];
               boolean var10002 = true;
               return var10000;
            });
         } else {
            Setting var10;
            if ((var10 = RusherhackImpl8.Ӏ(var5.Module_5F6448)) instanceof OptionSetting) {
               OptionSetting.getOptions();
               ArrayList.stream();
               Stream.filter(var0 -> var0 instanceof INamed);
               Stream.filter(var0 -> {
                  boolean var3 = ResizeableWindow$2.İ();
                  boolean var10000 = var0 instanceof IHideable;
                  if (!var3) {
                     label27:
                     if (var10000) {
                        boolean var10001 = IHideable.isHidden();
                        if (!var3) {
                           if (!var10001) {
                              break label27;
                           }

                           var10001 = false;
                           boolean var10003x = true;
                        }

                        return var10001;
                     }

                     var10000 = true;
                     boolean var10002 = true;
                  }

                  return var10000;
               });
               Stream.map(var0 -> INamed.getDisplayName());
               String var7 = var1;
               Stream.filter(var1x -> lambda$getOptions$5(var7, (String)var1x));
               return Stream.toArray(var0 -> {
                  String[] var10000 = new String[var0];
                  boolean var10002 = true;
                  return var10000;
               });
            } else {
               return null;
            }
         }
      }
   }

   static {
      long var0 = c ^ 99643997363750L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = 3127865477570609340L;
      int var6 = (int)var2.doFinal(new byte[]{(byte)(var4 >>> 56), (byte)(var4 >>> 48), (byte)(var4 >>> 40), (byte)(var4 >>> 32), (byte)(var4 >>> 24), (byte)(var4 >>> 16), (byte)(var4 >>> 8), (byte)var4});
      long var7 = (((Object[])var6)[0] & 255L) << 56 | (((Object[])var6)[1] & 255L) << 48 | (((Object[])var6)[2] & 255L) << 40 | (((Object[])var6)[3] & 255L) << 32 | (((Object[])var6)[4] & 255L) << 24 | (((Object[])var6)[5] & 255L) << 16 | (((Object[])var6)[6] & 255L) << 8 | ((Object[])var6)[7] & 255L;
      int var10001 = -1;
      g = var7;
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }
}
