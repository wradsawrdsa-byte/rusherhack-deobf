package org.rusherhack.client.impl;

import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_243;
import net.minecraft.class_746;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.exceptions.DispatchException;
import org.rusherhack.core.event.EventBus;
import org.rusherhack.core.event.subscribe.Subscribe;

public final class I extends Command {
   private class_243 ƿ;
   private final DecimalFormat EventCancellableImpl18 = new DecimalFormat(DispatchException.$("vDvZ"));
   private static final Map g = new HashMap(13);

   public I() {
      super(DispatchException.$("\u000e#\u000b2\u0002%\u0005)\u0018\"\u0019"), org.rusherhack.client.RusherhackImpl15.CommandImpl4("IPqYn\u0015dZh\u0015j]xGx\u0015dZh\u0015qTnA=QtPy"));
      int var10003 = 1;
      String[] var10001 = new String[2];
      var10003 = true;
      var10003 = 5 >> 3;
      int var10005 = 1;
      var10001[var10003] = org.rusherhack.client.RusherhackImpl15.CommandImpl4("yP|Au");
      var10005 = 2 ^ 3;
      var10001[2 ^ 3] = DispatchException.$("\"\u000f'\u001e.\u001a)\u0019");
      AbstractCommand.addAliases(var10001);
      EventBus.subscribe(this);
   }

   @Subscribe
   private void RusherhackImpl13(org.rusherhack.client.impl.events.game.C_0448 var1) {
      class_746 var10001 = Globals.mc.field_1724;
      class_243 var8 = class_746.method_73189();
      ((I)var10001).ƿ = var8;
   }

   @CommandExecutor
   private String П() {
      if (this.ƿ == null) {
         return org.rusherhack.client.RusherhackImpl15.CommandImpl4("SZ=QxTi]n\u0015{Zh[y");
      }

      DispatchException.$("\u001f\u00053J*\u000b5\u001ef\u000e/\u000f\"J'\u001ef2|Jc\u0019jJ\u001fPfO5Ff0|Jc\u0019");
      int var10003 = 1;
      Object[] var10001 = new Object[3];
      var10003 = true;
      var10003 = 3 >> 2;
      boolean var10005 = true;
      ((Object[])var10003)[this.EventCancellableImpl18] = (int)DecimalFormat.format(this.ƿ.field_1352);
      int var10006 = 4 ^ 5;
      ((Object[])(4 ^ 5))[this.EventCancellableImpl18] = (int)DecimalFormat.format(this.ƿ.field_1351);
      boolean var10007 = true;
      ((Object[])2)[this.EventCancellableImpl18] = (Object)DecimalFormat.format(this.ƿ.field_1350);
      Object[] var7 = var10001;
      return String.format((String)var10001, var7);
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
