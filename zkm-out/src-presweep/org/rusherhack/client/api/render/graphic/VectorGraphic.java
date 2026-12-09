package org.rusherhack.client.api.render.graphic;

import java.io.InputStream;
import java.lang.StackWalker.Option;

@Deprecated
public final class VectorGraphic extends AbstractGraphic {
   private int Ȇ;
   private int ListHudElement$ListItem$3;

   public VectorGraphic(String var1, int var2, int var3) {
      int var4 = var3;
      VectorGraphic var5 = this;
      this(StackWalker.getInstance(Option.RETAIN_CLASS_REFERENCE).getCallerClass().getClassLoader().getResourceAsStream(var1), var2, var4);
   }

   public VectorGraphic(InputStream var1, int var2, int var3) {
      int var4 = var3;
      VectorGraphic var5 = this;
      int var10004 = 2 & 5;
      boolean var10006 = true;
      int var10005 = 3 & 4;
      boolean var10007 = true;
      this(var1, var2, var4, var10004, var10005);
   }

   public void setSvgHeight(int var1) {
      int var9 = var1;
      VectorGraphic var10 = this;
      int var8 = var9;
      var10.ListHudElement$ListItem$3 = var8;
   }

   public void setSvgWidth(int var1) {
      int var9 = var1;
      VectorGraphic var10 = this;
      int var8 = var9;
      var10.Ȇ = var8;
   }
}
