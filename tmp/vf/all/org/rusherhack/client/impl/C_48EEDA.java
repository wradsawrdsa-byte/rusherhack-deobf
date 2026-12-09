package org.rusherhack.client.impl;

import baritone.api.pathing.goals.GoalBlock;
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
import net.minecraft.class_2338;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class C_48EEDA implements C_3EA4D3 {
   private static final long a = C_D10D50.a(-2297003378530847868L, -5715368562299222656L, MethodHandles.lookup().lookupClass()).a(106086773055821L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[78];
   private static final String[] f = new String[78];

   @Override
   public void Ƚ(boolean var1) {
      long var2 = a ^ 95436937239591L;
      b<"A">(b<"ß">(b<"j">(8301058184377902443L, var2), 8298973443043153561L, var2), b<"j">(var1, 8301679561635265027L, var2), 8302301910217778051L, var2);
   }

   @Override
   public void Ѱ(boolean var1) {
      long var2 = a ^ 81539592530870L;
      b<"A">(b<"ß">(b<"j">(-4277763699848178950L, var2), -4271576923611210976L, var2), b<"j">(var1, -4277186578328105582L, var2), -4276537841005145070L, var2);
   }

   @Override
   public void Ƙ(boolean var1) {
      long var2 = a ^ 5293204113961L;
      b<"A">(b<"ß">(b<"j">(7295016026268414821L, var2), 7294931134764504490L, var2), b<"j">(var1, 7294476314584607757L, var2), 7294109034454513037L, var2);
      b<"A">(b<"ß">(b<"j">(7295016026268414821L, var2), 7295389644482286504L, var2), b<"j">(var1, 7294476314584607757L, var2), 7294109034454513037L, var2);
   }

   @Override
   public void ձ(double var1, double var3, double var5) {
      long var7 = a ^ 100480270388925L;
      b<"j">(-6795470444639907655L, var7);
      GoalBlock var11 = new GoalBlock((int)var1, (int)var3, (int)var5);
      b<"ÿ">(b<"ÿ">(b<"ÿ">(b<"j">(-6796710765463354415L, var7), -6796370049245805919L, var7), -6796784556312051106L, var7), var11, -6797508486111442630L, var7);

      try {
         if (!b<"j">(-6796350995466182530L, var7)) {
            b<"j">(new Setting[4], -6797220194173084490L, var7);
         }
      } catch (class_151 var10) {
         throw b<"j">(var10, -6797631589125115418L, var7);
      }
   }

   public static String Ҩ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_48EEDA.a J
      // 003: ldc2_w 11314545260607
      // 006: lxor
      // 007: lstore 0
      // 008: new java/lang/StringBuilder
      // 00b: dup
      // 00c: invokespecial java/lang/StringBuilder.<init> ()V
      // 00f: astore 3
      // 010: ldc2_w 1671946564629898811
      // 013: lload 0
      // 014: invokedynamic j (JJ)[Lorg/rusherhack/core/setting/Setting; bsm=org/rusherhack/client/impl/C_48EEDA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 019: ldc2_w 1670671329627108691
      // 01c: lload 0
      // 01d: invokedynamic j (JJ)Lbaritone/api/IBaritoneProvider; bsm=org/rusherhack/client/impl/C_48EEDA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 022: ldc2_w 1669745134129394723
      // 025: lload 0
      // 026: invokedynamic ÿ (Ljava/lang/Object;JJ)Lbaritone/api/IBaritone; bsm=org/rusherhack/client/impl/C_48EEDA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b: ldc2_w 1668795628045685644
      // 02e: lload 0
      // 02f: invokedynamic ÿ (Ljava/lang/Object;JJ)Lbaritone/api/behavior/IPathingBehavior; bsm=org/rusherhack/client/impl/C_48EEDA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 034: ldc2_w 1669838028872173877
      // 037: lload 0
      // 038: invokedynamic ÿ (Ljava/lang/Object;JJ)Ljava/util/Optional; bsm=org/rusherhack/client/impl/C_48EEDA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03d: astore 4
      // 03f: astore 2
      // 040: aload 3
      // 041: sipush 11742
      // 044: ldc2_w 6685749921301104047
      // 047: lload 0
      // 048: lxor
      // 049: invokedynamic x (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_48EEDA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e: ldc2_w 1671234948672377485
      // 051: lload 0
      // 052: invokedynamic j (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_48EEDA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 057: ldc2_w 1671460271096048363
      // 05a: lload 0
      // 05b: invokedynamic ÿ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=org/rusherhack/client/impl/C_48EEDA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 060: aload 4
      // 062: ldc2_w 1668990254197797294
      // 065: lload 0
      // 066: invokedynamic ÿ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_48EEDA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06b: aload 2
      // 06c: ifnull 0d8
      // 06f: ifeq 0d7
      // 072: goto 07f
      // 075: ldc2_w 1669611969278674788
      // 078: lload 0
      // 079: invokedynamic j (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_48EEDA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07e: athrow
      // 07f: ldc2_w 1670671329627108691
      // 082: lload 0
      // 083: invokedynamic j (JJ)Lbaritone/api/IBaritoneProvider; bsm=org/rusherhack/client/impl/C_48EEDA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 088: ldc2_w 1669745134129394723
      // 08b: lload 0
      // 08c: invokedynamic ÿ (Ljava/lang/Object;JJ)Lbaritone/api/IBaritone; bsm=org/rusherhack/client/impl/C_48EEDA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 091: ldc2_w 1668795628045685644
      // 094: lload 0
      // 095: invokedynamic ÿ (Ljava/lang/Object;JJ)Lbaritone/api/behavior/IPathingBehavior; bsm=org/rusherhack/client/impl/C_48EEDA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09a: ldc2_w 1669300413065929093
      // 09d: lload 0
      // 09e: invokedynamic ÿ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_48EEDA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: aload 2
      // 0a4: ifnull 0d8
      // 0a7: goto 0b4
      // 0aa: ldc2_w 1669611969278674788
      // 0ad: lload 0
      // 0ae: invokedynamic j (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_48EEDA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: athrow
      // 0b4: ifeq 0d7
      // 0b7: goto 0c4
      // 0ba: ldc2_w 1669611969278674788
      // 0bd: lload 0
      // 0be: invokedynamic j (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_48EEDA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: athrow
      // 0c4: bipush 4
      // 0c5: bipush 5
      // 0c6: ixor
      // 0c7: dup
      // 0c8: dup
      // 0c9: pop2
      // 0ca: goto 0db
      // 0cd: ldc2_w 1669611969278674788
      // 0d0: lload 0
      // 0d1: invokedynamic j (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_48EEDA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: athrow
      // 0d7: bipush 0
      // 0d8: bipush 1
      // 0d9: dup
      // 0da: pop2
      // 0db: ldc2_w 1671111989201500544
      // 0de: lload 0
      // 0df: invokedynamic ÿ (Ljava/lang/Object;ZJJ)Ljava/lang/StringBuilder; bsm=org/rusherhack/client/impl/C_48EEDA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e4: pop
      // 0e5: aload 4
      // 0e7: ldc2_w 1668990254197797294
      // 0ea: lload 0
      // 0eb: invokedynamic ÿ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_48EEDA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f0: aload 2
      // 0f1: ifnull 18b
      // 0f4: ifeq 15b
      // 0f7: goto 104
      // 0fa: ldc2_w 1669611969278674788
      // 0fd: lload 0
      // 0fe: invokedynamic j (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_48EEDA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 103: athrow
      // 104: aload 3
      // 105: sipush 15128
      // 108: ldc2_w 7189752541053883240
      // 10b: lload 0
      // 10c: lxor
      // 10d: invokedynamic x (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_48EEDA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 112: ldc2_w 1669673070335707336
      // 115: lload 0
      // 116: invokedynamic j (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_48EEDA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b: ldc2_w 1671460271096048363
      // 11e: lload 0
      // 11f: invokedynamic ÿ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=org/rusherhack/client/impl/C_48EEDA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 124: aload 4
      // 126: ldc2_w 1670301322310848982
      // 129: lload 0
      // 12a: invokedynamic ÿ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_48EEDA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12f: checkcast baritone/api/pathing/calc/IPath
      // 132: ldc2_w 1669116699002755533
      // 135: lload 0
      // 136: invokedynamic ÿ (Ljava/lang/Object;JJ)Lbaritone/api/utils/BetterBlockPos; bsm=org/rusherhack/client/impl/C_48EEDA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13b: ldc2_w 1671605520230814627
      // 13e: lload 0
      // 13f: invokedynamic ÿ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_48EEDA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 144: ldc2_w 1671460271096048363
      // 147: lload 0
      // 148: invokedynamic ÿ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=org/rusherhack/client/impl/C_48EEDA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14d: pop
      // 14e: goto 15b
      // 151: ldc2_w 1669611969278674788
      // 154: lload 0
      // 155: invokedynamic j (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_48EEDA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15a: athrow
      // 15b: ldc2_w 1670671329627108691
      // 15e: lload 0
      // 15f: invokedynamic j (JJ)Lbaritone/api/IBaritoneProvider; bsm=org/rusherhack/client/impl/C_48EEDA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 164: ldc2_w 1669745134129394723
      // 167: lload 0
      // 168: invokedynamic ÿ (Ljava/lang/Object;JJ)Lbaritone/api/IBaritone; bsm=org/rusherhack/client/impl/C_48EEDA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16d: ldc2_w 1670131072274655673
      // 170: lload 0
      // 171: invokedynamic ÿ (Ljava/lang/Object;JJ)Lbaritone/api/pathing/calc/IPathingControlManager; bsm=org/rusherhack/client/impl/C_48EEDA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 176: ldc2_w 1670208978806751407
      // 179: lload 0
      // 17a: invokedynamic ÿ (Ljava/lang/Object;JJ)Ljava/util/Optional; bsm=org/rusherhack/client/impl/C_48EEDA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17f: dup
      // 180: astore 4
      // 182: ldc2_w 1668990254197797294
      // 185: lload 0
      // 186: invokedynamic ÿ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_48EEDA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18b: ifeq 1dc
      // 18e: aload 3
      // 18f: sipush 30945
      // 192: ldc2_w 709255237776494739
      // 195: lload 0
      // 196: lxor
      // 197: invokedynamic x (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_48EEDA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19c: ldc2_w 1671234948672377485
      // 19f: lload 0
      // 1a0: invokedynamic j (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_48EEDA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a5: ldc2_w 1671460271096048363
      // 1a8: lload 0
      // 1a9: invokedynamic ÿ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=org/rusherhack/client/impl/C_48EEDA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ae: aload 4
      // 1b0: ldc2_w 1670301322310848982
      // 1b3: lload 0
      // 1b4: invokedynamic ÿ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_48EEDA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b9: checkcast baritone/api/process/IBaritoneProcess
      // 1bc: ldc2_w 1668743220691245314
      // 1bf: lload 0
      // 1c0: invokedynamic ÿ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_48EEDA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c5: ldc2_w 1671460271096048363
      // 1c8: lload 0
      // 1c9: invokedynamic ÿ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=org/rusherhack/client/impl/C_48EEDA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ce: pop
      // 1cf: goto 1dc
      // 1d2: ldc2_w 1669611969278674788
      // 1d5: lload 0
      // 1d6: invokedynamic j (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_48EEDA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1db: athrow
      // 1dc: aload 3
      // 1dd: ldc2_w 1669894161169185934
      // 1e0: lload 0
      // 1e1: invokedynamic ÿ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_48EEDA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e6: aload 2
      // 1e7: ifnonnull 21b
      // 1ea: ldc2_w 1670733907765547821
      // 1ed: lload 0
      // 1ee: invokedynamic j (JJ)Z bsm=org/rusherhack/client/impl/C_48EEDA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f3: ifeq 211
      // 1f6: goto 203
      // 1f9: ldc2_w 1669611969278674788
      // 1fc: lload 0
      // 1fd: invokedynamic j (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_48EEDA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 202: athrow
      // 203: bipush 0
      // 204: goto 212
      // 207: ldc2_w 1669611969278674788
      // 20a: lload 0
      // 20b: invokedynamic j (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_48EEDA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 210: athrow
      // 211: bipush 1
      // 212: ldc2_w 1670411358235264776
      // 215: lload 0
      // 216: invokedynamic j (ZJJ)V bsm=org/rusherhack/client/impl/C_48EEDA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21b: areturn
   }

   @Override
   public void χ(class_2338 var1) {
      long var2 = a ^ 21974720491677L;
      GoalBlock var4 = new GoalBlock(var1);
      b<"ÿ">(b<"ÿ">(b<"ÿ">(b<"j">(-2338086122220831247L, var2), -2337867468952568703L, var2), -2338299585370080130L, var2), var4, -2339005837132581094L, var2);
   }

   public C_48EEDA() {
      long var1 = a ^ 26568942040932L;
      super();
      b<"ÿ">(
         b<"ÿ">(b<"ÿ">(b<"j">(6373852247347116552L, var1), 6374619022760180600L, var1), 6374402430350436066L, var1), new C_E17BD9(), 6374260335684839260L, var1
      );
   }

   @Subscribe
   private void Ѝ(EventUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_48EEDA.a J
      // 03: ldc2_w 70405797802262
      // 06: lxor
      // 07: lstore 2
      // 08: aload 0
      // 09: aload 1
      // 0a: astore 0
      // 0b: astore 1
      // 0c: ldc2_w 2169249340534632210
      // 0f: lload 2
      // 10: invokedynamic j (JJ)[Lorg/rusherhack/core/setting/Setting; bsm=org/rusherhack/client/impl/C_48EEDA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15: new org/rusherhack/client/api/events/internal/EventBaritoneControl
      // 18: dup
      // 19: invokespecial org/rusherhack/client/api/events/internal/EventBaritoneControl.<init> ()V
      // 1c: astore 0
      // 1d: astore 4
      // 1f: ldc2_w 2163510314810595698
      // 22: lload 2
      // 23: invokedynamic þ (JJ)Lorg/rusherhack/core/event/EventBus; bsm=org/rusherhack/client/impl/C_48EEDA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: aload 0
      // 29: ldc2_w 2162327070649055511
      // 2c: lload 2
      // 2d: invokedynamic ÿ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_48EEDA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: aload 0
      // 33: dup
      // 34: ldc2_w 2168890486340097004
      // 37: lload 2
      // 38: invokedynamic ÿ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_48EEDA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: ldc2_w 2169334862379360323
      // 40: lload 2
      // 41: invokedynamic À (ZJJ)V bsm=org/rusherhack/client/impl/C_48EEDA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46: ldc2_w 2168890486340097004
      // 49: lload 2
      // 4a: invokedynamic ÿ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_48EEDA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: aload 4
      // 51: ifnull 77
      // 54: ifeq 80
      // 57: goto 64
      // 5a: ldc2_w 2162551903131176525
      // 5d: lload 2
      // 5e: invokedynamic j (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_48EEDA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63: athrow
      // 64: bipush 3
      // 65: bipush 1
      // 66: ishr
      // 67: dup
      // 68: dup
      // 69: pop2
      // 6a: goto 77
      // 6d: ldc2_w 2162551903131176525
      // 70: lload 2
      // 71: invokedynamic j (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_48EEDA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 76: athrow
      // 77: ldc2_w 2169334862379360323
      // 7a: lload 2
      // 7b: invokedynamic À (ZJJ)V bsm=org/rusherhack/client/impl/C_48EEDA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 80: return
   }

   @Override
   public void ӿ(String var1) {
      long var2 = a ^ 95256180553847L;
      b<"ÿ">(b<"ÿ">(b<"ÿ">(b<"j">(-7536995726314375909L, var2), -7537762770209033109L, var2), -7531390662059380903L, var2), var1, -7532011856736341134L, var2);
   }

   @Override
   public boolean ʦ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_48EEDA.a J
      // 003: ldc2_w 139583238408452
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w -1871098088046209280
      // 00b: lload 1
      // 00c: invokedynamic j (JJ)[Lorg/rusherhack/core/setting/Setting; bsm=org/rusherhack/client/impl/C_48EEDA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 3
      // 012: aload 0
      // 013: astore 4
      // 015: ldc2_w -1867834959616637848
      // 018: lload 1
      // 019: invokedynamic j (JJ)Lbaritone/api/IBaritoneProvider; bsm=org/rusherhack/client/impl/C_48EEDA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01e: ldc2_w -1866930185260186344
      // 021: lload 1
      // 022: invokedynamic ÿ (Ljava/lang/Object;JJ)Lbaritone/api/IBaritone; bsm=org/rusherhack/client/impl/C_48EEDA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 027: aload 3
      // 028: ifnull 070
      // 02b: ldc2_w -1867951022294981961
      // 02e: lload 1
      // 02f: invokedynamic ÿ (Ljava/lang/Object;JJ)Lbaritone/api/behavior/IPathingBehavior; bsm=org/rusherhack/client/impl/C_48EEDA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 034: ldc2_w -1868431613771001666
      // 037: lload 1
      // 038: invokedynamic ÿ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_48EEDA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03d: ifeq 05e
      // 040: goto 04d
      // 043: ldc2_w -1868761279662098849
      // 046: lload 1
      // 047: invokedynamic j (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_48EEDA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04c: athrow
      // 04d: bipush 2
      // 04e: bipush 3
      // 04f: ixor
      // 050: dup
      // 051: dup
      // 052: pop2
      // 053: ireturn
      // 054: ldc2_w -1868761279662098849
      // 057: lload 1
      // 058: invokedynamic j (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_48EEDA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d: athrow
      // 05e: ldc2_w -1867834959616637848
      // 061: lload 1
      // 062: invokedynamic j (JJ)Lbaritone/api/IBaritoneProvider; bsm=org/rusherhack/client/impl/C_48EEDA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 067: ldc2_w -1866930185260186344
      // 06a: lload 1
      // 06b: invokedynamic ÿ (Ljava/lang/Object;JJ)Lbaritone/api/IBaritone; bsm=org/rusherhack/client/impl/C_48EEDA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 070: ldc2_w -1867291914816907134
      // 073: lload 1
      // 074: invokedynamic ÿ (Ljava/lang/Object;JJ)Lbaritone/api/pathing/calc/IPathingControlManager; bsm=org/rusherhack/client/impl/C_48EEDA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: ldc2_w -1867108670188998252
      // 07c: lload 1
      // 07d: invokedynamic ÿ (Ljava/lang/Object;JJ)Ljava/util/Optional; bsm=org/rusherhack/client/impl/C_48EEDA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: dup
      // 083: astore 0
      // 084: aload 3
      // 085: ifnull 0bc
      // 088: ldc2_w -1870767173297968261
      // 08b: lload 1
      // 08c: invokedynamic ÿ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_48EEDA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 091: ifeq 0b2
      // 094: goto 0a1
      // 097: ldc2_w -1868761279662098849
      // 09a: lload 1
      // 09b: invokedynamic j (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_48EEDA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a0: athrow
      // 0a1: bipush 3
      // 0a2: bipush 4
      // 0a3: iand
      // 0a4: bipush 1
      // 0a5: dup
      // 0a6: pop2
      // 0a7: ireturn
      // 0a8: ldc2_w -1868761279662098849
      // 0ab: lload 1
      // 0ac: invokedynamic j (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_48EEDA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1: athrow
      // 0b2: aload 0
      // 0b3: ldc2_w -1867464927630794515
      // 0b6: lload 1
      // 0b7: invokedynamic ÿ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_48EEDA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc: checkcast baritone/api/process/IBaritoneProcess
      // 0bf: dup
      // 0c0: astore 0
      // 0c1: instanceof baritone/api/process/ICustomGoalProcess
      // 0c4: aload 3
      // 0c5: ifnull 149
      // 0c8: ifeq 117
      // 0cb: goto 0d8
      // 0ce: ldc2_w -1868761279662098849
      // 0d1: lload 1
      // 0d2: invokedynamic j (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_48EEDA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d7: athrow
      // 0d8: aload 0
      // 0d9: checkcast baritone/api/process/ICustomGoalProcess
      // 0dc: aload 3
      // 0dd: ifnull 118
      // 0e0: goto 0ed
      // 0e3: ldc2_w -1868761279662098849
      // 0e6: lload 1
      // 0e7: invokedynamic j (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_48EEDA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: athrow
      // 0ed: ldc2_w -1868163448714932793
      // 0f0: lload 1
      // 0f1: invokedynamic ÿ (Ljava/lang/Object;JJ)Lbaritone/api/pathing/goals/Goal; bsm=org/rusherhack/client/impl/C_48EEDA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f6: ifnull 117
      // 0f9: goto 106
      // 0fc: ldc2_w -1868761279662098849
      // 0ff: lload 1
      // 100: invokedynamic j (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_48EEDA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: athrow
      // 106: bipush 3
      // 107: bipush 2
      // 108: ishr
      // 109: bipush 1
      // 10a: dup
      // 10b: pop2
      // 10c: ireturn
      // 10d: ldc2_w -1868761279662098849
      // 110: lload 1
      // 111: invokedynamic j (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_48EEDA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 116: athrow
      // 117: aload 0
      // 118: ldc2_w -1867896914125494215
      // 11b: lload 1
      // 11c: invokedynamic ÿ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_48EEDA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 121: ldc2_w -1867064626542750835
      // 124: lload 1
      // 125: invokedynamic ÿ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_48EEDA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12a: sipush 16009
      // 12d: ldc2_w 8561183111890102209
      // 130: lload 1
      // 131: lxor
      // 132: invokedynamic x (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_48EEDA.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 137: ldc2_w -1868806418518132237
      // 13a: lload 1
      // 13b: invokedynamic j (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_48EEDA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 140: ldc2_w -1871160706478579457
      // 143: lload 1
      // 144: invokedynamic ÿ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_48EEDA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 149: aload 3
      // 14a: ifnull 178
      // 14d: ifeq 16e
      // 150: goto 15d
      // 153: ldc2_w -1868761279662098849
      // 156: lload 1
      // 157: invokedynamic j (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_48EEDA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15c: athrow
      // 15d: bipush 3
      // 15e: bipush 4
      // 15f: iand
      // 160: bipush 1
      // 161: dup
      // 162: pop2
      // 163: ireturn
      // 164: ldc2_w -1868761279662098849
      // 167: lload 1
      // 168: invokedynamic j (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_48EEDA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16d: athrow
      // 16e: aload 0
      // 16f: ldc2_w -1870353032756957911
      // 172: lload 1
      // 173: invokedynamic ÿ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_48EEDA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 178: ireturn
   }

   static {
      a();
      long var0 = a ^ 70907827595514L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[4];
      int var7 = 0;
      String var6 = "Ìà£B}l\u0085ìÈ\u008eó\u0098.\u008bq³\u0083_9âïH\u0083²úÆÙË:\u0002\u0019° O\u0006y\n¾d]Ð:¡À\u009d/ù\u009f*aâ\"s|¥8Üøt¨\u0019`ó2`";
      int var8 = "Ìà£B}l\u0085ìÈ\u008eó\u0098.\u008bq³\u0083_9âïH\u0083²úÆÙË:\u0002\u0019° O\u0006y\n¾d]Ð:¡À\u009d/ù\u009f*aâ\"s|¥8Üøt¨\u0019`ó2`".length();
      char var5 = ' ';
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var6.substring(++var12, var12 + var5);
         byte var10001 = -1;

         while (true) {
            byte[] var10 = var2.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = a(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var19;
                  if ((var12 += var5) >= var8) {
                     b = var9;
                     c = new String[4];
                     return;
                  }

                  var5 = var6.charAt(var12);
                  break;
               default:
                  var9[var7++] = var19;
                  if ((var12 += var5) < var8) {
                     var5 = var6.charAt(var12);
                     continue label27;
                  }

                  var6 = "à\u008d%\u009eÖÎocÌ\nZ\u0085ÔsÚ· g^°°hÉ]Qnºÿ\u0088VÜo¢¹\u009b@2Cª\u009c\u0085GbüQç{>`";
                  var8 = "à\u008d%\u009eÖÎocÌ\nZ\u0085ÔsÚ· g^°°hÉ]Qnºÿ\u0088VÜo¢¹\u009b@2Cª\u009c\u0085GbüQç{>`".length();
                  var5 = 16;
                  var12 = -1;
            }

            var13 = var6.substring(++var12, var12 + var5);
            var10001 = 0;
         }
      }
   }

   private static class_151 a(class_151 var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 16211;
      if (c[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])d.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               d.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/C_48EEDA", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/C_48EEDA" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (f[var4] != null) {
         return var4;
      } else {
         Object var5 = e[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 31;
               case 1 -> 1;
               case 2 -> 37;
               case 3 -> 39;
               case 4 -> 46;
               case 5 -> 18;
               case 6 -> 34;
               case 7 -> 54;
               case 8 -> 38;
               case 9 -> 50;
               case 10 -> 9;
               case 11 -> 26;
               case 12 -> 19;
               case 13 -> 49;
               case 14 -> 47;
               case 15 -> 17;
               case 16 -> 0;
               case 17 -> 53;
               case 18 -> 15;
               case 19 -> 7;
               case 20 -> 5;
               case 21 -> 29;
               case 22 -> 4;
               case 23 -> 28;
               case 24 -> 8;
               case 25 -> 45;
               case 26 -> 43;
               case 27 -> 56;
               case 28 -> 2;
               case 29 -> 44;
               case 30 -> 63;
               case 31 -> 30;
               case 32 -> 33;
               case 33 -> 16;
               case 34 -> 22;
               case 35 -> 60;
               case 36 -> 62;
               case 37 -> 61;
               case 38 -> 36;
               case 39 -> 25;
               case 40 -> 27;
               case 41 -> 32;
               case 42 -> 58;
               case 43 -> 40;
               case 44 -> 51;
               case 45 -> 23;
               case 46 -> 52;
               case 47 -> 57;
               case 48 -> 11;
               case 49 -> 55;
               case 50 -> 24;
               case 51 -> 14;
               case 52 -> 35;
               case 53 -> 21;
               case 54 -> 42;
               case 55 -> 41;
               case 56 -> 3;
               case 57 -> 20;
               case 58 -> 10;
               case 59 -> 12;
               case 60 -> 13;
               case 61 -> 6;
               case 62 -> 48;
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

            f[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      e[0] = "+>y*H\u0016':%\"L\u0010g\u001dj1U\r&1n\u0002l0";
      e[1] = "\u0012Qnt\r+\u001eU2|\t-^y^|\u000b-\u0004_rx)6\u001fFuy\u001c6";
      e[2] = "X.y\u00180}T*%\u00104{\u0014\u0006I\u00106{N e\u0014";
      e[3] = "nIz<LfrSx`VrbP3qQad\u0015nwJghUz<mvuOt|Y";
      e[4] = boolean.class;
      f[4] = "java/lang/Boolean";
      e[5] = "7T=\u0016'P+N?J=D;Mt[9L=H.\u0016<H(Jtѵ";
      e[6] = "\u001a\u0019s/\u0011&\u001a\u0019ds\u001d)\u0000Rdm\u001d<\u0007#64M";
      e[7] = "P_\u0002\u000f\u0004)\\[^\u0007\u0000/\u001cN\u0002\t\u0013#AM^/33AJ\u001f\u000b7)SR \u0014\u001f%WM\u0003";
      e[8] = "@XE=0\u000eL\\\u001954\b\fIV ,\bL^\u00193+\u0000NJ\u0019\u0013+\u0000N";
      e[9] = void.class;
      f[9] = "java/lang/Void";
      e[10] = ":v?\u001e(Q&l=B2E6ovS6M0j,\u001e3I%hvϵ";
      e[11] = "G\t\f\rSFn0\u0010\u0017Q\u001at$\u0000\u0014\u001a\u000bs7\u0006QG\rh1\n\u0011SFO \u0017\u000b]\u0006{~";
      e[12] = "R5`&DV{\f|<F\na\u0018l?\r\u001bf\u000bjzP\u001d}\rf:DVZ\u001c{ J\u0016nB";
      e[13] = "E\u0017D;VuI\u0013\u00183Rs\t%S&VsI\u0011Evq\u007fS\u0002_<E";
      e[14] = "I\u0010L*x!B\u001f]e\u0019/I\u0014Y?";
      e[15] = "37&VX\u0006?3z^\\\u0000\u007f\u00051KX\u0000?1'";
      e[16] = "$\u0003T?j7/\fEp\u00064!\u000eG?*";
      e[17] = "#\bV6J0/\f\n>N6o\u000bA7_)(\u0006Vqw\u000f \u001dL6P8\u0003\fL>H6.\u001b";
      e[18] = "\r\u0012wyH;\u0011\bu%R/\u0001\u000b>4V'\u0007\u000edy[>\u000bNe#S\"\u0011N\u007f5P+\u0001\u0014cyj\"\u0003\u0019u%s \u0012\u0015d";
      e[19] = "7S0\u001b>\u001e<\\!TC\u0006/[(\u001d";
      e[20] = "T\u000fFY-\u001aX\u000b\u001aQ)\u001c\u0018\u001eUD1\u001cX\t\u001aS8\u0019U@}`8\u0001^\u0007ZW\u001a\u001aX\u001aF_58W\u0000UW<\u0007";
      e[21] = "0\u0005W\u001e\u0012v<\u0001\u000b\u0016\u0016p|\u0014W\u0018\u0005|!\u0017\u000b>$x \rQ\u0018\b|\u0002\u0016J\u0014\u0003j!";
      e[22] = "Q\u0016@j\n\fO\u001eZ%k\tO\u001eYeE\u0015";
      e[23] = "x(E\u0010~Js'T_\u0013Ns;`\u0014!Sw'P\u0014";
      e[24] = "@lk\u001f\u0018j\\viC\u0002~Lu\"R\u0005mJ0iG\u000fq[0IG\u000fq[\\yB";
      e[25] = "OW_=(aSM]a2uCN\u0016p5fE\u000b]e?zT\u000bLj*q\u000e`Nv4`";
      e[26] = "#F}\u000f8}?\\\u007fS\"i/_4B&a)Zn\u000f#e<X4ś";
      e[27] = "=4\u0019\u0014nl!.\u001bHtx1-PYsk7h\u001bLyw&h\nCl||\u0003\b_rm\u0011'\u0010Yyu>'\u001cVy";
      e[28] = "\t\u0001]-#\u001f\u0015\u001b_q9\u000b\u0005\u0018\u0014`=\u0003\u0003\u001dN-Ў";
      e[29] = "2(or7d9'~=J|* wt[}1%}vk";
      e[30] = "Y'2T?dU#n\\;b\u00156!I#bU!n^*gXh\tm*\u007fS";
      e[31] = "(h\u001d6\u0015~$lA>\u0011xd|\u001b6\rbdK\n+\u0015t8K\u00030\u0002z\u001af\u001c";
      e[32] = "@\u0001P\u0011f7\\\u001bRM|#L\u0018\u0019\\{0J]BK}.\\]cVy']";
      e[33] = "%y\u0005\u0006^\u0002)}Y\u000eZ\u0004i{\u0018\u0002G\f)|Y\u0002K\u0003&\u007f\u0012\u001d\u0004$\u0004w\u001a\u0002K\u0003#U\u0016\u0001K\n\"j";
      e[34] = "\u000f\u0000#1p2\u0000\t#(Aj\u001f2)4!j\u0002\u0005@s-g\u0007\u000b&vp0\u0004j";
      e[35] = "\u0017M Y\u0006\u0002\u0012R(\u00196\u001a\u0005W>\f[,\u0017H .P,\u0017P.\u00136B\u0018GrWV\t@\u0011~";
      e[36] = "\u001b\u0004\u001a*D?\u0006\u0001\u0015JL5\u0005\"H6_9\u001f\u0016^JJ9\u001aI\u0015;O&\u0012\t%";
      e[37] = "\"=\u001eu?15.\tv\u0007-*9\u0010\u000eg;$(Wm>;-,l0k,|z\u0006?\u007fm+B";
      e[38] = "GCITnY\u0006QI\u000b\u0001N|\u0000D\u000ebV\u0006\u0005BVo'@Z\u001fPp]E\\G]\u0001";
      e[39] = "D,ExA=\u0012>\u0015$9x/<Po\\8J,I`GTC(XzU1S1Wa9";
      e[40] = "c\u0011!!m\u001e!\u0012+#\u0017\u001b3\u0003\rx~\u0004\u0017\u0019.G~\u001c>\u007f\u007fcn\u0005!\u0004\"bf\u001a^A.f&X4N:'q`";
      e[41] = "\u0017zTWSc\u0012e\\\u0017c{\u0005`J\u0002\u000eM\u0017\u007fT \u0005V\u0017e^gRt\u0015*\t\u0007\u0019,C&";
      e[42] = "Hhz`\u0016F\u0017-ves\u001bG.gm\u001a\u0006`<zds\u001b^%ze\u0016\u000bG*a\t";
      e[43] = "c\u0013N{\u000f:\"\u0015Y{nl7\b{{\u0012c;\u0012LX\u0003c3\nBu\u0014\u00031\u001e@k_:>\u0017@rn";
      e[44] = "\u00022\u00015\u0014\u0018[<\u000f&hЖ<s\u001d9UKQs\u00117\tt\u0002/\u0006gP\u001e\r;G0h";
      e[45] = "+E\u001bOvr=\u0017X\u001bMm>v\u001f\u001c6a#ReJ!`&O\u0003O|7%.";
      e[46] = "jru;hW(q\u007f9\u0012F:`Yb{MW!j|wV,|kth)";
      e[47] = "\u0003@fn \n\u0006Wp.\u001f\u000e\nWF2d\u001dgN0?c\u0013\tQd%ea";
      e[48] = "c\u001dq\r[9uO2Y`(`\n\u000fZ\f?}\u001a3N\u0019}pv";
      e[49] = "^^o\u0000[\u001e\u001dJ~\t`ƞd\u001cr\f\u0003\u001b\u0002\u0019/[\u0000zZKgQX\u0010U_&\u0006`";
      e[50] = "\"Kx\u0000z{cMo\u0000\u001b-vP^\u0014`>|IZ\u000er&CVr\u0002v9`,(\u0007x|aRj\u0004r~\u001b";
      e[51] = "pp.]\u0014{ag{\tzkqos\u001f\u0006|fXh\u0003\u0011|g{\u0012\nGtue#U\u0002xp\u0000,\b\u0003 $j#\u001cBw\u001c";
      e[52] = "04\n\u0001\u0006#9<H\u000boԜR=\u000b\u0012\u0014b6*\u0018\u0005\u0017";
      e[53] = "\u00168\u000brj]\u000b=\u0004\u0012bW\b\u001dNus[\u0018(N\u0012tPD>\bb`B\u000bE";
      e[54] = "W\u000b\u001f(f0\u0014\u001f\u000e!]ՕmI\u0002$>5\u000bL_s=T";
      e[55] = "mA\u001f6P\u0016&\u0019I:n\b5C\tjn\u001f0_\u0004kR\u000b%\u001d\t";
      e[56] = "%DiN\u0007\u00161V&5T\u000b v#T^\u000f&_\u0013\\A\u0007 I?X;_;C0T\u0002\u001e=T05";
      e[57] = "*]\u0001i6[%T\u0001p\u0007\r,K:y{\u0002AY\tn9Y?O[-mb";
      e[58] = "\u0012w5V2|\u0015&%OHa\u0016\u0010'^){\u001eK7\\8x\u001d.'E7cq";
      e[59] = "4(>]K?w</Tp\u0380\u000ej#Q\u0013:ho~\u0006\u0010[";
      e[60] = "Y\f\u001aO\u0014DT_X\u0006wPZYX\u00120@3\u0006I\u0013\u0014OU\u0003\u0014D\u0017.Y\f\u001aO\u0014DT_X\u0006w";
      e[61] = "~s\u001a\u000e,R?u\r\u000eM\u0004*h/\u000e1\u000b&r\u0018,*\r;n\u0010\u0003\b\u0002!}\u0018\n7k+dK^#\u0001:s\u001e\nM";
      e[62] = "\u000bP,jV6\u001bI#q:/\u0000l;pW),A'b:?\u001fX9c_/\u0006W\"\u000f";
      e[63] = "q(]S|\u001a`?\b\u0007\u0012\u0015z#\u001d0\u007f\u001bp>\u001d+t;z>\u001d\u0010u\u0014\u001d6\n\u0014,Kc XWxp";
      e[64] = "0\u0013\u0014/\u0000)7B\u00046z!+W\u0017;\u0016H?W\n8\u0016-/N\u0005#z+oA\b'\u001b,>Q\u0011]";
      e[65] = "3.+M\u0001Yn\u007f!Ch͛R(-@\u000bE4-p\u0017\b";
      e[66] = "R\u0015r>\u001b?MAh8i-Ptn8\b7X/~:\u00194[Jn#\u0016/7";
      e[67] = "omA\r6;y?\u0002Y\r$zKZKq4\u0001=S_n$g8\u000e\bmE";
      e[68] = ".\u000fHj`0>\u0016Gq\f>%\u0011Dfm39wW71:8\u0006Vlo9BLTco4$I\t4lU";
      e[69] = "\u000b\u000eguQJJ\bpu0\u001c_\u0015A{U\u0016[\u000ffYY\u0015[\u0006gf0\u0015YUjxT\u001cH\u0018u\u001c";
      e[70] = ")$'v\u001b\u0002,;/6+\u001a;>9#F(<(<F\u001a\u0015+tz&QM}x";
      e[71] = "\fT\u007f\u0012+rUZq\u0001Wȹ2\u0015c\u001ej!_\u0015o\u00106\u001e";
      e[72] = "65c`am>'e*\u001a7,\u0000`wq;3/d}\u001am;'jp|hfpi\u0011";
      e[73] = "\u001c\u001bA\u0002b\u0010C^M\u0007\u0007@\toO\u0017f_\u001f&\u001f\u0007kB\u0013@\u001aZ<Ar";
      e[74] = "\u001c$m\u000eD\u0014\u00155 \u0011 \u001d\n\":\u0013\\\u001dz#)\u001eE\u001c\u001f30\u0011^pA#=\rA\u0016D~j\u000e ";
      e[75] = "y'\u0003]!q~v\u0013D[ybc\u0000I7\u0010!w\u0001L:v$*VO[s&u\u001fU:twe\u0006/";
      e[76] = "6#SR1,3<[\u0012\u00014$9M\u0007l\u0010/>]\u0018g4;\u000bM\u001ef\u00018%Tb0;4s\u000e\u0002{cb\u007f";
      e[77] = "*eB\u001c#\u0002u$L\u0019DTOu\u0004P!\u0014*e\u001d_:x#a\fE(\u001d3x\u0003^D";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4]);
            e[var4] = var5;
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = f[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               e[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     e[var4] = var13;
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
               var12 = b(1054305727612806L, 0L);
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = f[var4];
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
               e[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(1054305727612806L, 0L);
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
                     e[var4] = var19;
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
               var23 = b(1054305727612806L, 0L);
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
         if (var8 != 223 && var8 != 'A' && var8 != 254 && var8 != 192) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 255) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'j') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 223) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'A') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 254) {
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

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_48EEDA" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
