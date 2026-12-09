package org.rusherhack.client.impl;

import it.unimi.dsi.fastutil.objects.Object2ObjectMap;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.bind.IBindManager;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.BindSetting;
import org.rusherhack.core.bind.key.IKey;

public final class BindSetting$2 extends BindSetting {
   private static int DataOutputImpl;

   public IKey Rusherhack$86() {
      RusherHackAPI.getBindManager();
      IBindManager.getBindRegistry();
      return (IKey)Object2ObjectMap.get(this.RusherhackImpl54);
   }

   @Override
   public Object getValue() {
      return Rusherhack$86();
   }

   @Override
   public void setValue(Object var1) {
      Object var2 = var1;
      C_057F((IKey & IKey)var2);
   }

   public BindSetting$2(RusherhackImpl23 var1, String var2, String var3, IKey var4, ToggleableModule var5) {
      ToggleableModule var6 = var5;
      BindSetting$2 var7 = this;
      var7.RusherhackImpl54 = var6;
      this(var2, var3, var4);
   }

   public void C_057F(IKey var1) {
      IKey var9 = var1;
      BindSetting$2 var10 = this;
      RusherHackAPI.getBindManager();
      IKey var8 = var9;
      IBindManager.setBind(var10.RusherhackImpl54, var8);
      var10.setValue(var9);
   }

   public static void Ɍ(int var0) {
      DataOutputImpl = var0;
   }

   public static int Ȁ() {
      return DataOutputImpl;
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
