package org.rusherhack.client.impl;

import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_2586;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;
import org.rusherhack.client.C_A5B9D1;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.api.utils.PlayerUtils;
import org.rusherhack.client.impl.events.game.C_2A19AA;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.core.utils.Pair;
import org.rusherhack.local.LocalAccess;

public final class Module_83DB6A extends ToggleableModule {
   private final ColorSetting ʘ;
   private final BooleanSetting љ;
   private final ColorSetting Ş;
   private List<class_2586> Ϝ;
   private static final long a = C_D10D50.a(-3622905148720396798L, 4999800206386359659L, MethodHandles.lookup().lookupClass()).a(209643478192252L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[107];
   private static final String[] g = new String[107];

   @Subscribe
   private void Ө(C_2A19AA var1) {
      long var2 = a ^ 105610572276460L;
      long var10001 = 5080487450838718980L;
      float var9 = var1.Ш();
      long var14 = 5082318774657763725L;
      var10001 = 5082286725226390353L;
      long var10002 = 5088160126067166041L;
      class_243 var4 = Globals.mc.field_1724.method_5836(var9);
      var14 = 5082318774657763725L;
      var10001 = 5082286725226390353L;
      var10002 = 5088501546647342274L;
      class_243 var10 = Globals.mc.field_1724.method_5828(var9);
      var14 = 5081822576885225199L;
      double var5 = PlayerUtils.getBlockReach();
      var10002 = 5080074795035981823L;
      double var23 = var10.field_1352 * var5;
      long var10003 = 5080771821088357304L;
      double var30 = var10.field_1351 * var5;
      long var10004 = 5081708150220800988L;
      double var33 = var10.field_1350 * var5;
      var10004 = 5088372614901336747L;
      class_243 var11 = var4.method_1031(var23, var30, var33);
      var10004 = 5083224481304323262L;
      long var10005 = 5081918131250006372L;
      long var10006 = 5082318774657763725L;
      long var10007 = 5082286725226390353L;
      class_3959 var17 = new class_3959(var4, var11, class_3960.field_17559, class_242.field_1348, Globals.mc.field_1724);
      Predicate var24 = var1x -> {
         long var2x = a ^ 89053784960711L;
         long var10000 = -8451447092961489149L;
         int var7x = Module_9EA2A6.Ō();
         long var10002x = -8454303934146799828L;
         var10002x = -8454994788726748464L;
         Iterator var6 = this.Ϝ.iterator();
         int var4x = var7x;

         while (true) {
            long var10001x = -8453806822132432989L;
            if (!var6.hasNext()) {
               boolean var16x = true;
               return false;
            }

            var10001x = -8453266356566350928L;
            class_2586 var8 = (class_2586)var6.next();
            var10001x = -8457629095747537413L;
            class_2338 var9x = var8.method_11016();
            var10002x = -8452052137931076213L;
            int var10x = var9x.equals(var1x);

            while (var10x != 0) {
               var10x = 2 ^ 3;
               int var15x = 2 ^ 3;
               if (var4x == 0) {
                  return (boolean)var10x;
               }
            }
         }
      };
      var10002 = 5088997078468667745L;
      class_3965 var12;
      class_3965 var18 = var12 = C_A5B9D1.ǆ(var17, var24);

      try {
         var10001 = 5089059609292806505L;
         class_240 var19 = var18.method_17783();
         var10001 = 5080469386376486204L;
         if (var19 == class_240.field_1332) {
            var14 = 5082318774657763725L;
            var10002 = 5081107819180608240L;
            Globals.mc.field_1765 = var12;
         }
      } catch (class_151 var7) {
         var10001 = 5081807003377901958L;
         throw a(var7);
      }
   }

   public Module_83DB6A() {
      long var1 = a ^ 61338132189140L;
      short var10005 = 11156;
      long var10006 = 768518398288765994L ^ var1;
      short var14 = 27448;
      long var10007 = 3040533170222883975L ^ var1;
      var10007 = -1461392872660880440L;
      super("GhostHand", "Allows you to interact with blocks through walls", ModuleCategory.PLAYER);
      short var21 = 8461;
      long var10008 = 1798887296527806129L ^ var1;
      var10008 = -1466987172848725860L;
      String var22 = ItemUtils.$("Render");
      int var27 = 2 ^ 3;
      int var10010 = 2 ^ 3;
      long var10009 = -1461010328003377888L;
      this.љ = new BooleanSetting(var22, Boolean.valueOf((boolean)var27));
      short var15 = 30180;
      var10007 = 1997043414306617950L ^ var1;
      var10007 = -1459526493975159209L;
      String var16 = Pair.$("j'E'[");
      var10007 = -1463105008349452605L;
      var10009 = -1460536858565130091L;
      this.ʘ = new ColorSetting(var16, ColorUtils.transparency(Color.RED, (float)((Color)0.2F)));
      var10005 = 12765;
      var10006 = 776413086112693856L ^ var1;
      var10006 = -1466987172848725860L;
      String var10 = ItemUtils.$("SelectedColor");
      var10006 = -1460502696471398540L;
      var10008 = -1460536858565130091L;
      this.Ş = new ColorSetting(var10, ColorUtils.transparency(Color.GREEN, (float)((Color)0.2F)));
      d<"Æ">(this, new ArrayList(), -1459412113341712833L, var1);
      BooleanSetting var10000 = d<"T">(this, -1459214360637980416L, var1);
      int var10003 = 1;
      Setting[] var10001 = new Setting[2];
      var10003 = (boolean)1;
      var10003 = 3 ^ 3;
      int var11 = 1;
      var10001[var10003] = d<"T">(this, -1460029919515318028L, var1);
      var11 = 4 ^ 5;
      var10001[4 ^ 5] = d<"T">(this, -1463601169422653540L, var1);
      d<"P">(var10000, var10001, -1466097984582807450L, var1);
      var10003 = 5 >> 2;
      var10001 = new Setting[5 >> 2];
      int var7 = 1;
      var7 = 3 & 4;
      boolean var13 = true;
      var10001[var7] = d<"T">(this, -1459214360637980416L, var1);
      d<"P">(this, var10001, -1459962817597193618L, var1);
   }

   @Subscribe
   private void Ǫ(EventRender3D param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_83DB6A.a J
      // 003: ldc2_w 79997559350999
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -4420716679476443373
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Ș.Ō ()I
      // 011: istore 4
      // 013: aload 0
      // 014: astore 5
      // 016: aload 5
      // 018: ldc2_w -4414465184701519869
      // 01b: lload 2
      // 01c: invokedynamic T (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_83DB6A.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 021: ldc2_w -4420531066069921819
      // 024: lload 2
      // 025: pop2
      // 026: pop2
      // 027: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 02a: checkcast java/lang/Boolean
      // 02d: ldc2_w -4415482635233325146
      // 030: lload 2
      // 031: pop2
      // 032: pop2
      // 033: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 036: ifne 044
      // 039: return
      // 03a: ldc2_w -4414340968353880643
      // 03d: lload 2
      // 03e: invokedynamic H (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_83DB6A.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 043: athrow
      // 044: aload 1
      // 045: ldc2_w -4415514938684833062
      // 048: lload 2
      // 049: pop2
      // 04a: pop2
      // 04b: invokevirtual org/rusherhack/client/api/events/render/EventRender3D.getRenderer ()Lorg/rusherhack/client/api/render/IRenderer3D;
      // 04e: astore 7
      // 050: aload 5
      // 052: aload 7
      // 054: aload 1
      // 055: ldc2_w -4414743541274223275
      // 058: lload 2
      // 059: pop2
      // 05a: pop2
      // 05b: invokevirtual org/rusherhack/client/api/events/render/EventRender3D.getMatrixStack ()Lnet/minecraft/class_4587;
      // 05e: ldc2_w -4417736129141468190
      // 061: lload 2
      // 062: pop2
      // 063: pop2
      // 064: checkcast net/minecraft/class_4587
      // 067: invokeinterface org/rusherhack/client/api/render/IRenderer3D.begin (Lnet/minecraft/class_4587;)V 2
      // 06c: ldc2_w -4414548656782155972
      // 06f: lload 2
      // 070: invokedynamic T (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/Module_83DB6A.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 075: ldc2_w -4415274523364588864
      // 078: lload 2
      // 079: pop2
      // 07a: pop2
      // 07b: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 080: dup
      // 081: astore 1
      // 082: ldc2_w -4414069402699696205
      // 085: lload 2
      // 086: pop2
      // 087: pop2
      // 088: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 08d: ifeq 1e5
      // 090: aload 1
      // 091: ldc2_w -4413546091770385504
      // 094: lload 2
      // 095: pop2
      // 096: pop2
      // 097: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 09c: checkcast net/minecraft/class_2586
      // 09f: dup
      // 0a0: astore 6
      // 0a2: ldc2_w -4417909075768377877
      // 0a5: lload 2
      // 0a6: invokedynamic P (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=org/rusherhack/client/impl/Module_83DB6A.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: astore 0
      // 0ac: iload 4
      // 0ae: ifne 1f2
      // 0b1: ldc2_w -4417137112244499018
      // 0b4: lload 2
      // 0b5: pop2
      // 0b6: pop2
      // 0b7: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0ba: ldc2_w -4415620656121065781
      // 0bd: lload 2
      // 0be: pop2
      // 0bf: pop2
      // 0c0: getfield net/minecraft/class_310.field_1765 Lnet/minecraft/class_239;
      // 0c3: dup
      // 0c4: astore 9
      // 0c6: instanceof net/minecraft/class_3965
      // 0c9: iload 4
      // 0cb: ifne 12c
      // 0ce: ifeq 12b
      // 0d1: goto 0de
      // 0d4: ldc2_w -4414340968353880643
      // 0d7: lload 2
      // 0d8: invokedynamic H (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_83DB6A.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd: athrow
      // 0de: aload 9
      // 0e0: checkcast net/minecraft/class_3965
      // 0e3: ldc2_w -4417886118908371098
      // 0e6: lload 2
      // 0e7: pop2
      // 0e8: pop2
      // 0e9: invokevirtual net/minecraft/class_3965.method_17777 ()Lnet/minecraft/class_2338;
      // 0ec: aload 0
      // 0ed: ldc2_w -4421304054984620645
      // 0f0: lload 2
      // 0f1: pop2
      // 0f2: pop2
      // 0f3: invokevirtual net/minecraft/class_2382.equals (Ljava/lang/Object;)Z
      // 0f6: iload 4
      // 0f8: ifne 12c
      // 0fb: goto 108
      // 0fe: ldc2_w -4414340968353880643
      // 101: lload 2
      // 102: invokedynamic H (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_83DB6A.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 107: athrow
      // 108: ifeq 12b
      // 10b: goto 118
      // 10e: ldc2_w -4414340968353880643
      // 111: lload 2
      // 112: invokedynamic H (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_83DB6A.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: athrow
      // 118: bipush 3
      // 119: bipush 1
      // 11a: ishr
      // 11b: dup
      // 11c: dup
      // 11d: pop2
      // 11e: goto 12f
      // 121: ldc2_w -4414340968353880643
      // 124: lload 2
      // 125: invokedynamic H (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_83DB6A.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12a: athrow
      // 12b: bipush 0
      // 12c: bipush 1
      // 12d: dup
      // 12e: pop2
      // 12f: istore 8
      // 131: aload 7
      // 133: aload 6
      // 135: ldc2_w -4413775839881637341
      // 138: lload 2
      // 139: invokedynamic P (Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=org/rusherhack/client/impl/Module_83DB6A.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13e: ldc2_w -4417137112244499018
      // 141: lload 2
      // 142: pop2
      // 143: pop2
      // 144: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 147: ldc2_w -4420785944654785057
      // 14a: lload 2
      // 14b: invokedynamic T (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/Module_83DB6A.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 150: aload 0
      // 151: ldc2_w -4417750740601532962
      // 154: lload 2
      // 155: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_265; bsm=org/rusherhack/client/impl/Module_83DB6A.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15a: aload 0
      // 15b: ldc2_w -4414685687025597285
      // 15e: lload 2
      // 15f: pop2
      // 160: pop2
      // 161: invokevirtual net/minecraft/class_2382.method_10263 ()I
      // 164: i2d
      // 165: aload 0
      // 166: ldc2_w -4416929448354602503
      // 169: lload 2
      // 16a: pop2
      // 16b: pop2
      // 16c: invokevirtual net/minecraft/class_2382.method_10264 ()I
      // 16f: i2d
      // 170: aload 0
      // 171: ldc2_w -4414612018108531505
      // 174: lload 2
      // 175: pop2
      // 176: pop2
      // 177: invokevirtual net/minecraft/class_2382.method_10260 ()I
      // 17a: i2d
      // 17b: bipush 1
      // 17c: dup
      // 17d: pop2
      // 17e: bipush 5
      // 17f: bipush 2
      // 180: ishr
      // 181: dup
      // 182: dup_x1
      // 183: dup
      // 184: pop2
      // 185: iload 8
      // 187: iload 4
      // 189: ifne 1be
      // 18c: aload 5
      // 18e: swap
      // 18f: ifeq 1c1
      // 192: goto 19f
      // 195: ldc2_w -4414340968353880643
      // 198: lload 2
      // 199: invokedynamic H (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_83DB6A.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19e: athrow
      // 19f: ldc2_w -4417114838011457889
      // 1a2: lload 2
      // 1a3: invokedynamic T (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/setting/ColorSetting; bsm=org/rusherhack/client/impl/Module_83DB6A.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a8: ldc2_w -4420361165526879619
      // 1ab: lload 2
      // 1ac: pop2
      // 1ad: pop2
      // 1ae: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getValueRGB ()I
      // 1b1: goto 1be
      // 1b4: ldc2_w -4414340968353880643
      // 1b7: lload 2
      // 1b8: invokedynamic H (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_83DB6A.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bd: athrow
      // 1be: goto 1d3
      // 1c1: ldc2_w -4413649068273188361
      // 1c4: lload 2
      // 1c5: invokedynamic T (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/setting/ColorSetting; bsm=org/rusherhack/client/impl/Module_83DB6A.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ca: ldc2_w -4420361165526879619
      // 1cd: lload 2
      // 1ce: pop2
      // 1cf: pop2
      // 1d0: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getValueRGB ()I
      // 1d3: ldc2_w -4413938753748304381
      // 1d6: lload 2
      // 1d7: pop2
      // 1d8: pop2
      // 1d9: checkcast net/minecraft/class_265
      // 1dc: invokeinterface org/rusherhack/client/api/render/IRenderer3D.drawShape (Lnet/minecraft/class_265;DDDZZI)V 11
      // 1e1: aload 1
      // 1e2: goto 082
      // 1e5: aload 7
      // 1e7: ldc2_w -4420967316034020954
      // 1ea: lload 2
      // 1eb: pop2
      // 1ec: pop2
      // 1ed: invokeinterface org/rusherhack/client/api/render/IRenderer3D.end ()V 1
      // 1f2: return
   }

   @Subscribe
   private void Ȗ(EventUpdate var1) {
      long var2 = a ^ 132610047814123L;
      long var10002 = 5585984849708211163L;
      List var10001 = this.ӣ();
      var10002 = 5584585826395934720L;
      this.Ϝ = var10001;
   }

   private List<class_2586> ӣ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_83DB6A.a J
      // 003: ldc2_w 111183899417886
      // 006: lxor
      // 007: lstore 1
      // 008: aload 0
      // 009: astore 6
      // 00b: ldc2_w 4138623635917536474
      // 00e: lload 1
      // 00f: pop2
      // 010: pop2
      // 011: invokestatic org/rusherhack/client/impl/Module_9EA2A6.Ō ()I
      // 014: new java/util/ArrayList
      // 017: dup
      // 018: invokespecial java/util/ArrayList.<init> ()V
      // 01b: astore 4
      // 01d: istore 3
      // 01e: bipush 3
      // 01f: bipush 1
      // 020: ishr
      // 021: dup
      // 022: dup
      // 023: pop2
      // 024: ldc2_w 4140628558858884699
      // 027: lload 1
      // 028: pop2
      // 029: pop2
      // 02a: invokestatic org/rusherhack/client/api/utils/WorldUtils.getBlockEntities (Z)Ljava/util/List;
      // 02d: ldc2_w 4139061942596303113
      // 030: lload 1
      // 031: pop2
      // 032: pop2
      // 033: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 038: dup
      // 039: astore 5
      // 03b: ldc2_w 4140847227241630842
      // 03e: lload 1
      // 03f: pop2
      // 040: pop2
      // 041: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 046: ifeq 179
      // 049: aload 5
      // 04b: ldc2_w 4140711210426929257
      // 04e: lload 1
      // 04f: pop2
      // 050: pop2
      // 051: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 056: checkcast net/minecraft/class_2586
      // 059: dup
      // 05a: astore 0
      // 05b: iload 3
      // 05c: ifne 085
      // 05f: ifnonnull 084
      // 062: goto 072
      // 065: ldc2_w 4139988494437047924
      // 068: lload 1
      // 069: pop2
      // 06a: pop2
      // 06b: checkcast net/minecraft/class_151
      // 06e: invokestatic org/rusherhack/client/impl/Module_83DB6A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 071: athrow
      // 072: aload 5
      // 074: goto 03b
      // 077: ldc2_w 4139988494437047924
      // 07a: lload 1
      // 07b: pop2
      // 07c: pop2
      // 07d: checkcast net/minecraft/class_151
      // 080: invokestatic org/rusherhack/client/impl/Module_83DB6A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 083: athrow
      // 084: aload 0
      // 085: instanceof net/minecraft/class_3908
      // 088: iload 3
      // 089: ifne 115
      // 08c: ifne 0dc
      // 08f: goto 09f
      // 092: ldc2_w 4139988494437047924
      // 095: lload 1
      // 096: pop2
      // 097: pop2
      // 098: checkcast net/minecraft/class_151
      // 09b: invokestatic org/rusherhack/client/impl/Module_83DB6A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 09e: athrow
      // 09f: aload 0
      // 0a0: instanceof net/minecraft/class_2611
      // 0a3: iload 3
      // 0a4: ifne 115
      // 0a7: goto 0b7
      // 0aa: ldc2_w 4139988494437047924
      // 0ad: lload 1
      // 0ae: pop2
      // 0af: pop2
      // 0b0: checkcast net/minecraft/class_151
      // 0b3: invokestatic org/rusherhack/client/impl/Module_83DB6A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b6: athrow
      // 0b7: ifne 0dc
      // 0ba: goto 0ca
      // 0bd: ldc2_w 4139988494437047924
      // 0c0: lload 1
      // 0c1: pop2
      // 0c2: pop2
      // 0c3: checkcast net/minecraft/class_151
      // 0c6: invokestatic org/rusherhack/client/impl/Module_83DB6A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c9: athrow
      // 0ca: aload 5
      // 0cc: goto 03b
      // 0cf: ldc2_w 4139988494437047924
      // 0d2: lload 1
      // 0d3: pop2
      // 0d4: pop2
      // 0d5: checkcast net/minecraft/class_151
      // 0d8: invokestatic org/rusherhack/client/impl/Module_83DB6A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0db: athrow
      // 0dc: aload 0
      // 0dd: ldc2_w 4141414744845583906
      // 0e0: lload 1
      // 0e1: invokedynamic P (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=org/rusherhack/client/impl/Module_83DB6A.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e6: iload 3
      // 0e7: ifne 135
      // 0ea: ldc2_w 4139911349202139728
      // 0ed: lload 1
      // 0ee: pop2
      // 0ef: pop2
      // 0f0: checkcast net/minecraft/class_2382
      // 0f3: invokestatic org/rusherhack/client/C_B160FD.Г (Lnet/minecraft/class_2382;)F
      // 0f6: f2d
      // 0f7: ldc2_w 1.74
      // 0fa: dsub
      // 0fb: ldc2_w 4140012743916562717
      // 0fe: lload 1
      // 0ff: pop2
      // 100: pop2
      // 101: invokestatic org/rusherhack/client/api/utils/PlayerUtils.getBlockReach ()D
      // 104: dcmpl
      // 105: goto 115
      // 108: ldc2_w 4139988494437047924
      // 10b: lload 1
      // 10c: pop2
      // 10d: pop2
      // 10e: checkcast net/minecraft/class_151
      // 111: invokestatic org/rusherhack/client/impl/Module_83DB6A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 114: athrow
      // 115: ifle 128
      // 118: aload 4
      // 11a: areturn
      // 11b: ldc2_w 4139988494437047924
      // 11e: lload 1
      // 11f: pop2
      // 120: pop2
      // 121: checkcast net/minecraft/class_151
      // 124: invokestatic org/rusherhack/client/impl/Module_83DB6A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 127: athrow
      // 128: aload 0
      // 129: ldc2_w 4141414744845583906
      // 12c: lload 1
      // 12d: invokedynamic P (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=org/rusherhack/client/impl/Module_83DB6A.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 132: bipush 1
      // 133: dup
      // 134: pop2
      // 135: bipush 2
      // 136: bipush 5
      // 137: iand
      // 138: bipush 4
      // 139: bipush 5
      // 13a: ixor
      // 13b: dup_x1
      // 13c: dup
      // 13d: pop2
      // 13e: ldc2_w 4140012743916562717
      // 141: lload 1
      // 142: pop2
      // 143: pop2
      // 144: invokestatic org/rusherhack/client/api/utils/PlayerUtils.getBlockReach ()D
      // 147: ldc2_w 4141246545582798266
      // 14a: lload 1
      // 14b: invokedynamic H (Ljava/lang/Object;ZZDJJ)Lnet/minecraft/class_3965; bsm=org/rusherhack/client/impl/Module_83DB6A.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 150: ifnonnull 165
      // 153: aload 5
      // 155: goto 03b
      // 158: ldc2_w 4139988494437047924
      // 15b: lload 1
      // 15c: pop2
      // 15d: pop2
      // 15e: checkcast net/minecraft/class_151
      // 161: invokestatic org/rusherhack/client/impl/Module_83DB6A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 164: athrow
      // 165: aload 4
      // 167: aload 0
      // 168: ldc2_w 4141334154286103781
      // 16b: lload 1
      // 16c: pop2
      // 16d: pop2
      // 16e: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 173: pop
      // 174: aload 5
      // 176: goto 03b
      // 179: aload 4
      // 17b: areturn
   }

   static {
      b();
      long var0 = a ^ 80357358143779L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[5];
      int var7 = 0;
      String var6 = "«\u0007]\u0094\u0093\u0097ðÿZ\u0012ê\u0000¥3ö|°³¬\u008d:\u0097f\u00065úÁ\u008d\u001b=+ÙXÃ\u009cv vþ§\u009bç\u0098\u001a\"ì´\u0005LY&_wCD\u00162ê²E(\u008b§MÇAï\u001an\tkJÎ@D¥C\u008cD¸³\nT\u0080\u0016\u008ct)gM!\u0088°µ\u0006Á·×\u0001h\u0083(4[F¿¢ÚÌ\u0010\u0094ru_OÃ\u008ayé)\u0090\u0010ø\nar0\u008eÜ]¾pç£)´`W";
      int var8 = "«\u0007]\u0094\u0093\u0097ðÿZ\u0012ê\u0000¥3ö|°³¬\u008d:\u0097f\u00065úÁ\u008d\u001b=+ÙXÃ\u009cv vþ§\u009bç\u0098\u001a\"ì´\u0005LY&_wCD\u00162ê²E(\u008b§MÇAï\u001an\tkJÎ@D¥C\u008cD¸³\nT\u0080\u0016\u008ct)gM!\u0088°µ\u0006Á·×\u0001h\u0083(4[F¿¢ÚÌ\u0010\u0094ru_OÃ\u008ayé)\u0090\u0010ø\nar0\u008eÜ]¾pç£)´`W"
         .length();
      char var5 = ' ';
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var6.substring(++var12, var12 + var5);
         byte var10001 = -1;

         while (true) {
            byte[] var10 = var2.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = a(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var19;
                  if ((var12 += var5) >= var8) {
                     b = var9;
                     c = new String[5];
                     return;
                  }

                  var5 = var6.charAt(var12);
                  break;
               default:
                  var9[var7++] = var19;
                  if ((var12 += var5) < var8) {
                     var5 = var6.charAt(var12);
                     continue label27;
                  }

                  var6 = "©Üýé½2>\u000fhQ§\u0092ðD\u001bHæí@l0É\u00186\u0010«»ÔÒ\u00009uáÝh|5\"ö\u008bX";
                  var8 = "©Üýé½2>\u000fhQ§\u0092ðD\u001bHæí@l0É\u00186\u0010«»ÔÒ\u00009uáÝh|5\"ö\u008bX".length();
                  var5 = 24;
                  var12 = -1;
            }

            var13 = var6.substring(++var12, var12 + var5);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 25620;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_83DB6A", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_83DB6A" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int C(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (g[var4] != null) {
         return var4;
      } else {
         Object var5 = f[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 19;
               case 1 -> 17;
               case 2 -> 62;
               case 3 -> 37;
               case 4 -> 2;
               case 5 -> 47;
               case 6 -> 21;
               case 7 -> 46;
               case 8 -> 11;
               case 9 -> 3;
               case 10 -> 30;
               case 11 -> 38;
               case 12 -> 41;
               case 13 -> 18;
               case 14 -> 61;
               case 15 -> 45;
               case 16 -> 23;
               case 17 -> 56;
               case 18 -> 4;
               case 19 -> 32;
               case 20 -> 40;
               case 21 -> 33;
               case 22 -> 27;
               case 23 -> 36;
               case 24 -> 60;
               case 25 -> 22;
               case 26 -> 53;
               case 27 -> 16;
               case 28 -> 10;
               case 29 -> 31;
               case 30 -> 58;
               case 31 -> 59;
               case 32 -> 26;
               case 33 -> 9;
               case 34 -> 8;
               case 35 -> 54;
               case 36 -> 51;
               case 37 -> 20;
               case 38 -> 0;
               case 39 -> 35;
               case 40 -> 12;
               case 41 -> 49;
               case 42 -> 14;
               case 43 -> 28;
               case 44 -> 42;
               case 45 -> 6;
               case 46 -> 15;
               case 47 -> 57;
               case 48 -> 24;
               case 49 -> 43;
               case 50 -> 48;
               case 51 -> 34;
               case 52 -> 63;
               case 53 -> 52;
               case 54 -> 50;
               case 55 -> 29;
               case 56 -> 44;
               case 57 -> 55;
               case 58 -> 7;
               case 59 -> 39;
               case 60 -> 13;
               case 61 -> 1;
               case 62 -> 25;
               default -> 5;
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

            g[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      f[0] = "\u007fX[xA}cBY$[isA\u00125_auDHxZe`F\u0012Ƙ";
      f[1] = "OSr\u001d`\u001eQ[hR\u0002\u0002VF";
      f[2] = "DoG\u0016\u001c4XuEJ\u0006 Hv\u000e[\u0002(NsT\u0016\u000f1B3R]\u0000%No\u000eq<$EyEJ\u000b3\u0018Y";
      f[3] = void.class;
      g[3] = "java/lang/Void";
      f[4] = "^\u0010^jN5^\u0010I6B:D[I(B/C*\u0018w\u0010d";
      f[5] = "P\u0016\u0013s\\\r[\u0019\u0002<=\u0003P\u0012\u0006f";
      f[6] = boolean.class;
      g[6] = "java/lang/Boolean";
      f[7] = int.class;
      g[7] = "java/lang/Integer";
      f[8] = "A8!1fx]\"#m|lM!h|{\u007fKd5z`yG$!1GhZ>/qs";
      f[9] = "hR@\u000f1PtHBS+DdK\tB,Wb\u000eTD7QnN@\u000f\u0001JhLB@-vbTSH-B";
      f[10] = "D\r\u0016PYmD\r\u0001\fUb^F\u0001\u0012UwY7PK\f2";
      f[11] = "R+Bh)PR+U4%_H`U*%JO\u0011\u0004p|\t";
      f[12] = "Vv_pcdH~E?\u0004eYeHe\"c";
      f[13] = "IO0;QhUU2gK|EVyvOtCS#;BmO\u0013$pWiOS0;`rJR%FFiRT9r";
      f[14] = "\u0001\u000emJ<]\u001d\u0014o\u0016&I\r\u0017$\u0007\"A\u000b\u0012~J'E\u001e\u0010$ɼ";
      f[15] = "vYk\u00103\u001avY|L?\u0015l\u0012|R?\u0000kc,\u000fn";
      f[16] = "ONRsd\"ONE/h-U\u0005E1h8Rt\u0010n1";
      f[17] = "\n}S\u0000vW\u0001rBO\u001aT\u000fp@\u00006";
      f[18] = "?8(|\u00145?8? \u0018:%s?>\u0018/\"\u0002ndL";
      f[19] = double.class;
      g[19] = "java/lang/Double";
      f[20] = "cl\n_g\b\u007fv\b\u0003}\u001couC\u0012y\u0014ip\u0019_t\re0\b\u0007p\u0013xmC\u0003p\u0013h{\u001f_P\u000bip\u0019#p\u0013h{\u001fBQ";
      f[21] = "^[M]Q)^[Z\u0001]&D\u0010Z\u001f]3Ca\u000b@\u0005";
      f[22] = "R'}]SRR'j\u0001_]Hlj\u001f_HO\u001d=F\u0006\f";
      f[23] = "rFD\u0000\u001fUrFS\\\u0013Zh\rSB\u0013Oo|\u0001\u0017@\u000e";
      f[24] = "i\u001a\u0006^},i\u001a\u0011\u0002q#sQ\u0011\u001cq6t AI&p";
      f[25] = "k2<~%\u0019w(>\"?\rg+u3;\u0005a./~6\u001cmn\u001c<8\u000ee,(";
      f[26] = "\u0011D82w>\u0011D/n{1\u000b\u000f/p{$\f~})+";
      f[27] = "f\u0018hk<\u0019f\u0018\u007f70\u0016|S\u007f)0\u0003{\"/|dI,\u001ep$\"\u0003WO(w";
      f[28] = "\\?\u0011S\u0018\u0000\\?\u0006\u000f\u0014\u000fFt\u0006\u0011\u0014\u001aA\u0005WNLMQ6\u0004\u000e\u00066\u0000nU";
      f[29] = "f3\u0011H6]z)\u0013\u0014,Ij*X\u0005(Al/\u0002HЂ";
      f[30] = "GM>vHnGM)*Da]\u0006)4DtZwya\u0010>";
      f[31] = "B0?sNe\\8%<\u0006eF2={\u000f~\u0006\u0001;w\u0004yK0=w";
      f[32] = "\bns;\u0005?\bndg\t0\u0012%dy\t%\u0015T5![";
      f[33] = "/nT(\u0005A/nCt\tN5%Cj\t[2T\u00172^";
      f[34] = float.class;
      g[34] = "java/lang/Float";
      f[35] = "M\u001eT\u0000;PM\u001eC\\7_WUCB7JP$\u0013\u0017c\u0000\u0007\u0018LO%J|H\u0019\u0018f";
      f[36] = "cVQ2Mz\u007fLSnWnoO\u0018\u007fSfiJB2Vb|H\u0018yIjbPE2XnaA\u0018ƀ";
      f[37] = "\u0012*FX^\u0010\u000e0D\u0004D\u0004\u001e3\u000f\u0015@\f\u00186UXM\u0015\u0014vT\u0002E\t\u000evq\u001aM\u001c\u0018*t\u0002E\t\u000e";
      f[38] = "Ic[\u0004jRUyYXpFEz\u0012IwUC?I^qKU?lKqU";
      f[39] = "kY\u0018\rl``V\tB\u0011xsQ\u0000\u000b";
      f[40] = "9wh\u001c\u001b<\u0010Nt\u0006\u0019`\nZd\u0005Rq\rIb@\u000fw\u0016On\u0000\u001b<1^s\u001a\u0015|\u0005\u0000";
      f[41] = "\u001e\u001a\u0016\u0018\u000f\u0000\u0002\u0000\u0014D\u0015\u0014\u0012\u0003_U\u0011\u001c\u0014\u0006\u0005\u0018\u001c\u0005\u0018F\u0004B\u0014\u0019\u0002F8B\u0018\u0018$\u001c\u0018Z\u000e";
      f[42] = "Op\f$#(Sj\u000ex9<CiEi=4El\u001f$0-I,\ro0)Up\u000e$<2Dw\u0007o\u007f\u0010Of\u001ef4";
      f[43] = "7_u-&\u007f\u001efi7$#\u0004ry4o2\u0003a\u007fq24\u0018gs1&\u007f?vn+(?\u000b(";
      f[44] = "Mh/1\u0007;Qr-m\u001d/Aqf|\u001a<G4=k\u001c\"Q4\u000bp\u0019!PO<v\u0019=";
      f[45] = "&<\u001csgb;)DQ&o#/";
      f[46] = "E\bPh'{Y\u0012R4=oI\u0011\u0019%9gO\u0014Ch4~CTQ#4z_\bRh8aN\u000f[#{CE\u001eB*0MK\u000eR!:|S";
      f[47] = "'6\fC!/;,\u000e\u001f;;+/E\u000e?3-*\u001fC\u0099";
      f[48] = "=y\u0012s8\u0010!c\u0010/\"\u00041`[>&\f7e\u0001s\b";
      f[49] = "\u0007&\u000b+yl\u0007&\u001cwuc\u001dm\u001ciuv\u001a\u001cM6,7";
      f[50] = "Od|/2\u0015S~~s(\u0001C}5b,\tExo/!\u0010I8nu)\fS8Ln2\fDCoh,\u0013";
      f[51] = "\u001cXl)\u00173WJ.4w=CJ\u0013v\u00133IHr%I9C&";
      f[52] = ",a\u0000[Cz&`\u0003^xqol\tZ\u0003\u001c-q\u0018PFwlw\u0019Ax sj\u0001A\u0003a+-\u001f>";
      f[53] = "\u00117r/>HB?.\"^J@\"E14xA2b-8LWNc}=CR,pp8X,tz/2MM' %8#";
      f[54] = "Gede9/\u0012m\u007f/\u0006'Ecz9j\u0015\u0011 %n=BJ|$bt{Yey3\u0006";
      f[55] = "b\u001a\u0012:\u0000&\u007f^\u000fn;Ɓ\u0001C[f]0;D[hGOeW\u00055At~M\u001a{; {YP:VusB\u001a\u0005";
      f[56] = "1'\u0017Ox|.gXDA-J,\u0003\u0011\u007fkzj\nJ%\u00010=S\u0014+1v4\bNA";
      f[57] = "]\u000bX8\rt\u000e\u0003\u00045mp\r\u000ej2\tb\rr\u000f;\u0015q^\u0019N=\u0014``";
      f[58] = "r+\u0013su?e(\u0005s\u0013&yh\u001a\u007f\u007f\u0014)$A&\u0013%m%\u0011s}*kyB\u0018v8{yC\u007fy}svz";
      f[59] = "\u0015\u0004B\u0002VY\u001a\u0006\u0017\u001d7UI\u001e-\u0016SGI8<57\u0007\u0014\u001c\u0011\r]\u0001^[\n\u007f";
      f[60] = "1pe#K\u00106\"/&pūX!o$\u0012]2'%c\t/";
      f[61] = "\rxT\u0003$1\u001f{\u000b\u0014\u001f9\u0005zR\u0001HnZ'\tmu:\u0016|ZW\">\u0018*";
      f[62] = "\rhd\rf0\u001akr\r\u0000)\u0006+m\u0001l\u001bVg7V\u0000*\u0012ff\rn%\u0014:5fe7\u0004:4\u0001jr\f5\r";
      f[63] = "o~3\u001eWh`;;\u0011njgy<\u0014\u0002X3=gJncv~:\u0017^17{7s\u0002sqc8CP2tn\\\u001f\u0012tlalMSqa\u00059\b\u0001b3b6M\tm\n";
      f[64] = "w7l\u0004W0o=f5ӂK,0fMX(*;'\f)";
      f[65] = "PYc}\u00124K\bv#h7\\P}p\u0001;e^}`\u0005]\u0007Rb|\u0017&F\n%bh";
      f[66] = "LPzl>[J[;-OY\tWp}3_\u000f::owZMH3. Vu";
      f[67] = "\u001b\u001ai\u000ey\u0017\u0014_a\u0001@\u001e\u001f\fb\u000f\u0017IE\\?c,\f\u0005\u0007bS~M\u0000\n";
      f[68] = "wk\u0005\u0017LYm;\u0014\u0002 Us?\u001d\u0003X@s;\u001d\u0013Q)w8\u001f\u001a\u001fP4h\u0012\u0003 Opg\u0010\u0013N@v;Cx^Gm4D\u0001\u001d\u0017`-{";
      f[69] = "j}\u001dX\u0002+)-\u0010A=\u001dN^4|=,zw\u001b\u0005Do*z\u0002";
      f[70] = "]PAu\u0001\r\u0000\bK&\u007f\r]\u0015r%\u0019\u000e]\u0013E2\u007f[N\u0016M(\u001c\u0010\\TPH";
      f[71] = "G0nGREU31PiMO2hE>\u001a\u0011a1)\u0004^\u00155o@\u0003M\u001e5";
      f[72] = "IrZ%c_N{U$\ndrT:\u0002P<IrZ%c_N{U$";
      f[73] = "/\u0010\r\u0017\u000b* U\u0005\u00182#+\u0006\u0006\u0016etqVXz^11\r\u0006J\fp4\u0000";
      f[74] = "F}ahKpL|bmps\u0011qaj\u001cAE5;3K\u0016A=\u007fo\u0002|Gw8tp";
      f[75] = "\u0007:;\u001d{-Zb1N\u0005-\u0007\u007f\u0017Iy8\u000bs\t\\l)\t\u0003<G9$\ra=\u001bn)j";
      f[76] = "z\u001fouk9i\u00062$\u0019ny\u00115%N9#GkI{c&@#phz{\u0011";
      f[77] = "S!\u0016cQ1Hp\u0003=+&Q+\u0011nl68s\txJ'C2Q?TXS!\u0016cQ1Hp\u0003=+";
      f[78] = "#W\u001ak&2mTM.TЕSFL)8o+QDi-\u000e5N\u0010}?`:HL.T";
      f[79] = "b-NJpS`+\u001aV\u000fь\u001a&\r\u0007d\u0007t)\u000b[7l";
      f[80] = "\u0001\u00064R\u0000(\u0016XgTz(\u0014\u001c@\f\u001d,\u001a:g\u0001\u0011'y\fv\u0013\u001c#I^7\u0016\u0011G";
      f[81] = "I$*wo,Q. FxWJt.{~m\u0014to\u007f\u00116\u00167m)+h\u0016viF";
      f[82] = "b\u000eQ\u0003;cb\u0006Q\u001bIw\u001b\u0005PIw1+CY\u0012-[a\u0014\u0000L#k'\u001d[\u0016I";
      f[83] = "&\u001cK\u0003L.}\nF\u0004|-&\u000bI\u0012+z|Z\u001d~\u001d9!\u001b\u001d\u0013F/,\u001c";
      f[84] = "tiEUk\u0004lcOdρ\u007f/nO\u001cd\u001c)e\u000e]";
      f[85] = "r\u0003\b\u0017gPx\u0002\u000b\u0012\\S%\u000f\b\u00150aqKRLd6uC\u0016\u0010.\\s\tQ\u000b\\";
      f[86] = "-4x`vS?7'wM[%6~b\u001a\f{a&\u000e+\n-0|r<\t;0";
      f[87] = "vZ(pN~nP\"Aѡ\u0005*U\"&M=kE3!";
      f[88] = "\u000fg4o\u000fb\u0003~0;0r\u0013}\u00016Wv\u001dL-.Qa\u001fl0R\fx\u0005`4)M B~KkZm\u0006p(mQ,G\u0001";
      f[89] = "T\u0004hX\u0005,\u0015]0\u001fd8\u0006\u0019aF\b\nR\\9\u0018\\][Yx\\\u00041\u000f^aJd";
      f[90] = "\u000e\u001fBpbs\u0007^\u0015|ZgS\u0014\u0006\u0012aaF\nDy gG\u001bz";
      f[91] = "@]\u0018\\9TXW\u0012m˗/\u0013VS\u0010&L\u001cT\u0006\u000f";
      f[92] = "A?\u0017!)\u000b\u0006~W#@KP)Od<\\G\u001dCc<P[)U\u001f=\u0000^&P}.\r[=.%$RQ(Ov~X[F";
      f[93] = "\u001aV\\$d~\u0013\u0017\u000b(\\lCV\"+,p*\u0011\u0001==sQPYz#\f";
      f[94] = "y\u0003\nR0*vF\u0002]\t#}\u0015\u0001S^t'E]?e1g\u001e\u0001\u000f7pb\u0013";
      f[95] = "<\u0015\u0015P\u001cNw\u0007WM|A\u007f\u0002\u0015n\u001cD}\u0006j^\u0018\u0012>\u0005\u0014K\u001eV9k\u0006I\u0007Ka[T\b\u0002F\u0005\u0007\u0016N\u001aI5UWK\u0017-i\u0017\u0011S\u0018\u001d;V\u0014^|\u0011`\u0010\u000bJ\u0007P8W\u00155@H~\n\u0015N\u0001\u00109\u0014j\bLSg\u0019\u0000\u000e\u0006\u0014|kPQ\u001fAk\n\u0003\u000b\u0015K\u0005";
      f[96] = ">X\\:kZ}\bQ#Ty\rz8&:G\"\tAejJ;";
      f[97] = "\u0013Rf\u0010\u0000zX@$\r`sGCx\u0013`wM\u0010\u007f\u0012\u0002v\u0011GruZ}I@w\u0014\t'CJ\u0019";
      f[98] = "\t529\u0006\u0012\u000f>sxw\u0018\\3Bz\u0017\t^a);\u0011\bO_~$\f\u0010O$?|K\u000e0";
      f[99] = "=\u0003?1j~r@?#\u0004ШM\u0004.1a~+\u000e/2dEq[%0{>0\u0003b.\u0004y(E?.\u007f8p\u0002!Qh96X:a:x3U^>~;v\u00013kv <>";
      f[100] = ")d\u0001~\u0000Th=Y9a@{y\b`\rr/<P>_%,u\bbZC&t\u000bga";
      f[101] = "-@\u0018Ck\t'\u0004\u0015^\u0000\u0016+R\u0003CWAu\u0002Z\u001e\u0000\u001f5@\u000bDq\u0015qM\u0016";
      f[102] = "\u0013\u0003[V~\u000bG\u0004B@\u001e\u0002NCBLr0\u0019\u0001\u0018\u0012.gL\\\u001cJ%\u0000\u0019M^K\u001e]S_G\u0010xWR\\B+u\u0003\u001c\u0004LU`\u0005X\u0003\"";
      f[103] = "I@\u0006*\r+\u001cH\u001d`2#KF\u0018v^\u0011\u001f\u0005G.\rF\u001cJ\u0018t\t \u0016K\u001bq2";
      f[104] = "\u0006'2)pW\u001e-8\u0018Ř,U,yeoOZ.,z";
      f[105] = "3iCrgri\u007fL<\u000bi8\u0013TbibhuFa6u";
      f[106] = "]\u0004zc\u0010CW\u0005yf+@\n\bzaGr^L 8\u0017%ZDddYO\\\u000e#\u007f+";
   }

   private static Class D(long var0, long var2) {
      Class var5 = null;
      int var4 = C(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4]);
            f[var4] = var5;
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = g[var4];
         int var7 = var6.indexOf(8);
         Class var8 = D(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = D(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = o(var12, var10, var11);
            if (var13 != null) {
               f[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = p(var14[var15], var10, var11);
                  if (var13 != null) {
                     f[var4] = var13;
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
               var12 = D(354630878512376L, 0L);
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = g[var4];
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
               f[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = D(354630878512376L, 0L);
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
                     f[var4] = var19;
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
               var23 = D(354630878512376L, 0L);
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
         if (var8 != 'T' && var8 != 198 && var8 != 'O' && var8 != 'b') {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'P') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'H') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'T') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 198) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'O') {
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

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("h".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/Module_83DB6A" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
