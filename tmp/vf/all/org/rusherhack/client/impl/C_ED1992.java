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
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_1799;
import net.minecraft.class_2338;
import net.minecraft.class_4587;
import org.rusherhack.client.api.render.IRenderer3D;
import org.rusherhack.local.LocalAccess;

public final class C_ED1992 extends C_4784AA {
   private List<class_1799> в;
   private class_1799 í;
   private static final long b = C_D10D50.a(942231512932628256L, -6227563171471368705L, MethodHandles.lookup().lookupClass()).a(249213396041612L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final Object[] i = new Object[92];
   private static final String[] j = new String[92];

   public boolean ԙ() {
      long var1 = b ^ 34019383667284L;
      String var10000 = c<"d">(-8677983596251582151L, var1);
      Iterator var5 = c<"þ">(c<"þ">(this, -8677486242991512134L, var1), -8676515376748506025L, var1);
      String var3 = var10000;

      while (c<"þ">(var5, -8678702992224138467L, var1)) {
         int var6 = c<"þ">((class_1799)c<"þ">(var5, -8679311503951674490L, var1), -8680686658290607447L, var1);

         while (var6 != 0) {
            var6 = 3 >> 2;
            boolean var10002 = true;
            if (var3 == null) {
               return (boolean)var6;
            }
         }
      }

      boolean var7 = true;
      return true;
   }

   private boolean Ψ(List<class_1799> param1, List<class_1799> param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_ED1992.b J
      // 003: ldc2_w 44828950305743
      // 006: lxor
      // 007: lstore 3
      // 008: ldc2_w 8505801958969180322
      // 00b: lload 3
      // 00c: invokedynamic d (JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 5
      // 013: aload 0
      // 014: astore 7
      // 016: aload 1
      // 017: ldc2_w 8506527752390618202
      // 01a: lload 3
      // 01b: invokedynamic þ (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 020: aload 2
      // 021: ldc2_w 8506527752390618202
      // 024: lload 3
      // 025: invokedynamic þ (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02a: aload 5
      // 02c: ifnonnull 055
      // 02f: if_icmpeq 050
      // 032: goto 03f
      // 035: ldc2_w 8505425490090461778
      // 038: lload 3
      // 039: invokedynamic d (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03e: athrow
      // 03f: bipush 5
      // 040: bipush 3
      // 041: ishr
      // 042: bipush 1
      // 043: dup
      // 044: pop2
      // 045: ireturn
      // 046: ldc2_w 8505425490090461778
      // 049: lload 3
      // 04a: invokedynamic d (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04f: athrow
      // 050: bipush 0
      // 051: bipush 1
      // 052: dup
      // 053: pop2
      // 054: dup
      // 055: istore 8
      // 057: aload 2
      // 058: ldc2_w 8506527752390618202
      // 05b: lload 3
      // 05c: invokedynamic þ (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061: if_icmpge 11b
      // 064: aload 2
      // 065: iload 8
      // 067: ldc2_w 8505078737052584019
      // 06a: lload 3
      // 06b: invokedynamic þ (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 070: checkcast net/minecraft/class_1799
      // 073: astore 0
      // 074: aload 1
      // 075: iload 8
      // 077: ldc2_w 8505078737052584019
      // 07a: lload 3
      // 07b: invokedynamic þ (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 080: checkcast net/minecraft/class_1799
      // 083: astore 6
      // 085: aload 0
      // 086: aload 5
      // 088: ifnonnull 0ca
      // 08b: aload 6
      // 08d: ldc2_w 8507565947869034611
      // 090: lload 3
      // 091: invokedynamic d (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: aload 5
      // 098: ifnonnull 11f
      // 09b: goto 0a8
      // 09e: ldc2_w 8505425490090461778
      // 0a1: lload 3
      // 0a2: invokedynamic d (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: athrow
      // 0a8: ifne 0c9
      // 0ab: goto 0b8
      // 0ae: ldc2_w 8505425490090461778
      // 0b1: lload 3
      // 0b2: invokedynamic d (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b7: athrow
      // 0b8: bipush 3
      // 0b9: bipush 2
      // 0ba: ishr
      // 0bb: bipush 1
      // 0bc: dup
      // 0bd: pop2
      // 0be: ireturn
      // 0bf: ldc2_w 8505425490090461778
      // 0c2: lload 3
      // 0c3: invokedynamic d (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: athrow
      // 0c9: aload 0
      // 0ca: ldc2_w 8505872086014572531
      // 0cd: lload 3
      // 0ce: invokedynamic þ (Ljava/lang/Object;JJ)Lnet/minecraft/class_9304; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: astore 0
      // 0d4: aload 6
      // 0d6: ldc2_w 8505872086014572531
      // 0d9: lload 3
      // 0da: invokedynamic þ (Ljava/lang/Object;JJ)Lnet/minecraft/class_9304; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0df: astore 6
      // 0e1: aload 0
      // 0e2: aload 6
      // 0e4: ldc2_w 8505546536796517975
      // 0e7: lload 3
      // 0e8: invokedynamic þ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: aload 5
      // 0ef: ifnonnull 118
      // 0f2: ifne 113
      // 0f5: goto 102
      // 0f8: ldc2_w 8505425490090461778
      // 0fb: lload 3
      // 0fc: invokedynamic d (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: athrow
      // 102: bipush 2
      // 103: bipush 5
      // 104: iand
      // 105: bipush 1
      // 106: dup
      // 107: pop2
      // 108: ireturn
      // 109: ldc2_w 8505425490090461778
      // 10c: lload 3
      // 10d: invokedynamic d (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 112: athrow
      // 113: iinc 8 1
      // 116: iload 8
      // 118: goto 057
      // 11b: bipush 1
      // 11c: dup
      // 11d: dup
      // 11e: pop2
      // 11f: ireturn
   }

   @Override
   public void Ĳ(IRenderer3D var1) {
      super.Ĳ(var1);
   }

   public void ɬ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_ED1992.b J
      // 003: ldc2_w 89803364081400
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w 8304027181426345365
      // 00b: lload 1
      // 00c: invokedynamic d (JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 3
      // 012: aload 0
      // 013: astore 4
      // 015: aload 4
      // 017: aload 3
      // 018: ifnonnull 0b0
      // 01b: ldc2_w 8296918535125903384
      // 01e: lload 1
      // 01f: invokedynamic Ë (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/Module_2EA83D; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 024: ldc2_w 8302654422351111004
      // 027: lload 1
      // 028: invokedynamic Ë (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02d: ldc2_w 8303349323155359730
      // 030: lload 1
      // 031: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 036: checkcast java/lang/Boolean
      // 039: ldc2_w 8303050518075427447
      // 03c: lload 1
      // 03d: invokedynamic þ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 042: ifeq 097
      // 045: goto 052
      // 048: ldc2_w 8304125349517594469
      // 04b: lload 1
      // 04c: invokedynamic d (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 051: athrow
      // 052: aload 4
      // 054: ldc2_w 8296918535125903384
      // 057: lload 1
      // 058: invokedynamic Ë (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/Module_2EA83D; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d: ldc2_w 8304597315188113064
      // 060: lload 1
      // 061: invokedynamic d (Ljava/lang/Object;JJ)Lorg/rusherhack/core/logging/ILogger; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 066: ldc2_w 8296376260229959942
      // 069: lload 1
      // 06a: invokedynamic d (JJ)J bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f: sipush 32670
      // 072: ldc2_w 5324886336747098028
      // 075: lload 1
      // 076: lxor
      // 077: invokedynamic v (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_ED1992.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c: invokedynamic makeConcatWithConstants (JLjava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 081: ldc2_w 8303613294385608061
      // 084: lload 1
      // 085: invokedynamic þ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: goto 097
      // 08d: ldc2_w 8304125349517594469
      // 090: lload 1
      // 091: invokedynamic d (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: athrow
      // 097: aload 4
      // 099: aconst_null
      // 09a: aload 4
      // 09c: dup_x1
      // 09d: aconst_null
      // 09e: ldc2_w 8303272222602590789
      // 0a1: lload 1
      // 0a2: invokedynamic Ï (Ljava/lang/Object;Lnet/minecraft/class_1799;JJ)V bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: ldc2_w 8303445195278762411
      // 0aa: lload 1
      // 0ab: invokedynamic Ï (Ljava/lang/Object;Ljava/util/List;JJ)V bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: aload 3
      // 0b1: ifnonnull 12c
      // 0b4: ldc2_w 8296408944400527421
      // 0b7: lload 1
      // 0b8: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bd: ldc2_w 8303120799417114875
      // 0c0: lload 1
      // 0c1: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6: dup
      // 0c7: astore 0
      // 0c8: ldc2_w 8296548331040456625
      // 0cb: lload 1
      // 0cc: invokedynamic þ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: ifeq 0f1
      // 0d4: aload 0
      // 0d5: ldc2_w 8295819012066326314
      // 0d8: lload 1
      // 0d9: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de: checkcast net/minecraft/class_1799
      // 0e1: astore 0
      // 0e2: aload 4
      // 0e4: aload 0
      // 0e5: ldc2_w 8303272222602590789
      // 0e8: lload 1
      // 0e9: invokedynamic Ï (Ljava/lang/Object;Lnet/minecraft/class_1799;JJ)V bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee: goto 0f1
      // 0f1: ldc2_w 8304354237249243981
      // 0f4: lload 1
      // 0f5: invokedynamic d (JJ)Lnet/minecraft/class_3695; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: sipush 6648
      // 0fd: ldc2_w 6551431383119014347
      // 100: lload 1
      // 101: lxor
      // 102: invokedynamic v (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_ED1992.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 107: ldc2_w 8297239648230965964
      // 10a: lload 1
      // 10b: invokedynamic d (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 110: ldc2_w 8296976543199450495
      // 113: lload 1
      // 114: invokedynamic þ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 119: aload 3
      // 11a: ifnonnull 1b6
      // 11d: aload 4
      // 11f: goto 12c
      // 122: ldc2_w 8304125349517594469
      // 125: lload 1
      // 126: invokedynamic d (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12b: athrow
      // 12c: ldc2_w 8303272222602590789
      // 12f: lload 1
      // 130: invokedynamic Ë (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 135: ifnull 1a4
      // 138: aload 4
      // 13a: aload 3
      // 13b: ifnonnull 188
      // 13e: goto 14b
      // 141: ldc2_w 8304125349517594469
      // 144: lload 1
      // 145: invokedynamic d (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14a: athrow
      // 14b: ldc2_w 8303272222602590789
      // 14e: lload 1
      // 14f: invokedynamic Ë (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 154: ldc2_w 8296727266164814576
      // 157: lload 1
      // 158: invokedynamic þ (Ljava/lang/Object;JJ)Lnet/minecraft/class_1792; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15d: ldc2_w 8296792009702787968
      // 160: lload 1
      // 161: invokedynamic d (Ljava/lang/Object;JJ)Lnet/minecraft/class_2248; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 166: instanceof net/minecraft/class_2480
      // 169: ifeq 1a4
      // 16c: goto 179
      // 16f: ldc2_w 8304125349517594469
      // 172: lload 1
      // 173: invokedynamic d (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 178: athrow
      // 179: aload 4
      // 17b: goto 188
      // 17e: ldc2_w 8304125349517594469
      // 181: lload 1
      // 182: invokedynamic d (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 187: athrow
      // 188: dup
      // 189: ldc2_w 8303272222602590789
      // 18c: lload 1
      // 18d: invokedynamic Ë (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 192: ldc2_w 8304553656018878192
      // 195: lload 1
      // 196: invokedynamic d (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19b: ldc2_w 8303445195278762411
      // 19e: lload 1
      // 19f: invokedynamic Ï (Ljava/lang/Object;Ljava/util/List;JJ)V bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a4: ldc2_w 8304354237249243981
      // 1a7: lload 1
      // 1a8: invokedynamic d (JJ)Lnet/minecraft/class_3695; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ad: ldc2_w 8295726330050037235
      // 1b0: lload 1
      // 1b1: invokedynamic þ (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b6: ldc2_w 8303524735908816260
      // 1b9: lload 1
      // 1ba: invokedynamic d (JJ)Z bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bf: ifeq 1da
      // 1c2: ldc "ebXHK"
      // 1c4: ldc2_w 8297671499347360829
      // 1c7: lload 1
      // 1c8: invokedynamic d (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cd: goto 1da
      // 1d0: ldc2_w 8304125349517594469
      // 1d3: lload 1
      // 1d4: invokedynamic d (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d9: athrow
      // 1da: return
   }

   public C_ED1992(class_2338 var1, List<class_1799> var2, List var3) {
      long var4 = b ^ 100901848989932L;
      this.Ɗ = var1;
      super(var2, var3);
      c<"Ï">(this, null, 3255869923596444753L, var4);
      c<"Ï">(this, null, 3256042060398174143L, var4);
      c<"þ">(this, 3257819762179872382L, var4);
   }

   public boolean ʸ(class_1799 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_ED1992.b J
      // 003: ldc2_w 101831900961507
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 8585788922025345422
      // 00b: lload 2
      // 00c: invokedynamic d (JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 4
      // 013: aload 0
      // 014: astore 5
      // 016: aload 1
      // 017: ldc2_w 8592660370061158942
      // 01a: lload 2
      // 01b: invokedynamic þ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 020: aload 4
      // 022: ifnonnull 063
      // 025: ifeq 046
      // 028: goto 035
      // 02b: ldc2_w 8585306968540121982
      // 02e: lload 2
      // 02f: invokedynamic d (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 034: athrow
      // 035: bipush 5
      // 036: bipush 3
      // 037: ishr
      // 038: bipush 1
      // 039: dup
      // 03a: pop2
      // 03b: ireturn
      // 03c: ldc2_w 8585306968540121982
      // 03f: lload 2
      // 040: invokedynamic d (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 045: athrow
      // 046: aload 5
      // 048: aload 4
      // 04a: ifnonnull 079
      // 04d: ldc2_w 8592434713592801965
      // 050: lload 2
      // 051: invokedynamic þ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 056: goto 063
      // 059: ldc2_w 8585306968540121982
      // 05c: lload 2
      // 05d: invokedynamic d (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 062: athrow
      // 063: ifeq 077
      // 066: bipush 3
      // 067: bipush 2
      // 068: ishr
      // 069: bipush 1
      // 06a: dup
      // 06b: pop2
      // 06c: ireturn
      // 06d: ldc2_w 8585306968540121982
      // 070: lload 2
      // 071: invokedynamic d (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: athrow
      // 077: aload 5
      // 079: ldc2_w 8583908346645282398
      // 07c: lload 2
      // 07d: invokedynamic Ë (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: aload 4
      // 084: ifnonnull 0af
      // 087: ifnull 0cd
      // 08a: goto 097
      // 08d: ldc2_w 8585306968540121982
      // 090: lload 2
      // 091: invokedynamic d (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: athrow
      // 097: aload 5
      // 099: ldc2_w 8583908346645282398
      // 09c: lload 2
      // 09d: invokedynamic Ë (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2: goto 0af
      // 0a5: ldc2_w 8585306968540121982
      // 0a8: lload 2
      // 0a9: invokedynamic d (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae: athrow
      // 0af: ldc2_w 8592660370061158942
      // 0b2: lload 2
      // 0b3: invokedynamic þ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8: aload 4
      // 0ba: ifnonnull 0f2
      // 0bd: ifeq 0dc
      // 0c0: goto 0cd
      // 0c3: ldc2_w 8585306968540121982
      // 0c6: lload 2
      // 0c7: invokedynamic d (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc: athrow
      // 0cd: bipush 0
      // 0ce: bipush 1
      // 0cf: dup
      // 0d0: pop2
      // 0d1: ireturn
      // 0d2: ldc2_w 8585306968540121982
      // 0d5: lload 2
      // 0d6: invokedynamic d (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db: athrow
      // 0dc: aload 1
      // 0dd: ldc2_w 8590871706448967403
      // 0e0: lload 2
      // 0e1: invokedynamic þ (Ljava/lang/Object;JJ)Lnet/minecraft/class_1792; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e6: ldc2_w 8592636566906032027
      // 0e9: lload 2
      // 0ea: invokedynamic d (Ljava/lang/Object;JJ)Lnet/minecraft/class_2248; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef: instanceof net/minecraft/class_2480
      // 0f2: istore 0
      // 0f3: aload 5
      // 0f5: ldc2_w 8583908346645282398
      // 0f8: lload 2
      // 0f9: invokedynamic Ë (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe: ldc2_w 8590871706448967403
      // 101: lload 2
      // 102: invokedynamic þ (Ljava/lang/Object;JJ)Lnet/minecraft/class_1792; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 107: ldc2_w 8592636566906032027
      // 10a: lload 2
      // 10b: invokedynamic d (Ljava/lang/Object;JJ)Lnet/minecraft/class_2248; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 110: instanceof net/minecraft/class_2480
      // 113: istore 6
      // 115: aload 5
      // 117: ldc2_w 8592760627051473923
      // 11a: lload 2
      // 11b: invokedynamic Ë (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/Module_2EA83D; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 120: ldc2_w 8591507894692949117
      // 123: lload 2
      // 124: invokedynamic Ë (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/EnumSetting; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 129: ldc2_w 8583967568357934057
      // 12c: lload 2
      // 12d: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 132: checkcast org/rusherhack/client/impl/Enum_E871E5
      // 135: ldc2_w 8585688220439767074
      // 138: lload 2
      // 139: invokedynamic þ (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13e: aload 4
      // 140: ifnonnull 3a5
      // 143: lookupswitch 589 2 1 166 2 35
      // 15c: ldc2_w 8585306968540121982
      // 15f: lload 2
      // 160: invokedynamic d (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 165: athrow
      // 166: iload 0
      // 167: aload 4
      // 169: ifnonnull 1e5
      // 16c: goto 179
      // 16f: ldc2_w 8585306968540121982
      // 172: lload 2
      // 173: invokedynamic d (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 178: athrow
      // 179: ifeq 1d0
      // 17c: goto 189
      // 17f: ldc2_w 8585306968540121982
      // 182: lload 2
      // 183: invokedynamic d (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 188: athrow
      // 189: iload 6
      // 18b: aload 4
      // 18d: ifnonnull 1e5
      // 190: goto 19d
      // 193: ldc2_w 8585306968540121982
      // 196: lload 2
      // 197: invokedynamic d (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19c: athrow
      // 19d: ifeq 1d0
      // 1a0: goto 1ad
      // 1a3: ldc2_w 8585306968540121982
      // 1a6: lload 2
      // 1a7: invokedynamic d (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ac: athrow
      // 1ad: aload 1
      // 1ae: ldc2_w 8585196511098845931
      // 1b1: lload 2
      // 1b2: invokedynamic d (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b7: dup
      // 1b8: astore 7
      // 1ba: aload 5
      // 1bc: dup_x1
      // 1bd: ldc2_w 8584087767981934000
      // 1c0: lload 2
      // 1c1: invokedynamic Ë (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c6: ldc2_w 8590663980306460928
      // 1c9: lload 2
      // 1ca: invokedynamic þ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cf: ireturn
      // 1d0: aload 5
      // 1d2: ldc2_w 8583908346645282398
      // 1d5: lload 2
      // 1d6: invokedynamic Ë (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1db: aload 1
      // 1dc: ldc2_w 8591443744804174410
      // 1df: lload 2
      // 1e0: invokedynamic d (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e5: ireturn
      // 1e6: goto 1ea
      // 1e9: iload 0
      // 1ea: bipush 0
      // 1eb: ifne 1e6
      // 1ee: ifeq 37a
      // 1f1: goto 1fe
      // 1f4: ldc2_w 8585306968540121982
      // 1f7: lload 2
      // 1f8: invokedynamic d (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fd: athrow
      // 1fe: iload 6
      // 200: aload 4
      // 202: ifnonnull 38f
      // 205: goto 212
      // 208: ldc2_w 8585306968540121982
      // 20b: lload 2
      // 20c: invokedynamic d (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 211: athrow
      // 212: ifeq 37a
      // 215: goto 222
      // 218: ldc2_w 8585306968540121982
      // 21b: lload 2
      // 21c: invokedynamic d (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 221: athrow
      // 222: aconst_null
      // 223: astore 7
      // 225: aload 5
      // 227: ldc2_w 8584087767981934000
      // 22a: lload 2
      // 22b: invokedynamic Ë (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 230: ldc2_w 8584302143966487776
      // 233: lload 2
      // 234: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 239: astore 0
      // 23a: aload 0
      // 23b: ldc2_w 8590704187498806186
      // 23e: lload 2
      // 23f: invokedynamic þ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 244: ifeq 2ba
      // 247: aload 0
      // 248: ldc2_w 8591643513734574897
      // 24b: lload 2
      // 24c: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 251: checkcast net/minecraft/class_1799
      // 254: dup
      // 255: astore 6
      // 257: ldc2_w 8592660370061158942
      // 25a: lload 2
      // 25b: invokedynamic þ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 260: aload 4
      // 262: ifnonnull 2d2
      // 265: aload 4
      // 267: ifnonnull 244
      // 26a: goto 277
      // 26d: ldc2_w 8585306968540121982
      // 270: lload 2
      // 271: invokedynamic d (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 276: athrow
      // 277: ifne 23a
      // 27a: aload 7
      // 27c: aload 4
      // 27e: ifnonnull 2a5
      // 281: ifnonnull 2a3
      // 284: goto 291
      // 287: ldc2_w 8585306968540121982
      // 28a: lload 2
      // 28b: invokedynamic d (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 290: athrow
      // 291: aload 6
      // 293: ldc2_w 8590871706448967403
      // 296: lload 2
      // 297: invokedynamic þ (Ljava/lang/Object;JJ)Lnet/minecraft/class_1792; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29c: astore 7
      // 29e: aload 4
      // 2a0: ifnull 23a
      // 2a3: aload 7
      // 2a5: aload 6
      // 2a7: ldc2_w 8590871706448967403
      // 2aa: lload 2
      // 2ab: invokedynamic þ (Ljava/lang/Object;JJ)Lnet/minecraft/class_1792; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b0: if_acmpeq 23a
      // 2b3: bipush 2
      // 2b4: bipush 5
      // 2b5: iand
      // 2b6: bipush 1
      // 2b7: dup
      // 2b8: pop2
      // 2b9: ireturn
      // 2ba: aload 7
      // 2bc: ifnonnull 2d3
      // 2bf: bipush 3
      // 2c0: bipush 3
      // 2c1: ixor
      // 2c2: bipush 1
      // 2c3: dup
      // 2c4: pop2
      // 2c5: goto 2d2
      // 2c8: ldc2_w 8585306968540121982
      // 2cb: lload 2
      // 2cc: invokedynamic d (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d1: athrow
      // 2d2: ireturn
      // 2d3: aload 1
      // 2d4: ldc2_w 8585196511098845931
      // 2d7: lload 2
      // 2d8: invokedynamic d (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2dd: astore 0
      // 2de: bipush 3
      // 2df: bipush 3
      // 2e0: ixor
      // 2e1: bipush 1
      // 2e2: dup
      // 2e3: pop2
      // 2e4: istore 6
      // 2e6: aload 0
      // 2e7: ldc2_w 8584302143966487776
      // 2ea: lload 2
      // 2eb: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f0: dup
      // 2f1: astore 0
      // 2f2: ldc2_w 8590704187498806186
      // 2f5: lload 2
      // 2f6: invokedynamic þ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fb: ifeq 377
      // 2fe: aload 0
      // 2ff: ldc2_w 8591643513734574897
      // 302: lload 2
      // 303: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 308: checkcast net/minecraft/class_1799
      // 30b: dup
      // 30c: astore 8
      // 30e: aload 4
      // 310: ifnonnull 34e
      // 313: ldc2_w 8592660370061158942
      // 316: lload 2
      // 317: invokedynamic þ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31c: aload 4
      // 31e: ifnonnull 379
      // 321: goto 32e
      // 324: ldc2_w 8585306968540121982
      // 327: lload 2
      // 328: invokedynamic d (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32d: athrow
      // 32e: ifeq 34c
      // 331: goto 33e
      // 334: ldc2_w 8585306968540121982
      // 337: lload 2
      // 338: invokedynamic d (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33d: athrow
      // 33e: aload 0
      // 33f: goto 2f2
      // 342: ldc2_w 8585306968540121982
      // 345: lload 2
      // 346: invokedynamic d (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34b: athrow
      // 34c: aload 8
      // 34e: ldc2_w 8590871706448967403
      // 351: lload 2
      // 352: invokedynamic þ (Ljava/lang/Object;JJ)Lnet/minecraft/class_1792; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 357: aload 7
      // 359: if_acmpeq 36d
      // 35c: bipush 3
      // 35d: bipush 3
      // 35e: ixor
      // 35f: bipush 1
      // 360: dup
      // 361: pop2
      // 362: ireturn
      // 363: ldc2_w 8585306968540121982
      // 366: lload 2
      // 367: invokedynamic d (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36c: athrow
      // 36d: bipush 1
      // 36e: dup
      // 36f: dup
      // 370: pop2
      // 371: istore 6
      // 373: aload 0
      // 374: goto 2f2
      // 377: iload 6
      // 379: ireturn
      // 37a: aload 5
      // 37c: ldc2_w 8583908346645282398
      // 37f: lload 2
      // 380: invokedynamic Ë (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 385: aload 1
      // 386: ldc2_w 8591890071451433311
      // 389: lload 2
      // 38a: invokedynamic d (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38f: ireturn
      // 390: aload 5
      // 392: ldc2_w 8583908346645282398
      // 395: lload 2
      // 396: invokedynamic Ë (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39b: aload 1
      // 39c: ldc2_w 8591890071451433311
      // 39f: lload 2
      // 3a0: invokedynamic d (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a5: aload 4
      // 3a7: ifnonnull 3cf
      // 3aa: ifeq 3cb
      // 3ad: goto 3ba
      // 3b0: ldc2_w 8585306968540121982
      // 3b3: lload 2
      // 3b4: invokedynamic d (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b9: athrow
      // 3ba: bipush 5
      // 3bb: bipush 2
      // 3bc: ishr
      // 3bd: dup
      // 3be: dup
      // 3bf: pop2
      // 3c0: ireturn
      // 3c1: ldc2_w 8585306968540121982
      // 3c4: lload 2
      // 3c5: invokedynamic d (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ca: athrow
      // 3cb: bipush 0
      // 3cc: bipush 1
      // 3cd: dup
      // 3ce: pop2
      // 3cf: ireturn
   }

   @Override
   public int ѵ() {
      long var1 = b ^ 46484958410901L;
      return c<"d">(c<"þ">(c<"µ">(1535829875152038960L, var1), 1533550029296880375L, var1), 0.25F, 1534667579004765326L, var1);
   }

   @Override
   public void М(class_4587 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_ED1992.b J
      // 003: ldc2_w 21788807719421
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 304158745311736464
      // 00b: lload 2
      // 00c: invokedynamic d (JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 4
      // 013: aload 0
      // 014: astore 5
      // 016: aload 5
      // 018: ldc2_w 305792213523172672
      // 01b: lload 2
      // 01c: invokedynamic Ë (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 021: aload 4
      // 023: ifnonnull 04e
      // 026: ifnull 05a
      // 029: goto 036
      // 02c: ldc2_w 304956696787777632
      // 02f: lload 2
      // 030: invokedynamic d (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 035: athrow
      // 036: aload 5
      // 038: ldc2_w 305792213523172672
      // 03b: lload 2
      // 03c: invokedynamic Ë (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 041: goto 04e
      // 044: ldc2_w 304956696787777632
      // 047: lload 2
      // 048: invokedynamic d (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04d: athrow
      // 04e: ldc2_w 297532623108839680
      // 051: lload 2
      // 052: invokedynamic þ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 057: ifeq 065
      // 05a: return
      // 05b: ldc2_w 304956696787777632
      // 05e: lload 2
      // 05f: invokedynamic d (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 064: athrow
      // 065: ldc2_w 297872302935763258
      // 068: lload 2
      // 069: invokedynamic µ (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06e: ldc2_w 304857951558150478
      // 071: lload 2
      // 072: invokedynamic Ë (Ljava/lang/Object;JJ)Lnet/minecraft/class_757; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: ldc2_w 298471569793520064
      // 07a: lload 2
      // 07b: invokedynamic þ (Ljava/lang/Object;JJ)Lnet/minecraft/class_4184; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 080: ldc2_w 299262337191753844
      // 083: lload 2
      // 084: invokedynamic þ (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: astore 0
      // 08a: aload 1
      // 08b: aload 5
      // 08d: dup
      // 08e: dup_x1
      // 08f: ldc2_w 297447166167062721
      // 092: lload 2
      // 093: invokedynamic Ë (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 098: ldc2_w 304447995965020461
      // 09b: lload 2
      // 09c: invokedynamic þ (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a1: i2d
      // 0a2: ldc2_w 0.5
      // 0a5: dadd
      // 0a6: dstore 6
      // 0a8: ldc2_w 297447166167062721
      // 0ab: lload 2
      // 0ac: invokedynamic Ë (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1: ldc2_w 297950203905830372
      // 0b4: lload 2
      // 0b5: invokedynamic þ (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba: i2d
      // 0bb: ldc2_w 0.8
      // 0be: dadd
      // 0bf: dstore 8
      // 0c1: ldc2_w 297447166167062721
      // 0c4: lload 2
      // 0c5: invokedynamic Ë (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: ldc2_w 298577151813980523
      // 0cd: lload 2
      // 0ce: invokedynamic þ (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: i2d
      // 0d4: ldc2_w 0.5
      // 0d7: dadd
      // 0d8: dstore 10
      // 0da: aload 5
      // 0dc: ldc2_w 305792213523172672
      // 0df: lload 2
      // 0e0: invokedynamic Ë (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e5: dload 6
      // 0e7: aload 0
      // 0e8: ldc2_w 304547760506720742
      // 0eb: lload 2
      // 0ec: invokedynamic Ë (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: dsub
      // 0f2: dload 8
      // 0f4: aload 0
      // 0f5: ldc2_w 306149355043159240
      // 0f8: lload 2
      // 0f9: invokedynamic Ë (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe: dsub
      // 0ff: dload 10
      // 101: aload 0
      // 102: ldc2_w 299165168393735618
      // 105: lload 2
      // 106: invokedynamic Ë (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10b: dsub
      // 10c: ldc_w 0.25
      // 10f: aload 5
      // 111: ldc2_w 297447166167062721
      // 114: lload 2
      // 115: invokedynamic Ë (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11a: ldc2_w 298805144193142199
      // 11d: lload 2
      // 11e: invokedynamic þ (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 123: ldc2_w 305924618652777020
      // 126: lload 2
      // 127: invokedynamic d (Ljava/lang/Object;Ljava/lang/Object;DDDFIJJ)V bsm=org/rusherhack/client/impl/C_ED1992.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12c: return
   }

   static {
      b();
      long var0 = b ^ 69561698779052L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[2];
      int var7 = 0;
      String var6 = "àâ½\u0080\u0005\u008fOîÉ\u0000«È\u001bçüÓÕÚÝåe]¶oÏû! \u008c\f@S\u0015h\u0001 åý!ú!µ9\u0006ªÌÍ½-Ý\u001aO®\u0088H\u0081}<\u0015+Oó\u0004oM¥5ÝÙ\u000båv(âL\u0081`R\u0091?2:ð(ß\u001aÉ\u0096\u0096Í\u009d\u0002\u000e& '¥\u009c\u001aJï\u0081¢\u0096\u0099eOhiê5d\t";
      int var8 = "àâ½\u0080\u0005\u008fOîÉ\u0000«È\u001bçüÓÕÚÝåe]¶oÏû! \u008c\f@S\u0015h\u0001 åý!ú!µ9\u0006ªÌÍ½-Ý\u001aO®\u0088H\u0081}<\u0015+Oó\u0004oM¥5ÝÙ\u000båv(âL\u0081`R\u0091?2:ð(ß\u001aÉ\u0096\u0096Í\u009d\u0002\u000e& '¥\u009c\u001aJï\u0081¢\u0096\u0099eOhiê5d\t"
         .length();
      char var5 = 'H';
      int var4 = -1;

      while (true) {
         byte[] var10 = var2.doFinal(var6.substring(++var4, var4 + var5).getBytes("ISO-8859-1"));
         String var13 = a(var10).intern();
         byte var10001 = -1;
         var9[var7++] = var13;
         if ((var4 += var5) >= var8) {
            c = var9;
            d = new String[2];
            return;
         }

         var5 = var6.charAt(var4);
      }
   }

   private static class_151 b(class_151 var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 17154;
      if (d[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])e.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               e.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/C_ED1992", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = c[var5].getBytes("ISO-8859-1");
         d[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return d[var5];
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
         throw new RuntimeException("org/rusherhack/client/impl/C_ED1992" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (j[var4] != null) {
         return var4;
      } else {
         Object var5 = i[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 42;
               case 1 -> 32;
               case 2 -> 36;
               case 3 -> 8;
               case 4 -> 35;
               case 5 -> 37;
               case 6 -> 63;
               case 7 -> 13;
               case 8 -> 61;
               case 9 -> 7;
               case 10 -> 58;
               case 11 -> 17;
               case 12 -> 12;
               case 13 -> 30;
               case 14 -> 40;
               case 15 -> 14;
               case 16 -> 31;
               case 17 -> 57;
               case 18 -> 62;
               case 19 -> 41;
               case 20 -> 9;
               case 21 -> 28;
               case 22 -> 15;
               case 23 -> 46;
               case 24 -> 45;
               case 25 -> 60;
               case 26 -> 19;
               case 27 -> 21;
               case 28 -> 2;
               case 29 -> 23;
               case 30 -> 39;
               case 31 -> 3;
               case 32 -> 49;
               case 33 -> 4;
               case 34 -> 26;
               case 35 -> 22;
               case 36 -> 6;
               case 37 -> 52;
               case 38 -> 51;
               case 39 -> 43;
               case 40 -> 47;
               case 41 -> 53;
               case 42 -> 48;
               case 43 -> 16;
               case 44 -> 29;
               case 45 -> 44;
               case 46 -> 0;
               case 47 -> 24;
               case 48 -> 38;
               case 49 -> 56;
               case 50 -> 5;
               case 51 -> 50;
               case 52 -> 11;
               case 53 -> 34;
               case 54 -> 10;
               case 55 -> 27;
               case 56 -> 1;
               case 57 -> 25;
               case 58 -> 55;
               case 59 -> 33;
               case 60 -> 20;
               case 61 -> 54;
               case 62 -> 18;
               default -> 59;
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

            j[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      i[0] = "^4Vd\u00117@<L+v6Q'AqP0";
      i[1] = "\u001dRoqE7\u0016]~>$9\u001dVzd";
      i[2] = "W&A(xwK<Ctbc[?\befk]:R(coH8\bǣ";
      i[3] = "P\u0012]wHrN\u001aG8*nI\u0007";
      i[4] = "\u0003bN*%W\u0003bYv)X\u0019)Yh)M\u001eX\u000b3q\u0007";
      i[5] = boolean.class;
      j[5] = "java/lang/Boolean";
      i[6] = "SU\u0002*)\u001aOO\u0000v3\u000e_LKg7\u0006YI\u0011*2\u0002LKKЄ";
      i[7] = "@IcYF\u0011KFr\u0016;\tXA{_";
      i[8] = "\u0014\u0017_\u000e\u0018\f\t\u0002\u0007,Y\u0001\u0011\u0004";
      i[9] = int.class;
      j[9] = "java/lang/Integer";
      i[10] = "c,=T-.\u007f6?\b7:o5t\u00190)ip/\u000e67\u007fp\u0019\u001534~\u000b.\u00133(";
      i[11] = float.class;
      j[11] = "java/lang/Float";
      i[12] = "\u0010V\u001dbIS\u0010V\n>E\\\n\u001d\n EI\rl]}\u001c\u000e";
      i[13] = "VLAK<CVLV\u00170LL\u0007V\t0YKv\u0007Qb";
      i[14] = "  sbV%<:q>L1,9:/H9*<`bM=?>:ƃ";
      i[15] = double.class;
      j[15] = "java/lang/Double";
      i[16] = "Rp1B\u0001wRp&\u001e\rxH;&\u0000\rmOJw__&";
      i[17] = "PNw}\u000f4PN`!\u0003;J\u0005`?\u0003.Mt7fZj";
      i[18] = void.class;
      j[18] = "java/lang/Void";
      i[19] = "j,o\b#ej,xT/jpgxJ/\u007fw\u0016*\u0013\u007f";
      i[20] = "gG-E\u0017mgG:\u0019\u001bb}\f:\u0007\u001bwz}jZJ";
      i[21] = "b<PgPQb<G;\\^xwG%\\K\u007f\u0006\u0013|\n";
      i[22] = "\u0005\u001a\u0000\u0018\u0018\u0016\u0019\u0000\u0002D\u0002\u0002\t\u0003IU\u0006\n\u000f\u0006\u0013\u0018\u000b\u0013\u0003F Z\u0005\u0001\u000b\u0004\u0014";
      i[23] = "Gt\u0002Qx\u0013[n\u0000\rb\u0007KmK\u001ce\u0014M(\u0016\u001a~\u0012Ah\u0002QY\u0003\\r\f\u0011m";
      i[24] = "^;{\u0013K8B!yOQ,R\"2^V?TgoXM9X'{\u0013|#D$OXM9X'{";
      i[25] = "%M|[^B%Mk\u0007RM?\u0006k\u0019RX8w:G\u0007\u0013";
      i[26] = "!z2\u0010]$!z%LQ+;1%RQ><@w\t\t\u007f";
      i[27] = "\u0002\u0007t!jo\u001e\u001dv}p{\u000e\u001e=lts\b\u001bg!yj\u0004[f{qv\u001e[Z{}w8\u0001zck";
      i[28] = "~iS\u0013\u000b/bsQO\u0011;rp\u001a^\u00153tu@\u0013\u00107aw\u001aЍ";
      i[29] = "\u0017$xgyT\u000b>z;c@\u001b=1*dS\u001dxl,\u007fU\u00118xgIN\u0017:z(er\u001d\"k eF";
      i[30] = "\u0017P\u0017g\u001b+\u000bJ\u0015;\u0001?\u001bI^*\u0006,\u001d\f\u001c&\u000e9\u0011L\u0017g \u0012\u0017E";
      i[31] = "\u0003~;J\u0018m\bq*\u0005ex\u001ak(F";
      i[32] = long.class;
      j[32] = "java/lang/Long";
      i[33] = "|WSbD\u0003`MQ>^\u0017pN\u001a/Z\u001fvK@b_\u001bcI\u001aϥ";
      i[34] = "@\u0012j\u000f\u001fB@\u0012}S\u0013MZY}M\u0013X](-\u0017K\u001e";
      i[35] = "aSQ8Cgj\\@w/dd^B8\u0003";
      i[36] = "6sh,`~*ijpzj:j!a}y</cmul0oh,[G6fhg`";
      i[37] = "% \u001f1-[% \bm!T?k\bs!A8\u001aZ/r\u0002r";
      i[38] = "yGG_w\u0016yGP\u0003{\u0019c\fP\u001d{\fd}\nB*K";
      i[39] = "\"\u0005\u00077l1._\n-\u000fȸ\u001e\u0003\u000b&c:\"\u0005\u0006.j";
      i[40] = "uD4N\u0007/\"L`\u0013|»D\u00074\u0015\u0003<)Ng\u001a\u0018";
      i[41] = "K\u0016J\n\u00100KB]Xn'IUsZ\n5I)\u0014\u000f\b4XLBM\u00109$";
      i[42] = "TK5f\u0004\u0005\u0002\u0015>bnǱn\u001877V\u0014\r\t5aRzULgx\f\u0017\u001c\u001fhcn\u0013\u0001\u00017n\u0001\u0017\t\u00173\u0007\u0007\u0015\u001c\u001c1h\u0003\u001d\n\u0018Xn\u0001\b\u0001\u001a7j\t\u001e\u0005sgb\u0001\u0011\u0010\t*m\u0004\u0005nM37\f\u0006\u0017\u00185:\u0016z\u0005\f4nU\u0013S\u0013?kn";
      i[43] = "\u0000LiO)vWD=\u0012Rн1\u000e:\u0013-nUT.Dk";
      i[44] = "MZ\u001b\"\u001bN\u0017NLdrQ\u0016DN]LAGT_$\u0019GJN#";
      i[45] = "\u0011\u001bR\u0016%$N_\u0003IA\u007f\u0011\u0004X\u001a(s(\nX\n,\u0015M\u001eS\u0019/s\u0013\u0011[\u0017A";
      i[46] = "=YH\u0004pXgM\u001fB\u0019]{X\n\u0012e[}5O\u0011 B9\bA\u001au<";
      i[47] = "\u0017\\\u000e\u00100\u0001\\\n\u0015\u0006W\fG\r\u0016\r\u0000[\u001d]Ka>\rT\u000f\u001b\u000e:\u0005B\u000b";
      i[48] = "g^J\u001f%)\"BO\u0011\\\t\u0000nc6\\{'GA\t3>;BO";
      i[49] = "n:{ou>av67\u00194v$+mp7\fv!;{/u#'6aS";
      i[50] = "\u0000\u007fy2\u0015\u0014I,v)w\u001cV<&*\u001b.\u0006pxpHyB!)}\r\u0018Ux;!w";
      i[51] = "2~\u000ee^\t>$\u0003\u007f=ƽ\u000e'\u0013y\u0000Xwz\u0007o\u0002d";
      i[52] = "u\u0017}A\u0018\u0006uCj\u0013fտ\u001a\u0013g\u0017\b\u0010|Mh\u001f\u0006~";
      i[53] = "\u001b|!\f\nRNr6CkJ\u0019\"+2WU\u001bqpK\nA\rsLY\u0014G\u0016w%\u000f\u000bL\u0013L";
      i[54] = "}9e^\u0014I6o~HsD-h}C$\u0013w8#/\u001aE>jp@\u001eM(n";
      i[55] = "H\u001aM`bRA\u001bM3\u0000\nO[V9l8\u001b\u001f\f`;o\u001cL\u0006<|\u0016IJ\u000b&\u0000";
      i[56] = "\u0005|A*TnS\"J.>ȷ?~@sAx[$T$\u0007\u0011";
      i[57] = "\\\u001c\u0002\u0006\u0004R\u0006\bU@mY\u000b\f:G\u0006\u0006\u0004\fC\u0012\u0000\u000b\u001ep\u0003E\u000bJ\u001a\u0015U\u0007\u0013Gf";
      i[58] = "@\u001c]\u0016\u001a+\u001c^F\u001fduL\u001av\t\u0002fH\u0007[\u0003\u001e[]\u000bX\u0015*`F\u0003f\u0012\rqBf\u0006Q[eC\u000bO\u0002T~!\\QV\u001bsE\u0006E\u0001]\u001a";
      i[59] = "\b\u0006\u0012\u0018}q\u0004\\\u001f\u0002\u001eƧ4_\u0014\u0003f\u007fYSN\u000e|\u001cL\f\u001c\u001d}g\bS\rP\u001e";
      i[60] = "b\u0015V?\u0019?5\u001d\u0002bb$S\u0001\u0010$\u0012w3\n\u0010#\u001fN?\u0014\u0016+[.4\u0014\u0011&b";
      i[61] = "tK)Y\r6\"\u0006g\\3=x\u001bq\u000fdj&I.c]ltJlY\rb|\u0014";
      i[62] = "U0\t\u0000\u0002(Bi\u001b\\x$U,\u000fT\u0003I\u0015m\u0000L\u0004,C/\u0018AxrQ>\b^\u001e,^6\u00060";
      i[63] = ";\u007fY\u000e::2e\u000fFG6.d\u0006\u0010+\u0004}$_KyS%}W\u0017-#}$\u0018\u0015G";
      i[64] = "E\\I.nZ\u0015RAp\u0017\u0005F\u001fDu{7\u0012R\u0018+'`\u001b\u0003Umo\u000fN\u001cZ+\u0017";
      i[65] = "\u000e7\u0003$w\\C7\u0002'\u000fBK2\u001f6wWK6\u001f&~>\u000f0I/sGZ6D5\u000f\u0001T4\u00123uL[1\u0006M1U\u00019\u00054dS\f#y";
      i[66] = "DQ\u001aRNlMP\u001a\u0001,4C\u0010\u0001\u000b@\u0006\u0017T[R\u0014Q\u0010\u0007Q\u000eP(E\u0001\\\u0014,";
      i[67] = "O\u0004\u0003V\u0013Z\u0006W\fMqR\u0019G\\N\u001d`O\u0002\u0001\u0016N7O\u0004\u0003V\u0013Z\u0006W\fMq\fK\u0004CK\u001cE\u0018\u000bX)JJ\u001bURO\u0014E\u0013[<";
      i[68] = "\u0000Z_+s\\\f\u0000R1\u0010ԋ<PB2(\u000e\u0006P\u00065u";
      i[69] = "z$lqVq\"}#s<dq==vPV%|a)\u0003\u0001w>1x\u0007h!!:}<";
      i[70] = "p3\u0005C>.~8P=f~?%<\u0004<u3%YR~m>Y";
      i[71] = "H3<l\u0007hA2<?e5Ku'\u0019\u00029O\u000ey9U7^w,?X-\"";
      i[72] = "\u007fmqT\u001du(e%\tfΤN/\"\b\u0019m*u6__\u0004tyvO\u000f`.m!\tf?3z ^\u0000a<r.0";
      i[73] = "_+)D&BQ |:x\u0016\u001b\u0007}Jd\u007f[<\u007fTv\u0019\u00053wZ\u0018";
      i[74] = "\u00119dF\u00167Zo\u007fPq:Ah|[&m\u001b8 7\u0018;RjqX\u001c3Dn";
      i[75] = "cb\u0010('n*1\u001f3Ef5!O0)Tgl\u0017fEb58B<<;!,VW";
      i[76] = "\rUaL?HZ]5\u0011Dɝ<F!D-\u0002U\u0010>O(9";
      i[77] = "\u0011\u0010\u0003\u001a;tD\u000f\f\\C~L\f\u0012\u0002/L\u001eIKX}\u001b\u0010L\u000e\u0014$x[\u001a\u0015\u0002C";
      i[78] = "YT.Ev|^\u0015'\u001f\u0010h@^dNv\u007faE{NUbY@\u007fX\u0010fDXuAb:P\u0014q#";
      i[79] = "y_1\"\u0019v/\u0001:&sΫC]0{\f`'\u0007$,J\t";
      i[80] = "SE0^t\u0016\u0016Y5P\r\u0016\u0003D\u000e~GyPSdSq\u0000\u0005UiI\r";
      i[81] = "\u0018G\"Z[\rOOv\u0007 խ)\u0004`QN\u0012OZoY@|";
      i[82] = "\u007fJzvB%!\u001b|n&\u001d\u0019Nf`\u001b|`\u0013rv\u0019@%\f|9\u001a9x\u0018j;&";
      i[83] = "&m`\u0018z#p3k\u001c\u0010ɣ\u001c?0\u0002.>!61\u0002}";
      i[84] = "~T\u0003d\f_nR\u0013{mHsT\u001cs\u0001z/\u0015D/mLsM\u0011\u007f\u0014\u0015gY\u0005\u0014\rQaX\u001df\u001dWqG|";
      i[85] = "\fW:yfcE\u00045b\u0004kZ\u0014eahY\bY;>\u00045J\u0007khbkE\u000fe\u0006";
      i[86] = "/;o>v\u0001x3;c\rǲ\u001e\u007f59u\u0013sso4o";
      i[87] = "K\u007fSX <\u0013&\u001cZJ)@f\u0002_&\u001b\u0014'Y\ttL\u0011d\u0006\u0005v5Lp\u0010\u0007J'Rv\u000b\u0003#qM}\u000e8";
      i[88] = "J\u000elx\u0000_G\u001aa6?\u0006Oaqu\u0003Y\u001a\u0004'8M\\";
      i[89] = ",dv3~f >{)\u001dխ\u0010=k/ 7i`\u007f9\"\u000b{~y\"&b-ar'\u001d";
      i[90] = ">>G\n\u0003'wmH\u0011a/h}\u0018\u0012\r\u001d:0HIaq:>\u0007\u0017\f8i1\u001cuZu:~\u001a\u0018\u0013&5exN\u001c%ko\u001e\u0010\u0013-e\u0001";
      i[91] = ":3yG#s32y\u0014A+=rb\u001e-\u0019i68G}Nne2\u001b=7;c?\u0001A";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = i[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(j[var4]);
            i[var4] = var5;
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
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = j[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               i[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     i[var4] = var13;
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
               var12 = f(114711690018670L, 0L);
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
      Object var5 = i[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = j[var4];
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
               i[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f(114711690018670L, 0L);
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
                     i[var4] = var19;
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
               var23 = f(114711690018670L, 0L);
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
         if (var8 != 203 && var8 != 207 && var8 != 181 && var8 != 'T') {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 254) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'd') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 203) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 207) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 181) {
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

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_ED1992" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
