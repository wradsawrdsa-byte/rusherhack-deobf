package org.rusherhack.core.locale;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import net.minecraft.IdentifierException;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.setting.Setting;

public final class Language implements INamed {
   private final Locale field_0179;
   private final HashMap<String, String> member_0479;
   private final String member_02B2;
   private String C_04A5;
   private static String BooleanSetting$7;

   @Override
   public String getName() {
      return this.member_02B2;
   }

   public Language(String var1, String var2, Locale var3) {
      Locale var12 = var3;
      Language var13 = this;
      Module_03EAC8();
      super();
      var13.member_0479 = new HashMap<>();
      var13.member_02B2 = var1;
      String var11 = var2;
      var13.C_04A5 = var11;
      var13.field_0179 = var12;
   }

   public String translate(String var1) {
      String var2 = var1;
      return (String)HashMap.get(var2);
   }

   public Map<String, String> getMap() {
      return this.member_0479;
   }

   @Override
   public boolean equals(Object var1) {
      String var8;
      String var4 = Module_03EAC8();
      Object var5 = var1;
      var1 = this;
      var8 = var5 instanceof Language;
      label36:
      if (var4 != null) {
         if (var8 != false) {
            this = (Language)var5;
            var8 = var1.member_02B2;
            boolean var10001 = String.equals(this.member_02B2);
            if (var4 == null) {
               break label36;
            }

            if (var10001) {
               boolean var10002 = Locale.equals(this.field_0179);
               if (var4 == null) {
                  break label36;
               }

               if (var10002) {
                  int var10004 = 5 >> 2;
                  return (5 >> 2 != 0);
               }
            }
         }

         var8 = false;
         boolean var9 = true;
      }

      if (Setting.member_0509()) {
         C_04A8("WtDWBb");
      }

      return (boolean)var8;
   }

   public Language(String var1, String var2) {
      String var3 = var2;
      Language var4 = this;
      this(var1, var3, Locale.forLanguageTag(var1));
   }

   public void add(String var1, String var2) {
      String var3 = var2;
      HashMap.put(var1, var3);
   }

   public static Language getDefaultLanguage() {
      return new Language(Locale.getDefault());
   }

   @Override
   public String getDisplayName() {
      return this.C_04A5;
   }

   @Override
   public int hashCode() {
      String.hashCode();
      return this.field_0179 ^ Locale.hashCode();
   }

   public Language(String var1, Locale var2) {
      Locale var3 = var2;
      Language var4 = this;
      this(var1, var3.getDisplayLanguage(), var3);
   }

   public void setDisplayName(String var1) {
      String var9 = var1;
      Language var10 = this;
      String var8 = var9;
      var10.C_04A5 = var8;
   }

   public Language(Locale var1) {
      Locale var2 = var1;
      Language var3 = this;
      this(var2.toLanguageTag(), var2.getDisplayLanguage(), var2);
   }

   public String translate(String var1, String var2) {
      String var3 = var2;
      return HashMap.getOrDefault(var1, var3);
   }

   public Locale getLocale() {
      return this.field_0179;
   }

   public static void C_04A8(String var0) {
      BooleanSetting$7 = var0;
   }

   public static String Module_03EAC8() {
      return BooleanSetting$7;
   }

   static {
      if (Module_03EAC8() == null) {
         C_04A8("oCDAbc");
      }
   }

   private static IdentifierException keyCodec(IdentifierException var0) {
      return var0;
   }
}
