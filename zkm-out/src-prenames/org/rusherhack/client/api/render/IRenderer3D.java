package org.rusherhack.client.api.render;

import net.minecraft.class_12075;
import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_241;
import net.minecraft.class_243;
import net.minecraft.class_265;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_4599;
import net.minecraft.class_757;
import net.minecraft.class_4597.class_4598;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.utils.EntityUtils;
import org.rusherhack.core.utils.ColorUtils;

public interface IRenderer3D {
   default void drawBox(class_2338 var1, boolean var2, boolean var3, int var4, int var5) {
      int var18 = var5;
      int var12 = var18;
      int var13 = var4;
      boolean var14 = var3;
      boolean var15 = var2;
      double var17 = 0.0;
      drawBox(var1, var17, var15, var14, var13, var12);
   }

   default void drawShape(class_265 var1, double var2, double var4, double var6, boolean var8, boolean var9, int var10) {
      int var27 = var10;
      int var17 = ColorUtils.transparency(var27, 1.0F);
      int var18 = var27;
      boolean var19 = var9;
      boolean var20 = var8;
      double var22 = var6;
      double var24 = var4;
      double var26 = var2;
      drawShape(var1, var26, var24, var22, var20, var19, var18, var17);
   }

   default void drawBox(double var1, double var3, double var5, double var7, double var9, double var11, boolean var13, boolean var14, int var15, int var16) {
      int var17 = var16;
      drawBox(var1, var3, var5, var7, var9, var11, var13, var14, 1.0F, var15, var17);
   }

   default void drawPlane(
      double param1, double param3, double param5, double param7, double param9, class_2350 param11, boolean param12, boolean param13, int param14, int param15
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IllegalStateException: Invalid switch case set: [[const(1), const(2)], [const(3)], [const(4)], [const(5)], [const(6)], [null]] for selector of type Lnet/minecraft/class_2350;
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
      // 00: aload 0
      // 01: iload 15
      // 03: istore 0
      // 04: astore 15
      // 06: getstatic org/rusherhack/client/api/render/IRenderer3D$1.$SwitchMap$net$minecraft$core$Direction [I
      // 09: aload 11
      // 0b: invokestatic net/minecraft/class_2350.ordinal ()I
      // 0e: iaload
      // 0f: tableswitch 186 1 6 37 37 82 106 133 160
      // 34: aload 15
      // 36: goto 40
      // 39: checkcast net/minecraft/class_151
      // 3c: invokestatic org/rusherhack/client/api/render/IRenderer3D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3f: athrow
      // 40: bipush 0
      // 41: ifne ac
      // 44: dload 1
      // 45: dload 3
      // 46: dload 5
      // 48: dload 7
      // 4a: ldc2_w 0.01
      // 4d: dload 9
      // 4f: iload 12
      // 51: iload 13
      // 53: iload 14
      // 55: iload 0
      // 56: invokestatic org/rusherhack/client/api/render/IRenderer3D.drawBox (DDDDDDZZII)V
      // 59: return
      // 5a: checkcast net/minecraft/class_151
      // 5d: invokestatic org/rusherhack/client/api/render/IRenderer3D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 60: athrow
      // 61: aload 15
      // 63: dload 1
      // 64: dload 3
      // 65: dload 5
      // 67: dload 7
      // 69: dload 9
      // 6b: ldc2_w 0.01
      // 6e: iload 12
      // 70: iload 13
      // 72: iload 14
      // 74: iload 0
      // 75: invokestatic org/rusherhack/client/api/render/IRenderer3D.drawBox (DDDDDDZZII)V
      // 78: return
      // 79: aload 15
      // 7b: dload 1
      // 7c: dload 3
      // 7d: dload 5
      // 7f: dload 9
      // 81: dadd
      // 82: dload 7
      // 84: dload 9
      // 86: ldc2_w 0.01
      // 89: iload 12
      // 8b: iload 13
      // 8d: iload 14
      // 8f: iload 0
      // 90: invokestatic org/rusherhack/client/api/render/IRenderer3D.drawBox (DDDDDDZZII)V
      // 93: return
      // 94: aload 15
      // 96: dload 1
      // 97: dload 3
      // 98: dload 5
      // 9a: ldc2_w 0.01
      // 9d: dload 9
      // 9f: dload 7
      // a1: iload 12
      // a3: iload 13
      // a5: iload 14
      // a7: iload 0
      // a8: invokestatic org/rusherhack/client/api/render/IRenderer3D.drawBox (DDDDDDZZII)V
      // ab: return
      // ac: goto 40
      // af: aload 15
      // b1: dload 1
      // b2: dload 9
      // b4: dadd
      // b5: dload 3
      // b6: dload 5
      // b8: ldc2_w 0.01
      // bb: dload 9
      // bd: dload 7
      // bf: iload 12
      // c1: iload 13
      // c3: iload 14
      // c5: iload 0
      // c6: invokestatic org/rusherhack/client/api/render/IRenderer3D.drawBox (DDDDDDZZII)V
      // c9: return
   }

   class_241 projectToScreen(class_243 var1);

   default void drawQuad(
      double var1,
      double var3,
      double var5,
      double var7,
      double var9,
      double var11,
      double var13,
      double var15,
      double var17,
      double var19,
      double var21,
      double var23,
      int var25
   ) {
      int var26 = var25;
      drawQuad(var1, var3, var5, var26, var7, var9, var11, var26, var13, var15, var17, var26, var19, var21, var23, var26);
   }

   default void drawBox(class_1297 var1, float var2, boolean var3, boolean var4, int var5) {
      int var17 = var5;
      int var12 = ColorUtils.transparency(var17, 1.0F);
      int var13 = var17;
      boolean var14 = var4;
      boolean var15 = var3;
      float var16 = var2;
      drawBox(var1, var16, var15, var14, var13, var12);
   }

   default void drawLine(class_243 var1, class_243 var2, int var3) {
      class_243 var4 = var2;
      drawLine(var1.field_1352, var1.field_1351, var1.field_1350, var4.field_1352, var4.field_1351, var4.field_1350, var3);
   }

   void begin(class_4587 var1, class_4598 var2, class_12075 var3);

   default void drawBox(double var1, double var3, double var5, double var7, double var9, double var11, DrawMode var13) {
      DrawMode var14 = var13;
      drawBox(
         var9,
         var11,
         (double)var14,
         (double)DrawMode.fill(),
         (double)var14,
         (double)DrawMode.outline(),
         (boolean)var14,
         (DrawMode.fillColor() != 0),
         (int)var14,
         DrawMode.outlineColor()
      );
   }

   default void drawBox(class_2338 var1, boolean var2, boolean var3, int var4) {
      int var15 = var4;
      int var11 = ColorUtils.transparency(var15, 1.0F);
      int var12 = var15;
      boolean var13 = var3;
      boolean var14 = var2;
      drawBox(var1, var14, var13, var12, var11);
   }

   void drawShape(class_265 var1, double var2, double var4, double var6, boolean var8, boolean var9, float var10, int var11, int var12);

   default void drawQuad(class_243 var1, class_243 var2, class_243 var3, class_243 var4, int var5) {
      class_243 var6 = var4;
      drawQuad(
         var1.field_1352,
         var1.field_1351,
         var1.field_1350,
         var2.field_1352,
         var2.field_1351,
         var2.field_1350,
         var3.field_1352,
         var3.field_1351,
         var3.field_1350,
         var6.field_1352,
         var6.field_1351,
         var6.field_1350,
         var5
      );
   }

   void drawBox(double var1, double var3, double var5, double var7, double var9, double var11, boolean var13, boolean var14, float var15, int var16, int var17);

   default void drawLine(class_243 var1, class_243 var2, float var3, int var4) {
      class_243 var5 = var2;
      drawLine(var1.field_1352, var1.field_1351, var1.field_1350, var5.field_1352, var5.field_1351, var5.field_1350, var3, var4);
   }

   default void drawBox(class_1297 var1, float var2, boolean var3, boolean var4, int var5, int var6) {
      class_1297 var14 = var1;
      class_1297.method_5829();
      double var10004 = -class_1297.method_23317();
      class_238 var15 = class_238.method_989(-class_1297.method_23318(), (double)var14, -class_1297.method_23321());
      float var13 = var2;
      double[] var16 = EntityUtils.interpolateEntityPosition(var14, var13);
      int var10007 = 3 >> 2;
      boolean var10009 = true;
      double var10006 = var16[var10007] + var15.field_1323;
      int var10010 = 3 >> 1;
      double var17 = var16[3 >> 1] + var15.field_1322;
      boolean var10011 = true;
      double var10008 = var16[2] + var15.field_1321;
      drawBox((double)var15, class_238.method_17939(), (double)var15, class_238.method_17940(), (double)var15, class_238.method_17941(), var3, var4, var5, var6);
   }

   default void begin(class_4587 var1, class_4598 var2) {
      class_4598 var11 = var2;
      class_757 var10003 = Globals.mc.field_1773;
      class_12075 var9 = class_757.method_72912().field_63082;
      class_757 var10 = var10003;
      begin((class_4587)var11, (class_4598)var10, var9);
   }

   default void drawBox(class_1297 var1, float var2, DrawMode var3) {
      DrawMode var15 = var3;
      DrawMode.fill();
      float var10006 = (float)DrawMode.outline();
      int var10008 = DrawMode.fillColor();
      int var10 = DrawMode.outlineColor();
      DrawMode var11 = var15;
      int var12 = var10008;
      DrawMode var13 = var15;
      float var14 = var10006;
      drawBox((class_1297)var15, var14, (boolean)var13, (var12 != 0), (int)var11, var10);
   }

   default void drawBox(class_2338 var1, DrawMode var2) {
      DrawMode var13 = var2;
      DrawMode.fill();
      Object var10005 = DrawMode.outline();
      int var10007 = DrawMode.fillColor();
      int var9 = DrawMode.outlineColor();
      DrawMode var10 = var13;
      int var11 = var10007;
      DrawMode var12 = var13;
      drawBox((class_2338)var10005, (boolean)var12, (var11 != 0), (int)var10, var9);
   }

   default void drawShape(class_265 var1, double var2, double var4, double var6, DrawMode var8) {
      DrawMode var25 = var8;
      double var10006 = (double)DrawMode.fill();
      double var10008 = (double)DrawMode.outline();
      int var10010 = DrawMode.fillColor();
      int var15 = DrawMode.outlineColor();
      DrawMode var16 = var25;
      int var17 = var10010;
      DrawMode var18 = var25;
      double var20 = var10008;
      DrawMode var22 = var25;
      double var24 = var10006;
      drawShape((class_265)var25, var24, (double)var22, var20, (boolean)var18, (var17 != 0), (int)var16, var15);
   }

   @Deprecated
   default void setLineWidth(float var1) {
   }

   default void drawBox(double var1, double var3, double var5, double var7, double var9, double var11, boolean var13, boolean var14, int var15) {
      int var16 = var15;
      drawBox(var1, var3, var5, var7, var9, var11, var13, var14, var16, ColorUtils.transparency(var16, 1.0F));
   }

   boolean isBuilding();

   void drawQuad(
      double var1,
      double var3,
      double var5,
      int var7,
      double var8,
      double var10,
      double var12,
      int var14,
      double var15,
      double var17,
      double var19,
      int var21,
      double var22,
      double var24,
      double var26,
      int var28
   );

   default void begin(class_4587 var1) {
      class_4599 var10003 = class_310.method_22940();
      class_4598 var8 = class_4599.method_23000();
      begin((class_4587)var10003, var8);
   }

   void setDepthTest(boolean var1);

   void drawLine(double var1, double var3, double var5, double var7, double var9, double var11, float var13, int var14, int var15);

   default void drawShape(class_265 var1, double var2, double var4, double var6, boolean var8, boolean var9, int var10, int var11) {
      int var29 = var11;
      int var18 = var29;
      int var19 = var10;
      float var20 = 1.0F;
      boolean var21 = var9;
      boolean var22 = var8;
      double var24 = var6;
      double var26 = var4;
      double var28 = var2;
      drawShape(var1, var28, var26, var24, var22, var21, var20, var19, var18);
   }

   void drawBox(class_2338 var1, double var2, boolean var4, boolean var5, float var6, int var7, int var8);

   default void drawPlane(double var1, double var3, double var5, double var7, double var9, class_2350 var11, DrawMode var12) {
      DrawMode var23 = var12;
      double var10008 = (double)DrawMode.fill();
      Object var10010 = DrawMode.outline();
      int var10012 = DrawMode.fillColor();
      int var19 = DrawMode.outlineColor();
      DrawMode var20 = var23;
      int var21 = var10012;
      DrawMode var22 = var23;
      drawPlane(var9, (double)var11, (double)var23, var10008, (double)var23, (class_2350)var10010, (boolean)var22, (var21 != 0), (int)var20, var19);
   }

   default void drawBox(class_2338 var1, double var2, boolean var4, boolean var5, int var6, int var7) {
      int var21 = var7;
      int var14 = var21;
      int var15 = var6;
      float var16 = 1.0F;
      boolean var17 = var5;
      boolean var18 = var4;
      double var20 = var2;
      drawBox(var1, var20, var18, var17, var16, var15, var14);
   }

   void end();

   default void drawLine(double var1, double var3, double var5, double var7, double var9, double var11, float var13, int var14) {
      int var15 = var14;
      drawLine(var1, var3, var5, var7, var9, var11, var13, var15, var15);
   }

   default void drawLine(double var1, double var3, double var5, double var7, double var9, double var11, int var13) {
      int var14 = var13;
      drawLine(var1, var3, var5, var7, var9, var11, 1.0F, var14);
   }

   default void drawPlane(double var1, double var3, double var5, double var7, double var9, class_2350 var11, boolean var12, boolean var13, int var14) {
      int var25 = var14;
      int var21 = ColorUtils.transparency(var25, 1.0F);
      int var22 = var25;
      boolean var23 = var13;
      boolean var24 = var12;
      drawPlane(var1, var3, var5, var7, var9, var11, var24, var23, var22, var21);
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }
}
