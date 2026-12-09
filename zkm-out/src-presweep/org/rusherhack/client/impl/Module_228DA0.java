package org.rusherhack.client.impl;

import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.HashMap;
import java.util.Map;
import org.rusherhack.client.api.events.client.chat.EventChatMessage;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.ui.window.WindowContentHandlerBase;
import org.rusherhack.client.api.utils.ChatUtils;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.MathUtils;

public final class Module_228DA0 extends ToggleableModule {
   private final String[] Ԛ;
   private final String[] Ԧ;
   private final String[] ɀ;
   private final String[] Module_C30314;
   private final String[] Module_5F6448;
   private final String[] Rusherhack$119;
   private final String[] Ъ;
   private final String[] Ѡ;
   private final String[] C;
   private final String[] URLClassLoaderImpl;
   private final String[] Rusherhack$24;
   private final EnumSetting<C_0167> ƕ = new EnumSetting<>(MathUtils.$("QIxC"), C_0167.NHACK);
   private final String[] CommandImpl2;
   private final String[] Җ;
   private final String[] Ԅ;
   private final String[] Module_A27211;
   private final String[] Render$20;
   private final String[] ListHudElementImpl2;
   private final String[] ή;
   private final String[] RusherhackImpl19;
   private final String[] Լ;
   private final String[] Ԇ;
   private final String[] m;
   private final String[] Ǟ;
   private final String[] ȏ;
   private final String[] Module_82D0B9;
   private final String[] C_03B5;
   private final String[] Ž;
   private final String[] Module_228DA0;
   private final String[] C_0578;
   private final String[] URLConnection;
   private final String[] GlobalsImpl5;
   private final String[] Module_7BB173;
   private final String[] Rusherhack$41;
   private final String[] У;
   private final String[] Module_D75BB4;
   private final String[] C_02C1;
   private final String[] Ε;
   private final String[] Module_F4C8D7;
   private static final Map e = new HashMap(13);

   private String C_01DF(String var1) {
      String var4 = Module_A8CD24.i();

      try {
         new BigInteger();
         int var10004 = 5 >> 2;
         this((int)var1, MessageDigest.digest(String.getBytes()));
         boolean var10005 = true;
         String var7 = BigInteger.toString(16);

         while (true) {
            var10004 = String.length();
            boolean var10007 = true;
            if (var10004 < 32) {
               var9 = WindowContentHandlerBase.$("J");
               var7 = String.concat(var7);
               if (var4 == null) {
                  continue;
               }
               break;
            }

            var9 = var7;
            break;
         }

         return var9;
      } catch (Throwable var6) {
         ChatUtils.print("Failed to convert text to MD5 -> { " + Throwable.getMessage());
         return var1;
      }
   }

   @Subscribe
   private void ListHudElement$ListItem$4(EventChatMessage param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.modules.decompiler.exps.Exprent.getAllExprents()" because "exprent" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:255)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:256)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:147)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:47)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:440)
      //
      // Bytecode:
      // 0000: invokestatic org/rusherhack/client/impl/Module_A8CD24.i ()Ljava/lang/String;
      // 0003: astore 4
      // 0005: aload 0
      // 0006: astore 5
      // 0008: aload 1
      // 0009: dup
      // 000a: invokestatic org/rusherhack/client/api/events/client/chat/EventChatMessage.getMessage ()Ljava/lang/String;
      // 000d: astore 8
      // 000f: invokestatic org/rusherhack/client/api/events/client/chat/EventChatMessage.getMessage ()Ljava/lang/String;
      // 0012: getstatic org/rusherhack/client/C_045F.EventCancellable$4 Lorg/rusherhack/client/C_045F;
      // 0015: invokestatic org/rusherhack/client/C_045F.ü ()Lorg/rusherhack/client/impl/Ӹ;
      // 0018: invokestatic org/rusherhack/client/impl/Ӹ.getPrefix ()Ljava/lang/String;
      // 001b: checkcast java/lang/String
      // 001e: invokestatic java/lang/String.startsWith (Ljava/lang/String;)Z
      // 0021: aload 4
      // 0023: ifnonnull 004d
      // 0026: ifne 0050
      // 0029: goto 0033
      // 002c: checkcast java/lang/Throwable
      // 002f: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0032: athrow
      // 0033: aload 8
      // 0035: ldc "\u0005"
      // 0037: checkcast java/lang/String
      // 003a: invokestatic org/rusherhack/core/utils/MathUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // 003d: checkcast java/lang/String
      // 0040: invokestatic java/lang/String.startsWith (Ljava/lang/String;)Z
      // 0043: goto 004d
      // 0046: checkcast java/lang/Throwable
      // 0049: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 004c: athrow
      // 004d: ifeq 0051
      // 0050: return
      // 0051: aload 1
      // 0052: aload 5
      // 0054: checkcast org/rusherhack/client/impl/Module_228DA0
      // 0057: getfield org/rusherhack/client/impl/Module_228DA0.ƕ Lorg/rusherhack/core/setting/EnumSetting;
      // 005a: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 005d: checkcast org/rusherhack/client/impl/C_0167
      // 0060: invokestatic org/rusherhack/client/impl/C_0167.ordinal ()I
      // 0063: tableswitch 49 0 8 66 4253 4457 4777 5587 4570 4759 6397 6422
      // 0094: new java/lang/MatchException
      // 0097: dup
      // 0098: aconst_null
      // 0099: dup
      // 009a: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 009d: athrow
      // 009e: checkcast java/lang/Throwable
      // 00a1: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 00a4: athrow
      // 00a5: new java/lang/StringBuilder
      // 00a8: dup
      // 00a9: invokespecial java/lang/StringBuilder.<init> ()V
      // 00ac: astore 1
      // 00ad: bipush 3
      // 00ae: bipush 3
      // 00af: ixor
      // 00b0: bipush 1
      // 00b1: dup
      // 00b2: pop2
      // 00b3: dup
      // 00b4: istore 7
      // 00b6: aload 8
      // 00b8: invokestatic java/lang/String.toCharArray ()[C
      // 00bb: arraylength
      // 00bc: if_icmpge 10f9
      // 00bf: aload 8
      // 00c1: aload 4
      // 00c3: ifnonnull 10fd
      // 00c6: goto 00d0
      // 00c9: checkcast java/lang/Throwable
      // 00cc: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 00cf: athrow
      // 00d0: invokestatic java/lang/String.toCharArray ()[C
      // 00d3: iload 7
      // 00d5: caload
      // 00d6: dup
      // 00d7: istore 6
      // 00d9: aload 4
      // 00db: ifnonnull 0130
      // 00de: bipush 97
      // 00e0: bipush 1
      // 00e1: dup
      // 00e2: pop2
      // 00e3: if_icmpeq 0113
      // 00e6: goto 00f0
      // 00e9: checkcast java/lang/Throwable
      // 00ec: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 00ef: athrow
      // 00f0: iload 6
      // 00f2: bipush 65
      // 00f4: bipush 1
      // 00f5: dup
      // 00f6: pop2
      // 00f7: aload 4
      // 00f9: ifnonnull 0168
      // 00fc: goto 0106
      // 00ff: checkcast java/lang/Throwable
      // 0102: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0105: athrow
      // 0106: if_icmpne 0148
      // 0109: goto 0113
      // 010c: checkcast java/lang/Throwable
      // 010f: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0112: athrow
      // 0113: new java/util/Random
      // 0116: dup
      // 0117: invokespecial java/util/Random.<init> ()V
      // 011a: aload 5
      // 011c: checkcast org/rusherhack/client/impl/Module_228DA0
      // 011f: getfield org/rusherhack/client/impl/Module_228DA0.m [Ljava/lang/String;
      // 0122: arraylength
      // 0123: invokestatic java/util/Random.nextInt (I)I
      // 0126: goto 0130
      // 0129: checkcast java/lang/Throwable
      // 012c: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 012f: athrow
      // 0130: istore 0
      // 0131: aload 1
      // 0132: aload 5
      // 0134: checkcast org/rusherhack/client/impl/Module_228DA0
      // 0137: getfield org/rusherhack/client/impl/Module_228DA0.m [Ljava/lang/String;
      // 013a: iload 0
      // 013b: aaload
      // 013c: checkcast java/lang/String
      // 013f: invokestatic java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0142: pop
      // 0143: aload 4
      // 0145: ifnull 10f1
      // 0148: iload 6
      // 014a: aload 4
      // 014c: ifnonnull 01ab
      // 014f: goto 0159
      // 0152: checkcast java/lang/Throwable
      // 0155: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0158: athrow
      // 0159: bipush 98
      // 015b: bipush 1
      // 015c: dup
      // 015d: pop2
      // 015e: goto 0168
      // 0161: checkcast java/lang/Throwable
      // 0164: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0167: athrow
      // 0168: if_icmpeq 018e
      // 016b: iload 6
      // 016d: bipush 66
      // 016f: bipush 1
      // 0170: dup
      // 0171: pop2
      // 0172: aload 4
      // 0174: ifnonnull 01e3
      // 0177: goto 0181
      // 017a: checkcast java/lang/Throwable
      // 017d: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0180: athrow
      // 0181: if_icmpne 01c3
      // 0184: goto 018e
      // 0187: checkcast java/lang/Throwable
      // 018a: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 018d: athrow
      // 018e: new java/util/Random
      // 0191: dup
      // 0192: invokespecial java/util/Random.<init> ()V
      // 0195: aload 5
      // 0197: checkcast org/rusherhack/client/impl/Module_228DA0
      // 019a: getfield org/rusherhack/client/impl/Module_228DA0.Լ [Ljava/lang/String;
      // 019d: arraylength
      // 019e: invokestatic java/util/Random.nextInt (I)I
      // 01a1: goto 01ab
      // 01a4: checkcast java/lang/Throwable
      // 01a7: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 01aa: athrow
      // 01ab: istore 0
      // 01ac: aload 1
      // 01ad: aload 5
      // 01af: checkcast org/rusherhack/client/impl/Module_228DA0
      // 01b2: getfield org/rusherhack/client/impl/Module_228DA0.Լ [Ljava/lang/String;
      // 01b5: iload 0
      // 01b6: aaload
      // 01b7: checkcast java/lang/String
      // 01ba: invokestatic java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 01bd: pop
      // 01be: aload 4
      // 01c0: ifnull 10f1
      // 01c3: iload 6
      // 01c5: aload 4
      // 01c7: ifnonnull 0226
      // 01ca: goto 01d4
      // 01cd: checkcast java/lang/Throwable
      // 01d0: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 01d3: athrow
      // 01d4: bipush 99
      // 01d6: bipush 1
      // 01d7: dup
      // 01d8: pop2
      // 01d9: goto 01e3
      // 01dc: checkcast java/lang/Throwable
      // 01df: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 01e2: athrow
      // 01e3: if_icmpeq 0209
      // 01e6: iload 6
      // 01e8: bipush 67
      // 01ea: bipush 1
      // 01eb: dup
      // 01ec: pop2
      // 01ed: aload 4
      // 01ef: ifnonnull 025e
      // 01f2: goto 01fc
      // 01f5: checkcast java/lang/Throwable
      // 01f8: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 01fb: athrow
      // 01fc: if_icmpne 023e
      // 01ff: goto 0209
      // 0202: checkcast java/lang/Throwable
      // 0205: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0208: athrow
      // 0209: new java/util/Random
      // 020c: dup
      // 020d: invokespecial java/util/Random.<init> ()V
      // 0210: aload 5
      // 0212: checkcast org/rusherhack/client/impl/Module_228DA0
      // 0215: getfield org/rusherhack/client/impl/Module_228DA0.Ѡ [Ljava/lang/String;
      // 0218: arraylength
      // 0219: invokestatic java/util/Random.nextInt (I)I
      // 021c: goto 0226
      // 021f: checkcast java/lang/Throwable
      // 0222: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0225: athrow
      // 0226: istore 0
      // 0227: aload 1
      // 0228: aload 5
      // 022a: checkcast org/rusherhack/client/impl/Module_228DA0
      // 022d: getfield org/rusherhack/client/impl/Module_228DA0.Ѡ [Ljava/lang/String;
      // 0230: iload 0
      // 0231: aaload
      // 0232: checkcast java/lang/String
      // 0235: invokestatic java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0238: pop
      // 0239: aload 4
      // 023b: ifnull 10f1
      // 023e: iload 6
      // 0240: aload 4
      // 0242: ifnonnull 02a1
      // 0245: goto 024f
      // 0248: checkcast java/lang/Throwable
      // 024b: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 024e: athrow
      // 024f: bipush 100
      // 0251: bipush 1
      // 0252: dup
      // 0253: pop2
      // 0254: goto 025e
      // 0257: checkcast java/lang/Throwable
      // 025a: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 025d: athrow
      // 025e: if_icmpeq 0284
      // 0261: iload 6
      // 0263: bipush 68
      // 0265: bipush 1
      // 0266: dup
      // 0267: pop2
      // 0268: aload 4
      // 026a: ifnonnull 02d9
      // 026d: goto 0277
      // 0270: checkcast java/lang/Throwable
      // 0273: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0276: athrow
      // 0277: if_icmpne 02b9
      // 027a: goto 0284
      // 027d: checkcast java/lang/Throwable
      // 0280: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0283: athrow
      // 0284: new java/util/Random
      // 0287: dup
      // 0288: invokespecial java/util/Random.<init> ()V
      // 028b: aload 5
      // 028d: checkcast org/rusherhack/client/impl/Module_228DA0
      // 0290: getfield org/rusherhack/client/impl/Module_228DA0.У [Ljava/lang/String;
      // 0293: arraylength
      // 0294: invokestatic java/util/Random.nextInt (I)I
      // 0297: goto 02a1
      // 029a: checkcast java/lang/Throwable
      // 029d: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 02a0: athrow
      // 02a1: istore 0
      // 02a2: aload 1
      // 02a3: aload 5
      // 02a5: checkcast org/rusherhack/client/impl/Module_228DA0
      // 02a8: getfield org/rusherhack/client/impl/Module_228DA0.У [Ljava/lang/String;
      // 02ab: iload 0
      // 02ac: aaload
      // 02ad: checkcast java/lang/String
      // 02b0: invokestatic java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 02b3: pop
      // 02b4: aload 4
      // 02b6: ifnull 10f1
      // 02b9: iload 6
      // 02bb: aload 4
      // 02bd: ifnonnull 031c
      // 02c0: goto 02ca
      // 02c3: checkcast java/lang/Throwable
      // 02c6: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 02c9: athrow
      // 02ca: bipush 101
      // 02cc: bipush 1
      // 02cd: dup
      // 02ce: pop2
      // 02cf: goto 02d9
      // 02d2: checkcast java/lang/Throwable
      // 02d5: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 02d8: athrow
      // 02d9: if_icmpeq 02ff
      // 02dc: iload 6
      // 02de: bipush 69
      // 02e0: bipush 1
      // 02e1: dup
      // 02e2: pop2
      // 02e3: aload 4
      // 02e5: ifnonnull 0354
      // 02e8: goto 02f2
      // 02eb: checkcast java/lang/Throwable
      // 02ee: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 02f1: athrow
      // 02f2: if_icmpne 0334
      // 02f5: goto 02ff
      // 02f8: checkcast java/lang/Throwable
      // 02fb: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 02fe: athrow
      // 02ff: new java/util/Random
      // 0302: dup
      // 0303: invokespecial java/util/Random.<init> ()V
      // 0306: aload 5
      // 0308: checkcast org/rusherhack/client/impl/Module_228DA0
      // 030b: getfield org/rusherhack/client/impl/Module_228DA0.URLConnection [Ljava/lang/String;
      // 030e: arraylength
      // 030f: invokestatic java/util/Random.nextInt (I)I
      // 0312: goto 031c
      // 0315: checkcast java/lang/Throwable
      // 0318: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 031b: athrow
      // 031c: istore 0
      // 031d: aload 1
      // 031e: aload 5
      // 0320: checkcast org/rusherhack/client/impl/Module_228DA0
      // 0323: getfield org/rusherhack/client/impl/Module_228DA0.URLConnection [Ljava/lang/String;
      // 0326: iload 0
      // 0327: aaload
      // 0328: checkcast java/lang/String
      // 032b: invokestatic java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 032e: pop
      // 032f: aload 4
      // 0331: ifnull 10f1
      // 0334: iload 6
      // 0336: aload 4
      // 0338: ifnonnull 0397
      // 033b: goto 0345
      // 033e: checkcast java/lang/Throwable
      // 0341: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0344: athrow
      // 0345: bipush 102
      // 0347: bipush 1
      // 0348: dup
      // 0349: pop2
      // 034a: goto 0354
      // 034d: checkcast java/lang/Throwable
      // 0350: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0353: athrow
      // 0354: if_icmpeq 037a
      // 0357: iload 6
      // 0359: bipush 70
      // 035b: bipush 1
      // 035c: dup
      // 035d: pop2
      // 035e: aload 4
      // 0360: ifnonnull 03cf
      // 0363: goto 036d
      // 0366: checkcast java/lang/Throwable
      // 0369: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 036c: athrow
      // 036d: if_icmpne 03af
      // 0370: goto 037a
      // 0373: checkcast java/lang/Throwable
      // 0376: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0379: athrow
      // 037a: new java/util/Random
      // 037d: dup
      // 037e: invokespecial java/util/Random.<init> ()V
      // 0381: aload 5
      // 0383: checkcast org/rusherhack/client/impl/Module_228DA0
      // 0386: getfield org/rusherhack/client/impl/Module_228DA0.Module_D75BB4 [Ljava/lang/String;
      // 0389: arraylength
      // 038a: invokestatic java/util/Random.nextInt (I)I
      // 038d: goto 0397
      // 0390: checkcast java/lang/Throwable
      // 0393: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0396: athrow
      // 0397: istore 0
      // 0398: aload 1
      // 0399: aload 5
      // 039b: checkcast org/rusherhack/client/impl/Module_228DA0
      // 039e: getfield org/rusherhack/client/impl/Module_228DA0.Module_D75BB4 [Ljava/lang/String;
      // 03a1: iload 0
      // 03a2: aaload
      // 03a3: checkcast java/lang/String
      // 03a6: invokestatic java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 03a9: pop
      // 03aa: aload 4
      // 03ac: ifnull 10f1
      // 03af: iload 6
      // 03b1: aload 4
      // 03b3: ifnonnull 0412
      // 03b6: goto 03c0
      // 03b9: checkcast java/lang/Throwable
      // 03bc: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 03bf: athrow
      // 03c0: bipush 103
      // 03c2: bipush 1
      // 03c3: dup
      // 03c4: pop2
      // 03c5: goto 03cf
      // 03c8: checkcast java/lang/Throwable
      // 03cb: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 03ce: athrow
      // 03cf: if_icmpeq 03f5
      // 03d2: iload 6
      // 03d4: bipush 71
      // 03d6: bipush 1
      // 03d7: dup
      // 03d8: pop2
      // 03d9: aload 4
      // 03db: ifnonnull 044a
      // 03de: goto 03e8
      // 03e1: checkcast java/lang/Throwable
      // 03e4: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 03e7: athrow
      // 03e8: if_icmpne 042a
      // 03eb: goto 03f5
      // 03ee: checkcast java/lang/Throwable
      // 03f1: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 03f4: athrow
      // 03f5: new java/util/Random
      // 03f8: dup
      // 03f9: invokespecial java/util/Random.<init> ()V
      // 03fc: aload 5
      // 03fe: checkcast org/rusherhack/client/impl/Module_228DA0
      // 0401: getfield org/rusherhack/client/impl/Module_228DA0.Ԇ [Ljava/lang/String;
      // 0404: arraylength
      // 0405: invokestatic java/util/Random.nextInt (I)I
      // 0408: goto 0412
      // 040b: checkcast java/lang/Throwable
      // 040e: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0411: athrow
      // 0412: istore 0
      // 0413: aload 1
      // 0414: aload 5
      // 0416: checkcast org/rusherhack/client/impl/Module_228DA0
      // 0419: getfield org/rusherhack/client/impl/Module_228DA0.Ԇ [Ljava/lang/String;
      // 041c: iload 0
      // 041d: aaload
      // 041e: checkcast java/lang/String
      // 0421: invokestatic java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0424: pop
      // 0425: aload 4
      // 0427: ifnull 10f1
      // 042a: iload 6
      // 042c: aload 4
      // 042e: ifnonnull 048d
      // 0431: goto 043b
      // 0434: checkcast java/lang/Throwable
      // 0437: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 043a: athrow
      // 043b: bipush 104
      // 043d: bipush 1
      // 043e: dup
      // 043f: pop2
      // 0440: goto 044a
      // 0443: checkcast java/lang/Throwable
      // 0446: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0449: athrow
      // 044a: if_icmpeq 0470
      // 044d: iload 6
      // 044f: bipush 72
      // 0451: bipush 1
      // 0452: dup
      // 0453: pop2
      // 0454: aload 4
      // 0456: ifnonnull 04c5
      // 0459: goto 0463
      // 045c: checkcast java/lang/Throwable
      // 045f: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0462: athrow
      // 0463: if_icmpne 04a5
      // 0466: goto 0470
      // 0469: checkcast java/lang/Throwable
      // 046c: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 046f: athrow
      // 0470: new java/util/Random
      // 0473: dup
      // 0474: invokespecial java/util/Random.<init> ()V
      // 0477: aload 5
      // 0479: checkcast org/rusherhack/client/impl/Module_228DA0
      // 047c: getfield org/rusherhack/client/impl/Module_228DA0.Ъ [Ljava/lang/String;
      // 047f: arraylength
      // 0480: invokestatic java/util/Random.nextInt (I)I
      // 0483: goto 048d
      // 0486: checkcast java/lang/Throwable
      // 0489: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 048c: athrow
      // 048d: istore 0
      // 048e: aload 1
      // 048f: aload 5
      // 0491: checkcast org/rusherhack/client/impl/Module_228DA0
      // 0494: getfield org/rusherhack/client/impl/Module_228DA0.Ъ [Ljava/lang/String;
      // 0497: iload 0
      // 0498: aaload
      // 0499: checkcast java/lang/String
      // 049c: invokestatic java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 049f: pop
      // 04a0: aload 4
      // 04a2: ifnull 10f1
      // 04a5: iload 6
      // 04a7: aload 4
      // 04a9: ifnonnull 0508
      // 04ac: goto 04b6
      // 04af: checkcast java/lang/Throwable
      // 04b2: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 04b5: athrow
      // 04b6: bipush 105
      // 04b8: bipush 1
      // 04b9: dup
      // 04ba: pop2
      // 04bb: goto 04c5
      // 04be: checkcast java/lang/Throwable
      // 04c1: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 04c4: athrow
      // 04c5: if_icmpeq 04eb
      // 04c8: iload 6
      // 04ca: bipush 73
      // 04cc: bipush 1
      // 04cd: dup
      // 04ce: pop2
      // 04cf: aload 4
      // 04d1: ifnonnull 0540
      // 04d4: goto 04de
      // 04d7: checkcast java/lang/Throwable
      // 04da: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 04dd: athrow
      // 04de: if_icmpne 0520
      // 04e1: goto 04eb
      // 04e4: checkcast java/lang/Throwable
      // 04e7: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 04ea: athrow
      // 04eb: new java/util/Random
      // 04ee: dup
      // 04ef: invokespecial java/util/Random.<init> ()V
      // 04f2: aload 5
      // 04f4: checkcast org/rusherhack/client/impl/Module_228DA0
      // 04f7: getfield org/rusherhack/client/impl/Module_228DA0.Rusherhack$41 [Ljava/lang/String;
      // 04fa: arraylength
      // 04fb: invokestatic java/util/Random.nextInt (I)I
      // 04fe: goto 0508
      // 0501: checkcast java/lang/Throwable
      // 0504: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0507: athrow
      // 0508: istore 0
      // 0509: aload 1
      // 050a: aload 5
      // 050c: checkcast org/rusherhack/client/impl/Module_228DA0
      // 050f: getfield org/rusherhack/client/impl/Module_228DA0.Rusherhack$41 [Ljava/lang/String;
      // 0512: iload 0
      // 0513: aaload
      // 0514: checkcast java/lang/String
      // 0517: invokestatic java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 051a: pop
      // 051b: aload 4
      // 051d: ifnull 10f1
      // 0520: iload 6
      // 0522: aload 4
      // 0524: ifnonnull 0583
      // 0527: goto 0531
      // 052a: checkcast java/lang/Throwable
      // 052d: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0530: athrow
      // 0531: bipush 106
      // 0533: bipush 1
      // 0534: dup
      // 0535: pop2
      // 0536: goto 0540
      // 0539: checkcast java/lang/Throwable
      // 053c: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 053f: athrow
      // 0540: if_icmpeq 0566
      // 0543: iload 6
      // 0545: bipush 74
      // 0547: bipush 1
      // 0548: dup
      // 0549: pop2
      // 054a: aload 4
      // 054c: ifnonnull 05bb
      // 054f: goto 0559
      // 0552: checkcast java/lang/Throwable
      // 0555: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0558: athrow
      // 0559: if_icmpne 059b
      // 055c: goto 0566
      // 055f: checkcast java/lang/Throwable
      // 0562: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0565: athrow
      // 0566: new java/util/Random
      // 0569: dup
      // 056a: invokespecial java/util/Random.<init> ()V
      // 056d: aload 5
      // 056f: checkcast org/rusherhack/client/impl/Module_228DA0
      // 0572: getfield org/rusherhack/client/impl/Module_228DA0.Render$20 [Ljava/lang/String;
      // 0575: arraylength
      // 0576: invokestatic java/util/Random.nextInt (I)I
      // 0579: goto 0583
      // 057c: checkcast java/lang/Throwable
      // 057f: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0582: athrow
      // 0583: istore 0
      // 0584: aload 1
      // 0585: aload 5
      // 0587: checkcast org/rusherhack/client/impl/Module_228DA0
      // 058a: getfield org/rusherhack/client/impl/Module_228DA0.Render$20 [Ljava/lang/String;
      // 058d: iload 0
      // 058e: aaload
      // 058f: checkcast java/lang/String
      // 0592: invokestatic java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0595: pop
      // 0596: aload 4
      // 0598: ifnull 10f1
      // 059b: iload 6
      // 059d: aload 4
      // 059f: ifnonnull 05fe
      // 05a2: goto 05ac
      // 05a5: checkcast java/lang/Throwable
      // 05a8: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 05ab: athrow
      // 05ac: bipush 107
      // 05ae: bipush 1
      // 05af: dup
      // 05b0: pop2
      // 05b1: goto 05bb
      // 05b4: checkcast java/lang/Throwable
      // 05b7: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 05ba: athrow
      // 05bb: if_icmpeq 05e1
      // 05be: iload 6
      // 05c0: bipush 75
      // 05c2: bipush 1
      // 05c3: dup
      // 05c4: pop2
      // 05c5: aload 4
      // 05c7: ifnonnull 0636
      // 05ca: goto 05d4
      // 05cd: checkcast java/lang/Throwable
      // 05d0: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 05d3: athrow
      // 05d4: if_icmpne 0616
      // 05d7: goto 05e1
      // 05da: checkcast java/lang/Throwable
      // 05dd: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 05e0: athrow
      // 05e1: new java/util/Random
      // 05e4: dup
      // 05e5: invokespecial java/util/Random.<init> ()V
      // 05e8: aload 5
      // 05ea: checkcast org/rusherhack/client/impl/Module_228DA0
      // 05ed: getfield org/rusherhack/client/impl/Module_228DA0.Module_5F6448 [Ljava/lang/String;
      // 05f0: arraylength
      // 05f1: invokestatic java/util/Random.nextInt (I)I
      // 05f4: goto 05fe
      // 05f7: checkcast java/lang/Throwable
      // 05fa: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 05fd: athrow
      // 05fe: istore 0
      // 05ff: aload 1
      // 0600: aload 5
      // 0602: checkcast org/rusherhack/client/impl/Module_228DA0
      // 0605: getfield org/rusherhack/client/impl/Module_228DA0.Module_5F6448 [Ljava/lang/String;
      // 0608: iload 0
      // 0609: aaload
      // 060a: checkcast java/lang/String
      // 060d: invokestatic java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0610: pop
      // 0611: aload 4
      // 0613: ifnull 10f1
      // 0616: iload 6
      // 0618: aload 4
      // 061a: ifnonnull 0679
      // 061d: goto 0627
      // 0620: checkcast java/lang/Throwable
      // 0623: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0626: athrow
      // 0627: bipush 108
      // 0629: bipush 1
      // 062a: dup
      // 062b: pop2
      // 062c: goto 0636
      // 062f: checkcast java/lang/Throwable
      // 0632: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0635: athrow
      // 0636: if_icmpeq 065c
      // 0639: iload 6
      // 063b: bipush 76
      // 063d: bipush 1
      // 063e: dup
      // 063f: pop2
      // 0640: aload 4
      // 0642: ifnonnull 06b1
      // 0645: goto 064f
      // 0648: checkcast java/lang/Throwable
      // 064b: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 064e: athrow
      // 064f: if_icmpne 0691
      // 0652: goto 065c
      // 0655: checkcast java/lang/Throwable
      // 0658: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 065b: athrow
      // 065c: new java/util/Random
      // 065f: dup
      // 0660: invokespecial java/util/Random.<init> ()V
      // 0663: aload 5
      // 0665: checkcast org/rusherhack/client/impl/Module_228DA0
      // 0668: getfield org/rusherhack/client/impl/Module_228DA0.Module_7BB173 [Ljava/lang/String;
      // 066b: arraylength
      // 066c: invokestatic java/util/Random.nextInt (I)I
      // 066f: goto 0679
      // 0672: checkcast java/lang/Throwable
      // 0675: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0678: athrow
      // 0679: istore 0
      // 067a: aload 1
      // 067b: aload 5
      // 067d: checkcast org/rusherhack/client/impl/Module_228DA0
      // 0680: getfield org/rusherhack/client/impl/Module_228DA0.Module_7BB173 [Ljava/lang/String;
      // 0683: iload 0
      // 0684: aaload
      // 0685: checkcast java/lang/String
      // 0688: invokestatic java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 068b: pop
      // 068c: aload 4
      // 068e: ifnull 10f1
      // 0691: iload 6
      // 0693: aload 4
      // 0695: ifnonnull 06f4
      // 0698: goto 06a2
      // 069b: checkcast java/lang/Throwable
      // 069e: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 06a1: athrow
      // 06a2: bipush 109
      // 06a4: bipush 1
      // 06a5: dup
      // 06a6: pop2
      // 06a7: goto 06b1
      // 06aa: checkcast java/lang/Throwable
      // 06ad: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 06b0: athrow
      // 06b1: if_icmpeq 06d7
      // 06b4: iload 6
      // 06b6: bipush 77
      // 06b8: bipush 1
      // 06b9: dup
      // 06ba: pop2
      // 06bb: aload 4
      // 06bd: ifnonnull 072c
      // 06c0: goto 06ca
      // 06c3: checkcast java/lang/Throwable
      // 06c6: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 06c9: athrow
      // 06ca: if_icmpne 070c
      // 06cd: goto 06d7
      // 06d0: checkcast java/lang/Throwable
      // 06d3: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 06d6: athrow
      // 06d7: new java/util/Random
      // 06da: dup
      // 06db: invokespecial java/util/Random.<init> ()V
      // 06de: aload 5
      // 06e0: checkcast org/rusherhack/client/impl/Module_228DA0
      // 06e3: getfield org/rusherhack/client/impl/Module_228DA0.Module_C30314 [Ljava/lang/String;
      // 06e6: arraylength
      // 06e7: invokestatic java/util/Random.nextInt (I)I
      // 06ea: goto 06f4
      // 06ed: checkcast java/lang/Throwable
      // 06f0: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 06f3: athrow
      // 06f4: istore 0
      // 06f5: aload 1
      // 06f6: aload 5
      // 06f8: checkcast org/rusherhack/client/impl/Module_228DA0
      // 06fb: getfield org/rusherhack/client/impl/Module_228DA0.Module_C30314 [Ljava/lang/String;
      // 06fe: iload 0
      // 06ff: aaload
      // 0700: checkcast java/lang/String
      // 0703: invokestatic java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0706: pop
      // 0707: aload 4
      // 0709: ifnull 10f1
      // 070c: iload 6
      // 070e: aload 4
      // 0710: ifnonnull 076f
      // 0713: goto 071d
      // 0716: checkcast java/lang/Throwable
      // 0719: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 071c: athrow
      // 071d: bipush 110
      // 071f: bipush 1
      // 0720: dup
      // 0721: pop2
      // 0722: goto 072c
      // 0725: checkcast java/lang/Throwable
      // 0728: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 072b: athrow
      // 072c: if_icmpeq 0752
      // 072f: iload 6
      // 0731: bipush 78
      // 0733: bipush 1
      // 0734: dup
      // 0735: pop2
      // 0736: aload 4
      // 0738: ifnonnull 07a7
      // 073b: goto 0745
      // 073e: checkcast java/lang/Throwable
      // 0741: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0744: athrow
      // 0745: if_icmpne 0787
      // 0748: goto 0752
      // 074b: checkcast java/lang/Throwable
      // 074e: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0751: athrow
      // 0752: new java/util/Random
      // 0755: dup
      // 0756: invokespecial java/util/Random.<init> ()V
      // 0759: aload 5
      // 075b: checkcast org/rusherhack/client/impl/Module_228DA0
      // 075e: getfield org/rusherhack/client/impl/Module_228DA0.URLClassLoaderImpl [Ljava/lang/String;
      // 0761: arraylength
      // 0762: invokestatic java/util/Random.nextInt (I)I
      // 0765: goto 076f
      // 0768: checkcast java/lang/Throwable
      // 076b: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 076e: athrow
      // 076f: istore 0
      // 0770: aload 1
      // 0771: aload 5
      // 0773: checkcast org/rusherhack/client/impl/Module_228DA0
      // 0776: getfield org/rusherhack/client/impl/Module_228DA0.URLClassLoaderImpl [Ljava/lang/String;
      // 0779: iload 0
      // 077a: aaload
      // 077b: checkcast java/lang/String
      // 077e: invokestatic java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0781: pop
      // 0782: aload 4
      // 0784: ifnull 10f1
      // 0787: iload 6
      // 0789: aload 4
      // 078b: ifnonnull 07ea
      // 078e: goto 0798
      // 0791: checkcast java/lang/Throwable
      // 0794: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0797: athrow
      // 0798: bipush 111
      // 079a: bipush 1
      // 079b: dup
      // 079c: pop2
      // 079d: goto 07a7
      // 07a0: checkcast java/lang/Throwable
      // 07a3: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 07a6: athrow
      // 07a7: if_icmpeq 07cd
      // 07aa: iload 6
      // 07ac: bipush 79
      // 07ae: bipush 1
      // 07af: dup
      // 07b0: pop2
      // 07b1: aload 4
      // 07b3: ifnonnull 0822
      // 07b6: goto 07c0
      // 07b9: checkcast java/lang/Throwable
      // 07bc: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 07bf: athrow
      // 07c0: if_icmpne 0802
      // 07c3: goto 07cd
      // 07c6: checkcast java/lang/Throwable
      // 07c9: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 07cc: athrow
      // 07cd: new java/util/Random
      // 07d0: dup
      // 07d1: invokespecial java/util/Random.<init> ()V
      // 07d4: aload 5
      // 07d6: checkcast org/rusherhack/client/impl/Module_228DA0
      // 07d9: getfield org/rusherhack/client/impl/Module_228DA0.Rusherhack$119 [Ljava/lang/String;
      // 07dc: arraylength
      // 07dd: invokestatic java/util/Random.nextInt (I)I
      // 07e0: goto 07ea
      // 07e3: checkcast java/lang/Throwable
      // 07e6: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 07e9: athrow
      // 07ea: istore 0
      // 07eb: aload 1
      // 07ec: aload 5
      // 07ee: checkcast org/rusherhack/client/impl/Module_228DA0
      // 07f1: getfield org/rusherhack/client/impl/Module_228DA0.Rusherhack$119 [Ljava/lang/String;
      // 07f4: iload 0
      // 07f5: aaload
      // 07f6: checkcast java/lang/String
      // 07f9: invokestatic java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 07fc: pop
      // 07fd: aload 4
      // 07ff: ifnull 10f1
      // 0802: iload 6
      // 0804: aload 4
      // 0806: ifnonnull 0865
      // 0809: goto 0813
      // 080c: checkcast java/lang/Throwable
      // 080f: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0812: athrow
      // 0813: bipush 112
      // 0815: bipush 1
      // 0816: dup
      // 0817: pop2
      // 0818: goto 0822
      // 081b: checkcast java/lang/Throwable
      // 081e: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0821: athrow
      // 0822: if_icmpeq 0848
      // 0825: iload 6
      // 0827: bipush 80
      // 0829: bipush 1
      // 082a: dup
      // 082b: pop2
      // 082c: aload 4
      // 082e: ifnonnull 089d
      // 0831: goto 083b
      // 0834: checkcast java/lang/Throwable
      // 0837: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 083a: athrow
      // 083b: if_icmpne 087d
      // 083e: goto 0848
      // 0841: checkcast java/lang/Throwable
      // 0844: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0847: athrow
      // 0848: new java/util/Random
      // 084b: dup
      // 084c: invokespecial java/util/Random.<init> ()V
      // 084f: aload 5
      // 0851: checkcast org/rusherhack/client/impl/Module_228DA0
      // 0854: getfield org/rusherhack/client/impl/Module_228DA0.ȏ [Ljava/lang/String;
      // 0857: arraylength
      // 0858: invokestatic java/util/Random.nextInt (I)I
      // 085b: goto 0865
      // 085e: checkcast java/lang/Throwable
      // 0861: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0864: athrow
      // 0865: istore 0
      // 0866: aload 1
      // 0867: aload 5
      // 0869: checkcast org/rusherhack/client/impl/Module_228DA0
      // 086c: getfield org/rusherhack/client/impl/Module_228DA0.ȏ [Ljava/lang/String;
      // 086f: iload 0
      // 0870: aaload
      // 0871: checkcast java/lang/String
      // 0874: invokestatic java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0877: pop
      // 0878: aload 4
      // 087a: ifnull 10f1
      // 087d: iload 6
      // 087f: aload 4
      // 0881: ifnonnull 08e0
      // 0884: goto 088e
      // 0887: checkcast java/lang/Throwable
      // 088a: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 088d: athrow
      // 088e: bipush 113
      // 0890: bipush 1
      // 0891: dup
      // 0892: pop2
      // 0893: goto 089d
      // 0896: checkcast java/lang/Throwable
      // 0899: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 089c: athrow
      // 089d: if_icmpeq 08c3
      // 08a0: iload 6
      // 08a2: bipush 81
      // 08a4: bipush 1
      // 08a5: dup
      // 08a6: pop2
      // 08a7: aload 4
      // 08a9: ifnonnull 0918
      // 08ac: goto 08b6
      // 08af: checkcast java/lang/Throwable
      // 08b2: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 08b5: athrow
      // 08b6: if_icmpne 08f8
      // 08b9: goto 08c3
      // 08bc: checkcast java/lang/Throwable
      // 08bf: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 08c2: athrow
      // 08c3: new java/util/Random
      // 08c6: dup
      // 08c7: invokespecial java/util/Random.<init> ()V
      // 08ca: aload 5
      // 08cc: checkcast org/rusherhack/client/impl/Module_228DA0
      // 08cf: getfield org/rusherhack/client/impl/Module_228DA0.Ԧ [Ljava/lang/String;
      // 08d2: arraylength
      // 08d3: invokestatic java/util/Random.nextInt (I)I
      // 08d6: goto 08e0
      // 08d9: checkcast java/lang/Throwable
      // 08dc: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 08df: athrow
      // 08e0: istore 0
      // 08e1: aload 1
      // 08e2: aload 5
      // 08e4: checkcast org/rusherhack/client/impl/Module_228DA0
      // 08e7: getfield org/rusherhack/client/impl/Module_228DA0.Ԧ [Ljava/lang/String;
      // 08ea: iload 0
      // 08eb: aaload
      // 08ec: checkcast java/lang/String
      // 08ef: invokestatic java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 08f2: pop
      // 08f3: aload 4
      // 08f5: ifnull 10f1
      // 08f8: iload 6
      // 08fa: aload 4
      // 08fc: ifnonnull 095b
      // 08ff: goto 0909
      // 0902: checkcast java/lang/Throwable
      // 0905: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0908: athrow
      // 0909: bipush 114
      // 090b: bipush 1
      // 090c: dup
      // 090d: pop2
      // 090e: goto 0918
      // 0911: checkcast java/lang/Throwable
      // 0914: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0917: athrow
      // 0918: if_icmpeq 093e
      // 091b: iload 6
      // 091d: bipush 82
      // 091f: bipush 1
      // 0920: dup
      // 0921: pop2
      // 0922: aload 4
      // 0924: ifnonnull 0993
      // 0927: goto 0931
      // 092a: checkcast java/lang/Throwable
      // 092d: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0930: athrow
      // 0931: if_icmpne 0973
      // 0934: goto 093e
      // 0937: checkcast java/lang/Throwable
      // 093a: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 093d: athrow
      // 093e: new java/util/Random
      // 0941: dup
      // 0942: invokespecial java/util/Random.<init> ()V
      // 0945: aload 5
      // 0947: checkcast org/rusherhack/client/impl/Module_228DA0
      // 094a: getfield org/rusherhack/client/impl/Module_228DA0.Ԅ [Ljava/lang/String;
      // 094d: arraylength
      // 094e: invokestatic java/util/Random.nextInt (I)I
      // 0951: goto 095b
      // 0954: checkcast java/lang/Throwable
      // 0957: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 095a: athrow
      // 095b: istore 0
      // 095c: aload 1
      // 095d: aload 5
      // 095f: checkcast org/rusherhack/client/impl/Module_228DA0
      // 0962: getfield org/rusherhack/client/impl/Module_228DA0.Ԅ [Ljava/lang/String;
      // 0965: iload 0
      // 0966: aaload
      // 0967: checkcast java/lang/String
      // 096a: invokestatic java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 096d: pop
      // 096e: aload 4
      // 0970: ifnull 10f1
      // 0973: iload 6
      // 0975: aload 4
      // 0977: ifnonnull 09d6
      // 097a: goto 0984
      // 097d: checkcast java/lang/Throwable
      // 0980: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0983: athrow
      // 0984: bipush 115
      // 0986: bipush 1
      // 0987: dup
      // 0988: pop2
      // 0989: goto 0993
      // 098c: checkcast java/lang/Throwable
      // 098f: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0992: athrow
      // 0993: if_icmpeq 09b9
      // 0996: iload 6
      // 0998: bipush 83
      // 099a: bipush 1
      // 099b: dup
      // 099c: pop2
      // 099d: aload 4
      // 099f: ifnonnull 0a0e
      // 09a2: goto 09ac
      // 09a5: checkcast java/lang/Throwable
      // 09a8: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 09ab: athrow
      // 09ac: if_icmpne 09ee
      // 09af: goto 09b9
      // 09b2: checkcast java/lang/Throwable
      // 09b5: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 09b8: athrow
      // 09b9: new java/util/Random
      // 09bc: dup
      // 09bd: invokespecial java/util/Random.<init> ()V
      // 09c0: aload 5
      // 09c2: checkcast org/rusherhack/client/impl/Module_228DA0
      // 09c5: getfield org/rusherhack/client/impl/Module_228DA0.RusherhackImpl19 [Ljava/lang/String;
      // 09c8: arraylength
      // 09c9: invokestatic java/util/Random.nextInt (I)I
      // 09cc: goto 09d6
      // 09cf: checkcast java/lang/Throwable
      // 09d2: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 09d5: athrow
      // 09d6: istore 0
      // 09d7: aload 1
      // 09d8: aload 5
      // 09da: checkcast org/rusherhack/client/impl/Module_228DA0
      // 09dd: getfield org/rusherhack/client/impl/Module_228DA0.RusherhackImpl19 [Ljava/lang/String;
      // 09e0: iload 0
      // 09e1: aaload
      // 09e2: checkcast java/lang/String
      // 09e5: invokestatic java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 09e8: pop
      // 09e9: aload 4
      // 09eb: ifnull 10f1
      // 09ee: iload 6
      // 09f0: aload 4
      // 09f2: ifnonnull 0a51
      // 09f5: goto 09ff
      // 09f8: checkcast java/lang/Throwable
      // 09fb: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 09fe: athrow
      // 09ff: bipush 116
      // 0a01: bipush 1
      // 0a02: dup
      // 0a03: pop2
      // 0a04: goto 0a0e
      // 0a07: checkcast java/lang/Throwable
      // 0a0a: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0a0d: athrow
      // 0a0e: if_icmpeq 0a34
      // 0a11: iload 6
      // 0a13: bipush 84
      // 0a15: bipush 1
      // 0a16: dup
      // 0a17: pop2
      // 0a18: aload 4
      // 0a1a: ifnonnull 0a89
      // 0a1d: goto 0a27
      // 0a20: checkcast java/lang/Throwable
      // 0a23: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0a26: athrow
      // 0a27: if_icmpne 0a69
      // 0a2a: goto 0a34
      // 0a2d: checkcast java/lang/Throwable
      // 0a30: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0a33: athrow
      // 0a34: new java/util/Random
      // 0a37: dup
      // 0a38: invokespecial java/util/Random.<init> ()V
      // 0a3b: aload 5
      // 0a3d: checkcast org/rusherhack/client/impl/Module_228DA0
      // 0a40: getfield org/rusherhack/client/impl/Module_228DA0.Ǟ [Ljava/lang/String;
      // 0a43: arraylength
      // 0a44: invokestatic java/util/Random.nextInt (I)I
      // 0a47: goto 0a51
      // 0a4a: checkcast java/lang/Throwable
      // 0a4d: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0a50: athrow
      // 0a51: istore 0
      // 0a52: aload 1
      // 0a53: aload 5
      // 0a55: checkcast org/rusherhack/client/impl/Module_228DA0
      // 0a58: getfield org/rusherhack/client/impl/Module_228DA0.Ǟ [Ljava/lang/String;
      // 0a5b: iload 0
      // 0a5c: aaload
      // 0a5d: checkcast java/lang/String
      // 0a60: invokestatic java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0a63: pop
      // 0a64: aload 4
      // 0a66: ifnull 10f1
      // 0a69: iload 6
      // 0a6b: aload 4
      // 0a6d: ifnonnull 0acc
      // 0a70: goto 0a7a
      // 0a73: checkcast java/lang/Throwable
      // 0a76: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0a79: athrow
      // 0a7a: bipush 117
      // 0a7c: bipush 1
      // 0a7d: dup
      // 0a7e: pop2
      // 0a7f: goto 0a89
      // 0a82: checkcast java/lang/Throwable
      // 0a85: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0a88: athrow
      // 0a89: if_icmpeq 0aaf
      // 0a8c: iload 6
      // 0a8e: bipush 85
      // 0a90: bipush 1
      // 0a91: dup
      // 0a92: pop2
      // 0a93: aload 4
      // 0a95: ifnonnull 0b04
      // 0a98: goto 0aa2
      // 0a9b: checkcast java/lang/Throwable
      // 0a9e: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0aa1: athrow
      // 0aa2: if_icmpne 0ae4
      // 0aa5: goto 0aaf
      // 0aa8: checkcast java/lang/Throwable
      // 0aab: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0aae: athrow
      // 0aaf: new java/util/Random
      // 0ab2: dup
      // 0ab3: invokespecial java/util/Random.<init> ()V
      // 0ab6: aload 5
      // 0ab8: checkcast org/rusherhack/client/impl/Module_228DA0
      // 0abb: getfield org/rusherhack/client/impl/Module_228DA0.C_02C1 [Ljava/lang/String;
      // 0abe: arraylength
      // 0abf: invokestatic java/util/Random.nextInt (I)I
      // 0ac2: goto 0acc
      // 0ac5: checkcast java/lang/Throwable
      // 0ac8: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0acb: athrow
      // 0acc: istore 0
      // 0acd: aload 1
      // 0ace: aload 5
      // 0ad0: checkcast org/rusherhack/client/impl/Module_228DA0
      // 0ad3: getfield org/rusherhack/client/impl/Module_228DA0.C_02C1 [Ljava/lang/String;
      // 0ad6: iload 0
      // 0ad7: aaload
      // 0ad8: checkcast java/lang/String
      // 0adb: invokestatic java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0ade: pop
      // 0adf: aload 4
      // 0ae1: ifnull 10f1
      // 0ae4: iload 6
      // 0ae6: aload 4
      // 0ae8: ifnonnull 0b47
      // 0aeb: goto 0af5
      // 0aee: checkcast java/lang/Throwable
      // 0af1: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0af4: athrow
      // 0af5: bipush 118
      // 0af7: bipush 1
      // 0af8: dup
      // 0af9: pop2
      // 0afa: goto 0b04
      // 0afd: checkcast java/lang/Throwable
      // 0b00: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0b03: athrow
      // 0b04: if_icmpeq 0b2a
      // 0b07: iload 6
      // 0b09: bipush 86
      // 0b0b: bipush 1
      // 0b0c: dup
      // 0b0d: pop2
      // 0b0e: aload 4
      // 0b10: ifnonnull 0b7f
      // 0b13: goto 0b1d
      // 0b16: checkcast java/lang/Throwable
      // 0b19: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0b1c: athrow
      // 0b1d: if_icmpne 0b5f
      // 0b20: goto 0b2a
      // 0b23: checkcast java/lang/Throwable
      // 0b26: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0b29: athrow
      // 0b2a: new java/util/Random
      // 0b2d: dup
      // 0b2e: invokespecial java/util/Random.<init> ()V
      // 0b31: aload 5
      // 0b33: checkcast org/rusherhack/client/impl/Module_228DA0
      // 0b36: getfield org/rusherhack/client/impl/Module_228DA0.C_03B5 [Ljava/lang/String;
      // 0b39: arraylength
      // 0b3a: invokestatic java/util/Random.nextInt (I)I
      // 0b3d: goto 0b47
      // 0b40: checkcast java/lang/Throwable
      // 0b43: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0b46: athrow
      // 0b47: istore 0
      // 0b48: aload 1
      // 0b49: aload 5
      // 0b4b: checkcast org/rusherhack/client/impl/Module_228DA0
      // 0b4e: getfield org/rusherhack/client/impl/Module_228DA0.C_03B5 [Ljava/lang/String;
      // 0b51: iload 0
      // 0b52: aaload
      // 0b53: checkcast java/lang/String
      // 0b56: invokestatic java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0b59: pop
      // 0b5a: aload 4
      // 0b5c: ifnull 10f1
      // 0b5f: iload 6
      // 0b61: aload 4
      // 0b63: ifnonnull 0bc2
      // 0b66: goto 0b70
      // 0b69: checkcast java/lang/Throwable
      // 0b6c: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0b6f: athrow
      // 0b70: bipush 119
      // 0b72: bipush 1
      // 0b73: dup
      // 0b74: pop2
      // 0b75: goto 0b7f
      // 0b78: checkcast java/lang/Throwable
      // 0b7b: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0b7e: athrow
      // 0b7f: if_icmpeq 0ba5
      // 0b82: iload 6
      // 0b84: bipush 87
      // 0b86: bipush 1
      // 0b87: dup
      // 0b88: pop2
      // 0b89: aload 4
      // 0b8b: ifnonnull 0bfa
      // 0b8e: goto 0b98
      // 0b91: checkcast java/lang/Throwable
      // 0b94: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0b97: athrow
      // 0b98: if_icmpne 0bda
      // 0b9b: goto 0ba5
      // 0b9e: checkcast java/lang/Throwable
      // 0ba1: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0ba4: athrow
      // 0ba5: new java/util/Random
      // 0ba8: dup
      // 0ba9: invokespecial java/util/Random.<init> ()V
      // 0bac: aload 5
      // 0bae: checkcast org/rusherhack/client/impl/Module_228DA0
      // 0bb1: getfield org/rusherhack/client/impl/Module_228DA0.Module_F4C8D7 [Ljava/lang/String;
      // 0bb4: arraylength
      // 0bb5: invokestatic java/util/Random.nextInt (I)I
      // 0bb8: goto 0bc2
      // 0bbb: checkcast java/lang/Throwable
      // 0bbe: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0bc1: athrow
      // 0bc2: istore 0
      // 0bc3: aload 1
      // 0bc4: aload 5
      // 0bc6: checkcast org/rusherhack/client/impl/Module_228DA0
      // 0bc9: getfield org/rusherhack/client/impl/Module_228DA0.Module_F4C8D7 [Ljava/lang/String;
      // 0bcc: iload 0
      // 0bcd: aaload
      // 0bce: checkcast java/lang/String
      // 0bd1: invokestatic java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0bd4: pop
      // 0bd5: aload 4
      // 0bd7: ifnull 10f1
      // 0bda: iload 6
      // 0bdc: aload 4
      // 0bde: ifnonnull 0c3d
      // 0be1: goto 0beb
      // 0be4: checkcast java/lang/Throwable
      // 0be7: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0bea: athrow
      // 0beb: bipush 120
      // 0bed: bipush 1
      // 0bee: dup
      // 0bef: pop2
      // 0bf0: goto 0bfa
      // 0bf3: checkcast java/lang/Throwable
      // 0bf6: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0bf9: athrow
      // 0bfa: if_icmpeq 0c20
      // 0bfd: iload 6
      // 0bff: bipush 88
      // 0c01: bipush 1
      // 0c02: dup
      // 0c03: pop2
      // 0c04: aload 4
      // 0c06: ifnonnull 0c75
      // 0c09: goto 0c13
      // 0c0c: checkcast java/lang/Throwable
      // 0c0f: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0c12: athrow
      // 0c13: if_icmpne 0c55
      // 0c16: goto 0c20
      // 0c19: checkcast java/lang/Throwable
      // 0c1c: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0c1f: athrow
      // 0c20: new java/util/Random
      // 0c23: dup
      // 0c24: invokespecial java/util/Random.<init> ()V
      // 0c27: aload 5
      // 0c29: checkcast org/rusherhack/client/impl/Module_228DA0
      // 0c2c: getfield org/rusherhack/client/impl/Module_228DA0.Module_82D0B9 [Ljava/lang/String;
      // 0c2f: arraylength
      // 0c30: invokestatic java/util/Random.nextInt (I)I
      // 0c33: goto 0c3d
      // 0c36: checkcast java/lang/Throwable
      // 0c39: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0c3c: athrow
      // 0c3d: istore 0
      // 0c3e: aload 1
      // 0c3f: aload 5
      // 0c41: checkcast org/rusherhack/client/impl/Module_228DA0
      // 0c44: getfield org/rusherhack/client/impl/Module_228DA0.Module_82D0B9 [Ljava/lang/String;
      // 0c47: iload 0
      // 0c48: aaload
      // 0c49: checkcast java/lang/String
      // 0c4c: invokestatic java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0c4f: pop
      // 0c50: aload 4
      // 0c52: ifnull 10f1
      // 0c55: iload 6
      // 0c57: aload 4
      // 0c59: ifnonnull 0cb8
      // 0c5c: goto 0c66
      // 0c5f: checkcast java/lang/Throwable
      // 0c62: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0c65: athrow
      // 0c66: bipush 121
      // 0c68: bipush 1
      // 0c69: dup
      // 0c6a: pop2
      // 0c6b: goto 0c75
      // 0c6e: checkcast java/lang/Throwable
      // 0c71: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0c74: athrow
      // 0c75: if_icmpeq 0c9b
      // 0c78: iload 6
      // 0c7a: bipush 89
      // 0c7c: bipush 1
      // 0c7d: dup
      // 0c7e: pop2
      // 0c7f: aload 4
      // 0c81: ifnonnull 0cf0
      // 0c84: goto 0c8e
      // 0c87: checkcast java/lang/Throwable
      // 0c8a: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0c8d: athrow
      // 0c8e: if_icmpne 0cd0
      // 0c91: goto 0c9b
      // 0c94: checkcast java/lang/Throwable
      // 0c97: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0c9a: athrow
      // 0c9b: new java/util/Random
      // 0c9e: dup
      // 0c9f: invokespecial java/util/Random.<init> ()V
      // 0ca2: aload 5
      // 0ca4: checkcast org/rusherhack/client/impl/Module_228DA0
      // 0ca7: getfield org/rusherhack/client/impl/Module_228DA0.Җ [Ljava/lang/String;
      // 0caa: arraylength
      // 0cab: invokestatic java/util/Random.nextInt (I)I
      // 0cae: goto 0cb8
      // 0cb1: checkcast java/lang/Throwable
      // 0cb4: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0cb7: athrow
      // 0cb8: istore 0
      // 0cb9: aload 1
      // 0cba: aload 5
      // 0cbc: checkcast org/rusherhack/client/impl/Module_228DA0
      // 0cbf: getfield org/rusherhack/client/impl/Module_228DA0.Җ [Ljava/lang/String;
      // 0cc2: iload 0
      // 0cc3: aaload
      // 0cc4: checkcast java/lang/String
      // 0cc7: invokestatic java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0cca: pop
      // 0ccb: aload 4
      // 0ccd: ifnull 10f1
      // 0cd0: iload 6
      // 0cd2: aload 4
      // 0cd4: ifnonnull 0d33
      // 0cd7: goto 0ce1
      // 0cda: checkcast java/lang/Throwable
      // 0cdd: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0ce0: athrow
      // 0ce1: bipush 122
      // 0ce3: bipush 1
      // 0ce4: dup
      // 0ce5: pop2
      // 0ce6: goto 0cf0
      // 0ce9: checkcast java/lang/Throwable
      // 0cec: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0cef: athrow
      // 0cf0: if_icmpeq 0d16
      // 0cf3: iload 6
      // 0cf5: bipush 90
      // 0cf7: bipush 1
      // 0cf8: dup
      // 0cf9: pop2
      // 0cfa: aload 4
      // 0cfc: ifnonnull 0d5c
      // 0cff: goto 0d09
      // 0d02: checkcast java/lang/Throwable
      // 0d05: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0d08: athrow
      // 0d09: if_icmpne 0d4b
      // 0d0c: goto 0d16
      // 0d0f: checkcast java/lang/Throwable
      // 0d12: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0d15: athrow
      // 0d16: new java/util/Random
      // 0d19: dup
      // 0d1a: invokespecial java/util/Random.<init> ()V
      // 0d1d: aload 5
      // 0d1f: checkcast org/rusherhack/client/impl/Module_228DA0
      // 0d22: getfield org/rusherhack/client/impl/Module_228DA0.ή [Ljava/lang/String;
      // 0d25: arraylength
      // 0d26: invokestatic java/util/Random.nextInt (I)I
      // 0d29: goto 0d33
      // 0d2c: checkcast java/lang/Throwable
      // 0d2f: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0d32: athrow
      // 0d33: istore 0
      // 0d34: aload 1
      // 0d35: aload 5
      // 0d37: checkcast org/rusherhack/client/impl/Module_228DA0
      // 0d3a: getfield org/rusherhack/client/impl/Module_228DA0.ή [Ljava/lang/String;
      // 0d3d: iload 0
      // 0d3e: aaload
      // 0d3f: checkcast java/lang/String
      // 0d42: invokestatic java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0d45: pop
      // 0d46: aload 4
      // 0d48: ifnull 10f1
      // 0d4b: iload 6
      // 0d4d: bipush 48
      // 0d4f: bipush 1
      // 0d50: dup
      // 0d51: pop2
      // 0d52: goto 0d5c
      // 0d55: checkcast java/lang/Throwable
      // 0d58: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0d5b: athrow
      // 0d5c: aload 4
      // 0d5e: ifnonnull 0daa
      // 0d61: if_icmpne 0d99
      // 0d64: goto 0d6e
      // 0d67: checkcast java/lang/Throwable
      // 0d6a: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0d6d: athrow
      // 0d6e: new java/util/Random
      // 0d71: dup
      // 0d72: invokespecial java/util/Random.<init> ()V
      // 0d75: aload 5
      // 0d77: checkcast org/rusherhack/client/impl/Module_228DA0
      // 0d7a: getfield org/rusherhack/client/impl/Module_228DA0.Rusherhack$24 [Ljava/lang/String;
      // 0d7d: arraylength
      // 0d7e: invokestatic java/util/Random.nextInt (I)I
      // 0d81: istore 0
      // 0d82: aload 1
      // 0d83: aload 5
      // 0d85: checkcast org/rusherhack/client/impl/Module_228DA0
      // 0d88: getfield org/rusherhack/client/impl/Module_228DA0.Rusherhack$24 [Ljava/lang/String;
      // 0d8b: iload 0
      // 0d8c: aaload
      // 0d8d: checkcast java/lang/String
      // 0d90: invokestatic java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0d93: pop
      // 0d94: aload 4
      // 0d96: ifnull 10f1
      // 0d99: iload 6
      // 0d9b: bipush 49
      // 0d9d: bipush 1
      // 0d9e: dup
      // 0d9f: pop2
      // 0da0: goto 0daa
      // 0da3: checkcast java/lang/Throwable
      // 0da6: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0da9: athrow
      // 0daa: aload 4
      // 0dac: ifnonnull 0df8
      // 0daf: if_icmpne 0de7
      // 0db2: goto 0dbc
      // 0db5: checkcast java/lang/Throwable
      // 0db8: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0dbb: athrow
      // 0dbc: new java/util/Random
      // 0dbf: dup
      // 0dc0: invokespecial java/util/Random.<init> ()V
      // 0dc3: aload 5
      // 0dc5: checkcast org/rusherhack/client/impl/Module_228DA0
      // 0dc8: getfield org/rusherhack/client/impl/Module_228DA0.CommandImpl2 [Ljava/lang/String;
      // 0dcb: arraylength
      // 0dcc: invokestatic java/util/Random.nextInt (I)I
      // 0dcf: istore 0
      // 0dd0: aload 1
      // 0dd1: aload 5
      // 0dd3: checkcast org/rusherhack/client/impl/Module_228DA0
      // 0dd6: getfield org/rusherhack/client/impl/Module_228DA0.CommandImpl2 [Ljava/lang/String;
      // 0dd9: iload 0
      // 0dda: aaload
      // 0ddb: checkcast java/lang/String
      // 0dde: invokestatic java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0de1: pop
      // 0de2: aload 4
      // 0de4: ifnull 10f1
      // 0de7: iload 6
      // 0de9: bipush 50
      // 0deb: bipush 1
      // 0dec: dup
      // 0ded: pop2
      // 0dee: goto 0df8
      // 0df1: checkcast java/lang/Throwable
      // 0df4: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0df7: athrow
      // 0df8: aload 4
      // 0dfa: ifnonnull 0e46
      // 0dfd: if_icmpne 0e35
      // 0e00: goto 0e0a
      // 0e03: checkcast java/lang/Throwable
      // 0e06: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0e09: athrow
      // 0e0a: new java/util/Random
      // 0e0d: dup
      // 0e0e: invokespecial java/util/Random.<init> ()V
      // 0e11: aload 5
      // 0e13: checkcast org/rusherhack/client/impl/Module_228DA0
      // 0e16: getfield org/rusherhack/client/impl/Module_228DA0.ListHudElementImpl2 [Ljava/lang/String;
      // 0e19: arraylength
      // 0e1a: invokestatic java/util/Random.nextInt (I)I
      // 0e1d: istore 0
      // 0e1e: aload 1
      // 0e1f: aload 5
      // 0e21: checkcast org/rusherhack/client/impl/Module_228DA0
      // 0e24: getfield org/rusherhack/client/impl/Module_228DA0.ListHudElementImpl2 [Ljava/lang/String;
      // 0e27: iload 0
      // 0e28: aaload
      // 0e29: checkcast java/lang/String
      // 0e2c: invokestatic java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0e2f: pop
      // 0e30: aload 4
      // 0e32: ifnull 10f1
      // 0e35: iload 6
      // 0e37: bipush 51
      // 0e39: bipush 1
      // 0e3a: dup
      // 0e3b: pop2
      // 0e3c: goto 0e46
      // 0e3f: checkcast java/lang/Throwable
      // 0e42: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0e45: athrow
      // 0e46: aload 4
      // 0e48: ifnonnull 0e94
      // 0e4b: if_icmpne 0e83
      // 0e4e: goto 0e58
      // 0e51: checkcast java/lang/Throwable
      // 0e54: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0e57: athrow
      // 0e58: new java/util/Random
      // 0e5b: dup
      // 0e5c: invokespecial java/util/Random.<init> ()V
      // 0e5f: aload 5
      // 0e61: checkcast org/rusherhack/client/impl/Module_228DA0
      // 0e64: getfield org/rusherhack/client/impl/Module_228DA0.GlobalsImpl5 [Ljava/lang/String;
      // 0e67: arraylength
      // 0e68: invokestatic java/util/Random.nextInt (I)I
      // 0e6b: istore 0
      // 0e6c: aload 1
      // 0e6d: aload 5
      // 0e6f: checkcast org/rusherhack/client/impl/Module_228DA0
      // 0e72: getfield org/rusherhack/client/impl/Module_228DA0.GlobalsImpl5 [Ljava/lang/String;
      // 0e75: iload 0
      // 0e76: aaload
      // 0e77: checkcast java/lang/String
      // 0e7a: invokestatic java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0e7d: pop
      // 0e7e: aload 4
      // 0e80: ifnull 10f1
      // 0e83: iload 6
      // 0e85: bipush 52
      // 0e87: bipush 1
      // 0e88: dup
      // 0e89: pop2
      // 0e8a: goto 0e94
      // 0e8d: checkcast java/lang/Throwable
      // 0e90: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0e93: athrow
      // 0e94: aload 4
      // 0e96: ifnonnull 0ee2
      // 0e99: if_icmpne 0ed1
      // 0e9c: goto 0ea6
      // 0e9f: checkcast java/lang/Throwable
      // 0ea2: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0ea5: athrow
      // 0ea6: new java/util/Random
      // 0ea9: dup
      // 0eaa: invokespecial java/util/Random.<init> ()V
      // 0ead: aload 5
      // 0eaf: checkcast org/rusherhack/client/impl/Module_228DA0
      // 0eb2: getfield org/rusherhack/client/impl/Module_228DA0.Ε [Ljava/lang/String;
      // 0eb5: arraylength
      // 0eb6: invokestatic java/util/Random.nextInt (I)I
      // 0eb9: istore 0
      // 0eba: aload 1
      // 0ebb: aload 5
      // 0ebd: checkcast org/rusherhack/client/impl/Module_228DA0
      // 0ec0: getfield org/rusherhack/client/impl/Module_228DA0.Ε [Ljava/lang/String;
      // 0ec3: iload 0
      // 0ec4: aaload
      // 0ec5: checkcast java/lang/String
      // 0ec8: invokestatic java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0ecb: pop
      // 0ecc: aload 4
      // 0ece: ifnull 10f1
      // 0ed1: iload 6
      // 0ed3: bipush 53
      // 0ed5: bipush 1
      // 0ed6: dup
      // 0ed7: pop2
      // 0ed8: goto 0ee2
      // 0edb: checkcast java/lang/Throwable
      // 0ede: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0ee1: athrow
      // 0ee2: aload 4
      // 0ee4: ifnonnull 0f30
      // 0ee7: if_icmpne 0f1f
      // 0eea: goto 0ef4
      // 0eed: checkcast java/lang/Throwable
      // 0ef0: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0ef3: athrow
      // 0ef4: new java/util/Random
      // 0ef7: dup
      // 0ef8: invokespecial java/util/Random.<init> ()V
      // 0efb: aload 5
      // 0efd: checkcast org/rusherhack/client/impl/Module_228DA0
      // 0f00: getfield org/rusherhack/client/impl/Module_228DA0.Module_228DA0 [Ljava/lang/String;
      // 0f03: arraylength
      // 0f04: invokestatic java/util/Random.nextInt (I)I
      // 0f07: istore 0
      // 0f08: aload 1
      // 0f09: aload 5
      // 0f0b: checkcast org/rusherhack/client/impl/Module_228DA0
      // 0f0e: getfield org/rusherhack/client/impl/Module_228DA0.Module_228DA0 [Ljava/lang/String;
      // 0f11: iload 0
      // 0f12: aaload
      // 0f13: checkcast java/lang/String
      // 0f16: invokestatic java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0f19: pop
      // 0f1a: aload 4
      // 0f1c: ifnull 10f1
      // 0f1f: iload 6
      // 0f21: bipush 54
      // 0f23: bipush 1
      // 0f24: dup
      // 0f25: pop2
      // 0f26: goto 0f30
      // 0f29: checkcast java/lang/Throwable
      // 0f2c: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0f2f: athrow
      // 0f30: aload 4
      // 0f32: ifnonnull 0f7e
      // 0f35: if_icmpne 0f6d
      // 0f38: goto 0f42
      // 0f3b: checkcast java/lang/Throwable
      // 0f3e: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0f41: athrow
      // 0f42: new java/util/Random
      // 0f45: dup
      // 0f46: invokespecial java/util/Random.<init> ()V
      // 0f49: aload 5
      // 0f4b: checkcast org/rusherhack/client/impl/Module_228DA0
      // 0f4e: getfield org/rusherhack/client/impl/Module_228DA0.Module_A27211 [Ljava/lang/String;
      // 0f51: arraylength
      // 0f52: invokestatic java/util/Random.nextInt (I)I
      // 0f55: istore 0
      // 0f56: aload 1
      // 0f57: aload 5
      // 0f59: checkcast org/rusherhack/client/impl/Module_228DA0
      // 0f5c: getfield org/rusherhack/client/impl/Module_228DA0.Module_A27211 [Ljava/lang/String;
      // 0f5f: iload 0
      // 0f60: aaload
      // 0f61: checkcast java/lang/String
      // 0f64: invokestatic java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0f67: pop
      // 0f68: aload 4
      // 0f6a: ifnull 10f1
      // 0f6d: iload 6
      // 0f6f: bipush 55
      // 0f71: bipush 1
      // 0f72: dup
      // 0f73: pop2
      // 0f74: goto 0f7e
      // 0f77: checkcast java/lang/Throwable
      // 0f7a: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0f7d: athrow
      // 0f7e: aload 4
      // 0f80: ifnonnull 0fcc
      // 0f83: if_icmpne 0fbb
      // 0f86: goto 0f90
      // 0f89: checkcast java/lang/Throwable
      // 0f8c: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0f8f: athrow
      // 0f90: new java/util/Random
      // 0f93: dup
      // 0f94: invokespecial java/util/Random.<init> ()V
      // 0f97: aload 5
      // 0f99: checkcast org/rusherhack/client/impl/Module_228DA0
      // 0f9c: getfield org/rusherhack/client/impl/Module_228DA0.Ž [Ljava/lang/String;
      // 0f9f: arraylength
      // 0fa0: invokestatic java/util/Random.nextInt (I)I
      // 0fa3: istore 0
      // 0fa4: aload 1
      // 0fa5: aload 5
      // 0fa7: checkcast org/rusherhack/client/impl/Module_228DA0
      // 0faa: getfield org/rusherhack/client/impl/Module_228DA0.Ž [Ljava/lang/String;
      // 0fad: iload 0
      // 0fae: aaload
      // 0faf: checkcast java/lang/String
      // 0fb2: invokestatic java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0fb5: pop
      // 0fb6: aload 4
      // 0fb8: ifnull 10f1
      // 0fbb: iload 6
      // 0fbd: bipush 56
      // 0fbf: bipush 1
      // 0fc0: dup
      // 0fc1: pop2
      // 0fc2: goto 0fcc
      // 0fc5: checkcast java/lang/Throwable
      // 0fc8: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0fcb: athrow
      // 0fcc: aload 4
      // 0fce: ifnonnull 101a
      // 0fd1: if_icmpne 1009
      // 0fd4: goto 0fde
      // 0fd7: checkcast java/lang/Throwable
      // 0fda: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0fdd: athrow
      // 0fde: new java/util/Random
      // 0fe1: dup
      // 0fe2: invokespecial java/util/Random.<init> ()V
      // 0fe5: aload 5
      // 0fe7: checkcast org/rusherhack/client/impl/Module_228DA0
      // 0fea: getfield org/rusherhack/client/impl/Module_228DA0.ɀ [Ljava/lang/String;
      // 0fed: arraylength
      // 0fee: invokestatic java/util/Random.nextInt (I)I
      // 0ff1: istore 0
      // 0ff2: aload 1
      // 0ff3: aload 5
      // 0ff5: checkcast org/rusherhack/client/impl/Module_228DA0
      // 0ff8: getfield org/rusherhack/client/impl/Module_228DA0.ɀ [Ljava/lang/String;
      // 0ffb: iload 0
      // 0ffc: aaload
      // 0ffd: checkcast java/lang/String
      // 1000: invokestatic java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 1003: pop
      // 1004: aload 4
      // 1006: ifnull 10f1
      // 1009: iload 6
      // 100b: bipush 57
      // 100d: bipush 1
      // 100e: dup
      // 100f: pop2
      // 1010: goto 101a
      // 1013: checkcast java/lang/Throwable
      // 1016: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1019: athrow
      // 101a: aload 4
      // 101c: ifnonnull 1068
      // 101f: if_icmpne 1057
      // 1022: goto 102c
      // 1025: checkcast java/lang/Throwable
      // 1028: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 102b: athrow
      // 102c: new java/util/Random
      // 102f: dup
      // 1030: invokespecial java/util/Random.<init> ()V
      // 1033: aload 5
      // 1035: checkcast org/rusherhack/client/impl/Module_228DA0
      // 1038: getfield org/rusherhack/client/impl/Module_228DA0.C_0578 [Ljava/lang/String;
      // 103b: arraylength
      // 103c: invokestatic java/util/Random.nextInt (I)I
      // 103f: istore 0
      // 1040: aload 1
      // 1041: aload 5
      // 1043: checkcast org/rusherhack/client/impl/Module_228DA0
      // 1046: getfield org/rusherhack/client/impl/Module_228DA0.C_0578 [Ljava/lang/String;
      // 1049: iload 0
      // 104a: aaload
      // 104b: checkcast java/lang/String
      // 104e: invokestatic java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 1051: pop
      // 1052: aload 4
      // 1054: ifnull 10f1
      // 1057: iload 6
      // 1059: bipush 32
      // 105b: bipush 1
      // 105c: dup
      // 105d: pop2
      // 105e: goto 1068
      // 1061: checkcast java/lang/Throwable
      // 1064: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1067: athrow
      // 1068: aload 4
      // 106a: ifnonnull 10c5
      // 106d: if_icmpne 10a5
      // 1070: goto 107a
      // 1073: checkcast java/lang/Throwable
      // 1076: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1079: athrow
      // 107a: new java/util/Random
      // 107d: dup
      // 107e: invokespecial java/util/Random.<init> ()V
      // 1081: aload 5
      // 1083: checkcast org/rusherhack/client/impl/Module_228DA0
      // 1086: getfield org/rusherhack/client/impl/Module_228DA0.Ԛ [Ljava/lang/String;
      // 1089: arraylength
      // 108a: invokestatic java/util/Random.nextInt (I)I
      // 108d: istore 0
      // 108e: aload 1
      // 108f: aload 5
      // 1091: checkcast org/rusherhack/client/impl/Module_228DA0
      // 1094: getfield org/rusherhack/client/impl/Module_228DA0.Ԛ [Ljava/lang/String;
      // 1097: iload 0
      // 1098: aaload
      // 1099: checkcast java/lang/String
      // 109c: invokestatic java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 109f: pop
      // 10a0: aload 4
      // 10a2: ifnull 10f1
      // 10a5: iload 6
      // 10a7: aload 4
      // 10a9: ifnonnull 10f6
      // 10ac: goto 10b6
      // 10af: checkcast java/lang/Throwable
      // 10b2: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 10b5: athrow
      // 10b6: bipush 33
      // 10b8: bipush 1
      // 10b9: dup
      // 10ba: pop2
      // 10bb: goto 10c5
      // 10be: checkcast java/lang/Throwable
      // 10c1: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 10c4: athrow
      // 10c5: if_icmpne 10f1
      // 10c8: new java/util/Random
      // 10cb: dup
      // 10cc: invokespecial java/util/Random.<init> ()V
      // 10cf: aload 5
      // 10d1: checkcast org/rusherhack/client/impl/Module_228DA0
      // 10d4: getfield org/rusherhack/client/impl/Module_228DA0.C [Ljava/lang/String;
      // 10d7: arraylength
      // 10d8: invokestatic java/util/Random.nextInt (I)I
      // 10db: istore 0
      // 10dc: aload 1
      // 10dd: aload 5
      // 10df: checkcast org/rusherhack/client/impl/Module_228DA0
      // 10e2: getfield org/rusherhack/client/impl/Module_228DA0.C [Ljava/lang/String;
      // 10e5: iload 0
      // 10e6: aaload
      // 10e7: checkcast java/lang/String
      // 10ea: invokestatic java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 10ed: pop
      // 10ee: goto 10f1
      // 10f1: iinc 7 1
      // 10f4: iload 7
      // 10f6: goto 00b6
      // 10f9: aload 1
      // 10fa: invokestatic java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 10fd: goto 1a5b
      // 1100: new java/lang/StringBuilder
      // 1103: dup
      // 1104: invokespecial java/lang/StringBuilder.<init> ()V
      // 1107: astore 1
      // 1108: aload 8
      // 110a: invokestatic java/lang/String.toCharArray ()[C
      // 110d: dup
      // 110e: astore 7
      // 1110: arraylength
      // 1111: istore 6
      // 1113: bipush 5
      // 1114: bipush 3
      // 1115: ishr
      // 1116: bipush 1
      // 1117: dup
      // 1118: pop2
      // 1119: dup
      // 111a: istore 0
      // 111b: iload 6
      // 111d: if_icmpge 11c5
      // 1120: aload 7
      // 1122: iload 0
      // 1123: caload
      // 1124: dup
      // 1125: istore 9
      // 1127: bipush 33
      // 1129: bipush 1
      // 112a: dup
      // 112b: pop2
      // 112c: aload 4
      // 112e: ifnonnull 115f
      // 1131: if_icmplt 11ad
      // 1134: goto 113e
      // 1137: checkcast java/lang/Throwable
      // 113a: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 113d: athrow
      // 113e: iload 9
      // 1140: aload 4
      // 1142: ifnonnull 1180
      // 1145: goto 114f
      // 1148: checkcast java/lang/Throwable
      // 114b: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 114e: athrow
      // 114f: sipush 128
      // 1152: bipush 1
      // 1153: dup
      // 1154: pop2
      // 1155: goto 115f
      // 1158: checkcast java/lang/Throwable
      // 115b: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 115e: athrow
      // 115f: if_icmpgt 11ad
      // 1162: ldc_w "Rl\u00018!\u0018\u0006"
      // 1165: checkcast java/lang/String
      // 1168: invokestatic org/rusherhack/client/api/ui/window/WindowContentHandlerBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // 116b: iload 9
      // 116d: invokestatic java/lang/Character.toString (C)Ljava/lang/String;
      // 1170: checkcast java/lang/CharSequence
      // 1173: invokestatic java/lang/String.contains (Ljava/lang/CharSequence;)Z
      // 1176: goto 1180
      // 1179: checkcast java/lang/Throwable
      // 117c: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 117f: athrow
      // 1180: ifne 11ad
      // 1183: new java/lang/String
      // 1186: aload 1
      // 1187: dup_x1
      // 1188: dup
      // 1189: pop2
      // 118a: dup
      // 118b: iload 9
      // 118d: ldc_w 65248
      // 1190: iadd
      // 1191: invokestatic java/lang/Character.toChars (I)[C
      // 1194: invokespecial java/lang/String.<init> ([C)V
      // 1197: checkcast java/lang/String
      // 119a: invokestatic java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 119d: pop
      // 119e: aload 4
      // 11a0: ifnull 11be
      // 11a3: goto 11ad
      // 11a6: checkcast java/lang/Throwable
      // 11a9: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 11ac: athrow
      // 11ad: aload 1
      // 11ae: iload 9
      // 11b0: invokestatic java/lang/StringBuilder.append (C)Ljava/lang/StringBuilder;
      // 11b3: pop
      // 11b4: goto 11be
      // 11b7: checkcast java/lang/Throwable
      // 11ba: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 11bd: athrow
      // 11be: iinc 0 1
      // 11c1: iload 0
      // 11c2: goto 111b
      // 11c5: aload 1
      // 11c6: invokestatic java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 11c9: goto 1a5b
      // 11cc: aload 8
      // 11ce: bipush 0
      // 11cf: ifne 196f
      // 11d2: dup
      // 11d3: astore 1
      // 11d4: invokestatic java/lang/String.toCharArray ()[C
      // 11d7: astore 7
      // 11d9: bipush 2
      // 11da: bipush 5
      // 11db: iand
      // 11dc: bipush 1
      // 11dd: dup
      // 11de: pop2
      // 11df: dup
      // 11e0: istore 6
      // 11e2: aload 1
      // 11e3: invokestatic java/lang/String.length ()I
      // 11e6: if_icmpge 1231
      // 11e9: aload 7
      // 11eb: iload 6
      // 11ed: dup_x1
      // 11ee: caload
      // 11ef: invokestatic java/lang/Character.isUpperCase (C)Z
      // 11f2: aload 7
      // 11f4: dup_x2
      // 11f5: swap
      // 11f6: aload 4
      // 11f8: ifnonnull 1224
      // 11fb: goto 1205
      // 11fe: checkcast java/lang/Throwable
      // 1201: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1204: athrow
      // 1205: ifeq 1222
      // 1208: goto 1212
      // 120b: checkcast java/lang/Throwable
      // 120e: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1211: athrow
      // 1212: iload 6
      // 1214: caload
      // 1215: invokestatic java/lang/Character.toLowerCase (C)C
      // 1218: goto 1228
      // 121b: checkcast java/lang/Throwable
      // 121e: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1221: athrow
      // 1222: iload 6
      // 1224: caload
      // 1225: invokestatic java/lang/Character.toUpperCase (C)C
      // 1228: castore
      // 1229: iinc 6 2
      // 122c: iload 6
      // 122e: goto 11e2
      // 1231: new java/lang/String
      // 1234: dup
      // 1235: aload 7
      // 1237: invokespecial java/lang/String.<init> ([C)V
      // 123a: goto 1a5b
      // 123d: aload 8
      // 123f: ldc_w "I"
      // 1242: checkcast java/lang/String
      // 1245: invokestatic org/rusherhack/core/utils/MathUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // 1248: ldc "J"
      // 124a: checkcast java/lang/String
      // 124d: invokestatic org/rusherhack/client/api/ui/window/WindowContentHandlerBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // 1250: astore 14
      // 1252: checkcast java/lang/CharSequence
      // 1255: aload 14
      // 1257: checkcast java/lang/CharSequence
      // 125a: invokestatic java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 125d: ldc "J"
      // 125f: checkcast java/lang/String
      // 1262: invokestatic org/rusherhack/core/utils/MathUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // 1265: ldc_w "K"
      // 1268: checkcast java/lang/String
      // 126b: invokestatic org/rusherhack/client/api/ui/window/WindowContentHandlerBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // 126e: astore 15
      // 1270: checkcast java/lang/CharSequence
      // 1273: aload 15
      // 1275: checkcast java/lang/CharSequence
      // 1278: invokestatic java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 127b: ldc_w "G"
      // 127e: checkcast java/lang/String
      // 1281: invokestatic org/rusherhack/core/utils/MathUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // 1284: ldc_w "N"
      // 1287: checkcast java/lang/String
      // 128a: invokestatic org/rusherhack/client/api/ui/window/WindowContentHandlerBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // 128d: astore 16
      // 128f: checkcast java/lang/CharSequence
      // 1292: aload 16
      // 1294: checkcast java/lang/CharSequence
      // 1297: invokestatic java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 129a: ldc_w "C"
      // 129d: checkcast java/lang/String
      // 12a0: invokestatic org/rusherhack/core/utils/MathUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // 12a3: ldc_w "I"
      // 12a6: checkcast java/lang/String
      // 12a9: invokestatic org/rusherhack/client/api/ui/window/WindowContentHandlerBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // 12ac: astore 17
      // 12ae: checkcast java/lang/CharSequence
      // 12b1: aload 17
      // 12b3: checkcast java/lang/CharSequence
      // 12b6: invokestatic java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 12b9: ldc_w "O"
      // 12bc: checkcast java/lang/String
      // 12bf: invokestatic org/rusherhack/core/utils/MathUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // 12c2: ldc_w "["
      // 12c5: checkcast java/lang/String
      // 12c8: invokestatic org/rusherhack/client/api/ui/window/WindowContentHandlerBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // 12cb: astore 18
      // 12cd: checkcast java/lang/CharSequence
      // 12d0: aload 18
      // 12d2: checkcast java/lang/CharSequence
      // 12d5: invokestatic java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 12d8: ldc_w "U"
      // 12db: checkcast java/lang/String
      // 12de: invokestatic org/rusherhack/core/utils/MathUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // 12e1: ldc_w "^"
      // 12e4: checkcast java/lang/String
      // 12e7: invokestatic org/rusherhack/client/api/ui/window/WindowContentHandlerBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // 12ea: astore 19
      // 12ec: checkcast java/lang/CharSequence
      // 12ef: aload 19
      // 12f1: checkcast java/lang/CharSequence
      // 12f4: invokestatic java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 12f7: goto 1a5b
      // 12fa: new java/lang/StringBuilder
      // 12fd: dup
      // 12fe: aload 8
      // 1300: invokespecial java/lang/StringBuilder.<init> (Ljava/lang/String;)V
      // 1303: invokestatic java/lang/StringBuilder.reverse ()Ljava/lang/StringBuilder;
      // 1306: invokestatic java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 1309: goto 1a5b
      // 130c: aload 8
      // 130e: ldc_w "G"
      // 1311: checkcast java/lang/String
      // 1314: invokestatic org/rusherhack/core/utils/MathUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // 1317: ldc_w "⡻"
      // 131a: checkcast java/lang/String
      // 131d: invokestatic org/rusherhack/client/api/ui/window/WindowContentHandlerBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // 1320: astore 20
      // 1322: checkcast java/lang/CharSequence
      // 1325: aload 20
      // 1327: checkcast java/lang/CharSequence
      // 132a: invokestatic java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 132d: ldc_w "D"
      // 1330: checkcast java/lang/String
      // 1333: invokestatic org/rusherhack/core/utils/MathUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // 1336: ldc_w "⡹"
      // 1339: checkcast java/lang/String
      // 133c: invokestatic org/rusherhack/client/api/ui/window/WindowContentHandlerBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // 133f: astore 21
      // 1341: checkcast java/lang/CharSequence
      // 1344: aload 21
      // 1346: checkcast java/lang/CharSequence
      // 1349: invokestatic java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 134c: ldc_w "E"
      // 134f: checkcast java/lang/String
      // 1352: invokestatic org/rusherhack/core/utils/MathUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // 1355: ldc_w "⡳"
      // 1358: checkcast java/lang/String
      // 135b: invokestatic org/rusherhack/client/api/ui/window/WindowContentHandlerBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // 135e: astore 22
      // 1360: checkcast java/lang/CharSequence
      // 1363: aload 22
      // 1365: checkcast java/lang/CharSequence
      // 1368: invokestatic java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 136b: ldc_w "B"
      // 136e: checkcast java/lang/String
      // 1371: invokestatic org/rusherhack/core/utils/MathUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // 1374: ldc_w "⡣"
      // 1377: checkcast java/lang/String
      // 137a: invokestatic org/rusherhack/client/api/ui/window/WindowContentHandlerBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // 137d: astore 23
      // 137f: checkcast java/lang/CharSequence
      // 1382: aload 23
      // 1384: checkcast java/lang/CharSequence
      // 1387: invokestatic java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 138a: ldc_w "C"
      // 138d: checkcast java/lang/String
      // 1390: invokestatic org/rusherhack/core/utils/MathUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // 1393: ldc_w "⡫"
      // 1396: checkcast java/lang/String
      // 1399: invokestatic org/rusherhack/client/api/ui/window/WindowContentHandlerBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // 139c: astore 24
      // 139e: checkcast java/lang/CharSequence
      // 13a1: aload 24
      // 13a3: checkcast java/lang/CharSequence
      // 13a6: invokestatic java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 13a9: ldc_w "@"
      // 13ac: checkcast java/lang/String
      // 13af: invokestatic org/rusherhack/core/utils/MathUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // 13b2: ldc_w "⡱"
      // 13b5: checkcast java/lang/String
      // 13b8: invokestatic org/rusherhack/client/api/ui/window/WindowContentHandlerBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // 13bb: astore 25
      // 13bd: checkcast java/lang/CharSequence
      // 13c0: aload 25
      // 13c2: checkcast java/lang/CharSequence
      // 13c5: invokestatic java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 13c8: ldc_w "A"
      // 13cb: checkcast java/lang/String
      // 13ce: invokestatic org/rusherhack/core/utils/MathUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // 13d1: ldc_w "⡡"
      // 13d4: checkcast java/lang/String
      // 13d7: invokestatic org/rusherhack/client/api/ui/window/WindowContentHandlerBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // 13da: astore 26
      // 13dc: checkcast java/lang/CharSequence
      // 13df: aload 26
      // 13e1: checkcast java/lang/CharSequence
      // 13e4: invokestatic java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 13e7: ldc_w "N"
      // 13ea: checkcast java/lang/String
      // 13ed: invokestatic org/rusherhack/core/utils/MathUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // 13f0: ldc_w "⡩"
      // 13f3: checkcast java/lang/String
      // 13f6: invokestatic org/rusherhack/client/api/ui/window/WindowContentHandlerBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // 13f9: astore 27
      // 13fb: checkcast java/lang/CharSequence
      // 13fe: aload 27
      // 1400: checkcast java/lang/CharSequence
      // 1403: invokestatic java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 1406: ldc_w "O"
      // 1409: checkcast java/lang/String
      // 140c: invokestatic org/rusherhack/core/utils/MathUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // 140f: ldc_w "⡰"
      // 1412: checkcast java/lang/String
      // 1415: invokestatic org/rusherhack/client/api/ui/window/WindowContentHandlerBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // 1418: astore 28
      // 141a: checkcast java/lang/CharSequence
      // 141d: aload 28
      // 141f: checkcast java/lang/CharSequence
      // 1422: invokestatic java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 1425: ldc_w "L"
      // 1428: checkcast java/lang/String
      // 142b: invokestatic org/rusherhack/core/utils/MathUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // 142e: ldc_w "⡠"
      // 1431: checkcast java/lang/String
      // 1434: invokestatic org/rusherhack/client/api/ui/window/WindowContentHandlerBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // 1437: astore 29
      // 1439: checkcast java/lang/CharSequence
      // 143c: aload 29
      // 143e: checkcast java/lang/CharSequence
      // 1441: invokestatic java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 1444: ldc_w "M"
      // 1447: checkcast java/lang/String
      // 144a: invokestatic org/rusherhack/core/utils/MathUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // 144d: ldc_w "⡿"
      // 1450: checkcast java/lang/String
      // 1453: invokestatic org/rusherhack/client/api/ui/window/WindowContentHandlerBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // 1456: astore 30
      // 1458: checkcast java/lang/CharSequence
      // 145b: aload 30
      // 145d: checkcast java/lang/CharSequence
      // 1460: invokestatic java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 1463: ldc "J"
      // 1465: checkcast java/lang/String
      // 1468: invokestatic org/rusherhack/core/utils/MathUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // 146b: ldc_w "⡽"
      // 146e: checkcast java/lang/String
      // 1471: invokestatic org/rusherhack/client/api/ui/window/WindowContentHandlerBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // 1474: astore 31
      // 1476: checkcast java/lang/CharSequence
      // 1479: aload 31
      // 147b: checkcast java/lang/CharSequence
      // 147e: invokestatic java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 1481: ldc_w "K"
      // 1484: checkcast java/lang/String
      // 1487: invokestatic org/rusherhack/core/utils/MathUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // 148a: ldc_w "⡷"
      // 148d: checkcast java/lang/String
      // 1490: invokestatic org/rusherhack/client/api/ui/window/WindowContentHandlerBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // 1493: astore 32
      // 1495: checkcast java/lang/CharSequence
      // 1498: aload 32
      // 149a: checkcast java/lang/CharSequence
      // 149d: invokestatic java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 14a0: ldc_w "H"
      // 14a3: checkcast java/lang/String
      // 14a6: invokestatic org/rusherhack/core/utils/MathUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // 14a9: ldc_w "⡧"
      // 14ac: checkcast java/lang/String
      // 14af: invokestatic org/rusherhack/client/api/ui/window/WindowContentHandlerBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // 14b2: astore 33
      // 14b4: checkcast java/lang/CharSequence
      // 14b7: aload 33
      // 14b9: checkcast java/lang/CharSequence
      // 14bc: invokestatic java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 14bf: ldc_w "I"
      // 14c2: checkcast java/lang/String
      // 14c5: invokestatic org/rusherhack/core/utils/MathUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // 14c8: ldc_w "⡯"
      // 14cb: checkcast java/lang/String
      // 14ce: invokestatic org/rusherhack/client/api/ui/window/WindowContentHandlerBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // 14d1: astore 34
      // 14d3: checkcast java/lang/CharSequence
      // 14d6: aload 34
      // 14d8: checkcast java/lang/CharSequence
      // 14db: invokestatic java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 14de: ldc_w "V"
      // 14e1: checkcast java/lang/String
      // 14e4: invokestatic org/rusherhack/core/utils/MathUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // 14e7: ldc_w "⡵"
      // 14ea: checkcast java/lang/String
      // 14ed: invokestatic org/rusherhack/client/api/ui/window/WindowContentHandlerBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // 14f0: astore 35
      // 14f2: checkcast java/lang/CharSequence
      // 14f5: aload 35
      // 14f7: checkcast java/lang/CharSequence
      // 14fa: invokestatic java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 14fd: ldc_w "W"
      // 1500: checkcast java/lang/String
      // 1503: invokestatic org/rusherhack/core/utils/MathUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // 1506: ldc_w "⡥"
      // 1509: checkcast java/lang/String
      // 150c: invokestatic org/rusherhack/client/api/ui/window/WindowContentHandlerBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // 150f: astore 36
      // 1511: checkcast java/lang/CharSequence
      // 1514: aload 36
      // 1516: checkcast java/lang/CharSequence
      // 1519: invokestatic java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 151c: ldc_w "T"
      // 151f: checkcast java/lang/String
      // 1522: invokestatic org/rusherhack/core/utils/MathUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // 1525: ldc_w "⡭"
      // 1528: checkcast java/lang/String
      // 152b: invokestatic org/rusherhack/client/api/ui/window/WindowContentHandlerBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // 152e: astore 37
      // 1530: checkcast java/lang/CharSequence
      // 1533: aload 37
      // 1535: checkcast java/lang/CharSequence
      // 1538: invokestatic java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 153b: ldc_w "U"
      // 153e: checkcast java/lang/String
      // 1541: invokestatic org/rusherhack/core/utils/MathUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // 1544: ldc_w "⡴"
      // 1547: checkcast java/lang/String
      // 154a: invokestatic org/rusherhack/client/api/ui/window/WindowContentHandlerBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // 154d: astore 38
      // 154f: checkcast java/lang/CharSequence
      // 1552: aload 38
      // 1554: checkcast java/lang/CharSequence
      // 1557: invokestatic java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 155a: ldc_w "R"
      // 155d: checkcast java/lang/String
      // 1560: invokestatic org/rusherhack/core/utils/MathUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // 1563: ldc_w "⡤"
      // 1566: checkcast java/lang/String
      // 1569: invokestatic org/rusherhack/client/api/ui/window/WindowContentHandlerBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // 156c: astore 39
      // 156e: checkcast java/lang/CharSequence
      // 1571: aload 39
      // 1573: checkcast java/lang/CharSequence
      // 1576: invokestatic java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 1579: ldc_w "S"
      // 157c: checkcast java/lang/String
      // 157f: invokestatic org/rusherhack/core/utils/MathUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // 1582: ldc_w "⡟"
      // 1585: checkcast java/lang/String
      // 1588: invokestatic org/rusherhack/client/api/ui/window/WindowContentHandlerBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // 158b: astore 40
      // 158d: checkcast java/lang/CharSequence
      // 1590: aload 40
      // 1592: checkcast java/lang/CharSequence
      // 1595: invokestatic java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 1598: ldc_w "P"
      // 159b: checkcast java/lang/String
      // 159e: invokestatic org/rusherhack/core/utils/MathUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // 15a1: ldc_w "⡝"
      // 15a4: checkcast java/lang/String
      // 15a7: invokestatic org/rusherhack/client/api/ui/window/WindowContentHandlerBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // 15aa: astore 41
      // 15ac: checkcast java/lang/CharSequence
      // 15af: aload 41
      // 15b1: checkcast java/lang/CharSequence
      // 15b4: invokestatic java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 15b7: ldc_w "Q"
      // 15ba: checkcast java/lang/String
      // 15bd: invokestatic org/rusherhack/core/utils/MathUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // 15c0: ldc_w "⡀"
      // 15c3: checkcast java/lang/String
      // 15c6: invokestatic org/rusherhack/client/api/ui/window/WindowContentHandlerBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // 15c9: astore 42
      // 15cb: checkcast java/lang/CharSequence
      // 15ce: aload 42
      // 15d0: checkcast java/lang/CharSequence
      // 15d3: invokestatic java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 15d6: ldc_w "^"
      // 15d9: checkcast java/lang/String
      // 15dc: invokestatic org/rusherhack/core/utils/MathUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // 15df: ldc_w "⡗"
      // 15e2: checkcast java/lang/String
      // 15e5: invokestatic org/rusherhack/client/api/ui/window/WindowContentHandlerBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // 15e8: astore 43
      // 15ea: checkcast java/lang/CharSequence
      // 15ed: aload 43
      // 15ef: checkcast java/lang/CharSequence
      // 15f2: invokestatic java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 15f5: ldc_w "_"
      // 15f8: checkcast java/lang/String
      // 15fb: invokestatic org/rusherhack/core/utils/MathUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // 15fe: ldc_w "⡇"
      // 1601: checkcast java/lang/String
      // 1604: invokestatic org/rusherhack/client/api/ui/window/WindowContentHandlerBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // 1607: astore 44
      // 1609: checkcast java/lang/CharSequence
      // 160c: aload 44
      // 160e: checkcast java/lang/CharSequence
      // 1611: invokestatic java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 1614: ldc_w "\\"
      // 1617: checkcast java/lang/String
      // 161a: invokestatic org/rusherhack/core/utils/MathUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // 161d: ldc_w "⡏"
      // 1620: checkcast java/lang/String
      // 1623: invokestatic org/rusherhack/client/api/ui/window/WindowContentHandlerBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // 1626: astore 45
      // 1628: checkcast java/lang/CharSequence
      // 162b: aload 45
      // 162d: checkcast java/lang/CharSequence
      // 1630: invokestatic java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 1633: goto 1a5b
      // 1636: aload 8
      // 1638: ldc_w "G"
      // 163b: checkcast java/lang/String
      // 163e: invokestatic org/rusherhack/core/utils/MathUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // 1641: ldc_w "kW"
      // 1644: checkcast java/lang/String
      // 1647: invokestatic org/rusherhack/client/api/ui/window/WindowContentHandlerBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // 164a: astore 46
      // 164c: checkcast java/lang/CharSequence
      // 164f: aload 46
      // 1651: checkcast java/lang/CharSequence
      // 1654: invokestatic java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 1657: ldc_w "D"
      // 165a: checkcast java/lang/String
      // 165d: invokestatic org/rusherhack/core/utils/MathUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // 1660: ldc_w "hTkT"
      // 1663: checkcast java/lang/String
      // 1666: invokestatic org/rusherhack/client/api/ui/window/WindowContentHandlerBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // 1669: astore 47
      // 166b: checkcast java/lang/CharSequence
      // 166e: aload 47
      // 1670: checkcast java/lang/CharSequence
      // 1673: invokestatic java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 1676: ldc_w "E"
      // 1679: checkcast java/lang/String
      // 167c: invokestatic org/rusherhack/core/utils/MathUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // 167f: ldc_w "hThT"
      // 1682: checkcast java/lang/String
      // 1685: invokestatic org/rusherhack/client/api/ui/window/WindowContentHandlerBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // 1688: astore 48
      // 168a: checkcast java/lang/CharSequence
      // 168d: aload 48
      // 168f: checkcast java/lang/CharSequence
      // 1692: invokestatic java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 1695: ldc_w "B"
      // 1698: checkcast java/lang/String
      // 169b: invokestatic org/rusherhack/core/utils/MathUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // 169e: ldc_w "WkT"
      // 16a1: checkcast java/lang/String
      // 16a4: invokestatic org/rusherhack/client/api/ui/window/WindowContentHandlerBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // 16a7: astore 49
      // 16a9: checkcast java/lang/CharSequence
      // 16ac: aload 49
      // 16ae: checkcast java/lang/CharSequence
      // 16b1: invokestatic java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 16b4: ldc_w "C"
      // 16b7: checkcast java/lang/String
      // 16ba: invokestatic org/rusherhack/core/utils/MathUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // 16bd: ldc_w "T"
      // 16c0: checkcast java/lang/String
      // 16c3: invokestatic org/rusherhack/client/api/ui/window/WindowContentHandlerBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // 16c6: astore 50
      // 16c8: checkcast java/lang/CharSequence
      // 16cb: aload 50
      // 16cd: checkcast java/lang/CharSequence
      // 16d0: invokestatic java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 16d3: ldc_w "B"
      // 16d6: checkcast java/lang/String
      // 16d9: invokestatic org/rusherhack/core/utils/MathUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // 16dc: ldc_w "WkT"
      // 16df: checkcast java/lang/String
      // 16e2: invokestatic org/rusherhack/client/api/ui/window/WindowContentHandlerBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // 16e5: astore 51
      // 16e7: checkcast java/lang/CharSequence
      // 16ea: aload 51
      // 16ec: checkcast java/lang/CharSequence
      // 16ef: invokestatic java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 16f2: ldc_w "A"
      // 16f5: checkcast java/lang/String
      // 16f8: invokestatic org/rusherhack/core/utils/MathUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // 16fb: ldc_w "WhT"
      // 16fe: checkcast java/lang/String
      // 1701: invokestatic org/rusherhack/client/api/ui/window/WindowContentHandlerBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // 1704: astore 52
      // 1706: checkcast java/lang/CharSequence
      // 1709: aload 52
      // 170b: checkcast java/lang/CharSequence
      // 170e: invokestatic java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 1711: ldc_w "N"
      // 1714: checkcast java/lang/String
      // 1717: invokestatic org/rusherhack/core/utils/MathUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // 171a: ldc_w "kTkT"
      // 171d: checkcast java/lang/String
      // 1720: invokestatic org/rusherhack/client/api/ui/window/WindowContentHandlerBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // 1723: astore 53
      // 1725: checkcast java/lang/CharSequence
      // 1728: aload 53
      // 172a: checkcast java/lang/CharSequence
      // 172d: invokestatic java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 1730: ldc_w "O"
      // 1733: checkcast java/lang/String
      // 1736: invokestatic org/rusherhack/core/utils/MathUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // 1739: ldc_w "kT"
      // 173c: checkcast java/lang/String
      // 173f: invokestatic org/rusherhack/client/api/ui/window/WindowContentHandlerBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // 1742: astore 54
      // 1744: checkcast java/lang/CharSequence
      // 1747: aload 54
      // 1749: checkcast java/lang/CharSequence
      // 174c: invokestatic java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 174f: ldc_w "L"
      // 1752: checkcast java/lang/String
      // 1755: invokestatic org/rusherhack/core/utils/MathUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // 1758: ldc_w "kWhW"
      // 175b: checkcast java/lang/String
      // 175e: invokestatic org/rusherhack/client/api/ui/window/WindowContentHandlerBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // 1761: astore 55
      // 1763: checkcast java/lang/CharSequence
      // 1766: aload 55
      // 1768: checkcast java/lang/CharSequence
      // 176b: invokestatic java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 176e: ldc_w "M"
      // 1771: checkcast java/lang/String
      // 1774: invokestatic org/rusherhack/core/utils/MathUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // 1777: ldc_w "WkW"
      // 177a: checkcast java/lang/String
      // 177d: invokestatic org/rusherhack/client/api/ui/window/WindowContentHandlerBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // 1780: astore 56
      // 1782: checkcast java/lang/CharSequence
      // 1785: aload 56
      // 1787: checkcast java/lang/CharSequence
      // 178a: invokestatic java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 178d: ldc "J"
      // 178f: checkcast java/lang/String
      // 1792: invokestatic org/rusherhack/core/utils/MathUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // 1795: ldc_w "kWkT"
      // 1798: checkcast java/lang/String
      // 179b: invokestatic org/rusherhack/client/api/ui/window/WindowContentHandlerBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // 179e: astore 57
      // 17a0: checkcast java/lang/CharSequence
      // 17a3: aload 57
      // 17a5: checkcast java/lang/CharSequence
      // 17a8: invokestatic java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 17ab: ldc_w "K"
      // 17ae: checkcast java/lang/String
      // 17b1: invokestatic org/rusherhack/core/utils/MathUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // 17b4: ldc_w "hW"
      // 17b7: checkcast java/lang/String
      // 17ba: invokestatic org/rusherhack/client/api/ui/window/WindowContentHandlerBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // 17bd: astore 58
      // 17bf: checkcast java/lang/CharSequence
      // 17c2: aload 58
      // 17c4: checkcast java/lang/CharSequence
      // 17c7: invokestatic java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 17ca: ldc_w "H"
      // 17cd: checkcast java/lang/String
      // 17d0: invokestatic org/rusherhack/core/utils/MathUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // 17d3: ldc_w "hT"
      // 17d6: checkcast java/lang/String
      // 17d9: invokestatic org/rusherhack/client/api/ui/window/WindowContentHandlerBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // 17dc: astore 59
      // 17de: checkcast java/lang/CharSequence
      // 17e1: aload 59
      // 17e3: checkcast java/lang/CharSequence
      // 17e6: invokestatic java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 17e9: ldc_w "I"
      // 17ec: checkcast java/lang/String
      // 17ef: invokestatic org/rusherhack/core/utils/MathUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // 17f2: ldc_w "WhW"
      // 17f5: checkcast java/lang/String
      // 17f8: invokestatic org/rusherhack/client/api/ui/window/WindowContentHandlerBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // 17fb: astore 60
      // 17fd: checkcast java/lang/CharSequence
      // 1800: aload 60
      // 1802: checkcast java/lang/CharSequence
      // 1805: invokestatic java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 1808: ldc_w "V"
      // 180b: checkcast java/lang/String
      // 180e: invokestatic org/rusherhack/core/utils/MathUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // 1811: ldc_w "kWhT"
      // 1814: checkcast java/lang/String
      // 1817: invokestatic org/rusherhack/client/api/ui/window/WindowContentHandlerBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // 181a: astore 61
      // 181c: checkcast java/lang/CharSequence
      // 181f: aload 61
      // 1821: checkcast java/lang/CharSequence
      // 1824: invokestatic java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 1827: ldc_w "W"
      // 182a: checkcast java/lang/String
      // 182d: invokestatic org/rusherhack/core/utils/MathUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // 1830: ldc_w "hWkW"
      // 1833: checkcast java/lang/String
      // 1836: invokestatic org/rusherhack/client/api/ui/window/WindowContentHandlerBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // 1839: astore 62
      // 183b: checkcast java/lang/CharSequence
      // 183e: aload 62
      // 1840: checkcast java/lang/CharSequence
      // 1843: invokestatic java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 1846: ldc_w "T"
      // 1849: checkcast java/lang/String
      // 184c: invokestatic org/rusherhack/core/utils/MathUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // 184f: ldc_w "ThT"
      // 1852: checkcast java/lang/String
      // 1855: invokestatic org/rusherhack/client/api/ui/window/WindowContentHandlerBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // 1858: astore 63
      // 185a: checkcast java/lang/CharSequence
      // 185d: aload 63
      // 185f: checkcast java/lang/CharSequence
      // 1862: invokestatic java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 1865: ldc_w "U"
      // 1868: checkcast java/lang/String
      // 186b: invokestatic org/rusherhack/core/utils/MathUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // 186e: ldc_w "TkT"
      // 1871: checkcast java/lang/String
      // 1874: invokestatic org/rusherhack/client/api/ui/window/WindowContentHandlerBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // 1877: astore 64
      // 1879: checkcast java/lang/CharSequence
      // 187c: aload 64
      // 187e: checkcast java/lang/CharSequence
      // 1881: invokestatic java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 1884: ldc_w "R"
      // 1887: checkcast java/lang/String
      // 188a: invokestatic org/rusherhack/core/utils/MathUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // 188d: ldc_w "W"
      // 1890: checkcast java/lang/String
      // 1893: invokestatic org/rusherhack/client/api/ui/window/WindowContentHandlerBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // 1896: astore 65
      // 1898: checkcast java/lang/CharSequence
      // 189b: aload 65
      // 189d: checkcast java/lang/CharSequence
      // 18a0: invokestatic java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 18a3: ldc_w "S"
      // 18a6: checkcast java/lang/String
      // 18a9: invokestatic org/rusherhack/core/utils/MathUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // 18ac: ldc_w "TkW"
      // 18af: checkcast java/lang/String
      // 18b2: invokestatic org/rusherhack/client/api/ui/window/WindowContentHandlerBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // 18b5: astore 66
      // 18b7: checkcast java/lang/CharSequence
      // 18ba: aload 66
      // 18bc: checkcast java/lang/CharSequence
      // 18bf: invokestatic java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 18c2: ldc_w "P"
      // 18c5: checkcast java/lang/String
      // 18c8: invokestatic org/rusherhack/core/utils/MathUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // 18cb: ldc_w "kTkW"
      // 18ce: checkcast java/lang/String
      // 18d1: invokestatic org/rusherhack/client/api/ui/window/WindowContentHandlerBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // 18d4: astore 67
      // 18d6: checkcast java/lang/CharSequence
      // 18d9: aload 67
      // 18db: checkcast java/lang/CharSequence
      // 18de: invokestatic java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 18e1: ldc_w "Q"
      // 18e4: checkcast java/lang/String
      // 18e7: invokestatic org/rusherhack/core/utils/MathUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // 18ea: ldc_w "ThW"
      // 18ed: checkcast java/lang/String
      // 18f0: invokestatic org/rusherhack/client/api/ui/window/WindowContentHandlerBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // 18f3: astore 68
      // 18f5: checkcast java/lang/CharSequence
      // 18f8: aload 68
      // 18fa: checkcast java/lang/CharSequence
      // 18fd: invokestatic java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 1900: ldc_w "^"
      // 1903: checkcast java/lang/String
      // 1906: invokestatic org/rusherhack/core/utils/MathUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // 1909: ldc_w "hTkW"
      // 190c: checkcast java/lang/String
      // 190f: invokestatic org/rusherhack/client/api/ui/window/WindowContentHandlerBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // 1912: astore 69
      // 1914: checkcast java/lang/CharSequence
      // 1917: aload 69
      // 1919: checkcast java/lang/CharSequence
      // 191c: invokestatic java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 191f: ldc_w "_"
      // 1922: checkcast java/lang/String
      // 1925: invokestatic org/rusherhack/core/utils/MathUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // 1928: ldc_w "hThW"
      // 192b: checkcast java/lang/String
      // 192e: invokestatic org/rusherhack/client/api/ui/window/WindowContentHandlerBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // 1931: astore 70
      // 1933: checkcast java/lang/CharSequence
      // 1936: aload 70
      // 1938: checkcast java/lang/CharSequence
      // 193b: invokestatic java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 193e: ldc_w "\\"
      // 1941: checkcast java/lang/String
      // 1944: invokestatic org/rusherhack/core/utils/MathUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // 1947: ldc_w "hWkT"
      // 194a: checkcast java/lang/String
      // 194d: invokestatic org/rusherhack/client/api/ui/window/WindowContentHandlerBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // 1950: astore 71
      // 1952: checkcast java/lang/CharSequence
      // 1955: aload 71
      // 1957: checkcast java/lang/CharSequence
      // 195a: invokestatic java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 195d: goto 1a5b
      // 1960: aload 5
      // 1962: aload 8
      // 1964: checkcast java/lang/String
      // 1967: invokestatic org/rusherhack/client/impl/Module_228DA0.C_01DF (Ljava/lang/String;)Ljava/lang/String;
      // 196a: aload 4
      // 196c: ifnull 1a5b
      // 196f: goto 11ce
      // 1972: checkcast java/lang/Throwable
      // 1975: invokestatic org/rusherhack/client/impl/Module_228DA0.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1978: athrow
      // 1979: aload 8
      // 197b: invokestatic java/lang/String.toLowerCase ()Ljava/lang/String;
      // 197e: ldc "J"
      // 1980: checkcast java/lang/String
      // 1983: invokestatic org/rusherhack/core/utils/MathUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // 1986: ldc_w "\r"
      // 1989: checkcast java/lang/String
      // 198c: invokestatic org/rusherhack/client/api/ui/window/WindowContentHandlerBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // 198f: astore 72
      // 1991: checkcast java/lang/CharSequence
      // 1994: aload 72
      // 1996: checkcast java/lang/CharSequence
      // 1999: invokestatic java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 199c: ldc_w "T"
      // 199f: checkcast java/lang/String
      // 19a2: invokestatic org/rusherhack/core/utils/MathUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // 19a5: ldc_w "\r"
      // 19a8: checkcast java/lang/String
      // 19ab: invokestatic org/rusherhack/client/api/ui/window/WindowContentHandlerBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // 19ae: astore 73
      // 19b0: checkcast java/lang/CharSequence
      // 19b3: aload 73
      // 19b5: checkcast java/lang/CharSequence
      // 19b8: invokestatic java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 19bb: ldc_w "jC"
      // 19be: checkcast java/lang/String
      // 19c1: invokestatic org/rusherhack/core/utils/MathUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // 19c4: ldc_w "\f"
      // 19c7: checkcast java/lang/String
      // 19ca: invokestatic org/rusherhack/client/api/ui/window/WindowContentHandlerBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // 19cd: astore 74
      // 19cf: checkcast java/lang/CharSequence
      // 19d2: aload 74
      // 19d4: checkcast java/lang/CharSequence
      // 19d7: invokestatic java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 19da: ldc_w "uU"
      // 19dd: checkcast java/lang/String
      // 19e0: invokestatic org/rusherhack/core/utils/MathUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // 19e3: ldc_w "\u00136\u0012"
      // 19e6: checkcast java/lang/String
      // 19e9: invokestatic org/rusherhack/client/api/ui/window/WindowContentHandlerBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // 19ec: astore 75
      // 19ee: checkcast java/lang/CharSequence
      // 19f1: aload 75
      // 19f3: checkcast java/lang/CharSequence
      // 19f6: invokestatic java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 19f9: ldc_w "IjC"
      // 19fc: checkcast java/lang/String
      // 19ff: invokestatic org/rusherhack/core/utils/MathUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // 1a02: ldc_w "0\f"
      // 1a05: checkcast java/lang/String
      // 1a08: invokestatic org/rusherhack/client/api/ui/window/WindowContentHandlerBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // 1a0b: astore 76
      // 1a0d: checkcast java/lang/CharSequence
      // 1a10: aload 76
      // 1a12: checkcast java/lang/CharSequence
      // 1a15: invokestatic java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 1a18: ldc_w "RtG"
      // 1a1b: checkcast java/lang/String
      // 1a1e: invokestatic org/rusherhack/core/utils/MathUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // 1a21: ldc_w "!\u001b"
      // 1a24: checkcast java/lang/String
      // 1a27: invokestatic org/rusherhack/client/api/ui/window/WindowContentHandlerBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // 1a2a: astore 77
      // 1a2c: checkcast java/lang/CharSequence
      // 1a2f: aload 77
      // 1a31: checkcast java/lang/CharSequence
      // 1a34: invokestatic java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 1a37: ldc_w "hNy\u0006"
      // 1a3a: checkcast java/lang/String
      // 1a3d: invokestatic org/rusherhack/core/utils/MathUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // 1a40: ldc_w "\u001e$Z"
      // 1a43: checkcast java/lang/String
      // 1a46: invokestatic org/rusherhack/client/api/ui/window/WindowContentHandlerBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // 1a49: astore 78
      // 1a4b: checkcast java/lang/CharSequence
      // 1a4e: aload 78
      // 1a50: checkcast java/lang/CharSequence
      // 1a53: invokestatic java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 1a56: invokedynamic makeConcatWithConstants (Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001~" ]
      // 1a5b: checkcast java/lang/String
      // 1a5e: invokestatic org/rusherhack/client/api/events/client/chat/EventChatMessage.setMessage (Ljava/lang/String;)V
      // 1a61: return
   }

   public Module_228DA0() {
      super(
         MathUtils.$("`}H\u007f__N}R"),
         WindowContentHandlerBase.$("\b\u001b.\u001f6Z<\u00150\be\u000e \u00021Z)\u0015*\u0011e\u001d$\u0017 \b"),
         ModuleCategory.CHAT
      );
      int var10003 = 1;
      String[] var10001 = new String[3];
      var10003 = true;
      var10003 = 5 >> 3;
      int var10005 = 1;
      var10001[var10003] = WindowContentHandlerBase.$("\u20fb");
      var10005 = 4 ^ 5;
      var10001[4 ^ 5] = MathUtils.$("➦");
      int var150 = 1;
      var10001[2] = WindowContentHandlerBase.$("ｫ");
      this.CommandImpl2 = var10001;
      int var43 = 1;
      var10001 = new String[3];
      var43 = true;
      var43 = 2 & 5;
      var150 = true;
      var10001[var43] = MathUtils.$("₤");
      var150 = 3 >> 1;
      var10001[3 >> 1] = WindowContentHandlerBase.$("⟻");
      int var153 = 1;
      var10001[2] = MathUtils.$("Ｔ");
      this.ListHudElementImpl2 = var10001;
      int var46 = 1;
      var10001 = new String[3];
      var46 = true;
      var46 = 2 & 5;
      var153 = true;
      var10001[var46] = WindowContentHandlerBase.$("\u20f9");
      var153 = 3 >> 1;
      var10001[3 >> 1] = MathUtils.$("➤");
      int var156 = 1;
      var10001[2] = WindowContentHandlerBase.$("ｩ");
      this.GlobalsImpl5 = var10001;
      Module_A8CD24.i();
      int var10004 = 1;
      String[] var10002 = new String[3];
      var10004 = true;
      var10004 = 3 >> 2;
      int var10006 = 1;
      var10002[var10004] = MathUtils.$("₢");
      var10006 = 2 ^ 3;
      var10002[2 ^ 3] = WindowContentHandlerBase.$("⟹");
      int var265 = 1;
      var10002[2] = MathUtils.$("Ｒ");
      this.Ε = var10002;
      int var146 = 1;
      var10002 = new String[3];
      var146 = true;
      var146 = 3 & 4;
      var265 = true;
      var10002[var146] = WindowContentHandlerBase.$("\u20ff");
      var265 = 4 ^ 5;
      var10002[4 ^ 5] = MathUtils.$("➢");
      boolean var268 = true;
      var10002[2] = WindowContentHandlerBase.$("ｯ");
      this.Module_228DA0 = var10002;
      int var49 = 1;
      var10001 = new String[3];
      var49 = true;
      var49 = 5 >> 3;
      var156 = true;
      var10001[var49] = MathUtils.$("₠");
      var156 = 3 & 5;
      var10001[3 & 5] = WindowContentHandlerBase.$("⟿");
      int var159 = 1;
      var10001[2] = MathUtils.$("Ｐ");
      this.Module_A27211 = var10001;
      int var52 = 1;
      var10001 = new String[3];
      var52 = true;
      var52 = 3 ^ 3;
      var159 = true;
      var10001[var52] = WindowContentHandlerBase.$("\u20fd");
      var159 = 3 & 5;
      var10001[3 & 5] = MathUtils.$("➠");
      int var162 = 1;
      var10001[2] = WindowContentHandlerBase.$("ｭ");
      this.Ž = var10001;
      int var55 = 1;
      var10001 = new String[3];
      var55 = true;
      var55 = 3 & 4;
      var162 = true;
      var10001[var55] = MathUtils.$("₮");
      var162 = 3 >> 1;
      var10001[3 >> 1] = WindowContentHandlerBase.$("⟽");
      int var165 = 1;
      var10001[2] = MathUtils.$("＾");
      this.ɀ = var10001;
      int var58 = 1;
      var10001 = new String[3];
      var58 = true;
      var58 = 3 >> 2;
      var165 = true;
      var10001[var58] = WindowContentHandlerBase.$("\u20f3");
      var165 = 3 >> 1;
      var10001[3 >> 1] = MathUtils.$("➮");
      int var168 = 1;
      var10001[2] = WindowContentHandlerBase.$("｣");
      this.C_0578 = var10001;
      int var61 = 1;
      var10001 = new String[4];
      var61 = true;
      var61 = 5 >> 3;
      var168 = true;
      var10001[var61] = MathUtils.$("₦");
      var168 = 2 ^ 3;
      var10001[2 ^ 3] = WindowContentHandlerBase.$(" ");
      int var171 = 1;
      var10001[2] = MathUtils.$("Ⓦ");
      var171 = true;
      var10001[3] = WindowContentHandlerBase.$("ｪ");
      this.Rusherhack$24 = var10001;
      var61 = 2 ^ 3;
      var10001 = new String[2 ^ 3];
      int var65 = 1;
      var65 = 3 >> 2;
      var171 = true;
      var10001[var65] = MathUtils.$("Ｇ");
      this.C = var10001;
      int var67 = 1;
      var10001 = new String[5];
      var67 = true;
      var67 = 5 >> 3;
      var171 = true;
      var10001[var67] = WindowContentHandlerBase.$("∱");
      var171 = 3 & 5;
      var10001[3 & 5] = MathUtils.$("▷");
      int var176 = 1;
      var10001[2] = WindowContentHandlerBase.$("☟");
      var176 = true;
      var10001[3] = MathUtils.$(" ");
      var176 = true;
      var10001[4] = WindowContentHandlerBase.$("╺");
      this.Ԛ = var10001;
      int var70 = 1;
      var10001 = new String[6];
      var70 = true;
      var70 = 3 >> 2;
      var176 = true;
      var10001[var70] = MathUtils.$("Ⓔ");
      var176 = 5 >> 2;
      var10001[5 >> 2] = WindowContentHandlerBase.$("ⓦ");
      int var181 = 1;
      var10001[2] = MathUtils.$("⓶");
      var181 = true;
      var10001[3] = WindowContentHandlerBase.$("［");
      var181 = true;
      var10001[4] = MathUtils.$("⓶");
      var181 = true;
      var10001[5] = WindowContentHandlerBase.$("［");
      this.m = var10001;
      int var73 = 1;
      var10001 = new String[6];
      var73 = true;
      var73 = 3 & 4;
      var181 = true;
      var10001[var73] = MathUtils.$("Ⓕ");
      var181 = 3 >> 1;
      var10001[3 >> 1] = WindowContentHandlerBase.$("⒫");
      int var187 = 1;
      var10001[2] = MathUtils.$("､");
      var187 = true;
      var10001[3] = WindowContentHandlerBase.$("ⓧ");
      var187 = true;
      var10001[4] = MathUtils.$("⓷");
      var187 = true;
      var10001[5] = WindowContentHandlerBase.$("Ｘ");
      this.Լ = var10001;
      int var76 = 1;
      var10001 = new String[3];
      var76 = true;
      var76 = 3 & 4;
      var187 = true;
      var10001[var76] = MathUtils.$("Ⓒ");
      var187 = 3 & 5;
      var10001[3 & 5] = WindowContentHandlerBase.$("⒨");
      int var193 = 1;
      var10001[2] = MathUtils.$("･");
      this.Ѡ = var10001;
      int var79 = 1;
      var10001 = new String[3];
      var79 = true;
      var79 = 5 >> 3;
      var193 = true;
      var10001[var79] = WindowContentHandlerBase.$("ⓥ");
      var193 = 2 ^ 3;
      var10001[2 ^ 3] = MathUtils.$("⓵");
      int var196 = 1;
      var10001[2] = WindowContentHandlerBase.$("＾");
      this.У = var10001;
      int var82 = 1;
      var10001 = new String[3];
      var82 = true;
      var82 = 2 & 5;
      var196 = true;
      var10001[var82] = MathUtils.$("⓲");
      var196 = 2 ^ 3;
      var10001[2 ^ 3] = WindowContentHandlerBase.$("ⓚ");
      int var199 = 1;
      var10001[2] = MathUtils.$("｣");
      this.URLConnection = var10001;
      int var85 = 1;
      var10001 = new String[3];
      var85 = true;
      var85 = 3 >> 2;
      var199 = true;
      var10001[var85] = WindowContentHandlerBase.$("＼");
      var199 = 3 >> 1;
      var10001[3 >> 1] = MathUtils.$("⓳");
      int var202 = 1;
      var10001[2] = WindowContentHandlerBase.$("ⓛ");
      this.Module_D75BB4 = var10001;
      int var88 = 1;
      var10001 = new String[3];
      var88 = true;
      var88 = 5 >> 3;
      var202 = true;
      var10001[var88] = MathUtils.$("⒄");
      var202 = 5 >> 2;
      var10001[5 >> 2] = WindowContentHandlerBase.$("⒬");
      int var205 = 1;
      var10001[2] = MathUtils.$("｡");
      this.Ԇ = var10001;
      int var91 = 1;
      var10001 = new String[3];
      var91 = true;
      var91 = 5 >> 3;
      var205 = true;
      var10001[var91] = WindowContentHandlerBase.$("⒭");
      var205 = 2 ^ 3;
      var10001[2 ^ 3] = MathUtils.$("⒅");
      int var208 = 1;
      var10001[2] = WindowContentHandlerBase.$("Ｒ");
      this.Ъ = var10001;
      int var94 = 1;
      var10001 = new String[3];
      var94 = true;
      var94 = 5 >> 3;
      var208 = true;
      var10001[var94] = MathUtils.$("ｯ");
      var208 = 2 ^ 3;
      var10001[2 ^ 3] = WindowContentHandlerBase.$("⒢");
      int var211 = 1;
      var10001[2] = MathUtils.$("⒂");
      this.Rusherhack$41 = var10001;
      int var97 = 1;
      var10001 = new String[3];
      var97 = true;
      var97 = 3 ^ 3;
      var211 = true;
      var10001[var97] = WindowContentHandlerBase.$("⒣");
      var211 = 3 & 5;
      var10001[3 & 5] = MathUtils.$("⒃");
      int var214 = 1;
      var10001[2] = WindowContentHandlerBase.$("Ｐ");
      this.Render$20 = var10001;
      int var100 = 1;
      var10001 = new String[3];
      var100 = true;
      var100 = 3 >> 2;
      var214 = true;
      var10001[var100] = MathUtils.$("ｭ");
      var214 = 4 ^ 5;
      var10001[4 ^ 5] = WindowContentHandlerBase.$("ⓜ");
      int var217 = 1;
      var10001[2] = MathUtils.$("ｭ");
      this.Module_5F6448 = var10001;
      int var103 = 1;
      var10001 = new String[3];
      var103 = true;
      var103 = 3 ^ 3;
      var217 = true;
      var10001[var103] = WindowContentHandlerBase.$("Ｖ");
      var217 = 3 & 5;
      var10001[3 & 5] = MathUtils.$("⒁");
      int var220 = 1;
      var10001[2] = WindowContentHandlerBase.$("⒡");
      this.Module_7BB173 = var10001;
      int var106 = 1;
      var10001 = new String[3];
      var106 = true;
      var106 = 3 & 4;
      var220 = true;
      var10001[var106] = MathUtils.$("⓺");
      var220 = 3 >> 1;
      var10001[3 >> 1] = WindowContentHandlerBase.$("ⓒ");
      int var223 = 1;
      var10001[2] = MathUtils.$("ｫ");
      this.Module_C30314 = var10001;
      int var109 = 1;
      var10001 = new String[3];
      var109 = true;
      var109 = 2 & 5;
      var223 = true;
      var10001[var109] = WindowContentHandlerBase.$("Ｔ");
      var223 = 3 >> 1;
      var10001[3 >> 1] = MathUtils.$("⒏");
      int var226 = 1;
      var10001[2] = WindowContentHandlerBase.$("⒧");
      this.URLClassLoaderImpl = var10001;
      int var112 = 1;
      var10001 = new String[3];
      var112 = true;
      var112 = 2 & 5;
      var226 = true;
      var10001[var112] = MathUtils.$("⒌");
      var226 = 3 >> 1;
      var10001[3 >> 1] = WindowContentHandlerBase.$("⒤");
      int var229 = 1;
      var10001[2] = MathUtils.$("ｩ");
      this.Rusherhack$119 = var10001;
      int var115 = 1;
      var10001 = new String[3];
      var115 = true;
      var115 = 3 >> 2;
      var229 = true;
      var10001[var115] = WindowContentHandlerBase.$("⒥");
      var229 = 3 & 5;
      var10001[3 & 5] = MathUtils.$("⒍");
      int var232 = 1;
      var10001[2] = WindowContentHandlerBase.$("Ｊ");
      this.ȏ = var10001;
      int var118 = 1;
      var10001 = new String[3];
      var118 = true;
      var118 = 3 & 4;
      var232 = true;
      var10001[var118] = MathUtils.$("⒊");
      var232 = 2 ^ 3;
      var10001[2 ^ 3] = WindowContentHandlerBase.$("⒚");
      int var235 = 1;
      var10001[2] = MathUtils.$("ｷ");
      this.Ԧ = var10001;
      int var121 = 1;
      var10001 = new String[3];
      var121 = true;
      var121 = 3 >> 2;
      var235 = true;
      var10001[var121] = WindowContentHandlerBase.$("ⓗ");
      var235 = 3 & 5;
      var10001[3 & 5] = MathUtils.$("Ⓡ");
      int var238 = 1;
      var10001[2] = WindowContentHandlerBase.$("Ｈ");
      this.Ԅ = var10001;
      int var124 = 1;
      var10001 = new String[3];
      var124 = true;
      var124 = 2 & 5;
      var238 = true;
      var10001[var124] = MathUtils.$("ｵ");
      var238 = 2 ^ 3;
      var10001[2 ^ 3] = WindowContentHandlerBase.$("ⓔ");
      int var241 = 1;
      var10001[2] = MathUtils.$("Ⓞ");
      this.RusherhackImpl19 = var10001;
      int var127 = 1;
      var10001 = new String[3];
      var127 = true;
      var127 = 3 & 4;
      var241 = true;
      var10001[var127] = WindowContentHandlerBase.$("⒙");
      var241 = 2 ^ 3;
      var10001[2 ^ 3] = MathUtils.$("⒉");
      boolean var244 = true;
      var10001[2] = WindowContentHandlerBase.$("Ｎ");
      this.Ǟ = var10001;
      boolean var130 = true;
      var10001 = new String[3];
      var130 = true;
      var244 = true;
      var10001[0] = MathUtils.$("⒖");
      var244 = true;
      var10001[1] = WindowContentHandlerBase.$("⒞");
      var244 = true;
      var10001[2] = MathUtils.$("ｳ");
      this.C_02C1 = var10001;
      var130 = true;
      var10001 = new String[3];
      var130 = true;
      var244 = true;
      var10001[0] = WindowContentHandlerBase.$("Ｌ");
      var244 = true;
      var10001[1] = MathUtils.$("⒗");
      var244 = true;
      var10001[2] = WindowContentHandlerBase.$("⒟");
      this.C_03B5 = var10001;
      var130 = true;
      var10001 = new String[3];
      var130 = true;
      var244 = true;
      var10001[0] = MathUtils.$("Ⓚ");
      var244 = true;
      var10001[1] = WindowContentHandlerBase.$("Ⓢ");
      var244 = true;
      var10001[2] = MathUtils.$("ｱ");
      this.Module_F4C8D7 = var10001;
      var130 = true;
      var10001 = new String[3];
      var130 = true;
      var244 = true;
      var10001[0] = WindowContentHandlerBase.$("Ｂ");
      var244 = true;
      var10001[1] = MathUtils.$("⒕");
      var244 = true;
      var10001[2] = WindowContentHandlerBase.$("⒝");
      this.Module_82D0B9 = var10001;
      var130 = true;
      var10001 = new String[3];
      var130 = true;
      var244 = true;
      var10001[0] = MathUtils.$("Ⓨ");
      var244 = true;
      var10001[1] = WindowContentHandlerBase.$("Ⓨ");
      var244 = true;
      var10001[2] = MathUtils.$("ｿ");
      this.Җ = var10001;
      var130 = true;
      var10001 = new String[3];
      var130 = true;
      var244 = true;
      var10001[0] = WindowContentHandlerBase.$("＠");
      var244 = true;
      var10001[1] = MathUtils.$("⒓");
      var244 = true;
      var10001[2] = WindowContentHandlerBase.$("⒓");
      this.ή = var10001;
      var130 = true;
      Setting[] var39 = new Setting[1];
      var130 = true;
      var244 = true;
      var39[0] = this.ƕ;
      Module.registerSettings(var39);
   }

   @Override
   public String getMetadata() {
      return EnumSetting.getDisplayValue();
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
}
