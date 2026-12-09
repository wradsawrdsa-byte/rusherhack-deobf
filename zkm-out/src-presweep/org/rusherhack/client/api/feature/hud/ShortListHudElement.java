package org.rusherhack.client.api.feature.hud;

import java.awt.Color;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_2561;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.system.IHudManager;
import org.rusherhack.client.impl.render.RenderImpl7;
import org.rusherhack.core.feature.IFeatureConfigurable;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.StringUtils;

public abstract class ShortListHudElement extends HudElement {
   private double Module_5F6448;
   private final ColorSetting Ȑ;
   private class_2561[] ī;
   public static final double PADDING = 1.0;
   public final EnumSetting<ShortListHudElement$TextAxis> axis;
   private double Ŕ;
   public static final class_2561 COMMA_SEPARATOR_COMPONENT = class_2561.method_43470(RenderImpl7.C_022D("<?"));
   private static final Map n = new HashMap(13);

   @Override
   public void tick() {
      class_2561[] var7 = getComponents();
      this.ī = var7;
   }

   @Override
   public double getWidth() {
      int[] var3 = HudElement.Rusherhack$67();
      if (!(this.Ŕ <= 0.0) || Globals.mc.field_1724 != null && Globals.mc.field_1687 != null) {
         return this.Ŕ;
      }

      HudElement.getFontRenderer();
      return IFontRenderer.getStringWidth(HudElement.getDisplayName());
   }

   public abstract class_2561[] getComponents();

   @Override
   public void renderContent(RenderContext param1, double param2, double param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IllegalStateException: Invalid switch case set: [[const(1), const(2)], [const(3), const(4)], [const(5)], [null]] for selector of type Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment;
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
      // 000: invokestatic org/rusherhack/client/api/feature/hud/HudElement.Rusherhack$67 ()[I
      // 003: astore 8
      // 005: aload 0
      // 006: aload 1
      // 007: astore 0
      // 008: astore 1
      // 009: aload 1
      // 00a: aload 8
      // 00c: ifnonnull 02b
      // 00f: checkcast org/rusherhack/client/api/feature/hud/ShortListHudElement
      // 012: getfield org/rusherhack/client/api/feature/hud/ShortListHudElement.ī [Lnet/minecraft/class_2561;
      // 015: ifnonnull 02a
      // 018: goto 022
      // 01b: checkcast java/lang/MatchException
      // 01e: invokestatic org/rusherhack/client/api/feature/hud/ShortListHudElement.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 021: athrow
      // 022: return
      // 023: checkcast java/lang/MatchException
      // 026: invokestatic org/rusherhack/client/api/feature/hud/ShortListHudElement.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 029: athrow
      // 02a: aload 1
      // 02b: dup
      // 02c: dup2
      // 02d: invokestatic org/rusherhack/client/api/render/IRenderable2D.getRenderer ()Lorg/rusherhack/client/api/render/IRenderer2D;
      // 030: pop
      // 031: invokestatic org/rusherhack/client/api/feature/hud/HudElement.getFontRenderer ()Lorg/rusherhack/client/api/render/font/IFontRenderer;
      // 034: astore 0
      // 035: checkcast org/rusherhack/client/api/feature/hud/ShortListHudElement
      // 038: getfield org/rusherhack/client/api/feature/hud/ShortListHudElement.Ȑ Lorg/rusherhack/client/api/setting/ColorSetting;
      // 03b: invokestatic org/rusherhack/client/api/setting/ColorSetting.getValue ()Ljava/awt/Color;
      // 03e: invokestatic java/awt/Color.getRGB ()I
      // 041: istore 2
      // 042: checkcast org/rusherhack/client/api/feature/hud/ShortListHudElement
      // 045: getfield org/rusherhack/client/api/feature/hud/ShortListHudElement.axis Lorg/rusherhack/core/setting/EnumSetting;
      // 048: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 04b: checkcast org/rusherhack/client/api/feature/hud/ShortListHudElement$TextAxis
      // 04e: invokestatic org/rusherhack/client/api/feature/hud/ShortListHudElement$TextAxis.ordinal ()I
      // 051: lookupswitch 501 2 0 27 1 214
      // 06c: dconst_1
      // 06d: goto 077
      // 070: checkcast java/lang/MatchException
      // 073: invokestatic org/rusherhack/client/api/feature/hud/ShortListHudElement.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 076: athrow
      // 077: bipush 0
      // 078: ifne 124
      // 07b: dstore 10
      // 07d: bipush 5
      // 07e: bipush 3
      // 07f: ishr
      // 080: bipush 1
      // 081: dup
      // 082: pop2
      // 083: dup
      // 084: istore 12
      // 086: aload 1
      // 087: checkcast org/rusherhack/client/api/feature/hud/ShortListHudElement
      // 08a: getfield org/rusherhack/client/api/feature/hud/ShortListHudElement.ī [Lnet/minecraft/class_2561;
      // 08d: arraylength
      // 08e: if_icmpge 101
      // 091: aload 1
      // 092: aload 8
      // 094: ifnonnull 102
      // 097: goto 0a1
      // 09a: checkcast java/lang/MatchException
      // 09d: invokestatic org/rusherhack/client/api/feature/hud/ShortListHudElement.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0a0: athrow
      // 0a1: checkcast org/rusherhack/client/api/feature/hud/ShortListHudElement
      // 0a4: getfield org/rusherhack/client/api/feature/hud/ShortListHudElement.ī [Lnet/minecraft/class_2561;
      // 0a7: iload 12
      // 0a9: aaload
      // 0aa: dup
      // 0ab: astore 13
      // 0ad: ifnonnull 0bf
      // 0b0: aload 8
      // 0b2: ifnull 0f9
      // 0b5: goto 0bf
      // 0b8: checkcast java/lang/MatchException
      // 0bb: invokestatic org/rusherhack/client/api/feature/hud/ShortListHudElement.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0be: athrow
      // 0bf: iload 12
      // 0c1: ifeq 0de
      // 0c4: goto 0ce
      // 0c7: checkcast java/lang/MatchException
      // 0ca: invokestatic org/rusherhack/client/api/feature/hud/ShortListHudElement.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0cd: athrow
      // 0ce: getstatic org/rusherhack/client/api/feature/hud/ShortListHudElement.COMMA_SEPARATOR_COMPONENT Lnet/minecraft/class_2561;
      // 0d1: invokestatic net/minecraft/class_2561.method_27661 ()Lnet/minecraft/class_5250;
      // 0d4: aload 13
      // 0d6: checkcast net/minecraft/class_2561
      // 0d9: invokestatic net/minecraft/class_5250.method_10852 (Lnet/minecraft/class_2561;)Lnet/minecraft/class_5250;
      // 0dc: astore 13
      // 0de: aload 0
      // 0df: aload 13
      // 0e1: dload 10
      // 0e3: dconst_1
      // 0e4: iload 2
      // 0e5: dstore 23
      // 0e7: dstore 25
      // 0e9: astore 27
      // 0eb: checkcast net/minecraft/class_5348
      // 0ee: aload 27
      // 0f0: dload 25
      // 0f2: dload 23
      // 0f4: invokestatic org/rusherhack/client/api/render/font/IFontRenderer.drawString (Lnet/minecraft/class_5348;DDI)D
      // 0f7: dstore 10
      // 0f9: iinc 12 1
      // 0fc: iload 12
      // 0fe: goto 086
      // 101: aload 1
      // 102: aload 0
      // 103: aload 1
      // 104: dload 10
      // 106: dconst_1
      // 107: dadd
      // 108: dstore 28
      // 10a: checkcast org/rusherhack/client/api/feature/hud/ShortListHudElement
      // 10d: dload 28
      // 10f: putfield org/rusherhack/client/api/feature/hud/ShortListHudElement.Ŕ D
      // 112: invokestatic org/rusherhack/client/api/render/font/IFontRenderer.getFontHeight ()D
      // 115: ldc2_w 2.0
      // 118: dadd
      // 119: dstore 30
      // 11b: checkcast org/rusherhack/client/api/feature/hud/ShortListHudElement
      // 11e: dload 30
      // 120: putfield org/rusherhack/client/api/feature/hud/ShortListHudElement.Module_5F6448 D
      // 123: return
      // 124: goto 077
      // 127: aload 1
      // 128: dup
      // 129: invokestatic org/rusherhack/client/api/feature/hud/HudElement.getAlignment ()Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment;
      // 12c: astore 10
      // 12e: dconst_1
      // 12f: dstore 11
      // 131: dconst_1
      // 132: dstore 13
      // 134: dconst_0
      // 135: dstore 15
      // 137: checkcast org/rusherhack/client/api/feature/hud/ShortListHudElement
      // 13a: getfield org/rusherhack/client/api/feature/hud/ShortListHudElement.ī [Lnet/minecraft/class_2561;
      // 13d: dup
      // 13e: astore 3
      // 13f: arraylength
      // 140: istore 4
      // 142: bipush 2
      // 143: bipush 5
      // 144: iand
      // 145: bipush 1
      // 146: dup
      // 147: pop2
      // 148: dup
      // 149: istore 5
      // 14b: iload 4
      // 14d: if_icmpge 228
      // 150: aload 3
      // 151: iload 5
      // 153: aaload
      // 154: dup
      // 155: astore 9
      // 157: ifnonnull 169
      // 15a: aload 8
      // 15c: ifnull 220
      // 15f: goto 169
      // 162: checkcast java/lang/MatchException
      // 165: invokestatic org/rusherhack/client/api/feature/hud/ShortListHudElement.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 168: athrow
      // 169: aload 0
      // 16a: aload 9
      // 16c: invokestatic net/minecraft/class_2561.getString ()Ljava/lang/String;
      // 16f: checkcast java/lang/String
      // 172: invokestatic org/rusherhack/client/api/render/font/IFontRenderer.getStringWidth (Ljava/lang/String;)D
      // 175: dstore 17
      // 177: aload 10
      // 179: ifnull 1f1
      // 17c: getstatic org/rusherhack/client/api/feature/hud/ShortListHudElement$2.$SwitchMap$org$rusherhack$client$api$feature$hud$HudElement$Alignment [I
      // 17f: aload 10
      // 181: invokestatic org/rusherhack/client/api/feature/hud/HudElement$Alignment.ordinal ()I
      // 184: iaload
      // 185: tableswitch 42 1 5 59 59 67 67 91
      // 1a8: checkcast java/lang/MatchException
      // 1ab: invokestatic org/rusherhack/client/api/feature/hud/ShortListHudElement.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1ae: athrow
      // 1af: new java/lang/MatchException
      // 1b2: dup
      // 1b3: aconst_null
      // 1b4: dup
      // 1b5: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 1b8: athrow
      // 1b9: checkcast java/lang/MatchException
      // 1bc: invokestatic org/rusherhack/client/api/feature/hud/ShortListHudElement.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1bf: athrow
      // 1c0: dconst_1
      // 1c1: bipush 0
      // 1c2: ifne 1d6
      // 1c5: goto 1ef
      // 1c8: aload 1
      // 1c9: invokestatic org/rusherhack/client/api/feature/hud/ShortListHudElement.getWidth ()D
      // 1cc: dload 17
      // 1ce: dsub
      // 1cf: dconst_1
      // 1d0: dsub
      // 1d1: aload 8
      // 1d3: ifnull 1ef
      // 1d6: goto 1c1
      // 1d9: checkcast java/lang/MatchException
      // 1dc: invokestatic org/rusherhack/client/api/feature/hud/ShortListHudElement.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1df: athrow
      // 1e0: aload 1
      // 1e1: invokestatic org/rusherhack/client/api/feature/hud/ShortListHudElement.getWidth ()D
      // 1e4: ldc2_w 2.0
      // 1e7: ddiv
      // 1e8: dload 17
      // 1ea: ldc2_w 2.0
      // 1ed: ddiv
      // 1ee: dsub
      // 1ef: dstore 11
      // 1f1: aload 0
      // 1f2: aload 9
      // 1f4: dload 11
      // 1f6: dload 13
      // 1f8: iload 2
      // 1f9: dstore 32
      // 1fb: dstore 34
      // 1fd: astore 36
      // 1ff: checkcast net/minecraft/class_5348
      // 202: aload 36
      // 204: dload 34
      // 206: dload 32
      // 208: invokestatic org/rusherhack/client/api/render/font/IFontRenderer.drawString (Lnet/minecraft/class_5348;DDI)D
      // 20b: dload 13
      // 20d: aload 0
      // 20e: invokestatic org/rusherhack/client/api/render/font/IFontRenderer.getFontHeight ()D
      // 211: dconst_1
      // 212: dadd
      // 213: dadd
      // 214: dstore 13
      // 216: dload 15
      // 218: dload 17
      // 21a: invokestatic java/lang/Math.max (DD)D
      // 21d: dstore 15
      // 21f: pop2
      // 220: iinc 5 1
      // 223: iload 5
      // 225: goto 14b
      // 228: aload 1
      // 229: dload 13
      // 22b: aload 1
      // 22c: dload 15
      // 22e: ldc2_w 2.0
      // 231: dadd
      // 232: dstore 37
      // 234: checkcast org/rusherhack/client/api/feature/hud/ShortListHudElement
      // 237: dload 37
      // 239: putfield org/rusherhack/client/api/feature/hud/ShortListHudElement.Ŕ D
      // 23c: dstore 39
      // 23e: checkcast org/rusherhack/client/api/feature/hud/ShortListHudElement
      // 241: dload 39
      // 243: putfield org/rusherhack/client/api/feature/hud/ShortListHudElement.Module_5F6448 D
      // 246: return
   }

   @Override
   public double getHeight() {
      int[] var3 = HudElement.Rusherhack$67();
      if (!(this.Module_5F6448 <= 0.0) || Globals.mc.field_1724 != null && Globals.mc.field_1687 != null) {
         return this.Module_5F6448;
      }

      HudElement.getFontRenderer();
      return IFontRenderer.getFontHeight() + 2.0;
   }

   public ShortListHudElement(String var1) {
      String var2 = var1;
      ShortListHudElement var3 = this;
      this(var2);
      String var10004 = RenderImpl7.C_022D("\\\u007fs\u007fm");
      boolean var10008 = true;
      boolean var10009 = true;
      boolean var10011 = true;
      new ShortListHudElement$1(var3, var10004, new Color(255, 255, 255));
      ColorSetting var10002 = ColorSetting.setVisibility(() -> {
         int[] var2x = HudElement.Rusherhack$67();
         RusherHackAPI.getHudManager();
         if (!IHudManager.isThemeColorSynced()) {
            int var3x = 2 ^ 3;
            return true ^ true;
         } else {
            boolean var10003x = true;
            return false;
         }
      });
      int var10003 = 5 >> 3;
      int var10005 = 1;
      var10002.Ȑ = ColorSetting.setAlphaAllowed((var10003 != 0));
      var3.axis = new EnumSetting<>(StringUtils.$("%)\r\""), ShortListHudElement$TextAxis.X);
      var10005 = true;
      Setting[] var4 = new Setting[2];
      var10005 = true;
      var10005 = 3 & 4;
      int var10007 = 1;
      var4[var10005] = var3.Ȑ;
      var10007 = 3 >> 1;
      var4[3 >> 1] = var3.axis;
      IFeatureConfigurable.registerSettings(var4);
   }

   private static MatchException a(MatchException var0) {
      return var0;
   }

   private static String d(byte[] var0) {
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
