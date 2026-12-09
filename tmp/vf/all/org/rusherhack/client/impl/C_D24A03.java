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
import net.minecraft.class_1792;
import org.rusherhack.client.api.feature.command.ModuleCommand;
import org.rusherhack.client.api.feature.command.arg.BlockReference;
import org.rusherhack.client.api.feature.command.arg.EnchantReference;
import org.rusherhack.client.api.feature.module.IModule;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.utils.MathUtils;
import org.rusherhack.local.LocalAccess;

public final class C_D24A03 extends ModuleCommand {
   private static final long d = C_D10D50.a(4596137283361060277L, -2247015588023384150L, MethodHandles.lookup().lookupClass()).a(118926196333341L);
   private static final String[] m;
   private static final String[] n;
   private static final Map o = new HashMap(13);
   private static final long[] p;
   private static final Integer[] q;
   private static final Map r;
   private static final Object[] A = new Object[65];
   private static final String[] B = new String[65];

   public C_D24A03(Module_C1821F var1, IModule var2) {
      super(var2);
      this.У = var1;
   }

   @CommandExecutor(
      subCommand = {"trades list"}
   )
   public String Α() {
      long var1 = d ^ 48897630778425L;
      C_D24A03 var4 = this;
      long var10002 = 5400090385947109782L;
      long var10003 = 5402318009792046270L;
      String var18 = String.valueOf(class_124.field_1060);
      short var29 = 19266;
      long var10004 = 7810100405892753614L ^ var1;
      StringJoiner var3;
      StringJoiner var10000 = var3 = new StringJoiner("OZ" + var18);
      var10002 = 5399605050200446642L;
      var10000.add("");
      var10002 = 5400588736274750100L;
      var10002 = 5400597578102495271L;
      var10002 = 5400283959603761953L;
      List var10001 = this.У.Ѓ.ɖ();
      var10002 = 5400882752395957926L;
      Iterator var6 = var10001.iterator();
      Iterator var7 = var6;

      while (true) {
         long var10 = 5400472107863259561L;
         if (!var7.hasNext()) {
            short var8 = 30090;
            long var15 = 6854641914856445443L ^ var1;
            long var16 = 5401315861509738071L;
            String var9 = "%s whitelist {%s}:%s";
            boolean var33 = true;
            Object[] var17 = new Object[3];
            boolean var34 = true;
            int var35 = 3 ^ 3;
            int var10005 = 1;
            var10004 = 5401859968512189820L;
            long var41 = 5402052939107120058L;
            var17[var35] = Module_C1821F.ǣ.getDisplayName();
            int var36 = 3 & 5;
            var10005 = 3 & 5;
            long var43 = 5400588736274750100L;
            long var44 = 5400597578102495271L;
            long var45 = 5400283959603761953L;
            List var39 = var4.У.Ѓ.ɖ();
            long var46 = 5401673890678303317L;
            int var40 = var39.size();
            long var47 = 5401975149781715527L;
            var17[var36] = var40;
            boolean var48 = true;
            var17[2] = var3;
            return k<"è">(var9, var17, 5399961296246662496L, var1);
         }

         long var11 = 5401249519798935057L;
         C_6CC4C4 var5 = (C_6CC4C4)var6.next();
         var10002 = 5400588736274750100L;
         var10002 = 5400597578102495271L;
         var10002 = 5400283959603761953L;
         var10001 = var4.У.Ѓ.ɖ();
         var10003 = 5401077496162816995L;
         int var13 = var10001.indexOf(var5);
         var10003 = 5400403675797010025L;
         String var27 = var5.toString();
         short var32 = 10600;
         var10004 = 8419460741815093990L ^ var1;
         String var14 = var13 + ". " + var27;
         var10002 = 5399605050200446642L;
         var3.add(var14);
         var7 = var6;
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   @CommandExecutor(
      subCommand = {"trades remove", "trades rm", "trades del", "trades delete"}
   )
   @CommandExecutor$Argument({"index"})
   public String Ӎ(int var1) {
      long var2 = d ^ 41779307249880L;
      long var10000 = 9083818326954375142L;
      int var4 = C_95FCAA.Ӆ();

      label39: {
         label38: {
            label37: {
               label36: {
                  try {
                     var10 = var1;
                     if (var4 == 0) {
                        break label36;
                     }

                     if (var1 < 0) {
                        break label37;
                     }
                  } catch (class_151 var8) {
                     long var10001 = 9085842399094756075L;
                     throw e(var8);
                  }

                  var10 = var1;
               }

               long var10002 = 9084806431027031669L;
               var10002 = 9084832907722190022L;
               var10002 = 9083936513732978624L;
               List var17 = this.У.Ѓ.ɖ();
               var10002 = 9085889444825587380L;
               if (var10 < var17.size()) {
                  long var18 = 9084806431027031669L;
                  long var19 = 9084832907722190022L;
                  long var20 = 9083936513732978624L;
                  List var11 = this.У.Ѓ.ɖ();
                  var10002 = 9085038412560200941L;
                  C_6CC4C4 var12 = var9 = (C_6CC4C4)var11.remove(var1);

                  try {
                     if (var12 != null) {
                        break label39;
                     }
                  } catch (class_151 var7) {
                     var13 = var7;
                     boolean var21 = false;
                     break label38;
                  }
               }
            }

            try {
               short var14 = 28015;
               long var24 = 4045506713973406211L ^ var2;
               var24 = 9084138595436794517L;
               return MathUtils.$("orP}JuB<RnGxC<OrBy^");
            } catch (class_151 var6) {
               var13 = var6;
               boolean var22 = false;
            }
         }

         long var23 = 9085842399094756075L;
         throw e(var13);
      }

      long var26 = 9084806431027031669L;
      var26 = 9084832907722190022L;
      long var35 = 9083854522269895729L;
      this.У.Ѓ.Ӡ(var9);
      short var15 = 667;
      var26 = 5545487715316389362L ^ var2;
      var26 = 9084989357765802678L;
      String var16 = BlockReference.$("<enc:2e1e46e7>");
      int var10003 = 1;
      Object[] var30 = new Object[2];
      var10003 = (boolean)1;
      var10003 = 3 & 4;
      int var10005 = 1;
      var30[var10003] = var9;
      var10003 = 4 ^ 5;
      var10005 = 4 ^ 5;
      long var10004 = 9085531221424820637L;
      long var40 = 9085725282135476059L;
      var30[var10003] = Module_C1821F.ǣ.getDisplayName();
      return k<"è">(var16, var30, 9084197740812882305L, var2);
   }

   @CommandExecutor(
      subCommand = {"trades clear"}
   )
   public String œ() {
      long var1 = d ^ 94360602845973L;
      short var10000 = 6402;
      long var10001 = 7607119842685119909L ^ var1;
      long var10002 = 6764063031191063992L;
      var10002 = 6764054010316803851L;
      var10002 = 6763073229216880483L;
      this.У.Ѓ.č();
      var10001 = 6763324453467140440L;
      String var3 = MathUtils.$("Cleared %s whitelist");
      int var10003 = 4 ^ 5;
      Object[] var5 = new Object[4 ^ 5];
      int var8 = 1;
      var8 = 5 >> 3;
      boolean var10005 = true;
      long var10004 = 6763063791712039504L;
      long var10 = 6763152286698611862L;
      var5[var8] = Module_C1821F.ǣ.getDisplayName();
      return k<"è">(var3, var5, 6763559580828758604L, var1);
   }

   @CommandExecutor(
      subCommand = {"trades add"}
   )
   @CommandExecutor$Argument({"firstToSell", "firstToSellMaxPrice", "secondToSell", "secondToSellMaxPrice", "toBuy", "toBuyEnchants"})
   public String ͽ(
      class_1792 param1,
      Optional<Integer> param2,
      Optional<class_1792> param3,
      Optional<Integer> param4,
      Optional<class_1792> param5,
      Optional<EnchantReference> param6
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_D24A03.d J
      // 003: ldc2_w 74433334739714
      // 006: lxor
      // 007: lstore 7
      // 009: aload 0
      // 00a: astore 11
      // 00c: ldc2_w -158045262232817877
      // 00f: lload 7
      // 011: pop2
      // 012: pop2
      // 013: invokestatic org/rusherhack/client/impl/C_95FCAA.ǘ ()I
      // 016: new it/unimi/dsi/fastutil/objects/Object2IntOpenHashMap
      // 019: dup
      // 01a: invokespecial it/unimi/dsi/fastutil/objects/Object2IntOpenHashMap.<init> ()V
      // 01d: astore 10
      // 01f: istore 9
      // 021: aload 6
      // 023: iload 9
      // 025: ifne 063
      // 028: ldc2_w -157796191338318774
      // 02b: lload 7
      // 02d: pop2
      // 02e: pop2
      // 02f: invokevirtual java/util/Optional.isPresent ()Z
      // 032: ifeq 0be
      // 035: goto 046
      // 038: ldc2_w -158466253428141775
      // 03b: lload 7
      // 03d: pop2
      // 03e: pop2
      // 03f: checkcast net/minecraft/class_151
      // 042: invokestatic org/rusherhack/client/impl/C_D24A03.e (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 045: athrow
      // 046: aload 6
      // 048: ldc2_w -159664445880957663
      // 04b: lload 7
      // 04d: pop2
      // 04e: pop2
      // 04f: invokevirtual java/util/Optional.get ()Ljava/lang/Object;
      // 052: goto 063
      // 055: ldc2_w -158466253428141775
      // 058: lload 7
      // 05a: pop2
      // 05b: pop2
      // 05c: checkcast net/minecraft/class_151
      // 05f: invokestatic org/rusherhack/client/impl/C_D24A03.e (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 062: athrow
      // 063: checkcast org/rusherhack/client/api/feature/command/arg/EnchantReference
      // 066: astore 0
      // 067: bipush 3
      // 068: bipush 2
      // 069: ishr
      // 06a: bipush 1
      // 06b: dup
      // 06c: pop2
      // 06d: dup
      // 06e: istore 6
      // 070: aload 0
      // 071: ldc2_w -159746537536019445
      // 074: lload 7
      // 076: pop2
      // 077: pop2
      // 078: invokevirtual org/rusherhack/client/api/feature/command/arg/EnchantReference.enchantments ()[Lnet/minecraft/class_5321;
      // 07b: arraylength
      // 07c: if_icmpge 0be
      // 07f: aload 10
      // 081: aload 0
      // 082: ldc2_w -159746537536019445
      // 085: lload 7
      // 087: pop2
      // 088: pop2
      // 089: invokevirtual org/rusherhack/client/api/feature/command/arg/EnchantReference.enchantments ()[Lnet/minecraft/class_5321;
      // 08c: iload 6
      // 08e: aaload
      // 08f: aload 0
      // 090: ldc2_w -161032295378671238
      // 093: lload 7
      // 095: pop2
      // 096: pop2
      // 097: invokevirtual org/rusherhack/client/api/feature/command/arg/EnchantReference.levels ()[I
      // 09a: iload 6
      // 09c: iinc 6 1
      // 09f: iaload
      // 0a0: ldc2_w -157690605791243531
      // 0a3: lload 7
      // 0a5: pop2
      // 0a6: pop2
      // 0a7: invokevirtual it/unimi/dsi/fastutil/objects/Object2IntOpenHashMap.put (Ljava/lang/Object;I)I
      // 0aa: pop
      // 0ab: iload 6
      // 0ad: goto 070
      // 0b0: ldc2_w -158466253428141775
      // 0b3: lload 7
      // 0b5: pop2
      // 0b6: pop2
      // 0b7: checkcast net/minecraft/class_151
      // 0ba: invokestatic org/rusherhack/client/impl/C_D24A03.e (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0bd: athrow
      // 0be: new org/rusherhack/client/impl/C_6CC4C4
      // 0c1: dup
      // 0c2: aload 1
      // 0c3: aload 2
      // 0c4: sipush 4178
      // 0c7: ldc2_w 2124479109168110305
      // 0ca: lload 7
      // 0cc: lxor
      // 0cd: invokedynamic h (IJ)I bsm=org/rusherhack/client/impl/C_D24A03.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2: bipush 1
      // 0d3: dup
      // 0d4: pop2
      // 0d5: ldc2_w -158536324038935172
      // 0d8: lload 7
      // 0da: pop2
      // 0db: pop2
      // 0dc: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0df: ldc2_w -158329839770055255
      // 0e2: lload 7
      // 0e4: pop2
      // 0e5: pop2
      // 0e6: invokevirtual java/util/Optional.orElse (Ljava/lang/Object;)Ljava/lang/Object;
      // 0e9: checkcast java/lang/Integer
      // 0ec: ldc2_w -157702780480797574
      // 0ef: lload 7
      // 0f1: pop2
      // 0f2: pop2
      // 0f3: invokevirtual java/lang/Integer.intValue ()I
      // 0f6: bipush 1
      // 0f7: dup
      // 0f8: pop2
      // 0f9: sipush 894
      // 0fc: ldc2_w 266696319545280975
      // 0ff: lload 7
      // 101: lxor
      // 102: invokedynamic h (IJ)I bsm=org/rusherhack/client/impl/C_D24A03.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 107: bipush 3
      // 108: bipush 5
      // 109: iand
      // 10a: dup_x1
      // 10b: dup
      // 10c: pop2
      // 10d: ldc2_w -159118970705972413
      // 110: lload 7
      // 112: pop2
      // 113: pop2
      // 114: invokestatic net/minecraft/class_3532.method_15340 (III)I
      // 117: aload 3
      // 118: ldc2_w -158298119565977904
      // 11b: lload 7
      // 11d: pop2
      // 11e: pop2
      // 11f: getstatic net/minecraft/class_1802.field_8162 Lnet/minecraft/class_1792;
      // 122: ldc2_w -158329839770055255
      // 125: lload 7
      // 127: pop2
      // 128: pop2
      // 129: invokevirtual java/util/Optional.orElse (Ljava/lang/Object;)Ljava/lang/Object;
      // 12c: checkcast net/minecraft/class_1792
      // 12f: aload 4
      // 131: sipush 894
      // 134: ldc2_w 266696319545280975
      // 137: lload 7
      // 139: lxor
      // 13a: invokedynamic h (IJ)I bsm=org/rusherhack/client/impl/C_D24A03.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13f: bipush 1
      // 140: dup
      // 141: pop2
      // 142: ldc2_w -158536324038935172
      // 145: lload 7
      // 147: pop2
      // 148: pop2
      // 149: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 14c: ldc2_w -158329839770055255
      // 14f: lload 7
      // 151: pop2
      // 152: pop2
      // 153: invokevirtual java/util/Optional.orElse (Ljava/lang/Object;)Ljava/lang/Object;
      // 156: checkcast java/lang/Integer
      // 159: ldc2_w -157702780480797574
      // 15c: lload 7
      // 15e: pop2
      // 15f: pop2
      // 160: invokevirtual java/lang/Integer.intValue ()I
      // 163: bipush 1
      // 164: dup
      // 165: pop2
      // 166: sipush 894
      // 169: ldc2_w 266696319545280975
      // 16c: lload 7
      // 16e: lxor
      // 16f: invokedynamic h (IJ)I bsm=org/rusherhack/client/impl/C_D24A03.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 174: bipush 3
      // 175: bipush 1
      // 176: ishr
      // 177: dup_x1
      // 178: dup
      // 179: pop2
      // 17a: ldc2_w -159118970705972413
      // 17d: lload 7
      // 17f: pop2
      // 180: pop2
      // 181: invokestatic net/minecraft/class_3532.method_15340 (III)I
      // 184: aload 5
      // 186: ldc2_w -158298119565977904
      // 189: lload 7
      // 18b: pop2
      // 18c: pop2
      // 18d: getstatic net/minecraft/class_1802.field_8162 Lnet/minecraft/class_1792;
      // 190: ldc2_w -158329839770055255
      // 193: lload 7
      // 195: pop2
      // 196: pop2
      // 197: invokevirtual java/util/Optional.orElse (Ljava/lang/Object;)Ljava/lang/Object;
      // 19a: checkcast net/minecraft/class_1792
      // 19d: aload 10
      // 19f: sipush 5293
      // 1a2: ldc2_w 2416781973042470431
      // 1a5: lload 7
      // 1a7: lxor
      // 1a8: invokedynamic h (IJ)I bsm=org/rusherhack/client/impl/C_D24A03.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ad: bipush 1
      // 1ae: dup
      // 1af: pop2
      // 1b0: invokespecial org/rusherhack/client/impl/C_6CC4C4.<init> (Lnet/minecraft/class_1792;ILnet/minecraft/class_1792;ILnet/minecraft/class_1792;Lit/unimi/dsi/fastutil/objects/Object2IntOpenHashMap;I)V
      // 1b3: astore 0
      // 1b4: aload 11
      // 1b6: ldc2_w -159366389005390417
      // 1b9: lload 7
      // 1bb: pop2
      // 1bc: pop2
      // 1bd: getfield org/rusherhack/client/impl/C_D24A03.У Lorg/rusherhack/client/impl/Module_C1821F;
      // 1c0: ldc2_w -159410319440875748
      // 1c3: lload 7
      // 1c5: pop2
      // 1c6: pop2
      // 1c7: getfield org/rusherhack/client/impl/Module_C1821F.Ѓ Lorg/rusherhack/client/impl/C_AE0E59;
      // 1ca: iload 9
      // 1cc: ifne 237
      // 1cf: ldc2_w -159096666505370598
      // 1d2: lload 7
      // 1d4: pop2
      // 1d5: pop2
      // 1d6: invokevirtual org/rusherhack/client/impl/C_3FC5E3.ɖ ()Ljava/util/List;
      // 1d9: aload 0
      // 1da: ldc2_w -158928137745443970
      // 1dd: lload 7
      // 1df: pop2
      // 1e0: pop2
      // 1e1: invokeinterface java/util/List.contains (Ljava/lang/Object;)Z 2
      // 1e6: ifeq 221
      // 1e9: goto 1fa
      // 1ec: ldc2_w -158466253428141775
      // 1ef: lload 7
      // 1f1: pop2
      // 1f2: pop2
      // 1f3: checkcast net/minecraft/class_151
      // 1f6: invokestatic org/rusherhack/client/impl/C_D24A03.e (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1f9: athrow
      // 1fa: sipush 28360
      // 1fd: ldc2_w 5370438543696968313
      // 200: lload 7
      // 202: lxor
      // 203: pop2
      // 204: pop
      // 205: ldc_w "This trade is already on the whitelist"
      // 208: ldc2_w -158978790325513905
      // 20b: lload 7
      // 20d: pop2
      // 20e: pop2
      // 20f: checkcast java/lang/String
      // 212: areturn
      // 213: ldc2_w -158466253428141775
      // 216: lload 7
      // 218: pop2
      // 219: pop2
      // 21a: checkcast net/minecraft/class_151
      // 21d: invokestatic org/rusherhack/client/impl/C_D24A03.e (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 220: athrow
      // 221: aload 11
      // 223: ldc2_w -159366389005390417
      // 226: lload 7
      // 228: pop2
      // 229: pop2
      // 22a: getfield org/rusherhack/client/impl/C_D24A03.У Lorg/rusherhack/client/impl/Module_C1821F;
      // 22d: ldc2_w -159410319440875748
      // 230: lload 7
      // 232: pop2
      // 233: pop2
      // 234: getfield org/rusherhack/client/impl/Module_C1821F.Ѓ Lorg/rusherhack/client/impl/C_AE0E59;
      // 237: aload 0
      // 238: ldc2_w -159815422228015347
      // 23b: lload 7
      // 23d: pop2
      // 23e: pop2
      // 23f: checkcast org/rusherhack/client/impl/C_6CC4C4
      // 242: invokevirtual org/rusherhack/client/impl/C_AE0E59.Ӈ (Lorg/rusherhack/client/impl/C_6CC4C4;)V
      // 245: sipush 30973
      // 248: ldc2_w 3007766251476790345
      // 24b: lload 7
      // 24d: lxor
      // 24e: pop2
      // 24f: pop
      // 250: ldc_w "<enc:cb715b9>"
      // 253: ldc2_w -158123094569174676
      // 256: lload 7
      // 258: pop2
      // 259: pop2
      // 25a: checkcast java/lang/String
      // 25d: invokestatic org/rusherhack/client/api/feature/command/arg/BlockReference.$ (Ljava/lang/String;)Ljava/lang/String;
      // 260: bipush 2
      // 261: bipush 1
      // 262: dup
      // 263: pop2
      // 264: anewarray 155
      // 267: bipush 1
      // 268: dup
      // 269: pop2
      // 26a: dup
      // 26b: bipush 2
      // 26c: bipush 5
      // 26d: iand
      // 26e: bipush 1
      // 26f: dup
      // 270: pop2
      // 271: aload 0
      // 272: aastore
      // 273: dup
      // 274: bipush 3
      // 275: bipush 5
      // 276: iand
      // 277: dup
      // 278: dup
      // 279: pop2
      // 27a: ldc2_w -158702615469632953
      // 27d: lload 7
      // 27f: pop2
      // 280: pop2
      // 281: getstatic org/rusherhack/client/impl/Module_C1821F.ǣ Lorg/rusherhack/client/impl/Module_C1821F;
      // 284: ldc2_w -158578935565253503
      // 287: lload 7
      // 289: pop2
      // 28a: pop2
      // 28b: invokevirtual org/rusherhack/client/api/feature/module/Module.getDisplayName ()Ljava/lang/String;
      // 28e: aastore
      // 28f: ldc2_w -158773899407895973
      // 292: lload 7
      // 294: invokedynamic è (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_D24A03.k (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 299: areturn
   }

   static {
      h();
      long var11 = d ^ 5527143545254L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)((int)(var11 << var14 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[8];
      int var18 = 0;
      String var17 = "!cZ\u0014Ü\u0003\u008aú9xÂf÷û\u0018R(ê ¸Uë\u0001C\u0093©\u00048kq\u007f\u0001b%\u0000\u0003\u008a´q\u0006õ\u0087[®ù\u0004É\u008b3\f\u0005\u0099÷Ê*I°\u0010\u0090\u00061\n¤\u0005\u0092Ü\u009d p\u0097ºVq#8×ê\u0003ã-\u0084©Ï\u0084BJ´E NÉ¨\u00adü¥ã|\u0010\u0085,ÿÂÂ0)KH!;5e½ 3ÏÓQÖ|Òò®Ã Ú\u001eÜÂÈEÝ8i\u0090-D\u008b\u001cñ\u0086Æî$ÏL\u0012ÿ{\u0096\u0016\u0001\u001eÌ\u0007ò×4\u00adbl§2Üy¡ÄeVa>WéºÇ\u00adÉ\u0098&çnAò\u000eÃ6º]L(\u0013\u0010<p\u008aó§S\u0007¯Øe,z\r¤Y\u0081²-PþÅ\u0092mFxÉ\u008a\u000fw\u0016yç\u009f±\u001e_\u008c\u009a";
      int var19 = "!cZ\u0014Ü\u0003\u008aú9xÂf÷û\u0018R(ê ¸Uë\u0001C\u0093©\u00048kq\u007f\u0001b%\u0000\u0003\u008a´q\u0006õ\u0087[®ù\u0004É\u008b3\f\u0005\u0099÷Ê*I°\u0010\u0090\u00061\n¤\u0005\u0092Ü\u009d p\u0097ºVq#8×ê\u0003ã-\u0084©Ï\u0084BJ´E NÉ¨\u00adü¥ã|\u0010\u0085,ÿÂÂ0)KH!;5e½ 3ÏÓQÖ|Òò®Ã Ú\u001eÜÂÈEÝ8i\u0090-D\u008b\u001cñ\u0086Æî$ÏL\u0012ÿ{\u0096\u0016\u0001\u001eÌ\u0007ò×4\u00adbl§2Üy¡ÄeVa>WéºÇ\u00adÉ\u0098&çnAò\u000eÃ6º]L(\u0013\u0010<p\u008aó§S\u0007¯Øe,z\r¤Y\u0081²-PþÅ\u0092mFxÉ\u008a\u000fw\u0016yç\u009f±\u001e_\u008c\u009a"
         .length();
      char var16 = 16;
      int var23 = -1;

      label45:
      while (true) {
         String var24 = var17.substring(++var23, var23 + var16);
         int var10001 = -1;

         while (true) {
            byte[] var21 = var13.doFinal(var24.getBytes("ISO-8859-1"));
            String var33 = d(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var33;
                  if ((var23 += var16) >= var19) {
                     m = var20;
                     n = new String[8];
                     r = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var11 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[3];
                     int var3 = 0;
                     String var4 = "\u009b\u0019^ÑÊ\u0099|I\u009b}\u008f\"«I\u0087mS~Ý\u0081\bY\u001d\u0017";
                     int var5 = "\u009b\u0019^ÑÊ\u0099|I\u009b}\u008f\"«I\u0087mS~Ý\u0081\bY\u001d\u0017".length();
                     byte var2 = 0;

                     do {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        var10001 = var3++;
                        long var8 = ((long)var7[0] & 255L) << 56
                           | ((long)var7[1] & 255L) << 48
                           | ((long)var7[2] & 255L) << 40
                           | ((long)var7[3] & 255L) << 32
                           | ((long)var7[4] & 255L) << 24
                           | ((long)var7[5] & 255L) << 16
                           | ((long)var7[6] & 255L) << 8
                           | (long)var7[7] & 255L;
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
                        long var10004 = ((long)var10[0] & 255L) << 56
                           | ((long)var10[1] & 255L) << 48
                           | ((long)var10[2] & 255L) << 40
                           | ((long)var10[3] & 255L) << 32
                           | ((long)var10[4] & 255L) << 24
                           | ((long)var10[5] & 255L) << 16
                           | ((long)var10[6] & 255L) << 8
                           | (long)var10[7] & 255L;
                        byte var38 = -1;
                        var6[var10001] = var10004;
                     } while (var2 < var5);

                     p = var6;
                     q = new Integer[3];
                     return;
                  }

                  var16 = var17.charAt(var23);
                  break;
               default:
                  var20[var18++] = var33;
                  if ((var23 += var16) < var19) {
                     var16 = var17.charAt(var23);
                     continue label45;
                  }

                  var17 = "\u0084:3Dý\u001b\u00adoù\u008bg¼aÈ_¯Ml¢\u009c\u008a£É\\?\u00075j¦¢\u009c@ñ>º«¯@hxQ)¶§ÐUF^òp+\u000fëø\u0017ÚñV\u008eõi@âª(´Z~\u000f\\\u00ad±ÁÝ$0\u00181µ\u0080\u0019{\u008f~®.M\u00ad_QrÒb\u0005°\u001f\u008e¸ü¹DÏÏaî";
                  var19 = "\u0084:3Dý\u001b\u00adoù\u008bg¼aÈ_¯Ml¢\u009c\u008a£É\\?\u00075j¦¢\u009c@ñ>º«¯@hxQ)¶§ÐUF^òp+\u000fëø\u0017ÚñV\u008eõi@âª(´Z~\u000f\\\u00ad±ÁÝ$0\u00181µ\u0080\u0019{\u008f~®.M\u00ad_QrÒb\u0005°\u001f\u008e¸ü¹DÏÏaî"
                     .length();
                  var16 = '@';
                  var23 = -1;
            }

            var24 = var17.substring(++var23, var23 + var16);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 10611;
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
            throw new RuntimeException("org/rusherhack/client/impl/C_D24A03", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/C_D24A03" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 30583;
      if (q[var3] == null) {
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
         long var5 = p[var3];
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
         Object[] var9 = (Object[])r.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               r.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("org/rusherhack/client/impl/C_D24A03", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         q[var3] = var15;
      }

      return q[var3];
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
         throw new RuntimeException("org/rusherhack/client/impl/C_D24A03" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int C(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (B[var4] != null) {
         return var4;
      } else {
         Object var5 = A[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 2;
               case 1 -> 5;
               case 2 -> 15;
               case 3 -> 42;
               case 4 -> 53;
               case 5 -> 0;
               case 6 -> 43;
               case 7 -> 4;
               case 8 -> 8;
               case 9 -> 24;
               case 10 -> 13;
               case 11 -> 63;
               case 12 -> 7;
               case 13 -> 39;
               case 14 -> 44;
               case 15 -> 40;
               case 16 -> 35;
               case 17 -> 16;
               case 18 -> 11;
               case 19 -> 58;
               case 20 -> 32;
               case 21 -> 50;
               case 22 -> 21;
               case 23 -> 23;
               case 24 -> 52;
               case 25 -> 6;
               case 26 -> 22;
               case 27 -> 12;
               case 28 -> 28;
               case 29 -> 49;
               case 30 -> 47;
               case 31 -> 3;
               case 32 -> 51;
               case 33 -> 59;
               case 34 -> 41;
               case 35 -> 56;
               case 36 -> 18;
               case 37 -> 54;
               case 38 -> 37;
               case 39 -> 27;
               case 40 -> 19;
               case 41 -> 31;
               case 42 -> 55;
               case 43 -> 1;
               case 44 -> 30;
               case 45 -> 57;
               case 46 -> 10;
               case 47 -> 60;
               case 48 -> 25;
               case 49 -> 17;
               case 50 -> 9;
               case 51 -> 26;
               case 52 -> 14;
               case 53 -> 62;
               case 54 -> 29;
               case 55 -> 20;
               case 56 -> 38;
               case 57 -> 45;
               case 58 -> 33;
               case 59 -> 46;
               case 60 -> 36;
               case 61 -> 48;
               case 62 -> 34;
               default -> 61;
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

            B[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void h() {
      A[0] = "\u0006\u000fm$\u001cD\u001a\u0015ox\u0006P\n\u0016$i\u0002X\f\u0013~$\u0007\\\u0019\u0011$Ѡ";
      A[1] = "s4[\u0012e{o.YN\u007fo\u007f-\u0012_{gy(H\u0012~cl*\u0012\u0089";
      A[2] = "f1\u001c\u0001D\u0007m>\rN9\u001f~9\u0004\u0007";
      A[3] = "04BITk;;S\u00065e00W\\";
      A[4] = "aoQ840}uSd.$mv\u0018u*,ksB8'5g3Ps'1{oS8+*jhZsh\bayCz#";
      A[5] = "&EH09\\-JY\u007f^^8AY4e";
      A[6] = int.class;
      B[6] = "java/lang/Integer";
      A[7] = "f\u007fmz\u000bnxww5ir\u007fj";
      A[8] = "\u0005%RVb\u0001\u0019?P\nx\u0015\t<\u001b\u001b|\u001d\u000f9AVq\u0004\u0003yS\u001dq\u0000\u001f%PVs\u001b\u0007:T\u0016tZ\u000b%RVR\u0018\u00054^*u\u0012\u000f%P\u0016s\u0011";
      A[9] = ".7\u001a\rkq0?\u0000B\fp!$\r\u0018*v";
      A[10] = "^<\u001aj\u0007VB&\u00186\u001dBR%S'\u0019JT \tj\u001cNA\"S˄";
      A[11] = "\u001bR}\u0018.s\u001bRjD\"|\u0001\u0019jZ\"i\u0006h8\u0004w";
      A[12] = boolean.class;
      B[12] = "java/lang/Boolean";
      A[13] = ";\u0014\u000bmq)'\u000e\t1k=7\rB o51\b\u0018mj1$\nB¢";
      A[14] = "\u0019Q\\;,plqW4=?\r\u007f\\?9ey";
      A[15] = "+{\u000e'c\n5s\u0014h\u001e\u000b3s\u0016!\u0007\u0010(t\u001d4";
      A[16] = "yXYZDFrWH\u0015)BrK|^\u001b_vWL^";
      A[17] = "\u007f\u0004ftZ\u0002c\u001ed(@\u0016s\u001d/9D\u001eu\u0018utA\u001a`\u001a/Ǟ";
      A[18] = void.class;
      B[18] = "java/lang/Void";
      A[19] = "\bn'c/i\u0014t%?5}\u0004wn.2n\u00022594p\u00142\r,)t2h)!.";
      A[20] = "\u0015r\rS\u0017T\u0015r\u001a\u000f\u001b[\u000f9\u001a\u0011\u001bN\bHHHK";
      A[21] = "gk4\u0016\b&{q6J\u00122kr}[\u0016:mw'\u0016\u0013>xu}̈́";
      A[22] = "` f|)h|:d 3|l9/17tj<u|:mf|g7:iz d|8rb?`<?3n f|\u001esl:`</Oj4d >sl7";
      A[23] = "\u0011 ";
      A[24] = "\\\u001e\u0017X%0B\u0016\r\u0017D5B\u0016\u000eWj)";
      A[25] = "\u0001\u0000\u000e8{p\u0001\u0000\u0019dw\u007f\u001bK\u0019zwj\u001c:K.&+";
      A[26] = "\u0011S\f4Td\u0011S\u001bhXk\u000b\u0018\u001bvX~\fiI-\u0000?";
      A[27] = "~A~\u0017\u0010\u001a~AiK\u001c\u0015d\niU\u001c\u0000c{9\fNA";
      A[28] = "\u0019/L\u0007@f\u001d2L\u0016]f^=\u0003\u0001Zz\u00042\u000e\\Am\u001a>\u0001\u0006]!?9\b\u0017M{B\u0012\f\u0006a\u007f\u00155*\u0013]g=:\u0012";
      A[29] = "ne\u0013|X\u0010X@\u0013|OLTO\t7ORTZ\u000eF\u0019\r\u0007\u0018F";
      A[30] = "_g.d-Y_*7eBY\u000fq!l\u0005If/?;9K\u0017h0?.'_g.d-Y_*7eB";
      A[31] = "u<\u0015=2de9R,\u000fpv(G+t\u0014t4E.oyi,\u0011$\u000f";
      A[32] = "u0POoOz(S%ƻtu0POoOz(S";
      A[33] = "@lmEzA\u001b `B\u0002Ĩ+9}\u001cfNB*`Gr-";
      A[34] = "B4k\u0002GbA:`\u00177u\u00156\u0017\u0011Lb\u001c#*6^\u007f\u0015Jb\u0002E\u007f\u00174bO\\~x";
      A[35] = "]>%\u001a\u0011h[<b\u000elm\u000f!%\u001d+}fy2A\na^/?\u0010\n\u0013]>%\u001a\u0011h[<b\u000el";
      A[36] = "\u0002\u001cjEcF\u001dD,\"0y\nK4\\>\u0006\u001bM*\u0012]\u0014\u000bC.A\"\u0005\r]`\"";
      A[37] = "Z\u000bS\u0012XIIG\u001fV$VO6\t\u0011I1\u000f\u0018W\u0011H@H\u0017S\u0006$\u000bVA\u0016\u0006ULYE\u0001j";
      A[38] = "\u0001\u0007RiL\u0002_\u000f\u0005*+\u0007\u0000\u000e\u000e;|YX]PWJS\u001d]\u0010kI\u0011\u0013\b";
      A[39] = "\u001cJ]lN9LDY6(z@\t[Q\u0014k\u0010\u001dDiBfA\u001d6";
      A[40] = "k\u0016\u0014p\u0004}j\u0003\t5y4VH\t}\u001cw(HDd\u001d\u0018o\u0003\tj\u0016foN\u0010ky";
      A[41] = "5FPr\u0014PwTLq+\u0006fM@\n\u0011\u00031FP{V\f5Q<";
      A[42] = "\"@\u000f\u001c?;w\u0010\f\u0003\u0002ƌLF\u0014Pd.t\u0010\u0019\u0001d\\";
      A[43] = "S#yo\u001f\u007f\u0003-}5y=\u0003wu,\u0014GRx#4\u000b\u007f\u0004ur4y}\r(i>\b:\u0002,~R";
      A[44] = "<\u000fEkM=l\u0001A1+dgRC&lk\u0001\u0004MlPipCBhG\u0005=T\u001f0Y=kYN0+";
      A[45] = "\u001a,%j\u0010/\t`i.l6\u000e\u0004a\u007f\u0017:\u0013 \u001b\"\u0015jK'j}\u001d0K\\";
      A[46] = "\u0003a\u001eW!l\u0005cYC\\v^f=T8jU\u001a_WmqJ\"\tZ<q8";
      A[47] = "{O\"?.$%M<nIde\u000bF:*&c\u001b7}%\"twzjxzjO,g)z\u0018K,1/n \u001d!`/\u001c";
      A[48] = "f((UMU=d%R5Ӷ\r'zJIFwo:]K9fm}VVPup&B5";
      A[49] = "-%=\u001b(A= z\n\u0015\\%$b\u0000sM&\"d\u0015n1 +hV-T..{S\u0015";
      A[50] = "\u001foQ'@\u007fOaU}&&^3@sZ X^\u0004aJ?\u001dnFsV<\"";
      A[51] = "PXZQ)!C\u0014\u0016\u0015U6RTd\u00136cDD\u0015T9gS(";
      A[52] = "eMtuy\u0006'_hvFV2M^`6J[\u0006a0xM*Yijx6";
      A[53] = "$n\u001ac\u0004bl.\ra{dr\f\u001ee\u001a~zW[m\t}z)[ \u0010|\u0015";
      A[54] = "\u000fu\u0001Y[,\u0000m\u00023ѯ\u0017\u00154\u000bT\u001c{Nx\u0006S";
      A[55] = "bte\u000f0f},#hХYv0>\u00021by(=";
      A[56] = "Pl\u001e\u0001U\u0014\u000b \u0013\u0006-Ґ;cL\u001eQ\u0007A+\f\tSxP)K\u0002N\u0011C4\u0010\u0016-";
      A[57] = "{+\u0004KlQ.{\u0007TQӻ\u0015-\u001f\u00077D-{\u0012V76";
      A[58] = "'k\u0017.nru>W(\u0014k(}\u0007rxY|<\\),\u000eykVsf6/f\u0007s\u00142/0\u0001g,d\"a\u0001\u0015(dtg\u0015-~i%gg)~?#s_\u007fsn#\u0001";
      A[59] = "\u001d=E\tfy@&\u0011\u0006\u001eȗ\"k\u001bS#/\u001a;\u0015WyI";
      A[60] = "\u001b\u0001\u001c\u0007w>\u000e\u0019\u0011K\u0012hw^\u0005Dw+\t^H]vDN\u0015\u0005S}:NX\u001cR\u0012";
      A[61] = "lZ@\u0012T'<TDH2t6\rWFSy*k\u0011L\bd=\u001aVC\fsQ[R\u0012\fd \u0004ZH\f\u001f";
      A[62] = " \u0001\nb+5`B\b#\u0015&~\u0011\u00124Bq'BNX*5cFH%jva\u0007";
      A[63] = "t\u0016\u001b/H\u0019t[\u0002.'\t*\u001e\f#[gt\u0016\u001b/H\u0019t[\u0002.'\u000erZ\u0007*\u001e]7\u0003SJ\u001e\u0015?\u0001\u00064\u001eX&\u0000i";
      A[64] = "\u000e\u0017Rx@5\u001d\u0012V:9'\u000b\u0002ioSr\u0000\u0000\rjR)\u000en\u0000|\u00023\u001e\u0015\u0013y\u0006qg";
   }

   private static Class D(long var0, long var2) {
      Class var5 = null;
      int var4 = C(var0, var2);
      Object var6 = A[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(B[var4]);
            A[var4] = var5;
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
      Object var5 = A[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = B[var4];
         int var7 = var6.indexOf(8);
         Class var8 = D(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = D(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = o(var12, var10, var11);
            if (var13 != null) {
               A[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = p(var14[var15], var10, var11);
                  if (var13 != null) {
                     A[var4] = var13;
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
               var12 = D(259760634303541L, 0L);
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
      Object var5 = A[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = B[var4];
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
               A[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = D(259760634303541L, 0L);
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
                     A[var4] = var19;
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
               var23 = D(259760634303541L, 0L);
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
         if (var8 != 't' && var8 != 213 && var8 != 'S' && var8 != 'X') {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 230) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 232) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 't') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 213) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'S') {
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

   private static CallSite k(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("h".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_D24A03" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
