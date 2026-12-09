package org.rusherhack.client.api.feature.hud;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.class_2561;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.command.arg.EnchantReference;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.system.IHudManager;
import org.rusherhack.client.api.ui.theme.IThemeManager;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.feature.IFeatureConfigurable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;

public abstract class ListHudElement extends HudElement {
   public final ColorSetting color;
   public final EnumSetting<ListHudElement$ColorMode> colorMode;
   private double Rusherhack$116;
   private List<String> C_02A1;
   public List<ListHudElement$ListItem> members;
   public final BooleanSetting animations;
   private int ResizeableHudElementImpl;
   private double Module_7A6F06;
   private final boolean Ë;
   public final EnumSetting<ListHudElement$SortingMode> sortMode;
   private static final Map n = new HashMap(13);

   @Override
   public double getHeight() {
      int[] var3 = HudElement.Rusherhack$67();
      if (!(this.Rusherhack$116 <= 0.0) || Globals.mc.field_1724 != null && Globals.mc.field_1687 != null) {
         return this.Rusherhack$116;
      }

      HudElement.getFontRenderer();
      return IFontRenderer.getFontHeight() + 2.0;
   }

   public void setMax(int var1) {
      int var9 = var1;
      ListHudElement var10 = this;
      int var8 = var9;
      var10.ResizeableHudElementImpl = var8;
   }

   @Override
   public void tick() {
      int[] var3 = HudElement.Rusherhack$67();
      ListHudElement var4 = this;
      Iterator var12 = List.iterator();

      while (Iterator.hasNext()) {
         ListHudElement$ListItem var5 = (ListHudElement$ListItem)Iterator.next();
         ListHudElement$ListItem.tick();
      }

      List.removeIf(ListHudElement$ListItem::Ҋ);
      int var10004 = 3 ^ 3;
      boolean var10006 = true;
      int var13 = var10004;

      while (var4.members < List.size()) {
         if (var3 == null) {
            if (var13 > var4.ResizeableHudElementImpl) {
               List.remove(var13--);
            }

            var13++;
         }
      }

      ArrayList var14 = new ArrayList();
      Iterator var15 = List.iterator();

      while (true) {
         if (!Iterator.hasNext()) {
            label74: {
               ListHudElement var10007 = ArrayList.equals(var4.C_02A1);
               if (var3 == null) {
                  if (var10007 != false) {
                     break;
                  }

                  var10007 = var4;
                  ArrayList var11 = var14;
                  var4.C_02A1 = var11;
                  if (var3 != null) {
                     break label74;
                  }

                  shouldAutomaticallyResort();
               }

               if (var10007 == false) {
                  return;
               }
            }

            resort();
            break;
         }

         ListHudElement$ListItem var6 = (ListHudElement$ListItem)Iterator.next();
         if (var3 != null) {
            break;
         }

         ListHudElement$ListItem.Module_9862F5();
         ArrayList.add(class_2561.getString());
      }
   }

   public ListHudElement(String var1) {
      String var2 = var1;
      ListHudElement var3 = this;
      int var10004 = 4 ^ 5;
      this(var2, true ^ true);
   }

   public List<ListHudElement$ListItem> getMembers() {
      return this.members;
   }

   @Override
   public void renderContent(RenderContext var1, double var2, double var4) {
      int[] var8 = HudElement.Rusherhack$67();
      RenderContext var28 = var1;
      ListHudElement var29 = this;
      if (var8 == null && List.isEmpty()) {
         if ((var8 != null || Globals.mc.field_1755 != null) && RusherHackAPI.getThemeManager().equals(IThemeManager.getHudEditorScreen())) {
            EnchantReference.$("\u0019'\\2E;\u0011.X1Ek");
            HudElement.getFontRenderer();
            double var9 = IFontRenderer.getStringWidth(CommandProcessingSink.$("a\u0014$\u0001=\bi\u001d \u0002=X")) + 2.0;
            double var11 = IFontRenderer.getFontHeight() + 2.0;
            EnchantReference.$("\u0019'\\2E;\u0011.X1Ek");
            ColorSetting var10009 = var29.color;
            int var17 = ColorSetting.getValueRGB();
            ColorSetting var19 = var10009;
            double var21 = 1.0;
            IFontRenderer.drawString((String)1.0, var21, (double)var19, var17);
            double var22 = var9;
            var29.Module_7A6F06 = var22;
            double var24 = var11;
            var29.Rusherhack$116 = var24;
         } else {
            double var26 = 0.0;
            var29.Rusherhack$116 = var26;
         }
      } else {
         renderList(var28);
      }
   }

   public ListHudElement(String var1, boolean var2) {
      ListHudElement var5;
      label28: {
         boolean var13 = var2;
         ListHudElement var14 = this;
         this(var1);
         ArrayList var10 = new ArrayList();
         var14.C_02A1 = var10;
         ArrayList var11 = new ArrayList();
         var14.members = var11;
         int var12 = Integer.MAX_VALUE;
         var14.ResizeableHudElementImpl = var12;
         String var10004 = EnchantReference.$("\u0001^.^0");
         int var10007 = 3 & 4;
         int var10009 = 1;
         boolean var10010 = true;
         boolean var10011 = true;
         new ListHudElement$1(var14, var10004, new Color(var10007, 100, 255));
         ColorSetting var10002 = ColorSetting.setVisibility(() -> {
            int[] var2x = HudElement.Rusherhack$67();
            RusherHackAPI.getHudManager();
            if (!IHudManager.isThemeColorSynced()) {
               int var3 = 3 & 5;
               return true & true;
            } else {
               boolean var10003x = true;
               return false;
            }
         });
         int var10003 = 3 & 4;
         boolean var10005 = true;
         var10002.color = ColorSetting.setAlphaAllowed((var10003 != 0));
         (new EnumSetting<ListHudElement$ColorMode>(CommandProcessingSink.$("2&\u001d&\u0003\u0004\u001e-\u0014"), ListHudElement$ColorMode.DYNAMIC)).colorMode = EnumSetting.setVisibility(
            var14.color::isRainbow
         );
         HudElement.Rusherhack$67();
         (new EnumSetting<ListHudElement$SortingMode>(EnchantReference.$("\u0011^0E+_%"), ListHudElement$SortingMode.LEXICOGRAPHICAL)).sortMode = EnumSetting.onChange(
            var14::resort
         );
         var5 = var14;
         String var25 = CommandProcessingSink.$("\b\u001f \u001c(\u0005 \u001e'\u0002");
         int var10014 = 3 >> 1;
         var14.animations = new BooleanSetting(var25, Boolean.valueOf((3 >> 1 != 0)));
         var14.Ë = var13;
         int var16 = 1;
         IFeature var15 = new Setting[3];
         var16 = true;
         var16 = 2 & 5;
         var10009 = true;
         ((Object[])var15)[var16] = var14.color;
         var10009 = 5 >> 2;
         ((Object[])var15)[5 >> 2] = var14.animations;
         boolean var23 = true;
         ((Object[])var15)[2] = var14.colorMode;
         if (var5 == null) {
            IFeatureConfigurable.registerSettings((Setting<?>[])var15);
            if (!var13) {
               break label28;
            }

            var15 = var14;
            int var10008 = 4 ^ 5;
            Setting[] var10006 = new Setting[4 ^ 5];
            int var19 = 1;
            var19 = 3 >> 2;
            var10010 = true;
            var10006[var19] = var14.sortMode;
         }

         IFeatureConfigurable.registerSettings((Setting<?>[])var15);
      }

      if (var5 != null) {
         Setting.Ǭ(!Setting.ԉ());
      }
   }

   public boolean shouldAutomaticallyResort() {
      if (getComparator() != null) {
         int var1 = 4 ^ 5;
         return true ^ true;
      } else {
         boolean var10003 = true;
         return false;
      }
   }

   public void resort() {
      Comparator var4;
      if ((var4 = getComparator()) != null) {
         List.sort(var4);
      }
   }

   @Override
   public double getWidth() {
      int[] var3 = HudElement.Rusherhack$67();
      if (!(this.Module_7A6F06 <= 0.0) || Globals.mc.field_1724 != null && Globals.mc.field_1687 != null) {
         return this.Module_7A6F06;
      }

      HudElement.getFontRenderer();
      return IFontRenderer.getStringWidth(HudElement.getDisplayName());
   }

   public Comparator<? super ListHudElement$ListItem> getComparator() {
      int[] var3 = HudElement.Rusherhack$67();
      IFeature var10000 = this;
      if (var3 == null) {
         if (!this.Ë) {
            return null;
         }

         var10000 = this.sortMode;
         Setting.getValue();
      }

      return ((ListHudElement$SortingMode)var10000).comparator;
   }

   public void add(ListHudElement$ListItem var1) {
      ListHudElement$ListItem var2 = var1;
      List.add(var2);
      ListHudElement$ListItem.tick();
      resort();
   }

   public void renderList(RenderContext param1) {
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
      // 000: aload 0
      // 001: astore 6
      // 003: invokestatic org/rusherhack/client/api/feature/hud/HudElement.Rusherhack$67 ()[I
      // 006: aload 1
      // 007: invokestatic org/rusherhack/client/api/render/RenderContext.pose ()Lorg/joml/Matrix3x2fStack;
      // 00a: astore 5
      // 00c: astore 4
      // 00e: aload 6
      // 010: invokestatic org/rusherhack/client/api/feature/hud/HudElement.getAlignment ()Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment;
      // 013: dup
      // 014: astore 0
      // 015: aload 4
      // 017: ifnonnull 028
      // 01a: ifnull 074
      // 01d: goto 027
      // 020: checkcast java/lang/MatchException
      // 023: invokestatic org/rusherhack/client/api/feature/hud/ListHudElement.b (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 026: athrow
      // 027: aload 0
      // 028: getstatic org/rusherhack/client/api/feature/hud/HudElement$Alignment.BOTTOM_LEFT Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment;
      // 02b: invokestatic org/rusherhack/client/api/feature/hud/HudElement$Alignment.equals (Ljava/lang/Object;)Z
      // 02e: aload 4
      // 030: ifnonnull 071
      // 033: ifne 063
      // 036: goto 040
      // 039: checkcast java/lang/MatchException
      // 03c: invokestatic org/rusherhack/client/api/feature/hud/ListHudElement.b (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 03f: athrow
      // 040: aload 0
      // 041: getstatic org/rusherhack/client/api/feature/hud/HudElement$Alignment.BOTTOM_RIGHT Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment;
      // 044: invokestatic org/rusherhack/client/api/feature/hud/HudElement$Alignment.equals (Ljava/lang/Object;)Z
      // 047: aload 4
      // 049: ifnonnull 075
      // 04c: goto 056
      // 04f: checkcast java/lang/MatchException
      // 052: invokestatic org/rusherhack/client/api/feature/hud/ListHudElement.b (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 055: athrow
      // 056: ifeq 074
      // 059: goto 063
      // 05c: checkcast java/lang/MatchException
      // 05f: invokestatic org/rusherhack/client/api/feature/hud/ListHudElement.b (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 062: athrow
      // 063: bipush 1
      // 064: dup
      // 065: dup
      // 066: pop2
      // 067: goto 071
      // 06a: checkcast java/lang/MatchException
      // 06d: invokestatic org/rusherhack/client/api/feature/hud/ListHudElement.b (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 070: athrow
      // 071: goto 078
      // 074: bipush 0
      // 075: bipush 1
      // 076: dup
      // 077: pop2
      // 078: istore 7
      // 07a: dconst_1
      // 07b: dstore 8
      // 07d: dconst_1
      // 07e: dstore 10
      // 080: dconst_0
      // 081: dstore 12
      // 083: bipush 5
      // 084: bipush 3
      // 085: ishr
      // 086: bipush 1
      // 087: dup
      // 088: pop2
      // 089: dup
      // 08a: istore 14
      // 08c: aload 6
      // 08e: checkcast org/rusherhack/client/api/feature/hud/ListHudElement
      // 091: getfield org/rusherhack/client/api/feature/hud/ListHudElement.members Ljava/util/List;
      // 094: invokestatic java/util/List.size ()I
      // 097: if_icmpge 1e9
      // 09a: aload 6
      // 09c: checkcast org/rusherhack/client/api/feature/hud/ListHudElement
      // 09f: getfield org/rusherhack/client/api/feature/hud/ListHudElement.members Ljava/util/List;
      // 0a2: iload 14
      // 0a4: invokestatic java/util/List.get (I)Ljava/lang/Object;
      // 0a7: checkcast org/rusherhack/client/api/feature/hud/ListHudElement$ListItem
      // 0aa: dup
      // 0ab: astore 15
      // 0ad: invokestatic org/rusherhack/client/api/feature/hud/ListHudElement$ListItem.getWidth ()D
      // 0b0: dup2
      // 0b1: dstore 16
      // 0b3: aload 4
      // 0b5: ifnonnull 1f5
      // 0b8: aload 6
      // 0ba: checkcast org/rusherhack/client/api/feature/hud/ListHudElement
      // 0bd: getfield org/rusherhack/client/api/feature/hud/ListHudElement.animations Lorg/rusherhack/core/setting/BooleanSetting;
      // 0c0: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0c3: checkcast java/lang/Boolean
      // 0c6: invokestatic java/lang/Boolean.booleanValue ()Z
      // 0c9: ifeq 0e8
      // 0cc: goto 0d6
      // 0cf: checkcast java/lang/MatchException
      // 0d2: invokestatic org/rusherhack/client/api/feature/hud/ListHudElement.b (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0d5: athrow
      // 0d6: aload 15
      // 0d8: invokestatic org/rusherhack/client/api/feature/hud/ListHudElement$ListItem.getAnimation ()Lorg/rusherhack/core/animation/Animation;
      // 0db: invokestatic org/rusherhack/core/animation/Animation.get ()D
      // 0de: goto 0e9
      // 0e1: checkcast java/lang/MatchException
      // 0e4: invokestatic org/rusherhack/client/api/feature/hud/ListHudElement.b (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0e7: athrow
      // 0e8: dconst_1
      // 0e9: dmul
      // 0ea: dup2
      // 0eb: dstore 18
      // 0ed: aload 4
      // 0ef: ifnonnull 10e
      // 0f2: dload 12
      // 0f4: dcmpl
      // 0f5: ifle 110
      // 0f8: goto 102
      // 0fb: checkcast java/lang/MatchException
      // 0fe: invokestatic org/rusherhack/client/api/feature/hud/ListHudElement.b (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 101: athrow
      // 102: dload 18
      // 104: goto 10e
      // 107: checkcast java/lang/MatchException
      // 10a: invokestatic org/rusherhack/client/api/feature/hud/ListHudElement.b (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 10d: athrow
      // 10e: dstore 12
      // 110: aload 0
      // 111: ifnull 192
      // 114: getstatic org/rusherhack/client/api/feature/hud/ListHudElement$2.$SwitchMap$org$rusherhack$client$api$feature$hud$HudElement$Alignment [I
      // 117: aload 0
      // 118: invokestatic org/rusherhack/client/api/feature/hud/HudElement$Alignment.ordinal ()I
      // 11b: iaload
      // 11c: tableswitch 43 1 5 60 60 75 75 100
      // 140: checkcast java/lang/MatchException
      // 143: invokestatic org/rusherhack/client/api/feature/hud/ListHudElement.b (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 146: athrow
      // 147: new java/lang/MatchException
      // 14a: dup
      // 14b: aconst_null
      // 14c: dup
      // 14d: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 150: athrow
      // 151: checkcast java/lang/MatchException
      // 154: invokestatic org/rusherhack/client/api/feature/hud/ListHudElement.b (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 157: athrow
      // 158: dload 16
      // 15a: bipush 0
      // 15b: ifne 176
      // 15e: dload 18
      // 160: dsub
      // 161: dneg
      // 162: dconst_1
      // 163: dadd
      // 164: goto 190
      // 167: aload 6
      // 169: invokestatic org/rusherhack/client/api/feature/hud/ListHudElement.getWidth ()D
      // 16c: dload 18
      // 16e: dsub
      // 16f: dconst_1
      // 170: dsub
      // 171: aload 4
      // 173: ifnull 190
      // 176: goto 15a
      // 179: checkcast java/lang/MatchException
      // 17c: invokestatic org/rusherhack/client/api/feature/hud/ListHudElement.b (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 17f: athrow
      // 180: aload 6
      // 182: invokestatic org/rusherhack/client/api/feature/hud/ListHudElement.getWidth ()D
      // 185: ldc2_w 2.0
      // 188: ddiv
      // 189: dload 18
      // 18b: ldc2_w 2.0
      // 18e: ddiv
      // 18f: dsub
      // 190: dstore 8
      // 192: aload 5
      // 194: dload 8
      // 196: aload 5
      // 198: invokestatic org/joml/Matrix3x2fStack.pushMatrix ()Lorg/joml/Matrix3x2fStack;
      // 19b: pop
      // 19c: d2f
      // 19d: iload 7
      // 19f: ifeq 1ba
      // 1a2: aload 6
      // 1a4: invokestatic org/rusherhack/client/api/feature/hud/ListHudElement.getHeight ()D
      // 1a7: dload 10
      // 1a9: dsub
      // 1aa: aload 15
      // 1ac: invokestatic org/rusherhack/client/api/feature/hud/ListHudElement$ListItem.getHeight ()D
      // 1af: dsub
      // 1b0: goto 1bc
      // 1b3: checkcast java/lang/MatchException
      // 1b6: invokestatic org/rusherhack/client/api/feature/hud/ListHudElement.b (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1b9: athrow
      // 1ba: dload 10
      // 1bc: d2f
      // 1bd: invokestatic org/joml/Matrix3x2fStack.translate (FF)Lorg/joml/Matrix3x2f;
      // 1c0: aload 5
      // 1c2: aload 15
      // 1c4: aload 1
      // 1c5: iload 14
      // 1c7: astore 24
      // 1c9: checkcast org/rusherhack/client/api/render/RenderContext
      // 1cc: aload 24
      // 1ce: invokestatic org/rusherhack/client/api/feature/hud/ListHudElement$ListItem.render (Lorg/rusherhack/client/api/render/RenderContext;I)V
      // 1d1: invokestatic org/joml/Matrix3x2fStack.popMatrix ()Lorg/joml/Matrix3x2fStack;
      // 1d4: dload 10
      // 1d6: aload 15
      // 1d8: invokestatic org/rusherhack/client/api/feature/hud/ListHudElement$ListItem.getHeight ()D
      // 1db: dconst_1
      // 1dc: iinc 14 1
      // 1df: dadd
      // 1e0: dadd
      // 1e1: dstore 10
      // 1e3: pop2
      // 1e4: iload 14
      // 1e6: goto 08c
      // 1e9: dload 12
      // 1eb: ldc2_w 10.0
      // 1ee: invokestatic java/lang/Math.max (DD)D
      // 1f1: ldc2_w 2.0
      // 1f4: dadd
      // 1f5: dstore 14
      // 1f7: dload 10
      // 1f9: invokestatic java/lang/Math.abs (D)D
      // 1fc: ldc2_w 10.0
      // 1ff: invokestatic java/lang/Math.max (DD)D
      // 202: dup2
      // 203: dstore 16
      // 205: aload 6
      // 207: dup_x2
      // 208: dload 14
      // 20a: dstore 25
      // 20c: checkcast org/rusherhack/client/api/feature/hud/ListHudElement
      // 20f: dload 25
      // 211: putfield org/rusherhack/client/api/feature/hud/ListHudElement.Module_7A6F06 D
      // 214: dstore 27
      // 216: checkcast org/rusherhack/client/api/feature/hud/ListHudElement
      // 219: dload 27
      // 21b: putfield org/rusherhack/client/api/feature/hud/ListHudElement.Rusherhack$116 D
      // 21e: return
   }

   private static MatchException b(MatchException var0) {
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
