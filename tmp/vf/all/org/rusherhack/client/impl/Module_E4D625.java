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
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_151;
import net.minecraft.class_3965;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.impl.events.game.C_2A19AA;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Module_E4D625 extends ToggleableModule {
   private boolean ҹ;
   private final ColorSetting ǟ;
   public static Module_E4D625 D;
   private long Ϥ;
   private class_3965 ɐ;
   private final BooleanSetting Ư;
   private final BooleanSetting ϝ;
   private class_3965 e;
   private class_1268 V;
   private static final long a = C_D10D50.a(-1107169805958807815L, -2743147401351283190L, MethodHandles.lookup().lookupClass()).a(273727057316877L);
   private static final String[] b;
   private static final String[] c;
   private static final Map f = new HashMap(13);
   private static final long g;
   private static final long i;
   private static final Object[] j = new Object[145];
   private static final String[] k = new String[145];

   @Subscribe
   private void ώ(C_2A19AA param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_E4D625.a J
      // 003: ldc2_w 52840256255282
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 1387174016819683132
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_69A968.ʰ ()[Ljava/lang/String;
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: ldc2_w 1388235349654412945
      // 01a: lload 2
      // 01b: pop2
      // 01c: pop2
      // 01d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 020: aload 4
      // 022: ifnull 173
      // 025: ldc2_w 1402422799768828290
      // 028: lload 2
      // 029: pop2
      // 02a: pop2
      // 02b: getfield net/minecraft/class_310.field_1765 Lnet/minecraft/class_239;
      // 02e: ifnull 149
      // 031: goto 041
      // 034: ldc2_w 1400950373607300596
      // 037: lload 2
      // 038: pop2
      // 039: pop2
      // 03a: checkcast net/minecraft/class_151
      // 03d: invokestatic org/rusherhack/client/impl/Module_E4D625.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 040: athrow
      // 041: ldc2_w 1388235349654412945
      // 044: lload 2
      // 045: pop2
      // 046: pop2
      // 047: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 04a: aload 4
      // 04c: ifnull 173
      // 04f: goto 05f
      // 052: ldc2_w 1400950373607300596
      // 055: lload 2
      // 056: pop2
      // 057: pop2
      // 058: checkcast net/minecraft/class_151
      // 05b: invokestatic org/rusherhack/client/impl/Module_E4D625.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 05e: athrow
      // 05f: ldc2_w 1402422799768828290
      // 062: lload 2
      // 063: pop2
      // 064: pop2
      // 065: getfield net/minecraft/class_310.field_1765 Lnet/minecraft/class_239;
      // 068: ldc2_w 1387304854900673542
      // 06b: lload 2
      // 06c: pop2
      // 06d: pop2
      // 06e: invokevirtual net/minecraft/class_239.method_17783 ()Lnet/minecraft/class_239$class_240;
      // 071: ldc2_w 1404564394477790793
      // 074: lload 2
      // 075: pop2
      // 076: pop2
      // 077: getstatic net/minecraft/class_239$class_240.field_1333 Lnet/minecraft/class_239$class_240;
      // 07a: if_acmpeq 149
      // 07d: goto 08d
      // 080: ldc2_w 1400950373607300596
      // 083: lload 2
      // 084: pop2
      // 085: pop2
      // 086: checkcast net/minecraft/class_151
      // 089: invokestatic org/rusherhack/client/impl/Module_E4D625.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 08c: athrow
      // 08d: aload 1
      // 08e: aload 4
      // 090: ifnull 13e
      // 093: goto 0a3
      // 096: ldc2_w 1400950373607300596
      // 099: lload 2
      // 09a: pop2
      // 09b: pop2
      // 09c: checkcast net/minecraft/class_151
      // 09f: invokestatic org/rusherhack/client/impl/Module_E4D625.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0a2: athrow
      // 0a3: ldc2_w 1401934330880079803
      // 0a6: lload 2
      // 0a7: pop2
      // 0a8: pop2
      // 0a9: getfield org/rusherhack/client/impl/Module_E4D625.e Lnet/minecraft/class_3965;
      // 0ac: ifnull 13d
      // 0af: goto 0bf
      // 0b2: ldc2_w 1400950373607300596
      // 0b5: lload 2
      // 0b6: pop2
      // 0b7: pop2
      // 0b8: checkcast net/minecraft/class_151
      // 0bb: invokestatic org/rusherhack/client/impl/Module_E4D625.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0be: athrow
      // 0bf: ldc2_w 1388235349654412945
      // 0c2: lload 2
      // 0c3: pop2
      // 0c4: pop2
      // 0c5: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0c8: ldc2_w 1402422799768828290
      // 0cb: lload 2
      // 0cc: pop2
      // 0cd: pop2
      // 0ce: getfield net/minecraft/class_310.field_1765 Lnet/minecraft/class_239;
      // 0d1: dup
      // 0d2: astore 6
      // 0d4: aload 4
      // 0d6: ifnull 101
      // 0d9: instanceof net/minecraft/class_3965
      // 0dc: ifeq 13d
      // 0df: goto 0ef
      // 0e2: ldc2_w 1400950373607300596
      // 0e5: lload 2
      // 0e6: pop2
      // 0e7: pop2
      // 0e8: checkcast net/minecraft/class_151
      // 0eb: invokestatic org/rusherhack/client/impl/Module_E4D625.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ee: athrow
      // 0ef: aload 6
      // 0f1: goto 101
      // 0f4: ldc2_w 1400950373607300596
      // 0f7: lload 2
      // 0f8: pop2
      // 0f9: pop2
      // 0fa: checkcast net/minecraft/class_151
      // 0fd: invokestatic org/rusherhack/client/impl/Module_E4D625.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 100: athrow
      // 101: checkcast net/minecraft/class_3965
      // 104: dup
      // 105: astore 5
      // 107: ldc2_w 1388179062483022145
      // 10a: lload 2
      // 10b: pop2
      // 10c: pop2
      // 10d: invokevirtual net/minecraft/class_3965.method_17777 ()Lnet/minecraft/class_2338;
      // 110: aload 1
      // 111: ldc2_w 1401934330880079803
      // 114: lload 2
      // 115: pop2
      // 116: pop2
      // 117: getfield org/rusherhack/client/impl/Module_E4D625.e Lnet/minecraft/class_3965;
      // 11a: ldc2_w 1388179062483022145
      // 11d: lload 2
      // 11e: pop2
      // 11f: pop2
      // 120: invokevirtual net/minecraft/class_3965.method_17777 ()Lnet/minecraft/class_2338;
      // 123: ldc2_w 1400989701517260985
      // 126: lload 2
      // 127: pop2
      // 128: pop2
      // 129: invokevirtual net/minecraft/class_2382.equals (Ljava/lang/Object;)Z
      // 12c: ifeq 13d
      // 12f: return
      // 130: ldc2_w 1400950373607300596
      // 133: lload 2
      // 134: pop2
      // 135: pop2
      // 136: checkcast net/minecraft/class_151
      // 139: invokestatic org/rusherhack/client/impl/Module_E4D625.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 13c: athrow
      // 13d: aload 1
      // 13e: aconst_null
      // 13f: ldc2_w 1401934330880079803
      // 142: lload 2
      // 143: pop2
      // 144: pop2
      // 145: putfield org/rusherhack/client/impl/Module_E4D625.e Lnet/minecraft/class_3965;
      // 148: return
      // 149: aload 1
      // 14a: aconst_null
      // 14b: dup
      // 14c: aload 1
      // 14d: dup_x1
      // 14e: aconst_null
      // 14f: ldc2_w 1401934330880079803
      // 152: lload 2
      // 153: pop2
      // 154: pop2
      // 155: putfield org/rusherhack/client/impl/Module_E4D625.e Lnet/minecraft/class_3965;
      // 158: ldc2_w 1403540985842458384
      // 15b: lload 2
      // 15c: pop2
      // 15d: pop2
      // 15e: putfield org/rusherhack/client/impl/Module_E4D625.ɐ Lnet/minecraft/class_3965;
      // 161: ldc2_w 1388084978771496480
      // 164: lload 2
      // 165: pop2
      // 166: pop2
      // 167: putfield org/rusherhack/client/impl/Module_E4D625.V Lnet/minecraft/class_1268;
      // 16a: ldc2_w 1388235349654412945
      // 16d: lload 2
      // 16e: pop2
      // 16f: pop2
      // 170: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 173: ldc2_w 1404126732036622033
      // 176: lload 2
      // 177: pop2
      // 178: pop2
      // 179: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 17c: ldc2_w 1387771811101249575
      // 17f: lload 2
      // 180: pop2
      // 181: pop2
      // 182: invokevirtual net/minecraft/class_1309.method_6047 ()Lnet/minecraft/class_1799;
      // 185: ldc2_w 1404914768267280589
      // 188: lload 2
      // 189: pop2
      // 18a: pop2
      // 18b: invokevirtual net/minecraft/class_1799.method_7909 ()Lnet/minecraft/class_1792;
      // 18e: instanceof net/minecraft/class_1747
      // 191: aload 4
      // 193: ifnull 220
      // 196: ifne 1f9
      // 199: goto 1a9
      // 19c: ldc2_w 1400950373607300596
      // 19f: lload 2
      // 1a0: pop2
      // 1a1: pop2
      // 1a2: checkcast net/minecraft/class_151
      // 1a5: invokestatic org/rusherhack/client/impl/Module_E4D625.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1a8: athrow
      // 1a9: ldc2_w 1388235349654412945
      // 1ac: lload 2
      // 1ad: pop2
      // 1ae: pop2
      // 1af: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1b2: ldc2_w 1404126732036622033
      // 1b5: lload 2
      // 1b6: pop2
      // 1b7: pop2
      // 1b8: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 1bb: ldc2_w 1401552690262287662
      // 1be: lload 2
      // 1bf: pop2
      // 1c0: pop2
      // 1c1: invokevirtual net/minecraft/class_1309.method_6079 ()Lnet/minecraft/class_1799;
      // 1c4: ldc2_w 1404914768267280589
      // 1c7: lload 2
      // 1c8: pop2
      // 1c9: pop2
      // 1ca: invokevirtual net/minecraft/class_1799.method_7909 ()Lnet/minecraft/class_1792;
      // 1cd: instanceof net/minecraft/class_1747
      // 1d0: aload 4
      // 1d2: ifnull 220
      // 1d5: goto 1e5
      // 1d8: ldc2_w 1400950373607300596
      // 1db: lload 2
      // 1dc: pop2
      // 1dd: pop2
      // 1de: checkcast net/minecraft/class_151
      // 1e1: invokestatic org/rusherhack/client/impl/Module_E4D625.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1e4: athrow
      // 1e5: ifne 1f9
      // 1e8: goto 1f8
      // 1eb: ldc2_w 1400950373607300596
      // 1ee: lload 2
      // 1ef: pop2
      // 1f0: pop2
      // 1f1: checkcast net/minecraft/class_151
      // 1f4: invokestatic org/rusherhack/client/impl/Module_E4D625.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1f7: athrow
      // 1f8: return
      // 1f9: ldc2_w 1404854911849663553
      // 1fc: lload 2
      // 1fd: pop2
      // 1fe: pop2
      // 1ff: getstatic org/rusherhack/client/impl/Module_76467B.Ų Lorg/rusherhack/client/impl/Module_76467B;
      // 202: aload 4
      // 204: ifnull 24e
      // 207: ldc2_w 1387974175465813848
      // 20a: lload 2
      // 20b: pop2
      // 20c: pop2
      // 20d: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 210: goto 220
      // 213: ldc2_w 1400950373607300596
      // 216: lload 2
      // 217: pop2
      // 218: pop2
      // 219: checkcast net/minecraft/class_151
      // 21c: invokestatic org/rusherhack/client/impl/Module_E4D625.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 21f: athrow
      // 220: ifeq 25e
      // 223: ldc2_w 1404854911849663553
      // 226: lload 2
      // 227: pop2
      // 228: pop2
      // 229: getstatic org/rusherhack/client/impl/Module_76467B.Ų Lorg/rusherhack/client/impl/Module_76467B;
      // 22c: ldc2_w 1404191508677751567
      // 22f: lload 2
      // 230: pop2
      // 231: pop2
      // 232: getfield org/rusherhack/client/impl/Module_76467B.Ҟ Lorg/rusherhack/core/setting/NumberSetting;
      // 235: ldc2_w 1401359959130361816
      // 238: lload 2
      // 239: pop2
      // 23a: pop2
      // 23b: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 23e: goto 24e
      // 241: ldc2_w 1400950373607300596
      // 244: lload 2
      // 245: pop2
      // 246: pop2
      // 247: checkcast net/minecraft/class_151
      // 24a: invokestatic org/rusherhack/client/impl/Module_E4D625.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 24d: athrow
      // 24e: checkcast java/lang/Float
      // 251: ldc2_w 1403621897360681898
      // 254: lload 2
      // 255: pop2
      // 256: pop2
      // 257: invokevirtual java/lang/Float.floatValue ()F
      // 25a: f2d
      // 25b: goto 267
      // 25e: ldc2_w 1403481724835569070
      // 261: lload 2
      // 262: pop2
      // 263: pop2
      // 264: invokestatic org/rusherhack/client/api/utils/PlayerUtils.getBlockReach ()D
      // 267: dstore 5
      // 269: aload 0
      // 26a: ldc2_w 1403381276540015391
      // 26d: lload 2
      // 26e: pop2
      // 26f: pop2
      // 270: invokevirtual org/rusherhack/client/impl/events/game/C_2A19AA.Ш ()F
      // 273: fstore 0
      // 274: ldc2_w 1388235349654412945
      // 277: lload 2
      // 278: pop2
      // 279: pop2
      // 27a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 27d: ldc2_w 1404126732036622033
      // 280: lload 2
      // 281: pop2
      // 282: pop2
      // 283: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 286: fload 0
      // 287: ldc2_w 1401731249874397692
      // 28a: lload 2
      // 28b: pop2
      // 28c: pop2
      // 28d: invokevirtual net/minecraft/class_1297.method_5836 (F)Lnet/minecraft/class_243;
      // 290: astore 7
      // 292: ldc2_w 1388235349654412945
      // 295: lload 2
      // 296: pop2
      // 297: pop2
      // 298: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 29b: ldc2_w 1404126732036622033
      // 29e: lload 2
      // 29f: pop2
      // 2a0: pop2
      // 2a1: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 2a4: fload 0
      // 2a5: ldc2_w 1402111718891131503
      // 2a8: lload 2
      // 2a9: pop2
      // 2aa: pop2
      // 2ab: invokevirtual net/minecraft/class_1297.method_5828 (F)Lnet/minecraft/class_243;
      // 2ae: astore 0
      // 2af: aload 7
      // 2b1: aload 0
      // 2b2: ldc2_w 1402877146450214831
      // 2b5: lload 2
      // 2b6: pop2
      // 2b7: pop2
      // 2b8: getfield net/minecraft/class_243.field_1352 D
      // 2bb: dload 5
      // 2bd: dmul
      // 2be: aload 0
      // 2bf: ldc2_w 1402315569023608556
      // 2c2: lload 2
      // 2c3: pop2
      // 2c4: pop2
      // 2c5: getfield net/minecraft/class_243.field_1351 D
      // 2c8: dload 5
      // 2ca: dmul
      // 2cb: aload 0
      // 2cc: ldc2_w 1404676290922387978
      // 2cf: lload 2
      // 2d0: pop2
      // 2d1: pop2
      // 2d2: getfield net/minecraft/class_243.field_1350 D
      // 2d5: dload 5
      // 2d7: dmul
      // 2d8: ldc2_w 1402188553803915601
      // 2db: lload 2
      // 2dc: pop2
      // 2dd: pop2
      // 2de: invokevirtual net/minecraft/class_243.method_1031 (DDD)Lnet/minecraft/class_243;
      // 2e1: astore 0
      // 2e2: new net/minecraft/class_3959
      // 2e5: dup
      // 2e6: aload 0
      // 2e7: aload 7
      // 2e9: ldc2_w 1387860090536253234
      // 2ec: lload 2
      // 2ed: pop2
      // 2ee: pop2
      // 2ef: getstatic net/minecraft/class_3959$class_3960.field_17559 Lnet/minecraft/class_3959$class_3960;
      // 2f2: ldc2_w 1404718785693718624
      // 2f5: lload 2
      // 2f6: pop2
      // 2f7: pop2
      // 2f8: getstatic net/minecraft/class_3959$class_242.field_1347 Lnet/minecraft/class_3959$class_242;
      // 2fb: ldc2_w 1388235349654412945
      // 2fe: lload 2
      // 2ff: pop2
      // 300: pop2
      // 301: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 304: ldc2_w 1404126732036622033
      // 307: lload 2
      // 308: pop2
      // 309: pop2
      // 30a: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 30d: invokespecial net/minecraft/class_3959.<init> (Lnet/minecraft/class_243;Lnet/minecraft/class_243;Lnet/minecraft/class_3959$class_3960;Lnet/minecraft/class_3959$class_242;Lnet/minecraft/class_1297;)V
      // 310: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, org/rusherhack/client/impl/Module_E4D625.lambda$onUpdateHitResult$0 (Lnet/minecraft/class_2338;)Z, (Lnet/minecraft/class_2338;)Z ]
      // 315: ldc2_w 1401313991154335197
      // 318: lload 2
      // 319: pop2
      // 31a: pop2
      // 31b: checkcast java/util/function/Predicate
      // 31e: checkcast net/minecraft/class_3959
      // 321: invokestatic org/rusherhack/client/C_A5B9D1.ǆ (Lnet/minecraft/class_3959;Ljava/util/function/Predicate;)Lnet/minecraft/class_3965;
      // 324: dup
      // 325: astore 0
      // 326: ldc2_w 1401210691238212952
      // 329: lload 2
      // 32a: pop2
      // 32b: pop2
      // 32c: invokevirtual net/minecraft/class_3965.method_17783 ()Lnet/minecraft/class_239$class_240;
      // 32f: ldc2_w 1404564394477790793
      // 332: lload 2
      // 333: pop2
      // 334: pop2
      // 335: getstatic net/minecraft/class_239$class_240.field_1333 Lnet/minecraft/class_239$class_240;
      // 338: if_acmpeq 369
      // 33b: ldc2_w 1388235349654412945
      // 33e: lload 2
      // 33f: pop2
      // 340: pop2
      // 341: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 344: aload 1
      // 345: aload 0
      // 346: dup_x1
      // 347: ldc2_w 1401934330880079803
      // 34a: lload 2
      // 34b: pop2
      // 34c: pop2
      // 34d: putfield org/rusherhack/client/impl/Module_E4D625.e Lnet/minecraft/class_3965;
      // 350: ldc2_w 1402422799768828290
      // 353: lload 2
      // 354: pop2
      // 355: pop2
      // 356: putfield net/minecraft/class_310.field_1765 Lnet/minecraft/class_239;
      // 359: goto 369
      // 35c: ldc2_w 1400950373607300596
      // 35f: lload 2
      // 360: pop2
      // 361: pop2
      // 362: checkcast net/minecraft/class_151
      // 365: invokestatic org/rusherhack/client/impl/Module_E4D625.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 368: athrow
      // 369: return
   }

   public Module_E4D625() {
      long var1 = a ^ 5908189589140L;
      super("AirPlace", "Place blocks in midair", d<"Û">(-8582457708037282255L, var1));
      String var10013 = d<"j">(c<"j">(19538, 3600402630574733215L ^ var1), -8584516660320034791L, var1);
      int var10016 = 2 ^ 3;
      this.Ư = new BooleanSetting(var10013, d<"j">((boolean)(2 ^ 3), -8584245989281210086L, var1));
      String var10012 = d<"j">(c<"j">(7602, 2548743317169645180L ^ var1), -8584573743493283662L, var1);
      int var10015 = 4 ^ 5;
      this.ϝ = new BooleanSetting(var10012, d<"j">((boolean)(4 ^ 5), -8584245989281210086L, var1));
      String var10011 = d<"j">(c<"j">(7317, 1979313985660888922L ^ var1), -8584516660320034791L, var1);
      Color var11 = d<"Û">(-8581771942287410182L, var1);
      int var12 = (int)g;
      boolean var13 = true;
      this.ǟ = new ColorSetting(var10011, d<"j">(var11, var12, -8582261220738495961L, var1));
      d<"J">(this, null, -8584894128172972874L, var1);
      d<"J">(this, null, -8582380129957341818L, var1);
      d<"J">(this, 0L, -8585519114293136979L, var1);
      d<"Ë">(this, -8586910985010179635L, var1);
      BooleanSetting var10000 = d<"Þ">(this, -8586448656046984856L, var1);
      int var10003 = 3 & 5;
      Setting[] var10001 = new Setting[3 & 5];
      int var4 = 1;
      var4 = 3 ^ 3;
      int var10005 = 1;
      var10001[var4] = d<"Þ">(this, -8584490809652507245L, var1);
      d<"Ã">(var10000, var10001, -8586249539656136331L, var1);
      int var6 = 1;
      var10001 = new Setting[2];
      var6 = (boolean)1;
      var6 = 2 & 5;
      var10005 = (boolean)1;
      var10001[var6] = d<"Þ">(this, -8581738135988362386L, var1);
      var10005 = 3 >> 1;
      var10001[3 >> 1] = d<"Þ">(this, -8586448656046984856L, var1);
      d<"Ã">(this, var10001, -8584999499533772390L, var1);
      d<"Ã">(d<"j">(-8587456926119341382L, var1), new C_4C238B(this), -8585320555883344055L, var1);
   }

   @Subscribe
   private void и(EventRender3D param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_E4D625.a J
      // 003: ldc2_w 75392670734334
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -5653055521257685520
      // 00b: lload 2
      // 00c: invokedynamic j (JJ)[Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_E4D625.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 4
      // 013: aload 0
      // 014: astore 5
      // 016: aload 5
      // 018: aload 4
      // 01a: ifnull 05a
      // 01d: ldc2_w -5639474584670353406
      // 020: lload 2
      // 021: invokedynamic Þ (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_E4D625.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 026: ldc2_w -5638834481692119788
      // 029: lload 2
      // 02a: invokedynamic Ã (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_E4D625.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02f: checkcast java/lang/Boolean
      // 032: ldc2_w -5640335446842814280
      // 035: lload 2
      // 036: invokedynamic Ã (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_E4D625.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03b: ifeq 066
      // 03e: goto 04b
      // 041: ldc2_w -5639253927397425352
      // 044: lload 2
      // 045: invokedynamic j (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E4D625.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: athrow
      // 04b: aload 5
      // 04d: goto 05a
      // 050: ldc2_w -5639253927397425352
      // 053: lload 2
      // 054: invokedynamic j (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E4D625.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 059: athrow
      // 05a: ldc2_w -5640513033162222217
      // 05d: lload 2
      // 05e: invokedynamic Þ (Ljava/lang/Object;JJ)Lnet/minecraft/class_3965; bsm=org/rusherhack/client/impl/Module_E4D625.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 063: ifnonnull 071
      // 066: return
      // 067: ldc2_w -5639253927397425352
      // 06a: lload 2
      // 06b: invokedynamic j (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E4D625.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 070: athrow
      // 071: ldc2_w -5654141593710150563
      // 074: lload 2
      // 075: invokedynamic Û (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_E4D625.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07a: ldc2_w -5643008900064877539
      // 07d: lload 2
      // 07e: invokedynamic Þ (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_E4D625.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 083: ldc2_w -5652528240870149397
      // 086: lload 2
      // 087: invokedynamic Ã (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=org/rusherhack/client/impl/Module_E4D625.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: ldc2_w -5642106437167865343
      // 08f: lload 2
      // 090: invokedynamic Ã (Ljava/lang/Object;JJ)Lnet/minecraft/class_1792; bsm=org/rusherhack/client/impl/Module_E4D625.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: instanceof net/minecraft/class_1747
      // 098: aload 4
      // 09a: ifnull 0e1
      // 09d: ifne 0e5
      // 0a0: goto 0ad
      // 0a3: ldc2_w -5639253927397425352
      // 0a6: lload 2
      // 0a7: invokedynamic j (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E4D625.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac: athrow
      // 0ad: ldc2_w -5654141593710150563
      // 0b0: lload 2
      // 0b1: invokedynamic Û (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_E4D625.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: ldc2_w -5643008900064877539
      // 0b9: lload 2
      // 0ba: invokedynamic Þ (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_E4D625.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bf: ldc2_w -5638748481859614750
      // 0c2: lload 2
      // 0c3: invokedynamic Ã (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=org/rusherhack/client/impl/Module_E4D625.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: ldc2_w -5642106437167865343
      // 0cb: lload 2
      // 0cc: invokedynamic Ã (Ljava/lang/Object;JJ)Lnet/minecraft/class_1792; bsm=org/rusherhack/client/impl/Module_E4D625.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: instanceof net/minecraft/class_1747
      // 0d4: goto 0e1
      // 0d7: ldc2_w -5639253927397425352
      // 0da: lload 2
      // 0db: invokedynamic j (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_E4D625.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e0: athrow
      // 0e1: ifne 0e5
      // 0e4: return
      // 0e5: aload 1
      // 0e6: ldc2_w -5639933394487026711
      // 0e9: lload 2
      // 0ea: invokedynamic Ã (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/IRenderer3D; bsm=org/rusherhack/client/impl/Module_E4D625.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef: astore 0
      // 0f0: aload 5
      // 0f2: aload 0
      // 0f3: dup_x1
      // 0f4: dup_x2
      // 0f5: aload 1
      // 0f6: ldc2_w -5641863554091696255
      // 0f9: lload 2
      // 0fa: invokedynamic Ã (Ljava/lang/Object;JJ)Lnet/minecraft/class_4587; bsm=org/rusherhack/client/impl/Module_E4D625.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff: ldc2_w -5652969066924182903
      // 102: lload 2
      // 103: invokedynamic Ã (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_E4D625.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 108: ldc2_w -5640513033162222217
      // 10b: lload 2
      // 10c: invokedynamic Þ (Ljava/lang/Object;JJ)Lnet/minecraft/class_3965; bsm=org/rusherhack/client/impl/Module_E4D625.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 111: ldc2_w -5652095460471417971
      // 114: lload 2
      // 115: invokedynamic Ã (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=org/rusherhack/client/impl/Module_E4D625.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11a: bipush 2
      // 11b: bipush 5
      // 11c: iand
      // 11d: bipush 1
      // 11e: dup
      // 11f: pop2
      // 120: bipush 5
      // 121: bipush 2
      // 122: ishr
      // 123: dup
      // 124: dup
      // 125: pop2
      // 126: aload 5
      // 128: ldc2_w -5640896137660484359
      // 12b: lload 2
      // 12c: invokedynamic Þ (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/setting/ColorSetting; bsm=org/rusherhack/client/impl/Module_E4D625.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 131: ldc2_w -5640714365654093503
      // 134: lload 2
      // 135: invokedynamic Ã (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_E4D625.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13a: ldc2_w -5642294511751373797
      // 13d: lload 2
      // 13e: invokedynamic Ã (Ljava/lang/Object;Ljava/lang/Object;ZZIJJ)V bsm=org/rusherhack/client/impl/Module_E4D625.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 143: ldc2_w -5639175897983396522
      // 146: lload 2
      // 147: invokedynamic Ã (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_E4D625.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14c: return
   }

   public void Ӧ() {
      long var1 = a ^ 76203371042334L;
      int var10001 = 2 ^ 3;
      int var10003 = 2 ^ 3;
      long var10002 = -5741716470512747512L;
      this.ҹ = (boolean)var10001;
   }

   @Subscribe(
      stage = Stage.ALL
   )
   private void Ɲ(EventPacket$Send param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_E4D625.a J
      // 003: ldc2_w 55165001706647
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -8438275336871819623
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_69A968.ʰ ()[Ljava/lang/String;
      // 011: astore 4
      // 013: aload 0
      // 014: astore 6
      // 016: aload 1
      // 017: ldc2_w -8443917366469473545
      // 01a: lload 2
      // 01b: pop2
      // 01c: pop2
      // 01d: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 020: dup
      // 021: astore 0
      // 022: aload 4
      // 024: ifnull 04e
      // 027: instanceof net/minecraft/class_2885
      // 02a: ifeq 057
      // 02d: goto 03d
      // 030: ldc2_w -8443071913475914671
      // 033: lload 2
      // 034: pop2
      // 035: pop2
      // 036: checkcast net/minecraft/class_151
      // 039: invokestatic org/rusherhack/client/impl/Module_E4D625.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 03c: athrow
      // 03d: aload 0
      // 03e: goto 04e
      // 041: ldc2_w -8443071913475914671
      // 044: lload 2
      // 045: pop2
      // 046: pop2
      // 047: checkcast net/minecraft/class_151
      // 04a: invokestatic org/rusherhack/client/impl/Module_E4D625.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 04d: athrow
      // 04e: checkcast net/minecraft/class_2885
      // 051: dup
      // 052: astore 5
      // 054: goto 058
      // 057: return
      // 058: ldc2_w -8439796349884956820
      // 05b: lload 2
      // 05c: pop2
      // 05d: pop2
      // 05e: invokevirtual net/minecraft/class_2885.method_12543 ()Lnet/minecraft/class_3965;
      // 061: astore 0
      // 062: aload 6
      // 064: aload 4
      // 066: ifnull 216
      // 069: ldc2_w -8438411093736185491
      // 06c: lload 2
      // 06d: pop2
      // 06e: pop2
      // 06f: getfield org/rusherhack/client/impl/Module_E4D625.Ư Lorg/rusherhack/core/setting/BooleanSetting;
      // 072: ldc2_w -8442099380134390147
      // 075: lload 2
      // 076: pop2
      // 077: pop2
      // 078: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 07b: checkcast java/lang/Boolean
      // 07e: ldc2_w -8443978310896260143
      // 081: lload 2
      // 082: pop2
      // 083: pop2
      // 084: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 087: ifeq 214
      // 08a: goto 09a
      // 08d: ldc2_w -8443071913475914671
      // 090: lload 2
      // 091: pop2
      // 092: pop2
      // 093: checkcast net/minecraft/class_151
      // 096: invokestatic org/rusherhack/client/impl/Module_E4D625.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 099: athrow
      // 09a: aload 6
      // 09c: aload 4
      // 09e: ifnull 216
      // 0a1: goto 0b1
      // 0a4: ldc2_w -8443071913475914671
      // 0a7: lload 2
      // 0a8: pop2
      // 0a9: pop2
      // 0aa: checkcast net/minecraft/class_151
      // 0ad: invokestatic org/rusherhack/client/impl/Module_E4D625.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b0: athrow
      // 0b1: ldc2_w -8439918093387970891
      // 0b4: lload 2
      // 0b5: pop2
      // 0b6: pop2
      // 0b7: getfield org/rusherhack/client/impl/Module_E4D625.ɐ Lnet/minecraft/class_3965;
      // 0ba: ifnull 214
      // 0bd: goto 0cd
      // 0c0: ldc2_w -8443071913475914671
      // 0c3: lload 2
      // 0c4: pop2
      // 0c5: pop2
      // 0c6: checkcast net/minecraft/class_151
      // 0c9: invokestatic org/rusherhack/client/impl/Module_E4D625.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0cc: athrow
      // 0cd: ldc2_w -8438210450955372346
      // 0d0: lload 2
      // 0d1: pop2
      // 0d2: pop2
      // 0d3: invokestatic java/lang/System.currentTimeMillis ()J
      // 0d6: aload 6
      // 0d8: ldc2_w -8441666922069281874
      // 0db: lload 2
      // 0dc: pop2
      // 0dd: pop2
      // 0de: getfield org/rusherhack/client/impl/Module_E4D625.Ϥ J
      // 0e1: lsub
      // 0e2: getstatic org/rusherhack/client/impl/Module_E4D625.i J
      // 0e5: lcmp
      // 0e6: aload 4
      // 0e8: ifnull 145
      // 0eb: goto 0fb
      // 0ee: ldc2_w -8443071913475914671
      // 0f1: lload 2
      // 0f2: pop2
      // 0f3: pop2
      // 0f4: checkcast net/minecraft/class_151
      // 0f7: invokestatic org/rusherhack/client/impl/Module_E4D625.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0fa: athrow
      // 0fb: ifgt 214
      // 0fe: goto 10e
      // 101: ldc2_w -8443071913475914671
      // 104: lload 2
      // 105: pop2
      // 106: pop2
      // 107: checkcast net/minecraft/class_151
      // 10a: invokestatic org/rusherhack/client/impl/Module_E4D625.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 10d: athrow
      // 10e: aload 0
      // 10f: ldc2_w -8437828555780396828
      // 112: lload 2
      // 113: pop2
      // 114: pop2
      // 115: invokevirtual net/minecraft/class_3965.method_17777 ()Lnet/minecraft/class_2338;
      // 118: aload 6
      // 11a: ldc2_w -8439918093387970891
      // 11d: lload 2
      // 11e: pop2
      // 11f: pop2
      // 120: getfield org/rusherhack/client/impl/Module_E4D625.ɐ Lnet/minecraft/class_3965;
      // 123: ldc2_w -8437828555780396828
      // 126: lload 2
      // 127: pop2
      // 128: pop2
      // 129: invokevirtual net/minecraft/class_3965.method_17777 ()Lnet/minecraft/class_2338;
      // 12c: ldc2_w -8443032591945555684
      // 12f: lload 2
      // 130: pop2
      // 131: pop2
      // 132: invokevirtual net/minecraft/class_2382.equals (Ljava/lang/Object;)Z
      // 135: goto 145
      // 138: ldc2_w -8443071913475914671
      // 13b: lload 2
      // 13c: pop2
      // 13d: pop2
      // 13e: checkcast net/minecraft/class_151
      // 141: invokestatic org/rusherhack/client/impl/Module_E4D625.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 144: athrow
      // 145: aload 4
      // 147: ifnull 1b1
      // 14a: ifeq 214
      // 14d: goto 15d
      // 150: ldc2_w -8443071913475914671
      // 153: lload 2
      // 154: pop2
      // 155: pop2
      // 156: checkcast net/minecraft/class_151
      // 159: invokestatic org/rusherhack/client/impl/Module_E4D625.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 15c: athrow
      // 15d: ldc2_w -8439461405758191820
      // 160: lload 2
      // 161: pop2
      // 162: pop2
      // 163: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 166: ldc2_w -8443700335639453319
      // 169: lload 2
      // 16a: invokedynamic Þ (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/Module_E4D625.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16f: aload 0
      // 170: ldc2_w -8437828555780396828
      // 173: lload 2
      // 174: pop2
      // 175: pop2
      // 176: invokevirtual net/minecraft/class_3965.method_17777 ()Lnet/minecraft/class_2338;
      // 179: aload 0
      // 17a: ldc2_w -8438406982839935595
      // 17d: lload 2
      // 17e: pop2
      // 17f: pop2
      // 180: invokevirtual net/minecraft/class_3965.method_17780 ()Lnet/minecraft/class_2350;
      // 183: ldc2_w -8441159954036420197
      // 186: lload 2
      // 187: pop2
      // 188: pop2
      // 189: checkcast net/minecraft/class_2350
      // 18c: invokevirtual net/minecraft/class_2338.method_10093 (Lnet/minecraft/class_2350;)Lnet/minecraft/class_2338;
      // 18f: ldc2_w -8441290474346047041
      // 192: lload 2
      // 193: invokedynamic Ã (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=org/rusherhack/client/impl/Module_E4D625.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 198: ldc2_w -8441900240024434666
      // 19b: lload 2
      // 19c: invokedynamic Ã (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_E4D625.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a1: goto 1b1
      // 1a4: ldc2_w -8443071913475914671
      // 1a7: lload 2
      // 1a8: pop2
      // 1a9: pop2
      // 1aa: checkcast net/minecraft/class_151
      // 1ad: invokestatic org/rusherhack/client/impl/Module_E4D625.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1b0: athrow
      // 1b1: aload 4
      // 1b3: ifnull 24a
      // 1b6: ifne 22d
      // 1b9: goto 1c9
      // 1bc: ldc2_w -8443071913475914671
      // 1bf: lload 2
      // 1c0: pop2
      // 1c1: pop2
      // 1c2: checkcast net/minecraft/class_151
      // 1c5: invokestatic org/rusherhack/client/impl/Module_E4D625.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1c8: athrow
      // 1c9: aload 0
      // 1ca: ldc2_w -8437828555780396828
      // 1cd: lload 2
      // 1ce: pop2
      // 1cf: pop2
      // 1d0: invokevirtual net/minecraft/class_3965.method_17777 ()Lnet/minecraft/class_2338;
      // 1d3: aload 0
      // 1d4: ldc2_w -8438406982839935595
      // 1d7: lload 2
      // 1d8: pop2
      // 1d9: pop2
      // 1da: invokevirtual net/minecraft/class_3965.method_17780 ()Lnet/minecraft/class_2350;
      // 1dd: ldc2_w -8443151387271916746
      // 1e0: lload 2
      // 1e1: pop2
      // 1e2: pop2
      // 1e3: checkcast net/minecraft/class_2350
      // 1e6: checkcast net/minecraft/class_2338
      // 1e9: invokestatic org/rusherhack/client/C_A5B9D1.р (Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;)Z
      // 1ec: aload 4
      // 1ee: ifnull 24a
      // 1f1: goto 201
      // 1f4: ldc2_w -8443071913475914671
      // 1f7: lload 2
      // 1f8: pop2
      // 1f9: pop2
      // 1fa: checkcast net/minecraft/class_151
      // 1fd: invokestatic org/rusherhack/client/impl/Module_E4D625.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 200: athrow
      // 201: ifeq 22d
      // 204: goto 214
      // 207: ldc2_w -8443071913475914671
      // 20a: lload 2
      // 20b: pop2
      // 20c: pop2
      // 20d: checkcast net/minecraft/class_151
      // 210: invokestatic org/rusherhack/client/impl/Module_E4D625.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 213: athrow
      // 214: aload 6
      // 216: aload 6
      // 218: aconst_null
      // 219: dup_x1
      // 21a: ldc2_w -8439918093387970891
      // 21d: lload 2
      // 21e: pop2
      // 21f: pop2
      // 220: putfield org/rusherhack/client/impl/Module_E4D625.ɐ Lnet/minecraft/class_3965;
      // 223: ldc2_w -8437927325225740411
      // 226: lload 2
      // 227: pop2
      // 228: pop2
      // 229: putfield org/rusherhack/client/impl/Module_E4D625.V Lnet/minecraft/class_1268;
      // 22c: return
      // 22d: ldc2_w -8441797400610930793
      // 230: lload 2
      // 231: pop2
      // 232: pop2
      // 233: getstatic org/rusherhack/client/impl/C_522463.ó [I
      // 236: aload 1
      // 237: ldc2_w -8443579238453579061
      // 23a: lload 2
      // 23b: pop2
      // 23c: pop2
      // 23d: invokevirtual org/rusherhack/core/event/type/Event.getStage ()Lorg/rusherhack/core/event/stage/Stage;
      // 240: ldc2_w -8440856979656494859
      // 243: lload 2
      // 244: pop2
      // 245: pop2
      // 246: invokevirtual java/lang/Enum.ordinal ()I
      // 249: iaload
      // 24a: lookupswitch 324 2 1 26 2 231
      // 264: ldc2_w -8439461405758191820
      // 267: lload 2
      // 268: pop2
      // 269: pop2
      // 26a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 26d: bipush 0
      // 26e: ifne 32e
      // 271: ldc2_w -8441584153781280908
      // 274: lload 2
      // 275: invokedynamic Þ (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_E4D625.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27a: ldc2_w -8437752555117126247
      // 27d: lload 2
      // 27e: invokedynamic Þ (Ljava/lang/Object;JJ)Lnet/minecraft/class_634; bsm=org/rusherhack/client/impl/Module_E4D625.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 283: new net/minecraft/class_2846
      // 286: dup
      // 287: ldc2_w -8442351664066168158
      // 28a: lload 2
      // 28b: pop2
      // 28c: pop2
      // 28d: getstatic net/minecraft/class_2846$class_2847.field_12969 Lnet/minecraft/class_2846$class_2847;
      // 290: ldc2_w -8440367726014678140
      // 293: lload 2
      // 294: pop2
      // 295: pop2
      // 296: getstatic net/minecraft/class_2338.field_10980 Lnet/minecraft/class_2338;
      // 299: ldc2_w -8443461414466461330
      // 29c: lload 2
      // 29d: pop2
      // 29e: pop2
      // 29f: getstatic net/minecraft/class_2350.field_11033 Lnet/minecraft/class_2350;
      // 2a2: invokespecial net/minecraft/class_2846.<init> (Lnet/minecraft/class_2846$class_2847;Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;)V
      // 2a5: ldc2_w -8443653173486249728
      // 2a8: lload 2
      // 2a9: invokedynamic Ã (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_E4D625.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ae: aload 5
      // 2b0: ldc2_w -8438584300960188427
      // 2b3: lload 2
      // 2b4: pop2
      // 2b5: pop2
      // 2b6: invokevirtual net/minecraft/class_2885.method_12546 ()Lnet/minecraft/class_1268;
      // 2b9: aload 4
      // 2bb: ifnull 30c
      // 2be: goto 2ce
      // 2c1: ldc2_w -8443071913475914671
      // 2c4: lload 2
      // 2c5: pop2
      // 2c6: pop2
      // 2c7: checkcast net/minecraft/class_151
      // 2ca: invokestatic org/rusherhack/client/impl/Module_E4D625.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2cd: athrow
      // 2ce: ldc2_w -8440721007744869870
      // 2d1: lload 2
      // 2d2: pop2
      // 2d3: pop2
      // 2d4: getstatic net/minecraft/class_1268.field_5808 Lnet/minecraft/class_1268;
      // 2d7: ldc2_w -8440292260051401370
      // 2da: lload 2
      // 2db: pop2
      // 2dc: pop2
      // 2dd: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 2e0: ifeq 30f
      // 2e3: goto 2f3
      // 2e6: ldc2_w -8443071913475914671
      // 2e9: lload 2
      // 2ea: pop2
      // 2eb: pop2
      // 2ec: checkcast net/minecraft/class_151
      // 2ef: invokestatic org/rusherhack/client/impl/Module_E4D625.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2f2: athrow
      // 2f3: ldc2_w -8443506818589154443
      // 2f6: lload 2
      // 2f7: pop2
      // 2f8: pop2
      // 2f9: getstatic net/minecraft/class_1268.field_5810 Lnet/minecraft/class_1268;
      // 2fc: goto 30c
      // 2ff: ldc2_w -8443071913475914671
      // 302: lload 2
      // 303: pop2
      // 304: pop2
      // 305: checkcast net/minecraft/class_151
      // 308: invokestatic org/rusherhack/client/impl/Module_E4D625.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 30b: athrow
      // 30c: goto 318
      // 30f: ldc2_w -8440721007744869870
      // 312: lload 2
      // 313: pop2
      // 314: pop2
      // 315: getstatic net/minecraft/class_1268.field_5808 Lnet/minecraft/class_1268;
      // 318: astore 1
      // 319: aload 5
      // 31b: checkcast org/rusherhack/client/api/accessors/packet/IMixinServerboundUseItemOnPacket
      // 31e: aload 1
      // 31f: ldc2_w -8442050241600656675
      // 322: lload 2
      // 323: pop2
      // 324: pop2
      // 325: checkcast net/minecraft/class_1268
      // 328: invokeinterface org/rusherhack/client/api/accessors/packet/IMixinServerboundUseItemOnPacket.setHand (Lnet/minecraft/class_1268;)V 2
      // 32d: return
      // 32e: goto 26d
      // 331: ldc2_w -8439461405758191820
      // 334: lload 2
      // 335: pop2
      // 336: pop2
      // 337: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 33a: ldc2_w -8441584153781280908
      // 33d: lload 2
      // 33e: invokedynamic Þ (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_E4D625.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 343: ldc2_w -8437752555117126247
      // 346: lload 2
      // 347: invokedynamic Þ (Ljava/lang/Object;JJ)Lnet/minecraft/class_634; bsm=org/rusherhack/client/impl/Module_E4D625.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34c: new net/minecraft/class_2846
      // 34f: dup
      // 350: ldc2_w -8442351664066168158
      // 353: lload 2
      // 354: pop2
      // 355: pop2
      // 356: getstatic net/minecraft/class_2846$class_2847.field_12969 Lnet/minecraft/class_2846$class_2847;
      // 359: ldc2_w -8440367726014678140
      // 35c: lload 2
      // 35d: pop2
      // 35e: pop2
      // 35f: getstatic net/minecraft/class_2338.field_10980 Lnet/minecraft/class_2338;
      // 362: ldc2_w -8443461414466461330
      // 365: lload 2
      // 366: pop2
      // 367: pop2
      // 368: getstatic net/minecraft/class_2350.field_11033 Lnet/minecraft/class_2350;
      // 36b: invokespecial net/minecraft/class_2846.<init> (Lnet/minecraft/class_2846$class_2847;Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;)V
      // 36e: ldc2_w -8443653173486249728
      // 371: lload 2
      // 372: invokedynamic Ã (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_E4D625.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 377: aconst_null
      // 378: aload 6
      // 37a: dup_x1
      // 37b: aconst_null
      // 37c: ldc2_w -8439918093387970891
      // 37f: lload 2
      // 380: pop2
      // 381: pop2
      // 382: putfield org/rusherhack/client/impl/Module_E4D625.ɐ Lnet/minecraft/class_3965;
      // 385: ldc2_w -8437927325225740411
      // 388: lload 2
      // 389: pop2
      // 38a: pop2
      // 38b: putfield org/rusherhack/client/impl/Module_E4D625.V Lnet/minecraft/class_1268;
      // 38e: return
   }

   public void ɔ(class_1268 var1, class_3965 var2, class_1269 var3) {
      long var4 = a ^ 136322721078633L;
      class_1269 var7 = var3;
      Module_E4D625 var8 = this;

      try {
         long var9 = 8872720087710858140L;
         if (var7.equals(class_1269.field_5812)) {
            long var10005 = 8872419907946297163L;
            var8.ɐ = var2;
            long var10003 = 8869905564618090107L;
            var8.V = var1;
            var9 = 8870751637364869432L;
            var9 = System.currentTimeMillis();
            long var10002 = 8874173161204925008L;
            var8.Ϥ = var9;
         }
      } catch (class_151 var6) {
         long var10001 = 8875019282450822575L;
         throw a(var6);
      }
   }

   static {
      b();
      long var10 = a ^ 8345790368627L;
      Cipher var12;
      Cipher var10000 = var12 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var10 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var13 = 1; var13 < 8; var13++) {
         var10003[var13] = (byte)((int)(var10 << var13 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var19 = new String[5];
      int var17 = 0;
      String var16 = "Ôíñ^a\u0019\u007f§\u0088´D1\u001cr\u0012Õ \u009aY.\u0016ËWßAo|8Áé4\u0018\u001e\u009a/\u0001.¦ÍíÜ\f\u0080\u0004{\u009fì°¶\u00106G\u0093\u0094Ìüyi\u008eP\u0093Lfu\u0090Ú";
      int var18 = "Ôíñ^a\u0019\u007f§\u0088´D1\u001cr\u0012Õ \u009aY.\u0016ËWßAo|8Áé4\u0018\u001e\u009a/\u0001.¦ÍíÜ\f\u0080\u0004{\u009fì°¶\u00106G\u0093\u0094Ìüyi\u008eP\u0093Lfu\u0090Ú"
         .length();
      char var15 = 16;
      int var22 = -1;

      label49:
      while (true) {
         String var23 = var16.substring(++var22, var22 + var15);
         byte var10001 = -1;

         while (true) {
            byte[] var20 = var12.doFinal(var23.getBytes("ISO-8859-1"));
            String var33 = a(var20).intern();
            switch (var10001) {
               case 0:
                  var19[var17++] = var33;
                  if ((var22 += var15) >= var18) {
                     b = var19;
                     c = new String[5];
                     Cipher var5;
                     var10000 = var5 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var10 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var6 = 1; var6 < 8; var6++) {
                        var10003[var6] = (byte)((int)(var10 << var6 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var7 = -2440876314982302758L;
                     byte[] var9 = var5.doFinal(
                        new byte[]{
                           (byte)((int)(var7 >>> 56)),
                           (byte)((int)(var7 >>> 48)),
                           (byte)((int)(var7 >>> 40)),
                           (byte)((int)(var7 >>> 32)),
                           (byte)((int)(var7 >>> 24)),
                           (byte)((int)(var7 >>> 16)),
                           (byte)((int)(var7 >>> 8)),
                           (byte)((int)var7)
                        }
                     );
                     long var37 = ((long)var9[0] & 255L) << 56
                        | ((long)var9[1] & 255L) << 48
                        | ((long)var9[2] & 255L) << 40
                        | ((long)var9[3] & 255L) << 32
                        | ((long)var9[4] & 255L) << 24
                        | ((long)var9[5] & 255L) << 16
                        | ((long)var9[6] & 255L) << 8
                        | (long)var9[7] & 255L;
                     var10001 = -1;
                     g = var37;
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var10 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var10 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = 1127585438457595865L;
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
                     long var39 = ((long)var4[0] & 255L) << 56
                        | ((long)var4[1] & 255L) << 48
                        | ((long)var4[2] & 255L) << 40
                        | ((long)var4[3] & 255L) << 32
                        | ((long)var4[4] & 255L) << 24
                        | ((long)var4[5] & 255L) << 16
                        | ((long)var4[6] & 255L) << 8
                        | (long)var4[7] & 255L;
                     var10001 = -1;
                     i = var39;
                     return;
                  }

                  var15 = var16.charAt(var22);
                  break;
               default:
                  var19[var17++] = var33;
                  if ((var22 += var15) < var18) {
                     var15 = var16.charAt(var22);
                     continue label49;
                  }

                  var16 = "oÓ.¿§\u008b\u001dFî\u0017Ú\u0081Ô\u0081\u00806(ÖóqCw\u009e\u0014Ú\u0094\u009a\b\u000b×s\u001dÓ¼\u0089=BÕç\u001b\u001eÉ\u0011K8d\u0088ûÜ\u0099Ì\u008eÉÀ\u00007²";
                  var18 = "oÓ.¿§\u008b\u001dFî\u0017Ú\u0081Ô\u0081\u00806(ÖóqCw\u009e\u0014Ú\u0094\u009a\b\u000b×s\u001dÓ¼\u0089=BÕç\u001b\u001eÉ\u0011K8d\u0088ûÜ\u0099Ì\u008eÉÀ\u00007²"
                     .length();
                  var15 = 16;
                  var22 = -1;
            }

            var23 = var16.substring(++var22, var22 + var15);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 13067;
      if (c[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])f.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               f.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/Module_E4D625", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_E4D625" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 37;
               case 1 -> 42;
               case 2 -> 27;
               case 3 -> 50;
               case 4 -> 34;
               case 5 -> 45;
               case 6 -> 48;
               case 7 -> 16;
               case 8 -> 60;
               case 9 -> 35;
               case 10 -> 23;
               case 11 -> 43;
               case 12 -> 0;
               case 13 -> 22;
               case 14 -> 21;
               case 15 -> 12;
               case 16 -> 38;
               case 17 -> 28;
               case 18 -> 6;
               case 19 -> 63;
               case 20 -> 53;
               case 21 -> 4;
               case 22 -> 9;
               case 23 -> 49;
               case 24 -> 39;
               case 25 -> 40;
               case 26 -> 47;
               case 27 -> 29;
               case 28 -> 10;
               case 29 -> 7;
               case 30 -> 44;
               case 31 -> 3;
               case 32 -> 17;
               case 33 -> 5;
               case 34 -> 19;
               case 35 -> 32;
               case 36 -> 33;
               case 37 -> 62;
               case 38 -> 46;
               case 39 -> 24;
               case 40 -> 20;
               case 41 -> 13;
               case 42 -> 26;
               case 43 -> 59;
               case 44 -> 11;
               case 45 -> 2;
               case 46 -> 57;
               case 47 -> 1;
               case 48 -> 31;
               case 49 -> 51;
               case 50 -> 18;
               case 51 -> 8;
               case 52 -> 36;
               case 53 -> 58;
               case 54 -> 41;
               case 55 -> 25;
               case 56 -> 30;
               case 57 -> 54;
               case 58 -> 61;
               case 59 -> 56;
               case 60 -> 14;
               case 61 -> 55;
               case 62 -> 52;
               default -> 15;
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
      j[0] = "BWOU\u0004{^MM\t\u001eoNN\u0006\u0018\u001agHK\\U\u001fc]I\u0006ȳ";
      j[1] = boolean.class;
      k[1] = "java/lang/Boolean";
      j[2] = "G9Tn7\u0006G9C2;\t]rC,;\u001cZ\u0003\u0011uk";
      j[3] = "a\u007fg\u00009\u0014a\u007fp\\5\u001b{4pB5\u000e|E!\u001dgE";
      j[4] = "\u007fUAtHctZP;)m\u007fQTa";
      j[5] = long.class;
      k[5] = "java/lang/Long";
      j[6] = "\u0004\u000b@\u0015\u001fZ\u0004\u000bWI\u0013U\u001e@WW\u0013@\u00191\u0007\nB";
      j[7] = "fppV\u0015;fpg\n\u00194|;g\u0014\u0019!{J3LN";
      j[8] = "\u001bE\u0019D\u000f\b\u0007_\u001b\u0018\u0015\u001c\u0017\\P\t\u0012\u000f\u0011\u0019\r\u000f\t\t\u001dY\u0019D.\u0018\u0000C\u0017\u0004\u001a";
      j[9] = "4+nbB~(1l>Xj82'/\\b>7}bQ{2wh/Sn(*f>C%+8j'U\u007fu\u0010D%Hb5\nl>Fn);f9^o\u000e*l\u0005Dn6\u0016g\u001cQh0<}";
      j[10] = "\u0003t\u001c8\u000fF\u0003t\u000bd\u0003I\u0019?\u000bz\u0003\\\u001eNY$T\u0017";
      j[11] = void.class;
      k[11] = "java/lang/Void";
      j[12] = "1FziAr1Fm5M}+\rm+Mh,|<\u007f\u0018-{@b&_h\u0000\u00116s\u001b";
      j[13] = "l+*M%Tp1(\u0011?@`2c\u0000;Hf79M6Qjw(\u00152Ow*c\r2Ut6?\bydu<#\u0017\u0007@`2(\u0017";
      j[14] = "qt^7FYqtIkJVk?IuJClN\u0018,\u0012\u0006";
      j[15] = "l\u007fTaA\u0016l\u007fC=M\u0019v4C#M\fqE\u0012y\u0014O";
      j[16] = "*BGn\u0019\u001f*BP2\u0015\u00100\tP,\u0015\u00057x\u0005sL";
      j[17] = "\u001cj8G/e\u0017e)\bCf\u0019g+Go";
      j[18] = "y\u001b*\u001avoe\u0001(Fl{u\u0002cWhss\u00079\u001amwf\u0005cź";
      j[19] = "S\u0019";
      j[20] = "b1!6 [~+#j:On(h{>Gh-26Д";
      j[21] = "NkHI\bbNk_\u0015\u0004mT _\u000b\u0004xSQ\u000eTP;";
      j[22] = ";|\u0011K0S;|\u0006\u0017<\\!7\u0006\t<I&FSVi";
      j[23] = "S*G\u001d,pO0EA6d_3\u000eP2lY6T\u001d7hL4\u000eƣ";
      j[24] = "5\u000blj@m@+geQ\"=3tbXkU";
      j[25] = "c$&=u%\u007f>$ao1o=oph\"ix$eb>xx5jw5\"\u00137vi$";
      j[26] = "l\u0015-\f\r1p\u000f/P\u0017%`\fdA\u00106fI/T\u001a*wI9V\u001e#fI\u0019V\u001e#f";
      j[27] = "\u001a)0eI`\u0011&!*4u\u0003<#i";
      j[28] = "\u001bg8Rr.\u001bg/\u000e~!\u0001,/\u0010~4\u0006]~D'r";
      j[29] = "C\u007f\rVf(_e\u000f\n|<OfD\u001b{/I#\u0019\u001d`)Ec\rVV2Ca\u000f\u0019z\u000eIy\u001e\u0011z:";
      j[30] = int.class;
      k[30] = "java/lang/Integer";
      j[31] = "sp\"M)psp5\u0011%\u007fi;5\u000f%jnJeZr,";
      j[32] = "\u0019\"x\u001c@X\u00058z@ZL\u0015;1Q^D\u0013>k\u001cS]\u001f~X^]O\u0017<l";
      j[33] = "lF\t|Zip\\\u000b @}`_@1Gnf\u001a\u001b&App\u001a>3An";
      j[34] = "\u0015j2\u0006\bi\u001ee#Iuq\rb*\u0000";
      j[35] = "Y\f#\u0014J%E\u0016!HP1U\u0015jYT9S\u00100\u0014Y _P7_L$_\u0010#\u0014{?Z\u00116i]$B\u0017*]";
      j[36] = "\u0002\u0010ZE3d+)F_181=V\\z)6.P\u0019'/-(\\Y3d\n9AC=$>g";
      j[37] = "X&DY]ME3\u001c{\u001c@]5";
      j[38] = "\u0019Z\u0013kRL\u0005@\u00117HX\u0015CZ&OK\u0013\u0006\u00113EW\u0002\u0006=\u0000V\\\u0018\\60S";
      j[39] = "<ix]\b\u001c sz\u0001\u0012\b0p1\u0010\u0016\u00006uk]\u001b\u0019:5M\u0006\t\u00016iW\u0012\u0019\u0002\u0012KV";
      j[40] = "B>\u0014V\t9^$\u0016\n\u0013-N']\u001b\u0017%H\"\u0007V\u001a<Db\u0015\u001d\u001a8X>\u0016V\u0016#I9\u001f\u001dU\u0001B(\u0006\u0014\u001e\u000fL8\u0016\u001f\u0014>T";
      j[41] = "\u0004D\fO]s\u0018^\u000e\u0013Gg\b]E\u0002Co\u000eX\u001fONv\u0002\u0018\r\u0004Nr\u001eD\u000eOBi\u000fC\u0007\u0004\u0001K\u0004R\u001e\rJ";
      j[42] = "dAY3u\u001aMxE)wFWlU*<WP\u007fSoaQKy_/u\u001alhB5{ZX6";
      j[43] = "w\u0014r(;)k\u000ept!={\r;e&.}H`r 0kHVi%3j3ao%/";
      j[44] = "g/E<lD{5G`vPk6\fqrXm3V<\u007fAasDw\u007fE}/G<}^e0C|z\u001fi/E<N]i$G`LTn8PwpRm";
      j[45] = "\u001dAi\u000f9Z\u001dA~S5U\u0007\n~M5@\u0000{/\u0012m\u0017\u0010H|R'lA\u0010-";
      j[46] = "\u0013z0T\"\u0002\u0013z'\b.\r\t1'\u0016.\u0018\u000e@wCzR";
      j[47] = "RKR\u00000\u0003LCHOx\u0003VIP\bq\u0018\u0016zV\u0004z\u001f[KP\u0004";
      j[48] = "$\"wH\u001dV$\"`\u0014\u0011Y>i`\n\u0011L9\u00182QI\u0006";
      j[49] = "SXq\u0004#yOBsX9m_A8I=eYDb\u00048aLF8ʎ";
      j[50] = "c[~I\u0006\u0019\u007fA|\u0015\u001c\roB7\u0004\u001b\u001ei\u0007j\u0002\u0000\u0018eG~I:\u0019aK|\u0015'\tx]p\t\u0013";
      j[51] = float.class;
      k[51] = "java/lang/Float";
      j[52] = "(?\u0010]&\u0017(?\u0007\u0001*\u00182t\u0007\u001f*\r5\u0005VGx";
      j[53] = double.class;
      k[53] = "java/lang/Double";
      j[54] = "F:{&NFF:lzBI\\qldB\\[\u0000<1\u0016\u0016\f<ciP\\wm;:";
      j[55] = "\u001f\u0005\u000f9\u007f]\u001f\u0005\u0018esR\u0005N\u0018{sG\u0002?I$+";
      j[56] = "\u000bj\u0019$\u001b\u007f\u000bj\u000ex\u0017p\u0011!\u000ef\u0017e\u0016P\\=O$";
      j[57] = "<48v\u0005M<4/*\tB&\u007f/4\tW!\u000e\u007fa]\u001dv2 9\u001bW\rbunX";
      j[58] = "Q'hf\u000bMM=j:\u0011Y]>!+\u0015Q[;{f\u0010UN9!-\u000f]P!|f\u001eYS0!ǔ";
      j[59] = "-\u0001y!\u001b$1\u001b{}\u00010!\u00180l\u00058'\u001dj!\b!+]k{\u0000=1]Nc\b('\u0001K{\u0000=1";
      j[60] = "\"M#F?O>W!\u001a%[.Tj\u000b!S(Q0F,J$\u0011\"\r,N8M!F U)J(\rcn\"X#\u0004([/S!%\"^8S!";
      j[61] = "\u0002~\u0002o\u0004(\tq\u0013 l(\u0007~\u0000";
      j[62] = "\u0017-A6LM\u0017-Vj@B\rfVt@W\n\u0017\u0004*\u0017\u001d";
      j[63] = ")(oK\u000e\u001d)(x\u0017\u0002\u00123cx\t\u0002\u00074\u0012*WUMc.w\u0004\u0010\u0007\u0018t#SS";
      j[64] = "W\u0000\n],ZK\u001a\b\u00016N[\u0019C\u00102F]\u001c\u0019]?_Q\\\u001f\u00160K]\u0000C:\fJV\u0016\b\u0001;]\u000b6";
      j[65] = " v/\u0017a0 v8Km?:=8Um*=Lo\f4n";
      j[66] = "3o\u00138u\u0018/u\u0011do\f?vZuk\u00049s\u00008f\u001d53\u0011`b\u0003(nZdb\u00038x\u00068B\u001b9s\u0000Db\u00038x\u0006%C";
      j[67] = "<%y\u001bQs1.(pι\u00178{8\u001d\\-;l-\u0002";
      j[68] = "n!?\u00053\u0011c*nngu0j7\riHmpc\u000b\u000eLy*d\t3\u0011c~bn";
      j[69] = ">X\\h1=y\fF+[0}\u0014R~ ]?R\u0006%0?8\u0007^|[d5S[+7lc\u0005G\u001a";
      j[70] = "gE\u0019G\u0016\u0010;FC\u0012pI6Px\u0005\u001a{7@_\u0019\u0016O!<_\u0001\u0000La\u0005B\u0012M\u0011Z\f\u001a\u0013\u0014YjAL\u001c\r ";
      j[71] = "pc#%)r;hd,xJ$55G)s\"7 wd%-.Y";
      j[72] = "MJ\u001f1VDR\u000f\u0010-4EE\f\u001d-Xw\u0011OBz\u000f V\u001e\u0005/T\u001e\u0010N\u0007 4";
      j[73] = "\r~\u0007pd^\u0005/J`[ǵ`?PpeU\u0005\"[%?;\u0010p^ee][<Vi[^Z\"A{?A\u001f-]\u0019";
      j[74] = ".\u0010$1B\u0013r\u0013~d$L~\u0015@g@^~i%5\u0019\u001cx\u000b\"`AE\u0013";
      j[75] = "?<(\u0019i/k1eC\u000e-l#\u001a\u0014h:\u0001`b\u0011qg9:6\u0003>V1f1\u0019wf|0>\u0000\u000e";
      j[76] = "\r\bm377\u0000\u0003<XFS\r\bm377\u0000\u0003<";
      j[77] = "8d\f\u000f\n >4F]`'h%\u001c\u0001\f\u0015;aCW`2k9\u0006\u000b\u0001(=;Af";
      j[78] = "}g\u0010\u0000N\u001c7'I\t/H,{\u0017\u0002x\u001fw'M_/\u0016<u\u001d\u000f\u0015\\|,\u0014";
      j[79] = "\u001e\u0004+]\\\u000f\u0018Ta\u000f6\bNE;SZ:\u001e\t`\n6\u001fYS7WQ\u0006XZ'4\u000fUD\u0001;DF\fG\u0000%4";
      j[80] = "^}hb\u0001)\u0011</!a|\u0002<J3\np\u0002<\u0012k\u001b,\f<(?]m\u0017@";
      j[81] = "h\u0007.\u0004\u001c\u0003p\u00036Vp\u0003b\u0018\u000f\u000e\u0014\u0011b>\u001e-p\b0T \u0001\u001d\u000emYkg";
      j[82] = "-K\u0019\u0002;L @Hik(/JC\u0012dL0\u000fL\u000e";
      j[83] = "@*\rjY4\u0005fZx(c\u001d:\u0002w\u007f4BgY\u001bBfM%\u0005vY7\u00075";
      j[84] = "\u0014,M\n+\u0014\u000e3T\u0019\u0011\u0006\u0003?d\u001a|\u000f\u0012\tT\u001f\u0011\u0010\u0000x@\u0004o\nSxFd";
      j[85] = "(j1k\u001ec.:{9tdx+!e\u0018V(g{2tso=-a\u0013jn4=\u0002M9ro!r\u0004`qn?\u0002";
      j[86] = "\u001841-N\u000bQm2,P{Da*uI\u0017v5n.\u0017{\u00185o/\u0010\u0017Mp6y\u0015{\u00185o/\u0010\u0017Mp6y\u0015{\u00185o/\u0010\u0017Mp6y\u0015{\u001841-N\u000bQm2,P{";
      j[87] = "\u001d\fxM\u0000c\u0011\u00178\r<d\u0011\u0002f\u001aUh(\ff\nQ\u000eOT8\u0017\rbG\u0002n\u000b<";
      j[88] = "\u001e}O2.\u001fW$L30oI$En\"8\u001e~\u00153NV\u001e|\u00124\"\u0003[%D1";
      j[89] = "\\\u001e\u007fbAt\u0019R(p0#\u0001\u000ep\u007fgt_])\u0013\tw\t\u000e(\"\f4\u000e\u0012k";
      j[90] = "r\u001c\u00105F@)EH>P%$\u0018V\u000bYC'\u0018P<N%rEP3\u0004\u001d9N\u0017:U%";
      j[91] = "\u0010\u000e6\u0003\"8\u0018_{\u0013\u001dЕ}\n:\ro7\u001dMn\u0017,]\u0010K2\u0017ga\u0019\u000beQ\u001ddL\nk[ql\u001a\\wj";
      j[92] = "1Gy:\u0006y`Oxy\u007fx2_!c\u0013Jb\u0019~4@\u001dnY~g\u0003':\u001f?|\u007f-fH%}O`0G<\u0004";
      j[93] = "/\u0006!\u0017\u007f^uH#\u0014@\u0001\"\bDS)\u0001\"t~E;\u00023H}\u0012:VO";
      j[94] = ") Kd\u007f\u0013stY+NEwuCw\u0019\u0016&!\u001f\u001bq\u0013zg\u0016#+Gh(";
      j[95] = "[0\u0004P7-RpS\u0016M\u007fW&YA\u001a(\u000fs\u0006\u0016M|Mr@Wqu\r%\u0006";
      j[96] = "6`WU\\R\u007f9TTB\"a9]\tPu6c\rW<\u001b6a\nSPNs8\\V";
      j[97] = "\u0012\u0010M\u0007\u000fkII\u0015\f\u0019\u000eD\u0014\u000b&\u0014rQ\u0018\u00078\u0001g@\u001awZLaWD\n\n\u001d?\u0012\u0015w";
      j[98] = "\u0010|x\\\u0006^\u001cg8\u001c:M\u0012q\u007f\u000b}]{,3\\Z\u0002\u0017$e\nF3\u0010|x\\\u0006^\u001cg8\u001c:";
      j[99] = "0}i(8Qw)skR_k!j6\u0005\b2}>bR\u000b;+|02Lo1?";
      j[100] = "9W\f=-!:\u0000\riQz\"Q\u001678yXYHa {5_\u0015lk\u001d";
      j[101] = "O%FP\u0000J\u001a\u007f\u001b\\\u0013(\u0018{H\u0005\u001e\u007fK*\u001c[r\u0011IcE\u001a\u001f\u0010JpE\u0003";
      j[102] = "\u000bk\n+8\u0007Q?\u0018d\tQU>\u00028^\u0002\u0004kVT6\u0007X,WllSJc";
      j[103] = "[f'v\u0018TR *+_eтZ80\f\t\u0001=!1\u0005\u0019b";
      j[104] = "\u00041X?\u0004T\ri]-K+RaE\u0005\u001eLVoc\"\u0013@]\f\u0000vC\u0011\u0003`U3\u001aG\u0006\f";
      j[105] = "\u0013\u0013^ZE$\u001e\u0018\u000f1Ƞ@\u0011\u0012\u0004J\u001a$\u000eW\u000bV";
      j[106] = ")\u001dG\u001cTc \u0018K\u0011E\u0007~GA\u0012BYyG[\u0016>ujIJ\u0018Ylk@Z{";
      j[107] = "/\\;MD_&XzN9\u0002 @\"HU0t\u0006\u007f\u0013\u0002g(\u0006 T[\u00037C/H9";
      j[108] = "3F's=8i\u00125<\fmu\u0003\"hw\u00007Ev3gb0\u0010.j\f9=D+=`1k\u00127\f";
      j[109] = "Hf{\u0007F/\na2\u001f||5y5\r\u00032\u000e.e\u000b\u0001PR!e\u001d\u001ek\u0005qc\u001f|";
      j[110] = "^\u000ebkV\u0004X\u000ftk+\u00158W%=T[\u0003\u0000u;V9_\u000fu-I\u0002\b_s/+";
      j[111] = "/~#\rI+\"urfƣO/&d\u0005\u0018 7\"|W";
      j[112] = "/\\\u0001pn8\"WP\u001bο\\s\u001dXg/fp\u001f\u0004v";
      j[113] = "\u0006yXzX\u0016C5\u000fh)A[iWg~\u0016\u0005>\u000f\u000b\u0014\u0012JmYi\u0012B\u0000?";
      j[114] = "v\u0012\u001d~\n\u001c:\u001aA|6ӳ\u0007\rY R\tf\u0005\u001avL";
      j[115] = "ueE\u001e\u0019\u0007o6E\u0018y\u0002qa\u0005\u001c\u0003\u0018ff~LBD3`\u001cK\u0017\u001cj\u000bNN\u0012\u001du;\u0003\u0018\u001d\u0004\f";
      j[116] = "dhgvidic6\u001dӥ\u0000:be}el243a";
      j[117] = "y xi<\u0015sue+\\O~d~>0}/%\"f`**)$9mF\"\u007fr%\\";
      j[118] = "\u001160\u0016l3D(5AW´z mR-/\u001f,2T5";
      j[119] = "\u001c\u0005\u0019oY]\u001aZ\u001a#g[\n\bFh\u001bL\u001d<Jo\u001b@\u0001\b\\\u0013\u001bX\u0017\u000b\u001c*\u0006KZV'#^J\u0003\u001e\u0017n\bE\u001ag";
      j[120] = "&v~a(I`&|nH\u00199ubh\u001fNc#=\u00046\u0019 }f:pI\"r";
      j[121] = "$h\u0016u\u001d5m1\u0015t\u0003Es1\u001c)\u0011\u0012$kLu}|$iKs\u0011)a0\u001dv";
      j[122] = "`}\u000e\u00165,;*RI+J7%\u0003H<\u001d`\u007fR\u0013Ps`$TI6(7x\u000bW";
      j[123] = "q\u0012V\u0015\u001f3:\u0019\u0011\u001cN\u000b$XE\bel8\"\u0016FHy\"BQ\u0012R:H\u001b\u001dMO:$\u0013K\u001bS\u000bq\u0013\u0016\u0017\u001egyE@\u000b/ow\u0012]\u0011Bi*\u001f\u0016w\u001f2#FUGRd,_,";
      j[124] = "\u0013rV$\u0017w_z\n&+Ŵbm\u0005 \u00122\u001b!\r|\u0010";
      j[125] = "Cln|nxY:l;\u0003|^~naoN\f367\u0003 \bok?<#Ch`y\u0003";
      j[126] = "|it'J\u0010g8>7)\u0018{~%2E*&9\u007fm)G'e7?I\u0000s\u007ftUCEp2%jI\u0010mpE";
      j[127] = "TW\"uE'\u0013\u000386/\"\u0003\u001a%`C\u0010W^}6\u0014G\u0003\u001d|zU{\n]+</}_\u00017mO:\u000b\u001bt\u0007";
      j[128] = "8HA\u0012h\"+O\u001f\u0005\u0004ˠW\u001a\u001a\u0018oe)M\u001a\u0000iX";
      j[129] = "(DO@#\u0014+T\u0012\u0001R\u001a4DU\u00164\r\u0015_J\u0016\u0017\u0010-ZN\u0000RJ3_S\u0007hI1\u0003B{";
      j[130] = "x.\u000bE\b]}m\fYKl$y\u001eHS\u0000\u0016-]\u0017\u0004WAj\fPQ\f\u007f,\\R^l";
      j[131] = ">exIv]un?@'em8mJ e>dmW{\u0018n53\u0012*e7liO?Uz:fVF";
      j[132] = "B\u0001\u0005&\"=K\u0005D%_`M\u001d\u001c#3R\u0019[Axa\u0005\u001fY\u0010;n=E\r\u0002t_";
      j[133] = "6KtQ;Zw\u0015w\u0000Ud\u000f1P'UBt\b7\u00044\u0003*\u000bf";
      j[134] = "P`\u0005\u0014+\u0003]kT\u007fƱgT>D\u0012&]W)Q\r";
      j[135] = "-u}\u0007\u0011q20r\u001bsp%3\u007f\u001b\u001fBqp LK\u0015%4&\u0001\t),tqGs";
      j[136] = "\rXqXnP\u000b\b;\n\u0004\\Q\be]S\t\u0001Y=1jV\b[xU;^\t\u0018";
      j[137] = "\u0001|vx7|\u0007,<*]{Q=fv1I\u0002y:.]nR!||<t\u0004#;\u0011";
      j[138] = "\u001e.Ll\u007fgBu^x.\u001fItBp)H\u001e*\u0012)t\u001f\u001e.Ll\u007fgBu^x.";
      j[139] = "R.!DdXI}(\b]8n\u001f\tu]\u001cB)0\u0000b\u0007\u0011 |";
      j[140] = "\u00076\u0007 jf\u0003f\u000b3(\u0003_p'8|lZf\u0017_*2\u0004kJ3\"dRw{";
      j[141] = "\u001esC%\u0005Z\u0013x\u0012Nf>Fp\u00171\t\u0006\u001c$\u0005~";
      j[142] = "-Lc^\nz3\u000ev\ne=*\u0018}K\u001d(*\u001c}[\u0014A)Jc\u000b\u000b h\u0014`Ze%oAjV\b#2L!0\u001cz(JuQ]$+\u001b\u001b";
      j[143] = "I\u00137\u001cXcVV8\u0000:bAU5\u0000VP\u0015\u0016jX\u0005\u0007\u0016\u00182\u0015PgQL(V:";
      j[144] = "\u000b\u001a\r\\\u0005?\u000b\u0012T\u001cy*\u0005xX\u0019\u0012>\u001fA\u001dUE,";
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
               var12 = D(313551015738143L, 0L);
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
               var23 = D(313551015738143L, 0L);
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
               var23 = D(313551015738143L, 0L);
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
         if (var8 != 222 && var8 != 'J' && var8 != 219 && var8 != 203) {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 195) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'j') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 222) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'J') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 219) {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_E4D625" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
