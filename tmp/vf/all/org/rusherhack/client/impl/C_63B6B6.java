package org.rusherhack.client.impl;

import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.ints.IntList;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.hud.HudElement$SnapPoint;
import org.rusherhack.client.api.feature.hud.TextHudElement;
import org.rusherhack.client.api.ui.window.WindowViewHandlerBase;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Pair;
import org.rusherhack.local.LocalAccess;

public final class C_63B6B6 extends TextHudElement {
   private final BooleanSetting Π;
   private int Ș;
   private int υ;
   private final BooleanSetting ɥ;
   private static final long Ĭ;
   private final LinkedList<Long> Ȑ;
   private final IntList Ȩ;
   private int ņ;
   private int ъ;
   private static final long e = C_D10D50.a(-4861673511923857597L, -1306280827801051143L, MethodHandles.lookup().lookupClass()).a(79474188926153L);
   private static final String[] f;
   private static final String[] o;
   private static final Map p = new HashMap(13);
   private static final long q;
   private static final Object[] u = new Object[73];
   private static final String[] v = new String[73];

   @Override
   public String getText() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_63B6B6.e J
      // 003: ldc2_w 10729595861815
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w -5296271718324395563
      // 00b: lload 1
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_C38417.Ș ()Z
      // 011: istore 3
      // 012: aload 0
      // 013: astore 5
      // 015: aload 5
      // 017: ldc2_w -5303543530166493642
      // 01a: lload 1
      // 01b: pop2
      // 01c: pop2
      // 01d: getfield org/rusherhack/client/impl/C_63B6B6.Π Lorg/rusherhack/core/setting/BooleanSetting;
      // 020: ldc2_w -5296706253868301197
      // 023: lload 1
      // 024: pop2
      // 025: pop2
      // 026: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 029: checkcast java/lang/Boolean
      // 02c: ldc2_w -5296988506015050365
      // 02f: lload 1
      // 030: pop2
      // 031: pop2
      // 032: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 035: iload 3
      // 036: ifne 067
      // 039: ifeq 06a
      // 03c: goto 04c
      // 03f: ldc2_w -5297564112133536672
      // 042: lload 1
      // 043: pop2
      // 044: pop2
      // 045: checkcast net/minecraft/class_151
      // 048: invokestatic org/rusherhack/client/impl/C_63B6B6.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 04b: athrow
      // 04c: aload 5
      // 04e: ldc2_w -5297452867644132138
      // 051: lload 1
      // 052: pop2
      // 053: pop2
      // 054: getfield org/rusherhack/client/impl/C_63B6B6.υ I
      // 057: goto 067
      // 05a: ldc2_w -5297564112133536672
      // 05d: lload 1
      // 05e: pop2
      // 05f: pop2
      // 060: checkcast net/minecraft/class_151
      // 063: invokestatic org/rusherhack/client/impl/C_63B6B6.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 066: athrow
      // 067: goto 07c
      // 06a: ldc2_w -5303111823317387112
      // 06d: lload 1
      // 06e: pop2
      // 06f: pop2
      // 070: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 073: ldc2_w -5297223867733125803
      // 076: lload 1
      // 077: pop2
      // 078: pop2
      // 079: invokevirtual net/minecraft/class_310.method_47599 ()I
      // 07c: ldc2_w -5296746621701279967
      // 07f: lload 1
      // 080: pop2
      // 081: pop2
      // 082: invokestatic java/lang/String.valueOf (I)Ljava/lang/String;
      // 085: astore 4
      // 087: ldc ""
      // 089: astore 0
      // 08a: aload 5
      // 08c: ldc2_w -5303292819982236639
      // 08f: lload 1
      // 090: pop2
      // 091: pop2
      // 092: getfield org/rusherhack/client/impl/C_63B6B6.ɥ Lorg/rusherhack/core/setting/BooleanSetting;
      // 095: ldc2_w -5296706253868301197
      // 098: lload 1
      // 099: pop2
      // 09a: pop2
      // 09b: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 09e: checkcast java/lang/Boolean
      // 0a1: ldc2_w -5296988506015050365
      // 0a4: lload 1
      // 0a5: pop2
      // 0a6: pop2
      // 0a7: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0aa: ifeq 128
      // 0ad: sipush 31369
      // 0b0: ldc2_w 8846140881951847208
      // 0b3: lload 1
      // 0b4: lxor
      // 0b5: pop2
      // 0b6: pop
      // 0b7: ldc " [Avg: %s, Min: %s, Max: %s]"
      // 0b9: ldc2_w -5300379250138222722
      // 0bc: lload 1
      // 0bd: pop2
      // 0be: pop2
      // 0bf: checkcast java/lang/String
      // 0c2: bipush 3
      // 0c3: bipush 1
      // 0c4: dup
      // 0c5: pop2
      // 0c6: anewarray 112
      // 0c9: bipush 1
      // 0ca: dup
      // 0cb: pop2
      // 0cc: dup
      // 0cd: bipush 3
      // 0ce: bipush 4
      // 0cf: iand
      // 0d0: bipush 1
      // 0d1: dup
      // 0d2: pop2
      // 0d3: aload 5
      // 0d5: ldc2_w -5296869106321685295
      // 0d8: lload 1
      // 0d9: pop2
      // 0da: pop2
      // 0db: getfield org/rusherhack/client/impl/C_63B6B6.ņ I
      // 0de: ldc2_w -5300231601170554878
      // 0e1: lload 1
      // 0e2: pop2
      // 0e3: pop2
      // 0e4: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0e7: aastore
      // 0e8: dup
      // 0e9: bipush 2
      // 0ea: bipush 3
      // 0eb: ixor
      // 0ec: dup
      // 0ed: dup
      // 0ee: pop2
      // 0ef: aload 5
      // 0f1: ldc2_w -5297724880883113148
      // 0f4: lload 1
      // 0f5: pop2
      // 0f6: pop2
      // 0f7: getfield org/rusherhack/client/impl/C_63B6B6.Ș I
      // 0fa: ldc2_w -5300231601170554878
      // 0fd: lload 1
      // 0fe: pop2
      // 0ff: pop2
      // 100: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 103: aastore
      // 104: dup
      // 105: bipush 2
      // 106: bipush 1
      // 107: dup
      // 108: pop2
      // 109: aload 5
      // 10b: ldc2_w -5297379017367989002
      // 10e: lload 1
      // 10f: pop2
      // 110: pop2
      // 111: getfield org/rusherhack/client/impl/C_63B6B6.ъ I
      // 114: ldc2_w -5300231601170554878
      // 117: lload 1
      // 118: pop2
      // 119: pop2
      // 11a: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 11d: aastore
      // 11e: ldc2_w -5303217564028028457
      // 121: lload 1
      // 122: invokedynamic r (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_63B6B6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 127: astore 0
      // 128: aload 4
      // 12a: aload 0
      // 12b: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 130: areturn
   }

   @Subscribe
   private void Ȃ(EventUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_63B6B6.e J
      // 003: ldc2_w 124960460357143
      // 006: lxor
      // 007: lstore 2
      // 008: aload 0
      // 009: aload 1
      // 00a: astore 0
      // 00b: astore 1
      // 00c: ldc2_w -910582892643661520
      // 00f: lload 2
      // 010: pop2
      // 011: pop2
      // 012: invokestatic org/rusherhack/client/impl/C_C38417.Ԟ ()Z
      // 015: ldc2_w -916491867928363592
      // 018: lload 2
      // 019: pop2
      // 01a: pop2
      // 01b: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 01e: ldc2_w -910850198573576075
      // 021: lload 2
      // 022: pop2
      // 023: pop2
      // 024: invokevirtual net/minecraft/class_310.method_47599 ()I
      // 027: istore 0
      // 028: istore 4
      // 02a: aload 1
      // 02b: dup
      // 02c: ldc2_w -910661016993973799
      // 02f: lload 2
      // 030: pop2
      // 031: pop2
      // 032: getfield org/rusherhack/client/impl/C_63B6B6.Ȩ Lit/unimi/dsi/fastutil/ints/IntList;
      // 035: iload 0
      // 036: ldc2_w -909873437148802588
      // 039: lload 2
      // 03a: pop2
      // 03b: pop2
      // 03c: invokeinterface it/unimi/dsi/fastutil/ints/IntList.add (I)Z 2
      // 041: pop
      // 042: ldc2_w -910661016993973799
      // 045: lload 2
      // 046: pop2
      // 047: pop2
      // 048: getfield org/rusherhack/client/impl/C_63B6B6.Ȩ Lit/unimi/dsi/fastutil/ints/IntList;
      // 04b: iload 4
      // 04d: ifeq 0c8
      // 050: ldc2_w -917513176400850515
      // 053: lload 2
      // 054: pop2
      // 055: pop2
      // 056: invokeinterface java/util/List.size ()I 1
      // 05b: getstatic org/rusherhack/client/impl/C_63B6B6.q J
      // 05e: l2i
      // 05f: bipush 1
      // 060: dup
      // 061: pop2
      // 062: if_icmple 0a1
      // 065: goto 075
      // 068: ldc2_w -911066444596641472
      // 06b: lload 2
      // 06c: pop2
      // 06d: pop2
      // 06e: checkcast net/minecraft/class_151
      // 071: invokestatic org/rusherhack/client/impl/C_63B6B6.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 074: athrow
      // 075: aload 1
      // 076: ldc2_w -910661016993973799
      // 079: lload 2
      // 07a: pop2
      // 07b: pop2
      // 07c: getfield org/rusherhack/client/impl/C_63B6B6.Ȩ Lit/unimi/dsi/fastutil/ints/IntList;
      // 07f: bipush 3
      // 080: bipush 2
      // 081: ishr
      // 082: bipush 1
      // 083: dup
      // 084: pop2
      // 085: ldc2_w -910129758131992629
      // 088: lload 2
      // 089: pop2
      // 08a: pop2
      // 08b: invokeinterface it/unimi/dsi/fastutil/ints/IntList.removeInt (I)I 2
      // 090: pop
      // 091: goto 0a1
      // 094: ldc2_w -911066444596641472
      // 097: lload 2
      // 098: pop2
      // 099: pop2
      // 09a: checkcast net/minecraft/class_151
      // 09d: invokestatic org/rusherhack/client/impl/C_63B6B6.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0a0: athrow
      // 0a1: aload 1
      // 0a2: bipush 3
      // 0a3: bipush 3
      // 0a4: ixor
      // 0a5: iload 0
      // 0a6: aload 1
      // 0a7: dup_x1
      // 0a8: iload 0
      // 0a9: ldc2_w -911192573353073052
      // 0ac: lload 2
      // 0ad: pop2
      // 0ae: pop2
      // 0af: putfield org/rusherhack/client/impl/C_63B6B6.Ș I
      // 0b2: ldc2_w -910969860508741162
      // 0b5: lload 2
      // 0b6: pop2
      // 0b7: pop2
      // 0b8: putfield org/rusherhack/client/impl/C_63B6B6.ъ I
      // 0bb: bipush 1
      // 0bc: dup
      // 0bd: pop2
      // 0be: istore 0
      // 0bf: ldc2_w -910661016993973799
      // 0c2: lload 2
      // 0c3: pop2
      // 0c4: pop2
      // 0c5: getfield org/rusherhack/client/impl/C_63B6B6.Ȩ Lit/unimi/dsi/fastutil/ints/IntList;
      // 0c8: ldc2_w -909996972624161083
      // 0cb: lload 2
      // 0cc: pop2
      // 0cd: pop2
      // 0ce: invokeinterface it/unimi/dsi/fastutil/ints/IntList.iterator ()Lit/unimi/dsi/fastutil/ints/IntListIterator; 1
      // 0d3: astore 5
      // 0d5: aload 5
      // 0d7: ldc2_w -911277340908816623
      // 0da: lload 2
      // 0db: pop2
      // 0dc: pop2
      // 0dd: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0e2: ifeq 17f
      // 0e5: aload 5
      // 0e7: ldc2_w -910775779318959809
      // 0ea: lload 2
      // 0eb: pop2
      // 0ec: pop2
      // 0ed: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0f2: checkcast java/lang/Integer
      // 0f5: ldc2_w -910487757379217660
      // 0f8: lload 2
      // 0f9: pop2
      // 0fa: pop2
      // 0fb: invokevirtual java/lang/Integer.intValue ()I
      // 0fe: istore 6
      // 100: iload 0
      // 101: iload 6
      // 103: iadd
      // 104: istore 0
      // 105: iload 4
      // 107: ifeq 1a0
      // 10a: iload 6
      // 10c: aload 1
      // 10d: ldc2_w -910969860508741162
      // 110: lload 2
      // 111: pop2
      // 112: pop2
      // 113: getfield org/rusherhack/client/impl/C_63B6B6.ъ I
      // 116: iload 4
      // 118: ifeq 16b
      // 11b: goto 12b
      // 11e: ldc2_w -911066444596641472
      // 121: lload 2
      // 122: pop2
      // 123: pop2
      // 124: checkcast net/minecraft/class_151
      // 127: invokestatic org/rusherhack/client/impl/C_63B6B6.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 12a: athrow
      // 12b: if_icmple 15a
      // 12e: goto 13e
      // 131: ldc2_w -911066444596641472
      // 134: lload 2
      // 135: pop2
      // 136: pop2
      // 137: checkcast net/minecraft/class_151
      // 13a: invokestatic org/rusherhack/client/impl/C_63B6B6.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 13d: athrow
      // 13e: aload 1
      // 13f: iload 6
      // 141: ldc2_w -910969860508741162
      // 144: lload 2
      // 145: pop2
      // 146: pop2
      // 147: putfield org/rusherhack/client/impl/C_63B6B6.ъ I
      // 14a: goto 15a
      // 14d: ldc2_w -911066444596641472
      // 150: lload 2
      // 151: pop2
      // 152: pop2
      // 153: checkcast net/minecraft/class_151
      // 156: invokestatic org/rusherhack/client/impl/C_63B6B6.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 159: athrow
      // 15a: iload 6
      // 15c: iload 4
      // 15e: ifeq 0e2
      // 161: aload 1
      // 162: ldc2_w -911192573353073052
      // 165: lload 2
      // 166: pop2
      // 167: pop2
      // 168: getfield org/rusherhack/client/impl/C_63B6B6.Ș I
      // 16b: if_icmpge 0d5
      // 16e: aload 1
      // 16f: iload 6
      // 171: ldc2_w -911192573353073052
      // 174: lload 2
      // 175: pop2
      // 176: pop2
      // 177: putfield org/rusherhack/client/impl/C_63B6B6.Ș I
      // 17a: iload 4
      // 17c: ifne 0d5
      // 17f: aload 1
      // 180: iload 0
      // 181: aload 1
      // 182: ldc2_w -910661016993973799
      // 185: lload 2
      // 186: pop2
      // 187: pop2
      // 188: getfield org/rusherhack/client/impl/C_63B6B6.Ȩ Lit/unimi/dsi/fastutil/ints/IntList;
      // 18b: ldc2_w -917513176400850515
      // 18e: lload 2
      // 18f: pop2
      // 190: pop2
      // 191: invokeinterface java/util/List.size ()I 1
      // 196: idiv
      // 197: ldc2_w -910353879951818255
      // 19a: lload 2
      // 19b: pop2
      // 19c: pop2
      // 19d: putfield org/rusherhack/client/impl/C_63B6B6.ņ I
      // 1a0: return
   }

   static {
      long var14 = e ^ 19293138029545L;
      l();
      Cipher var5;
      Cipher var10000 = var5 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var14 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var6 = 1; var6 < 8; var6++) {
         var10003[var6] = (byte)((int)(var14 << var6 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var12 = new String[7];
      int var10 = 0;
      String var9 = "Ü\u0000\u0099*Øî\tx®üü\u0017\u0092VüÎ\"QbÁª\u009f\u0017\nfÒ¦\u00ad\u0012£\u008f> IdB¬Ûã¬nN\u009a£6\u0011\u0012\u001cãcÈÞC\u0090Z÷%1\u008f¸}t\u0001\u009aî\u0010\u0007\u0086\u0018\u0088@´\u0016Kj²ã\u0080\u009c×¦ØH\u0080\u0012ÊvØM\u008d\b\u009c:Å\u001döû\u0097×#µÏ=W\u0002òù5(á\u0098\u0007 dÅ¸ÚÙ4ï¼©B#nN\u0081ä:%\u008d\u001fJÆ¬\u000bGò0R&U.sh\u0001)°ú§Ûp|<>(g\u008f\\½³¦jÞrªÒµànµ\u001a\u0014¡qg\u0097ðä8\u0089\u0096KY7~¸ Ö%\u0081\u0012Móþ4";
      int var11 = "Ü\u0000\u0099*Øî\tx®üü\u0017\u0092VüÎ\"QbÁª\u009f\u0017\nfÒ¦\u00ad\u0012£\u008f> IdB¬Ûã¬nN\u009a£6\u0011\u0012\u001cãcÈÞC\u0090Z÷%1\u008f¸}t\u0001\u009aî\u0010\u0007\u0086\u0018\u0088@´\u0016Kj²ã\u0080\u009c×¦ØH\u0080\u0012ÊvØM\u008d\b\u009c:Å\u001döû\u0097×#µÏ=W\u0002òù5(á\u0098\u0007 dÅ¸ÚÙ4ï¼©B#nN\u0081ä:%\u008d\u001fJÆ¬\u000bGò0R&U.sh\u0001)°ú§Ûp|<>(g\u008f\\½³¦jÞrªÒµànµ\u001a\u0014¡qg\u0097ðä8\u0089\u0096KY7~¸ Ö%\u0081\u0012Móþ4"
         .length();
      char var8 = ' ';
      int var17 = -1;

      label37:
      while (true) {
         String var18 = var9.substring(++var17, var17 + var8);
         byte var10001 = -1;

         while (true) {
            byte[] var13 = var5.doFinal(var18.getBytes("ISO-8859-1"));
            String var27 = e(var13).intern();
            switch (var10001) {
               case 0:
                  var12[var10++] = var27;
                  if ((var17 += var8) >= var11) {
                     f = var12;
                     o = new String[7];
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var14 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var14 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = -4162484040183077349L;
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
                     long var31 = ((long)var4[0] & 255L) << 56
                        | ((long)var4[1] & 255L) << 48
                        | ((long)var4[2] & 255L) << 40
                        | ((long)var4[3] & 255L) << 32
                        | ((long)var4[4] & 255L) << 24
                        | ((long)var4[5] & 255L) << 16
                        | ((long)var4[6] & 255L) << 8
                        | (long)var4[7] & 255L;
                     var10001 = -1;
                     q = var31;
                     long var21 = -4134110871790058115L;
                     long var32 = -4129892673827821448L;
                     Ĭ = TimeUnit.SECONDS.toNanos(1L);
                     return;
                  }

                  var8 = var9.charAt(var17);
                  break;
               default:
                  var12[var10++] = var27;
                  if ((var17 += var8) < var11) {
                     var8 = var9.charAt(var17);
                     continue label37;
                  }

                  var9 = "Ï)\u0092\u0000Ó5F\u009c\u0085\u0018\u0087I¼ÞÓ°¡àmd9\u009b§aÅÜæX#¿E¯\u008aþU_3\\Ä¶\u0081Ø\u009bV¡<\nQ3\u008f\u0085\bàO\u008cM\"6÷>`e\u009d¨0Â}¦±9A)±Ë\u0099ÝGd»\rç¿Í\u0010½\u0094ßO\u001fJN\u0091ykð}É\u001dà·H\u0090\u0089\u0010ÿ-\u0087ìø\u0002Á¬Ø";
                  var11 = "Ï)\u0092\u0000Ó5F\u009c\u0085\u0018\u0087I¼ÞÓ°¡àmd9\u009b§aÅÜæX#¿E¯\u008aþU_3\\Ä¶\u0081Ø\u009bV¡<\nQ3\u008f\u0085\bàO\u008cM\"6÷>`e\u009d¨0Â}¦±9A)±Ë\u0099ÝGd»\rç¿Í\u0010½\u0094ßO\u001fJN\u0091ykð}É\u001dà·H\u0090\u0089\u0010ÿ-\u0087ìø\u0002Á¬Ø"
                     .length();
                  var8 = '@';
                  var17 = -1;
            }

            var18 = var9.substring(++var17, var17 + var8);
            var10001 = 0;
         }
      }
   }

   @Subscribe
   private void ϭ(EventRender3D param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_63B6B6.e J
      // 03: ldc2_w 94710388967689
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 306670352467694571
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_C38417.Ș ()Z
      // 11: istore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 1
      // 18: iload 4
      // 1a: ifne 5f
      // 1d: ldc2_w 313097633070738440
      // 20: lload 2
      // 21: pop2
      // 22: pop2
      // 23: getfield org/rusherhack/client/impl/C_63B6B6.Π Lorg/rusherhack/core/setting/BooleanSetting;
      // 26: ldc2_w 306260550013138509
      // 29: lload 2
      // 2a: pop2
      // 2b: pop2
      // 2c: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2f: checkcast java/lang/Boolean
      // 32: ldc2_w 307105580077410237
      // 35: lload 2
      // 36: pop2
      // 37: pop2
      // 38: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 3b: ifeq 68
      // 3e: goto 4e
      // 41: ldc2_w 307681152112850526
      // 44: lload 2
      // 45: pop2
      // 46: pop2
      // 47: checkcast net/minecraft/class_151
      // 4a: invokestatic org/rusherhack/client/impl/C_63B6B6.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4d: athrow
      // 4e: aload 1
      // 4f: goto 5f
      // 52: ldc2_w 307681152112850526
      // 55: lload 2
      // 56: pop2
      // 57: pop2
      // 58: checkcast net/minecraft/class_151
      // 5b: invokestatic org/rusherhack/client/impl/C_63B6B6.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5e: athrow
      // 5f: ldc2_w 307379925035523788
      // 62: lload 2
      // 63: pop2
      // 64: pop2
      // 65: invokevirtual org/rusherhack/client/impl/C_63B6B6.ӵ ()V
      // 68: return
   }

   private void ӵ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_63B6B6.e J
      // 03: ldc2_w 94149890172798
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 3041759937323482524
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_C38417.Ș ()Z
      // 11: ldc2_w 3039981052545011724
      // 14: lload 1
      // 15: pop2
      // 16: pop2
      // 17: invokestatic java/lang/System.nanoTime ()J
      // 1a: lstore 4
      // 1c: istore 3
      // 1d: aload 0
      // 1e: dup
      // 1f: ldc2_w 3039704795801879515
      // 22: lload 1
      // 23: pop2
      // 24: pop2
      // 25: getfield org/rusherhack/client/impl/C_63B6B6.Ȑ Ljava/util/LinkedList;
      // 28: lload 4
      // 2a: ldc2_w 3039392952990060399
      // 2d: lload 1
      // 2e: pop2
      // 2f: pop2
      // 30: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 33: ldc2_w 3040294409255094716
      // 36: lload 1
      // 37: pop2
      // 38: pop2
      // 39: invokevirtual java/util/LinkedList.add (Ljava/lang/Object;)Z
      // 3c: pop
      // 3d: ldc2_w 3039704795801879515
      // 40: lload 1
      // 41: pop2
      // 42: pop2
      // 43: getfield org/rusherhack/client/impl/C_63B6B6.Ȑ Ljava/util/LinkedList;
      // 46: ldc2_w 3040137312509779002
      // 49: lload 1
      // 4a: pop2
      // 4b: pop2
      // 4c: invokevirtual java/util/LinkedList.getFirst ()Ljava/lang/Object;
      // 4f: checkcast java/lang/Long
      // 52: ldc2_w 3040609510982797863
      // 55: lload 1
      // 56: pop2
      // 57: pop2
      // 58: invokevirtual java/lang/Long.longValue ()J
      // 5b: lstore 6
      // 5d: lload 4
      // 5f: lload 6
      // 61: lsub
      // 62: ldc2_w 3039893370028933301
      // 65: lload 1
      // 66: pop2
      // 67: pop2
      // 68: getstatic org/rusherhack/client/impl/C_63B6B6.Ĭ J
      // 6b: lcmp
      // 6c: ifle a8
      // 6f: aload 0
      // 70: dup
      // 71: ldc2_w 3039704795801879515
      // 74: lload 1
      // 75: pop2
      // 76: pop2
      // 77: getfield org/rusherhack/client/impl/C_63B6B6.Ȑ Ljava/util/LinkedList;
      // 7a: ldc2_w 3040934789325498591
      // 7d: lload 1
      // 7e: pop2
      // 7f: pop2
      // 80: invokevirtual java/util/LinkedList.remove ()Ljava/lang/Object;
      // 83: pop
      // 84: iload 3
      // 85: ifne a9
      // 88: goto 98
      // 8b: ldc2_w 3040521161949698089
      // 8e: lload 1
      // 8f: pop2
      // 90: pop2
      // 91: checkcast net/minecraft/class_151
      // 94: invokestatic org/rusherhack/client/impl/C_63B6B6.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 97: athrow
      // 98: goto 3d
      // 9b: ldc2_w 3040521161949698089
      // 9e: lload 1
      // 9f: pop2
      // a0: pop2
      // a1: checkcast net/minecraft/class_151
      // a4: invokestatic org/rusherhack/client/impl/C_63B6B6.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // a7: athrow
      // a8: aload 0
      // a9: dup
      // aa: ldc2_w 3039704795801879515
      // ad: lload 1
      // ae: pop2
      // af: pop2
      // b0: getfield org/rusherhack/client/impl/C_63B6B6.Ȑ Ljava/util/LinkedList;
      // b3: ldc2_w 3040385458959709473
      // b6: lload 1
      // b7: pop2
      // b8: pop2
      // b9: invokevirtual java/util/LinkedList.size ()I
      // bc: ldc2_w 3040764062226966687
      // bf: lload 1
      // c0: pop2
      // c1: pop2
      // c2: putfield org/rusherhack/client/impl/C_63B6B6.υ I
      // c5: return
   }

   public C_63B6B6() {
      long var1 = e ^ 137674188065084L;
      int var10004 = 3 & 5;
      short var10005 = 11213;
      long var10006 = 1732798219598909541L ^ var1;
      int var10008 = 2 & 5;
      short var10013 = 11382;
      long var10014 = 1082013902620350424L ^ var1;
      super("FPS");
      short var10015 = 15394;
      long var10016 = 905280039368443791L ^ var1;
      var10016 = 4932821116035121038L;
      String var18 = "QuickUpdate";
      short var24 = 8353;
      long var10017 = 6406371468564912910L ^ var1;
      var10017 = 4934311126126304629L;
      String var25 = "Updates the fps counter at a faster rate";
      int var30 = 3 >> 1;
      int var10019 = 3 >> 1;
      long var10018 = 4932563050458300057L;
      this.Π = new BooleanSetting(var18, var25, Boolean.valueOf((boolean)var30));
      short var16 = 1608;
      long var19 = 3613929206666493412L ^ var1;
      long var20 = 4932821116035121038L;
      String var17 = "Statistics";
      var10015 = 18051;
      var10016 = 2561946110340218154L ^ var1;
      var10016 = 4934311126126304629L;
      String var22 = Pair.$("Shows minimum, maximum, and average");
      int var28 = 3 >> 2;
      boolean var32 = true;
      var10017 = 4932563050458300057L;
      this.ɥ = new BooleanSetting(var17, var22, Boolean.valueOf((boolean)var28));
      this.Ȑ = new LinkedList<>();
      this.Ȩ = new IntArrayList();
      boolean var10010 = true;
      long var10009 = 4931686078439392989L;
      this.υ = var10008;
      long var10007 = 4932821116035121038L;
      String var13 = WindowViewHandlerBase.$("U.r1v/3,v.3/v?|2w");
      var10007 = 4932229578378096233L;
      this.setDescription(var13);
      boolean var14 = true;
      long var8 = 4932339302789009139L;
      this.setToggled((boolean)var10004);
      long var10003 = 4932143067062788775L;
      long var7 = 4930489134679402585L;
      this.setSnapPoint(HudElement$SnapPoint.TOP_LEFT);
      boolean var3 = true;
      Setting[] var10001 = new Setting[2];
      boolean var4 = true;
      int var5 = 3 >> 2;
      int var9 = 1;
      long var10 = 4930724396071791677L;
      var10001[var5] = this.Π;
      int var6 = 3 >> 1;
      var9 = 3 >> 1;
      long var12 = 4930772761774175786L;
      var10001[var6] = this.ɥ;
      e<"m">(this, var10001, 4933297726047319577L, var1);
   }

   private static class_151 b(class_151 var0) {
      return var0;
   }

   private static String e(byte[] var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 16337;
      if (o[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])p.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               p.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/C_63B6B6", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = f[var5].getBytes("ISO-8859-1");
         o[var5] = e(((Cipher)var4[0]).doFinal(var9));
      }

      return o[var5];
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
         throw new RuntimeException("org/rusherhack/client/impl/C_63B6B6" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int S(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (v[var4] != null) {
         return var4;
      } else {
         Object var5 = u[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 27;
               case 1 -> 8;
               case 2 -> 20;
               case 3 -> 11;
               case 4 -> 62;
               case 5 -> 39;
               case 6 -> 35;
               case 7 -> 46;
               case 8 -> 41;
               case 9 -> 34;
               case 10 -> 0;
               case 11 -> 60;
               case 12 -> 2;
               case 13 -> 23;
               case 14 -> 37;
               case 15 -> 26;
               case 16 -> 16;
               case 17 -> 7;
               case 18 -> 61;
               case 19 -> 43;
               case 20 -> 56;
               case 21 -> 58;
               case 22 -> 40;
               case 23 -> 50;
               case 24 -> 9;
               case 25 -> 22;
               case 26 -> 49;
               case 27 -> 53;
               case 28 -> 32;
               case 29 -> 47;
               case 30 -> 30;
               case 31 -> 3;
               case 32 -> 51;
               case 33 -> 24;
               case 34 -> 44;
               case 35 -> 12;
               case 36 -> 29;
               case 37 -> 25;
               case 38 -> 54;
               case 39 -> 4;
               case 40 -> 52;
               case 41 -> 18;
               case 42 -> 15;
               case 43 -> 28;
               case 44 -> 14;
               case 45 -> 57;
               case 46 -> 1;
               case 47 -> 19;
               case 48 -> 59;
               case 49 -> 6;
               case 50 -> 45;
               case 51 -> 42;
               case 52 -> 33;
               case 53 -> 48;
               case 54 -> 13;
               case 55 -> 55;
               case 56 -> 17;
               case 57 -> 38;
               case 58 -> 5;
               case 59 -> 21;
               case 60 -> 63;
               case 61 -> 31;
               case 62 -> 10;
               default -> 36;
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

            v[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void l() {
      u[0] = ">\u0013+mUf\"\t)1Or2\nb Ha4O97N\u007f\"O\u001c\"Na";
      u[1] = "\u0002\u001bH\u001d7\u0018\t\u0014YRJ\u0000\u001a\u0013P\u001b";
      u[2] = "0_XH_w,EZ\u0014Ec<F\u0011\u0005Ak:CKHDo/A\u0011ĉ";
      u[3] = int.class;
      v[3] = "java/lang/Integer";
      u[4] = "|%3~c\b`?1\"y\u001cp<z3}\u0014v9 ~p\rzy25p\tf%1~y\bwy\u001c%u8\u007f295\u007f\t";
      u[5] = boolean.class;
      v[5] = "java/lang/Boolean";
      u[6] = void.class;
      v[6] = "java/lang/Void";
      u[7] = "@c\u0018rv0Kl\t=\u001a3En\u000br6";
      u[8] = "\nf8:\u001fn\u0016|:f\u0005z\u0006\u007fqw\u0001r\u0000z+:\fk\f:9q\fo\u0010f::\u0005n\u0001:\u0017a\t^\tq2q\u0003oAG1u\u001dK\n}1`";
      u[9] = "|\u0003\u000b8 ^`\u0019\td:Jp\u001aBu>Bv\u001f\u001883[z_\u0019\u007f|\\z\u001f\by%\u0005D\u0018\u0002r=\\E\u0018\ta\u001aJ}\u0015\u0000s ir\u0002\t";
      u[10] = "5?\u001e\u0012\u0018b)%\u001cN\u0002v9&W_\u0005e?c\nY\u001ec3#\u001e\u0012(x5!\u001c]\u0004D?9\rU\u0004p";
      u[11] = "xPKaYIdJI=C]tI\u0002,DNr\fJ*JHbPIabzrCX:YYTMB)B[bPM-GY";
      u[12] = "|sRPI_UJNJK\u0003O^^I\u0000\u0012HMX\f]\u0014SKTLI_tZIVG\u001f@\u0004";
      u[13] = "g\u001dP=\u0019\u000fl\u0012Ar{\fc\u001b";
      u[14] = long.class;
      v[14] = "java/lang/Long";
      u[15] = "\b>qQ3\u0004\b>f\r?\u000b\u0012uf\u0013?\u001e\u0015\u00044Jo";
      u[16] = "\u001cc&\tA\u000e\u0002k<F#\u0012\u0018i5\f#\u0012\u0005v";
      u[17] = "7lu\b|L<cdG\u001dB7h`\u001d";
      u[18] = "$e-\u007f(\u001e/j<0U\u000b=p>s";
      u[19] = "^=+DD@B')\u0018^TR$b\tZ\\T!8D_XA#bŤ";
      u[20] = "\u00001\u0004Z]N\u000b>\u0015\u0015:L\u001e5\u0015^\u0001";
      u[21] = "^N\u0017kE\rBT\u00157_\u0019RW^&X\nT\u0012\u0003 C\fXR\u0017kd\u001dEH\u0019+P";
      u[22] = "I\u0005&M]\u0011I\u00051\u0011Q\u001eSN1\u000fQ\u000bT?aR\u0000";
      u[23] = "m\u000b[/^(\u0018+P Ogy%[+K=\r";
      u[24] = "C\u001f3\u0014u5_\u00051Ho!O\u0006zYk)I\u0003 \u0014f0EC\u0013Vh\"M\u0001'";
      u[25] = "s\u0011ieK\bm\u0019s*\u0006\u0012w\u0013jv\u0017\u0018w\u00041P\f\u0010|%qm\u0011";
      u[26] = "D\f\u001a/\u0016z@\u0011\u001a>\u000bz\u0003\u001eU)\ffY\u0011Xt\u0011}Y\u000b\u001a\u0013\u0016ga\u0011G.";
      u[27] = "\u001c\b!_*)\u0018\u0015!N7)[\u001anY05\u0001\u0015c\u0004-.\u0001\u000f!c*49\u0015|^\r4\u0010\u000en^+2";
      u[28] = "X\u0003#k\rJF\u000b9$jKW\u00104~LM";
      u[29] = "6ix\u007fV\u00023t)\u001d\u0006p*%~v\u0013\tft`\u001dZM=s d\u0016\u001c#\u0018";
      u[30] = "Z)/\t&#@}1PG6]\u000b?\u000b 1:$=\u0014{6_t6\u0013%JS&/Q;/\u0003-(\u000fG";
      u[31] = "\u001b\u001d*?h,\u0015I!7\n<\u001fGlbM,v\u0019,51'GOhe6B\u001b\u001d*?h,\u0015I!7\n";
      u[32] = "\u001e@\n\u001f\u0003&R\u0011\u0014tD6\n\u0000\u00003T_T@WO_n\u0002\u0004\u0007H:/S\u001a\u0006MCc\u0002\u0004m";
      u[33] = "Ry{G\u0013:Ay}\u0013\",R}@AF>R\u0001tU^![\u007f~YD)?";
      u[34] = "Yw?\u0001\u0002XC#!XcjtX\u0001#/j9s\"\u001c\u0007PPiv\u0002^";
      u[35] = "7\u0005\b[:{*\u0005NX\\z;\u000bU\u001d1A0\u00122Ya:m\u000b\u0003\u000f%jjn\b^f;3_^\u001a6<V";
      u[36] = "f&\\-SY{&\u001a.5Kk!f/\b\u0018<(WyLH;M]e\u000e\u0018z*\u001cvO\u0013\u0007";
      u[37] = "\u0000\u0012:Gr\u0017\u001d\u0012|D\u0014\r\u001d\u0014z\u0016h\u000b\u001bybAv\u001c\u0013\u0004|@y\u0010a";
      u[38] = "BpC7-9\u001f4\u001e+V~|\u007fC5=k\u00053\u0012+V\"Ah\u0015k/n\u0010v~";
      u[39] = "*CgZ\u0016o{B ^*ȎF\u0014)\b\u0010c!U:I\u001b\u001e";
      u[40] = "7*\r&j<2/\u0010*W*8&\u0011\u001b=1)4\te7=3<m";
      u[41] = "s}\u0017\u0017!C%h\u0005\u0011KMp~\tI'\u007f!=T\u001fz('?S\u0015.\u0019q{\u0003\u0012K";
      u[42] = "7RF\u001f|CfS\u0001\u001b@Ԥ[\u0005\bMzO<D\u001b\fq2";
      u[43] = "L\u0014\u0000\u000e\u0010WMR]\u001b|Ɇu\f\u000fPD\u0000\u000e\u0011\u000f\u0016G";
      u[44] = "/tnn,6! efN9$6\u000b7*%/Joctc'{9'$dB";
      u[45] = "\u00190M=8AK)\u0015(\u0005YC7\u0013<lUz9\u0013,h3\u001f LkxT^3\r`\u0005";
      u[46] = "E~\u0016?\u0000\u001fD8K*lŠ|=OaWKMk\u000b1P";
      u[47] = "obk.f7320\u007fW-237j+:%\u0007;m+693-\u0011g-2cf|17' V->=/,:k63=\\";
      u[48] = "\u0007!ZFXT\u0002$GJeD\f&|\u0016\u0015XefJ@_Y\u0002'Y\u0001T$";
      u[49] = "NiCP\u0019uO/\u001eEuҹw,N^\u00054\u001bjFP\u0017D";
      u[50] = "GN\u0018O\u0015@F\bEZyɡ~\rA\u0011B\u0014O[\u0005AE";
      u[51] = "9:fP)\u0002ma/\u0015PA>ns\u0017=;9vh\u000b4E3zr\u0003P";
      u[52] = "2\u001d\u0004/M{?A\t36zdD\u0000\u0013_z~Oo$]g?^\ntV`a\"";
      u[53] = "WGSK0?V\u0001\u000e^\\dnWP_g6^G]V-\u000e\u0007YG\u0014d>\u0017TN^\\";
      u[54] = "F}A_\r=G;\u001cJaρ\u007f>\u0018\u0001ZiNh\\Q]";
      u[55] = "ILD^$BH\n\u0019KHбp\u000f\u001d\u0000s\u0016AYYPt";
      u[56] = "c\u0000%\txt7[lL\u0001$e]WZ|1kU)Pp+c1l@:wtV-S{|\t";
      u[57] = "u\r\t\u001b6\u001a)_RN\r\r#\u001a6\u0015b\u0019*\u000b\u0006r6\u0006u\\\u0017\u0015w\u00154WjNd\u001c>\u0016\u0006\bl\u0012,f";
      u[58] = "Ouy\u000f|B\u001dl!\u001aAN\u001bq>\u000e\u0006^r.3X{M\u0015o \u0019p0Ouy\u000f|B\u001dl!\u001aA";
      u[59] = "\u001cB7rI)H\u0019~70k\u0017\u0001(K\n-LH z\\i\u001cOE";
      u[60] = "jv\td.%n#T{J\u001b\u0013\u001e>O\u0007\t\bFW;*(0$Snw7";
      u[61] = "\u0013_zf7i\u0001F=`Mj\u0011Y%\u0001,i\u0015?+640\u0004Z{=3nx";
      u[62] = "\tmP}reU?\u000b(Ir_z\u007fy2bHgKh(nT\u0006C).b\u000b\u007f\u000fx0\t\u000eoYd9eHgWvI";
      u[63] = "Nc\u000f\u00127n\u001a8FWN8I.3J4,XR\u0017V25@,\u001dZ(=$";
      u[64] = "\".A>Q\u001c#h\u001c+=΅\u001bh\u0014;\u0007Bt=@>\u0002";
      u[65] = "G5|eF\nFs!p*ȣ~&)s\u0013BGrr:V";
      u[66] = "N\"&\u000bYKOd{\u001e5Şw2)\u0016\t\u0006\u0012b\"\u0011W";
      u[67] = "(d;.+{)\"f;Gȧ\u0011\"n+}%~w:.x";
      u[68] = "I~`\u0019.P\u0005/~ryNC&n\u000e\u0017Y\u0004$lKn\u0015U:\u0007\u001d*\u0011S=6JfPHCwOpB\u0000:;\u001en)";
      u[69] = "1vu|lH<*x`\u0017Si-csPC\u0000 ug+Qep~`u-1vu|lH<*x`\u0017";
      u[70] = "fX*<\u000b0{\u0003!?y/ma!%\u0007sl\nw0\u0015u";
      u[71] = "i\u0005^Mpk5W\u0005\u0018K|?\u0012fB\"\u007f\n\t\\B7\u0007l^]K/eh\u000b\u0000TK;;\u0004MT'}3\n_$";
      u[72] = "wx:#+\bjx| M\bwam\u001bwN,(e*!\n|/\u0000";
   }

   private static Class T(long var0, long var2) {
      Class var5 = null;
      int var4 = S(var0, var2);
      Object var6 = u[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(v[var4]);
            u[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field w(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field x(Class var0, String var1, Class var2) {
      Field var3 = w(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = x(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field U(long var0, long var2) {
      int var4 = S(var0, var2);
      Object var5 = u[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = v[var4];
         int var7 = var6.indexOf(8);
         Class var8 = T(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = T(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = w(var12, var10, var11);
            if (var13 != null) {
               u[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = x(var14[var15], var10, var11);
                  if (var13 != null) {
                     u[var4] = var13;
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
               var12 = T(1204108062895271L, 0L);
            }
         }
      }
   }

   private static Method w(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method x(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = w(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = x(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method V(long var0, long var2) {
      int var4 = S(var0, var2);
      Object var5 = u[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = v[var4];
         int var7 = var6.indexOf(8);
         Class var8 = T(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = T(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = w(var23, var10, var15, var13, var14);
            if (var26 != null) {
               u[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = T(1204108062895271L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = x(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     u[var4] = var19;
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
               var23 = T(1204108062895271L, 0L);
            }
         }
      }
   }

   private static MethodHandle l(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 232 && var8 != 243 && var8 != 195 && var8 != 209) {
            var11 = V(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'm') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'r') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = U(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 232) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 243) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 195) {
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

   private static Object l(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = l(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("l".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_63B6B6" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
