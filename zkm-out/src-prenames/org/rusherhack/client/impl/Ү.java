package org.rusherhack.client.impl;

import com.mojang.authlib.GameProfile;
import java.lang.runtime.ObjectMethods;
import net.minecraft.class_1657;
import net.minecraft.class_243;

public final class Ү {
   public final long Ή;
   public final class_243 Ϻ;
   public final class_1657 Ё;
   public final GameProfile Ͳ;

   public long ɔ() {
      return this.Ή;
   }

   public Ү(GameProfile var1, class_243 var2, class_1657 var3, long var4) {
      class_1657 var6 = var3;
      Ү var7 = this;
      super();
      var7.Ͳ = var1;
      var7.Ϻ = var2;
      var7.Ё = var6;
      var7.Ή = var4;
   }

   public class_243 ճ() {
      return this.Ϻ;
   }

   @Override
   public final boolean equals(Object var1) {
      Object var2 = var1;
      var1 = this;
      return var2 == this || (var2 instanceof Ү && java.util.Objects.equals(this.Ͳ, ((Ү)var2).Ͳ) && java.util.Objects.equals(this.Ϻ, ((Ү)var2).Ϻ) && java.util.Objects.equals(this.Ё, ((Ү)var2).Ё) && java.util.Objects.equals(this.Ή, ((Ү)var2).Ή));
   }

   public class_1657 Y() {
      return this.Ё;
   }

   public GameProfile Ɂ() {
      return this.Ͳ;
   }
}
