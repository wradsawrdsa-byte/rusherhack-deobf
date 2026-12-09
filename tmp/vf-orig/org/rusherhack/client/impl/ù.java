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
import org.rusherhack.client.api.accessors.render.IMixinGameRenderer;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.command.arg.BlockReference;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Pair;
import org.rusherhack.local.LocalAccess;

public final class ù extends ToggleableModule {
   private class_265 ý;
   private class_2338 Ԑ;
   private class_265 π;
   private final BooleanSetting ҹ;
   private class_2248 Н;
   private final NumberSetting<Float> р;
   private final BooleanSetting Ѻ;
   private final ColorSetting ҽ;
   private static final long a = yd.a(3173147609196615995L, -6418208326280531992L, MethodHandles.lookup().lookupClass()).a(135920121150849L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map i;
   private static final Object[] j = new Object[118];
   private static final String[] k = new String[118];

   public void onEnable() {
      long var1 = a ^ 128158560790785L;
      IMixinGameRenderer var10000 = (IMixinGameRenderer)e<"F">(e<"Í">(-4366370817082310144L, var1), -4366063145741241650L, var1);
      int var10001 = 3 >> 2;
      boolean var10003 = true;
      e<"ê">(var10000, (var10001 != 0), -4366448257436762098L, var1);
   }

   @Subscribe
   private void L(EventUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/ù.a J
      // 003: ldc2_w 32381116163005
      // 006: lxor
      // 007: lstore 2
      // 008: aload 0
      // 009: astore 5
      // 00b: ldc2_w 5322094896515762364
      // 00e: lload 2
      // 00f: invokedynamic Í (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 014: ldc2_w 5316852673263692102
      // 017: lload 2
      // 018: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01d: astore 1
      // 01e: ldc2_w 5322663733713843894
      // 021: lload 2
      // 022: invokedynamic Ô (JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 027: ldc2_w 5322094896515762364
      // 02a: lload 2
      // 02b: invokedynamic Í (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 030: ldc2_w 5320738813607541879
      // 033: lload 2
      // 034: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_239; bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 039: astore 0
      // 03a: astore 4
      // 03c: aload 4
      // 03e: ifnull 0d9
      // 041: aload 1
      // 042: ifnull 09d
      // 045: goto 052
      // 048: ldc2_w 5317180016320405851
      // 04b: lload 2
      // 04c: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 051: athrow
      // 052: aload 0
      // 053: aload 4
      // 055: ifnull 076
      // 058: goto 065
      // 05b: ldc2_w 5317180016320405851
      // 05e: lload 2
      // 05f: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 064: athrow
      // 065: ifnull 09d
      // 068: goto 075
      // 06b: ldc2_w 5317180016320405851
      // 06e: lload 2
      // 06f: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074: athrow
      // 075: aload 0
      // 076: aload 4
      // 078: ifnull 0db
      // 07b: ldc2_w 5322960049950325162
      // 07e: lload 2
      // 07f: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_239$class_240; bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 084: ldc2_w 5320581350231491719
      // 087: lload 2
      // 088: invokedynamic Í (JJ)Lnet/minecraft/class_239$class_240; bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: if_acmpeq 0da
      // 090: goto 09d
      // 093: ldc2_w 5317180016320405851
      // 096: lload 2
      // 097: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: athrow
      // 09d: aload 5
      // 09f: aconst_null
      // 0a0: dup
      // 0a1: aload 5
      // 0a3: dup_x1
      // 0a4: aload 5
      // 0a6: aconst_null
      // 0a7: dup_x1
      // 0a8: ldc2_w 5322901755352485580
      // 0ab: lload 2
      // 0ac: invokedynamic H (Ljava/lang/Object;Lnet/minecraft/class_265;JJ)V bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1: ldc2_w 5316828211677041848
      // 0b4: lload 2
      // 0b5: invokedynamic H (Ljava/lang/Object;Lnet/minecraft/class_2338;JJ)V bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba: ldc2_w 5321985726055074548
      // 0bd: lload 2
      // 0be: invokedynamic H (Ljava/lang/Object;Lnet/minecraft/class_2248;JJ)V bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: ldc2_w 5321644356851194408
      // 0c6: lload 2
      // 0c7: invokedynamic H (Ljava/lang/Object;Lnet/minecraft/class_265;JJ)V bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc: goto 0d9
      // 0cf: ldc2_w 5317180016320405851
      // 0d2: lload 2
      // 0d3: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: athrow
      // 0d9: return
      // 0da: aload 0
      // 0db: checkcast net/minecraft/class_3965
      // 0de: ldc2_w 5322314939566215695
      // 0e1: lload 2
      // 0e2: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: astore 0
      // 0e8: aload 1
      // 0e9: aload 0
      // 0ea: ldc2_w 5322549974861371771
      // 0ed: lload 2
      // 0ee: invokedynamic ê (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3: dup
      // 0f4: astore 7
      // 0f6: aload 1
      // 0f7: aload 0
      // 0f8: ldc2_w 5322178179566059664
      // 0fb: lload 2
      // 0fc: invokedynamic ê (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_265; bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: astore 6
      // 103: aload 0
      // 104: aload 5
      // 106: ldc2_w 5316828211677041848
      // 109: lload 2
      // 10a: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: ldc2_w 5317524683886722688
      // 112: lload 2
      // 113: invokedynamic ê (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 118: aload 4
      // 11a: ifnull 20d
      // 11d: ifeq 1ce
      // 120: goto 12d
      // 123: ldc2_w 5317180016320405851
      // 126: lload 2
      // 127: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12c: athrow
      // 12d: aload 7
      // 12f: ldc2_w 5319099460595726522
      // 132: lload 2
      // 133: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_2248; bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 138: aload 5
      // 13a: ldc2_w 5321985726055074548
      // 13d: lload 2
      // 13e: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_2248; bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 143: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 146: aload 4
      // 148: ifnull 20d
      // 14b: goto 158
      // 14e: ldc2_w 5317180016320405851
      // 151: lload 2
      // 152: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 157: athrow
      // 158: ifeq 1ce
      // 15b: goto 168
      // 15e: ldc2_w 5317180016320405851
      // 161: lload 2
      // 162: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 167: athrow
      // 168: aload 5
      // 16a: aload 4
      // 16c: ifnull 1d0
      // 16f: goto 17c
      // 172: ldc2_w 5317180016320405851
      // 175: lload 2
      // 176: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17b: athrow
      // 17c: ldc2_w 5321644356851194408
      // 17f: lload 2
      // 180: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_265; bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 185: ifnull 1ce
      // 188: goto 195
      // 18b: ldc2_w 5317180016320405851
      // 18e: lload 2
      // 18f: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 194: athrow
      // 195: aload 5
      // 197: ldc2_w 5321644356851194408
      // 19a: lload 2
      // 19b: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_265; bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a0: aload 6
      // 1a2: ldc2_w 5319239237449109917
      // 1a5: lload 2
      // 1a6: invokedynamic ê (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ab: aload 4
      // 1ad: ifnull 20d
      // 1b0: goto 1bd
      // 1b3: ldc2_w 5317180016320405851
      // 1b6: lload 2
      // 1b7: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bc: athrow
      // 1bd: ifeq 1ce
      // 1c0: goto 1cd
      // 1c3: ldc2_w 5317180016320405851
      // 1c6: lload 2
      // 1c7: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cc: athrow
      // 1cd: return
      // 1ce: aload 5
      // 1d0: aload 7
      // 1d2: aload 5
      // 1d4: aload 0
      // 1d5: ldc2_w 5316828211677041848
      // 1d8: lload 2
      // 1d9: invokedynamic H (Ljava/lang/Object;Lnet/minecraft/class_2338;JJ)V bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1de: ldc2_w 5319099460595726522
      // 1e1: lload 2
      // 1e2: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_2248; bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e7: ldc2_w 5321985726055074548
      // 1ea: lload 2
      // 1eb: invokedynamic H (Ljava/lang/Object;Lnet/minecraft/class_2248;JJ)V bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f0: aload 4
      // 1f2: ifnull 272
      // 1f5: aload 7
      // 1f7: ldc2_w 5322608563302498463
      // 1fa: lload 2
      // 1fb: invokedynamic ê (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 200: goto 20d
      // 203: ldc2_w 5317180016320405851
      // 206: lload 2
      // 207: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20c: athrow
      // 20d: ifne 246
      // 210: aload 1
      // 211: ldc2_w 5322403600368288558
      // 214: lload 2
      // 215: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_2784; bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21a: aload 0
      // 21b: ldc2_w 5320181915430824322
      // 21e: lload 2
      // 21f: invokedynamic ê (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 224: aload 4
      // 226: ifnull 286
      // 229: goto 236
      // 22c: ldc2_w 5317180016320405851
      // 22f: lload 2
      // 230: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 235: athrow
      // 236: ifne 273
      // 239: goto 246
      // 23c: ldc2_w 5317180016320405851
      // 23f: lload 2
      // 240: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 245: athrow
      // 246: aload 5
      // 248: dup
      // 249: ldc2_w 5316964566323539638
      // 24c: lload 2
      // 24d: invokedynamic Ô (JJ)Lnet/minecraft/class_265; bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 252: dup_x1
      // 253: ldc2_w 5322901755352485580
      // 256: lload 2
      // 257: invokedynamic H (Ljava/lang/Object;Lnet/minecraft/class_265;JJ)V bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25c: ldc2_w 5321644356851194408
      // 25f: lload 2
      // 260: invokedynamic H (Ljava/lang/Object;Lnet/minecraft/class_265;JJ)V bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 265: goto 272
      // 268: ldc2_w 5317180016320405851
      // 26b: lload 2
      // 26c: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 271: athrow
      // 272: return
      // 273: aload 5
      // 275: aload 6
      // 277: ldc2_w 5321644356851194408
      // 27a: lload 2
      // 27b: invokedynamic H (Ljava/lang/Object;Lnet/minecraft/class_265;JJ)V bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 280: bipush 4
      // 281: bipush 5
      // 282: ixor
      // 283: dup
      // 284: dup
      // 285: pop2
      // 286: anewarray 177
      // 289: bipush 1
      // 28a: dup
      // 28b: pop2
      // 28c: dup
      // 28d: bipush 5
      // 28e: bipush 3
      // 28f: ishr
      // 290: bipush 1
      // 291: dup
      // 292: pop2
      // 293: ldc2_w 5316964566323539638
      // 296: lload 2
      // 297: invokedynamic Ô (JJ)Lnet/minecraft/class_265; bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29c: aastore
      // 29d: astore 1
      // 29e: aload 6
      // 2a0: aload 1
      // 2a1: invokedynamic consume ([Lnet/minecraft/class_265;)Lnet/minecraft/class_259$class_260; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (DDDDDD)V, org/rusherhack/client/impl/ù.lambda$onUpdate$0 ([Lnet/minecraft/class_265;DDDDDD)V, (DDDDDD)V ]
      // 2a6: ldc2_w 5320449193861828516
      // 2a9: lload 2
      // 2aa: invokedynamic ê (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2af: aload 1
      // 2b0: bipush 2
      // 2b1: bipush 5
      // 2b2: iand
      // 2b3: bipush 1
      // 2b4: dup
      // 2b5: pop2
      // 2b6: aaload
      // 2b7: astore 6
      // 2b9: aload 5
      // 2bb: aload 6
      // 2bd: ldc2_w 5322901755352485580
      // 2c0: lload 2
      // 2c1: invokedynamic H (Ljava/lang/Object;Lnet/minecraft/class_265;JJ)V bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c6: return
      // try (24 -> 28): 29 net/minecraft/class_151
      // try (26 -> 36): 37 net/minecraft/class_151
      // try (33 -> 42): 43 net/minecraft/class_151
      // try (48 -> 57): 58 net/minecraft/class_151
      // try (50 -> 82): 83 net/minecraft/class_151
      // try (107 -> 118): 119 net/minecraft/class_151
      // try (117 -> 134): 135 net/minecraft/class_151
      // try (123 -> 140): 141 net/minecraft/class_151
      // try (139 -> 148): 149 net/minecraft/class_151
      // try (145 -> 157): 158 net/minecraft/class_151
      // try (153 -> 172): 173 net/minecraft/class_151
      // try (162 -> 178): 179 net/minecraft/class_151
      // try (185 -> 203): 204 net/minecraft/class_151
      // try (208 -> 219): 220 net/minecraft/class_151
      // try (209 -> 225): 226 net/minecraft/class_151
      // try (224 -> 242): 243 net/minecraft/class_151
   }

   @Subscribe(priority = 400)
   private void ɘ(EventRender3D param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/ù.a J
      // 003: ldc2_w 111437219087295
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -6206067636037953868
      // 00b: lload 2
      // 00c: invokedynamic Ô (JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 4
      // 013: aload 0
      // 014: astore 5
      // 016: ldc2_w -6207762149976364866
      // 019: lload 2
      // 01a: invokedynamic Í (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01f: ldc2_w -6206454428544412491
      // 022: lload 2
      // 023: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_315; bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 028: ldc2_w -6211970386071567524
      // 02b: lload 2
      // 02c: invokedynamic F (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 031: ifeq 03f
      // 034: return
      // 035: ldc2_w -6212694626916925095
      // 038: lload 2
      // 039: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03e: athrow
      // 03f: aload 5
      // 041: aload 4
      // 043: ifnull 06e
      // 046: ldc2_w -6206867540893733170
      // 049: lload 2
      // 04a: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_265; bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04f: ifnull 0a7
      // 052: goto 05f
      // 055: ldc2_w -6212694626916925095
      // 058: lload 2
      // 059: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05e: athrow
      // 05f: aload 5
      // 061: goto 06e
      // 064: ldc2_w -6212694626916925095
      // 067: lload 2
      // 068: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d: athrow
      // 06e: aload 4
      // 070: ifnull 09b
      // 073: ldc2_w -6211779743461673798
      // 076: lload 2
      // 077: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c: ifnull 0a7
      // 07f: goto 08c
      // 082: ldc2_w -6212694626916925095
      // 085: lload 2
      // 086: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: athrow
      // 08c: aload 5
      // 08e: goto 09b
      // 091: ldc2_w -6212694626916925095
      // 094: lload 2
      // 095: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09a: athrow
      // 09b: ldc2_w -6207924045657101578
      // 09e: lload 2
      // 09f: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_2248; bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a4: ifnonnull 0b2
      // 0a7: return
      // 0a8: ldc2_w -6212694626916925095
      // 0ab: lload 2
      // 0ac: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1: athrow
      // 0b2: aload 1
      // 0b3: ldc2_w -6211880225743782989
      // 0b6: lload 2
      // 0b7: invokedynamic ê (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/IRenderer3D; bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc: astore 8
      // 0be: aload 5
      // 0c0: ldc2_w -6210209609643500924
      // 0c3: lload 2
      // 0c4: invokedynamic F (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c9: ldc2_w -6212560571590004925
      // 0cc: lload 2
      // 0cd: invokedynamic ê (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2: checkcast java/lang/Boolean
      // 0d5: ldc2_w -6212118782334926961
      // 0d8: lload 2
      // 0d9: invokedynamic ê (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de: istore 7
      // 0e0: aload 5
      // 0e2: ldc2_w -6211779743461673798
      // 0e5: lload 2
      // 0e6: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb: astore 6
      // 0ed: ldc2_w -6207762149976364866
      // 0f0: lload 2
      // 0f1: invokedynamic Í (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f6: ldc2_w -6208579987699836816
      // 0f9: lload 2
      // 0fa: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_757; bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff: ldc2_w -6210048243559322900
      // 102: lload 2
      // 103: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_4184; bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 108: ldc2_w -6210449864602574836
      // 10b: lload 2
      // 10c: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 111: astore 0
      // 112: ldc2_w -6207762149976364866
      // 115: lload 2
      // 116: invokedynamic Í (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b: ldc2_w -6209633480129274109
      // 11e: lload 2
      // 11f: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_1297; bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 124: ldc2_w -6209033149392758596
      // 127: lload 2
      // 128: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12d: astore 9
      // 12f: aload 0
      // 130: aload 6
      // 132: ldc2_w -6212191578006053246
      // 135: lload 2
      // 136: invokedynamic ê (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13b: aload 4
      // 13d: ifnull 1b7
      // 140: ifne 1ba
      // 143: goto 150
      // 146: ldc2_w -6212694626916925095
      // 149: lload 2
      // 14a: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14f: athrow
      // 150: aload 0
      // 151: aload 9
      // 153: ldc2_w -6208808778235781172
      // 156: lload 2
      // 157: invokedynamic F (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15c: aload 9
      // 15e: ldc2_w -6212047672466800463
      // 161: lload 2
      // 162: invokedynamic F (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 167: aload 9
      // 169: ldc2_w -6206785579711483895
      // 16c: lload 2
      // 16d: invokedynamic F (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 172: ldc2_w -6210147778839370550
      // 175: lload 2
      // 176: invokedynamic Ô (DDDJJ)Lnet/minecraft/class_2350; bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17b: ldc2_w -6210318305775691414
      // 17e: lload 2
      // 17f: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_2350; bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 184: ldc2_w -6206713887892008771
      // 187: lload 2
      // 188: invokedynamic ê (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18d: aload 4
      // 18f: ifnull 1cf
      // 192: goto 19f
      // 195: ldc2_w -6212694626916925095
      // 198: lload 2
      // 199: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19e: athrow
      // 19f: aload 6
      // 1a1: ldc2_w -6212191578006053246
      // 1a4: lload 2
      // 1a5: invokedynamic ê (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1aa: goto 1b7
      // 1ad: ldc2_w -6212694626916925095
      // 1b0: lload 2
      // 1b1: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b6: athrow
      // 1b7: ifeq 1bb
      // 1ba: return
      // 1bb: aload 5
      // 1bd: ldc2_w -6208907671853355732
      // 1c0: lload 2
      // 1c1: invokedynamic F (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c6: ldc2_w -6212560571590004925
      // 1c9: lload 2
      // 1ca: invokedynamic ê (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cf: checkcast java/lang/Float
      // 1d2: ldc2_w -6208496418204892665
      // 1d5: lload 2
      // 1d6: invokedynamic ê (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1db: aload 5
      // 1dd: ldc2_w -6208331275372701954
      // 1e0: lload 2
      // 1e1: invokedynamic F (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/setting/ColorSetting; bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e6: ldc2_w -6212473447529386443
      // 1e9: lload 2
      // 1ea: invokedynamic ê (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ef: fconst_1
      // 1f0: ldc2_w -6210029862572523246
      // 1f3: lload 2
      // 1f4: invokedynamic Ô (IFJJ)I bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f9: ldc2_w -6212632912561029189
      // 1fc: lload 2
      // 1fd: invokedynamic Ô (FIJJ)Lorg/rusherhack/client/api/render/DrawMode; bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 202: astore 0
      // 203: aload 4
      // 205: ifnull 2be
      // 208: aload 5
      // 20a: ldc2_w -6207703959561731694
      // 20d: lload 2
      // 20e: invokedynamic F (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 213: ldc2_w -6212560571590004925
      // 216: lload 2
      // 217: invokedynamic ê (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21c: checkcast java/lang/Boolean
      // 21f: ldc2_w -6212118782334926961
      // 222: lload 2
      // 223: invokedynamic ê (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 228: ifeq 257
      // 22b: goto 238
      // 22e: ldc2_w -6212694626916925095
      // 231: lload 2
      // 232: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 237: athrow
      // 238: aload 0
      // 239: aload 5
      // 23b: ldc2_w -6208331275372701954
      // 23e: lload 2
      // 23f: invokedynamic F (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/setting/ColorSetting; bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 244: ldc2_w -6212473447529386443
      // 247: lload 2
      // 248: invokedynamic ê (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24d: ldc2_w -6208220433988300812
      // 250: lload 2
      // 251: invokedynamic ê (Ljava/lang/Object;IJJ)Lorg/rusherhack/client/api/render/DrawMode; bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 256: astore 0
      // 257: aload 8
      // 259: aload 5
      // 25b: aload 8
      // 25d: dup_x1
      // 25e: iload 7
      // 260: aload 8
      // 262: aload 1
      // 263: ldc2_w -6209149185028269430
      // 266: lload 2
      // 267: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_4587; bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26c: ldc2_w -6207009971032973468
      // 26f: lload 2
      // 270: invokedynamic ê (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 275: ldc2_w -6210350960904383102
      // 278: lload 2
      // 279: invokedynamic ê (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27e: ldc2_w -6206867540893733170
      // 281: lload 2
      // 282: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_265; bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 287: aload 6
      // 289: ldc2_w -6209329438975105989
      // 28c: lload 2
      // 28d: invokedynamic ê (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 292: i2d
      // 293: aload 6
      // 295: ldc2_w -6208138825151949238
      // 298: lload 2
      // 299: invokedynamic ê (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29e: i2d
      // 29f: aload 6
      // 2a1: ldc2_w -6209595191923673860
      // 2a4: lload 2
      // 2a5: invokedynamic ê (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2aa: i2d
      // 2ab: aload 0
      // 2ac: ldc2_w -6207035976043270629
      // 2af: lload 2
      // 2b0: invokedynamic ê (Ljava/lang/Object;Ljava/lang/Object;DDDLjava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b5: ldc2_w -6212288329773038217
      // 2b8: lload 2
      // 2b9: invokedynamic ê (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/ù.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2be: return
      // try (10 -> 21): 21 net/minecraft/class_151
      // try (25 -> 32): 33 net/minecraft/class_151
      // try (28 -> 38): 39 net/minecraft/class_151
      // try (43 -> 49): 50 net/minecraft/class_151
      // try (45 -> 55): 56 net/minecraft/class_151
      // try (60 -> 65): 65 net/minecraft/class_151
      // try (114 -> 122): 123 net/minecraft/class_151
      // try (121 -> 151): 152 net/minecraft/class_151
      // try (127 -> 160): 161 net/minecraft/class_151
      // try (193 -> 207): 208 net/minecraft/class_151
   }

   public void onDisable() {
      long var1 = a ^ 100209159744544L;
      IMixinGameRenderer var10000 = (IMixinGameRenderer)e<"F">(e<"Í">(-4159453257681451231L, var1), -4158635415629711377L, var1);
      int var10003 = 2 ^ 3;
      e<"ê">(var10000, true ^ true, -4159516408742886097L, var1);
   }

   public ù() {
      long var1 = a ^ 73642920676065L;
      int var10001 = 4 ^ 5;
      super(BlockReference.$(c<"g">(2384, 3106617422681134713L ^ var1)), Pair.$(c<"g">(31672, 336137242330506388L ^ var1)), e<"Í">(-2268792695141261093L, var1));
      this.р = e<"ê">(
         new NumberSetting(
            e<"Ô">(c<"g">(6513, 5652530236837578332L ^ var1), -2265995398863709708L, var1),
            e<"Ô">(c<"g">(12090, 5360474700207517712L ^ var1), -2265321793012138263L, var1),
            e<"Ô">(1.5F, -2268710689743078697L, var1),
            e<"Ô">(0.1F, -2268710689743078697L, var1),
            e<"Ô">(5.0F, -2268710689743078697L, var1)
         ),
         0.5,
         -2267477764370744918L,
         var1
      );
      String var10015 = e<"Ô">(c<"g">(30133, 644127969114466974L ^ var1), -2265995398863709708L, var1);
      int var10018 = 3 & 5;
      this.ҹ = new BooleanSetting(var10015, e<"Ô">(true & true, -2267226681226543007L, var1));
      String var10014 = e<"Ô">(c<"g">(17854, 4595082146867976849L ^ var1), -2265321793012138263L, var1);
      var10015 = e<"Ô">(c<"g">(27953, 3234238408485974546L ^ var1), -2265995398863709708L, var1);
      var10018 = 2 ^ 3;
      this.Ѻ = new BooleanSetting(var10014, var10015, e<"Ô">(true ^ true, -2267226681226543007L, var1));
      String var10013 = e<"Ô">(c<"g">(1018, 4338845918214675668L ^ var1), -2265321793012138263L, var1);
      int var10016 = 3 & 4;
      int var17 = 1;
      int var10017 = d<"f">(22837, 4031654052583248736L ^ var1);
      int var10019 = 1;
      var17 = d<"f">(24024, 3629719332997928846L ^ var1);
      boolean var10020 = true;
      var10019 = d<"f">(17208, 4709946958582712687L ^ var1);
      boolean var10021 = true;
      ColorSetting var10011 = new ColorSetting(var10013, new Color(var10016, var10017, var17, var10019));
      int var14 = 2 ^ 3;
      this.ҽ = e<"ê">(var10011, true ^ true, -2266400687903325732L, var1);
      e<"H">(this, null, -2269003353325623408L, var1);
      e<"H">(this, null, -2268098072584227980L, var1);
      e<"H">(this, null, -2263775008280756764L, var1);
      e<"H">(this, null, -2267806112684448856L, var1);
      int var10003 = 1;
      String[] var3 = new String[var10001];
      var10003 = true;
      var10003 = 3 & 4;
      int var10005 = 1;
      var3[var10003] = e<"Ô">(c<"g">(32462, 8114180154344612326L ^ var1), -2265995398863709708L, var1);
      e<"ê">(this, var3, -2269437332154802780L, var1);
      int var7 = 1;
      Setting[] var4 = new Setting[4];
      var7 = true;
      var7 = 3 ^ 3;
      var10005 = true;
      var4[var7] = e<"F">(this, -2266540974870043534L, var1);
      var10005 = 3 >> 1;
      var4[3 >> 1] = e<"F">(this, -2265661490063207462L, var1);
      boolean var12 = true;
      var4[2] = e<"F">(this, -2267587147895486260L, var1);
      var12 = true;
      var4[3] = e<"F">(this, -2267082773912281184L, var1);
      e<"ê">(this, var4, -2266239882797336356L, var1);
   }

   static {
      _clinit_done: {
      b();
      long var11 = a ^ 3510276223790L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)(var11 << var14 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[9];
      int var18 = 0;
      String var17 = " >\u0000Ð\u000eíðÖq\u0083ZàÓ\u000eL\u0012!¦@\u0012ý\u008byonú\u009d#f\u0081¯§0!\u000b\u001f½]=`\tØ»]`ìG_àÒÈ¸Q\u009aÉ@ß8övÕßx¡r\u009f\u0013\u0012\u0004a<Kk\"¢YL\u009aÔÐÂ\u0018\u0096\u0084È\\\u0002ár\u000eCzÉÑh)µd\u0017\u008aÅ\u0003wÉ\u000e\u0093\u0018\u001f´B\u009dT\u0005x\u0016`=`½QMsþómz\n4=¿9\u0010»ßª0\u0083ï\bî\t{¹f}V(\u0004\u0010\u008f\u000e}\u0081vHAëR(Ò\b\"Nxÿ \u008dm«5Ô¯¬á\u0094\u009f\u0019º\u000f±ÔSO\u0089¹Þ»°\u0088H\u001c\u000bÍXx°\u0095\u009e";
      int var19 = " >\u0000Ð\u000eíðÖq\u0083ZàÓ\u000eL\u0012!¦@\u0012ý\u008byonú\u009d#f\u0081¯§0!\u000b\u001f½]=`\tØ»]`ìG_àÒÈ¸Q\u009aÉ@ß8övÕßx¡r\u009f\u0013\u0012\u0004a<Kk\"¢YL\u009aÔÐÂ\u0018\u0096\u0084È\\\u0002ár\u000eCzÉÑh)µd\u0017\u008aÅ\u0003wÉ\u000e\u0093\u0018\u001f´B\u009dT\u0005x\u0016`=`½QMsþómz\n4=¿9\u0010»ßª0\u0083ï\bî\t{¹f}V(\u0004\u0010\u008f\u000e}\u0081vHAëR(Ò\b\"Nxÿ \u008dm«5Ô¯¬á\u0094\u009f\u0019º\u000f±ÔSO\u0089¹Þ»°\u0088H\u001c\u000bÍXx°\u0095\u009e".length();
      int var16 = 32;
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
                     var10003 = new byte[]{(byte)(var11 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var11 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[3];
                     int var3 = 0;
                     String var4 = "\u0092#\u0095úÑ¼x±U@úß\u0004ì¾\"\u00ad&örP¤íc";
                     int var5 = "\u0092#\u0095úÑ¼x±U@úß\u0004ì¾\"\u00ad&örP¤íc".length();
                     int var2 = 0;

                     do {
                        var10001 = var2;
                        var2 += 8;
                        int var7 = (int)var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        var10001 = var3++;
                        long var8 = (((Object[])var7)[0] & 255L) << 56 | (((Object[])var7)[1] & 255L) << 48 | (((Object[])var7)[2] & 255L) << 40 | (((Object[])var7)[3] & 255L) << 32 | (((Object[])var7)[4] & 255L) << 24 | (((Object[])var7)[5] & 255L) << 16 | (((Object[])var7)[6] & 255L) << 8 | ((Object[])var7)[7] & 255L;
                        int var10 = (int)var0.doFinal(new byte[]{(byte)(var8 >>> 56), (byte)(var8 >>> 48), (byte)(var8 >>> 40), (byte)(var8 >>> 32), (byte)(var8 >>> 24), (byte)(var8 >>> 16), (byte)(var8 >>> 8), (byte)var8});
                        long var10004 = (((Object[])var10)[0] & 255L) << 56 | (((Object[])var10)[1] & 255L) << 48 | (((Object[])var10)[2] & 255L) << 40 | (((Object[])var10)[3] & 255L) << 32 | (((Object[])var10)[4] & 255L) << 24 | (((Object[])var10)[5] & 255L) << 16 | (((Object[])var10)[6] & 255L) << 8 | ((Object[])var10)[7] & 255L;
                        int var38 = -1;
                        var6[var10001] = var10004;
                     } while (var2 < var5);

                     f = var6;
                     g = new Integer[3];
                     break _clinit_done;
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
                  var19 = "§g\u0001ªè2ÝíZ,¿*rn\u0089e\u008bù\u0092jç/\u0090¡*Ô«8¥\u0085¤w\u0010é°?:\u0000â\u0018\u0099\u00812iO67\u0006éü[ÅWh\u0003oÔ ¾$£áJ7HmD6¨¾\u0015\u000b¤ç\u009ca)´\u001b¹\u0093¶lø½¼:\u0097¾+\u0007x\rc)\u0018ZÀé¦Âf\u0002È\t(KÞ×è\u000b}5¿\u0091Õ\u0090G\u008dÁB\u0005ã#f[³*ûTê\u0097\"N\u007fH\u0005".length();
                  var16 = 64;
                  var23 = -1;
            }

            var24 = var17.substring(++var23, var23 + var16);
            var10001 = 0;
         }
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
            throw new RuntimeException("org/rusherhack/client/impl/ù", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)(var1 >>> 56);

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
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
         throw new RuntimeException("org/rusherhack/client/impl/ù" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 10956;
      if (g[var3] == null) {
         byte[] var4 = new byte[]{
            (byte)(var1 >>> 56),
            (byte)(var1 >>> 48),
            (byte)(var1 >>> 40),
            (byte)(var1 >>> 32),
            (byte)(var1 >>> 24),
            (byte)(var1 >>> 16),
            (byte)(var1 >>> 8),
            (byte)var1
         };
         long var5 = f[var3];
         byte[] var7 = new byte[]{
            (byte)(var5 >>> 56),
            (byte)(var5 >>> 48),
            (byte)(var5 >>> 40),
            (byte)(var5 >>> 32),
            (byte)(var5 >>> 24),
            (byte)(var5 >>> 16),
            (byte)(var5 >>> 8),
            (byte)var5
         };
         Long var8 = Thread.currentThread().threadId();
         Object[] var9 = (Object[])i.get(var8);

         int var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               i.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = (int)var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("org/rusherhack/client/impl/ù", var14);
         }

         int var15 = (((Object[])var10)[4] & 0xFF) << 24
            | (((Object[])var10)[5] & 0xFF) << 16
            | (((Object[])var10)[6] & 0xFF) << 8
            | ((Object[])var10)[7] & 0xFF;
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
         throw new RuntimeException("org/rusherhack/client/impl/ù" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int C(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (k[var4] != null) {
         return var4;
      }

      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      int var6 = 0;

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
      }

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

   private static Field E(long var0, long var2) {
      int var4 = C(var0, var2);
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      }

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
      }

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

   private static Method F(long var0, long var2) {
      int var4 = C(var0, var2);
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      }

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

   private static MethodHandle h(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      int var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 70 && var8 != 72 && var8 != 205 && var8 != 242) {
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
            if (var8 == 70) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 72) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 205) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments(var9, var3.parameterCount() - 2, long.class, long.class);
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
         throw new RuntimeException("org/rusherhack/client/impl/ù" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
