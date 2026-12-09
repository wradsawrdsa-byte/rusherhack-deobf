package org.rusherhack.client.impl;

import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.function.BooleanSupplier;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_2338;
import net.minecraft.class_638;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.client.IMixinMultiPlayerGameMode;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.IRenderer3D;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.impl.events.game.C_D027E0;
import org.rusherhack.client.impl.render.C_1DE792;
import org.rusherhack.client.impl.render.ԡ;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.core.utils.Version;
import org.rusherhack.local.LocalAccess;

public final class Module_8E1CE6 extends ToggleableModule {
   private final BooleanSetting Ӌ;
   private final ColorSetting ɗ;
   private float М;
   private final EnumSetting<Enum_F4E89D> ɀ;
   private final BooleanSetting Ϲ;
   private final BooleanSetting f;
   private final BooleanSetting Η;
   private final BooleanSetting þ;
   private final WeakHashMap<class_2338, Float> Ҥ;
   private final NumberSetting<Float> վ;
   private final ColorSetting ɛ;
   private static final long a = C_D10D50.a(-6409363394972335502L, -5386740049934556700L, MethodHandles.lookup().lookupClass()).a(195200598332180L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final long[] g;
   private static final Integer[] i;
   private static final Map j;
   private static final Object[] k = new Object[149];
   private static final String[] l = new String[149];

   @Subscribe
   private void ñ(EventUpdate var1) {
      long var2 = a ^ 117777358819987L;
      long var10001 = 7743101999254215309L;
      var10001 = 7728853303908314189L;
      Set var10000 = this.Ҥ.entrySet();
      Predicate var5 = var0 -> {
         long var1x = a ^ 132213278947940L;
         long var10000x = 4877959164898215963L;
         long var10001x = 4866108806001851821L;
         class_638 var3 = Globals.mc.field_1687;
         long var10002x = 4866634014280056049L;
         class_2338 var4x = (class_2338)var0.getKey();
         var10002x = 4879566965566140204L;
         return var3.method_22347(var4x);
      };
      long var10002 = 7745074501142601931L;
      var10000.removeIf(var5);
   }

   public static void ʓ(
      class_2338 param0, int param1, int param2, double param3, boolean param5, boolean param6, boolean param7, Enum_F4E89D param8, IRenderer3D param9
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_8E1CE6.a J
      // 003: ldc2_w 124958592523690
      // 006: lxor
      // 007: lstore 10
      // 009: ldc2_w 2628627887790271045
      // 00c: lload 10
      // 00e: pop2
      // 00f: pop2
      // 010: invokestatic org/rusherhack/client/impl/Ͱ.Շ ()Ljava/lang/String;
      // 013: astore 12
      // 015: aload 0
      // 016: iload 1
      // 017: istore 0
      // 018: astore 1
      // 019: ldc2_w 2628922863982736116
      // 01c: lload 10
      // 01e: pop2
      // 01f: pop2
      // 020: getstatic org/rusherhack/client/impl/Ɛ.ǵ Lorg/rusherhack/client/impl/Ɛ;
      // 023: ldc2_w 2627934317761159391
      // 026: lload 10
      // 028: pop2
      // 029: pop2
      // 02a: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 02d: aload 12
      // 02f: ifnull 0c5
      // 032: ifeq 0b8
      // 035: goto 043
      // 038: ldc2_w 2613296620089074393
      // 03b: lload 10
      // 03d: invokedynamic I (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_8E1CE6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 042: athrow
      // 043: ldc2_w 2628922863982736116
      // 046: lload 10
      // 048: pop2
      // 049: pop2
      // 04a: getstatic org/rusherhack/client/impl/Ɛ.ǵ Lorg/rusherhack/client/impl/Ɛ;
      // 04d: ldc2_w 2628706222566918541
      // 050: lload 10
      // 052: pop2
      // 053: pop2
      // 054: getfield org/rusherhack/client/impl/Ɛ.Ȯ Lorg/rusherhack/core/setting/EnumSetting;
      // 057: ldc2_w 2615006018014495410
      // 05a: lload 10
      // 05c: pop2
      // 05d: pop2
      // 05e: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 061: ldc2_w 2628407185046966537
      // 064: lload 10
      // 066: pop2
      // 067: pop2
      // 068: getstatic org/rusherhack/client/impl/ǌ.NORMAL Lorg/rusherhack/client/impl/ǌ;
      // 06b: if_acmpne 0b8
      // 06e: goto 07c
      // 071: ldc2_w 2613296620089074393
      // 074: lload 10
      // 076: invokedynamic I (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_8E1CE6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07b: athrow
      // 07c: dconst_1
      // 07d: dload 3
      // 07e: fconst_1
      // 07f: ldc2_w 2628922863982736116
      // 082: lload 10
      // 084: pop2
      // 085: pop2
      // 086: getstatic org/rusherhack/client/impl/Ɛ.ǵ Lorg/rusherhack/client/impl/Ɛ;
      // 089: ldc2_w 2614404248299402546
      // 08c: lload 10
      // 08e: pop2
      // 08f: pop2
      // 090: getfield org/rusherhack/client/impl/Ɛ.Ԧ Lorg/rusherhack/core/setting/NumberSetting;
      // 093: ldc2_w 2615006018014495410
      // 096: lload 10
      // 098: pop2
      // 099: pop2
      // 09a: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 09d: checkcast java/lang/Float
      // 0a0: ldc2_w 2613170915817918171
      // 0a3: lload 10
      // 0a5: pop2
      // 0a6: pop2
      // 0a7: invokevirtual java/lang/Float.floatValue ()F
      // 0aa: fsub
      // 0ab: f2d
      // 0ac: ddiv
      // 0ad: ldc2_w 2615071044635798211
      // 0b0: lload 10
      // 0b2: pop2
      // 0b3: pop2
      // 0b4: invokestatic java/lang/Math.min (DD)D
      // 0b7: dstore 3
      // 0b8: iload 0
      // 0b9: iload 2
      // 0ba: dload 3
      // 0bb: ldc2_w 2628195260868980932
      // 0be: lload 10
      // 0c0: pop2
      // 0c1: pop2
      // 0c2: invokestatic org/rusherhack/core/utils/ColorUtils.interpolateColor (IID)I
      // 0c5: istore 0
      // 0c6: ldc2_w 2630092962861477845
      // 0c9: lload 10
      // 0cb: pop2
      // 0cc: pop2
      // 0cd: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0d0: ldc2_w 2614882416436812387
      // 0d3: lload 10
      // 0d5: invokedynamic n (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/Module_8E1CE6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0da: aload 1
      // 0db: ldc2_w 2613238482779438829
      // 0de: lload 10
      // 0e0: invokedynamic ð (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=org/rusherhack/client/impl/Module_8E1CE6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e5: ldc2_w 2630092962861477845
      // 0e8: lload 10
      // 0ea: pop2
      // 0eb: pop2
      // 0ec: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0ef: ldc2_w 2614882416436812387
      // 0f2: lload 10
      // 0f4: invokedynamic n (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/Module_8E1CE6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f9: aload 1
      // 0fa: ldc2_w 2627860986398971315
      // 0fd: lload 10
      // 0ff: invokedynamic ð (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_265; bsm=org/rusherhack/client/impl/Module_8E1CE6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: astore 2
      // 105: aload 8
      // 107: ldc2_w 2612226310847602920
      // 10a: lload 10
      // 10c: pop2
      // 10d: pop2
      // 10e: getstatic org/rusherhack/client/impl/Ғ.STATIC Lorg/rusherhack/client/impl/Ғ;
      // 111: aload 12
      // 113: ifnull 1ae
      // 116: if_acmpne 1a2
      // 119: goto 127
      // 11c: ldc2_w 2613296620089074393
      // 11f: lload 10
      // 121: invokedynamic I (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_8E1CE6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 126: athrow
      // 127: aload 2
      // 128: ldc2_w 2613043519152119332
      // 12b: lload 10
      // 12d: pop2
      // 12e: pop2
      // 12f: invokevirtual net/minecraft/class_265.method_1110 ()Z
      // 132: ifne 18a
      // 135: goto 143
      // 138: ldc2_w 2613296620089074393
      // 13b: lload 10
      // 13d: invokedynamic I (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_8E1CE6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 142: athrow
      // 143: aload 9
      // 145: aload 2
      // 146: aload 1
      // 147: ldc2_w 2616277908025263830
      // 14a: lload 10
      // 14c: pop2
      // 14d: pop2
      // 14e: invokevirtual net/minecraft/class_2382.method_10263 ()I
      // 151: i2d
      // 152: aload 1
      // 153: ldc2_w 2629552292187155245
      // 156: lload 10
      // 158: pop2
      // 159: pop2
      // 15a: invokevirtual net/minecraft/class_2382.method_10264 ()I
      // 15d: i2d
      // 15e: aload 1
      // 15f: ldc2_w 2612420725754426078
      // 162: lload 10
      // 164: pop2
      // 165: pop2
      // 166: invokevirtual net/minecraft/class_2382.method_10260 ()I
      // 169: i2d
      // 16a: iload 5
      // 16c: iload 6
      // 16e: iload 0
      // 16f: ldc2_w 2613656497918783958
      // 172: lload 10
      // 174: pop2
      // 175: pop2
      // 176: checkcast net/minecraft/class_265
      // 179: invokeinterface org/rusherhack/client/api/render/IRenderer3D.drawShape (Lnet/minecraft/class_265;DDDZZI)V 11
      // 17e: return
      // 17f: ldc2_w 2613296620089074393
      // 182: lload 10
      // 184: invokedynamic I (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_8E1CE6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 189: athrow
      // 18a: aload 9
      // 18c: aload 1
      // 18d: iload 5
      // 18f: iload 6
      // 191: iload 0
      // 192: ldc2_w 2613626338260518970
      // 195: lload 10
      // 197: pop2
      // 198: pop2
      // 199: checkcast net/minecraft/class_2338
      // 19c: invokeinterface org/rusherhack/client/api/render/IRenderer3D.drawBox (Lnet/minecraft/class_2338;ZZI)V 5
      // 1a1: return
      // 1a2: aload 8
      // 1a4: ldc2_w 2629959854567103393
      // 1a7: lload 10
      // 1a9: pop2
      // 1aa: pop2
      // 1ab: getstatic org/rusherhack/client/impl/Ғ.OUT Lorg/rusherhack/client/impl/Ғ;
      // 1ae: if_acmpne 1b5
      // 1b1: dconst_1
      // 1b2: dload 3
      // 1b3: dsub
      // 1b4: dstore 3
      // 1b5: bipush 1
      // 1b6: dup
      // 1b7: dup
      // 1b8: pop2
      // 1b9: anewarray 246
      // 1bc: bipush 1
      // 1bd: dup
      // 1be: pop2
      // 1bf: dup
      // 1c0: bipush 3
      // 1c1: bipush 2
      // 1c2: ishr
      // 1c3: bipush 1
      // 1c4: dup
      // 1c5: pop2
      // 1c6: ldc2_w 2614586719072872829
      // 1c9: lload 10
      // 1cb: pop2
      // 1cc: pop2
      // 1cd: invokestatic net/minecraft/class_259.method_1073 ()Lnet/minecraft/class_265;
      // 1d0: aastore
      // 1d1: astore 13
      // 1d3: dload 3
      // 1d4: dstore 3
      // 1d5: aload 2
      // 1d6: dload 3
      // 1d7: aload 8
      // 1d9: aload 13
      // 1db: invokedynamic consume (DLorg/rusherhack/client/impl/Enum_F4E89D;[Lnet/minecraft/class_265;)Lnet/minecraft/class_259$class_260; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (DDDDDD)V, org/rusherhack/client/impl/Module_8E1CE6.lambda$renderBreakESP$2 (DLorg/rusherhack/client/impl/Enum_F4E89D;[Lnet/minecraft/class_265;DDDDDD)V, (DDDDDD)V ]
      // 1e0: ldc2_w 2615815332609626656
      // 1e3: lload 10
      // 1e5: pop2
      // 1e6: pop2
      // 1e7: checkcast net/minecraft/class_259$class_260
      // 1ea: invokevirtual net/minecraft/class_265.method_1089 (Lnet/minecraft/class_259$class_260;)V
      // 1ed: aload 9
      // 1ef: aload 13
      // 1f1: bipush 2
      // 1f2: bipush 5
      // 1f3: iand
      // 1f4: bipush 1
      // 1f5: dup
      // 1f6: pop2
      // 1f7: aaload
      // 1f8: aload 1
      // 1f9: ldc2_w 2616277908025263830
      // 1fc: lload 10
      // 1fe: pop2
      // 1ff: pop2
      // 200: invokevirtual net/minecraft/class_2382.method_10263 ()I
      // 203: i2d
      // 204: aload 1
      // 205: ldc2_w 2629552292187155245
      // 208: lload 10
      // 20a: pop2
      // 20b: pop2
      // 20c: invokevirtual net/minecraft/class_2382.method_10264 ()I
      // 20f: i2d
      // 210: aload 1
      // 211: ldc2_w 2612420725754426078
      // 214: lload 10
      // 216: pop2
      // 217: pop2
      // 218: invokevirtual net/minecraft/class_2382.method_10260 ()I
      // 21b: i2d
      // 21c: iload 5
      // 21e: iload 6
      // 220: aload 12
      // 222: ifnull 275
      // 225: ifeq 271
      // 228: goto 236
      // 22b: ldc2_w 2613296620089074393
      // 22e: lload 10
      // 230: invokedynamic I (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_8E1CE6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 235: athrow
      // 236: iload 7
      // 238: aload 12
      // 23a: ifnull 275
      // 23d: goto 24b
      // 240: ldc2_w 2613296620089074393
      // 243: lload 10
      // 245: invokedynamic I (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_8E1CE6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24a: athrow
      // 24b: ifne 271
      // 24e: goto 25c
      // 251: ldc2_w 2613296620089074393
      // 254: lload 10
      // 256: invokedynamic I (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_8E1CE6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25b: athrow
      // 25c: bipush 5
      // 25d: bipush 2
      // 25e: ishr
      // 25f: dup
      // 260: dup
      // 261: pop2
      // 262: iload 0
      // 263: goto 276
      // 266: ldc2_w 2613296620089074393
      // 269: lload 10
      // 26b: invokedynamic I (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_8E1CE6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 270: athrow
      // 271: bipush 0
      // 272: bipush 1
      // 273: dup
      // 274: pop2
      // 275: iload 0
      // 276: ldc2_w 2613656497918783958
      // 279: lload 10
      // 27b: pop2
      // 27c: pop2
      // 27d: checkcast net/minecraft/class_265
      // 280: invokeinterface org/rusherhack/client/api/render/IRenderer3D.drawShape (Lnet/minecraft/class_265;DDDZZI)V 11
      // 285: iload 6
      // 287: aload 12
      // 289: ifnull 29f
      // 28c: ifeq 2f3
      // 28f: goto 29d
      // 292: ldc2_w 2613296620089074393
      // 295: lload 10
      // 297: invokedynamic I (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_8E1CE6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29c: athrow
      // 29d: iload 7
      // 29f: ifeq 2f3
      // 2a2: aload 9
      // 2a4: aload 2
      // 2a5: aload 1
      // 2a6: ldc2_w 2616277908025263830
      // 2a9: lload 10
      // 2ab: pop2
      // 2ac: pop2
      // 2ad: invokevirtual net/minecraft/class_2382.method_10263 ()I
      // 2b0: i2d
      // 2b1: aload 1
      // 2b2: ldc2_w 2629552292187155245
      // 2b5: lload 10
      // 2b7: pop2
      // 2b8: pop2
      // 2b9: invokevirtual net/minecraft/class_2382.method_10264 ()I
      // 2bc: i2d
      // 2bd: aload 1
      // 2be: ldc2_w 2612420725754426078
      // 2c1: lload 10
      // 2c3: pop2
      // 2c4: pop2
      // 2c5: invokevirtual net/minecraft/class_2382.method_10260 ()I
      // 2c8: i2d
      // 2c9: bipush 3
      // 2ca: bipush 3
      // 2cb: ixor
      // 2cc: bipush 1
      // 2cd: dup
      // 2ce: pop2
      // 2cf: bipush 3
      // 2d0: bipush 1
      // 2d1: ishr
      // 2d2: dup
      // 2d3: dup
      // 2d4: pop2
      // 2d5: iload 0
      // 2d6: ldc2_w 2613656497918783958
      // 2d9: lload 10
      // 2db: pop2
      // 2dc: pop2
      // 2dd: checkcast net/minecraft/class_265
      // 2e0: invokeinterface org/rusherhack/client/api/render/IRenderer3D.drawShape (Lnet/minecraft/class_265;DDDZZI)V 11
      // 2e5: goto 2f3
      // 2e8: ldc2_w 2613296620089074393
      // 2eb: lload 10
      // 2ed: invokedynamic I (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_8E1CE6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f2: athrow
      // 2f3: return
   }

   @Subscribe(
      priority = -401
   )
   public void б(EventRender3D param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_8E1CE6.a J
      // 003: ldc2_w 10040309034000
      // 006: lxor
      // 007: lstore 2
      // 008: aload 0
      // 009: astore 6
      // 00b: ldc2_w 6179145004148448255
      // 00e: lload 2
      // 00f: pop2
      // 010: pop2
      // 011: invokestatic org/rusherhack/client/impl/Module_1796C2.Շ ()Ljava/lang/String;
      // 014: aload 1
      // 015: ldc2_w 6193699312869747133
      // 018: lload 2
      // 019: pop2
      // 01a: pop2
      // 01b: invokevirtual org/rusherhack/client/api/events/render/EventRender3D.getRenderer ()Lorg/rusherhack/client/api/render/IRenderer3D;
      // 01e: astore 7
      // 020: astore 4
      // 022: aload 6
      // 024: aload 7
      // 026: dup_x1
      // 027: aload 1
      // 028: ldc2_w 6194422746529707295
      // 02b: lload 2
      // 02c: pop2
      // 02d: pop2
      // 02e: invokevirtual org/rusherhack/client/api/events/render/EventRender3D.getMatrixStack ()Lnet/minecraft/class_4587;
      // 031: ldc2_w 6179443091751823698
      // 034: lload 2
      // 035: pop2
      // 036: pop2
      // 037: checkcast net/minecraft/class_4587
      // 03a: invokeinterface org/rusherhack/client/api/render/IRenderer3D.begin (Lnet/minecraft/class_4587;)V 2
      // 03f: ldc2_w 6195196663243246957
      // 042: lload 2
      // 043: pop2
      // 044: pop2
      // 045: getfield org/rusherhack/client/impl/Module_8E1CE6.վ Lorg/rusherhack/core/setting/NumberSetting;
      // 048: ldc2_w 6192491929776304904
      // 04b: lload 2
      // 04c: pop2
      // 04d: pop2
      // 04e: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 051: checkcast java/lang/Float
      // 054: ldc2_w 6195160461583646561
      // 057: lload 2
      // 058: pop2
      // 059: pop2
      // 05a: invokevirtual java/lang/Float.floatValue ()F
      // 05d: ldc2_w 6180624202655703586
      // 060: lload 2
      // 061: pop2
      // 062: pop2
      // 063: invokeinterface org/rusherhack/client/api/render/IRenderer3D.setLineWidth (F)V 2
      // 068: aload 7
      // 06a: aload 6
      // 06c: ldc2_w 6179044679937956196
      // 06f: lload 2
      // 070: pop2
      // 071: pop2
      // 072: getfield org/rusherhack/client/impl/Module_8E1CE6.Η Lorg/rusherhack/core/setting/BooleanSetting;
      // 075: ldc2_w 6192491929776304904
      // 078: lload 2
      // 079: pop2
      // 07a: pop2
      // 07b: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 07e: checkcast java/lang/Boolean
      // 081: ldc2_w 6193885545490548314
      // 084: lload 2
      // 085: pop2
      // 086: pop2
      // 087: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 08a: ldc2_w 6194971146830251603
      // 08d: lload 2
      // 08e: pop2
      // 08f: pop2
      // 090: invokeinterface org/rusherhack/client/api/render/IRenderer3D.setDepthTest (Z)V 2
      // 095: aload 6
      // 097: ldc2_w 6195122334245150995
      // 09a: lload 2
      // 09b: pop2
      // 09c: pop2
      // 09d: getfield org/rusherhack/client/impl/Module_8E1CE6.Ϲ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0a0: ldc2_w 6192491929776304904
      // 0a3: lload 2
      // 0a4: pop2
      // 0a5: pop2
      // 0a6: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0a9: checkcast java/lang/Boolean
      // 0ac: ldc2_w 6193885545490548314
      // 0af: lload 2
      // 0b0: pop2
      // 0b1: pop2
      // 0b2: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0b5: aload 4
      // 0b7: ifnull 114
      // 0ba: ifne 28a
      // 0bd: goto 0cd
      // 0c0: ldc2_w 6196447215757169507
      // 0c3: lload 2
      // 0c4: pop2
      // 0c5: pop2
      // 0c6: checkcast net/minecraft/class_151
      // 0c9: invokestatic org/rusherhack/client/impl/Module_8E1CE6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0cc: athrow
      // 0cd: ldc2_w 6180503409361526383
      // 0d0: lload 2
      // 0d1: pop2
      // 0d2: pop2
      // 0d3: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0d6: aload 4
      // 0d8: ifnull 293
      // 0db: goto 0eb
      // 0de: ldc2_w 6196447215757169507
      // 0e1: lload 2
      // 0e2: pop2
      // 0e3: pop2
      // 0e4: checkcast net/minecraft/class_151
      // 0e7: invokestatic org/rusherhack/client/impl/Module_8E1CE6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ea: athrow
      // 0eb: ldc2_w 6193538574974896412
      // 0ee: lload 2
      // 0ef: pop2
      // 0f0: pop2
      // 0f1: getfield net/minecraft/class_310.field_1761 Lnet/minecraft/class_636;
      // 0f4: checkcast org/rusherhack/client/api/accessors/client/IMixinMultiPlayerGameMode
      // 0f7: ldc2_w 6194866181342233724
      // 0fa: lload 2
      // 0fb: pop2
      // 0fc: pop2
      // 0fd: invokeinterface org/rusherhack/client/api/accessors/client/IMixinMultiPlayerGameMode.getDestroyProgress ()F 1
      // 102: fconst_0
      // 103: fcmpl
      // 104: goto 114
      // 107: ldc2_w 6196447215757169507
      // 10a: lload 2
      // 10b: pop2
      // 10c: pop2
      // 10d: checkcast net/minecraft/class_151
      // 110: invokestatic org/rusherhack/client/impl/Module_8E1CE6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 113: athrow
      // 114: ifle 28a
      // 117: ldc2_w 6180503409361526383
      // 11a: lload 2
      // 11b: pop2
      // 11c: pop2
      // 11d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 120: ldc2_w 6193538574974896412
      // 123: lload 2
      // 124: pop2
      // 125: pop2
      // 126: getfield net/minecraft/class_310.field_1761 Lnet/minecraft/class_636;
      // 129: checkcast org/rusherhack/client/api/accessors/client/IMixinMultiPlayerGameMode
      // 12c: ldc2_w 6194866181342233724
      // 12f: lload 2
      // 130: pop2
      // 131: pop2
      // 132: invokeinterface org/rusherhack/client/api/accessors/client/IMixinMultiPlayerGameMode.getDestroyProgress ()F 1
      // 137: f2d
      // 138: aload 6
      // 13a: ldc2_w 6193840459108982304
      // 13d: lload 2
      // 13e: pop2
      // 13f: pop2
      // 140: getfield org/rusherhack/client/impl/Module_8E1CE6.М F
      // 143: f2d
      // 144: aload 1
      // 145: ldc2_w 6194737372701826009
      // 148: lload 2
      // 149: pop2
      // 14a: pop2
      // 14b: invokevirtual org/rusherhack/client/api/events/render/EventRender.getPartialTicks ()F
      // 14e: f2d
      // 14f: ldc2_w 6192972115229033329
      // 152: lload 2
      // 153: pop2
      // 154: pop2
      // 155: invokestatic org/rusherhack/core/utils/MathUtils.interpolate (DDD)D
      // 158: d2f
      // 159: fstore 0
      // 15a: aload 6
      // 15c: fload 0
      // 15d: ldc2_w 6193840459108982304
      // 160: lload 2
      // 161: pop2
      // 162: pop2
      // 163: putfield org/rusherhack/client/impl/Module_8E1CE6.М F
      // 166: ldc2_w 6180503409361526383
      // 169: lload 2
      // 16a: pop2
      // 16b: pop2
      // 16c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 16f: ldc2_w 6178974509612115409
      // 172: lload 2
      // 173: pop2
      // 174: pop2
      // 175: getfield net/minecraft/class_310.field_1769 Lnet/minecraft/class_761;
      // 178: checkcast org/rusherhack/client/api/accessors/render/IMixinLevelRenderer
      // 17b: ldc2_w 6193321106238710309
      // 17e: lload 2
      // 17f: pop2
      // 180: pop2
      // 181: invokeinterface org/rusherhack/client/api/accessors/render/IMixinLevelRenderer.getDestroyingBlocks ()Lit/unimi/dsi/fastutil/ints/Int2ObjectMap; 1
      // 186: aload 4
      // 188: ifnull 2aa
      // 18b: ldc2_w 6180503409361526383
      // 18e: lload 2
      // 18f: pop2
      // 190: pop2
      // 191: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 194: ldc2_w 6195563121722942167
      // 197: lload 2
      // 198: pop2
      // 199: pop2
      // 19a: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 19d: ldc2_w 6192029207411154625
      // 1a0: lload 2
      // 1a1: pop2
      // 1a2: pop2
      // 1a3: invokevirtual net/minecraft/class_1297.method_5628 ()I
      // 1a6: ldc2_w 6196816817380043185
      // 1a9: lload 2
      // 1aa: pop2
      // 1ab: pop2
      // 1ac: invokeinterface it/unimi/dsi/fastutil/ints/Int2ObjectFunction.get (I)Ljava/lang/Object; 2
      // 1b1: checkcast net/minecraft/class_3191
      // 1b4: dup
      // 1b5: astore 5
      // 1b7: ifnull 28a
      // 1ba: aload 5
      // 1bc: ldc2_w 6195493706474039424
      // 1bf: lload 2
      // 1c0: pop2
      // 1c1: pop2
      // 1c2: invokevirtual net/minecraft/class_3191.method_13991 ()Lnet/minecraft/class_2338;
      // 1c5: aload 6
      // 1c7: ldc2_w 6195402102430511446
      // 1ca: lload 2
      // 1cb: pop2
      // 1cc: pop2
      // 1cd: getfield org/rusherhack/client/impl/Module_8E1CE6.ɛ Lorg/rusherhack/client/api/setting/ColorSetting;
      // 1d0: ldc2_w 6193374702343256966
      // 1d3: lload 2
      // 1d4: pop2
      // 1d5: pop2
      // 1d6: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getValueRGB ()I
      // 1d9: aload 6
      // 1db: ldc2_w 6194122536870238270
      // 1de: lload 2
      // 1df: pop2
      // 1e0: pop2
      // 1e1: getfield org/rusherhack/client/impl/Module_8E1CE6.ɗ Lorg/rusherhack/client/api/setting/ColorSetting;
      // 1e4: ldc2_w 6193374702343256966
      // 1e7: lload 2
      // 1e8: pop2
      // 1e9: pop2
      // 1ea: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getValueRGB ()I
      // 1ed: fload 0
      // 1ee: f2d
      // 1ef: aload 6
      // 1f1: ldc2_w 6193043146734488844
      // 1f4: lload 2
      // 1f5: pop2
      // 1f6: pop2
      // 1f7: getfield org/rusherhack/client/impl/Module_8E1CE6.f Lorg/rusherhack/core/setting/BooleanSetting;
      // 1fa: ldc2_w 6192491929776304904
      // 1fd: lload 2
      // 1fe: pop2
      // 1ff: pop2
      // 200: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 203: checkcast java/lang/Boolean
      // 206: ldc2_w 6193885545490548314
      // 209: lload 2
      // 20a: pop2
      // 20b: pop2
      // 20c: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 20f: aload 6
      // 211: ldc2_w 6194171721500087351
      // 214: lload 2
      // 215: pop2
      // 216: pop2
      // 217: getfield org/rusherhack/client/impl/Module_8E1CE6.þ Lorg/rusherhack/core/setting/BooleanSetting;
      // 21a: ldc2_w 6192491929776304904
      // 21d: lload 2
      // 21e: pop2
      // 21f: pop2
      // 220: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 223: checkcast java/lang/Boolean
      // 226: ldc2_w 6193885545490548314
      // 229: lload 2
      // 22a: pop2
      // 22b: pop2
      // 22c: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 22f: aload 6
      // 231: ldc2_w 6179730767167396422
      // 234: lload 2
      // 235: pop2
      // 236: pop2
      // 237: getfield org/rusherhack/client/impl/Module_8E1CE6.Ӌ Lorg/rusherhack/core/setting/BooleanSetting;
      // 23a: ldc2_w 6192491929776304904
      // 23d: lload 2
      // 23e: pop2
      // 23f: pop2
      // 240: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 243: checkcast java/lang/Boolean
      // 246: ldc2_w 6193885545490548314
      // 249: lload 2
      // 24a: pop2
      // 24b: pop2
      // 24c: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 24f: aload 6
      // 251: ldc2_w 6193592736492152384
      // 254: lload 2
      // 255: pop2
      // 256: pop2
      // 257: getfield org/rusherhack/client/impl/Module_8E1CE6.ɀ Lorg/rusherhack/core/setting/EnumSetting;
      // 25a: ldc2_w 6192491929776304904
      // 25d: lload 2
      // 25e: pop2
      // 25f: pop2
      // 260: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 263: checkcast org/rusherhack/client/impl/Enum_F4E89D
      // 266: aload 7
      // 268: ldc2_w 6195852400922798925
      // 26b: lload 2
      // 26c: pop2
      // 26d: pop2
      // 26e: checkcast org/rusherhack/client/api/render/IRenderer3D
      // 271: checkcast org/rusherhack/client/impl/Enum_F4E89D
      // 274: checkcast net/minecraft/class_2338
      // 277: invokestatic org/rusherhack/client/impl/Module_8E1CE6.ʓ (Lnet/minecraft/class_2338;IIDZZZLorg/rusherhack/client/impl/Enum_F4E89D;Lorg/rusherhack/client/api/render/IRenderer3D;)V
      // 27a: goto 28a
      // 27d: ldc2_w 6196447215757169507
      // 280: lload 2
      // 281: pop2
      // 282: pop2
      // 283: checkcast net/minecraft/class_151
      // 286: invokestatic org/rusherhack/client/impl/Module_8E1CE6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 289: athrow
      // 28a: ldc2_w 6180503409361526383
      // 28d: lload 2
      // 28e: pop2
      // 28f: pop2
      // 290: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 293: ldc2_w 6178974509612115409
      // 296: lload 2
      // 297: pop2
      // 298: pop2
      // 299: getfield net/minecraft/class_310.field_1769 Lnet/minecraft/class_761;
      // 29c: checkcast org/rusherhack/client/api/accessors/render/IMixinLevelRenderer
      // 29f: ldc2_w 6193321106238710309
      // 2a2: lload 2
      // 2a3: pop2
      // 2a4: pop2
      // 2a5: invokeinterface org/rusherhack/client/api/accessors/render/IMixinLevelRenderer.getDestroyingBlocks ()Lit/unimi/dsi/fastutil/ints/Int2ObjectMap; 1
      // 2aa: ldc2_w 6193973615770995044
      // 2ad: lload 2
      // 2ae: pop2
      // 2af: pop2
      // 2b0: invokeinterface it/unimi/dsi/fastutil/ints/Int2ObjectMap.int2ObjectEntrySet ()Lit/unimi/dsi/fastutil/objects/ObjectSet; 1
      // 2b5: ldc2_w 6195721800107109440
      // 2b8: lload 2
      // 2b9: pop2
      // 2ba: pop2
      // 2bb: invokeinterface it/unimi/dsi/fastutil/objects/ObjectSet.iterator ()Lit/unimi/dsi/fastutil/objects/ObjectIterator; 1
      // 2c0: astore 0
      // 2c1: aload 0
      // 2c2: ldc2_w 6196078324092542052
      // 2c5: lload 2
      // 2c6: pop2
      // 2c7: pop2
      // 2c8: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 2cd: ifeq 522
      // 2d0: aload 0
      // 2d1: ldc2_w 6195469924018273846
      // 2d4: lload 2
      // 2d5: pop2
      // 2d6: pop2
      // 2d7: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 2dc: checkcast it/unimi/dsi/fastutil/ints/Int2ObjectMap$Entry
      // 2df: dup
      // 2e0: astore 5
      // 2e2: ldc2_w 6194805670354598640
      // 2e5: lload 2
      // 2e6: pop2
      // 2e7: pop2
      // 2e8: invokeinterface it/unimi/dsi/fastutil/ints/Int2ObjectMap$Entry.getKey ()Ljava/lang/Integer; 1
      // 2ed: ldc2_w 6180503409361526383
      // 2f0: lload 2
      // 2f1: pop2
      // 2f2: pop2
      // 2f3: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2f6: ldc2_w 6195563121722942167
      // 2f9: lload 2
      // 2fa: pop2
      // 2fb: pop2
      // 2fc: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 2ff: ldc2_w 6192029207411154625
      // 302: lload 2
      // 303: pop2
      // 304: pop2
      // 305: invokevirtual net/minecraft/class_1297.method_5628 ()I
      // 308: ldc2_w 6192565581274860280
      // 30b: lload 2
      // 30c: pop2
      // 30d: pop2
      // 30e: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 311: ldc2_w 6179843183738074057
      // 314: lload 2
      // 315: pop2
      // 316: pop2
      // 317: invokevirtual java/lang/Integer.equals (Ljava/lang/Object;)Z
      // 31a: ifne 2c1
      // 31d: aload 5
      // 31f: ldc2_w 6194631794157908571
      // 322: lload 2
      // 323: pop2
      // 324: pop2
      // 325: invokeinterface java/util/Map$Entry.getValue ()Ljava/lang/Object; 1
      // 32a: checkcast net/minecraft/class_3191
      // 32d: aload 4
      // 32f: ifnull 378
      // 332: ldc2_w 6180444436475503422
      // 335: lload 2
      // 336: pop2
      // 337: pop2
      // 338: invokevirtual net/minecraft/class_3191.method_13988 ()I
      // 33b: aload 4
      // 33d: ifnull 2cd
      // 340: goto 350
      // 343: ldc2_w 6196447215757169507
      // 346: lload 2
      // 347: pop2
      // 348: pop2
      // 349: checkcast net/minecraft/class_151
      // 34c: invokestatic org/rusherhack/client/impl/Module_8E1CE6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 34f: athrow
      // 350: bipush -1
      // 351: bipush 1
      // 352: dup
      // 353: pop2
      // 354: if_icmpne 368
      // 357: aload 0
      // 358: goto 2c2
      // 35b: ldc2_w 6196447215757169507
      // 35e: lload 2
      // 35f: pop2
      // 360: pop2
      // 361: checkcast net/minecraft/class_151
      // 364: invokestatic org/rusherhack/client/impl/Module_8E1CE6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 367: athrow
      // 368: aload 5
      // 36a: ldc2_w 6194631794157908571
      // 36d: lload 2
      // 36e: pop2
      // 36f: pop2
      // 370: invokeinterface java/util/Map$Entry.getValue ()Ljava/lang/Object; 1
      // 375: checkcast net/minecraft/class_3191
      // 378: ldc2_w 6195493706474039424
      // 37b: lload 2
      // 37c: pop2
      // 37d: pop2
      // 37e: invokevirtual net/minecraft/class_3191.method_13991 ()Lnet/minecraft/class_2338;
      // 381: astore 1
      // 382: aload 6
      // 384: ldc2_w 6194248296199169038
      // 387: lload 2
      // 388: pop2
      // 389: pop2
      // 38a: getfield org/rusherhack/client/impl/Module_8E1CE6.Ҥ Ljava/util/WeakHashMap;
      // 38d: aload 1
      // 38e: ldc2_w 6179184353073797477
      // 391: lload 2
      // 392: pop2
      // 393: pop2
      // 394: invokevirtual java/util/WeakHashMap.containsKey (Ljava/lang/Object;)Z
      // 397: aload 4
      // 399: ifnull 411
      // 39c: ifne 3f8
      // 39f: goto 3af
      // 3a2: ldc2_w 6196447215757169507
      // 3a5: lload 2
      // 3a6: pop2
      // 3a7: pop2
      // 3a8: checkcast net/minecraft/class_151
      // 3ab: invokestatic org/rusherhack/client/impl/Module_8E1CE6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3ae: athrow
      // 3af: aload 6
      // 3b1: ldc2_w 6194248296199169038
      // 3b4: lload 2
      // 3b5: pop2
      // 3b6: pop2
      // 3b7: getfield org/rusherhack/client/impl/Module_8E1CE6.Ҥ Ljava/util/WeakHashMap;
      // 3ba: aload 1
      // 3bb: aload 5
      // 3bd: ldc2_w 6194631794157908571
      // 3c0: lload 2
      // 3c1: pop2
      // 3c2: pop2
      // 3c3: invokeinterface java/util/Map$Entry.getValue ()Ljava/lang/Object; 1
      // 3c8: checkcast net/minecraft/class_3191
      // 3cb: ldc2_w 6180444436475503422
      // 3ce: lload 2
      // 3cf: pop2
      // 3d0: pop2
      // 3d1: invokevirtual net/minecraft/class_3191.method_13988 ()I
      // 3d4: i2f
      // 3d5: ldc2_w 6196549364236433936
      // 3d8: lload 2
      // 3d9: pop2
      // 3da: pop2
      // 3db: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 3de: ldc2_w 6194061120180185708
      // 3e1: lload 2
      // 3e2: pop2
      // 3e3: pop2
      // 3e4: invokevirtual java/util/WeakHashMap.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 3e7: pop
      // 3e8: goto 3f8
      // 3eb: ldc2_w 6196447215757169507
      // 3ee: lload 2
      // 3ef: pop2
      // 3f0: pop2
      // 3f1: checkcast net/minecraft/class_151
      // 3f4: invokestatic org/rusherhack/client/impl/Module_8E1CE6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3f7: athrow
      // 3f8: aload 5
      // 3fa: ldc2_w 6194631794157908571
      // 3fd: lload 2
      // 3fe: pop2
      // 3ff: pop2
      // 400: invokeinterface java/util/Map$Entry.getValue ()Ljava/lang/Object; 1
      // 405: checkcast net/minecraft/class_3191
      // 408: ldc2_w 6180444436475503422
      // 40b: lload 2
      // 40c: pop2
      // 40d: pop2
      // 40e: invokevirtual net/minecraft/class_3191.method_13988 ()I
      // 411: i2d
      // 412: aload 6
      // 414: ldc2_w 6194248296199169038
      // 417: lload 2
      // 418: pop2
      // 419: pop2
      // 41a: getfield org/rusherhack/client/impl/Module_8E1CE6.Ҥ Ljava/util/WeakHashMap;
      // 41d: aload 1
      // 41e: ldc2_w 6192153003833832751
      // 421: lload 2
      // 422: pop2
      // 423: pop2
      // 424: invokevirtual java/util/WeakHashMap.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 427: checkcast java/lang/Float
      // 42a: ldc2_w 6195160461583646561
      // 42d: lload 2
      // 42e: pop2
      // 42f: pop2
      // 430: invokevirtual java/lang/Float.floatValue ()F
      // 433: f2d
      // 434: ldc2_w 0.07
      // 437: ldc2_w 6192972115229033329
      // 43a: lload 2
      // 43b: pop2
      // 43c: pop2
      // 43d: invokestatic org/rusherhack/core/utils/MathUtils.interpolate (DDD)D
      // 440: d2f
      // 441: fstore 8
      // 443: aload 6
      // 445: dup
      // 446: ldc2_w 6194248296199169038
      // 449: lload 2
      // 44a: pop2
      // 44b: pop2
      // 44c: getfield org/rusherhack/client/impl/Module_8E1CE6.Ҥ Ljava/util/WeakHashMap;
      // 44f: aload 1
      // 450: dup_x2
      // 451: fload 8
      // 453: ldc2_w 6196549364236433936
      // 456: lload 2
      // 457: pop2
      // 458: pop2
      // 459: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 45c: ldc2_w 6194061120180185708
      // 45f: lload 2
      // 460: pop2
      // 461: pop2
      // 462: invokevirtual java/util/WeakHashMap.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 465: pop
      // 466: ldc2_w 6195402102430511446
      // 469: lload 2
      // 46a: pop2
      // 46b: pop2
      // 46c: getfield org/rusherhack/client/impl/Module_8E1CE6.ɛ Lorg/rusherhack/client/api/setting/ColorSetting;
      // 46f: ldc2_w 6193374702343256966
      // 472: lload 2
      // 473: pop2
      // 474: pop2
      // 475: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getValueRGB ()I
      // 478: aload 6
      // 47a: ldc2_w 6194122536870238270
      // 47d: lload 2
      // 47e: pop2
      // 47f: pop2
      // 480: getfield org/rusherhack/client/impl/Module_8E1CE6.ɗ Lorg/rusherhack/client/api/setting/ColorSetting;
      // 483: ldc2_w 6193374702343256966
      // 486: lload 2
      // 487: pop2
      // 488: pop2
      // 489: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getValueRGB ()I
      // 48c: fload 8
      // 48e: ldc_w 10.0
      // 491: fdiv
      // 492: f2d
      // 493: aload 6
      // 495: ldc2_w 6193043146734488844
      // 498: lload 2
      // 499: pop2
      // 49a: pop2
      // 49b: getfield org/rusherhack/client/impl/Module_8E1CE6.f Lorg/rusherhack/core/setting/BooleanSetting;
      // 49e: ldc2_w 6192491929776304904
      // 4a1: lload 2
      // 4a2: pop2
      // 4a3: pop2
      // 4a4: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 4a7: checkcast java/lang/Boolean
      // 4aa: ldc2_w 6193885545490548314
      // 4ad: lload 2
      // 4ae: pop2
      // 4af: pop2
      // 4b0: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 4b3: aload 6
      // 4b5: ldc2_w 6194171721500087351
      // 4b8: lload 2
      // 4b9: pop2
      // 4ba: pop2
      // 4bb: getfield org/rusherhack/client/impl/Module_8E1CE6.þ Lorg/rusherhack/core/setting/BooleanSetting;
      // 4be: ldc2_w 6192491929776304904
      // 4c1: lload 2
      // 4c2: pop2
      // 4c3: pop2
      // 4c4: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 4c7: checkcast java/lang/Boolean
      // 4ca: ldc2_w 6193885545490548314
      // 4cd: lload 2
      // 4ce: pop2
      // 4cf: pop2
      // 4d0: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 4d3: aload 6
      // 4d5: ldc2_w 6179730767167396422
      // 4d8: lload 2
      // 4d9: pop2
      // 4da: pop2
      // 4db: getfield org/rusherhack/client/impl/Module_8E1CE6.Ӌ Lorg/rusherhack/core/setting/BooleanSetting;
      // 4de: ldc2_w 6192491929776304904
      // 4e1: lload 2
      // 4e2: pop2
      // 4e3: pop2
      // 4e4: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 4e7: checkcast java/lang/Boolean
      // 4ea: ldc2_w 6193885545490548314
      // 4ed: lload 2
      // 4ee: pop2
      // 4ef: pop2
      // 4f0: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 4f3: aload 6
      // 4f5: ldc2_w 6193592736492152384
      // 4f8: lload 2
      // 4f9: pop2
      // 4fa: pop2
      // 4fb: getfield org/rusherhack/client/impl/Module_8E1CE6.ɀ Lorg/rusherhack/core/setting/EnumSetting;
      // 4fe: ldc2_w 6192491929776304904
      // 501: lload 2
      // 502: pop2
      // 503: pop2
      // 504: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 507: checkcast org/rusherhack/client/impl/Enum_F4E89D
      // 50a: aload 7
      // 50c: ldc2_w 6195852400922798925
      // 50f: lload 2
      // 510: pop2
      // 511: pop2
      // 512: checkcast org/rusherhack/client/api/render/IRenderer3D
      // 515: checkcast org/rusherhack/client/impl/Enum_F4E89D
      // 518: checkcast net/minecraft/class_2338
      // 51b: invokestatic org/rusherhack/client/impl/Module_8E1CE6.ʓ (Lnet/minecraft/class_2338;IIDZZZLorg/rusherhack/client/impl/Enum_F4E89D;Lorg/rusherhack/client/api/render/IRenderer3D;)V
      // 51e: aload 0
      // 51f: goto 2c2
      // 522: aload 7
      // 524: ldc2_w 6192783642701972511
      // 527: lload 2
      // 528: pop2
      // 529: pop2
      // 52a: invokeinterface org/rusherhack/client/api/render/IRenderer3D.end ()V 1
      // 52f: return
   }

   @Override
   public String getMetadata() {
      long var1 = a ^ 106410590329241L;
      long var10001 = 2341139674471306185L;
      var10001 = 2338117280102636641L;
      return this.ɀ.getDisplayValue();
   }

   public Module_8E1CE6() {
      long var1 = a ^ 67913772211014L;
      int var10008 = 14110;
      long var10009 = 5357448280429812973L ^ var1;
      short var75 = 6782;
      long var10010 = 8977707868641259915L ^ var1;
      String var76 = C_1DE792.Ǥ("Highlights blocks that are being broken");
      var10010 = 7109182339461489645L;
      super("BreakESP", var76, ModuleCategory.RENDER);
      short var88 = 22453;
      long var10011 = 5814760779664014405L ^ var1;
      var10011 = 7106940767759358389L;
      String var89 = Version.$("IgnoreSelf");
      int var97 = 5 >> 2;
      int var10013 = 5 >> 2;
      long var10012 = 7107104987340764232L;
      this.Ϲ = new BooleanSetting(var89, Boolean.valueOf((boolean)var97));
      short var77 = 31523;
      var10010 = 3467353135844856031L ^ var1;
      var10010 = 7108573980780379926L;
      String var78 = ԡ.Ǥ("<enc:3d376f28>");
      var10010 = 7109653504401324918L;
      this.ɀ = new EnumSetting<>(var78, Ғ.IN);
      var10008 = (short)27571;
      var10009 = 4343780113599791178L ^ var1;
      var10009 = 7106940767759358389L;
      String var64 = Version.$("StartColor");
      var10009 = 7108762827171649549L;
      Color var82 = Color.CYAN;
      int var93 = d<"g">(22013, 1469146038429640959L ^ var1);
      boolean var100 = true;
      var10011 = 7103510036457533713L;
      this.ɛ = new ColorSetting(var64, ColorUtils.transparency(var82, (int)((Color)var93)));
      int var10007 = 8551;
      long var65 = 801286493746547359L ^ var1;
      long var66 = 7108573980780379926L;
      String var52 = ԡ.Ǥ("<enc:116e03e9>");
      long var67 = 7108762827171649549L;
      Color var68 = Color.CYAN;
      int var83 = d<"g">(2237, 1711292130789537214L ^ var1);
      boolean var99 = true;
      var10010 = 7103510036457533713L;
      this.ɗ = new ColorSetting(var52, ColorUtils.transparency(var68, (int)((Color)var83)));
      short var10006 = 30552;
      long var53 = 6824293909358845093L ^ var1;
      long var54 = 7106940767759358389L;
      String var40 = Version.$("Fill");
      var10007 = (short)13972;
      long var69 = 3922375851148500334L ^ var1;
      long var70 = 7108573980780379926L;
      String var56 = ԡ.Ǥ("<enc:4e7fbd6c>");
      var10008 = 5 >> 2;
      int var95 = 5 >> 2;
      var10009 = 7107104987340764232L;
      this.f = new BooleanSetting(var40, var56, Boolean.valueOf((boolean)var10008));
      short var10005 = 9788;
      long var41 = 6858999858918182349L ^ var1;
      long var42 = 7106940767759358389L;
      String var21 = Version.$("Outline");
      var10006 = 4653;
      long var57 = 7194219372239190489L ^ var1;
      long var58 = 7108573980780379926L;
      String var44 = ԡ.Ǥ("z-A4\\6PxA0PxW7M");
      var10007 = 3 >> 1;
      int var85 = 3 >> 1;
      long var72 = 7107104987340764232L;
      this.þ = new BooleanSetting(var21, var44, Boolean.valueOf((boolean)var10007));
      int var10004 = 20874;
      long var22 = 5704389232991976056L ^ var1;
      long var23 = 7106940767759358389L;
      String var15 = Version.$("Width");
      var10005 = 25853;
      long var45 = 1395644840749928202L ^ var1;
      long var46 = 7108573980780379926L;
      String var25 = ԡ.Ǥ("<enc:65653da2>");
      long var60 = 7109112560170110278L;
      Float var47 = 2.0F;
      long var73 = 7109112560170110278L;
      Float var61 = 0.1F;
      var10009 = 7109112560170110278L;
      this.վ = new NumberSetting<>(var15, var25, var47, var61, 3.0F);
      short var10003 = 26593;
      long var16 = 676038384621358110L ^ var1;
      long var17 = 7106940767759358389L;
      String var6 = Version.$("Static");
      var10004 = 3 & 4;
      int var48 = 1;
      long var26 = 7107104987340764232L;
      BooleanSetting var10001 = new BooleanSetting(var6, Boolean.valueOf((boolean)var10004));
      BooleanSupplier var10002 = () -> {
         long var1x = a ^ 89971251246679L;

         try {
            long var4x = -8092028228908598265L;
            var4x = -8090859201250727601L;
            Object var10000x = this.ɀ.getValue();
            var4x = -8089206484979905771L;
            if (var10000x != Enum_F4E89D.STATIC) {
               int var7x = 2 ^ 3;
               return (boolean)(2 ^ 3);
            }
         } catch (class_151 var3x) {
            long var10001x = -8090317486553052892L;
            throw a(var3x);
         }

         boolean var10002x = true;
         return false;
      };
      long var7 = 7109778584279589710L;
      this.Ӌ = var10001.setVisibility(var10002);
      short var19 = 26827;
      long var27 = 4447996147129090869L ^ var1;
      long var28 = 7108573980780379926L;
      String var20 = ԡ.Ǥ("<enc:5985102f>");
      var10005 = 31874;
      long var49 = 7634803206740809593L ^ var1;
      long var50 = 7106940767759358389L;
      String var30 = Version.$("Hide hidden sides");
      var48 = 3 >> 2;
      boolean var74 = true;
      long var62 = 7107104987340764232L;
      this.Η = new BooleanSetting(var20, var30, Boolean.valueOf((boolean)var48));
      this.Ҥ = new WeakHashMap<>();
      BooleanSetting var10000 = e<"n">(this, 7106727186190656353L, var1);
      int var8 = 1;
      Setting[] var3 = new Setting[2];
      var8 = (boolean)1;
      var8 = 3 ^ 3;
      int var31 = 1;
      var3[var8] = e<"n">(this, 7111173295172860475L, var1);
      var31 = 3 & 5;
      var3[3 & 5] = e<"n">(this, 7103553759163821328L, var1);
      e<"ð">(var10000, var3, 7108818960451511506L, var1);
      int var4 = d<"g">(302, 9060278617642974254L ^ var1);
      int var11 = 1;
      Setting[] var5 = new Setting[var4];
      var11 = (boolean)1;
      var11 = 5 >> 3;
      int var33 = 1;
      var5[var11] = e<"n">(this, 7110983791795787333L, var1);
      var33 = 5 >> 2;
      var5[5 >> 2] = e<"n">(this, 7107308181428424982L, var1);
      boolean var35 = true;
      var5[2] = e<"n">(this, 7110138755567912448L, var1);
      var35 = true;
      var5[3] = e<"n">(this, 7107741536932949864L, var1);
      var35 = true;
      var5[4] = e<"n">(this, 7107857839922608730L, var1);
      var35 = true;
      var5[5] = e<"n">(this, 7106727186190656353L, var1);
      var11 = d<"g">(30993, 8109087921783587856L ^ var1);
      var35 = true;
      var5[var11] = e<"n">(this, 7103958371622006322L, var1);
      e<"ð">(this, var5, 7109624883393362394L, var1);
   }

   @Subscribe(
      stage = Stage.PRE
   )
   private void ˡ(C_D027E0 var1) {
      long var2 = a ^ 50951107885316L;
      long var10001 = 4670699477411531643L;
      long var10002 = 4676981562865933320L;
      IMixinMultiPlayerGameMode var4 = (IMixinMultiPlayerGameMode)Globals.mc.field_1761;
      var10002 = 4678310440489324904L;
      float var5 = var4.getDestroyProgress();
      var10002 = 4674972136098499380L;
      this.М = var5;
   }

   static {
      b();
      long var11 = a ^ 102591305032231L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)((int)(var11 << var14 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[15];
      int var18 = 0;
      String var17 = "½\u0089å\\#¤mÆ\u009dÑ¶YÁ\u0011Áá/\u0084éMh\u009f\"\u0091\u0018äE\u0014=ås´[×\u0004G]VlÑI$)«µ^ô;!(Ò-EMtã\u009a\u0081LäÂØVÐá \u001biáÄ\u0002ÖvCãë\" Á±\n(5dø\u00808öxú \\JÁ\u0082¹9ó~dõ\u0091ÙûÙmõ\u0095«¯l¶\u0010ö\"\u0099áï3\u008fÓYí\u0010\u008c¹>\u0081õû\u0002¹\u009e þ°ÏJ\u0003F\u0010H|8\u0099UíÇïg¤|g\u0080°Ër\u0010þu\u009dï øÇõ®ÌÙõ\u0004\u009fðe Äå.!\u009eÑ\u001abÝ;\u0095\u000b>\u0013¬=á\u008fÓÿ*\u008aöjú]NMð\u0098È\u0000\u00107ðÂ\u0080A¿\u0018Üf®fZÉ\u001c=Ð \u0015¶õQ\u008e±;îÀöM¼ûp\"Ût#ûà~94Wö'kýDé/Æ r0&¬7Î\u0089ax.\u0082Ö\u001cW\u0096L\f1i\u0016Í\u0084ß\u0099\u009e&sz\u00ad\u009c@7\u0010\u007f»'\u0094ãxÁ\u0095t¾H¤©\u0086â\u008bH\t\u007f.KÚ\u001b\u001cÑÞ\u0000ävÔxæqN%\u0086å\u009e\u0093\u0080^³\u007f*¬f¾L`ÙO;I,!C²½N\u0082¶Ð\u001eG\u0002õ¤\u000b¦l\u009dñãº\u000e@ß?ÐMc382\u000eU_ê\u001d";
      int var19 = "½\u0089å\\#¤mÆ\u009dÑ¶YÁ\u0011Áá/\u0084éMh\u009f\"\u0091\u0018äE\u0014=ås´[×\u0004G]VlÑI$)«µ^ô;!(Ò-EMtã\u009a\u0081LäÂØVÐá \u001biáÄ\u0002ÖvCãë\" Á±\n(5dø\u00808öxú \\JÁ\u0082¹9ó~dõ\u0091ÙûÙmõ\u0095«¯l¶\u0010ö\"\u0099áï3\u008fÓYí\u0010\u008c¹>\u0081õû\u0002¹\u009e þ°ÏJ\u0003F\u0010H|8\u0099UíÇïg¤|g\u0080°Ër\u0010þu\u009dï øÇõ®ÌÙõ\u0004\u009fðe Äå.!\u009eÑ\u001abÝ;\u0095\u000b>\u0013¬=á\u008fÓÿ*\u008aöjú]NMð\u0098È\u0000\u00107ðÂ\u0080A¿\u0018Üf®fZÉ\u001c=Ð \u0015¶õQ\u008e±;îÀöM¼ûp\"Ût#ûà~94Wö'kýDé/Æ r0&¬7Î\u0089ax.\u0082Ö\u001cW\u0096L\f1i\u0016Í\u0084ß\u0099\u009e&sz\u00ad\u009c@7\u0010\u007f»'\u0094ãxÁ\u0095t¾H¤©\u0086â\u008bH\t\u007f.KÚ\u001b\u001cÑÞ\u0000ävÔxæqN%\u0086å\u009e\u0093\u0080^³\u007f*¬f¾L`ÙO;I,!C²½N\u0082¶Ð\u001eG\u0002õ¤\u000b¦l\u009dñãº\u000e@ß?ÐMc382\u000eU_ê\u001d"
         .length();
      char var16 = 24;
      int var24 = -1;

      label54:
      while (true) {
         String var25 = var17.substring(++var24, var24 + var16);
         int var10001 = -1;

         while (true) {
            byte[] var21 = var13.doFinal(var25.getBytes("ISO-8859-1"));
            String var36 = a(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var36;
                  if ((var24 += var16) >= var19) {
                     b = var20;
                     c = new String[15];
                     j = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var11 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[4];
                     int var3 = 0;
                     String var4 = "\u009c$×b©ß2Õ\u0018\u000f¥\u008a0\u008cÆ÷";
                     int var5 = "\u009c$×b©ß2Õ\u0018\u000f¥\u008a0\u008cÆ÷".length();
                     byte var2 = 0;

                     label36:
                     while (true) {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        long[] var28 = var6;
                        var10001 = var3++;
                        long var40 = ((long)var7[0] & 255L) << 56
                           | ((long)var7[1] & 255L) << 48
                           | ((long)var7[2] & 255L) << 40
                           | ((long)var7[3] & 255L) << 32
                           | ((long)var7[4] & 255L) << 24
                           | ((long)var7[5] & 255L) << 16
                           | ((long)var7[6] & 255L) << 8
                           | (long)var7[7] & 255L;
                        byte var43 = -1;

                        while (true) {
                           long var8 = var40;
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
                           long var45 = ((long)var10[0] & 255L) << 56
                              | ((long)var10[1] & 255L) << 48
                              | ((long)var10[2] & 255L) << 40
                              | ((long)var10[3] & 255L) << 32
                              | ((long)var10[4] & 255L) << 24
                              | ((long)var10[5] & 255L) << 16
                              | ((long)var10[6] & 255L) << 8
                              | (long)var10[7] & 255L;
                           switch (var43) {
                              case 0:
                                 var28[var10001] = var45;
                                 if (var2 >= var5) {
                                    g = var6;
                                    i = new Integer[4];
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var45;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "\u0005Òy\u0097\u0085u\u001c\u0083\u009adEB¢2\u0007.";
                                 var5 = "\u0005Òy\u0097\u0085u\u001c\u0083\u009adEB¢2\u0007.".length();
                                 var2 = 0;
                           }

                           byte var34 = var2;
                           var2 += 8;
                           var7 = var4.substring(var34, var2).getBytes("ISO-8859-1");
                           var28 = var6;
                           var10001 = var3++;
                           var40 = ((long)var7[0] & 255L) << 56
                              | ((long)var7[1] & 255L) << 48
                              | ((long)var7[2] & 255L) << 40
                              | ((long)var7[3] & 255L) << 32
                              | ((long)var7[4] & 255L) << 24
                              | ((long)var7[5] & 255L) << 16
                              | ((long)var7[6] & 255L) << 8
                              | (long)var7[7] & 255L;
                           var43 = 0;
                        }
                     }
                  }

                  var16 = var17.charAt(var24);
                  break;
               default:
                  var20[var18++] = var36;
                  if ((var24 += var16) < var19) {
                     var16 = var17.charAt(var24);
                     continue label54;
                  }

                  var17 = "\u0016í{¤BÙ¿ âÈzL\u009ep\u0089-\u0084G\u0004§\u001eXn\u009c\u0007~åY·Sç.(CôÄl¤°¥e\u00ad#Äu·\u0014~¦\u0017î\u0090$ö{Þj\u0013[7áºÃ\u009a\u008e\u0088Ï\u008eÒ®Äk\u0083";
                  var19 = "\u0016í{¤BÙ¿ âÈzL\u009ep\u0089-\u0084G\u0004§\u001eXn\u009c\u0007~åY·Sç.(CôÄl¤°¥e\u00ad#Äu·\u0014~¦\u0017î\u0090$ö{Þj\u0013[7áºÃ\u009a\u008e\u0088Ï\u008eÒ®Äk\u0083"
                     .length();
                  var16 = ' ';
                  var24 = -1;
            }

            var25 = var17.substring(++var24, var24 + var16);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 2382;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_8E1CE6", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_8E1CE6" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 24500;
      if (i[var3] == null) {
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
         long var5 = g[var3];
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
         Object[] var9 = (Object[])j.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               j.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("org/rusherhack/client/impl/Module_8E1CE6", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         i[var3] = var15;
      }

      return i[var3];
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_8E1CE6" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int C(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (l[var4] != null) {
         return var4;
      } else {
         Object var5 = k[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 25;
               case 1 -> 18;
               case 2 -> 51;
               case 3 -> 39;
               case 4 -> 12;
               case 5 -> 49;
               case 6 -> 23;
               case 7 -> 2;
               case 8 -> 13;
               case 9 -> 59;
               case 10 -> 28;
               case 11 -> 29;
               case 12 -> 9;
               case 13 -> 61;
               case 14 -> 53;
               case 15 -> 45;
               case 16 -> 15;
               case 17 -> 21;
               case 18 -> 17;
               case 19 -> 0;
               case 20 -> 60;
               case 21 -> 34;
               case 22 -> 48;
               case 23 -> 27;
               case 24 -> 5;
               case 25 -> 38;
               case 26 -> 46;
               case 27 -> 36;
               case 28 -> 7;
               case 29 -> 3;
               case 30 -> 35;
               case 31 -> 32;
               case 32 -> 56;
               case 33 -> 57;
               case 34 -> 4;
               case 35 -> 8;
               case 36 -> 11;
               case 37 -> 14;
               case 38 -> 44;
               case 39 -> 42;
               case 40 -> 55;
               case 41 -> 20;
               case 42 -> 31;
               case 43 -> 54;
               case 44 -> 30;
               case 45 -> 50;
               case 46 -> 63;
               case 47 -> 62;
               case 48 -> 16;
               case 49 -> 1;
               case 50 -> 41;
               case 51 -> 58;
               case 52 -> 52;
               case 53 -> 6;
               case 54 -> 26;
               case 55 -> 10;
               case 56 -> 19;
               case 57 -> 33;
               case 58 -> 22;
               case 59 -> 47;
               case 60 -> 37;
               case 61 -> 43;
               case 62 -> 40;
               default -> 24;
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

            l[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      k[0] = "ju62:)vo4n =fl\u007f\u007f$5`i%2!1uk\u007fĺ";
      k[1] = float.class;
      l[1] = "java/lang/Float";
      k[2] = "\b+*b``\u00141(>zt\u00042c/~|\u000279bse\u000ew,/qp\u0014*\">a;\u00045$)|aI\u0010\u0000%j|\t\u00148 f|75,5wg 8 )_z\u0003<";
      k[3] = "%g,9+7%g;e'8?,;{'-8]k&v";
      k[4] = "Dn,O,YDn;\u0013 V^%;\r CYTnRw";
      k[5] = "N.M\u0012\u001f}R4ON\u0005iB7\u0004_\u0001aD2^\u0012\fxHrmP\u0002j@0Y";
      k[6] = " #/B\u0019| #8\u001e\u0015s:h8\u0000\u0015f=\u0019jYE";
      k[7] = "~Yz7)8bCxk3,r@3z4?t\u0005n|/9xEz7\u001e#dFN|/9xEz";
      k[8] = "2\u001b5yH@.\u00017%RT>\u0002|4UG8G!2NA4\u00075yiP)\u001d;9]";
      k[9] = "aR\u0011\u0014(|j]\u0000[IraV\u0004\u0001";
      k[10] = "\u001f4i$\n\u0004\u0003.kx\u0010\u0010\u0013- i\u0014\u0018\u0015(z$\u0011\u001c\u0000* Ҙ";
      k[11] = "T<n1wxT<ym{wNwys{bI\u0006,,\"";
      k[12] = "Y[1w\u000e(Y[&+\u0002'C\u0010&5\u00022DawjPy";
      k[13] = boolean.class;
      l[13] = "java/lang/Boolean";
      k[14] = "/`^\u007fVt1hD05`5%mp\fs<";
      k[15] = ".^=\u007f\rG0V'0tW%T\u0003\u007fPZ\t^;";
      k[16] = "L.\u0001ShwL.\u0016\u000fdxVe\u0016\u0011dmQ\u0014BI3";
      k[17] = int.class;
      l[17] = "java/lang/Integer";
      k[18] = "\u0002\u0019R \u001bZ\u001e\u0003P|\u0001N\u000e\u0000\u001bm\u0005F\b\u0005A \b_\u0004EPx\fA\u0019\u0018\u001b|\fA\t\u000eG ,Y\b\u0005A\\\fA\t\u000eG";
      k[19] = "+\u0003u\u0000?R7\u0019w\\%F'\u001a<M!N!\u001ff\u0000,W-_`K#C!\u0003<g\u001fB*\u0015w\\(Uw5";
      k[20] = void.class;
      l[20] = "java/lang/Void";
      k[21] = "\u0016z\u0015-%n\n`\u0017q?z\u001ac\\`8i\u001c&\u0007w>w\n&?b#s,|\u001bo$";
      k[22] = double.class;
      l[22] = "java/lang/Double";
      k[23] = "OR[#\u001f\u0018D]Jlx\u001aQVJ'C";
      k[24] = "5u\u0014]\u001a~1h\u0014L\u0007~rg[[\u0000b(hV\u0006\u001bu6dY\\\u00079\u0013cPM\u0017c\u000fdN";
      k[25] = "7;X\u000fzV3&X\u001egVp)\u0017\t`J*&\u001aT{]4*\u0015\u000eg\u0011\u0011-\u001c\u001fwK\u0017;\u0013\buK1=";
      k[26] = ".\u000f4\b3Z2\u00156T)N\"\u0016}E-F$\u0013'\b _(S C5[(\u00134\b\u0002@-\u0012!u$[5\u0014=A";
      k[27] = "C&]DQ4C&J\u0018];YmJ\u0006].^\u001c\u001a[\u0005l";
      k[28] = "/5\u007f\u000ez\u00071=eA\u001d\u0006 &h\u001b;\u0000";
      k[29] = "F$F`k<Z>D<q(J=\u000f-u L8U`x9@x@-z,Z%N<jg[3O*|;\u0007\u001fl'a G\u001aD8|%{3O*|;L$";
      k[30] = "}7in\u0011*y*i\u007f\f*:%&h\u000b6`*+5\u0016-`0iR\u00117&\f%q\u001a `\u000e&k";
      k[31] = "0}\u000bT*.,g\t\b0:<dB\u00197):!\u001f\u001f,/6a\u000bT\u001a40c\t\u001b6\b:{\u0018\u00136<";
      k[32] = "\u0018.\u0003t\u001b%\u0013!\u0012;w&\u001d#\u0010t[";
      k[33] = "9CVb\u001e\\%YT>\u0004H5Z\u001f/\u0000@3_Eb\rY?\u001fT:\tG\"B\u001f>\tG2TCb)_3_E\u001e\tG2TC\u007f(";
      k[34] = "@k=xb|Kd,7\n|Ek?";
      k[35] = "7zfg\u001cg7zq;\u0010h-1q%\u0010}*@&|I9";
      k[36] = "\u001b@W#97\u001f]W2$7\\R\u0018%#+\u0006]\u0015x>0\u0006GW\u001f9*@{\u001b<2=\u0006y\u0018&s\u001b\u001c@\u000b/";
      k[37] = "mk48svmk#d\u007fyw #z\u007flpQw /";
      k[38] = "\n*\t\u000f~\u0018\u00160\u000bSd\f\u00063@B`\u0004\u00006\u001a\u000fe\u0000\u00154@͑";
      k[39] = "0\u000eIl\t.;\u0001X#t6(\u0006Qj";
      k[40] = "j*aIwFv0c\u0015mRf3(\u0004jA`vu\u0002qGl6aIKFh:c\u0015VVq,o\tb";
      k[41] = ">D[\u001f7y#Q\u0003=vt;W";
      k[42] = "E.5\u0004?\u0018Y47X%\fI7|I!\u0004O2&\u0004,\u001dCr4O,\u0019_.7\u0004 \u0002N)>Oc E8'F(.K(7M\"\u001fS";
      k[43] = "3\u0017,X{i\u001a.0By5\u0000: A2$\u0007)&\u0004o\"\u001c/*D{i;>7^u)\u000f`";
      k[44] = "\u0010\u0007\u000b,zR\f\u001d\tp`F\u001c\u001eBadN\u001a\u001b\u0018,aJ\u000f\u0019BpmI\u001b\u0010\u001e,ԩ";
      k[45] = "<H\u0004W:l R\u0006\u000b x0QM\u001a'k6\u0014\u0016\r!u \u00145\u001c:j:U\r";
      k[46] = "2\u001fw\u0015i_,\u0017mZ!_6\u001du\u001d(Dv<n\u001b+O9\u0010R\u00017Z4\u0017d\u0006";
      k[47] = ",jxC\u0017)0pz\u001f\r= s1\u000e\t5&vkC\u0004,*6y\b\u0004(6jzC\b3'ms\bK\u0011,|j\u0001\u0000";
      k[48] = "<f\u000f.\u0017y\u0015_\u00134\u0015%\u000fK\u00037^4\bX\u0005r\u00032\u0013^\t2\u0017y4O\u0014(\u00199\u0000\u0011";
      k[49] = "\\2i\u001c\u000e/@(k@\u0014;P+ Q\u0013(Vn{F\u00156@nM]\u00105A\u0015z[\u0010)";
      k[50] = "mIY)JssACf7cs";
      k[51] = "\u000f\u001240\u0015;\u0011\u001a.\u007f];\u000b\u001068T K#04_'\u0006\u001264";
      k[52] = "-P9&)V-P.z%Y7\u001b.d%L0j\u007f<s";
      k[53] = ":\u0000\u0013?z;:\u0000\u0004cv4 K\u0004}v!':U$.";
      k[54] = "7!\u0002K\u0003-7!\u0015\u0017\u000f\"-j\u0015\t\u000f7*\u001bDS[";
      k[55] = "q$\u001bfM3z+\n).>o-";
      k[56] = "M9\u0018KkiQ#\u001a\u0017q}A Q\u0006uuG%\u000bKpqR'Qǵ";
      k[57] = "7*7Mg,7* \u0011k#-a \u000fk6*\u0010qU2u";
      k[58] = "59N[\u0005959Y\u0007\t6/rY\u0019\t#(\u0003\b@Qt80[\u0006\u001b\u000fij\n";
      k[59] = "\u001e\u0004VrO\u0006\u0002\u001eT.U\u0012\u0012\u001d\u001f?Q\u001a\u0014\u0018ErT\u001e\u0001\u001a\u001fƐ";
      k[60] = "$\"\u0005\u001a]f$\"\u0012FQi>i\u0012XQ|9\u0018@\r\u0002=";
      k[61] = "+MBTC!7W@\bY5'T\u000b\u0019]=!QQTP$-\u0011C\u001fP 1M@T\\; JI\u001f\u001f\u0000+XB\u0016T5&S@7^01S@";
      k[62] = "JS\u0002(k{HP\u001c(\nhNK|,wyS[\r.xx\u00187BotwOF@`u<#";
      k[63] = "\u0012!r)\u0004BG6z'e\u001a\u0015:s2\t(Ex)ee\u0014C-p:\u0005\u0018\u0016<#U";
      k[64] = "\u0011R\u0011.:T\u0000_\u0000/V`;f=\u0011-V\u0000\u0010\u0017n<[\u0011\u0011";
      k[65] = "R;\"!\u0014>\u000589cu=X/RuNjE?#v\u000b=ZC";
      k[66] = "&po&\u0016}9&v+*l.3c7Rj,&r *c4ug=Fa4v2MDqr&~!Fqqs\u000e#V7!?b!V4tO`1\u0010d8#b1\u00131H";
      k[67] = "BM%!\u0013.\u0002F(5c%\u0013Q\u00149\t\u0017\u0012A3%\u0005#\u0004=?$\u000evE[\u007f/\u00017\u007fPt~\u00180\u000eS1)\u0007L";
      k[68] = "a\u0016ff\u0007:r\u00061a9zg\u0012qh~j\u000e\u001d7nZkn\u0011b\u007f\t\u0004a\u0016ff\u0007:r\u00061a9";
      k[69] = "{(08Q/;#=,!\"+$\u00044E0+Xd _=*)f/^vF";
      k[70] = "K(8X\u0012\u0016\fo;[\u0007q\u0017s:)\u0018\rH{,E\u001a\rK.\\G\nK\u001bb0E\nHN\u00122UL\u0018\u0002~0UOMr";
      k[71] = "\u00009B\u007fTBM4\u001d|2Ǆ}3\u00169I\u0015\u00143\u0013hW(\u0007s\u0017y\u000fA\u0007vFg2";
      k[72] = "\u001cC )\"-\u0002T,'K)\u0010G\u00112/;\u0010a\u0000\u0011K-FP,4+!\u0013A\u007f[";
      k[73] = "\u0011!\f\t\u0007yOwQ\u0003;o\u001faz^@|\bzGR]o8yQXX{ry\rAY~\faTMK\u0000";
      k[74] = "Qh0kO\\\rt49#\t\n|n8t^T/3T\u0018\b[+k5M\\P(";
      k[75] = "O79_\u0016\u001d\u0013+=\rzH\u0014#g\f-\u001fK~<`E_\r%o[\u0015_\u0010t";
      k[76] = "\u0004\u000fZ\u0015VBP\rPL\u001b>ԓ4AF\u001e[YE@\u001a\t\u0002";
      k[77] = "\u0013>Hw\u0006V\u0011~X\u0006\u00139M~\u0004<\u000f\tB9D`";
      k[78] = "\u0016]\u0007\u0000b\u0003L\nA\u000b{sA\u0004W\u0001r$\u0016^\u0004[\u001eJ\u0017X_\u0019n\u0010@\u001eT\u0000";
      k[79] = "D\u0017\u001f^Q\u001c\u0017\u0011IFWz\u0018CRC\t\u0016*\u0017\u0016\u001cUzD\u0017\\O_\u0014\u001cH\\J\u0013z";
      k[80] = ";6^>Z\u000e#oR,$\u00119q\u0016\u001bN\u00122fP\u0011B\f%|w1Xp?=K;\u001f\f#4E?$";
      k[81] = "J=^qX\u0017W(W4c\u001dH>K`\n\u0011q0Kp\u000ew\u001e?^0\u000e\u0015C4P`c";
      k[82] = "eOfx/Gg\u000fv\tȋ(?L{{=C![wu";
      k[83] = "\u0015u@\u00133\u001c\u0017v^\u0013R\u0018\u0001m>\u0017/\u001e\f}O\u0015 \u001fG\u0011\u0000T,\u0010\u0010`\u0002[-[|/CW\"\f\r-LVi`";
      k[84] = "lKrW'U`\u0001<FK@g\u000fVS-Cg\taDKCr\u00035_%\u0014q\u0018w>";
      k[85] = "wtq(!ku4aYȒ\u0004q6d'1yrv9!";
      k[86] = "w\u0015,c+euU<\u0012ф\nu\u0007>qj2}\tdh";
      k[87] = "\u0001yI}#*Z Ez\u00194\\e\u0014~u\u0006\b!N'\"QZ\"\u001fzv1Vw\u000e)\u0019";
      k[88] = "|p\\g|2$/\\b0\\ $Rk*0\u0012p\u0016;|\\|u\u001ei$c+3\u0014j=\\(r\u0014p1-+7CoM";
      k[89] = "\rzM#T\u001f\u00010\u000328\n\u0006>v#D\u001f\n2h6Q\u000e\bBT3QYV:IzUXk";
      k[90] = "De\u0005_=^^e\rACQQ$\"I'CQXB]=NP)@R<\u0005<";
      k[91] = "2\u000bup&\u000f/\u001e|5\u001d\u0011>\u000byaZ\u0001W^b} \u00025\u0003ispo2\u000bup&\u000f/\u001e|5\u001d";
      k[92] = "7+EQ555kU ӢZe4I\u001a/&g7W\u001a";
      k[93] = "{qF7\u0012Sy1VF\u009f<%1\n|\u001b\f*vJ ";
      k[94] = "ap)s[\u0019p`*?cS\u001fdmt\u0018Bvdh%\u0006\u007fe$l4^\u0016e!=*c";
      k[95] = "\u0018_\u0003\u001f(~KYU\u0007.\u0018D\u000bN\u0002ptv_\nR.\u0018O\u001a\b\u000bgtM\u001a\u000b^\u0017v]\\[\u0012{t]_\u000ebyd\u001b\u000fB\u000e{d\u0018Z2\fk\"H\u0016^\u000ek!\u001df\\\u001e-qQ\n^\u001e.$!\bNX~hM\nN[+\u0018\u0018_@\u000e&v@\u0000@\u000bj\u0018";
      k[96] = "qP#~_Rs\u00103\u000fϕ=/\u0010o5V\r W/i";
      k[97] = "E\u00055yk;\u001dZ5|'U\u0019Q;u=9+\u0005~,bUMZ6(77\u0010Q8xZ";
      k[98] = "_L\u0004&^o]\f\u0014WՓ\u0000\u001f[\u000f2Aq\u001e\u0007\u0018k";
      k[99] = "\u0013,|;\b\u0002\u0015n`y7\f\u0010prxi\u000b\u0010jv\u0004\u000e\u000b\u0014t!<\u0006\u0005Nm\u001b";
      k[100] = ";U>I[\b!U6W%\u0007.\u0014\u0004[Th,\b-U\u001bV?\u0018zR%";
      k[101] = "n0V=Wb: N;fmh3wl\u001c~d&KY\u0007if4/<\u000fbfu\u00174\u00018\u007fO";
      k[102] = "*#.T\u0000\u0012} 5\u0016a\u0007+'\u0012\u0000\u0019\u0000&\u00073\u0016\u001d|w=/P\f\u001e*6!\u0000a\u0011}a%\u0011\u0010\u001286:m";
      k[103] = "%\u0014p%xbfSca\u0011tq\u0016Qrjgf\rlGk|s\u0010pdj\u001b%\u0003}|+#-\r'e\u0011";
      k[104] = "^6xM\u0019p\u0005otJ#n\u0003*%NO\\Wn\u007f\u0017\u001b\u000b\u0005m.JLk\t8?\u0019#";
      k[105] = "t[\u001bd=\u0012(G\u001f6QG/OE7\u0006\u0010q\u0018\u001d[;N/^@fnY'P";
      k[106] = "\u0004I\u0005C\u0017p\u0007\tXE|bT\f.\\\u0007u]\u0019\u0013c\u0015iD\u001dbGF6BM\u000bGCg\\p";
      k[107] = "gRaXn\u007f{[o\\Ub{\u000f|V)d}bfPob`\u0002cY/`\u0007";
      k[108] = "cnI=\u007f\u001da.YLɗr9mT>m\u0019'zX0";
      k[109] = "9( \u0005x\u000be\"\"\u000e\u0001`Z\u0005\u0010=J;9( \u0005x\u000be\"\"\u000e";
      k[110] = "bG\u0016Q'McE\u001fVFXnG\u0010T*j:\u0000A\u0002\u007f=3[MW|Fh\u0002APF";
      k[111] = "t_(c\u0006\u000bsB.!:\\{^,\u001a\u0004Gh^<k\u0006Hi\u0015P";
      k[112] = "&pH\u0013\u0005dzzJ\u0018|\u0015_Cc7 T&pH\u0013\u0005dzzJ\u0018";
      k[113] = "\u000egQ\u000f\u0019a\u0001 \u0011Sk*\u0006 1T\u00100\u0001=\u000bT\u0017 k#\u0001W\u0019n\u000b0\u0000MWQ\u000egQ\u000f\u0019a\u0001 \u0011Sk";
      k[114] = "_#\u0000> \u0010\f%V&&v\u0003wM#x\u001a1#\ts%v_#C/.\u0018\u0007|C*bv_#C/.\u0018\u0007|C*bv_\"\f&c\u0006\u0005uJ-zv_#C/.\u0018\u0007|C*bv";
      k[115] = "(\u0005|(`]\u007f\u0003;6^[t\u0005\u0000;/4'\u0004=&2E%\u000b<m^";
      k[116] = "2\u0011;op\t5K~u\u000bH \u001b#rw_7//uwS+\u001b9\t{R Nxo;Y/\u000fBd0\b6\b3gu_)t";
      k[117] = "R\u0000YC\u0011vP@I2˱\u0019Y\u001b\u0016VPb\u0002B\u001aQjrR\u0010H]\n~\u0007\u0001\u001b2\u0001\"\u0002\u0018DR\rw\u0013K+\\\u0016#\u0000\u000bG^\u0016 U{\u001aT\u001b$\u0004\u0019G_\u0015tiJMCWt\u000b\u0017FM\u0007\u0019X\u001dZ\u000f\u0007{\u0005\u0016T_j&\r\u0017RKZz\u0007\u0015Y2\u0006a\u0019BJ\\Qb\u0002\u0000+_Q#\u0012\u0007Z\\\u0014t\r{";
      k[118] = "\u001cOJLiv\u001bRL\u000eU'\u0017EtX%;~\u000fTDh*\u001cR_J8G";
      k[119] = ";\u0012b}u*g\u0018`v\f[Bv1``c}Fmjbh";
      k[120] = "-\u0007ZEzn\"\fYN\u0002n1\u001bSAoU2~FN>-1\u0000_^sy\\ORN?y>\u0012Y@o\u0014";
      k[121] = "'\u0013\u0013D**p\u0010\b\u0006K(1\u0002\u001c7,4K[\u0003@/~0\u0000ZL(Dz\r\u0012@&&'\u0006\u001c\u0010Ku-\u001a^\u0010)(&\u0014\u000e} \u007f \b\f\u001d,*1[c\u0010p~0\u0017\u0012\u00135)/k";
      k[122] = "KSw@\u001d0\u001cPl\u0002|2]Bx\"\u001c7_F\u0007@E,K\u001ai\u0018\u001a,NV\u0007\u0017\u0000dN[k\u0015\u0000g\u001b+i\u0005F7WGk\u0005Eb'E{C\u0015.KG{@@^\u0016MvD\u0011<KFx\u0014|oAZ:\u0014\u001e2JTjy\u0017eLHh\u0019\u001b0]\u001b\u0007\u0014Gd\\Wv\u0017\u00023C+";
      k[123] = "\u0005\u0003|kH`\u001dZpy6q\fD\u000eb\ru\u0002WnnXdQ80tHn\rI2{I%a";
      k[124] = "\u0012b\\g\u001eHBbA6r\u0016@gDk\u001e$\u001d \u001e4rCM&@6\t\u0018\u0014*G\fKHSvY7I\f\u0016qI\f";
      k[125] = "\n>h/\u00198\b~x^\u000bW\r&ea\u001b/\u000e,kgbkR:%'\u001ahX4#^";
      k[126] = "j\t9\u0013iY}\f;\u001cPb[/\u001c2\n8j\t9\u0013iY}\f;\u001c";
      k[127] = "N~\u00160r?H<\nrM!@!\fb\n1)|\u0018o.e\u0011t\u001657_N~\u00160r?H<\nrM";
      k[128] = "yk^Y\u001fU-iT\u0000R)ɦP\u0003_IW+-\u0000\u001f\u0014Q";
      k[129] = "ckgcg[ahyc\u0006Jlsc(]Jv\u000fh h]rug+kV\n";
      k[130] = "%F\u001c7(\u001drE\u0007uI\u0019$Q\rhI\u00140WP31\tySQ\u000e$HsE\u0010\u007f'\r$Zl";
      k[131] = "u\u0012\u0010$,c!\u0010\u001a}a\u001fƱ)I } }U\u001d\"wy0";
      k[132] = "\"iql\u000e\u000e )a\u001dϪa|)='\u0007Qsn}{";
      k[133] = "7\r\u001c6V1k\u0011\u0018d:dl\u0019Bem32J\u0017\tC5<K[h\u0003h4\u0019";
      k[134] = "_\u0011`+b\u0002]\u0012~+\u0003\u0015Q\u0013bxb\u0018M6s`\u0003@K\u000bn}rBD\n%\u00112\u0018GHsso\u0013I\u0018\u001e";
      k[135] = "A\u0013\u0005\u0016\u001aO\u0003\u0005\u0012V\u007fԾ8\u000eX\u0012\u0004LQ\u000e]C\u001aq";
      k[136] = "(\u001e?\t\u0017\u0005:\u0011?\u0000~\u0005?\u000bi\u0002\u0006\u0003=\u001ex\u00155\u0003=\u0010~x\u0015_2\u0014k\u0018\u0019\n#G\u0004\u0013E\u000f:\u0018d\u001f\u0010\u001eiwj\u0004D\r)\u001bh\u0004GXY\u001c?\u0013\u001d\u000b9\u0010j\u0002Nd";
      k[137] = "2C \u0014\u001a>!Sw\u0013$m$^#\u0013_\u0000c^4\u0007HqaQ5L$1;Rw\u001aFl0\\'w";
      k[138] = "4:\u001e%5\u0002d:\u0003tY\\f?\u0006)5n1y]rf9;#[*cB`zW-Y\bm2[#;Uf<\u000bN";
      k[139] = "bG=g(\u0011a\u0003`x1!\u001d=[R\u0000e[C<+9@k@xv&Y";
      k[140] = "a\u00194F[\u0000c]qAK;=O6KAW\u000f\u0018t\u0011\u001f\u000bX\u001bwQYB&\u001b(L\u0018\u0000X\u0012*\u0016B\u0001#Is\u001aE;a\u001b8G\u0017U9D8B[;";
      k[141] = "*m|;PTy.bl\nlr(Qb\u000e\u0003w>a\u0005P\nbn`g\r\u0001l>\r";
      k[142] = "2\fR\u001e\u0000\u001c0LBoҸslL\u001eU\tCc\u000b^\t";
      k[143] = "c:Rxv\u007fq5Rq\u001fbh:\u000frgwh>\u000fbn\u001ei.\u00036sax#\u00127\u001fu)8\nf\u007fy|)Y\tdcxl\u0005vunimi";
      k[144] = "k*;\u0002\b+j(2\u0005i>g*=\u0007\u0005\f3mlPY[am6\u0003\u0006;m8'Pi";
      k[145] = "W&p\u000f\u000eB\u000b,r\u0004w55\u001e\u001cI\u0013\u001e\u0011;,\u0015\u0019\u001c\u001a";
      k[146] = "i\u001b\u00114Tw>\u0018\nv5bh\u001f%lStZ\u0002\rqU\u0019<\n\u0001n\u000f!4\u0004[w5t>Y\u001aqDw{\u000e\u0005\r";
      k[147] = "r0b5fu-pcw\u001e`\"N=w$:%uak h";
      k[148] = " \r\rW[2{T\u0001Pa,}\u0011PT\r\u001e)U\n\r]I{V[P\u000e)w\u0003J\u0003a";
   }

   private static Class D(long var0, long var2) {
      Class var5 = null;
      int var4 = C(var0, var2);
      Object var6 = k[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(l[var4]);
            k[var4] = var5;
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
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = l[var4];
         int var7 = var6.indexOf(8);
         Class var8 = D(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = D(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = o(var12, var10, var11);
            if (var13 != null) {
               k[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = p(var14[var15], var10, var11);
                  if (var13 != null) {
                     k[var4] = var13;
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
               var12 = D(696495003538611L, 0L);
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
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = l[var4];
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
               k[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = D(696495003538611L, 0L);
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
                     k[var4] = var19;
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
               var23 = D(696495003538611L, 0L);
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
         if (var8 != 'n' && var8 != 'O' && var8 != 'w' && var8 != 163) {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 240) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'I') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'n') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'O') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'w') {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_8E1CE6" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
