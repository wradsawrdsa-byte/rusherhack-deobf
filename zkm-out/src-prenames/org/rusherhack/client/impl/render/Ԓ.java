package org.rusherhack.client.impl.render;

import java.awt.Font;
import java.lang.runtime.ObjectMethods;
import java.util.Locale;
import net.minecraft.class_151;
import org.rusherhack.client.api.setting.ModeSetting;
import org.rusherhack.client.impl.μ;
import org.rusherhack.core.interfaces.IHideable;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.locale.Language;
import org.rusherhack.core.setting.Setting;

public final class Ԓ implements INamed, IHideable {
   private final ē ɑ;
   private final String Ү;
   private final ē r;
   private final ē ȁ;
   private final ē Ȫ;

   public ē í() {
      String[] var3 = Ț.ѭ();
      Record var10001 = Ǜ();
      if (var3 != null) {
         if (var10001 != null) {
            return Ǜ();
         }

         var10001 = this;
         ȷ();
      }

      if (var3 != null) {
         if (var10001 != null) {
            return ȷ();
         }

         var10001 = this;
         ė();
      }

      if (var3 != null) {
         if (var10001 != null) {
            return ė();
         }

         var10001 = this;
         ȼ();
      }

      if (var3 != null) {
         if (var10001 == null) {
            return null;
         }

         var10001 = this;
         ȼ();
      }

      return var10001;
   }

   @Override
   public final boolean equals(Object var1) {
      Object var2 = var1;
      var1 = this;
      return var2 == this || (var2 instanceof Ԓ && java.util.Objects.equals(this.Ү, ((Ԓ)var2).Ү) && java.util.Objects.equals(this.r, ((Ԓ)var2).r) && java.util.Objects.equals(this.ɑ, ((Ԓ)var2).ɑ) && java.util.Objects.equals(this.ȁ, ((Ԓ)var2).ȁ) && java.util.Objects.equals(this.Ȫ, ((Ԓ)var2).Ȫ));
   }

   public ē ȷ() {
      return this.ɑ;
   }

   @Override
   public boolean isHidden() {
      Ț.ѭ();
      ModeSetting var10001 = μ.ę.я;
      Language var9 = (Language)Setting.getValue();
      ModeSetting var3 = var10001;
      ē var7;
      if ((var7 = í()) != null) {
         Language.getLocale();
         Locale.getDisplayLanguage(Language.getLocale());
         int var10;
         int var6 = ((Object[])(var10 = (int)String.toCharArray())).length;
         Font var10006 = 3 >> 2;
         boolean var10008 = true;
         Font var5 = var10006;

         while (var10006 < var6) {
            char var8 = (char)((Object[])var10)[var5];
            var10006 = var7.Ȣ;
            boolean var10007 = Font.canDisplay(var8);
            if (var3 == null) {
               return (boolean)var9;
            }

            if (var3 != null) {
               if (!var10007) {
                  int var10009 = 2 ^ 3;
                  return true ^ true;
               }

               var5++;
            }
         }
      }

      boolean var10004 = true;
      return false;
   }

   public String Ա() {
      return this.Ү;
   }

   public ē ė() {
      return this.ȁ;
   }

   public Ԓ(String var1, ē var2, ē var3, ē var4, ē var5) {
      ē var6 = var5;
      Ԓ var7 = this;
      super();
      var7.Ү = var1;
      var7.r = var2;
      var7.ɑ = var3;
      var7.ȁ = var4;
      var7.Ȫ = var6;
   }

   public ē Ǜ() {
      return this.r;
   }

   public ē ȼ() {
      return this.Ȫ;
   }

   @Override
   public String getName() {
      return this.Ү;
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }
}
