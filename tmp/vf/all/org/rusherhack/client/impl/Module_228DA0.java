package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.api.events.client.chat.EventChatMessage;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.ChatUtils;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.local.LocalAccess;

public final class Module_228DA0 extends ToggleableModule {
   private final String[] Ԛ;
   private final String[] Ԧ;
   private final String[] ɀ;
   private final String[] ǆ;
   private final String[] ѭ;
   private final String[] ԛ;
   private final String[] Ъ;
   private final String[] Ѡ;
   private final String[] C;
   private final String[] Ÿ;
   private final String[] ĺ;
   private final EnumSetting<Enum_792E51> ƕ;
   private final String[] ϻ;
   private final String[] Җ;
   private final String[] Ԅ;
   private final String[] Ő;
   private final String[] Ο;
   private final String[] Л;
   private final String[] ή;
   private final String[] ɠ;
   private final String[] Լ;
   private final String[] Ԇ;
   private final String[] m;
   private final String[] Ǟ;
   private final String[] ȏ;
   private final String[] ϸ;
   private final String[] ε;
   private final String[] Ž;
   private final String[] œ;
   private final String[] ո;
   private final String[] Ή;
   private final String[] Ĺ;
   private final String[] ԥ;
   private final String[] Į;
   private final String[] У;
   private final String[] ț;
   private final String[] ˁ;
   private final String[] Ε;
   private final String[] պ;
   private static final long a = C_D10D50.a(7945819067823271801L, -4887203187632316138L, MethodHandles.lookup().lookupClass()).a(66518763273894L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map i;
   private static final Object[] j = new Object[150];
   private static final String[] k = new String[150];

   private String ǟ(String var1) {
      long var2 = a ^ 69504009968864L;
      long var10000 = 7669124195000732323L;
      String var4 = Module_A8CD24.i();

      try {
         int var21 = 5 >> 2;
         int var10004 = 5 >> 2;
         short var10003 = 8925;
         long var27 = 2834402775470719457L ^ var2;
         long var28 = 7661990770951955421L;
         long var29 = 7661228537244727543L;
         MessageDigest var24 = MessageDigest.getInstance("MD5");
         long var10005 = 7662493206917582597L;
         BigInteger var11 = new BigInteger(var21, e<"Ð">(var24, var1.getBytes(), 7667418727966401975L, var2));
         int var16 = d<"j">(27568, 248231116534155785L ^ var2);
         boolean var25 = true;
         long var22 = 7668110869179752383L;
         String var8;
         String var12 = var8 = var11.toString(var16);

         while (true) {
            long var17 = 7668706128037258264L;
            int var13 = var12.length();
            var16 = d<"j">(24151, 6672172933073649581L ^ var2);
            var25 = true;
            if (var13 < var16) {
               long var19 = 7666212246105618764L;
               long var23 = 7666588410627690467L;
               var12 = var8 = "0".concat(var8);

               try {
                  if (var4 == null) {
                     continue;
                  }
                  break;
               } catch (Throwable var6) {
                  long var20 = 7662643383687539414L;
                  throw a(var6);
               }
            }

            var12 = var8;
            break;
         }

         return var12;
      } catch (Throwable var7) {
         long var10001 = 7668022362503205867L;
         String var9 = var7.getMessage();
         short var14 = 19435;
         long var10002 = 6856930002872871132L ^ var2;
         String var10 = "Failed to convert text to MD5 -> { " + var9;
         var10001 = 7661511589688999249L;
         ChatUtils.print(var10);
         return var1;
      }
   }

   @Subscribe
   private void н(EventChatMessage param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 0000: getstatic org/rusherhack/client/impl/Module_228DA0.a J
      // 0003: ldc2_w 120152519944694
      // 0006: lxor
      // 0007: lstore 2
      // 0008: ldc2_w 6879355783730528181
      // 000b: lload 2
      // 000c: pop2
      // 000d: pop2
      // 000e: invokestatic org/rusherhack/client/impl/Module_A8CD24.i ()Ljava/lang/String;
      // 0011: astore 4
      // 0013: aload 0
      // 0014: astore 5
      // 0016: aload 1
      // 0017: dup
      // 0018: ldc2_w 6863616461273297180
      // 001b: lload 2
      // 001c: pop2
      // 001d: pop2
      // 001e: invokevirtual org/rusherhack/client/api/events/client/chat/EventChatMessage.getMessage ()Ljava/lang/String;
      // 0021: astore 8
      // 0023: ldc2_w 6863616461273297180
      // 0026: lload 2
      // 0027: pop2
      // 0028: pop2
      // 0029: invokevirtual org/rusherhack/client/api/events/client/chat/EventChatMessage.getMessage ()Ljava/lang/String;
      // 002c: ldc2_w 6880136622981547164
      // 002f: lload 2
      // 0030: pop2
      // 0031: pop2
      // 0032: getstatic org/rusherhack/client/џ.π Lorg/rusherhack/client/џ;
      // 0035: ldc2_w 6877819640948014659
      // 0038: lload 2
      // 0039: invokedynamic Ð (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_6C712C; bsm=org/rusherhack/client/impl/Module_228DA0.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 003e: ldc2_w 6877487653758203901
      // 0041: lload 2
      // 0042: pop2
      // 0043: pop2
      // 0044: invokevirtual org/rusherhack/client/impl/C_6C712C.getPrefix ()Ljava/lang/String;
      // 0047: ldc2_w 6880183986801672892
      // 004a: lload 2
      // 004b: pop2
      // 004c: pop2
      // 004d: checkcast java/lang/String
      // 0050: invokevirtual java/lang/String.startsWith (Ljava/lang/String;)Z
      // 0053: aload 4
      // 0055: ifnonnull 0097
      // 0058: ifne 009a
      // 005b: goto 006b
      // 005e: ldc2_w 6863908038213328832
      // 0061: lload 2
      // 0062: pop2
      // 0063: pop2
      // 0064: checkcast java/lang/Throwable
      // 0067: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 006a: athrow
      // 006b: aload 8
      // 006d: ldc "\u0005"
      // 006f: ldc2_w 6864205407837984459
      // 0072: lload 2
      // 0073: pop2
      // 0074: pop2
      // 0075: checkcast java/lang/String
      // 0078: pop
      // 0079: ldc "#"
      // 007b: ldc2_w 6880183986801672892
      // 007e: lload 2
      // 007f: pop2
      // 0080: pop2
      // 0081: checkcast java/lang/String
      // 0084: invokevirtual java/lang/String.startsWith (Ljava/lang/String;)Z
      // 0087: goto 0097
      // 008a: ldc2_w 6863908038213328832
      // 008d: lload 2
      // 008e: pop2
      // 008f: pop2
      // 0090: checkcast java/lang/Throwable
      // 0093: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0096: athrow
      // 0097: ifeq 009b
      // 009a: return
      // 009b: aload 1
      // 009c: aload 5
      // 009e: ldc2_w 6864602132556908334
      // 00a1: lload 2
      // 00a2: pop2
      // 00a3: pop2
      // 00a4: getfield org/rusherhack/client/impl/Module_228DA0.ƕ Lorg/rusherhack/core/setting/EnumSetting;
      // 00a7: ldc2_w 6877563363635318999
      // 00aa: lload 2
      // 00ab: pop2
      // 00ac: pop2
      // 00ad: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 00b0: checkcast org/rusherhack/client/impl/Enum_792E51
      // 00b3: ldc2_w 6880365242565275126
      // 00b6: lload 2
      // 00b7: pop2
      // 00b8: pop2
      // 00b9: invokevirtual java/lang/Enum.ordinal ()I
      // 00bc: tableswitch 52 0 8 75 6590 6920 7395 8621 7081 7365 10087 10124
      // 00f0: new java/lang/MatchException
      // 00f3: dup
      // 00f4: aconst_null
      // 00f5: dup
      // 00f6: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 00f9: athrow
      // 00fa: ldc2_w 6863908038213328832
      // 00fd: lload 2
      // 00fe: pop2
      // 00ff: pop2
      // 0100: checkcast java/lang/Throwable
      // 0103: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0106: athrow
      // 0107: new java/lang/StringBuilder
      // 010a: dup
      // 010b: invokespecial java/lang/StringBuilder.<init> ()V
      // 010e: astore 1
      // 010f: bipush 3
      // 0110: bipush 3
      // 0111: ixor
      // 0112: bipush 1
      // 0113: dup
      // 0114: pop2
      // 0115: dup
      // 0116: istore 7
      // 0118: aload 8
      // 011a: ldc2_w 6879880552338445870
      // 011d: lload 2
      // 011e: pop2
      // 011f: pop2
      // 0120: invokevirtual java/lang/String.toCharArray ()[C
      // 0123: arraylength
      // 0124: if_icmpge 1a6d
      // 0127: aload 8
      // 0129: aload 4
      // 012b: ifnonnull 1a77
      // 012e: goto 013e
      // 0131: ldc2_w 6863908038213328832
      // 0134: lload 2
      // 0135: pop2
      // 0136: pop2
      // 0137: checkcast java/lang/Throwable
      // 013a: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 013d: athrow
      // 013e: ldc2_w 6879880552338445870
      // 0141: lload 2
      // 0142: pop2
      // 0143: pop2
      // 0144: invokevirtual java/lang/String.toCharArray ()[C
      // 0147: iload 7
      // 0149: caload
      // 014a: dup
      // 014b: istore 6
      // 014d: aload 4
      // 014f: ifnonnull 01db
      // 0152: sipush 3497
      // 0155: ldc2_w 680316164571257197
      // 0158: lload 2
      // 0159: lxor
      // 015a: invokedynamic j (IJ)I bsm=org/rusherhack/client/impl/Module_228DA0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 015f: bipush 1
      // 0160: dup
      // 0161: pop2
      // 0162: if_icmpeq 01af
      // 0165: goto 0175
      // 0168: ldc2_w 6863908038213328832
      // 016b: lload 2
      // 016c: pop2
      // 016d: pop2
      // 016e: checkcast java/lang/Throwable
      // 0171: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0174: athrow
      // 0175: iload 6
      // 0177: sipush 7206
      // 017a: ldc2_w 1303746030607386829
      // 017d: lload 2
      // 017e: lxor
      // 017f: invokedynamic j (IJ)I bsm=org/rusherhack/client/impl/Module_228DA0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0184: bipush 1
      // 0185: dup
      // 0186: pop2
      // 0187: aload 4
      // 0189: ifnonnull 0233
      // 018c: goto 019c
      // 018f: ldc2_w 6863908038213328832
      // 0192: lload 2
      // 0193: pop2
      // 0194: pop2
      // 0195: checkcast java/lang/Throwable
      // 0198: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 019b: athrow
      // 019c: if_icmpne 01fc
      // 019f: goto 01af
      // 01a2: ldc2_w 6863908038213328832
      // 01a5: lload 2
      // 01a6: pop2
      // 01a7: pop2
      // 01a8: checkcast java/lang/Throwable
      // 01ab: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 01ae: athrow
      // 01af: new java/util/Random
      // 01b2: dup
      // 01b3: invokespecial java/util/Random.<init> ()V
      // 01b6: aload 5
      // 01b8: ldc2_w 6879674154355273293
      // 01bb: lload 2
      // 01bc: pop2
      // 01bd: pop2
      // 01be: getfield org/rusherhack/client/impl/Module_228DA0.m [Ljava/lang/String;
      // 01c1: arraylength
      // 01c2: ldc2_w 6864917317979837154
      // 01c5: lload 2
      // 01c6: pop2
      // 01c7: pop2
      // 01c8: invokevirtual java/util/Random.nextInt (I)I
      // 01cb: goto 01db
      // 01ce: ldc2_w 6863908038213328832
      // 01d1: lload 2
      // 01d2: pop2
      // 01d3: pop2
      // 01d4: checkcast java/lang/Throwable
      // 01d7: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 01da: athrow
      // 01db: istore 0
      // 01dc: aload 1
      // 01dd: aload 5
      // 01df: ldc2_w 6879674154355273293
      // 01e2: lload 2
      // 01e3: pop2
      // 01e4: pop2
      // 01e5: getfield org/rusherhack/client/impl/Module_228DA0.m [Ljava/lang/String;
      // 01e8: iload 0
      // 01e9: aaload
      // 01ea: ldc2_w 6864509438361831577
      // 01ed: lload 2
      // 01ee: pop2
      // 01ef: pop2
      // 01f0: checkcast java/lang/String
      // 01f3: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 01f6: pop
      // 01f7: aload 4
      // 01f9: ifnull 1a65
      // 01fc: iload 6
      // 01fe: aload 4
      // 0200: ifnonnull 029c
      // 0203: goto 0213
      // 0206: ldc2_w 6863908038213328832
      // 0209: lload 2
      // 020a: pop2
      // 020b: pop2
      // 020c: checkcast java/lang/Throwable
      // 020f: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0212: athrow
      // 0213: sipush 3535
      // 0216: ldc2_w 4451518345245415741
      // 0219: lload 2
      // 021a: lxor
      // 021b: invokedynamic j (IJ)I bsm=org/rusherhack/client/impl/Module_228DA0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0220: bipush 1
      // 0221: dup
      // 0222: pop2
      // 0223: goto 0233
      // 0226: ldc2_w 6863908038213328832
      // 0229: lload 2
      // 022a: pop2
      // 022b: pop2
      // 022c: checkcast java/lang/Throwable
      // 022f: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0232: athrow
      // 0233: if_icmpeq 0270
      // 0236: iload 6
      // 0238: sipush 30266
      // 023b: ldc2_w 4915807649872650985
      // 023e: lload 2
      // 023f: lxor
      // 0240: invokedynamic j (IJ)I bsm=org/rusherhack/client/impl/Module_228DA0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0245: bipush 1
      // 0246: dup
      // 0247: pop2
      // 0248: aload 4
      // 024a: ifnonnull 02f4
      // 024d: goto 025d
      // 0250: ldc2_w 6863908038213328832
      // 0253: lload 2
      // 0254: pop2
      // 0255: pop2
      // 0256: checkcast java/lang/Throwable
      // 0259: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 025c: athrow
      // 025d: if_icmpne 02bd
      // 0260: goto 0270
      // 0263: ldc2_w 6863908038213328832
      // 0266: lload 2
      // 0267: pop2
      // 0268: pop2
      // 0269: checkcast java/lang/Throwable
      // 026c: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 026f: athrow
      // 0270: new java/util/Random
      // 0273: dup
      // 0274: invokespecial java/util/Random.<init> ()V
      // 0277: aload 5
      // 0279: ldc2_w 6878469358247126794
      // 027c: lload 2
      // 027d: pop2
      // 027e: pop2
      // 027f: getfield org/rusherhack/client/impl/Module_228DA0.Լ [Ljava/lang/String;
      // 0282: arraylength
      // 0283: ldc2_w 6864917317979837154
      // 0286: lload 2
      // 0287: pop2
      // 0288: pop2
      // 0289: invokevirtual java/util/Random.nextInt (I)I
      // 028c: goto 029c
      // 028f: ldc2_w 6863908038213328832
      // 0292: lload 2
      // 0293: pop2
      // 0294: pop2
      // 0295: checkcast java/lang/Throwable
      // 0298: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 029b: athrow
      // 029c: istore 0
      // 029d: aload 1
      // 029e: aload 5
      // 02a0: ldc2_w 6878469358247126794
      // 02a3: lload 2
      // 02a4: pop2
      // 02a5: pop2
      // 02a6: getfield org/rusherhack/client/impl/Module_228DA0.Լ [Ljava/lang/String;
      // 02a9: iload 0
      // 02aa: aaload
      // 02ab: ldc2_w 6864509438361831577
      // 02ae: lload 2
      // 02af: pop2
      // 02b0: pop2
      // 02b1: checkcast java/lang/String
      // 02b4: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 02b7: pop
      // 02b8: aload 4
      // 02ba: ifnull 1a65
      // 02bd: iload 6
      // 02bf: aload 4
      // 02c1: ifnonnull 035d
      // 02c4: goto 02d4
      // 02c7: ldc2_w 6863908038213328832
      // 02ca: lload 2
      // 02cb: pop2
      // 02cc: pop2
      // 02cd: checkcast java/lang/Throwable
      // 02d0: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 02d3: athrow
      // 02d4: sipush 11638
      // 02d7: ldc2_w 4017916954184612231
      // 02da: lload 2
      // 02db: lxor
      // 02dc: invokedynamic j (IJ)I bsm=org/rusherhack/client/impl/Module_228DA0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02e1: bipush 1
      // 02e2: dup
      // 02e3: pop2
      // 02e4: goto 02f4
      // 02e7: ldc2_w 6863908038213328832
      // 02ea: lload 2
      // 02eb: pop2
      // 02ec: pop2
      // 02ed: checkcast java/lang/Throwable
      // 02f0: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 02f3: athrow
      // 02f4: if_icmpeq 0331
      // 02f7: iload 6
      // 02f9: sipush 25340
      // 02fc: ldc2_w 507533540904482310
      // 02ff: lload 2
      // 0300: lxor
      // 0301: invokedynamic j (IJ)I bsm=org/rusherhack/client/impl/Module_228DA0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0306: bipush 1
      // 0307: dup
      // 0308: pop2
      // 0309: aload 4
      // 030b: ifnonnull 03b5
      // 030e: goto 031e
      // 0311: ldc2_w 6863908038213328832
      // 0314: lload 2
      // 0315: pop2
      // 0316: pop2
      // 0317: checkcast java/lang/Throwable
      // 031a: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 031d: athrow
      // 031e: if_icmpne 037e
      // 0321: goto 0331
      // 0324: ldc2_w 6863908038213328832
      // 0327: lload 2
      // 0328: pop2
      // 0329: pop2
      // 032a: checkcast java/lang/Throwable
      // 032d: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0330: athrow
      // 0331: new java/util/Random
      // 0334: dup
      // 0335: invokespecial java/util/Random.<init> ()V
      // 0338: aload 5
      // 033a: ldc2_w 6878798973911341405
      // 033d: lload 2
      // 033e: pop2
      // 033f: pop2
      // 0340: getfield org/rusherhack/client/impl/Module_228DA0.Ѡ [Ljava/lang/String;
      // 0343: arraylength
      // 0344: ldc2_w 6864917317979837154
      // 0347: lload 2
      // 0348: pop2
      // 0349: pop2
      // 034a: invokevirtual java/util/Random.nextInt (I)I
      // 034d: goto 035d
      // 0350: ldc2_w 6863908038213328832
      // 0353: lload 2
      // 0354: pop2
      // 0355: pop2
      // 0356: checkcast java/lang/Throwable
      // 0359: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 035c: athrow
      // 035d: istore 0
      // 035e: aload 1
      // 035f: aload 5
      // 0361: ldc2_w 6878798973911341405
      // 0364: lload 2
      // 0365: pop2
      // 0366: pop2
      // 0367: getfield org/rusherhack/client/impl/Module_228DA0.Ѡ [Ljava/lang/String;
      // 036a: iload 0
      // 036b: aaload
      // 036c: ldc2_w 6864509438361831577
      // 036f: lload 2
      // 0370: pop2
      // 0371: pop2
      // 0372: checkcast java/lang/String
      // 0375: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0378: pop
      // 0379: aload 4
      // 037b: ifnull 1a65
      // 037e: iload 6
      // 0380: aload 4
      // 0382: ifnonnull 041e
      // 0385: goto 0395
      // 0388: ldc2_w 6863908038213328832
      // 038b: lload 2
      // 038c: pop2
      // 038d: pop2
      // 038e: checkcast java/lang/Throwable
      // 0391: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0394: athrow
      // 0395: sipush 12429
      // 0398: ldc2_w 9216970580159882350
      // 039b: lload 2
      // 039c: lxor
      // 039d: invokedynamic j (IJ)I bsm=org/rusherhack/client/impl/Module_228DA0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03a2: bipush 1
      // 03a3: dup
      // 03a4: pop2
      // 03a5: goto 03b5
      // 03a8: ldc2_w 6863908038213328832
      // 03ab: lload 2
      // 03ac: pop2
      // 03ad: pop2
      // 03ae: checkcast java/lang/Throwable
      // 03b1: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 03b4: athrow
      // 03b5: if_icmpeq 03f2
      // 03b8: iload 6
      // 03ba: sipush 2458
      // 03bd: ldc2_w 134163087357631845
      // 03c0: lload 2
      // 03c1: lxor
      // 03c2: invokedynamic j (IJ)I bsm=org/rusherhack/client/impl/Module_228DA0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03c7: bipush 1
      // 03c8: dup
      // 03c9: pop2
      // 03ca: aload 4
      // 03cc: ifnonnull 0476
      // 03cf: goto 03df
      // 03d2: ldc2_w 6863908038213328832
      // 03d5: lload 2
      // 03d6: pop2
      // 03d7: pop2
      // 03d8: checkcast java/lang/Throwable
      // 03db: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 03de: athrow
      // 03df: if_icmpne 043f
      // 03e2: goto 03f2
      // 03e5: ldc2_w 6863908038213328832
      // 03e8: lload 2
      // 03e9: pop2
      // 03ea: pop2
      // 03eb: checkcast java/lang/Throwable
      // 03ee: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 03f1: athrow
      // 03f2: new java/util/Random
      // 03f5: dup
      // 03f6: invokespecial java/util/Random.<init> ()V
      // 03f9: aload 5
      // 03fb: ldc2_w 6864271819017413418
      // 03fe: lload 2
      // 03ff: pop2
      // 0400: pop2
      // 0401: getfield org/rusherhack/client/impl/Module_228DA0.У [Ljava/lang/String;
      // 0404: arraylength
      // 0405: ldc2_w 6864917317979837154
      // 0408: lload 2
      // 0409: pop2
      // 040a: pop2
      // 040b: invokevirtual java/util/Random.nextInt (I)I
      // 040e: goto 041e
      // 0411: ldc2_w 6863908038213328832
      // 0414: lload 2
      // 0415: pop2
      // 0416: pop2
      // 0417: checkcast java/lang/Throwable
      // 041a: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 041d: athrow
      // 041e: istore 0
      // 041f: aload 1
      // 0420: aload 5
      // 0422: ldc2_w 6864271819017413418
      // 0425: lload 2
      // 0426: pop2
      // 0427: pop2
      // 0428: getfield org/rusherhack/client/impl/Module_228DA0.У [Ljava/lang/String;
      // 042b: iload 0
      // 042c: aaload
      // 042d: ldc2_w 6864509438361831577
      // 0430: lload 2
      // 0431: pop2
      // 0432: pop2
      // 0433: checkcast java/lang/String
      // 0436: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0439: pop
      // 043a: aload 4
      // 043c: ifnull 1a65
      // 043f: iload 6
      // 0441: aload 4
      // 0443: ifnonnull 04df
      // 0446: goto 0456
      // 0449: ldc2_w 6863908038213328832
      // 044c: lload 2
      // 044d: pop2
      // 044e: pop2
      // 044f: checkcast java/lang/Throwable
      // 0452: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0455: athrow
      // 0456: sipush 4970
      // 0459: ldc2_w 2925760642597603210
      // 045c: lload 2
      // 045d: lxor
      // 045e: invokedynamic j (IJ)I bsm=org/rusherhack/client/impl/Module_228DA0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0463: bipush 1
      // 0464: dup
      // 0465: pop2
      // 0466: goto 0476
      // 0469: ldc2_w 6863908038213328832
      // 046c: lload 2
      // 046d: pop2
      // 046e: pop2
      // 046f: checkcast java/lang/Throwable
      // 0472: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0475: athrow
      // 0476: if_icmpeq 04b3
      // 0479: iload 6
      // 047b: sipush 31915
      // 047e: ldc2_w 2634161273815509099
      // 0481: lload 2
      // 0482: lxor
      // 0483: invokedynamic j (IJ)I bsm=org/rusherhack/client/impl/Module_228DA0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0488: bipush 1
      // 0489: dup
      // 048a: pop2
      // 048b: aload 4
      // 048d: ifnonnull 0537
      // 0490: goto 04a0
      // 0493: ldc2_w 6863908038213328832
      // 0496: lload 2
      // 0497: pop2
      // 0498: pop2
      // 0499: checkcast java/lang/Throwable
      // 049c: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 049f: athrow
      // 04a0: if_icmpne 0500
      // 04a3: goto 04b3
      // 04a6: ldc2_w 6863908038213328832
      // 04a9: lload 2
      // 04aa: pop2
      // 04ab: pop2
      // 04ac: checkcast java/lang/Throwable
      // 04af: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 04b2: athrow
      // 04b3: new java/util/Random
      // 04b6: dup
      // 04b7: invokespecial java/util/Random.<init> ()V
      // 04ba: aload 5
      // 04bc: ldc2_w 6877883283423983175
      // 04bf: lload 2
      // 04c0: pop2
      // 04c1: pop2
      // 04c2: getfield org/rusherhack/client/impl/Module_228DA0.Ή [Ljava/lang/String;
      // 04c5: arraylength
      // 04c6: ldc2_w 6864917317979837154
      // 04c9: lload 2
      // 04ca: pop2
      // 04cb: pop2
      // 04cc: invokevirtual java/util/Random.nextInt (I)I
      // 04cf: goto 04df
      // 04d2: ldc2_w 6863908038213328832
      // 04d5: lload 2
      // 04d6: pop2
      // 04d7: pop2
      // 04d8: checkcast java/lang/Throwable
      // 04db: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 04de: athrow
      // 04df: istore 0
      // 04e0: aload 1
      // 04e1: aload 5
      // 04e3: ldc2_w 6877883283423983175
      // 04e6: lload 2
      // 04e7: pop2
      // 04e8: pop2
      // 04e9: getfield org/rusherhack/client/impl/Module_228DA0.Ή [Ljava/lang/String;
      // 04ec: iload 0
      // 04ed: aaload
      // 04ee: ldc2_w 6864509438361831577
      // 04f1: lload 2
      // 04f2: pop2
      // 04f3: pop2
      // 04f4: checkcast java/lang/String
      // 04f7: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 04fa: pop
      // 04fb: aload 4
      // 04fd: ifnull 1a65
      // 0500: iload 6
      // 0502: aload 4
      // 0504: ifnonnull 05a0
      // 0507: goto 0517
      // 050a: ldc2_w 6863908038213328832
      // 050d: lload 2
      // 050e: pop2
      // 050f: pop2
      // 0510: checkcast java/lang/Throwable
      // 0513: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0516: athrow
      // 0517: sipush 17026
      // 051a: ldc2_w 1847096636706461301
      // 051d: lload 2
      // 051e: lxor
      // 051f: invokedynamic j (IJ)I bsm=org/rusherhack/client/impl/Module_228DA0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0524: bipush 1
      // 0525: dup
      // 0526: pop2
      // 0527: goto 0537
      // 052a: ldc2_w 6863908038213328832
      // 052d: lload 2
      // 052e: pop2
      // 052f: pop2
      // 0530: checkcast java/lang/Throwable
      // 0533: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0536: athrow
      // 0537: if_icmpeq 0574
      // 053a: iload 6
      // 053c: sipush 30673
      // 053f: ldc2_w 8563268639237972751
      // 0542: lload 2
      // 0543: lxor
      // 0544: invokedynamic j (IJ)I bsm=org/rusherhack/client/impl/Module_228DA0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0549: bipush 1
      // 054a: dup
      // 054b: pop2
      // 054c: aload 4
      // 054e: ifnonnull 05f8
      // 0551: goto 0561
      // 0554: ldc2_w 6863908038213328832
      // 0557: lload 2
      // 0558: pop2
      // 0559: pop2
      // 055a: checkcast java/lang/Throwable
      // 055d: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0560: athrow
      // 0561: if_icmpne 05c1
      // 0564: goto 0574
      // 0567: ldc2_w 6863908038213328832
      // 056a: lload 2
      // 056b: pop2
      // 056c: pop2
      // 056d: checkcast java/lang/Throwable
      // 0570: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0573: athrow
      // 0574: new java/util/Random
      // 0577: dup
      // 0578: invokespecial java/util/Random.<init> ()V
      // 057b: aload 5
      // 057d: ldc2_w 6878100510142851217
      // 0580: lload 2
      // 0581: pop2
      // 0582: pop2
      // 0583: getfield org/rusherhack/client/impl/Module_228DA0.ț [Ljava/lang/String;
      // 0586: arraylength
      // 0587: ldc2_w 6864917317979837154
      // 058a: lload 2
      // 058b: pop2
      // 058c: pop2
      // 058d: invokevirtual java/util/Random.nextInt (I)I
      // 0590: goto 05a0
      // 0593: ldc2_w 6863908038213328832
      // 0596: lload 2
      // 0597: pop2
      // 0598: pop2
      // 0599: checkcast java/lang/Throwable
      // 059c: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 059f: athrow
      // 05a0: istore 0
      // 05a1: aload 1
      // 05a2: aload 5
      // 05a4: ldc2_w 6878100510142851217
      // 05a7: lload 2
      // 05a8: pop2
      // 05a9: pop2
      // 05aa: getfield org/rusherhack/client/impl/Module_228DA0.ț [Ljava/lang/String;
      // 05ad: iload 0
      // 05ae: aaload
      // 05af: ldc2_w 6864509438361831577
      // 05b2: lload 2
      // 05b3: pop2
      // 05b4: pop2
      // 05b5: checkcast java/lang/String
      // 05b8: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 05bb: pop
      // 05bc: aload 4
      // 05be: ifnull 1a65
      // 05c1: iload 6
      // 05c3: aload 4
      // 05c5: ifnonnull 0661
      // 05c8: goto 05d8
      // 05cb: ldc2_w 6863908038213328832
      // 05ce: lload 2
      // 05cf: pop2
      // 05d0: pop2
      // 05d1: checkcast java/lang/Throwable
      // 05d4: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 05d7: athrow
      // 05d8: sipush 15589
      // 05db: ldc2_w 2706133792607266833
      // 05de: lload 2
      // 05df: lxor
      // 05e0: invokedynamic j (IJ)I bsm=org/rusherhack/client/impl/Module_228DA0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05e5: bipush 1
      // 05e6: dup
      // 05e7: pop2
      // 05e8: goto 05f8
      // 05eb: ldc2_w 6863908038213328832
      // 05ee: lload 2
      // 05ef: pop2
      // 05f0: pop2
      // 05f1: checkcast java/lang/Throwable
      // 05f4: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 05f7: athrow
      // 05f8: if_icmpeq 0635
      // 05fb: iload 6
      // 05fd: sipush 5621
      // 0600: ldc2_w 1450237239499800851
      // 0603: lload 2
      // 0604: lxor
      // 0605: invokedynamic j (IJ)I bsm=org/rusherhack/client/impl/Module_228DA0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 060a: bipush 1
      // 060b: dup
      // 060c: pop2
      // 060d: aload 4
      // 060f: ifnonnull 06b9
      // 0612: goto 0622
      // 0615: ldc2_w 6863908038213328832
      // 0618: lload 2
      // 0619: pop2
      // 061a: pop2
      // 061b: checkcast java/lang/Throwable
      // 061e: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0621: athrow
      // 0622: if_icmpne 0682
      // 0625: goto 0635
      // 0628: ldc2_w 6863908038213328832
      // 062b: lload 2
      // 062c: pop2
      // 062d: pop2
      // 062e: checkcast java/lang/Throwable
      // 0631: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0634: athrow
      // 0635: new java/util/Random
      // 0638: dup
      // 0639: invokespecial java/util/Random.<init> ()V
      // 063c: aload 5
      // 063e: ldc2_w 6864419680830020192
      // 0641: lload 2
      // 0642: pop2
      // 0643: pop2
      // 0644: getfield org/rusherhack/client/impl/Module_228DA0.Ԇ [Ljava/lang/String;
      // 0647: arraylength
      // 0648: ldc2_w 6864917317979837154
      // 064b: lload 2
      // 064c: pop2
      // 064d: pop2
      // 064e: invokevirtual java/util/Random.nextInt (I)I
      // 0651: goto 0661
      // 0654: ldc2_w 6863908038213328832
      // 0657: lload 2
      // 0658: pop2
      // 0659: pop2
      // 065a: checkcast java/lang/Throwable
      // 065d: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0660: athrow
      // 0661: istore 0
      // 0662: aload 1
      // 0663: aload 5
      // 0665: ldc2_w 6864419680830020192
      // 0668: lload 2
      // 0669: pop2
      // 066a: pop2
      // 066b: getfield org/rusherhack/client/impl/Module_228DA0.Ԇ [Ljava/lang/String;
      // 066e: iload 0
      // 066f: aaload
      // 0670: ldc2_w 6864509438361831577
      // 0673: lload 2
      // 0674: pop2
      // 0675: pop2
      // 0676: checkcast java/lang/String
      // 0679: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 067c: pop
      // 067d: aload 4
      // 067f: ifnull 1a65
      // 0682: iload 6
      // 0684: aload 4
      // 0686: ifnonnull 0722
      // 0689: goto 0699
      // 068c: ldc2_w 6863908038213328832
      // 068f: lload 2
      // 0690: pop2
      // 0691: pop2
      // 0692: checkcast java/lang/Throwable
      // 0695: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0698: athrow
      // 0699: sipush 4188
      // 069c: ldc2_w 3880571573426078875
      // 069f: lload 2
      // 06a0: lxor
      // 06a1: invokedynamic j (IJ)I bsm=org/rusherhack/client/impl/Module_228DA0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06a6: bipush 1
      // 06a7: dup
      // 06a8: pop2
      // 06a9: goto 06b9
      // 06ac: ldc2_w 6863908038213328832
      // 06af: lload 2
      // 06b0: pop2
      // 06b1: pop2
      // 06b2: checkcast java/lang/Throwable
      // 06b5: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 06b8: athrow
      // 06b9: if_icmpeq 06f6
      // 06bc: iload 6
      // 06be: sipush 8163
      // 06c1: ldc2_w 3329028715088694058
      // 06c4: lload 2
      // 06c5: lxor
      // 06c6: invokedynamic j (IJ)I bsm=org/rusherhack/client/impl/Module_228DA0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06cb: bipush 1
      // 06cc: dup
      // 06cd: pop2
      // 06ce: aload 4
      // 06d0: ifnonnull 077a
      // 06d3: goto 06e3
      // 06d6: ldc2_w 6863908038213328832
      // 06d9: lload 2
      // 06da: pop2
      // 06db: pop2
      // 06dc: checkcast java/lang/Throwable
      // 06df: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 06e2: athrow
      // 06e3: if_icmpne 0743
      // 06e6: goto 06f6
      // 06e9: ldc2_w 6863908038213328832
      // 06ec: lload 2
      // 06ed: pop2
      // 06ee: pop2
      // 06ef: checkcast java/lang/Throwable
      // 06f2: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 06f5: athrow
      // 06f6: new java/util/Random
      // 06f9: dup
      // 06fa: invokespecial java/util/Random.<init> ()V
      // 06fd: aload 5
      // 06ff: ldc2_w 6881212951872946805
      // 0702: lload 2
      // 0703: pop2
      // 0704: pop2
      // 0705: getfield org/rusherhack/client/impl/Module_228DA0.Ъ [Ljava/lang/String;
      // 0708: arraylength
      // 0709: ldc2_w 6864917317979837154
      // 070c: lload 2
      // 070d: pop2
      // 070e: pop2
      // 070f: invokevirtual java/util/Random.nextInt (I)I
      // 0712: goto 0722
      // 0715: ldc2_w 6863908038213328832
      // 0718: lload 2
      // 0719: pop2
      // 071a: pop2
      // 071b: checkcast java/lang/Throwable
      // 071e: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0721: athrow
      // 0722: istore 0
      // 0723: aload 1
      // 0724: aload 5
      // 0726: ldc2_w 6881212951872946805
      // 0729: lload 2
      // 072a: pop2
      // 072b: pop2
      // 072c: getfield org/rusherhack/client/impl/Module_228DA0.Ъ [Ljava/lang/String;
      // 072f: iload 0
      // 0730: aaload
      // 0731: ldc2_w 6864509438361831577
      // 0734: lload 2
      // 0735: pop2
      // 0736: pop2
      // 0737: checkcast java/lang/String
      // 073a: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 073d: pop
      // 073e: aload 4
      // 0740: ifnull 1a65
      // 0743: iload 6
      // 0745: aload 4
      // 0747: ifnonnull 07e3
      // 074a: goto 075a
      // 074d: ldc2_w 6863908038213328832
      // 0750: lload 2
      // 0751: pop2
      // 0752: pop2
      // 0753: checkcast java/lang/Throwable
      // 0756: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0759: athrow
      // 075a: sipush 11343
      // 075d: ldc2_w 7411593461415082164
      // 0760: lload 2
      // 0761: lxor
      // 0762: invokedynamic j (IJ)I bsm=org/rusherhack/client/impl/Module_228DA0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0767: bipush 1
      // 0768: dup
      // 0769: pop2
      // 076a: goto 077a
      // 076d: ldc2_w 6863908038213328832
      // 0770: lload 2
      // 0771: pop2
      // 0772: pop2
      // 0773: checkcast java/lang/Throwable
      // 0776: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0779: athrow
      // 077a: if_icmpeq 07b7
      // 077d: iload 6
      // 077f: sipush 20412
      // 0782: ldc2_w 2609438077073464150
      // 0785: lload 2
      // 0786: lxor
      // 0787: invokedynamic j (IJ)I bsm=org/rusherhack/client/impl/Module_228DA0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 078c: bipush 1
      // 078d: dup
      // 078e: pop2
      // 078f: aload 4
      // 0791: ifnonnull 083b
      // 0794: goto 07a4
      // 0797: ldc2_w 6863908038213328832
      // 079a: lload 2
      // 079b: pop2
      // 079c: pop2
      // 079d: checkcast java/lang/Throwable
      // 07a0: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 07a3: athrow
      // 07a4: if_icmpne 0804
      // 07a7: goto 07b7
      // 07aa: ldc2_w 6863908038213328832
      // 07ad: lload 2
      // 07ae: pop2
      // 07af: pop2
      // 07b0: checkcast java/lang/Throwable
      // 07b3: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 07b6: athrow
      // 07b7: new java/util/Random
      // 07ba: dup
      // 07bb: invokespecial java/util/Random.<init> ()V
      // 07be: aload 5
      // 07c0: ldc2_w 6880795121614383073
      // 07c3: lload 2
      // 07c4: pop2
      // 07c5: pop2
      // 07c6: getfield org/rusherhack/client/impl/Module_228DA0.Į [Ljava/lang/String;
      // 07c9: arraylength
      // 07ca: ldc2_w 6864917317979837154
      // 07cd: lload 2
      // 07ce: pop2
      // 07cf: pop2
      // 07d0: invokevirtual java/util/Random.nextInt (I)I
      // 07d3: goto 07e3
      // 07d6: ldc2_w 6863908038213328832
      // 07d9: lload 2
      // 07da: pop2
      // 07db: pop2
      // 07dc: checkcast java/lang/Throwable
      // 07df: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 07e2: athrow
      // 07e3: istore 0
      // 07e4: aload 1
      // 07e5: aload 5
      // 07e7: ldc2_w 6880795121614383073
      // 07ea: lload 2
      // 07eb: pop2
      // 07ec: pop2
      // 07ed: getfield org/rusherhack/client/impl/Module_228DA0.Į [Ljava/lang/String;
      // 07f0: iload 0
      // 07f1: aaload
      // 07f2: ldc2_w 6864509438361831577
      // 07f5: lload 2
      // 07f6: pop2
      // 07f7: pop2
      // 07f8: checkcast java/lang/String
      // 07fb: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 07fe: pop
      // 07ff: aload 4
      // 0801: ifnull 1a65
      // 0804: iload 6
      // 0806: aload 4
      // 0808: ifnonnull 08a4
      // 080b: goto 081b
      // 080e: ldc2_w 6863908038213328832
      // 0811: lload 2
      // 0812: pop2
      // 0813: pop2
      // 0814: checkcast java/lang/Throwable
      // 0817: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 081a: athrow
      // 081b: sipush 12879
      // 081e: ldc2_w 5290008431850874596
      // 0821: lload 2
      // 0822: lxor
      // 0823: invokedynamic j (IJ)I bsm=org/rusherhack/client/impl/Module_228DA0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0828: bipush 1
      // 0829: dup
      // 082a: pop2
      // 082b: goto 083b
      // 082e: ldc2_w 6863908038213328832
      // 0831: lload 2
      // 0832: pop2
      // 0833: pop2
      // 0834: checkcast java/lang/Throwable
      // 0837: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 083a: athrow
      // 083b: if_icmpeq 0878
      // 083e: iload 6
      // 0840: sipush 24889
      // 0843: ldc2_w 2122144357147719132
      // 0846: lload 2
      // 0847: lxor
      // 0848: invokedynamic j (IJ)I bsm=org/rusherhack/client/impl/Module_228DA0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 084d: bipush 1
      // 084e: dup
      // 084f: pop2
      // 0850: aload 4
      // 0852: ifnonnull 08fc
      // 0855: goto 0865
      // 0858: ldc2_w 6863908038213328832
      // 085b: lload 2
      // 085c: pop2
      // 085d: pop2
      // 085e: checkcast java/lang/Throwable
      // 0861: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0864: athrow
      // 0865: if_icmpne 08c5
      // 0868: goto 0878
      // 086b: ldc2_w 6863908038213328832
      // 086e: lload 2
      // 086f: pop2
      // 0870: pop2
      // 0871: checkcast java/lang/Throwable
      // 0874: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0877: athrow
      // 0878: new java/util/Random
      // 087b: dup
      // 087c: invokespecial java/util/Random.<init> ()V
      // 087f: aload 5
      // 0881: ldc2_w 6878485391311683216
      // 0884: lload 2
      // 0885: pop2
      // 0886: pop2
      // 0887: getfield org/rusherhack/client/impl/Module_228DA0.Ο [Ljava/lang/String;
      // 088a: arraylength
      // 088b: ldc2_w 6864917317979837154
      // 088e: lload 2
      // 088f: pop2
      // 0890: pop2
      // 0891: invokevirtual java/util/Random.nextInt (I)I
      // 0894: goto 08a4
      // 0897: ldc2_w 6863908038213328832
      // 089a: lload 2
      // 089b: pop2
      // 089c: pop2
      // 089d: checkcast java/lang/Throwable
      // 08a0: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 08a3: athrow
      // 08a4: istore 0
      // 08a5: aload 1
      // 08a6: aload 5
      // 08a8: ldc2_w 6878485391311683216
      // 08ab: lload 2
      // 08ac: pop2
      // 08ad: pop2
      // 08ae: getfield org/rusherhack/client/impl/Module_228DA0.Ο [Ljava/lang/String;
      // 08b1: iload 0
      // 08b2: aaload
      // 08b3: ldc2_w 6864509438361831577
      // 08b6: lload 2
      // 08b7: pop2
      // 08b8: pop2
      // 08b9: checkcast java/lang/String
      // 08bc: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 08bf: pop
      // 08c0: aload 4
      // 08c2: ifnull 1a65
      // 08c5: iload 6
      // 08c7: aload 4
      // 08c9: ifnonnull 0965
      // 08cc: goto 08dc
      // 08cf: ldc2_w 6863908038213328832
      // 08d2: lload 2
      // 08d3: pop2
      // 08d4: pop2
      // 08d5: checkcast java/lang/Throwable
      // 08d8: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 08db: athrow
      // 08dc: sipush 31091
      // 08df: ldc2_w 1431616759602785681
      // 08e2: lload 2
      // 08e3: lxor
      // 08e4: invokedynamic j (IJ)I bsm=org/rusherhack/client/impl/Module_228DA0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e9: bipush 1
      // 08ea: dup
      // 08eb: pop2
      // 08ec: goto 08fc
      // 08ef: ldc2_w 6863908038213328832
      // 08f2: lload 2
      // 08f3: pop2
      // 08f4: pop2
      // 08f5: checkcast java/lang/Throwable
      // 08f8: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 08fb: athrow
      // 08fc: if_icmpeq 0939
      // 08ff: iload 6
      // 0901: sipush 12251
      // 0904: ldc2_w 7660149305605225242
      // 0907: lload 2
      // 0908: lxor
      // 0909: invokedynamic j (IJ)I bsm=org/rusherhack/client/impl/Module_228DA0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 090e: bipush 1
      // 090f: dup
      // 0910: pop2
      // 0911: aload 4
      // 0913: ifnonnull 09bd
      // 0916: goto 0926
      // 0919: ldc2_w 6863908038213328832
      // 091c: lload 2
      // 091d: pop2
      // 091e: pop2
      // 091f: checkcast java/lang/Throwable
      // 0922: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0925: athrow
      // 0926: if_icmpne 0986
      // 0929: goto 0939
      // 092c: ldc2_w 6863908038213328832
      // 092f: lload 2
      // 0930: pop2
      // 0931: pop2
      // 0932: checkcast java/lang/Throwable
      // 0935: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0938: athrow
      // 0939: new java/util/Random
      // 093c: dup
      // 093d: invokespecial java/util/Random.<init> ()V
      // 0940: aload 5
      // 0942: ldc2_w 6879921780453627048
      // 0945: lload 2
      // 0946: pop2
      // 0947: pop2
      // 0948: getfield org/rusherhack/client/impl/Module_228DA0.ѭ [Ljava/lang/String;
      // 094b: arraylength
      // 094c: ldc2_w 6864917317979837154
      // 094f: lload 2
      // 0950: pop2
      // 0951: pop2
      // 0952: invokevirtual java/util/Random.nextInt (I)I
      // 0955: goto 0965
      // 0958: ldc2_w 6863908038213328832
      // 095b: lload 2
      // 095c: pop2
      // 095d: pop2
      // 095e: checkcast java/lang/Throwable
      // 0961: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0964: athrow
      // 0965: istore 0
      // 0966: aload 1
      // 0967: aload 5
      // 0969: ldc2_w 6879921780453627048
      // 096c: lload 2
      // 096d: pop2
      // 096e: pop2
      // 096f: getfield org/rusherhack/client/impl/Module_228DA0.ѭ [Ljava/lang/String;
      // 0972: iload 0
      // 0973: aaload
      // 0974: ldc2_w 6864509438361831577
      // 0977: lload 2
      // 0978: pop2
      // 0979: pop2
      // 097a: checkcast java/lang/String
      // 097d: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0980: pop
      // 0981: aload 4
      // 0983: ifnull 1a65
      // 0986: iload 6
      // 0988: aload 4
      // 098a: ifnonnull 0a26
      // 098d: goto 099d
      // 0990: ldc2_w 6863908038213328832
      // 0993: lload 2
      // 0994: pop2
      // 0995: pop2
      // 0996: checkcast java/lang/Throwable
      // 0999: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 099c: athrow
      // 099d: sipush 746
      // 09a0: ldc2_w 6491914785615304248
      // 09a3: lload 2
      // 09a4: lxor
      // 09a5: invokedynamic j (IJ)I bsm=org/rusherhack/client/impl/Module_228DA0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09aa: bipush 1
      // 09ab: dup
      // 09ac: pop2
      // 09ad: goto 09bd
      // 09b0: ldc2_w 6863908038213328832
      // 09b3: lload 2
      // 09b4: pop2
      // 09b5: pop2
      // 09b6: checkcast java/lang/Throwable
      // 09b9: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 09bc: athrow
      // 09bd: if_icmpeq 09fa
      // 09c0: iload 6
      // 09c2: sipush 30452
      // 09c5: ldc2_w 3154469534396949039
      // 09c8: lload 2
      // 09c9: lxor
      // 09ca: invokedynamic j (IJ)I bsm=org/rusherhack/client/impl/Module_228DA0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09cf: bipush 1
      // 09d0: dup
      // 09d1: pop2
      // 09d2: aload 4
      // 09d4: ifnonnull 0a7e
      // 09d7: goto 09e7
      // 09da: ldc2_w 6863908038213328832
      // 09dd: lload 2
      // 09de: pop2
      // 09df: pop2
      // 09e0: checkcast java/lang/Throwable
      // 09e3: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 09e6: athrow
      // 09e7: if_icmpne 0a47
      // 09ea: goto 09fa
      // 09ed: ldc2_w 6863908038213328832
      // 09f0: lload 2
      // 09f1: pop2
      // 09f2: pop2
      // 09f3: checkcast java/lang/Throwable
      // 09f6: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 09f9: athrow
      // 09fa: new java/util/Random
      // 09fd: dup
      // 09fe: invokespecial java/util/Random.<init> ()V
      // 0a01: aload 5
      // 0a03: ldc2_w 6864051667654129477
      // 0a06: lload 2
      // 0a07: pop2
      // 0a08: pop2
      // 0a09: getfield org/rusherhack/client/impl/Module_228DA0.ԥ [Ljava/lang/String;
      // 0a0c: arraylength
      // 0a0d: ldc2_w 6864917317979837154
      // 0a10: lload 2
      // 0a11: pop2
      // 0a12: pop2
      // 0a13: invokevirtual java/util/Random.nextInt (I)I
      // 0a16: goto 0a26
      // 0a19: ldc2_w 6863908038213328832
      // 0a1c: lload 2
      // 0a1d: pop2
      // 0a1e: pop2
      // 0a1f: checkcast java/lang/Throwable
      // 0a22: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0a25: athrow
      // 0a26: istore 0
      // 0a27: aload 1
      // 0a28: aload 5
      // 0a2a: ldc2_w 6864051667654129477
      // 0a2d: lload 2
      // 0a2e: pop2
      // 0a2f: pop2
      // 0a30: getfield org/rusherhack/client/impl/Module_228DA0.ԥ [Ljava/lang/String;
      // 0a33: iload 0
      // 0a34: aaload
      // 0a35: ldc2_w 6864509438361831577
      // 0a38: lload 2
      // 0a39: pop2
      // 0a3a: pop2
      // 0a3b: checkcast java/lang/String
      // 0a3e: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0a41: pop
      // 0a42: aload 4
      // 0a44: ifnull 1a65
      // 0a47: iload 6
      // 0a49: aload 4
      // 0a4b: ifnonnull 0ae7
      // 0a4e: goto 0a5e
      // 0a51: ldc2_w 6863908038213328832
      // 0a54: lload 2
      // 0a55: pop2
      // 0a56: pop2
      // 0a57: checkcast java/lang/Throwable
      // 0a5a: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0a5d: athrow
      // 0a5e: sipush 5591
      // 0a61: ldc2_w 147095778734129432
      // 0a64: lload 2
      // 0a65: lxor
      // 0a66: invokedynamic j (IJ)I bsm=org/rusherhack/client/impl/Module_228DA0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a6b: bipush 1
      // 0a6c: dup
      // 0a6d: pop2
      // 0a6e: goto 0a7e
      // 0a71: ldc2_w 6863908038213328832
      // 0a74: lload 2
      // 0a75: pop2
      // 0a76: pop2
      // 0a77: checkcast java/lang/Throwable
      // 0a7a: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0a7d: athrow
      // 0a7e: if_icmpeq 0abb
      // 0a81: iload 6
      // 0a83: sipush 9077
      // 0a86: ldc2_w 6961188568573573027
      // 0a89: lload 2
      // 0a8a: lxor
      // 0a8b: invokedynamic j (IJ)I bsm=org/rusherhack/client/impl/Module_228DA0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a90: bipush 1
      // 0a91: dup
      // 0a92: pop2
      // 0a93: aload 4
      // 0a95: ifnonnull 0b3f
      // 0a98: goto 0aa8
      // 0a9b: ldc2_w 6863908038213328832
      // 0a9e: lload 2
      // 0a9f: pop2
      // 0aa0: pop2
      // 0aa1: checkcast java/lang/Throwable
      // 0aa4: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0aa7: athrow
      // 0aa8: if_icmpne 0b08
      // 0aab: goto 0abb
      // 0aae: ldc2_w 6863908038213328832
      // 0ab1: lload 2
      // 0ab2: pop2
      // 0ab3: pop2
      // 0ab4: checkcast java/lang/Throwable
      // 0ab7: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0aba: athrow
      // 0abb: new java/util/Random
      // 0abe: dup
      // 0abf: invokespecial java/util/Random.<init> ()V
      // 0ac2: aload 5
      // 0ac4: ldc2_w 6878029450364244283
      // 0ac7: lload 2
      // 0ac8: pop2
      // 0ac9: pop2
      // 0aca: getfield org/rusherhack/client/impl/Module_228DA0.ǆ [Ljava/lang/String;
      // 0acd: arraylength
      // 0ace: ldc2_w 6864917317979837154
      // 0ad1: lload 2
      // 0ad2: pop2
      // 0ad3: pop2
      // 0ad4: invokevirtual java/util/Random.nextInt (I)I
      // 0ad7: goto 0ae7
      // 0ada: ldc2_w 6863908038213328832
      // 0add: lload 2
      // 0ade: pop2
      // 0adf: pop2
      // 0ae0: checkcast java/lang/Throwable
      // 0ae3: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0ae6: athrow
      // 0ae7: istore 0
      // 0ae8: aload 1
      // 0ae9: aload 5
      // 0aeb: ldc2_w 6878029450364244283
      // 0aee: lload 2
      // 0aef: pop2
      // 0af0: pop2
      // 0af1: getfield org/rusherhack/client/impl/Module_228DA0.ǆ [Ljava/lang/String;
      // 0af4: iload 0
      // 0af5: aaload
      // 0af6: ldc2_w 6864509438361831577
      // 0af9: lload 2
      // 0afa: pop2
      // 0afb: pop2
      // 0afc: checkcast java/lang/String
      // 0aff: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0b02: pop
      // 0b03: aload 4
      // 0b05: ifnull 1a65
      // 0b08: iload 6
      // 0b0a: aload 4
      // 0b0c: ifnonnull 0ba8
      // 0b0f: goto 0b1f
      // 0b12: ldc2_w 6863908038213328832
      // 0b15: lload 2
      // 0b16: pop2
      // 0b17: pop2
      // 0b18: checkcast java/lang/Throwable
      // 0b1b: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0b1e: athrow
      // 0b1f: sipush 8964
      // 0b22: ldc2_w 5124505498353203165
      // 0b25: lload 2
      // 0b26: lxor
      // 0b27: invokedynamic j (IJ)I bsm=org/rusherhack/client/impl/Module_228DA0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b2c: bipush 1
      // 0b2d: dup
      // 0b2e: pop2
      // 0b2f: goto 0b3f
      // 0b32: ldc2_w 6863908038213328832
      // 0b35: lload 2
      // 0b36: pop2
      // 0b37: pop2
      // 0b38: checkcast java/lang/Throwable
      // 0b3b: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0b3e: athrow
      // 0b3f: if_icmpeq 0b7c
      // 0b42: iload 6
      // 0b44: sipush 7457
      // 0b47: ldc2_w 3709704200766441981
      // 0b4a: lload 2
      // 0b4b: lxor
      // 0b4c: invokedynamic j (IJ)I bsm=org/rusherhack/client/impl/Module_228DA0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b51: bipush 1
      // 0b52: dup
      // 0b53: pop2
      // 0b54: aload 4
      // 0b56: ifnonnull 0c00
      // 0b59: goto 0b69
      // 0b5c: ldc2_w 6863908038213328832
      // 0b5f: lload 2
      // 0b60: pop2
      // 0b61: pop2
      // 0b62: checkcast java/lang/Throwable
      // 0b65: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0b68: athrow
      // 0b69: if_icmpne 0bc9
      // 0b6c: goto 0b7c
      // 0b6f: ldc2_w 6863908038213328832
      // 0b72: lload 2
      // 0b73: pop2
      // 0b74: pop2
      // 0b75: checkcast java/lang/Throwable
      // 0b78: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0b7b: athrow
      // 0b7c: new java/util/Random
      // 0b7f: dup
      // 0b80: invokespecial java/util/Random.<init> ()V
      // 0b83: aload 5
      // 0b85: ldc2_w 6864173632547380281
      // 0b88: lload 2
      // 0b89: pop2
      // 0b8a: pop2
      // 0b8b: getfield org/rusherhack/client/impl/Module_228DA0.Ÿ [Ljava/lang/String;
      // 0b8e: arraylength
      // 0b8f: ldc2_w 6864917317979837154
      // 0b92: lload 2
      // 0b93: pop2
      // 0b94: pop2
      // 0b95: invokevirtual java/util/Random.nextInt (I)I
      // 0b98: goto 0ba8
      // 0b9b: ldc2_w 6863908038213328832
      // 0b9e: lload 2
      // 0b9f: pop2
      // 0ba0: pop2
      // 0ba1: checkcast java/lang/Throwable
      // 0ba4: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0ba7: athrow
      // 0ba8: istore 0
      // 0ba9: aload 1
      // 0baa: aload 5
      // 0bac: ldc2_w 6864173632547380281
      // 0baf: lload 2
      // 0bb0: pop2
      // 0bb1: pop2
      // 0bb2: getfield org/rusherhack/client/impl/Module_228DA0.Ÿ [Ljava/lang/String;
      // 0bb5: iload 0
      // 0bb6: aaload
      // 0bb7: ldc2_w 6864509438361831577
      // 0bba: lload 2
      // 0bbb: pop2
      // 0bbc: pop2
      // 0bbd: checkcast java/lang/String
      // 0bc0: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0bc3: pop
      // 0bc4: aload 4
      // 0bc6: ifnull 1a65
      // 0bc9: iload 6
      // 0bcb: aload 4
      // 0bcd: ifnonnull 0c69
      // 0bd0: goto 0be0
      // 0bd3: ldc2_w 6863908038213328832
      // 0bd6: lload 2
      // 0bd7: pop2
      // 0bd8: pop2
      // 0bd9: checkcast java/lang/Throwable
      // 0bdc: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0bdf: athrow
      // 0be0: sipush 32325
      // 0be3: ldc2_w 3433384240552159893
      // 0be6: lload 2
      // 0be7: lxor
      // 0be8: invokedynamic j (IJ)I bsm=org/rusherhack/client/impl/Module_228DA0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bed: bipush 1
      // 0bee: dup
      // 0bef: pop2
      // 0bf0: goto 0c00
      // 0bf3: ldc2_w 6863908038213328832
      // 0bf6: lload 2
      // 0bf7: pop2
      // 0bf8: pop2
      // 0bf9: checkcast java/lang/Throwable
      // 0bfc: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0bff: athrow
      // 0c00: if_icmpeq 0c3d
      // 0c03: iload 6
      // 0c05: sipush 31407
      // 0c08: ldc2_w 1216419227954622066
      // 0c0b: lload 2
      // 0c0c: lxor
      // 0c0d: invokedynamic j (IJ)I bsm=org/rusherhack/client/impl/Module_228DA0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c12: bipush 1
      // 0c13: dup
      // 0c14: pop2
      // 0c15: aload 4
      // 0c17: ifnonnull 0cc0
      // 0c1a: goto 0c2a
      // 0c1d: ldc2_w 6863908038213328832
      // 0c20: lload 2
      // 0c21: pop2
      // 0c22: pop2
      // 0c23: checkcast java/lang/Throwable
      // 0c26: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0c29: athrow
      // 0c2a: if_icmpne 0c8a
      // 0c2d: goto 0c3d
      // 0c30: ldc2_w 6863908038213328832
      // 0c33: lload 2
      // 0c34: pop2
      // 0c35: pop2
      // 0c36: checkcast java/lang/Throwable
      // 0c39: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0c3c: athrow
      // 0c3d: new java/util/Random
      // 0c40: dup
      // 0c41: invokespecial java/util/Random.<init> ()V
      // 0c44: aload 5
      // 0c46: ldc2_w 6881253065939247527
      // 0c49: lload 2
      // 0c4a: pop2
      // 0c4b: pop2
      // 0c4c: getfield org/rusherhack/client/impl/Module_228DA0.ԛ [Ljava/lang/String;
      // 0c4f: arraylength
      // 0c50: ldc2_w 6864917317979837154
      // 0c53: lload 2
      // 0c54: pop2
      // 0c55: pop2
      // 0c56: invokevirtual java/util/Random.nextInt (I)I
      // 0c59: goto 0c69
      // 0c5c: ldc2_w 6863908038213328832
      // 0c5f: lload 2
      // 0c60: pop2
      // 0c61: pop2
      // 0c62: checkcast java/lang/Throwable
      // 0c65: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0c68: athrow
      // 0c69: istore 0
      // 0c6a: aload 1
      // 0c6b: aload 5
      // 0c6d: ldc2_w 6881253065939247527
      // 0c70: lload 2
      // 0c71: pop2
      // 0c72: pop2
      // 0c73: getfield org/rusherhack/client/impl/Module_228DA0.ԛ [Ljava/lang/String;
      // 0c76: iload 0
      // 0c77: aaload
      // 0c78: ldc2_w 6864509438361831577
      // 0c7b: lload 2
      // 0c7c: pop2
      // 0c7d: pop2
      // 0c7e: checkcast java/lang/String
      // 0c81: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0c84: pop
      // 0c85: aload 4
      // 0c87: ifnull 1a65
      // 0c8a: iload 6
      // 0c8c: aload 4
      // 0c8e: ifnonnull 0d29
      // 0c91: goto 0ca1
      // 0c94: ldc2_w 6863908038213328832
      // 0c97: lload 2
      // 0c98: pop2
      // 0c99: pop2
      // 0c9a: checkcast java/lang/Throwable
      // 0c9d: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0ca0: athrow
      // 0ca1: bipush 58
      // 0ca3: ldc2_w 5755142332660929747
      // 0ca6: lload 2
      // 0ca7: lxor
      // 0ca8: invokedynamic j (IJ)I bsm=org/rusherhack/client/impl/Module_228DA0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cad: bipush 1
      // 0cae: dup
      // 0caf: pop2
      // 0cb0: goto 0cc0
      // 0cb3: ldc2_w 6863908038213328832
      // 0cb6: lload 2
      // 0cb7: pop2
      // 0cb8: pop2
      // 0cb9: checkcast java/lang/Throwable
      // 0cbc: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0cbf: athrow
      // 0cc0: if_icmpeq 0cfd
      // 0cc3: iload 6
      // 0cc5: sipush 9330
      // 0cc8: ldc2_w 8107654308502663352
      // 0ccb: lload 2
      // 0ccc: lxor
      // 0ccd: invokedynamic j (IJ)I bsm=org/rusherhack/client/impl/Module_228DA0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd2: bipush 1
      // 0cd3: dup
      // 0cd4: pop2
      // 0cd5: aload 4
      // 0cd7: ifnonnull 0d81
      // 0cda: goto 0cea
      // 0cdd: ldc2_w 6863908038213328832
      // 0ce0: lload 2
      // 0ce1: pop2
      // 0ce2: pop2
      // 0ce3: checkcast java/lang/Throwable
      // 0ce6: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0ce9: athrow
      // 0cea: if_icmpne 0d4a
      // 0ced: goto 0cfd
      // 0cf0: ldc2_w 6863908038213328832
      // 0cf3: lload 2
      // 0cf4: pop2
      // 0cf5: pop2
      // 0cf6: checkcast java/lang/Throwable
      // 0cf9: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0cfc: athrow
      // 0cfd: new java/util/Random
      // 0d00: dup
      // 0d01: invokespecial java/util/Random.<init> ()V
      // 0d04: aload 5
      // 0d06: ldc2_w 6864017099527656388
      // 0d09: lload 2
      // 0d0a: pop2
      // 0d0b: pop2
      // 0d0c: getfield org/rusherhack/client/impl/Module_228DA0.ȏ [Ljava/lang/String;
      // 0d0f: arraylength
      // 0d10: ldc2_w 6864917317979837154
      // 0d13: lload 2
      // 0d14: pop2
      // 0d15: pop2
      // 0d16: invokevirtual java/util/Random.nextInt (I)I
      // 0d19: goto 0d29
      // 0d1c: ldc2_w 6863908038213328832
      // 0d1f: lload 2
      // 0d20: pop2
      // 0d21: pop2
      // 0d22: checkcast java/lang/Throwable
      // 0d25: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0d28: athrow
      // 0d29: istore 0
      // 0d2a: aload 1
      // 0d2b: aload 5
      // 0d2d: ldc2_w 6864017099527656388
      // 0d30: lload 2
      // 0d31: pop2
      // 0d32: pop2
      // 0d33: getfield org/rusherhack/client/impl/Module_228DA0.ȏ [Ljava/lang/String;
      // 0d36: iload 0
      // 0d37: aaload
      // 0d38: ldc2_w 6864509438361831577
      // 0d3b: lload 2
      // 0d3c: pop2
      // 0d3d: pop2
      // 0d3e: checkcast java/lang/String
      // 0d41: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0d44: pop
      // 0d45: aload 4
      // 0d47: ifnull 1a65
      // 0d4a: iload 6
      // 0d4c: aload 4
      // 0d4e: ifnonnull 0dea
      // 0d51: goto 0d61
      // 0d54: ldc2_w 6863908038213328832
      // 0d57: lload 2
      // 0d58: pop2
      // 0d59: pop2
      // 0d5a: checkcast java/lang/Throwable
      // 0d5d: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0d60: athrow
      // 0d61: sipush 7602
      // 0d64: ldc2_w 9150112565347273082
      // 0d67: lload 2
      // 0d68: lxor
      // 0d69: invokedynamic j (IJ)I bsm=org/rusherhack/client/impl/Module_228DA0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6e: bipush 1
      // 0d6f: dup
      // 0d70: pop2
      // 0d71: goto 0d81
      // 0d74: ldc2_w 6863908038213328832
      // 0d77: lload 2
      // 0d78: pop2
      // 0d79: pop2
      // 0d7a: checkcast java/lang/Throwable
      // 0d7d: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0d80: athrow
      // 0d81: if_icmpeq 0dbe
      // 0d84: iload 6
      // 0d86: sipush 2931
      // 0d89: ldc2_w 6957073341880426459
      // 0d8c: lload 2
      // 0d8d: lxor
      // 0d8e: invokedynamic j (IJ)I bsm=org/rusherhack/client/impl/Module_228DA0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d93: bipush 1
      // 0d94: dup
      // 0d95: pop2
      // 0d96: aload 4
      // 0d98: ifnonnull 0e42
      // 0d9b: goto 0dab
      // 0d9e: ldc2_w 6863908038213328832
      // 0da1: lload 2
      // 0da2: pop2
      // 0da3: pop2
      // 0da4: checkcast java/lang/Throwable
      // 0da7: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0daa: athrow
      // 0dab: if_icmpne 0e0b
      // 0dae: goto 0dbe
      // 0db1: ldc2_w 6863908038213328832
      // 0db4: lload 2
      // 0db5: pop2
      // 0db6: pop2
      // 0db7: checkcast java/lang/Throwable
      // 0dba: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0dbd: athrow
      // 0dbe: new java/util/Random
      // 0dc1: dup
      // 0dc2: invokespecial java/util/Random.<init> ()V
      // 0dc5: aload 5
      // 0dc7: ldc2_w 6881379046524570441
      // 0dca: lload 2
      // 0dcb: pop2
      // 0dcc: pop2
      // 0dcd: getfield org/rusherhack/client/impl/Module_228DA0.Ԧ [Ljava/lang/String;
      // 0dd0: arraylength
      // 0dd1: ldc2_w 6864917317979837154
      // 0dd4: lload 2
      // 0dd5: pop2
      // 0dd6: pop2
      // 0dd7: invokevirtual java/util/Random.nextInt (I)I
      // 0dda: goto 0dea
      // 0ddd: ldc2_w 6863908038213328832
      // 0de0: lload 2
      // 0de1: pop2
      // 0de2: pop2
      // 0de3: checkcast java/lang/Throwable
      // 0de6: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0de9: athrow
      // 0dea: istore 0
      // 0deb: aload 1
      // 0dec: aload 5
      // 0dee: ldc2_w 6881379046524570441
      // 0df1: lload 2
      // 0df2: pop2
      // 0df3: pop2
      // 0df4: getfield org/rusherhack/client/impl/Module_228DA0.Ԧ [Ljava/lang/String;
      // 0df7: iload 0
      // 0df8: aaload
      // 0df9: ldc2_w 6864509438361831577
      // 0dfc: lload 2
      // 0dfd: pop2
      // 0dfe: pop2
      // 0dff: checkcast java/lang/String
      // 0e02: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0e05: pop
      // 0e06: aload 4
      // 0e08: ifnull 1a65
      // 0e0b: iload 6
      // 0e0d: aload 4
      // 0e0f: ifnonnull 0eab
      // 0e12: goto 0e22
      // 0e15: ldc2_w 6863908038213328832
      // 0e18: lload 2
      // 0e19: pop2
      // 0e1a: pop2
      // 0e1b: checkcast java/lang/Throwable
      // 0e1e: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0e21: athrow
      // 0e22: sipush 12493
      // 0e25: ldc2_w 7048369495873545244
      // 0e28: lload 2
      // 0e29: lxor
      // 0e2a: invokedynamic j (IJ)I bsm=org/rusherhack/client/impl/Module_228DA0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2f: bipush 1
      // 0e30: dup
      // 0e31: pop2
      // 0e32: goto 0e42
      // 0e35: ldc2_w 6863908038213328832
      // 0e38: lload 2
      // 0e39: pop2
      // 0e3a: pop2
      // 0e3b: checkcast java/lang/Throwable
      // 0e3e: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0e41: athrow
      // 0e42: if_icmpeq 0e7f
      // 0e45: iload 6
      // 0e47: sipush 6996
      // 0e4a: ldc2_w 5524335520505810833
      // 0e4d: lload 2
      // 0e4e: lxor
      // 0e4f: invokedynamic j (IJ)I bsm=org/rusherhack/client/impl/Module_228DA0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e54: bipush 1
      // 0e55: dup
      // 0e56: pop2
      // 0e57: aload 4
      // 0e59: ifnonnull 0f03
      // 0e5c: goto 0e6c
      // 0e5f: ldc2_w 6863908038213328832
      // 0e62: lload 2
      // 0e63: pop2
      // 0e64: pop2
      // 0e65: checkcast java/lang/Throwable
      // 0e68: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0e6b: athrow
      // 0e6c: if_icmpne 0ecc
      // 0e6f: goto 0e7f
      // 0e72: ldc2_w 6863908038213328832
      // 0e75: lload 2
      // 0e76: pop2
      // 0e77: pop2
      // 0e78: checkcast java/lang/Throwable
      // 0e7b: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0e7e: athrow
      // 0e7f: new java/util/Random
      // 0e82: dup
      // 0e83: invokespecial java/util/Random.<init> ()V
      // 0e86: aload 5
      // 0e88: ldc2_w 6879195072981263482
      // 0e8b: lload 2
      // 0e8c: pop2
      // 0e8d: pop2
      // 0e8e: getfield org/rusherhack/client/impl/Module_228DA0.Ԅ [Ljava/lang/String;
      // 0e91: arraylength
      // 0e92: ldc2_w 6864917317979837154
      // 0e95: lload 2
      // 0e96: pop2
      // 0e97: pop2
      // 0e98: invokevirtual java/util/Random.nextInt (I)I
      // 0e9b: goto 0eab
      // 0e9e: ldc2_w 6863908038213328832
      // 0ea1: lload 2
      // 0ea2: pop2
      // 0ea3: pop2
      // 0ea4: checkcast java/lang/Throwable
      // 0ea7: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0eaa: athrow
      // 0eab: istore 0
      // 0eac: aload 1
      // 0ead: aload 5
      // 0eaf: ldc2_w 6879195072981263482
      // 0eb2: lload 2
      // 0eb3: pop2
      // 0eb4: pop2
      // 0eb5: getfield org/rusherhack/client/impl/Module_228DA0.Ԅ [Ljava/lang/String;
      // 0eb8: iload 0
      // 0eb9: aaload
      // 0eba: ldc2_w 6864509438361831577
      // 0ebd: lload 2
      // 0ebe: pop2
      // 0ebf: pop2
      // 0ec0: checkcast java/lang/String
      // 0ec3: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0ec6: pop
      // 0ec7: aload 4
      // 0ec9: ifnull 1a65
      // 0ecc: iload 6
      // 0ece: aload 4
      // 0ed0: ifnonnull 0f6c
      // 0ed3: goto 0ee3
      // 0ed6: ldc2_w 6863908038213328832
      // 0ed9: lload 2
      // 0eda: pop2
      // 0edb: pop2
      // 0edc: checkcast java/lang/Throwable
      // 0edf: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0ee2: athrow
      // 0ee3: sipush 24743
      // 0ee6: ldc2_w 1166991129053836394
      // 0ee9: lload 2
      // 0eea: lxor
      // 0eeb: invokedynamic j (IJ)I bsm=org/rusherhack/client/impl/Module_228DA0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef0: bipush 1
      // 0ef1: dup
      // 0ef2: pop2
      // 0ef3: goto 0f03
      // 0ef6: ldc2_w 6863908038213328832
      // 0ef9: lload 2
      // 0efa: pop2
      // 0efb: pop2
      // 0efc: checkcast java/lang/Throwable
      // 0eff: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0f02: athrow
      // 0f03: if_icmpeq 0f40
      // 0f06: iload 6
      // 0f08: sipush 12090
      // 0f0b: ldc2_w 6179366468301978562
      // 0f0e: lload 2
      // 0f0f: lxor
      // 0f10: invokedynamic j (IJ)I bsm=org/rusherhack/client/impl/Module_228DA0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f15: bipush 1
      // 0f16: dup
      // 0f17: pop2
      // 0f18: aload 4
      // 0f1a: ifnonnull 0fc4
      // 0f1d: goto 0f2d
      // 0f20: ldc2_w 6863908038213328832
      // 0f23: lload 2
      // 0f24: pop2
      // 0f25: pop2
      // 0f26: checkcast java/lang/Throwable
      // 0f29: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0f2c: athrow
      // 0f2d: if_icmpne 0f8d
      // 0f30: goto 0f40
      // 0f33: ldc2_w 6863908038213328832
      // 0f36: lload 2
      // 0f37: pop2
      // 0f38: pop2
      // 0f39: checkcast java/lang/Throwable
      // 0f3c: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0f3f: athrow
      // 0f40: new java/util/Random
      // 0f43: dup
      // 0f44: invokespecial java/util/Random.<init> ()V
      // 0f47: aload 5
      // 0f49: ldc2_w 6863673516890400938
      // 0f4c: lload 2
      // 0f4d: pop2
      // 0f4e: pop2
      // 0f4f: getfield org/rusherhack/client/impl/Module_228DA0.ɠ [Ljava/lang/String;
      // 0f52: arraylength
      // 0f53: ldc2_w 6864917317979837154
      // 0f56: lload 2
      // 0f57: pop2
      // 0f58: pop2
      // 0f59: invokevirtual java/util/Random.nextInt (I)I
      // 0f5c: goto 0f6c
      // 0f5f: ldc2_w 6863908038213328832
      // 0f62: lload 2
      // 0f63: pop2
      // 0f64: pop2
      // 0f65: checkcast java/lang/Throwable
      // 0f68: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0f6b: athrow
      // 0f6c: istore 0
      // 0f6d: aload 1
      // 0f6e: aload 5
      // 0f70: ldc2_w 6863673516890400938
      // 0f73: lload 2
      // 0f74: pop2
      // 0f75: pop2
      // 0f76: getfield org/rusherhack/client/impl/Module_228DA0.ɠ [Ljava/lang/String;
      // 0f79: iload 0
      // 0f7a: aaload
      // 0f7b: ldc2_w 6864509438361831577
      // 0f7e: lload 2
      // 0f7f: pop2
      // 0f80: pop2
      // 0f81: checkcast java/lang/String
      // 0f84: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0f87: pop
      // 0f88: aload 4
      // 0f8a: ifnull 1a65
      // 0f8d: iload 6
      // 0f8f: aload 4
      // 0f91: ifnonnull 102d
      // 0f94: goto 0fa4
      // 0f97: ldc2_w 6863908038213328832
      // 0f9a: lload 2
      // 0f9b: pop2
      // 0f9c: pop2
      // 0f9d: checkcast java/lang/Throwable
      // 0fa0: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0fa3: athrow
      // 0fa4: sipush 29607
      // 0fa7: ldc2_w 1202793485235693427
      // 0faa: lload 2
      // 0fab: lxor
      // 0fac: invokedynamic j (IJ)I bsm=org/rusherhack/client/impl/Module_228DA0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb1: bipush 1
      // 0fb2: dup
      // 0fb3: pop2
      // 0fb4: goto 0fc4
      // 0fb7: ldc2_w 6863908038213328832
      // 0fba: lload 2
      // 0fbb: pop2
      // 0fbc: pop2
      // 0fbd: checkcast java/lang/Throwable
      // 0fc0: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0fc3: athrow
      // 0fc4: if_icmpeq 1001
      // 0fc7: iload 6
      // 0fc9: sipush 29909
      // 0fcc: ldc2_w 7658845882131030066
      // 0fcf: lload 2
      // 0fd0: lxor
      // 0fd1: invokedynamic j (IJ)I bsm=org/rusherhack/client/impl/Module_228DA0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd6: bipush 1
      // 0fd7: dup
      // 0fd8: pop2
      // 0fd9: aload 4
      // 0fdb: ifnonnull 1085
      // 0fde: goto 0fee
      // 0fe1: ldc2_w 6863908038213328832
      // 0fe4: lload 2
      // 0fe5: pop2
      // 0fe6: pop2
      // 0fe7: checkcast java/lang/Throwable
      // 0fea: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0fed: athrow
      // 0fee: if_icmpne 104e
      // 0ff1: goto 1001
      // 0ff4: ldc2_w 6863908038213328832
      // 0ff7: lload 2
      // 0ff8: pop2
      // 0ff9: pop2
      // 0ffa: checkcast java/lang/Throwable
      // 0ffd: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1000: athrow
      // 1001: new java/util/Random
      // 1004: dup
      // 1005: invokespecial java/util/Random.<init> ()V
      // 1008: aload 5
      // 100a: ldc2_w 6878174427198546340
      // 100d: lload 2
      // 100e: pop2
      // 100f: pop2
      // 1010: getfield org/rusherhack/client/impl/Module_228DA0.Ǟ [Ljava/lang/String;
      // 1013: arraylength
      // 1014: ldc2_w 6864917317979837154
      // 1017: lload 2
      // 1018: pop2
      // 1019: pop2
      // 101a: invokevirtual java/util/Random.nextInt (I)I
      // 101d: goto 102d
      // 1020: ldc2_w 6863908038213328832
      // 1023: lload 2
      // 1024: pop2
      // 1025: pop2
      // 1026: checkcast java/lang/Throwable
      // 1029: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 102c: athrow
      // 102d: istore 0
      // 102e: aload 1
      // 102f: aload 5
      // 1031: ldc2_w 6878174427198546340
      // 1034: lload 2
      // 1035: pop2
      // 1036: pop2
      // 1037: getfield org/rusherhack/client/impl/Module_228DA0.Ǟ [Ljava/lang/String;
      // 103a: iload 0
      // 103b: aaload
      // 103c: ldc2_w 6864509438361831577
      // 103f: lload 2
      // 1040: pop2
      // 1041: pop2
      // 1042: checkcast java/lang/String
      // 1045: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 1048: pop
      // 1049: aload 4
      // 104b: ifnull 1a65
      // 104e: iload 6
      // 1050: aload 4
      // 1052: ifnonnull 10ed
      // 1055: goto 1065
      // 1058: ldc2_w 6863908038213328832
      // 105b: lload 2
      // 105c: pop2
      // 105d: pop2
      // 105e: checkcast java/lang/Throwable
      // 1061: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1064: athrow
      // 1065: sipush 32088
      // 1068: ldc2_w 1305184920845429135
      // 106b: lload 2
      // 106c: lxor
      // 106d: invokedynamic j (IJ)I bsm=org/rusherhack/client/impl/Module_228DA0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1072: bipush 1
      // 1073: dup
      // 1074: pop2
      // 1075: goto 1085
      // 1078: ldc2_w 6863908038213328832
      // 107b: lload 2
      // 107c: pop2
      // 107d: pop2
      // 107e: checkcast java/lang/Throwable
      // 1081: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1084: athrow
      // 1085: if_icmpeq 10c1
      // 1088: iload 6
      // 108a: bipush 73
      // 108c: ldc2_w 5881255663901201589
      // 108f: lload 2
      // 1090: lxor
      // 1091: invokedynamic j (IJ)I bsm=org/rusherhack/client/impl/Module_228DA0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1096: bipush 1
      // 1097: dup
      // 1098: pop2
      // 1099: aload 4
      // 109b: ifnonnull 1145
      // 109e: goto 10ae
      // 10a1: ldc2_w 6863908038213328832
      // 10a4: lload 2
      // 10a5: pop2
      // 10a6: pop2
      // 10a7: checkcast java/lang/Throwable
      // 10aa: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 10ad: athrow
      // 10ae: if_icmpne 110e
      // 10b1: goto 10c1
      // 10b4: ldc2_w 6863908038213328832
      // 10b7: lload 2
      // 10b8: pop2
      // 10b9: pop2
      // 10ba: checkcast java/lang/Throwable
      // 10bd: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 10c0: athrow
      // 10c1: new java/util/Random
      // 10c4: dup
      // 10c5: invokespecial java/util/Random.<init> ()V
      // 10c8: aload 5
      // 10ca: ldc2_w 6878615461588965850
      // 10cd: lload 2
      // 10ce: pop2
      // 10cf: pop2
      // 10d0: getfield org/rusherhack/client/impl/Module_228DA0.ˁ [Ljava/lang/String;
      // 10d3: arraylength
      // 10d4: ldc2_w 6864917317979837154
      // 10d7: lload 2
      // 10d8: pop2
      // 10d9: pop2
      // 10da: invokevirtual java/util/Random.nextInt (I)I
      // 10dd: goto 10ed
      // 10e0: ldc2_w 6863908038213328832
      // 10e3: lload 2
      // 10e4: pop2
      // 10e5: pop2
      // 10e6: checkcast java/lang/Throwable
      // 10e9: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 10ec: athrow
      // 10ed: istore 0
      // 10ee: aload 1
      // 10ef: aload 5
      // 10f1: ldc2_w 6878615461588965850
      // 10f4: lload 2
      // 10f5: pop2
      // 10f6: pop2
      // 10f7: getfield org/rusherhack/client/impl/Module_228DA0.ˁ [Ljava/lang/String;
      // 10fa: iload 0
      // 10fb: aaload
      // 10fc: ldc2_w 6864509438361831577
      // 10ff: lload 2
      // 1100: pop2
      // 1101: pop2
      // 1102: checkcast java/lang/String
      // 1105: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 1108: pop
      // 1109: aload 4
      // 110b: ifnull 1a65
      // 110e: iload 6
      // 1110: aload 4
      // 1112: ifnonnull 11ae
      // 1115: goto 1125
      // 1118: ldc2_w 6863908038213328832
      // 111b: lload 2
      // 111c: pop2
      // 111d: pop2
      // 111e: checkcast java/lang/Throwable
      // 1121: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1124: athrow
      // 1125: sipush 11674
      // 1128: ldc2_w 7571433106442778999
      // 112b: lload 2
      // 112c: lxor
      // 112d: invokedynamic j (IJ)I bsm=org/rusherhack/client/impl/Module_228DA0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1132: bipush 1
      // 1133: dup
      // 1134: pop2
      // 1135: goto 1145
      // 1138: ldc2_w 6863908038213328832
      // 113b: lload 2
      // 113c: pop2
      // 113d: pop2
      // 113e: checkcast java/lang/Throwable
      // 1141: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1144: athrow
      // 1145: if_icmpeq 1182
      // 1148: iload 6
      // 114a: sipush 6693
      // 114d: ldc2_w 5828997973883309761
      // 1150: lload 2
      // 1151: lxor
      // 1152: invokedynamic j (IJ)I bsm=org/rusherhack/client/impl/Module_228DA0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1157: bipush 1
      // 1158: dup
      // 1159: pop2
      // 115a: aload 4
      // 115c: ifnonnull 1206
      // 115f: goto 116f
      // 1162: ldc2_w 6863908038213328832
      // 1165: lload 2
      // 1166: pop2
      // 1167: pop2
      // 1168: checkcast java/lang/Throwable
      // 116b: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 116e: athrow
      // 116f: if_icmpne 11cf
      // 1172: goto 1182
      // 1175: ldc2_w 6863908038213328832
      // 1178: lload 2
      // 1179: pop2
      // 117a: pop2
      // 117b: checkcast java/lang/Throwable
      // 117e: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1181: athrow
      // 1182: new java/util/Random
      // 1185: dup
      // 1186: invokespecial java/util/Random.<init> ()V
      // 1189: aload 5
      // 118b: ldc2_w 6880513589649111430
      // 118e: lload 2
      // 118f: pop2
      // 1190: pop2
      // 1191: getfield org/rusherhack/client/impl/Module_228DA0.ε [Ljava/lang/String;
      // 1194: arraylength
      // 1195: ldc2_w 6864917317979837154
      // 1198: lload 2
      // 1199: pop2
      // 119a: pop2
      // 119b: invokevirtual java/util/Random.nextInt (I)I
      // 119e: goto 11ae
      // 11a1: ldc2_w 6863908038213328832
      // 11a4: lload 2
      // 11a5: pop2
      // 11a6: pop2
      // 11a7: checkcast java/lang/Throwable
      // 11aa: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 11ad: athrow
      // 11ae: istore 0
      // 11af: aload 1
      // 11b0: aload 5
      // 11b2: ldc2_w 6880513589649111430
      // 11b5: lload 2
      // 11b6: pop2
      // 11b7: pop2
      // 11b8: getfield org/rusherhack/client/impl/Module_228DA0.ε [Ljava/lang/String;
      // 11bb: iload 0
      // 11bc: aaload
      // 11bd: ldc2_w 6864509438361831577
      // 11c0: lload 2
      // 11c1: pop2
      // 11c2: pop2
      // 11c3: checkcast java/lang/String
      // 11c6: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 11c9: pop
      // 11ca: aload 4
      // 11cc: ifnull 1a65
      // 11cf: iload 6
      // 11d1: aload 4
      // 11d3: ifnonnull 126f
      // 11d6: goto 11e6
      // 11d9: ldc2_w 6863908038213328832
      // 11dc: lload 2
      // 11dd: pop2
      // 11de: pop2
      // 11df: checkcast java/lang/Throwable
      // 11e2: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 11e5: athrow
      // 11e6: sipush 11001
      // 11e9: ldc2_w 3900331446857563731
      // 11ec: lload 2
      // 11ed: lxor
      // 11ee: invokedynamic j (IJ)I bsm=org/rusherhack/client/impl/Module_228DA0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11f3: bipush 1
      // 11f4: dup
      // 11f5: pop2
      // 11f6: goto 1206
      // 11f9: ldc2_w 6863908038213328832
      // 11fc: lload 2
      // 11fd: pop2
      // 11fe: pop2
      // 11ff: checkcast java/lang/Throwable
      // 1202: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1205: athrow
      // 1206: if_icmpeq 1243
      // 1209: iload 6
      // 120b: sipush 22777
      // 120e: ldc2_w 1593272958995663905
      // 1211: lload 2
      // 1212: lxor
      // 1213: invokedynamic j (IJ)I bsm=org/rusherhack/client/impl/Module_228DA0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1218: bipush 1
      // 1219: dup
      // 121a: pop2
      // 121b: aload 4
      // 121d: ifnonnull 12c7
      // 1220: goto 1230
      // 1223: ldc2_w 6863908038213328832
      // 1226: lload 2
      // 1227: pop2
      // 1228: pop2
      // 1229: checkcast java/lang/Throwable
      // 122c: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 122f: athrow
      // 1230: if_icmpne 1290
      // 1233: goto 1243
      // 1236: ldc2_w 6863908038213328832
      // 1239: lload 2
      // 123a: pop2
      // 123b: pop2
      // 123c: checkcast java/lang/Throwable
      // 123f: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1242: athrow
      // 1243: new java/util/Random
      // 1246: dup
      // 1247: invokespecial java/util/Random.<init> ()V
      // 124a: aload 5
      // 124c: ldc2_w 6879005652329512391
      // 124f: lload 2
      // 1250: pop2
      // 1251: pop2
      // 1252: getfield org/rusherhack/client/impl/Module_228DA0.պ [Ljava/lang/String;
      // 1255: arraylength
      // 1256: ldc2_w 6864917317979837154
      // 1259: lload 2
      // 125a: pop2
      // 125b: pop2
      // 125c: invokevirtual java/util/Random.nextInt (I)I
      // 125f: goto 126f
      // 1262: ldc2_w 6863908038213328832
      // 1265: lload 2
      // 1266: pop2
      // 1267: pop2
      // 1268: checkcast java/lang/Throwable
      // 126b: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 126e: athrow
      // 126f: istore 0
      // 1270: aload 1
      // 1271: aload 5
      // 1273: ldc2_w 6879005652329512391
      // 1276: lload 2
      // 1277: pop2
      // 1278: pop2
      // 1279: getfield org/rusherhack/client/impl/Module_228DA0.պ [Ljava/lang/String;
      // 127c: iload 0
      // 127d: aaload
      // 127e: ldc2_w 6864509438361831577
      // 1281: lload 2
      // 1282: pop2
      // 1283: pop2
      // 1284: checkcast java/lang/String
      // 1287: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 128a: pop
      // 128b: aload 4
      // 128d: ifnull 1a65
      // 1290: iload 6
      // 1292: aload 4
      // 1294: ifnonnull 1330
      // 1297: goto 12a7
      // 129a: ldc2_w 6863908038213328832
      // 129d: lload 2
      // 129e: pop2
      // 129f: pop2
      // 12a0: checkcast java/lang/Throwable
      // 12a3: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 12a6: athrow
      // 12a7: sipush 31531
      // 12aa: ldc2_w 7747974601019797458
      // 12ad: lload 2
      // 12ae: lxor
      // 12af: invokedynamic j (IJ)I bsm=org/rusherhack/client/impl/Module_228DA0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12b4: bipush 1
      // 12b5: dup
      // 12b6: pop2
      // 12b7: goto 12c7
      // 12ba: ldc2_w 6863908038213328832
      // 12bd: lload 2
      // 12be: pop2
      // 12bf: pop2
      // 12c0: checkcast java/lang/Throwable
      // 12c3: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 12c6: athrow
      // 12c7: if_icmpeq 1304
      // 12ca: iload 6
      // 12cc: sipush 20060
      // 12cf: ldc2_w 3287962479319423619
      // 12d2: lload 2
      // 12d3: lxor
      // 12d4: invokedynamic j (IJ)I bsm=org/rusherhack/client/impl/Module_228DA0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12d9: bipush 1
      // 12da: dup
      // 12db: pop2
      // 12dc: aload 4
      // 12de: ifnonnull 1388
      // 12e1: goto 12f1
      // 12e4: ldc2_w 6863908038213328832
      // 12e7: lload 2
      // 12e8: pop2
      // 12e9: pop2
      // 12ea: checkcast java/lang/Throwable
      // 12ed: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 12f0: athrow
      // 12f1: if_icmpne 1351
      // 12f4: goto 1304
      // 12f7: ldc2_w 6863908038213328832
      // 12fa: lload 2
      // 12fb: pop2
      // 12fc: pop2
      // 12fd: checkcast java/lang/Throwable
      // 1300: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1303: athrow
      // 1304: new java/util/Random
      // 1307: dup
      // 1308: invokespecial java/util/Random.<init> ()V
      // 130b: aload 5
      // 130d: ldc2_w 6879953915501152926
      // 1310: lload 2
      // 1311: pop2
      // 1312: pop2
      // 1313: getfield org/rusherhack/client/impl/Module_228DA0.ϸ [Ljava/lang/String;
      // 1316: arraylength
      // 1317: ldc2_w 6864917317979837154
      // 131a: lload 2
      // 131b: pop2
      // 131c: pop2
      // 131d: invokevirtual java/util/Random.nextInt (I)I
      // 1320: goto 1330
      // 1323: ldc2_w 6863908038213328832
      // 1326: lload 2
      // 1327: pop2
      // 1328: pop2
      // 1329: checkcast java/lang/Throwable
      // 132c: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 132f: athrow
      // 1330: istore 0
      // 1331: aload 1
      // 1332: aload 5
      // 1334: ldc2_w 6879953915501152926
      // 1337: lload 2
      // 1338: pop2
      // 1339: pop2
      // 133a: getfield org/rusherhack/client/impl/Module_228DA0.ϸ [Ljava/lang/String;
      // 133d: iload 0
      // 133e: aaload
      // 133f: ldc2_w 6864509438361831577
      // 1342: lload 2
      // 1343: pop2
      // 1344: pop2
      // 1345: checkcast java/lang/String
      // 1348: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 134b: pop
      // 134c: aload 4
      // 134e: ifnull 1a65
      // 1351: iload 6
      // 1353: aload 4
      // 1355: ifnonnull 13f1
      // 1358: goto 1368
      // 135b: ldc2_w 6863908038213328832
      // 135e: lload 2
      // 135f: pop2
      // 1360: pop2
      // 1361: checkcast java/lang/Throwable
      // 1364: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1367: athrow
      // 1368: sipush 17037
      // 136b: ldc2_w 1563899493824271987
      // 136e: lload 2
      // 136f: lxor
      // 1370: invokedynamic j (IJ)I bsm=org/rusherhack/client/impl/Module_228DA0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1375: bipush 1
      // 1376: dup
      // 1377: pop2
      // 1378: goto 1388
      // 137b: ldc2_w 6863908038213328832
      // 137e: lload 2
      // 137f: pop2
      // 1380: pop2
      // 1381: checkcast java/lang/Throwable
      // 1384: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1387: athrow
      // 1388: if_icmpeq 13c5
      // 138b: iload 6
      // 138d: sipush 32256
      // 1390: ldc2_w 3905562455222921902
      // 1393: lload 2
      // 1394: lxor
      // 1395: invokedynamic j (IJ)I bsm=org/rusherhack/client/impl/Module_228DA0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 139a: bipush 1
      // 139b: dup
      // 139c: pop2
      // 139d: aload 4
      // 139f: ifnonnull 1449
      // 13a2: goto 13b2
      // 13a5: ldc2_w 6863908038213328832
      // 13a8: lload 2
      // 13a9: pop2
      // 13aa: pop2
      // 13ab: checkcast java/lang/Throwable
      // 13ae: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 13b1: athrow
      // 13b2: if_icmpne 1412
      // 13b5: goto 13c5
      // 13b8: ldc2_w 6863908038213328832
      // 13bb: lload 2
      // 13bc: pop2
      // 13bd: pop2
      // 13be: checkcast java/lang/Throwable
      // 13c1: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 13c4: athrow
      // 13c5: new java/util/Random
      // 13c8: dup
      // 13c9: invokespecial java/util/Random.<init> ()V
      // 13cc: aload 5
      // 13ce: ldc2_w 6881308421139519308
      // 13d1: lload 2
      // 13d2: pop2
      // 13d3: pop2
      // 13d4: getfield org/rusherhack/client/impl/Module_228DA0.Җ [Ljava/lang/String;
      // 13d7: arraylength
      // 13d8: ldc2_w 6864917317979837154
      // 13db: lload 2
      // 13dc: pop2
      // 13dd: pop2
      // 13de: invokevirtual java/util/Random.nextInt (I)I
      // 13e1: goto 13f1
      // 13e4: ldc2_w 6863908038213328832
      // 13e7: lload 2
      // 13e8: pop2
      // 13e9: pop2
      // 13ea: checkcast java/lang/Throwable
      // 13ed: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 13f0: athrow
      // 13f1: istore 0
      // 13f2: aload 1
      // 13f3: aload 5
      // 13f5: ldc2_w 6881308421139519308
      // 13f8: lload 2
      // 13f9: pop2
      // 13fa: pop2
      // 13fb: getfield org/rusherhack/client/impl/Module_228DA0.Җ [Ljava/lang/String;
      // 13fe: iload 0
      // 13ff: aaload
      // 1400: ldc2_w 6864509438361831577
      // 1403: lload 2
      // 1404: pop2
      // 1405: pop2
      // 1406: checkcast java/lang/String
      // 1409: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 140c: pop
      // 140d: aload 4
      // 140f: ifnull 1a65
      // 1412: iload 6
      // 1414: aload 4
      // 1416: ifnonnull 14b2
      // 1419: goto 1429
      // 141c: ldc2_w 6863908038213328832
      // 141f: lload 2
      // 1420: pop2
      // 1421: pop2
      // 1422: checkcast java/lang/Throwable
      // 1425: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1428: athrow
      // 1429: sipush 13039
      // 142c: ldc2_w 2393090309931525673
      // 142f: lload 2
      // 1430: lxor
      // 1431: invokedynamic j (IJ)I bsm=org/rusherhack/client/impl/Module_228DA0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1436: bipush 1
      // 1437: dup
      // 1438: pop2
      // 1439: goto 1449
      // 143c: ldc2_w 6863908038213328832
      // 143f: lload 2
      // 1440: pop2
      // 1441: pop2
      // 1442: checkcast java/lang/Throwable
      // 1445: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1448: athrow
      // 1449: if_icmpeq 1486
      // 144c: iload 6
      // 144e: sipush 10862
      // 1451: ldc2_w 412105558123347621
      // 1454: lload 2
      // 1455: lxor
      // 1456: invokedynamic j (IJ)I bsm=org/rusherhack/client/impl/Module_228DA0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 145b: bipush 1
      // 145c: dup
      // 145d: pop2
      // 145e: aload 4
      // 1460: ifnonnull 14f5
      // 1463: goto 1473
      // 1466: ldc2_w 6863908038213328832
      // 1469: lload 2
      // 146a: pop2
      // 146b: pop2
      // 146c: checkcast java/lang/Throwable
      // 146f: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1472: athrow
      // 1473: if_icmpne 14d3
      // 1476: goto 1486
      // 1479: ldc2_w 6863908038213328832
      // 147c: lload 2
      // 147d: pop2
      // 147e: pop2
      // 147f: checkcast java/lang/Throwable
      // 1482: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1485: athrow
      // 1486: new java/util/Random
      // 1489: dup
      // 148a: invokespecial java/util/Random.<init> ()V
      // 148d: aload 5
      // 148f: ldc2_w 6880526463460229035
      // 1492: lload 2
      // 1493: pop2
      // 1494: pop2
      // 1495: getfield org/rusherhack/client/impl/Module_228DA0.ή [Ljava/lang/String;
      // 1498: arraylength
      // 1499: ldc2_w 6864917317979837154
      // 149c: lload 2
      // 149d: pop2
      // 149e: pop2
      // 149f: invokevirtual java/util/Random.nextInt (I)I
      // 14a2: goto 14b2
      // 14a5: ldc2_w 6863908038213328832
      // 14a8: lload 2
      // 14a9: pop2
      // 14aa: pop2
      // 14ab: checkcast java/lang/Throwable
      // 14ae: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 14b1: athrow
      // 14b2: istore 0
      // 14b3: aload 1
      // 14b4: aload 5
      // 14b6: ldc2_w 6880526463460229035
      // 14b9: lload 2
      // 14ba: pop2
      // 14bb: pop2
      // 14bc: getfield org/rusherhack/client/impl/Module_228DA0.ή [Ljava/lang/String;
      // 14bf: iload 0
      // 14c0: aaload
      // 14c1: ldc2_w 6864509438361831577
      // 14c4: lload 2
      // 14c5: pop2
      // 14c6: pop2
      // 14c7: checkcast java/lang/String
      // 14ca: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 14cd: pop
      // 14ce: aload 4
      // 14d0: ifnull 1a65
      // 14d3: iload 6
      // 14d5: sipush 15511
      // 14d8: ldc2_w 7141715983252383833
      // 14db: lload 2
      // 14dc: lxor
      // 14dd: invokedynamic j (IJ)I bsm=org/rusherhack/client/impl/Module_228DA0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14e2: bipush 1
      // 14e3: dup
      // 14e4: pop2
      // 14e5: goto 14f5
      // 14e8: ldc2_w 6863908038213328832
      // 14eb: lload 2
      // 14ec: pop2
      // 14ed: pop2
      // 14ee: checkcast java/lang/Throwable
      // 14f1: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 14f4: athrow
      // 14f5: aload 4
      // 14f7: ifnonnull 156c
      // 14fa: if_icmpne 154a
      // 14fd: goto 150d
      // 1500: ldc2_w 6863908038213328832
      // 1503: lload 2
      // 1504: pop2
      // 1505: pop2
      // 1506: checkcast java/lang/Throwable
      // 1509: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 150c: athrow
      // 150d: new java/util/Random
      // 1510: dup
      // 1511: invokespecial java/util/Random.<init> ()V
      // 1514: aload 5
      // 1516: ldc2_w 6863781967545550015
      // 1519: lload 2
      // 151a: pop2
      // 151b: pop2
      // 151c: getfield org/rusherhack/client/impl/Module_228DA0.ĺ [Ljava/lang/String;
      // 151f: arraylength
      // 1520: ldc2_w 6864917317979837154
      // 1523: lload 2
      // 1524: pop2
      // 1525: pop2
      // 1526: invokevirtual java/util/Random.nextInt (I)I
      // 1529: istore 0
      // 152a: aload 1
      // 152b: aload 5
      // 152d: ldc2_w 6863781967545550015
      // 1530: lload 2
      // 1531: pop2
      // 1532: pop2
      // 1533: getfield org/rusherhack/client/impl/Module_228DA0.ĺ [Ljava/lang/String;
      // 1536: iload 0
      // 1537: aaload
      // 1538: ldc2_w 6864509438361831577
      // 153b: lload 2
      // 153c: pop2
      // 153d: pop2
      // 153e: checkcast java/lang/String
      // 1541: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 1544: pop
      // 1545: aload 4
      // 1547: ifnull 1a65
      // 154a: iload 6
      // 154c: sipush 2808
      // 154f: ldc2_w 5867835085113875982
      // 1552: lload 2
      // 1553: lxor
      // 1554: invokedynamic j (IJ)I bsm=org/rusherhack/client/impl/Module_228DA0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1559: bipush 1
      // 155a: dup
      // 155b: pop2
      // 155c: goto 156c
      // 155f: ldc2_w 6863908038213328832
      // 1562: lload 2
      // 1563: pop2
      // 1564: pop2
      // 1565: checkcast java/lang/Throwable
      // 1568: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 156b: athrow
      // 156c: aload 4
      // 156e: ifnonnull 15e3
      // 1571: if_icmpne 15c1
      // 1574: goto 1584
      // 1577: ldc2_w 6863908038213328832
      // 157a: lload 2
      // 157b: pop2
      // 157c: pop2
      // 157d: checkcast java/lang/Throwable
      // 1580: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1583: athrow
      // 1584: new java/util/Random
      // 1587: dup
      // 1588: invokespecial java/util/Random.<init> ()V
      // 158b: aload 5
      // 158d: ldc2_w 6878226366849985288
      // 1590: lload 2
      // 1591: pop2
      // 1592: pop2
      // 1593: getfield org/rusherhack/client/impl/Module_228DA0.ϻ [Ljava/lang/String;
      // 1596: arraylength
      // 1597: ldc2_w 6864917317979837154
      // 159a: lload 2
      // 159b: pop2
      // 159c: pop2
      // 159d: invokevirtual java/util/Random.nextInt (I)I
      // 15a0: istore 0
      // 15a1: aload 1
      // 15a2: aload 5
      // 15a4: ldc2_w 6878226366849985288
      // 15a7: lload 2
      // 15a8: pop2
      // 15a9: pop2
      // 15aa: getfield org/rusherhack/client/impl/Module_228DA0.ϻ [Ljava/lang/String;
      // 15ad: iload 0
      // 15ae: aaload
      // 15af: ldc2_w 6864509438361831577
      // 15b2: lload 2
      // 15b3: pop2
      // 15b4: pop2
      // 15b5: checkcast java/lang/String
      // 15b8: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 15bb: pop
      // 15bc: aload 4
      // 15be: ifnull 1a65
      // 15c1: iload 6
      // 15c3: sipush 30279
      // 15c6: ldc2_w 8502980061884555959
      // 15c9: lload 2
      // 15ca: lxor
      // 15cb: invokedynamic j (IJ)I bsm=org/rusherhack/client/impl/Module_228DA0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15d0: bipush 1
      // 15d1: dup
      // 15d2: pop2
      // 15d3: goto 15e3
      // 15d6: ldc2_w 6863908038213328832
      // 15d9: lload 2
      // 15da: pop2
      // 15db: pop2
      // 15dc: checkcast java/lang/Throwable
      // 15df: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 15e2: athrow
      // 15e3: aload 4
      // 15e5: ifnonnull 165a
      // 15e8: if_icmpne 1638
      // 15eb: goto 15fb
      // 15ee: ldc2_w 6863908038213328832
      // 15f1: lload 2
      // 15f2: pop2
      // 15f3: pop2
      // 15f4: checkcast java/lang/Throwable
      // 15f7: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 15fa: athrow
      // 15fb: new java/util/Random
      // 15fe: dup
      // 15ff: invokespecial java/util/Random.<init> ()V
      // 1602: aload 5
      // 1604: ldc2_w 6879781749712262359
      // 1607: lload 2
      // 1608: pop2
      // 1609: pop2
      // 160a: getfield org/rusherhack/client/impl/Module_228DA0.Л [Ljava/lang/String;
      // 160d: arraylength
      // 160e: ldc2_w 6864917317979837154
      // 1611: lload 2
      // 1612: pop2
      // 1613: pop2
      // 1614: invokevirtual java/util/Random.nextInt (I)I
      // 1617: istore 0
      // 1618: aload 1
      // 1619: aload 5
      // 161b: ldc2_w 6879781749712262359
      // 161e: lload 2
      // 161f: pop2
      // 1620: pop2
      // 1621: getfield org/rusherhack/client/impl/Module_228DA0.Л [Ljava/lang/String;
      // 1624: iload 0
      // 1625: aaload
      // 1626: ldc2_w 6864509438361831577
      // 1629: lload 2
      // 162a: pop2
      // 162b: pop2
      // 162c: checkcast java/lang/String
      // 162f: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 1632: pop
      // 1633: aload 4
      // 1635: ifnull 1a65
      // 1638: iload 6
      // 163a: sipush 13610
      // 163d: ldc2_w 1361843954079195609
      // 1640: lload 2
      // 1641: lxor
      // 1642: invokedynamic j (IJ)I bsm=org/rusherhack/client/impl/Module_228DA0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1647: bipush 1
      // 1648: dup
      // 1649: pop2
      // 164a: goto 165a
      // 164d: ldc2_w 6863908038213328832
      // 1650: lload 2
      // 1651: pop2
      // 1652: pop2
      // 1653: checkcast java/lang/Throwable
      // 1656: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1659: athrow
      // 165a: aload 4
      // 165c: ifnonnull 16d1
      // 165f: if_icmpne 16af
      // 1662: goto 1672
      // 1665: ldc2_w 6863908038213328832
      // 1668: lload 2
      // 1669: pop2
      // 166a: pop2
      // 166b: checkcast java/lang/Throwable
      // 166e: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1671: athrow
      // 1672: new java/util/Random
      // 1675: dup
      // 1676: invokespecial java/util/Random.<init> ()V
      // 1679: aload 5
      // 167b: ldc2_w 6877524490888984418
      // 167e: lload 2
      // 167f: pop2
      // 1680: pop2
      // 1681: getfield org/rusherhack/client/impl/Module_228DA0.Ĺ [Ljava/lang/String;
      // 1684: arraylength
      // 1685: ldc2_w 6864917317979837154
      // 1688: lload 2
      // 1689: pop2
      // 168a: pop2
      // 168b: invokevirtual java/util/Random.nextInt (I)I
      // 168e: istore 0
      // 168f: aload 1
      // 1690: aload 5
      // 1692: ldc2_w 6877524490888984418
      // 1695: lload 2
      // 1696: pop2
      // 1697: pop2
      // 1698: getfield org/rusherhack/client/impl/Module_228DA0.Ĺ [Ljava/lang/String;
      // 169b: iload 0
      // 169c: aaload
      // 169d: ldc2_w 6864509438361831577
      // 16a0: lload 2
      // 16a1: pop2
      // 16a2: pop2
      // 16a3: checkcast java/lang/String
      // 16a6: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 16a9: pop
      // 16aa: aload 4
      // 16ac: ifnull 1a65
      // 16af: iload 6
      // 16b1: sipush 6319
      // 16b4: ldc2_w 6176899574119713798
      // 16b7: lload 2
      // 16b8: lxor
      // 16b9: invokedynamic j (IJ)I bsm=org/rusherhack/client/impl/Module_228DA0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16be: bipush 1
      // 16bf: dup
      // 16c0: pop2
      // 16c1: goto 16d1
      // 16c4: ldc2_w 6863908038213328832
      // 16c7: lload 2
      // 16c8: pop2
      // 16c9: pop2
      // 16ca: checkcast java/lang/Throwable
      // 16cd: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 16d0: athrow
      // 16d1: aload 4
      // 16d3: ifnonnull 1748
      // 16d6: if_icmpne 1726
      // 16d9: goto 16e9
      // 16dc: ldc2_w 6863908038213328832
      // 16df: lload 2
      // 16e0: pop2
      // 16e1: pop2
      // 16e2: checkcast java/lang/Throwable
      // 16e5: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 16e8: athrow
      // 16e9: new java/util/Random
      // 16ec: dup
      // 16ed: invokespecial java/util/Random.<init> ()V
      // 16f0: aload 5
      // 16f2: ldc2_w 6863535054880370169
      // 16f5: lload 2
      // 16f6: pop2
      // 16f7: pop2
      // 16f8: getfield org/rusherhack/client/impl/Module_228DA0.Ε [Ljava/lang/String;
      // 16fb: arraylength
      // 16fc: ldc2_w 6864917317979837154
      // 16ff: lload 2
      // 1700: pop2
      // 1701: pop2
      // 1702: invokevirtual java/util/Random.nextInt (I)I
      // 1705: istore 0
      // 1706: aload 1
      // 1707: aload 5
      // 1709: ldc2_w 6863535054880370169
      // 170c: lload 2
      // 170d: pop2
      // 170e: pop2
      // 170f: getfield org/rusherhack/client/impl/Module_228DA0.Ε [Ljava/lang/String;
      // 1712: iload 0
      // 1713: aaload
      // 1714: ldc2_w 6864509438361831577
      // 1717: lload 2
      // 1718: pop2
      // 1719: pop2
      // 171a: checkcast java/lang/String
      // 171d: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 1720: pop
      // 1721: aload 4
      // 1723: ifnull 1a65
      // 1726: iload 6
      // 1728: sipush 16047
      // 172b: ldc2_w 4694455392274999916
      // 172e: lload 2
      // 172f: lxor
      // 1730: invokedynamic j (IJ)I bsm=org/rusherhack/client/impl/Module_228DA0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1735: bipush 1
      // 1736: dup
      // 1737: pop2
      // 1738: goto 1748
      // 173b: ldc2_w 6863908038213328832
      // 173e: lload 2
      // 173f: pop2
      // 1740: pop2
      // 1741: checkcast java/lang/Throwable
      // 1744: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1747: athrow
      // 1748: aload 4
      // 174a: ifnonnull 17bf
      // 174d: if_icmpne 179d
      // 1750: goto 1760
      // 1753: ldc2_w 6863908038213328832
      // 1756: lload 2
      // 1757: pop2
      // 1758: pop2
      // 1759: checkcast java/lang/Throwable
      // 175c: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 175f: athrow
      // 1760: new java/util/Random
      // 1763: dup
      // 1764: invokespecial java/util/Random.<init> ()V
      // 1767: aload 5
      // 1769: ldc2_w 6879129759204958400
      // 176c: lload 2
      // 176d: pop2
      // 176e: pop2
      // 176f: getfield org/rusherhack/client/impl/Module_228DA0.œ [Ljava/lang/String;
      // 1772: arraylength
      // 1773: ldc2_w 6864917317979837154
      // 1776: lload 2
      // 1777: pop2
      // 1778: pop2
      // 1779: invokevirtual java/util/Random.nextInt (I)I
      // 177c: istore 0
      // 177d: aload 1
      // 177e: aload 5
      // 1780: ldc2_w 6879129759204958400
      // 1783: lload 2
      // 1784: pop2
      // 1785: pop2
      // 1786: getfield org/rusherhack/client/impl/Module_228DA0.œ [Ljava/lang/String;
      // 1789: iload 0
      // 178a: aaload
      // 178b: ldc2_w 6864509438361831577
      // 178e: lload 2
      // 178f: pop2
      // 1790: pop2
      // 1791: checkcast java/lang/String
      // 1794: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 1797: pop
      // 1798: aload 4
      // 179a: ifnull 1a65
      // 179d: iload 6
      // 179f: sipush 26875
      // 17a2: ldc2_w 972556481559837753
      // 17a5: lload 2
      // 17a6: lxor
      // 17a7: invokedynamic j (IJ)I bsm=org/rusherhack/client/impl/Module_228DA0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17ac: bipush 1
      // 17ad: dup
      // 17ae: pop2
      // 17af: goto 17bf
      // 17b2: ldc2_w 6863908038213328832
      // 17b5: lload 2
      // 17b6: pop2
      // 17b7: pop2
      // 17b8: checkcast java/lang/Throwable
      // 17bb: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 17be: athrow
      // 17bf: aload 4
      // 17c1: ifnonnull 1836
      // 17c4: if_icmpne 1814
      // 17c7: goto 17d7
      // 17ca: ldc2_w 6863908038213328832
      // 17cd: lload 2
      // 17ce: pop2
      // 17cf: pop2
      // 17d0: checkcast java/lang/Throwable
      // 17d3: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 17d6: athrow
      // 17d7: new java/util/Random
      // 17da: dup
      // 17db: invokespecial java/util/Random.<init> ()V
      // 17de: aload 5
      // 17e0: ldc2_w 6878863790612905523
      // 17e3: lload 2
      // 17e4: pop2
      // 17e5: pop2
      // 17e6: getfield org/rusherhack/client/impl/Module_228DA0.Ő [Ljava/lang/String;
      // 17e9: arraylength
      // 17ea: ldc2_w 6864917317979837154
      // 17ed: lload 2
      // 17ee: pop2
      // 17ef: pop2
      // 17f0: invokevirtual java/util/Random.nextInt (I)I
      // 17f3: istore 0
      // 17f4: aload 1
      // 17f5: aload 5
      // 17f7: ldc2_w 6878863790612905523
      // 17fa: lload 2
      // 17fb: pop2
      // 17fc: pop2
      // 17fd: getfield org/rusherhack/client/impl/Module_228DA0.Ő [Ljava/lang/String;
      // 1800: iload 0
      // 1801: aaload
      // 1802: ldc2_w 6864509438361831577
      // 1805: lload 2
      // 1806: pop2
      // 1807: pop2
      // 1808: checkcast java/lang/String
      // 180b: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 180e: pop
      // 180f: aload 4
      // 1811: ifnull 1a65
      // 1814: iload 6
      // 1816: sipush 12971
      // 1819: ldc2_w 7875059925000021578
      // 181c: lload 2
      // 181d: lxor
      // 181e: invokedynamic j (IJ)I bsm=org/rusherhack/client/impl/Module_228DA0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1823: bipush 1
      // 1824: dup
      // 1825: pop2
      // 1826: goto 1836
      // 1829: ldc2_w 6863908038213328832
      // 182c: lload 2
      // 182d: pop2
      // 182e: pop2
      // 182f: checkcast java/lang/Throwable
      // 1832: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1835: athrow
      // 1836: aload 4
      // 1838: ifnonnull 18ad
      // 183b: if_icmpne 188b
      // 183e: goto 184e
      // 1841: ldc2_w 6863908038213328832
      // 1844: lload 2
      // 1845: pop2
      // 1846: pop2
      // 1847: checkcast java/lang/Throwable
      // 184a: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 184d: athrow
      // 184e: new java/util/Random
      // 1851: dup
      // 1852: invokespecial java/util/Random.<init> ()V
      // 1855: aload 5
      // 1857: ldc2_w 6878701990620413898
      // 185a: lload 2
      // 185b: pop2
      // 185c: pop2
      // 185d: getfield org/rusherhack/client/impl/Module_228DA0.Ž [Ljava/lang/String;
      // 1860: arraylength
      // 1861: ldc2_w 6864917317979837154
      // 1864: lload 2
      // 1865: pop2
      // 1866: pop2
      // 1867: invokevirtual java/util/Random.nextInt (I)I
      // 186a: istore 0
      // 186b: aload 1
      // 186c: aload 5
      // 186e: ldc2_w 6878701990620413898
      // 1871: lload 2
      // 1872: pop2
      // 1873: pop2
      // 1874: getfield org/rusherhack/client/impl/Module_228DA0.Ž [Ljava/lang/String;
      // 1877: iload 0
      // 1878: aaload
      // 1879: ldc2_w 6864509438361831577
      // 187c: lload 2
      // 187d: pop2
      // 187e: pop2
      // 187f: checkcast java/lang/String
      // 1882: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 1885: pop
      // 1886: aload 4
      // 1888: ifnull 1a65
      // 188b: iload 6
      // 188d: sipush 7603
      // 1890: ldc2_w 2161914707949439302
      // 1893: lload 2
      // 1894: lxor
      // 1895: invokedynamic j (IJ)I bsm=org/rusherhack/client/impl/Module_228DA0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 189a: bipush 1
      // 189b: dup
      // 189c: pop2
      // 189d: goto 18ad
      // 18a0: ldc2_w 6863908038213328832
      // 18a3: lload 2
      // 18a4: pop2
      // 18a5: pop2
      // 18a6: checkcast java/lang/Throwable
      // 18a9: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 18ac: athrow
      // 18ad: aload 4
      // 18af: ifnonnull 1924
      // 18b2: if_icmpne 1902
      // 18b5: goto 18c5
      // 18b8: ldc2_w 6863908038213328832
      // 18bb: lload 2
      // 18bc: pop2
      // 18bd: pop2
      // 18be: checkcast java/lang/Throwable
      // 18c1: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 18c4: athrow
      // 18c5: new java/util/Random
      // 18c8: dup
      // 18c9: invokespecial java/util/Random.<init> ()V
      // 18cc: aload 5
      // 18ce: ldc2_w 6880945134109914516
      // 18d1: lload 2
      // 18d2: pop2
      // 18d3: pop2
      // 18d4: getfield org/rusherhack/client/impl/Module_228DA0.ɀ [Ljava/lang/String;
      // 18d7: arraylength
      // 18d8: ldc2_w 6864917317979837154
      // 18db: lload 2
      // 18dc: pop2
      // 18dd: pop2
      // 18de: invokevirtual java/util/Random.nextInt (I)I
      // 18e1: istore 0
      // 18e2: aload 1
      // 18e3: aload 5
      // 18e5: ldc2_w 6880945134109914516
      // 18e8: lload 2
      // 18e9: pop2
      // 18ea: pop2
      // 18eb: getfield org/rusherhack/client/impl/Module_228DA0.ɀ [Ljava/lang/String;
      // 18ee: iload 0
      // 18ef: aaload
      // 18f0: ldc2_w 6864509438361831577
      // 18f3: lload 2
      // 18f4: pop2
      // 18f5: pop2
      // 18f6: checkcast java/lang/String
      // 18f9: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 18fc: pop
      // 18fd: aload 4
      // 18ff: ifnull 1a65
      // 1902: iload 6
      // 1904: sipush 28827
      // 1907: ldc2_w 7392254535138649204
      // 190a: lload 2
      // 190b: lxor
      // 190c: invokedynamic j (IJ)I bsm=org/rusherhack/client/impl/Module_228DA0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1911: bipush 1
      // 1912: dup
      // 1913: pop2
      // 1914: goto 1924
      // 1917: ldc2_w 6863908038213328832
      // 191a: lload 2
      // 191b: pop2
      // 191c: pop2
      // 191d: checkcast java/lang/Throwable
      // 1920: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1923: athrow
      // 1924: aload 4
      // 1926: ifnonnull 199b
      // 1929: if_icmpne 1979
      // 192c: goto 193c
      // 192f: ldc2_w 6863908038213328832
      // 1932: lload 2
      // 1933: pop2
      // 1934: pop2
      // 1935: checkcast java/lang/Throwable
      // 1938: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 193b: athrow
      // 193c: new java/util/Random
      // 193f: dup
      // 1940: invokespecial java/util/Random.<init> ()V
      // 1943: aload 5
      // 1945: ldc2_w 6880673011959971509
      // 1948: lload 2
      // 1949: pop2
      // 194a: pop2
      // 194b: getfield org/rusherhack/client/impl/Module_228DA0.ո [Ljava/lang/String;
      // 194e: arraylength
      // 194f: ldc2_w 6864917317979837154
      // 1952: lload 2
      // 1953: pop2
      // 1954: pop2
      // 1955: invokevirtual java/util/Random.nextInt (I)I
      // 1958: istore 0
      // 1959: aload 1
      // 195a: aload 5
      // 195c: ldc2_w 6880673011959971509
      // 195f: lload 2
      // 1960: pop2
      // 1961: pop2
      // 1962: getfield org/rusherhack/client/impl/Module_228DA0.ո [Ljava/lang/String;
      // 1965: iload 0
      // 1966: aaload
      // 1967: ldc2_w 6864509438361831577
      // 196a: lload 2
      // 196b: pop2
      // 196c: pop2
      // 196d: checkcast java/lang/String
      // 1970: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 1973: pop
      // 1974: aload 4
      // 1976: ifnull 1a65
      // 1979: iload 6
      // 197b: sipush 4400
      // 197e: ldc2_w 5379158190063175141
      // 1981: lload 2
      // 1982: lxor
      // 1983: invokedynamic j (IJ)I bsm=org/rusherhack/client/impl/Module_228DA0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1988: bipush 1
      // 1989: dup
      // 198a: pop2
      // 198b: goto 199b
      // 198e: ldc2_w 6863908038213328832
      // 1991: lload 2
      // 1992: pop2
      // 1993: pop2
      // 1994: checkcast java/lang/Throwable
      // 1997: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 199a: athrow
      // 199b: aload 4
      // 199d: ifnonnull 1a27
      // 19a0: if_icmpne 19f0
      // 19a3: goto 19b3
      // 19a6: ldc2_w 6863908038213328832
      // 19a9: lload 2
      // 19aa: pop2
      // 19ab: pop2
      // 19ac: checkcast java/lang/Throwable
      // 19af: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 19b2: athrow
      // 19b3: new java/util/Random
      // 19b6: dup
      // 19b7: invokespecial java/util/Random.<init> ()V
      // 19ba: aload 5
      // 19bc: ldc2_w 6877687447860166484
      // 19bf: lload 2
      // 19c0: pop2
      // 19c1: pop2
      // 19c2: getfield org/rusherhack/client/impl/Module_228DA0.Ԛ [Ljava/lang/String;
      // 19c5: arraylength
      // 19c6: ldc2_w 6864917317979837154
      // 19c9: lload 2
      // 19ca: pop2
      // 19cb: pop2
      // 19cc: invokevirtual java/util/Random.nextInt (I)I
      // 19cf: istore 0
      // 19d0: aload 1
      // 19d1: aload 5
      // 19d3: ldc2_w 6877687447860166484
      // 19d6: lload 2
      // 19d7: pop2
      // 19d8: pop2
      // 19d9: getfield org/rusherhack/client/impl/Module_228DA0.Ԛ [Ljava/lang/String;
      // 19dc: iload 0
      // 19dd: aaload
      // 19de: ldc2_w 6864509438361831577
      // 19e1: lload 2
      // 19e2: pop2
      // 19e3: pop2
      // 19e4: checkcast java/lang/String
      // 19e7: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 19ea: pop
      // 19eb: aload 4
      // 19ed: ifnull 1a65
      // 19f0: iload 6
      // 19f2: aload 4
      // 19f4: ifnonnull 1a6a
      // 19f7: goto 1a07
      // 19fa: ldc2_w 6863908038213328832
      // 19fd: lload 2
      // 19fe: pop2
      // 19ff: pop2
      // 1a00: checkcast java/lang/Throwable
      // 1a03: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1a06: athrow
      // 1a07: sipush 6244
      // 1a0a: ldc2_w 1484711547609271449
      // 1a0d: lload 2
      // 1a0e: lxor
      // 1a0f: invokedynamic j (IJ)I bsm=org/rusherhack/client/impl/Module_228DA0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a14: bipush 1
      // 1a15: dup
      // 1a16: pop2
      // 1a17: goto 1a27
      // 1a1a: ldc2_w 6863908038213328832
      // 1a1d: lload 2
      // 1a1e: pop2
      // 1a1f: pop2
      // 1a20: checkcast java/lang/Throwable
      // 1a23: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1a26: athrow
      // 1a27: if_icmpne 1a65
      // 1a2a: new java/util/Random
      // 1a2d: dup
      // 1a2e: invokespecial java/util/Random.<init> ()V
      // 1a31: aload 5
      // 1a33: ldc2_w 6879570978831540606
      // 1a36: lload 2
      // 1a37: pop2
      // 1a38: pop2
      // 1a39: getfield org/rusherhack/client/impl/Module_228DA0.C [Ljava/lang/String;
      // 1a3c: arraylength
      // 1a3d: ldc2_w 6864917317979837154
      // 1a40: lload 2
      // 1a41: pop2
      // 1a42: pop2
      // 1a43: invokevirtual java/util/Random.nextInt (I)I
      // 1a46: istore 0
      // 1a47: aload 1
      // 1a48: aload 5
      // 1a4a: ldc2_w 6879570978831540606
      // 1a4d: lload 2
      // 1a4e: pop2
      // 1a4f: pop2
      // 1a50: getfield org/rusherhack/client/impl/Module_228DA0.C [Ljava/lang/String;
      // 1a53: iload 0
      // 1a54: aaload
      // 1a55: ldc2_w 6864509438361831577
      // 1a58: lload 2
      // 1a59: pop2
      // 1a5a: pop2
      // 1a5b: checkcast java/lang/String
      // 1a5e: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 1a61: pop
      // 1a62: goto 1a65
      // 1a65: iinc 7 1
      // 1a68: iload 7
      // 1a6a: goto 0118
      // 1a6d: aload 1
      // 1a6e: ldc2_w 6863973326283514755
      // 1a71: lload 2
      // 1a72: pop2
      // 1a73: pop2
      // 1a74: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 1a77: goto 29fa
      // 1a7a: new java/lang/StringBuilder
      // 1a7d: dup
      // 1a7e: invokespecial java/lang/StringBuilder.<init> ()V
      // 1a81: astore 1
      // 1a82: aload 8
      // 1a84: ldc2_w 6879880552338445870
      // 1a87: lload 2
      // 1a88: pop2
      // 1a89: pop2
      // 1a8a: invokevirtual java/lang/String.toCharArray ()[C
      // 1a8d: dup
      // 1a8e: astore 7
      // 1a90: arraylength
      // 1a91: istore 6
      // 1a93: bipush 5
      // 1a94: bipush 3
      // 1a95: ishr
      // 1a96: bipush 1
      // 1a97: dup
      // 1a98: pop2
      // 1a99: dup
      // 1a9a: istore 0
      // 1a9b: iload 6
      // 1a9d: if_icmpge 1bb7
      // 1aa0: aload 7
      // 1aa2: iload 0
      // 1aa3: caload
      // 1aa4: dup
      // 1aa5: istore 9
      // 1aa7: sipush 2208
      // 1aaa: ldc2_w 7165153933212474490
      // 1aad: lload 2
      // 1aae: lxor
      // 1aaf: invokedynamic j (IJ)I bsm=org/rusherhack/client/impl/Module_228DA0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ab4: bipush 1
      // 1ab5: dup
      // 1ab6: pop2
      // 1ab7: aload 4
      // 1ab9: ifnonnull 1b06
      // 1abc: if_icmplt 1b93
      // 1abf: goto 1acf
      // 1ac2: ldc2_w 6863908038213328832
      // 1ac5: lload 2
      // 1ac6: pop2
      // 1ac7: pop2
      // 1ac8: checkcast java/lang/Throwable
      // 1acb: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1ace: athrow
      // 1acf: iload 9
      // 1ad1: aload 4
      // 1ad3: ifnonnull 1b4a
      // 1ad6: goto 1ae6
      // 1ad9: ldc2_w 6863908038213328832
      // 1adc: lload 2
      // 1add: pop2
      // 1ade: pop2
      // 1adf: checkcast java/lang/Throwable
      // 1ae2: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1ae5: athrow
      // 1ae6: sipush 19021
      // 1ae9: ldc2_w 2643961837505126051
      // 1aec: lload 2
      // 1aed: lxor
      // 1aee: invokedynamic j (IJ)I bsm=org/rusherhack/client/impl/Module_228DA0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1af3: bipush 1
      // 1af4: dup
      // 1af5: pop2
      // 1af6: goto 1b06
      // 1af9: ldc2_w 6863908038213328832
      // 1afc: lload 2
      // 1afd: pop2
      // 1afe: pop2
      // 1aff: checkcast java/lang/Throwable
      // 1b02: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1b05: athrow
      // 1b06: if_icmpgt 1b93
      // 1b09: sipush 28005
      // 1b0c: ldc2_w 1262075165263706946
      // 1b0f: lload 2
      // 1b10: lxor
      // 1b11: pop2
      // 1b12: pop
      // 1b13: ldc_w "(){}[]|"
      // 1b16: ldc2_w 6878554751651925082
      // 1b19: lload 2
      // 1b1a: pop2
      // 1b1b: pop2
      // 1b1c: checkcast java/lang/String
      // 1b1f: pop
      // 1b20: ldc_w "(){}[]|"
      // 1b23: iload 9
      // 1b25: ldc2_w 6880251675385414864
      // 1b28: lload 2
      // 1b29: pop2
      // 1b2a: pop2
      // 1b2b: invokestatic java/lang/Character.toString (C)Ljava/lang/String;
      // 1b2e: ldc2_w 6864669581519165003
      // 1b31: lload 2
      // 1b32: pop2
      // 1b33: pop2
      // 1b34: checkcast java/lang/CharSequence
      // 1b37: invokevirtual java/lang/String.contains (Ljava/lang/CharSequence;)Z
      // 1b3a: goto 1b4a
      // 1b3d: ldc2_w 6863908038213328832
      // 1b40: lload 2
      // 1b41: pop2
      // 1b42: pop2
      // 1b43: checkcast java/lang/Throwable
      // 1b46: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1b49: athrow
      // 1b4a: ifne 1b93
      // 1b4d: new java/lang/String
      // 1b50: aload 1
      // 1b51: dup_x1
      // 1b52: dup
      // 1b53: pop2
      // 1b54: dup
      // 1b55: iload 9
      // 1b57: sipush 8556
      // 1b5a: ldc2_w 8341086204583245249
      // 1b5d: lload 2
      // 1b5e: lxor
      // 1b5f: invokedynamic j (IJ)I bsm=org/rusherhack/client/impl/Module_228DA0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b64: iadd
      // 1b65: ldc2_w 6880875781462072084
      // 1b68: lload 2
      // 1b69: pop2
      // 1b6a: pop2
      // 1b6b: invokestatic java/lang/Character.toChars (I)[C
      // 1b6e: invokespecial java/lang/String.<init> ([C)V
      // 1b71: ldc2_w 6864509438361831577
      // 1b74: lload 2
      // 1b75: pop2
      // 1b76: pop2
      // 1b77: checkcast java/lang/String
      // 1b7a: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 1b7d: pop
      // 1b7e: aload 4
      // 1b80: ifnull 1bb0
      // 1b83: goto 1b93
      // 1b86: ldc2_w 6863908038213328832
      // 1b89: lload 2
      // 1b8a: pop2
      // 1b8b: pop2
      // 1b8c: checkcast java/lang/Throwable
      // 1b8f: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1b92: athrow
      // 1b93: aload 1
      // 1b94: iload 9
      // 1b96: ldc2_w 6864818140005110228
      // 1b99: lload 2
      // 1b9a: pop2
      // 1b9b: pop2
      // 1b9c: invokevirtual java/lang/StringBuilder.append (C)Ljava/lang/StringBuilder;
      // 1b9f: pop
      // 1ba0: goto 1bb0
      // 1ba3: ldc2_w 6863908038213328832
      // 1ba6: lload 2
      // 1ba7: pop2
      // 1ba8: pop2
      // 1ba9: checkcast java/lang/Throwable
      // 1bac: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1baf: athrow
      // 1bb0: iinc 0 1
      // 1bb3: iload 0
      // 1bb4: goto 1a9b
      // 1bb7: aload 1
      // 1bb8: ldc2_w 6863973326283514755
      // 1bbb: lload 2
      // 1bbc: pop2
      // 1bbd: pop2
      // 1bbe: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 1bc1: goto 29fa
      // 1bc4: aload 8
      // 1bc6: bipush 0
      // 1bc7: ifne 2838
      // 1bca: dup
      // 1bcb: astore 1
      // 1bcc: ldc2_w 6879880552338445870
      // 1bcf: lload 2
      // 1bd0: pop2
      // 1bd1: pop2
      // 1bd2: invokevirtual java/lang/String.toCharArray ()[C
      // 1bd5: astore 7
      // 1bd7: bipush 2
      // 1bd8: bipush 5
      // 1bd9: iand
      // 1bda: bipush 1
      // 1bdb: dup
      // 1bdc: pop2
      // 1bdd: dup
      // 1bde: istore 6
      // 1be0: aload 1
      // 1be1: ldc2_w 6880064158127329550
      // 1be4: lload 2
      // 1be5: pop2
      // 1be6: pop2
      // 1be7: invokevirtual java/lang/String.length ()I
      // 1bea: if_icmpge 1c59
      // 1bed: aload 7
      // 1bef: iload 6
      // 1bf1: dup_x1
      // 1bf2: caload
      // 1bf3: ldc2_w 6864335624691394955
      // 1bf6: lload 2
      // 1bf7: pop2
      // 1bf8: pop2
      // 1bf9: invokestatic java/lang/Character.isUpperCase (C)Z
      // 1bfc: aload 7
      // 1bfe: dup_x2
      // 1bff: swap
      // 1c00: aload 4
      // 1c02: ifnonnull 1c46
      // 1c05: goto 1c15
      // 1c08: ldc2_w 6863908038213328832
      // 1c0b: lload 2
      // 1c0c: pop2
      // 1c0d: pop2
      // 1c0e: checkcast java/lang/Throwable
      // 1c11: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1c14: athrow
      // 1c15: ifeq 1c44
      // 1c18: goto 1c28
      // 1c1b: ldc2_w 6863908038213328832
      // 1c1e: lload 2
      // 1c1f: pop2
      // 1c20: pop2
      // 1c21: checkcast java/lang/Throwable
      // 1c24: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1c27: athrow
      // 1c28: iload 6
      // 1c2a: caload
      // 1c2b: ldc2_w 6877742439356242233
      // 1c2e: lload 2
      // 1c2f: pop2
      // 1c30: pop2
      // 1c31: invokestatic java/lang/Character.toLowerCase (C)C
      // 1c34: goto 1c50
      // 1c37: ldc2_w 6863908038213328832
      // 1c3a: lload 2
      // 1c3b: pop2
      // 1c3c: pop2
      // 1c3d: checkcast java/lang/Throwable
      // 1c40: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1c43: athrow
      // 1c44: iload 6
      // 1c46: caload
      // 1c47: ldc2_w 6878394526915603380
      // 1c4a: lload 2
      // 1c4b: pop2
      // 1c4c: pop2
      // 1c4d: invokestatic java/lang/Character.toUpperCase (C)C
      // 1c50: castore
      // 1c51: iinc 6 2
      // 1c54: iload 6
      // 1c56: goto 1be0
      // 1c59: new java/lang/String
      // 1c5c: dup
      // 1c5d: aload 7
      // 1c5f: invokespecial java/lang/String.<init> ([C)V
      // 1c62: goto 29fa
      // 1c65: aload 8
      // 1c67: ldc_w "I"
      // 1c6a: ldc2_w 6864205407837984459
      // 1c6d: lload 2
      // 1c6e: pop2
      // 1c6f: pop2
      // 1c70: checkcast java/lang/String
      // 1c73: pop
      // 1c74: ldc_w "o"
      // 1c77: ldc "J"
      // 1c79: ldc2_w 6878554751651925082
      // 1c7c: lload 2
      // 1c7d: pop2
      // 1c7e: pop2
      // 1c7f: checkcast java/lang/String
      // 1c82: pop
      // 1c83: ldc "0"
      // 1c85: ldc2_w 6881097532697410768
      // 1c88: lload 2
      // 1c89: pop2
      // 1c8a: pop2
      // 1c8b: checkcast java/lang/CharSequence
      // 1c8e: checkcast java/lang/CharSequence
      // 1c91: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 1c94: ldc "J"
      // 1c96: ldc2_w 6864205407837984459
      // 1c99: lload 2
      // 1c9a: pop2
      // 1c9b: pop2
      // 1c9c: checkcast java/lang/String
      // 1c9f: pop
      // 1ca0: ldc_w "l"
      // 1ca3: ldc_w "K"
      // 1ca6: ldc2_w 6878554751651925082
      // 1ca9: lload 2
      // 1caa: pop2
      // 1cab: pop2
      // 1cac: checkcast java/lang/String
      // 1caf: pop
      // 1cb0: ldc_w "1"
      // 1cb3: ldc2_w 6881097532697410768
      // 1cb6: lload 2
      // 1cb7: pop2
      // 1cb8: pop2
      // 1cb9: checkcast java/lang/CharSequence
      // 1cbc: checkcast java/lang/CharSequence
      // 1cbf: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 1cc2: ldc_w "G"
      // 1cc5: ldc2_w 6864205407837984459
      // 1cc8: lload 2
      // 1cc9: pop2
      // 1cca: pop2
      // 1ccb: checkcast java/lang/String
      // 1cce: pop
      // 1ccf: ldc_w "a"
      // 1cd2: ldc_w "N"
      // 1cd5: ldc2_w 6878554751651925082
      // 1cd8: lload 2
      // 1cd9: pop2
      // 1cda: pop2
      // 1cdb: checkcast java/lang/String
      // 1cde: pop
      // 1cdf: ldc_w "4"
      // 1ce2: ldc2_w 6881097532697410768
      // 1ce5: lload 2
      // 1ce6: pop2
      // 1ce7: pop2
      // 1ce8: checkcast java/lang/CharSequence
      // 1ceb: checkcast java/lang/CharSequence
      // 1cee: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 1cf1: ldc_w "C"
      // 1cf4: ldc2_w 6864205407837984459
      // 1cf7: lload 2
      // 1cf8: pop2
      // 1cf9: pop2
      // 1cfa: checkcast java/lang/String
      // 1cfd: pop
      // 1cfe: ldc_w "e"
      // 1d01: ldc_w "I"
      // 1d04: ldc2_w 6878554751651925082
      // 1d07: lload 2
      // 1d08: pop2
      // 1d09: pop2
      // 1d0a: checkcast java/lang/String
      // 1d0d: pop
      // 1d0e: ldc_w "3"
      // 1d11: ldc2_w 6881097532697410768
      // 1d14: lload 2
      // 1d15: pop2
      // 1d16: pop2
      // 1d17: checkcast java/lang/CharSequence
      // 1d1a: checkcast java/lang/CharSequence
      // 1d1d: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 1d20: ldc_w "O"
      // 1d23: ldc2_w 6864205407837984459
      // 1d26: lload 2
      // 1d27: pop2
      // 1d28: pop2
      // 1d29: checkcast java/lang/String
      // 1d2c: pop
      // 1d2d: ldc_w "i"
      // 1d30: ldc_w "["
      // 1d33: ldc2_w 6878554751651925082
      // 1d36: lload 2
      // 1d37: pop2
      // 1d38: pop2
      // 1d39: checkcast java/lang/String
      // 1d3c: pop
      // 1d3d: ldc_w "!"
      // 1d40: ldc2_w 6881097532697410768
      // 1d43: lload 2
      // 1d44: pop2
      // 1d45: pop2
      // 1d46: checkcast java/lang/CharSequence
      // 1d49: checkcast java/lang/CharSequence
      // 1d4c: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 1d4f: ldc_w "U"
      // 1d52: ldc2_w 6864205407837984459
      // 1d55: lload 2
      // 1d56: pop2
      // 1d57: pop2
      // 1d58: checkcast java/lang/String
      // 1d5b: pop
      // 1d5c: ldc_w "s"
      // 1d5f: ldc_w "^"
      // 1d62: ldc2_w 6878554751651925082
      // 1d65: lload 2
      // 1d66: pop2
      // 1d67: pop2
      // 1d68: checkcast java/lang/String
      // 1d6b: pop
      // 1d6c: ldc_w "$"
      // 1d6f: ldc2_w 6881097532697410768
      // 1d72: lload 2
      // 1d73: pop2
      // 1d74: pop2
      // 1d75: checkcast java/lang/CharSequence
      // 1d78: checkcast java/lang/CharSequence
      // 1d7b: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 1d7e: goto 29fa
      // 1d81: new java/lang/StringBuilder
      // 1d84: dup
      // 1d85: aload 8
      // 1d87: invokespecial java/lang/StringBuilder.<init> (Ljava/lang/String;)V
      // 1d8a: ldc2_w 6864870948243800201
      // 1d8d: lload 2
      // 1d8e: pop2
      // 1d8f: pop2
      // 1d90: invokevirtual java/lang/StringBuilder.reverse ()Ljava/lang/StringBuilder;
      // 1d93: ldc2_w 6863973326283514755
      // 1d96: lload 2
      // 1d97: pop2
      // 1d98: pop2
      // 1d99: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 1d9c: goto 29fa
      // 1d9f: aload 8
      // 1da1: ldc_w "G"
      // 1da4: ldc2_w 6864205407837984459
      // 1da7: lload 2
      // 1da8: pop2
      // 1da9: pop2
      // 1daa: checkcast java/lang/String
      // 1dad: pop
      // 1dae: ldc_w "a"
      // 1db1: ldc_w "⡻"
      // 1db4: ldc2_w 6878554751651925082
      // 1db7: lload 2
      // 1db8: pop2
      // 1db9: pop2
      // 1dba: checkcast java/lang/String
      // 1dbd: pop
      // 1dbe: ldc_w "⠁"
      // 1dc1: ldc2_w 6881097532697410768
      // 1dc4: lload 2
      // 1dc5: pop2
      // 1dc6: pop2
      // 1dc7: checkcast java/lang/CharSequence
      // 1dca: checkcast java/lang/CharSequence
      // 1dcd: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 1dd0: ldc_w "D"
      // 1dd3: ldc2_w 6864205407837984459
      // 1dd6: lload 2
      // 1dd7: pop2
      // 1dd8: pop2
      // 1dd9: checkcast java/lang/String
      // 1ddc: pop
      // 1ddd: ldc_w "b"
      // 1de0: ldc_w "⡹"
      // 1de3: ldc2_w 6878554751651925082
      // 1de6: lload 2
      // 1de7: pop2
      // 1de8: pop2
      // 1de9: checkcast java/lang/String
      // 1dec: pop
      // 1ded: ldc_w "⠃"
      // 1df0: ldc2_w 6881097532697410768
      // 1df3: lload 2
      // 1df4: pop2
      // 1df5: pop2
      // 1df6: checkcast java/lang/CharSequence
      // 1df9: checkcast java/lang/CharSequence
      // 1dfc: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 1dff: ldc_w "E"
      // 1e02: ldc2_w 6864205407837984459
      // 1e05: lload 2
      // 1e06: pop2
      // 1e07: pop2
      // 1e08: checkcast java/lang/String
      // 1e0b: pop
      // 1e0c: ldc_w "c"
      // 1e0f: ldc_w "⡳"
      // 1e12: ldc2_w 6878554751651925082
      // 1e15: lload 2
      // 1e16: pop2
      // 1e17: pop2
      // 1e18: checkcast java/lang/String
      // 1e1b: pop
      // 1e1c: ldc_w "⠉"
      // 1e1f: ldc2_w 6881097532697410768
      // 1e22: lload 2
      // 1e23: pop2
      // 1e24: pop2
      // 1e25: checkcast java/lang/CharSequence
      // 1e28: checkcast java/lang/CharSequence
      // 1e2b: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 1e2e: ldc_w "B"
      // 1e31: ldc2_w 6864205407837984459
      // 1e34: lload 2
      // 1e35: pop2
      // 1e36: pop2
      // 1e37: checkcast java/lang/String
      // 1e3a: pop
      // 1e3b: ldc_w "d"
      // 1e3e: ldc_w "⡣"
      // 1e41: ldc2_w 6878554751651925082
      // 1e44: lload 2
      // 1e45: pop2
      // 1e46: pop2
      // 1e47: checkcast java/lang/String
      // 1e4a: pop
      // 1e4b: ldc_w "⠙"
      // 1e4e: ldc2_w 6881097532697410768
      // 1e51: lload 2
      // 1e52: pop2
      // 1e53: pop2
      // 1e54: checkcast java/lang/CharSequence
      // 1e57: checkcast java/lang/CharSequence
      // 1e5a: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 1e5d: ldc_w "C"
      // 1e60: ldc2_w 6864205407837984459
      // 1e63: lload 2
      // 1e64: pop2
      // 1e65: pop2
      // 1e66: checkcast java/lang/String
      // 1e69: pop
      // 1e6a: ldc_w "e"
      // 1e6d: ldc_w "⡫"
      // 1e70: ldc2_w 6878554751651925082
      // 1e73: lload 2
      // 1e74: pop2
      // 1e75: pop2
      // 1e76: checkcast java/lang/String
      // 1e79: pop
      // 1e7a: ldc_w "⠑"
      // 1e7d: ldc2_w 6881097532697410768
      // 1e80: lload 2
      // 1e81: pop2
      // 1e82: pop2
      // 1e83: checkcast java/lang/CharSequence
      // 1e86: checkcast java/lang/CharSequence
      // 1e89: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 1e8c: ldc_w "@"
      // 1e8f: ldc2_w 6864205407837984459
      // 1e92: lload 2
      // 1e93: pop2
      // 1e94: pop2
      // 1e95: checkcast java/lang/String
      // 1e98: pop
      // 1e99: ldc_w "f"
      // 1e9c: ldc_w "⡱"
      // 1e9f: ldc2_w 6878554751651925082
      // 1ea2: lload 2
      // 1ea3: pop2
      // 1ea4: pop2
      // 1ea5: checkcast java/lang/String
      // 1ea8: pop
      // 1ea9: ldc_w "⠋"
      // 1eac: ldc2_w 6881097532697410768
      // 1eaf: lload 2
      // 1eb0: pop2
      // 1eb1: pop2
      // 1eb2: checkcast java/lang/CharSequence
      // 1eb5: checkcast java/lang/CharSequence
      // 1eb8: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 1ebb: ldc_w "A"
      // 1ebe: ldc2_w 6864205407837984459
      // 1ec1: lload 2
      // 1ec2: pop2
      // 1ec3: pop2
      // 1ec4: checkcast java/lang/String
      // 1ec7: pop
      // 1ec8: ldc_w "g"
      // 1ecb: ldc_w "⡡"
      // 1ece: ldc2_w 6878554751651925082
      // 1ed1: lload 2
      // 1ed2: pop2
      // 1ed3: pop2
      // 1ed4: checkcast java/lang/String
      // 1ed7: pop
      // 1ed8: ldc_w "⠛"
      // 1edb: ldc2_w 6881097532697410768
      // 1ede: lload 2
      // 1edf: pop2
      // 1ee0: pop2
      // 1ee1: checkcast java/lang/CharSequence
      // 1ee4: checkcast java/lang/CharSequence
      // 1ee7: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 1eea: ldc_w "N"
      // 1eed: ldc2_w 6864205407837984459
      // 1ef0: lload 2
      // 1ef1: pop2
      // 1ef2: pop2
      // 1ef3: checkcast java/lang/String
      // 1ef6: pop
      // 1ef7: ldc_w "h"
      // 1efa: ldc_w "⡩"
      // 1efd: ldc2_w 6878554751651925082
      // 1f00: lload 2
      // 1f01: pop2
      // 1f02: pop2
      // 1f03: checkcast java/lang/String
      // 1f06: pop
      // 1f07: ldc_w "⠓"
      // 1f0a: ldc2_w 6881097532697410768
      // 1f0d: lload 2
      // 1f0e: pop2
      // 1f0f: pop2
      // 1f10: checkcast java/lang/CharSequence
      // 1f13: checkcast java/lang/CharSequence
      // 1f16: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 1f19: ldc_w "O"
      // 1f1c: ldc2_w 6864205407837984459
      // 1f1f: lload 2
      // 1f20: pop2
      // 1f21: pop2
      // 1f22: checkcast java/lang/String
      // 1f25: pop
      // 1f26: ldc_w "i"
      // 1f29: ldc_w "⡰"
      // 1f2c: ldc2_w 6878554751651925082
      // 1f2f: lload 2
      // 1f30: pop2
      // 1f31: pop2
      // 1f32: checkcast java/lang/String
      // 1f35: pop
      // 1f36: ldc_w "⠊"
      // 1f39: ldc2_w 6881097532697410768
      // 1f3c: lload 2
      // 1f3d: pop2
      // 1f3e: pop2
      // 1f3f: checkcast java/lang/CharSequence
      // 1f42: checkcast java/lang/CharSequence
      // 1f45: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 1f48: ldc_w "L"
      // 1f4b: ldc2_w 6864205407837984459
      // 1f4e: lload 2
      // 1f4f: pop2
      // 1f50: pop2
      // 1f51: checkcast java/lang/String
      // 1f54: pop
      // 1f55: ldc_w "j"
      // 1f58: ldc_w "⡠"
      // 1f5b: ldc2_w 6878554751651925082
      // 1f5e: lload 2
      // 1f5f: pop2
      // 1f60: pop2
      // 1f61: checkcast java/lang/String
      // 1f64: pop
      // 1f65: ldc_w "⠚"
      // 1f68: ldc2_w 6881097532697410768
      // 1f6b: lload 2
      // 1f6c: pop2
      // 1f6d: pop2
      // 1f6e: checkcast java/lang/CharSequence
      // 1f71: checkcast java/lang/CharSequence
      // 1f74: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 1f77: ldc_w "M"
      // 1f7a: ldc2_w 6864205407837984459
      // 1f7d: lload 2
      // 1f7e: pop2
      // 1f7f: pop2
      // 1f80: checkcast java/lang/String
      // 1f83: pop
      // 1f84: ldc_w "k"
      // 1f87: ldc_w "⡿"
      // 1f8a: ldc2_w 6878554751651925082
      // 1f8d: lload 2
      // 1f8e: pop2
      // 1f8f: pop2
      // 1f90: checkcast java/lang/String
      // 1f93: pop
      // 1f94: ldc_w "⠅"
      // 1f97: ldc2_w 6881097532697410768
      // 1f9a: lload 2
      // 1f9b: pop2
      // 1f9c: pop2
      // 1f9d: checkcast java/lang/CharSequence
      // 1fa0: checkcast java/lang/CharSequence
      // 1fa3: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 1fa6: ldc "J"
      // 1fa8: ldc2_w 6864205407837984459
      // 1fab: lload 2
      // 1fac: pop2
      // 1fad: pop2
      // 1fae: checkcast java/lang/String
      // 1fb1: pop
      // 1fb2: ldc_w "l"
      // 1fb5: ldc_w "⡽"
      // 1fb8: ldc2_w 6878554751651925082
      // 1fbb: lload 2
      // 1fbc: pop2
      // 1fbd: pop2
      // 1fbe: checkcast java/lang/String
      // 1fc1: pop
      // 1fc2: ldc_w "⠇"
      // 1fc5: ldc2_w 6881097532697410768
      // 1fc8: lload 2
      // 1fc9: pop2
      // 1fca: pop2
      // 1fcb: checkcast java/lang/CharSequence
      // 1fce: checkcast java/lang/CharSequence
      // 1fd1: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 1fd4: ldc_w "K"
      // 1fd7: ldc2_w 6864205407837984459
      // 1fda: lload 2
      // 1fdb: pop2
      // 1fdc: pop2
      // 1fdd: checkcast java/lang/String
      // 1fe0: pop
      // 1fe1: ldc_w "m"
      // 1fe4: ldc_w "⡷"
      // 1fe7: ldc2_w 6878554751651925082
      // 1fea: lload 2
      // 1feb: pop2
      // 1fec: pop2
      // 1fed: checkcast java/lang/String
      // 1ff0: pop
      // 1ff1: ldc_w "⠍"
      // 1ff4: ldc2_w 6881097532697410768
      // 1ff7: lload 2
      // 1ff8: pop2
      // 1ff9: pop2
      // 1ffa: checkcast java/lang/CharSequence
      // 1ffd: checkcast java/lang/CharSequence
      // 2000: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 2003: ldc_w "H"
      // 2006: ldc2_w 6864205407837984459
      // 2009: lload 2
      // 200a: pop2
      // 200b: pop2
      // 200c: checkcast java/lang/String
      // 200f: pop
      // 2010: ldc_w "n"
      // 2013: ldc_w "⡧"
      // 2016: ldc2_w 6878554751651925082
      // 2019: lload 2
      // 201a: pop2
      // 201b: pop2
      // 201c: checkcast java/lang/String
      // 201f: pop
      // 2020: ldc_w "⠝"
      // 2023: ldc2_w 6881097532697410768
      // 2026: lload 2
      // 2027: pop2
      // 2028: pop2
      // 2029: checkcast java/lang/CharSequence
      // 202c: checkcast java/lang/CharSequence
      // 202f: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 2032: ldc_w "I"
      // 2035: ldc2_w 6864205407837984459
      // 2038: lload 2
      // 2039: pop2
      // 203a: pop2
      // 203b: checkcast java/lang/String
      // 203e: pop
      // 203f: ldc_w "o"
      // 2042: ldc_w "⡯"
      // 2045: ldc2_w 6878554751651925082
      // 2048: lload 2
      // 2049: pop2
      // 204a: pop2
      // 204b: checkcast java/lang/String
      // 204e: pop
      // 204f: ldc_w "⠕"
      // 2052: ldc2_w 6881097532697410768
      // 2055: lload 2
      // 2056: pop2
      // 2057: pop2
      // 2058: checkcast java/lang/CharSequence
      // 205b: checkcast java/lang/CharSequence
      // 205e: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 2061: ldc_w "V"
      // 2064: ldc2_w 6864205407837984459
      // 2067: lload 2
      // 2068: pop2
      // 2069: pop2
      // 206a: checkcast java/lang/String
      // 206d: pop
      // 206e: ldc_w "p"
      // 2071: ldc_w "⡵"
      // 2074: ldc2_w 6878554751651925082
      // 2077: lload 2
      // 2078: pop2
      // 2079: pop2
      // 207a: checkcast java/lang/String
      // 207d: pop
      // 207e: ldc_w "⠏"
      // 2081: ldc2_w 6881097532697410768
      // 2084: lload 2
      // 2085: pop2
      // 2086: pop2
      // 2087: checkcast java/lang/CharSequence
      // 208a: checkcast java/lang/CharSequence
      // 208d: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 2090: ldc_w "W"
      // 2093: ldc2_w 6864205407837984459
      // 2096: lload 2
      // 2097: pop2
      // 2098: pop2
      // 2099: checkcast java/lang/String
      // 209c: pop
      // 209d: ldc_w "q"
      // 20a0: ldc_w "⡥"
      // 20a3: ldc2_w 6878554751651925082
      // 20a6: lload 2
      // 20a7: pop2
      // 20a8: pop2
      // 20a9: checkcast java/lang/String
      // 20ac: pop
      // 20ad: ldc_w "⠟"
      // 20b0: ldc2_w 6881097532697410768
      // 20b3: lload 2
      // 20b4: pop2
      // 20b5: pop2
      // 20b6: checkcast java/lang/CharSequence
      // 20b9: checkcast java/lang/CharSequence
      // 20bc: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 20bf: ldc_w "T"
      // 20c2: ldc2_w 6864205407837984459
      // 20c5: lload 2
      // 20c6: pop2
      // 20c7: pop2
      // 20c8: checkcast java/lang/String
      // 20cb: pop
      // 20cc: ldc_w "r"
      // 20cf: ldc_w "⡭"
      // 20d2: ldc2_w 6878554751651925082
      // 20d5: lload 2
      // 20d6: pop2
      // 20d7: pop2
      // 20d8: checkcast java/lang/String
      // 20db: pop
      // 20dc: ldc_w "⠗"
      // 20df: ldc2_w 6881097532697410768
      // 20e2: lload 2
      // 20e3: pop2
      // 20e4: pop2
      // 20e5: checkcast java/lang/CharSequence
      // 20e8: checkcast java/lang/CharSequence
      // 20eb: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 20ee: ldc_w "U"
      // 20f1: ldc2_w 6864205407837984459
      // 20f4: lload 2
      // 20f5: pop2
      // 20f6: pop2
      // 20f7: checkcast java/lang/String
      // 20fa: pop
      // 20fb: ldc_w "s"
      // 20fe: ldc_w "⡴"
      // 2101: ldc2_w 6878554751651925082
      // 2104: lload 2
      // 2105: pop2
      // 2106: pop2
      // 2107: checkcast java/lang/String
      // 210a: pop
      // 210b: ldc_w "⠎"
      // 210e: ldc2_w 6881097532697410768
      // 2111: lload 2
      // 2112: pop2
      // 2113: pop2
      // 2114: checkcast java/lang/CharSequence
      // 2117: checkcast java/lang/CharSequence
      // 211a: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 211d: ldc_w "R"
      // 2120: ldc2_w 6864205407837984459
      // 2123: lload 2
      // 2124: pop2
      // 2125: pop2
      // 2126: checkcast java/lang/String
      // 2129: pop
      // 212a: ldc_w "t"
      // 212d: ldc_w "⡤"
      // 2130: ldc2_w 6878554751651925082
      // 2133: lload 2
      // 2134: pop2
      // 2135: pop2
      // 2136: checkcast java/lang/String
      // 2139: pop
      // 213a: ldc_w "⠞"
      // 213d: ldc2_w 6881097532697410768
      // 2140: lload 2
      // 2141: pop2
      // 2142: pop2
      // 2143: checkcast java/lang/CharSequence
      // 2146: checkcast java/lang/CharSequence
      // 2149: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 214c: ldc_w "S"
      // 214f: ldc2_w 6864205407837984459
      // 2152: lload 2
      // 2153: pop2
      // 2154: pop2
      // 2155: checkcast java/lang/String
      // 2158: pop
      // 2159: ldc_w "u"
      // 215c: ldc_w "⡟"
      // 215f: ldc2_w 6878554751651925082
      // 2162: lload 2
      // 2163: pop2
      // 2164: pop2
      // 2165: checkcast java/lang/String
      // 2168: pop
      // 2169: ldc_w "⠥"
      // 216c: ldc2_w 6881097532697410768
      // 216f: lload 2
      // 2170: pop2
      // 2171: pop2
      // 2172: checkcast java/lang/CharSequence
      // 2175: checkcast java/lang/CharSequence
      // 2178: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 217b: ldc_w "P"
      // 217e: ldc2_w 6864205407837984459
      // 2181: lload 2
      // 2182: pop2
      // 2183: pop2
      // 2184: checkcast java/lang/String
      // 2187: pop
      // 2188: ldc_w "v"
      // 218b: ldc_w "⡝"
      // 218e: ldc2_w 6878554751651925082
      // 2191: lload 2
      // 2192: pop2
      // 2193: pop2
      // 2194: checkcast java/lang/String
      // 2197: pop
      // 2198: ldc_w "⠧"
      // 219b: ldc2_w 6881097532697410768
      // 219e: lload 2
      // 219f: pop2
      // 21a0: pop2
      // 21a1: checkcast java/lang/CharSequence
      // 21a4: checkcast java/lang/CharSequence
      // 21a7: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 21aa: ldc_w "Q"
      // 21ad: ldc2_w 6864205407837984459
      // 21b0: lload 2
      // 21b1: pop2
      // 21b2: pop2
      // 21b3: checkcast java/lang/String
      // 21b6: pop
      // 21b7: ldc_w "w"
      // 21ba: ldc_w "⡀"
      // 21bd: ldc2_w 6878554751651925082
      // 21c0: lload 2
      // 21c1: pop2
      // 21c2: pop2
      // 21c3: checkcast java/lang/String
      // 21c6: pop
      // 21c7: ldc_w "⠺"
      // 21ca: ldc2_w 6881097532697410768
      // 21cd: lload 2
      // 21ce: pop2
      // 21cf: pop2
      // 21d0: checkcast java/lang/CharSequence
      // 21d3: checkcast java/lang/CharSequence
      // 21d6: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 21d9: ldc_w "^"
      // 21dc: ldc2_w 6864205407837984459
      // 21df: lload 2
      // 21e0: pop2
      // 21e1: pop2
      // 21e2: checkcast java/lang/String
      // 21e5: pop
      // 21e6: ldc_w "x"
      // 21e9: ldc_w "⡗"
      // 21ec: ldc2_w 6878554751651925082
      // 21ef: lload 2
      // 21f0: pop2
      // 21f1: pop2
      // 21f2: checkcast java/lang/String
      // 21f5: pop
      // 21f6: ldc_w "⠭"
      // 21f9: ldc2_w 6881097532697410768
      // 21fc: lload 2
      // 21fd: pop2
      // 21fe: pop2
      // 21ff: checkcast java/lang/CharSequence
      // 2202: checkcast java/lang/CharSequence
      // 2205: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 2208: ldc_w "_"
      // 220b: ldc2_w 6864205407837984459
      // 220e: lload 2
      // 220f: pop2
      // 2210: pop2
      // 2211: checkcast java/lang/String
      // 2214: pop
      // 2215: ldc_w "y"
      // 2218: ldc_w "⡇"
      // 221b: ldc2_w 6878554751651925082
      // 221e: lload 2
      // 221f: pop2
      // 2220: pop2
      // 2221: checkcast java/lang/String
      // 2224: pop
      // 2225: ldc_w "⠽"
      // 2228: ldc2_w 6881097532697410768
      // 222b: lload 2
      // 222c: pop2
      // 222d: pop2
      // 222e: checkcast java/lang/CharSequence
      // 2231: checkcast java/lang/CharSequence
      // 2234: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 2237: ldc_w "\\"
      // 223a: ldc2_w 6864205407837984459
      // 223d: lload 2
      // 223e: pop2
      // 223f: pop2
      // 2240: checkcast java/lang/String
      // 2243: pop
      // 2244: ldc_w "z"
      // 2247: ldc_w "⡏"
      // 224a: ldc2_w 6878554751651925082
      // 224d: lload 2
      // 224e: pop2
      // 224f: pop2
      // 2250: checkcast java/lang/String
      // 2253: pop
      // 2254: ldc_w "⠵"
      // 2257: ldc2_w 6881097532697410768
      // 225a: lload 2
      // 225b: pop2
      // 225c: pop2
      // 225d: checkcast java/lang/CharSequence
      // 2260: checkcast java/lang/CharSequence
      // 2263: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 2266: goto 29fa
      // 2269: aload 8
      // 226b: ldc_w "G"
      // 226e: ldc2_w 6864205407837984459
      // 2271: lload 2
      // 2272: pop2
      // 2273: pop2
      // 2274: checkcast java/lang/String
      // 2277: pop
      // 2278: ldc_w "a"
      // 227b: sipush 11546
      // 227e: ldc2_w 3647696191544458039
      // 2281: lload 2
      // 2282: lxor
      // 2283: pop2
      // 2284: pop
      // 2285: ldc_w "kW"
      // 2288: ldc2_w 6878554751651925082
      // 228b: lload 2
      // 228c: pop2
      // 228d: pop2
      // 228e: checkcast java/lang/String
      // 2291: pop
      // 2292: ldc_w ".-"
      // 2295: ldc2_w 6881097532697410768
      // 2298: lload 2
      // 2299: pop2
      // 229a: pop2
      // 229b: checkcast java/lang/CharSequence
      // 229e: checkcast java/lang/CharSequence
      // 22a1: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 22a4: ldc_w "D"
      // 22a7: ldc2_w 6864205407837984459
      // 22aa: lload 2
      // 22ab: pop2
      // 22ac: pop2
      // 22ad: checkcast java/lang/String
      // 22b0: pop
      // 22b1: ldc_w "b"
      // 22b4: sipush 6171
      // 22b7: ldc2_w 5626269022922165816
      // 22ba: lload 2
      // 22bb: lxor
      // 22bc: pop2
      // 22bd: pop
      // 22be: ldc_w "hTkT"
      // 22c1: ldc2_w 6878554751651925082
      // 22c4: lload 2
      // 22c5: pop2
      // 22c6: pop2
      // 22c7: checkcast java/lang/String
      // 22ca: pop
      // 22cb: ldc_w "-..."
      // 22ce: ldc2_w 6881097532697410768
      // 22d1: lload 2
      // 22d2: pop2
      // 22d3: pop2
      // 22d4: checkcast java/lang/CharSequence
      // 22d7: checkcast java/lang/CharSequence
      // 22da: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 22dd: ldc_w "E"
      // 22e0: ldc2_w 6864205407837984459
      // 22e3: lload 2
      // 22e4: pop2
      // 22e5: pop2
      // 22e6: checkcast java/lang/String
      // 22e9: pop
      // 22ea: ldc_w "c"
      // 22ed: sipush 27615
      // 22f0: ldc2_w 5316920856340643311
      // 22f3: lload 2
      // 22f4: lxor
      // 22f5: pop2
      // 22f6: pop
      // 22f7: ldc_w "hThT"
      // 22fa: ldc2_w 6878554751651925082
      // 22fd: lload 2
      // 22fe: pop2
      // 22ff: pop2
      // 2300: checkcast java/lang/String
      // 2303: pop
      // 2304: ldc_w "-.-."
      // 2307: ldc2_w 6881097532697410768
      // 230a: lload 2
      // 230b: pop2
      // 230c: pop2
      // 230d: checkcast java/lang/CharSequence
      // 2310: checkcast java/lang/CharSequence
      // 2313: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 2316: ldc_w "B"
      // 2319: ldc2_w 6864205407837984459
      // 231c: lload 2
      // 231d: pop2
      // 231e: pop2
      // 231f: checkcast java/lang/String
      // 2322: pop
      // 2323: ldc_w "d"
      // 2326: sipush 19726
      // 2329: ldc2_w 3059166118689086266
      // 232c: lload 2
      // 232d: lxor
      // 232e: pop2
      // 232f: pop
      // 2330: ldc_w "WkT"
      // 2333: ldc2_w 6878554751651925082
      // 2336: lload 2
      // 2337: pop2
      // 2338: pop2
      // 2339: checkcast java/lang/String
      // 233c: pop
      // 233d: ldc_w "-.."
      // 2340: ldc2_w 6881097532697410768
      // 2343: lload 2
      // 2344: pop2
      // 2345: pop2
      // 2346: checkcast java/lang/CharSequence
      // 2349: checkcast java/lang/CharSequence
      // 234c: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 234f: ldc_w "C"
      // 2352: ldc2_w 6864205407837984459
      // 2355: lload 2
      // 2356: pop2
      // 2357: pop2
      // 2358: checkcast java/lang/String
      // 235b: pop
      // 235c: ldc_w "e"
      // 235f: ldc_w "T"
      // 2362: ldc2_w 6878554751651925082
      // 2365: lload 2
      // 2366: pop2
      // 2367: pop2
      // 2368: checkcast java/lang/String
      // 236b: pop
      // 236c: ldc_w "."
      // 236f: ldc2_w 6881097532697410768
      // 2372: lload 2
      // 2373: pop2
      // 2374: pop2
      // 2375: checkcast java/lang/CharSequence
      // 2378: checkcast java/lang/CharSequence
      // 237b: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 237e: ldc_w "B"
      // 2381: ldc2_w 6864205407837984459
      // 2384: lload 2
      // 2385: pop2
      // 2386: pop2
      // 2387: checkcast java/lang/String
      // 238a: pop
      // 238b: ldc_w "d"
      // 238e: sipush 27092
      // 2391: ldc2_w 2881714453309374460
      // 2394: lload 2
      // 2395: lxor
      // 2396: pop2
      // 2397: pop
      // 2398: ldc_w "WkT"
      // 239b: ldc2_w 6878554751651925082
      // 239e: lload 2
      // 239f: pop2
      // 23a0: pop2
      // 23a1: checkcast java/lang/String
      // 23a4: pop
      // 23a5: ldc_w "-.."
      // 23a8: ldc2_w 6881097532697410768
      // 23ab: lload 2
      // 23ac: pop2
      // 23ad: pop2
      // 23ae: checkcast java/lang/CharSequence
      // 23b1: checkcast java/lang/CharSequence
      // 23b4: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 23b7: ldc_w "A"
      // 23ba: ldc2_w 6864205407837984459
      // 23bd: lload 2
      // 23be: pop2
      // 23bf: pop2
      // 23c0: checkcast java/lang/String
      // 23c3: pop
      // 23c4: ldc_w "g"
      // 23c7: sipush 14486
      // 23ca: ldc2_w 3369812117340253859
      // 23cd: lload 2
      // 23ce: lxor
      // 23cf: pop2
      // 23d0: pop
      // 23d1: ldc_w "WhT"
      // 23d4: ldc2_w 6878554751651925082
      // 23d7: lload 2
      // 23d8: pop2
      // 23d9: pop2
      // 23da: checkcast java/lang/String
      // 23dd: pop
      // 23de: ldc_w "--."
      // 23e1: ldc2_w 6881097532697410768
      // 23e4: lload 2
      // 23e5: pop2
      // 23e6: pop2
      // 23e7: checkcast java/lang/CharSequence
      // 23ea: checkcast java/lang/CharSequence
      // 23ed: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 23f0: ldc_w "N"
      // 23f3: ldc2_w 6864205407837984459
      // 23f6: lload 2
      // 23f7: pop2
      // 23f8: pop2
      // 23f9: checkcast java/lang/String
      // 23fc: pop
      // 23fd: ldc_w "h"
      // 2400: sipush 9058
      // 2403: ldc2_w 5312377966940288336
      // 2406: lload 2
      // 2407: lxor
      // 2408: pop2
      // 2409: pop
      // 240a: ldc_w "kTkT"
      // 240d: ldc2_w 6878554751651925082
      // 2410: lload 2
      // 2411: pop2
      // 2412: pop2
      // 2413: checkcast java/lang/String
      // 2416: pop
      // 2417: ldc_w "...."
      // 241a: ldc2_w 6881097532697410768
      // 241d: lload 2
      // 241e: pop2
      // 241f: pop2
      // 2420: checkcast java/lang/CharSequence
      // 2423: checkcast java/lang/CharSequence
      // 2426: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 2429: ldc_w "O"
      // 242c: ldc2_w 6864205407837984459
      // 242f: lload 2
      // 2430: pop2
      // 2431: pop2
      // 2432: checkcast java/lang/String
      // 2435: pop
      // 2436: ldc_w "i"
      // 2439: sipush 11998
      // 243c: ldc2_w 1017978531982735591
      // 243f: lload 2
      // 2440: lxor
      // 2441: pop2
      // 2442: pop
      // 2443: ldc_w "kT"
      // 2446: ldc2_w 6878554751651925082
      // 2449: lload 2
      // 244a: pop2
      // 244b: pop2
      // 244c: checkcast java/lang/String
      // 244f: pop
      // 2450: ldc_w ".."
      // 2453: ldc2_w 6881097532697410768
      // 2456: lload 2
      // 2457: pop2
      // 2458: pop2
      // 2459: checkcast java/lang/CharSequence
      // 245c: checkcast java/lang/CharSequence
      // 245f: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 2462: ldc_w "L"
      // 2465: ldc2_w 6864205407837984459
      // 2468: lload 2
      // 2469: pop2
      // 246a: pop2
      // 246b: checkcast java/lang/String
      // 246e: pop
      // 246f: ldc_w "j"
      // 2472: sipush 19907
      // 2475: ldc2_w 4799760069894216677
      // 2478: lload 2
      // 2479: lxor
      // 247a: pop2
      // 247b: pop
      // 247c: ldc_w "kWhW"
      // 247f: ldc2_w 6878554751651925082
      // 2482: lload 2
      // 2483: pop2
      // 2484: pop2
      // 2485: checkcast java/lang/String
      // 2488: pop
      // 2489: ldc_w ".---"
      // 248c: ldc2_w 6881097532697410768
      // 248f: lload 2
      // 2490: pop2
      // 2491: pop2
      // 2492: checkcast java/lang/CharSequence
      // 2495: checkcast java/lang/CharSequence
      // 2498: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 249b: ldc_w "M"
      // 249e: ldc2_w 6864205407837984459
      // 24a1: lload 2
      // 24a2: pop2
      // 24a3: pop2
      // 24a4: checkcast java/lang/String
      // 24a7: pop
      // 24a8: ldc_w "k"
      // 24ab: sipush 8641
      // 24ae: ldc2_w 7842694544924178418
      // 24b1: lload 2
      // 24b2: lxor
      // 24b3: pop2
      // 24b4: pop
      // 24b5: ldc_w "WkW"
      // 24b8: ldc2_w 6878554751651925082
      // 24bb: lload 2
      // 24bc: pop2
      // 24bd: pop2
      // 24be: checkcast java/lang/String
      // 24c1: pop
      // 24c2: ldc_w "-.-"
      // 24c5: ldc2_w 6881097532697410768
      // 24c8: lload 2
      // 24c9: pop2
      // 24ca: pop2
      // 24cb: checkcast java/lang/CharSequence
      // 24ce: checkcast java/lang/CharSequence
      // 24d1: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 24d4: ldc "J"
      // 24d6: ldc2_w 6864205407837984459
      // 24d9: lload 2
      // 24da: pop2
      // 24db: pop2
      // 24dc: checkcast java/lang/String
      // 24df: pop
      // 24e0: ldc_w "l"
      // 24e3: sipush 3563
      // 24e6: ldc2_w 4474735076144831444
      // 24e9: lload 2
      // 24ea: lxor
      // 24eb: pop2
      // 24ec: pop
      // 24ed: ldc_w "kWkT"
      // 24f0: ldc2_w 6878554751651925082
      // 24f3: lload 2
      // 24f4: pop2
      // 24f5: pop2
      // 24f6: checkcast java/lang/String
      // 24f9: pop
      // 24fa: ldc_w ".-.."
      // 24fd: ldc2_w 6881097532697410768
      // 2500: lload 2
      // 2501: pop2
      // 2502: pop2
      // 2503: checkcast java/lang/CharSequence
      // 2506: checkcast java/lang/CharSequence
      // 2509: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 250c: ldc_w "K"
      // 250f: ldc2_w 6864205407837984459
      // 2512: lload 2
      // 2513: pop2
      // 2514: pop2
      // 2515: checkcast java/lang/String
      // 2518: pop
      // 2519: ldc_w "m"
      // 251c: sipush 17162
      // 251f: ldc2_w 8628293465177036084
      // 2522: lload 2
      // 2523: lxor
      // 2524: pop2
      // 2525: pop
      // 2526: ldc_w "hW"
      // 2529: ldc2_w 6878554751651925082
      // 252c: lload 2
      // 252d: pop2
      // 252e: pop2
      // 252f: checkcast java/lang/String
      // 2532: pop
      // 2533: ldc_w "--"
      // 2536: ldc2_w 6881097532697410768
      // 2539: lload 2
      // 253a: pop2
      // 253b: pop2
      // 253c: checkcast java/lang/CharSequence
      // 253f: checkcast java/lang/CharSequence
      // 2542: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 2545: ldc_w "H"
      // 2548: ldc2_w 6864205407837984459
      // 254b: lload 2
      // 254c: pop2
      // 254d: pop2
      // 254e: checkcast java/lang/String
      // 2551: pop
      // 2552: ldc_w "n"
      // 2555: sipush 24045
      // 2558: ldc2_w 5918387794660199375
      // 255b: lload 2
      // 255c: lxor
      // 255d: pop2
      // 255e: pop
      // 255f: ldc_w "hT"
      // 2562: ldc2_w 6878554751651925082
      // 2565: lload 2
      // 2566: pop2
      // 2567: pop2
      // 2568: checkcast java/lang/String
      // 256b: pop
      // 256c: ldc_w "-."
      // 256f: ldc2_w 6881097532697410768
      // 2572: lload 2
      // 2573: pop2
      // 2574: pop2
      // 2575: checkcast java/lang/CharSequence
      // 2578: checkcast java/lang/CharSequence
      // 257b: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 257e: ldc_w "I"
      // 2581: ldc2_w 6864205407837984459
      // 2584: lload 2
      // 2585: pop2
      // 2586: pop2
      // 2587: checkcast java/lang/String
      // 258a: pop
      // 258b: ldc_w "o"
      // 258e: sipush 22126
      // 2591: ldc2_w 1257279926368600129
      // 2594: lload 2
      // 2595: lxor
      // 2596: pop2
      // 2597: pop
      // 2598: ldc_w "WhW"
      // 259b: ldc2_w 6878554751651925082
      // 259e: lload 2
      // 259f: pop2
      // 25a0: pop2
      // 25a1: checkcast java/lang/String
      // 25a4: pop
      // 25a5: ldc_w "---"
      // 25a8: ldc2_w 6881097532697410768
      // 25ab: lload 2
      // 25ac: pop2
      // 25ad: pop2
      // 25ae: checkcast java/lang/CharSequence
      // 25b1: checkcast java/lang/CharSequence
      // 25b4: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 25b7: ldc_w "V"
      // 25ba: ldc2_w 6864205407837984459
      // 25bd: lload 2
      // 25be: pop2
      // 25bf: pop2
      // 25c0: checkcast java/lang/String
      // 25c3: pop
      // 25c4: ldc_w "p"
      // 25c7: sipush 29003
      // 25ca: ldc2_w 8405849311742895941
      // 25cd: lload 2
      // 25ce: lxor
      // 25cf: pop2
      // 25d0: pop
      // 25d1: ldc_w "kWhT"
      // 25d4: ldc2_w 6878554751651925082
      // 25d7: lload 2
      // 25d8: pop2
      // 25d9: pop2
      // 25da: checkcast java/lang/String
      // 25dd: pop
      // 25de: ldc_w ".--."
      // 25e1: ldc2_w 6881097532697410768
      // 25e4: lload 2
      // 25e5: pop2
      // 25e6: pop2
      // 25e7: checkcast java/lang/CharSequence
      // 25ea: checkcast java/lang/CharSequence
      // 25ed: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 25f0: ldc_w "W"
      // 25f3: ldc2_w 6864205407837984459
      // 25f6: lload 2
      // 25f7: pop2
      // 25f8: pop2
      // 25f9: checkcast java/lang/String
      // 25fc: pop
      // 25fd: ldc_w "q"
      // 2600: sipush 28331
      // 2603: ldc2_w 5014577178807253146
      // 2606: lload 2
      // 2607: lxor
      // 2608: pop2
      // 2609: pop
      // 260a: ldc_w "hWkW"
      // 260d: ldc2_w 6878554751651925082
      // 2610: lload 2
      // 2611: pop2
      // 2612: pop2
      // 2613: checkcast java/lang/String
      // 2616: pop
      // 2617: ldc_w "--.-"
      // 261a: ldc2_w 6881097532697410768
      // 261d: lload 2
      // 261e: pop2
      // 261f: pop2
      // 2620: checkcast java/lang/CharSequence
      // 2623: checkcast java/lang/CharSequence
      // 2626: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 2629: ldc_w "T"
      // 262c: ldc2_w 6864205407837984459
      // 262f: lload 2
      // 2630: pop2
      // 2631: pop2
      // 2632: checkcast java/lang/String
      // 2635: pop
      // 2636: ldc_w "r"
      // 2639: sipush 15700
      // 263c: ldc2_w 8165860748163443547
      // 263f: lload 2
      // 2640: lxor
      // 2641: pop2
      // 2642: pop
      // 2643: ldc_w "ThT"
      // 2646: ldc2_w 6878554751651925082
      // 2649: lload 2
      // 264a: pop2
      // 264b: pop2
      // 264c: checkcast java/lang/String
      // 264f: pop
      // 2650: ldc_w ".-."
      // 2653: ldc2_w 6881097532697410768
      // 2656: lload 2
      // 2657: pop2
      // 2658: pop2
      // 2659: checkcast java/lang/CharSequence
      // 265c: checkcast java/lang/CharSequence
      // 265f: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 2662: ldc_w "U"
      // 2665: ldc2_w 6864205407837984459
      // 2668: lload 2
      // 2669: pop2
      // 266a: pop2
      // 266b: checkcast java/lang/String
      // 266e: pop
      // 266f: ldc_w "s"
      // 2672: sipush 8500
      // 2675: ldc2_w 5777801930272208671
      // 2678: lload 2
      // 2679: lxor
      // 267a: pop2
      // 267b: pop
      // 267c: ldc_w "TkT"
      // 267f: ldc2_w 6878554751651925082
      // 2682: lload 2
      // 2683: pop2
      // 2684: pop2
      // 2685: checkcast java/lang/String
      // 2688: pop
      // 2689: ldc_w "..."
      // 268c: ldc2_w 6881097532697410768
      // 268f: lload 2
      // 2690: pop2
      // 2691: pop2
      // 2692: checkcast java/lang/CharSequence
      // 2695: checkcast java/lang/CharSequence
      // 2698: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 269b: ldc_w "R"
      // 269e: ldc2_w 6864205407837984459
      // 26a1: lload 2
      // 26a2: pop2
      // 26a3: pop2
      // 26a4: checkcast java/lang/String
      // 26a7: pop
      // 26a8: ldc_w "t"
      // 26ab: ldc_w "W"
      // 26ae: ldc2_w 6878554751651925082
      // 26b1: lload 2
      // 26b2: pop2
      // 26b3: pop2
      // 26b4: checkcast java/lang/String
      // 26b7: pop
      // 26b8: ldc_w "-"
      // 26bb: ldc2_w 6881097532697410768
      // 26be: lload 2
      // 26bf: pop2
      // 26c0: pop2
      // 26c1: checkcast java/lang/CharSequence
      // 26c4: checkcast java/lang/CharSequence
      // 26c7: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 26ca: ldc_w "S"
      // 26cd: ldc2_w 6864205407837984459
      // 26d0: lload 2
      // 26d1: pop2
      // 26d2: pop2
      // 26d3: checkcast java/lang/String
      // 26d6: pop
      // 26d7: ldc_w "u"
      // 26da: sipush 5581
      // 26dd: ldc2_w 6103742963460981745
      // 26e0: lload 2
      // 26e1: lxor
      // 26e2: pop2
      // 26e3: pop
      // 26e4: ldc_w "TkW"
      // 26e7: ldc2_w 6878554751651925082
      // 26ea: lload 2
      // 26eb: pop2
      // 26ec: pop2
      // 26ed: checkcast java/lang/String
      // 26f0: pop
      // 26f1: ldc_w "..-"
      // 26f4: ldc2_w 6881097532697410768
      // 26f7: lload 2
      // 26f8: pop2
      // 26f9: pop2
      // 26fa: checkcast java/lang/CharSequence
      // 26fd: checkcast java/lang/CharSequence
      // 2700: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 2703: ldc_w "P"
      // 2706: ldc2_w 6864205407837984459
      // 2709: lload 2
      // 270a: pop2
      // 270b: pop2
      // 270c: checkcast java/lang/String
      // 270f: pop
      // 2710: ldc_w "v"
      // 2713: sipush 31767
      // 2716: ldc2_w 7991266747471145534
      // 2719: lload 2
      // 271a: lxor
      // 271b: pop2
      // 271c: pop
      // 271d: ldc_w "kTkW"
      // 2720: ldc2_w 6878554751651925082
      // 2723: lload 2
      // 2724: pop2
      // 2725: pop2
      // 2726: checkcast java/lang/String
      // 2729: pop
      // 272a: ldc_w "...-"
      // 272d: ldc2_w 6881097532697410768
      // 2730: lload 2
      // 2731: pop2
      // 2732: pop2
      // 2733: checkcast java/lang/CharSequence
      // 2736: checkcast java/lang/CharSequence
      // 2739: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 273c: ldc_w "Q"
      // 273f: ldc2_w 6864205407837984459
      // 2742: lload 2
      // 2743: pop2
      // 2744: pop2
      // 2745: checkcast java/lang/String
      // 2748: pop
      // 2749: ldc_w "w"
      // 274c: sipush 29268
      // 274f: ldc2_w 9161969324259255385
      // 2752: lload 2
      // 2753: lxor
      // 2754: pop2
      // 2755: pop
      // 2756: ldc_w "ThW"
      // 2759: ldc2_w 6878554751651925082
      // 275c: lload 2
      // 275d: pop2
      // 275e: pop2
      // 275f: checkcast java/lang/String
      // 2762: pop
      // 2763: ldc_w ".--"
      // 2766: ldc2_w 6881097532697410768
      // 2769: lload 2
      // 276a: pop2
      // 276b: pop2
      // 276c: checkcast java/lang/CharSequence
      // 276f: checkcast java/lang/CharSequence
      // 2772: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 2775: ldc_w "^"
      // 2778: ldc2_w 6864205407837984459
      // 277b: lload 2
      // 277c: pop2
      // 277d: pop2
      // 277e: checkcast java/lang/String
      // 2781: pop
      // 2782: ldc_w "x"
      // 2785: sipush 704
      // 2788: ldc2_w 8208655111979390154
      // 278b: lload 2
      // 278c: lxor
      // 278d: pop2
      // 278e: pop
      // 278f: ldc_w "hTkW"
      // 2792: ldc2_w 6878554751651925082
      // 2795: lload 2
      // 2796: pop2
      // 2797: pop2
      // 2798: checkcast java/lang/String
      // 279b: pop
      // 279c: ldc_w "-..-"
      // 279f: ldc2_w 6881097532697410768
      // 27a2: lload 2
      // 27a3: pop2
      // 27a4: pop2
      // 27a5: checkcast java/lang/CharSequence
      // 27a8: checkcast java/lang/CharSequence
      // 27ab: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 27ae: ldc_w "_"
      // 27b1: ldc2_w 6864205407837984459
      // 27b4: lload 2
      // 27b5: pop2
      // 27b6: pop2
      // 27b7: checkcast java/lang/String
      // 27ba: pop
      // 27bb: ldc_w "y"
      // 27be: sipush 14408
      // 27c1: ldc2_w 8809398746262236737
      // 27c4: lload 2
      // 27c5: lxor
      // 27c6: pop2
      // 27c7: pop
      // 27c8: ldc_w "hThW"
      // 27cb: ldc2_w 6878554751651925082
      // 27ce: lload 2
      // 27cf: pop2
      // 27d0: pop2
      // 27d1: checkcast java/lang/String
      // 27d4: pop
      // 27d5: ldc_w "-.--"
      // 27d8: ldc2_w 6881097532697410768
      // 27db: lload 2
      // 27dc: pop2
      // 27dd: pop2
      // 27de: checkcast java/lang/CharSequence
      // 27e1: checkcast java/lang/CharSequence
      // 27e4: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 27e7: ldc_w "\\"
      // 27ea: ldc2_w 6864205407837984459
      // 27ed: lload 2
      // 27ee: pop2
      // 27ef: pop2
      // 27f0: checkcast java/lang/String
      // 27f3: pop
      // 27f4: ldc_w "z"
      // 27f7: sipush 4443
      // 27fa: ldc2_w 5367367437258245996
      // 27fd: lload 2
      // 27fe: lxor
      // 27ff: pop2
      // 2800: pop
      // 2801: ldc_w "hWkT"
      // 2804: ldc2_w 6878554751651925082
      // 2807: lload 2
      // 2808: pop2
      // 2809: pop2
      // 280a: checkcast java/lang/String
      // 280d: pop
      // 280e: ldc_w "--.."
      // 2811: ldc2_w 6881097532697410768
      // 2814: lload 2
      // 2815: pop2
      // 2816: pop2
      // 2817: checkcast java/lang/CharSequence
      // 281a: checkcast java/lang/CharSequence
      // 281d: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 2820: goto 29fa
      // 2823: aload 5
      // 2825: aload 8
      // 2827: ldc2_w 6879258508009187841
      // 282a: lload 2
      // 282b: pop2
      // 282c: pop2
      // 282d: checkcast java/lang/String
      // 2830: invokevirtual org/rusherhack/client/impl/Module_228DA0.ǟ (Ljava/lang/String;)Ljava/lang/String;
      // 2833: aload 4
      // 2835: ifnull 29fa
      // 2838: goto 1bc6
      // 283b: ldc2_w 6863908038213328832
      // 283e: lload 2
      // 283f: pop2
      // 2840: pop2
      // 2841: checkcast java/lang/Throwable
      // 2844: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 2847: athrow
      // 2848: aload 8
      // 284a: ldc2_w 6879606112462309918
      // 284d: lload 2
      // 284e: pop2
      // 284f: pop2
      // 2850: invokevirtual java/lang/String.toLowerCase ()Ljava/lang/String;
      // 2853: ldc "J"
      // 2855: ldc2_w 6864205407837984459
      // 2858: lload 2
      // 2859: pop2
      // 285a: pop2
      // 285b: checkcast java/lang/String
      // 285e: pop
      // 285f: ldc_w "l"
      // 2862: ldc_w "\r"
      // 2865: ldc2_w 6878554751651925082
      // 2868: lload 2
      // 2869: pop2
      // 286a: pop2
      // 286b: checkcast java/lang/String
      // 286e: pop
      // 286f: ldc_w "w"
      // 2872: ldc2_w 6881097532697410768
      // 2875: lload 2
      // 2876: pop2
      // 2877: pop2
      // 2878: checkcast java/lang/CharSequence
      // 287b: checkcast java/lang/CharSequence
      // 287e: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 2881: ldc_w "T"
      // 2884: ldc2_w 6864205407837984459
      // 2887: lload 2
      // 2888: pop2
      // 2889: pop2
      // 288a: checkcast java/lang/String
      // 288d: pop
      // 288e: ldc_w "r"
      // 2891: ldc_w "\r"
      // 2894: ldc2_w 6878554751651925082
      // 2897: lload 2
      // 2898: pop2
      // 2899: pop2
      // 289a: checkcast java/lang/String
      // 289d: pop
      // 289e: ldc_w "w"
      // 28a1: ldc2_w 6881097532697410768
      // 28a4: lload 2
      // 28a5: pop2
      // 28a6: pop2
      // 28a7: checkcast java/lang/CharSequence
      // 28aa: checkcast java/lang/CharSequence
      // 28ad: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 28b0: sipush 8481
      // 28b3: ldc2_w 4823036220924196612
      // 28b6: lload 2
      // 28b7: lxor
      // 28b8: pop2
      // 28b9: pop
      // 28ba: ldc_w "jC"
      // 28bd: ldc2_w 6864205407837984459
      // 28c0: lload 2
      // 28c1: pop2
      // 28c2: pop2
      // 28c3: checkcast java/lang/String
      // 28c6: pop
      // 28c7: ldc_w "ve"
      // 28ca: ldc_w "\f"
      // 28cd: ldc2_w 6878554751651925082
      // 28d0: lload 2
      // 28d1: pop2
      // 28d2: pop2
      // 28d3: checkcast java/lang/String
      // 28d6: pop
      // 28d7: ldc_w "v"
      // 28da: ldc2_w 6881097532697410768
      // 28dd: lload 2
      // 28de: pop2
      // 28df: pop2
      // 28e0: checkcast java/lang/CharSequence
      // 28e3: checkcast java/lang/CharSequence
      // 28e6: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 28e9: sipush 8963
      // 28ec: ldc2_w 4646627374672278843
      // 28ef: lload 2
      // 28f0: lxor
      // 28f1: pop2
      // 28f2: pop
      // 28f3: ldc_w "uU"
      // 28f6: ldc2_w 6864205407837984459
      // 28f9: lload 2
      // 28fa: pop2
      // 28fb: pop2
      // 28fc: checkcast java/lang/String
      // 28ff: pop
      // 2900: ldc_w "is"
      // 2903: sipush 16022
      // 2906: ldc2_w 3806455719088646328
      // 2909: lload 2
      // 290a: lxor
      // 290b: pop2
      // 290c: pop
      // 290d: ldc_w "ish"
      // 2910: ldc2_w 6878554751651925082
      // 2913: lload 2
      // 2914: pop2
      // 2915: pop2
      // 2916: checkcast java/lang/String
      // 2919: pop
      // 291a: ldc_w "ish"
      // 291d: ldc2_w 6881097532697410768
      // 2920: lload 2
      // 2921: pop2
      // 2922: pop2
      // 2923: checkcast java/lang/CharSequence
      // 2926: checkcast java/lang/CharSequence
      // 2929: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 292c: sipush 4931
      // 292f: ldc2_w 7073086274284569982
      // 2932: lload 2
      // 2933: lxor
      // 2934: pop2
      // 2935: pop
      // 2936: ldc_w "IjC"
      // 2939: ldc2_w 6864205407837984459
      // 293c: lload 2
      // 293d: pop2
      // 293e: pop2
      // 293f: checkcast java/lang/String
      // 2942: pop
      // 2943: ldc_w "ove"
      // 2946: sipush 13185
      // 2949: ldc2_w 6804994662970090925
      // 294c: lload 2
      // 294d: lxor
      // 294e: pop2
      // 294f: pop
      // 2950: ldc_w "uv"
      // 2953: ldc2_w 6878554751651925082
      // 2956: lload 2
      // 2957: pop2
      // 2958: pop2
      // 2959: checkcast java/lang/String
      // 295c: pop
      // 295d: ldc_w "uv"
      // 2960: ldc2_w 6881097532697410768
      // 2963: lload 2
      // 2964: pop2
      // 2965: pop2
      // 2966: checkcast java/lang/CharSequence
      // 2969: checkcast java/lang/CharSequence
      // 296c: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 296f: sipush 18745
      // 2972: ldc2_w 8088626215627464463
      // 2975: lload 2
      // 2976: lxor
      // 2977: pop2
      // 2978: pop
      // 2979: ldc_w "RtG"
      // 297c: ldc2_w 6864205407837984459
      // 297f: lload 2
      // 2980: pop2
      // 2981: pop2
      // 2982: checkcast java/lang/String
      // 2985: pop
      // 2986: ldc_w "tha"
      // 2989: sipush 27514
      // 298c: ldc2_w 5521137132755729782
      // 298f: lload 2
      // 2990: lxor
      // 2991: pop2
      // 2992: pop
      // 2993: ldc_w "da"
      // 2996: ldc2_w 6878554751651925082
      // 2999: lload 2
      // 299a: pop2
      // 299b: pop2
      // 299c: checkcast java/lang/String
      // 299f: pop
      // 29a0: ldc_w "da"
      // 29a3: ldc2_w 6881097532697410768
      // 29a6: lload 2
      // 29a7: pop2
      // 29a8: pop2
      // 29a9: checkcast java/lang/CharSequence
      // 29ac: checkcast java/lang/CharSequence
      // 29af: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 29b2: sipush 31999
      // 29b5: ldc2_w 3120989717916658399
      // 29b8: lload 2
      // 29b9: lxor
      // 29ba: pop2
      // 29bb: pop
      // 29bc: ldc_w "the "
      // 29bf: ldc2_w 6864205407837984459
      // 29c2: lload 2
      // 29c3: pop2
      // 29c4: pop2
      // 29c5: checkcast java/lang/String
      // 29c8: pop
      // 29c9: ldc_w "the "
      // 29cc: sipush 31868
      // 29cf: ldc2_w 2661448568672954968
      // 29d2: lload 2
      // 29d3: lxor
      // 29d4: pop2
      // 29d5: pop
      // 29d6: ldc_w "da "
      // 29d9: ldc2_w 6878554751651925082
      // 29dc: lload 2
      // 29dd: pop2
      // 29de: pop2
      // 29df: checkcast java/lang/String
      // 29e2: pop
      // 29e3: ldc_w "da "
      // 29e6: ldc2_w 6881097532697410768
      // 29e9: lload 2
      // 29ea: pop2
      // 29eb: pop2
      // 29ec: checkcast java/lang/CharSequence
      // 29ef: checkcast java/lang/CharSequence
      // 29f2: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 29f5: invokedynamic makeConcatWithConstants (Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001~" ]
      // 29fa: ldc2_w 6879474594058129766
      // 29fd: lload 2
      // 29fe: pop2
      // 29ff: pop2
      // 2a00: checkcast java/lang/String
      // 2a03: invokevirtual org/rusherhack/client/api/events/client/chat/EventChatMessage.setMessage (Ljava/lang/String;)V
      // 2a06: return
   }

   public Module_228DA0() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_228DA0.a J
      // 003: ldc2_w 139901447121642
      // 006: lxor
      // 007: lstore 1
      // 008: bipush 3
      // 009: aload 0
      // 00a: dup
      // 00b: dup_x2
      // 00c: sipush 7653
      // 00f: ldc2_w 6412715010236401859
      // 012: lload 1
      // 013: lxor
      // 014: pop2
      // 015: pop
      // 016: ldc_w "FancyChat"
      // 019: sipush 2205
      // 01c: ldc2_w 7655116058764729738
      // 01f: lload 1
      // 020: lxor
      // 021: pop2
      // 022: pop
      // 023: ldc_w "Makes your text look gamer"
      // 026: ldc2_w 6659495800005753551
      // 029: lload 1
      // 02a: pop2
      // 02b: pop2
      // 02c: getstatic org/rusherhack/client/api/feature/module/ModuleCategory.CHAT Lorg/rusherhack/client/api/feature/module/ModuleCategory;
      // 02f: invokespecial org/rusherhack/client/api/feature/module/ToggleableModule.<init> (Ljava/lang/String;Ljava/lang/String;Lorg/rusherhack/client/api/feature/module/ModuleCategory;)V
      // 032: new org/rusherhack/core/setting/EnumSetting
      // 035: aload 0
      // 036: dup
      // 037: pop2
      // 038: dup
      // 039: sipush 30923
      // 03c: ldc2_w 7301675928123715052
      // 03f: lload 1
      // 040: lxor
      // 041: pop2
      // 042: pop
      // 043: ldc_w "QIxC"
      // 046: ldc2_w 6655928862560851415
      // 049: lload 1
      // 04a: pop2
      // 04b: pop2
      // 04c: checkcast java/lang/String
      // 04f: pop
      // 050: ldc_w "Mode"
      // 053: ldc2_w 6657656728275809779
      // 056: lload 1
      // 057: pop2
      // 058: pop2
      // 059: getstatic org/rusherhack/client/impl/Enum_792E51.NHACK Lorg/rusherhack/client/impl/Enum_792E51;
      // 05c: invokespecial org/rusherhack/core/setting/EnumSetting.<init> (Ljava/lang/String;Ljava/lang/Enum;)V
      // 05f: putfield org/rusherhack/client/impl/Module_228DA0.ƕ Lorg/rusherhack/core/setting/EnumSetting;
      // 062: bipush 1
      // 063: dup
      // 064: pop2
      // 065: anewarray 88
      // 068: bipush 1
      // 069: dup
      // 06a: pop2
      // 06b: dup
      // 06c: bipush 5
      // 06d: bipush 3
      // 06e: ishr
      // 06f: bipush 1
      // 070: dup
      // 071: pop2
      // 072: ldc_w "\u20fb"
      // 075: ldc2_w 6659024362072690502
      // 078: lload 1
      // 079: pop2
      // 07a: pop2
      // 07b: checkcast java/lang/String
      // 07e: pop
      // 07f: ldc_w "₁"
      // 082: aastore
      // 083: dup
      // 084: bipush 4
      // 085: bipush 5
      // 086: ixor
      // 087: dup
      // 088: dup
      // 089: pop2
      // 08a: ldc_w "➦"
      // 08d: ldc2_w 6655928862560851415
      // 090: lload 1
      // 091: pop2
      // 092: pop2
      // 093: checkcast java/lang/String
      // 096: pop
      // 097: ldc_w "➀"
      // 09a: aastore
      // 09b: dup
      // 09c: bipush 2
      // 09d: bipush 1
      // 09e: dup
      // 09f: pop2
      // 0a0: ldc_w "ｫ"
      // 0a3: ldc2_w 6659024362072690502
      // 0a6: lload 1
      // 0a7: pop2
      // 0a8: pop2
      // 0a9: checkcast java/lang/String
      // 0ac: pop
      // 0ad: ldc_w "１"
      // 0b0: aastore
      // 0b1: putfield org/rusherhack/client/impl/Module_228DA0.ϻ [Ljava/lang/String;
      // 0b4: aload 0
      // 0b5: bipush 3
      // 0b6: bipush 1
      // 0b7: dup
      // 0b8: pop2
      // 0b9: anewarray 88
      // 0bc: bipush 1
      // 0bd: dup
      // 0be: pop2
      // 0bf: dup
      // 0c0: bipush 2
      // 0c1: bipush 5
      // 0c2: iand
      // 0c3: bipush 1
      // 0c4: dup
      // 0c5: pop2
      // 0c6: ldc_w "₤"
      // 0c9: ldc2_w 6655928862560851415
      // 0cc: lload 1
      // 0cd: pop2
      // 0ce: pop2
      // 0cf: checkcast java/lang/String
      // 0d2: pop
      // 0d3: ldc_w "₂"
      // 0d6: aastore
      // 0d7: dup
      // 0d8: bipush 3
      // 0d9: bipush 1
      // 0da: ishr
      // 0db: dup
      // 0dc: dup
      // 0dd: pop2
      // 0de: ldc_w "⟻"
      // 0e1: ldc2_w 6659024362072690502
      // 0e4: lload 1
      // 0e5: pop2
      // 0e6: pop2
      // 0e7: checkcast java/lang/String
      // 0ea: pop
      // 0eb: ldc_w "➁"
      // 0ee: aastore
      // 0ef: dup
      // 0f0: bipush 2
      // 0f1: bipush 1
      // 0f2: dup
      // 0f3: pop2
      // 0f4: ldc_w "Ｔ"
      // 0f7: ldc2_w 6655928862560851415
      // 0fa: lload 1
      // 0fb: pop2
      // 0fc: pop2
      // 0fd: checkcast java/lang/String
      // 100: pop
      // 101: ldc_w "２"
      // 104: aastore
      // 105: putfield org/rusherhack/client/impl/Module_228DA0.Л [Ljava/lang/String;
      // 108: aload 0
      // 109: bipush 3
      // 10a: bipush 1
      // 10b: dup
      // 10c: pop2
      // 10d: anewarray 88
      // 110: bipush 1
      // 111: dup
      // 112: pop2
      // 113: dup
      // 114: bipush 2
      // 115: bipush 5
      // 116: iand
      // 117: bipush 1
      // 118: dup
      // 119: pop2
      // 11a: ldc_w "\u20f9"
      // 11d: ldc2_w 6659024362072690502
      // 120: lload 1
      // 121: pop2
      // 122: pop2
      // 123: checkcast java/lang/String
      // 126: pop
      // 127: ldc_w "₃"
      // 12a: aastore
      // 12b: dup
      // 12c: bipush 3
      // 12d: bipush 1
      // 12e: ishr
      // 12f: dup
      // 130: dup
      // 131: pop2
      // 132: ldc_w "➤"
      // 135: ldc2_w 6655928862560851415
      // 138: lload 1
      // 139: pop2
      // 13a: pop2
      // 13b: checkcast java/lang/String
      // 13e: pop
      // 13f: ldc_w "➂"
      // 142: aastore
      // 143: dup
      // 144: bipush 2
      // 145: bipush 1
      // 146: dup
      // 147: pop2
      // 148: ldc_w "ｩ"
      // 14b: ldc2_w 6659024362072690502
      // 14e: lload 1
      // 14f: pop2
      // 150: pop2
      // 151: checkcast java/lang/String
      // 154: pop
      // 155: ldc_w "３"
      // 158: aastore
      // 159: putfield org/rusherhack/client/impl/Module_228DA0.Ĺ [Ljava/lang/String;
      // 15c: ldc2_w 6657573526691871913
      // 15f: lload 1
      // 160: pop2
      // 161: pop2
      // 162: invokestatic org/rusherhack/client/impl/Module_A8CD24.i ()Ljava/lang/String;
      // 165: aload 0
      // 166: bipush 3
      // 167: bipush 1
      // 168: dup
      // 169: pop2
      // 16a: anewarray 88
      // 16d: bipush 1
      // 16e: dup
      // 16f: pop2
      // 170: dup
      // 171: bipush 3
      // 172: bipush 2
      // 173: ishr
      // 174: bipush 1
      // 175: dup
      // 176: pop2
      // 177: ldc_w "₢"
      // 17a: ldc2_w 6655928862560851415
      // 17d: lload 1
      // 17e: pop2
      // 17f: pop2
      // 180: checkcast java/lang/String
      // 183: pop
      // 184: ldc_w "₄"
      // 187: aastore
      // 188: dup
      // 189: bipush 2
      // 18a: bipush 3
      // 18b: ixor
      // 18c: dup
      // 18d: dup
      // 18e: pop2
      // 18f: ldc_w "⟹"
      // 192: ldc2_w 6659024362072690502
      // 195: lload 1
      // 196: pop2
      // 197: pop2
      // 198: checkcast java/lang/String
      // 19b: pop
      // 19c: ldc_w "➃"
      // 19f: aastore
      // 1a0: dup
      // 1a1: bipush 2
      // 1a2: bipush 1
      // 1a3: dup
      // 1a4: pop2
      // 1a5: ldc_w "Ｒ"
      // 1a8: ldc2_w 6655928862560851415
      // 1ab: lload 1
      // 1ac: pop2
      // 1ad: pop2
      // 1ae: checkcast java/lang/String
      // 1b1: pop
      // 1b2: ldc_w "４"
      // 1b5: aastore
      // 1b6: putfield org/rusherhack/client/impl/Module_228DA0.Ε [Ljava/lang/String;
      // 1b9: aload 0
      // 1ba: bipush 3
      // 1bb: bipush 1
      // 1bc: dup
      // 1bd: pop2
      // 1be: anewarray 88
      // 1c1: bipush 1
      // 1c2: dup
      // 1c3: pop2
      // 1c4: dup
      // 1c5: bipush 3
      // 1c6: bipush 4
      // 1c7: iand
      // 1c8: bipush 1
      // 1c9: dup
      // 1ca: pop2
      // 1cb: ldc_w "\u20ff"
      // 1ce: ldc2_w 6659024362072690502
      // 1d1: lload 1
      // 1d2: pop2
      // 1d3: pop2
      // 1d4: checkcast java/lang/String
      // 1d7: pop
      // 1d8: ldc_w "₅"
      // 1db: aastore
      // 1dc: dup
      // 1dd: bipush 4
      // 1de: bipush 5
      // 1df: ixor
      // 1e0: dup
      // 1e1: dup
      // 1e2: pop2
      // 1e3: ldc_w "➢"
      // 1e6: ldc2_w 6655928862560851415
      // 1e9: lload 1
      // 1ea: pop2
      // 1eb: pop2
      // 1ec: checkcast java/lang/String
      // 1ef: pop
      // 1f0: ldc_w "➄"
      // 1f3: aastore
      // 1f4: dup
      // 1f5: bipush 2
      // 1f6: bipush 1
      // 1f7: dup
      // 1f8: pop2
      // 1f9: ldc_w "ｯ"
      // 1fc: ldc2_w 6659024362072690502
      // 1ff: lload 1
      // 200: pop2
      // 201: pop2
      // 202: checkcast java/lang/String
      // 205: pop
      // 206: ldc_w "５"
      // 209: aastore
      // 20a: putfield org/rusherhack/client/impl/Module_228DA0.œ [Ljava/lang/String;
      // 20d: astore 3
      // 20e: aload 0
      // 20f: bipush 3
      // 210: bipush 1
      // 211: dup
      // 212: pop2
      // 213: anewarray 88
      // 216: bipush 1
      // 217: dup
      // 218: pop2
      // 219: dup
      // 21a: bipush 5
      // 21b: bipush 3
      // 21c: ishr
      // 21d: bipush 1
      // 21e: dup
      // 21f: pop2
      // 220: ldc_w "₠"
      // 223: ldc2_w 6655928862560851415
      // 226: lload 1
      // 227: pop2
      // 228: pop2
      // 229: checkcast java/lang/String
      // 22c: pop
      // 22d: ldc_w "₆"
      // 230: aastore
      // 231: dup
      // 232: bipush 3
      // 233: bipush 5
      // 234: iand
      // 235: dup
      // 236: dup
      // 237: pop2
      // 238: ldc_w "⟿"
      // 23b: ldc2_w 6659024362072690502
      // 23e: lload 1
      // 23f: pop2
      // 240: pop2
      // 241: checkcast java/lang/String
      // 244: pop
      // 245: ldc_w "➅"
      // 248: aastore
      // 249: dup
      // 24a: bipush 2
      // 24b: bipush 1
      // 24c: dup
      // 24d: pop2
      // 24e: ldc_w "Ｐ"
      // 251: ldc2_w 6655928862560851415
      // 254: lload 1
      // 255: pop2
      // 256: pop2
      // 257: checkcast java/lang/String
      // 25a: pop
      // 25b: ldc_w "６"
      // 25e: aastore
      // 25f: putfield org/rusherhack/client/impl/Module_228DA0.Ő [Ljava/lang/String;
      // 262: aload 0
      // 263: bipush 3
      // 264: bipush 1
      // 265: dup
      // 266: pop2
      // 267: anewarray 88
      // 26a: bipush 1
      // 26b: dup
      // 26c: pop2
      // 26d: dup
      // 26e: bipush 3
      // 26f: bipush 3
      // 270: ixor
      // 271: bipush 1
      // 272: dup
      // 273: pop2
      // 274: ldc_w "\u20fd"
      // 277: ldc2_w 6659024362072690502
      // 27a: lload 1
      // 27b: pop2
      // 27c: pop2
      // 27d: checkcast java/lang/String
      // 280: pop
      // 281: ldc_w "₇"
      // 284: aastore
      // 285: dup
      // 286: bipush 3
      // 287: bipush 5
      // 288: iand
      // 289: dup
      // 28a: dup
      // 28b: pop2
      // 28c: ldc_w "➠"
      // 28f: ldc2_w 6655928862560851415
      // 292: lload 1
      // 293: pop2
      // 294: pop2
      // 295: checkcast java/lang/String
      // 298: pop
      // 299: ldc_w "➆"
      // 29c: aastore
      // 29d: dup
      // 29e: bipush 2
      // 29f: bipush 1
      // 2a0: dup
      // 2a1: pop2
      // 2a2: ldc_w "ｭ"
      // 2a5: ldc2_w 6659024362072690502
      // 2a8: lload 1
      // 2a9: pop2
      // 2aa: pop2
      // 2ab: checkcast java/lang/String
      // 2ae: pop
      // 2af: ldc_w "７"
      // 2b2: aastore
      // 2b3: putfield org/rusherhack/client/impl/Module_228DA0.Ž [Ljava/lang/String;
      // 2b6: aload 0
      // 2b7: bipush 3
      // 2b8: bipush 1
      // 2b9: dup
      // 2ba: pop2
      // 2bb: anewarray 88
      // 2be: bipush 1
      // 2bf: dup
      // 2c0: pop2
      // 2c1: dup
      // 2c2: bipush 3
      // 2c3: bipush 4
      // 2c4: iand
      // 2c5: bipush 1
      // 2c6: dup
      // 2c7: pop2
      // 2c8: ldc_w "₮"
      // 2cb: ldc2_w 6655928862560851415
      // 2ce: lload 1
      // 2cf: pop2
      // 2d0: pop2
      // 2d1: checkcast java/lang/String
      // 2d4: pop
      // 2d5: ldc_w "₈"
      // 2d8: aastore
      // 2d9: dup
      // 2da: bipush 3
      // 2db: bipush 1
      // 2dc: ishr
      // 2dd: dup
      // 2de: dup
      // 2df: pop2
      // 2e0: ldc_w "⟽"
      // 2e3: ldc2_w 6659024362072690502
      // 2e6: lload 1
      // 2e7: pop2
      // 2e8: pop2
      // 2e9: checkcast java/lang/String
      // 2ec: pop
      // 2ed: ldc_w "➇"
      // 2f0: aastore
      // 2f1: dup
      // 2f2: bipush 2
      // 2f3: bipush 1
      // 2f4: dup
      // 2f5: pop2
      // 2f6: ldc_w "＾"
      // 2f9: ldc2_w 6655928862560851415
      // 2fc: lload 1
      // 2fd: pop2
      // 2fe: pop2
      // 2ff: checkcast java/lang/String
      // 302: pop
      // 303: ldc_w "８"
      // 306: aastore
      // 307: putfield org/rusherhack/client/impl/Module_228DA0.ɀ [Ljava/lang/String;
      // 30a: aload 0
      // 30b: bipush 3
      // 30c: bipush 1
      // 30d: dup
      // 30e: pop2
      // 30f: anewarray 88
      // 312: bipush 1
      // 313: dup
      // 314: pop2
      // 315: dup
      // 316: bipush 3
      // 317: bipush 2
      // 318: ishr
      // 319: bipush 1
      // 31a: dup
      // 31b: pop2
      // 31c: ldc_w "\u20f3"
      // 31f: ldc2_w 6659024362072690502
      // 322: lload 1
      // 323: pop2
      // 324: pop2
      // 325: checkcast java/lang/String
      // 328: pop
      // 329: ldc_w "₉"
      // 32c: aastore
      // 32d: dup
      // 32e: bipush 3
      // 32f: bipush 1
      // 330: ishr
      // 331: dup
      // 332: dup
      // 333: pop2
      // 334: ldc_w "➮"
      // 337: ldc2_w 6655928862560851415
      // 33a: lload 1
      // 33b: pop2
      // 33c: pop2
      // 33d: checkcast java/lang/String
      // 340: pop
      // 341: ldc_w "➈"
      // 344: aastore
      // 345: dup
      // 346: bipush 2
      // 347: bipush 1
      // 348: dup
      // 349: pop2
      // 34a: ldc_w "｣"
      // 34d: ldc2_w 6659024362072690502
      // 350: lload 1
      // 351: pop2
      // 352: pop2
      // 353: checkcast java/lang/String
      // 356: pop
      // 357: ldc_w "９"
      // 35a: aastore
      // 35b: putfield org/rusherhack/client/impl/Module_228DA0.ո [Ljava/lang/String;
      // 35e: aload 0
      // 35f: bipush 4
      // 360: bipush 1
      // 361: dup
      // 362: pop2
      // 363: anewarray 88
      // 366: bipush 1
      // 367: dup
      // 368: pop2
      // 369: dup
      // 36a: bipush 5
      // 36b: bipush 3
      // 36c: ishr
      // 36d: bipush 1
      // 36e: dup
      // 36f: pop2
      // 370: ldc_w "₦"
      // 373: ldc2_w 6655928862560851415
      // 376: lload 1
      // 377: pop2
      // 378: pop2
      // 379: checkcast java/lang/String
      // 37c: pop
      // 37d: ldc_w "₀"
      // 380: aastore
      // 381: dup
      // 382: bipush 2
      // 383: bipush 3
      // 384: ixor
      // 385: dup
      // 386: dup
      // 387: pop2
      // 388: ldc_w " "
      // 38b: ldc2_w 6659024362072690502
      // 38e: lload 1
      // 38f: pop2
      // 390: pop2
      // 391: checkcast java/lang/String
      // 394: pop
      // 395: ldc_w "⁰"
      // 398: aastore
      // 399: dup
      // 39a: bipush 2
      // 39b: bipush 1
      // 39c: dup
      // 39d: pop2
      // 39e: ldc_w "Ⓦ"
      // 3a1: ldc2_w 6655928862560851415
      // 3a4: lload 1
      // 3a5: pop2
      // 3a6: pop2
      // 3a7: checkcast java/lang/String
      // 3aa: pop
      // 3ab: ldc_w "⓪"
      // 3ae: aastore
      // 3af: dup
      // 3b0: bipush 3
      // 3b1: bipush 1
      // 3b2: dup
      // 3b3: pop2
      // 3b4: ldc_w "ｪ"
      // 3b7: ldc2_w 6659024362072690502
      // 3ba: lload 1
      // 3bb: pop2
      // 3bc: pop2
      // 3bd: checkcast java/lang/String
      // 3c0: pop
      // 3c1: ldc_w "０"
      // 3c4: aastore
      // 3c5: putfield org/rusherhack/client/impl/Module_228DA0.ĺ [Ljava/lang/String;
      // 3c8: aload 0
      // 3c9: bipush 2
      // 3ca: bipush 3
      // 3cb: ixor
      // 3cc: dup
      // 3cd: dup
      // 3ce: pop2
      // 3cf: anewarray 88
      // 3d2: bipush 1
      // 3d3: dup
      // 3d4: pop2
      // 3d5: dup
      // 3d6: bipush 3
      // 3d7: bipush 2
      // 3d8: ishr
      // 3d9: bipush 1
      // 3da: dup
      // 3db: pop2
      // 3dc: ldc_w "Ｇ"
      // 3df: ldc2_w 6655928862560851415
      // 3e2: lload 1
      // 3e3: pop2
      // 3e4: pop2
      // 3e5: checkcast java/lang/String
      // 3e8: pop
      // 3e9: ldc_w "！"
      // 3ec: aastore
      // 3ed: putfield org/rusherhack/client/impl/Module_228DA0.C [Ljava/lang/String;
      // 3f0: aload 0
      // 3f1: bipush 5
      // 3f2: bipush 1
      // 3f3: dup
      // 3f4: pop2
      // 3f5: anewarray 88
      // 3f8: bipush 1
      // 3f9: dup
      // 3fa: pop2
      // 3fb: dup
      // 3fc: bipush 5
      // 3fd: bipush 3
      // 3fe: ishr
      // 3ff: bipush 1
      // 400: dup
      // 401: pop2
      // 402: ldc_w "∱"
      // 405: ldc2_w 6659024362072690502
      // 408: lload 1
      // 409: pop2
      // 40a: pop2
      // 40b: checkcast java/lang/String
      // 40e: pop
      // 40f: ldc_w "≋"
      // 412: aastore
      // 413: dup
      // 414: bipush 3
      // 415: bipush 5
      // 416: iand
      // 417: dup
      // 418: dup
      // 419: pop2
      // 41a: ldc_w "▷"
      // 41d: ldc2_w 6655928862560851415
      // 420: lload 1
      // 421: pop2
      // 422: pop2
      // 423: checkcast java/lang/String
      // 426: pop
      // 427: ldc_w "░"
      // 42a: aastore
      // 42b: dup
      // 42c: bipush 2
      // 42d: bipush 1
      // 42e: dup
      // 42f: pop2
      // 430: ldc_w "☟"
      // 433: ldc2_w 6659024362072690502
      // 436: lload 1
      // 437: pop2
      // 438: pop2
      // 439: checkcast java/lang/String
      // 43c: pop
      // 43d: ldc_w "♥"
      // 440: aastore
      // 441: dup
      // 442: bipush 3
      // 443: bipush 1
      // 444: dup
      // 445: pop2
      // 446: ldc_w " "
      // 449: ldc2_w 6655928862560851415
      // 44c: lload 1
      // 44d: pop2
      // 44e: pop2
      // 44f: checkcast java/lang/String
      // 452: pop
      // 453: ldc_w "•"
      // 456: aastore
      // 457: dup
      // 458: bipush 4
      // 459: bipush 1
      // 45a: dup
      // 45b: pop2
      // 45c: ldc_w "╺"
      // 45f: ldc2_w 6659024362072690502
      // 462: lload 1
      // 463: pop2
      // 464: pop2
      // 465: checkcast java/lang/String
      // 468: pop
      // 469: ldc_w "─"
      // 46c: aastore
      // 46d: putfield org/rusherhack/client/impl/Module_228DA0.Ԛ [Ljava/lang/String;
      // 470: aload 0
      // 471: sipush 1507
      // 474: ldc2_w 2105047137183191575
      // 477: lload 1
      // 478: lxor
      // 479: invokedynamic j (IJ)I bsm=org/rusherhack/client/impl/Module_228DA0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47e: bipush 1
      // 47f: dup
      // 480: pop2
      // 481: anewarray 88
      // 484: bipush 1
      // 485: dup
      // 486: pop2
      // 487: dup
      // 488: bipush 3
      // 489: bipush 2
      // 48a: ishr
      // 48b: bipush 1
      // 48c: dup
      // 48d: pop2
      // 48e: ldc_w "Ⓔ"
      // 491: ldc2_w 6655928862560851415
      // 494: lload 1
      // 495: pop2
      // 496: pop2
      // 497: checkcast java/lang/String
      // 49a: pop
      // 49b: ldc_w "⒜"
      // 49e: aastore
      // 49f: dup
      // 4a0: bipush 5
      // 4a1: bipush 2
      // 4a2: ishr
      // 4a3: dup
      // 4a4: dup
      // 4a5: pop2
      // 4a6: ldc_w "ⓦ"
      // 4a9: ldc2_w 6659024362072690502
      // 4ac: lload 1
      // 4ad: pop2
      // 4ae: pop2
      // 4af: checkcast java/lang/String
      // 4b2: pop
      // 4b3: ldc_w "⒜"
      // 4b6: aastore
      // 4b7: dup
      // 4b8: bipush 2
      // 4b9: bipush 1
      // 4ba: dup
      // 4bb: pop2
      // 4bc: ldc_w "⓶"
      // 4bf: ldc2_w 6655928862560851415
      // 4c2: lload 1
      // 4c3: pop2
      // 4c4: pop2
      // 4c5: checkcast java/lang/String
      // 4c8: pop
      // 4c9: ldc_w "ⓐ"
      // 4cc: aastore
      // 4cd: dup
      // 4ce: bipush 3
      // 4cf: bipush 1
      // 4d0: dup
      // 4d1: pop2
      // 4d2: ldc_w "［"
      // 4d5: ldc2_w 6659024362072690502
      // 4d8: lload 1
      // 4d9: pop2
      // 4da: pop2
      // 4db: checkcast java/lang/String
      // 4de: pop
      // 4df: ldc_w "ａ"
      // 4e2: aastore
      // 4e3: dup
      // 4e4: bipush 4
      // 4e5: bipush 1
      // 4e6: dup
      // 4e7: pop2
      // 4e8: ldc_w "⓶"
      // 4eb: ldc2_w 6655928862560851415
      // 4ee: lload 1
      // 4ef: pop2
      // 4f0: pop2
      // 4f1: checkcast java/lang/String
      // 4f4: pop
      // 4f5: ldc_w "ⓐ"
      // 4f8: aastore
      // 4f9: dup
      // 4fa: bipush 5
      // 4fb: bipush 1
      // 4fc: dup
      // 4fd: pop2
      // 4fe: ldc_w "［"
      // 501: ldc2_w 6659024362072690502
      // 504: lload 1
      // 505: pop2
      // 506: pop2
      // 507: checkcast java/lang/String
      // 50a: pop
      // 50b: ldc_w "ａ"
      // 50e: aastore
      // 50f: putfield org/rusherhack/client/impl/Module_228DA0.m [Ljava/lang/String;
      // 512: aload 0
      // 513: sipush 29965
      // 516: ldc2_w 8510557753299477213
      // 519: lload 1
      // 51a: lxor
      // 51b: invokedynamic j (IJ)I bsm=org/rusherhack/client/impl/Module_228DA0.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 520: bipush 1
      // 521: dup
      // 522: pop2
      // 523: anewarray 88
      // 526: bipush 1
      // 527: dup
      // 528: pop2
      // 529: dup
      // 52a: bipush 3
      // 52b: bipush 4
      // 52c: iand
      // 52d: bipush 1
      // 52e: dup
      // 52f: pop2
      // 530: ldc_w "Ⓕ"
      // 533: ldc2_w 6655928862560851415
      // 536: lload 1
      // 537: pop2
      // 538: pop2
      // 539: checkcast java/lang/String
      // 53c: pop
      // 53d: ldc_w "⒝"
      // 540: aastore
      // 541: dup
      // 542: bipush 3
      // 543: bipush 1
      // 544: ishr
      // 545: dup
      // 546: dup
      // 547: pop2
      // 548: ldc_w "⒫"
      // 54b: ldc2_w 6659024362072690502
      // 54e: lload 1
      // 54f: pop2
      // 550: pop2
      // 551: checkcast java/lang/String
      // 554: pop
      // 555: ldc_w "ⓑ"
      // 558: aastore
      // 559: dup
      // 55a: bipush 2
      // 55b: bipush 1
      // 55c: dup
      // 55d: pop2
      // 55e: ldc_w "､"
      // 561: ldc2_w 6655928862560851415
      // 564: lload 1
      // 565: pop2
      // 566: pop2
      // 567: checkcast java/lang/String
      // 56a: pop
      // 56b: ldc_w "ｂ"
      // 56e: aastore
      // 56f: dup
      // 570: bipush 3
      // 571: bipush 1
      // 572: dup
      // 573: pop2
      // 574: ldc_w "ⓧ"
      // 577: ldc2_w 6659024362072690502
      // 57a: lload 1
      // 57b: pop2
      // 57c: pop2
      // 57d: checkcast java/lang/String
      // 580: pop
      // 581: ldc_w "⒝"
      // 584: aastore
      // 585: dup
      // 586: bipush 4
      // 587: bipush 1
      // 588: dup
      // 589: pop2
      // 58a: ldc_w "⓷"
      // 58d: ldc2_w 6655928862560851415
      // 590: lload 1
      // 591: pop2
      // 592: pop2
      // 593: checkcast java/lang/String
      // 596: pop
      // 597: ldc_w "ⓑ"
      // 59a: aastore
      // 59b: dup
      // 59c: bipush 5
      // 59d: bipush 1
      // 59e: dup
      // 59f: pop2
      // 5a0: ldc_w "Ｘ"
      // 5a3: ldc2_w 6659024362072690502
      // 5a6: lload 1
      // 5a7: pop2
      // 5a8: pop2
      // 5a9: checkcast java/lang/String
      // 5ac: pop
      // 5ad: ldc_w "ｂ"
      // 5b0: aastore
      // 5b1: putfield org/rusherhack/client/impl/Module_228DA0.Լ [Ljava/lang/String;
      // 5b4: aload 0
      // 5b5: bipush 3
      // 5b6: bipush 1
      // 5b7: dup
      // 5b8: pop2
      // 5b9: anewarray 88
      // 5bc: bipush 1
      // 5bd: dup
      // 5be: pop2
      // 5bf: dup
      // 5c0: bipush 3
      // 5c1: bipush 4
      // 5c2: iand
      // 5c3: bipush 1
      // 5c4: dup
      // 5c5: pop2
      // 5c6: ldc_w "Ⓒ"
      // 5c9: ldc2_w 6655928862560851415
      // 5cc: lload 1
      // 5cd: pop2
      // 5ce: pop2
      // 5cf: checkcast java/lang/String
      // 5d2: pop
      // 5d3: ldc_w "⒞"
      // 5d6: aastore
      // 5d7: dup
      // 5d8: bipush 3
      // 5d9: bipush 5
      // 5da: iand
      // 5db: dup
      // 5dc: dup
      // 5dd: pop2
      // 5de: ldc_w "⒨"
      // 5e1: ldc2_w 6659024362072690502
      // 5e4: lload 1
      // 5e5: pop2
      // 5e6: pop2
      // 5e7: checkcast java/lang/String
      // 5ea: pop
      // 5eb: ldc_w "ⓒ"
      // 5ee: aastore
      // 5ef: dup
      // 5f0: bipush 2
      // 5f1: bipush 1
      // 5f2: dup
      // 5f3: pop2
      // 5f4: ldc_w "･"
      // 5f7: ldc2_w 6655928862560851415
      // 5fa: lload 1
      // 5fb: pop2
      // 5fc: pop2
      // 5fd: checkcast java/lang/String
      // 600: pop
      // 601: ldc_w "ｃ"
      // 604: aastore
      // 605: putfield org/rusherhack/client/impl/Module_228DA0.Ѡ [Ljava/lang/String;
      // 608: aload 0
      // 609: bipush 3
      // 60a: bipush 1
      // 60b: dup
      // 60c: pop2
      // 60d: anewarray 88
      // 610: bipush 1
      // 611: dup
      // 612: pop2
      // 613: dup
      // 614: bipush 5
      // 615: bipush 3
      // 616: ishr
      // 617: bipush 1
      // 618: dup
      // 619: pop2
      // 61a: ldc_w "ⓥ"
      // 61d: ldc2_w 6659024362072690502
      // 620: lload 1
      // 621: pop2
      // 622: pop2
      // 623: checkcast java/lang/String
      // 626: pop
      // 627: ldc_w "⒟"
      // 62a: aastore
      // 62b: dup
      // 62c: bipush 2
      // 62d: bipush 3
      // 62e: ixor
      // 62f: dup
      // 630: dup
      // 631: pop2
      // 632: ldc_w "⓵"
      // 635: ldc2_w 6655928862560851415
      // 638: lload 1
      // 639: pop2
      // 63a: pop2
      // 63b: checkcast java/lang/String
      // 63e: pop
      // 63f: ldc_w "ⓓ"
      // 642: aastore
      // 643: dup
      // 644: bipush 2
      // 645: bipush 1
      // 646: dup
      // 647: pop2
      // 648: ldc_w "＾"
      // 64b: ldc2_w 6659024362072690502
      // 64e: lload 1
      // 64f: pop2
      // 650: pop2
      // 651: checkcast java/lang/String
      // 654: pop
      // 655: ldc_w "ｄ"
      // 658: aastore
      // 659: putfield org/rusherhack/client/impl/Module_228DA0.У [Ljava/lang/String;
      // 65c: aload 0
      // 65d: bipush 3
      // 65e: bipush 1
      // 65f: dup
      // 660: pop2
      // 661: anewarray 88
      // 664: bipush 1
      // 665: dup
      // 666: pop2
      // 667: dup
      // 668: bipush 2
      // 669: bipush 5
      // 66a: iand
      // 66b: bipush 1
      // 66c: dup
      // 66d: pop2
      // 66e: ldc_w "⓲"
      // 671: ldc2_w 6655928862560851415
      // 674: lload 1
      // 675: pop2
      // 676: pop2
      // 677: checkcast java/lang/String
      // 67a: pop
      // 67b: ldc_w "ⓔ"
      // 67e: aastore
      // 67f: dup
      // 680: bipush 2
      // 681: bipush 3
      // 682: ixor
      // 683: dup
      // 684: dup
      // 685: pop2
      // 686: ldc_w "ⓚ"
      // 689: ldc2_w 6659024362072690502
      // 68c: lload 1
      // 68d: pop2
      // 68e: pop2
      // 68f: checkcast java/lang/String
      // 692: pop
      // 693: ldc_w "⒠"
      // 696: aastore
      // 697: dup
      // 698: bipush 2
      // 699: bipush 1
      // 69a: dup
      // 69b: pop2
      // 69c: ldc_w "｣"
      // 69f: ldc2_w 6655928862560851415
      // 6a2: lload 1
      // 6a3: pop2
      // 6a4: pop2
      // 6a5: checkcast java/lang/String
      // 6a8: pop
      // 6a9: ldc_w "ｅ"
      // 6ac: aastore
      // 6ad: putfield org/rusherhack/client/impl/Module_228DA0.Ή [Ljava/lang/String;
      // 6b0: aload 0
      // 6b1: bipush 3
      // 6b2: bipush 1
      // 6b3: dup
      // 6b4: pop2
      // 6b5: anewarray 88
      // 6b8: bipush 1
      // 6b9: dup
      // 6ba: pop2
      // 6bb: dup
      // 6bc: bipush 3
      // 6bd: bipush 2
      // 6be: ishr
      // 6bf: bipush 1
      // 6c0: dup
      // 6c1: pop2
      // 6c2: ldc_w "＼"
      // 6c5: ldc2_w 6659024362072690502
      // 6c8: lload 1
      // 6c9: pop2
      // 6ca: pop2
      // 6cb: checkcast java/lang/String
      // 6ce: pop
      // 6cf: ldc_w "ｆ"
      // 6d2: aastore
      // 6d3: dup
      // 6d4: bipush 3
      // 6d5: bipush 1
      // 6d6: ishr
      // 6d7: dup
      // 6d8: dup
      // 6d9: pop2
      // 6da: ldc_w "⓳"
      // 6dd: ldc2_w 6655928862560851415
      // 6e0: lload 1
      // 6e1: pop2
      // 6e2: pop2
      // 6e3: checkcast java/lang/String
      // 6e6: pop
      // 6e7: ldc_w "ⓕ"
      // 6ea: aastore
      // 6eb: dup
      // 6ec: bipush 2
      // 6ed: bipush 1
      // 6ee: dup
      // 6ef: pop2
      // 6f0: ldc_w "ⓛ"
      // 6f3: ldc2_w 6659024362072690502
      // 6f6: lload 1
      // 6f7: pop2
      // 6f8: pop2
      // 6f9: checkcast java/lang/String
      // 6fc: pop
      // 6fd: ldc_w "⒡"
      // 700: aastore
      // 701: putfield org/rusherhack/client/impl/Module_228DA0.ț [Ljava/lang/String;
      // 704: aload 0
      // 705: bipush 3
      // 706: bipush 1
      // 707: dup
      // 708: pop2
      // 709: anewarray 88
      // 70c: bipush 1
      // 70d: dup
      // 70e: pop2
      // 70f: dup
      // 710: bipush 5
      // 711: bipush 3
      // 712: ishr
      // 713: bipush 1
      // 714: dup
      // 715: pop2
      // 716: ldc_w "⒄"
      // 719: ldc2_w 6655928862560851415
      // 71c: lload 1
      // 71d: pop2
      // 71e: pop2
      // 71f: checkcast java/lang/String
      // 722: pop
      // 723: ldc_w "⒢"
      // 726: aastore
      // 727: dup
      // 728: bipush 5
      // 729: bipush 2
      // 72a: ishr
      // 72b: dup
      // 72c: dup
      // 72d: pop2
      // 72e: ldc_w "⒬"
      // 731: ldc2_w 6659024362072690502
      // 734: lload 1
      // 735: pop2
      // 736: pop2
      // 737: checkcast java/lang/String
      // 73a: pop
      // 73b: ldc_w "ⓖ"
      // 73e: aastore
      // 73f: dup
      // 740: bipush 2
      // 741: bipush 1
      // 742: dup
      // 743: pop2
      // 744: ldc_w "｡"
      // 747: ldc2_w 6655928862560851415
      // 74a: lload 1
      // 74b: pop2
      // 74c: pop2
      // 74d: checkcast java/lang/String
      // 750: pop
      // 751: ldc_w "ｇ"
      // 754: aastore
      // 755: putfield org/rusherhack/client/impl/Module_228DA0.Ԇ [Ljava/lang/String;
      // 758: aload 0
      // 759: bipush 3
      // 75a: bipush 1
      // 75b: dup
      // 75c: pop2
      // 75d: anewarray 88
      // 760: bipush 1
      // 761: dup
      // 762: pop2
      // 763: dup
      // 764: bipush 5
      // 765: bipush 3
      // 766: ishr
      // 767: bipush 1
      // 768: dup
      // 769: pop2
      // 76a: ldc_w "⒭"
      // 76d: ldc2_w 6659024362072690502
      // 770: lload 1
      // 771: pop2
      // 772: pop2
      // 773: checkcast java/lang/String
      // 776: pop
      // 777: ldc_w "ⓗ"
      // 77a: aastore
      // 77b: dup
      // 77c: bipush 2
      // 77d: bipush 3
      // 77e: ixor
      // 77f: dup
      // 780: dup
      // 781: pop2
      // 782: ldc_w "⒅"
      // 785: ldc2_w 6655928862560851415
      // 788: lload 1
      // 789: pop2
      // 78a: pop2
      // 78b: checkcast java/lang/String
      // 78e: pop
      // 78f: ldc_w "⒣"
      // 792: aastore
      // 793: dup
      // 794: bipush 2
      // 795: bipush 1
      // 796: dup
      // 797: pop2
      // 798: ldc_w "Ｒ"
      // 79b: ldc2_w 6659024362072690502
      // 79e: lload 1
      // 79f: pop2
      // 7a0: pop2
      // 7a1: checkcast java/lang/String
      // 7a4: pop
      // 7a5: ldc_w "ｈ"
      // 7a8: aastore
      // 7a9: putfield org/rusherhack/client/impl/Module_228DA0.Ъ [Ljava/lang/String;
      // 7ac: aload 0
      // 7ad: bipush 3
      // 7ae: bipush 1
      // 7af: dup
      // 7b0: pop2
      // 7b1: anewarray 88
      // 7b4: bipush 1
      // 7b5: dup
      // 7b6: pop2
      // 7b7: dup
      // 7b8: bipush 5
      // 7b9: bipush 3
      // 7ba: ishr
      // 7bb: bipush 1
      // 7bc: dup
      // 7bd: pop2
      // 7be: ldc_w "ｯ"
      // 7c1: ldc2_w 6655928862560851415
      // 7c4: lload 1
      // 7c5: pop2
      // 7c6: pop2
      // 7c7: checkcast java/lang/String
      // 7ca: pop
      // 7cb: ldc_w "ｉ"
      // 7ce: aastore
      // 7cf: dup
      // 7d0: bipush 2
      // 7d1: bipush 3
      // 7d2: ixor
      // 7d3: dup
      // 7d4: dup
      // 7d5: pop2
      // 7d6: ldc_w "⒢"
      // 7d9: ldc2_w 6659024362072690502
      // 7dc: lload 1
      // 7dd: pop2
      // 7de: pop2
      // 7df: checkcast java/lang/String
      // 7e2: pop
      // 7e3: ldc_w "ⓘ"
      // 7e6: aastore
      // 7e7: dup
      // 7e8: bipush 2
      // 7e9: bipush 1
      // 7ea: dup
      // 7eb: pop2
      // 7ec: ldc_w "⒂"
      // 7ef: ldc2_w 6655928862560851415
      // 7f2: lload 1
      // 7f3: pop2
      // 7f4: pop2
      // 7f5: checkcast java/lang/String
      // 7f8: pop
      // 7f9: ldc_w "⒤"
      // 7fc: aastore
      // 7fd: putfield org/rusherhack/client/impl/Module_228DA0.Į [Ljava/lang/String;
      // 800: aload 0
      // 801: bipush 3
      // 802: bipush 1
      // 803: dup
      // 804: pop2
      // 805: anewarray 88
      // 808: bipush 1
      // 809: dup
      // 80a: pop2
      // 80b: dup
      // 80c: bipush 3
      // 80d: bipush 3
      // 80e: ixor
      // 80f: bipush 1
      // 810: dup
      // 811: pop2
      // 812: ldc_w "⒣"
      // 815: ldc2_w 6659024362072690502
      // 818: lload 1
      // 819: pop2
      // 81a: pop2
      // 81b: checkcast java/lang/String
      // 81e: pop
      // 81f: ldc_w "ⓙ"
      // 822: aastore
      // 823: dup
      // 824: bipush 3
      // 825: bipush 5
      // 826: iand
      // 827: dup
      // 828: dup
      // 829: pop2
      // 82a: ldc_w "⒃"
      // 82d: ldc2_w 6655928862560851415
      // 830: lload 1
      // 831: pop2
      // 832: pop2
      // 833: checkcast java/lang/String
      // 836: pop
      // 837: ldc_w "⒥"
      // 83a: aastore
      // 83b: dup
      // 83c: bipush 2
      // 83d: bipush 1
      // 83e: dup
      // 83f: pop2
      // 840: ldc_w "Ｐ"
      // 843: ldc2_w 6659024362072690502
      // 846: lload 1
      // 847: pop2
      // 848: pop2
      // 849: checkcast java/lang/String
      // 84c: pop
      // 84d: ldc_w "ｊ"
      // 850: aastore
      // 851: putfield org/rusherhack/client/impl/Module_228DA0.Ο [Ljava/lang/String;
      // 854: aload 0
      // 855: bipush 3
      // 856: bipush 1
      // 857: dup
      // 858: pop2
      // 859: anewarray 88
      // 85c: bipush 1
      // 85d: dup
      // 85e: pop2
      // 85f: dup
      // 860: bipush 3
      // 861: bipush 2
      // 862: ishr
      // 863: bipush 1
      // 864: dup
      // 865: pop2
      // 866: ldc_w "ｭ"
      // 869: ldc2_w 6655928862560851415
      // 86c: lload 1
      // 86d: pop2
      // 86e: pop2
      // 86f: checkcast java/lang/String
      // 872: pop
      // 873: ldc_w "ｋ"
      // 876: aastore
      // 877: dup
      // 878: bipush 4
      // 879: bipush 5
      // 87a: ixor
      // 87b: dup
      // 87c: dup
      // 87d: pop2
      // 87e: ldc_w "ⓜ"
      // 881: ldc2_w 6659024362072690502
      // 884: lload 1
      // 885: pop2
      // 886: pop2
      // 887: checkcast java/lang/String
      // 88a: pop
      // 88b: ldc_w "⒦"
      // 88e: aastore
      // 88f: dup
      // 890: bipush 2
      // 891: bipush 1
      // 892: dup
      // 893: pop2
      // 894: ldc_w "ｭ"
      // 897: ldc2_w 6655928862560851415
      // 89a: lload 1
      // 89b: pop2
      // 89c: pop2
      // 89d: checkcast java/lang/String
      // 8a0: pop
      // 8a1: ldc_w "ｋ"
      // 8a4: aastore
      // 8a5: putfield org/rusherhack/client/impl/Module_228DA0.ѭ [Ljava/lang/String;
      // 8a8: aload 0
      // 8a9: bipush 3
      // 8aa: bipush 1
      // 8ab: dup
      // 8ac: pop2
      // 8ad: anewarray 88
      // 8b0: bipush 1
      // 8b1: dup
      // 8b2: pop2
      // 8b3: dup
      // 8b4: bipush 3
      // 8b5: bipush 3
      // 8b6: ixor
      // 8b7: bipush 1
      // 8b8: dup
      // 8b9: pop2
      // 8ba: ldc_w "Ｖ"
      // 8bd: ldc2_w 6659024362072690502
      // 8c0: lload 1
      // 8c1: pop2
      // 8c2: pop2
      // 8c3: checkcast java/lang/String
      // 8c6: pop
      // 8c7: ldc_w "ｌ"
      // 8ca: aastore
      // 8cb: dup
      // 8cc: bipush 3
      // 8cd: bipush 5
      // 8ce: iand
      // 8cf: dup
      // 8d0: dup
      // 8d1: pop2
      // 8d2: ldc_w "⒁"
      // 8d5: ldc2_w 6655928862560851415
      // 8d8: lload 1
      // 8d9: pop2
      // 8da: pop2
      // 8db: checkcast java/lang/String
      // 8de: pop
      // 8df: ldc_w "⒧"
      // 8e2: aastore
      // 8e3: dup
      // 8e4: bipush 2
      // 8e5: bipush 1
      // 8e6: dup
      // 8e7: pop2
      // 8e8: ldc_w "⒡"
      // 8eb: ldc2_w 6659024362072690502
      // 8ee: lload 1
      // 8ef: pop2
      // 8f0: pop2
      // 8f1: checkcast java/lang/String
      // 8f4: pop
      // 8f5: ldc_w "ⓛ"
      // 8f8: aastore
      // 8f9: putfield org/rusherhack/client/impl/Module_228DA0.ԥ [Ljava/lang/String;
      // 8fc: aload 0
      // 8fd: bipush 3
      // 8fe: bipush 1
      // 8ff: dup
      // 900: pop2
      // 901: anewarray 88
      // 904: bipush 1
      // 905: dup
      // 906: pop2
      // 907: dup
      // 908: bipush 3
      // 909: bipush 4
      // 90a: iand
      // 90b: bipush 1
      // 90c: dup
      // 90d: pop2
      // 90e: ldc_w "⓺"
      // 911: ldc2_w 6655928862560851415
      // 914: lload 1
      // 915: pop2
      // 916: pop2
      // 917: checkcast java/lang/String
      // 91a: pop
      // 91b: ldc_w "ⓜ"
      // 91e: aastore
      // 91f: dup
      // 920: bipush 3
      // 921: bipush 1
      // 922: ishr
      // 923: dup
      // 924: dup
      // 925: pop2
      // 926: ldc_w "ⓒ"
      // 929: ldc2_w 6659024362072690502
      // 92c: lload 1
      // 92d: pop2
      // 92e: pop2
      // 92f: checkcast java/lang/String
      // 932: pop
      // 933: ldc_w "⒨"
      // 936: aastore
      // 937: dup
      // 938: bipush 2
      // 939: bipush 1
      // 93a: dup
      // 93b: pop2
      // 93c: ldc_w "ｫ"
      // 93f: ldc2_w 6655928862560851415
      // 942: lload 1
      // 943: pop2
      // 944: pop2
      // 945: checkcast java/lang/String
      // 948: pop
      // 949: ldc_w "ｍ"
      // 94c: aastore
      // 94d: putfield org/rusherhack/client/impl/Module_228DA0.ǆ [Ljava/lang/String;
      // 950: aload 0
      // 951: bipush 3
      // 952: bipush 1
      // 953: dup
      // 954: pop2
      // 955: anewarray 88
      // 958: bipush 1
      // 959: dup
      // 95a: pop2
      // 95b: dup
      // 95c: bipush 2
      // 95d: bipush 5
      // 95e: iand
      // 95f: bipush 1
      // 960: dup
      // 961: pop2
      // 962: ldc_w "Ｔ"
      // 965: ldc2_w 6659024362072690502
      // 968: lload 1
      // 969: pop2
      // 96a: pop2
      // 96b: checkcast java/lang/String
      // 96e: pop
      // 96f: ldc_w "ｎ"
      // 972: aastore
      // 973: dup
      // 974: bipush 3
      // 975: bipush 1
      // 976: ishr
      // 977: dup
      // 978: dup
      // 979: pop2
      // 97a: ldc_w "⒏"
      // 97d: ldc2_w 6655928862560851415
      // 980: lload 1
      // 981: pop2
      // 982: pop2
      // 983: checkcast java/lang/String
      // 986: pop
      // 987: ldc_w "⒩"
      // 98a: aastore
      // 98b: dup
      // 98c: bipush 2
      // 98d: bipush 1
      // 98e: dup
      // 98f: pop2
      // 990: ldc_w "⒧"
      // 993: ldc2_w 6659024362072690502
      // 996: lload 1
      // 997: pop2
      // 998: pop2
      // 999: checkcast java/lang/String
      // 99c: pop
      // 99d: ldc_w "ⓝ"
      // 9a0: aastore
      // 9a1: putfield org/rusherhack/client/impl/Module_228DA0.Ÿ [Ljava/lang/String;
      // 9a4: aload 0
      // 9a5: bipush 3
      // 9a6: bipush 1
      // 9a7: dup
      // 9a8: pop2
      // 9a9: anewarray 88
      // 9ac: bipush 1
      // 9ad: dup
      // 9ae: pop2
      // 9af: dup
      // 9b0: bipush 2
      // 9b1: bipush 5
      // 9b2: iand
      // 9b3: bipush 1
      // 9b4: dup
      // 9b5: pop2
      // 9b6: ldc_w "⒌"
      // 9b9: ldc2_w 6655928862560851415
      // 9bc: lload 1
      // 9bd: pop2
      // 9be: pop2
      // 9bf: checkcast java/lang/String
      // 9c2: pop
      // 9c3: ldc_w "⒪"
      // 9c6: aastore
      // 9c7: dup
      // 9c8: bipush 3
      // 9c9: bipush 1
      // 9ca: ishr
      // 9cb: dup
      // 9cc: dup
      // 9cd: pop2
      // 9ce: ldc_w "⒤"
      // 9d1: ldc2_w 6659024362072690502
      // 9d4: lload 1
      // 9d5: pop2
      // 9d6: pop2
      // 9d7: checkcast java/lang/String
      // 9da: pop
      // 9db: ldc_w "ⓞ"
      // 9de: aastore
      // 9df: dup
      // 9e0: bipush 2
      // 9e1: bipush 1
      // 9e2: dup
      // 9e3: pop2
      // 9e4: ldc_w "ｩ"
      // 9e7: ldc2_w 6655928862560851415
      // 9ea: lload 1
      // 9eb: pop2
      // 9ec: pop2
      // 9ed: checkcast java/lang/String
      // 9f0: pop
      // 9f1: ldc_w "ｏ"
      // 9f4: aastore
      // 9f5: putfield org/rusherhack/client/impl/Module_228DA0.ԛ [Ljava/lang/String;
      // 9f8: aload 0
      // 9f9: bipush 3
      // 9fa: bipush 1
      // 9fb: dup
      // 9fc: pop2
      // 9fd: anewarray 88
      // a00: bipush 1
      // a01: dup
      // a02: pop2
      // a03: dup
      // a04: bipush 3
      // a05: bipush 2
      // a06: ishr
      // a07: bipush 1
      // a08: dup
      // a09: pop2
      // a0a: ldc_w "⒥"
      // a0d: ldc2_w 6659024362072690502
      // a10: lload 1
      // a11: pop2
      // a12: pop2
      // a13: checkcast java/lang/String
      // a16: pop
      // a17: ldc_w "ⓟ"
      // a1a: aastore
      // a1b: dup
      // a1c: bipush 3
      // a1d: bipush 5
      // a1e: iand
      // a1f: dup
      // a20: dup
      // a21: pop2
      // a22: ldc_w "⒍"
      // a25: ldc2_w 6655928862560851415
      // a28: lload 1
      // a29: pop2
      // a2a: pop2
      // a2b: checkcast java/lang/String
      // a2e: pop
      // a2f: ldc_w "⒫"
      // a32: aastore
      // a33: dup
      // a34: bipush 2
      // a35: bipush 1
      // a36: dup
      // a37: pop2
      // a38: ldc_w "Ｊ"
      // a3b: ldc2_w 6659024362072690502
      // a3e: lload 1
      // a3f: pop2
      // a40: pop2
      // a41: checkcast java/lang/String
      // a44: pop
      // a45: ldc_w "ｐ"
      // a48: aastore
      // a49: putfield org/rusherhack/client/impl/Module_228DA0.ȏ [Ljava/lang/String;
      // a4c: aload 0
      // a4d: bipush 3
      // a4e: bipush 1
      // a4f: dup
      // a50: pop2
      // a51: anewarray 88
      // a54: bipush 1
      // a55: dup
      // a56: pop2
      // a57: dup
      // a58: bipush 3
      // a59: bipush 4
      // a5a: iand
      // a5b: bipush 1
      // a5c: dup
      // a5d: pop2
      // a5e: ldc_w "⒊"
      // a61: ldc2_w 6655928862560851415
      // a64: lload 1
      // a65: pop2
      // a66: pop2
      // a67: checkcast java/lang/String
      // a6a: pop
      // a6b: ldc_w "⒬"
      // a6e: aastore
      // a6f: dup
      // a70: bipush 2
      // a71: bipush 3
      // a72: ixor
      // a73: dup
      // a74: dup
      // a75: pop2
      // a76: ldc_w "⒚"
      // a79: ldc2_w 6659024362072690502
      // a7c: lload 1
      // a7d: pop2
      // a7e: pop2
      // a7f: checkcast java/lang/String
      // a82: pop
      // a83: ldc_w "ⓠ"
      // a86: aastore
      // a87: dup
      // a88: bipush 2
      // a89: bipush 1
      // a8a: dup
      // a8b: pop2
      // a8c: ldc_w "ｷ"
      // a8f: ldc2_w 6655928862560851415
      // a92: lload 1
      // a93: pop2
      // a94: pop2
      // a95: checkcast java/lang/String
      // a98: pop
      // a99: ldc_w "ｑ"
      // a9c: aastore
      // a9d: putfield org/rusherhack/client/impl/Module_228DA0.Ԧ [Ljava/lang/String;
      // aa0: aload 0
      // aa1: bipush 3
      // aa2: bipush 1
      // aa3: dup
      // aa4: pop2
      // aa5: anewarray 88
      // aa8: bipush 1
      // aa9: dup
      // aaa: pop2
      // aab: dup
      // aac: bipush 3
      // aad: bipush 2
      // aae: ishr
      // aaf: bipush 1
      // ab0: dup
      // ab1: pop2
      // ab2: ldc_w "ⓗ"
      // ab5: ldc2_w 6659024362072690502
      // ab8: lload 1
      // ab9: pop2
      // aba: pop2
      // abb: checkcast java/lang/String
      // abe: pop
      // abf: ldc_w "⒭"
      // ac2: aastore
      // ac3: dup
      // ac4: bipush 3
      // ac5: bipush 5
      // ac6: iand
      // ac7: dup
      // ac8: dup
      // ac9: pop2
      // aca: ldc_w "Ⓡ"
      // acd: ldc2_w 6655928862560851415
      // ad0: lload 1
      // ad1: pop2
      // ad2: pop2
      // ad3: checkcast java/lang/String
      // ad6: pop
      // ad7: ldc_w "ⓡ"
      // ada: aastore
      // adb: dup
      // adc: bipush 2
      // add: bipush 1
      // ade: dup
      // adf: pop2
      // ae0: ldc_w "Ｈ"
      // ae3: ldc2_w 6659024362072690502
      // ae6: lload 1
      // ae7: pop2
      // ae8: pop2
      // ae9: checkcast java/lang/String
      // aec: pop
      // aed: ldc_w "ｒ"
      // af0: aastore
      // af1: putfield org/rusherhack/client/impl/Module_228DA0.Ԅ [Ljava/lang/String;
      // af4: aload 0
      // af5: bipush 3
      // af6: bipush 1
      // af7: dup
      // af8: pop2
      // af9: anewarray 88
      // afc: bipush 1
      // afd: dup
      // afe: pop2
      // aff: dup
      // b00: bipush 2
      // b01: bipush 5
      // b02: iand
      // b03: bipush 1
      // b04: dup
      // b05: pop2
      // b06: ldc_w "ｵ"
      // b09: ldc2_w 6655928862560851415
      // b0c: lload 1
      // b0d: pop2
      // b0e: pop2
      // b0f: checkcast java/lang/String
      // b12: pop
      // b13: ldc_w "ｓ"
      // b16: aastore
      // b17: dup
      // b18: bipush 2
      // b19: bipush 3
      // b1a: ixor
      // b1b: dup
      // b1c: dup
      // b1d: pop2
      // b1e: ldc_w "ⓔ"
      // b21: ldc2_w 6659024362072690502
      // b24: lload 1
      // b25: pop2
      // b26: pop2
      // b27: checkcast java/lang/String
      // b2a: pop
      // b2b: ldc_w "⒮"
      // b2e: aastore
      // b2f: dup
      // b30: bipush 2
      // b31: bipush 1
      // b32: dup
      // b33: pop2
      // b34: ldc_w "Ⓞ"
      // b37: ldc2_w 6655928862560851415
      // b3a: lload 1
      // b3b: pop2
      // b3c: pop2
      // b3d: checkcast java/lang/String
      // b40: pop
      // b41: ldc_w "ⓢ"
      // b44: aastore
      // b45: putfield org/rusherhack/client/impl/Module_228DA0.ɠ [Ljava/lang/String;
      // b48: aload 0
      // b49: bipush 3
      // b4a: bipush 1
      // b4b: dup
      // b4c: pop2
      // b4d: anewarray 88
      // b50: bipush 1
      // b51: dup
      // b52: pop2
      // b53: dup
      // b54: bipush 3
      // b55: bipush 4
      // b56: iand
      // b57: bipush 1
      // b58: dup
      // b59: pop2
      // b5a: ldc_w "⒙"
      // b5d: ldc2_w 6659024362072690502
      // b60: lload 1
      // b61: pop2
      // b62: pop2
      // b63: checkcast java/lang/String
      // b66: pop
      // b67: ldc_w "ⓣ"
      // b6a: aastore
      // b6b: dup
      // b6c: bipush 2
      // b6d: bipush 3
      // b6e: ixor
      // b6f: dup
      // b70: dup
      // b71: pop2
      // b72: ldc_w "⒉"
      // b75: ldc2_w 6655928862560851415
      // b78: lload 1
      // b79: pop2
      // b7a: pop2
      // b7b: checkcast java/lang/String
      // b7e: pop
      // b7f: ldc_w "⒯"
      // b82: aastore
      // b83: dup
      // b84: bipush 2
      // b85: bipush 1
      // b86: dup
      // b87: pop2
      // b88: ldc_w "Ｎ"
      // b8b: ldc2_w 6659024362072690502
      // b8e: lload 1
      // b8f: pop2
      // b90: pop2
      // b91: checkcast java/lang/String
      // b94: pop
      // b95: ldc_w "ｔ"
      // b98: aastore
      // b99: putfield org/rusherhack/client/impl/Module_228DA0.Ǟ [Ljava/lang/String;
      // b9c: aload 0
      // b9d: bipush 3
      // b9e: bipush 1
      // b9f: dup
      // ba0: pop2
      // ba1: anewarray 88
      // ba4: bipush 1
      // ba5: dup
      // ba6: pop2
      // ba7: dup
      // ba8: bipush 0
      // ba9: bipush 1
      // baa: dup
      // bab: pop2
      // bac: ldc_w "⒖"
      // baf: ldc2_w 6655928862560851415
      // bb2: lload 1
      // bb3: pop2
      // bb4: pop2
      // bb5: checkcast java/lang/String
      // bb8: pop
      // bb9: ldc_w "⒰"
      // bbc: aastore
      // bbd: dup
      // bbe: bipush 1
      // bbf: dup
      // bc0: dup
      // bc1: pop2
      // bc2: ldc_w "⒞"
      // bc5: ldc2_w 6659024362072690502
      // bc8: lload 1
      // bc9: pop2
      // bca: pop2
      // bcb: checkcast java/lang/String
      // bce: pop
      // bcf: ldc_w "ⓤ"
      // bd2: aastore
      // bd3: dup
      // bd4: bipush 2
      // bd5: bipush 1
      // bd6: dup
      // bd7: pop2
      // bd8: ldc_w "ｳ"
      // bdb: ldc2_w 6655928862560851415
      // bde: lload 1
      // bdf: pop2
      // be0: pop2
      // be1: checkcast java/lang/String
      // be4: pop
      // be5: ldc_w "ｕ"
      // be8: aastore
      // be9: putfield org/rusherhack/client/impl/Module_228DA0.ˁ [Ljava/lang/String;
      // bec: aload 0
      // bed: bipush 3
      // bee: bipush 1
      // bef: dup
      // bf0: pop2
      // bf1: anewarray 88
      // bf4: bipush 1
      // bf5: dup
      // bf6: pop2
      // bf7: dup
      // bf8: bipush 0
      // bf9: bipush 1
      // bfa: dup
      // bfb: pop2
      // bfc: ldc_w "Ｌ"
      // bff: ldc2_w 6659024362072690502
      // c02: lload 1
      // c03: pop2
      // c04: pop2
      // c05: checkcast java/lang/String
      // c08: pop
      // c09: ldc_w "ｖ"
      // c0c: aastore
      // c0d: dup
      // c0e: bipush 1
      // c0f: dup
      // c10: dup
      // c11: pop2
      // c12: ldc_w "⒗"
      // c15: ldc2_w 6655928862560851415
      // c18: lload 1
      // c19: pop2
      // c1a: pop2
      // c1b: checkcast java/lang/String
      // c1e: pop
      // c1f: ldc_w "⒱"
      // c22: aastore
      // c23: dup
      // c24: bipush 2
      // c25: bipush 1
      // c26: dup
      // c27: pop2
      // c28: ldc_w "⒟"
      // c2b: ldc2_w 6659024362072690502
      // c2e: lload 1
      // c2f: pop2
      // c30: pop2
      // c31: checkcast java/lang/String
      // c34: pop
      // c35: ldc_w "ⓥ"
      // c38: aastore
      // c39: putfield org/rusherhack/client/impl/Module_228DA0.ε [Ljava/lang/String;
      // c3c: aload 0
      // c3d: bipush 3
      // c3e: bipush 1
      // c3f: dup
      // c40: pop2
      // c41: anewarray 88
      // c44: bipush 1
      // c45: dup
      // c46: pop2
      // c47: dup
      // c48: bipush 0
      // c49: bipush 1
      // c4a: dup
      // c4b: pop2
      // c4c: ldc_w "Ⓚ"
      // c4f: ldc2_w 6655928862560851415
      // c52: lload 1
      // c53: pop2
      // c54: pop2
      // c55: checkcast java/lang/String
      // c58: pop
      // c59: ldc_w "ⓦ"
      // c5c: aastore
      // c5d: dup
      // c5e: bipush 1
      // c5f: dup
      // c60: dup
      // c61: pop2
      // c62: ldc_w "Ⓢ"
      // c65: ldc2_w 6659024362072690502
      // c68: lload 1
      // c69: pop2
      // c6a: pop2
      // c6b: checkcast java/lang/String
      // c6e: pop
      // c6f: ldc_w "⒲"
      // c72: aastore
      // c73: dup
      // c74: bipush 2
      // c75: bipush 1
      // c76: dup
      // c77: pop2
      // c78: ldc_w "ｱ"
      // c7b: ldc2_w 6655928862560851415
      // c7e: lload 1
      // c7f: pop2
      // c80: pop2
      // c81: checkcast java/lang/String
      // c84: pop
      // c85: ldc_w "ｗ"
      // c88: aastore
      // c89: putfield org/rusherhack/client/impl/Module_228DA0.պ [Ljava/lang/String;
      // c8c: aload 0
      // c8d: bipush 3
      // c8e: bipush 1
      // c8f: dup
      // c90: pop2
      // c91: anewarray 88
      // c94: bipush 1
      // c95: dup
      // c96: pop2
      // c97: dup
      // c98: bipush 0
      // c99: bipush 1
      // c9a: dup
      // c9b: pop2
      // c9c: ldc_w "Ｂ"
      // c9f: ldc2_w 6659024362072690502
      // ca2: lload 1
      // ca3: pop2
      // ca4: pop2
      // ca5: checkcast java/lang/String
      // ca8: pop
      // ca9: ldc_w "ｘ"
      // cac: aastore
      // cad: dup
      // cae: bipush 1
      // caf: dup
      // cb0: dup
      // cb1: pop2
      // cb2: ldc_w "⒕"
      // cb5: ldc2_w 6655928862560851415
      // cb8: lload 1
      // cb9: pop2
      // cba: pop2
      // cbb: checkcast java/lang/String
      // cbe: pop
      // cbf: ldc_w "⒳"
      // cc2: aastore
      // cc3: dup
      // cc4: bipush 2
      // cc5: bipush 1
      // cc6: dup
      // cc7: pop2
      // cc8: ldc_w "⒝"
      // ccb: ldc2_w 6659024362072690502
      // cce: lload 1
      // ccf: pop2
      // cd0: pop2
      // cd1: checkcast java/lang/String
      // cd4: pop
      // cd5: ldc_w "ⓧ"
      // cd8: aastore
      // cd9: putfield org/rusherhack/client/impl/Module_228DA0.ϸ [Ljava/lang/String;
      // cdc: aload 0
      // cdd: bipush 3
      // cde: bipush 1
      // cdf: dup
      // ce0: pop2
      // ce1: anewarray 88
      // ce4: bipush 1
      // ce5: dup
      // ce6: pop2
      // ce7: dup
      // ce8: bipush 0
      // ce9: bipush 1
      // cea: dup
      // ceb: pop2
      // cec: ldc_w "Ⓨ"
      // cef: ldc2_w 6655928862560851415
      // cf2: lload 1
      // cf3: pop2
      // cf4: pop2
      // cf5: checkcast java/lang/String
      // cf8: pop
      // cf9: ldc_w "ⓨ"
      // cfc: aastore
      // cfd: dup
      // cfe: bipush 1
      // cff: dup
      // d00: dup
      // d01: pop2
      // d02: ldc_w "Ⓨ"
      // d05: ldc2_w 6659024362072690502
      // d08: lload 1
      // d09: pop2
      // d0a: pop2
      // d0b: checkcast java/lang/String
      // d0e: pop
      // d0f: ldc_w "⒴"
      // d12: aastore
      // d13: dup
      // d14: bipush 2
      // d15: bipush 1
      // d16: dup
      // d17: pop2
      // d18: ldc_w "ｿ"
      // d1b: ldc2_w 6655928862560851415
      // d1e: lload 1
      // d1f: pop2
      // d20: pop2
      // d21: checkcast java/lang/String
      // d24: pop
      // d25: ldc_w "ｙ"
      // d28: aastore
      // d29: putfield org/rusherhack/client/impl/Module_228DA0.Җ [Ljava/lang/String;
      // d2c: aload 0
      // d2d: bipush 3
      // d2e: bipush 1
      // d2f: dup
      // d30: pop2
      // d31: anewarray 88
      // d34: bipush 1
      // d35: dup
      // d36: pop2
      // d37: dup
      // d38: bipush 0
      // d39: bipush 1
      // d3a: dup
      // d3b: pop2
      // d3c: ldc_w "＠"
      // d3f: ldc2_w 6659024362072690502
      // d42: lload 1
      // d43: pop2
      // d44: pop2
      // d45: checkcast java/lang/String
      // d48: pop
      // d49: ldc_w "ｚ"
      // d4c: aastore
      // d4d: dup
      // d4e: bipush 1
      // d4f: dup
      // d50: dup
      // d51: pop2
      // d52: ldc_w "⒓"
      // d55: ldc2_w 6655928862560851415
      // d58: lload 1
      // d59: pop2
      // d5a: pop2
      // d5b: checkcast java/lang/String
      // d5e: pop
      // d5f: ldc_w "⒵"
      // d62: aastore
      // d63: dup
      // d64: bipush 2
      // d65: bipush 1
      // d66: dup
      // d67: pop2
      // d68: ldc_w "⒓"
      // d6b: ldc2_w 6659024362072690502
      // d6e: lload 1
      // d6f: pop2
      // d70: pop2
      // d71: checkcast java/lang/String
      // d74: pop
      // d75: ldc_w "ⓩ"
      // d78: aastore
      // d79: putfield org/rusherhack/client/impl/Module_228DA0.ή [Ljava/lang/String;
      // d7c: aload 0
      // d7d: bipush 1
      // d7e: dup
      // d7f: dup
      // d80: pop2
      // d81: anewarray 241
      // d84: bipush 1
      // d85: dup
      // d86: pop2
      // d87: dup
      // d88: bipush 0
      // d89: bipush 1
      // d8a: dup
      // d8b: pop2
      // d8c: aload 0
      // d8d: ldc2_w 6656290831331984434
      // d90: lload 1
      // d91: pop2
      // d92: pop2
      // d93: getfield org/rusherhack/client/impl/Module_228DA0.ƕ Lorg/rusherhack/core/setting/EnumSetting;
      // d96: aastore
      // d97: ldc2_w 6657443946893153187
      // d9a: lload 1
      // d9b: invokedynamic Ð (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_228DA0.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // da0: aload 3
      // da1: ifnull ddb
      // da4: ldc2_w 6659358944230432255
      // da7: lload 1
      // da8: pop2
      // da9: pop2
      // daa: invokestatic org/rusherhack/core/setting/Setting.ԉ ()Z
      // dad: ifeq dd1
      // db0: goto dc0
      // db3: ldc2_w 6655596242001550556
      // db6: lload 1
      // db7: pop2
      // db8: pop2
      // db9: checkcast java/lang/Throwable
      // dbc: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // dbf: athrow
      // dc0: bipush 0
      // dc1: goto dd2
      // dc4: ldc2_w 6655596242001550556
      // dc7: lload 1
      // dc8: pop2
      // dc9: pop2
      // dca: checkcast java/lang/Throwable
      // dcd: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // dd0: athrow
      // dd1: bipush 1
      // dd2: ldc2_w 6658755314843420899
      // dd5: lload 1
      // dd6: pop2
      // dd7: pop2
      // dd8: invokestatic org/rusherhack/core/setting/Setting.Ǭ (Z)V
      // ddb: return
   }

   @Override
   public String getMetadata() {
      long var1 = a ^ 26045348402942L;
      long var10001 = 2327109436239902758L;
      var10001 = 2339032879867461752L;
      return this.ƕ.getDisplayValue();
   }

   static {
      b();
      long var11 = a ^ 138997932681899L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)((int)(var11 << var14 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[39];
      int var18 = 0;
      String var17 = "|\u00adÃs{kÚ\fÝ¤\\\b\u0002Ýî\u0085\u0010'Ùf´§n!\u0093\u0012øæ\r;¥p\u0099\u0010rýtY\u008a\u008a\u009aR \u008e`«\u00840ä\u0016\u0010\u0080.NËÐ\rÉ»Çj±\u008e®\u009aöR\u0010\u009fÌ\u009ac°Ì\u0081p7Êúb\u001bfVv\u0010\u008aó½òMAM³y\u009d\u009d\u0094ÓA¤I\u0010\u0004}òÂ]³-\u0013çÄ%&rÓ!\u0097\u0010Z\u000e\u000e&c/4\u0013b¶&\u0003\u0090a\u0093\r\u0010q\u0088T\u0002Õ\u0017PBc\u009eX\u0014|±\u009d\u008f\u0010üI\u009eÞÍôñÞò\u0011\u0085å\u0097\u0011Óö\u0010\u001d©îá\u00012,q$þb¯¶¤ó\u0093\u0010\u0002P\u008b¬Wòg\u001bÀóSD7\u0081:¢\u00105w¥gC\u0092\u0088=WJ\fZ,eu-\u0010Ð\u00ad\u0011\u007fã\u0013\u0002Ã\b\u0007µ\u001eÕèÿ\u009a@o+\u000f\u008f|%\u0015O+\u008a\f¸§\u001fè)\u0099m¢\u0088\u008dì|\u009b\u000fèëË>×\u001fÔvÕ.\u0018\fè\u008fóvàVF¢TÖ¥?:\u0010_\u008eK\u009eÎ¥·Kä\u0090x.\u009a\u0010>Õ\u008cgmt\rêÀú\u0082jÐ*»ï\u0010\\\u007fu%æ\u00194Ø\u0007Í^©JÁ\u0000\u0087\u0010·¼$ÖXÁ\"\u0088\u001eÊx£Úm\u009d\u0084\u0010'nvã'Ad¾\u0089\"û]õAå\u0012\u0010ây#øã ¦\u0014\u009a8Ö¬\u0090ù\u001c \u0010E'ñöåmx&ÐX\u0014å8¤\u0017q\u0018,\u008f[iN\f¡Ç\u0002´Ë¹vs\u001eçWÞ@Ãä%K÷\u0010fÚéyK/ä}\\¼\u0006\u0001î¤àø\u0010\u00823Ûµ*\u00ad\u0019Þëü_aµ»¶\u00ad\u0010\u000eÜ#QhÑ\u0017\u000fà\u009c.=\u008e!p\u0006\u0010\u001drwi´\"Àøþ9?\u0080Þ°9V\u0010±\fýµÒÕ\u001d8@¢\u001aÎ=q«ö\u0010@#Ó\u0088@I]\u0090\u0085Â\u0094] §q4\u0010þö¥\u00150³gÀ£\u0093ÍßÈ±B \u00103Z\u0097ù\u0094\u001aöeEÝs\u0090ã·²\u009e\u0010\u009c\u008bû\u0007Ù£ö\n¹ë}ÖbJm{\u0010ñÌwâÂ\\J2\n\u008c#æ~R¸\u0085\u0010·SpKS\u009d¤Dè\u0088\u008eýä\\\u0018\u0004\u0010ü' \u0007\u0002±À|\tqªZ\u009bn£\u008e\u0010\u008eæx\"¸ÊãU]5w\u0018^\u0086Æ \u0010qt\u009c¹UÁ+<i|\b\u0004\u0080ü_\f8I\u0016¨f`\u0010\u0004\u000bÝ\u0087fó¾§Û\u0095ËT{\u0094K\u0098\u0081Ï5]jÙ\u0019 Çì½o·@¢Nç¬³Ò\u0090¨Î\u0016\u001f©´þ\u0004\u001b\u008d\u0093q\u0089";
      int var19 = "|\u00adÃs{kÚ\fÝ¤\\\b\u0002Ýî\u0085\u0010'Ùf´§n!\u0093\u0012øæ\r;¥p\u0099\u0010rýtY\u008a\u008a\u009aR \u008e`«\u00840ä\u0016\u0010\u0080.NËÐ\rÉ»Çj±\u008e®\u009aöR\u0010\u009fÌ\u009ac°Ì\u0081p7Êúb\u001bfVv\u0010\u008aó½òMAM³y\u009d\u009d\u0094ÓA¤I\u0010\u0004}òÂ]³-\u0013çÄ%&rÓ!\u0097\u0010Z\u000e\u000e&c/4\u0013b¶&\u0003\u0090a\u0093\r\u0010q\u0088T\u0002Õ\u0017PBc\u009eX\u0014|±\u009d\u008f\u0010üI\u009eÞÍôñÞò\u0011\u0085å\u0097\u0011Óö\u0010\u001d©îá\u00012,q$þb¯¶¤ó\u0093\u0010\u0002P\u008b¬Wòg\u001bÀóSD7\u0081:¢\u00105w¥gC\u0092\u0088=WJ\fZ,eu-\u0010Ð\u00ad\u0011\u007fã\u0013\u0002Ã\b\u0007µ\u001eÕèÿ\u009a@o+\u000f\u008f|%\u0015O+\u008a\f¸§\u001fè)\u0099m¢\u0088\u008dì|\u009b\u000fèëË>×\u001fÔvÕ.\u0018\fè\u008fóvàVF¢TÖ¥?:\u0010_\u008eK\u009eÎ¥·Kä\u0090x.\u009a\u0010>Õ\u008cgmt\rêÀú\u0082jÐ*»ï\u0010\\\u007fu%æ\u00194Ø\u0007Í^©JÁ\u0000\u0087\u0010·¼$ÖXÁ\"\u0088\u001eÊx£Úm\u009d\u0084\u0010'nvã'Ad¾\u0089\"û]õAå\u0012\u0010ây#øã ¦\u0014\u009a8Ö¬\u0090ù\u001c \u0010E'ñöåmx&ÐX\u0014å8¤\u0017q\u0018,\u008f[iN\f¡Ç\u0002´Ë¹vs\u001eçWÞ@Ãä%K÷\u0010fÚéyK/ä}\\¼\u0006\u0001î¤àø\u0010\u00823Ûµ*\u00ad\u0019Þëü_aµ»¶\u00ad\u0010\u000eÜ#QhÑ\u0017\u000fà\u009c.=\u008e!p\u0006\u0010\u001drwi´\"Àøþ9?\u0080Þ°9V\u0010±\fýµÒÕ\u001d8@¢\u001aÎ=q«ö\u0010@#Ó\u0088@I]\u0090\u0085Â\u0094] §q4\u0010þö¥\u00150³gÀ£\u0093ÍßÈ±B \u00103Z\u0097ù\u0094\u001aöeEÝs\u0090ã·²\u009e\u0010\u009c\u008bû\u0007Ù£ö\n¹ë}ÖbJm{\u0010ñÌwâÂ\\J2\n\u008c#æ~R¸\u0085\u0010·SpKS\u009d¤Dè\u0088\u008eýä\\\u0018\u0004\u0010ü' \u0007\u0002±À|\tqªZ\u009bn£\u008e\u0010\u008eæx\"¸ÊãU]5w\u0018^\u0086Æ \u0010qt\u009c¹UÁ+<i|\b\u0004\u0080ü_\f8I\u0016¨f`\u0010\u0004\u000bÝ\u0087fó¾§Û\u0095ËT{\u0094K\u0098\u0081Ï5]jÙ\u0019 Çì½o·@¢Nç¬³Ò\u0090¨Î\u0016\u001f©´þ\u0004\u001b\u008d\u0093q\u0089"
         .length();
      char var16 = 16;
      int var24 = -1;

      label54:
      while (true) {
         String var25 = var17.substring(++var24, var24 + var16);
         int var10001 = -1;

         while (true) {
            byte[] var21 = var13.doFinal(var25.getBytes("ISO-8859-1"));
            String var36 = a(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var36;
                  if ((var24 += var16) >= var19) {
                     b = var20;
                     c = new String[39];
                     i = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var11 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[71];
                     int var3 = 0;
                     String var4 = "àþ:pér\u001ez§E8\u000b\u008fátû½ÓH®\u0080\u0091_y\u0017\u0081åa,ywõ\u0089\u0017þXøªt\u0087\u0086\u0019A\u001c\u0017¿Éïz±\u0019-Hã\u0086S ±Y&\u0084\u0004*À;]\u0085SH2\u00ad½ly[Íj\u00024ßÿj\u0002óÛQOfV jë\u00843Ç1&ý!`èO®\u0010ÎC\u00ad²\u0013°\u000f\u0013û(7ðY\u008f\u0001\u001a¾1Å\n¾\u0081O\u009f\u009b\u0000\u0017ÿ\u0013Ú<Æ\fL\u001cÉ\u000eéÎy\f\u009a¡Û¤°C\u0002Lá¹Ö\u001c\u0005\u0014ªxåbY\u0089\u0005Û\u0013L©µtåÚø\u001cM\u001a\u0085ß!cÔJ0\u001d8{êµ²/ßæ¹\u0088õ\u0084d¾\u0089£WéY\u0088Å\u0091s¼ªW!\u001f\u001d©ô\\\u0006Rõ¼DÌâµæÐ\u008c\u008et\n\u0092\u009a®\u0094Y·\u0097|\u0098^©%«(\u0004õPê½x_ÊN¯´Ô\u0007°1b¥½\u0004þ\\§ÄM\u0099f6<L$\u0003ZïD\u00906¹\u0007\u0091Ã:]âk?\u0088ÍÙ\u0091{TqS\"¸ie ®\u000e:7\u0084\u0014yñiÜY\u001dCO³³>\u0096ø\u00984Îlsû\n\tcÕ¼E\u0007\u0084hD}k\"q\u0005@È*è\u0087)Ab_KÕ#\u0086tÅM\nÕ\"¦^Ù&\u0081*s]Ü\u0086Ü¢+Áó\u0012ò\u009f|6äö]]kQ|§\u0001nf\u0082.\u001eF\u008cè\u00108\u0095±¡\u007f#kxu\u0081úÓÞW7¨ÃÍÊY'!ª²[:&\u00ad<Ôbó\u001c(\u0091ë\u0083LÔÕ°2¹¼\u0084ä+E\u0094Ø\u0094\u0003ß%ï\u001d!\u009dÈcº\u0099ËÜlT\u008bAuÑø\u001fìiÜ#ò¬\u001fÀßÉñÀu+\u0002^4¯!y\u0097\u009bÿ£z5\u0001(·e\u0099Ù6å¥kYX\u0099\u0002×kË]ë@\u0013A69É¦ZB\t«Ë\b\u009f\u008bea¨§êÈWýÚ¥<\u0001\u0086ýT£}³\u0011";
                     int var5 = "àþ:pér\u001ez§E8\u000b\u008fátû½ÓH®\u0080\u0091_y\u0017\u0081åa,ywõ\u0089\u0017þXøªt\u0087\u0086\u0019A\u001c\u0017¿Éïz±\u0019-Hã\u0086S ±Y&\u0084\u0004*À;]\u0085SH2\u00ad½ly[Íj\u00024ßÿj\u0002óÛQOfV jë\u00843Ç1&ý!`èO®\u0010ÎC\u00ad²\u0013°\u000f\u0013û(7ðY\u008f\u0001\u001a¾1Å\n¾\u0081O\u009f\u009b\u0000\u0017ÿ\u0013Ú<Æ\fL\u001cÉ\u000eéÎy\f\u009a¡Û¤°C\u0002Lá¹Ö\u001c\u0005\u0014ªxåbY\u0089\u0005Û\u0013L©µtåÚø\u001cM\u001a\u0085ß!cÔJ0\u001d8{êµ²/ßæ¹\u0088õ\u0084d¾\u0089£WéY\u0088Å\u0091s¼ªW!\u001f\u001d©ô\\\u0006Rõ¼DÌâµæÐ\u008c\u008et\n\u0092\u009a®\u0094Y·\u0097|\u0098^©%«(\u0004õPê½x_ÊN¯´Ô\u0007°1b¥½\u0004þ\\§ÄM\u0099f6<L$\u0003ZïD\u00906¹\u0007\u0091Ã:]âk?\u0088ÍÙ\u0091{TqS\"¸ie ®\u000e:7\u0084\u0014yñiÜY\u001dCO³³>\u0096ø\u00984Îlsû\n\tcÕ¼E\u0007\u0084hD}k\"q\u0005@È*è\u0087)Ab_KÕ#\u0086tÅM\nÕ\"¦^Ù&\u0081*s]Ü\u0086Ü¢+Áó\u0012ò\u009f|6äö]]kQ|§\u0001nf\u0082.\u001eF\u008cè\u00108\u0095±¡\u007f#kxu\u0081úÓÞW7¨ÃÍÊY'!ª²[:&\u00ad<Ôbó\u001c(\u0091ë\u0083LÔÕ°2¹¼\u0084ä+E\u0094Ø\u0094\u0003ß%ï\u001d!\u009dÈcº\u0099ËÜlT\u008bAuÑø\u001fìiÜ#ò¬\u001fÀßÉñÀu+\u0002^4¯!y\u0097\u009bÿ£z5\u0001(·e\u0099Ù6å¥kYX\u0099\u0002×kË]ë@\u0013A69É¦ZB\t«Ë\b\u009f\u008bea¨§êÈWýÚ¥<\u0001\u0086ýT£}³\u0011"
                        .length();
                     byte var2 = 0;

                     label36:
                     while (true) {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        long[] var28 = var6;
                        var10001 = var3++;
                        long var40 = ((long)var7[0] & 255L) << 56
                           | ((long)var7[1] & 255L) << 48
                           | ((long)var7[2] & 255L) << 40
                           | ((long)var7[3] & 255L) << 32
                           | ((long)var7[4] & 255L) << 24
                           | ((long)var7[5] & 255L) << 16
                           | ((long)var7[6] & 255L) << 8
                           | (long)var7[7] & 255L;
                        byte var43 = -1;

                        while (true) {
                           long var8 = var40;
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
                           long var45 = ((long)var10[0] & 255L) << 56
                              | ((long)var10[1] & 255L) << 48
                              | ((long)var10[2] & 255L) << 40
                              | ((long)var10[3] & 255L) << 32
                              | ((long)var10[4] & 255L) << 24
                              | ((long)var10[5] & 255L) << 16
                              | ((long)var10[6] & 255L) << 8
                              | (long)var10[7] & 255L;
                           switch (var43) {
                              case 0:
                                 var28[var10001] = var45;
                                 if (var2 >= var5) {
                                    f = var6;
                                    g = new Integer[71];
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var45;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "p\u008fý_\u008a\u0081bÔÀ\u008cªlZ[>\u0086";
                                 var5 = "p\u008fý_\u008a\u0081bÔÀ\u008cªlZ[>\u0086".length();
                                 var2 = 0;
                           }

                           byte var34 = var2;
                           var2 += 8;
                           var7 = var4.substring(var34, var2).getBytes("ISO-8859-1");
                           var28 = var6;
                           var10001 = var3++;
                           var40 = ((long)var7[0] & 255L) << 56
                              | ((long)var7[1] & 255L) << 48
                              | ((long)var7[2] & 255L) << 40
                              | ((long)var7[3] & 255L) << 32
                              | ((long)var7[4] & 255L) << 24
                              | ((long)var7[5] & 255L) << 16
                              | ((long)var7[6] & 255L) << 8
                              | (long)var7[7] & 255L;
                           var43 = 0;
                        }
                     }
                  }

                  var16 = var17.charAt(var24);
                  break;
               default:
                  var20[var18++] = var36;
                  if ((var24 += var16) < var19) {
                     var16 = var17.charAt(var24);
                     continue label54;
                  }

                  var17 = "J»:\u0083ö®âi \u0096g¾\u00adìOQ\u00108\u0018çkGÏl-×Bd®à\u0099© ";
                  var19 = "J»:\u0083ö®âi \u0096g¾\u00adìOQ\u00108\u0018çkGÏl-×Bd®à\u0099© ".length();
                  var16 = 16;
                  var24 = -1;
            }

            var25 = var17.substring(++var24, var24 + var16);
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

   private static String c(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 2383;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_228DA0", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_228DA0" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 2955;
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
         Object[] var9 = (Object[])i.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               i.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("org/rusherhack/client/impl/Module_228DA0", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         g[var3] = var15;
      }

      return g[var3];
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_228DA0" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int C(long var0, long var2) {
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
               case 0 -> 34;
               case 1 -> 46;
               case 2 -> 47;
               case 3 -> 18;
               case 4 -> 49;
               case 5 -> 60;
               case 6 -> 59;
               case 7 -> 33;
               case 8 -> 12;
               case 9 -> 13;
               case 10 -> 20;
               case 11 -> 50;
               case 12 -> 53;
               case 13 -> 19;
               case 14 -> 8;
               case 15 -> 5;
               case 16 -> 48;
               case 17 -> 38;
               case 18 -> 44;
               case 19 -> 36;
               case 20 -> 30;
               case 21 -> 43;
               case 22 -> 35;
               case 23 -> 16;
               case 24 -> 63;
               case 25 -> 37;
               case 26 -> 11;
               case 27 -> 2;
               case 28 -> 51;
               case 29 -> 29;
               case 30 -> 1;
               case 31 -> 17;
               case 32 -> 0;
               case 33 -> 27;
               case 34 -> 56;
               case 35 -> 15;
               case 36 -> 10;
               case 37 -> 25;
               case 38 -> 42;
               case 39 -> 57;
               case 40 -> 41;
               case 41 -> 62;
               case 42 -> 40;
               case 43 -> 45;
               case 44 -> 3;
               case 45 -> 26;
               case 46 -> 54;
               case 47 -> 7;
               case 48 -> 21;
               case 49 -> 55;
               case 50 -> 22;
               case 51 -> 58;
               case 52 -> 24;
               case 53 -> 31;
               case 54 -> 6;
               case 55 -> 23;
               case 56 -> 9;
               case 57 -> 32;
               case 58 -> 4;
               case 59 -> 14;
               case 60 -> 61;
               case 61 -> 39;
               case 62 -> 28;
               default -> 52;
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

   private static void b() {
      j[0] = "\u0002,z%U^\t9dj9Z\u000f\u0004b0\u001eT\r?";
      j[1] = int.class;
      k[1] = "java/lang/Integer";
      j[2] = "y9hQ\u000f]r6y\u001erEa1pW";
      j[3] = "Z\u001dOJ\r\u001bF\u0007M\u0016\u0017\u000fV\u0004\u0006\u0007\u0013\u0007P\u0001\\J\u0016\u0003E\u0003\u0006ķ";
      j[4] = "G\u0014\u0006|\u0019|L\u001b\u00173cx_\u001a\u0007|U|H";
      j[5] = "qj1R\u0012`mp3\u000e\bt}sx\u001f\f|{v\"R\txntxɕ";
      j[6] = "s\u0013D/QKo\tFsK_\u007f\n\rbLLyOVuJRoOn`WVI\u0015JmP";
      j[7] = "?\u0019VzM\n0\u001bUi\n\r,Vm~\u0010\n4\u001fE_\n\u001e0\u000bT";
      j[8] = "\u0015l";
      j[9] = "\u0001p";
      j[10] = "*\u000b^\u00157b6\u0011\\I-v&\u0012\u0017X)~ \u0017M\u0015$g,WLO,{6WzS$c\u0010\rPW6";
      j[11] = void.class;
      k[11] = "java/lang/Void";
      j[12] = "\"\u001fZ:\u000bN>\u0005Xf\u0011Z.\u0006\u0013w\u0015R(\u0003I:\u0018K$CH}WL$\u0003Y{\u000e\u0015\u001a\u0004Sp\u0016L\u000e\u0002S`\u001cU9%\\z\u001dW(\u001f\u007fu\n^";
      j[13] = "\n\u001b";
      j[14] = "tOs\u00040k\u0001ox\u000b!$|wk\f(m\u0014";
      j[15] = "3U\\&\"j/O^z8~?L\u0015k<v9IO&9r,K\u0015Ӱ";
      j[16] = "Z\u001f8 ez/?3/t5R' (}|:";
      j[17] = "\u0012\u007fV\tua\u000eeTUou\u001ef\u001fDhf\u0018#BBs`\u0014cV\tTq\tyXI`";
      j[18] = "\u0010Z-5\u001e<\u001bU<z\u007f2\u0010^8 ";
      j[19] = "T\u0003Pj-\u001eH\u0019R67\nX\u001a\u0019'3\u0002^\u001fCjЀ";
      j[20] = "X9FPYKS6W\u001f4OS*QR\u0003B@";
      j[21] = char.class;
      k[21] = "java/lang/Character";
      j[22] = "\"o|\u0017_dWOw\u0018N+*Wd\u001fGbB";
      j[23] = "x{9\u00156[\r[2\u001a'\u0014pC!\u001d.]\u0018";
      j[24] = "eRdxNE\u0010row_\nmj|pVC\u0005";
      j[25] = "5D]C;s@dVL*<=|EK#uU";
      j[26] = ",C=-Q\u0005Yc6\"@J${%%I\u0003L";
      j[27] = "\u001a\u0002(Sp(o\"#\\ag\u0012:0[h.z";
      j[28] = "6H*mG\u000eCh!bVA>p2e_\bV";
      j[29] = "Y\u0005\u001dr%\u0012,%\u0016}4]Q=\u0005z=\u00149";
      j[30] = "R\\\u0017E\u001f.'|\u001cJ\u000eaZd\u000fM\u0007(2";
      j[31] = "`\u0017\u0012\u000f%b\u00157\u0019\u00004-h/\n\u0007=d\u0000";
      j[32] = "\u001dN:m7qhn1b&>\u0015v\"e/w}";
      j[33] = "`\u0014}qo\u000e\u00154v~~Ah,eyw\b\u0000";
      j[34] = "s{\u001bEV+\u0006[\u0010JGd{C\u0003MN-\u0013";
      j[35] = ";$\u001f?$\u0001N\u0004\u001405N3\u001c\u00077<\u0007[";
      j[36] = "U;2\u0012t?I!0Nn+Y\"{_j#_'!\u0012g:Sg0Jc$N:{_j#_'!\u0012e\"[={yp/T=\u0016Tg>w,&Og-_";
      j[37] = "BX\u001cxy\u00187x\u0017whWJ`\u0004pa\u001e\"";
      j[38] = "\u0004\u0002dYFWq\"oVW\u0018\f:|Q^Qd";
      j[39] = "CYw\u000f<W6y|\u0000-\u0018Kao\u0007$Q#";
      j[40] = "~>\fM\u0019-\u000b\u001e\u0007B\bbv\u0006\u0014E\u0001+\u001e";
      j[41] = "2U";
      j[42] = "g~ Z\u0010 \u0012^+U\u0001ooF8R\b&\u0007";
      j[43] = boolean.class;
      k[43] = "java/lang/Boolean";
      j[44] = "D\tT\u0011\u0013pX\u0013VM\tdH\u0010\u001d\\\rlN\u0015G\u0011\bh[\u0017\u001dŘ";
      j[45] = "\u0001\u000f`Vc\u0004t/kYrK\t7x^{\u0002a";
      j[46] = "c6c&\u0004\u000e\u0016\u0016h)\u0015Ak\u000e{.\u001c\b\u0003";
      j[47] = "yUVq>\u0001\fu]~/NqmNy&\u0007\u0019";
      j[48] = "]E@\u0013O\b(eK\u001c^GU}X\u001bW\u000e=";
      j[49] = "C)";
      j[50] = "K5,6g<>\u0015'9vsC\r4>\u007f:+";
      j[51] = "\nKZg}\u0018\u007fkQhlW\u0002sBoe\u001ej";
      j[52] = "I;8\u0002\u001cjB4)MqnB(\u001d\u0006CsF4-\u0006";
      j[53] = "\u0016n%lJ1cN.c[~\u001eV=dR7v";
      j[54] = "E)DU_k0\tOZN$M\u0011\\]Gm%";
      j[55] = "vI\u0016$7\u001f\u0003i\u001d+&P~q\u000e,/\u0019\u0016";
      j[56] = "q$\u001eiP{\u0004\u0004\u0015fA4y\u001c\u0006aH}\u0011";
      j[57] = "TV-\u0017:(!v&\u0018+g\\n5\u001f\".4";
      j[58] = "e4'pU]\u0010\u0014,\u007fD\u0012m\f?xM[\u0005";
      j[59] = "Wtb@tY\"TiOe\u0016_LzHl_7";
      j[60] = "#!`\u0019re(.qV\u000f};)x\u001f\u001e| ,r\u001d.";
      j[61] = "v'\u001eR]X\u0003\u0007\u0015]L\u0017~\u001f\u0006ZE^\u0016";
      j[62] = "Nsm\u0005\u0016U;Sf\n\u0007\u001aFKu\r\u000eS.";
      j[63] = "UjA}~$ JJrok]RYuf\"5";
      j[64] = "P3]g\u000eF%\u0013Vh\u001f\tX\u000bEo\u0016@0";
      j[65] = "\u001b\u0014[p\u0010>\u0007\u000eY,\n*\u0017\r\u0012=\r9\u0011HO;\u0016?\u001d\b[p'%\u0001\u000bo;\u0016?\u001d\b[";
      j[66] = "\u0013wA\\>\u000b\r\u007f[\u0013B\u001f\u0017rXP";
      j[67] = "6|h^;R*fj\u0002!F:e!\u0013%N<`{^(W0 i\u0015(S,|j^$H={c\u0015gj6jz\u001c,d8zj\u0017&U ";
      j[68] = "PK\ts\u0005bLQ\u000b/\u001fv\\R@>\u001b~ZW\u001as\u0016gV\u0017\b8\u0016cJK\u000bs\u001ax[L\u00028YZP]\u001b1\u0012";
      j[69] = "{\u001d=IZgR$!SX;H01P\u0013*O#7\u0015N,T%;UZgs4&OT'Gj";
      j[70] = "9\u001dI\u007f+4a@Y\"\u0012ŵ\u0003A\t\u007f~\u007fs\nBsq#";
      j[71] = "\u0010m-jV\u0012\u0014q\"k9\u001a\u0014\u007f\u0017zT\u001b\u0018sO:\u0001\u0011\u00009>xV\u0005B\u0003";
      j[72] = "*wHe?zr*X8\u0006Ԙ\u0010+\bej1``Ciem";
      j[73] = "h7jP\u0016l\u007f#5Vtso;\bX\u0010aoG:\bKn=7i@\u0006#\u0002";
      j[74] = "]l(;A?Z;t: õ1l\u007fiJnVhcfK\u0001";
      j[75] = "37\tI*\u0017 2\u0011_PQ9\u0019\u0004N=W\u00154\u0018\\P@ 8Z\n4\u0010e6\\1=S;dXUm\u00165bc";
      j[76] = "\u0006\f@DqtD[T\u0006Kn[ROT7\u0005\u0006\f@DqtD[T\u0006K?\u0004P]\u0007:}SD\u001f=";
      j[77] = "L\u001e{1pn\u0014CklIΟvB;1%%\u0006\tp=*y";
      j[78] = "\u000b\u0019\u0014+]\u0016SD\u0004vdɵ1ET+\b]A\u000e\u001f'\u0007\u0001";
      j[79] = "^$\f\u001fnf\u0006y\u001cBWǘdxL\u001f;-\u00143\u0007\u00134q";
      j[80] = "m!d;\u000bB5|tf2ρW}$;^\t'6o7QU";
      j[81] = ":AiQQ_b\u001cy\fhǹ\u0000\u001d)Q\u0004\u0014pVb]\u000bH";
      j[82] = "g^w\u001aN\u0015t[o\f4Smie\u001aYUA]f\u000f4BtQ$YP\u00121_\"bYQo\r&\u0006\t\u0014a\u000b\u001d";
      j[83] = ")\u000b3<qi>\u001fl:\u0013ǽC\u000671m|sKi2}\u0019sKp>jp$\t7`\u0013";
      j[84] = "`\u0015I@#G8HY\u001d\u001aΠZI\t@v\f*\u0002BLyP";
      j[85] = "\\W2~\u0000S\u0004\n\"#9ԗf\u000br~U\u0018\u0016@9rZD";
      j[86] = "-/viRhurf4kˑ\u0017s6i\u0007#g8}e\b\u007f";
      j[87] = "p$ob8J=4z0\u0006\u0006@p&j\u007f\u001012q~=*zrzw<[8%n5\u0006";
      j[88] = "-\u0003y\u00146@u^iI\u000fј\u0017_9\u0014c\u000bg\u0014r\u0018lW";
      j[89] = "Jv\u0016&'\u0007\u0012+\u0006{\u001eĂp*V&rL\u0000a\u001d*}\u0010";
      j[90] = "\u001bsOKi{\fg\u0010M\u000bԊq~KFunA3\u0015Ee\u000b";
      j[91] = "XG\u001eb\u0017O\u0000\u001a\u000e?.ŧb\u001b^bB\u0004\u0012P\u0015nMX";
      j[92] = "W\u0004n\u0007\u001f{W\niNI\u0019%-Y*# \u0007\u0013aJA \t\u0014(\u001c";
      j[93] = "\u0016\fkVu^NQ{\u000bL՜,P+V \u0015\\\u001b`Z/I";
      j[94] = "!7\u0010\u001dlyyj\u0000@Uԅ\u001bkP\u001d92k \u001b\u00116n";
      j[95] = "5K\u0013rt\u001em\u0016\u0003/Mĵ\u000f\u0017Sr!U\u007f\\\u0018~.\t";
      j[96] = "\\)MuO}\u000e-Mx1$gs\u0012xH\u007f\u00161El\nE";
      j[97] = "zR-W};\"\u000f=\nDƜ@\reQ=q1O2E\u007fKz\u000f9L~:8X-\u000eD";
      j[98] = ",z\u007fxn\u001c:/ r\u000b\u001e9=Ydp\u001e=.q\t1]08&xs\n$z\u001c9;\u001a78uny]iA";
      j[99] = " \t\u00057Y\u0002\"\fN3$&\u001d%>\n$\u001d8\u001c\u000b4F\u001f=W\u000f";
      j[100] = "{Y~\u0019;$9\u000ej[\u0001)&%}\u001fl/\n\ba\r\u0001oy\u0005cZp-.\u0011!`";
      j[101] = "eZE>Zu=\u0007UccN_\u0006\u0005>\u000f>/MN2\u0000b";
      j[102] = "iBs\u001e!H1\u001fcC\u0018ЫS\u001e3\u001et\u0003#Ux\u0012{_";
      j[103] = "-\u0005\\ym_uXL$TJ\u0017Y\u001cy8\u0014g\u0012Wu7H";
      j[104] = "{\u0017B}#;#JR \u001aЮAK\u0002}vp1\u0000Iqy,";
      j[105] = "Kx]b_P\t/I e]\u0016\u000bYr\u001fh\u000b:PjeP\u0013}Wi\u0000YO\u007f\\\u001b";
      j[106] = "J%Q\u0001'\u001e\brEC\u001d\u000b\u001d{Z\u0004}oI\"K\u001a`\u0016\r#\u0004\u0002\u001d";
      j[107] = "C5\u001a]\u0014\u0000\u001bh\n\u0000-\u0380yiZ]AK\t\"\u0011QN\u0017";
      j[108] = "B\u0019\u0006\u000f>T\u0000N\u0012M\u0004^\u0004H\u0018\n\u007fz\u0019]\u0002v>\u001d\u001cXX\u0007|J\b\u001ab\u000b<I\u0006DRFbJ\u0016!";
      j[109] = "Mj;rO]J=gs.Ϋ!ok{\u001e\u0002\u001fh<'\u001f";
      j[110] = "rag*M\u0003pd,.0\u0006uhv2Y\u0005\u000f=(*R\u001cvy)eJa";
      j[111] = "R 1jS(A%)|)nX\u0011'hHtPJ6lL+\u0004.f)B-?pcvP(N24b\u0012\u0012";
      j[112] = "8\u0018Qaq!`EA<HϬ\u0002D\u0011a$jr\u000fZm+6";
      j[113] = "8k3Z\"XcasWK\nn'KQ0\u001ej4c<q]g\"4M3\ns`\u000e";
      j[114] = "xY\u0000^\n\u000f/FUb\u0015P\u0012^F\u0003\u000fXI\u001b\u0003\u001c\u000bJ0_\u0002S\u00137s\u001aX\u001bSF1MLYi";
      j[115] = "B~})\u0018K\u001a#mt!Νx\"=)M\u0000\biv%B\\";
      j[116] = ":q'\u0007U\fb,7ZlŚ\u0000-g\u0007\u0000Gpf,\u000b\u000f\u001b";
      j[117] = ">\u001dDN)Rf@T\u0013\u0010Ւ\u0004A\u0004N|\u0019t\nOBsE";
      j[118] = "R<\u0015Y\fXA9\rOv\u001eX\u001d\u001fH\f\u0019?o@_\u0014\u001fF+A\u0010\fbN4BO\u0004\u0007Gh@Dv";
      j[119] = "v(/\u001eFB-f!J\u0018r t><C\t7}+\u0001|\u001b+d/p\u0018J+`x\u0001Z\u001d?\"B";
      j[120] = "]pp\u0001\bwY`\u007f\rek\u0000`w\u0011\u0019\u0007P>y\u000f\n>\u001f4fVe6Pl\u007f\u0005\\yZs&j";
      j[121] = "%L(\bt\u001c}\u00118UMȤ\u001f\u0010h\b!Wo[#\u0004.\u000b";
      j[122] = "Y$<U \u0014\u0001y,\b\u0019цcx|Uu_\u001337Yz\u0003";
      j[123] = "lZ#]\u0003c.\r7\u001f9h;\u001a#MR\u007fV[\u007fJA*n\u0000}\\PhV[\u007fJA*n\u0000}\\PhVX\u007f@@('\u001a(T\u0002\u0012";
      j[124] = "qh|1P\u0005)5lliӫK4<1\u0005N;\u007fw=\n\u0012";
      j[125] = "Mu}xfY\u0015(m%_Ժw)=x3\u0012\u0007bvt<N";
      j[126] = "(pY\np<s|\u0014ShMkw\u0006\u000ev1|`2\u0002q1p|\u0006\u0014\rt{k\f\u000b6u,e\u0010R\r}!e\n\u0016d*c\"To";
      j[127] = "V0Mb#k\u000em]?\u001aԵll\rbv \u001c'Fny|";
      j[128] = "\u0018_<MG;\u000e\ncG\"-\r\u0018\u001aQY9\t\u000b2<\u0018z\u0004\u001deMZ-\u0010__";
      j[129] = "\f~[;y\u0004T#Kf@ϩ6\"\u001b;,OFiP7#\u0013";
      j[130] = "WxXo/?\u0015/L-\u0015!\u0000<vgi#\u0016@\r'v+\u0002yB-irm";
      j[131] = "juS\u001e\u0003u2(CC:ɭP)\u0013\u001eV> bX\u0012Yb";
      j[132] = "\u001di$}EkE44 |r'7d\"\u001ar\u001alnb\u0017\u001b\u001c<iy\u0015&G6)t|";
      j[133] = "\fi3\u0005=LT4#X\u0004Ď65s\u0005h\u0007F~8\tg[";
      j[134] = "B;R3R\u0016\u001afBnkɡxg\u00123\u0007]\b,Y?\b\u0001";
      j[135] = ".B\fG\b++\u000e\u0016N\u001aRk\u00181^\u00023q\u0010j\u0018@6nE\u001bZ\u0017\",\u007f";
      j[136] = "lx,$C=4%<yzĽV$l$\u0016v&o'(\u0019*";
      j[137] = "_\f\u0004>\u001cz\u0007Q\u0014c%ԧePD>I1\u0015\u001b\u000f2Fm";
      j[138] = "<7\f^_8dj\u001c\u0003fѣ\u0006kL^\nsv \u0007R\u0005/";
      j[139] = "ZZ0L\u001f~\u0018\u0016h\u001d|(f\u001chD\u0005>\u0017^?PG\u0004\\\u001e4YFu\u001eI \u001b|";
      j[140] = "\bl-)j)P1=tS\u055720m)?bB{&%0>";
      j[141] = "*7Xq/i92@gU2<\u0000Jq8)\f4IdU>98\u000b21n|6\r\t(k+#W9e5(32";
      j[142] = "LdR82Y\u00149Be\u000bƴv8\u00137eMFc]91\u0013";
      j[143] = "0N0Fk,5\u0002*OyU`\u000b.N}9\tInGbox\u000b9S U0N0Fk,5\u0002*OyU";
      j[144] = "\u0017Q8J\u00167\u0013A7F{(FR\u0013G\u0000;BH9L{}\u0013J+\u001b\n?D^i!G8AE?QC(NIR";
      j[145] = "|\u00195J\"P>N!\b\u0018J!G-ZyG=!h\u000bvY~\u00193\t`H<!,\u000bt_#\u0011aUwOF";
      j[146] = "\t^v5D\u0017\f\u0012l<VnJ\u000en=N\u0015]c)mR\u000b@\u001a,!H\u0002Rc";
      j[147] = "\u001az~{lZ\u001f6dr~#J?`szO#*f{%\u0018Gz#u##\u001az~{lZ\u001f6dr~#";
      j[148] = "HswXVsN6'Y*k\r)-T*)O,2\u0012[k\u00188p(\u001a#\b+2AMaOuK";
      j[149] = "k`d\u0019\u0012l4l`\u0019\u0000V4d,_>0.\te\u001c\u00014/p!\u001dN,R0c]\u001d++tb\u0012\u0005V";
   }

   private static Class D(long var0, long var2) {
      Class var5 = null;
      int var4 = C(var0, var2);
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

   private static Field o(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field p(Class var0, String var1, Class var2) {
      Field var3 = o(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = p(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field E(long var0, long var2) {
      int var4 = C(var0, var2);
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = k[var4];
         int var7 = var6.indexOf(8);
         Class var8 = D(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = D(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = o(var12, var10, var11);
            if (var13 != null) {
               j[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = p(var14[var15], var10, var11);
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
               var12 = D(1323725762189779L, 0L);
            }
         }
      }
   }

   private static Method o(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method p(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = o(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = p(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method F(long var0, long var2) {
      int var4 = C(var0, var2);
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = k[var4];
         int var7 = var6.indexOf(8);
         Class var8 = D(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = D(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = o(var23, var10, var15, var13, var14);
            if (var26 != null) {
               j[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = D(1323725762189779L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = p(var27[var18], var10, var15, var13, var14);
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
               var23 = D(1323725762189779L, 0L);
            }
         }
      }
   }

   private static MethodHandle h(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 244 && var8 != 'J' && var8 != 212 && var8 != 'M') {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 208) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 198) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 244) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'J') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 212) {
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

   private static Object h(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = h(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("h".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/Module_228DA0" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
