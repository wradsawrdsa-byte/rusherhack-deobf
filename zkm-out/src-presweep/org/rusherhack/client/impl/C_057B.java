package org.rusherhack.client.impl;

import org.rusherhack.client.api.utils.objects.Scrollbar;

public enum C_057B {
   BRACKETS,
   ARROW,
   PARENTHESES,
   CURLY_BRACKETS;

   public final String Ξ;
   public final String Rusherhack$52;

   private static C_057B[] P() {
      int var10002 = 1;
      C_057B[] var10000 = new C_057B[4];
      var10002 = true;
      var10002 = 3 & 4;
      int var10004 = 1;
      var10000[var10002] = BRACKETS;
      var10004 = 3 >> 1;
      var10000[3 >> 1] = PARENTHESES;
      boolean var3 = true;
      var10000[2] = CURLY_BRACKETS;
      var3 = true;
      var10000[3] = ARROW;
      return var10000;
   }

   C_057B(String var3, String var4) {
      String var5 = var4;
      C_057B var6 = this;
      this(var1, var2);
      var6.Rusherhack$52 = var3;
      var6.Ξ = var5;
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      String var10002 = Scrollbar.$("\fn\u000f\u007f\u0005y\u001ao");
      int var10003 = 5 >> 3;
      int var10005 = 1;
      BRACKETS = new C_057B(RusherhackImpl38.U("}"), Scrollbar.$("a"));
      var10002 = RusherhackImpl38.U("v^tZhKnZuZu");
      var10005 = 3 >> 1;
      PARENTHESES = new C_057B(Scrollbar.$("\u0014"), RusherhackImpl38.U("\u000f"));
      var10002 = Scrollbar.$("\ri\u001cp\u0017c\fn\u000f\u007f\u0005y\u001ao");
      boolean var4 = true;
      CURLY_BRACKETS = new C_057B(RusherhackImpl38.U("]"), Scrollbar.$("A"));
      var10002 = RusherhackImpl38.U("gMtPq");
      var4 = true;
      ARROW = new C_057B(Scrollbar.$("\u0000"), RusherhackImpl38.U("\u0018"));
   }

   public String ɴ() {
      return this.Rusherhack$52;
   }

   public String oeaCommand() {
      return this.Ξ;
   }

   private static String a(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = 255 & var0[var4]) < 192) {
            var3[var1++] = (char)var5;
         } else if (var5 < 224) {
            int var6 = (char)((char)(var5 & 31) << 6);
            var5 = var0[++var4];
            var6 = (char)(var6 | (char)(var5 & 63));
            var3[var1++] = (char)var6;
         } else if (var4 < var2 - 2) {
            int var12 = (char)((char)(var5 & 15) << '\f');
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63) << 6);
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63));
            var3[var1++] = (char)var12;
         }
      }

      return new String(var3, 0, var1);
   }
}
