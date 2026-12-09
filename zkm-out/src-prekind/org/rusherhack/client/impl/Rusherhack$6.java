package org.rusherhack.client.impl;

import org.rusherhack.core.setting.Setting;

public abstract class Rusherhack$6 {
   public final String C_04CA;
   private static Setting[] C_0219;

   public Rusherhack$6(String var1) {
      String var2 = var1;
      Rusherhack$6 var3 = this;
      super();
      var3.C_04CA = var2;
   }

   public String C_0204() {
      return "%" + this.C_04CA + "%";
   }

   public abstract String Rusherhack$6();

   public static void Module_9862F5(Setting[] var0) {
      C_0219 = var0;
   }

   public static Setting[] C_028B() {
      return C_0219;
   }

   static {
      if (C_028B() == null) {
         Module_9862F5(new Setting[3]);
      }
   }
}
