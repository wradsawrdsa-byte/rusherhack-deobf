package org.rusherhack.client.impl;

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
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_1799;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class Module_E96276 extends ToggleableModule {
   private final NumberSetting<Float> ҟ;
   private final Timer Ó;
   private final NumberSetting<Float> Й;
   private final BooleanSetting ş;
   private final NumberSetting<Integer> å;
   private final Setting_68FECE խ;
   private final BooleanSetting ъ;
   private static final long a = C_D10D50.a(-4048305181227373169L, -5989477183570486249L, MethodHandles.lookup().lookupClass()).a(252701595694867L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final long f;
   private static final Object[] g = new Object[110];
   private static final String[] i = new String[110];

   public Module_E96276() {
      long var1 = a ^ 129510934831125L;
      int var10008 = 13187;
      long var10009 = 6078303948384281243L ^ var1;
      short var55 = 11471;
      long var10010 = 8178095960508317137L ^ var1;
      var10010 = 5175796108626381722L;
      super("Ignite", "Light players up on fire with a flint and steel or fire charge", ModuleCategory.COMBAT);
      short var65 = 16339;
      long var10011 = 9221945366456446665L ^ var1;
      var10011 = 5174483775516178048L;
      String var66 = "Reach";
      long var10012 = 5170662496814825554L;
      Float var74 = 4.5F;
      long var10013 = 5170662496814825554L;
      Float var79 = 0.0F;
      long var10014 = 5170662496814825554L;
      this.ҟ = new NumberSetting<>(var66, var74, var79, 6.0F);
      short var56 = 18572;
      var10010 = 8579483429771041171L ^ var1;
      var10010 = 5175970102531559000L;
      String var57 = "Delay";
      boolean var80 = true;
      var10011 = 5175894678914258905L;
      Integer var69 = 5;
      int var76 = 2 & 5;
      boolean var83 = true;
      var10012 = 5175894678914258905L;
      Integer var77 = var76;
      int var82 = (int)f;
      boolean var85 = true;
      var10013 = 5175894678914258905L;
      this.å = new NumberSetting<>(var57, var69, var77, var82);
      var10008 = (short)32450;
      var10009 = 5651659959436505049L ^ var1;
      var10009 = 5174483775516178048L;
      String var47 = "Swap";
      int var60 = 4 ^ 5;
      int var78 = 4 ^ 5;
      var10010 = 5172461388766756632L;
      this.ъ = new BooleanSetting(var47, Boolean.valueOf((boolean)var60));
      int var10007 = 4260;
      long var48 = 2992042960754639288L ^ var1;
      long var49 = 5175970102531559000L;
      String var40 = "Rotate";
      var10008 = 2 ^ 3;
      int var71 = 2 ^ 3;
      var10009 = 5172461388766756632L;
      this.ş = new BooleanSetting(var40, Boolean.valueOf((boolean)var10008));
      int var10006 = 16062;
      long var41 = 3102828766301532071L ^ var1;
      long var42 = 5174483775516178048L;
      String var34 = "Speed";
      long var51 = 5170662496814825554L;
      Float var43 = 180.0F;
      var10009 = 5170662496814825554L;
      Float var52 = 20.0F;
      var10010 = 5170662496814825554L;
      NumberSetting var10004 = new NumberSetting<>(var34, var43, var52, 180.0F);
      long var35 = 5173359527885001478L;
      this.Й = var10004.incremental(1.0);
      Setting_68FECE var10003 = new Setting_68FECE();
      int var10005 = 1;
      int var13 = 2 & 5;
      var10006 = 5 >> 2;
      long var37 = 5170619161489828822L;
      var10003 = var10003.Є((boolean)var10006, (boolean)var13);
      var10005 = (boolean)1;
      var10005 = (boolean)1;
      var10006 = 3 & 5;
      var10005 = 3 & 5;
      int var15 = 3 & 5;
      int var53 = 1;
      var53 = 4 ^ 5;
      var10007 = 4 ^ 5;
      var10009 = 5171160131912379094L;
      this.խ = var10003.ό((boolean)var10006, (boolean)var15, (boolean)var10005, (boolean)var10007, (boolean)var53);
      this.Ó = new Timer();
      long var10001 = 5174246275545717843L;
      BooleanSetting var10000 = this.ş;
      int var6 = 3 >> 1;
      Setting[] var3 = new Setting[3 >> 1];
      boolean var7 = true;
      int var8 = 5 >> 3;
      int var22 = 1;
      long var23 = 5172543152736391568L;
      var3[var8] = this.Й;
      d<"Ö">(var10000, var3, 5176309778028639021L, var1);
      boolean var9 = true;
      Setting[] var4 = new Setting[5];
      boolean var10 = true;
      int var11 = 3 ^ 3;
      var22 = (boolean)1;
      long var25 = 5173119545920447323L;
      var4[var11] = this.ҟ;
      int var12 = 2 ^ 3;
      var22 = 2 ^ 3;
      long var27 = 5173798098421263677L;
      var4[var12] = this.å;
      boolean var28 = true;
      long var29 = 5173046261901329859L;
      var4[2] = this.ъ;
      var28 = true;
      long var31 = 5174246275545717843L;
      var4[3] = this.ş;
      var28 = true;
      long var33 = 5173256488375241005L;
      var4[4] = this.խ;
      d<"Ö">(this, var4, 5174612679847471014L, var1);
   }

   private class_1297 ӕ() {
      long var1 = a ^ 3273691949356L;
      Module_E96276 var4 = this;
      class_1297 var7 = null;
      long var10000 = 5687847988512036989L;
      int[] var12 = Module_9862F5.ƒ();
      long var10002 = 5689150109007932002L;
      var10002 = 5687380131632196751L;
      Float var10001 = this.ҟ.getValue();
      var10002 = 5688864696447686727L;
      float var5 = var10001;
      int[] var3 = var12;
      var10000 = 5689382224233894956L;
      List var14 = WorldUtils.getEntities();
      long var20 = 5687779368213217761L;
      Iterator var6 = var14.iterator();

      label57:
      while (true) {
         Iterator var15 = var6;

         label54:
         while (true) {
            long var21 = 5690201367517097251L;
            boolean var16 = var15.hasNext();

            do {
               if (!var16) {
                  return var7;
               }

               var15 = var6;
               if (var3 != null) {
                  continue label54;
               }

               long var22 = 5689526033048230668L;
               class_1297 var17 = var11 = (class_1297)var6.next();

               try {
                  if (var3 != null) {
                     return var17;
                  }

                  if (var17 == null) {
                     continue label57;
                  }
               } catch (class_151 var9) {
                  long var23 = 5691163804154415184L;
                  throw a(var9);
               }

               long var24 = 5688730697308192788L;
               var10002 = 5689607761600574007L;
               var16 = var4.խ.f(var11);
            } while (var3 != null);

            if (!var16) {
               break;
            }

            var10000 = 5691240141684961523L;
            long var25 = 5689405144695739939L;
            var10002 = 5690978226277890877L;
            float var8;
            float var19 = var8 = Globals.mc.field_1724.method_5739(var11);

            label42: {
               try {
                  if (var3 != null) {
                     break label42;
                  }

                  if (!(var19 <= var5)) {
                     break;
                  }
               } catch (class_151 var10) {
                  long var26 = 5691163804154415184L;
                  throw a(var10);
               }

               var19 = var8;
            }

            var5 = var19;
            var7 = var11;
            if (var3 == null) {
               break;
            }

            return var11;
         }
      }
   }

   private boolean գ(class_1799 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_E96276.a J
      // 03: ldc2_w 80145786396573
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 8673371592261119692
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_9862F5.ƒ ()[I
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 0
      // 18: ldc2_w 8664985454226199866
      // 1b: lload 2
      // 1c: pop2
      // 1d: pop2
      // 1e: getstatic net/minecraft/class_1802.field_8884 Lnet/minecraft/class_1792;
      // 21: ldc2_w 8666936714426378321
      // 24: lload 2
      // 25: pop2
      // 26: pop2
      // 27: checkcast net/minecraft/class_1792
      // 2a: invokevirtual net/minecraft/class_1799.method_31574 (Lnet/minecraft/class_1792;)Z
      // 2d: aload 4
      // 2f: ifnonnull 97
      // 32: ifne 83
      // 35: goto 45
      // 38: ldc2_w 8667838624289619681
      // 3b: lload 2
      // 3c: pop2
      // 3d: pop2
      // 3e: checkcast net/minecraft/class_151
      // 41: invokestatic org/rusherhack/client/impl/Module_E96276.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 44: athrow
      // 45: aload 0
      // 46: ldc2_w 8666161338068266435
      // 49: lload 2
      // 4a: pop2
      // 4b: pop2
      // 4c: getstatic net/minecraft/class_1802.field_8814 Lnet/minecraft/class_1792;
      // 4f: ldc2_w 8666936714426378321
      // 52: lload 2
      // 53: pop2
      // 54: pop2
      // 55: checkcast net/minecraft/class_1792
      // 58: invokevirtual net/minecraft/class_1799.method_31574 (Lnet/minecraft/class_1792;)Z
      // 5b: aload 4
      // 5d: ifnonnull 9c
      // 60: goto 70
      // 63: ldc2_w 8667838624289619681
      // 66: lload 2
      // 67: pop2
      // 68: pop2
      // 69: checkcast net/minecraft/class_151
      // 6c: invokestatic org/rusherhack/client/impl/Module_E96276.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6f: athrow
      // 70: ifeq 98
      // 73: goto 83
      // 76: ldc2_w 8667838624289619681
      // 79: lload 2
      // 7a: pop2
      // 7b: pop2
      // 7c: checkcast net/minecraft/class_151
      // 7f: invokestatic org/rusherhack/client/impl/Module_E96276.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 82: athrow
      // 83: bipush 1
      // 84: dup
      // 85: dup
      // 86: pop2
      // 87: goto 97
      // 8a: ldc2_w 8667838624289619681
      // 8d: lload 2
      // 8e: pop2
      // 8f: pop2
      // 90: checkcast net/minecraft/class_151
      // 93: invokestatic org/rusherhack/client/impl/Module_E96276.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 96: athrow
      // 97: ireturn
      // 98: bipush 0
      // 99: bipush 1
      // 9a: dup
      // 9b: pop2
      // 9c: ireturn
   }

   @Subscribe
   private void ŋ(EventUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_E96276.a J
      // 003: ldc2_w 34628498980512
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -2782285481290657807
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/ƭ.ƒ ()[I
      // 011: astore 4
      // 013: aload 0
      // 014: astore 5
      // 016: aload 5
      // 018: dup
      // 019: ldc2_w -2777074107184096066
      // 01c: lload 2
      // 01d: invokedynamic æ (Ljava/lang/Object;JJ)Lorg/rusherhack/core/utils/Timer; bsm=org/rusherhack/client/impl/Module_E96276.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 022: swap
      // 023: ldc2_w -2776346841319525496
      // 026: lload 2
      // 027: invokedynamic æ (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/Module_E96276.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02c: ldc2_w -2782732416310920445
      // 02f: lload 2
      // 030: pop2
      // 031: pop2
      // 032: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 035: checkcast java/lang/Integer
      // 038: ldc2_w -2775914481169393532
      // 03b: lload 2
      // 03c: pop2
      // 03d: pop2
      // 03e: invokevirtual java/lang/Integer.intValue ()I
      // 041: ldc2_w -2775222212042625471
      // 044: lload 2
      // 045: pop2
      // 046: pop2
      // 047: invokevirtual org/rusherhack/core/utils/Timer.ticksPassed (I)Z
      // 04a: aload 4
      // 04c: ifnonnull 073
      // 04f: ifne 060
      // 052: goto 05f
      // 055: ldc2_w -2776734328444362788
      // 058: lload 2
      // 059: invokedynamic C (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E96276.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05e: athrow
      // 05f: return
      // 060: aload 5
      // 062: invokedynamic test (Lorg/rusherhack/client/impl/Module_E96276;)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, org/rusherhack/client/impl/Module_E96276.գ (Lnet/minecraft/class_1799;)Z, (Lnet/minecraft/class_1799;)Z ]
      // 067: ldc2_w -2775496016814147511
      // 06a: lload 2
      // 06b: pop2
      // 06c: pop2
      // 06d: checkcast java/util/function/Predicate
      // 070: invokestatic org/rusherhack/client/api/utils/InventoryUtils.findItemHotbar (Ljava/util/function/Predicate;)I
      // 073: dup
      // 074: istore 1
      // 075: bipush -1
      // 076: bipush 1
      // 077: dup
      // 078: pop2
      // 079: if_icmpeq 32d
      // 07c: aload 5
      // 07e: ldc2_w -2774401117684023387
      // 081: lload 2
      // 082: invokedynamic Ö (Ljava/lang/Object;JJ)Lnet/minecraft/class_1297; bsm=org/rusherhack/client/impl/Module_E96276.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 087: dup
      // 088: astore 0
      // 089: ifnonnull 08d
      // 08c: return
      // 08d: ldc2_w -2776674479293798529
      // 090: lload 2
      // 091: pop2
      // 092: pop2
      // 093: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 096: ldc2_w -2782484719540823538
      // 099: lload 2
      // 09a: invokedynamic æ (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/Module_E96276.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09f: aload 0
      // 0a0: ldc2_w -2775315710910516196
      // 0a3: lload 2
      // 0a4: invokedynamic Ö (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=org/rusherhack/client/impl/Module_E96276.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a9: ldc2_w -2777492120747009190
      // 0ac: lload 2
      // 0ad: invokedynamic Ö (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=org/rusherhack/client/impl/Module_E96276.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b2: ldc2_w -2777114673775478282
      // 0b5: lload 2
      // 0b6: invokedynamic Ö (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_E96276.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bb: ifne 0c9
      // 0be: return
      // 0bf: ldc2_w -2776734328444362788
      // 0c2: lload 2
      // 0c3: invokedynamic C (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E96276.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: athrow
      // 0c9: aload 0
      // 0ca: ldc2_w -2775315710910516196
      // 0cd: lload 2
      // 0ce: invokedynamic Ö (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=org/rusherhack/client/impl/Module_E96276.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: ldc2_w -2774295004826271900
      // 0d6: lload 2
      // 0d7: pop2
      // 0d8: pop2
      // 0d9: invokevirtual net/minecraft/class_2338.method_10074 ()Lnet/minecraft/class_2338;
      // 0dc: astore 0
      // 0dd: ldc2_w -2776674479293798529
      // 0e0: lload 2
      // 0e1: pop2
      // 0e2: pop2
      // 0e3: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0e6: ldc2_w -2782484719540823538
      // 0e9: lload 2
      // 0ea: invokedynamic æ (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/Module_E96276.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef: aload 0
      // 0f0: ldc2_w -2777492120747009190
      // 0f3: lload 2
      // 0f4: invokedynamic Ö (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=org/rusherhack/client/impl/Module_E96276.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f9: ldc2_w -2777114673775478282
      // 0fc: lload 2
      // 0fd: invokedynamic Ö (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_E96276.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102: aload 4
      // 104: ifnonnull 138
      // 107: ifeq 118
      // 10a: goto 117
      // 10d: ldc2_w -2776734328444362788
      // 110: lload 2
      // 111: invokedynamic C (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E96276.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 116: athrow
      // 117: return
      // 118: aload 5
      // 11a: ldc2_w -2775353001481026842
      // 11d: lload 2
      // 11e: invokedynamic æ (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_E96276.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 123: ldc2_w -2782732416310920445
      // 126: lload 2
      // 127: pop2
      // 128: pop2
      // 129: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 12c: checkcast java/lang/Boolean
      // 12f: ldc2_w -2782440231498293245
      // 132: lload 2
      // 133: pop2
      // 134: pop2
      // 135: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 138: ifeq 1aa
      // 13b: ldc2_w -2775592536060307382
      // 13e: lload 2
      // 13f: pop2
      // 140: pop2
      // 141: invokestatic org/rusherhack/client/api/RusherHackAPI.getRotationManager ()Lorg/rusherhack/client/api/system/IRotationManager;
      // 144: dup
      // 145: astore 6
      // 147: aload 0
      // 148: aload 5
      // 14a: ldc2_w -2774786766721659099
      // 14d: lload 2
      // 14e: invokedynamic æ (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/Module_E96276.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 153: ldc2_w -2782732416310920445
      // 156: lload 2
      // 157: pop2
      // 158: pop2
      // 159: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 15c: checkcast java/lang/Float
      // 15f: ldc2_w -2774510079807205429
      // 162: lload 2
      // 163: pop2
      // 164: pop2
      // 165: invokevirtual java/lang/Float.floatValue ()F
      // 168: ldc2_w -2776828571683277221
      // 16b: lload 2
      // 16c: pop2
      // 16d: pop2
      // 16e: checkcast net/minecraft/class_2338
      // 171: invokeinterface org/rusherhack/client/api/system/IRotationManager.updateRotation (Lnet/minecraft/class_2338;F)V 3
      // 176: aload 6
      // 178: aload 0
      // 179: ldc2_w -2775162056239560005
      // 17c: lload 2
      // 17d: pop2
      // 17e: pop2
      // 17f: checkcast net/minecraft/class_2338
      // 182: invokeinterface org/rusherhack/client/api/system/IRotationManager.getLookRaycast (Lnet/minecraft/class_2338;)Lnet/minecraft/class_3965; 2
      // 187: dup
      // 188: astore 7
      // 18a: ldc2_w -2783002351242971474
      // 18d: lload 2
      // 18e: pop2
      // 18f: pop2
      // 190: invokevirtual net/minecraft/class_3965.method_17783 ()Lnet/minecraft/class_239$class_240;
      // 193: ldc2_w -2775684885067874079
      // 196: lload 2
      // 197: pop2
      // 198: pop2
      // 199: getstatic net/minecraft/class_239$class_240.field_1333 Lnet/minecraft/class_239$class_240;
      // 19c: if_acmpne 1d0
      // 19f: return
      // 1a0: ldc2_w -2776734328444362788
      // 1a3: lload 2
      // 1a4: invokedynamic C (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E96276.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a9: athrow
      // 1aa: new net/minecraft/class_3965
      // 1ad: dup
      // 1ae: aload 0
      // 1af: ldc2_w -2775110057827400579
      // 1b2: lload 2
      // 1b3: pop2
      // 1b4: pop2
      // 1b5: checkcast net/minecraft/class_2382
      // 1b8: invokestatic net/minecraft/class_243.method_24953 (Lnet/minecraft/class_2382;)Lnet/minecraft/class_243;
      // 1bb: ldc2_w -2777252730191978935
      // 1be: lload 2
      // 1bf: pop2
      // 1c0: pop2
      // 1c1: getstatic net/minecraft/class_2350.field_11036 Lnet/minecraft/class_2350;
      // 1c4: aload 0
      // 1c5: bipush 3
      // 1c6: bipush 2
      // 1c7: ishr
      // 1c8: bipush 1
      // 1c9: dup
      // 1ca: pop2
      // 1cb: invokespecial net/minecraft/class_3965.<init> (Lnet/minecraft/class_243;Lnet/minecraft/class_2350;Lnet/minecraft/class_2338;Z)V
      // 1ce: astore 7
      // 1d0: ldc2_w -2777220288344069114
      // 1d3: lload 2
      // 1d4: pop2
      // 1d5: pop2
      // 1d6: invokestatic org/rusherhack/client/api/utils/InventoryUtils.getSelectedHotbarSlot ()I
      // 1d9: istore 6
      // 1db: aload 5
      // 1dd: ldc2_w -2776674479293798529
      // 1e0: lload 2
      // 1e1: pop2
      // 1e2: pop2
      // 1e3: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1e6: ldc2_w -2776242320897408593
      // 1e9: lload 2
      // 1ea: invokedynamic æ (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_E96276.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ef: ldc2_w -2777004836190802062
      // 1f2: lload 2
      // 1f3: invokedynamic Ö (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=org/rusherhack/client/impl/Module_E96276.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f8: ldc2_w -2774579743780910735
      // 1fb: lload 2
      // 1fc: invokedynamic Ö (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_E96276.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 201: aload 4
      // 203: ifnonnull 2fe
      // 206: ifne 26f
      // 209: goto 216
      // 20c: ldc2_w -2776734328444362788
      // 20f: lload 2
      // 210: invokedynamic C (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E96276.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 215: athrow
      // 216: aload 5
      // 218: ldc2_w -2774445389176628362
      // 21b: lload 2
      // 21c: invokedynamic æ (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_E96276.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 221: ldc2_w -2782732416310920445
      // 224: lload 2
      // 225: pop2
      // 226: pop2
      // 227: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 22a: checkcast java/lang/Boolean
      // 22d: ldc2_w -2782440231498293245
      // 230: lload 2
      // 231: pop2
      // 232: pop2
      // 233: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 236: aload 4
      // 238: ifnonnull 2fe
      // 23b: goto 248
      // 23e: ldc2_w -2776734328444362788
      // 241: lload 2
      // 242: invokedynamic C (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E96276.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 247: athrow
      // 248: ifeq 26f
      // 24b: goto 258
      // 24e: ldc2_w -2776734328444362788
      // 251: lload 2
      // 252: invokedynamic C (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E96276.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 257: athrow
      // 258: iload 1
      // 259: ldc2_w -2782649071099007117
      // 25c: lload 2
      // 25d: pop2
      // 25e: pop2
      // 25f: invokestatic org/rusherhack/client/api/utils/InventoryUtils.setHotbarSlot (I)V
      // 262: goto 26f
      // 265: ldc2_w -2776734328444362788
      // 268: lload 2
      // 269: invokedynamic C (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E96276.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26e: athrow
      // 26f: ldc2_w -2776674479293798529
      // 272: lload 2
      // 273: pop2
      // 274: pop2
      // 275: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 278: ldc2_w -2782553940731151147
      // 27b: lload 2
      // 27c: pop2
      // 27d: pop2
      // 27e: getfield net/minecraft/class_310.field_1761 Lnet/minecraft/class_636;
      // 281: ldc2_w -2776674479293798529
      // 284: lload 2
      // 285: pop2
      // 286: pop2
      // 287: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 28a: ldc2_w -2776242320897408593
      // 28d: lload 2
      // 28e: invokedynamic æ (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_E96276.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 293: ldc2_w -2774902417957072310
      // 296: lload 2
      // 297: pop2
      // 298: pop2
      // 299: getstatic net/minecraft/class_1268.field_5808 Lnet/minecraft/class_1268;
      // 29c: aload 7
      // 29e: ldc2_w -2782109967344839950
      // 2a1: lload 2
      // 2a2: invokedynamic Ö (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_1269; bsm=org/rusherhack/client/impl/Module_E96276.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a7: ldc2_w -2776674479293798529
      // 2aa: lload 2
      // 2ab: pop2
      // 2ac: pop2
      // 2ad: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2b0: ldc2_w -2776242320897408593
      // 2b3: lload 2
      // 2b4: invokedynamic æ (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_E96276.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b9: ldc2_w -2774902417957072310
      // 2bc: lload 2
      // 2bd: pop2
      // 2be: pop2
      // 2bf: getstatic net/minecraft/class_1268.field_5808 Lnet/minecraft/class_1268;
      // 2c2: ldc2_w -2782231091719330776
      // 2c5: lload 2
      // 2c6: invokedynamic Ö (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_E96276.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2cb: pop
      // 2cc: aload 5
      // 2ce: aload 4
      // 2d0: ifnonnull 31b
      // 2d3: ldc2_w -2774445389176628362
      // 2d6: lload 2
      // 2d7: invokedynamic æ (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_E96276.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2dc: ldc2_w -2782732416310920445
      // 2df: lload 2
      // 2e0: pop2
      // 2e1: pop2
      // 2e2: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2e5: checkcast java/lang/Boolean
      // 2e8: ldc2_w -2782440231498293245
      // 2eb: lload 2
      // 2ec: pop2
      // 2ed: pop2
      // 2ee: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 2f1: goto 2fe
      // 2f4: ldc2_w -2776734328444362788
      // 2f7: lload 2
      // 2f8: invokedynamic C (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E96276.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fd: athrow
      // 2fe: ifeq 319
      // 301: iload 6
      // 303: ldc2_w -2782649071099007117
      // 306: lload 2
      // 307: pop2
      // 308: pop2
      // 309: invokestatic org/rusherhack/client/api/utils/InventoryUtils.setHotbarSlot (I)V
      // 30c: goto 319
      // 30f: ldc2_w -2776734328444362788
      // 312: lload 2
      // 313: invokedynamic C (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E96276.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 318: athrow
      // 319: aload 5
      // 31b: ldc2_w -2777074107184096066
      // 31e: lload 2
      // 31f: invokedynamic æ (Ljava/lang/Object;JJ)Lorg/rusherhack/core/utils/Timer; bsm=org/rusherhack/client/impl/Module_E96276.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 324: ldc2_w -2777539104702796903
      // 327: lload 2
      // 328: pop2
      // 329: pop2
      // 32a: invokevirtual org/rusherhack/core/utils/Timer.reset ()V
      // 32d: return
   }

   @Override
   public String getMetadata() {
      long var1 = a ^ 7560140916644L;
      long var10001 = 2340876607637277324L;
      var10001 = 2334454512807330311L;
      Object var10000 = this.å.getValue();
      var10001 = 2340778628211470319L;
      return String.valueOf(var10000);
   }

   static {
      b();
      long var5 = a ^ 24660447688807L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var5 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)((int)(var5 << var8 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var14 = new String[7];
      int var12 = 0;
      String var11 = "\u009aÝ° Ë\u0091Ù\u0013Í\u0093>\u009f\b$0Ï\u0010\u0097Æµr¾?\u007fê±À£\u0006:q$a\u0010»Ãº;¬Þ\u008cçz\u001b\u0096\u000f\u0091\b\u009c\u0088\u00101\u0090S\núäµ[\u0010\u001bÁ\u009d\fÀ\u009fáp\u008b\u0093Y\u0086\u008b\u0084ºú`\u0018¢&U:ãV{ë\u0018:Vy¿@\u0081Ø<Ê¿Âè,;-pÝ\u0080\u000bXsÙù]êPâ¦¦jaë¢\u0014\r\u0080Á\u00adj\u008aËRìA¬\u0083·=|@\u0002i¾ú\u0005ªÚ@\u0015èU\u0088à\u0096a\u009bÀÙ×h¿\u0015ýþlÔG7¸?,¸°$ÇQ\u001d¿1\u008bñ\u0083\u0086";
      int var13 = "\u009aÝ° Ë\u0091Ù\u0013Í\u0093>\u009f\b$0Ï\u0010\u0097Æµr¾?\u007fê±À£\u0006:q$a\u0010»Ãº;¬Þ\u008cçz\u001b\u0096\u000f\u0091\b\u009c\u0088\u00101\u0090S\núäµ[\u0010\u001bÁ\u009d\fÀ\u009fáp\u008b\u0093Y\u0086\u008b\u0084ºú`\u0018¢&U:ãV{ë\u0018:Vy¿@\u0081Ø<Ê¿Âè,;-pÝ\u0080\u000bXsÙù]êPâ¦¦jaë¢\u0014\r\u0080Á\u00adj\u008aËRìA¬\u0083·=|@\u0002i¾ú\u0005ªÚ@\u0015èU\u0088à\u0096a\u009bÀÙ×h¿\u0015ýþlÔG7¸?,¸°$ÇQ\u001d¿1\u008bñ\u0083\u0086"
         .length();
      char var10 = 16;
      int var17 = -1;

      label37:
      while (true) {
         String var18 = var11.substring(++var17, var17 + var10);
         byte var10001 = -1;

         while (true) {
            byte[] var15 = var7.doFinal(var18.getBytes("ISO-8859-1"));
            String var26 = a(var15).intern();
            switch (var10001) {
               case 0:
                  var14[var12++] = var26;
                  if ((var17 += var10) >= var13) {
                     b = var14;
                     c = new String[7];
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var5 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var5 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = 4744545889769537022L;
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
                     long var30 = ((long)var4[0] & 255L) << 56
                        | ((long)var4[1] & 255L) << 48
                        | ((long)var4[2] & 255L) << 40
                        | ((long)var4[3] & 255L) << 32
                        | ((long)var4[4] & 255L) << 24
                        | ((long)var4[5] & 255L) << 16
                        | ((long)var4[6] & 255L) << 8
                        | (long)var4[7] & 255L;
                     var10001 = -1;
                     f = var30;
                     return;
                  }

                  var10 = var11.charAt(var17);
                  break;
               default:
                  var14[var12++] = var26;
                  if ((var17 += var10) < var13) {
                     var10 = var11.charAt(var17);
                     continue label37;
                  }

                  var11 = "à#lÃì\t\u0094gåó\u0005\u0086\u001d_\u0092\u008f\u0010\u0001A¤JÏÀ&\u0090à'ÃoKö5ý";
                  var13 = "à#lÃì\t\u0094gåó\u0005\u0086\u001d_\u0092\u008f\u0010\u0001A¤JÏÀ&\u0090à'ÃoKö5ý".length();
                  var10 = 16;
                  var17 = -1;
            }

            var18 = var11.substring(++var17, var17 + var10);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 22211;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_E96276", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_E96276" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int C(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (i[var4] != null) {
         return var4;
      } else {
         Object var5 = g[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 60;
               case 1 -> 43;
               case 2 -> 59;
               case 3 -> 11;
               case 4 -> 48;
               case 5 -> 37;
               case 6 -> 53;
               case 7 -> 45;
               case 8 -> 25;
               case 9 -> 52;
               case 10 -> 20;
               case 11 -> 54;
               case 12 -> 7;
               case 13 -> 42;
               case 14 -> 46;
               case 15 -> 6;
               case 16 -> 33;
               case 17 -> 5;
               case 18 -> 35;
               case 19 -> 0;
               case 20 -> 22;
               case 21 -> 62;
               case 22 -> 24;
               case 23 -> 1;
               case 24 -> 49;
               case 25 -> 31;
               case 26 -> 51;
               case 27 -> 23;
               case 28 -> 2;
               case 29 -> 19;
               case 30 -> 32;
               case 31 -> 16;
               case 32 -> 40;
               case 33 -> 39;
               case 34 -> 47;
               case 35 -> 55;
               case 36 -> 8;
               case 37 -> 29;
               case 38 -> 27;
               case 39 -> 17;
               case 40 -> 14;
               case 41 -> 30;
               case 42 -> 3;
               case 43 -> 61;
               case 44 -> 50;
               case 45 -> 38;
               case 46 -> 21;
               case 47 -> 15;
               case 48 -> 18;
               case 49 -> 10;
               case 50 -> 57;
               case 51 -> 41;
               case 52 -> 36;
               case 53 -> 4;
               case 54 -> 56;
               case 55 -> 12;
               case 56 -> 58;
               case 57 -> 44;
               case 58 -> 28;
               case 59 -> 26;
               case 60 -> 63;
               case 61 -> 34;
               case 62 -> 13;
               default -> 9;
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

            i[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      g[0] = "S\u001f\u001e,p#S\u001f\tp|,IT\tn|9N%[:-x";
      g[1] = "Cqn\u0000eCCqy\\iLY:yBiY^K+\u00191\u0018";
      g[2] = "eX1x:teX&$6{\u007f\u0013&:6nxbtan$";
      g[3] = boolean.class;
      i[3] = "java/lang/Boolean";
      g[4] = "GChSg\u001b[Yj\u000f}\u000fKZ!\u001ey\u0007M_{S|\u0003X]!ǐ";
      g[5] = "-a";
      g[6] = "N\u0004%A5VR\u001e'\u001d/BB\u001dl\f+JD\u00186A.NQ\u001al\u00ad";
      g[7] = "*Rx/=~*Ros1q0\u0019om1d7h=4a";
      g[8] = "\u0018v[\u0010\u00026\u0018vLL\u000e9\u0002=LR\u000e,\u0005L\u001e\fVh";
      g[9] = ">Jo\tag>JxUmh$\u0001xKm}#p)\u0014?6";
      g[10] = "?\u000f\u0002Fbb?\u000f\u0015\u001anm%D\u0015\u0004nx\"5EQ9>";
      g[11] = "S[@'xfS[W{tiI\u0010Wet|Na\u0006:,+^RUzfP\u000f\n\u0004";
      g[12] = "g\u0006mtX\u000b{\u001co(B\u001fk\u001f$9E\fmZy?^\na\u001amtd\u000be\u0016o(y\u001b|\u0000c4M";
      g[13] = "!W\r~\u0004%!W\u001a\"\b*;\u001c\u001a<\b?<mJaY";
      g[14] = "Bii4o3Bi~hc<X\"~vc)_S*.4";
      g[15] = "\u001fK,lT\u0001\u0003Q.0N\u0015\u0013Re!I\u0006\u0015\u00178'R\u0000\u0019W,lu\u0011\u0004M\",A";
      g[16] = "w3B7\t_|<SxhQw7W\"";
      g[17] = "}~bV\u0006@ad`\n\u001cTqg+\u001b\u0018\\wbqV\u0015E{\"p\f\u001dYa\"L\u0016\u0002P|xj\n\r`fei\u000b";
      g[18] = int.class;
      i[18] = "java/lang/Integer";
      g[19] = void.class;
      i[19] = "java/lang/Void";
      g[20] = "EM}SA,EMj\u000fM#_\u0006j\u0011M6Xw?N\u001a";
      g[21] = "\u0003,Gl3\"\u0003,P0?-\u0019gP.?8\u001e\u0016\u0005qf";
      g[22] = ",\u0006\r6\u000eU'\t\u001cyiW2\u0002\u001c2R";
      g[23] = "u;\u0017|eK~4\u00063\tHp6\u0004|%";
      g[24] = " +5\u00068J<17Z\"^,2|K&V*7&\u0006+O&w\u0000]9W*+\u001aI)T\u000e\t\u001b";
      g[25] = "\u0000\u0014@g\u0013\u0017\u001c\u000eB;\t\u0003\f\r\t*\r\u000b\n\bSg\u0000\u0012\u0006HT0\u0012\u0016\n\u000b\t\u00003\r\u001b\u0007S \u000e\f\"\u0007I(\u0006\u0007\u001d";
      g[26] = "%4V=\u0007\u001e;<LrO\u001e!6T5F\u0005a\u0005R9M\u0002,4T9";
      g[27] = "CbT\u001fecCbCCilY)C]iy^X\u0011\u0003>2";
      g[28] = ";C)Mq\u0012'Y+\u0011k\u00067Z`\u0000l\u00151\u001f=\u0006w\u0013=_)MA\b;]+\u0002m41E:\nm\u0000";
      g[29] = "Y\u0005\u0016!@5Y\u0005\u0001}L:CN\u0001cL/D?S=\u001be";
      g[30] = ".CZ@\u001e\u000e2YX\u001c\u0004\u001a\"Z\u0013\r\u0003\t$\u001fH\u001a\u0005\u00172\u001fi\u0007\u0001\u001e3";
      g[31] = "\u0012bl\u001b$-\u0012b{G(\"\b){Y(7\u000fX*\u0003qt";
      g[32] = "\"R'\\kj\"R0\u0000ge8\u00190\u001egp?haA33";
      g[33] = "iTI 1\u0007iT^|=\bs\u001f^b=\u001dtn\u000f:o";
      g[34] = "qE\u0018!w6qE\u000f}{9k\u000e\u000fc{,l\u007f^<\"m";
      g[35] = float.class;
      i[35] = "java/lang/Float";
      g[36] = "/D6\"R~$K'm:~*D4";
      g[37] = "N6z{\u0003NR,x'\u0019ZB/36\u001dRD*i{\u0010KHjZ9\u001eY@(n";
      g[38] = "#\u0017\u0010vR'?\r\u0012*H3/\u000eY;L;)\u000b\u0003vA\"%K\u0002,I>?K 7R>(0\u00031L!";
      g[39] = "\u0017u\u000f)\u000e2\t}\u0015fl.\u000e`";
      g[40] = "J\"wR1\u001fT*m\u001dV\u001eE1`Gp\u0018";
      g[41] = "Z\u0012=$xvF\b?xbbV\u000btifjP\u000e.$cnE\ftȍ";
      g[42] = "bt/YbyKM3C`%QY#@+4VJ%\u0005v2ML)Ebyj]4_l9^\u0003";
      g[43] = "\u00060\u0003\u0014\u0004v\u001a*\u0001H\u001eb\n)JY\u001aj\f,\u0010\u0014\u0017s\u0000l\u0002_\u0017w\u001c0\u0001\u0014\u001bl\r7\b_XN\u0006&\u0011V\u0013@\b6\u0001]\u0019q\u0010";
      g[44] = "<lt:W\u0002 vvfM\u00160u=wI\u001e6pg:D\u0007:0f}\u000b\u0000:pw{RY\u0004w}pJ\u0000\u0005wvcm\u0016=z\u007fqW52mv";
      g[45] = "l@\u0010;U#gO\u0001t(;tH\b=";
      g[46] = double.class;
      i[46] = "java/lang/Double";
      g[47] = "I\rv x*U\u0017t|b>E\u0014?me-CQsgd;\b=x`n\u0012G\u0011pio-d\u001ebk";
      g[48] = "V\u000b\n-\u0014aJ\u0011\bq\u000euZ\u0012C`\n}\\\u0017\u0019-\u0007dPW\u000bf\u0007`L\u000b\b-\u000b{]\f\u0001fHYV\u001d\u0018o\u0003";
      g[49] = "3\u001a)\u0002iD\u001a#5\u0018k\u0018\u00007%\u001b \t\u0007$#^}\u000f\u001c\"/\u001eiD;32\u0004g\u0004\u000fm";
      g[50] = "EZK\u00029\u0010BX\u001dXS\u0007@UvB95AEQ^5\u0001W9\\\u00007\u0016\u0015C\u0015@>\u0007,UA]h_^\u0004SO,n";
      g[51] = "\u0019t),K4Z\u007f(=(nKc5*D\\\u001f j}\u0013\u000b\u0016#1-H7Dbj!(";
      g[52] = "+puU<\u0019?n?T\u0004\u001a,s0SC\nE|(Pf\u0005?*,T:d+puU<\u0019?n?T\u0004";
      g[53] = "i)\t)z%\u007ffV(\u0010\u0000SQ#\u0001LKi)\t)z%\u007ffV(";
      g[54] = "W\u0016\u0005G\u007f>P\u0014S\u001d\u0015/S\t=\u0013q=Su\t\u0010m L\u0005\u0004\u0015z'>";
      g[55] = "L[V)\u0016\u000e\u000e\u001aG|qC2\u001eS{\n^S\u0010N;\u000boL\u000f\u0002>@\u000eB\u0012B?q";
      g[56] = "^\u0004\r'\fk\u0004\u0019M*mkY\u00061}\u0011z]\u0000*~\nl4\u0011\u0014t\u000fqNG\u0010pS\u0010X\u0016\u0013!\\b\t\u0004\u0001em";
      g[57] = "B\u001b)FB@\u0014\u001c-T;G\u0012\u0010\"Cl\u0010LC\u007f/V\u0013CA{\u0010VT\u000fD";
      g[58] = ".- \u001d\u001a&x*$\u000fc!~&+\u00184v!{pt\rta0)\n_2a+";
      g[59] = "!\nAXGQ!\nRO;R)Q_PR^\u0010__@V8tOBPTXw\u000b[\u0005;";
      g[60] = "VaCBxT\u0016j\u000fQ\u0002\u0004Pm\tD~\u0002V\u0000\tRs\u001e\\b\u0013Kn\u0000,";
      g[61] = "d'\u0004Mew4f\u0000\u001f\u001eƔ^`EFod3%[\u0004~\u000e";
      g[62] = "t,JU\u0013_8\"\u000eDcX( UY\u000fj{e\r\u0002c\\9!XX\u001fS82\n>\u000fQ'g\u0004L^C5#5";
      g[63] = "\u0015`eU[B\u0015')Pf\u0018\u0015&5\u000e\n*BjdWfL\b%>\u0019\u0004\u0000\u0006a/i\u0007\u0001\u000573\u0015\b\u0000\u0016eUV\r\u0001\u00199j\u0015\u0006\u0000\bZ6\u0000\u0004\u0001\u00195-\r\u0001Gx";
      g[64] = "E~\u0017}p;\u0001?H'I:\u0016;G}%\bA{\u001a#t_E)U$9`\u0010zK\"I";
      g[65] = "C08[IXYlq\u001b8\u001bFf\"Q`\u000e\\v,F8\fBc#KBZFg\u007f*\u0002\u001e^`.J\u0001ZG5A";
      g[66] = "K#lhcw@dm6\u001e!F$Thy-q1adw5WX.alp[g{2rv+g{s\u007f-\u0014$prnN";
      g[67] = "~A\u0014\u0011SOtYP\u001b(\u001avL\u000e\u0004D(!\f_^\u0013\u007f|\rQXW\u001c Z\u0004R(\u001ajJ\u001c\u0018\u0018\u0010r\u000e\u0016c";
      g[68] = "}S\u0004g8}}S\u0017pDj{\u000b\u0003o\u0003z\u0012U\u0007{){rVCb|\u0014}S\u0004g8}}S\u0017pD";
      g[69] = "F\u0017\t\u001b/:\u0011\fQd$:\u001b\u0001\u00023zkFYn\u001a8)\u0016\u0002S\u0018z4";
      g[70] = "D.^\u001c}WK/MN\u001bED?G\u001dL\u0016\u0015j\u0013qzWX?E\ruVKm";
      g[71] = "l$eM`P< 5U\u0012ЮPy>D{\u00066$=Sx";
      g[72] = "^A83DE\u0003B/0}B\bN,7\u0018N\bY?>}\\\fB. \u0003\u001aU@:ZMG\u0000Lo<\u0010D\u0017OV";
      g[73] = "\u00047Q\u000e\u00006T3\u0001\u0016rԼ8!\u0010\u000b\n6Q9\u0003T\u0003";
      g[74] = "\u0018\b[2\u0013\u0001H\f\u000b*aԅ$\\\u0002-\u0007\u0007\u001eZ[mQn\u001e\u001c\u001d8\u000e\u000e\u001dX\u0004ma";
      g[75] = "\u001e\fva3I[_!2\f\u0018\u0002R$\u007fR\u001f\u0002H \u0003k\b\u0002\f1xj\u001f^EM";
      g[76] = "6.3W38f*cOAЕ\n 4\u0000*34\u007ftB%";
      g[77] = "5tM\u0011f\u007fep\u001d\t\u0014Ӎ\t'KFs)mc\n\u0019)\u0010";
      g[78] = "l\u0019\u001f\\\\W9J\u0001Z,\r?\u000b\r\u0005@?kOU]\u0010hl\u0019\u001f\\\\W9J\u0001Z,";
      g[79] = "\ro\u00042Z>]kT*(ӆ12_;AhWo\\,B";
      g[80] = "i{\u001dn hgf]o\u0011w~p^xVg\u0017~Imq{gsLzv\ti{\u001dn hgf]o\u0011";
      g[81] = "<[+\u001emAl_{\u0006\u001fÃ\u0000\u0006p\u0017v\u0017f[s\u0000u";
      g[82] = "W\u0006\re|C\u0014\n\f~\u0012VC\u0015#dnXR\b\u0003y\u0012COY\u0001x#\u0003D\u0015\u0012\u0002";
      g[83] = "{=IT~@-:MF\u0007G+6BQP\u0010ua\u001a=6Y50V_zWq!";
      g[84] = "$'R\u001eMns<\naFny1Y6\u0018?-i5\u001fZ}t2\b\u001d\u0018`";
      g[85] = "zy!\nt'``<\u0014\u0004#mv,qn/xf\"\u0001c*oaP";
      g[86] = "i\u000f]W\u00115q\u001c\u0002^~2\u0012O\u0006\u001f\u0019ev\u000bG@C\\(\bFB\u0011<+L_\u0017~";
      g[87] = "iv\n\u0006A#}h@\u0007y?aml\u0004\u001d#j\u0011Y\b\u0017<fk\u000f\f\u0013`\u0007";
      g[88] = "aN>=]\u0016cWr2&\u0001\u001e@#|]\u001c\u007fN><\\-`Qr9\u0017LnL28&";
      g[89] = "k\u001dD-\u001comD\u0004{u0?\u0007\\,\u0019\u0002iB\u0001tIU,\tN+\u0012h.KSKO,+\u0016S+Lh2C<";
      g[90] = "ux\b6@\u0003bb\u00072#\u0018hh\u0005(_\u000f\u007f\\\t/_\u0003ch\u001fSR]a\u007f])\u001b\u001dhnd?O\u0000>6\u0016n]\u0012z\u0007";
      g[91] = "pM\u0011\u0015\u001cz\"\fJ\u0019|(!\u001c\u0011\u0019+\u007f{JNuLz$\u0011\u0015I\u001e;\u007f\u001d";
      g[92] = ";\u0012\u007fd=\u0015 H>`F\u00156V]y:\u0013'K`x\u0003\u0013=Chs<z;Q{y;C0\u0016z'F";
      g[93] = "n+Ry+V46\u0012tJCe3B\u00056@a\u0015I8 D~UOytW83\u0014)!D\u0004>K*(L~hO.t-";
      g[94] = "Ki]\u0007gqQp@\u0019\u0017sXmj\u0011go1,U\u0005z|Q/\u0011\u001c/\u0013";
      g[95] = "\u00158\u0019(t\u0006E<I0\u0006ľ)6\u001e\u007fm\r\u0017i^=b";
      g[96] = "[\u007f]TS\rA#\u0014\u0014\"HR9IY\"^S \u001f\u0014P\u000fA2[%";
      g[97] = "\u001dl.5\u000baO*..mz\u001e+0)\u0001HCljvm!\u001d%n>RtN;hN\b$M*`>\u001fgLjP";
      g[98] = "z} 1jn?.wbU/k f>\u0012?\u0002#e7l-y\"rk%Qz} 1jn?.wbU";
      g[99] = "`w8\"[\u0012xdg+4ѷ\u001b3##Y\u0014{0g:\f{!p#7[\u001b\"4:b4\u0000ek\"5]\u0018v4+Z";
      g[100] = "W/85ux@$e$\u000b|S#83\\+\u000bvga\u000bwS*6!a`Xw'";
      g[101] = "|dz&: &y:+[4{f]v?6}fkw\u001b<jpoa\u0000?qf\u0006p>5t{|&:1(\u001a";
      g[102] = "\u0011(3&2\u001b\u0006k2f\u0002\u000e\u0019om<n<N-7b?kNjt6m\u000bM.mc\u0002";
      g[103] = "nC{k+\u007f>G+sYËRJyu(amP%<h";
      g[104] = "\")B1+on'\u0006 [h~%]=7Z-a\u0001e[4u![3a2,a\rZ";
      g[105] = "vgoT\u00137:i+Ec0*kpX\u000f\u0002z(+\u000eck~'w\u0006\u0007/?x-?\u0004+#.lD\u0005<\u007fg\u0010";
      g[106] = "\nL-\"C>\u0001\u000b,|>z\u0012[89S]\rK89_`\f7o+L9\u001a\b:xR?jP/!\u0007{\u0011Q8}N\u0007\u0006[3~\u000fuWI!:>";
      g[107] = "~%W9_\ff6\b00Ρ\u0005aL8]\neb\b!\be?\"L,_\u0005<fUy0_|\"X.P\\8;\rA\n\u001c|6Z!\tXec5{I\u001ch4Ux\r\u0005=[N?R\u001dj2V,\r\u0014\u0005";
      g[108] = "~\r\u0002\t\u0019a.\tR\u0011kgB]]\u0000Zw-\u0019\u0002SS\u000e\u007f\u0000S_\u0012a;_\u0000Vk";
      g[109] = "\u0006_t3\u000ef\u0003Ip9dn\u0015&;>\u000bb\u0007Om9\u000fp";
   }

   private static Class D(long var0, long var2) {
      Class var5 = null;
      int var4 = C(var0, var2);
      Object var6 = g[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4]);
            g[var4] = var5;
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = D(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = D(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = o(var12, var10, var11);
            if (var13 != null) {
               g[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = p(var14[var15], var10, var11);
                  if (var13 != null) {
                     g[var4] = var13;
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
               var12 = D(1150190014621272L, 0L);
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = i[var4];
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
               g[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = D(1150190014621272L, 0L);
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
                     g[var4] = var19;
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
               var23 = D(1150190014621272L, 0L);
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
         if (var8 != 230 && var8 != 229 && var8 != 218 && var8 != 'n') {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 214) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'C') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 230) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 229) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 218) {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_E96276" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
