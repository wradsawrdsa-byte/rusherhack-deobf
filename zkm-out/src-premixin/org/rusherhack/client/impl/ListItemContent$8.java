package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.IdentifierException;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.ui.window.content.ListItemContent;
import org.rusherhack.client.api.ui.window.context.ContextAction;
import org.rusherhack.client.api.ui.window.view.ListView;
import org.rusherhack.client.api.ui.window.view.ListView$Column;
import org.rusherhack.client.api.utils.objects.PlayerRelation;

public final class ListItemContent$8 extends ListItemContent {
   public final PlayerRelation Rusherhack$95;
   private static final Map f = new HashMap(13);

   public ListItemContent$8(ResizeableWindowImpl7 var1, PlayerRelation var2, ListView var3) {
      ListView var4 = var3;
      ListItemContent$8 var5 = this;
      this(var1, var4);
      var5.Rusherhack$95 = var2;
      List.add(new ContextAction(org.rusherhack.client.RusherhackImpl15.CommandImpl4("qxYxAx"), () -> {
         org.rusherhack.client.RusherhackImpl49.member_04D6();
         member_01BC.removeFriend(PlayerRelation.username());
      }));
   }

   @Override
   public String getAsString(ListView$Column var1) {
      boolean var4 = ResizeableWindowImpl3.member_03A3();
      String var10001 = ListView$Column.getName();
      if (var4) {
         if (String.equalsIgnoreCase(RenderContext.$("0y x+k(o"))) {
            return PlayerRelation.username();
         }

         org.rusherhack.client.RusherhackImpl15.CommandImpl4("[hYq");
      }

      return var10001;
   }

   private static IdentifierException elementCodec(IdentifierException var0) {
      return var0;
   }

   private static String keyCodec(byte[] var0) {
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
