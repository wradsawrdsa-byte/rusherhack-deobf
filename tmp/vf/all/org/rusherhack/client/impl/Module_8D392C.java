package org.rusherhack.client.impl;

import java.awt.PopupMenu;
import java.awt.SystemTray;
import java.awt.TrayIcon;
import java.awt.image.BufferedImage;
import java.io.InputStream;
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
import javax.imageio.ImageIO;
import org.rusherhack.client.C_D4316F;
import org.rusherhack.client.api.events.client.EventQuit;
import org.rusherhack.client.api.events.client.internal.EventNotification;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.events.game.C_BBF07A;
import org.rusherhack.client.impl.events.game.C_C02A9B;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.logging.ILogger;
import org.rusherhack.core.logging.Logger;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Module_8D392C extends ToggleableModule {
   private final BooleanSetting ʚ;
   private final BooleanSetting ҵ;
   private final BooleanSetting ƴ;
   private final BooleanSetting Ӏ;
   private final BooleanSetting ǰ;
   private final BooleanSetting ӊ;
   private final BooleanSetting Ȃ;
   private final BooleanSetting ė;
   private final BooleanSetting Ъ;
   private final BooleanSetting Ȧ;
   private final BooleanSetting Ե;
   private static TrayIcon т;
   private static final long a = C_D10D50.a(7385271215375131997L, 9186066426040847392L, MethodHandles.lookup().lookupClass()).a(267735396161122L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map i;
   private static final Object[] j = new Object[116];
   private static final String[] k = new String[116];

   @Subscribe
   private void š(C_BBF07A param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_8D392C.a J
      // 03: ldc2_w 93778583900315
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 8808717806032448280
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_95FCAA.ǘ ()I
      // 11: istore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 1
      // 18: iload 4
      // 1a: ifne 5f
      // 1d: ldc2_w 8805842281343345326
      // 20: lload 2
      // 21: pop2
      // 22: pop2
      // 23: getfield org/rusherhack/client/impl/Module_8D392C.Ӏ Lorg/rusherhack/core/setting/BooleanSetting;
      // 26: ldc2_w 8801990467748685806
      // 29: lload 2
      // 2a: pop2
      // 2b: pop2
      // 2c: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2f: checkcast java/lang/Boolean
      // 32: ldc2_w 8806815430237525012
      // 35: lload 2
      // 36: pop2
      // 37: pop2
      // 38: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 3b: ifeq 80
      // 3e: goto 4e
      // 41: ldc2_w 8807026459414270747
      // 44: lload 2
      // 45: pop2
      // 46: pop2
      // 47: checkcast java/lang/Throwable
      // 4a: invokestatic org/rusherhack/client/impl/Module_8D392C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 4d: athrow
      // 4e: aload 1
      // 4f: goto 5f
      // 52: ldc2_w 8807026459414270747
      // 55: lload 2
      // 56: pop2
      // 57: pop2
      // 58: checkcast java/lang/Throwable
      // 5b: invokestatic org/rusherhack/client/impl/Module_8D392C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 5e: athrow
      // 5f: sipush 3204
      // 62: ldc2_w 1976996427016068358
      // 65: lload 2
      // 66: lxor
      // 67: pop2
      // 68: pop
      // 69: ldc "You have died"
      // 6b: ldc2_w 8808526208927543707
      // 6e: lload 2
      // 6f: pop2
      // 70: pop2
      // 71: checkcast java/lang/String
      // 74: ldc2_w 8806887345384694663
      // 77: lload 2
      // 78: pop2
      // 79: pop2
      // 7a: checkcast java/lang/String
      // 7d: invokevirtual org/rusherhack/client/impl/Module_8D392C.Ƿ (Ljava/lang/String;)V
      // 80: return
   }

   private void Ƿ(String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_8D392C.a J
      // 03: ldc2_w 12018015541872
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 3520261925402935560
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_95FCAA.Ӆ ()I
      // 11: istore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: ldc2_w 3518381156922805052
      // 1a: lload 2
      // 1b: pop2
      // 1c: pop2
      // 1d: getstatic org/rusherhack/client/impl/Module_8D392C.т Ljava/awt/TrayIcon;
      // 20: iload 4
      // 22: ifeq 4c
      // 25: ifnonnull 39
      // 28: goto 38
      // 2b: ldc2_w 3518305557775178224
      // 2e: lload 2
      // 2f: pop2
      // 30: pop2
      // 31: checkcast java/lang/Throwable
      // 34: invokestatic org/rusherhack/client/impl/Module_8D392C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 37: athrow
      // 38: return
      // 39: aload 1
      // 3a: ldc2_w 3519974972320949870
      // 3d: lload 2
      // 3e: pop2
      // 3f: pop2
      // 40: getfield org/rusherhack/client/impl/Module_8D392C.Ȃ Lorg/rusherhack/core/setting/BooleanSetting;
      // 43: ldc2_w 3516656097289743621
      // 46: lload 2
      // 47: pop2
      // 48: pop2
      // 49: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 4c: checkcast java/lang/Boolean
      // 4f: ldc2_w 3518235300442595071
      // 52: lload 2
      // 53: pop2
      // 54: pop2
      // 55: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 58: iload 4
      // 5a: ifeq 92
      // 5d: ifeq 95
      // 60: goto 70
      // 63: ldc2_w 3518305557775178224
      // 66: lload 2
      // 67: pop2
      // 68: pop2
      // 69: checkcast java/lang/Throwable
      // 6c: invokestatic org/rusherhack/client/impl/Module_8D392C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 6f: athrow
      // 70: ldc2_w 3521569921704596254
      // 73: lload 2
      // 74: pop2
      // 75: pop2
      // 76: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 79: ldc2_w 3516527813306871808
      // 7c: lload 2
      // 7d: pop2
      // 7e: pop2
      // 7f: invokevirtual net/minecraft/class_310.method_1569 ()Z
      // 82: goto 92
      // 85: ldc2_w 3518305557775178224
      // 88: lload 2
      // 89: pop2
      // 8a: pop2
      // 8b: checkcast java/lang/Throwable
      // 8e: invokestatic org/rusherhack/client/impl/Module_8D392C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 91: athrow
      // 92: ifne d0
      // 95: ldc2_w 3518381156922805052
      // 98: lload 2
      // 99: pop2
      // 9a: pop2
      // 9b: getstatic org/rusherhack/client/impl/Module_8D392C.т Ljava/awt/TrayIcon;
      // 9e: sipush 28159
      // a1: ldc2_w 110610479767680658
      // a4: lload 2
      // a5: lxor
      // a6: pop2
      // a7: pop
      // a8: ldc "rusherhack"
      // aa: aload 0
      // ab: ldc2_w 3517758868478448298
      // ae: lload 2
      // af: pop2
      // b0: pop2
      // b1: getstatic java/awt/TrayIcon$MessageType.INFO Ljava/awt/TrayIcon$MessageType;
      // b4: ldc2_w 3519479296321652878
      // b7: lload 2
      // b8: pop2
      // b9: pop2
      // ba: checkcast java/awt/TrayIcon$MessageType
      // bd: invokevirtual java/awt/TrayIcon.displayMessage (Ljava/lang/String;Ljava/lang/String;Ljava/awt/TrayIcon$MessageType;)V
      // c0: goto d0
      // c3: ldc2_w 3518305557775178224
      // c6: lload 2
      // c7: pop2
      // c8: pop2
      // c9: checkcast java/lang/Throwable
      // cc: invokestatic org/rusherhack/client/impl/Module_8D392C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // cf: athrow
      // d0: return
   }

   @Subscribe
   private void Ǣ(EventPacket$Receive param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_8D392C.a J
      // 003: ldc2_w 83902922135200
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -4898294438167040733
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_95FCAA.ǘ ()I
      // 011: istore 4
      // 013: aload 0
      // 014: astore 6
      // 016: aload 1
      // 017: ldc2_w -4891760800328046692
      // 01a: lload 2
      // 01b: pop2
      // 01c: pop2
      // 01d: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 020: dup
      // 021: astore 0
      // 022: instanceof net/minecraft/class_5904
      // 025: iload 4
      // 027: ifne 0ce
      // 02a: ifeq 0bf
      // 02d: goto 03d
      // 030: ldc2_w -4898844497105234656
      // 033: lload 2
      // 034: pop2
      // 035: pop2
      // 036: checkcast java/lang/Throwable
      // 039: invokestatic org/rusherhack/client/impl/Module_8D392C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 03c: athrow
      // 03d: aload 0
      // 03e: checkcast net/minecraft/class_5904
      // 041: astore 5
      // 043: aload 6
      // 045: ldc2_w -4897508485601350393
      // 048: lload 2
      // 049: pop2
      // 04a: pop2
      // 04b: getfield org/rusherhack/client/impl/Module_8D392C.ҵ Lorg/rusherhack/core/setting/BooleanSetting;
      // 04e: ldc2_w -4891495545761685035
      // 051: lload 2
      // 052: pop2
      // 053: pop2
      // 054: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 057: checkcast java/lang/Boolean
      // 05a: ldc2_w -4899055491918048721
      // 05d: lload 2
      // 05e: pop2
      // 05f: pop2
      // 060: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 063: iload 4
      // 065: ifne 0ce
      // 068: ifeq 0bf
      // 06b: goto 07b
      // 06e: ldc2_w -4898844497105234656
      // 071: lload 2
      // 072: pop2
      // 073: pop2
      // 074: checkcast java/lang/Throwable
      // 077: invokestatic org/rusherhack/client/impl/Module_8D392C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 07a: athrow
      // 07b: aload 6
      // 07d: aload 5
      // 07f: ldc2_w -4897956257958335723
      // 082: lload 2
      // 083: pop2
      // 084: pop2
      // 085: invokevirtual net/minecraft/class_5904.comp_2281 ()Lnet/minecraft/class_2561;
      // 088: ldc2_w -4897813118572653850
      // 08b: lload 2
      // 08c: pop2
      // 08d: pop2
      // 08e: invokeinterface net/minecraft/class_2561.getString ()Ljava/lang/String; 1
      // 093: sipush 7708
      // 096: ldc2_w 6097410627234957737
      // 099: lload 2
      // 09a: lxor
      // 09b: pop2
      // 09c: pop
      // 09d: ldc "New server message: "
      // 09f: swap
      // 0a0: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 0a5: ldc2_w -4899001168816413252
      // 0a8: lload 2
      // 0a9: pop2
      // 0aa: pop2
      // 0ab: checkcast java/lang/String
      // 0ae: invokevirtual org/rusherhack/client/impl/Module_8D392C.Ƿ (Ljava/lang/String;)V
      // 0b1: return
      // 0b2: ldc2_w -4898844497105234656
      // 0b5: lload 2
      // 0b6: pop2
      // 0b7: pop2
      // 0b8: checkcast java/lang/Throwable
      // 0bb: invokestatic org/rusherhack/client/impl/Module_8D392C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0be: athrow
      // 0bf: aload 1
      // 0c0: ldc2_w -4891760800328046692
      // 0c3: lload 2
      // 0c4: pop2
      // 0c5: pop2
      // 0c6: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 0c9: dup
      // 0ca: astore 0
      // 0cb: instanceof net/minecraft/class_7439
      // 0ce: iload 4
      // 0d0: ifne 4e4
      // 0d3: ifeq 4c4
      // 0d6: goto 0e6
      // 0d9: ldc2_w -4898844497105234656
      // 0dc: lload 2
      // 0dd: pop2
      // 0de: pop2
      // 0df: checkcast java/lang/Throwable
      // 0e2: invokestatic org/rusherhack/client/impl/Module_8D392C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0e5: athrow
      // 0e6: aload 0
      // 0e7: checkcast net/minecraft/class_7439
      // 0ea: ldc2_w -4898196890445019498
      // 0ed: lload 2
      // 0ee: pop2
      // 0ef: pop2
      // 0f0: invokevirtual net/minecraft/class_7439.comp_763 ()Lnet/minecraft/class_2561;
      // 0f3: ldc2_w -4897813118572653850
      // 0f6: lload 2
      // 0f7: pop2
      // 0f8: pop2
      // 0f9: invokeinterface net/minecraft/class_2561.getString ()Ljava/lang/String; 1
      // 0fe: astore 0
      // 0ff: aload 6
      // 101: ldc2_w -4897276343530598125
      // 104: lload 2
      // 105: pop2
      // 106: pop2
      // 107: getfield org/rusherhack/client/impl/Module_8D392C.Ե Lorg/rusherhack/core/setting/BooleanSetting;
      // 10a: ldc2_w -4891495545761685035
      // 10d: lload 2
      // 10e: pop2
      // 10f: pop2
      // 110: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 113: checkcast java/lang/Boolean
      // 116: ldc2_w -4899055491918048721
      // 119: lload 2
      // 11a: pop2
      // 11b: pop2
      // 11c: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 11f: iload 4
      // 121: ifne 20d
      // 124: ifeq 1ed
      // 127: goto 137
      // 12a: ldc2_w -4898844497105234656
      // 12d: lload 2
      // 12e: pop2
      // 12f: pop2
      // 130: checkcast java/lang/Throwable
      // 133: invokestatic org/rusherhack/client/impl/Module_8D392C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 136: athrow
      // 137: ldc2_w -4896642034034437579
      // 13a: lload 2
      // 13b: pop2
      // 13c: pop2
      // 13d: getstatic org/rusherhack/client/api/utils/objects/Dimension.END Lorg/rusherhack/client/api/utils/objects/Dimension;
      // 140: ldc2_w -4891204576358646180
      // 143: lload 2
      // 144: pop2
      // 145: pop2
      // 146: invokevirtual org/rusherhack/client/api/utils/objects/Dimension.isLoaded ()Z
      // 149: iload 4
      // 14b: ifne 20d
      // 14e: goto 15e
      // 151: ldc2_w -4898844497105234656
      // 154: lload 2
      // 155: pop2
      // 156: pop2
      // 157: checkcast java/lang/Throwable
      // 15a: invokestatic org/rusherhack/client/impl/Module_8D392C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 15d: athrow
      // 15e: ifeq 1ed
      // 161: goto 171
      // 164: ldc2_w -4898844497105234656
      // 167: lload 2
      // 168: pop2
      // 169: pop2
      // 16a: checkcast java/lang/Throwable
      // 16d: invokestatic org/rusherhack/client/impl/Module_8D392C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 170: athrow
      // 171: aload 0
      // 172: sipush 12944
      // 175: ldc2_w 5018732066355979581
      // 178: lload 2
      // 179: lxor
      // 17a: pop2
      // 17b: pop
      // 17c: ldc "Connecting to the server..."
      // 17e: ldc2_w -4898453015718463584
      // 181: lload 2
      // 182: pop2
      // 183: pop2
      // 184: checkcast java/lang/String
      // 187: ldc2_w -4897437642916844332
      // 18a: lload 2
      // 18b: pop2
      // 18c: pop2
      // 18d: checkcast java/lang/CharSequence
      // 190: invokevirtual java/lang/String.contains (Ljava/lang/CharSequence;)Z
      // 193: iload 4
      // 195: ifne 20d
      // 198: goto 1a8
      // 19b: ldc2_w -4898844497105234656
      // 19e: lload 2
      // 19f: pop2
      // 1a0: pop2
      // 1a1: checkcast java/lang/Throwable
      // 1a4: invokestatic org/rusherhack/client/impl/Module_8D392C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1a7: athrow
      // 1a8: ifeq 1ed
      // 1ab: goto 1bb
      // 1ae: ldc2_w -4898844497105234656
      // 1b1: lload 2
      // 1b2: pop2
      // 1b3: pop2
      // 1b4: checkcast java/lang/Throwable
      // 1b7: invokestatic org/rusherhack/client/impl/Module_8D392C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1ba: athrow
      // 1bb: aload 6
      // 1bd: sipush 5890
      // 1c0: ldc2_w 2998565103612461219
      // 1c3: lload 2
      // 1c4: lxor
      // 1c5: pop2
      // 1c6: pop
      // 1c7: ldc_w "You have finished queueing"
      // 1ca: ldc2_w -4897934687193137022
      // 1cd: lload 2
      // 1ce: pop2
      // 1cf: pop2
      // 1d0: checkcast java/lang/String
      // 1d3: ldc2_w -4899001168816413252
      // 1d6: lload 2
      // 1d7: pop2
      // 1d8: pop2
      // 1d9: checkcast java/lang/String
      // 1dc: invokevirtual org/rusherhack/client/impl/Module_8D392C.Ƿ (Ljava/lang/String;)V
      // 1df: return
      // 1e0: ldc2_w -4898844497105234656
      // 1e3: lload 2
      // 1e4: pop2
      // 1e5: pop2
      // 1e6: checkcast java/lang/Throwable
      // 1e9: invokestatic org/rusherhack/client/impl/Module_8D392C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1ec: athrow
      // 1ed: aload 6
      // 1ef: ldc2_w -4892022412569486637
      // 1f2: lload 2
      // 1f3: pop2
      // 1f4: pop2
      // 1f5: getfield org/rusherhack/client/impl/Module_8D392C.Ȧ Lorg/rusherhack/core/setting/BooleanSetting;
      // 1f8: ldc2_w -4891495545761685035
      // 1fb: lload 2
      // 1fc: pop2
      // 1fd: pop2
      // 1fe: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 201: checkcast java/lang/Boolean
      // 204: ldc2_w -4899055491918048721
      // 207: lload 2
      // 208: pop2
      // 209: pop2
      // 20a: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 20d: iload 4
      // 20f: ifne 344
      // 212: ifeq 324
      // 215: goto 225
      // 218: ldc2_w -4898844497105234656
      // 21b: lload 2
      // 21c: pop2
      // 21d: pop2
      // 21e: checkcast java/lang/Throwable
      // 221: invokestatic org/rusherhack/client/impl/Module_8D392C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 224: athrow
      // 225: aload 0
      // 226: ldc2_w -4899446959016356989
      // 229: lload 2
      // 22a: pop2
      // 22b: pop2
      // 22c: invokevirtual java/lang/String.toLowerCase ()Ljava/lang/String;
      // 22f: ldc2_w -4895580408051818546
      // 232: lload 2
      // 233: pop2
      // 234: pop2
      // 235: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 238: ldc2_w -4898077278408435454
      // 23b: lload 2
      // 23c: pop2
      // 23d: pop2
      // 23e: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 241: ldc2_w -4898388925007258114
      // 244: lload 2
      // 245: pop2
      // 246: pop2
      // 247: invokevirtual net/minecraft/class_1657.method_5477 ()Lnet/minecraft/class_2561;
      // 24a: ldc2_w -4897813118572653850
      // 24d: lload 2
      // 24e: pop2
      // 24f: pop2
      // 250: invokeinterface net/minecraft/class_2561.getString ()Ljava/lang/String; 1
      // 255: ldc2_w -4899446959016356989
      // 258: lload 2
      // 259: pop2
      // 25a: pop2
      // 25b: invokevirtual java/lang/String.toLowerCase ()Ljava/lang/String;
      // 25e: ldc2_w -4897437642916844332
      // 261: lload 2
      // 262: pop2
      // 263: pop2
      // 264: checkcast java/lang/CharSequence
      // 267: invokevirtual java/lang/String.contains (Ljava/lang/CharSequence;)Z
      // 26a: iload 4
      // 26c: ifne 344
      // 26f: goto 27f
      // 272: ldc2_w -4898844497105234656
      // 275: lload 2
      // 276: pop2
      // 277: pop2
      // 278: checkcast java/lang/Throwable
      // 27b: invokestatic org/rusherhack/client/impl/Module_8D392C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 27e: athrow
      // 27f: ifeq 324
      // 282: goto 292
      // 285: ldc2_w -4898844497105234656
      // 288: lload 2
      // 289: pop2
      // 28a: pop2
      // 28b: checkcast java/lang/Throwable
      // 28e: invokestatic org/rusherhack/client/impl/Module_8D392C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 291: athrow
      // 292: aload 0
      // 293: ldc2_w -4895580408051818546
      // 296: lload 2
      // 297: pop2
      // 298: pop2
      // 299: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 29c: ldc2_w -4898077278408435454
      // 29f: lload 2
      // 2a0: pop2
      // 2a1: pop2
      // 2a2: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 2a5: ldc2_w -4898388925007258114
      // 2a8: lload 2
      // 2a9: pop2
      // 2aa: pop2
      // 2ab: invokevirtual net/minecraft/class_1657.method_5477 ()Lnet/minecraft/class_2561;
      // 2ae: ldc2_w -4897813118572653850
      // 2b1: lload 2
      // 2b2: pop2
      // 2b3: pop2
      // 2b4: invokeinterface net/minecraft/class_2561.getString ()Ljava/lang/String; 1
      // 2b9: invokedynamic makeConcatWithConstants (Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "<\u0001>" ]
      // 2be: ldc2_w -4897437642916844332
      // 2c1: lload 2
      // 2c2: pop2
      // 2c3: pop2
      // 2c4: checkcast java/lang/CharSequence
      // 2c7: invokevirtual java/lang/String.contains (Ljava/lang/CharSequence;)Z
      // 2ca: iload 4
      // 2cc: ifne 344
      // 2cf: goto 2df
      // 2d2: ldc2_w -4898844497105234656
      // 2d5: lload 2
      // 2d6: pop2
      // 2d7: pop2
      // 2d8: checkcast java/lang/Throwable
      // 2db: invokestatic org/rusherhack/client/impl/Module_8D392C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 2de: athrow
      // 2df: ifne 324
      // 2e2: goto 2f2
      // 2e5: ldc2_w -4898844497105234656
      // 2e8: lload 2
      // 2e9: pop2
      // 2ea: pop2
      // 2eb: checkcast java/lang/Throwable
      // 2ee: invokestatic org/rusherhack/client/impl/Module_8D392C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 2f1: athrow
      // 2f2: aload 6
      // 2f4: sipush 11164
      // 2f7: ldc2_w 609006281385098297
      // 2fa: lload 2
      // 2fb: lxor
      // 2fc: pop2
      // 2fd: pop
      // 2fe: ldc_w "You have been mentioned in chat"
      // 301: ldc2_w -4898453015718463584
      // 304: lload 2
      // 305: pop2
      // 306: pop2
      // 307: checkcast java/lang/String
      // 30a: ldc2_w -4899001168816413252
      // 30d: lload 2
      // 30e: pop2
      // 30f: pop2
      // 310: checkcast java/lang/String
      // 313: invokevirtual org/rusherhack/client/impl/Module_8D392C.Ƿ (Ljava/lang/String;)V
      // 316: return
      // 317: ldc2_w -4898844497105234656
      // 31a: lload 2
      // 31b: pop2
      // 31c: pop2
      // 31d: checkcast java/lang/Throwable
      // 320: invokestatic org/rusherhack/client/impl/Module_8D392C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 323: athrow
      // 324: aload 6
      // 326: ldc2_w -4896819526296342476
      // 329: lload 2
      // 32a: pop2
      // 32b: pop2
      // 32c: getfield org/rusherhack/client/impl/Module_8D392C.ǰ Lorg/rusherhack/core/setting/BooleanSetting;
      // 32f: ldc2_w -4891495545761685035
      // 332: lload 2
      // 333: pop2
      // 334: pop2
      // 335: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 338: checkcast java/lang/Boolean
      // 33b: ldc2_w -4899055491918048721
      // 33e: lload 2
      // 33f: pop2
      // 340: pop2
      // 341: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 344: iload 4
      // 346: ifne 43a
      // 349: ifeq 41a
      // 34c: goto 35c
      // 34f: ldc2_w -4898844497105234656
      // 352: lload 2
      // 353: pop2
      // 354: pop2
      // 355: checkcast java/lang/Throwable
      // 358: invokestatic org/rusherhack/client/impl/Module_8D392C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 35b: athrow
      // 35c: aload 0
      // 35d: sipush 7223
      // 360: ldc2_w 8729029244299676565
      // 363: lload 2
      // 364: lxor
      // 365: pop2
      // 366: pop
      // 367: ldc_w "whispers:"
      // 36a: ldc2_w -4897934687193137022
      // 36d: lload 2
      // 36e: pop2
      // 36f: pop2
      // 370: checkcast java/lang/String
      // 373: ldc2_w -4897437642916844332
      // 376: lload 2
      // 377: pop2
      // 378: pop2
      // 379: checkcast java/lang/CharSequence
      // 37c: invokevirtual java/lang/String.contains (Ljava/lang/CharSequence;)Z
      // 37f: iload 4
      // 381: ifne 43a
      // 384: goto 394
      // 387: ldc2_w -4898844497105234656
      // 38a: lload 2
      // 38b: pop2
      // 38c: pop2
      // 38d: checkcast java/lang/Throwable
      // 390: invokestatic org/rusherhack/client/impl/Module_8D392C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 393: athrow
      // 394: ifeq 41a
      // 397: goto 3a7
      // 39a: ldc2_w -4898844497105234656
      // 39d: lload 2
      // 39e: pop2
      // 39f: pop2
      // 3a0: checkcast java/lang/Throwable
      // 3a3: invokestatic org/rusherhack/client/impl/Module_8D392C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 3a6: athrow
      // 3a7: aload 0
      // 3a8: ldc_w "\u0015"
      // 3ab: ldc2_w -4898453015718463584
      // 3ae: lload 2
      // 3af: pop2
      // 3b0: pop2
      // 3b1: checkcast java/lang/String
      // 3b4: ldc2_w -4899645439641026620
      // 3b7: lload 2
      // 3b8: pop2
      // 3b9: pop2
      // 3ba: checkcast java/lang/String
      // 3bd: invokevirtual java/lang/String.startsWith (Ljava/lang/String;)Z
      // 3c0: iload 4
      // 3c2: ifne 43a
      // 3c5: goto 3d5
      // 3c8: ldc2_w -4898844497105234656
      // 3cb: lload 2
      // 3cc: pop2
      // 3cd: pop2
      // 3ce: checkcast java/lang/Throwable
      // 3d1: invokestatic org/rusherhack/client/impl/Module_8D392C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 3d4: athrow
      // 3d5: ifne 41a
      // 3d8: goto 3e8
      // 3db: ldc2_w -4898844497105234656
      // 3de: lload 2
      // 3df: pop2
      // 3e0: pop2
      // 3e1: checkcast java/lang/Throwable
      // 3e4: invokestatic org/rusherhack/client/impl/Module_8D392C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 3e7: athrow
      // 3e8: aload 6
      // 3ea: sipush 29714
      // 3ed: ldc2_w 1095748989696828330
      // 3f0: lload 2
      // 3f1: lxor
      // 3f2: pop2
      // 3f3: pop
      // 3f4: ldc_w "You have received a message"
      // 3f7: ldc2_w -4897934687193137022
      // 3fa: lload 2
      // 3fb: pop2
      // 3fc: pop2
      // 3fd: checkcast java/lang/String
      // 400: ldc2_w -4899001168816413252
      // 403: lload 2
      // 404: pop2
      // 405: pop2
      // 406: checkcast java/lang/String
      // 409: invokevirtual org/rusherhack/client/impl/Module_8D392C.Ƿ (Ljava/lang/String;)V
      // 40c: return
      // 40d: ldc2_w -4898844497105234656
      // 410: lload 2
      // 411: pop2
      // 412: pop2
      // 413: checkcast java/lang/Throwable
      // 416: invokestatic org/rusherhack/client/impl/Module_8D392C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 419: athrow
      // 41a: aload 6
      // 41c: ldc2_w -4897508485601350393
      // 41f: lload 2
      // 420: pop2
      // 421: pop2
      // 422: getfield org/rusherhack/client/impl/Module_8D392C.ҵ Lorg/rusherhack/core/setting/BooleanSetting;
      // 425: ldc2_w -4891495545761685035
      // 428: lload 2
      // 429: pop2
      // 42a: pop2
      // 42b: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 42e: checkcast java/lang/Boolean
      // 431: ldc2_w -4899055491918048721
      // 434: lload 2
      // 435: pop2
      // 436: pop2
      // 437: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 43a: iload 4
      // 43c: ifne 492
      // 43f: ifeq 592
      // 442: goto 452
      // 445: ldc2_w -4898844497105234656
      // 448: lload 2
      // 449: pop2
      // 44a: pop2
      // 44b: checkcast java/lang/Throwable
      // 44e: invokestatic org/rusherhack/client/impl/Module_8D392C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 451: athrow
      // 452: aload 0
      // 453: ldc2_w -4899446959016356989
      // 456: lload 2
      // 457: pop2
      // 458: pop2
      // 459: invokevirtual java/lang/String.toLowerCase ()Ljava/lang/String;
      // 45c: sipush 4019
      // 45f: ldc2_w 6166806125420943363
      // 462: lload 2
      // 463: lxor
      // 464: pop2
      // 465: pop
      // 466: ldc_w "oZQ[BLFt"
      // 469: ldc2_w -4898453015718463584
      // 46c: lload 2
      // 46d: pop2
      // 46e: pop2
      // 46f: checkcast java/lang/String
      // 472: pop
      // 473: ldc_w "[server]"
      // 476: ldc2_w -4899645439641026620
      // 479: lload 2
      // 47a: pop2
      // 47b: pop2
      // 47c: checkcast java/lang/String
      // 47f: invokevirtual java/lang/String.startsWith (Ljava/lang/String;)Z
      // 482: goto 492
      // 485: ldc2_w -4898844497105234656
      // 488: lload 2
      // 489: pop2
      // 48a: pop2
      // 48b: checkcast java/lang/Throwable
      // 48e: invokestatic org/rusherhack/client/impl/Module_8D392C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 491: athrow
      // 492: ifeq 592
      // 495: aload 6
      // 497: aload 0
      // 498: sipush 14820
      // 49b: ldc2_w 3519657405129043538
      // 49e: lload 2
      // 49f: lxor
      // 4a0: pop2
      // 4a1: pop
      // 4a2: ldc "New server message: "
      // 4a4: swap
      // 4a5: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 4aa: ldc2_w -4899001168816413252
      // 4ad: lload 2
      // 4ae: pop2
      // 4af: pop2
      // 4b0: checkcast java/lang/String
      // 4b3: invokevirtual org/rusherhack/client/impl/Module_8D392C.Ƿ (Ljava/lang/String;)V
      // 4b6: return
      // 4b7: ldc2_w -4898844497105234656
      // 4ba: lload 2
      // 4bb: pop2
      // 4bc: pop2
      // 4bd: checkcast java/lang/Throwable
      // 4c0: invokestatic org/rusherhack/client/impl/Module_8D392C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 4c3: athrow
      // 4c4: aload 6
      // 4c6: ldc2_w -4899527710570610595
      // 4c9: lload 2
      // 4ca: pop2
      // 4cb: pop2
      // 4cc: getfield org/rusherhack/client/impl/Module_8D392C.Ъ Lorg/rusherhack/core/setting/BooleanSetting;
      // 4cf: ldc2_w -4891495545761685035
      // 4d2: lload 2
      // 4d3: pop2
      // 4d4: pop2
      // 4d5: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 4d8: checkcast java/lang/Boolean
      // 4db: ldc2_w -4899055491918048721
      // 4de: lload 2
      // 4df: pop2
      // 4e0: pop2
      // 4e1: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 4e4: iload 4
      // 4e6: ifne 50b
      // 4e9: ifeq 592
      // 4ec: goto 4fc
      // 4ef: ldc2_w -4898844497105234656
      // 4f2: lload 2
      // 4f3: pop2
      // 4f4: pop2
      // 4f5: checkcast java/lang/Throwable
      // 4f8: invokestatic org/rusherhack/client/impl/Module_8D392C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 4fb: athrow
      // 4fc: aload 1
      // 4fd: ldc2_w -4891760800328046692
      // 500: lload 2
      // 501: pop2
      // 502: pop2
      // 503: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 506: dup
      // 507: astore 0
      // 508: instanceof net/minecraft/class_8143
      // 50b: iload 4
      // 50d: ifne 540
      // 510: ifeq 592
      // 513: goto 523
      // 516: ldc2_w -4898844497105234656
      // 519: lload 2
      // 51a: pop2
      // 51b: pop2
      // 51c: checkcast java/lang/Throwable
      // 51f: invokestatic org/rusherhack/client/impl/Module_8D392C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 522: athrow
      // 523: aload 0
      // 524: checkcast net/minecraft/class_8143
      // 527: ldc2_w -4891725937505769087
      // 52a: lload 2
      // 52b: pop2
      // 52c: pop2
      // 52d: invokevirtual net/minecraft/class_8143.comp_1267 ()I
      // 530: goto 540
      // 533: ldc2_w -4898844497105234656
      // 536: lload 2
      // 537: pop2
      // 538: pop2
      // 539: checkcast java/lang/Throwable
      // 53c: invokestatic org/rusherhack/client/impl/Module_8D392C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 53f: athrow
      // 540: ldc2_w -4895580408051818546
      // 543: lload 2
      // 544: pop2
      // 545: pop2
      // 546: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 549: ldc2_w -4898077278408435454
      // 54c: lload 2
      // 54d: pop2
      // 54e: pop2
      // 54f: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 552: ldc2_w -4891355852556183133
      // 555: lload 2
      // 556: pop2
      // 557: pop2
      // 558: invokevirtual net/minecraft/class_1297.method_5628 ()I
      // 55b: if_icmpne 592
      // 55e: aload 6
      // 560: sipush 28263
      // 563: ldc2_w 8807189704667101659
      // 566: lload 2
      // 567: lxor
      // 568: pop2
      // 569: pop
      // 56a: ldc_w "You have taken damage"
      // 56d: ldc2_w -4897934687193137022
      // 570: lload 2
      // 571: pop2
      // 572: pop2
      // 573: checkcast java/lang/String
      // 576: ldc2_w -4899001168816413252
      // 579: lload 2
      // 57a: pop2
      // 57b: pop2
      // 57c: checkcast java/lang/String
      // 57f: invokevirtual org/rusherhack/client/impl/Module_8D392C.Ƿ (Ljava/lang/String;)V
      // 582: goto 592
      // 585: ldc2_w -4898844497105234656
      // 588: lload 2
      // 589: pop2
      // 58a: pop2
      // 58b: checkcast java/lang/Throwable
      // 58e: invokestatic org/rusherhack/client/impl/Module_8D392C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 591: athrow
      // 592: return
   }

   @Subscribe
   private void Մ(EventQuit param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_8D392C.a J
      // 03: ldc2_w 115025496006900
      // 06: lxor
      // 07: lstore 2
      // 08: aload 0
      // 09: aload 1
      // 0a: astore 0
      // 0b: astore 1
      // 0c: aload 1
      // 0d: ldc2_w 5355020071386818473
      // 10: lload 2
      // 11: pop2
      // 12: pop2
      // 13: getfield org/rusherhack/client/impl/Module_8D392C.ƴ Lorg/rusherhack/core/setting/BooleanSetting;
      // 16: ldc2_w 5353036569461839745
      // 19: lload 2
      // 1a: pop2
      // 1b: pop2
      // 1c: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1f: checkcast java/lang/Boolean
      // 22: ldc2_w 5356796662516196475
      // 25: lload 2
      // 26: pop2
      // 27: pop2
      // 28: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 2b: ifeq 87
      // 2e: aload 0
      // 2f: ldc2_w 5355423057359943625
      // 32: lload 2
      // 33: pop2
      // 34: pop2
      // 35: invokevirtual org/rusherhack/client/api/events/client/EventQuit.getReason ()Lorg/rusherhack/client/api/events/client/EventQuit$Reason;
      // 38: ldc2_w 5357877946468919614
      // 3b: lload 2
      // 3c: pop2
      // 3d: pop2
      // 3e: getstatic org/rusherhack/client/api/events/client/EventQuit$Reason.DISCONNECT Lorg/rusherhack/client/api/events/client/EventQuit$Reason;
      // 41: if_acmpne 87
      // 44: goto 54
      // 47: ldc2_w 5357007777050960756
      // 4a: lload 2
      // 4b: pop2
      // 4c: pop2
      // 4d: checkcast java/lang/Throwable
      // 50: invokestatic org/rusherhack/client/impl/Module_8D392C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 53: athrow
      // 54: aload 1
      // 55: sipush 30415
      // 58: ldc2_w 68241744676820776
      // 5b: lload 2
      // 5c: lxor
      // 5d: pop2
      // 5e: pop
      // 5f: ldc_w "You have been disconnected from the server"
      // 62: ldc2_w 5355675545315112662
      // 65: lload 2
      // 66: pop2
      // 67: pop2
      // 68: checkcast java/lang/String
      // 6b: ldc2_w 5356861017923228648
      // 6e: lload 2
      // 6f: pop2
      // 70: pop2
      // 71: checkcast java/lang/String
      // 74: invokevirtual org/rusherhack/client/impl/Module_8D392C.Ƿ (Ljava/lang/String;)V
      // 77: goto 87
      // 7a: ldc2_w 5357007777050960756
      // 7d: lload 2
      // 7e: pop2
      // 7f: pop2
      // 80: checkcast java/lang/Throwable
      // 83: invokestatic org/rusherhack/client/impl/Module_8D392C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 86: athrow
      // 87: return
   }

   @Override
   public void onDisable() {
      long var1 = a ^ 6946208279785L;
      long var10000 = -4160350589022931055L;
      int var3 = C_95FCAA.Ӆ();

      try {
         if (var3 == 0) {
            return;
         }

         var10000 = -4158298301298033243L;
         if (т == null) {
            return;
         }
      } catch (Throwable var6) {
         long var10001 = -4158365083934511255L;
         throw a(var6);
      }

      try {
         var10000 = -4157637831139842719L;
         SystemTray var10 = SystemTray.getSystemTray();
         long var14 = -4158298301298033243L;
         long var17 = -4157162740868008524L;
         var10.remove(т);
      } catch (Throwable var5) {
         long var11 = -4155149966922311951L;
         ILogger var8 = this.getLogger();
         short var12 = 5824;
         long var10002 = 28118962274466601L ^ var1;
         var10002 = -4157314743782966581L;
         String var13 = "Failed to remove tray icon";
         int var10004 = 2 ^ 3;
         Object[] var16 = new Object[2 ^ 3];
         int var18 = 1;
         var18 = 3 ^ 3;
         boolean var10006 = true;
         var16[var18] = var5;
         e<"I">(var8, var13, var16, -4160429504593747766L, var1);
      }
   }

   @Subscribe
   private void ԃ(C_C02A9B param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_8D392C.a J
      // 03: ldc2_w 25013241139458
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 8910485937540024954
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_95FCAA.Ӆ ()I
      // 11: istore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 1
      // 18: ldc2_w 8908304725893725274
      // 1b: lload 2
      // 1c: pop2
      // 1d: pop2
      // 1e: getfield org/rusherhack/client/impl/Module_8D392C.ӊ Lorg/rusherhack/core/setting/BooleanSetting;
      // 21: ldc2_w 8917039607631898231
      // 24: lload 2
      // 25: pop2
      // 26: pop2
      // 27: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2a: checkcast java/lang/Boolean
      // 2d: ldc2_w 8908493950441526669
      // 30: lload 2
      // 31: pop2
      // 32: pop2
      // 33: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 36: iload 4
      // 38: ifeq 83
      // 3b: ifeq b9
      // 3e: goto 4e
      // 41: ldc2_w 8908564344668590722
      // 44: lload 2
      // 45: pop2
      // 46: pop2
      // 47: checkcast java/lang/Throwable
      // 4a: invokestatic org/rusherhack/client/impl/Module_8D392C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 4d: athrow
      // 4e: aload 0
      // 4f: ldc2_w 8911040711225092501
      // 52: lload 2
      // 53: pop2
      // 54: pop2
      // 55: invokevirtual org/rusherhack/client/impl/events/game/C_C02A9B.Ä ()Lnet/minecraft/class_1657;
      // 58: ldc2_w 8911846851061307500
      // 5b: lload 2
      // 5c: pop2
      // 5d: pop2
      // 5e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 61: ldc2_w 8909477248588406432
      // 64: lload 2
      // 65: pop2
      // 66: pop2
      // 67: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 6a: ldc2_w 8910340507774371658
      // 6d: lload 2
      // 6e: pop2
      // 6f: pop2
      // 70: invokevirtual net/minecraft/class_1297.equals (Ljava/lang/Object;)Z
      // 73: goto 83
      // 76: ldc2_w 8908564344668590722
      // 79: lload 2
      // 7a: pop2
      // 7b: pop2
      // 7c: checkcast java/lang/Throwable
      // 7f: invokestatic org/rusherhack/client/impl/Module_8D392C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 82: athrow
      // 83: ifeq b9
      // 86: aload 1
      // 87: sipush 5385
      // 8a: ldc2_w 4401846852718216473
      // 8d: lload 2
      // 8e: lxor
      // 8f: pop2
      // 90: pop
      // 91: ldc_w "You have popped a totem!"
      // 94: ldc2_w 8910204872338190338
      // 97: lload 2
      // 98: pop2
      // 99: pop2
      // 9a: checkcast java/lang/String
      // 9d: ldc2_w 8908430762634486302
      // a0: lload 2
      // a1: pop2
      // a2: pop2
      // a3: checkcast java/lang/String
      // a6: invokevirtual org/rusherhack/client/impl/Module_8D392C.Ƿ (Ljava/lang/String;)V
      // a9: goto b9
      // ac: ldc2_w 8908564344668590722
      // af: lload 2
      // b0: pop2
      // b1: pop2
      // b2: checkcast java/lang/Throwable
      // b5: invokestatic org/rusherhack/client/impl/Module_8D392C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // b8: athrow
      // b9: return
   }

   public Module_8D392C() {
      long var1 = a ^ 74204846564915L;
      int var10001 = 2 ^ 3;
      int var10013 = 31373;
      long var10014 = 5893360351280061879L ^ var1;
      short var87 = 25912;
      long var10015 = 4278717185496629773L ^ var1;
      var10015 = 904829455272592526L;
      super("Notifier", "Get toast notifications on your computer", ModuleCategory.MISC);
      short var96 = 22239;
      long var10016 = 757716938310283755L ^ var1;
      var10016 = 906980396295735091L;
      int var103 = 3 ^ 3;
      boolean var10018 = true;
      long var10017 = 905810755828953424L;
      this.ʚ = new BooleanSetting("InGame", Boolean.valueOf((boolean)var103));
      short var88 = 7198;
      var10015 = 91855093427747641L ^ var1;
      var10015 = 906355370158567441L;
      String var89 = "Info";
      int var99 = 3 & 5;
      int var106 = 3 & 5;
      var10016 = 905810755828953424L;
      this.ė = new BooleanSetting(var89, Boolean.valueOf((boolean)var99));
      var10013 = (short)5322;
      var10014 = 3323001386756649981L ^ var1;
      var10014 = 906980396295735091L;
      int var92 = 4 ^ 5;
      int var105 = 4 ^ 5;
      var10015 = 905810755828953424L;
      this.Ե = new BooleanSetting("Queue", Boolean.valueOf((boolean)var92));
      int var10012 = 17616;
      long var82 = 333091813612577784L ^ var1;
      long var83 = 906355370158567441L;
      String var75 = "Damage";
      var10013 = 3 & 5;
      int var101 = 3 & 5;
      var10014 = 905810755828953424L;
      this.Ъ = new BooleanSetting(var75, Boolean.valueOf((boolean)var10013));
      int var10011 = 27456;
      long var76 = 1738807715220278377L ^ var1;
      long var77 = 906980396295735091L;
      var10012 = 2 ^ 3;
      int var94 = 2 ^ 3;
      long var85 = 905810755828953424L;
      this.Ӏ = new BooleanSetting("Death", Boolean.valueOf((boolean)var10012));
      int var10010 = 8935;
      long var70 = 2677436775462667715L ^ var1;
      long var71 = 906355370158567441L;
      String var64 = "Disconnect";
      var10011 = 4 ^ 5;
      var10013 = 4 ^ 5;
      long var79 = 905810755828953424L;
      this.ƴ = new BooleanSetting(var64, Boolean.valueOf((boolean)var10011));
      int var10009 = 18953;
      long var65 = 2699726846067993906L ^ var1;
      long var66 = 906980396295735091L;
      var10010 = 3 >> 1;
      var10012 = 3 >> 1;
      long var73 = 905810755828953424L;
      this.Ȧ = new BooleanSetting("Mention", Boolean.valueOf((boolean)var10010));
      int var10008 = 12283;
      long var59 = 1753552230690261188L ^ var1;
      long var60 = 906355370158567441L;
      var10009 = 5 >> 2;
      var10011 = 5 >> 2;
      long var68 = 905810755828953424L;
      this.ǰ = new BooleanSetting("Whisper", Boolean.valueOf((boolean)var10009));
      int var10007 = 8322;
      long var54 = 5033823846685050784L ^ var1;
      long var55 = 906980396295735091L;
      var10008 = 3 >> 1;
      var10010 = 3 >> 1;
      long var62 = 905810755828953424L;
      this.ӊ = new BooleanSetting("TotemPop", Boolean.valueOf((boolean)var10008));
      int var10006 = 1383;
      long var50 = 2084275992455914100L ^ var1;
      long var51 = 906355370158567441L;
      String var46 = "FocusedCheck";
      var10007 = 2 ^ 3;
      var10009 = 2 ^ 3;
      long var57 = 905810755828953424L;
      this.Ȃ = new BooleanSetting(var46, Boolean.valueOf((boolean)var10007));
      short var10005 = 30380;
      long var47 = 5257499103179854225L ^ var1;
      long var48 = 906980396295735091L;
      var10006 = 3 >> 1;
      var10008 = 3 >> 1;
      long var53 = 905810755828953424L;
      this.ҵ = new BooleanSetting("ServerMessages", Boolean.valueOf((boolean)var10006));
      int var10003 = 1;
      String[] var3 = new String[var10001];
      var10003 = (boolean)1;
      var10003 = 3 ^ 3;
      int var21 = 1;
      short var10004 = 1733;
      long var22 = 538992977919058429L ^ var1;
      long var23 = 906355370158567441L;
      var3[var10003] = "Notifications";
      e<"I">(this, var3, 908293781007602509L, var1);
      long var4 = 906159996421327176L;
      BooleanSetting var10000 = this.ʚ;
      var10003 = 2 ^ 3;
      Setting[] var5 = new Setting[2 ^ 3];
      int var11 = 1;
      var11 = 3 >> 2;
      var21 = (boolean)1;
      long var25 = 905652420207940110L;
      var5[var11] = this.ė;
      e<"I">(var10000, var5, 904566701462652000L, var1);
      var10001 = d<"f">(23382, 4386474507988366207L ^ var1);
      int var13 = 1;
      Setting[] var7 = new Setting[var10001];
      var13 = (boolean)1;
      var13 = 3 ^ 3;
      var21 = (boolean)1;
      long var27 = 906159996421327176L;
      var7[var13] = this.ʚ;
      var13 = 3 & 5;
      var21 = 3 & 5;
      long var29 = 908159422116979072L;
      var7[var13] = this.Ե;
      boolean var30 = true;
      long var31 = 905908192517173454L;
      var7[2] = this.Ъ;
      var30 = true;
      long var33 = 908800038476354566L;
      var7[3] = this.Ӏ;
      var30 = true;
      long var35 = 907459392134734190L;
      var7[4] = this.ƴ;
      var30 = true;
      long var37 = 904947250991491648L;
      var7[5] = this.Ȧ;
      var13 = d<"f">(30726, 8320508667779043370L ^ var1);
      var30 = true;
      long var39 = 907492538467958951L;
      var7[var13] = this.ǰ;
      var13 = d<"f">(30914, 759060899702100207L ^ var1);
      var30 = true;
      long var41 = 905771295584242539L;
      var7[var13] = this.ӊ;
      var13 = d<"f">(8175, 5851966282490132416L ^ var1);
      var30 = true;
      long var43 = 908107567513573933L;
      var7[var13] = this.Ȃ;
      var13 = d<"f">(31013, 1227781995800744203L ^ var1);
      var30 = true;
      long var45 = 908463549596999060L;
      var7[var13] = this.ҵ;
      e<"I">(this, var7, 907594659580093604L, var1);
   }

   @Override
   public void onEnable() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_8D392C.a J
      // 003: ldc2_w 46169630042568
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w -4364649276107435445
      // 00b: lload 1
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_95FCAA.ǘ ()I
      // 011: istore 3
      // 012: aload 0
      // 013: astore 4
      // 015: iload 3
      // 016: ifne 099
      // 019: ldc2_w -4364874783994103164
      // 01c: lload 1
      // 01d: pop2
      // 01e: pop2
      // 01f: invokestatic java/awt/SystemTray.isSupported ()Z
      // 022: ifeq 051
      // 025: goto 035
      // 028: ldc2_w -4365207053525767608
      // 02b: lload 1
      // 02c: pop2
      // 02d: pop2
      // 02e: checkcast java/lang/Throwable
      // 031: invokestatic org/rusherhack/client/impl/Module_8D392C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 034: athrow
      // 035: ldc2_w -4365133631268177788
      // 038: lload 1
      // 039: pop2
      // 03a: pop2
      // 03b: getstatic org/rusherhack/client/impl/Module_8D392C.т Ljava/awt/TrayIcon;
      // 03e: ifnonnull 09a
      // 041: goto 051
      // 044: ldc2_w -4365207053525767608
      // 047: lload 1
      // 048: pop2
      // 049: pop2
      // 04a: checkcast java/lang/Throwable
      // 04d: invokestatic org/rusherhack/client/impl/Module_8D392C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 050: athrow
      // 051: aload 4
      // 053: ldc2_w -4366113330709033996
      // 056: lload 1
      // 057: pop2
      // 058: pop2
      // 059: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.toggle ()V
      // 05c: ldc2_w -4362851251123853185
      // 05f: lload 1
      // 060: pop2
      // 061: pop2
      // 062: invokestatic org/rusherhack/client/api/RusherHackAPI.getNotificationManager ()Lorg/rusherhack/client/api/system/INotificationManager;
      // 065: sipush 5505
      // 068: ldc2_w 1107891625485598026
      // 06b: lload 1
      // 06c: lxor
      // 06d: pop2
      // 06e: pop
      // 06f: ldc_w "Your OS does not support toast notifications"
      // 072: ldc2_w -4364146468799283222
      // 075: lload 1
      // 076: pop2
      // 077: pop2
      // 078: checkcast java/lang/String
      // 07b: ldc2_w -4367648719240444906
      // 07e: lload 1
      // 07f: pop2
      // 080: pop2
      // 081: checkcast java/lang/String
      // 084: invokeinterface org/rusherhack/client/api/system/INotificationManager.error (Ljava/lang/String;)V 2
      // 089: goto 099
      // 08c: ldc2_w -4365207053525767608
      // 08f: lload 1
      // 090: pop2
      // 091: pop2
      // 092: checkcast java/lang/Throwable
      // 095: invokestatic org/rusherhack/client/impl/Module_8D392C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 098: athrow
      // 099: return
      // 09a: ldc2_w -4365054808738226112
      // 09d: lload 1
      // 09e: pop2
      // 09f: pop2
      // 0a0: invokestatic java/awt/SystemTray.getSystemTray ()Ljava/awt/SystemTray;
      // 0a3: ldc2_w -4365133631268177788
      // 0a6: lload 1
      // 0a7: pop2
      // 0a8: pop2
      // 0a9: getstatic org/rusherhack/client/impl/Module_8D392C.т Ljava/awt/TrayIcon;
      // 0ac: ldc2_w -4364017520731901803
      // 0af: lload 1
      // 0b0: pop2
      // 0b1: pop2
      // 0b2: checkcast java/awt/TrayIcon
      // 0b5: invokevirtual java/awt/SystemTray.remove (Ljava/awt/TrayIcon;)V
      // 0b8: ldc2_w -4365054808738226112
      // 0bb: lload 1
      // 0bc: pop2
      // 0bd: pop2
      // 0be: invokestatic java/awt/SystemTray.getSystemTray ()Ljava/awt/SystemTray;
      // 0c1: ldc2_w -4365133631268177788
      // 0c4: lload 1
      // 0c5: pop2
      // 0c6: pop2
      // 0c7: getstatic org/rusherhack/client/impl/Module_8D392C.т Ljava/awt/TrayIcon;
      // 0ca: ldc2_w -4366344610912905120
      // 0cd: lload 1
      // 0ce: pop2
      // 0cf: pop2
      // 0d0: checkcast java/awt/TrayIcon
      // 0d3: invokevirtual java/awt/SystemTray.add (Ljava/awt/TrayIcon;)V
      // 0d6: return
      // 0d7: astore 0
      // 0d8: aload 4
      // 0da: ldc2_w -4362617281734405168
      // 0dd: lload 1
      // 0de: pop2
      // 0df: pop2
      // 0e0: invokevirtual org/rusherhack/client/api/feature/module/Module.getLogger ()Lorg/rusherhack/core/logging/ILogger;
      // 0e3: sipush 11918
      // 0e6: ldc2_w 5691954758069503576
      // 0e9: lload 1
      // 0ea: lxor
      // 0eb: pop2
      // 0ec: pop
      // 0ed: ldc_w "Failed to add tray icon"
      // 0f0: ldc2_w -4364736402905921336
      // 0f3: lload 1
      // 0f4: pop2
      // 0f5: pop2
      // 0f6: checkcast java/lang/String
      // 0f9: bipush 5
      // 0fa: bipush 2
      // 0fb: ishr
      // 0fc: dup
      // 0fd: dup
      // 0fe: pop2
      // 0ff: anewarray 115
      // 102: bipush 1
      // 103: dup
      // 104: pop2
      // 105: dup
      // 106: bipush 3
      // 107: bipush 2
      // 108: ishr
      // 109: bipush 1
      // 10a: dup
      // 10b: pop2
      // 10c: aload 0
      // 10d: aastore
      // 10e: ldc2_w -4367927844911602197
      // 111: lload 1
      // 112: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_8D392C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: aload 4
      // 119: ldc2_w -4366113330709033996
      // 11c: lload 1
      // 11d: pop2
      // 11e: pop2
      // 11f: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.toggle ()V
      // 122: return
   }

   @Subscribe
   private void Զ(EventNotification param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_8D392C.a J
      // 003: ldc2_w 71832831783522
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -2825955804394395366
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_95FCAA.Ӆ ()I
      // 011: istore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 1
      // 018: ldc2_w -2827607872900031207
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/client/impl/Module_8D392C.ʚ Lorg/rusherhack/core/setting/BooleanSetting;
      // 021: ldc2_w -2819280113914526441
      // 024: lload 2
      // 025: pop2
      // 026: pop2
      // 027: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 02a: checkcast java/lang/Boolean
      // 02d: ldc2_w -2827974799048231187
      // 030: lload 2
      // 031: pop2
      // 032: pop2
      // 033: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 036: iload 4
      // 038: ifeq 092
      // 03b: ifeq 100
      // 03e: goto 04e
      // 041: ldc2_w -2827763615226973726
      // 044: lload 2
      // 045: pop2
      // 046: pop2
      // 047: checkcast java/lang/Throwable
      // 04a: invokestatic org/rusherhack/client/impl/Module_8D392C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 04d: athrow
      // 04e: aload 1
      // 04f: iload 4
      // 051: ifeq 0d3
      // 054: goto 064
      // 057: ldc2_w -2827763615226973726
      // 05a: lload 2
      // 05b: pop2
      // 05c: pop2
      // 05d: checkcast java/lang/Throwable
      // 060: invokestatic org/rusherhack/client/impl/Module_8D392C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 063: athrow
      // 064: ldc2_w -2828115180681345441
      // 067: lload 2
      // 068: pop2
      // 069: pop2
      // 06a: getfield org/rusherhack/client/impl/Module_8D392C.ė Lorg/rusherhack/core/setting/BooleanSetting;
      // 06d: ldc2_w -2819280113914526441
      // 070: lload 2
      // 071: pop2
      // 072: pop2
      // 073: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 076: checkcast java/lang/Boolean
      // 079: ldc2_w -2827974799048231187
      // 07c: lload 2
      // 07d: pop2
      // 07e: pop2
      // 07f: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 082: goto 092
      // 085: ldc2_w -2827763615226973726
      // 088: lload 2
      // 089: pop2
      // 08a: pop2
      // 08b: checkcast java/lang/Throwable
      // 08e: invokestatic org/rusherhack/client/impl/Module_8D392C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 091: athrow
      // 092: ifne 0d2
      // 095: aload 0
      // 096: ldc2_w -2820326775540369342
      // 099: lload 2
      // 09a: pop2
      // 09b: pop2
      // 09c: invokevirtual org/rusherhack/client/api/events/client/internal/EventNotification.getType ()Lorg/rusherhack/core/notification/NotificationType;
      // 09f: ldc2_w -2825446631034132277
      // 0a2: lload 2
      // 0a3: pop2
      // 0a4: pop2
      // 0a5: getstatic org/rusherhack/core/notification/NotificationType.INFO Lorg/rusherhack/core/notification/NotificationType;
      // 0a8: ldc2_w -2827501156358403796
      // 0ab: lload 2
      // 0ac: pop2
      // 0ad: pop2
      // 0ae: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 0b1: ifeq 0d2
      // 0b4: goto 0c4
      // 0b7: ldc2_w -2827763615226973726
      // 0ba: lload 2
      // 0bb: pop2
      // 0bc: pop2
      // 0bd: checkcast java/lang/Throwable
      // 0c0: invokestatic org/rusherhack/client/impl/Module_8D392C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0c3: athrow
      // 0c4: return
      // 0c5: ldc2_w -2827763615226973726
      // 0c8: lload 2
      // 0c9: pop2
      // 0ca: pop2
      // 0cb: checkcast java/lang/Throwable
      // 0ce: invokestatic org/rusherhack/client/impl/Module_8D392C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0d1: athrow
      // 0d2: aload 1
      // 0d3: aload 0
      // 0d4: ldc2_w -2825772883670293910
      // 0d7: lload 2
      // 0d8: pop2
      // 0d9: pop2
      // 0da: invokevirtual org/rusherhack/client/api/events/client/internal/EventNotification.getText ()Lnet/minecraft/class_2561;
      // 0dd: ldc2_w -2826723513919867356
      // 0e0: lload 2
      // 0e1: pop2
      // 0e2: pop2
      // 0e3: invokeinterface net/minecraft/class_2561.getString ()Ljava/lang/String; 1
      // 0e8: ldc2_w -2828136229405509615
      // 0eb: lload 2
      // 0ec: pop2
      // 0ed: pop2
      // 0ee: checkcast java/lang/String
      // 0f1: invokestatic org/rusherhack/client/api/utils/ChatUtils.stripFormatting (Ljava/lang/String;)Ljava/lang/String;
      // 0f4: ldc2_w -2827893881749896834
      // 0f7: lload 2
      // 0f8: pop2
      // 0f9: pop2
      // 0fa: checkcast java/lang/String
      // 0fd: invokevirtual org/rusherhack/client/impl/Module_8D392C.Ƿ (Ljava/lang/String;)V
      // 100: return
   }

   static {
      long var20 = a ^ 39507842364466L;
      b();
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var20 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)((int)(var20 << var12 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[33];
      int var16 = 0;
      String var15 = "k\u0013nöUI\u0086\u008dKÔË.q»»\u0016Þf·\u0007\u0083\u0002Ò\u001fJÌ(`lýH\u009b\u0003.+\u008d:Óc7øN\u0098!ÏÙ2¥8\u0003zÖøü¡,ØÓû «\u0081»\u0015\u001cY\u0012H¿\u001eùÎ¯\u000bEð\u000eÍÅ^we¿íò6ÿ$Ñ\u008b½µõìB?\u0015ÕÝÉ\u000fz®ûï sýB]B\u000e\u0001Ä\u0012Ý\u0006xg1ç¦¬a{ÂAÜÐâé\u0018ýÙk\u0099E\u000ePtË\u0004ñK\u001c>\fxÇN³¿\u0007*RQ\"¬ðqsvC\"Æ ¦\u009a¾\u008e¡/ÝD?4\u0014GºÒû\\\u001e\u0083Lû]Ç\u001717¬Â\u0084Cð\u0083\u0005:^V\u0015°½_ã\u0094Þ\u009bä9rñ¨4-Û)\u001f\u0010ZË94ÅÈ>\u0017\u008bDª\u0088@\u0085¼Ê8 \u0090¥ÿ·\u0080õ\u0090½a Z\u0089I1Í\u001dË®\u0092P»èpÔua6Å\u0099ï\u0000\u001cóì >a;!¶+ÏE\u0018\u0093[\u009eeÉ0ãÄ[>¦P¬TSÑµ\u001aùD!Ãé`\u0015=áé\u0087'Ïh\u001dò&) ¿^H²V\u0010#\u0094Ã\u008f\"Oö`Z;\u009b\u0083Y4G9-El´\u00826%§ü+¿*T \u001b\u009dvVc®S¾Tù8\u001f(â\u009f]5Áü\u0010«'ËÕx'ñ¶A\u009d9³Ö#\u0098\u0091\u0010¾Ñn\"GÄa2eÏ\u0095F.°\u0083å \u001aR\u0088A#\u000feMôP`\u0092«½ÍÆ9a[(\u008b\u0092\u00ad\\ñ\"0 f~Ñq\u0018pD·Å,RÆß|§\u0098Ù¹\u0085X\u0083.ÉC\u0007çÐ#@ \u0017lñ{p\\¿y+°BºqUïæ5\u001a&Fx\u0003\u001fsß<\u00adÕOx·\u0002\u0010\u0089ð\u0098Á \u0081|\u0090\u0086JÔÔÔ\u009dÕà0'îüp\fîRZ¥\u001dÙÖÚ®}ç6-Í\t\u0005îoÔÅúã2\u008d,iìÂ\u0004\u001b^©ò\u0005hq§\u001dIwÐ4q ¯y¡\u0087Î:ÁWÁ²\u0099\u001aµ7\u001bRã\u0085r}E\u0006Ü\u0084zø\u0002ÝX«Qª@ð®¹\u0016*\u009dãhÑ\u008f¯ö= ÷òFò\u0000ïÕ¯º8Õv\u0088\\\u0083ÅIa^\u009cãä,ÕwnÛë¦ha°Ì\t3-AV\"äÝÇþî§\u008c\u0095Ç\u001bH\u0018\u0086¤g\u0000#åW \u0003-_\u009d(\u0093¬j<\u007f«*\u0015ê³\"\u0018e«\u000fÕB^Ûi[Z\u0004\u0092\u0090\u001f9s·2wÅ/(¥\n0ÄÔõÓ$\u009f\u001f\f\u0096\u009c\u007f\"Îeëf\u00063\u008e\u008c\u0099\u00986`·'¢í)»ÓP:ó¢ºÂï?Û\u009d¨»[Të\u0093±PQ:±{\fÓhw®þ\u0083¥\u0080\u0086\u001dõ\"\u0085=5³Ö\u008dÍpng{?\u008aKÛ94\u009bBµª\u0090Wº¿Ó\u0096p|ÇØ¶\u001bÒ³£d\u008f½²¥æWæÏ÷{âL(Ñèüºq\u009cÞQ}À=U\t\u0010\n\u008d\u0013Æ\"\u008eÛ\u008d\u000b/'@\u0005R³Ì(UA\u0011ÄÙ°!R\u008f\u0014&@-§G&U\u0085+'È\u0098ëe\u0017Û\u001dn1JT÷\u0089Ôm&)xÁ\u0084(W\u0018\u0014Ôiè3/ßÔÀüÔ\u007fMÆ\u0001\u0006ßýi*ÖlÕ¤\u00ad\u000f\u0098\u0007ø½pá·ÏH°\fÒ\u0018·]ÏN]w\u0002¸Ü~³\u0098$\u0015y_Ï^%\u0089õSï\u00828ü\u001f\u000f&m#Ä¿Ø\u0001\u0090A\u0088çÛ|°I\u0097`>(È\u0080j\u008f=ÛUóþeZ\u0089Û\u0002*\u0092ýí\u0097(9çJr\u001fÏ²`,\u0007àJèS\u0018VZ\"\u008bx³\u008bkVîÜ¼¨Ø\u00902ú<\u0018\u001c\u0001Q#þ\u00101Z\u0087L%:Ø¹5¥Ä2{7è5\u0010÷Î{{RöþÃ\u0015Ö!yµ\u009aH\u009f(.\u0094H\u001cÑâ%ÚÚê\u008fþï%3è\u0004\u0094°þtm`È\u0098²Ó)+sÏ\u009a=)(j\u0080{ Ï Ãî¨Qk\u0001?Xå\u0018¾N.áí\b8\u0083\u008c¼ìp÷ç]ª\u0093k\u0002+nõ(\u008b\u0088\u0018sOn\u009dWÛO×Ë\u0002{+\u000bSñ\u0013É¶qS\r\u0091\fW¦×ªÃJkÈ2\u0014±)iú";
      int var17 = "k\u0013nöUI\u0086\u008dKÔË.q»»\u0016Þf·\u0007\u0083\u0002Ò\u001fJÌ(`lýH\u009b\u0003.+\u008d:Óc7øN\u0098!ÏÙ2¥8\u0003zÖøü¡,ØÓû «\u0081»\u0015\u001cY\u0012H¿\u001eùÎ¯\u000bEð\u000eÍÅ^we¿íò6ÿ$Ñ\u008b½µõìB?\u0015ÕÝÉ\u000fz®ûï sýB]B\u000e\u0001Ä\u0012Ý\u0006xg1ç¦¬a{ÂAÜÐâé\u0018ýÙk\u0099E\u000ePtË\u0004ñK\u001c>\fxÇN³¿\u0007*RQ\"¬ðqsvC\"Æ ¦\u009a¾\u008e¡/ÝD?4\u0014GºÒû\\\u001e\u0083Lû]Ç\u001717¬Â\u0084Cð\u0083\u0005:^V\u0015°½_ã\u0094Þ\u009bä9rñ¨4-Û)\u001f\u0010ZË94ÅÈ>\u0017\u008bDª\u0088@\u0085¼Ê8 \u0090¥ÿ·\u0080õ\u0090½a Z\u0089I1Í\u001dË®\u0092P»èpÔua6Å\u0099ï\u0000\u001cóì >a;!¶+ÏE\u0018\u0093[\u009eeÉ0ãÄ[>¦P¬TSÑµ\u001aùD!Ãé`\u0015=áé\u0087'Ïh\u001dò&) ¿^H²V\u0010#\u0094Ã\u008f\"Oö`Z;\u009b\u0083Y4G9-El´\u00826%§ü+¿*T \u001b\u009dvVc®S¾Tù8\u001f(â\u009f]5Áü\u0010«'ËÕx'ñ¶A\u009d9³Ö#\u0098\u0091\u0010¾Ñn\"GÄa2eÏ\u0095F.°\u0083å \u001aR\u0088A#\u000feMôP`\u0092«½ÍÆ9a[(\u008b\u0092\u00ad\\ñ\"0 f~Ñq\u0018pD·Å,RÆß|§\u0098Ù¹\u0085X\u0083.ÉC\u0007çÐ#@ \u0017lñ{p\\¿y+°BºqUïæ5\u001a&Fx\u0003\u001fsß<\u00adÕOx·\u0002\u0010\u0089ð\u0098Á \u0081|\u0090\u0086JÔÔÔ\u009dÕà0'îüp\fîRZ¥\u001dÙÖÚ®}ç6-Í\t\u0005îoÔÅúã2\u008d,iìÂ\u0004\u001b^©ò\u0005hq§\u001dIwÐ4q ¯y¡\u0087Î:ÁWÁ²\u0099\u001aµ7\u001bRã\u0085r}E\u0006Ü\u0084zø\u0002ÝX«Qª@ð®¹\u0016*\u009dãhÑ\u008f¯ö= ÷òFò\u0000ïÕ¯º8Õv\u0088\\\u0083ÅIa^\u009cãä,ÕwnÛë¦ha°Ì\t3-AV\"äÝÇþî§\u008c\u0095Ç\u001bH\u0018\u0086¤g\u0000#åW \u0003-_\u009d(\u0093¬j<\u007f«*\u0015ê³\"\u0018e«\u000fÕB^Ûi[Z\u0004\u0092\u0090\u001f9s·2wÅ/(¥\n0ÄÔõÓ$\u009f\u001f\f\u0096\u009c\u007f\"Îeëf\u00063\u008e\u008c\u0099\u00986`·'¢í)»ÓP:ó¢ºÂï?Û\u009d¨»[Të\u0093±PQ:±{\fÓhw®þ\u0083¥\u0080\u0086\u001dõ\"\u0085=5³Ö\u008dÍpng{?\u008aKÛ94\u009bBµª\u0090Wº¿Ó\u0096p|ÇØ¶\u001bÒ³£d\u008f½²¥æWæÏ÷{âL(Ñèüºq\u009cÞQ}À=U\t\u0010\n\u008d\u0013Æ\"\u008eÛ\u008d\u000b/'@\u0005R³Ì(UA\u0011ÄÙ°!R\u008f\u0014&@-§G&U\u0085+'È\u0098ëe\u0017Û\u001dn1JT÷\u0089Ôm&)xÁ\u0084(W\u0018\u0014Ôiè3/ßÔÀüÔ\u007fMÆ\u0001\u0006ßýi*ÖlÕ¤\u00ad\u000f\u0098\u0007ø½pá·ÏH°\fÒ\u0018·]ÏN]w\u0002¸Ü~³\u0098$\u0015y_Ï^%\u0089õSï\u00828ü\u001f\u000f&m#Ä¿Ø\u0001\u0090A\u0088çÛ|°I\u0097`>(È\u0080j\u008f=ÛUóþeZ\u0089Û\u0002*\u0092ýí\u0097(9çJr\u001fÏ²`,\u0007àJèS\u0018VZ\"\u008bx³\u008bkVîÜ¼¨Ø\u00902ú<\u0018\u001c\u0001Q#þ\u00101Z\u0087L%:Ø¹5¥Ä2{7è5\u0010÷Î{{RöþÃ\u0015Ö!yµ\u009aH\u009f(.\u0094H\u001cÑâ%ÚÚê\u008fþï%3è\u0004\u0094°þtm`È\u0098²Ó)+sÏ\u009a=)(j\u0080{ Ï Ãî¨Qk\u0001?Xå\u0018¾N.áí\b8\u0083\u008c¼ìp÷ç]ª\u0093k\u0002+nõ(\u008b\u0088\u0018sOn\u009dWÛO×Ë\u0002{+\u000bSñ\u0013É¶qS\r\u0091\fW¦×ªÃJkÈ2\u0014±)iú"
         .length();
      char var14 = '0';
      int var26 = -1;

      label62:
      while (true) {
         String var27 = var15.substring(++var26, var26 + var14);
         int var10001 = -1;

         while (true) {
            byte[] var19 = var11.doFinal(var27.getBytes("ISO-8859-1"));
            String var45 = a(var19).intern();
            switch (var10001) {
               case 0:
                  var18[var16++] = var45;
                  if ((var26 += var14) >= var17) {
                     b = var18;
                     c = new String[33];
                     i = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var20 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var20 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[5];
                     int var3 = 0;
                     String var4 = "wbFr¯g\u009f\u0003~o\u007f\u009d'Ê»\u009cÅüÔ<°E\\Ø";
                     int var5 = "wbFr¯g\u009f\u0003~o\u007f\u009d'Ê»\u009cÅüÔ<°E\\Ø".length();
                     byte var2 = 0;

                     label44:
                     while (true) {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        long[] var30 = var6;
                        var10001 = var3++;
                        long var49 = ((long)var7[0] & 255L) << 56
                           | ((long)var7[1] & 255L) << 48
                           | ((long)var7[2] & 255L) << 40
                           | ((long)var7[3] & 255L) << 32
                           | ((long)var7[4] & 255L) << 24
                           | ((long)var7[5] & 255L) << 16
                           | ((long)var7[6] & 255L) << 8
                           | (long)var7[7] & 255L;
                        byte var58 = -1;

                        while (true) {
                           long var8 = var49;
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
                           long var65 = ((long)var10[0] & 255L) << 56
                              | ((long)var10[1] & 255L) << 48
                              | ((long)var10[2] & 255L) << 40
                              | ((long)var10[3] & 255L) << 32
                              | ((long)var10[4] & 255L) << 24
                              | ((long)var10[5] & 255L) << 16
                              | ((long)var10[6] & 255L) << 8
                              | (long)var10[7] & 255L;
                           switch (var58) {
                              case 0:
                                 var30[var10001] = var65;
                                 if (var2 >= var5) {
                                    f = var6;
                                    g = new Integer[5];
                                    long var40 = -2408893611620227714L;
                                    т = null;

                                    try {
                                       long var60 = -2406565159455982820L;
                                       ClassLoader var54 = Module_8D392C.class.getClassLoader();
                                       short var61 = 2179;
                                       var65 = 5662714498585525694L ^ var20;
                                       var65 = -2407352882054654670L;
                                       String var62 = "rusherhack/graphics/rh-head_16x16.png";
                                       var65 = -2406091739797279584L;
                                       InputStream var55 = var54.getResourceAsStream(var62);
                                       long var63 = -2409298531465490415L;
                                       BufferedImage var56 = ImageIO.read(var55);
                                       short var64 = 15496;
                                       var65 = 1617035226617465264L ^ var20;
                                       TrayIcon var33 = new TrayIcon(var56, "rusherhack", new PopupMenu());
                                       long var43 = -2408893611620227714L;
                                       т = var33;
                                       return;
                                    } catch (Throwable var23) {
                                       long var31 = -2407630391797201163L;
                                       Logger var32 = C_D4316F.Ԥ;
                                       short var41 = 8510;
                                       long var51 = 5343832481210881043L ^ var20;
                                       long var52 = -2407906293861031408L;
                                       String var42 = "Failed to setup tray icon";
                                       int var66 = 4 ^ 5;
                                       Object[] var53 = new Object[4 ^ 5];
                                       boolean var67 = true;
                                       int var68 = 3 ^ 3;
                                       boolean var10006 = true;
                                       var53[var68] = var23;
                                       e<"I">(var32, var42, var53, -2407162080264407023L, var20);
                                       return;
                                    }
                                 }
                                 break;
                              default:
                                 var30[var10001] = var65;
                                 if (var2 < var5) {
                                    continue label44;
                                 }

                                 var4 = "*é\u0080é\u001c\u0010!\u0007°\\R¾¨\u001ap~";
                                 var5 = "*é\u0080é\u001c\u0010!\u0007°\\R¾¨\u001ap~".length();
                                 var2 = 0;
                           }

                           byte var39 = var2;
                           var2 += 8;
                           var7 = var4.substring(var39, var2).getBytes("ISO-8859-1");
                           var30 = var6;
                           var10001 = var3++;
                           var49 = ((long)var7[0] & 255L) << 56
                              | ((long)var7[1] & 255L) << 48
                              | ((long)var7[2] & 255L) << 40
                              | ((long)var7[3] & 255L) << 32
                              | ((long)var7[4] & 255L) << 24
                              | ((long)var7[5] & 255L) << 16
                              | ((long)var7[6] & 255L) << 8
                              | (long)var7[7] & 255L;
                           var58 = 0;
                        }
                     }
                  }

                  var14 = var15.charAt(var26);
                  break;
               default:
                  var18[var16++] = var45;
                  if ((var26 += var14) < var17) {
                     var14 = var15.charAt(var26);
                     continue label62;
                  }

                  var15 = "\u008b\u001e\u001aI\u0016ü\u0088R\u008eóª\u0019³e²þ^\u0085KÏtË«ãäÝæ¥S\u0088\"Ýìn-U²æÉ± å± UøU- \u001aó\u008f\u001b\u0007\u009aõº««\u0018Þ'£ê\u008d`/æ^W\u0013\u0015µ¬Zé×\u0019Íù,";
                  var17 = "\u008b\u001e\u001aI\u0016ü\u0088R\u008eóª\u0019³e²þ^\u0085KÏtË«ãäÝæ¥S\u0088\"Ýìn-U²æÉ± å± UøU- \u001aó\u008f\u001b\u0007\u009aõº««\u0018Þ'£ê\u008d`/æ^W\u0013\u0015µ¬Zé×\u0019Íù,"
                     .length();
                  var14 = '0';
                  var26 = -1;
            }

            var27 = var15.substring(++var26, var26 + var14);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 11187;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_8D392C", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_8D392C" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 9389;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_8D392C", var14);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_8D392C" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 29;
               case 1 -> 6;
               case 2 -> 13;
               case 3 -> 16;
               case 4 -> 8;
               case 5 -> 33;
               case 6 -> 60;
               case 7 -> 45;
               case 8 -> 15;
               case 9 -> 44;
               case 10 -> 5;
               case 11 -> 17;
               case 12 -> 32;
               case 13 -> 1;
               case 14 -> 47;
               case 15 -> 23;
               case 16 -> 57;
               case 17 -> 3;
               case 18 -> 46;
               case 19 -> 28;
               case 20 -> 39;
               case 21 -> 63;
               case 22 -> 19;
               case 23 -> 30;
               case 24 -> 22;
               case 25 -> 26;
               case 26 -> 51;
               case 27 -> 11;
               case 28 -> 53;
               case 29 -> 41;
               case 30 -> 56;
               case 31 -> 62;
               case 32 -> 27;
               case 33 -> 34;
               case 34 -> 21;
               case 35 -> 4;
               case 36 -> 9;
               case 37 -> 58;
               case 38 -> 61;
               case 39 -> 7;
               case 40 -> 0;
               case 41 -> 43;
               case 42 -> 55;
               case 43 -> 52;
               case 44 -> 36;
               case 45 -> 31;
               case 46 -> 37;
               case 47 -> 10;
               case 48 -> 25;
               case 49 -> 59;
               case 50 -> 49;
               case 51 -> 50;
               case 52 -> 48;
               case 53 -> 38;
               case 54 -> 54;
               case 55 -> 42;
               case 56 -> 18;
               case 57 -> 12;
               case 58 -> 2;
               case 59 -> 40;
               case 60 -> 20;
               case 61 -> 35;
               case 62 -> 14;
               default -> 24;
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
      j[0] = "\u001d\u007fMx\u000bz\u0001eO$\u0011n\u0011f\u00045\u0016}\u0017#_\"\u0010c\u0001#z7\u0010}";
      j[1] = "\u001b<>\u001e>\u0015\u00103/QC\r\u00034&\u0018";
      j[2] = "*\n)oxJ*\n>3tE0A>-tP70ju#";
      j[3] = int.class;
      k[3] = "java/lang/Integer";
      j[4] = "LX\u0004\u0003-\u0000PB\u0006_7\u0014@AMN3\u001cFD\u0017\u0003>\u0005J\u0004\u0016Y6\u0019P\u0004\fO5\u0010@^\u0010\u0003\u001b\u001cNO\r^6\u001aM";
      j[5] = boolean.class;
      k[5] = "java/lang/Boolean";
      j[6] = "F\u0003Juk3F\u0003])g<\\H]7g)[9\to5c";
      j[7] = "u<~9v\u0016u<iez\u0019owi{z\fh\u00068\"-N";
      j[8] = "Oq6nwEOq!2{JU:!,{_RKwy*\u0018";
      j[9] = "vC\u0010)Q\u0013vC\u0007u]\u001cl\b\u0007k]\tkyW6\f";
      j[10] = "@\u0015zT[5@\u0015m\bW:Z^m\u0016W/]/6K\u0002o";
      j[11] = "\u0005\bNi/G\u0019\u0012L55S\t\u0011\u0007$2@\u000fTZ\")F\u0003\u0014Ni\u000eW\u001e\u000e@):";
      j[12] = "xh+5$zsg:zEtxl> ";
      j[13] = "T\u001cJzZiH\u0006H&@}X\u0005\u00037Du^\u0000YzIlR@X ApH@d:XiO,X=Dx^\u001c";
      j[14] = "|E\rR\f&`_\u000f\u000e\u00162p\\D\u001f\u0012:vY\u001eR\u0017>c[DՏ";
      j[15] = "\b,>\u0015A\u0018\u00146<I[\f\u00045wX\\\u001f\u0002p*^G\u0019\u000e0>\u0015q\u0002\b2<Z]>\u0002*-R]\n";
      j[16] = "\u0004%i\u0015S0\u0018?kII$\b< XM,\u000e9z\u0015H(\u001b; ͇";
      j[17] = "i&9\f\u0005bu<;P\u001fve?pA\u001b~c:*\f\u0016goz;T\u0012yr'pL\u0012cq;,IYRp10V've?;V";
      j[18] = "MJ\u0019\u0000OoMJ\u000e\\C`W\u0001\u000eBCuPp_\u001b\u001b0";
      j[19] = void.class;
      k[19] = "java/lang/Void";
      j[20] = "\u007f0ezF&t?t5*%z=vz\u0006";
      j[21] = "\br7sa\u001a\u0003}&<\u001b\u001e\u0010|6s-\u001a\u0007";
      j[22] = "\u000fc\u0015G&}\u0004l\u0004\bKy\u0004p0Cyd\u0000l\u0000C";
      j[23] = "\n_V\u001fg=\u0016ETC})\u0006F\u001fRy!\u0000CE\u001ft8\f\u0003v]z*\u0004AB";
      j[24] = "![\u0011CA#=A\u0013\u001f[7-BX\u000e_?+G\u0002CR&'\u0007\u0013\u001bV8:ZX\u000e_?+G\u0002CZ8:L\u0004\u0003R:`l\u0000\b]\"\u0000F\u0002\u0004U?-H\u0002\u0004\\8";
      j[25] = "r\u001b=\" Xn\u0001?~:L~\u0002to=_xG4c&D{\u00009m&Dr\u0007tB=Yt\u000f3o3Yt\u00064X+]x";
      j[26] = "VK+\u00013aJQ)])uZRbL-}\\W8\u0001 dP\u00179[(xJ\u0017\u000fG `lM%C2";
      j[27] = "Bzu\u0007nr_o-22rQR`\t.";
      j[28] = "4F\u0012?}\u0016)SJ\n!\u0016'n\u00071=S\u0013B\u0017-2\u0010;s\u001d.6";
      j[29] = "c\\\u0006ZnQ\u007fF\u0004\u0006tEoEO\u0017pMi@\u0015Z}Te\u0000\u0004\u0002yJx]O\u0017pMi@\u0015ZYRi@\u0015%iMx";
      j[30] = "ID+\u0018u)U^)Do=E]bUk5CX8\u0018f,O\u0018)@b2REbUk5CX8\u0018B*CX8gr5R\u0012\u001eSf/IX";
      j[31] = ",\u001c@&(P1\t\u0018\u0014\u007fB2\u0018[\u0013tP?";
      j[32] = "N/\u001e \nHR5\u001c|\u0010\\B6Wm\u0017ODs\u0015a\u001fZH3\u001e 1qN:";
      j[33] = "e6F.Mt\u0010\u0016M!\\;q\u0018F*Xa\u0005";
      j[34] = "\u001c)*,ma\u00003(pwu\u00100cas}\u001659,~d\u001au+g~`\u0006)(,r{\u0017.!g1Y\u001c?8nz";
      j[35] = "-\r`\u000f\u0015\u001e1\u0017bS\u000f\n!\u0014)B\b\u0019'QkN\u0000\f+\u0011`\u000f.'-\u0018`D\u0015";
      j[36] = "h8)mQ\u001ft\"+1K\u000bd!` O\u0003b$:mB\u001and=:P\u001eb'`\nm\u0005s#(*@\u000bs#!-n\u000bi+)&Q";
      j[37] = "\u007fu\u0002\u000f=\u001cco\u0000S'\bslKB#\u0000ui\u0011\u000f.\u0019y)7T<\u0001uu-@,\u0002QW,";
      j[38] = "I^\u000e\u0011eiUD\fM\u007f}EGG\\{uCB\u001d\u0011vlO\u0002\u000fZvhS^\f\u0011zsBY\u0005Z9HIK\u000eSr}D@\frxxS@\f";
      j[39] = "\u000egf@\r\\\u0005hw\u000f`\\\u0005ucmLQ\u0000cb";
      j[40] = "\u0011\"\\@\u0005u\u0014mcO[i\u000f\u0010^SN}\u0016";
      j[41] = "<\u0007;\u000bN\u0005 \u001d9WT\u00110\u001erFP\u00196\u001b(\u000bѣ";
      j[42] = "p{\f[\u0003\u001cla\u000e\u0007\u0019\b|bE\u0016\u001e\u001bz'\u0007\u001a\u0016\u000evg\f[=\u0006xn\u000e\u0007";
      j[43] = "s\u001f(lLjx\u00109#!jx\r-";
      j[44] = "\u000f%P\u0018\u001dW\f)G\u001e\u0000\u0010\njo\u0014\u0004\u001e\u0000\ri";
      j[45] = "N%HbP\u000eS0\u0010j\u0013\u000eC!\u0010A\u000b\tB!Lf\u001a&I%Yf";
      j[46] = "2EqTcW2Ef\boX(\u000ef\u0016oM/\u007f4L;\t";
      j[47] = "\n:\u001c\"F\u0001\u0016 \u001e~\\\u0015\u0006#UoX\u001d\u0000&\u000f\"]\u0019\u0015$UiB\u0011\u000b<\b\"S\u0015\b-UĲ";
      j[48] = "BU&:*Zkl: (\u0006qx*#c\u0017vk,f>\u0011mm &*ZJ|=<$\u001a~\"";
      j[49] = "-s\u0012b}\u00141i\u0010>g\u0000!j[/c\b'o\u0001bn\u0011+/\u0013)n\u00157s\u0010bb\u000e&t\u0019)!,-e\u0000 j\"#u\u0010+`\u0013;";
      j[50] = "\u0011\u001ar{`Sd:ytq\u001c\u0019\"jsxUq";
      j[51] = "B\u000e)3Hgk75)J;q#%*\u0001*v0#o\\,m6//HgJ'25F'~y";
      j[52] = "TAs\u0007,0\n\\y\u0001\u0017i\u0000O\u007fX{[P\r%\u000f\u00176PSyG'rRY!?";
      j[53] = "\u001aw:%Ca\u001c-t$>o\u00174\u00183Fmz(( E|\u0019$|+\u000e\u0000";
      j[54] = "\u000b5mr\u001dqAi`kr,KNwg\u001e \\\n+p\u001c+\\4/g\u0002&0";
      j[55] = "\"H;\u0018{?\u007f\u001cl\u0012\u0007?~\u001c\f_m\r\u007f\f+Ca9ip%M:2b\u00195\u0012b'\u0012\u001c.M|/|\u000f1\u001bvV";
      j[56] = "Ou\re\u0019M\u0001|S8bA\u001cqU?\u000esH0\u000bib\u001f\u000fcS4\\\u001b\u0018}^X";
      j[57] = "zVZ:^\"=\nU1d0\"WC\u000f]a{\r;bY;#J\u000b&[1{2";
      j[58] = "l\u001aSudz1N\u0004\u007f\u0018|1^a&|n1\"\u000f?i)3D\u00005)s\\";
      j[59] = "?>*\u001dn>0%5\u0019R\u0015\u000f\u0001\u0004{#4+<s\u0015,/48";
      j[60] = "d\t(h-Em\u0013i(O\u0012q\u0013\u001223\u001cr\u000e?<3\u001c{\t\u0011<)\u0014s\u0002.U7\u0016y\u0013%'t\r~\u0016T";
      j[61] = "lmnT~\n>u.UBț]|)\t#\b<zy[>";
      j[62] = "\u0005t\u0011U-E\u00004P\u0015\u0010\u0017\u0002xt\u0002{\u001b\u0002x,\u0000k\u0015\u001fuA\u0001p\u0001\u000b\u0004";
      j[63] = "H\nB\u0010\u000ek\u0011\u0012\u001f\u0016voC\u000b>\t\u0019oC\rz\t\u0006aB\u0019E\u0010KiDw";
      j[64] = ",%\u0006\t\u0017(~=F\b+Ǩ\u001dgE\n\u0012gd#ES\u0017\u0017q'\u0015\u0014Ryb8C\u001e+";
      j[65] = "X\u001d!YRzP\u0018.\u0004+aRA.\u000fBmkO.\u001fF\u000b\u000eX$\u0004G5\nO:\t+";
      j[66] = "c\u0018!N\u0003/1\u0000aO?yR\u000e-R\u0003l+\\0DX\u0010?\u0013'\u0014Cim\u000e1O?";
      j[67] = "\u001b]nB\bsIE.C4І*Gc\u0014\u0005sI]mJH";
      j[68] = "a\u00119lJKn\u0015&k)S|T;kgOzK3oUIfAZ*\u0016M9^#n\u0016\u0014<.c,L\u0011pW',\u0015\u0014\u0000";
      j[69] = "\u000b`OG\u001c[Jo\u0014@~\u001b\u001boF \u0005\\\u001dlEGE\u0005\u0012z*^\u001aP\u001c9C]\u0014\u0002G\u0006";
      j[70] = "\\\u001cSC_p\u000e\u0004\u0013Bcҍm\r\u0014\u001e\u0002r\f\u000bDL\u001f";
      j[71] = "k\u0005\u0011\t6d9\u001dQ\b\nńZ\u0014VTkf;\u0012\u0006\u0006v";
      j[72] = "1UVmS\ncM\u0016loЗ\u0000D\u00110\u000e\baBAb\u0013";
      j[73] = "+/\u0016(Mh#*\u0019u4g/p\u0000~swF/\u0003}Rux+\u0014c_\u0019+/\u0016(Mh#*\u0019u4";
      j[74] = "\u007f11?[\u001atir%5+[\u0019\fFW\fg.%6\\T$4";
      j[75] = "ZCo\u000e+u\u001eC6\u000b[p\u00048mH6v(\u0015qZ[5\\\u00193G\"q\\@67";
      j[76] = "\b\u0007\ri7wZ\u001fMh\u000b˚9\u0016J4juX\u0010\u001afw";
      j[77] = "\u001a%|N\u000b\u001dS,vAv\b\u00041w\u001a\u001bt\u000f'w\u0005\u000f\u001a\u001c8!\u000fv";
      j[78] = "\u000e\u0016\u007f\u0013\u001aCJ\u0016&\u0016jAK@`V\u0011eVUz*S\u0005R\u0010jS\u0017\u0005\u000b\u0015\u001a\u0011\u0014TQE$\u0015\u0003J\\)";
      j[79] = "#^HA{\u0002/\nC\n\u0007\f:OC^|asB[\u0000h\u0007|H\u001bZ\u0007Z=\\LV9^*BA:";
      j[80] = "\u0006,u@:\u0005P|b\u0019T\u0013ViT\u0003.\u001d]z\u000fFk\u0019\u0002ev\u0002k@\u0007\u0015";
      j[81] = "kfDDD<h1\u0017?R\u0006n>\u0019\u0006\u000e\u007f*>@\u0003~?hdEO\u0007{h=@?";
      j[82] = "\tE\u0002*|C\u0013K\\gCL\tOJ\u007f*Q-YI`*O\u00054\u000b$&\u0019\u0018MO$\u007f\u001ch\r\r~zP\u0011I\r'\u007f \nRHb-P\u0001\n\u000bxCL\u0011[Ib-_\u000e\rC\u001b";
      j[83] = "d32d\u0000P~9va=Nm&,qP4a2{>\u0002W{<%s=Xy,0vSKfz:\u000f";
      j[84] = "K$\u001eI\u000bH\u0012:\u000e\\d\u0018E:=O\r\fO gF_\rX\"\u0005G\u0007\u001dNF";
      j[85] = "\"\u000f|XY+.\u0005~Y>%y\u0011jd\u0001p%t/\nDqp\ryZS(\u001e";
      j[86] = "l\u00039!x\u0016.Z3q\u0001\u00026\u0000q\u001f;Sa\\\tu8\u0013n\u000bp#h\u00047e";
      j[87] = "7;v\\|7y2(\u0001\u00070h.*\rPg6yra>,e{u]`1o}";
      j[88] = "N_mc\u0007j\u0010Bge<3\u001aQa<P\u0001J\u0011>d<kNW>5E=\u001e@g[";
      j[89] = "\u000fqy\u0011!F\\#u\u000bQQ>+-\u001eh\rGo-Gm}\u0007-wB!\u0004C-.GQ";
      j[90] = "*QYJ-\u0019<J\u001e]\u0016Ǵ@\u000b^Fp\\pO\\L($";
      j[91] = "\u0002CWj9<\u0003\u0013Wo^=\u0004\u0003\u0004i%PM\u000e\u001c716B\u0004\\m^k\u0003\u0010\u000ba`o\u0014\u000e\u0006\r";
      j[92] = "\u0016=nA,b\f7*D\u0011i\u001f1L[jz\u001f(KPxwr)gSz;\u00163m\u0017\u007f\u0006";
      j[93] = "t#:\u0001\u0002\bq9&\u0001\u007fԟ\u000f/=\u0017\u0007Xdl\"\u001aO";
      j[94] = "bu\tW\u0003}0mIV?ǾSdN\n^\u007f2b\u001eXC";
      j[95] = "wcVjj\u0007mi\u0012oW\u0002hHRy/\u0004ioBmWXm}Imi\\zcD\u0001";
      j[96] = "#\u0007`]Opz\u001f=[7a(\u00159XKv?!5_Kz#\u0015##Etx\u001e(JU+ \u000bXONt>\u00036\\Q\"4z";
      j[97] = "&%\u0016{H<t=Vztǻ\u00174Q&\u0015>v2\u0001t\b";
      j[98] = "0I'1\"{<\u001d,z^Y\u0016k\u0002J>t2^9)2 9\u0015";
      j[99] = "rG\u0005\u0018SJ8\u001b\b\u0001<;\u000f4x_\u0003\u000b5\u0017D\u0015_\u0006,";
      j[100] = "oQr\u001cxz0\u00032@@npI$\u0006@:5Vz\f9~5\u000f\u007f|%sk\b.\u0018#zc\\C\u00109lqJ-\u0003&:{3";
      j[101] = "8\u0004Um\u001d#.\u001f\u0012z&ӓR^Ra@fb\u001aPk\u0018\u001e";
      j[102] = "Ih7LNhO2yM3fD+\u0015FCu)jpQ\fgP< FU\t";
      j[103] = "U\b\u0010\u001e\u0011=\u0016\u0013\u0017\u001b`\"W\u0019\u0012\u0018`v\u0012\u0006L\u0012\u00192\u0012_Ib\f6B\u0018\f\f\u001f)\u0014\u0012u";
      j[104] = "@!qp}X\u001291qA՚q06- Z\u00106f\u007f=";
      j[105] = "Hin\"[X\u001aq.#gɭyx)\u007f\u0006Z\u0018~y-\u001b";
      j[106] = "b+\u007f]xu;3\"[\u0000wh:\u000eGaw\u007f;<#r.}2vHq'4&GOyq\u007f/)\\f'uV";
      j[107] = "4&z\noj%5?H^t#5\u001fZ%|33.Z\u0017`\u00155?Z7~NpzRgk74z\u000bb\u001b5t.]1|u-!K^";
      j[108] = "(\u000e\u001ciIc%\u0006](6w8\u0018*5_c. \u00068Zu/d\u001b>\t%d\u0015\n-LgU";
      j[109] = "#\u0013\u00016\u0002\u0002&\rI&s¿\\\nE|\u0014\u00140\u000b\u0015|\u0011s";
      j[110] = "x(\u0015\u0004~]<(L\u0001\u000eO&q\fToB:\u0017\u001e@v@;)\u0014V~EA,\u000eShH\u007f(\u0019Me$";
      j[111] = "D\u0014f\u0003=L\u0016\f&\u0002\u0001ӎu\u0005!^`N\u0014\u0003q\f}";
      j[112] = "4p`\u000bv=!pb\rJ50J9Orm #wF,0";
      j[113] = "!B'#\u007f, \u001a75\u001b\u0002\u0004\"\u0016\u0014]\b\b2\u0001S\u007fu?\t91~-/\u001f";
      j[114] = "\u0018>jj\u0014j\u00024.o)g\u0010\"\u0013`X>MqpzV`\u0000N\u007fxFu\u0005 lg\u0010\u007f|";
      j[115] = "\u000b\u001d\u0013\r:TY\u0005S\f\u0006ң:\fTPgV[\n\u0004\u0002z";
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
               var12 = D(908246021889221L, 0L);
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
               var23 = D(908246021889221L, 0L);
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
               var23 = D(908246021889221L, 0L);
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
         if (var8 != 'w' && var8 != 'Z' && var8 != 227 && var8 != '$') {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'I') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'H') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'w') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'Z') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 227) {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_8D392C" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
