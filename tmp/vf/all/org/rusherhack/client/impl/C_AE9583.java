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
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.core.command.CommandData$ArgumentData;
import org.rusherhack.core.command.argument.parser.IArg;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.core.feature.IFeatureConfigurable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class C_AE9583 implements IArg<Setting<?>> {
   private static final long a = C_D10D50.a(2659404573312595359L, 1240339250863020352L, MethodHandles.lookup().lookupClass()).a(121367461505177L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final Object[] h = new Object[59];
   private static final String[] i = new String[59];

   private IFeatureConfigurable ǳ(CommandProcessingSink param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_AE9583.a J
      // 003: ldc2_w 119353244601628
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -2268160543449536806
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_4E6970.å ()Z
      // 011: istore 4
      // 013: aload 0
      // 014: astore 5
      // 016: aload 1
      // 017: ldc2_w -2265765249423750765
      // 01a: lload 2
      // 01b: pop2
      // 01c: pop2
      // 01d: invokevirtual org/rusherhack/core/command/processing/CommandProcessingSink.getCommandData ()Lorg/rusherhack/core/command/CommandData;
      // 020: ldc2_w -2267776087171003179
      // 023: lload 2
      // 024: pop2
      // 025: pop2
      // 026: invokevirtual org/rusherhack/core/command/CommandData.getCommand ()Lorg/rusherhack/core/command/AbstractCommand;
      // 029: dup
      // 02a: astore 0
      // 02b: iload 4
      // 02d: ifeq 057
      // 030: instanceof org/rusherhack/client/api/feature/command/FeatureCommand
      // 033: ifeq 067
      // 036: goto 046
      // 039: ldc2_w -2267734787116875551
      // 03c: lload 2
      // 03d: pop2
      // 03e: pop2
      // 03f: checkcast net/minecraft/class_151
      // 042: invokestatic org/rusherhack/client/impl/C_AE9583.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 045: athrow
      // 046: aload 0
      // 047: goto 057
      // 04a: ldc2_w -2267734787116875551
      // 04d: lload 2
      // 04e: pop2
      // 04f: pop2
      // 050: checkcast net/minecraft/class_151
      // 053: invokestatic org/rusherhack/client/impl/C_AE9583.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 056: athrow
      // 057: checkcast org/rusherhack/client/api/feature/command/FeatureCommand
      // 05a: dup
      // 05b: astore 6
      // 05d: ldc2_w -2268539065068802645
      // 060: lload 2
      // 061: pop2
      // 062: pop2
      // 063: invokevirtual org/rusherhack/client/api/feature/command/FeatureCommand.getFeature ()Lorg/rusherhack/core/feature/IFeatureConfigurable;
      // 066: areturn
      // 067: aconst_null
      // 068: astore 6
      // 06a: aload 1
      // 06b: ldc2_w -2268771724286009188
      // 06e: lload 2
      // 06f: pop2
      // 070: pop2
      // 071: invokevirtual org/rusherhack/core/command/processing/CommandProcessingSink.getCurrentEntry ()Lorg/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor;
      // 074: ldc2_w -2268962161640360169
      // 077: lload 2
      // 078: pop2
      // 079: pop2
      // 07a: invokevirtual org/rusherhack/core/command/processing/CommandProcessingSink$MethodProcessor.getParsedArguments ()Ljava/util/LinkedHashMap;
      // 07d: ldc2_w -2269025743049329274
      // 080: lload 2
      // 081: pop2
      // 082: pop2
      // 083: invokevirtual java/util/LinkedHashMap.entrySet ()Ljava/util/Set;
      // 086: ldc2_w -2269774489966757915
      // 089: lload 2
      // 08a: pop2
      // 08b: pop2
      // 08c: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 091: astore 1
      // 092: aload 1
      // 093: ldc2_w -2269282096927491753
      // 096: lload 2
      // 097: pop2
      // 098: pop2
      // 099: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 09e: ifeq 155
      // 0a1: aload 1
      // 0a2: ldc2_w -2265864703101626257
      // 0a5: lload 2
      // 0a6: pop2
      // 0a7: pop2
      // 0a8: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0ad: checkcast java/util/Map$Entry
      // 0b0: dup
      // 0b1: astore 0
      // 0b2: ldc2_w -2269451628036359767
      // 0b5: lload 2
      // 0b6: pop2
      // 0b7: pop2
      // 0b8: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 0bd: checkcast org/rusherhack/core/command/CommandData$ArgumentData
      // 0c0: dup
      // 0c1: astore 7
      // 0c3: ldc2_w -2268246382152621800
      // 0c6: lload 2
      // 0c7: pop2
      // 0c8: pop2
      // 0c9: invokevirtual org/rusherhack/core/command/CommandData$ArgumentData.type ()Ljava/lang/Class;
      // 0cc: ldc org/rusherhack/core/feature/IFeature
      // 0ce: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 0d1: iload 4
      // 0d3: ifeq 147
      // 0d6: ifne 121
      // 0d9: goto 0e9
      // 0dc: ldc2_w -2267734787116875551
      // 0df: lload 2
      // 0e0: pop2
      // 0e1: pop2
      // 0e2: checkcast net/minecraft/class_151
      // 0e5: invokestatic org/rusherhack/client/impl/C_AE9583.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e8: athrow
      // 0e9: aload 7
      // 0eb: ldc2_w -2268246382152621800
      // 0ee: lload 2
      // 0ef: pop2
      // 0f0: pop2
      // 0f1: invokevirtual org/rusherhack/core/command/CommandData$ArgumentData.type ()Ljava/lang/Class;
      // 0f4: ldc org/rusherhack/core/feature/IFeatureConfigurable
      // 0f6: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 0f9: iload 4
      // 0fb: ifeq 147
      // 0fe: goto 10e
      // 101: ldc2_w -2267734787116875551
      // 104: lload 2
      // 105: pop2
      // 106: pop2
      // 107: checkcast net/minecraft/class_151
      // 10a: invokestatic org/rusherhack/client/impl/C_AE9583.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 10d: athrow
      // 10e: ifeq 092
      // 111: goto 121
      // 114: ldc2_w -2267734787116875551
      // 117: lload 2
      // 118: pop2
      // 119: pop2
      // 11a: checkcast net/minecraft/class_151
      // 11d: invokestatic org/rusherhack/client/impl/C_AE9583.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 120: athrow
      // 121: aload 0
      // 122: ldc2_w -2265414460605031833
      // 125: lload 2
      // 126: pop2
      // 127: pop2
      // 128: invokeinterface java/util/Map$Entry.getValue ()Ljava/lang/Object; 1
      // 12d: dup
      // 12e: astore 0
      // 12f: iload 4
      // 131: ifeq 14b
      // 134: instanceof org/rusherhack/core/feature/IFeatureConfigurable
      // 137: goto 147
      // 13a: ldc2_w -2267734787116875551
      // 13d: lload 2
      // 13e: pop2
      // 13f: pop2
      // 140: checkcast net/minecraft/class_151
      // 143: invokestatic org/rusherhack/client/impl/C_AE9583.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 146: athrow
      // 147: ifeq 092
      // 14a: aload 0
      // 14b: checkcast org/rusherhack/core/feature/IFeatureConfigurable
      // 14e: astore 6
      // 150: iload 4
      // 152: ifne 092
      // 155: aload 6
      // 157: areturn
   }

   @Override
   public List<String> getSuggestions(CommandProcessingSink param1, CommandData$ArgumentData param2, String param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_AE9583.a J
      // 003: ldc2_w 67555164443261
      // 006: lxor
      // 007: lstore 4
      // 009: aload 0
      // 00a: astore 7
      // 00c: ldc2_w -8538191797261156
      // 00f: lload 4
      // 011: pop2
      // 012: pop2
      // 013: invokestatic org/rusherhack/client/impl/C_4E6970.Ĭ ()Z
      // 016: new java/util/ArrayList
      // 019: dup
      // 01a: invokespecial java/util/ArrayList.<init> ()V
      // 01d: astore 2
      // 01e: istore 6
      // 020: aload 7
      // 022: aload 1
      // 023: ldc2_w -8291028704370477
      // 026: lload 4
      // 028: pop2
      // 029: pop2
      // 02a: checkcast org/rusherhack/core/command/processing/CommandProcessingSink
      // 02d: invokevirtual org/rusherhack/client/impl/C_AE9583.ǳ (Lorg/rusherhack/core/command/processing/CommandProcessingSink;)Lorg/rusherhack/core/feature/IFeatureConfigurable;
      // 030: dup
      // 031: astore 1
      // 032: iload 6
      // 034: ifne 0ab
      // 037: ifnull 23b
      // 03a: goto 04b
      // 03d: ldc2_w -7262531476168832
      // 040: lload 4
      // 042: pop2
      // 043: pop2
      // 044: checkcast net/minecraft/class_151
      // 047: invokestatic org/rusherhack/client/impl/C_AE9583.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 04a: athrow
      // 04b: aload 3
      // 04c: ldc2_w -7770556821224164
      // 04f: lload 4
      // 051: pop2
      // 052: pop2
      // 053: invokevirtual java/lang/String.toLowerCase ()Ljava/lang/String;
      // 056: ldc "."
      // 058: ldc2_w -7038086945506067
      // 05b: lload 4
      // 05d: pop2
      // 05e: pop2
      // 05f: checkcast java/lang/String
      // 062: ldc "U"
      // 064: ldc2_w -4517513674971048
      // 067: lload 4
      // 069: pop2
      // 06a: pop2
      // 06b: checkcast java/lang/String
      // 06e: ldc2_w -4637071527512061
      // 071: lload 4
      // 073: pop2
      // 074: pop2
      // 075: checkcast java/lang/CharSequence
      // 078: checkcast java/lang/CharSequence
      // 07b: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 07e: ldc "4"
      // 080: ldc2_w -7038086945506067
      // 083: lload 4
      // 085: pop2
      // 086: pop2
      // 087: checkcast java/lang/String
      // 08a: ldc "$"
      // 08c: ldc2_w -4517513674971048
      // 08f: lload 4
      // 091: pop2
      // 092: pop2
      // 093: checkcast java/lang/String
      // 096: pop
      // 097: ldc "."
      // 099: ldc2_w -4637071527512061
      // 09c: lload 4
      // 09e: pop2
      // 09f: pop2
      // 0a0: checkcast java/lang/CharSequence
      // 0a3: checkcast java/lang/CharSequence
      // 0a6: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 0a9: astore 3
      // 0aa: aload 1
      // 0ab: ldc2_w -7528024548870053
      // 0ae: lload 4
      // 0b0: pop2
      // 0b1: pop2
      // 0b2: invokeinterface org/rusherhack/core/feature/IFeatureConfigurable.getSettings ()Ljava/util/List; 1
      // 0b7: ldc2_w -8872294244974785
      // 0ba: lload 4
      // 0bc: pop2
      // 0bd: pop2
      // 0be: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 0c3: astore 1
      // 0c4: aload 1
      // 0c5: ldc2_w -8811446400932298
      // 0c8: lload 4
      // 0ca: pop2
      // 0cb: pop2
      // 0cc: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0d1: ifeq 23b
      // 0d4: aload 1
      // 0d5: ldc2_w -4686173307730162
      // 0d8: lload 4
      // 0da: pop2
      // 0db: pop2
      // 0dc: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0e1: checkcast org/rusherhack/core/setting/Setting
      // 0e4: dup
      // 0e5: astore 0
      // 0e6: instanceof org/rusherhack/core/setting/NullSetting
      // 0e9: iload 6
      // 0eb: ifne 136
      // 0ee: ifne 179
      // 0f1: goto 102
      // 0f4: ldc2_w -7262531476168832
      // 0f7: lload 4
      // 0f9: pop2
      // 0fa: pop2
      // 0fb: checkcast net/minecraft/class_151
      // 0fe: invokestatic org/rusherhack/client/impl/C_AE9583.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 101: athrow
      // 102: aload 0
      // 103: ldc2_w -7904620647893847
      // 106: lload 4
      // 108: pop2
      // 109: pop2
      // 10a: invokevirtual org/rusherhack/core/setting/Setting.getName ()Ljava/lang/String;
      // 10d: ldc2_w -7770556821224164
      // 110: lload 4
      // 112: pop2
      // 113: pop2
      // 114: invokevirtual java/lang/String.toLowerCase ()Ljava/lang/String;
      // 117: aload 3
      // 118: ldc2_w -7542255970041830
      // 11b: lload 4
      // 11d: pop2
      // 11e: pop2
      // 11f: checkcast java/lang/CharSequence
      // 122: invokevirtual java/lang/String.contains (Ljava/lang/CharSequence;)Z
      // 125: goto 136
      // 128: ldc2_w -7262531476168832
      // 12b: lload 4
      // 12d: pop2
      // 12e: pop2
      // 12f: checkcast net/minecraft/class_151
      // 132: invokestatic org/rusherhack/client/impl/C_AE9583.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 135: athrow
      // 136: iload 6
      // 138: ifne 178
      // 13b: ifeq 179
      // 13e: goto 14f
      // 141: ldc2_w -7262531476168832
      // 144: lload 4
      // 146: pop2
      // 147: pop2
      // 148: checkcast net/minecraft/class_151
      // 14b: invokestatic org/rusherhack/client/impl/C_AE9583.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 14e: athrow
      // 14f: aload 2
      // 150: aload 0
      // 151: ldc2_w -7904620647893847
      // 154: lload 4
      // 156: pop2
      // 157: pop2
      // 158: invokevirtual org/rusherhack/core/setting/Setting.getName ()Ljava/lang/String;
      // 15b: ldc2_w -8161570844035603
      // 15e: lload 4
      // 160: pop2
      // 161: pop2
      // 162: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 167: goto 178
      // 16a: ldc2_w -7262531476168832
      // 16d: lload 4
      // 16f: pop2
      // 170: pop2
      // 171: checkcast net/minecraft/class_151
      // 174: invokestatic org/rusherhack/client/impl/C_AE9583.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 177: athrow
      // 178: pop
      // 179: aload 7
      // 17b: aload 0
      // 17c: ldc2_w -8465412418252683
      // 17f: lload 4
      // 181: pop2
      // 182: pop2
      // 183: checkcast org/rusherhack/core/setting/Setting
      // 186: invokevirtual org/rusherhack/client/impl/C_AE9583.è (Lorg/rusherhack/core/setting/Setting;)Ljava/util/List;
      // 189: ldc2_w -8872294244974785
      // 18c: lload 4
      // 18e: pop2
      // 18f: pop2
      // 190: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 195: astore 0
      // 196: aload 0
      // 197: ldc2_w -8811446400932298
      // 19a: lload 4
      // 19c: pop2
      // 19d: pop2
      // 19e: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 1a3: ifeq 0c4
      // 1a6: aload 0
      // 1a7: ldc2_w -4686173307730162
      // 1aa: lload 4
      // 1ac: pop2
      // 1ad: pop2
      // 1ae: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 1b3: checkcast org/rusherhack/core/setting/Setting
      // 1b6: dup
      // 1b7: astore 8
      // 1b9: instanceof org/rusherhack/core/setting/NullSetting
      // 1bc: iload 6
      // 1be: ifne 1a3
      // 1c1: iload 6
      // 1c3: ifne 0d1
      // 1c6: iload 6
      // 1c8: ifne 203
      // 1cb: ifne 196
      // 1ce: goto 1df
      // 1d1: ldc2_w -7262531476168832
      // 1d4: lload 4
      // 1d6: pop2
      // 1d7: pop2
      // 1d8: checkcast net/minecraft/class_151
      // 1db: invokestatic org/rusherhack/client/impl/C_AE9583.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1de: athrow
      // 1df: aload 8
      // 1e1: ldc2_w -8701673919166333
      // 1e4: lload 4
      // 1e6: pop2
      // 1e7: pop2
      // 1e8: invokevirtual org/rusherhack/core/setting/Setting.getFullName ()Ljava/lang/String;
      // 1eb: ldc2_w -7770556821224164
      // 1ee: lload 4
      // 1f0: pop2
      // 1f1: pop2
      // 1f2: invokevirtual java/lang/String.toLowerCase ()Ljava/lang/String;
      // 1f5: aload 3
      // 1f6: ldc2_w -7542255970041830
      // 1f9: lload 4
      // 1fb: pop2
      // 1fc: pop2
      // 1fd: checkcast java/lang/CharSequence
      // 200: invokevirtual java/lang/String.contains (Ljava/lang/CharSequence;)Z
      // 203: iload 6
      // 205: ifne 235
      // 208: ifeq 196
      // 20b: goto 21c
      // 20e: ldc2_w -7262531476168832
      // 211: lload 4
      // 213: pop2
      // 214: pop2
      // 215: checkcast net/minecraft/class_151
      // 218: invokestatic org/rusherhack/client/impl/C_AE9583.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 21b: athrow
      // 21c: aload 2
      // 21d: aload 8
      // 21f: ldc2_w -8701673919166333
      // 222: lload 4
      // 224: pop2
      // 225: pop2
      // 226: invokevirtual org/rusherhack/core/setting/Setting.getFullName ()Ljava/lang/String;
      // 229: ldc2_w -8161570844035603
      // 22c: lload 4
      // 22e: pop2
      // 22f: pop2
      // 230: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 235: pop
      // 236: iload 6
      // 238: ifeq 196
      // 23b: aload 2
      // 23c: areturn
   }

   private List<Setting<?>> è(Setting<?> var1) {
      long var2 = a ^ 56759662286340L;
      C_AE9583 var4 = this;
      ArrayList var6 = new ArrayList();
      long var10001 = -4928547835846319592L;
      List var10000 = var1.getSubSettings();
      var10001 = -4928780371996624058L;
      Iterator var7;
      Iterator var8 = var7 = var10000.iterator();

      while (true) {
         var10001 = -4928700617774931377L;
         if (!var8.hasNext()) {
            return var6;
         }

         var10001 = -4929656960938851465L;
         Setting var5 = (Setting)var7.next();
         var8 = var7;
         long var10003 = -4928609285465804396L;
         var6.add(var5);
         long var10005 = -4928941100229946356L;
         List var12 = var4.è(var5);
         long var10004 = -4928665549284318632L;
         var6.addAll(var12);
      }
   }

   public Setting<?> ɬ(CommandProcessingSink param1, String param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_AE9583.a J
      // 03: ldc2_w 18314028986799
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -7190388069023065495
      // 0b: lload 3
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_4E6970.å ()Z
      // 11: istore 5
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 1
      // 18: aload 0
      // 19: ldc2_w -7192065525287648511
      // 1c: lload 3
      // 1d: pop2
      // 1e: pop2
      // 1f: checkcast org/rusherhack/core/command/processing/CommandProcessingSink
      // 22: invokevirtual org/rusherhack/client/impl/C_AE9583.ǳ (Lorg/rusherhack/core/command/processing/CommandProcessingSink;)Lorg/rusherhack/core/feature/IFeatureConfigurable;
      // 25: dup
      // 26: astore 0
      // 27: iload 5
      // 29: ifeq 6b
      // 2c: ifnonnull 6a
      // 2f: goto 3f
      // 32: ldc2_w -7191088495999042478
      // 35: lload 3
      // 36: pop2
      // 37: pop2
      // 38: checkcast net/minecraft/class_151
      // 3b: invokestatic org/rusherhack/client/impl/C_AE9583.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3e: athrow
      // 3f: new org/rusherhack/core/command/exceptions/ArgumentException
      // 42: dup
      // 43: sipush 25487
      // 46: ldc2_w 3240018768637087162
      // 49: lload 3
      // 4a: lxor
      // 4b: pop2
      // 4c: pop
      // 4d: ldc_w "Unknown context"
      // 50: ldc2_w -7190890444596469953
      // 53: lload 3
      // 54: pop2
      // 55: pop2
      // 56: checkcast java/lang/String
      // 59: invokespecial org/rusherhack/core/command/exceptions/ArgumentException.<init> (Ljava/lang/String;)V
      // 5c: athrow
      // 5d: ldc2_w -7191088495999042478
      // 60: lload 3
      // 61: pop2
      // 62: pop2
      // 63: checkcast net/minecraft/class_151
      // 66: invokestatic org/rusherhack/client/impl/C_AE9583.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 69: athrow
      // 6a: aload 0
      // 6b: aload 2
      // 6c: ldc2_w -7188662533205396965
      // 6f: lload 3
      // 70: pop2
      // 71: pop2
      // 72: checkcast java/lang/String
      // 75: invokeinterface org/rusherhack/core/feature/IFeatureConfigurable.getSetting (Ljava/lang/String;)Lorg/rusherhack/core/setting/Setting; 2
      // 7a: dup
      // 7b: astore 6
      // 7d: iload 5
      // 7f: ifeq 97
      // 82: ifnull 98
      // 85: goto 95
      // 88: ldc2_w -7191088495999042478
      // 8b: lload 3
      // 8c: pop2
      // 8d: pop2
      // 8e: checkcast net/minecraft/class_151
      // 91: invokestatic org/rusherhack/client/impl/C_AE9583.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 94: athrow
      // 95: aload 6
      // 97: areturn
      // 98: new org/rusherhack/core/command/exceptions/ArgumentException
      // 9b: dup
      // 9c: sipush 17990
      // 9f: ldc2_w 5380479227400448114
      // a2: lload 3
      // a3: lxor
      // a4: pop2
      // a5: pop
      // a6: ldc_w "Setting %s not found for feature %s"
      // a9: ldc2_w -7188344786283672694
      // ac: lload 3
      // ad: pop2
      // ae: pop2
      // af: checkcast java/lang/String
      // b2: bipush 2
      // b3: bipush 1
      // b4: dup
      // b5: pop2
      // b6: anewarray 5
      // b9: bipush 1
      // ba: dup
      // bb: pop2
      // bc: dup
      // bd: bipush 3
      // be: bipush 4
      // bf: iand
      // c0: bipush 1
      // c1: dup
      // c2: pop2
      // c3: aload 2
      // c4: aastore
      // c5: dup
      // c6: bipush 5
      // c7: bipush 2
      // c8: ishr
      // c9: dup
      // ca: dup
      // cb: pop2
      // cc: aload 0
      // cd: ldc2_w -7190512288251914501
      // d0: lload 3
      // d1: pop2
      // d2: pop2
      // d3: invokeinterface org/rusherhack/core/interfaces/INamed.getName ()Ljava/lang/String; 1
      // d8: aastore
      // d9: ldc2_w -7190070942306297651
      // dc: lload 3
      // dd: invokedynamic K (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_AE9583.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e2: invokespecial org/rusherhack/core/command/exceptions/ArgumentException.<init> (Ljava/lang/String;)V
      // e5: athrow
   }

   static {
      b();
      long var0 = a ^ 108598879344500L;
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
      String var6 = "S\u0004ÂiâH\"\u0089k°¢/ëL½,Á>*¾È<F{@\u009aâÐGT\u001a\fPáûr\u0013ÍÄ\u009b\u0012äÆKîÆDÒþoÈÅìÝ_LÝÌ\ti\u0002o.Ó²3\u0091©c«\u008c3àõËÁ*Ã\n\u0097´\u0017ó9\u0007$\fìþ";
      int var8 = "S\u0004ÂiâH\"\u0089k°¢/ëL½,Á>*¾È<F{@\u009aâÐGT\u001a\fPáûr\u0013ÍÄ\u009b\u0012äÆKîÆDÒþoÈÅìÝ_LÝÌ\ti\u0002o.Ó²3\u0091©c«\u008c3àõËÁ*Ã\n\u0097´\u0017ó9\u0007$\fìþ"
         .length();
      char var5 = 24;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 12815;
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
            throw new RuntimeException("org/rusherhack/client/impl/C_AE9583", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/C_AE9583" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (i[var4] != null) {
         return var4;
      } else {
         Object var5 = h[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 0;
               case 1 -> 34;
               case 2 -> 6;
               case 3 -> 22;
               case 4 -> 58;
               case 5 -> 9;
               case 6 -> 61;
               case 7 -> 15;
               case 8 -> 41;
               case 9 -> 20;
               case 10 -> 44;
               case 11 -> 14;
               case 12 -> 55;
               case 13 -> 28;
               case 14 -> 63;
               case 15 -> 17;
               case 16 -> 37;
               case 17 -> 21;
               case 18 -> 19;
               case 19 -> 51;
               case 20 -> 30;
               case 21 -> 52;
               case 22 -> 46;
               case 23 -> 10;
               case 24 -> 39;
               case 25 -> 59;
               case 26 -> 56;
               case 27 -> 27;
               case 28 -> 11;
               case 29 -> 35;
               case 30 -> 7;
               case 31 -> 48;
               case 32 -> 23;
               case 33 -> 54;
               case 34 -> 29;
               case 35 -> 16;
               case 36 -> 47;
               case 37 -> 45;
               case 38 -> 40;
               case 39 -> 38;
               case 40 -> 43;
               case 41 -> 12;
               case 42 -> 31;
               case 43 -> 13;
               case 44 -> 53;
               case 45 -> 2;
               case 46 -> 3;
               case 47 -> 42;
               case 48 -> 36;
               case 49 -> 32;
               case 50 -> 50;
               case 51 -> 60;
               case 52 -> 33;
               case 53 -> 4;
               case 54 -> 8;
               case 55 -> 26;
               case 56 -> 24;
               case 57 -> 18;
               case 58 -> 62;
               case 59 -> 1;
               case 60 -> 5;
               case 61 -> 25;
               case 62 -> 49;
               default -> 57;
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

            i[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      h[0] = "\u001a6ll\\\u0013\u0006,n0F\u0007\u0016/%!B\u000f\u0010*\u007flG\u000b\u0005(%ҋ";
      h[1] = "\u0005-:7s\u0015\u001978ki\u0001\t4szn\u0012\u000fq>vl\r\u000b197q\u0012\u0005<8jr\t\u00048sZn\r\u0007>3}Q\u0012\u0005<8jr\t\u00048\u000epo\u000b";
      h[2] = "\u0006{\u0010{aX\u001aa\u0012'{L\nbY6|_\f'\u00110rY\u001c{\u0012{Zk\fh\u0003 aH*f\u00193zJ\u001c{\u00167\u007fH";
      h[3] = "\u00174?H#3\t<%\u0007A/\u000e!";
      h[4] = "\u0005p /\u000ff\u000e\u007f1`nh\u0005t5:";
      h[5] = boolean.class;
      i[5] = "java/lang/Boolean";
      h[6] = "\f\fF\u0011\u001dg\u0010\u0016DM\u0007s\u0000\u0015\u000f\\\u0000`\u0006PRZ\u001bf\n\u0010F\u0011<w\u0017\nHQ\b";
      h[7] = "\u0000`j`j\u0015\u000bo{/\u0017\r\u0018hrf";
      h[8] = "\u0012\u001c\u0014\u001fq\r\f\u0014\u000eP\u0016\f\u001d\u000f\u0003\n0\n";
      h[9] = "\u001f\u0000R^c{\u0003\u001aP\u0002yo\u0013\u0019\u001b\u0013~|\u0015\\W\u0019\u007fj^0\\\u001euC\u0011\u001cT\u0017t|2\u0013F\u0015";
      h[10] = "\u000e{R\u001e$u\u0005tCQIq\u0005hw\u001a{l\u0001tG\u001a";
      h[11] = "6x*crT6x=?~[,3=!~N+Box.";
      h[12] = "V)kNx\u001eJ3i\u0012b\nZ0\"\u0003f\u0002\\5xNc\u0006I7\"ӄ";
      h[13] = "T~(\u0006+.Hd*Z1:XgaK52^b;\u00068+R\":Aw\u001eWi\"M7/ym<M";
      h[14] = "C%6`9\u0010_?4<#\u0004O<\u007f-$\u0017Iy8 ?\u0000^10-.\u0016\u0002\u001e\u001f/&\u0000H";
      h[15] = "Pk'MR\u0017%K,BCXDE'IG\u00020";
      h[16] = "\u0019\tYyT}\u0007\u0001C67i\u0003Ljv\u000ez\n";
      h[17] = ">\u0016\u0018yJ\u0016\"\f\u001a%P\u00022\u000fQ4W\u00114J\u001c8U\u000e0\n\u001byH\u0011>\u0007\u001a$K\n?\u0003Q\u0014W\u000e<\u0005\u00113h\u0011>\u0007\u001a$K\n?\u0003,>V\bu)\u001a#P\f54\r8[\u0006\"\u0017\u0010%";
      h[18] = "YNG\\WPGF]\u00135L]DTY1D@G|\\\t";
      h[19] = "B\u0019\u0012|iF\\\u0011\b3\u0014V\\";
      h[20] = "L~\u0007Re\u0010Pd\u0005\u000e\u007f\u0004@gN\u001fx\u0017F\"\u0003\u0013z\bBb\u0004RT\nNa\u0001\u0012s!Bx\u0001";
      h[21] = "}\tAcLXa\u0013C?VLq\u0010\b.Q_wUE\"S@s\u0015Bc}B\u007f\u0016G#Zis\u000fGi\u007f_u\u000eK(PYV\u001aR,";
      h[22] = "o\u0006h&;\u0019d\tyiV\u0019d\u0014m";
      h[23] = "V)k&\u001a<J3iz\u0000(Z0\"k\u0004 \\5x&\t9Pujm\t=L)i&\u000b&T6mf\fg\u007f>m|\u001d;\\\u0018ce\u0005(W?";
      h[24] = "\r;@\u0010R,\u0011!BLH8\u0001\"\t]O+\u0007gDQM4\u0003'C\u0010a;\u0011=U_C-!&JSA7\u0006";
      h[25] = "U,\u001a\u0005ctK$\u0000J\u000enS!\t\u00079hP#";
      h[26] = "!g78>/;v;?G/&p\u0004.#=&\fa~~\u007f$1k',\"K";
      h[27] = "\u0002.\u0007YU\n_/\u0004\u000f+\u000fV>#\rW\u001cZ$\u0017`\u0017\u0012A{\u0015\u001cN\u001b@\u007fx\\O\t\u0002+G\t\u0012\u001fKB";
      h[28] = "\u000bDmW7|Q\u001doA]$X\n(+f{\fE;\u0016l\"^\u0018T";
      h[29] = "\n.!\u0016#v\u0018:1,/u\n\u0001(I%q\u0010&\u0003E<qv'qA)dL)1Tx\u0018";
      h[30] = "Pe<b}x\f|3*\u0001.n\"<a8o\u0012{5`<\u0002Rl4\"l~\u000be5&\u0001";
      h[31] = "B8\u007fw4Y\u001b1~sY_\u00132a'2H~u5.gH\u0010093f%Azep4K\u0004vxqY\u0019\f0<#%@\u000518N";
      h[32] = "\u001a(-|\u000b!N!)wp'\\t9d\f!Z\u0019}3I:J''jK, ";
      h[33] = "_h\u0015R~\u001aEy\u0019U\u0007\u001aX\u007f;@vu\u000e:A\u0012hH\u0004c\u0013O\u0007";
      h[34] = "KmT\u0002zp\u001fdP\t\u0001~\u001d0s\u0017e\u0017\u0011,\u0000C1o\t3V\u001c\u0001,\f8^\u001elg\u001dm\u0005s";
      h[35] = ":\"|#{r`{~5\u0011,mg\u00032a0\u0004'8;u!il)n.L";
      h[36] = "{C\\\u001fEWy_]\u001byFkU[\u001d\u0005@m8\u001fJ@[}\u0006E\u0013BM\u0017";
      h[37] = "aUOx\u0006S4\bY1o\u00030Mh<\u000b\b\u001bXC,oP/K\u001f,\u0013\t&J\u001bA";
      h[38] = "Yi B9r\u0007r(y \u000e\\p*@)1\t-<\t@4Qz2\u0002'`X~9y";
      h[39] = ".W\u00078|m\"F^k\u000eŸ\u001e\u001d\u001ffj1sV\u000e31\\";
      h[40] = "%fc\u0017I;+ccWx8#'IC\u0002,#7XP\u0017*+6wV\u0003W\"c`U\u0016/)*(Ox";
      h[41] = "N\u0003p\u000f3\"\u0010\u0018x4Ȯ^\u000b\u001a}\u000e)0\u0019\u000em4v,\rG~H/%\fC\u0013\b.7N\u0017,]s!\u0007~";
      h[42] = "KV\fg\b\u001eYB\u001c]\u0004\u001dKy\u001f'\u0011\u001dQN/;\u0017\nF2\t`\u0019M\u0006^\u0007e\u0019\r7";
      h[43] = "K~>-]]\u0015e6\u0016ǟ!\u000eg3,GO\u001cs#\u0016\u001dM\r:#|@L\u000el]";
      h[44] = "\u00193.7~BLn8~\u0017\u0012H+\u001cs}&H+;oq\u0012^W}?y\f^0)6}\u0007%";
      h[45] = "\u001b'\\\u0001\n\u0005O.X\nq\u000bMz2KH[\u001ey\u000fA\u0011\tC\u0016\t\r\u0015\u0006L{B\u001c@]!";
      h[46] = "<\twr\u0001<iTa;hlm\u0011X\"\rn\u0000Ql1Qn|\be0U\u0003";
      h[47] = "\u0012dH<Cz\u0019-\u0000&-o\u0018 C2vo\u0002\\U8PiB,W$Qm~";
      h[48] = "^B\u0006S\n\u001a\u0007K\u0007Wg\u001a\u0005t\u001b\u0015\n\u001c)Y\u0007\u0007gZ\u0010JE\u0007\u001b\u0003\u0019KAj";
      h[49] = "8,Q%3~w4IpUnd\"s(0l\tbG;llu;N:h\u0001";
      h[50] = ">FL\u000b\u0007wl\u0006\u0012\u0001~p!\u000e\u0019a\u0010b5\u000f\u001fY\u00065m\tt";
      h[51] = "\u00066nO\b\u0000\n'7\u001czÜ6|v\u0011\u001e\\[7gDE1";
      h[52] = "q?+\u0011wG,>(G\tB%/\u000fEuQ)5;S\t\u0017y=%SnCp9.(";
      h[53] = "\n)=\u001740S <\u0013Y'Q=;G8*M[x\u001e9r[5=\u0012$s6`:J=![++\u001ffL";
      h[54] = "KHe\u0000b.^\u0014e\u0012\u001fxIYR\u0011vkY_q|&{[\u001cb\u0016{zXJ\u001c";
      h[55] = "!\u0019,65Jx\u0010-2XXz\u00113f$6!\u0019,65Jx\u0010-2X_e\n(n6W~\u00049\u000fdDgR;s=MfVV";
      h[56] = "\bLYN,n\u0006\fL\u001fP;\b\u000e\u007f@51\f\u0014X'?(UI\u000f\u0019:2\t\u001c4";
      h[57] = "\u0004\u0004\u0011_G*Z\u001f\u0019dWV\rIK\\Z=X\u000b\u0018\u001d>f\r@J\u0000U3O\u0013\u000bd";
      h[58] = "5[%O?`5H\"T_r\u0004\u0005+Kf3x\\\"Jb^8K#\b2\"aB\"\f_";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = h[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4]);
            h[var4] = var5;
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               h[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     h[var4] = var13;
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
               var12 = f(307595557852435L, 0L);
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = i[var4];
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
               h[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f(307595557852435L, 0L);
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
                     h[var4] = var19;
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
               var23 = f(307595557852435L, 0L);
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
         if (var8 != 199 && var8 != 'y' && var8 != 'Y' && var8 != 'V') {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 239) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'K') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 199) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'y') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'Y') {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_AE9583" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
