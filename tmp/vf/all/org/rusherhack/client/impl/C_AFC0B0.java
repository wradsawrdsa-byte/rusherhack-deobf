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
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Function;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.C_D4316F;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.impl.render.C_B3684F;
import org.rusherhack.core.bind.IBindable;
import org.rusherhack.core.bind.key.IKey;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.command.argument.StringCapture;
import org.rusherhack.local.LocalAccess;

public final class C_AFC0B0 extends Command {
   private static final long b = C_D10D50.a(-804656349709293317L, 2167881179786301673L, MethodHandles.lookup().lookupClass()).a(250327268222994L);
   private static final String[] c;
   private static final String[] d;
   private static final Map g = new HashMap(13);
   private static final Object[] h = new Object[54];
   private static final String[] i = new String[54];

   @CommandExecutor(
      subCommand = {"delete", "del"}
   )
   @CommandExecutor$Argument({"macro"})
   private String Є(C_17A0D4 var1) {
      long var2 = b ^ 26011193875627L;
      long var10000 = 693659933127341171L;
      long var10001 = 696870496794702874L;
      C_A4B63F var4 = C_D4316F.π.ѐ();
      long var10002 = 695414609721854719L;
      var4.ƛ(var1);
      var10001 = 694819413119942221L;
      String var5 = var1.getName();
      short var7 = 26317;
      var10002 = 7943737632910346821L ^ var2;
      return "Removed macro " + var5;
   }

   @CommandExecutor
   @CommandExecutor$Argument({"macro"})
   private void ț(C_17A0D4 var1) {
      long var2 = b ^ 131468879631432L;
      long var10001 = 92226753962749776L;
      var1.onKeybindEvent();
   }

   @CommandExecutor(
      subCommand = {"create"}
   )
   @CommandExecutor$Argument({"name", "key"})
   private String Ӆ(String var1, Optional<IKey> var2) {
      long var3 = b ^ 20430649996660L;
      long var10000 = 2341701606990667180L;
      long var10001 = 2338719758150524357L;
      C_A4B63F var7 = C_D4316F.π.ѐ();
      long var10002 = 2338918842858638152L;
      C_17A0D4 var5;
      if ((var5 = var7.Õ(var1)) != null) {
         short var9 = 18571;
         var10002 = 6155404469624606156L ^ var3;
         String var6 = "Created macro " + var1;
         Consumer var10 = var1x -> {
            long var2x = b ^ 114195540078678L;
            long var6x = 7304012298641250446L;
            long var10001x = 7303006666002283151L;
            C_2EDE41 var7x = C_D4316F.π.ӡ();
            long var10003x = 7302364354210853862L;
            var7x.setBind(var5, (IBindable)var1x);
         };
         var10002 = 2341508614080873831L;
         var2.ifPresent(var10);
         Function var16 = var0 -> {
            long var1x = b ^ 153540428066L;
            int var10001x = 5 >> 2;
            int var10003x = 5 >> 2;
            long var10002x = -7770718796115234950L;
            String var10000x = var0.getLabel((boolean)var10001x);
            short var3x = 2939;
            var10002x = 9155349797273533028L ^ var1x;
            return " and bound to " + var10000x;
         };
         long var17 = 2341434131844947247L;
         Optional var11 = var2.map(var16);
         var17 = 2339019317188287315L;
         return var6 + var11.orElse("");
      } else {
         short var8 = 2337;
         var10002 = 1777875160321903728L ^ var3;
         short var13 = 3520;
         long var10003 = 6046920522391636107L ^ var3;
         return "Macro " + var1 + " already exists";
      }
   }

   public C_AFC0B0() {
      long var1 = b ^ 120248259572082L;
      int var10001 = 3 & 5;
      short var10003 = 32571;
      long var10004 = 1727609599240699507L ^ var1;
      String var4 = C_7B66BF.Ӿ(":&458");
      short var8 = 15324;
      long var10005 = 7113888897490238104L ^ var1;
      super(var4, C_B3684F.ȭ("Manage macros"));
      int var5 = 1;
      String[] var3 = new String[var10001];
      var5 = (boolean)1;
      var5 = 2 & 5;
      boolean var10 = true;
      short var9 = 24176;
      var10005 = 5007937310443200313L ^ var1;
      var10005 = 7240893992295972609L;
      var3[var5] = C_7B66BF.Ӿ("*6$%($");
      b<"ò">(this, var3, 7241539975318524307L, var1);
   }

   @CommandExecutor(
      subCommand = {"bind"}
   )
   @CommandExecutor$Argument({"macro", "bind"})
   private String ã(C_17A0D4 var1, IKey var2) {
      long var3 = b ^ 46314606335541L;
      long var10000 = 233727309661208301L;
      long var10001 = 232551235806387436L;
      C_2EDE41 var5 = C_D4316F.π.ӡ();
      long var10003 = 230941918434366853L;
      var5.setBind(var1, (IBindable)var2);
      var10001 = 232572154411955411L;
      String var6 = var1.getName();
      int var10002 = 3 >> 1;
      int var10004 = 3 >> 1;
      var10003 = 234176536721766509L;
      String var8 = var2.getLabel((boolean)var10002);
      short var9 = 14322;
      var10003 = 6212806818700710386L ^ var3;
      short var12 = 13214;
      long var13 = 6466285586548118931L ^ var3;
      return "Bound macro " + var6 + " to " + var8;
   }

   @CommandExecutor(
      subCommand = {"remove", "rm"}
   )
   @CommandExecutor$Argument({"macro", "command"})
   private String Ց(C_17A0D4 var1, String var2) {
      long var3 = b ^ 39946821258351L;
      String var6 = var2;

      try {
         long var7 = -2778792861890245831L;
         List var10000 = var1.ҿ();
         long var10002 = -2782063965621273734L;
         if (var10000.remove(var6)) {
            var10002 = -2783139427258405239L;
            String var9 = var1.getName();
            short var13 = 31147;
            long var15 = 1254650028920194528L ^ var3;
            short var16 = 13541;
            long var17 = 5298797367472654525L ^ var3;
            return "Removed command " + var6 + " from macro " + var9;
         }
      } catch (class_151 var5) {
         long var10001 = -2782294229544433365L;
         throw a(var5);
      }

      long var10 = -2783139427258405239L;
      String var8 = var1.getName();
      short var11 = 22952;
      long var10003 = 1337057095583294974L ^ var3;
      short var14 = 7474;
      long var10004 = 2939238317737550203L ^ var3;
      return "Command " + var2 + " does not exist in macro " + var8;
   }

   @CommandExecutor(
      subCommand = {"list"}
   )
   @CommandExecutor$Argument({"macro"})
   private String Ʈ(Optional<C_17A0D4> param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_AFC0B0.b J
      // 003: ldc2_w 137175964115295
      // 006: lxor
      // 007: lstore 2
      // 008: aload 0
      // 009: astore 6
      // 00b: ldc2_w 8385279018604978996
      // 00e: lload 2
      // 00f: pop2
      // 010: pop2
      // 011: invokestatic org/rusherhack/client/impl/C_BA455E.ɖ ()Ljava/lang/String;
      // 014: new java/lang/StringBuilder
      // 017: dup
      // 018: invokespecial java/lang/StringBuilder.<init> ()V
      // 01b: astore 5
      // 01d: astore 4
      // 01f: aload 1
      // 020: aload 4
      // 022: ifnull 05b
      // 025: ldc2_w 8381615074080658950
      // 028: lload 2
      // 029: pop2
      // 02a: pop2
      // 02b: invokevirtual java/util/Optional.isPresent ()Z
      // 02e: ifeq 1a1
      // 031: goto 041
      // 034: ldc2_w 8382068301062808603
      // 037: lload 2
      // 038: pop2
      // 039: pop2
      // 03a: checkcast net/minecraft/class_151
      // 03d: invokestatic org/rusherhack/client/impl/C_AFC0B0.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 040: athrow
      // 041: aload 1
      // 042: ldc2_w 8381637101044831527
      // 045: lload 2
      // 046: pop2
      // 047: pop2
      // 048: invokevirtual java/util/Optional.get ()Ljava/lang/Object;
      // 04b: goto 05b
      // 04e: ldc2_w 8382068301062808603
      // 051: lload 2
      // 052: pop2
      // 053: pop2
      // 054: checkcast net/minecraft/class_151
      // 057: invokestatic org/rusherhack/client/impl/C_AFC0B0.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 05a: athrow
      // 05b: checkcast org/rusherhack/client/impl/C_17A0D4
      // 05e: astore 0
      // 05f: aload 5
      // 061: aload 0
      // 062: ldc2_w 8381223069375218617
      // 065: lload 2
      // 066: pop2
      // 067: pop2
      // 068: invokevirtual org/rusherhack/client/impl/C_17A0D4.getName ()Ljava/lang/String;
      // 06b: ldc2_w 8381915168128477302
      // 06e: lload 2
      // 06f: pop2
      // 070: pop2
      // 071: checkcast java/lang/String
      // 074: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 077: sipush 23408
      // 07a: ldc2_w 6434973982957718029
      // 07d: lload 2
      // 07e: lxor
      // 07f: pop2
      // 080: pop
      // 081: ldc_w "<enc:76f65a8b>"
      // 084: ldc2_w 8381436040289855764
      // 087: lload 2
      // 088: pop2
      // 089: pop2
      // 08a: checkcast java/lang/String
      // 08d: invokestatic org/rusherhack/client/impl/render/C_B3684F.ȭ (Ljava/lang/String;)Ljava/lang/String;
      // 090: ldc2_w 8381915168128477302
      // 093: lload 2
      // 094: pop2
      // 095: pop2
      // 096: checkcast java/lang/String
      // 099: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 09c: bipush 5
      // 09d: bipush 3
      // 09e: ishr
      // 09f: bipush 1
      // 0a0: dup
      // 0a1: pop2
      // 0a2: istore 7
      // 0a4: pop
      // 0a5: iload 7
      // 0a7: aload 0
      // 0a8: ldc2_w 8385673968223233545
      // 0ab: lload 2
      // 0ac: pop2
      // 0ad: pop2
      // 0ae: invokevirtual org/rusherhack/client/impl/C_17A0D4.ҿ ()Ljava/util/List;
      // 0b1: ldc2_w 8381543293761085312
      // 0b4: lload 2
      // 0b5: pop2
      // 0b6: pop2
      // 0b7: invokeinterface java/util/List.size ()I 1
      // 0bc: if_icmpge 36f
      // 0bf: aload 0
      // 0c0: ldc2_w 8385673968223233545
      // 0c3: lload 2
      // 0c4: pop2
      // 0c5: pop2
      // 0c6: invokevirtual org/rusherhack/client/impl/C_17A0D4.ҿ ()Ljava/util/List;
      // 0c9: iload 7
      // 0cb: ldc2_w 8381842285183317597
      // 0ce: lload 2
      // 0cf: pop2
      // 0d0: pop2
      // 0d1: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 0d6: checkcast java/lang/String
      // 0d9: astore 1
      // 0da: aload 5
      // 0dc: aload 4
      // 0de: ifnull 371
      // 0e1: iload 7
      // 0e3: dup_x1
      // 0e4: bipush 3
      // 0e5: bipush 1
      // 0e6: ishr
      // 0e7: dup
      // 0e8: dup
      // 0e9: pop2
      // 0ea: iadd
      // 0eb: ldc2_w 8382703982653554129
      // 0ee: lload 2
      // 0ef: pop2
      // 0f0: pop2
      // 0f1: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 0f4: sipush 5108
      // 0f7: ldc2_w 6924329416976532121
      // 0fa: lload 2
      // 0fb: lxor
      // 0fc: pop2
      // 0fd: pop
      // 0fe: ldc_w "iw"
      // 101: ldc2_w 8381694955484655404
      // 104: lload 2
      // 105: pop2
      // 106: pop2
      // 107: checkcast java/lang/String
      // 10a: invokestatic org/rusherhack/client/impl/C_7B66BF.Ӿ (Ljava/lang/String;)Ljava/lang/String;
      // 10d: ldc2_w 8381915168128477302
      // 110: lload 2
      // 111: pop2
      // 112: pop2
      // 113: checkcast java/lang/String
      // 116: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 119: aload 1
      // 11a: ldc2_w 8381915168128477302
      // 11d: lload 2
      // 11e: pop2
      // 11f: pop2
      // 120: checkcast java/lang/String
      // 123: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 126: pop
      // 127: aload 4
      // 129: ifnull 19e
      // 12c: goto 13c
      // 12f: ldc2_w 8382068301062808603
      // 132: lload 2
      // 133: pop2
      // 134: pop2
      // 135: checkcast net/minecraft/class_151
      // 138: invokestatic org/rusherhack/client/impl/C_AFC0B0.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 13b: athrow
      // 13c: aload 0
      // 13d: ldc2_w 8385673968223233545
      // 140: lload 2
      // 141: pop2
      // 142: pop2
      // 143: invokevirtual org/rusherhack/client/impl/C_17A0D4.ҿ ()Ljava/util/List;
      // 146: ldc2_w 8381543293761085312
      // 149: lload 2
      // 14a: pop2
      // 14b: pop2
      // 14c: invokeinterface java/util/List.size ()I 1
      // 151: bipush 2
      // 152: bipush 3
      // 153: ixor
      // 154: dup
      // 155: dup
      // 156: pop2
      // 157: isub
      // 158: if_icmpeq 199
      // 15b: goto 16b
      // 15e: ldc2_w 8382068301062808603
      // 161: lload 2
      // 162: pop2
      // 163: pop2
      // 164: checkcast net/minecraft/class_151
      // 167: invokestatic org/rusherhack/client/impl/C_AFC0B0.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 16a: athrow
      // 16b: aload 5
      // 16d: ldc_w "\u0015"
      // 170: ldc2_w 8381436040289855764
      // 173: lload 2
      // 174: pop2
      // 175: pop2
      // 176: checkcast java/lang/String
      // 179: invokestatic org/rusherhack/client/impl/render/C_B3684F.ȭ (Ljava/lang/String;)Ljava/lang/String;
      // 17c: ldc2_w 8381915168128477302
      // 17f: lload 2
      // 180: pop2
      // 181: pop2
      // 182: checkcast java/lang/String
      // 185: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 188: pop
      // 189: goto 199
      // 18c: ldc2_w 8382068301062808603
      // 18f: lload 2
      // 190: pop2
      // 191: pop2
      // 192: checkcast net/minecraft/class_151
      // 195: invokestatic org/rusherhack/client/impl/C_AFC0B0.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 198: athrow
      // 199: iinc 7 1
      // 19c: iload 7
      // 19e: goto 0a7
      // 1a1: aload 5
      // 1a3: sipush 20446
      // 1a6: ldc2_w 7741965454045961894
      // 1a9: lload 2
      // 1aa: lxor
      // 1ab: pop2
      // 1ac: pop
      // 1ad: ldc_w "<enc:34341b2a>"
      // 1b0: ldc2_w 8381694955484655404
      // 1b3: lload 2
      // 1b4: pop2
      // 1b5: pop2
      // 1b6: checkcast java/lang/String
      // 1b9: invokestatic org/rusherhack/client/impl/C_7B66BF.Ӿ (Ljava/lang/String;)Ljava/lang/String;
      // 1bc: ldc2_w 8381915168128477302
      // 1bf: lload 2
      // 1c0: pop2
      // 1c1: pop2
      // 1c2: checkcast java/lang/String
      // 1c5: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 1c8: bipush 3
      // 1c9: bipush 2
      // 1ca: ishr
      // 1cb: bipush 1
      // 1cc: dup
      // 1cd: pop2
      // 1ce: istore 0
      // 1cf: pop
      // 1d0: iload 0
      // 1d1: ldc2_w 8382337323112434055
      // 1d4: lload 2
      // 1d5: pop2
      // 1d6: pop2
      // 1d7: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 1da: ldc2_w 8385600718534445550
      // 1dd: lload 2
      // 1de: pop2
      // 1df: pop2
      // 1e0: invokevirtual org/rusherhack/client/C_D4316F.ѐ ()Lorg/rusherhack/client/impl/C_A4B63F;
      // 1e3: ldc2_w 8385533447556316873
      // 1e6: lload 2
      // 1e7: pop2
      // 1e8: pop2
      // 1e9: invokevirtual org/rusherhack/client/impl/C_A4B63F.Ŭ ()Ljava/util/List;
      // 1ec: ldc2_w 8381543293761085312
      // 1ef: lload 2
      // 1f0: pop2
      // 1f1: pop2
      // 1f2: invokeinterface java/util/List.size ()I 1
      // 1f7: if_icmpge 36f
      // 1fa: ldc2_w 8382337323112434055
      // 1fd: lload 2
      // 1fe: pop2
      // 1ff: pop2
      // 200: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 203: ldc2_w 8385600718534445550
      // 206: lload 2
      // 207: pop2
      // 208: pop2
      // 209: invokevirtual org/rusherhack/client/C_D4316F.ѐ ()Lorg/rusherhack/client/impl/C_A4B63F;
      // 20c: ldc2_w 8385533447556316873
      // 20f: lload 2
      // 210: pop2
      // 211: pop2
      // 212: invokevirtual org/rusherhack/client/impl/C_A4B63F.Ŭ ()Ljava/util/List;
      // 215: iload 0
      // 216: ldc2_w 8381842285183317597
      // 219: lload 2
      // 21a: pop2
      // 21b: pop2
      // 21c: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 221: checkcast org/rusherhack/client/impl/C_17A0D4
      // 224: astore 7
      // 226: aload 5
      // 228: aload 4
      // 22a: ifnull 371
      // 22d: iload 0
      // 22e: dup_x1
      // 22f: bipush 3
      // 230: bipush 1
      // 231: ishr
      // 232: dup
      // 233: dup
      // 234: pop2
      // 235: iadd
      // 236: ldc2_w 8382703982653554129
      // 239: lload 2
      // 23a: pop2
      // 23b: pop2
      // 23c: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 23f: sipush 4737
      // 242: ldc2_w 7717880448450429935
      // 245: lload 2
      // 246: lxor
      // 247: pop2
      // 248: pop
      // 249: ldc_w ">?"
      // 24c: ldc2_w 8381436040289855764
      // 24f: lload 2
      // 250: pop2
      // 251: pop2
      // 252: checkcast java/lang/String
      // 255: invokestatic org/rusherhack/client/impl/render/C_B3684F.ȭ (Ljava/lang/String;)Ljava/lang/String;
      // 258: ldc2_w 8381915168128477302
      // 25b: lload 2
      // 25c: pop2
      // 25d: pop2
      // 25e: checkcast java/lang/String
      // 261: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 264: aload 7
      // 266: ldc2_w 8381223069375218617
      // 269: lload 2
      // 26a: pop2
      // 26b: pop2
      // 26c: invokevirtual org/rusherhack/client/impl/C_17A0D4.getName ()Ljava/lang/String;
      // 26f: ldc2_w 8381915168128477302
      // 272: lload 2
      // 273: pop2
      // 274: pop2
      // 275: checkcast java/lang/String
      // 278: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 27b: sipush 12963
      // 27e: ldc2_w 621343965651739586
      // 281: lload 2
      // 282: lxor
      // 283: pop2
      // 284: pop
      // 285: ldc_w "<enc:4e826e33>"
      // 288: ldc2_w 8381694955484655404
      // 28b: lload 2
      // 28c: pop2
      // 28d: pop2
      // 28e: checkcast java/lang/String
      // 291: invokestatic org/rusherhack/client/impl/C_7B66BF.Ӿ (Ljava/lang/String;)Ljava/lang/String;
      // 294: ldc2_w 8381915168128477302
      // 297: lload 2
      // 298: pop2
      // 299: pop2
      // 29a: checkcast java/lang/String
      // 29d: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 2a0: aload 7
      // 2a2: ldc2_w 8385673968223233545
      // 2a5: lload 2
      // 2a6: pop2
      // 2a7: pop2
      // 2a8: invokevirtual org/rusherhack/client/impl/C_17A0D4.ҿ ()Ljava/util/List;
      // 2ab: ldc2_w 8381543293761085312
      // 2ae: lload 2
      // 2af: pop2
      // 2b0: pop2
      // 2b1: invokeinterface java/util/List.size ()I 1
      // 2b6: ldc2_w 8382703982653554129
      // 2b9: lload 2
      // 2ba: pop2
      // 2bb: pop2
      // 2bc: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
      // 2bf: sipush 17786
      // 2c2: ldc2_w 7065041631657120793
      // 2c5: lload 2
      // 2c6: lxor
      // 2c7: pop2
      // 2c8: pop
      // 2c9: ldc_w "<enc:7d66a634>"
      // 2cc: ldc2_w 8381436040289855764
      // 2cf: lload 2
      // 2d0: pop2
      // 2d1: pop2
      // 2d2: checkcast java/lang/String
      // 2d5: invokestatic org/rusherhack/client/impl/render/C_B3684F.ȭ (Ljava/lang/String;)Ljava/lang/String;
      // 2d8: ldc2_w 8381915168128477302
      // 2db: lload 2
      // 2dc: pop2
      // 2dd: pop2
      // 2de: checkcast java/lang/String
      // 2e1: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 2e4: pop
      // 2e5: aload 4
      // 2e7: ifnull 36c
      // 2ea: goto 2fa
      // 2ed: ldc2_w 8382068301062808603
      // 2f0: lload 2
      // 2f1: pop2
      // 2f2: pop2
      // 2f3: checkcast net/minecraft/class_151
      // 2f6: invokestatic org/rusherhack/client/impl/C_AFC0B0.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2f9: athrow
      // 2fa: ldc2_w 8382337323112434055
      // 2fd: lload 2
      // 2fe: pop2
      // 2ff: pop2
      // 300: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 303: ldc2_w 8385600718534445550
      // 306: lload 2
      // 307: pop2
      // 308: pop2
      // 309: invokevirtual org/rusherhack/client/C_D4316F.ѐ ()Lorg/rusherhack/client/impl/C_A4B63F;
      // 30c: ldc2_w 8385533447556316873
      // 30f: lload 2
      // 310: pop2
      // 311: pop2
      // 312: invokevirtual org/rusherhack/client/impl/C_A4B63F.Ŭ ()Ljava/util/List;
      // 315: ldc2_w 8381543293761085312
      // 318: lload 2
      // 319: pop2
      // 31a: pop2
      // 31b: invokeinterface java/util/List.size ()I 1
      // 320: bipush 4
      // 321: bipush 5
      // 322: ixor
      // 323: dup
      // 324: dup
      // 325: pop2
      // 326: isub
      // 327: if_icmpeq 368
      // 32a: goto 33a
      // 32d: ldc2_w 8382068301062808603
      // 330: lload 2
      // 331: pop2
      // 332: pop2
      // 333: checkcast net/minecraft/class_151
      // 336: invokestatic org/rusherhack/client/impl/C_AFC0B0.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 339: athrow
      // 33a: aload 5
      // 33c: ldc_w "]"
      // 33f: ldc2_w 8381694955484655404
      // 342: lload 2
      // 343: pop2
      // 344: pop2
      // 345: checkcast java/lang/String
      // 348: invokestatic org/rusherhack/client/impl/C_7B66BF.Ӿ (Ljava/lang/String;)Ljava/lang/String;
      // 34b: ldc2_w 8381915168128477302
      // 34e: lload 2
      // 34f: pop2
      // 350: pop2
      // 351: checkcast java/lang/String
      // 354: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 357: pop
      // 358: goto 368
      // 35b: ldc2_w 8382068301062808603
      // 35e: lload 2
      // 35f: pop2
      // 360: pop2
      // 361: checkcast net/minecraft/class_151
      // 364: invokestatic org/rusherhack/client/impl/C_AFC0B0.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 367: athrow
      // 368: iinc 0 1
      // 36b: iload 0
      // 36c: goto 1d1
      // 36f: aload 5
      // 371: ldc2_w 8382118087647716676
      // 374: lload 2
      // 375: pop2
      // 376: pop2
      // 377: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 37a: areturn
   }

   @CommandExecutor(
      subCommand = {"add"}
   )
   @CommandExecutor$Argument({"macro", "command"})
   private String İ(C_17A0D4 var1, StringCapture var2) {
      long var3 = b ^ 70446507500976L;
      long var10001 = -5714827290286923034L;
      List var5 = var1.ҿ();
      long var10003 = -5711521683297196935L;
      String var10002 = var2.string();
      var10003 = -5711451989693044139L;
      var5.add(var10002);
      var10001 = -5711521683297196935L;
      String var10000 = var2.string();
      long var8 = -5710800546295085226L;
      String var7 = var1.getName();
      short var9 = 16020;
      var10003 = 6714339882279889684L ^ var3;
      short var12 = 12526;
      long var10004 = 6092993275745756522L ^ var3;
      return "Added command \"" + var10000 + "\" to macro " + var7;
   }

   static {
      d();
      long var0 = b ^ 87733947354927L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[22];
      int var7 = 0;
      String var6 = "\u0085¶\u008c\u001bõ\u0005 TÁVZ0e^\u0001ÿõÁ\u0083:ã©\u001aU\u0018ÑºÕÎ~n^qE\u001a\u008eÎ¤%ë\u0007®\u007fÇ?YJ\bC ±ÕYX¬SÚ\u0087g9Ü¬»,}\u0097b\\Û£\u0095ý\u001bG:glP£æ\u009a' \u000bR.¸ÐáÔýS»Ú,\u0093Þ\u0089·\u009fw±fË\u0087ù¤öQPÑ©,\u0080\u0090\u0018¶\u0089x\u0087\"\u0089\"ñô\\:ÕW\u008eûk0\u0016Q\r)²!0\u0010ML_ëP\u0013O\u001cP×jó3éÇÉ\u0010\t\u001bX®C3\u0088¥ä\u0003\u0012Y±$Íç\u00188\rGòé\u0011£ÌT\u00ad\u001dÿ6>Ë\u0013\u0005\u008a\u008b]H×ðq\u0018¤Õ\u0019w±nÇUýÓ\u0087â9©\u0000¬\u008a>(\u0012n\u0019¯\t\u0010³¢¾Ý×\u0017ÎKI7rà¶\u0088`õ \u007f_m\u0085.Â#¯õ]ö\u0097H\u0015Y¼-\fáw\u0094h\u001d1\u007f\u0013>Ó\\Îô\u007f\u0018Ë¨òÙ\u0091Í'o1çP]ªÜ3\u0097\u0095æ$'Ôk\u0088»\u0010ÅX:÷\u0014\"6\u0001\u0005Y\u0000ÐªWn©\u0010ºe:<âÚÉ¿\u0099©z>ÄùÇã ÂÍ\u009e±·7\u0019Iñ\u00935Ä{=|\u0002ôú\u0085\u0089[*®\u0083»ßh-Y\u0089\u0002c\u0010\u0013\u009d¦ðÁ\u0091®\u0087vVd\u0012n\u0085øK 3Xß\u009f\u008dÓ\u0081fë\u0094f*\u0014~mw\\¤$¨¶K\u009feá®v¼F\u0087Óæ8Æk|A=V´\u0098â\nèÔ\u0090Ö>%QJ/nbE\u000028o\u0018QòÍ=v8¯C\u0088x \fôÍ>]§Ò'£Es-ê¥%oéb\u0010¿í\u008c\u00adr\u008dèD\u0099©:Ã\"ñì\u000f(Y\u001bø\u001f·\u009bÝ<p\u007fÁZ\u001b\u0082_\u0004ú×\u001eNó'D¸\u009c5\u0088Ón\b*:ñKèkçNDÐ";
      int var8 = "\u0085¶\u008c\u001bõ\u0005 TÁVZ0e^\u0001ÿõÁ\u0083:ã©\u001aU\u0018ÑºÕÎ~n^qE\u001a\u008eÎ¤%ë\u0007®\u007fÇ?YJ\bC ±ÕYX¬SÚ\u0087g9Ü¬»,}\u0097b\\Û£\u0095ý\u001bG:glP£æ\u009a' \u000bR.¸ÐáÔýS»Ú,\u0093Þ\u0089·\u009fw±fË\u0087ù¤öQPÑ©,\u0080\u0090\u0018¶\u0089x\u0087\"\u0089\"ñô\\:ÕW\u008eûk0\u0016Q\r)²!0\u0010ML_ëP\u0013O\u001cP×jó3éÇÉ\u0010\t\u001bX®C3\u0088¥ä\u0003\u0012Y±$Íç\u00188\rGòé\u0011£ÌT\u00ad\u001dÿ6>Ë\u0013\u0005\u008a\u008b]H×ðq\u0018¤Õ\u0019w±nÇUýÓ\u0087â9©\u0000¬\u008a>(\u0012n\u0019¯\t\u0010³¢¾Ý×\u0017ÎKI7rà¶\u0088`õ \u007f_m\u0085.Â#¯õ]ö\u0097H\u0015Y¼-\fáw\u0094h\u001d1\u007f\u0013>Ó\\Îô\u007f\u0018Ë¨òÙ\u0091Í'o1çP]ªÜ3\u0097\u0095æ$'Ôk\u0088»\u0010ÅX:÷\u0014\"6\u0001\u0005Y\u0000ÐªWn©\u0010ºe:<âÚÉ¿\u0099©z>ÄùÇã ÂÍ\u009e±·7\u0019Iñ\u00935Ä{=|\u0002ôú\u0085\u0089[*®\u0083»ßh-Y\u0089\u0002c\u0010\u0013\u009d¦ðÁ\u0091®\u0087vVd\u0012n\u0085øK 3Xß\u009f\u008dÓ\u0081fë\u0094f*\u0014~mw\\¤$¨¶K\u009feá®v¼F\u0087Óæ8Æk|A=V´\u0098â\nèÔ\u0090Ö>%QJ/nbE\u000028o\u0018QòÍ=v8¯C\u0088x \fôÍ>]§Ò'£Es-ê¥%oéb\u0010¿í\u008c\u00adr\u008dèD\u0099©:Ã\"ñì\u000f(Y\u001bø\u001f·\u009bÝ<p\u007fÁZ\u001b\u0082_\u0004ú×\u001eNó'D¸\u009c5\u0088Ón\b*:ñKèkçNDÐ"
         .length();
      char var5 = 24;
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
                     d = new String[22];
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

                  var6 = "Ù.iæÉ\u0018Õ´þ\u0094\u0006·X¢jF]\u001bUËÓóAsÊâLË\u009d\u007fP\u001b \u0007Ù©\u0092&\fZñ\u0099Ãâ\u001bKÝ@lø\u009eµ\u0018;\u000b\u0092\u0007L\u0095öJq¨ÎJ";
                  var8 = "Ù.iæÉ\u0018Õ´þ\u0094\u0006·X¢jF]\u001bUËÓóAsÊâLË\u009d\u007fP\u001b \u0007Ù©\u0092&\fZñ\u0099Ãâ\u001bKÝ@lø\u009eµ\u0018;\u000b\u0092\u0007L\u0095öJq¨ÎJ"
                     .length();
                  var5 = ' ';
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 25905;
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
            throw new RuntimeException("org/rusherhack/client/impl/C_AFC0B0", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/C_AFC0B0" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 23;
               case 1 -> 57;
               case 2 -> 46;
               case 3 -> 36;
               case 4 -> 55;
               case 5 -> 7;
               case 6 -> 10;
               case 7 -> 24;
               case 8 -> 31;
               case 9 -> 29;
               case 10 -> 50;
               case 11 -> 45;
               case 12 -> 33;
               case 13 -> 41;
               case 14 -> 4;
               case 15 -> 51;
               case 16 -> 40;
               case 17 -> 27;
               case 18 -> 16;
               case 19 -> 20;
               case 20 -> 44;
               case 21 -> 14;
               case 22 -> 54;
               case 23 -> 25;
               case 24 -> 1;
               case 25 -> 12;
               case 26 -> 9;
               case 27 -> 17;
               case 28 -> 39;
               case 29 -> 32;
               case 30 -> 56;
               case 31 -> 34;
               case 32 -> 63;
               case 33 -> 19;
               case 34 -> 11;
               case 35 -> 42;
               case 36 -> 48;
               case 37 -> 53;
               case 38 -> 22;
               case 39 -> 49;
               case 40 -> 28;
               case 41 -> 6;
               case 42 -> 38;
               case 43 -> 2;
               case 44 -> 18;
               case 45 -> 26;
               case 46 -> 13;
               case 47 -> 43;
               case 48 -> 30;
               case 49 -> 8;
               case 50 -> 3;
               case 51 -> 21;
               case 52 -> 0;
               case 53 -> 62;
               case 54 -> 59;
               case 55 -> 60;
               case 56 -> 37;
               case 57 -> 61;
               case 58 -> 5;
               case 59 -> 58;
               case 60 -> 35;
               case 61 -> 52;
               case 62 -> 15;
               default -> 47;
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
      h[0] = "[B\u0014eywGX\u00169ccW[](gkQ^\u0007eboD\\]9nlPU\u0001eɦ";
      h[1] = "\u000e$w}5\b\u0005+f2H\u0010\u0016,o{";
      h[2] = "e\u0005QzE\by\u001fS&_\u001ci\u001c\u00187[\u0014o\u0019Bz^\u0010z\u001b\u0018Ȑ";
      h[3] = "}G0\u0013\u0002}}G'O\u000erg\f'Q\u000eg`}u\b^";
      h[4] = "]x\u0013\u001d\u0004eAb\u0011A\u001eqQaZP\u001ayWd\u0000\u001d\u001f}BfZΚ";
      h[5] = "I\u0017<[MGW\u001f&\u0014/[P\u0002";
      h[6] = "\u0012\nVn\\N\u000e\u0010T2FZ\u001e\u0013\u001f#BR\u0018\u0016Enѱ";
      h[7] = "6 \f\u00117>*:\u000eM-*:9E\\)\"<<\u001f\u0011,&)>EǄ";
      h[8] = ":\u001c@\u0004,z1\u0013QKQb\"\u0014X\u0002@c9\u0011R\u0000p";
      h[9] = "\u000fH)@(\u0010\u0013R+\u001c2\u0004\u0003Q`\r6\f\u0005T:@3\b\u0010V`Ô";
      h[10] = int.class;
      i[10] = "java/lang/Integer";
      h[11] = "gyZ]\u0014\rlvK\u0012u\u0003g}OH";
      h[12] = "A/#{!x_'94@}_':tna";
      h[13] = boolean.class;
      i[13] = "java/lang/Boolean";
      h[14] = "\u0000v\u0014`\"(\u001cl\u0016<8<\fo]-<4\nj\u0007`90\u001fh]\u008f";
      h[15] = "<h3u\u0003\u0000 r1)\u0019\u00140qz8\u001e\u00076462\u001f\u0011}q1\"_<\u0018\u007f-";
      h[16] = void.class;
      i[16] = "java/lang/Void";
      h[17] = "\u001d\u0019RipV\u0001\u0003P5jB\u0011\u0000\u001b$mQ\u0017EV(oN\u0013\u0005QicQ\u0015\u001eX\"lW\\8A5kM\u0015(T7vV\u0000\u000e";
      h[18] = "_NO[GbCTM\u0007]vSW\u0006\u0016ZeU\u0012J\u001c[s\u001e~A\u001bQZQRI\u0012Per][\u0010";
      h[19] = "1J<CqO-P>\u001fk[=Su\u000elH;\u00169\u0004m^pq\u0019\u0004m^?Z7\b";
      h[20] = "\u0011J.U:q\rP,\t e\u001dSg\u0018$m\u001bV=U!i\u000eTgŻ";
      h[21] = "0JRB)~,PP\u001e3j<S\u001b\u000f4y:\u0016V\u00036f>VQB\u001ai,LG\r8\u007f\u001cWX\u0001:e;";
      h[22] = "3\u001bgR\u0013[F;l]\u0002\u0014;#\u007fZ\u000b]S";
      h[23] = "s{c{\\amsy4\u0014awyas\u001dz7\\`t\u0011`pu{";
      h[24] = "C\u007f7@,b]w-\u000fdbG}5Hmy\u0007].OqbD{3";
      h[25] = "I\u001e#E^\rHG%CeĄr\u001c!\u001b\\P\u000fU7\u0016\u0007`";
      h[26] = "AB\bq\u000b\u0011\u001cX\u0002{`Ѵ}\u0003U~X\u0017\u0010\u0002\fx^,";
      h[27] = "3DQ4kH7FBl\u000eҍ\u000e\u0012Pk7\ns[Ffl:";
      h[28] = "aV\u0018WJc5_\u0014Gw{gI.K\u0011l\nY\nN\u0015ceV\u001fZ\u0017\u0000cZ\u0018R\u0019\u007fcZ\rNwjnH\b\u0010\u001cbv\u0005\u001d*";
      h[29] = "?1k[\u001c]~$9Apɡ\u000139Z\rXop}Ep";
      h[30] = "]t\"z5\u000f\tav I\u0003\u0017F#a$dRs?# \u001aVr.aI[\u0015s~s7_\u0014b<\u001a";
      h[31] = "P|\tk`RQ%\u000fm[âk=L7&X\u0005~\b([\u0002\u00068N6)\u0006\u0004+\u0016S";
      h[32] = "\u0018*\u0004;\u00074Q<\t`72B$\u000f\u0002\b\"D<\u000e\u007fKpA7b";
      h[33] = "$\u0010@\u0010_%p\u0005\u0014J#/o7_\u001dX#r\u0013%A\u001dw{\u0013C\u001aA,mo";
      h[34] = "6\u0004@\u0003h;b\u0011\u0014Y\u0014?k\u0007%\\l(?\u0012[Xm9}{";
      h[35] = "%q5-J\u0000*-43qӆL1o.\fW\"r+1qHw-)-\u001f\u000b32T";
      h[36] = "\f\u0011\">#E\b\u00131fFX\\\u0000\u0019n#Z1\u0004dc;P_G |F";
      h[37] = "!\u0017,\u0018t\u0002|\r&\u0012\u001fӖ\u001d\u00019\u000bu\u0001y]&Pb?";
      h[38] = "X4Tj<i\\6G2Y|\u0003\u001aD\"3z\u00035d-4}\u0019YC7$w_2K/ibe";
      h[39] = "\nPv\u001b$\u001bXQpzȺ\"\u001d\u0016{\u0007xL^Rdzg\u0019\u0001Px\u0014$]\u001e-";
      h[40] = "#WXl\u001aH|]\u001c,w@\u001a\u0003Mb\u000f\u0014\"_\\n\u000b) WQhJ\u0011|F]lw";
      h[41] = ";+4=dbz<pl\u001eea\u0017w*\u007f\u007fiLskzda\"0/e\u0019";
      h[42] = "t\u0005]#\u000evsTV~bcc\u0015\u0006}\r\u0018gT\u0003f\u0005v$\u0010\u001c\u001b";
      h[43] = "\u007fC\u0012\u0012/06U\u001fI\u001f$(St\u0014g5}V\n\u0010f$??E\u0015&\"8Y\u001eI}4D";
      h[44] = "9@f\\J\u0004k\u00178I1T;\u0016KDPT,\u0017y _B;\u0018{OL\u0005&\u0006\u0002JU@;@iBM\r.z";
      h[45] = "\u0003/sqK\u0006J9~*{\u0014U/\u0015w\u0010\u001cR?h4B\u0019YS*0\u0003BQ-.1\u0012\u00008";
      h[46] = "3\u001f,|D^r\bh->Lv\u0000~wR%vCwlYK5\u0007h\u0011\u0003B1\u0015ijBUuD\u0013";
      h[47] = "\u0005'<({q\u0004~:.@Ə>#/myyL'-~!\u001c\u000f {\u007f<zT| i@";
      h[48] = "6f\u001f_\u0002:bsK\u0005~4oazPO7|u\u0003M\u0005l}\u0019J@\u001b1zr\u001eUOk\u0006";
      h[49] = "i|PR\u0003\u0015(k\u0014\u0003y\u0007,c\u0002Y\u0015nkp\bU\u0015\u0013(\"\r^yS3$\u0002E\u0002\u0012$`S?";
      h[50] = "\u0000[\u0003)\u0005<\u0000[\u00165k,\u0004H;8\u0001.\r4NoR,\u0015R\u00153\t:iLD5\u0016$\u0007\u000f\u0000*k";
      h[51] = "Su Xo\u0005\u0007`t\u0002\u0013\u000f\rR?Uh\u0003\u0005vEX-_\f0yT\u007f\u000f\u001c\n/\\n\u0002Ya'D#\u0017c";
      h[52] = "h\rnG-\u00045\u0017dMFϱTKpR7Ri\u0016jX=";
      h[53] = "7\u001d/i{g~\u000b\"2K`a\u0004..&\u001a3\u00191i\"d7\u0018 +K+2X&,-pn\u00030P";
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
               var12 = n(783409382153956L, 0L);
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
               var23 = n(783409382153956L, 0L);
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
               var23 = n(783409382153956L, 0L);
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
         if (var8 != 'A' && var8 != 'f' && var8 != 232 && var8 != 218) {
            var11 = p(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 242) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 249) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'A') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'f') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 232) {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_AFC0B0" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
