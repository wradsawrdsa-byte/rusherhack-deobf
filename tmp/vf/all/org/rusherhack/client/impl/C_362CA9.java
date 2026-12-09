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
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.impl.render.C_B3684F;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class C_362CA9 extends BooleanSetting_5D8C20 {
   private long Է;
   private final BooleanSetting Կ;
   private double ռ;
   private int П;
   private double Ȁ;
   private int К;
   private int ҏ;
   private final NumberSetting<Float> ˠ;
   private final NumberSetting<Double> Ď;
   private static final long a = C_D10D50.a(6800886637987936996L, -4745771630193857339L, MethodHandles.lookup().lookupClass()).a(221675355972196L);
   private static final String[] h;
   private static final String[] i;
   private static final Map j = new HashMap(13);
   private static final long k;
   private static final Object[] l = new Object[64];
   private static final String[] m = new String[64];

   public C_362CA9() {
      long var1 = a ^ 64448273491155L;
      short var10005 = 11842;
      long var10006 = 6031962332504192983L ^ var1;
      super(C_B3684F.ȭ("Rpeqsv~x\\pwp"));
      short var10007 = 26711;
      long var10008 = 8863582158236496323L ^ var1;
      var10008 = -7549727341313119783L;
      String var21 = "o>Y+X";
      long var10009 = -7549703144352959145L;
      Double var27 = 5.0;
      long var10010 = -7549703144352959145L;
      Double var31 = 1.0;
      long var10011 = -7549703144352959145L;
      this.Ď = new NumberSetting<>(var21, var27, var31, 10.0);
      short var16 = 3990;
      long var22 = 976621655075968512L ^ var1;
      long var23 = -7549841754942366988L;
      String var17 = C_B3684F.ȭ("Ls~|z");
      var10008 = -7548506379779897803L;
      Float var24 = 1.0F;
      var10009 = -7548506379779897803L;
      Float var29 = 0.1F;
      var10010 = -7548506379779897803L;
      this.ˠ = new NumberSetting<>(var17, var24, var29, 1.0F);
      var10005 = 13250;
      var10006 = 1500907374086056533L ^ var1;
      var10006 = -7549727341313119783L;
      int var20 = 5 >> 2;
      int var30 = 5 >> 2;
      long var25 = -7548392096457854389L;
      this.Կ = new BooleanSetting("Speed", Boolean.valueOf((boolean)var20));
      int var10003 = 1;
      Setting[] var10001 = new Setting[2];
      var10003 = (boolean)1;
      var10003 = 5 >> 3;
      int var12 = 1;
      long var13 = -7548098209611623671L;
      var10001[var10003] = this.Ď;
      var10003 = 3 >> 1;
      var12 = 3 >> 1;
      long var15 = -7550036635068436633L;
      var10001[var10003] = this.ˠ;
      c<"£">(this, var10001, -7549027492153099750L, var1);
      long var10004 = -7549641490153473898L;
      this.ռ = 0.0;
      long var10002 = -7550985270115037639L;
      this.Ȁ = 0.0;
      int var4 = 2 ^ 3;
      int var9 = 2 ^ 3;
      int var3 = 2 ^ 3;
      var10004 = -7549112476398731531L;
      this.К = var4;
      var10002 = -7548131568851766251L;
      this.П = var3;
   }

   @Override
   public void Ή(int param1, int param2, RenderContext param3, IRenderer2D param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_362CA9.a J
      // 003: ldc2_w 39015738586605
      // 006: lxor
      // 007: lstore 5
      // 009: ldc2_w 434066721164640364
      // 00c: lload 5
      // 00e: invokedynamic P (JJ)[Lorg/rusherhack/core/setting/Setting; bsm=org/rusherhack/client/impl/C_362CA9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: astore 7
      // 015: aload 0
      // 016: iload 2
      // 017: istore 0
      // 018: astore 2
      // 019: ldc2_w 432682640381342131
      // 01c: lload 5
      // 01e: invokedynamic u (JJ)Lorg/rusherhack/client/impl/C_9D5899; bsm=org/rusherhack/client/impl/C_362CA9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 023: ldc2_w 432579165752299898
      // 026: lload 5
      // 028: invokedynamic £ (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/graphic/TextureGraphic; bsm=org/rusherhack/client/impl/C_362CA9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02d: dup
      // 02e: astore 1
      // 02f: ifnonnull 033
      // 032: return
      // 033: aload 2
      // 034: aload 7
      // 036: ifnull 067
      // 039: ldc2_w 434220454945347741
      // 03c: lload 5
      // 03e: invokedynamic ò (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_362CA9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 043: getstatic org/rusherhack/client/impl/C_362CA9.k J
      // 046: l2i
      // 047: if_icmplt 077
      // 04a: goto 058
      // 04d: ldc2_w 433703113364362849
      // 050: lload 5
      // 052: invokedynamic P (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_362CA9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 057: athrow
      // 058: aload 2
      // 059: goto 067
      // 05c: ldc2_w 433703113364362849
      // 05f: lload 5
      // 061: invokedynamic P (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_362CA9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 066: athrow
      // 067: bipush 5
      // 068: bipush 3
      // 069: ishr
      // 06a: bipush 1
      // 06b: dup
      // 06c: pop2
      // 06d: ldc2_w 434220454945347741
      // 070: lload 5
      // 072: invokedynamic Ö (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/C_362CA9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: ldc2_w 433416620561974255
      // 07a: lload 5
      // 07c: invokedynamic u (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/C_362CA9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: ldc2_w 433274036240772107
      // 084: lload 5
      // 086: invokedynamic £ (Ljava/lang/Object;JJ)Lnet/minecraft/class_1041; bsm=org/rusherhack/client/impl/C_362CA9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: astore 0
      // 08c: ldc2_w 432682640381342131
      // 08f: lload 5
      // 091: invokedynamic u (JJ)Lorg/rusherhack/client/impl/C_9D5899; bsm=org/rusherhack/client/impl/C_362CA9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: ldc2_w 433669464289720330
      // 099: lload 5
      // 09b: invokedynamic ò (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_362CA9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a0: aload 0
      // 0a1: ldc2_w 432734239180775985
      // 0a4: lload 5
      // 0a6: invokedynamic £ (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_362CA9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: idiv
      // 0ac: i2f
      // 0ad: aload 2
      // 0ae: ldc2_w 434307432857009753
      // 0b1: lload 5
      // 0b3: invokedynamic ò (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/C_362CA9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8: ldc2_w 433810321537768044
      // 0bb: lload 5
      // 0bd: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_362CA9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: checkcast java/lang/Float
      // 0c5: ldc2_w 433251860630668990
      // 0c8: lload 5
      // 0ca: invokedynamic £ (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/C_362CA9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cf: fmul
      // 0d0: f2i
      // 0d1: istore 8
      // 0d3: ldc2_w 432682640381342131
      // 0d6: lload 5
      // 0d8: invokedynamic u (JJ)Lorg/rusherhack/client/impl/C_9D5899; bsm=org/rusherhack/client/impl/C_362CA9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd: ldc2_w 433069746155543893
      // 0e0: lload 5
      // 0e2: invokedynamic ò (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_362CA9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: aload 0
      // 0e8: ldc2_w 432734239180775985
      // 0eb: lload 5
      // 0ed: invokedynamic £ (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_362CA9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2: idiv
      // 0f3: i2f
      // 0f4: aload 2
      // 0f5: ldc2_w 434307432857009753
      // 0f8: lload 5
      // 0fa: invokedynamic ò (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/C_362CA9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff: ldc2_w 433810321537768044
      // 102: lload 5
      // 104: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_362CA9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 109: checkcast java/lang/Float
      // 10c: ldc2_w 433251860630668990
      // 10f: lload 5
      // 111: invokedynamic £ (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/C_362CA9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 116: fmul
      // 117: f2i
      // 118: istore 9
      // 11a: aload 2
      // 11b: ldc2_w 435612242564194055
      // 11e: lload 5
      // 120: invokedynamic ò (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_362CA9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 125: dconst_0
      // 126: dcmpg
      // 127: aload 7
      // 129: ifnull 164
      // 12c: ifge 157
      // 12f: goto 13d
      // 132: ldc2_w 433703113364362849
      // 135: lload 5
      // 137: invokedynamic P (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_362CA9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13c: athrow
      // 13d: aload 2
      // 13e: dconst_0
      // 13f: ldc2_w 435612242564194055
      // 142: lload 5
      // 144: invokedynamic Ö (Ljava/lang/Object;DJJ)V bsm=org/rusherhack/client/impl/C_362CA9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 149: goto 157
      // 14c: ldc2_w 433703113364362849
      // 14f: lload 5
      // 151: invokedynamic P (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_362CA9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 156: athrow
      // 157: aload 2
      // 158: ldc2_w 433560464355912104
      // 15b: lload 5
      // 15d: invokedynamic ò (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_362CA9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 162: dconst_0
      // 163: dcmpg
      // 164: aload 7
      // 166: ifnull 1b0
      // 169: ifge 194
      // 16c: goto 17a
      // 16f: ldc2_w 433703113364362849
      // 172: lload 5
      // 174: invokedynamic P (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_362CA9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 179: athrow
      // 17a: aload 2
      // 17b: dconst_0
      // 17c: ldc2_w 433560464355912104
      // 17f: lload 5
      // 181: invokedynamic Ö (Ljava/lang/Object;DJJ)V bsm=org/rusherhack/client/impl/C_362CA9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 186: goto 194
      // 189: ldc2_w 433703113364362849
      // 18c: lload 5
      // 18e: invokedynamic P (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_362CA9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 193: athrow
      // 194: aload 2
      // 195: ldc2_w 435612242564194055
      // 198: lload 5
      // 19a: invokedynamic ò (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_362CA9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19f: iload 8
      // 1a1: i2d
      // 1a2: dadd
      // 1a3: aload 0
      // 1a4: ldc2_w 434029766760411985
      // 1a7: lload 5
      // 1a9: invokedynamic £ (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_362CA9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ae: i2d
      // 1af: dcmpl
      // 1b0: aload 7
      // 1b2: ifnull 21d
      // 1b5: ifle 1ee
      // 1b8: goto 1c6
      // 1bb: ldc2_w 433703113364362849
      // 1be: lload 5
      // 1c0: invokedynamic P (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_362CA9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c5: athrow
      // 1c6: aload 2
      // 1c7: aload 0
      // 1c8: ldc2_w 434029766760411985
      // 1cb: lload 5
      // 1cd: invokedynamic £ (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_362CA9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d2: iload 8
      // 1d4: isub
      // 1d5: i2d
      // 1d6: ldc2_w 435612242564194055
      // 1d9: lload 5
      // 1db: invokedynamic Ö (Ljava/lang/Object;DJJ)V bsm=org/rusherhack/client/impl/C_362CA9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e0: goto 1ee
      // 1e3: ldc2_w 433703113364362849
      // 1e6: lload 5
      // 1e8: invokedynamic P (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_362CA9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ed: athrow
      // 1ee: aload 2
      // 1ef: aload 7
      // 1f1: ifnull 221
      // 1f4: ldc2_w 433560464355912104
      // 1f7: lload 5
      // 1f9: invokedynamic ò (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_362CA9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fe: iload 9
      // 200: i2d
      // 201: dadd
      // 202: aload 0
      // 203: ldc2_w 433121226492739094
      // 206: lload 5
      // 208: invokedynamic £ (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_362CA9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20d: i2d
      // 20e: dcmpl
      // 20f: goto 21d
      // 212: ldc2_w 433703113364362849
      // 215: lload 5
      // 217: invokedynamic P (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_362CA9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21c: athrow
      // 21d: iflt 23a
      // 220: aload 2
      // 221: aload 0
      // 222: ldc2_w 433121226492739094
      // 225: lload 5
      // 227: invokedynamic £ (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_362CA9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22c: iload 9
      // 22e: isub
      // 22f: i2d
      // 230: ldc2_w 433560464355912104
      // 233: lload 5
      // 235: invokedynamic Ö (Ljava/lang/Object;DJJ)V bsm=org/rusherhack/client/impl/C_362CA9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23a: ldc2_w 432373469588405574
      // 23d: lload 5
      // 23f: invokedynamic P (JJ)J bsm=org/rusherhack/client/impl/C_362CA9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 244: aload 2
      // 245: ldc2_w 433829711036224525
      // 248: lload 5
      // 24a: invokedynamic ò (Ljava/lang/Object;JJ)J bsm=org/rusherhack/client/impl/C_362CA9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24f: lsub
      // 250: lstore 10
      // 252: aload 2
      // 253: ldc2_w 432870353280811575
      // 256: lload 5
      // 258: invokedynamic ò (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/C_362CA9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25d: ldc2_w 433810321537768044
      // 260: lload 5
      // 262: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_362CA9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 267: checkcast java/lang/Double
      // 26a: ldc2_w 434446696462729812
      // 26d: lload 5
      // 26f: invokedynamic £ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_362CA9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 274: ldc2_w 50.0
      // 277: ddiv
      // 278: lload 10
      // 27a: l2d
      // 27b: dmul
      // 27c: dstore 10
      // 27e: aload 2
      // 27f: aload 7
      // 281: ifnull 328
      // 284: ldc2_w 435612242564194055
      // 287: lload 5
      // 289: invokedynamic ò (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_362CA9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28e: iload 8
      // 290: i2d
      // 291: dadd
      // 292: aload 0
      // 293: ldc2_w 434029766760411985
      // 296: lload 5
      // 298: invokedynamic £ (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_362CA9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29d: i2d
      // 29e: dcmpl
      // 29f: ifge 2e1
      // 2a2: goto 2b0
      // 2a5: ldc2_w 433703113364362849
      // 2a8: lload 5
      // 2aa: invokedynamic P (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_362CA9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2af: athrow
      // 2b0: aload 2
      // 2b1: ldc2_w 435612242564194055
      // 2b4: lload 5
      // 2b6: invokedynamic ò (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_362CA9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bb: dconst_0
      // 2bc: dcmpg
      // 2bd: aload 7
      // 2bf: ifnull 35a
      // 2c2: goto 2d0
      // 2c5: ldc2_w 433703113364362849
      // 2c8: lload 5
      // 2ca: invokedynamic P (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_362CA9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2cf: athrow
      // 2d0: ifgt 32b
      // 2d3: goto 2e1
      // 2d6: ldc2_w 433703113364362849
      // 2d9: lload 5
      // 2db: invokedynamic P (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_362CA9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e0: athrow
      // 2e1: aload 2
      // 2e2: dup
      // 2e3: dup_x1
      // 2e4: dup
      // 2e5: ldc2_w 432837827473057067
      // 2e8: lload 5
      // 2ea: invokedynamic ò (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_362CA9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ef: bipush -1
      // 2f0: bipush 1
      // 2f1: dup
      // 2f2: pop2
      // 2f3: imul
      // 2f4: ldc2_w 432837827473057067
      // 2f7: lload 5
      // 2f9: invokedynamic Ö (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/C_362CA9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fe: dup
      // 2ff: ldc2_w 434220454945347741
      // 302: lload 5
      // 304: invokedynamic ò (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_362CA9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 309: bipush 4
      // 30a: bipush 5
      // 30b: ixor
      // 30c: dup
      // 30d: dup
      // 30e: pop2
      // 30f: iadd
      // 310: ldc2_w 434220454945347741
      // 313: lload 5
      // 315: invokedynamic Ö (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/C_362CA9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31a: goto 328
      // 31d: ldc2_w 433703113364362849
      // 320: lload 5
      // 322: invokedynamic P (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_362CA9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 327: athrow
      // 328: goto 3d5
      // 32b: aload 2
      // 32c: aload 7
      // 32e: ifnull 3b8
      // 331: ldc2_w 433560464355912104
      // 334: lload 5
      // 336: invokedynamic ò (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_362CA9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33b: iload 9
      // 33d: i2d
      // 33e: dadd
      // 33f: aload 0
      // 340: ldc2_w 433121226492739094
      // 343: lload 5
      // 345: invokedynamic £ (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_362CA9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34a: i2d
      // 34b: dcmpl
      // 34c: goto 35a
      // 34f: ldc2_w 433703113364362849
      // 352: lload 5
      // 354: invokedynamic P (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_362CA9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 359: athrow
      // 35a: ifge 38e
      // 35d: aload 2
      // 35e: aload 7
      // 360: ifnull 3b8
      // 363: goto 371
      // 366: ldc2_w 433703113364362849
      // 369: lload 5
      // 36b: invokedynamic P (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_362CA9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 370: athrow
      // 371: ldc2_w 433560464355912104
      // 374: lload 5
      // 376: invokedynamic ò (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_362CA9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37b: dconst_0
      // 37c: dcmpg
      // 37d: ifgt 3d4
      // 380: goto 38e
      // 383: ldc2_w 433703113364362849
      // 386: lload 5
      // 388: invokedynamic P (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_362CA9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38d: athrow
      // 38e: aload 2
      // 38f: dup
      // 390: dup
      // 391: ldc2_w 432965493860020171
      // 394: lload 5
      // 396: invokedynamic ò (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_362CA9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39b: bipush -1
      // 39c: bipush 1
      // 39d: dup
      // 39e: pop2
      // 39f: imul
      // 3a0: ldc2_w 432965493860020171
      // 3a3: lload 5
      // 3a5: invokedynamic Ö (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/C_362CA9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3aa: goto 3b8
      // 3ad: ldc2_w 433703113364362849
      // 3b0: lload 5
      // 3b2: invokedynamic P (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_362CA9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b7: athrow
      // 3b8: dup
      // 3b9: ldc2_w 434220454945347741
      // 3bc: lload 5
      // 3be: invokedynamic ò (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_362CA9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c3: bipush 4
      // 3c4: bipush 5
      // 3c5: ixor
      // 3c6: dup
      // 3c7: dup
      // 3c8: pop2
      // 3c9: iadd
      // 3ca: ldc2_w 434220454945347741
      // 3cd: lload 5
      // 3cf: invokedynamic Ö (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/C_362CA9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d4: aload 2
      // 3d5: dup
      // 3d6: ldc2_w 435612242564194055
      // 3d9: lload 5
      // 3db: invokedynamic ò (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_362CA9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e0: dload 10
      // 3e2: aload 2
      // 3e3: ldc2_w 432837827473057067
      // 3e6: lload 5
      // 3e8: invokedynamic ò (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_362CA9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ed: i2d
      // 3ee: dmul
      // 3ef: dadd
      // 3f0: ldc2_w 435612242564194055
      // 3f3: lload 5
      // 3f5: invokedynamic Ö (Ljava/lang/Object;DJJ)V bsm=org/rusherhack/client/impl/C_362CA9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3fa: aload 4
      // 3fc: dup
      // 3fd: aload 2
      // 3fe: dup_x2
      // 3ff: dup
      // 400: ldc2_w 433560464355912104
      // 403: lload 5
      // 405: invokedynamic ò (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_362CA9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40a: dload 10
      // 40c: aload 2
      // 40d: ldc2_w 432965493860020171
      // 410: lload 5
      // 412: invokedynamic ò (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_362CA9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 417: i2d
      // 418: dmul
      // 419: dadd
      // 41a: ldc2_w 433560464355912104
      // 41d: lload 5
      // 41f: invokedynamic Ö (Ljava/lang/Object;DJJ)V bsm=org/rusherhack/client/impl/C_362CA9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 424: aload 1
      // 425: aload 2
      // 426: aload 4
      // 428: aload 3
      // 429: ldc2_w 433902564925352550
      // 42c: lload 5
      // 42e: invokedynamic £ (Ljava/lang/Object;JJ)Lnet/minecraft/class_332; bsm=org/rusherhack/client/impl/C_362CA9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 433: ldc2_w 434139240826076886
      // 436: lload 5
      // 438: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_362CA9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43d: ldc2_w 435612242564194055
      // 440: lload 5
      // 442: invokedynamic ò (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_362CA9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 447: aload 2
      // 448: ldc2_w 433560464355912104
      // 44b: lload 5
      // 44d: invokedynamic ò (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_362CA9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 452: iload 8
      // 454: i2d
      // 455: iload 9
      // 457: i2d
      // 458: ldc2_w 433399966546012283
      // 45b: lload 5
      // 45d: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;DDDDJJ)V bsm=org/rusherhack/client/impl/C_362CA9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 462: ldc2_w 434362019785175179
      // 465: lload 5
      // 467: invokedynamic £ (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_362CA9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46c: ldc2_w 432373469588405574
      // 46f: lload 5
      // 471: invokedynamic P (JJ)J bsm=org/rusherhack/client/impl/C_362CA9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 476: ldc2_w 433829711036224525
      // 479: lload 5
      // 47b: invokedynamic Ö (Ljava/lang/Object;JJJ)V bsm=org/rusherhack/client/impl/C_362CA9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 480: return
   }

   static {
      d();
      long var5 = a ^ 112102313828604L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var5 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)((int)(var5 << var8 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var14 = new String[4];
      int var12 = 0;
      String var11 = "¦/A6¡if\u001c\u008a=CØ\u0016? Ç\u0095\t5Ýënâ\u009cÈ\u001eR!´¶ñ\u0011\u0010¢\u0093hFÒÏ|/\u001fê²ï»cÛ\u001c";
      int var13 = "¦/A6¡if\u001c\u008a=CØ\u0016? Ç\u0095\t5Ýënâ\u009cÈ\u001eR!´¶ñ\u0011\u0010¢\u0093hFÒÏ|/\u001fê²ï»cÛ\u001c".length();
      char var10 = ' ';
      int var17 = -1;

      label37:
      while (true) {
         String var18 = var11.substring(++var17, var17 + var10);
         byte var10001 = -1;

         while (true) {
            byte[] var15 = var7.doFinal(var18.getBytes("ISO-8859-1"));
            String var26 = c(var15).intern();
            switch (var10001) {
               case 0:
                  var14[var12++] = var26;
                  if ((var17 += var10) >= var13) {
                     h = var14;
                     i = new String[4];
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var5 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var5 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = -5228475975763137819L;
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
                     k = var30;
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

                  var11 = "\u001b¸üLB\neDd}û>¸-eNK°\u0012P&¼\u0000f\u0010z\u000fxv\u0003×º\r/\u000eÆ?\u008bR@Ó";
                  var13 = "\u001b¸üLB\neDd}û>¸-eNK°\u0012P&¼\u0000f\u0010z\u000fxv\u0003×º\r/\u000eÆ?\u008bR@Ó".length();
                  var10 = 24;
                  var17 = -1;
            }

            var18 = var11.substring(++var17, var17 + var10);
            var10001 = 0;
         }
      }
   }

   private static class_151 c(class_151 var0) {
      return var0;
   }

   private static String c(byte[] var0) {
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

   private static String b(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 20135;
      if (i[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])j.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               j.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/C_362CA9", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = h[var5].getBytes("ISO-8859-1");
         i[var5] = c(((Cipher)var4[0]).doFinal(var9));
      }

      return i[var5];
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
         throw new RuntimeException("org/rusherhack/client/impl/C_362CA9" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int m(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (m[var4] != null) {
         return var4;
      } else {
         Object var5 = l[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 49;
               case 1 -> 1;
               case 2 -> 20;
               case 3 -> 16;
               case 4 -> 52;
               case 5 -> 43;
               case 6 -> 45;
               case 7 -> 10;
               case 8 -> 11;
               case 9 -> 26;
               case 10 -> 62;
               case 11 -> 38;
               case 12 -> 46;
               case 13 -> 23;
               case 14 -> 51;
               case 15 -> 35;
               case 16 -> 61;
               case 17 -> 57;
               case 18 -> 54;
               case 19 -> 48;
               case 20 -> 34;
               case 21 -> 37;
               case 22 -> 27;
               case 23 -> 8;
               case 24 -> 17;
               case 25 -> 3;
               case 26 -> 30;
               case 27 -> 0;
               case 28 -> 15;
               case 29 -> 40;
               case 30 -> 28;
               case 31 -> 55;
               case 32 -> 25;
               case 33 -> 44;
               case 34 -> 5;
               case 35 -> 6;
               case 36 -> 29;
               case 37 -> 18;
               case 38 -> 36;
               case 39 -> 4;
               case 40 -> 24;
               case 41 -> 9;
               case 42 -> 39;
               case 43 -> 32;
               case 44 -> 14;
               case 45 -> 31;
               case 46 -> 41;
               case 47 -> 19;
               case 48 -> 22;
               case 49 -> 56;
               case 50 -> 21;
               case 51 -> 7;
               case 52 -> 60;
               case 53 -> 2;
               case 54 -> 42;
               case 55 -> 12;
               case 56 -> 53;
               case 57 -> 50;
               case 58 -> 59;
               case 59 -> 13;
               case 60 -> 58;
               case 61 -> 47;
               case 62 -> 33;
               default -> 63;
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

            m[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void d() {
      l[0] = "7\u0011r]98+\u000bp\u0001#,;\b;\u0010'$=\ra]\" (\u000f;ѣ";
      l[1] = double.class;
      m[1] = "java/lang/Double";
      l[2] = "\u00076lU\u0007;\u001b,n\t\u001d/\u000b/%\u0018\u0019'\r*\u007fU\u001c#\u0018(%\t\u0010 \f!yUȘ";
      l[3] = "is!\u0015xYb|0Z\u0005Aq{9\u0013";
      l[4] = "Wy\u0012Ml\u001e\\v\u0003\u0002\u0004\u001eRy\u0010";
      l[5] = float.class;
      m[5] = "java/lang/Float";
      l[6] = "<\"~\u000e\u001b\u001d7-oAq\u001e#!d\n";
      l[7] = "=xF6\u0006\u00126wWyj\u00118uU6F";
      l[8] = boolean.class;
      m[8] = "java/lang/Boolean";
      l[9] = "`s6E\u0003b|i4\u0019\u0019vlj\u007f\b\u001eej/\"\u000e\u0005cfo6E?bbc4\u0019\"r{u8\u0005\u0016";
      l[10] = int.class;
      m[10] = "java/lang/Integer";
      l[11] = "<2 Jej (\"\u0016\u007f~0+i\u0007{v6.3J~r#,iР";
      l[12] = "3_J\u0013)e\u001afV\t+9\u0000rF\n`(\u0007a@O=.\u001cgL\u000f)e;vQ\u0015'%\u000f(";
      l[13] = void.class;
      m[13] = "java/lang/Void";
      l[14] = "pl!AUhlv#\u001dO||uh\fKtzp2AFmv03\u001bNql0)\rMx|j5At~mq*\u0003E|m";
      l[15] = "$uGcBD$uP?NK>>P!N^9O\u0002x\u001e";
      l[16] = "\u000f5/_7\u0013\u0013/-\u0003-\u0007\u0003,f\u0012)\u000f\u0005)<_,\u000b\u0010+fƄ";
      l[17] = long.class;
      m[17] = "java/lang/Long";
      l[18] = "\u0006E'LHG\u001a_%\u0010RS\n\\n\u0001U@\f\u00193\u0007NF\u0000Y'LiW\u001dC)\f]";
      l[19] = "Q>+xU\u0010Z1:74\u001eQ:>m";
      l[20] = "\u001fz8/{\u000b\u001fz/sw\u0004\u00051/mw\u0011\u0002@}1\"S";
      l[21] = "\u001fT\u0017\f\f\u0012\u0003N\u0015P\u0016\u0006\u0013M^A\u0012\u000e\u0015H\u0004\f\u001f\u0017\u0019\b\u0002G\u0010\u0003\u0015T^p\u001b\t\u0014C\u0002a\u0011\t\u0004C\bV";
      l[22] = "@\u0015\u001b\u001e&\u0001@\u0015\fB*\u000eZ^\f\\*\u001b]/\\\u0003y";
      l[23] = "-\u0010=\u0003\u001721\n?_\r&!\ttN\t.'\f.\u0003\u00047+L(H\u000b#'\u0010td7\",\u0006?_\u00005p&";
      l[24] = "Dv\u0006\u0015^`Xl\u0004IDtHoOX@|Nj\u0015\u0015Ex[hOɢ";
      l[25] = "\rGvpf]$~jjd\u0001>jzi/\u00109y|,r\u0016\"\u007fplf]\u0005nmvh\u001d10";
      l[26] = "\u000f\u001e=@W@\u0004\u0011,\u000f*U\u0016\u000b.L";
      l[27] = "@3EB]G\\)G\u001eGSL*\f\u000fC[J/VBNBFoP\tAVJ3\f\u000b]S_)K\u000f\u0001fJ9V\u0019]Wh3C\u001cG[L";
      l[28] = "\n\u001b\bV5\u000b\n\u001b\u001f\n9\u0004\u0010P\u001f\u00149\u0011\u0017!OIh";
      l[29] = "D\u001b\u0001\u0011wmX\u0001\u0003MmyH\u0002H\\iqN\u0007\u0012\u0011dhBG!SjzJ\u0005\u0015";
      l[30] = "??RV!?#%P\n;+3&\u001b\u001b?#5#AV2:9cG\u001d=.5?\u001b\u001f!+ %\\\u001b}\u0003\u0017?T\b;#3";
      l[31] = "T\u0017F\u001fyD\u0014\u0010\u0004uȝ~RP\u000eMs\u0014U\u0017TM";
      l[32] = "b- \u001eJA\"*btՒ{djhL@\u0011c-2L";
      l[33] = "\u0014X6\u0000\u0011#V\u000fg\u0015!<AV$\u0016f,(\u000bbA\u0019$B\f%\u001b\u0019B\u0014X6\u0000\u0011#V\u000fg\u0015!";
      l[34] = "\u00038\f~cfC?N\u0014d\\U*\u0014ob8\u0004-\u001b~\u000f5R.\u0005ykdU!\u0014\u0014";
      l[35] = "\nLPb=>\u001d\u001a_bB˅`\u001c\u001ek!>\u000eZ\u0015jy";
      l[36] = "@y o\u001dd\u0000~b\u0005Վ^\u0015zn8\u001a,\u0013w6l";
      l[37] = "\u007f%5(\u00024jq3)=:~d\u00150Y(~\u0018'0\u0004k,#)aR5\u0013";
      l[38] = "\\J\"()L^L{$K[\\W#~'i\r\u0017s'K\u0001\u0001Z {%G\n[x\u0019";
      l[39] = "\u0015w\u001e{\u001d,\u0004n\u001b:&'\u0002y\u0019 G#\u0003\u0010\u000f\"\u001at\u0016mY']3x";
      l[40] = "\u0005]/L\u00168\u0016\u001c-\u0007i(\u0007\f%\u0011i,\b_x\u0019\u0014z\r\u0018?wX!S\f!O\u0019.\u0007\u000fD";
      l[41] = "cu{D=V}u&\u0019Tʻ\flz\u000b&Z<6uH78";
      l[42] = "]4X2-\u001c\u001d3\u001aXʩ&\\,A$!]\u0007qK7";
      l[43] = "*@_\u0010xBjG\u001dzғx*\f\\\u0019v\u0016l\u0007]A";
      l[44] = "\u00182f.VWZe7;fZC%c1\u000bhM<t8f\u000f\u001fb13\f\bX81U";
      l[45] = "mu9>&\u0019~4;uY\u000ed'R4:Zm.ju5\u000enK";
      l[46] = "\f\u001bMp\u0005(\u0002P\u000begye\u001a\u000by\u001dk\u0019K\n&\u0004U_\u001fQfY)\u000e\u001e\u000e\u007fg";
      l[47] = "~e\u001bl\u0004p>*YiyȱG.\u001dg\u0003*;\u007f\u001c8\u001a\u0014}+GxGh,*\u0018ay";
      l[48] = "o!M=@3,#\r/},<9\f<:<Uf\u000b!\u001co'e\u000b?\rRo!M=@3,#\r/}";
      l[49] = "\u0017=\u000b`8a\u0017 P Hw\u000b\"\u0013=.`*9\f=\r}\u0012<\b+Hv\tdT;:p\u0004<\u0000P";
      l[50] = "\bGB2u \u001f\u0011M2\nϿbJ\u0002&a%\u0002\u0019[(3B";
      l[51] = "{5Bn%P#1L:\u0018I/1@h_YFhB:tH~*C<`7{5Bn%P#1L:\u0018";
      l[52] = "l]D\u0000pun[\u001d\f\u0012bl@EV~P=\u0000\u0014\f\u001281MFS|~:L\u001e1";
      l[53] = "[\u0019}4)DLOr4Vʝ1\u001cl2.YS\u000b:=.";
      l[54] = "\u001c@kof\u0007\\G)\u0005Č=\u001dXryjFF\u0005xj";
      l[55] = "VI)\r](\u0016NkgЦ\u0012V\u0005*\u0004S|\u0010\u000e+\\";
      l[56] = "\u001f27<S`K ~<?ȭ \"e&Mo\u0010xje\\\r\u0011!?7Z5P.k4?";
      l[57] = "f_X5&\u0004&X\u001a_ј>f\u0013[<(P \u0018Zd";
      l[58] = "|D]w9\u0007~B\u0004{[\u0010|Y\\!7\"-\u0018\u0004|[J!T_$5\f*U\u0007F";
      l[59] = "T\u007fcmW)C)lm(ν>/-dK)Pi&e\u0013";
      l[60] = "f|\tP}EorU\u0017B\u0010i`Y\u000e.\">&\u0007Yyui}XX \u0007k{\u0001TB";
      l[61] = "@Z\u001c^V}\u0003X\\Lkr\u001eAIN5u\u001e[M2Pf\nG\u001d@Sf\u0014V ";
      l[62] = "<MV\"n/9\u0003\u000f~\u000f24rS{?n`BZuc)";
      l[63] = "]L\u0016d8\u0018N\r\u0014/G\u000eH\u001b\u0002\u0010=\u000bJ\u0012\u001c4\u001d\u000fY\u000e\u00149(\u0006_r\u001e (\u0012^\u0011\u0019''\u00182KFe\u007f\u0004XL\u0001?\u007fb\u000bIGg!\b\f\u000e\u001dgG[\tHE9-\\N\u0012E_~Y\bJ\u001b5y\u001eRJ}n$[]\u0017E/+\u000f^r";
   }

   private static Class n(long var0, long var2) {
      Class var5 = null;
      int var4 = m(var0, var2);
      Object var6 = l[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(m[var4]);
            l[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field g(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field h(Class var0, String var1, Class var2) {
      Field var3 = g(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = h(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field o(long var0, long var2) {
      int var4 = m(var0, var2);
      Object var5 = l[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = m[var4];
         int var7 = var6.indexOf(8);
         Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = n(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = g(var12, var10, var11);
            if (var13 != null) {
               l[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = h(var14[var15], var10, var11);
                  if (var13 != null) {
                     l[var4] = var13;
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
               var12 = n(1348582389811217L, 0L);
            }
         }
      }
   }

   private static Method g(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method h(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = g(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = h(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method p(long var0, long var2) {
      int var4 = m(var0, var2);
      Object var5 = l[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = m[var4];
         int var7 = var6.indexOf(8);
         Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = n(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = g(var23, var10, var15, var13, var14);
            if (var26 != null) {
               l[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = n(1348582389811217L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = h(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     l[var4] = var19;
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
               var23 = n(1348582389811217L, 0L);
            }
         }
      }
   }

   private static MethodHandle d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 242 && var8 != 214 && var8 != 'u' && var8 != 'O') {
            var11 = p(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 163) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'P') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 242) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 214) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'u') {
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

   private static Object d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = d(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_362CA9" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
