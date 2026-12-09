package org.rusherhack.client.api.events.internal;

import net.minecraft.class_151;
import org.rusherhack.client.api.bind.key.GLFWKey;
import org.rusherhack.client.api.bind.key.KeyboardKey;
import org.rusherhack.client.api.bind.key.MouseKey;
import org.rusherhack.client.api.events.client.input.EventKeyboard;
import org.rusherhack.client.api.events.client.input.EventMouse$Key;
import org.rusherhack.core.bind.key.IKey;
import org.rusherhack.core.event.type.Event;

public final class EventKeybindPress extends Event {
   private final EventKeybindPress$Type ShortListHudElementImpl5;
   private final int Σ;

   public EventKeybindPress(EventMouse$Key var1) {
      EventMouse$Key var2 = var1;
      EventKeybindPress var3 = this;
      this(EventKeybindPress$Type.MOUSE, var2.getButton());
   }

   public boolean doesMatch(IKey var1) {
      String[] var4 = EventRusherHack.Ѥ();
      IKey var5 = var1;
      EventKeybindPress var6 = this;
      int var7 = var5 instanceof GLFWKey;
      if (var4 == null) {
         if (!var7) {
            var7 = 3 ^ 3;
            boolean var14 = true;
            return (var7 != 0);
         }

         var7 = var5 instanceof KeyboardKey;
      }

      if (var4 == null) {
         if (var7) {
            if (var4 != null || var6.ShortListHudElementImpl5 == EventKeybindPress$Type.KEYBOARD) {
               KeyboardKey var9 = (KeyboardKey)var5;
               int var12 = GLFWKey.getKeyCode();
               if (var4 != null) {
                  return (boolean)var9;
               }

               if (var9 == var12) {
                  int var15 = 4 ^ 5;
                  return true ^ true;
               }
            }

            boolean var13 = true;
            return false;
         }

         var7 = var5 instanceof MouseKey;
      }

      if (var4 == null) {
         if (var7) {
            if (var4 != null || var6.ShortListHudElementImpl5 == EventKeybindPress$Type.MOUSE) {
               GLFWKey var10001 = (GLFWKey)var5;
               int var10 = GLFWKey.getKeyCode();
               if (var4 != null) {
                  return (boolean)var10001;
               }

               if (var10001 == var10) {
                  int var10003 = 2 ^ 3;
                  return true ^ true;
               }
            }

            boolean var11 = true;
            return false;
         }

         var7 = 0;
         boolean var10002 = true;
      }

      return (var7 != 0);
   }

   public int getKeyCode() {
      return this.Σ;
   }

   public EventKeybindPress$Type getType() {
      return this.ShortListHudElementImpl5;
   }

   public EventKeybindPress(EventKeybindPress$Type var1, int var2) {
      int var6 = var2;
      EventKeybindPress var7 = this;
      EventRusherHack.Ѥ();
      super();
      var7.ShortListHudElementImpl5 = var1;
      var7.Σ = var6;
   }

   public EventKeybindPress(EventKeyboard var1) {
      EventKeyboard var2 = var1;
      EventKeybindPress var3 = this;
      this(EventKeybindPress$Type.KEYBOARD, var2.getKey());
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }
}
