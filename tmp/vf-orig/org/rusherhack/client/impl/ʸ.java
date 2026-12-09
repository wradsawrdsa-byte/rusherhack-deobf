package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.ui.window.content.ListItemContent;
import org.rusherhack.client.api.ui.window.context.ContextAction;
import org.rusherhack.client.api.ui.window.view.ListView;
import org.rusherhack.client.api.ui.window.view.ListView.Column;
import org.rusherhack.local.LocalAccess;

public final class ʸ extends ListItemContent {
   private final Ѽ A;
   private static final long c = yd.a(5657070092778093863L, -597526859723783688L, MethodHandles.lookup().lookupClass()).a(269766247376624L);
   private static final String[] d;
   private static final String[] e;
   private static final Map f = new HashMap(13);
   private static final Object[] j = new Object[45];
   private static final String[] k = new String[45];

   public String getAsString(Column param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/ʸ.c J
      // 003: ldc2_w 53389338268303
      // 006: lxor
      // 007: lstore 2
      // 008: aload 0
      // 009: aload 1
      // 00a: astore 0
      // 00b: astore 1
      // 00c: ldc2_w -7764872298864459716
      // 00f: lload 2
      // 010: invokedynamic z (JJ)Z bsm=org/rusherhack/client/impl/ʸ.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 015: aload 0
      // 016: ldc2_w -7768290063312570333
      // 019: lload 2
      // 01a: invokedynamic µ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/ʸ.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01f: ldc2_w -7768094803923142392
      // 022: lload 2
      // 023: invokedynamic µ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/ʸ.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 028: astore 0
      // 029: istore 4
      // 02b: bipush -1
      // 02c: bipush 1
      // 02d: dup
      // 02e: pop2
      // 02f: istore 5
      // 031: aload 0
      // 032: ldc2_w -7767660415904007012
      // 035: lload 2
      // 036: invokedynamic µ (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/ʸ.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03b: lookupswitch 194 2 3373707 25 1955165959 120
      // 054: aload 0
      // 055: goto 062
      // 058: ldc2_w -7765053904647025117
      // 05b: lload 2
      // 05c: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʸ.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061: athrow
      // 062: bipush 0
      // 063: ifne 062
      // 066: sipush 2792
      // 069: ldc2_w 3571486228907582850
      // 06c: lload 2
      // 06d: lxor
      // 06e: invokedynamic p (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/ʸ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 073: ldc2_w -7768534845008364626
      // 076: lload 2
      // 077: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/ʸ.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c: ldc2_w -7768000953960578315
      // 07f: lload 2
      // 080: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/ʸ.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 085: iload 4
      // 087: ifeq 0b0
      // 08a: goto 097
      // 08d: ldc2_w -7765053904647025117
      // 090: lload 2
      // 091: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʸ.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: athrow
      // 097: ifeq 0fd
      // 09a: goto 0a7
      // 09d: ldc2_w -7765053904647025117
      // 0a0: lload 2
      // 0a1: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʸ.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a6: athrow
      // 0a7: bipush 3
      // 0a8: bipush 2
      // 0a9: ishr
      // 0aa: bipush 1
      // 0ab: dup
      // 0ac: pop2
      // 0ad: dup
      // 0ae: istore 5
      // 0b0: goto 0ff
      // 0b3: aload 0
      // 0b4: sipush 28418
      // 0b7: ldc2_w 5417849900013944941
      // 0ba: lload 2
      // 0bb: lxor
      // 0bc: invokedynamic p (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/ʸ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1: ldc2_w -7764992659574655951
      // 0c4: lload 2
      // 0c5: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/ʸ.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: ldc2_w -7768000953960578315
      // 0cd: lload 2
      // 0ce: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/ʸ.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: iload 4
      // 0d5: ifeq 0fb
      // 0d8: ifeq 0fd
      // 0db: goto 0e8
      // 0de: ldc2_w -7765053904647025117
      // 0e1: lload 2
      // 0e2: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʸ.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: athrow
      // 0e8: bipush 3
      // 0e9: bipush 1
      // 0ea: ishr
      // 0eb: dup
      // 0ec: dup
      // 0ed: pop2
      // 0ee: goto 0fb
      // 0f1: ldc2_w -7765053904647025117
      // 0f4: lload 2
      // 0f5: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʸ.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: athrow
      // 0fb: istore 5
      // 0fd: iload 5
      // 0ff: lookupswitch 196 2 0 25 1 158
      // 118: aload 1
      // 119: bipush 0
      // 11a: ifne 19a
      // 11d: ldc2_w -7764953384757405160
      // 120: lload 2
      // 121: invokedynamic é (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/Ѽ; bsm=org/rusherhack/client/impl/ʸ.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 126: ldc2_w -7764299540762032221
      // 129: lload 2
      // 12a: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/ʸ.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12f: iload 4
      // 131: ifeq 199
      // 134: goto 141
      // 137: ldc2_w -7765053904647025117
      // 13a: lload 2
      // 13b: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʸ.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 140: athrow
      // 141: ldc "1"
      // 143: ldc2_w -7768534845008364626
      // 146: lload 2
      // 147: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/ʸ.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14c: ldc2_w -7767603890575103234
      // 14f: lload 2
      // 150: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/ʸ.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 155: ifeq 186
      // 158: goto 165
      // 15b: ldc2_w -7765053904647025117
      // 15e: lload 2
      // 15f: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʸ.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 164: athrow
      // 165: sipush 19342
      // 168: ldc2_w 5446773802366575845
      // 16b: lload 2
      // 16c: lxor
      // 16d: invokedynamic p (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/ʸ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 172: ldc2_w -7764992659574655951
      // 175: lload 2
      // 176: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/ʸ.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17b: areturn
      // 17c: ldc2_w -7765053904647025117
      // 17f: lload 2
      // 180: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʸ.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 185: athrow
      // 186: aload 1
      // 187: ldc2_w -7764953384757405160
      // 18a: lload 2
      // 18b: invokedynamic é (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/Ѽ; bsm=org/rusherhack/client/impl/ʸ.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 190: ldc2_w -7764299540762032221
      // 193: lload 2
      // 194: invokedynamic é (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/ʸ.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 199: areturn
      // 19a: goto 119
      // 19d: ldc2_w -7764819689799418118
      // 1a0: lload 2
      // 1a1: invokedynamic h (JJ)Ljava/text/SimpleDateFormat; bsm=org/rusherhack/client/impl/ʸ.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a6: aload 1
      // 1a7: ldc2_w -7764953384757405160
      // 1aa: lload 2
      // 1ab: invokedynamic é (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/Ѽ; bsm=org/rusherhack/client/impl/ʸ.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b0: ldc2_w -7764466888338340641
      // 1b3: lload 2
      // 1b4: invokedynamic é (Ljava/lang/Object;JJ)Ljava/util/Date; bsm=org/rusherhack/client/impl/ʸ.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b9: ldc2_w -7767894193309404982
      // 1bc: lload 2
      // 1bd: invokedynamic µ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/ʸ.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c2: areturn
      // 1c3: sipush 25780
      // 1c6: ldc2_w 9078430715211582428
      // 1c9: lload 2
      // 1ca: lxor
      // 1cb: invokedynamic p (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/ʸ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d0: ldc2_w -7768534845008364626
      // 1d3: lload 2
      // 1d4: invokedynamic z (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/ʸ.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d9: areturn
      // try (25 -> 31): 32 net/minecraft/class_151
      // try (36 -> 51): 52 net/minecraft/class_151
      // try (38 -> 57): 58 net/minecraft/class_151
      // try (71 -> 86): 87 net/minecraft/class_151
      // try (85 -> 97): 98 net/minecraft/class_151
      // try (106 -> 116): 117 net/minecraft/class_151
      // try (108 -> 129): 130 net/minecraft/class_151
      // try (121 -> 143): 143 net/minecraft/class_151
   }

   public ʸ(Ѽ var1, ListView<ʸ> var2) {
      long var3 = c ^ 115853119171965L;
      Ѽ var6 = var1;
      ʸ var8 = this;
      var8./* $VF: Unable to resugar constructor */<init>(d<"h">(-1459142569010328466L, var3), var2);
      var8.A = var6;
      ArrayList var7 = new ArrayList();

      ArrayList var9;
      ContextAction var10001;
      ContextAction var10002;
      String var10003;
      ʸ var10004;
      label17: {
         try {
            d<"µ">(
               var7,
               new ContextAction(
                  d<"z">(a<"p">(24130, 9134496528165064413L ^ var3), -1458384082801965988L, var3),
                  () -> {
                     long var1x = c ^ 120811175576314L;
                     d<"µ">(
                        d<"µ">(d<"h">(-4303988249906358025L, var1x), -4302444868891236736L, var1x),
                        d<"é">(this, -4303183502474540435L, var1x),
                        -4303737298937016880L,
                        var1x
                     );
                  }
               ),
               -1454954943091551551L,
               var3
            );
            d<"µ">(
               var7,
               new ContextAction(
                  d<"z">(a<"p">(14649, 4923866123038108071L ^ var3), -1454823751148368957L, var3),
                  () -> {
                     long var1x = c ^ 59179917561039L;
                     d<"µ">(
                        d<"µ">(d<"h">(-8471146314696878398L, var1x), -8466770471108777803L, var1x),
                        d<"é">(this, -8467509103836707752L, var1x),
                        -8470389227501183545L,
                        var1x
                     );
                  }
               ),
               -1454954943091551551L,
               var3
            );
            var10001 = new ContextAction;
            var9 = var7;
            var10002 = var10001;
            if (d<"é">(d<"é">(var8, -1454942118927129110L, var3), -1455199470021658181L, var3)) {
               var10003 = d<"z">(a<"p">(29655, 1062423107119309643L ^ var3), -1458384082801965988L, var3);
               var10004 = var8;
               break label17;
            }
         } catch (class_151 var5) {
            throw d<"z">(var5, -1455043875784068655L, var3);
         }

         var10003 = d<"z">(a<"p">(18274, 8815963349487147001L ^ var3), -1454823751148368957L, var3);
         var10004 = var8;
      }

      var10002./* $VF: Unable to resugar constructor */<init>(
         var10003,
         () -> {
            // $VF: Couldn't be decompiled
            // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
            // java.lang.RuntimeException: parsing failure!
            //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
            //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
            //
            // Bytecode:
            // 00: getstatic org/rusherhack/client/impl/ʸ.c J
            // 03: ldc2_w 119463211810298
            // 06: lxor
            // 07: lstore 1
            // 08: ldc2_w -340787169113291549
            // 0b: lload 1
            // 0c: invokedynamic z (JJ)Z bsm=org/rusherhack/client/impl/ʸ.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
            // 11: istore 3
            // 12: aload 0
            // 13: dup
            // 14: ldc2_w -340017230427835027
            // 17: lload 1
            // 18: invokedynamic é (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/Ѽ; bsm=org/rusherhack/client/impl/ʸ.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
            // 1d: swap
            // 1e: ldc2_w -340017230427835027
            // 21: lload 1
            // 22: invokedynamic é (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/Ѽ; bsm=org/rusherhack/client/impl/ʸ.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
            // 27: ldc2_w -339720289417189060
            // 2a: lload 1
            // 2b: invokedynamic é (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/ʸ.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
            // 30: iload 3
            // 31: ifne 58
            // 34: ifne 57
            // 37: goto 44
            // 3a: ldc2_w -339563596549299882
            // 3d: lload 1
            // 3e: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʸ.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
            // 43: athrow
            // 44: bipush 5
            // 45: bipush 2
            // 46: ishr
            // 47: dup
            // 48: dup
            // 49: pop2
            // 4a: goto 5b
            // 4d: ldc2_w -339563596549299882
            // 50: lload 1
            // 51: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/ʸ.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
            // 56: athrow
            // 57: bipush 0
            // 58: bipush 1
            // 59: dup
            // 5a: pop2
            // 5b: ldc2_w -339720289417189060
            // 5e: lload 1
            // 5f: invokedynamic r (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/ʸ.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
            // 64: ldc2_w -340285204168762135
            // 67: lload 1
            // 68: invokedynamic h (JJ)Lorg/rusherhack/client/impl/Ś; bsm=org/rusherhack/client/impl/ʸ.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
            // 6d: ldc2_w -339603486221455142
            // 70: lload 1
            // 71: invokedynamic µ (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/ʸ.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
            // 76: return
            // try (8 -> 23): 24 net/minecraft/class_151
            // try (22 -> 35): 35 net/minecraft/class_151
         }
      );
      d<"µ">(var9, var10001, -1454954943091551551L, var3);
      d<"µ">(var8, var7, -1458458396601389687L, var3);
   }

   public void onDoubleClick() {
      long var1 = c ^ 118219169629795L;
      d<"µ">(d<"µ">(d<"h">(-4549709739159167890L, var1), -4552115258430250471L, var1), d<"é">(this, -4552854437495369996L, var1), -4548904045897938615L, var1);
   }

   static {
      _clinit_done: {
      c();
      long var0 = c ^ 84827579269919L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[8];
      int var7 = 0;
      String var6 = "ih°?û-UÕ\u00067Ï\u0094÷8®Ñ(äç\u0080<Ì\u0017ÆÆ\u0017½D²\u0082÷«\u008a\u0093pPxó1#Û\u00163\u001fpÚ\u0007ç\u0003íUæö1\u009bm\u0092\u0010_$\u001e\u009aA¾\u0094\u009e³ñi¤Ü\u009eD\u0000(]ïô\u001bÿ1Ç\u0089¦¬jÌ\u0005³Ï3/7\u009däÑ?dì9\u000e\u0094aSò\u0014è\u0011\u001a\u0088°Ú\r`ë\u0010\u0090ÛÊ\f¿¼×gÞïïæ$ç-\u0083\u0010ë% àgÿRßìÊiþð\u0013ím";
      int var8 = "ih°?û-UÕ\u00067Ï\u0094÷8®Ñ(äç\u0080<Ì\u0017ÆÆ\u0017½D²\u0082÷«\u008a\u0093pPxó1#Û\u00163\u001fpÚ\u0007ç\u0003íUæö1\u009bm\u0092\u0010_$\u001e\u009aA¾\u0094\u009e³ñi¤Ü\u009eD\u0000(]ïô\u001bÿ1Ç\u0089¦¬jÌ\u0005³Ï3/7\u009däÑ?dì9\u000e\u0094aSò\u0014è\u0011\u001a\u0088°Ú\r`ë\u0010\u0090ÛÊ\f¿¼×gÞïïæ$ç-\u0083\u0010ë% àgÿRßìÊiþð\u0013ím".length();
      int var5 = 16;
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var6.substring(++var12, var12 + var5);
         int var10001 = -1;

         while (true) {
            byte[] var10 = var2.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = a(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var19;
                  if ((var12 += var5) >= var8) {
                     d = var9;
                     e = new String[8];
                     break _clinit_done;
                  }

                  var5 = var6.charAt(var12);
                  break;
               default:
                  var9[var7++] = var19;
                  if ((var12 += var5) < var8) {
                     var5 = var6.charAt(var12);
                     continue label27;
                  }

                  var6 = "¦)\u0095\u0011·\u0007Á\u0001\u007f²\u0093Ume\u009aÏÔÉùL<oÎ\u0083\u0094U.êßðÄu¸\u001d=\u0096\u0098s\u0083\u008a ¥\u008bvWýÚ:ø¦b\u0080Ã\u0003¦õlª\u0002c\u0087C\u0096Þ\u0019ÏA¸#öÛ¯µ";
                  var8 = "¦)\u0095\u0011·\u0007Á\u0001\u007f²\u0093Ume\u009aÏÔÉùL<oÎ\u0083\u0094U.êßðÄu¸\u001d=\u0096\u0098s\u0083\u008a ¥\u008bvWýÚ:ø¦b\u0080Ã\u0003¦õlª\u0002c\u0087C\u0096Þ\u0019ÏA¸#öÛ¯µ".length();
                  var5 = 40;
                  var12 = -1;
            }

            var13 = var6.substring(++var12, var12 + var5);
            var10001 = 0;
         }
      }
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

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 31570;
      if (e[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])f.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               f.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/ʸ", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)(var1 >>> 56);

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = d[var5].getBytes("ISO-8859-1");
         e[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return e[var5];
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
         throw new RuntimeException("org/rusherhack/client/impl/ʸ" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (k[var4] != null) {
         return var4;
      }

      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      int var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 19;
         case 1 -> 26;
         case 2 -> 23;
         case 3 -> 34;
         case 4 -> 48;
         case 5 -> 18;
         case 6 -> 15;
         case 7 -> 61;
         case 8 -> 5;
         case 9 -> 22;
         case 10 -> 21;
         case 11 -> 10;
         case 12 -> 8;
         case 13 -> 39;
         case 14 -> 45;
         case 15 -> 57;
         case 16 -> 25;
         case 17 -> 46;
         case 18 -> 50;
         case 19 -> 55;
         case 20 -> 32;
         case 21 -> 27;
         case 22 -> 56;
         case 23 -> 11;
         case 24 -> 29;
         case 25 -> 37;
         case 26 -> 54;
         case 27 -> 52;
         case 28 -> 4;
         case 29 -> 40;
         case 30 -> 51;
         case 31 -> 28;
         case 32 -> 60;
         case 33 -> 58;
         case 34 -> 49;
         case 35 -> 30;
         case 36 -> 14;
         case 37 -> 20;
         case 38 -> 31;
         case 39 -> 24;
         case 40 -> 12;
         case 41 -> 9;
         case 42 -> 17;
         case 43 -> 47;
         case 44 -> 63;
         case 45 -> 16;
         case 46 -> 6;
         case 47 -> 38;
         case 48 -> 2;
         case 49 -> 1;
         case 50 -> 13;
         case 51 -> 44;
         case 52 -> 62;
         case 53 -> 3;
         case 54 -> 42;
         case 55 -> 43;
         case 56 -> 41;
         case 57 -> 7;
         case 58 -> 35;
         case 59 -> 59;
         case 60 -> 33;
         case 61 -> 53;
         case 62 -> 0;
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

      k[var4] = new String(var13);
      return var4;
   }

   private static void c() {
      j[0] = "#o851Y?u:i+M/vqx/E)s+5М";
      j[1] = "{cD\u001b\u001a\u0017gyFG\u0000\u0003wz\rV\u0004\u000bq\u007fW\u001b\u0001\u000fd}\rǭ";
      j[2] = "y4ZrPFe.X.JRu-\u0013?NZs(IrK^f*\u0013ˤ";
      j[3] = "+Nf\u0012p\u00147TdNj\u0000'W/_n\b!Ru\u0012k\f4P/р";
      j[4] = "1\u000eE\u0014\tG/\u0006_[D]5\fF\u0007UW5\u001b\u001d3RF.\u001dV";
      j[5] = void.class;
      k[5] = "java/lang/Void";
      j[6] = "c_k\t0B}WqFZV}[";
      j[7] = "a8~\u001a<\u000ej7oUA\u0016y0f\u001c";
      j[8] = "s\u0013,R#1s\u0013;\u000e/>iX;\u0010/+n)iI\u007f";
      j[9] = ".\u0003i\bn\u001e2\u0019kTt\n\"\u001a Ep\u0002$\u001fz\bu\u00061\u001d Ty\u0005%\u0014|\bԽ";
      j[10] = "$\f\u0007FXs+\u0015\u0005\t%n#\u001d\u001dB2f:\b7H\u0004j/\u0019";
      j[11] = "\u0017K'59j\u000bQ%i#~\u001bRnx'v\u001dW45\"r\bUnψ";
      j[12] = boolean.class;
      k[12] = "java/lang/Boolean";
      j[13] = ",wU<kj'xDs\nd,s@)";
      j[14] = "BC9\u001a7\u0001IL(UZ\u0005IP\u001c\u001eh\u0018ML,\u001e";
      j[15] = int.class;
      k[15] = "java/lang/Integer";
      j[16] = "\u0001\u0015\u007f/ln\u001d\u000f}svz\r\f6bqi\u000bI{nsv\u000f\t|/ni\u0001\u0004}rmr\u0000\u00006Bqv\u0003\u0006veNi\u0001\u0004}rmr\u0000\u0000Khpp";
      j[17] = "?:Q3k0# Soq$3#\u0018~u,5&B3x59fCt729&Rrnk&!Sj7\t9;BKp 'luru0=&";
      j[18] = ":\u0007d$\u001fY&\u001dfx\u0005M6\u001e-i\u0001E0\u001bw$\u0004A%\u0019-Ő";
      j[19] = "8?)T9O&73\u001b[S!*";
      j[20] = "!\u0004<\u0014\u0001J=\u001e>H\u001b^-\u001duY\u001fV+\u0018/\u0014\u0012O'X.S]H'\u0018?U\u0004\u0011-\u00195N\u0016Q:X\fS\u001d[!\u0001\u0018U\u001dK+\u0018/";
      j[21] = "%pP\"`|s{[!\fӒ\u001f#\u0007{r>s&Pf4";
      j[22] = "\f\u0001\u0017HypNBL*ȋ\u0016I\u0011\u001a\u0012agP\u001dH*";
      j[23] = ":3([\u0019[l8#XuѰ\u0000`?Z\n\u0015mg<\u000fJ";
      j[24] = "\\\u0004Z5\u000f\u000e\n\u000fQ6cČf[Ab\u0007T[WVw\u001d";
      j[25] = "/6]!\u0013\u0000?r\u0006|\u007f˄Dq\u000ey\u001a\u0000~p\u0012.N}";
      j[26] = "h7t\u001c}J6'k\u0001\u001e\u0019Qy/\r$H!|+\u001cnsoyx^%\u0003j}i\u0014\u001e";
      j[27] = "\tk\u00185!n\u001ac\b?O?\tbhv!2\u0018k\u000bz/,\u000b\u000eX:!2\u00033T-4(e";
      j[28] = "abyFl<?rf[\u000fLX(sX6id~xS5";
      j[29] = "v\u001f_\u0017 -)L\t\u0015\u001aƹHO\u0016Me'%H\u0015\u0018%Ut\u0002_\nh8s\u0001\nJ\u001a";
      j[30] = "v\u007f\u000f$-\u0000 t\u0004'AПL/Uf0F.zSa1";
      j[31] = "'\u0017,_\u0001{sE\u007f\u0001bϫ\u0017Nm\r\u0006&*Bz\u0018\u001c@";
      j[32] = "P\nU\u0010r\u0018@N\u000eM\u001eǥ;\u001d\u0019\u001e \tF\r]E}";
      j[33] = "\u001a3B+5B\u001d0\u0017kGSA\u0006\u001d+*Um+\u00019G\u0013Wz\u0005&*\u0014T/ET";
      j[34] = "\u0003B9/G6VD>.=:[\u0004'7AT\u0000O\" C8\u0005\u0018?f=hMF=,PoN\u0013}^";
      j[35] = "\f\u000bF\u000f\u0002\u007f\u000b\b\u0013Op\u007fI\u0007\u0017\u0014\u000b\u0012\u0001\u0014\u001a\r\u0015q\r\u001a\u0004\u001ep\"M\u0014\u001a\u0016M.Z\u0001\u0000p";
      j[36] = "\u000b\fXH{c\u0012\u0000\npĦ\u0012K\t\u000fIj.\u001d\u0002\u0004J\u0006(\f\u001c\u0002@~)\u0013\u0017\np";
      j[37] = "*\u0001\u0017Wa[3\rEoѿ*j\u0004@Vp\u0016<\u000fKU\u001c\u00113\rC\u0012&\u0010/Z\u0017o";
      j[38] = "\u0005\u0001s1\u001fI\u0002\u0002&qmO^\u00167'\fBBp\"q\u0003HX\rq%\u001cG9@6 \tB\u0004L!5\u0013$";
      j[39] = "#l\u001b\\>|$oN\u001cLqvfCh+}r\u001dJ_7{d\u007fQEv{\u001f";
      j[40] = "{\u0001]6rp9B\u0006Tϟ\u0016{\u0001]6rp9B\u0006";
      j[41] = "_c6\u001a\"E\u000b1eDAůo:wH%\u0018R6`]?~";
      j[42] = "vN'$\u001dRvG3wsCv_\nz\u0015DvS=X\u001e^f#-x\u0003Ju\u001b>p\u0013@\u001b\u0018\"{\u0016E!\u0019>,B8";
      j[43] = "\u0015ggGW-Ek:\u0005,}\u007f='CS#\u0012:$\u0016\u0013QCpn\u0004^<Ds;D,";
      j[44] = "N,RvX\u0013\u001d+\u000bq>\u0010Hi)s[\u0012%)\u001e\"A\rH.\u001dw\u0001\u007f";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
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

   private static Field e(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field f(Class var0, String var1, Class var2) {
      Field var3 = e(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = f(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field k(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      }

      String var6 = k[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = e(var12, var10, var11);
         if (var13 != null) {
            j[var4] = var13;
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = f(var14[var15], var10, var11);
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
            var12 = j(958068573648171L, 0L);
         }
      }
   }

   private static Method e(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method f(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = e(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = f(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method l(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      }

      String var6 = k[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = j(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = e(var23, var10, var15, var13, var14);
         if (var26 != null) {
            j[var4] = var26;
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = j(958068573648171L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = f(var27[var18], var10, var15, var13, var14);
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
            var23 = j(958068573648171L, 0L);
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      int var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 233 && var8 != 114 && var8 != 104 && var8 != 117) {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 181) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 122) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 233) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 114) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 104) {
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

   private static Object c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = c(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/ʸ" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
