package org.rusherhack.client.impl;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import net.minecraft.IdentifierException;
import org.rusherhack.client.api.feature.command.arg.ItemReference;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.core.serialize.TextSerializable;

public final class Rusherhack$37 implements TextSerializable {
   private List<String> member_0151;

   public String C_0122() {
      String var10000 = Module_A8CD24.i();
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
         StringBuilder.append(ItemReference.$("|"));
      }

      return var10003;
   }

   @Override
   public Object serialize() {
      return C_0122();
   }

   public void EventImpl3(String... var1) {
      String[] var2 = var1;
      List.addAll(Arrays.asList(var2));
   }

   public Rusherhack$37() {
      ArrayList var7 = new ArrayList();
      this.member_0151 = var7;
   }

   public List<String> C_04D1() {
      Rusherhack$37 var3 = this;
      ArrayList var4 = new ArrayList<>(var3.member_0151);
      List.removeIf(String::isBlank);
      return var4;
   }

   @Override
   public boolean deserialize(Object var1) {
      Object var2 = var1;
      return member_049A((String)var2);
   }

   public boolean member_049A(String var1) {
      Rusherhack$37 var10 = this;
      String var10002 = "\u0019";
      List var10003 = var10.member_0151;
      List.clear();
      String var11 = ElementBase.$((String)var10003);
      String var8 = "";
      String.replace(var11, var8);
      String[] var9 = String.split(ItemReference.$("|"));
      List.addAll(Arrays.asList(var9));
      int var10006 = 5 >> 2;
      return (5 >> 2 != 0);
   }

   private static IdentifierException keyCodec(IdentifierException var0) {
      return var0;
   }
}
