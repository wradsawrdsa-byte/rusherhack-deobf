package org.rusherhack.client.impl;

import java.io.File;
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
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.C_D4316F;
import org.rusherhack.client.api.feature.command.FeatureCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.feature.IFeatureConfigurable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class C_63D051 extends FeatureCommand {
   private static final long c = C_D10D50.a(-1547207852057338962L, -7576287576810139521L, MethodHandles.lookup().lookupClass()).a(97158383953898L);
   private static final String[] d;
   private static final String[] j;
   private static final Map k = new HashMap(13);
   private static final Object[] l = new Object[46];
   private static final String[] m = new String[46];

   @CommandExecutor(
      subCommand = {"load", "set"}
   )
   @CommandExecutor$Argument({"profile name"})
   private String Р(String var1) {
      long var2 = c ^ 79846412820747L;
      Setting[] var10000 = c<"P">(906235512659362335L, var2);
      short var10002 = 11059;
      long var10003 = 4470335872152247804L ^ var2;
      String var7 = c<"u">(var1, c<"P">(".json", 908684073817654575L, var2), "", 905897365396986374L, var2);
      Setting[] var4 = var10000;
      Iterator var5 = c<"u">(c<"u">(c<"u">(c<"À">(909218605199809337L, var2), 909644185132581862L, var2), 906178473943386693L, var2), 905961963508787115L, var2);

      while (c<"u">(var5, 908920197668221184L, var2)) {
         String var8 = c<"u">((File)c<"u">(var5, 906344743159391803L, var2), 905297815436391451L, var2);
         short var10001 = 31709;
         long var19 = 2962125860796124444L ^ var2;
         String var6;
         String var9 = var6 = c<"u">(var8, c<"P">("l[1^,", 908668501591328171L, var2), "", 905897365396986374L, var2);

         while (c<"u">(var9, var7, 905470887575983876L, var2)) {
            C_C0940A var10 = c<"u">(c<"À">(909218605199809337L, var2), 909644185132581862L, var2);
            int var10004 = 3 >> 1;
            c<"u">(var10, var6, (boolean)(3 >> 1), 908822120269156315L, var2);
            short var11 = 8149;
            long var15 = 4955097391571937553L ^ var2;
            String var12 = c<"P">("<enc:2213c8fe>", 908684073817654575L, var2);
            int var20 = 3 >> 1;
            Object[] var16 = new Object[3 >> 1];
            boolean var21 = true;
            int var22 = 3 & 4;
            boolean var10005 = true;
            var16[var22] = var6;
            var9 = c<"P">(var12, var16, 909669888039746702L, var2);
            if (var4 != null) {
               return var9;
            }
         }
      }

      short var13 = 6628;
      long var17 = 5970640109191147298L ^ var2;
      String var14 = c<"P">("Module profile %s not found", 908668501591328171L, var2);
      int var23 = 3 >> 1;
      Object[] var18 = new Object[3 >> 1];
      boolean var24 = true;
      int var25 = 5 >> 3;
      boolean var26 = true;
      var18[var25] = var7;
      return c<"P">(var14, var18, 909669888039746702L, var2);
   }

   @CommandExecutor(
      subCommand = {"list"}
   )
   private String ե() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_63D051.c J
      // 003: ldc2_w 9116943886356
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w 399932724666092288
      // 00b: lload 1
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_0737C0.ʋ ()[Lorg/rusherhack/core/setting/Setting;
      // 011: astore 3
      // 012: aload 0
      // 013: astore 5
      // 015: ldc2_w 396364772464266471
      // 018: lload 1
      // 019: pop2
      // 01a: pop2
      // 01b: getstatic org/rusherhack/client/impl/Module_A8B988.Ő Ljava/io/File;
      // 01e: aload 3
      // 01f: ifnull 057
      // 022: ldc2_w 397425046181330162
      // 025: lload 1
      // 026: pop2
      // 027: pop2
      // 028: invokevirtual java/io/File.exists ()Z
      // 02b: ifeq 063
      // 02e: goto 03e
      // 031: ldc2_w 399769113125281582
      // 034: lload 1
      // 035: pop2
      // 036: pop2
      // 037: checkcast net/minecraft/class_151
      // 03a: invokestatic org/rusherhack/client/impl/C_63D051.d (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 03d: athrow
      // 03e: ldc2_w 396364772464266471
      // 041: lload 1
      // 042: pop2
      // 043: pop2
      // 044: getstatic org/rusherhack/client/impl/Module_A8B988.Ő Ljava/io/File;
      // 047: goto 057
      // 04a: ldc2_w 399769113125281582
      // 04d: lload 1
      // 04e: pop2
      // 04f: pop2
      // 050: checkcast net/minecraft/class_151
      // 053: invokestatic org/rusherhack/client/impl/C_63D051.d (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 056: athrow
      // 057: ldc2_w 400177095916620625
      // 05a: lload 1
      // 05b: pop2
      // 05c: pop2
      // 05d: invokevirtual java/io/File.listFiles ()[Ljava/io/File;
      // 060: ifnonnull 086
      // 063: sipush 14959
      // 066: ldc2_w 4868489248060933563
      // 069: lload 1
      // 06a: lxor
      // 06b: pop2
      // 06c: pop
      // 06d: ldc "Modules directory empty"
      // 06f: ldc2_w 397173895810370608
      // 072: lload 1
      // 073: pop2
      // 074: pop2
      // 075: checkcast java/lang/String
      // 078: areturn
      // 079: ldc2_w 399769113125281582
      // 07c: lload 1
      // 07d: pop2
      // 07e: pop2
      // 07f: checkcast net/minecraft/class_151
      // 082: invokestatic org/rusherhack/client/impl/C_63D051.d (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 085: athrow
      // 086: new java/util/StringJoiner
      // 089: dup
      // 08a: sipush 16438
      // 08d: ldc2_w 4055820589364477921
      // 090: lload 1
      // 091: lxor
      // 092: pop2
      // 093: pop
      // 094: ldc ", "
      // 096: ldc2_w 397299610660441268
      // 099: lload 1
      // 09a: pop2
      // 09b: pop2
      // 09c: checkcast java/lang/String
      // 09f: invokespecial java/util/StringJoiner.<init> (Ljava/lang/CharSequence;)V
      // 0a2: astore 4
      // 0a4: ldc2_w 396722852461367846
      // 0a7: lload 1
      // 0a8: pop2
      // 0a9: pop2
      // 0aa: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 0ad: ldc2_w 396585344867420921
      // 0b0: lload 1
      // 0b1: pop2
      // 0b2: pop2
      // 0b3: invokevirtual org/rusherhack/client/C_D4316F.Ū ()Lorg/rusherhack/client/impl/C_C0940A;
      // 0b6: ldc2_w 399734398844486490
      // 0b9: lload 1
      // 0ba: pop2
      // 0bb: pop2
      // 0bc: invokevirtual org/rusherhack/client/impl/C_C0940A.Û ()Ljava/util/List;
      // 0bf: ldc2_w 400221472634039988
      // 0c2: lload 1
      // 0c3: pop2
      // 0c4: pop2
      // 0c5: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 0ca: dup
      // 0cb: astore 0
      // 0cc: ldc2_w 396988356783781919
      // 0cf: lload 1
      // 0d0: pop2
      // 0d1: pop2
      // 0d2: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0d7: ifeq 12f
      // 0da: aload 0
      // 0db: ldc2_w 399900530487324452
      // 0de: lload 1
      // 0df: pop2
      // 0e0: pop2
      // 0e1: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0e6: checkcast java/io/File
      // 0e9: astore 6
      // 0eb: aload 0
      // 0ec: aload 4
      // 0ee: aload 6
      // 0f0: ldc2_w 400542487084858628
      // 0f3: lload 1
      // 0f4: pop2
      // 0f5: pop2
      // 0f6: invokevirtual java/io/File.getName ()Ljava/lang/String;
      // 0f9: sipush 11059
      // 0fc: ldc2_w 4470264764625523939
      // 0ff: lload 1
      // 100: lxor
      // 101: pop2
      // 102: pop
      // 103: ldc ".json"
      // 105: ldc2_w 397173895810370608
      // 108: lload 1
      // 109: pop2
      // 10a: pop2
      // 10b: checkcast java/lang/String
      // 10e: ldc ""
      // 110: ldc2_w 400015587378598681
      // 113: lload 1
      // 114: pop2
      // 115: pop2
      // 116: checkcast java/lang/CharSequence
      // 119: checkcast java/lang/CharSequence
      // 11c: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 11f: ldc2_w 396651295401271017
      // 122: lload 1
      // 123: pop2
      // 124: pop2
      // 125: checkcast java/lang/CharSequence
      // 128: invokevirtual java/util/StringJoiner.add (Ljava/lang/CharSequence;)Ljava/util/StringJoiner;
      // 12b: pop
      // 12c: goto 0cc
      // 12f: sipush 19018
      // 132: ldc2_w 7228405280040285584
      // 135: lload 1
      // 136: lxor
      // 137: pop2
      // 138: pop
      // 139: ldc "Module Profiles: %s"
      // 13b: ldc2_w 397299610660441268
      // 13e: lload 1
      // 13f: pop2
      // 140: pop2
      // 141: checkcast java/lang/String
      // 144: bipush 3
      // 145: bipush 5
      // 146: iand
      // 147: dup
      // 148: dup
      // 149: pop2
      // 14a: anewarray 122
      // 14d: bipush 1
      // 14e: dup
      // 14f: pop2
      // 150: dup
      // 151: bipush 3
      // 152: bipush 4
      // 153: iand
      // 154: bipush 1
      // 155: dup
      // 156: pop2
      // 157: aload 4
      // 159: ldc2_w 400795321595715573
      // 15c: lload 1
      // 15d: pop2
      // 15e: pop2
      // 15f: invokevirtual java/util/StringJoiner.toString ()Ljava/lang/String;
      // 162: aastore
      // 163: ldc2_w 396469760627013009
      // 166: lload 1
      // 167: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_63D051.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16c: areturn
   }

   @CommandExecutor(
      subCommand = {"delete"}
   )
   @CommandExecutor$Argument({"profile name"})
   private String դ(String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_63D051.c J
      // 003: ldc2_w 126605794966645
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -3319817173427675295
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_0737C0.ʋ ()[Lorg/rusherhack/core/setting/Setting;
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 0
      // 018: sipush 28791
      // 01b: ldc2_w 8022895171472661451
      // 01e: lload 2
      // 01f: lxor
      // 020: pop2
      // 021: pop
      // 022: ldc ".json"
      // 024: ldc2_w -3322969455649548207
      // 027: lload 2
      // 028: pop2
      // 029: pop2
      // 02a: checkcast java/lang/String
      // 02d: ldc ""
      // 02f: ldc2_w -3320173952125450376
      // 032: lload 2
      // 033: pop2
      // 034: pop2
      // 035: checkcast java/lang/CharSequence
      // 038: checkcast java/lang/CharSequence
      // 03b: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 03e: dup
      // 03f: astore 0
      // 040: aload 4
      // 042: ifnull 0a5
      // 045: ldc2_w -3323645280399555001
      // 048: lload 2
      // 049: pop2
      // 04a: pop2
      // 04b: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 04e: ldc2_w -3323217639023698280
      // 051: lload 2
      // 052: pop2
      // 053: pop2
      // 054: invokevirtual org/rusherhack/client/C_D4316F.Ū ()Lorg/rusherhack/client/impl/C_C0940A;
      // 057: ldc2_w -3322544538019020247
      // 05a: lload 2
      // 05b: pop2
      // 05c: pop2
      // 05d: invokevirtual org/rusherhack/client/impl/C_C0940A.Я ()Ljava/lang/String;
      // 060: ldc2_w -3319474796326991238
      // 063: lload 2
      // 064: pop2
      // 065: pop2
      // 066: checkcast java/lang/String
      // 069: invokevirtual java/lang/String.equalsIgnoreCase (Ljava/lang/String;)Z
      // 06c: ifeq 0a6
      // 06f: goto 07f
      // 072: ldc2_w -3319935172373279921
      // 075: lload 2
      // 076: pop2
      // 077: pop2
      // 078: checkcast net/minecraft/class_151
      // 07b: invokestatic org/rusherhack/client/impl/C_63D051.d (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 07e: athrow
      // 07f: sipush 24047
      // 082: ldc2_w 2278812875318703709
      // 085: lload 2
      // 086: lxor
      // 087: pop2
      // 088: pop
      // 089: ldc_w "This module profile is currently loaded!"
      // 08c: ldc2_w -3323086380647720747
      // 08f: lload 2
      // 090: pop2
      // 091: pop2
      // 092: checkcast java/lang/String
      // 095: goto 0a5
      // 098: ldc2_w -3319935172373279921
      // 09b: lload 2
      // 09c: pop2
      // 09d: pop2
      // 09e: checkcast net/minecraft/class_151
      // 0a1: invokestatic org/rusherhack/client/impl/C_63D051.d (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0a4: athrow
      // 0a5: areturn
      // 0a6: ldc2_w -3323645280399555001
      // 0a9: lload 2
      // 0aa: pop2
      // 0ab: pop2
      // 0ac: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 0af: ldc2_w -3323217639023698280
      // 0b2: lload 2
      // 0b3: pop2
      // 0b4: pop2
      // 0b5: invokevirtual org/rusherhack/client/C_D4316F.Ū ()Lorg/rusherhack/client/impl/C_C0940A;
      // 0b8: ldc2_w -3319892628815898821
      // 0bb: lload 2
      // 0bc: pop2
      // 0bd: pop2
      // 0be: invokevirtual org/rusherhack/client/impl/C_C0940A.Û ()Ljava/util/List;
      // 0c1: ldc2_w -3320098367622006059
      // 0c4: lload 2
      // 0c5: pop2
      // 0c6: pop2
      // 0c7: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 0cc: astore 5
      // 0ce: aload 5
      // 0d0: ldc2_w -3322783918049137538
      // 0d3: lload 2
      // 0d4: pop2
      // 0d5: pop2
      // 0d6: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0db: ifeq 181
      // 0de: aload 5
      // 0e0: ldc2_w -3319786214399984827
      // 0e3: lload 2
      // 0e4: pop2
      // 0e5: pop2
      // 0e6: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0eb: checkcast java/io/File
      // 0ee: dup
      // 0ef: astore 6
      // 0f1: ldc2_w -3319583753181320859
      // 0f4: lload 2
      // 0f5: pop2
      // 0f6: pop2
      // 0f7: invokevirtual java/io/File.getName ()Ljava/lang/String;
      // 0fa: sipush 11059
      // 0fd: ldc2_w 4470360778598236290
      // 100: lload 2
      // 101: lxor
      // 102: pop2
      // 103: pop
      // 104: ldc ".json"
      // 106: ldc2_w -3322969455649548207
      // 109: lload 2
      // 10a: pop2
      // 10b: pop2
      // 10c: checkcast java/lang/String
      // 10f: ldc ""
      // 111: ldc2_w -3320173952125450376
      // 114: lload 2
      // 115: pop2
      // 116: pop2
      // 117: checkcast java/lang/CharSequence
      // 11a: checkcast java/lang/CharSequence
      // 11d: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 120: dup
      // 121: astore 7
      // 123: aload 0
      // 124: ldc2_w -3319474796326991238
      // 127: lload 2
      // 128: pop2
      // 129: pop2
      // 12a: checkcast java/lang/String
      // 12d: invokevirtual java/lang/String.equalsIgnoreCase (Ljava/lang/String;)Z
      // 130: aload 4
      // 132: ifnull 143
      // 135: ifeq 0ce
      // 138: aload 6
      // 13a: ldc2_w -3322675971671113200
      // 13d: lload 2
      // 13e: pop2
      // 13f: pop2
      // 140: invokevirtual java/io/File.delete ()Z
      // 143: ifeq 0ce
      // 146: sipush 26384
      // 149: ldc2_w 8027447913022721197
      // 14c: lload 2
      // 14d: lxor
      // 14e: pop2
      // 14f: pop
      // 150: ldc_w "Deleted module profile %s"
      // 153: ldc2_w -3323086380647720747
      // 156: lload 2
      // 157: pop2
      // 158: pop2
      // 159: checkcast java/lang/String
      // 15c: bipush 2
      // 15d: bipush 3
      // 15e: ixor
      // 15f: dup
      // 160: dup
      // 161: pop2
      // 162: anewarray 122
      // 165: bipush 1
      // 166: dup
      // 167: pop2
      // 168: dup
      // 169: bipush 3
      // 16a: bipush 3
      // 16b: ixor
      // 16c: bipush 1
      // 16d: dup
      // 16e: pop2
      // 16f: aload 7
      // 171: aastore
      // 172: ldc2_w -3323110847004827152
      // 175: lload 2
      // 176: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_63D051.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17b: aload 4
      // 17d: ifnull 123
      // 180: areturn
      // 181: sipush 1947
      // 184: ldc2_w 1830667083091536940
      // 187: lload 2
      // 188: lxor
      // 189: pop2
      // 18a: pop
      // 18b: ldc "Module profile %s not found"
      // 18d: ldc2_w -3322969455649548207
      // 190: lload 2
      // 191: pop2
      // 192: pop2
      // 193: checkcast java/lang/String
      // 196: bipush 5
      // 197: bipush 2
      // 198: ishr
      // 199: dup
      // 19a: dup
      // 19b: pop2
      // 19c: anewarray 122
      // 19f: bipush 1
      // 1a0: dup
      // 1a1: pop2
      // 1a2: dup
      // 1a3: bipush 2
      // 1a4: bipush 5
      // 1a5: iand
      // 1a6: bipush 1
      // 1a7: dup
      // 1a8: pop2
      // 1a9: aload 0
      // 1aa: aastore
      // 1ab: ldc2_w -3323110847004827152
      // 1ae: lload 2
      // 1af: invokedynamic P (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_63D051.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b4: areturn
   }

   @CommandExecutor(
      subCommand = {"save"}
   )
   public String Ț() {
      long var1 = c ^ 90656172796704L;
      long var10000 = 5095026297033658642L;
      long var10001 = 5096167839250882027L;
      C_75C6FC var3 = C_D4316F.π.ʬ();
      var10001 = 5094738258427680466L;
      var3.save();
      short var4 = 10273;
      var10001 = 3359462552571696333L ^ var1;
      var10001 = 5095631340974345988L;
      return "Saved configs";
   }

   public C_63D051(Module_A8B988 var1, IFeatureConfigurable var2) {
      super(var2);
   }

   @CommandExecutor
   public String ь() {
      long var1 = c ^ 105295425166577L;
      short var10000 = 4466;
      long var10001 = 5945058952163809864L ^ var1;
      var10001 = 8171265211459401809L;
      String var3 = "Current module profile: %s";
      int var10003 = 5 >> 2;
      Object[] var5 = new Object[5 >> 2];
      int var6 = 1;
      var6 = 5 >> 3;
      boolean var10005 = true;
      long var10004 = 8170698348738062019L;
      long var9 = 8171117194154393116L;
      C_C0940A var8 = C_D4316F.π.Ū();
      long var10 = 8171746034849997485L;
      var5[var6] = var8.Я();
      return c<"P">(var3, var5, 8171179726904295796L, var1);
   }

   @CommandExecutor(
      subCommand = {"reload"}
   )
   public String ɱ() {
      long var1 = c ^ 53256937062223L;
      long var10000 = 1358478985068955005L;
      long var10001 = 1357373194242673028L;
      C_75C6FC var3 = C_D4316F.π.ʬ();
      var10001 = 1358339683340305164L;
      var3.load();
      short var4 = 16556;
      var10001 = 3816108882822326333L ^ var1;
      var10001 = 1357911985000422383L;
      return "Reloaded configs";
   }

   @Override
   public boolean isHidden() {
      int var10000 = 5 >> 3;
      boolean var10002 = true;
      return (boolean)var10000;
   }

   @CommandExecutor(
      subCommand = {"create"}
   )
   @CommandExecutor$Argument({"profile name"})
   private String ϲ(String var1) {
      long var2 = c ^ 132173350351479L;
      Setting[] var10000 = c<"P">(2301243533139235171L, var2);
      short var10002 = 11059;
      long var10003 = 4470353019012648576L ^ var2;
      String var7 = c<"u">(var1, c<"P">(".json", 2296972086997866067L, var2), "", 2300869308705212794L, var2);
      Iterator var5 = c<"u">(
         c<"u">(c<"u">(c<"À">(2297400038245419077L, var2), 2297825618162208922L, var2), 2301150490786421049L, var2), 2300969096004433111L, var2
      );
      Setting[] var4 = var10000;

      while (c<"u">(var5, 2297137841047282300L, var2)) {
         String var8 = c<"u">((File)c<"u">(var5, 2301281227216581959L, var2), 2300340201040373607L, var2);
         short var10001 = 29726;
         long var19 = 8615199063391130031L ^ var2;
         String var6;
         String var9 = var6 = c<"u">(var8, c<"P">("l[1^,", 2296850759254939351L, var2), "", 2300869308705212794L, var2);

         while (c<"u">(var9, var7, 2300442556542387320L, var2)) {
            short var10 = 11906;
            long var15 = 9102768540129823536L ^ var2;
            String var11 = c<"P">("Module profile %s already exists", 2296972086997866067L, var2);
            int var20 = 4 ^ 5;
            Object[] var16 = new Object[4 ^ 5];
            boolean var21 = true;
            int var22 = 2 & 5;
            boolean var10005 = true;
            var16[var22] = var6;
            var9 = c<"P">(var11, var16, 2297956595565359090L, var2);
            if (var4 != null) {
               return var9;
            }
         }
      }

      C_C0940A var12 = c<"u">(c<"À">(2297400038245419077L, var2), 2297825618162208922L, var2);
      int var10004 = 3 & 5;
      c<"u">(var12, var7, (boolean)(3 & 5), 2297108830462614695L, var2);
      short var13 = 32033;
      long var17 = 5361861332061214871L ^ var2;
      String var14 = c<"P">("<enc:26c67726>", 2296850759254939351L, var2);
      int var23 = 4 ^ 5;
      Object[] var18 = new Object[4 ^ 5];
      boolean var24 = true;
      int var25 = 3 ^ 3;
      boolean var26 = true;
      var18[var25] = var7;
      return c<"P">(var14, var18, 2297956595565359090L, var2);
   }

   static {
      f();
      long var0 = c ^ 139563673288489L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[17];
      int var7 = 0;
      String var6 = "\u0011d\u0001É\tÒWF\tõ\u0006\u0089\fdÐ\u000e\u000e\u0010yEÄ\u0094b\u009cYuºó\u0092õ?We\u0087$*\u0000¤põ8¿:Ï«\r]v\u008eWn)\f_¸x\tñ7w×\u001e\u0012($ \u009ey\u0086\u0019÷ì\u00817¼_¬ü\u0082Ìv\nlÕOå\u000fKH\u0013Ù\u0091\u0015ÍÓÂ8\u0018Ôz¿º¥\bÊÈ\">ÍÀ\u0090s)áü\u0015£þ¥K»\u009f86MhÌÁ'84$ \u0016\u00adåì\u001b\u0099u\u008cç\u0014\u008d\u0084Äñ¶\u0019Eià-\u007f2ý·J$\rÀu&V·à3fí\u009d\u000exo\u0019#\u0083íQ\u0011\u0010\u009dÎEél5\u000eu\u007fGÅ.u\u0005*K8ºÅM.Nx5×5\u0082÷îT\"~« \\ËÊAçk\u0090<úý\u0017]%ÆhØs\u0080^\u001fï,;\u009bB\u008aº¤ë\u008a\u00ad\u0015}\u0000\u0005\u0094o«§8Ð4Ï¾73\rT|\u001b¡¬Ä¶²§óqà/@@â\u008fw%\t,§¯\"ú¿ìk±í\u0002+¹L.àoÁ¾\u0082\u008e¸y\u0094Û\u0091\u008dñ\t\u0010ÆáLF,|\u001c#\u008f\u0013»ÿq\u0087\u008fý\u0010\u000eØèÏ\u0013Þ&æNYG$¬`È\u009ePF¼KÔ¡Øód\u0087êaê\u0015d\u001e\u0094\u0018èo\u0019á\u0000å.yÑ6ÍëY3Ñ\u009c*\u0015£çEÃ-4ÔÜZ\u0013\u0006\u009e gQqNß*#j CTÚé\u0011Häîè9\u0005ÔelBõ\u000b\u0099æë¶Ú¬\u0010D¼\u0001Ê¯Æ+$:äðÓ\r{\u0099ó@94\u00101{MÄW0\u00998Äz\u008aTuáÊ60Tkjv\u00813øA\u008fÆg\u007fÓI\bO&j\u001d\u009d\u0091òÕk¦«\r5\u001f®\u008b2}:-\u0098})\u0096°É´ÿ\u00960%\u008c»?(Lä&\u0080^Íg¿\u0089e\u0085 à\u0081\n\u0018Ã\u0014\u009c1ì~ÜÐ`ãk®\u0091¬Î}°Ê\u0017S\u000bÙ¯à\u0099R\u0087\u0010¥Òè\u008cÁGÙn\u008f®6Ü\tC\u008cþ({ \n?^S!I\u0001üÜÝ Ü&êAðÂe\u001aº\u001eE\u009eÎ\u009b{\u009fÌÄº\u0097\u0082,ÇWrÁ£";
      int var8 = "\u0011d\u0001É\tÒWF\tõ\u0006\u0089\fdÐ\u000e\u000e\u0010yEÄ\u0094b\u009cYuºó\u0092õ?We\u0087$*\u0000¤põ8¿:Ï«\r]v\u008eWn)\f_¸x\tñ7w×\u001e\u0012($ \u009ey\u0086\u0019÷ì\u00817¼_¬ü\u0082Ìv\nlÕOå\u000fKH\u0013Ù\u0091\u0015ÍÓÂ8\u0018Ôz¿º¥\bÊÈ\">ÍÀ\u0090s)áü\u0015£þ¥K»\u009f86MhÌÁ'84$ \u0016\u00adåì\u001b\u0099u\u008cç\u0014\u008d\u0084Äñ¶\u0019Eià-\u007f2ý·J$\rÀu&V·à3fí\u009d\u000exo\u0019#\u0083íQ\u0011\u0010\u009dÎEél5\u000eu\u007fGÅ.u\u0005*K8ºÅM.Nx5×5\u0082÷îT\"~« \\ËÊAçk\u0090<úý\u0017]%ÆhØs\u0080^\u001fï,;\u009bB\u008aº¤ë\u008a\u00ad\u0015}\u0000\u0005\u0094o«§8Ð4Ï¾73\rT|\u001b¡¬Ä¶²§óqà/@@â\u008fw%\t,§¯\"ú¿ìk±í\u0002+¹L.àoÁ¾\u0082\u008e¸y\u0094Û\u0091\u008dñ\t\u0010ÆáLF,|\u001c#\u008f\u0013»ÿq\u0087\u008fý\u0010\u000eØèÏ\u0013Þ&æNYG$¬`È\u009ePF¼KÔ¡Øód\u0087êaê\u0015d\u001e\u0094\u0018èo\u0019á\u0000å.yÑ6ÍëY3Ñ\u009c*\u0015£çEÃ-4ÔÜZ\u0013\u0006\u009e gQqNß*#j CTÚé\u0011Häîè9\u0005ÔelBõ\u000b\u0099æë¶Ú¬\u0010D¼\u0001Ê¯Æ+$:äðÓ\r{\u0099ó@94\u00101{MÄW0\u00998Äz\u008aTuáÊ60Tkjv\u00813øA\u008fÆg\u007fÓI\bO&j\u001d\u009d\u0091òÕk¦«\r5\u001f®\u008b2}:-\u0098})\u0096°É´ÿ\u00960%\u008c»?(Lä&\u0080^Íg¿\u0089e\u0085 à\u0081\n\u0018Ã\u0014\u009c1ì~ÜÐ`ãk®\u0091¬Î}°Ê\u0017S\u000bÙ¯à\u0099R\u0087\u0010¥Òè\u008cÁGÙn\u008f®6Ü\tC\u008cþ({ \n?^S!I\u0001üÜÝ Ü&êAðÂe\u001aº\u001eE\u009eÎ\u009b{\u009fÌÄº\u0097\u0082,ÇWrÁ£"
         .length();
      char var5 = '(';
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var6.substring(++var12, var12 + var5);
         byte var10001 = -1;

         while (true) {
            byte[] var10 = var2.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = c(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var19;
                  if ((var12 += var5) >= var8) {
                     d = var9;
                     j = new String[17];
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

                  var6 = ",Ê3\u0095\u0005%wùe³0\u001dºyq;H·Ët\u0096R:ÝP ÿn³*ò7\u0082à\u008eª3{?Â\u001f\u009eË2\u0089ÿâ¾:\tÓ\u009e\u0089*äLµ*t@Ìóp?ùd\u009eF²±³Í(¼«\u0081A\u0099\u009c*Þ§@%§0\\ÖQ\u001e0=;V¸\u001a\u000b\u0015k¼s\u0004@?ÛæÁÛ\u0089ý³\u00adB";
                  var8 = ",Ê3\u0095\u0005%wùe³0\u001dºyq;H·Ët\u0096R:ÝP ÿn³*ò7\u0082à\u008eª3{?Â\u001f\u009eË2\u0089ÿâ¾:\tÓ\u009e\u0089*äLµ*t@Ìóp?ùd\u009eF²±³Í(¼«\u0081A\u0099\u009c*Þ§@%§0\\ÖQ\u001e0=;V¸\u001a\u000b\u0015k¼s\u0004@?ÛæÁÛ\u0089ý³\u00adB"
                     .length();
                  var5 = 'H';
                  var12 = -1;
            }

            var13 = var6.substring(++var12, var12 + var5);
            var10001 = 0;
         }
      }
   }

   private static class_151 d(class_151 var0) {
      return var0;
   }

   private static String c(byte[] var0) {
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

   private static String b(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 14928;
      if (j[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])k.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               k.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/C_63D051", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = d[var5].getBytes("ISO-8859-1");
         j[var5] = c(((Cipher)var4[0]).doFinal(var9));
      }

      return j[var5];
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = b(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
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
         throw new RuntimeException("org/rusherhack/client/impl/C_63D051" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int u(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (m[var4] != null) {
         return var4;
      } else {
         Object var5 = l[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 16;
               case 1 -> 39;
               case 2 -> 14;
               case 3 -> 41;
               case 4 -> 8;
               case 5 -> 38;
               case 6 -> 40;
               case 7 -> 45;
               case 8 -> 13;
               case 9 -> 44;
               case 10 -> 15;
               case 11 -> 28;
               case 12 -> 62;
               case 13 -> 9;
               case 14 -> 0;
               case 15 -> 54;
               case 16 -> 42;
               case 17 -> 55;
               case 18 -> 43;
               case 19 -> 24;
               case 20 -> 22;
               case 21 -> 48;
               case 22 -> 52;
               case 23 -> 12;
               case 24 -> 30;
               case 25 -> 61;
               case 26 -> 21;
               case 27 -> 34;
               case 28 -> 11;
               case 29 -> 50;
               case 30 -> 19;
               case 31 -> 29;
               case 32 -> 23;
               case 33 -> 26;
               case 34 -> 6;
               case 35 -> 2;
               case 36 -> 20;
               case 37 -> 27;
               case 38 -> 63;
               case 39 -> 53;
               case 40 -> 1;
               case 41 -> 33;
               case 42 -> 36;
               case 43 -> 60;
               case 44 -> 3;
               case 45 -> 18;
               case 46 -> 4;
               case 47 -> 59;
               case 48 -> 58;
               case 49 -> 10;
               case 50 -> 17;
               case 51 -> 57;
               case 52 -> 49;
               case 53 -> 56;
               case 54 -> 51;
               case 55 -> 5;
               case 56 -> 25;
               case 57 -> 32;
               case 58 -> 7;
               case 59 -> 47;
               case 60 -> 35;
               case 61 -> 37;
               case 62 -> 46;
               default -> 31;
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

            m[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void f() {
      l[0] = "\u001cA?ExY\u0000[=\u0019bM\u0010Xv\be^\u0016\u001d9\u0005cA\u0012G1\u0004d\u00022]1\u0006kX\u001a\\6";
      l[1] = "C{5%zCHt$j\u0007[[s-#";
      l[2] = "a\u00176pW\u001c}\r4,M\bm\u000e\u007f=I\u0000k\u000b%pѺ";
      l[3] = "9\r\u0011l.=%\u0017\u001304)5\u0014X!0!3\u0011\u0002l5%&\u0013X¹";
      l[4] = void.class;
      m[4] = "java/lang/Void";
      l[5] = "\u0000HWl6\u001f\u0005\u0007gdt\u0013";
      l[6] = boolean.class;
      m[6] = "java/lang/Boolean";
      l[7] = "&\u0002\n\u0006I9:\u0018\bZS-*\u001bCKW%,\u001e\u0019\u0006R!9\u001cCĲ";
      l[8] = "6SuKI\u00046Sb\u0017E\u000b,\u0018b\tE\u001e+i0P\u0015";
      l[9] = "$;C(0\u00118!At*\u0005(\"\ne.\r.'P(+\t;%\nʇ";
      l[10] = "\u000bBTkuH\u0015JN$\u0017T\u0012W";
      l[11] = "Q)\u0018>%VM3\u001ab?B]0Qs;J[5\u000b>>NN7Qɉ";
      l[12] = "I@\u0012\u001dew`y\u000e\u0007g+zm\u001e\u0004,:}~\u0018Aq<fx\u0014\u0001ewAi\t\u001bk7u7";
      l[13] = "YfrN\u0006;Gnh\u0001a:Vue[G<";
      l[14] = "W.J]\u001cD\\![\u0012}JW*_H";
      l[15] = "Yg.k\u0011bRh?$|fRt\u000boN{Vh;o";
      l[16] = "8wop6<MWd\u007f's,Yot#)X";
      l[17] = "QdHf]$M~J:G0]}\u0001+C8[x[fN!W8I-N%KdJfL>S{N&K\u007f_dHfj?]~N&[\u0003[pJ:J?]s";
      l[18] = "G>#\u001d\u001e/Y69Rc._6;\u001bz5D10\u000e";
      l[19] = "Ux;i8k ]>&\bcbQj";
      l[20] = "\n^x?\u000f\u0004\u0016Dzc\u0015\u0010\u0006G1r\u0011\u0018\u0000Bk?\u0014\u001c\u0015@1Ӱ";
      l[21] = "\\\u00078n]!\u0007M ~20\n\u000b\u0003uW2gNxuP#\u0018\u0007>lM_";
      l[22] = "NJfz\bz\\[:jp7Bcwq\u0011-J826\u0019)YG{p\u00004%";
      l[23] = "\u001a+\u000e$c\u0006Sm\u00179\u001f\u0014Zk\u000e\"d8Lp\u0000<r2Jm\nF&DJt\u001b9o\u0002SigzuFYwZ<y\u001cD\u0016";
      l[24] = ">\u0000{Lb\u0007mXi]\u0006\u0019\u0003\u0007m@wO>@wBxu>AhO<Hy[j@\u0006";
      l[25] = "\u0010?R\u000e\tTGm\bPgé.c\fN\u0018B\\,T]\u001c:";
      l[26] = "\u0014)sj\t/W\u007f6z`˞+\u007fjkXeV%q?\u001c]";
      l[27] = "=o82Sv615z>aa\"9@\u000f}qb~!C=m+E";
      l[28] = " \u001c}~\u007f\u001dc\u001fvg\u0002ʅ\u0019X`~eQ&\\3oz!";
      l[29] = "\u0000ZX\u0018{\u0002I\u001cA\u0005\u0007\u0007T\u001fU\u0013l\u00109\u000eME8@E\bA\u0002~}P\u001b\u000eE:\u0001V\u0017I\u0003\u0007D\u0004\u000eS\u0006x\rB\u0017Nz";
      l[30] = "_a\r'g\u0005\u00109\u001e#\u001f\u0016\u001c2\u000e1c\u0010\u001a_Eeb\u0005\r.N;oM`";
      l[31] = "^_yi\u001dN\u0005\u0015ayrT\u0004TxU\u0013T\bT\u0004w\n\u0000\u001dI4|\t\u000e\u0001/";
      l[32] = "RT|\u0016*\u0010Y\nq^G\u0001\n\u0012G\t7\u001dcUk[=\u0000^\u0013g\u0001 a";
      l[33] = "\u0010;gM\u00172Kq\u007f]x F/wC\u0015L\u0017!%E\u0019qQ-\u007fXx";
      l[34] = "9./ji|=}>u\u0019'd*>\r#?`2jjv#x#R";
      l[35] = "9\u000f'\b\bon]}VfЦ\u0007UzX\u0004}x\u001c<A\u0019\u0001";
      l[36] = "\u0011\u0014@t{[\u0013_\u0005x\u001a\u001az\u0017\u0006}xJ\u0005^@de6C\u0013RvfI\nUKk\u001a";
      l[37] = "\u0012\u0013J\u001a\u0018\u0011F\u0010\n\u007f_*\u0016\u0016R\u001d\u000fU_PK\u0000s\u0013\u0012BY\u0003\fZT[D\u007f";
      l[38] = ">7Gj)\"e}_zF1u&Ad=\\9-\u0005b'a\u007f!_\u007fF";
      l[39] = "9pH\u000e+sn\"\u0012PEǣ\u0007*\u0015^'axcSG:\u001d;y\u0017M$ }uMPE'{pY\u000f\"rghH7";
      l[40] = "\u0015.\u001f,X[\u0011}\u000e3(\u001fF=\u000fK\u0012\u0018L2Z,G\u0004T#b";
      l[41] = "|`'k\u00122-60*xě\u0011g:+\n,o<p3\u001a";
      l[42] = "rE\u000fenD1F\u0004|\u0013ĚK\u0005\u001cx*\u0016%RN\"tx";
      l[43] = "@3\u007f\u0016S\u0015\tuf\u000b/\u0004\u001ets\u001dSj@3\u007f\u0016S\u0015\tuf\u000b/\u0000\u001eioN@\u0017\u00164kt\u0016W\u0010lj\u000b_\u0011\tq\u0016";
      l[44] = "j[kQS\u0017)X`H.ϣS\u001ce\\SVo_fWJ";
      l[45] = "wU&*t\beDz:\fPpKK2p\u0006#\u001a74|Ae' )aHd\u001628=X\u001c";
   }

   private static Class v(long var0, long var2) {
      Class var5 = null;
      int var4 = u(var0, var2);
      Object var6 = l[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(m[var4]);
            l[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field k(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field l(Class var0, String var1, Class var2) {
      Field var3 = k(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = l(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field w(long var0, long var2) {
      int var4 = u(var0, var2);
      Object var5 = l[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = m[var4];
         int var7 = var6.indexOf(8);
         Class var8 = v(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = v(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = k(var12, var10, var11);
            if (var13 != null) {
               l[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = l(var14[var15], var10, var11);
                  if (var13 != null) {
                     l[var4] = var13;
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
               var12 = v(992578129733186L, 0L);
            }
         }
      }
   }

   private static Method k(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method l(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = k(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = l(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method x(long var0, long var2) {
      int var4 = u(var0, var2);
      Object var5 = l[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = m[var4];
         int var7 = var6.indexOf(8);
         Class var8 = v(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = v(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = k(var23, var10, var15, var13, var14);
            if (var26 != null) {
               l[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = v(992578129733186L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = l(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     l[var4] = var19;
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
               var23 = v(992578129733186L, 0L);
            }
         }
      }
   }

   private static MethodHandle f(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'j' && var8 != 223 && var8 != 192 && var8 != 225) {
            var11 = x(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'u') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'P') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = w(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'j') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 223) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 192) {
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

   private static Object f(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = f(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("f".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_63D051" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
