package org.rusherhack.client.api.feature.command.arg;

import java.lang.runtime.ObjectMethods;
import net.minecraft.IdentifierException;
import net.minecraft.client.multiplayer.PlayerInfo;
import org.jetbrains.annotations.Nullable;

public final class PlayerReference {
   private final String Module_76BBAF;
   @Nullable
   private final class_640 member_041C;

   public String name() {
      return this.Module_76BBAF;
   }

   public PlayerReference(String var1, @Nullable class_640 var2) {
      class_640 var3 = var2;
      PlayerReference var4 = this;
      super();
      var4.Module_76BBAF = var1;
      var4.member_041C = var3;
   }

   @Nullable
   public class_640 playerInfo() {
      return this.member_041C;
   }

   public static String $(String var0) {
      String var5 = var0;
      int var10000 = (3 ^ 5) << 4 ^ 3 << (4 ^ 5);
      int var10001 = 5 << 4;
      int var10002 = (3 ^ 5) << 4 ^ 5 << (2 ^ 3);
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

   @Override
   public final boolean equals(Object var1) {
      Object var2 = var1;
      var1 = this;
      return var2 == this || (var2 instanceof PlayerReference && java.util.Objects.equals(this.Module_76BBAF, ((PlayerReference)var2).Module_76BBAF) && java.util.Objects.equals(this.member_041C, ((PlayerReference)var2).member_041C));
   }

   private static IdentifierException keyCodec(IdentifierException var0) {
      return var0;
   }
}
