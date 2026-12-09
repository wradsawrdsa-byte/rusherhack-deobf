package org.rusherhack.client.impl.render;

import java.awt.Font;
import java.lang.runtime.ObjectMethods;
import java.util.Locale;
import net.minecraft.class_151;
import org.rusherhack.client.api.setting.ModeSetting;
import org.rusherhack.client.impl.Module_A04050;
import org.rusherhack.core.interfaces.IHideable;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.locale.Language;
import org.rusherhack.core.setting.Setting;

public final class NamedImpl2 implements INamed, IHideable {
   private final NamedImpl Module_2B0DD0;
   private final String Rusherhack$14;
   private final NamedImpl r;
   private final NamedImpl C_0201;
   private final NamedImpl C_022A;

   public NamedImpl C_00ED() {
      String[] var3 = C_021A.Module_5F6448();
      Record var10001 = Ǜ();
      if (var3 != null) {
         if (var10001 != null) {
            return Ǜ();
         }

         var10001 = this;
         BooleanSetting$8();
      }

      if (var3 != null) {
         if (var10001 != null) {
            return BooleanSetting$8();
         }

         var10001 = this;
         ė();
      }

      if (var3 != null) {
         if (var10001 != null) {
            return ė();
         }

         var10001 = this;
         Module_5A0BAB();
      }

      if (var3 != null) {
         if (var10001 == null) {
            return null;
         }

         var10001 = this;
         Module_5A0BAB();
      }

      return var10001;
   }

   @Override
   public final boolean equals(Object var1) {
      Object var2 = var1;
      var1 = this;
      return var2 == this || (var2 instanceof NamedImpl2 && java.util.Objects.equals(this.Rusherhack$14, ((NamedImpl2)var2).Rusherhack$14) && java.util.Objects.equals(this.r, ((NamedImpl2)var2).r) && java.util.Objects.equals(this.Module_2B0DD0, ((NamedImpl2)var2).Module_2B0DD0) && java.util.Objects.equals(this.C_0201, ((NamedImpl2)var2).C_0201) && java.util.Objects.equals(this.C_022A, ((NamedImpl2)var2).C_022A));
   }

   public NamedImpl BooleanSetting$8() {
      return this.Module_2B0DD0;
   }

   @Override
   public boolean isHidden() {
      C_021A.Module_5F6448();
      ModeSetting var10001 = Module_A04050.RenderImpl4.Module_BE0AEA;
      Language var9 = (Language)Setting.getValue();
      ModeSetting var3 = var10001;
      NamedImpl var7;
      if ((var7 = C_00ED()) != null) {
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
      return this.Rusherhack$14;
   }

   public NamedImpl ė() {
      return this.C_0201;
   }

   public NamedImpl2(String var1, NamedImpl var2, NamedImpl var3, NamedImpl var4, NamedImpl var5) {
      NamedImpl var6 = var5;
      NamedImpl2 var7 = this;
      super();
      var7.Rusherhack$14 = var1;
      var7.r = var2;
      var7.Module_2B0DD0 = var3;
      var7.C_0201 = var4;
      var7.C_022A = var6;
   }

   public NamedImpl Ǜ() {
      return this.r;
   }

   public NamedImpl Module_5A0BAB() {
      return this.C_022A;
   }

   @Override
   public String getName() {
      return this.Rusherhack$14;
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }
}
