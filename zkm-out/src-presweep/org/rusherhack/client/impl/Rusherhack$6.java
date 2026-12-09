package org.rusherhack.client.impl;

import org.rusherhack.core.setting.Setting;

public abstract class Rusherhack$6 {
   public final String ӊ;
   private static Setting[] ș;

   public Rusherhack$6(String var1) {
      String var2 = var1;
      Rusherhack$6 var3 = this;
      super();
      var3.ӊ = var2;
   }

   public String Ȅ() {
      return "%" + this.ӊ + "%";
   }

   public abstract String Rusherhack$6();

   public static void Module_9862F5(Setting[] var0) {
      ș = var0;
   }

   public static Setting[] ʋ() {
      return ș;
   }

   static {
      if (ʋ() == null) {
         Module_9862F5(new Setting[3]);
      }
   }
}
