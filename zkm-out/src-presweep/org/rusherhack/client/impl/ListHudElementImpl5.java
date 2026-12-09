package org.rusherhack.client.impl;

import it.unimi.dsi.fastutil.objects.Object2ObjectMap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.class_151;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.bind.IBindManager;
import org.rusherhack.client.api.feature.hud.HudElement;
import org.rusherhack.client.api.feature.hud.HudElement$Alignment;
import org.rusherhack.client.api.feature.hud.ListHudElement;
import org.rusherhack.client.api.feature.hud.ListHudElement$ListItem;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.client.api.utils.objects.Scrollbar;
import org.rusherhack.core.bind.key.IKey;
import org.rusherhack.core.bind.key.NullKey;
import org.rusherhack.core.feature.IFeatureConfigurable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;

public final class ListHudElementImpl5 extends ListHudElement {
   public final BooleanSetting Ż;
   private static final Map p = new HashMap(13);

   public ListHudElementImpl5() {
      int var10000 = 2 ^ 3;
      super(Scrollbar.$("q/_<S\u0002U=H"));
      String var10007 = ElementBase.$("\u0006{(y$z!g");
      int var10010 = 2 ^ 3;
      this.Ż = new BooleanSetting(var10007, true ^ true);
      HudElement.setDescription(Scrollbar.$("p'O:On]\"PnS(\u001c7S;NnQ/_<S=\u001c/R*\u001c:T+U<\u001c%Y7^'R*O"));
      int var10004 = 1;
      Setting[] var10002 = new Setting[this];
      var10004 = true;
      var10004 = 5 >> 3;
      boolean var10006 = true;
      var10002[var10004] = this.Ż;
      IFeatureConfigurable.registerSettings(var10002);
   }

   public boolean ƅ(JsonSerializableImpl2 var1) {
      boolean var4 = ListHudElementImpl4.Module_46A647();
      JsonSerializableImpl2 var5 = var1;
      RusherHackAPI.getBindManager();
      IBindManager.getBindRegistry();
      IKey var6;
      if ((var6 = (IKey)Object2ObjectMap.get(var5)) != null && var6 != NullKey.INSTANCE) {
         int var7 = 4 ^ 5;
         return true ^ true;
      } else {
         boolean var10004 = true;
         return false;
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   @Override
   public void tick() {
      ListHudElementImpl5 var5 = this;
      Object var10000 = ListHudElementImpl4.Module_46A647();
      var5.tick();
      Object var3 = var10000;
      new ArrayList();
      this(RusherhackImpl38.Game$7());
      List.removeIf(var1 -> {
         boolean var4 = ListHudElementImpl4.Module_46A647();
         JsonSerializableImpl2 var5x = var1;
         if (!ƅ(var5x)) {
            int var6x = 2 ^ 3;
            return true ^ true;
         } else {
            boolean var10003 = true;
            return false;
         }
      });
      ListHudElement.getMembers();
      Iterator var8 = List.iterator();

      Iterator var10008;
      while (true) {
         if (Iterator.hasNext()) {
            ListHudElement$ListItem var6;
            ListHudElement$ListItem var10007 = var6 = (ListHudElement$ListItem)Iterator.next();
            if (var3 != false) {
               boolean var10 = var10007 instanceof ListHudElement$ListItem$6;
               var10008 = (Iterator)var3;
               if (var3 == false) {
                  break;
               }

               if (!var10) {
                  continue;
               }

               var10007 = var6;
            }

            ListHudElement$ListItem$6 var7 = (ListHudElement$ListItem$6)var10007;
            List.remove(var7.RenderImpl6);
            if (var3 != false) {
               continue;
            }
         }

         var8 = List.iterator();
         var10008 = Iterator.hasNext();
         break;
      }

      while (var10008 != false) {
         var10008 = var8;
         JsonSerializableImpl2 var9 = (JsonSerializableImpl2)Iterator.next();
         ListHudElement.add(new ListHudElement$ListItem$6(var5, var5, var9));
         Iterator.hasNext();
      }
   }

   @Override
   public HudElement$Alignment getAlignment() {
      return super.getAlignment();
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static String e(byte[] var0) {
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
