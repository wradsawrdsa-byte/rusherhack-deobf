package org.rusherhack.client.impl;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;
import net.minecraft.class_151;
import net.minecraft.class_5913;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Pair;

public final class Rusherhack$145 extends class_5913 {
   private static final Map d = new HashMap(13);

   public Rusherhack$145(X var1) {
      Rusherhack$145 var2 = this;
      super();
   }

   @Override
   public List<String> method_34229(String var1) {
      Setting[] var4 = Rusherhack$6.ʋ();
      String var16 = var1;
      Rusherhack$145 var18 = this;
      Object var17 = var18.method_34229(var16);
      int var10001 = List.size();
      int var10002 = 3 & 5;
      int var10004 = 3 & 5;
      if (var4 != null) {
         if (var10001 == var10002) {
            new ArrayList();
            String var21 = (String)List.getFirst();
            this(Stream.toList());
            var17 = var21;
         }

         boolean var10003 = true;
         var10002 = 0;
      }

      int var5 = var10002;

      do {
         if (var17 >= List.size()) {
            int var20 = 5;
            int var10005 = 4;
            int var10013 = 4 ^ 5;
            List.add(4 ^ 5, Pair.$("E)P'\\<\u0001;],\u0018|\u0019a\t=G!O'[%\t\u0005H!G\u0005L&\\\u001dG!O'[%ZhR"));
            boolean var10012 = true;
            List.add((int)var17, Pair.$("\th\thO$F)]h]!D-\u0012"));
            boolean var10011 = true;
            List.add(2, Pair.$("h\th\t>L+\u001bh[-Z'E=]!F&\u0012"));
            boolean var10010 = true;
            List.add((int)var17, Pair.$("\th\th_-Jz\t%F=Z-\u0012"));
            boolean var25 = true;
            List.add(3, Pair.$("5\u0012"));
            break;
         }

         String var19 = (String)List.get(var5);
         String var22 = Pair.$("u;\u0002");
         String var11 = Pair.$("\t");
         String var6 = String.replaceAll(var22, var11);
         String var10007 = Pair.$("\\&@.F:DhO$F)]h]!D-\u0012");
         String var12 = "";
         String.replace(var10007, var12);
         String var10008 = Pair.$("=G!O'[%\t>L+\u001bh[-Z'E=]!F&\u0012");
         String var13 = "";
         var10008 = String.replace(var10008, var13);
         String var10009 = Pair.$("\\&@.F:Dh_-Jz\t%F=Z-\u0012");
         var5++;
         String var14 = "";
         List.set((int)var10008, String.replace(var10009, var14));
      } while (var4 != null);

      String var23 = Pair.$("#");
      Object var15 = var17;
      return Collections.singletonList(String.join(var23, (Iterable<? extends CharSequence>)var15));
   }

   @Override
   public String method_34233(boolean var1, String var2) {
      return "";
   }

   private static class_151 a(class_151 var0) {
      return var0;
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
