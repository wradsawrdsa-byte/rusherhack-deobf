package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.components.ChatComponent;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.api.ui.window.view.RichTextView;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.setting.Setting;

public final class CommandImpl18 extends Command {
   private static final long elementCodec = 11970116274165L;
   private static final Map g = new HashMap(13);

   @CommandExecutor
   private String member_0472() {
      long var1 = elementCodec ^ 12686021797109L;
      Setting[] var3 = member_0208.Module_3DA9FF();
      if (Globals.mc.screen instanceof RusherhackImpl3) {
         ResizeableWindowImpl3.travelCommand();
         RichTextView.clear();
         int var5 = 8116;
         long var6 = 1479434440397650639L ^ var1;
         return Animation.$("^\u000ex\u0003o\u0007yB~\rs\u0011r\u000ex");
      } else {
         Gui.getChat();
         int var10002 = 5 >> 3;
         boolean var10004 = true;
         ChatComponent.clearMessages((var10002 != 0));
         var10002 = 3189;
         long var10003 = 2358242169222555912L ^ var1;
         return org.rusherhack.client.impl.render.RenderImpl7.C_022D("Ssu~bzt?swqk");
      }
   }

   public CommandImpl18() {
      member_0208.Module_3DA9FF();
      super(org.rusherhack.client.impl.render.RenderImpl7.C_022D("||zqm"), Animation.$("^\u000ex\u0003oB~\n|\u0016=\u0003s\u0006=\u0001r\fn\rq\u0007=\rh\u0016m\u0017i"));
      int var10004 = 1;
      String[] var10002 = new String[3];
      var10004 = true;
      var10004 = 2 & 5;
      int var10006 = 1;
      var10002[var10004] = org.rusherhack.client.impl.render.RenderImpl7.C_022D("||m");
      var10006 = 4 ^ 5;
      var10002[4 ^ 5] = Animation.$("\u0001q");
      boolean var7 = true;
      var10002[2] = org.rusherhack.client.impl.render.RenderImpl7.C_022D("||zqq");
      AbstractCommand.addAliases(var10002);
      CommandImpl18 var3 = this;
      if (var3 == null) {
         Setting.member_01EC(false);
      }
   }

   private static String elementCodec(byte[] var0) {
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
