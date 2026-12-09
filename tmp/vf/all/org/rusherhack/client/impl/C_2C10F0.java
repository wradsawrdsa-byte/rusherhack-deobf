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
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.StringJoiner;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.C_D4316F;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class C_2C10F0 extends AbstractCommand {
   private final C_E4830C ͺ;
   private static final long a = C_D10D50.a(-6122722331068295634L, -417942748548236910L, MethodHandles.lookup().lookupClass()).a(140301275669417L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final Object[] g = new Object[48];
   private static final String[] h = new String[48];

   @CommandExecutor(
      subCommand = {"clear"}
   )
   private String ɰ() {
      long var1 = a ^ 52916404075628L;
      short var10000 = 2487;
      long var10001 = 2697177905028089968L ^ var1;
      long var10002 = -7198103837937633078L;
      var10002 = -7199212900915070161L;
      HashMap var3 = this.ͺ.ʸ();
      var10002 = -7198922630566200005L;
      var3.clear();
      var10001 = -7198293832552661732L;
      var10002 = -7198446973849875847L;
      C_75C6FC var5 = C_D4316F.π.ʬ();
      long var10003 = -7198103837937633078L;
      var10003 = -7199011783941631468L;
      var5.saveConfig(this.ͺ);
      var10001 = -7199321535590283142L;
      return C_A4B63F.U("Cleared list of global configs");
   }

   @CommandExecutor(
      subCommand = {"remove", "rm", "del", "delete"}
   )
   @CommandExecutor$Argument({"feature", "setting"})
   private String в(IFeature param1, Optional<Setting<?>> param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_2C10F0.a J
      // 003: ldc2_w 80947248133794
      // 006: lxor
      // 007: lstore 3
      // 008: ldc2_w 6257497338786602940
      // 00b: lload 3
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_0737C0.ʋ ()[Lorg/rusherhack/core/setting/Setting;
      // 011: astore 5
      // 013: aload 0
      // 014: aload 2
      // 015: astore 0
      // 016: astore 2
      // 017: aload 0
      // 018: ldc2_w 6257261845677103547
      // 01b: lload 3
      // 01c: pop2
      // 01d: pop2
      // 01e: invokevirtual java/util/Optional.isPresent ()Z
      // 021: aload 5
      // 023: ifnull 173
      // 026: ifeq 15c
      // 029: goto 039
      // 02c: ldc2_w 6257587157454238711
      // 02f: lload 3
      // 030: pop2
      // 031: pop2
      // 032: checkcast net/minecraft/class_151
      // 035: invokestatic org/rusherhack/client/impl/C_2C10F0.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 038: athrow
      // 039: aload 2
      // 03a: ldc2_w 6256989772814103044
      // 03d: lload 3
      // 03e: pop2
      // 03f: pop2
      // 040: getfield org/rusherhack/client/impl/C_2C10F0.ͺ Lorg/rusherhack/client/impl/C_E4830C;
      // 043: aload 0
      // 044: ldc2_w 6257398652378858119
      // 047: lload 3
      // 048: pop2
      // 049: pop2
      // 04a: invokevirtual java/util/Optional.get ()Ljava/lang/Object;
      // 04d: checkcast org/rusherhack/core/interfaces/IReferenceable
      // 050: ldc2_w 6258245168170043310
      // 053: lload 3
      // 054: pop2
      // 055: pop2
      // 056: checkcast org/rusherhack/core/interfaces/IReferenceable
      // 059: invokevirtual org/rusherhack/client/impl/C_E4830C.Ī (Lorg/rusherhack/core/interfaces/IReferenceable;)Z
      // 05c: aload 5
      // 05e: ifnull 0bc
      // 061: goto 071
      // 064: ldc2_w 6257587157454238711
      // 067: lload 3
      // 068: pop2
      // 069: pop2
      // 06a: checkcast net/minecraft/class_151
      // 06d: invokestatic org/rusherhack/client/impl/C_2C10F0.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 070: athrow
      // 071: ifeq 109
      // 074: goto 084
      // 077: ldc2_w 6257587157454238711
      // 07a: lload 3
      // 07b: pop2
      // 07c: pop2
      // 07d: checkcast net/minecraft/class_151
      // 080: invokestatic org/rusherhack/client/impl/C_2C10F0.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 083: athrow
      // 084: ldc2_w 6256903253072541650
      // 087: lload 3
      // 088: pop2
      // 089: pop2
      // 08a: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 08d: ldc2_w 6257614396650848439
      // 090: lload 3
      // 091: pop2
      // 092: pop2
      // 093: invokevirtual org/rusherhack/client/C_D4316F.ʬ ()Lorg/rusherhack/client/impl/C_75C6FC;
      // 096: aload 2
      // 097: ldc2_w 6256989772814103044
      // 09a: lload 3
      // 09b: pop2
      // 09c: pop2
      // 09d: getfield org/rusherhack/client/impl/C_2C10F0.ͺ Lorg/rusherhack/client/impl/C_E4830C;
      // 0a0: ldc2_w 6258175350098958554
      // 0a3: lload 3
      // 0a4: pop2
      // 0a5: pop2
      // 0a6: checkcast org/rusherhack/client/api/config/Configuration
      // 0a9: invokevirtual org/rusherhack/client/impl/C_75C6FC.saveConfig (Lorg/rusherhack/client/api/config/Configuration;)Z
      // 0ac: goto 0bc
      // 0af: ldc2_w 6257587157454238711
      // 0b2: lload 3
      // 0b3: pop2
      // 0b4: pop2
      // 0b5: checkcast net/minecraft/class_151
      // 0b8: invokestatic org/rusherhack/client/impl/C_2C10F0.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0bb: athrow
      // 0bc: pop
      // 0bd: sipush 8851
      // 0c0: ldc2_w 2656009105473710491
      // 0c3: lload 3
      // 0c4: lxor
      // 0c5: pop2
      // 0c6: pop
      // 0c7: ldc "<enc:5b9d7666>"
      // 0c9: ldc2_w 6258024742524565890
      // 0cc: lload 3
      // 0cd: pop2
      // 0ce: pop2
      // 0cf: checkcast java/lang/String
      // 0d2: pop
      // 0d3: ldc "\u0015\u0014G\u0012\u0013DKHMF\u001fG\u001fO"
      // 0d5: bipush 4
      // 0d6: bipush 5
      // 0d7: ixor
      // 0d8: dup
      // 0d9: dup
      // 0da: pop2
      // 0db: anewarray 157
      // 0de: bipush 1
      // 0df: dup
      // 0e0: pop2
      // 0e1: dup
      // 0e2: bipush 3
      // 0e3: bipush 2
      // 0e4: ishr
      // 0e5: bipush 1
      // 0e6: dup
      // 0e7: pop2
      // 0e8: aload 0
      // 0e9: ldc2_w 6257398652378858119
      // 0ec: lload 3
      // 0ed: pop2
      // 0ee: pop2
      // 0ef: invokevirtual java/util/Optional.get ()Ljava/lang/Object;
      // 0f2: checkcast org/rusherhack/core/setting/Setting
      // 0f5: ldc2_w 6256958525506399058
      // 0f8: lload 3
      // 0f9: pop2
      // 0fa: pop2
      // 0fb: invokevirtual org/rusherhack/core/setting/Setting.getReferenceKey ()Ljava/lang/String;
      // 0fe: aastore
      // 0ff: ldc2_w 6256632757175679941
      // 102: lload 3
      // 103: invokedynamic à (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_2C10F0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 108: areturn
      // 109: new org/rusherhack/core/command/exceptions/CommandException
      // 10c: dup
      // 10d: sipush 3904
      // 110: ldc2_w 4202540123588920395
      // 113: lload 3
      // 114: lxor
      // 115: pop2
      // 116: pop
      // 117: ldc "<enc:36bcae97>"
      // 119: ldc2_w 6257934796280660660
      // 11c: lload 3
      // 11d: pop2
      // 11e: pop2
      // 11f: checkcast java/lang/String
      // 122: invokestatic org/rusherhack/client/impl/C_A4B63F.U (Ljava/lang/String;)Ljava/lang/String;
      // 125: bipush 2
      // 126: bipush 3
      // 127: ixor
      // 128: dup
      // 129: dup
      // 12a: pop2
      // 12b: anewarray 157
      // 12e: bipush 1
      // 12f: dup
      // 130: pop2
      // 131: dup
      // 132: bipush 2
      // 133: bipush 5
      // 134: iand
      // 135: bipush 1
      // 136: dup
      // 137: pop2
      // 138: aload 0
      // 139: ldc2_w 6257398652378858119
      // 13c: lload 3
      // 13d: pop2
      // 13e: pop2
      // 13f: invokevirtual java/util/Optional.get ()Ljava/lang/Object;
      // 142: checkcast org/rusherhack/core/setting/Setting
      // 145: ldc2_w 6256958525506399058
      // 148: lload 3
      // 149: pop2
      // 14a: pop2
      // 14b: invokevirtual org/rusherhack/core/setting/Setting.getReferenceKey ()Ljava/lang/String;
      // 14e: aastore
      // 14f: ldc2_w 6256632757175679941
      // 152: lload 3
      // 153: invokedynamic à (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_2C10F0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 158: invokespecial org/rusherhack/core/command/exceptions/CommandException.<init> (Ljava/lang/String;)V
      // 15b: athrow
      // 15c: aload 2
      // 15d: ldc2_w 6256989772814103044
      // 160: lload 3
      // 161: pop2
      // 162: pop2
      // 163: getfield org/rusherhack/client/impl/C_2C10F0.ͺ Lorg/rusherhack/client/impl/C_E4830C;
      // 166: aload 1
      // 167: ldc2_w 6258245168170043310
      // 16a: lload 3
      // 16b: pop2
      // 16c: pop2
      // 16d: checkcast org/rusherhack/core/interfaces/IReferenceable
      // 170: invokevirtual org/rusherhack/client/impl/C_E4830C.Ī (Lorg/rusherhack/core/interfaces/IReferenceable;)Z
      // 173: aload 5
      // 175: ifnull 1c3
      // 178: ifeq 206
      // 17b: goto 18b
      // 17e: ldc2_w 6257587157454238711
      // 181: lload 3
      // 182: pop2
      // 183: pop2
      // 184: checkcast net/minecraft/class_151
      // 187: invokestatic org/rusherhack/client/impl/C_2C10F0.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 18a: athrow
      // 18b: ldc2_w 6256903253072541650
      // 18e: lload 3
      // 18f: pop2
      // 190: pop2
      // 191: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 194: ldc2_w 6257614396650848439
      // 197: lload 3
      // 198: pop2
      // 199: pop2
      // 19a: invokevirtual org/rusherhack/client/C_D4316F.ʬ ()Lorg/rusherhack/client/impl/C_75C6FC;
      // 19d: aload 2
      // 19e: ldc2_w 6256989772814103044
      // 1a1: lload 3
      // 1a2: pop2
      // 1a3: pop2
      // 1a4: getfield org/rusherhack/client/impl/C_2C10F0.ͺ Lorg/rusherhack/client/impl/C_E4830C;
      // 1a7: ldc2_w 6258175350098958554
      // 1aa: lload 3
      // 1ab: pop2
      // 1ac: pop2
      // 1ad: checkcast org/rusherhack/client/api/config/Configuration
      // 1b0: invokevirtual org/rusherhack/client/impl/C_75C6FC.saveConfig (Lorg/rusherhack/client/api/config/Configuration;)Z
      // 1b3: goto 1c3
      // 1b6: ldc2_w 6257587157454238711
      // 1b9: lload 3
      // 1ba: pop2
      // 1bb: pop2
      // 1bc: checkcast net/minecraft/class_151
      // 1bf: invokestatic org/rusherhack/client/impl/C_2C10F0.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1c2: athrow
      // 1c3: pop
      // 1c4: sipush 12025
      // 1c7: ldc2_w 6437546459053204979
      // 1ca: lload 3
      // 1cb: lxor
      // 1cc: pop2
      // 1cd: pop
      // 1ce: ldc "<enc:6d618003>"
      // 1d0: ldc2_w 6258024742524565890
      // 1d3: lload 3
      // 1d4: pop2
      // 1d5: pop2
      // 1d6: checkcast java/lang/String
      // 1d9: pop
      // 1da: ldc "\u0015\u0014G\u0012\u0013GMG\u0018I\u0019A\u001aO"
      // 1dc: bipush 3
      // 1dd: bipush 1
      // 1de: ishr
      // 1df: dup
      // 1e0: dup
      // 1e1: pop2
      // 1e2: anewarray 157
      // 1e5: bipush 1
      // 1e6: dup
      // 1e7: pop2
      // 1e8: dup
      // 1e9: bipush 3
      // 1ea: bipush 3
      // 1eb: ixor
      // 1ec: bipush 1
      // 1ed: dup
      // 1ee: pop2
      // 1ef: aload 1
      // 1f0: ldc2_w 6257422278654075673
      // 1f3: lload 3
      // 1f4: pop2
      // 1f5: pop2
      // 1f6: invokeinterface org/rusherhack/core/feature/IFeature.getReferenceKey ()Ljava/lang/String; 1
      // 1fb: aastore
      // 1fc: ldc2_w 6256632757175679941
      // 1ff: lload 3
      // 200: invokedynamic à (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_2C10F0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 205: areturn
      // 206: new org/rusherhack/core/command/exceptions/CommandException
      // 209: dup
      // 20a: sipush 32738
      // 20d: ldc2_w 7946012716503004398
      // 210: lload 3
      // 211: lxor
      // 212: pop2
      // 213: pop
      // 214: ldc "<enc:3030a20>"
      // 216: ldc2_w 6257934796280660660
      // 219: lload 3
      // 21a: pop2
      // 21b: pop2
      // 21c: checkcast java/lang/String
      // 21f: invokestatic org/rusherhack/client/impl/C_A4B63F.U (Ljava/lang/String;)Ljava/lang/String;
      // 222: invokespecial org/rusherhack/core/command/exceptions/CommandException.<init> (Ljava/lang/String;)V
      // 225: athrow
   }

   public C_2C10F0(Module_A8B988 var1, String var2, String var3) {
      long var4 = a ^ 49407621205081L;
      super(var2, var3);
      long var10001 = 3183931870816603433L;
      long var10002 = 3183172280028035660L;
      C_75C6FC var8 = C_D4316F.π.ʬ();
      var10002 = 3180446410422197973L;
      this.ͺ = var8.Ȩ();
   }

   @CommandExecutor(
      subCommand = {"list"}
   )
   private String Շ() {
      long var1 = a ^ 75497241300720L;
      long var10003 = -1257923301153472048L;
      StringJoiner var4 = new StringJoiner("{");
      long var10000 = -1259576770138183698L;
      Setting[] var11 = C_0737C0.ʋ();
      long var10002 = -1258960361037395370L;
      var10002 = -1257851709288068685L;
      HashMap var9 = this.ͺ.ʸ();
      Setting[] var3 = var11;
      int var6 = 4 ^ 5;
      long var10001 = -1259213790669907981L;
      Set var12 = var9.keySet();
      var10001 = -1258890126818482337L;
      Iterator var10;
      Iterator var13 = var10 = var12.iterator();

      while (true) {
         var10001 = -1258778592129982737L;
         if (!var13.hasNext()) {
            var14 = var4;
            break;
         }

         var10001 = -1259355735530011728L;
         String var7 = (String)var10.next();

         try {
            int var19 = var6++;
            short var24 = 9655;
            long var10004 = 7085053779734206184L ^ var1;
            String var20 = var19 + ". " + var7;
            var10002 = -1259167204322674389L;
            var14 = var4.add(var20);
            if (var3 == null) {
               break;
            }

            var13 = var10;
         } catch (class_151 var8) {
            var10001 = -1259486818049684571L;
            throw a(var8);
         }
      }

      var10001 = -1258182275180842769L;
      return var14.toString();
   }

   @CommandExecutor(
      subCommand = {"add"}
   )
   @CommandExecutor$Argument({"feature", "setting"})
   private String ŵ(IFeature param1, Optional<Setting<?>> param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_2C10F0.a J
      // 003: ldc2_w 52190426529984
      // 006: lxor
      // 007: lstore 3
      // 008: ldc2_w -6866443224362374690
      // 00b: lload 3
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_0737C0.ʋ ()[Lorg/rusherhack/core/setting/Setting;
      // 011: astore 5
      // 013: aload 0
      // 014: aload 2
      // 015: astore 0
      // 016: astore 2
      // 017: aload 0
      // 018: ldc2_w -6866823303254921255
      // 01b: lload 3
      // 01c: pop2
      // 01d: pop2
      // 01e: invokevirtual java/util/Optional.isPresent ()Z
      // 021: aload 5
      // 023: ifnull 11e
      // 026: ifeq 107
      // 029: goto 039
      // 02c: ldc2_w -6866568085609462379
      // 02f: lload 3
      // 030: pop2
      // 031: pop2
      // 032: checkcast net/minecraft/class_151
      // 035: invokestatic org/rusherhack/client/impl/C_2C10F0.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 038: athrow
      // 039: aload 2
      // 03a: ldc2_w -6865968643789044634
      // 03d: lload 3
      // 03e: pop2
      // 03f: pop2
      // 040: getfield org/rusherhack/client/impl/C_2C10F0.ͺ Lorg/rusherhack/client/impl/C_E4830C;
      // 043: aload 0
      // 044: ldc2_w -6866626025826994971
      // 047: lload 3
      // 048: pop2
      // 049: pop2
      // 04a: invokevirtual java/util/Optional.get ()Ljava/lang/Object;
      // 04d: checkcast org/rusherhack/core/interfaces/IReferenceable
      // 050: ldc2_w -6864863196481277341
      // 053: lload 3
      // 054: pop2
      // 055: pop2
      // 056: checkcast org/rusherhack/core/interfaces/IReferenceable
      // 059: invokevirtual org/rusherhack/client/impl/C_E4830C.Ё (Lorg/rusherhack/core/interfaces/IReferenceable;)Z
      // 05c: aload 5
      // 05e: ifnull 11e
      // 061: goto 071
      // 064: ldc2_w -6866568085609462379
      // 067: lload 3
      // 068: pop2
      // 069: pop2
      // 06a: checkcast net/minecraft/class_151
      // 06d: invokestatic org/rusherhack/client/impl/C_2C10F0.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 070: athrow
      // 071: ifeq 107
      // 074: goto 084
      // 077: ldc2_w -6866568085609462379
      // 07a: lload 3
      // 07b: pop2
      // 07c: pop2
      // 07d: checkcast net/minecraft/class_151
      // 080: invokestatic org/rusherhack/client/impl/C_2C10F0.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 083: athrow
      // 084: ldc2_w -6866130489205194320
      // 087: lload 3
      // 088: pop2
      // 089: pop2
      // 08a: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 08d: ldc2_w -6866329397661305131
      // 090: lload 3
      // 091: pop2
      // 092: pop2
      // 093: invokevirtual org/rusherhack/client/C_D4316F.ʬ ()Lorg/rusherhack/client/impl/C_75C6FC;
      // 096: aload 2
      // 097: ldc2_w -6865968643789044634
      // 09a: lload 3
      // 09b: pop2
      // 09c: pop2
      // 09d: getfield org/rusherhack/client/impl/C_2C10F0.ͺ Lorg/rusherhack/client/impl/C_E4830C;
      // 0a0: ldc2_w -6864638413884297544
      // 0a3: lload 3
      // 0a4: pop2
      // 0a5: pop2
      // 0a6: checkcast org/rusherhack/client/api/config/Configuration
      // 0a9: invokevirtual org/rusherhack/client/impl/C_75C6FC.saveConfig (Lorg/rusherhack/client/api/config/Configuration;)Z
      // 0ac: pop
      // 0ad: sipush 28453
      // 0b0: ldc2_w 8699031120397046344
      // 0b3: lload 3
      // 0b4: lxor
      // 0b5: pop2
      // 0b6: pop
      // 0b7: ldc_w "<enc:331d7260>"
      // 0ba: ldc2_w -6864963146378873642
      // 0bd: lload 3
      // 0be: pop2
      // 0bf: pop2
      // 0c0: checkcast java/lang/String
      // 0c3: invokestatic org/rusherhack/client/impl/C_A4B63F.U (Ljava/lang/String;)Ljava/lang/String;
      // 0c6: bipush 5
      // 0c7: bipush 2
      // 0c8: ishr
      // 0c9: dup
      // 0ca: dup
      // 0cb: pop2
      // 0cc: anewarray 157
      // 0cf: bipush 1
      // 0d0: dup
      // 0d1: pop2
      // 0d2: dup
      // 0d3: bipush 5
      // 0d4: bipush 3
      // 0d5: ishr
      // 0d6: bipush 1
      // 0d7: dup
      // 0d8: pop2
      // 0d9: aload 0
      // 0da: ldc2_w -6866626025826994971
      // 0dd: lload 3
      // 0de: pop2
      // 0df: pop2
      // 0e0: invokevirtual java/util/Optional.get ()Ljava/lang/Object;
      // 0e3: checkcast org/rusherhack/core/setting/Setting
      // 0e6: ldc2_w -6865939625462670032
      // 0e9: lload 3
      // 0ea: pop2
      // 0eb: pop2
      // 0ec: invokevirtual org/rusherhack/core/setting/Setting.getReferenceKey ()Ljava/lang/String;
      // 0ef: aastore
      // 0f0: ldc2_w -6866194210342924889
      // 0f3: lload 3
      // 0f4: invokedynamic à (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_2C10F0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f9: areturn
      // 0fa: ldc2_w -6866568085609462379
      // 0fd: lload 3
      // 0fe: pop2
      // 0ff: pop2
      // 100: checkcast net/minecraft/class_151
      // 103: invokestatic org/rusherhack/client/impl/C_2C10F0.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 106: athrow
      // 107: aload 2
      // 108: ldc2_w -6865968643789044634
      // 10b: lload 3
      // 10c: pop2
      // 10d: pop2
      // 10e: getfield org/rusherhack/client/impl/C_2C10F0.ͺ Lorg/rusherhack/client/impl/C_E4830C;
      // 111: aload 1
      // 112: ldc2_w -6864863196481277341
      // 115: lload 3
      // 116: pop2
      // 117: pop2
      // 118: checkcast org/rusherhack/core/interfaces/IReferenceable
      // 11b: invokevirtual org/rusherhack/client/impl/C_E4830C.Ё (Lorg/rusherhack/core/interfaces/IReferenceable;)Z
      // 11e: aload 5
      // 120: ifnull 16e
      // 123: ifeq 1b3
      // 126: goto 136
      // 129: ldc2_w -6866568085609462379
      // 12c: lload 3
      // 12d: pop2
      // 12e: pop2
      // 12f: checkcast net/minecraft/class_151
      // 132: invokestatic org/rusherhack/client/impl/C_2C10F0.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 135: athrow
      // 136: ldc2_w -6866130489205194320
      // 139: lload 3
      // 13a: pop2
      // 13b: pop2
      // 13c: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 13f: ldc2_w -6866329397661305131
      // 142: lload 3
      // 143: pop2
      // 144: pop2
      // 145: invokevirtual org/rusherhack/client/C_D4316F.ʬ ()Lorg/rusherhack/client/impl/C_75C6FC;
      // 148: aload 2
      // 149: ldc2_w -6865968643789044634
      // 14c: lload 3
      // 14d: pop2
      // 14e: pop2
      // 14f: getfield org/rusherhack/client/impl/C_2C10F0.ͺ Lorg/rusherhack/client/impl/C_E4830C;
      // 152: ldc2_w -6864638413884297544
      // 155: lload 3
      // 156: pop2
      // 157: pop2
      // 158: checkcast org/rusherhack/client/api/config/Configuration
      // 15b: invokevirtual org/rusherhack/client/impl/C_75C6FC.saveConfig (Lorg/rusherhack/client/api/config/Configuration;)Z
      // 15e: goto 16e
      // 161: ldc2_w -6866568085609462379
      // 164: lload 3
      // 165: pop2
      // 166: pop2
      // 167: checkcast net/minecraft/class_151
      // 16a: invokestatic org/rusherhack/client/impl/C_2C10F0.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 16d: athrow
      // 16e: pop
      // 16f: sipush 15153
      // 172: ldc2_w 9067034863316223581
      // 175: lload 3
      // 176: lxor
      // 177: pop2
      // 178: pop
      // 179: ldc_w "<enc:6086ba82>"
      // 17c: ldc2_w -6865000195874762784
      // 17f: lload 3
      // 180: pop2
      // 181: pop2
      // 182: checkcast java/lang/String
      // 185: pop
      // 186: ldc_w "\u0015\u0014G\u0012\u0013G\u0019I\u001f\u0013HI\u001bO"
      // 189: bipush 4
      // 18a: bipush 5
      // 18b: ixor
      // 18c: dup
      // 18d: dup
      // 18e: pop2
      // 18f: anewarray 157
      // 192: bipush 1
      // 193: dup
      // 194: pop2
      // 195: dup
      // 196: bipush 5
      // 197: bipush 3
      // 198: ishr
      // 199: bipush 1
      // 19a: dup
      // 19b: pop2
      // 19c: aload 1
      // 19d: ldc2_w -6866667261610470021
      // 1a0: lload 3
      // 1a1: pop2
      // 1a2: pop2
      // 1a3: invokeinterface org/rusherhack/core/feature/IFeature.getReferenceKey ()Ljava/lang/String; 1
      // 1a8: aastore
      // 1a9: ldc2_w -6866194210342924889
      // 1ac: lload 3
      // 1ad: invokedynamic à (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_2C10F0.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b2: areturn
      // 1b3: new org/rusherhack/core/command/exceptions/CommandException
      // 1b6: dup
      // 1b7: sipush 12340
      // 1ba: ldc2_w 4563718214290525521
      // 1bd: lload 3
      // 1be: lxor
      // 1bf: pop2
      // 1c0: pop
      // 1c1: ldc_w "<enc:1065f09>"
      // 1c4: ldc2_w -6864963146378873642
      // 1c7: lload 3
      // 1c8: pop2
      // 1c9: pop2
      // 1ca: checkcast java/lang/String
      // 1cd: invokestatic org/rusherhack/client/impl/C_A4B63F.U (Ljava/lang/String;)Ljava/lang/String;
      // 1d0: invokespecial org/rusherhack/core/command/exceptions/CommandException.<init> (Ljava/lang/String;)V
      // 1d3: athrow
   }

   static {
      a();
      long var0 = a ^ 123615517255596L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[9];
      int var7 = 0;
      String var6 = "·\u0007\u0086sZCq_EÁ\u0084õ\u00853>ó8\u0094LßÊú'×Bÿ\u0012\u0096ô\u0017Ck¤Ñ~\u000bW\u0082Kª\u0015à/\u001cP^\bVº]¯5üéþþ0þ(Y\u001fFÚ\u0005V:I\nãh\u0006ø1\u0000^Ë\u009e\u0097¶¤=X¢ÎÄ]¼Òjnï\u0085òîJ} $Å½Ì \u0092¾\u0082\u00108\u0082Á¯°¯\u0080²ð\u0006\u0015r\u008ey,Æ@xÆ¤\u0086\fû\u009d\\?ï\u0006]\u0082»'$Í\u001c*ô¸¼äû3iü\u0085\u0095;H\u0087\u00ad\u0097ÞÆ<ntóf\u008e¥O\u0007½)Ì'6ãØÍñù\u0091¿\u009d\u0017@\f`¨¨8½\u0091b\u000fü\u001aF\u008dO»e\u0003OT-G\u009cê\bÕ\u009d\u0019¦\u000e,×{Õ³§)\u007f\u00ad7ïJýYµÓþôB\u0012B\\8Àt>ì\u000b\u0019D\nó8ö&á®\bt§+0x\u0088\"¸Ny\u009eÆ)¿\u0097Å@\u0098«\u0085\u008e:8§è3ýúãw\r\b\u0087\u008e8M<µÞ. 5É\u0085è6iß\u0004¤Ì8î;L/\u001e%;>#Þ\u0012\u0006¿×´W»_O)\"\u001aIõòç\u0086\r]e{N\u0004\u007f=ñÛ¾+Rß\u008b÷@'>ûL'\u0093P¥öÜn,";
      int var8 = "·\u0007\u0086sZCq_EÁ\u0084õ\u00853>ó8\u0094LßÊú'×Bÿ\u0012\u0096ô\u0017Ck¤Ñ~\u000bW\u0082Kª\u0015à/\u001cP^\bVº]¯5üéþþ0þ(Y\u001fFÚ\u0005V:I\nãh\u0006ø1\u0000^Ë\u009e\u0097¶¤=X¢ÎÄ]¼Òjnï\u0085òîJ} $Å½Ì \u0092¾\u0082\u00108\u0082Á¯°¯\u0080²ð\u0006\u0015r\u008ey,Æ@xÆ¤\u0086\fû\u009d\\?ï\u0006]\u0082»'$Í\u001c*ô¸¼äû3iü\u0085\u0095;H\u0087\u00ad\u0097ÞÆ<ntóf\u008e¥O\u0007½)Ì'6ãØÍñù\u0091¿\u009d\u0017@\f`¨¨8½\u0091b\u000fü\u001aF\u008dO»e\u0003OT-G\u009cê\bÕ\u009d\u0019¦\u000e,×{Õ³§)\u007f\u00ad7ïJýYµÓþôB\u0012B\\8Àt>ì\u000b\u0019D\nó8ö&á®\bt§+0x\u0088\"¸Ny\u009eÆ)¿\u0097Å@\u0098«\u0085\u008e:8§è3ýúãw\r\b\u0087\u008e8M<µÞ. 5É\u0085è6iß\u0004¤Ì8î;L/\u001e%;>#Þ\u0012\u0006¿×´W»_O)\"\u001aIõòç\u0086\r]e{N\u0004\u007f=ñÛ¾+Rß\u008b÷@'>ûL'\u0093P¥öÜn,"
         .length();
      char var5 = '8';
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
                     b = var9;
                     c = new String[9];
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

                  var6 = "\u000fv\u00812îüU×Pu!Ø¾ÄÓ\u0083ì\u009e\u007f\u00ad\f\u000eEå\u009a<ÁÓð>Ê\u0081B<u~~w\u009e@\u0016\u0018N\u0005\u009f\u001cáÓ0o5t\u0006(MfWü\u000eWÅ\u0005\u008be\u0018\u0083\u008d@5\b\u00adF>:@\u0087¾ÿ\u008bûÒÞè\u001c.\u0006\u0084®Zá^\t,«8B,";
                  var8 = "\u000fv\u00812îüU×Pu!Ø¾ÄÓ\u0083ì\u009e\u007f\u00ad\f\u000eEå\u009a<ÁÓð>Ê\u0081B<u~~w\u009e@\u0016\u0018N\u0005\u009f\u001cáÓ0o5t\u0006(MfWü\u000eWÅ\u0005\u008be\u0018\u0083\u008d@5\b\u00adF>:@\u0087¾ÿ\u008bûÒÞè\u001c.\u0006\u0084®Zá^\t,«8B,"
                     .length();
                  var5 = '0';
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 24016;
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
            throw new RuntimeException("org/rusherhack/client/impl/C_2C10F0", var10);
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
         c[var5] = b(((Cipher)var4[0]).doFinal(var9));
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
         throw new RuntimeException("org/rusherhack/client/impl/C_2C10F0" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (h[var4] != null) {
         return var4;
      } else {
         Object var5 = g[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 3;
               case 1 -> 60;
               case 2 -> 53;
               case 3 -> 15;
               case 4 -> 47;
               case 5 -> 5;
               case 6 -> 25;
               case 7 -> 0;
               case 8 -> 2;
               case 9 -> 13;
               case 10 -> 17;
               case 11 -> 58;
               case 12 -> 34;
               case 13 -> 40;
               case 14 -> 42;
               case 15 -> 7;
               case 16 -> 41;
               case 17 -> 55;
               case 18 -> 38;
               case 19 -> 20;
               case 20 -> 23;
               case 21 -> 32;
               case 22 -> 43;
               case 23 -> 54;
               case 24 -> 57;
               case 25 -> 62;
               case 26 -> 52;
               case 27 -> 21;
               case 28 -> 63;
               case 29 -> 56;
               case 30 -> 6;
               case 31 -> 8;
               case 32 -> 28;
               case 33 -> 36;
               case 34 -> 12;
               case 35 -> 27;
               case 36 -> 48;
               case 37 -> 29;
               case 38 -> 4;
               case 39 -> 49;
               case 40 -> 59;
               case 41 -> 16;
               case 42 -> 61;
               case 43 -> 31;
               case 44 -> 10;
               case 45 -> 44;
               case 46 -> 51;
               case 47 -> 11;
               case 48 -> 26;
               case 49 -> 50;
               case 50 -> 37;
               case 51 -> 9;
               case 52 -> 45;
               case 53 -> 14;
               case 54 -> 24;
               case 55 -> 33;
               case 56 -> 39;
               case 57 -> 22;
               case 58 -> 19;
               case 59 -> 35;
               case 60 -> 30;
               case 61 -> 1;
               case 62 -> 46;
               default -> 18;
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

            h[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      g[0] = "UQ1\u0003c@IK3_yTYHxN}\\_M\"\u0003xXJOxɱ";
      g[1] = ";5I\u0014\u0012H%=S[t\\\"<r\u0014L";
      g[2] = "\u0010`7}zX\fz5!`L\u001cy~0dD\u001a|$}a@\u000f~~¨";
      g[3] = "\u000fx z\u0012\\\u0013b\"&\bH\u0003ai7\f@\u0005d3z\u0001Y\t$$;\u000eO\tmi\u0017\u000fG\u0006c !\u0012H\u0014c(:";
      g[4] = boolean.class;
      h[4] = "java/lang/Boolean";
      g[5] = "'\u007f?1\ng;e=m\u0010s+fv|\u0014{-c,1\u0011\u007f8avζ";
      g[6] = "|~p1gOwqa~\u001aWdvh7";
      g[7] = "SV2\\\u0003.OL0\u0000\u0019:_O{\u0011\u001d2YJ!\\Ю";
      g[8] = void.class;
      h[8] = "java/lang/Void";
      g[9] = "_I@|+nCSB 1zSP\t15rUUS|0v@W\tь";
      g[10] = "D\u0012tjStX\bv6I`H\u000b='NsNNz*UdY\u0006r'Dr\u0005)A!GdY\u0005}'D`I\fv";
      g[11] = "@:FI?=\\ D\u0015%)L#\u000f\u0004!!J&UI,8FfT\u000ec?F&E\b:fL'O\u0013(0[fb\b#<J0U&.<F'O";
      g[12] = "my\u001b`'\u0006my\f<+\tw2\f\"+\u001cpC^{{";
      g[13] = "\u001fm#<cN\u0003w!`yZ\u0013tjq}R\u0015q0<xV\u0000sjɋ";
      g[14] = "oxi!Y,FAu;[p\\Ue8\u0010a[Fc}Mg@@o=Y,gQr'WlS\u000f";
      g[15] = "N`D!)^Ph^nH[Ph].fG";
      g[16] = "\rk\u000e0>k\u0011q\fl$\u007f\u0001rG}#l\u00077\u000f{-j\u0017k\f0\u0005X\u0007x\u001dk>{";
      g[17] = "[J6P}\u0010PE'\u001f\u001c\u001e[N#E";
      g[18] = ")Q^j/o5K\\65{%H\u0017'2h#\rJ!)n/M^j\u000e\u007f2WP*:";
      g[19] = "\rE\u0014\fUAxe\u001f\u0003D\u000e\u0019k\u0014\b@Tm";
      g[20] = "\u0001\u000e\u001fJAE\u001f\u0006\u0005\u0005<D\u0019\u0006\u0007L%_\u0002\u0001\fY";
      g[21] = "\u0013g\u0012MlH\ro\b\u0002\u000bI\u001ct\u0005X-O";
      g[22] = "\u0001]7^I[\u001fU-\u00114K\u001f";
      g[23] = "l\u0018\u000f\u0000\n\u0005g\u0017\u001eOg\u0001g\u000b*\u0004U\u001cc\u0017\u001a\u0004";
      g[24] = "N\to=\u0015Q\u000fQ=@Ѽ>L\u0004m1NGJ\u00134;u\u0005L\u0014v9\u0019@\u000e\u000bv@";
      g[25] = "\u0014Bg.g\u0018U\u001a5SʷwT\\w>y\u001aDBuS";
      g[26] = "4\u001dJN~\u0002uE\u00183ļm6\u0010HB%\u00140\u0007\u0011H\u001eV6\u0000SJr\u0013t\u001fS3";
      g[27] = "*P7\u0018\u0006\fb\u0004 \u0003\u007f\u0013y\u00160/\u0018\u000e~\t2dE\u000fySd\u001a\u0004\u0019qR]_@\u0016k\u00111\u001a\u0002\tkh";
      g[28] = "q*\u0006e=49~\u0011~DɰK/\u000f{90$nW)D";
      g[29] = "\u001c(ImYzOw\u0015u :\u0016\u0011SqA \u001eJ\u00135\u00117@3A2L<q";
      g[30] = "%h\u0019]&*h,\u001c_\\w\u001a.^\u0012-jc|YO&[&,QRm\"t+\fY\\";
      g[31] = "\u0010(K5k0G2O#\r\u001d+i\ty|qR;\u000e$w@\u0017k\u00069<9El[2\r";
      g[32] = "l\u001eJ\u001a.Rn\u0018O\u0018@GRWF\u00198\u0011,_@D..b\u000bL\u0007\u007fPj\r\u0011\u0011@";
      g[33] = "RU%;CuY\u0013(5sˇcX%zI8\u0013\u000b(-\u001aD";
      g[34] = "\u0004\u0000\u0000\u0015 JU\u0018\u0013\u0013^W\u0004\u0002\rw5\u000e\u0007\u0014\u001bJ:WQ\u001bq";
      g[35] = "z\u0016e-6+7_`s\u000f˯F\\<(s2\"\u0014h?hK";
      g[36] = "BFoj\rH\u0013E-gaFPsjz\u001aJMW\u0010,^YPR|i\u001cFP+";
      g[37] = "/\u0010$\u0017JA?\u000e&z_H?\u0004,z\n\u001c2P1\u0004TE(\u0013V";
      g[38] = "\u000b\u0018\u0005i[d^BZ}2r\f\u0007;k\\p\u001b\u0016\u0007m_^\f\na:\f,\u0010J\u0018h\u000bq\u001b{";
      g[39] = "(qDPC0yr\u0006]/0,`;F\u00101'v\u0006IIg(\u001c";
      g[40] = "E\u0016\u0017' ,G\u0010\u0012%N̢{R\u0014 30\u0014\u0013Lr";
      g[41] = "f\u0012D\u0007\u000f.c\u0007^\t5(`\u0012u\u0016[*w\u0003I\u0010X\u0004`\u001f/G\u000bv|_V\u0015\f+wn";
      g[42] = "D_\u0005'70\u0015G\u0016!I+@V2(97)\u0016K;22ES\t$2K";
      g[43] = ">&$;\u0000\raeg&qQ,2g?\rW*_p$\u0000R.$!<\u0013TP";
      g[44] = "XC\u0011*/\u0000H]\u0013G2\u0000Te\u000e;Q\u0003\\\u0007\u000e6l\\\u001fD\u0013G";
      g[45] = "}u%\r\u007fw/rx\u0006N`&1q\u00152\u000e}u%\r\u007fw/rx\u0006Nb%\",\u0019>i%,*|r0p:%\u0005 7-1\u0014";
      g[46] = "D\u001f\u0003Y'\t\tV\u0006\u0007\u001eΡxS\u0012WqP\u0018\u001e[R/";
      g[47] = "\f\u0000[gW)__\u0007\u007f.|\r\u000e=n\u0013l\u0018\u001a\u0006|Hu\u0013bPcHs\u0018^\u0003<\u0014ka";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = g[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(h[var4]);
            g[var4] = var5;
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = h[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               g[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     g[var4] = var13;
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
               var12 = b(1239693452363962L, 0L);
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = h[var4];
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
               g[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(1239693452363962L, 0L);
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
                     g[var4] = var19;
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
               var23 = b(1239693452363962L, 0L);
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
         if (var8 != 't' && var8 != 210 && var8 != 254 && var8 != 'p') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'k') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 224) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 't') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 210) {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_2C10F0" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
