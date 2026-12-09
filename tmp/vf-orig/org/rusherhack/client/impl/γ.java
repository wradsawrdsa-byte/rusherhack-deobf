package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_2561;
import org.rusherhack.client.api.feature.hud.ListHudElement;
import org.rusherhack.client.api.feature.hud.ListHudElement.ListItem;
import org.rusherhack.client.api.feature.module.IModule;
import org.rusherhack.local.LocalAccess;

public final class γ extends ListItem {
   private final IModule ɘ;
   private static final long b = yd.a(-3244502651777948144L, 2702478147567340112L, MethodHandles.lookup().lookupClass()).a(205403136518601L);
   private static final Object[] c = new Object[50];
   private static final String[] d = new String[50];

   public boolean shouldRemove() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/γ.b J
      // 03: ldc2_w 33796289238057
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 1350795602237462334
      // 0b: lload 1
      // 0c: invokedynamic Õ (JJ)Z bsm=org/rusherhack/client/impl/γ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 3
      // 12: aload 0
      // 13: dup
      // 14: ldc2_w 1346685108298620951
      // 17: lload 1
      // 18: invokedynamic U (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/Ď; bsm=org/rusherhack/client/impl/γ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d: swap
      // 1e: ldc2_w 1347598577197349777
      // 21: lload 1
      // 22: invokedynamic U (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/feature/module/IModule; bsm=org/rusherhack/client/impl/γ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27: ldc2_w 1350631192847448397
      // 2a: lload 1
      // 2b: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/γ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30: iload 3
      // 31: ifeq 59
      // 34: ifne 55
      // 37: goto 44
      // 3a: ldc2_w 1347539601565358064
      // 3d: lload 1
      // 3e: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/γ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43: athrow
      // 44: bipush 3
      // 45: bipush 5
      // 46: iand
      // 47: dup
      // 48: dup
      // 49: pop2
      // 4a: ireturn
      // 4b: ldc2_w 1347539601565358064
      // 4e: lload 1
      // 4f: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/γ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54: athrow
      // 55: bipush 0
      // 56: bipush 1
      // 57: dup
      // 58: pop2
      // 59: ireturn
      // try (8 -> 23): 24 java/lang/MatchException
      // try (22 -> 35): 35 java/lang/MatchException
   }

   public γ(Ď var1, ListHudElement var2, IModule var3) {
      IModule var4 = var3;
      γ var5 = this;
      var5./* $VF: Unable to resugar constructor */<init>(var5.Ϯ = var1, var2);
      var5.ɘ = var4;
   }

   private class_2561 S() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/γ.b J
      // 003: ldc2_w 1102540100313
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w 6075150326638865664
      // 00b: lload 1
      // 00c: invokedynamic Õ (JJ)Z bsm=org/rusherhack/client/impl/γ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: istore 3
      // 012: aload 0
      // 013: astore 4
      // 015: aload 4
      // 017: ldc2_w 6071906146958523745
      // 01a: lload 1
      // 01b: invokedynamic U (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/feature/module/IModule; bsm=org/rusherhack/client/impl/γ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 020: ldc2_w 6075344567208048124
      // 023: lload 1
      // 024: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/γ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 029: dup
      // 02a: astore 0
      // 02b: iload 3
      // 02c: ifne 072
      // 02f: ldc2_w 6071547394195144656
      // 032: lload 1
      // 033: invokedynamic ú (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/γ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 038: ifne 08f
      // 03b: goto 048
      // 03e: ldc2_w 6071823839485055232
      // 041: lload 1
      // 042: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/γ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 047: athrow
      // 048: aload 4
      // 04a: ldc2_w 6070990032651478759
      // 04d: lload 1
      // 04e: invokedynamic U (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/Ď; bsm=org/rusherhack/client/impl/γ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053: ldc2_w 6074359583789569281
      // 056: lload 1
      // 057: invokedynamic U (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/EnumSetting; bsm=org/rusherhack/client/impl/γ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05c: ldc2_w 6074496446702837927
      // 05f: lload 1
      // 060: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/γ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 065: goto 072
      // 068: ldc2_w 6071823839485055232
      // 06b: lload 1
      // 06c: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/γ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 071: athrow
      // 072: iload 3
      // 073: ifne 0c0
      // 076: ldc2_w 6071924711356520337
      // 079: lload 1
      // 07a: invokedynamic í (JJ)Lorg/rusherhack/client/impl/Ĳ; bsm=org/rusherhack/client/impl/γ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07f: if_acmpne 0a3
      // 082: goto 08f
      // 085: ldc2_w 6071823839485055232
      // 088: lload 1
      // 089: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/γ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e: athrow
      // 08f: ldc2_w 6072289387802224152
      // 092: lload 1
      // 093: invokedynamic Õ (JJ)Lnet/minecraft/class_5250; bsm=org/rusherhack/client/impl/γ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 098: areturn
      // 099: ldc2_w 6071823839485055232
      // 09c: lload 1
      // 09d: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/γ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2: athrow
      // 0a3: aload 4
      // 0a5: ldc2_w 6070990032651478759
      // 0a8: lload 1
      // 0a9: invokedynamic U (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/Ď; bsm=org/rusherhack/client/impl/γ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae: ldc2_w 6071758135697729739
      // 0b1: lload 1
      // 0b2: invokedynamic U (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/EnumSetting; bsm=org/rusherhack/client/impl/γ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b7: ldc2_w 6074496446702837927
      // 0ba: lload 1
      // 0bb: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/γ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: checkcast org/rusherhack/client/impl/Ǹ
      // 0c3: ldc2_w 6071666169376008394
      // 0c6: lload 1
      // 0c7: invokedynamic ú (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/γ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc: lookupswitch 81 2 1 28 2 68
      // 0e8: aload 0
      // 0e9: goto 0f6
      // 0ec: ldc2_w 6071823839485055232
      // 0ef: lload 1
      // 0f0: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/γ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5: athrow
      // 0f6: bipush 0
      // 0f7: ifne 0f6
      // 0fa: ldc2_w 6071116721703978354
      // 0fd: lload 1
      // 0fe: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/γ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 103: goto 11e
      // 106: ldc2_w 6071823839485055232
      // 109: lload 1
      // 10a: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/γ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: athrow
      // 110: aload 0
      // 111: ldc2_w 6071223807207614624
      // 114: lload 1
      // 115: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/γ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11a: goto 11e
      // 11d: aload 0
      // 11e: astore 0
      // 11f: ldc2_w 6071575650231947389
      // 122: lload 1
      // 123: invokedynamic í (JJ)Lnet/minecraft/class_2583; bsm=org/rusherhack/client/impl/γ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: ldc2_w 6074804867376878674
      // 12b: lload 1
      // 12c: invokedynamic í (JJ)Lnet/minecraft/class_124; bsm=org/rusherhack/client/impl/γ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 131: ldc2_w 6074286382917311487
      // 134: lload 1
      // 135: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2583; bsm=org/rusherhack/client/impl/γ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13a: astore 5
      // 13c: ldc2_w 6071575650231947389
      // 13f: lload 1
      // 140: invokedynamic í (JJ)Lnet/minecraft/class_2583; bsm=org/rusherhack/client/impl/γ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 145: aload 4
      // 147: ldc2_w 6070990032651478759
      // 14a: lload 1
      // 14b: invokedynamic U (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/Ď; bsm=org/rusherhack/client/impl/γ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 150: ldc2_w 6072331521419868042
      // 153: lload 1
      // 154: invokedynamic U (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/setting/ColorSetting; bsm=org/rusherhack/client/impl/γ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 159: ldc2_w 6075124883432395356
      // 15c: lload 1
      // 15d: invokedynamic ú (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/γ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 162: ldc2_w 6071165880676397793
      // 165: lload 1
      // 166: invokedynamic ú (Ljava/lang/Object;IJJ)Lnet/minecraft/class_2583; bsm=org/rusherhack/client/impl/γ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16b: astore 6
      // 16d: aload 4
      // 16f: ldc2_w 6070990032651478759
      // 172: lload 1
      // 173: invokedynamic U (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/Ď; bsm=org/rusherhack/client/impl/γ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 178: ldc2_w 6074359583789569281
      // 17b: lload 1
      // 17c: invokedynamic U (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/EnumSetting; bsm=org/rusherhack/client/impl/γ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 181: ldc2_w 6074496446702837927
      // 184: lload 1
      // 185: invokedynamic ú (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/γ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18a: checkcast org/rusherhack/client/impl/Ĳ
      // 18d: ldc2_w 6071386397388381454
      // 190: lload 1
      // 191: invokedynamic ú (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/γ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 196: tableswitch 26 0 2 46 191 221
      // 1b0: new java/lang/MatchException
      // 1b3: dup
      // 1b4: aconst_null
      // 1b5: dup
      // 1b6: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 1b9: athrow
      // 1ba: ldc2_w 6071823839485055232
      // 1bd: lload 1
      // 1be: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/γ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c3: athrow
      // 1c4: ldc "\u0015"
      // 1c6: bipush 0
      // 1c7: ifne 270
      // 1ca: ldc2_w 6074385804956767513
      // 1cd: lload 1
      // 1ce: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/γ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d3: ldc2_w 6074943074763021522
      // 1d6: lload 1
      // 1d7: invokedynamic Õ (Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=org/rusherhack/client/impl/γ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1dc: dup
      // 1dd: astore 7
      // 1df: ldc "x"
      // 1e1: ldc2_w 6071476106666679355
      // 1e4: lload 1
      // 1e5: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/γ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ea: ldc2_w 6074943074763021522
      // 1ed: lload 1
      // 1ee: invokedynamic Õ (Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=org/rusherhack/client/impl/γ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f3: aload 5
      // 1f5: ldc2_w 6075257307250616370
      // 1f8: lload 1
      // 1f9: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=org/rusherhack/client/impl/γ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fe: ldc2_w 6070880774497876688
      // 201: lload 1
      // 202: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=org/rusherhack/client/impl/γ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 207: aload 7
      // 209: aload 0
      // 20a: ldc2_w 6074943074763021522
      // 20d: lload 1
      // 20e: invokedynamic Õ (Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=org/rusherhack/client/impl/γ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 213: aload 6
      // 215: ldc2_w 6075257307250616370
      // 218: lload 1
      // 219: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=org/rusherhack/client/impl/γ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21e: ldc2_w 6070880774497876688
      // 221: lload 1
      // 222: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=org/rusherhack/client/impl/γ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 227: aload 7
      // 229: dup_x2
      // 22a: ldc "h"
      // 22c: ldc2_w 6074385804956767513
      // 22f: lload 1
      // 230: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/γ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 235: ldc2_w 6074943074763021522
      // 238: lload 1
      // 239: invokedynamic Õ (Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=org/rusherhack/client/impl/γ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23e: aload 5
      // 240: ldc2_w 6075257307250616370
      // 243: lload 1
      // 244: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=org/rusherhack/client/impl/γ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 249: ldc2_w 6070880774497876688
      // 24c: lload 1
      // 24d: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=org/rusherhack/client/impl/γ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 252: pop
      // 253: pop2
      // 254: areturn
      // 255: aload 0
      // 256: invokedynamic makeConcatWithConstants (Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ " \u0001" ]
      // 25b: ldc2_w 6074943074763021522
      // 25e: lload 1
      // 25f: invokedynamic Õ (Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=org/rusherhack/client/impl/γ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 264: aload 6
      // 266: ldc2_w 6075257307250616370
      // 269: lload 1
      // 26a: invokedynamic ú (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=org/rusherhack/client/impl/γ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26f: areturn
      // 270: goto 1c6
      // 273: ldc2_w 6072289387802224152
      // 276: lload 1
      // 277: invokedynamic Õ (JJ)Lnet/minecraft/class_5250; bsm=org/rusherhack/client/impl/γ.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27c: areturn
      // try (19 -> 25): 26 java/lang/MatchException
      // try (21 -> 40): 41 java/lang/MatchException
      // try (45 -> 51): 52 java/lang/MatchException
      // try (47 -> 60): 60 java/lang/MatchException
      // try (74 -> 80): 81 java/lang/MatchException
      // try (85 -> 91): 91 java/lang/MatchException
      // try (129 -> 150): 150 java/lang/MatchException
   }

   public class_2561 getText() {
      long var1 = b ^ 126830767059919L;
      γ var3 = this;
      String var10000 = var3;
      String var6 = a<"ú">(a<"U">(var3, -5380169730123703177L, var1), -5379853090062274071L, var1);

      label33: {
         label32: {
            label31: {
               try {
                  switch (a<"ú">(
                     (Ǹ)a<"ú">(a<"U">(a<"U">(var10000, -5380096082091767823L, var1), -5380317761718580771L, var1), -5378846002267848271L, var1),
                     -5380510260337702436L,
                     var1
                  )) {
                     case 1:
                        var10000 = var6;
                        break;
                     case 2:
                        break label32;
                     default:
                        break label31;
                  }
               } catch (MatchException var5) {
                  throw a<"Õ">(var5, -5380392229622599658L, var1);
               }

               try {
                  while (false) {
                  }

                  var10000 = a<"ú">(var10000, -5379969611011038108L, var1);
                  break label33;
               } catch (MatchException var4) {
                  throw a<"Õ">(var4, -5380392229622599658L, var1);
               }
            }

            var10000 = var6;
            break label33;
         }

         var10000 = a<"ú">(var6, -5379791954830505546L, var1);
      }

      String var7 = var10000;
      return a<"ú">(a<"Õ">(var7, -5379273979814216252L, var1), a<"ú">(var3, -5379614942172748797L, var1), -5379994245759083578L, var1);
   }

   static {
      b();
   }

   private static MatchException a(MatchException var0) {
      return var0;
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (d[var4] != null) {
         return var4;
      }

      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      int var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 39;
         case 1 -> 59;
         case 2 -> 52;
         case 3 -> 23;
         case 4 -> 45;
         case 5 -> 28;
         case 6 -> 51;
         case 7 -> 25;
         case 8 -> 60;
         case 9 -> 8;
         case 10 -> 56;
         case 11 -> 54;
         case 12 -> 35;
         case 13 -> 31;
         case 14 -> 33;
         case 15 -> 27;
         case 16 -> 24;
         case 17 -> 22;
         case 18 -> 1;
         case 19 -> 62;
         case 20 -> 63;
         case 21 -> 38;
         case 22 -> 29;
         case 23 -> 58;
         case 24 -> 7;
         case 25 -> 19;
         case 26 -> 30;
         case 27 -> 5;
         case 28 -> 61;
         case 29 -> 46;
         case 30 -> 13;
         case 31 -> 44;
         case 32 -> 53;
         case 33 -> 48;
         case 34 -> 43;
         case 35 -> 50;
         case 36 -> 47;
         case 37 -> 26;
         case 38 -> 2;
         case 39 -> 36;
         case 40 -> 16;
         case 41 -> 10;
         case 42 -> 17;
         case 43 -> 20;
         case 44 -> 34;
         case 45 -> 4;
         case 46 -> 14;
         case 47 -> 21;
         case 48 -> 3;
         case 49 -> 55;
         case 50 -> 12;
         case 51 -> 18;
         case 52 -> 6;
         case 53 -> 42;
         case 54 -> 0;
         case 55 -> 40;
         case 56 -> 15;
         case 57 -> 37;
         case 58 -> 57;
         case 59 -> 41;
         case 60 -> 32;
         case 61 -> 11;
         case 62 -> 49;
         default -> 9;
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

      d[var4] = new String(var13);
      return var4;
   }

   private static void b() {
      c[0] = "=\u0010XGWS!\nZ\u001bMG1\t\u0011\nIO7\fKGLK\"\u000e\u0011ŧ";
      c[1] = "Sd\u0014N\u0001(O~\u0016\u0012\u001b<_}]\u0003\u001c/Y8\u0000\u0005\u0007)Ux\u0014N63I{ \u0005\u0007)Ux\u0014";
      c[2] = "\u0005\u0006u\u001c*c\u0005\u0006b@&l\u001fMb^&y\u0018<3\u0007\u007f9";
      c[3] = "\u0005rzk\u0012\\\u0005rm7\u001eS\u001f9m)\u001eF\u0018H?wK";
      c[4] = "i7\u00006c\u000eu-\u0002jy\u001ae.I{~\tck\u0014}e\u000fo+\u00006B\u001er1\u000evv";
      c[5] = "T*{\u0007l\u001f_%jH\r\u0011T.n\u0012";
      c[6] = "K(,\u0013<bW2.O&vG1e^\"~A4?\u0013'zT6eO+y@?9\u0013կ";
      c[7] = "g/U}\bfl D2u~\u007f'M{";
      c[8] = boolean.class;
      d[8] = "java/lang/Boolean";
      c[9] = "+5B\u0014w{7/@Hmo',\u000bYig!)Q\u0014d~-iV_qz-)B\u0014Fa((Wi`z0.K]";
      c[10] = int.class;
      d[10] = "java/lang/Integer";
      c[11] = "\u000b'FMbx\u0017=D\u0011xl\u0007>\u000f\u0000|d\u0001;UMq}\r{G\u0006qy\u0011'DM}b\u0000 M\u0006>D):E\u0016|h";
      c[12] = "ea9qo@ea.-cO\u007f*.3cZx[xm7\u0019";
      c[13] = "\u0017_I\"\u0001.\u0017_^~\r!\r\u0014^`\r4\ne\u000f9Zv";
      c[14] = "-\nm'k\u001d1\u0010o{q\t!\u0013$ju\u0001'\u0016~'p\u00052\u0014$Ļ";
      c[15] = "VVJ<y~JLH`cjZO\u0003qgb\\JY<bfIH\u0003Ρ";
      c[16] = "0>\u0019Z\u0002A;1\b\u0015aL.<\u0007~TN?/\u001bRCC";
      c[17] = "hy\u0010Y>:tc\u0012\u0005$.d`Y\u0014#=b%\u0019\u00188&ab\u0014\u00168&heY\u00035?b%9\u00188&ab\u0014\u00168&he";
      c[18] = "\u00169--l\u0000\n#/qv\u0014\u001a d`r\u001c\u001c%>-w\u0018\t'dǻ";
      c[19] = ":bX9\u001bB&xZe\u0001V6{\u0011t\u0006E0>Vy\u001dR'v^t\fD{Yqv\u0004R1";
      c[20] = "V+\u0019S\u00031\u0016j\u001dhГH\u001fg\u0001\n\b0\u0002p\b";
      c[21] = "/~R)q\u001c*\"\u00002\u0010B{eQ2|p/!\u0000j/',}V8rJniQ%\u0010\u001eqzM4+\u001b-(VU";
      c[22] = "DBjrlgN\u00037zQ9\u0013@Pi5+\u0013<2:;fC\u0003s8;2~";
      c[23] = "f\\ln(\u001e9[doRǌZ\u001dvho\u001d \u0010qg( g@)joZjG&-R";
      c[24] = "h@p\u000f/\\(\u0001t4Ɏ%gC!KbFe\u0018g_^";
      c[25] = "r\u001f'?\n\u0013#S;/h\u000e!R\u001c;\f\u001c!t\r\u0018h^rU.7\u0010\u0019 \u0016|R";
      c[26] = "H\u0007U2ZA\u0012_W81L\u0015F-5MJ\u0014S\u001411\u001e\u0018\u0005UeK\u0013\u001f\n\u0012X";
      c[27] = "C)Z:\u000bHH/V6e\u001d\u001e0]0\t/Is\u0003f[xJ+^+\u0004COw\f0eH\u0016+P9UC\u0010'\\W";
      c[28] = "79\\\u0014fMwxX/ù469\bE|Vla\nO\u0017\n8<J\u0013t\bcz^/";
      c[29] = "K \\y\t\u001b\t4[dk\u0018\u0010)_x<OIt\u0003\u0014Q\u0012\u0016)Yy\u0013\u0006\u00114";
      c[30] = "J\u0014g5\u0010\u0014\nUc\u000eշmE\u00176q]\u000eGLpea";
      c[31] = "dTQv}x>H\u0013i\u0019v8L\tvuDi\u000bU.!\u0013hPV,$ieWYk\u0019#0W\u0004\u007f)(6[\b\u0011";
      c[32] = "|aTcg0qf[$Z6&\\\u0013&70\nh\u00103Zw!>Vc z&1\u0011^";
      c[33] = "\u001d\u0006j\u000ffY\u0018Z8\u0014\u0007\u0007I\u001di\u0014k5\u001f_0H6b\u001b_r\u001fb\u001a\\\r1M\u0007[C\u0002u\u0012<^\u001fPns";
      c[34] = "\u0011\u001d= v5\b@5!\u0006,\u0002H0wo/x\u001bojj.\u0000\\=)8K";
      c[35] = "\rD\u0015\u0016IN\u0005\u0018P\u0016udd\u0012N@\u0012[\u000fHR\u0002\r?";
      c[36] = "Os6\"\u001b\u0001G/s\"'Ζ&%4%\u001c\u0001_eu!";
      c[37] = "W\u001a-[: \\\u001c!WTu\n\u0003*Q8G^Gz\u000bn\u0010V\u001brQ0{\f\u00070NT \u0002\u0018'Xd+\u0004\u0014+6";
      c[38] = "\u0006\u0004Q:'Y\u000b\u0003^}\u001a_\\ \txwYp\r\u0015j\u001a\u001e[[S:`\u0013\\T\u0014\u0007";
      c[39] = "\u0016/_K\u000f\u0015\u0016p_K\u007fC\u00174|\u0012\u001aAzuZDB\u0011\u0000x]K\u0005,";
      c[40] = "bt\u000f&ztj(J&Fl\u000by[-\u007fn5tLw%\u0005axUq-;lo\u000f+F";
      c[41] = "\u001d+x8\u001f\u001e]j|\u0003āgTg`a\u0014\u001fIpi";
      c[42] = "b=45\u001bB{`<4k{EJXmRP:t&t\u000fX;";
      c[43] = ";\u001e\u0007\u0012\u001d\u00063BB\u0012!ȧRI\u0005AK\u001c0\u0013]CA";
      c[44] = "$@\u000eH*\u0013)G\u0001\u000f\u0017\bbmT\rk\u0018\u0019\u001e\u000fMhUz\u001cT\u000b|i";
      c[45] = "w\t-\u0013\u0011m,\ts\u0016u{\u001c[tSHjfVs\\\u000fW!\u0006+QH-,\u0001$\u0016u";
      c[46] = "\"DxlA\u000b \u00109i}\u00104\u0010 4\u0014\u0013NC\u007f)\u0011\u00126\u0004-jCw";
      c[47] = "\\\\\u001d|l\u0002Y\u0000Og\rW\u0004V\u001alZ\u0003Y\u0000@8\r\u0000\u0002X\u0002a6\u0005^\n\u0019";
      c[48] = "\u0003]?tcgC\u001c;OƤ\u001e\fQ3\"pl]\u001d/2";
      c[49] = "\u0012\u00183\\\u000f3H\u0004qCk=N\u0000k\\\u0007\u000f\u001fG7\u0004PX\u0013\u0019lV\u0005h\u0018\u001f`Zk";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4]);
            c[var4] = var5;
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
      }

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

   private static Field g(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      }

      String var6 = d[var4];
      int var7 = var6.indexOf(8);
      Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = c(var12, var10, var11);
         if (var13 != null) {
            c[var4] = var13;
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = d(var14[var15], var10, var11);
               if (var13 != null) {
                  c[var4] = var13;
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
            var12 = f(412761782040609L, 0L);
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
      }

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

   private static Method h(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      }

      String var6 = d[var4];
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
            c[var4] = var26;
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = f(412761782040609L, 0L);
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
                  c[var4] = var19;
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
            var23 = f(412761782040609L, 0L);
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      int var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 85 && var8 != 196 && var8 != 237 && var8 != 245) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 250) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 213) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 85) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 196) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 237) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments(var9, var3.parameterCount() - 2, long.class, long.class);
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

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/γ" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
