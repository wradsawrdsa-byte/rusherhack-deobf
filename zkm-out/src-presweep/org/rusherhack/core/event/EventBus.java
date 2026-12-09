package org.rusherhack.core.event;

import java.io.PrintStream;
import java.io.Serializable;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.stream.Stream;
import org.rusherhack.core.event.listener.EventListener;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.MethodSubscriber;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.subscribe.SubscriberBase;
import org.rusherhack.core.event.type.Event;
import org.rusherhack.core.setting.Setting;

public final class EventBus implements IEventBus {
   private final IdentityHashMap<Class<? extends Event>, SubscriberBase[]> C_015E = new IdentityHashMap<>();
   private static boolean ю;
   private static final Map d = new HashMap(13);

   @Override
   public void post(Event var1, Runnable var2) {
      boolean var5 = Rusherhack$118();
      SubscriberBase[] var10;
      SubscriberBase[] var10001 = var10 = (SubscriberBase[])IdentityHashMap.get(var1.getClass());
      if (!var5) {
         if (var10001 == null) {
            return;
         }

         var10001 = var10 = var10;
      }

      int var7 = var10001.length;
      SubscriberBase var11 = 5 >> 3;
      boolean var10003 = true;
      SubscriberBase var8 = var11;

      while (var11 < var7) {
         SubscriberBase var9;
         var11 = var9 = var10[var8];
         boolean var10002 = SubscriberBase.shouldInvoke(var1);
         if (!var5) {
            if (var10002) {
               SubscriberBase.invoke(var1);
               Runnable.run();
            }

            var8++;
         }
      }
   }

   @Override
   public void post(Event var1) {
      boolean var4 = Rusherhack$118();
      SubscriberBase[] var9;
      SubscriberBase[] var10001 = var9 = (SubscriberBase[])IdentityHashMap.get(var1.getClass());
      if (!var4) {
         if (var10001 == null) {
            return;
         }

         var10001 = var9 = var9;
      }

      int var7 = var10001.length;
      SubscriberBase var10 = 3 ^ 3;
      boolean var10003 = true;
      SubscriberBase var6 = var10;

      while (var10 < var7) {
         SubscriberBase var8;
         var10 = var8 = var9[var6];
         boolean var10002 = SubscriberBase.shouldInvoke(var1);
         if (!var4) {
            if (var10002) {
               SubscriberBase.invoke(var1);
            }

            var6++;
         }
      }
   }

   @Override
   public void post(Event var1, Runnable var2, Stage var3) {
      Rusherhack$118();
      Stage var12 = var3;
      Event.setStage(var12);
      Runnable var11 = var2;
      post(var1, var11);
   }

   @Override
   public void post(Event var1, Stage var2) {
      Stage var3 = var2;
      Event.setStage(var3);
      post(var1);
   }

   @Override
   public void unsubscribe(Object var1) {
      IdentityHashMap.keySet();
      Iterator var4 = Set.iterator();

      while (Iterator.hasNext()) {
         Class var8 = (Class)Iterator.next();
         Arrays.stream((SubscriberBase[])IdentityHashMap.get(var8));
         Object var7 = var1;
         Stream.filter(var1x -> lambda$unsubscribe$1(var7, (SubscriberBase)var1x));
         SubscriberBase[] var6 = Stream.toArray(var0 -> {
            SubscriberBase[] var10000 = new SubscriberBase[var0];
            boolean var10002 = true;
            return var10000;
         });
         IdentityHashMap.put(var8, var6);
      }
   }

   public void clear() {
      IdentityHashMap.clear();
   }

   @Override
   public void subscribe(Object var1) {
      boolean var4 = Rusherhack$118();
      EventBus var5 = this;
      int var11;
      Class var10 = (var11 = var1 instanceof Class) != 0 ? (Class)var1 : var1.getClass();
      Class var10000 = var10;

      while (var10000 != null) {
         var10000 = var10;
         Method[] var7;
         Object var8 = (var7 = Class.getDeclaredMethods()).length;
         Object var10001 = 3 >> 2;
         int var10003 = 1;
         Object var9 = var10001;

         Method var10002;
         while (true) {
            label144: {
               var10002 = (Method)var8;
               if (var10001 >= var8) {
                  break;
               }

               Method var6;
               var10001 = var6 = var7[var9];
               var10002 = Method.isAnnotationPresent(Subscribe.class);
               if (var4) {
                  break;
               }

               if (!var4) {
                  if (var10002 == 0) {
                     if (!var4) {
                        break label144;
                     }

                     Setting.Ǭ(!Setting.ResizeableWindowImpl3());
                  }

                  var10002 = var6;
                  Modifier.isStatic(Method.getModifiers());
               }

               Method var22 = var10002;
               label125:
               if (var11 == var22 || var4) {
                  Class[] var23;
                  Class[] var27 = var23 = Method.getParameterTypes();
                  if (!var4) {
                     var10003 = var27.length;
                     int var10004 = 4 ^ 5;
                     int var10006 = 4 ^ 5;
                     if (var10003 < var10004 && !var4) {
                        break label125;
                     }

                     var27 = var23;
                  }

                  int var30 = 3 ^ 3;
                  boolean var32 = true;
                  Class var24 = var27[var30];
                  Class<Event> var29 = Event.class;
                  Class var31 = var24;
                  if (!var4) {
                     if (!Class.isAssignableFrom(var24) && !var4) {
                        break label125;
                     }

                     var31 = var24;
                     Class<Event> var10005 = Event.class;
                  }

                  Class var25 = Class.asSubclass(var31);

                  try {
                     label118: {
                        Subscribe var12 = Method.getAnnotation(Subscribe.class);
                        MethodSubscriber var26 = new MethodSubscriber(var1, var12, var6);
                        Serializable var33 = var25;
                        if (!var4) {
                           boolean var10007 = IdentityHashMap.containsKey(var25);
                           Object var34 = var5;
                           if (!var10007) {
                              var34 = var5.C_015E;
                              int var10010 = 5 >> 2;
                              SubscriberBase[] var10008 = new SubscriberBase[5 >> 2];
                              int var38 = 1;
                              var38 = 3 & 4;
                              boolean var10012 = true;
                              var10008[var38] = var26;
                              IdentityHashMap.put(var25, var10008);
                              if (!var4) {
                                 break label118;
                              }
                           }

                           var33 = ((EventBus)var34).C_015E;
                        }

                        SubscriberBase[] var13;
                        SubscriberBase[] var35 = var13 = (SubscriberBase[])IdentityHashMap.get(var33);
                        int var36 = var35.length;
                        int var40 = 3 >> 1;
                        int var19 = var36 + (3 >> 1);
                        SubscriberBase[] var14;
                        (var14 = Arrays.copyOf(var35, var19))[var13.length] = var26;
                        IdentityHashMap.put(var25, var14);
                     }

                     SubscriberBase[] var37 = (SubscriberBase[])IdentityHashMap.get(var25);
                     Comparator var20 = (var0, var1x) -> {
                        var1x = var0;
                        SubscriberBase.getPriority();
                        return Integer.compare((int)var1x, SubscriberBase.getPriority());
                     };
                     Arrays.sort(var37, var20);
                  } catch (Throwable var21) {
                     if (var11 != 0) {
                        var10000 = var10;
                        Class.getName();
                     } else {
                        var10000 = var1.getClass();
                        Class.getName();
                     }

                     var10001 = System.out;
                     PrintStream.println("Failed to register subscriber " + var25 + " for event " + Class.getName());
                     Throwable.printStackTrace();
                  }
               }
            }

            var9++;
         }

         label137: {
            if (!var4) {
               if (var10002 != 0) {
                  break label137;
               }

               var10002 = var1 instanceof EventListener;
            }

            if (var10002 != 0) {
               var10 = Class.getSuperclass();
               continue;
            }
         }

         var10 = null;
      }
   }

   public static void А(boolean var0) {
      ю = var0;
   }

   public static boolean Rusherhack$118() {
      return ю;
   }

   public static boolean Rusherhack$98() {
      boolean var0 = Rusherhack$118();
      return !var0;
   }

   static {
      А(false);
   }

   private static Throwable a(Throwable var0) {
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
