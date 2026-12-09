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
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.C_D4316F;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.api.feature.command.arg.BlockReference;
import org.rusherhack.client.api.feature.module.IModule;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.local.LocalAccess;

public final class C_E8E748 extends Command {
   private static final long b = C_D10D50.a(7385683577829889753L, 1098531406106288589L, MethodHandles.lookup().lookupClass()).a(123099577021416L);
   private static final String[] c;
   private static final String[] d;
   private static final Map g = new HashMap(13);
   private static final Object[] h = new Object[54];
   private static final String[] i = new String[54];

   private void ĝ() {
      long var1 = b ^ 1562603226160L;
      long var10000 = -6487922759657049243L;
      long var10001 = -6489092724258987083L;
      C_D0D219 var6 = C_D4316F.π.Ü();
      var10001 = -6485841806764781462L;
      CopyOnWriteArrayList var7 = var6.K();
      var10001 = -6489253228721381986L;
      Iterator var5;
      Iterator var8 = var5 = var7.iterator();

      try {
         while (true) {
            var10001 = -6488855854654950901L;
            if (!var8.hasNext()) {
               return;
            }

            var10001 = -6486094039388223865L;
            IFeature var9 = (IFeature)var5.next();
            var10001 = -6489354655044863063L;
            var9.reset();
            var8 = var5;
         }
      } catch (class_151 var4) {
         var10001 = -6485928504296912176L;
         throw a(var4);
      }
   }

   @CommandExecutor
   @CommandExecutor$Argument({"feature", "setting"})
   private String q(IFeature param1, Optional<String> param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_E8E748.b J
      // 003: ldc2_w 121532993797024
      // 006: lxor
      // 007: lstore 3
      // 008: ldc2_w -2707665690913234689
      // 00b: lload 3
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_BA455E.ɖ ()Ljava/lang/String;
      // 011: astore 5
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 2
      // 018: ldc2_w -2710150347117806128
      // 01b: lload 3
      // 01c: pop2
      // 01d: pop2
      // 01e: invokevirtual java/util/Optional.isPresent ()Z
      // 021: aload 5
      // 023: ifnull 1a4
      // 026: ifeq 198
      // 029: goto 039
      // 02c: ldc2_w -2707448973110004416
      // 02f: lload 3
      // 030: pop2
      // 031: pop2
      // 032: checkcast net/minecraft/class_151
      // 035: invokestatic org/rusherhack/client/impl/C_E8E748.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 038: athrow
      // 039: aload 0
      // 03a: aload 5
      // 03c: ifnull 076
      // 03f: goto 04f
      // 042: ldc2_w -2707448973110004416
      // 045: lload 3
      // 046: pop2
      // 047: pop2
      // 048: checkcast net/minecraft/class_151
      // 04b: invokestatic org/rusherhack/client/impl/C_E8E748.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 04e: athrow
      // 04f: instanceof org/rusherhack/core/feature/IFeatureConfigurable
      // 052: ifeq 159
      // 055: goto 065
      // 058: ldc2_w -2707448973110004416
      // 05b: lload 3
      // 05c: pop2
      // 05d: pop2
      // 05e: checkcast net/minecraft/class_151
      // 061: invokestatic org/rusherhack/client/impl/C_E8E748.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 064: athrow
      // 065: aload 0
      // 066: goto 076
      // 069: ldc2_w -2707448973110004416
      // 06c: lload 3
      // 06d: pop2
      // 06e: pop2
      // 06f: checkcast net/minecraft/class_151
      // 072: invokestatic org/rusherhack/client/impl/C_E8E748.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 075: athrow
      // 076: checkcast org/rusherhack/core/feature/IFeatureConfigurable
      // 079: aload 2
      // 07a: ldc2_w -2710379046622214141
      // 07d: lload 3
      // 07e: pop2
      // 07f: pop2
      // 080: invokevirtual java/util/Optional.get ()Ljava/lang/Object;
      // 083: checkcast java/lang/String
      // 086: ldc2_w -2707514304032977915
      // 089: lload 3
      // 08a: pop2
      // 08b: pop2
      // 08c: checkcast java/lang/String
      // 08f: invokeinterface org/rusherhack/core/feature/IFeatureConfigurable.getSetting (Ljava/lang/String;)Lorg/rusherhack/core/setting/Setting; 2
      // 094: dup
      // 095: astore 6
      // 097: aload 5
      // 099: ifnull 0fb
      // 09c: ifnonnull 0f9
      // 09f: goto 0af
      // 0a2: ldc2_w -2707448973110004416
      // 0a5: lload 3
      // 0a6: pop2
      // 0a7: pop2
      // 0a8: checkcast net/minecraft/class_151
      // 0ab: invokestatic org/rusherhack/client/impl/C_E8E748.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ae: athrow
      // 0af: sipush 11048
      // 0b2: ldc2_w 4487559350121005826
      // 0b5: lload 3
      // 0b6: lxor
      // 0b7: pop2
      // 0b8: pop
      // 0b9: ldc "Could not find setting \"%s\""
      // 0bb: ldc2_w -2710877457763088027
      // 0be: lload 3
      // 0bf: pop2
      // 0c0: pop2
      // 0c1: checkcast java/lang/String
      // 0c4: bipush 5
      // 0c5: bipush 2
      // 0c6: ishr
      // 0c7: dup
      // 0c8: dup
      // 0c9: pop2
      // 0ca: anewarray 132
      // 0cd: bipush 1
      // 0ce: dup
      // 0cf: pop2
      // 0d0: dup
      // 0d1: bipush 2
      // 0d2: bipush 5
      // 0d3: iand
      // 0d4: bipush 1
      // 0d5: dup
      // 0d6: pop2
      // 0d7: aload 2
      // 0d8: ldc2_w -2710379046622214141
      // 0db: lload 3
      // 0dc: pop2
      // 0dd: pop2
      // 0de: invokevirtual java/util/Optional.get ()Ljava/lang/Object;
      // 0e1: aastore
      // 0e2: ldc2_w -2709358453800493853
      // 0e5: lload 3
      // 0e6: invokedynamic z (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_E8E748.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb: areturn
      // 0ec: ldc2_w -2707448973110004416
      // 0ef: lload 3
      // 0f0: pop2
      // 0f1: pop2
      // 0f2: checkcast net/minecraft/class_151
      // 0f5: invokestatic org/rusherhack/client/impl/C_E8E748.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0f8: athrow
      // 0f9: aload 6
      // 0fb: bipush 2
      // 0fc: bipush 3
      // 0fd: ixor
      // 0fe: dup
      // 0ff: dup
      // 100: pop2
      // 101: ldc2_w -2710740341837618526
      // 104: lload 3
      // 105: pop2
      // 106: pop2
      // 107: invokevirtual org/rusherhack/core/setting/Setting.reset (Z)V
      // 10a: bipush 127
      // 10c: ldc2_w 8767739973940226131
      // 10f: lload 3
      // 110: lxor
      // 111: pop2
      // 112: pop
      // 113: ldc "<enc:cd14c09>"
      // 115: ldc2_w -2707774173036446250
      // 118: lload 3
      // 119: pop2
      // 11a: pop2
      // 11b: checkcast java/lang/String
      // 11e: bipush 2
      // 11f: bipush 1
      // 120: dup
      // 121: pop2
      // 122: anewarray 132
      // 125: bipush 1
      // 126: dup
      // 127: pop2
      // 128: dup
      // 129: bipush 3
      // 12a: bipush 2
      // 12b: ishr
      // 12c: bipush 1
      // 12d: dup
      // 12e: pop2
      // 12f: aload 6
      // 131: ldc2_w -2710950318929668883
      // 134: lload 3
      // 135: pop2
      // 136: pop2
      // 137: invokevirtual org/rusherhack/core/setting/Setting.getName ()Ljava/lang/String;
      // 13a: aastore
      // 13b: dup
      // 13c: bipush 3
      // 13d: bipush 5
      // 13e: iand
      // 13f: dup
      // 140: dup
      // 141: pop2
      // 142: aload 0
      // 143: ldc2_w -2710968389615052525
      // 146: lload 3
      // 147: pop2
      // 148: pop2
      // 149: invokeinterface org/rusherhack/core/interfaces/INamed.getName ()Ljava/lang/String; 1
      // 14e: aastore
      // 14f: ldc2_w -2709358453800493853
      // 152: lload 3
      // 153: invokedynamic z (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_E8E748.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 158: areturn
      // 159: sipush 17723
      // 15c: ldc2_w 6103337072533433616
      // 15f: lload 3
      // 160: lxor
      // 161: pop2
      // 162: pop
      // 163: ldc "%s is not configurable"
      // 165: ldc2_w -2710877457763088027
      // 168: lload 3
      // 169: pop2
      // 16a: pop2
      // 16b: checkcast java/lang/String
      // 16e: bipush 4
      // 16f: bipush 5
      // 170: ixor
      // 171: dup
      // 172: dup
      // 173: pop2
      // 174: anewarray 132
      // 177: bipush 1
      // 178: dup
      // 179: pop2
      // 17a: dup
      // 17b: bipush 3
      // 17c: bipush 3
      // 17d: ixor
      // 17e: bipush 1
      // 17f: dup
      // 180: pop2
      // 181: aload 0
      // 182: ldc2_w -2710968389615052525
      // 185: lload 3
      // 186: pop2
      // 187: pop2
      // 188: invokeinterface org/rusherhack/core/interfaces/INamed.getName ()Ljava/lang/String; 1
      // 18d: aastore
      // 18e: ldc2_w -2709358453800493853
      // 191: lload 3
      // 192: invokedynamic z (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_E8E748.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 197: areturn
      // 198: aload 0
      // 199: ldc2_w -2710813269886467015
      // 19c: lload 3
      // 19d: pop2
      // 19e: pop2
      // 19f: invokeinterface org/rusherhack/core/feature/IFeature.reset ()Z 1
      // 1a4: ifeq 1f3
      // 1a7: sipush 19293
      // 1aa: ldc2_w 1303113961692914546
      // 1ad: lload 3
      // 1ae: lxor
      // 1af: pop2
      // 1b0: pop
      // 1b1: ldc "Reset %s"
      // 1b3: ldc2_w -2707774173036446250
      // 1b6: lload 3
      // 1b7: pop2
      // 1b8: pop2
      // 1b9: checkcast java/lang/String
      // 1bc: bipush 3
      // 1bd: bipush 5
      // 1be: iand
      // 1bf: dup
      // 1c0: dup
      // 1c1: pop2
      // 1c2: anewarray 132
      // 1c5: bipush 1
      // 1c6: dup
      // 1c7: pop2
      // 1c8: dup
      // 1c9: bipush 2
      // 1ca: bipush 5
      // 1cb: iand
      // 1cc: bipush 1
      // 1cd: dup
      // 1ce: pop2
      // 1cf: aload 0
      // 1d0: ldc2_w -2710968389615052525
      // 1d3: lload 3
      // 1d4: pop2
      // 1d5: pop2
      // 1d6: invokeinterface org/rusherhack/core/interfaces/INamed.getName ()Ljava/lang/String; 1
      // 1db: aastore
      // 1dc: ldc2_w -2709358453800493853
      // 1df: lload 3
      // 1e0: invokedynamic z (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_E8E748.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e5: areturn
      // 1e6: ldc2_w -2707448973110004416
      // 1e9: lload 3
      // 1ea: pop2
      // 1eb: pop2
      // 1ec: checkcast net/minecraft/class_151
      // 1ef: invokestatic org/rusherhack/client/impl/C_E8E748.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1f2: athrow
      // 1f3: sipush 3277
      // 1f6: ldc2_w 9196276538771481835
      // 1f9: lload 3
      // 1fa: lxor
      // 1fb: pop2
      // 1fc: pop
      // 1fd: ldc "Could not reset %s"
      // 1ff: ldc2_w -2710877457763088027
      // 202: lload 3
      // 203: pop2
      // 204: pop2
      // 205: checkcast java/lang/String
      // 208: invokestatic org/rusherhack/client/api/ui/window/WindowContentHandlerBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // 20b: bipush 2
      // 20c: bipush 3
      // 20d: ixor
      // 20e: dup
      // 20f: dup
      // 210: pop2
      // 211: anewarray 132
      // 214: bipush 1
      // 215: dup
      // 216: pop2
      // 217: dup
      // 218: bipush 3
      // 219: bipush 4
      // 21a: iand
      // 21b: bipush 1
      // 21c: dup
      // 21d: pop2
      // 21e: aload 0
      // 21f: ldc2_w -2710968389615052525
      // 222: lload 3
      // 223: pop2
      // 224: pop2
      // 225: invokeinterface org/rusherhack/core/interfaces/INamed.getName ()Ljava/lang/String; 1
      // 22a: aastore
      // 22b: ldc2_w -2709358453800493853
      // 22e: lload 3
      // 22f: invokedynamic z (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_E8E748.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 234: areturn
   }

   @CommandExecutor(
      subCommand = {"all"}
   )
   private String җ() {
      long var1 = b ^ 54906401855202L;
      short var10000 = 18537;
      long var10001 = 4080034160585313538L ^ var1;
      long var10002 = -5249713838246082898L;
      this.ɜ();
      long var10004 = -5246703860085005563L;
      this.ĝ();
      long var10003 = -5249783849811242723L;
      this.ĵ();
      var10001 = -5247165414981037932L;
      return BlockReference.$("Reset all settings");
   }

   @CommandExecutor(
      subCommand = {"modules"}
   )
   private String ɜ() {
      long var1 = b ^ 38605323684071L;
      long var10000 = 7575449197894959026L;
      long var10001 = 7575280864818521352L;
      C_C0940A var6 = C_D4316F.π.Ū();
      var10001 = 7577129085270463607L;
      List var7 = var6.ҽ();
      var10001 = 7576567049879855398L;
      Iterator var5;
      Iterator var8 = var5 = var7.iterator();

      try {
         while (true) {
            var10001 = 7576692354231320284L;
            if (!var8.hasNext()) {
               break;
            }

            var10001 = 7578398880938543696L;
            IModule var9 = (IModule)var5.next();
            var10001 = 7575218863416024494L;
            var9.reset();
            var8 = var5;
         }
      } catch (class_151 var4) {
         var10001 = 7578001354396698119L;
         throw a(var4);
      }

      short var10 = 11393;
      var10001 = 3101106049569667041L ^ var1;
      var10001 = 7576825631961020962L;
      return "Reset all modules";
   }

   public C_E8E748() {
      long var1 = b ^ 4412756633206L;
      int var10001 = 4 ^ 5;
      short var10003 = 20938;
      long var10004 = 4728949934352016436L ^ var1;
      short var7 = 1625;
      long var10005 = 8668319100281680801L ^ var1;
      super("reset", "Reset a feature's settings to their defaults");
      int var4 = 1;
      String[] var3 = new String[var10001];
      var4 = (boolean)1;
      var4 = 2 & 5;
      boolean var9 = true;
      short var8 = 490;
      var10005 = 2487895026044531729L ^ var1;
      var10005 = 556870992438861824L;
      var3[var4] = "default";
      b<"P">(this, var3, 555640024966287666L, var1);
   }

   private void ĵ() {
      long var1 = b ^ 98816634909980L;
      long var10000 = 6114230418280202825L;
      long var10001 = 6115609381694642315L;
      C_00B3D6 var6 = C_D4316F.π.ę();
      var10001 = 6115740872291980842L;
      Iterable var7 = var6.getFeatures();
      var10001 = 6115831863249385710L;
      Iterator var5;
      Iterator var8 = var5 = var7.iterator();

      try {
         while (true) {
            var10001 = 6115513697936933671L;
            if (!var8.hasNext()) {
               return;
            }

            var10001 = 6111555541069100971L;
            IFeature var9 = (IFeature)var5.next();
            var10001 = 6115174601879652997L;
            var9.reset();
            var8 = var5;
         }
      } catch (class_151 var4) {
         var10001 = 6111669296034724860L;
         throw a(var4);
      }
   }

   static {
      d();
      long var0 = b ^ 94279097112454L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[10];
      int var7 = 0;
      String var6 = "\u0085º%I'GQD*ä\u008fÐ\u0093#î\u0003\u0001YäÆoõî³c:\u00ad\u0092?\"¼\tP\u0012Þ\u0015\b\u0093X8äY\u008b! HVZÑÝ;±¸I*ø\u0087D:Æð\u001eÚ\u0081\u00033À¹Ãbz\u000fòx¼8\tM\u008báQø ïÒæMËò~Fê³\u009dpmà\u007fÁd[+\u0015Ú\u0092\u001b2üi\bÅÜ|\u0010*\u0090À6Áïw'IX\u0084¢ö)2¿0±ùð'¢\u0002ZX¹\u0002\t>§M\u000f\u0080Ñq\u0013:çOî¼Ú²i`©9\u009d+\u0000ßüòe\u008e«]+Lõ!+\u0081Y@0t+\u0019\u0097|'F¡-taÄ\u0091\u0089¹4.ö^ ÉJÉuÖn k\u0085\u009fõÄ*\\h9É:\u0010\u0083\u008e\u0096ÈÿôÕëg86E£Ð¨\u0081N\u0000*®\u001b.VØ\u000b\u001b\u0017o\t·{am)î¯(*}ì\u0006\u0001ìRä>Ó2§bz\u008f\u000b\u001dm8·ðÒ'\u00ad\u00945-\u009f\u0088(\t]²\u0011_ë\u0092^w°D§·íïPMÅ½\f¦k&Ô\u0000i`\u0006óX\u0096\u009b$Öäe \b×\u0087\u0010¥\u0087\u008fY\u0087ß^\u0000ÁJû÷\r74\u0088";
      int var8 = "\u0085º%I'GQD*ä\u008fÐ\u0093#î\u0003\u0001YäÆoõî³c:\u00ad\u0092?\"¼\tP\u0012Þ\u0015\b\u0093X8äY\u008b! HVZÑÝ;±¸I*ø\u0087D:Æð\u001eÚ\u0081\u00033À¹Ãbz\u000fòx¼8\tM\u008báQø ïÒæMËò~Fê³\u009dpmà\u007fÁd[+\u0015Ú\u0092\u001b2üi\bÅÜ|\u0010*\u0090À6Áïw'IX\u0084¢ö)2¿0±ùð'¢\u0002ZX¹\u0002\t>§M\u000f\u0080Ñq\u0013:çOî¼Ú²i`©9\u009d+\u0000ßüòe\u008e«]+Lõ!+\u0081Y@0t+\u0019\u0097|'F¡-taÄ\u0091\u0089¹4.ö^ ÉJÉuÖn k\u0085\u009fõÄ*\\h9É:\u0010\u0083\u008e\u0096ÈÿôÕëg86E£Ð¨\u0081N\u0000*®\u001b.VØ\u000b\u001b\u0017o\t·{am)î¯(*}ì\u0006\u0001ìRä>Ó2§bz\u008f\u000b\u001dm8·ðÒ'\u00ad\u00945-\u009f\u0088(\t]²\u0011_ë\u0092^w°D§·íïPMÅ½\f¦k&Ô\u0000i`\u0006óX\u0096\u009b$Öäe \b×\u0087\u0010¥\u0087\u008fY\u0087ß^\u0000ÁJû÷\r74\u0088"
         .length();
      char var5 = ' ';
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var6.substring(++var12, var12 + var5);
         byte var10001 = -1;

         while (true) {
            byte[] var10 = var2.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = b(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var19;
                  if ((var12 += var5) >= var8) {
                     c = var9;
                     d = new String[10];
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

                  var6 = "ü¶\u0012Û\u000b°dZ]Ñ\bNaaû¢¤\u0000\u008d?\u0086\u0003î:\u001fEâüàr\u0098:«,Ñ&½Û6Q(õÖ\u0095Afò³Ï.[¥6oéùøÆ;\u0099\u0094½MZaÉ\u0086\u0086\u0089ÖRmò£Ý\u0002þÒ¹»\u0016";
                  var8 = "ü¶\u0012Û\u000b°dZ]Ñ\bNaaû¢¤\u0000\u008d?\u0086\u0003î:\u001fEâüàr\u0098:«,Ñ&½Û6Q(õÖ\u0095Afò³Ï.[¥6oéùøÆ;\u0099\u0094½MZaÉ\u0086\u0086\u0089ÖRmò£Ý\u0002þÒ¹»\u0016"
                     .length();
                  var5 = '(';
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

   private static String b(byte[] var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 29252;
      if (d[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])g.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/C_E8E748", var10);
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
         d[var5] = b(((Cipher)var4[0]).doFinal(var9));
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
         throw new RuntimeException("org/rusherhack/client/impl/C_E8E748" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int m(long var0, long var2) {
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
               case 0 -> 56;
               case 1 -> 32;
               case 2 -> 12;
               case 3 -> 23;
               case 4 -> 18;
               case 5 -> 24;
               case 6 -> 61;
               case 7 -> 41;
               case 8 -> 36;
               case 9 -> 26;
               case 10 -> 55;
               case 11 -> 11;
               case 12 -> 44;
               case 13 -> 10;
               case 14 -> 3;
               case 15 -> 9;
               case 16 -> 33;
               case 17 -> 20;
               case 18 -> 58;
               case 19 -> 47;
               case 20 -> 19;
               case 21 -> 57;
               case 22 -> 6;
               case 23 -> 37;
               case 24 -> 35;
               case 25 -> 31;
               case 26 -> 52;
               case 27 -> 29;
               case 28 -> 40;
               case 29 -> 51;
               case 30 -> 62;
               case 31 -> 38;
               case 32 -> 4;
               case 33 -> 28;
               case 34 -> 1;
               case 35 -> 34;
               case 36 -> 15;
               case 37 -> 27;
               case 38 -> 60;
               case 39 -> 39;
               case 40 -> 14;
               case 41 -> 50;
               case 42 -> 63;
               case 43 -> 5;
               case 44 -> 46;
               case 45 -> 54;
               case 46 -> 16;
               case 47 -> 0;
               case 48 -> 30;
               case 49 -> 45;
               case 50 -> 49;
               case 51 -> 13;
               case 52 -> 21;
               case 53 -> 53;
               case 54 -> 25;
               case 55 -> 7;
               case 56 -> 17;
               case 57 -> 8;
               case 58 -> 2;
               case 59 -> 42;
               case 60 -> 48;
               case 61 -> 59;
               case 62 -> 43;
               default -> 22;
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

   private static void d() {
      h[0] = "\u0005bIO\u0007\u0000\u0019xK\u0013\u001d\u0014\t{\u0000\u0002\u0019\u001c\u000f~ZO\u001c\u0018\u001a|\u0000Ճ";
      h[1] = void.class;
      i[1] = "java/lang/Void";
      h[2] = "\r\u001fvGT1\u0011\u0005t\u001bN%\u0001\u0006?\nJ-\u0007\u0003eGG4\u000bCw\fG0\u0017\u001ftGE+\u000f\u0000p\u0007Bj\u0003\u001fvGd(\r\u000ez;C\"\u0007\u001ft\u0007E!";
      h[3] = "5o\u000f\u000eJD>`\u001eA7\\-g\u0017\b";
      h[4] = "'(aRF\\'(v\u000eJS=cv\u0010JF:\u0012$I\u001a";
      h[5] = "U\u00151\u0016\fKK\u001d+YkJZ\u0006&\u0003ML";
      h[6] = "dez\u0002sYojkM\u0012Wdao\u0017";
      h[7] = "\u0014\u0018q\u0002T}\b\u0002s^Ni\u0018\u00018OJa\u001e\u0004b\u0002Oe\u000b\u00068ǝ";
      h[8] = "yG\u007fu:frHn:]~vThvxo";
      h[9] = " l *X7<v\"vB#,uigF+*p3*ѵ";
      h[10] = boolean.class;
      i[10] = "java/lang/Boolean";
      h[11] = "\u00194l:\u0000A\u0005.nf\u001aU\u0015-%w\u001dF\u0013hmq\u0013@\u00034n:;r\u0013'\u007fa\u0000Q";
      h[12] = "{Q\fi\u0012agK\u000e5\buwHE$\u000ffq\r\b(\ryuM\u000fi!vgW\u0019&\u0003`WL\u0006*\u0001zp";
      h[13] = "\u001b`\u0012|]\u001fn@\u0019sLP\u0013X\ntE\u0019{";
      h[14] = "\f\u0005%fLK\u0012\r?)\u0001Q\b\u0007&u\u0010[\b\u0010}D\rN\u001f+=P\u0010W\u0012\u0001\u0012u\u0010_\u001f(:t\u0016";
      h[15] = "\f5]&N\u0012\u0010/_zT\u0006\u0000,\u0014kP\u000e\u0006)N&U\n\u0013+\u0014ԯ";
      h[16] = "dS1}5BxI3!/VhJx0+^nO\"}.Z{Mx˒";
      h[17] = "zB7\u001fs\u001cdJ-P\u0011\u0000cW";
      h[18] = "J-o@\u0012jV7m\u001c\b~F4&\r\u000fm@qn\u000b\u0001kP-m@)Y@>|\u001b\u0012zf0f\b\txP-i\f\fz";
      h[19] = "`T7\u0004Rz|N5XHnlM~ILfjH$\u0004A\u007ff\b%C\u000exfH4EW!XO>NOxLI>^Ea{n1DDcjT\u0012KSj";
      h[20] = "2Nn(\u0010\u007f.Tlt\nk>W'e\rx8\u0012zc\u0016~4Rn(1o)H`h\u0005";
      h[21] = "\bHc/4\u001d\u0014Ras.\t\u0004Q*b*\u0001\u0002Tp//\u0005\u0017V*»";
      h[22] = "*GR\u0016[S6]PJAG&^\u001b[FT \u001b\\V]C7ST[LUk|{YDC!";
      h[23] = "*'3\u0016#>4/)YB;4/*\u0019l'";
      h[24] = "\u001b0yq\u0014@n\u0010r~\u0005\u000f\u000f\u001eyu\u0001U{";
      h[25] = ">*\u0010\t\u0017\u001e*xD1Eyc(\u0018\rU\u0015!*HZ,Bg{HH@\u0000e+\u001f1";
      h[26] = "0\\P$c0$Q\u0000`SJY\u001d\u0017;8m0\u0016R11\t";
      h[27] = "#ko\u0006@\u001879;>Ů\u007f8ng\u0002\u0001\u0011;+b>";
      h[28] = "y+\tQ/\u001fi|\fZVȫ\u0017(USh\u0017~.LM1u";
      h[29] = "T\u0000\u0010r\u001e$\u000f\u000bK3/1m[\u00117\u0011\u007f\u0004]\b)H\u001dW\u0005\fpMtQ\u001c\u0012)/";
      h[30] = "?\u0005Vq{!3TW`\u001859\u0019mgd&5\u0003Y\n\">-[Tc$'3\u00026g'6jUP5v$%e";
      h[31] = "\u0014\u0016\u000eqT\nQ\u0007J-9\tB\u0016\n\u0017\u0005\u0015R\u001c\u000bvCWT\u0002v";
      h[32] = "u\u000b+\u007f#`9H{%Q6$\u0005\b(8%4\u0003+>Qd0I!.8au\b%E";
      h[33] = "VG\u0005\rf\u001b\bB\u000b\u000eVĻh\u0006\u0017\u0000lXQJTP6*";
      h[34] = "\u001c(\u0003t_|\u0019mBp4t]<IzHr[Q\bcLsL4Mr\b/!";
      h[35] = "\u007fEAXJPqSAJ6Ckr\u0006WMOvV|\u0005ZFo\u001bE\u0006DL,*";
      h[36] = "ve@eM\u000e(`Nf}ëHqP>\u0006\u000fqe]nB?";
      h[37] = ">nwM\u0014\t<?(\u0019{\u0004)>0\u001f\u0007\u0002/Sq\u0006\u0003\u0003864\u0017G_U";
      h[38] = "\u001cnd$\u0002@\u0012xd6~]\u001e}Yz\u0004O\t|8<FI\u0017\u0001";
      h[39] = "\u001bFC\u0016{2^W\u0007J\u00167IM}\u001df+ \tW\u0014if\u0019\nI\u001e*W";
      h[40] = "44(&Uznqi};;f5~<;~g*lq\u0002}y /@";
      h[41] = "vw\u001d\u000eZ&!'\u0010S`t\u001a-EK^:s+\\U\u0007X sX\f\u00021&jFU`";
      h[42] = "a5DdXHjpNm<@,$Zf@F*I\u001b\u007fDG=,^n\u0000\u001bP";
      h[43] = "jahX~p80z\u0017Nlj%i\u001aN)k:{Ww*u08f3.kb~\b0kn^";
      h[44] = "4&BzyK:&\u000fd\u0013\u001ch4z}r\u001c\u007f5H\u0019\"\u0011t*\nhi\rh43d+\u00198\"]gn\u001c\u0004";
      h[45] = "Q\tZM9\\Q\u0006BAU҃;\u000f\u0001\u001fnYW\rP@:6";
      h[46] = "n53I5\u0018<d!\u0006\u0005\u0011nv\u0019\u001e`\u0013\u00030;\u000e;\u001cj6\"\u0010b~";
      h[47] = "\u001e\u0007\rI\"7O\u001e\u0002\u0001] \u001d\u001c&Y8\"pZ\u0004Ic-\u0019\\\u001dW:O";
      h[48] = "\u000e\f\u00164\u0001u\u001a^B\fć\u0012\u0015\t\u001e0@|\u0016L\u001b\f";
      h[49] = ";t-.w\u0007/&y\u0016Ș`g-0(.\ta4.qL";
      h[50] = "\u0010\u0010O$\\#\u001cAN5?\"\u0016\u000bB#?g\u0017\u0014Pn\u0006d\t\u001e\u0013_";
      h[51] = "-,\u000fB:7s)\u0001A\nŤ\u0013;\u0002Dejy;\r\\i\u0006";
      h[52] = "<|C\u0003\u0011\u0017:e]Zs\u0010ab_T\u000f~<|C\u0003\u0011\u0017:e]Zs\u001e9dVP\u0019\u0011gc@=I\u001a\u007f&XTO\u0003a\u007f:";
      h[53] = "*\u0011\u0002\u0005L\\t\u0014\f\u0006|Υ\u0014R\u001f\u0005\u001c]%\f\u001a\u000b\u001f";
   }

   private static Class n(long var0, long var2) {
      Class var5 = null;
      int var4 = m(var0, var2);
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

   private static Field g(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field h(Class var0, String var1, Class var2) {
      Field var3 = g(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = h(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field o(long var0, long var2) {
      int var4 = m(var0, var2);
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = n(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = g(var12, var10, var11);
            if (var13 != null) {
               h[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = h(var14[var15], var10, var11);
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
               var12 = n(484821337700037L, 0L);
            }
         }
      }
   }

   private static Method g(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method h(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = g(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = h(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method p(long var0, long var2) {
      int var4 = m(var0, var2);
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = n(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = g(var23, var10, var15, var13, var14);
            if (var26 != null) {
               h[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = n(484821337700037L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = h(var27[var18], var10, var15, var13, var14);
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
               var23 = n(484821337700037L, 0L);
            }
         }
      }
   }

   private static MethodHandle d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 164 && var8 != 198 && var8 != 230 && var8 != 254) {
            var11 = p(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'P') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'z') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 164) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 198) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 230) {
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

   private static Object d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = d(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_E8E748" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
