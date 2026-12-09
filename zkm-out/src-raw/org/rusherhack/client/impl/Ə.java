package org.rusherhack.client.impl;

import org.rusherhack.core.setting.Setting;

public abstract class ə {
   public final String ӊ;
   private static Setting[] ș;

   public ə(String var1) {
      String var2 = var1;
      ə var3 = this;
      var3./* $VF: Unable to resugar constructor */<init>();
      var3.ӊ = var2;
   }

   public String Ȅ() {
      return "%" + this.ӊ + "%";
   }

   public abstract String ə();

   public static void ƭ(Setting[] var0) {
      ș = var0;
   }

   public static Setting[] ʋ() {
      return ș;
   }

   static {
      if (ʋ() == null) {
         ƭ(new Setting[3]);
      }
   }
}
