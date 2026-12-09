package org.rusherhack.client.api.ui.window.context;

import java.lang.runtime.ObjectMethods;
import net.minecraft.IdentifierException;

public final class ContextAction {
   private final String ShortListHudElementImpl3;
   private final Runnable member_04E0;
   private static String BooleanSetting$4;

   public String name() {
      return this.ShortListHudElementImpl3;
   }

   public ContextAction(String var1, Runnable var2) {
      String var5 = member_04A3();
      Runnable var6 = var2;
      ContextAction var7 = this;
      super();
      var7.ShortListHudElementImpl3 = var1;
      var7.member_04E0 = var6;
   }

   @Override
   public final boolean equals(Object var1) {
      Object var2 = var1;
      var1 = this;
      return var2 == this || (var2 instanceof ContextAction && java.util.Objects.equals(this.ShortListHudElementImpl3, ((ContextAction)var2).ShortListHudElementImpl3) && java.util.Objects.equals(this.member_04E0, ((ContextAction)var2).member_04E0));
   }

   public static String $(String var0) {
      String var5 = var0;
      int var10000 = 5 << 4 ^ (3 & 5) << (3 & 5);
      int var10001 = (2 ^ 5) << 4 ^ 4 ^ 5;
      int var10002 = 5 << 3 ^ 3 >> 1;
      String var9;
      String var10003 = var9 = var5;
      int var10004 = String.length();
      int var10005 = (int)(new char[var10004]);
      boolean var10007 = true;
      Object var7;
      Object var12 = var7 = var10004 - (4 ^ 5);
      char[] var3 = (char[])var10005;
      String var6 = var10003;
      var10001 = (int)var12;
      int var4 = var10002;

      while (var10001 >= 0) {
         var10001 = (int)var3;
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

   public Runnable action() {
      return this.member_04E0;
   }

   public static void D(String var0) {
      BooleanSetting$4 = var0;
   }

   public static String member_04A3() {
      return BooleanSetting$4;
   }

   static {
      if (member_04A3() == null) {
         D("Wjf0Gc");
      }
   }

   private static IdentifierException keyCodec(IdentifierException var0) {
      return var0;
   }
}
