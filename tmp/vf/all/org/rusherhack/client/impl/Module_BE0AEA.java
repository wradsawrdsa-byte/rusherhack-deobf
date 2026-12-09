package org.rusherhack.client.impl;

import java.io.File;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.function.BooleanSupplier;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import org.rusherhack.client.џ;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.ItemListSetting;
import org.rusherhack.client.impl.render.C_B3684F;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.ListSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class Module_BE0AEA extends ToggleableModule {
   private final EnumSetting<Enum_22F798> ӵ;
   private final ListSetting<class_1792> ͺ;
   private final WeakHashMap<Integer, Long> Ȑ;
   private final Queue<Runnable> ѣ;
   private final BooleanSetting Ԃ;
   private final Timer δ;
   private final BooleanSetting Ă;
   private final NumberSetting<Integer> Ђ;
   private final BooleanSetting Ϡ;
   private final NumberSetting<Integer> Ė;
   private final ListSetting<class_1792> ȿ;
   private static final long a = C_D10D50.a(5603144112750325402L, 4189191846724200584L, MethodHandles.lookup().lookupClass()).a(184854565147414L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map i;
   private static final long j;
   private static final Object[] k = new Object[141];
   private static final String[] l = new String[141];

   public Module_BE0AEA() {
      long var1 = a ^ 124192831464614L;
      Module_BE0AEA var6 = this;
      short var10002 = 5698;
      long var10003 = 6864208091478015958L ^ var1;
      short var55 = 18701;
      long var10004 = 5787105538079056026L ^ var1;
      String var56 = C_B3684F.ȭ("Automatically replenishes items in your hotbar");
      var10004 = -8121694492530500840L;
      super("HotbarReplenish", var56, ModuleCategory.COMBAT);
      short var76 = 10881;
      long var10005 = 7077363023976760089L ^ var1;
      var10005 = -8115918050958681272L;
      var10005 = -8114148345846897592L;
      this.ӵ = new EnumSetting<>("Mode", Enum_22F798.WHITELIST);
      short var57 = 6520;
      var10004 = 1857858442065162473L ^ var1;
      var10004 = -8119397988423154663L;
      String var58 = C_B3684F.ȭ("Hxvdz|vck");
      int var79 = d<"p">(28088, 1463296619310986149L ^ var1);
      int var10006 = 1;
      class_1792[] var80 = new class_1792[var79];
      var10006 = (boolean)1;
      var10006 = 5 >> 3;
      int var10008 = 1;
      var80[var10006] = e<"Ì">(-8119900427122725511L, var1);
      var10008 = 4 ^ 5;
      var80[4 ^ 5] = e<"Ì">(-8119783038840406433L, var1);
      short var115 = 1;
      var80[2] = e<"Ì">(-8116753802688228639L, var1);
      var115 = (boolean)1;
      var80[3] = e<"Ì">(-8117668616362073512L, var1);
      var115 = (boolean)1;
      var80[4] = e<"Ì">(-8117408463758175435L, var1);
      var115 = (boolean)1;
      var80[5] = e<"Ì">(-8117811664311069388L, var1);
      var10006 = d<"p">(1701, 3063050647074494651L ^ var1);
      var115 = (boolean)1;
      var80[var10006] = e<"V">(e<"Ì">(-8117581157230123786L, var1), -8118381741619720240L, var1);
      var10006 = d<"p">(10212, 370541679801989616L ^ var1);
      var115 = (boolean)1;
      var80[var10006] = e<"V">(e<"Ì">(-8113450158433273434L, var1), -8118381741619720240L, var1);
      ItemListSetting var10001 = new ItemListSetting(var58, var80);
      BooleanSupplier var45 = () -> {
         long var1x = a ^ 50757078783828L;
         long var10001x = 8981484033641895760L;
         var10001x = 8981365936630987211L;
         Enum_22F798 var10000x = this.ӵ.getValue();
         var10001x = 8977538604771579834L;
         long var10002x = 8977345714680160210L;
         return var10000x.equals(Enum_22F798.WHITELIST);
      };
      var10003 = -8116009851734171498L;
      this.ͺ = var10001.setVisibility(var45);
      long var10000 = -8118652384652377457L;
      int[] var16 = Module_9862F5.ƒ();
      short var81 = 8538;
      var10005 = 3138398369330301132L ^ var1;
      var10005 = -8115918050958681272L;
      int var91 = 2 & 5;
      boolean var10007 = true;
      class_1792[] var92 = new class_1792[var91];
      var10007 = true;
      ItemListSetting var46 = new ItemListSetting("Blacklist", var92);
      BooleanSupplier var60 = () -> {
         long var1x = a ^ 112634405729468L;
         long var10001x = -2356248479295474504L;
         var10001x = -2356384386461050333L;
         Enum_22F798 var10000x = this.ӵ.getValue();
         var10001x = -2359550865734256459L;
         long var10002x = -2342513901738230726L;
         return var10000x.equals(Enum_22F798.BLACKLIST);
      };
      var10004 = -8116009851734171498L;
      this.ȿ = var46.setVisibility(var60);
      int[] var3 = var16;
      int var28 = d<"p">(28272, 22681484483113066L ^ var1);
      int var10011 = 17719;
      long var10012 = 6900338718704823460L ^ var1;
      var10012 = -8119397988423154663L;
      String var135 = C_B3684F.ȭ("Hxv|zY{|z");
      int var147 = 3 ^ 3;
      boolean var10014 = true;
      long var10013 = -8119141487362607458L;
      this.Ϡ = new BooleanSetting(var135, Boolean.valueOf((boolean)var147));
      var10011 = (short)19314;
      var10012 = 8496242535895130862L ^ var1;
      var10012 = -8115918050958681272L;
      int var150 = 3 & 4;
      var10014 = true;
      var10013 = -8119141487362607458L;
      this.Ă = new BooleanSetting("Inventory", Boolean.valueOf((boolean)var150));
      int var10010 = 25309;
      long var137 = 8774569635746499396L ^ var1;
      long var138 = -8119397988423154663L;
      String var127 = C_B3684F.ȭ("Pvyx~~{");
      var10011 = 3 >> 2;
      boolean var158 = true;
      var10012 = -8119141487362607458L;
      this.Ԃ = new BooleanSetting(var127, Boolean.valueOf((boolean)var10011));
      int var10009 = 6753;
      long var128 = 4643368181192373235L ^ var1;
      long var129 = -8115918050958681272L;
      var10010 = d<"p">(2443, 8397527848289261463L ^ var1);
      boolean var152 = true;
      long var140 = -8121934798950140969L;
      Integer var131 = var10010;
      var10011 = 5 >> 2;
      int var159 = 5 >> 2;
      var10012 = -8121934798950140969L;
      Integer var142 = var10011;
      int var154 = d<"p">(11566, 5210788578029597501L ^ var1);
      var10014 = true;
      var10013 = -8121934798950140969L;
      this.Ђ = new NumberSetting<>("Threshold", var131, var142, var154);
      var115 = 8870;
      long var123 = 1512537008533375798L ^ var1;
      long var124 = -8119397988423154663L;
      String var122 = C_B3684F.ȭ("[usqf");
      var10009 = 5 >> 2;
      int var143 = 5 >> 2;
      long var132 = -8121934798950140969L;
      Integer var126 = var10009;
      int var133 = 3 >> 2;
      boolean var155 = true;
      long var144 = -8121934798950140969L;
      Integer var134 = var133;
      var143 = d<"p">(15335, 1458624403745596918L ^ var1);
      boolean var161 = true;
      var10012 = -8121934798950140969L;
      this.Ė = new NumberSetting<>(var122, var126, var134, var143);
      this.ѣ = new ConcurrentLinkedQueue<>();
      this.Ȑ = new WeakHashMap<>();
      this.δ = new Timer();
      boolean var61 = true;
      Setting[] var29 = new Setting[var28];
      boolean var62 = true;
      int var63 = 3 & 4;
      boolean var93 = true;
      var10005 = -8118025306554653534L;
      var29[var63] = this.ӵ;
      int var64 = 2 ^ 3;
      int var95 = 2 ^ 3;
      var10005 = -8116197218491271113L;
      var29[var64] = this.ȿ;
      boolean var97 = true;
      var10005 = -8118447430520084892L;
      var29[2] = this.ͺ;
      boolean var99 = true;
      var10005 = -8119947759455237915L;
      var29[3] = this.Ϡ;
      boolean var101 = true;
      var10005 = -8115870786458368071L;
      var29[4] = this.Ă;
      boolean var103 = true;
      var10005 = -8118987909156179341L;
      var29[5] = this.Ԃ;
      int var65 = d<"p">(27426, 8766665224866346293L ^ var1);
      boolean var105 = true;
      var10005 = -8119064027920136621L;
      var29[var65] = this.Ђ;
      int var66 = d<"p">(23773, 8316231059470058187L ^ var1);
      boolean var107 = true;
      var10005 = -8116578579354471670L;
      var29[var66] = this.Ė;
      e<"V">(this, var29, -8116133526827943540L, var1);
      var10002 = 18285;
      var10003 = 753360630325374711L ^ var1;
      var10003 = -8115918050958681272L;
      short var69 = 16852;
      var10004 = 468611775870330945L ^ var1;
      var10004 = -8119397988423154663L;
      C_238D57 var7 = new C_238D57("hotbarreplenish", C_B3684F.ȭ("vdz}l"));
      var10002 = 19294;
      var10003 = 4986398332817334981L ^ var1;
      var10003 = -8115918050958681272L;
      short var72 = 10592;
      var10004 = 3682501533188882685L ^ var1;
      var10004 = -8119397988423154663L;
      C_238D57 var5 = new C_238D57("hotbarreplenish", C_B3684F.ȭ("}|~st|vck"));

      label77: {
         label76: {
            label75: {
               label83: {
                  try {
                     File var17 = e<"V">(var7, -8117345333620297959L, var1);
                     long var31 = -8118873561012650400L;
                     var18 = var17.exists();
                     if (var3 != null) {
                        break label75;
                     }

                     if (!var18) {
                        break label83;
                     }
                  } catch (class_151 var12) {
                     long var30 = -8113538058664886482L;
                     throw a(var12);
                  }

                  e<"V">(var7, var7, -8117918556299517106L, var1);
                  List var19 = e<"V">(var7, -8113606602448939653L, var1);
                  long var32 = -8117796270089609931L;
                  Iterator var13;
                  var20 = var13 = var19.iterator();

                  while (true) {
                     long var33 = -8116919076596893921L;
                     if (!var20.hasNext()) {
                        var10000 = -8119550894762777756L;
                        C_E4830C var22 = e<"V">(e<"V">(џ.π, -8116411205410696543L, var1), -8121780504574692844L, var1);
                        long var51 = -8118447430520084892L;
                        e<"V">(var22, var6.ͺ, -8117499831367110307L, var1);
                        break;
                     }

                     long var34 = -8116393229481052205L;
                     C_F7B658 var4 = (C_F7B658)var13.next();

                     try {
                        var20 = var13;
                        long var49 = -8118447430520084892L;
                        ListSetting var36 = var6.ͺ;
                        class_1792 var50 = e<"V">(var4, -8116079474648487987L, var1);
                        var10003 = -8116704272110142439L;
                        var36.add(var50);
                        if (var3 != null) {
                           break label77;
                        }
                     } catch (class_151 var10) {
                        long var35 = -8113538058664886482L;
                        throw a(var10);
                     }
                  }
               }

               try {
                  var23 = var5;
                  if (var3 != null) {
                     break label76;
                  }

                  File var24 = e<"V">(var5, -8117345333620297959L, var1);
                  long var38 = -8118873561012650400L;
                  var18 = var24.exists();
               } catch (class_151 var11) {
                  long var37 = -8113538058664886482L;
                  throw a(var11);
               }
            }

            try {
               if (!var18) {
                  return;
               }

               var23 = var5;
               e<"V">(var5, var5, -8117918556299517106L, var1);
            } catch (class_151 var9) {
               long var39 = -8113538058664886482L;
               throw a(var9);
            }
         }

         List var25 = e<"V">(var23, -8113606602448939653L, var1);
         long var40 = -8117796270089609931L;
         var20 = var25.iterator();
      }

      Iterator var14 = var20;

      while (true) {
         long var41 = -8116919076596893921L;
         if (!var20.hasNext()) {
            var10000 = -8119550894762777756L;
            C_E4830C var27 = e<"V">(e<"V">(џ.π, -8116411205410696543L, var1), -8121780504574692844L, var1);
            long var54 = -8116197218491271113L;
            e<"V">(var27, var6.ȿ, -8117499831367110307L, var1);
            break;
         }

         long var42 = -8116393229481052205L;
         C_F7B658 var15 = (C_F7B658)var14.next();

         try {
            if (var3 != null) {
               break;
            }

            var20 = var14;
            long var52 = -8116197218491271113L;
            ListSetting var44 = var6.ȿ;
            class_1792 var53 = e<"V">(var15, -8116079474648487987L, var1);
            var10003 = -8116704272110142439L;
            var44.add(var53);
         } catch (class_151 var8) {
            long var43 = -8113538058664886482L;
            throw a(var8);
         }
      }
   }

   @Subscribe
   private void ϡ(EventPacket$Receive param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_BE0AEA.a J
      // 003: ldc2_w 115650929822203
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -2158955439664418862
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_9862F5.ƒ ()[I
      // 011: astore 4
      // 013: aload 0
      // 014: astore 6
      // 016: aload 1
      // 017: ldc2_w -2158466977840906822
      // 01a: lload 2
      // 01b: pop2
      // 01c: pop2
      // 01d: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 020: dup
      // 021: astore 0
      // 022: aload 4
      // 024: ifnonnull 04e
      // 027: instanceof net/minecraft/class_2653
      // 02a: ifeq 057
      // 02d: goto 03d
      // 030: ldc2_w -2144850577284672909
      // 033: lload 2
      // 034: pop2
      // 035: pop2
      // 036: checkcast net/minecraft/class_151
      // 039: invokestatic org/rusherhack/client/impl/Module_BE0AEA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 03c: athrow
      // 03d: aload 0
      // 03e: goto 04e
      // 041: ldc2_w -2144850577284672909
      // 044: lload 2
      // 045: pop2
      // 046: pop2
      // 047: checkcast net/minecraft/class_151
      // 04a: invokestatic org/rusherhack/client/impl/Module_BE0AEA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 04d: athrow
      // 04e: checkcast net/minecraft/class_2653
      // 051: dup
      // 052: astore 5
      // 054: goto 058
      // 057: return
      // 058: ldc2_w -2161083031492675814
      // 05b: lload 2
      // 05c: pop2
      // 05d: pop2
      // 05e: invokevirtual net/minecraft/class_2653.method_11450 ()I
      // 061: istore 0
      // 062: aload 6
      // 064: ldc2_w -2158259241577151250
      // 067: lload 2
      // 068: pop2
      // 069: pop2
      // 06a: getfield org/rusherhack/client/impl/Module_BE0AEA.Ȑ Ljava/util/WeakHashMap;
      // 06d: iload 0
      // 06e: ldc2_w -2156082335823683958
      // 071: lload 2
      // 072: pop2
      // 073: pop2
      // 074: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 077: aload 4
      // 079: ifnonnull 0bd
      // 07c: ldc2_w -2145062332756454118
      // 07f: lload 2
      // 080: pop2
      // 081: pop2
      // 082: invokevirtual java/util/WeakHashMap.containsKey (Ljava/lang/Object;)Z
      // 085: ifeq 13c
      // 088: goto 098
      // 08b: ldc2_w -2144850577284672909
      // 08e: lload 2
      // 08f: pop2
      // 090: pop2
      // 091: checkcast net/minecraft/class_151
      // 094: invokestatic org/rusherhack/client/impl/Module_BE0AEA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 097: athrow
      // 098: aload 6
      // 09a: ldc2_w -2158259241577151250
      // 09d: lload 2
      // 09e: pop2
      // 09f: pop2
      // 0a0: getfield org/rusherhack/client/impl/Module_BE0AEA.Ȑ Ljava/util/WeakHashMap;
      // 0a3: iload 0
      // 0a4: ldc2_w -2156082335823683958
      // 0a7: lload 2
      // 0a8: pop2
      // 0a9: pop2
      // 0aa: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0ad: goto 0bd
      // 0b0: ldc2_w -2144850577284672909
      // 0b3: lload 2
      // 0b4: pop2
      // 0b5: pop2
      // 0b6: checkcast net/minecraft/class_151
      // 0b9: invokestatic org/rusherhack/client/impl/Module_BE0AEA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0bc: athrow
      // 0bd: ldc2_w -2156017238087936776
      // 0c0: lload 2
      // 0c1: pop2
      // 0c2: pop2
      // 0c3: invokevirtual java/util/WeakHashMap.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 0c6: checkcast java/lang/Long
      // 0c9: ldc2_w -2157373575309884382
      // 0cc: lload 2
      // 0cd: pop2
      // 0ce: pop2
      // 0cf: invokevirtual java/lang/Long.longValue ()J
      // 0d2: lstore 7
      // 0d4: aload 4
      // 0d6: ifnonnull 11c
      // 0d9: ldc2_w -2160427568969754577
      // 0dc: lload 2
      // 0dd: pop2
      // 0de: pop2
      // 0df: invokestatic java/lang/System.currentTimeMillis ()J
      // 0e2: lload 7
      // 0e4: lsub
      // 0e5: getstatic org/rusherhack/client/impl/Module_BE0AEA.j J
      // 0e8: lcmp
      // 0e9: ifgt 11d
      // 0ec: goto 0fc
      // 0ef: ldc2_w -2144850577284672909
      // 0f2: lload 2
      // 0f3: pop2
      // 0f4: pop2
      // 0f5: checkcast net/minecraft/class_151
      // 0f8: invokestatic org/rusherhack/client/impl/Module_BE0AEA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0fb: athrow
      // 0fc: aload 1
      // 0fd: bipush 3
      // 0fe: bipush 1
      // 0ff: ishr
      // 100: dup
      // 101: dup
      // 102: pop2
      // 103: ldc2_w -2159042014676710216
      // 106: lload 2
      // 107: pop2
      // 108: pop2
      // 109: invokevirtual org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // 10c: goto 11c
      // 10f: ldc2_w -2144850577284672909
      // 112: lload 2
      // 113: pop2
      // 114: pop2
      // 115: checkcast net/minecraft/class_151
      // 118: invokestatic org/rusherhack/client/impl/Module_BE0AEA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 11b: athrow
      // 11c: return
      // 11d: aload 6
      // 11f: ldc2_w -2158259241577151250
      // 122: lload 2
      // 123: pop2
      // 124: pop2
      // 125: getfield org/rusherhack/client/impl/Module_BE0AEA.Ȑ Ljava/util/WeakHashMap;
      // 128: iload 0
      // 129: ldc2_w -2156082335823683958
      // 12c: lload 2
      // 12d: pop2
      // 12e: pop2
      // 12f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 132: ldc2_w -2145659661358204021
      // 135: lload 2
      // 136: pop2
      // 137: pop2
      // 138: invokevirtual java/util/WeakHashMap.remove (Ljava/lang/Object;)Ljava/lang/Object;
      // 13b: pop
      // 13c: return
   }

   @Subscribe
   private void Ѕ(EventUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_BE0AEA.a J
      // 003: ldc2_w 74223001104899
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -7353828602448849878
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_9862F5.ƒ ()[I
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: ldc2_w -7367767194806065097
      // 01a: lload 2
      // 01b: pop2
      // 01c: pop2
      // 01d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 020: ldc2_w -7350015316814481111
      // 023: lload 2
      // 024: pop2
      // 025: pop2
      // 026: getfield net/minecraft/class_310.field_1755 Lnet/minecraft/class_437;
      // 029: instanceof net/minecraft/class_465
      // 02c: aload 4
      // 02e: ifnonnull 0ba
      // 031: ifeq 08b
      // 034: goto 044
      // 037: ldc2_w -7366798901981107829
      // 03a: lload 2
      // 03b: pop2
      // 03c: pop2
      // 03d: checkcast net/minecraft/class_151
      // 040: invokestatic org/rusherhack/client/impl/Module_BE0AEA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 043: athrow
      // 044: aload 1
      // 045: ldc2_w -7351121478921039588
      // 048: lload 2
      // 049: pop2
      // 04a: pop2
      // 04b: getfield org/rusherhack/client/impl/Module_BE0AEA.Ă Lorg/rusherhack/core/setting/BooleanSetting;
      // 04e: ldc2_w -7353440225322525540
      // 051: lload 2
      // 052: pop2
      // 053: pop2
      // 054: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 057: checkcast java/lang/Boolean
      // 05a: ldc2_w -7353775870043242507
      // 05d: lload 2
      // 05e: pop2
      // 05f: pop2
      // 060: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 063: aload 4
      // 065: ifnonnull 0ba
      // 068: goto 078
      // 06b: ldc2_w -7366798901981107829
      // 06e: lload 2
      // 06f: pop2
      // 070: pop2
      // 071: checkcast net/minecraft/class_151
      // 074: invokestatic org/rusherhack/client/impl/Module_BE0AEA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 077: athrow
      // 078: ifeq 14c
      // 07b: goto 08b
      // 07e: ldc2_w -7366798901981107829
      // 081: lload 2
      // 082: pop2
      // 083: pop2
      // 084: checkcast net/minecraft/class_151
      // 087: invokestatic org/rusherhack/client/impl/Module_BE0AEA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 08a: athrow
      // 08b: aload 1
      // 08c: ldc2_w -7351121478921039588
      // 08f: lload 2
      // 090: pop2
      // 091: pop2
      // 092: getfield org/rusherhack/client/impl/Module_BE0AEA.Ă Lorg/rusherhack/core/setting/BooleanSetting;
      // 095: ldc2_w -7353440225322525540
      // 098: lload 2
      // 099: pop2
      // 09a: pop2
      // 09b: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 09e: checkcast java/lang/Boolean
      // 0a1: ldc2_w -7353775870043242507
      // 0a4: lload 2
      // 0a5: pop2
      // 0a6: pop2
      // 0a7: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0aa: goto 0ba
      // 0ad: ldc2_w -7366798901981107829
      // 0b0: lload 2
      // 0b1: pop2
      // 0b2: pop2
      // 0b3: checkcast net/minecraft/class_151
      // 0b6: invokestatic org/rusherhack/client/impl/Module_BE0AEA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b9: athrow
      // 0ba: aload 4
      // 0bc: ifnonnull 162
      // 0bf: ifeq 14d
      // 0c2: goto 0d2
      // 0c5: ldc2_w -7366798901981107829
      // 0c8: lload 2
      // 0c9: pop2
      // 0ca: pop2
      // 0cb: checkcast net/minecraft/class_151
      // 0ce: invokestatic org/rusherhack/client/impl/Module_BE0AEA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d1: athrow
      // 0d2: ldc2_w -7367767194806065097
      // 0d5: lload 2
      // 0d6: pop2
      // 0d7: pop2
      // 0d8: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0db: ldc2_w -7350015316814481111
      // 0de: lload 2
      // 0df: pop2
      // 0e0: pop2
      // 0e1: getfield net/minecraft/class_310.field_1755 Lnet/minecraft/class_437;
      // 0e4: instanceof net/minecraft/class_490
      // 0e7: aload 4
      // 0e9: ifnonnull 162
      // 0ec: goto 0fc
      // 0ef: ldc2_w -7366798901981107829
      // 0f2: lload 2
      // 0f3: pop2
      // 0f4: pop2
      // 0f5: checkcast net/minecraft/class_151
      // 0f8: invokestatic org/rusherhack/client/impl/Module_BE0AEA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0fb: athrow
      // 0fc: ifne 14d
      // 0ff: goto 10f
      // 102: ldc2_w -7366798901981107829
      // 105: lload 2
      // 106: pop2
      // 107: pop2
      // 108: checkcast net/minecraft/class_151
      // 10b: invokestatic org/rusherhack/client/impl/Module_BE0AEA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 10e: athrow
      // 10f: ldc2_w -7367767194806065097
      // 112: lload 2
      // 113: pop2
      // 114: pop2
      // 115: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 118: ldc2_w -7350015316814481111
      // 11b: lload 2
      // 11c: pop2
      // 11d: pop2
      // 11e: getfield net/minecraft/class_310.field_1755 Lnet/minecraft/class_437;
      // 121: instanceof net/minecraft/class_465
      // 124: aload 4
      // 126: ifnonnull 162
      // 129: goto 139
      // 12c: ldc2_w -7366798901981107829
      // 12f: lload 2
      // 130: pop2
      // 131: pop2
      // 132: checkcast net/minecraft/class_151
      // 135: invokestatic org/rusherhack/client/impl/Module_BE0AEA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 138: athrow
      // 139: ifeq 14d
      // 13c: goto 14c
      // 13f: ldc2_w -7366798901981107829
      // 142: lload 2
      // 143: pop2
      // 144: pop2
      // 145: checkcast net/minecraft/class_151
      // 148: invokestatic org/rusherhack/client/impl/Module_BE0AEA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 14b: athrow
      // 14c: return
      // 14d: aload 1
      // 14e: ldc2_w -7351291095248291173
      // 151: lload 2
      // 152: pop2
      // 153: pop2
      // 154: getfield org/rusherhack/client/impl/Module_BE0AEA.ѣ Ljava/util/Queue;
      // 157: ldc2_w -7352135143393910291
      // 15a: lload 2
      // 15b: pop2
      // 15c: pop2
      // 15d: invokeinterface java/util/Collection.isEmpty ()Z 1
      // 162: aload 4
      // 164: ifnonnull 191
      // 167: ifne 190
      // 16a: goto 17a
      // 16d: ldc2_w -7366798901981107829
      // 170: lload 2
      // 171: pop2
      // 172: pop2
      // 173: checkcast net/minecraft/class_151
      // 176: invokestatic org/rusherhack/client/impl/Module_BE0AEA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 179: athrow
      // 17a: bipush 2
      // 17b: bipush 3
      // 17c: ixor
      // 17d: dup
      // 17e: dup
      // 17f: pop2
      // 180: goto 194
      // 183: ldc2_w -7366798901981107829
      // 186: lload 2
      // 187: pop2
      // 188: pop2
      // 189: checkcast net/minecraft/class_151
      // 18c: invokestatic org/rusherhack/client/impl/Module_BE0AEA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 18f: athrow
      // 190: bipush 0
      // 191: bipush 1
      // 192: dup
      // 193: pop2
      // 194: istore 0
      // 195: iload 0
      // 196: ifeq 258
      // 199: aload 1
      // 19a: dup
      // 19b: ldc2_w -7367079956098007203
      // 19e: lload 2
      // 19f: pop2
      // 1a0: pop2
      // 1a1: getfield org/rusherhack/client/impl/Module_BE0AEA.δ Lorg/rusherhack/core/utils/Timer;
      // 1a4: swap
      // 1a5: ldc2_w -7351794632905251409
      // 1a8: lload 2
      // 1a9: pop2
      // 1aa: pop2
      // 1ab: getfield org/rusherhack/client/impl/Module_BE0AEA.Ė Lorg/rusherhack/core/setting/NumberSetting;
      // 1ae: ldc2_w -7353440225322525540
      // 1b1: lload 2
      // 1b2: pop2
      // 1b3: pop2
      // 1b4: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1b7: checkcast java/lang/Integer
      // 1ba: ldc2_w -7352078844603308229
      // 1bd: lload 2
      // 1be: pop2
      // 1bf: pop2
      // 1c0: invokevirtual java/lang/Integer.intValue ()I
      // 1c3: ldc2_w -7352235629364711482
      // 1c6: lload 2
      // 1c7: pop2
      // 1c8: pop2
      // 1c9: invokevirtual org/rusherhack/core/utils/Timer.ticksPassed (I)Z
      // 1cc: aload 4
      // 1ce: ifnonnull 259
      // 1d1: goto 1e1
      // 1d4: ldc2_w -7366798901981107829
      // 1d7: lload 2
      // 1d8: pop2
      // 1d9: pop2
      // 1da: checkcast net/minecraft/class_151
      // 1dd: invokestatic org/rusherhack/client/impl/Module_BE0AEA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1e0: athrow
      // 1e1: aload 4
      // 1e3: ifnonnull 259
      // 1e6: goto 1f6
      // 1e9: ldc2_w -7366798901981107829
      // 1ec: lload 2
      // 1ed: pop2
      // 1ee: pop2
      // 1ef: checkcast net/minecraft/class_151
      // 1f2: invokestatic org/rusherhack/client/impl/Module_BE0AEA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1f5: athrow
      // 1f6: ifeq 258
      // 1f9: goto 209
      // 1fc: ldc2_w -7366798901981107829
      // 1ff: lload 2
      // 200: pop2
      // 201: pop2
      // 202: checkcast net/minecraft/class_151
      // 205: invokestatic org/rusherhack/client/impl/Module_BE0AEA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 208: athrow
      // 209: aload 1
      // 20a: ldc2_w -7351291095248291173
      // 20d: lload 2
      // 20e: pop2
      // 20f: pop2
      // 210: getfield org/rusherhack/client/impl/Module_BE0AEA.ѣ Ljava/util/Queue;
      // 213: ldc2_w -7352714340684041687
      // 216: lload 2
      // 217: pop2
      // 218: pop2
      // 219: invokeinterface java/util/Queue.poll ()Ljava/lang/Object; 1
      // 21e: checkcast java/lang/Runnable
      // 221: dup
      // 222: astore 7
      // 224: ifnull 258
      // 227: iload 0
      // 228: aload 1
      // 229: aload 7
      // 22b: ldc2_w -7353039428028729828
      // 22e: lload 2
      // 22f: pop2
      // 230: pop2
      // 231: invokeinterface java/lang/Runnable.run ()V 1
      // 236: ldc2_w -7367079956098007203
      // 239: lload 2
      // 23a: pop2
      // 23b: pop2
      // 23c: getfield org/rusherhack/client/impl/Module_BE0AEA.δ Lorg/rusherhack/core/utils/Timer;
      // 23f: ldc2_w -7350180428573497589
      // 242: lload 2
      // 243: pop2
      // 244: pop2
      // 245: invokevirtual org/rusherhack/core/utils/Timer.reset ()V
      // 248: goto 196
      // 24b: ldc2_w -7366798901981107829
      // 24e: lload 2
      // 24f: pop2
      // 250: pop2
      // 251: checkcast net/minecraft/class_151
      // 254: invokestatic org/rusherhack/client/impl/Module_BE0AEA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 257: athrow
      // 258: iload 0
      // 259: aload 4
      // 25b: ifnonnull 291
      // 25e: ifeq 272
      // 261: goto 271
      // 264: ldc2_w -7366798901981107829
      // 267: lload 2
      // 268: pop2
      // 269: pop2
      // 26a: checkcast net/minecraft/class_151
      // 26d: invokestatic org/rusherhack/client/impl/Module_BE0AEA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 270: athrow
      // 271: return
      // 272: aload 1
      // 273: ldc2_w -7352946652103696832
      // 276: lload 2
      // 277: pop2
      // 278: pop2
      // 279: getfield org/rusherhack/client/impl/Module_BE0AEA.Ϡ Lorg/rusherhack/core/setting/BooleanSetting;
      // 27c: ldc2_w -7353440225322525540
      // 27f: lload 2
      // 280: pop2
      // 281: pop2
      // 282: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 285: checkcast java/lang/Boolean
      // 288: ldc2_w -7353775870043242507
      // 28b: lload 2
      // 28c: pop2
      // 28d: pop2
      // 28e: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 291: aload 4
      // 293: ifnonnull 2f4
      // 296: ifeq 2e4
      // 299: goto 2a9
      // 29c: ldc2_w -7366798901981107829
      // 29f: lload 2
      // 2a0: pop2
      // 2a1: pop2
      // 2a2: checkcast net/minecraft/class_151
      // 2a5: invokestatic org/rusherhack/client/impl/Module_BE0AEA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2a8: athrow
      // 2a9: ldc2_w -7367531929892638424
      // 2ac: lload 2
      // 2ad: pop2
      // 2ae: pop2
      // 2af: invokestatic org/rusherhack/client/api/utils/PlayerUtils.getInput ()Lorg/rusherhack/client/api/utils/objects/PlayerInput;
      // 2b2: ldc2_w -7351001845182102591
      // 2b5: lload 2
      // 2b6: pop2
      // 2b7: pop2
      // 2b8: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput.hasHorizontalInput ()Z
      // 2bb: aload 4
      // 2bd: ifnonnull 2f4
      // 2c0: goto 2d0
      // 2c3: ldc2_w -7366798901981107829
      // 2c6: lload 2
      // 2c7: pop2
      // 2c8: pop2
      // 2c9: checkcast net/minecraft/class_151
      // 2cc: invokestatic org/rusherhack/client/impl/Module_BE0AEA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2cf: athrow
      // 2d0: ifeq 2e4
      // 2d3: goto 2e3
      // 2d6: ldc2_w -7366798901981107829
      // 2d9: lload 2
      // 2da: pop2
      // 2db: pop2
      // 2dc: checkcast net/minecraft/class_151
      // 2df: invokestatic org/rusherhack/client/impl/Module_BE0AEA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2e2: athrow
      // 2e3: return
      // 2e4: sipush 13595
      // 2e7: ldc2_w 7942302423569137067
      // 2ea: lload 2
      // 2eb: lxor
      // 2ec: invokedynamic p (IJ)I bsm=org/rusherhack/client/impl/Module_BE0AEA.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f1: bipush 1
      // 2f2: dup
      // 2f3: pop2
      // 2f4: dup
      // 2f5: istore 7
      // 2f7: aload 1
      // 2f8: ldc2_w -7352481594922572586
      // 2fb: lload 2
      // 2fc: pop2
      // 2fd: pop2
      // 2fe: getfield org/rusherhack/client/impl/Module_BE0AEA.Ԃ Lorg/rusherhack/core/setting/BooleanSetting;
      // 301: ldc2_w -7353440225322525540
      // 304: lload 2
      // 305: pop2
      // 306: pop2
      // 307: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 30a: checkcast java/lang/Boolean
      // 30d: ldc2_w -7353775870043242507
      // 310: lload 2
      // 311: pop2
      // 312: pop2
      // 313: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 316: ifeq 34e
      // 319: sipush 15284
      // 31c: ldc2_w 4854647550082741002
      // 31f: lload 2
      // 320: lxor
      // 321: invokedynamic p (IJ)I bsm=org/rusherhack/client/impl/Module_BE0AEA.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 326: bipush 1
      // 327: dup
      // 328: pop2
      // 329: aload 4
      // 32b: ifnonnull 35b
      // 32e: goto 33e
      // 331: ldc2_w -7366798901981107829
      // 334: lload 2
      // 335: pop2
      // 336: pop2
      // 337: checkcast net/minecraft/class_151
      // 33a: invokestatic org/rusherhack/client/impl/Module_BE0AEA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 33d: athrow
      // 33e: goto 35e
      // 341: ldc2_w -7366798901981107829
      // 344: lload 2
      // 345: pop2
      // 346: pop2
      // 347: checkcast net/minecraft/class_151
      // 34a: invokestatic org/rusherhack/client/impl/Module_BE0AEA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 34d: athrow
      // 34e: sipush 4097
      // 351: ldc2_w 5886684239350978748
      // 354: lload 2
      // 355: lxor
      // 356: invokedynamic p (IJ)I bsm=org/rusherhack/client/impl/Module_BE0AEA.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35b: bipush 1
      // 35c: dup
      // 35d: pop2
      // 35e: if_icmpgt 800
      // 361: ldc2_w -7367767194806065097
      // 364: lload 2
      // 365: pop2
      // 366: pop2
      // 367: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 36a: ldc2_w -7351728912521809300
      // 36d: lload 2
      // 36e: pop2
      // 36f: pop2
      // 370: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 373: ldc2_w -7366970520247249265
      // 376: lload 2
      // 377: pop2
      // 378: pop2
      // 379: getfield net/minecraft/class_1657.field_7498 Lnet/minecraft/class_1723;
      // 37c: iload 7
      // 37e: ldc2_w -7353470077227253792
      // 381: lload 2
      // 382: pop2
      // 383: pop2
      // 384: invokevirtual net/minecraft/class_1703.method_7611 (I)Lnet/minecraft/class_1735;
      // 387: ldc2_w -7354039514920244629
      // 38a: lload 2
      // 38b: pop2
      // 38c: pop2
      // 38d: invokevirtual net/minecraft/class_1735.method_7677 ()Lnet/minecraft/class_1799;
      // 390: astore 0
      // 391: aload 1
      // 392: aload 0
      // 393: ldc2_w -7350039556094009692
      // 396: lload 2
      // 397: pop2
      // 398: pop2
      // 399: checkcast net/minecraft/class_1799
      // 39c: invokevirtual org/rusherhack/client/impl/Module_BE0AEA.Ӥ (Lnet/minecraft/class_1799;)Z
      // 39f: aload 4
      // 3a1: ifnonnull 3ec
      // 3a4: ifne 3cc
      // 3a7: goto 3b7
      // 3aa: ldc2_w -7366798901981107829
      // 3ad: lload 2
      // 3ae: pop2
      // 3af: pop2
      // 3b0: checkcast net/minecraft/class_151
      // 3b3: invokestatic org/rusherhack/client/impl/Module_BE0AEA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3b6: athrow
      // 3b7: aload 4
      // 3b9: ifnull 7f8
      // 3bc: goto 3cc
      // 3bf: ldc2_w -7366798901981107829
      // 3c2: lload 2
      // 3c3: pop2
      // 3c4: pop2
      // 3c5: checkcast net/minecraft/class_151
      // 3c8: invokestatic org/rusherhack/client/impl/Module_BE0AEA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3cb: athrow
      // 3cc: sipush 32754
      // 3cf: ldc2_w 3657959903681853256
      // 3d2: lload 2
      // 3d3: lxor
      // 3d4: invokedynamic p (IJ)I bsm=org/rusherhack/client/impl/Module_BE0AEA.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d9: bipush 1
      // 3da: dup
      // 3db: pop2
      // 3dc: goto 3ec
      // 3df: ldc2_w -7366798901981107829
      // 3e2: lload 2
      // 3e3: pop2
      // 3e4: pop2
      // 3e5: checkcast net/minecraft/class_151
      // 3e8: invokestatic org/rusherhack/client/impl/Module_BE0AEA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3eb: athrow
      // 3ec: newarray 10
      // 3ee: bipush 1
      // 3ef: dup
      // 3f0: pop2
      // 3f1: astore 9
      // 3f3: sipush 6222
      // 3f6: bipush -1
      // 3f7: bipush 1
      // 3f8: dup
      // 3f9: pop2
      // 3fa: istore 5
      // 3fc: ldc2_w 2098682185468072185
      // 3ff: lload 2
      // 400: lxor
      // 401: bipush 3
      // 402: bipush 2
      // 403: ishr
      // 404: bipush 1
      // 405: dup
      // 406: pop2
      // 407: istore 8
      // 409: invokedynamic p (IJ)I bsm=org/rusherhack/client/impl/Module_BE0AEA.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40e: bipush 1
      // 40f: dup
      // 410: pop2
      // 411: dup
      // 412: istore 6
      // 414: sipush 27984
      // 417: ldc2_w 5224121551243978220
      // 41a: lload 2
      // 41b: lxor
      // 41c: invokedynamic p (IJ)I bsm=org/rusherhack/client/impl/Module_BE0AEA.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 421: bipush 1
      // 422: dup
      // 423: pop2
      // 424: if_icmpgt 53c
      // 427: ldc2_w -7367767194806065097
      // 42a: lload 2
      // 42b: pop2
      // 42c: pop2
      // 42d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 430: ldc2_w -7351728912521809300
      // 433: lload 2
      // 434: pop2
      // 435: pop2
      // 436: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 439: ldc2_w -7366970520247249265
      // 43c: lload 2
      // 43d: pop2
      // 43e: pop2
      // 43f: getfield net/minecraft/class_1657.field_7498 Lnet/minecraft/class_1723;
      // 442: iload 6
      // 444: ldc2_w -7353470077227253792
      // 447: lload 2
      // 448: pop2
      // 449: pop2
      // 44a: invokevirtual net/minecraft/class_1703.method_7611 (I)Lnet/minecraft/class_1735;
      // 44d: ldc2_w -7354039514920244629
      // 450: lload 2
      // 451: pop2
      // 452: pop2
      // 453: invokevirtual net/minecraft/class_1735.method_7677 ()Lnet/minecraft/class_1799;
      // 456: astore 10
      // 458: aload 0
      // 459: aload 10
      // 45b: ldc2_w -7351419292746293139
      // 45e: lload 2
      // 45f: pop2
      // 460: pop2
      // 461: checkcast net/minecraft/class_1799
      // 464: checkcast net/minecraft/class_1799
      // 467: invokestatic net/minecraft/class_1799.method_31577 (Lnet/minecraft/class_1799;Lnet/minecraft/class_1799;)Z
      // 46a: aload 4
      // 46c: ifnonnull 53e
      // 46f: aload 4
      // 471: ifnonnull 539
      // 474: goto 484
      // 477: ldc2_w -7366798901981107829
      // 47a: lload 2
      // 47b: pop2
      // 47c: pop2
      // 47d: checkcast net/minecraft/class_151
      // 480: invokestatic org/rusherhack/client/impl/Module_BE0AEA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 483: athrow
      // 484: ifeq 534
      // 487: goto 497
      // 48a: ldc2_w -7366798901981107829
      // 48d: lload 2
      // 48e: pop2
      // 48f: pop2
      // 490: checkcast net/minecraft/class_151
      // 493: invokestatic org/rusherhack/client/impl/Module_BE0AEA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 496: athrow
      // 497: aload 9
      // 499: aload 10
      // 49b: ldc2_w -7350108806525067684
      // 49e: lload 2
      // 49f: pop2
      // 4a0: pop2
      // 4a1: invokevirtual net/minecraft/class_1799.method_7947 ()I
      // 4a4: istore 11
      // 4a6: iload 6
      // 4a8: sipush 6222
      // 4ab: ldc2_w 2098682185468072185
      // 4ae: lload 2
      // 4af: lxor
      // 4b0: invokedynamic p (IJ)I bsm=org/rusherhack/client/impl/Module_BE0AEA.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b5: bipush 1
      // 4b6: dup
      // 4b7: pop2
      // 4b8: isub
      // 4b9: iload 11
      // 4bb: iastore
      // 4bc: iload 5
      // 4be: bipush -1
      // 4bf: bipush 1
      // 4c0: dup
      // 4c1: pop2
      // 4c2: aload 4
      // 4c4: ifnonnull 52b
      // 4c7: if_icmpeq 509
      // 4ca: goto 4da
      // 4cd: ldc2_w -7366798901981107829
      // 4d0: lload 2
      // 4d1: pop2
      // 4d2: pop2
      // 4d3: checkcast net/minecraft/class_151
      // 4d6: invokestatic org/rusherhack/client/impl/Module_BE0AEA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4d9: athrow
      // 4da: iload 11
      // 4dc: aload 9
      // 4de: iload 5
      // 4e0: iaload
      // 4e1: aload 4
      // 4e3: ifnonnull 530
      // 4e6: goto 4f6
      // 4e9: ldc2_w -7366798901981107829
      // 4ec: lload 2
      // 4ed: pop2
      // 4ee: pop2
      // 4ef: checkcast net/minecraft/class_151
      // 4f2: invokestatic org/rusherhack/client/impl/Module_BE0AEA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4f5: athrow
      // 4f6: if_icmpge 52e
      // 4f9: goto 509
      // 4fc: ldc2_w -7366798901981107829
      // 4ff: lload 2
      // 500: pop2
      // 501: pop2
      // 502: checkcast net/minecraft/class_151
      // 505: invokestatic org/rusherhack/client/impl/Module_BE0AEA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 508: athrow
      // 509: iload 6
      // 50b: sipush 6222
      // 50e: ldc2_w 2098682185468072185
      // 511: lload 2
      // 512: lxor
      // 513: invokedynamic p (IJ)I bsm=org/rusherhack/client/impl/Module_BE0AEA.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 518: bipush 1
      // 519: dup
      // 51a: pop2
      // 51b: goto 52b
      // 51e: ldc2_w -7366798901981107829
      // 521: lload 2
      // 522: pop2
      // 523: pop2
      // 524: checkcast net/minecraft/class_151
      // 527: invokestatic org/rusherhack/client/impl/Module_BE0AEA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 52a: athrow
      // 52b: isub
      // 52c: istore 5
      // 52e: bipush 1
      // 52f: dup
      // 530: dup
      // 531: pop2
      // 532: istore 8
      // 534: iinc 6 1
      // 537: iload 6
      // 539: goto 414
      // 53c: iload 8
      // 53e: aload 4
      // 540: ifnonnull 587
      // 543: ifne 56b
      // 546: goto 556
      // 549: ldc2_w -7366798901981107829
      // 54c: lload 2
      // 54d: pop2
      // 54e: pop2
      // 54f: checkcast net/minecraft/class_151
      // 552: invokestatic org/rusherhack/client/impl/Module_BE0AEA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 555: athrow
      // 556: aload 4
      // 558: ifnull 7f8
      // 55b: goto 56b
      // 55e: ldc2_w -7366798901981107829
      // 561: lload 2
      // 562: pop2
      // 563: pop2
      // 564: checkcast net/minecraft/class_151
      // 567: invokestatic org/rusherhack/client/impl/Module_BE0AEA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 56a: athrow
      // 56b: aload 0
      // 56c: ldc2_w -7350775124570375897
      // 56f: lload 2
      // 570: pop2
      // 571: pop2
      // 572: invokevirtual net/minecraft/class_1799.method_7914 ()I
      // 575: aload 0
      // 576: ldc2_w -7350108806525067684
      // 579: lload 2
      // 57a: pop2
      // 57b: pop2
      // 57c: invokevirtual net/minecraft/class_1799.method_7947 ()I
      // 57f: isub
      // 580: istore 6
      // 582: aload 9
      // 584: iload 5
      // 586: iaload
      // 587: iload 6
      // 589: aload 4
      // 58b: ifnonnull 5b9
      // 58e: if_icmple 5b7
      // 591: goto 5a1
      // 594: ldc2_w -7366798901981107829
      // 597: lload 2
      // 598: pop2
      // 599: pop2
      // 59a: checkcast net/minecraft/class_151
      // 59d: invokestatic org/rusherhack/client/impl/Module_BE0AEA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5a0: athrow
      // 5a1: bipush 5
      // 5a2: bipush 2
      // 5a3: ishr
      // 5a4: dup
      // 5a5: dup
      // 5a6: pop2
      // 5a7: goto 5bb
      // 5aa: ldc2_w -7366798901981107829
      // 5ad: lload 2
      // 5ae: pop2
      // 5af: pop2
      // 5b0: checkcast net/minecraft/class_151
      // 5b3: invokestatic org/rusherhack/client/impl/Module_BE0AEA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5b6: athrow
      // 5b7: bipush 0
      // 5b8: bipush 1
      // 5b9: dup
      // 5ba: pop2
      // 5bb: istore 10
      // 5bd: iload 7
      // 5bf: istore 11
      // 5c1: iload 5
      // 5c3: istore 0
      // 5c4: aload 1
      // 5c5: dup
      // 5c6: ldc2_w -7353120307586171114
      // 5c9: lload 2
      // 5ca: pop2
      // 5cb: pop2
      // 5cc: getfield org/rusherhack/client/impl/Module_BE0AEA.Ȑ Ljava/util/WeakHashMap;
      // 5cf: iload 7
      // 5d1: ldc2_w -7355464339102997134
      // 5d4: lload 2
      // 5d5: pop2
      // 5d6: pop2
      // 5d7: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 5da: ldc2_w -7350802317763763241
      // 5dd: lload 2
      // 5de: pop2
      // 5df: pop2
      // 5e0: invokestatic java/lang/System.currentTimeMillis ()J
      // 5e3: ldc2_w -7367408364873791763
      // 5e6: lload 2
      // 5e7: pop2
      // 5e8: pop2
      // 5e9: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 5ec: ldc2_w -7354163846668319820
      // 5ef: lload 2
      // 5f0: pop2
      // 5f1: pop2
      // 5f2: invokevirtual java/util/WeakHashMap.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 5f5: pop
      // 5f6: ldc2_w -7351291095248291173
      // 5f9: lload 2
      // 5fa: pop2
      // 5fb: pop2
      // 5fc: getfield org/rusherhack/client/impl/Module_BE0AEA.ѣ Ljava/util/Queue;
      // 5ff: iload 0
      // 600: invokedynamic run (I)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, org/rusherhack/client/impl/Module_BE0AEA.lambda$onUpdate$2 (I)V, ()V ]
      // 605: ldc2_w -7353191091406759211
      // 608: lload 2
      // 609: pop2
      // 60a: pop2
      // 60b: invokeinterface java/util/Queue.add (Ljava/lang/Object;)Z 2
      // 610: pop
      // 611: aload 1
      // 612: ldc2_w -7351291095248291173
      // 615: lload 2
      // 616: pop2
      // 617: pop2
      // 618: getfield org/rusherhack/client/impl/Module_BE0AEA.ѣ Ljava/util/Queue;
      // 61b: iload 11
      // 61d: invokedynamic run (I)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, org/rusherhack/client/impl/Module_BE0AEA.lambda$onUpdate$3 (I)V, ()V ]
      // 622: ldc2_w -7353191091406759211
      // 625: lload 2
      // 626: pop2
      // 627: pop2
      // 628: invokeinterface java/util/Queue.add (Ljava/lang/Object;)Z 2
      // 62d: pop
      // 62e: iload 10
      // 630: aload 4
      // 632: ifnonnull 68a
      // 635: ifeq 674
      // 638: goto 648
      // 63b: ldc2_w -7366798901981107829
      // 63e: lload 2
      // 63f: pop2
      // 640: pop2
      // 641: checkcast net/minecraft/class_151
      // 644: invokestatic org/rusherhack/client/impl/Module_BE0AEA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 647: athrow
      // 648: aload 1
      // 649: ldc2_w -7351291095248291173
      // 64c: lload 2
      // 64d: pop2
      // 64e: pop2
      // 64f: getfield org/rusherhack/client/impl/Module_BE0AEA.ѣ Ljava/util/Queue;
      // 652: iload 0
      // 653: invokedynamic run (I)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, org/rusherhack/client/impl/Module_BE0AEA.lambda$onUpdate$4 (I)V, ()V ]
      // 658: ldc2_w -7353191091406759211
      // 65b: lload 2
      // 65c: pop2
      // 65d: pop2
      // 65e: invokeinterface java/util/Queue.add (Ljava/lang/Object;)Z 2
      // 663: pop
      // 664: goto 674
      // 667: ldc2_w -7366798901981107829
      // 66a: lload 2
      // 66b: pop2
      // 66c: pop2
      // 66d: checkcast net/minecraft/class_151
      // 670: invokestatic org/rusherhack/client/impl/Module_BE0AEA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 673: athrow
      // 674: iload 6
      // 676: aload 9
      // 678: iload 5
      // 67a: iaload
      // 67b: isub
      // 67c: dup
      // 67d: istore 6
      // 67f: aload 9
      // 681: iload 5
      // 683: bipush 3
      // 684: bipush 4
      // 685: iand
      // 686: bipush 1
      // 687: dup
      // 688: pop2
      // 689: iastore
      // 68a: aload 4
      // 68c: ifnonnull 6ae
      // 68f: ifgt 6a3
      // 692: goto 6a2
      // 695: ldc2_w -7366798901981107829
      // 698: lload 2
      // 699: pop2
      // 69a: pop2
      // 69b: checkcast net/minecraft/class_151
      // 69e: invokestatic org/rusherhack/client/impl/Module_BE0AEA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6a1: athrow
      // 6a2: return
      // 6a3: bipush -1
      // 6a4: bipush 1
      // 6a5: dup
      // 6a6: pop2
      // 6a7: istore 0
      // 6a8: bipush 2
      // 6a9: bipush 5
      // 6aa: iand
      // 6ab: bipush 1
      // 6ac: dup
      // 6ad: pop2
      // 6ae: dup
      // 6af: istore 5
      // 6b1: aload 9
      // 6b3: arraylength
      // 6b4: if_icmpge 735
      // 6b7: aload 9
      // 6b9: iload 5
      // 6bb: iaload
      // 6bc: dup
      // 6bd: istore 8
      // 6bf: aload 4
      // 6c1: ifnonnull 732
      // 6c4: iload 6
      // 6c6: aload 4
      // 6c8: ifnonnull 73a
      // 6cb: goto 6db
      // 6ce: ldc2_w -7366798901981107829
      // 6d1: lload 2
      // 6d2: pop2
      // 6d3: pop2
      // 6d4: checkcast net/minecraft/class_151
      // 6d7: invokestatic org/rusherhack/client/impl/Module_BE0AEA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6da: athrow
      // 6db: if_icmplt 72d
      // 6de: goto 6ee
      // 6e1: ldc2_w -7366798901981107829
      // 6e4: lload 2
      // 6e5: pop2
      // 6e6: pop2
      // 6e7: checkcast net/minecraft/class_151
      // 6ea: invokestatic org/rusherhack/client/impl/Module_BE0AEA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6ed: athrow
      // 6ee: iload 5
      // 6f0: istore 0
      // 6f1: iload 8
      // 6f3: iload 6
      // 6f5: aload 4
      // 6f7: ifnonnull 725
      // 6fa: if_icmple 723
      // 6fd: goto 70d
      // 700: ldc2_w -7366798901981107829
      // 703: lload 2
      // 704: pop2
      // 705: pop2
      // 706: checkcast net/minecraft/class_151
      // 709: invokestatic org/rusherhack/client/impl/Module_BE0AEA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 70c: athrow
      // 70d: bipush 4
      // 70e: bipush 5
      // 70f: ixor
      // 710: dup
      // 711: dup
      // 712: pop2
      // 713: goto 727
      // 716: ldc2_w -7366798901981107829
      // 719: lload 2
      // 71a: pop2
      // 71b: pop2
      // 71c: checkcast net/minecraft/class_151
      // 71f: invokestatic org/rusherhack/client/impl/Module_BE0AEA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 722: athrow
      // 723: bipush 0
      // 724: bipush 1
      // 725: dup
      // 726: pop2
      // 727: istore 10
      // 729: iload 0
      // 72a: goto 736
      // 72d: iinc 5 1
      // 730: iload 5
      // 732: goto 6b1
      // 735: iload 0
      // 736: bipush -1
      // 737: bipush 1
      // 738: dup
      // 739: pop2
      // 73a: aload 4
      // 73c: ifnonnull 773
      // 73f: if_icmpeq 800
      // 742: goto 752
      // 745: ldc2_w -7366798901981107829
      // 748: lload 2
      // 749: pop2
      // 74a: pop2
      // 74b: checkcast net/minecraft/class_151
      // 74e: invokestatic org/rusherhack/client/impl/Module_BE0AEA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 751: athrow
      // 752: iload 0
      // 753: sipush 6222
      // 756: ldc2_w 2098682185468072185
      // 759: lload 2
      // 75a: lxor
      // 75b: invokedynamic p (IJ)I bsm=org/rusherhack/client/impl/Module_BE0AEA.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 760: bipush 1
      // 761: dup
      // 762: pop2
      // 763: goto 773
      // 766: ldc2_w -7366798901981107829
      // 769: lload 2
      // 76a: pop2
      // 76b: pop2
      // 76c: checkcast net/minecraft/class_151
      // 76f: invokestatic org/rusherhack/client/impl/Module_BE0AEA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 772: athrow
      // 773: iadd
      // 774: istore 5
      // 776: aload 1
      // 777: ldc2_w -7351291095248291173
      // 77a: lload 2
      // 77b: pop2
      // 77c: pop2
      // 77d: getfield org/rusherhack/client/impl/Module_BE0AEA.ѣ Ljava/util/Queue;
      // 780: iload 5
      // 782: invokedynamic run (I)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, org/rusherhack/client/impl/Module_BE0AEA.lambda$onUpdate$5 (I)V, ()V ]
      // 787: ldc2_w -7353191091406759211
      // 78a: lload 2
      // 78b: pop2
      // 78c: pop2
      // 78d: invokeinterface java/util/Queue.add (Ljava/lang/Object;)Z 2
      // 792: pop
      // 793: aload 1
      // 794: ldc2_w -7351291095248291173
      // 797: lload 2
      // 798: pop2
      // 799: pop2
      // 79a: getfield org/rusherhack/client/impl/Module_BE0AEA.ѣ Ljava/util/Queue;
      // 79d: iload 11
      // 79f: invokedynamic run (I)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, org/rusherhack/client/impl/Module_BE0AEA.lambda$onUpdate$6 (I)V, ()V ]
      // 7a4: ldc2_w -7353191091406759211
      // 7a7: lload 2
      // 7a8: pop2
      // 7a9: pop2
      // 7aa: invokeinterface java/util/Queue.add (Ljava/lang/Object;)Z 2
      // 7af: pop
      // 7b0: iload 10
      // 7b2: aload 4
      // 7b4: ifnonnull 7f6
      // 7b7: ifeq 800
      // 7ba: goto 7ca
      // 7bd: ldc2_w -7366798901981107829
      // 7c0: lload 2
      // 7c1: pop2
      // 7c2: pop2
      // 7c3: checkcast net/minecraft/class_151
      // 7c6: invokestatic org/rusherhack/client/impl/Module_BE0AEA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 7c9: athrow
      // 7ca: aload 1
      // 7cb: ldc2_w -7351291095248291173
      // 7ce: lload 2
      // 7cf: pop2
      // 7d0: pop2
      // 7d1: getfield org/rusherhack/client/impl/Module_BE0AEA.ѣ Ljava/util/Queue;
      // 7d4: iload 5
      // 7d6: invokedynamic run (I)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, org/rusherhack/client/impl/Module_BE0AEA.lambda$onUpdate$7 (I)V, ()V ]
      // 7db: ldc2_w -7353191091406759211
      // 7de: lload 2
      // 7df: pop2
      // 7e0: pop2
      // 7e1: invokeinterface java/util/Queue.add (Ljava/lang/Object;)Z 2
      // 7e6: goto 7f6
      // 7e9: ldc2_w -7366798901981107829
      // 7ec: lload 2
      // 7ed: pop2
      // 7ee: pop2
      // 7ef: checkcast net/minecraft/class_151
      // 7f2: invokestatic org/rusherhack/client/impl/Module_BE0AEA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 7f5: athrow
      // 7f6: pop
      // 7f7: return
      // 7f8: iinc 7 1
      // 7fb: iload 7
      // 7fd: goto 2f7
      // 800: return
   }

   @Override
   public String getMetadata() {
      long var1 = a ^ 28746462055304L;
      long var10001 = 2338058837098667044L;
      var10001 = 2339633987235915031L;
      Object var10000 = this.Ė.getValue();
      var10001 = 2337748098613565148L;
      return String.valueOf(var10000);
   }

   private boolean Ӥ(class_1799 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_BE0AEA.a J
      // 003: ldc2_w 63426931043380
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 5171972920121035293
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_9862F5.ƒ ()[I
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 0
      // 018: ldc2_w 5185086136261113375
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: invokevirtual net/minecraft/class_1799.method_7960 ()Z
      // 021: aload 4
      // 023: ifnonnull 09e
      // 026: ifne 08a
      // 029: goto 039
      // 02c: ldc2_w 5184950778787362748
      // 02f: lload 2
      // 030: pop2
      // 031: pop2
      // 032: checkcast net/minecraft/class_151
      // 035: invokestatic org/rusherhack/client/impl/Module_BE0AEA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 038: athrow
      // 039: aload 0
      // 03a: aload 4
      // 03c: ifnonnull 0a0
      // 03f: goto 04f
      // 042: ldc2_w 5184950778787362748
      // 045: lload 2
      // 046: pop2
      // 047: pop2
      // 048: checkcast net/minecraft/class_151
      // 04b: invokestatic org/rusherhack/client/impl/Module_BE0AEA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 04e: athrow
      // 04f: ldc2_w 5172473049919160427
      // 052: lload 2
      // 053: pop2
      // 054: pop2
      // 055: invokevirtual net/minecraft/class_1799.method_7947 ()I
      // 058: aload 1
      // 059: ldc2_w 5170417235340086977
      // 05c: lload 2
      // 05d: pop2
      // 05e: pop2
      // 05f: getfield org/rusherhack/client/impl/Module_BE0AEA.Ђ Lorg/rusherhack/core/setting/NumberSetting;
      // 062: ldc2_w 5171310213797102251
      // 065: lload 2
      // 066: pop2
      // 067: pop2
      // 068: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 06b: checkcast java/lang/Integer
      // 06e: ldc2_w 5174443629035239692
      // 071: lload 2
      // 072: pop2
      // 073: pop2
      // 074: invokevirtual java/lang/Integer.intValue ()I
      // 077: if_icmple 09f
      // 07a: goto 08a
      // 07d: ldc2_w 5184950778787362748
      // 080: lload 2
      // 081: pop2
      // 082: pop2
      // 083: checkcast net/minecraft/class_151
      // 086: invokestatic org/rusherhack/client/impl/Module_BE0AEA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 089: athrow
      // 08a: bipush 0
      // 08b: bipush 1
      // 08c: dup
      // 08d: pop2
      // 08e: goto 09e
      // 091: ldc2_w 5184950778787362748
      // 094: lload 2
      // 095: pop2
      // 096: pop2
      // 097: checkcast net/minecraft/class_151
      // 09a: invokestatic org/rusherhack/client/impl/Module_BE0AEA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 09d: athrow
      // 09e: ireturn
      // 09f: aload 0
      // 0a0: dup
      // 0a1: ldc2_w 5172966776501731102
      // 0a4: lload 2
      // 0a5: pop2
      // 0a6: pop2
      // 0a7: invokevirtual net/minecraft/class_1799.method_7909 ()Lnet/minecraft/class_1792;
      // 0aa: astore 5
      // 0ac: bipush 4
      // 0ad: bipush 5
      // 0ae: ixor
      // 0af: dup
      // 0b0: dup
      // 0b1: pop2
      // 0b2: istore 6
      // 0b4: ldc2_w 5173429630360135440
      // 0b7: lload 2
      // 0b8: pop2
      // 0b9: pop2
      // 0ba: invokevirtual net/minecraft/class_1799.method_7914 ()I
      // 0bd: aload 4
      // 0bf: ifnonnull 174
      // 0c2: aload 1
      // 0c3: ldc2_w 5170417235340086977
      // 0c6: lload 2
      // 0c7: pop2
      // 0c8: pop2
      // 0c9: getfield org/rusherhack/client/impl/Module_BE0AEA.Ђ Lorg/rusherhack/core/setting/NumberSetting;
      // 0cc: ldc2_w 5171310213797102251
      // 0cf: lload 2
      // 0d0: pop2
      // 0d1: pop2
      // 0d2: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0d5: checkcast java/lang/Integer
      // 0d8: ldc2_w 5174443629035239692
      // 0db: lload 2
      // 0dc: pop2
      // 0dd: pop2
      // 0de: invokevirtual java/lang/Integer.intValue ()I
      // 0e1: if_icmpge 14c
      // 0e4: goto 0f4
      // 0e7: ldc2_w 5184950778787362748
      // 0ea: lload 2
      // 0eb: pop2
      // 0ec: pop2
      // 0ed: checkcast net/minecraft/class_151
      // 0f0: invokestatic org/rusherhack/client/impl/Module_BE0AEA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0f3: athrow
      // 0f4: aload 0
      // 0f5: ldc2_w 5172473049919160427
      // 0f8: lload 2
      // 0f9: pop2
      // 0fa: pop2
      // 0fb: invokevirtual net/minecraft/class_1799.method_7947 ()I
      // 0fe: aload 0
      // 0ff: ldc2_w 5173429630360135440
      // 102: lload 2
      // 103: pop2
      // 104: pop2
      // 105: invokevirtual net/minecraft/class_1799.method_7914 ()I
      // 108: aload 4
      // 10a: ifnonnull 148
      // 10d: goto 11d
      // 110: ldc2_w 5184950778787362748
      // 113: lload 2
      // 114: pop2
      // 115: pop2
      // 116: checkcast net/minecraft/class_151
      // 119: invokestatic org/rusherhack/client/impl/Module_BE0AEA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 11c: athrow
      // 11d: if_icmpge 146
      // 120: goto 130
      // 123: ldc2_w 5184950778787362748
      // 126: lload 2
      // 127: pop2
      // 128: pop2
      // 129: checkcast net/minecraft/class_151
      // 12c: invokestatic org/rusherhack/client/impl/Module_BE0AEA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 12f: athrow
      // 130: bipush 4
      // 131: bipush 5
      // 132: ixor
      // 133: dup
      // 134: dup
      // 135: pop2
      // 136: goto 14a
      // 139: ldc2_w 5184950778787362748
      // 13c: lload 2
      // 13d: pop2
      // 13e: pop2
      // 13f: checkcast net/minecraft/class_151
      // 142: invokestatic org/rusherhack/client/impl/Module_BE0AEA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 145: athrow
      // 146: bipush 0
      // 147: bipush 1
      // 148: dup
      // 149: pop2
      // 14a: istore 6
      // 14c: aload 1
      // 14d: ldc2_w 5171455784571530288
      // 150: lload 2
      // 151: pop2
      // 152: pop2
      // 153: getfield org/rusherhack/client/impl/Module_BE0AEA.ӵ Lorg/rusherhack/core/setting/EnumSetting;
      // 156: ldc2_w 5171310213797102251
      // 159: lload 2
      // 15a: pop2
      // 15b: pop2
      // 15c: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 15f: checkcast org/rusherhack/client/impl/Enum_22F798
      // 162: ldc2_w 5185481888224193754
      // 165: lload 2
      // 166: pop2
      // 167: pop2
      // 168: getstatic org/rusherhack/client/impl/Enum_22F798.WHITELIST Lorg/rusherhack/client/impl/Enum_22F798;
      // 16b: ldc2_w 5185305475842172082
      // 16e: lload 2
      // 16f: pop2
      // 170: pop2
      // 171: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 174: aload 4
      // 176: ifnonnull 201
      // 179: ifeq 1c9
      // 17c: goto 18c
      // 17f: ldc2_w 5184950778787362748
      // 182: lload 2
      // 183: pop2
      // 184: pop2
      // 185: checkcast net/minecraft/class_151
      // 188: invokestatic org/rusherhack/client/impl/Module_BE0AEA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 18b: athrow
      // 18c: aload 1
      // 18d: ldc2_w 5172158012311285494
      // 190: lload 2
      // 191: pop2
      // 192: pop2
      // 193: getfield org/rusherhack/client/impl/Module_BE0AEA.ͺ Lorg/rusherhack/core/setting/ListSetting;
      // 196: aload 5
      // 198: ldc2_w 5172228545721222351
      // 19b: lload 2
      // 19c: pop2
      // 19d: pop2
      // 19e: invokevirtual org/rusherhack/core/setting/ListSetting.contains (Ljava/lang/Object;)Z
      // 1a1: aload 4
      // 1a3: ifnonnull 258
      // 1a6: goto 1b6
      // 1a9: ldc2_w 5184950778787362748
      // 1ac: lload 2
      // 1ad: pop2
      // 1ae: pop2
      // 1af: checkcast net/minecraft/class_151
      // 1b2: invokestatic org/rusherhack/client/impl/Module_BE0AEA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1b5: athrow
      // 1b6: ifne 256
      // 1b9: goto 1c9
      // 1bc: ldc2_w 5184950778787362748
      // 1bf: lload 2
      // 1c0: pop2
      // 1c1: pop2
      // 1c2: checkcast net/minecraft/class_151
      // 1c5: invokestatic org/rusherhack/client/impl/Module_BE0AEA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1c8: athrow
      // 1c9: aload 1
      // 1ca: ldc2_w 5171455784571530288
      // 1cd: lload 2
      // 1ce: pop2
      // 1cf: pop2
      // 1d0: getfield org/rusherhack/client/impl/Module_BE0AEA.ӵ Lorg/rusherhack/core/setting/EnumSetting;
      // 1d3: ldc2_w 5171310213797102251
      // 1d6: lload 2
      // 1d7: pop2
      // 1d8: pop2
      // 1d9: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1dc: checkcast org/rusherhack/client/impl/Enum_22F798
      // 1df: ldc2_w 5172787839711977533
      // 1e2: lload 2
      // 1e3: pop2
      // 1e4: pop2
      // 1e5: getstatic org/rusherhack/client/impl/Enum_22F798.BLACKLIST Lorg/rusherhack/client/impl/Enum_22F798;
      // 1e8: ldc2_w 5185305475842172082
      // 1eb: lload 2
      // 1ec: pop2
      // 1ed: pop2
      // 1ee: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 1f1: goto 201
      // 1f4: ldc2_w 5184950778787362748
      // 1f7: lload 2
      // 1f8: pop2
      // 1f9: pop2
      // 1fa: checkcast net/minecraft/class_151
      // 1fd: invokestatic org/rusherhack/client/impl/Module_BE0AEA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 200: athrow
      // 201: aload 4
      // 203: ifnonnull 288
      // 206: ifeq 284
      // 209: goto 219
      // 20c: ldc2_w 5184950778787362748
      // 20f: lload 2
      // 210: pop2
      // 211: pop2
      // 212: checkcast net/minecraft/class_151
      // 215: invokestatic org/rusherhack/client/impl/Module_BE0AEA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 218: athrow
      // 219: aload 1
      // 21a: ldc2_w 5174408363395231909
      // 21d: lload 2
      // 21e: pop2
      // 21f: pop2
      // 220: getfield org/rusherhack/client/impl/Module_BE0AEA.ȿ Lorg/rusherhack/core/setting/ListSetting;
      // 223: aload 5
      // 225: ldc2_w 5172228545721222351
      // 228: lload 2
      // 229: pop2
      // 22a: pop2
      // 22b: invokevirtual org/rusherhack/core/setting/ListSetting.contains (Ljava/lang/Object;)Z
      // 22e: aload 4
      // 230: ifnonnull 288
      // 233: goto 243
      // 236: ldc2_w 5184950778787362748
      // 239: lload 2
      // 23a: pop2
      // 23b: pop2
      // 23c: checkcast net/minecraft/class_151
      // 23f: invokestatic org/rusherhack/client/impl/Module_BE0AEA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 242: athrow
      // 243: ifne 284
      // 246: goto 256
      // 249: ldc2_w 5184950778787362748
      // 24c: lload 2
      // 24d: pop2
      // 24e: pop2
      // 24f: checkcast net/minecraft/class_151
      // 252: invokestatic org/rusherhack/client/impl/Module_BE0AEA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 255: athrow
      // 256: iload 6
      // 258: aload 4
      // 25a: ifnonnull 288
      // 25d: ifeq 284
      // 260: goto 270
      // 263: ldc2_w 5184950778787362748
      // 266: lload 2
      // 267: pop2
      // 268: pop2
      // 269: checkcast net/minecraft/class_151
      // 26c: invokestatic org/rusherhack/client/impl/Module_BE0AEA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 26f: athrow
      // 270: bipush 3
      // 271: bipush 5
      // 272: iand
      // 273: dup
      // 274: dup
      // 275: pop2
      // 276: ireturn
      // 277: ldc2_w 5184950778787362748
      // 27a: lload 2
      // 27b: pop2
      // 27c: pop2
      // 27d: checkcast net/minecraft/class_151
      // 280: invokestatic org/rusherhack/client/impl/Module_BE0AEA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 283: athrow
      // 284: bipush 0
      // 285: bipush 1
      // 286: dup
      // 287: pop2
      // 288: ireturn
   }

   static {
      b();
      long var16 = a ^ 75641053433793L;
      Cipher var18;
      Cipher var10000 = var18 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var16 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var19 = 1; var19 < 8; var19++) {
         var10003[var19] = (byte)((int)(var16 << var19 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var25 = new String[14];
      int var23 = 0;
      String var22 = "\u00934\u0088\u0092ËA5ÅFãê(ÇÐ!Ð\u0018\u0006-Æë§Â\u009eýäe\u0011yS~æ\u001e\u008e 1â\u0088\bµ\u009c §|ïï³Ã_ ¸ÓTs½\u009cNá`r>\u000f\u00ad`x\fbáNOÊé\u0091Ê\u0018åG\u008f°5\u0084]¥D\u0006ð\u0010\u0097ë\u0084\u008fö5Û\u0010\u0089\u0018»E\u0018~\u009a\u0087\u0095U\u000f«\u009c\u00adé<\u0081\u009eóØ=\u008b®ûÐ\u001anC\u0081\u0010LQ\u000b±XÃ\u009dk~\u0098ø²\t©õu EErÙ+Ú\u0098×{Oå\\\u0091\u009f¨>zk<wdH&\u008ce\u008ax.\u007f>çÖPè\u008cß\u0087Â-±Ê8éií£Ý>ØR2\u009f¤54¼\u00142\u0011DÜ¶^½ºÇAÜè 5\u0012 :ÜYÕ\u007f\u001aE{\u0007Ï0x¸Õõ\u0013ªE~}r#£\u0096\u0016\u001e~¶\"éÌ\u0089¼²ê\u0004 ªú\u009c\u0010\u0089NÑ^Gú\u0081Õ±t\u0086Góæ\u0089n\u0010\u0081Z\u009d,Ðª.ÎKM\u000b1\u0012ÀJ\u001d ê(\u0094¬EÛ{sºúð¹\u0093Àä¯ó?ï\u0083P?VÈ6î¬±4®ãu Ànó5à\u0086¢=\u001a1)|WcÑ\u0089]¨ëÀ6ð×Ü\u0011¥\bGºk0§";
      int var24 = "\u00934\u0088\u0092ËA5ÅFãê(ÇÐ!Ð\u0018\u0006-Æë§Â\u009eýäe\u0011yS~æ\u001e\u008e 1â\u0088\bµ\u009c §|ïï³Ã_ ¸ÓTs½\u009cNá`r>\u000f\u00ad`x\fbáNOÊé\u0091Ê\u0018åG\u008f°5\u0084]¥D\u0006ð\u0010\u0097ë\u0084\u008fö5Û\u0010\u0089\u0018»E\u0018~\u009a\u0087\u0095U\u000f«\u009c\u00adé<\u0081\u009eóØ=\u008b®ûÐ\u001anC\u0081\u0010LQ\u000b±XÃ\u009dk~\u0098ø²\t©õu EErÙ+Ú\u0098×{Oå\\\u0091\u009f¨>zk<wdH&\u008ce\u008ax.\u007f>çÖPè\u008cß\u0087Â-±Ê8éií£Ý>ØR2\u009f¤54¼\u00142\u0011DÜ¶^½ºÇAÜè 5\u0012 :ÜYÕ\u007f\u001aE{\u0007Ï0x¸Õõ\u0013ªE~}r#£\u0096\u0016\u001e~¶\"éÌ\u0089¼²ê\u0004 ªú\u009c\u0010\u0089NÑ^Gú\u0081Õ±t\u0086Góæ\u0089n\u0010\u0081Z\u009d,Ðª.ÎKM\u000b1\u0012ÀJ\u001d ê(\u0094¬EÛ{sºúð¹\u0093Àä¯ó?ï\u0083P?VÈ6î¬±4®ãu Ànó5à\u0086¢=\u001a1)|WcÑ\u0089]¨ëÀ6ð×Ü\u0011¥\bGºk0§"
         .length();
      char var21 = 16;
      int var29 = -1;

      label64:
      while (true) {
         String var30 = var22.substring(++var29, var29 + var21);
         int var10001 = -1;

         while (true) {
            byte[] var26 = var18.doFinal(var30.getBytes("ISO-8859-1"));
            String var43 = a(var26).intern();
            switch (var10001) {
               case 0:
                  var25[var23++] = var43;
                  if ((var29 += var21) >= var24) {
                     b = var25;
                     c = new String[14];
                     i = new HashMap(13);
                     Cipher var5;
                     var10000 = var5 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var16 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var6 = 1; var6 < 8; var6++) {
                        var10003[var6] = (byte)((int)(var16 << var6 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var11 = new long[16];
                     int var8 = 0;
                     String var9 = ",´ýÆþLõ\u008d±\u008ctÄu¯ \u0017êÙ¡,\u0016Ñ/úu×¼\u0007ïÑ\u0015Ïg÷½\u0019º\u008fÆ\u0099%ºå kJ÷\f¼Åf\u0093U\u000e\u0086r\u0013¾\u0094\u0012ÐÐG³¡®\u00adÉ\u0017O¬Â&RÍ)¦õI(w\u0095Ç\u000f\\××6\u0099\u0011/'\u0012É\u008dO~&9\u0092\u008c\r\u008aØG\u000eÁ\u0098+Í\u008aç";
                     int var10 = ",´ýÆþLõ\u008d±\u008ctÄu¯ \u0017êÙ¡,\u0016Ñ/úu×¼\u0007ïÑ\u0015Ïg÷½\u0019º\u008fÆ\u0099%ºå kJ÷\f¼Åf\u0093U\u000e\u0086r\u0013¾\u0094\u0012ÐÐG³¡®\u00adÉ\u0017O¬Â&RÍ)¦õI(w\u0095Ç\u000f\\××6\u0099\u0011/'\u0012É\u008dO~&9\u0092\u008c\r\u008aØG\u000eÁ\u0098+Í\u008aç"
                        .length();
                     byte var7 = 0;

                     label46:
                     while (true) {
                        var10001 = var7;
                        var7 += 8;
                        byte[] var12 = var9.substring(var10001, var7).getBytes("ISO-8859-1");
                        long[] var33 = var11;
                        var10001 = var8++;
                        long var47 = ((long)var12[0] & 255L) << 56
                           | ((long)var12[1] & 255L) << 48
                           | ((long)var12[2] & 255L) << 40
                           | ((long)var12[3] & 255L) << 32
                           | ((long)var12[4] & 255L) << 24
                           | ((long)var12[5] & 255L) << 16
                           | ((long)var12[6] & 255L) << 8
                           | (long)var12[7] & 255L;
                        byte var52 = -1;

                        while (true) {
                           long var13 = var47;
                           byte[] var15 = var5.doFinal(
                              new byte[]{
                                 (byte)((int)(var13 >>> 56)),
                                 (byte)((int)(var13 >>> 48)),
                                 (byte)((int)(var13 >>> 40)),
                                 (byte)((int)(var13 >>> 32)),
                                 (byte)((int)(var13 >>> 24)),
                                 (byte)((int)(var13 >>> 16)),
                                 (byte)((int)(var13 >>> 8)),
                                 (byte)((int)var13)
                              }
                           );
                           long var55 = ((long)var15[0] & 255L) << 56
                              | ((long)var15[1] & 255L) << 48
                              | ((long)var15[2] & 255L) << 40
                              | ((long)var15[3] & 255L) << 32
                              | ((long)var15[4] & 255L) << 24
                              | ((long)var15[5] & 255L) << 16
                              | ((long)var15[6] & 255L) << 8
                              | (long)var15[7] & 255L;
                           switch (var52) {
                              case 0:
                                 var33[var10001] = var55;
                                 if (var7 >= var10) {
                                    f = var11;
                                    g = new Integer[16];
                                    Cipher var0;
                                    var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                                    var10002 = SecretKeyFactory.getInstance("DES");
                                    var10003 = new byte[]{(byte)((int)(var16 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                                    for (int var1 = 1; var1 < 8; var1++) {
                                       var10003[var1] = (byte)((int)(var16 << var1 * 8 >>> 56));
                                    }

                                    var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                                    long var2 = 1641084040245592140L;
                                    byte[] var4 = var0.doFinal(
                                       new byte[]{
                                          (byte)((int)(var2 >>> 56)),
                                          (byte)((int)(var2 >>> 48)),
                                          (byte)((int)(var2 >>> 40)),
                                          (byte)((int)(var2 >>> 32)),
                                          (byte)((int)(var2 >>> 24)),
                                          (byte)((int)(var2 >>> 16)),
                                          (byte)((int)(var2 >>> 8)),
                                          (byte)((int)var2)
                                       }
                                    );
                                    long var50 = ((long)var4[0] & 255L) << 56
                                       | ((long)var4[1] & 255L) << 48
                                       | ((long)var4[2] & 255L) << 40
                                       | ((long)var4[3] & 255L) << 32
                                       | ((long)var4[4] & 255L) << 24
                                       | ((long)var4[5] & 255L) << 16
                                       | ((long)var4[6] & 255L) << 8
                                       | (long)var4[7] & 255L;
                                    byte var41 = -1;
                                    j = var50;
                                    return;
                                 }
                                 break;
                              default:
                                 var33[var10001] = var55;
                                 if (var7 < var10) {
                                    continue label46;
                                 }

                                 var9 = "¢Àº\u008a\u0096\\)·£^À\u0084\u0092Åk\u007f";
                                 var10 = "¢Àº\u008a\u0096\\)·£^À\u0084\u0092Åk\u007f".length();
                                 var7 = 0;
                           }

                           byte var40 = var7;
                           var7 += 8;
                           var12 = var9.substring(var40, var7).getBytes("ISO-8859-1");
                           var33 = var11;
                           var10001 = var8++;
                           var47 = ((long)var12[0] & 255L) << 56
                              | ((long)var12[1] & 255L) << 48
                              | ((long)var12[2] & 255L) << 40
                              | ((long)var12[3] & 255L) << 32
                              | ((long)var12[4] & 255L) << 24
                              | ((long)var12[5] & 255L) << 16
                              | ((long)var12[6] & 255L) << 8
                              | (long)var12[7] & 255L;
                           var52 = 0;
                        }
                     }
                  }

                  var21 = var22.charAt(var29);
                  break;
               default:
                  var25[var23++] = var43;
                  if ((var29 += var21) < var24) {
                     var21 = var22.charAt(var29);
                     continue label64;
                  }

                  var22 = "4pÙ¢+ÿ4\u0089²\u000f\u0017w\u0007~Ëø5\u009eßÑýè\u0096Ð\u0018UÙú\u0016yX¼\u008a¦p \u0002B¡\u0005Ð.O×_\u0006\u000eþ@";
                  var24 = "4pÙ¢+ÿ4\u0089²\u000f\u0017w\u0007~Ëø5\u009eßÑýè\u0096Ð\u0018UÙú\u0016yX¼\u008a¦p \u0002B¡\u0005Ð.O×_\u0006\u000eþ@".length();
                  var21 = 24;
                  var29 = -1;
            }

            var30 = var22.substring(++var29, var29 + var21);
            var10001 = 0;
         }
      }
   }

   private static class_151 a(class_151 var0) {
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
            char var6 = (char)((char)(var5 & 31) << 6);
            byte var8 = var0[++var4];
            var6 = (char)(var6 | (char)(var8 & 63));
            var3[var1++] = var6;
         } else if (var4 < var2 - 2) {
            char var12 = (char)((char)(var5 & 15) << '\f');
            byte var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63) << 6);
            var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63));
            var3[var1++] = var12;
         }
      }

      return new String(var3, 0, var1);
   }

   private static String c(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 9942;
      if (c[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])e.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               e.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/Module_BE0AEA", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = b[var5].getBytes("ISO-8859-1");
         c[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return c[var5];
   }

   private static Object c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = c(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/Module_BE0AEA" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 20822;
      if (g[var3] == null) {
         byte[] var4 = new byte[]{
            (byte)((int)(var1 >>> 56)),
            (byte)((int)(var1 >>> 48)),
            (byte)((int)(var1 >>> 40)),
            (byte)((int)(var1 >>> 32)),
            (byte)((int)(var1 >>> 24)),
            (byte)((int)(var1 >>> 16)),
            (byte)((int)(var1 >>> 8)),
            (byte)((int)var1)
         };
         long var5 = f[var3];
         byte[] var7 = new byte[]{
            (byte)((int)(var5 >>> 56)),
            (byte)((int)(var5 >>> 48)),
            (byte)((int)(var5 >>> 40)),
            (byte)((int)(var5 >>> 32)),
            (byte)((int)(var5 >>> 24)),
            (byte)((int)(var5 >>> 16)),
            (byte)((int)(var5 >>> 8)),
            (byte)((int)var5)
         };
         Long var8 = Thread.currentThread().threadId();
         Object[] var9 = (Object[])i.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               i.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("org/rusherhack/client/impl/Module_BE0AEA", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         g[var3] = var15;
      }

      return g[var3];
   }

   private static int d(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = d(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/Module_BE0AEA" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int C(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (l[var4] != null) {
         return var4;
      } else {
         Object var5 = k[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 39;
               case 1 -> 12;
               case 2 -> 56;
               case 3 -> 33;
               case 4 -> 63;
               case 5 -> 11;
               case 6 -> 58;
               case 7 -> 38;
               case 8 -> 36;
               case 9 -> 17;
               case 10 -> 49;
               case 11 -> 16;
               case 12 -> 45;
               case 13 -> 6;
               case 14 -> 44;
               case 15 -> 51;
               case 16 -> 40;
               case 17 -> 42;
               case 18 -> 22;
               case 19 -> 3;
               case 20 -> 18;
               case 21 -> 23;
               case 22 -> 62;
               case 23 -> 8;
               case 24 -> 10;
               case 25 -> 55;
               case 26 -> 15;
               case 27 -> 19;
               case 28 -> 53;
               case 29 -> 20;
               case 30 -> 5;
               case 31 -> 34;
               case 32 -> 2;
               case 33 -> 61;
               case 34 -> 32;
               case 35 -> 29;
               case 36 -> 4;
               case 37 -> 59;
               case 38 -> 30;
               case 39 -> 7;
               case 40 -> 60;
               case 41 -> 48;
               case 42 -> 52;
               case 43 -> 46;
               case 44 -> 54;
               case 45 -> 24;
               case 46 -> 21;
               case 47 -> 50;
               case 48 -> 25;
               case 49 -> 43;
               case 50 -> 31;
               case 51 -> 26;
               case 52 -> 1;
               case 53 -> 57;
               case 54 -> 14;
               case 55 -> 27;
               case 56 -> 35;
               case 57 -> 9;
               case 58 -> 47;
               case 59 -> 41;
               case 60 -> 28;
               case 61 -> 0;
               case 62 -> 37;
               default -> 13;
            };
            int[] var7 = new int[6];

            for (int var8 = 0; var8 < 6; var8++) {
               int var9 = 7 * (5 - var8);
               int var10 = (int)(var0 >>> var9 & 127L);
               var10 -= var6;
               if (var10 < 0) {
                  var10 += 128;
               }

               var7[var8] = var10;
            }

            char[] var13 = ((String)var5).toCharArray();

            for (int var14 = 0; var14 < var13.length; var14++) {
               int var16 = var7[var14 % var7.length];
               if (var16 == 0) {
                  break;
               }

               var13[var14] = (char)(var13[var14] ^ var16);
            }

            l[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      k[0] = "bOUJ\u0010J~UW\u0016\n^nV\u001c\u0007\u000eVhSFJ\u0003Od\u0013G\u0010\u000bS~\u0013{\n\u0014ZcI]\u0016\u001bjyT^\u0017";
      k[1] = int.class;
      l[1] = "java/lang/Integer";
      k[2] = boolean.class;
      l[2] = "java/lang/Boolean";
      k[3] = void.class;
      l[3] = "java/lang/Void";
      k[4] = "\u0005Sh$7}\u0019Ijx-i\tJ!i*z\u000f\u000f|o1|\u0003Oh$\u0016m\u001eUfd\"";
      k[5] = "Or34w2D}\"{\u0016<Ov&!";
      k[6] = "&8:SX\n:\"8\u000fB\u001e*!s\u001eF\u0016,$)SC\u00129&sв";
      k[7] = "N4\u000bC\rQR.\t\u001f\u0017EB-B\u000e\u0010VDh\u001f\b\u000bPH(\u000bC:JT+?\b\u000bPH(\u000b";
      k[8] = "HU\"\u0013B}TO OXiDLk^\\aBI1\u0013YeWKkÈ";
      k[9] = ")c\u001a\n\u0017[5y\u0018V\rO%zSG\n\\#?\u000eA\u0011Z/\u007f\u001a\n'A)}\u0018E\u000b}#e\tM\u000bI";
      k[10] = "o\u001a\u0000;,\u0004q\u0012\u001atS\u0004`\u000e\u0013";
      k[11] = "X}QW\u001bXSr@\u0018|ZFy@SG";
      k[12] = "\u0013>~`9\u0005\u0013>i<5\n\tui\"5\u001f\u000e\u0004;ymU";
      k[13] = "Qb\u001e\u0019;_Qb\tE7PK)\t[7ELXY\u0006f";
      k[14] = "Om\u001bb\u001c\u0007Om\f>\u0010\bU&\f \u0010\u001dRWXxG";
      k[15] = "~'d\u0011\r5~'sM\u0001:dlsS\u0001/c\u001d!\bRo";
      k[16] = "|{s\u0012*o|{dN&`f0dP&uaA6\u000bt3";
      k[17] = "1K}\u001b\u0005w-Q\u007fG\u001fc=R4V\u0018p;\u0017iP\u0003v7W}\u001b9w3[\u007fG$g*Ms[\u0010";
      k[18] = "%utc\u0010'.ze,|$ xgcP";
      k[19] = "c\u0001\u00143S1\u007f\u001b\u0016oI%o\u0018]~M-i\u001d\u00073H)|\u001f]ư";
      k[20] = "'>";
      k[21] = ".VR\rq1.VEQ}>4\u001dEO}+3l\u0012\u0010+";
      k[22] = "-(iGZS3 s\b#C&\"WG\u0007N\n(o";
      k[23] = "L?5\u0010!/P%7L;;@&|]<(Fc'J:6Pc\u0006W>?Q";
      k[24] = "4J\u0001y\\\u001f?E\u00106!\n-_\u0012u";
      k[25] = long.class;
      l[25] = "java/lang/Long";
      k[26] = "Kwf?\u000b^Kwqc\u0007QQ<q}\u0007DVM#$W";
      k[27] = "3-o\u0015q\u0019/7mIk\r?4&Xo\u000591|\u0015b\u001c5q}Oj\u0000/qXWb\u00159-]Oj\u0000/";
      k[28] = "r\np$FMn\u0010rx\\Y~\u00139iXQx\u0016c$UHtVb~]TnVxh^]~\fd$dT|\u0001rx}Vm\rc";
      k[29] = "\u0011X\u0000\u007f`A\u001aW\u00110\u001cX\u0015W\u0017|\"H";
      k[30] = "t\u0002\u001bZdE\u007f\r\n\u0015\u0006Fp\u0004";
      k[31] = "Fj{BL\u000bZpy\u001eV\u001fJs2\u000fR\u0017LvhB_\u000e@6[\u0000Q\u001cHto";
      k[32] = "W>C\u0011\u000b\u000fW>TM\u0007\u0000MuTS\u0007\u0015J\u0004\u0005\tSU";
      k[33] = "N5k\u0016 \tR/iJ:\u001dB,\"[>\u0015D)x\u00163\fHiiN7\u0012U4\"V7\bV(~S|9W\"bL\u0002\u001dB,iL";
      k[34] = "`5U\b\u0017^`5BT\u001bQz~BJ\u001bD}\u000f\u0013\u0013C\u0001";
      k[35] = "lRj\bc)pHhTy=`K#E~.f\u000ehPt2w\u000ey_a9-e{C\u007f(@AcEt0oAoJt";
      k[36] = "H\rB\u0003t\u0013T\u0017@_n\u0007D\u0014\u000bNj\u000fB\u0011Q\u0003g\u0016NQCHg\u0012R\r@\u0003k\tC\nIH(+H\u001bPAc%F\u000b@Ji\u0014^";
      k[37] = "9>\u0016$i8%$\u0014xs,5'_iw$3\"\u0005$r & _ñ";
      k[38] = "jlo~+\u001dvvm\"1\tfu&35\u0001`p|~0\u0005ur&Ȍ";
      k[39] = "R?\b ~pL7\u0012o\u0019q],\u001f5?w";
      k[40] = ".\u0005V\fi^2\u001fTPsJ\"\u001c\u001fAwB$\u0019E\fф";
      k[41] = "\u0019p\u0013\n0:\u0005j\u0011V*.\u0015iZG-=\u0013,\u0007A6;\u001fl\u0013\n\u000e&\u0005v'A6;\u001fl\u0013";
      k[42] = "9Jt2fZ%Pvn|N5S=\u007fxF3Vg2u_?\u0016pszI?_=Vg@8{|rrF1Ma}`F9V";
      k[43] = "1d\u000e\r\u0001N-~\fQ\u001bZ=}G@\u001cI;8\u001aF\u0001R?z\u0000Y\u0016\u0015\u0017E\fQ\u001aZ2\u007f\u0013B\u0011W;";
      k[44] = "\u0011&v%wZ\r<tymN\u001d??hiF\u001b:e%lB\u000e8?ƕ";
      k[45] = "b\\Q7_\u001db\\FkS\u0012x\u0017FuS\u0007\u007ff\u0014.\u000bF";
      k[46] = "urm)U\u0013kzwf7\u000flg";
      k[47] = "m\u000b+P\u0005rm\u000b<\f\t}w@<\u0012\thp1nFX)";
      k[48] = "}5~DvCa/|\u0018lWq,7\th_w)mDeF{i\u007f\u000feBg5|DiYv2u\u000f*{}#l\u0006a";
      k[49] = "A=Zv4/h\u0004Fl6sr\u0010Vo}bu\u0003P* dn\u0005\\j4/I\u0014Ap:o}J";
      k[50] = "|c\u0002Ty\f|c\u0015\bu\u0003f(\u0015\u0016u\u0016aYDH ]";
      k[51] = "A\u0011CxFG]\u000bA$\\SM\b\n5[@KMM8@W\\\u0005E5QA\u0000*v3RW\\\u0006J5QSL\u000fA";
      k[52] = "#>6\u0017X\t#>!KT\u00069u!UT\u0013>\u0004p\u000b\u0001V";
      k[53] = "r\u000b0v\u001a$n\u00112*\u00000~\u0012y;\u00048x\u0017#v\u0001<m\u0015y*\r?y\u001c%vȅ";
      k[54] = "J|G\u001b\u0010WAsVTmORt_\u001d";
      k[55] = "UvhT!@Ilj\b;TYo!\u0019?\\_j{T2ES*l\u0015=SSc!9<[\\mh\u000f!TNm`\u0014";
      k[56] = "\u0018\u00151\t]#\u001dZ\u0001\u0001\u001f/";
      k[57] = "\u001fDR\u0003$c\u0003^P_>w\u0013]\u001bN:\u007f\u0015XA\u0003?{\u0000Z\u001bʭ";
      k[58] = "g\u000b\fDb\n{\u0011\u000e\u0018x\u001ek\u0012E\t|\u0016m\u0017\u001fDq\u000faW\u001e\u0003>:d\u001c\u0006\u000f~\u000bJ\u0018\u0018\u000f";
      k[59] = "4\u001fiE@\u001e*\u0017s\n\b\u001e0\u001dkM\u0001\u0005p<pK\u0002\u000e?\u0010LQ\u001e\u001b2\u0017zV";
      k[60] = "wxL}PQsqQi;Nt|10\u0003C dKk\n^\"\u0000\r4Y\u0018}zV=D\u001a\u0019";
      k[61] = "\u0012ZW\"\u0007n\u0011T\u0015?y\u007fDB\u001a*>o-\u001f[,\u0018|\u001dJ]%\u001a\u0001\u0012ZW\"\u0007n\u0011T\u0015?y";
      k[62] = "\u0016q0\u0011t?\u000f&\"Q\u001b\n)\u0005\u0006 GA\u0016q0\u0011t?\u000f&\"Q";
      k[63] = "s=\u0017\u0010z\u0010q$\u0006\bCȋ\u000b>\u0004R$[a9\u001f\u001e{+";
      k[64] = "I\u001f\\=\u001c^N_B-r\b\u001e\u001ex+\u0016\u001a\u001eb\u001az\u0010^\u0017\u0018As\r\\s";
      k[65] = "\r6d\u0005\u00143\u0019mr],6\t/y\u0007@\u0004[m Y,jX8x\u001d\u001c?^1z`Fn\\\"v]R/\\i\u0019";
      k[66] = "V`f\u0014\u0010GU,a\u001a)ӛjc<WGW\u000foh\u0002I";
      k[67] = "M\u0007K\u0010gGN\u0016A@\u001c\u0011E\u000bv\u0017w\u001dE\u000b.\u0018\u007f\u0017BJP\u0000q\u001fHw";
      k[68] = "NM\u00115 MQL\u00069E\u000f_D\u0004K8ICPSu\u007fLKPhq&\bSL\u0005*(\u0019\u0002-";
      k[69] = "q\u0018\u000fGgo$\tLV\u0006:}\r\u0011Go6D\u0003\u0011WkP#\b\u0010G>(\u007f\u0005\u0019E\u0006";
      k[70] = "[OS;\u0017\u001d\u001f[R,*\u0018XKD4V\u001e^&D?\u0016\u0002\u001d\u001dC`\u0014G$";
      k[71] = "\u0019Y[\u007f\\\u0004\u001f\u0003\u00066<\u0014\u0007Q_+kJX\u0007\u0007GB\u001e\f_P#X\u001bW\u0003";
      k[72] = "2\u000409z\u000e4X\u000f-'\r?ZT\"$\u0010T\u00003-\"\u0011dU5$ lm[j+{\u00141Vc)CV7Dn'.\r9U?F";
      k[73] = "D\u0012j\n\u00030PSjAlhCS2\u001c\u0000Z\u0011\u0011mDl=I\u00100\u0019]7TC9{";
      k[74] = "VRT-\u0001EHTUisƻ:Y\u001c+B\u0011UH@,\u0016!";
      k[75] = "r\u001e\u0006< %v\u0010E`Gfx\u000fwd!vx\u0017X`+\u001d,\u0011Y`\u007fep\u001cPbG'v\u000e]l*|x\u001f\f\r";
      k[76] = "L\u0013Uv\u0014\u001cO_Rx-̏pVD>S\u0011M\u0014LcO";
      k[77] = "\u001e::U5S\\2gIY\u0005\u0002.|B8\b\u001eH<\u0013;W\u00012g\u001a&UeqbN4V\u001d-oG6n";
      k[78] = "\u0004)^N|:\u0000 CZ\u00172\u0017-#\u0003/(S5YX&5QQ\u001f\u0007us\u000e+D\u000ehqjm\u001b]..\u00106\u0012@,J";
      k[79] = "i\u0001\f9\u001ehv\u0004\u0002i|du\u001b\u00025\u0010V(\\Rc|\u007f|\r\u00019\u0018eyV]R";
      k[80] = "$f9'qg<4';\u0013d'm,\u001czd=fC\"m=~3z{tz<\u000b";
      k[81] = "5!8\u0019e+5|x\u00043Eȩ\u00189@j;=#i\u001fp;e\u00189@j;=#i\u001fp;e\u0018";
      k[82] = "\u0011QF%\nd\u0016_L3feU,C \u001au.XD=\u000b<V\u0004I4\t\u0004";
      k[83] = "S\u0017\u000b\u001bRp\fJ\u0012\u0000kh]E\r\u001f3}GU\u0003\bk-\u0000E\u000f\u0019[x\u0006L\rdRvYCV\u001c\u000e{PAn";
      k[84] = "SqgmZ\u0007P=`ccѬo$9d\t\u0002\u001f>{m\u001c";
      k[85] = "DS\n44u\u0011BI%U4FE\r4\u0012$/\u0018\u0012<8rWD\u001f5:JDS\n44u\u0011BI%U";
      k[86] = "4\u0016>5Y\r2L)hH|`\\-)D\u0007\r\u0015.7UDuI#>W|";
      k[87] = "8\u0011,\u0000~c;]+\u000eGԈ\u0004\u0011~\u000fzs{N(\u0003*";
      k[88] = "L\u0017\"^bsJM\u007f\u0017\u0002cR\u001f&\nU=\tB}f|iY\u0011)\u0002fl\u0002M";
      k[89] = "7l\u00019My4 \u00067tϰ\u000blS6Iit3\u0005:\u0019";
      k[90] = "JMR*7.MCX<[6\u0012\u0019VWgv\u0017DV-<\u007f\nF2";
      k[91] = ";\u0000'\u0011\no=ZzXj\u007f%\b#E=!\u007f[x)\u0014u.\u0006,M\u000epuZ";
      k[92] = "5\u001ft.\u0017'6Ss .ɞ\tOo!_-yKf<K";
      k[93] = "noHvg[iaB`\u000bR=3(73Yh;Rl:Dj_\u0011inVi'MdgTQ";
      k[94] = "n.x\u0017%\u0019\u007fr#HB\u0018p)@N!\u001fl.-\u0015/\u000e=O";
      k[95] = "\u000e)lhJ\u0012\fiwc%ηum-o\\\u0010\u0018omtW";
      k[96] = "2\u00047C@ii\u0003<\u0001\u0011S'8wE\u001b-:\u0003'\u001a\u0001-b8wE\u001b-:\u0003'\u001a\u0001-b8";
      k[97] = "@J#6(\b\u0002B~*DNVDG)?TQY})8D;\u0001%8xW_X$)8Z;Ckr:Y\u0006\u0001c/&5";
      k[98] = "^:cA\u0019P\u0002qc\u0001\u007f\rU0\u001a\u0016\u0005\fN,<\r\u0016\t}-\"\f\u0003m\u0005)?\u001cG\u0015Y$6\u001e\u007f";
      k[99] = "\\L'\fS9_\u0000 \u0002jŒ`Lu\u0003W)\u001f\u0013#\u000f\u0007";
      k[100] = "\u001ab\u000b\u0005\u0013)@\u007f\u0001\u000ex*\u0012\u007fZ\u0006\u0014\u0018F:\u0006\\@OF?Q\u0000\u0005\u007f\u00139X\u0002x";
      k[101] = "\u0019*\u0003pQ\u001cIu\u0019p\t'^z\u0001s\r`N\u0013Y6\u0002\u001eDi\u0002?\u001f\u001c *\\h\u001e\u0016\u001bz\u0003r\u001eN ";
      k[102] = "v|M9\u00182u0J7!иJ}\u001e+\\?*z\u0010!J";
      k[103] = "\u001d*o\u0004$P\u00177<\rF\u0004@10\u0001*6\u0016tmYya\u001d*o\u0004$P\u00177<\rFQJr2\u0004w[W!;f\u007f\u0003H h\u001e#\u000eA\"P";
      k[104] = "c+\u0014\u0013o\")~\u0015\u0004\u001063y\u0010\u0007Gam.Hkyg8n\b\r}e(,";
      k[105] = "3V\baP\\0\u001a\u000foiģ\u000f\u0003Vh\u0003Y\u007f\u0019\u0014a\u0016";
      k[106] = "}b`\u0019eKz=b\\\\\u0016jp b`He98\u0018;Ax;\\";
      k[107] = "i\fZ-I?kLA&&˶\u0012K^?Xk)IG.@R";
      k[108] = "rdT\\p-q(SRIɻN!E\u00147 scMI+";
      k[109] = "\u000bb\u0002\u0014\u001d!\bl@\tc/Rbl\u0018\u00073Y\u001e\u000bM\b/I.^K\u0001-4";
      k[110] = "UX4E\u0010'O\u001a-\u0004+Ȋ+\u001d-QH>O\u0007(\n\u0014U";
      k[111] = "i\u0000\r|!\u0016fVVl@Wt\u0003\u0006~<@c7\ny<L\u007f\u0003\u001c\u00051G$\u0016\u001ea}B(Sg?#Px\r\nd-A)l";
      k[112] = "lM\u001dr~ao\u0001\u001a|GӬPC\u0019?%baI\u0004l,\u0000i\u0011\u001bm\u007fx5\u001c\u0012oG";
      k[113] = "\\\r+?\u0017\u0014V\u0010x6u@\u0001\u0016t:\u0019rS[(bu\u001cP\u0001u EIV\bw]";
      k[114] = "Zf\u0004K\u0005.]9\u0006\u000e<uI\u007f~]Li =ZUQ-XaW\\S\u0015";
      k[115] = "=\fI[kWwYHL\u0014Cm^MOC\u00143\u000e\u0014#ySi\u000bV[+\u0010qT";
      k[116] = "S:Sv]WU`\u000e?=GM2W\"j\u0019\u0010a\bNCMF<X*YH\u001d`";
      k[117] = "@\u0006\f\nW4\u0011T\u0001P4\u00149,&yp\u001f&9m\u0007W?M\u0006\u0007V\u00052\u0017";
      k[118] = "h\u001eM\u0011H\b7CT\nq\u0016j\\E\u0012qVdZI\u000f\u001c\rjK\u0018n";
      k[119] = "3jn\u00199cqb3\u0005U7$tT[m<q|.\u0000d!s\u0018m\u000503p`1\b91H";
      k[120] = ")\rM7X2#\u0010\u001e>:ft\u0016\u00122VT&[Jd:}}\u0000\u0011>^gx[MU";
      k[121] = "`n\u0005E.|f4X\fNl~f\u0001\u0011\u00192$3\\}0fuh\u000e\u0019*c.4";
      k[122] = "'\u001c:>\u0000u \u0007vapЖ^]>a@z2Uk#\bu^]d<\u001d'&\u0001i5\u001f\u001f";
      k[123] = "_*\u001d1O5\bp[cN\r\bsO:HZ_*\u001fb\u001c\r\u0017tL5Fd\bqBe";
      k[124] = "k\u0017=yGvoI<;QG=@}HY#?-8<J 3\\>f]}\"-";
      k[125] = "gu>.iJa/cg\tZy}:z^\u0004\"+e\u0016wPrs5rmU)/";
      k[126] = "&_\u0014-C\u0015,BG$!A{DK(Ms)\t\u0012s!\u001d*SJ2\u0011H,ZHO";
      k[127] = "|_@Z6cq\nJPRya\u0015^O4n@\u000eAO\u0017sx\u000bEYRrbR\u001a\u001ak+{\u0015X\"";
      k[128] = "v2+%\u0006.r0;gz&~`%3-w#<q_\u0013-bhy?\u0007vt0";
      k[129] = "DH\u000bmT2@A\u0016y?)MV\nu^$Qs\u001bm?~\u0012ROxE%\u001bOM\u001c\u0006 O]NdZ-F_v";
      k[130] = " W|r\u0001Q#\u001b{|8Y\u001c\b#`H\tf\n#dJ0}U\u007fp\u0001J\u007fU{r8";
      k[131] = "Dd\u0015\fH\u0005\u0018?O\u000e\u001e<ȣ_\f\u001bNZ@;H\u000fOM}";
      k[132] = "{H\u0005nU\u001eqUVg7J&SZk[xt\u001e\u000447\u0016)JW4OJ$CU\f";
      k[133] = "\u0000oT<:|W5\u0012n;DW6\u00067=\u0013\u0000oWojDH1\u000583-W4\u000bh";
      k[134] = "\u00147F&,g\u0017{A(\u0015κ(f\u001c1j?L9A(q";
      k[135] = ";`\u001eYV?j2\u0013\u000358\u007f~\u0016\rNU:;\u001dPQ/a2\u0000R5ldf\u0012QM0io\u0010i";
      k[136] = "aBA\u0012ww=\u0019\u0016\r\u0016\u007fn\u0000g\u000fnm\u007f|D\u0018/ eA\u0018S/`\u0003";
      k[137] = "p\\'gj\u001etU:s\u0001\u0014sA=hln\"\u001c8/e\u0014y\u0015%-\u0001R&Fcr{\t/[a\u0016";
      k[138] = "p3Ti]\f!aY3>9\r\u0011i\u0014z'\u0016\f5d]\u0007}3_5\u000f\n'";
      k[139] = "\u001fTM.N\u001b\u0007\u0006S2,\u0002\u0012]J&k\u0012{YIv\u0012DB\u0000P1P|\u001fTM.N\u001b\u0007\u0006S2,";
      k[140] = "\ng\u001b\u001a7>\u0014k\\\u001eP$\u0005\u0002P\u001d09\u0011x\u001aH1.";
   }

   private static Class D(long var0, long var2) {
      Class var5 = null;
      int var4 = C(var0, var2);
      Object var6 = k[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(l[var4]);
            k[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field o(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field p(Class var0, String var1, Class var2) {
      Field var3 = o(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = p(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field E(long var0, long var2) {
      int var4 = C(var0, var2);
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = l[var4];
         int var7 = var6.indexOf(8);
         Class var8 = D(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = D(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = o(var12, var10, var11);
            if (var13 != null) {
               k[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = p(var14[var15], var10, var11);
                  if (var13 != null) {
                     k[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals("java.lang.Object")) {
               StringBuffer var19 = new StringBuffer();
               var19.append("NoSuchFieldException in ").append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = D(407732238845715L, 0L);
            }
         }
      }
   }

   private static Method o(Class var0, String var1, Class var2, int var3, Class[] var4) {
      label33:
      for (Method var8 : var0.getDeclaredMethods()) {
         if (var8.getName().equals(var1) && var8.getReturnType() == var2) {
            Class[] var9 = var8.getParameterTypes();
            if (var9.length == var3) {
               for (int var10 = 0; var10 < var3; var10++) {
                  if (var9[var10] != var4[var10]) {
                     continue label33;
                  }
               }

               return var8;
            }
         }
      }

      return null;
   }

   private static Method p(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = o(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = p(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method F(long var0, long var2) {
      int var4 = C(var0, var2);
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = l[var4];
         int var7 = var6.indexOf(8);
         Class var8 = D(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         int var11 = -1;
         int var12 = var9;

         do {
            var11++;
            var12++;
         } while ((var12 = var6.indexOf(8, var12)) > -1);

         int var13;
         Class[] var14 = new Class[var13 = var11 - 1];
         Class var15 = null;
         var12 = var9 + 1;

         for (int var16 = 0; var16 < var11; var16++) {
            int var17 = var6.indexOf(8, var12);
            var15 = D(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = o(var23, var10, var15, var13, var14);
            if (var26 != null) {
               k[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = D(407732238845715L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = p(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     k[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals("java.lang.Object")) {
               StringBuffer var28 = new StringBuffer();
               var28.append("NoSuchMethodException in ").append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append(", ");
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = D(407732238845715L, 0L);
            }
         }
      }
   }

   private static MethodHandle h(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'y' && var8 != 235 && var8 != 204 && var8 != 228) {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'V') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 248) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'y') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 235) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 204) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append(" : ")
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : " null "))
            .append(" : ")
            .append(var15.toString());
         throw new RuntimeException(var13.toString());
      }
   }

   private static Object h(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = h(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("h".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/Module_BE0AEA" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
