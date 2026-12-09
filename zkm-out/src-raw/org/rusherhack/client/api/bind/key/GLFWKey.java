package org.rusherhack.client.api.bind.key;

import net.minecraft.class_11908;
import org.rusherhack.core.bind.key.IKey;

public abstract class GLFWKey implements IKey {
   private final int ʌ;
   private final int ճ;
   private static String[] Ɛ;

   public int getScanCode() {
      return this.ʌ;
   }

   public GLFWKey(int var1, int var2) {
      int var3 = var2;
      GLFWKey var4 = this;
      var4./* $VF: Unable to resugar constructor */<init>();
      var4.ճ = var1;
      var4.ʌ = var3;
   }

   public int getKeyCode() {
      return this.ճ;
   }

   public GLFWKey(int var1) {
      int var2 = var1;
      GLFWKey var3 = this;
      boolean var10003 = true;
      var3./* $VF: Unable to resugar constructor */<init>(-1, var2);
   }

   public class_11908 toKeyEvent() {
      boolean var10006 = true;
      return new class_11908(this.ճ, this.ʌ, -1);
   }

   public static void K(String[] var0) {
      Ɛ = var0;
   }

   public static String[] Z() {
      return Ɛ;
   }

   static {
      if (Z() != null) {
         K(new String[1]);
      }
   }
}
