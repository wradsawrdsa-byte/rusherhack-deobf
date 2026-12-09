package org.rusherhack.client.impl.render;

import net.minecraft.class_1041;
import net.minecraft.class_12075;
import net.minecraft.class_12245;
import net.minecraft.class_12246;
import net.minecraft.class_12247;
import net.minecraft.class_1921;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_241;
import net.minecraft.class_243;
import net.minecraft.class_265;
import net.minecraft.class_310;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4604;
import net.minecraft.class_757;
import net.minecraft.class_12247.class_12248;
import net.minecraft.class_4587.class_4665;
import net.minecraft.class_4597.class_4598;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.rusherhack.client.api.render.IRenderer3D;
import org.rusherhack.client.impl.RusherhackImpl25;
import org.rusherhack.core.command.CommandUtils;

public final class Renderer3DImpl implements IRenderer3D {
   private boolean m;
   private static final class_1921 E;
   private class_4587 ϩ;
   private boolean Module_1A2A56;
   public Matrix4f Ǳ;
   private static final class_1921 Module_C74C76;
   public static final class_1921 ж;
   private static final class_1921 C_03B0;
   public Matrix4f Ѡ;
   private static final class_1921 ResizeableWindowImpl2;
   private Matrix4f ɪ;
   public static final Renderer3DImpl Render$23 = new Renderer3DImpl();
   private class_4598 Rusherhack$98;
   private final class_12075 Љ;
   public static final class_1921 Rusherhack$284;
   private class_4604 ϥ;

   private class_1921 Ǟ() {
      return this.m ? ResizeableWindowImpl2 : Module_C74C76;
   }

   public Renderer3DImpl() {
      int var10001 = 3 ^ 3;
      int var10003 = 2 & 5;
      super();
      Object var7 = null;
      this.ϩ = (class_4587)var7;
      Object var8 = null;
      this.Rusherhack$98 = (class_4598)var8;
      this.Љ = new class_12075();
      boolean var10005 = true;
      int var9 = var10003;
      this.Module_1A2A56 = (var9 != 0);
      boolean var11 = true;
      int var10 = var10001;
      this.m = (var10 != 0);
   }

   @Override
   public void setDepthTest(boolean var1) {
      boolean var9 = var1;
      Renderer3DImpl var10 = this;
      boolean var8 = var9;
      var10.m = var8;
   }

   public class_4604 Ǌ() {
      return this.ϥ;
   }

   public void RusherhackImpl11(class_4184 var1, Matrix4f var2, Matrix4f var3, Matrix4f var4, class_4604 var5) {
      class_4604 var16 = var5;
      Renderer3DImpl var17 = this;
      class_4604 var12 = var16;
      var17.ϥ = var12;
      Matrix4f var13 = var3;
      var17.Ѡ = var13;
      Matrix4f var14 = var4;
      var17.ɪ = var14;
      Matrix4f var15 = var2;
      var17.Ǳ = var15;
   }

   private class_1921 Ų() {
      return this.m ? ж : Rusherhack$284;
   }

   @Override
   public void drawLine(double var1, double var3, double var5, double var7, double var9, double var11, float var13, int var14, int var15) {
      Renderer3DImpl var19 = this;
      class_4588 var18 = class_4598.method_73477(Ų());
      class_4665 var34 = class_4587.method_23760();
      float var35 = (float)(var19.Љ.field_63078 - class_243.method_10216());
      float var2 = (float)(var19.Љ.field_63078 - class_243.method_10214());
      float var36 = (float)(var19.Љ.field_63078 - class_243.method_10215());
      float var4 = (float)(var19.Љ.field_63078 - class_243.method_10216());
      float var37 = (float)(var19.Љ.field_63078 - class_243.method_10214());
      float var6 = (float)(var19.Љ.field_63078 - class_243.method_10215());
      float var24 = var13;
      int var25 = var15;
      float var26 = var6;
      float var27 = var37;
      float var28 = var4;
      int var29 = var14;
      float var30 = var36;
      float var31 = var2;
      float var32 = var35;
      class_4665 var33 = var34;
      Module_474312(var18, var33, var32, var31, var30, var29, var28, var27, var26, var25, var24);
   }

   private void Module_474312(class_4588 var1, class_4665 var2, float var3, float var4, float var5, int var6, float var7, float var8, float var9, int var10, float var11) {
      class_4665 var27 = var2;
      new Vector3f(var7 - var3, var8 - var4, var9 - var5);
      Vector3f var14 = Vector3f.normalize();
      float var19 = var5;
      float var20 = var4;
      float var21 = var3;
      class_4588.method_56824(var27, var21, var20, var19);
      class_4588.method_39415(var6);
      Vector3f var22 = var14;
      class_4588.method_61959(var27, var22);
      class_4588.method_75298(var11);
      float var23 = var9;
      float var24 = var8;
      float var25 = var7;
      class_4588.method_56824(var27, var25, var24, var23);
      class_4588.method_39415(var10);
      Vector3f var26 = var14;
      class_4588.method_61959(var27, var26);
      class_4588.method_75298(var11);
   }

   static {
      CommandUtils.$("S8R%D?I,B&~!H#D>~~E");
      class_12247.method_75927(PipelineManager.ModuleCommand$4);
      class_12248.method_75930(class_12245.field_63976);
      class_12248 var10003 = class_12248.method_75931(class_12246.field_63980);
      class_12247 var15 = class_12248.method_75938();
      ж = class_1921.method_75940((String)var10003, var15);
      RusherhackImpl25.C_0121("u t=b'o4d>X9n;b&Xfc\ni:X1b%s=X!b&s");
      class_12247.method_75927(PipelineManager.Render$6);
      class_12248 var10005 = class_12248.method_75931(class_12246.field_63980);
      class_12247 var16 = class_12248.method_75938();
      Rusherhack$284 = class_1921.method_75940((String)var10005, var16);
      CommandUtils.$("S8R%D?I,B&~)D/T*~+H!M(E\u0012C\"Y");
      class_12247.method_75927(PipelineManager.մ);
      class_12248.method_75937();
      class_12248 var10008 = class_12248.method_75930(class_12245.field_63976);
      class_12247 var17 = class_12248.method_75938();
      C_03B0 = class_1921.method_75940((String)var10008, var17);
      RusherhackImpl25.C_0121("u t=b'o4d>X1b7r2X3n9k0c\ne:\u007f\ni:X1b%s=X!b&s");
      class_12247.method_75927(PipelineManager.C_0271);
      class_12248.method_75937();
      class_12248 var10011 = class_12248.method_75930(class_12245.field_63976);
      class_12247 var18 = class_12248.method_75938();
      E = class_1921.method_75940((String)var10011, var18);
      CommandUtils.$("?T>I(S%@.J\u0012E(C8F\u0012P8@)R");
      class_12247.method_75927(PipelineManager.Module_AD3BE8);
      class_12248 var10013 = class_12248.method_75937();
      class_12247 var19 = class_12248.method_75938();
      ResizeableWindowImpl2 = class_1921.method_75940((String)var10013, var19);
      RusherhackImpl25.C_0121("'r&o0u=f6l\nc0e `\nv f1t\ni:X1b%s=X!b&s");
      class_12247.method_75927(PipelineManager.C_04EF);
      class_12248 var10015 = class_12248.method_75937();
      class_12247 var20 = class_12248.method_75938();
      Module_C74C76 = class_1921.method_75940((String)var10015, var20);
   }

   private void Render$12(
      class_4588 var1,
      class_4665 var2,
      double var3,
      double var5,
      double var7,
      int var9,
      double var10,
      double var12,
      double var14,
      int var16,
      double var17,
      double var19,
      double var21,
      int var23,
      double var24,
      double var26,
      double var28,
      int var30
   ) {
      int var54 = var30;
      float var10003 = (float)var3;
      float var10004 = (float)var5;
      float var10005 = (float)var7;
      float var10007 = (float)var10;
      float var10008 = (float)var12;
      float var10009 = (float)var14;
      float var10011 = (float)var17;
      float var10012 = (float)var19;
      float var10013 = (float)var21;
      float var10015 = (float)var24;
      float var10016 = (float)var26;
      float var10017 = (float)var28;
      int var37 = var54;
      float var38 = var10017;
      float var39 = var10016;
      float var40 = var10015;
      int var41 = var23;
      float var42 = var10013;
      float var43 = var10012;
      float var44 = var10011;
      int var45 = var16;
      float var46 = var10009;
      float var47 = var10008;
      float var48 = var10007;
      int var49 = var9;
      float var50 = var10005;
      float var51 = var10004;
      float var52 = var10003;
      class_4665 var53 = var2;
      C(var1, var53, var52, var51, var50, var49, var48, var47, var46, var45, var44, var43, var42, var41, var40, var39, var38, var37);
   }

   @Override
   public void drawBox(class_2338 var1, double var2, boolean var4, boolean var5, float var6, int var7, int var8) {
      int var23 = var8;
      double var11 = class_2338.method_10263();
      double var13 = class_2338.method_10264();
      double var15 = class_2338.method_10260();
      double var17 = 1.0;
      double var19 = 1.0;
      double var21 = 1.0;
      var11 -= var2;
      var13 -= var2;
      var15 -= var2;
      var17 += var2 * 2.0;
      var19 += var2 * 2.0;
      var21 += var2 * 2.0;
      drawBox(var11, var13, var15, var17, var19, var21, var4, var5, var6, var7, var23);
   }

   @Override
   public void begin(class_4587 var1, class_4598 var2, class_12075 var3) {
      String[] var6 = Render$20.Ȝ();
      class_12075 var19 = var3;
      Renderer3DImpl var20 = this;
      if (var20.Module_1A2A56) {
         throw new IllegalStateException(CommandUtils.$("\fM?D,E4\u0001/T$M)H#F"));
      }

      int var11 = 2 ^ 3;
      var20.Module_1A2A56 = (var11 != 0);
      class_4587 var12 = var1;
      var20.ϩ = var12;
      class_4598 var13 = var2;
      var20.Rusherhack$98 = var13;
      class_243 var14 = var19.field_63078;
      var20.Љ.field_63078 = var14;
      class_2338 var15 = var19.field_63077;
      var20.Љ.field_63077 = var15;
      class_243 var16 = var19.field_63080;
      var20.Љ.field_63080 = var16;
      Quaternionf var17 = var19.field_63081;
      var20.Љ.field_63081 = var17;
      boolean var18 = var19.field_63079;
      var20.Љ.field_63079 = var18;
   }

   @Override
   public class_241 projectToScreen(class_243 var1) {
      class_243 var19 = var1;
      Renderer3DImpl var22 = this;
      Render$20.Ȝ();
      class_243 var5 = class_757.method_72912().field_63082.field_63078;
      class_1041 var6 = class_310.method_22683();
      int var10005 = 1;
      int[] var10003 = new int[4];
      var10005 = true;
      var10005 = 2 & 5;
      boolean var10007 = true;
      int var10006 = 3 >> 2;
      boolean var10008 = true;
      var10003[var10005] = var10006;
      boolean var25 = true;
      var10003[2 ^ 3] = 2 & 5;
      var10007 = true;
      ((Object[])2)[var6] = (Object)class_1041.method_4489();
      var10008 = true;
      ((Object[])3)[var6] = (Object)class_1041.method_4506();
      int[] var7 = var10003;
      double var8 = var19.field_1352 - var5.field_1352;
      double var10 = var19.field_1351 - var5.field_1351;
      double var12 = var19.field_1350 - var5.field_1350;
      new Vector4f((float)var8, (float)var10, (float)var12, 1.0F);
      Vector4f var20 = Vector4f.mul((Matrix4fc)var22.Ǳ);
      float var26 = var20.x;
      float var28 = var20.y;
      float var30 = var20.z;
      Vector3f var18 = new Vector3f();
      Vector3f var21;
      if (Math.abs((var21 = Matrix4f.project(var26, var28, var30, var7, var18)).z) > 1.0F) {
         return null;
      }

      new class_241();
      Object var10009 = var6 / class_1041.method_4495();
      this(class_1041.method_4506() - var21.y, var6 / class_1041.method_4495());
      return (class_241)var10009;
   }

   private void C_01DC(class_4588 var1, class_4665 var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9, float var10) {
      class_4665 var26 = var2;
      new Vector3f(var6 - var3, var7 - var4, var8 - var5);
      Vector3f var13 = Vector3f.normalize();
      float var18 = var5;
      float var19 = var4;
      float var20 = var3;
      class_4588.method_56824(var26, var20, var19, var18);
      class_4588.method_39415(var9);
      Vector3f var21 = var13;
      class_4588.method_61959(var26, var21);
      class_4588.method_75298(var10);
      float var22 = var8;
      float var23 = var7;
      float var24 = var6;
      class_4588.method_56824(var26, var24, var23, var22);
      class_4588.method_39415(var9);
      Vector3f var25 = var13;
      class_4588.method_61959(var26, var25);
      class_4588.method_75298(var10);
   }

   private class_1921 NamedImpl2() {
      return this.m ? C_03B0 : E;
   }

   @Override
   public void end() {
      String[] var3 = Render$20.Ȝ();
      if (!this.Module_1A2A56) {
         throw new IllegalStateException(RusherhackImpl25.C_0121("\u001bh!'7r<k1n;`"));
      }

      Object var10001 = 2 & 5;
      Object var10007 = 3 >> 2;
      class_4598 var10008 = this.Rusherhack$98;
      class_4598.method_22993();
      boolean var10010 = true;
      class_4598 var8 = var10008;
      ((Renderer3DImpl)var10007).Module_1A2A56 = (boolean)var8;
      Renderer3DImpl var9 = this;
      ((Renderer3DImpl)null).ϩ = var9;
      Renderer3DImpl var10 = this;
      ((Renderer3DImpl)null).Rusherhack$98 = var10;
      boolean var10004 = true;
      Renderer3DImpl var11 = this;
      ((Renderer3DImpl)var10001).m = (boolean)var11;
   }

   @Override
   public void drawQuad(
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
   ) {
      Renderer3DImpl var32 = this;
      class_4588 var31 = class_4598.method_73477(Ǟ());
      class_4665 var66 = class_4587.method_23760();
      double var10007 = var32.Љ.field_63078 - class_243.method_10216();
      double var10009 = var32.Љ.field_63078 - class_243.method_10214();
      double var10011 = var32.Љ.field_63078 - class_243.method_10215();
      double var10014 = var32.Љ.field_63078 - class_243.method_10216();
      Object var10016 = var32.Љ.field_63078 - class_243.method_10214();
      double var10018 = var32.Љ.field_63078 - class_243.method_10215();
      double var10021 = var32.Љ.field_63078 - class_243.method_10216();
      double var10023 = var32.Љ.field_63078 - class_243.method_10214();
      double var10025 = var32.Љ.field_63078 - class_243.method_10215();
      double var10028 = var32.Љ.field_63078 - class_243.method_10216();
      double var10030 = var32.Љ.field_63078 - class_243.method_10214();
      double var10032 = var32.Љ.field_63078 - class_243.method_10215();
      int var37 = var28;
      double var39 = var10032;
      double var41 = var26;
      double var43 = var10030;
      double var44 = var24;
      double var46 = var10028;
      double var48 = var22;
      double var50 = var21;
      double var51 = var10025;
      double var53 = var19;
      double var55 = var10023;
      double var57 = var17;
      double var58 = var10021;
      double var60 = var15;
      double var62 = var14;
      double var64 = var10018;
      Object var65 = var12;
      Render$12(
         (class_4588)var10016,
         (class_4665)var65,
         var64,
         var62,
         var60,
         (int)var58,
         var57,
         var55,
         var53,
         (int)var51,
         var50,
         var48,
         var46,
         (int)var44,
         var43,
         var41,
         var39,
         var37
      );
   }

   @Override
   public void drawShape(class_265 var1, double var2, double var4, double var6, boolean var8, boolean var9, float var10, int var11, int var12) {
      String[] var15;
      label41: {
         var15 = Render$20.Ȝ();
         var26 = this;
         class_4604 var10001 = class_265.method_1110();
         if (var15 == null) {
            if (var10001 != false) {
               return;
            }

            if (var15 != null) {
               break label41;
            }

            var10001 = var26.ϥ;
            class_265.method_1107();
            class_4604.method_23093(class_238.method_989(var2, var4, var6));
         }

         if (var10001 == false) {
            return;
         }

         double var10003 = var26.Љ.field_63078 - class_243.method_10216();
         class_265 var25 = class_265.method_1096(var26.Љ.field_63078 - class_243.method_10214(), var6, var26.Љ.field_63078 - class_243.method_10215());
      }

      class_4665 var27 = class_4587.method_23760();
      boolean var10006 = var8;
      if (var15 == null) {
         if (var8) {
            class_4588 var28 = class_4598.method_73477(NamedImpl2());
            int var19 = var11;
            class_4665 var18 = var27;
            class_4588 var17 = var28;
            Renderer3DImpl var16 = var26;
            class_265.method_1089(
               (var4x, var6x, var8x, var10x, var12x, var14) -> var16.lambda$drawShape$0(var17, var18, var19, var4x, var6x, var8x, var10x, var12x, var14)
            );
         }

         var10006 = var9;
      }

      if (var10006) {
         class_4588 var29 = class_4598.method_73477(Ų());
         float var24 = var10;
         int var23 = var12;
         class_4665 var22 = var27;
         class_4588 var21 = var29;
         Renderer3DImpl var20 = var26;
         class_265.method_1104(
            (var5, var7, var9x, var11x, var13, var15x) -> var20.lambda$drawShape$1(var21, var22, var23, var24, var5, var7, var9x, var11x, var13, var15x)
         );
      }
   }

   private void C(
      class_4588 var1,
      class_4665 var2,
      float var3,
      float var4,
      float var5,
      int var6,
      float var7,
      float var8,
      float var9,
      int var10,
      float var11,
      float var12,
      float var13,
      int var14,
      float var15,
      float var16,
      float var17,
      int var18
   ) {
      class_4665 var37 = var2;
      float var25 = var5;
      float var26 = var4;
      float var27 = var3;
      class_4588.method_56824(var37, var27, var26, var25);
      class_4588.method_39415(var6);
      float var28 = var9;
      float var29 = var8;
      float var30 = var7;
      class_4588.method_56824(var37, var30, var29, var28);
      class_4588.method_39415(var10);
      float var31 = var13;
      float var32 = var12;
      float var33 = var11;
      class_4588.method_56824(var37, var33, var32, var31);
      class_4588.method_39415(var14);
      float var34 = var17;
      float var35 = var16;
      float var36 = var15;
      class_4588.method_56824(var37, var36, var35, var34);
      class_4588.method_39415(var18);
   }

   private void C_01CC(class_4588 var1, class_4665 var2, double var3, double var5, double var7, double var9, double var11, double var13, int var15) {
      int var124 = var15;
      Renderer3DImpl var128 = this;
      float var125 = (float)var3;
      float var4 = (float)var5;
      float var126 = (float)var7;
      float var6 = (float)(var125 + var9);
      float var127 = (float)(var4 + var11);
      float var8 = (float)(var126 + var13);
      int var22 = var124;
      float var23 = var8;
      float var24 = var4;
      float var25 = var6;
      int var26 = var124;
      float var27 = var8;
      float var28 = var127;
      float var29 = var6;
      int var30 = var124;
      float var31 = var126;
      float var32 = var127;
      float var33 = var6;
      int var34 = var124;
      float var35 = var126;
      float var36 = var4;
      float var37 = var6;
      class_4665 var38 = var2;
      C(var1, var38, var37, var36, var35, var34, var33, var32, var31, var30, var29, var28, var27, var26, var25, var24, var23, var22);
      int var39 = var124;
      float var40 = var126;
      float var41 = var127;
      float var42 = var125;
      int var43 = var124;
      float var44 = var8;
      float var45 = var127;
      float var46 = var125;
      int var47 = var124;
      float var48 = var8;
      float var49 = var4;
      float var50 = var125;
      int var51 = var124;
      float var52 = var126;
      float var53 = var4;
      float var54 = var125;
      Renderer3DImpl var55 = var128;
      C((class_4588)var2, (class_4665)var55, var54, var53, var52, var51, var50, var49, var48, var47, var46, var45, var44, var43, var42, var41, var40, var39);
      int var56 = var124;
      float var57 = var126;
      float var58 = var4;
      float var59 = var6;
      int var60 = var124;
      float var61 = var126;
      float var62 = var127;
      float var63 = var6;
      int var64 = var124;
      float var65 = var126;
      float var66 = var127;
      float var67 = var125;
      int var68 = var124;
      float var69 = var126;
      float var70 = var4;
      float var71 = var125;
      class_4588 var72 = var1;
      C((class_4588)var128, (class_4665)var72, var71, var70, var69, var68, var67, var66, var65, var64, var63, var62, var61, var60, var59, var58, var57, var56);
      int var73 = var124;
      float var74 = var8;
      float var75 = var4;
      float var76 = var125;
      int var77 = var124;
      float var78 = var8;
      float var79 = var127;
      float var80 = var125;
      int var81 = var124;
      float var82 = var8;
      float var83 = var127;
      float var84 = var6;
      int var85 = var124;
      float var86 = var8;
      float var87 = var4;
      float var88 = var6;
      class_4665 var89 = var2;
      C(var1, var89, var88, var87, var86, var85, var84, var83, var82, var81, var80, var79, var78, var77, var76, var75, var74, var73);
      int var90 = var124;
      float var91 = var126;
      float var92 = var127;
      float var93 = var6;
      int var94 = var124;
      float var95 = var8;
      float var96 = var127;
      float var97 = var6;
      int var98 = var124;
      float var99 = var8;
      float var100 = var127;
      float var101 = var125;
      int var102 = var124;
      float var103 = var126;
      float var104 = var127;
      float var105 = var125;
      Renderer3DImpl var106 = var128;
      C(
         (class_4588)var2,
         (class_4665)var106,
         var105,
         var104,
         var103,
         var102,
         var101,
         var100,
         var99,
         var98,
         var97,
         var96,
         var95,
         var94,
         var93,
         var92,
         var91,
         var90
      );
      int var107 = var124;
      float var108 = var8;
      float var109 = var4;
      float var110 = var125;
      int var111 = var124;
      float var112 = var8;
      float var113 = var4;
      float var114 = var6;
      int var115 = var124;
      float var116 = var126;
      float var117 = var4;
      float var118 = var6;
      int var119 = var124;
      float var120 = var126;
      float var121 = var4;
      float var122 = var125;
      class_4588 var123 = var1;
      C(
         (class_4588)var128,
         (class_4665)var123,
         var122,
         var121,
         var120,
         var119,
         var118,
         var117,
         var116,
         var115,
         var114,
         var113,
         var112,
         var111,
         var110,
         var109,
         var108,
         var107
      );
   }

   @Override
   public void drawBox(
      double var1, double var3, double var5, double var7, double var9, double var11, boolean var13, boolean var14, float var15, int var16, int var17
   ) {
      Renderer3DImpl var21 = this;
      String[] var10000 = Render$20.Ȝ();
      class_238 var55 = new class_238(var1, var3, var5, var1 + var7, var3 + var9, var5 + var11);
      String[] var20 = var10000;
      if (var20 != null || class_4604.method_23093(var55)) {
         class_4665 var56 = class_4587.method_23760();
         var1 = var21.Љ.field_63078 - class_243.method_10216();
         var3 = var21.Љ.field_63078 - class_243.method_10214();
         var5 = var21.Љ.field_63078 - class_243.method_10215();
         boolean var10004 = var13;
         if (var20 == null) {
            if (var13) {
               class_4588 var10007 = class_4598.method_73477(NamedImpl2());
               int var26 = var16;
               double var28 = var11;
               double var30 = var9;
               double var32 = var7;
               double var34 = var5;
               double var36 = var3;
               double var38 = var1;
               class_4665 var39 = var56;
               C_01CC(var10007, var39, var38, var36, var34, var32, var30, var28, var26);
            }

            var10004 = var14;
         }

         if (var10004) {
            class_4588 var60 = class_4598.method_73477(Ų());
            int var40 = var17;
            float var41 = var15;
            double var43 = var11;
            double var45 = var9;
            double var47 = var7;
            double var49 = var5;
            double var51 = var3;
            double var53 = var1;
            class_4665 var54 = var56;
            C_04A5(var60, var54, var53, var51, var49, var47, var45, var43, var41, var40);
         }
      }
   }

   private void C_04A5(class_4588 var1, class_4665 var2, double var3, double var5, double var7, double var9, double var11, double var13, float var15, int var16) {
      int var131 = var16;
      Renderer3DImpl var132 = this;
      float var10036 = (float)var3;
      float var10037 = (float)var5;
      float var10038 = (float)var7;
      float var10039 = (float)(var3 + var9);
      float var10040 = (float)var5;
      float var10041 = (float)var7;
      float var23 = var15;
      int var24 = var131;
      float var25 = var10041;
      float var26 = var10040;
      float var27 = var10039;
      float var28 = var10038;
      float var29 = var10037;
      float var30 = var10036;
      class_4665 var31 = var2;
      C_01DC(var1, var31, var30, var29, var28, var27, var26, var25, var24, var23);
      float var10034 = (float)(var3 + var9);
      float var10035 = (float)var5;
      var10036 = (float)var7;
      var10037 = (float)(var3 + var9);
      var10038 = (float)var5;
      var10039 = (float)(var7 + var13);
      float var32 = var15;
      int var33 = var131;
      float var34 = var10039;
      float var35 = var10038;
      float var36 = var10037;
      float var37 = var10036;
      float var38 = var10035;
      float var39 = var10034;
      Renderer3DImpl var40 = var132;
      C_01DC((class_4588)var2, (class_4665)var40, var39, var38, var37, var36, var35, var34, var33, var32);
      float var10032 = (float)(var3 + var9);
      float var10033 = (float)var5;
      var10034 = (float)(var7 + var13);
      var10035 = (float)var3;
      var10036 = (float)var5;
      var10037 = (float)(var7 + var13);
      float var41 = var15;
      int var42 = var131;
      float var43 = var10037;
      float var44 = var10036;
      float var45 = var10035;
      float var46 = var10034;
      float var47 = var10033;
      float var48 = var10032;
      class_4588 var49 = var1;
      C_01DC((class_4588)var132, (class_4665)var49, var48, var47, var46, var45, var44, var43, var42, var41);
      float var10030 = (float)var3;
      float var10031 = (float)var5;
      var10032 = (float)(var7 + var13);
      var10033 = (float)var3;
      var10034 = (float)var5;
      var10035 = (float)var7;
      float var50 = var15;
      int var51 = var131;
      float var52 = var10035;
      float var53 = var10034;
      float var54 = var10033;
      float var55 = var10032;
      float var56 = var10031;
      float var57 = var10030;
      class_4665 var58 = var2;
      C_01DC(var1, var58, var57, var56, var55, var54, var53, var52, var51, var50);
      float var10028 = (float)var3;
      float var10029 = (float)(var5 + var11);
      var10030 = (float)var7;
      var10031 = (float)(var3 + var9);
      var10032 = (float)(var5 + var11);
      var10033 = (float)var7;
      float var59 = var15;
      int var60 = var131;
      float var61 = var10033;
      float var62 = var10032;
      float var63 = var10031;
      float var64 = var10030;
      float var65 = var10029;
      float var66 = var10028;
      Renderer3DImpl var67 = var132;
      C_01DC((class_4588)var2, (class_4665)var67, var66, var65, var64, var63, var62, var61, var60, var59);
      float var10026 = (float)(var3 + var9);
      float var10027 = (float)(var5 + var11);
      var10028 = (float)var7;
      var10029 = (float)(var3 + var9);
      var10030 = (float)(var5 + var11);
      var10031 = (float)(var7 + var13);
      float var68 = var15;
      int var69 = var131;
      float var70 = var10031;
      float var71 = var10030;
      float var72 = var10029;
      float var73 = var10028;
      float var74 = var10027;
      float var75 = var10026;
      class_4588 var76 = var1;
      C_01DC((class_4588)var132, (class_4665)var76, var75, var74, var73, var72, var71, var70, var69, var68);
      float var10024 = (float)(var3 + var9);
      float var10025 = (float)(var5 + var11);
      var10026 = (float)(var7 + var13);
      var10027 = (float)var3;
      var10028 = (float)(var5 + var11);
      var10029 = (float)(var7 + var13);
      float var77 = var15;
      int var78 = var131;
      float var79 = var10029;
      float var80 = var10028;
      float var81 = var10027;
      float var82 = var10026;
      float var83 = var10025;
      float var84 = var10024;
      class_4665 var85 = var2;
      C_01DC(var1, var85, var84, var83, var82, var81, var80, var79, var78, var77);
      float var10022 = (float)var3;
      float var10023 = (float)(var5 + var11);
      var10024 = (float)(var7 + var13);
      var10025 = (float)var3;
      var10026 = (float)(var5 + var11);
      var10027 = (float)var7;
      float var86 = var15;
      int var87 = var131;
      float var88 = var10027;
      float var89 = var10026;
      float var90 = var10025;
      float var91 = var10024;
      float var92 = var10023;
      float var93 = var10022;
      Renderer3DImpl var94 = var132;
      C_01DC((class_4588)var2, (class_4665)var94, var93, var92, var91, var90, var89, var88, var87, var86);
      float var10020 = (float)var3;
      float var10021 = (float)var5;
      var10022 = (float)var7;
      var10023 = (float)var3;
      var10024 = (float)(var5 + var11);
      var10025 = (float)var7;
      float var95 = var15;
      int var96 = var131;
      float var97 = var10025;
      float var98 = var10024;
      float var99 = var10023;
      float var100 = var10022;
      float var101 = var10021;
      float var102 = var10020;
      class_4588 var103 = var1;
      C_01DC((class_4588)var132, (class_4665)var103, var102, var101, var100, var99, var98, var97, var96, var95);
      float var10018 = (float)(var3 + var9);
      float var10019 = (float)var5;
      var10020 = (float)var7;
      var10021 = (float)(var3 + var9);
      var10022 = (float)(var5 + var11);
      var10023 = (float)var7;
      float var104 = var15;
      int var105 = var131;
      float var106 = var10023;
      float var107 = var10022;
      float var108 = var10021;
      float var109 = var10020;
      float var110 = var10019;
      float var111 = var10018;
      class_4665 var112 = var2;
      C_01DC(var1, var112, var111, var110, var109, var108, var107, var106, var105, var104);
      float var10016 = (float)(var3 + var9);
      float var10017 = (float)var5;
      var10018 = (float)(var7 + var13);
      var10019 = (float)(var3 + var9);
      var10020 = (float)(var5 + var11);
      var10021 = (float)(var7 + var13);
      float var113 = var15;
      int var114 = var131;
      float var115 = var10021;
      float var116 = var10020;
      float var117 = var10019;
      float var118 = var10018;
      float var119 = var10017;
      float var120 = var10016;
      Renderer3DImpl var121 = var132;
      C_01DC((class_4588)var2, (class_4665)var121, var120, var119, var118, var117, var116, var115, var114, var113);
      float var10014 = (float)var3;
      float var10015 = (float)var5;
      var10016 = (float)(var7 + var13);
      var10017 = (float)var3;
      var10018 = (float)(var5 + var11);
      var10019 = (float)(var7 + var13);
      float var122 = var15;
      int var123 = var131;
      float var124 = var10019;
      float var125 = var10018;
      float var126 = var10017;
      float var127 = var10016;
      float var128 = var10015;
      float var129 = var10014;
      class_4588 var130 = var1;
      C_01DC((class_4588)var132, (class_4665)var130, var129, var128, var127, var126, var125, var124, var123, var122);
   }

   @Override
   public boolean isBuilding() {
      return this.Module_1A2A56;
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
