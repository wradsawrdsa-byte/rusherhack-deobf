package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import net.minecraft.network.chat.Component;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.DisconnectedScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.MutableComponent;
import org.rusherhack.client.api.accessors.gui.IMixinDisconnectedScreen;
import org.rusherhack.client.api.ui.ElementBase;

public final class Rusherhack$23 extends DisconnectedScreen {
   private boolean Module_374534;
   private final Future<Boolean> drawnCommand;
   private static final Map d = new HashMap(13);

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   @Override
   public void tick() {
      Rusherhack$23 var5;
      Screen var14;
      label38: {
         label37: {
            boolean var3 = ResizeableWindowImpl3.FileOutput$2();
            var5 = this;
            var5.tick();
            Future var10001 = Future.isDone();
            if (!var3) {
               if (var10001 == false) {
                  return;
               }

               try {
                  var14 = var5;
                  if (var3) {
                     break label38;
                  }

                  var10001 = var5.drawnCommand;
                  Boolean var10002 = (Boolean)Future.get();
                  Boolean.booleanValue();
               } catch (InterruptedException | ExecutionException var12) {
                  break label37;
               }
            }

            try {
               if (var10001 != false) {
                  int var10 = 3 >> 1;
                  var5.Module_374534 = (var10 != 0);
               }
            } catch (InterruptedException | ExecutionException var11) {
            }
         }

         var14 = IMixinDisconnectedScreen.getParent();
      }

      Screen var4 = var14;
      MutableComponent var13;
      if (var5.Module_374534) {
         var13 = Component.literal(ElementBase.$("\u001ef0g-q7|$w.IeG0w&q6g#a)x<47qhu0`-q+`,w$` pk4\u0015x u6qe`7me~*}+}+se`-qeg f3q74$s$}+:"));
      } else {
         var13 = Component.literal(
            method_00C1.member_04FE("\f5\"4?\"%/6$<\u001aw\u00016.;\"3g#(w&\"38*63>$6+;>w52j62#/2)#.4&#\"w>82yg\u0007+2&$\"w3%>w524#&%3>)0g#/2g0&:\"y")
         );
      }

      Minecraft.setScreen(new DisconnectedScreen(var4, var5.title, var13));
   }

   public Future<Boolean> Module_A8CD24() {
      return this.drawnCommand;
   }

   public boolean method_04B8() {
      return this.Module_374534;
   }

   public Rusherhack$23(Screen var1, Future<Boolean> var2) {
      Future var10 = var2;
      Rusherhack$23 var11 = this;
      int var10003 = 2 & 5;
      this(var1, CommonComponents.CONNECT_FAILED, Component.literal(method_00C1.member_04FE("\f5\"4?\"%/6$<\u001aw\u001424$.8)w!6.;\"3kw&#32*'3>)0g#(w&\"38*63>$6+;>w52j62#/2)#.4&#\"w>82y")));
      boolean var10005 = true;
      int var9 = var10003;
      var11.Module_374534 = (var9 != 0);
      var11.drawnCommand = var10;
   }

   private static InterruptedException keyCodec(InterruptedException var0) {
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
