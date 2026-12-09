package org.rusherhack.client.impl;

import org.rusherhack.core.setting.Setting;

public abstract class Rusherhack$6 {
   public final String member_04CA;
   private static Setting[] member_0219;

   public Rusherhack$6(String var1) {
      String var2 = var1;
      Rusherhack$6 var3 = this;
      super();
      var3.member_04CA = var2;
   }

   public String method_0204() {
      return "%" + this.member_04CA + "%";
   }

   public abstract String Rusherhack$6();

   public static void Module_9862F5(Setting[] var0) {
      member_0219 = var0;
   }

   public static Setting[] member_028B() {
      return member_0219;
   }

   static {
      if (member_028B() == null) {
         Module_9862F5(new Setting[3]);
      }
   }
}
