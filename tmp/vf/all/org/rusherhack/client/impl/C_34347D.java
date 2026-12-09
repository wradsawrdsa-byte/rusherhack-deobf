package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_151;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.local.LocalAccess;

public final class C_34347D extends C_204AD9 {
   private double ȷ;
   private final float ӂ;
   private double ώ;
   private boolean ʓ;
   private static final long a = C_D10D50.a(-1862322769568873205L, -8595693960333647845L, MethodHandles.lookup().lookupClass()).a(163262152737953L);
   private static final Object[] c = new Object[58];
   private static final String[] e = new String[58];

   @Override
   public boolean mouseClicked(double var1, double var3, int var5) {
      long var6 = a ^ 41687225398113L;
      int var10 = 4 ^ 5;
      int var10004 = 4 ^ 5;
      int var10006 = 4 ^ 5;
      long var10005 = -2781297993793666628L;
      this.ʓ = (boolean)var10004;
      super.mouseClicked(var1, var3, var5);
      boolean var10002 = true;
      return (boolean)var10;
   }

   @Override
   public double ƣ() {
      long var1 = a ^ 95456462985297L;
      long var10001 = 8240802318027275497L;
      return (double)this.ӂ;
   }

   @Override
   public void mouseReleased(double var1, double var3, int var5) {
      long var6 = a ^ 50129428290325L;
      int var10001 = 2 & 5;
      boolean var10003 = true;
      long var10002 = 3536117666503387592L;
      this.ʓ = (boolean)var10001;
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
      // 000: getstatic org/rusherhack/client/impl/C_34347D.a J
      // 003: ldc2_w 31399009616723
      // 006: lxor
      // 007: lstore 6
      // 009: ldc2_w -6244568056477991736
      // 00c: lload 6
      // 00e: invokedynamic Ô (JJ)Z bsm=org/rusherhack/client/impl/C_34347D.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: istore 8
      // 015: aload 0
      // 016: astore 9
      // 018: aload 9
      // 01a: dup
      // 01b: dup2
      // 01c: ldc2_w -6243712421678820090
      // 01f: lload 6
      // 021: invokedynamic $ (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/IRenderer2D; bsm=org/rusherhack/client/impl/C_34347D.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 026: astore 1
      // 027: ldc2_w -6245254918439724249
      // 02a: lload 6
      // 02c: invokedynamic K (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_5A063F; bsm=org/rusherhack/client/impl/C_34347D.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 031: ldc2_w -6243254843775878407
      // 034: lload 6
      // 036: invokedynamic K (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/setting/ColorSetting; bsm=org/rusherhack/client/impl/C_34347D.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03b: astore 0
      // 03c: ldc2_w -6245254918439724249
      // 03f: lload 6
      // 041: invokedynamic K (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_5A063F; bsm=org/rusherhack/client/impl/C_34347D.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 046: ldc2_w -6245319562536260954
      // 049: lload 6
      // 04b: invokedynamic K (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_E960F5; bsm=org/rusherhack/client/impl/C_34347D.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 050: ldc2_w -6241990999399038982
      // 053: lload 6
      // 055: invokedynamic K (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/C_34347D.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a: fstore 10
      // 05c: ldc2_w -6245119043636924018
      // 05f: lload 6
      // 061: invokedynamic K (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_34347D.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 066: iload 8
      // 068: ifne 0ea
      // 06b: ifeq 0cb
      // 06e: goto 07c
      // 071: ldc2_w -6242762448188987819
      // 074: lload 6
      // 076: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_34347D.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07b: athrow
      // 07c: aload 0
      // 07d: ldc2_w -6244929831665601167
      // 080: lload 6
      // 082: invokedynamic $ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_34347D.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 087: iload 8
      // 089: ifne 0ea
      // 08c: goto 09a
      // 08f: ldc2_w -6242762448188987819
      // 092: lload 6
      // 094: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_34347D.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 099: athrow
      // 09a: ifeq 0cb
      // 09d: goto 0ab
      // 0a0: ldc2_w -6242762448188987819
      // 0a3: lload 6
      // 0a5: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_34347D.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: athrow
      // 0ab: aload 9
      // 0ad: bipush 3
      // 0ae: bipush 3
      // 0af: ixor
      // 0b0: bipush 1
      // 0b1: dup
      // 0b2: pop2
      // 0b3: ldc2_w -6245119043636924018
      // 0b6: lload 6
      // 0b8: invokedynamic A (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/C_34347D.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bd: goto 0cb
      // 0c0: ldc2_w -6242762448188987819
      // 0c3: lload 6
      // 0c5: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_34347D.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: athrow
      // 0cb: aload 9
      // 0cd: iload 8
      // 0cf: ifne 0ef
      // 0d2: ldc2_w -6245119043636924018
      // 0d5: lload 6
      // 0d7: invokedynamic K (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_34347D.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: goto 0ea
      // 0df: ldc2_w -6242762448188987819
      // 0e2: lload 6
      // 0e4: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_34347D.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e9: athrow
      // 0ea: ifeq 1cb
      // 0ed: aload 9
      // 0ef: dup
      // 0f0: dup_x1
      // 0f1: ldc2_w -6245254918439724249
      // 0f4: lload 6
      // 0f6: invokedynamic K (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_5A063F; bsm=org/rusherhack/client/impl/C_34347D.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb: ldc2_w -6243961332625600737
      // 0fe: lload 6
      // 100: invokedynamic $ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_34347D.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: dstore 11
      // 107: ldc2_w -6245254918439724249
      // 10a: lload 6
      // 10c: invokedynamic K (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_5A063F; bsm=org/rusherhack/client/impl/C_34347D.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 111: ldc2_w -6244787610457318797
      // 114: lload 6
      // 116: invokedynamic $ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_34347D.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b: aload 9
      // 11d: dup_x2
      // 11e: ldc2_w -6242288871882938900
      // 121: lload 6
      // 123: invokedynamic K (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_34347D.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: dadd
      // 129: dstore 13
      // 12b: dload 2
      // 12c: dload 11
      // 12e: dsub
      // 12f: dconst_0
      // 130: aload 9
      // 132: ldc2_w -6242133856271800341
      // 135: lload 6
      // 137: invokedynamic K (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/C_34347D.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13c: f2d
      // 13d: ldc2_w -6244861321800644182
      // 140: lload 6
      // 142: invokedynamic Ô (DDDJJ)D bsm=org/rusherhack/client/impl/C_34347D.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 147: dstore 2
      // 148: dload 4
      // 14a: dload 13
      // 14c: dsub
      // 14d: dconst_0
      // 14e: aload 9
      // 150: ldc2_w -6242133856271800341
      // 153: lload 6
      // 155: invokedynamic K (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/C_34347D.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15a: f2d
      // 15b: ldc2_w -6244861321800644182
      // 15e: lload 6
      // 160: invokedynamic Ô (DDDJJ)D bsm=org/rusherhack/client/impl/C_34347D.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 165: dstore 4
      // 167: dload 2
      // 168: ldc2_w -6242500567870010581
      // 16b: lload 6
      // 16d: invokedynamic A (Ljava/lang/Object;DJJ)V bsm=org/rusherhack/client/impl/C_34347D.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 172: dload 4
      // 174: ldc2_w -6242242938797204712
      // 177: lload 6
      // 179: invokedynamic A (Ljava/lang/Object;DJJ)V bsm=org/rusherhack/client/impl/C_34347D.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17e: new java/awt/Color
      // 181: aload 0
      // 182: dup
      // 183: pop2
      // 184: dup
      // 185: aload 9
      // 187: ldc2_w -6245254918439724249
      // 18a: lload 6
      // 18c: invokedynamic K (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_5A063F; bsm=org/rusherhack/client/impl/C_34347D.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 191: ldc2_w -6245319562536260954
      // 194: lload 6
      // 196: invokedynamic K (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_E960F5; bsm=org/rusherhack/client/impl/C_34347D.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19b: dload 2
      // 19c: dload 4
      // 19e: ldc2_w -6243419403235765554
      // 1a1: lload 6
      // 1a3: invokedynamic $ (Ljava/lang/Object;DDJJ)I bsm=org/rusherhack/client/impl/C_34347D.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a8: invokespecial java/awt/Color.<init> (I)V
      // 1ab: aload 0
      // 1ac: dup_x1
      // 1ad: ldc2_w -6245048009840555433
      // 1b0: lload 6
      // 1b2: invokedynamic $ (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_34347D.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b7: ldc2_w -6242081509692806827
      // 1ba: lload 6
      // 1bc: invokedynamic Ô (Ljava/lang/Object;IJJ)Ljava/awt/Color; bsm=org/rusherhack/client/impl/C_34347D.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c1: ldc2_w -6243503586113221964
      // 1c4: lload 6
      // 1c6: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_34347D.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cb: aload 1
      // 1cc: aload 9
      // 1ce: dconst_0
      // 1cf: aload 1
      // 1d0: dup_x2
      // 1d1: aload 1
      // 1d2: dconst_0
      // 1d3: dup2_x1
      // 1d4: aload 9
      // 1d6: ldc2_w -6242288871882938900
      // 1d9: lload 6
      // 1db: invokedynamic K (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_34347D.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e0: aload 9
      // 1e2: ldc2_w -6242133856271800341
      // 1e5: lload 6
      // 1e7: invokedynamic K (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/C_34347D.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ec: f2d
      // 1ed: aload 9
      // 1ef: ldc2_w -6242133856271800341
      // 1f2: lload 6
      // 1f4: invokedynamic K (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/C_34347D.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f9: f2d
      // 1fa: fload 10
      // 1fc: fconst_1
      // 1fd: dup
      // 1fe: ldc2_w -6244603192021241870
      // 201: lload 6
      // 203: invokedynamic Ô (FFFJJ)I bsm=org/rusherhack/client/impl/C_34347D.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 208: ldc2_w -6244109172136568473
      // 20b: lload 6
      // 20d: invokedynamic $ (Ljava/lang/Object;DDDDIJJ)V bsm=org/rusherhack/client/impl/C_34347D.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 212: aload 9
      // 214: ldc2_w -6242288871882938900
      // 217: lload 6
      // 219: invokedynamic K (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_34347D.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21e: aload 9
      // 220: ldc2_w -6242133856271800341
      // 223: lload 6
      // 225: invokedynamic K (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/C_34347D.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22a: f2d
      // 22b: dconst_0
      // 22c: aload 9
      // 22e: ldc2_w -6242133856271800341
      // 231: lload 6
      // 233: invokedynamic K (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/C_34347D.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 238: f2d
      // 239: aload 9
      // 23b: ldc2_w -6242133856271800341
      // 23e: lload 6
      // 240: invokedynamic K (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/C_34347D.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 245: f2d
      // 246: ldc2_w -6243904965991851963
      // 249: lload 6
      // 24b: invokedynamic é (JJ)Ljava/awt/Color; bsm=org/rusherhack/client/impl/C_34347D.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 250: ldc2_w -6243750033888160242
      // 253: lload 6
      // 255: invokedynamic $ (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_34347D.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25a: ldc2_w -6243904965991851963
      // 25d: lload 6
      // 25f: invokedynamic é (JJ)Ljava/awt/Color; bsm=org/rusherhack/client/impl/C_34347D.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 264: ldc2_w -6243750033888160242
      // 267: lload 6
      // 269: invokedynamic $ (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_34347D.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26e: bipush 5
      // 26f: bipush 3
      // 270: ishr
      // 271: bipush 1
      // 272: dup
      // 273: pop2
      // 274: ldc2_w -6243140250927272651
      // 277: lload 6
      // 279: invokedynamic Ô (IIJJ)I bsm=org/rusherhack/client/impl/C_34347D.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27e: ldc2_w -6243561532485448488
      // 281: lload 6
      // 283: invokedynamic $ (Ljava/lang/Object;DDDDDDIIJJ)V bsm=org/rusherhack/client/impl/C_34347D.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 288: aload 9
      // 28a: ldc2_w -6242288871882938900
      // 28d: lload 6
      // 28f: invokedynamic K (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_34347D.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 294: dconst_0
      // 295: aload 9
      // 297: ldc2_w -6242288871882938900
      // 29a: lload 6
      // 29c: invokedynamic K (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_34347D.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a1: aload 9
      // 2a3: ldc2_w -6242133856271800341
      // 2a6: lload 6
      // 2a8: invokedynamic K (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/C_34347D.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ad: f2d
      // 2ae: dadd
      // 2af: aload 9
      // 2b1: ldc2_w -6242133856271800341
      // 2b4: lload 6
      // 2b6: invokedynamic K (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/C_34347D.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bb: f2d
      // 2bc: aload 9
      // 2be: ldc2_w -6242133856271800341
      // 2c1: lload 6
      // 2c3: invokedynamic K (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/C_34347D.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c8: f2d
      // 2c9: ldc2_w -6243904965991851963
      // 2cc: lload 6
      // 2ce: invokedynamic é (JJ)Ljava/awt/Color; bsm=org/rusherhack/client/impl/C_34347D.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d3: ldc2_w -6243750033888160242
      // 2d6: lload 6
      // 2d8: invokedynamic $ (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_34347D.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2dd: bipush 2
      // 2de: bipush 5
      // 2df: iand
      // 2e0: bipush 1
      // 2e1: dup
      // 2e2: pop2
      // 2e3: ldc2_w -6243140250927272651
      // 2e6: lload 6
      // 2e8: invokedynamic Ô (IIJJ)I bsm=org/rusherhack/client/impl/C_34347D.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ed: ldc2_w -6244070775063760969
      // 2f0: lload 6
      // 2f2: invokedynamic é (JJ)Ljava/awt/Color; bsm=org/rusherhack/client/impl/C_34347D.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f7: ldc2_w -6243750033888160242
      // 2fa: lload 6
      // 2fc: invokedynamic $ (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_34347D.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 301: ldc2_w -6243561532485448488
      // 304: lload 6
      // 306: invokedynamic $ (Ljava/lang/Object;DDDDDDIIJJ)V bsm=org/rusherhack/client/impl/C_34347D.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30b: ldc2_w -6242371253550694887
      // 30e: lload 6
      // 310: invokedynamic $ (Ljava/lang/Object;JJ)[D bsm=org/rusherhack/client/impl/C_34347D.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 315: dup
      // 316: astore 11
      // 318: bipush 2
      // 319: bipush 5
      // 31a: iand
      // 31b: bipush 1
      // 31c: dup
      // 31d: pop2
      // 31e: daload
      // 31f: aload 9
      // 321: ldc2_w -6242288871882938900
      // 324: lload 6
      // 326: invokedynamic K (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_34347D.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32b: aload 11
      // 32d: bipush 4
      // 32e: bipush 5
      // 32f: ixor
      // 330: dup
      // 331: dup
      // 332: pop2
      // 333: daload
      // 334: dadd
      // 335: ldc2_w 1.5
      // 338: ldc 0.5
      // 33a: bipush -1
      // 33b: bipush 1
      // 33c: dup
      // 33d: pop2
      // 33e: ldc2_w -6243360444358937679
      // 341: lload 6
      // 343: invokedynamic $ (Ljava/lang/Object;DDDFIJJ)V bsm=org/rusherhack/client/impl/C_34347D.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 348: ldc2_w -6243838916010169384
      // 34b: lload 6
      // 34d: invokedynamic Ô (JJ)Z bsm=org/rusherhack/client/impl/C_34347D.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 352: ifne 382
      // 355: iload 8
      // 357: ifeq 377
      // 35a: goto 368
      // 35d: ldc2_w -6242762448188987819
      // 360: lload 6
      // 362: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_34347D.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 367: athrow
      // 368: bipush 0
      // 369: goto 378
      // 36c: ldc2_w -6242762448188987819
      // 36f: lload 6
      // 371: invokedynamic Ô (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_34347D.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 376: athrow
      // 377: bipush 1
      // 378: ldc2_w -6243659079889197462
      // 37b: lload 6
      // 37d: invokedynamic Ô (ZJJ)V bsm=org/rusherhack/client/impl/C_34347D.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 382: return
   }

   public double[] Ŗ() {
      long var1 = a ^ 27160010056173L;
      long var10000 = 5470351685937654615L;
      boolean var3 = C_204AD9.З();
      long var10001 = 5470291902038505881L;
      var10001 = 5468923493981657159L;
      ColorSetting var6;
      ColorSetting var8 = var6 = super.Ƣ.Ȏ;

      label22: {
         label21: {
            try {
               var10001 = 5470617194968913871L;
               var9 = var8.isRainbow();
               if (!var3) {
                  break label21;
               }

               if (var9 != 0) {
                  break label22;
               }
            } catch (class_151 var5) {
               var10001 = 5468289809541547243L;
               throw a(var5);
            }

            var9 = 2;
            boolean var10002 = true;
         }

         double[] var12 = new double[var9];
         int var23 = 1;
         var23 = 3 >> 2;
         int var29 = 1;
         long var30 = 5467417174249302421L;
         var12[var23] = this.ώ;
         var23 = 3 & 5;
         var29 = 3 & 5;
         long var32 = 5467683461976144294L;
         var12[var23] = this.ȷ;
         return var12;
      }

      var10001 = 5468226217253143939L;
      int var10 = var6.getRed();
      long var18 = 5468853039638030970L;
      int var17 = var6.getGreen();
      long var10003 = 5470542587620446250L;
      float[] var7 = a<"Ô">(var10, var17, var6.getBlue(), null, 5469110035558209394L, var1);
      boolean var19 = true;
      double[] var11 = new double[2];
      boolean var20 = true;
      int var21 = 5 >> 3;
      int var10004 = 1;
      long var26 = 5467783816857388373L;
      int var10007 = 4 ^ 5;
      var11[var21] = (double)(this.ӂ * var7[4 ^ 5]);
      int var22 = 3 >> 1;
      var10004 = 3 >> 1;
      long var28 = 5467783816857388373L;
      boolean var10008 = true;
      var11[var22] = (double)(this.ӂ * (1.0F - var7[2]));
      return var11;
   }

   public C_34347D(C_5A063F var1, int var2, C_5A063F var3) {
      long var4 = a ^ 61280817963895L;
      int var10005 = 3 ^ 3;
      super(var1, (double)var2, var3);
      boolean var10007 = true;
      long var10006 = -3931419944045243990L;
      this.ʓ = (boolean)var10005;
      long var10004 = -3928491084904187076L;
      this.ȷ = 0.0;
      long var10002 = -3931556097985217789L;
      var10002 = -3928699921258778787L;
      this.ӂ = (float)(super.Ƣ.getWidth() - 2.0);
   }

   static {
      b();
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (e[var4] != null) {
         return var4;
      } else {
         Object var5 = c[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 7;
               case 1 -> 18;
               case 2 -> 58;
               case 3 -> 34;
               case 4 -> 50;
               case 5 -> 24;
               case 6 -> 26;
               case 7 -> 11;
               case 8 -> 13;
               case 9 -> 54;
               case 10 -> 4;
               case 11 -> 12;
               case 12 -> 0;
               case 13 -> 31;
               case 14 -> 44;
               case 15 -> 30;
               case 16 -> 38;
               case 17 -> 62;
               case 18 -> 60;
               case 19 -> 57;
               case 20 -> 5;
               case 21 -> 9;
               case 22 -> 16;
               case 23 -> 6;
               case 24 -> 51;
               case 25 -> 61;
               case 26 -> 63;
               case 27 -> 14;
               case 28 -> 20;
               case 29 -> 39;
               case 30 -> 32;
               case 31 -> 29;
               case 32 -> 21;
               case 33 -> 17;
               case 34 -> 35;
               case 35 -> 56;
               case 36 -> 49;
               case 37 -> 42;
               case 38 -> 19;
               case 39 -> 55;
               case 40 -> 45;
               case 41 -> 25;
               case 42 -> 52;
               case 43 -> 28;
               case 44 -> 53;
               case 45 -> 47;
               case 46 -> 48;
               case 47 -> 59;
               case 48 -> 41;
               case 49 -> 23;
               case 50 -> 33;
               case 51 -> 2;
               case 52 -> 40;
               case 53 -> 27;
               case 54 -> 22;
               case 55 -> 36;
               case 56 -> 15;
               case 57 -> 8;
               case 58 -> 37;
               case 59 -> 1;
               case 60 -> 43;
               case 61 -> 46;
               case 62 -> 3;
               default -> 10;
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

            e[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      c[0] = "\rS\u0000u5L\u0011I\u0002)/X\u0001JI8+P\u0007O\u0013u.T\u0012MIĆ";
      c[1] = double.class;
      e[1] = "java/lang/Double";
      c[2] = "\u0015=O9MQ\t'MeWE\u0019$\u0006tSM\u001f!\\9VI\n#\u0006Ŀ";
      c[3] = boolean.class;
      e[3] = "java/lang/Boolean";
      c[4] = ",u3%)p1`k\u0007h})f";
      c[5] = float.class;
      e[5] = "java/lang/Float";
      c[6] = int.class;
      e[6] = "java/lang/Integer";
      c[7] = "\u0014f\u0004D8h\b|\u0006\u0018\"|\u0018\u007fM\t&t\u001ez\u0017D+m\u0012:\u0010\u000f>i\u0012z\u0004D\tr\u0017{\u00119/i\u000f}\r\r";
      c[8] = "\b\u0002HI\u0002W\u0014\u0018J\u0015\u0018C\u0004\u001b\u0001\u0004\u001fP\u0002^Z\u0013\u0019N\u0014^b\u0006\u0004J2\u0004F\u000b\u0003";
      c[9] = "lGamK6p]c1Q\"`^( U*f[rmP.sY(Ԋ";
      c[10] = "q\u0014d(d\u0018m\u000eft~\f}\r-ez\u0004{\bw(\u007f\u0000n\n-ŏ";
      c[11] = "H%G\u0004R\u001cT?EXH\bD<\u000eIL\u0000B9T\u0004I\u0004W;\u000eԲ";
      c[12] = "\u0006\u0005+0|\u0015\u001a\u001f)lf\u0001\n\u001cb}b\t\f\u001980o\u0010\u0000Y>{`\u0004\f\u0005bW\\\u0005\u0007\u0013)lk\u0012[3";
      c[13] = void.class;
      e[13] = "java/lang/Void";
      c[14] = ">D-l\u0003\u0004\"^/0\u0019\u00102]d!\u001e\u00034\u0018?6\u0018\u001d\"\u0018\t-\u001d\u001e#c>+\u001d\u0002";
      c[15] = "\u001c\u007f2an[\u0000e0=tO\u0010f{,s\\\u0016#&*hZ\u001ac2aOK\u0007y<!{";
      c[16] = "\u0003\u0014\r\u001d\u001e\u0017\b\u001b\u001cR\u007f\u0019\u0003\u0010\u0018\b";
      c[17] = "cz";
      c[18] = "a\u0000m M\u001da\u0000z|A\u0012{KzbA\u0007|:(;\u0011";
      c[19] = "p&";
      c[20] = "W\u0002";
      c[21] = "~6\bqHH#&\u001aHÃqv6\u0000.R\t#e\u000777";
      c[22] = "m'?\"8\u000f4hk/\u0007ŪTck9a\u0016jd/8;w";
      c[23] = "Di\u0002\u00102tC \u001bW\u0003W$\u001b\u0006\tYX5QA\u0016~&Gk\u0011Qj)\u007fj\u0002\u00132/E:E\u0007=\u0017D)\u0007_;-\u0014n\u0013P\u0003+\u001dk\u001e\u000brmAk\u0004n";
      c[24] = "Gup]=y\b{/\t\u0003|\u0017`^\b~~z vVgv\u000bf*V}\u0013";
      c[25] = "N~K1\u0000\u0016\u0001p\u0014e>\u0013\u001ekfdF\u001c\u001a\u0017\u0013b\u0004\u0018\u0016fU>\u0004\u0002s";
      c[26] = ">5\u0017\\`39tD\u000b\u0004'g,\u001d\u001d\u0004uj'\u001e\u0000| 9 \u0007e=%a#\u001d\u001dhvf:x\\m.e \u0000\t>)|EA\ff*f=\u0014_a3\u0003";
      c[27] = "Y\bjf<\u0016\u0016\u000652\u0002\u001d\u001f;g6d\u0016\u0003\u001e\u000em<\r\u0002\u00000jx\fXa";
      c[28] = "G_\u001a'n\u0019\u001e\u0010N*Qǋ~\u001f\u0012,(\u0013\u001eHH01";
      c[29] = "U/kCx\u0018\u0002uwZ\nŖkr;Vz\bR2p\u0004q";
      c[30] = ">\u0014\u001dvd\"mV\u001b~\u0016˙\u0001T@mp#?S\u0004l*";
      c[31] = "\u0019aI\u0007+e@.\u001d\n\u0014Ђ %\u001d\u001cr|\u001e\"Y\u001d(\u001d";
      c[32] = "K]\u0005\n!\t\u0004SZ^\u001f\f\u001bH.Ar\u000e\u00104]Y%\u0007\u0013E\u001b\u0005%\u001dv";
      c[33] = "&\u0000b P>u]}.-6l\u000f{\u0007L }\u0002i\u000bP&r\u0007b!-c\u007f\u0004b)U6,\u0003{L\u00143t\u0000a4A`s\u0019\u0004uD8p\u0003| \u0017?if?4Pk.\\osDd\u0016ZfvI?g\u001c:vSZ'\u0004f#\\e.\b\u007f>-";
      c[34] = "\\\u0000X2=]VKP+_A\u0017\u0013O9'T\u0017\u0017O).=Q\u0018\u0013&:L\u0017D\u0013<_\u0001\u000f@M'.GS@WBc_W\u001eL3%\u0003W\u0004)";
      c[35] = "\u001aFv-^OM\u001cj4,ȩ$\u0019~0\u001d\u0011NVpoI";
      c[36] = "ckA-l506^#\u0011=)dX\u000ek8?lJ'm\u000b>f[(w>7`'xx35h_-+4,\r\u001e(s76uK{t.S4N#w4+a\u001d$nQjdE't)?7B>\u0011h:oA$i=ihXA(81kB9}k6r'}sk7hV;/k-\r\u001b#+56|]\u007f+/S<E#~ l5I:cQ";
      c[37] = "b\u00011@h\n;NeMWɶ[Ee[1\u0013eB!Zkrj\u001d9E&Mc\u0011 XW";
      c[38] = "\u0016\u007f7p>]V4e{Nӓ)w2b(\u0001Q\"ae1d\u0010'9f+\u001cEt>\u007fNXKt?e?\u001e\u0017t%\u0000";
      c[39] = "=\u0019\u0011\u0004H60\u001d\u0010_7,9\u00066WS*9z\u0002]\u000f%j\bP\u0005\rhTK\n\\X&kB\u0006EEW";
      c[40] = "\r\u001a,D\u001a\u001a\u0000\u001e-\u001feΠdCk\u000f\u0003\u001aZD/\u000eY{";
      c[41] = "y%\u0014l\u001f1~l\r+.\r\u0002\\0_.ize\u0012#Mn3|U";
      c[42] = ">L6\\R2g\u0003bQm%jN\u0006[\u000b&jH1LmzaT0K\t)<K>6";
      c[43] = "W9aJ^-Ppx\ro!\u0001}C{%NPc#P\n?\u0016?#Jo";
      c[44] = "\u0015Fz6K~F\u001be86v_Ic\u0000[qYIz5Rw%\u0019u8P\u007f]L&?I\u001a\u001cI~<SbI\u001ay%6#LBz?Nv\u001fEcZ\u000fsGFy\"Z @_\u001cfT AEm \b [ -8TuT\u001f$4Mh%";
      c[45] = "n+,\f\rqib5K<H\u001aY(\u0015|I\u001f\u0013h\u0010\u0006v0b.L\u0006lU/6HXw$ijHB\u0012iqn\u0016Yc/-n\f<\u007f9j9LA-nv:rQ~,~j\u000f\u0003)0}T";
      c[46] = "YcKNL\n\u0004sYwƕ3QcC\u0011VK\u00040D\b3";
      c[47] = "bKj-G>e\u0002sjv\u0017\u001d:Y\u0010vfa\u000blb\u0015a(\u0012+";
      c[48] = "\u001dkHAqNN)NI\u0003Ӥ\"*SV2\u0016\u0018z\u0014B=";
      c[49] = "U&rZKp\u0006dtR9ȯjexR_u\u00120+UF";
      c[50] = "ZXn>d)\u001a\u0013<5\u0014ĴeRz3%(_\u0002='*";
      c[51] = "\u00193zi26\u0013xrpP*R mb(?R$mr!V\u0013qsga5\u00148j PjJso|!,\u0016su\u0019knP7:zl'Ip\u000b";
      c[52] = "\u00188qSaEE(cjq\u0011U\u000ez\u0006b\u001c)hr\bx\u0019Q=!\u000fa|";
      c[53] = "Q\u0005;;A\u0007\u0002G=33ΡnF13U\u0002\u0016\u0013b4L";
      c[54] = "\u00025~*Xe[z*'gƁ;r}\"\u0001xC'.%\u0018";
      c[55] = " K\u0019XpNs\t\u001fP\u0002Ű\u001f[\u0004\u000byM/\u0001\u0004\fk.";
      c[56] = "A\"] \b2\u0012`[(z;~3Ct\u0007kD*L:\u0016R\u0015%\u00007Ch\f*N&z";
      c[57] = "wXuwC%8V*#} 'MK+\u0011OvS+\"\u0018>0\u000f+8}";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(e[var4]);
            c[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field c(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field d(Class var0, String var1, Class var2) {
      Field var3 = c(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = d(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field g(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = e[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               c[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     c[var4] = var13;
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
               var12 = f(1173658330471039L, 0L);
            }
         }
      }
   }

   private static Method c(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method d(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = c(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = d(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method h(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = e[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = f(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = c(var23, var10, var15, var13, var14);
            if (var26 != null) {
               c[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f(1173658330471039L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = d(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     c[var4] = var19;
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
               var23 = f(1173658330471039L, 0L);
            }
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'K' && var8 != 'A' && var8 != 233 && var8 != 'j') {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == '$') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 212) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'K') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'A') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 233) {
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

   private static Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = b(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_34347D" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
