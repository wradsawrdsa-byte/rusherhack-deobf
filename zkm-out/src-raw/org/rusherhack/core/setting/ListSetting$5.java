package org.rusherhack.core.setting;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.StringJoiner;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;

public final class ListSetting$5 extends AbstractCommand {
   private static final Map d = new HashMap(13);

   @CommandExecutor
   private String Ɇ() {
      ListSetting$5 var4 = this;
      StringJoiner var3 = new StringJoiner(ElementBase.$("i4"));
      ArrayList var10001 = new ArrayList;
      var4.this$0./* $VF: Unable to resugar constructor */<init>(ListSetting.getList());
      ArrayList var12 = var10001;
      ArrayList.sort(Comparator.comparing(var4.this$0::getElementDisplayName));
      new StringBuilder;
      RenderContext.$("/6*>/6w\u007f*");
      int var10007 = 1;
      Object[] var10005 = new Object[2];
      var10007 = true;
      var10007 = 2 & 5;
      boolean var10009 = true;
      ((Object[])var10007)[var4.this$0] = (int)ListSetting.getDisplayString();
      int var10010 = 3 >> 1;
      ((Object[])(3 >> 1))[var12] = ArrayList.size();
      Object[] var11 = var10005;
      var10005./* $VF: Unable to resugar constructor */<init>(String.format((String)var10005, var11));
      Iterator var13 = ArrayList.iterator();

      while (Iterator.hasNext()) {
         Object var6 = Iterator.next();
         StringJoiner.add(ListSetting.getElementDisplayName(var6));
      }

      StringBuilder.append(var3);
      return StringBuilder.toString();
   }

   public ListSetting$5(ListSetting var1, AbstractCommand var2, String var3, String var4) {
      String var5 = var4;
      ListSetting$5 var6 = this;
      var6.this$0 = var1;
      var6./* $VF: Unable to resugar constructor */<init>(var2, var3, var5);
   }

   private static String b(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = 255 & var0[var4]) < 192) {
            var3[var1++] = (char)var5;
         } else if (var5 < 224) {
            int var6 = (char)((char)(var5 & 31) << 6);
            var5 = var0[++var4];
            var6 = (char)(var6 | (char)(var5 & 63));
            var3[var1++] = (char)var6;
         } else if (var4 < var2 - 2) {
            int var12 = (char)((char)(var5 & 15) << '\f');
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63) << 6);
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63));
            var3[var1++] = (char)var12;
         }
      }

      return new String(var3, 0, var1);
   }
}
