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
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_304;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.events.game.C_3EE415;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class Module_646CB5 extends ToggleableModule {
   private final BooleanSetting ѹ;
   private final BooleanSetting š;
   private final BooleanSetting ı;
   public static final List<class_304> Ȕ;
   private final BooleanSetting ο;
   private final BooleanSetting ј;
   private final BooleanSetting Ď;
   private final Timer ʦ;
   private final BooleanSetting Ā;
   private final BooleanSetting Ë;
   private final NumberSetting<Float> ђ;
   private final Timer Ϋ;
   private static final Timer դ;
   private final NumberSetting<Float> Ѡ;
   private final BooleanSetting Μ;
   private static final long a = C_D10D50.a(-5636401637270293217L, -4933030108306758443L, MethodHandles.lookup().lookupClass()).a(150530519415827L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map i;
   private static final Object[] j = new Object[115];
   private static final String[] k = new String[115];

   @Override
   public String getMetadata() {
      long var1 = a ^ 28099581454454L;
      String var10000 = e<"ï">(c<"d">(24214, 6317132370842463871L ^ var1), 2340537915782895027L, var1);
      int var10003 = 3 & 5;
      Object[] var10001 = new Object[3 & 5];
      int var3 = 1;
      var3 = 3 ^ 3;
      boolean var10005 = true;
      var10001[var3] = e<"ï">(e<"ê">(e<"Û">(this, 2334772618860250351L, var1), 2341280208638412384L, var1), 2338322964081629065L, var1);
      return e<"ï">(var10000, var10001, 2340132168224347897L, var1);
   }

   @Subscribe
   private void Р(C_3EE415 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_646CB5.a J
      // 003: ldc2_w 140184604681119
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -6082464452341190664
      // 00b: lload 2
      // 00c: invokedynamic ï (JJ)I bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: istore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 1
      // 018: ldc2_w -6084245854826753884
      // 01b: lload 2
      // 01c: invokedynamic Û (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 021: ldc2_w -6086029821970580904
      // 024: lload 2
      // 025: invokedynamic ê (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02a: checkcast java/lang/Boolean
      // 02d: ldc2_w -6085261345567243484
      // 030: lload 2
      // 031: invokedynamic ê (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 036: iload 4
      // 038: ifeq 06a
      // 03b: ifeq 0b3
      // 03e: goto 04b
      // 041: ldc2_w -6083675073550200009
      // 044: lload 2
      // 045: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: athrow
      // 04b: ldc2_w -6084826576578438795
      // 04e: lload 2
      // 04f: invokedynamic ö (JJ)Lorg/rusherhack/client/impl/Module_E42AA4; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 054: ldc2_w -6081038778322293889
      // 057: lload 2
      // 058: invokedynamic ê (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d: goto 06a
      // 060: ldc2_w -6083675073550200009
      // 063: lload 2
      // 064: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 069: athrow
      // 06a: iload 4
      // 06c: ifeq 0dc
      // 06f: ifeq 0b4
      // 072: goto 07f
      // 075: ldc2_w -6083675073550200009
      // 078: lload 2
      // 079: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07e: athrow
      // 07f: ldc2_w -6084826576578438795
      // 082: lload 2
      // 083: invokedynamic ö (JJ)Lorg/rusherhack/client/impl/Module_E42AA4; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 088: ldc2_w -6084580177109471103
      // 08b: lload 2
      // 08c: invokedynamic ê (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 091: iload 4
      // 093: ifeq 0dc
      // 096: goto 0a3
      // 099: ldc2_w -6083675073550200009
      // 09c: lload 2
      // 09d: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2: athrow
      // 0a3: ifne 0b4
      // 0a6: goto 0b3
      // 0a9: ldc2_w -6083675073550200009
      // 0ac: lload 2
      // 0ad: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b2: athrow
      // 0b3: return
      // 0b4: aload 0
      // 0b5: ldc2_w -6082670753224870739
      // 0b8: lload 2
      // 0b9: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_304; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: ldc2_w -6081282963191338348
      // 0c1: lload 2
      // 0c2: invokedynamic ö (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7: ldc2_w -6082044947273663179
      // 0ca: lload 2
      // 0cb: invokedynamic Û (Ljava/lang/Object;JJ)Lnet/minecraft/class_315; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d0: ldc2_w -6082189731167793702
      // 0d3: lload 2
      // 0d4: invokedynamic Û (Ljava/lang/Object;JJ)Lnet/minecraft/class_304; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 0dc: iload 4
      // 0de: ifeq 27a
      // 0e1: ifne 263
      // 0e4: goto 0f1
      // 0e7: ldc2_w -6083675073550200009
      // 0ea: lload 2
      // 0eb: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f0: athrow
      // 0f1: aload 0
      // 0f2: ldc2_w -6082670753224870739
      // 0f5: lload 2
      // 0f6: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_304; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb: ldc2_w -6081282963191338348
      // 0fe: lload 2
      // 0ff: invokedynamic ö (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: ldc2_w -6082044947273663179
      // 107: lload 2
      // 108: invokedynamic Û (Ljava/lang/Object;JJ)Lnet/minecraft/class_315; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10d: ldc2_w -6082385752229617635
      // 110: lload 2
      // 111: invokedynamic Û (Ljava/lang/Object;JJ)Lnet/minecraft/class_304; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 116: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 119: iload 4
      // 11b: ifeq 27a
      // 11e: goto 12b
      // 121: ldc2_w -6083675073550200009
      // 124: lload 2
      // 125: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12a: athrow
      // 12b: ifne 263
      // 12e: goto 13b
      // 131: ldc2_w -6083675073550200009
      // 134: lload 2
      // 135: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13a: athrow
      // 13b: aload 0
      // 13c: ldc2_w -6082670753224870739
      // 13f: lload 2
      // 140: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_304; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 145: ldc2_w -6081282963191338348
      // 148: lload 2
      // 149: invokedynamic ö (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14e: ldc2_w -6082044947273663179
      // 151: lload 2
      // 152: invokedynamic Û (Ljava/lang/Object;JJ)Lnet/minecraft/class_315; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 157: ldc2_w -6082404603870993918
      // 15a: lload 2
      // 15b: invokedynamic Û (Ljava/lang/Object;JJ)Lnet/minecraft/class_304; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 160: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 163: iload 4
      // 165: ifeq 27a
      // 168: goto 175
      // 16b: ldc2_w -6083675073550200009
      // 16e: lload 2
      // 16f: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 174: athrow
      // 175: ifne 263
      // 178: goto 185
      // 17b: ldc2_w -6083675073550200009
      // 17e: lload 2
      // 17f: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 184: athrow
      // 185: aload 0
      // 186: ldc2_w -6082670753224870739
      // 189: lload 2
      // 18a: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_304; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18f: ldc2_w -6081282963191338348
      // 192: lload 2
      // 193: invokedynamic ö (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 198: ldc2_w -6082044947273663179
      // 19b: lload 2
      // 19c: invokedynamic Û (Ljava/lang/Object;JJ)Lnet/minecraft/class_315; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a1: ldc2_w -6083230407495739763
      // 1a4: lload 2
      // 1a5: invokedynamic Û (Ljava/lang/Object;JJ)Lnet/minecraft/class_304; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1aa: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 1ad: iload 4
      // 1af: ifeq 27a
      // 1b2: goto 1bf
      // 1b5: ldc2_w -6083675073550200009
      // 1b8: lload 2
      // 1b9: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1be: athrow
      // 1bf: ifne 263
      // 1c2: goto 1cf
      // 1c5: ldc2_w -6083675073550200009
      // 1c8: lload 2
      // 1c9: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ce: athrow
      // 1cf: aload 0
      // 1d0: ldc2_w -6082670753224870739
      // 1d3: lload 2
      // 1d4: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_304; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d9: ldc2_w -6081282963191338348
      // 1dc: lload 2
      // 1dd: invokedynamic ö (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e2: ldc2_w -6082044947273663179
      // 1e5: lload 2
      // 1e6: invokedynamic Û (Ljava/lang/Object;JJ)Lnet/minecraft/class_315; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1eb: ldc2_w -6084433440099152674
      // 1ee: lload 2
      // 1ef: invokedynamic Û (Ljava/lang/Object;JJ)Lnet/minecraft/class_304; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f4: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 1f7: iload 4
      // 1f9: ifeq 27a
      // 1fc: goto 209
      // 1ff: ldc2_w -6083675073550200009
      // 202: lload 2
      // 203: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 208: athrow
      // 209: ifne 263
      // 20c: goto 219
      // 20f: ldc2_w -6083675073550200009
      // 212: lload 2
      // 213: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 218: athrow
      // 219: aload 0
      // 21a: ldc2_w -6082670753224870739
      // 21d: lload 2
      // 21e: invokedynamic ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_304; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 223: ldc2_w -6081282963191338348
      // 226: lload 2
      // 227: invokedynamic ö (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22c: ldc2_w -6082044947273663179
      // 22f: lload 2
      // 230: invokedynamic Û (Ljava/lang/Object;JJ)Lnet/minecraft/class_315; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 235: ldc2_w -6081064320903055673
      // 238: lload 2
      // 239: invokedynamic Û (Ljava/lang/Object;JJ)Lnet/minecraft/class_304; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23e: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 241: iload 4
      // 243: ifeq 27a
      // 246: goto 253
      // 249: ldc2_w -6083675073550200009
      // 24c: lload 2
      // 24d: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 252: athrow
      // 253: ifeq 2b0
      // 256: goto 263
      // 259: ldc2_w -6083675073550200009
      // 25c: lload 2
      // 25d: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 262: athrow
      // 263: aload 0
      // 264: ldc2_w -6083917997472825342
      // 267: lload 2
      // 268: invokedynamic ê (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26d: goto 27a
      // 270: ldc2_w -6083675073550200009
      // 273: lload 2
      // 274: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 279: athrow
      // 27a: ifeq 2b0
      // 27d: aload 1
      // 27e: dup
      // 27f: ldc2_w -6081165349356589446
      // 282: lload 2
      // 283: invokedynamic Û (Ljava/lang/Object;JJ)Lorg/rusherhack/core/utils/Timer; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 288: ldc2_w -6082159321948162186
      // 28b: lload 2
      // 28c: invokedynamic ê (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 291: ldc2_w -6084466851872780538
      // 294: lload 2
      // 295: invokedynamic Û (Ljava/lang/Object;JJ)Lorg/rusherhack/core/utils/Timer; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29a: ldc2_w -6082159321948162186
      // 29d: lload 2
      // 29e: invokedynamic ê (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a3: goto 2b0
      // 2a6: ldc2_w -6083675073550200009
      // 2a9: lload 2
      // 2aa: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2af: athrow
      // 2b0: return
   }

   private List<Enum_2D1035> Ֆ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_646CB5.a J
      // 003: ldc2_w 118772266556158
      // 006: lxor
      // 007: lstore 1
      // 008: aload 0
      // 009: astore 4
      // 00b: ldc2_w -3245997693495469216
      // 00e: lload 1
      // 00f: invokedynamic ï (JJ)I bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 014: new java/util/ArrayList
      // 017: dup
      // 018: invokespecial java/util/ArrayList.<init> ()V
      // 01b: astore 0
      // 01c: istore 3
      // 01d: aload 4
      // 01f: ldc2_w -3248038327003316484
      // 022: lload 1
      // 023: invokedynamic Û (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 028: ldc2_w -3248494572248825031
      // 02b: lload 1
      // 02c: invokedynamic ê (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 031: checkcast java/lang/Boolean
      // 034: ldc2_w -3247697354561815995
      // 037: lload 1
      // 038: invokedynamic ê (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03d: iload 3
      // 03e: ifne 092
      // 041: ifeq 072
      // 044: goto 051
      // 047: ldc2_w -3246142354067477930
      // 04a: lload 1
      // 04b: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 050: athrow
      // 051: aload 0
      // 052: ldc2_w -3244792146713219551
      // 055: lload 1
      // 056: invokedynamic ö (JJ)Lorg/rusherhack/client/impl/Enum_2D1035; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05b: ldc2_w -3244706176674722834
      // 05e: lload 1
      // 05f: invokedynamic ê (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 064: pop
      // 065: goto 072
      // 068: ldc2_w -3246142354067477930
      // 06b: lload 1
      // 06c: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071: athrow
      // 072: aload 4
      // 074: ldc2_w -3245878006827721327
      // 077: lload 1
      // 078: invokedynamic Û (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d: ldc2_w -3248494572248825031
      // 080: lload 1
      // 081: invokedynamic ê (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 086: checkcast java/lang/Boolean
      // 089: ldc2_w -3247697354561815995
      // 08c: lload 1
      // 08d: invokedynamic ê (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 092: iload 3
      // 093: ifne 0e7
      // 096: ifeq 0c7
      // 099: goto 0a6
      // 09c: ldc2_w -3246142354067477930
      // 09f: lload 1
      // 0a0: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: athrow
      // 0a6: aload 0
      // 0a7: ldc2_w -3245924305531760727
      // 0aa: lload 1
      // 0ab: invokedynamic ö (JJ)Lorg/rusherhack/client/impl/Enum_2D1035; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: ldc2_w -3244706176674722834
      // 0b3: lload 1
      // 0b4: invokedynamic ê (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: pop
      // 0ba: goto 0c7
      // 0bd: ldc2_w -3246142354067477930
      // 0c0: lload 1
      // 0c1: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6: athrow
      // 0c7: aload 4
      // 0c9: ldc2_w -3246745495259517433
      // 0cc: lload 1
      // 0cd: invokedynamic Û (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2: ldc2_w -3248494572248825031
      // 0d5: lload 1
      // 0d6: invokedynamic ê (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db: checkcast java/lang/Boolean
      // 0de: ldc2_w -3247697354561815995
      // 0e1: lload 1
      // 0e2: invokedynamic ê (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: iload 3
      // 0e8: ifne 13c
      // 0eb: ifeq 11c
      // 0ee: goto 0fb
      // 0f1: ldc2_w -3246142354067477930
      // 0f4: lload 1
      // 0f5: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: athrow
      // 0fb: aload 0
      // 0fc: ldc2_w -3247203978655319382
      // 0ff: lload 1
      // 100: invokedynamic ö (JJ)Lorg/rusherhack/client/impl/Enum_2D1035; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: ldc2_w -3244706176674722834
      // 108: lload 1
      // 109: invokedynamic ê (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: pop
      // 10f: goto 11c
      // 112: ldc2_w -3246142354067477930
      // 115: lload 1
      // 116: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b: athrow
      // 11c: aload 4
      // 11e: ldc2_w -3246387128787572416
      // 121: lload 1
      // 122: invokedynamic Û (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 127: ldc2_w -3248494572248825031
      // 12a: lload 1
      // 12b: invokedynamic ê (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 130: checkcast java/lang/Boolean
      // 133: ldc2_w -3247697354561815995
      // 136: lload 1
      // 137: invokedynamic ê (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13c: iload 3
      // 13d: ifne 191
      // 140: ifeq 171
      // 143: goto 150
      // 146: ldc2_w -3246142354067477930
      // 149: lload 1
      // 14a: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14f: athrow
      // 150: aload 0
      // 151: ldc2_w -3248246677919939546
      // 154: lload 1
      // 155: invokedynamic ö (JJ)Lorg/rusherhack/client/impl/Enum_2D1035; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15a: ldc2_w -3244706176674722834
      // 15d: lload 1
      // 15e: invokedynamic ê (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 163: pop
      // 164: goto 171
      // 167: ldc2_w -3246142354067477930
      // 16a: lload 1
      // 16b: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 170: athrow
      // 171: aload 4
      // 173: ldc2_w -3244239500564863035
      // 176: lload 1
      // 177: invokedynamic Û (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17c: ldc2_w -3248494572248825031
      // 17f: lload 1
      // 180: invokedynamic ê (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 185: checkcast java/lang/Boolean
      // 188: ldc2_w -3247697354561815995
      // 18b: lload 1
      // 18c: invokedynamic ê (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 191: iload 3
      // 192: ifne 1e6
      // 195: ifeq 1c6
      // 198: goto 1a5
      // 19b: ldc2_w -3246142354067477930
      // 19e: lload 1
      // 19f: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a4: athrow
      // 1a5: aload 0
      // 1a6: ldc2_w -3246855391550422986
      // 1a9: lload 1
      // 1aa: invokedynamic ö (JJ)Lorg/rusherhack/client/impl/Enum_2D1035; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1af: ldc2_w -3244706176674722834
      // 1b2: lload 1
      // 1b3: invokedynamic ê (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b8: pop
      // 1b9: goto 1c6
      // 1bc: ldc2_w -3246142354067477930
      // 1bf: lload 1
      // 1c0: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c5: athrow
      // 1c6: aload 4
      // 1c8: ldc2_w -3246255789696344559
      // 1cb: lload 1
      // 1cc: invokedynamic Û (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d1: ldc2_w -3248494572248825031
      // 1d4: lload 1
      // 1d5: invokedynamic ê (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1da: checkcast java/lang/Boolean
      // 1dd: ldc2_w -3247697354561815995
      // 1e0: lload 1
      // 1e1: invokedynamic ê (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e6: iload 3
      // 1e7: ifne 224
      // 1ea: ifeq 21b
      // 1ed: goto 1fa
      // 1f0: ldc2_w -3246142354067477930
      // 1f3: lload 1
      // 1f4: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f9: athrow
      // 1fa: aload 0
      // 1fb: ldc2_w -3243495090822409551
      // 1fe: lload 1
      // 1ff: invokedynamic ö (JJ)Lorg/rusherhack/client/impl/Enum_2D1035; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 204: ldc2_w -3244706176674722834
      // 207: lload 1
      // 208: invokedynamic ê (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20d: pop
      // 20e: goto 21b
      // 211: ldc2_w -3246142354067477930
      // 214: lload 1
      // 215: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21a: athrow
      // 21b: ldc2_w -3244407459459664154
      // 21e: lload 1
      // 21f: invokedynamic ö (JJ)Z bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 224: iload 3
      // 225: ifne 265
      // 228: ifeq 29a
      // 22b: goto 238
      // 22e: ldc2_w -3246142354067477930
      // 231: lload 1
      // 232: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 237: athrow
      // 238: aload 4
      // 23a: ldc2_w -3245586372650435131
      // 23d: lload 1
      // 23e: invokedynamic Û (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 243: ldc2_w -3248494572248825031
      // 246: lload 1
      // 247: invokedynamic ê (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24c: checkcast java/lang/Boolean
      // 24f: ldc2_w -3247697354561815995
      // 252: lload 1
      // 253: invokedynamic ê (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 258: goto 265
      // 25b: ldc2_w -3246142354067477930
      // 25e: lload 1
      // 25f: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 264: athrow
      // 265: iload 3
      // 266: ifne 299
      // 269: ifeq 29a
      // 26c: goto 279
      // 26f: ldc2_w -3246142354067477930
      // 272: lload 1
      // 273: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 278: athrow
      // 279: aload 0
      // 27a: ldc2_w -3244691040732415265
      // 27d: lload 1
      // 27e: invokedynamic ö (JJ)Lorg/rusherhack/client/impl/Enum_2D1035; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 283: ldc2_w -3244706176674722834
      // 286: lload 1
      // 287: invokedynamic ê (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28c: goto 299
      // 28f: ldc2_w -3246142354067477930
      // 292: lload 1
      // 293: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 298: athrow
      // 299: pop
      // 29a: aload 0
      // 29b: areturn
   }

   static {
      long var20 = a ^ 105511017853879L;
      b();
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var20 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)((int)(var20 << var12 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[14];
      int var16 = 0;
      String var15 = "\u001c\u0082q\u001c\u0012\u0085(\frCþ=°»F\u0085O!eK6k\u0014\u00ad%ìÉÿX5\u0007\u009d\u0010\u008a\u0092\u001az3µ8æ\u00ad\n\u0084\u001a\u0015¨w\n\u0018\u0000lªn\u0095aG\u0099\u009b@ol|£ÿ\nÉ]\u0011ÏÀ>f±0£Vó\u0095\u001fþé\u0015º\u001fÿ\u009d@©\rÃt=·ÎÂÐ«L\u0094\u001e¯¾\u009c\nSYÞ«;\u009fbÏÚ\u0098\u0081>hd,³õ=\u0010©³¢J(\u0089%ËL´åÊc\u0005å|\u0010{Ê\u0000\u001aSb:8\u00ad\u0090Á,/ÔHÖ \u009e\u00ad\u0087\u008dS*ê\u008f¹\u0000/\u0016p\u0019³©\u0080x\u008fWôBT¯\u0093ö]WÓßð¥\u00106\rëÑ\u009cë¬äz\u0018ú¯Bc\u0089a\u0010z#¿ª\u0082\u009b\u0005\u0013Â\u0019\u0096Ð\u0085¼\u00adÇ\u0010ªi[\u007f0sn'øj^â´]\u001f\u00ad\u0010ü\u0094\n\u0080X0\u008e\u008aaÄb\u009e¢9Æ0\u0010\u0015ÎMæ\u001a\u0001W`¦û\u0015ÌØ\u001aP\u001d";
      int var17 = "\u001c\u0082q\u001c\u0012\u0085(\frCþ=°»F\u0085O!eK6k\u0014\u00ad%ìÉÿX5\u0007\u009d\u0010\u008a\u0092\u001az3µ8æ\u00ad\n\u0084\u001a\u0015¨w\n\u0018\u0000lªn\u0095aG\u0099\u009b@ol|£ÿ\nÉ]\u0011ÏÀ>f±0£Vó\u0095\u001fþé\u0015º\u001fÿ\u009d@©\rÃt=·ÎÂÐ«L\u0094\u001e¯¾\u009c\nSYÞ«;\u009fbÏÚ\u0098\u0081>hd,³õ=\u0010©³¢J(\u0089%ËL´åÊc\u0005å|\u0010{Ê\u0000\u001aSb:8\u00ad\u0090Á,/ÔHÖ \u009e\u00ad\u0087\u008dS*ê\u008f¹\u0000/\u0016p\u0019³©\u0080x\u008fWôBT¯\u0093ö]WÓßð¥\u00106\rëÑ\u009cë¬äz\u0018ú¯Bc\u0089a\u0010z#¿ª\u0082\u009b\u0005\u0013Â\u0019\u0096Ð\u0085¼\u00adÇ\u0010ªi[\u007f0sn'øj^â´]\u001f\u00ad\u0010ü\u0094\n\u0080X0\u008e\u008aaÄb\u009e¢9Æ0\u0010\u0015ÎMæ\u001a\u0001W`¦û\u0015ÌØ\u001aP\u001d"
         .length();
      char var14 = ' ';
      int var24 = -1;

      label54:
      while (true) {
         String var25 = var15.substring(++var24, var24 + var14);
         int var10001 = -1;

         while (true) {
            byte[] var19 = var11.doFinal(var25.getBytes("ISO-8859-1"));
            String var37 = a(var19).intern();
            switch (var10001) {
               case 0:
                  var18[var16++] = var37;
                  if ((var24 += var14) >= var17) {
                     b = var18;
                     c = new String[14];
                     i = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var20 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var20 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[4];
                     int var3 = 0;
                     String var4 = "|æÔçÆÜå\u009dÙ&Y\u008dø\u001ed\u0005";
                     int var5 = "|æÔçÆÜå\u009dÙ&Y\u008dø\u001ed\u0005".length();
                     byte var2 = 0;

                     label36:
                     while (true) {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        long[] var28 = var6;
                        var10001 = var3++;
                        long var41 = ((long)var7[0] & 255L) << 56
                           | ((long)var7[1] & 255L) << 48
                           | ((long)var7[2] & 255L) << 40
                           | ((long)var7[3] & 255L) << 32
                           | ((long)var7[4] & 255L) << 24
                           | ((long)var7[5] & 255L) << 16
                           | ((long)var7[6] & 255L) << 8
                           | (long)var7[7] & 255L;
                        byte var47 = -1;

                        while (true) {
                           long var8 = var41;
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
                           long var49 = ((long)var10[0] & 255L) << 56
                              | ((long)var10[1] & 255L) << 48
                              | ((long)var10[2] & 255L) << 40
                              | ((long)var10[3] & 255L) << 32
                              | ((long)var10[4] & 255L) << 24
                              | ((long)var10[5] & 255L) << 16
                              | ((long)var10[6] & 255L) << 8
                              | (long)var10[7] & 255L;
                           switch (var47) {
                              case 0:
                                 var28[var10001] = var49;
                                 if (var2 >= var5) {
                                    f = var6;
                                    g = new Integer[4];
                                    դ = new Timer();
                                    boolean var43 = true;
                                    class_304[] var29 = new class_304[4];
                                    boolean var44 = true;
                                    int var45 = 2 & 5;
                                    boolean var50 = true;
                                    var29[var45] = e<"Û">(e<"Û">(e<"ö">(4301731302680689340L, var20), 4300969329302088989L, var20), 4305327046593781234L, var20);
                                    int var51 = 2 ^ 3;
                                    var29[2 ^ 3] = e<"Û">(e<"Û">(e<"ö">(4301731302680689340L, var20), 4300969329302088989L, var20), 4305202560292712501L, var20);
                                    boolean var52 = true;
                                    var29[2] = e<"Û">(e<"Û">(e<"ö">(4301731302680689340L, var20), 4300969329302088989L, var20), 4305113264649155114L, var20);
                                    boolean var53 = true;
                                    var29[3] = e<"Û">(e<"Û">(e<"ö">(4301731302680689340L, var20), 4300969329302088989L, var20), 4304357837417547429L, var20);
                                    Ȕ = e<"ï">(var29, 4303475985615869019L, var20);
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var49;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "üa~\u0001HlæâW¬\u0087Â8§\rk";
                                 var5 = "üa~\u0001HlæâW¬\u0087Â8§\rk".length();
                                 var2 = 0;
                           }

                           byte var35 = var2;
                           var2 += 8;
                           var7 = var4.substring(var35, var2).getBytes("ISO-8859-1");
                           var28 = var6;
                           var10001 = var3++;
                           var41 = ((long)var7[0] & 255L) << 56
                              | ((long)var7[1] & 255L) << 48
                              | ((long)var7[2] & 255L) << 40
                              | ((long)var7[3] & 255L) << 32
                              | ((long)var7[4] & 255L) << 24
                              | ((long)var7[5] & 255L) << 16
                              | ((long)var7[6] & 255L) << 8
                              | (long)var7[7] & 255L;
                           var47 = 0;
                        }
                     }
                  }

                  var14 = var15.charAt(var24);
                  break;
               default:
                  var18[var16++] = var37;
                  if ((var24 += var14) < var17) {
                     var14 = var15.charAt(var24);
                     continue label54;
                  }

                  var15 = "Ê\u0019\u00049ãû(ýN7þ¹ÛâþH\u0010ø\u001f'dÎ#>çähO£½ï±ô";
                  var17 = "Ê\u0019\u00049ãû(ýN7þ¹ÛâþH\u0010ø\u001f'dÎ#>çähO£½ï±ô".length();
                  var14 = 16;
                  var24 = -1;
            }

            var25 = var15.substring(++var24, var24 + var14);
            var10001 = 0;
         }
      }
   }

   @Override
   public void onDisable() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_646CB5.a J
      // 03: ldc2_w 68386152828484
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -4160236794960518564
      // 0b: lload 1
      // 0c: invokedynamic ö (JJ)Z bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: ifeq 4c
      // 14: ldc2_w -4160850996579268785
      // 17: lload 1
      // 18: invokedynamic ö (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d: ldc2_w -4154733508039966254
      // 20: lload 1
      // 21: invokedynamic Û (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26: ifnull 4c
      // 29: goto 36
      // 2c: ldc2_w -4158739394558411028
      // 2f: lload 1
      // 30: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: athrow
      // 36: ldc2_w -4160822545139455454
      // 39: lload 1
      // 3a: invokedynamic ï (JJ)V bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f: goto 4c
      // 42: ldc2_w -4158739394558411028
      // 45: lload 1
      // 46: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: athrow
      // 4c: return
   }

   @Override
   public void onEnable() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_646CB5.a J
      // 03: ldc2_w 19372894309221
      // 06: lxor
      // 07: lstore 1
      // 08: aload 0
      // 09: ldc2_w -4362352776134481924
      // 0c: lload 1
      // 0d: invokedynamic Û (Ljava/lang/Object;JJ)Lorg/rusherhack/core/utils/Timer; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12: ldc2_w -4364627183271305332
      // 15: lload 1
      // 16: invokedynamic ê (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: ldc2_w -4366519044398453425
      // 1e: lload 1
      // 1f: invokedynamic ö (JJ)Lorg/rusherhack/core/utils/Timer; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: ldc2_w -4364627183271305332
      // 27: lload 1
      // 28: invokedynamic ê (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d: ldc2_w -4367663698895083651
      // 30: lload 1
      // 31: invokedynamic ö (JJ)Z bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36: ifeq 71
      // 39: ldc2_w -4368316005798968722
      // 3c: lload 1
      // 3d: invokedynamic ö (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42: ldc2_w -4362224079160310541
      // 45: lload 1
      // 46: invokedynamic Û (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: ifnull 71
      // 4e: goto 5b
      // 51: ldc2_w -4366205612010292275
      // 54: lload 1
      // 55: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: athrow
      // 5b: ldc2_w -4365488972158270756
      // 5e: lload 1
      // 5f: invokedynamic ï (JJ)V bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: goto 71
      // 67: ldc2_w -4366205612010292275
      // 6a: lload 1
      // 6b: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 70: athrow
      // 71: return
   }

   public Module_646CB5() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_646CB5.a J
      // 003: ldc2_w 29897682983445
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w 1303952068707408779
      // 00b: lload 1
      // 00c: invokedynamic ï (JJ)I bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: aload 0
      // 012: dup
      // 013: dup2
      // 014: dup2
      // 015: dup2
      // 016: dup2
      // 017: dup2
      // 018: dup2
      // 019: sipush 23446
      // 01c: ldc2_w 2498426855285496080
      // 01f: lload 1
      // 020: lxor
      // 021: invokedynamic d (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_646CB5.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 026: invokestatic org/rusherhack/client/impl/C_A4B63F.U (Ljava/lang/String;)Ljava/lang/String;
      // 029: sipush 17604
      // 02c: ldc2_w 8803722159382955593
      // 02f: lload 1
      // 030: lxor
      // 031: invokedynamic d (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_646CB5.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 036: pop
      // 037: ldc_w "Do things to prevent afk kick"
      // 03a: ldc2_w 1297277978529902279
      // 03d: lload 1
      // 03e: invokedynamic ö (JJ)Lorg/rusherhack/client/api/feature/module/ModuleCategory; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 043: invokespecial org/rusherhack/client/api/feature/module/ToggleableModule.<init> (Ljava/lang/String;Ljava/lang/String;Lorg/rusherhack/client/api/feature/module/ModuleCategory;)V
      // 046: new org/rusherhack/core/setting/NumberSetting
      // 049: aload 0
      // 04a: dup_x2
      // 04b: dup
      // 04c: pop2
      // 04d: dup
      // 04e: sipush 8872
      // 051: ldc2_w 7663949126058270767
      // 054: lload 1
      // 055: lxor
      // 056: invokedynamic d (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_646CB5.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05b: ldc2_w 1302594835726466814
      // 05e: lload 1
      // 05f: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 064: ldc_w 20.0
      // 067: ldc2_w 1304959725965255484
      // 06a: lload 1
      // 06b: invokedynamic ï (FJJ)Ljava/lang/Float; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 070: fconst_1
      // 071: ldc2_w 1304959725965255484
      // 074: lload 1
      // 075: invokedynamic ï (FJJ)Ljava/lang/Float; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07a: ldc_w 60.0
      // 07d: ldc2_w 1304959725965255484
      // 080: lload 1
      // 081: invokedynamic ï (FJJ)Ljava/lang/Float; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 086: invokespecial org/rusherhack/core/setting/NumberSetting.<init> (Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;)V
      // 089: putfield org/rusherhack/client/impl/Module_646CB5.Ѡ Lorg/rusherhack/core/setting/NumberSetting;
      // 08c: new org/rusherhack/core/setting/BooleanSetting
      // 08f: aload 0
      // 090: dup
      // 091: pop2
      // 092: dup
      // 093: sipush 31248
      // 096: ldc2_w 628841036802406552
      // 099: lload 1
      // 09a: lxor
      // 09b: invokedynamic d (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_646CB5.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a0: ldc2_w 1303862916214597584
      // 0a3: lload 1
      // 0a4: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a9: bipush 3
      // 0aa: bipush 2
      // 0ab: ishr
      // 0ac: bipush 1
      // 0ad: dup
      // 0ae: pop2
      // 0af: ldc2_w 1298340147742727662
      // 0b2: lload 1
      // 0b3: invokedynamic ï (ZJJ)Ljava/lang/Boolean; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 0bb: putfield org/rusherhack/client/impl/Module_646CB5.Ë Lorg/rusherhack/core/setting/BooleanSetting;
      // 0be: new org/rusherhack/core/setting/BooleanSetting
      // 0c1: aload 0
      // 0c2: dup
      // 0c3: pop2
      // 0c4: dup
      // 0c5: sipush 18440
      // 0c8: ldc2_w 1149773243945945734
      // 0cb: lload 1
      // 0cc: lxor
      // 0cd: invokedynamic d (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_646CB5.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2: ldc2_w 1302594835726466814
      // 0d5: lload 1
      // 0d6: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db: bipush 3
      // 0dc: bipush 4
      // 0dd: iand
      // 0de: bipush 1
      // 0df: dup
      // 0e0: pop2
      // 0e1: ldc2_w 1298340147742727662
      // 0e4: lload 1
      // 0e5: invokedynamic ï (ZJJ)Ljava/lang/Boolean; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 0ed: putfield org/rusherhack/client/impl/Module_646CB5.Ā Lorg/rusherhack/core/setting/BooleanSetting;
      // 0f0: new org/rusherhack/core/setting/NumberSetting
      // 0f3: aload 0
      // 0f4: dup
      // 0f5: pop2
      // 0f6: dup
      // 0f7: sipush 6001
      // 0fa: ldc2_w 3021613454373606910
      // 0fd: lload 1
      // 0fe: lxor
      // 0ff: invokedynamic d (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_646CB5.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: ldc2_w 1303862916214597584
      // 107: lload 1
      // 108: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10d: ldc_w 10.0
      // 110: ldc2_w 1304959725965255484
      // 113: lload 1
      // 114: invokedynamic ï (FJJ)Ljava/lang/Float; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 119: fconst_1
      // 11a: ldc2_w 1304959725965255484
      // 11d: lload 1
      // 11e: invokedynamic ï (FJJ)Ljava/lang/Float; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 123: ldc_w 60.0
      // 126: ldc2_w 1304959725965255484
      // 129: lload 1
      // 12a: invokedynamic ï (FJJ)Ljava/lang/Float; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12f: invokespecial org/rusherhack/core/setting/NumberSetting.<init> (Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;)V
      // 132: putfield org/rusherhack/client/impl/Module_646CB5.ђ Lorg/rusherhack/core/setting/NumberSetting;
      // 135: new org/rusherhack/core/setting/BooleanSetting
      // 138: aload 0
      // 139: dup
      // 13a: pop2
      // 13b: dup
      // 13c: sipush 17240
      // 13f: ldc2_w 9054219415083581916
      // 142: lload 1
      // 143: lxor
      // 144: invokedynamic d (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_646CB5.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 149: ldc2_w 1302594835726466814
      // 14c: lload 1
      // 14d: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 152: bipush 3
      // 153: bipush 4
      // 154: iand
      // 155: bipush 1
      // 156: dup
      // 157: pop2
      // 158: ldc2_w 1298340147742727662
      // 15b: lload 1
      // 15c: invokedynamic ï (ZJJ)Ljava/lang/Boolean; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 161: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 164: putfield org/rusherhack/client/impl/Module_646CB5.ı Lorg/rusherhack/core/setting/BooleanSetting;
      // 167: new org/rusherhack/core/setting/BooleanSetting
      // 16a: aload 0
      // 16b: dup
      // 16c: pop2
      // 16d: dup
      // 16e: sipush 299
      // 171: ldc2_w 6131869985195541410
      // 174: lload 1
      // 175: lxor
      // 176: invokedynamic d (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_646CB5.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17b: ldc2_w 1303862916214597584
      // 17e: lload 1
      // 17f: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 184: bipush 5
      // 185: bipush 2
      // 186: ishr
      // 187: dup
      // 188: dup
      // 189: pop2
      // 18a: ldc2_w 1298340147742727662
      // 18d: lload 1
      // 18e: invokedynamic ï (ZJJ)Ljava/lang/Boolean; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 193: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 196: putfield org/rusherhack/client/impl/Module_646CB5.Μ Lorg/rusherhack/core/setting/BooleanSetting;
      // 199: new org/rusherhack/core/setting/BooleanSetting
      // 19c: aload 0
      // 19d: dup
      // 19e: pop2
      // 19f: dup
      // 1a0: sipush 10388
      // 1a3: ldc2_w 4588111286618647062
      // 1a6: lload 1
      // 1a7: lxor
      // 1a8: invokedynamic d (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_646CB5.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ad: ldc2_w 1302594835726466814
      // 1b0: lload 1
      // 1b1: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b6: bipush 5
      // 1b7: bipush 3
      // 1b8: ishr
      // 1b9: bipush 1
      // 1ba: dup
      // 1bb: pop2
      // 1bc: ldc2_w 1298340147742727662
      // 1bf: lload 1
      // 1c0: invokedynamic ï (ZJJ)Ljava/lang/Boolean; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c5: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 1c8: putfield org/rusherhack/client/impl/Module_646CB5.ο Lorg/rusherhack/core/setting/BooleanSetting;
      // 1cb: new org/rusherhack/core/setting/BooleanSetting
      // 1ce: aload 0
      // 1cf: dup
      // 1d0: pop2
      // 1d1: dup
      // 1d2: sipush 17482
      // 1d5: ldc2_w 1441408549145937609
      // 1d8: lload 1
      // 1d9: lxor
      // 1da: invokedynamic d (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_646CB5.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1df: ldc2_w 1303862916214597584
      // 1e2: lload 1
      // 1e3: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e8: bipush 5
      // 1e9: bipush 3
      // 1ea: ishr
      // 1eb: bipush 1
      // 1ec: dup
      // 1ed: pop2
      // 1ee: ldc2_w 1298340147742727662
      // 1f1: lload 1
      // 1f2: invokedynamic ï (ZJJ)Ljava/lang/Boolean; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f7: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 1fa: putfield org/rusherhack/client/impl/Module_646CB5.š Lorg/rusherhack/core/setting/BooleanSetting;
      // 1fd: new org/rusherhack/core/setting/BooleanSetting
      // 200: aload 0
      // 201: dup
      // 202: pop2
      // 203: dup
      // 204: sipush 3559
      // 207: ldc2_w 3256310139994722156
      // 20a: lload 1
      // 20b: lxor
      // 20c: invokedynamic d (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_646CB5.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 211: ldc2_w 1302594835726466814
      // 214: lload 1
      // 215: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21a: bipush 3
      // 21b: bipush 4
      // 21c: iand
      // 21d: bipush 1
      // 21e: dup
      // 21f: pop2
      // 220: ldc2_w 1298340147742727662
      // 223: lload 1
      // 224: invokedynamic ï (ZJJ)Ljava/lang/Boolean; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 229: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 22c: putfield org/rusherhack/client/impl/Module_646CB5.ѹ Lorg/rusherhack/core/setting/BooleanSetting;
      // 22f: new org/rusherhack/core/setting/BooleanSetting
      // 232: aload 0
      // 233: dup
      // 234: pop2
      // 235: dup
      // 236: sipush 28679
      // 239: ldc2_w 8095653796964610690
      // 23c: lload 1
      // 23d: lxor
      // 23e: invokedynamic d (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_646CB5.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 243: ldc2_w 1303862916214597584
      // 246: lload 1
      // 247: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24c: bipush 5
      // 24d: bipush 3
      // 24e: ishr
      // 24f: bipush 1
      // 250: dup
      // 251: pop2
      // 252: ldc2_w 1298340147742727662
      // 255: lload 1
      // 256: invokedynamic ï (ZJJ)Ljava/lang/Boolean; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25b: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 25e: putfield org/rusherhack/client/impl/Module_646CB5.Ď Lorg/rusherhack/core/setting/BooleanSetting;
      // 261: new org/rusherhack/core/setting/BooleanSetting
      // 264: aload 0
      // 265: dup
      // 266: pop2
      // 267: dup
      // 268: sipush 26200
      // 26b: ldc2_w 194652506100278484
      // 26e: lload 1
      // 26f: lxor
      // 270: invokedynamic d (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_646CB5.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 275: ldc2_w 1302594835726466814
      // 278: lload 1
      // 279: invokedynamic ï (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27e: bipush 3
      // 27f: bipush 2
      // 280: ishr
      // 281: bipush 1
      // 282: dup
      // 283: pop2
      // 284: ldc2_w 1298340147742727662
      // 287: lload 1
      // 288: invokedynamic ï (ZJJ)Ljava/lang/Boolean; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28d: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 290: putfield org/rusherhack/client/impl/Module_646CB5.ј Lorg/rusherhack/core/setting/BooleanSetting;
      // 293: new org/rusherhack/core/utils/Timer
      // 296: aload 0
      // 297: dup
      // 298: pop2
      // 299: dup
      // 29a: invokespecial org/rusherhack/core/utils/Timer.<init> ()V
      // 29d: putfield org/rusherhack/client/impl/Module_646CB5.ʦ Lorg/rusherhack/core/utils/Timer;
      // 2a0: new org/rusherhack/core/utils/Timer
      // 2a3: aload 0
      // 2a4: dup
      // 2a5: pop2
      // 2a6: dup
      // 2a7: invokespecial org/rusherhack/core/utils/Timer.<init> ()V
      // 2aa: putfield org/rusherhack/client/impl/Module_646CB5.Ϋ Lorg/rusherhack/core/utils/Timer;
      // 2ad: ldc2_w 1304371462370371886
      // 2b0: lload 1
      // 2b1: invokedynamic Û (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b6: bipush 3
      // 2b7: bipush 5
      // 2b8: iand
      // 2b9: dup
      // 2ba: dup
      // 2bb: pop2
      // 2bc: anewarray 545
      // 2bf: bipush 1
      // 2c0: dup
      // 2c1: pop2
      // 2c2: dup
      // 2c3: bipush 2
      // 2c4: bipush 5
      // 2c5: iand
      // 2c6: bipush 1
      // 2c7: dup
      // 2c8: pop2
      // 2c9: aload 0
      // 2ca: ldc2_w 1302151523684622830
      // 2cd: lload 1
      // 2ce: invokedynamic Û (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d3: aastore
      // 2d4: ldc2_w 1297568133895934359
      // 2d7: lload 1
      // 2d8: invokedynamic ê (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2dd: istore 3
      // 2de: aload 0
      // 2df: sipush 27049
      // 2e2: ldc2_w 1697195419019178078
      // 2e5: lload 1
      // 2e6: lxor
      // 2e7: invokedynamic u (IJ)I bsm=org/rusherhack/client/impl/Module_646CB5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ec: bipush 1
      // 2ed: dup
      // 2ee: pop2
      // 2ef: anewarray 545
      // 2f2: bipush 1
      // 2f3: dup
      // 2f4: pop2
      // 2f5: dup
      // 2f6: bipush 3
      // 2f7: bipush 3
      // 2f8: ixor
      // 2f9: bipush 1
      // 2fa: dup
      // 2fb: pop2
      // 2fc: aload 0
      // 2fd: ldc2_w 1298505251493545761
      // 300: lload 1
      // 301: invokedynamic Û (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 306: aastore
      // 307: dup
      // 308: bipush 2
      // 309: bipush 3
      // 30a: ixor
      // 30b: dup
      // 30c: dup
      // 30d: pop2
      // 30e: aload 0
      // 30f: ldc2_w 1305974628001104775
      // 312: lload 1
      // 313: invokedynamic Û (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 318: aastore
      // 319: dup
      // 31a: bipush 2
      // 31b: bipush 1
      // 31c: dup
      // 31d: pop2
      // 31e: aload 0
      // 31f: ldc2_w 1304371462370371886
      // 322: lload 1
      // 323: invokedynamic Û (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 328: aastore
      // 329: dup
      // 32a: bipush 3
      // 32b: bipush 1
      // 32c: dup
      // 32d: pop2
      // 32e: aload 0
      // 32f: ldc2_w 1299237285683478039
      // 332: lload 1
      // 333: invokedynamic Û (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 338: aastore
      // 339: dup
      // 33a: bipush 4
      // 33b: bipush 1
      // 33c: dup
      // 33d: pop2
      // 33e: aload 0
      // 33f: ldc2_w 1305802079788342650
      // 342: lload 1
      // 343: invokedynamic Û (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 348: aastore
      // 349: dup
      // 34a: bipush 5
      // 34b: bipush 1
      // 34c: dup
      // 34d: pop2
      // 34e: aload 0
      // 34f: ldc2_w 1304435410662010604
      // 352: lload 1
      // 353: invokedynamic Û (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 358: aastore
      // 359: dup
      // 35a: sipush 20178
      // 35d: ldc2_w 4441160177415575332
      // 360: lload 1
      // 361: lxor
      // 362: invokedynamic u (IJ)I bsm=org/rusherhack/client/impl/Module_646CB5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 367: bipush 1
      // 368: dup
      // 369: pop2
      // 36a: aload 0
      // 36b: ldc2_w 1304340952624703915
      // 36e: lload 1
      // 36f: invokedynamic Û (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 374: aastore
      // 375: dup
      // 376: sipush 1617
      // 379: ldc2_w 6358709337098428325
      // 37c: lload 1
      // 37d: lxor
      // 37e: invokedynamic u (IJ)I bsm=org/rusherhack/client/impl/Module_646CB5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 383: bipush 1
      // 384: dup
      // 385: pop2
      // 386: aload 0
      // 387: ldc2_w 1301912374463014702
      // 38a: lload 1
      // 38b: invokedynamic Û (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 390: aastore
      // 391: dup
      // 392: sipush 28882
      // 395: ldc2_w 7983780895054817575
      // 398: lload 1
      // 399: lxor
      // 39a: invokedynamic u (IJ)I bsm=org/rusherhack/client/impl/Module_646CB5.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39f: bipush 1
      // 3a0: dup
      // 3a1: pop2
      // 3a2: aload 0
      // 3a3: ldc2_w 1304228305362214650
      // 3a6: lload 1
      // 3a7: invokedynamic Û (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ac: aastore
      // 3ad: iload 3
      // 3ae: ifne 3ff
      // 3b1: ldc2_w 1305636548644097133
      // 3b4: lload 1
      // 3b5: invokedynamic ê (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ba: ldc2_w 1302379967983695373
      // 3bd: lload 1
      // 3be: invokedynamic ö (JJ)Z bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c3: ifeq 408
      // 3c6: goto 3d3
      // 3c9: ldc2_w 1303815793992198845
      // 3cc: lload 1
      // 3cd: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d2: athrow
      // 3d3: aload 0
      // 3d4: bipush 3
      // 3d5: bipush 5
      // 3d6: iand
      // 3d7: dup
      // 3d8: dup
      // 3d9: pop2
      // 3da: anewarray 545
      // 3dd: bipush 1
      // 3de: dup
      // 3df: pop2
      // 3e0: dup
      // 3e1: bipush 3
      // 3e2: bipush 3
      // 3e3: ixor
      // 3e4: bipush 1
      // 3e5: dup
      // 3e6: pop2
      // 3e7: aload 0
      // 3e8: ldc2_w 1305528595054443822
      // 3eb: lload 1
      // 3ec: invokedynamic Û (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f1: aastore
      // 3f2: goto 3ff
      // 3f5: ldc2_w 1303815793992198845
      // 3f8: lload 1
      // 3f9: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3fe: athrow
      // 3ff: ldc2_w 1305636548644097133
      // 402: lload 1
      // 403: invokedynamic ê (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 408: return
   }

   @Subscribe
   private void Ĭ(EventUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_646CB5.a J
      // 003: ldc2_w 21411703992090
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -6406483482759631228
      // 00b: lload 2
      // 00c: invokedynamic ï (JJ)I bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: istore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 1
      // 018: dup
      // 019: ldc2_w -6410085012684029053
      // 01c: lload 2
      // 01d: invokedynamic Û (Ljava/lang/Object;JJ)Lorg/rusherhack/core/utils/Timer; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 022: swap
      // 023: ldc2_w -6410240831738596818
      // 026: lload 2
      // 027: invokedynamic Û (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02c: ldc2_w -6408771694721206563
      // 02f: lload 2
      // 030: invokedynamic ê (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 035: checkcast java/lang/Float
      // 038: ldc2_w -6406829563916821998
      // 03b: lload 2
      // 03c: invokedynamic ê (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 041: ldc_w 1000.0
      // 044: fmul
      // 045: f2d
      // 046: ldc2_w -6410554838332335379
      // 049: lload 2
      // 04a: invokedynamic ê (Ljava/lang/Object;DJJ)Z bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04f: iload 4
      // 051: ifne 090
      // 054: ifeq 174
      // 057: goto 064
      // 05a: ldc2_w -6406619205168898126
      // 05d: lload 2
      // 05e: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 063: athrow
      // 064: aload 1
      // 065: ldc2_w -6408400952526014840
      // 068: lload 2
      // 069: invokedynamic Û (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06e: ldc2_w -6408771694721206563
      // 071: lload 2
      // 072: invokedynamic ê (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: checkcast java/lang/Boolean
      // 07a: ldc2_w -6410413330894254175
      // 07d: lload 2
      // 07e: invokedynamic ê (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 083: goto 090
      // 086: ldc2_w -6406619205168898126
      // 089: lload 2
      // 08a: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f: athrow
      // 090: iload 4
      // 092: ifne 105
      // 095: ifeq 0d9
      // 098: goto 0a5
      // 09b: ldc2_w -6406619205168898126
      // 09e: lload 2
      // 09f: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a4: athrow
      // 0a5: ldc2_w -6404227128903440879
      // 0a8: lload 2
      // 0a9: invokedynamic ö (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae: ldc2_w -6408866265760778041
      // 0b1: lload 2
      // 0b2: invokedynamic ê (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b7: iload 4
      // 0b9: ifne 105
      // 0bc: goto 0c9
      // 0bf: ldc2_w -6406619205168898126
      // 0c2: lload 2
      // 0c3: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: athrow
      // 0c9: ifne 174
      // 0cc: goto 0d9
      // 0cf: ldc2_w -6406619205168898126
      // 0d2: lload 2
      // 0d3: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: athrow
      // 0d9: aload 1
      // 0da: ldc2_w -6407207578648273887
      // 0dd: lload 2
      // 0de: invokedynamic Û (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: ldc2_w -6408771694721206563
      // 0e6: lload 2
      // 0e7: invokedynamic ê (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: checkcast java/lang/Boolean
      // 0ef: ldc2_w -6410413330894254175
      // 0f2: lload 2
      // 0f3: invokedynamic ê (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f8: goto 105
      // 0fb: ldc2_w -6406619205168898126
      // 0fe: lload 2
      // 0ff: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: athrow
      // 105: iload 4
      // 107: ifne 1a6
      // 10a: ifeq 175
      // 10d: goto 11a
      // 110: ldc2_w -6406619205168898126
      // 113: lload 2
      // 114: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 119: athrow
      // 11a: aload 1
      // 11b: dup
      // 11c: ldc2_w -6404628484823604481
      // 11f: lload 2
      // 120: invokedynamic Û (Ljava/lang/Object;JJ)Lorg/rusherhack/core/utils/Timer; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 125: swap
      // 126: ldc2_w -6404923919829035807
      // 129: lload 2
      // 12a: invokedynamic Û (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12f: ldc2_w -6408771694721206563
      // 132: lload 2
      // 133: invokedynamic ê (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 138: checkcast java/lang/Float
      // 13b: ldc2_w -6406829563916821998
      // 13e: lload 2
      // 13f: invokedynamic ê (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 144: ldc_w 1000.0
      // 147: fmul
      // 148: f2d
      // 149: ldc2_w -6410554838332335379
      // 14c: lload 2
      // 14d: invokedynamic ê (Ljava/lang/Object;DJJ)Z bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 152: iload 4
      // 154: ifne 1a6
      // 157: goto 164
      // 15a: ldc2_w -6406619205168898126
      // 15d: lload 2
      // 15e: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 163: athrow
      // 164: ifne 175
      // 167: goto 174
      // 16a: ldc2_w -6406619205168898126
      // 16d: lload 2
      // 16e: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 173: athrow
      // 174: return
      // 175: aload 1
      // 176: iload 4
      // 178: ifne 233
      // 17b: ldc2_w -6404582524621090271
      // 17e: lload 2
      // 17f: invokedynamic Û (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 184: ldc2_w -6408771694721206563
      // 187: lload 2
      // 188: invokedynamic ê (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18d: checkcast java/lang/Boolean
      // 190: ldc2_w -6410413330894254175
      // 193: lload 2
      // 194: invokedynamic ê (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 199: goto 1a6
      // 19c: ldc2_w -6406619205168898126
      // 19f: lload 2
      // 1a0: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a5: athrow
      // 1a6: ifeq 232
      // 1a9: ldc2_w -6406369406747702992
      // 1ac: lload 2
      // 1ad: invokedynamic ö (JJ)Lorg/rusherhack/core/utils/Timer; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b2: ldc2_w 5000.0
      // 1b5: ldc2_w -6410554838332335379
      // 1b8: lload 2
      // 1b9: invokedynamic ê (Ljava/lang/Object;DJJ)Z bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1be: ifeq 232
      // 1c1: goto 1ce
      // 1c4: ldc2_w -6406619205168898126
      // 1c7: lload 2
      // 1c8: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cd: athrow
      // 1ce: ldc2_w -6410860120495419289
      // 1d1: lload 2
      // 1d2: invokedynamic ö (JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d7: ldc2_w -6410311323657235345
      // 1da: lload 2
      // 1db: invokedynamic ê (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e0: astore 0
      // 1e1: aload 0
      // 1e2: ldc2_w -6407991472796423237
      // 1e5: lload 2
      // 1e6: invokedynamic ê (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1eb: ifeq 232
      // 1ee: aload 0
      // 1ef: ldc2_w -6406427387775045862
      // 1f2: lload 2
      // 1f3: invokedynamic ê (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f8: checkcast net/minecraft/class_304
      // 1fb: dup
      // 1fc: astore 5
      // 1fe: iload 4
      // 200: ifne 21e
      // 203: ldc2_w -6409912038974215536
      // 206: lload 2
      // 207: invokedynamic ê (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20c: ifeq 1e1
      // 20f: goto 21c
      // 212: ldc2_w -6406619205168898126
      // 215: lload 2
      // 216: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21b: athrow
      // 21c: aload 5
      // 21e: bipush 3
      // 21f: bipush 3
      // 220: ixor
      // 221: bipush 1
      // 222: dup
      // 223: pop2
      // 224: ldc2_w -6404396905166632424
      // 227: lload 2
      // 228: invokedynamic ê (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22d: iload 4
      // 22f: ifeq 1e1
      // 232: aload 1
      // 233: ldc2_w -6404769827161007337
      // 236: lload 2
      // 237: invokedynamic ê (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23c: dup
      // 23d: astore 0
      // 23e: iload 4
      // 240: ifne 28b
      // 243: ldc2_w -6408431985961306733
      // 246: lload 2
      // 247: invokedynamic ê (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24c: ifeq 267
      // 24f: goto 25c
      // 252: ldc2_w -6406619205168898126
      // 255: lload 2
      // 256: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25b: athrow
      // 25c: return
      // 25d: ldc2_w -6406619205168898126
      // 260: lload 2
      // 261: invokedynamic ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 266: athrow
      // 267: aload 0
      // 268: new java/util/Random
      // 26b: dup
      // 26c: invokespecial java/util/Random.<init> ()V
      // 26f: aload 0
      // 270: ldc2_w -6410736437592955112
      // 273: lload 2
      // 274: invokedynamic ê (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 279: ldc2_w -6406279514587860843
      // 27c: lload 2
      // 27d: invokedynamic ê (Ljava/lang/Object;IJJ)I bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 282: ldc2_w -6407429946302166411
      // 285: lload 2
      // 286: invokedynamic ê (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28b: checkcast org/rusherhack/client/impl/Enum_2D1035
      // 28e: astore 5
      // 290: aload 1
      // 291: aload 5
      // 293: ldc2_w -6410731696947091134
      // 296: lload 2
      // 297: invokedynamic Û (Ljava/lang/Object;JJ)Ljava/lang/Runnable; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29c: ldc2_w -6406918767295611003
      // 29f: lload 2
      // 2a0: invokedynamic ê (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a5: ldc2_w -6410085012684029053
      // 2a8: lload 2
      // 2a9: invokedynamic Û (Ljava/lang/Object;JJ)Lorg/rusherhack/core/utils/Timer; bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ae: ldc2_w -6407856647613383693
      // 2b1: lload 2
      // 2b2: invokedynamic ê (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_646CB5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b7: return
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 20613;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_646CB5", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_646CB5" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 3069;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_646CB5", var14);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_646CB5" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 23;
               case 1 -> 44;
               case 2 -> 25;
               case 3 -> 50;
               case 4 -> 2;
               case 5 -> 33;
               case 6 -> 56;
               case 7 -> 38;
               case 8 -> 46;
               case 9 -> 41;
               case 10 -> 53;
               case 11 -> 40;
               case 12 -> 17;
               case 13 -> 51;
               case 14 -> 58;
               case 15 -> 48;
               case 16 -> 45;
               case 17 -> 52;
               case 18 -> 14;
               case 19 -> 10;
               case 20 -> 62;
               case 21 -> 31;
               case 22 -> 28;
               case 23 -> 47;
               case 24 -> 34;
               case 25 -> 63;
               case 26 -> 32;
               case 27 -> 1;
               case 28 -> 16;
               case 29 -> 61;
               case 30 -> 29;
               case 31 -> 60;
               case 32 -> 21;
               case 33 -> 6;
               case 34 -> 39;
               case 35 -> 27;
               case 36 -> 42;
               case 37 -> 22;
               case 38 -> 36;
               case 39 -> 19;
               case 40 -> 8;
               case 41 -> 20;
               case 42 -> 43;
               case 43 -> 30;
               case 44 -> 54;
               case 45 -> 49;
               case 46 -> 3;
               case 47 -> 57;
               case 48 -> 5;
               case 49 -> 13;
               case 50 -> 59;
               case 51 -> 0;
               case 52 -> 15;
               case 53 -> 37;
               case 54 -> 12;
               case 55 -> 7;
               case 56 -> 4;
               case 57 -> 24;
               case 58 -> 26;
               case 59 -> 11;
               case 60 -> 9;
               case 61 -> 55;
               case 62 -> 35;
               default -> 18;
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
      j[0] = "lOs\f[9pUqPA-`V:AE%fS`\f@!sQ:Ʈ";
      j[1] = "\u000e_\\|g5\u0012E^ }!\u0002F\u00151z2\u0004\u0003N&|,\u0012\u0003o;x%\u0013";
      j[2] = "to]-+Lhu_q1Xxv\u0014`5P~sN-8Ir3Ow0Uh3sm)Lo_Oj5]~o";
      j[3] = "{fw\u000bd$pifD\u0019<cno\r";
      j[4] = long.class;
      k[4] = "java/lang/Long";
      j[5] = "~ I\"\r#\u000b\u0000B-\u001clj\u000eI&\u00186\u001e";
      j[6] = "wP>J1\u0001|_/\u0005S\u0002sV";
      j[7] = "jMYSS vW[\u000fI4fT\u0010\u001eN'`\u0011M\u0018U!lQYSc:jS[\u001cO\u0006`KJ\u0014O2";
      j[8] = "h\u0010Ov_\u001dv\u0018U9=\u0001q\u0005";
      j[9] = "\u001dJ\u0003\u0013CV\u0016E\u0012\\\"X\u001dN\u0016\u0006";
      j[10] = boolean.class;
      k[10] = "java/lang/Boolean";
      j[11] = "8'v3LQ$=toVE4>?~QV2{bxJP>;v3mA#!xsY";
      j[12] = "0N\u007f-u\u00100Nhqy\u001f*\u0005hoy\n-t:6)";
      j[13] = "h!\u007f\u0007\u0007Ht;}[\u001d\\d86J\u0019Tb=l\u0007\u001cPw?6˨";
      j[14] = "d2\u0013P`kx(\u0011\fz\u007fh+Z\u001d~wn.\u0000P{s{,Ẑ";
      j[15] = int.class;
      k[15] = "java/lang/Integer";
      j[16] = "C3\u0006m{\u0015H<\u0017\"\u0017\u0016F>\u0015m;";
      j[17] = "a\u001e0:L$}\u00042fV0m\u0007ywR8k\u0002#:ѡ";
      j[18] = "A-16[VA-&jWY[f&tWL\\\u0017v)\u0006";
      j[19] = "\t\u001a\u0001+*\u001f\u0017\u0012\u001bdM\u001e\u0006\t\u0016>k\u0018";
      j[20] = "fsk\u001d\u0014\u001cm|zRh\u0005b||\u001eV\u0015";
      j[21] = double.class;
      k[21] = "java/lang/Double";
      j[22] = void.class;
      k[22] = "java/lang/Void";
      j[23] = "A~O\u000e\f7]dMR\u0016#Mg\u0006C\u00110K\"[E\n6GbO\u000e07CnMR-'ZxAN\u0019";
      j[24] = "jB^VN&jBI\nB)p\tI\u0014B<wx\u0019H\u0017";
      j[25] = "is\u0011EsLb|\u0000\n\u001bLls\u0013";
      j[26] = float.class;
      k[26] = "java/lang/Float";
      j[27] = "RS-\u0015J~NI/IPj^JdXTbXO>\u0015Y{T\u000f\rWWi\\M9";
      j[28] = "\u000b*2_\u0013B\u0015\"(\u0010oV\u000f/+S";
      j[29] = "\f\u0013\u00191\u0012*\f\u0013\u000em\u001e%\u0016X\u000es\u001e0\u0011)[,G";
      j[30] = "\u0017\u001dd'\u001ad\u000b\u0007f{\u0000p\u001b\u0004-j\u0004x\u001d\u0001w'\u0001|\b\u0003-ū";
      j[31] = ";P\u0001+{*;P\u0016ww%!\u001b\u0016iw0&jF4#";
      j[32] = "A9\u0010eb\u0014_1\n*\r\u0013Y9\u001fw";
      j[33] = "(T\u001c9{\f]t\u00176jC<z\u001c=n\u0019H";
      j[34] = "-um(\u0010\u0016\u0004Lq2\u0012J\u001eXa1Y[\u0019Kgt\u0004]\u0002Mk4\u0010\u0016%\\v.\u001eV\u0011\u0002";
      j[35] = ":zN<Y\u0002&`L`C\u00166c\u0007qG\u001e0f]<J\u0007<&OwJ\u0003 zL<F\u00181}Ew\u0005::l\\~N44|LuD\u0005,";
      j[36] = "d\u0010~x/Ix\n|$5]h\t751Un\fmx4Q{\u000e7Ͽ";
      j[37] = "\u0014Yr(q_\bCptkK\u0018@;eoC\u001eEa(bZ\u0012\u0005scb^\u000eYp(nE\u001f^yc-g\u0014O`jf";
      j[38] = "AP/\u000e<bhi3\u0014>>r}#\u0017u/un%R()nh)\u0012<bIy4\b2\"}'";
      j[39] = "\u000f@hy\u0003\u0001\u0013Zj%\u0019\u0015\u0003Y!4\u001d\u001d\u0005\\{y\u0018\u0019\u0010^!ˋ";
      j[40] = "x`S\u0001J=dzQ]P)ty\u001aLT!r|@\u0001Q%g~\u001aJN-yfG\u0001_)zw\u001a֩";
      j[41] = "\u0007Qb!nI\u001bK`}t]\u000bH+lpU\rMq!uQ\u0018O+jjY\u0006Wv!{]\u0005F+K";
      j[42] = "j\u001a6&NPv\u00004zTDf\u0003\u007fkPL`\u0006%&]UlF7m]Qp\u001a4&QJa\u001d=m\u0012qj\u000f6dYDg\u00044ESAp\u00044";
      j[43] = ",\r'\u0014h}x\u0017=Q\nv\u007f\u0019\u0004\u0017`D~\t#\u000blphu&\u000ex&r\u00074\np|\u0013\u001b=\u000ez~r\u0007.Ux\u001f";
      j[44] = "\u000bv\u0011\u000e\u0010B\u00006\u0010\u0019.G\rr\u0014\u000eBuY3JX.\u001d\naO\u001bS\u0019\u001cuJi";
      j[45] = "5Amk\u000fqa[w.m|gEK|\tng9+%\u001dos\u0005/*\u0004}\n";
      j[46] = "G \u0012[\u0001|\n/\u0017H|^0\r:b|4\u0016!\t\\\u0005y\u0019$\u001a";
      j[47] = "n]IW \u001clCBK^dHan%9FeH[\u0018;XnT";
      j[48] = "J?#8?\u0003U&qUɑ2\u00181copM\u001ahz,";
      j[49] = "rz\u0002vT\np#\u001b5i\u000e.o\u0011L\u0000\n0dB7\u0016\u0011\u007f||";
      j[50] = "xmz\u0003\u0004j5b\u007f\u0010yz\"qz\u001e\u001f\u0013$3v\u0014\u0012z,| \u0010";
      j[51] = "9Af>5*&X4Sž\u001bk\u0014fc6+iR8?";
      j[52] = "AI\u0014n\rd\u001a\u0010Kzj \u0011\u000e\r|\u0006X\u0015\u0011O)S&\n\u0018\f.jg\u0012\u001aMc\u0017c\u0004\u000eH\u0011";
      j[53] = "v\u0007Wk8o}GV|\u0006a|\u0012V`Q6#O\r\feb,@_79b$\u0005";
      j[54] = "\u0019Yy\tKL\u0019W{L\"\u001c\u0014\\`\\K\u0010-R`LOvLQk\nP\u000bHG\u007f\u000f\"";
      j[55] = "!8#st1#a:0I/`2' 5)f_1%+?\u007f??+$.\u001c";
      j[56] = "zi\u001c\fs0epNaѩ\u0001zn@\u001bjfq}H\u0011";
      j[57] = "'*\u007fn\u000f1-.c,r¾]xu\u007fI> |ckLL";
      j[58] = "Q+\u0012)z0_!\u0011{@?T%N+\u0017h\u0004p\u0011G/+G.L%?iR8";
      j[59] = "8{~@KV'b,-ʗgn.\"R^[5w}F";
      j[60] = "\u0015^,0J;\u001fZ0r7ԾoI!.I;\u0012C%2\u000b";
      j[61] = "\u0017\u0019%_\u0000\r\u0007[0If\n\u0015\u001f7^\n8A_l\u0005fP\u0012\flK\u001bT\u0004\u0018i9";
      j[62] = "2O\u0007xkb2A\u0005=\u0002&1I\u0007-E6X\u0012\u0010/9*%\u0016\u0006;<X2O\u0007xkb2A\u0005=\u0002";
      j[63] = "wx_,`~:wZ?\u001d]\u0001Dw\nP\u0007wx_,`~:wZ?";
      j[64] = "\u0018#=\u0019\f'\u001az$Z17H8CJN'\\z8\\UhDD}\u0013A$\\xy\u001cX6%";
      j[65] = "r#HX\b4,gK^51lX\u0011NIXrmAHH x \u0000S5epbJ\bJg){\t5";
      j[66] = "idCM\u007fJ$kF^\u0002v\u001fZo73S9~_N~\\<m";
      j[67] = "9m1[9L!kf\b@ЧB66]{\u000e?2 I~|";
      j[68] = "\b\u0005Z-4D\u0017\u001c\b@ŎuZPZp7EX\u0016\u0004,";
      j[69] = ".;HA#~1\"\u001a,ϦO|nH\u001c \u007f~(\u0016@";
      j[70] = "A\u001aP\u0019\u0005~\u001e\u0000\b\ffВ%\u001eQ\u0002\u0016{D\u0002BY\u0014\u001a";
      j[71] = ")7N\u0013Ug-3VVlnt,ZF\u0010\u0000)7N\u0013Ug-3VVlebgBR\u0014o/&Y/Vabj\u0006HRez/?";
      j[72] = "%/?\u001ek9-`i\u001a\u0000*5wR\u001db48p3\u0001qo:\u0011";
      j[73] = "8\u0013{7O(a\tg(5?<\u0016i:k8<\fmFT?b@y/Oa3K\u0000";
      j[74] = "XE\u0015<\u0001jG\\GQŵ[\n\u0010\u0015a\u0002k\bVK=";
      j[75] = "G\u0016g^\u0012(X\u000f53ĉ\u0019\u0015Cg\u0003\u0011)\u0017\u00059_";
      j[76] = "/\u0002iuD:0\u001b;\u0018_\u000bp\u0000-&Xo\u007f\u001b.\u007f6;+\u0011ivR40\u00120\u0018";
      j[77] = "\u0014M\u000e\u0015!\r]\u0004\u0018IA\u001d-\u000e\u0014\t}\bJ\n\u0010\u001181\u0017U\u0004DxV\u0013Q\u001c\u0001A";
      j[78] = "Nk\u001cok/\u001b2\u0006-Uƒ'2\u001bb,|\\$\u0000-4B";
      j[79] = "HKWM\u0013nFEX\\phIWI<N>T[L\u0000J1MI5";
      j[80] = "{He9\b|dQ7TϮM)\u001ded\u000b}+[;8";
      j[81] = "h5[E\u000b|%:^Vv^\u0006\u0014|pv494@B\u000fy61S";
      j[82] = "i\u0010CO*fkIZ\f\u0017x/:X\rkhTHW\u001a,k)LA\u000e)\u0019";
      j[83] = "\u0001\bV^e1\u001e\u0011\u00043Ô\u0000S]V\u0003f0Q\u001b\b_";
      j[84] = "`\u0017T ?5\u007f\u000e\u0006MН\u00042BT}<40\u0004\n!";
      j[85] = "5Hd\u0015\u007f6;BgGE90F8\u0017\u0012na\u0017m{*-#M:\u0019:o6[";
      j[86] = ",mCWs&;yRO\u0016:9dOVj-.PCQj!2dU-o$&2O_} .h.Ct$$jO_g\u007f&\u000b";
      j[87] = "'>\b\u001ePO|gW\n7\u001cs~6\u0000R\u001e\u001e9Z\u000e]\u0014lg\u0004\u0002\bs";
      j[88] = "0q?>\u0013v>\u007f0/pv5f\u001b\"\u0000j\\\"7 Kd!&!4N\u0016";
      j[89] = "\u000ezk2X\u0006\u0000ph`b\t\u000bt705^Z)j\\\r\u001d\u0018\u007f5>\u001d_\ri";
      j[90] = ".!H\u0018`yux\u0017\f\u0007?zfG\u001b\u0007+uyZ\u0006f7f\"Xg";
      j[91] = "(Cx\u001a\b &I{H2/-M$\u0018ex|\u0011|t];>F&\u0016My+P";
      j[92] = " o|;Dzyu`$>})iz'ym@lip\u000fz)w7!\u0004\u0003 o|;Dzyu`$>";
      j[93] = "\u0001!E\u0002<\u001cEcV\b\u0002Ďz~O\u0002d\u0016\u0018n\r\u0017rp";
      j[94] = "B\u007f]8o$Lu^jU+Gq\u0001:\u0002|\u0017%^V:?Tz\u00034*}Al";
      j[95] = "\u0016hvAS3C1l\u0003mғ\u007f1qL\u0014`\u0004'j\u0003\f^";
      j[96] = "IP|NH.K\te\ru8\u0018[\u0002JE!\bN>NJ8\u001a7=\u001e\u001aj\u0006J9\b\u000eot";
      j[97] = "g\u0018Jc)U*\u0017OpTn\u000b=s\u0019eL7\u0002V`(C2\u0011";
      j[98] = "f#0g5Vls10N7\u001eyh-rSy}l57j$\"x`w\r &`%N";
      j[99] = "J[%}<I\u0007T nAz2a\u0005[\u0006v6;ug J\u0006B8h%Y";
      j[100] = "y.3$4uf7aIМDy)o3-#r:g9";
      j[101] = "H\u000b-\u000e&\u007fCK,\u0019\u0018qB\u001e,\u0005O&\u001dBpi||\u001b\u001dr\brv\u0018O";
      j[102] = "RjTC\b4Ms\u0006.Ԥ\u0005\u0000d\u0014\u0014Gz\u0002=\rWz";
      j[103] = "Qg6\u0019\u000b\u0015Vd3\u001c4ǉ;&=\u0019\u000f\u0000F\"+\r\n";
      j[104] = "vjdQ)zis6<ϸK ?8C<w{fgW";
      j[105] = "\u0010\r\u001bK ,\u000f\u0014I&У\u001dBX\u001b\u0016#-@\u001eEJ";
      j[106] = "r1\u0016}j=|z\u001deR>uV\u0000w=;cfg'805x\u001a#.$0\n";
      j[107] = "^c\u000fS\u001a]Pi\f\u0001 R[mSQw\u0005\n;\r=OFHfQ__\u0004]p";
      j[108] = "\u000f[q\u0005K\r\u001f\u0019d\u0013-\n\r]c\u0004A8Z\u001a?S\u0014o_KlX_\u0012[]x]-\u0001\u0002Es\u0002L\u001d\u0011\u001eqc";
      j[109] = "V5m8IF\u0001ff:3[\u0003<+ltKjcfnYB\u0018=8b\f%V5m8IF\u0001ff:3";
      j[110] = "^iX{`]Vs\u0017aY\tT\u0013Cr<\u000b\u0001sH2=\u001c";
      j[111] = "8!J\u001e3\u0014g;\u0012\u000bPλ\\%K\u0005 \u0011=9X^\"p";
      j[112] = "O/:J]FP6h'Ճw\u0019zfXHKB#9L";
      j[113] = "\u001c{j\u000ec\u0007\u0015&sI\u001a\u001a\u00123u5|\u0000\u007f*v\u000bcB\u0004<mD{|\u0016<v\r$\u0007\u0000'9\u0015\u001a";
      j[114] = "t,5h\u0018O9#0{em\u0019\u0005\bIe\u0007%-.o\u001cJ*(=";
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
               var12 = D(634579342314855L, 0L);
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
               var23 = D(634579342314855L, 0L);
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
               var23 = D(634579342314855L, 0L);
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
         if (var8 != 219 && var8 != 'h' && var8 != 246 && var8 != 236) {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 234) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 239) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 219) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'h') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 246) {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_646CB5" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
