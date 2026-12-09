package org.rusherhack.client.api.render;

import java.lang.runtime.ObjectMethods;
import net.minecraft.IdentifierException;
import net.minecraft.client.gui.GuiGraphics;
import org.joml.Matrix3x2fStack;

public final class RenderContext {
   private final GuiGraphics member_0468;
   private final float N;
   private static String member_0522;

   public RenderContext(GuiGraphics var1, float var2) {
      float var3 = var2;
      RenderContext var4 = this;
      super();
      var4.member_0468 = var1;
      var4.N = var3;
   }

   @Override
   public final boolean equals(Object var1) {
      Object var2 = var1;
      var1 = this;
      return var2 == this || (var2 instanceof RenderContext && java.util.Objects.equals(this.member_0468, ((RenderContext)var2).member_0468) && java.util.Objects.equals(this.N, ((RenderContext)var2).N));
   }

   public static String $(String var0) {
      String var5 = var0;
      int var10000 = (4 ^ 5) << 3 ^ 2;
      int var10001 = (2 ^ 5) << 3 ^ 3 ^ 5;
      int var10002 = 4 << 4 ^ 5;
      String var9;
      String var10003 = var9 = var5;
      int var10004 = String.length();
      int var10005 = (int)(new char[var10004]);
      boolean var10007 = true;
      Object var7;
      Object var13 = var7 = var10004 - (3 & 5);
      char[] var3 = (char[])var10005;
      String var6 = var10003;
      Object var10 = var13;
      int var4 = var10001;

      while (var10 >= 0) {
         var10 = var3;
         var10002 = (int)var7;
         var10004 = String.charAt((int)var7);
         var7--;
         ((Object[])var10002)[var9] = (char)(var10004 ^ var4);
         if (var7 < 0) {
            break;
         }

         var10004 = (int)(var7--);
         ((Object[])var10004)[var9] = (char)(String.charAt(var10004) ^ var6);
      }

      return new String(var3);
   }

   public GuiGraphics graphics() {
      return this.member_0468;
   }

   public Matrix3x2fStack pose() {
      return GuiGraphics.pose();
   }

   public float partialTicks() {
      return this.N;
   }

   public static void C_0109(String var0) {
      member_0522 = var0;
   }

   public static String member_0414() {
      return member_0522;
   }

   static {
      if (member_0414() == null) {
         C_0109("INkfib");
      }
   }

   private static IdentifierException keyCodec(IdentifierException var0) {
      return var0;
   }
}
