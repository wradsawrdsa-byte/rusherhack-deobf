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
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_332;
import net.minecraft.class_342;
import net.minecraft.class_408;
import org.rusherhack.client.C_D4316F;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.render.IRenderable2D;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.utils.objects.Scrollbar;
import org.rusherhack.client.impl.render.C_C65B59;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.animation.Easing;
import org.rusherhack.core.event.EventBus;
import org.rusherhack.core.interfaces.IClickable;
import org.rusherhack.core.interfaces.IScrollable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class C_DBFDE9 implements IRenderable2D, IClickable, IScrollable {
   private boolean Ǳ;
   private double ŵ;
   private int Ȗ;
   private final List<String> Ç;
   private Scrollbar Ʃ;
   private final C_6C712C ʉ;
   private double E;
   private int Ӌ;
   private int і;
   private final List<String> Ą;
   private static final long a = C_D10D50.a(-5315447434806416306L, 7367769507703062986L, MethodHandles.lookup().lookupClass()).a(252772061942494L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map h;
   private static final long i;
   private static final Object[] j = new Object[178];
   private static final String[] k = new String[178];

   public List<String> N() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_DBFDE9.a J
      // 03: ldc2_w 90748130862731
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 7961888297777274191
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_6C712C.ś ()[I
      // 11: astore 3
      // 12: aload 0
      // 13: ldc2_w 7962208635923627959
      // 16: lload 1
      // 17: pop2
      // 18: pop2
      // 19: getfield org/rusherhack/client/impl/C_DBFDE9.Ą Ljava/util/List;
      // 1c: aload 3
      // 1d: ifnonnull 60
      // 20: ldc2_w 7957946173975685722
      // 23: lload 1
      // 24: pop2
      // 25: pop2
      // 26: invokeinterface java/util/List.isEmpty ()Z 1
      // 2b: ifne 56
      // 2e: goto 3e
      // 31: ldc2_w 7945167486093530046
      // 34: lload 1
      // 35: pop2
      // 36: pop2
      // 37: checkcast java/lang/Throwable
      // 3a: invokestatic org/rusherhack/client/impl/C_DBFDE9.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 3d: athrow
      // 3e: aload 0
      // 3f: ldc2_w 7962208635923627959
      // 42: lload 1
      // 43: pop2
      // 44: pop2
      // 45: getfield org/rusherhack/client/impl/C_DBFDE9.Ą Ljava/util/List;
      // 48: areturn
      // 49: ldc2_w 7945167486093530046
      // 4c: lload 1
      // 4d: pop2
      // 4e: pop2
      // 4f: checkcast java/lang/Throwable
      // 52: invokestatic org/rusherhack/client/impl/C_DBFDE9.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 55: athrow
      // 56: aload 0
      // 57: ldc2_w 7946072401126665314
      // 5a: lload 1
      // 5b: pop2
      // 5c: pop2
      // 5d: getfield org/rusherhack/client/impl/C_DBFDE9.Ç Ljava/util/List;
      // 60: areturn
   }

   public String ь() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_DBFDE9.a J
      // 003: ldc2_w 108490638577453
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w -8658030533676534551
      // 00b: lload 1
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_6C712C.ś ()[I
      // 011: astore 3
      // 012: aload 0
      // 013: astore 4
      // 015: aload 4
      // 017: dup
      // 018: ldc2_w -8652189288849498204
      // 01b: lload 1
      // 01c: pop2
      // 01d: pop2
      // 01e: invokevirtual org/rusherhack/client/impl/C_DBFDE9.N ()Ljava/util/List;
      // 021: astore 0
      // 022: ldc2_w -8654122336855151495
      // 025: lload 1
      // 026: pop2
      // 027: pop2
      // 028: getfield org/rusherhack/client/impl/C_DBFDE9.Ӌ I
      // 02b: aload 3
      // 02c: ifnonnull 071
      // 02f: iflt 120
      // 032: goto 042
      // 035: ldc2_w -8654555532935988712
      // 038: lload 1
      // 039: pop2
      // 03a: pop2
      // 03b: checkcast java/lang/Throwable
      // 03e: invokestatic org/rusherhack/client/impl/C_DBFDE9.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 041: athrow
      // 042: aload 4
      // 044: aload 3
      // 045: ifnonnull 0a7
      // 048: goto 058
      // 04b: ldc2_w -8654555532935988712
      // 04e: lload 1
      // 04f: pop2
      // 050: pop2
      // 051: checkcast java/lang/Throwable
      // 054: invokestatic org/rusherhack/client/impl/C_DBFDE9.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 057: athrow
      // 058: ldc2_w -8654122336855151495
      // 05b: lload 1
      // 05c: pop2
      // 05d: pop2
      // 05e: getfield org/rusherhack/client/impl/C_DBFDE9.Ӌ I
      // 061: goto 071
      // 064: ldc2_w -8654555532935988712
      // 067: lload 1
      // 068: pop2
      // 069: pop2
      // 06a: checkcast java/lang/Throwable
      // 06d: invokestatic org/rusherhack/client/impl/C_DBFDE9.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 070: athrow
      // 071: aload 0
      // 072: ldc2_w -8651563699243443676
      // 075: lload 1
      // 076: pop2
      // 077: pop2
      // 078: invokeinterface java/util/List.size ()I 1
      // 07d: if_icmpge 120
      // 080: aload 0
      // 081: aload 4
      // 083: ldc2_w -8654122336855151495
      // 086: lload 1
      // 087: pop2
      // 088: pop2
      // 089: getfield org/rusherhack/client/impl/C_DBFDE9.Ӌ I
      // 08c: ldc2_w -8659788745974452702
      // 08f: lload 1
      // 090: pop2
      // 091: pop2
      // 092: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 097: goto 0a7
      // 09a: ldc2_w -8654555532935988712
      // 09d: lload 1
      // 09e: pop2
      // 09f: pop2
      // 0a0: checkcast java/lang/Throwable
      // 0a3: invokestatic org/rusherhack/client/impl/C_DBFDE9.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0a6: athrow
      // 0a7: checkcast java/lang/String
      // 0aa: astore 0
      // 0ab: aload 4
      // 0ad: ldc2_w -8657815473818855919
      // 0b0: lload 1
      // 0b1: pop2
      // 0b2: pop2
      // 0b3: getfield org/rusherhack/client/impl/C_DBFDE9.Ą Ljava/util/List;
      // 0b6: ldc2_w -8658594957728414724
      // 0b9: lload 1
      // 0ba: pop2
      // 0bb: pop2
      // 0bc: invokeinterface java/util/List.isEmpty ()Z 1
      // 0c1: aload 3
      // 0c2: ifnonnull 114
      // 0c5: ifeq 11e
      // 0c8: goto 0d8
      // 0cb: ldc2_w -8654555532935988712
      // 0ce: lload 1
      // 0cf: pop2
      // 0d0: pop2
      // 0d1: checkcast java/lang/Throwable
      // 0d4: invokestatic org/rusherhack/client/impl/C_DBFDE9.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0d7: athrow
      // 0d8: aload 0
      // 0d9: aload 3
      // 0da: ifnonnull 11f
      // 0dd: goto 0ed
      // 0e0: ldc2_w -8654555532935988712
      // 0e3: lload 1
      // 0e4: pop2
      // 0e5: pop2
      // 0e6: checkcast java/lang/Throwable
      // 0e9: invokestatic org/rusherhack/client/impl/C_DBFDE9.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0ec: athrow
      // 0ed: ldc "["
      // 0ef: ldc2_w -8658567706157073079
      // 0f2: lload 1
      // 0f3: pop2
      // 0f4: pop2
      // 0f5: checkcast java/lang/String
      // 0f8: ldc2_w -8657399103662868332
      // 0fb: lload 1
      // 0fc: pop2
      // 0fd: pop2
      // 0fe: checkcast java/lang/CharSequence
      // 101: invokevirtual java/lang/String.contains (Ljava/lang/CharSequence;)Z
      // 104: goto 114
      // 107: ldc2_w -8654555532935988712
      // 10a: lload 1
      // 10b: pop2
      // 10c: pop2
      // 10d: checkcast java/lang/Throwable
      // 110: invokestatic org/rusherhack/client/impl/C_DBFDE9.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 113: athrow
      // 114: ifeq 11e
      // 117: aload 0
      // 118: invokedynamic makeConcatWithConstants (Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\"\u0001\"" ]
      // 11d: astore 0
      // 11e: aload 0
      // 11f: areturn
      // 120: ldc ""
      // 122: areturn
   }

   public double ͽ(boolean var1) {
      long var2 = a ^ 73416885643282L;
      boolean var7 = var1;
      long var10001 = 6976673684898805915L;
      List var9 = this.N();
      var10001 = 6976173443250453787L;
      double var10 = (double)var9.size();
      long var10002 = 6978478818727662203L;
      IFontRenderer var12 = this.getFontRenderer();
      var10002 = 6981839901780167343L;
      double var4 = var10 * (var12.getFontHeight() + 1.0) + 3.0;

      try {
         if (var7) {
            return var4;
         }
      } catch (class_151 var6) {
         var10001 = 6979444687651183911L;
         throw a((Throwable)var6);
      }

      var10002 = 6976589777138780830L;
      return Math.min(var4, 100.0);
   }

   public void Ԧ(String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_DBFDE9.a J
      // 003: ldc2_w 33768738685277
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 5307495491702667929
      // 00b: lload 2
      // 00c: invokedynamic e (JJ)[I bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: ldc2_w 5304140003711037705
      // 01a: lload 2
      // 01b: invokedynamic â (JJ)Z bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 020: ifeq 02e
      // 023: return
      // 024: ldc2_w 5302051249814811752
      // 027: lload 2
      // 028: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02d: athrow
      // 02e: aload 0
      // 02f: dup
      // 030: pop
      // 031: aload 1
      // 032: dup
      // 033: dup_x1
      // 034: dup2
      // 035: ldc2_w 5308726265612718963
      // 038: lload 2
      // 039: invokedynamic ý (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_6C712C; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03e: ldc2_w 5304683910552352426
      // 041: lload 2
      // 042: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 047: astore 8
      // 049: ldc2_w 5300827476409617332
      // 04c: lload 2
      // 04d: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 052: ldc2_w 5303630987622690190
      // 055: lload 2
      // 056: invokedynamic d (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05b: ldc2_w 5307842557381728353
      // 05e: lload 2
      // 05f: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 064: ldc2_w 5303630987622690190
      // 067: lload 2
      // 068: invokedynamic d (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d: bipush 2
      // 06e: bipush 5
      // 06f: iand
      // 070: bipush 1
      // 071: dup
      // 072: pop2
      // 073: ldc2_w 5301038976364111062
      // 076: lload 2
      // 077: invokedynamic Á (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c: bipush -1
      // 07d: bipush 1
      // 07e: dup
      // 07f: pop2
      // 080: ldc2_w 5301886698913403774
      // 083: lload 2
      // 084: invokedynamic Á (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: bipush -1
      // 08a: bipush 1
      // 08b: dup
      // 08c: pop2
      // 08d: istore 6
      // 08f: aconst_null
      // 090: astore 7
      // 092: bipush 3
      // 093: bipush 4
      // 094: iand
      // 095: bipush 1
      // 096: dup
      // 097: pop2
      // 098: istore 5
      // 09a: bipush 3
      // 09b: bipush 5
      // 09c: iand
      // 09d: dup
      // 09e: dup
      // 09f: pop2
      // 0a0: istore 9
      // 0a2: aload 8
      // 0a4: ldc2_w 5306110414812803393
      // 0a7: lload 2
      // 0a8: invokedynamic d (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ad: aload 4
      // 0af: ifnonnull 102
      // 0b2: ifne 0c3
      // 0b5: goto 0c2
      // 0b8: ldc2_w 5302051249814811752
      // 0bb: lload 2
      // 0bc: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1: athrow
      // 0c2: return
      // 0c3: aload 0
      // 0c4: aload 8
      // 0c6: ldc2_w 5302304229083219118
      // 0c9: lload 2
      // 0ca: invokedynamic d (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cf: ldc2_w 5301582360364491518
      // 0d2: lload 2
      // 0d3: invokedynamic d (Ljava/lang/Object;IJJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: dup
      // 0d9: astore 0
      // 0da: aload 8
      // 0dc: ldc2_w 5302304229083219118
      // 0df: lload 2
      // 0e0: invokedynamic d (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e5: istore 6
      // 0e7: aload 4
      // 0e9: ifnonnull 13f
      // 0ec: ldc2_w 5302511878913022145
      // 0ef: lload 2
      // 0f0: invokedynamic d (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5: goto 102
      // 0f8: ldc2_w 5302051249814811752
      // 0fb: lload 2
      // 0fc: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: athrow
      // 102: ifeq 13e
      // 105: iload 5
      // 107: aload 1
      // 108: ldc2_w 5300827476409617332
      // 10b: lload 2
      // 10c: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 111: sipush 26715
      // 114: ldc2_w 2954409705547772118
      // 117: lload 2
      // 118: lxor
      // 119: pop2
      // 11a: pop
      // 11b: ldc_w "=b9w"
      // 11e: ldc2_w 5304373365786545639
      // 121: lload 2
      // 122: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 127: ldc2_w 5304216067032906224
      // 12a: lload 2
      // 12b: invokedynamic d (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 130: pop
      // 131: goto 913
      // 134: ldc2_w 5302051249814811752
      // 137: lload 2
      // 138: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13d: athrow
      // 13e: aload 0
      // 13f: bipush 2
      // 140: bipush 5
      // 141: iand
      // 142: bipush 1
      // 143: dup
      // 144: pop2
      // 145: ldc2_w 5306871907820900604
      // 148: lload 2
      // 149: invokedynamic e (Ljava/lang/Object;ZJJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14e: bipush 3
      // 14f: bipush 4
      // 150: iand
      // 151: bipush 1
      // 152: dup
      // 153: pop2
      // 154: anewarray 118
      // 157: bipush 1
      // 158: dup
      // 159: pop2
      // 15a: ldc2_w 5306589335429684051
      // 15d: lload 2
      // 15e: invokedynamic d (Ljava/lang/Object;Ljava/lang/Object;JJ)[Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 163: checkcast [Ljava/lang/String;
      // 166: dup
      // 167: astore 10
      // 169: bipush 3
      // 16a: bipush 2
      // 16b: ishr
      // 16c: bipush 1
      // 16d: dup
      // 16e: pop2
      // 16f: aaload
      // 170: astore 11
      // 172: aload 1
      // 173: ldc2_w 5308726265612718963
      // 176: lload 2
      // 177: invokedynamic ý (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_6C712C; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17c: aload 11
      // 17e: ldc2_w 5308231108578148714
      // 181: lload 2
      // 182: invokedynamic d (Ljava/lang/Object;Ljava/lang/Object;JJ)Lorg/rusherhack/core/command/CommandData; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 187: dup
      // 188: astore 7
      // 18a: ifnonnull 2f7
      // 18d: aload 10
      // 18f: arraylength
      // 190: aload 4
      // 192: ifnonnull 2f4
      // 195: goto 1a2
      // 198: ldc2_w 5302051249814811752
      // 19b: lload 2
      // 19c: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a1: athrow
      // 1a2: bipush 3
      // 1a3: bipush 5
      // 1a4: iand
      // 1a5: dup
      // 1a6: dup
      // 1a7: pop2
      // 1a8: if_icmpne 2e2
      // 1ab: goto 1b8
      // 1ae: ldc2_w 5302051249814811752
      // 1b1: lload 2
      // 1b2: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b7: athrow
      // 1b8: aload 0
      // 1b9: ldc "["
      // 1bb: ldc2_w 5307187142185939769
      // 1be: lload 2
      // 1bf: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c4: ldc2_w 5301102256350776908
      // 1c7: lload 2
      // 1c8: invokedynamic d (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cd: aload 4
      // 1cf: ifnonnull 2f4
      // 1d2: goto 1df
      // 1d5: ldc2_w 5302051249814811752
      // 1d8: lload 2
      // 1d9: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1de: athrow
      // 1df: ifne 2e2
      // 1e2: goto 1ef
      // 1e5: ldc2_w 5302051249814811752
      // 1e8: lload 2
      // 1e9: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ee: athrow
      // 1ef: new java/util/ArrayList
      // 1f2: dup
      // 1f3: invokespecial java/util/ArrayList.<init> ()V
      // 1f6: astore 12
      // 1f8: aload 1
      // 1f9: ldc2_w 5308726265612718963
      // 1fc: lload 2
      // 1fd: invokedynamic ý (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_6C712C; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 202: ldc2_w 5301280605249688673
      // 205: lload 2
      // 206: invokedynamic d (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20b: ldc2_w 5305118767251302831
      // 20e: lload 2
      // 20f: invokedynamic d (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 214: astore 13
      // 216: aload 13
      // 218: ldc2_w 5303462278548459300
      // 21b: lload 2
      // 21c: invokedynamic d (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 221: ifeq 2c7
      // 224: aload 13
      // 226: ldc2_w 5303088042286626497
      // 229: lload 2
      // 22a: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22f: checkcast org/rusherhack/core/command/AbstractCommand
      // 232: dup
      // 233: astore 14
      // 235: ldc2_w 5301402276518261730
      // 238: lload 2
      // 239: invokedynamic d (Ljava/lang/Object;JJ)[Ljava/lang/String; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23e: dup
      // 23f: astore 15
      // 241: arraylength
      // 242: istore 16
      // 244: bipush 5
      // 245: bipush 3
      // 246: ishr
      // 247: bipush 1
      // 248: dup
      // 249: pop2
      // 24a: dup
      // 24b: aload 4
      // 24d: ifnonnull a3a
      // 250: istore 17
      // 252: iload 16
      // 254: if_icmpge 216
      // 257: aload 15
      // 259: iload 17
      // 25b: aaload
      // 25c: dup
      // 25d: astore 18
      // 25f: ldc2_w 5302263969311482856
      // 262: lload 2
      // 263: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 268: aload 11
      // 26a: ldc2_w 5302263969311482856
      // 26d: lload 2
      // 26e: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 273: ldc2_w 5306110414812803393
      // 276: lload 2
      // 277: invokedynamic d (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27c: aload 4
      // 27e: ifnonnull 221
      // 281: aload 4
      // 283: ifnonnull 2c4
      // 286: ifeq 2bf
      // 289: goto 296
      // 28c: ldc2_w 5302051249814811752
      // 28f: lload 2
      // 290: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 295: athrow
      // 296: aload 12
      // 298: aload 18
      // 29a: ldc2_w 5302263969311482856
      // 29d: lload 2
      // 29e: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a3: ldc2_w 5304216067032906224
      // 2a6: lload 2
      // 2a7: invokedynamic d (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ac: pop
      // 2ad: aload 4
      // 2af: ifnull 216
      // 2b2: goto 2bf
      // 2b5: ldc2_w 5302051249814811752
      // 2b8: lload 2
      // 2b9: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2be: athrow
      // 2bf: iinc 17 1
      // 2c2: iload 17
      // 2c4: goto 252
      // 2c7: aload 1
      // 2c8: ldc2_w 5300827476409617332
      // 2cb: lload 2
      // 2cc: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d1: aload 12
      // 2d3: ldc2_w 5305312591043793743
      // 2d6: lload 2
      // 2d7: invokedynamic d (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2dc: pop
      // 2dd: iload 5
      // 2df: goto 913
      // 2e2: aload 1
      // 2e3: bipush 3
      // 2e4: bipush 4
      // 2e5: iand
      // 2e6: bipush 1
      // 2e7: dup
      // 2e8: pop2
      // 2e9: ldc2_w 5301886698913403774
      // 2ec: lload 2
      // 2ed: invokedynamic Á (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f2: iload 5
      // 2f4: goto 913
      // 2f7: aload 10
      // 2f9: arraylength
      // 2fa: bipush 2
      // 2fb: bipush 3
      // 2fc: ixor
      // 2fd: dup
      // 2fe: dup
      // 2ff: pop2
      // 300: aload 4
      // 302: ifnonnull 374
      // 305: if_icmpne 359
      // 308: goto 315
      // 30b: ldc2_w 5302051249814811752
      // 30e: lload 2
      // 30f: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 314: athrow
      // 315: aload 0
      // 316: ldc_w "'"
      // 319: ldc2_w 5304373365786545639
      // 31c: lload 2
      // 31d: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 322: ldc2_w 5301102256350776908
      // 325: lload 2
      // 326: invokedynamic d (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32b: aload 4
      // 32d: ifnonnull 376
      // 330: goto 33d
      // 333: ldc2_w 5302051249814811752
      // 336: lload 2
      // 337: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33c: athrow
      // 33d: ifne 359
      // 340: goto 34d
      // 343: ldc2_w 5302051249814811752
      // 346: lload 2
      // 347: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34c: athrow
      // 34d: bipush 3
      // 34e: bipush 1
      // 34f: ishr
      // 350: dup
      // 351: dup
      // 352: pop2
      // 353: dup
      // 354: istore 5
      // 356: goto 913
      // 359: iload 6
      // 35b: aload 11
      // 35d: ldc2_w 5302304229083219118
      // 360: lload 2
      // 361: invokedynamic d (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 366: bipush 5
      // 367: bipush 2
      // 368: ishr
      // 369: dup
      // 36a: dup
      // 36b: pop2
      // 36c: iadd
      // 36d: iadd
      // 36e: istore 6
      // 370: bipush 3
      // 371: bipush 2
      // 372: ishr
      // 373: bipush 1
      // 374: dup
      // 375: pop2
      // 376: istore 12
      // 378: bipush 3
      // 379: bipush 3
      // 37a: ixor
      // 37b: bipush 1
      // 37c: dup
      // 37d: pop2
      // 37e: istore 13
      // 380: aload 7
      // 382: astore 14
      // 384: bipush 3
      // 385: bipush 5
      // 386: iand
      // 387: dup
      // 388: dup
      // 389: pop2
      // 38a: dup
      // 38b: istore 15
      // 38d: aload 10
      // 38f: arraylength
      // 390: aload 0
      // 391: ldc "["
      // 393: ldc2_w 5307187142185939769
      // 396: lload 2
      // 397: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39c: ldc2_w 5301102256350776908
      // 39f: lload 2
      // 3a0: invokedynamic d (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a5: ifeq 3cd
      // 3a8: bipush 3
      // 3a9: bipush 1
      // 3aa: ishr
      // 3ab: dup
      // 3ac: dup
      // 3ad: pop2
      // 3ae: aload 4
      // 3b0: ifnonnull 3ce
      // 3b3: goto 3c0
      // 3b6: ldc2_w 5302051249814811752
      // 3b9: lload 2
      // 3ba: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3bf: athrow
      // 3c0: goto 3d1
      // 3c3: ldc2_w 5302051249814811752
      // 3c6: lload 2
      // 3c7: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3cc: athrow
      // 3cd: bipush 0
      // 3ce: bipush 1
      // 3cf: dup
      // 3d0: pop2
      // 3d1: iadd
      // 3d2: aload 4
      // 3d4: ifnonnull 3f9
      // 3d7: if_icmpge 53e
      // 3da: goto 3e7
      // 3dd: ldc2_w 5302051249814811752
      // 3e0: lload 2
      // 3e1: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e6: athrow
      // 3e7: iload 15
      // 3e9: aload 10
      // 3eb: arraylength
      // 3ec: goto 3f9
      // 3ef: ldc2_w 5302051249814811752
      // 3f2: lload 2
      // 3f3: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f8: athrow
      // 3f9: if_icmplt 40b
      // 3fc: ldc ""
      // 3fe: goto 410
      // 401: ldc2_w 5302051249814811752
      // 404: lload 2
      // 405: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40a: athrow
      // 40b: aload 10
      // 40d: iload 15
      // 40f: aaload
      // 410: astore 16
      // 412: aload 14
      // 414: aload 16
      // 416: ldc2_w 5301194698798423123
      // 419: lload 2
      // 41a: invokedynamic d (Ljava/lang/Object;Ljava/lang/Object;JJ)Lorg/rusherhack/core/command/CommandData; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41f: dup
      // 420: astore 17
      // 422: aload 4
      // 424: ifnonnull 46e
      // 427: ifnull 45f
      // 42a: goto 437
      // 42d: ldc2_w 5302051249814811752
      // 430: lload 2
      // 431: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 436: athrow
      // 437: aload 17
      // 439: astore 14
      // 43b: iload 6
      // 43d: aload 16
      // 43f: ldc2_w 5302304229083219118
      // 442: lload 2
      // 443: invokedynamic d (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 448: bipush 2
      // 449: bipush 3
      // 44a: ixor
      // 44b: dup
      // 44c: dup
      // 44d: pop2
      // 44e: iadd
      // 44f: iadd
      // 450: istore 6
      // 452: bipush 4
      // 453: bipush 5
      // 454: ixor
      // 455: dup
      // 456: dup
      // 457: pop2
      // 458: istore 13
      // 45a: aload 4
      // 45c: ifnull 536
      // 45f: aload 14
      // 461: goto 46e
      // 464: ldc2_w 5302051249814811752
      // 467: lload 2
      // 468: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46d: athrow
      // 46e: ldc2_w 5303406272493225733
      // 471: lload 2
      // 472: invokedynamic d (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 477: ldc2_w 5305118767251302831
      // 47a: lload 2
      // 47b: invokedynamic d (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 480: astore 18
      // 482: aload 18
      // 484: ldc2_w 5303462278548459300
      // 487: lload 2
      // 488: invokedynamic d (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48d: ifeq 53e
      // 490: aload 18
      // 492: ldc2_w 5303088042286626497
      // 495: lload 2
      // 496: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49b: checkcast org/rusherhack/core/command/CommandData
      // 49e: dup
      // 49f: astore 19
      // 4a1: ldc2_w 5303006835067656590
      // 4a4: lload 2
      // 4a5: invokedynamic d (Ljava/lang/Object;JJ)[Ljava/lang/String; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4aa: dup
      // 4ab: astore 20
      // 4ad: arraylength
      // 4ae: istore 21
      // 4b0: bipush 3
      // 4b1: bipush 4
      // 4b2: iand
      // 4b3: bipush 1
      // 4b4: dup
      // 4b5: pop2
      // 4b6: dup
      // 4b7: aload 4
      // 4b9: ifnonnull a3a
      // 4bc: istore 22
      // 4be: iload 21
      // 4c0: if_icmpge 482
      // 4c3: aload 20
      // 4c5: iload 22
      // 4c7: aaload
      // 4c8: dup
      // 4c9: astore 23
      // 4cb: ldc2_w 5302263969311482856
      // 4ce: lload 2
      // 4cf: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d4: aload 16
      // 4d6: ldc2_w 5302263969311482856
      // 4d9: lload 2
      // 4da: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4df: ldc2_w 5308267865356793572
      // 4e2: lload 2
      // 4e3: invokedynamic d (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e8: aload 4
      // 4ea: ifnonnull 48d
      // 4ed: aload 4
      // 4ef: ifnonnull 533
      // 4f2: ifeq 52e
      // 4f5: goto 502
      // 4f8: ldc2_w 5302051249814811752
      // 4fb: lload 2
      // 4fc: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 501: athrow
      // 502: aload 1
      // 503: ldc2_w 5300827476409617332
      // 506: lload 2
      // 507: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50c: aload 23
      // 50e: ldc2_w 5302263969311482856
      // 511: lload 2
      // 512: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 517: ldc2_w 5304216067032906224
      // 51a: lload 2
      // 51b: invokedynamic d (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 520: bipush 5
      // 521: bipush 2
      // 522: ishr
      // 523: dup
      // 524: dup
      // 525: pop2
      // 526: istore 12
      // 528: pop
      // 529: aload 4
      // 52b: ifnull 482
      // 52e: iinc 22 1
      // 531: iload 22
      // 533: goto 4be
      // 536: iinc 15 1
      // 539: iload 15
      // 53b: goto 38d
      // 53e: iload 12
      // 540: aload 4
      // 542: ifnonnull 557
      // 545: ifeq 55a
      // 548: goto 555
      // 54b: ldc2_w 5302051249814811752
      // 54e: lload 2
      // 54f: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 554: athrow
      // 555: iload 5
      // 557: goto 913
      // 55a: aconst_null
      // 55b: astore 15
      // 55d: aload 1
      // 55e: ldc2_w 5308726265612718963
      // 561: lload 2
      // 562: invokedynamic ý (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_6C712C; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 567: ldc2_w 5308490634412021124
      // 56a: lload 2
      // 56b: invokedynamic d (Ljava/lang/Object;JJ)Lorg/rusherhack/core/command/processing/CommandProcessor; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 570: aload 1
      // 571: ldc2_w 5308726265612718963
      // 574: lload 2
      // 575: invokedynamic ý (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_6C712C; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57a: aload 0
      // 57b: ldc2_w 5306262470739512738
      // 57e: lload 2
      // 57f: invokedynamic d (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Lorg/rusherhack/core/command/processing/CommandProcessingSink; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 584: dup
      // 585: astore 15
      // 587: bipush 5
      // 588: bipush 2
      // 589: ishr
      // 58a: dup
      // 58b: dup
      // 58c: pop2
      // 58d: ldc2_w 5306759067106370357
      // 590: lload 2
      // 591: invokedynamic d (Ljava/lang/Object;ZJJ)Lorg/rusherhack/core/command/processing/CommandProcessingSink$ProcessedCommand; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 596: pop
      // 597: aload 15
      // 599: goto 5b6
      // 59c: astore 16
      // 59e: aload 16
      // 5a0: ldc2_w 5307423644727689995
      // 5a3: lload 2
      // 5a4: invokedynamic d (Ljava/lang/Object;JJ)Lorg/rusherhack/core/command/processing/CommandProcessingSink; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a9: dup
      // 5aa: astore 15
      // 5ac: goto 5b6
      // 5af: astore 16
      // 5b1: iload 5
      // 5b3: goto 913
      // 5b6: ldc2_w 5303982785299235691
      // 5b9: lload 2
      // 5ba: invokedynamic d (Ljava/lang/Object;JJ)Lorg/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5bf: dup
      // 5c0: astore 16
      // 5c2: aload 4
      // 5c4: ifnonnull 5f5
      // 5c7: ifnonnull 5f3
      // 5ca: goto 5d7
      // 5cd: ldc2_w 5302051249814811752
      // 5d0: lload 2
      // 5d1: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d6: athrow
      // 5d7: bipush 2
      // 5d8: bipush 3
      // 5d9: ixor
      // 5da: dup
      // 5db: dup
      // 5dc: pop2
      // 5dd: dup
      // 5de: istore 5
      // 5e0: aload 1
      // 5e1: bipush 4
      // 5e2: bipush 5
      // 5e3: ixor
      // 5e4: dup
      // 5e5: dup
      // 5e6: pop2
      // 5e7: ldc2_w 5301038976364111062
      // 5ea: lload 2
      // 5eb: invokedynamic Á (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f0: goto 913
      // 5f3: aload 16
      // 5f5: ldc2_w 5307723219562492186
      // 5f8: lload 2
      // 5f9: invokedynamic d (Ljava/lang/Object;JJ)Lorg/rusherhack/core/command/CommandData$MethodData; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5fe: astore 17
      // 600: iload 13
      // 602: aload 4
      // 604: ifnonnull 64c
      // 607: ifeq 69d
      // 60a: goto 617
      // 60d: ldc2_w 5302051249814811752
      // 610: lload 2
      // 611: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 616: athrow
      // 617: aload 0
      // 618: ldc_w "'"
      // 61b: ldc2_w 5304373365786545639
      // 61e: lload 2
      // 61f: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 624: aload 4
      // 626: ifnonnull 6b1
      // 629: goto 636
      // 62c: ldc2_w 5302051249814811752
      // 62f: lload 2
      // 630: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 635: athrow
      // 636: ldc2_w 5301102256350776908
      // 639: lload 2
      // 63a: invokedynamic d (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63f: goto 64c
      // 642: ldc2_w 5302051249814811752
      // 645: lload 2
      // 646: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64b: athrow
      // 64c: ifne 69d
      // 64f: iload 6
      // 651: bipush 3
      // 652: bipush 5
      // 653: iand
      // 654: dup
      // 655: dup
      // 656: pop2
      // 657: isub
      // 658: aload 0
      // 659: ldc2_w 5302304229083219118
      // 65c: lload 2
      // 65d: invokedynamic d (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 662: aload 4
      // 664: ifnonnull 698
      // 667: goto 674
      // 66a: ldc2_w 5302051249814811752
      // 66d: lload 2
      // 66e: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 673: athrow
      // 674: if_icmplt 69d
      // 677: goto 684
      // 67a: ldc2_w 5302051249814811752
      // 67d: lload 2
      // 67e: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 683: athrow
      // 684: bipush 3
      // 685: bipush 5
      // 686: iand
      // 687: dup
      // 688: dup
      // 689: pop2
      // 68a: dup
      // 68b: goto 698
      // 68e: ldc2_w 5302051249814811752
      // 691: lload 2
      // 692: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 697: athrow
      // 698: istore 5
      // 69a: goto 913
      // 69d: aload 0
      // 69e: iload 6
      // 6a0: bipush 4
      // 6a1: bipush 5
      // 6a2: ixor
      // 6a3: dup
      // 6a4: dup
      // 6a5: pop2
      // 6a6: isub
      // 6a7: ldc2_w 5301582360364491518
      // 6aa: lload 2
      // 6ab: invokedynamic d (Ljava/lang/Object;IJJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b0: dup
      // 6b1: astore 18
      // 6b3: bipush 3
      // 6b4: bipush 2
      // 6b5: ishr
      // 6b6: bipush 1
      // 6b7: dup
      // 6b8: pop2
      // 6b9: ldc2_w 5306871907820900604
      // 6bc: lload 2
      // 6bd: invokedynamic e (Ljava/lang/Object;ZJJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c2: bipush 3
      // 6c3: bipush 3
      // 6c4: ixor
      // 6c5: bipush 1
      // 6c6: dup
      // 6c7: pop2
      // 6c8: anewarray 118
      // 6cb: bipush 1
      // 6cc: dup
      // 6cd: pop2
      // 6ce: ldc2_w 5306589335429684051
      // 6d1: lload 2
      // 6d2: invokedynamic d (Ljava/lang/Object;Ljava/lang/Object;JJ)[Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d7: checkcast [Ljava/lang/String;
      // 6da: astore 19
      // 6dc: aload 17
      // 6de: ldc2_w 5301574621432634750
      // 6e1: lload 2
      // 6e2: invokedynamic d (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e7: astore 20
      // 6e9: aload 19
      // 6eb: arraylength
      // 6ec: aload 0
      // 6ed: ldc "["
      // 6ef: ldc2_w 5307187142185939769
      // 6f2: lload 2
      // 6f3: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f8: ldc2_w 5301102256350776908
      // 6fb: lload 2
      // 6fc: invokedynamic d (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 701: aload 4
      // 703: ifnonnull 72a
      // 706: ifeq 729
      // 709: goto 716
      // 70c: ldc2_w 5302051249814811752
      // 70f: lload 2
      // 710: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 715: athrow
      // 716: bipush 3
      // 717: bipush 1
      // 718: ishr
      // 719: dup
      // 71a: dup
      // 71b: pop2
      // 71c: goto 72d
      // 71f: ldc2_w 5302051249814811752
      // 722: lload 2
      // 723: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 728: athrow
      // 729: bipush 0
      // 72a: bipush 1
      // 72b: dup
      // 72c: pop2
      // 72d: iadd
      // 72e: dup
      // 72f: istore 21
      // 731: aload 20
      // 733: ldc2_w 5304964086713013332
      // 736: lload 2
      // 737: invokedynamic d (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73c: aload 4
      // 73e: ifnonnull 777
      // 741: if_icmple 760
      // 744: goto 751
      // 747: ldc2_w 5302051249814811752
      // 74a: lload 2
      // 74b: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 750: athrow
      // 751: iload 5
      // 753: goto 913
      // 756: ldc2_w 5302051249814811752
      // 759: lload 2
      // 75a: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75f: athrow
      // 760: aload 19
      // 762: aload 4
      // 764: ifnonnull 78b
      // 767: arraylength
      // 768: iload 21
      // 76a: goto 777
      // 76d: ldc2_w 5302051249814811752
      // 770: lload 2
      // 771: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 776: athrow
      // 777: if_icmpge 789
      // 77a: ldc ""
      // 77c: goto 795
      // 77f: ldc2_w 5302051249814811752
      // 782: lload 2
      // 783: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 788: athrow
      // 789: aload 19
      // 78b: iload 21
      // 78d: bipush 2
      // 78e: bipush 3
      // 78f: ixor
      // 790: dup
      // 791: dup
      // 792: pop2
      // 793: isub
      // 794: aaload
      // 795: astore 22
      // 797: aload 20
      // 799: iload 21
      // 79b: bipush 3
      // 79c: bipush 1
      // 79d: ishr
      // 79e: dup
      // 79f: dup
      // 7a0: pop2
      // 7a1: isub
      // 7a2: ldc2_w 5305869392457867346
      // 7a5: lload 2
      // 7a6: invokedynamic d (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7ab: checkcast org/rusherhack/core/command/CommandData$ArgumentData
      // 7ae: astore 23
      // 7b0: bipush 3
      // 7b1: bipush 2
      // 7b2: ishr
      // 7b3: bipush 1
      // 7b4: dup
      // 7b5: pop2
      // 7b6: dup
      // 7b7: istore 14
      // 7b9: iload 21
      // 7bb: bipush 3
      // 7bc: bipush 5
      // 7bd: iand
      // 7be: dup
      // 7bf: dup
      // 7c0: pop2
      // 7c1: isub
      // 7c2: if_icmpge 7f6
      // 7c5: iload 6
      // 7c7: aload 19
      // 7c9: iload 14
      // 7cb: aaload
      // 7cc: ldc2_w 5302304229083219118
      // 7cf: lload 2
      // 7d0: invokedynamic d (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d5: bipush 2
      // 7d6: bipush 3
      // 7d7: ixor
      // 7d8: dup
      // 7d9: dup
      // 7da: pop2
      // 7db: iinc 14 1
      // 7de: iadd
      // 7df: iadd
      // 7e0: istore 6
      // 7e2: iload 14
      // 7e4: aload 4
      // 7e6: ifnonnull 913
      // 7e9: goto 7b9
      // 7ec: ldc2_w 5302051249814811752
      // 7ef: lload 2
      // 7f0: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f5: athrow
      // 7f6: aload 1
      // 7f7: ldc2_w 5308726265612718963
      // 7fa: lload 2
      // 7fb: invokedynamic ý (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_6C712C; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 800: ldc2_w 5308490634412021124
      // 803: lload 2
      // 804: invokedynamic d (Ljava/lang/Object;JJ)Lorg/rusherhack/core/command/processing/CommandProcessor; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 809: aload 23
      // 80b: ldc2_w 5302363886153834206
      // 80e: lload 2
      // 80f: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/Class; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 814: ldc2_w 5304106899836668980
      // 817: lload 2
      // 818: invokedynamic d (Ljava/lang/Object;Ljava/lang/Object;JJ)Lorg/rusherhack/core/command/argument/parser/IArg; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 81d: dup
      // 81e: astore 14
      // 820: aload 4
      // 822: ifnonnull 846
      // 825: ifnonnull 844
      // 828: goto 835
      // 82b: ldc2_w 5302051249814811752
      // 82e: lload 2
      // 82f: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 834: athrow
      // 835: iload 5
      // 837: goto 913
      // 83a: ldc2_w 5302051249814811752
      // 83d: lload 2
      // 83e: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 843: athrow
      // 844: aload 14
      // 846: aload 15
      // 848: aload 23
      // 84a: aload 22
      // 84c: ldc_w "%"
      // 84f: ldc2_w 5304373365786545639
      // 852: lload 2
      // 853: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 858: ldc ""
      // 85a: ldc2_w 5303333612580009416
      // 85d: lload 2
      // 85e: invokedynamic d (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 863: ldc2_w 5306505964751932047
      // 866: lload 2
      // 867: invokedynamic d (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 86c: dup
      // 86d: astore 14
      // 86f: ldc2_w 5306931269513891212
      // 872: lload 2
      // 873: invokedynamic d (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 878: aload 4
      // 87a: ifnonnull 910
      // 87d: ifeq 8fb
      // 880: goto 88d
      // 883: ldc2_w 5302051249814811752
      // 886: lload 2
      // 887: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 88c: athrow
      // 88d: aload 22
      // 88f: aload 1
      // 890: ldc2_w 5307842557381728353
      // 893: lload 2
      // 894: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 899: aload 23
      // 89b: ldc2_w 5307402331509338435
      // 89e: lload 2
      // 89f: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8a4: ldc2_w 5304216067032906224
      // 8a7: lload 2
      // 8a8: invokedynamic d (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8ad: pop
      // 8ae: ldc2_w 5302511878913022145
      // 8b1: lload 2
      // 8b2: invokedynamic d (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8b7: aload 4
      // 8b9: ifnonnull 8f8
      // 8bc: goto 8c9
      // 8bf: ldc2_w 5302051249814811752
      // 8c2: lload 2
      // 8c3: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8c8: athrow
      // 8c9: ifne 911
      // 8cc: goto 8d9
      // 8cf: ldc2_w 5302051249814811752
      // 8d2: lload 2
      // 8d3: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8d8: athrow
      // 8d9: iload 5
      // 8db: aload 1
      // 8dc: bipush 3
      // 8dd: bipush 5
      // 8de: iand
      // 8df: dup
      // 8e0: dup
      // 8e1: pop2
      // 8e2: ldc2_w 5301038976364111062
      // 8e5: lload 2
      // 8e6: invokedynamic Á (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8eb: goto 8f8
      // 8ee: ldc2_w 5302051249814811752
      // 8f1: lload 2
      // 8f2: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f7: athrow
      // 8f8: goto 913
      // 8fb: aload 1
      // 8fc: ldc2_w 5300827476409617332
      // 8ff: lload 2
      // 900: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 905: aload 14
      // 907: ldc2_w 5305312591043793743
      // 90a: lload 2
      // 90b: invokedynamic d (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 910: pop
      // 911: iload 5
      // 913: ifeq a08
      // 916: aload 1
      // 917: ldc2_w 5308726265612718963
      // 91a: lload 2
      // 91b: invokedynamic ý (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_6C712C; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 920: ldc2_w 5308490634412021124
      // 923: lload 2
      // 924: invokedynamic d (Ljava/lang/Object;JJ)Lorg/rusherhack/core/command/processing/CommandProcessor; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 929: aload 1
      // 92a: ldc2_w 5308726265612718963
      // 92d: lload 2
      // 92e: invokedynamic ý (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_6C712C; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 933: aload 0
      // 934: ldc2_w 5306262470739512738
      // 937: lload 2
      // 938: invokedynamic d (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Lorg/rusherhack/core/command/processing/CommandProcessingSink; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 93d: astore 10
      // 93f: new org/rusherhack/core/command/exceptions/BadSyntaxException
      // 942: dup
      // 943: sipush 15992
      // 946: ldc2_w 1749218708661331702
      // 949: lload 2
      // 94a: lxor
      // 94b: pop2
      // 94c: pop
      // 94d: ldc_w "dummy"
      // 950: ldc2_w 5307187142185939769
      // 953: lload 2
      // 954: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 959: aload 10
      // 95b: invokespecial org/rusherhack/core/command/exceptions/BadSyntaxException.<init> (Ljava/lang/String;Lorg/rusherhack/core/command/processing/CommandProcessingSink;)V
      // 95e: athrow
      // 95f: astore 10
      // 961: aload 7
      // 963: bipush 1
      // 964: dup
      // 965: pop2
      // 966: bipush 4
      // 967: bipush 5
      // 968: ixor
      // 969: dup
      // 96a: dup_x1
      // 96b: dup
      // 96c: pop2
      // 96d: ldc2_w 5305936717311375041
      // 970: lload 2
      // 971: invokedynamic e (Ljava/lang/Object;ZZJJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 976: astore 11
      // 978: iload 9
      // 97a: aload 4
      // 97c: ifnonnull a07
      // 97f: ifeq 9e5
      // 982: goto 98f
      // 985: ldc2_w 5302051249814811752
      // 988: lload 2
      // 989: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 98e: athrow
      // 98f: aload 0
      // 990: astore 12
      // 992: aload 11
      // 994: ldc2_w 5305983654722184414
      // 997: lload 2
      // 998: invokedynamic d (Ljava/lang/Object;JJ)Ljava/util/stream/Stream; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 99d: aload 12
      // 99f: invokedynamic test (Ljava/lang/String;)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, org/rusherhack/client/impl/C_DBFDE9.lambda$updateSuggestions$0 (Ljava/lang/String;Ljava/lang/String;)Z, (Ljava/lang/String;)Z ]
      // 9a4: ldc2_w 5307693420024665647
      // 9a7: lload 2
      // 9a8: invokedynamic d (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9ad: dup
      // 9ae: istore 13
      // 9b0: aload 4
      // 9b2: ifnonnull a07
      // 9b5: ifeq 9e5
      // 9b8: goto 9c5
      // 9bb: ldc2_w 5302051249814811752
      // 9be: lload 2
      // 9bf: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9c4: athrow
      // 9c5: aload 11
      // 9c7: aload 12
      // 9c9: invokedynamic test (Ljava/lang/String;)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, org/rusherhack/client/impl/C_DBFDE9.lambda$updateSuggestions$1 (Ljava/lang/String;Ljava/lang/String;)Z, (Ljava/lang/String;)Z ]
      // 9ce: ldc2_w 5301783685206332015
      // 9d1: lload 2
      // 9d2: invokedynamic d (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9d7: pop
      // 9d8: goto 9e5
      // 9db: ldc2_w 5302051249814811752
      // 9de: lload 2
      // 9df: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9e4: athrow
      // 9e5: aload 1
      // 9e6: ldc2_w 5307842557381728353
      // 9e9: lload 2
      // 9ea: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9ef: aload 11
      // 9f1: ldc2_w 5305312591043793743
      // 9f4: lload 2
      // 9f5: invokedynamic d (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9fa: aload 8
      // 9fc: ldc2_w 5302304229083219118
      // 9ff: lload 2
      // a00: invokedynamic d (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a05: istore 6
      // a07: pop
      // a08: aload 1
      // a09: ldc2_w 5300827476409617332
      // a0c: lload 2
      // a0d: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a12: invokedynamic compare ()Ljava/util/Comparator; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;Ljava/lang/Object;)I, java/lang/String.compareTo (Ljava/lang/String;)I, (Ljava/lang/String;Ljava/lang/String;)I ]
      // a17: ldc2_w 5308627807731054388
      // a1a: lload 2
      // a1b: invokedynamic d (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a20: aload 1
      // a21: ldc2_w 5307842557381728353
      // a24: lload 2
      // a25: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a2a: invokedynamic compare ()Ljava/util/Comparator; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;Ljava/lang/Object;)I, java/lang/String.compareTo (Ljava/lang/String;)I, (Ljava/lang/String;Ljava/lang/String;)I ]
      // a2f: ldc2_w 5308627807731054388
      // a32: lload 2
      // a33: invokedynamic d (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a38: bipush 5
      // a39: bipush 3
      // a3a: ishr
      // a3b: aload 1
      // a3c: dup_x1
      // a3d: iload 6
      // a3f: ldc2_w 5307296406287678275
      // a42: lload 2
      // a43: invokedynamic Á (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a48: bipush 1
      // a49: dup
      // a4a: pop2
      // a4b: ldc2_w 5302458096674431497
      // a4e: lload 2
      // a4f: invokedynamic Á (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a54: return
   }

   public boolean ō(class_342 param1, int param2, int param3, int param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_DBFDE9.a J
      // 003: ldc2_w 58479825552062
      // 006: lxor
      // 007: lstore 5
      // 009: ldc2_w 5353417241221839226
      // 00c: lload 5
      // 00e: pop2
      // 00f: pop2
      // 010: invokestatic org/rusherhack/client/impl/C_6C712C.ś ()[I
      // 013: astore 7
      // 015: aload 0
      // 016: iload 3
      // 017: istore 0
      // 018: astore 3
      // 019: aload 3
      // 01a: ldc2_w 5351832211958188932
      // 01d: lload 5
      // 01f: pop2
      // 020: pop2
      // 021: invokevirtual org/rusherhack/client/impl/C_DBFDE9.Ɯ ()Z
      // 024: aload 7
      // 026: ifnonnull 4f0
      // 029: ifeq 4ef
      // 02c: goto 03d
      // 02f: ldc2_w 5365898341713885067
      // 032: lload 5
      // 034: pop2
      // 035: pop2
      // 036: checkcast java/lang/Throwable
      // 039: invokestatic org/rusherhack/client/impl/C_DBFDE9.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 03c: athrow
      // 03d: iload 2
      // 03e: aload 7
      // 040: ifnonnull 4f0
      // 043: goto 054
      // 046: ldc2_w 5365898341713885067
      // 049: lload 5
      // 04b: pop2
      // 04c: pop2
      // 04d: checkcast java/lang/Throwable
      // 050: invokestatic org/rusherhack/client/impl/C_DBFDE9.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 053: athrow
      // 054: lookupswitch 1179 3 258 675 264 50 265 370
      // 078: ldc2_w 5365898341713885067
      // 07b: lload 5
      // 07d: pop2
      // 07e: pop2
      // 07f: checkcast java/lang/Throwable
      // 082: invokestatic org/rusherhack/client/impl/C_DBFDE9.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 085: athrow
      // 086: aload 3
      // 087: dup
      // 088: dup
      // 089: ldc2_w 5365253982425604586
      // 08c: lload 5
      // 08e: pop2
      // 08f: pop2
      // 090: getfield org/rusherhack/client/impl/C_DBFDE9.Ӌ I
      // 093: bipush 3
      // 094: bipush 5
      // 095: iand
      // 096: dup
      // 097: dup
      // 098: pop2
      // 099: iadd
      // 09a: ldc2_w 5365253982425604586
      // 09d: lload 5
      // 09f: pop2
      // 0a0: pop2
      // 0a1: putfield org/rusherhack/client/impl/C_DBFDE9.Ӌ I
      // 0a4: aload 7
      // 0a6: ifnonnull 13e
      // 0a9: goto 0ba
      // 0ac: ldc2_w 5365898341713885067
      // 0af: lload 5
      // 0b1: pop2
      // 0b2: pop2
      // 0b3: checkcast java/lang/Throwable
      // 0b6: invokestatic org/rusherhack/client/impl/C_DBFDE9.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0b9: athrow
      // 0ba: ldc2_w 5365253982425604586
      // 0bd: lload 5
      // 0bf: pop2
      // 0c0: pop2
      // 0c1: getfield org/rusherhack/client/impl/C_DBFDE9.Ӌ I
      // 0c4: aload 3
      // 0c5: ldc2_w 5367842338832667191
      // 0c8: lload 5
      // 0ca: pop2
      // 0cb: pop2
      // 0cc: invokevirtual org/rusherhack/client/impl/C_DBFDE9.N ()Ljava/util/List;
      // 0cf: ldc2_w 5367216684869212087
      // 0d2: lload 5
      // 0d4: pop2
      // 0d5: pop2
      // 0d6: invokeinterface java/util/List.size ()I 1
      // 0db: if_icmplt 12c
      // 0de: goto 0ef
      // 0e1: ldc2_w 5365898341713885067
      // 0e4: lload 5
      // 0e6: pop2
      // 0e7: pop2
      // 0e8: checkcast java/lang/Throwable
      // 0eb: invokestatic org/rusherhack/client/impl/C_DBFDE9.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0ee: athrow
      // 0ef: aload 3
      // 0f0: dup
      // 0f1: bipush 3
      // 0f2: bipush 2
      // 0f3: ishr
      // 0f4: bipush 1
      // 0f5: dup
      // 0f6: pop2
      // 0f7: ldc2_w 5365253982425604586
      // 0fa: lload 5
      // 0fc: pop2
      // 0fd: pop2
      // 0fe: putfield org/rusherhack/client/impl/C_DBFDE9.Ӌ I
      // 101: ldc2_w 5367527192196471260
      // 104: lload 5
      // 106: pop2
      // 107: pop2
      // 108: getfield org/rusherhack/client/impl/C_DBFDE9.Ʃ Lorg/rusherhack/client/api/utils/objects/Scrollbar;
      // 10b: dconst_0
      // 10c: ldc2_w 5365542074399852881
      // 10f: lload 5
      // 111: pop2
      // 112: pop2
      // 113: invokevirtual org/rusherhack/client/api/utils/objects/Scrollbar.setScrollOffset (D)V
      // 116: aload 7
      // 118: ifnull 16b
      // 11b: goto 12c
      // 11e: ldc2_w 5365898341713885067
      // 121: lload 5
      // 123: pop2
      // 124: pop2
      // 125: checkcast java/lang/Throwable
      // 128: invokestatic org/rusherhack/client/impl/C_DBFDE9.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 12b: athrow
      // 12c: aload 3
      // 12d: goto 13e
      // 130: ldc2_w 5365898341713885067
      // 133: lload 5
      // 135: pop2
      // 136: pop2
      // 137: checkcast java/lang/Throwable
      // 13a: invokestatic org/rusherhack/client/impl/C_DBFDE9.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 13d: athrow
      // 13e: ldc2_w 5367527192196471260
      // 141: lload 5
      // 143: pop2
      // 144: pop2
      // 145: getfield org/rusherhack/client/impl/C_DBFDE9.Ʃ Lorg/rusherhack/client/api/utils/objects/Scrollbar;
      // 148: aload 3
      // 149: ldc2_w 5365192784112302295
      // 14c: lload 5
      // 14e: pop2
      // 14f: pop2
      // 150: invokevirtual org/rusherhack/client/impl/C_DBFDE9.getFontRenderer ()Lorg/rusherhack/client/api/render/font/IFontRenderer;
      // 153: ldc2_w 5352543053923508227
      // 156: lload 5
      // 158: pop2
      // 159: pop2
      // 15a: invokeinterface org/rusherhack/client/api/render/font/IFontRenderer.getFontHeight ()D 1
      // 15f: dconst_1
      // 160: dadd
      // 161: ldc2_w 5367263449501008896
      // 164: lload 5
      // 166: pop2
      // 167: pop2
      // 168: invokevirtual org/rusherhack/client/api/utils/objects/Scrollbar.scroll (D)V
      // 16b: bipush 1
      // 16c: dup
      // 16d: dup
      // 16e: pop2
      // 16f: ldc2_w 5368075949893268202
      // 172: lload 5
      // 174: pop2
      // 175: pop2
      // 176: putstatic org/rusherhack/client/impl/C_57D73D.ҧ Z
      // 179: aload 1
      // 17a: ldc2_w 5368169991328321489
      // 17d: lload 5
      // 17f: pop2
      // 180: pop2
      // 181: invokevirtual net/minecraft/class_342.method_1882 ()Ljava/lang/String;
      // 184: bipush 3
      // 185: bipush 4
      // 186: iand
      // 187: bipush 1
      // 188: dup
      // 189: pop2
      // 18a: aload 3
      // 18b: ldc2_w 5351514887756314784
      // 18e: lload 5
      // 190: pop2
      // 191: pop2
      // 192: getfield org/rusherhack/client/impl/C_DBFDE9.Ȗ I
      // 195: ldc2_w 5367418722004032972
      // 198: lload 5
      // 19a: pop2
      // 19b: pop2
      // 19c: invokevirtual java/lang/String.substring (II)Ljava/lang/String;
      // 19f: aload 3
      // 1a0: ldc2_w 5351342175583275594
      // 1a3: lload 5
      // 1a5: pop2
      // 1a6: pop2
      // 1a7: invokevirtual org/rusherhack/client/impl/C_DBFDE9.ь ()Ljava/lang/String;
      // 1aa: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 1af: astore 0
      // 1b0: bipush 3
      // 1b1: bipush 5
      // 1b2: iand
      // 1b3: aload 1
      // 1b4: aload 0
      // 1b5: ldc2_w 5352018781544675927
      // 1b8: lload 5
      // 1ba: pop2
      // 1bb: pop2
      // 1bc: checkcast java/lang/String
      // 1bf: invokevirtual net/minecraft/class_342.method_1852 (Ljava/lang/String;)V
      // 1c2: bipush 1
      // 1c3: dup
      // 1c4: pop2
      // 1c5: ireturn
      // 1c6: aload 3
      // 1c7: dup
      // 1c8: dup
      // 1c9: ldc2_w 5365253982425604586
      // 1cc: lload 5
      // 1ce: pop2
      // 1cf: pop2
      // 1d0: getfield org/rusherhack/client/impl/C_DBFDE9.Ӌ I
      // 1d3: bipush 3
      // 1d4: bipush 1
      // 1d5: ishr
      // 1d6: dup
      // 1d7: dup
      // 1d8: pop2
      // 1d9: isub
      // 1da: ldc2_w 5365253982425604586
      // 1dd: lload 5
      // 1df: pop2
      // 1e0: pop2
      // 1e1: putfield org/rusherhack/client/impl/C_DBFDE9.Ӌ I
      // 1e4: ldc2_w 5365253982425604586
      // 1e7: lload 5
      // 1e9: pop2
      // 1ea: pop2
      // 1eb: getfield org/rusherhack/client/impl/C_DBFDE9.Ӌ I
      // 1ee: aload 3
      // 1ef: swap
      // 1f0: aload 7
      // 1f2: ifnonnull 238
      // 1f5: ifge 26b
      // 1f8: goto 209
      // 1fb: ldc2_w 5365898341713885067
      // 1fe: lload 5
      // 200: pop2
      // 201: pop2
      // 202: checkcast java/lang/Throwable
      // 205: invokestatic org/rusherhack/client/impl/C_DBFDE9.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 208: athrow
      // 209: aload 3
      // 20a: ldc2_w 5367842338832667191
      // 20d: lload 5
      // 20f: pop2
      // 210: pop2
      // 211: invokevirtual org/rusherhack/client/impl/C_DBFDE9.N ()Ljava/util/List;
      // 214: ldc2_w 5367216684869212087
      // 217: lload 5
      // 219: pop2
      // 21a: pop2
      // 21b: invokeinterface java/util/List.size ()I 1
      // 220: bipush 3
      // 221: bipush 5
      // 222: iand
      // 223: dup
      // 224: dup
      // 225: pop2
      // 226: isub
      // 227: goto 238
      // 22a: ldc2_w 5365898341713885067
      // 22d: lload 5
      // 22f: pop2
      // 230: pop2
      // 231: checkcast java/lang/Throwable
      // 234: invokestatic org/rusherhack/client/impl/C_DBFDE9.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 237: athrow
      // 238: ldc2_w 5365253982425604586
      // 23b: lload 5
      // 23d: pop2
      // 23e: pop2
      // 23f: putfield org/rusherhack/client/impl/C_DBFDE9.Ӌ I
      // 242: aload 3
      // 243: ldc2_w 5367527192196471260
      // 246: lload 5
      // 248: pop2
      // 249: pop2
      // 24a: getfield org/rusherhack/client/impl/C_DBFDE9.Ʃ Lorg/rusherhack/client/api/utils/objects/Scrollbar;
      // 24d: aload 3
      // 24e: bipush 2
      // 24f: bipush 3
      // 250: ixor
      // 251: dup
      // 252: dup
      // 253: pop2
      // 254: ldc2_w 5365100300984748528
      // 257: lload 5
      // 259: pop2
      // 25a: pop2
      // 25b: invokevirtual org/rusherhack/client/impl/C_DBFDE9.ͽ (Z)D
      // 25e: ldc2_w 5365542074399852881
      // 261: lload 5
      // 263: pop2
      // 264: pop2
      // 265: invokevirtual org/rusherhack/client/api/utils/objects/Scrollbar.setScrollOffset (D)V
      // 268: goto 299
      // 26b: ldc2_w 5367527192196471260
      // 26e: lload 5
      // 270: pop2
      // 271: pop2
      // 272: getfield org/rusherhack/client/impl/C_DBFDE9.Ʃ Lorg/rusherhack/client/api/utils/objects/Scrollbar;
      // 275: aload 3
      // 276: ldc2_w 5365192784112302295
      // 279: lload 5
      // 27b: pop2
      // 27c: pop2
      // 27d: invokevirtual org/rusherhack/client/impl/C_DBFDE9.getFontRenderer ()Lorg/rusherhack/client/api/render/font/IFontRenderer;
      // 280: ldc2_w 5352543053923508227
      // 283: lload 5
      // 285: pop2
      // 286: pop2
      // 287: invokeinterface org/rusherhack/client/api/render/font/IFontRenderer.getFontHeight ()D 1
      // 28c: dconst_1
      // 28d: dadd
      // 28e: dneg
      // 28f: ldc2_w 5367263449501008896
      // 292: lload 5
      // 294: pop2
      // 295: pop2
      // 296: invokevirtual org/rusherhack/client/api/utils/objects/Scrollbar.scroll (D)V
      // 299: bipush 1
      // 29a: dup
      // 29b: dup
      // 29c: pop2
      // 29d: ldc2_w 5368075949893268202
      // 2a0: lload 5
      // 2a2: pop2
      // 2a3: pop2
      // 2a4: putstatic org/rusherhack/client/impl/C_57D73D.ҧ Z
      // 2a7: aload 1
      // 2a8: ldc2_w 5368169991328321489
      // 2ab: lload 5
      // 2ad: pop2
      // 2ae: pop2
      // 2af: invokevirtual net/minecraft/class_342.method_1882 ()Ljava/lang/String;
      // 2b2: bipush 3
      // 2b3: bipush 2
      // 2b4: ishr
      // 2b5: bipush 1
      // 2b6: dup
      // 2b7: pop2
      // 2b8: aload 3
      // 2b9: ldc2_w 5351514887756314784
      // 2bc: lload 5
      // 2be: pop2
      // 2bf: pop2
      // 2c0: getfield org/rusherhack/client/impl/C_DBFDE9.Ȗ I
      // 2c3: ldc2_w 5367418722004032972
      // 2c6: lload 5
      // 2c8: pop2
      // 2c9: pop2
      // 2ca: invokevirtual java/lang/String.substring (II)Ljava/lang/String;
      // 2cd: aload 3
      // 2ce: ldc2_w 5351342175583275594
      // 2d1: lload 5
      // 2d3: pop2
      // 2d4: pop2
      // 2d5: invokevirtual org/rusherhack/client/impl/C_DBFDE9.ь ()Ljava/lang/String;
      // 2d8: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 2dd: astore 0
      // 2de: bipush 3
      // 2df: bipush 5
      // 2e0: iand
      // 2e1: aload 1
      // 2e2: aload 0
      // 2e3: ldc2_w 5352018781544675927
      // 2e6: lload 5
      // 2e8: pop2
      // 2e9: pop2
      // 2ea: checkcast java/lang/String
      // 2ed: invokevirtual net/minecraft/class_342.method_1852 (Ljava/lang/String;)V
      // 2f0: bipush 1
      // 2f1: dup
      // 2f2: pop2
      // 2f3: ireturn
      // 2f4: goto 2f8
      // 2f7: aload 3
      // 2f8: bipush 0
      // 2f9: ifne 2f4
      // 2fc: ldc2_w 5353114431119580034
      // 2ff: lload 5
      // 301: pop2
      // 302: pop2
      // 303: getfield org/rusherhack/client/impl/C_DBFDE9.Ą Ljava/util/List;
      // 306: ldc2_w 5351730215798165103
      // 309: lload 5
      // 30b: pop2
      // 30c: pop2
      // 30d: invokeinterface java/util/List.isEmpty ()Z 1
      // 312: aload 7
      // 314: ifnonnull 353
      // 317: goto 328
      // 31a: ldc2_w 5365898341713885067
      // 31d: lload 5
      // 31f: pop2
      // 320: pop2
      // 321: checkcast java/lang/Throwable
      // 324: invokestatic org/rusherhack/client/impl/C_DBFDE9.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 327: athrow
      // 328: ifne 354
      // 32b: goto 33c
      // 32e: ldc2_w 5365898341713885067
      // 331: lload 5
      // 333: pop2
      // 334: pop2
      // 335: checkcast java/lang/Throwable
      // 338: invokestatic org/rusherhack/client/impl/C_DBFDE9.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 33b: athrow
      // 33c: bipush 3
      // 33d: bipush 5
      // 33e: iand
      // 33f: dup
      // 340: dup
      // 341: pop2
      // 342: goto 353
      // 345: ldc2_w 5365898341713885067
      // 348: lload 5
      // 34a: pop2
      // 34b: pop2
      // 34c: checkcast java/lang/Throwable
      // 34f: invokestatic org/rusherhack/client/impl/C_DBFDE9.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 352: athrow
      // 353: ireturn
      // 354: aload 1
      // 355: ldc2_w 5368169991328321489
      // 358: lload 5
      // 35a: pop2
      // 35b: pop2
      // 35c: invokevirtual net/minecraft/class_342.method_1882 ()Ljava/lang/String;
      // 35f: dup
      // 360: astore 0
      // 361: bipush 3
      // 362: bipush 4
      // 363: iand
      // 364: bipush 1
      // 365: dup
      // 366: pop2
      // 367: aload 3
      // 368: ldc2_w 5351514887756314784
      // 36b: lload 5
      // 36d: pop2
      // 36e: pop2
      // 36f: getfield org/rusherhack/client/impl/C_DBFDE9.Ȗ I
      // 372: ldc2_w 5367418722004032972
      // 375: lload 5
      // 377: pop2
      // 378: pop2
      // 379: invokevirtual java/lang/String.substring (II)Ljava/lang/String;
      // 37c: aload 3
      // 37d: ldc2_w 5351342175583275594
      // 380: lload 5
      // 382: pop2
      // 383: pop2
      // 384: invokevirtual org/rusherhack/client/impl/C_DBFDE9.ь ()Ljava/lang/String;
      // 387: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 38c: astore 4
      // 38e: bipush 4
      // 38f: bipush 5
      // 390: ixor
      // 391: dup
      // 392: dup
      // 393: pop2
      // 394: ldc2_w 5368075949893268202
      // 397: lload 5
      // 399: pop2
      // 39a: pop2
      // 39b: putstatic org/rusherhack/client/impl/C_57D73D.ҧ Z
      // 39e: aload 0
      // 39f: aload 4
      // 3a1: ldc2_w 5352151762207081959
      // 3a4: lload 5
      // 3a6: pop2
      // 3a7: pop2
      // 3a8: checkcast java/lang/String
      // 3ab: invokevirtual java/lang/String.equalsIgnoreCase (Ljava/lang/String;)Z
      // 3ae: aload 7
      // 3b0: ifnonnull 4ee
      // 3b3: ifeq 4d8
      // 3b6: goto 3c7
      // 3b9: ldc2_w 5365898341713885067
      // 3bc: lload 5
      // 3be: pop2
      // 3bf: pop2
      // 3c0: checkcast java/lang/Throwable
      // 3c3: invokestatic org/rusherhack/client/impl/C_DBFDE9.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 3c6: athrow
      // 3c7: aload 3
      // 3c8: dup
      // 3c9: dup
      // 3ca: ldc2_w 5365253982425604586
      // 3cd: lload 5
      // 3cf: pop2
      // 3d0: pop2
      // 3d1: getfield org/rusherhack/client/impl/C_DBFDE9.Ӌ I
      // 3d4: bipush 5
      // 3d5: bipush 2
      // 3d6: ishr
      // 3d7: dup
      // 3d8: dup
      // 3d9: pop2
      // 3da: iadd
      // 3db: ldc2_w 5365253982425604586
      // 3de: lload 5
      // 3e0: pop2
      // 3e1: pop2
      // 3e2: putfield org/rusherhack/client/impl/C_DBFDE9.Ӌ I
      // 3e5: aload 7
      // 3e7: ifnonnull 46a
      // 3ea: goto 3fb
      // 3ed: ldc2_w 5365898341713885067
      // 3f0: lload 5
      // 3f2: pop2
      // 3f3: pop2
      // 3f4: checkcast java/lang/Throwable
      // 3f7: invokestatic org/rusherhack/client/impl/C_DBFDE9.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 3fa: athrow
      // 3fb: ldc2_w 5365253982425604586
      // 3fe: lload 5
      // 400: pop2
      // 401: pop2
      // 402: getfield org/rusherhack/client/impl/C_DBFDE9.Ӌ I
      // 405: aload 3
      // 406: ldc2_w 5367842338832667191
      // 409: lload 5
      // 40b: pop2
      // 40c: pop2
      // 40d: invokevirtual org/rusherhack/client/impl/C_DBFDE9.N ()Ljava/util/List;
      // 410: ldc2_w 5367216684869212087
      // 413: lload 5
      // 415: pop2
      // 416: pop2
      // 417: invokeinterface java/util/List.size ()I 1
      // 41c: if_icmplt 469
      // 41f: goto 430
      // 422: ldc2_w 5365898341713885067
      // 425: lload 5
      // 427: pop2
      // 428: pop2
      // 429: checkcast java/lang/Throwable
      // 42c: invokestatic org/rusherhack/client/impl/C_DBFDE9.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 42f: athrow
      // 430: aload 0
      // 431: aload 3
      // 432: dup
      // 433: bipush 3
      // 434: bipush 3
      // 435: ixor
      // 436: bipush 1
      // 437: dup
      // 438: pop2
      // 439: ldc2_w 5365253982425604586
      // 43c: lload 5
      // 43e: pop2
      // 43f: pop2
      // 440: putfield org/rusherhack/client/impl/C_DBFDE9.Ӌ I
      // 443: ldc2_w 5367527192196471260
      // 446: lload 5
      // 448: pop2
      // 449: pop2
      // 44a: getfield org/rusherhack/client/impl/C_DBFDE9.Ʃ Lorg/rusherhack/client/api/utils/objects/Scrollbar;
      // 44d: dconst_0
      // 44e: ldc2_w 5365542074399852881
      // 451: lload 5
      // 453: pop2
      // 454: pop2
      // 455: invokevirtual org/rusherhack/client/api/utils/objects/Scrollbar.setScrollOffset (D)V
      // 458: goto 498
      // 45b: ldc2_w 5365898341713885067
      // 45e: lload 5
      // 460: pop2
      // 461: pop2
      // 462: checkcast java/lang/Throwable
      // 465: invokestatic org/rusherhack/client/impl/C_DBFDE9.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 468: athrow
      // 469: aload 3
      // 46a: ldc2_w 5367527192196471260
      // 46d: lload 5
      // 46f: pop2
      // 470: pop2
      // 471: getfield org/rusherhack/client/impl/C_DBFDE9.Ʃ Lorg/rusherhack/client/api/utils/objects/Scrollbar;
      // 474: aload 3
      // 475: ldc2_w 5365192784112302295
      // 478: lload 5
      // 47a: pop2
      // 47b: pop2
      // 47c: invokevirtual org/rusherhack/client/impl/C_DBFDE9.getFontRenderer ()Lorg/rusherhack/client/api/render/font/IFontRenderer;
      // 47f: ldc2_w 5352543053923508227
      // 482: lload 5
      // 484: pop2
      // 485: pop2
      // 486: invokeinterface org/rusherhack/client/api/render/font/IFontRenderer.getFontHeight ()D 1
      // 48b: dconst_1
      // 48c: dadd
      // 48d: ldc2_w 5367263449501008896
      // 490: lload 5
      // 492: pop2
      // 493: pop2
      // 494: invokevirtual org/rusherhack/client/api/utils/objects/Scrollbar.scroll (D)V
      // 497: aload 0
      // 498: bipush 0
      // 499: bipush 1
      // 49a: dup
      // 49b: pop2
      // 49c: aload 3
      // 49d: ldc2_w 5351514887756314784
      // 4a0: lload 5
      // 4a2: pop2
      // 4a3: pop2
      // 4a4: getfield org/rusherhack/client/impl/C_DBFDE9.Ȗ I
      // 4a7: ldc2_w 5367418722004032972
      // 4aa: lload 5
      // 4ac: pop2
      // 4ad: pop2
      // 4ae: invokevirtual java/lang/String.substring (II)Ljava/lang/String;
      // 4b1: aload 3
      // 4b2: ldc2_w 5351342175583275594
      // 4b5: lload 5
      // 4b7: pop2
      // 4b8: pop2
      // 4b9: invokevirtual org/rusherhack/client/impl/C_DBFDE9.ь ()Ljava/lang/String;
      // 4bc: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 4c1: astore 0
      // 4c2: bipush 2
      // 4c3: bipush 3
      // 4c4: ixor
      // 4c5: aload 1
      // 4c6: aload 0
      // 4c7: ldc2_w 5352018781544675927
      // 4ca: lload 5
      // 4cc: pop2
      // 4cd: pop2
      // 4ce: checkcast java/lang/String
      // 4d1: invokevirtual net/minecraft/class_342.method_1852 (Ljava/lang/String;)V
      // 4d4: bipush 1
      // 4d5: dup
      // 4d6: pop2
      // 4d7: ireturn
      // 4d8: aload 1
      // 4d9: aload 4
      // 4db: ldc2_w 5352018781544675927
      // 4de: lload 5
      // 4e0: pop2
      // 4e1: pop2
      // 4e2: checkcast java/lang/String
      // 4e5: invokevirtual net/minecraft/class_342.method_1852 (Ljava/lang/String;)V
      // 4e8: bipush 3
      // 4e9: bipush 1
      // 4ea: ishr
      // 4eb: dup
      // 4ec: dup
      // 4ed: pop2
      // 4ee: ireturn
      // 4ef: iload 2
      // 4f0: sipush 3811
      // 4f3: ldc2_w 2981386693900156451
      // 4f6: lload 5
      // 4f8: lxor
      // 4f9: invokedynamic k (IJ)I bsm=org/rusherhack/client/impl/C_DBFDE9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4fe: bipush 1
      // 4ff: dup
      // 500: pop2
      // 501: aload 7
      // 503: ifnonnull 53d
      // 506: if_icmpeq 592
      // 509: goto 51a
      // 50c: ldc2_w 5365898341713885067
      // 50f: lload 5
      // 511: pop2
      // 512: pop2
      // 513: checkcast java/lang/Throwable
      // 516: invokestatic org/rusherhack/client/impl/C_DBFDE9.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 519: athrow
      // 51a: iload 2
      // 51b: sipush 10872
      // 51e: ldc2_w 3651343994947574462
      // 521: lload 5
      // 523: lxor
      // 524: invokedynamic k (IJ)I bsm=org/rusherhack/client/impl/C_DBFDE9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 529: bipush 1
      // 52a: dup
      // 52b: pop2
      // 52c: goto 53d
      // 52f: ldc2_w 5365898341713885067
      // 532: lload 5
      // 534: pop2
      // 535: pop2
      // 536: checkcast java/lang/Throwable
      // 539: invokestatic org/rusherhack/client/impl/C_DBFDE9.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 53c: athrow
      // 53d: aload 7
      // 53f: ifnonnull 579
      // 542: if_icmpeq 592
      // 545: goto 556
      // 548: ldc2_w 5365898341713885067
      // 54b: lload 5
      // 54d: pop2
      // 54e: pop2
      // 54f: checkcast java/lang/Throwable
      // 552: invokestatic org/rusherhack/client/impl/C_DBFDE9.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 555: athrow
      // 556: iload 2
      // 557: sipush 24473
      // 55a: ldc2_w 8615238874278424414
      // 55d: lload 5
      // 55f: lxor
      // 560: invokedynamic k (IJ)I bsm=org/rusherhack/client/impl/C_DBFDE9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 565: bipush 1
      // 566: dup
      // 567: pop2
      // 568: goto 579
      // 56b: ldc2_w 5365898341713885067
      // 56e: lload 5
      // 570: pop2
      // 571: pop2
      // 572: checkcast java/lang/Throwable
      // 575: invokestatic org/rusherhack/client/impl/C_DBFDE9.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 578: athrow
      // 579: aload 7
      // 57b: ifnonnull 5e6
      // 57e: if_icmpne 5d1
      // 581: goto 592
      // 584: ldc2_w 5365898341713885067
      // 587: lload 5
      // 589: pop2
      // 58a: pop2
      // 58b: checkcast java/lang/Throwable
      // 58e: invokestatic org/rusherhack/client/impl/C_DBFDE9.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 591: athrow
      // 592: aload 3
      // 593: dup
      // 594: ldc2_w 5364764728261380183
      // 597: lload 5
      // 599: pop2
      // 59a: pop2
      // 59b: getfield org/rusherhack/client/impl/C_DBFDE9.Ç Ljava/util/List;
      // 59e: ldc2_w 5366430180515982957
      // 5a1: lload 5
      // 5a3: pop2
      // 5a4: pop2
      // 5a5: invokeinterface java/util/List.clear ()V 1
      // 5aa: ldc2_w 5353114431119580034
      // 5ad: lload 5
      // 5af: pop2
      // 5b0: pop2
      // 5b1: getfield org/rusherhack/client/impl/C_DBFDE9.Ą Ljava/util/List;
      // 5b4: ldc2_w 5366430180515982957
      // 5b7: lload 5
      // 5b9: pop2
      // 5ba: pop2
      // 5bb: invokeinterface java/util/List.clear ()V 1
      // 5c0: goto 5d1
      // 5c3: ldc2_w 5365898341713885067
      // 5c6: lload 5
      // 5c8: pop2
      // 5c9: pop2
      // 5ca: checkcast java/lang/Throwable
      // 5cd: invokestatic org/rusherhack/client/impl/C_DBFDE9.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 5d0: athrow
      // 5d1: aload 3
      // 5d2: bipush 2
      // 5d3: bipush 5
      // 5d4: iand
      // 5d5: bipush 1
      // 5d6: dup
      // 5d7: pop2
      // 5d8: ldc2_w 5365253982425604586
      // 5db: lload 5
      // 5dd: pop2
      // 5de: pop2
      // 5df: putfield org/rusherhack/client/impl/C_DBFDE9.Ӌ I
      // 5e2: bipush 3
      // 5e3: bipush 2
      // 5e4: ishr
      // 5e5: bipush 1
      // 5e6: dup
      // 5e7: pop2
      // 5e8: ireturn
   }

   @Override
   public IFontRenderer getFontRenderer() {
      long var1 = a ^ 48374281495887L;

      try {
         long var10000 = -5928443119739562168L;
         long var5 = -5929784311005281237L;
         if (Globals.mc.field_1755 instanceof class_408) {
            var10000 = -5942092420069703841L;
            return C_C65B59.ͱ;
         }
      } catch (class_151 var3) {
         long var10001 = -5942888058044985222L;
         throw a((Throwable)var3);
      }

      return IRenderable2D.super.getFontRenderer();
   }

   public void Ҿ(class_342 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_DBFDE9.a J
      // 003: ldc2_w 37467513815413
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -3927068908076778831
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_6C712C.ś ()[I
      // 011: astore 4
      // 013: aload 0
      // 014: astore 5
      // 016: aload 5
      // 018: aload 1
      // 019: ldc2_w -3912355846139818982
      // 01c: lload 2
      // 01d: pop2
      // 01e: pop2
      // 01f: invokevirtual net/minecraft/class_342.method_1882 ()Ljava/lang/String;
      // 022: ldc2_w -3924391103363989896
      // 025: lload 2
      // 026: pop2
      // 027: pop2
      // 028: checkcast java/lang/String
      // 02b: invokevirtual org/rusherhack/client/impl/C_DBFDE9.Ԧ (Ljava/lang/String;)V
      // 02e: aload 5
      // 030: goto 086
      // 033: astore 0
      // 034: ldc2_w -3913459893505505147
      // 037: lload 2
      // 038: pop2
      // 039: pop2
      // 03a: getstatic org/rusherhack/client/C_D4316F.Ԥ Lorg/rusherhack/core/logging/Logger;
      // 03d: sipush 18638
      // 040: ldc2_w 6120760230713266281
      // 043: lload 2
      // 044: lxor
      // 045: pop2
      // 046: pop
      // 047: ldc_w "A4n9b1'!hur%c4s0'6h8j4i1'&r2`0t!n:i&=u|ez"
      // 04a: ldc2_w -3912264831558316593
      // 04d: lload 2
      // 04e: pop2
      // 04f: pop2
      // 050: checkcast java/lang/String
      // 053: invokestatic org/rusherhack/client/impl/C_78E698.ġ (Ljava/lang/String;)Ljava/lang/String;
      // 056: bipush 2
      // 057: bipush 1
      // 058: dup
      // 059: pop2
      // 05a: anewarray 4
      // 05d: bipush 1
      // 05e: dup
      // 05f: pop2
      // 060: dup
      // 061: bipush 3
      // 062: bipush 3
      // 063: ixor
      // 064: bipush 1
      // 065: dup
      // 066: pop2
      // 067: aload 0
      // 068: ldc2_w -3909527545911556815
      // 06b: lload 2
      // 06c: pop2
      // 06d: pop2
      // 06e: invokevirtual java/lang/Throwable.getMessage ()Ljava/lang/String;
      // 071: aastore
      // 072: dup
      // 073: bipush 4
      // 074: bipush 5
      // 075: ixor
      // 076: dup
      // 077: dup
      // 078: pop2
      // 079: aload 0
      // 07a: aastore
      // 07b: ldc2_w -3910804779923775690
      // 07e: lload 2
      // 07f: invokedynamic d (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 084: aload 5
      // 086: ldc2_w -3924642539816777343
      // 089: lload 2
      // 08a: pop2
      // 08b: pop2
      // 08c: invokevirtual org/rusherhack/client/impl/C_DBFDE9.ь ()Ljava/lang/String;
      // 08f: astore 0
      // 090: aload 1
      // 091: ldc2_w -3912355846139818982
      // 094: lload 2
      // 095: pop2
      // 096: pop2
      // 097: invokevirtual net/minecraft/class_342.method_1882 ()Ljava/lang/String;
      // 09a: astore 6
      // 09c: aload 0
      // 09d: ldc2_w -3909561187497355031
      // 0a0: lload 2
      // 0a1: pop2
      // 0a2: pop2
      // 0a3: invokevirtual java/lang/String.isEmpty ()Z
      // 0a6: aload 4
      // 0a8: ifnonnull 243
      // 0ab: ifne 221
      // 0ae: goto 0be
      // 0b1: ldc2_w -3910084209039494080
      // 0b4: lload 2
      // 0b5: pop2
      // 0b6: pop2
      // 0b7: checkcast java/lang/Throwable
      // 0ba: invokestatic org/rusherhack/client/impl/C_DBFDE9.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0bd: athrow
      // 0be: aload 6
      // 0c0: aload 0
      // 0c1: ldc2_w -3910970764421378460
      // 0c4: lload 2
      // 0c5: pop2
      // 0c6: pop2
      // 0c7: checkcast java/lang/String
      // 0ca: invokevirtual java/lang/String.endsWith (Ljava/lang/String;)Z
      // 0cd: aload 4
      // 0cf: ifnonnull 243
      // 0d2: goto 0e2
      // 0d5: ldc2_w -3910084209039494080
      // 0d8: lload 2
      // 0d9: pop2
      // 0da: pop2
      // 0db: checkcast java/lang/Throwable
      // 0de: invokestatic org/rusherhack/client/impl/C_DBFDE9.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0e1: athrow
      // 0e2: ifne 221
      // 0e5: goto 0f5
      // 0e8: ldc2_w -3910084209039494080
      // 0eb: lload 2
      // 0ec: pop2
      // 0ed: pop2
      // 0ee: checkcast java/lang/Throwable
      // 0f1: invokestatic org/rusherhack/client/impl/C_DBFDE9.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0f4: athrow
      // 0f5: aload 5
      // 0f7: ldc2_w -3911043703785364226
      // 0fa: lload 2
      // 0fb: pop2
      // 0fc: pop2
      // 0fd: getfield org/rusherhack/client/impl/C_DBFDE9.Ǳ Z
      // 100: aload 4
      // 102: ifnonnull 243
      // 105: goto 115
      // 108: ldc2_w -3910084209039494080
      // 10b: lload 2
      // 10c: pop2
      // 10d: pop2
      // 10e: checkcast java/lang/Throwable
      // 111: invokestatic org/rusherhack/client/impl/C_DBFDE9.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 114: athrow
      // 115: ifne 221
      // 118: goto 128
      // 11b: ldc2_w -3910084209039494080
      // 11e: lload 2
      // 11f: pop2
      // 120: pop2
      // 121: checkcast java/lang/Throwable
      // 124: invokestatic org/rusherhack/client/impl/C_DBFDE9.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 127: athrow
      // 128: aload 6
      // 12a: aload 5
      // 12c: ldc2_w -3922792146334286997
      // 12f: lload 2
      // 130: pop2
      // 131: pop2
      // 132: getfield org/rusherhack/client/impl/C_DBFDE9.Ȗ I
      // 135: ldc2_w -3910464005294644522
      // 138: lload 2
      // 139: pop2
      // 13a: pop2
      // 13b: invokevirtual java/lang/String.substring (I)Ljava/lang/String;
      // 13e: astore 7
      // 140: aload 0
      // 141: ldc2_w -3909880557292526656
      // 144: lload 2
      // 145: pop2
      // 146: pop2
      // 147: invokevirtual java/lang/String.toLowerCase ()Ljava/lang/String;
      // 14a: aload 7
      // 14c: ldc2_w -3909880557292526656
      // 14f: lload 2
      // 150: pop2
      // 151: pop2
      // 152: invokevirtual java/lang/String.toLowerCase ()Ljava/lang/String;
      // 155: aload 4
      // 157: ifnonnull 1a6
      // 15a: ldc2_w -3923994362582896279
      // 15d: lload 2
      // 15e: pop2
      // 15f: pop2
      // 160: checkcast java/lang/String
      // 163: invokevirtual java/lang/String.startsWith (Ljava/lang/String;)Z
      // 166: ifeq 265
      // 169: goto 179
      // 16c: ldc2_w -3910084209039494080
      // 16f: lload 2
      // 170: pop2
      // 171: pop2
      // 172: checkcast java/lang/Throwable
      // 175: invokestatic org/rusherhack/client/impl/C_DBFDE9.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 178: athrow
      // 179: aload 6
      // 17b: bipush 3
      // 17c: bipush 2
      // 17d: ishr
      // 17e: bipush 1
      // 17f: dup
      // 180: pop2
      // 181: aload 5
      // 183: ldc2_w -3922792146334286997
      // 186: lload 2
      // 187: pop2
      // 188: pop2
      // 189: getfield org/rusherhack/client/impl/C_DBFDE9.Ȗ I
      // 18c: ldc2_w -3911391808093659641
      // 18f: lload 2
      // 190: pop2
      // 191: pop2
      // 192: invokevirtual java/lang/String.substring (II)Ljava/lang/String;
      // 195: aload 0
      // 196: goto 1a6
      // 199: ldc2_w -3910084209039494080
      // 19c: lload 2
      // 19d: pop2
      // 19e: pop2
      // 19f: checkcast java/lang/Throwable
      // 1a2: invokestatic org/rusherhack/client/impl/C_DBFDE9.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1a5: athrow
      // 1a6: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 1ab: astore 0
      // 1ac: aload 1
      // 1ad: aload 0
      // 1ae: aload 6
      // 1b0: ldc2_w -3909778413481098106
      // 1b3: lload 2
      // 1b4: pop2
      // 1b5: pop2
      // 1b6: invokevirtual java/lang/String.length ()I
      // 1b9: ldc2_w -3910464005294644522
      // 1bc: lload 2
      // 1bd: pop2
      // 1be: pop2
      // 1bf: invokevirtual java/lang/String.substring (I)Ljava/lang/String;
      // 1c2: ldc2_w -3909469344935020518
      // 1c5: lload 2
      // 1c6: pop2
      // 1c7: pop2
      // 1c8: checkcast java/lang/String
      // 1cb: invokevirtual net/minecraft/class_342.method_1887 (Ljava/lang/String;)V
      // 1ce: return
      // 1cf: astore 7
      // 1d1: ldc2_w -3913459893505505147
      // 1d4: lload 2
      // 1d5: pop2
      // 1d6: pop2
      // 1d7: getstatic org/rusherhack/client/C_D4316F.Ԥ Lorg/rusherhack/core/logging/Logger;
      // 1da: sipush 8226
      // 1dd: ldc2_w 930586494379718790
      // 1e0: lload 2
      // 1e1: lxor
      // 1e2: pop2
      // 1e3: pop
      // 1e4: ldc_w "Failed to update textbox suggestion: {0}"
      // 1e7: ldc2_w -3922962707657657583
      // 1ea: lload 2
      // 1eb: pop2
      // 1ec: pop2
      // 1ed: checkcast java/lang/String
      // 1f0: bipush 2
      // 1f1: bipush 1
      // 1f2: dup
      // 1f3: pop2
      // 1f4: anewarray 4
      // 1f7: bipush 1
      // 1f8: dup
      // 1f9: pop2
      // 1fa: dup
      // 1fb: bipush 2
      // 1fc: bipush 5
      // 1fd: iand
      // 1fe: bipush 1
      // 1ff: dup
      // 200: pop2
      // 201: aload 7
      // 203: ldc2_w -3909527545911556815
      // 206: lload 2
      // 207: pop2
      // 208: pop2
      // 209: invokevirtual java/lang/Throwable.getMessage ()Ljava/lang/String;
      // 20c: aastore
      // 20d: dup
      // 20e: bipush 3
      // 20f: bipush 1
      // 210: ishr
      // 211: dup
      // 212: dup
      // 213: pop2
      // 214: aload 7
      // 216: aastore
      // 217: ldc2_w -3910804779923775690
      // 21a: lload 2
      // 21b: invokedynamic d (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 220: return
      // 221: aload 6
      // 223: aload 5
      // 225: ldc2_w -3925908742346419365
      // 228: lload 2
      // 229: pop2
      // 22a: pop2
      // 22b: getfield org/rusherhack/client/impl/C_DBFDE9.ʉ Lorg/rusherhack/client/impl/C_6C712C;
      // 22e: ldc2_w -3911876224686393726
      // 231: lload 2
      // 232: pop2
      // 233: pop2
      // 234: invokevirtual org/rusherhack/client/impl/C_6C712C.getPrefix ()Ljava/lang/String;
      // 237: ldc2_w -3923994362582896279
      // 23a: lload 2
      // 23b: pop2
      // 23c: pop2
      // 23d: checkcast java/lang/String
      // 240: invokevirtual java/lang/String.startsWith (Ljava/lang/String;)Z
      // 243: ifeq 265
      // 246: aload 1
      // 247: ldc ""
      // 249: ldc2_w -3909469344935020518
      // 24c: lload 2
      // 24d: pop2
      // 24e: pop2
      // 24f: checkcast java/lang/String
      // 252: invokevirtual net/minecraft/class_342.method_1887 (Ljava/lang/String;)V
      // 255: goto 265
      // 258: ldc2_w -3910084209039494080
      // 25b: lload 2
      // 25c: pop2
      // 25d: pop2
      // 25e: checkcast java/lang/Throwable
      // 261: invokestatic org/rusherhack/client/impl/C_DBFDE9.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 264: athrow
      // 265: return
   }

   public C_DBFDE9(C_6C712C var1) {
      long var2 = a ^ 13512437821810L;
      int var10003 = 3 ^ 3;
      int var10008 = 3 ^ 3;
      super();
      this.Ç = new CopyOnWriteArrayList<>();
      this.Ą = new CopyOnWriteArrayList<>();
      boolean var10012 = true;
      long var10011 = -5077704082503169172L;
      this.Ȗ = -1;
      boolean var10010 = true;
      long var10009 = -5063999298450058714L;
      this.Ӌ = var10008;
      var10011 = -5078161159321831116L;
      Animation var15 = new Animation(Easing.LINEAR, i);
      long var16 = -5076114178687634425L;
      Scrollbar var10007 = new Scrollbar(var15.play());
      long var14 = -5066143933945730544L;
      this.Ʃ = var10007;
      boolean var13 = true;
      long var10006 = -5063445518643305647L;
      this.і = -1;
      boolean var10005 = true;
      long var10004 = -5062608791010536199L;
      this.Ǳ = (boolean)var10003;
      this.ʉ = var1;
      long var8 = -5078070280869492042L;
      C_6C712C.ś();
      long var10001 = -5075668146759091136L;
      EventBus var10 = C_D4316F.Վ;
      C_57D73D var10002 = new C_57D73D(this);
      long var12 = -5066023316483570178L;
      var10.subscribe(var10002);

      try {
         var8 = -5062930122724266344L;
         if (Setting.ԉ()) {
            c<"e">(new int[3], -5063357462304315455L, var2);
         }
      } catch (class_151 var5) {
         var10001 = -5063249425237654457L;
         throw a((Throwable)var5);
      }
   }

   public double ȹ() {
      long var1 = a ^ 73846404166374L;
      C_DBFDE9 var6 = this;
      long var10000 = -426893531317008094L;
      int[] var9 = C_6C712C.ś();
      double var4 = 0.0;
      int[] var3 = var9;
      long var10001 = -421616338203123089L;
      List var10 = this.N();
      var10001 = -421987104166700524L;
      Iterator var8;
      Iterator var11 = var8 = var10.iterator();

      while (true) {
         var10001 = -422507923490718561L;
         if (!var11.hasNext()) {
            var12 = var4 + 5.0;
            break;
         }

         var10001 = -422485255954299526L;
         String var7 = (String)var8.next();
         long var10002 = -419810654643681137L;
         IFontRenderer var16 = var6.getFontRenderer();
         long var10003 = -420014631682892109L;
         double var17 = var16.getStringWidth(var7);
         var10002 = -424179002016573472L;
         var12 = Math.max(var4, var17);
         if (var3 != null) {
            break;
         }

         var4 = var12;
         var11 = var8;
      }

      return var12;
   }

   public boolean Ɯ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_DBFDE9.a J
      // 03: ldc2_w 87805053229865
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 1431109398247366893
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_6C712C.ś ()[I
      // 11: astore 3
      // 12: aload 0
      // 13: ldc2_w 1434698703542094752
      // 16: lload 1
      // 17: pop2
      // 18: pop2
      // 19: invokevirtual org/rusherhack/client/impl/C_DBFDE9.N ()Ljava/util/List;
      // 1c: ldc2_w 1428292759921661944
      // 1f: lload 1
      // 20: pop2
      // 21: pop2
      // 22: invokeinterface java/util/List.isEmpty ()Z 1
      // 27: aload 3
      // 28: ifnonnull 56
      // 2b: ifne 52
      // 2e: goto 3e
      // 31: ldc2_w 1432420560113888796
      // 34: lload 1
      // 35: pop2
      // 36: pop2
      // 37: checkcast java/lang/Throwable
      // 3a: invokestatic org/rusherhack/client/impl/C_DBFDE9.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 3d: athrow
      // 3e: bipush 4
      // 3f: bipush 5
      // 40: ixor
      // 41: dup
      // 42: dup
      // 43: pop2
      // 44: ireturn
      // 45: ldc2_w 1432420560113888796
      // 48: lload 1
      // 49: pop2
      // 4a: pop2
      // 4b: checkcast java/lang/Throwable
      // 4e: invokestatic org/rusherhack/client/impl/C_DBFDE9.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 51: athrow
      // 52: bipush 0
      // 53: bipush 1
      // 54: dup
      // 55: pop2
      // 56: ireturn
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
      // 000: getstatic org/rusherhack/client/impl/C_DBFDE9.a J
      // 003: ldc2_w 63484570984846
      // 006: lxor
      // 007: lstore 6
      // 009: ldc2_w -6234349621866571190
      // 00c: lload 6
      // 00e: invokedynamic e (JJ)[I bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: astore 8
      // 015: aload 0
      // 016: aload 1
      // 017: astore 0
      // 018: astore 1
      // 019: aload 1
      // 01a: dup
      // 01b: dup_x1
      // 01c: dup2
      // 01d: dup2
      // 01e: dup2
      // 01f: ldc2_w -6246944891509952249
      // 022: lload 6
      // 024: invokedynamic d (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 029: astore 0
      // 02a: ldc2_w -6246887328634256079
      // 02d: lload 6
      // 02f: invokedynamic d (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/IRenderer2D; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 034: astore 2
      // 035: ldc2_w -6249603220835443737
      // 038: lload 6
      // 03a: invokedynamic d (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/font/IFontRenderer; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03f: astore 3
      // 040: bipush 5
      // 041: bipush 2
      // 042: ishr
      // 043: dup
      // 044: dup
      // 045: pop2
      // 046: ldc2_w -6249686907870090560
      // 049: lload 6
      // 04b: invokedynamic d (Ljava/lang/Object;ZJJ)D bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 050: dstore 9
      // 052: ldc2_w -6235340577211703191
      // 055: lload 6
      // 057: invokedynamic d (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05c: dstore 11
      // 05e: dload 9
      // 060: ldc2_w 100.0
      // 063: ldc2_w -6247152352460782846
      // 066: lload 6
      // 068: invokedynamic e (DDJJ)D bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d: dstore 13
      // 06f: ldc2_w -6247261137647617300
      // 072: lload 6
      // 074: invokedynamic ý (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/utils/objects/Scrollbar; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: ldc2_w -6246988197432450477
      // 07c: lload 6
      // 07e: invokedynamic d (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 083: ldc2_w -6247261137647617300
      // 086: lload 6
      // 088: invokedynamic ý (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/utils/objects/Scrollbar; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: bipush 5
      // 08e: bipush 2
      // 08f: ishr
      // 090: dup
      // 091: dup
      // 092: pop2
      // 093: dconst_0
      // 094: dload 9
      // 096: dload 13
      // 098: dsub
      // 099: ldc2_w -6235127354160886825
      // 09c: lload 6
      // 09e: invokedynamic d (Ljava/lang/Object;ZDDJJ)V bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: ldc2_w -6247261137647617300
      // 0a6: lload 6
      // 0a8: invokedynamic ý (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/utils/objects/Scrollbar; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ad: ldc2_w -6234275884324642776
      // 0b0: lload 6
      // 0b2: invokedynamic d (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b7: dstore 15
      // 0b9: dconst_0
      // 0ba: aload 2
      // 0bb: dup_x2
      // 0bc: dconst_0
      // 0bd: dup2
      // 0be: dload 11
      // 0c0: dload 13
      // 0c2: sipush 17477
      // 0c5: ldc2_w 5775763880144377777
      // 0c8: lload 6
      // 0ca: lxor
      // 0cb: invokedynamic k (IJ)I bsm=org/rusherhack/client/impl/C_DBFDE9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d0: ldc2_w -6248757878268869860
      // 0d3: lload 6
      // 0d5: invokedynamic d (Ljava/lang/Object;DDDDIJJ)V bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0da: dconst_0
      // 0db: dload 11
      // 0dd: dload 13
      // 0df: ldc2_w -6248199969112550667
      // 0e2: lload 6
      // 0e4: invokedynamic d (Ljava/lang/Object;DDDDJJ)V bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e9: ldc2_w -6234642540657526606
      // 0ec: lload 6
      // 0ee: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3: ldc2_w -6236035416845701793
      // 0f6: lload 6
      // 0f8: invokedynamic d (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd: aload 8
      // 0ff: ifnonnull 128
      // 102: ifne 127
      // 105: goto 113
      // 108: ldc2_w -6248871414615419717
      // 10b: lload 6
      // 10d: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 112: athrow
      // 113: bipush 5
      // 114: bipush 2
      // 115: ishr
      // 116: dup
      // 117: dup
      // 118: pop2
      // 119: goto 12b
      // 11c: ldc2_w -6248871414615419717
      // 11f: lload 6
      // 121: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 126: athrow
      // 127: bipush 0
      // 128: bipush 1
      // 129: dup
      // 12a: pop2
      // 12b: istore 4
      // 12d: ldc2_w 2.0
      // 130: dload 15
      // 132: dsub
      // 133: dstore 15
      // 135: bipush 5
      // 136: bipush 3
      // 137: ishr
      // 138: bipush 1
      // 139: dup
      // 13a: pop2
      // 13b: dup
      // 13c: istore 5
      // 13e: aload 0
      // 13f: ldc2_w -6247579337330379641
      // 142: lload 6
      // 144: invokedynamic d (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 149: if_icmpge 248
      // 14c: iload 4
      // 14e: aload 8
      // 150: ifnonnull 24d
      // 153: goto 161
      // 156: ldc2_w -6248871414615419717
      // 159: lload 6
      // 15b: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 160: athrow
      // 161: aload 8
      // 163: ifnonnull 1cb
      // 166: goto 174
      // 169: ldc2_w -6248871414615419717
      // 16c: lload 6
      // 16e: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 173: athrow
      // 174: ifne 1ca
      // 177: goto 185
      // 17a: ldc2_w -6248871414615419717
      // 17d: lload 6
      // 17f: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 184: athrow
      // 185: iload 5
      // 187: aload 1
      // 188: ldc2_w -6249524582813957414
      // 18b: lload 6
      // 18d: invokedynamic ý (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 192: aload 8
      // 194: ifnonnull 1cc
      // 197: goto 1a5
      // 19a: ldc2_w -6248871414615419717
      // 19d: lload 6
      // 19f: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a4: athrow
      // 1a5: if_icmpne 1ca
      // 1a8: goto 1b6
      // 1ab: ldc2_w -6248871414615419717
      // 1ae: lload 6
      // 1b0: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b5: athrow
      // 1b6: bipush 3
      // 1b7: bipush 1
      // 1b8: ishr
      // 1b9: dup
      // 1ba: dup
      // 1bb: pop2
      // 1bc: goto 1ce
      // 1bf: ldc2_w -6248871414615419717
      // 1c2: lload 6
      // 1c4: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c9: athrow
      // 1ca: bipush 0
      // 1cb: bipush 1
      // 1cc: dup
      // 1cd: pop2
      // 1ce: istore 17
      // 1d0: aload 0
      // 1d1: iload 5
      // 1d3: ldc2_w -6237174242510618495
      // 1d6: lload 6
      // 1d8: invokedynamic d (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1dd: checkcast java/lang/String
      // 1e0: astore 18
      // 1e2: aload 3
      // 1e3: aload 18
      // 1e5: dconst_1
      // 1e6: dload 15
      // 1e8: iload 17
      // 1ea: aload 8
      // 1ec: ifnonnull 220
      // 1ef: ifeq 21f
      // 1f2: goto 200
      // 1f5: ldc2_w -6248871414615419717
      // 1f8: lload 6
      // 1fa: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ff: athrow
      // 200: sipush 14733
      // 203: ldc2_w 1796765191329770104
      // 206: lload 6
      // 208: lxor
      // 209: invokedynamic k (IJ)I bsm=org/rusherhack/client/impl/C_DBFDE9.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20e: bipush 1
      // 20f: dup
      // 210: pop2
      // 211: goto 223
      // 214: ldc2_w -6248871414615419717
      // 217: lload 6
      // 219: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21e: athrow
      // 21f: bipush -1
      // 220: bipush 1
      // 221: dup
      // 222: pop2
      // 223: ldc2_w -6250506119252879940
      // 226: lload 6
      // 228: invokedynamic d (Ljava/lang/Object;Ljava/lang/Object;DDIJJ)D bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22d: dload 15
      // 22f: aload 3
      // 230: ldc2_w -6235232452840815821
      // 233: lload 6
      // 235: invokedynamic d (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23a: dconst_1
      // 23b: iinc 5 1
      // 23e: dadd
      // 23f: dadd
      // 240: dstore 15
      // 242: pop2
      // 243: iload 5
      // 245: goto 13e
      // 248: dload 9
      // 24a: dload 13
      // 24c: dcmpl
      // 24d: ifle 2b4
      // 250: aload 2
      // 251: dload 11
      // 253: dconst_1
      // 254: dsub
      // 255: aload 1
      // 256: ldc2_w -6247261137647617300
      // 259: lload 6
      // 25b: invokedynamic ý (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/utils/objects/Scrollbar; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 260: dload 13
      // 262: dload 9
      // 264: ldc2_w -6234821541701637202
      // 267: lload 6
      // 269: invokedynamic d (Ljava/lang/Object;DDJJ)D bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26e: dconst_1
      // 26f: aload 1
      // 270: ldc2_w -6247261137647617300
      // 273: lload 6
      // 275: invokedynamic ý (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/utils/objects/Scrollbar; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27a: dload 13
      // 27c: dload 9
      // 27e: ldc2_w -6236940667295605828
      // 281: lload 6
      // 283: invokedynamic d (Ljava/lang/Object;DDJJ)D bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 288: ldc2_w -6234547962347709549
      // 28b: lload 6
      // 28d: invokedynamic â (JJ)Ljava/awt/Color; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 292: ldc2_w -6234425670702391846
      // 295: lload 6
      // 297: invokedynamic d (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29c: ldc2_w -6248757878268869860
      // 29f: lload 6
      // 2a1: invokedynamic d (Ljava/lang/Object;DDDDIJJ)V bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a6: goto 2b4
      // 2a9: ldc2_w -6248871414615419717
      // 2ac: lload 6
      // 2ae: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b3: athrow
      // 2b4: aload 2
      // 2b5: ldc2_w -6247628080480021216
      // 2b8: lload 6
      // 2ba: invokedynamic d (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bf: aload 8
      // 2c1: ifnull 2f9
      // 2c4: ldc2_w -6236746962599815955
      // 2c7: lload 6
      // 2c9: invokedynamic e (JJ)Z bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ce: ifeq 2ee
      // 2d1: goto 2df
      // 2d4: ldc2_w -6248871414615419717
      // 2d7: lload 6
      // 2d9: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2de: athrow
      // 2df: bipush 0
      // 2e0: goto 2ef
      // 2e3: ldc2_w -6248871414615419717
      // 2e6: lload 6
      // 2e8: invokedynamic e (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ed: athrow
      // 2ee: bipush 1
      // 2ef: ldc2_w -6236602137809585276
      // 2f2: lload 6
      // 2f4: invokedynamic e (ZJJ)V bsm=org/rusherhack/client/impl/C_DBFDE9.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f9: return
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
      // 00: getstatic org/rusherhack/client/impl/C_DBFDE9.a J
      // 03: ldc2_w 934455218620
      // 06: lxor
      // 07: lstore 6
      // 09: ldc2_w -2789666159759250824
      // 0c: lload 6
      // 0e: pop2
      // 0f: pop2
      // 10: invokestatic org/rusherhack/client/impl/C_6C712C.ś ()[I
      // 13: astore 8
      // 15: aload 0
      // 16: iload 5
      // 18: istore 0
      // 19: astore 5
      // 1b: aload 5
      // 1d: dload 1
      // 1e: dload 3
      // 1f: ldc2_w -2792102570267718958
      // 22: lload 6
      // 24: pop2
      // 25: pop2
      // 26: invokevirtual org/rusherhack/client/impl/C_DBFDE9.isHovered (DD)Z
      // 29: aload 8
      // 2b: ifnonnull 5b
      // 2e: ifeq 57
      // 31: goto 42
      // 34: ldc2_w -2777113574914186103
      // 37: lload 6
      // 39: pop2
      // 3a: pop2
      // 3b: checkcast java/lang/Throwable
      // 3e: invokestatic org/rusherhack/client/impl/C_DBFDE9.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 41: athrow
      // 42: bipush 3
      // 43: bipush 5
      // 44: iand
      // 45: dup
      // 46: dup
      // 47: pop2
      // 48: ireturn
      // 49: ldc2_w -2777113574914186103
      // 4c: lload 6
      // 4e: pop2
      // 4f: pop2
      // 50: checkcast java/lang/Throwable
      // 53: invokestatic org/rusherhack/client/impl/C_DBFDE9.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 56: athrow
      // 57: bipush 0
      // 58: bipush 1
      // 59: dup
      // 5a: pop2
      // 5b: ireturn
   }

   @Override
   public boolean mouseScrolled(double param1, double param3, double param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_DBFDE9.a J
      // 03: ldc2_w 21174119498147
      // 06: lxor
      // 07: lstore 7
      // 09: ldc2_w -3938944399670560153
      // 0c: lload 7
      // 0e: pop2
      // 0f: pop2
      // 10: invokestatic org/rusherhack/client/impl/C_6C712C.ś ()[I
      // 13: astore 9
      // 15: aload 0
      // 16: dload 1
      // 17: dload 3
      // 18: ldc2_w -3936315291725931827
      // 1b: lload 7
      // 1d: pop2
      // 1e: pop2
      // 1f: invokevirtual org/rusherhack/client/impl/C_DBFDE9.isHovered (DD)Z
      // 22: aload 9
      // 24: ifnonnull 70
      // 27: ifeq 6c
      // 2a: goto 3b
      // 2d: ldc2_w -3933148313039981418
      // 30: lload 7
      // 32: pop2
      // 33: pop2
      // 34: checkcast java/lang/Throwable
      // 37: invokestatic org/rusherhack/client/impl/C_DBFDE9.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 3a: athrow
      // 3b: bipush 5
      // 3c: bipush 2
      // 3d: ishr
      // 3e: aload 0
      // 3f: ldc2_w -3936023045453686079
      // 42: lload 7
      // 44: pop2
      // 45: pop2
      // 46: getfield org/rusherhack/client/impl/C_DBFDE9.Ʃ Lorg/rusherhack/client/api/utils/objects/Scrollbar;
      // 49: dload 5
      // 4b: dneg
      // 4c: ldc2_w 20.0
      // 4f: dmul
      // 50: ldc2_w -3935724113018517731
      // 53: lload 7
      // 55: pop2
      // 56: pop2
      // 57: invokevirtual org/rusherhack/client/api/utils/objects/Scrollbar.scroll (D)V
      // 5a: bipush 1
      // 5b: dup
      // 5c: pop2
      // 5d: ireturn
      // 5e: ldc2_w -3933148313039981418
      // 61: lload 7
      // 63: pop2
      // 64: pop2
      // 65: checkcast java/lang/Throwable
      // 68: invokestatic org/rusherhack/client/impl/C_DBFDE9.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 6b: athrow
      // 6c: bipush 0
      // 6d: bipush 1
      // 6e: dup
      // 6f: pop2
      // 70: ireturn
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
      // 000: getstatic org/rusherhack/client/impl/C_DBFDE9.a J
      // 003: ldc2_w 47492806645625
      // 006: lxor
      // 007: lstore 5
      // 009: ldc2_w 6884937854391069885
      // 00c: lload 5
      // 00e: pop2
      // 00f: pop2
      // 010: invokestatic org/rusherhack/client/impl/C_6C712C.ś ()[I
      // 013: astore 7
      // 015: dload 1
      // 016: aload 0
      // 017: ldc2_w 6898985969955220941
      // 01a: lload 5
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/client/impl/C_DBFDE9.E D
      // 021: dcmpl
      // 022: aload 7
      // 024: ifnonnull 117
      // 027: iflt 113
      // 02a: goto 03b
      // 02d: ldc2_w 6895184763285578316
      // 030: lload 5
      // 032: pop2
      // 033: pop2
      // 034: checkcast java/lang/Throwable
      // 037: invokestatic org/rusherhack/client/impl/C_DBFDE9.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 03a: athrow
      // 03b: dload 1
      // 03c: aload 0
      // 03d: ldc2_w 6898985969955220941
      // 040: lload 5
      // 042: pop2
      // 043: pop2
      // 044: getfield org/rusherhack/client/impl/C_DBFDE9.E D
      // 047: aload 0
      // 048: ldc2_w 6881654458085037726
      // 04b: lload 5
      // 04d: pop2
      // 04e: pop2
      // 04f: invokevirtual org/rusherhack/client/impl/C_DBFDE9.ȹ ()D
      // 052: dadd
      // 053: dcmpg
      // 054: aload 7
      // 056: ifnonnull 117
      // 059: goto 06a
      // 05c: ldc2_w 6895184763285578316
      // 05f: lload 5
      // 061: pop2
      // 062: pop2
      // 063: checkcast java/lang/Throwable
      // 066: invokestatic org/rusherhack/client/impl/C_DBFDE9.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 069: athrow
      // 06a: ifgt 113
      // 06d: goto 07e
      // 070: ldc2_w 6895184763285578316
      // 073: lload 5
      // 075: pop2
      // 076: pop2
      // 077: checkcast java/lang/Throwable
      // 07a: invokestatic org/rusherhack/client/impl/C_DBFDE9.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 07d: athrow
      // 07e: dload 3
      // 07f: aload 0
      // 080: ldc2_w 6895926344273447807
      // 083: lload 5
      // 085: pop2
      // 086: pop2
      // 087: getfield org/rusherhack/client/impl/C_DBFDE9.ŵ D
      // 08a: dcmpl
      // 08b: aload 7
      // 08d: ifnonnull 117
      // 090: goto 0a1
      // 093: ldc2_w 6895184763285578316
      // 096: lload 5
      // 098: pop2
      // 099: pop2
      // 09a: checkcast java/lang/Throwable
      // 09d: invokestatic org/rusherhack/client/impl/C_DBFDE9.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0a0: athrow
      // 0a1: iflt 113
      // 0a4: goto 0b5
      // 0a7: ldc2_w 6895184763285578316
      // 0aa: lload 5
      // 0ac: pop2
      // 0ad: pop2
      // 0ae: checkcast java/lang/Throwable
      // 0b1: invokestatic org/rusherhack/client/impl/C_DBFDE9.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0b4: athrow
      // 0b5: dload 3
      // 0b6: aload 0
      // 0b7: ldc2_w 6895926344273447807
      // 0ba: lload 5
      // 0bc: pop2
      // 0bd: pop2
      // 0be: getfield org/rusherhack/client/impl/C_DBFDE9.ŵ D
      // 0c1: aload 0
      // 0c2: bipush 2
      // 0c3: bipush 5
      // 0c4: iand
      // 0c5: bipush 1
      // 0c6: dup
      // 0c7: pop2
      // 0c8: ldc2_w 6896053720768683063
      // 0cb: lload 5
      // 0cd: pop2
      // 0ce: pop2
      // 0cf: invokevirtual org/rusherhack/client/impl/C_DBFDE9.ͽ (Z)D
      // 0d2: dadd
      // 0d3: dcmpg
      // 0d4: aload 7
      // 0d6: ifnonnull 117
      // 0d9: goto 0ea
      // 0dc: ldc2_w 6895184763285578316
      // 0df: lload 5
      // 0e1: pop2
      // 0e2: pop2
      // 0e3: checkcast java/lang/Throwable
      // 0e6: invokestatic org/rusherhack/client/impl/C_DBFDE9.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0e9: athrow
      // 0ea: ifgt 113
      // 0ed: goto 0fe
      // 0f0: ldc2_w 6895184763285578316
      // 0f3: lload 5
      // 0f5: pop2
      // 0f6: pop2
      // 0f7: checkcast java/lang/Throwable
      // 0fa: invokestatic org/rusherhack/client/impl/C_DBFDE9.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0fd: athrow
      // 0fe: bipush 5
      // 0ff: bipush 2
      // 100: ishr
      // 101: dup
      // 102: dup
      // 103: pop2
      // 104: ireturn
      // 105: ldc2_w 6895184763285578316
      // 108: lload 5
      // 10a: pop2
      // 10b: pop2
      // 10c: checkcast java/lang/Throwable
      // 10f: invokestatic org/rusherhack/client/impl/C_DBFDE9.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 112: athrow
      // 113: bipush 0
      // 114: bipush 1
      // 115: dup
      // 116: pop2
      // 117: ireturn
   }

   public void Ň(class_332 param1, class_342 param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_DBFDE9.a J
      // 003: ldc2_w 79132739931189
      // 006: lxor
      // 007: lstore 3
      // 008: aload 0
      // 009: astore 6
      // 00b: ldc2_w 4954058861408073713
      // 00e: lload 3
      // 00f: pop2
      // 010: pop2
      // 011: invokestatic org/rusherhack/client/impl/C_6C712C.ś ()[I
      // 014: aload 1
      // 015: ldc2_w 4954644744127411601
      // 018: lload 3
      // 019: pop2
      // 01a: pop2
      // 01b: invokevirtual net/minecraft/class_332.method_51448 ()Lorg/joml/Matrix3x2fStack;
      // 01e: astore 14
      // 020: astore 5
      // 022: aload 6
      // 024: dup
      // 025: dup2
      // 026: ldc2_w 4968907440680361148
      // 029: lload 3
      // 02a: pop2
      // 02b: pop2
      // 02c: invokevirtual org/rusherhack/client/impl/C_DBFDE9.N ()Ljava/util/List;
      // 02f: astore 7
      // 031: ldc2_w 4969132128232679562
      // 034: lload 3
      // 035: pop2
      // 036: pop2
      // 037: invokeinterface org/rusherhack/client/api/render/IRenderable2D.getRenderer ()Lorg/rusherhack/client/api/render/IRenderer2D; 1
      // 03c: astore 8
      // 03e: ldc2_w 4971847261905532508
      // 041: lload 3
      // 042: pop2
      // 043: pop2
      // 044: invokevirtual org/rusherhack/client/impl/C_DBFDE9.getFontRenderer ()Lorg/rusherhack/client/api/render/font/IFontRenderer;
      // 047: astore 9
      // 049: ldc2_w 4970932280058715670
      // 04c: lload 3
      // 04d: pop2
      // 04e: pop2
      // 04f: getfield org/rusherhack/client/impl/C_DBFDE9.і I
      // 052: aload 5
      // 054: ifnonnull 1c0
      // 057: bipush -1
      // 058: bipush 1
      // 059: dup
      // 05a: pop2
      // 05b: if_icmpeq 1b3
      // 05e: goto 06e
      // 061: ldc2_w 4971115045847480576
      // 064: lload 3
      // 065: pop2
      // 066: pop2
      // 067: checkcast java/lang/Throwable
      // 06a: invokestatic org/rusherhack/client/impl/C_DBFDE9.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 06d: athrow
      // 06e: aload 2
      // 06f: ldc2_w 4968843666948440410
      // 072: lload 3
      // 073: pop2
      // 074: pop2
      // 075: invokevirtual net/minecraft/class_342.method_1882 ()Ljava/lang/String;
      // 078: ldc_w "'"
      // 07b: ldc2_w 4968792234107732111
      // 07e: lload 3
      // 07f: pop2
      // 080: pop2
      // 081: checkcast java/lang/String
      // 084: invokestatic org/rusherhack/client/impl/C_78E698.ġ (Ljava/lang/String;)Ljava/lang/String;
      // 087: ldc2_w 4969044670607360984
      // 08a: lload 3
      // 08b: pop2
      // 08c: pop2
      // 08d: checkcast java/lang/String
      // 090: invokevirtual java/lang/String.split (Ljava/lang/String;)[Ljava/lang/String;
      // 093: astore 10
      // 095: bipush 3
      // 096: bipush 2
      // 097: ishr
      // 098: bipush 1
      // 099: dup
      // 09a: pop2
      // 09b: istore 11
      // 09d: dconst_0
      // 09e: dstore 12
      // 0a0: bipush 3
      // 0a1: bipush 3
      // 0a2: ixor
      // 0a3: bipush 1
      // 0a4: dup
      // 0a5: pop2
      // 0a6: dup
      // 0a7: istore 0
      // 0a8: aload 6
      // 0aa: ldc2_w 4970932280058715670
      // 0ad: lload 3
      // 0ae: pop2
      // 0af: pop2
      // 0b0: getfield org/rusherhack/client/impl/C_DBFDE9.і I
      // 0b3: if_icmpgt 13c
      // 0b6: aload 10
      // 0b8: iload 0
      // 0b9: aaload
      // 0ba: astore 15
      // 0bc: iload 0
      // 0bd: aload 6
      // 0bf: ldc2_w 4970932280058715670
      // 0c2: lload 3
      // 0c3: pop2
      // 0c4: pop2
      // 0c5: getfield org/rusherhack/client/impl/C_DBFDE9.і I
      // 0c8: aload 5
      // 0ca: ifnonnull 149
      // 0cd: aload 5
      // 0cf: ifnonnull 132
      // 0d2: goto 0e2
      // 0d5: ldc2_w 4971115045847480576
      // 0d8: lload 3
      // 0d9: pop2
      // 0da: pop2
      // 0db: checkcast java/lang/Throwable
      // 0de: invokestatic org/rusherhack/client/impl/C_DBFDE9.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0e1: athrow
      // 0e2: if_icmpne 10e
      // 0e5: goto 0f5
      // 0e8: ldc2_w 4971115045847480576
      // 0eb: lload 3
      // 0ec: pop2
      // 0ed: pop2
      // 0ee: checkcast java/lang/Throwable
      // 0f1: invokestatic org/rusherhack/client/impl/C_DBFDE9.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0f4: athrow
      // 0f5: aload 9
      // 0f7: aload 15
      // 0f9: ldc2_w 4969944546851528800
      // 0fc: lload 3
      // 0fd: pop2
      // 0fe: pop2
      // 0ff: checkcast java/lang/String
      // 102: invokeinterface org/rusherhack/client/api/render/font/IFontRenderer.getStringWidth (Ljava/lang/String;)D 2
      // 107: dstore 12
      // 109: aload 5
      // 10b: ifnull 135
      // 10e: iload 11
      // 110: aload 15
      // 112: ldc2_w 4971350378205972934
      // 115: lload 3
      // 116: pop2
      // 117: pop2
      // 118: invokevirtual java/lang/String.length ()I
      // 11b: bipush 3
      // 11c: bipush 5
      // 11d: iand
      // 11e: dup
      // 11f: dup
      // 120: pop2
      // 121: iadd
      // 122: goto 132
      // 125: ldc2_w 4971115045847480576
      // 128: lload 3
      // 129: pop2
      // 12a: pop2
      // 12b: checkcast java/lang/Throwable
      // 12e: invokestatic org/rusherhack/client/impl/C_DBFDE9.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 131: athrow
      // 132: iadd
      // 133: istore 11
      // 135: iinc 0 1
      // 138: iload 0
      // 139: goto 0a8
      // 13c: aload 2
      // 13d: iload 11
      // 13f: ldc2_w 4968408551117062508
      // 142: lload 3
      // 143: pop2
      // 144: pop2
      // 145: invokevirtual net/minecraft/class_342.method_1889 (I)I
      // 148: dup
      // 149: istore 0
      // 14a: aload 8
      // 14c: dup_x1
      // 14d: dup_x2
      // 14e: aload 1
      // 14f: aload 9
      // 151: ldc2_w 4969837006701558288
      // 154: lload 3
      // 155: pop2
      // 156: pop2
      // 157: checkcast org/rusherhack/client/api/render/font/IFontRenderer
      // 15a: checkcast net/minecraft/class_332
      // 15d: invokeinterface org/rusherhack/client/api/render/IRenderer2D.begin (Lnet/minecraft/class_332;Lorg/rusherhack/client/api/render/font/IFontRenderer;)V 3
      // 162: bipush 2
      // 163: bipush 3
      // 164: ixor
      // 165: dup
      // 166: dup
      // 167: pop2
      // 168: isub
      // 169: i2d
      // 16a: aload 2
      // 16b: ldc2_w 4967951149879765920
      // 16e: lload 3
      // 16f: pop2
      // 170: pop2
      // 171: invokevirtual net/minecraft/class_339.method_46427 ()I
      // 174: i2d
      // 175: dload 12
      // 177: ldc2_w 2.0
      // 17a: dadd
      // 17b: aload 2
      // 17c: ldc2_w 4957439351791717830
      // 17f: lload 3
      // 180: pop2
      // 181: pop2
      // 182: invokevirtual net/minecraft/class_339.method_25364 ()I
      // 185: bipush 2
      // 186: bipush 1
      // 187: dup
      // 188: pop2
      // 189: isub
      // 18a: i2d
      // 18b: ldc2_w 4968267061020307161
      // 18e: lload 3
      // 18f: pop2
      // 190: pop2
      // 191: getstatic java/awt/Color.RED Ljava/awt/Color;
      // 194: ldc2_w 4954417708073676897
      // 197: lload 3
      // 198: pop2
      // 199: pop2
      // 19a: invokevirtual java/awt/Color.getRGB ()I
      // 19d: ldc2_w 4971003757850242727
      // 1a0: lload 3
      // 1a1: pop2
      // 1a2: pop2
      // 1a3: invokeinterface org/rusherhack/client/api/render/IRenderer2D.drawRectangle (DDDDI)V 10
      // 1a8: ldc2_w 4970571257684143475
      // 1ab: lload 3
      // 1ac: pop2
      // 1ad: pop2
      // 1ae: invokeinterface org/rusherhack/client/api/render/IRenderer2D.end ()V 1
      // 1b3: aload 7
      // 1b5: ldc2_w 4957997622490022116
      // 1b8: lload 3
      // 1b9: pop2
      // 1ba: pop2
      // 1bb: invokeinterface java/util/List.isEmpty ()Z 1
      // 1c0: aload 5
      // 1c2: ifnonnull 208
      // 1c5: ifne 20f
      // 1c8: goto 1d8
      // 1cb: ldc2_w 4971115045847480576
      // 1ce: lload 3
      // 1cf: pop2
      // 1d0: pop2
      // 1d1: checkcast java/lang/Throwable
      // 1d4: invokestatic org/rusherhack/client/impl/C_DBFDE9.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1d7: athrow
      // 1d8: aload 6
      // 1da: aload 5
      // 1dc: ifnonnull 21f
      // 1df: goto 1ef
      // 1e2: ldc2_w 4971115045847480576
      // 1e5: lload 3
      // 1e6: pop2
      // 1e7: pop2
      // 1e8: checkcast java/lang/Throwable
      // 1eb: invokestatic org/rusherhack/client/impl/C_DBFDE9.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1ee: athrow
      // 1ef: ldc2_w 4958204498302334507
      // 1f2: lload 3
      // 1f3: pop2
      // 1f4: pop2
      // 1f5: getfield org/rusherhack/client/impl/C_DBFDE9.Ȗ I
      // 1f8: goto 208
      // 1fb: ldc2_w 4971115045847480576
      // 1fe: lload 3
      // 1ff: pop2
      // 200: pop2
      // 201: checkcast java/lang/Throwable
      // 204: invokestatic org/rusherhack/client/impl/C_DBFDE9.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 207: athrow
      // 208: bipush -1
      // 209: bipush 1
      // 20a: dup
      // 20b: pop2
      // 20c: if_icmpne 21d
      // 20f: return
      // 210: ldc2_w 4971115045847480576
      // 213: lload 3
      // 214: pop2
      // 215: pop2
      // 216: checkcast java/lang/Throwable
      // 219: invokestatic org/rusherhack/client/impl/C_DBFDE9.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 21c: athrow
      // 21d: aload 6
      // 21f: dup
      // 220: aload 2
      // 221: dup_x1
      // 222: aload 6
      // 224: ldc2_w 4958204498302334507
      // 227: lload 3
      // 228: pop2
      // 229: pop2
      // 22a: getfield org/rusherhack/client/impl/C_DBFDE9.Ȗ I
      // 22d: ldc2_w 4968408551117062508
      // 230: lload 3
      // 231: pop2
      // 232: pop2
      // 233: invokevirtual net/minecraft/class_342.method_1889 (I)I
      // 236: bipush 4
      // 237: bipush 5
      // 238: ixor
      // 239: dup
      // 23a: dup
      // 23b: pop2
      // 23c: isub
      // 23d: i2d
      // 23e: ldc2_w 4968160773585090177
      // 241: lload 3
      // 242: pop2
      // 243: pop2
      // 244: putfield org/rusherhack/client/impl/C_DBFDE9.E D
      // 247: ldc2_w 4967951149879765920
      // 24a: lload 3
      // 24b: pop2
      // 24c: pop2
      // 24d: invokevirtual net/minecraft/class_339.method_46427 ()I
      // 250: i2d
      // 251: aload 6
      // 253: bipush 3
      // 254: bipush 4
      // 255: iand
      // 256: bipush 1
      // 257: dup
      // 258: pop2
      // 259: ldc2_w 4971930674868619131
      // 25c: lload 3
      // 25d: pop2
      // 25e: pop2
      // 25f: invokevirtual org/rusherhack/client/impl/C_DBFDE9.ͽ (Z)D
      // 262: dsub
      // 263: dconst_1
      // 264: dsub
      // 265: ldc2_w 4971741648379269171
      // 268: lload 3
      // 269: pop2
      // 26a: pop2
      // 26b: putfield org/rusherhack/client/impl/C_DBFDE9.ŵ D
      // 26e: aload 14
      // 270: ldc2_w 4957221387111053876
      // 273: lload 3
      // 274: pop2
      // 275: pop2
      // 276: invokevirtual org/joml/Matrix3x2fStack.pushMatrix ()Lorg/joml/Matrix3x2fStack;
      // 279: aload 14
      // 27b: aload 6
      // 27d: ldc2_w 4968160773585090177
      // 280: lload 3
      // 281: pop2
      // 282: pop2
      // 283: getfield org/rusherhack/client/impl/C_DBFDE9.E D
      // 286: d2f
      // 287: aload 6
      // 289: ldc2_w 4971741648379269171
      // 28c: lload 3
      // 28d: pop2
      // 28e: pop2
      // 28f: getfield org/rusherhack/client/impl/C_DBFDE9.ŵ D
      // 292: d2f
      // 293: ldc2_w 4957092943844560650
      // 296: lload 3
      // 297: pop2
      // 298: pop2
      // 299: invokevirtual org/joml/Matrix3x2f.translate (FF)Lorg/joml/Matrix3x2f;
      // 29c: aload 14
      // 29e: aload 6
      // 2a0: aload 8
      // 2a2: dup_x1
      // 2a3: aload 1
      // 2a4: aload 9
      // 2a6: ldc2_w 4969837006701558288
      // 2a9: lload 3
      // 2aa: pop2
      // 2ab: pop2
      // 2ac: checkcast org/rusherhack/client/api/render/font/IFontRenderer
      // 2af: checkcast net/minecraft/class_332
      // 2b2: invokeinterface org/rusherhack/client/api/render/IRenderer2D.begin (Lnet/minecraft/class_332;Lorg/rusherhack/client/api/render/font/IFontRenderer;)V 3
      // 2b7: new org/rusherhack/client/api/render/RenderContext
      // 2ba: aload 6
      // 2bc: dup
      // 2bd: pop2
      // 2be: dup
      // 2bf: aload 1
      // 2c0: fconst_1
      // 2c1: invokespecial org/rusherhack/client/api/render/RenderContext.<init> (Lnet/minecraft/class_332;F)V
      // 2c4: ldc2_w 4969929001632576668
      // 2c7: lload 3
      // 2c8: pop2
      // 2c9: pop2
      // 2ca: checkcast org/rusherhack/client/api/render/RenderContext
      // 2cd: invokeinterface org/rusherhack/client/api/render/IRenderable2D.render (Lorg/rusherhack/client/api/render/RenderContext;)V 2
      // 2d2: ldc2_w 4970571257684143475
      // 2d5: lload 3
      // 2d6: pop2
      // 2d7: pop2
      // 2d8: invokeinterface org/rusherhack/client/api/render/IRenderer2D.end ()V 1
      // 2dd: ldc2_w 4971809627482763401
      // 2e0: lload 3
      // 2e1: pop2
      // 2e2: pop2
      // 2e3: invokevirtual org/joml/Matrix3x2fStack.popMatrix ()Lorg/joml/Matrix3x2fStack;
      // 2e6: pop
      // 2e7: pop2
      // 2e8: return
   }

   static {
      a();
      long var16 = a ^ 34797298526888L;
      Cipher var18;
      Cipher var10000 = var18 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var16 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var19 = 1; var19 < 8; var19++) {
         var10003[var19] = (byte)((int)(var16 << var19 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var25 = new String[4];
      int var23 = 0;
      String var22 = "Ç\u0018dSÒT¾\u0094\u009cÌ\u0018\u0093\u0080:\bÈP&\u008a\u0016\u0081Ç²¢rwt\u009e\u0096\rm\u0099ß\u000b\u008e*\u008cNC\u0001\u0099\u0083]\fÃ\u0018¶xít\u008bÉÔ®ô¯8\u0094\u009e\u001fáêQÎ\u008c\u0010\nh\u008eÐnùÔ|¿\u0085ÛCl\bÞ#éì?\u0099ßå¸$4<\u0085\u0090~°V";
      int var24 = "Ç\u0018dSÒT¾\u0094\u009cÌ\u0018\u0093\u0080:\bÈP&\u008a\u0016\u0081Ç²¢rwt\u009e\u0096\rm\u0099ß\u000b\u008e*\u008cNC\u0001\u0099\u0083]\fÃ\u0018¶xít\u008bÉÔ®ô¯8\u0094\u009e\u001fáêQÎ\u008c\u0010\nh\u008eÐnùÔ|¿\u0085ÛCl\bÞ#éì?\u0099ßå¸$4<\u0085\u0090~°V"
         .length();
      char var21 = 16;
      int var29 = -1;

      label64:
      while (true) {
         String var30 = var22.substring(++var29, var29 + var21);
         int var10001 = -1;

         while (true) {
            byte[] var26 = var18.doFinal(var30.getBytes("ISO-8859-1"));
            String var43 = a(var26).intern();
            switch (var10001) {
               case 0:
                  var25[var23++] = var43;
                  if ((var29 += var21) >= var24) {
                     b = var25;
                     c = new String[4];
                     h = new HashMap(13);
                     Cipher var5;
                     var10000 = var5 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var16 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var6 = 1; var6 < 8; var6++) {
                        var10003[var6] = (byte)((int)(var16 << var6 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var11 = new long[5];
                     int var8 = 0;
                     String var9 = "\n3\u00873\u0091·j|\u0084N)ª;ÔQð\u0014¯\t¥iù}§";
                     int var10 = "\n3\u00873\u0091·j|\u0084N)ª;ÔQð\u0014¯\t¥iù}§".length();
                     byte var7 = 0;

                     label46:
                     while (true) {
                        var10001 = var7;
                        var7 += 8;
                        byte[] var12 = var9.substring(var10001, var7).getBytes("ISO-8859-1");
                        long[] var33 = var11;
                        var10001 = var8++;
                        long var47 = ((long)var12[0] & 255L) << 56
                           | ((long)var12[1] & 255L) << 48
                           | ((long)var12[2] & 255L) << 40
                           | ((long)var12[3] & 255L) << 32
                           | ((long)var12[4] & 255L) << 24
                           | ((long)var12[5] & 255L) << 16
                           | ((long)var12[6] & 255L) << 8
                           | (long)var12[7] & 255L;
                        byte var52 = -1;

                        while (true) {
                           long var13 = var47;
                           byte[] var15 = var5.doFinal(
                              new byte[]{
                                 (byte)((int)(var13 >>> 56)),
                                 (byte)((int)(var13 >>> 48)),
                                 (byte)((int)(var13 >>> 40)),
                                 (byte)((int)(var13 >>> 32)),
                                 (byte)((int)(var13 >>> 24)),
                                 (byte)((int)(var13 >>> 16)),
                                 (byte)((int)(var13 >>> 8)),
                                 (byte)((int)var13)
                              }
                           );
                           long var55 = ((long)var15[0] & 255L) << 56
                              | ((long)var15[1] & 255L) << 48
                              | ((long)var15[2] & 255L) << 40
                              | ((long)var15[3] & 255L) << 32
                              | ((long)var15[4] & 255L) << 24
                              | ((long)var15[5] & 255L) << 16
                              | ((long)var15[6] & 255L) << 8
                              | (long)var15[7] & 255L;
                           switch (var52) {
                              case 0:
                                 var33[var10001] = var55;
                                 if (var7 >= var10) {
                                    f = var11;
                                    g = new Integer[5];
                                    Cipher var0;
                                    var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                                    var10002 = SecretKeyFactory.getInstance("DES");
                                    var10003 = new byte[]{(byte)((int)(var16 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                                    for (int var1 = 1; var1 < 8; var1++) {
                                       var10003[var1] = (byte)((int)(var16 << var1 * 8 >>> 56));
                                    }

                                    var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                                    long var2 = 9128146011406332824L;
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
                                    long var50 = ((long)var4[0] & 255L) << 56
                                       | ((long)var4[1] & 255L) << 48
                                       | ((long)var4[2] & 255L) << 40
                                       | ((long)var4[3] & 255L) << 32
                                       | ((long)var4[4] & 255L) << 24
                                       | ((long)var4[5] & 255L) << 16
                                       | ((long)var4[6] & 255L) << 8
                                       | (long)var4[7] & 255L;
                                    byte var41 = -1;
                                    i = var50;
                                    return;
                                 }
                                 break;
                              default:
                                 var33[var10001] = var55;
                                 if (var7 < var10) {
                                    continue label46;
                                 }

                                 var9 = "ì\u008b\u0082jFK\u0099\u0088\u0004fTî\\<\\O";
                                 var10 = "ì\u008b\u0082jFK\u0099\u0088\u0004fTî\\<\\O".length();
                                 var7 = 0;
                           }

                           byte var40 = var7;
                           var7 += 8;
                           var12 = var9.substring(var40, var7).getBytes("ISO-8859-1");
                           var33 = var11;
                           var10001 = var8++;
                           var47 = ((long)var12[0] & 255L) << 56
                              | ((long)var12[1] & 255L) << 48
                              | ((long)var12[2] & 255L) << 40
                              | ((long)var12[3] & 255L) << 32
                              | ((long)var12[4] & 255L) << 24
                              | ((long)var12[5] & 255L) << 16
                              | ((long)var12[6] & 255L) << 8
                              | (long)var12[7] & 255L;
                           var52 = 0;
                        }
                     }
                  }

                  var21 = var22.charAt(var29);
                  break;
               default:
                  var25[var23++] = var43;
                  if ((var29 += var21) < var24) {
                     var21 = var22.charAt(var29);
                     continue label64;
                  }

                  var22 = "l\u00ad\u009f=\u00832y\u0016\u008b\u0098t\u00ad?îÎPÉô,¥í\b\u0093I\u009c\u0004\u0083Êu98\u000b\u0000\u001c~ýU\u0000Ö\u008f\u0090*Â\u001c\u009aeÓ\u0085þ\u0086 ±W\u0011\u0090\u008c°öÐ|Ü<öãÎ\u0004GÔ\u0096\u0099\u0088-\u0010:ßK_·j\u000e.k(\u001fµhïév";
                  var24 = "l\u00ad\u009f=\u00832y\u0016\u008b\u0098t\u00ad?îÎPÉô,¥í\b\u0093I\u009c\u0004\u0083Êu98\u000b\u0000\u001c~ýU\u0000Ö\u008f\u0090*Â\u001c\u009aeÓ\u0085þ\u0086 ±W\u0011\u0090\u008c°öÐ|Ü<öãÎ\u0004GÔ\u0096\u0099\u0088-\u0010:ßK_·j\u000e.k(\u001fµhïév"
                     .length();
                  var21 = 'H';
                  var29 = -1;
            }

            var30 = var22.substring(++var29, var29 + var21);
            var10001 = 0;
         }
      }
   }

   private static Throwable a(Throwable var0) {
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

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 4365;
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
            throw new RuntimeException("org/rusherhack/client/impl/C_DBFDE9", var10);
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

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = a(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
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
         throw new RuntimeException("org/rusherhack/client/impl/C_DBFDE9" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 31399;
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
            throw new RuntimeException("org/rusherhack/client/impl/C_DBFDE9", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         g[var3] = var15;
      }

      return g[var3];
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
         throw new RuntimeException("org/rusherhack/client/impl/C_DBFDE9" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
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
               case 1 -> 15;
               case 2 -> 32;
               case 3 -> 42;
               case 4 -> 4;
               case 5 -> 55;
               case 6 -> 29;
               case 7 -> 0;
               case 8 -> 39;
               case 9 -> 35;
               case 10 -> 20;
               case 11 -> 7;
               case 12 -> 40;
               case 13 -> 13;
               case 14 -> 10;
               case 15 -> 28;
               case 16 -> 53;
               case 17 -> 16;
               case 18 -> 58;
               case 19 -> 61;
               case 20 -> 34;
               case 21 -> 24;
               case 22 -> 38;
               case 23 -> 18;
               case 24 -> 17;
               case 25 -> 5;
               case 26 -> 8;
               case 27 -> 48;
               case 28 -> 12;
               case 29 -> 47;
               case 30 -> 63;
               case 31 -> 9;
               case 32 -> 45;
               case 33 -> 31;
               case 34 -> 54;
               case 35 -> 25;
               case 36 -> 37;
               case 37 -> 52;
               case 38 -> 62;
               case 39 -> 33;
               case 40 -> 49;
               case 41 -> 27;
               case 42 -> 51;
               case 43 -> 43;
               case 44 -> 6;
               case 45 -> 46;
               case 46 -> 26;
               case 47 -> 1;
               case 48 -> 3;
               case 49 -> 57;
               case 50 -> 22;
               case 51 -> 60;
               case 52 -> 2;
               case 53 -> 50;
               case 54 -> 14;
               case 55 -> 30;
               case 56 -> 21;
               case 57 -> 59;
               case 58 -> 11;
               case 59 -> 44;
               case 60 -> 19;
               case 61 -> 23;
               case 62 -> 56;
               default -> 41;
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

   private static void a() {
      j[0] = "\n-GRE!\u00167E\u000e_5\u00064\u000e\u001f[=\u00001TR^9\u00153\u000eѡ";
      j[1] = "r.\u001d\u0017W+l&\u0007X57k;";
      j[2] = "\u0010&\u0003\u007fiO\f<\u0001#s[\u001c?J2wS\u001a:\u0010\u007frW\u000f8Jҩ";
      j[3] = "nb";
      j[4] = "\u001fp\u001b)\"w\u0014\u007f\nfXs\u0007~\u001a)nw\u0010";
      j[5] = boolean.class;
      k[5] = "java/lang/Boolean";
      j[6] = "\u001f4|=3h\u0014;mrNp\u0007<d;";
      j[7] = "W:t\u0010l\b\"\u001a\u007f\u001f}G_\u0002l\u0018t\u000e7";
      j[8] = double.class;
      k[8] = "java/lang/Double";
      j[9] = "\u0003\u0007xbzh\u001f\u001dz>`|\u000f\u001e1/dt\t\u001bkbim\u0005[m)fy\t\u00071\u0005Zx\u0002\u0011z>i\u007f\u0000\u0010-\b";
      j[10] = "zO<\u00055@fU>Y/TvVuH+\\pS/\u0005&E|\u0013)N)QpOub\u0015P{Y>Y\"G'y";
      j[11] = "\u0013&\u0012Lyf\u00118[/r}\u000e=\rQk;\u001a\u0007\u0001\u0003pb";
      j[12] = "M\u0014\nEY&Q\u000e\b\u0019C2A\rC\bG:G\b\u0019EJ#KH\u001f\u000eE7G\u0014C\rD=VH$-D=V4\b\u0005O6P\u0003\u001f";
      j[13] = "[j1\u000b\u001f\u0002[j&W\u0013\rA!&I\u0013\u0018FPv\u0016@";
      j[14] = void.class;
      k[14] = "java/lang/Void";
      j[15] = "]\u001c5\u0005J>A\u00067YP*Q\u0005|HT\"W\u0000&\u0005Y;[@ NV/W\u001c|y]%V\u000b hW%F\u000b*_";
      j[16] = int.class;
      k[16] = "java/lang/Integer";
      j[17] = "O#Z6_\u0011O#MjS\u001eUhMtS\u000bR\u0019\u001d,\u0000";
      j[18] = "iL2!P\ntYj\u0003\u0011\u0007l_";
      j[19] = float.class;
      k[19] = "java/lang/Float";
      j[20] = "$P\u0014\t*n&N]j!u9K\u000b\u001483-";
      j[21] = "Q\t3\u0007\u0019^M\u00131[\u0003J]\u0010zJ\u0007B[\u0015 \u0007\u0002FN\u0017zŕ";
      j[22] = "\u001fMh#\u0006\n\u0014Bylg\u0004\u001fI}6";
      j[23] = "vNy\nHGjT{VRSzW0GU@|\u0012|MTV7~wJ^\u007fxR\u007fC_@[]mA";
      j[24] = ":\u0000=TvT1\u000f,\u001b\u001bP1\u0013\u0018P)M5\u000f(P";
      j[25] = "EOzqGeN@k>$h[F";
      j[26] = "!(\u0000=C9=2\u0002aY--1Ip]%+4\u0013=Ѯ";
      j[27] = "Cy\u001e\"\u0017|_c\u001c~\rhO`Wo\n{I%\u0015c\u0002nEe\u001e\")fKl\u001c~";
      j[28] = "^\u0006U\u0012/aB\u001cWN5uR\u001f\u001c_2fTZ^S:sX\u001aU\u0012\u0014X^\u0013";
      j[29] = "\u0015A*R\u0007\\`a!]\u0016\u0013\u0001o*V\u0012Iu";
      j[30] = "1\t\\\u001c?f/\u0001FSXg>\u001aK\t~a";
      j[31] = "r\u0016\u0004DR&n\f\u0006\u0018H2~\u000fM\tO!xJ\u0000\u0005M>|\n\u0007Dc<p\t\u0002\u0004D\u001e|\n\u0002\rE!";
      j[32] = "M\u001dF\u001cB5S\u0015\\S//K\u0010U\u001e\u0018)H\u0012";
      j[33] = ")L\u0006R\u0007B5V\u0004\u000e\u001dV%UO\u001f\u001aE#\u0010\u0002\u0013\u0018Z'P\u0005R6X+S\u0000\u0012\u0011s'J\u0000";
      j[34] = "`\u0015\u001ex\u007f.|\u000f\u001c$e:l\fW5b)jI\u001a9`6n\t\u001dxL9|\u0013\u000b7n/L\b\u0014;l5k";
      j[35] = "v\u0018&*(D\u00038-%9\u000b~ >\"0B\u0016";
      j[36] = "\u0003%]]\u001e%\u001f?_\u0001\u00041\u000f<\u0014\u0010\u0003\"\tyY\u001c\u0001=\r9^]/?\u0001:[\u001d\b\u0014\r#[W!5\u0018?U\u0017(1\u00186";
      j[37] = "|s*\rt\nb{0B<\nxq(\u00055\u00118B.\t>\u0016us(\t";
      j[38] = "\u0002\u0002a\\d\f\u001e\u0018c\u0000~\u0018\u000e\u001b(\u0011y\u000b\b^e\u001d{\u0014\f\u001eb\\U\u0016\u0000\u001dg\u001cr,\u0019\u0019j\u0001";
      j[39] = "L6\u000b}l\u0015P,\t!v\u0001@/B0q\u0012Fj\u000f<s\rB*\b}]\u000fN)\r=z$B0\rw_\u0012D1\u00016p\u0014g%\u00182";
      j[40] = "\u0000=\fk9v\u000b2\u001d$Tv\u000b/\t";
      j[41] = "l\bn6H.r\u0000ty\u0015/t\fy:H\br\u001b}6\u000b";
      j[42] = "\u001dXTq\ti\u0001BV-\u0013}\u0011A\u001d<\u0014n\u0017\u0004P0\u0016q\u0013DWq\u000bn\u001dIV,\bu\u001cM\u001d\u001c\u0014q\u001fK];+n\u001dIV,\bs\u0000";
      j[43] = "[kQY\u0012pGqS\u0005\bdWr\u0018\u0014\u000fwQ7U\u0018\rhUwRY\u0010w[zS\u0004\u0013lZ~\u00184\u000fhYxX\u00130w[zS\u0004\u0013lZ~e\u001e\u000en";
      j[44] = "2L Jih.V\"\u0016s|>Ui\u0007to8\u0010$\u000bvp<P#Jzo:K*\u0001uisN&\u0016hx/\u0010\u000e%iz";
      j[45] = "_F(rb=*f#}srKh(vw(?";
      j[46] = "P\b@$Z\u0014%(K+K[D&@ O\u00010";
      j[47] = "xtL\u0017H\u0012dnNKR\u0006tm\u0005ZU\u0015r(HVW\nvhO\u0017J\u0015xeNJI\u000eya\u0005zU\nzgE]j\u0015xeNJI\u000eyaxPT\f3VYVY\u0002duN]y\bzkJW^";
      j[48] = "(w\u000bQ{#]W\u0000^jl O\u0013Yc%H";
      j[49] = "j=XN\u0016wv'Z\u0012\fcf$\u0011\u0003\u000bp`a\\\u000f\tod![N\u0001zf*O\u0014\rmk<\u0011#\u000boh.Q\u0004!zf*O\u0014\rmk";
      j[50] = "zz1\u000fwRf`3SmFvcxBjUp&5NhJtf2\u000fuUzk3RvN{oxbjJxi8EUUzk3RvN{o\u0005HkL1E3UmHqX$NfBf{9S";
      j[51] = "\u0007%.aW\u001c\u001b?,=M\b\u000b<g,I\u0000\r9=aL\u0004\u0018;gՋ";
      j[52] = "I]5\u001f\u001bLWU/PvVNL\"\fTMLN";
      j[53] = "pGo\t~\u0002l]mUd\u0016|^&Dc\u0005z\u001b{Bx\u0003v[o\t_\u0012kAaIk";
      j[54] = "c\u0004,\u000b~i\u007f\u001e.Wd}o\u001deF`ui\u0018?\u000bmleX>Qep\u007fX$Gfyo\u00028\u000b_\u007f~\u0019'In}~";
      j[55] = "e1}t`\u001by+\u007f(z\u000fi(49}\u001com{4{\u0003k7s5|@K-s7s\u001ac,t";
      j[56] = "!gwcYL=}u?CX-~>.DK+;u;NW:;U;NW:We>";
      j[57] = "}=";
      j[58] = "G\u000f\u0007\u0019Z\u001f[\u0015\u0005E@\u000bK\u0016NTG\u0018MS\u0001YA\u0007I\t\tXFDm\u001c\u0013^F\r";
      j[59] = "f38^\u0001cz):\u0002\u001bwj*q\u0013\u001f\u007fl/+^\u0012f`o-\u0015\u001drl3q9 u`2,\u001f\u0001wk-:";
      j[60] = "&hC0\u0013Z&hTl\u001fU<#Tr\u001f@;R\u0004/N";
      j[61] = "\t7@>O[\t7WbCT\u0013|W|CA\u0014\r\u0000#\u0015";
      j[62] = "q\u0015\u000e:\u001d/m\u000f\ff\u0007;}\fGw\u00033{\t\u001d:\u000e*wI.x\u00008\u007f\u000b\u001a";
      j[63] = "H0\u007f\b\u0013\u000bT*}T\t\u001fD)6E\r\u0017B,l\b\b\u0013W.6T\u0004\u0010C'j\bĐ";
      j[64] = "1Ov~7}*Fw\u0011\u009d\u0002+Vn,<9%\u0015x";
      j[65] = "tP=\u0003z9.WrLE*&S#\u001aEq*Z\"\u0016='4@}|u#tQx\u00045;0EB\u0015z:2@)\u001f&!:<";
      j[66] = "U{\u0012q<3\u000bc\u0013!N(\u0006w\u001d,4R\u0001(@>\u007f#Pu\u0003~N;Tk\b=%1\bp\u0000A";
      j[67] = "E%*N?<\u0005=nZ\u0005+\u0018:N_\u007f%\u0013)JBi8\u0015F)Lx=\u0010\"\u007f\u001ey}ux-C9/\u001fv*QaD";
      j[68] = "b\u001dN\u0011f$4OOQ\u0003-8\u001eH7b<>r\u000f\u0007~9;\u0016YU\u007fy^IW\u0011:*1\u000f\u000e\u00019@";
      j[69] = "#7nBpn8>o-Ǭ\u0011|5f\u0014\u007f~:lv\u0017";
      j[70] = "\u0012p\u0019?\u0001m\n,\u0004}=<\u001bn)kT/\u000bh\n}=-\t{Zh\u0006#Jmg";
      j[71] = "B&fZf\u0019\u0016$}\f\nLF2t<wHl3}\u0002cDKT$\bw[B0rZv\u001b'1j\u00197N\u001ceh\u0002a\"";
      j[72] = "4WF\u0015c[1J\u0013\u001cXY?L6\u00149_)]\u0004p(R7\u000b\u001fM'O<\u000e\u007f";
      j[73] = "\\!\u0007\u0005\u0011aO8\u000b\u0012 nW&\u001c}\u001c~C%\u001f\u0019J,Bez\u0002\u001eo\u0000d\u0019\u001eRoW\\\u0013BZhB7\u0019\u001eA`>";
      j[74] = "\fs\u0003Y?\b\r\"_\u001d\u0006\u0002\u000es\u001c\u0006k\r\bga\u001dy\u0002IrZ\u0013:\u0014t";
      j[75] = "no&irF.wb}HR$ef_4D?jv\u0004tQ#u|`\"\u0003\"5\u0019:p^bgs4wL:\f'<(\u00025f);:Z^f\u007f=9\u0007;|$54>`4y8#Tn3k`H";
      j[76] = "b\u001a9\f\u0018\u00068\u001dvC'\u0012;\u001aF\u001a\u0018\u0005$\n-\u0010D\u001e,v";
      j[77] = "W\\b8)\u0000\u0001\u000ecxL\u001f\u0016Yd=6\u0005\r\\\u001f+*]\u001a\nz1qU\u00173#.1\u001d\u000eWu|0]k";
      j[78] = "qnOz\u0010{&.\u000bhJ\u000bՉWH~\u000b2\"8\u000e'\u001b1H";
      j[79] = "a[H\u001c\u001a\u0007o\u0018^!\u000eQzC_L5R\u001f]\u0011\u0018L\u0001/\u0014][\u0015<$@X\u0018\u001eSb\u0019H\u001bt";
      j[80] = "`!3D.f&9gI\u0017˃Yc8Ke;i&c\u0007jiY3<Cn%29`XfY";
      j[81] = "^7^\u0010\u00163E>_\u007fЭLP7\u0016\u000eJ)Jl\u001e\u0003";
      j[82] = "!,\u0019\u000e)h{+VA\u0016}d)\u0019+{zb)\u0000\u001er|\u001e~^\u0011*ztpY\u0003r\u0011 x\u0006M}{.\u007f\u0014\u0015\u0016/& Z\u001a|!!2\u0002q()~|\r\u001b&.l$f\u001bp(oy\u0003\u0001+ b@\u000fNlhb+\u0005\u0012w`\u001e";
      j[83] = "|\u001d\u0000#\t&g\u0014\u0001L\u0005Y#B\u001a+\\7#E\u000e+lb!\u0010\u0016|\u0002b&\u0004\u0016L";
      j[84] = "\u0014\u000b-'A,BY,g$4O 7!I2c\r+3$tG\u0019);@\"\u0015\u0018i^";
      j[85] = "]@-9&\b\u001fD$$<p\u001f\u0014?\u0004/\n\u0003\u001d'\u0018*\u001e\u001f\u0014?_zH\u0004E(5tO\u0016\u001dC6{\n\u001d\u0005(<'\u0011\u0015y";
      j[86] = "\u001c\"\u0017B\u0005P\u0005f\u001a\u0012xT\u0017\"F/\u0002X\u0016(MC\u0017X\u0000g+";
      j[87] = "\u001cSDV3\u001eJ\u0001E\u0016V\u001eMZVS6zJZ\u0000^o\u001fP\u0001\bSV";
      j[88] = "!\u0018oMsQwJn\r\u0016Tf:wLjD\u001dLvM/_r\n/],5";
      j[89] = "]B\u0016TO#FK\u0017;ө\\SB^J\u00139I\u0019VG";
      j[90] = "\u000e\rh<,\"\t\b:h@z\b\u001f10,H\\Sah@#\n\u001e(2$uX\u001fhW) \u001f\u001a-<#|\u0004\u0012Q";
      j[91] = "h2~(>`h5j(\u000ea>wP\"uu:dxO2a.rp+d3/2\u0015";
      j[92] = "8M\"wx0#D#\u0018ŠOb\u00133$v%l\u0014!|";
      j[93] = "I'\u007fQY\u0001\u001cl*\\0A\u0011-\u0000XLC\u0017%E\u000eB\u0003\u0016<}[\tV\u001bU";
      j[94] = "_pR*B\tDySEH\u001bGXD#[,VpO(]\u001bA\u0016\u0013&\u0018\u001b\u0001nS>\\\u000f;";
      j[95] = "#\tzn\u0004\u00028\u0000{\u0001̔}|\u000br8\u000b\u0012:Rb;aC\u007f\u000f7j\u000bMx\u001do\u0001";
      j[96] = "eTHL\n\n>\u0004IAg\\l\u0014\u000e(\tAp\u0014\u0002M\u0000\\eTr";
      j[97] = "j\fy\u0005\u0007b>\u000ebSk6b\u0002N\\\n0t\u0013|8\u001b=jEg\u0005\u0014 a@\u0007";
      j[98] = "u;\u001bu;/wjZugR4a^D<37}Ae\u001d5<\u0006O -+0mE|6#L";
      j[99] = "LMx\u000b\u007fEL@?TBՑ-G\u007f\u0005?\u0002GH8[x";
      j[100] = "e~li\u001eQ1|w?r\u0005mpI)\u0018!giw=\u0014\u0006{\fl+\u001bWn7bh\rj";
      j[101] = "\\\f&B\u001e/\n^'\u0002{1\r\u001b?R\u0010&`\f&YA)\u0003\\?W\u0011K\u000f\u001e9\u0001\u0019(_\u00077Q{w\u000f\u001e\"^\u001f!]\u001fb;";
      j[102] = "0#5*<w7&g~P/61l&<\u001dgs0{oJ1+50i/+p==P";
      j[103] = "\u0016+ d\u001f)M{!iry\u001b`\\m\u0002er ~yKs\u001df'iH\u0019";
      j[104] = "Qn3\u0013wd_-%.r;Bx .p`Uh&Ez<N`Z";
      j[105] = "?@6\u007fXM$I7\u0010p2e\u001e',VXk\u00195t";
      j[106] = ",\u0015\f\n'\u0007.DM\n{znCP\u001b0\u001dobV\u0010KD-H\r\u000b!J*ZU`uBu\u0014Z\n{EgL1^s\u001a)C[Pt\bq(\u000fX+F~B\u0001_9\u001e\u0015A\u000e\u001a2\u0006~KR\u0001:z";
      j[107] = "\u000e\u0019\u00198$I\u0019Z@aZ}/n'ia\u0019_\\I~\"@\u0006";
      j[108] = "'HyR?Zw\u0019`Pg8ͧw?\u0006\u007fS!\u0015oWfQy";
      j[109] = "Wp\u0007\"\rWPuUva\u000fQb^.\r=\u0005.\u000exa\u0000Z'Op\u0004\u001a\u0001/BI\u000b\f\u0005o\u0007,\u0011W\rb>";
      j[110] = "-d\u0012XBxj \u001c^x~<`>\u001a\u0017l4q\u0011\u001c x+g\u001a\u001axk!l\u0005\u0006\u0014~!zJ`\u0005j=-\u0011\u001f\u0001 h\"w";
      j[111] = "kb~U\u000e\u000b))t\u0001k^{'PC\u0011K{=gs\rMl*\u001bLRJj\"}^R]k[";
      j[112] = "@DWyZ\u007fN\u0007AD](R;P?E4N^Y\"Pt>\u0000Z=\r.QF\u0003-\u000eD";
      j[113] = "\fX\u0005x\\5\u0002^Rz?Ө~\u001c\nh\u0006-\u0011ZSx\u0005";
      j[114] = "o]\u0014\u00188\u000e:_\u0003\u001eRĘ\u0002\u001c\u0016^+TfJD_k1>O\u0004Z7Uh\u001d\u0005\u001aR";
      j[115] = "ELs\n4BBI!^X\u001aC^*\u00064(\u0017\u0012z[XCA_3\u0004<\u0015\u0013^sa";
      j[116] = "M\u0002_W]#V\u000b^8~\\W\u001bG\u0005VgYXQ8";
      j[117] = "=\u001c_Ll\u0000\u007f\u0018VQvxy]]Cr\u0015\u0004L\u000ePw\u0004oFRK\u007fx";
      j[118] = "V&,3\u0004g\u0000t-sax\u0012-06a?\u00054(/\u0005iW5hJ\u0011g\u000fr1w\u001ez\u0004wQ";
      j[119] = "IT0,9$\u0017L1|K*\u001aB\tq-)\u001aD>fKz\u001bA,#2 \u001c\u000ec\u001c";
      j[120] = "\u0015=\b9fT\u000e4\tVƢ+Hb\u00170aS\nf\u001e-{";
      j[121] = "uU\u0012\u0005i33MF\bPc!Rz\u0002=b-^\"D?q5KF\u0012mpu.";
      j[122] = "\u0006!\u0015\u001b9VO`UJf$Df\u0002P0^^q\u0005+5_Nk\u0018N<B[+hBd^Fg\u0003H8EN\u001b";
      j[123] = "]5o44{Fh88Z\"\\0^;b'\u0001=45e5YV`=:{V<n:(#=hfef,Wfaw>G";
      j[124] = ";CQ,\u007f,yGX1eTy\u0011E-y0\u0002D\u0007*!?hJ\u00008yTkEE3a?a\u0019^;\u001d";
      j[125] = "l8\u000f%s\u001db{\u0019\u0018fG`*fr{\u001fc~\u0003h \u0017nG";
      j[126] = "g0\u0013\\gf1b\u0012\u001c\u0002y&5\u0015Yxc=0nOd;*f\u000bU?3'_\u0004C;sb:\u001e\u00183~[c\u0001X{g?5SY;\u0002";
      j[127] = "Hx.&b@F;8\u001bm\u0007[}.gk\u00016cw!h\u0016\u00068' e{";
      j[128] = "\u0017:\\&S|\u0019yJ\u001bT+\u0005\fQ\u007f=\"\u0013~T%TwP<Q\u001b\u0006#\u0010|_t@z\u0000\u007f5";
      j[129] = "\u0005WK'\u0015IR\u0017\u000f5O9ǘnL#\u000e\u0000V\u0001\nz\u001e\u0003<\u0007H=\u000eEW\r\u0014&\u00069";
      j[130] = "b\u001f\"3\u0012_y\u0016#\\г :\u0016.%\u0012DlD/ew";
      j[131] = "E$3\tl\rE)tVQճ$vuKaWV?4\u000b0\b";
      j[132] = "qJs0wQjCr_sUUK|2hCy,<gr\u0012~F2``J\u0015\u0012:?.E\u007f\u001c=-v..H{fxAh\u0011ke\u0012";
      j[133] = "^/\u0013\u0001R\u0014\u001d\u007fO\n\tf\u001fq\u0018\ni_]w\u000b@\u001b\u001c\r+\u0000\u001bi";
      j[134] = "\u001cqv\u0011Sh\u0007xw~Ԙ\u0017Dxz\u0007Ss\u0012*{G6~Gm~\u0002]t\u001bvv~";
      j[135] = "9~(\u0006*{n>l\u0014p\u000bϛG/\u000212j(i[!1\u0000";
      j[136] = "+\tnf=(7\u0003'eSy?\b{!:j?5g=/\u007f\"*w /\u00167\u001chf?-c\u001es0S-6\u0017/1<ko\u0007,[hr+W|4.+;T\u0016%,\u007fo\u0000-+oiR";
      j[137] = "5DA;$r;\u0007W\u0006%$7;B`s8r^X;{5KUSw:9.\\NbzI";
      j[138] = "#)Y%[Ka-P8A3u}K\u0019TUv}M\u0003TRupKC\u0007\u000bz,\\)\t\fht7}\u0001S&{]s\u0006A~\u0010\t{Y\u000fqz\u0007|KW\u001a";
      j[139] = "i?e^D\u0015g|scQRm-e\u0006*Up#s]VI*+5c";
      j[140] = "\u0014-\u0004A\u0015\u000fAfQL|KQ6XZ\u0018^W2>M\u0017U\u00150Z\u001c@]T_RJ\u001e\tD;\u0003\u001d\u0016H+3A\u0011\u0016JKa\u0005_\u00047";
      j[141] = "0\u0017!IZkfE \t?tp\u0011&LDPm\u0004<0\u0003`q\u00019TU2pA\\\u000b[v5\u00123M\u0002f6x";
      j[142] = "0W0(9\u0007e\u001ce%PGr^j\r9CuDzHoM5Ecp:\u0006`H\n";
      j[143] = "O&Lwm\u0018\bbBqW\tI9B\",\nx9L*>\u0017_^M-)H\u000f`Uq4\n3bF2.\u0014W4\u00143nqNgL$2K\f,FpW";
      j[144] = "zu2&1\u001f~?g)W\u000fjr\u0005j8\u000fju\"v0\u0006|\u000e#.2\u000bb4ae8_\u0007t&+:\u001d\u007fmb&j`;a#n2\u0004m3\".W\u001exgcyl\u0010;q^";
      j[145] = "]8-V\b=Z=\u007f\u0002de[*tZ\bW\fk/\u0003X\u0000\\0-L]eFk%Ad";
      j[146] = "!J%~\u0017,/\t3C\u0005p\u0016O6*\b\u0017 \u000b2}At<G2*yhaKr{\u001at-K%C";
      j[147] = "X_9\":\bCV8Mɮw\u0002\u0001(q4\u001d\f\u0006:)_";
      j[148] = "\u0000s}a&\u0019B8w5CM\u001c,yq##F.a3)L\u0000wq0C\\\r& ;$ZD4w\n";
      j[149] = "@*mS4\u0011G/?\u0007XIF84_4{\u0012ti\u0002X\u0010D9-]<F\u00168m81\u0013Q=(S;OJ5T";
      j[150] = "\u0006*l\b\u0018~\u001a %\u000bv8\u0005*\u007fX\r;67{H\u0013-\u00191o5J/\u00024qQ\u001c}\u0003t\u0014\u000e\u00129F'{HK)EMjJ\u001f}\u0011vd\t\t@";
      j[151] = "G:lHl\n\u0011hm\b\t\u0003\u0002(xUr/\u00143vKd%\u0012.|15\u0001\u0006,tUcS\u0007l\u0011\nm\u0017B?~L4\u0007AU";
      j[152] = "\u000e|H\u000bQ\u0003\u0015!\u001f\u0007?Z\u0007oy\u0004\u0007_Rt\u0013\n\u0000M\n\u001fG\u0002_\u0003\u0005uI\u0005M[n!AZ\u0003T\u0004/FH[?";
      j[153] = ",mdY\u0010I\".rd\u001f\t\u001fwu\u0018\u000frivt]\u0014\u001d//d^~";
      j[154] = "0=\u0001B2n\"k\u000bWO/_:\u0000S6f;lRRv\u0003ci\u0012W*g5;\u0013\u0017O";
      j[155] = "^9\u0015\u0010\u001d#E0\u0014\u007fǬ\\\u0001;\u001dF\u00123Gb\rEx";
      j[156] = "\tW7U\fH\u0012^6:ɷ7\u0007W\u007fKPR\u001d\fwF";
      j[157] = "m)H\u00150E-,ZZ:!:uY\u0000'vm+\tYK\u0018jv\u000f^;Y8kHX";
      j[158] = "8`wOC\u0004t<qS|\r$xGV\u001a\u001e$tp1\u0001[,oi\u000bC\u0010&;\f";
      j[159] = "yt-i+@`0 9V^ji|\u0004jW~ut`<\u0005\u007f5\u0011";
      j[160] = "d\u000f\b\u001ex\u000b&\u000b\u0001\u0003bs2[\u001a#q\t:R\u0002?t\u001d&[\u001ax$K=\n\r\u0012*L/Rf";
      j[161] = "\u0014}\u0004,e0ReP!\\Ŝ-?\u000f#.m\u001dzTo!?-";
      j[162] = "\u0000V\u001bg)o\u0012V\ffPf\u001f\u0013%v,i\u0015\u0003,r,`r\u0017\u000fyj0\u0011\u0016^%.\t";
      j[163] = "X\u000e\u0016k\u0002PDT\u001e-<EE\u00180}@GCi\f$\u0005\u0014\u001eYEhFM#R\u0011m\u0005FL\u0014H}\u0006,";
      j[164] = "hv>\u0016Xo\u007f5gO&^D\f\\f&m?s=UHz|*d";
      j[165] = "\u001dy\b`\u007f'\u0006p\t\u000fĖX\u0007`\u00102tc\t#\u0006";
      j[166] = "+\u001e\u0002Z8\b<][\u0003F\t*Yf(\ff-C\u0005\u0016\u007f\u00037\u0018\r\u001bF";
      j[167] = "~u\\#\u0014=!sJ*\t\u0000\u0003\bb\u001c/ZGp\u0018)\u0014rz/\u001e?\u001do";
      j[168] = "sA!(1#1E(5+[%\u00153\u0014>=&\u00155\t=51\u00153Nmc*D$$cd8\u001cOpk;v\u0013%~l).xqv3g!\u0012\u007fq!?J";
      j[169] = "+\u001aC08\u0001}\u0004YoR\u001cw\u0007E7>.'B\u0019lby%\t\u001f0;ApBJ=R";
      j[170] = "cdB.0/56CnU 8mC>4-$\u000bP*7q=h\u000039!_0[.l!0v\u0002>oK";
      j[171] = "@s/;\\wX/2y`&Im\u001ae\u0005,Mw=N\t5M\u0011mm\u001d0Au;?\u001cp$t#|]%\u001f !g\u000bI";
      j[172] = "25\u001a8B\u0017p1\u0013%Xo`h\u001d;Xo0h\rgJ\u0000v1\u001dd Q3lH5J_4~\u0010^\u001eWk0\u001f4\u0010Pyht7\u001f\u0015rp\u001f=C\u000ez\f";
      j[173] = "n,aD'Q.4%P\u001dF33\u0010N{U\u001e\"?F}U^qfI!B4\u007fa[y)";
      j[174] = "\u0005~~pB+^!el\\\u0014Y*\u001e/\u0002hM:zo\u0007z\u00020";
      j[175] = ">\u0003}\u001d\u00024&_`_>e7\u001dHC[o3\u0007o|Dm1\fx_YpZ\u001d{A\u000603Z?O\u0000\n";
      j[176] = "\u0012\\9%t \tU8Jʐ_OAx7(`\tY,:";
      j[177] = "B\u0001L3\u0003/LBZ\u000e\u0016sF\u0002%7U%M\u000f\\h\u000f%YN%gRnE\u0002Nm\u000euM~";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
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

   private static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field b(Class var0, String var1, Class var2) {
      Field var3 = a(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = b(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field c(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = k[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               j[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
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
               var12 = b(1605128676317036L, 0L);
            }
         }
      }
   }

   private static Method a(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method b(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = a(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = b(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method d(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = k[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = b(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = a(var23, var10, var15, var13, var14);
            if (var26 != null) {
               j[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(1605128676317036L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = b(var27[var18], var10, var15, var13, var14);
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
               var23 = b(1605128676317036L, 0L);
            }
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 253 && var8 != 193 && var8 != 226 && var8 != 250) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'd') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'e') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 253) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 193) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 226) {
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

   private static Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = a(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_DBFDE9" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
