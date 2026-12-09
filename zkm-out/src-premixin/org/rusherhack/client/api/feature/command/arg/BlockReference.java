package org.rusherhack.client.api.feature.command.arg;

import java.lang.runtime.ObjectMethods;
import net.minecraft.IdentifierException;
import net.minecraft.world.level.block.Block;

public final class BlockReference {
   private final Block[] C_027A;
   private final String member_04F7;
   private static int member_00C3;

   public String description() {
      return this.member_04F7;
   }

   @Override
   public final boolean equals(Object var1) {
      Object var2 = var1;
      var1 = this;
      return var2 == this || (var2 instanceof BlockReference && java.util.Objects.equals(this.C_027A, ((BlockReference)var2).C_027A) && java.util.Objects.equals(this.member_04F7, ((BlockReference)var2).member_04F7));
   }

   public static String $(String var0) {
      String var5 = var0;
      int var10000 = (2 ^ 5) << 4 ^ 2 ^ 5;
      int var10001 = (3 ^ 5) << 4 ^ (2 ^ 5) << (3 >> 1);
      int var10002 = 5 << 4 ^ 2 ^ 5;
      String var9;
      String var10003 = var9 = var5;
      int var10004 = String.length();
      int var10005 = (int)(new char[var10004]);
      boolean var10007 = true;
      Object var7;
      Object var12 = var7 = var10004 - (3 & 5);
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

   public BlockReference(Block var1) {
      Block var2 = var1;
      BlockReference var3 = this;
      member_011A();
      int var10004 = 4 ^ 5;
      Block[] var10002 = new Block[4 ^ 5];
      int var4 = 1;
      var4 = 2 & 5;
      boolean var10006 = true;
      var10002[var4] = var2;
      this(var10002, var2.getName().getString());
   }

   public Block[] blocks() {
      return this.C_027A;
   }

   public BlockReference(Block[] var1, String var2) {
      String var3 = var2;
      BlockReference var4 = this;
      super();
      var4.C_027A = var1;
      var4.member_04F7 = var3;
   }

   public static void member_018B(int var0) {
      member_00C3 = var0;
   }

   public static int Rusherhack$155() {
      return member_00C3;
   }

   public static int member_011A() {
      int var0 = Rusherhack$155();
      return var0 == 0 ? 78 : 0;
   }

   static {
      if (member_011A() == 0) {
         member_018B(101);
      }
   }

   private static IdentifierException keyCodec(IdentifierException var0) {
      return var0;
   }
}
