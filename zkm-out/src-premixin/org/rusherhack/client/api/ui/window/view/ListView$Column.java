package org.rusherhack.client.api.ui.window.view;

import java.util.Comparator;
import org.rusherhack.client.api.ui.window.content.ListItemContent;
import org.rusherhack.core.interfaces.INamed;

public final class ListView$Column implements INamed {
   private final String CommandImpl;
   public final double member_0549;
   private Comparator member_0536;

   public ListView$Column(ListView var1, String var2, double var3) {
      String var5 = var2;
      ListView$Column var6 = this;
      this(var1, var5, null, var3);
      setComparator(Comparator.comparing(var1x -> {
         ListView$Column var2x = this;
         return ListItemContent.getAsString(var2x);
      }));
   }

   public ListView$Column(ListView var1, String var2) {
      String var3 = var2;
      ListView$Column var4 = this;
      this(var1, var3, 1.0);
   }

   public ListView$Column(ListView var1, String var2, Comparator var3, double var4) {
      Comparator var13 = var3;
      ListView$Column var14 = this;
      super();
      var14.CommandImpl = var2;
      Comparator var12 = var13;
      var14.member_0536 = var12;
      var14.member_0549 = var4;
   }

   public void setComparator(Comparator var1) {
      Comparator var9 = var1;
      ListView$Column var10 = this;
      Comparator var8 = var9;
      var10.member_0536 = var8;
   }

   @Override
   public String getName() {
      return this.CommandImpl;
   }

   public Comparator getComparator() {
      return this.member_0536;
   }
}
