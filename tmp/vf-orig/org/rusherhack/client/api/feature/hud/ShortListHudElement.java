package org.rusherhack.client.api.feature.hud;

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
import java.util.function.BooleanSupplier;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_2561;
import org.rusherhack.client.api.feature.hud.ShortListHudElement.1;
import org.rusherhack.client.api.feature.hud.ShortListHudElement.TextAxis;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.impl.yd;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public abstract class ShortListHudElement extends HudElement {
   private double ѭ;
   private final ColorSetting Ȑ;
   private class_2561[] ī;
   public static final double PADDING = 1.0;
   public final EnumSetting<TextAxis> axis;
   private double Ŕ;
   public static final class_2561 COMMA_SEPARATOR_COMPONENT;
   private static final long c = yd.a(-1791556797883395178L, -5149477588670829395L, MethodHandles.lookup().lookupClass()).a(208627247575300L);
   private static final String[] f;
   private static final String[] m;
   private static final Map n = new HashMap(13);
   private static final long[] r;
   private static final Integer[] s;
   private static final Map t;
   private static final Object[] H = new Object[77];
   private static final String[] I = new String[77];

   public void tick() {
      long var1 = c ^ 124464819172790L;
      p<"k">(this, p<"g">(this, 65401097761924834L, var1), 66833849704083480L, var1);
   }

   public double getWidth() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/feature/hud/ShortListHudElement.c J
      // 03: ldc2_w 51908860510702
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 8409126646510757590
      // 0b: lload 1
      // 0c: invokedynamic t (JJ)[I bsm=org/rusherhack/client/api/feature/hud/ShortListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: ldc2_w 8408925595606471349
      // 16: lload 1
      // 17: invokedynamic G (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/feature/hud/ShortListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c: aload 3
      // 1d: ifnonnull b9
      // 20: dconst_0
      // 21: dcmpg
      // 22: ifgt af
      // 25: goto 32
      // 28: ldc2_w 8409711246426549884
      // 2b: lload 1
      // 2c: invokedynamic t (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/api/feature/hud/ShortListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31: athrow
      // 32: ldc2_w 8407586886019574429
      // 35: lload 1
      // 36: invokedynamic L (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/api/feature/hud/ShortListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b: aload 3
      // 3c: ifnonnull 7b
      // 3f: goto 4c
      // 42: ldc2_w 8409711246426549884
      // 45: lload 1
      // 46: invokedynamic t (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/api/feature/hud/ShortListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: athrow
      // 4c: ldc2_w 8409771592385527091
      // 4f: lload 1
      // 50: invokedynamic G (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/api/feature/hud/ShortListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: ifnull 87
      // 58: goto 65
      // 5b: ldc2_w 8409711246426549884
      // 5e: lload 1
      // 5f: invokedynamic t (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/api/feature/hud/ShortListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: athrow
      // 65: ldc2_w 8407586886019574429
      // 68: lload 1
      // 69: invokedynamic L (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/api/feature/hud/ShortListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e: goto 7b
      // 71: ldc2_w 8409711246426549884
      // 74: lload 1
      // 75: invokedynamic t (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/api/feature/hud/ShortListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a: athrow
      // 7b: ldc2_w 8409248269054688399
      // 7e: lload 1
      // 7f: invokedynamic G (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/api/feature/hud/ShortListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84: ifnonnull af
      // 87: aload 0
      // 88: ldc2_w 8408424286342949450
      // 8b: lload 1
      // 8c: invokedynamic g (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/font/IFontRenderer; bsm=org/rusherhack/client/api/feature/hud/ShortListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 91: aload 0
      // 92: ldc2_w 8408708205972109026
      // 95: lload 1
      // 96: invokedynamic g (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/feature/hud/ShortListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9b: ldc2_w 8409192843961134437
      // 9e: lload 1
      // 9f: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/feature/hud/ShortListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a4: dreturn
      // a5: ldc2_w 8409711246426549884
      // a8: lload 1
      // a9: invokedynamic t (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/api/feature/hud/ShortListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ae: athrow
      // af: aload 0
      // b0: ldc2_w 8408925595606471349
      // b3: lload 1
      // b4: invokedynamic G (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/feature/hud/ShortListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b9: dreturn
      // try (8 -> 17): 18 java/lang/MatchException
      // try (14 -> 27): 28 java/lang/MatchException
      // try (22 -> 36): 37 java/lang/MatchException
      // try (32 -> 44): 45 java/lang/MatchException
      // try (49 -> 65): 65 java/lang/MatchException
   }

   public abstract class_2561[] getComponents();

   public void renderContent(RenderContext param1, double param2, double param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/api/feature/hud/ShortListHudElement.c J
      // 003: ldc2_w 104777428882113
      // 006: lxor
      // 007: lstore 6
      // 009: ldc2_w -6369136199330204167
      // 00c: lload 6
      // 00e: invokedynamic t (JJ)[I bsm=org/rusherhack/client/api/feature/hud/ShortListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: astore 8
      // 015: aload 0
      // 016: aload 1
      // 017: astore 0
      // 018: astore 1
      // 019: aload 1
      // 01a: aload 8
      // 01c: ifnonnull 047
      // 01f: ldc2_w -6369673786665609361
      // 022: lload 6
      // 024: invokedynamic G (Ljava/lang/Object;JJ)[Lnet/minecraft/class_2561; bsm=org/rusherhack/client/api/feature/hud/ShortListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 029: ifnonnull 046
      // 02c: goto 03a
      // 02f: ldc2_w -6369713109040333485
      // 032: lload 6
      // 034: invokedynamic t (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/api/feature/hud/ShortListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 039: athrow
      // 03a: return
      // 03b: ldc2_w -6369713109040333485
      // 03e: lload 6
      // 040: invokedynamic t (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/api/feature/hud/ShortListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 045: athrow
      // 046: aload 1
      // 047: dup
      // 048: dup2
      // 049: ldc2_w -6369799447646594765
      // 04c: lload 6
      // 04e: invokedynamic g (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/IRenderer2D; bsm=org/rusherhack/client/api/feature/hud/ShortListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053: pop
      // 054: ldc2_w -6368150173765207707
      // 057: lload 6
      // 059: invokedynamic g (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/font/IFontRenderer; bsm=org/rusherhack/client/api/feature/hud/ShortListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05e: astore 0
      // 05f: ldc2_w -6376967390701735448
      // 062: lload 6
      // 064: invokedynamic G (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/setting/ColorSetting; bsm=org/rusherhack/client/api/feature/hud/ShortListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 069: ldc2_w -6369865466751650841
      // 06c: lload 6
      // 06e: invokedynamic g (Ljava/lang/Object;JJ)Ljava/awt/Color; bsm=org/rusherhack/client/api/feature/hud/ShortListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 073: ldc2_w -6376934727155774702
      // 076: lload 6
      // 078: invokedynamic g (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/api/feature/hud/ShortListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d: istore 2
      // 07e: ldc2_w -6368817435251032709
      // 081: lload 6
      // 083: invokedynamic G (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/EnumSetting; bsm=org/rusherhack/client/api/feature/hud/ShortListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 088: ldc2_w -6369492957457154125
      // 08b: lload 6
      // 08d: invokedynamic g (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/api/feature/hud/ShortListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 092: checkcast org/rusherhack/client/api/feature/hud/ShortListHudElement$TextAxis
      // 095: ldc2_w -6376500755863949531
      // 098: lload 6
      // 09a: invokedynamic g (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/api/feature/hud/ShortListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09f: lookupswitch 611 2 0 25 1 253
      // 0b8: dconst_1
      // 0b9: goto 0c7
      // 0bc: ldc2_w -6369713109040333485
      // 0bf: lload 6
      // 0c1: invokedynamic t (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/api/feature/hud/ShortListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6: athrow
      // 0c7: bipush 0
      // 0c8: ifne 199
      // 0cb: dstore 10
      // 0cd: bipush 5
      // 0ce: bipush 3
      // 0cf: ishr
      // 0d0: bipush 1
      // 0d1: dup
      // 0d2: pop2
      // 0d3: dup
      // 0d4: istore 12
      // 0d6: aload 1
      // 0d7: ldc2_w -6369673786665609361
      // 0da: lload 6
      // 0dc: invokedynamic G (Ljava/lang/Object;JJ)[Lnet/minecraft/class_2561; bsm=org/rusherhack/client/api/feature/hud/ShortListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: arraylength
      // 0e2: if_icmpge 16f
      // 0e5: aload 1
      // 0e6: aload 8
      // 0e8: ifnonnull 170
      // 0eb: goto 0f9
      // 0ee: ldc2_w -6369713109040333485
      // 0f1: lload 6
      // 0f3: invokedynamic t (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/api/feature/hud/ShortListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f8: athrow
      // 0f9: ldc2_w -6369673786665609361
      // 0fc: lload 6
      // 0fe: invokedynamic G (Ljava/lang/Object;JJ)[Lnet/minecraft/class_2561; bsm=org/rusherhack/client/api/feature/hud/ShortListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 103: iload 12
      // 105: aaload
      // 106: dup
      // 107: astore 13
      // 109: ifnonnull 11f
      // 10c: aload 8
      // 10e: ifnull 167
      // 111: goto 11f
      // 114: ldc2_w -6369713109040333485
      // 117: lload 6
      // 119: invokedynamic t (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/api/feature/hud/ShortListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11e: athrow
      // 11f: iload 12
      // 121: ifeq 154
      // 124: goto 132
      // 127: ldc2_w -6369713109040333485
      // 12a: lload 6
      // 12c: invokedynamic t (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/api/feature/hud/ShortListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 131: athrow
      // 132: ldc2_w -6369391154256755804
      // 135: lload 6
      // 137: invokedynamic L (JJ)Lnet/minecraft/class_2561; bsm=org/rusherhack/client/api/feature/hud/ShortListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13c: ldc2_w -6368910512835526612
      // 13f: lload 6
      // 141: invokedynamic g (Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=org/rusherhack/client/api/feature/hud/ShortListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 146: aload 13
      // 148: ldc2_w -6376790525362690235
      // 14b: lload 6
      // 14d: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=org/rusherhack/client/api/feature/hud/ShortListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 152: astore 13
      // 154: aload 0
      // 155: aload 13
      // 157: dload 10
      // 159: dconst_1
      // 15a: iload 2
      // 15b: ldc2_w -6376395748787024772
      // 15e: lload 6
      // 160: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;DDIJJ)D bsm=org/rusherhack/client/api/feature/hud/ShortListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 165: dstore 10
      // 167: iinc 12 1
      // 16a: iload 12
      // 16c: goto 0d6
      // 16f: aload 1
      // 170: aload 0
      // 171: aload 1
      // 172: dload 10
      // 174: dconst_1
      // 175: dadd
      // 176: ldc2_w -6368669074128600678
      // 179: lload 6
      // 17b: invokedynamic k (Ljava/lang/Object;DJJ)V bsm=org/rusherhack/client/api/feature/hud/ShortListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 180: ldc2_w -6376342038663964876
      // 183: lload 6
      // 185: invokedynamic g (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/feature/hud/ShortListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18a: ldc2_w 2.0
      // 18d: dadd
      // 18e: ldc2_w -6368165462021219413
      // 191: lload 6
      // 193: invokedynamic k (Ljava/lang/Object;DJJ)V bsm=org/rusherhack/client/api/feature/hud/ShortListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 198: return
      // 199: goto 0c7
      // 19c: aload 1
      // 19d: dup
      // 19e: ldc2_w -6368645753688274712
      // 1a1: lload 6
      // 1a3: invokedynamic g (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment; bsm=org/rusherhack/client/api/feature/hud/ShortListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a8: astore 10
      // 1aa: dconst_1
      // 1ab: dstore 11
      // 1ad: dconst_1
      // 1ae: dstore 13
      // 1b0: dconst_0
      // 1b1: dstore 15
      // 1b3: ldc2_w -6369673786665609361
      // 1b6: lload 6
      // 1b8: invokedynamic G (Ljava/lang/Object;JJ)[Lnet/minecraft/class_2561; bsm=org/rusherhack/client/api/feature/hud/ShortListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bd: dup
      // 1be: astore 3
      // 1bf: arraylength
      // 1c0: istore 4
      // 1c2: bipush 2
      // 1c3: bipush 5
      // 1c4: iand
      // 1c5: bipush 1
      // 1c6: dup
      // 1c7: pop2
      // 1c8: dup
      // 1c9: istore 5
      // 1cb: iload 4
      // 1cd: if_icmpge 2e4
      // 1d0: aload 3
      // 1d1: iload 5
      // 1d3: aaload
      // 1d4: dup
      // 1d5: astore 9
      // 1d7: ifnonnull 1ed
      // 1da: aload 8
      // 1dc: ifnull 2dc
      // 1df: goto 1ed
      // 1e2: ldc2_w -6369713109040333485
      // 1e5: lload 6
      // 1e7: invokedynamic t (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/api/feature/hud/ShortListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ec: athrow
      // 1ed: aload 0
      // 1ee: aload 9
      // 1f0: ldc2_w -6376237941483916512
      // 1f3: lload 6
      // 1f5: invokedynamic g (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/feature/hud/ShortListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fa: ldc2_w -6369211199332827574
      // 1fd: lload 6
      // 1ff: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/feature/hud/ShortListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 204: dstore 17
      // 206: aload 10
      // 208: ifnull 2a7
      // 20b: ldc2_w -6376728616417126432
      // 20e: lload 6
      // 210: invokedynamic L (JJ)[I bsm=org/rusherhack/client/api/feature/hud/ShortListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 215: aload 10
      // 217: ldc2_w -6368320052459134305
      // 21a: lload 6
      // 21c: invokedynamic g (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/api/feature/hud/ShortListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 221: iaload
      // 222: tableswitch 45 1 5 66 66 74 74 109
      // 244: ldc2_w -6369713109040333485
      // 247: lload 6
      // 249: invokedynamic t (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/api/feature/hud/ShortListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24e: athrow
      // 24f: new java/lang/MatchException
      // 252: dup
      // 253: aconst_null
      // 254: dup
      // 255: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 258: athrow
      // 259: ldc2_w -6369713109040333485
      // 25c: lload 6
      // 25e: invokedynamic t (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/api/feature/hud/ShortListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 263: athrow
      // 264: dconst_1
      // 265: bipush 0
      // 266: ifne 281
      // 269: goto 2a5
      // 26c: aload 1
      // 26d: ldc2_w -6376634697311098279
      // 270: lload 6
      // 272: invokedynamic g (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/feature/hud/ShortListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 277: dload 17
      // 279: dsub
      // 27a: dconst_1
      // 27b: dsub
      // 27c: aload 8
      // 27e: ifnull 2a5
      // 281: goto 265
      // 284: ldc2_w -6369713109040333485
      // 287: lload 6
      // 289: invokedynamic t (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/api/feature/hud/ShortListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28e: athrow
      // 28f: aload 1
      // 290: ldc2_w -6376634697311098279
      // 293: lload 6
      // 295: invokedynamic g (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/feature/hud/ShortListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29a: ldc2_w 2.0
      // 29d: ddiv
      // 29e: dload 17
      // 2a0: ldc2_w 2.0
      // 2a3: ddiv
      // 2a4: dsub
      // 2a5: dstore 11
      // 2a7: aload 0
      // 2a8: aload 9
      // 2aa: dload 11
      // 2ac: dload 13
      // 2ae: iload 2
      // 2af: ldc2_w -6376395748787024772
      // 2b2: lload 6
      // 2b4: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;DDIJJ)D bsm=org/rusherhack/client/api/feature/hud/ShortListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b9: dload 13
      // 2bb: aload 0
      // 2bc: ldc2_w -6376342038663964876
      // 2bf: lload 6
      // 2c1: invokedynamic g (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/feature/hud/ShortListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c6: dconst_1
      // 2c7: dadd
      // 2c8: dadd
      // 2c9: dstore 13
      // 2cb: dload 15
      // 2cd: dload 17
      // 2cf: ldc2_w -6369024901981068738
      // 2d2: lload 6
      // 2d4: invokedynamic t (DDJJ)D bsm=org/rusherhack/client/api/feature/hud/ShortListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d9: dstore 15
      // 2db: pop2
      // 2dc: iinc 5 1
      // 2df: iload 5
      // 2e1: goto 1cb
      // 2e4: aload 1
      // 2e5: dload 13
      // 2e7: aload 1
      // 2e8: dload 15
      // 2ea: ldc2_w 2.0
      // 2ed: dadd
      // 2ee: ldc2_w -6368669074128600678
      // 2f1: lload 6
      // 2f3: invokedynamic k (Ljava/lang/Object;DJJ)V bsm=org/rusherhack/client/api/feature/hud/ShortListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f8: ldc2_w -6368165462021219413
      // 2fb: lload 6
      // 2fd: invokedynamic k (Ljava/lang/Object;DJJ)V bsm=org/rusherhack/client/api/feature/hud/ShortListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 302: return
      // try (12 -> 19): 20 java/lang/MatchException
      // try (15 -> 25): 25 java/lang/MatchException
      // try (50 -> 62): 63 java/lang/MatchException
      // try (78 -> 87): 88 java/lang/MatchException
      // try (99 -> 102): 103 java/lang/MatchException
      // try (100 -> 109): 110 java/lang/MatchException
      // try (190 -> 193): 194 java/lang/MatchException
      // try (207 -> 218): 218 java/lang/MatchException
      // try (209 -> 228): 228 java/lang/MatchException
      // try (236 -> 247): 247 java/lang/MatchException
   }

   public double getHeight() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/feature/hud/ShortListHudElement.c J
      // 03: ldc2_w 54406589297668
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -4514534889775230148
      // 0b: lload 1
      // 0c: invokedynamic t (JJ)[I bsm=org/rusherhack/client/api/feature/hud/ShortListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: ldc2_w -4514060997504254610
      // 16: lload 1
      // 17: invokedynamic G (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/feature/hud/ShortListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c: aload 3
      // 1d: ifnonnull b3
      // 20: dconst_0
      // 21: dcmpg
      // 22: ifgt a9
      // 25: goto 32
      // 28: ldc2_w -4512794172855411818
      // 2b: lload 1
      // 2c: invokedynamic t (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/api/feature/hud/ShortListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31: athrow
      // 32: ldc2_w -4519465630571602057
      // 35: lload 1
      // 36: invokedynamic L (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/api/feature/hud/ShortListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b: aload 3
      // 3c: ifnonnull 7b
      // 3f: goto 4c
      // 42: ldc2_w -4512794172855411818
      // 45: lload 1
      // 46: invokedynamic t (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/api/feature/hud/ShortListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: athrow
      // 4c: ldc2_w -4512715701192767271
      // 4f: lload 1
      // 50: invokedynamic G (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/api/feature/hud/ShortListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: ifnull 87
      // 58: goto 65
      // 5b: ldc2_w -4512794172855411818
      // 5e: lload 1
      // 5f: invokedynamic t (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/api/feature/hud/ShortListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: athrow
      // 65: ldc2_w -4519465630571602057
      // 68: lload 1
      // 69: invokedynamic L (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/api/feature/hud/ShortListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e: goto 7b
      // 71: ldc2_w -4512794172855411818
      // 74: lload 1
      // 75: invokedynamic t (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/api/feature/hud/ShortListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a: athrow
      // 7b: ldc2_w -4514373804670187163
      // 7e: lload 1
      // 7f: invokedynamic G (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/api/feature/hud/ShortListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84: ifnonnull a9
      // 87: aload 0
      // 88: ldc2_w -4514111951602606176
      // 8b: lload 1
      // 8c: invokedynamic g (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/font/IFontRenderer; bsm=org/rusherhack/client/api/feature/hud/ShortListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 91: ldc2_w -4519432036011003407
      // 94: lload 1
      // 95: invokedynamic g (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/feature/hud/ShortListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9a: ldc2_w 2.0
      // 9d: dadd
      // 9e: dreturn
      // 9f: ldc2_w -4512794172855411818
      // a2: lload 1
      // a3: invokedynamic t (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/api/feature/hud/ShortListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a8: athrow
      // a9: aload 0
      // aa: ldc2_w -4514060997504254610
      // ad: lload 1
      // ae: invokedynamic G (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/feature/hud/ShortListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b3: dreturn
      // try (8 -> 17): 18 java/lang/MatchException
      // try (14 -> 27): 28 java/lang/MatchException
      // try (22 -> 36): 37 java/lang/MatchException
      // try (32 -> 44): 45 java/lang/MatchException
      // try (49 -> 63): 63 java/lang/MatchException
   }

   static {
      _clinit_done: {
      long var20 = c ^ 89218269836184L;
      k();
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var20 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[3];
      int var16 = 0;
      String var15 = "É\u009dJÔ\u0000\u0090Åx\u0087(õ-ÿ¾n¯\u00102õ\u0091ï¬c¼ç¿=»\u008dÇ`\u0092S\u0010ÂSo\u0007M]Þ3Î\u001c\u009aSs¾\u0019l";
      int var17 = "É\u009dJÔ\u0000\u0090Åx\u0087(õ-ÿ¾n¯\u00102õ\u0091ï¬c¼ç¿=»\u008dÇ`\u0092S\u0010ÂSo\u0007M]Þ3Î\u001c\u009aSs¾\u0019l".length();
      int var14 = 16;
      int var13 = -1;

      while (true) {
         byte[] var19 = var11.doFinal(var15.substring(++var13, var13 + var14).getBytes("ISO-8859-1"));
         String var27 = d(var19).intern();
         int var10001 = -1;
         var18[var16++] = var27;
         if ((var13 += var14) >= var17) {
            f = var18;
            m = new String[3];
            t = new HashMap(13);
            Cipher var0;
            var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int var1 = 1; var1 < 8; var1++) {
               var10003[var1] = (byte)(var20 << var1 * 8 >>> 56);
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long[] var6 = new long[2];
            int var3 = 0;
            String var4 = "hQ\u0001ü\"®Î8%÷è¹ë\u0091Kÿ";
            int var5 = "hQ\u0001ü\"®Î8%÷è¹ë\u0091Kÿ".length();
            int var2 = 0;

            do {
               var10001 = var2;
               var2 += 8;
               int var7 = (int)var4.substring(var10001, var2).getBytes("ISO-8859-1");
               var10001 = var3++;
               long var8 = (((Object[])var7)[0] & 255L) << 56 | (((Object[])var7)[1] & 255L) << 48 | (((Object[])var7)[2] & 255L) << 40 | (((Object[])var7)[3] & 255L) << 32 | (((Object[])var7)[4] & 255L) << 24 | (((Object[])var7)[5] & 255L) << 16 | (((Object[])var7)[6] & 255L) << 8 | ((Object[])var7)[7] & 255L;
               int var10 = (int)var0.doFinal(new byte[]{(byte)(var8 >>> 56), (byte)(var8 >>> 48), (byte)(var8 >>> 40), (byte)(var8 >>> 32), (byte)(var8 >>> 24), (byte)(var8 >>> 16), (byte)(var8 >>> 8), (byte)var8});
               long var10004 = (((Object[])var10)[0] & 255L) << 56 | (((Object[])var10)[1] & 255L) << 48 | (((Object[])var10)[2] & 255L) << 40 | (((Object[])var10)[3] & 255L) << 32 | (((Object[])var10)[4] & 255L) << 24 | (((Object[])var10)[5] & 255L) << 16 | (((Object[])var10)[6] & 255L) << 8 | ((Object[])var10)[7] & 255L;
               int var31 = -1;
               var6[var10001] = var10004;
            } while (var2 < var5);

            r = var6;
            s = new Integer[2];
            COMMA_SEPARATOR_COMPONENT = p<"t">(p<"t">(b<"o">(13350, 2096844385246234044L ^ var20), -8729927159862112007L, var20), -8735664225896948196L, var20);
            break _clinit_done;
         }

         var14 = var15.charAt(var13);
      }
      }
   }

   public ShortListHudElement(String var1) {
      long var2 = c ^ 9000069470849L;
      String var4 = var1;
      ShortListHudElement var5 = this;
      var5./* $VF: Unable to resugar constructor */<init>(var4);
      String var10004 = p<"t">(b<"o">(29354, 8150086528121563691L ^ var2), -1170856138798515744L, var2);
      boolean var10008 = true;
      int var10007 = d<"c">(19341, 6003046274387729966L ^ var2);
      int var10009 = 1;
      var10009 = d<"c">(28556, 4266632855965956654L ^ var2);
      boolean var10011 = true;
      ColorSetting var10001 = p<"g">(
         new 1(var5, var10004, new Color(var10009, var10007, var10009)),
         (BooleanSupplier)() -> {
            // $VF: Couldn't be decompiled
            // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
            // java.lang.RuntimeException: parsing failure!
            //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
            //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
            //
            // Bytecode:
            // 00: getstatic org/rusherhack/client/api/feature/hud/ShortListHudElement.c J
            // 03: ldc2_w 32146195355930
            // 06: lxor
            // 07: lstore 0
            // 08: ldc2_w 7802216049766874658
            // 0b: lload 0
            // 0c: invokedynamic t (JJ)[I bsm=org/rusherhack/client/api/feature/hud/ShortListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
            // 11: astore 2
            // 12: ldc2_w 7800778133977640770
            // 15: lload 0
            // 16: invokedynamic t (JJ)Lorg/rusherhack/client/api/system/IHudManager; bsm=org/rusherhack/client/api/feature/hud/ShortListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
            // 1b: ldc2_w 7801871148501984529
            // 1e: lload 0
            // 1f: invokedynamic g (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/feature/hud/ShortListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
            // 24: aload 2
            // 25: ifnonnull 4d
            // 28: ifne 49
            // 2b: goto 38
            // 2e: ldc2_w 7800650011446064776
            // 31: lload 0
            // 32: invokedynamic t (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/api/feature/hud/ShortListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
            // 37: athrow
            // 38: bipush 2
            // 39: bipush 3
            // 3a: ixor
            // 3b: dup
            // 3c: dup
            // 3d: pop2
            // 3e: ireturn
            // 3f: ldc2_w 7800650011446064776
            // 42: lload 0
            // 43: invokedynamic t (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/api/feature/hud/ShortListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
            // 48: athrow
            // 49: bipush 0
            // 4a: bipush 1
            // 4b: dup
            // 4c: pop2
            // 4d: ireturn
            // try (8 -> 17): 18 java/lang/MatchException
            // try (16 -> 29): 29 java/lang/MatchException
         },
         -1163177066813168867L,
         var2
      );
      int var10002 = 5 >> 3;
      boolean var9 = true;
      var5.Ȑ = p<"g">(var10001, (var10002 != 0), -1163070833745064517L, var2);
      var5.axis = new EnumSetting(p<"t">(b<"o">(11441, 715542284434125875L ^ var2), -1170465528322532677L, var2), p<"L">(-1170743193790799074L, var2));
      int var10003 = 1;
      Setting[] var6 = new Setting[2];
      var10003 = true;
      var10003 = 3 & 4;
      int var10005 = 1;
      var6[var10003] = p<"G">(var5, -1170897876475872856L, var2);
      var10005 = 3 >> 1;
      var6[3 >> 1] = p<"G">(var5, -1162705864703838917L, var2);
      p<"g">(var5, var6, -1162450759159337613L, var2);
   }

   private static MatchException a(MatchException var0) {
      return var0;
   }

   private static String d(byte[] var0) {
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

   private static String b(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 30547;
      if (m[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])n.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               n.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/api/feature/hud/ShortListHudElement", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)(var1 >>> 56);

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = f[var5].getBytes("ISO-8859-1");
         m[var5] = d(((Cipher)var4[0]).doFinal(var9));
      }

      return m[var5];
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = b(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/api/feature/hud/ShortListHudElement" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 31346;
      if (s[var3] == null) {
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
         long var5 = r[var3];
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
         Object[] var9 = (Object[])t.get(var8);

         int var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               t.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = (int)var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("org/rusherhack/client/api/feature/hud/ShortListHudElement", var14);
         }

         int var15 = (((Object[])var10)[4] & 0xFF) << 24
            | (((Object[])var10)[5] & 0xFF) << 16
            | (((Object[])var10)[6] & 0xFF) << 8
            | ((Object[])var10)[7] & 0xFF;
         s[var3] = var15;
      }

      return s[var3];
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
         throw new RuntimeException("org/rusherhack/client/api/feature/hud/ShortListHudElement" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int O(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (I[var4] != null) {
         return var4;
      }

      Object var5 = H[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      int var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 36;
         case 1 -> 17;
         case 2 -> 35;
         case 3 -> 42;
         case 4 -> 14;
         case 5 -> 13;
         case 6 -> 44;
         case 7 -> 60;
         case 8 -> 6;
         case 9 -> 23;
         case 10 -> 43;
         case 11 -> 5;
         case 12 -> 30;
         case 13 -> 53;
         case 14 -> 55;
         case 15 -> 48;
         case 16 -> 16;
         case 17 -> 50;
         case 18 -> 7;
         case 19 -> 63;
         case 20 -> 41;
         case 21 -> 2;
         case 22 -> 12;
         case 23 -> 1;
         case 24 -> 61;
         case 25 -> 18;
         case 26 -> 47;
         case 27 -> 45;
         case 28 -> 10;
         case 29 -> 34;
         case 30 -> 39;
         case 31 -> 38;
         case 32 -> 32;
         case 33 -> 59;
         case 34 -> 11;
         case 35 -> 49;
         case 36 -> 3;
         case 37 -> 27;
         case 38 -> 51;
         case 39 -> 22;
         case 40 -> 29;
         case 41 -> 28;
         case 42 -> 21;
         case 43 -> 37;
         case 44 -> 9;
         case 45 -> 19;
         case 46 -> 0;
         case 47 -> 46;
         case 48 -> 54;
         case 49 -> 4;
         case 50 -> 40;
         case 51 -> 20;
         case 52 -> 52;
         case 53 -> 57;
         case 54 -> 24;
         case 55 -> 58;
         case 56 -> 62;
         case 57 -> 15;
         case 58 -> 56;
         case 59 -> 31;
         case 60 -> 26;
         case 61 -> 25;
         case 62 -> 33;
         default -> 8;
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

      I[var4] = new String(var13);
      return var4;
   }

   private static void k() {
      H[0] = "M{-\u000b\u0005\u0016Qa/W\u001f\u0002AbdF\u001b\nGg>\u000b\u0016\u0013K',@\u0016\u0017W{/\u000b\u001f\u0016F'\u0019M\u0018\u0011VE#V\u0003+Wm\u000fI\u0012\u000eGg>";
      H[1] = double.class;
      I[1] = "java/lang/Double";
      H[2] = "O\u0005n\u0005dHS\u001flY~\\C\u001c'HzTE\u0019}\u0005wMIYoNwIU\u0005l\u0005~HDYA^rxL\u0012dNxI";
      H[3] = "i\u0006\u0000e\rru\u001c\u00029\u0017fe\u001fI(\u0013nc\u001a\u0013e\u001ewoZ\u0015.\u0011cc\u0006I-\u0010irZ.\r\u0010ir&\u0002%\u001bbt\u0011\u0015";
      H[4] = "C#'|\u001ddH,63~i]!9XKkL2%t\\f";
      H[5] = " g\u000eq\u0002\u0010 g\u0019-\u000e\u001f:,\u00193\u000e\n=]In_";
      H[6] = "\u0001\u0017\u0013I4\u0011\u0001\u0017\u0004\u00158\u001e\u001b\\\u0004\u000b8\u000b\u001c-PSo";
      H[7] = "iD";
      H[8] = "\u00135-\u0013iU\u00135:OeZ\t~:QeO\u000e\u000fo\u000e<";
      H[9] = "\u0004\u0000_\tLd\u0018\u001a]UVp\b\u0019\u0016DRx\u000e\u001cL\t_a\u0002\\\u007fKQs\n\u001eK";
      H[10] = "2\u0012Q+D).\bSw^=>\u000b\u0018fZ58\u000eB+W,4NE`B(4\u000eQ+u31\u000fDVS()\tXb";
      H[11] = "uK64>\u0012h^n\u0016\u007f\u001fpX";
      H[12] = "(o}I%?4u\u007f\u0015?+$v4\u0004;#\"snI6:.3h\u00029.\"o4.\u0005/)y\u007f\u00156(+x(#";
      H[13] = "HJ\u0005>^\u0000TP\u0007bD\u0014DSLs@\u001cBV\u0016>M\u0005N\u0016\u0010uB\u0011BJLY~\u0010I\\\u0007bI\u0007\u0015|";
      H[14] = "Z1f\u00055@l\u0014f\u0005\"\u001c`\u001b|N\"\u0002`\u000e{?s[7L3";
      H[15] = "1eM\u001f9\n-\u007fOC#\u001e=|\u0004R$\r;9YT?\u000b7yM\u001f\u0018\u001a*cC_,";
      H[16] = "U;IxyD^4X7\u0018JU?\\m";
      H[17] = "4o\u007fh494oh486.$h*8#)U9soa";
      H[18] = "##@!~s(,Qn\u0003k;+X'";
      H[19] = "BOI\\|>I@X\u0013\u001f3\\F";
      H[20] = "NqIs3fNq^/?iT:^1?|SK\bok?";
      H[21] = "H^\u0017'S}TD\u0015{IiDG^jNzB\u0002\u0003lU|NB\u0017'dfRA#lU|NB\u0017";
      H[22] = "LO>\u0006~\"PU<Zd6@VwK`>FS-\u0006m'J\u0013?Mm#VO<\u0006d\"G\u0013\u0011]h\u0012OX4Mb#\u0007|5Ak9NX7\\";
      H[23] = int.class;
      I[23] = "java/lang/Integer";
      H[24] = "x6/'{\u0002d,-{a\u0016t/fje\u001er*<'h\u0007~j.lh\u0003b6-'a\u0002sj\u001baf\u0005c\b!z}?b \rel\u001ar*<-;";
      H[25] = "&|";
      H[26] = "\u001bxD\n\\6\u0007bFVF\"\u0017a\rGB*\u0011dW\nO3\u001d$EAO7\u0001xF\nF6\u0010$pLA1\u0000FJWZ\u000b\u0001nfHK.\u0011dW\u0000z&\f~b\\G0";
      H[27] = "?x$n,2?x32 =%33, (\"Besuc";
      H[28] = "z\u001cX\r\u0006ef\u0006ZQ\u001cqv\u0005\u0011@\u0018yp\u0000K\r\u0015`|@mV\u0007xp\u001cwB\u0017{T>v";
      H[29] = "x5 \u0007N\u0010d/\"[T\u0004t,iJP\fr)3\u0007]\u0015~i4PO\u0011r*i`t\u0010s\n&G]\u0002r5";
      H[30] = boolean.class;
      I[30] = "java/lang/Boolean";
      H[31] = "\t\"U\u0016Yw\u00158WJCc\u0005;\u001c[Gk\u0003>F\u0016Bo\u0016<\u001cJNl\u00025@\u0016Ɇ";
      H[32] = "\u0016\u0019+\u0012@\u0013 <+\u0012WO,31YWQ,&6(\u0006\b{d~";
      H[33] = "-\nD\u00073Z3\u0002^H{Z)\bF\u000frAi)]\tqJ&\u0005a\u0013m_+\u0002W\u0014";
      H[34] = "Ou\u0006\u0015o\u0013So\u0004Iu\u0007ClOXr\u0014E)\u0014Ot\nS)2Oo\u000fN`4Ot\nS";
      H[35] = "x\u000fQ$4\u001bd\u0015Sx.\u000ft\u0016\u0018i)\u001crSPo'\u001ab\u000fS$\u000f(r\u001cB\u007f4\u000bT\u0012Xl/\tb\u000fWh*\u000b";
      H[36] = "j08+uOC\t$1w\u0013Y\u001d42<\u0002^\u000e2wa\u0004E\b>7uOb\u0019#-{\u000fVG";
      H[37] = void.class;
      I[37] = "java/lang/Void";
      H[38] = "\u0014\u001av@\f\fH\u0013m\u000fe[F_TY\u0001IF#5L\u0000K\u0011AmK\u0002\u000b+";
      H[39] = "yS!%\t?2\u0012z`ml$V\u001au\u000bo$P-bm2-D\"wU~tE\u007f\u0018";
      H[40] = "+\u0001M%;pg\u000e.<\u0003*lB\u001f)8!?\u0000\u0016U8+hMRn3x*D.";
      H[41] = "\u0011Riz\u00029]]\nĩ:=\u000eHpe\u000bi\r\u0011`";
      H[42] = "&\u0006<p95u\u001b+/[1)\n\u000677\u001b-\u0010/%6$D\u0015+) ?*\u001a9:a^";
      H[43] = "\u0014E\u001946qG\t\u0006>\u0007nI\u0015\u001c P9\u0017BDL;{U\u001dB#n|Q@";
      H[44] = "-e\u0013[\u001f\u0003t}\u001a\u0006s\t)~<\r\u0017\u001b)\u0002\b\u0006\u0001W%`\u0005Z\u001f\u0018D";
      H[45] = "\u0005~1sv[IqRH\t\u007f=J\u0005X\u0003b1Y\u001b_\t`/H\u0015F\u0016}>N\u0014_NQDx.`1_\u001a2*";
      H[46] = "\u0004qY\u0004 XXxBKI\u001bV4l\u00101\u0000R\u0001A\u0010.\u001fV$%\u0010yZ@yA\u0011t_WH\u001aM5\u0010RpFD._;";
      H[47] = "_Sg\u0004\u001e\u0003\u0003Z|Kw@\r\u0016E\u0015\fZ\n\u000b\u007f\u0015\u000bJ`\fv\t\u0019A\u0005\r\u007f\u001dN;_Sg\u0004\u001e\u0003\u0003Z|Kw";
      H[48] = "hs\u0003N Y#'\u0006\u001b\u001d[?4;^gU4'?CqH2H\f\u0019eZ+1]AwVRq\tCg]?r\u001fXy4";
      H[49] = "a\r\u001b\\\u0007%%\n\u001fOvĔX\u0015\b\f\u001a3>\u000e\tXGK";
      H[50] = "\u007fV@Kk\u0003}O\u0014\bP\u0016z^/N9\u0012iGBM/\tw.\u0016\u001e1\tzC\u0015\b*\u0017\u0013\u0017F\u0016*\u001a~\u0014P\r4s";
      H[51] = "S8yqk\u000b\u0000tf{Z\u0014\u000eh|e\rCQ5'\tg\u0005Ui&1:\u0002\u0011`";
      H[52] = " |L4\"A.\"\u00060A[&<W/-iq\u007f\tvx>&~H7+\u0005+,Y6A";
      H[53] = "F7TM\u0004\u0003\n87TL\u0003@JY\u0001NS^uNF\\\\";
      H[54] = "IN\u007f3}MG\u001057\u001eWO\u000ed(re\u001eI8p&2NI|!gK\u001f\u0011n-\u001e_\u001c\r{%%RN\u001czO";
      H[55] = "#%wHxoo*\u0014Ť@779nQ-4!\"p";
      H[56] = "#\u0001\u001909<g\u0006\u001d#H=w\u0005?5)=|\u001c\u001b74RtH\u0012ku/xD\b;H";
      H[57] = "j?Zeg\u001fp.\u001eq[\u0003`0@`'\u0014w\u0004Lg'\u0018k0Z\u001b#E\u007fd_z5A}5!c$\u0005sfJx?\u00061_";
      H[58] = "KERO\u001fXDWA\u000e~WStQY\u001b[cOUS\u0004mYNZY\u00126L\u0018\u000bOORM\u0015\u000eX~";
      H[59] = "JO>\u0000\u00053\u000eH:\u0013t2\u001eK\u001d\u0000\u000f%\u0017^ '\u001d8\u001e7=Z\f3\nNl\u0002\u001e?s";
      H[60] = "\u001bNm4k\u0016\u0017BwdV\f\u000f\u0013hh?\u000fu\u0010`jn\u0007N\u0012ce3k";
      H[61] = "\t+^\u0018\f\u001cE$=\u0007Y\u0001?1X\u0010S\u001b\u00190A\u00134\u0018\u00161G\u0007\u0005L\u0015hWh";
      H[62] = "\u0011]6nwc]RUѻO;\u0005A/w\"8\u0013Z1";
      H[63] = "a:8\u0010L\u000b%=<\u0003=\n5>\u0019\u0016[\u0019\u0002/1\u001dP\u001f58WK\u0006\u00064\u007f:\u0000R\u0003aB";
      H[64] = "9\n#\t2ffK M\tȨ]\u0019`\fgt$H8\u001ek\r1N#\u001apt`\u00161\u0016\t";
      H[65] = "FHX*,\u0001\nG;ɂ\u0014_\u0002IK3,\u0003\u000bR\u0004";
      H[66] = "ZWe\t\u000f\f\u0002PgI5\u0001\bWZ9\u007fn\nBdNYU\bAk\u00135";
      H[67] = "\f/\u0019 6\fR.T2\rbm.\u000b+t\tSp\nff";
      H[68] = "{4,O\u0019|vf=Ns\"{v3W\u001f\u0010/2c\rIG}6(L\u00108shbHs*(u,ZH'zd-0";
      H[69] = "\u001fq\u001d\u000f\u0001&\u0007>\u001a\u00061m$1\u0001\u0015Z!:'\u0018EV;\u0010b\u001a\u0014J!\u00124\u0000\u0000Z\"S%\u0004\b\\'\u0003b\t\u0011Pm\u0011#\t\u0015L;\u0012b\u0000\u0014]m?3\f$U,\u001a#\u0006\u0015\u001d\b\u001b/\u000f\u000fT,\u00192`\tMp\u00136\u0006\u0012L$N";
      H[70] = "\u001fkh (/Sd\u000b?}2=wg,pN[\u007fj*y#Xiq4\u0010";
      H[71] = "/\u0013i\u000f;,#Zl\u0016JgHG8\u0014$21\u0016`\u0006(K$\u0010{\u000232uHi\u000eJ";
      H[72] = "bY\fJU<<XAXneyU\u001fU\u0007f\u0003V\u0017WVn8T\u0014X\u000b\u0002";
      H[73] = "\rq%\u000fe\u0000F% ZX\u0001M#98$\u0017V,)c:RE47_<U\u00073FZ1\fM#+Y'\u0017SJ\u007f\n9\u0017^'|\u001c\"\t7%/\u0007`\u0001\f',\b=m\u000e#'\u00191\u0000\r5<\u0007X";
      H[74] = "J\u007f\"\u001c\u001b\u0014\u0001+'I&\u0016\u001d8\u000f\u0017@\u00050) \u001fF\u0005p}(\u0011\\\u0010\u001d~>\nBy";
      H[75] = "R\u001dsQ+e\u0007\u0017{V\u0013l\u0007q(\u0014rq]\u0000{Xm{";
      H[76] = "|LSE\u0019\u000er\u0012\u0019Az\u001ez\fsE\u0000\u0010q\u001f(UA\ty\tQ\u0004\u0019\u001bup";
   }

   private static Class P(long var0, long var2) {
      Class var5 = null;
      int var4 = O(var0, var2);
      Object var6 = H[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(I[var4]);
            H[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field u(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field v(Class var0, String var1, Class var2) {
      Field var3 = u(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = v(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field Q(long var0, long var2) {
      int var4 = O(var0, var2);
      Object var5 = H[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      }

      String var6 = I[var4];
      int var7 = var6.indexOf(8);
      Class var8 = P(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = P(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = u(var12, var10, var11);
         if (var13 != null) {
            H[var4] = var13;
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = v(var14[var15], var10, var11);
               if (var13 != null) {
                  H[var4] = var13;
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
            var12 = P(1173524069810515L, 0L);
         }
      }
   }

   private static Method u(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method v(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = u(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = v(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method R(long var0, long var2) {
      int var4 = O(var0, var2);
      Object var5 = H[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      }

      String var6 = I[var4];
      int var7 = var6.indexOf(8);
      Class var8 = P(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = P(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = u(var23, var10, var15, var13, var14);
         if (var26 != null) {
            H[var4] = var26;
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = P(1173524069810515L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = v(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  H[var4] = var19;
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
            var23 = P(1173524069810515L, 0L);
         }
      }
   }

   private static MethodHandle k(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      int var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 71 && var8 != 107 && var8 != 76 && var8 != 77) {
            var11 = R(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 103) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 116) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = Q(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 71) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 107) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 76) {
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

   private static Object k(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = k(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite p(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("k".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/api/feature/hud/ShortListHudElement" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
