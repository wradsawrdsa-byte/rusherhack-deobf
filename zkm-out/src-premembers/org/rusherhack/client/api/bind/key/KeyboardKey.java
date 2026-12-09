package org.rusherhack.client.api.bind.key;

import net.minecraft.class_151;
import org.lwjgl.glfw.GLFW;
import org.rusherhack.core.animation.Animation;

public final class KeyboardKey extends GLFWKey {
   @Override
   public int hashCode() {
      int var10003 = 4 ^ 5;
      getLabel(true ^ true);
      String.hashCode();
      var10003 = this + GLFWKey.getKeyCode();
      return this + GLFWKey.getScanCode();
   }

   @Override
   public boolean equals(Object var1) {
      String[] var4 = GLFWKey.Z();
      Object var5 = var1;
      var1 = this;
      boolean var8 = var5 instanceof KeyboardKey;
      if (var4 == null) {
         if (var8) {
            this = (KeyboardKey)var5;
            GLFWKey.getKeyCode();
            KeyboardKey var9 = var1;
            int var10003 = GLFWKey.getKeyCode();
            if (var4 == null) {
               if (var1 == var10003) {
                  GLFWKey.getScanCode();
                  int var10005 = GLFWKey.getScanCode();
                  if (var4 != null) {
                     return (boolean)this;
                  }

                  if (var1 == var10005) {
                     int var10006 = 4 ^ 5;
                     return true ^ true;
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

   @Override
   public String getDisplayLabel() {
      int var10001 = 5 >> 3;
      boolean var10003 = true;
      getLabel((var10001 != 0));
      String var10002 = Animation.$("B");
      String var7 = "";
      return String.replace(var10002, var7);
   }

   public KeyboardKey(int var1) {
      int var2 = var1;
      KeyboardKey var3 = this;
      this(var2, GLFW.glfwGetKeyScancode(var2));
   }

   @Override
   public String getLabel(boolean var1) {
      boolean var2 = var1;
      return GLFWConstants.getKeyboardKeyString(GLFWKey.getKeyCode(), var2);
   }

   @Override
   public boolean isKeyDown() {
      String[] var3 = GLFWKey.Z();
      GLFW.glfwGetCurrentContext();
      int var10001 = GLFW.glfwGetKey((long)this, GLFWKey.getKeyCode());
      int var10002 = 2 ^ 3;
      int var10004 = 2 ^ 3;
      if (var10001 == var10002) {
         int var4 = 4 ^ 5;
         return true ^ true;
      } else {
         boolean var10003 = true;
         return false;
      }
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }
}
