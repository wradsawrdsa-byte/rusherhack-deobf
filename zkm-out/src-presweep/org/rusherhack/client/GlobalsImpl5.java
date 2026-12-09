package org.rusherhack.client;

import io.netty.buffer.Unpooled;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.concurrent.Future;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Predicate;
import net.minecraft.class_151;
import net.minecraft.class_1923;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2361;
import net.minecraft.class_2382;
import net.minecraft.class_2540;
import net.minecraft.class_2596;
import net.minecraft.class_2626;
import net.minecraft.class_2637;
import net.minecraft.class_2680;
import net.minecraft.class_2816;
import net.minecraft.class_2818;
import net.minecraft.class_2826;
import net.minecraft.class_2837;
import net.minecraft.class_4076;
import net.minecraft.class_631;
import net.minecraft.class_638;
import net.minecraft.class_6490;
import net.minecraft.class_6502;
import net.minecraft.class_6564;
import net.minecraft.class_746;
import net.minecraft.class_2841.class_6561;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.packet.IMixinClientboundSectionBlocksUpdatePacket;
import org.rusherhack.client.api.accessors.world.IMixinPalettedContainer;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.render.EventRender2D;
import org.rusherhack.client.api.events.world.EventChunk;
import org.rusherhack.client.api.events.world.EventChunk$Load;
import org.rusherhack.client.api.events.world.EventChunk$Unload;
import org.rusherhack.client.api.system.IChunkProcessor;
import org.rusherhack.client.api.system.IChunkProcessor$Processee;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.core.event.EventBus;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;

public final class GlobalsImpl5 implements Globals, IChunkProcessor {
   private final ConcurrentNavigableMap<class_1923, Boolean> ç;
   private final LinkedHashSet<IChunkProcessor$Processee> ѐ = new LinkedHashSet<>();
   private final Future<?>[] Module_646CB5;
   private static final Map d = new HashMap(13);

   private static boolean[] Қ(Predicate<class_2680> var0) {
      AutoCloseableImpl.Rusherhack$42();
      class_2361 var10001 = class_2248.field_10651;
      boolean[] var10002 = new boolean[class_2361.method_10204()];
      boolean var10004 = true;
      boolean[] var4 = var10002;
      class_2361 var3 = var10001;
      Iterator var5 = class_2361.iterator();

      while (Iterator.hasNext()) {
         class_2680 var7 = (class_2680)Iterator.next();
         if (var3 != null) {
            if (!Predicate.test(var7)) {
               continue;
            }

            ((Object[])class_2248.field_10651)[class_2361.method_10206(var7)] = 2 ^ 3;
         }

         if (var3 == null) {
            break;
         }
      }

      return var4;
   }

   public static void Ż(class_2826 var0, Predicate<class_2680> var1, BiConsumer<class_2382, class_2680> var2) {
      int[] var5 = AutoCloseableImpl.Rusherhack$42();
      class_2826 var7 = var0;
      if (var5 == null || var7 != null) {
         IMixinPalettedContainer var10001 = (IMixinPalettedContainer)class_2826.method_12265();
         class_6561 var13 = IMixinPalettedContainer.getData();
         class_6490 var24;
         class_6490 var10003 = var24 = class_6561.comp_118();
         if (var5 != null) {
            if (var10003 == null) {
               return;
            }

            var10003 = var24;
         }

         if (!(var10003 instanceof class_6502)) {
            class_2837 var27;
            if (!((var27 = class_6561.comp_119()) instanceof class_6564)) {
               class_2837 var23 = var27;
               boolean[] var26;
               if ((var26 = ģ(var1, var23)).length != 0) {
                  long[] var25 = class_6490.method_15212();
                  int var8 = class_6490.method_15215();
                  int var9 = class_6490.method_34896();
                  long var10 = (1L << var9) - 1L;
                  int var10007 = 2 & 5;
                  int var10009 = 1;
                  int var12 = var10007;
                  var10007 = 3 >> 2;
                  var10009 = true;
                  int var6 = var10007;
                  var10007 = var12;

                  label77:
                  while (true) {
                     int var10008 = var25.length;

                     label75:
                     while (var10007 < var10008 && var6 < var8) {
                        long var14 = var25[var12];
                        var10007 = 2 & 5;
                        var10009 = true;
                        int var16 = var10007;

                        while (true) {
                           int var10010 = 1;
                           if (var10007 > 64 - var9) {
                              break;
                           }

                           var10007 = var6;
                           if (var5 == null) {
                              continue label77;
                           }

                           var10008 = var8;
                           if (var5 == null) {
                              continue label75;
                           }

                           if (var6 >= var8) {
                              break;
                           }

                           int var17 = (int)(var14 >> var16 & var10);
                           var10007 = var26[var17];
                           if (var5 != null) {
                              if (var10007 != 0) {
                                 boolean var10012 = true;
                                 var10009 = var6 & 0xFF;
                                 var10012 = true;
                                 var10009 &= 15;
                                 boolean var10013 = true;
                                 var10010 = var6 >> 8;
                                 boolean var10014 = true;
                                 int var10011 = var6 & 0xFF;
                                 var10014 = true;
                                 class_2382 var18 = new class_2382(var10009, var10010, var10011 >> 4);
                                 BiConsumer.accept(var27, (class_2680)class_2837.method_12288(var17));
                              }

                              var6++;
                              var16 += var9;
                              var10007 = var16;
                           }
                        }

                        var10007 = ++var12;
                        continue label77;
                     }

                     return;
                  }
               }
            }
         }
      }
   }

   @Override
   public void scanChunk(class_1923 var1, Predicate<class_2680> var2, Consumer<HashMap<class_2338, class_2680>> var3) {
      int[] var6 = AutoCloseableImpl.Rusherhack$42();
      class_2818 var7 = class_638.method_8497(var1.field_9181, var1.field_9180);
      int var10002 = class_2818.method_12223();
      if (var6 != null) {
         if (var10002 != 0) {
            return;
         }

         var10002 = WorldUtils.getMinY();
      }

      int var8 = var10002;
      HashMap var9 = new HashMap();
      var10002 = 3 ^ 3;
      boolean var10004 = true;
      int var22 = var10002;

      while (true) {
         if (!(var7 < class_2818.method_12006().length)) {
            Consumer.accept(var9);
            break;
         }

         if (var6 == null) {
            break;
         }

         class_2826 var11;
         label48:
         if (var6 == null || (var11 = class_2818.method_12006()[var22]) != null) {
            int var10005 = class_2826.method_38292();
            if (var6 != null) {
               if (var10005 != 0 && var6 != null) {
                  break label48;
               }

               boolean var10009 = true;
               var10005 = var8 + var22 * 16;
            }

            int var12 = var10005;
            HashMap var21 = var9;
            int var20 = var12;
            class_1923 var19 = var1;
            BiConsumer var17 = (var3x, var4) -> lambda$scanChunk$1(var19, var20, var21, (class_2382)var3x, (class_2680)var4);
            Predicate var18 = var2;
            Ż(var11, var18, var17);
         }

         var22++;
      }
   }

   private static class_2680[] ϰ(class_2837<class_2680> var0) {
      int[] var3 = AutoCloseableImpl.Rusherhack$42();
      class_2837 var6 = var0;
      if (var6 instanceof class_2816) {
         return null;
      }

      class_2540 var4 = new class_2540(Unpooled.buffer());
      class_2361 var12 = class_2248.field_10651;
      class_2837.method_12287(var4, var12);
      int var7;
      class_2680[] var10002 = new class_2680[var7 = class_2540.method_10816()];
      boolean var10004 = true;
      class_2680[] var13 = var10002;
      var10002 = 5 >> 3;
      var10004 = true;
      class_2680[] var5 = var10002;

      while (true) {
         if (!(var10002 < var7)) {
            var10002 = var13;
            break;
         }

         var10002 = var13;
         if (var3 == null) {
            break;
         }

         class_2361 var16 = class_2248.field_10651;
         class_2680 var10006 = (class_2680)class_2361.method_10200(class_2540.method_10816());
         var5++;
         ((Object[])var16)[var4] = var10006;
      }

      return var10002;
   }

   @Override
   public void reloadChunks() {
      WorldUtils.getChunks();
      Iterator var5 = List.iterator();

      while (Iterator.hasNext()) {
         class_2818 var4 = (class_2818)Iterator.next();
         class_1923 var10006 = class_2818.method_12004();
         int var10009 = 3 >> 1;
         ConcurrentNavigableMap.putIfAbsent(var10006, Boolean.valueOf((3 >> 1 != 0)));
      }
   }

   public void ե(class_1923 var1, boolean var2) {
      GlobalsImpl5 var6 = this;
      AutoCloseableImpl.Rusherhack$42();
      LinkedHashSet var10001 = var6.ѐ;
      Iterator var13 = LinkedHashSet.iterator();
      LinkedHashSet var5 = var10001;

      while (Iterator.hasNext()) {
         IChunkProcessor$Processee var7 = (IChunkProcessor$Processee)Iterator.next();
         if (var5 == null || IChunkProcessor$Processee.isActive()) {
            boolean var12 = var2;
            IChunkProcessor$Processee.process(var1, var12);
            if (var5 == null) {
               break;
            }
         }
      }
   }

   public static double Module_646CB5(class_1923 var0) {
      int[] var3 = AutoCloseableImpl.Rusherhack$42();
      if (Globals.mc.field_1724 == null) {
         return 0.0;
      }

      double var10002 = class_1923.method_8326();
      return class_746.method_5649(class_746.method_23318(), (double)var0, class_1923.method_8328());
   }

   @Subscribe
   private void RusherhackImpl4(EventChunk$Unload var1) {
      ConcurrentNavigableMap.remove(EventChunk.getChunkPos());
   }

   @Subscribe(stage = Stage.POST)
   private void Ĳ(EventRender2D var1) {
      int[] var4 = AutoCloseableImpl.Rusherhack$42();
      GlobalsImpl5 var11 = this;
      if (var4 != null) {
         if (Globals.mc.field_1687 != null && Globals.mc.field_1724 != null) {
            ConcurrentNavigableMap var10000 = 0;
            boolean var10002 = true;
            int var10 = 0;

            while (var10000 < var11.Module_646CB5.length) {
               GlobalsImpl5 var10001;
               label84: {
                  var10000 = var11.ç;
                  var10001 = ConcurrentNavigableMap.isEmpty();
                  if (var4 != null) {
                     if (var10001 != false) {
                        return;
                     }

                     var10001 = var11;
                     if (var4 == null) {
                        break label84;
                     }

                     Q();
                  }

                  if (var10001 == false) {
                     return;
                  }

                  var10001 = var11;
               }

               label66: {
                  if (var4 != null && var10001.Module_646CB5[var10] != null) {
                     Future var12 = var11.Module_646CB5[var10];
                     if (var4 != null) {
                        if (var12 == null) {
                           break label66;
                        }

                        Future var13 = var11.Module_646CB5[var10];
                     }

                     var10002 = Future.isDone();
                     if (var4 == null) {
                        continue;
                     }

                     if (!var10002) {
                        break label66;
                     }
                  }

                  Entry var5 = ConcurrentNavigableMap.pollFirstEntry();
                  class_1923 var6 = (class_1923)Entry.getKey();
                  Entry var9 = var5;
                  class_1923 var8 = var6;
                  GlobalsImpl5 var7 = var11;
                  var11.Module_646CB5[var10] = RusherhackImpl43.ListHudElementImpl4(() -> var7.lambda$onTick$0(var8, var9));
               }

               var10++;
            }

            return;
         }

         ConcurrentNavigableMap.clear();
      }
   }

   @Override
   public void registerProcessee(IChunkProcessor$Processee var1) {
      IChunkProcessor$Processee var2 = var1;
      LinkedHashSet.add(var2);
   }

   public GlobalsImpl5() {
      this.ç = new ConcurrentSkipListMap<>(Comparator.comparing(GlobalsImpl5::Module_646CB5));
      boolean var10003 = true;
      Future[] var10001 = new Future[4];
      var10003 = true;
      this.Module_646CB5 = var10001;
      EventBus.subscribe(this);
   }

   private static boolean[] ģ(Predicate<class_2680> var0, class_2837<class_2680> var1) {
      int[] var4 = AutoCloseableImpl.Rusherhack$42();
      Predicate var5 = var0;
      class_2680[] var10;
      class_2680[] var10000 = var10 = ϰ(var1);
      if (var4 != null) {
         if (var10000 == null) {
            return Қ(var5);
         }

         var10000 = var10;
      }

      int var7;
      boolean[] var11 = new boolean[var7 = var10000.length];
      boolean var10002 = true;
      boolean[] var6 = var11;
      boolean[] var12 = (boolean[])(2 & 5);
      var10002 = true;
      boolean[] var9 = var12;

      while (true) {
         if (!(var12 < var7)) {
            var12 = var6;
            break;
         }

         class_2680 var8 = var10[var9];
         var12 = var6;
         if (var4 == null) {
            break;
         }

         boolean[] var10001 = var9;
         boolean var10003 = Predicate.test(var8);
         var9++;
         var10001[var5] = var10003;
      }

      return var12;
   }

   @Subscribe(stage = Stage.POST)
   private void ModuleCommand$6(EventPacket$Receive var1) {
      Object var10001;
      label28: {
         int[] var4 = AutoCloseableImpl.Rusherhack$42();
         class_2596 var6;
         var10001 = (var6 = EventPacket.getPacket()) instanceof class_2626;
         if (var4 != null) {
            if (var10001 != 0) {
               class_2338 var8 = class_2626.method_11309();
               class_1923 var10003 = new class_1923(var8);
               int var10006 = 5 >> 2;
               ConcurrentNavigableMap.put(var10003, Boolean.valueOf((5 >> 2 != 0)));
               return;
            }

            var10001 = var1;
            class_2596 var10002 = var6 = EventPacket.getPacket();
            if (var4 == null) {
               break label28;
            }

            boolean var9 = var10002 instanceof class_2637;
         }

         if (var10001 == 0) {
            return;
         }

         var10001 = var6;
      }

      var var7 = (class_2637 & IMixinClientboundSectionBlocksUpdatePacket)var10001;
      IMixinClientboundSectionBlocksUpdatePacket.getSectionPos();
      class_1923 var10004 = class_4076.method_18692();
      int var10007 = 5 >> 2;
      ConcurrentNavigableMap.put(var10004, Boolean.valueOf((5 >> 2 != 0)));
   }

   public boolean Q() {
      GlobalsImpl5 var4 = this;
      AutoCloseableImpl.Rusherhack$42();
      LinkedHashSet var10001 = var4.ѐ;
      Iterator var5 = LinkedHashSet.iterator();
      LinkedHashSet var3 = var10001;

      while (Iterator.hasNext()) {
         IChunkProcessor$Processee var10003 = (IChunkProcessor$Processee)Iterator.next();
         int var10004 = IChunkProcessor$Processee.isActive();

         while (var10004 != 0) {
            var10004 = 4 ^ 5;
            int var10006 = 4 ^ 5;
            if (var3 != null) {
               return (var10004 != 0);
            }
         }
      }

      boolean var6 = true;
      return false;
   }

   @Subscribe
   private void ѡ(EventChunk$Load var1) {
      AutoCloseableImpl.Rusherhack$42();
      class_1923 var10003 = EventChunk.getChunkPos();
      int var10004 = 2 & 5;
      boolean var10006 = true;
      ConcurrentNavigableMap.put(var10003, Boolean.valueOf((var10004 != 0)));
      var10006 = true;
      Object var7 = -1;
      EventChunk$Load var4 = var1;
      Object var10002 = var7;

      while (true) {
         boolean var10005 = true;
         if (var10002 > 1) {
            return;
         }

         var10002 = -1;
         boolean var12 = true;
         int var6 = -1;

         while (true) {
            var10005 = true;
            if (var10002 > 1) {
               var10002 = ++var7;
               break;
            }

            var10002 = var1;
            int var10 = EventChunk.getChunkPos().field_9181 + var7;
            int var8 = EventChunk.getChunkPos().field_9180 + var6;
            class_1923 var9 = new class_1923(var10, var8);
            var10005 = ConcurrentNavigableMap.containsKey(var9);
            if (var4 == null) {
               break;
            }

            if (!var10005 || var4 == null) {
               class_638.method_2935();
               class_2818 var11;
               if (var4 == null || (var11 = class_631.method_21730(var10, var8)) != null) {
                  boolean var10008 = class_2818.method_12223();
                  if (var4 == null) {
                     continue;
                  }

                  if (!var10008) {
                     int var10012 = 4 ^ 5;
                     ConcurrentNavigableMap.put(var9, true ^ true);
                  }
               }
            }

            var6++;
         }
      }
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }
}
