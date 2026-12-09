package org.rusherhack.client.api.utils.objects;

import java.lang.runtime.ObjectMethods;
import net.minecraft.world.entity.player.Input;
import net.minecraft.IdentifierException;
import net.minecraft.world.phys.Vec2;
import net.minecraft.client.player.LocalPlayer;

public final class PlayerInput {
   private final boolean field_027E;
   private final boolean field_01D1;
   private final boolean member_0451;
   private final boolean ShortListHudElementImpl2;
   private final boolean field_03F2;
   private final boolean EventCancellableImpl20;
   private static String NotificationManagerImpl;

   public boolean right() {
      return this.field_027E;
   }

   public float y() {
      PlayerInput var4 = this;
      String var10000 = member_0555();
      float var5 = 0.0F;
      String var3 = var10000;
      PlayerInput var10001 = forward();
      if (var3 == null) {
         if (var10001 != false) {
            var5++;
         }

         var10001 = var4;
         backwards();
      }

      if (var10001 != false) {
         var5--;
      }

      return var5;
   }

   public boolean backwards() {
      return this.EventCancellableImpl20;
   }

   @Override
   public final boolean equals(Object var1) {
      Object var2 = var1;
      var1 = this;
      return var2 == this || (var2 instanceof PlayerInput && java.util.Objects.equals(this.ShortListHudElementImpl2, ((PlayerInput)var2).ShortListHudElementImpl2) && java.util.Objects.equals(this.EventCancellableImpl20, ((PlayerInput)var2).EventCancellableImpl20) && java.util.Objects.equals(this.member_0451, ((PlayerInput)var2).member_0451) && java.util.Objects.equals(this.field_027E, ((PlayerInput)var2).field_027E) && java.util.Objects.equals(this.field_01D1, ((PlayerInput)var2).field_01D1) && java.util.Objects.equals(this.field_03F2, ((PlayerInput)var2).field_03F2));
   }

   public boolean forward() {
      return this.ShortListHudElementImpl2;
   }

   public static String $(String var0) {
      String var5 = var0;
      int var10000 = (2 ^ 5) << 3 ^ 5;
      int var10001 = 5 << 4 ^ 2 << 2 ^ 3;
      int var10002 = (2 ^ 5) << 4 ^ 5;
      String var9;
      String var10003 = var9 = var5;
      int var10004 = String.length();
      int var10005 = (int)(new char[var10004]);
      boolean var10007 = true;
      Object var7;
      Object var13 = var7 = var10004 - (3 >> 1);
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

   public Vec2 horizontalVector() {
      new Vec2();
      this((float)this, y());
      return this;
   }

   public float x() {
      PlayerInput var4 = this;
      String var10000 = member_0555();
      float var5 = 0.0F;
      String var3 = var10000;
      PlayerInput var10001 = left();
      if (var3 == null) {
         if (var10001 != false) {
            var5++;
         }

         var10001 = var4;
         right();
      }

      if (var10001 != false) {
         var5--;
      }

      return var5;
   }

   public PlayerInput(boolean var1, boolean var2, boolean var3, boolean var4, boolean var5, boolean var6) {
      boolean var7 = var6;
      PlayerInput var8 = this;
      super();
      var8.ShortListHudElementImpl2 = var1;
      var8.EventCancellableImpl20 = var2;
      var8.member_0451 = var3;
      var8.field_027E = var4;
      var8.field_01D1 = var5;
      var8.field_03F2 = var7;
   }

   public PlayerInput(class_10185 var1) {
      class_10185 var2 = var1;
      PlayerInput var3 = this;
      this(var2.forward(), var2.backward(), var2.left(), var2.right(), var2.jump(), var2.shift());
   }

   public boolean left() {
      return this.member_0451;
   }

   public boolean sneaking() {
      return this.field_03F2;
   }

   public boolean jumping() {
      return this.field_01D1;
   }

   public PlayerInput(LocalPlayer var1) {
      LocalPlayer var2 = var1;
      PlayerInput var3 = this;
      this(var2.input.keyPresses);
   }

   public boolean hasHorizontalInput() {
      String var3 = member_0555();
      float var4;
      int var10001 = (var4 = x() - 0.0F) == 0.0F ? 0 : (var4 < 0.0F ? -1 : 1);
      if (var3 == null) {
         label27:
         if (!var10001) {
            float var5;
            int var10002 = (var5 = y() - 0.0F) == 0.0F ? 0 : (var5 < 0.0F ? -1 : 1);
            if (var3 == null) {
               if (var10002) {
                  break label27;
               }

               var10002 = 0;
               boolean var10004 = true;
            }

            return (var10002 != 0);
         }

         var10001 = 1;
         boolean var10003 = true;
      }

      return (var10001 != 0);
   }

   public static void g(String var0) {
      NotificationManagerImpl = var0;
   }

   public static String member_0555() {
      return NotificationManagerImpl;
   }

   static {
      if (member_0555() != null) {
         g("TEySUc");
      }
   }

   private static IdentifierException keyCodec(IdentifierException var0) {
      return var0;
   }
}
