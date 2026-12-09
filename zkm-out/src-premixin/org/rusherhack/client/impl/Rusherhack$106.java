package org.rusherhack.client.impl;

import java.lang.runtime.ObjectMethods;

public final class Rusherhack$106 {
   public final String RichTextView$2;
   public final String field_04F0;

   @Override
   public final boolean equals(Object var1) {
      Object var2 = var1;
      var1 = this;
      return var2 == this || (var2 instanceof Rusherhack$106 && java.util.Objects.equals(this.field_04F0, ((Rusherhack$106)var2).field_04F0) && java.util.Objects.equals(this.RichTextView$2, ((Rusherhack$106)var2).RichTextView$2));
   }

   public Rusherhack$106(String var1, String var2) {
      String var3 = var2;
      Rusherhack$106 var4 = this;
      super();
      var4.field_04F0 = var1;
      var4.RichTextView$2 = var3;
   }

   public String member_0228() {
      return this.RichTextView$2;
   }

   public String Rusherhack$160() {
      return this.field_04F0;
   }
}
