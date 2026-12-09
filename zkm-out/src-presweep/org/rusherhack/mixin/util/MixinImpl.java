package org.rusherhack.mixin.util;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.textures.GpuTextureView;
import net.minecraft.class_1044;
import net.minecraft.class_1047;
import net.minecraft.class_1060;
import net.minecraft.class_10799;
import net.minecraft.class_12249;
import net.minecraft.class_1921;
import net.minecraft.class_2583;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_4588;
import net.minecraft.class_11767.class_12238;
import net.minecraft.class_327.class_6415;
import org.joml.Matrix4f;

public final class MixinImpl implements class_12238 {
   private final float oeaCommand;
   private final class_2583 Module_406737;
   private static final class_1921 ц = class_12249.method_76028(MixinImpl.Ε);
   private static final class_1921 Rusherhack$55 = class_12249.method_76022(MixinImpl.Ε);
   private final float Ж;
   private static final class_2960 Ε = class_1047.method_4539();
   private final float Ɋ;
   private static final class_1921 ʨ = class_12249.method_76026(Ε);
   private static int Ŧ;

   @Override
   public RenderPipeline method_73400() {
      return class_10799.field_61741;
   }

   public MixinImpl(float var1, float var2, float var3, class_2583 var4) {
      class_2583 var8 = var4;
      MixinImpl var9 = this;
      Մ();
      super();
      var9.Ж = var1;
      var9.oeaCommand = var2;
      var9.Ɋ = var3;
      var9.Module_406737 = var8;
   }

   @Override
   public class_2583 comp_3317() {
      return this.Module_406737;
   }

   static {
      BooleanSetting$8(89);
   }

   @Override
   public float method_71831() {
      return this.Ж + this.Ɋ;
   }

   @Override
   public float method_71832() {
      return this.oeaCommand + 9.0F;
   }

   @Override
   public float method_71830() {
      return this.oeaCommand;
   }

   @Override
   public void method_73403(Matrix4f var1, class_4588 var2, int var3, boolean var4) {
   }

   @Override
   public GpuTextureView comp_4629() {
      class_310.method_1551();
      class_310.method_1531();
      class_1060.method_4619(Ε);
      return class_1044.method_71659();
   }

   @Override
   public float method_71829() {
      return this.Ж;
   }

   @Override
   public class_1921 method_73401(class_6415 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IllegalStateException: Invalid switch case set: [[const(1)], [const(2)], [const(3)], [null]] for selector of type Lnet/minecraft/class_327$class_6415;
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
      // 01: aload 1
      // 02: astore 0
      // 03: astore 1
      // 04: getstatic org/rusherhack/mixin/util/Mixin$2.X [I
      // 07: aload 0
      // 08: invokestatic net/minecraft/class_327$class_6415.ordinal ()I
      // 0b: iaload
      // 0c: tableswitch 28 1 3 38 42 46
      // 28: new java/lang/MatchException
      // 2b: dup
      // 2c: aconst_null
      // 2d: dup
      // 2e: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 31: athrow
      // 32: getstatic org/rusherhack/mixin/util/MixinImpl.Rusherhack$55 Lnet/minecraft/class_1921;
      // 35: areturn
      // 36: getstatic org/rusherhack/mixin/util/MixinImpl.ц Lnet/minecraft/class_1921;
      // 39: areturn
      // 3a: getstatic org/rusherhack/mixin/util/MixinImpl.ʨ Lnet/minecraft/class_1921;
      // 3d: areturn
   }

   public static void BooleanSetting$8(int var0) {
      Ŧ = var0;
   }

   public static int Ԅ() {
      return Ŧ;
   }

   public static int Մ() {
      int var0 = Ԅ();
      return 0;
   }
}
