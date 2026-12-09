package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.Function;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_2596;
import net.minecraft.class_2960;
import net.minecraft.class_9145;
import org.rusherhack.client.Ĩ;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.render.C_B3684F;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.logging.Logger;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.setting.StringSetting;
import org.rusherhack.local.LocalAccess;

public final class Module_1AAE58 extends ToggleableModule {
   private final BooleanSetting ɩ;
   private final BooleanSetting ō;
   private final BooleanSetting ɘ;
   private final BooleanSetting ϟ;
   private final StringSetting Ӈ;
   private final StringSetting ԟ;
   private final BooleanSetting ŉ;
   private final HashMap<class_9145<?>, BooleanSetting> ɧ;
   private final BooleanSetting Ĩ;
   public static Module_1AAE58 ÿ;
   private final HashMap<class_9145<?>, BooleanSetting> ʉ;
   private final BooleanSetting ɽ;
   private Logger Ɔ;
   private static final long a = C_D10D50.a(5576988558593085108L, 346980112667433466L, MethodHandles.lookup().lookupClass()).a(65297487532310L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final long f;
   private static final Object[] g = new Object[121];
   private static final String[] i = new String[121];

   @Override
   public void onEnable() {
      long var1 = a ^ 29045087220243L;

      try {
         long var4 = -4365563201693697257L;
         var4 = -4362066710196791937L;
         Boolean var10000 = (Boolean)this.ϟ.getValue();
         var4 = -4362769355340844772L;
         if (var10000) {
            C_CEA48F var7 = new C_CEA48F();
            long var10002 = -4365262438786670180L;
            this.Ɔ = var7;
         }
      } catch (class_151 var3) {
         long var10001 = -4362151635547797478L;
         throw a(var3);
      }
   }

   @Subscribe(
      priority = -10001,
      ignoreCancelled = true
   )
   private void ɡ(EventPacket$Send var1) {
      long var2 = a ^ 55601450081474L;
      long var10002 = -5934444986581408785L;
      class_2596 var10001 = var1.getPacket();
      var10002 = -5927176629921626210L;
      this.ɤ(var10001);
   }

   private void Ѷ(String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_1AAE58.a J
      // 003: ldc2_w 82383034653003
      // 006: lxor
      // 007: lstore 2
      // 008: aload 0
      // 009: astore 5
      // 00b: ldc2_w -1716537588259766216
      // 00e: lload 2
      // 00f: pop2
      // 010: pop2
      // 011: invokestatic org/rusherhack/client/impl/Ș.Ō ()I
      // 014: aload 1
      // 015: ldc2_w -1712670381688143540
      // 018: lload 2
      // 019: pop2
      // 01a: pop2
      // 01b: checkcast java/lang/String
      // 01e: invokestatic net/minecraft/class_2561.method_43470 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 021: astore 0
      // 022: istore 4
      // 024: aload 5
      // 026: ldc2_w -1714881592867622372
      // 029: lload 2
      // 02a: invokedynamic l (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_1AAE58.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02f: ldc2_w -1716289307180335577
      // 032: lload 2
      // 033: pop2
      // 034: pop2
      // 035: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 038: checkcast java/lang/Boolean
      // 03b: ldc2_w -1716991975327147452
      // 03e: lload 2
      // 03f: pop2
      // 040: pop2
      // 041: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 044: iload 4
      // 046: ifne 113
      // 049: ifeq 0be
      // 04c: goto 059
      // 04f: ldc2_w -1716198334444084414
      // 052: lload 2
      // 053: invokedynamic Å (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_1AAE58.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 058: athrow
      // 059: ldc2_w -1713722824503063498
      // 05c: lload 2
      // 05d: pop2
      // 05e: pop2
      // 05f: getstatic org/rusherhack/client/џ.π Lorg/rusherhack/client/џ;
      // 062: ldc2_w -1714395522656764299
      // 065: lload 2
      // 066: invokedynamic ñ (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_0954A2; bsm=org/rusherhack/client/impl/Module_1AAE58.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06b: aload 0
      // 06c: ldc2_w -1714700566865314287
      // 06f: lload 2
      // 070: pop2
      // 071: pop2
      // 072: invokestatic org/rusherhack/client/api/RusherHackAPI.colors ()Lorg/rusherhack/client/api/system/Colors;
      // 075: ldc2_w -1715756426934928145
      // 078: lload 2
      // 079: pop2
      // 07a: pop2
      // 07b: invokeinterface org/rusherhack/client/api/system/Colors.primaryColor ()Lorg/rusherhack/client/api/setting/ColorSetting; 1
      // 080: ldc2_w -1712962284713566503
      // 083: lload 2
      // 084: pop2
      // 085: pop2
      // 086: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getRealValue ()Ljava/awt/Color;
      // 089: ldc2_w -1713361608836719956
      // 08c: lload 2
      // 08d: pop2
      // 08e: pop2
      // 08f: invokevirtual java/awt/Color.getRGB ()I
      // 092: ldc2_w -1713680333142921691
      // 095: lload 2
      // 096: pop2
      // 097: pop2
      // 098: getstatic net/minecraft/class_2583.field_24360 Lnet/minecraft/class_2583;
      // 09b: getstatic org/rusherhack/client/impl/Module_1AAE58.f J
      // 09e: l2i
      // 09f: bipush 1
      // 0a0: dup
      // 0a1: pop2
      // 0a2: bipush 3
      // 0a3: bipush 3
      // 0a4: ixor
      // 0a5: bipush 1
      // 0a6: dup
      // 0a7: pop2
      // 0a8: ldc2_w -1716829146256493460
      // 0ab: lload 2
      // 0ac: invokedynamic ñ (Ljava/lang/Object;Ljava/lang/Object;ILjava/lang/Object;IZJJ)V bsm=org/rusherhack/client/impl/Module_1AAE58.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1: goto 0be
      // 0b4: ldc2_w -1716198334444084414
      // 0b7: lload 2
      // 0b8: invokedynamic Å (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_1AAE58.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bd: athrow
      // 0be: ldc2_w -1712814021851505019
      // 0c1: lload 2
      // 0c2: pop2
      // 0c3: pop2
      // 0c4: getstatic org/rusherhack/client/impl/ϓ.ƹ Lorg/rusherhack/client/impl/ϓ;
      // 0c7: ldc2_w -1713972296678544487
      // 0ca: lload 2
      // 0cb: invokedynamic ñ (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/ui/window/view/RichTextView; bsm=org/rusherhack/client/impl/Module_1AAE58.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d0: aload 0
      // 0d1: bipush -1
      // 0d2: bipush 1
      // 0d3: dup
      // 0d4: pop2
      // 0d5: ldc2_w -1714177245618733257
      // 0d8: lload 2
      // 0d9: pop2
      // 0da: pop2
      // 0db: checkcast net/minecraft/class_2561
      // 0de: invokevirtual org/rusherhack/client/api/ui/window/view/RichTextView.add (Lnet/minecraft/class_2561;I)V
      // 0e1: aload 5
      // 0e3: iload 4
      // 0e5: ifne 118
      // 0e8: ldc2_w -1715247064086441905
      // 0eb: lload 2
      // 0ec: invokedynamic l (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_1AAE58.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: ldc2_w -1716289307180335577
      // 0f4: lload 2
      // 0f5: pop2
      // 0f6: pop2
      // 0f7: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0fa: checkcast java/lang/Boolean
      // 0fd: ldc2_w -1716991975327147452
      // 100: lload 2
      // 101: pop2
      // 102: pop2
      // 103: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 106: goto 113
      // 109: ldc2_w -1716198334444084414
      // 10c: lload 2
      // 10d: invokedynamic Å (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_1AAE58.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 112: athrow
      // 113: ifeq 15b
      // 116: aload 5
      // 118: ldc2_w -1714982539562792252
      // 11b: lload 2
      // 11c: invokedynamic l (Ljava/lang/Object;JJ)Lorg/rusherhack/core/logging/Logger; bsm=org/rusherhack/client/impl/Module_1AAE58.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 121: iload 4
      // 123: ifne 14e
      // 126: ifnull 15b
      // 129: goto 136
      // 12c: ldc2_w -1716198334444084414
      // 12f: lload 2
      // 130: invokedynamic Å (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_1AAE58.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 135: athrow
      // 136: aload 5
      // 138: ldc2_w -1714982539562792252
      // 13b: lload 2
      // 13c: invokedynamic l (Ljava/lang/Object;JJ)Lorg/rusherhack/core/logging/Logger; bsm=org/rusherhack/client/impl/Module_1AAE58.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 141: goto 14e
      // 144: ldc2_w -1716198334444084414
      // 147: lload 2
      // 148: invokedynamic Å (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_1AAE58.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14d: athrow
      // 14e: aload 1
      // 14f: ldc2_w -1714634714125076804
      // 152: lload 2
      // 153: pop2
      // 154: pop2
      // 155: checkcast java/lang/String
      // 158: invokevirtual org/rusherhack/core/logging/Logger.info (Ljava/lang/String;)V
      // 15b: return
   }

   @Override
   public boolean isListening() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_1AAE58.a J
      // 03: ldc2_w 27687946308728
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -4824811369662070623
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_9EA2A6.ς ()I
      // 11: istore 3
      // 12: aload 0
      // 13: invokespecial org/rusherhack/client/api/feature/module/ToggleableModule.isListening ()Z
      // 16: iload 3
      // 17: ifeq 7e
      // 1a: ifeq 7a
      // 1d: goto 2d
      // 20: ldc2_w -4819549280221546895
      // 23: lload 1
      // 24: pop2
      // 25: pop2
      // 26: checkcast net/minecraft/class_151
      // 29: invokestatic org/rusherhack/client/impl/Module_1AAE58.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2c: athrow
      // 2d: ldc2_w -4823951333770505376
      // 30: lload 1
      // 31: pop2
      // 32: pop2
      // 33: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 36: ldc2_w -4824913613192371917
      // 39: lload 1
      // 3a: pop2
      // 3b: pop2
      // 3c: invokevirtual net/minecraft/class_310.method_1542 ()Z
      // 3f: iload 3
      // 40: ifeq 7e
      // 43: goto 53
      // 46: ldc2_w -4819549280221546895
      // 49: lload 1
      // 4a: pop2
      // 4b: pop2
      // 4c: checkcast net/minecraft/class_151
      // 4f: invokestatic org/rusherhack/client/impl/Module_1AAE58.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 52: athrow
      // 53: ifne 7a
      // 56: goto 66
      // 59: ldc2_w -4819549280221546895
      // 5c: lload 1
      // 5d: pop2
      // 5e: pop2
      // 5f: checkcast net/minecraft/class_151
      // 62: invokestatic org/rusherhack/client/impl/Module_1AAE58.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 65: athrow
      // 66: bipush 4
      // 67: bipush 5
      // 68: ixor
      // 69: dup
      // 6a: dup
      // 6b: pop2
      // 6c: ireturn
      // 6d: ldc2_w -4819549280221546895
      // 70: lload 1
      // 71: pop2
      // 72: pop2
      // 73: checkcast net/minecraft/class_151
      // 76: invokestatic org/rusherhack/client/impl/Module_1AAE58.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 79: athrow
      // 7a: bipush 0
      // 7b: bipush 1
      // 7c: dup
      // 7d: pop2
      // 7e: ireturn
   }

   @Subscribe(
      priority = -1000,
      ignoreCancelled = true
   )
   private void Ƈ(EventPacket$Receive var1) {
      long var2 = a ^ 119293095828531L;
      long var10000 = 3261071012236316906L;
      int var4 = Ș.ς();
      Module_1AAE58 var10 = this;

      try {
         BooleanSetting var12 = d<"l">(var10, 3263126491924461851L, var2);
         long var10001 = 3266980435945274207L;
         Boolean var13 = (Boolean)var12.getValue();
         var10001 = 3266273525881642812L;
         if (!var13) {
            return;
         }
      } catch (class_151 var6) {
         throw d<"Å">(var6, 3267062632049944122L, var2);
      }

      long var20 = 3266731873048470302L;
      class_2596 var8 = var1.getPacket();

      label31: {
         try {
            HashMap var14 = d<"l">(var10, 3262833182910847658L, var2);
            long var10002 = 3264150436037095927L;
            class_9145 var21 = var8.method_65080();
            var10002 = 3264960613551776342L;
            var15 = var14.containsKey(var21);
            if (var4 == 0) {
               break label31;
            }

            if (!var15) {
               return;
            }
         } catch (class_151 var5) {
            throw d<"Å">(var5, 3267062632049944122L, var2);
         }

         HashMap var16 = d<"l">(this, 3262833182910847658L, var2);
         long var28 = 3264150436037095927L;
         class_9145 var22 = var8.method_65080();
         var28 = 3262889378656987619L;
         BooleanSetting var17 = (BooleanSetting)var16.get(var22);
         var20 = 3266980435945274207L;
         Boolean var18 = (Boolean)var17.getValue();
         var20 = 3266273525881642812L;
         var15 = var18;
      }

      if (var15) {
         BooleanSetting var25 = d<"l">(this, 3264452179921233137L, var2);
         long var30 = 3266980435945274207L;
         Boolean var26 = (Boolean)var25.getValue();
         var30 = 3266273525881642812L;
         String var9 = d<"Å">(var8, var26, 3263616209074517310L, var2);
         d<"ñ">(this, var9, 3264377978296679279L, var2);
      }
   }

   public void ɤ(class_2596<?> param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_1AAE58.a J
      // 003: ldc2_w 69386640264274
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 9022073303717926177
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Ș.Ō ()I
      // 011: istore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 1
      // 018: ldc2_w 9016530121972720681
      // 01b: lload 2
      // 01c: invokedynamic l (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_1AAE58.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 021: ldc2_w 9022950866712881982
      // 024: lload 2
      // 025: pop2
      // 026: pop2
      // 027: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 02a: checkcast java/lang/Boolean
      // 02d: ldc2_w 9022241755493453661
      // 030: lload 2
      // 031: pop2
      // 032: pop2
      // 033: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 036: iload 4
      // 038: ifne 062
      // 03b: ifeq 077
      // 03e: goto 04b
      // 041: ldc2_w 9022859887605479003
      // 044: lload 2
      // 045: invokedynamic Å (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_1AAE58.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: athrow
      // 04b: aload 1
      // 04c: ldc2_w 9018026111332494838
      // 04f: lload 2
      // 050: invokedynamic ñ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_1AAE58.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055: goto 062
      // 058: ldc2_w 9022859887605479003
      // 05b: lload 2
      // 05c: invokedynamic Å (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_1AAE58.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061: athrow
      // 062: iload 4
      // 064: ifne 097
      // 067: ifne 078
      // 06a: goto 077
      // 06d: ldc2_w 9022859887605479003
      // 070: lload 2
      // 071: invokedynamic Å (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_1AAE58.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: athrow
      // 077: return
      // 078: aload 1
      // 079: ldc2_w 9019742489275542196
      // 07c: lload 2
      // 07d: invokedynamic l (Ljava/lang/Object;JJ)Ljava/util/HashMap; bsm=org/rusherhack/client/impl/Module_1AAE58.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: aload 0
      // 083: ldc2_w 9020082109036831126
      // 086: lload 2
      // 087: pop2
      // 088: pop2
      // 089: invokeinterface net/minecraft/class_2596.method_65080 ()Lnet/minecraft/class_9145; 1
      // 08e: ldc2_w 9020194405905560119
      // 091: lload 2
      // 092: pop2
      // 093: pop2
      // 094: invokevirtual java/util/HashMap.containsKey (Ljava/lang/Object;)Z
      // 097: iload 4
      // 099: ifne 0e4
      // 09c: ifne 0ad
      // 09f: goto 0ac
      // 0a2: ldc2_w 9022859887605479003
      // 0a5: lload 2
      // 0a6: invokedynamic Å (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_1AAE58.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: athrow
      // 0ac: return
      // 0ad: aload 1
      // 0ae: ldc2_w 9019742489275542196
      // 0b1: lload 2
      // 0b2: invokedynamic l (Ljava/lang/Object;JJ)Ljava/util/HashMap; bsm=org/rusherhack/client/impl/Module_1AAE58.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b7: aload 0
      // 0b8: ldc2_w 9020082109036831126
      // 0bb: lload 2
      // 0bc: pop2
      // 0bd: pop2
      // 0be: invokeinterface net/minecraft/class_2596.method_65080 ()Lnet/minecraft/class_9145; 1
      // 0c3: ldc2_w 9018827683083909506
      // 0c6: lload 2
      // 0c7: pop2
      // 0c8: pop2
      // 0c9: invokevirtual java/util/HashMap.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 0cc: checkcast org/rusherhack/core/setting/BooleanSetting
      // 0cf: ldc2_w 9022950866712881982
      // 0d2: lload 2
      // 0d3: pop2
      // 0d4: pop2
      // 0d5: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0d8: checkcast java/lang/Boolean
      // 0db: ldc2_w 9022241755493453661
      // 0de: lload 2
      // 0df: pop2
      // 0e0: pop2
      // 0e1: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0e4: ifeq 11c
      // 0e7: aload 0
      // 0e8: aload 1
      // 0e9: ldc2_w 9019859660750337168
      // 0ec: lload 2
      // 0ed: invokedynamic l (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_1AAE58.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2: ldc2_w 9022950866712881982
      // 0f5: lload 2
      // 0f6: pop2
      // 0f7: pop2
      // 0f8: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0fb: checkcast java/lang/Boolean
      // 0fe: ldc2_w 9022241755493453661
      // 101: lload 2
      // 102: pop2
      // 103: pop2
      // 104: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 107: ldc2_w 9019552005240497503
      // 10a: lload 2
      // 10b: invokedynamic Å (Ljava/lang/Object;ZJJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_1AAE58.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 110: astore 0
      // 111: aload 1
      // 112: aload 0
      // 113: ldc2_w 9019642554809412366
      // 116: lload 2
      // 117: invokedynamic ñ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_1AAE58.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11c: return
   }

   public Module_1AAE58() {
      long var1 = a ^ 112898143367387L;
      Module_1AAE58 var4 = this;
      long var10000 = -4486273063208031832L;
      int var15 = Module_9EA2A6.Ō();
      int var10004 = 10409;
      long var10005 = 2941389144257205060L ^ var1;
      String var71 = C_B3684F.ȭ("@~stuk\\pwxum");
      short var87 = 29558;
      long var10006 = 5929779317287340186L ^ var1;
      var10006 = -4493941276871483262L;
      super(var71, "Logs incoming and outgoing packets", ModuleCategory.PLAYER);
      short var116 = 16725;
      long var10007 = 1135020353884912314L ^ var1;
      var10007 = -4494199204042287438L;
      String var117 = C_B3684F.ȭ("Iumrpcz");
      int var134 = 2 ^ 3;
      int var10009 = 2 ^ 3;
      long var10008 = -4494160894836491680L;
      this.Ĩ = new BooleanSetting(var117, Boolean.valueOf((boolean)var134));
      short var88 = 14019;
      var10006 = 2161509362736434465L ^ var1;
      var10006 = -4490374575031005810L;
      String var89 = "yz[fugNbOf";
      int var120 = 3 >> 1;
      int var146 = 3 >> 1;
      var10007 = -4494160894836491680L;
      this.ɽ = new BooleanSetting(var89, Boolean.valueOf((boolean)var120));
      var10004 = (short)15112;
      var10005 = 3590565336117018848L ^ var1;
      var10005 = -4494199204042287438L;
      String var73 = C_B3684F.ȭ("Vv|z_jdoek");
      int var92 = 2 & 5;
      boolean var136 = true;
      var10006 = -4494160894836491680L;
      BooleanSetting var10002 = new BooleanSetting(var73, Boolean.valueOf((boolean)var92));
      Consumer var10003 = var1x -> {
         long var2 = a ^ 76126928981812L;
         Module_1AAE58 var5x = this;

         try {
            long var6x = -4737413852682154120L;
            if (var5x.isToggled()) {
               C_CEA48F var7x = new C_CEA48F();
               long var10002x = -4734365511933518661L;
               var5x.Ɔ = var7x;
            }
         } catch (class_151 var4x) {
            long var10001x = -4732762706608868035L;
            throw a(var4x);
         }
      };
      long var74 = -4493638270096664225L;
      this.ϟ = var10002.onChange(var10003);
      int var3 = var15;
      int var10014 = 6670;
      long var10015 = 2847788860105433573L ^ var1;
      var10015 = -4490374575031005810L;
      int var184 = 3 ^ 3;
      boolean var10017 = true;
      long var10016 = -4494160894836491680L;
      this.ɩ = new BooleanSetting("Clientbound", Boolean.valueOf((boolean)var184));
      var10014 = (short)11437;
      var10015 = 1094821290183530316L ^ var1;
      var10015 = -4494199204042287438L;
      String var177 = C_B3684F.ȭ("<enc:5095f89a>");
      int var187 = 2 & 5;
      var10017 = true;
      var10016 = -4494160894836491680L;
      this.ō = new BooleanSetting(var177, Boolean.valueOf((boolean)var187));
      var10014 = (short)3914;
      var10015 = 3796922869445047465L ^ var1;
      var10015 = -4490374575031005810L;
      String var179 = "Toggle All";
      int var190 = 3 & 4;
      var10017 = true;
      var10016 = -4494160894836491680L;
      this.ɘ = new BooleanSetting_FB1BDA(this, var179, Boolean.valueOf((boolean)var190));
      short var10013 = 26961;
      long var180 = 3962113508900262591L ^ var1;
      long var181 = -4494199204042287438L;
      String var175 = C_B3684F.ȭ("Dpwx|z0^|s");
      var10014 = 3 ^ 3;
      boolean var194 = true;
      var10015 = -4494160894836491680L;
      this.ŉ = new BooleanSetting_EAF702(this, var175, Boolean.valueOf((boolean)var10014));
      short var10011 = 20403;
      long var10012 = 8417103470759769177L ^ var1;
      var10012 = -4490374575031005810L;
      this.Ӈ = new StringSetting("iw[`Yz", "");
      short var10010 = 30587;
      long var167 = 4871375268584148114L ^ var1;
      long var168 = -4494199204042287438L;
      this.ԟ = new StringSetting(C_B3684F.ȭ("Czqmsw"), "");
      this.ɧ = new HashMap<>();
      this.ʉ = new HashMap<>();
      var10005 = -4493743381341281452L;
      this.Ɔ = null;
      long var50 = -4486604545663750054L;
      ÿ = this;
      boolean var51 = true;
      Setting[] var10001 = new Setting[3];
      boolean var52 = true;
      int var53 = 3 ^ 3;
      boolean var94 = true;
      var10005 = -4493005665176483815L;
      var10001[var53] = this.Ĩ;
      int var54 = 4 ^ 5;
      int var96 = 4 ^ 5;
      var10005 = -4493563261081625716L;
      var10001[var54] = this.ɽ;
      boolean var98 = true;
      var10005 = -4493999098161546785L;
      var10001[2] = this.ϟ;
      d<"ñ">(this, var10001, -4491252313935520162L, var1);
      var10000 = -4486394911370292783L;
      long var26 = -4493803876771998547L;
      Set var17 = C_21404A.ħ.entrySet();
      long var27 = -4491952978012581205L;
      Iterator var7;
      Iterator var18 = var7 = var17.iterator();

      while (true) {
         long var28 = -4491634140193044830L;
         if (var18.hasNext()) {
            long var31 = -4493185430860485924L;
            Entry var5;
            Entry var21 = var5 = (Entry)var7.next();
            long var32 = -4491304666031102254L;
            class_9145 var6 = (class_9145)var21.getKey();
            long var75 = -4492165635551662118L;
            class_2960 var55 = var6.comp_2231();
            long var76 = -4491804459332110173L;
            String var56 = var55.method_12832();
            var10004 = 4 ^ 5;
            int var122 = 4 ^ 5;
            var10005 = -4494160894836491680L;
            BooleanSetting_FE443B var10 = new BooleanSetting_FE443B(var4, var56, Boolean.valueOf((boolean)var10004), var5);

            try {
               BooleanSupplier var34 = () -> {
                  long var2 = a ^ 61369885759059L;
                  long var10001x = 7431035097901718310L;
                  String var6x = var10.getDisplayName();
                  var10001x = 7433426266195887439L;
                  var6x = var6x.toLowerCase();
                  long var10002x = 7436715199806559469L;
                  var10002x = 7437411979931644223L;
                  String var9x = (String)this.Ӈ.getValue();
                  var10002x = 7433426266195887439L;
                  String var10x = var9x.toLowerCase();
                  var10002x = 7433162846490814297L;
                  return var6x.contains(var10x);
               };
               long var46 = -4491487765416146276L;
               var10.setVisibility(var34);
               long var47 = -4490119961903040958L;
               long var78 = -4492688438019724720L;
               var4.ɧ.put(var6, var10);
               long var35 = -4494312532555590157L;
               BooleanSetting var22 = var4.ɩ;
               int var57 = 5 >> 2;
               var10001 = new Setting[5 >> 2];
               boolean var58 = true;
               int var59 = 2 & 5;
               boolean var101 = true;
               var10001[var59] = var10;
               d<"ñ">(var22, var10001, -4486094282214504950L, var1);
               var18 = var7;
               if (var3 == 0) {
                  continue;
               }
               break;
            } catch (class_151 var9) {
               long var33 = -4485872243113932078L;
               throw a(var9);
            }
         }

         var10000 = -4486289520848798846L;
         long var29 = -4493803876771998547L;
         Set var20 = C_21404A.Ћ.entrySet();
         long var30 = -4491952978012581205L;
         var18 = var20.iterator();
         break;
      }

      var7 = var18;

      while (true) {
         long var37 = -4491634140193044830L;
         if (!var18.hasNext()) {
            Runnable var25 = () -> {
               long var1x = a ^ 7405741271520L;
               long var10001x = 1773185160260930760L;
               var10001x = 1772895872616803426L;
               List var10000x = this.ɩ.getSubSettings();
               Function var5x = Setting::getDisplayName;
               long var10002x = 1771462428017469649L;
               Comparator var6x = Comparator.comparing(var5x);
               var10002x = 1771609757583513019L;
               var10000x.sort(var6x);
               var10001x = 1770794231927095707L;
               var10001x = 1772895872616803426L;
               var10000x = this.ō.getSubSettings();
               Function var9x = Setting::getDisplayName;
               var10002x = 1771462428017469649L;
               Comparator var10x = Comparator.comparing(var9x);
               var10002x = 1771609757583513019L;
               var10000x.sort(var10x);
            };
            long var44 = -4493511450359065557L;
            org.rusherhack.client.Ĩ.Մ(var25);
            var10006 = -4486477567176379803L;
            var10008 = -4494312532555590157L;
            var10008 = -4491754276405195362L;
            var4.Ӈ.setParent(var4.ɩ);
            var10006 = -4492824490781026628L;
            var10007 = -4494312532555590157L;
            var10007 = -4491754276405195362L;
            var4.ɘ.setParent(var4.ɩ);
            var10005 = -4485615880023101464L;
            var10006 = -4492199982593763168L;
            var10006 = -4491754276405195362L;
            var4.ԟ.setParent(var4.ō);
            long var83 = -4490277768151582364L;
            var10005 = -4492199982593763168L;
            var10005 = -4491754276405195362L;
            var4.ŉ.setParent(var4.ō);
            long var65 = -4486477567176379803L;
            int var66 = 3 >> 2;
            boolean var107 = true;
            long var84 = -4486029137767946402L;
            var4.Ӈ.setShouldSerialize((boolean)var66);
            long var85 = -4492824490781026628L;
            var10004 = 3 >> 2;
            boolean var128 = true;
            var10005 = -4485688070060064919L;
            var4.ɘ.setShouldSerialize((boolean)var10004);
            var10005 = -4485615880023101464L;
            int var110 = 3 >> 2;
            boolean var139 = true;
            var10006 = -4486029137767946402L;
            var4.ԟ.setShouldSerialize((boolean)var110);
            var10006 = -4490277768151582364L;
            int var131 = 3 & 4;
            boolean var149 = true;
            var10007 = -4485688070060064919L;
            var4.ŉ.setShouldSerialize((boolean)var131);
            long var157 = -4494312532555590157L;
            long var158 = -4494038870010333863L;
            List var150 = var4.ɩ.getSubSettings();
            var10009 = 3 ^ 3;
            boolean var169 = true;
            long var170 = -4492824490781026628L;
            long var171 = -4494299650911610013L;
            var150.add(var10009, var4.ɘ);
            var10008 = -4494312532555590157L;
            var10008 = -4494038870010333863L;
            List var141 = var4.ɩ.getSubSettings();
            int var153 = 5 >> 3;
            boolean var163 = true;
            long var172 = -4486477567176379803L;
            long var173 = -4494299650911610013L;
            var141.add(var153, var4.Ӈ);
            var10008 = -4492199982593763168L;
            var10008 = -4494038870010333863L;
            List var142 = var4.ō.getSubSettings();
            int var156 = 3 & 4;
            var163 = true;
            long var165 = -4490277768151582364L;
            long var166 = -4494299650911610013L;
            var142.add(var156, var4.ŉ);
            var10007 = -4492199982593763168L;
            var10007 = -4494038870010333863L;
            List var132 = var4.ō.getSubSettings();
            int var145 = 3 ^ 3;
            boolean var160 = true;
            long var161 = -4485615880023101464L;
            long var162 = -4494299650911610013L;
            var132.add(var145, var4.ԟ);
            boolean var67 = true;
            var10001 = new Setting[2];
            boolean var68 = true;
            int var69 = 3 ^ 3;
            boolean var111 = true;
            var10005 = -4494312532555590157L;
            var10001[var69] = var4.ɩ;
            int var70 = 2 ^ 3;
            int var113 = 2 ^ 3;
            var10005 = -4492199982593763168L;
            var10001[var70] = var4.ō;
            d<"ñ">(var4, var10001, -4491252313935520162L, var1);
            break;
         }

         long var38 = -4493185430860485924L;
         Entry var12;
         Entry var23 = var12 = (Entry)var7.next();
         long var39 = -4491304666031102254L;
         class_9145 var13 = (class_9145)var23.getKey();
         long var79 = -4492165635551662118L;
         class_2960 var60 = var13.comp_2231();
         long var80 = -4491804459332110173L;
         String var61 = var60.method_12832();
         var10004 = 3 >> 1;
         int var123 = 3 >> 1;
         var10005 = -4494160894836491680L;
         BooleanSetting_B9EC59 var11 = new BooleanSetting_B9EC59(var4, var61, Boolean.valueOf((boolean)var10004), var12);

         try {
            BooleanSupplier var41 = () -> {
               long var2 = a ^ 126030973172821L;
               long var10001x = 947464854048551200L;
               String var6x = var11.getDisplayName();
               var10001x = 949855455314014025L;
               var6x = var6x.toLowerCase();
               long var10002x = 950805078900925286L;
               var10002x = 950465703382620985L;
               String var9x = (String)this.ԟ.getValue();
               var10002x = 949855455314014025L;
               String var10x = var9x.toLowerCase();
               var10002x = 946217128152272223L;
               return var6x.contains(var10x);
            };
            long var48 = -4491487765416146276L;
            var11.setVisibility(var41);
            long var49 = -4492963277538290115L;
            long var82 = -4492688438019724720L;
            var4.ʉ.put(var13, var11);
            long var42 = -4492199982593763168L;
            BooleanSetting var24 = var4.ō;
            int var62 = 3 >> 1;
            var10001 = new Setting[3 >> 1];
            boolean var63 = true;
            int var64 = 5 >> 3;
            boolean var103 = true;
            var10001[var64] = var11;
            d<"ñ">(var24, var10001, -4486094282214504950L, var1);
            if (var3 != 0) {
               break;
            }

            var18 = var7;
         } catch (class_151 var8) {
            long var40 = -4485872243113932078L;
            throw a(var8);
         }
      }
   }

   static {
      b();
      long var5 = a ^ 76807081148133L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var5 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)((int)(var5 << var8 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var14 = new String[11];
      int var12 = 0;
      String var11 = "òó\u0084\u001f?°#Ç\u001c\u0098zR©\u008bé\u007f\u0017Y¯_\u00138\u009aÖ\u0097wÜd\u000bêTU\u0010ýnp\u009a®Ã\u009aÉ\u007fp)\u008b\u0093Ë¥\u0016\u0010¹«\"WPk^ÚædÝ¿T\u0083\u008b\u0092 äú\u001a|\u0095\u001bÕ\u0018 s[ÀÎÇú\u0097¸Õ\f\u008b\u0089\u001eÂÊ&÷yeLÙ0!\u0010Ééyñ5\f¾W¹Xq°Ùæß¼\u0018\u0095ü++kg:\u0016\u0000\u001a|Õ°V¸\u00004\u0007Y·VênÖ tp\u0096w£|\u001f)>\u0017TÆ¤^É\u0085¸ã¿\u0010\u001azÓ6ÒîC¯\u0002\u0082Ö\u0097@>\u0002\u0005Y /\u0093\u008eK#§\u008b´k°Ò+89¦=õ\u009f@)$\u0083]\u001e¸8ÿ\u001e\u001f\u009cSæ+*1\u0012\u0016\u001añº\u009fr\u000f\u0085µ\u0087\t¡âGþ\u0014¥ßìÊøOx {\u008b\u0006Ëg\u000fs÷Z~½k\u0085\"ZR\rþ¾E\u001eag4ªÍ\u0084\tíU»\u0089";
      int var13 = "òó\u0084\u001f?°#Ç\u001c\u0098zR©\u008bé\u007f\u0017Y¯_\u00138\u009aÖ\u0097wÜd\u000bêTU\u0010ýnp\u009a®Ã\u009aÉ\u007fp)\u008b\u0093Ë¥\u0016\u0010¹«\"WPk^ÚædÝ¿T\u0083\u008b\u0092 äú\u001a|\u0095\u001bÕ\u0018 s[ÀÎÇú\u0097¸Õ\f\u008b\u0089\u001eÂÊ&÷yeLÙ0!\u0010Ééyñ5\f¾W¹Xq°Ùæß¼\u0018\u0095ü++kg:\u0016\u0000\u001a|Õ°V¸\u00004\u0007Y·VênÖ tp\u0096w£|\u001f)>\u0017TÆ¤^É\u0085¸ã¿\u0010\u001azÓ6ÒîC¯\u0002\u0082Ö\u0097@>\u0002\u0005Y /\u0093\u008eK#§\u008b´k°Ò+89¦=õ\u009f@)$\u0083]\u001e¸8ÿ\u001e\u001f\u009cSæ+*1\u0012\u0016\u001añº\u009fr\u000f\u0085µ\u0087\t¡âGþ\u0014¥ßìÊøOx {\u008b\u0006Ëg\u000fs÷Z~½k\u0085\"ZR\rþ¾E\u001eag4ªÍ\u0084\tíU»\u0089"
         .length();
      char var10 = ' ';
      int var17 = -1;

      label37:
      while (true) {
         String var18 = var11.substring(++var17, var17 + var10);
         byte var10001 = -1;

         while (true) {
            byte[] var15 = var7.doFinal(var18.getBytes("ISO-8859-1"));
            String var26 = a(var15).intern();
            switch (var10001) {
               case 0:
                  var14[var12++] = var26;
                  if ((var17 += var10) >= var13) {
                     b = var14;
                     c = new String[11];
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var5 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var5 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = 7797332538091028261L;
                     byte[] var4 = var0.doFinal(
                        new byte[]{
                           (byte)((int)(var2 >>> 56)),
                           (byte)((int)(var2 >>> 48)),
                           (byte)((int)(var2 >>> 40)),
                           (byte)((int)(var2 >>> 32)),
                           (byte)((int)(var2 >>> 24)),
                           (byte)((int)(var2 >>> 16)),
                           (byte)((int)(var2 >>> 8)),
                           (byte)((int)var2)
                        }
                     );
                     long var30 = ((long)var4[0] & 255L) << 56
                        | ((long)var4[1] & 255L) << 48
                        | ((long)var4[2] & 255L) << 40
                        | ((long)var4[3] & 255L) << 32
                        | ((long)var4[4] & 255L) << 24
                        | ((long)var4[5] & 255L) << 16
                        | ((long)var4[6] & 255L) << 8
                        | (long)var4[7] & 255L;
                     var10001 = -1;
                     f = var30;
                     return;
                  }

                  var10 = var11.charAt(var17);
                  break;
               default:
                  var14[var12++] = var26;
                  if ((var17 += var10) < var13) {
                     var10 = var11.charAt(var17);
                     continue label37;
                  }

                  var11 = "\u009cI ÚþÓ\u0099\u0003H*y\u0096&ñhö\u009e, ¬LYÊèp\u0080(ÙzþóW\u0018ÊN\u0096\u0017ÀmÜ\u0087&\u00863S¶\u000eZGZæ\r#\u008e¨H]";
                  var13 = "\u009cI ÚþÓ\u0099\u0003H*y\u0096&ñhö\u009e, ¬LYÊèp\u0080(ÙzþóW\u0018ÊN\u0096\u0017ÀmÜ\u0087&\u00863S¶\u000eZGZæ\r#\u008e¨H]"
                     .length();
                  var10 = ' ';
                  var17 = -1;
            }

            var18 = var11.substring(++var17, var17 + var10);
            var10001 = 0;
         }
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

   private static String c(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 31320;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_1AAE58", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_1AAE58" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int C(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (i[var4] != null) {
         return var4;
      } else {
         Object var5 = g[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 32;
               case 1 -> 46;
               case 2 -> 41;
               case 3 -> 2;
               case 4 -> 52;
               case 5 -> 9;
               case 6 -> 10;
               case 7 -> 16;
               case 8 -> 18;
               case 9 -> 24;
               case 10 -> 62;
               case 11 -> 11;
               case 12 -> 60;
               case 13 -> 20;
               case 14 -> 54;
               case 15 -> 57;
               case 16 -> 30;
               case 17 -> 5;
               case 18 -> 15;
               case 19 -> 22;
               case 20 -> 51;
               case 21 -> 45;
               case 22 -> 13;
               case 23 -> 21;
               case 24 -> 33;
               case 25 -> 50;
               case 26 -> 49;
               case 27 -> 42;
               case 28 -> 31;
               case 29 -> 6;
               case 30 -> 27;
               case 31 -> 61;
               case 32 -> 40;
               case 33 -> 25;
               case 34 -> 23;
               case 35 -> 39;
               case 36 -> 35;
               case 37 -> 36;
               case 38 -> 12;
               case 39 -> 0;
               case 40 -> 59;
               case 41 -> 4;
               case 42 -> 8;
               case 43 -> 7;
               case 44 -> 47;
               case 45 -> 3;
               case 46 -> 48;
               case 47 -> 56;
               case 48 -> 29;
               case 49 -> 19;
               case 50 -> 53;
               case 51 -> 63;
               case 52 -> 26;
               case 53 -> 43;
               case 54 -> 55;
               case 55 -> 34;
               case 56 -> 17;
               case 57 -> 58;
               case 58 -> 37;
               case 59 -> 14;
               case 60 -> 38;
               case 61 -> 44;
               case 62 -> 28;
               default -> 1;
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
      g[0] = "\f\u0011*fy#\u0010\u000b(:c7\u0000\bc+g?\u0006\r9fj&\nM(>n8\u0017\u0010c&n\"\u0014\f?#%\u0013\u0015\u0006#<[7\u0000\b(<";
      g[1] = "\u001a\"1_\u007f\u0014\u001a\"&\u0003s\u001b\u0000i&\u001ds\u000e\u0007\u0018wD+K";
      g[2] = "2\"nc9\u0013.8l?#\u0007>;'.'\u000f8>}c\"\u000b-<'ӯ";
      g[3] = void.class;
      i[3] = "java/lang/Void";
      g[4] = "\u0002&=E3e\u001e<?\u0019)q\u000e?t\b-y\b:.E(}\u001d8tљ";
      g[5] = boolean.class;
      i[5] = "java/lang/Boolean";
      g[6] = "\u0017\u001a@\u001f=2\u001c\u0015QP@*\u000f\u0012X\u0019";
      g[7] = "/!: yg/!-|uh5j-bu}2\u001b\u007f;%";
      g[8] = "\u0010>a\u001f`1\f$cCz%\u001c'(R}6\u001abuTf0\u0016\"a\u001fA!\u000b8o_u";
      g[9] = "%TBZ\u0014/.[S\u0015u!%PWO";
      g[10] = "XlOkF\u001dDvM7\\\tTu\u0006&[\u001aR0[ @\u001c^pOkv\u0007XrM$Z;Rj\\,Z\u000f";
      g[11] = "9Mb7g\u0012'Exx\u0001\u0006 DY79";
      g[12] = "\u001do}r%6\u001doj.)9\u0007$j0),\u0000U0m|j";
      g[13] = "m\\n\"$xfS\u007fmH{hQ}\"d";
      g[14] = "&dh:1w:~jf+c*}!w/k,x{:*o9z!Ȍ";
      g[15] = int.class;
      i[15] = "java/lang/Integer";
      g[16] = "(8\b#\u0010_60\u0012lrC1-";
      g[17] = "\t\u0012+\u0014\u001fp\u0017\u001a1[rj\u000e\u0003<\u0007Pq\f\u0001";
      g[18] = "[o\u0017Xh<Eg\r\u0017 <_m\u0015P)'\u001fH\u0014W%=Xa\u000f";
      g[19] = ":\u0004*g]v&\u001e(;Gb6\u001dc*Cj0\u00189gFn%\u001acΚ";
      g[20] = "rC\u0013xa\tnY\u0011${\u001d~ZZ5\u007f\u0015x_\u0000xr\ft\u001f\u0001?=\u000bt_\u00109dRkX\u0011!=.tR\u001c\u0002v\u0004ig\u001d3d";
      g[21] = "\u001d\u001bDMU*\u0001\u0001F\u0011O>\u0011\u0002\r\u0000K6\u0017\u0007WMѸ";
      g[22] = "67GwNt*-E+T`:.\u000e:Ph<+TwUl))\u000e˲";
      g[23] = "W!\u0012\u000e+jJ4J,jgR2";
      g[24] = "\f ?\u0012Lf\u0010:=NVr\u00009v_Rz\u0006<,\u0012_c\n|+EMg\u0006?v\u007fQ\u007f\f +";
      g[25] = "\u000e4yS\u007fD\u0012.{\u000feP\u0002-0\u001eaX\u0004(jSlA\bhm\u0018yE\b(ySN^\r)l.hE\u0015/p\u001a";
      g[26] = "O\r@a)]S\u0017B=3IC\u0014\t,4ZEQK <OI\u0011@a\u0017GG\u0018B=";
      g[27] = "x'\f\u0017>\u0019d=\u000eK$\rt>EZ \u0005r;\u001f\u0017-\u001c~{9L?\u0004r'#X/\u0007V\u0005\"";
      g[28] = "3\u000b-9'93\u000b:e+6)@:{+#.1k\"|a";
      g[29] = "0a)O\u001a\u00030a>\u0013\u0016\f**>\r\u0016\u0019-[hSBZ";
      g[30] = "d5YlPGd5N0\\H~~N.\\]y\u000f\u001fw\u0005\u001d";
      g[31] = "\u0003?\u007f\u0014('\u001f%}H23\u000f&6Y5 \tck_.&\u0005#\u007f\u0014\t&\u001e$v]\t7\u00189qT=";
      g[32] = "\t\u0016}(\u001cO\u0002\u0019lgqK\u0002\u0005X,CV\u0006\u0019h,";
      g[33] = "\u001fsG0[q\u0003iElAe\u0013j\u000e}Em\u0015oT0Ht\u0019/F{Hp\u0005sE0Dk\u0014tL{\u0007P\u001ffGrLe\u0012mESF`\u0005mE";
      g[34] = "9s\u0001~2u\u0010J\u001dd0)\n^\rg{8\rM\u000b\"&>\u0016K\u0007b2u1Z\u001ax<5\u0005\u0004";
      g[35] = "[\u0016\u0003i%6E\u001e\u0019&B7T\u0005\u0014|d1";
      g[36] = "tIh-1%jArby%pKj%p>0jq#s5\u007fFM9o rA{>";
      g[37] = "uH7\u001e\r\u0013iR5B\u0017\u0007yQ~S\u0013\u000f\u007fT$\u001e\u001e\u0016s\u00146U\u001e\u0012oH5\u001e\u0012\t~O<UQ+u^%\\\u001a";
      g[38] = "ij6u\u0011l@S*o\u00130ZG:lX!]T<)\u0005'FR0i\u0011laC-s\u001f,U\u001d";
      g[39] = "}o\u0007\u0017W\u001bcg\u001dX4\u000fg*4\u0018\r\u001cn";
      g[40] = "\"\ns\u0015-g<\u0002iZPw<";
      g[41] = "K\u00048Z'{U\f\"\u0015o{O\u0006:Rf`\u000f&!Uz{L\u0000<";
      g[42] = "=dQjyY=dF6uV'/F(uC ^\u0017}\"\u0000";
      g[43] = "'~8PNe;d:\fTq+gq\u001dPy-b+PĔ";
      g[44] = "\u001d[_'D@\u0016TNh8Y\u0019TH$\u0006I";
      g[45] = "eo(\\M\ryu*\u0000W\u0019iva\u0011S\u0011os;\\^\bc3)\u0017^\f\u007fo*\\R\u0017nh#\u0017\u00115ey:\u001eZ;ki*\u0015P\ns";
      g[46] = "\u001dV:c\u0002\f\u0001L8?\u0018\u0018\u0011Os.\u001c\u0010\u0017J)c\u0019\u0014\u0002Hs?\u0015\u0017\u0016A/cȝ";
      g[47] = "9_j]1Q%Eh\u0001+E5F#\u0010,V3\u0003n\u001c.I7Ci]&\\5H}\u0007*K8^#0,I;Lc\u0017\u0006\\5H}\u0007*K8";
      g[48] = "\u001b(\u0014P\nd\u001b(\u0003\f\u0006k\u0001c\u0003\u0012\u0006~\u0006\u0012SOW";
      g[49] = "s{\u0006:yLoa\u0004fcX\u007fbOwgPyg\u0015:jIu'&xd[}e\u0012";
      g[50] = "d`p [J=;'$%Գ]fu C\u001e2q78L";
      g[51] = "*l\r\u0012+Cj<UQY]x{h\t>[qkh\u0004#G|cR\u001b4&)<RY$LxxUSY\u0019~9H\u001b<Y.a\u000bi";
      g[52] = "4d!O%P#&9@\u001fD<!\u0006IxB51\u0006De^89<[r?mf<\u0019bU<\";\u0013\u001fZh!;\u0013pM*94)";
      g[53] = "@!o~9?\u001c|<\u007fUf\u0011+\tr?T\u0010;.n3`\u0006G+a+cGx?a+c}}m662\u001e744l\u000f";
      g[54] = "cIG!y<:\u0012\u0010%\u0007;Z\u0017B,f3?H\u0000-;Rg\u0013\n<f78Q\u000ba\u0007";
      g[55] = "`\u0007DEtP<Z\u0017D\u0018\u000f0\u001d']|\u001d0aGHc\u001cl\u001bDX!\u0004]";
      g[56] = "\u00198vuA\u0004\u001f\"4#>Ѹ#x1$BB^5pt\u0002";
      g[57] = "W5\u0019df$Q/[2\u0019Ŵmu^5eb\u00108\u001fe%";
      g[58] = "\u0006fi\u000eq'\\'k|{ CDe\u0017w C\u001c5CkqE!3\u0018~u?";
      g[59] = "*?&\u0005nTp#~\u0010\u0011Ĩ\u001b$%M`\u0005%|{\u0007al";
      g[60] = "7w)[93n,~_Gª\u000e-v\u001b;#`t-L?";
      g[61] = "oR\u0010\u0013QCeS\u0001\u000f/H9\u0004\n\u0012FD\u0000\n\n\u0002B\"bX\u000fORH3\u001c\bE/";
      g[62] = "S\npfIH\nQ'b7өj\fufQ\u001c\u0005\u001b7~^";
      g[63] = "\u0019A`c\u0012T\u0007D:j/ĖwO*jR[\f@i9N6\u001eJa+F\bF\u0014+*/ROJ;3KKNKoZFQG\\8d\u001e\u000f\r]Qf\u0014WGP;7PPM-ke\u0016UJN!<\u0014\u000fw";
      g[64] = "]i]6g5\u001d9\u0005u\u00157\u0004I\u0003$s?\u000f\u0002\u00182ok\u001b{\u0003#|/b=\bsn\"\u0007}X+-P";
      g[65] = "\u007f2\u0003IdR&iTM\u001aƲF0\u000e\baE<aOLy";
      g[66] = "NhMw5\nM(Bh\u000bԴ3+Qz7\u0005\f8Y4jx\ti\u0011f6\u001bC0\u0013<\u000b";
      g[67] = "7x}{EXn#*\u007f;Ƀ\u000e$*9@Dkdza\u0003";
      g[68] = "%i$S,79}nT\u001cS\u001fE\u000e$F\u000b%i$S,79}nT";
      g[69] = "l.6?,05ua;RΉUra}),021%j";
      g[70] = ".$>r/gcen2\u0016wxc*\u007fMwb\u001f+6-jz&=~r}\u001e";
      g[71] = "iQ&*U oKd|*եS\u0018ej\u0016%n\u001e>\u007f\u0012_o\u001a;%W5>^</*c/Ya%@gcL'\u0015";
      g[72] = "\u0000B~^\u0000 \u0006FrSzɨ\u007f\u001ch\u0016A}\u0015\u0018$\u0003\u0007MC\\lUJ'G\u0010y\u0013z";
      g[73] = "X\u0018KX\u0015J\r\u0011\u001f\u0006(Z^D.\bO\u0003CA\u0010P\u0011IB(\u0010\u001dSO\u0003R\u0013\r\u0011W2\u0012\u0011XK\u000eQXHZ\u00113";
      g[74] = "\u001b0\u0010*J\u0017GmC+&HK*v&L|K*Q:@H]VGkC\u001e\u001b/\u0012b\u0017@&";
      g[75] = "_t;s#XUu*o]G\u0007!8r\u001aWny~~mD\u0004(:yg9_t;s#XUu*o]";
      g[76] = "\u0000\u0002C|\u0006)\u0007\u0017B/}h\u001a\nJz\u0007a+\fKt\u0007\u0010\u0000\u000bV/\r`]\u0015\u0013,}";
      g[77] = "\bl\r\u0004ZoE-]Dc}U+cF\u001fiDf\u0019E\u000f+\\W]\u0004\u0018n\t-^\u0014Zv8";
      g[78] = "|*\u0016CV^%qAG(ɑEvA\u0001SB 6\u0011Y\u0010";
      g[79] = "C\\~\u0000\u00128G\u0010kF\".\u0018daDO(4I}V\"n\u0003X=\u000bHjOM{;";
      g[80] = "\u0001\u00075<7\u0000LFe|\u000e\u0016VZ')o\u001bJ\u007f61\u000eCMG'qt@]\u0005?@2FP\f&*c\u0002W\u0006[";
      g[81] = "X\u0013j`Cs\u0001H=d=ɱaIic\u0001g\\O2v\u0005\u001d[Oo\u007f\u0000~\u0011\u0016m%=";
      g[82] = "\n\f[u<;\u0013\rZ!U1\u000fYXs\u0002eR\u000f\u0002'U;VSVv1\"WR\u0002";
      g[83] = "u;(?\u007f3 p01\u0019Ξ\u001bok-r0~: 5|";
      g[84] = "w5\u0017v\f=.n@rrȃNi@4\t!+)\u0010lJ";
      g[85] = "3Wbe\u001a.4\u0006chy62Q\u0001w\u0002o#PzxA<?=hrI.7\u00030,\u0003/^\u0007>,\u001ab=Mg.@_";
      g[86] = "viQ~\u0002J;(\u0001>;O;.?<GL:cE?W\u000e\"R\u0001~@Kw(\u0002n\u0002SFlCyG\u0006<oS;_7";
      g[87] = "0pn\u000f\u0002_5vh\u0001|Ǻ\\d;\b\fL-cj\t\u0001/";
      g[88] = "mfM\u0016\u0000\u00184=\u001a\u0012~ЈT9\r\u0012EF>=A\u0007\u0003vn:H\tC\u0015$cJS~";
      g[89] = "Y}flI<\f6~b/ԇ7)s6\u0016dU7vl\u001fY";
      g[90] = "\u0000dnYYhY?9]'ʇ97iK[?Dz(\u001b\u001b";
      g[91] = "\u0006z{\r\u0011\u0018_!,\toŖ?&,O\u0014\u0004Zf|\u0017W";
      g[92] = "oL\ru\\}>\rIm%fh\u0013W\u000e\u0019{vF\u0000d\u001d7c\u000004\u001a>m@S~C<7}";
      g[93] = "6o\"i\u0013\u00102\u007fryq\u001c0w$o\nw7z/z\nN0o.)q";
      g[94] = "\u0005)Di!\u0006[-I!F\t\u000f<Q\u0019x\u0013\u00190\u001cc{\u0003[(-";
      g[95] = "IN\u00198vBO\u0015\f<\f\u001a\u001d\r\u0006c`(NL^44\u007f@\u000f\u0001jf\u0002\u0014\u0013Y;\f";
      g[96] = "&jA\u000b_$))\u0012\u00172:)m\u0011\u0011^\bx*MI\n_xm\tM\u00025|!\u001c\u000b2<>*K\u0018U>-u\u0013v";
      g[97] = "\b2\u001e-\u0019\u0011HbFnk\u000fZ%~7\u0010\u0015]8D7\u0017\u00057!N3\u0004\u0012U9Z1\u0001t\b2\u001e-\u0019\u0011HbFnk";
      g[98] = "V_\u0007h\u00114\u001fX\u0007n $CKXv\\3T\u007fTq\\?HKB\rY0PH\u00032M0PH97\u001fgM\u0019Z}Fe\u0017$";
      g[99] = "W<iT_,P&9\u0006:\"@!G[KM\u0013!\u007fJ\u000b7\u00101=R:";
      g[100] = "@\r4N\u001a\u0017\u001d\u0013qMj\bM\u0011\u0017\u001f\u0003\u0003~\u0004)\u000f\u0007gO\u000e(\u001fZ\\\u0018\t+\bj";
      g[101] = "%F\"?\u001e7y\u001bq>r|u\\G'\bj~\\\u001fs\u0014:iL//Iih %qKd%Co(I>\u0018";
      g[102] = "p\u0003R\u0005\u001fZu\u0005T\u000baƛ\u001c\u0016\u0014^\u0005Tl\u0013\u0012X\u000b";
      g[103] = "D\f\rA\f\u0007\u001a\b\u0000\tk\u000eJ\u0012\"\\\u001b\u0012#U_P[\u0013I\u0004\u001bWQn";
      g[104] = "r\u001cxN~5dT'Y\u001amuI9Wfks$$[s|nMz_~4\t";
      g[105] = "v!:>U|es89+ck2ccGQ?s?>+:=/3yAky(9\u0004";
      g[106] = "03lf%\u0006&;}<K\f!!o8'>ug?dqip!wd{\u0003tmb\"K";
      g[107] = "Ql\u0015M(%\u000bpMXWϗ`w\u0016\u0005&t^/HO'\u001d";
      g[108] = "\rBH'\u00023T\u0019\u001f#|Ę4\u001e\u001fe\u0007/Q^O=D";
      g[109] = "#Uj8!R\u007f\b99M\rsO\u001b(6\u001azZ&\u000f$\u0007s3k55Y.Yoy \u001f\u001e";
      g[110] = "Q/e0z_\u0006(f'J\u000bS0Z\u0012\u0000dW+0,#Z\u000fuz-J";
      g[111] = "\u0016tp\u0005EABh(T/WAoo<\u0015\u0006\u001d3\u0017\u0017A_\u001fdx\u0001INE\n";
      g[112] = "SV\u0016\u001d'Q\n\rA\u0019Yžj\nA_\"M\u000fJ\u0011\u0007a";
      g[113] = "e!\u001e\fpW<zI\b\u000eX'\u0006C\u000brT:#D\u001f\u000e\u0005g#\u0012\rdT#$\u0018p";
      g[114] = "^W\u007f\r\u001a\b\u0007\f(\tdȉg\u0004x\u001f\u0018_\u001aI9OX";
      g[115] = "jXW\u0014W3n\u0014BRg21BSF\u0006?-$JK\u001ed(\u001c\u0012\u001f\u000e;V\u0018\u0014NW$<IPI]Y";
      g[116] = "\u0015YB70}\nL\u001cyBe\bo\u0019'-`\u001e_~tyeCN\u0014%=bI3";
      g[117] = "\u0007X6: x\u0011\n92Y)\u000b\u000206##\n\bH4(>\u0003\u0003*32)\u0013g#`''\u0015]52(/l";
      g[118] = "\u000b`fLqV\ta~I\u0018\u0011t&kT#\r\u001e\"'Ae=Hfo\u0017(WL*zQ\u0018";
      g[119] = "aYyT\u001f\foZ!\u0015/V{9n\u0001\u0016\tnC}S\u0014\u000e";
      g[120] = "\u0015\u0015:/k\u0006@\u001cnqV\u0004\u0018_#\u0016=@\u0001@&,+\u0012\u000eH_,iF\u001c\u0018<f0DF%";
   }

   private static Class D(long var0, long var2) {
      Class var5 = null;
      int var4 = C(var0, var2);
      Object var6 = g[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4]);
            g[var4] = var5;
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = D(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = D(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = o(var12, var10, var11);
            if (var13 != null) {
               g[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = p(var14[var15], var10, var11);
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
               var12 = D(693429840404553L, 0L);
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = i[var4];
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
               g[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = D(693429840404553L, 0L);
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
               var23 = D(693429840404553L, 0L);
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
         if (var8 != 'l' && var8 != 163 && var8 != 'X' && var8 != 205) {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 241) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 197) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'l') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 163) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'X') {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_1AAE58" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
