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
import java.util.StringJoiner;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_124;
import net.minecraft.class_151;
import net.minecraft.class_243;
import org.rusherhack.client.C_D4316F;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.feature.command.ModuleCommand;
import org.rusherhack.client.api.feature.module.IModule;
import org.rusherhack.client.api.system.waypoint.Waypoint;
import org.rusherhack.client.api.ui.window.context.ContextAction;
import org.rusherhack.client.api.utils.objects.Dimension;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.command.exceptions.CommandException;
import org.rusherhack.local.LocalAccess;

public final class C_38F25F extends ModuleCommand {
   private static final long d = C_D10D50.a(657677185905374084L, 5043041337317159512L, MethodHandles.lookup().lookupClass()).a(251201065964121L);
   private static final String[] m;
   private static final String[] n;
   private static final Map o = new HashMap(13);
   private static final Object[] p = new Object[76];
   private static final String[] q = new String[76];

   @Override
   public boolean isHidden() {
      int var10000 = 2 & 5;
      boolean var10002 = true;
      return (boolean)var10000;
   }

   @CommandExecutor(
      subCommand = {"remove", "delete", "del", "rm"}
   )
   @CommandExecutor$Argument({"name"})
   private String ӧ(String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_38F25F.d J
      // 003: ldc2_w 134170429118643
      // 006: lxor
      // 007: lstore 2
      // 008: aload 0
      // 009: astore 5
      // 00b: ldc2_w -3582392698310246072
      // 00e: lload 2
      // 00f: pop2
      // 010: pop2
      // 011: invokestatic org/rusherhack/client/impl/Module_69A968.ʰ ()[Ljava/lang/String;
      // 014: ldc2_w -3581046416202213525
      // 017: lload 2
      // 018: pop2
      // 019: pop2
      // 01a: getstatic org/rusherhack/client/impl/C_A3BEC9.ѣ Lorg/rusherhack/client/impl/C_A3BEC9;
      // 01d: ldc2_w -3578295438896401484
      // 020: lload 2
      // 021: pop2
      // 022: pop2
      // 023: invokevirtual org/rusherhack/client/impl/C_A3BEC9.getServerIP ()Ljava/lang/String;
      // 026: astore 0
      // 027: astore 4
      // 029: ldc2_w -3579208630827215733
      // 02c: lload 2
      // 02d: pop2
      // 02e: pop2
      // 02f: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 032: ldc2_w -3579025869698187245
      // 035: lload 2
      // 036: pop2
      // 037: pop2
      // 038: invokevirtual org/rusherhack/client/C_D4316F.Ǿ ()Lorg/rusherhack/client/impl/C_74E8E5;
      // 03b: ldc2_w -3582040274075644871
      // 03e: lload 2
      // 03f: pop2
      // 040: pop2
      // 041: invokevirtual org/rusherhack/client/impl/C_74E8E5.getWaypoints ()Ljava/util/List;
      // 044: aload 0
      // 045: aload 1
      // 046: invokedynamic test (Ljava/lang/String;Ljava/lang/String;)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, org/rusherhack/client/impl/C_38F25F.lambda$removeWaypoint$0 (Ljava/lang/String;Ljava/lang/String;Lorg/rusherhack/client/api/system/waypoint/Waypoint;)Z, (Lorg/rusherhack/client/api/system/waypoint/Waypoint;)Z ]
      // 04b: ldc2_w -3582313849572798953
      // 04e: lload 2
      // 04f: pop2
      // 050: pop2
      // 051: checkcast java/util/function/Predicate
      // 054: invokeinterface java/util/Collection.removeIf (Ljava/util/function/Predicate;)Z 2
      // 059: dup
      // 05a: istore 0
      // 05b: aload 4
      // 05d: ifnull 09f
      // 060: ifeq 09e
      // 063: goto 073
      // 066: ldc2_w -3581587064351770419
      // 069: lload 2
      // 06a: pop2
      // 06b: pop2
      // 06c: checkcast net/minecraft/class_151
      // 06f: invokestatic org/rusherhack/client/impl/C_38F25F.e (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 072: athrow
      // 073: ldc2_w -3579208630827215733
      // 076: lload 2
      // 077: pop2
      // 078: pop2
      // 079: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 07c: ldc2_w -3579025869698187245
      // 07f: lload 2
      // 080: pop2
      // 081: pop2
      // 082: invokevirtual org/rusherhack/client/C_D4316F.Ǿ ()Lorg/rusherhack/client/impl/C_74E8E5;
      // 085: ldc2_w -3578491744781222690
      // 088: lload 2
      // 089: pop2
      // 08a: pop2
      // 08b: invokevirtual org/rusherhack/client/impl/C_74E8E5.ρ ()V
      // 08e: goto 09e
      // 091: ldc2_w -3581587064351770419
      // 094: lload 2
      // 095: pop2
      // 096: pop2
      // 097: checkcast net/minecraft/class_151
      // 09a: invokestatic org/rusherhack/client/impl/C_38F25F.e (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 09d: athrow
      // 09e: iload 0
      // 09f: ifeq 0e3
      // 0a2: sipush 7408
      // 0a5: ldc2_w 1268437505246211965
      // 0a8: lload 2
      // 0a9: lxor
      // 0aa: pop2
      // 0ab: pop
      // 0ac: ldc "Removed all waypoints with the name \"%s\""
      // 0ae: ldc2_w -3582105052061382278
      // 0b1: lload 2
      // 0b2: pop2
      // 0b3: pop2
      // 0b4: checkcast java/lang/String
      // 0b7: bipush 2
      // 0b8: bipush 3
      // 0b9: ixor
      // 0ba: dup
      // 0bb: dup
      // 0bc: pop2
      // 0bd: anewarray 150
      // 0c0: bipush 1
      // 0c1: dup
      // 0c2: pop2
      // 0c3: dup
      // 0c4: bipush 5
      // 0c5: bipush 3
      // 0c6: ishr
      // 0c7: bipush 1
      // 0c8: dup
      // 0c9: pop2
      // 0ca: aload 1
      // 0cb: aastore
      // 0cc: ldc2_w -3578117695559533852
      // 0cf: lload 2
      // 0d0: invokedynamic o (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_38F25F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: areturn
      // 0d6: ldc2_w -3581587064351770419
      // 0d9: lload 2
      // 0da: pop2
      // 0db: pop2
      // 0dc: checkcast net/minecraft/class_151
      // 0df: invokestatic org/rusherhack/client/impl/C_38F25F.e (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e2: athrow
      // 0e3: sipush 21739
      // 0e6: ldc2_w 400257723755489142
      // 0e9: lload 2
      // 0ea: lxor
      // 0eb: pop2
      // 0ec: pop
      // 0ed: ldc "Could not find any waypoints with the name \"%s\""
      // 0ef: ldc2_w -3580547460576409601
      // 0f2: lload 2
      // 0f3: pop2
      // 0f4: pop2
      // 0f5: checkcast java/lang/String
      // 0f8: bipush 3
      // 0f9: bipush 5
      // 0fa: iand
      // 0fb: dup
      // 0fc: dup
      // 0fd: pop2
      // 0fe: anewarray 150
      // 101: bipush 1
      // 102: dup
      // 103: pop2
      // 104: dup
      // 105: bipush 3
      // 106: bipush 4
      // 107: iand
      // 108: bipush 1
      // 109: dup
      // 10a: pop2
      // 10b: aload 1
      // 10c: aastore
      // 10d: ldc2_w -3578117695559533852
      // 110: lload 2
      // 111: invokedynamic o (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_38F25F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 116: areturn
   }

   @CommandExecutor(
      subCommand = {"add"}
   )
   @CommandExecutor$Argument({"name", "x", "z", "dimension", "server"})
   public String û(String var1, double var2, double var4, Optional<Dimension> var6, Optional<String> var7) {
      long var8 = d ^ 33579919342731L;

      try {
         long var13 = 7668537941201587062L;
         if (d<"¢">(Globals.mc, 7671759464580596719L, var8) == null) {
            short var10002 = 15708;
            long var15 = 1006326851897633523L ^ var8;
            var15 = 7670099534542957890L;
            throw new CommandException(ContextAction.$("Please specify the Y coordinate"));
         }
      } catch (class_151 var10) {
         long var10001 = 7670686822170631413L;
         throw e(var10);
      }

      long var10003 = 7668537941201587062L;
      double var14 = d<"m">(d<"¢">(Globals.mc, 7671759464580596719L, var8), 7669089790229972379L, var8);
      long var10007 = 7669714058965692371L;
      return this.ɲ(var1, var2, var14, var4, var6, var7);
   }

   @CommandExecutor(
      subCommand = {"toggle"}
   )
   @CommandExecutor$Argument({"name"})
   private String Տ(String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_38F25F.d J
      // 003: ldc2_w 116465805418216
      // 006: lxor
      // 007: lstore 2
      // 008: aload 0
      // 009: astore 6
      // 00b: ldc2_w 5193735829011449619
      // 00e: lload 2
      // 00f: pop2
      // 010: pop2
      // 011: invokestatic org/rusherhack/client/impl/Module_69A968.ʰ ()[Ljava/lang/String;
      // 014: ldc2_w 5194482894460244272
      // 017: lload 2
      // 018: pop2
      // 019: pop2
      // 01a: getstatic org/rusherhack/client/impl/C_A3BEC9.ѣ Lorg/rusherhack/client/impl/C_A3BEC9;
      // 01d: ldc2_w 5191599975793718767
      // 020: lload 2
      // 021: pop2
      // 022: pop2
      // 023: invokevirtual org/rusherhack/client/impl/C_A3BEC9.getServerIP ()Ljava/lang/String;
      // 026: astore 5
      // 028: astore 4
      // 02a: ldc2_w 5192485194945341717
      // 02d: lload 2
      // 02e: pop2
      // 02f: pop2
      // 030: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 033: ldc2_w 5194410973565820589
      // 036: lload 2
      // 037: pop2
      // 038: pop2
      // 039: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 03c: ifnonnull 06a
      // 03f: ldc2_w 5192381387373122256
      // 042: lload 2
      // 043: pop2
      // 044: pop2
      // 045: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 048: ldc2_w 5192559133047735880
      // 04b: lload 2
      // 04c: pop2
      // 04d: pop2
      // 04e: invokevirtual org/rusherhack/client/C_D4316F.Ǿ ()Lorg/rusherhack/client/impl/C_74E8E5;
      // 051: ldc2_w 5192961202890050146
      // 054: lload 2
      // 055: pop2
      // 056: pop2
      // 057: invokevirtual org/rusherhack/client/impl/C_74E8E5.getWaypoints ()Ljava/util/List;
      // 05a: goto 08a
      // 05d: ldc2_w 5192850896796270230
      // 060: lload 2
      // 061: pop2
      // 062: pop2
      // 063: checkcast net/minecraft/class_151
      // 066: invokestatic org/rusherhack/client/impl/C_38F25F.e (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 069: athrow
      // 06a: ldc2_w 5192381387373122256
      // 06d: lload 2
      // 06e: pop2
      // 06f: pop2
      // 070: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 073: ldc2_w 5192559133047735880
      // 076: lload 2
      // 077: pop2
      // 078: pop2
      // 079: invokevirtual org/rusherhack/client/C_D4316F.Ǿ ()Lorg/rusherhack/client/impl/C_74E8E5;
      // 07c: aload 5
      // 07e: ldc2_w 5191847511556821137
      // 081: lload 2
      // 082: pop2
      // 083: pop2
      // 084: checkcast java/lang/String
      // 087: invokevirtual org/rusherhack/client/impl/C_74E8E5.getWaypointsForServer (Ljava/lang/String;)Ljava/util/List;
      // 08a: astore 0
      // 08b: aload 0
      // 08c: ldc2_w 5194601243615465582
      // 08f: lload 2
      // 090: pop2
      // 091: pop2
      // 092: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 097: astore 5
      // 099: aload 5
      // 09b: ldc2_w 5193082314988327865
      // 09e: lload 2
      // 09f: pop2
      // 0a0: pop2
      // 0a1: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0a6: ifeq 1df
      // 0a9: aload 5
      // 0ab: ldc2_w 5194775521633363939
      // 0ae: lload 2
      // 0af: pop2
      // 0b0: pop2
      // 0b1: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0b6: checkcast org/rusherhack/client/api/system/waypoint/Waypoint
      // 0b9: dup
      // 0ba: astore 0
      // 0bb: ldc2_w 5194378124697058640
      // 0be: lload 2
      // 0bf: pop2
      // 0c0: pop2
      // 0c1: invokevirtual org/rusherhack/client/api/system/waypoint/Waypoint.getName ()Ljava/lang/String;
      // 0c4: aload 1
      // 0c5: ldc2_w 5194678193725667187
      // 0c8: lload 2
      // 0c9: pop2
      // 0ca: pop2
      // 0cb: checkcast java/lang/String
      // 0ce: invokevirtual java/lang/String.equalsIgnoreCase (Ljava/lang/String;)Z
      // 0d1: ifeq 099
      // 0d4: aload 0
      // 0d5: dup
      // 0d6: aload 4
      // 0d8: ifnull 0ba
      // 0db: ldc2_w 5193644669573354264
      // 0de: lload 2
      // 0df: pop2
      // 0e0: pop2
      // 0e1: invokevirtual org/rusherhack/client/api/system/waypoint/Waypoint.isEnabled ()Z
      // 0e4: aload 4
      // 0e6: ifnull 113
      // 0e9: ifne 112
      // 0ec: goto 0fc
      // 0ef: ldc2_w 5192850896796270230
      // 0f2: lload 2
      // 0f3: pop2
      // 0f4: pop2
      // 0f5: checkcast net/minecraft/class_151
      // 0f8: invokestatic org/rusherhack/client/impl/C_38F25F.e (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0fb: athrow
      // 0fc: bipush 2
      // 0fd: bipush 3
      // 0fe: ixor
      // 0ff: dup
      // 100: dup
      // 101: pop2
      // 102: goto 116
      // 105: ldc2_w 5192850896796270230
      // 108: lload 2
      // 109: pop2
      // 10a: pop2
      // 10b: checkcast net/minecraft/class_151
      // 10e: invokestatic org/rusherhack/client/impl/C_38F25F.e (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 111: athrow
      // 112: bipush 0
      // 113: bipush 1
      // 114: dup
      // 115: pop2
      // 116: ldc2_w 5193575186163281231
      // 119: lload 2
      // 11a: pop2
      // 11b: pop2
      // 11c: invokevirtual org/rusherhack/client/api/system/waypoint/Waypoint.setEnabled (Z)V
      // 11f: sipush 26974
      // 122: ldc2_w 5192381387373122256
      // 125: lload 2
      // 126: pop2
      // 127: pop2
      // 128: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 12b: ldc2_w 5192559133047735880
      // 12e: lload 2
      // 12f: pop2
      // 130: pop2
      // 131: invokevirtual org/rusherhack/client/C_D4316F.Ǿ ()Lorg/rusherhack/client/impl/C_74E8E5;
      // 134: ldc2_w 5192007559557692037
      // 137: lload 2
      // 138: pop2
      // 139: pop2
      // 13a: invokevirtual org/rusherhack/client/impl/C_74E8E5.ρ ()V
      // 13d: ldc2_w 485689728430333082
      // 140: lload 2
      // 141: lxor
      // 142: pop2
      // 143: pop
      // 144: ldc_w "<enc:4f1a6259>"
      // 147: ldc2_w 5193456884242075425
      // 14a: lload 2
      // 14b: pop2
      // 14c: pop2
      // 14d: checkcast java/lang/String
      // 150: bipush 2
      // 151: bipush 1
      // 152: dup
      // 153: pop2
      // 154: anewarray 150
      // 157: bipush 1
      // 158: dup
      // 159: pop2
      // 15a: dup
      // 15b: bipush 5
      // 15c: bipush 3
      // 15d: ishr
      // 15e: bipush 1
      // 15f: dup
      // 160: pop2
      // 161: aload 0
      // 162: ldc2_w 5194378124697058640
      // 165: lload 2
      // 166: pop2
      // 167: pop2
      // 168: invokevirtual org/rusherhack/client/api/system/waypoint/Waypoint.getName ()Ljava/lang/String;
      // 16b: aload 4
      // 16d: ifnull 1c8
      // 170: aastore
      // 171: dup
      // 172: bipush 3
      // 173: bipush 5
      // 174: iand
      // 175: dup
      // 176: dup
      // 177: pop2
      // 178: aload 0
      // 179: ldc2_w 5193644669573354264
      // 17c: lload 2
      // 17d: pop2
      // 17e: pop2
      // 17f: invokevirtual org/rusherhack/client/api/system/waypoint/Waypoint.isEnabled ()Z
      // 182: ifeq 1bb
      // 185: goto 195
      // 188: ldc2_w 5192850896796270230
      // 18b: lload 2
      // 18c: pop2
      // 18d: pop2
      // 18e: checkcast net/minecraft/class_151
      // 191: invokestatic org/rusherhack/client/impl/C_38F25F.e (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 194: athrow
      // 195: sipush 5696
      // 198: ldc2_w 3812676353647485832
      // 19b: lload 2
      // 19c: lxor
      // 19d: pop2
      // 19e: pop
      // 19f: ldc_w "on"
      // 1a2: ldc2_w 5193852017060807076
      // 1a5: lload 2
      // 1a6: pop2
      // 1a7: pop2
      // 1a8: checkcast java/lang/String
      // 1ab: goto 1d4
      // 1ae: ldc2_w 5192850896796270230
      // 1b1: lload 2
      // 1b2: pop2
      // 1b3: pop2
      // 1b4: checkcast net/minecraft/class_151
      // 1b7: invokestatic org/rusherhack/client/impl/C_38F25F.e (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1ba: athrow
      // 1bb: sipush 598
      // 1be: ldc2_w 8892427627432851353
      // 1c1: lload 2
      // 1c2: lxor
      // 1c3: pop2
      // 1c4: pop
      // 1c5: ldc_w "off"
      // 1c8: ldc2_w 5193456884242075425
      // 1cb: lload 2
      // 1cc: pop2
      // 1cd: pop2
      // 1ce: checkcast java/lang/String
      // 1d1: invokestatic org/rusherhack/client/api/ui/window/context/ContextAction.$ (Ljava/lang/String;)Ljava/lang/String;
      // 1d4: aastore
      // 1d5: ldc2_w 5191782872554667199
      // 1d8: lload 2
      // 1d9: invokedynamic o (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_38F25F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1de: areturn
      // 1df: sipush 32417
      // 1e2: ldc2_w 9109761790621731684
      // 1e5: lload 2
      // 1e6: lxor
      // 1e7: pop2
      // 1e8: pop
      // 1e9: ldc "Could not find any waypoints with the name \"%s\""
      // 1eb: ldc2_w 5193852017060807076
      // 1ee: lload 2
      // 1ef: pop2
      // 1f0: pop2
      // 1f1: checkcast java/lang/String
      // 1f4: invokestatic org/rusherhack/client/api/utils/ItemUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // 1f7: bipush 5
      // 1f8: bipush 2
      // 1f9: ishr
      // 1fa: dup
      // 1fb: dup
      // 1fc: pop2
      // 1fd: anewarray 150
      // 200: bipush 1
      // 201: dup
      // 202: pop2
      // 203: dup
      // 204: bipush 3
      // 205: bipush 3
      // 206: ixor
      // 207: bipush 1
      // 208: dup
      // 209: pop2
      // 20a: aload 1
      // 20b: aastore
      // 20c: ldc2_w 5191782872554667199
      // 20f: lload 2
      // 210: invokedynamic o (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_38F25F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 215: areturn
   }

   @CommandExecutor(
      subCommand = {"clear"}
   )
   private String ņ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_38F25F.d J
      // 003: ldc2_w 23229022656032
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w 4673513707595321307
      // 00b: lload 1
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_69A968.ʰ ()[Ljava/lang/String;
      // 011: astore 3
      // 012: aload 0
      // 013: astore 4
      // 015: aload 3
      // 016: ifnull 08f
      // 019: ldc2_w 4667722674596749789
      // 01c: lload 1
      // 01d: pop2
      // 01e: pop2
      // 01f: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 022: ldc2_w 4674241146633393765
      // 025: lload 1
      // 026: pop2
      // 027: pop2
      // 028: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 02b: ifnonnull 0a6
      // 02e: goto 03e
      // 031: ldc2_w 4672707453753570910
      // 034: lload 1
      // 035: pop2
      // 036: pop2
      // 037: checkcast net/minecraft/class_151
      // 03a: invokestatic org/rusherhack/client/impl/C_38F25F.e (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 03d: athrow
      // 03e: ldc2_w 4667830999821359640
      // 041: lload 1
      // 042: pop2
      // 043: pop2
      // 044: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 047: ldc2_w 4667930202357386880
      // 04a: lload 1
      // 04b: pop2
      // 04c: pop2
      // 04d: invokevirtual org/rusherhack/client/C_D4316F.Ǿ ()Lorg/rusherhack/client/impl/C_74E8E5;
      // 050: ldc2_w 4672878788146922154
      // 053: lload 1
      // 054: pop2
      // 055: pop2
      // 056: invokevirtual org/rusherhack/client/impl/C_74E8E5.getWaypoints ()Ljava/util/List;
      // 059: ldc2_w 4672931407442899525
      // 05c: lload 1
      // 05d: pop2
      // 05e: pop2
      // 05f: invokeinterface java/util/List.clear ()V 1
      // 064: ldc2_w 4667830999821359640
      // 067: lload 1
      // 068: pop2
      // 069: pop2
      // 06a: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 06d: ldc2_w 4667930202357386880
      // 070: lload 1
      // 071: pop2
      // 072: pop2
      // 073: invokevirtual org/rusherhack/client/C_D4316F.Ǿ ()Lorg/rusherhack/client/impl/C_74E8E5;
      // 076: ldc2_w 4667360413841961549
      // 079: lload 1
      // 07a: pop2
      // 07b: pop2
      // 07c: invokevirtual org/rusherhack/client/impl/C_74E8E5.ρ ()V
      // 07f: goto 08f
      // 082: ldc2_w 4672707453753570910
      // 085: lload 1
      // 086: pop2
      // 087: pop2
      // 088: checkcast net/minecraft/class_151
      // 08b: invokestatic org/rusherhack/client/impl/C_38F25F.e (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 08e: athrow
      // 08f: sipush 9037
      // 092: ldc2_w 8345070111326248523
      // 095: lload 1
      // 096: lxor
      // 097: pop2
      // 098: pop
      // 099: ldc_w "Cleared all waypoints"
      // 09c: ldc2_w 4673224900517775337
      // 09f: lload 1
      // 0a0: pop2
      // 0a1: pop2
      // 0a2: checkcast java/lang/String
      // 0a5: areturn
      // 0a6: ldc2_w 4674453183327918584
      // 0a9: lload 1
      // 0aa: pop2
      // 0ab: pop2
      // 0ac: getstatic org/rusherhack/client/impl/C_A3BEC9.ѣ Lorg/rusherhack/client/impl/C_A3BEC9;
      // 0af: ldc2_w 4666917130343382311
      // 0b2: lload 1
      // 0b3: pop2
      // 0b4: pop2
      // 0b5: invokevirtual org/rusherhack/client/impl/C_A3BEC9.getServerIP ()Ljava/lang/String;
      // 0b8: astore 0
      // 0b9: sipush 210
      // 0bc: ldc2_w 4667830999821359640
      // 0bf: lload 1
      // 0c0: pop2
      // 0c1: pop2
      // 0c2: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 0c5: ldc2_w 4667930202357386880
      // 0c8: lload 1
      // 0c9: pop2
      // 0ca: pop2
      // 0cb: invokevirtual org/rusherhack/client/C_D4316F.Ǿ ()Lorg/rusherhack/client/impl/C_74E8E5;
      // 0ce: ldc2_w 4672878788146922154
      // 0d1: lload 1
      // 0d2: pop2
      // 0d3: pop2
      // 0d4: invokevirtual org/rusherhack/client/impl/C_74E8E5.getWaypoints ()Ljava/util/List;
      // 0d7: aload 0
      // 0d8: invokedynamic test (Ljava/lang/String;)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, org/rusherhack/client/impl/C_38F25F.lambda$clearWaypoints$1 (Ljava/lang/String;Lorg/rusherhack/client/api/system/waypoint/Waypoint;)Z, (Lorg/rusherhack/client/api/system/waypoint/Waypoint;)Z ]
      // 0dd: ldc2_w 4673187949509132420
      // 0e0: lload 1
      // 0e1: pop2
      // 0e2: pop2
      // 0e3: checkcast java/util/function/Predicate
      // 0e6: invokeinterface java/util/Collection.removeIf (Ljava/util/function/Predicate;)Z 2
      // 0eb: ldc2_w 4667830999821359640
      // 0ee: lload 1
      // 0ef: pop2
      // 0f0: pop2
      // 0f1: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 0f4: ldc2_w 4667930202357386880
      // 0f7: lload 1
      // 0f8: pop2
      // 0f9: pop2
      // 0fa: invokevirtual org/rusherhack/client/C_D4316F.Ǿ ()Lorg/rusherhack/client/impl/C_74E8E5;
      // 0fd: ldc2_w 4667360413841961549
      // 100: lload 1
      // 101: pop2
      // 102: pop2
      // 103: invokevirtual org/rusherhack/client/impl/C_74E8E5.ρ ()V
      // 106: pop
      // 107: ldc2_w 6640148073418210776
      // 10a: lload 1
      // 10b: lxor
      // 10c: pop2
      // 10d: pop
      // 10e: ldc_w "<enc:1bba5848>"
      // 111: ldc2_w 4673672260161767788
      // 114: lload 1
      // 115: pop2
      // 116: pop2
      // 117: checkcast java/lang/String
      // 11a: invokestatic org/rusherhack/client/api/utils/ItemUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // 11d: bipush 4
      // 11e: bipush 5
      // 11f: ixor
      // 120: dup
      // 121: dup
      // 122: pop2
      // 123: anewarray 150
      // 126: bipush 1
      // 127: dup
      // 128: pop2
      // 129: dup
      // 12a: bipush 3
      // 12b: bipush 2
      // 12c: ishr
      // 12d: bipush 1
      // 12e: dup
      // 12f: pop2
      // 130: aload 0
      // 131: aastore
      // 132: ldc2_w 4667022030498100343
      // 135: lload 1
      // 136: invokedynamic o (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_38F25F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13b: areturn
   }

   @CommandExecutor(
      subCommand = {"add"}
   )
   @CommandExecutor$Argument({"name", "x", "y", "z", "dimension", "server"})
   public String ɲ(String param1, double param2, double param4, double param6, Optional<Dimension> param8, Optional<String> param9) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_38F25F.d J
      // 003: ldc2_w 75333792552668
      // 006: lxor
      // 007: lstore 10
      // 009: ldc2_w 4622934369273007911
      // 00c: lload 10
      // 00e: pop2
      // 00f: pop2
      // 010: invokestatic org/rusherhack/client/impl/Module_69A968.ʰ ()[Ljava/lang/String;
      // 013: astore 12
      // 015: aload 0
      // 016: aload 9
      // 018: astore 0
      // 019: astore 9
      // 01b: aload 0
      // 01c: aload 12
      // 01e: ifnull 0d4
      // 021: ldc2_w 4627607631287719307
      // 024: lload 10
      // 026: pop2
      // 027: pop2
      // 028: invokevirtual java/util/Optional.isEmpty ()Z
      // 02b: ifeq 0ab
      // 02e: goto 03f
      // 031: ldc2_w 4621989578366531234
      // 034: lload 10
      // 036: pop2
      // 037: pop2
      // 038: checkcast net/minecraft/class_151
      // 03b: invokestatic org/rusherhack/client/impl/C_38F25F.e (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 03e: athrow
      // 03f: ldc2_w 4628368559778898209
      // 042: lload 10
      // 044: pop2
      // 045: pop2
      // 046: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 049: ldc2_w 4621375098195809945
      // 04c: lload 10
      // 04e: pop2
      // 04f: pop2
      // 050: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 053: aload 12
      // 055: ifnull 0d4
      // 058: goto 069
      // 05b: ldc2_w 4621989578366531234
      // 05e: lload 10
      // 060: pop2
      // 061: pop2
      // 062: checkcast net/minecraft/class_151
      // 065: invokestatic org/rusherhack/client/impl/C_38F25F.e (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 068: athrow
      // 069: ifnonnull 0ab
      // 06c: goto 07d
      // 06f: ldc2_w 4621989578366531234
      // 072: lload 10
      // 074: pop2
      // 075: pop2
      // 076: checkcast net/minecraft/class_151
      // 079: invokestatic org/rusherhack/client/impl/C_38F25F.e (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 07c: athrow
      // 07d: new org/rusherhack/core/command/exceptions/CommandException
      // 080: dup
      // 081: sipush 19582
      // 084: ldc2_w 7055769408951906688
      // 087: lload 10
      // 089: lxor
      // 08a: pop2
      // 08b: pop
      // 08c: ldc_w "Please specify the server"
      // 08f: ldc2_w 4620809271487957392
      // 092: lload 10
      // 094: pop2
      // 095: pop2
      // 096: checkcast java/lang/String
      // 099: invokespecial org/rusherhack/core/command/exceptions/CommandException.<init> (Ljava/lang/String;)V
      // 09c: athrow
      // 09d: ldc2_w 4621989578366531234
      // 0a0: lload 10
      // 0a2: pop2
      // 0a3: pop2
      // 0a4: checkcast net/minecraft/class_151
      // 0a7: invokestatic org/rusherhack/client/impl/C_38F25F.e (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0aa: athrow
      // 0ab: aload 0
      // 0ac: ldc2_w 4621449419842214148
      // 0af: lload 10
      // 0b1: pop2
      // 0b2: pop2
      // 0b3: getstatic org/rusherhack/client/impl/C_A3BEC9.ѣ Lorg/rusherhack/client/impl/C_A3BEC9;
      // 0b6: dup
      // 0b7: ldc2_w 4621182730827591961
      // 0ba: lload 10
      // 0bc: pop2
      // 0bd: pop2
      // 0be: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 0c1: pop
      // 0c2: invokedynamic get (Lorg/rusherhack/client/impl/C_A3BEC9;)Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, org/rusherhack/client/impl/C_A3BEC9.getServerIP ()Ljava/lang/String;, ()Ljava/lang/String; ]
      // 0c7: ldc2_w 4621027641858331314
      // 0ca: lload 10
      // 0cc: pop2
      // 0cd: pop2
      // 0ce: checkcast java/util/function/Supplier
      // 0d1: invokevirtual java/util/Optional.orElseGet (Ljava/util/function/Supplier;)Ljava/lang/Object;
      // 0d4: checkcast java/lang/String
      // 0d7: astore 0
      // 0d8: aload 8
      // 0da: invokedynamic get ()Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, org/rusherhack/client/api/utils/objects/Dimension.getLoaded ()Lorg/rusherhack/client/api/utils/objects/Dimension;, ()Lorg/rusherhack/client/api/utils/objects/Dimension; ]
      // 0df: ldc2_w 4621027641858331314
      // 0e2: lload 10
      // 0e4: pop2
      // 0e5: pop2
      // 0e6: checkcast java/util/function/Supplier
      // 0e9: invokevirtual java/util/Optional.orElseGet (Ljava/util/function/Supplier;)Ljava/lang/Object;
      // 0ec: checkcast org/rusherhack/client/api/utils/objects/Dimension
      // 0ef: dup
      // 0f0: astore 8
      // 0f2: ifnonnull 123
      // 0f5: new org/rusherhack/core/command/exceptions/CommandException
      // 0f8: dup
      // 0f9: sipush 11995
      // 0fc: ldc2_w 6587655141835215663
      // 0ff: lload 10
      // 101: lxor
      // 102: pop2
      // 103: pop
      // 104: ldc_w "Please specify the dimension"
      // 107: ldc2_w 4622646972141684501
      // 10a: lload 10
      // 10c: pop2
      // 10d: pop2
      // 10e: checkcast java/lang/String
      // 111: invokespecial org/rusherhack/core/command/exceptions/CommandException.<init> (Ljava/lang/String;)V
      // 114: athrow
      // 115: ldc2_w 4621989578366531234
      // 118: lload 10
      // 11a: pop2
      // 11b: pop2
      // 11c: checkcast net/minecraft/class_151
      // 11f: invokestatic org/rusherhack/client/impl/C_38F25F.e (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 122: athrow
      // 123: new net/minecraft/class_243
      // 126: dup
      // 127: dload 2
      // 128: dload 4
      // 12a: dload 6
      // 12c: invokespecial net/minecraft/class_243.<init> (DDD)V
      // 12f: astore 2
      // 130: sipush 32351
      // 133: ldc2_w 4628335048070634212
      // 136: lload 10
      // 138: pop2
      // 139: pop2
      // 13a: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 13d: ldc2_w 4628434251543563900
      // 140: lload 10
      // 142: pop2
      // 143: pop2
      // 144: invokevirtual org/rusherhack/client/C_D4316F.Ǿ ()Lorg/rusherhack/client/impl/C_74E8E5;
      // 147: new org/rusherhack/client/api/system/waypoint/Waypoint
      // 14a: dup
      // 14b: aload 1
      // 14c: aload 0
      // 14d: aload 2
      // 14e: aload 8
      // 150: invokespecial org/rusherhack/client/api/system/waypoint/Waypoint.<init> (Ljava/lang/String;Ljava/lang/String;Lnet/minecraft/class_243;Lorg/rusherhack/client/api/utils/objects/Dimension;)V
      // 153: ldc2_w 4621634972261776416
      // 156: lload 10
      // 158: pop2
      // 159: pop2
      // 15a: checkcast org/rusherhack/client/api/system/waypoint/Waypoint
      // 15d: invokevirtual org/rusherhack/client/impl/C_74E8E5.addWaypoint (Lorg/rusherhack/client/api/system/waypoint/Waypoint;)V
      // 160: ldc2_w 4330737933081920428
      // 163: lload 10
      // 165: lxor
      // 166: pop2
      // 167: pop
      // 168: ldc_w "<enc:70aebcee>"
      // 16b: ldc2_w 4620809271487957392
      // 16e: lload 10
      // 170: pop2
      // 171: pop2
      // 172: checkcast java/lang/String
      // 175: invokestatic org/rusherhack/client/api/utils/ItemUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // 178: bipush 4
      // 179: bipush 1
      // 17a: dup
      // 17b: pop2
      // 17c: anewarray 150
      // 17f: bipush 1
      // 180: dup
      // 181: pop2
      // 182: dup
      // 183: bipush 5
      // 184: bipush 3
      // 185: ishr
      // 186: bipush 1
      // 187: dup
      // 188: pop2
      // 189: aload 1
      // 18a: aastore
      // 18b: dup
      // 18c: bipush 2
      // 18d: bipush 3
      // 18e: ixor
      // 18f: dup
      // 190: dup
      // 191: pop2
      // 192: aload 2
      // 193: ldc2_w 4622502832487368780
      // 196: lload 10
      // 198: pop2
      // 199: pop2
      // 19a: getfield net/minecraft/class_243.field_1352 D
      // 19d: ldc2_w 4621197683861667658
      // 1a0: lload 10
      // 1a2: pop2
      // 1a3: pop2
      // 1a4: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1a7: aastore
      // 1a8: dup
      // 1a9: bipush 2
      // 1aa: bipush 1
      // 1ab: dup
      // 1ac: pop2
      // 1ad: aload 2
      // 1ae: ldc2_w 4622197476781287150
      // 1b1: lload 10
      // 1b3: pop2
      // 1b4: pop2
      // 1b5: getfield net/minecraft/class_243.field_1351 D
      // 1b8: ldc2_w 4621197683861667658
      // 1bb: lload 10
      // 1bd: pop2
      // 1be: pop2
      // 1bf: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1c2: aastore
      // 1c3: dup
      // 1c4: bipush 3
      // 1c5: bipush 1
      // 1c6: dup
      // 1c7: pop2
      // 1c8: aload 2
      // 1c9: ldc2_w 4621925489136648086
      // 1cc: lload 10
      // 1ce: pop2
      // 1cf: pop2
      // 1d0: getfield net/minecraft/class_243.field_1350 D
      // 1d3: ldc2_w 4621197683861667658
      // 1d6: lload 10
      // 1d8: pop2
      // 1d9: pop2
      // 1da: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1dd: aastore
      // 1de: ldc2_w 4627666780533814411
      // 1e1: lload 10
      // 1e3: invokedynamic o (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_38F25F.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e8: areturn
   }

   @CommandExecutor(
      subCommand = {"add"}
   )
   @CommandExecutor$Argument({"name"})
   public String Ƙ(String var1) {
      long var2 = d ^ 18956914481697L;

      try {
         long var10000 = -3691244053751157284L;
         long var13 = -3684162664795563420L;
         if (Globals.mc.field_1687 == null) {
            short var12 = 22940;
            var13 = 894978616902477974L ^ var2;
            var13 = -3684722721217215123L;
            return "Please specify the coordinates, dimension, and server";
         }
      } catch (class_151 var6) {
         long var10001 = -3685687557237065121L;
         throw e(var6);
      }

      long var8 = -3683950564867582471L;
      long var14 = -3691477820651933402L;
      String var4 = C_A3BEC9.ѣ.getServerIP();
      var8 = -3691244053751157284L;
      var14 = -3684613952955751099L;
      var14 = -3685800874813755403L;
      class_243 var7 = Globals.mc.field_1724.method_73189();
      var8 = -3691135792833685991L;
      var14 = -3691027737430474111L;
      C_74E8E5 var11 = C_D4316F.π.Ǿ();
      long var10006 = -3685073879943626515L;
      Waypoint var18 = new Waypoint(var1, var4, var7, Dimension.getLoaded());
      long var10002 = -3684492891360988963L;
      var11.addWaypoint(var18);
      short var19 = 28763;
      var10002 = 4484923631079407963L ^ var2;
      short var23 = 23484;
      long var10003 = 8348143438528342708L ^ var2;
      return "Added waypoint " + var1 + " at your current position";
   }

   @CommandExecutor(
      subCommand = {"list"}
   )
   private String ŧ() {
      long var1 = d ^ 17597125338654L;
      long var10000 = 3523401322988584933L;
      String[] var12 = Module_69A968.ʰ();
      long var10003 = 3529213824846048222L;
      long var10004 = 3522719060027306625L;
      StringJoiner var4;
      StringJoiner var10001 = var4 = new StringJoiner("\n" + class_124.field_1060);
      var10003 = 3529013717690552624L;
      var10001.add("");
      long var10002 = 3522091187420211654L;
      var10003 = 3529200629351058713L;
      String var5 = C_A3BEC9.ѣ.getServerIP();
      String[] var3 = var12;

      label35: {
         try {
            var10000 = 3528869563961922019L;
            long var22 = 3521877235161785947L;
            if (Globals.mc.field_1687 == null) {
               var10000 = 3528977889371089446L;
               long var24 = 3529085879141744318L;
               C_74E8E5 var18 = C_D4316F.π.Ǿ();
               long var25 = 3523894492010115732L;
               var16 = var18.getWaypoints();
               break label35;
            }
         } catch (class_151 var8) {
            long var21 = 3523731964497380960L;
            throw e(var8);
         }

         var10000 = 3528977889371089446L;
         long var23 = 3529085879141744318L;
         C_74E8E5 var15 = C_D4316F.π.Ǿ();
         var10002 = 3529516026402531431L;
         var16 = var15.getWaypointsForServer(var5);
      }

      List var9 = var16;
      long var26 = 3521981634856544408L;
      Iterator var11;
      Iterator var19 = var11 = var9.iterator();

      while (true) {
         long var27 = 3524050439528803151L;
         if (!var19.hasNext()) {
            var20 = var4;
            break;
         }

         long var28 = 3522366029114875669L;
         Waypoint var10 = (Waypoint)var11.next();

         try {
            short var30 = 2346;
            var10002 = 1738366034575279121L ^ var1;
            var10002 = 3523121578535303127L;
            String var31 = "Name: %s, Pos: %s, Server: %s, Dimension: %s";
            boolean var41 = true;
            Object[] var37 = new Object[4];
            boolean var42 = true;
            int var43 = 3 & 4;
            boolean var10006 = true;
            long var49 = 3521914482306762150L;
            var37[var43] = var10.getName();
            boolean var10005 = true;
            short var44 = 21163;
            long var46 = 7762850938107174806L ^ var1;
            long var47 = 3522444970714298706L;
            String var45 = "(%.1f, %.1f, %.1f)";
            int var10007 = 3 & 5;
            Object[] var50 = new Object[3];
            int var10008 = 1;
            var10008 = 3 & 4;
            int var10010 = 1;
            long var63 = 3529618583233304486L;
            class_243 var10009 = var10.getPos();
            long var64 = 3523003828065794190L;
            long var65 = 3522833374382706568L;
            var50[var10008] = var10009.field_1352;
            var10008 = 3 & 5;
            var10010 = 3 & 5;
            long var67 = 3529618583233304486L;
            var10009 = var10.getPos();
            long var68 = 3523799083516368428L;
            long var69 = 3522833374382706568L;
            var50[var10008] = var10009.field_1351;
            boolean var70 = true;
            long var71 = 3529618583233304486L;
            var10009 = var10.getPos();
            long var72 = 3523561189353606996L;
            long var73 = 3522833374382706568L;
            var50[2] = var10009.field_1350;
            var37[var10007] = d<"o">(var45, var50, 3529294808982062153L, var1);
            var10006 = true;
            long var52 = 3522515462220511802L;
            var37[2] = var10.getServer();
            var10006 = true;
            long var54 = 3522273907516578600L;
            Dimension var48 = var10.getDimension();
            long var55 = 3523697680181930286L;
            var37[3] = var48.getDisplayName();
            String var32 = d<"o">(var31, var37, 3529294808982062153L, var1);
            var10002 = 3529013717690552624L;
            var20 = var4.add(var32);
            if (var3 == null) {
               break;
            }

            var19 = var11;
         } catch (class_151 var7) {
            long var29 = 3523731964497380960L;
            throw e(var7);
         }
      }

      long var33 = 3522657445187753345L;
      return var20.toString();
   }

   public C_38F25F(Module_B2AB97 var1, IModule var2) {
      super(var2);
   }

   static {
      h();
      long var0 = d ^ 51723472790449L;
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
      String var6 = "KVÂ·ôÔë^\u00069±{²Æ\u0086u¸á\u008fV¨«DÄÎtá@Êi\u0095\u008bmÏÎ°À\u000fÉ¹6\u0084\u0085H.\u001a\u0085©^qF\u0003ÊùP\u0087öíQ7%\u009b1>\n©'ßÜ\u0083ÃGÛÏ\u0000)î['CH£+\u0083¸Ð\u0005QÁÌÍ\u0001Ò\u001cX\u009aÊ\u0086\u000eð\u009fË`Ý`F6×q Ø\u0081\u008cä4¶õÏ5\u0004pÍK\u0096ëwOL\u009dA#\u0081º\u008c(MxÙ¿Í)\u0000º\u009dðÖøýr ãfÑ8\t\u0096\u0098m2\u007f ²£\u0011t Ë\u0099PH\u0004\u0015pµØÁ\u008a\u001dûÙê\u0089/ÛwÕ|Ù\u001e\u008eùµÜ\u00812\u001c¸õ\u008cÉ×'\\ýJiS¾\u008aBPÒ\u0016(ÊG\u0012\u008br¶:<\u0017nß¼\u0083\u0006|\u0085\u00adL\u0097r3A\u007f-º©°sÖ<Í»±\u0081üü?Å\u0089\u00194ø\u0012O\u0087j\u007fÁ\u008f\u0096Uãô:»+z.}fp\u0086*\u0011#3\u0098êÇ\u0092\u0092x:ø\u008amÔ@\u00801\t3BÏ,{<\u0092åP\u0098!K\u0017)\u008dMu\u001cô6»\u0099 xo÷+3R§\u0085×2¡\u001aYÒ¶lÛéÆÜÄÀb®h\u001fS\u008cËÿõ3Ú\t\u000b¥\u009dÆ`\u0093»\u0003ü²5_f\u0006\u0012Ca\u0083×2FãfZ\u0019äc\u0014G9l\u0084N÷\u000e\bWYbòÎ?{\u0099\u0018\u0086L\":¼»\u008fî½\u009bBj¾\u0001j\u0089m¯°É5\t\u0007»C<\u0016Þp\u001eneïZså?ã:=L\u007f\u0007\u00952m~\u000b\u0014¹¤aÕ_X¨8\u0088¿×>îHà£ÿ\u0019\u0090½¶»×àb\u0091«#³ÃC±x9#ï!%aÀÃ\u0015wì\u009b\u0093óæ\u0092\u008evÃíZÀ§tÝ+ª¥ÏT^0ÙW\\2J\u0014LC\n\u0095UÌ¬\u000bu\u0097¤\t\t¨u`\\@ßÿ\u007fIU³3\u009b\tUK\u0081Ô\u0097Í\u0002'\\¼vãáy$(´\u0090Ú\u001bòë\u0083å²þ\u0018¢ìY\t©\u001d±Õù\u0090\u009e¬ÞN\u0007jÃK\u001a66m=À\u0098\u0000O\u009cC\u0010-T\u0000áæá\u0002ttlNã®\u0087Ýá0\u0091ó\u0081\u009a®ª\u0003¨\u009b\u0096øòdTß\u0084\u0007£Kµ\u0003aio4Ç*\u007f\u0098S)·ðÁP´wJa<¶\\-\nÃ5²fH\u0083bªFÕ\u009eÔfF*½\u0087/%b\u0099ÂÌ\u0002]õ\b\u009a«A\nµ-c6jÜIÅ\u0093M©S>Ú\u001b\u0096Ðè|ì´c7\u0080\u0014q3l\u001eçn\u0002¥xmc\u0082WË\u0095w5\u0094\\!P8g9\u0015.nCT'#§çô¾páË¾=\u001b¼\u0016&Wsm\u0086\rtÕÐË\u001c¹õ*»l\fcÕÆ\u001d!æ\u008c\u0000\u0014\u008d\u0004uß\u000f\u009fáû¥(lÆÝPË<``r\u0006@ä\u009b×\u007fî\u0014õÚS<Õ»Z\u000f\u009bk\u0080 !\u0092y\u0019\u0099Ä\u007fZ9ùZ\u0010\u0093ï«\u0007\bâî´ñ\u007fª\u0004üKÚe";
      int var8 = "KVÂ·ôÔë^\u00069±{²Æ\u0086u¸á\u008fV¨«DÄÎtá@Êi\u0095\u008bmÏÎ°À\u000fÉ¹6\u0084\u0085H.\u001a\u0085©^qF\u0003ÊùP\u0087öíQ7%\u009b1>\n©'ßÜ\u0083ÃGÛÏ\u0000)î['CH£+\u0083¸Ð\u0005QÁÌÍ\u0001Ò\u001cX\u009aÊ\u0086\u000eð\u009fË`Ý`F6×q Ø\u0081\u008cä4¶õÏ5\u0004pÍK\u0096ëwOL\u009dA#\u0081º\u008c(MxÙ¿Í)\u0000º\u009dðÖøýr ãfÑ8\t\u0096\u0098m2\u007f ²£\u0011t Ë\u0099PH\u0004\u0015pµØÁ\u008a\u001dûÙê\u0089/ÛwÕ|Ù\u001e\u008eùµÜ\u00812\u001c¸õ\u008cÉ×'\\ýJiS¾\u008aBPÒ\u0016(ÊG\u0012\u008br¶:<\u0017nß¼\u0083\u0006|\u0085\u00adL\u0097r3A\u007f-º©°sÖ<Í»±\u0081üü?Å\u0089\u00194ø\u0012O\u0087j\u007fÁ\u008f\u0096Uãô:»+z.}fp\u0086*\u0011#3\u0098êÇ\u0092\u0092x:ø\u008amÔ@\u00801\t3BÏ,{<\u0092åP\u0098!K\u0017)\u008dMu\u001cô6»\u0099 xo÷+3R§\u0085×2¡\u001aYÒ¶lÛéÆÜÄÀb®h\u001fS\u008cËÿõ3Ú\t\u000b¥\u009dÆ`\u0093»\u0003ü²5_f\u0006\u0012Ca\u0083×2FãfZ\u0019äc\u0014G9l\u0084N÷\u000e\bWYbòÎ?{\u0099\u0018\u0086L\":¼»\u008fî½\u009bBj¾\u0001j\u0089m¯°É5\t\u0007»C<\u0016Þp\u001eneïZså?ã:=L\u007f\u0007\u00952m~\u000b\u0014¹¤aÕ_X¨8\u0088¿×>îHà£ÿ\u0019\u0090½¶»×àb\u0091«#³ÃC±x9#ï!%aÀÃ\u0015wì\u009b\u0093óæ\u0092\u008evÃíZÀ§tÝ+ª¥ÏT^0ÙW\\2J\u0014LC\n\u0095UÌ¬\u000bu\u0097¤\t\t¨u`\\@ßÿ\u007fIU³3\u009b\tUK\u0081Ô\u0097Í\u0002'\\¼vãáy$(´\u0090Ú\u001bòë\u0083å²þ\u0018¢ìY\t©\u001d±Õù\u0090\u009e¬ÞN\u0007jÃK\u001a66m=À\u0098\u0000O\u009cC\u0010-T\u0000áæá\u0002ttlNã®\u0087Ýá0\u0091ó\u0081\u009a®ª\u0003¨\u009b\u0096øòdTß\u0084\u0007£Kµ\u0003aio4Ç*\u007f\u0098S)·ðÁP´wJa<¶\\-\nÃ5²fH\u0083bªFÕ\u009eÔfF*½\u0087/%b\u0099ÂÌ\u0002]õ\b\u009a«A\nµ-c6jÜIÅ\u0093M©S>Ú\u001b\u0096Ðè|ì´c7\u0080\u0014q3l\u001eçn\u0002¥xmc\u0082WË\u0095w5\u0094\\!P8g9\u0015.nCT'#§çô¾páË¾=\u001b¼\u0016&Wsm\u0086\rtÕÐË\u001c¹õ*»l\fcÕÆ\u001d!æ\u008c\u0000\u0014\u008d\u0004uß\u000f\u009fáû¥(lÆÝPË<``r\u0006@ä\u009b×\u007fî\u0014õÚS<Õ»Z\u000f\u009bk\u0080 !\u0092y\u0019\u0099Ä\u007fZ9ùZ\u0010\u0093ï«\u0007\bâî´ñ\u007fª\u0004üKÚe"
         .length();
      char var5 = 'P';
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var6.substring(++var12, var12 + var5);
         byte var10001 = -1;

         while (true) {
            byte[] var10 = var2.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = d(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var19;
                  if ((var12 += var5) >= var8) {
                     m = var9;
                     n = new String[17];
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

                  var6 = "\u008eö\u0018\u009b\u0091ö\u008eLî`-\rNóiJ§\u0007Ä\u0088\u001fLÌß?¼¨sù\u0092ð>P ÑÒ\u007f\u0097äÑ£\u0083\u0082\u0012_\u0016\u009bGJ\"!K¼ÎéÊÜ±\bÐöJ\u0089\u007fyÝl~©Ï#â§´ø{Yû\u0095§#e¦\t¥ñÜ\u009dS+àgÆ \u001ae¥ºr&Zì&úºÓél4\u0084¨î\u0082";
                  var8 = "\u008eö\u0018\u009b\u0091ö\u008eLî`-\rNóiJ§\u0007Ä\u0088\u001fLÌß?¼¨sù\u0092ð>P ÑÒ\u007f\u0097äÑ£\u0083\u0082\u0012_\u0016\u009bGJ\"!K¼ÎéÊÜ±\bÐöJ\u0089\u007fyÝl~©Ï#â§´ø{Yû\u0095§#e¦\t¥ñÜ\u009dS+àgÆ \u001ae¥ºr&Zì&úºÓél4\u0084¨î\u0082"
                     .length();
                  var5 = ' ';
                  var12 = -1;
            }

            var13 = var6.substring(++var12, var12 + var5);
            var10001 = 0;
         }
      }
   }

   private static class_151 e(class_151 var0) {
      return var0;
   }

   private static String d(byte[] var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 32219;
      if (n[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])o.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               o.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/C_38F25F", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = m[var5].getBytes("ISO-8859-1");
         n[var5] = d(((Cipher)var4[0]).doFinal(var9));
      }

      return n[var5];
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
         throw new RuntimeException("org/rusherhack/client/impl/C_38F25F" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int C(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (q[var4] != null) {
         return var4;
      } else {
         Object var5 = p[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 47;
               case 1 -> 12;
               case 2 -> 6;
               case 3 -> 40;
               case 4 -> 34;
               case 5 -> 24;
               case 6 -> 61;
               case 7 -> 62;
               case 8 -> 14;
               case 9 -> 50;
               case 10 -> 27;
               case 11 -> 2;
               case 12 -> 63;
               case 13 -> 55;
               case 14 -> 54;
               case 15 -> 44;
               case 16 -> 58;
               case 17 -> 18;
               case 18 -> 60;
               case 19 -> 45;
               case 20 -> 15;
               case 21 -> 37;
               case 22 -> 49;
               case 23 -> 30;
               case 24 -> 11;
               case 25 -> 25;
               case 26 -> 8;
               case 27 -> 28;
               case 28 -> 36;
               case 29 -> 19;
               case 30 -> 17;
               case 31 -> 5;
               case 32 -> 33;
               case 33 -> 9;
               case 34 -> 48;
               case 35 -> 43;
               case 36 -> 41;
               case 37 -> 10;
               case 38 -> 23;
               case 39 -> 0;
               case 40 -> 1;
               case 41 -> 32;
               case 42 -> 35;
               case 43 -> 16;
               case 44 -> 26;
               case 45 -> 13;
               case 46 -> 52;
               case 47 -> 51;
               case 48 -> 59;
               case 49 -> 42;
               case 50 -> 39;
               case 51 -> 46;
               case 52 -> 57;
               case 53 -> 4;
               case 54 -> 21;
               case 55 -> 38;
               case 56 -> 31;
               case 57 -> 29;
               case 58 -> 7;
               case 59 -> 56;
               case 60 -> 22;
               case 61 -> 53;
               case 62 -> 3;
               default -> 20;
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

            q[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void h() {
      p[0] = "t7e\t\u0018\u001eh-gU\u0002\nx.,D\u0006\u0002~+v\t\u000b\u001brkq^\u0019\u001f~(,P\u000b\u0012k*kI\u001eEL${W\u0005\u0002u1";
      p[1] = "FG\u00022\\0MH\u0013}!(^O\u001a4";
      p[2] = boolean.class;
      q[2] = "java/lang/Boolean";
      p[3] = "]\u0000\u001376[A\u001a\u0011k,OQ\u0019Zz(GW\u001c\u00007-CB\u001eZƉ";
      p[4] = "8\u0000a,\u001d\u007fM j#\f008y$\u0005yX";
      p[5] = "(G\u0016\u000bce6O\fD\u0001y1R";
      p[6] = "L.\u0014x\u0017\u0012R&\u000e7_\u0012H,\u0016pV\t\b\u001f\u0010|]\u000eE.\u0016|";
      p[7] = ":1xx/\u001a&+z$5\u000e6(151\u00060-kx<\u001f<mj\"4\u0003&mV\"8\u0002\u00007v:.";
      p[8] = "q$\u0016`D\u000bm>\u0014<^\u001f}=_-Z\u0017{8\u0005`W\u000ewx\u0004'\u0018\tw8\u0015!AP}9\u001f:S\u0006jx2!X\n{.\u0005\u000fU\nw9\u001f";
      p[9] = "#\u0016\u0011[-;?\f\u0013\u00077//\u000fX\u00163')\n\u0002[6#<\bXՂ";
      p[10] = void.class;
      q[10] = "java/lang/Void";
      p[11] = "=\u001b91\u001dz!\u0001;m\u0007n1\u0002p|\u0003f7\u0007*1\u0006b\"\u0005pȠ";
      p[12] = "\u0019\u0013\fJ\u0012Tl3\u0007E\u0003\u001b\r=\fN\u0007Ay";
      p[13] = "l\u001c#=cep\u0006!ayq`\u0005jp}yf\u00000=ю";
      p[14] = "c#X\u000e'_\u007f9ZR=Ko:\u0011C9Ci?K\u000e<G|=\u0011ɽ";
      p[15] = "\u0018yD\u001f-P\u0018ySC!_\u00022S]!J\u0005C\u0001\u0004q";
      p[16] = "X*j8\t%X*}d\u0005*Ba}z\u0005?E\u0010-'T";
      p[17] = "PjiWSBPj~\u000b_MJ!~\u0015_XMP*M\b";
      p[18] = double.class;
      q[18] = "java/lang/Double";
      p[19] = "^\f-q02B\u0016/-*&R\u0015d<..T\u0010>q#7XP\r3-%P\u00129";
      p[20] = "V,cT\u001a{H$y\u001b{~H$z[Ub";
      p[21] = "i<:\u001a;yw4 Usym>8\u0012zb-\u000e9\u000be`j8>";
      p[22] = "1N\u000b\f@\u0005:A\u001aC!\u000b1J\u001e\u0019";
      p[23] = "\u000f@X\nGW\u0011HBE&@\u000fDM\u001f\u001a";
      p[24] = "q5Q\u000bP2z:@D:1n6K\u000f";
      p[25] = "9!b\u0006nA9!uZbN#juDb[$\u001b$\u001c0";
      p[26] = "$!\rK&u$!\u001a\u0017*z>j\u001a\t*o9\u001bOVs";
      p[27] = "I;\u001a\"u\u0012W3\u0000m\b\u0013Q3\u0002$\u0011\bJ4\t1";
      p[28] = "{\u00146\u0010\u0000|e\u001c,_g}t\u0007!\u0005A{";
      p[29] = "n=d\u001dx=r'fAb)b$-Pf!d!w\u001dk8havGc$ralQ`-b;p\u001dN!l*m@c'o";
      p[30] = "\u0015\\\u001fz\u0015_\u0015\\\b&\u0019P\u000f\u0017\b8\u0019E\bfZfL";
      p[31] = "(d}\n\u0003\f#klEn\b#wX\u000e\\\u0015'kh\u000e";
      p[32] = "\u000f\u001c1N\u0018\u001c[\u0004=\u000f{\u0006\u0018;7\b\u0016.\u000f\nS\u001e\u001d\u0019\t\u0018!L\u0015\f\u001dv=\f\u0011\u0006\u0004J>\u000eK\u001ab";
      p[33] = "\u0001\t\u001ayC'\u0001\b\rry!Q\\\u0015y>18V\u0017~\u001e9\u0004U\u0015$\u0002_\u0001\t\u001ayC'\u0001\b\rry";
      p[34] = "{ \u0005_Tg.!\u0000F7\u007fy7GFMhR)\\aJapNTX]brrWZ\u0007~\u0014 EMPc(#G\u0017L\u0005";
      p[35] = "r,6.;L`pulPK{w4<\u0017[\u0012\u007fs0,\u0005xi18;5r,6.;L`pulP";
      p[36] = "faw!XNl`yE\u000e@u\u000b*?\u001f@sP~t\u0013@3(~u\u0004K\t";
      p[37] = "\u0017\u00025FtXW\u001dwU\u0006\u0010+I4Nk\u0006SI5Y`<\u0012AwQ<D\u0012@`Z\u0006";
      p[38] = "gP\u001f\u0012s\u0007aA\f\u0016\u001fCbb\u001f\u0007~Yj9ZLmR?AZMzY\u0005";
      p[39] = "Fg}\u0002W\u001aPxvS%\rMkt^rZ\u0013<,2N\f\u001c}lWA\u001a\u0011}";
      p[40] = "$X}\u0019d6$Yj\u0012^#d\u0014f\u0010%\u000fr\u000fh\u000e3\u0005t\u0012btg\u007fo\u00045\fg~x\u000f\u000fM$+-\u0015>\u00148\u007f i";
      p[41] = "j\u00013#z,hH3$C=8]\u000f*2,3P6?C;e\u00014z 1d\u000fP|\u007fl3\u000e6(39%1";
      p[42] = "KJV\u0014f\u0015\u0013\u001a\u0004\u0014Z\u001fDUA-4\u0006CB[\u00117\u0004\u0019^=";
      p[43] = "o+2\r\tOe*<i_A|Vc\f]J{{e\u000f0Onhz\u0011\bBz xi";
      p[44] = "|Y4v\u001c{vX:\u0012Juo.mwH\u0018*Yv\u007f\u001f`*Xat%";
      p[45] = "ia\u0004\\fn\u007f~\u000f\r\u0014ybm\r\u0000C.=0Vlu,?8\u0017\u0017qnqx";
      p[46] = "\u001a?F4\u0012HU-B|vК%xQkF\u0015\u001c7Co\u000e";
      p[47] = "J#\\9T\u0002\u001bz\u001e&$\u0006\r/\u00162X\u0000\u000bB\u000e4O^M.Vd\u001d^q";
      p[48] = "bDX]G\u0001`\rXZ~\u00161\bdT\u000f\u0001;\u0015]A\u0005yg\u0015\u000b_\u000e\u001c6LI@~";
      p[49] = "\u0005X1fQ,\u0006Z;|(|\u0004X%w\u007f+^\bx\u001bD(\u0004IqqRj\f^";
      p[50] = "\u007fa(\")n'1z\"\u0015btu\u0005ve~\u001d79~%~,n%*(\u0002";
      p[51] = "\u001enL%T:O7\u000e:$4Ab\u0015=$`\u00197\u001bxB4Ub\rG";
      p[52] = "K\u0018s!`\u0002D\u000e~!\u001c\u0002M\u000b#=p0\u001fLzj-g@\u001a3'eYC\u00189=\u001c";
      p[53] = "\u0013-#\u0007\u001d\u001a\u0010/)\u001ddJ\u0012-7\u00163\u001dH}kz\b\u001e\u0012<c\u0010\u001e\\\u001a+";
      p[54] = ",84\u0011u\u0016\"|&\u0018J\u0005Ekp\u0014;\u000ft0u\u0003wh/8/\u0003-Yt=8OJ";
      p[55] = "\u0007\u001f((m\u001f\n\u000b`*\u0015H\t\r\u00161n_\u0000\u0018+\u0016|B\tqcagJ^\tc`pAd";
      p[56] = "CZ\u0017}k\bM\u001e\u0005tTȌ*Z[l9LRZZ{2vFY\u000bbd\u001cP\u001b\u0003uT\u001a\u0010\u0002\u0016.>\fR\n\u0001\u001e8LK\u001fZt.\u000eC\bjs>\u0014\u0017\u0000\u0017'&\u0018Vc\u0007t6KI\u001eSl:\n*Z[l9LRZZ{2v";
      p[57] = "\u0014}\f;\u0017E\u001e|\u0002_UK\u0007\u0001Z6DB\u0016 <fTCK0\r?H\u0017FL\u0003c\u0016AD*W/CW{";
      p[58] = "D\tvJ-\u0000N\bx.u\u0018f^/Dp\u000eG8\u007fTqSW\t&H%^+";
      p[59] = "\u0006L\u0019\nN\bZ\u0018F\u001cw˟<\u0013F\u001e\u000f\u0016XGH\u0005\u0012g";
      p[60] = "\u0011\ty62v@P;)BiG\r.*/RDhu,\u007fj\u001a\u0001-%zc*Q31ro\u001b\b/e\u007f\u0013";
      p[61] = "z;h7\u000eby9b-w2{;|& e!k\"J\u001bf{*( \r$s=";
      p[62] = "jU8-\u00156gAp/madG\u000e2\u0004bdWJ6\u0003|qCr;\u00174s;";
      p[63] = "QgN}\u0019gS$\t&y;oa\u00025\u0014-\u0017a\u0003\"\u001f\u0017ViA*CoVhV!y";
      p[64] = "y\u001c##B>{U#${)*P\u001f*\n> M&?\u0000\b V\u001b.\u00018*V@zJ4*\u00168zK#!,{\"K$7I*{\t;G";
      p[65] = "{D:iZYtR7i&Y}WjuJk*\u00101+\u0016<|\u0011kn\u0016VjScy&";
      p[66] = "\u0002\r^2\u000b\u001d\u0000D^52ά<\u0002\u0001jUZZVM?Ce";
      p[67] = "E<F\tz!O=Hm,/VU\u0011\u0016C\"G}\u000b\u0014}!Ew\u0011m";
      p[68] = "w1\nN\u0004\u0019wiX\u000b8IrdP\u001co\u001e+7\fp\\\u001f-7\bN\\G\u007fr";
      p[69] = "+\u000b0'\u001a\\d\u00194o~\ny\u000f\u0004z\u0004\u001by\t\u001eO~\\%\u00012-\u0006\\$\u00169\u0017";
      p[70] = "d_\u000bSIl0G\u0007\u0012*prx\f\u0016V`\t\f\u0013\u000b\u001am8U\u000f_\u0017\u0011";
      p[71] = "*q%\u0004\u0002\u0019*p2\u000f8\u000ft:2\u0000Da*q%\u0004\u0002\u0019*p2\u000f8Qvp2U\u0001Zm}9i\u0001Pa-m\u0011\u0001Qv&W";
      p[72] = "\u0019Y+M\u0004oGP*\u001c~ώ(\u0001sMO|A_zL\u001e";
      p[73] = "\u0019%ro\u0001\u001e\t|`s;\u0014\u001eGtkVA\u0007>bt]\u0010";
      p[74] = "3\u0002\u001f\u000f`*m\u000b\u001e^\u001aƵ\u0002U\u001e]zzzWW]}C";
      p[75] = "B:^\bn\u0012D+M\f\u0002CL?\"\u0003fLB9\\\u0019?Q\u001fS@\u000e~ELkF\u001fmA ";
   }

   private static Class D(long var0, long var2) {
      Class var5 = null;
      int var4 = C(var0, var2);
      Object var6 = p[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(q[var4]);
            p[var4] = var5;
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
      Object var5 = p[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = q[var4];
         int var7 = var6.indexOf(8);
         Class var8 = D(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = D(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = o(var12, var10, var11);
            if (var13 != null) {
               p[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = p(var14[var15], var10, var11);
                  if (var13 != null) {
                     p[var4] = var13;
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
               var12 = D(1614590513778844L, 0L);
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
      Object var5 = p[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = q[var4];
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
               p[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = D(1614590513778844L, 0L);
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
                     p[var4] = var19;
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
               var23 = D(1614590513778844L, 0L);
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
         if (var8 != 162 && var8 != 'u' && var8 != 231 && var8 != 218) {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'm') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'o') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 162) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'u') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 231) {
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

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("h".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_38F25F" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
