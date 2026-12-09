package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_151;
import net.minecraft.class_2561;
import org.rusherhack.client.api.events.client.chat.EventAddChat;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.core.event.subscribe.Subscribe;

public final class Module_EE8105 extends ToggleableModule {
   private static final Map e = new HashMap(13);

   public Module_EE8105() {
      super(
         RusherhackImpl25.C_0121("\u0016o4s\u0016h9h't"), org.rusherhack.client.impl.render.RenderImpl3.Ǥ("\u000b]7B+\u0015;]9AxV7Y7G+\u00151[xV0T,\u0015;Y1P6A+\\<P"), ModuleCategory.CHAT
      );
   }

   @Subscribe
   private void Module_ADB0EF(EventAddChat var1) {
      EventAddChat.getChatComponent();
      String var10 = class_2561.getString();
      if (String.contains(RusherhackImpl25.C_0121("!"))) {
         String var10005 = org.rusherhack.client.impl.render.RenderImpl3.Ǥ("\u0013");
         String var9 = "§";
         EventAddChat.setChatComponent(class_2561.method_43470(String.replace(var10005, var9)));
      }
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static String a(byte[] var0) {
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
