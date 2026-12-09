package org.rusherhack.core.event.subscribe;

import net.minecraft.class_151;
import org.rusherhack.core.event.listener.EventListener;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.Event;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.Setting;

public abstract class SubscriberBase {
   private final int RusherhackImpl8;
   private final boolean Rusherhack$105;
   private Stage Render$21;
   private final EventListener Module_6562B6;
   private final Object URLConnection;
   private final boolean shutdownCommand;
   private static Setting[] Z;

   public SubscriberBase(Object var1, Subscribe var2) {
      Setting[] var5 = ҭ();
      Subscribe var11 = var2;
      SubscriberBase var12 = this;
      super();
      var12.URLConnection = var1;
      if (var1 instanceof EventListener) {
         var12.Module_6562B6 = (EventListener)var1;
         var12.shutdownCommand = ((3 & 5) != 0);
      } else {
         int var10002 = 3 & 4;
         var12.Module_6562B6 = null;
         boolean var10004 = true;
         var12.shutdownCommand = (var10002 != 0);
      }

      var11.RusherhackImpl8 = Subscribe.priority();
      var11.Rusherhack$105 = Subscribe.ignoreCancelled();
      Stage var10 = Subscribe.stage();
      var12.Render$21 = var10;
   }

   public boolean shouldInvoke(Event var1) {
      Setting[] var4 = ҭ();
      SubscriberBase var5 = this;
      if (var5.Rusherhack$105) {
         Event var6 = var1;
         if (var4 == null && var1 instanceof EventCancellable) {
            EventCancellable var12 = (EventCancellable)var6;
            if (var4 == null && EventCancellable.isCancelled()) {
               int var18 = 3 >> 2;
               boolean var21 = true;
               return (var18 != 0);
            }
         }
      }

      SubscriberBase var14;
      label82: {
         Stage var13 = Event.getStage();
         Stage var10001 = var5.Render$21;
         Stage var10002 = Stage.DEFAULT;
         if (var4 == null) {
            if (var5.Render$21 == Stage.DEFAULT) {
               Stage var11 = Event.getPreferredStage();
               ((SubscriberBase)var1).Render$21 = var11;
            }

            var14 = var5;
            if (var4 != null) {
               break label82;
            }

            var10001 = var5.Render$21;
            var10002 = Stage.ALL;
         }

         label58:
         if (var10001 != var10002) {
            Stage var15 = var13;
            var10002 = Stage.ALL;
            if (var4 == null) {
               if (var13 == Stage.ALL) {
                  break label58;
               }

               var15 = var13;
               var10002 = var5.Render$21;
            }

            if (var15 != var10002) {
               int var16 = 3 >> 2;
               boolean var10003 = true;
               return (var16 != 0);
            }
         }

         var14 = var5;
      }

      boolean var17 = var14.shutdownCommand;
      if (var4 == null) {
         if (var14.shutdownCommand) {
            return EventListener.isListening();
         }

         var17 = true;
         boolean var20 = true;
      }

      return var17;
   }

   public int getPriority() {
      return this.RusherhackImpl8;
   }

   public Object getClassObject() {
      return this.URLConnection;
   }

   public static String $(String var0) {
      String var5 = var0;
      int var10000 = 5 << 3 ^ 5 >> 2;
      int var10001 = 4 << 4 ^ 2 ^ 5;
      int var10002 = 4 << 4 ^ 4 << (2 ^ 3);
      String var9;
      String var10003 = var9 = var5;
      int var10004 = String.length();
      int var10005 = (int)(new char[var10004]);
      boolean var10007 = true;
      Object var7;
      Object var12 = var7 = var10004 - (3 >> 1);
      char[] var3 = (char[])var10005;
      String var6 = var10003;
      var10001 = (int)var12;
      int var4 = var10002;

      while (var10001 >= 0) {
         var10001 = (int)var3;
         var10002 = (int)var7;
         var10004 = String.charAt((int)var7);
         var7--;
         ((Object[])var10002)[var9] = (char)(var10004 ^ var4);
         if (var7 < 0) {
            break;
         }

         var10004 = (int)(var7--);
         ((Object[])var10004)[var9] = (char)(String.charAt(var10004) ^ var6);
      }

      return new String(var3);
   }

   public abstract void invoke(Event var1);

   public boolean shouldIgnoreCancelledEvents() {
      return this.Rusherhack$105;
   }

   public static void Rusherhack$26(Setting[] var0) {
      Z = var0;
   }

   public static Setting[] ҭ() {
      return Z;
   }

   static {
      if (ҭ() != null) {
         Rusherhack$26(new Setting[2]);
      }
   }

   private static class_151 b(class_151 var0) {
      return var0;
   }
}
