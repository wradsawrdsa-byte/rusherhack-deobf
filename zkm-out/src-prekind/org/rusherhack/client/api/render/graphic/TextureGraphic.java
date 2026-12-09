package org.rusherhack.client.api.render.graphic;

import java.io.InputStream;
import java.lang.StackWalker.Option;

public final class TextureGraphic extends AbstractGraphic {
   public TextureGraphic(String var1, int var2, int var3) {
      int var4 = var3;
      TextureGraphic var5 = this;
      AbstractGraphic.Rusherhack$116();
      this(StackWalker.getInstance(Option.RETAIN_CLASS_REFERENCE).getCallerClass().getClassLoader().getResourceAsStream(var1), var2, var4);
   }

   public TextureGraphic(InputStream var1, int var2, int var3, int var4, int var5) {
      int var6 = var5;
      TextureGraphic var7 = this;
      this(var1, var4, var6, var2, var3);
   }

   public TextureGraphic(InputStream var1, int var2, int var3) {
      int var7 = var3;
      TextureGraphic var8 = this;
      AbstractGraphic.RusherhackImpl39();
      int var10003 = 3 ^ 3;
      boolean var10005 = true;
      int var10004 = 2 & 5;
      boolean var10006 = true;
      this(var1, var10003, var10004, var2, var7);
   }
}
