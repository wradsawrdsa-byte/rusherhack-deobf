package org.rusherhack.client.impl;

import io.netty.channel.Channel;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.EventLoop;
import java.util.ArrayList;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.RejectedExecutionException;
import net.minecraft.class_2535;
import net.minecraft.class_2547;
import net.minecraft.class_2561;
import net.minecraft.class_2596;
import net.minecraft.class_2827;
import net.minecraft.class_2987;
import net.minecraft.class_310;
import net.minecraft.class_634;
import net.minecraft.class_746;
import net.minecraft.class_9145;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.client.IMixinConnection;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.events.render.EventRender2D;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.core.command.exceptions.CommandException;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;

public final class Module_425F2B extends ToggleableModule {
   public final List<class_9145<?>> C_0401;
   private final EnumSetting<C_01DC> Module_474312;
   private final EnumSetting<C_0201> C_00ED = new EnumSetting<>(ItemUtils.$("{\u001dR\u0017"), C_0201.SPOOF);
   private final NumberSetting<Integer> C_0203;
   public static Module_425F2B ShortListHudElementImpl2;
   private boolean Ƹ;
   private final Map<class_2596<?>, Long> ҩ;
   private final Map<class_2596<?>, Long> Module_425F2B;
   private static final Map e = new HashMap(13);

   @Subscribe(priority = -1010, ignoreCancelled = true)
   private void Σ(EventPacket$Send var1) {
      int var4;
      label95: {
         var4 = RusherhackImpl33.RusherhackImpl10();
         var5 = this;
         C_01DC var10001 = (C_01DC)Setting.getValue();
         EnumSetting var10002 = C_01DC.equals(C_01DC.OUT);
         if (var4 == 0) {
            if (var10002 != false) {
               break label95;
            }

            var10002 = var5.C_00ED;
            C_0201 var10003 = (C_0201)Setting.getValue();
            C_0201.equals(C_0201.DELAY);
         }

         if (var10002 != false) {
            return;
         }
      }

      class_310 var6 = Globals.mc;
      if (var4 == 0) {
         if (Globals.mc.field_1687 == null) {
            return;
         }

         var6 = Globals.mc;
      }

      if (var4 != 0 || var6.field_1724 != null) {
         Object var7 = class_746.method_5805();
         if (var4 == 0) {
            if (var7 == 0) {
               return;
            }

            var7 = Globals.mc;
            class_310.method_1542();
         }

         if (var4 == 0) {
            if (var7 != 0) {
               return;
            }

            var7 = var5.C_0401;
            EventPacket.getPacket();
            List.contains(class_2596.method_65080());
         }

         if (var4 == 0) {
            if (var7 == 0) {
               return;
            }

            var7 = var5.C_00ED;
            C_0201 var10004 = (C_0201)Setting.getValue();
            if (var4 != 0) {
               return;
            }

            C_0201.equals(C_0201.DELAY);
         }

         if (var7 != 0 || var4 == 0 && EventPacket.getPacket() instanceof class_2827) {
            Map.put(EventPacket.getPacket(), System.currentTimeMillis());
            int var10009 = 3 >> 1;
            EventCancellable.setCancelled((3 >> 1 != 0));
         }
      }
   }

   @Subscribe(stage = Stage.POST)
   private void Ѥ(EventRender2D var1) {
      int var4 = RusherhackImpl33.Ӆ();
      Module_425F2B var6 = this;
      if (var4 != 0) {
         if (Globals.mc.field_1687 != null && !class_310.method_1542()) {
            ArrayList var9 = new ArrayList();

            try {
               Map.entrySet();
               Iterator var5 = Set.iterator();

               while (Iterator.hasNext()) {
                  Entry var8 = (Entry)Iterator.next();
                  if (var4 == 0) {
                     return;
                  }

                  System.currentTimeMillis();
                  long var10007 = (Long)Entry.getValue() - Long.longValue();
                  if (var4 != 0 && (Integer)Setting.getValue() >= Integer.intValue()) {
                     ScaledElementBaseImpl((class_2596<?> & class_2596)Entry.getKey());
                     List.add((class_2596)Entry.getKey());
                  }
               }
            } catch (ConcurrentModificationException var7) {
            }

            List.forEach(var6.Module_425F2B::remove);
            return;
         }

         Map.clear();
         Map.clear();
      }
   }

   @Subscribe(stage = Stage.PRE)
   private void Module_B6AF48(EventUpdate var1) {
   }

   @Override
   public String getMetadata() {
      CommandException.$("\u001faWa");
      int var10003 = 5 >> 2;
      Object[] var10001 = new Object[5 >> 2];
      int var8 = 1;
      var8 = 3 ^ 3;
      boolean var10005 = true;
      ((Object[])var8)[this.C_0203] = (int)Setting.getValue();
      Object[] var7 = var10001;
      return String.format((String)var10001, var7);
   }

   public static void ƫ(class_2596<?> var0) {
      class_2535 var12 = class_634.method_48296();
      IMixinConnection.getChannel();
      if (Channel.isOpen()) {
         try {
            class_2547 var8 = class_2535.method_10744();
            IMixinConnection.invokeGenericsFtw((class_2596)var12, var8);
            return;
         } catch (class_2987 var9) {
            return;
         } catch (RejectedExecutionException var10) {
            class_2535.method_10747(
               class_2561.method_43471(
                  ItemUtils.$(
                     "[\u0007Z\u0006_\u0002Z\u0013O\u0017D\\R\u001bE\u0011Y\u001cX\u0017U\u0006\u0018\u0001S\u0000@\u0017D-E\u001aC\u0006R\u001dA\u001c"
                  )
               )
            );
            return;
         } catch (ClassCastException var11) {
            class_2535.method_10747(class_2561.method_43471(CommandException.$("\u007fO~N{J~[k_`\u0014vSaY}T|_qN<S|LsV{^MJsYy_f")));
         }
      }
   }

   public boolean ą(class_2596<?> param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: Invalid argument: OBJECT
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ConstExprent.getZeroConstant(ConstExprent.java:614)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:391)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:256)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:147)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:47)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:327)
      //
      // Bytecode:
      // 000: invokestatic org/rusherhack/client/impl/RusherhackImpl33.RusherhackImpl10 ()I
      // 003: istore 4
      // 005: aload 0
      // 006: astore 5
      // 008: aload 5
      // 00a: checkcast org/rusherhack/client/impl/Module_425F2B
      // 00d: getfield org/rusherhack/client/impl/Module_425F2B.Module_474312 Lorg/rusherhack/core/setting/EnumSetting;
      // 010: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 013: checkcast org/rusherhack/client/impl/C_01DC
      // 016: getstatic org/rusherhack/client/impl/C_01DC.IN Lorg/rusherhack/client/impl/C_01DC;
      // 019: invokestatic org/rusherhack/client/impl/C_01DC.equals (Ljava/lang/Object;)Z
      // 01c: iload 4
      // 01e: ifne 06c
      // 021: ifeq 05e
      // 024: goto 02e
      // 027: checkcast java/util/ConcurrentModificationException
      // 02a: invokestatic org/rusherhack/client/impl/Module_425F2B.a (Ljava/util/ConcurrentModificationException;)Ljava/util/ConcurrentModificationException;
      // 02d: athrow
      // 02e: aload 5
      // 030: checkcast org/rusherhack/client/impl/Module_425F2B
      // 033: getfield org/rusherhack/client/impl/Module_425F2B.C_00ED Lorg/rusherhack/core/setting/EnumSetting;
      // 036: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 039: checkcast org/rusherhack/client/impl/C_0201
      // 03c: getstatic org/rusherhack/client/impl/C_0201.DELAY Lorg/rusherhack/client/impl/C_0201;
      // 03f: invokestatic org/rusherhack/client/impl/C_0201.equals (Ljava/lang/Object;)Z
      // 042: iload 4
      // 044: ifne 06c
      // 047: goto 051
      // 04a: checkcast java/util/ConcurrentModificationException
      // 04d: invokestatic org/rusherhack/client/impl/Module_425F2B.a (Ljava/util/ConcurrentModificationException;)Ljava/util/ConcurrentModificationException;
      // 050: athrow
      // 051: ifne 06d
      // 054: goto 05e
      // 057: checkcast java/util/ConcurrentModificationException
      // 05a: invokestatic org/rusherhack/client/impl/Module_425F2B.a (Ljava/util/ConcurrentModificationException;)Ljava/util/ConcurrentModificationException;
      // 05d: athrow
      // 05e: bipush 0
      // 05f: bipush 1
      // 060: dup
      // 061: pop2
      // 062: goto 06c
      // 065: checkcast java/util/ConcurrentModificationException
      // 068: invokestatic org/rusherhack/client/impl/Module_425F2B.a (Ljava/util/ConcurrentModificationException;)Ljava/util/ConcurrentModificationException;
      // 06b: athrow
      // 06c: ireturn
      // 06d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 070: iload 4
      // 072: ifne 095
      // 075: checkcast net/minecraft/class_310
      // 078: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 07b: ifnull 122
      // 07e: goto 088
      // 081: checkcast java/util/ConcurrentModificationException
      // 084: invokestatic org/rusherhack/client/impl/Module_425F2B.a (Ljava/util/ConcurrentModificationException;)Ljava/util/ConcurrentModificationException;
      // 087: athrow
      // 088: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 08b: goto 095
      // 08e: checkcast java/util/ConcurrentModificationException
      // 091: invokestatic org/rusherhack/client/impl/Module_425F2B.a (Ljava/util/ConcurrentModificationException;)Ljava/util/ConcurrentModificationException;
      // 094: athrow
      // 095: checkcast net/minecraft/class_310
      // 098: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 09b: iload 4
      // 09d: ifne 0c0
      // 0a0: ifnull 122
      // 0a3: goto 0ad
      // 0a6: checkcast java/util/ConcurrentModificationException
      // 0a9: invokestatic org/rusherhack/client/impl/Module_425F2B.a (Ljava/util/ConcurrentModificationException;)Ljava/util/ConcurrentModificationException;
      // 0ac: athrow
      // 0ad: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0b0: checkcast net/minecraft/class_310
      // 0b3: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0b6: goto 0c0
      // 0b9: checkcast java/util/ConcurrentModificationException
      // 0bc: invokestatic org/rusherhack/client/impl/Module_425F2B.a (Ljava/util/ConcurrentModificationException;)Ljava/util/ConcurrentModificationException;
      // 0bf: athrow
      // 0c0: invokestatic net/minecraft/class_746.method_5805 ()Z
      // 0c3: iload 4
      // 0c5: ifne 130
      // 0c8: ifeq 122
      // 0cb: goto 0d5
      // 0ce: checkcast java/util/ConcurrentModificationException
      // 0d1: invokestatic org/rusherhack/client/impl/Module_425F2B.a (Ljava/util/ConcurrentModificationException;)Ljava/util/ConcurrentModificationException;
      // 0d4: athrow
      // 0d5: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0d8: invokestatic net/minecraft/class_310.method_1542 ()Z
      // 0db: iload 4
      // 0dd: ifne 130
      // 0e0: goto 0ea
      // 0e3: checkcast java/util/ConcurrentModificationException
      // 0e6: invokestatic org/rusherhack/client/impl/Module_425F2B.a (Ljava/util/ConcurrentModificationException;)Ljava/util/ConcurrentModificationException;
      // 0e9: athrow
      // 0ea: ifne 122
      // 0ed: goto 0f7
      // 0f0: checkcast java/util/ConcurrentModificationException
      // 0f3: invokestatic org/rusherhack/client/impl/Module_425F2B.a (Ljava/util/ConcurrentModificationException;)Ljava/util/ConcurrentModificationException;
      // 0f6: athrow
      // 0f7: aload 5
      // 0f9: checkcast org/rusherhack/client/impl/Module_425F2B
      // 0fc: getfield org/rusherhack/client/impl/Module_425F2B.C_0401 Ljava/util/List;
      // 0ff: aload 1
      // 100: invokestatic net/minecraft/class_2596.method_65080 ()Lnet/minecraft/class_9145;
      // 103: invokestatic java/util/List.contains (Ljava/lang/Object;)Z
      // 106: iload 4
      // 108: ifne 130
      // 10b: goto 115
      // 10e: checkcast java/util/ConcurrentModificationException
      // 111: invokestatic org/rusherhack/client/impl/Module_425F2B.a (Ljava/util/ConcurrentModificationException;)Ljava/util/ConcurrentModificationException;
      // 114: athrow
      // 115: ifne 131
      // 118: goto 122
      // 11b: checkcast java/util/ConcurrentModificationException
      // 11e: invokestatic org/rusherhack/client/impl/Module_425F2B.a (Ljava/util/ConcurrentModificationException;)Ljava/util/ConcurrentModificationException;
      // 121: athrow
      // 122: bipush 0
      // 123: bipush 1
      // 124: dup
      // 125: pop2
      // 126: goto 130
      // 129: checkcast java/util/ConcurrentModificationException
      // 12c: invokestatic org/rusherhack/client/impl/Module_425F2B.a (Ljava/util/ConcurrentModificationException;)Ljava/util/ConcurrentModificationException;
      // 12f: athrow
      // 130: ireturn
      // 131: new java/util/ArrayList
      // 134: dup
      // 135: invokespecial java/util/ArrayList.<init> ()V
      // 138: astore 7
      // 13a: aload 5
      // 13c: checkcast org/rusherhack/client/impl/Module_425F2B
      // 13f: getfield org/rusherhack/client/impl/Module_425F2B.ҩ Ljava/util/Map;
      // 142: invokestatic java/util/Map.entrySet ()Ljava/util/Set;
      // 145: invokestatic java/util/Set.iterator ()Ljava/util/Iterator;
      // 148: astore 6
      // 14a: aload 6
      // 14c: invokestatic java/util/Iterator.hasNext ()Z
      // 14f: ifeq 1bc
      // 152: aload 6
      // 154: invokestatic java/util/Iterator.next ()Ljava/lang/Object;
      // 157: checkcast java/util/Map$Entry
      // 15a: astore 0
      // 15b: invokestatic java/lang/System.currentTimeMillis ()J
      // 15e: aload 0
      // 15f: invokestatic java/util/Map$Entry.getValue ()Ljava/lang/Object;
      // 162: checkcast java/lang/Long
      // 165: invokestatic java/lang/Long.longValue ()J
      // 168: lsub
      // 169: aload 5
      // 16b: checkcast org/rusherhack/client/impl/Module_425F2B
      // 16e: getfield org/rusherhack/client/impl/Module_425F2B.C_0203 Lorg/rusherhack/core/setting/NumberSetting;
      // 171: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 174: checkcast java/lang/Integer
      // 177: invokestatic java/lang/Integer.intValue ()I
      // 17a: i2l
      // 17b: lcmp
      // 17c: iload 4
      // 17e: ifne 1ef
      // 181: iload 4
      // 183: ifne 1b6
      // 186: goto 190
      // 189: checkcast java/util/ConcurrentModificationException
      // 18c: invokestatic org/rusherhack/client/impl/Module_425F2B.a (Ljava/util/ConcurrentModificationException;)Ljava/util/ConcurrentModificationException;
      // 18f: athrow
      // 190: iflt 14a
      // 193: goto 19d
      // 196: checkcast java/util/ConcurrentModificationException
      // 199: invokestatic org/rusherhack/client/impl/Module_425F2B.a (Ljava/util/ConcurrentModificationException;)Ljava/util/ConcurrentModificationException;
      // 19c: athrow
      // 19d: aload 0
      // 19e: invokestatic java/util/Map$Entry.getKey ()Ljava/lang/Object;
      // 1a1: checkcast net/minecraft/class_2596
      // 1a4: checkcast net/minecraft/class_2596
      // 1a7: invokestatic org/rusherhack/client/impl/Module_425F2B.ƫ (Lnet/minecraft/class_2596;)V
      // 1aa: aload 7
      // 1ac: aload 0
      // 1ad: invokestatic java/util/Map$Entry.getKey ()Ljava/lang/Object;
      // 1b0: checkcast net/minecraft/class_2596
      // 1b3: invokestatic java/util/List.add (Ljava/lang/Object;)Z
      // 1b6: pop
      // 1b7: iload 4
      // 1b9: ifeq 14a
      // 1bc: aload 7
      // 1be: aload 5
      // 1c0: checkcast org/rusherhack/client/impl/Module_425F2B
      // 1c3: getfield org/rusherhack/client/impl/Module_425F2B.ҩ Ljava/util/Map;
      // 1c6: dup
      // 1c7: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 1ca: pop
      // 1cb: invokedynamic accept (Ljava/util/Map;)Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, java/util/Map.remove (Ljava/lang/Object;)Ljava/lang/Object;, (Lnet/minecraft/class_2596;)V ]
      // 1d0: checkcast java/util/function/Consumer
      // 1d3: invokestatic java/util/List.forEach (Ljava/util/function/Consumer;)V
      // 1d6: bipush 3
      // 1d7: bipush 1
      // 1d8: ishr
      // 1d9: aload 5
      // 1db: checkcast org/rusherhack/client/impl/Module_425F2B
      // 1de: getfield org/rusherhack/client/impl/Module_425F2B.ҩ Ljava/util/Map;
      // 1e1: aload 1
      // 1e2: invokestatic java/lang/System.currentTimeMillis ()J
      // 1e5: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 1e8: invokestatic java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 1eb: pop
      // 1ec: bipush 1
      // 1ed: dup
      // 1ee: pop2
      // 1ef: ireturn
   }

   @Override
   public void onDisable() {
      int var3 = RusherhackImpl33.RusherhackImpl10();
      if (var3 == 0) {
         if (Globals.mc.field_1687 != null && !class_310.method_1542()) {
            Map.keySet();
            Set.forEach(Module_425F2B::ScaledElementBaseImpl);
            Map.clear();
            return;
         }

         Map.clear();
         Map.clear();
      }
   }

   public Module_425F2B() {
      super(ItemUtils.$("\"_\u001cQ!F\u001dY\u0014"), CommandException.$("AJ}Ut\u001akUgH2J{Tu"), ModuleCategory.MISC);
      (new EnumSetting<C_01DC>(CommandException.$("V_~[kw}^w"), C_01DC.OUT)).Module_474312 = EnumSetting.setVisibility(() -> {
         C_0201 var10001 = (C_0201)Setting.getValue();
         return C_0201.equals(C_0201.DELAY);
      });
      int var10002 = 3;
      int var10006 = 5 >> 3;
      String var10013 = ItemUtils.$("6S\u001eW\u000b");
      boolean var10016 = true;
      Integer var10014 = 500;
      int var10015 = 5 >> 3;
      boolean var10017 = true;
      Integer var15 = var10015;
      boolean var10018 = true;
      this.C_0203 = new NumberSetting<>(var10013, var10014, var15, 1000);
      this.Module_425F2B = Collections.synchronizedMap(new LinkedHashMap<>());
      this.ҩ = Collections.synchronizedMap(new LinkedHashMap<>());
      this.C_0401 = new ArrayList<>();
      int var10008 = 1;
      int var7 = var10006;
      this.Ƹ = (var7 != 0);
      ShortListHudElementImpl2 = this;
      List.addAll(HashMap.keySet());
      List var8 = this.C_0401;
      List.addAll(HashMap.keySet());
      var10008 = true;
      Setting[] var9 = new Setting[var8];
      var10008 = true;
      var10008 = 2 & 5;
      int var10010 = 1;
      var9[var10008] = this.C_00ED;
      var10010 = 3 >> 1;
      var9[3 >> 1] = this.Module_474312;
      boolean var14 = true;
      var9[2] = this.C_0203;
      Module.registerSettings(var9);
   }

   public static void ScaledElementBaseImpl(class_2596<?> var0) {
      int var3 = RusherhackImpl33.Ӆ();
      class_2596 var4 = var0;
      if (var4 != null) {
         IMixinConnection var14 = (IMixinConnection)class_634.method_48296();
         Channel var5 = IMixinConnection.getChannel();
         Channel.eventLoop();
         if (var3 != 0) {
            if (EventLoop.inEventLoop()) {
               int var10 = 4 ^ 5;
               Object var11 = null;
               IMixinConnection.invokeDoSendPacket(var4, (ChannelFutureListener)var11, (var10 != 0));
               return;
            }

            Channel.eventLoop();
         }

         class_2596 var13 = var4;
         IMixinConnection var12 = var14;
         EventLoop.execute(() -> lambda$sendPacket$1(var12, var13));
      }
   }

   private static ConcurrentModificationException a(ConcurrentModificationException var0) {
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
