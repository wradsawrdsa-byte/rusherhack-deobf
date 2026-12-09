package org.rusherhack.client.impl.render;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.font.FontRenderContext;
import java.awt.font.GlyphMetrics;
import java.awt.font.GlyphVector;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import net.minecraft.class_1011;
import net.minecraft.class_1043;
import net.minecraft.class_10799;
import net.minecraft.class_11231;
import net.minecraft.class_11246;
import net.minecraft.class_12136;
import net.minecraft.class_12137;
import net.minecraft.class_2477;
import net.minecraft.class_2583;
import net.minecraft.class_332;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import net.minecraft.class_5225;
import net.minecraft.class_5251;
import net.minecraft.class_5348;
import net.minecraft.class_5481;
import net.minecraft.class_8030;
import net.minecraft.class_1011.class_1012;
import net.minecraft.class_332.class_8214;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fc;
import org.rusherhack.client.ț;
import org.rusherhack.client.api.accessors.render.IMixinGuiGraphics;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.client.api.ui.window.context.ContextAction;
import org.rusherhack.core.setting.Setting;

public final class Ț implements IFontRenderer {
   private final ț ó;
   private int О;
   private class_332 K;
   private boolean ѩ;
   private final Map<Integer, Font> Ϛ;
   private final class_5225 Ȍ;
   private Font ϓ;
   private static final int ð;
   private double ӌ;
   private int ć;
   private static final int Ƭ;
   private double Ǽ;
   private static final int ň;
   private int Ӹ;
   private static final int q = 1;
   private static final float ұ = 0.5F;
   private final Map<ƙ, Double> ż;
   private int қ;
   private boolean Ƕ;
   private static final double D = 0.7777777777777778;
   private static final int é;
   private static final int Ț;
   private ē у;
   private static final int ҩ;
   private static final int u = 0;
   private int Ի;
   private int ё;
   public static final Ț ͷ = new Ț();
   private final Map<ƙ, ȿ> Ӗ = new HashMap<>();
   private final Map<ƙ, В> գ;
   private static String[] ն;
   private static final Map e = new HashMap(13);

   @Override
   public void setDefaultShadowState(boolean var1) {
      boolean var9 = var1;
      Ț var10 = this;
      boolean var8 = var9;
      var10.ѩ = var8;
   }

   private class_1011 ƈ() {
      String[] var3 = ѭ();
      class_1043 var10001 = ț.ԑ();
      if (var3 != null) {
         if (var10001 == null) {
            return null;
         }

         ț.ԑ();
      }

      return class_1043.method_4525();
   }

   private void Ŝ() {
      String[] var3 = ѭ();
      Ț var10000 = this;
      if (var3 == null || isBuilding()) {
         if (var3 != null) {
            if (this.K == null) {
               throw new IllegalStateException(ContextAction.$("7F\u001f]Q[\u0014G\u0015L\u0003L\u0003\t\u0018ZQG\u001e]QK\u0004@\u001dM\u0018G\u0016"));
            }

            var10000 = this;
         }

         if (var10000.ϓ == null) {
            throw new IllegalStateException(ElementBase.$("Z*4#{+`e|$gev q+46q)q&` p"));
         }
      } else {
         throw new IllegalStateException(ContextAction.$("7F\u001f]Q[\u0014G\u0015L\u0003L\u0003\t\u0018ZQG\u001e]QK\u0004@\u001dM\u0018G\u0016"));
      }
   }

   @Override
   public double getFontHeight() {
      return this.ӌ;
   }

   private double ǻ(int var1, class_2583 var2) {
      String[] var5 = ѭ();
      Ț var7 = this;
      if (var5 != null && var7.ϓ == null) {
         return 0.0;
      }

      ƙ var6 = ϗ((int)var7, Қ(var2));
      ȿ var8;
      ȿ var10003 = var8 = (ȿ)Map.get(var6);
      if (var5 != null) {
         if (var10003 != null) {
            return ȿ.д();
         }

         Map.computeIfAbsent(var6, var7::Ý);
      }

      return Double.doubleValue();
   }

   private int Қ(class_2583 var1) {
      String[] var10000 = ѭ();
      I var10001 = 2 & 5;
      boolean var10003 = true;
      Object var6 = var10001;
      String[] var4 = var10000;
      var10001 = class_2583.method_10984();
      if (var4 != null) {
         if (var10001 != false) {
            var6 |= 2 ^ 3;
         }

         var10001 = var1;
         class_2583.method_10966();
      }

      if (var4 != null) {
         if (var10001 != false) {
            boolean var8 = true;
            var6 |= 2;
         }

         var10001 = (I)var6;
      }

      return (int)var10001;
   }

   private boolean ü() {
      Ț var4 = this;
      String[] var10000 = ѭ();
      Object var5 = var4.Ի;
      String[] var3 = var10000;

      label30:
      while (true) {
         Object var6;
         if (var5 <= 0) {
            var6 = 512;
            boolean var10002 = true;
         } else {
            boolean var10003 = true;
            var6 = var5 * 2;
         }

         do {
            var5 = var6;
            Ț var7 = (Ț)var5;
            if (var3 != null) {
               boolean var11 = true;
               if (var5 > 4096) {
                  int var8 = 3 >> 2;
                  boolean var10 = true;
                  return (var8 != 0);
               }

               var7 = var4;
               Ϣ((int)var5);
            }

            if (var7 == 0) {
               continue label30;
            }

            var6 = 3 >> 1;
            int var9 = 3 >> 1;
         } while (var3 == null);

         return (boolean)var6;
      }
   }

   static {
      String[] var10000 = new String[5];
      Ȭ(var10000);
   }

   private Font Ј(int var1) {
      int var2 = var1;
      Ț var3 = this;
      return Map.computeIfAbsent(var2, var1x -> {
         Ț var5 = this;
         String[] var10000 = ѭ();
         Object var10001 = 3 >> 2;
         boolean var10003 = true;
         int var6 = (int)var10001;
         String[] var4 = var10000;
         var10001 = Integer.intValue();
         int var10004 = 5 >> 2;
         var10001 &= 5 >> 2;
         if (var4 != null) {
            if (var10001 != 0) {
               var6 |= 3 & 5;
            }

            var10001 = var1x;
            int var10002 = Integer.intValue();
            boolean var10005 = true;
            var10002 &= 2;
         }

         if (var4 != null) {
            if (var10001 == false) {
               return Font.deriveFont(var6, (float)(var5.О / 2.0 * 4.0));
            }

            boolean var11 = true;
            var10001 = var6 | 2;
         }

         var6 = (int)var10001;
         return Font.deriveFont(var12, (float)(var5.О / 2.0 * 4.0));
      });
   }

   private double Ý(ƙ var1) {
      ƙ var11 = var1;
      String var10001 = new String();
      this(Character.toChars(ƙ.ԇ()));
      String var4 = var10001;
      Font var12 = Ј(ƙ.ʅ());
      boolean var10007 = true;
      FontRenderContext var5 = new FontRenderContext(null, (3 >> 1 != 0), (3 >> 1 != 0));
      String var10 = var4;
      Font.createGlyphVector(var5, var10);
      int var10005 = 3 ^ 3;
      var10007 = true;
      GlyphVector.getGlyphMetrics(var10005);
      return GlyphMetrics.getAdvanceX() / 4.0F;
   }

   private List<Ј> Ǻ(List<Ј> var1) {
      List var12 = var1;
      ArrayList var10001 = new ArrayList();
      this(List.size());
      ArrayList var11 = var10001;
      Integer var10002 = (Integer)Setting.getValue();
      double var5 = Math.toRadians(Integer.intValue());
      Float var10004 = (Float)Setting.getValue();
      double var7 = Float.floatValue();
      double var9 = Math.cos(var5) * var7;
      var5 = Math.sin(var5) * var7;
      Integer var10006 = (Integer)Setting.getValue();
      int var16 = Integer.intValue();
      Iterator var13 = List.iterator();

      while (Iterator.hasNext()) {
         Ј var8 = (Ј)Iterator.next();
         int var10012 = Ј.Ɔ();
         boolean var10015 = true;
         int var4 = var10012 >>> 24;
         var10012 = var16 * var4;
         var10015 = true;
         var4 = var10012 / 255;
         new Ј();
         ȿ var10016 = Ј.ҋ();
         Object var10018 = Ј.Ϡ() + var9;
         double var10020 = Ј.Ȇ() + var5;
         boolean var10024 = true;
         this((ȿ)var10018, (double)var8, var10020, var4 << 24);
         List.add(var10016);
      }

      return var11;
   }

   @Override
   public boolean isBuilding() {
      return this.Ƕ;
   }

   private int ō(int var1, class_2583 var2) {
      class_5251 var3;
      if ((var3 = class_2583.method_10973()) == null) {
         return var1;
      }

      int var10001 = var1 & 0xFF000000;
      return var3 | class_5251.method_27716();
   }

   private void Ƣ() {
      String[] var3 = ѭ();
      class_1043 var10001 = ț.ԑ();
      if (var3 != null) {
         if (var10001 == null) {
            return;
         }

         ț.ԑ();
      }

      class_1043.method_4524();
   }

   private void ϓ() {
      Ț var3 = this;
      Ț var10000 = 32;
      int var10002 = 1;
      int var9 = 32;

      while (true) {
         int var10003 = 1;
         if (!(var10000 < 127)) {
            return;
         }

         var10000 = var3;
         int var10004 = 5 >> 3;
         boolean var10006 = true;
         ƙ var10001 = new ƙ(var9, var10004);
         var10002 = 3 & 4;
         var10003 = 3 >> 1;
         var9++;
         int var8 = var10002;
         ճ(var10001, (var8 != 0));
      }
   }

   @Override
   public void end() {
      String[] var3 = ѭ();
      if (var3 != null && !isBuilding()) {
         throw new IllegalStateException(ElementBase.$("\u000b{14'a,x!}+s"));
      }

      int var10003 = 3 ^ 3;
      boolean var10005 = true;
      int var8 = var10003;
      this.Ƕ = (var8 != 0);
      Object var9 = null;
      this.K = (class_332)var9;
   }

   private void ϥ() {
      int var10000 = 5 >> 3;
      Object var10005 = 2 & 5;
      Object var10007 = 2 & 5;
      Object var10009 = 2 & 5;
      Map var10022 = this.Ӗ;
      Map.clear();
      var10022 = ((Ț)var10022).ż;
      Map.clear();
      var10022 = ((Ț)var10022).գ;
      Map.clear();
      var10022 = ((Ț)var10022).Ϛ;
      Map.clear();
      ț var21 = ((Ț)var10022).ó;
      ț.ƪ((class_1011)null);
      ț var7 = var21;
      this.у = var7;
      Ț var8 = this;
      this.ϓ = var8;
      double var9 = Math.max((double)this, this.О / 2.0);
      ((Ț)null).ӌ = var9;
      double var11 = this.ӌ * 0.7777777777777778;
      ((Ț)null).Ǽ = var11;
      boolean var10016 = true;
      Ț var13 = this;
      ((Ț)1.0).Ի = (int)var13;
      boolean var10014 = true;
      Ț var14 = this;
      this.қ = (int)var14;
      boolean var10012 = true;
      Ț var15 = this;
      ((Ț)var10009).ё = (int)var15;
      boolean var10010 = true;
      Ț var16 = this;
      ((Ț)var10007).ć = (int)var16;
      boolean var10008 = true;
      Ț var17 = this;
      ((Ț)var10005).Ӹ = (int)var17;
   }

   private ȿ e(int var1, class_2583 var2) {
      class_2583 var3 = var2;
      Ț var4 = this;
      return Р((int)var4, Қ(var3));
   }

   @Override
   public void scissorBox(double var1, double var3, double var5, double var7) {
      Ŝ();
      class_332.method_44379(
         class_3532.method_15357(var1), class_3532.method_15357(var3), class_3532.method_15384(var1 + var5), class_3532.method_15384(var3 + var7)
      );
   }

   @Override
   public boolean getDefaultShadowState() {
      return this.ѩ;
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private В ī(ƙ var1) {
      double var11;
      label51: {
         ѭ();
         String var10002 = new String();
         this(Character.toChars(ƙ.ԇ()));
         String var7 = var10002;
         Font var10 = Ј(ƙ.ʅ());
         int var10009 = 1;
         FontRenderContext var28 = new FontRenderContext(null, true ^ true, true ^ true);
         String var17 = var7;
         GlyphVector var32 = Font.createGlyphVector(var28, var17);
         int var10008 = 5 >> 3;
         boolean var10010 = true;
         GlyphMetrics var8 = GlyphVector.getGlyphMetrics(var10008);
         float var18 = 0.0F;
         float var19 = 0.0F;
         Rectangle var29 = GlyphVector.getPixelBounds(var28, var19, var18);
         var10008 = 5 >> 3;
         var10010 = true;
         BufferedImage var9 = Math.max((int)var29, class_3532.method_15384(Rectangle2D.getWidth()));
         var10009 = 3 & 4;
         boolean var10011 = true;
         Font var6 = Math.max((int)var29, class_3532.method_15384(Rectangle2D.getHeight()));
         var11 = GlyphMetrics.getAdvanceX() / 4.0F;
         Map var38 = ((Ț)var8).ż;
         Map.put(var1, var11);
         Map var4 = var38;
         var10010 = (boolean)var9;
         if (var4 != null) {
            if (var9 <= 0) {
               break label51;
            }

            var10010 = (boolean)var6;
         }

         if (var4 != null) {
            if (var10010 <= 0) {
               break label51;
            }

            boolean var10013 = true;
            var10010 = (var9 + 16 != 0);
         }

         Object var30 = var10010;
         boolean var40 = true;
         int var33 = var6 + 16;
         boolean var10016 = true;
         var9 = new BufferedImage((int)var30, var33, 2);
         var6 = BufferedImage.createGraphics();

         try {
            double var41 = 8.0;
            Object var20 = RenderingHints.VALUE_TEXT_ANTIALIAS_ON;
            Graphics2D.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, var20);
            Object var21 = RenderingHints.VALUE_ANTIALIAS_ON;
            Graphics2D.setRenderingHint(RenderingHints.KEY_ANTIALIASING, var21);
            Object var22 = RenderingHints.VALUE_FRACTIONALMETRICS_ON;
            Graphics2D.setRenderingHint(RenderingHints.KEY_FRACTIONALMETRICS, var22);
            Object var23 = RenderingHints.VALUE_RENDER_QUALITY;
            Graphics2D.setRenderingHint(RenderingHints.KEY_RENDERING, var23);
            Graphics2D.setFont(var6);
            Graphics2D.setColor(Color.WHITE);
            Object var10020 = (float)(var29 - Rectangle2D.getX());
            float var24 = (float)(var29 - Rectangle2D.getY());
            double var25 = 8.0;
            Graphics2D.drawGlyphVector((GlyphVector)var10020, (float)var25, var24);
         } catch (Throwable var27) {
            Graphics2D.dispose();
            throw var6;
         }

         Graphics2D.dispose();
         new В();
         this((int)var29, (int)((Rectangle2D.getX() - 8.0) / 4.0), (double)var29, (Rectangle2D.getY() - 8.0) / 4.0, var11, var9);
         return (В)var30;
      }

      int var10012 = 3 & 4;
      boolean var10014 = true;
      int var42 = 2 & 5;
      boolean var10015 = true;
      return new В(var10012, var42, 0.0, 0.0, var11, null);
   }

   private ȿ Р(int var1, int var2) {
      String[] var5 = ѭ();
      int var11 = var2;
      Ț var14 = this;
      if (var5 != null && var14.ϓ == null) {
         return ȿ.Ӭ;
      }

      ƙ var13 = ϗ(var1, var11);
      ȿ var12;
      Object var10002 = var12 = (ȿ)Map.get(var13);
      if (var5 != null) {
         if (var10002 != null) {
            return var12;
         }

         var10002 = var14;
         int var10 = 5 >> 2;
         ճ(var13, (var10 != 0));
         var12 = (ȿ)Map.get(var13);
      }

      if (var5 != null) {
         if (var10002 != null) {
            return var12;
         }

         var10002 = ȿ.Ӭ;
      }

      return (ȿ)var10002;
   }

   private ǿ ȕ(String var1) {
      Ț var5 = this;
      ѭ();
      ArrayList var10001 = new ArrayList();
      this(String.length());
      ArrayList var17 = var10001;
      double var6 = 0.0;
      ArrayList var4 = var10001;
      double var8 = Double.POSITIVE_INFINITY;
      double var10 = Double.POSITIVE_INFINITY;
      double var12 = Double.NEGATIVE_INFINITY;
      double var14 = Double.NEGATIVE_INFINITY;
      int var20 = 2 & 5;
      boolean var10003 = true;
      int var16 = var20;

      double var21;
      while (true) {
         if (var1 < String.length()) {
            int var18 = String.codePointAt(var16);
            var16 += Character.charCount(var18);
            int var10005 = 5 >> 3;
            boolean var10007 = true;
            ȿ var19 = Р(var18, var10005);
            var21 = (double)ȿ.ͼ();
            if (var4 != null) {
               if (var4 != null) {
                  if (var21 != false) {
                     List.add(new Ҁ(var19, var6));
                     var8 = Math.min(var6, var19 + ȿ.Đ());
                     var10 = Math.min(var5.Ǽ, var19 + ȿ.ϛ());
                     var12 = Math.max(var19 + ȿ.Đ(), var19 + ȿ.Ǚ());
                     var14 = Math.max(var19 + ȿ.ϛ(), var19 + ȿ.Å());
                  }

                  var21 = var6;
                  var6 = var19 + ȿ.д();
               }
               continue;
            }
         } else {
            if (var4 == null) {
               break;
            }

            Double.isFinite(var8);
         }

         if (var21 != false) {
            return new ǿ(List.copyOf(var17), var6, var8, var10, var12, var14);
         }

         var21 = var14 = 0.0;
         var12 = 0.0;
         var10 = 0.0;
         break;
      }

      var8 = var21;
      return new ǿ(List.copyOf(var17), var6, var8, var10, var12, var14);
   }

   private boolean Ϣ(int var1) {
      int var29 = var1;
      Ț var31 = this;
      ѭ();
      int var10006 = 3 & 4;
      int var10008 = 1;
      class_1011 var5 = new class_1011(class_1012.field_4997, var29, var29, (var10006 != 0));
      boolean var10004 = true;
      var10004 = true;
      var10006 = 3 ^ 3;
      int var10003 = 3 ^ 3;
      int var10009 = 1;
      class_1011.method_4326(var10003, var10006, var29, var29, var10006);
      int var12 = var31.Ի;
      int var7 = var31.қ;
      int var8 = var31.ё;
      Object var9 = var31.ć;
      int var10 = var31.Ӹ;
      HashMap var11 = new HashMap<>(var31.Ӗ);
      Map var37 = var31.Ӗ;
      Map.clear();
      int var17 = var29;
      ((Ț)var37).Ի = var17;
      int var18 = var29;
      var31.қ = var18;
      int var10007 = 3 >> 2;
      var10009 = true;
      int var19 = var10007;
      var31.ё = var19;
      var10006 = 3 >> 2;
      var10008 = true;
      int var20 = var10006;
      var31.ć = var20;
      int var10005 = 3 & 4;
      boolean var36 = true;
      int var21 = var10005;
      var31.Ӹ = var21;
      Set var33 = Map.entrySet();
      Iterator var30 = Set.iterator();
      Set var4 = var33;

      while (Iterator.hasNext()) {
         Entry var6 = (Entry)Iterator.next();
         ƙ var39 = (ƙ)Entry.getKey();
         В var10010 = (В)Entry.getValue();
         class_1011 var22 = var5;
         В var23 = var10010;
         var10009 = Ɂ((ƙ)var6, var23, var22);

         while (var10009 == 0) {
            var10009 = 3 & 4;
            class_1011.close();
            Map var10021 = var31.Ӗ;
            Map.clear();
            var10021 = ((Ț)var10021).Ӗ;
            Map.putAll(var11);
            Map var24 = var10021;
            var31.Ի = (int)var24;
            int var25 = var12;
            var31.қ = var25;
            int var26 = var7;
            var31.ё = var26;
            int var27 = var8;
            var31.ć = var27;
            int var28 = var10;
            ((Ț)var9).Ӹ = var28;
            boolean var10014 = true;
            if (var4 != null) {
               return (boolean)var31;
            }
         }
      }

      ț.ƪ(var5);
      var10008 = 4 ^ 5;
      return true ^ true;
   }

   private Ғ ʷ(class_5481 var1, double var2, double var4, int var6) {
      Ț var10 = this;
      ArrayList var9 = new ArrayList();
      int var10002 = 2 ^ 3;
      double[] var10000 = new double[2 ^ 3];
      int var20 = 1;
      var20 = 3 & 4;
      boolean var10004 = true;
      var10000[var20] = var2;
      double[] var19 = var10000;
      int var18 = var6;
      double var16 = var4;
      ArrayList var15 = var9;
      double var13 = var2;
      double[] var12 = var19;
      Ț var11 = var10;
      class_5481.accept((var8, var9x, var10x) -> var11.lambda$collectGlyphRuns$3(var12, var13, var15, var16, var18, var8, var9x, var10x));
      int var10005 = 3 ^ 3;
      boolean var10007 = true;
      return new Ғ(var9, var19[var10005]);
   }

   private class_8030 Ь(ǿ var1, double var2, double var4, boolean var6) {
      double var10;
      double var12;
      label14: {
         ǿ var16 = var1;
         var10 = var16 + ǿ.վ();
         ѭ();
         var12 = var16 + ǿ.Ĥ();
         double var9 = var4;
         var2 = var16 + ǿ.Ċ();
         double var10004 = var16 + ǿ.ɰ();
         if (var9 != null) {
            var4 = var10004;
            if (!var6) {
               break label14;
            }

            var10004 = 1.0;
            Math.max((double)((Float)Setting.getValue()), Float.floatValue());
         }

         double var14 = var10004;
         var10 -= var14;
         var12 -= var14;
         var2 += var14;
         var4 += var14;
      }

      new class_8030(
         class_3532.method_15357(var10), class_3532.method_15357(var12), class_3532.method_15384(var2 - var10), class_3532.method_15384(var4 - var12)
      );
      return class_8030.method_71523((Matrix3x2fc)class_332.method_51448());
   }

   @Override
   public void begin(class_332 var1) {
      String[] var4 = ѭ();
      class_332 var12 = var1;
      Ț var13 = this;
      if (var4 != null && isBuilding()) {
         throw new IllegalStateException(ContextAction.$("h\u001d[\u0014H\u0015PQK\u0004@\u001dM\u0018G\u0016"));
      }

      int var10001 = 2 ^ 3;
      int var10003 = 2 ^ 3;
      class_332 var9 = var12;
      var13.K = var9;
      boolean var10005 = true;
      int var10 = var10003;
      var13.Ƕ = (var10 != 0);
      boolean var14 = true;
      int var11 = var10001;
      var13.ѩ = (var11 != 0);
      if (var4 == null) {
         Setting.Ǭ(!Setting.ϓ());
      }
   }

   private boolean Ɂ(ƙ var1, В var2, class_1011 var3) {
      String[] var6 = ѭ();
      В var20 = var2;
      Ț var21 = this;
      int var10001 = В.Ѳ();
      if (var6 != null) {
         if (var10001 != 0) {
            if (var3 != null) {
               int var10002 = В.H();
               if (var6 == null) {
                  return (boolean)var20;
               }

               if (var10002 <= var21.Ի) {
                  int var10003 = В.Ϸ();
                  if (var6 == null) {
                     return (boolean)var20;
                  }

                  if (var10003 <= var21.қ) {
                     Object var7 = var21.ё;
                     Object var8 = var21.ć;
                     Object var9 = var21.Ӹ;
                     Ț var24 = var20 + В.H();
                     int var28 = var21.Ի;
                     if (var6 != null) {
                        if (var24 > var21.Ի) {
                           Object var25 = 2 & 5;
                           boolean var29 = true;
                           var7 = var25;
                           var8 += var9;
                           var25 = 3 >> 2;
                           var29 = true;
                        }

                        var24 = (Ț)var8;
                        var28 = var20 + В.Ϸ();
                     }

                     if (var6 != null) {
                        if (var24 > var28) {
                           int var27 = 5 >> 3;
                           boolean var31 = true;
                           return (var27 != 0);
                        }

                        var24 = var21;
                        Object var14 = var8;
                        Object var15 = var7;
                        class_1011 var16 = var3;
                        x(var20, var16, (int)var15, (int)var14);
                        new ȿ();
                        В.H();
                        Object var10014 = В.Ϸ();
                        this((int)В.Е(), (int)var20, (int)В.C(), (int)var20, В.H() / 4.0, (double)var20, В.Ϸ() / 4.0, (double)var20, В.ҙ());
                        Map.put(var20, var10014);
                        int var17 = var20 + В.H();
                        ((Ț)var7).ё = var17;
                        Ț var18 = var21;
                        ((Ț)var8).ć = (int)var18;
                        int var19 = Math.max((int)var20, В.Ϸ());
                        var21.Ӹ = var19;
                        int var10016 = 4 ^ 5;
                     }

                     return (boolean)var24;
                  }
               }
            }

            boolean var23 = true;
            return false;
         }

         var10001 = 4 ^ 5;
         ȿ var10004 = new ȿ();
         boolean var10007 = true;
         var10007 = true;
         int var10006 = 5 >> 3;
         int var10008 = 1;
         var10008 = 3 & 4;
         boolean var10011 = true;
         this(var10008, var10006, var10008, (int)0.0, 0.0, 0.0, 0.0, (double)var20, В.ҙ());
         Map.put(var10004, var10004);
         boolean var10005 = true;
      }

      return (var10001 != 0);
   }

   private void x(В var1, class_1011 var2, int var3, int var4) {
      ѭ();
      BufferedImage var8 = В.Ԇ();
      В var7 = var1;
      int var10001 = 3 & 4;
      boolean var10003 = true;
      int var9 = var10001;

      label26:
      while (var1 < В.Ϸ()) {
         int var10002 = 5 >> 3;
         int var10004 = 1;
         int var11 = var10002;

         while (var1 < В.H()) {
            var10004 = var3 + var11;
            class_1011.method_61941(var4 + var9, (int)var8, BufferedImage.getRGB(var11++, var9));
            if (var7 == null) {
               continue label26;
            }
         }

         var9++;
      }
   }

   private void օ(ǿ var1, double var2, double var4, int var6, boolean var7) {
      String[] var10 = ѭ();
      Ț var11 = this;
      if (var10 == null || ț.ԑ() != null) {
         boolean var26 = var7;
         double var28 = var4;
         double var30 = var2;
         class_8030 var32 = Ь(var1, var30, var28, var26);
         Matrix3x2f var10004 = new Matrix3x2f();
         this(class_332.method_51448());
         Matrix3x2f var12 = var10004;
         RenderSystem.getSamplerCache();
         class_12137 var13 = class_12136.method_75294(FilterMode.LINEAR);
         ț.ԑ();
         GpuTextureView var10006 = class_1043.method_71659();
         class_12137 var31 = var13;
         class_11231 var34 = class_11231.method_70900(var10006, var31);
         IMixinGuiGraphics.getScissorStack();
         class_8030 var14;
         class_8030 var10007 = var14 = class_8214.method_70863();
         if (var10 != null) {
            if (var10007 != null) {
               var10007 = var14;
               class_8030.method_49701(var32);
            } else {
               var10007 = var32;
            }
         }

         class_8030 var15 = var10007;
         if (var10 != null) {
            if (var15 == null) {
               return;
            }

            Setting.getValue();
         }

         double var16 = Math.toRadians(Integer.intValue());
         Float var10009 = (Float)Setting.getValue();
         double var18 = Float.floatValue();
         double var20 = Math.cos(var16) * var18;
         var16 = Math.sin(var16) * var18;
         Integer var10011 = (Integer)Setting.getValue();
         int var10012 = Integer.intValue();
         boolean var10016 = true;
         var10012 *= var6 >>> 24;
         boolean var10015 = true;
         int var33 = var10012 / 255;
         IMixinGuiGraphics.getGuiRenderState();
         float var10022 = (float)var2;
         float var10023 = (float)(var4 + var11.Ǽ);
         float var10026 = (float)var20;
         float var10027 = (float)var16;
         boolean var10031 = true;
         class_11246.method_70919(
            new Γ(class_10799.field_56883, var34, var14, var15, var12, var1, var10022, var10023, var6, var7, var10026, var10027, var33 << 24, var11.Ի, var11.қ)
         );
      }
   }

   private void ɦ() {
      double var7 = Math.max(1.0, this.О / 2.0);
      this.ӌ = var7;
      double var9 = this.ӌ * 0.7777777777777778;
      this.Ǽ = var9;
   }

   @Override
   public double drawString(class_4587 var1, String var2, double var3, double var5, int var7, boolean var8) {
      String[] var11 = ѭ();
      String var29 = var2;
      Ț var31 = this;
      if (var11 == null || var29 != null) {
         Object var10001 = String.isEmpty();
         if (var11 != null) {
            if (var10001 != 0) {
               return (double)var3;
            }

            var10001 = class_2477.method_10517();
            class_2477.method_29428();
         }

         label60: {
            if (var11 != null) {
               if (var10001 != 0) {
                  break label60;
               }

               var10001 = var29;
               boolean var10004 = true;
               String.indexOf(10);
            }

            if (var11 != null) {
               if (var10001 >= 0) {
                  break label60;
               }

               var10001 = var29;
               boolean var32 = true;
               String.indexOf(167);
            }

            if (var10001 < 0) {
               Ŝ();
               Ҋ((String)var31);
               ǿ var30 = ȕ(var29);
               ǿ.é();
               if (List.isEmpty()) {
                  return var30 + ǿ.ϑ();
               }

               int var10011 = κ(var7);
               boolean var23 = var8;
               int var24 = var10011;
               Ț var26 = var31;
               double var28 = var5;
               օ((ǿ)var3, var28, (double)var26, var24, var23);
               return var30 + ǿ.ϑ();
            }
         }

         class_2477 var10003 = class_2477.method_10517();
         class_5481 var33 = class_2477.method_30934(class_5348.method_29430(var29));
         boolean var16 = var8;
         int var17 = var7;
         double var19 = var5;
         Object var21 = var3;
         class_5481 var22 = var33;
         return drawString((class_4587)var10003, var22, (double)var21, var19, var17, var16);
      } else {
         return (double)var3;
      }
   }

   private class_8030 ղ(List<Ј> var1, boolean var2) {
      double var6 = Double.POSITIVE_INFINITY;
      double var8 = Double.POSITIVE_INFINITY;
      String[] var10000 = ѭ();
      double var10 = Double.NEGATIVE_INFINITY;
      String[] var5 = var10000;
      double var12 = Double.NEGATIVE_INFINITY;
      Iterator var14 = List.iterator();

      Iterator var10010;
      while (true) {
         if (Iterator.hasNext()) {
            Ј var10003 = (Ј)Iterator.next();
            ȿ var24 = Ј.ҋ();
            Ј.Ϡ();
            double var16 = var24 + ȿ.Đ();
            Ј.Ȇ();
            double var18 = var24 + ȿ.ϛ();
            double var20 = var24 + ȿ.Ǚ();
            double var22 = var24 + ȿ.Å();
            var6 = Math.min(var6, var16);
            var8 = Math.min(var8, var18);
            var10 = Math.max(var10, var20);
            var12 = Math.max(var12, var22);
            if (var5 != null) {
               var10010 = var14;
               continue;
            }
         } else {
            boolean var10002 = Double.isFinite(var6);
            if (var5 == null) {
               break;
            }

            if (!var10002) {
               return class_8030.method_48248();
            }
         }

         var10010 = (Iterator)var2;
         break;
      }

      if (var10010 != false) {
         double var26 = 1.0;
         double var25 = Math.max((double)((Float)Setting.getValue()), Float.floatValue());
         var6 -= var25;
         var8 -= var25;
         var10 += var25;
         var12 += var25;
      }

      new class_8030(class_3532.method_15357(var6), class_3532.method_15357(var8), class_3532.method_15384(var10 - var6), class_3532.method_15384(var12 - var8));
      return class_8030.method_71523((Matrix3x2fc)class_332.method_51448());
   }

   private ƙ ϗ(int var1, int var2) {
      ѭ();
      int var7 = var1;
      if (!Font.canDisplay(var1)) {
         boolean var10003 = true;
         var7 = 63;
      }

      return new ƙ(var7, var2);
   }

   private void ǒ(class_5481 var1) {
      Ț var5 = this;
      String[] var10000 = ѭ();
      ArrayList var15 = new ArrayList();
      String[] var4 = var10000;
      HashSet var6 = new HashSet();
      ArrayList var14 = var15;
      HashSet var13 = var6;
      Ț var12 = var5;
      class_5481.accept((var3, var4x, var5x) -> var12.lambda$prepareGlyphs$2(var13, var14, var3, var4x, var5x));
      if (var4 == null || !List.isEmpty()) {
         Iterator var17 = List.iterator();

         while (true) {
            if (!Iterator.hasNext()) {
               Ƣ();
               break;
            }

            ƙ var16 = (ƙ)Iterator.next();
            if (var4 == null) {
               break;
            }

            int var10007 = 3 >> 2;
            boolean var10009 = true;
            int var11 = var10007;
            ճ(var16, (var11 != 0));
         }
      }
   }

   @Override
   public double drawWrappedText(class_4587 var1, class_5348 var2, double var3, double var5, int var7, boolean var8, double var9, double var11) {
      class_5348 var30 = var2;
      Ț var32 = this;
      double var15 = 0.0;
      int var10002 = class_3532.method_15384(var9);
      class_2583 var21 = class_2583.field_24360;
      int var22 = var10002;
      class_5225.method_27495(var30, var22, var21);
      Iterator var31 = List.iterator();

      while (Iterator.hasNext()) {
         class_5348 var33 = (class_5348)Iterator.next();
         class_2477 var10007 = class_2477.method_10517();
         class_5481 var10008 = class_2477.method_30934(var33);
         double var10010 = var5 + var15;
         boolean var23 = var8;
         int var24 = var7;
         double var26 = var10010;
         double var28 = var3;
         class_5481 var29 = var10008;
         drawString((class_4587)var10007, var29, var28, var26, var24, var23);
         var15 = var32 + (getFontHeight() + var11);
      }

      return var15;
   }

   @Override
   public double getStringWidth(String var1) {
      String[] var4 = ѭ();
      String var5 = var1;
      Ț var6 = this;
      return (var4 == null || var5 != null) && !String.isEmpty() && (var4 == null || var6.ϓ != null) ? class_5225.method_27482(var5) : 0.0;
   }

   public Ț() {
      this.ż = new HashMap<>();
      this.գ = new LinkedHashMap<>();
      this.Ϛ = new HashMap<>();
      this.ó = new ț();
      this.Ȍ = new class_5225((var1, var2) -> {
         class_2583 var3 = var2;
         return (float)ǻ(var1, var3);
      });
      int var10001 = 5 >> 3;
      int var10003 = 3 ^ 3;
      int var10005 = 3 ^ 3;
      int var10007 = 3 >> 2;
      int var10009 = 3 >> 2;
      int var10017 = 4 ^ 5;
      int var10019 = 3 >> 2;
      boolean var10021 = true;
      int var7 = var10019;
      this.Ƕ = (var7 != 0);
      boolean var24 = true;
      int var8 = var10017;
      this.ѩ = (var8 != 0);
      boolean var23 = true;
      int var9 = 18;
      this.О = var9;
      double var10 = 9.0;
      this.ӌ = var10;
      double var12 = 7.0;
      this.Ǽ = var12;
      boolean var10011 = true;
      int var14 = var10009;
      this.Ի = var14;
      boolean var22 = true;
      int var15 = var10007;
      this.қ = var15;
      boolean var21 = true;
      int var16 = var10005;
      this.ё = var16;
      boolean var20 = true;
      int var17 = var10003;
      this.ć = var17;
      boolean var19 = true;
      int var18 = var10001;
      this.Ӹ = var18;
   }

   @Override
   public double drawString(class_4587 var1, class_5481 var2, double var3, double var5, int var7, boolean var8) {
      String[] var11 = ѭ();
      Ț var26 = this;
      Ŝ();
      if (var26 == null) {
         return var3;
      } else {
         ǒ(var2);
         int var16 = κ(var7);
         Ț var18 = var26;
         double var20 = var5;
         Ғ var25 = ʷ((class_5481)var26, var20, (double)var18, var16);
         Ғ.ϙ();
         if (List.isEmpty()) {
            return Ғ.ƾ();
         } else if (var8) {
            List var27 = Ǻ(Ғ.ϙ());
            new ArrayList();
            Object var29 = List.size();
            this(Ғ.ϙ() + List.size());
            Object var28 = var29;
            List.addAll(var27);
            List.addAll(Ғ.ϙ());
            int var21 = 3 >> 1;
            class_8030 var22 = ղ((List<Ј>)var28, (var21 != 0));
            Ѽ((List<Ј>)var26, var22);
            return Ғ.ƾ();
         } else {
            Ғ.ϙ();
            List var10011 = Ғ.ϙ();
            int var10012 = 3 >> 2;
            boolean var10014 = true;
            int var23 = var10012;
            class_8030 var24 = ղ(var10011, (var23 != 0));
            Ѽ((List<Ј>)var25, var24);
            return Ғ.ƾ();
         }
      }
   }

   @Override
   public double drawWrappedText(class_4587 var1, String var2, double var3, double var5, int var7, boolean var8, double var9, double var11) {
      boolean var29 = var8;
      class_5348 var10002 = class_5348.method_29430(var2);
      double var19 = var11;
      double var21 = var9;
      boolean var22 = var29;
      int var23 = var7;
      double var25 = var5;
      double var27 = var3;
      class_5348 var28 = var10002;
      return drawWrappedText(var1, var28, var27, var25, var23, var22, var21, var19);
   }

   public void Ƀ(ē var1, int var2) {
      Object var15;
      String[] var5 = ѭ();
      this = var1;
      var14 = this;
      var15 = this;
      label38:
      if (var5 != null) {
         if (this != null) {
            var15 = this;
            if (var5 == null) {
               break label38;
            }

            if (ē.equals(var14.у) && var2 == var14.О) {
               return;
            }
         }

         var15 = var14;
         ϥ();
         Ț var10 = var14;
         this.у = var10;
         Ț var11 = var14;
         ((Ț)var2).О = (int)var11;
         if (var5 == null) {
            return;
         }
      }

      if (var15 != null) {
         int var10003 = 512;
         Font var12 = ē.Ĺ();
         this.ϓ = var12;
         ɦ();
         boolean var10007 = true;
         ƕ((int)var14);
         ϓ();
         Ƣ();
      }
   }

   private void Ҋ(String var1) {
      ArrayList var7 = new ArrayList();
      HashSet var8 = new HashSet();
      String[] var10000 = ѭ();
      int var10001 = 3 ^ 3;
      boolean var10003 = true;
      int var15 = var10001;
      String[] var4 = var10000;

      label65: {
         String var10002;
         while (true) {
            if (var1 < String.length()) {
               var10002 = var1;
               int var6 = String.codePointAt(var15);
               var15 += Character.charCount(var6);
               int var10005 = 3 >> 2;
               boolean var10007 = true;
               ƙ var9 = ϗ(var6, var10005);
               HashSet var10004 = Map.containsKey(var9);
               if (var4 == null) {
                  break;
               }

               if (var4 != null) {
                  if (var10004 != false) {
                     continue;
                  }

                  var10004 = var8;
                  Set.add(var9);
               }

               if (var4 != null) {
                  if (var10004 == false) {
                     continue;
                  }

                  List.add(var9);
               }

               if (var4 != null) {
                  continue;
               }
            }

            if (var4 == null) {
               break label65;
            }

            var10002 = List.isEmpty();
            break;
         }

         if (var10002 != false) {
            return;
         }
      }

      Iterator var16 = List.iterator();

      while (true) {
         if (!Iterator.hasNext()) {
            Ƣ();
            break;
         }

         ƙ var17 = (ƙ)Iterator.next();
         if (var4 == null) {
            break;
         }

         int var18 = 2 & 5;
         boolean var10009 = true;
         int var14 = var18;
         ճ(var17, (var14 != 0));
      }
   }

   private void Ѽ(List<Ј> var1, class_8030 var2) {
      String[] var5 = ѭ();
      Ț var6 = this;
      if (!List.isEmpty() && ț.ԑ() != null) {
         Matrix3x2f var10003 = new Matrix3x2f();
         this(class_332.method_51448());
         Matrix3x2f var7 = var10003;
         RenderSystem.getSamplerCache();
         class_12137 var15 = class_12136.method_75294(FilterMode.LINEAR);
         ț.ԑ();
         GpuTextureView var10007 = class_1043.method_71659();
         class_12137 var14 = var15;
         class_11231 var16 = class_11231.method_70900(var10007, var14);
         IMixinGuiGraphics.getScissorStack();
         class_8030 var8;
         class_8030 var10008 = var8 = class_8214.method_70863();
         if (var5 != null) {
            if (var10008 != null) {
               var10008 = var8;
               class_8030.method_49701(var2);
            } else {
               var10008 = var2;
            }
         }

         class_8030 var9 = var10008;
         if (var5 != null) {
            if (var9 == null) {
               return;
            }

            IMixinGuiGraphics.getGuiRenderState();
            class_11246.method_70919(new Г(class_10799.field_56883, var16, var8, var9, var7, var6.Ի, var6.қ, List.copyOf(var1)));
         }
      }
   }

   private void ƕ(int var1) {
      int var14 = var1;
      Ț var15 = this;
      int var10005 = 5 >> 3;
      int var10007 = 1;
      class_1011 var4 = new class_1011(class_1012.field_4997, var14, var14, (var10005 != 0));
      boolean var10002 = true;
      var10002 = true;
      int var10004 = 2 & 5;
      int var10001 = 2 & 5;
      var10007 = true;
      class_1011.method_4326(var10001, var10004, var14, var14, var10004);
      int var10003 = 2 & 5;
      var10005 = 3 >> 2;
      var10007 = 3 >> 2;
      int var9;
      int var10009 = var9 = var14;
      var15.Ի = var9;
      int var10 = var10009;
      var15.қ = var10;
      boolean var22 = true;
      int var11 = var10007;
      var15.ё = var11;
      boolean var21 = true;
      int var12 = var10005;
      var15.ć = var12;
      boolean var18 = true;
      int var13 = var10003;
      var15.Ӹ = var13;
      ț.ƪ(var4);
   }

   @Override
   public void popScissorBox() {
      Ŝ();
      class_332.method_44380();
   }

   private void ճ(ƙ var1, boolean var2) {
      String[] var5 = ѭ();
      ƙ var14 = var1;
      Ț var15 = this;
      Object var16 = var15;
      if (var5 != null) {
         var16 = var15.գ;
         if (Map.containsKey(var14)) {
            return;
         }
      }

      if (var5 == null || ((Ț)var16).ϓ != null) {
         В var6 = ī(var14);
         Map.put(var14, var6);
         int var10004 = 3 >> 2;
         boolean var10006 = true;
         int var7 = var10004;
         class_1011 var12 = ƈ();
         Ț var13 = var15;
         var10004 = Ɂ((ƙ)var6, (В)var13, var12);
         if (var5 != null) {
            if (var10004 == 0) {
               int var10005 = ü();
               if (var5 != null) {
                  if (var10005 == 0) {
                     Map.remove(var14);
                     Map.put(var14, ȿ.Ӭ);
                     return;
                  }

                  var10005 = 1;
                  boolean var10007 = true;
               }

               var7 = var10005;
            }

            var10004 = var2;
         }

         if (var5 != null) {
            if (var10004 == 0) {
               return;
            }

            var10004 = var7;
         }

         if (var10004 == 0) {
            Ƣ();
         }
      }
   }

   private int κ(int var1) {
      String[] var4 = ѭ();
      int var5 = var1;
      return (var5 & -67108864) == 0 ? var5 | 0xFF000000 : var5;
   }

   public static void Ȭ(String[] var0) {
      ն = var0;
   }

   public static String[] ѭ() {
      return ն;
   }

   private static IllegalStateException a(IllegalStateException var0) {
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
