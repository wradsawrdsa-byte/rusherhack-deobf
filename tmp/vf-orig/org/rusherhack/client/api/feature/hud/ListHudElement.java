package org.rusherhack.client.api.feature.hud;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.api.feature.hud.ListHudElement.ColorMode;
import org.rusherhack.client.api.feature.hud.ListHudElement.ListItem;
import org.rusherhack.client.api.feature.hud.ListHudElement.SortingMode;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.impl.yd;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.local.LocalAccess;

public abstract class ListHudElement extends HudElement {
   public final ColorSetting color;
   public final EnumSetting<ColorMode> colorMode;
   private double ԝ;
   private List<String> ʡ;
   public List<ListItem> members;
   public final BooleanSetting animations;
   private int Ī;
   private double ĵ;
   private final boolean Ë;
   public final EnumSetting<SortingMode> sortMode;
   private static int[] Հ;
   private static final long c = yd.a(-3284124705691384446L, -1130531819533187170L, MethodHandles.lookup().lookupClass()).a(55428957373978L);
   private static final String[] g;
   private static final String[] m;
   private static final Map n = new HashMap(13);
   private static final long[] r;
   private static final Integer[] s;
   private static final Map t;
   private static final Object[] H = new Object[131];
   private static final String[] I = new String[131];

   public double getHeight() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/feature/hud/ListHudElement.c J
      // 03: ldc2_w 22818693368708
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -4513777559422377809
      // 0b: lload 1
      // 0c: invokedynamic L (JJ)[I bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: ldc2_w -4519235570823900139
      // 16: lload 1
      // 17: invokedynamic º (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c: aload 3
      // 1d: ifnonnull b3
      // 20: dconst_0
      // 21: dcmpg
      // 22: ifgt a9
      // 25: goto 32
      // 28: ldc2_w -4520638568871076974
      // 2b: lload 1
      // 2c: invokedynamic L (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31: athrow
      // 32: ldc2_w -4506644902382857783
      // 35: lload 1
      // 36: invokedynamic g (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b: aload 3
      // 3c: ifnonnull 7b
      // 3f: goto 4c
      // 42: ldc2_w -4520638568871076974
      // 45: lload 1
      // 46: invokedynamic L (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: athrow
      // 4c: ldc2_w -4518155735632377242
      // 4f: lload 1
      // 50: invokedynamic º (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: ifnull 87
      // 58: goto 65
      // 5b: ldc2_w -4520638568871076974
      // 5e: lload 1
      // 5f: invokedynamic L (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: athrow
      // 65: ldc2_w -4506644902382857783
      // 68: lload 1
      // 69: invokedynamic g (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e: goto 7b
      // 71: ldc2_w -4520638568871076974
      // 74: lload 1
      // 75: invokedynamic L (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a: athrow
      // 7b: ldc2_w -4514078080897627199
      // 7e: lload 1
      // 7f: invokedynamic º (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84: ifnonnull a9
      // 87: aload 0
      // 88: ldc2_w -4519677166129128445
      // 8b: lload 1
      // 8c: invokedynamic Î (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/font/IFontRenderer; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 91: ldc2_w -4506580267367525435
      // 94: lload 1
      // 95: invokedynamic Î (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9a: ldc2_w 2.0
      // 9d: dadd
      // 9e: dreturn
      // 9f: ldc2_w -4520638568871076974
      // a2: lload 1
      // a3: invokedynamic L (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a8: athrow
      // a9: aload 0
      // aa: ldc2_w -4519235570823900139
      // ad: lload 1
      // ae: invokedynamic º (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b3: dreturn
      // try (8 -> 17): 18 java/lang/MatchException
      // try (14 -> 27): 28 java/lang/MatchException
      // try (22 -> 36): 37 java/lang/MatchException
      // try (32 -> 44): 45 java/lang/MatchException
      // try (49 -> 63): 63 java/lang/MatchException
   }

   public void setMax(int var1) {
      long var2 = c ^ 30353407587265L;
      int var4 = var1;
      ListHudElement var5 = this;
      p<"Á">(var5, var4, -5113297263059817936L, var2);
   }

   public void tick() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/api/feature/hud/ListHudElement.c J
      // 003: ldc2_w 92944571042358
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w 65750182155198749
      // 00b: lload 1
      // 00c: invokedynamic L (JJ)[I bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 3
      // 012: aload 0
      // 013: astore 4
      // 015: aload 4
      // 017: ldc2_w 65846164974936900
      // 01a: lload 1
      // 01b: invokedynamic º (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 020: ldc2_w 69783547130130414
      // 023: lload 1
      // 024: invokedynamic Î (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 029: dup
      // 02a: astore 0
      // 02b: ldc2_w 71098488741821760
      // 02e: lload 1
      // 02f: invokedynamic Î (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 034: ifeq 055
      // 037: aload 0
      // 038: ldc2_w 71253913418419452
      // 03b: lload 1
      // 03c: invokedynamic Î (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 041: checkcast org/rusherhack/client/api/feature/hud/ListHudElement$ListItem
      // 044: astore 5
      // 046: aload 0
      // 047: aload 5
      // 049: ldc2_w 67577661776181988
      // 04c: lload 1
      // 04d: invokedynamic Î (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 052: goto 02b
      // 055: aload 4
      // 057: ldc2_w 65846164974936900
      // 05a: lload 1
      // 05b: invokedynamic º (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 060: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, org/rusherhack/client/api/feature/hud/ListHudElement$ListItem.Ҋ ()Z, (Lorg/rusherhack/client/api/feature/hud/ListHudElement$ListItem;)Z ]
      // 065: ldc2_w 68491799357896063
      // 068: lload 1
      // 069: invokedynamic Î (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06e: bipush 3
      // 06f: bipush 3
      // 070: ixor
      // 071: bipush 1
      // 072: dup
      // 073: pop2
      // 074: istore 0
      // 075: pop
      // 076: iload 0
      // 077: aload 4
      // 079: ldc2_w 65846164974936900
      // 07c: lload 1
      // 07d: invokedynamic º (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: ldc2_w 65620940958283173
      // 085: lload 1
      // 086: invokedynamic Î (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: if_icmpge 0e8
      // 08e: iload 0
      // 08f: aload 3
      // 090: ifnonnull 0e5
      // 093: goto 0a0
      // 096: ldc2_w 67896376129395232
      // 099: lload 1
      // 09a: invokedynamic L (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09f: athrow
      // 0a0: aload 4
      // 0a2: ldc2_w 71675137407062983
      // 0a5: lload 1
      // 0a6: invokedynamic º (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: if_icmple 0e1
      // 0ae: goto 0bb
      // 0b1: ldc2_w 67896376129395232
      // 0b4: lload 1
      // 0b5: invokedynamic L (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba: athrow
      // 0bb: aload 4
      // 0bd: ldc2_w 65846164974936900
      // 0c0: lload 1
      // 0c1: invokedynamic º (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6: iload 0
      // 0c7: iinc 0 -1
      // 0ca: ldc2_w 65413393210238995
      // 0cd: lload 1
      // 0ce: invokedynamic Î (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: pop
      // 0d4: goto 0e1
      // 0d7: ldc2_w 67896376129395232
      // 0da: lload 1
      // 0db: invokedynamic L (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e0: athrow
      // 0e1: iinc 0 1
      // 0e4: iload 0
      // 0e5: goto 077
      // 0e8: new java/util/ArrayList
      // 0eb: dup
      // 0ec: invokespecial java/util/ArrayList.<init> ()V
      // 0ef: astore 0
      // 0f0: aload 4
      // 0f2: ldc2_w 65846164974936900
      // 0f5: lload 1
      // 0f6: invokedynamic º (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb: ldc2_w 69783547130130414
      // 0fe: lload 1
      // 0ff: invokedynamic Î (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: dup
      // 105: astore 5
      // 107: ldc2_w 71098488741821760
      // 10a: lload 1
      // 10b: invokedynamic Î (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 110: ifeq 155
      // 113: aload 5
      // 115: ldc2_w 71253913418419452
      // 118: lload 1
      // 119: invokedynamic Î (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11e: checkcast org/rusherhack/client/api/feature/hud/ListHudElement$ListItem
      // 121: astore 6
      // 123: aload 3
      // 124: ifnonnull 1c1
      // 127: aload 5
      // 129: aload 0
      // 12a: aload 6
      // 12c: ldc2_w 68441808761457180
      // 12f: lload 1
      // 130: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_2561; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 135: ldc2_w 68060618416968488
      // 138: lload 1
      // 139: invokedynamic Î (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13e: ldc2_w 66328264254227835
      // 141: lload 1
      // 142: invokedynamic Î (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 147: pop
      // 148: goto 107
      // 14b: ldc2_w 67896376129395232
      // 14e: lload 1
      // 14f: invokedynamic L (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 154: athrow
      // 155: aload 0
      // 156: aload 4
      // 158: ldc2_w 69621635790143806
      // 15b: lload 1
      // 15c: invokedynamic º (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 161: ldc2_w 66426801259193420
      // 164: lload 1
      // 165: invokedynamic Î (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16a: aload 3
      // 16b: ifnonnull 1b2
      // 16e: ifne 1c1
      // 171: goto 17e
      // 174: ldc2_w 67896376129395232
      // 177: lload 1
      // 178: invokedynamic L (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17d: athrow
      // 17e: aload 4
      // 180: dup
      // 181: aload 0
      // 182: ldc2_w 69621635790143806
      // 185: lload 1
      // 186: invokedynamic Á (Ljava/lang/Object;Ljava/util/List;JJ)V bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18b: aload 3
      // 18c: ifnonnull 1b8
      // 18f: goto 19c
      // 192: ldc2_w 67896376129395232
      // 195: lload 1
      // 196: invokedynamic L (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19b: athrow
      // 19c: ldc2_w 70631005366865484
      // 19f: lload 1
      // 1a0: invokedynamic Î (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a5: goto 1b2
      // 1a8: ldc2_w 67896376129395232
      // 1ab: lload 1
      // 1ac: invokedynamic L (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b1: athrow
      // 1b2: ifne 1b6
      // 1b5: return
      // 1b6: aload 4
      // 1b8: ldc2_w 71616996407331215
      // 1bb: lload 1
      // 1bc: invokedynamic Î (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c1: return
      // try (52 -> 63): 64 java/lang/MatchException
      // try (60 -> 73): 74 java/lang/MatchException
      // try (68 -> 88): 89 java/lang/MatchException
      // try (119 -> 135): 135 java/lang/MatchException
      // try (139 -> 150): 151 java/lang/MatchException
      // try (149 -> 163): 164 java/lang/MatchException
      // try (155 -> 171): 172 java/lang/MatchException
   }

   public ListHudElement(String var1) {
      String var2 = var1;
      ListHudElement var3 = this;
      int var10004 = 4 ^ 5;
      var3./* $VF: Unable to resugar constructor */<init>(var2, true ^ true);
   }

   public List<ListItem> getMembers() {
      long var1 = c ^ 41737042590117L;
      return p<"º">(this, -902233123912429353L, var1);
   }

   public void renderContent(RenderContext param1, double param2, double param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/api/feature/hud/ListHudElement.c J
      // 003: ldc2_w 135171279727937
      // 006: lxor
      // 007: lstore 6
      // 009: ldc2_w -6368449373013047702
      // 00c: lload 6
      // 00e: invokedynamic L (JJ)[I bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: astore 8
      // 015: aload 0
      // 016: aload 1
      // 017: astore 0
      // 018: astore 1
      // 019: aload 1
      // 01a: aload 8
      // 01c: ifnonnull 179
      // 01f: ldc2_w -6368440872238873549
      // 022: lload 6
      // 024: invokedynamic º (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 029: ldc2_w -6374001387875875219
      // 02c: lload 6
      // 02e: invokedynamic Î (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 033: ifeq 178
      // 036: goto 044
      // 039: ldc2_w -6375380611619472041
      // 03c: lload 6
      // 03e: invokedynamic L (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 043: athrow
      // 044: ldc2_w -6363515465424865524
      // 047: lload 6
      // 049: invokedynamic g (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e: ldc2_w -6373635913864595534
      // 051: lload 6
      // 053: invokedynamic º (Ljava/lang/Object;JJ)Lnet/minecraft/class_437; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 058: aload 8
      // 05a: ifnonnull 09e
      // 05d: goto 06b
      // 060: ldc2_w -6375380611619472041
      // 063: lload 6
      // 065: invokedynamic L (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06a: athrow
      // 06b: ifnull 16b
      // 06e: goto 07c
      // 071: ldc2_w -6375380611619472041
      // 074: lload 6
      // 076: invokedynamic L (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07b: athrow
      // 07c: ldc2_w -6363515465424865524
      // 07f: lload 6
      // 081: invokedynamic g (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 086: ldc2_w -6373635913864595534
      // 089: lload 6
      // 08b: invokedynamic º (Ljava/lang/Object;JJ)Lnet/minecraft/class_437; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 090: goto 09e
      // 093: ldc2_w -6375380611619472041
      // 096: lload 6
      // 098: invokedynamic L (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: athrow
      // 09e: ldc2_w -6376781292531611329
      // 0a1: lload 6
      // 0a3: invokedynamic L (JJ)Lorg/rusherhack/client/api/ui/theme/IThemeManager; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: ldc2_w -6368715144098137048
      // 0ab: lload 6
      // 0ad: invokedynamic Î (Ljava/lang/Object;JJ)Lnet/minecraft/class_437; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b2: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 0b5: ifeq 16b
      // 0b8: sipush 19925
      // 0bb: ldc2_w 4054589145943957454
      // 0be: lload 6
      // 0c0: lxor
      // 0c1: invokedynamic z (IJ)Ljava/lang/String; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6: ldc2_w -6376303973176147129
      // 0c9: lload 6
      // 0cb: invokedynamic L (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d0: pop
      // 0d1: aload 1
      // 0d2: ldc2_w -6376094727159301434
      // 0d5: lload 6
      // 0d7: invokedynamic Î (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/font/IFontRenderer; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: dup
      // 0dd: dup_x1
      // 0de: sipush 3751
      // 0e1: ldc2_w 8987657426002484408
      // 0e4: lload 6
      // 0e6: lxor
      // 0e7: invokedynamic z (IJ)Ljava/lang/String; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: ldc2_w -6376357418291006925
      // 0ef: lload 6
      // 0f1: invokedynamic L (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f6: ldc2_w -6368531241372473731
      // 0f9: lload 6
      // 0fb: invokedynamic Î (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: ldc2_w 2.0
      // 103: dadd
      // 104: dstore 9
      // 106: ldc2_w -6363578373758356224
      // 109: lload 6
      // 10b: invokedynamic Î (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 110: ldc2_w 2.0
      // 113: dadd
      // 114: dstore 11
      // 116: sipush 22335
      // 119: ldc2_w 3399328495236859175
      // 11c: lload 6
      // 11e: lxor
      // 11f: invokedynamic z (IJ)Ljava/lang/String; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 124: ldc2_w -6376303973176147129
      // 127: lload 6
      // 129: invokedynamic L (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12e: dconst_1
      // 12f: dup2
      // 130: aload 1
      // 131: ldc2_w -6373076762848494138
      // 134: lload 6
      // 136: invokedynamic º (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/setting/ColorSetting; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13b: ldc2_w -6368362069147870939
      // 13e: lload 6
      // 140: invokedynamic Î (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 145: ldc2_w -6376431457929057462
      // 148: lload 6
      // 14a: invokedynamic Î (Ljava/lang/Object;Ljava/lang/Object;DDIJJ)D bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14f: dload 11
      // 151: aload 1
      // 152: dup_x2
      // 153: dload 9
      // 155: ldc2_w -6372691335505332833
      // 158: lload 6
      // 15a: invokedynamic Á (Ljava/lang/Object;DJJ)V bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15f: ldc2_w -6373406003891064112
      // 162: lload 6
      // 164: invokedynamic Á (Ljava/lang/Object;DJJ)V bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 169: pop2
      // 16a: return
      // 16b: aload 1
      // 16c: dconst_0
      // 16d: ldc2_w -6373406003891064112
      // 170: lload 6
      // 172: invokedynamic Á (Ljava/lang/Object;DJJ)V bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 177: return
      // 178: aload 1
      // 179: aload 0
      // 17a: ldc2_w -6376598004849746379
      // 17d: lload 6
      // 17f: invokedynamic Î (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 184: return
      // try (12 -> 22): 23 java/lang/MatchException
      // try (15 -> 35): 36 java/lang/MatchException
      // try (27 -> 41): 42 java/lang/MatchException
      // try (40 -> 52): 53 java/lang/MatchException
   }

   public ListHudElement(String param1, boolean param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/api/feature/hud/ListHudElement.c J
      // 003: ldc2_w 107817195001827
      // 006: lxor
      // 007: lstore 3
      // 008: aload 0
      // 009: iload 2
      // 00a: istore 0
      // 00b: astore 2
      // 00c: sipush 328
      // 00f: ldc2_w 1890818297933013464
      // 012: lload 3
      // 013: lxor
      // 014: invokedynamic q (IJ)I bsm=org/rusherhack/client/api/feature/hud/ListHudElement.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 019: aload 2
      // 01a: dup_x1
      // 01b: dup_x2
      // 01c: aload 2
      // 01d: aload 1
      // 01e: invokespecial org/rusherhack/client/api/feature/hud/HudElement.<init> (Ljava/lang/String;)V
      // 021: new java/util/ArrayList
      // 024: aload 2
      // 025: dup_x1
      // 026: dup
      // 027: pop2
      // 028: dup
      // 029: invokespecial java/util/ArrayList.<init> ()V
      // 02c: ldc2_w -2512324673420927765
      // 02f: lload 3
      // 030: invokedynamic Á (Ljava/lang/Object;Ljava/util/List;JJ)V bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 035: new java/util/ArrayList
      // 038: aload 2
      // 039: dup
      // 03a: pop2
      // 03b: dup
      // 03c: invokespecial java/util/ArrayList.<init> ()V
      // 03f: ldc2_w -2504889542585549167
      // 042: lload 3
      // 043: invokedynamic Á (Ljava/lang/Object;Ljava/util/List;JJ)V bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 048: ldc2_w -2509751086510780910
      // 04b: lload 3
      // 04c: invokedynamic Á (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 051: new org/rusherhack/client/api/feature/hud/ListHudElement$1
      // 054: aload 2
      // 055: dup
      // 056: pop2
      // 057: dup
      // 058: aload 2
      // 059: sipush 23417
      // 05c: ldc2_w 8730797504700167111
      // 05f: lload 3
      // 060: lxor
      // 061: invokedynamic z (IJ)Ljava/lang/String; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 066: ldc2_w -2512786838961522203
      // 069: lload 3
      // 06a: invokedynamic L (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f: new java/awt/Color
      // 072: dup
      // 073: bipush 3
      // 074: bipush 4
      // 075: iand
      // 076: bipush 1
      // 077: dup
      // 078: pop2
      // 079: sipush 13126
      // 07c: ldc2_w 958422603004154837
      // 07f: lload 3
      // 080: lxor
      // 081: invokedynamic q (IJ)I bsm=org/rusherhack/client/api/feature/hud/ListHudElement.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 086: bipush 1
      // 087: dup
      // 088: pop2
      // 089: sipush 25876
      // 08c: ldc2_w 2531489391933801862
      // 08f: lload 3
      // 090: lxor
      // 091: invokedynamic q (IJ)I bsm=org/rusherhack/client/api/feature/hud/ListHudElement.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: bipush 1
      // 097: dup
      // 098: pop2
      // 099: invokespecial java/awt/Color.<init> (III)V
      // 09c: invokespecial org/rusherhack/client/api/feature/hud/ListHudElement$1.<init> (Lorg/rusherhack/client/api/feature/hud/ListHudElement;Ljava/lang/String;Ljava/awt/Color;)V
      // 09f: invokedynamic getAsBoolean ()Ljava/util/function/BooleanSupplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Z, org/rusherhack/client/api/feature/hud/ListHudElement.lambda$new$0 ()Z, ()Z ]
      // 0a4: ldc2_w -2509652894803725997
      // 0a7: lload 3
      // 0a8: invokedynamic Î (Ljava/lang/Object;Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/setting/ColorSetting; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ad: bipush 3
      // 0ae: bipush 4
      // 0af: iand
      // 0b0: bipush 1
      // 0b1: dup
      // 0b2: pop2
      // 0b3: ldc2_w -2504108641427183443
      // 0b6: lload 3
      // 0b7: invokedynamic Î (Ljava/lang/Object;ZJJ)Lorg/rusherhack/client/api/setting/ColorSetting; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc: putfield org/rusherhack/client/api/feature/hud/ListHudElement.color Lorg/rusherhack/client/api/setting/ColorSetting;
      // 0bf: new org/rusherhack/core/setting/EnumSetting
      // 0c2: aload 2
      // 0c3: dup
      // 0c4: pop2
      // 0c5: dup
      // 0c6: sipush 27967
      // 0c9: ldc2_w 4236312368095823232
      // 0cc: lload 3
      // 0cd: lxor
      // 0ce: invokedynamic z (IJ)Ljava/lang/String; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: ldc2_w -2512805968395302767
      // 0d6: lload 3
      // 0d7: invokedynamic L (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: ldc2_w -2509215446718175341
      // 0df: lload 3
      // 0e0: invokedynamic g (JJ)Lorg/rusherhack/client/api/feature/hud/ListHudElement$ColorMode; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e5: invokespecial org/rusherhack/core/setting/EnumSetting.<init> (Ljava/lang/String;Ljava/lang/Enum;)V
      // 0e8: aload 2
      // 0e9: dup_x1
      // 0ea: ldc2_w -2509542328489146524
      // 0ed: lload 3
      // 0ee: invokedynamic º (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/setting/ColorSetting; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3: dup
      // 0f4: ldc2_w -2510192344874163899
      // 0f7: lload 3
      // 0f8: invokedynamic L (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd: pop
      // 0fe: invokedynamic getAsBoolean (Lorg/rusherhack/client/api/setting/ColorSetting;)Ljava/util/function/BooleanSupplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Z, org/rusherhack/client/api/setting/ColorSetting.isRainbow ()Z, ()Z ]
      // 103: ldc2_w -2512440868206941573
      // 106: lload 3
      // 107: invokedynamic Î (Ljava/lang/Object;Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/EnumSetting; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c: putfield org/rusherhack/client/api/feature/hud/ListHudElement.colorMode Lorg/rusherhack/core/setting/EnumSetting;
      // 10f: ldc2_w -2504949213600088888
      // 112: lload 3
      // 113: invokedynamic L (JJ)[I bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 118: new org/rusherhack/core/setting/EnumSetting
      // 11b: aload 2
      // 11c: dup
      // 11d: pop2
      // 11e: dup
      // 11f: sipush 15999
      // 122: ldc2_w 6296220441006167748
      // 125: lload 3
      // 126: lxor
      // 127: invokedynamic z (IJ)Ljava/lang/String; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12c: ldc2_w -2512786838961522203
      // 12f: lload 3
      // 130: invokedynamic L (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 135: ldc2_w -2511774052072594112
      // 138: lload 3
      // 139: invokedynamic g (JJ)Lorg/rusherhack/client/api/feature/hud/ListHudElement$SortingMode; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13e: invokespecial org/rusherhack/core/setting/EnumSetting.<init> (Ljava/lang/String;Ljava/lang/Enum;)V
      // 141: aload 2
      // 142: dup_x1
      // 143: invokedynamic run (Lorg/rusherhack/client/api/feature/hud/ListHudElement;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, org/rusherhack/client/api/feature/hud/ListHudElement.resort ()V, ()V ]
      // 148: ldc2_w -2512984176852731824
      // 14b: lload 3
      // 14c: invokedynamic Î (Ljava/lang/Object;Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/EnumSetting; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 151: putfield org/rusherhack/client/api/feature/hud/ListHudElement.sortMode Lorg/rusherhack/core/setting/EnumSetting;
      // 154: astore 5
      // 156: bipush 3
      // 157: aload 2
      // 158: dup_x1
      // 159: iload 0
      // 15a: new org/rusherhack/core/setting/BooleanSetting
      // 15d: aload 2
      // 15e: dup_x1
      // 15f: dup
      // 160: pop2
      // 161: dup
      // 162: sipush 20143
      // 165: ldc2_w 2066419722943047187
      // 168: lload 3
      // 169: lxor
      // 16a: invokedynamic z (IJ)Ljava/lang/String; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16f: ldc2_w -2512805968395302767
      // 172: lload 3
      // 173: invokedynamic L (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 178: bipush 3
      // 179: bipush 1
      // 17a: ishr
      // 17b: dup
      // 17c: dup
      // 17d: pop2
      // 17e: ldc2_w -2511124959242243563
      // 181: lload 3
      // 182: invokedynamic L (ZJJ)Ljava/lang/Boolean; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 187: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 18a: putfield org/rusherhack/client/api/feature/hud/ListHudElement.animations Lorg/rusherhack/core/setting/BooleanSetting;
      // 18d: putfield org/rusherhack/client/api/feature/hud/ListHudElement.Ë Z
      // 190: bipush 1
      // 191: dup
      // 192: pop2
      // 193: anewarray 458
      // 196: bipush 1
      // 197: dup
      // 198: pop2
      // 199: dup
      // 19a: bipush 2
      // 19b: bipush 5
      // 19c: iand
      // 19d: bipush 1
      // 19e: dup
      // 19f: pop2
      // 1a0: aload 2
      // 1a1: ldc2_w -2509542328489146524
      // 1a4: lload 3
      // 1a5: invokedynamic º (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/setting/ColorSetting; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1aa: aastore
      // 1ab: dup
      // 1ac: bipush 5
      // 1ad: bipush 2
      // 1ae: ishr
      // 1af: dup
      // 1b0: dup
      // 1b1: pop2
      // 1b2: aload 2
      // 1b3: ldc2_w -2504618592535347016
      // 1b6: lload 3
      // 1b7: invokedynamic º (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bc: aastore
      // 1bd: dup
      // 1be: bipush 2
      // 1bf: bipush 1
      // 1c0: dup
      // 1c1: pop2
      // 1c2: aload 2
      // 1c3: ldc2_w -2510417498567739342
      // 1c6: lload 3
      // 1c7: invokedynamic º (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/EnumSetting; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cc: aastore
      // 1cd: aload 5
      // 1cf: ifnonnull 218
      // 1d2: ldc2_w -2511959162605268420
      // 1d5: lload 3
      // 1d6: invokedynamic Î (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1db: iload 0
      // 1dc: ifeq 221
      // 1df: goto 1ec
      // 1e2: ldc2_w -2511880615397865483
      // 1e5: lload 3
      // 1e6: invokedynamic L (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1eb: athrow
      // 1ec: aload 2
      // 1ed: bipush 4
      // 1ee: bipush 5
      // 1ef: ixor
      // 1f0: dup
      // 1f1: dup
      // 1f2: pop2
      // 1f3: anewarray 458
      // 1f6: bipush 1
      // 1f7: dup
      // 1f8: pop2
      // 1f9: dup
      // 1fa: bipush 3
      // 1fb: bipush 2
      // 1fc: ishr
      // 1fd: bipush 1
      // 1fe: dup
      // 1ff: pop2
      // 200: aload 2
      // 201: ldc2_w -2508618188668761899
      // 204: lload 3
      // 205: invokedynamic º (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/EnumSetting; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20a: aastore
      // 20b: goto 218
      // 20e: ldc2_w -2511880615397865483
      // 211: lload 3
      // 212: invokedynamic L (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 217: athrow
      // 218: ldc2_w -2511959162605268420
      // 21b: lload 3
      // 21c: invokedynamic Î (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 221: aload 5
      // 223: ifnull 257
      // 226: ldc2_w -2512588544023084445
      // 229: lload 3
      // 22a: invokedynamic L (JJ)Z bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22f: ifeq 24d
      // 232: goto 23f
      // 235: ldc2_w -2511880615397865483
      // 238: lload 3
      // 239: invokedynamic L (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23e: athrow
      // 23f: bipush 0
      // 240: goto 24e
      // 243: ldc2_w -2511880615397865483
      // 246: lload 3
      // 247: invokedynamic L (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24c: athrow
      // 24d: bipush 1
      // 24e: ldc2_w -2512092309405561350
      // 251: lload 3
      // 252: invokedynamic L (ZJJ)V bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 257: return
      // try (155 -> 233): 234 java/lang/MatchException
      // try (228 -> 261): 262 java/lang/MatchException
      // try (269 -> 275): 276 java/lang/MatchException
      // try (271 -> 282): 282 java/lang/MatchException
   }

   public boolean shouldAutomaticallyResort() {
      long var1 = c ^ 75099685197107L;

      try {
         if (p<"Î">(this, 2305542865604611756L, var1) != null) {
            int var4 = 4 ^ 5;
            return true ^ true;
         }
      } catch (MatchException var3) {
         throw p<"L">(var3, 2302508882717672741L, var1);
      }

      boolean var10002 = true;
      return false;
   }

   public void resort() {
      long var1 = c ^ 120078761208652L;
      ListHudElement var3 = this;
      Comparator var5;
      Comparator var10000 = var5 = p<"Î">(var3, 2414429123459657939L, var1);

      try {
         if (var10000 != null) {
            p<"Î">(p<"º">(var3, 2419513831151305278L, var1), var5, 2431243355492044756L, var1);
         }
      } catch (MatchException var4) {
         throw p<"L">(var4, 2417041957423856474L, var1);
      }
   }

   public double getWidth() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/feature/hud/ListHudElement.c J
      // 03: ldc2_w 11607555997294
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 8408723496429114693
      // 0b: lload 1
      // 0c: invokedynamic L (JJ)[I bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: ldc2_w 8403952750314022576
      // 16: lload 1
      // 17: invokedynamic º (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c: aload 3
      // 1d: ifnonnull b9
      // 20: dconst_0
      // 21: dcmpg
      // 22: ifgt af
      // 25: goto 32
      // 28: ldc2_w 8406366049978478200
      // 2b: lload 1
      // 2c: invokedynamic L (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31: athrow
      // 32: ldc2_w 8403488312907113507
      // 35: lload 1
      // 36: invokedynamic g (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b: aload 3
      // 3c: ifnonnull 7b
      // 3f: goto 4c
      // 42: ldc2_w 8406366049978478200
      // 45: lload 1
      // 46: invokedynamic L (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: athrow
      // 4c: ldc2_w 8405501435900444556
      // 4f: lload 1
      // 50: invokedynamic º (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: ifnull 87
      // 58: goto 65
      // 5b: ldc2_w 8406366049978478200
      // 5e: lload 1
      // 5f: invokedynamic L (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: athrow
      // 65: ldc2_w 8403488312907113507
      // 68: lload 1
      // 69: invokedynamic g (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e: goto 7b
      // 71: ldc2_w 8406366049978478200
      // 74: lload 1
      // 75: invokedynamic L (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a: athrow
      // 7b: ldc2_w 8408462021450071595
      // 7e: lload 1
      // 7f: invokedynamic º (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84: ifnonnull af
      // 87: aload 0
      // 88: ldc2_w 8407375934167017961
      // 8b: lload 1
      // 8c: invokedynamic Î (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/font/IFontRenderer; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 91: aload 0
      // 92: ldc2_w 8405012112902351114
      // 95: lload 1
      // 96: invokedynamic Î (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9b: ldc2_w 8408535984368055634
      // 9e: lload 1
      // 9f: invokedynamic Î (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a4: dreturn
      // a5: ldc2_w 8406366049978478200
      // a8: lload 1
      // a9: invokedynamic L (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ae: athrow
      // af: aload 0
      // b0: ldc2_w 8403952750314022576
      // b3: lload 1
      // b4: invokedynamic º (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b9: dreturn
      // try (8 -> 17): 18 java/lang/MatchException
      // try (14 -> 27): 28 java/lang/MatchException
      // try (22 -> 36): 37 java/lang/MatchException
      // try (32 -> 44): 45 java/lang/MatchException
      // try (49 -> 65): 65 java/lang/MatchException
   }

   public Comparator<? super ListItem> getComparator() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/feature/hud/ListHudElement.c J
      // 03: ldc2_w 33360926250454
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -6986809607204389123
      // 0b: lload 1
      // 0c: invokedynamic L (JJ)[I bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnonnull 50
      // 17: ldc2_w -6982673064795177686
      // 1a: lload 1
      // 1b: invokedynamic º (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20: ifeq 5d
      // 23: goto 30
      // 26: ldc2_w -6984663301226101312
      // 29: lload 1
      // 2a: invokedynamic L (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f: athrow
      // 30: aload 0
      // 31: ldc2_w -6982016122725610784
      // 34: lload 1
      // 35: invokedynamic º (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/EnumSetting; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a: ldc2_w -6986748209961617501
      // 3d: lload 1
      // 3e: invokedynamic Î (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43: goto 50
      // 46: ldc2_w -6984663301226101312
      // 49: lload 1
      // 4a: invokedynamic L (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: athrow
      // 50: checkcast org/rusherhack/client/api/feature/hud/ListHudElement$SortingMode
      // 53: ldc2_w -6980580388576088651
      // 56: lload 1
      // 57: invokedynamic º (Ljava/lang/Object;JJ)Ljava/util/Comparator; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c: areturn
      // 5d: aconst_null
      // 5e: areturn
      // try (8 -> 15): 16 java/lang/MatchException
      // try (11 -> 27): 28 java/lang/MatchException
   }

   public void add(ListItem var1) {
      long var2 = c ^ 79680736529545L;
      ListItem var4 = var1;
      ListHudElement var5 = this;
      p<"Î">(p<"º">(var5, 456818823626761723L, var2), var4, 452088158250751228L, var2);
      p<"Î">(var4, 454592490757995611L, var2);
      p<"Î">(var5, 450768667989659440L, var2);
   }

   public void renderList(RenderContext param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/api/feature/hud/ListHudElement.c J
      // 003: ldc2_w 97943104223213
      // 006: lxor
      // 007: lstore 2
      // 008: aload 0
      // 009: astore 6
      // 00b: ldc2_w 9021443347424500934
      // 00e: lload 2
      // 00f: invokedynamic L (JJ)[I bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 014: aload 1
      // 015: ldc2_w 9018782349104806359
      // 018: lload 2
      // 019: invokedynamic Î (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01e: astore 5
      // 020: astore 4
      // 022: aload 6
      // 024: ldc2_w 9018264512503400533
      // 027: lload 2
      // 028: invokedynamic Î (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02d: dup
      // 02e: astore 0
      // 02f: aload 4
      // 031: ifnonnull 045
      // 034: ifnull 0b5
      // 037: goto 044
      // 03a: ldc2_w 9019086042928637947
      // 03d: lload 2
      // 03e: invokedynamic L (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 043: athrow
      // 044: aload 0
      // 045: ldc2_w 9016582074785993562
      // 048: lload 2
      // 049: invokedynamic g (JJ)Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e: ldc2_w 9017460023656012095
      // 051: lload 2
      // 052: invokedynamic Î (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 057: aload 4
      // 059: ifnonnull 0b2
      // 05c: ifne 0a1
      // 05f: goto 06c
      // 062: ldc2_w 9019086042928637947
      // 065: lload 2
      // 066: invokedynamic L (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06b: athrow
      // 06c: aload 0
      // 06d: ldc2_w 9019396884772124964
      // 070: lload 2
      // 071: invokedynamic g (JJ)Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: ldc2_w 9017460023656012095
      // 079: lload 2
      // 07a: invokedynamic Î (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07f: aload 4
      // 081: ifnonnull 0b6
      // 084: goto 091
      // 087: ldc2_w 9019086042928637947
      // 08a: lload 2
      // 08b: invokedynamic L (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 090: athrow
      // 091: ifeq 0b5
      // 094: goto 0a1
      // 097: ldc2_w 9019086042928637947
      // 09a: lload 2
      // 09b: invokedynamic L (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a0: athrow
      // 0a1: bipush 1
      // 0a2: dup
      // 0a3: dup
      // 0a4: pop2
      // 0a5: goto 0b2
      // 0a8: ldc2_w 9019086042928637947
      // 0ab: lload 2
      // 0ac: invokedynamic L (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1: athrow
      // 0b2: goto 0b9
      // 0b5: bipush 0
      // 0b6: bipush 1
      // 0b7: dup
      // 0b8: pop2
      // 0b9: istore 7
      // 0bb: dconst_1
      // 0bc: dstore 8
      // 0be: dconst_1
      // 0bf: dstore 10
      // 0c1: dconst_0
      // 0c2: dstore 12
      // 0c4: bipush 5
      // 0c5: bipush 3
      // 0c6: ishr
      // 0c7: bipush 1
      // 0c8: dup
      // 0c9: pop2
      // 0ca: dup
      // 0cb: istore 14
      // 0cd: aload 6
      // 0cf: ldc2_w 9021522732418621087
      // 0d2: lload 2
      // 0d3: invokedynamic º (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: ldc2_w 9021321904269445246
      // 0db: lload 2
      // 0dc: invokedynamic Î (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: if_icmpge 2b0
      // 0e4: aload 6
      // 0e6: ldc2_w 9021522732418621087
      // 0e9: lload 2
      // 0ea: invokedynamic º (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef: iload 14
      // 0f1: ldc2_w 9018869263472539903
      // 0f4: lload 2
      // 0f5: invokedynamic Î (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: checkcast org/rusherhack/client/api/feature/hud/ListHudElement$ListItem
      // 0fd: dup
      // 0fe: astore 15
      // 100: ldc2_w 9016992890253025968
      // 103: lload 2
      // 104: invokedynamic Î (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 109: dup2
      // 10a: dstore 16
      // 10c: aload 4
      // 10e: ifnonnull 2c2
      // 111: aload 6
      // 113: ldc2_w 9021824631935541430
      // 116: lload 2
      // 117: invokedynamic º (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11c: ldc2_w 9021082540834018712
      // 11f: lload 2
      // 120: invokedynamic Î (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 125: checkcast java/lang/Boolean
      // 128: ldc2_w 9019776315480688585
      // 12b: lload 2
      // 12c: invokedynamic Î (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 131: ifeq 162
      // 134: goto 141
      // 137: ldc2_w 9019086042928637947
      // 13a: lload 2
      // 13b: invokedynamic L (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 140: athrow
      // 141: aload 15
      // 143: ldc2_w 9019483602261115749
      // 146: lload 2
      // 147: invokedynamic Î (Ljava/lang/Object;JJ)Lorg/rusherhack/core/animation/Animation; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14c: ldc2_w 9016948532377155487
      // 14f: lload 2
      // 150: invokedynamic Î (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 155: goto 163
      // 158: ldc2_w 9019086042928637947
      // 15b: lload 2
      // 15c: invokedynamic L (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 161: athrow
      // 162: dconst_1
      // 163: dmul
      // 164: dup2
      // 165: dstore 18
      // 167: aload 4
      // 169: ifnonnull 18e
      // 16c: dload 12
      // 16e: dcmpl
      // 16f: ifle 190
      // 172: goto 17f
      // 175: ldc2_w 9019086042928637947
      // 178: lload 2
      // 179: invokedynamic L (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17e: athrow
      // 17f: dload 18
      // 181: goto 18e
      // 184: ldc2_w 9019086042928637947
      // 187: lload 2
      // 188: invokedynamic L (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18d: athrow
      // 18e: dstore 12
      // 190: aload 0
      // 191: ifnull 233
      // 194: ldc2_w 9020658272446578596
      // 197: lload 2
      // 198: invokedynamic g (JJ)[I bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19d: aload 0
      // 19e: ldc2_w 9016403067513526916
      // 1a1: lload 2
      // 1a2: invokedynamic Î (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a7: iaload
      // 1a8: tableswitch 46 1 5 66 66 81 81 115
      // 1cc: ldc2_w 9019086042928637947
      // 1cf: lload 2
      // 1d0: invokedynamic L (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d5: athrow
      // 1d6: new java/lang/MatchException
      // 1d9: dup
      // 1da: aconst_null
      // 1db: dup
      // 1dc: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 1df: athrow
      // 1e0: ldc2_w 9019086042928637947
      // 1e3: lload 2
      // 1e4: invokedynamic L (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e9: athrow
      // 1ea: dload 16
      // 1ec: bipush 0
      // 1ed: ifne 20e
      // 1f0: dload 18
      // 1f2: dsub
      // 1f3: dneg
      // 1f4: dconst_1
      // 1f5: dadd
      // 1f6: goto 231
      // 1f9: aload 6
      // 1fb: ldc2_w 9020482279958185009
      // 1fe: lload 2
      // 1ff: invokedynamic Î (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 204: dload 18
      // 206: dsub
      // 207: dconst_1
      // 208: dsub
      // 209: aload 4
      // 20b: ifnull 231
      // 20e: goto 1ec
      // 211: ldc2_w 9019086042928637947
      // 214: lload 2
      // 215: invokedynamic L (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21a: athrow
      // 21b: aload 6
      // 21d: ldc2_w 9020482279958185009
      // 220: lload 2
      // 221: invokedynamic Î (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 226: ldc2_w 2.0
      // 229: ddiv
      // 22a: dload 18
      // 22c: ldc2_w 2.0
      // 22f: ddiv
      // 230: dsub
      // 231: dstore 8
      // 233: aload 5
      // 235: dload 8
      // 237: aload 5
      // 239: ldc2_w 9019188236812817404
      // 23c: lload 2
      // 23d: invokedynamic Î (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 242: pop
      // 243: d2f
      // 244: iload 7
      // 246: ifeq 270
      // 249: aload 6
      // 24b: ldc2_w 9018702942296310982
      // 24e: lload 2
      // 24f: invokedynamic Î (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 254: dload 10
      // 256: dsub
      // 257: aload 15
      // 259: ldc2_w 9018076763949518703
      // 25c: lload 2
      // 25d: invokedynamic Î (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 262: dsub
      // 263: goto 272
      // 266: ldc2_w 9019086042928637947
      // 269: lload 2
      // 26a: invokedynamic L (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26f: athrow
      // 270: dload 10
      // 272: d2f
      // 273: ldc2_w 9018998937766248217
      // 276: lload 2
      // 277: invokedynamic Î (Ljava/lang/Object;FFJJ)Lorg/joml/Matrix3x2f; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27c: aload 5
      // 27e: aload 15
      // 280: aload 1
      // 281: iload 14
      // 283: ldc2_w 9017099529335930523
      // 286: lload 2
      // 287: invokedynamic Î (Ljava/lang/Object;Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28c: ldc2_w 9019556162359228181
      // 28f: lload 2
      // 290: invokedynamic Î (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 295: dload 10
      // 297: aload 15
      // 299: ldc2_w 9018076763949518703
      // 29c: lload 2
      // 29d: invokedynamic Î (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a2: dconst_1
      // 2a3: iinc 14 1
      // 2a6: dadd
      // 2a7: dadd
      // 2a8: dstore 10
      // 2aa: pop2
      // 2ab: iload 14
      // 2ad: goto 0cd
      // 2b0: dload 12
      // 2b2: ldc2_w 10.0
      // 2b5: ldc2_w 9018015299440039732
      // 2b8: lload 2
      // 2b9: invokedynamic L (DDJJ)D bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2be: ldc2_w 2.0
      // 2c1: dadd
      // 2c2: dstore 14
      // 2c4: dload 10
      // 2c6: ldc2_w 9017552694352781545
      // 2c9: lload 2
      // 2ca: invokedynamic L (DJJ)D bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2cf: ldc2_w 10.0
      // 2d2: ldc2_w 9018015299440039732
      // 2d5: lload 2
      // 2d6: invokedynamic L (DDJJ)D bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2db: dup2
      // 2dc: dstore 16
      // 2de: aload 6
      // 2e0: dup_x2
      // 2e1: dload 14
      // 2e3: ldc2_w 9017197228460961587
      // 2e6: lload 2
      // 2e7: invokedynamic Á (Ljava/lang/Object;DJJ)V bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ec: ldc2_w 9016557086456735868
      // 2ef: lload 2
      // 2f0: invokedynamic Á (Ljava/lang/Object;DJJ)V bsm=org/rusherhack/client/api/feature/hud/ListHudElement.p (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f5: return
      // try (21 -> 24): 25 java/lang/MatchException
      // try (30 -> 39): 40 java/lang/MatchException
      // try (38 -> 53): 54 java/lang/MatchException
      // try (44 -> 59): 60 java/lang/MatchException
      // try (58 -> 68): 69 java/lang/MatchException
      // try (117 -> 131): 132 java/lang/MatchException
      // try (119 -> 144): 144 java/lang/MatchException
      // try (152 -> 157): 158 java/lang/MatchException
      // try (154 -> 163): 164 java/lang/MatchException
      // try (169 -> 180): 180 java/lang/MatchException
      // try (171 -> 190): 190 java/lang/MatchException
      // try (203 -> 214): 214 java/lang/MatchException
      // try (229 -> 251): 251 java/lang/MatchException
   }

   public static void ķ(int[] var0) {
      Հ = var0;
   }

   public static int[] ɪ() {
      return Հ;
   }

   static {
      _clinit_done: {
      long var20 = c ^ 2682404175117L;
      k();
      p<"L">(null, 8631707650947176125L, var20);
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)(var20 << var12 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[7];
      int var16 = 0;
      String var15 = "\u001bò\u009f\u0087èüýL\"/zYÿ\u0003$k#Õú\u0007wVëò\u009bsÚ\u0005-wÐb\u0010\u0005Ý~2¯·=\u0081\u0017>§\u0016À?V,\u0018_#\u0098\u000b*\u000b=µº\u0081¶;\u0007í1ÞôÿTßÉ¸;\u001e\u0018]äuPt'fÈrª²\u0098«z\u0080]\u009d\u0019ËÕ)\u008a²o\u0010 'St\u0093\u0003¸ÿs§sÓý\u0007\u0090H";
      int var17 = "\u001bò\u009f\u0087èüýL\"/zYÿ\u0003$k#Õú\u0007wVëò\u009bsÚ\u0005-wÐb\u0010\u0005Ý~2¯·=\u0081\u0017>§\u0016À?V,\u0018_#\u0098\u000b*\u000b=µº\u0081¶;\u0007í1ÞôÿTßÉ¸;\u001e\u0018]äuPt'fÈrª²\u0098«z\u0080]\u009d\u0019ËÕ)\u008a²o\u0010 'St\u0093\u0003¸ÿs§sÓý\u0007\u0090H".length();
      int var14 = 32;
      int var23 = -1;

      label45:
      while (true) {
         String var24 = var15.substring(++var23, var23 + var14);
         int var10001 = -1;

         while (true) {
            byte[] var19 = var11.doFinal(var24.getBytes("ISO-8859-1"));
            String var33 = d(var19).intern();
            switch (var10001) {
               case 0:
                  var18[var16++] = var33;
                  if ((var23 += var14) >= var17) {
                     g = var18;
                     m = new String[7];
                     t = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)(var20 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)(var20 << var1 * 8 >>> 56);
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[3];
                     int var3 = 0;
                     String var4 = "^u\u009bdS\u009c¤\u0017Æ\u0014ù$i\u008f\u0019«Ææ\u0088IGÇ\u008e¶";
                     int var5 = "^u\u009bdS\u009c¤\u0017Æ\u0014ù$i\u008f\u0019«Ææ\u0088IGÇ\u008e¶".length();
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

                     r = var6;
                     s = new Integer[3];
                     break _clinit_done;
                  }

                  var14 = var15.charAt(var23);
                  break;
               default:
                  var18[var16++] = var33;
                  if ((var23 += var14) < var17) {
                     var14 = var15.charAt(var23);
                     continue label45;
                  }

                  var15 = "îûs-ØR\u0003\u0010\u0083#j\u001a\u0004Ê\u0002\u009aµ² Q~ÓÔÍ>|p\u0005ßâ\u001e?\u0018ï\u0088ûÄ±´\u0013\u0013J\u009d)¸Á¦Q$\u001b;¾\u009a\u009aöö\u008e";
                  var17 = "îûs-ØR\u0003\u0010\u0083#j\u001a\u0004Ê\u0002\u009aµ² Q~ÓÔÍ>|p\u0005ßâ\u001e?\u0018ï\u0088ûÄ±´\u0013\u0013J\u009d)¸Á¦Q$\u001b;¾\u009a\u009aöö\u008e".length();
                  var14 = 32;
                  var23 = -1;
            }

            var24 = var15.substring(++var23, var23 + var14);
            var10001 = 0;
         }
      }
      }
   }

   private static MatchException b(MatchException var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 13709;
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
            throw new RuntimeException("org/rusherhack/client/api/feature/hud/ListHudElement", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)(var1 >>> 56);

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = g[var5].getBytes("ISO-8859-1");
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
         throw new RuntimeException("org/rusherhack/client/api/feature/hud/ListHudElement" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 32160;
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
            throw new RuntimeException("org/rusherhack/client/api/feature/hud/ListHudElement", var14);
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
         throw new RuntimeException("org/rusherhack/client/api/feature/hud/ListHudElement" + " : " + var1 + " : " + var2.toString(), var5);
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
         case 0 -> 6;
         case 1 -> 46;
         case 2 -> 55;
         case 3 -> 22;
         case 4 -> 56;
         case 5 -> 23;
         case 6 -> 47;
         case 7 -> 3;
         case 8 -> 34;
         case 9 -> 38;
         case 10 -> 31;
         case 11 -> 15;
         case 12 -> 7;
         case 13 -> 42;
         case 14 -> 62;
         case 15 -> 0;
         case 16 -> 13;
         case 17 -> 37;
         case 18 -> 27;
         case 19 -> 20;
         case 20 -> 48;
         case 21 -> 43;
         case 22 -> 61;
         case 23 -> 1;
         case 24 -> 57;
         case 25 -> 33;
         case 26 -> 16;
         case 27 -> 60;
         case 28 -> 49;
         case 29 -> 63;
         case 30 -> 32;
         case 31 -> 10;
         case 32 -> 44;
         case 33 -> 45;
         case 34 -> 41;
         case 35 -> 52;
         case 36 -> 25;
         case 37 -> 59;
         case 38 -> 28;
         case 39 -> 40;
         case 40 -> 11;
         case 41 -> 35;
         case 42 -> 18;
         case 43 -> 9;
         case 44 -> 26;
         case 45 -> 17;
         case 46 -> 4;
         case 47 -> 12;
         case 48 -> 51;
         case 49 -> 36;
         case 50 -> 24;
         case 51 -> 14;
         case 52 -> 30;
         case 53 -> 19;
         case 54 -> 54;
         case 55 -> 50;
         case 56 -> 39;
         case 57 -> 8;
         case 58 -> 21;
         case 59 -> 58;
         case 60 -> 29;
         case 61 -> 5;
         case 62 -> 53;
         default -> 2;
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
      H[0] = ".*+14i20)m.}\"3b|)n$v?z2h(6+1\u0015y5,%q!";
      H[1] = boolean.class;
      I[1] = "java/lang/Boolean";
      H[2] = "\r953&[\u0011#7o<O\u0001 |~8G\u0007%&35^\u000be4x5Z\u0017973<[\u0006e\u001et'Z*>6X8K\u000f.<i";
      H[3] = "n!<\u001cXEr;>@BQb8uQEBd}(W^Dh=<\u001co^t>\bW^Dh=<";
      H[4] = "\u0017\u0014G3kR\t\u001c]|\nE\u0017\u0010R&6";
      H[5] = "}z&q/{vu7>Nu}~3d";
      H[6] = "93\u0004\u001ebl%)\u0006Bxx5*MS|p3/\u0017\u001eqi?o\u0010Udm?/\u0004\u001eSv:.\u0011cum\"(\rW";
      H[7] = "\u0001!\u0011>mQ\n.\u0000q\u0001R\u0004,\u0002>-";
      H[8] = int.class;
      I[8] = "java/lang/Integer";
      H[9] = "XnJ\u001d(!FfPR`!\\lH\u0015i:\u001cMS\u0013j1Sao\tv$^fY\u000e";
      H[10] = "\nZ\u000f8\u0011I\u0016@\rd\u000b]\u0006CFu\u000fU\u0000F\u001c8\u0002L\f\u0006\u000es\u0002H\u0010Z\r8\u000bI\u0001\u0006 c\u0007y\tM\u0005s\rH";
      H[11] = "v\\";
      H[12] = "h`\u0019IInvh\u0003\u0006+rqu";
      H[13] = "m$\u001c\\!eq>\u001e\u0000;qa=U\u0011<bgx\b\u0017'dk8\u001c\\\u0011\u007fm:\u001e\u0013=Cg\"\u000f\u001b=w";
      H[14] = "\u0005ca\u0007'G\u0019yc[=S\tz(J9[\u000f\u007fr\u00074B\u0003?`L4F\u001fcc\u0007=G\u000e?J@&F\"dbl9W\u0007th]qq\u0005}i[\u0018]\u000et";
      H[15] = void.class;
      I[15] = "java/lang/Void";
      H[16] = "^!pyTTB;r%N@R894IST}q2GUD!ryogT2c\"TDr<y1OFD!v5JD";
      H[17] = "\u0003\u0010.&\u0011r*)2<\u0013.0=\"?X?7.$z\u00059,((:\u0011r\u000b95 \u001f2?g";
      H[18] = "H|k\u0016U<CszY)%Ls|\u0015\u00175";
      H[19] = "BMCIU.IBR\u00066#\\O]m\u0003!M\\AA\u0014,";
      H[20] = "us\u000bH|\u0001ii\t\u0014f\u0015yjB\u0005b\u001d\u007fo\u0018Ho\u0004s/\n\u0003o\u0000os\tHf\u0001~/ \u000f}\u0000Rt\b#b\u0011wd\u0002\u0012*'us\u0018\u000f`\u0013Wn\b\u0003";
      H[21] = "S~;+\bFOd9w\u0012R_grf\u0015AY\"?j\u0017^]b8+\nASo9v\tZRkrF\u0015^Qm2a*ASo9v\tZRk\u000fl\u0014X";
      H[22] = "F\u0000'2I|M\u000f6}4d^\b?4";
      H[23] = "\"\\\u000fN9l>F\r\u0012#x.EF\u0003'p(@\u001cN*i$\u0000\u000e\u0005*m8\\\rN(v C\t\u000e/7,\\\u000fN\u000ew.F\t\u000e?K(H\r\u0012.w.K";
      H[24] = ";fEK\u0010L'|G\u0017\nX7\u007f\f\u0006\u000eP1zVK\u0003I=:D\u0000\u0003M!fGK\nL0:j\u0010\u0006|8qO\u0000\fMpUN\f\u0005W9qL\u0011";
      H[25] = "JNd}4NVTf!.ZFW-0*R@Rw}'KL\u0012e6'OPNf}.NA\u0012O:5OmIg\u0016*^HYm'bwLOw\u001a2^H";
      H[26] = "_\u001fG\u001d\u001a9C\u0005EA\u0000-S\u0006\u000eP\u0007>UCA]\u0001!Q\u0019I\\\u0006bq\u0003I^\t8Y\u0002N";
      H[27] = "}lQN\u0016\u0018\u007fr\u0018-\u001d\u0003`wNS\u0004EtMB\u0001\u001f\u001c";
      H[28] = "7t_+\"Z<{NdAW)}";
      H[29] = double.class;
      I[29] = "java/lang/Double";
      H[30] = "Pv?\t\u0000~Ll=U\u001aj\\ovD\u001ebZj,\t\u0013{V*>B\u0013\u007fJv=\t\u001a~[*\u0014N\u0001\u007fwq<b\u001enRa6SV9";
      H[31] = "Yg";
      H[32] = ")2P5>05(Ri$$%+\u0019x ,#.C5-5/nE~\"!#2\u0019I)+\"%EX#+2%Oo";
      H[33] = float.class;
      I[33] = "java/lang/Float";
      H[34] = "f\u001c<R\u00001d\u0002u1\u000b*{\u0007#O\u0012lo";
      H[35] = "nE?7K}pM%x&giT($\u0004|kV";
      H[36] = ";\u0005b,\r/'\u001f`p\u0017;7\u001c+a\u001331\u0019q,\u001e*=Ywg\u0011>1\u0005+d\u00104 YLD\u00104 %`l\u001b?&\u0012w";
      H[37] = "\u000b\u0002\\v+d\u0017\u0018^*1p\u0007\u001b\u0015;5x\u0001\u001eOv8a\r^N1we\f\u0015V=wX0\u0018^5<\\\u0005\u001eZ?<c";
      H[38] = "(\u0000\nf|Z(\u0000\u001d:pU2K\u001d$p@5:J{&";
      H[39] = "i%\u0005u\u001fzu?\u0007)\u0005ne<L8\u0001fc9\u0016u\f\u007foy0.\u001egc%*:\u000edG\u0007+";
      H[40] = "{\u00145o{a{\u0014\"3wna_\"-w{f.rp&";
      H[41] = "m7v8\n,q-td\u00108a.?u\u00140g+e8\u0019)kkVz\u0017;c)b";
      H[42] = "!\u0017";
      H[43] = "8sVMc*8sA\u0011o%\"8A\u000fo0%I\u0015W8";
      H[44] = "\u0007\u0016Gk\u000fy\u0007\u0016P7\u0003v\u001d]P)\u0003c\u001a,\u0005vZ";
      H[45] = "@\n=u>\u0017^\u0002':Q\u0010X\n2Xy\u0011^";
      H[46] = "vy\u00199q\u0007vy\u000ee}\bl2\u000e{}\u001dkC_\"*_";
      H[47] = "\u000f\u0014Z\u000bVN\u0011\u001c@D\u001eN\u000b\u0016X\u0003\u0017UK%^\u000f\u001cR\u0006\u0014X\u000f";
      H[48] = "\f\u001d1\u0014On\u0012\u0015+[(o\u0003\u000e&\u0001\u000ei";
      H[49] = ",u'tw`0o%(mt ln9i|&i4tde*)3#va&jn\u0013M`'J!4dr&u";
      H[50] = "~>\u0018}\u0018fzv\u0016nwqlbj'\u000frfn\u0005f\u0010 :\u000e\u0018a\trxd\f!\u001c\u0018";
      H[51] = "\u0016K#\u007f&U\u0012\u0003-lIF\u0011\u00068z2+S\u0003;x)D\u0012\u001ci$IY\u0015\u0005;f#MU\u0010Q";
      H[52] = " |-,Cx*}:~8o7=\u0014:TE3'=(UzZ0;7Ed8 9'T\u0000";
      H[53] = "V>eQ\u001fH\u0007%,)K\u001a@\u0019~MY\u001a<|oCB\u0017S=p\u0011\u001ew";
      H[54] = "&$_t`bh\"\\9Yvw#r!!ms\u0016_!>rw3;7$sp'Q#df\u001ac@!h4u-F\"%\r";
      H[55] = "\u000b\u0018gTyi\u001fZn\u0016\u0012|\u001f[B\u0010~^\u001eF~\nhH\u0019]o\u0000t\u0013\u000b\\`Q~\"\f_|\u0015\u0012";
      H[56] = "h ;C\u001c}'5)G$w97?:\u0019w1<8C\u001db;\"R";
      H[57] = "\u0002\u000b\u0016=7S\u0000CXhNW\u0017F<-4Y\u001cU80\"D\u001a:\t.3\u0004\bJ]/+[zY\rn'^\u0001DY#?8";
      H[58] = "\u001ej\u0005#6,Pa\u00123\u0007đ fS2k4\u001bd\u0003vkN";
      H[59] = "QsiAs'\u0002e4\u0005Js\u0005xe\u00160mh-j\u00123.\u0019b\u007f\u00007";
      H[60] = "G%\u0012ELR\t#\u0011\buR\u0016\"(\u001d\u0011@\u0016\u00049>u\u0000\u00007\u000f\u001e\f\u0004\u0015=\u0011t";
      H[61] = "4\u0005 \u0006w\u0013{\u00102\u0002O\u0018i\u0005.\u0001\"b9\u001b \u0006%\u001b=\u000e*\u0018OY|\n/\u001f \u0018cXs\u007f";
      H[62] = "-{eYY\u00018<\"\be\n6m=Z2]i0f6\u0018\u0006;9?S\u0003\u001d4m";
      H[63] = "!`_,%Zrv\u0002h\u001c\u0002~o\\\u007f`\n\u007fhB\u0016-Qr?_\u007fb\u0017rv";
      H[64] = "{\fcj\u007f\u0018y\u0003p8GY,OE4<C+R\u007f4;SA\rxl\u007fE&Pu6#\"{\fcj\u007f\u0018y\u0003p8G";
      H[65] = "$\u00023\u0015Guw\u0014nQ~˭\u001d\\0F\u0007|l\u0013%T\u0003";
      H[66] = "`\fksC\t#H|~y\u0013:S~}\u0010\u001f\u0003]~m\u0014y/Idz\u0001\u0013;\tq\u0010";
      H[67] = "\u0015\u0014O\u001cq\u0015Z\u0001]\u0018I\u0005Y\u001c\\\f5\u0003_qV\u0003)_J\u001f\u001c\u000fu]%";
      H[68] = "\u000eq6tM`\u0004p!&6w\u00190\u0013\u007f[}\u0019\t&y_w\u00196Of\t}M'5rKt\u000fL";
      H[69] = "o=Y?V;>&\u0010GƉ\u0004w9U-\u0015ncy@G\u0004x| O.\u000bkn|+";
      H[70] = "\u00139\f\b\u0011a\u00010R\u000bk!\u0014;\u000b\u0013\u00176\u0003\u000f\u0007\u0014\u0017:\u001f;\u0011h\u0000d\u001ao\u000e\u0007P=D,j\u0001\u0017\"\u001d0\u0003\u000e\u00040AT";
      H[71] = "\u0015p\u001c\fg1FfAH^zAx\u0016[$DMe\u00066;k\u0014$\u0003\r5jU%z_\"yHz\u0013P1k\u0014\u001e";
      H[72] = "T\u001a~a<\u0016V\u0015m3\u0004K\bnf7bC\u0003%m&t\u0012_Bffu\u0017n\u001f9&;\u0014T\u001d65i,";
      H[73] = "6/1\u001ex)4g\u007fK\u0001.4w?)}8/x/ro=3\"2\u0002;<+}@\u0011k}'x;\f?0?\u001e#\u0018>+(e>Ls3N#;\u001bx(7'.\u0011fB-t\u007f\u001bg90 2\u0003\u0001";
      H[74] = "U\u0001\u0007\u0015\u001e\fHFVSxL8\u0011\u0018QD\u0012HE\u0019I\u001b`V\u0000\u001a\u0010\n\u0010\u0002\u0001\u0002Ox";
      H[75] = ")<\u001bB8{5p\u001eGIkG\"\u001cYu57v\u001dA*G)3\u001e\u0018;7}2\u0006GI";
      H[76] = "D&O%}^\u00170\u0012aD\u0000\u00104v~(\u0013\u001dHJu{\u0006\u001b3W!6\u001e}";
      H[77] = "\u0011\u0003T|=\u0016@\u0018\u001d\u0004ԇ)\t\u0007Xn~C\u001dGM\u0004";
      H[78] = "3.%K\u000f8}%2[>5`\"\rCX&W3%HS `$C\\\u000f+a'(^Ge4^";
      H[79] = "\u0015.gl\u0013M\fz:miP*=dn\u0002\u001c4+}>\u000e\u0006\u001en\u007fo\u0012\u001c\u001c8e{\u0002\u001f])as\u0004\u001a\rnlj\bP\u001f/ln\u0014\u0006\u001cneo\u0005P1?i_\r\u0011\u0014/cnE5\u0015#jt\f\u0011\u0017>\u0005nY\u0002\u001d8>l\tF\u001d";
      H[80] = "4A(X#\u00016\u0002+\u001e\u001dǖTDh\rpC(\\l\u001bts";
      H[81] = "#\u0017\u001e=g}l\u0002\f9_v~\u0017\u0010:2M}r\u0007z?sv\u000f\u0014&&k\u0013\u0000\n:5ty\u0014J/_";
      H[82] = "+\u001d\u0004V\u0004\u0007hY\u0013[>\t\u007fA\bXy\u0019\u0016W\bKT\u000f|CH^>J.T\u0016\u000fN\tjC\u001b5";
      H[83] = "\tC?Mj[ZUb\tS\u0005]Q\u0019\u001a2\u0005PQY\u00149UYK\"\tm\u0018A-";
      H[84] = "?C\u0005#sW1BD\"\n\u0014=SP\u0019k\u0010f\u0012V&i\u0010<\u0013=";
      H[85] = "GB\u0002\u0001bs\bW\u0010\u0005Zm\u001a[kE!k\u000eM\u0012A4a\u0010'P\u00000d\u0017H\u0011\u001fb8w";
      H[86] = "v'Dt\u0019~%1\u00190 ŰO5\u00120L5t7BtLO&5[*D&)&Iv ";
      H[87] = "\u001d\u0018TCa\u0014\u001f\u0018\u000eB\nW\u0006\r\u000e\u0002nB\u0000\th\u001fjD\u0000\u001b\u0012\u0010o\u001a\u0012d\u000e\u0019eW\u0003\u001e\u0001\u001c;E|\u0002\u000b\u0000a\u001a\u0013\u000f\f\u0012c+";
      H[88] = "~m?M\u0017\u0001-{b\t.ZGo9\u0006\u0015P=|2\u0012U0+c(LNJ8h<\f.";
      H[89] = "CL?F;2QP?TT\u0012bm\fa\u0013\u0019ut\u0015j\u0015\u001dfyMF%$CR)T9$Q";
      H[90] = "9|\u007f?R#;|%>9d%{#@P`\"a3\u0005X`d:(:Z`>;C";
      H[91] = "`L\u0002-,HxH\u0014)\u001c[r\r4<fUy\u001eo.cI#\u0003\u001fzbQ|q";
      H[92] = "\u0004ny\u0004h\u0017\u0006-zBV\u0019\u0005\u007fg<?\u0019\u001dp`U0\n\u000f,\u0004";
      H[93] = "O]6 \u0019~D\u001d0usIh1\u0012X6Tu,\u0001_/\u0003O]6 \u0019~D\u001d0u";
      H[94] = "\u001e2%/TE\u001cq&ijX\u00134\u0011q\u000bR\u001749p\f7\u001f#9m\tN\u001e'=lj";
      H[95] = "ZU\"5\u0014;XUx4\u007f|\\Q[f\u0003~ZY\u001en\u00038\u0001B!l\u0003b\u0000)";
      H[96] = "\th\u0018`\u0001\rK8\u001a$a\u001a_(\u00028\u001b\rt6\u0019\u001f\u001c\u0004VQD!\u000b\u0006R>\u0005>YZ2j\u00073\u0007\u0000]+\u0018a[`";
      H[97] = "!3`tm?*sf!\u0007/8~q/|Bz{r-g-;d q\u00070<}r3m$|h\u0018";
      H[98] = "e7\u0010};Ew+\u0010oTJn#\u001ax.Hu!\u0018\u00113_j~\bimN6\u007f";
      H[99] = "1+\u000f cEmy\u0001'\u0001B93\u007f~k\u0014:.\u0004c?Y\"H\u001cw>B53\u0001#sZS";
      H[100] = "(ZE\\j\u0016=\u001d\u0002\rV\u001d3L\u001d_\u0001Jm\u001bE3*\b5PFZh\u0015mH";
      H[101] = "*\u0007\u001f`b\u0010y\u0011B$[[~\u0012\u001e '!z\u0015\u0000>?Hu\u0006\u0012b[";
      H[102] = "\u001a!Tj+-I7\t.\u0012ľ#rI9kvZv\\3u";
      H[103] = "M?\u001d\u0003\u0005Z\u00039\u001eN<N\u001c8'SGT\u001b%\u001dS@Dqz\u001a\u000b\u0004R\u0016'\u0017QX5M?\u001d\u0003\u0005Z\u00039\u001eN<";
      H[104] = "kS\u001cr\u007f}!_@p\u0010uvE\u0000I+kqS\u001c&jt#\u000f|";
      H[105] = "os\u0012y^\u000e3!\u001c~<\u0005d`b'V_dv\u0019:\u0002\u0012|\u0010\u0001.\u0003\tkk\u001czN\u0011\rs\b{U\u0006vn\\6M`";
      H[106] = "n\u0019+v|ClZ(0B^c\u001f\u0016##^n\u001fV-(\u000eg\u0005-0|C\u007fc";
      H[107] = "M6\u0013P\u001b\u001c\u0002#\u0001T#\f\u0006\u001e\u001fQ_\u001c}!\u0007WI\u0015\u00175GB#";
      H[108] = "p(\u0006\u001f*h#>[[\u00132.\"\u0007_V>%+`\u001f,!v~Z\u001d#2$";
      H[109] = "\r\u001e\"r\u0014FC\u00155b%K^\u0012\ryDKU\u000b){Y$S^<\"OYX\u001e:w%";
      H[110] = "h)]\f \u0015\"%\u0001\u000eO\u001bq4{Z?\u0007\u0018=@I%\u0003r)\u0000\\O";
      H[111] = "-1\r]0ic:\u001aM\u0001d~='Szsw(\u001athn~A\u0005M|7a1QLdh\u0013";
      H[112] = "IV.E`\u001dYT>T\u0004\u001eCe>Ua\u0012s^:_~$I_5Uh\u007fJD R|\u0015^\u000458";
      H[113] = "\u0005Q\u0019A\"u\u0010\u0016^\u0010\u001e~\u001eGABI)@\u0017\u0018.gk\u001d\u0016I\u001f`h\u0001R";
      H[114] = "P]\u0019(N`[\u001d\u001f}$zJ\u0001\u0000qMy0P\u001a~]wIT\u000ftC\u001d";
      H[115] = "s34@+\u007f %i\u0004\u0012!'!\u0019\u001dw6#';\u0006u4J:,\u0019*$2d=E+N";
      H[116] = "\u000fH,y:\u0018\\^q=\u0003Լ6E |jOMXt1r";
      H[117] = "@=\bs-,K}\u000e&G\u001bgQ,\u000b\u0002\u0006d@>\u0010G1\u0010uO&::Ps\u001a";
      H[118] = "\u00032Oz+oP$\u0012>\u0012%]&U\u0005u2W\\\u0013\u007fja\u0002f\u0011py3";
      H[119] = "lK&^)\u001f?]{\u001a\u0010U5B=\u0000|g(Y'\u0001yR4N)\u0000t_\u000fH;\u0003jRUW=\u001azV?C}\u000f\u0010";
      H[120] = "\u0017[\u0011jO\u0007XN\u0003nw\u001fKRx(\u000f\u001cA^\u0017i\u0010N\u001d>\nn\t\u001c_T\u001e.\u001cv";
      H[121] = "X<tG\u001bu\u000b*)\u0003\"/\u00066u\u0007\"x\u001a6#DM6\u001c5n";
      H[122] = "\"I\u0011\u000foc#M\u0015\u000e\fu.^p\u0016f%*D\u000b\u000b2h2\"";
      H[123] = "_q\u0016+; ]2\u0015m\u0005=Rw4ri._\u000b\by:;Yp\u0015-w#?";
      H[124] = " Z\u007f\u001c\u007f\u0013\"\u0019|ZA\u001b-FnI;a%K:\u001e8Z+J{\u001fA\\;I{N8X.Ce$(\u001d9DfM'\u000e+\u0018\u0002";
      H[125] = "\u0017\tSJ)\u0015@\u001dQDB2w4yc\u00035&CKE.\u0015M\u0014_G ";
      H[126] = "8y\fQ:OkoQ\u0015\u0003Ń\u0001t\u0000Tj\u0018ziT\u0019r";
      H[127] = "PA\u001cm#B\u0003WA)\u001a°i]\u0007)p\u000b\u0003IG<";
      H[128] = "a$\n|ojclD)\u0016nti5wp}Yx\u001a\u007fv}\u0019v\u0011/\u007fgbkEbg\u0001";
      H[129] = "A\u0002N7\u0010+TCNej0Q}P'V:\u0006\u0018E`\u0011k";
      H[130] = "h\u0017B9aG'\u0002P=YM?\bW@>H;JA8`YgK+)%O<\u0016B&6]`r";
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
            var12 = P(376120745580098L, 0L);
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
            var23 = P(376120745580098L, 0L);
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
            var23 = P(376120745580098L, 0L);
         }
      }
   }

   private static MethodHandle k(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      int var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 186 && var8 != 193 && var8 != 103 && var8 != 220) {
            var11 = R(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 206) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 76) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = Q(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 186) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 193) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 103) {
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
         throw new RuntimeException("org/rusherhack/client/api/feature/hud/ListHudElement" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
