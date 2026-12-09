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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.C_50E836;
import org.rusherhack.client.api.events.client.EventQuit;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.command.ModuleCommand;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Module_C25ED6 extends ToggleableModule {
   private final BooleanSetting Å;
   private static final File ə;
   private final ColorSetting վ;
   private final NumberSetting<Integer> ʌ;
   private final NumberSetting<Float> Ϟ;
   private final List<C_799EE1> Ό;
   private static final long a = C_D10D50.a(6858670841489099212L, -2839909914029434962L, MethodHandles.lookup().lookupClass()).a(179489876391204L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map i;
   private static final Object[] j = new Object[96];
   private static final String[] k = new String[96];

   @Subscribe
   private void Ψ(EventUpdate var1) {
      long var2 = a ^ 139196807848116L;
      String var4 = e<"º">(4953198559770029071L, var2);
      Module_C25ED6 var8 = this;

      int var10000;
      label37: {
         try {
            var10000 = e<"a">((Integer)e<"a">(e<"H">(var8, 4953659955416201857L, var2), 4944966884062274420L, var2), 4952086976183903484L, var2);
            if (var4 == null) {
               break label37;
            }

            if (var10000 == 0) {
               return;
            }
         } catch (class_151 var7) {
            throw e<"º">(var7, 4947066373261928045L, var2);
         }

         try {
            List var9 = e<"H">(var8, 4953121841128055435L, var2);
            if (var4 == null) {
               return;
            }

            var10000 = e<"a">(var9, 4945159529653637041L, var2);
         } catch (class_151 var6) {
            throw e<"º">(var6, 4947066373261928045L, var2);
         }
      }

      try {
         if (var10000 > e<"a">((Integer)e<"a">(e<"H">(var8, 4953659955416201857L, var2), 4944966884062274420L, var2), 4952086976183903484L, var2)) {
            List var10 = e<"H">(var8, 4953121841128055435L, var2);
            int var10001 = 3 >> 2;
            boolean var10003 = true;
            e<"a">(var10, var10001, 4946736107054042045L, var2);
         }
      } catch (class_151 var5) {
         throw e<"º">(var5, 4947066373261928045L, var2);
      }
   }

   @Subscribe
   private void Դ(EventRender3D param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_C25ED6.a J
      // 003: ldc2_w 41121171280183
      // 006: lxor
      // 007: lstore 2
      // 008: aload 0
      // 009: aload 1
      // 00a: astore 0
      // 00b: astore 1
      // 00c: aload 0
      // 00d: ldc2_w -781967923298994225
      // 010: lload 2
      // 011: invokedynamic a (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/IRenderer3D; bsm=org/rusherhack/client/impl/Module_C25ED6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 016: astore 5
      // 018: ldc2_w -775164322453774964
      // 01b: lload 2
      // 01c: invokedynamic º (JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_C25ED6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 021: aload 1
      // 022: aload 5
      // 024: dup_x1
      // 025: aload 0
      // 026: ldc2_w -781639556785274268
      // 029: lload 2
      // 02a: invokedynamic a (Ljava/lang/Object;JJ)Lnet/minecraft/class_4587; bsm=org/rusherhack/client/impl/Module_C25ED6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02f: ldc2_w -775610671407779907
      // 032: lload 2
      // 033: invokedynamic a (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_C25ED6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 038: ldc2_w -775236599830616037
      // 03b: lload 2
      // 03c: invokedynamic H (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/Module_C25ED6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 041: ldc2_w -782686452535422217
      // 044: lload 2
      // 045: invokedynamic a (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_C25ED6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: checkcast java/lang/Float
      // 04d: ldc2_w -776691355781112989
      // 050: lload 2
      // 051: invokedynamic a (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/Module_C25ED6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 056: ldc2_w -774775059552648483
      // 059: lload 2
      // 05a: invokedynamic a (Ljava/lang/Object;FJJ)V bsm=org/rusherhack/client/impl/Module_C25ED6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05f: astore 4
      // 061: bipush 2
      // 062: bipush 5
      // 063: iand
      // 064: bipush 1
      // 065: dup
      // 066: pop2
      // 067: dup
      // 068: istore 0
      // 069: aload 1
      // 06a: ldc2_w -775078812010605816
      // 06d: lload 2
      // 06e: invokedynamic H (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/Module_C25ED6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 073: ldc2_w -782527256015454670
      // 076: lload 2
      // 077: invokedynamic a (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_C25ED6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c: bipush 3
      // 07d: bipush 5
      // 07e: iand
      // 07f: dup
      // 080: dup
      // 081: pop2
      // 082: isub
      // 083: if_icmpge 240
      // 086: aload 4
      // 088: ifnull 24b
      // 08b: goto 098
      // 08e: ldc2_w -782261459281700882
      // 091: lload 2
      // 092: invokedynamic º (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_C25ED6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 097: athrow
      // 098: iload 0
      // 099: aload 1
      // 09a: ldc2_w -775265078316414206
      // 09d: lload 2
      // 09e: invokedynamic H (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/Module_C25ED6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: ldc2_w -782686452535422217
      // 0a6: lload 2
      // 0a7: invokedynamic a (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_C25ED6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac: checkcast java/lang/Integer
      // 0af: ldc2_w -776304545151052417
      // 0b2: lload 2
      // 0b3: invokedynamic a (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_C25ED6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8: if_icmplt 0da
      // 0bb: goto 0c8
      // 0be: ldc2_w -782261459281700882
      // 0c1: lload 2
      // 0c2: invokedynamic º (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_C25ED6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7: athrow
      // 0c8: aload 4
      // 0ca: ifnonnull 239
      // 0cd: goto 0da
      // 0d0: ldc2_w -782261459281700882
      // 0d3: lload 2
      // 0d4: invokedynamic º (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_C25ED6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9: athrow
      // 0da: aload 1
      // 0db: ldc2_w -775078812010605816
      // 0de: lload 2
      // 0df: invokedynamic H (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/Module_C25ED6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e4: iload 0
      // 0e5: ldc2_w -776846453247597128
      // 0e8: lload 2
      // 0e9: invokedynamic a (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_C25ED6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee: checkcast org/rusherhack/client/impl/C_799EE1
      // 0f1: ldc2_w -774892129148843800
      // 0f4: lload 2
      // 0f5: invokedynamic H (Ljava/lang/Object;JJ)Lnet/minecraft/class_5321; bsm=org/rusherhack/client/impl/Module_C25ED6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: ldc2_w -774724871238607476
      // 0fd: lload 2
      // 0fe: invokedynamic g (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_C25ED6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 103: ldc2_w -776339945181666372
      // 106: lload 2
      // 107: invokedynamic H (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_C25ED6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c: ldc2_w -775453435158664857
      // 10f: lload 2
      // 110: invokedynamic a (Ljava/lang/Object;JJ)Lnet/minecraft/class_1937; bsm=org/rusherhack/client/impl/Module_C25ED6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 115: ldc2_w -776624384522841568
      // 118: lload 2
      // 119: invokedynamic a (Ljava/lang/Object;JJ)Lnet/minecraft/class_5321; bsm=org/rusherhack/client/impl/Module_C25ED6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11e: aload 4
      // 120: ifnull 1aa
      // 123: goto 130
      // 126: ldc2_w -782261459281700882
      // 129: lload 2
      // 12a: invokedynamic º (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_C25ED6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12f: athrow
      // 130: if_acmpne 239
      // 133: goto 140
      // 136: ldc2_w -782261459281700882
      // 139: lload 2
      // 13a: invokedynamic º (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_C25ED6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13f: athrow
      // 140: aload 1
      // 141: ldc2_w -775078812010605816
      // 144: lload 2
      // 145: invokedynamic H (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/Module_C25ED6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14a: iload 0
      // 14b: bipush 5
      // 14c: bipush 2
      // 14d: ishr
      // 14e: dup
      // 14f: dup
      // 150: pop2
      // 151: iadd
      // 152: ldc2_w -776846453247597128
      // 155: lload 2
      // 156: invokedynamic a (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_C25ED6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15b: checkcast org/rusherhack/client/impl/C_799EE1
      // 15e: ldc2_w -774892129148843800
      // 161: lload 2
      // 162: invokedynamic H (Ljava/lang/Object;JJ)Lnet/minecraft/class_5321; bsm=org/rusherhack/client/impl/Module_C25ED6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 167: aload 4
      // 169: ifnull 1e0
      // 16c: goto 179
      // 16f: ldc2_w -782261459281700882
      // 172: lload 2
      // 173: invokedynamic º (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_C25ED6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 178: athrow
      // 179: ldc2_w -774724871238607476
      // 17c: lload 2
      // 17d: invokedynamic g (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_C25ED6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 182: ldc2_w -776339945181666372
      // 185: lload 2
      // 186: invokedynamic H (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_C25ED6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18b: ldc2_w -775453435158664857
      // 18e: lload 2
      // 18f: invokedynamic a (Ljava/lang/Object;JJ)Lnet/minecraft/class_1937; bsm=org/rusherhack/client/impl/Module_C25ED6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 194: ldc2_w -776624384522841568
      // 197: lload 2
      // 198: invokedynamic a (Ljava/lang/Object;JJ)Lnet/minecraft/class_5321; bsm=org/rusherhack/client/impl/Module_C25ED6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19d: goto 1aa
      // 1a0: ldc2_w -782261459281700882
      // 1a3: lload 2
      // 1a4: invokedynamic º (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_C25ED6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a9: athrow
      // 1aa: if_acmpeq 1bf
      // 1ad: aload 4
      // 1af: ifnonnull 239
      // 1b2: goto 1bf
      // 1b5: ldc2_w -782261459281700882
      // 1b8: lload 2
      // 1b9: invokedynamic º (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_C25ED6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1be: athrow
      // 1bf: aload 1
      // 1c0: ldc2_w -775078812010605816
      // 1c3: lload 2
      // 1c4: invokedynamic H (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/Module_C25ED6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c9: iload 0
      // 1ca: ldc2_w -776846453247597128
      // 1cd: lload 2
      // 1ce: invokedynamic a (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_C25ED6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d3: goto 1e0
      // 1d6: ldc2_w -782261459281700882
      // 1d9: lload 2
      // 1da: invokedynamic º (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_C25ED6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1df: athrow
      // 1e0: checkcast org/rusherhack/client/impl/C_799EE1
      // 1e3: ldc2_w -776121098315765481
      // 1e6: lload 2
      // 1e7: invokedynamic H (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/impl/Module_C25ED6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ec: astore 6
      // 1ee: aload 1
      // 1ef: ldc2_w -775078812010605816
      // 1f2: lload 2
      // 1f3: invokedynamic H (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/Module_C25ED6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f8: iload 0
      // 1f9: bipush 2
      // 1fa: bipush 3
      // 1fb: ixor
      // 1fc: dup
      // 1fd: dup
      // 1fe: pop2
      // 1ff: iadd
      // 200: ldc2_w -776846453247597128
      // 203: lload 2
      // 204: invokedynamic a (Ljava/lang/Object;IJJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_C25ED6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 209: checkcast org/rusherhack/client/impl/C_799EE1
      // 20c: ldc2_w -776121098315765481
      // 20f: lload 2
      // 210: invokedynamic H (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/impl/Module_C25ED6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 215: astore 7
      // 217: aload 5
      // 219: aload 6
      // 21b: aload 7
      // 21d: aload 1
      // 21e: ldc2_w -775380076207226081
      // 221: lload 2
      // 222: invokedynamic H (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/setting/ColorSetting; bsm=org/rusherhack/client/impl/Module_C25ED6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 227: ldc2_w -782322339539029297
      // 22a: lload 2
      // 22b: invokedynamic a (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_C25ED6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 230: ldc2_w -782432703557744593
      // 233: lload 2
      // 234: invokedynamic a (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/Module_C25ED6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 239: iinc 0 1
      // 23c: iload 0
      // 23d: goto 069
      // 240: aload 5
      // 242: ldc2_w -782844432316626655
      // 245: lload 2
      // 246: invokedynamic a (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_C25ED6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24b: return
   }

   @Subscribe
   private void ǎ(EventPacket$Send param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_C25ED6.a J
      // 003: ldc2_w 76325707275089
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 4564521554204153834
      // 00b: lload 2
      // 00c: invokedynamic º (JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_C25ED6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 4
      // 013: aload 0
      // 014: astore 11
      // 016: aload 11
      // 018: ldc2_w 4564574920479748555
      // 01b: lload 2
      // 01c: invokedynamic H (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_C25ED6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 021: ldc2_w 4559110523961497745
      // 024: lload 2
      // 025: invokedynamic a (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_C25ED6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02a: checkcast java/lang/Boolean
      // 02d: ldc2_w 4558542552836836612
      // 030: lload 2
      // 031: invokedynamic a (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_C25ED6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 036: ifne 044
      // 039: return
      // 03a: ldc2_w 4558409544831393160
      // 03d: lload 2
      // 03e: invokedynamic º (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_C25ED6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 043: athrow
      // 044: aload 1
      // 045: ldc2_w 4558219867230651899
      // 048: lload 2
      // 049: invokedynamic a (Ljava/lang/Object;JJ)Lnet/minecraft/class_2596; bsm=org/rusherhack/client/impl/Module_C25ED6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e: dup
      // 04f: astore 12
      // 051: instanceof net/minecraft/class_2828
      // 054: aload 4
      // 056: ifnull 12a
      // 059: ifeq 108
      // 05c: goto 069
      // 05f: ldc2_w 4558409544831393160
      // 062: lload 2
      // 063: invokedynamic º (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_C25ED6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 068: athrow
      // 069: aload 12
      // 06b: checkcast net/minecraft/class_2828
      // 06e: dup
      // 06f: astore 0
      // 070: ldc2_w 4564879928278776471
      // 073: lload 2
      // 074: invokedynamic a (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_C25ED6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: aload 4
      // 07b: ifnull 12a
      // 07e: ifeq 108
      // 081: goto 08e
      // 084: ldc2_w 4558409544831393160
      // 087: lload 2
      // 088: invokedynamic º (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_C25ED6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: athrow
      // 08e: aload 0
      // 08f: dup
      // 090: dup_x1
      // 091: ldc2_w 4564961005348345834
      // 094: lload 2
      // 095: invokedynamic g (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_C25ED6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09a: ldc2_w 4566512456178199002
      // 09d: lload 2
      // 09e: invokedynamic H (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_C25ED6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: ldc2_w 4566618243287070171
      // 0a6: lload 2
      // 0a7: invokedynamic a (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/Module_C25ED6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac: ldc2_w 4566112669160364761
      // 0af: lload 2
      // 0b0: invokedynamic a (Ljava/lang/Object;DJJ)D bsm=org/rusherhack/client/impl/Module_C25ED6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b5: dstore 5
      // 0b7: ldc2_w 4564961005348345834
      // 0ba: lload 2
      // 0bb: invokedynamic g (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_C25ED6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: ldc2_w 4566512456178199002
      // 0c3: lload 2
      // 0c4: invokedynamic H (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_C25ED6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c9: ldc2_w 4564655147128050564
      // 0cc: lload 2
      // 0cd: invokedynamic a (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/Module_C25ED6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2: ldc2_w 4557701685982239195
      // 0d5: lload 2
      // 0d6: invokedynamic a (Ljava/lang/Object;DJJ)D bsm=org/rusherhack/client/impl/Module_C25ED6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db: dstore 7
      // 0dd: ldc2_w 4564961005348345834
      // 0e0: lload 2
      // 0e1: invokedynamic g (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_C25ED6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e6: ldc2_w 4566512456178199002
      // 0e9: lload 2
      // 0ea: invokedynamic H (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_C25ED6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef: ldc2_w 4557737324766654650
      // 0f2: lload 2
      // 0f3: invokedynamic a (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/Module_C25ED6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f8: ldc2_w 4557798357642601086
      // 0fb: lload 2
      // 0fc: invokedynamic a (Ljava/lang/Object;DJJ)D bsm=org/rusherhack/client/impl/Module_C25ED6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: dstore 9
      // 103: aload 4
      // 105: ifnonnull 180
      // 108: aload 1
      // 109: ldc2_w 4558219867230651899
      // 10c: lload 2
      // 10d: invokedynamic a (Ljava/lang/Object;JJ)Lnet/minecraft/class_2596; bsm=org/rusherhack/client/impl/Module_C25ED6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 112: dup
      // 113: astore 12
      // 115: aload 4
      // 117: ifnull 12f
      // 11a: instanceof net/minecraft/class_2833
      // 11d: goto 12a
      // 120: ldc2_w 4558409544831393160
      // 123: lload 2
      // 124: invokedynamic º (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_C25ED6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 129: athrow
      // 12a: ifeq 175
      // 12d: aload 12
      // 12f: checkcast net/minecraft/class_2833
      // 132: dup
      // 133: dup_x1
      // 134: ldc2_w 4565923274234351751
      // 137: lload 2
      // 138: invokedynamic a (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/impl/Module_C25ED6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13d: ldc2_w 4557880185838972849
      // 140: lload 2
      // 141: invokedynamic H (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/Module_C25ED6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 146: dstore 5
      // 148: ldc2_w 4565923274234351751
      // 14b: lload 2
      // 14c: invokedynamic a (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/impl/Module_C25ED6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 151: ldc2_w 4558763431191011530
      // 154: lload 2
      // 155: invokedynamic H (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/Module_C25ED6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15a: dstore 7
      // 15c: ldc2_w 4565923274234351751
      // 15f: lload 2
      // 160: invokedynamic a (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/impl/Module_C25ED6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 165: ldc2_w 4565824386905710287
      // 168: lload 2
      // 169: invokedynamic H (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/Module_C25ED6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16e: dstore 9
      // 170: aload 4
      // 172: ifnonnull 180
      // 175: return
      // 176: ldc2_w 4558409544831393160
      // 179: lload 2
      // 17a: invokedynamic º (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_C25ED6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17f: athrow
      // 180: new org/rusherhack/client/impl/C_799EE1
      // 183: dup
      // 184: ldc2_w 4564961005348345834
      // 187: lload 2
      // 188: invokedynamic g (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_C25ED6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18d: ldc2_w 4566512456178199002
      // 190: lload 2
      // 191: invokedynamic H (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_C25ED6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 196: ldc2_w 4565358341406532353
      // 199: lload 2
      // 19a: invokedynamic a (Ljava/lang/Object;JJ)Lnet/minecraft/class_1937; bsm=org/rusherhack/client/impl/Module_C25ED6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19f: ldc2_w 4566228016366737478
      // 1a2: lload 2
      // 1a3: invokedynamic a (Ljava/lang/Object;JJ)Lnet/minecraft/class_5321; bsm=org/rusherhack/client/impl/Module_C25ED6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a8: new net/minecraft/class_243
      // 1ab: dup
      // 1ac: dload 5
      // 1ae: dload 7
      // 1b0: dload 9
      // 1b2: invokespecial net/minecraft/class_243.<init> (DDD)V
      // 1b5: invokespecial org/rusherhack/client/impl/C_799EE1.<init> (Lnet/minecraft/class_5321;Lnet/minecraft/class_243;)V
      // 1b8: astore 0
      // 1b9: aload 11
      // 1bb: ldc2_w 4564466262730135918
      // 1be: lload 2
      // 1bf: invokedynamic H (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/Module_C25ED6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c4: aload 0
      // 1c5: ldc2_w 4558113913639268167
      // 1c8: lload 2
      // 1c9: invokedynamic a (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_C25ED6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ce: aload 4
      // 1d0: ifnull 205
      // 1d3: ifne 206
      // 1d6: goto 1e3
      // 1d9: ldc2_w 4558409544831393160
      // 1dc: lload 2
      // 1dd: invokedynamic º (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_C25ED6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e2: athrow
      // 1e3: aload 11
      // 1e5: ldc2_w 4564466262730135918
      // 1e8: lload 2
      // 1e9: invokedynamic H (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/Module_C25ED6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ee: aload 0
      // 1ef: ldc2_w 4565198564094905851
      // 1f2: lload 2
      // 1f3: invokedynamic a (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_C25ED6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f8: goto 205
      // 1fb: ldc2_w 4558409544831393160
      // 1fe: lload 2
      // 1ff: invokedynamic º (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_C25ED6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 204: athrow
      // 205: pop
      // 206: return
   }

   public ModuleCommand Ƽ() {
      return new C_EEFC0E(this, this);
   }

   static {
      long var20 = a ^ 82628577076091L;
      b();
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var20 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)((int)(var20 << var12 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[7];
      int var16 = 0;
      String var15 = "\nH \u0016õµ\u0016ô5nÕ\u009a\u009fG«$\u001aK\u0012Oê\u0018L©ª!Ü+\u00ad&]\u0006\u0010éç¾Û×Þ\u00107Ê\u0090\\\u0087Ç\b¤\u0000 \u009cæ0Û4(¨\b\u008b¦øZº_Î2ò\u008cÐ½-òäë\u008bn\u009bhÆ\u008e;n\u0010ÊÑW)\u0082®juá°\u009e\u00140\u000b¿\u0084\u0010¹&w%\u008c/ý×Í\u0014ÑÈ\u000f\u008e\u0092\u0093";
      int var17 = "\nH \u0016õµ\u0016ô5nÕ\u009a\u009fG«$\u001aK\u0012Oê\u0018L©ª!Ü+\u00ad&]\u0006\u0010éç¾Û×Þ\u00107Ê\u0090\\\u0087Ç\b¤\u0000 \u009cæ0Û4(¨\b\u008b¦øZº_Î2ò\u008cÐ½-òäë\u008bn\u009bhÆ\u008e;n\u0010ÊÑW)\u0082®juá°\u009e\u00140\u000b¿\u0084\u0010¹&w%\u008c/ý×Í\u0014ÑÈ\u000f\u008e\u0092\u0093"
         .length();
      char var14 = ' ';
      int var23 = -1;

      label45:
      while (true) {
         String var24 = var15.substring(++var23, var23 + var14);
         int var10001 = -1;

         while (true) {
            byte[] var19 = var11.doFinal(var24.getBytes("ISO-8859-1"));
            String var33 = a(var19).intern();
            switch (var10001) {
               case 0:
                  var18[var16++] = var33;
                  if ((var23 += var14) >= var17) {
                     b = var18;
                     c = new String[7];
                     i = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var20 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var20 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[2];
                     int var3 = 0;
                     String var4 = "\u009fîrt7Okï\u0086ÔÄ\u000bJæ\u00186";
                     int var5 = "\u009fîrt7Okï\u0086ÔÄ\u000bJæ\u00186".length();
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

                     f = var6;
                     g = new Integer[2];
                     ə = e<"a">(
                        e<"a">(
                           e<"g">(5147792680660801467L, var20),
                           e<"º">(c<"t">(31757, 3011846524099761285L ^ var20), 5149136384864356704L, var20),
                           5146482469493520596L,
                           var20
                        ),
                        5147572564451248145L,
                        var20
                     );
                     return;
                  }

                  var14 = var15.charAt(var23);
                  break;
               default:
                  var18[var16++] = var33;
                  if ((var23 += var14) < var17) {
                     var14 = var15.charAt(var23);
                     continue label45;
                  }

                  var15 = "\u0014Ê\u008aºÈÃ@\u0017²u¬§èÓ¤\u0000Ý?7\u008fS,\u001d{¤vbt \u0012v\u009d ê\u001a\u0084v\u0087×\n\u0010Ãí²$j7À\u0099\u008f\u0094¾2\u0097¬¥w";
                  var17 = "\u0014Ê\u008aºÈÃ@\u0017²u¬§èÓ¤\u0000Ý?7\u008fS,\u001d{¤vbt \u0012v\u009d ê\u001a\u0084v\u0087×\n\u0010Ãí²$j7À\u0099\u008f\u0094¾2\u0097¬¥w"
                     .length();
                  var14 = '(';
                  var23 = -1;
            }

            var24 = var15.substring(++var23, var23 + var14);
            var10001 = 0;
         }
      }
   }

   @Override
   public void onDisable() {
      long var1 = a ^ 37133220684357L;
      e<"a">(e<"H">(this, -4157850160844627846L, var1), -4158798495820555992L, var1);
   }

   @Subscribe
   private void О(EventQuit var1) {
      long var2 = a ^ 39613351341207L;
      e<"a">(e<"H">(this, 5232721574060076712L, var2), 5231774359583873018L, var2);
   }

   public Module_C25ED6() {
      long var1 = a ^ 11179714109357L;
      String var10007 = C_50E836.ˤ(c<"t">(23752, 2800538841757173908L ^ var1));
      c<"t">(13959, 9100134207922512604L ^ var1);
      super(var10007, "Draws a line behind you", e<"g">(4296953076778883203L, var1));
      String var10009 = e<"º">(c<"t">(27465, 5702445993968828182L ^ var1), 4297323885298087350L, var1);
      int var10012 = 3 & 5;
      this.Å = new BooleanSetting(var10009, e<"º">((boolean)(3 & 5), 4304697064888804466L, var1));
      this.Ϟ = new NumberSetting<>(
         e<"º">(c<"t">(26399, 5607673715399619399L ^ var1), 4297402066061294311L, var1),
         e<"º">(1.0F, 4298141771572717401L, var1),
         e<"º">(0.1F, 4298141771572717401L, var1),
         e<"º">(5.0F, 4298141771572717401L, var1)
      );
      var10007 = e<"º">(c<"t">(19049, 8980789913878421043L ^ var1), 4297323885298087350L, var1);
      int var10008 = d<"c">(3875, 5664193875486437446L ^ var1);
      int var10010 = 1;
      Integer var9 = e<"º">(var10008, 4303472751080275164L, var1);
      int var10 = 3 >> 2;
      boolean var10011 = true;
      Integer var11 = e<"º">(var10, 4303472751080275164L, var1);
      var10010 = d<"c">(15119, 5746232169318073451L ^ var1);
      boolean var13 = true;
      this.ʌ = new NumberSetting<>(var10007, var9, var11, e<"º">(var10010, 4303472751080275164L, var1));
      this.վ = new ColorSetting(e<"º">(c<"t">(3357, 268941955292666176L ^ var1), 4297402066061294311L, var1), e<"g">(4303368832216447521L, var1));
      this.Ό = new ArrayList<>();
      int var10003 = 1;
      Setting[] var10001 = new Setting[4];
      var10003 = (boolean)1;
      var10003 = 5 >> 3;
      int var10005 = 1;
      var10001[var10003] = e<"H">(this, 4297823778648503607L, var1);
      var10005 = 3 & 5;
      var10001[3 & 5] = e<"H">(this, 4298651930258515585L, var1);
      boolean var6 = true;
      var10001[2] = e<"H">(this, 4298575654489851288L, var1);
      var6 = true;
      var10001[3] = e<"H">(this, 4298515014046518661L, var1);
      e<"a">(this, var10001, 4296571032770820026L, var1);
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

   private static String c(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 12268;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_C25ED6", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_C25ED6" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 17622;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_C25ED6", var14);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_C25ED6" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 33;
               case 1 -> 10;
               case 2 -> 50;
               case 3 -> 0;
               case 4 -> 41;
               case 5 -> 5;
               case 6 -> 9;
               case 7 -> 24;
               case 8 -> 37;
               case 9 -> 1;
               case 10 -> 39;
               case 11 -> 20;
               case 12 -> 54;
               case 13 -> 45;
               case 14 -> 22;
               case 15 -> 26;
               case 16 -> 63;
               case 17 -> 61;
               case 18 -> 14;
               case 19 -> 15;
               case 20 -> 56;
               case 21 -> 18;
               case 22 -> 47;
               case 23 -> 25;
               case 24 -> 3;
               case 25 -> 19;
               case 26 -> 35;
               case 27 -> 60;
               case 28 -> 23;
               case 29 -> 58;
               case 30 -> 40;
               case 31 -> 46;
               case 32 -> 8;
               case 33 -> 16;
               case 34 -> 48;
               case 35 -> 43;
               case 36 -> 12;
               case 37 -> 52;
               case 38 -> 62;
               case 39 -> 34;
               case 40 -> 57;
               case 41 -> 7;
               case 42 -> 17;
               case 43 -> 28;
               case 44 -> 21;
               case 45 -> 31;
               case 46 -> 6;
               case 47 -> 29;
               case 48 -> 30;
               case 49 -> 4;
               case 50 -> 59;
               case 51 -> 27;
               case 52 -> 2;
               case 53 -> 13;
               case 54 -> 51;
               case 55 -> 55;
               case 56 -> 53;
               case 57 -> 44;
               case 58 -> 32;
               case 59 -> 36;
               case 60 -> 11;
               case 61 -> 42;
               case 62 -> 49;
               default -> 38;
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
      j[0] = "\u0000\u0013bq?\u000f\u001c\t`-%\u001b\f\n+<!\u0013\n\u000fqq$\u0017\u001f\r+)";
      j[1] = "\u00182IDU\u0018\u0006:S\u000b7\u0004\u0001'";
      j[2] = void.class;
      k[2] = "java/lang/Void";
      j[3] = "\u0002[mVew\u001fN5t$z\u0007H";
      j[4] = "Y_O\n[lEEMVAxUF\u0006GEpSC\\\nHi_\u0003NAHmC_M\nDvRXDA\u0007TYI]HLZWYMCFkO";
      j[5] = "1\u00123\u001a6Q:\u001d\"U^Q4\u00121";
      j[6] = float.class;
      k[6] = "java/lang/Float";
      j[7] = "#9eZ&@(6t\u0015AB==t^z";
      j[8] = int.class;
      k[8] = "java/lang/Integer";
      j[9] = "NwE'OGExTh#DKzV'\u000f";
      j[10] = boolean.class;
      k[10] = "java/lang/Boolean";
      j[11] = "AC\f\u0017h4]Y\u000eKr MZEZv(K_\u001f\u0017{1G\u001f\u0018\\n5G_\f\u0017Y.B^\u0019j\u007f5ZX\u0005^";
      j[12] = "55M-*t)/Oq0`9,\u0004`7s?iYf,u3)M-\u0016t7%Oq\u000bd.3Cm?";
      j[13] = "\u001dI7NIy\u0001S5\u0012Sm\u0011P~\u0003T~\u0017\u0015#\u0005Ox\u001bU7Nyc\u001dW5\u0001U_\u0017O$\tUk";
      j[14] = "wP_Q|)kJ]\rf={I\u0016\u001cb5}LLQo,q\f^\u001ao(mP]Qc3|WT\u001a \u0011wFM\u0013k";
      j[15] = "i1\u0017X\u0010j@\b\u000bB\u00126Z\u001c\u001bAY']\u000f\u001d\u0004\u0004!F\t\u0011D\u0010ja\u0018\f^\u001e*UF";
      j[16] = "l\u0016\u0012K]\"p\f\u0010\u0017G6`\u000f[\u0006C>f\n\u0001Kϫ";
      j[17] = "esd%!\fn|uj\\\u0014}{|#";
      j[18] = "q@\u0015\u000b\u007f\u000emZ\u0017We\u001a}Y\\Fb\t{\u001c\u0007Qd\u0017m\u001c&L`\u001el";
      j[19] = "QTbU\u000b:MN`\t\u0011.]M+\u0018\u0015&[HqU\u0018?W\bf\u0014\u0017)WA+8\u0016!XOb\u000e\u000b.JOj\u0015";
      j[20] = "(\u001c+9vq+\u0012s>1s'S\r9,w";
      j[21] = "\u0013P&e\n7\u0016\u001f\u0016mH;";
      j[22] = "vh^\u00004\u001cvhI\\8\u0013l#IB8\u0006kR\u001d\u001ao";
      j[23] = double.class;
      k[23] = "java/lang/Double";
      j[24] = "}P8V96}P/\n59g\u001b/\u00145,`j~@fg";
      j[25] = "a\u000eQ\r5\u000ea\u000eFQ9\u0001{EFO9\u0014|4\u0017\u0017k";
      j[26] = ")\u0016K8\u0015\f\"\u0019Zwt\u0002)\u0012^-";
      j[27] = "Rx+hp0Rx<4|?H3<*|*OBlw-";
      j[28] = "e\u0002\u001f\u001b\bZy\u0018\u001dG\u0012Ni\u001bVV\u0015]o^\u000bP\u000e[c\u001e\u001f\u001b)J~\u0004\u0011[\u001d";
      j[29] = "\u001c-Dz\u0011=\u001c-S&\u001d2\u0006fS8\u001d'\u0001\u0017\u0001mOc";
      j[30] = "\u000fMt/k#\u0013Wvsq7\u0003T=bu?\u0005Qg/p;\u0010S=ͱ";
      j[31] = "\u0012\u001cLbs\u0014\u000e\u0006N>i\u0000\u001e\u0005\u0005/m\b\u0018\u0000_b`\u0011\u0014@N:d\u000f\t\u001d\u0005\"d\u0015\n\u0001Y'/$\u000b\u000bE8Q\u0000\u001e\u0005N8";
      j[32] = "\r\u001b8)l\u001b\r\u001b/u`\u0014\u0017P/k`\u0001\u0010!~28D";
      j[33] = "dtD\nS&dtSV_)~?SH_<yN\u0001\u0011\u000f";
      j[34] = ")d\u00137w\u001b)d\u0004k{\u00143/\u0004u{\u00014^U!)A";
      j[35] = "?9[\u001d1\u0010##YA+\u00043 \u0012P/\f5%H\u001d\"\u00159e{_,\u00071'O";
      j[36] = "Z\u0011fcZEZ\u0011q?VJ@Zq!V_G+'~\u0005\u001d";
      j[37] = "C\"\u001f(\u0002\u0006_8\u001dt\u0018\u0012O;Ve\u001c\u001aI>\f(\u0011\u0003E~\nc\u001e\u0017I\"VO\"\u0016B4\u001dt\u0015\u0001\u001f\u0014";
      j[38] = "l*\r\t\u001f0l*\u001aU\u0013?va\u001aK\u0013*q\u0010M\u0012Jn";
      j[39] = "\u0015o\u0018`Y^\tu\u001a<CJ\u0019vQ-GB\u001fs\u000b`J[\u00133\u001a8NE\u000enQ<NE\u001ex\r`n]\u001fs\u000b\u001cNE\u001ex\r}o";
      j[40] = "h\u0016e=w\nt\fgam\u001ed\u000f,pi\u0016b\nv=l\u0012w\b,֑";
      j[41] = "T^J%l]HDHyvIXG\u0003hrA^BY%\u007fXR\u0002Kn\u007f\\N^H%}GVALez\u0006vCI~rMxC@f\u007fF_";
      j[42] = "zN\u001byi\u000b0I@xP+\u0011a7\u0003j\u0006*RHh \u0001qS";
      j[43] = "gk\u001f\u0001\u00036t/\u000b\u0012|`x>gJ\u00000}8YB\u0001ubR";
      j[44] = ":\u0007+\u0007\r0jIh\u001er,o\u0013m\u00185<\u0006Jh\u0016\n+{GjH\bR:\u0007+\u0007\r0jIh\u001er";
      j[45] = "x&q\u0002M$\"<g\u00045*w @\u0016Q8w\\\u007f\u001f\b.'b`\u0002V|\u001a";
      j[46] = "\u000f'\u0004\u0007F!X,\u0001\u001aw\"\u0005\u0003\u001c\u001f\u001a^\u000f1\u001aCOa\u0001!\u0004\u001fw";
      j[47] = "\u0016j24\u001e[\u0013|3O\u0019\u0007\u001b|Ur\u001a\u0005\u0011h(\u007f\u0018[\u0013\u0011";
      j[48] = "B\u0006<@\u0017^QB(Sh\tAV;v\t\u0003V?$M\u0012]TS*V\u0013\u0015;_;HP\nWQ I\u0018e\u0006G'J\u0011\u0018\u000bEyHh\\G\u0002'XVTFG82";
      j[49] = "E\u0015K!\bJ\\\u0006\u0006)1\u001eL\u0013,pZ\u0012L\u0013t|OJ]P\u0012uKMJo";
      j[50] = "0(VpgX0qC,^Imnxt:[mHiW^\u001bxq^d#\u0016z/\\\u001d";
      j[51] = "\u001b{![&r\u0013(' s\u001bL)l\u001c\u007frH<%A\u001a}GuaEsyR<< ";
      j[52] = ">\u000e'*j#;\u0018&Qls$\u0012><\u0016#9\u00168(k.;H:Qw~|\u001e}ohc\"L@";
      j[53] = "HW\u000eM_+FZQ\u000f$p\u0011VU\u001bM|(XU\u000bI\u001aI\bQ\u001b\u0019jH\tS\u001f$";
      j[54] = "4pF#f\":kGk\t 5bXw^wo2\u0005\u001bf+1uAwi.ka";
      j[55] = ":R\u001d1i_pRJ Q\\-@.#7_-F\u00194QJyD\u00061jY=P\u0015N";
      j[56] = "r\u0001\n1F,r\u0017\n,z*q\u0013\u0004/\u0016\u0018&T_rCOs\n\u00012\u0007#|\u000f[&z";
      j[57] = "[x1Q]gSt\"\u00003nYb8[_\\\r$b\u0002\u0003\u000b[{=FNgT~gR3dQ{\"A_kT!6<";
      j[58] = "\fg\u0015]e\u0004\u0002|\u0014\u0015\n\u0006\ru\u000b\t]QW%Uee\r\tb\u0012\tj\bSv";
      j[59] = "J$_<phB(Lm\u001eaH>V6rS\u001cx\fn\"\u0004J'S+chE\"\t?\u001ek@'L,rdE}XQ";
      j[60] = "Ry\u0002&^(\u0018yU7f+Ek.0\u001a>Ig0%\u000f/K\u0017\u0012%\n>TwVa\u00038(";
      j[61] = "\u000e+\u00161v?\u0000&Is\rpY)TgJ`0r\u0010j`3@s\u0011hd\u000e\u000e+\u00161v?\u0000&Is\r";
      j[62] = "VZ+#r\u000b\u0001Q.>C\u000eVK5;=\u0019;Z)-1\u0015\u0003O\"g-tVZ+#r\u000b\u0001Q.>C";
      j[63] = "!\u0017\u0000\u001fq[$\u0001\u0001df\u00018\u0010\u000e\u0005k\u001d^\r\u0007Yf[`\u0012\u001a\u00074faU\u0007\t0\u0016`T\u0005\r\r";
      j[64] = "FC#/h>CU\"T{nE8y,w{@Et.)y9Y$i\u007f>\u0007F97-\u0003";
      j[65] = ":bM\u001cw92n^M\u001908xD\u0016u\u0002l>\u001eO(U:aA\u000bd95d\u001b\u001f\u0019:0a^\fu55;Jq";
      j[66] = "h}'&\u001bt,h\"$+t7~rgus7dv\u001b\u0017p.$*b[h:c\u001b";
      j[67] = "/gShq6|r\tj\u0011>!r\u000f5}\fv1^b*[4`\u001d-vd.n\u0003)\u0011";
      j[68] = "V%;\u0010k\u0017N\"b^\u001aʞ<-\u007f]h\u0013\u00048t\u0017trV<v]{JC7<A\u001a";
      j[69] = "bbgG\u000bX{{wTa\u0018\tpgX\u0013U1el\u0012\u000f4canX\u0000\fvj$Da";
      j[70] = "rJ*W9fr\\*J\u0005`qX$IiR&\u001f\u007f\u0017:\u0005sA!Txi|D{@\u0005";
      j[71] = "\u0004P$<\u000f2\u0007\u00154>p9\u0007\u0002;.'nYUcB\u001e9\b\u0016c!\u001e/\b\u000b";
      j[72] = "MG\u000e$h\\\u001d\tM=\u0017_\u0017Kk?sC\u001c7\b.tF\bJ\u0005,*Dq";
      j[73] = "tgbY\u0018):teUh\"(t<E\u00145?@0B\u00149#t&>\u0001:?`eE\u0010:{}]\u0007\u0014e&qc\u000f\u0015 9\u001b";
      j[74] = "C`\u001a*DO]8\t|/љ8:\u001fm\u0017IT4\u0004l_";
      j[75] = "z\n9Uly\u007f\u001c8.{ h\u0018$.)88\u00124\u0010!9}\r^";
      j[76] = "\u0003WTR\u001c\u007f\u001aM\u0005\u0019%t\u0002HFt\u001e$X\u0015>CZe]BRMAd\u0015-";
      j[77] = ".7 \u0013K\u000e ,![$\f/%>Gs[uub+K\u0007+2'GD\u0002q&";
      j[78] = "q\u0001q\u0011W\u0000yRwjǟi;@c\bQ\bp\\r\u0010k";
      j[79] = "_\u0011Uewi^NM<\u0014U)gx\u0016N\u000f_\u0011Uewi^NM<";
      j[80] = "+\u0003A+'7o\u0016D)\u0017'y\u0003\u0000{P7\u0010[\u0017k*hi\u0017\u000f\u007fmY+\u0003A+'7o\u0016D)\u0017";
      j[81] = "a:U\u001fz^r~A\f\u0005\u000fulL\u000b\u0005\u001cdoW\u0011eX fQm<\u0019%`GS4\u0018`\u007f-";
      j[82] = "\u0014oS:2#\u0011yRA'r\u0007\u0014U!suV*J<-'k+\r!##\u001b*\f#'\u001e";
      j[83] = "<S\u0007il\"=\u0013\u0019d\u000e\u0007\u0017h+EA\u001b\u001co?IE\u0010\u0017t4\u0004c&)RT{4-,O";
      j[84] = "@\u0010$32v@\u0006$.\u000epC\u0002*-bB\u0011Esz5\u0015M\u0017vpnx\u001e\u0002,r\u000e";
      j[85] = "L(L\u001djHD{JfԠ!M-@\u000bo_MtUW";
      j[86] = "v*.Pij~y(+ˑ\u0003wk5S'f9+iZ";
      j[87] = "!\u001czz+y)O|\u0001ρ\u0010 ]ayeun\u001d=p";
      j[88] = "=\u0000\fI\u001aM+Z\\\b ԼY\u0001\u0018\u0004R\u0012a\u0014\u0013NNs";
      j[89] = "\u0013<,A\u0007f\u001bo*:ο\u000f]x7AG2Xn6";
      j[90] = "|3H.\u001dq|%H3!w\u007f!F0ME(f\u001dn\u0011\u0012}8C-\\~r=\u00199!";
      j[91] = "rd\u0013\u0011K\u0006z7\u0015jºor6QV\u0019T2?_\u0014";
      j[92] = "\r!v)\u0012W\u0013ye\u007fytvcbf\u0006YIylx\u0002";
      j[93] = "Pj%=/mC.1.P-D/\u0019.6;v2130V\u00159 ra/Y!45PoUn>%ngT+!O";
      j[94] = "\riTAJe\fpT_'o\u0001\u000eU\u0000\\t\u0015kVELv";
      j[95] = "H\u0019%w\u0018(@\u00156&v!J\u0003,}\u001a\u0013\u001cAu%OD\u0018F,wK4\u0019G.sv";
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
               var12 = D(1876456344561265L, 0L);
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
               var23 = D(1876456344561265L, 0L);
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
               var23 = D(1876456344561265L, 0L);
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
         if (var8 != 'H' && var8 != 194 && var8 != 'g' && var8 != 'V') {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'a') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 186) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'H') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 194) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'g') {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_C25ED6" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
