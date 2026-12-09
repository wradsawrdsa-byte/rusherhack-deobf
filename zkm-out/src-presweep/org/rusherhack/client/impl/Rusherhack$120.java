package org.rusherhack.client.impl;

import org.rusherhack.core.notification.NotificationType;

// $VF: synthetic class
public final class Rusherhack$120 {
   static {
      int[] var10000 = new int[NotificationType.values().length];
      int var10002 = 1;
      î = var10000;

      try {
         ((Object[])NotificationType.INFO)[NotificationType.ordinal()] = 5 >> 2;
      } catch (NoSuchFieldError var7) {
      }

      try {
         NotificationType var10001 = NotificationType.HINT;
         var10002 = NotificationType.ordinal();
         boolean var10005 = true;
         ((Object[])var10001)[var10002] = 2;
      } catch (NoSuchFieldError var6) {
      }

      try {
         NotificationType var8 = NotificationType.WARNING;
         var10002 = NotificationType.ordinal();
         boolean var15 = true;
         ((Object[])var8)[var10002] = 3;
      } catch (NoSuchFieldError var5) {
      }

      try {
         NotificationType var9 = NotificationType.ERROR;
         var10002 = NotificationType.ordinal();
         boolean var16 = true;
         ((Object[])var9)[var10002] = 4;
      } catch (NoSuchFieldError var4) {
      }

      try {
         NotificationType var10 = NotificationType.DEBUG;
         var10002 = NotificationType.ordinal();
         boolean var17 = true;
         ((Object[])var10)[var10002] = 5;
      } catch (NoSuchFieldError var3) {
      }
   }
}
