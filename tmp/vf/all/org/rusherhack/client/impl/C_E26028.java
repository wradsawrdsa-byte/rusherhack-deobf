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
import net.minecraft.class_1041;
import net.minecraft.class_151;
import net.minecraft.class_2561;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.ui.notification.RenderableNotification;
import org.rusherhack.core.notification.NotificationType;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class C_E26028 extends RenderableNotification {
   private double Ҭ;
   private double ʣ;
   private final C_0954A2 ѹ;
   private long ƍ;
   private static final int Ͱ;
   private double ę;
   private double Ȣ;
   private static final int ȩ;
   private static Setting[] ο;
   private static final long b = C_D10D50.a(8470312764124810010L, 2825645351881773379L, MethodHandles.lookup().lookupClass()).a(124218044309403L);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map h = new HashMap(13);
   private static final long[] i;
   private static final Long[] j;
   private static final Map k;
   private static final Object[] r = new Object[89];
   private static final String[] s = new String[89];

   private double Ԧ() {
      long var1 = b ^ 20182648756262L;
      long var10001 = -457772619759113741L;
      IFontRenderer var6 = this.getFontRenderer();
      long var10003 = -458904086758520488L;
      String var10002 = this.getText();
      var10003 = -450595206847236929L;
      double var3 = var6.getStringWidth(var10002);
      var10001 = -452150897419366842L;
      if (this.Ѡ()) {
         var3 += 30.0;
      }

      double var5;
      return var5 = var3 + 10.0;
   }

   private boolean Ѡ() {
      int var10002 = 4 ^ 5;
      return (boolean)(4 ^ 5);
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
      // 00: getstatic org/rusherhack/client/impl/C_E26028.b J
      // 03: ldc2_w 60849852987635
      // 06: lxor
      // 07: lstore 6
      // 09: ldc2_w -2780207292049315926
      // 0c: lload 6
      // 0e: pop2
      // 0f: pop2
      // 10: invokestatic org/rusherhack/client/impl/C_E26028.Ɗ ()[Lorg/rusherhack/core/setting/Setting;
      // 13: astore 8
      // 15: aload 0
      // 16: iload 5
      // 18: istore 0
      // 19: astore 5
      // 1b: aload 5
      // 1d: dload 1
      // 1e: dload 3
      // 1f: ldc2_w -2778908344892422929
      // 22: lload 6
      // 24: pop2
      // 25: pop2
      // 26: invokevirtual org/rusherhack/client/impl/C_E26028.isHovered (DD)Z
      // 29: aload 8
      // 2b: ifnonnull 97
      // 2e: ifeq 93
      // 31: goto 42
      // 34: ldc2_w -2779958802605902193
      // 37: lload 6
      // 39: pop2
      // 3a: pop2
      // 3b: checkcast net/minecraft/class_151
      // 3e: invokestatic org/rusherhack/client/impl/C_E26028.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 41: athrow
      // 42: bipush 4
      // 43: bipush 5
      // 44: ixor
      // 45: aload 5
      // 47: ldc2_w -2777254120801493073
      // 4a: lload 6
      // 4c: pop2
      // 4d: pop2
      // 4e: invokevirtual org/rusherhack/core/notification/type/LivingNotification.getTimer ()Lorg/rusherhack/core/utils/Timer;
      // 51: ldc2_w -2777896619521460104
      // 54: lload 6
      // 56: pop2
      // 57: pop2
      // 58: invokestatic java/lang/System.currentTimeMillis ()J
      // 5b: aload 5
      // 5d: ldc2_w -2777697327664693472
      // 60: lload 6
      // 62: pop2
      // 63: pop2
      // 64: invokevirtual org/rusherhack/core/notification/type/LivingNotification.getLifeSpan ()J
      // 67: lsub
      // 68: sipush 2168
      // 6b: ldc2_w 3534946060060846640
      // 6e: lload 6
      // 70: lxor
      // 71: invokedynamic o (IJ)J bsm=org/rusherhack/client/impl/C_E26028.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 76: ladd
      // 77: ldc2_w -2778622372588250726
      // 7a: lload 6
      // 7c: pop2
      // 7d: pop2
      // 7e: invokevirtual org/rusherhack/core/utils/Timer.setTime (J)V
      // 81: bipush 1
      // 82: dup
      // 83: pop2
      // 84: ireturn
      // 85: ldc2_w -2779958802605902193
      // 88: lload 6
      // 8a: pop2
      // 8b: pop2
      // 8c: checkcast net/minecraft/class_151
      // 8f: invokestatic org/rusherhack/client/impl/C_E26028.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 92: athrow
      // 93: bipush 0
      // 94: bipush 1
      // 95: dup
      // 96: pop2
      // 97: ireturn
   }

   public C_E26028(class_2561 var1, NotificationType var2, int var3, C_0954A2 var4) {
      long var5 = b ^ 12118469427459L;
      long var12 = 2349335705823272538L;
      Ɗ();
      super(var1, var2, var3);
      long var10006 = 2342665568439878024L;
      var10006 = System.currentTimeMillis();
      long var10007 = 2342583126212863102L;
      this.ƍ = var10006;
      this.ѹ = var4;
      long var10003 = 2343049133738579763L;
      long var10004 = 2350390520696479125L;
      class_1041 var10;
      class_1041 var14 = var10 = Globals.mc.method_22683();
      var10004 = 2349507758869641569L;
      double var15 = (double)var14.method_4486();
      long var10005 = 2350870697561354306L;
      double var16 = var15 + this.Ԧ();
      var10004 = 2341922193430614782L;
      this.Ҭ = var16;
      var10003 = 2343499129710329040L;
      double var10002 = (double)var10.method_4502();
      var10003 = 2342819244824043019L;
      this.ʣ = var10002;

      try {
         var12 = 2349792204343911154L;
         if (Setting.ԉ()) {
            f<"ì">(new Setting[1], 2350260337528320225L, var5);
         }
      } catch (class_151 var8) {
         long var10001 = 2349654564279127935L;
         throw a(var8);
      }
   }

   @Override
   public IFontRenderer getFontRenderer() {
      long var1 = b ^ 31272325696512L;
      long var10001 = -5937902746053066273L;
      var10001 = -5936301978162282840L;
      return this.ѹ.getFontRenderer();
   }

   @Override
   public boolean isHovered(double param1, double param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_E26028.b J
      // 003: ldc2_w 31610487356982
      // 006: lxor
      // 007: lstore 5
      // 009: ldc2_w 6894892122889167215
      // 00c: lload 5
      // 00e: pop2
      // 00f: pop2
      // 010: invokestatic org/rusherhack/client/impl/C_E26028.Ɗ ()[Lorg/rusherhack/core/setting/Setting;
      // 013: astore 7
      // 015: dload 1
      // 016: aload 0
      // 017: ldc2_w 6896482630284832203
      // 01a: lload 5
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/client/impl/C_E26028.Ҭ D
      // 021: aload 0
      // 022: ldc2_w 6893585838153305975
      // 025: lload 5
      // 027: pop2
      // 028: pop2
      // 029: invokevirtual org/rusherhack/client/impl/C_E26028.Ԧ ()D
      // 02c: ldc2_w 6892838180266368292
      // 02f: lload 5
      // 031: pop2
      // 032: pop2
      // 033: getstatic org/rusherhack/client/impl/Module_2F0796.Ҩ Lorg/rusherhack/core/setting/NumberSetting;
      // 036: ldc2_w 6894685083759864101
      // 039: lload 5
      // 03b: pop2
      // 03c: pop2
      // 03d: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 040: checkcast java/lang/Float
      // 043: ldc2_w 6893811625459949581
      // 046: lload 5
      // 048: pop2
      // 049: pop2
      // 04a: invokevirtual java/lang/Float.floatValue ()F
      // 04d: f2d
      // 04e: dmul
      // 04f: dsub
      // 050: dcmpl
      // 051: aload 7
      // 053: ifnonnull 14f
      // 056: iflt 14b
      // 059: goto 06a
      // 05c: ldc2_w 6894643633680937034
      // 05f: lload 5
      // 061: pop2
      // 062: pop2
      // 063: checkcast net/minecraft/class_151
      // 066: invokestatic org/rusherhack/client/impl/C_E26028.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 069: athrow
      // 06a: dload 1
      // 06b: aload 0
      // 06c: ldc2_w 6896482630284832203
      // 06f: lload 5
      // 071: pop2
      // 072: pop2
      // 073: getfield org/rusherhack/client/impl/C_E26028.Ҭ D
      // 076: dcmpg
      // 077: aload 7
      // 079: ifnonnull 14f
      // 07c: goto 08d
      // 07f: ldc2_w 6894643633680937034
      // 082: lload 5
      // 084: pop2
      // 085: pop2
      // 086: checkcast net/minecraft/class_151
      // 089: invokestatic org/rusherhack/client/impl/C_E26028.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 08c: athrow
      // 08d: ifgt 14b
      // 090: goto 0a1
      // 093: ldc2_w 6894643633680937034
      // 096: lload 5
      // 098: pop2
      // 099: pop2
      // 09a: checkcast net/minecraft/class_151
      // 09d: invokestatic org/rusherhack/client/impl/C_E26028.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0a0: athrow
      // 0a1: dload 3
      // 0a2: aload 0
      // 0a3: ldc2_w 6896781289704251710
      // 0a6: lload 5
      // 0a8: pop2
      // 0a9: pop2
      // 0aa: getfield org/rusherhack/client/impl/C_E26028.ʣ D
      // 0ad: ldc_w 24.0
      // 0b0: ldc2_w 6892838180266368292
      // 0b3: lload 5
      // 0b5: pop2
      // 0b6: pop2
      // 0b7: getstatic org/rusherhack/client/impl/Module_2F0796.Ҩ Lorg/rusherhack/core/setting/NumberSetting;
      // 0ba: ldc2_w 6894685083759864101
      // 0bd: lload 5
      // 0bf: pop2
      // 0c0: pop2
      // 0c1: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0c4: checkcast java/lang/Float
      // 0c7: ldc2_w 6893811625459949581
      // 0ca: lload 5
      // 0cc: pop2
      // 0cd: pop2
      // 0ce: invokevirtual java/lang/Float.floatValue ()F
      // 0d1: fmul
      // 0d2: f2d
      // 0d3: dsub
      // 0d4: dcmpl
      // 0d5: aload 7
      // 0d7: ifnonnull 14f
      // 0da: goto 0eb
      // 0dd: ldc2_w 6894643633680937034
      // 0e0: lload 5
      // 0e2: pop2
      // 0e3: pop2
      // 0e4: checkcast net/minecraft/class_151
      // 0e7: invokestatic org/rusherhack/client/impl/C_E26028.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ea: athrow
      // 0eb: iflt 14b
      // 0ee: goto 0ff
      // 0f1: ldc2_w 6894643633680937034
      // 0f4: lload 5
      // 0f6: pop2
      // 0f7: pop2
      // 0f8: checkcast net/minecraft/class_151
      // 0fb: invokestatic org/rusherhack/client/impl/C_E26028.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0fe: athrow
      // 0ff: dload 3
      // 100: aload 0
      // 101: ldc2_w 6896781289704251710
      // 104: lload 5
      // 106: pop2
      // 107: pop2
      // 108: getfield org/rusherhack/client/impl/C_E26028.ʣ D
      // 10b: dcmpg
      // 10c: aload 7
      // 10e: ifnonnull 14f
      // 111: goto 122
      // 114: ldc2_w 6894643633680937034
      // 117: lload 5
      // 119: pop2
      // 11a: pop2
      // 11b: checkcast net/minecraft/class_151
      // 11e: invokestatic org/rusherhack/client/impl/C_E26028.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 121: athrow
      // 122: ifgt 14b
      // 125: goto 136
      // 128: ldc2_w 6894643633680937034
      // 12b: lload 5
      // 12d: pop2
      // 12e: pop2
      // 12f: checkcast net/minecraft/class_151
      // 132: invokestatic org/rusherhack/client/impl/C_E26028.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 135: athrow
      // 136: bipush 3
      // 137: bipush 5
      // 138: iand
      // 139: dup
      // 13a: dup
      // 13b: pop2
      // 13c: ireturn
      // 13d: ldc2_w 6894643633680937034
      // 140: lload 5
      // 142: pop2
      // 143: pop2
      // 144: checkcast net/minecraft/class_151
      // 147: invokestatic org/rusherhack/client/impl/C_E26028.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 14a: athrow
      // 14b: bipush 0
      // 14c: bipush 1
      // 14d: dup
      // 14e: pop2
      // 14f: ireturn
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
      // 000: getstatic org/rusherhack/client/impl/C_E26028.b J
      // 003: ldc2_w 15612261517505
      // 006: lxor
      // 007: lstore 6
      // 009: aload 0
      // 00a: aload 1
      // 00b: astore 0
      // 00c: astore 1
      // 00d: ldc2_w -6244098676883368040
      // 010: lload 6
      // 012: invokedynamic ì (JJ)[Lorg/rusherhack/core/setting/Setting; bsm=org/rusherhack/client/impl/C_E26028.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 017: aload 1
      // 018: dup
      // 019: dup2
      // 01a: ldc2_w -6243492326615976036
      // 01d: lload 6
      // 01f: invokedynamic Ç (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/IRenderer2D; bsm=org/rusherhack/client/impl/C_E26028.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 024: astore 2
      // 025: ldc2_w -6250232867728983788
      // 028: lload 6
      // 02a: invokedynamic Ç (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/font/IFontRenderer; bsm=org/rusherhack/client/impl/C_E26028.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02f: astore 3
      // 030: aload 0
      // 031: ldc2_w -6244153456613554592
      // 034: lload 6
      // 036: invokedynamic Ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_332; bsm=org/rusherhack/client/impl/C_E26028.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03b: ldc2_w -6249236110677282305
      // 03e: lload 6
      // 040: invokedynamic Ç (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=org/rusherhack/client/impl/C_E26028.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 045: astore 0
      // 046: ldc2_w -6250436598980874049
      // 049: lload 6
      // 04b: invokedynamic Ç (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_E26028.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 050: ldc2_w -6250388368265012420
      // 053: lload 6
      // 055: invokedynamic H (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_E26028.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a: aload 1
      // 05b: ldc2_w -6242555026420958848
      // 05e: lload 6
      // 060: invokedynamic Ç (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_E26028.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 065: ldc2_w -6242176812301603885
      // 068: lload 6
      // 06a: invokedynamic û (JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/C_E26028.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f: ldc2_w -6243742799361794094
      // 072: lload 6
      // 074: invokedynamic Ç (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_E26028.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: checkcast java/lang/Float
      // 07c: ldc2_w -6242921842597931270
      // 07f: lload 6
      // 081: invokedynamic Ç (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/C_E26028.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 086: f2d
      // 087: dmul
      // 088: dsub
      // 089: dstore 9
      // 08b: astore 8
      // 08d: aload 1
      // 08e: ldc2_w -6250617474409949239
      // 091: lload 6
      // 093: invokedynamic H (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_E26028.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 098: ldc_w 24.0
      // 09b: ldc2_w -6242176812301603885
      // 09e: lload 6
      // 0a0: invokedynamic û (JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/C_E26028.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: ldc2_w -6243742799361794094
      // 0a8: lload 6
      // 0aa: invokedynamic Ç (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_E26028.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af: checkcast java/lang/Float
      // 0b2: ldc2_w -6242921842597931270
      // 0b5: lload 6
      // 0b7: invokedynamic Ç (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/C_E26028.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc: fmul
      // 0bd: f2d
      // 0be: dsub
      // 0bf: dstore 11
      // 0c1: aload 0
      // 0c2: ldc2_w -6242878475257044541
      // 0c5: lload 6
      // 0c7: invokedynamic Ç (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=org/rusherhack/client/impl/C_E26028.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc: aload 0
      // 0cd: dup_x1
      // 0ce: dload 9
      // 0d0: d2f
      // 0d1: dload 11
      // 0d3: d2f
      // 0d4: ldc2_w -6243080381227279031
      // 0d7: lload 6
      // 0d9: invokedynamic Ç (Ljava/lang/Object;FFJJ)Lorg/joml/Matrix3x2f; bsm=org/rusherhack/client/impl/C_E26028.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de: pop2
      // 0df: ldc2_w -6242176812301603885
      // 0e2: lload 6
      // 0e4: invokedynamic û (JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/C_E26028.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e9: ldc2_w -6243742799361794094
      // 0ec: lload 6
      // 0ee: invokedynamic Ç (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_E26028.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3: checkcast java/lang/Float
      // 0f6: ldc2_w -6242921842597931270
      // 0f9: lload 6
      // 0fb: invokedynamic Ç (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/C_E26028.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: ldc2_w -6242176812301603885
      // 103: lload 6
      // 105: invokedynamic û (JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/C_E26028.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a: ldc2_w -6243742799361794094
      // 10d: lload 6
      // 10f: invokedynamic Ç (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_E26028.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 114: checkcast java/lang/Float
      // 117: ldc2_w -6242921842597931270
      // 11a: lload 6
      // 11c: invokedynamic Ç (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/C_E26028.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 121: ldc2_w -6242787195180351781
      // 124: lload 6
      // 126: invokedynamic Ç (Ljava/lang/Object;FFJJ)Lorg/joml/Matrix3x2f; bsm=org/rusherhack/client/impl/C_E26028.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12b: aload 2
      // 12c: dconst_0
      // 12d: dup2
      // 12e: aload 1
      // 12f: ldc2_w -6242555026420958848
      // 132: lload 6
      // 134: invokedynamic Ç (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_E26028.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 139: ldc2_w 24.0
      // 13c: ldc2_w 3.0
      // 13f: sipush 10356
      // 142: ldc2_w 6821470417960436729
      // 145: lload 6
      // 147: lxor
      // 148: invokedynamic v (IJ)I bsm=org/rusherhack/client/impl/C_E26028.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14d: ldc2_w -6248846577422101991
      // 150: lload 6
      // 152: invokedynamic Ç (Ljava/lang/Object;DDDDDIJJ)V bsm=org/rusherhack/client/impl/C_E26028.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 157: pop
      // 158: ldc2_w -6242411452263198758
      // 15b: lload 6
      // 15d: invokedynamic û (JJ)Lcom/google/common/collect/ImmutableMap; bsm=org/rusherhack/client/impl/C_E26028.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 162: aload 1
      // 163: ldc2_w -6249885996266139377
      // 166: lload 6
      // 168: invokedynamic Ç (Ljava/lang/Object;JJ)Lorg/rusherhack/core/notification/NotificationType; bsm=org/rusherhack/client/impl/C_E26028.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16d: ldc2_w -6242638107849149070
      // 170: lload 6
      // 172: invokedynamic Ç (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_E26028.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 177: checkcast org/rusherhack/client/api/render/graphic/IGraphic
      // 17a: astore 4
      // 17c: aload 3
      // 17d: aload 1
      // 17e: aload 2
      // 17f: aload 4
      // 181: ldc2_w 5.0
      // 184: ldc2_w 2.0
      // 187: ldc2_w 20.0
      // 18a: dup2
      // 18b: ldc2_w -6250083017882118939
      // 18e: lload 6
      // 190: invokedynamic Ç (Ljava/lang/Object;Ljava/lang/Object;DDDDJJ)V bsm=org/rusherhack/client/impl/C_E26028.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 195: ldc2_w -6248900743531924260
      // 198: lload 6
      // 19a: invokedynamic Ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_2561; bsm=org/rusherhack/client/impl/C_E26028.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19f: ldc2_w 30.0
      // 1a2: ldc2_w 12.0
      // 1a5: aload 3
      // 1a6: ldc2_w -6249029318824509927
      // 1a9: lload 6
      // 1ab: invokedynamic Ç (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_E26028.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b0: ldc2_w 2.0
      // 1b3: ddiv
      // 1b4: dsub
      // 1b5: dconst_1
      // 1b6: dadd
      // 1b7: bipush -1
      // 1b8: bipush 1
      // 1b9: dup
      // 1ba: pop2
      // 1bb: bipush 2
      // 1bc: bipush 5
      // 1bd: iand
      // 1be: bipush 1
      // 1bf: dup
      // 1c0: pop2
      // 1c1: ldc2_w -6249472284110578699
      // 1c4: lload 6
      // 1c6: invokedynamic Ç (Ljava/lang/Object;Ljava/lang/Object;DDIZJJ)D bsm=org/rusherhack/client/impl/C_E26028.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cb: aload 0
      // 1cc: ldc2_w -6249964214122710030
      // 1cf: lload 6
      // 1d1: invokedynamic Ç (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=org/rusherhack/client/impl/C_E26028.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d6: pop
      // 1d7: pop2
      // 1d8: aload 8
      // 1da: ifnull 212
      // 1dd: ldc2_w -6242509453489657040
      // 1e0: lload 6
      // 1e2: invokedynamic ì (JJ)Z bsm=org/rusherhack/client/impl/C_E26028.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e7: ifeq 207
      // 1ea: goto 1f8
      // 1ed: ldc2_w -6243779818091575619
      // 1f0: lload 6
      // 1f2: invokedynamic ì (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_E26028.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f7: athrow
      // 1f8: bipush 0
      // 1f9: goto 208
      // 1fc: ldc2_w -6243779818091575619
      // 1ff: lload 6
      // 201: invokedynamic ì (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_E26028.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 206: athrow
      // 207: bipush 1
      // 208: ldc2_w -6242078677899466251
      // 20b: lload 6
      // 20d: invokedynamic ì (ZJJ)V bsm=org/rusherhack/client/impl/C_E26028.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 212: return
   }

   private void Ȟ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_E26028.b J
      // 003: ldc2_w 4997173060327
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w 4863478503939882430
      // 00b: lload 1
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_E26028.Ɗ ()[Lorg/rusherhack/core/setting/Setting;
      // 011: astore 3
      // 012: aload 0
      // 013: astore 4
      // 015: ldc2_w 4856813764307886700
      // 018: lload 1
      // 019: pop2
      // 01a: pop2
      // 01b: invokestatic java/lang/System.currentTimeMillis ()J
      // 01e: aload 4
      // 020: ldc2_w 4856720430562838426
      // 023: lload 1
      // 024: pop2
      // 025: pop2
      // 026: getfield org/rusherhack/client/impl/C_E26028.ƍ J
      // 029: lsub
      // 02a: sipush 7785
      // 02d: ldc2_w 8036000984696809012
      // 030: lload 1
      // 031: lxor
      // 032: invokedynamic o (IJ)J bsm=org/rusherhack/client/impl/C_E26028.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 037: lcmp
      // 038: ifge 049
      // 03b: return
      // 03c: ldc2_w 4863792963912920219
      // 03f: lload 1
      // 040: pop2
      // 041: pop2
      // 042: checkcast net/minecraft/class_151
      // 045: invokestatic org/rusherhack/client/impl/C_E26028.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 048: athrow
      // 049: aload 4
      // 04b: dup
      // 04c: dup2
      // 04d: ldc2_w 4856044082593558810
      // 050: lload 1
      // 051: pop2
      // 052: pop2
      // 053: getfield org/rusherhack/client/impl/C_E26028.Ҭ D
      // 056: dstore 6
      // 058: ldc2_w 4856941150709677551
      // 05b: lload 1
      // 05c: pop2
      // 05d: pop2
      // 05e: getfield org/rusherhack/client/impl/C_E26028.ʣ D
      // 061: dstore 8
      // 063: ldc2_w 4862752898786628518
      // 066: lload 1
      // 067: pop2
      // 068: pop2
      // 069: invokevirtual org/rusherhack/client/impl/C_E26028.Ԧ ()D
      // 06c: dstore 10
      // 06e: ldc2_w 4863689771229392696
      // 071: lload 1
      // 072: pop2
      // 073: pop2
      // 074: getfield org/rusherhack/client/impl/C_E26028.ѹ Lorg/rusherhack/client/impl/C_0954A2;
      // 077: ldc2_w 4856610662919541315
      // 07a: lload 1
      // 07b: pop2
      // 07c: pop2
      // 07d: invokevirtual org/rusherhack/client/impl/C_0954A2.й ()Ljava/util/List;
      // 080: aload 4
      // 082: ldc2_w 4856900384281312359
      // 085: lload 1
      // 086: pop2
      // 087: pop2
      // 088: invokeinterface java/util/List.indexOf (Ljava/lang/Object;)I 2
      // 08d: istore 12
      // 08f: sipush 13356
      // 092: ldc2_w 4846798062198355331
      // 095: lload 1
      // 096: lxor
      // 097: invokedynamic v (IJ)I bsm=org/rusherhack/client/impl/C_E26028.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: bipush 1
      // 09d: dup
      // 09e: pop2
      // 09f: istore 5
      // 0a1: bipush 3
      // 0a2: bipush 4
      // 0a3: iand
      // 0a4: bipush 1
      // 0a5: dup
      // 0a6: pop2
      // 0a7: dup
      // 0a8: istore 0
      // 0a9: aload 4
      // 0ab: ldc2_w 4863689771229392696
      // 0ae: lload 1
      // 0af: pop2
      // 0b0: pop2
      // 0b1: getfield org/rusherhack/client/impl/C_E26028.ѹ Lorg/rusherhack/client/impl/C_0954A2;
      // 0b4: ldc2_w 4856610662919541315
      // 0b7: lload 1
      // 0b8: pop2
      // 0b9: pop2
      // 0ba: invokevirtual org/rusherhack/client/impl/C_0954A2.й ()Ljava/util/List;
      // 0bd: ldc2_w 4863582322404455706
      // 0c0: lload 1
      // 0c1: pop2
      // 0c2: pop2
      // 0c3: invokeinterface java/util/List.size ()I 1
      // 0c8: if_icmpge 124
      // 0cb: iload 0
      // 0cc: aload 3
      // 0cd: ifnonnull 121
      // 0d0: goto 0e0
      // 0d3: ldc2_w 4863792963912920219
      // 0d6: lload 1
      // 0d7: pop2
      // 0d8: pop2
      // 0d9: checkcast net/minecraft/class_151
      // 0dc: invokestatic org/rusherhack/client/impl/C_E26028.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0df: athrow
      // 0e0: iload 12
      // 0e2: if_icmpgt 11d
      // 0e5: goto 0f5
      // 0e8: ldc2_w 4863792963912920219
      // 0eb: lload 1
      // 0ec: pop2
      // 0ed: pop2
      // 0ee: checkcast net/minecraft/class_151
      // 0f1: invokestatic org/rusherhack/client/impl/C_E26028.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0f4: athrow
      // 0f5: iload 5
      // 0f7: ldc_w 26.0
      // 0fa: ldc2_w 4862022802223514101
      // 0fd: lload 1
      // 0fe: pop2
      // 0ff: pop2
      // 100: getstatic org/rusherhack/client/impl/Module_2F0796.Ҩ Lorg/rusherhack/core/setting/NumberSetting;
      // 103: ldc2_w 4863834517314991604
      // 106: lload 1
      // 107: pop2
      // 108: pop2
      // 109: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 10c: checkcast java/lang/Float
      // 10f: ldc2_w 4862380241854184668
      // 112: lload 1
      // 113: pop2
      // 114: pop2
      // 115: invokevirtual java/lang/Float.floatValue ()F
      // 118: fmul
      // 119: f2i
      // 11a: iadd
      // 11b: istore 5
      // 11d: iinc 0 1
      // 120: iload 0
      // 121: goto 0a9
      // 124: ldc2_w 4854917004721599703
      // 127: lload 1
      // 128: pop2
      // 129: pop2
      // 12a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 12d: ldc2_w 4862282547715276401
      // 130: lload 1
      // 131: pop2
      // 132: pop2
      // 133: invokevirtual net/minecraft/class_310.method_22683 ()Lnet/minecraft/class_1041;
      // 136: dup
      // 137: astore 0
      // 138: ldc2_w 4855381243945770804
      // 13b: lload 1
      // 13c: pop2
      // 13d: pop2
      // 13e: invokevirtual net/minecraft/class_1041.method_4502 ()I
      // 141: i2d
      // 142: ldc2_w 24.0
      // 145: ldc2_w 4862022802223514101
      // 148: lload 1
      // 149: pop2
      // 14a: pop2
      // 14b: getstatic org/rusherhack/client/impl/Module_2F0796.Ҩ Lorg/rusherhack/core/setting/NumberSetting;
      // 14e: ldc2_w 4863834517314991604
      // 151: lload 1
      // 152: pop2
      // 153: pop2
      // 154: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 157: checkcast java/lang/Float
      // 15a: ldc2_w 4862380241854184668
      // 15d: lload 1
      // 15e: pop2
      // 15f: pop2
      // 160: invokevirtual java/lang/Float.floatValue ()F
      // 163: f2d
      // 164: dmul
      // 165: dsub
      // 166: iload 5
      // 168: i2d
      // 169: dsub
      // 16a: dstore 13
      // 16c: aload 0
      // 16d: ldc2_w 4863658165639289477
      // 170: lload 1
      // 171: pop2
      // 172: pop2
      // 173: invokevirtual net/minecraft/class_1041.method_4486 ()I
      // 176: sipush 2206
      // 179: ldc2_w 718698023491422518
      // 17c: lload 1
      // 17d: lxor
      // 17e: invokedynamic v (IJ)I bsm=org/rusherhack/client/impl/C_E26028.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 183: bipush 1
      // 184: dup
      // 185: pop2
      // 186: isub
      // 187: i2d
      // 188: dstore 15
      // 18a: ldc2_w 4856813764307886700
      // 18d: lload 1
      // 18e: pop2
      // 18f: pop2
      // 190: invokestatic java/lang/System.currentTimeMillis ()J
      // 193: aload 4
      // 195: dup_x2
      // 196: ldc2_w 4856720430562838426
      // 199: lload 1
      // 19a: pop2
      // 19b: pop2
      // 19c: getfield org/rusherhack/client/impl/C_E26028.ƍ J
      // 19f: lsub
      // 1a0: l2f
      // 1a1: ldc_w 1000.0
      // 1a4: fdiv
      // 1a5: f2d
      // 1a6: dstore 17
      // 1a8: ldc2_w 4857010305229186356
      // 1ab: lload 1
      // 1ac: pop2
      // 1ad: pop2
      // 1ae: invokevirtual org/rusherhack/core/notification/type/LivingNotification.getLifeSpan ()J
      // 1b1: aload 4
      // 1b3: ldc2_w 4855168245902443963
      // 1b6: lload 1
      // 1b7: pop2
      // 1b8: pop2
      // 1b9: invokevirtual org/rusherhack/core/notification/type/LivingNotification.getTimer ()Lorg/rusherhack/core/utils/Timer;
      // 1bc: ldc2_w 4856644489487273589
      // 1bf: lload 1
      // 1c0: pop2
      // 1c1: pop2
      // 1c2: invokevirtual org/rusherhack/core/utils/Timer.getTime ()J
      // 1c5: lsub
      // 1c6: l2f
      // 1c7: ldc_w 1000.0
      // 1ca: fdiv
      // 1cb: dup
      // 1cc: fstore 12
      // 1ce: f2d
      // 1cf: ldc2_w 0.7
      // 1d2: dcmpg
      // 1d3: aload 3
      // 1d4: ifnonnull 1f9
      // 1d7: ifge 1f2
      // 1da: goto 1ea
      // 1dd: ldc2_w 4863792963912920219
      // 1e0: lload 1
      // 1e1: pop2
      // 1e2: pop2
      // 1e3: checkcast net/minecraft/class_151
      // 1e6: invokestatic org/rusherhack/client/impl/C_E26028.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1e9: athrow
      // 1ea: dload 15
      // 1ec: ldc2_w 50.0
      // 1ef: dsub
      // 1f0: dstore 15
      // 1f2: fload 12
      // 1f4: f2d
      // 1f5: ldc2_w 0.2
      // 1f8: dcmpg
      // 1f9: aload 3
      // 1fa: ifnonnull 279
      // 1fd: ifge 21b
      // 200: goto 210
      // 203: ldc2_w 4863792963912920219
      // 206: lload 1
      // 207: pop2
      // 208: pop2
      // 209: checkcast net/minecraft/class_151
      // 20c: invokestatic org/rusherhack/client/impl/C_E26028.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 20f: athrow
      // 210: dload 15
      // 212: dload 10
      // 214: ldc2_w 3.0
      // 217: dmul
      // 218: dadd
      // 219: dstore 15
      // 21b: dload 17
      // 21d: ldc2_w 17.5
      // 220: dmul
      // 221: dstore 10
      // 223: dload 8
      // 225: aload 4
      // 227: ldc2_w 4861915909305577853
      // 22a: lload 1
      // 22b: pop2
      // 22c: pop2
      // 22d: getfield org/rusherhack/client/impl/C_E26028.ę D
      // 230: dload 10
      // 232: dmul
      // 233: dadd
      // 234: dstore 8
      // 236: dload 6
      // 238: aload 4
      // 23a: ldc2_w 4856408197782835401
      // 23d: lload 1
      // 23e: pop2
      // 23f: pop2
      // 240: getfield org/rusherhack/client/impl/C_E26028.Ȣ D
      // 243: dload 10
      // 245: dmul
      // 246: dadd
      // 247: dstore 6
      // 249: dload 13
      // 24b: dload 8
      // 24d: dsub
      // 24e: dup2
      // 24f: dstore 13
      // 251: aload 4
      // 253: dup
      // 254: ldc2_w 4861915909305577853
      // 257: lload 1
      // 258: pop2
      // 259: pop2
      // 25a: getfield org/rusherhack/client/impl/C_E26028.ę D
      // 25d: dload 13
      // 25f: dload 10
      // 261: dmul
      // 262: dadd
      // 263: ldc2_w 4861915909305577853
      // 266: lload 1
      // 267: pop2
      // 268: pop2
      // 269: putfield org/rusherhack/client/impl/C_E26028.ę D
      // 26c: ldc2_w 4856270767554503742
      // 26f: lload 1
      // 270: pop2
      // 271: pop2
      // 272: invokestatic java/lang/Math.abs (D)D
      // 275: ldc2_w 2.0
      // 278: dcmpg
      // 279: aload 3
      // 27a: ifnonnull 31b
      // 27d: ifge 2eb
      // 280: goto 290
      // 283: ldc2_w 4863792963912920219
      // 286: lload 1
      // 287: pop2
      // 288: pop2
      // 289: checkcast net/minecraft/class_151
      // 28c: invokestatic org/rusherhack/client/impl/C_E26028.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 28f: athrow
      // 290: aload 4
      // 292: ldc2_w 4861915909305577853
      // 295: lload 1
      // 296: pop2
      // 297: pop2
      // 298: getfield org/rusherhack/client/impl/C_E26028.ę D
      // 29b: ldc2_w 4856270767554503742
      // 29e: lload 1
      // 29f: pop2
      // 2a0: pop2
      // 2a1: invokestatic java/lang/Math.abs (D)D
      // 2a4: ldc2_w 0.1
      // 2a7: dcmpg
      // 2a8: aload 3
      // 2a9: ifnonnull 31b
      // 2ac: goto 2bc
      // 2af: ldc2_w 4863792963912920219
      // 2b2: lload 1
      // 2b3: pop2
      // 2b4: pop2
      // 2b5: checkcast net/minecraft/class_151
      // 2b8: invokestatic org/rusherhack/client/impl/C_E26028.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2bb: athrow
      // 2bc: ifge 2eb
      // 2bf: goto 2cf
      // 2c2: ldc2_w 4863792963912920219
      // 2c5: lload 1
      // 2c6: pop2
      // 2c7: pop2
      // 2c8: checkcast net/minecraft/class_151
      // 2cb: invokestatic org/rusherhack/client/impl/C_E26028.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2ce: athrow
      // 2cf: aload 4
      // 2d1: dconst_0
      // 2d2: ldc2_w 4861915909305577853
      // 2d5: lload 1
      // 2d6: pop2
      // 2d7: pop2
      // 2d8: putfield org/rusherhack/client/impl/C_E26028.ę D
      // 2db: goto 2eb
      // 2de: ldc2_w 4863792963912920219
      // 2e1: lload 1
      // 2e2: pop2
      // 2e3: pop2
      // 2e4: checkcast net/minecraft/class_151
      // 2e7: invokestatic org/rusherhack/client/impl/C_E26028.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2ea: athrow
      // 2eb: dload 15
      // 2ed: dload 6
      // 2ef: dsub
      // 2f0: dup2
      // 2f1: dstore 13
      // 2f3: aload 4
      // 2f5: dup
      // 2f6: ldc2_w 4856408197782835401
      // 2f9: lload 1
      // 2fa: pop2
      // 2fb: pop2
      // 2fc: getfield org/rusherhack/client/impl/C_E26028.Ȣ D
      // 2ff: dload 13
      // 301: dload 10
      // 303: dmul
      // 304: dadd
      // 305: ldc2_w 4856408197782835401
      // 308: lload 1
      // 309: pop2
      // 30a: pop2
      // 30b: putfield org/rusherhack/client/impl/C_E26028.Ȣ D
      // 30e: ldc2_w 4856270767554503742
      // 311: lload 1
      // 312: pop2
      // 313: pop2
      // 314: invokestatic java/lang/Math.abs (D)D
      // 317: ldc2_w 2.0
      // 31a: dcmpg
      // 31b: aload 3
      // 31c: ifnonnull 36e
      // 31f: ifge 38d
      // 322: goto 332
      // 325: ldc2_w 4863792963912920219
      // 328: lload 1
      // 329: pop2
      // 32a: pop2
      // 32b: checkcast net/minecraft/class_151
      // 32e: invokestatic org/rusherhack/client/impl/C_E26028.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 331: athrow
      // 332: aload 4
      // 334: aload 3
      // 335: ifnonnull 3e6
      // 338: goto 348
      // 33b: ldc2_w 4863792963912920219
      // 33e: lload 1
      // 33f: pop2
      // 340: pop2
      // 341: checkcast net/minecraft/class_151
      // 344: invokestatic org/rusherhack/client/impl/C_E26028.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 347: athrow
      // 348: ldc2_w 4856408197782835401
      // 34b: lload 1
      // 34c: pop2
      // 34d: pop2
      // 34e: getfield org/rusherhack/client/impl/C_E26028.Ȣ D
      // 351: ldc2_w 4856270767554503742
      // 354: lload 1
      // 355: pop2
      // 356: pop2
      // 357: invokestatic java/lang/Math.abs (D)D
      // 35a: ldc2_w 0.1
      // 35d: dcmpg
      // 35e: goto 36e
      // 361: ldc2_w 4863792963912920219
      // 364: lload 1
      // 365: pop2
      // 366: pop2
      // 367: checkcast net/minecraft/class_151
      // 36a: invokestatic org/rusherhack/client/impl/C_E26028.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 36d: athrow
      // 36e: ifge 38d
      // 371: aload 4
      // 373: dconst_0
      // 374: ldc2_w 4856408197782835401
      // 377: lload 1
      // 378: pop2
      // 379: pop2
      // 37a: putfield org/rusherhack/client/impl/C_E26028.Ȣ D
      // 37d: goto 38d
      // 380: ldc2_w 4863792963912920219
      // 383: lload 1
      // 384: pop2
      // 385: pop2
      // 386: checkcast net/minecraft/class_151
      // 389: invokestatic org/rusherhack/client/impl/C_E26028.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 38c: athrow
      // 38d: aload 4
      // 38f: dload 8
      // 391: aload 4
      // 393: dup_x2
      // 394: dload 6
      // 396: aload 4
      // 398: dup
      // 399: dup2
      // 39a: ldc2_w 4856408197782835401
      // 39d: lload 1
      // 39e: pop2
      // 39f: pop2
      // 3a0: getfield org/rusherhack/client/impl/C_E26028.Ȣ D
      // 3a3: ldc2_w 0.9
      // 3a6: dload 17
      // 3a8: ldc2_w 8.0
      // 3ab: dmul
      // 3ac: dsub
      // 3ad: dmul
      // 3ae: ldc2_w 4856408197782835401
      // 3b1: lload 1
      // 3b2: pop2
      // 3b3: pop2
      // 3b4: putfield org/rusherhack/client/impl/C_E26028.Ȣ D
      // 3b7: ldc2_w 4861915909305577853
      // 3ba: lload 1
      // 3bb: pop2
      // 3bc: pop2
      // 3bd: getfield org/rusherhack/client/impl/C_E26028.ę D
      // 3c0: ldc2_w 0.9
      // 3c3: dload 17
      // 3c5: ldc2_w 8.0
      // 3c8: dmul
      // 3c9: dsub
      // 3ca: dmul
      // 3cb: ldc2_w 4861915909305577853
      // 3ce: lload 1
      // 3cf: pop2
      // 3d0: pop2
      // 3d1: putfield org/rusherhack/client/impl/C_E26028.ę D
      // 3d4: ldc2_w 4856044082593558810
      // 3d7: lload 1
      // 3d8: pop2
      // 3d9: pop2
      // 3da: putfield org/rusherhack/client/impl/C_E26028.Ҭ D
      // 3dd: ldc2_w 4856941150709677551
      // 3e0: lload 1
      // 3e1: pop2
      // 3e2: pop2
      // 3e3: putfield org/rusherhack/client/impl/C_E26028.ʣ D
      // 3e6: ldc2_w 4856813764307886700
      // 3e9: lload 1
      // 3ea: pop2
      // 3eb: pop2
      // 3ec: invokestatic java/lang/System.currentTimeMillis ()J
      // 3ef: ldc2_w 4856720430562838426
      // 3f2: lload 1
      // 3f3: pop2
      // 3f4: pop2
      // 3f5: putfield org/rusherhack/client/impl/C_E26028.ƍ J
      // 3f8: return
   }

   @Override
   public void mouseReleased(double var1, double var3, int var5) {
   }

   public C_E26028(class_2561 var1, NotificationType var2, C_0954A2 var3) {
      this(var1, var2, var2.getTypeID(), var3);
   }

   public static void Ð(Setting[] var0) {
      ο = var0;
   }

   public static Setting[] Ɗ() {
      return ο;
   }

   static {
      long var22 = b ^ 5555588867921L;
      e();
      f<"ì">(null, 5102511699180050099L, var22);
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var22 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)((int)(var22 << var12 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var17 = new long[5];
      int var14 = 0;
      String var15 = "W\u0018,6\u0089¿'\u0087ÕÉêÆ\u0000¥Ôüi\u0005Ý\u0097Ç\u0001Ã¬";
      int var16 = "W\u0018,6\u0089¿'\u0087ÕÉêÆ\u0000¥Ôüi\u0005Ý\u0097Ç\u0001Ã¬".length();
      byte var13 = 0;

      label41:
      while (true) {
         int var10001 = var13;
         var13 += 8;
         byte[] var18 = var15.substring(var10001, var13).getBytes("ISO-8859-1");
         long[] var25 = var17;
         var10001 = var14++;
         long var31 = ((long)var18[0] & 255L) << 56
            | ((long)var18[1] & 255L) << 48
            | ((long)var18[2] & 255L) << 40
            | ((long)var18[3] & 255L) << 32
            | ((long)var18[4] & 255L) << 24
            | ((long)var18[5] & 255L) << 16
            | ((long)var18[6] & 255L) << 8
            | (long)var18[7] & 255L;
         byte var34 = -1;

         while (true) {
            long var19 = var31;
            byte[] var21 = var11.doFinal(
               new byte[]{
                  (byte)((int)(var19 >>> 56)),
                  (byte)((int)(var19 >>> 48)),
                  (byte)((int)(var19 >>> 40)),
                  (byte)((int)(var19 >>> 32)),
                  (byte)((int)(var19 >>> 24)),
                  (byte)((int)(var19 >>> 16)),
                  (byte)((int)(var19 >>> 8)),
                  (byte)((int)var19)
               }
            );
            long var38 = ((long)var21[0] & 255L) << 56
               | ((long)var21[1] & 255L) << 48
               | ((long)var21[2] & 255L) << 40
               | ((long)var21[3] & 255L) << 32
               | ((long)var21[4] & 255L) << 24
               | ((long)var21[5] & 255L) << 16
               | ((long)var21[6] & 255L) << 8
               | (long)var21[7] & 255L;
            switch (var34) {
               case 0:
                  var25[var10001] = var38;
                  if (var13 >= var16) {
                     f = var17;
                     g = new Integer[5];
                     ȩ = a<"v">(16060, var22 ^ 2200580006685932192L);
                     Ͱ = a<"v">(22646, var22 ^ 5234598703545719913L);
                     k = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var22 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var22 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[2];
                     int var3 = 0;
                     String var4 = "©p¼7±\u0098\"ã·S+ \u000f^§\u001b";
                     int var5 = "©p¼7±\u0098\"ã·S+ \u000f^§\u001b".length();
                     byte var2 = 0;

                     do {
                        int var29 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var29, var2).getBytes("ISO-8859-1");
                        var29 = var3++;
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
                        var38 = ((long)var10[0] & 255L) << 56
                           | ((long)var10[1] & 255L) << 48
                           | ((long)var10[2] & 255L) << 40
                           | ((long)var10[3] & 255L) << 32
                           | ((long)var10[4] & 255L) << 24
                           | ((long)var10[5] & 255L) << 16
                           | ((long)var10[6] & 255L) << 8
                           | (long)var10[7] & 255L;
                        byte var37 = -1;
                        var6[var29] = var38;
                     } while (var2 < var5);

                     i = var6;
                     j = new Long[2];
                     return;
                  }
                  break;
               default:
                  var25[var10001] = var38;
                  if (var13 < var16) {
                     continue label41;
                  }

                  var15 = "áê\u008b\u000eSýæ\"1\u008eÝF\"\\DA";
                  var16 = "áê\u008b\u000eSýæ\"1\u008eÝF\"\\DA".length();
                  var13 = 0;
            }

            byte var28 = var13;
            var13 += 8;
            var18 = var15.substring(var28, var13).getBytes("ISO-8859-1");
            var25 = var17;
            var10001 = var14++;
            var31 = ((long)var18[0] & 255L) << 56
               | ((long)var18[1] & 255L) << 48
               | ((long)var18[2] & 255L) << 40
               | ((long)var18[3] & 255L) << 32
               | ((long)var18[4] & 255L) << 24
               | ((long)var18[5] & 255L) << 16
               | ((long)var18[6] & 255L) << 8
               | (long)var18[7] & 255L;
            var34 = 0;
         }
      }
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 734;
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
         Object[] var9 = (Object[])h.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               h.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("org/rusherhack/client/impl/C_E26028", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         g[var3] = var15;
      }

      return g[var3];
   }

   private static int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = a(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_E26028" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static long b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 15144;
      if (j[var3] == null) {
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
         long var5 = i[var3];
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
         Object[] var9 = (Object[])k.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               k.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("org/rusherhack/client/impl/C_E26028", var14);
         }

         long var15 = ((long)var10[0] & 255L) << 56
            | ((long)var10[1] & 255L) << 48
            | ((long)var10[2] & 255L) << 40
            | ((long)var10[3] & 255L) << 32
            | ((long)var10[4] & 255L) << 24
            | ((long)var10[5] & 255L) << 16
            | ((long)var10[6] & 255L) << 8
            | (long)var10[7] & 255L;
         j[var3] = var15;
      }

      return j[var3];
   }

   private static long b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      long var7 = b(var4, var5);
      MethodHandle var9 = MethodHandles.constant(long.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var9, 0, int.class, long.class));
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
         throw new RuntimeException("org/rusherhack/client/impl/C_E26028" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int q(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (s[var4] != null) {
         return var4;
      } else {
         Object var5 = r[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 56;
               case 1 -> 28;
               case 2 -> 20;
               case 3 -> 43;
               case 4 -> 55;
               case 5 -> 30;
               case 6 -> 0;
               case 7 -> 41;
               case 8 -> 51;
               case 9 -> 53;
               case 10 -> 33;
               case 11 -> 60;
               case 12 -> 48;
               case 13 -> 13;
               case 14 -> 17;
               case 15 -> 9;
               case 16 -> 31;
               case 17 -> 52;
               case 18 -> 42;
               case 19 -> 16;
               case 20 -> 7;
               case 21 -> 6;
               case 22 -> 37;
               case 23 -> 63;
               case 24 -> 26;
               case 25 -> 57;
               case 26 -> 50;
               case 27 -> 44;
               case 28 -> 12;
               case 29 -> 36;
               case 30 -> 25;
               case 31 -> 47;
               case 32 -> 8;
               case 33 -> 61;
               case 34 -> 40;
               case 35 -> 45;
               case 36 -> 11;
               case 37 -> 27;
               case 38 -> 10;
               case 39 -> 34;
               case 40 -> 2;
               case 41 -> 22;
               case 42 -> 62;
               case 43 -> 19;
               case 44 -> 18;
               case 45 -> 49;
               case 46 -> 5;
               case 47 -> 46;
               case 48 -> 21;
               case 49 -> 14;
               case 50 -> 39;
               case 51 -> 3;
               case 52 -> 38;
               case 53 -> 15;
               case 54 -> 54;
               case 55 -> 24;
               case 56 -> 23;
               case 57 -> 4;
               case 58 -> 1;
               case 59 -> 32;
               case 60 -> 35;
               case 61 -> 29;
               case 62 -> 59;
               default -> 58;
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

            s[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void e() {
      r[0] = ")n;5j\u00045t9ip\u0010%wrxw\u0003#2/~l\u0005/r;5K\u00142h5u\u007f";
      r[1] = boolean.class;
      s[1] = "java/lang/Boolean";
      r[2] = "D\u000b=eGwO\u0004,*:b]\u001e.i";
      r[3] = long.class;
      s[3] = "java/lang/Long";
      r[4] = "htXq?itnZ-%}dm\u0011<!ubhKq$qwj\u0011 ";
      r[5] = double.class;
      s[5] = "java/lang/Double";
      r[6] = "~\n9bq;~\n.>}4dA. }!c0||(c";
      r[7] = int.class;
      s[7] = "java/lang/Integer";
      r[8] = "Z\u000fNPRMZ\u000fY\f^B@DY\u0012^WG5\u000bK\u000e";
      r[9] = "1F,^Z\u001a\u0018\u007f0DXF\u0002k G\u0013W\u0005x&\u0002NQ\u001e~*BZ\u001a9o7XTZ\r1";
      r[10] = "*T\u007f\u001bj\f\u0003mc\u0001hP\u0019ys\u0002#A\u001ejuG~G\u0005ly\u0007j\f\"}d\u001ddL\u0016#";
      r[11] = void.class;
      s[11] = "java/lang/Void";
      r[12] = "\u00196\"RbT\u001965\u000en[\u0003}5\u0010nN\u0004\feM?";
      r[13] = "[(3`9!G21<#5W1z-'=Q4 `*$]t\u0013\"$6U6'";
      r[14] = ":]s {C&Gq|aW6D:me_0A` hF<\u0001fkgR0]:G[S;Kq|hT9J&J";
      r[15] = "\"Rj\u0011PY>HhMJM.K#\\NE(Ny\u0011C\\$\u000e\u007fZLH(R#vpI#DhMG^\u007fd";
      r[16] = "fXQJ}\u000bzBS\u0016g\u001fjA\u0018\u0007`\fl\u0004X\u000b{\u0017oCU\u0005{\u0017fD\u0018\u0010v\u000el\u0004x\u000b{\u0017oCU\u0005{\u0017fD";
      r[17] = "Vt\u0013e9GJn\u00119#SZmZ($@\\(\u001a$?[_o\u0017*?[VhZ\u0005$FP`\u001d(*FPi\u001a\u001f2B\\";
      r[18] = "v(1\u000b>St6xh5Hk3.\u0016,\u000e\u007f\t\"D7W";
      r[19] = "\f\u0013O\u001bmI\u0007\u001c^T\fG\f\u0017Z\u000e";
      r[20] = ".9&=o#2#$au7\" opq?$%5=|&(e3vs2$9our85e\bUr85\u0019$}y33.3";
      r[21] = "5/X9o\u001a)5Zeu\u000e96\u0011tq\u0006?3K9|\u001f3sMrs\u000b?/\u0011Ex\u0001>8MTr\u0001.8Gc";
      r[22] = "\u0018.6&\u0013U\u0018.!z\u001fZ\u0002e!d\u001fO\u0005\u0014q;L";
      r[23] = "fa,z\u001aHz{.&\u0000\\jxe7\u0004Tl}?z\u0001Py\u007feҫ";
      r[24] = "DIM*g\u007fXSOv}kHP\u0004gzxN\u0015Yaa~BUM*[\u007fFYOvFo_OCjr";
      r[25] = "C\u001c)\u001f\u000e!_\u0006+C\u00145O\u0005`R\u0010=I\u0000:\u001f\u00159\\\u0002`ʚ";
      r[26] = "I\u0000r;\u0010=E\bspY1E\u0002rz\u0019|I\u0000sy\u00121^AVx\u001a'^\u000e}y\u0012\u001fK\u001f";
      r[27] = "\nzn(wc\u0016`ltmw\u0006c'ei\u007f\u0000f}(df\f&|o+x\n|``lu\u0004|`ik87mgb`d\u0004jecKy\u0011aoofw\u0011afh";
      r[28] = "iRPy\"|iRG%.ss\u0019G;.fth\u0016by$";
      r[29] = float.class;
      s[29] = "java/lang/Float";
      r[30] = "cEa\u001d\u0019ea[(~\u0012~~^~\u0000\u000b8j";
      r[31] = "\u0003;D5Q|\b4Uz9|\u0006;F";
      r[32] = "Wl/i\u000b\u0002Kv-5\u0011\u0016[uf$\u0015\u001e]p<i\u0018\u0007Q0:\"\u0017\u0013]lf \u000b\u0016Hv!$W>\u007fl)7\u0011\u001e[";
      r[33] = "\nWL\u0016B\u0005\nW[JN\n\u0010\u001c[TN\u001f\u0017m\r\u000b\u001bT";
      r[34] = "\\+\u0007B(dW$\u0016\rU|D#\u001fD";
      r[35] = "#\u0016PXG5(\u0019A\u0017$8=\u001f";
      r[36] = "DH\u0000#eiZ@\u001al\u0007u]]";
      r[37] = "v.&)\u0000/j4$u\u001a;z7od\u001d(|r/h\u00063\u007f5\"f\u00063v2os\u000b*|r\rn\u00043w;\u000fh\u00063\u007f5\"f\u00063v2";
      r[38] = ":\u0017\nf#q&\r\b:9e6\u000eC+>v0K\u0018<8h&K9!<a'";
      r[39] = "0*,!z\u001d?i6t\u001fNl)\u0013 yMl/$7\u001fH|-r<s\u001bj2%M";
      r[40] = "iro!)#5<(dGнR#q#5'#)d;:";
      r[41] = "x\u001f\u000b@\u0005C A\u001fW|\\)\r\u0000K\u0010nxMP\u0012|\u0004\u007fO\u0002B\u0012H{M^,";
      r[42] = "\\fWMU6\u00126M,X6\u001c\u0007@HJ6`5BF^0\u0000>HME[";
      r[43] = "\u0015n:eO_I } !Y.b9#HQA%.aC0\u0013%xq@_T2:z!";
      r[44] = "_\u007fLBa\u001f\f8\b\u000bYAK)\rS8EJ@\u001bT+@\u0000!\u001aUaG1";
      r[45] = "\u000fsX`i\bZx\u0000b\u0002\u001c\u000f5`~x\u0012\u0004&dcn\u000f\u0002I]y|\u0013\u00043\u00048{\tbrJ2\u007f\t\u0013v\\`ms";
      r[46] = "P\tR}\tRG_T&j\u0016IB@\u0016WV\u0016RCx\u001bR\u0014\u000e-";
      r[47] = "RhoU$w\u000e&(\u0010Jƚify\u0016,r\u0019a-Pr\u0018";
      r[48] = "\u00050*7yq\bvn$AӬj`/$.t\rs*9,";
      r[49] = "\u0002\u001dJV\u0017:\r^P\u0003ri^\u001ea]\u0014zi\u000fIV\u001f|^\u0018/WHeQ\tT\u0002C=Sb";
      r[50] = "\u001b\u001dc-h9GS$h\u0006\u008e \u0013un`<P\u0014!(>V\u001fK!)f8IQg5\u0006";
      r[51] = "cp\u000f*\u0018r- \u0015Kƞ\u001ff%\u0013-\b#\"$Lsz 8t\b+\u0014v\"2\u0014K";
      r[52] = "YV\u001dVR\u0014SC\u0005Y9ǫ9PYO^\u0001RI\fHS";
      r[53] = "\u0016\u0004*\u001a/AXT0{Ռ,\u0013Q6\u001d?\u0010WPiCM";
      r[54] = "?/8OQ<ca\u007f\n?ł\u0004%0\u0002B)u!&PP";
      r[55] = "b1D;\u0007\u0003>\u007f\u0003~iЄY9W$\u000f\u001ee}V{Ql";
      r[56] = "9j+F{\u0017e$l\u0003\u0015\u0019y\u001b5Ex\u0002o7R\u0000dH\u007f!#\u0004r\u001am[iJ%\u0005x*m\\w\u0017\u0002b8Ys\n>&9\u0006-x";
      r[57] = "\rcI\u0003I3XbH\u0007 r\rvV\u000b j\bmS\u0002\u001d9\fgRfCg\u0014~V[\u0010c\u001e\u007f2\u0002Jd^qX_Yb\r\u001f";
      r[58] = "RX~\u000b\u0002q\u000e\u00169Nl\u0530iRvF\u0011d\u0018V`\u0014\u0003\u001e";
      r[59] = "0B.\u000e}\u0019)\u0017)\u0003\u0019\u001d<\u0005E\u0005r\u00188\u0012%\u000ex\u0013#y)\u0002s\u001b:\u0019\"\bx\u0000Q";
      r[60] = "ff+h\u001b\u001a/7wly\u0016;{wd\u0015$l=)3Bsji|o\u0000\t27hxy";
      r[61] = "CFi\u0019NS\u0016Gh\u001d'\u0015RSt\u0007C\u0000TW\u0012\u001fI\u001bI^/LM\u0011H:q\u0012U\bL\u0007\"\u0016_\t(^x\u0011\u001f\u0007B\u0003k\u0017Li";
      r[62] = "!Bbb\u001fOtCcfv\r7EyB\u001f\t0_i\u0007\u001d\t1[p=H\b0_\u0019";
      r[63] = "X\u0017+T\u0015*C^.\bx|X\u0001\u007f\u0014&{X\u001b{h\u001b|N\u0007rUHxD\u0006\u0016";
      r[64] = "\u001bcV\u0001\u0018tG-\u0011Dvȱ i^L\u000baQmH\u001e\u0019";
      r[65] = "P\r!\u001c>f\u0003\u001b>KOfC\u0019&h5cA\u00108L\u0015gR\f0A nTp<N\u007fvSOf^3l9K(\u00172pHO>E \n\u0002\u0001iZ5{\u0006\u0017;HO1H@$]>5^\u00126't{\t\r#Vpm[\u001fY\u0018(1@\u00107N2w\\p";
      r[66] = "\u0005\u0013#\u0017>L\u0013Le\u0016@S\u0002\u000bD\u00068Qo\u001ddK\u007fBV\u0018z\u000b,<";
      r[67] = "^-mV\u001eI\u000b,lRw\u000bR)SZ\u000b\tT!\u0016X\u000b\bP8,\r\n\tTQ";
      r[68] = "^\u0016\u0016B7JB\n\u0007Q\t\bJ\u001b1Ll\u001e']\u000ePy\u0015G\u001f\u0000Fcs\u0018\u0000VTi\u001dN\u001a\u0010H\t";
      r[69] = "\u0010\u000e\u0004p;\u000fL@C5Uӄ+\u0004\f=(\u001aZ\u0000\u001ao:";
      r[70] = "\u00072\u007f\u000e )\u000b 0VN\"\n)\u0000\n?{\u001d(q\u000e))\u000fR;@~6\u001a#?V,$`";
      r[71] = "J~V\u0007{#\u00160\u0011B\u0015#\u001c3a\u001ds0+\"I\u0016x6\u001c5/\u0017//\u0013$TB$w\u0011O";
      r[72] = "@e_\u0016,\u0000\u001c+\u0018SB˄{oW[?\u0015\nkA\t-";
      r[73] = "u39\u0007Tdbe?\\7:kf+\u001cp5\rf-\u0006^0mm'\rE[01x\u000eY5|5zR7";
      r[74] = "jn\u0017e\u0010H6 P ~ȱQ`\t#\u0007G?6\u0013e\u001b'";
      r[75] = "^M\r0O\u0012\u001aV\u000eg=MKOr>SO}K_9=\u0018ENF9]ZKX\\_";
      r[76] = ".\u0006\u0018\u0004;B2\u001a\t\u0017\u0005\u0014:\u000b?\n`\u0016WM\u0000\u0016u\u001d7\u000f\u000e\u0000o{";
      r[77] = "&S)?\u007fI,F10\u0014ЉFLo2\u007f[y[94$8";
      r[78] = "+F7BWs-\u0004-T'eoA6IArNZ)Ibov_-_'4qF<BGv\u007fP&$";
      r[79] = " c\u0007Q(S|-@\u0014Fƹ\u001bh\u001dQ6Z{*\u0013G,";
      r[80] = "\u001f-\u0013U\u0013K\u0018.\u0012O/\u001c\u0013()NJ\u000b\u00192\u000fOSs\u001c,\u0012GD\u000bE,\u000eP/";
      r[81] = "DZ`\u0010\u0013\u0012\u0000AcGaMQX\u0007\u001e\u0004OF$\"\u000e\u001aM\u0002\u001d>\u0012\u000b^<";
      r[82] = "T\u0011\u001aKvb\fO\u000e\\\u000f}\u0005\u0003\u0011@cOTBI\u001d\u000f%SA\u0013IaiWCO'";
      r[83] = "}w\n\u007f9p.a\u0015(Hpnc\r\u001e/arf\u001f(\u0012q\u007fv\u001b\"'xy\nI5xan{M#*s\u00141\u0003t5fe5\u0015&'\u001c/{B92m+m\u0010+H'e:\u000f>9#sh\u001dDsm$w\b5w{verys\"vd\u001c5w *\nM#setd\u001b95y\u0014";
      r[84] = "z\u0014\u0013\f\u0019r{\u0015Y\u000b(vy\u000f\u0001\u0005DD)J]^\u0018\u0013\u007f\u000f\u001a\u0007A)*\u000e\u001b\u0003(";
      r[85] = "xg9\u0019\u0006q*:!C`v\"[kC\\x+2\"\u0012\u0000|";
      r[86] = "\u000e\f3-\u0012~[\u0007k/yj\u000eJ\u001e(\u001fy#[1 \u0019yc\r!\u007f\u0004\u007f\u0012\t7-\u0016\u0005";
      r[87] = "kV\"L:/}\tdMD0lNEA4#\u0001TbR$9{\r#U>_";
      r[88] = "X\fy\u000fM\u001c\r\u0007!\r&\u000bO_e6Z\u001dTPum@[P\u000eh\u0012\u0019\u0005[\u000b\u001aVWWHLkRA\u0005Z6!\u001c\u0016\u001aOG%\nD\b5\u000b!SD\t[G%Q\u0018g\f\\x\u000bT[H]'U&\\D\u0006g\u0017WXRTum";
   }

   private static Class r(long var0, long var2) {
      Class var5 = null;
      int var4 = q(var0, var2);
      Object var6 = r[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(s[var4]);
            r[var4] = var5;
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
      Object var5 = r[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = s[var4];
         int var7 = var6.indexOf(8);
         Class var8 = r(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = r(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = i(var12, var10, var11);
            if (var13 != null) {
               r[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = j(var14[var15], var10, var11);
                  if (var13 != null) {
                     r[var4] = var13;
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
               var12 = r(1355017284498635L, 0L);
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
      Object var5 = r[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = s[var4];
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
               r[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = r(1355017284498635L, 0L);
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
                     r[var4] = var19;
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
               var23 = r(1355017284498635L, 0L);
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
         if (var8 != 'H' && var8 != 'x' && var8 != 251 && var8 != 221) {
            var11 = t(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 199) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 236) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = s(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'H') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'x') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 251) {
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

   private static CallSite f(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("e".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_E26028" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
