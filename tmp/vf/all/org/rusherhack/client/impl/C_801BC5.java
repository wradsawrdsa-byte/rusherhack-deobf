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
import java.util.function.Consumer;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1041;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.feature.hud.HudElement;
import org.rusherhack.client.api.feature.hud.HudElement$SnapPoint;
import org.rusherhack.client.api.feature.hud.ListHudElement;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.client.api.ui.hud.HudHandlerBase;
import org.rusherhack.client.api.ui.panel.PanelHandlerBase;
import org.rusherhack.local.LocalAccess;

public final class C_801BC5 extends HudHandlerBase {
   private ElementBase ʳ;
   private final C_CFB5BB ȓ;
   private boolean Ȏ;
   private final HashMap<HudElement$SnapPoint, Double> К;
   private static final long c = C_D10D50.a(1101300230373054596L, -6062473569037762826L, MethodHandles.lookup().lookupClass()).a(35162518592086L);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map j = new HashMap(13);
   private static final Object[] m = new Object[194];
   private static final String[] p = new String[194];

   @Override
   public boolean isElementHovered(HudElement var1, double var2, double var4) {
      long var6 = c ^ 36898318124460L;
      HudElement var9 = var1;
      C_801BC5 var10 = this;

      try {
         long var11 = 6134843742234503188L;
         if (var10.ʳ == var9) {
            int var12 = 5 >> 2;
            return (boolean)(5 >> 2);
         }
      } catch (MatchException var8) {
         long var10001 = 6142749122785895827L;
         throw a(var8);
      }

      boolean var10002 = true;
      return false;
   }

   private void а(HudElement param1, HudElement$SnapPoint param2, double param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_801BC5.c J
      // 003: ldc2_w 14813268192609
      // 006: lxor
      // 007: lstore 5
      // 009: aload 0
      // 00a: aload 1
      // 00b: astore 0
      // 00c: astore 1
      // 00d: ldc2_w -153594879267319727
      // 010: lload 5
      // 012: invokedynamic N (JJ)I bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 017: ldc2_w -149298541135628068
      // 01a: lload 5
      // 01c: invokedynamic Ò (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 021: ldc2_w -151597873698406742
      // 024: lload 5
      // 026: invokedynamic û (Ljava/lang/Object;JJ)Lnet/minecraft/class_1041; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b: astore 8
      // 02d: aload 0
      // 02e: dup
      // 02f: ldc2_w -148730670702747367
      // 032: lload 5
      // 034: invokedynamic û (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 039: pop2
      // 03a: ldc2_w -155168234939445884
      // 03d: lload 5
      // 03f: invokedynamic û (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 044: pop2
      // 045: istore 7
      // 047: ldc2_w -149298541135628068
      // 04a: lload 5
      // 04c: invokedynamic Ò (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 051: ldc2_w -148973522797299320
      // 054: lload 5
      // 056: invokedynamic à (Ljava/lang/Object;JJ)Lnet/minecraft/class_437; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05b: instanceof net/minecraft/class_408
      // 05e: iload 7
      // 060: ifne 094
      // 063: ifeq 093
      // 066: goto 074
      // 069: ldc2_w -147984094694912674
      // 06c: lload 5
      // 06e: invokedynamic N (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 073: athrow
      // 074: sipush 2057
      // 077: ldc2_w 4369968376888875802
      // 07a: lload 5
      // 07c: lxor
      // 07d: invokedynamic j (IJ)I bsm=org/rusherhack/client/impl/C_801BC5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: bipush 1
      // 083: dup
      // 084: pop2
      // 085: goto 097
      // 088: ldc2_w -147984094694912674
      // 08b: lload 5
      // 08d: invokedynamic N (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 092: athrow
      // 093: bipush 0
      // 094: bipush 1
      // 095: dup
      // 096: pop2
      // 097: istore 9
      // 099: aload 2
      // 09a: iload 7
      // 09c: ifne 1c1
      // 09f: ifnull 1ad
      // 0a2: goto 0b0
      // 0a5: ldc2_w -147984094694912674
      // 0a8: lload 5
      // 0aa: invokedynamic N (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af: athrow
      // 0b0: aload 8
      // 0b2: dup
      // 0b3: ldc2_w -152237910625123512
      // 0b6: lload 5
      // 0b8: invokedynamic û (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bd: istore 10
      // 0bf: ldc2_w -153997913336445029
      // 0c2: lload 5
      // 0c4: invokedynamic û (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c9: istore 11
      // 0cb: dconst_0
      // 0cc: dstore 12
      // 0ce: dconst_0
      // 0cf: dstore 14
      // 0d1: ldc2_w -153421338124694866
      // 0d4: lload 5
      // 0d6: invokedynamic Ò (JJ)[I bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db: aload 2
      // 0dc: ldc2_w -153176152170898402
      // 0df: lload 5
      // 0e1: invokedynamic û (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e6: iaload
      // 0e7: tableswitch 132 1 4 29 79 91 119
      // 104: iload 10
      // 106: goto 114
      // 109: ldc2_w -147984094694912674
      // 10c: lload 5
      // 10e: invokedynamic N (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 113: athrow
      // 114: bipush 0
      // 115: ifne 15b
      // 118: i2d
      // 119: ldc2_w 2.0
      // 11c: ddiv
      // 11d: aload 0
      // 11e: ldc2_w -154834257680965713
      // 121: lload 5
      // 123: invokedynamic û (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: ldc2_w 2.0
      // 12b: ddiv
      // 12c: dsub
      // 12d: dstore 12
      // 12f: dconst_0
      // 130: dup2
      // 131: dstore 14
      // 133: goto 16d
      // 136: iload 10
      // 138: i2d
      // 139: dstore 12
      // 13b: dconst_0
      // 13c: dup2
      // 13d: dstore 14
      // 13f: goto 16d
      // 142: aload 2
      // 143: ldc2_w -151808483483682363
      // 146: lload 5
      // 148: invokedynamic à (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14d: dstore 12
      // 14f: iload 11
      // 151: iload 9
      // 153: isub
      // 154: i2d
      // 155: dup2
      // 156: dstore 14
      // 158: goto 16d
      // 15b: goto 114
      // 15e: iload 10
      // 160: i2d
      // 161: dstore 12
      // 163: iload 11
      // 165: iload 9
      // 167: isub
      // 168: i2d
      // 169: dstore 14
      // 16b: dload 14
      // 16d: dconst_0
      // 16e: iload 7
      // 170: ifne 18f
      // 173: dcmpl
      // 174: ifne 18c
      // 177: goto 185
      // 17a: ldc2_w -147984094694912674
      // 17d: lload 5
      // 17f: invokedynamic N (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 184: athrow
      // 185: dload 3
      // 186: dstore 14
      // 188: aload 0
      // 189: goto 193
      // 18c: dload 14
      // 18e: dload 3
      // 18f: dsub
      // 190: dstore 14
      // 192: aload 0
      // 193: dload 12
      // 195: ldc2_w -152471801182467914
      // 198: lload 5
      // 19a: invokedynamic û (Ljava/lang/Object;DJJ)V bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19f: aload 0
      // 1a0: dload 14
      // 1a2: ldc2_w -154204392822952816
      // 1a5: lload 5
      // 1a7: invokedynamic û (Ljava/lang/Object;DJJ)V bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ac: return
      // 1ad: ldc2_w -154484805715505762
      // 1b0: lload 5
      // 1b2: invokedynamic Ò (JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b7: ldc2_w -152309434753101121
      // 1ba: lload 5
      // 1bc: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c1: checkcast java/lang/Boolean
      // 1c4: ldc2_w -157482503662596067
      // 1c7: lload 5
      // 1c9: invokedynamic û (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ce: iload 7
      // 1d0: ifne 2a7
      // 1d3: ifne 295
      // 1d6: goto 1e4
      // 1d9: ldc2_w -147984094694912674
      // 1dc: lload 5
      // 1de: invokedynamic N (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e3: athrow
      // 1e4: aload 0
      // 1e5: ldc2_w -152055851939050400
      // 1e8: lload 5
      // 1ea: invokedynamic û (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ef: iload 7
      // 1f1: ifne 2ab
      // 1f4: goto 202
      // 1f7: ldc2_w -147984094694912674
      // 1fa: lload 5
      // 1fc: invokedynamic N (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 201: athrow
      // 202: ifeq 2aa
      // 205: goto 213
      // 208: ldc2_w -147984094694912674
      // 20b: lload 5
      // 20d: invokedynamic N (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 212: athrow
      // 213: aload 8
      // 215: sipush 12497
      // 218: ldc2_w 6670326338088035268
      // 21b: lload 5
      // 21d: lxor
      // 21e: invokedynamic j (IJ)I bsm=org/rusherhack/client/impl/C_801BC5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 223: bipush 1
      // 224: dup
      // 225: pop2
      // 226: ldc2_w -153896892640513302
      // 229: lload 5
      // 22b: invokedynamic N (Ljava/lang/Object;IJJ)Z bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 230: iload 7
      // 232: ifne 2ab
      // 235: goto 243
      // 238: ldc2_w -147984094694912674
      // 23b: lload 5
      // 23d: invokedynamic N (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 242: athrow
      // 243: ifne 2aa
      // 246: goto 254
      // 249: ldc2_w -147984094694912674
      // 24c: lload 5
      // 24e: invokedynamic N (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 253: athrow
      // 254: aload 8
      // 256: sipush 31186
      // 259: ldc2_w 1179725624704871108
      // 25c: lload 5
      // 25e: lxor
      // 25f: invokedynamic j (IJ)I bsm=org/rusherhack/client/impl/C_801BC5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 264: bipush 1
      // 265: dup
      // 266: pop2
      // 267: ldc2_w -153896892640513302
      // 26a: lload 5
      // 26c: invokedynamic N (Ljava/lang/Object;IJJ)Z bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 271: iload 7
      // 273: ifne 2ab
      // 276: goto 284
      // 279: ldc2_w -147984094694912674
      // 27c: lload 5
      // 27e: invokedynamic N (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 283: athrow
      // 284: ifne 2aa
      // 287: goto 295
      // 28a: ldc2_w -147984094694912674
      // 28d: lload 5
      // 28f: invokedynamic N (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 294: athrow
      // 295: bipush 1
      // 296: dup
      // 297: dup
      // 298: pop2
      // 299: goto 2a7
      // 29c: ldc2_w -147984094694912674
      // 29f: lload 5
      // 2a1: invokedynamic N (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a6: athrow
      // 2a7: goto 2ae
      // 2aa: bipush 0
      // 2ab: bipush 1
      // 2ac: dup
      // 2ad: pop2
      // 2ae: istore 10
      // 2b0: iload 10
      // 2b2: ifeq 2cf
      // 2b5: aload 1
      // 2b6: aload 0
      // 2b7: ldc2_w -149172536312109391
      // 2ba: lload 5
      // 2bc: invokedynamic û (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c1: goto 2cf
      // 2c4: ldc2_w -147984094694912674
      // 2c7: lload 5
      // 2c9: invokedynamic N (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ce: athrow
      // 2cf: return
   }

   private HudElement$SnapPoint ŝ(HudElement var1) {
      long var2 = c ^ 31893700299990L;
      long var10000 = 2043092430933956971L;
      long var10001 = 2040828753751023389L;
      class_1041 var12 = Globals.mc.method_22683();
      var10000 = 2043246880322588286L;
      int var25 = C_964CFF.Ǧ();
      var10001 = 2044731932074762805L;
      long var10002 = 2041805296571134728L;
      Integer var34 = Module_2F0796.ԍ.getValue();
      var10002 = 2044091131058474696L;
      double var7 = (double)var34.intValue();
      HudElement$SnapPoint var6 = null;
      int var4 = var25;
      var10000 = 2040145838499111433L;
      HudElement$SnapPoint[] var9;
      int var10 = (var9 = HudElement$SnapPoint.values()).length;
      int var27 = 2 & 5;
      boolean var43 = true;
      int var11 = var27;

      while (true) {
         if (var27 >= var10) {
            var29 = var6;
            break;
         }

         HudElement$SnapPoint var19 = var9[var11];
         var10002 = 2044237830088898429L;
         double var13 = var1.getStartX();
         var10001 = 2045733698369517886L;
         double var15 = var1.getStartY();
         double var28 = var13;
         if (var4 != 0) {
            var29 = var19;
            long var10003 = 2041180133220128882L;
            long var10004 = 2048851309710720536L;
            var13 += var19.x * var1.getScaledWidth();
            var10003 = 2048285111470507153L;
            var10004 = 2045425257712699955L;
            var15 += var19.y * var1.getScaledHeight();
            var10003 = 2041180133220128882L;
            var10004 = 2041313793369989887L;
            var13 -= var19.x * (double)var12.method_4486();
            var10003 = 2048285111470507153L;
            var10004 = 2047998528509568556L;
            var15 -= var19.y * (double)var12.method_4502();

            label40: {
               try {
                  if (var4 == 0) {
                     break;
                  }

                  var10001 = 2044519483306561888L;
                  if (var29 != HudElement$SnapPoint.TOP_CENTER) {
                     break label40;
                  }
               } catch (MatchException var18) {
                  var10001 = 2037123771109125353L;
                  throw a(var18);
               }

               var10001 = 2043727753553558595L;
               double var30 = Math.abs(var13);
               var10002 = 2048851309710720536L;
               double var31 = var30 - var1.getScaledWidth() / 3.0;
               var10001 = 2043727753553558595L;
               var13 = Math.abs(var31);
            }

            double var32 = var13 * var13 + var15 * var15;
            var10001 = 2041254716463605970L;
            var28 = var13 = Math.sqrt(var32);
         }

         label34: {
            try {
               double var52;
               var27 = (var52 = var28 - var7) == 0.0 ? 0 : (var52 < 0.0 ? -1 : 1);
               if (var4 == 0) {
                  continue;
               }

               if (var27 >= 0) {
                  break label34;
               }
            } catch (MatchException var17) {
               var10001 = 2037123771109125353L;
               throw a(var17);
            }

            var7 = var13;
            var6 = var19;
         }

         var27 = ++var11;
      }

      return var29;
   }

   @Override
   public boolean mouseClicked(double param1, double param3, int param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_801BC5.c J
      // 003: ldc2_w 98465329220034
      // 006: lxor
      // 007: lstore 6
      // 009: aload 0
      // 00a: astore 9
      // 00c: ldc2_w -2775054441859123982
      // 00f: lload 6
      // 011: pop2
      // 012: pop2
      // 013: invokestatic org/rusherhack/client/impl/C_964CFF.ж ()I
      // 016: bipush 5
      // 017: bipush 3
      // 018: ishr
      // 019: bipush 1
      // 01a: dup
      // 01b: pop2
      // 01c: istore 0
      // 01d: istore 8
      // 01f: aload 9
      // 021: ldc2_w -2774279176889089192
      // 024: lload 6
      // 026: pop2
      // 027: pop2
      // 028: getfield org/rusherhack/client/impl/C_801BC5.Ȏ Z
      // 02b: iload 8
      // 02d: ifne 060
      // 030: ifeq 05f
      // 033: goto 044
      // 036: ldc2_w -2787422733848057347
      // 039: lload 6
      // 03b: pop2
      // 03c: pop2
      // 03d: checkcast java/lang/MatchException
      // 040: invokestatic org/rusherhack/client/impl/C_801BC5.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 043: athrow
      // 044: aload 9
      // 046: ldc2_w -2778154211565667560
      // 049: lload 6
      // 04b: pop2
      // 04c: pop2
      // 04d: getfield org/rusherhack/client/impl/C_801BC5.ȓ Lorg/rusherhack/client/impl/C_CFB5BB;
      // 050: dload 1
      // 051: dload 3
      // 052: iload 5
      // 054: ldc2_w -2788670333300409025
      // 057: lload 6
      // 059: pop2
      // 05a: pop2
      // 05b: invokevirtual org/rusherhack/client/api/ui/ElementHandlerBase.mouseClicked (DDI)Z
      // 05e: istore 0
      // 05f: iload 0
      // 060: iload 8
      // 062: ifne 0cd
      // 065: ifne 0cc
      // 068: goto 079
      // 06b: ldc2_w -2787422733848057347
      // 06e: lload 6
      // 070: pop2
      // 071: pop2
      // 072: checkcast java/lang/MatchException
      // 075: invokestatic org/rusherhack/client/impl/C_801BC5.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 078: athrow
      // 079: aload 9
      // 07b: dload 1
      // 07c: dload 3
      // 07d: iload 5
      // 07f: ldc2_w -2777369309646250191
      // 082: lload 6
      // 084: pop2
      // 085: pop2
      // 086: invokevirtual org/rusherhack/client/api/ui/ElementHandlerBase.consumeMouseClick (DDI)Z
      // 089: iload 8
      // 08b: ifne 0cd
      // 08e: goto 09f
      // 091: ldc2_w -2787422733848057347
      // 094: lload 6
      // 096: pop2
      // 097: pop2
      // 098: checkcast java/lang/MatchException
      // 09b: invokestatic org/rusherhack/client/impl/C_801BC5.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 09e: athrow
      // 09f: ifeq 0cc
      // 0a2: goto 0b3
      // 0a5: ldc2_w -2787422733848057347
      // 0a8: lload 6
      // 0aa: pop2
      // 0ab: pop2
      // 0ac: checkcast java/lang/MatchException
      // 0af: invokestatic org/rusherhack/client/impl/C_801BC5.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0b2: athrow
      // 0b3: bipush 5
      // 0b4: bipush 2
      // 0b5: ishr
      // 0b6: dup
      // 0b7: dup
      // 0b8: pop2
      // 0b9: istore 0
      // 0ba: aload 9
      // 0bc: bipush 3
      // 0bd: bipush 4
      // 0be: iand
      // 0bf: bipush 1
      // 0c0: dup
      // 0c1: pop2
      // 0c2: ldc2_w -2774279176889089192
      // 0c5: lload 6
      // 0c7: pop2
      // 0c8: pop2
      // 0c9: putfield org/rusherhack/client/impl/C_801BC5.Ȏ Z
      // 0cc: iload 0
      // 0cd: iload 8
      // 0cf: ifne 149
      // 0d2: ifne 148
      // 0d5: goto 0e6
      // 0d8: ldc2_w -2787422733848057347
      // 0db: lload 6
      // 0dd: pop2
      // 0de: pop2
      // 0df: checkcast java/lang/MatchException
      // 0e2: invokestatic org/rusherhack/client/impl/C_801BC5.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0e5: athrow
      // 0e6: aload 9
      // 0e8: ldc2_w -2774279176889089192
      // 0eb: lload 6
      // 0ed: pop2
      // 0ee: pop2
      // 0ef: getfield org/rusherhack/client/impl/C_801BC5.Ȏ Z
      // 0f2: iload 8
      // 0f4: ifne 149
      // 0f7: goto 108
      // 0fa: ldc2_w -2787422733848057347
      // 0fd: lload 6
      // 0ff: pop2
      // 100: pop2
      // 101: checkcast java/lang/MatchException
      // 104: invokestatic org/rusherhack/client/impl/C_801BC5.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 107: athrow
      // 108: ifne 148
      // 10b: goto 11c
      // 10e: ldc2_w -2787422733848057347
      // 111: lload 6
      // 113: pop2
      // 114: pop2
      // 115: checkcast java/lang/MatchException
      // 118: invokestatic org/rusherhack/client/impl/C_801BC5.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 11b: athrow
      // 11c: aload 9
      // 11e: dup
      // 11f: ldc2_w -2778154211565667560
      // 122: lload 6
      // 124: pop2
      // 125: pop2
      // 126: getfield org/rusherhack/client/impl/C_801BC5.ȓ Lorg/rusherhack/client/impl/C_CFB5BB;
      // 129: dload 1
      // 12a: dload 3
      // 12b: iload 5
      // 12d: ldc2_w -2788670333300409025
      // 130: lload 6
      // 132: pop2
      // 133: pop2
      // 134: invokevirtual org/rusherhack/client/api/ui/ElementHandlerBase.mouseClicked (DDI)Z
      // 137: istore 0
      // 138: bipush 3
      // 139: bipush 5
      // 13a: iand
      // 13b: dup
      // 13c: dup
      // 13d: pop2
      // 13e: ldc2_w -2774279176889089192
      // 141: lload 6
      // 143: pop2
      // 144: pop2
      // 145: putfield org/rusherhack/client/impl/C_801BC5.Ȏ Z
      // 148: iload 0
      // 149: ireturn
   }

   public C_801BC5(C_632E92 var1) {
      long var2 = c ^ 111370403236081L;
      int var10004 = 3 & 4;
      int var10008 = 5 >> 2;
      super((boolean)(5 >> 2));
      boolean var10010 = true;
      this.К = new HashMap<>(5);
      boolean var10006 = true;
      long var10005 = -7472321642582441365L;
      this.Ȏ = (boolean)var10004;
      long var10003 = -7458502886362864311L;
      this.ʳ = null;
      this.ȓ = new C_CFB5BB(this, var1);
   }

   private ElementBase ǫ(double param1, double param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_801BC5.c J
      // 003: ldc2_w 73652694625988
      // 006: lxor
      // 007: lstore 5
      // 009: ldc2_w 9099890056420912236
      // 00c: lload 5
      // 00e: invokedynamic N (JJ)I bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: istore 7
      // 015: aload 0
      // 016: astore 8
      // 018: aload 8
      // 01a: dup
      // 01b: ldc2_w 9111934368247766046
      // 01e: lload 5
      // 020: invokedynamic à (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_CFB5BB; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 025: ldc2_w 9111997169269277832
      // 028: lload 5
      // 02a: invokedynamic û (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02f: fstore 0
      // 030: ldc2_w 9111934368247766046
      // 033: lload 5
      // 035: invokedynamic à (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_CFB5BB; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03a: aload 8
      // 03c: dup_x1
      // 03d: ldc2_w 9111934368247766046
      // 040: lload 5
      // 042: invokedynamic à (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_CFB5BB; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 047: ldc2_w 9110846165393778989
      // 04a: lload 5
      // 04c: invokedynamic à (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_C07718; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 051: dload 1
      // 052: fload 0
      // 053: f2d
      // 054: ddiv
      // 055: dload 3
      // 056: fload 0
      // 057: f2d
      // 058: ddiv
      // 059: ldc2_w 9111829573813219774
      // 05c: lload 5
      // 05e: invokedynamic û (Ljava/lang/Object;Ljava/lang/Object;DDJJ)Z bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 063: istore 0
      // 064: iload 7
      // 066: ifeq 0ba
      // 069: ldc2_w 9113558006838649950
      // 06c: lload 5
      // 06e: invokedynamic à (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 073: ifeq 0b8
      // 076: goto 084
      // 079: ldc2_w 9103761370664980219
      // 07c: lload 5
      // 07e: invokedynamic N (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 083: athrow
      // 084: iload 0
      // 085: ifeq 0b8
      // 088: goto 096
      // 08b: ldc2_w 9103761370664980219
      // 08e: lload 5
      // 090: invokedynamic N (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: athrow
      // 096: aload 8
      // 098: ldc2_w 9111934368247766046
      // 09b: lload 5
      // 09d: invokedynamic à (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_CFB5BB; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2: ldc2_w 9110846165393778989
      // 0a5: lload 5
      // 0a7: invokedynamic à (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_C07718; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac: areturn
      // 0ad: ldc2_w 9103761370664980219
      // 0b0: lload 5
      // 0b2: invokedynamic N (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b7: athrow
      // 0b8: aload 8
      // 0ba: ldc2_w 9101651488807775902
      // 0bd: lload 5
      // 0bf: invokedynamic û (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: ldc2_w 9100704518953759069
      // 0c7: lload 5
      // 0c9: invokedynamic N (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce: ldc2_w 9098877856877962301
      // 0d1: lload 5
      // 0d3: invokedynamic û (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: astore 9
      // 0da: aload 9
      // 0dc: ldc2_w 9113949451530111950
      // 0df: lload 5
      // 0e1: invokedynamic û (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e6: ifeq 155
      // 0e9: aload 9
      // 0eb: ldc2_w 9114549375949182007
      // 0ee: lload 5
      // 0f0: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5: checkcast org/rusherhack/client/api/feature/hud/HudElement
      // 0f8: goto 106
      // 0fb: ldc2_w 9103761370664980219
      // 0fe: lload 5
      // 100: invokedynamic N (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: athrow
      // 106: astore 10
      // 108: aload 8
      // 10a: aload 10
      // 10c: ldc2_w 9100990988043145313
      // 10f: lload 5
      // 111: invokedynamic û (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 116: iload 7
      // 118: ifeq 161
      // 11b: iload 7
      // 11d: ifeq 14a
      // 120: ifne 141
      // 123: goto 131
      // 126: ldc2_w 9103761370664980219
      // 129: lload 5
      // 12b: invokedynamic N (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 130: athrow
      // 131: aload 9
      // 133: goto 0dc
      // 136: ldc2_w 9103761370664980219
      // 139: lload 5
      // 13b: invokedynamic N (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 140: athrow
      // 141: aload 8
      // 143: aload 10
      // 145: dload 1
      // 146: dload 3
      // 147: invokespecial org/rusherhack/client/api/ui/hud/HudHandlerBase.isElementHovered (Lorg/rusherhack/client/api/feature/hud/HudElement;DD)Z
      // 14a: ifeq 0da
      // 14d: aload 10
      // 14f: iload 7
      // 151: ifeq 106
      // 154: areturn
      // 155: aload 8
      // 157: ldc2_w 9113558006838649950
      // 15a: lload 5
      // 15c: invokedynamic à (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 161: iload 7
      // 163: ifeq 178
      // 166: ifne 19d
      // 169: goto 177
      // 16c: ldc2_w 9103761370664980219
      // 16f: lload 5
      // 171: invokedynamic N (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 176: athrow
      // 177: iload 0
      // 178: ifeq 19d
      // 17b: aload 8
      // 17d: ldc2_w 9111934368247766046
      // 180: lload 5
      // 182: invokedynamic à (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_CFB5BB; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 187: ldc2_w 9110846165393778989
      // 18a: lload 5
      // 18c: invokedynamic à (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_C07718; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 191: areturn
      // 192: ldc2_w 9103761370664980219
      // 195: lload 5
      // 197: invokedynamic N (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19c: athrow
      // 19d: aconst_null
      // 19e: areturn
   }

   @Override
   public void setDefaultPositions() {
      super.setDefaultPositions();
   }

   private void ս(HudElement param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_801BC5.c J
      // 003: ldc2_w 137408842665066
      // 006: lxor
      // 007: lstore 2
      // 008: aload 0
      // 009: astore 5
      // 00b: ldc2_w -2529083157513807401
      // 00e: lload 2
      // 00f: pop2
      // 010: pop2
      // 011: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 014: ldc2_w -2527052613370290271
      // 017: lload 2
      // 018: pop2
      // 019: pop2
      // 01a: invokevirtual net/minecraft/class_310.method_22683 ()Lnet/minecraft/class_1041;
      // 01d: astore 0
      // 01e: ldc2_w -2528925331174109502
      // 021: lload 2
      // 022: pop2
      // 023: pop2
      // 024: invokestatic org/rusherhack/client/impl/C_964CFF.Ǧ ()I
      // 027: aload 1
      // 028: dup
      // 029: ldc2_w -2529637888537559022
      // 02c: lload 2
      // 02d: pop2
      // 02e: pop2
      // 02f: invokevirtual org/rusherhack/client/api/feature/hud/HudElement.getX ()D
      // 032: dstore 6
      // 034: ldc2_w -2534459170664108913
      // 037: lload 2
      // 038: pop2
      // 039: pop2
      // 03a: invokevirtual org/rusherhack/client/api/feature/hud/HudElement.getY ()D
      // 03d: dstore 8
      // 03f: istore 4
      // 041: dload 6
      // 043: dconst_0
      // 044: dcmpg
      // 045: iload 4
      // 047: ifeq 088
      // 04a: ifge 07a
      // 04d: goto 05d
      // 050: ldc2_w -2523932515012809643
      // 053: lload 2
      // 054: pop2
      // 055: pop2
      // 056: checkcast java/lang/MatchException
      // 059: invokestatic org/rusherhack/client/impl/C_801BC5.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 05c: athrow
      // 05d: dload 8
      // 05f: aload 1
      // 060: dconst_0
      // 061: ldc2_w -2528421321078576707
      // 064: lload 2
      // 065: pop2
      // 066: pop2
      // 067: invokevirtual org/rusherhack/client/api/feature/hud/HudElement.setX (D)V
      // 06a: goto 0b2
      // 06d: ldc2_w -2523932515012809643
      // 070: lload 2
      // 071: pop2
      // 072: pop2
      // 073: checkcast java/lang/MatchException
      // 076: invokestatic org/rusherhack/client/impl/C_801BC5.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 079: athrow
      // 07a: dload 6
      // 07c: aload 0
      // 07d: ldc2_w -2528676713282362813
      // 080: lload 2
      // 081: pop2
      // 082: pop2
      // 083: invokevirtual net/minecraft/class_1041.method_4486 ()I
      // 086: i2d
      // 087: dcmpl
      // 088: ifle 0b0
      // 08b: aload 1
      // 08c: aload 0
      // 08d: ldc2_w -2528676713282362813
      // 090: lload 2
      // 091: pop2
      // 092: pop2
      // 093: invokevirtual net/minecraft/class_1041.method_4486 ()I
      // 096: i2d
      // 097: ldc2_w -2528421321078576707
      // 09a: lload 2
      // 09b: pop2
      // 09c: pop2
      // 09d: invokevirtual org/rusherhack/client/api/feature/hud/HudElement.setX (D)V
      // 0a0: goto 0b0
      // 0a3: ldc2_w -2523932515012809643
      // 0a6: lload 2
      // 0a7: pop2
      // 0a8: pop2
      // 0a9: checkcast java/lang/MatchException
      // 0ac: invokestatic org/rusherhack/client/impl/C_801BC5.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0af: athrow
      // 0b0: dload 8
      // 0b2: dconst_0
      // 0b3: dcmpg
      // 0b4: iload 4
      // 0b6: ifeq 0f3
      // 0b9: ifge 0e5
      // 0bc: goto 0cc
      // 0bf: ldc2_w -2523932515012809643
      // 0c2: lload 2
      // 0c3: pop2
      // 0c4: pop2
      // 0c5: checkcast java/lang/MatchException
      // 0c8: invokestatic org/rusherhack/client/impl/C_801BC5.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0cb: athrow
      // 0cc: aload 1
      // 0cd: dconst_0
      // 0ce: ldc2_w -2533461243781673573
      // 0d1: lload 2
      // 0d2: pop2
      // 0d3: pop2
      // 0d4: invokevirtual org/rusherhack/client/api/feature/hud/HudElement.setY (D)V
      // 0d7: return
      // 0d8: ldc2_w -2523932515012809643
      // 0db: lload 2
      // 0dc: pop2
      // 0dd: pop2
      // 0de: checkcast java/lang/MatchException
      // 0e1: invokestatic org/rusherhack/client/impl/C_801BC5.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0e4: athrow
      // 0e5: dload 8
      // 0e7: aload 0
      // 0e8: ldc2_w -2533395501765024112
      // 0eb: lload 2
      // 0ec: pop2
      // 0ed: pop2
      // 0ee: invokevirtual net/minecraft/class_1041.method_4502 ()I
      // 0f1: i2d
      // 0f2: dcmpl
      // 0f3: ifle 11b
      // 0f6: aload 1
      // 0f7: aload 0
      // 0f8: ldc2_w -2533395501765024112
      // 0fb: lload 2
      // 0fc: pop2
      // 0fd: pop2
      // 0fe: invokevirtual net/minecraft/class_1041.method_4502 ()I
      // 101: i2d
      // 102: ldc2_w -2533461243781673573
      // 105: lload 2
      // 106: pop2
      // 107: pop2
      // 108: invokevirtual org/rusherhack/client/api/feature/hud/HudElement.setY (D)V
      // 10b: goto 11b
      // 10e: ldc2_w -2523932515012809643
      // 111: lload 2
      // 112: pop2
      // 113: pop2
      // 114: checkcast java/lang/MatchException
      // 117: invokestatic org/rusherhack/client/impl/C_801BC5.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 11a: athrow
      // 11b: return
   }

   @Override
   public void render(RenderContext param1, double param2, double param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_801BC5.c J
      // 003: ldc2_w 106553984874992
      // 006: lxor
      // 007: lstore 6
      // 009: aload 0
      // 00a: astore 13
      // 00c: ldc2_w -6246703975856372544
      // 00f: lload 6
      // 011: invokedynamic N (JJ)I bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 016: aload 13
      // 018: ldc2_w -6236532890510077736
      // 01b: lload 6
      // 01d: invokedynamic û (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/IRenderer2D; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 022: astore 9
      // 024: ldc2_w -6233834738589881267
      // 027: lload 6
      // 029: invokedynamic Ò (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02e: ldc2_w -6236351781950182853
      // 031: lload 6
      // 033: invokedynamic û (Ljava/lang/Object;JJ)Lnet/minecraft/class_1041; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 038: astore 10
      // 03a: aload 1
      // 03b: dup
      // 03c: ldc2_w -6236856341823418914
      // 03f: lload 6
      // 041: invokedynamic û (Ljava/lang/Object;JJ)Lnet/minecraft/class_332; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 046: astore 11
      // 048: ldc2_w -6235557552493237135
      // 04b: lload 6
      // 04d: invokedynamic û (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 052: astore 12
      // 054: istore 8
      // 056: ldc2_w -6250062298287224532
      // 059: lload 6
      // 05b: invokedynamic Ò (JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 060: ldc2_w -6236483890179635666
      // 063: lload 6
      // 065: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06a: checkcast java/lang/Boolean
      // 06d: ldc2_w -6250450999158881140
      // 070: lload 6
      // 072: invokedynamic û (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: iload 8
      // 079: ifne 0bc
      // 07c: ifeq 1e3
      // 07f: goto 08d
      // 082: ldc2_w -6241095532623619633
      // 085: lload 6
      // 087: invokedynamic N (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: athrow
      // 08d: ldc2_w -6242886347135032841
      // 090: lload 6
      // 092: invokedynamic Ò (JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 097: ldc2_w -6236483890179635666
      // 09a: lload 6
      // 09c: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a1: checkcast java/lang/Boolean
      // 0a4: ldc2_w -6250450999158881140
      // 0a7: lload 6
      // 0a9: invokedynamic û (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae: goto 0bc
      // 0b1: ldc2_w -6241095532623619633
      // 0b4: lload 6
      // 0b6: invokedynamic N (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bb: athrow
      // 0bc: ifne 1e3
      // 0bf: aload 13
      // 0c1: dup
      // 0c2: dup_x1
      // 0c3: dup2
      // 0c4: ldc2_w -6250932431813276886
      // 0c7: lload 6
      // 0c9: invokedynamic à (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_CFB5BB; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce: ldc2_w -6250869630807518276
      // 0d1: lload 6
      // 0d3: invokedynamic û (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: fstore 0
      // 0d9: ldc2_w -6234451609440819436
      // 0dc: lload 6
      // 0de: invokedynamic Ò (JJ)Lorg/rusherhack/client/impl/render/C_B3684F; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: ldc2_w -6248642508928401544
      // 0e6: lload 6
      // 0e8: invokedynamic û (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: ldc2_w -6250932431813276886
      // 0f0: lload 6
      // 0f2: invokedynamic à (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_CFB5BB; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f7: ldc2_w -6249843696215294439
      // 0fa: lload 6
      // 0fc: invokedynamic à (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_C07718; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: ldc2_w -6234312312399914053
      // 104: lload 6
      // 106: invokedynamic û (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10b: d2f
      // 10c: fload 0
      // 10d: fmul
      // 10e: fstore 14
      // 110: ldc2_w -6250932431813276886
      // 113: lload 6
      // 115: invokedynamic à (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_CFB5BB; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11a: ldc2_w -6249843696215294439
      // 11d: lload 6
      // 11f: invokedynamic à (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_C07718; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 124: ldc2_w -6234089325862866117
      // 127: lload 6
      // 129: invokedynamic û (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12e: d2f
      // 12f: fload 0
      // 130: fmul
      // 131: fstore 15
      // 133: ldc2_w -6250932431813276886
      // 136: lload 6
      // 138: invokedynamic à (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_CFB5BB; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13d: ldc2_w -6249843696215294439
      // 140: lload 6
      // 142: invokedynamic à (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_C07718; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 147: ldc2_w -6249614759351482428
      // 14a: lload 6
      // 14c: invokedynamic û (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 151: d2f
      // 152: fload 0
      // 153: fmul
      // 154: fstore 16
      // 156: ldc2_w -6250932431813276886
      // 159: lload 6
      // 15b: invokedynamic à (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_CFB5BB; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 160: ldc2_w -6249843696215294439
      // 163: lload 6
      // 165: invokedynamic à (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_C07718; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16a: ldc2_w -6250305425219022167
      // 16d: lload 6
      // 16f: invokedynamic û (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 174: d2f
      // 175: fload 0
      // 176: fmul
      // 177: fstore 17
      // 179: ldc2_w -6234451609440819436
      // 17c: lload 6
      // 17e: invokedynamic Ò (JJ)Lorg/rusherhack/client/impl/render/C_B3684F; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 183: fload 15
      // 185: fload 14
      // 187: dup_x1
      // 188: fload 16
      // 18a: fadd
      // 18b: fload 15
      // 18d: fload 17
      // 18f: fadd
      // 190: ldc2_w -6250619342602123809
      // 193: lload 6
      // 195: invokedynamic û (Ljava/lang/Object;FFFFJJ)V bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19a: ldc2_w -6234451609440819436
      // 19d: lload 6
      // 19f: invokedynamic Ò (JJ)Lorg/rusherhack/client/impl/render/C_B3684F; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a4: ldc2_w -6235282705793132377
      // 1a7: lload 6
      // 1a9: invokedynamic û (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ae: ldc2_w -6234451609440819436
      // 1b1: lload 6
      // 1b3: invokedynamic Ò (JJ)Lorg/rusherhack/client/impl/render/C_B3684F; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b8: ldc2_w -6233643178943275129
      // 1bb: lload 6
      // 1bd: invokedynamic Ò (JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c2: ldc2_w -6236483890179635666
      // 1c5: lload 6
      // 1c7: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cc: checkcast java/lang/Integer
      // 1cf: ldc2_w -6235110653019554834
      // 1d2: lload 6
      // 1d4: invokedynamic û (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d9: ldc2_w -6248439242021889184
      // 1dc: lload 6
      // 1de: invokedynamic û (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e3: ldc2_w -6249355082204056992
      // 1e6: lload 6
      // 1e8: invokedynamic Ò (JJ)Lorg/rusherhack/client/C_D4316F; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ed: ldc2_w -6249918780954274802
      // 1f0: lload 6
      // 1f2: invokedynamic û (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_B4FC8B; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f7: ldc2_w -6234342863086048525
      // 1fa: lload 6
      // 1fc: invokedynamic û (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/ui/panel/PanelHandlerBase; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 201: ldc2_w -6233509979300251965
      // 204: lload 6
      // 206: invokedynamic û (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/font/IFontRenderer; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20b: astore 0
      // 20c: aload 9
      // 20e: aload 11
      // 210: aload 0
      // 211: dup_x2
      // 212: ldc2_w -6249989684756947830
      // 215: lload 6
      // 217: invokedynamic û (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21c: ldc2_w -6247923513721032145
      // 21f: lload 6
      // 221: invokedynamic Ò (JJ)Lorg/rusherhack/client/impl/Module_704912; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 226: ldc2_w -6235514796489178972
      // 229: lload 6
      // 22b: invokedynamic à (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 230: ldc2_w -6236483890179635666
      // 233: lload 6
      // 235: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23a: checkcast java/lang/Boolean
      // 23d: ldc2_w -6250450999158881140
      // 240: lload 6
      // 242: invokedynamic û (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 247: ldc2_w -6250387643208494892
      // 24a: lload 6
      // 24c: invokedynamic û (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 251: ldc2_w -6249266531873499373
      // 254: lload 6
      // 256: invokedynamic Ò (JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25b: ldc2_w -6236483890179635666
      // 25e: lload 6
      // 260: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 265: checkcast java/lang/Integer
      // 268: ldc2_w -6235110653019554834
      // 26b: lload 6
      // 26d: invokedynamic û (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 272: i2d
      // 273: dstore 14
      // 275: ldc2_w -6235089442016253587
      // 278: lload 6
      // 27a: invokedynamic Ò (JJ)Lorg/rusherhack/client/api/setting/ColorSetting; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27f: ldc2_w -6247454677836975434
      // 282: lload 6
      // 284: invokedynamic û (Ljava/lang/Object;JJ)Ljava/awt/Color; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 289: ldc2_w -6248781583019791230
      // 28c: lload 6
      // 28e: invokedynamic û (Ljava/lang/Object;JJ)Ljava/awt/Color; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 293: ldc2_w -6233784002414814587
      // 296: lload 6
      // 298: invokedynamic û (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29d: istore 16
      // 29f: ldc2_w -6235673229344860369
      // 2a2: lload 6
      // 2a4: invokedynamic N (JJ)[Lorg/rusherhack/client/api/feature/hud/HudElement$SnapPoint; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a9: dup
      // 2aa: astore 17
      // 2ac: arraylength
      // 2ad: istore 18
      // 2af: bipush 3
      // 2b0: bipush 3
      // 2b1: ixor
      // 2b2: bipush 1
      // 2b3: dup
      // 2b4: pop2
      // 2b5: dup
      // 2b6: istore 19
      // 2b8: iload 18
      // 2ba: if_icmpge 351
      // 2bd: aload 17
      // 2bf: iload 19
      // 2c1: aaload
      // 2c2: astore 20
      // 2c4: aload 12
      // 2c6: aload 20
      // 2c8: dup
      // 2c9: ldc2_w -6235858838463173292
      // 2cc: lload 6
      // 2ce: invokedynamic à (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d3: aload 10
      // 2d5: ldc2_w -6236841184251357223
      // 2d8: lload 6
      // 2da: invokedynamic û (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2df: i2d
      // 2e0: dmul
      // 2e1: dstore 21
      // 2e3: ldc2_w -6248034626901872201
      // 2e6: lload 6
      // 2e8: invokedynamic à (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ed: aload 10
      // 2ef: ldc2_w -6247180808787700982
      // 2f2: lload 6
      // 2f4: invokedynamic û (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f9: i2d
      // 2fa: dmul
      // 2fb: dstore 23
      // 2fd: ldc2_w -6234156508244441057
      // 300: lload 6
      // 302: invokedynamic û (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 307: aload 12
      // 309: dload 21
      // 30b: d2f
      // 30c: dload 23
      // 30e: d2f
      // 30f: ldc2_w -6236111049957800580
      // 312: lload 6
      // 314: invokedynamic û (Ljava/lang/Object;FFJJ)Lorg/joml/Matrix3x2f; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 319: aload 12
      // 31b: aload 9
      // 31d: dconst_0
      // 31e: dup2
      // 31f: dload 14
      // 321: iinc 19 1
      // 324: iload 16
      // 326: ldc2_w -6235321132474906198
      // 329: lload 6
      // 32b: invokedynamic û (Ljava/lang/Object;DDDIJJ)V bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 330: ldc2_w -6247771389998109461
      // 333: lload 6
      // 335: invokedynamic û (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33a: pop
      // 33b: pop2
      // 33c: iload 19
      // 33e: iload 8
      // 340: ifne 35d
      // 343: goto 2b8
      // 346: ldc2_w -6241095532623619633
      // 349: lload 6
      // 34b: invokedynamic N (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 350: athrow
      // 351: aload 13
      // 353: ldc2_w -6247057088450579606
      // 356: lload 6
      // 358: invokedynamic à (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35d: iload 8
      // 35f: ifne 3c2
      // 362: ifne 39b
      // 365: goto 373
      // 368: ldc2_w -6241095532623619633
      // 36b: lload 6
      // 36d: invokedynamic N (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 372: athrow
      // 373: aload 13
      // 375: ldc2_w -6250932431813276886
      // 378: lload 6
      // 37a: invokedynamic à (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_CFB5BB; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37f: aload 1
      // 380: dload 2
      // 381: dload 4
      // 383: ldc2_w -6237445227486006251
      // 386: lload 6
      // 388: invokedynamic û (Ljava/lang/Object;Ljava/lang/Object;DDJJ)V bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38d: goto 39b
      // 390: ldc2_w -6241095532623619633
      // 393: lload 6
      // 395: invokedynamic N (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39a: athrow
      // 39b: aload 9
      // 39d: ldc2_w -6248917708966974107
      // 3a0: lload 6
      // 3a2: invokedynamic û (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a7: aload 13
      // 3a9: dup
      // 3aa: aload 1
      // 3ab: dload 2
      // 3ac: dload 4
      // 3ae: ldc2_w -6248321892894278864
      // 3b1: lload 6
      // 3b3: invokedynamic û (Ljava/lang/Object;Ljava/lang/Object;DDJJ)V bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b8: ldc2_w -6247057088450579606
      // 3bb: lload 6
      // 3bd: invokedynamic à (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c2: iload 8
      // 3c4: ifne 3f2
      // 3c7: ifeq 497
      // 3ca: goto 3d8
      // 3cd: ldc2_w -6241095532623619633
      // 3d0: lload 6
      // 3d2: invokedynamic N (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d7: athrow
      // 3d8: aload 9
      // 3da: ldc2_w -6236240904232975303
      // 3dd: lload 6
      // 3df: invokedynamic û (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e4: goto 3f2
      // 3e7: ldc2_w -6241095532623619633
      // 3ea: lload 6
      // 3ec: invokedynamic N (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f1: athrow
      // 3f2: dup
      // 3f3: istore 17
      // 3f5: iload 8
      // 3f7: ifne 47a
      // 3fa: ifne 45e
      // 3fd: goto 40b
      // 400: ldc2_w -6241095532623619633
      // 403: lload 6
      // 405: invokedynamic N (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40a: athrow
      // 40b: aload 9
      // 40d: aload 11
      // 40f: aload 0
      // 410: dup_x2
      // 411: ldc2_w -6249989684756947830
      // 414: lload 6
      // 416: invokedynamic û (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41b: ldc2_w -6247923513721032145
      // 41e: lload 6
      // 420: invokedynamic Ò (JJ)Lorg/rusherhack/client/impl/Module_704912; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 425: ldc2_w -6235514796489178972
      // 428: lload 6
      // 42a: invokedynamic à (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42f: ldc2_w -6236483890179635666
      // 432: lload 6
      // 434: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 439: checkcast java/lang/Boolean
      // 43c: ldc2_w -6250450999158881140
      // 43f: lload 6
      // 441: invokedynamic û (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 446: ldc2_w -6250387643208494892
      // 449: lload 6
      // 44b: invokedynamic û (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 450: goto 45e
      // 453: ldc2_w -6241095532623619633
      // 456: lload 6
      // 458: invokedynamic N (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45d: athrow
      // 45e: aload 13
      // 460: ldc2_w -6250932431813276886
      // 463: lload 6
      // 465: invokedynamic à (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_CFB5BB; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46a: aload 1
      // 46b: dload 2
      // 46c: dload 4
      // 46e: ldc2_w -6237445227486006251
      // 471: lload 6
      // 473: invokedynamic û (Ljava/lang/Object;Ljava/lang/Object;DDJJ)V bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 478: iload 17
      // 47a: ifne 497
      // 47d: aload 9
      // 47f: ldc2_w -6248917708966974107
      // 482: lload 6
      // 484: invokedynamic û (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 489: goto 497
      // 48c: ldc2_w -6241095532623619633
      // 48f: lload 6
      // 491: invokedynamic N (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 496: athrow
      // 497: return
   }

   @Override
   public void renderHudElement(HudElement var1, RenderContext var2, double var3, double var5) {
      long var7 = c ^ 95008683454257L;
      e<"û">(var2, -4631969875951355216L, var7);
      HudElement$SnapPoint var12 = e<"û">(var1, -4644607656858063224L, var7);
      e<"û">(e<"à">(this, -4632643060624783039L, var7), var12, e<"N">(0.0, -4639345388132067462L, var7), -4633724252321869868L, var7);
      double var10 = e<"û">((Double)e<"û">(e<"à">(this, -4632643060624783039L, var7), var12, -4632060745928799073L, var7), -4633835443423086597L, var7);
      e<"û">(this, var1, var12, var10, -4647237327536074178L, var7);
      e<"û">(
         e<"à">(this, -4632643060624783039L, var7),
         var12,
         e<"N">(var10 + e<"û">(var1, -4646162277262857772L, var7), -4639345388132067462L, var7),
         -4630433129034913236L,
         var7
      );
      super.renderHudElement(var1, var2, var3, var5);
   }

   public boolean ı(HudElement param1, double param2, double param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_801BC5.c J
      // 003: ldc2_w 127477513919671
      // 006: lxor
      // 007: lstore 6
      // 009: aload 0
      // 00a: aload 1
      // 00b: astore 0
      // 00c: astore 1
      // 00d: ldc2_w 5492839890566503967
      // 010: lload 6
      // 012: invokedynamic N (JJ)I bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 017: aload 1
      // 018: aload 0
      // 019: dload 2
      // 01a: dload 4
      // 01c: invokespecial org/rusherhack/client/api/ui/hud/HudHandlerBase.consumeElementMouseMove (Lorg/rusherhack/client/api/ui/ElementBase;DD)Z
      // 01f: istore 2
      // 020: istore 8
      // 022: ldc2_w 5493242885419157770
      // 025: lload 6
      // 027: invokedynamic Ò (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02c: ldc2_w 5490754365993635708
      // 02f: lload 6
      // 031: invokedynamic û (Ljava/lang/Object;JJ)Lnet/minecraft/class_1041; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 036: astore 3
      // 037: ldc2_w 5480131339415485512
      // 03a: lload 6
      // 03c: invokedynamic Ò (JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 041: ldc2_w 5491187465796477801
      // 044: lload 6
      // 046: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04b: checkcast java/lang/Boolean
      // 04e: ldc2_w 5478344135043949003
      // 051: lload 6
      // 053: invokedynamic û (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 058: iload 8
      // 05a: ifeq 12f
      // 05d: ifne 11d
      // 060: goto 06e
      // 063: ldc2_w 5486580304128048264
      // 066: lload 6
      // 068: invokedynamic N (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d: athrow
      // 06e: aload 0
      // 06f: ldc2_w 5491493826778299830
      // 072: lload 6
      // 074: invokedynamic û (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: iload 8
      // 07b: ifeq 133
      // 07e: goto 08c
      // 081: ldc2_w 5486580304128048264
      // 084: lload 6
      // 086: invokedynamic N (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: athrow
      // 08c: ifeq 132
      // 08f: goto 09d
      // 092: ldc2_w 5486580304128048264
      // 095: lload 6
      // 097: invokedynamic N (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: athrow
      // 09d: aload 3
      // 09e: sipush 24758
      // 0a1: ldc2_w 7564482283947819646
      // 0a4: lload 6
      // 0a6: lxor
      // 0a7: invokedynamic j (IJ)I bsm=org/rusherhack/client/impl/C_801BC5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac: bipush 1
      // 0ad: dup
      // 0ae: pop2
      // 0af: ldc2_w 5479544974072185660
      // 0b2: lload 6
      // 0b4: invokedynamic N (Ljava/lang/Object;IJJ)Z bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: iload 8
      // 0bb: ifeq 133
      // 0be: goto 0cc
      // 0c1: ldc2_w 5486580304128048264
      // 0c4: lload 6
      // 0c6: invokedynamic N (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: athrow
      // 0cc: ifne 132
      // 0cf: goto 0dd
      // 0d2: ldc2_w 5486580304128048264
      // 0d5: lload 6
      // 0d7: invokedynamic N (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: athrow
      // 0dd: aload 3
      // 0de: sipush 25288
      // 0e1: ldc2_w 662486735839526926
      // 0e4: lload 6
      // 0e6: lxor
      // 0e7: invokedynamic j (IJ)I bsm=org/rusherhack/client/impl/C_801BC5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: bipush 1
      // 0ed: dup
      // 0ee: pop2
      // 0ef: ldc2_w 5479544974072185660
      // 0f2: lload 6
      // 0f4: invokedynamic N (Ljava/lang/Object;IJJ)Z bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f9: iload 8
      // 0fb: ifeq 133
      // 0fe: goto 10c
      // 101: ldc2_w 5486580304128048264
      // 104: lload 6
      // 106: invokedynamic N (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10b: athrow
      // 10c: ifne 132
      // 10f: goto 11d
      // 112: ldc2_w 5486580304128048264
      // 115: lload 6
      // 117: invokedynamic N (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11c: athrow
      // 11d: bipush 1
      // 11e: dup
      // 11f: dup
      // 120: pop2
      // 121: goto 12f
      // 124: ldc2_w 5486580304128048264
      // 127: lload 6
      // 129: invokedynamic N (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12e: athrow
      // 12f: goto 136
      // 132: bipush 0
      // 133: bipush 1
      // 134: dup
      // 135: pop2
      // 136: istore 4
      // 138: iload 4
      // 13a: iload 8
      // 13c: ifeq 16b
      // 13f: ifeq 16a
      // 142: goto 150
      // 145: ldc2_w 5486580304128048264
      // 148: lload 6
      // 14a: invokedynamic N (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14f: athrow
      // 150: aload 1
      // 151: aload 0
      // 152: ldc2_w 5492270407252105063
      // 155: lload 6
      // 157: invokedynamic û (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15c: goto 16a
      // 15f: ldc2_w 5486580304128048264
      // 162: lload 6
      // 164: invokedynamic N (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 169: athrow
      // 16a: iload 2
      // 16b: ireturn
   }

   public void á(RenderContext var1, int var2) {
   }

   @Override
   public void renderHudElementBackground(HudElement param1, RenderContext param2, IRenderer2D param3, double param4, double param6, int param8) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_801BC5.c J
      // 003: ldc2_w 137821765859085
      // 006: lxor
      // 007: lstore 9
      // 009: aload 0
      // 00a: aload 1
      // 00b: astore 0
      // 00c: astore 1
      // 00d: ldc2_w 2846400784487527845
      // 010: lload 9
      // 012: pop2
      // 013: pop2
      // 014: invokestatic org/rusherhack/client/impl/C_964CFF.Ǧ ()I
      // 017: aload 0
      // 018: ldc2_w 2862665179552826776
      // 01b: lload 9
      // 01d: pop2
      // 01e: pop2
      // 01f: invokevirtual org/rusherhack/client/api/feature/hud/HudElement.getFontRenderer ()Lorg/rusherhack/client/api/render/font/IFontRenderer;
      // 022: ldc2_w 2862027783114554578
      // 025: lload 9
      // 027: pop2
      // 028: pop2
      // 029: getstatic org/rusherhack/client/impl/Module_704912.ը Lorg/rusherhack/client/impl/Module_704912;
      // 02c: ldc2_w 2863211337397591947
      // 02f: lload 9
      // 031: pop2
      // 032: pop2
      // 033: getfield org/rusherhack/client/impl/Module_704912.Ɇ Lorg/rusherhack/core/setting/BooleanSetting;
      // 036: ldc2_w 2850377524228786387
      // 039: lload 9
      // 03b: pop2
      // 03c: pop2
      // 03d: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 040: checkcast java/lang/Boolean
      // 043: ldc2_w 2863429951127407217
      // 046: lload 9
      // 048: pop2
      // 049: pop2
      // 04a: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 04d: ldc2_w 2864065328304791081
      // 050: lload 9
      // 052: pop2
      // 053: pop2
      // 054: invokeinterface org/rusherhack/client/api/render/font/IFontRenderer.setDefaultShadowState (Z)V 2
      // 059: istore 11
      // 05b: ldc2_w 2860099925840309846
      // 05e: lload 9
      // 060: pop2
      // 061: pop2
      // 062: getstatic org/rusherhack/client/impl/Module_2F0796.Ԉ Lorg/rusherhack/core/setting/BooleanSetting;
      // 065: ldc2_w 2850377524228786387
      // 068: lload 9
      // 06a: pop2
      // 06b: pop2
      // 06c: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 06f: checkcast java/lang/Boolean
      // 072: ldc2_w 2863429951127407217
      // 075: lload 9
      // 077: pop2
      // 078: pop2
      // 079: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 07c: iload 11
      // 07e: ifeq 0e4
      // 081: ifne 0d7
      // 084: goto 095
      // 087: ldc2_w 2854773219284391730
      // 08a: lload 9
      // 08c: pop2
      // 08d: pop2
      // 08e: checkcast java/lang/MatchException
      // 091: invokestatic org/rusherhack/client/impl/C_801BC5.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 094: athrow
      // 095: ldc2_w 2846809212406964912
      // 098: lload 9
      // 09a: pop2
      // 09b: pop2
      // 09c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 09f: ldc2_w 2847063860170040292
      // 0a2: lload 9
      // 0a4: pop2
      // 0a5: pop2
      // 0a6: getfield net/minecraft/class_310.field_1755 Lnet/minecraft/class_437;
      // 0a9: instanceof org/rusherhack/client/impl/C_ECFE96
      // 0ac: iload 11
      // 0ae: ifeq 0e4
      // 0b1: goto 0c2
      // 0b4: ldc2_w 2854773219284391730
      // 0b7: lload 9
      // 0b9: pop2
      // 0ba: pop2
      // 0bb: checkcast java/lang/MatchException
      // 0be: invokestatic org/rusherhack/client/impl/C_801BC5.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0c1: athrow
      // 0c2: ifne 0d7
      // 0c5: goto 0d6
      // 0c8: ldc2_w 2854773219284391730
      // 0cb: lload 9
      // 0cd: pop2
      // 0ce: pop2
      // 0cf: checkcast java/lang/MatchException
      // 0d2: invokestatic org/rusherhack/client/impl/C_801BC5.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0d5: athrow
      // 0d6: return
      // 0d7: aload 0
      // 0d8: ldc2_w 2848381172113312144
      // 0db: lload 9
      // 0dd: pop2
      // 0de: pop2
      // 0df: invokeinterface org/rusherhack/client/api/feature/hud/IHudElement.shouldDrawBackground ()Z 1
      // 0e4: iload 11
      // 0e6: ifeq 118
      // 0e9: ifne 0fe
      // 0ec: goto 0fd
      // 0ef: ldc2_w 2854773219284391730
      // 0f2: lload 9
      // 0f4: pop2
      // 0f5: pop2
      // 0f6: checkcast java/lang/MatchException
      // 0f9: invokestatic org/rusherhack/client/impl/C_801BC5.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0fc: athrow
      // 0fd: return
      // 0fe: aload 0
      // 0ff: iload 11
      // 101: ifeq 11c
      // 104: instanceof org/rusherhack/client/api/feature/hud/ListHudElement
      // 107: goto 118
      // 10a: ldc2_w 2854773219284391730
      // 10d: lload 9
      // 10f: pop2
      // 110: pop2
      // 111: checkcast java/lang/MatchException
      // 114: invokestatic org/rusherhack/client/impl/C_801BC5.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 117: athrow
      // 118: ifeq 176
      // 11b: aload 0
      // 11c: checkcast org/rusherhack/client/api/feature/hud/ListHudElement
      // 11f: astore 0
      // 120: iload 11
      // 122: ifeq 18d
      // 125: ldc2_w 2846809212406964912
      // 128: lload 9
      // 12a: pop2
      // 12b: pop2
      // 12c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 12f: ldc2_w 2849711064010989558
      // 132: lload 9
      // 134: pop2
      // 135: pop2
      // 136: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 139: ifnull 176
      // 13c: goto 14d
      // 13f: ldc2_w 2854773219284391730
      // 142: lload 9
      // 144: pop2
      // 145: pop2
      // 146: checkcast java/lang/MatchException
      // 149: invokestatic org/rusherhack/client/impl/C_801BC5.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 14c: athrow
      // 14d: aload 1
      // 14e: aload 0
      // 14f: aload 3
      // 150: iload 8
      // 152: invokedynamic accept (Lorg/rusherhack/client/api/render/IRenderer2D;I)Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, org/rusherhack/client/impl/C_801BC5.lambda$renderHudElementBackground$1 (Lorg/rusherhack/client/api/render/IRenderer2D;I[D)V, ([D)V ]
      // 157: ldc2_w 2861513769648181900
      // 15a: lload 9
      // 15c: pop2
      // 15d: pop2
      // 15e: checkcast java/util/function/Consumer
      // 161: checkcast org/rusherhack/client/api/feature/hud/ListHudElement
      // 164: invokevirtual org/rusherhack/client/impl/C_801BC5.ԡ (Lorg/rusherhack/client/api/feature/hud/ListHudElement;Ljava/util/function/Consumer;)V
      // 167: return
      // 168: ldc2_w 2854773219284391730
      // 16b: lload 9
      // 16d: pop2
      // 16e: pop2
      // 16f: checkcast java/lang/MatchException
      // 172: invokestatic org/rusherhack/client/impl/C_801BC5.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 175: athrow
      // 176: aload 3
      // 177: dconst_0
      // 178: dup2
      // 179: dload 4
      // 17b: dload 6
      // 17d: fconst_1
      // 17e: iload 8
      // 180: dup
      // 181: ldc2_w 2863036325218501313
      // 184: lload 9
      // 186: pop2
      // 187: pop2
      // 188: invokeinterface org/rusherhack/client/api/render/IRenderer2D.drawRectangle (DDDDFII)V 12
      // 18d: return
   }

   public boolean ĥ(HudElement param1, double param2, double param4, int param6) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_801BC5.c J
      // 003: ldc2_w 58574508269711
      // 006: lxor
      // 007: lstore 7
      // 009: aload 0
      // 00a: astore 10
      // 00c: ldc2_w 8071077745354007079
      // 00f: lload 7
      // 011: invokedynamic N (JJ)I bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 016: ldc2_w 8071486244711101746
      // 019: lload 7
      // 01b: invokedynamic Ò (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 020: ldc2_w 8073637692033004356
      // 023: lload 7
      // 025: invokedynamic û (Ljava/lang/Object;JJ)Lnet/minecraft/class_1041; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02a: astore 0
      // 02b: istore 9
      // 02d: ldc2_w 8074292581478552307
      // 030: lload 7
      // 032: invokedynamic Ò (JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 037: ldc2_w 8074069425768980305
      // 03a: lload 7
      // 03c: invokedynamic û (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 041: checkcast java/lang/Boolean
      // 044: ldc2_w 8088106774601571827
      // 047: lload 7
      // 049: invokedynamic û (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e: iload 9
      // 050: ifeq 0f9
      // 053: ifeq 0f8
      // 056: goto 064
      // 059: ldc2_w 8078464885120942256
      // 05c: lload 7
      // 05e: invokedynamic N (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 063: athrow
      // 064: aload 0
      // 065: sipush 24758
      // 068: ldc2_w 7564418148189814342
      // 06b: lload 7
      // 06d: lxor
      // 06e: invokedynamic j (IJ)I bsm=org/rusherhack/client/impl/C_801BC5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 073: bipush 1
      // 074: dup
      // 075: pop2
      // 076: ldc2_w 8084814184488156932
      // 079: lload 7
      // 07b: invokedynamic N (Ljava/lang/Object;IJJ)Z bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 080: iload 9
      // 082: ifeq 0f9
      // 085: goto 093
      // 088: ldc2_w 8078464885120942256
      // 08b: lload 7
      // 08d: invokedynamic N (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 092: athrow
      // 093: ifne 0f8
      // 096: goto 0a4
      // 099: ldc2_w 8078464885120942256
      // 09c: lload 7
      // 09e: invokedynamic N (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: athrow
      // 0a4: aload 0
      // 0a5: sipush 25288
      // 0a8: ldc2_w 662564161870543926
      // 0ab: lload 7
      // 0ad: lxor
      // 0ae: invokedynamic j (IJ)I bsm=org/rusherhack/client/impl/C_801BC5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: bipush 1
      // 0b4: dup
      // 0b5: pop2
      // 0b6: ldc2_w 8084814184488156932
      // 0b9: lload 7
      // 0bb: invokedynamic N (Ljava/lang/Object;IJJ)Z bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: iload 9
      // 0c2: ifeq 0f9
      // 0c5: goto 0d3
      // 0c8: ldc2_w 8078464885120942256
      // 0cb: lload 7
      // 0cd: invokedynamic N (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2: athrow
      // 0d3: ifne 0f8
      // 0d6: goto 0e4
      // 0d9: ldc2_w 8078464885120942256
      // 0dc: lload 7
      // 0de: invokedynamic N (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: athrow
      // 0e4: bipush 5
      // 0e5: bipush 2
      // 0e6: ishr
      // 0e7: dup
      // 0e8: dup
      // 0e9: pop2
      // 0ea: goto 0fc
      // 0ed: ldc2_w 8078464885120942256
      // 0f0: lload 7
      // 0f2: invokedynamic N (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f7: athrow
      // 0f8: bipush 0
      // 0f9: bipush 1
      // 0fa: dup
      // 0fb: pop2
      // 0fc: istore 11
      // 0fe: iload 11
      // 100: iload 9
      // 102: ifeq 180
      // 105: ifeq 17f
      // 108: goto 116
      // 10b: ldc2_w 8078464885120942256
      // 10e: lload 7
      // 110: invokedynamic N (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 115: athrow
      // 116: aload 1
      // 117: ldc2_w 8074376059685159310
      // 11a: lload 7
      // 11c: invokedynamic û (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 121: iload 9
      // 123: ifeq 180
      // 126: goto 134
      // 129: ldc2_w 8078464885120942256
      // 12c: lload 7
      // 12e: invokedynamic N (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 133: athrow
      // 134: ifeq 17f
      // 137: goto 145
      // 13a: ldc2_w 8078464885120942256
      // 13d: lload 7
      // 13f: invokedynamic N (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 144: athrow
      // 145: iload 6
      // 147: iload 9
      // 149: ifeq 180
      // 14c: goto 15a
      // 14f: ldc2_w 8078464885120942256
      // 152: lload 7
      // 154: invokedynamic N (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 159: athrow
      // 15a: ifne 17f
      // 15d: goto 16b
      // 160: ldc2_w 8078464885120942256
      // 163: lload 7
      // 165: invokedynamic N (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16a: athrow
      // 16b: bipush 4
      // 16c: bipush 5
      // 16d: ixor
      // 16e: dup
      // 16f: dup
      // 170: pop2
      // 171: goto 183
      // 174: ldc2_w 8078464885120942256
      // 177: lload 7
      // 179: invokedynamic N (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17e: athrow
      // 17f: bipush 0
      // 180: bipush 1
      // 181: dup
      // 182: pop2
      // 183: istore 0
      // 184: iload 0
      // 185: iload 9
      // 187: ifeq 1c7
      // 18a: ifeq 1b5
      // 18d: goto 19b
      // 190: ldc2_w 8078464885120942256
      // 193: lload 7
      // 195: invokedynamic N (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19a: athrow
      // 19b: aload 10
      // 19d: aload 1
      // 19e: ldc2_w 8086823464330348390
      // 1a1: lload 7
      // 1a3: invokedynamic û (Ljava/lang/Object;Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/feature/hud/HudElement$SnapPoint; bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a8: astore 0
      // 1a9: aload 1
      // 1aa: aload 0
      // 1ab: ldc2_w 8078344589831282077
      // 1ae: lload 7
      // 1b0: invokedynamic û (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_801BC5.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b5: aload 10
      // 1b7: aload 1
      // 1b8: dload 2
      // 1b9: dload 4
      // 1bb: iload 6
      // 1bd: invokespecial org/rusherhack/client/api/ui/hud/HudHandlerBase.consumeElementMouseRelease (Lorg/rusherhack/client/api/ui/ElementBase;DDI)Z
      // 1c0: pop
      // 1c1: bipush 2
      // 1c2: bipush 5
      // 1c3: iand
      // 1c4: bipush 1
      // 1c5: dup
      // 1c6: pop2
      // 1c7: ireturn
   }

   @Override
   public void initialize() {
      super.initialize();
   }

   @Override
   public void renderElements(RenderContext param1, double param2, double param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_801BC5.c J
      // 003: ldc2_w 102052052937191
      // 006: lxor
      // 007: lstore 6
      // 009: aload 0
      // 00a: aload 1
      // 00b: astore 0
      // 00c: astore 1
      // 00d: ldc2_w 8743742994160047319
      // 010: lload 6
      // 012: pop2
      // 013: pop2
      // 014: invokestatic org/rusherhack/client/impl/C_964CFF.ж ()I
      // 017: dload 2
      // 018: aload 1
      // 019: dup_x2
      // 01a: dup_x2
      // 01b: ldc2_w 8746976834228768663
      // 01e: lload 6
      // 020: pop2
      // 021: pop2
      // 022: getfield org/rusherhack/client/impl/C_801BC5.К Ljava/util/HashMap;
      // 025: ldc2_w 8743038956694794103
      // 028: lload 6
      // 02a: pop2
      // 02b: pop2
      // 02c: invokevirtual java/util/HashMap.clear ()V
      // 02f: dload 4
      // 031: ldc2_w 8749284485062987308
      // 034: lload 6
      // 036: pop2
      // 037: pop2
      // 038: invokevirtual org/rusherhack/client/impl/C_801BC5.ǫ (DD)Lorg/rusherhack/client/api/ui/ElementBase;
      // 03b: ldc2_w 8748289275710293087
      // 03e: lload 6
      // 040: pop2
      // 041: pop2
      // 042: putfield org/rusherhack/client/impl/C_801BC5.ʳ Lorg/rusherhack/client/api/ui/ElementBase;
      // 045: istore 8
      // 047: ldc2_w 8745081070949292234
      // 04a: lload 6
      // 04c: pop2
      // 04d: pop2
      // 04e: getstatic org/rusherhack/client/impl/Module_2F0796.à Lorg/rusherhack/core/setting/BooleanSetting;
      // 051: ldc2_w 8747312950040221241
      // 054: lload 6
      // 056: pop2
      // 057: pop2
      // 058: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 05b: checkcast java/lang/Boolean
      // 05e: ldc2_w 8743408648787694747
      // 061: lload 6
      // 063: pop2
      // 064: pop2
      // 065: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 068: iload 8
      // 06a: ifne 0b3
      // 06d: ifeq 2d9
      // 070: goto 081
      // 073: ldc2_w 8751638220246534616
      // 076: lload 6
      // 078: pop2
      // 079: pop2
      // 07a: checkcast java/lang/MatchException
      // 07d: invokestatic org/rusherhack/client/impl/C_801BC5.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 080: athrow
      // 081: ldc2_w 8744649292770013372
      // 084: lload 6
      // 086: pop2
      // 087: pop2
      // 088: getstatic org/rusherhack/client/impl/Module_2F0796.Ԉ Lorg/rusherhack/core/setting/BooleanSetting;
      // 08b: ldc2_w 8747312950040221241
      // 08e: lload 6
      // 090: pop2
      // 091: pop2
      // 092: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 095: checkcast java/lang/Boolean
      // 098: ldc2_w 8743408648787694747
      // 09b: lload 6
      // 09d: pop2
      // 09e: pop2
      // 09f: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0a2: goto 0b3
      // 0a5: ldc2_w 8751638220246534616
      // 0a8: lload 6
      // 0aa: pop2
      // 0ab: pop2
      // 0ac: checkcast java/lang/MatchException
      // 0af: invokestatic org/rusherhack/client/impl/C_801BC5.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0b2: athrow
      // 0b3: iload 8
      // 0b5: ifne 0f4
      // 0b8: ifne 0f7
      // 0bb: goto 0cc
      // 0be: ldc2_w 8751638220246534616
      // 0c1: lload 6
      // 0c3: pop2
      // 0c4: pop2
      // 0c5: checkcast java/lang/MatchException
      // 0c8: invokestatic org/rusherhack/client/impl/C_801BC5.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0cb: athrow
      // 0cc: ldc2_w 8749302672217865306
      // 0cf: lload 6
      // 0d1: pop2
      // 0d2: pop2
      // 0d3: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0d6: ldc2_w 8748502821490523406
      // 0d9: lload 6
      // 0db: pop2
      // 0dc: pop2
      // 0dd: getfield net/minecraft/class_310.field_1755 Lnet/minecraft/class_437;
      // 0e0: instanceof org/rusherhack/client/impl/C_ECFE96
      // 0e3: goto 0f4
      // 0e6: ldc2_w 8751638220246534616
      // 0e9: lload 6
      // 0eb: pop2
      // 0ec: pop2
      // 0ed: checkcast java/lang/MatchException
      // 0f0: invokestatic org/rusherhack/client/impl/C_801BC5.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0f3: athrow
      // 0f4: ifeq 2d9
      // 0f7: ldc2_w 8749926122958698243
      // 0fa: lload 6
      // 0fc: pop2
      // 0fd: pop2
      // 0fe: getstatic org/rusherhack/client/impl/render/C_B3684F.џ Lorg/rusherhack/client/impl/render/C_B3684F;
      // 101: ldc2_w 8745815136442085231
      // 104: lload 6
      // 106: pop2
      // 107: pop2
      // 108: invokevirtual org/rusherhack/client/impl/render/C_B3684F.ӑ ()V
      // 10b: aload 1
      // 10c: ldc2_w 8749528576747170237
      // 10f: lload 6
      // 111: pop2
      // 112: pop2
      // 113: invokevirtual org/rusherhack/client/api/ui/hud/HudHandlerBase.getElements ()Ljava/util/List;
      // 116: ldc2_w 8747867478850200350
      // 119: lload 6
      // 11b: pop2
      // 11c: pop2
      // 11d: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 122: dup
      // 123: astore 9
      // 125: ldc2_w 8743842654573268205
      // 128: lload 6
      // 12a: pop2
      // 12b: pop2
      // 12c: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 131: ifeq 290
      // 134: aload 9
      // 136: ldc2_w 8745564353653871380
      // 139: lload 6
      // 13b: pop2
      // 13c: pop2
      // 13d: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 142: checkcast org/rusherhack/client/api/feature/hud/HudElement
      // 145: astore 10
      // 147: aload 1
      // 148: iload 8
      // 14a: ifne 2da
      // 14d: aload 10
      // 14f: ldc2_w 8749976454587602754
      // 152: lload 6
      // 154: pop2
      // 155: pop2
      // 156: checkcast org/rusherhack/client/api/ui/ElementBase
      // 159: invokevirtual org/rusherhack/client/api/ui/ElementHandlerBase.isEnabled (Lorg/rusherhack/client/api/ui/ElementBase;)Z
      // 15c: ifne 183
      // 15f: goto 170
      // 162: ldc2_w 8751638220246534616
      // 165: lload 6
      // 167: pop2
      // 168: pop2
      // 169: checkcast java/lang/MatchException
      // 16c: invokestatic org/rusherhack/client/impl/C_801BC5.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 16f: athrow
      // 170: aload 9
      // 172: goto 125
      // 175: ldc2_w 8751638220246534616
      // 178: lload 6
      // 17a: pop2
      // 17b: pop2
      // 17c: checkcast java/lang/MatchException
      // 17f: invokestatic org/rusherhack/client/impl/C_801BC5.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 182: athrow
      // 183: aload 10
      // 185: dup
      // 186: ldc2_w 8750448621506089548
      // 189: lload 6
      // 18b: pop2
      // 18c: pop2
      // 18d: invokevirtual org/rusherhack/client/api/feature/hud/HudElement.getStartX ()D
      // 190: d2f
      // 191: fstore 11
      // 193: ldc2_w 8742232503192656911
      // 196: lload 6
      // 198: pop2
      // 199: pop2
      // 19a: invokevirtual org/rusherhack/client/api/feature/hud/HudElement.getStartY ()D
      // 19d: d2f
      // 19e: fstore 12
      // 1a0: ldc2_w 8749302672217865306
      // 1a3: lload 6
      // 1a5: pop2
      // 1a6: pop2
      // 1a7: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1aa: iload 8
      // 1ac: ifne 1e8
      // 1af: ldc2_w 8750021180795607821
      // 1b2: lload 6
      // 1b4: pop2
      // 1b5: pop2
      // 1b6: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 1b9: ifnull 24d
      // 1bc: goto 1cd
      // 1bf: ldc2_w 8751638220246534616
      // 1c2: lload 6
      // 1c4: pop2
      // 1c5: pop2
      // 1c6: checkcast java/lang/MatchException
      // 1c9: invokestatic org/rusherhack/client/impl/C_801BC5.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1cc: athrow
      // 1cd: ldc2_w 8749302672217865306
      // 1d0: lload 6
      // 1d2: pop2
      // 1d3: pop2
      // 1d4: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1d7: goto 1e8
      // 1da: ldc2_w 8751638220246534616
      // 1dd: lload 6
      // 1df: pop2
      // 1e0: pop2
      // 1e1: checkcast java/lang/MatchException
      // 1e4: invokestatic org/rusherhack/client/impl/C_801BC5.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1e7: athrow
      // 1e8: ldc2_w 8747701955252994332
      // 1eb: lload 6
      // 1ed: pop2
      // 1ee: pop2
      // 1ef: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 1f2: ifnull 24d
      // 1f5: aload 10
      // 1f7: iload 8
      // 1f9: ifne 24f
      // 1fc: goto 20d
      // 1ff: ldc2_w 8751638220246534616
      // 202: lload 6
      // 204: pop2
      // 205: pop2
      // 206: checkcast java/lang/MatchException
      // 209: invokestatic org/rusherhack/client/impl/C_801BC5.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 20c: athrow
      // 20d: instanceof org/rusherhack/client/api/feature/hud/ListHudElement
      // 210: ifeq 24d
      // 213: goto 224
      // 216: ldc2_w 8751638220246534616
      // 219: lload 6
      // 21b: pop2
      // 21c: pop2
      // 21d: checkcast java/lang/MatchException
      // 220: invokestatic org/rusherhack/client/impl/C_801BC5.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 223: athrow
      // 224: aload 10
      // 226: checkcast org/rusherhack/client/api/feature/hud/ListHudElement
      // 229: astore 13
      // 22b: aload 1
      // 22c: fload 11
      // 22e: fload 12
      // 230: aload 13
      // 232: dup_x2
      // 233: invokedynamic accept (FFLorg/rusherhack/client/api/feature/hud/ListHudElement;)Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, org/rusherhack/client/impl/C_801BC5.lambda$renderElements$0 (FFLorg/rusherhack/client/api/feature/hud/ListHudElement;[D)V, ([D)V ]
      // 238: ldc2_w 8744866866586750054
      // 23b: lload 6
      // 23d: pop2
      // 23e: pop2
      // 23f: checkcast java/util/function/Consumer
      // 242: checkcast org/rusherhack/client/api/feature/hud/ListHudElement
      // 245: invokevirtual org/rusherhack/client/impl/C_801BC5.ԡ (Lorg/rusherhack/client/api/feature/hud/ListHudElement;Ljava/util/function/Consumer;)V
      // 248: aload 9
      // 24a: goto 125
      // 24d: aload 10
      // 24f: dup
      // 250: ldc2_w 8745914301821672233
      // 253: lload 6
      // 255: pop2
      // 256: pop2
      // 257: invokevirtual org/rusherhack/client/api/ui/ScaledElementBase.getScaledWidth ()D
      // 25a: d2f
      // 25b: fstore 13
      // 25d: ldc2_w 8742488249431469826
      // 260: lload 6
      // 262: pop2
      // 263: pop2
      // 264: invokevirtual org/rusherhack/client/api/ui/ScaledElementBase.getScaledHeight ()D
      // 267: d2f
      // 268: fstore 14
      // 26a: ldc2_w 8749926122958698243
      // 26d: lload 6
      // 26f: pop2
      // 270: pop2
      // 271: getstatic org/rusherhack/client/impl/render/C_B3684F.џ Lorg/rusherhack/client/impl/render/C_B3684F;
      // 274: fload 12
      // 276: fload 11
      // 278: dup_x1
      // 279: fload 13
      // 27b: fadd
      // 27c: fload 12
      // 27e: fload 14
      // 280: fadd
      // 281: ldc2_w 8743293283770570184
      // 284: lload 6
      // 286: pop2
      // 287: pop2
      // 288: invokevirtual org/rusherhack/client/impl/render/C_B3684F.ʭ (FFFF)V
      // 28b: aload 9
      // 28d: goto 125
      // 290: ldc2_w 8749926122958698243
      // 293: lload 6
      // 295: pop2
      // 296: pop2
      // 297: getstatic org/rusherhack/client/impl/render/C_B3684F.џ Lorg/rusherhack/client/impl/render/C_B3684F;
      // 29a: ldc2_w 8746253620127172784
      // 29d: lload 6
      // 29f: pop2
      // 2a0: pop2
      // 2a1: invokevirtual org/rusherhack/client/impl/render/C_B3684F.Ż ()V
      // 2a4: ldc2_w 8749926122958698243
      // 2a7: lload 6
      // 2a9: pop2
      // 2aa: pop2
      // 2ab: getstatic org/rusherhack/client/impl/render/C_B3684F.џ Lorg/rusherhack/client/impl/render/C_B3684F;
      // 2ae: ldc2_w 8748975339150725008
      // 2b1: lload 6
      // 2b3: pop2
      // 2b4: pop2
      // 2b5: getstatic org/rusherhack/client/impl/C_632E92.ћ Lorg/rusherhack/core/setting/NumberSetting;
      // 2b8: ldc2_w 8747312950040221241
      // 2bb: lload 6
      // 2bd: pop2
      // 2be: pop2
      // 2bf: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2c2: checkcast java/lang/Integer
      // 2c5: ldc2_w 8750304808444111865
      // 2c8: lload 6
      // 2ca: pop2
      // 2cb: pop2
      // 2cc: invokevirtual java/lang/Integer.intValue ()I
      // 2cf: ldc2_w 8745473313479543671
      // 2d2: lload 6
      // 2d4: pop2
      // 2d5: pop2
      // 2d6: invokevirtual org/rusherhack/client/impl/render/C_B3684F.Դ (I)V
      // 2d9: aload 1
      // 2da: aload 0
      // 2db: dup
      // 2dc: aload 1
      // 2dd: dup_x2
      // 2de: aload 0
      // 2df: dload 2
      // 2e0: dload 4
      // 2e2: invokespecial org/rusherhack/client/api/ui/hud/HudHandlerBase.renderElements (Lorg/rusherhack/client/api/render/RenderContext;DD)V
      // 2e5: ldc2_w 8746524050124520550
      // 2e8: lload 6
      // 2ea: pop2
      // 2eb: pop2
      // 2ec: invokevirtual org/rusherhack/client/api/render/RenderContext.pose ()Lorg/joml/Matrix3x2fStack;
      // 2ef: astore 9
      // 2f1: ldc2_w 8747397895768956361
      // 2f4: lload 6
      // 2f6: pop2
      // 2f7: pop2
      // 2f8: invokevirtual org/rusherhack/client/api/render/RenderContext.graphics ()Lnet/minecraft/class_332;
      // 2fb: astore 10
      // 2fd: ldc2_w 8747220113665327311
      // 300: lload 6
      // 302: pop2
      // 303: pop2
      // 304: invokeinterface org/rusherhack/client/api/render/IRenderable2D.getRenderer ()Lorg/rusherhack/client/api/render/IRenderer2D; 1
      // 309: astore 11
      // 30b: ldc2_w 8744132072653413002
      // 30e: lload 6
      // 310: pop2
      // 311: pop2
      // 312: invokevirtual org/rusherhack/client/api/ui/hud/HudHandlerBase.getFontRenderer ()Lorg/rusherhack/client/api/render/font/IFontRenderer;
      // 315: astore 12
      // 317: ldc2_w 8749302672217865306
      // 31a: lload 6
      // 31c: pop2
      // 31d: pop2
      // 31e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 321: ldc2_w 8748502821490523406
      // 324: lload 6
      // 326: pop2
      // 327: pop2
      // 328: getfield net/minecraft/class_310.field_1755 Lnet/minecraft/class_437;
      // 32b: instanceof org/rusherhack/client/impl/C_ECFE96
      // 32e: iload 8
      // 330: ifne 366
      // 333: ifeq 628
      // 336: goto 347
      // 339: ldc2_w 8751638220246534616
      // 33c: lload 6
      // 33e: pop2
      // 33f: pop2
      // 340: checkcast java/lang/MatchException
      // 343: invokestatic org/rusherhack/client/impl/C_801BC5.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 346: athrow
      // 347: aload 11
      // 349: ldc2_w 8746931424656430126
      // 34c: lload 6
      // 34e: pop2
      // 34f: pop2
      // 350: invokeinterface org/rusherhack/client/api/render/IRenderer2D.isBuilding ()Z 1
      // 355: goto 366
      // 358: ldc2_w 8751638220246534616
      // 35b: lload 6
      // 35d: pop2
      // 35e: pop2
      // 35f: checkcast java/lang/MatchException
      // 362: invokestatic org/rusherhack/client/impl/C_801BC5.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 365: athrow
      // 366: dup
      // 367: istore 13
      // 369: ifne 395
      // 36c: aload 11
      // 36e: aload 10
      // 370: aload 12
      // 372: ldc2_w 8742805496345595037
      // 375: lload 6
      // 377: pop2
      // 378: pop2
      // 379: checkcast org/rusherhack/client/api/render/font/IFontRenderer
      // 37c: checkcast net/minecraft/class_332
      // 37f: invokeinterface org/rusherhack/client/api/render/IRenderer2D.begin (Lnet/minecraft/class_332;Lorg/rusherhack/client/api/render/font/IFontRenderer;)V 3
      // 384: goto 395
      // 387: ldc2_w 8751638220246534616
      // 38a: lload 6
      // 38c: pop2
      // 38d: pop2
      // 38e: checkcast java/lang/MatchException
      // 391: invokestatic org/rusherhack/client/impl/C_801BC5.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 394: athrow
      // 395: aload 1
      // 396: ldc2_w 8749528576747170237
      // 399: lload 6
      // 39b: pop2
      // 39c: pop2
      // 39d: invokevirtual org/rusherhack/client/api/ui/hud/HudHandlerBase.getElements ()Ljava/util/List;
      // 3a0: ldc2_w 8747867478850200350
      // 3a3: lload 6
      // 3a5: pop2
      // 3a6: pop2
      // 3a7: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 3ac: astore 14
      // 3ae: aload 14
      // 3b0: ldc2_w 8743842654573268205
      // 3b3: lload 6
      // 3b5: pop2
      // 3b6: pop2
      // 3b7: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 3bc: ifeq 604
      // 3bf: aload 14
      // 3c1: ldc2_w 8745564353653871380
      // 3c4: lload 6
      // 3c6: pop2
      // 3c7: pop2
      // 3c8: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 3cd: checkcast org/rusherhack/client/api/feature/hud/HudElement
      // 3d0: astore 0
      // 3d1: aload 1
      // 3d2: aload 0
      // 3d3: ldc2_w 8749976454587602754
      // 3d6: lload 6
      // 3d8: pop2
      // 3d9: pop2
      // 3da: checkcast org/rusherhack/client/api/ui/ElementBase
      // 3dd: invokevirtual org/rusherhack/client/api/ui/ElementHandlerBase.isEnabled (Lorg/rusherhack/client/api/ui/ElementBase;)Z
      // 3e0: iload 8
      // 3e2: ifne 606
      // 3e5: iload 8
      // 3e7: ifne 43c
      // 3ea: goto 3fb
      // 3ed: ldc2_w 8751638220246534616
      // 3f0: lload 6
      // 3f2: pop2
      // 3f3: pop2
      // 3f4: checkcast java/lang/MatchException
      // 3f7: invokestatic org/rusherhack/client/impl/C_801BC5.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 3fa: athrow
      // 3fb: ifne 422
      // 3fe: goto 40f
      // 401: ldc2_w 8751638220246534616
      // 404: lload 6
      // 406: pop2
      // 407: pop2
      // 408: checkcast java/lang/MatchException
      // 40b: invokestatic org/rusherhack/client/impl/C_801BC5.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 40e: athrow
      // 40f: aload 14
      // 411: goto 3b0
      // 414: ldc2_w 8751638220246534616
      // 417: lload 6
      // 419: pop2
      // 41a: pop2
      // 41b: checkcast java/lang/MatchException
      // 41e: invokestatic org/rusherhack/client/impl/C_801BC5.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 421: athrow
      // 422: aload 0
      // 423: iload 8
      // 425: ifne 440
      // 428: instanceof org/rusherhack/client/api/feature/hud/ResizeableHudElement
      // 42b: goto 43c
      // 42e: ldc2_w 8751638220246534616
      // 431: lload 6
      // 433: pop2
      // 434: pop2
      // 435: checkcast java/lang/MatchException
      // 438: invokestatic org/rusherhack/client/impl/C_801BC5.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 43b: athrow
      // 43c: ifeq 3ae
      // 43f: aload 0
      // 440: checkcast org/rusherhack/client/api/feature/hud/ResizeableHudElement
      // 443: astore 10
      // 445: aload 9
      // 447: ldc2_w 8749631605138610184
      // 44a: lload 6
      // 44c: pop2
      // 44d: pop2
      // 44e: invokevirtual org/joml/Matrix3x2fStack.pushMatrix ()Lorg/joml/Matrix3x2fStack;
      // 451: aload 9
      // 453: aload 0
      // 454: dup_x2
      // 455: ldc2_w 8750448621506089548
      // 458: lload 6
      // 45a: pop2
      // 45b: pop2
      // 45c: invokevirtual org/rusherhack/client/api/feature/hud/HudElement.getStartX ()D
      // 45f: d2f
      // 460: aload 0
      // 461: ldc2_w 8742232503192656911
      // 464: lload 6
      // 466: pop2
      // 467: pop2
      // 468: invokevirtual org/rusherhack/client/api/feature/hud/HudElement.getStartY ()D
      // 46b: d2f
      // 46c: ldc2_w 8747079214178981227
      // 46f: lload 6
      // 471: pop2
      // 472: pop2
      // 473: invokevirtual org/joml/Matrix3x2f.translate (FF)Lorg/joml/Matrix3x2f;
      // 476: aload 0
      // 477: dup
      // 478: ldc2_w 8745914301821672233
      // 47b: lload 6
      // 47d: pop2
      // 47e: pop2
      // 47f: invokevirtual org/rusherhack/client/api/ui/ScaledElementBase.getScaledWidth ()D
      // 482: dstore 15
      // 484: ldc2_w 8742488249431469826
      // 487: lload 6
      // 489: pop2
      // 48a: pop2
      // 48b: invokevirtual org/rusherhack/client/api/ui/ScaledElementBase.getScaledHeight ()D
      // 48e: dstore 17
      // 490: pop2
      // 491: dload 2
      // 492: dload 4
      // 494: ldc2_w 8747384846261775543
      // 497: lload 6
      // 499: pop2
      // 49a: pop2
      // 49b: invokevirtual org/rusherhack/client/api/feature/hud/HudElement.isHovered (DD)Z
      // 49e: iload 8
      // 4a0: ifne 4d7
      // 4a3: ifeq 588
      // 4a6: goto 4b7
      // 4a9: ldc2_w 8751638220246534616
      // 4ac: lload 6
      // 4ae: pop2
      // 4af: pop2
      // 4b0: checkcast java/lang/MatchException
      // 4b3: invokestatic org/rusherhack/client/impl/C_801BC5.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 4b6: athrow
      // 4b7: aload 10
      // 4b9: dload 2
      // 4ba: dload 4
      // 4bc: ldc2_w 8747947798242669014
      // 4bf: lload 6
      // 4c1: pop2
      // 4c2: pop2
      // 4c3: invokevirtual org/rusherhack/client/api/feature/hud/ResizeableHudElement.isHoveredOverIndicator (DD)Z
      // 4c6: goto 4d7
      // 4c9: ldc2_w 8751638220246534616
      // 4cc: lload 6
      // 4ce: pop2
      // 4cf: pop2
      // 4d0: checkcast java/lang/MatchException
      // 4d3: invokestatic org/rusherhack/client/impl/C_801BC5.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 4d6: athrow
      // 4d7: iload 8
      // 4d9: ifne 515
      // 4dc: ifeq 588
      // 4df: goto 4f0
      // 4e2: ldc2_w 8751638220246534616
      // 4e5: lload 6
      // 4e7: pop2
      // 4e8: pop2
      // 4e9: checkcast java/lang/MatchException
      // 4ec: invokestatic org/rusherhack/client/impl/C_801BC5.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 4ef: athrow
      // 4f0: ldc2_w 8750422702917089658
      // 4f3: lload 6
      // 4f5: pop2
      // 4f6: pop2
      // 4f7: getstatic org/rusherhack/client/impl/Module_2F0796.Ē Lorg/rusherhack/client/api/setting/ColorSetting;
      // 4fa: ldc2_w 8743148150230999229
      // 4fd: lload 6
      // 4ff: pop2
      // 500: pop2
      // 501: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getValueRGB ()I
      // 504: goto 515
      // 507: ldc2_w 8751638220246534616
      // 50a: lload 6
      // 50c: pop2
      // 50d: pop2
      // 50e: checkcast java/lang/MatchException
      // 511: invokestatic org/rusherhack/client/impl/C_801BC5.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 514: athrow
      // 515: istore 0
      // 516: aload 10
      // 518: ldc2_w 8743976494830639003
      // 51b: lload 6
      // 51d: pop2
      // 51e: pop2
      // 51f: invokevirtual org/rusherhack/client/api/feature/hud/ResizeableHudElement.isResizing ()Z
      // 522: iload 8
      // 524: ifne 568
      // 527: ifeq 569
      // 52a: goto 53b
      // 52d: ldc2_w 8751638220246534616
      // 530: lload 6
      // 532: pop2
      // 533: pop2
      // 534: checkcast java/lang/MatchException
      // 537: invokestatic org/rusherhack/client/impl/C_801BC5.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 53a: athrow
      // 53b: iload 0
      // 53c: sipush 27445
      // 53f: ldc2_w 7694198868063960225
      // 542: lload 6
      // 544: lxor
      // 545: invokedynamic j (IJ)I bsm=org/rusherhack/client/impl/C_801BC5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54a: ldc2_w 0.5
      // 54d: ldc2_w 8744321856449879578
      // 550: lload 6
      // 552: pop2
      // 553: pop2
      // 554: invokestatic org/rusherhack/core/utils/ColorUtils.interpolateColor (IID)I
      // 557: goto 568
      // 55a: ldc2_w 8751638220246534616
      // 55d: lload 6
      // 55f: pop2
      // 560: pop2
      // 561: checkcast java/lang/MatchException
      // 564: invokestatic org/rusherhack/client/impl/C_801BC5.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 567: athrow
      // 568: istore 0
      // 569: aload 11
      // 56b: dload 15
      // 56d: ldc2_w 6.0
      // 570: dsub
      // 571: dload 17
      // 573: ldc2_w 6.0
      // 576: dsub
      // 577: ldc2_w 6.0
      // 57a: dup2
      // 57b: iload 0
      // 57c: ldc2_w 8741856783434417554
      // 57f: lload 6
      // 581: pop2
      // 582: pop2
      // 583: invokeinterface org/rusherhack/client/api/render/IRenderer2D.drawRectangle (DDDDI)V 10
      // 588: aload 11
      // 58a: dup
      // 58b: dload 15
      // 58d: dup2_x1
      // 58e: aload 11
      // 590: dload 15
      // 592: ldc2_w 6.0
      // 595: dsub
      // 596: dload 15
      // 598: dload 17
      // 59a: dup2_x2
      // 59b: ldc2_w 6.0
      // 59e: dsub
      // 59f: ldc_w 0.5
      // 5a2: bipush -1
      // 5a3: bipush 1
      // 5a4: dup
      // 5a5: pop2
      // 5a6: ldc2_w 8742113617928708486
      // 5a9: lload 6
      // 5ab: pop2
      // 5ac: pop2
      // 5ad: invokeinterface org/rusherhack/client/api/render/IRenderer2D.drawLine (DDDDFI)V 11
      // 5b2: ldc2_w 4.0
      // 5b5: dsub
      // 5b6: dload 15
      // 5b8: dload 17
      // 5ba: dup2_x2
      // 5bb: ldc2_w 4.0
      // 5be: dsub
      // 5bf: ldc_w 0.5
      // 5c2: bipush -1
      // 5c3: bipush 1
      // 5c4: dup
      // 5c5: pop2
      // 5c6: ldc2_w 8742113617928708486
      // 5c9: lload 6
      // 5cb: pop2
      // 5cc: pop2
      // 5cd: invokeinterface org/rusherhack/client/api/render/IRenderer2D.drawLine (DDDDFI)V 11
      // 5d2: ldc2_w 2.0
      // 5d5: dsub
      // 5d6: dload 15
      // 5d8: dload 17
      // 5da: dup2_x2
      // 5db: ldc2_w 2.0
      // 5de: dsub
      // 5df: ldc_w 0.5
      // 5e2: bipush -1
      // 5e3: bipush 1
      // 5e4: dup
      // 5e5: pop2
      // 5e6: ldc2_w 8742113617928708486
      // 5e9: lload 6
      // 5eb: pop2
      // 5ec: pop2
      // 5ed: invokeinterface org/rusherhack/client/api/render/IRenderer2D.drawLine (DDDDFI)V 11
      // 5f2: aload 9
      // 5f4: ldc2_w 8744945098718428412
      // 5f7: lload 6
      // 5f9: pop2
      // 5fa: pop2
      // 5fb: invokevirtual org/joml/Matrix3x2fStack.popMatrix ()Lorg/joml/Matrix3x2fStack;
      // 5fe: pop
      // 5ff: iload 8
      // 601: ifeq 3ae
      // 604: iload 13
      // 606: ifne 628
      // 609: aload 11
      // 60b: ldc2_w 8741590550766419314
      // 60e: lload 6
      // 610: pop2
      // 611: pop2
      // 612: invokeinterface org/rusherhack/client/api/render/IRenderer2D.end ()V 1
      // 617: goto 628
      // 61a: ldc2_w 8751638220246534616
      // 61d: lload 6
      // 61f: pop2
      // 620: pop2
      // 621: checkcast java/lang/MatchException
      // 624: invokestatic org/rusherhack/client/impl/C_801BC5.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 627: athrow
      // 628: return
   }

   @Override
   public Color getBackgroundColor(HudElement param1, double param2, double param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_801BC5.c J
      // 003: ldc2_w 59495208580067
      // 006: lxor
      // 007: lstore 6
      // 009: ldc2_w -6670331137746456245
      // 00c: lload 6
      // 00e: pop2
      // 00f: pop2
      // 010: invokestatic org/rusherhack/client/impl/C_964CFF.Ǧ ()I
      // 013: istore 8
      // 015: aload 0
      // 016: astore 10
      // 018: aload 1
      // 019: instanceof org/rusherhack/client/api/feature/hud/ResizeableHudElement
      // 01c: iload 8
      // 01e: ifeq 085
      // 021: ifeq 084
      // 024: goto 035
      // 027: ldc2_w -6669696515564497956
      // 02a: lload 6
      // 02c: pop2
      // 02d: pop2
      // 02e: checkcast java/lang/MatchException
      // 031: invokestatic org/rusherhack/client/impl/C_801BC5.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 034: athrow
      // 035: aload 1
      // 036: checkcast org/rusherhack/client/api/feature/hud/ResizeableHudElement
      // 039: ldc2_w -6675264250683454049
      // 03c: lload 6
      // 03e: pop2
      // 03f: pop2
      // 040: invokevirtual org/rusherhack/client/api/feature/hud/ResizeableHudElement.isResizing ()Z
      // 043: iload 8
      // 045: ifeq 085
      // 048: goto 059
      // 04b: ldc2_w -6669696515564497956
      // 04e: lload 6
      // 050: pop2
      // 051: pop2
      // 052: checkcast java/lang/MatchException
      // 055: invokestatic org/rusherhack/client/impl/C_801BC5.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 058: athrow
      // 059: ifeq 084
      // 05c: goto 06d
      // 05f: ldc2_w -6669696515564497956
      // 062: lload 6
      // 064: pop2
      // 065: pop2
      // 066: checkcast java/lang/MatchException
      // 069: invokestatic org/rusherhack/client/impl/C_801BC5.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 06c: athrow
      // 06d: bipush 5
      // 06e: bipush 2
      // 06f: ishr
      // 070: dup
      // 071: dup
      // 072: pop2
      // 073: goto 088
      // 076: ldc2_w -6669696515564497956
      // 079: lload 6
      // 07b: pop2
      // 07c: pop2
      // 07d: checkcast java/lang/MatchException
      // 080: invokestatic org/rusherhack/client/impl/C_801BC5.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 083: athrow
      // 084: bipush 0
      // 085: bipush 1
      // 086: dup
      // 087: pop2
      // 088: istore 9
      // 08a: ldc2_w -6671003287527218306
      // 08d: lload 6
      // 08f: pop2
      // 090: pop2
      // 091: getstatic org/rusherhack/client/impl/Module_2F0796.Ē Lorg/rusherhack/client/api/setting/ColorSetting;
      // 094: ldc2_w -6678402669126010183
      // 097: lload 6
      // 099: pop2
      // 09a: pop2
      // 09b: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getValueRGB ()I
      // 09e: istore 0
      // 09f: aload 1
      // 0a0: iload 8
      // 0a2: ifeq 0d8
      // 0a5: dload 2
      // 0a6: dload 4
      // 0a8: ldc2_w -6674159960210164045
      // 0ab: lload 6
      // 0ad: pop2
      // 0ae: pop2
      // 0af: invokevirtual org/rusherhack/client/api/feature/hud/HudElement.isHovered (DD)Z
      // 0b2: ifeq 1b2
      // 0b5: goto 0c6
      // 0b8: ldc2_w -6669696515564497956
      // 0bb: lload 6
      // 0bd: pop2
      // 0be: pop2
      // 0bf: checkcast java/lang/MatchException
      // 0c2: invokestatic org/rusherhack/client/impl/C_801BC5.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0c5: athrow
      // 0c6: aload 1
      // 0c7: goto 0d8
      // 0ca: ldc2_w -6669696515564497956
      // 0cd: lload 6
      // 0cf: pop2
      // 0d0: pop2
      // 0d1: checkcast java/lang/MatchException
      // 0d4: invokestatic org/rusherhack/client/impl/C_801BC5.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0d7: athrow
      // 0d8: aload 10
      // 0da: ldc2_w -6670886087632970149
      // 0dd: lload 6
      // 0df: pop2
      // 0e0: pop2
      // 0e1: getfield org/rusherhack/client/impl/C_801BC5.ʳ Lorg/rusherhack/client/api/ui/ElementBase;
      // 0e4: if_acmpne 1b2
      // 0e7: iload 9
      // 0e9: iload 8
      // 0eb: ifeq 16b
      // 0ee: goto 0ff
      // 0f1: ldc2_w -6669696515564497956
      // 0f4: lload 6
      // 0f6: pop2
      // 0f7: pop2
      // 0f8: checkcast java/lang/MatchException
      // 0fb: invokestatic org/rusherhack/client/impl/C_801BC5.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0fe: athrow
      // 0ff: ifne 1b2
      // 102: goto 113
      // 105: ldc2_w -6669696515564497956
      // 108: lload 6
      // 10a: pop2
      // 10b: pop2
      // 10c: checkcast java/lang/MatchException
      // 10f: invokestatic org/rusherhack/client/impl/C_801BC5.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 112: athrow
      // 113: iload 0
      // 114: ldc2_w -6671003287527218306
      // 117: lload 6
      // 119: pop2
      // 11a: pop2
      // 11b: getstatic org/rusherhack/client/impl/Module_2F0796.Ē Lorg/rusherhack/client/api/setting/ColorSetting;
      // 11e: ldc2_w -6678729242063186866
      // 121: lload 6
      // 123: pop2
      // 124: pop2
      // 125: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getAlpha ()I
      // 128: sipush 26108
      // 12b: ldc2_w 73656068526237802
      // 12e: lload 6
      // 130: lxor
      // 131: invokedynamic j (IJ)I bsm=org/rusherhack/client/impl/C_801BC5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 136: bipush 1
      // 137: dup
      // 138: pop2
      // 139: iadd
      // 13a: sipush 5157
      // 13d: ldc2_w 318973554179938736
      // 140: lload 6
      // 142: lxor
      // 143: invokedynamic j (IJ)I bsm=org/rusherhack/client/impl/C_801BC5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 148: bipush 1
      // 149: dup
      // 14a: pop2
      // 14b: ldc2_w -6677811828313253289
      // 14e: lload 6
      // 150: pop2
      // 151: pop2
      // 152: invokestatic java/lang/Math.min (II)I
      // 155: ldc2_w -6678055694219389773
      // 158: lload 6
      // 15a: pop2
      // 15b: pop2
      // 15c: invokestatic org/rusherhack/core/utils/ColorUtils.transparency (II)I
      // 15f: istore 0
      // 160: aload 1
      // 161: ldc2_w -6673787749537672478
      // 164: lload 6
      // 166: pop2
      // 167: pop2
      // 168: invokevirtual org/rusherhack/client/api/feature/hud/HudElement.isDragging ()Z
      // 16b: iload 8
      // 16d: ifeq 1b1
      // 170: ifeq 1b2
      // 173: goto 184
      // 176: ldc2_w -6669696515564497956
      // 179: lload 6
      // 17b: pop2
      // 17c: pop2
      // 17d: checkcast java/lang/MatchException
      // 180: invokestatic org/rusherhack/client/impl/C_801BC5.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 183: athrow
      // 184: iload 0
      // 185: sipush 1373
      // 188: ldc2_w 3101350660144040142
      // 18b: lload 6
      // 18d: lxor
      // 18e: invokedynamic j (IJ)I bsm=org/rusherhack/client/impl/C_801BC5.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 193: ldc2_w 0.5
      // 196: ldc2_w -6674764923190787042
      // 199: lload 6
      // 19b: pop2
      // 19c: pop2
      // 19d: invokestatic org/rusherhack/core/utils/ColorUtils.interpolateColor (IID)I
      // 1a0: goto 1b1
      // 1a3: ldc2_w -6669696515564497956
      // 1a6: lload 6
      // 1a8: pop2
      // 1a9: pop2
      // 1aa: checkcast java/lang/MatchException
      // 1ad: invokestatic org/rusherhack/client/impl/C_801BC5.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1b0: athrow
      // 1b1: istore 0
      // 1b2: new java/awt/Color
      // 1b5: dup
      // 1b6: iload 0
      // 1b7: bipush 3
      // 1b8: bipush 1
      // 1b9: ishr
      // 1ba: dup
      // 1bb: dup
      // 1bc: pop2
      // 1bd: invokespecial java/awt/Color.<init> (IZ)V
      // 1c0: areturn
   }

   private void ԡ(ListHudElement param1, Consumer<double[]> param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_801BC5.c J
      // 003: ldc2_w 11664828894222
      // 006: lxor
      // 007: lstore 3
      // 008: ldc2_w -2557193925188432218
      // 00b: lload 3
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_964CFF.Ǧ ()I
      // 011: istore 5
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 0
      // 018: ldc2_w -2542655696197515708
      // 01b: lload 3
      // 01c: pop2
      // 01d: pop2
      // 01e: invokevirtual org/rusherhack/client/api/feature/hud/HudElement.getAlignment ()Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment;
      // 021: dup
      // 022: astore 6
      // 024: iload 5
      // 026: ifeq 03e
      // 029: ifnull 0bb
      // 02c: goto 03c
      // 02f: ldc2_w -2549803899336758223
      // 032: lload 3
      // 033: pop2
      // 034: pop2
      // 035: checkcast java/lang/MatchException
      // 038: invokestatic org/rusherhack/client/impl/C_801BC5.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 03b: athrow
      // 03c: aload 6
      // 03e: ldc2_w -2544450794450174056
      // 041: lload 3
      // 042: pop2
      // 043: pop2
      // 044: getstatic org/rusherhack/client/api/feature/hud/HudElement$Alignment.BOTTOM_LEFT Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment;
      // 047: ldc2_w -2542868705407187659
      // 04a: lload 3
      // 04b: pop2
      // 04c: pop2
      // 04d: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 050: iload 5
      // 052: ifeq 0b8
      // 055: ifne 0a4
      // 058: goto 068
      // 05b: ldc2_w -2549803899336758223
      // 05e: lload 3
      // 05f: pop2
      // 060: pop2
      // 061: checkcast java/lang/MatchException
      // 064: invokestatic org/rusherhack/client/impl/C_801BC5.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 067: athrow
      // 068: aload 6
      // 06a: ldc2_w -2556842137694072987
      // 06d: lload 3
      // 06e: pop2
      // 06f: pop2
      // 070: getstatic org/rusherhack/client/api/feature/hud/HudElement$Alignment.BOTTOM_RIGHT Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment;
      // 073: ldc2_w -2542868705407187659
      // 076: lload 3
      // 077: pop2
      // 078: pop2
      // 079: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 07c: iload 5
      // 07e: ifeq 0bc
      // 081: goto 091
      // 084: ldc2_w -2549803899336758223
      // 087: lload 3
      // 088: pop2
      // 089: pop2
      // 08a: checkcast java/lang/MatchException
      // 08d: invokestatic org/rusherhack/client/impl/C_801BC5.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 090: athrow
      // 091: ifeq 0bb
      // 094: goto 0a4
      // 097: ldc2_w -2549803899336758223
      // 09a: lload 3
      // 09b: pop2
      // 09c: pop2
      // 09d: checkcast java/lang/MatchException
      // 0a0: invokestatic org/rusherhack/client/impl/C_801BC5.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0a3: athrow
      // 0a4: bipush 1
      // 0a5: dup
      // 0a6: dup
      // 0a7: pop2
      // 0a8: goto 0b8
      // 0ab: ldc2_w -2549803899336758223
      // 0ae: lload 3
      // 0af: pop2
      // 0b0: pop2
      // 0b1: checkcast java/lang/MatchException
      // 0b4: invokestatic org/rusherhack/client/impl/C_801BC5.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0b7: athrow
      // 0b8: goto 0bf
      // 0bb: bipush 0
      // 0bc: bipush 1
      // 0bd: dup
      // 0be: pop2
      // 0bf: istore 7
      // 0c1: dconst_0
      // 0c2: dstore 8
      // 0c4: dconst_0
      // 0c5: dstore 10
      // 0c7: dconst_0
      // 0c8: dstore 12
      // 0ca: bipush 5
      // 0cb: bipush 3
      // 0cc: ishr
      // 0cd: bipush 1
      // 0ce: dup
      // 0cf: pop2
      // 0d0: dup
      // 0d1: istore 14
      // 0d3: aload 0
      // 0d4: ldc2_w -2541696657826176821
      // 0d7: lload 3
      // 0d8: pop2
      // 0d9: pop2
      // 0da: invokevirtual org/rusherhack/client/api/feature/hud/ListHudElement.getMembers ()Ljava/util/List;
      // 0dd: ldc2_w -2553778571387734427
      // 0e0: lload 3
      // 0e1: pop2
      // 0e2: pop2
      // 0e3: invokeinterface java/util/List.size ()I 1
      // 0e8: if_icmpge 309
      // 0eb: aload 0
      // 0ec: ldc2_w -2541696657826176821
      // 0ef: lload 3
      // 0f0: pop2
      // 0f1: pop2
      // 0f2: invokevirtual org/rusherhack/client/api/feature/hud/ListHudElement.getMembers ()Ljava/util/List;
      // 0f5: iload 14
      // 0f7: ldc2_w -2554831345147659626
      // 0fa: lload 3
      // 0fb: pop2
      // 0fc: pop2
      // 0fd: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 102: checkcast org/rusherhack/client/api/feature/hud/ListHudElement$ListItem
      // 105: dup
      // 106: astore 15
      // 108: ldc2_w -2557053111632525529
      // 10b: lload 3
      // 10c: pop2
      // 10d: pop2
      // 10e: invokevirtual org/rusherhack/client/api/feature/hud/ListHudElement$ListItem.getWidth ()D
      // 111: dstore 16
      // 113: iload 14
      // 115: aload 0
      // 116: ldc2_w -2541696657826176821
      // 119: lload 3
      // 11a: pop2
      // 11b: pop2
      // 11c: invokevirtual org/rusherhack/client/api/feature/hud/ListHudElement.getMembers ()Ljava/util/List;
      // 11f: ldc2_w -2553778571387734427
      // 122: lload 3
      // 123: pop2
      // 124: pop2
      // 125: invokeinterface java/util/List.size ()I 1
      // 12a: bipush 3
      // 12b: bipush 1
      // 12c: ishr
      // 12d: dup
      // 12e: dup
      // 12f: pop2
      // 130: isub
      // 131: iload 5
      // 133: ifeq 161
      // 136: if_icmpne 15f
      // 139: goto 149
      // 13c: ldc2_w -2549803899336758223
      // 13f: lload 3
      // 140: pop2
      // 141: pop2
      // 142: checkcast java/lang/MatchException
      // 145: invokestatic org/rusherhack/client/impl/C_801BC5.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 148: athrow
      // 149: bipush 5
      // 14a: bipush 2
      // 14b: ishr
      // 14c: dup
      // 14d: dup
      // 14e: pop2
      // 14f: goto 163
      // 152: ldc2_w -2549803899336758223
      // 155: lload 3
      // 156: pop2
      // 157: pop2
      // 158: checkcast java/lang/MatchException
      // 15b: invokestatic org/rusherhack/client/impl/C_801BC5.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 15e: athrow
      // 15f: bipush 0
      // 160: bipush 1
      // 161: dup
      // 162: pop2
      // 163: istore 18
      // 165: dload 16
      // 167: iload 5
      // 169: ifeq 194
      // 16c: dload 12
      // 16e: dcmpl
      // 16f: ifle 196
      // 172: goto 182
      // 175: ldc2_w -2549803899336758223
      // 178: lload 3
      // 179: pop2
      // 17a: pop2
      // 17b: checkcast java/lang/MatchException
      // 17e: invokestatic org/rusherhack/client/impl/C_801BC5.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 181: athrow
      // 182: dload 16
      // 184: goto 194
      // 187: ldc2_w -2549803899336758223
      // 18a: lload 3
      // 18b: pop2
      // 18c: pop2
      // 18d: checkcast java/lang/MatchException
      // 190: invokestatic org/rusherhack/client/impl/C_801BC5.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 193: athrow
      // 194: dstore 12
      // 196: aload 6
      // 198: ifnull 241
      // 19b: ldc2_w -2553920486992608159
      // 19e: lload 3
      // 19f: pop2
      // 1a0: pop2
      // 1a1: getstatic org/rusherhack/client/impl/C_72F997.ҝ [I
      // 1a4: aload 6
      // 1a6: ldc2_w -2557523451470914683
      // 1a9: lload 3
      // 1aa: pop2
      // 1ab: pop2
      // 1ac: invokevirtual java/lang/Enum.ordinal ()I
      // 1af: iaload
      // 1b0: tableswitch 49 1 5 72 72 86 86 122
      // 1d4: ldc2_w -2549803899336758223
      // 1d7: lload 3
      // 1d8: pop2
      // 1d9: pop2
      // 1da: checkcast java/lang/MatchException
      // 1dd: invokestatic org/rusherhack/client/impl/C_801BC5.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1e0: athrow
      // 1e1: new java/lang/MatchException
      // 1e4: dup
      // 1e5: aconst_null
      // 1e6: dup
      // 1e7: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 1ea: athrow
      // 1eb: ldc2_w -2549803899336758223
      // 1ee: lload 3
      // 1ef: pop2
      // 1f0: pop2
      // 1f1: checkcast java/lang/MatchException
      // 1f4: invokestatic org/rusherhack/client/impl/C_801BC5.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1f7: athrow
      // 1f8: dload 16
      // 1fa: bipush 0
      // 1fb: ifne 21a
      // 1fe: dup2
      // 1ff: dsub
      // 200: dneg
      // 201: dconst_1
      // 202: dadd
      // 203: goto 23f
      // 206: aload 0
      // 207: ldc2_w -2555459398546182869
      // 20a: lload 3
      // 20b: pop2
      // 20c: pop2
      // 20d: invokevirtual org/rusherhack/client/api/feature/hud/ListHudElement.getWidth ()D
      // 210: dload 16
      // 212: dsub
      // 213: dconst_1
      // 214: dsub
      // 215: iload 5
      // 217: ifne 23f
      // 21a: goto 1fa
      // 21d: ldc2_w -2549803899336758223
      // 220: lload 3
      // 221: pop2
      // 222: pop2
      // 223: checkcast java/lang/MatchException
      // 226: invokestatic org/rusherhack/client/impl/C_801BC5.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 229: athrow
      // 22a: aload 0
      // 22b: ldc2_w -2555459398546182869
      // 22e: lload 3
      // 22f: pop2
      // 230: pop2
      // 231: invokevirtual org/rusherhack/client/api/feature/hud/ListHudElement.getWidth ()D
      // 234: ldc2_w 2.0
      // 237: ddiv
      // 238: dload 16
      // 23a: ldc2_w 2.0
      // 23d: ddiv
      // 23e: dsub
      // 23f: dstore 8
      // 241: dload 16
      // 243: ldc2_w 2.0
      // 246: dadd
      // 247: dstore 16
      // 249: aload 15
      // 24b: ldc2_w -2555857071440516950
      // 24e: lload 3
      // 24f: pop2
      // 250: pop2
      // 251: invokevirtual org/rusherhack/client/api/feature/hud/ListHudElement$ListItem.getHeight ()D
      // 254: dconst_1
      // 255: dadd
      // 256: iload 18
      // 258: iload 5
      // 25a: ifeq 287
      // 25d: ifeq 286
      // 260: goto 270
      // 263: ldc2_w -2549803899336758223
      // 266: lload 3
      // 267: pop2
      // 268: pop2
      // 269: checkcast java/lang/MatchException
      // 26c: invokestatic org/rusherhack/client/impl/C_801BC5.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 26f: athrow
      // 270: bipush 4
      // 271: bipush 5
      // 272: ixor
      // 273: dup
      // 274: dup
      // 275: pop2
      // 276: goto 28a
      // 279: ldc2_w -2549803899336758223
      // 27c: lload 3
      // 27d: pop2
      // 27e: pop2
      // 27f: checkcast java/lang/MatchException
      // 282: invokestatic org/rusherhack/client/impl/C_801BC5.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 285: athrow
      // 286: bipush 0
      // 287: bipush 1
      // 288: dup
      // 289: pop2
      // 28a: i2d
      // 28b: dadd
      // 28c: dstore 19
      // 28e: dload 8
      // 290: dconst_1
      // 291: dsub
      // 292: dstore 21
      // 294: iload 7
      // 296: ifeq 2b9
      // 299: aload 0
      // 29a: ldc2_w -2555661180585378876
      // 29d: lload 3
      // 29e: pop2
      // 29f: pop2
      // 2a0: invokevirtual org/rusherhack/client/api/feature/hud/ListHudElement.getHeight ()D
      // 2a3: dload 10
      // 2a5: dsub
      // 2a6: dload 19
      // 2a8: dsub
      // 2a9: goto 2bb
      // 2ac: ldc2_w -2549803899336758223
      // 2af: lload 3
      // 2b0: pop2
      // 2b1: pop2
      // 2b2: checkcast java/lang/MatchException
      // 2b5: invokestatic org/rusherhack/client/impl/C_801BC5.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 2b8: athrow
      // 2b9: dload 10
      // 2bb: dstore 23
      // 2bd: bipush 4
      // 2be: bipush 1
      // 2bf: dup
      // 2c0: pop2
      // 2c1: newarray 7
      // 2c3: bipush 1
      // 2c4: dup
      // 2c5: pop2
      // 2c6: dup
      // 2c7: bipush 3
      // 2c8: bipush 3
      // 2c9: ixor
      // 2ca: bipush 1
      // 2cb: dup
      // 2cc: pop2
      // 2cd: dload 21
      // 2cf: dastore
      // 2d0: dup
      // 2d1: bipush 2
      // 2d2: bipush 3
      // 2d3: ixor
      // 2d4: dup
      // 2d5: dup
      // 2d6: pop2
      // 2d7: dload 23
      // 2d9: dastore
      // 2da: dup
      // 2db: bipush 2
      // 2dc: bipush 1
      // 2dd: dup
      // 2de: pop2
      // 2df: dload 16
      // 2e1: dastore
      // 2e2: dup
      // 2e3: bipush 3
      // 2e4: bipush 1
      // 2e5: dup
      // 2e6: pop2
      // 2e7: dload 19
      // 2e9: dastore
      // 2ea: astore 15
      // 2ec: dload 10
      // 2ee: aload 2
      // 2ef: aload 15
      // 2f1: ldc2_w -2558044562145619183
      // 2f4: lload 3
      // 2f5: pop2
      // 2f6: pop2
      // 2f7: invokeinterface java/util/function/Consumer.accept (Ljava/lang/Object;)V 2
      // 2fc: iinc 14 1
      // 2ff: dload 19
      // 301: dadd
      // 302: dstore 10
      // 304: iload 14
      // 306: goto 0d3
      // 309: return
   }

   @Override
   public PanelHandlerBase<?> getHudManagerPanel() {
      long var1 = c ^ 54576759125101L;
      long var10001 = 7268083400872871607L;
      return this.ȓ;
   }

   static {
      e();
      long var0 = c ^ 50122022114987L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[9];
      int var5 = 0;
      String var6 = "\u009f|´-Ê\u0083\u007f[×äûø4¾ ²ã\u0018-Ì\u0086YpðÁ8³ö>rÎO\u008f\u0090£@úÞ¿Í]\u0083Ô\u0017×íL\"<ë}:Ön\u000eU";
      int var7 = "\u009f|´-Ê\u0083\u007f[×äûø4¾ ²ã\u0018-Ì\u0086YpðÁ8³ö>rÎO\u008f\u0090£@úÞ¿Í]\u0083Ô\u0017×íL\"<ë}:Ön\u000eU".length();
      byte var4 = 0;

      label23:
      while (true) {
         int var10001 = var4;
         var4 += 8;
         byte[] var9 = var6.substring(var10001, var4).getBytes("ISO-8859-1");
         long[] var14 = var8;
         var10001 = var5++;
         long var17 = ((long)var9[0] & 255L) << 56
            | ((long)var9[1] & 255L) << 48
            | ((long)var9[2] & 255L) << 40
            | ((long)var9[3] & 255L) << 32
            | ((long)var9[4] & 255L) << 24
            | ((long)var9[5] & 255L) << 16
            | ((long)var9[6] & 255L) << 8
            | (long)var9[7] & 255L;
         byte var19 = -1;

         while (true) {
            long var10 = var17;
            byte[] var12 = var2.doFinal(
               new byte[]{
                  (byte)((int)(var10 >>> 56)),
                  (byte)((int)(var10 >>> 48)),
                  (byte)((int)(var10 >>> 40)),
                  (byte)((int)(var10 >>> 32)),
                  (byte)((int)(var10 >>> 24)),
                  (byte)((int)(var10 >>> 16)),
                  (byte)((int)(var10 >>> 8)),
                  (byte)((int)var10)
               }
            );
            long var21 = ((long)var12[0] & 255L) << 56
               | ((long)var12[1] & 255L) << 48
               | ((long)var12[2] & 255L) << 40
               | ((long)var12[3] & 255L) << 32
               | ((long)var12[4] & 255L) << 24
               | ((long)var12[5] & 255L) << 16
               | ((long)var12[6] & 255L) << 8
               | (long)var12[7] & 255L;
            switch (var19) {
               case 0:
                  var14[var10001] = var21;
                  if (var4 >= var7) {
                     e = var8;
                     f = new Integer[9];
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "Í\u0019jsµ\u000f¬}·×\u0083Ak\u0016Êº";
                  var7 = "Í\u0019jsµ\u000f¬}·×\u0083Ak\u0016Êº".length();
                  var4 = 0;
            }

            byte var16 = var4;
            var4 += 8;
            var9 = var6.substring(var16, var4).getBytes("ISO-8859-1");
            var14 = var8;
            var10001 = var5++;
            var17 = ((long)var9[0] & 255L) << 56
               | ((long)var9[1] & 255L) << 48
               | ((long)var9[2] & 255L) << 40
               | ((long)var9[3] & 255L) << 32
               | ((long)var9[4] & 255L) << 24
               | ((long)var9[5] & 255L) << 16
               | ((long)var9[6] & 255L) << 8
               | (long)var9[7] & 255L;
            var19 = 0;
         }
      }
   }

   private static MatchException a(MatchException var0) {
      return var0;
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 11988;
      if (f[var3] == null) {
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
         long var5 = e[var3];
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
         Object[] var9 = (Object[])j.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               j.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("org/rusherhack/client/impl/C_801BC5", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         f[var3] = var15;
      }

      return f[var3];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = b(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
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
         throw new RuntimeException("org/rusherhack/client/impl/C_801BC5" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int q(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (p[var4] != null) {
         return var4;
      } else {
         Object var5 = m[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 25;
               case 1 -> 11;
               case 2 -> 28;
               case 3 -> 0;
               case 4 -> 62;
               case 5 -> 54;
               case 6 -> 4;
               case 7 -> 17;
               case 8 -> 12;
               case 9 -> 5;
               case 10 -> 63;
               case 11 -> 30;
               case 12 -> 18;
               case 13 -> 21;
               case 14 -> 10;
               case 15 -> 26;
               case 16 -> 8;
               case 17 -> 35;
               case 18 -> 46;
               case 19 -> 50;
               case 20 -> 31;
               case 21 -> 13;
               case 22 -> 39;
               case 23 -> 43;
               case 24 -> 49;
               case 25 -> 36;
               case 26 -> 40;
               case 27 -> 16;
               case 28 -> 2;
               case 29 -> 45;
               case 30 -> 3;
               case 31 -> 55;
               case 32 -> 32;
               case 33 -> 24;
               case 34 -> 29;
               case 35 -> 23;
               case 36 -> 58;
               case 37 -> 52;
               case 38 -> 38;
               case 39 -> 53;
               case 40 -> 1;
               case 41 -> 7;
               case 42 -> 33;
               case 43 -> 42;
               case 44 -> 48;
               case 45 -> 60;
               case 46 -> 6;
               case 47 -> 9;
               case 48 -> 15;
               case 49 -> 47;
               case 50 -> 34;
               case 51 -> 27;
               case 52 -> 56;
               case 53 -> 61;
               case 54 -> 44;
               case 55 -> 37;
               case 56 -> 22;
               case 57 -> 20;
               case 58 -> 41;
               case 59 -> 19;
               case 60 -> 57;
               case 61 -> 14;
               case 62 -> 59;
               default -> 51;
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

            p[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void e() {
      m[0] = "(`\u000e\u001a,J4z\fF6^$yGW2V\"|\u001d\u001a?O.<\u001c]pz+w\u0004Q0K\u000fs\u0007P2Z5P\bG;";
      m[1] = double.class;
      p[1] = "java/lang/Double";
      m[2] = int.class;
      p[2] = "java/lang/Integer";
      m[3] = boolean.class;
      p[3] = "java/lang/Boolean";
      m[4] = "8F}5Q:$\\\u007fiK.4_4xO&2Zn5J\"'X4н";
      m[5] = "\u0013TSBOP\u000fNQ\u001eUD\u001fM\u001a\u000fQL\u0019H@BTH\fJ\u001aК";
      m[6] = "'m\u0005w\u0016f;w\u0007+\fr+tL:\bz-q\u0016w\r~8sLӓ";
      m[7] = "bl\u001ei\u0016$ic\u000f&u)|n\u0000M@+m}\u001caW&";
      m[8] = "Z8Lq\u001d\u001dF\"N-\u0007\tV!\u0005<\u0003\u0001P$_q\u000e\u0018\\d^6A;V+G:\u000b-Y/F:\u0001\u001cw+X:";
      m[9] = "\u001b\bq}:R\u0007\u0012s! F\u0017\u001180$N\u0011\u0014b})W\u001dTp6)S\u0001\bs} R\u0010T^&,b\u0018\u001f{6&SP)x28w\u001b\u0013x'";
      m[10] = "\u0019\u0015C_R/0,_EPs*8OF\u001bb.0ICA/#)E\u0003Sd#-Y_P/*,H\u0003}t&\u001c@HXd,-\b~[`2\tCD[uy";
      m[11] = "\u000e=BE&0\u0012'@\u0019<$\u0002$\u000b\b;7\u0004aV\u000e 1\b!BE\u0007 \u0015;L\u00053";
      m[12] = ":z\u0019I]r1u\b\u0006<|:~\f\\";
      m[13] = "O'd{K/O's'G Uls9G5R\u001d!e\u0012w";
      m[14] = "\u0019\u0011-M\u0019C\u0012\u001e<\u0002zN\u0007\u0018";
      m[15] = "\u0000\u0016\u0002W;6\u001c\f\u0000\u000b!\"\f\u000fK\u001a%*\n\n\u0011W .\u001f\bK҆";
      m[16] = "UM/99*IW-e#>YTft$-_\u0011;r?+SQ/9\u0005*W]-e\u0018:NK!y,";
      m[17] = "Y1\u0001Pi<R>\u0010\u001f\u000e>G5\u0010T5";
      m[18] = "\f\npas\u0003\u0010\u0010r=i\u0017\u0000\u00139,m\u001f\u0006\u0016ca`\u0006\nVq*`\u0002\u0016\nrai\u0003\u0007V_:e3\u000f\u001dz*o\u0002";
      m[19] = "{\u000ehT!3{\u000e\u007f\b-<aE\u007f\u0016-)f4/K|";
      m[20] = "\u0011\u000f\u0013V\u0005~\r\u0015\u0011\n\u001fj\u001d\u0016Z\u001b\u001bb\u001b\u0013\u0000V\u0016{\u0017S3\u0014\u0018i\u001f\u0011\u0007";
      m[21] = "3\u001aX~O4/\u0000Z\"U ?\u0003\u00113Q(9\u0006K~\\15FJ9\u0013\u00040\rR5S5\u001e\tL5";
      m[22] = "b\r<S\u00117~\u0017>\u000f\u000b#n\u0014u\u001e\u000f+h\u0011/S\u00022dQ(\u0018\u00176d\u0011<S -a\u0010).\u00066y\u00165\u001a";
      m[23] = "AM^H-\t]W\\\u00147\u001dMT\u0017\u00050\u000eK\u0011L\u00126\u0010]\u0011z\t3\u0013\\jM\u000f3\u000f";
      m[24] = " \u0013(\t\u0001'<\t*U\u001b3,\naD\u001f;*\u000f;\t\u0012\"&O)B\u0012&:\u0013*\t\u001b'+O\u001dB\u0000;5\u0004.E\u001f7\u0007\u0014+b\u001f7\"\u0004!S";
      m[25] = "&=6}A?:'4![+*$\u007f0_#,!%}R: a$:\u001d\"<+\u007f\u001bF.\u0001.?7_/;\r0 V";
      m[26] = " PQFmL>XK\t\u000fP9E";
      m[27] = "\u001a\u001b\u0015\t<s\u0006\u0001\u0017U&g\u0016\u0002\\D\"o\u0010\u0007\u0006\t'k\u0005\u0005\\×";
      m[28] = "J\u0016\"|F\u001aT\u001e83!\u001bE\u00055i\u0007\u001d";
      m[29] = "OZ>\u0015F~CR?^\u000frCX>TO?OZ?WDrX\u001b\u001fRRe_";
      m[30] = float.class;
      p[30] = "java/lang/Float";
      m[31] = "R\u000bD)\u0006~N\u0011Fu\u001cj^\u0012\rd\u0018bX\u0017W)\u0015{TWEb\u0015\u007fH\u000bF)\u001c~YWkr\u0010NQ\u001cNb\u001a\u007f\u00198On\u0013eP\u001cMs";
      m[32] = "$>P\u0016;\u000e8$RJ!\u001a('\u0019[%\u0012.\"C\u0016(\u000b\"bQ](\u000f>>R\u0016!\u000e/b{Q:\u000f\u00039S}%\u001e&)YL";
      m[33] = "\u001d8)\u001cEL\u0001\"+@_X\u0011!`Q[P\u0017$:\u001cVI\u001bd(WVM\u00078+\u001c_L\u0016d\u0002[DM:?*w[\\\u001f/ F\u0013u\u001b9:{C\\\u001f";
      m[34] = "d0dGSEx*f\u001bIQh)-\nMYn,wGH]{.-Ҍ";
      m[35] = "R\u0003";
      m[36] = "2#\u0018Lbh,+\u0002\u0003*h6!\u001aD#sv\u0001\u0001C?h5'\u001c";
      m[37] = void.class;
      p[37] = "java/lang/Void";
      m[38] = "40ZNVE(*X\u0012LQ8)\u0013\u0003HY>,INE@2l[\u0005ED.0XNLE?lt(QT\u001e.X\rA^/";
      m[39] = ",zU\u0005XY0`WYBM c\u001cHFE&fF\u0005K\\*&@NDH&z\u001cMEB7&{mEB7ZWENI1m@";
      m[40] = "Q\"\u0013\u000e\u000f<M8\u0011R\u0015(];ZC\u0011 [>\u0000\u000e\u0014$N<ZÚ";
      m[41] = "*P\u0004\u0014q\u001c*P\u0013H}\u00130\u001b\u0013V}\u00067jF\t$";
      m[42] = "\f@#\\@=\u0010Z!\u0000Z)\u0000Yj\u0011]:\u0006\u001c7\u0017F<\n\\#\\p'\f^!\u0013\\\u001b\u0006F0\u001b\\/";
      m[43] = "\b46H\u0007\u0004\u0003;'\u0007k\u0007\r9%HG";
      m[44] = "\"\u0007eW\u0010{>\u001dg\u000b\no.\u001e,\u001a\u000eg(\u001bvW\u0003~$[p\u001c\fj(\u0007,00k#\u0011g\u000b\u0007|\u007f1";
      m[45] = "\u001c\u0017m/\f'\u001c\u0017zs\u0000(\u0006\\zm\u0000=\u0001--2V";
      m[46] = "\u0003vP2\rB\byA}gA\u001cuJ6";
      m[47] = "\u001e)\u0013\t\u001cX\u00023\u0011U\u0006L\u00120ZD\u0002D\u00145\u0000\t\u000f]\u0018u\u0006B\u0000I\u0014)Zu\u000bC\u0015>\u0006d\u0001C\u0005>\fS";
      m[48] = ">*[\u0012sZ<4\u0012qxA#1D\u000fa\u00077\u000bH]z^";
      m[49] = "%8=\u0003Ss;0'L5g<1\u0006\u0003\r";
      m[50] = "\u0013\u001e\u000b[Pk\u0013\u001e\u001c\u0007\\d\tU\u001c\u0019\\q\u000e$LC\n7";
      m[51] = "L'";
      m[52] = "S\u0010os,\u001dN\u00057Qm\u0010V\u0003";
      m[53] = "sa\u001f(4Vo{\u001dt.B\u007fxVe*Jy}\f('Su=\nc(GyaVO\u0014Frw\u001dt'ApvJB";
      m[54] = "-nv\u0005 31ttY:'!w?H>/'re\u0005;+2p?կ";
      m[55] = "?DY-e\u0001#^[q\u007f\u00153]\u0010`{\u001d5XJ-ш";
      m[56] = "\u0016\u000f\u0015\u0007IJ\n\u0015\u0017[S^\u001a\u0016\\JWV\u001c\u0013\u0006\u0007RR\t\u0011\\҉";
      m[57] = "E?!\u001az\u0011E?6Fv\u001e_t6Xv\u000bX\u0005f\u0007%";
      m[58] = ".\u0004\u001b/)e2\u001e\u0019s3q\"\u001dRb7y$\u0018\b/2}1\u001aRs>~%\u0013\u000e/ȶ";
      m[59] = "z`7RI\u001fx~~1B\u0004g{(O[Bs";
      m[60] = "\u0003c~_S:\u001fy|\u0003I.\u000fz7\u0012M&\t\u007fm_@?\u0005?l\u0018\u000f?\r\u007f|\u001d\u000f\u001f\r\u007f|\u001di.\u0002uu\u0014S\r\rb|";
      m[61] = "H+/XE\u0004H+8\u0004I\u000bR`8\u001aI\u001eU\u0011lB\u001e";
      m[62] = "=\t\u0015rbZn\\\u000eq,`ԭ0\t{f\u001a}\f\u001e.g\u0005";
      m[63] = "}PQjpm2\u0000\blK,k^\u0010g\f<\u0002\u0003\u000731mhD\u0015v3R}PQjpm2\u0000\blK";
      m[64] = "hAki6r;\u0014pjxHҲxw`22(D`53-";
      m[65] = "<=<[U:9asG4;?&\nAL4;Zz_Ion#x\u001d\f;R";
      m[66] = "\u0019\bsu8QR^r//4ԟ2wt>[EK3wiE@2";
      m[67] = "E.l\u0015%Y[)(\u0011JRU?7\nJ\u0001\u0004n:S;\u0004\u0002(n\u0012JB\b27\f&\u0007\u0000 nl2GCo7\u0013&Q\b-V";
      m[68] = "VE\u0015PA\u001bXS\u000f\u0011\u007f\u001dYU>E\u001e\u001dTU~\u0011\u0015KN\u0016\u0014V\u0007\u000eL)";
      m[69] = "\u001a,-\u0012<\f_$?K\\\u001b\r`\u0003\u001e2\t\u001dx3(<\t\f{0( \t\u001cqOI`P]z Ke\u0019\u0019\u001c7\f'_\u0001c#\u001al\u001d`";
      m[70] = "\r)\ns[\u001e\buEo:\u001f\u000e2+d^\r\u000e\u0014:G:I\u00193N1CK[v\u001a\r";
      m[71] = "jr-|\u0010v`qh.ug\u007f{~eutdm(~\n`r&j\u001f";
      m[72] = "\u007fuc\u0003U\b?8;E\u000efˣId\u0006P\u0018/vmX\u000f\u001fF-=XM\u000fy$c\u0007Jf\"tcEZY+*<B3\u0002{*~R\f\u000b%uy;K\u0019=vaD_\u000fv4\u0000";
      m[73] = "MoL\u000b\fD\twL\u000b6ȵ7a_LL\u0002\u000bv\nMS";
      m[74] = "bc\u0019#P\u001ct#\u0002w/Ix<\u0007vFEA2\u0007fB#%gS&IL'b\u001ab/";
      m[75] = "\u0011\u0011\u0010d.%E\u0010\u0004>N>\u0004\u0015\u001a%6+\u0004\u0011\u001a5?BG\u0006\u0001er;EDD1N{\u0004\u0001Gb7yFD\u0013^w8\u0003G@'uzF\u0013|";
      m[76] = "\u0000(M0l*Rv[uQ4Q;zb8?QGE42%UxLjm\"<";
      m[77] = "_pA\u000e\f\u001a\nrH\u00014ɢdw\fQY\u001c\r.Y\u0007[";
      m[78] = "\u00020K\u00159\u001dN\u007fH\t]\u0017R&+B'\u000f\b|R@eJ\\@\u0012\u0001 I\u000f9\u0010Ce\u001d3yQ\u0006fNJ{\u0013C2r";
      m[79] = "HOo\u0002\u0018\u0012\u001dMf\r щs\u0018\"]GANI/\bOqM\ne\\@\u0016L\u000f'X H\u0019MdYJ\u000f\u000b\bffX\u000e\bK\u007f\u0019L\u0018C\t\u001e";
      m[80] = "\u0001$3+c[\u001f#w/\fW\u001a6\t*sAC;v>e\n\u0001Z";
      m[81] = "Kt7Y!>\u001aybQ\u0011lJ4BYw\u007f}%jR|yJ2\fD!aF(`\u0001)s\u001fH";
      m[82] = "F\\\u0001H<'\u000e\\F]cB\u0013\rEDa8\u007f]\u0007\u0019cr\u001a\u0015\u0007^v-\u007f";
      m[83] = "{Fklm{.Mz\u000f`0\bKwjl-9o}ql1(C\u001abgq~K tcv//#e81zEdw}3E\u0016p6{t/QbsyK\u007f\u0013*2g$}\u0016cv\u0001";
      m[84] = "s\u0004Pd$Im\u0003\u0014`KDt\u0013\u0015G&Cr\u0013\fr/E\u000eC\u0000$1\u0017d\u0004\u0012a3(7\u0010SgtBp\u0002\u0016eK\u0011dC\u0010\"!Vv\u0006\u0012\u001drB7\u0000Uw5Pr\u0002j$1U5F\u0013&s\u0010az\u0012b0\u0017o\u0005\u0006t{U\u000e";
      m[85] = "\u0007\u0001N\u0004ff\u0015\u0003R\u0011YԘmS\u0013\u0019g'WBA\u0011c";
      m[86] = "/`\u0013]\u0011\u0001zk\u0002>\u0016Vwr\u001f[\u0010tvt\u0019S6Upb\u0001>D[(s]T\u0003Imqb\u0007\u0017\bk6\b@\u0005Mi\t[D\u0000\n-pY\u0006E^\u00113^\u000e@W~1[G\u00041";
      m[87] = "\u0017)h\tF/\t.,\r)\"\u0010>-*D%\u0016>4\u001fM#jn8ISq\u0000)*\fQNS=k\n\u0016$\u0014/.\b)w\u0000n(OC0\u0012+*p\u0010$S-m\u001aW6\u0016/R\u0014\u0014-\u0014>m\u001dJr\u0013Wk\nTuV.iH\u0011!jn(\r\u0012r\u0013ljHFN\u0012()OH1\u0006>b\r)";
      m[88] = "f(RMST3*[BkŢ]\u007f\u001f\u0012\f\u0007`.\u0012G\u00047cmX\u0013\u000bPbh\u001a\u0017k";
      m[89] = "Oty2\u001dbQs=6roHc<\u000f\u0013e_\nz!Ky\r`=3\u000e{23)r\b<Xt;7\n\u0003\u000b`z1MiLr?3r:X39t\u0018}Jv;K\u0016>Qt*t\u001f`\u000esCr\b~\t6:pJ;]\n;4\t<Su/\"B~2";
      m[90] = "Ht:]md\u0003\";\u0007z\u0001ιN>]9;\u0018+u\u000b8a\u000f";
      m[91] = ";\u0010ot\f\u0000j\u001d:|<R:P\u000foUG+}T*V\u0004-\u0013>mDA/,";
      m[92] = "\u0005RpM\u0007/\u001e\u0012c\u0007e<\r\u0011[\u0011\u00009\r\u0017e|\u0004m\r\u0000 \u0012T-PU\u001e";
      m[93] = "9>8\u0017\u0010x`kn\u0015uȴ\u0005`o\u0011\r/lny\u000bL";
      m[94] = "\u0015\r=\u0010\u0015<\u001b\u001b'Q+:\u001a\u001d\t\tG)\u0017ao\u0002\u0012/H\u000b(\u0010W-w";
      m[95] = "rB\"\u001blS\"\nf\u0000\u0002C!\u0007\u0001\u000ekH!\u0017\u001a\bcC,\u0007Z\\h\u00156D0\u001bzP4{";
      m[96] = "nUn.f\u000eyY){\u0003HyAQ~\u007fJ\u007fI\u0014goJ'\\*pc\rr9";
      m[97] = "cLd<w\u00146Nm3O՞X\u0012*6~\u0015$\tj%4w Mt41M6\u0017ueO\u000f'\f*90\u001b1GhX";
      m[98] = "oI\u0010f\u0014\u001d}K\fs+\u008e\u0005\r\u001c!Q\u001f9\u001aI N";
      m[99] = "\u0015B[\u001b@;ISZYp8\bEMG\u000bUATV_K6\u001b\u0005\u001b_poM\b\u0019E\u001fmHA]#";
      m[100] = "\u001c\u001d&zq1\u000e\u001f:oNƴvY*=43JN\u007f<+";
      m[101] = "QrJ\u001fGB\u0000\u007f\u001f\u0017w\u0010P2*\u001e\u001e\u0007e)\u0010\u001e\u000b\u007f\u00030\nB\u0017\u0018\u00025HFw";
      m[102] = "[|!wNu\u001fd!wtԪ!t,t\bp\u001e04t\b";
      m[103] = "d\n/\u000e\u0016^e\u000fm\nvHZM>\r\f\u00060\n,H\u000e";
      m[104] = "^n-\u00070*A:>TB(P&+mr\"O*l\u000e(s\u0002*W";
      m[105] = "D\u001f8l:E\u0004R`*a+Ձ#b.!\u0010AZ`ldD}[$/cJ\u0002O2d!+";
      m[106] = "'Vl\u0014\u000e)v[9\u001c>{&\u0016\u0006s\u0007~r\u0010h\u0019@l7\u0012W";
      m[107] = "2d\t\u001cYCgf\u0000\u0013aZd9\u0014\u0015\u001bmm2\u001d\u0015\u0007\\r_\u0007\u0000_G4#\u0017\t\u0018\u0018\tf\u0012A\u001b\u001fc!\u0000\u0004\u0019 05A\u0002^Jw'\u0004\u0000aXv$G\u0019\u001eL`o\u0005x";
      m[108] = "-5\u0017_I@mxO\u0019\u0012.Ӎ\t\f\u0018T\u0011uv\u0018\u000e\u001fS\u0014";
      m[109] = ";.\u0018q[ln,\u0011~cĢ\u0000yU.\u0004?=(X{\f\u000f9\u007fPo\\e~m\u0015mc6j,\u0013*\tqxi\u0011\u0015Zu}.UlX78zi/_?=s\u0006-Zvy\u0015";
      m[110] = "\u0016;2\u0015\u0014UG6g\u001d$\u0007\u0017{@\u0016E\u0007\u001cbd\u0014Xh\u001e}vJ\u0014\u0006Blw\b$";
      m[111] = "\u0005\u000e\u0014QwMUFPJ\u0019]VK7DpVV[3NuN[7UE H\u0004]\u0012WeJ;";
      m[112] = "4Q$\u0019\u001dI+\u00057JoM>\u0012\u0018\u001e\u001fQWSbCRK8Qg\n\u0016-";
      m[113] = "\u001deG\f\r\tO;QI0ц!3QH\u000bDX1\u0013\r_x";
      m[114] = "dbO|LLw#H) Cp@H6APj|JM\u001a\u001e;'C\"\u0018\u001brc%";
      m[115] = "\u001c\u0019e>\")\u0007J$}RЏ{T{:(`\u0014]x{o";
      m[116] = "\u00146eU\u000f;\u0014:)Y3%\u0019;Y\u000fU6.*q\u0004^0\u0019=\u0017\u0012\u0003(\u0015'{W\u000b:LG";
      m[117] = "\u001c%\u0006,'h@4\u0007n\u0017L?\u0003%SRQ<\u00127H\u0017b\u0002 A$y>\u0013!\u0003";
      m[118] = "XC\u001bToC\rA\u0012[WA\u00185\u000e]2M\u0005\u0004*W)M\u0019\u0015\u00060;\u001cX\u001fZ\rj\u0011\r\u0017j\t=\u0019\u0019G\u0000N/\\\u001bxSZnZ\\\u0012\u0014H+XcBV\u0000jF\f@SI. ";
      m[119] = "\r7hj\u007f_\f2*n\u001f_I%r6v\\3pi-$\u0004Jr+hp8";
      m[120] = "\u0003\u000e\u007f@(uR\u0003*H\u00183\u0002N\u0015'!\"VH{Mf0\u0013JD_g3PS;Kqx\u00122";
      m[121] = "\u0017c[J)>CbO\u0010I8\u001erZ\n1>\u001cgK\u001d\u0002>\u001ciMpp#\u00055\u000b\tra@a7I3$C2NKqa\u0017\u000e\u000e\u001ap#GdI\b5!x7M\rre\u00015\u000fH&Y";
      m[122] = "x\u0015Mn,J-\u0017Da\u0014ȯC\u0014\u0000:)O,\u0016\u0005sm";
      m[123] = "]?=zQ \u0016`4=n&\u0001~,f\u0002\u0014P?t;nz\u0016\u007fw=\u0017xT:#\u0001";
      m[124] = "N5j\u0001%^\u0001<k\bW\u0004R21\u001f;6\u0006s`Hha\u000es \u0003h\u0002E,)DWXE3jD.Z\u0007v>xm]\u000fs7\u0017oXF7Q";
      m[125] = "VqeE'\u0006DsyP\u0018ս<5i\u0002b\u0004\u0000\"<\u0003}";
      m[126] = "d;&\u00171*19/\u0018\tŰ_lkHnyb=f\u001dfIfjn\t6#!x+\u000b\tp59-Lc7'|/s3uo=1\u001c1p&yW";
      m[127] = "gT[/M4b\b\u00143,5dOz8H'd3\u001di\u001259VUiU f3";
      m[128] = "GnsMZp\u0012=|W\u001c\u000f\u0011;~}\ni\u0012;xJ\u001d\u000f\u0003(8^\bn\u001d/|Zg";
      m[129] = "/:\u0017l{x~7BdK>.z|\u000br/z|\u0013a5=?~,s4>|gSg\"u>\u0006";
      m[130] = "`5L{Cv18\u0019ss*wI\u0010b\u001e1aew%\u0019rv6\u001db\u000b7t\tNvJ13c\td\u000f3\f3K,N-c1Ne\nK";
      m[131] = "b\\RVg\\9\u000f\u0000SX\b?\u001da[<\u001a?a\u000f^*\u001bi\u0002U\u000fg\u001bR";
      m[132] = "N <,\\\u0013\u0005\u007f5kc\u0015\u0012a-0\u000f'C!}icI\u0005`vk\u001aKG%\"W";
      m[133] = "zATx\u0013\u001ejH\u0013'.\r\u007fP\u0012\u007fO\t~9S#\u0010\u000e:HV%VZ{9";
      m[134] = "NB:\t\u001f1\\@&\u001c Ӽ$\u00066NZ3\u0018\u0011cOE";
      m[135] = "{\u0019Xb\u0006H*\u0014\rj6\u0014li\u0019lY\u001avC\f\u0005\fI'\u0018\u0005j\u000eLn\\c";
      m[136] = "\u0019V\u0019rvUI\u0016D'H@\u0019\u001a\u0019\u001fqA\u0005SHfs\u0003@\u0007t";
      m[137] = "`#h)fRrigpY_m~f%\u000e\b2#=I\"M~od/?Vv\u007f";
      m[138] = "cyZ@\u0005\u0004p8]\u0015i\u000bwAW\u000f\u0004\u0010amw\u000f\u0004\u0010Mg\\\u0010\u0002\u0003pfJqP\u00005{\u000f\u001b\u0017\u0012py0H\u0003Sv>Z\u000f\u0011\u0016t\u0001\nMYWjn\bH\u0010\u0013\f";
      m[139] = "VA9B\u0017!\u0006\u0001d\u0017).K\u0012.FU(M\u007f7\u0017S%E\u001b(C@v7";
      m[140] = "\u0010\b\u0015`Dg_XLf\u007f4\b\u001fCd\u0012\u0006\u0006\u0006Tm\u007fa\u0005[S?\u0015&\u0017\u001eQ\u0000";
      m[141] = "NCC\u0018bz\u0017\u0016\u0015\u001a\u0007i\u001f\u0019\u0014\u0018}\u0013\r\u0007F\u0012:o\u001d\u000e\u0001M\u0007*\u0018F\u0002Jmm\n\u0003\u0000u>yK\u0005G\u001fyk\u000e\u0007x\rxhM\u001e\u0007\u0019n#\u000f\u007f";
      m[142] = "\b#\u000fs\ra\u0013pN0}ҍon\u0011w\u0007(\u0000g\u00126@";
      m[143] = "H8=lHyB;x>-{D FadiB1as-3U.{4Ni\u0004c{\u000f\u001doK <lG>\u0006 \u0007?AqEgde\u0010<E\\";
      m[144] = "i-+f#\u0018rm8,A\u000ban\u001a6-\u0018l\u0012|=x\u001e3x;/=\u001c\f";
      m[145] = "K]PgbC\u000fEPgX91SC \"\u0005\rD\u0016!=";
      m[146] = "\u000b\u001a\u0006N,5KW^\bw[Ł&\u001d\t1dSY\t\u001fz&2";
      m[147] = "c\u0001\u0010jx>}\u0006Tn\u00173d\u0016UXv%u\u001bG\u0013.5'\u0005\u0015yi'b\u0007**}fd@@mo#f\u007f\u0013y.%!\u0015Tkk'\u001eFPn,cgD\u0012+x_f\u0000Q,v r\u0016\u001an\u0017";
      m[148] = "#x2\"\b\u000f\"}p&h\u0016tb4u\u0013h\"f+'\u0005\u0016&v%th";
      m[149] = "\u0007t\u007f\t@1\u001c4lC\"\"\u000f7QUC\"\u00027\u0011\u0001Ht\u0018t{FZ1\u001aK";
      m[150] = "`\u0003X;<Up\n\u001fd\u0001Qx\u0000\u000b\\qEeB\u0003bfI\"\u0017f";
      m[151] = "ng\u001e\u0011C'dd[C&2r\u007f$BJ/c8G\u0018\u001bbc\u0003\u0014\u001eT!$`NO\u0019!\u001f";
      m[152] = ")x|\b\tjxu)\u000098(8\u001c\u0004P3(D~\u0005\u0000-z.9\u0017E/E";
      m[153] = "[$\u001b3\u007f^\u000bdFfA_Wfvg;M\u0001&\u000fey\bU\u001aF23L\u0001y\u001cc~L:";
      m[154] = "do3W\u0017\u0011ejqSw\u0006Z(\"T\rI0o0\u0011\u000f";
      m[155] = "<CDDB\u000bp\fGX&\u001ftIX*\u001f\u000e4I\u001b@X\u001cqK$\u0013L]w\fNT^\u0018u3";
      m[156] = "\u007f\\MV{Ea[\tR\u0014Eyh\nNpHcD\u0018/.\u00182\u001f\u0011@,\u001d{[w";
      m[157] = "z\u0015,\u001fxZh_#FG\\{Y&\u0018+n,\u001fxO|9'\u00187\u0004xZlG>CG";
      m[158] = ")GU\u0007_?>K\u0012R:}#BIE^h%F/Z\u0007b'B\u0010SY= +K\u0003Y\u007f0\u0014B]\u0006xY\u0012\u0012QVj9F\u0011@ElY";
      m[159] = "WVk\u0007\u000eO\u0002Tb\b6оl\u001c~YUI\u0016\u0016}\u001c\u0007";
      m[160] = "\nUj{'|\u001cQm*C)\nO\u0000@z,^Io*=>\u001bKP";
      m[161] = "`\u0018\u001eV\u0005p$\u001bIH\u0000\t6N\rr\u0004h2@>D\u0001I0E\u001d]\rsY\u001aL_\u0005o=\u001b\u0017V\ndY";
      m[162] = "Z\u0017z\u0012L\u001dM\u001b=G)[W\u0000`n@_P\u001ap+YOPBe\u0015NC\u0017\u0017\u0000";
      m[163] = "8l;`PE8`wll[5a\u00049\u0001Q5{5&lUfp$c\u0002\u0005&-q]";
      m[164] = "\u0010D-F\u007f\u001cSWy\u001dC^\tL?\u0019/i\u0013B=7*N\nD8\u001a>C\u0005+xAs\u0018\u000fDzD:\\i";
      m[165] = "RX\u000fd\"]\u000eI\u000e&\u0012yq~,\u001bWdlc?\u001cN3RX\u000fd\"]\u000eI\u000e&";
      m[166] = "g\u000e\u001b\\}X'CC\u001a&6Љ2AXx\u000e8\\\u0001\u0015 Hc";
      m[167] = "S-j=]@\u001fbi!9F\b&\njS\u0016\u0018b`-AS\u001a]39\u0000U]7t+EWb";
      m[168] = "3kLN9x!!C\u0017\u0006u>6BBQ\"`a\u001a.?%9`]H`jfcK";
      m[169] = "0>\u001b=(Ne5\n^%\u0005C1\u00034 \u0013bW\u00078~Ejm\u0011<y\u0014\u000emVny\u0018aoS'=~";
      m[170] = "sm?]\b4rh}Yh\u000f\nK\u0013,%\u0015\u0011^\u001egV-6)$\u0000W(t-";
      m[171] = "b&;\u0016^$8(kE#-id\u0015CB-ddU\u0017I{~'?P[>|\u0018";
      m[172] = "w`|v\u0001wuuzcgnzpBz\u0003rq\f%i\u001a4 u'+_`\u001c";
      m[173] = "\u0016\u0016k\u0016\u000ft\b@y\u0015~`\u0018\u0006m\f\u0005wu\u0019>\u001b\u0013$\u001bI~FF\u001a\u0014Fm\u001b@tD\u00060N~";
      m[174] = "Nw\u007f\u0015${\u001fz*\u001d\u0014)O7\u001f\u000e}<^\u001bDK~\u007fXt.\fl:ZK";
      m[175] = "zh\u0015;rphj\t.Mđ\u0010>\u001283j~;Nw/";
      m[176] = "M6W-\u0015\t\u00184^\"-ԟva\u001arJZK0\u0017'Bj\u000er]vL\u0015\u001ad\u00164-";
      m[177] = "e<\u0006TZ`0>\u000f[bʸ^j\u0011\nYgd|\u0015\r\b";
      m[178] = "jF\tMPBx\f\u0006\u0014oOg\u001b\u0007A8\u00189K^-\u0011Ke\u0004Z\u0014\u0013PcF";
      m[179] = "ITQhT`\u0015EP*diWBO6\rj-\u0017T-_2T\u0015\u0016h\u000b\u000e";
      m[180] = "JW0~\u0017L\\\r1/i\u001fY\u0006<j\u0015v\u0002\u0001#nR\u0015XPnni\u000eM\u0016ns\u0016\u001a[],\u0012";
      m[181] = "-\u0001k\u0005u\u0000,Zb\n~d{Qq.t\u0002hf`\u0006\u007f\tnQw`iTv]m\f,\\d\u0004\r";
      m[182] = "HM\u001d\u0011\u001aq\u0019@H\u0019*#I\rvv\u0013&\u001d\u000b\u0019\u001cT4X\t&";
      m[183] = "S\u001fpEPr\u0006\u0014a&Y%\u0010\rlmX#\u0006\u0015lJ<{\u0007O{\u0019V<\u0015\ny&\u0005(T\f>LB:\u0011\u000e\u0001\u001fF?VJx\u001d\u0004z\u0002v;\u001a\f\u007f\u000b\u00199\u001fE;m";
      m[184] = "#(nq[,qvx4fƳ\u001f~x5]af|:p\t]";
      m[185] = "\u007f.y'\u0004F7.>2[#){;\u0012{iF/=5\u000f\u001f?-\u007fp[#";
      m[186] = "uZ:?v8/Tjl\u000b1~\u0018\u000bfg\"sdmm2$,\u000e*\u007fw&\u0013";
      m[187] = "sUu*\u007f\u001d \u0000n)1'Йl\u007fr!\u0019pVn )\u001d";
      m[188] = "o}m'\u0001\re~(ud\rsa3-\u000f\u001a\u001e);6\u0018L}sj{\u0018w.u%8_\u0014t$h8dGrk+\u007f\u0007\u001d#&+D";
      m[189] = "b #\u001b`rt$$J\u0004'b:H =\"6<&Jz0s>\u0019";
      m[190] = "xc:;\r\u000f/yi=b\u0013\u007f\u0012<6\b\u0016+q.|\u0007O";
      m[191] = "\fvXoP1YtQ`hƱ7tC2\u0012m]3Qw\u0010R\u000e'\u0010qW8I5Ush?Qw\u0012oR)UpC\u000b";
      m[192] = "\u000f2-qn\u0019^?xy^_\u000erMp7\\;iwp\"$]pm,>C\\u/(^\\\u001cu)w!H\n>k\u0016";
      m[193] = "%L_addpNVn\\n\u001eJO}%jl\bAhg\u0007#\u0016V|1ua\u0018C>\\";
   }

   private static Class r(long var0, long var2) {
      Class var5 = null;
      int var4 = q(var0, var2);
      Object var6 = m[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(p[var4]);
            m[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field i(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field j(Class var0, String var1, Class var2) {
      Field var3 = i(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = j(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field s(long var0, long var2) {
      int var4 = q(var0, var2);
      Object var5 = m[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = p[var4];
         int var7 = var6.indexOf(8);
         Class var8 = r(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = r(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = i(var12, var10, var11);
            if (var13 != null) {
               m[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = j(var14[var15], var10, var11);
                  if (var13 != null) {
                     m[var4] = var13;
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
               var12 = r(851960170086185L, 0L);
            }
         }
      }
   }

   private static Method i(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method j(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = i(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = j(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method t(long var0, long var2) {
      int var4 = q(var0, var2);
      Object var5 = m[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = p[var4];
         int var7 = var6.indexOf(8);
         Class var8 = r(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = r(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = i(var23, var10, var15, var13, var14);
            if (var26 != null) {
               m[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = r(851960170086185L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = j(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     m[var4] = var19;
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
               var23 = r(851960170086185L, 0L);
            }
         }
      }
   }

   private static MethodHandle e(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 224 && var8 != 194 && var8 != 210 && var8 != '$') {
            var11 = t(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 251) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'N') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = s(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 224) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 194) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 210) {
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

   private static Object e(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = e(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("e".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_801BC5" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
