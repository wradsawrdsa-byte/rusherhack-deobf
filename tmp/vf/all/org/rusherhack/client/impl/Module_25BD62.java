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
import java.util.List;
import java.util.Map;
import java.util.function.BooleanSupplier;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2338.class_2339;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.notification.type.Notification;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.local.LocalAccess;

public final class Module_25BD62 extends ToggleableModule {
   private final BooleanSetting ʷ;
   private final NumberSetting<Float> б;
   private final BooleanSetting ί;
   private final ColorSetting ĕ;
   private final BooleanSetting ţ;
   private final NumberSetting<Float> ǉ;
   private final ColorSetting Ӗ;
   private final List<class_2338> Ǽ;
   private final NumberSetting<Float> ɮ;
   private final EnumSetting<Enum_E6BD02> Ҷ;
   private final NumberSetting<Float> Μ;
   private final List<class_2338> ӽ;
   private final NumberSetting<Float> Ľ;
   private final ColorSetting ɨ;
   private final List<class_2338> Å;
   private final ColorSetting ȃ;
   private final BooleanSetting ғ;
   private final NumberSetting<Float> Ά;
   private final ColorSetting ҥ;
   private final List<class_2338> ӌ;
   private final BooleanSetting ђ;
   private static final long a = C_D10D50.a(1954370651294929784L, -4350915548349157080L, MethodHandles.lookup().lookupClass()).a(262775485268359L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map i;
   private static final Object[] j = new Object[181];
   private static final String[] k = new String[181];

   @Subscribe
   private void Ê(EventUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_25BD62.a J
      // 003: ldc2_w 39371043723642
      // 006: lxor
      // 007: lstore 2
      // 008: aload 0
      // 009: astore 5
      // 00b: aload 5
      // 00d: ldc2_w 6945221097483682875
      // 010: lload 2
      // 011: invokedynamic g (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 016: aload 5
      // 018: invokedynamic test (Lorg/rusherhack/client/impl/Module_25BD62;)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, org/rusherhack/client/impl/Module_25BD62.lambda$onUpdate$0 (Lnet/minecraft/class_2338;)Z, (Lnet/minecraft/class_2338;)Z ]
      // 01d: ldc2_w 6946498694996087384
      // 020: lload 2
      // 021: pop2
      // 022: pop2
      // 023: checkcast java/util/function/Predicate
      // 026: invokeinterface java/util/Collection.removeIf (Ljava/util/function/Predicate;)Z 2
      // 02b: pop
      // 02c: ldc2_w 6944092004130245954
      // 02f: lload 2
      // 030: pop2
      // 031: pop2
      // 032: invokestatic org/rusherhack/client/impl/Ͱ.Շ ()Ljava/lang/String;
      // 035: aload 5
      // 037: ldc2_w 6948415933791950831
      // 03a: lload 2
      // 03b: invokedynamic g (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 040: aload 5
      // 042: invokedynamic test (Lorg/rusherhack/client/impl/Module_25BD62;)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, org/rusherhack/client/impl/Module_25BD62.lambda$onUpdate$1 (Lnet/minecraft/class_2338;)Z, (Lnet/minecraft/class_2338;)Z ]
      // 047: ldc2_w 6946498694996087384
      // 04a: lload 2
      // 04b: pop2
      // 04c: pop2
      // 04d: checkcast java/util/function/Predicate
      // 050: invokeinterface java/util/Collection.removeIf (Ljava/util/function/Predicate;)Z 2
      // 055: pop
      // 056: ldc2_w 6942840563299810565
      // 059: lload 2
      // 05a: pop2
      // 05b: pop2
      // 05c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 05f: ldc2_w 6940857935942879458
      // 062: lload 2
      // 063: invokedynamic g (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 068: ldc2_w 6941649391532588609
      // 06b: lload 2
      // 06c: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071: aload 5
      // 073: ldc2_w 6944145797742102495
      // 076: lload 2
      // 077: invokedynamic g (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c: ldc2_w 6942184689773376052
      // 07f: lload 2
      // 080: pop2
      // 081: pop2
      // 082: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 085: checkcast java/lang/Float
      // 088: ldc2_w 6940300597757400198
      // 08b: lload 2
      // 08c: pop2
      // 08d: pop2
      // 08e: invokevirtual java/lang/Float.floatValue ()F
      // 091: ldc2_w 6947854026635994612
      // 094: lload 2
      // 095: pop2
      // 096: pop2
      // 097: checkcast net/minecraft/class_2382
      // 09a: invokestatic org/rusherhack/client/api/utils/WorldUtils.getSphere (Lnet/minecraft/class_2382;F)Ljava/util/List;
      // 09d: ldc2_w 6941960560836336710
      // 0a0: lload 2
      // 0a1: pop2
      // 0a2: pop2
      // 0a3: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 0a8: astore 1
      // 0a9: astore 4
      // 0ab: aload 1
      // 0ac: ldc2_w 6948110453554685427
      // 0af: lload 2
      // 0b0: pop2
      // 0b1: pop2
      // 0b2: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0b7: ifeq 1fb
      // 0ba: aload 1
      // 0bb: ldc2_w 6948281887009129280
      // 0be: lload 2
      // 0bf: pop2
      // 0c0: pop2
      // 0c1: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0c6: checkcast net/minecraft/class_2338
      // 0c9: dup
      // 0ca: astore 0
      // 0cb: ldc2_w 6940662959478137526
      // 0ce: lload 2
      // 0cf: invokedynamic v (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d4: aload 4
      // 0d6: ifnull 21b
      // 0d9: aload 4
      // 0db: ifnull 17e
      // 0de: goto 0eb
      // 0e1: ldc2_w 6945789536304578308
      // 0e4: lload 2
      // 0e5: invokedynamic v (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: athrow
      // 0eb: ifeq 15e
      // 0ee: goto 0fb
      // 0f1: ldc2_w 6945789536304578308
      // 0f4: lload 2
      // 0f5: invokedynamic v (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: athrow
      // 0fb: aload 5
      // 0fd: ldc2_w 6945221097483682875
      // 100: lload 2
      // 101: invokedynamic g (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 106: aload 0
      // 107: ldc2_w 6944635249668116627
      // 10a: lload 2
      // 10b: pop2
      // 10c: pop2
      // 10d: invokeinterface java/util/List.contains (Ljava/lang/Object;)Z 2
      // 112: aload 4
      // 114: ifnull 17e
      // 117: goto 124
      // 11a: ldc2_w 6945789536304578308
      // 11d: lload 2
      // 11e: invokedynamic v (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 123: athrow
      // 124: ifne 15e
      // 127: goto 134
      // 12a: ldc2_w 6945789536304578308
      // 12d: lload 2
      // 12e: invokedynamic v (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 133: athrow
      // 134: aload 5
      // 136: ldc2_w 6945221097483682875
      // 139: lload 2
      // 13a: invokedynamic g (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13f: aload 0
      // 140: ldc2_w 6946895245470387106
      // 143: lload 2
      // 144: pop2
      // 145: pop2
      // 146: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 14b: pop
      // 14c: aload 4
      // 14e: ifnonnull 0ab
      // 151: goto 15e
      // 154: ldc2_w 6945789536304578308
      // 157: lload 2
      // 158: invokedynamic v (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15d: athrow
      // 15e: aload 5
      // 160: ldc2_w 6940595414145777607
      // 163: lload 2
      // 164: invokedynamic g (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 169: ldc2_w 6942184689773376052
      // 16c: lload 2
      // 16d: pop2
      // 16e: pop2
      // 16f: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 172: checkcast java/lang/Boolean
      // 175: ldc2_w 6946751129995175398
      // 178: lload 2
      // 179: pop2
      // 17a: pop2
      // 17b: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 17e: aload 4
      // 180: ifnull 19d
      // 183: ifeq 0ab
      // 186: goto 193
      // 189: ldc2_w 6945789536304578308
      // 18c: lload 2
      // 18d: invokedynamic v (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 192: athrow
      // 193: aload 0
      // 194: ldc2_w 6942670663543218906
      // 197: lload 2
      // 198: invokedynamic v (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19d: aload 4
      // 19f: ifnull 1c9
      // 1a2: ifeq 0ab
      // 1a5: goto 1b2
      // 1a8: ldc2_w 6945789536304578308
      // 1ab: lload 2
      // 1ac: invokedynamic v (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b1: athrow
      // 1b2: aload 5
      // 1b4: ldc2_w 6948415933791950831
      // 1b7: lload 2
      // 1b8: invokedynamic g (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bd: aload 0
      // 1be: ldc2_w 6944635249668116627
      // 1c1: lload 2
      // 1c2: pop2
      // 1c3: pop2
      // 1c4: invokeinterface java/util/List.contains (Ljava/lang/Object;)Z 2
      // 1c9: aload 4
      // 1cb: ifnull 1f5
      // 1ce: ifne 0ab
      // 1d1: goto 1de
      // 1d4: ldc2_w 6945789536304578308
      // 1d7: lload 2
      // 1d8: invokedynamic v (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1dd: athrow
      // 1de: aload 5
      // 1e0: ldc2_w 6948415933791950831
      // 1e3: lload 2
      // 1e4: invokedynamic g (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e9: aload 0
      // 1ea: ldc2_w 6946895245470387106
      // 1ed: lload 2
      // 1ee: pop2
      // 1ef: pop2
      // 1f0: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 1f5: pop
      // 1f6: aload 4
      // 1f8: ifnonnull 0ab
      // 1fb: aload 5
      // 1fd: ldc2_w 6941174432678952915
      // 200: lload 2
      // 201: invokedynamic g (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 206: ldc2_w 6942184689773376052
      // 209: lload 2
      // 20a: pop2
      // 20b: pop2
      // 20c: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 20f: checkcast java/lang/Boolean
      // 212: ldc2_w 6946751129995175398
      // 215: lload 2
      // 216: pop2
      // 217: pop2
      // 218: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 21b: ifeq 324
      // 21e: ldc2_w 6942840563299810565
      // 221: lload 2
      // 222: pop2
      // 223: pop2
      // 224: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 227: ldc2_w 6940857935942879458
      // 22a: lload 2
      // 22b: invokedynamic g (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 230: ldc2_w 6941649391532588609
      // 233: lload 2
      // 234: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 239: aload 5
      // 23b: ldc2_w 6944518900996945710
      // 23e: lload 2
      // 23f: invokedynamic g (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 244: ldc2_w 6942184689773376052
      // 247: lload 2
      // 248: pop2
      // 249: pop2
      // 24a: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 24d: checkcast java/lang/Float
      // 250: ldc2_w 6940300597757400198
      // 253: lload 2
      // 254: pop2
      // 255: pop2
      // 256: invokevirtual java/lang/Float.floatValue ()F
      // 259: ldc2_w 6941723779759588817
      // 25c: lload 2
      // 25d: invokedynamic v (Ljava/lang/Object;FJJ)Ljava/util/List; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 262: astore 1
      // 263: aload 5
      // 265: ldc2_w 6948237691462998706
      // 268: lload 2
      // 269: invokedynamic g (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26e: aload 1
      // 26f: invokedynamic test (Ljava/util/List;)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, org/rusherhack/client/impl/Module_25BD62.lambda$onUpdate$2 (Ljava/util/List;Lnet/minecraft/class_2338;)Z, (Lnet/minecraft/class_2338;)Z ]
      // 274: ldc2_w 6946498694996087384
      // 277: lload 2
      // 278: pop2
      // 279: pop2
      // 27a: checkcast java/util/function/Predicate
      // 27d: invokeinterface java/util/Collection.removeIf (Ljava/util/function/Predicate;)Z 2
      // 282: aload 1
      // 283: ldc2_w 6941960560836336710
      // 286: lload 2
      // 287: pop2
      // 288: pop2
      // 289: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 28e: astore 0
      // 28f: pop
      // 290: aload 0
      // 291: ldc2_w 6948110453554685427
      // 294: lload 2
      // 295: pop2
      // 296: pop2
      // 297: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 29c: ifeq 324
      // 29f: aload 0
      // 2a0: ldc2_w 6948281887009129280
      // 2a3: lload 2
      // 2a4: pop2
      // 2a5: pop2
      // 2a6: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 2ab: checkcast net/minecraft/class_2338
      // 2ae: dup
      // 2af: astore 1
      // 2b0: ldc2_w 6941254056670314696
      // 2b3: lload 2
      // 2b4: pop2
      // 2b5: pop2
      // 2b6: invokevirtual net/minecraft/class_2338.method_25503 ()Lnet/minecraft/class_2338$class_2339;
      // 2b9: ldc2_w 6941821581301123729
      // 2bc: lload 2
      // 2bd: invokedynamic v (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c2: aload 4
      // 2c4: ifnull 2f2
      // 2c7: bipush -1
      // 2c8: bipush 1
      // 2c9: dup
      // 2ca: pop2
      // 2cb: if_icmpeq 290
      // 2ce: goto 2db
      // 2d1: ldc2_w 6945789536304578308
      // 2d4: lload 2
      // 2d5: invokedynamic v (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2da: athrow
      // 2db: aload 5
      // 2dd: ldc2_w 6948237691462998706
      // 2e0: lload 2
      // 2e1: invokedynamic g (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e6: aload 1
      // 2e7: ldc2_w 6944635249668116627
      // 2ea: lload 2
      // 2eb: pop2
      // 2ec: pop2
      // 2ed: invokeinterface java/util/List.contains (Ljava/lang/Object;)Z 2
      // 2f2: aload 4
      // 2f4: ifnull 31e
      // 2f7: ifne 290
      // 2fa: goto 307
      // 2fd: ldc2_w 6945789536304578308
      // 300: lload 2
      // 301: invokedynamic v (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 306: athrow
      // 307: aload 5
      // 309: ldc2_w 6948237691462998706
      // 30c: lload 2
      // 30d: invokedynamic g (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 312: aload 1
      // 313: ldc2_w 6946895245470387106
      // 316: lload 2
      // 317: pop2
      // 318: pop2
      // 319: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 31e: pop
      // 31f: aload 4
      // 321: ifnonnull 290
      // 324: return
   }

   public static int ϱ(class_2339 param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_25BD62.a J
      // 003: ldc2_w 107977735850338
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w -1133184065506779814
      // 00b: lload 1
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_1796C2.Շ ()Ljava/lang/String;
      // 011: astore 3
      // 012: aload 0
      // 013: astore 4
      // 015: ldc2_w -1133222196855427166
      // 018: lload 1
      // 019: pop2
      // 01a: pop2
      // 01b: invokestatic org/rusherhack/client/api/utils/WorldUtils.getMinY ()I
      // 01e: dup
      // 01f: istore 0
      // 020: bipush 5
      // 021: bipush 1
      // 022: dup
      // 023: pop2
      // 024: if_icmpge 119
      // 027: aload 4
      // 029: iload 0
      // 02a: ldc2_w -1118947941684511345
      // 02d: lload 1
      // 02e: pop2
      // 02f: pop2
      // 030: invokevirtual net/minecraft/class_2338$class_2339.method_33098 (I)Lnet/minecraft/class_2338$class_2339;
      // 033: ldc2_w -1134435074491683555
      // 036: lload 1
      // 037: pop2
      // 038: pop2
      // 039: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 03c: ldc2_w -1130712268079366715
      // 03f: lload 1
      // 040: pop2
      // 041: pop2
      // 042: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 045: aload 4
      // 047: ldc2_w -1119537223667896257
      // 04a: lload 1
      // 04b: pop2
      // 04c: pop2
      // 04d: checkcast net/minecraft/class_2338
      // 050: invokevirtual net/minecraft/class_1937.method_8320 (Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;
      // 053: dup
      // 054: astore 5
      // 056: ldc2_w -1118388936504741800
      // 059: lload 1
      // 05a: pop2
      // 05b: pop2
      // 05c: invokevirtual net/minecraft/class_4970$class_4971.method_26204 ()Lnet/minecraft/class_2248;
      // 05f: astore 6
      // 061: pop
      // 062: aload 5
      // 064: ldc2_w -1120476688085107728
      // 067: lload 1
      // 068: pop2
      // 069: pop2
      // 06a: invokevirtual net/minecraft/class_4970$class_4971.method_26215 ()Z
      // 06d: aload 3
      // 06e: ifnull 11d
      // 071: aload 3
      // 072: ifnull 116
      // 075: goto 085
      // 078: ldc2_w -1117975511196586212
      // 07b: lload 1
      // 07c: pop2
      // 07d: pop2
      // 07e: checkcast net/minecraft/class_151
      // 081: invokestatic org/rusherhack/client/impl/Module_25BD62.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 084: athrow
      // 085: ifne 112
      // 088: goto 098
      // 08b: ldc2_w -1117975511196586212
      // 08e: lload 1
      // 08f: pop2
      // 090: pop2
      // 091: checkcast net/minecraft/class_151
      // 094: invokestatic org/rusherhack/client/impl/Module_25BD62.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 097: athrow
      // 098: iload 0
      // 099: aload 3
      // 09a: ifnull 111
      // 09d: goto 0ad
      // 0a0: ldc2_w -1117975511196586212
      // 0a3: lload 1
      // 0a4: pop2
      // 0a5: pop2
      // 0a6: checkcast net/minecraft/class_151
      // 0a9: invokestatic org/rusherhack/client/impl/Module_25BD62.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ac: athrow
      // 0ad: ldc2_w -1133222196855427166
      // 0b0: lload 1
      // 0b1: pop2
      // 0b2: pop2
      // 0b3: invokestatic org/rusherhack/client/api/utils/WorldUtils.getMinY ()I
      // 0b6: if_icmpne 110
      // 0b9: goto 0c9
      // 0bc: ldc2_w -1117975511196586212
      // 0bf: lload 1
      // 0c0: pop2
      // 0c1: pop2
      // 0c2: checkcast net/minecraft/class_151
      // 0c5: invokestatic org/rusherhack/client/impl/Module_25BD62.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c8: athrow
      // 0c9: aload 6
      // 0cb: ldc2_w -1134553405375267517
      // 0ce: lload 1
      // 0cf: pop2
      // 0d0: pop2
      // 0d1: getstatic net/minecraft/class_2246.field_9987 Lnet/minecraft/class_2248;
      // 0d4: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 0d7: aload 3
      // 0d8: ifnull 111
      // 0db: goto 0eb
      // 0de: ldc2_w -1117975511196586212
      // 0e1: lload 1
      // 0e2: pop2
      // 0e3: pop2
      // 0e4: checkcast net/minecraft/class_151
      // 0e7: invokestatic org/rusherhack/client/impl/Module_25BD62.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ea: athrow
      // 0eb: ifeq 110
      // 0ee: goto 0fe
      // 0f1: ldc2_w -1117975511196586212
      // 0f4: lload 1
      // 0f5: pop2
      // 0f6: pop2
      // 0f7: checkcast net/minecraft/class_151
      // 0fa: invokestatic org/rusherhack/client/impl/Module_25BD62.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0fd: athrow
      // 0fe: bipush -1
      // 0ff: bipush 1
      // 100: dup
      // 101: pop2
      // 102: ireturn
      // 103: ldc2_w -1117975511196586212
      // 106: lload 1
      // 107: pop2
      // 108: pop2
      // 109: checkcast net/minecraft/class_151
      // 10c: invokestatic org/rusherhack/client/impl/Module_25BD62.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 10f: athrow
      // 110: iload 0
      // 111: ireturn
      // 112: iinc 0 1
      // 115: iload 0
      // 116: goto 020
      // 119: bipush 5
      // 11a: bipush 1
      // 11b: dup
      // 11c: pop2
      // 11d: ireturn
   }

   public static boolean լ(class_2338 param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_25BD62.a J
      // 003: ldc2_w 25320225350073
      // 006: lxor
      // 007: lstore 1
      // 008: aload 0
      // 009: astore 8
      // 00b: ldc2_w -7450404603328035386
      // 00e: lload 1
      // 00f: pop2
      // 010: pop2
      // 011: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 014: ldc2_w -7451889355155794658
      // 017: lload 1
      // 018: pop2
      // 019: pop2
      // 01a: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 01d: aload 8
      // 01f: ldc2_w -7448613883953327918
      // 022: lload 1
      // 023: pop2
      // 024: pop2
      // 025: invokevirtual net/minecraft/class_2338.method_10074 ()Lnet/minecraft/class_2338;
      // 028: ldc2_w -7445030862347970332
      // 02b: lload 1
      // 02c: pop2
      // 02d: pop2
      // 02e: checkcast net/minecraft/class_2338
      // 031: invokevirtual net/minecraft/class_1937.method_8320 (Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;
      // 034: ldc2_w -7448432598592317309
      // 037: lload 1
      // 038: pop2
      // 039: pop2
      // 03a: invokevirtual net/minecraft/class_4970$class_4971.method_26204 ()Lnet/minecraft/class_2248;
      // 03d: astore 4
      // 03f: ldc2_w -7450404603328035386
      // 042: lload 1
      // 043: pop2
      // 044: pop2
      // 045: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 048: ldc2_w -7451889355155794658
      // 04b: lload 1
      // 04c: pop2
      // 04d: pop2
      // 04e: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 051: aload 8
      // 053: bipush 3
      // 054: bipush 3
      // 055: ixor
      // 056: bipush 1
      // 057: dup
      // 058: pop2
      // 059: bipush 1
      // 05a: dup
      // 05b: pop2
      // 05c: bipush -1
      // 05d: bipush 3
      // 05e: bipush 5
      // 05f: iand
      // 060: dup_x1
      // 061: dup
      // 062: pop2
      // 063: ldc2_w -7446096390686215357
      // 066: lload 1
      // 067: pop2
      // 068: pop2
      // 069: invokevirtual net/minecraft/class_2338.method_10069 (III)Lnet/minecraft/class_2338;
      // 06c: ldc2_w -7445030862347970332
      // 06f: lload 1
      // 070: pop2
      // 071: pop2
      // 072: checkcast net/minecraft/class_2338
      // 075: invokevirtual net/minecraft/class_1937.method_8320 (Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;
      // 078: ldc2_w -7448432598592317309
      // 07b: lload 1
      // 07c: pop2
      // 07d: pop2
      // 07e: invokevirtual net/minecraft/class_4970$class_4971.method_26204 ()Lnet/minecraft/class_2248;
      // 081: astore 5
      // 083: ldc2_w -7450404603328035386
      // 086: lload 1
      // 087: pop2
      // 088: pop2
      // 089: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 08c: ldc2_w -7451889355155794658
      // 08f: lload 1
      // 090: pop2
      // 091: pop2
      // 092: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 095: aload 8
      // 097: bipush 1
      // 098: dup
      // 099: pop2
      // 09a: bipush 1
      // 09b: dup
      // 09c: pop2
      // 09d: bipush 3
      // 09e: bipush 3
      // 09f: ixor
      // 0a0: bipush 3
      // 0a1: bipush 5
      // 0a2: iand
      // 0a3: dup_x1
      // 0a4: dup_x2
      // 0a5: dup
      // 0a6: pop2
      // 0a7: ldc2_w -7446096390686215357
      // 0aa: lload 1
      // 0ab: pop2
      // 0ac: pop2
      // 0ad: invokevirtual net/minecraft/class_2338.method_10069 (III)Lnet/minecraft/class_2338;
      // 0b0: ldc2_w -7445030862347970332
      // 0b3: lload 1
      // 0b4: pop2
      // 0b5: pop2
      // 0b6: checkcast net/minecraft/class_2338
      // 0b9: invokevirtual net/minecraft/class_1937.method_8320 (Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;
      // 0bc: ldc2_w -7448432598592317309
      // 0bf: lload 1
      // 0c0: pop2
      // 0c1: pop2
      // 0c2: invokevirtual net/minecraft/class_4970$class_4971.method_26204 ()Lnet/minecraft/class_2248;
      // 0c5: astore 6
      // 0c7: ldc2_w -7449681473742129791
      // 0ca: lload 1
      // 0cb: pop2
      // 0cc: pop2
      // 0cd: invokestatic org/rusherhack/client/impl/Module_1796C2.Շ ()Ljava/lang/String;
      // 0d0: ldc2_w -7450404603328035386
      // 0d3: lload 1
      // 0d4: pop2
      // 0d5: pop2
      // 0d6: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0d9: ldc2_w -7451889355155794658
      // 0dc: lload 1
      // 0dd: pop2
      // 0de: pop2
      // 0df: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 0e2: aload 8
      // 0e4: bipush 3
      // 0e5: bipush 2
      // 0e6: ishr
      // 0e7: bipush 1
      // 0e8: dup
      // 0e9: pop2
      // 0ea: bipush 1
      // 0eb: dup
      // 0ec: pop2
      // 0ed: bipush 5
      // 0ee: bipush 2
      // 0ef: ishr
      // 0f0: dup
      // 0f1: dup_x1
      // 0f2: dup
      // 0f3: pop2
      // 0f4: ldc2_w -7446096390686215357
      // 0f7: lload 1
      // 0f8: pop2
      // 0f9: pop2
      // 0fa: invokevirtual net/minecraft/class_2338.method_10069 (III)Lnet/minecraft/class_2338;
      // 0fd: ldc2_w -7445030862347970332
      // 100: lload 1
      // 101: pop2
      // 102: pop2
      // 103: checkcast net/minecraft/class_2338
      // 106: invokevirtual net/minecraft/class_1937.method_8320 (Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;
      // 109: ldc2_w -7448432598592317309
      // 10c: lload 1
      // 10d: pop2
      // 10e: pop2
      // 10f: invokevirtual net/minecraft/class_4970$class_4971.method_26204 ()Lnet/minecraft/class_2248;
      // 112: astore 7
      // 114: ldc2_w -7450404603328035386
      // 117: lload 1
      // 118: pop2
      // 119: pop2
      // 11a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 11d: ldc2_w -7451889355155794658
      // 120: lload 1
      // 121: pop2
      // 122: pop2
      // 123: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 126: aload 8
      // 128: bipush -1
      // 129: bipush 1
      // 12a: dup
      // 12b: pop2
      // 12c: bipush 1
      // 12d: dup
      // 12e: pop2
      // 12f: bipush 3
      // 130: bipush 2
      // 131: ishr
      // 132: bipush 3
      // 133: bipush 1
      // 134: ishr
      // 135: dup_x1
      // 136: dup
      // 137: pop2
      // 138: ldc2_w -7446096390686215357
      // 13b: lload 1
      // 13c: pop2
      // 13d: pop2
      // 13e: invokevirtual net/minecraft/class_2338.method_10069 (III)Lnet/minecraft/class_2338;
      // 141: ldc2_w -7445030862347970332
      // 144: lload 1
      // 145: pop2
      // 146: pop2
      // 147: checkcast net/minecraft/class_2338
      // 14a: invokevirtual net/minecraft/class_1937.method_8320 (Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;
      // 14d: ldc2_w -7448432598592317309
      // 150: lload 1
      // 151: pop2
      // 152: pop2
      // 153: invokevirtual net/minecraft/class_4970$class_4971.method_26204 ()Lnet/minecraft/class_2248;
      // 156: astore 0
      // 157: astore 3
      // 158: ldc2_w -7450404603328035386
      // 15b: lload 1
      // 15c: pop2
      // 15d: pop2
      // 15e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 161: ldc2_w -7451889355155794658
      // 164: lload 1
      // 165: pop2
      // 166: pop2
      // 167: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 16a: aload 8
      // 16c: ldc2_w -7446568224069774584
      // 16f: lload 1
      // 170: pop2
      // 171: pop2
      // 172: checkcast net/minecraft/class_2338
      // 175: invokeinterface net/minecraft/class_4538.method_22347 (Lnet/minecraft/class_2338;)Z 2
      // 17a: aload 3
      // 17b: ifnull 35e
      // 17e: ifeq 35a
      // 181: goto 191
      // 184: ldc2_w -7446893290456758329
      // 187: lload 1
      // 188: pop2
      // 189: pop2
      // 18a: checkcast net/minecraft/class_151
      // 18d: invokestatic org/rusherhack/client/impl/Module_25BD62.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 190: athrow
      // 191: ldc2_w -7450404603328035386
      // 194: lload 1
      // 195: pop2
      // 196: pop2
      // 197: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 19a: ldc2_w -7451889355155794658
      // 19d: lload 1
      // 19e: pop2
      // 19f: pop2
      // 1a0: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 1a3: aload 8
      // 1a5: ldc2_w -7444755625229295231
      // 1a8: lload 1
      // 1a9: pop2
      // 1aa: pop2
      // 1ab: invokevirtual net/minecraft/class_2338.method_10084 ()Lnet/minecraft/class_2338;
      // 1ae: ldc2_w -7446568224069774584
      // 1b1: lload 1
      // 1b2: pop2
      // 1b3: pop2
      // 1b4: checkcast net/minecraft/class_2338
      // 1b7: invokeinterface net/minecraft/class_4538.method_22347 (Lnet/minecraft/class_2338;)Z 2
      // 1bc: aload 3
      // 1bd: ifnull 35e
      // 1c0: goto 1d0
      // 1c3: ldc2_w -7446893290456758329
      // 1c6: lload 1
      // 1c7: pop2
      // 1c8: pop2
      // 1c9: checkcast net/minecraft/class_151
      // 1cc: invokestatic org/rusherhack/client/impl/Module_25BD62.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1cf: athrow
      // 1d0: ifeq 35a
      // 1d3: goto 1e3
      // 1d6: ldc2_w -7446893290456758329
      // 1d9: lload 1
      // 1da: pop2
      // 1db: pop2
      // 1dc: checkcast net/minecraft/class_151
      // 1df: invokestatic org/rusherhack/client/impl/Module_25BD62.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1e2: athrow
      // 1e3: ldc2_w -7450404603328035386
      // 1e6: lload 1
      // 1e7: pop2
      // 1e8: pop2
      // 1e9: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1ec: ldc2_w -7451889355155794658
      // 1ef: lload 1
      // 1f0: pop2
      // 1f1: pop2
      // 1f2: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 1f5: aload 8
      // 1f7: ldc2_w -7444755625229295231
      // 1fa: lload 1
      // 1fb: pop2
      // 1fc: pop2
      // 1fd: invokevirtual net/minecraft/class_2338.method_10084 ()Lnet/minecraft/class_2338;
      // 200: ldc2_w -7444755625229295231
      // 203: lload 1
      // 204: pop2
      // 205: pop2
      // 206: invokevirtual net/minecraft/class_2338.method_10084 ()Lnet/minecraft/class_2338;
      // 209: ldc2_w -7446568224069774584
      // 20c: lload 1
      // 20d: pop2
      // 20e: pop2
      // 20f: checkcast net/minecraft/class_2338
      // 212: invokeinterface net/minecraft/class_4538.method_22347 (Lnet/minecraft/class_2338;)Z 2
      // 217: aload 3
      // 218: ifnull 35e
      // 21b: goto 22b
      // 21e: ldc2_w -7446893290456758329
      // 221: lload 1
      // 222: pop2
      // 223: pop2
      // 224: checkcast net/minecraft/class_151
      // 227: invokestatic org/rusherhack/client/impl/Module_25BD62.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 22a: athrow
      // 22b: ifeq 35a
      // 22e: goto 23e
      // 231: ldc2_w -7446893290456758329
      // 234: lload 1
      // 235: pop2
      // 236: pop2
      // 237: checkcast net/minecraft/class_151
      // 23a: invokestatic org/rusherhack/client/impl/Module_25BD62.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 23d: athrow
      // 23e: aload 4
      // 240: ldc2_w -7445249291144055715
      // 243: lload 1
      // 244: pop2
      // 245: pop2
      // 246: checkcast net/minecraft/class_2248
      // 249: invokestatic org/rusherhack/client/impl/Module_25BD62.ț (Lnet/minecraft/class_2248;)Z
      // 24c: aload 3
      // 24d: ifnull 35e
      // 250: goto 260
      // 253: ldc2_w -7446893290456758329
      // 256: lload 1
      // 257: pop2
      // 258: pop2
      // 259: checkcast net/minecraft/class_151
      // 25c: invokestatic org/rusherhack/client/impl/Module_25BD62.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 25f: athrow
      // 260: ifeq 35a
      // 263: goto 273
      // 266: ldc2_w -7446893290456758329
      // 269: lload 1
      // 26a: pop2
      // 26b: pop2
      // 26c: checkcast net/minecraft/class_151
      // 26f: invokestatic org/rusherhack/client/impl/Module_25BD62.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 272: athrow
      // 273: aload 5
      // 275: ldc2_w -7445249291144055715
      // 278: lload 1
      // 279: pop2
      // 27a: pop2
      // 27b: checkcast net/minecraft/class_2248
      // 27e: invokestatic org/rusherhack/client/impl/Module_25BD62.ț (Lnet/minecraft/class_2248;)Z
      // 281: aload 3
      // 282: ifnull 35e
      // 285: goto 295
      // 288: ldc2_w -7446893290456758329
      // 28b: lload 1
      // 28c: pop2
      // 28d: pop2
      // 28e: checkcast net/minecraft/class_151
      // 291: invokestatic org/rusherhack/client/impl/Module_25BD62.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 294: athrow
      // 295: ifeq 35a
      // 298: goto 2a8
      // 29b: ldc2_w -7446893290456758329
      // 29e: lload 1
      // 29f: pop2
      // 2a0: pop2
      // 2a1: checkcast net/minecraft/class_151
      // 2a4: invokestatic org/rusherhack/client/impl/Module_25BD62.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2a7: athrow
      // 2a8: aload 6
      // 2aa: ldc2_w -7445249291144055715
      // 2ad: lload 1
      // 2ae: pop2
      // 2af: pop2
      // 2b0: checkcast net/minecraft/class_2248
      // 2b3: invokestatic org/rusherhack/client/impl/Module_25BD62.ț (Lnet/minecraft/class_2248;)Z
      // 2b6: aload 3
      // 2b7: ifnull 35e
      // 2ba: goto 2ca
      // 2bd: ldc2_w -7446893290456758329
      // 2c0: lload 1
      // 2c1: pop2
      // 2c2: pop2
      // 2c3: checkcast net/minecraft/class_151
      // 2c6: invokestatic org/rusherhack/client/impl/Module_25BD62.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2c9: athrow
      // 2ca: ifeq 35a
      // 2cd: goto 2dd
      // 2d0: ldc2_w -7446893290456758329
      // 2d3: lload 1
      // 2d4: pop2
      // 2d5: pop2
      // 2d6: checkcast net/minecraft/class_151
      // 2d9: invokestatic org/rusherhack/client/impl/Module_25BD62.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2dc: athrow
      // 2dd: aload 7
      // 2df: ldc2_w -7445249291144055715
      // 2e2: lload 1
      // 2e3: pop2
      // 2e4: pop2
      // 2e5: checkcast net/minecraft/class_2248
      // 2e8: invokestatic org/rusherhack/client/impl/Module_25BD62.ț (Lnet/minecraft/class_2248;)Z
      // 2eb: aload 3
      // 2ec: ifnull 35e
      // 2ef: goto 2ff
      // 2f2: ldc2_w -7446893290456758329
      // 2f5: lload 1
      // 2f6: pop2
      // 2f7: pop2
      // 2f8: checkcast net/minecraft/class_151
      // 2fb: invokestatic org/rusherhack/client/impl/Module_25BD62.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2fe: athrow
      // 2ff: ifeq 35a
      // 302: goto 312
      // 305: ldc2_w -7446893290456758329
      // 308: lload 1
      // 309: pop2
      // 30a: pop2
      // 30b: checkcast net/minecraft/class_151
      // 30e: invokestatic org/rusherhack/client/impl/Module_25BD62.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 311: athrow
      // 312: aload 0
      // 313: ldc2_w -7445249291144055715
      // 316: lload 1
      // 317: pop2
      // 318: pop2
      // 319: checkcast net/minecraft/class_2248
      // 31c: invokestatic org/rusherhack/client/impl/Module_25BD62.ț (Lnet/minecraft/class_2248;)Z
      // 31f: aload 3
      // 320: ifnull 35e
      // 323: goto 333
      // 326: ldc2_w -7446893290456758329
      // 329: lload 1
      // 32a: pop2
      // 32b: pop2
      // 32c: checkcast net/minecraft/class_151
      // 32f: invokestatic org/rusherhack/client/impl/Module_25BD62.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 332: athrow
      // 333: ifeq 35a
      // 336: goto 346
      // 339: ldc2_w -7446893290456758329
      // 33c: lload 1
      // 33d: pop2
      // 33e: pop2
      // 33f: checkcast net/minecraft/class_151
      // 342: invokestatic org/rusherhack/client/impl/Module_25BD62.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 345: athrow
      // 346: bipush 4
      // 347: bipush 5
      // 348: ixor
      // 349: dup
      // 34a: dup
      // 34b: pop2
      // 34c: ireturn
      // 34d: ldc2_w -7446893290456758329
      // 350: lload 1
      // 351: pop2
      // 352: pop2
      // 353: checkcast net/minecraft/class_151
      // 356: invokestatic org/rusherhack/client/impl/Module_25BD62.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 359: athrow
      // 35a: bipush 0
      // 35b: bipush 1
      // 35c: dup
      // 35d: pop2
      // 35e: ireturn
   }

   @Override
   public String getMetadata() {
      long var1 = a ^ 40678667721063L;
      short var10000 = 23244;
      long var10001 = 1624397493698014050L ^ var1;
      var10001 = 2326798718020858180L;
      String var3 = "Holes: %s";
      int var10003 = 3 & 5;
      Object[] var5 = new Object[3 & 5];
      int var6 = 1;
      var6 = 3 ^ 3;
      boolean var10005 = true;
      long var8 = 2341703561735898150L;
      long var9 = 2326997031466587152L;
      int var10004 = this.Å.size();
      long var10 = 2326697705585420560L;
      var5[var6] = var10004;
      return e<"v">(var3, var5, 2341489187165360565L, var1);
   }

   public Module_25BD62() {
      long var1 = a ^ 13828869978042L;
      int var10011 = 17568;
      long var10012 = 4697829026976062423L ^ var1;
      short var122 = 11182;
      long var10013 = 7294982551230362833L ^ var1;
      var10013 = -3558045217012553207L;
      super("HoleESP", "ESP for crystal-safe holes", ModuleCategory.RENDER);
      short var142 = 19540;
      long var10014 = 7246881811090232098L ^ var1;
      var10014 = -3555001495985079745L;
      long var10015 = -3555180299401205721L;
      Float var158 = 6.0F;
      long var10016 = -3555180299401205721L;
      Float var167 = 1.0F;
      long var10017 = -3555180299401205721L;
      this.ǉ = new NumberSetting<>("Range", var158, var167, 10.0F);
      short var123 = 4150;
      var10013 = 5059045766584733511L ^ var1;
      var10013 = -3560276410027450471L;
      String var124 = ItemUtils.$("Height");
      var10014 = -3555180299401205721L;
      Float var145 = 0.01F;
      var10015 = -3555180299401205721L;
      Float var160 = 0.01F;
      var10016 = -3555180299401205721L;
      this.Ά = new NumberSetting<>(var124, var145, var160, 1.0F);
      var10011 = (short)7368;
      var10012 = 5442924388616799149L ^ var1;
      var10012 = -3555001495985079745L;
      int var127 = 5 >> 2;
      int var161 = 5 >> 2;
      var10013 = -3557298872425360930L;
      this.ђ = new BooleanSetting("Outline", Boolean.valueOf((boolean)var127));
      int var10010 = 30033;
      long var109 = 5594983177997806116L ^ var1;
      long var110 = -3560276410027450471L;
      String var97 = ItemUtils.$("Thickness");
      var10012 = -3555180299401205721L;
      Float var111 = 1.0F;
      var10013 = -3555180299401205721L;
      Float var129 = 1.0F;
      var10014 = -3555180299401205721L;
      this.Μ = new NumberSetting<>(var97, var111, var129, 5.0F);
      short var10009 = 17092;
      long var98 = 8180711189006278077L ^ var1;
      long var99 = -3555001495985079745L;
      String var83 = Notification.$("Glow");
      var10010 = 3 ^ 3;
      boolean var130 = true;
      long var112 = -3557298872425360930L;
      this.ί = new BooleanSetting(var83, Boolean.valueOf((boolean)var10010));
      short var10008 = 15199;
      long var84 = 239617549739467815L ^ var1;
      long var85 = -3560276410027450471L;
      String var75 = ItemUtils.$("Mode");
      long var86 = -3561316591990738491L;
      this.Ҷ = new EnumSetting<>(var75, Ŵ.BOTTOM);
      int var10007 = 18790;
      long var76 = 1451866583501821467L ^ var1;
      long var77 = -3555001495985079745L;
      String var68 = Notification.$("Height");
      long var87 = -3555180299401205721L;
      Float var78 = 1.0F;
      long var101 = -3555180299401205721L;
      Float var88 = 0.01F;
      long var113 = -3555180299401205721L;
      this.б = new NumberSetting<>(var68, var78, var88, 2.0F);
      int var10006 = 29618;
      long var69 = 5053022690272898254L ^ var1;
      long var70 = -3560276410027450471L;
      String var61 = ItemUtils.$("Doubles");
      var10007 = 3 >> 2;
      short var89 = 1;
      long var79 = -3557298872425360930L;
      this.ʷ = new BooleanSetting(var61, Boolean.valueOf((boolean)var10007));
      int var10005 = 19816;
      long var62 = 1939523239890276888L ^ var1;
      long var63 = -3555001495985079745L;
      long var64 = -3553454448393149106L;
      Color var65 = Color.RED;
      var10007 = d<"k">(20486, 3283617690605042034L ^ var1);
      var89 = (boolean)1;
      long var80 = -3554932769870765675L;
      this.ɨ = new ColorSetting("ObsidianColor", ColorUtils.transparency(var65, (int)((Color)var10007)));
      short var10004 = 8945;
      long var39 = 2677896483660119429L ^ var1;
      long var40 = -3560276410027450471L;
      String var33 = ItemUtils.$("BedrockColor");
      long var41 = -3561949583953510866L;
      Color var42 = Color.GREEN;
      var10006 = d<"k">(29933, 1573869649834483089L ^ var1);
      short var81 = 1;
      long var73 = -3554932769870765675L;
      this.Ӗ = new ColorSetting(var33, ColorUtils.transparency(var42, (int)((Color)var10006)));
      int var10003 = 4733;
      long var34 = 2751722098218863898L ^ var1;
      long var35 = -3555001495985079745L;
      long var36 = -3558826011009022045L;
      Color var37 = Color.YELLOW;
      var10005 = d<"k">(29933, 1573869649834483089L ^ var1);
      boolean var74 = true;
      long var67 = -3554932769870765675L;
      ColorSetting var10001 = new ColorSetting("DoubleColor", ColorUtils.transparency(var37, (int)((Color)var10005)));
      BooleanSetting var10002 = e<"g">(this, -3561822165568351993L, var1);
      long var38 = -3561283152808356203L;
      BooleanSupplier var12 = var10002::getValue;
      long var13 = -3558645710708031248L;
      this.ĕ = var10001.setVisibility(var12);
      short var131 = 8487;
      var10013 = 2213943882411392601L ^ var1;
      var10013 = -3560276410027450471L;
      String var132 = ItemUtils.$("CityESP");
      int var150 = 3 & 4;
      boolean var169 = true;
      var10014 = -3557298872425360930L;
      this.ţ = new BooleanSetting(var132, Boolean.valueOf((boolean)var150));
      short var133 = 4378;
      var10013 = 7452774172117864060L ^ var1;
      var10013 = -3555001495985079745L;
      var10014 = -3555180299401205721L;
      Float var153 = 6.0F;
      var10015 = -3555180299401205721L;
      Float var165 = 1.0F;
      var10016 = -3555180299401205721L;
      this.ɮ = new NumberSetting<>("Range", var153, var165, 10.0F);
      var10011 = (short)12277;
      var10012 = 1878365160245375119L ^ var1;
      var10012 = -3560276410027450471L;
      String var115 = ItemUtils.$("Color");
      var10012 = -3560916244879232968L;
      Color var137 = Color.CYAN;
      int var154 = d<"k">(12798, 229664886975092867L ^ var1);
      boolean var171 = true;
      var10014 = -3554932769870765675L;
      this.ҥ = new ColorSetting(var115, ColorUtils.transparency(var137, (int)((Color)var154)));
      int var102 = 20300;
      long var116 = 7963152721476571176L ^ var1;
      long var117 = -3555001495985079745L;
      String var103 = Notification.$("VoidESP");
      var10011 = 2 & 5;
      boolean var155 = true;
      var10012 = -3557298872425360930L;
      this.ғ = new BooleanSetting(var103, Boolean.valueOf((boolean)var10011));
      var89 = 27661;
      long var104 = 7450092167669576575L ^ var1;
      long var105 = -3560276410027450471L;
      String var92 = ItemUtils.$("Range");
      long var119 = -3555180299401205721L;
      Float var106 = 6.0F;
      var10012 = -3555180299401205721L;
      Float var120 = 1.0F;
      var10013 = -3555180299401205721L;
      this.Ľ = new NumberSetting<>(var92, var106, var120, 10.0F);
      var81 = 9401;
      long var93 = 630569731796450242L ^ var1;
      long var94 = -3555001495985079745L;
      long var95 = -3556930411761207069L;
      Color var96 = Color.MAGENTA;
      var102 = d<"k">(21698, 7032351320122408378L ^ var1);
      boolean var140 = true;
      long var121 = -3554932769870765675L;
      this.ȃ = new ColorSetting("Color", ColorUtils.transparency(var96, (int)((Color)var102)));
      this.Å = new ArrayList<>();
      this.ӌ = new ArrayList<>();
      this.ӽ = new ArrayList<>();
      this.Ǽ = new ArrayList<>();
      BooleanSetting var10000 = e<"g">(this, -3554525222525945532L, var1);
      var10003 = 3 & 5;
      Setting[] var6 = new Setting[3 & 5];
      int var15 = 1;
      var15 = 2 & 5;
      int var44 = 1;
      var6[var15] = e<"g">(this, -3562244128363145450L, var1);
      e<"ù">(var10000, var6, -3556264813347551487L, var1);
      var10000 = e<"g">(this, -3561606559931014918L, var1);
      int var17 = 1;
      Setting[] var7 = new Setting[2];
      var17 = (boolean)1;
      var17 = 3 >> 2;
      var44 = (boolean)1;
      var7[var17] = e<"g">(this, -3555798093137435354L, var1);
      var44 = 2 ^ 3;
      var7[2 ^ 3] = e<"g">(this, -3555050017355789836L, var1);
      e<"ù">(var10000, var7, -3556264813347551487L, var1);
      var10000 = e<"g">(this, -3554363395892971076L, var1);
      int var20 = 1;
      Setting[] var8 = new Setting[2];
      var20 = (boolean)1;
      var20 = 3 >> 2;
      int var47 = 1;
      var8[var20] = e<"g">(this, -3562281097433033879L, var1);
      var47 = 3 >> 1;
      var8[3 >> 1] = e<"g">(this, -3553381398227482965L, var1);
      e<"ù">(var10000, var8, -3556264813347551487L, var1);
      var10000 = e<"g">(this, -3561170811196239597L, var1);
      int var23 = 1;
      Setting[] var9 = new Setting[2];
      var23 = (boolean)1;
      var23 = 3 & 4;
      int var49 = 1;
      var9[var23] = e<"g">(this, -3557900362346522130L, var1);
      var49 = 2 ^ 3;
      var9[2 ^ 3] = e<"g">(this, -3554881863388283707L, var1);
      e<"ù">(var10000, var9, -3556264813347551487L, var1);
      int var10 = d<"k">(10183, 2189071625343159993L ^ var1);
      int var26 = 1;
      Setting[] var11 = new Setting[var10];
      var26 = (boolean)1;
      var26 = 3 & 4;
      int var51 = 1;
      var11[var26] = e<"g">(this, -3558230103580071649L, var1);
      var51 = 2 ^ 3;
      var11[2 ^ 3] = e<"g">(this, -3556773750326323622L, var1);
      boolean var53 = true;
      var11[2] = e<"g">(this, -3554525222525945532L, var1);
      var53 = true;
      var11[3] = e<"g">(this, -3561606559931014918L, var1);
      var53 = true;
      var11[4] = e<"g">(this, -3561822165568351993L, var1);
      var53 = true;
      var11[5] = e<"g">(this, -3558449429695730135L, var1);
      var26 = d<"k">(7788, 3644952142193751830L ^ var1);
      var53 = true;
      var11[var26] = e<"g">(this, -3558846043489663889L, var1);
      var26 = d<"k">(9969, 4401567732279889800L ^ var1);
      var53 = true;
      var11[var26] = e<"g">(this, -3556096685531463810L, var1);
      var26 = d<"k">(12382, 2864894065452669221L ^ var1);
      var53 = true;
      var11[var26] = e<"g">(this, -3554363395892971076L, var1);
      var26 = d<"k">(0, 644184032793487743L ^ var1);
      var53 = true;
      var11[var26] = e<"g">(this, -3561170811196239597L, var1);
      e<"ù">(this, var11, -3554450193672210228L, var1);
   }

   public static boolean ŋ(class_2338 param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_25BD62.a J
      // 003: ldc2_w 8524998514900
      // 006: lxor
      // 007: lstore 1
      // 008: aload 0
      // 009: astore 8
      // 00b: ldc2_w 2445589754935315692
      // 00e: lload 1
      // 00f: pop2
      // 010: pop2
      // 011: invokestatic org/rusherhack/client/impl/Module_1796C2.Շ ()Ljava/lang/String;
      // 014: ldc2_w 2447645628171893931
      // 017: lload 1
      // 018: pop2
      // 019: pop2
      // 01a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 01d: ldc2_w 2447850273291840627
      // 020: lload 1
      // 021: pop2
      // 022: pop2
      // 023: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 026: aload 8
      // 028: ldc2_w 2435363162424404415
      // 02b: lload 1
      // 02c: pop2
      // 02d: pop2
      // 02e: invokevirtual net/minecraft/class_2338.method_10074 ()Lnet/minecraft/class_2338;
      // 031: ldc2_w 2432224345933111689
      // 034: lload 1
      // 035: pop2
      // 036: pop2
      // 037: checkcast net/minecraft/class_2338
      // 03a: invokevirtual net/minecraft/class_1937.method_8320 (Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;
      // 03d: ldc2_w 2435544443441160686
      // 040: lload 1
      // 041: pop2
      // 042: pop2
      // 043: invokevirtual net/minecraft/class_4970$class_4971.method_26204 ()Lnet/minecraft/class_2248;
      // 046: astore 4
      // 048: astore 3
      // 049: ldc2_w 2447645628171893931
      // 04c: lload 1
      // 04d: pop2
      // 04e: pop2
      // 04f: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 052: ldc2_w 2447850273291840627
      // 055: lload 1
      // 056: pop2
      // 057: pop2
      // 058: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 05b: aload 8
      // 05d: bipush 5
      // 05e: bipush 3
      // 05f: ishr
      // 060: bipush 1
      // 061: dup
      // 062: pop2
      // 063: bipush 3
      // 064: bipush 3
      // 065: ixor
      // 066: bipush 1
      // 067: dup
      // 068: pop2
      // 069: bipush -1
      // 06a: bipush 1
      // 06b: dup
      // 06c: pop2
      // 06d: ldc2_w 2433973562061605422
      // 070: lload 1
      // 071: pop2
      // 072: pop2
      // 073: invokevirtual net/minecraft/class_2338.method_10069 (III)Lnet/minecraft/class_2338;
      // 076: ldc2_w 2432224345933111689
      // 079: lload 1
      // 07a: pop2
      // 07b: pop2
      // 07c: checkcast net/minecraft/class_2338
      // 07f: invokevirtual net/minecraft/class_1937.method_8320 (Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;
      // 082: ldc2_w 2435544443441160686
      // 085: lload 1
      // 086: pop2
      // 087: pop2
      // 088: invokevirtual net/minecraft/class_4970$class_4971.method_26204 ()Lnet/minecraft/class_2248;
      // 08b: astore 5
      // 08d: ldc2_w 2447645628171893931
      // 090: lload 1
      // 091: pop2
      // 092: pop2
      // 093: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 096: ldc2_w 2447850273291840627
      // 099: lload 1
      // 09a: pop2
      // 09b: pop2
      // 09c: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 09f: aload 8
      // 0a1: bipush 1
      // 0a2: dup
      // 0a3: pop2
      // 0a4: bipush 3
      // 0a5: bipush 3
      // 0a6: ixor
      // 0a7: bipush 1
      // 0a8: dup
      // 0a9: pop2
      // 0aa: bipush 3
      // 0ab: bipush 4
      // 0ac: iand
      // 0ad: bipush 3
      // 0ae: bipush 5
      // 0af: iand
      // 0b0: dup_x2
      // 0b1: dup
      // 0b2: pop2
      // 0b3: ldc2_w 2433973562061605422
      // 0b6: lload 1
      // 0b7: pop2
      // 0b8: pop2
      // 0b9: invokevirtual net/minecraft/class_2338.method_10069 (III)Lnet/minecraft/class_2338;
      // 0bc: ldc2_w 2432224345933111689
      // 0bf: lload 1
      // 0c0: pop2
      // 0c1: pop2
      // 0c2: checkcast net/minecraft/class_2338
      // 0c5: invokevirtual net/minecraft/class_1937.method_8320 (Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;
      // 0c8: ldc2_w 2435544443441160686
      // 0cb: lload 1
      // 0cc: pop2
      // 0cd: pop2
      // 0ce: invokevirtual net/minecraft/class_4970$class_4971.method_26204 ()Lnet/minecraft/class_2248;
      // 0d1: astore 6
      // 0d3: ldc2_w 2447645628171893931
      // 0d6: lload 1
      // 0d7: pop2
      // 0d8: pop2
      // 0d9: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0dc: ldc2_w 2447850273291840627
      // 0df: lload 1
      // 0e0: pop2
      // 0e1: pop2
      // 0e2: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 0e5: aload 8
      // 0e7: bipush 3
      // 0e8: bipush 2
      // 0e9: ishr
      // 0ea: bipush 1
      // 0eb: dup
      // 0ec: pop2
      // 0ed: bipush 3
      // 0ee: bipush 4
      // 0ef: iand
      // 0f0: bipush 1
      // 0f1: dup
      // 0f2: pop2
      // 0f3: bipush 2
      // 0f4: bipush 3
      // 0f5: ixor
      // 0f6: dup
      // 0f7: dup
      // 0f8: pop2
      // 0f9: ldc2_w 2433973562061605422
      // 0fc: lload 1
      // 0fd: pop2
      // 0fe: pop2
      // 0ff: invokevirtual net/minecraft/class_2338.method_10069 (III)Lnet/minecraft/class_2338;
      // 102: ldc2_w 2432224345933111689
      // 105: lload 1
      // 106: pop2
      // 107: pop2
      // 108: checkcast net/minecraft/class_2338
      // 10b: invokevirtual net/minecraft/class_1937.method_8320 (Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;
      // 10e: ldc2_w 2435544443441160686
      // 111: lload 1
      // 112: pop2
      // 113: pop2
      // 114: invokevirtual net/minecraft/class_4970$class_4971.method_26204 ()Lnet/minecraft/class_2248;
      // 117: astore 7
      // 119: ldc2_w 2447645628171893931
      // 11c: lload 1
      // 11d: pop2
      // 11e: pop2
      // 11f: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 122: ldc2_w 2447850273291840627
      // 125: lload 1
      // 126: pop2
      // 127: pop2
      // 128: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 12b: aload 8
      // 12d: bipush -1
      // 12e: bipush 1
      // 12f: dup
      // 130: pop2
      // 131: bipush 2
      // 132: bipush 5
      // 133: iand
      // 134: bipush 1
      // 135: dup
      // 136: pop2
      // 137: bipush 3
      // 138: bipush 2
      // 139: ishr
      // 13a: bipush 1
      // 13b: dup
      // 13c: pop2
      // 13d: ldc2_w 2433973562061605422
      // 140: lload 1
      // 141: pop2
      // 142: pop2
      // 143: invokevirtual net/minecraft/class_2338.method_10069 (III)Lnet/minecraft/class_2338;
      // 146: ldc2_w 2432224345933111689
      // 149: lload 1
      // 14a: pop2
      // 14b: pop2
      // 14c: checkcast net/minecraft/class_2338
      // 14f: invokevirtual net/minecraft/class_1937.method_8320 (Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;
      // 152: ldc2_w 2435544443441160686
      // 155: lload 1
      // 156: pop2
      // 157: pop2
      // 158: invokevirtual net/minecraft/class_4970$class_4971.method_26204 ()Lnet/minecraft/class_2248;
      // 15b: astore 0
      // 15c: ldc2_w 2447645628171893931
      // 15f: lload 1
      // 160: pop2
      // 161: pop2
      // 162: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 165: ldc2_w 2447850273291840627
      // 168: lload 1
      // 169: pop2
      // 16a: pop2
      // 16b: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 16e: aload 8
      // 170: ldc2_w 2433467038226164325
      // 173: lload 1
      // 174: pop2
      // 175: pop2
      // 176: checkcast net/minecraft/class_2338
      // 179: invokeinterface net/minecraft/class_4538.method_22347 (Lnet/minecraft/class_2338;)Z 2
      // 17e: aload 3
      // 17f: ifnull 362
      // 182: ifeq 35e
      // 185: goto 195
      // 188: ldc2_w 2434831967869370026
      // 18b: lload 1
      // 18c: pop2
      // 18d: pop2
      // 18e: checkcast net/minecraft/class_151
      // 191: invokestatic org/rusherhack/client/impl/Module_25BD62.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 194: athrow
      // 195: ldc2_w 2447645628171893931
      // 198: lload 1
      // 199: pop2
      // 19a: pop2
      // 19b: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 19e: ldc2_w 2447850273291840627
      // 1a1: lload 1
      // 1a2: pop2
      // 1a3: pop2
      // 1a4: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 1a7: aload 8
      // 1a9: ldc2_w 2433064151134132460
      // 1ac: lload 1
      // 1ad: pop2
      // 1ae: pop2
      // 1af: invokevirtual net/minecraft/class_2338.method_10084 ()Lnet/minecraft/class_2338;
      // 1b2: ldc2_w 2433467038226164325
      // 1b5: lload 1
      // 1b6: pop2
      // 1b7: pop2
      // 1b8: checkcast net/minecraft/class_2338
      // 1bb: invokeinterface net/minecraft/class_4538.method_22347 (Lnet/minecraft/class_2338;)Z 2
      // 1c0: aload 3
      // 1c1: ifnull 362
      // 1c4: goto 1d4
      // 1c7: ldc2_w 2434831967869370026
      // 1ca: lload 1
      // 1cb: pop2
      // 1cc: pop2
      // 1cd: checkcast net/minecraft/class_151
      // 1d0: invokestatic org/rusherhack/client/impl/Module_25BD62.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1d3: athrow
      // 1d4: ifeq 35e
      // 1d7: goto 1e7
      // 1da: ldc2_w 2434831967869370026
      // 1dd: lload 1
      // 1de: pop2
      // 1df: pop2
      // 1e0: checkcast net/minecraft/class_151
      // 1e3: invokestatic org/rusherhack/client/impl/Module_25BD62.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1e6: athrow
      // 1e7: ldc2_w 2447645628171893931
      // 1ea: lload 1
      // 1eb: pop2
      // 1ec: pop2
      // 1ed: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1f0: ldc2_w 2447850273291840627
      // 1f3: lload 1
      // 1f4: pop2
      // 1f5: pop2
      // 1f6: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 1f9: aload 8
      // 1fb: ldc2_w 2433064151134132460
      // 1fe: lload 1
      // 1ff: pop2
      // 200: pop2
      // 201: invokevirtual net/minecraft/class_2338.method_10084 ()Lnet/minecraft/class_2338;
      // 204: ldc2_w 2433064151134132460
      // 207: lload 1
      // 208: pop2
      // 209: pop2
      // 20a: invokevirtual net/minecraft/class_2338.method_10084 ()Lnet/minecraft/class_2338;
      // 20d: ldc2_w 2433467038226164325
      // 210: lload 1
      // 211: pop2
      // 212: pop2
      // 213: checkcast net/minecraft/class_2338
      // 216: invokeinterface net/minecraft/class_4538.method_22347 (Lnet/minecraft/class_2338;)Z 2
      // 21b: aload 3
      // 21c: ifnull 362
      // 21f: goto 22f
      // 222: ldc2_w 2434831967869370026
      // 225: lload 1
      // 226: pop2
      // 227: pop2
      // 228: checkcast net/minecraft/class_151
      // 22b: invokestatic org/rusherhack/client/impl/Module_25BD62.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 22e: athrow
      // 22f: ifeq 35e
      // 232: goto 242
      // 235: ldc2_w 2434831967869370026
      // 238: lload 1
      // 239: pop2
      // 23a: pop2
      // 23b: checkcast net/minecraft/class_151
      // 23e: invokestatic org/rusherhack/client/impl/Module_25BD62.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 241: athrow
      // 242: aload 4
      // 244: ldc2_w 2432007505286171952
      // 247: lload 1
      // 248: pop2
      // 249: pop2
      // 24a: checkcast net/minecraft/class_2248
      // 24d: invokestatic org/rusherhack/client/impl/Module_25BD62.ț (Lnet/minecraft/class_2248;)Z
      // 250: aload 3
      // 251: ifnull 362
      // 254: goto 264
      // 257: ldc2_w 2434831967869370026
      // 25a: lload 1
      // 25b: pop2
      // 25c: pop2
      // 25d: checkcast net/minecraft/class_151
      // 260: invokestatic org/rusherhack/client/impl/Module_25BD62.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 263: athrow
      // 264: ifeq 35e
      // 267: goto 277
      // 26a: ldc2_w 2434831967869370026
      // 26d: lload 1
      // 26e: pop2
      // 26f: pop2
      // 270: checkcast net/minecraft/class_151
      // 273: invokestatic org/rusherhack/client/impl/Module_25BD62.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 276: athrow
      // 277: aload 5
      // 279: ldc2_w 2432007505286171952
      // 27c: lload 1
      // 27d: pop2
      // 27e: pop2
      // 27f: checkcast net/minecraft/class_2248
      // 282: invokestatic org/rusherhack/client/impl/Module_25BD62.ț (Lnet/minecraft/class_2248;)Z
      // 285: aload 3
      // 286: ifnull 362
      // 289: goto 299
      // 28c: ldc2_w 2434831967869370026
      // 28f: lload 1
      // 290: pop2
      // 291: pop2
      // 292: checkcast net/minecraft/class_151
      // 295: invokestatic org/rusherhack/client/impl/Module_25BD62.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 298: athrow
      // 299: ifeq 35e
      // 29c: goto 2ac
      // 29f: ldc2_w 2434831967869370026
      // 2a2: lload 1
      // 2a3: pop2
      // 2a4: pop2
      // 2a5: checkcast net/minecraft/class_151
      // 2a8: invokestatic org/rusherhack/client/impl/Module_25BD62.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2ab: athrow
      // 2ac: aload 6
      // 2ae: ldc2_w 2432007505286171952
      // 2b1: lload 1
      // 2b2: pop2
      // 2b3: pop2
      // 2b4: checkcast net/minecraft/class_2248
      // 2b7: invokestatic org/rusherhack/client/impl/Module_25BD62.ț (Lnet/minecraft/class_2248;)Z
      // 2ba: aload 3
      // 2bb: ifnull 362
      // 2be: goto 2ce
      // 2c1: ldc2_w 2434831967869370026
      // 2c4: lload 1
      // 2c5: pop2
      // 2c6: pop2
      // 2c7: checkcast net/minecraft/class_151
      // 2ca: invokestatic org/rusherhack/client/impl/Module_25BD62.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2cd: athrow
      // 2ce: ifeq 35e
      // 2d1: goto 2e1
      // 2d4: ldc2_w 2434831967869370026
      // 2d7: lload 1
      // 2d8: pop2
      // 2d9: pop2
      // 2da: checkcast net/minecraft/class_151
      // 2dd: invokestatic org/rusherhack/client/impl/Module_25BD62.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2e0: athrow
      // 2e1: aload 7
      // 2e3: ldc2_w 2432007505286171952
      // 2e6: lload 1
      // 2e7: pop2
      // 2e8: pop2
      // 2e9: checkcast net/minecraft/class_2248
      // 2ec: invokestatic org/rusherhack/client/impl/Module_25BD62.ț (Lnet/minecraft/class_2248;)Z
      // 2ef: aload 3
      // 2f0: ifnull 362
      // 2f3: goto 303
      // 2f6: ldc2_w 2434831967869370026
      // 2f9: lload 1
      // 2fa: pop2
      // 2fb: pop2
      // 2fc: checkcast net/minecraft/class_151
      // 2ff: invokestatic org/rusherhack/client/impl/Module_25BD62.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 302: athrow
      // 303: ifeq 35e
      // 306: goto 316
      // 309: ldc2_w 2434831967869370026
      // 30c: lload 1
      // 30d: pop2
      // 30e: pop2
      // 30f: checkcast net/minecraft/class_151
      // 312: invokestatic org/rusherhack/client/impl/Module_25BD62.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 315: athrow
      // 316: aload 0
      // 317: ldc2_w 2432007505286171952
      // 31a: lload 1
      // 31b: pop2
      // 31c: pop2
      // 31d: checkcast net/minecraft/class_2248
      // 320: invokestatic org/rusherhack/client/impl/Module_25BD62.ț (Lnet/minecraft/class_2248;)Z
      // 323: aload 3
      // 324: ifnull 362
      // 327: goto 337
      // 32a: ldc2_w 2434831967869370026
      // 32d: lload 1
      // 32e: pop2
      // 32f: pop2
      // 330: checkcast net/minecraft/class_151
      // 333: invokestatic org/rusherhack/client/impl/Module_25BD62.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 336: athrow
      // 337: ifeq 35e
      // 33a: goto 34a
      // 33d: ldc2_w 2434831967869370026
      // 340: lload 1
      // 341: pop2
      // 342: pop2
      // 343: checkcast net/minecraft/class_151
      // 346: invokestatic org/rusherhack/client/impl/Module_25BD62.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 349: athrow
      // 34a: bipush 2
      // 34b: bipush 3
      // 34c: ixor
      // 34d: dup
      // 34e: dup
      // 34f: pop2
      // 350: ireturn
      // 351: ldc2_w 2434831967869370026
      // 354: lload 1
      // 355: pop2
      // 356: pop2
      // 357: checkcast net/minecraft/class_151
      // 35a: invokestatic org/rusherhack/client/impl/Module_25BD62.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 35d: athrow
      // 35e: bipush 0
      // 35f: bipush 1
      // 360: dup
      // 361: pop2
      // 362: ireturn
   }

   private static boolean ț(class_2248 param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_25BD62.a J
      // 03: ldc2_w 23868204327083
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 1841805779478525075
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_1796C2.Շ ()Ljava/lang/String;
      // 11: astore 3
      // 12: aload 0
      // 13: ldc2_w 1841426671840331947
      // 16: lload 1
      // 17: pop2
      // 18: pop2
      // 19: getstatic net/minecraft/class_2246.field_10540 Lnet/minecraft/class_2248;
      // 1c: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 1f: aload 3
      // 20: ifnull 7e
      // 23: ifne 6a
      // 26: goto 36
      // 29: ldc2_w 1852475554059208405
      // 2c: lload 1
      // 2d: pop2
      // 2e: pop2
      // 2f: checkcast net/minecraft/class_151
      // 32: invokestatic org/rusherhack/client/impl/Module_25BD62.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 35: athrow
      // 36: aload 0
      // 37: ldc2_w 1839780035698119818
      // 3a: lload 1
      // 3b: pop2
      // 3c: pop2
      // 3d: getstatic net/minecraft/class_2246.field_9987 Lnet/minecraft/class_2248;
      // 40: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 43: aload 3
      // 44: ifnull 83
      // 47: goto 57
      // 4a: ldc2_w 1852475554059208405
      // 4d: lload 1
      // 4e: pop2
      // 4f: pop2
      // 50: checkcast net/minecraft/class_151
      // 53: invokestatic org/rusherhack/client/impl/Module_25BD62.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 56: athrow
      // 57: ifeq 7f
      // 5a: goto 6a
      // 5d: ldc2_w 1852475554059208405
      // 60: lload 1
      // 61: pop2
      // 62: pop2
      // 63: checkcast net/minecraft/class_151
      // 66: invokestatic org/rusherhack/client/impl/Module_25BD62.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 69: athrow
      // 6a: bipush 1
      // 6b: dup
      // 6c: dup
      // 6d: pop2
      // 6e: goto 7e
      // 71: ldc2_w 1852475554059208405
      // 74: lload 1
      // 75: pop2
      // 76: pop2
      // 77: checkcast net/minecraft/class_151
      // 7a: invokestatic org/rusherhack/client/impl/Module_25BD62.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 7d: athrow
      // 7e: ireturn
      // 7f: bipush 0
      // 80: bipush 1
      // 81: dup
      // 82: pop2
      // 83: ireturn
   }

   public static boolean ӑ(class_2338 var0) {
      long var1 = a ^ 106909180956706L;

      try {
         long var4 = 2969569689521929878L;
         if (ԥ(var0) != null) {
            int var5 = 3 >> 1;
            return (boolean)(3 >> 1);
         }
      } catch (class_151 var3) {
         long var10001 = 2971289699087119964L;
         throw a(var3);
      }

      boolean var10002 = true;
      return false;
   }

   @Subscribe
   private void ϗ(EventRender3D param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_25BD62.a J
      // 003: ldc2_w 47302388071574
      // 006: lxor
      // 007: lstore 2
      // 008: aload 0
      // 009: astore 6
      // 00b: ldc2_w -8812886785327978322
      // 00e: lload 2
      // 00f: pop2
      // 010: pop2
      // 011: invokestatic org/rusherhack/client/impl/Ͱ.Շ ()Ljava/lang/String;
      // 014: aload 1
      // 015: ldc2_w -8809706693346536332
      // 018: lload 2
      // 019: pop2
      // 01a: pop2
      // 01b: invokevirtual org/rusherhack/client/api/events/render/EventRender3D.getRenderer ()Lorg/rusherhack/client/api/render/IRenderer3D;
      // 01e: astore 7
      // 020: astore 4
      // 022: aload 6
      // 024: aload 7
      // 026: dup_x1
      // 027: aload 1
      // 028: ldc2_w -8823204598934875954
      // 02b: lload 2
      // 02c: pop2
      // 02d: pop2
      // 02e: invokevirtual org/rusherhack/client/api/events/render/EventRender3D.getMatrixStack ()Lnet/minecraft/class_4587;
      // 031: ldc2_w -8825904924697015315
      // 034: lload 2
      // 035: pop2
      // 036: pop2
      // 037: checkcast net/minecraft/class_4587
      // 03a: invokeinterface org/rusherhack/client/api/render/IRenderer3D.begin (Lnet/minecraft/class_4587;)V 2
      // 03f: ldc2_w -8810032355623707590
      // 042: lload 2
      // 043: invokedynamic g (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 048: ldc2_w -8810288842268338216
      // 04b: lload 2
      // 04c: pop2
      // 04d: pop2
      // 04e: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 051: checkcast java/lang/Float
      // 054: ldc2_w -8809904722592386710
      // 057: lload 2
      // 058: pop2
      // 059: pop2
      // 05a: invokevirtual java/lang/Float.floatValue ()F
      // 05d: ldc2_w -8811939471834145420
      // 060: lload 2
      // 061: pop2
      // 062: pop2
      // 063: invokeinterface org/rusherhack/client/api/render/IRenderer3D.setLineWidth (F)V 2
      // 068: aload 6
      // 06a: ldc2_w -8826920285336915312
      // 06d: lload 2
      // 06e: invokedynamic g (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 073: ldc2_w -8810288842268338216
      // 076: lload 2
      // 077: pop2
      // 078: pop2
      // 079: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 07c: checkcast java/lang/Boolean
      // 07f: ldc2_w -8823719817950461942
      // 082: lload 2
      // 083: pop2
      // 084: pop2
      // 085: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 088: aload 4
      // 08a: ifnull 425
      // 08d: ifeq 3f3
      // 090: goto 09d
      // 093: ldc2_w -8824682507059995928
      // 096: lload 2
      // 097: invokedynamic v (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: athrow
      // 09d: new java/util/ArrayList
      // 0a0: dup
      // 0a1: invokespecial java/util/ArrayList.<init> ()V
      // 0a4: astore 1
      // 0a5: ldc2_w -8822919481600676681
      // 0a8: lload 2
      // 0a9: pop2
      // 0aa: pop2
      // 0ab: invokestatic org/rusherhack/client/api/utils/WorldUtils.getEntities ()Ljava/util/List;
      // 0ae: ldc2_w -8810513589074839126
      // 0b1: lload 2
      // 0b2: pop2
      // 0b3: pop2
      // 0b4: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 0b9: astore 0
      // 0ba: aload 0
      // 0bb: ldc2_w -8826864578746597345
      // 0be: lload 2
      // 0bf: pop2
      // 0c0: pop2
      // 0c1: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0c6: ifeq 1d7
      // 0c9: aload 0
      // 0ca: ldc2_w -8826693136501758292
      // 0cd: lload 2
      // 0ce: pop2
      // 0cf: pop2
      // 0d0: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0d5: checkcast net/minecraft/class_1297
      // 0d8: dup
      // 0d9: astore 5
      // 0db: aload 4
      // 0dd: ifnull 107
      // 0e0: instanceof net/minecraft/class_1657
      // 0e3: aload 4
      // 0e5: ifnull 1f0
      // 0e8: goto 0f5
      // 0eb: ldc2_w -8824682507059995928
      // 0ee: lload 2
      // 0ef: invokedynamic v (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4: athrow
      // 0f5: ifeq 0ba
      // 0f8: goto 105
      // 0fb: ldc2_w -8824682507059995928
      // 0fe: lload 2
      // 0ff: invokedynamic v (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: athrow
      // 105: aload 5
      // 107: checkcast net/minecraft/class_1657
      // 10a: dup
      // 10b: astore 8
      // 10d: ldc2_w -8811885863501653783
      // 110: lload 2
      // 111: pop2
      // 112: pop2
      // 113: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 116: ldc2_w -8809347295456170738
      // 119: lload 2
      // 11a: invokedynamic g (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11f: ldc2_w -8813168179974536610
      // 122: lload 2
      // 123: invokedynamic ù (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: aload 4
      // 12a: ifnull 16c
      // 12d: ifeq 14b
      // 130: goto 13d
      // 133: ldc2_w -8824682507059995928
      // 136: lload 2
      // 137: invokedynamic v (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13c: athrow
      // 13d: aload 0
      // 13e: goto 0bb
      // 141: ldc2_w -8824682507059995928
      // 144: lload 2
      // 145: invokedynamic v (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14a: athrow
      // 14b: ldc2_w -8811885863501653783
      // 14e: lload 2
      // 14f: pop2
      // 150: pop2
      // 151: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 154: ldc2_w -8809347295456170738
      // 157: lload 2
      // 158: invokedynamic g (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15d: aload 8
      // 15f: ldc2_w -8812743703486262452
      // 162: lload 2
      // 163: invokedynamic ù (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 168: ldc_w 7.0
      // 16b: fcmpl
      // 16c: ifgt 0ba
      // 16f: ldc2_w -8825711777468469301
      // 172: lload 2
      // 173: pop2
      // 174: pop2
      // 175: invokestatic org/rusherhack/client/api/RusherHackAPI.getRelationManager ()Lorg/rusherhack/client/api/system/IRelationManager;
      // 178: aload 8
      // 17a: ldc2_w -8813525453707378758
      // 17d: lload 2
      // 17e: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_2561; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 183: ldc2_w -8809293803410272684
      // 186: lload 2
      // 187: pop2
      // 188: pop2
      // 189: invokeinterface net/minecraft/class_2561.getString ()Ljava/lang/String; 1
      // 18e: ldc2_w -8812410525109419774
      // 191: lload 2
      // 192: pop2
      // 193: pop2
      // 194: checkcast java/lang/String
      // 197: invokeinterface org/rusherhack/client/api/system/IRelationManager.isFriend (Ljava/lang/String;)Z 2
      // 19c: aload 4
      // 19e: ifnull 0c6
      // 1a1: aload 4
      // 1a3: ifnull 1d2
      // 1a6: ifeq 1c4
      // 1a9: goto 1b6
      // 1ac: ldc2_w -8824682507059995928
      // 1af: lload 2
      // 1b0: invokedynamic v (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b5: athrow
      // 1b6: aload 0
      // 1b7: goto 0bb
      // 1ba: ldc2_w -8824682507059995928
      // 1bd: lload 2
      // 1be: invokedynamic v (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c3: athrow
      // 1c4: aload 1
      // 1c5: aload 8
      // 1c7: ldc2_w -8825827523766636978
      // 1ca: lload 2
      // 1cb: pop2
      // 1cc: pop2
      // 1cd: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 1d2: pop
      // 1d3: aload 0
      // 1d4: goto 0bb
      // 1d7: aload 1
      // 1d8: ldc2_w -8810513589074839126
      // 1db: lload 2
      // 1dc: pop2
      // 1dd: pop2
      // 1de: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 1e3: astore 0
      // 1e4: aload 0
      // 1e5: ldc2_w -8826864578746597345
      // 1e8: lload 2
      // 1e9: pop2
      // 1ea: pop2
      // 1eb: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 1f0: ifeq 3f3
      // 1f3: aload 0
      // 1f4: ldc2_w -8826693136501758292
      // 1f7: lload 2
      // 1f8: pop2
      // 1f9: pop2
      // 1fa: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 1ff: checkcast net/minecraft/class_1657
      // 202: astore 5
      // 204: ldc2_w 5.0
      // 207: dstore 8
      // 209: aload 5
      // 20b: ldc2_w -8824065423906292246
      // 20e: lload 2
      // 20f: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 214: astore 10
      // 216: aconst_null
      // 217: astore 11
      // 219: aload 10
      // 21b: aload 4
      // 21d: ifnull 24d
      // 220: ldc2_w -8809541168145823910
      // 223: lload 2
      // 224: invokedynamic v (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 229: aload 4
      // 22b: ifnull 425
      // 22e: goto 23b
      // 231: ldc2_w -8824682507059995928
      // 234: lload 2
      // 235: invokedynamic v (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23a: athrow
      // 23b: ifeq 39d
      // 23e: goto 24b
      // 241: ldc2_w -8824682507059995928
      // 244: lload 2
      // 245: invokedynamic v (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24a: athrow
      // 24b: aload 10
      // 24d: bipush 3
      // 24e: bipush 2
      // 24f: ishr
      // 250: bipush 1
      // 251: dup
      // 252: pop2
      // 253: ldc2_w -8823776816384727118
      // 256: lload 2
      // 257: invokedynamic v (Ljava/lang/Object;ZJJ)[Lnet/minecraft/class_2338; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25c: dup
      // 25d: astore 12
      // 25f: arraylength
      // 260: istore 13
      // 262: bipush 3
      // 263: bipush 2
      // 264: ishr
      // 265: bipush 1
      // 266: dup
      // 267: pop2
      // 268: dup
      // 269: istore 14
      // 26b: iload 13
      // 26d: if_icmpge 39d
      // 270: aload 12
      // 272: iload 14
      // 274: aaload
      // 275: astore 15
      // 277: ldc2_w -8811885863501653783
      // 27a: lload 2
      // 27b: pop2
      // 27c: pop2
      // 27d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 280: ldc2_w -8810538272268974031
      // 283: lload 2
      // 284: invokedynamic g (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 289: aload 15
      // 28b: ldc2_w -8826259350282713653
      // 28e: lload 2
      // 28f: invokedynamic ù (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 294: ldc2_w -8822861723800762964
      // 297: lload 2
      // 298: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_2248; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29d: ldc2_w -8812645630961281898
      // 2a0: lload 2
      // 2a1: invokedynamic Î (JJ)Lnet/minecraft/class_2248; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a6: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 2a9: aload 4
      // 2ab: ifnull 1f0
      // 2ae: aload 4
      // 2b0: ifnull 39a
      // 2b3: ifeq 395
      // 2b6: goto 2c3
      // 2b9: ldc2_w -8824682507059995928
      // 2bc: lload 2
      // 2bd: invokedynamic v (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c2: athrow
      // 2c3: ldc2_w -8811885863501653783
      // 2c6: lload 2
      // 2c7: pop2
      // 2c8: pop2
      // 2c9: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2cc: ldc2_w -8810538272268974031
      // 2cf: lload 2
      // 2d0: invokedynamic g (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d5: aload 15
      // 2d7: ldc2_w -8826538285244482386
      // 2da: lload 2
      // 2db: pop2
      // 2dc: pop2
      // 2dd: invokevirtual net/minecraft/class_2338.method_10084 ()Lnet/minecraft/class_2338;
      // 2e0: ldc2_w -8825008368736530905
      // 2e3: lload 2
      // 2e4: invokedynamic ù (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e9: ifne 30b
      // 2ec: goto 2f9
      // 2ef: ldc2_w -8824682507059995928
      // 2f2: lload 2
      // 2f3: invokedynamic v (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f8: athrow
      // 2f9: aload 4
      // 2fb: ifnonnull 395
      // 2fe: goto 30b
      // 301: ldc2_w -8824682507059995928
      // 304: lload 2
      // 305: invokedynamic v (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30a: athrow
      // 30b: aload 15
      // 30d: ldc2_w -8824428712629321252
      // 310: lload 2
      // 311: pop2
      // 312: pop2
      // 313: checkcast net/minecraft/class_2382
      // 316: invokestatic org/rusherhack/client/B.T (Lnet/minecraft/class_2382;)F
      // 319: f2d
      // 31a: dup2
      // 31b: dstore 16
      // 31d: aload 6
      // 31f: ldc2_w -8810136390332180411
      // 322: lload 2
      // 323: invokedynamic g (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 328: ldc2_w -8810288842268338216
      // 32b: lload 2
      // 32c: pop2
      // 32d: pop2
      // 32e: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 331: checkcast java/lang/Float
      // 334: ldc2_w -8809904722592386710
      // 337: lload 2
      // 338: pop2
      // 339: pop2
      // 33a: invokevirtual java/lang/Float.floatValue ()F
      // 33d: f2d
      // 33e: dcmpl
      // 33f: aload 4
      // 341: ifnull 378
      // 344: ifle 366
      // 347: goto 354
      // 34a: ldc2_w -8824682507059995928
      // 34d: lload 2
      // 34e: invokedynamic v (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 353: athrow
      // 354: aload 4
      // 356: ifnonnull 395
      // 359: goto 366
      // 35c: ldc2_w -8824682507059995928
      // 35f: lload 2
      // 360: invokedynamic v (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 365: athrow
      // 366: dload 16
      // 368: dload 8
      // 36a: dcmpg
      // 36b: goto 378
      // 36e: ldc2_w -8824682507059995928
      // 371: lload 2
      // 372: invokedynamic v (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 377: athrow
      // 378: aload 4
      // 37a: ifnull 39a
      // 37d: ifge 395
      // 380: goto 38d
      // 383: ldc2_w -8824682507059995928
      // 386: lload 2
      // 387: invokedynamic v (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38c: athrow
      // 38d: aload 15
      // 38f: astore 11
      // 391: dload 16
      // 393: dstore 8
      // 395: iinc 14 1
      // 398: iload 14
      // 39a: goto 26b
      // 39d: aload 11
      // 39f: ifnull 1e4
      // 3a2: aload 7
      // 3a4: aload 11
      // 3a6: bipush 2
      // 3a7: bipush 3
      // 3a8: ixor
      // 3a9: dup
      // 3aa: dup
      // 3ab: pop2
      // 3ac: aload 6
      // 3ae: ldc2_w -8824823595163913624
      // 3b1: lload 2
      // 3b2: invokedynamic g (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b7: ldc2_w -8810288842268338216
      // 3ba: lload 2
      // 3bb: pop2
      // 3bc: pop2
      // 3bd: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 3c0: checkcast java/lang/Boolean
      // 3c3: ldc2_w -8823719817950461942
      // 3c6: lload 2
      // 3c7: pop2
      // 3c8: pop2
      // 3c9: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 3cc: aload 6
      // 3ce: ldc2_w -8825931674563654265
      // 3d1: lload 2
      // 3d2: invokedynamic g (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/setting/ColorSetting; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d7: ldc2_w -8824557881816834736
      // 3da: lload 2
      // 3db: pop2
      // 3dc: pop2
      // 3dd: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getValueRGB ()I
      // 3e0: ldc2_w -8826146661442645283
      // 3e3: lload 2
      // 3e4: pop2
      // 3e5: pop2
      // 3e6: checkcast net/minecraft/class_2338
      // 3e9: invokeinterface org/rusherhack/client/api/render/IRenderer3D.drawBox (Lnet/minecraft/class_2338;ZZI)V 5
      // 3ee: aload 4
      // 3f0: ifnonnull 1e4
      // 3f3: aload 6
      // 3f5: aload 4
      // 3f7: ifnull 4df
      // 3fa: ldc2_w -8811282133705237953
      // 3fd: lload 2
      // 3fe: invokedynamic g (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 403: ldc2_w -8810288842268338216
      // 406: lload 2
      // 407: pop2
      // 408: pop2
      // 409: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 40c: checkcast java/lang/Boolean
      // 40f: ldc2_w -8823719817950461942
      // 412: lload 2
      // 413: pop2
      // 414: pop2
      // 415: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 418: goto 425
      // 41b: ldc2_w -8824682507059995928
      // 41e: lload 2
      // 41f: invokedynamic v (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 424: athrow
      // 425: ifeq 4dd
      // 428: aload 6
      // 42a: ldc2_w -8826754457422577826
      // 42d: lload 2
      // 42e: invokedynamic g (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 433: ldc2_w -8810513589074839126
      // 436: lload 2
      // 437: pop2
      // 438: pop2
      // 439: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 43e: dup
      // 43f: astore 1
      // 440: ldc2_w -8826864578746597345
      // 443: lload 2
      // 444: pop2
      // 445: pop2
      // 446: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 44b: ifeq 4dd
      // 44e: aload 1
      // 44f: ldc2_w -8826693136501758292
      // 452: lload 2
      // 453: pop2
      // 454: pop2
      // 455: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 45a: checkcast net/minecraft/class_2338
      // 45d: astore 0
      // 45e: aload 7
      // 460: aload 0
      // 461: ldc2_w -8823281277895096185
      // 464: lload 2
      // 465: pop2
      // 466: pop2
      // 467: invokevirtual net/minecraft/class_2382.method_10263 ()I
      // 46a: i2d
      // 46b: ldc2_w -8813063591389865386
      // 46e: lload 2
      // 46f: pop2
      // 470: pop2
      // 471: invokestatic org/rusherhack/client/api/utils/WorldUtils.getMinY ()I
      // 474: i2d
      // 475: aload 0
      // 476: ldc2_w -8809483381623405318
      // 479: lload 2
      // 47a: pop2
      // 47b: pop2
      // 47c: invokevirtual net/minecraft/class_2382.method_10260 ()I
      // 47f: i2d
      // 480: ldc2_w 5.0
      // 483: dconst_1
      // 484: dup2_x2
      // 485: bipush 4
      // 486: bipush 5
      // 487: ixor
      // 488: dup
      // 489: dup
      // 48a: pop2
      // 48b: aload 6
      // 48d: ldc2_w -8824823595163913624
      // 490: lload 2
      // 491: invokedynamic g (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 496: ldc2_w -8810288842268338216
      // 499: lload 2
      // 49a: pop2
      // 49b: pop2
      // 49c: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 49f: checkcast java/lang/Boolean
      // 4a2: ldc2_w -8823719817950461942
      // 4a5: lload 2
      // 4a6: pop2
      // 4a7: pop2
      // 4a8: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 4ab: aload 6
      // 4ad: ldc2_w -8825187950595966999
      // 4b0: lload 2
      // 4b1: invokedynamic g (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/setting/ColorSetting; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b6: ldc2_w -8824557881816834736
      // 4b9: lload 2
      // 4ba: pop2
      // 4bb: pop2
      // 4bc: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getValueRGB ()I
      // 4bf: ldc2_w -8823632353763384337
      // 4c2: lload 2
      // 4c3: pop2
      // 4c4: pop2
      // 4c5: invokeinterface org/rusherhack/client/api/render/IRenderer3D.drawBox (DDDDDDZZI)V 16
      // 4ca: aload 1
      // 4cb: aload 4
      // 4cd: ifnull 4f3
      // 4d0: goto 440
      // 4d3: ldc2_w -8824682507059995928
      // 4d6: lload 2
      // 4d7: invokedynamic v (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4dc: athrow
      // 4dd: aload 6
      // 4df: ldc2_w -8822999163583421993
      // 4e2: lload 2
      // 4e3: invokedynamic g (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e8: ldc2_w -8810513589074839126
      // 4eb: lload 2
      // 4ec: pop2
      // 4ed: pop2
      // 4ee: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 4f3: astore 1
      // 4f4: aload 1
      // 4f5: ldc2_w -8826864578746597345
      // 4f8: lload 2
      // 4f9: pop2
      // 4fa: pop2
      // 4fb: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 500: ifeq 6f2
      // 503: aload 1
      // 504: ldc2_w -8826693136501758292
      // 507: lload 2
      // 508: pop2
      // 509: pop2
      // 50a: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 50f: checkcast net/minecraft/class_2338
      // 512: dup
      // 513: astore 0
      // 514: ldc2_w -8822708386939866706
      // 517: lload 2
      // 518: invokedynamic v (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/Enum_9E759B; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51d: aload 4
      // 51f: ifnull 718
      // 522: ldc2_w -8825736277576182464
      // 525: lload 2
      // 526: pop2
      // 527: pop2
      // 528: getstatic org/rusherhack/client/impl/M.BEDROCK Lorg/rusherhack/client/impl/M;
      // 52b: if_acmpne 555
      // 52e: goto 53b
      // 531: ldc2_w -8824682507059995928
      // 534: lload 2
      // 535: invokedynamic v (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53a: athrow
      // 53b: aload 6
      // 53d: ldc2_w -8813447749214744765
      // 540: lload 2
      // 541: invokedynamic g (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/setting/ColorSetting; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 546: ldc2_w -8810901981886262930
      // 549: lload 2
      // 54a: pop2
      // 54b: pop2
      // 54c: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getValue ()Ljava/awt/Color;
      // 54f: astore 5
      // 551: aload 0
      // 552: goto 56c
      // 555: aload 6
      // 557: ldc2_w -8812983108251736827
      // 55a: lload 2
      // 55b: invokedynamic g (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/setting/ColorSetting; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 560: ldc2_w -8810901981886262930
      // 563: lload 2
      // 564: pop2
      // 565: pop2
      // 566: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getValue ()Ljava/awt/Color;
      // 569: astore 5
      // 56b: aload 0
      // 56c: ldc2_w -8823281277895096185
      // 56f: lload 2
      // 570: pop2
      // 571: pop2
      // 572: invokevirtual net/minecraft/class_2382.method_10263 ()I
      // 575: istore 8
      // 577: aload 6
      // 579: aload 0
      // 57a: dup
      // 57b: ldc2_w -8825112445820587432
      // 57e: lload 2
      // 57f: pop2
      // 580: pop2
      // 581: invokevirtual net/minecraft/class_2382.method_10264 ()I
      // 584: istore 9
      // 586: ldc2_w -8809483381623405318
      // 589: lload 2
      // 58a: pop2
      // 58b: pop2
      // 58c: invokevirtual net/minecraft/class_2382.method_10260 ()I
      // 58f: istore 10
      // 591: ldc2_w -8809456338096346154
      // 594: lload 2
      // 595: invokedynamic g (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59a: ldc2_w -8810288842268338216
      // 59d: lload 2
      // 59e: pop2
      // 59f: pop2
      // 5a0: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 5a3: checkcast java/lang/Boolean
      // 5a6: ldc2_w -8823719817950461942
      // 5a9: lload 2
      // 5aa: pop2
      // 5ab: pop2
      // 5ac: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 5af: aload 4
      // 5b1: ifnull 62b
      // 5b4: ifeq 683
      // 5b7: goto 5c4
      // 5ba: ldc2_w -8824682507059995928
      // 5bd: lload 2
      // 5be: invokedynamic v (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c3: athrow
      // 5c4: ldc2_w -8826314040120519598
      // 5c7: lload 2
      // 5c8: pop2
      // 5c9: pop2
      // 5ca: getstatic org/rusherhack/client/impl/render/ϋ.Ӑ Lorg/rusherhack/client/impl/render/ϋ;
      // 5cd: ldc2_w -8813307587743973665
      // 5d0: lload 2
      // 5d1: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_4604; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d6: aload 0
      // 5d7: ldc2_w -8823380919493680414
      // 5da: lload 2
      // 5db: pop2
      // 5dc: pop2
      // 5dd: checkcast net/minecraft/class_2382
      // 5e0: invokestatic net/minecraft/class_243.method_24953 (Lnet/minecraft/class_2382;)Lnet/minecraft/class_243;
      // 5e3: dconst_1
      // 5e4: aload 6
      // 5e6: ldc2_w -8825424356643749160
      // 5e9: lload 2
      // 5ea: invokedynamic g (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5ef: ldc2_w -8810288842268338216
      // 5f2: lload 2
      // 5f3: pop2
      // 5f4: pop2
      // 5f5: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 5f8: checkcast java/lang/Float
      // 5fb: ldc2_w -8809904722592386710
      // 5fe: lload 2
      // 5ff: pop2
      // 600: pop2
      // 601: invokevirtual java/lang/Float.floatValue ()F
      // 604: f2d
      // 605: dconst_1
      // 606: ldc2_w -8809967090367373835
      // 609: lload 2
      // 60a: pop2
      // 60b: pop2
      // 60c: checkcast net/minecraft/class_243
      // 60f: invokestatic net/minecraft/class_238.method_30048 (Lnet/minecraft/class_243;DDD)Lnet/minecraft/class_238;
      // 612: ldc2_w -8824800461262218115
      // 615: lload 2
      // 616: pop2
      // 617: pop2
      // 618: checkcast net/minecraft/class_238
      // 61b: invokevirtual net/minecraft/class_4604.method_23093 (Lnet/minecraft/class_238;)Z
      // 61e: goto 62b
      // 621: ldc2_w -8824682507059995928
      // 624: lload 2
      // 625: invokedynamic v (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62a: athrow
      // 62b: ifne 63c
      // 62e: aload 1
      // 62f: goto 4f5
      // 632: ldc2_w -8824682507059995928
      // 635: lload 2
      // 636: invokedynamic v (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63b: athrow
      // 63c: aload 6
      // 63e: iload 8
      // 640: i2d
      // 641: iload 9
      // 643: i2d
      // 644: iload 10
      // 646: i2d
      // 647: dconst_1
      // 648: aload 6
      // 64a: ldc2_w -8825424356643749160
      // 64d: lload 2
      // 64e: invokedynamic g (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 653: ldc2_w -8810288842268338216
      // 656: lload 2
      // 657: pop2
      // 658: pop2
      // 659: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 65c: checkcast java/lang/Float
      // 65f: ldc2_w -8809904722592386710
      // 662: lload 2
      // 663: pop2
      // 664: pop2
      // 665: invokevirtual java/lang/Float.floatValue ()F
      // 668: f2d
      // 669: dconst_1
      // 66a: aload 5
      // 66c: ldc2_w -8812922384728294081
      // 66f: lload 2
      // 670: pop2
      // 671: pop2
      // 672: invokevirtual java/awt/Color.getRGB ()I
      // 675: ldc2_w -8823955803162941894
      // 678: lload 2
      // 679: invokedynamic ù (Ljava/lang/Object;DDDDDDIJJ)V bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67e: aload 4
      // 680: ifnonnull 4f4
      // 683: aload 7
      // 685: iload 8
      // 687: i2d
      // 688: iload 9
      // 68a: i2d
      // 68b: iload 10
      // 68d: i2d
      // 68e: dconst_1
      // 68f: aload 6
      // 691: ldc2_w -8822575271472931466
      // 694: lload 2
      // 695: invokedynamic g (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69a: ldc2_w -8810288842268338216
      // 69d: lload 2
      // 69e: pop2
      // 69f: pop2
      // 6a0: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 6a3: checkcast java/lang/Float
      // 6a6: ldc2_w -8809904722592386710
      // 6a9: lload 2
      // 6aa: pop2
      // 6ab: pop2
      // 6ac: invokevirtual java/lang/Float.floatValue ()F
      // 6af: f2d
      // 6b0: dconst_1
      // 6b1: bipush 3
      // 6b2: bipush 5
      // 6b3: iand
      // 6b4: dup
      // 6b5: dup
      // 6b6: pop2
      // 6b7: aload 6
      // 6b9: ldc2_w -8824823595163913624
      // 6bc: lload 2
      // 6bd: invokedynamic g (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c2: ldc2_w -8810288842268338216
      // 6c5: lload 2
      // 6c6: pop2
      // 6c7: pop2
      // 6c8: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 6cb: checkcast java/lang/Boolean
      // 6ce: ldc2_w -8823719817950461942
      // 6d1: lload 2
      // 6d2: pop2
      // 6d3: pop2
      // 6d4: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 6d7: aload 5
      // 6d9: ldc2_w -8812922384728294081
      // 6dc: lload 2
      // 6dd: pop2
      // 6de: pop2
      // 6df: invokevirtual java/awt/Color.getRGB ()I
      // 6e2: ldc2_w -8823632353763384337
      // 6e5: lload 2
      // 6e6: pop2
      // 6e7: pop2
      // 6e8: invokeinterface org/rusherhack/client/api/render/IRenderer3D.drawBox (DDDDDDZZI)V 16
      // 6ed: aload 4
      // 6ef: ifnonnull 4f4
      // 6f2: aload 6
      // 6f4: aload 4
      // 6f6: ifnull 736
      // 6f9: ldc2_w -8809610374559573461
      // 6fc: lload 2
      // 6fd: invokedynamic g (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 702: ldc2_w -8810288842268338216
      // 705: lload 2
      // 706: pop2
      // 707: pop2
      // 708: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 70b: goto 718
      // 70e: ldc2_w -8824682507059995928
      // 711: lload 2
      // 712: invokedynamic v (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 717: athrow
      // 718: checkcast java/lang/Boolean
      // 71b: ldc2_w -8823719817950461942
      // 71e: lload 2
      // 71f: pop2
      // 720: pop2
      // 721: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 724: ifeq a52
      // 727: aload 6
      // 729: goto 736
      // 72c: ldc2_w -8824682507059995928
      // 72f: lload 2
      // 730: invokedynamic v (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 735: athrow
      // 736: ldc2_w -8826576219625508349
      // 739: lload 2
      // 73a: invokedynamic g (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73f: ldc2_w -8810513589074839126
      // 742: lload 2
      // 743: pop2
      // 744: pop2
      // 745: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 74a: astore 1
      // 74b: aload 1
      // 74c: ldc2_w -8826864578746597345
      // 74f: lload 2
      // 750: pop2
      // 751: pop2
      // 752: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 757: ifeq a3c
      // 75a: aload 1
      // 75b: ldc2_w -8826693136501758292
      // 75e: lload 2
      // 75f: pop2
      // 760: pop2
      // 761: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 766: checkcast net/minecraft/class_2338
      // 769: astore 0
      // 76a: aload 6
      // 76c: ldc2_w -8809191409379452231
      // 76f: lload 2
      // 770: invokedynamic g (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 775: aload 4
      // 777: ifnull a47
      // 77a: aload 0
      // 77b: ldc2_w -8823602542685112961
      // 77e: lload 2
      // 77f: pop2
      // 780: pop2
      // 781: invokeinterface java/util/List.contains (Ljava/lang/Object;)Z 2
      // 786: ifeq 7a4
      // 789: goto 796
      // 78c: ldc2_w -8824682507059995928
      // 78f: lload 2
      // 790: invokedynamic v (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 795: athrow
      // 796: aload 1
      // 797: goto 74c
      // 79a: ldc2_w -8824682507059995928
      // 79d: lload 2
      // 79e: invokedynamic v (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a3: athrow
      // 7a4: aload 0
      // 7a5: ldc2_w -8826406725718371806
      // 7a8: lload 2
      // 7a9: invokedynamic v (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7ae: dup
      // 7af: astore 5
      // 7b1: ifnonnull 7c2
      // 7b4: aload 1
      // 7b5: goto 74c
      // 7b8: ldc2_w -8824682507059995928
      // 7bb: lload 2
      // 7bc: invokedynamic v (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c1: athrow
      // 7c2: aload 6
      // 7c4: dup
      // 7c5: ldc2_w -8809191409379452231
      // 7c8: lload 2
      // 7c9: invokedynamic g (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7ce: aload 5
      // 7d0: ldc2_w -8825827523766636978
      // 7d3: lload 2
      // 7d4: pop2
      // 7d5: pop2
      // 7d6: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 7db: aload 6
      // 7dd: ldc2_w -8824219141862083502
      // 7e0: lload 2
      // 7e1: invokedynamic g (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/setting/ColorSetting; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e6: ldc2_w -8810901981886262930
      // 7e9: lload 2
      // 7ea: pop2
      // 7eb: pop2
      // 7ec: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getValue ()Ljava/awt/Color;
      // 7ef: astore 8
      // 7f1: aload 0
      // 7f2: dup
      // 7f3: dup_x1
      // 7f4: ldc2_w -8823281277895096185
      // 7f7: lload 2
      // 7f8: pop2
      // 7f9: pop2
      // 7fa: invokevirtual net/minecraft/class_2382.method_10263 ()I
      // 7fd: istore 9
      // 7ff: ldc2_w -8825112445820587432
      // 802: lload 2
      // 803: pop2
      // 804: pop2
      // 805: invokevirtual net/minecraft/class_2382.method_10264 ()I
      // 808: istore 10
      // 80a: ldc2_w -8809483381623405318
      // 80d: lload 2
      // 80e: pop2
      // 80f: pop2
      // 810: invokevirtual net/minecraft/class_2382.method_10260 ()I
      // 813: istore 11
      // 815: pop
      // 816: ldc2_w -8809456338096346154
      // 819: lload 2
      // 81a: invokedynamic g (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 81f: ldc2_w -8810288842268338216
      // 822: lload 2
      // 823: pop2
      // 824: pop2
      // 825: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 828: checkcast java/lang/Boolean
      // 82b: aload 4
      // 82d: ifnull 880
      // 830: ldc2_w -8823719817950461942
      // 833: lload 2
      // 834: pop2
      // 835: pop2
      // 836: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 839: aload 6
      // 83b: swap
      // 83c: ifeq 86e
      // 83f: goto 84c
      // 842: ldc2_w -8824682507059995928
      // 845: lload 2
      // 846: invokedynamic v (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84b: athrow
      // 84c: ldc2_w -8825424356643749160
      // 84f: lload 2
      // 850: invokedynamic g (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 855: ldc2_w -8810288842268338216
      // 858: lload 2
      // 859: pop2
      // 85a: pop2
      // 85b: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 85e: checkcast java/lang/Float
      // 861: goto 883
      // 864: ldc2_w -8824682507059995928
      // 867: lload 2
      // 868: invokedynamic v (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 86d: athrow
      // 86e: ldc2_w -8822575271472931466
      // 871: lload 2
      // 872: invokedynamic g (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 877: ldc2_w -8810288842268338216
      // 87a: lload 2
      // 87b: pop2
      // 87c: pop2
      // 87d: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 880: checkcast java/lang/Float
      // 883: ldc2_w -8809904722592386710
      // 886: lload 2
      // 887: pop2
      // 888: pop2
      // 889: invokevirtual java/lang/Float.floatValue ()F
      // 88c: fstore 12
      // 88e: new net/minecraft/class_238
      // 891: dup
      // 892: iload 9
      // 894: i2d
      // 895: iload 10
      // 897: i2d
      // 898: iload 11
      // 89a: i2d
      // 89b: iload 9
      // 89d: bipush 5
      // 89e: bipush 2
      // 89f: ishr
      // 8a0: dup
      // 8a1: dup
      // 8a2: pop2
      // 8a3: iadd
      // 8a4: i2d
      // 8a5: iload 10
      // 8a7: i2f
      // 8a8: fload 12
      // 8aa: fadd
      // 8ab: f2d
      // 8ac: iload 11
      // 8ae: bipush 2
      // 8af: bipush 3
      // 8b0: ixor
      // 8b1: dup
      // 8b2: dup
      // 8b3: pop2
      // 8b4: iadd
      // 8b5: i2d
      // 8b6: invokespecial net/minecraft/class_238.<init> (DDDDDD)V
      // 8b9: astore 13
      // 8bb: new net/minecraft/class_238
      // 8be: dup
      // 8bf: aload 5
      // 8c1: ldc2_w -8823281277895096185
      // 8c4: lload 2
      // 8c5: pop2
      // 8c6: pop2
      // 8c7: invokevirtual net/minecraft/class_2382.method_10263 ()I
      // 8ca: i2d
      // 8cb: aload 5
      // 8cd: ldc2_w -8825112445820587432
      // 8d0: lload 2
      // 8d1: pop2
      // 8d2: pop2
      // 8d3: invokevirtual net/minecraft/class_2382.method_10264 ()I
      // 8d6: i2d
      // 8d7: aload 5
      // 8d9: ldc2_w -8809483381623405318
      // 8dc: lload 2
      // 8dd: pop2
      // 8de: pop2
      // 8df: invokevirtual net/minecraft/class_2382.method_10260 ()I
      // 8e2: i2d
      // 8e3: aload 5
      // 8e5: ldc2_w -8823281277895096185
      // 8e8: lload 2
      // 8e9: pop2
      // 8ea: pop2
      // 8eb: invokevirtual net/minecraft/class_2382.method_10263 ()I
      // 8ee: bipush 3
      // 8ef: bipush 1
      // 8f0: ishr
      // 8f1: dup
      // 8f2: dup
      // 8f3: pop2
      // 8f4: iadd
      // 8f5: i2d
      // 8f6: aload 5
      // 8f8: ldc2_w -8825112445820587432
      // 8fb: lload 2
      // 8fc: pop2
      // 8fd: pop2
      // 8fe: invokevirtual net/minecraft/class_2382.method_10264 ()I
      // 901: i2f
      // 902: fload 12
      // 904: fadd
      // 905: f2d
      // 906: aload 5
      // 908: ldc2_w -8809483381623405318
      // 90b: lload 2
      // 90c: pop2
      // 90d: pop2
      // 90e: invokevirtual net/minecraft/class_2382.method_10260 ()I
      // 911: bipush 2
      // 912: bipush 3
      // 913: ixor
      // 914: dup
      // 915: dup
      // 916: pop2
      // 917: iadd
      // 918: i2d
      // 919: invokespecial net/minecraft/class_238.<init> (DDDDDD)V
      // 91c: astore 14
      // 91e: aload 13
      // 920: aload 14
      // 922: ldc2_w -8812521950329282821
      // 925: lload 2
      // 926: pop2
      // 927: pop2
      // 928: checkcast net/minecraft/class_238
      // 92b: invokevirtual net/minecraft/class_238.method_991 (Lnet/minecraft/class_238;)Lnet/minecraft/class_238;
      // 92e: ldc2_w -8823507952133617066
      // 931: lload 2
      // 932: pop2
      // 933: pop2
      // 934: checkcast net/minecraft/class_238
      // 937: invokestatic net/minecraft/class_259.method_1078 (Lnet/minecraft/class_238;)Lnet/minecraft/class_265;
      // 93a: dup
      // 93b: astore 15
      // 93d: iload 9
      // 93f: ineg
      // 940: i2d
      // 941: iload 10
      // 943: ineg
      // 944: i2d
      // 945: iload 11
      // 947: ineg
      // 948: i2d
      // 949: ldc2_w -8810170172454224210
      // 94c: lload 2
      // 94d: pop2
      // 94e: pop2
      // 94f: invokevirtual net/minecraft/class_265.method_1096 (DDD)Lnet/minecraft/class_265;
      // 952: astore 15
      // 954: aload 4
      // 956: ifnull a37
      // 959: aload 6
      // 95b: ldc2_w -8809456338096346154
      // 95e: lload 2
      // 95f: invokedynamic g (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 964: ldc2_w -8810288842268338216
      // 967: lload 2
      // 968: pop2
      // 969: pop2
      // 96a: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 96d: checkcast java/lang/Boolean
      // 970: ldc2_w -8823719817950461942
      // 973: lload 2
      // 974: pop2
      // 975: pop2
      // 976: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 979: ifeq 9eb
      // 97c: goto 989
      // 97f: ldc2_w -8824682507059995928
      // 982: lload 2
      // 983: invokedynamic v (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 988: athrow
      // 989: aload 6
      // 98b: iload 9
      // 98d: i2d
      // 98e: iload 10
      // 990: i2d
      // 991: iload 11
      // 993: i2d
      // 994: aload 15
      // 996: ldc2_w -8824609225200351302
      // 999: lload 2
      // 99a: pop2
      // 99b: pop2
      // 99c: getstatic net/minecraft/class_2350$class_2351.field_11048 Lnet/minecraft/class_2350$class_2351;
      // 99f: ldc2_w -8825471126300028195
      // 9a2: lload 2
      // 9a3: pop2
      // 9a4: pop2
      // 9a5: checkcast net/minecraft/class_2350$class_2351
      // 9a8: invokevirtual net/minecraft/class_265.method_1105 (Lnet/minecraft/class_2350$class_2351;)D
      // 9ab: fload 12
      // 9ad: f2d
      // 9ae: aload 15
      // 9b0: ldc2_w -8824289115908733317
      // 9b3: lload 2
      // 9b4: pop2
      // 9b5: pop2
      // 9b6: getstatic net/minecraft/class_2350$class_2351.field_11051 Lnet/minecraft/class_2350$class_2351;
      // 9b9: ldc2_w -8825471126300028195
      // 9bc: lload 2
      // 9bd: pop2
      // 9be: pop2
      // 9bf: checkcast net/minecraft/class_2350$class_2351
      // 9c2: invokevirtual net/minecraft/class_265.method_1105 (Lnet/minecraft/class_2350$class_2351;)D
      // 9c5: aload 8
      // 9c7: ldc2_w -8812922384728294081
      // 9ca: lload 2
      // 9cb: pop2
      // 9cc: pop2
      // 9cd: invokevirtual java/awt/Color.getRGB ()I
      // 9d0: ldc2_w -8823955803162941894
      // 9d3: lload 2
      // 9d4: invokedynamic ù (Ljava/lang/Object;DDDDDDIJJ)V bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9d9: aload 4
      // 9db: ifnonnull 74b
      // 9de: goto 9eb
      // 9e1: ldc2_w -8824682507059995928
      // 9e4: lload 2
      // 9e5: invokedynamic v (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9ea: athrow
      // 9eb: aload 7
      // 9ed: aload 15
      // 9ef: iload 9
      // 9f1: i2d
      // 9f2: iload 10
      // 9f4: i2d
      // 9f5: iload 11
      // 9f7: i2d
      // 9f8: bipush 2
      // 9f9: bipush 3
      // 9fa: ixor
      // 9fb: dup
      // 9fc: dup
      // 9fd: pop2
      // 9fe: aload 6
      // a00: ldc2_w -8824823595163913624
      // a03: lload 2
      // a04: invokedynamic g (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a09: ldc2_w -8810288842268338216
      // a0c: lload 2
      // a0d: pop2
      // a0e: pop2
      // a0f: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // a12: checkcast java/lang/Boolean
      // a15: ldc2_w -8823719817950461942
      // a18: lload 2
      // a19: pop2
      // a1a: pop2
      // a1b: invokevirtual java/lang/Boolean.booleanValue ()Z
      // a1e: aload 8
      // a20: ldc2_w -8812922384728294081
      // a23: lload 2
      // a24: pop2
      // a25: pop2
      // a26: invokevirtual java/awt/Color.getRGB ()I
      // a29: ldc2_w -8826111336779201635
      // a2c: lload 2
      // a2d: pop2
      // a2e: pop2
      // a2f: checkcast net/minecraft/class_265
      // a32: invokeinterface org/rusherhack/client/api/render/IRenderer3D.drawShape (Lnet/minecraft/class_265;DDDZZI)V 11
      // a37: aload 4
      // a39: ifnonnull 74b
      // a3c: aload 6
      // a3e: ldc2_w -8809191409379452231
      // a41: lload 2
      // a42: invokedynamic g (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/Module_25BD62.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a47: ldc2_w -8826798377516707536
      // a4a: lload 2
      // a4b: pop2
      // a4c: pop2
      // a4d: invokeinterface java/util/List.clear ()V 1
      // a52: aload 7
      // a54: ldc2_w -8811076136972639103
      // a57: lload 2
      // a58: pop2
      // a59: pop2
      // a5a: invokeinterface org/rusherhack/client/api/render/IRenderer3D.end ()V 1
      // a5f: return
   }

   private void ɐ(double param1, double param3, double param5, double param7, double param9, double param11, int param13) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_25BD62.a J
      // 003: ldc2_w 19814572517479
      // 006: lxor
      // 007: lstore 14
      // 009: aload 0
      // 00a: astore 18
      // 00c: ldc2_w 5855646163743374431
      // 00f: lload 14
      // 011: pop2
      // 012: pop2
      // 013: invokestatic org/rusherhack/client/impl/Module_1796C2.Շ ()Ljava/lang/String;
      // 016: ldc2_w 5869205322342924451
      // 019: lload 14
      // 01b: pop2
      // 01c: pop2
      // 01d: getstatic org/rusherhack/client/impl/render/ϋ.Ӑ Lorg/rusherhack/client/impl/render/ϋ;
      // 020: astore 17
      // 022: astore 16
      // 024: aload 18
      // 026: ldc2_w 5871105051034368763
      // 029: lload 14
      // 02b: pop2
      // 02c: pop2
      // 02d: getfield org/rusherhack/client/impl/Module_25BD62.Ҷ Lorg/rusherhack/core/setting/EnumSetting;
      // 030: ldc2_w 5857681156933534505
      // 033: lload 14
      // 035: pop2
      // 036: pop2
      // 037: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 03a: checkcast org/rusherhack/client/impl/Enum_E6BD02
      // 03d: ldc2_w 5858822454352309784
      // 040: lload 14
      // 042: pop2
      // 043: pop2
      // 044: getstatic org/rusherhack/client/impl/Enum_E6BD02.BOTTOM Lorg/rusherhack/client/impl/Enum_E6BD02;
      // 047: ldc2_w 5858060953044044997
      // 04a: lload 14
      // 04c: pop2
      // 04d: pop2
      // 04e: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 051: dup
      // 052: istore 0
      // 053: aload 16
      // 055: ifnull 08f
      // 058: ifeq 092
      // 05b: goto 06c
      // 05e: ldc2_w 5870819263233789465
      // 061: lload 14
      // 063: pop2
      // 064: pop2
      // 065: checkcast net/minecraft/class_151
      // 068: invokestatic org/rusherhack/client/impl/Module_25BD62.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 06b: athrow
      // 06c: iload 13
      // 06e: bipush 3
      // 06f: bipush 4
      // 070: iand
      // 071: bipush 1
      // 072: dup
      // 073: pop2
      // 074: ldc2_w 5871419635993799851
      // 077: lload 14
      // 079: pop2
      // 07a: pop2
      // 07b: invokestatic org/rusherhack/core/utils/ColorUtils.transparency (II)I
      // 07e: goto 08f
      // 081: ldc2_w 5870819263233789465
      // 084: lload 14
      // 086: pop2
      // 087: pop2
      // 088: checkcast net/minecraft/class_151
      // 08b: invokestatic org/rusherhack/client/impl/Module_25BD62.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 08e: athrow
      // 08f: goto 094
      // 092: iload 13
      // 094: istore 19
      // 096: iload 0
      // 097: aload 16
      // 099: ifnull 0c5
      // 09c: ifeq 0c3
      // 09f: goto 0b0
      // 0a2: ldc2_w 5870819263233789465
      // 0a5: lload 14
      // 0a7: pop2
      // 0a8: pop2
      // 0a9: checkcast net/minecraft/class_151
      // 0ac: invokestatic org/rusherhack/client/impl/Module_25BD62.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0af: athrow
      // 0b0: iload 13
      // 0b2: goto 0d5
      // 0b5: ldc2_w 5870819263233789465
      // 0b8: lload 14
      // 0ba: pop2
      // 0bb: pop2
      // 0bc: checkcast net/minecraft/class_151
      // 0bf: invokestatic org/rusherhack/client/impl/Module_25BD62.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c2: athrow
      // 0c3: iload 13
      // 0c5: bipush 2
      // 0c6: bipush 5
      // 0c7: iand
      // 0c8: bipush 1
      // 0c9: dup
      // 0ca: pop2
      // 0cb: ldc2_w 5871419635993799851
      // 0ce: lload 14
      // 0d0: pop2
      // 0d1: pop2
      // 0d2: invokestatic org/rusherhack/core/utils/ColorUtils.transparency (II)I
      // 0d5: istore 0
      // 0d6: dload 1
      // 0d7: dstore 1
      // 0d8: dload 3
      // 0d9: dstore 3
      // 0da: dload 5
      // 0dc: dstore 5
      // 0de: dload 1
      // 0df: dload 7
      // 0e1: dadd
      // 0e2: dstore 7
      // 0e4: dload 3
      // 0e5: dload 9
      // 0e7: dadd
      // 0e8: dstore 9
      // 0ea: dload 5
      // 0ec: dload 11
      // 0ee: dadd
      // 0ef: dstore 11
      // 0f1: dload 1
      // 0f2: aload 17
      // 0f4: dup_x2
      // 0f5: dload 1
      // 0f6: dload 7
      // 0f8: aload 17
      // 0fa: dup_x2
      // 0fb: aload 17
      // 0fd: dload 1
      // 0fe: dup2_x1
      // 0ff: aload 17
      // 101: dload 1
      // 102: dload 3
      // 103: dload 5
      // 105: iload 0
      // 106: dload 7
      // 108: dload 3
      // 109: dload 5
      // 10b: iload 0
      // 10c: dload 7
      // 10e: dload 3
      // 10f: dload 11
      // 111: iload 0
      // 112: dload 1
      // 113: dload 3
      // 114: dload 11
      // 116: iload 0
      // 117: ldc2_w 5870470004785377240
      // 11a: lload 14
      // 11c: pop2
      // 11d: pop2
      // 11e: invokevirtual org/rusherhack/client/impl/render/C_95F83B.drawQuad (DDDIDDDIDDDIDDDI)V
      // 121: dload 9
      // 123: dload 5
      // 125: iload 19
      // 127: dload 7
      // 129: dload 9
      // 12b: dload 5
      // 12d: iload 19
      // 12f: dload 7
      // 131: dload 9
      // 133: dload 11
      // 135: iload 19
      // 137: dload 1
      // 138: dload 9
      // 13a: dload 11
      // 13c: iload 19
      // 13e: ldc2_w 5870470004785377240
      // 141: lload 14
      // 143: pop2
      // 144: pop2
      // 145: invokevirtual org/rusherhack/client/impl/render/C_95F83B.drawQuad (DDDIDDDIDDDIDDDI)V
      // 148: dload 3
      // 149: dload 5
      // 14b: iload 0
      // 14c: dload 7
      // 14e: dload 3
      // 14f: dload 5
      // 151: iload 0
      // 152: dload 7
      // 154: dload 9
      // 156: dload 5
      // 158: iload 19
      // 15a: dload 1
      // 15b: dload 9
      // 15d: dload 5
      // 15f: iload 19
      // 161: ldc2_w 5870470004785377240
      // 164: lload 14
      // 166: pop2
      // 167: pop2
      // 168: invokevirtual org/rusherhack/client/impl/render/C_95F83B.drawQuad (DDDIDDDIDDDIDDDI)V
      // 16b: dload 3
      // 16c: dload 5
      // 16e: iload 0
      // 16f: dload 7
      // 171: dload 3
      // 172: dload 11
      // 174: iload 0
      // 175: dload 7
      // 177: dload 9
      // 179: dload 11
      // 17b: iload 19
      // 17d: dload 7
      // 17f: dload 9
      // 181: dload 5
      // 183: iload 19
      // 185: ldc2_w 5870470004785377240
      // 188: lload 14
      // 18a: pop2
      // 18b: pop2
      // 18c: invokevirtual org/rusherhack/client/impl/render/C_95F83B.drawQuad (DDDIDDDIDDDIDDDI)V
      // 18f: dload 3
      // 190: dload 11
      // 192: iload 0
      // 193: dload 7
      // 195: dload 3
      // 196: dload 11
      // 198: iload 0
      // 199: dload 7
      // 19b: dload 9
      // 19d: dload 11
      // 19f: iload 19
      // 1a1: dload 1
      // 1a2: dload 9
      // 1a4: dload 11
      // 1a6: iload 19
      // 1a8: ldc2_w 5870470004785377240
      // 1ab: lload 14
      // 1ad: pop2
      // 1ae: pop2
      // 1af: invokevirtual org/rusherhack/client/impl/render/C_95F83B.drawQuad (DDDIDDDIDDDIDDDI)V
      // 1b2: dload 3
      // 1b3: dload 5
      // 1b5: iload 0
      // 1b6: dload 1
      // 1b7: dload 3
      // 1b8: dload 11
      // 1ba: iload 0
      // 1bb: dload 1
      // 1bc: dload 9
      // 1be: dload 11
      // 1c0: iload 19
      // 1c2: dload 1
      // 1c3: dload 9
      // 1c5: dload 5
      // 1c7: iload 19
      // 1c9: ldc2_w 5870470004785377240
      // 1cc: lload 14
      // 1ce: pop2
      // 1cf: pop2
      // 1d0: invokevirtual org/rusherhack/client/impl/render/C_95F83B.drawQuad (DDDIDDDIDDDIDDDI)V
      // 1d3: return
   }

   public static class_2338 ԥ(class_2338 param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_25BD62.a J
      // 003: ldc2_w 78854644374094
      // 006: lxor
      // 007: lstore 1
      // 008: aload 0
      // 009: astore 4
      // 00b: ldc2_w 2552846974309776945
      // 00e: lload 1
      // 00f: pop2
      // 010: pop2
      // 011: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 014: ldc2_w 2549814389820894953
      // 017: lload 1
      // 018: pop2
      // 019: pop2
      // 01a: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 01d: aload 4
      // 01f: bipush 1
      // 020: dup
      // 021: pop2
      // 022: bipush -1
      // 023: bipush 1
      // 024: dup
      // 025: pop2
      // 026: bipush 3
      // 027: bipush 3
      // 028: ixor
      // 029: dup_x1
      // 02a: bipush 1
      // 02b: dup
      // 02c: pop2
      // 02d: ldc2_w 2548323222765226164
      // 030: lload 1
      // 031: pop2
      // 032: pop2
      // 033: invokevirtual net/minecraft/class_2338.method_10069 (III)Lnet/minecraft/class_2338;
      // 036: ldc2_w 2547558893307126547
      // 039: lload 1
      // 03a: pop2
      // 03b: pop2
      // 03c: checkcast net/minecraft/class_2338
      // 03f: invokevirtual net/minecraft/class_1937.method_8320 (Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;
      // 042: ldc2_w 2546375142061089652
      // 045: lload 1
      // 046: pop2
      // 047: pop2
      // 048: invokevirtual net/minecraft/class_4970$class_4971.method_26204 ()Lnet/minecraft/class_2248;
      // 04b: astore 10
      // 04d: ldc2_w 2552846974309776945
      // 050: lload 1
      // 051: pop2
      // 052: pop2
      // 053: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 056: ldc2_w 2549814389820894953
      // 059: lload 1
      // 05a: pop2
      // 05b: pop2
      // 05c: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 05f: aload 4
      // 061: bipush 2
      // 062: bipush 5
      // 063: iand
      // 064: bipush 1
      // 065: dup
      // 066: pop2
      // 067: bipush 3
      // 068: bipush 3
      // 069: ixor
      // 06a: bipush 1
      // 06b: dup
      // 06c: pop2
      // 06d: bipush -1
      // 06e: bipush 1
      // 06f: dup
      // 070: pop2
      // 071: ldc2_w 2548323222765226164
      // 074: lload 1
      // 075: pop2
      // 076: pop2
      // 077: invokevirtual net/minecraft/class_2338.method_10069 (III)Lnet/minecraft/class_2338;
      // 07a: ldc2_w 2547558893307126547
      // 07d: lload 1
      // 07e: pop2
      // 07f: pop2
      // 080: checkcast net/minecraft/class_2338
      // 083: invokevirtual net/minecraft/class_1937.method_8320 (Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;
      // 086: ldc2_w 2546375142061089652
      // 089: lload 1
      // 08a: pop2
      // 08b: pop2
      // 08c: invokevirtual net/minecraft/class_4970$class_4971.method_26204 ()Lnet/minecraft/class_2248;
      // 08f: astore 11
      // 091: ldc2_w 2552846974309776945
      // 094: lload 1
      // 095: pop2
      // 096: pop2
      // 097: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 09a: ldc2_w 2549814389820894953
      // 09d: lload 1
      // 09e: pop2
      // 09f: pop2
      // 0a0: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 0a3: aload 4
      // 0a5: bipush 1
      // 0a6: dup
      // 0a7: pop2
      // 0a8: bipush 3
      // 0a9: bipush 2
      // 0aa: ishr
      // 0ab: bipush 1
      // 0ac: dup
      // 0ad: pop2
      // 0ae: bipush 3
      // 0af: bipush 3
      // 0b0: ixor
      // 0b1: bipush 3
      // 0b2: bipush 1
      // 0b3: ishr
      // 0b4: dup_x2
      // 0b5: dup
      // 0b6: pop2
      // 0b7: ldc2_w 2548323222765226164
      // 0ba: lload 1
      // 0bb: pop2
      // 0bc: pop2
      // 0bd: invokevirtual net/minecraft/class_2338.method_10069 (III)Lnet/minecraft/class_2338;
      // 0c0: ldc2_w 2547558893307126547
      // 0c3: lload 1
      // 0c4: pop2
      // 0c5: pop2
      // 0c6: checkcast net/minecraft/class_2338
      // 0c9: invokevirtual net/minecraft/class_1937.method_8320 (Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;
      // 0cc: ldc2_w 2546375142061089652
      // 0cf: lload 1
      // 0d0: pop2
      // 0d1: pop2
      // 0d2: invokevirtual net/minecraft/class_4970$class_4971.method_26204 ()Lnet/minecraft/class_2248;
      // 0d5: astore 6
      // 0d7: ldc2_w 2552846974309776945
      // 0da: lload 1
      // 0db: pop2
      // 0dc: pop2
      // 0dd: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0e0: ldc2_w 2549814389820894953
      // 0e3: lload 1
      // 0e4: pop2
      // 0e5: pop2
      // 0e6: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 0e9: aload 4
      // 0eb: bipush 3
      // 0ec: bipush 3
      // 0ed: ixor
      // 0ee: bipush 1
      // 0ef: dup
      // 0f0: pop2
      // 0f1: bipush 3
      // 0f2: bipush 2
      // 0f3: ishr
      // 0f4: bipush 1
      // 0f5: dup
      // 0f6: pop2
      // 0f7: bipush 5
      // 0f8: bipush 2
      // 0f9: ishr
      // 0fa: dup
      // 0fb: dup
      // 0fc: pop2
      // 0fd: ldc2_w 2548323222765226164
      // 100: lload 1
      // 101: pop2
      // 102: pop2
      // 103: invokevirtual net/minecraft/class_2338.method_10069 (III)Lnet/minecraft/class_2338;
      // 106: ldc2_w 2547558893307126547
      // 109: lload 1
      // 10a: pop2
      // 10b: pop2
      // 10c: checkcast net/minecraft/class_2338
      // 10f: invokevirtual net/minecraft/class_1937.method_8320 (Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;
      // 112: ldc2_w 2546375142061089652
      // 115: lload 1
      // 116: pop2
      // 117: pop2
      // 118: invokevirtual net/minecraft/class_4970$class_4971.method_26204 ()Lnet/minecraft/class_2248;
      // 11b: astore 7
      // 11d: ldc2_w 2552846974309776945
      // 120: lload 1
      // 121: pop2
      // 122: pop2
      // 123: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 126: ldc2_w 2549814389820894953
      // 129: lload 1
      // 12a: pop2
      // 12b: pop2
      // 12c: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 12f: aload 4
      // 131: bipush -1
      // 132: bipush 1
      // 133: dup
      // 134: pop2
      // 135: bipush 5
      // 136: bipush 3
      // 137: ishr
      // 138: bipush 1
      // 139: dup
      // 13a: pop2
      // 13b: bipush 3
      // 13c: bipush 4
      // 13d: iand
      // 13e: bipush 1
      // 13f: dup
      // 140: pop2
      // 141: ldc2_w 2548323222765226164
      // 144: lload 1
      // 145: pop2
      // 146: pop2
      // 147: invokevirtual net/minecraft/class_2338.method_10069 (III)Lnet/minecraft/class_2338;
      // 14a: ldc2_w 2547558893307126547
      // 14d: lload 1
      // 14e: pop2
      // 14f: pop2
      // 150: checkcast net/minecraft/class_2338
      // 153: invokevirtual net/minecraft/class_1937.method_8320 (Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;
      // 156: ldc2_w 2546375142061089652
      // 159: lload 1
      // 15a: pop2
      // 15b: pop2
      // 15c: invokevirtual net/minecraft/class_4970$class_4971.method_26204 ()Lnet/minecraft/class_2248;
      // 15f: astore 8
      // 161: ldc2_w 2551916580142452342
      // 164: lload 1
      // 165: pop2
      // 166: pop2
      // 167: invokestatic org/rusherhack/client/impl/Module_1796C2.Շ ()Ljava/lang/String;
      // 16a: bipush 3
      // 16b: bipush 4
      // 16c: iand
      // 16d: bipush 1
      // 16e: dup
      // 16f: pop2
      // 170: istore 9
      // 172: aconst_null
      // 173: astore 0
      // 174: astore 3
      // 175: aload 11
      // 177: ldc2_w 2547482164073172906
      // 17a: lload 1
      // 17b: pop2
      // 17c: pop2
      // 17d: checkcast net/minecraft/class_2248
      // 180: invokestatic org/rusherhack/client/impl/Module_25BD62.ț (Lnet/minecraft/class_2248;)Z
      // 183: ifne 1a7
      // 186: aload 4
      // 188: bipush 5
      // 189: bipush 3
      // 18a: ishr
      // 18b: bipush 5
      // 18c: bipush 2
      // 18d: ishr
      // 18e: iinc 9 1
      // 191: dup
      // 192: pop2
      // 193: bipush 2
      // 194: bipush 5
      // 195: iand
      // 196: bipush 1
      // 197: dup
      // 198: pop2
      // 199: bipush -1
      // 19a: bipush 1
      // 19b: dup
      // 19c: pop2
      // 19d: ldc2_w 2548323222765226164
      // 1a0: lload 1
      // 1a1: pop2
      // 1a2: pop2
      // 1a3: invokevirtual net/minecraft/class_2338.method_10069 (III)Lnet/minecraft/class_2338;
      // 1a6: astore 0
      // 1a7: aload 6
      // 1a9: ldc2_w 2547482164073172906
      // 1ac: lload 1
      // 1ad: pop2
      // 1ae: pop2
      // 1af: checkcast net/minecraft/class_2248
      // 1b2: invokestatic org/rusherhack/client/impl/Module_25BD62.ț (Lnet/minecraft/class_2248;)Z
      // 1b5: aload 3
      // 1b6: ifnull 1fd
      // 1b9: ifne 1ef
      // 1bc: goto 1cc
      // 1bf: ldc2_w 2544536750341848112
      // 1c2: lload 1
      // 1c3: pop2
      // 1c4: pop2
      // 1c5: checkcast net/minecraft/class_151
      // 1c8: invokestatic org/rusherhack/client/impl/Module_25BD62.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1cb: athrow
      // 1cc: aload 4
      // 1ce: bipush 2
      // 1cf: bipush 3
      // 1d0: ixor
      // 1d1: dup
      // 1d2: iinc 9 1
      // 1d5: pop2
      // 1d6: bipush 2
      // 1d7: bipush 5
      // 1d8: iand
      // 1d9: bipush 1
      // 1da: dup
      // 1db: pop2
      // 1dc: bipush 3
      // 1dd: bipush 3
      // 1de: ixor
      // 1df: bipush 4
      // 1e0: bipush 5
      // 1e1: ixor
      // 1e2: dup_x2
      // 1e3: dup
      // 1e4: pop2
      // 1e5: ldc2_w 2548323222765226164
      // 1e8: lload 1
      // 1e9: pop2
      // 1ea: pop2
      // 1eb: invokevirtual net/minecraft/class_2338.method_10069 (III)Lnet/minecraft/class_2338;
      // 1ee: astore 0
      // 1ef: aload 7
      // 1f1: ldc2_w 2547482164073172906
      // 1f4: lload 1
      // 1f5: pop2
      // 1f6: pop2
      // 1f7: checkcast net/minecraft/class_2248
      // 1fa: invokestatic org/rusherhack/client/impl/Module_25BD62.ț (Lnet/minecraft/class_2248;)Z
      // 1fd: aload 3
      // 1fe: ifnull 245
      // 201: ifne 237
      // 204: goto 214
      // 207: ldc2_w 2544536750341848112
      // 20a: lload 1
      // 20b: pop2
      // 20c: pop2
      // 20d: checkcast net/minecraft/class_151
      // 210: invokestatic org/rusherhack/client/impl/Module_25BD62.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 213: athrow
      // 214: aload 4
      // 216: bipush 5
      // 217: bipush 3
      // 218: ishr
      // 219: bipush 2
      // 21a: bipush 3
      // 21b: ixor
      // 21c: iinc 9 1
      // 21f: dup
      // 220: pop2
      // 221: bipush 3
      // 222: bipush 2
      // 223: ishr
      // 224: bipush 1
      // 225: dup
      // 226: pop2
      // 227: bipush 5
      // 228: bipush 2
      // 229: ishr
      // 22a: dup
      // 22b: dup
      // 22c: pop2
      // 22d: ldc2_w 2548323222765226164
      // 230: lload 1
      // 231: pop2
      // 232: pop2
      // 233: invokevirtual net/minecraft/class_2338.method_10069 (III)Lnet/minecraft/class_2338;
      // 236: astore 0
      // 237: aload 8
      // 239: ldc2_w 2547482164073172906
      // 23c: lload 1
      // 23d: pop2
      // 23e: pop2
      // 23f: checkcast net/minecraft/class_2248
      // 242: invokestatic org/rusherhack/client/impl/Module_25BD62.ț (Lnet/minecraft/class_2248;)Z
      // 245: aload 3
      // 246: ifnull 27f
      // 249: ifne 27d
      // 24c: goto 25c
      // 24f: ldc2_w 2544536750341848112
      // 252: lload 1
      // 253: pop2
      // 254: pop2
      // 255: checkcast net/minecraft/class_151
      // 258: invokestatic org/rusherhack/client/impl/Module_25BD62.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 25b: athrow
      // 25c: aload 4
      // 25e: bipush -1
      // 25f: bipush 4
      // 260: bipush 5
      // 261: ixor
      // 262: iinc 9 1
      // 265: dup
      // 266: pop2
      // 267: bipush 2
      // 268: bipush 5
      // 269: iand
      // 26a: bipush 1
      // 26b: dup
      // 26c: pop2
      // 26d: bipush 5
      // 26e: bipush 3
      // 26f: ishr
      // 270: bipush 1
      // 271: dup
      // 272: pop2
      // 273: ldc2_w 2548323222765226164
      // 276: lload 1
      // 277: pop2
      // 278: pop2
      // 279: invokevirtual net/minecraft/class_2338.method_10069 (III)Lnet/minecraft/class_2338;
      // 27c: astore 0
      // 27d: iload 9
      // 27f: aload 3
      // 280: ifnull 2b9
      // 283: bipush 3
      // 284: bipush 5
      // 285: iand
      // 286: dup
      // 287: dup
      // 288: pop2
      // 289: if_icmpeq 2ab
      // 28c: goto 29c
      // 28f: ldc2_w 2544536750341848112
      // 292: lload 1
      // 293: pop2
      // 294: pop2
      // 295: checkcast net/minecraft/class_151
      // 298: invokestatic org/rusherhack/client/impl/Module_25BD62.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 29b: athrow
      // 29c: aconst_null
      // 29d: areturn
      // 29e: ldc2_w 2544536750341848112
      // 2a1: lload 1
      // 2a2: pop2
      // 2a3: pop2
      // 2a4: checkcast net/minecraft/class_151
      // 2a7: invokestatic org/rusherhack/client/impl/Module_25BD62.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2aa: athrow
      // 2ab: aload 10
      // 2ad: ldc2_w 2547482164073172906
      // 2b0: lload 1
      // 2b1: pop2
      // 2b2: pop2
      // 2b3: checkcast net/minecraft/class_2248
      // 2b6: invokestatic org/rusherhack/client/impl/Module_25BD62.ț (Lnet/minecraft/class_2248;)Z
      // 2b9: aload 3
      // 2ba: ifnull 301
      // 2bd: ifne 2df
      // 2c0: goto 2d0
      // 2c3: ldc2_w 2544536750341848112
      // 2c6: lload 1
      // 2c7: pop2
      // 2c8: pop2
      // 2c9: checkcast net/minecraft/class_151
      // 2cc: invokestatic org/rusherhack/client/impl/Module_25BD62.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2cf: athrow
      // 2d0: aconst_null
      // 2d1: areturn
      // 2d2: ldc2_w 2544536750341848112
      // 2d5: lload 1
      // 2d6: pop2
      // 2d7: pop2
      // 2d8: checkcast net/minecraft/class_151
      // 2db: invokestatic org/rusherhack/client/impl/Module_25BD62.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2de: athrow
      // 2df: ldc2_w 2552846974309776945
      // 2e2: lload 1
      // 2e3: pop2
      // 2e4: pop2
      // 2e5: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2e8: ldc2_w 2549814389820894953
      // 2eb: lload 1
      // 2ec: pop2
      // 2ed: pop2
      // 2ee: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 2f1: aload 4
      // 2f3: ldc2_w 2548801096978311423
      // 2f6: lload 1
      // 2f7: pop2
      // 2f8: pop2
      // 2f9: checkcast net/minecraft/class_2338
      // 2fc: invokeinterface net/minecraft/class_4538.method_22347 (Lnet/minecraft/class_2338;)Z 2
      // 301: aload 3
      // 302: ifnull 362
      // 305: ifne 327
      // 308: goto 318
      // 30b: ldc2_w 2544536750341848112
      // 30e: lload 1
      // 30f: pop2
      // 310: pop2
      // 311: checkcast net/minecraft/class_151
      // 314: invokestatic org/rusherhack/client/impl/Module_25BD62.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 317: athrow
      // 318: aconst_null
      // 319: areturn
      // 31a: ldc2_w 2544536750341848112
      // 31d: lload 1
      // 31e: pop2
      // 31f: pop2
      // 320: checkcast net/minecraft/class_151
      // 323: invokestatic org/rusherhack/client/impl/Module_25BD62.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 326: athrow
      // 327: ldc2_w 2552846974309776945
      // 32a: lload 1
      // 32b: pop2
      // 32c: pop2
      // 32d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 330: ldc2_w 2549814389820894953
      // 333: lload 1
      // 334: pop2
      // 335: pop2
      // 336: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 339: aload 4
      // 33b: bipush 1
      // 33c: dup
      // 33d: pop2
      // 33e: bipush 5
      // 33f: bipush 2
      // 340: ishr
      // 341: dup
      // 342: dup
      // 343: pop2
      // 344: bipush 3
      // 345: bipush 3
      // 346: ixor
      // 347: dup_x1
      // 348: bipush 1
      // 349: dup
      // 34a: pop2
      // 34b: ldc2_w 2548323222765226164
      // 34e: lload 1
      // 34f: pop2
      // 350: pop2
      // 351: invokevirtual net/minecraft/class_2338.method_10069 (III)Lnet/minecraft/class_2338;
      // 354: ldc2_w 2548801096978311423
      // 357: lload 1
      // 358: pop2
      // 359: pop2
      // 35a: checkcast net/minecraft/class_2338
      // 35d: invokeinterface net/minecraft/class_4538.method_22347 (Lnet/minecraft/class_2338;)Z 2
      // 362: aload 3
      // 363: ifnull 3c1
      // 366: ifne 388
      // 369: goto 379
      // 36c: ldc2_w 2544536750341848112
      // 36f: lload 1
      // 370: pop2
      // 371: pop2
      // 372: checkcast net/minecraft/class_151
      // 375: invokestatic org/rusherhack/client/impl/Module_25BD62.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 378: athrow
      // 379: aconst_null
      // 37a: areturn
      // 37b: ldc2_w 2544536750341848112
      // 37e: lload 1
      // 37f: pop2
      // 380: pop2
      // 381: checkcast net/minecraft/class_151
      // 384: invokestatic org/rusherhack/client/impl/Module_25BD62.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 387: athrow
      // 388: ldc2_w 2552846974309776945
      // 38b: lload 1
      // 38c: pop2
      // 38d: pop2
      // 38e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 391: ldc2_w 2549814389820894953
      // 394: lload 1
      // 395: pop2
      // 396: pop2
      // 397: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 39a: aload 4
      // 39c: bipush 1
      // 39d: dup
      // 39e: pop2
      // 39f: bipush 2
      // 3a0: bipush 1
      // 3a1: dup
      // 3a2: pop2
      // 3a3: bipush 3
      // 3a4: bipush 3
      // 3a5: ixor
      // 3a6: dup_x1
      // 3a7: bipush 1
      // 3a8: dup
      // 3a9: pop2
      // 3aa: ldc2_w 2548323222765226164
      // 3ad: lload 1
      // 3ae: pop2
      // 3af: pop2
      // 3b0: invokevirtual net/minecraft/class_2338.method_10069 (III)Lnet/minecraft/class_2338;
      // 3b3: ldc2_w 2548801096978311423
      // 3b6: lload 1
      // 3b7: pop2
      // 3b8: pop2
      // 3b9: checkcast net/minecraft/class_2338
      // 3bc: invokeinterface net/minecraft/class_4538.method_22347 (Lnet/minecraft/class_2338;)Z 2
      // 3c1: aload 3
      // 3c2: ifnull 408
      // 3c5: ifne 3e7
      // 3c8: goto 3d8
      // 3cb: ldc2_w 2544536750341848112
      // 3ce: lload 1
      // 3cf: pop2
      // 3d0: pop2
      // 3d1: checkcast net/minecraft/class_151
      // 3d4: invokestatic org/rusherhack/client/impl/Module_25BD62.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3d7: athrow
      // 3d8: aconst_null
      // 3d9: areturn
      // 3da: ldc2_w 2544536750341848112
      // 3dd: lload 1
      // 3de: pop2
      // 3df: pop2
      // 3e0: checkcast net/minecraft/class_151
      // 3e3: invokestatic org/rusherhack/client/impl/Module_25BD62.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3e6: athrow
      // 3e7: ldc2_w 2552846974309776945
      // 3ea: lload 1
      // 3eb: pop2
      // 3ec: pop2
      // 3ed: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 3f0: ldc2_w 2549814389820894953
      // 3f3: lload 1
      // 3f4: pop2
      // 3f5: pop2
      // 3f6: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 3f9: aload 0
      // 3fa: ldc2_w 2548801096978311423
      // 3fd: lload 1
      // 3fe: pop2
      // 3ff: pop2
      // 400: checkcast net/minecraft/class_2338
      // 403: invokeinterface net/minecraft/class_4538.method_22347 (Lnet/minecraft/class_2338;)Z 2
      // 408: aload 3
      // 409: ifnull 469
      // 40c: ifeq 7c6
      // 40f: goto 41f
      // 412: ldc2_w 2544536750341848112
      // 415: lload 1
      // 416: pop2
      // 417: pop2
      // 418: checkcast net/minecraft/class_151
      // 41b: invokestatic org/rusherhack/client/impl/Module_25BD62.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 41e: athrow
      // 41f: ldc2_w 2552846974309776945
      // 422: lload 1
      // 423: pop2
      // 424: pop2
      // 425: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 428: ldc2_w 2549814389820894953
      // 42b: lload 1
      // 42c: pop2
      // 42d: pop2
      // 42e: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 431: aload 0
      // 432: bipush 1
      // 433: dup
      // 434: pop2
      // 435: bipush 4
      // 436: bipush 5
      // 437: ixor
      // 438: dup
      // 439: dup
      // 43a: pop2
      // 43b: bipush 2
      // 43c: bipush 5
      // 43d: iand
      // 43e: dup_x1
      // 43f: bipush 1
      // 440: dup
      // 441: pop2
      // 442: ldc2_w 2548323222765226164
      // 445: lload 1
      // 446: pop2
      // 447: pop2
      // 448: invokevirtual net/minecraft/class_2338.method_10069 (III)Lnet/minecraft/class_2338;
      // 44b: ldc2_w 2548801096978311423
      // 44e: lload 1
      // 44f: pop2
      // 450: pop2
      // 451: checkcast net/minecraft/class_2338
      // 454: invokeinterface net/minecraft/class_4538.method_22347 (Lnet/minecraft/class_2338;)Z 2
      // 459: goto 469
      // 45c: ldc2_w 2544536750341848112
      // 45f: lload 1
      // 460: pop2
      // 461: pop2
      // 462: checkcast net/minecraft/class_151
      // 465: invokestatic org/rusherhack/client/impl/Module_25BD62.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 468: athrow
      // 469: aload 3
      // 46a: ifnull 4c8
      // 46d: ifeq 7c6
      // 470: goto 480
      // 473: ldc2_w 2544536750341848112
      // 476: lload 1
      // 477: pop2
      // 478: pop2
      // 479: checkcast net/minecraft/class_151
      // 47c: invokestatic org/rusherhack/client/impl/Module_25BD62.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 47f: athrow
      // 480: ldc2_w 2552846974309776945
      // 483: lload 1
      // 484: pop2
      // 485: pop2
      // 486: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 489: ldc2_w 2549814389820894953
      // 48c: lload 1
      // 48d: pop2
      // 48e: pop2
      // 48f: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 492: aload 0
      // 493: bipush 1
      // 494: dup
      // 495: pop2
      // 496: bipush 2
      // 497: bipush 1
      // 498: dup
      // 499: pop2
      // 49a: bipush 3
      // 49b: bipush 4
      // 49c: iand
      // 49d: dup_x1
      // 49e: bipush 1
      // 49f: dup
      // 4a0: pop2
      // 4a1: ldc2_w 2548323222765226164
      // 4a4: lload 1
      // 4a5: pop2
      // 4a6: pop2
      // 4a7: invokevirtual net/minecraft/class_2338.method_10069 (III)Lnet/minecraft/class_2338;
      // 4aa: ldc2_w 2548801096978311423
      // 4ad: lload 1
      // 4ae: pop2
      // 4af: pop2
      // 4b0: checkcast net/minecraft/class_2338
      // 4b3: invokeinterface net/minecraft/class_4538.method_22347 (Lnet/minecraft/class_2338;)Z 2
      // 4b8: goto 4c8
      // 4bb: ldc2_w 2544536750341848112
      // 4be: lload 1
      // 4bf: pop2
      // 4c0: pop2
      // 4c1: checkcast net/minecraft/class_151
      // 4c4: invokestatic org/rusherhack/client/impl/Module_25BD62.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4c7: athrow
      // 4c8: aload 3
      // 4c9: ifnull 636
      // 4cc: ifeq 7c6
      // 4cf: goto 4df
      // 4d2: ldc2_w 2544536750341848112
      // 4d5: lload 1
      // 4d6: pop2
      // 4d7: pop2
      // 4d8: checkcast net/minecraft/class_151
      // 4db: invokestatic org/rusherhack/client/impl/Module_25BD62.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4de: athrow
      // 4df: ldc2_w 2552846974309776945
      // 4e2: lload 1
      // 4e3: pop2
      // 4e4: pop2
      // 4e5: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 4e8: ldc2_w 2549814389820894953
      // 4eb: lload 1
      // 4ec: pop2
      // 4ed: pop2
      // 4ee: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 4f1: aload 0
      // 4f2: bipush 1
      // 4f3: dup
      // 4f4: pop2
      // 4f5: bipush -1
      // 4f6: bipush 1
      // 4f7: dup
      // 4f8: pop2
      // 4f9: bipush 3
      // 4fa: bipush 2
      // 4fb: ishr
      // 4fc: dup_x1
      // 4fd: bipush 1
      // 4fe: dup
      // 4ff: pop2
      // 500: ldc2_w 2548323222765226164
      // 503: lload 1
      // 504: pop2
      // 505: pop2
      // 506: invokevirtual net/minecraft/class_2338.method_10069 (III)Lnet/minecraft/class_2338;
      // 509: ldc2_w 2547558893307126547
      // 50c: lload 1
      // 50d: pop2
      // 50e: pop2
      // 50f: checkcast net/minecraft/class_2338
      // 512: invokevirtual net/minecraft/class_1937.method_8320 (Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;
      // 515: ldc2_w 2546375142061089652
      // 518: lload 1
      // 519: pop2
      // 51a: pop2
      // 51b: invokevirtual net/minecraft/class_4970$class_4971.method_26204 ()Lnet/minecraft/class_2248;
      // 51e: astore 10
      // 520: ldc2_w 2552846974309776945
      // 523: lload 1
      // 524: pop2
      // 525: pop2
      // 526: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 529: ldc2_w 2549814389820894953
      // 52c: lload 1
      // 52d: pop2
      // 52e: pop2
      // 52f: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 532: aload 0
      // 533: bipush 3
      // 534: bipush 3
      // 535: ixor
      // 536: bipush 1
      // 537: dup
      // 538: pop2
      // 539: bipush 3
      // 53a: bipush 3
      // 53b: ixor
      // 53c: bipush 1
      // 53d: dup
      // 53e: pop2
      // 53f: bipush -1
      // 540: bipush 1
      // 541: dup
      // 542: pop2
      // 543: ldc2_w 2548323222765226164
      // 546: lload 1
      // 547: pop2
      // 548: pop2
      // 549: invokevirtual net/minecraft/class_2338.method_10069 (III)Lnet/minecraft/class_2338;
      // 54c: ldc2_w 2547558893307126547
      // 54f: lload 1
      // 550: pop2
      // 551: pop2
      // 552: checkcast net/minecraft/class_2338
      // 555: invokevirtual net/minecraft/class_1937.method_8320 (Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;
      // 558: ldc2_w 2546375142061089652
      // 55b: lload 1
      // 55c: pop2
      // 55d: pop2
      // 55e: invokevirtual net/minecraft/class_4970$class_4971.method_26204 ()Lnet/minecraft/class_2248;
      // 561: astore 11
      // 563: ldc2_w 2552846974309776945
      // 566: lload 1
      // 567: pop2
      // 568: pop2
      // 569: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 56c: ldc2_w 2549814389820894953
      // 56f: lload 1
      // 570: pop2
      // 571: pop2
      // 572: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 575: aload 0
      // 576: bipush 1
      // 577: dup
      // 578: pop2
      // 579: bipush 3
      // 57a: bipush 2
      // 57b: ishr
      // 57c: bipush 1
      // 57d: dup
      // 57e: pop2
      // 57f: bipush 2
      // 580: bipush 5
      // 581: iand
      // 582: bipush 5
      // 583: bipush 2
      // 584: ishr
      // 585: dup_x2
      // 586: dup
      // 587: pop2
      // 588: ldc2_w 2548323222765226164
      // 58b: lload 1
      // 58c: pop2
      // 58d: pop2
      // 58e: invokevirtual net/minecraft/class_2338.method_10069 (III)Lnet/minecraft/class_2338;
      // 591: ldc2_w 2547558893307126547
      // 594: lload 1
      // 595: pop2
      // 596: pop2
      // 597: checkcast net/minecraft/class_2338
      // 59a: invokevirtual net/minecraft/class_1937.method_8320 (Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;
      // 59d: ldc2_w 2546375142061089652
      // 5a0: lload 1
      // 5a1: pop2
      // 5a2: pop2
      // 5a3: invokevirtual net/minecraft/class_4970$class_4971.method_26204 ()Lnet/minecraft/class_2248;
      // 5a6: astore 6
      // 5a8: ldc2_w 2552846974309776945
      // 5ab: lload 1
      // 5ac: pop2
      // 5ad: pop2
      // 5ae: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 5b1: ldc2_w 2549814389820894953
      // 5b4: lload 1
      // 5b5: pop2
      // 5b6: pop2
      // 5b7: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 5ba: aload 0
      // 5bb: bipush 3
      // 5bc: bipush 3
      // 5bd: ixor
      // 5be: bipush 1
      // 5bf: dup
      // 5c0: pop2
      // 5c1: bipush 3
      // 5c2: bipush 4
      // 5c3: iand
      // 5c4: bipush 1
      // 5c5: dup
      // 5c6: pop2
      // 5c7: bipush 3
      // 5c8: bipush 5
      // 5c9: iand
      // 5ca: dup
      // 5cb: dup
      // 5cc: pop2
      // 5cd: ldc2_w 2548323222765226164
      // 5d0: lload 1
      // 5d1: pop2
      // 5d2: pop2
      // 5d3: invokevirtual net/minecraft/class_2338.method_10069 (III)Lnet/minecraft/class_2338;
      // 5d6: ldc2_w 2547558893307126547
      // 5d9: lload 1
      // 5da: pop2
      // 5db: pop2
      // 5dc: checkcast net/minecraft/class_2338
      // 5df: invokevirtual net/minecraft/class_1937.method_8320 (Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;
      // 5e2: ldc2_w 2546375142061089652
      // 5e5: lload 1
      // 5e6: pop2
      // 5e7: pop2
      // 5e8: invokevirtual net/minecraft/class_4970$class_4971.method_26204 ()Lnet/minecraft/class_2248;
      // 5eb: astore 7
      // 5ed: ldc2_w 2552846974309776945
      // 5f0: lload 1
      // 5f1: pop2
      // 5f2: pop2
      // 5f3: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 5f6: ldc2_w 2549814389820894953
      // 5f9: lload 1
      // 5fa: pop2
      // 5fb: pop2
      // 5fc: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 5ff: aload 0
      // 600: bipush -1
      // 601: bipush 1
      // 602: dup
      // 603: pop2
      // 604: bipush 2
      // 605: bipush 5
      // 606: iand
      // 607: bipush 1
      // 608: dup
      // 609: pop2
      // 60a: bipush 3
      // 60b: bipush 3
      // 60c: ixor
      // 60d: bipush 1
      // 60e: dup
      // 60f: pop2
      // 610: ldc2_w 2548323222765226164
      // 613: lload 1
      // 614: pop2
      // 615: pop2
      // 616: invokevirtual net/minecraft/class_2338.method_10069 (III)Lnet/minecraft/class_2338;
      // 619: ldc2_w 2547558893307126547
      // 61c: lload 1
      // 61d: pop2
      // 61e: pop2
      // 61f: checkcast net/minecraft/class_2338
      // 622: invokevirtual net/minecraft/class_1937.method_8320 (Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;
      // 625: ldc2_w 2546375142061089652
      // 628: lload 1
      // 629: pop2
      // 62a: pop2
      // 62b: invokevirtual net/minecraft/class_4970$class_4971.method_26204 ()Lnet/minecraft/class_2248;
      // 62e: astore 8
      // 630: bipush 3
      // 631: bipush 2
      // 632: ishr
      // 633: bipush 1
      // 634: dup
      // 635: pop2
      // 636: istore 9
      // 638: aconst_null
      // 639: astore 5
      // 63b: aload 11
      // 63d: ldc2_w 2547482164073172906
      // 640: lload 1
      // 641: pop2
      // 642: pop2
      // 643: checkcast net/minecraft/class_2248
      // 646: invokestatic org/rusherhack/client/impl/Module_25BD62.ț (Lnet/minecraft/class_2248;)Z
      // 649: ifne 66d
      // 64c: aload 0
      // 64d: bipush 2
      // 64e: bipush 5
      // 64f: iand
      // 650: bipush 3
      // 651: bipush 5
      // 652: iand
      // 653: iinc 9 1
      // 656: dup
      // 657: pop2
      // 658: bipush 3
      // 659: bipush 3
      // 65a: ixor
      // 65b: bipush 1
      // 65c: dup
      // 65d: pop2
      // 65e: bipush -1
      // 65f: bipush 1
      // 660: dup
      // 661: pop2
      // 662: ldc2_w 2548323222765226164
      // 665: lload 1
      // 666: pop2
      // 667: pop2
      // 668: invokevirtual net/minecraft/class_2338.method_10069 (III)Lnet/minecraft/class_2338;
      // 66b: astore 5
      // 66d: aload 6
      // 66f: ldc2_w 2547482164073172906
      // 672: lload 1
      // 673: pop2
      // 674: pop2
      // 675: checkcast net/minecraft/class_2248
      // 678: invokestatic org/rusherhack/client/impl/Module_25BD62.ț (Lnet/minecraft/class_2248;)Z
      // 67b: aload 3
      // 67c: ifnull 6c3
      // 67f: ifne 6b5
      // 682: goto 692
      // 685: ldc2_w 2544536750341848112
      // 688: lload 1
      // 689: pop2
      // 68a: pop2
      // 68b: checkcast net/minecraft/class_151
      // 68e: invokestatic org/rusherhack/client/impl/Module_25BD62.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 691: athrow
      // 692: aload 0
      // 693: bipush 5
      // 694: bipush 2
      // 695: ishr
      // 696: dup
      // 697: iinc 9 1
      // 69a: pop2
      // 69b: bipush 3
      // 69c: bipush 2
      // 69d: ishr
      // 69e: bipush 1
      // 69f: dup
      // 6a0: pop2
      // 6a1: bipush 3
      // 6a2: bipush 2
      // 6a3: ishr
      // 6a4: bipush 2
      // 6a5: bipush 3
      // 6a6: ixor
      // 6a7: dup_x2
      // 6a8: dup
      // 6a9: pop2
      // 6aa: ldc2_w 2548323222765226164
      // 6ad: lload 1
      // 6ae: pop2
      // 6af: pop2
      // 6b0: invokevirtual net/minecraft/class_2338.method_10069 (III)Lnet/minecraft/class_2338;
      // 6b3: astore 5
      // 6b5: aload 7
      // 6b7: ldc2_w 2547482164073172906
      // 6ba: lload 1
      // 6bb: pop2
      // 6bc: pop2
      // 6bd: checkcast net/minecraft/class_2248
      // 6c0: invokestatic org/rusherhack/client/impl/Module_25BD62.ț (Lnet/minecraft/class_2248;)Z
      // 6c3: aload 3
      // 6c4: ifnull 70b
      // 6c7: ifne 6fd
      // 6ca: goto 6da
      // 6cd: ldc2_w 2544536750341848112
      // 6d0: lload 1
      // 6d1: pop2
      // 6d2: pop2
      // 6d3: checkcast net/minecraft/class_151
      // 6d6: invokestatic org/rusherhack/client/impl/Module_25BD62.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6d9: athrow
      // 6da: aload 0
      // 6db: bipush 3
      // 6dc: bipush 4
      // 6dd: iand
      // 6de: bipush 5
      // 6df: bipush 2
      // 6e0: ishr
      // 6e1: iinc 9 1
      // 6e4: dup
      // 6e5: pop2
      // 6e6: bipush 5
      // 6e7: bipush 3
      // 6e8: ishr
      // 6e9: bipush 1
      // 6ea: dup
      // 6eb: pop2
      // 6ec: bipush 3
      // 6ed: bipush 5
      // 6ee: iand
      // 6ef: dup
      // 6f0: dup
      // 6f1: pop2
      // 6f2: ldc2_w 2548323222765226164
      // 6f5: lload 1
      // 6f6: pop2
      // 6f7: pop2
      // 6f8: invokevirtual net/minecraft/class_2338.method_10069 (III)Lnet/minecraft/class_2338;
      // 6fb: astore 5
      // 6fd: aload 8
      // 6ff: ldc2_w 2547482164073172906
      // 702: lload 1
      // 703: pop2
      // 704: pop2
      // 705: checkcast net/minecraft/class_2248
      // 708: invokestatic org/rusherhack/client/impl/Module_25BD62.ț (Lnet/minecraft/class_2248;)Z
      // 70b: aload 3
      // 70c: ifnull 745
      // 70f: ifne 743
      // 712: goto 722
      // 715: ldc2_w 2544536750341848112
      // 718: lload 1
      // 719: pop2
      // 71a: pop2
      // 71b: checkcast net/minecraft/class_151
      // 71e: invokestatic org/rusherhack/client/impl/Module_25BD62.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 721: athrow
      // 722: aload 0
      // 723: bipush -1
      // 724: bipush 2
      // 725: bipush 3
      // 726: ixor
      // 727: iinc 9 1
      // 72a: dup
      // 72b: pop2
      // 72c: bipush 2
      // 72d: bipush 5
      // 72e: iand
      // 72f: bipush 1
      // 730: dup
      // 731: pop2
      // 732: bipush 3
      // 733: bipush 2
      // 734: ishr
      // 735: bipush 1
      // 736: dup
      // 737: pop2
      // 738: ldc2_w 2548323222765226164
      // 73b: lload 1
      // 73c: pop2
      // 73d: pop2
      // 73e: invokevirtual net/minecraft/class_2338.method_10069 (III)Lnet/minecraft/class_2338;
      // 741: astore 5
      // 743: iload 9
      // 745: aload 3
      // 746: ifnull 77f
      // 749: bipush 2
      // 74a: bipush 3
      // 74b: ixor
      // 74c: dup
      // 74d: dup
      // 74e: pop2
      // 74f: if_icmpne 7c6
      // 752: goto 762
      // 755: ldc2_w 2544536750341848112
      // 758: lload 1
      // 759: pop2
      // 75a: pop2
      // 75b: checkcast net/minecraft/class_151
      // 75e: invokestatic org/rusherhack/client/impl/Module_25BD62.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 761: athrow
      // 762: aload 4
      // 764: aload 5
      // 766: ldc2_w 2549278309016724850
      // 769: lload 1
      // 76a: pop2
      // 76b: pop2
      // 76c: invokevirtual net/minecraft/class_2382.equals (Ljava/lang/Object;)Z
      // 76f: goto 77f
      // 772: ldc2_w 2544536750341848112
      // 775: lload 1
      // 776: pop2
      // 777: pop2
      // 778: checkcast net/minecraft/class_151
      // 77b: invokestatic org/rusherhack/client/impl/Module_25BD62.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 77e: athrow
      // 77f: aload 3
      // 780: ifnull 7b4
      // 783: ifeq 7c6
      // 786: goto 796
      // 789: ldc2_w 2544536750341848112
      // 78c: lload 1
      // 78d: pop2
      // 78e: pop2
      // 78f: checkcast net/minecraft/class_151
      // 792: invokestatic org/rusherhack/client/impl/Module_25BD62.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 795: athrow
      // 796: aload 10
      // 798: ldc2_w 2547482164073172906
      // 79b: lload 1
      // 79c: pop2
      // 79d: pop2
      // 79e: checkcast net/minecraft/class_2248
      // 7a1: invokestatic org/rusherhack/client/impl/Module_25BD62.ț (Lnet/minecraft/class_2248;)Z
      // 7a4: goto 7b4
      // 7a7: ldc2_w 2544536750341848112
      // 7aa: lload 1
      // 7ab: pop2
      // 7ac: pop2
      // 7ad: checkcast net/minecraft/class_151
      // 7b0: invokestatic org/rusherhack/client/impl/Module_25BD62.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 7b3: athrow
      // 7b4: ifeq 7c6
      // 7b7: aload 0
      // 7b8: areturn
      // 7b9: ldc2_w 2544536750341848112
      // 7bc: lload 1
      // 7bd: pop2
      // 7be: pop2
      // 7bf: checkcast net/minecraft/class_151
      // 7c2: invokestatic org/rusherhack/client/impl/Module_25BD62.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 7c5: athrow
      // 7c6: aconst_null
      // 7c7: areturn
   }

   static {
      b();
      long var11 = a ^ 981585681820L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)((int)(var11 << var14 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[20];
      int var18 = 0;
      String var17 = "U·É%Ë¯>\u001biñàhÁX¯S\u0010Ñ\u00916Ý\u0007\u008c³\u0014´ºùy>#\u00137 E(\u009a\u000b4\u000bê¨µ|ølV\u0018\"¤Úàå\u0090½Óû\u0017iÂ)RZ³W\u000f\u0018=uW6Á¾ý\u0084GÄ{\u0016\u0094l9Ìýiß-Öù\u0017! \u0001¨;\u0085\u0099\u0004´\u0012¹á\u0081¸jÓäÅúl\u0012\u008c¨}¤:)t\u0015&\u0096\u009cë\u0081\u0010Y8½\u0092\u001e[\u0093Í®80í\u0017Ó\u001aç\u0010¦\u0089¼\u0004V$\u0088\u0005\u0085^\u0001;ÛÄ\u008aª\u0018-¶ºËf(\"Cì\u0015ìlñ\u0086y\u009e0ß\bõåÐ:>8\u0090*Ã(t\b\u000bjÂ\u0094Ä1\u0093*\u0098:\u008eÅ\u001c5y\u0094\u0081\u0003{*=z³\u008f°ÿHµ %\u001c¯È\u008eéÄQ\u0003\u0006\u001dN\u0012¾}\u001a\u00993\u001cÑ\u0089\u0010ÊÝCa\u0007÷!ì\u0015²l¸bR+,\u0010IºÚË^\u0002=Õ\u007fX¶\u001bÙ±\u009en\u0010?\u0001¥\u0096Ù\n\u0002\u0096TÊ0½¾D^\u0095\u0010\b¡¨vdû¨íøa`ío8»Ã\u0010Ý\u0006§K\u0083ø\u0007\fcü¹zìÈ;Þ\u0010$7ô\u008dÐ N\u000f`p \u0091hõ6\u0005\u0010zS~ëÃ\u0013\u0096W\u0006r-Í\fËÑ\"\u00180J÷O\u0011`nÓaÑÙV7´\bryò\u008dÙµTá?\u00101\u008crñoñe¯G8\f\"\u000e§à\f";
      int var19 = "U·É%Ë¯>\u001biñàhÁX¯S\u0010Ñ\u00916Ý\u0007\u008c³\u0014´ºùy>#\u00137 E(\u009a\u000b4\u000bê¨µ|ølV\u0018\"¤Úàå\u0090½Óû\u0017iÂ)RZ³W\u000f\u0018=uW6Á¾ý\u0084GÄ{\u0016\u0094l9Ìýiß-Öù\u0017! \u0001¨;\u0085\u0099\u0004´\u0012¹á\u0081¸jÓäÅúl\u0012\u008c¨}¤:)t\u0015&\u0096\u009cë\u0081\u0010Y8½\u0092\u001e[\u0093Í®80í\u0017Ó\u001aç\u0010¦\u0089¼\u0004V$\u0088\u0005\u0085^\u0001;ÛÄ\u008aª\u0018-¶ºËf(\"Cì\u0015ìlñ\u0086y\u009e0ß\bõåÐ:>8\u0090*Ã(t\b\u000bjÂ\u0094Ä1\u0093*\u0098:\u008eÅ\u001c5y\u0094\u0081\u0003{*=z³\u008f°ÿHµ %\u001c¯È\u008eéÄQ\u0003\u0006\u001dN\u0012¾}\u001a\u00993\u001cÑ\u0089\u0010ÊÝCa\u0007÷!ì\u0015²l¸bR+,\u0010IºÚË^\u0002=Õ\u007fX¶\u001bÙ±\u009en\u0010?\u0001¥\u0096Ù\n\u0002\u0096TÊ0½¾D^\u0095\u0010\b¡¨vdû¨íøa`ío8»Ã\u0010Ý\u0006§K\u0083ø\u0007\fcü¹zìÈ;Þ\u0010$7ô\u008dÐ N\u000f`p \u0091hõ6\u0005\u0010zS~ëÃ\u0013\u0096W\u0006r-Í\fËÑ\"\u00180J÷O\u0011`nÓaÑÙV7´\bryò\u008dÙµTá?\u00101\u008crñoñe¯G8\f\"\u000e§à\f"
         .length();
      char var16 = 16;
      int var24 = -1;

      label54:
      while (true) {
         String var25 = var17.substring(++var24, var24 + var16);
         int var10001 = -1;

         while (true) {
            byte[] var21 = var13.doFinal(var25.getBytes("ISO-8859-1"));
            String var36 = a(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var36;
                  if ((var24 += var16) >= var19) {
                     b = var20;
                     c = new String[20];
                     i = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var11 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[9];
                     int var3 = 0;
                     String var4 = "·2[ì&\u0080¨°\u0015ÑPõ^ñ /\u008b\u000e1\u007f\u0099ò¶J\u0002À·}%\u0086Yù\u000f5\u0003\\s\u0001Ð\\æ{3b\u0080d1\u0006³ZÏã\u007f½»è";
                     int var5 = "·2[ì&\u0080¨°\u0015ÑPõ^ñ /\u008b\u000e1\u007f\u0099ò¶J\u0002À·}%\u0086Yù\u000f5\u0003\\s\u0001Ð\\æ{3b\u0080d1\u0006³ZÏã\u007f½»è"
                        .length();
                     byte var2 = 0;

                     label36:
                     while (true) {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        long[] var28 = var6;
                        var10001 = var3++;
                        long var40 = ((long)var7[0] & 255L) << 56
                           | ((long)var7[1] & 255L) << 48
                           | ((long)var7[2] & 255L) << 40
                           | ((long)var7[3] & 255L) << 32
                           | ((long)var7[4] & 255L) << 24
                           | ((long)var7[5] & 255L) << 16
                           | ((long)var7[6] & 255L) << 8
                           | (long)var7[7] & 255L;
                        byte var43 = -1;

                        while (true) {
                           long var8 = var40;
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
                           long var45 = ((long)var10[0] & 255L) << 56
                              | ((long)var10[1] & 255L) << 48
                              | ((long)var10[2] & 255L) << 40
                              | ((long)var10[3] & 255L) << 32
                              | ((long)var10[4] & 255L) << 24
                              | ((long)var10[5] & 255L) << 16
                              | ((long)var10[6] & 255L) << 8
                              | (long)var10[7] & 255L;
                           switch (var43) {
                              case 0:
                                 var28[var10001] = var45;
                                 if (var2 >= var5) {
                                    f = var6;
                                    g = new Integer[9];
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var45;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "¨U\u008a\u0013e\u001aM!\u0001h\u00956HÞ¿F";
                                 var5 = "¨U\u008a\u0013e\u001aM!\u0001h\u00956HÞ¿F".length();
                                 var2 = 0;
                           }

                           byte var34 = var2;
                           var2 += 8;
                           var7 = var4.substring(var34, var2).getBytes("ISO-8859-1");
                           var28 = var6;
                           var10001 = var3++;
                           var40 = ((long)var7[0] & 255L) << 56
                              | ((long)var7[1] & 255L) << 48
                              | ((long)var7[2] & 255L) << 40
                              | ((long)var7[3] & 255L) << 32
                              | ((long)var7[4] & 255L) << 24
                              | ((long)var7[5] & 255L) << 16
                              | ((long)var7[6] & 255L) << 8
                              | (long)var7[7] & 255L;
                           var43 = 0;
                        }
                     }
                  }

                  var16 = var17.charAt(var24);
                  break;
               default:
                  var20[var18++] = var36;
                  if ((var24 += var16) < var19) {
                     var16 = var17.charAt(var24);
                     continue label54;
                  }

                  var17 = "\u0010yÂÍú+±\u008fu^¤·`\u0002#\u0086\u0010\u0088}ç\u00862TÌ\u001c+Íi\u0084I¯ËE";
                  var19 = "\u0010yÂÍú+±\u008fu^¤·`\u0002#\u0086\u0010\u0088}ç\u00862TÌ\u001c+Íi\u0084I¯ËE".length();
                  var16 = 16;
                  var24 = -1;
            }

            var25 = var17.substring(++var24, var24 + var16);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 20930;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_25BD62", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_25BD62" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 10185;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_25BD62", var14);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_25BD62" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 36;
               case 1 -> 24;
               case 2 -> 56;
               case 3 -> 7;
               case 4 -> 58;
               case 5 -> 8;
               case 6 -> 41;
               case 7 -> 4;
               case 8 -> 34;
               case 9 -> 43;
               case 10 -> 12;
               case 11 -> 62;
               case 12 -> 9;
               case 13 -> 19;
               case 14 -> 39;
               case 15 -> 54;
               case 16 -> 20;
               case 17 -> 50;
               case 18 -> 10;
               case 19 -> 18;
               case 20 -> 32;
               case 21 -> 47;
               case 22 -> 30;
               case 23 -> 38;
               case 24 -> 15;
               case 25 -> 0;
               case 26 -> 33;
               case 27 -> 42;
               case 28 -> 37;
               case 29 -> 44;
               case 30 -> 46;
               case 31 -> 13;
               case 32 -> 23;
               case 33 -> 22;
               case 34 -> 6;
               case 35 -> 3;
               case 36 -> 55;
               case 37 -> 26;
               case 38 -> 21;
               case 39 -> 16;
               case 40 -> 45;
               case 41 -> 52;
               case 42 -> 57;
               case 43 -> 31;
               case 44 -> 17;
               case 45 -> 28;
               case 46 -> 40;
               case 47 -> 53;
               case 48 -> 51;
               case 49 -> 11;
               case 50 -> 27;
               case 51 -> 61;
               case 52 -> 59;
               case 53 -> 29;
               case 54 -> 25;
               case 55 -> 14;
               case 56 -> 60;
               case 57 -> 48;
               case 58 -> 49;
               case 59 -> 63;
               case 60 -> 5;
               case 61 -> 2;
               case 62 -> 35;
               default -> 1;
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
      j[0] = "$~]s}\u0013$~J/q\u001c>5J1q\t9D\u001ei&";
      j[1] = "-\u0000L0%\f-\u0000[l)\u00037K[r)\u00160:\n-{]";
      j[2] = "\u0011\b\u001dXln\r\u0012\u001f\u0004vz\u001d\u0011T\u0015rr\u001b\u0014\u000eXέ";
      j[3] = float.class;
      k[3] = "java/lang/Float";
      j[4] = "kh\u00142g\u001au`\u000e}\u0005\u0006r}";
      j[5] = "(\u0001\u0010H\":4\u001b\u0012\u00148.$\u0018Y\u0005<&\"\u001d\u0003H9\"7\u001fY'";
      j[6] = "i\u001f1V(\u0015u\u00053\n2\u0001e\u0006x\u001b5\u0012cC%\u001d.\u0014o\u00031V\u0018\u000fi\u00013\u001943c\u0019\"\u00114\u0007";
      j[7] = "!3\u0011K&M!3\u0006\u0017*B;x\u0006\t*W<\tWVx\u001ck5\t\u00048W\u0010dVVr";
      j[8] = boolean.class;
      k[8] = "java/lang/Boolean";
      j[9] = "{S<^\u0003j{S+\u0002\u000fea\u0018+\u001c\u000fpfi{A^";
      j[10] = "(V\u001444L4L\u0016h.X$O]y)K\"\n\u0000\u007f2M.J\u00144\u0015\\3P\u001at!";
      j[11] = "5^Yx;Z>QH7ZT5ZLm";
      j[12] = "9lIN!\r9l^\u0012-\u0002#'^\f-\u0017$V\fU}";
      j[13] = "\r\u0015'T\u001cM\u0013\u001d=\u001b{L\u0002\u00060A]J";
      j[14] = int.class;
      k[14] = "java/lang/Integer";
      j[15] = ";J\n:p30E\u001bu\u001c0>G\u0019:0";
      j[16] = "VG\\{D\u0000HOF4\f\u0000RE^s\u0005\u001b\u0012vX\u007f\u000e\u001c_G^\u007f";
      j[17] = "kk\u00015\\1wq\u0003iF%grHxA6a7\u0015~Z0mw\u00015`1i{\u0003i}!pm\u000fuI";
      j[18] = "2\u001cQ;(,.\u0006Sg28>\u0005\u0018v608\u0000B;34-\u0002\u0018ͥ";
      j[19] = "!ex?uJ*jip\bR9m`9";
      j[20] = "yi\u001e_G\nes\u001c\u0003]\u001eupW\u0012Y\u0016su\r_T\u000f\u007f5\f\u0005\\\u0013e5.\u001eG\u0013rN\r\u0018Y\f";
      j[21] = "6\n\"\"[\u001b6\n5~W\u0014,A5`W\u0001+0d?\u000e@";
      j[22] = "\u001d|h7S~\u0016syx;~\u0018|j";
      j[23] = "!sKT\u0005Y=iI\b\u001fM-j\u0002\u0019\u001bE+oXT\u0016\\'/k\u0016\u0018N/m_";
      j[24] = "c^Nc\u001a'~K\u0016A[*fM";
      j[25] = "i\u001b.x{&u\u0001,$a2e\u0002g5e:c\u0007=x`>v\u0005gĢ";
      j[26] = "5Y\u0004U\u0004r\u001c`\u0018O\u0006.\u0006t\bLM?\u0001g\u000e\t\u00109\u001aa\u0002I\u0004r=p\u001fS\n2\t.";
      j[27] = void.class;
      k[27] = "java/lang/Void";
      j[28] = "\ts1\u0006an\u0017{+I\u0000y\tw$\u0013<";
      j[29] = "K6\u000b\u001aB/W,\tFX;G/BW\\3A*\u0018\u001aQ*Mj\u0019@Y6Wj%@U7q0\u0005XC";
      j[30] = "\f\u001a\u0001(8;\u0010\u0000\u0003t\"/\u0000\u0003He&'\u0006\u0006\u0012(+>\nF\u0015c>:\n\u0006\u0001(\t!\u000f\u0007\u0014U/:\u0017\u0001\ba";
      j[31] = "*\u001cU%4\u00144\u0014Oj|\u0014.\u001eW-u\u000fn?L+v\u0004!\u0013p1j\u0011,\u0014F6";
      j[32] = "Zk)R.\u001eFq+\u000e4\nVr`\u001f3\u0019P7=\u0019(\u001f\\w)R\u0019\u0005@t\u001d\u0019(\u001f\\w)";
      j[33] = "hcb(v\u0011ty`tl\u0005dz+eh\rb\u007fq(e\u0014n?cce\u0010rc`(i\u000bcdic*)hupja";
      j[34] = "{\rp~\t\u0000R4ld\u000b\\H |g@MO3z\"\u001dKT5vb\t\u0000s$kx\u0007@Gz";
      j[35] = "R_\f\u0015P\u0015NE\u000eIJ\u0001^FEXN\tXC\u001f\u0015C\u0010T\u0003\r^C\u0014H_\u000e\u0015O\u000fYX\u0007^\f-RI\u001eWG#\\Y\u000e\\M\u0012D";
      j[36] = "\r>-\nM=\u0011$/VW)\u0001'dGP:\u0007b$KK!\u0004%)EK!\r\"dPF8\u0007b\u0004KK!\u0004%)EK!\r\"";
      j[37] = "^6m?MtB,ocW`R/$rPsTj\u007feVmBjI~SnC\u0011~xSr";
      j[38] = "VK&Tp6VK1\b|9L\u00001\u0016|,KqdI%";
      j[39] = "]\u0018?]K1]\u0018(\u0001G>GS(\u001fG+@\"yE\u001eh";
      j[40] = "}Q\u0014`3U}Q\u0003<?Zg\u001a\u0003\"?O`kR|j\u0004";
      j[41] = "\u000f\n&a\u0007j\u0013\u0010$=\u001d~\u0003\u0013o,\u0019v\u0005\u00165a7";
      j[42] = "+\u0012Pr\"X7\bR.8L'\u000b\u0019?<D!\u000eCr1]-NE9>I!\u0012\u0019\u0015\u0002H*\u0004R.5_w$";
      j[43] = "a^\"W\n\u0007a^5\u000b\u0006\b{\u00155\u0015\u0006\u001d|ddJR^+X:\u0018\u0014\u001dP\teLV";
      j[44] = "\r]cQ\tf\r]t\r\u0005i\u0017\u0016t\u0013\u0005|\u0010g#IT;";
      j[45] = "\nkA#A0\nkV\u007fM?\u0010 VaM*\u0017Q\u0007>\u0014";
      j[46] = "2n;/uc2n,syl(%,myy/T}7-";
      j[47] = double.class;
      k[47] = "java/lang/Double";
      j[48] = ".:A>Pz2 CbJn\"#\bsNf$&R>Ԝ";
      j[49] = "W7V\u000b_1a\u0012V\u000bHmm\u001dL@Hsm\bK1\u0019,?C\u0003";
      j[50] = "\u0006Wb\u001ce\u001e\u001aM`@\u007f\n\nN+Q{\u0002\fKq\u001cv\u001b\u0000\u000b`Dr\u0005\u001dV+@r\u0005\r@w\u001cR\u001d\fKq`r\u0005\r@w\u0001S";
      j[51] = "35w;\u0005N35`g\tA)~`y\tT.\u000f2#]\u0010";
      j[52] = "\u0012yz\u0004OP\u0012ymXC_\b2mFCJ\u000fC<\u001e\u0011";
      j[53] = "[<Z<3&[<M`?)AwM~?<F\u0006\u001a'fx";
      j[54] = "(M1\u001b|K(M&GpD2\u0006&YpQ5ww\u0000(";
      j[55] = "a?\u0011eIP}%\u00139SDm&X(WLk#\u0002eRH~!X\u0006";
      j[56] = "@ny`k<@nn<g3Z%n\"g&]T?{0d";
      j[57] = "Va1,$\u0010J{3p>\u0004Zxxa:\f\\}\",?\bI\u007fxp3\u000b]v$,Ν";
      j[58] = "\u0017\u0003iE0D\u0017\u0003~\u0019<K\rH~\u0007<^\n9/Yi\u001b";
      j[59] = ")SfT5d5Id\b/p%J/\u0019+x#OuT&a/\u000fS\u000f4y#SI\u001b$z\u0007qH";
      j[60] = "Rv7(\u001d2Nl5t\u0007&^o~e\u0003.Xj$(\u000e7T*#\u007f\u001c3Xi~O=\"Qe$o\u0000)pe>g\b\"O";
      j[61] = "P\b3xZlP\b$$VcJC$:VvM2vd\u000e2";
      j[62] = "\u0007\u0011j3l\u0002\f\u001e{|\u000b\u0000\u0019\u0015{70";
      j[63] = "!|Jnp\u001cT\\AaaS5RJje\tA";
      j[64] = "S]OkNOW\n\u0013c\u0013!\u0006\u001b\u001fr'\\\u0003\rv}EYQ^\u0004p\u0002\u001a\u0010a\u00066\u0006\u001aU\u0013\u000bqE[j\u0011MuE\u001e\u0018\u001c\n6\u0004![\u0018La\u001c\u001b[\u000bIu~QQ\u0019M2\f\\\u0016Z\f\r\u000e\u001a\u0012ZI\u007f\u0003]Q\u001bv}EYQ^\u0004p\u0002\u001a\u0010aGtDM\b[GgAYj\u0011MuE\u001e\u0018\u001c\n6\u0004!\u001aZ\u000e6AS\u0017\u001dMw~QQ\u0019M2\f\\\u0016Z\f\rOXP\r\u00147OKU\u0019v}EYQ^\u0004p\u0002\u001a\u0010a\u00066\u0006\u001aU\u0013\u000bqE[j\u0011MuE\u001e\u0018\u001c\n6\u0004![\u0018La\u001c\u001b[\u000bIu~C\u0000\u0007\u00133\u0011F\u0004YH\r";
      j[65] = "9oAt(uxlJeRCBp\nm#m)b\u00163\"\u001fx-\u0015v*x} \u0010qR";
      j[66] = "\u000f\u001axpn\u001f^\u0016blT\u001c\\\u001cIp>.]\fnl2\u001aKpu0oEH\rm09O0\u0012xk1K_\u0017|5ju";
      j[67] = "oO3\bj\u000e{\b>K\u000e\u0007s\u001d;\u0019YP+HbL\u000e\u0014-\u001c\"\u0011i\u0000j\u0011a";
      j[68] = "\u0002\\FtGG\u0019@Q~}K\u0012YCs\u0011yE\u001e\u001b%F.\u0001\\Su\u0013\u0016\u0005LS-}\u0013\u0001\u001aRq\rO\u0002\u001c^\u0014";
      j[69] = ":NZ\u0017X3~M\u0012\u001d\"<\u0006EZ\u001bLo=J[\u0003OU6\u0004U\u000b\u0018n9\u0005M\b\"";
      j[70] = "\u0012J)\"\u0018|\u0006\r$a|u\u000e\u0018!3+\"VMyo|fP\u00198;\u001br\u0017\u0014{";
      j[71] = "o\u0011#W\u0019,rPb\u001d$#a\u0011\u0001\u0004@1a7\u0010'$}uW3\u000f\u001e}fR'm";
      j[72] = "Jq\u0005\t{\u000b\u000erM\u0003\u0001ȵv:O\u0003:R\u00047\b@{m\u0006q\f@>\u001f\u000b6O\u0001\u0001\u001dM2ODs\u0010\nq\u000e{qV\u000eqK\t|\u0011M0t\u000b:\u0015Mu\u0006\u0006}V\fJ\u0004@yVI8\t\u0007:\u0017v{\rAm\u000fL{\u001eDym\u0014 \u0012\u001e?\u0002\u0011$LE\u0001";
      j[73] = "9r\u001b?7o}qS5Mҷ\u0005,\r7pc8(\r#!";
      j[74] = "7\u0014m\u0015\u000e\u0017.\n\u007f\u00046ȔGU}\u0000_A+\b-\n[-z\u0012.\u001bS]&\u0011(\u00176\\~\tq\u000eWN>\u0017ij";
      j[75] = "/dUFh':s\u0007\u0017\u0001s!x\u000eEh\u007f\u0018v\u000eUl\u0019{aUYdi'bSU\u0001";
      j[76] = "b6\bx_{&5@r%Ā^n\u0005v\u001f >sD7U";
      j[77] = "I*\\*`vZ3\u001e.YmK3\n7!xK7\n'(\u0011\u0000#V ;+\u00000S4Y H`\u0000.c [e\u0014Lhh\u000b6\u000evh{\u000e\"l";
      j[78] = "\u000e)w >\u0015\u0019-b=W\u000f\u00112|\";=Fr!|jjE\"v,;\u0006\u0018r|(W";
      j[79] = "u\u0017'E\u0010\u0014<\u0007.F/\u0002#\u001b$GB9 ~)CQ\u001f)\u0018\"\t\u0016GNC=\u0006^\u001d>\u001f>\u0000Rx";
      j[80] = "\bfe~X(N2%3XQT3%bC=fde3\u0019j13)`U#Z!5>TQ\bfe~X(N2%3XQ";
      j[81] = "\fTR0\f\bQ\u0004X4`\u0001XDX>\f3\f\u0000\u0002g[d\u0004A\u00025\u0002^\u0004R\u0007!`";
      j[82] = "jF\u0012Au2#\u001b\u001b\u001d\u001b'u\u00034Og2y\u000f*Zr#{\u007fH\u001f \"}\u0015\u0012\\|7e\u007f";
      j[83] = "Q\u00196`o\rD\u000ed1\u0006MQ\u0006tcA]8_w1wVH\u0003t7{3Q\u00196`o\rD\u000ed1\u0006";
      j[84] = "]Le\u0014\rg]\\\u007f\u000b<:[^z$[&!G>\u0016\u0007iSJyUFVQ\f}U\u0003$\\K>\u0014<&\u001aO>QN+]\f\u007fnLmY\f:\u001cA*\u001aM\u0005\u001e\u0007.\u001a\bw\u0013@m[7uUDm\u001eEx\u0012\u0007,!\n{QM3QVxWAV\u001cI:\u001fY&@J<\u0013<gX\ri\f\u0006gK\b}n^<GR;\u0001[8\u0019\t\u0005";
      j[85] = "w$bUw!>4kVH&++z@)+7M6\u0017\"})$~\u0017t'Lpx\u00169(<,{\u00105M";
      j[86] = "?bC}4\u0001gbTr1;c6FmlWQb\u00022;;x\"Jle\u0003|2J4\u000bEw0D|y_6a]\r";
      j[87] = "JV\u001d9K'\u0012\b[7v(\u001aJ\u0001.\u001a\u001aL\rYxFMFO[%\u0014wF\\^1vp\u0017J\u0011t\u001c(I\f\u001fI";
      j[88] = "V*O[>0[4\u0013\u001aQ\u000ep\u001fcm\r\u00029?TJ!$B2J\u0016`";
      j[89] = "\u0017\u0007y\b5z\u0016B{Q5\u0019d=|\u0003 pBQ!S*t.\u0004\u007fS-fM\u0005:Qtf.";
      j[90] = "cc\u0002\u0014\u007f77r\u0018SE!hx\u0007\u00049Occ\u0002\u0014\u007f77r\u0018SEv0r[\r<sub\u0012\u001cE#nb\u001bW=w\u007fx\\m";
      j[91] = "\u001c%>\fT\nX&v\u0006.Ϣ us\u0007_\n^ (\u000fD";
      j[92] = "*p?1\u0001]w 55mT~`5?\u0001f*$mgQ1*p?1\u0001]w 55m";
      j[93] = "$Ml0dr`N$:\u001eÙ\u0018Mt&b+t\u0004d/a";
      j[94] = "XLDavu\u000bO\u000fqJyX\u000b0m6wI\u0016\u0010pJ-\\\u0013\u00014&dL\u001a\u0002\u000b";
      j[95] = "u,7\n\u0001-c(9\tmwbl)\u0000\u0001E5.s_Q\u0012ul2\f\\+`()\bm";
      j[96] = ".!U~M\u007fj\"\u001dt7ǭ\u0012!MhK&~h]aH";
      j[97] = "pg6\tsL<{w_N[,opb~\u0003+/i\u000b6\u0003}u\f";
      j[98] = "0\u0017T\"-dt\u0014\u001c(Wӆ\f\u0017L4+=`^\\=(";
      j[99] = "0i2\u001f+pm98\u001bGydy8\u0011+K0=`F{\u001c0i2\u001f+pm98\u001bG";
      j[100] = "*u^\u0010.\u0015>!K\u0018\\\u0013!![\t \u00046\u0015W\u000e \b*!Ar;Tw~B\u000f#T!t:\u00106\u000f)pU\u00152QrN";
      j[101] = "?\u000f[KM4{\f\u0013A7Ĺ\u0003\bL\bXn~LREM";
      j[102] = "\u0001_l\rA\u0016MC-[|\u0007Y\\\u0010\u000b\f\u001b0\u001a(Y\r\u0002@F+_\u0001g";
      j[103] = "x?\bT)z1/\u0001W\u0016}';\u0005R\u0016t)0\t\u0016yq-nR(";
      j[104] = "U:vt\u001f\u0005U*lk.XS(iDID)xzdGXE%*nC4\u0014?)\u007fKDH</s.\tW~gk^UTxk\u000e\u001fM\u0013-t4\u001f^\u00169\u0016lDRL\u007fyi@\f\u0017A";
      j[105] = "r\f\"aYar\u001c8~h<t\u001e=@\b9v\u001aBe\u0019;p\u00060\u007fXjiw2 \u0010k1\u0005?gS*\u000e\u0007ycSo|\n> \u0012P~L: W\"s\u000byahmpH3~\u00181sN?\u001bU.1\u0006'k\t-7\nB*\u0011jb\u0015x*\u0002ovw q\u000e50\u0018%uPn\u000e";
      j[106] = ">U).G73Kuo(\u0016\u001ccH1R-!@3<Lq`";
      j[107] = "\u0017-_d'\rS.\u0017n]ӆ+uRjgVKh\u0013+-";
      j[108] = ")b\u001eQ@*maV[:ɟ\u0015#\u0013XQ},6WCUL('PR_<t$V^:";
      j[109] = "~ T}RB:#\u001cw(ԉB\"IeAH.\u007f\u0019oE${wOfDH&'Eb(";
      j[110] = "\u0012T)t\u0018.\u0016\u0003u|E@ӳh).\u0011&\u001b\u0006-yM.F";
      j[111] = "lo&\t\u001e>h}'\bw<x}?\u000f\u001b\u000e%:ePw`yk6\u0004\u001b=)a2h\rekl3W\u001baeo_";
      j[112] = "\u0019\u0015t\u0015 \u0006DE~\u0011L\u000fM\u0005~\u001b =\u0019A&B}j\u0011\u0000$\u0010.P\u0011\u0013!\u0004L[YCr\u001ev[JFf|}\u0013\u001a\u0015|F}\u0000\u001f\u0001\u001eE \u0000I\u0015r\u0018p\nMy";
      j[113] = "(\u0013\u0003lwq:\u0004\rgHs/\r\u001d`\u000fcFSPb1u!V]g6\r(\u0013\u0003lwq:\u0004\rgH";
      j[114] = "\u0001\u0003\u0002\u0003R;\u001bBS\u001a#,\u0012\u000e\t\u001aO\u001eFKQ@#4@\u001e\u0014\u0019D \u0007\u0013W}Sr\u0007IV\u000f^5D\bi";
      j[115] = "o'w1,\u007f+$?;VРSw::'\u007f-\"a2<";
      j[116] = "\n\u001e0\u0002Lt\n\u000e*\u001d}/\u001b\n1\u001e}|O^:\u001d\u0017&\f\u0002/\u0005}'\u001c\u00035F\u0012\"\u0018]nx";
      j[117] = "b\u001d.]\u0005V+\r'^:S5\u0018J\u0011\u0004Pi\u0011#Y\u0004\u00063tw_\u0005K<\u0004+\\\u0003GY";
      j[118] = "Kk>\f})J.<U}J8\u001cN1E\u00011Q;Q>-\r2:\u0014<t\r";
      j[119] = "\u001c(9F\u0016\u0012Jd6II)JxzyFMLigDMlLsoLFS%,;[\u0015\u0011I%{B\u001aS%";
      j[120] = "T]c2\u0011LBYm1}\u0016C\u001d}8\u0011$\u0014_'f@s\u0013\u001f\".\u0018\u0003O\u001c$\"}";
      j[121] = "D1\u0013l\u0017r@#\u0012m~pP#\nj\u0012B\u0007eQ1A\u0015\u00043\u0000d\u0012yYc\n`~(C`\u001bh\u000et@f\u0017\r";
      j[122] = "\u0004\u0001JoB\u0007W\u0002\u0001\u007f~\u000b\u0004F(}\u001e\t\u0013Wsh\u000e\u0006\u0018H\u0018z\u0012X\u0019:I5\u0011\u001d\u0011]L8\u0014\u001ai\u0001\u001aa\u0002[\u0005H\nh\u0001d";
      j[123] = "\u0015o\u000fhNPQlGb4Ѭ)h\u0018+[\nT,\u0006fN";
      j[124] = "%z\u0002\u001dV*bgX\u001a't]r\u0005\u0017^b%&\u0014\r\u0019X1\u007f\u0004\u000e\u001d en\u001eI'";
      j[125] = "))e\u0013\t\u0015:0'\u00170\u000e+03\u000eH\u001b+43\u001eAr>#4\u0005_\t3=hD0C(c9\u0017\nC;f-u_\b0):\u000eR\u0016lhU";
      j[126] = "\u0011\t>\u0002\u0013\u0003U\nv\biɮ-Q3\fSXMLrM\u0019";
      j[127] = "\u0013#Wj0BNs]n\\KG3]d0y\u0013w\u0007=`.\u001b6\u0007o>\u0014\u001b%\u0002{\\";
      j[128] = "z\u001a\u00053\u001ezw\u0004YrqJD)\"C\u001e{t\u0010\u000b8\u0013e(Q";
      j[129] = "\u001d,r\u007f\"\r\u0000m35\u001f\u0002\u0013,P,{\u0010\u0013Pa?~\u001d\u0011+l!\"\\~";
      j[130] = "P>3XP+^2p?O\u007fC8nS}(\u0003e0\u0002*+S2`SFv\u00038d?";
      j[131] = "\u0018^8M&\u0001B\u0007+A\u0018(!\u0000%Uq\rM]u_ua\u001b\t&F`\u0006\u001e\u0004#A\u0018ZH]5\u0000t\u0013XT6?";
      j[132] = "\u0011|\u0007Pf\u0015U\u007fOZ\u001cӨ-{\u0010\u0013sOP?\u000e^f";
      j[133] = ")\u0005#-swtU))\u001f~}\u0015)#sL*Tt|$\u001b-\t54\"quWs:\u001f";
      j[134] = "3.<\u0013\u0013zn~6\u0017\u007f{s??\u001e\u0004\u0016:|<J\u001a\u007fr|j\u0010\u007f+t}'\u001f\u000fww{+z";
      j[135] = ":U \u001b(^:E:\u0004\u0019\u0002 B@\u0003s\t#\u0010/\u0006wWx.";
      j[136] = "V\fR\t\u0012W\nZ\u000eE\u000fm\u0011Z\u000bJ\u001a*\u00013^NM\u0001\r\t^]H\u0015o\nP\nI\bUV\u0006V\u0005\u0015o";
      j[137] = "5/r\u00034bl}\u007f\u0005\n(V~a\u000es>.*p\u00144\u0004:s`\u00170|nbzP\n";
      j[138] = "\u007f:\u0018\\]n.6\u0002@gk-,,H\u0003y-PB\u001f\r4%9\n\u001f[n@";
      j[139] = "2\bW\u001bB\u0006(I\u0006\u00023\u0011!\u0005\\\u0002_#uA\r[3\u0004w\u0001\u0007ZA\t0BFeCO4B\u0003\u0017N\bw\u0003<\u0015\b\fwFN\u0018OO6yB\u0014X\n=\u000bXU\t\u0013L";
      j[140] = "i\bh\u0005g\u0004 \u0018a\u0006X\u00133\u0013ayi\u0011h\rnCi\u0002m\u0019\f";
      j[141] = "\u0010+3FF-T({L<β,-\"HLvFu|\u000eBK\u001dixX^q\u001dz}L<";
      j[142] = "<+\b<seh![,\fwc\"\u0001)[ <\u007fZEuw{.\f\"qez/";
      j[143] = "\f<\u0007\u0015pfE,\u000e\u0016OkK8\u0019\u00003mMUR\u0011ua\n$\u001e\r477";
      j[144] = "N2k$\u0006OHv7);@W5d&@-\u001evgr^DVv1(;\u0010Pw|'KLSqpB";
      j[145] = "\u007f?\u0004z5\u007fr!X;ZKJ\b(LZkj$\u0015e!ftxT";
      j[146] = "S\u001a\u0004uF\u0018\u001aG\r)(\rL_=\u007fN\u000eLY\nh(\u001eZC\u001d#\u0019\u001eJY\u0002\u0012";
      j[147] = "2BeVP{vA-\\*ʢ\u000eEr\u0015E!s\u0001lXP";
      j[148] = "7\u0012\u00191Z's\u0011Q; ȧ\u000bBT:Q'u\u0017\u000f2J";
      j[149] = "ON\u007fxv\u001a\u000bM7r\fϨs\u001e2s}\u001a\rKi{f";
      j[150] = "J\ndG}gN\u001ad\u001f\u0013:Y\u000ftA\u007f\b\u000fK,\u001a#_\rK(Zo&K\u001fh\u0017o_DHl\u001d,-I\u000f/\\\u0013/\u000f\u000b/\u0019a\"HHn&cdLH+Tn#\u000f\t\u0014Xj/U\u001d,\\z/\rs";
      j[151] = "\u0013]}j\u00014\u0001Jsa>&\u0019@ww`!\u0019Zs\u000b\u0004x\u0012^fl\u0001u\u0017Y\u001e";
      j[152] = "xP9ef\f \u000e?,t2.\u0007;\u000fpH \f(T`S!\u0013},4B;TG";
      j[153] = "V\u001c|ARl\u0012\u001f4K(ӿj\u001cdWT5\u0006Ut^W";
      j[154] = "x\u0002Fud)~F\u001axY\u0001_$|T\u001cKx\u0002Fud)~F\u001ax";
      j[155] = "G\u0005\u0010_J\u000bY\f\u0019\u0003{\u0011H\u0007\bX\u0001\u0006c\u0019\u0013\u007f\u0006\u000fA~E\u0007\u0011[@\u0017\r\u0007G\u0001%NKSK\u000eL\u0006K\u0005\u0011k";
      j[156] = "A?M`\u000fU\u0005<\u0005juŰ}=Px\u001c_\u0011`\u0000r\u00183@z\u0003c\u0010C\u001cy\u0005ou";
      j[157] = "\u000e{<^\n+S+6Zf\"Zk6P\n\u0010\u000e/l\t^G\u0006nl[\u0004}\u0006}iOf";
      j[158] = "YxB7Qx\u001d{\n=+ιe\u007fUtD\"\u0018;K9Q";
      j[159] = "v=O\u00191x\"7\u001c\tNj)4F\f\u0019=wc\u001e`!br>XY/n1";
      j[160] = "o;|\u0018korz=RVta;^C-nf&dC*~\f#~\u00120ou cNg\u000fo;|\u0018korz=RV";
      j[161] = "\rQh7\u0000n\u001aU}*i|\u0006Kj6\u0012\u0011O\bib\fx\u0007\b?8i,\u0001\tr7\u0019p\u0002\u000f~R";
      j[162] = "Q5)T\u001eQ\u00026bD\"]QrU_Dc<?i\u0004NP\u0006?z\u0001Z2";
      j[163] = "L<\u0012et\u000f\b?Zo\u000eȉpd\u001fk4T\u0010y^*~";
      j[164] = "o51,_\u001ax1$16\u0000p.:.Z2 nev6\\',k#\b\u0004y*\"16";
      j[165] = "Z\u001aL%\u0015B\u001e\u0019\u0004/oӺfBA+U\u0019\u0006_\u0000j\u001f";
      j[166] = "Z<\u001c\rkcW\"@L\u0004Ix\u00029:[\u0018Z<\u001c\rkcW\"@L";
      j[167] = "X'[XkE\\p\u0007P6+ƣ\u001b\u001fG>K[r\u0004[)Aa";
      j[168] = "xCv.gm8\u0006+1m\u0003/\u001ew(zTxG'p.\u0003;\u0003a'':.Gz#";
      j[169] = "\u001c&\u001aTQ\u001f\u0003rD\u0015=z6\n9gg \u001c&\u001aTQ\u001f\u0003rD\u0015";
      j[170] = ",{J\u0015Uo(kJM;2?~Z\u0013W\u0000c3\u0003tE.\"cTLA>\";:\nB'3l\u0002\u000eR'k\u0002";
      j[171] = " p\u0014nQ>ds\\d+ŭ\u001c YeZ>bu\u0002mA";
      j[172] = "U\f4>/\u000eX\u0012h\u007f@\u001aW\n\u000f\u0001\nu\u000b\u000fo\"\"O\u000b\u001cj6@";
      j[173] = "\u001ab\u000e-[0\t;\u001av$Վqo\u0002&];\t;\u0013<\u001a\u0001";
      j[174] = "}\u0000^<d\u001f9\u0003\u00166\u001eƸAP\u00137o\u001f?\u0005H?t";
      j[175] = "\u000erv+Yb\u0000~5LF6\u001dt+ tf^/}L\u001ae\u001dtr#D4\u001aj!L\u0019k\u000em4+\u001cf\u000bjL";
      j[176] = "v?}x\u0016e6z g\u001c\u000b!b|~\u000b\\~2!%gq3xz+^dwc~";
      j[177] = "&\u0004*x+mb\u0007brQӒ\u001a\u00067`8gv[gj<\u000b'Ad{4{{BbwQ";
      j[178] = "q!\u000f\u0000\u0018dq1\u0015\u001f).`&+\u001bO8R;\u0003\u0006IU7j\u0000\u0003Q22g\u0005\u0004)7g<\nDF2cbQz";
      j[179] = "5AXp'`9\u0012E{\u001781\"\u0019mz$%^Mg)4";
      j[180] = "M\u00194>MkDY-1\u000f\u0007\u0015_\u0002z\u0014j\u0012HLl\u0014g\r\u001e48\u0005}J$q~Jv\u0011T-}Lzt";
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
               var12 = D(830287081082171L, 0L);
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
               var23 = D(830287081082171L, 0L);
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
               var23 = D(830287081082171L, 0L);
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
         if (var8 != 'g' && var8 != 164 && var8 != 206 && var8 != 181) {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 249) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'v') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'g') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 164) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 206) {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_25BD62" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
