package org.rusherhack.client.api.events.render;

import org.rusherhack.client.api.utils.objects.PlayerMessage;
import org.rusherhack.core.command.argument.StringCapture;

public enum EventRenderEntity$ItemFrameParts$Part {
   ITEM,
   ENTITY;

   EventRenderEntity$ItemFrameParts$Part() {
      int var3 = var2;
      EventRenderEntity$ItemFrameParts$Part var4 = this;
      this(var1, var3);
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      String var10002 = PlayerMessage.$("-\u000f<\b<\u0018");
      int var10003 = 2 & 5;
      int var10005 = 1;
      ENTITY = new EventRenderEntity$ItemFrameParts$Part();
      var10002 = StringCapture.$("\u0006\u001b\n\u0002");
      var10005 = 5 >> 2;
      ITEM = new EventRenderEntity$ItemFrameParts$Part();
   }

   private static EventRenderEntity$ItemFrameParts$Part[] Module_1A2A56() {
      int var10002 = 1;
      EventRenderEntity$ItemFrameParts$Part[] var10000 = new EventRenderEntity$ItemFrameParts$Part[2];
      var10002 = true;
      var10002 = 2 & 5;
      int var10004 = 1;
      var10000[var10002] = ENTITY;
      var10004 = 2 ^ 3;
      var10000[2 ^ 3] = ITEM;
      return var10000;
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
