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
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_265;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.render.IMixinGameRenderer;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Module_AF9E7C extends ToggleableModule {
   private class_265 ý;
   private class_2338 Ԑ;
   private class_265 π;
   private final BooleanSetting ҹ;
   private class_2248 Н;
   private final NumberSetting<Float> р;
   private final BooleanSetting Ѻ;
   private final ColorSetting ҽ;
   private static final long a = C_D10D50.a(3173147609196615995L, -6418208326280531992L, MethodHandles.lookup().lookupClass()).a(135920121150849L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map i;
   private static final Object[] j = new Object[118];
   private static final String[] k = new String[118];

   @Override
   public void onEnable() {
      long var1 = a ^ 128158560790785L;
      long var10000 = -4366370817082310144L;
      long var10001 = -4366063145741241650L;
      IMixinGameRenderer var3 = (IMixinGameRenderer)Globals.mc.field_1773;
      int var4 = 3 >> 2;
      boolean var10003 = true;
      long var10002 = -4366448257436762098L;
      var3.setRenderBlockOutline((boolean)var4);
   }

   @Subscribe
   private void L(EventUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_AF9E7C.a J
      // 003: ldc2_w 32381116163005
      // 006: lxor
      // 007: lstore 2
      // 008: aload 0
      // 009: astore 5
      // 00b: ldc2_w 5322094896515762364
      // 00e: lload 2
      // 00f: pop2
      // 010: pop2
      // 011: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 014: ldc2_w 5316852673263692102
      // 017: lload 2
      // 018: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/Module_AF9E7C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01d: astore 1
      // 01e: ldc2_w 5322663733713843894
      // 021: lload 2
      // 022: pop2
      // 023: pop2
      // 024: invokestatic org/rusherhack/client/impl/Module_1796C2.Շ ()Ljava/lang/String;
      // 027: ldc2_w 5322094896515762364
      // 02a: lload 2
      // 02b: pop2
      // 02c: pop2
      // 02d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 030: ldc2_w 5320738813607541879
      // 033: lload 2
      // 034: pop2
      // 035: pop2
      // 036: getfield net/minecraft/class_310.field_1765 Lnet/minecraft/class_239;
      // 039: astore 0
      // 03a: astore 4
      // 03c: aload 4
      // 03e: ifnull 0e8
      // 041: aload 1
      // 042: ifnull 0a9
      // 045: goto 055
      // 048: ldc2_w 5317180016320405851
      // 04b: lload 2
      // 04c: pop2
      // 04d: pop2
      // 04e: checkcast net/minecraft/class_151
      // 051: invokestatic org/rusherhack/client/impl/Module_AF9E7C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 054: athrow
      // 055: aload 0
      // 056: aload 4
      // 058: ifnull 07f
      // 05b: goto 06b
      // 05e: ldc2_w 5317180016320405851
      // 061: lload 2
      // 062: pop2
      // 063: pop2
      // 064: checkcast net/minecraft/class_151
      // 067: invokestatic org/rusherhack/client/impl/Module_AF9E7C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 06a: athrow
      // 06b: ifnull 0a9
      // 06e: goto 07e
      // 071: ldc2_w 5317180016320405851
      // 074: lload 2
      // 075: pop2
      // 076: pop2
      // 077: checkcast net/minecraft/class_151
      // 07a: invokestatic org/rusherhack/client/impl/Module_AF9E7C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 07d: athrow
      // 07e: aload 0
      // 07f: aload 4
      // 081: ifnull 0ea
      // 084: ldc2_w 5322960049950325162
      // 087: lload 2
      // 088: pop2
      // 089: pop2
      // 08a: invokevirtual net/minecraft/class_239.method_17783 ()Lnet/minecraft/class_239$class_240;
      // 08d: ldc2_w 5320581350231491719
      // 090: lload 2
      // 091: pop2
      // 092: pop2
      // 093: getstatic net/minecraft/class_239$class_240.field_1332 Lnet/minecraft/class_239$class_240;
      // 096: if_acmpeq 0e9
      // 099: goto 0a9
      // 09c: ldc2_w 5317180016320405851
      // 09f: lload 2
      // 0a0: pop2
      // 0a1: pop2
      // 0a2: checkcast net/minecraft/class_151
      // 0a5: invokestatic org/rusherhack/client/impl/Module_AF9E7C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0a8: athrow
      // 0a9: aload 5
      // 0ab: aconst_null
      // 0ac: dup
      // 0ad: aload 5
      // 0af: dup_x1
      // 0b0: aload 5
      // 0b2: aconst_null
      // 0b3: dup_x1
      // 0b4: ldc2_w 5322901755352485580
      // 0b7: lload 2
      // 0b8: pop2
      // 0b9: pop2
      // 0ba: putfield org/rusherhack/client/impl/Module_AF9E7C.ý Lnet/minecraft/class_265;
      // 0bd: ldc2_w 5316828211677041848
      // 0c0: lload 2
      // 0c1: pop2
      // 0c2: pop2
      // 0c3: putfield org/rusherhack/client/impl/Module_AF9E7C.Ԑ Lnet/minecraft/class_2338;
      // 0c6: ldc2_w 5321985726055074548
      // 0c9: lload 2
      // 0ca: pop2
      // 0cb: pop2
      // 0cc: putfield org/rusherhack/client/impl/Module_AF9E7C.Н Lnet/minecraft/class_2248;
      // 0cf: ldc2_w 5321644356851194408
      // 0d2: lload 2
      // 0d3: pop2
      // 0d4: pop2
      // 0d5: putfield org/rusherhack/client/impl/Module_AF9E7C.π Lnet/minecraft/class_265;
      // 0d8: goto 0e8
      // 0db: ldc2_w 5317180016320405851
      // 0de: lload 2
      // 0df: pop2
      // 0e0: pop2
      // 0e1: checkcast net/minecraft/class_151
      // 0e4: invokestatic org/rusherhack/client/impl/Module_AF9E7C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e7: athrow
      // 0e8: return
      // 0e9: aload 0
      // 0ea: checkcast net/minecraft/class_3965
      // 0ed: ldc2_w 5322314939566215695
      // 0f0: lload 2
      // 0f1: pop2
      // 0f2: pop2
      // 0f3: invokevirtual net/minecraft/class_3965.method_17777 ()Lnet/minecraft/class_2338;
      // 0f6: astore 0
      // 0f7: aload 1
      // 0f8: aload 0
      // 0f9: ldc2_w 5322549974861371771
      // 0fc: lload 2
      // 0fd: invokedynamic ê (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=org/rusherhack/client/impl/Module_AF9E7C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102: dup
      // 103: astore 7
      // 105: aload 1
      // 106: aload 0
      // 107: ldc2_w 5322178179566059664
      // 10a: lload 2
      // 10b: invokedynamic ê (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_265; bsm=org/rusherhack/client/impl/Module_AF9E7C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 110: astore 6
      // 112: aload 0
      // 113: aload 5
      // 115: ldc2_w 5316828211677041848
      // 118: lload 2
      // 119: pop2
      // 11a: pop2
      // 11b: getfield org/rusherhack/client/impl/Module_AF9E7C.Ԑ Lnet/minecraft/class_2338;
      // 11e: ldc2_w 5317524683886722688
      // 121: lload 2
      // 122: pop2
      // 123: pop2
      // 124: invokevirtual net/minecraft/class_2382.equals (Ljava/lang/Object;)Z
      // 127: aload 4
      // 129: ifnull 234
      // 12c: ifeq 1f2
      // 12f: goto 13f
      // 132: ldc2_w 5317180016320405851
      // 135: lload 2
      // 136: pop2
      // 137: pop2
      // 138: checkcast net/minecraft/class_151
      // 13b: invokestatic org/rusherhack/client/impl/Module_AF9E7C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 13e: athrow
      // 13f: aload 7
      // 141: ldc2_w 5319099460595726522
      // 144: lload 2
      // 145: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_2248; bsm=org/rusherhack/client/impl/Module_AF9E7C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14a: aload 5
      // 14c: ldc2_w 5321985726055074548
      // 14f: lload 2
      // 150: pop2
      // 151: pop2
      // 152: getfield org/rusherhack/client/impl/Module_AF9E7C.Н Lnet/minecraft/class_2248;
      // 155: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 158: aload 4
      // 15a: ifnull 234
      // 15d: goto 16d
      // 160: ldc2_w 5317180016320405851
      // 163: lload 2
      // 164: pop2
      // 165: pop2
      // 166: checkcast net/minecraft/class_151
      // 169: invokestatic org/rusherhack/client/impl/Module_AF9E7C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 16c: athrow
      // 16d: ifeq 1f2
      // 170: goto 180
      // 173: ldc2_w 5317180016320405851
      // 176: lload 2
      // 177: pop2
      // 178: pop2
      // 179: checkcast net/minecraft/class_151
      // 17c: invokestatic org/rusherhack/client/impl/Module_AF9E7C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 17f: athrow
      // 180: aload 5
      // 182: aload 4
      // 184: ifnull 1f4
      // 187: goto 197
      // 18a: ldc2_w 5317180016320405851
      // 18d: lload 2
      // 18e: pop2
      // 18f: pop2
      // 190: checkcast net/minecraft/class_151
      // 193: invokestatic org/rusherhack/client/impl/Module_AF9E7C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 196: athrow
      // 197: ldc2_w 5321644356851194408
      // 19a: lload 2
      // 19b: pop2
      // 19c: pop2
      // 19d: getfield org/rusherhack/client/impl/Module_AF9E7C.π Lnet/minecraft/class_265;
      // 1a0: ifnull 1f2
      // 1a3: goto 1b3
      // 1a6: ldc2_w 5317180016320405851
      // 1a9: lload 2
      // 1aa: pop2
      // 1ab: pop2
      // 1ac: checkcast net/minecraft/class_151
      // 1af: invokestatic org/rusherhack/client/impl/Module_AF9E7C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1b2: athrow
      // 1b3: aload 5
      // 1b5: ldc2_w 5321644356851194408
      // 1b8: lload 2
      // 1b9: pop2
      // 1ba: pop2
      // 1bb: getfield org/rusherhack/client/impl/Module_AF9E7C.π Lnet/minecraft/class_265;
      // 1be: aload 6
      // 1c0: ldc2_w 5319239237449109917
      // 1c3: lload 2
      // 1c4: pop2
      // 1c5: pop2
      // 1c6: invokevirtual net/minecraft/class_265.equals (Ljava/lang/Object;)Z
      // 1c9: aload 4
      // 1cb: ifnull 234
      // 1ce: goto 1de
      // 1d1: ldc2_w 5317180016320405851
      // 1d4: lload 2
      // 1d5: pop2
      // 1d6: pop2
      // 1d7: checkcast net/minecraft/class_151
      // 1da: invokestatic org/rusherhack/client/impl/Module_AF9E7C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1dd: athrow
      // 1de: ifeq 1f2
      // 1e1: goto 1f1
      // 1e4: ldc2_w 5317180016320405851
      // 1e7: lload 2
      // 1e8: pop2
      // 1e9: pop2
      // 1ea: checkcast net/minecraft/class_151
      // 1ed: invokestatic org/rusherhack/client/impl/Module_AF9E7C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1f0: athrow
      // 1f1: return
      // 1f2: aload 5
      // 1f4: aload 7
      // 1f6: aload 5
      // 1f8: aload 0
      // 1f9: ldc2_w 5316828211677041848
      // 1fc: lload 2
      // 1fd: pop2
      // 1fe: pop2
      // 1ff: putfield org/rusherhack/client/impl/Module_AF9E7C.Ԑ Lnet/minecraft/class_2338;
      // 202: ldc2_w 5319099460595726522
      // 205: lload 2
      // 206: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_2248; bsm=org/rusherhack/client/impl/Module_AF9E7C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20b: ldc2_w 5321985726055074548
      // 20e: lload 2
      // 20f: pop2
      // 210: pop2
      // 211: putfield org/rusherhack/client/impl/Module_AF9E7C.Н Lnet/minecraft/class_2248;
      // 214: aload 4
      // 216: ifnull 2a5
      // 219: aload 7
      // 21b: ldc2_w 5322608563302498463
      // 21e: lload 2
      // 21f: invokedynamic ê (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_AF9E7C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 224: goto 234
      // 227: ldc2_w 5317180016320405851
      // 22a: lload 2
      // 22b: pop2
      // 22c: pop2
      // 22d: checkcast net/minecraft/class_151
      // 230: invokestatic org/rusherhack/client/impl/Module_AF9E7C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 233: athrow
      // 234: ifne 276
      // 237: aload 1
      // 238: ldc2_w 5322403600368288558
      // 23b: lload 2
      // 23c: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_2784; bsm=org/rusherhack/client/impl/Module_AF9E7C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 241: aload 0
      // 242: ldc2_w 5320181915430824322
      // 245: lload 2
      // 246: pop2
      // 247: pop2
      // 248: checkcast net/minecraft/class_2338
      // 24b: invokevirtual net/minecraft/class_2784.method_11952 (Lnet/minecraft/class_2338;)Z
      // 24e: aload 4
      // 250: ifnull 2b9
      // 253: goto 263
      // 256: ldc2_w 5317180016320405851
      // 259: lload 2
      // 25a: pop2
      // 25b: pop2
      // 25c: checkcast net/minecraft/class_151
      // 25f: invokestatic org/rusherhack/client/impl/Module_AF9E7C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 262: athrow
      // 263: ifne 2a6
      // 266: goto 276
      // 269: ldc2_w 5317180016320405851
      // 26c: lload 2
      // 26d: pop2
      // 26e: pop2
      // 26f: checkcast net/minecraft/class_151
      // 272: invokestatic org/rusherhack/client/impl/Module_AF9E7C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 275: athrow
      // 276: aload 5
      // 278: dup
      // 279: ldc2_w 5316964566323539638
      // 27c: lload 2
      // 27d: pop2
      // 27e: pop2
      // 27f: invokestatic net/minecraft/class_259.method_1073 ()Lnet/minecraft/class_265;
      // 282: dup_x1
      // 283: ldc2_w 5322901755352485580
      // 286: lload 2
      // 287: pop2
      // 288: pop2
      // 289: putfield org/rusherhack/client/impl/Module_AF9E7C.ý Lnet/minecraft/class_265;
      // 28c: ldc2_w 5321644356851194408
      // 28f: lload 2
      // 290: pop2
      // 291: pop2
      // 292: putfield org/rusherhack/client/impl/Module_AF9E7C.π Lnet/minecraft/class_265;
      // 295: goto 2a5
      // 298: ldc2_w 5317180016320405851
      // 29b: lload 2
      // 29c: pop2
      // 29d: pop2
      // 29e: checkcast net/minecraft/class_151
      // 2a1: invokestatic org/rusherhack/client/impl/Module_AF9E7C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2a4: athrow
      // 2a5: return
      // 2a6: aload 5
      // 2a8: aload 6
      // 2aa: ldc2_w 5321644356851194408
      // 2ad: lload 2
      // 2ae: pop2
      // 2af: pop2
      // 2b0: putfield org/rusherhack/client/impl/Module_AF9E7C.π Lnet/minecraft/class_265;
      // 2b3: bipush 4
      // 2b4: bipush 5
      // 2b5: ixor
      // 2b6: dup
      // 2b7: dup
      // 2b8: pop2
      // 2b9: anewarray 91
      // 2bc: bipush 1
      // 2bd: dup
      // 2be: pop2
      // 2bf: dup
      // 2c0: bipush 5
      // 2c1: bipush 3
      // 2c2: ishr
      // 2c3: bipush 1
      // 2c4: dup
      // 2c5: pop2
      // 2c6: ldc2_w 5316964566323539638
      // 2c9: lload 2
      // 2ca: pop2
      // 2cb: pop2
      // 2cc: invokestatic net/minecraft/class_259.method_1073 ()Lnet/minecraft/class_265;
      // 2cf: aastore
      // 2d0: astore 1
      // 2d1: aload 6
      // 2d3: aload 1
      // 2d4: invokedynamic consume ([Lnet/minecraft/class_265;)Lnet/minecraft/class_259$class_260; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (DDDDDD)V, org/rusherhack/client/impl/Module_AF9E7C.lambda$onUpdate$0 ([Lnet/minecraft/class_265;DDDDDD)V, (DDDDDD)V ]
      // 2d9: ldc2_w 5320449193861828516
      // 2dc: lload 2
      // 2dd: pop2
      // 2de: pop2
      // 2df: checkcast net/minecraft/class_259$class_260
      // 2e2: invokevirtual net/minecraft/class_265.method_1089 (Lnet/minecraft/class_259$class_260;)V
      // 2e5: aload 1
      // 2e6: bipush 2
      // 2e7: bipush 5
      // 2e8: iand
      // 2e9: bipush 1
      // 2ea: dup
      // 2eb: pop2
      // 2ec: aaload
      // 2ed: astore 6
      // 2ef: aload 5
      // 2f1: aload 6
      // 2f3: ldc2_w 5322901755352485580
      // 2f6: lload 2
      // 2f7: pop2
      // 2f8: pop2
      // 2f9: putfield org/rusherhack/client/impl/Module_AF9E7C.ý Lnet/minecraft/class_265;
      // 2fc: return
   }

   @Subscribe(
      priority = 400
   )
   private void ɘ(EventRender3D param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_AF9E7C.a J
      // 003: ldc2_w 111437219087295
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -6206067636037953868
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_1796C2.Շ ()Ljava/lang/String;
      // 011: astore 4
      // 013: aload 0
      // 014: astore 5
      // 016: ldc2_w -6207762149976364866
      // 019: lload 2
      // 01a: pop2
      // 01b: pop2
      // 01c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 01f: ldc2_w -6206454428544412491
      // 022: lload 2
      // 023: pop2
      // 024: pop2
      // 025: getfield net/minecraft/class_310.field_1690 Lnet/minecraft/class_315;
      // 028: ldc2_w -6211970386071567524
      // 02b: lload 2
      // 02c: pop2
      // 02d: pop2
      // 02e: getfield net/minecraft/class_315.field_1842 Z
      // 031: ifeq 042
      // 034: return
      // 035: ldc2_w -6212694626916925095
      // 038: lload 2
      // 039: pop2
      // 03a: pop2
      // 03b: checkcast net/minecraft/class_151
      // 03e: invokestatic org/rusherhack/client/impl/Module_AF9E7C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 041: athrow
      // 042: aload 5
      // 044: aload 4
      // 046: ifnull 077
      // 049: ldc2_w -6206867540893733170
      // 04c: lload 2
      // 04d: pop2
      // 04e: pop2
      // 04f: getfield org/rusherhack/client/impl/Module_AF9E7C.ý Lnet/minecraft/class_265;
      // 052: ifnull 0b6
      // 055: goto 065
      // 058: ldc2_w -6212694626916925095
      // 05b: lload 2
      // 05c: pop2
      // 05d: pop2
      // 05e: checkcast net/minecraft/class_151
      // 061: invokestatic org/rusherhack/client/impl/Module_AF9E7C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 064: athrow
      // 065: aload 5
      // 067: goto 077
      // 06a: ldc2_w -6212694626916925095
      // 06d: lload 2
      // 06e: pop2
      // 06f: pop2
      // 070: checkcast net/minecraft/class_151
      // 073: invokestatic org/rusherhack/client/impl/Module_AF9E7C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 076: athrow
      // 077: aload 4
      // 079: ifnull 0aa
      // 07c: ldc2_w -6211779743461673798
      // 07f: lload 2
      // 080: pop2
      // 081: pop2
      // 082: getfield org/rusherhack/client/impl/Module_AF9E7C.Ԑ Lnet/minecraft/class_2338;
      // 085: ifnull 0b6
      // 088: goto 098
      // 08b: ldc2_w -6212694626916925095
      // 08e: lload 2
      // 08f: pop2
      // 090: pop2
      // 091: checkcast net/minecraft/class_151
      // 094: invokestatic org/rusherhack/client/impl/Module_AF9E7C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 097: athrow
      // 098: aload 5
      // 09a: goto 0aa
      // 09d: ldc2_w -6212694626916925095
      // 0a0: lload 2
      // 0a1: pop2
      // 0a2: pop2
      // 0a3: checkcast net/minecraft/class_151
      // 0a6: invokestatic org/rusherhack/client/impl/Module_AF9E7C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0a9: athrow
      // 0aa: ldc2_w -6207924045657101578
      // 0ad: lload 2
      // 0ae: pop2
      // 0af: pop2
      // 0b0: getfield org/rusherhack/client/impl/Module_AF9E7C.Н Lnet/minecraft/class_2248;
      // 0b3: ifnonnull 0c4
      // 0b6: return
      // 0b7: ldc2_w -6212694626916925095
      // 0ba: lload 2
      // 0bb: pop2
      // 0bc: pop2
      // 0bd: checkcast net/minecraft/class_151
      // 0c0: invokestatic org/rusherhack/client/impl/Module_AF9E7C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c3: athrow
      // 0c4: aload 1
      // 0c5: ldc2_w -6211880225743782989
      // 0c8: lload 2
      // 0c9: pop2
      // 0ca: pop2
      // 0cb: invokevirtual org/rusherhack/client/api/events/render/EventRender3D.getRenderer ()Lorg/rusherhack/client/api/render/IRenderer3D;
      // 0ce: astore 8
      // 0d0: aload 5
      // 0d2: ldc2_w -6210209609643500924
      // 0d5: lload 2
      // 0d6: pop2
      // 0d7: pop2
      // 0d8: getfield org/rusherhack/client/impl/Module_AF9E7C.ҹ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0db: ldc2_w -6212560571590004925
      // 0de: lload 2
      // 0df: pop2
      // 0e0: pop2
      // 0e1: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0e4: checkcast java/lang/Boolean
      // 0e7: ldc2_w -6212118782334926961
      // 0ea: lload 2
      // 0eb: pop2
      // 0ec: pop2
      // 0ed: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0f0: istore 7
      // 0f2: aload 5
      // 0f4: ldc2_w -6211779743461673798
      // 0f7: lload 2
      // 0f8: pop2
      // 0f9: pop2
      // 0fa: getfield org/rusherhack/client/impl/Module_AF9E7C.Ԑ Lnet/minecraft/class_2338;
      // 0fd: astore 6
      // 0ff: ldc2_w -6207762149976364866
      // 102: lload 2
      // 103: pop2
      // 104: pop2
      // 105: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 108: ldc2_w -6208579987699836816
      // 10b: lload 2
      // 10c: pop2
      // 10d: pop2
      // 10e: getfield net/minecraft/class_310.field_1773 Lnet/minecraft/class_757;
      // 111: ldc2_w -6210048243559322900
      // 114: lload 2
      // 115: pop2
      // 116: pop2
      // 117: invokevirtual net/minecraft/class_757.method_19418 ()Lnet/minecraft/class_4184;
      // 11a: ldc2_w -6210449864602574836
      // 11d: lload 2
      // 11e: pop2
      // 11f: pop2
      // 120: invokevirtual net/minecraft/class_4184.method_19328 ()Lnet/minecraft/class_2338;
      // 123: astore 0
      // 124: ldc2_w -6207762149976364866
      // 127: lload 2
      // 128: pop2
      // 129: pop2
      // 12a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 12d: ldc2_w -6209633480129274109
      // 130: lload 2
      // 131: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_1297; bsm=org/rusherhack/client/impl/Module_AF9E7C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 136: ldc2_w -6209033149392758596
      // 139: lload 2
      // 13a: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/impl/Module_AF9E7C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13f: astore 9
      // 141: aload 0
      // 142: aload 6
      // 144: ldc2_w -6212191578006053246
      // 147: lload 2
      // 148: pop2
      // 149: pop2
      // 14a: invokevirtual net/minecraft/class_2382.equals (Ljava/lang/Object;)Z
      // 14d: aload 4
      // 14f: ifnull 1d5
      // 152: ifne 1d8
      // 155: goto 165
      // 158: ldc2_w -6212694626916925095
      // 15b: lload 2
      // 15c: pop2
      // 15d: pop2
      // 15e: checkcast net/minecraft/class_151
      // 161: invokestatic org/rusherhack/client/impl/Module_AF9E7C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 164: athrow
      // 165: aload 0
      // 166: aload 9
      // 168: ldc2_w -6208808778235781172
      // 16b: lload 2
      // 16c: pop2
      // 16d: pop2
      // 16e: getfield net/minecraft/class_243.field_1352 D
      // 171: aload 9
      // 173: ldc2_w -6212047672466800463
      // 176: lload 2
      // 177: pop2
      // 178: pop2
      // 179: getfield net/minecraft/class_243.field_1351 D
      // 17c: aload 9
      // 17e: ldc2_w -6206785579711483895
      // 181: lload 2
      // 182: pop2
      // 183: pop2
      // 184: getfield net/minecraft/class_243.field_1350 D
      // 187: ldc2_w -6210147778839370550
      // 18a: lload 2
      // 18b: pop2
      // 18c: pop2
      // 18d: invokestatic net/minecraft/class_2350.method_10142 (DDD)Lnet/minecraft/class_2350;
      // 190: ldc2_w -6210318305775691414
      // 193: lload 2
      // 194: pop2
      // 195: pop2
      // 196: invokevirtual net/minecraft/class_2350.method_10153 ()Lnet/minecraft/class_2350;
      // 199: ldc2_w -6206713887892008771
      // 19c: lload 2
      // 19d: pop2
      // 19e: pop2
      // 19f: checkcast net/minecraft/class_2350
      // 1a2: invokevirtual net/minecraft/class_2338.method_10093 (Lnet/minecraft/class_2350;)Lnet/minecraft/class_2338;
      // 1a5: aload 4
      // 1a7: ifnull 1ed
      // 1aa: goto 1ba
      // 1ad: ldc2_w -6212694626916925095
      // 1b0: lload 2
      // 1b1: pop2
      // 1b2: pop2
      // 1b3: checkcast net/minecraft/class_151
      // 1b6: invokestatic org/rusherhack/client/impl/Module_AF9E7C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1b9: athrow
      // 1ba: aload 6
      // 1bc: ldc2_w -6212191578006053246
      // 1bf: lload 2
      // 1c0: pop2
      // 1c1: pop2
      // 1c2: invokevirtual net/minecraft/class_2382.equals (Ljava/lang/Object;)Z
      // 1c5: goto 1d5
      // 1c8: ldc2_w -6212694626916925095
      // 1cb: lload 2
      // 1cc: pop2
      // 1cd: pop2
      // 1ce: checkcast net/minecraft/class_151
      // 1d1: invokestatic org/rusherhack/client/impl/Module_AF9E7C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1d4: athrow
      // 1d5: ifeq 1d9
      // 1d8: return
      // 1d9: aload 5
      // 1db: ldc2_w -6208907671853355732
      // 1de: lload 2
      // 1df: pop2
      // 1e0: pop2
      // 1e1: getfield org/rusherhack/client/impl/Module_AF9E7C.р Lorg/rusherhack/core/setting/NumberSetting;
      // 1e4: ldc2_w -6212560571590004925
      // 1e7: lload 2
      // 1e8: pop2
      // 1e9: pop2
      // 1ea: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1ed: checkcast java/lang/Float
      // 1f0: ldc2_w -6208496418204892665
      // 1f3: lload 2
      // 1f4: pop2
      // 1f5: pop2
      // 1f6: invokevirtual java/lang/Float.floatValue ()F
      // 1f9: aload 5
      // 1fb: ldc2_w -6208331275372701954
      // 1fe: lload 2
      // 1ff: pop2
      // 200: pop2
      // 201: getfield org/rusherhack/client/impl/Module_AF9E7C.ҽ Lorg/rusherhack/client/api/setting/ColorSetting;
      // 204: ldc2_w -6212473447529386443
      // 207: lload 2
      // 208: pop2
      // 209: pop2
      // 20a: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getValueRGB ()I
      // 20d: fconst_1
      // 20e: ldc2_w -6210029862572523246
      // 211: lload 2
      // 212: pop2
      // 213: pop2
      // 214: invokestatic org/rusherhack/core/utils/ColorUtils.transparency (IF)I
      // 217: ldc2_w -6212632912561029189
      // 21a: lload 2
      // 21b: pop2
      // 21c: pop2
      // 21d: invokestatic org/rusherhack/client/api/render/DrawMode.outline (FI)Lorg/rusherhack/client/api/render/DrawMode;
      // 220: astore 0
      // 221: aload 4
      // 223: ifnull 2f0
      // 226: aload 5
      // 228: ldc2_w -6207703959561731694
      // 22b: lload 2
      // 22c: pop2
      // 22d: pop2
      // 22e: getfield org/rusherhack/client/impl/Module_AF9E7C.Ѻ Lorg/rusherhack/core/setting/BooleanSetting;
      // 231: ldc2_w -6212560571590004925
      // 234: lload 2
      // 235: pop2
      // 236: pop2
      // 237: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 23a: checkcast java/lang/Boolean
      // 23d: ldc2_w -6212118782334926961
      // 240: lload 2
      // 241: pop2
      // 242: pop2
      // 243: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 246: ifeq 278
      // 249: goto 259
      // 24c: ldc2_w -6212694626916925095
      // 24f: lload 2
      // 250: pop2
      // 251: pop2
      // 252: checkcast net/minecraft/class_151
      // 255: invokestatic org/rusherhack/client/impl/Module_AF9E7C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 258: athrow
      // 259: aload 0
      // 25a: aload 5
      // 25c: ldc2_w -6208331275372701954
      // 25f: lload 2
      // 260: pop2
      // 261: pop2
      // 262: getfield org/rusherhack/client/impl/Module_AF9E7C.ҽ Lorg/rusherhack/client/api/setting/ColorSetting;
      // 265: ldc2_w -6212473447529386443
      // 268: lload 2
      // 269: pop2
      // 26a: pop2
      // 26b: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getValueRGB ()I
      // 26e: ldc2_w -6208220433988300812
      // 271: lload 2
      // 272: pop2
      // 273: pop2
      // 274: invokevirtual org/rusherhack/client/api/render/DrawMode.withFill (I)Lorg/rusherhack/client/api/render/DrawMode;
      // 277: astore 0
      // 278: aload 8
      // 27a: aload 5
      // 27c: aload 8
      // 27e: dup_x1
      // 27f: iload 7
      // 281: aload 8
      // 283: aload 1
      // 284: ldc2_w -6209149185028269430
      // 287: lload 2
      // 288: pop2
      // 289: pop2
      // 28a: invokevirtual org/rusherhack/client/api/events/render/EventRender3D.getMatrixStack ()Lnet/minecraft/class_4587;
      // 28d: ldc2_w -6207009971032973468
      // 290: lload 2
      // 291: pop2
      // 292: pop2
      // 293: checkcast net/minecraft/class_4587
      // 296: invokeinterface org/rusherhack/client/api/render/IRenderer3D.begin (Lnet/minecraft/class_4587;)V 2
      // 29b: ldc2_w -6210350960904383102
      // 29e: lload 2
      // 29f: pop2
      // 2a0: pop2
      // 2a1: invokeinterface org/rusherhack/client/api/render/IRenderer3D.setDepthTest (Z)V 2
      // 2a6: ldc2_w -6206867540893733170
      // 2a9: lload 2
      // 2aa: pop2
      // 2ab: pop2
      // 2ac: getfield org/rusherhack/client/impl/Module_AF9E7C.ý Lnet/minecraft/class_265;
      // 2af: aload 6
      // 2b1: ldc2_w -6209329438975105989
      // 2b4: lload 2
      // 2b5: pop2
      // 2b6: pop2
      // 2b7: invokevirtual net/minecraft/class_2382.method_10263 ()I
      // 2ba: i2d
      // 2bb: aload 6
      // 2bd: ldc2_w -6208138825151949238
      // 2c0: lload 2
      // 2c1: pop2
      // 2c2: pop2
      // 2c3: invokevirtual net/minecraft/class_2382.method_10264 ()I
      // 2c6: i2d
      // 2c7: aload 6
      // 2c9: ldc2_w -6209595191923673860
      // 2cc: lload 2
      // 2cd: pop2
      // 2ce: pop2
      // 2cf: invokevirtual net/minecraft/class_2382.method_10260 ()I
      // 2d2: i2d
      // 2d3: aload 0
      // 2d4: ldc2_w -6207035976043270629
      // 2d7: lload 2
      // 2d8: pop2
      // 2d9: pop2
      // 2da: checkcast org/rusherhack/client/api/render/DrawMode
      // 2dd: checkcast net/minecraft/class_265
      // 2e0: invokeinterface org/rusherhack/client/api/render/IRenderer3D.drawShape (Lnet/minecraft/class_265;DDDLorg/rusherhack/client/api/render/DrawMode;)V 9
      // 2e5: ldc2_w -6212288329773038217
      // 2e8: lload 2
      // 2e9: pop2
      // 2ea: pop2
      // 2eb: invokeinterface org/rusherhack/client/api/render/IRenderer3D.end ()V 1
      // 2f0: return
   }

   @Override
   public void onDisable() {
      long var1 = a ^ 100209159744544L;
      long var10000 = -4159453257681451231L;
      long var10001 = -4158635415629711377L;
      IMixinGameRenderer var3 = (IMixinGameRenderer)Globals.mc.field_1773;
      int var4 = 2 ^ 3;
      int var10003 = 2 ^ 3;
      long var10002 = -4159516408742886097L;
      var3.setRenderBlockOutline((boolean)var4);
   }

   public Module_AF9E7C() {
      long var1 = a ^ 73642920676065L;
      int var10001 = 4 ^ 5;
      int var10014 = 2384;
      long var10015 = 3106617422681134713L ^ var1;
      short var30 = 31672;
      long var10016 = 336137242330506388L ^ var1;
      var10016 = -2268792695141261093L;
      super("BlockOutline", "Highlights the block you are looking at", ModuleCategory.RENDER);
      short var38 = 6513;
      long var10017 = 5652530236837578332L ^ var1;
      var10017 = -2265995398863709708L;
      String var39 = "Thickness";
      short var49 = 12090;
      long var10018 = 5360474700207517712L ^ var1;
      var10018 = -2265321793012138263L;
      String var50 = "Thickness of the outline";
      long var10019 = -2268710689743078697L;
      Float var55 = 1.5F;
      long var10020 = -2268710689743078697L;
      Float var60 = 0.1F;
      long var10021 = -2268710689743078697L;
      NumberSetting var24 = new NumberSetting<>(var39, var50, var55, var60, 5.0F);
      var10016 = -2267477764370744918L;
      this.р = var24.incremental(0.5);
      short var31 = 30133;
      var10016 = 644127969114466974L ^ var1;
      var10016 = -2265995398863709708L;
      String var32 = "DepthTesting";
      int var43 = 3 & 5;
      int var56 = 3 & 5;
      var10017 = -2267226681226543007L;
      this.ҹ = new BooleanSetting(var32, Boolean.valueOf((boolean)var43));
      var10014 = (short)17854;
      var10015 = 4595082146867976849L ^ var1;
      var10015 = -2265321793012138263L;
      String var26 = "Fill";
      short var35 = 27953;
      var10016 = 3234238408485974546L ^ var1;
      var10016 = -2265995398863709708L;
      String var36 = "Fill the highlighted block with a color";
      int var46 = 2 ^ 3;
      int var57 = 2 ^ 3;
      var10017 = -2267226681226543007L;
      this.Ѻ = new BooleanSetting(var26, var36, Boolean.valueOf((boolean)var46));
      short var10013 = 1018;
      long var27 = 4338845918214675668L ^ var1;
      long var28 = -2265321793012138263L;
      String var22 = "j'E'[";
      int var47 = 3 & 4;
      boolean var58 = true;
      int var53 = d<"f">(22837, 4031654052583248736L ^ var1);
      boolean var61 = true;
      int var59 = d<"f">(24024, 3629719332997928846L ^ var1);
      boolean var63 = true;
      int var62 = d<"f">(17208, 4709946958582712687L ^ var1);
      boolean var64 = true;
      ColorSetting var10011 = new ColorSetting(var22, new Color(var47, var53, var59, var62));
      int var10012 = 2 ^ 3;
      var10014 = 2 ^ 3;
      long var23 = -2266400687903325732L;
      this.ҽ = var10011.setThemeSync((boolean)var10012);
      long var10010 = -2269003353325623408L;
      this.ý = null;
      long var10008 = -2268098072584227980L;
      this.π = null;
      long var10006 = -2263775008280756764L;
      this.Ԑ = null;
      long var10004 = -2267806112684448856L;
      this.Н = null;
      int var10003 = 1;
      String[] var3 = new String[var10001];
      var10003 = (boolean)1;
      var10003 = 3 & 4;
      int var10005 = 1;
      short var11 = 32462;
      long var12 = 8114180154344612326L ^ var1;
      long var13 = -2265995398863709708L;
      var3[var10003] = "BlockHighlight";
      e<"ê">(this, var3, -2269437332154802780L, var1);
      int var7 = 1;
      Setting[] var4 = new Setting[4];
      var7 = (boolean)1;
      var7 = 3 ^ 3;
      var10005 = (boolean)1;
      long var15 = -2266540974870043534L;
      var4[var7] = this.р;
      var7 = 3 >> 1;
      var10005 = 3 >> 1;
      long var17 = -2265661490063207462L;
      var4[var7] = this.ҹ;
      boolean var18 = true;
      long var19 = -2267587147895486260L;
      var4[2] = this.Ѻ;
      var18 = true;
      long var21 = -2267082773912281184L;
      var4[3] = this.ҽ;
      e<"ê">(this, var4, -2266239882797336356L, var1);
   }

   static {
      b();
      long var11 = a ^ 3510276223790L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)((int)(var11 << var14 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[9];
      int var18 = 0;
      String var17 = " >\u0000Ð\u000eíðÖq\u0083ZàÓ\u000eL\u0012!¦@\u0012ý\u008byonú\u009d#f\u0081¯§0!\u000b\u001f½]=`\tØ»]`ìG_àÒÈ¸Q\u009aÉ@ß8övÕßx¡r\u009f\u0013\u0012\u0004a<Kk\"¢YL\u009aÔÐÂ\u0018\u0096\u0084È\\\u0002ár\u000eCzÉÑh)µd\u0017\u008aÅ\u0003wÉ\u000e\u0093\u0018\u001f´B\u009dT\u0005x\u0016`=`½QMsþómz\n4=¿9\u0010»ßª0\u0083ï\bî\t{¹f}V(\u0004\u0010\u008f\u000e}\u0081vHAëR(Ò\b\"Nxÿ \u008dm«5Ô¯¬á\u0094\u009f\u0019º\u000f±ÔSO\u0089¹Þ»°\u0088H\u001c\u000bÍXx°\u0095\u009e";
      int var19 = " >\u0000Ð\u000eíðÖq\u0083ZàÓ\u000eL\u0012!¦@\u0012ý\u008byonú\u009d#f\u0081¯§0!\u000b\u001f½]=`\tØ»]`ìG_àÒÈ¸Q\u009aÉ@ß8övÕßx¡r\u009f\u0013\u0012\u0004a<Kk\"¢YL\u009aÔÐÂ\u0018\u0096\u0084È\\\u0002ár\u000eCzÉÑh)µd\u0017\u008aÅ\u0003wÉ\u000e\u0093\u0018\u001f´B\u009dT\u0005x\u0016`=`½QMsþómz\n4=¿9\u0010»ßª0\u0083ï\bî\t{¹f}V(\u0004\u0010\u008f\u000e}\u0081vHAëR(Ò\b\"Nxÿ \u008dm«5Ô¯¬á\u0094\u009f\u0019º\u000f±ÔSO\u0089¹Þ»°\u0088H\u001c\u000bÍXx°\u0095\u009e"
         .length();
      char var16 = ' ';
      int var23 = -1;

      label45:
      while (true) {
         String var24 = var17.substring(++var23, var23 + var16);
         int var10001 = -1;

         while (true) {
            byte[] var21 = var13.doFinal(var24.getBytes("ISO-8859-1"));
            String var33 = a(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var33;
                  if ((var23 += var16) >= var19) {
                     b = var20;
                     c = new String[9];
                     i = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var11 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[3];
                     int var3 = 0;
                     String var4 = "\u0092#\u0095úÑ¼x±U@úß\u0004ì¾\"\u00ad&örP¤íc";
                     int var5 = "\u0092#\u0095úÑ¼x±U@úß\u0004ì¾\"\u00ad&örP¤íc".length();
                     byte var2 = 0;

                     do {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        var10001 = var3++;
                        long var8 = ((long)var7[0] & 255L) << 56
                           | ((long)var7[1] & 255L) << 48
                           | ((long)var7[2] & 255L) << 40
                           | ((long)var7[3] & 255L) << 32
                           | ((long)var7[4] & 255L) << 24
                           | ((long)var7[5] & 255L) << 16
                           | ((long)var7[6] & 255L) << 8
                           | (long)var7[7] & 255L;
                        byte[] var10 = var0.doFinal(
                           new byte[]{
                              (byte)((int)(var8 >>> 56)),
                              (byte)((int)(var8 >>> 48)),
                              (byte)((int)(var8 >>> 40)),
                              (byte)((int)(var8 >>> 32)),
                              (byte)((int)(var8 >>> 24)),
                              (byte)((int)(var8 >>> 16)),
                              (byte)((int)(var8 >>> 8)),
                              (byte)((int)var8)
                           }
                        );
                        long var10004 = ((long)var10[0] & 255L) << 56
                           | ((long)var10[1] & 255L) << 48
                           | ((long)var10[2] & 255L) << 40
                           | ((long)var10[3] & 255L) << 32
                           | ((long)var10[4] & 255L) << 24
                           | ((long)var10[5] & 255L) << 16
                           | ((long)var10[6] & 255L) << 8
                           | (long)var10[7] & 255L;
                        byte var38 = -1;
                        var6[var10001] = var10004;
                     } while (var2 < var5);

                     f = var6;
                     g = new Integer[3];
                     return;
                  }

                  var16 = var17.charAt(var23);
                  break;
               default:
                  var20[var18++] = var33;
                  if ((var23 += var16) < var19) {
                     var16 = var17.charAt(var23);
                     continue label45;
                  }

                  var17 = "§g\u0001ªè2ÝíZ,¿*rn\u0089e\u008bù\u0092jç/\u0090¡*Ô«8¥\u0085¤w\u0010é°?:\u0000â\u0018\u0099\u00812iO67\u0006éü[ÅWh\u0003oÔ ¾$£áJ7HmD6¨¾\u0015\u000b¤ç\u009ca)´\u001b¹\u0093¶lø½¼:\u0097¾+\u0007x\rc)\u0018ZÀé¦Âf\u0002È\t(KÞ×è\u000b}5¿\u0091Õ\u0090G\u008dÁB\u0005ã#f[³*ûTê\u0097\"N\u007fH\u0005";
                  var19 = "§g\u0001ªè2ÝíZ,¿*rn\u0089e\u008bù\u0092jç/\u0090¡*Ô«8¥\u0085¤w\u0010é°?:\u0000â\u0018\u0099\u00812iO67\u0006éü[ÅWh\u0003oÔ ¾$£áJ7HmD6¨¾\u0015\u000b¤ç\u009ca)´\u001b¹\u0093¶lø½¼:\u0097¾+\u0007x\rc)\u0018ZÀé¦Âf\u0002È\t(KÞ×è\u000b}5¿\u0091Õ\u0090G\u008dÁB\u0005ã#f[³*ûTê\u0097\"N\u007fH\u0005"
                     .length();
                  var16 = '@';
                  var23 = -1;
            }

            var24 = var17.substring(++var23, var23 + var16);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 16304;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_AF9E7C", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_AF9E7C" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 10956;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_AF9E7C", var14);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_AF9E7C" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int C(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (k[var4] != null) {
         return var4;
      } else {
         Object var5 = j[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 27;
               case 1 -> 60;
               case 2 -> 18;
               case 3 -> 24;
               case 4 -> 53;
               case 5 -> 48;
               case 6 -> 36;
               case 7 -> 3;
               case 8 -> 20;
               case 9 -> 40;
               case 10 -> 7;
               case 11 -> 11;
               case 12 -> 14;
               case 13 -> 32;
               case 14 -> 55;
               case 15 -> 31;
               case 16 -> 10;
               case 17 -> 41;
               case 18 -> 52;
               case 19 -> 21;
               case 20 -> 57;
               case 21 -> 43;
               case 22 -> 33;
               case 23 -> 30;
               case 24 -> 6;
               case 25 -> 58;
               case 26 -> 56;
               case 27 -> 34;
               case 28 -> 25;
               case 29 -> 62;
               case 30 -> 26;
               case 31 -> 54;
               case 32 -> 17;
               case 33 -> 4;
               case 34 -> 28;
               case 35 -> 37;
               case 36 -> 15;
               case 37 -> 13;
               case 38 -> 42;
               case 39 -> 45;
               case 40 -> 9;
               case 41 -> 35;
               case 42 -> 12;
               case 43 -> 59;
               case 44 -> 39;
               case 45 -> 5;
               case 46 -> 38;
               case 47 -> 1;
               case 48 -> 0;
               case 49 -> 50;
               case 50 -> 44;
               case 51 -> 19;
               case 52 -> 63;
               case 53 -> 51;
               case 54 -> 46;
               case 55 -> 16;
               case 56 -> 2;
               case 57 -> 49;
               case 58 -> 8;
               case 59 -> 47;
               case 60 -> 29;
               case 61 -> 22;
               case 62 -> 23;
               default -> 61;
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

            k[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      j[0] = "Y$;*s\u0014Y$,v\u007f\u001bCo,h\u007f\u000eD\u001e{5&I";
      j[1] = "jfn\u000f%\njfyS)\u0005p-yM)\u0010w\\(\u0012{[";
      j[2] = "\u0016#4vlq\n96*ve\u001a:};rm\u001c?'v\u007ft\u0010\u007f!=p`\u001c#}\u0011La\u001756*{vJ\u0015";
      j[3] = boolean.class;
      k[3] = "java/lang/Boolean";
      j[4] = void.class;
      k[4] = "java/lang/Void";
      j[5] = "\u000bftivQ\u0000ie&\u0017_\u000bba|";
      j[6] = "[c-\u007f\u0018F[c:#\u0014IA(:=\u0014\\FYkb@\u001f";
      j[7] = "<\u0007[,H# \u001dYpR70\u001e\u0012aV?6\u001bH,S;#\u0019\u0012û";
      j[8] = "-\u0007\u0004j\u0005Q-\u0007\u00136\t^7L\u0013(\tK0=AqY";
      j[9] = "y\u001cd+1\u0016e\u0006fw+\u0002u\u0005-f,\u0011s@p`7\u0017\u007f\u0000d+\u0001\fy\u0002fd-0s\u001awl-\u0004";
      j[10] = int.class;
      k[10] = "java/lang/Integer";
      j[11] = "\u001c\u0005\u0013\fw\"\u0000\u001f\u0011Pm6\u0010\u001cZAi>\u0016\u0019\u0000\fd'\u001aY\u0006Gk3\u0016\u0005Zfw6\u0004:\u001bF`";
      j[12] = float.class;
      k[12] = "java/lang/Float";
      j[13] = "JUOt\u0018\\VOM(\u0002HFL\u00069\u0005[@\t[?\u001e]LIOt9LQSA4\r";
      j[14] = "(\u0000\u0013gpK4\u001a\u0011;j_$\u0019Z*nW\"\u001c\u0000gcN.\\\u0007,vJ.\u001c\u0013gAQ+\u001d\u0006\u001agJ3\u001b\u001a.";
      j[15] = "r;6\n\u000fuy4'Ecvw6%\nO";
      j[16] = "\u000e`|Y\u001b.\u000e`k\u0005\u0017!\u0014+k\u001b\u00174\u0013Z:CE";
      j[17] = double.class;
      k[17] = "java/lang/Double";
      j[18] = "DNeU\u0019\"DNr\t\u0015-^\u0005r\u0017\u00158Yt\"JA";
      j[19] = "QE2&\u001fWQE%z\u0013XK\u000e%d\u0013ML\u007fu9B";
      j[20] = "#\u0010\u000e\u000bj\u0015#\u0010\u0019Wf\u001a9[\u0019If\u000f>*K\u0017>K";
      j[21] = "anx4{\u0003}tzha\u0017mw1ye\u001fkrk4h\u0006g2zll\u0018zo1hl\u0018jym4L\u0000krkHl\u0018jym)M";
      j[22] = "gkqW\fJ{qs\u000b\u0016^kr8\u001a\u0011Mm7e\u001c\nKawqW0Je{s\u000b-Z|m\u007f\u0017\u0019";
      j[23] = "b\u0004>G*Kb\u0004)\u001b&DxO)\u0005&Q\u007f>x_r";
      j[24] = "O<wa\u001c6O<`=\u00109Uw`#\u0010,R\u00067zIh";
      j[25] = "i\u0017\u000f&\u0003-u\r\rz\u00199e\u000eFk\u001d1c\u000b\u001c&\u00185v\tF\u0378";
      j[26] = "\u0010uM8R@\u001bz\\w/X\b}U>";
      j[27] = "%5>e$'%5)9((?~)'(=8\u000f}~~";
      j[28] = "e\u0018b\u0011Qje\u0018uM]e\u007fSuS]px\"$\r\b;";
      j[29] = "\u0017T\u0004^hZ\u001c[\u0015\u0011\u0000Z\u0012T\u0006";
      j[30] = "i\\f\u000fi8uFdSs,eE/Bw$c@u\u000fz=o\u0000FMt/gBr";
      j[31] = "+\u0007IUC\"7\u001dK\tY6'\u001e\u0000\u0018^%![[\u000fX;7[m\u0014]86 Z\u0012]$";
      j[32] = "M=\nOO\u0001Q'\b\u0013U\u0015A$C\u0002Q\u001dG!\u0019O\\\u0004Ka\f\u0002^\u0011Q<\u0002\u0013NZP*\u0003\u0005X\u0006\f\u0006 \bE\u001dL\b\f\fX&G!\t\u0004O\u0011P";
      j[33] = "\u0017\n\b?\tj\u0017\n\u001fc\u0005e\rA\u001f}\u0005p\n0N%S";
      j[34] = "dG\tV;@dG\u001e\n7O~\f\u001e\u00147Zy}OMo";
      j[35] = "@)u\u0005\u0012/@)bY\u001e ZbbG\u001e5]\u00133\u0018F";
      j[36] = "\u000bIu\t\u0013N\u000bIbU\u001fA\u0011\u0002bK\u001fT\u0016s3\u0014G\u0003\u0006@`T\rxW\u00181";
      j[37] = "bB\u0013$o\u007fbB\u0004xcpx\t\u0004fce\u007fxU?;2oK\u0006yqI>\u0011W";
      j[38] = "BW}\u001aw'BWjF{(X\u001cjX{=_m;\u0002\"~";
      j[39] = "E\u000e[BC\u0016E\u000eL\u001eO\u0019_EL\u0000O\fX4\u001eU\u001dH";
      j[40] = "\u000f4w\u0014\b:\u000f4`H\u00045\u0015\u007f`V\u0004 \u0012\u000e1\r]g";
      j[41] = "\u001blh|K8\u001bl\u007f G7\u0001'\u007f>G\"\u0006V*a\u001e";
      j[42] = ")W^G^>)WI\u001bR13\u001cI\u0005R$4m\u001bP\u0001e";
      j[43] = "EE>\u000e<-EE)R0\"_\u000e)L07X\u007fy\u0019gq";
      j[44] = "YL\u0003\u0006\fyEV\u0001Z\u0016mUUJK\u0011~S\u0010\u0011\\\u0017`E\u00104I\u0017~";
      j[45] = "N'\u001782LR=\u0015d(XB>^u,PD;\u00048!IH{\u0016s!MT'\u00158-VE \u001csntN1\u0005z%z@!\u0015q/KX";
      j[46] = "\u000fx;:Uj\u0013b9fO~\u0003arwKv\u0005d(:Fo\t$:qFk\u0015x9:Dp\rg=zC1\u0001x;:es\u000fi7FBy\u0005x9zDz";
      j[47] = "\u000e'.Ij0\u0012=,\u0015p$\u0002>g\u0004t,\u0004;=Iy5\b{/\u0002y1\u0014',Iu*\u0005 %\u00026\b\u000e1<\u000b}";
      j[48] = "\u0015O\u001f0t\u001c`o\u0014?eS\u001dw\u00078l\u001au";
      j[49] = "\u001aZ\b-cB3c\u00147a\u001e)w\u00044*\u000f.d\u0002qw\t5b\u000e1cB\u0012s\u0013+m\u0002&-";
      j[50] = "\u001eF>C)_E\u000b7KPTAV\\\u001f`V\u001e\u0007 \\\"@N:";
      j[51] = "NM\u0001\u007f\u000b/\u001eOSz5s\u000e\u000e\u000b'N\u001eKK\u001d3Rb\u001c\u0018\u001ey5$\u001a\u0014\t$\blJ\t\\C";
      j[52] = "\u000f\"\\\u0019y$\u0002g\u0005XBt2$\u0005P>!\u000b`Z\u00170\u001d\f\"\u0004\u0015~$H}C\u001bB";
      j[53] = "\u0004?C\u000b\"\u000e_,\u0006\u000b\u001b\nF;Y\f}\u0000;wC\\qTU?O\\|m\u0004(\u0000\tjU\u0000~S\u001d\u001bRC9[Tx\tP|[m";
      j[54] = ";6R\u0012\u007f9t1\n\u0002\u0000fg#l\u0012dtg_\u000eC\u007fym#Y\u0010|3\n";
      j[55] = "G@0:-W\u000eS(bVX\u001bE\u0007m2J\u001bc\u0016NV\b\u0019\u0004=un\fOW)\u0004";
      j[56] = "\u000bu\u0014.\u001e\u0001\rnZ(.\u0000\u0006b@#yWY?\u001bOU\u0012\u000euMrP\fXq";
      j[57] = "?C'\u00191v2\u0006~X\n\u0557\u0002Bx\n6q3\u0012zX3";
      j[58] = "bH\u0013NO9cOGG+2eN\u0012K|e?\u001dH'M7aJ\u0012BL05C";
      j[59] = "|JHi%r{FOb\u0015-wGO5y\u001f#\u0003\u0010i\u0015' AH x8sTKR";
      j[60] = "0$\u000bth[he\u001c;\f@>:\u001e(eL\u00074\u001e8a*c0\u001d.k\u0017+`\u0000{\f";
      j[61] = "x8M\u0012*\u0002+d\u000fC\u0010\\s5\u0019\u0014G\u000b)eDx{\u000eca\u0010\u001d*\\} ";
      j[62] = "\u0012[\u0011l_\u0019\u0014PUe \n\u0018V\rbw]I\u0007S\u000e\u001a\t\u001eP\u000e3RY\u0003\u0005";
      j[63] = "-}pTv\u000b884\u0003\u0019\u0004.:\u0012\u0004\u007f\u0007.<%\u0013\u0019R?$/\u0010\u007f\tr-'i";
      j[64] = "\u0012q3bd\r\u0015m>c_\u0003\u0012`4y31F,k/of\u0015|dteVF &%_";
      j[65] = "''\u0010<n|!<^:^}*0D1\t*tc\u001d]9~*cO<:,w%";
      j[66] = "x>,\u007f;Yu{u>\u0000ШEh$`}\u000f%|$~z";
      j[67] = "<\u0001XA\fco]\u001a\u00106=7\f\fGajm\\R+]o'X\u0005N\f=9\u0019";
      j[68] = "\u000fZuxJf_X'}t2[\u0018v#\u0018\u0000\u000f\\,zOW\t\u000b+ \u0005o\r]x4t";
      j[69] = "\u0010\u0003K\u0019\"J\u000fP^\u001aPB\u0012EQ\u0019<pF\u0001\u0001OP_\u0002\u0001\tD*\u0018\u0001W\n~k\u0017\u0010\u0000\f\u0002(U\u0006P1";
      j[70] = "\"A?O0(7\u0004{\u0018_'!\u0006B\u001b#2-\n\\\u000e6#/zh\u000e/*3\u00056\u000f;pL";
      j[71] = "Ac.:h!I0h/\u0012&Xc4.Eq\u00025jBj%Gv*+bv\u0001c";
      j[72] = "\u000e<%vZ\u0016V}29>\u0019\u000e!)*y\tg\u007f9 U\u0000Z7i=\u0000g\u000e<%vZ\u0016V}29>";
      j[73] = "/(\u0013Mcvk*\t\t\u001dw8$\nUqEla[\u000f'\u0012lf\t\u000e##<d[\u000b\u001d(8?\u0001U `h\"T2";
      j[74] = "\u007f\\\u007fKA\u001er\u0019&\nzҒBUgRD\\\"\u001ctJ\u001c";
      j[75] = "\u001f\u001c\t1}ZD\u000fL1DFA\u0018\u0017\u0019%]DdH8y]Q\\Ln*I [\u000f)\"\u0000C\u0000\u001cl\"9";
      j[76] = "\b}OK\u000b\u0016\u000fqH@;I\u0003pH\u0017W{W4\u0018I;GR}\u0011\u001d^\u0016\u0000cPpP\u0010\u001f5E\u0015\u0001B\u0001t(\u001b\u0007]WaMJUC\u0016\fCLJ\u0015\u0003i\u0012\u001eTTng\u0014\u0001\u0002A\u000b6F\u001fC,\u00050YIVITbG\b;CTvO\u0002V\\\u0007cLp";
      j[77] = "s\u0000~Q\u001e\u0010g\u0000`Vq\u0011{\u0002kA\u0014\u001d{\u0015xHq\u001b!\u0018(A\u0014Js\u0006i,\u001f\u0019r\u0014~L\u000b\u0019l\u0013\u0011";
      j[78] = "\tPa^\u007f~\u000fK/XO\u007f\u0004G5S\u0018(Z\u0015j?-!YKkR~,\u0017\u0013";
      j[79] = "<>\u0004\u0006Oz.6\u0007W-v;:\u0012\u0017sq; \u0016k\u001dfn7B\u0005Ujn:{";
      j[80] = "\u0016C46\u001e\u0004SL05z\nG\u000155\u00168\u0013Eln@oAA$k\u0017\n\u0010\u0013:*z\u0004\u0016\fl?\u001fUD\u0012-R\u0011S[D87@\u0001E\u0005UnD\u000eN\u0019>+K\nM}";
      j[81] = "1='\u0017Nzb0iOtr>q{\u0011\u0018@j<'OD\u001753wID&\"bxv";
      j[82] = "'vK\u001c\u001b]$;HM\"D9oV\\ZQ9kVLS8|i\rCS\u0000x?^W\"\b=7Z\u001eL@17W'\u001dW~bA\u001f\u0019\u0001-v0";
      j[83] = "\u0016mWVAZZfUD<Nk|KM\u0000[\u0012~T]\u0003b\n|A\u001a\u0005\u001b\bcQ\u0019<";
      j[84] = "sv\u001aGK\u0010d'\u0015x\u001eLi(\u0011\u0014,\u0018$sLH{\u0018++JFJH)yOx";
      j[85] = "d{kL+G?6bDRZ0{EF*]=[dP.!gjn@5\u001c/:s\u0015R\u001amh0\u0016.Y/~`+";
      j[86] = "\u001c$N\u0002\fMY+J\u0001hCMfO\u0001\u0004q\u0019\"\u0016[S&\u001c$N\u0002\fMY+J\u0001h";
      j[87] = "\b\u007f#\u0003e\u0000\u0005:zB^҈5y=\u000fg\tR$+\u00012";
      j[88] = "m\u0003tp\u0019\u0017=\u0001&u'C9Aw+Kqm\u0005-r\u001f&kR*(V\u001eo\u0004y<'";
      j[89] = "s\u0018t\u001bJ+v\u0002w\u001b$*g\u000fp\u0002H\u00180M*]\u0018Oh\t!\u0019C\u007fj\u001ca\u000b$";
      j[90] = "%PV~?#e[DaEnZ^Hqy{#\\WazB;^B&|;9AR%E";
      j[91] = "\"-\u0016.c&=~\u0003-\u0011&4j\u0005-jKq/\u00139v7&|\u0010s\u0011q p\u0007.,9pmRI";
      j[92] = "\u001d\u0010\u0010\u0015P@T\u0003\bM+[A\u0015%KFEA2\bM@ \u0016\u0004\u001e@L\u001d^T\u0003\u0015+\u0011U\u0000GPKXF\u0018\u001f+";
      j[93] = "\u0003JG4\tu\u0004F@?9*\bG@hU\u0018\\\u0003\u001059 _AG}T?\fTD\u000fVu\u001f\\RbI&\n_ iR*\f_EhU~\u0005;O5C(\u0017VPfV+e";
      j[94] = "'?\r\u001f\u0004g4zCU}~5,\u0012\u0015\u0001i\"\u0018\u001e\u0012\u0001e>,\bn\f>#/\u0017\u001fD|i(sUMka~\u000f\u0016\u000f}1C";
      j[95] = "r\u001ba-y}t\u0000/+Iws\u001d1+%E'\\otI\u007fs\u0006-w\"xo\u000b,L";
      j[96] = "`n,\u0013\u001e}32nB$#kcx\u0015st13$yOq{7q\u001c\u001e#ev";
      j[97] = "\u000f<\u00170\fy_>E52-[~\u0014k^\u001f\u000f:L=\tH\n<\u0015hV#O3\u0011k2q\baH2\u0003!\n3M\f";
      j[98] = "\u00044YS\u000fK\u000bg\u001c\u0011wm7\u0018i%-7\u00044YS\u000fK\u000bg\u001c\u0011";
      j[99] = "d\u001c25t\\v\u00141d\u0016@n\u001b05QP\u0007O3i|\u0007i\u0007?iq>d\u001c25t\\v\u00141d\u0016";
      j[100] = "Qf\u001d\u0002.@\n+\u0014\nWJ\u0012s\u0000>7O\u0010w\u007f\nm\\\u000fh\u0012\u0015>I\f\u001a\u0014Y&\u001f\u0005\u007fE\u000b8^hqC\u0014nK\r \u0011\n/&\u0003&\u000e\\:CRt\u0010\u001dW\u0019\u0010d\u0019\\4B\u0003!\u0019el\u0016\u0007#B\u0019/T\u0011s\u007f";
      j[101] = "h<'UF\u00053q.]?\t</$T?\f-0'M@R,$}2\u0004S>yxNG\u0011()E";
      j[102] = "XgY;^/[5\u0004}1+RvXb]\u0019\u00065\u00075\nNGgF}K'O4\u0000h1";
      j[103] = "t/\u001aRb\u007fyjC\u0013Y³IxAX>4$g\u0012M=";
      j[104] = "SJ?-qeF\u0018\"w\npD]0rfB\u0019\u001aj-\n,\u0017Bl+;|\u0015\u0010i\u0015s~M_>qvdN_P";
      j[105] = "\";\u001b\u001a7`1~UPNj1+,\u000f/j&*\u001ek>\u007fa'\u000eS,{?)eP~ldz\u0019\u0013<z4G";
      j[106] = "#g_J):2k\u0007ZSԉCgZAo\u007f:eEQlF";
      j[107] = "b&65\u001a.g<55t/v12,\u0018\u001d!shrIJ! 5 \u0013wip(ut";
      j[108] = "_\u0015r\u001c\u0006SY\u000e<\u001a6RR\u0002&\u0011a\u0005\r^z}]\\K\r=\u0000[W\u000f\u0004";
      j[109] = "h2LR\u0016Ym(ORxX|%HK\u0014j+g\u0012\u0015H=m?OW\u001f_n6AIx\u0004/:\u0014\u0012IT-h\u0011,\u0017\u0007k>ZA\bT~=(";
      j[110] = "\u0004yt\u000e\u001c;\u0011+iTg.\u0013n{Q\u000b\u001cN,!\u000fg1\u000ekdH\u0003u\fq 6";
      j[111] = "\n9 a@7\flrg'-\u001a}|?K\u001fN>#g\u0018HN?\u007fd\u0019y\u001e=-a'";
      j[112] = "Nrc=T%C7:|oЉs(x|\u0013{C*m<\u0001";
      j[113] = "t\u0001f)|G)\u0016< FN|\u0011\\= Y|\u0017L4!^r*{,\"Tw\u0000\u0006j+Rz\n;\"{O/m=`)\f,\u0011~\"?\\\u0011";
      j[114] = "\u0011\b\u000e5J\u0015\u001cH\u00179q\u001f\u0019t\u00103A\u001bB\u001b\u0016(\u000f\u001d";
      j[115] = "~w&R\tps2\u007f\u00132лCq8^\u000by$,.P^";
      j[116] = ":\"UNX\u00027g\f\u000fcϳ\u0007u\u000eD\u0004Ijj]Q\u0007";
      j[117] = "fUxsSL6W*vm\u00182\u0017{(\u0001*fS!qQ}`\u0004&+\u001cEdRu?m";
   }

   private static Class D(long var0, long var2) {
      Class var5 = null;
      int var4 = C(var0, var2);
      Object var6 = j[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(k[var4]);
            j[var4] = var5;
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
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = k[var4];
         int var7 = var6.indexOf(8);
         Class var8 = D(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = D(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = o(var12, var10, var11);
            if (var13 != null) {
               j[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = p(var14[var15], var10, var11);
                  if (var13 != null) {
                     j[var4] = var13;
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
               var12 = D(408820814215382L, 0L);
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
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = k[var4];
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
               j[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = D(408820814215382L, 0L);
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
                     j[var4] = var19;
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
               var23 = D(408820814215382L, 0L);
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
         if (var8 != 'F' && var8 != 'H' && var8 != 205 && var8 != 242) {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 234) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 212) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'F') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'H') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 205) {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_AF9E7C" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
