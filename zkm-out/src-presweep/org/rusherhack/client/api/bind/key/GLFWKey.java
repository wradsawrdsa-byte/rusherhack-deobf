package org.rusherhack.client.api.bind.key;

import net.minecraft.class_11908;
import org.rusherhack.core.bind.key.IKey;

public abstract class GLFWKey implements IKey {
   private final int GoalBlock;
   private final int C_0573;
   private static String[] Ɛ;

   public int getScanCode() {
      return this.GoalBlock;
   }

   public GLFWKey(int var1, int var2) {
      int var3 = var2;
      GLFWKey var4 = this;
      super();
      var4.C_0573 = var1;
      var4.GoalBlock = var3;
   }

   public int getKeyCode() {
      return this.C_0573;
   }

   public GLFWKey(int var1) {
      int var2 = var1;
      GLFWKey var3 = this;
      boolean var10003 = true;
      this(-1, var2);
   }

   public class_11908 toKeyEvent() {
      boolean var10006 = true;
      return new class_11908(this.C_0573, this.GoalBlock, -1);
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
