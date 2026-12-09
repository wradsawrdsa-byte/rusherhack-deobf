package org.rusherhack.client.impl;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.command.arg.EnchantReference;
import org.rusherhack.client.api.render.DrawMode;
import org.rusherhack.core.serialize.TextSerializable;

public final class ʢ implements TextSerializable {
   public final List<String> յ = new ArrayList<>();

   @Override
   public boolean deserialize(Object var1) {
      Object var2 = var1;
      return ſ((String)var2);
   }

   @Override
   public Object serialize() {
      return È();
   }

   public String È() {
      String var10000 = ȩ.i();
      StringBuilder var4 = new StringBuilder();
      String var3 = var10000;
      Iterator var7 = List.iterator();

      String var10003;
      while (true) {
         if (!Iterator.hasNext()) {
            var10003 = StringBuilder.toString();
            break;
         }

         var10003 = (String)Iterator.next();
         if (var3 != null) {
            break;
         }

         String var6 = var10003;
         StringBuilder.append(var6);
         StringBuilder.append(DrawMode.$("\r"));
      }

      return var10003;
   }

   public boolean ſ(String var1) {
      ʢ var10 = this;
      String var10002 = "O";
      List var10003 = var10.յ;
      List.clear();
      String var11 = EnchantReference.$((String)var10003);
      String var8 = "";
      String.replace(var11, var8);
      String[] var9 = String.split(DrawMode.$("\r"));
      List.addAll(Arrays.asList(var9));
      int var10006 = 2 ^ 3;
      return true ^ true;
   }

   public List<String> ɦ() {
      ʢ var3 = this;
      ArrayList var4 = new ArrayList<>(var3.յ);
      List.removeIf(String::isBlank);
      return var4;
   }

   @Override
   public boolean shouldSerialize(boolean var1) {
      String var4 = ȩ.i();
      boolean var5 = var1;
      if (!var5) {
         int var6 = 2 ^ 3;
         return true ^ true;
      } else {
         boolean var10002 = true;
         return false;
      }
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }
}
