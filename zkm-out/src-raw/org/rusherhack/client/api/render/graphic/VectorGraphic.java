package org.rusherhack.client.api.render.graphic;

import java.io.InputStream;
import java.lang.StackWalker.Option;

@Deprecated
public final class VectorGraphic extends AbstractGraphic {
   private int Ȇ;
   private int Ƒ;

   public VectorGraphic(String var1, int var2, int var3) {
      int var4 = var3;
      VectorGraphic var5 = this;
      var5./* $VF: Unable to resugar constructor */<init>(
         StackWalker.getInstance(Option.RETAIN_CLASS_REFERENCE).getCallerClass().getClassLoader().getResourceAsStream(var1), var2, var4
      );
   }

   public VectorGraphic(InputStream var1, int var2, int var3) {
      int var4 = var3;
      VectorGraphic var5 = this;
      int var10004 = 2 & 5;
      boolean var10006 = true;
      int var10005 = 3 & 4;
      boolean var10007 = true;
      var5./* $VF: Unable to resugar constructor */<init>(var1, var2, var4, var10004, var10005);
   }

   public void setSvgHeight(int var1) {
      int var9 = var1;
      VectorGraphic var10 = this;
      int var8 = var9;
      var10.Ƒ = var8;
   }

   public void setSvgWidth(int var1) {
      int var9 = var1;
      VectorGraphic var10 = this;
      int var8 = var9;
      var10.Ȇ = var8;
   }
}
