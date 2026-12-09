package org.rusherhack.client.impl;

import it.unimi.dsi.fastutil.objects.Object2ObjectMap;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.bind.IBindManager;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.BindSetting;
import org.rusherhack.core.bind.key.IKey;

public final class Б extends BindSetting {
   private static int Ĝ;

   public IKey Ͽ() {
      RusherHackAPI.getBindManager();
      IBindManager.getBindRegistry();
      return (IKey)Object2ObjectMap.get(this.ń);
   }

   @Override
   public Object getValue() {
      return Ͽ();
   }

   @Override
   public void setValue(Object var1) {
      Object var2 = var1;
      տ((IKey & IKey)var2);
   }

   public Б(Ա var1, String var2, String var3, IKey var4, ToggleableModule var5) {
      ToggleableModule var6 = var5;
      Б var7 = this;
      var7.ń = var6;
      this(var2, var3, var4);
   }

   public void տ(IKey var1) {
      IKey var9 = var1;
      Б var10 = this;
      RusherHackAPI.getBindManager();
      IKey var8 = var9;
      IBindManager.setBind(var10.ń, var8);
      var10.setValue(var9);
   }

   public static void Ɍ(int var0) {
      Ĝ = var0;
   }

   public static int Ȁ() {
      return Ĝ;
   }

   public static int ʲ() {
      int var0 = Ȁ();
      return var0 == 0 ? 109 : 0;
   }

   static {
      if (ʲ() != 0) {
         Ɍ(126);
      }
   }
}
