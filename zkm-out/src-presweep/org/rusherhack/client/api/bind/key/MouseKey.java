package org.rusherhack.client.api.bind.key;

import net.minecraft.class_151;
import org.lwjgl.glfw.GLFW;
import org.rusherhack.client.impl.render.RenderImpl3;

public final class MouseKey extends GLFWKey {
   @Override
   public int hashCode() {
      int var10003 = 3 >> 1;
      getLabel((3 >> 1 != 0));
      String.hashCode();
      var10003 = this + GLFWKey.getKeyCode();
      return this + GLFWKey.getScanCode();
   }

   @Override
   public boolean equals(Object var1) {
      String[] var4 = GLFWKey.Z();
      Object var5 = var1;
      var1 = this;
      boolean var8 = var5 instanceof MouseKey;
      if (var4 == null) {
         if (var8) {
            this = (MouseKey)var5;
            GLFWKey.getKeyCode();
            MouseKey var9 = var1;
            int var10003 = GLFWKey.getKeyCode();
            if (var4 == null) {
               if (var1 == var10003) {
                  GLFWKey.getScanCode();
                  int var10005 = GLFWKey.getScanCode();
                  if (var4 != null) {
                     return (boolean)this;
                  }

                  if (var1 == var10005) {
                     int var10006 = 3 >> 1;
                     return (3 >> 1 != 0);
                  }
               }

               var9 = false;
               boolean var10 = true;
            }

            return (boolean)var9;
         }

         var8 = false;
         boolean var10002 = true;
      }

      return var8;
   }

   public MouseKey(int var1) {
      int var2 = var1;
      MouseKey var3 = this;
      boolean var10004 = true;
      this(var2, -1);
   }

   @Override
   public String getLabel(boolean var1) {
      boolean var2 = var1;
      return GLFWConstants.getMouseKeyString(GLFWKey.getKeyCode(), var2);
   }

   @Override
   public String getDisplayLabel() {
      int var10003 = 3 & 5;
      getLabel(true & true);
      String var10002 = RenderImpl3.Ǥ("j");
      String var7 = "";
      return String.replace(var10002, var7);
   }

   @Override
   public boolean isKeyDown() {
      String[] var3 = GLFWKey.Z();
      GLFW.glfwGetCurrentContext();
      int var10001 = GLFW.glfwGetMouseButton((long)this, GLFWKey.getKeyCode());
      int var10002 = 2 ^ 3;
      int var10004 = 2 ^ 3;
      if (var10001 == var10002) {
         int var4 = 5 >> 2;
         return (5 >> 2 != 0);
      } else {
         boolean var10003 = true;
         return false;
      }
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }
}
