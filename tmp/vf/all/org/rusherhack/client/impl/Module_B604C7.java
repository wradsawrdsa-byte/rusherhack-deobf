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
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_2708;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Module_B604C7 extends ToggleableModule {
   private final EnumSetting<Enum_9E7A76> Ķ;
   private long җ;
   private final BooleanSetting ɛ;
   private final BooleanSetting É;
   private boolean ր;
   private final BooleanSetting Ҁ;
   private final BooleanSetting L;
   private final BooleanSetting ӝ;
   private final BooleanSetting Կ;
   private class_2338 Ϡ;
   private final BooleanSetting ō;
   private static final long a = C_D10D50.a(2862874128203190203L, -6785404364775310264L, MethodHandles.lookup().lookupClass()).a(11957219672539L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map i;
   private static final long j;
   private static final Object[] k = new Object[148];
   private static final String[] l = new String[148];

   @Override
   public void onDisable() {
      long var1 = a ^ 132059350252572L;
      int var10001 = 3 >> 2;
      boolean var10003 = true;
      long var10002 = -4160704617308201013L;
      this.ր = (boolean)var10001;
   }

   @Subscribe
   private void ѻ(EventPacket$Receive var1) {
      long var2 = a ^ 116867879400652L;
      EventPacket$Receive var5 = var1;
      Module_B604C7 var6 = this;

      try {
         long var7 = 1052405235623492086L;
         if (var5.getPacket() instanceof class_2708) {
            var7 = 1050057530950857998L;
            var6.toggle();
         }
      } catch (class_151 var4) {
         long var10001 = 1053137379900899390L;
         throw a(var4);
      }
   }

   @Subscribe
   private void Պ(EventUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_B604C7.a J
      // 003: ldc2_w 139800781071639
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -2346033396469825334
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_69A968.ʰ ()[Ljava/lang/String;
      // 011: astore 4
      // 013: aload 0
      // 014: astore 5
      // 016: ldc2_w -2346321354997892288
      // 019: lload 2
      // 01a: pop2
      // 01b: pop2
      // 01c: invokestatic java/lang/System.currentTimeMillis ()J
      // 01f: aload 5
      // 021: ldc2_w -2351395337813543354
      // 024: lload 2
      // 025: pop2
      // 026: pop2
      // 027: getfield org/rusherhack/client/impl/Module_B604C7.җ J
      // 02a: lsub
      // 02b: getstatic org/rusherhack/client/impl/Module_B604C7.j J
      // 02e: lcmp
      // 02f: aload 4
      // 031: ifnull 0b7
      // 034: iflt 08e
      // 037: goto 047
      // 03a: ldc2_w -2358078944526790171
      // 03d: lload 2
      // 03e: pop2
      // 03f: pop2
      // 040: checkcast net/minecraft/class_151
      // 043: invokestatic org/rusherhack/client/impl/Module_B604C7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 046: athrow
      // 047: aload 5
      // 049: dup
      // 04a: ldc2_w -2358446210422948243
      // 04d: lload 2
      // 04e: pop2
      // 04f: pop2
      // 050: getstatic org/rusherhack/core/notification/NotificationType.ERROR Lorg/rusherhack/core/notification/NotificationType;
      // 053: sipush 25860
      // 056: ldc2_w 4933595265146270631
      // 059: lload 2
      // 05a: lxor
      // 05b: pop2
      // 05c: pop
      // 05d: ldc "n{Ww^2UgN3"
      // 05f: ldc2_w -2344881530580871849
      // 062: lload 2
      // 063: pop2
      // 064: pop2
      // 065: checkcast java/lang/String
      // 068: ldc2_w -2357833952388006793
      // 06b: lload 2
      // 06c: pop2
      // 06d: pop2
      // 06e: checkcast java/lang/String
      // 071: checkcast org/rusherhack/core/notification/NotificationType
      // 074: invokevirtual org/rusherhack/client/api/feature/module/Module.sendNotification (Lorg/rusherhack/core/notification/NotificationType;Ljava/lang/String;)V
      // 077: ldc2_w -2357185059988544299
      // 07a: lload 2
      // 07b: pop2
      // 07c: pop2
      // 07d: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.toggle ()V
      // 080: return
      // 081: ldc2_w -2358078944526790171
      // 084: lload 2
      // 085: pop2
      // 086: pop2
      // 087: checkcast net/minecraft/class_151
      // 08a: invokestatic org/rusherhack/client/impl/Module_B604C7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 08d: athrow
      // 08e: aload 5
      // 090: ldc2_w -2358145042905179815
      // 093: lload 2
      // 094: pop2
      // 095: pop2
      // 096: getfield org/rusherhack/client/impl/Module_B604C7.Ķ Lorg/rusherhack/core/setting/EnumSetting;
      // 099: ldc2_w -2351217364157473933
      // 09c: lload 2
      // 09d: pop2
      // 09e: pop2
      // 09f: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0a2: checkcast org/rusherhack/client/impl/Enum_9E7A76
      // 0a5: ldc2_w -2357230719896948414
      // 0a8: lload 2
      // 0a9: pop2
      // 0aa: pop2
      // 0ab: getstatic org/rusherhack/client/impl/Enum_9E7A76.NORMAL Lorg/rusherhack/client/impl/Enum_9E7A76;
      // 0ae: ldc2_w -2357642139590570539
      // 0b1: lload 2
      // 0b2: pop2
      // 0b3: pop2
      // 0b4: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 0b7: aload 4
      // 0b9: ifnull 0ea
      // 0bc: ifeq 2df
      // 0bf: goto 0cf
      // 0c2: ldc2_w -2358078944526790171
      // 0c5: lload 2
      // 0c6: pop2
      // 0c7: pop2
      // 0c8: checkcast net/minecraft/class_151
      // 0cb: invokestatic org/rusherhack/client/impl/Module_B604C7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ce: athrow
      // 0cf: aload 5
      // 0d1: ldc2_w -2359291833704015320
      // 0d4: lload 2
      // 0d5: pop2
      // 0d6: pop2
      // 0d7: invokevirtual org/rusherhack/client/impl/Module_B604C7.Ѹ ()I
      // 0da: goto 0ea
      // 0dd: ldc2_w -2358078944526790171
      // 0e0: lload 2
      // 0e1: pop2
      // 0e2: pop2
      // 0e3: checkcast net/minecraft/class_151
      // 0e6: invokestatic org/rusherhack/client/impl/Module_B604C7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e9: athrow
      // 0ea: dup
      // 0eb: istore 1
      // 0ec: bipush -1
      // 0ed: bipush 1
      // 0ee: dup
      // 0ef: pop2
      // 0f0: if_icmpne 13a
      // 0f3: aload 5
      // 0f5: dup
      // 0f6: ldc2_w -2355883495376901152
      // 0f9: lload 2
      // 0fa: pop2
      // 0fb: pop2
      // 0fc: getstatic org/rusherhack/core/notification/NotificationType.INFO Lorg/rusherhack/core/notification/NotificationType;
      // 0ff: sipush 17829
      // 102: ldc2_w 6327132491069264651
      // 105: lload 2
      // 106: lxor
      // 107: pop2
      // 108: pop
      // 109: ldc "You do not have any blocks in your hotbar!"
      // 10b: ldc2_w -2356565908797915023
      // 10e: lload 2
      // 10f: pop2
      // 110: pop2
      // 111: checkcast java/lang/String
      // 114: ldc2_w -2357833952388006793
      // 117: lload 2
      // 118: pop2
      // 119: pop2
      // 11a: checkcast java/lang/String
      // 11d: checkcast org/rusherhack/core/notification/NotificationType
      // 120: invokevirtual org/rusherhack/client/api/feature/module/Module.sendNotification (Lorg/rusherhack/core/notification/NotificationType;Ljava/lang/String;)V
      // 123: ldc2_w -2357185059988544299
      // 126: lload 2
      // 127: pop2
      // 128: pop2
      // 129: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.toggle ()V
      // 12c: return
      // 12d: ldc2_w -2358078944526790171
      // 130: lload 2
      // 131: pop2
      // 132: pop2
      // 133: checkcast net/minecraft/class_151
      // 136: invokestatic org/rusherhack/client/impl/Module_B604C7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 139: athrow
      // 13a: ldc2_w -2344800484893848954
      // 13d: lload 2
      // 13e: pop2
      // 13f: pop2
      // 140: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 143: ldc2_w -2356182197241000458
      // 146: lload 2
      // 147: pop2
      // 148: pop2
      // 149: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 14c: ldc2_w -2345509383080174931
      // 14f: lload 2
      // 150: pop2
      // 151: pop2
      // 152: getfield net/minecraft/class_1657.field_7498 Lnet/minecraft/class_1723;
      // 155: iload 1
      // 156: ldc2_w -2359519831430081364
      // 159: lload 2
      // 15a: pop2
      // 15b: pop2
      // 15c: invokevirtual net/minecraft/class_1703.method_7611 (I)Lnet/minecraft/class_1735;
      // 15f: ldc2_w -2358887797218672543
      // 162: lload 2
      // 163: pop2
      // 164: pop2
      // 165: invokevirtual net/minecraft/class_1735.method_7677 ()Lnet/minecraft/class_1799;
      // 168: ldc2_w -2355794216711671545
      // 16b: lload 2
      // 16c: pop2
      // 16d: pop2
      // 16e: invokevirtual net/minecraft/class_1799.method_7909 ()Lnet/minecraft/class_1792;
      // 171: dup
      // 172: astore 6
      // 174: aload 4
      // 176: ifnull 1a1
      // 179: instanceof net/minecraft/class_1747
      // 17c: ifeq 1e7
      // 17f: goto 18f
      // 182: ldc2_w -2358078944526790171
      // 185: lload 2
      // 186: pop2
      // 187: pop2
      // 188: checkcast net/minecraft/class_151
      // 18b: invokestatic org/rusherhack/client/impl/Module_B604C7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 18e: athrow
      // 18f: aload 6
      // 191: goto 1a1
      // 194: ldc2_w -2358078944526790171
      // 197: lload 2
      // 198: pop2
      // 199: pop2
      // 19a: checkcast net/minecraft/class_151
      // 19d: invokestatic org/rusherhack/client/impl/Module_B604C7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1a0: athrow
      // 1a1: checkcast net/minecraft/class_1747
      // 1a4: ldc2_w -2350960370041133653
      // 1a7: lload 2
      // 1a8: pop2
      // 1a9: pop2
      // 1aa: invokevirtual net/minecraft/class_1747.method_7711 ()Lnet/minecraft/class_2248;
      // 1ad: ldc2_w -2356286932480269123
      // 1b0: lload 2
      // 1b1: pop2
      // 1b2: pop2
      // 1b3: invokevirtual net/minecraft/class_2248.method_9564 ()Lnet/minecraft/class_2680;
      // 1b6: ldc2_w -2344800484893848954
      // 1b9: lload 2
      // 1ba: pop2
      // 1bb: pop2
      // 1bc: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1bf: ldc2_w -2359801090749179002
      // 1c2: lload 2
      // 1c3: pop2
      // 1c4: pop2
      // 1c5: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 1c8: aload 5
      // 1ca: ldc2_w -2356710984196055901
      // 1cd: lload 2
      // 1ce: pop2
      // 1cf: pop2
      // 1d0: getfield org/rusherhack/client/impl/Module_B604C7.Ϡ Lnet/minecraft/class_2338;
      // 1d3: ldc2_w -2357622979382494374
      // 1d6: lload 2
      // 1d7: pop2
      // 1d8: pop2
      // 1d9: checkcast net/minecraft/class_2338
      // 1dc: checkcast net/minecraft/class_1922
      // 1df: invokevirtual net/minecraft/class_4970$class_4971.method_26220 (Lnet/minecraft/class_1922;Lnet/minecraft/class_2338;)Lnet/minecraft/class_265;
      // 1e2: dup
      // 1e3: astore 0
      // 1e4: goto 1f2
      // 1e7: ldc2_w -2356439349209907952
      // 1ea: lload 2
      // 1eb: pop2
      // 1ec: pop2
      // 1ed: invokestatic net/minecraft/class_259.method_1077 ()Lnet/minecraft/class_265;
      // 1f0: dup
      // 1f1: astore 0
      // 1f2: ldc2_w -2357105002339194488
      // 1f5: lload 2
      // 1f6: pop2
      // 1f7: pop2
      // 1f8: invokevirtual net/minecraft/class_265.method_1110 ()Z
      // 1fb: aload 4
      // 1fd: ifnull 297
      // 200: ifne 27c
      // 203: goto 213
      // 206: ldc2_w -2358078944526790171
      // 209: lload 2
      // 20a: pop2
      // 20b: pop2
      // 20c: checkcast net/minecraft/class_151
      // 20f: invokestatic org/rusherhack/client/impl/Module_B604C7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 212: athrow
      // 213: ldc2_w -2344800484893848954
      // 216: lload 2
      // 217: pop2
      // 218: pop2
      // 219: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 21c: ldc2_w -2359801090749179002
      // 21f: lload 2
      // 220: pop2
      // 221: pop2
      // 222: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 225: aload 0
      // 226: ldc2_w -2358982037467288211
      // 229: lload 2
      // 22a: pop2
      // 22b: pop2
      // 22c: invokevirtual net/minecraft/class_265.method_1107 ()Lnet/minecraft/class_238;
      // 22f: aload 5
      // 231: ldc2_w -2356710984196055901
      // 234: lload 2
      // 235: pop2
      // 236: pop2
      // 237: getfield org/rusherhack/client/impl/Module_B604C7.Ϡ Lnet/minecraft/class_2338;
      // 23a: ldc2_w -2344753441907620505
      // 23d: lload 2
      // 23e: pop2
      // 23f: pop2
      // 240: checkcast net/minecraft/class_2338
      // 243: invokevirtual net/minecraft/class_238.method_996 (Lnet/minecraft/class_2338;)Lnet/minecraft/class_238;
      // 246: ldc2_w -2346244238264832166
      // 249: lload 2
      // 24a: pop2
      // 24b: pop2
      // 24c: checkcast net/minecraft/class_238
      // 24f: invokeinterface net/minecraft/class_1941.method_18026 (Lnet/minecraft/class_238;)Z 2
      // 254: aload 4
      // 256: ifnull 297
      // 259: goto 269
      // 25c: ldc2_w -2358078944526790171
      // 25f: lload 2
      // 260: pop2
      // 261: pop2
      // 262: checkcast net/minecraft/class_151
      // 265: invokestatic org/rusherhack/client/impl/Module_B604C7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 268: athrow
      // 269: ifeq 2df
      // 26c: goto 27c
      // 26f: ldc2_w -2358078944526790171
      // 272: lload 2
      // 273: pop2
      // 274: pop2
      // 275: checkcast net/minecraft/class_151
      // 278: invokestatic org/rusherhack/client/impl/Module_B604C7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 27b: athrow
      // 27c: aload 5
      // 27e: ldc2_w -2357297887944620352
      // 281: lload 2
      // 282: pop2
      // 283: pop2
      // 284: getfield org/rusherhack/client/impl/Module_B604C7.ր Z
      // 287: goto 297
      // 28a: ldc2_w -2358078944526790171
      // 28d: lload 2
      // 28e: pop2
      // 28f: pop2
      // 290: checkcast net/minecraft/class_151
      // 293: invokestatic org/rusherhack/client/impl/Module_B604C7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 296: athrow
      // 297: aload 5
      // 299: swap
      // 29a: aload 4
      // 29c: ifnull 2d0
      // 29f: ifne 2cf
      // 2a2: goto 2b2
      // 2a5: ldc2_w -2358078944526790171
      // 2a8: lload 2
      // 2a9: pop2
      // 2aa: pop2
      // 2ab: checkcast net/minecraft/class_151
      // 2ae: invokestatic org/rusherhack/client/impl/Module_B604C7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2b1: athrow
      // 2b2: bipush 5
      // 2b3: bipush 2
      // 2b4: ishr
      // 2b5: dup
      // 2b6: dup
      // 2b7: pop2
      // 2b8: ldc2_w -2357297887944620352
      // 2bb: lload 2
      // 2bc: pop2
      // 2bd: pop2
      // 2be: putfield org/rusherhack/client/impl/Module_B604C7.ր Z
      // 2c1: return
      // 2c2: ldc2_w -2358078944526790171
      // 2c5: lload 2
      // 2c6: pop2
      // 2c7: pop2
      // 2c8: checkcast net/minecraft/class_151
      // 2cb: invokestatic org/rusherhack/client/impl/Module_B604C7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2ce: athrow
      // 2cf: iload 1
      // 2d0: bipush 3
      // 2d1: bipush 3
      // 2d2: ixor
      // 2d3: bipush 1
      // 2d4: dup
      // 2d5: pop2
      // 2d6: ldc2_w -2356417859879243602
      // 2d9: lload 2
      // 2da: pop2
      // 2db: pop2
      // 2dc: invokevirtual org/rusherhack/client/impl/Module_B604C7.Ƣ (IZ)V
      // 2df: return
   }

   private class_243 ւ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_B604C7.a J
      // 003: ldc2_w 136973638470161
      // 006: lxor
      // 007: lstore 1
      // 008: aload 0
      // 009: astore 6
      // 00b: ldc2_w 8102991504744162688
      // 00e: lload 1
      // 00f: pop2
      // 010: pop2
      // 011: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 014: ldc2_w 8091608916572267248
      // 017: lload 1
      // 018: pop2
      // 019: pop2
      // 01a: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 01d: ldc2_w 8090083981133366365
      // 020: lload 1
      // 021: pop2
      // 022: pop2
      // 023: invokevirtual net/minecraft/class_1297.method_73189 ()Lnet/minecraft/class_243;
      // 026: astore 4
      // 028: ldc2_w 8104004019535687628
      // 02b: lload 1
      // 02c: pop2
      // 02d: pop2
      // 02e: invokestatic org/rusherhack/client/impl/Module_69A968.ʰ ()[Ljava/lang/String;
      // 031: bipush 5
      // 032: bipush 3
      // 033: ishr
      // 034: bipush 1
      // 035: dup
      // 036: pop2
      // 037: istore 5
      // 039: aload 4
      // 03b: dconst_1
      // 03c: dconst_0
      // 03d: dup2_x2
      // 03e: ldc2_w 8090332027993854345
      // 041: lload 1
      // 042: pop2
      // 043: pop2
      // 044: invokevirtual net/minecraft/class_243.method_1031 (DDD)Lnet/minecraft/class_243;
      // 047: astore 0
      // 048: astore 3
      // 049: iload 5
      // 04b: tableswitch 119 0 3 29 55 77 102
      // 068: aload 4
      // 06a: bipush 0
      // 06b: ifne 0ae
      // 06e: ldc2_w 2.5
      // 071: dconst_0
      // 072: dup2
      // 073: ldc2_w 8090332027993854345
      // 076: lload 1
      // 077: pop2
      // 078: pop2
      // 079: invokevirtual net/minecraft/class_243.method_1031 (DDD)Lnet/minecraft/class_243;
      // 07c: astore 0
      // 07d: iload 5
      // 07f: goto 0c4
      // 082: aload 4
      // 084: ldc2_w -2.5
      // 087: dconst_0
      // 088: dup2
      // 089: ldc2_w 8090332027993854345
      // 08c: lload 1
      // 08d: pop2
      // 08e: pop2
      // 08f: invokevirtual net/minecraft/class_243.method_1031 (DDD)Lnet/minecraft/class_243;
      // 092: astore 0
      // 093: iload 5
      // 095: goto 0c4
      // 098: aload 4
      // 09a: dconst_0
      // 09b: dup2
      // 09c: ldc2_w 2.5
      // 09f: ldc2_w 8090332027993854345
      // 0a2: lload 1
      // 0a3: pop2
      // 0a4: pop2
      // 0a5: invokevirtual net/minecraft/class_243.method_1031 (DDD)Lnet/minecraft/class_243;
      // 0a8: astore 0
      // 0a9: iload 5
      // 0ab: goto 0c4
      // 0ae: goto 06a
      // 0b1: aload 4
      // 0b3: dconst_0
      // 0b4: dup2
      // 0b5: ldc2_w -2.5
      // 0b8: ldc2_w 8090332027993854345
      // 0bb: lload 1
      // 0bc: pop2
      // 0bd: pop2
      // 0be: invokevirtual net/minecraft/class_243.method_1031 (DDD)Lnet/minecraft/class_243;
      // 0c1: astore 0
      // 0c2: iload 5
      // 0c4: bipush 3
      // 0c5: bipush 1
      // 0c6: dup
      // 0c7: pop2
      // 0c8: if_icmpne 0da
      // 0cb: aload 0
      // 0cc: areturn
      // 0cd: ldc2_w 8088579313283284707
      // 0d0: lload 1
      // 0d1: pop2
      // 0d2: pop2
      // 0d3: checkcast net/minecraft/class_151
      // 0d6: invokestatic org/rusherhack/client/impl/Module_B604C7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d9: athrow
      // 0da: iinc 5 1
      // 0dd: aload 0
      // 0de: ldc2_w 8090483428471790286
      // 0e1: lload 1
      // 0e2: pop2
      // 0e3: pop2
      // 0e4: checkcast net/minecraft/class_243
      // 0e7: invokestatic org/rusherhack/client/api/utils/WorldUtils.getBlockPos (Lnet/minecraft/class_243;)Lnet/minecraft/class_2338;
      // 0ea: ldc2_w 8091488578494341131
      // 0ed: lload 1
      // 0ee: pop2
      // 0ef: pop2
      // 0f0: invokevirtual net/minecraft/class_2338.method_10084 ()Lnet/minecraft/class_2338;
      // 0f3: dup
      // 0f4: astore 7
      // 0f6: ldc2_w 8091488578494341131
      // 0f9: lload 1
      // 0fa: pop2
      // 0fb: pop2
      // 0fc: invokevirtual net/minecraft/class_2338.method_10084 ()Lnet/minecraft/class_2338;
      // 0ff: astore 8
      // 101: ldc2_w 8102991504744162688
      // 104: lload 1
      // 105: pop2
      // 106: pop2
      // 107: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 10a: ldc2_w 8090240502108353664
      // 10d: lload 1
      // 10e: pop2
      // 10f: pop2
      // 110: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 113: aload 7
      // 115: ldc2_w 8090960595780987783
      // 118: lload 1
      // 119: pop2
      // 11a: pop2
      // 11b: checkcast net/minecraft/class_2338
      // 11e: invokevirtual net/minecraft/class_1937.method_8320 (Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;
      // 121: ldc2_w 8102991504744162688
      // 124: lload 1
      // 125: pop2
      // 126: pop2
      // 127: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 12a: ldc2_w 8090240502108353664
      // 12d: lload 1
      // 12e: pop2
      // 12f: pop2
      // 130: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 133: aload 7
      // 135: ldc2_w 8092612118917108717
      // 138: lload 1
      // 139: pop2
      // 13a: pop2
      // 13b: checkcast net/minecraft/class_2338
      // 13e: checkcast net/minecraft/class_1922
      // 141: invokevirtual net/minecraft/class_4970$class_4971.method_26234 (Lnet/minecraft/class_1922;Lnet/minecraft/class_2338;)Z
      // 144: aload 3
      // 145: ifnull 19e
      // 148: ifne 049
      // 14b: goto 15b
      // 14e: ldc2_w 8088579313283284707
      // 151: lload 1
      // 152: pop2
      // 153: pop2
      // 154: checkcast net/minecraft/class_151
      // 157: invokestatic org/rusherhack/client/impl/Module_B604C7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 15a: athrow
      // 15b: ldc2_w 8102991504744162688
      // 15e: lload 1
      // 15f: pop2
      // 160: pop2
      // 161: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 164: ldc2_w 8090240502108353664
      // 167: lload 1
      // 168: pop2
      // 169: pop2
      // 16a: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 16d: aload 8
      // 16f: ldc2_w 8090960595780987783
      // 172: lload 1
      // 173: pop2
      // 174: pop2
      // 175: checkcast net/minecraft/class_2338
      // 178: invokevirtual net/minecraft/class_1937.method_8320 (Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;
      // 17b: ldc2_w 8102991504744162688
      // 17e: lload 1
      // 17f: pop2
      // 180: pop2
      // 181: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 184: ldc2_w 8090240502108353664
      // 187: lload 1
      // 188: pop2
      // 189: pop2
      // 18a: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 18d: aload 8
      // 18f: ldc2_w 8092612118917108717
      // 192: lload 1
      // 193: pop2
      // 194: pop2
      // 195: checkcast net/minecraft/class_2338
      // 198: checkcast net/minecraft/class_1922
      // 19b: invokevirtual net/minecraft/class_4970$class_4971.method_26234 (Lnet/minecraft/class_1922;Lnet/minecraft/class_2338;)Z
      // 19e: ifne 049
      // 1a1: aload 0
      // 1a2: aload 3
      // 1a3: ifnull 06a
      // 1a6: areturn
   }

   public Module_B604C7() {
      long var1 = a ^ 49694023885239L;
      int var10002 = 3 >> 2;
      int var10004 = 5 >> 3;
      int var10015 = 7049;
      long var10016 = 6640094169638553987L ^ var1;
      short var60 = 361;
      long var10017 = 3757879962592793455L ^ var1;
      var10017 = -2606751994104985424L;
      super("SelfBlock", "Glitches you inside of a block", ModuleCategory.WORLD);
      short var69 = 32739;
      long var10018 = 8130258379852459494L ^ var1;
      var10018 = -2606145214039240201L;
      String var70 = "w}^w";
      var10018 = -2599909300457768769L;
      this.Ķ = new EnumSetting<>(var70, Enum_9E7A76.INSTANT);
      short var61 = 27419;
      var10017 = 8541886313629137168L ^ var1;
      var10017 = -2599815185257528111L;
      String var62 = "InsideCheck";
      int var73 = 2 ^ 3;
      int var10019 = 2 ^ 3;
      var10018 = -2601884484493418256L;
      this.ӝ = new BooleanSetting(var62, Boolean.valueOf((boolean)var73));
      var10015 = (short)18645;
      var10016 = 643333611402140375L ^ var1;
      var10016 = -2606145214039240201L;
      String var54 = "h}NsNw";
      int var65 = 3 >> 1;
      int var79 = 3 >> 1;
      var10017 = -2601884484493418256L;
      this.L = new BooleanSetting(var54, Boolean.valueOf((boolean)var65));
      int var10014 = 32241;
      long var55 = 2146355623418245117L ^ var1;
      long var56 = -2599815185257528111L;
      String var47 = "Center";
      var10015 = 3 & 4;
      boolean var75 = true;
      var10016 = -2601884484493418256L;
      this.ō = new BooleanSetting(var47, Boolean.valueOf((boolean)var10015));
      int var10013 = 10385;
      long var48 = 3030163459291183765L ^ var1;
      long var49 = -2606145214039240201L;
      String var41 = "u|Vk";
      var10014 = 2 ^ 3;
      int var67 = 2 ^ 3;
      long var58 = -2601884484493418256L;
      this.É = new BooleanSetting(var41, Boolean.valueOf((boolean)var10014));
      int var10012 = 12391;
      long var42 = 5833442766821745255L ^ var1;
      long var43 = -2599815185257528111L;
      String var36 = "Obsidian";
      var10013 = 3 >> 1;
      var10015 = 3 >> 1;
      long var51 = -2601884484493418256L;
      this.Կ = new BooleanSetting(var36, Boolean.valueOf((boolean)var10013));
      int var10011 = 9712;
      long var37 = 6347188447620003839L ^ var1;
      long var38 = -2606145214039240201L;
      String var32 = "WTv_`yz_aNa";
      var10012 = 5 >> 2;
      var10014 = 5 >> 2;
      long var45 = -2601884484493418256L;
      this.Ҁ = new BooleanSetting(var32, Boolean.valueOf((boolean)var10012));
      short var10010 = 7748;
      long var33 = 8448145668586294348L ^ var1;
      long var34 = -2599815185257528111L;
      String var31 = "Skulls";
      var10011 = 4 ^ 5;
      var10013 = 4 ^ 5;
      long var40 = -2601884484493418256L;
      this.ɛ = new BooleanSetting(var31, Boolean.valueOf((boolean)var10011));
      long var10007 = -2607475061490253856L;
      var10007 = System.currentTimeMillis();
      long var10008 = -2594503905666911514L;
      this.җ = var10007;
      long var10006 = -2601789138083251819L;
      var10007 = -2599960380906498045L;
      this.Ϡ = class_2338.field_10980;
      boolean var28 = true;
      long var10005 = -2600441649976229280L;
      this.ր = (boolean)var10004;
      boolean var13 = true;
      long var10003 = -2599154037340714309L;
      this.setNotify((boolean)var10002);
      long var10001 = -2601034855324186569L;
      BooleanSetting var10000 = this.É;
      boolean var5 = true;
      Setting[] var3 = new Setting[3];
      boolean var6 = true;
      int var7 = 2 & 5;
      boolean var14 = true;
      var10005 = -2599255429133879505L;
      var3[var7] = this.Կ;
      int var8 = 2 ^ 3;
      int var16 = 2 ^ 3;
      var10005 = -2600656690424729832L;
      var3[var8] = this.Ҁ;
      boolean var18 = true;
      var10005 = -2601684779120366634L;
      var3[2] = this.ɛ;
      e<"Í">(var10000, var3, -2594592486117248901L, var1);
      boolean var9 = true;
      Setting[] var4 = new Setting[4];
      boolean var10 = true;
      int var11 = 2 & 5;
      boolean var20 = true;
      var10005 = -2606511201241419320L;
      var4[var11] = this.ӝ;
      int var12 = 5 >> 2;
      int var22 = 5 >> 2;
      var10005 = -2598800102486567119L;
      var4[var12] = this.L;
      boolean var24 = true;
      var10005 = -2606965017798240805L;
      var4[2] = this.ō;
      boolean var26 = true;
      var10005 = -2601034855324186569L;
      var4[3] = this.É;
      e<"Í">(this, var4, -2598737873521700918L, var1);
   }

   private void Ƣ(int param1, boolean param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_B604C7.a J
      // 003: ldc2_w 25017516898206
      // 006: lxor
      // 007: lstore 3
      // 008: ldc2_w -3605027136221048253
      // 00b: lload 3
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_69A968.ʰ ()[Ljava/lang/String;
      // 011: astore 5
      // 013: aload 0
      // 014: iload 1
      // 015: istore 0
      // 016: astore 1
      // 017: iload 0
      // 018: sipush 3424
      // 01b: ldc2_w 245310108717574677
      // 01e: lload 3
      // 01f: lxor
      // 020: invokedynamic l (IJ)I bsm=org/rusherhack/client/impl/Module_B604C7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 025: bipush 1
      // 026: dup
      // 027: pop2
      // 028: if_icmpge 044
      // 02b: ldc2_w -3616425913857196225
      // 02e: lload 3
      // 02f: pop2
      // 030: pop2
      // 031: getstatic net/minecraft/class_1268.field_5808 Lnet/minecraft/class_1268;
      // 034: goto 04d
      // 037: ldc2_w -3616669412985732244
      // 03a: lload 3
      // 03b: pop2
      // 03c: pop2
      // 03d: checkcast net/minecraft/class_151
      // 040: invokestatic org/rusherhack/client/impl/Module_B604C7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 043: athrow
      // 044: ldc2_w -3617287375922921200
      // 047: lload 3
      // 048: pop2
      // 049: pop2
      // 04a: getstatic net/minecraft/class_1268.field_5810 Lnet/minecraft/class_1268;
      // 04d: astore 6
      // 04f: ldc2_w -3604555949230570908
      // 052: lload 3
      // 053: pop2
      // 054: pop2
      // 055: invokestatic org/rusherhack/client/api/utils/InventoryUtils.getSelectedHotbarSlot ()I
      // 058: istore 7
      // 05a: aload 6
      // 05c: ldc2_w -3616425913857196225
      // 05f: lload 3
      // 060: pop2
      // 061: pop2
      // 062: getstatic net/minecraft/class_1268.field_5808 Lnet/minecraft/class_1268;
      // 065: if_acmpne 093
      // 068: iload 0
      // 069: sipush 7369
      // 06c: ldc2_w 3284852431286696894
      // 06f: lload 3
      // 070: lxor
      // 071: invokedynamic l (IJ)I bsm=org/rusherhack/client/impl/Module_B604C7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: bipush 1
      // 077: dup
      // 078: pop2
      // 079: isub
      // 07a: ldc2_w -3618378153349319957
      // 07d: lload 3
      // 07e: pop2
      // 07f: pop2
      // 080: invokestatic org/rusherhack/client/api/utils/InventoryUtils.setHotbarSlot (I)V
      // 083: goto 093
      // 086: ldc2_w -3616669412985732244
      // 089: lload 3
      // 08a: pop2
      // 08b: pop2
      // 08c: checkcast net/minecraft/class_151
      // 08f: invokestatic org/rusherhack/client/impl/Module_B604C7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 092: athrow
      // 093: iload 2
      // 094: aload 5
      // 096: ifnull 0f0
      // 099: ifne 182
      // 09c: goto 0ac
      // 09f: ldc2_w -3616669412985732244
      // 0a2: lload 3
      // 0a3: pop2
      // 0a4: pop2
      // 0a5: checkcast net/minecraft/class_151
      // 0a8: invokestatic org/rusherhack/client/impl/Module_B604C7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ab: athrow
      // 0ac: aload 1
      // 0ad: aload 5
      // 0af: ifnull 183
      // 0b2: goto 0c2
      // 0b5: ldc2_w -3616669412985732244
      // 0b8: lload 3
      // 0b9: pop2
      // 0ba: pop2
      // 0bb: checkcast net/minecraft/class_151
      // 0be: invokestatic org/rusherhack/client/impl/Module_B604C7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c1: athrow
      // 0c2: ldc2_w -3619188886793944808
      // 0c5: lload 3
      // 0c6: pop2
      // 0c7: pop2
      // 0c8: getfield org/rusherhack/client/impl/Module_B604C7.L Lorg/rusherhack/core/setting/BooleanSetting;
      // 0cb: ldc2_w -3614238041335805446
      // 0ce: lload 3
      // 0cf: pop2
      // 0d0: pop2
      // 0d1: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0d4: checkcast java/lang/Boolean
      // 0d7: ldc2_w -3618211588695403376
      // 0da: lload 3
      // 0db: pop2
      // 0dc: pop2
      // 0dd: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0e0: goto 0f0
      // 0e3: ldc2_w -3616669412985732244
      // 0e6: lload 3
      // 0e7: pop2
      // 0e8: pop2
      // 0e9: checkcast net/minecraft/class_151
      // 0ec: invokestatic org/rusherhack/client/impl/Module_B604C7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ef: athrow
      // 0f0: ifeq 182
      // 0f3: ldc2_w -3603740048749684721
      // 0f6: lload 3
      // 0f7: pop2
      // 0f8: pop2
      // 0f9: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0fc: ldc2_w -3619696580635271297
      // 0ff: lload 3
      // 100: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: ldc2_w -3604408423451944053
      // 108: lload 3
      // 109: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_634; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: new net/minecraft/class_2828$class_2831
      // 111: dup
      // 112: ldc2_w -3603740048749684721
      // 115: lload 3
      // 116: pop2
      // 117: pop2
      // 118: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 11b: ldc2_w -3619696580635271297
      // 11e: lload 3
      // 11f: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 124: ldc2_w -3604120726960116790
      // 127: lload 3
      // 128: invokedynamic Í (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12d: ldc_w 90.0
      // 130: ldc2_w -3603740048749684721
      // 133: lload 3
      // 134: pop2
      // 135: pop2
      // 136: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 139: ldc2_w -3619696580635271297
      // 13c: lload 3
      // 13d: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 142: ldc2_w -3618231921309811750
      // 145: lload 3
      // 146: invokedynamic Í (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14b: ldc2_w -3603740048749684721
      // 14e: lload 3
      // 14f: pop2
      // 150: pop2
      // 151: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 154: ldc2_w -3619696580635271297
      // 157: lload 3
      // 158: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15d: ldc2_w -3619904657705595342
      // 160: lload 3
      // 161: invokedynamic F (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 166: invokespecial net/minecraft/class_2828$class_2831.<init> (FFZZ)V
      // 169: ldc2_w -3617589220047299627
      // 16c: lload 3
      // 16d: invokedynamic Í (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 172: goto 182
      // 175: ldc2_w -3616669412985732244
      // 178: lload 3
      // 179: pop2
      // 17a: pop2
      // 17b: checkcast net/minecraft/class_151
      // 17e: invokestatic org/rusherhack/client/impl/Module_B604C7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 181: athrow
      // 182: aload 1
      // 183: ldc2_w -3620280308317057494
      // 186: lload 3
      // 187: pop2
      // 188: pop2
      // 189: getfield org/rusherhack/client/impl/Module_B604C7.Ϡ Lnet/minecraft/class_2338;
      // 18c: ldc2_w -3620039646175518531
      // 18f: lload 3
      // 190: pop2
      // 191: pop2
      // 192: invokevirtual net/minecraft/class_2338.method_10074 ()Lnet/minecraft/class_2338;
      // 195: astore 0
      // 196: new net/minecraft/class_3965
      // 199: dup
      // 19a: aload 0
      // 19b: ldc2_w -3604868476808865119
      // 19e: lload 3
      // 19f: pop2
      // 1a0: pop2
      // 1a1: getstatic net/minecraft/class_2350.field_11036 Lnet/minecraft/class_2350;
      // 1a4: ldc2_w -3605089373930781072
      // 1a7: lload 3
      // 1a8: pop2
      // 1a9: pop2
      // 1aa: checkcast net/minecraft/class_2350
      // 1ad: checkcast net/minecraft/class_2338
      // 1b0: invokestatic org/rusherhack/client/C_A5B9D1.ҿ (Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;)Lnet/minecraft/class_243;
      // 1b3: ldc2_w -3604868476808865119
      // 1b6: lload 3
      // 1b7: pop2
      // 1b8: pop2
      // 1b9: getstatic net/minecraft/class_2350.field_11036 Lnet/minecraft/class_2350;
      // 1bc: aload 0
      // 1bd: bipush 2
      // 1be: bipush 5
      // 1bf: iand
      // 1c0: bipush 1
      // 1c1: dup
      // 1c2: pop2
      // 1c3: invokespecial net/minecraft/class_3965.<init> (Lnet/minecraft/class_243;Lnet/minecraft/class_2350;Lnet/minecraft/class_2338;Z)V
      // 1c6: aload 6
      // 1c8: bipush 3
      // 1c9: bipush 1
      // 1ca: ishr
      // 1cb: dup
      // 1cc: dup
      // 1cd: pop2
      // 1ce: ldc2_w -3616715640686407558
      // 1d1: lload 3
      // 1d2: invokedynamic G (Ljava/lang/Object;Ljava/lang/Object;ZJJ)Z bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d7: iload 7
      // 1d9: ldc2_w -3618378153349319957
      // 1dc: lload 3
      // 1dd: pop2
      // 1de: pop2
      // 1df: invokestatic org/rusherhack/client/api/utils/InventoryUtils.setHotbarSlot (I)V
      // 1e2: aload 1
      // 1e3: ldc2_w -3619024602906650209
      // 1e6: lload 3
      // 1e7: pop2
      // 1e8: pop2
      // 1e9: invokevirtual org/rusherhack/client/impl/Module_B604C7.ւ ()Lnet/minecraft/class_243;
      // 1ec: astore 0
      // 1ed: ldc2_w -3603740048749684721
      // 1f0: lload 3
      // 1f1: pop2
      // 1f2: pop2
      // 1f3: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1f6: ldc2_w -3619696580635271297
      // 1f9: lload 3
      // 1fa: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ff: ldc2_w -3604408423451944053
      // 202: lload 3
      // 203: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_634; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 208: new net/minecraft/class_2828$class_2829
      // 20b: dup
      // 20c: aload 0
      // 20d: ldc2_w -3617353108417309390
      // 210: lload 3
      // 211: pop2
      // 212: pop2
      // 213: getfield net/minecraft/class_243.field_1352 D
      // 216: aload 0
      // 217: ldc2_w -3618056700198777786
      // 21a: lload 3
      // 21b: pop2
      // 21c: pop2
      // 21d: getfield net/minecraft/class_243.field_1351 D
      // 220: aload 0
      // 221: ldc2_w -3618888128290062731
      // 224: lload 3
      // 225: pop2
      // 226: pop2
      // 227: getfield net/minecraft/class_243.field_1350 D
      // 22a: bipush 3
      // 22b: bipush 3
      // 22c: ixor
      // 22d: bipush 1
      // 22e: dup
      // 22f: pop2
      // 230: ldc2_w -3603740048749684721
      // 233: lload 3
      // 234: pop2
      // 235: pop2
      // 236: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 239: ldc2_w -3619696580635271297
      // 23c: lload 3
      // 23d: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 242: ldc2_w -3619904657705595342
      // 245: lload 3
      // 246: invokedynamic F (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24b: invokespecial net/minecraft/class_2828$class_2829.<init> (DDDZZ)V
      // 24e: ldc2_w -3617589220047299627
      // 251: lload 3
      // 252: invokedynamic Í (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 257: pop
      // 258: return
   }

   @Override
   public void onEnable() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_B604C7.a J
      // 003: ldc2_w 96445781391677
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w -4369864257830282016
      // 00b: lload 1
      // 00c: invokedynamic G (JJ)[Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 3
      // 012: aload 0
      // 013: astore 4
      // 015: ldc2_w -4368578552785660244
      // 018: lload 1
      // 019: invokedynamic ï (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01e: ldc2_w -4366520952461798948
      // 021: lload 1
      // 022: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 027: aload 3
      // 028: ifnull 063
      // 02b: ifnonnull 051
      // 02e: goto 03b
      // 031: ldc2_w -4365040117463118385
      // 034: lload 1
      // 035: invokedynamic G (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03a: athrow
      // 03b: aload 4
      // 03d: ldc2_w -4367453428269876993
      // 040: lload 1
      // 041: invokedynamic Í (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 046: return
      // 047: ldc2_w -4365040117463118385
      // 04a: lload 1
      // 04b: invokedynamic G (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 050: athrow
      // 051: ldc2_w -4368578552785660244
      // 054: lload 1
      // 055: invokedynamic ï (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a: ldc2_w -4366520952461798948
      // 05d: lload 1
      // 05e: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 063: ldc2_w -4362442188653655969
      // 066: lload 1
      // 067: invokedynamic Í (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06c: ldc2_w -4362331938307704384
      // 06f: lload 1
      // 070: invokedynamic Í (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338$class_2339; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 075: astore 0
      // 076: ldc2_w -4368578552785660244
      // 079: lload 1
      // 07a: invokedynamic ï (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07f: ldc2_w -4366520952461798948
      // 082: lload 1
      // 083: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 088: ldc2_w -4370731512899967132
      // 08b: lload 1
      // 08c: invokedynamic Í (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 091: ldc2_w -4368578552785660244
      // 094: lload 1
      // 095: invokedynamic ï (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09a: ldc2_w -4366520952461798948
      // 09d: lload 1
      // 09e: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: ldc2_w -4370731512899967132
      // 0a6: lload 1
      // 0a7: invokedynamic Í (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ac: ldc2_w -4366130858813365584
      // 0af: lload 1
      // 0b0: invokedynamic G (DJJ)D bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b5: dsub
      // 0b6: ldc2_w -4366427683250221967
      // 0b9: lload 1
      // 0ba: invokedynamic G (DJJ)D bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bf: ldc2_w 0.2
      // 0c2: dcmpl
      // 0c3: aload 3
      // 0c4: ifnull 115
      // 0c7: ifle 0e2
      // 0ca: goto 0d7
      // 0cd: ldc2_w -4365040117463118385
      // 0d0: lload 1
      // 0d1: invokedynamic G (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d6: athrow
      // 0d7: aload 0
      // 0d8: ldc2_w -4366636925762432217
      // 0db: lload 1
      // 0dc: invokedynamic Í (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: astore 0
      // 0e2: aload 4
      // 0e4: dup
      // 0e5: ldc2_w -4370152198047209622
      // 0e8: lload 1
      // 0e9: invokedynamic G (JJ)J bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee: ldc2_w -4362858890200470932
      // 0f1: lload 1
      // 0f2: invokedynamic t (Ljava/lang/Object;JJJ)V bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f7: ldc2_w -4370262562805929662
      // 0fa: lload 1
      // 0fb: invokedynamic F (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: ldc2_w -4362610549146073255
      // 103: lload 1
      // 104: invokedynamic Í (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 109: checkcast java/lang/Boolean
      // 10c: ldc2_w -4365458301838370253
      // 10f: lload 1
      // 110: invokedynamic Í (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 115: aload 3
      // 116: ifnull 1d6
      // 119: ifeq 1bb
      // 11c: goto 129
      // 11f: ldc2_w -4365040117463118385
      // 122: lload 1
      // 123: invokedynamic G (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: athrow
      // 129: ldc2_w -4368578552785660244
      // 12c: lload 1
      // 12d: invokedynamic ï (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 132: ldc2_w -4365564758825384020
      // 135: lload 1
      // 136: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13b: aload 0
      // 13c: ldc2_w -4367094230495012693
      // 13f: lload 1
      // 140: invokedynamic Í (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 145: ldc2_w -4369941519110785440
      // 148: lload 1
      // 149: invokedynamic Í (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14e: aload 3
      // 14f: ifnull 1d6
      // 152: goto 15f
      // 155: ldc2_w -4365040117463118385
      // 158: lload 1
      // 159: invokedynamic G (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15e: athrow
      // 15f: ifeq 1bb
      // 162: goto 16f
      // 165: ldc2_w -4365040117463118385
      // 168: lload 1
      // 169: invokedynamic G (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16e: athrow
      // 16f: ldc2_w -4364210996534795705
      // 172: lload 1
      // 173: invokedynamic ï (JJ)Lorg/rusherhack/core/notification/NotificationType; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 178: sipush 21829
      // 17b: ldc2_w 6013630741564399566
      // 17e: lload 1
      // 17f: lxor
      // 180: invokedynamic u (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_B604C7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 185: ldc2_w -4368660715872630403
      // 188: lload 1
      // 189: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18e: aload 4
      // 190: dup_x2
      // 191: dup_x2
      // 192: ldc2_w -4370262562805929662
      // 195: lload 1
      // 196: invokedynamic F (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19b: invokevirtual java/lang/Object.hashCode ()I
      // 19e: ldc2_w -4368723413449836551
      // 1a1: lload 1
      // 1a2: invokedynamic Í (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a7: ldc2_w -4367453428269876993
      // 1aa: lload 1
      // 1ab: invokedynamic Í (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b0: return
      // 1b1: ldc2_w -4365040117463118385
      // 1b4: lload 1
      // 1b5: invokedynamic G (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ba: athrow
      // 1bb: ldc2_w -4368578552785660244
      // 1be: lload 1
      // 1bf: invokedynamic ï (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c4: ldc2_w -4366520952461798948
      // 1c7: lload 1
      // 1c8: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cd: ldc2_w -4365619389640837767
      // 1d0: lload 1
      // 1d1: invokedynamic Í (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d6: aload 3
      // 1d7: ifnull 234
      // 1da: ifne 229
      // 1dd: goto 1ea
      // 1e0: ldc2_w -4365040117463118385
      // 1e3: lload 1
      // 1e4: invokedynamic G (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e9: athrow
      // 1ea: aload 4
      // 1ec: dup
      // 1ed: ldc2_w -4364210996534795705
      // 1f0: lload 1
      // 1f1: invokedynamic ï (JJ)Lorg/rusherhack/core/notification/NotificationType; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f6: sipush 24438
      // 1f9: ldc2_w 4896529787091359217
      // 1fc: lload 1
      // 1fd: lxor
      // 1fe: invokedynamic u (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_B604C7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 203: ldc2_w -4367960193068098469
      // 206: lload 1
      // 207: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20c: ldc2_w -4364724637290880931
      // 20f: lload 1
      // 210: invokedynamic Í (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 215: ldc2_w -4367453428269876993
      // 218: lload 1
      // 219: invokedynamic Í (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21e: return
      // 21f: ldc2_w -4365040117463118385
      // 222: lload 1
      // 223: invokedynamic G (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 228: athrow
      // 229: aload 4
      // 22b: ldc2_w -4366182657051556350
      // 22e: lload 1
      // 22f: invokedynamic Í (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 234: dup
      // 235: istore 5
      // 237: aload 3
      // 238: ifnull 2ae
      // 23b: bipush -1
      // 23c: bipush 1
      // 23d: dup
      // 23e: pop2
      // 23f: if_icmpne 28e
      // 242: goto 24f
      // 245: ldc2_w -4365040117463118385
      // 248: lload 1
      // 249: invokedynamic G (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24e: athrow
      // 24f: aload 4
      // 251: dup
      // 252: ldc2_w -4364210996534795705
      // 255: lload 1
      // 256: invokedynamic ï (JJ)Lorg/rusherhack/core/notification/NotificationType; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25b: sipush 23816
      // 25e: ldc2_w 7427110976412915589
      // 261: lload 1
      // 262: lxor
      // 263: invokedynamic u (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_B604C7.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 268: ldc2_w -4368660715872630403
      // 26b: lload 1
      // 26c: invokedynamic G (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 271: ldc2_w -4364724637290880931
      // 274: lload 1
      // 275: invokedynamic Í (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27a: ldc2_w -4367453428269876993
      // 27d: lload 1
      // 27e: invokedynamic Í (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 283: return
      // 284: ldc2_w -4365040117463118385
      // 287: lload 1
      // 288: invokedynamic G (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28d: athrow
      // 28e: aload 4
      // 290: ldc2_w -4370662464565932719
      // 293: lload 1
      // 294: invokedynamic F (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 299: ldc2_w -4362610549146073255
      // 29c: lload 1
      // 29d: invokedynamic Í (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a2: checkcast java/lang/Boolean
      // 2a5: ldc2_w -4365458301838370253
      // 2a8: lload 1
      // 2a9: invokedynamic Í (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ae: aload 3
      // 2af: ifnull 3bd
      // 2b2: ifeq 389
      // 2b5: goto 2c2
      // 2b8: ldc2_w -4365040117463118385
      // 2bb: lload 1
      // 2bc: invokedynamic G (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c1: athrow
      // 2c2: aload 0
      // 2c3: dup
      // 2c4: ldc2_w -4364542747896842185
      // 2c7: lload 1
      // 2c8: invokedynamic Í (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2cd: i2d
      // 2ce: ldc2_w 0.5
      // 2d1: dadd
      // 2d2: dstore 6
      // 2d4: ldc2_w -4368295079624775269
      // 2d7: lload 1
      // 2d8: invokedynamic Í (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2dd: i2d
      // 2de: ldc2_w 0.5
      // 2e1: dadd
      // 2e2: dstore 8
      // 2e4: ldc2_w -4368578552785660244
      // 2e7: lload 1
      // 2e8: invokedynamic ï (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ed: ldc2_w -4366520952461798948
      // 2f0: lload 1
      // 2f1: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f6: dload 6
      // 2f8: ldc2_w -4368578552785660244
      // 2fb: lload 1
      // 2fc: invokedynamic ï (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 301: ldc2_w -4366520952461798948
      // 304: lload 1
      // 305: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30a: ldc2_w -4370731512899967132
      // 30d: lload 1
      // 30e: invokedynamic Í (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 313: dload 8
      // 315: ldc2_w -4366907718629794227
      // 318: lload 1
      // 319: invokedynamic Í (Ljava/lang/Object;DDDJJ)V bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31e: ldc2_w -4368578552785660244
      // 321: lload 1
      // 322: invokedynamic ï (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 327: ldc2_w -4366520952461798948
      // 32a: lload 1
      // 32b: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 330: ldc2_w -4370232347622664920
      // 333: lload 1
      // 334: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_634; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 339: new net/minecraft/class_2828$class_2829
      // 33c: dup
      // 33d: dload 6
      // 33f: ldc2_w -4368578552785660244
      // 342: lload 1
      // 343: invokedynamic ï (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 348: ldc2_w -4366520952461798948
      // 34b: lload 1
      // 34c: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 351: ldc2_w -4370731512899967132
      // 354: lload 1
      // 355: invokedynamic Í (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35a: dload 8
      // 35c: bipush 4
      // 35d: bipush 5
      // 35e: ixor
      // 35f: dup
      // 360: dup
      // 361: pop2
      // 362: ldc2_w -4368578552785660244
      // 365: lload 1
      // 366: invokedynamic ï (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36b: ldc2_w -4366520952461798948
      // 36e: lload 1
      // 36f: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 374: ldc2_w -4368277698643885935
      // 377: lload 1
      // 378: invokedynamic F (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37d: invokespecial net/minecraft/class_2828$class_2829.<init> (DDDZZ)V
      // 380: ldc2_w -4365961996303903370
      // 383: lload 1
      // 384: invokedynamic Í (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 389: aload 4
      // 38b: dup
      // 38c: aload 0
      // 38d: ldc2_w -4370033283543084410
      // 390: lload 1
      // 391: invokedynamic Í (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 396: ldc2_w -4368087796534706039
      // 399: lload 1
      // 39a: invokedynamic t (Ljava/lang/Object;Lnet/minecraft/class_2338;JJ)V bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39f: ldc2_w -4365106234804222605
      // 3a2: lload 1
      // 3a3: invokedynamic F (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/EnumSetting; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a8: ldc2_w -4362610549146073255
      // 3ab: lload 1
      // 3ac: invokedynamic Í (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b1: checkcast org/rusherhack/client/impl/Enum_9E7A76
      // 3b4: ldc2_w -4364834540732114519
      // 3b7: lload 1
      // 3b8: invokedynamic Í (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3bd: lookupswitch 1272 2 0 27 1 89
      // 3d8: ldc2_w -4368578552785660244
      // 3db: lload 1
      // 3dc: invokedynamic ï (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e1: bipush 0
      // 3e2: ifne 413
      // 3e5: ldc2_w -4366520952461798948
      // 3e8: lload 1
      // 3e9: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ee: ldc2_w -4367812207100232152
      // 3f1: lload 1
      // 3f2: invokedynamic Í (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f7: aload 4
      // 3f9: bipush 5
      // 3fa: bipush 3
      // 3fb: ishr
      // 3fc: bipush 1
      // 3fd: dup
      // 3fe: pop2
      // 3ff: ldc2_w -4367617951601829142
      // 402: lload 1
      // 403: invokedynamic t (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 408: return
      // 409: ldc2_w -4365040117463118385
      // 40c: lload 1
      // 40d: invokedynamic G (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 412: athrow
      // 413: goto 3e1
      // 416: ldc2_w -4368578552785660244
      // 419: lload 1
      // 41a: invokedynamic ï (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41f: ldc2_w -4366520952461798948
      // 422: lload 1
      // 423: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 428: ldc2_w -4370232347622664920
      // 42b: lload 1
      // 42c: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_634; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 431: new net/minecraft/class_2828$class_2829
      // 434: dup
      // 435: ldc2_w -4368578552785660244
      // 438: lload 1
      // 439: invokedynamic ï (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43e: ldc2_w -4366520952461798948
      // 441: lload 1
      // 442: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 447: ldc2_w -4368018076535636261
      // 44a: lload 1
      // 44b: invokedynamic Í (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 450: ldc2_w -4368578552785660244
      // 453: lload 1
      // 454: invokedynamic ï (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 459: ldc2_w -4366520952461798948
      // 45c: lload 1
      // 45d: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 462: ldc2_w -4370731512899967132
      // 465: lload 1
      // 466: invokedynamic Í (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46b: ldc2_w 0.42
      // 46e: dadd
      // 46f: ldc2_w -4368578552785660244
      // 472: lload 1
      // 473: invokedynamic ï (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 478: ldc2_w -4366520952461798948
      // 47b: lload 1
      // 47c: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 481: ldc2_w -4364194028042986024
      // 484: lload 1
      // 485: invokedynamic Í (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48a: bipush 3
      // 48b: bipush 2
      // 48c: ishr
      // 48d: bipush 1
      // 48e: dup
      // 48f: pop2
      // 490: ldc2_w -4368578552785660244
      // 493: lload 1
      // 494: invokedynamic ï (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 499: ldc2_w -4366520952461798948
      // 49c: lload 1
      // 49d: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a2: ldc2_w -4368277698643885935
      // 4a5: lload 1
      // 4a6: invokedynamic F (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ab: invokespecial net/minecraft/class_2828$class_2829.<init> (DDDZZ)V
      // 4ae: ldc2_w -4365961996303903370
      // 4b1: lload 1
      // 4b2: invokedynamic Í (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b7: ldc2_w -4368578552785660244
      // 4ba: lload 1
      // 4bb: invokedynamic ï (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c0: ldc2_w -4366520952461798948
      // 4c3: lload 1
      // 4c4: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c9: ldc2_w -4370232347622664920
      // 4cc: lload 1
      // 4cd: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_634; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d2: new net/minecraft/class_2828$class_2829
      // 4d5: dup
      // 4d6: ldc2_w -4368578552785660244
      // 4d9: lload 1
      // 4da: invokedynamic ï (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4df: ldc2_w -4366520952461798948
      // 4e2: lload 1
      // 4e3: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e8: ldc2_w -4368018076535636261
      // 4eb: lload 1
      // 4ec: invokedynamic Í (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f1: ldc2_w -4368578552785660244
      // 4f4: lload 1
      // 4f5: invokedynamic ï (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4fa: ldc2_w -4366520952461798948
      // 4fd: lload 1
      // 4fe: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 503: ldc2_w -4370731512899967132
      // 506: lload 1
      // 507: invokedynamic Í (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50c: ldc2_w 0.753
      // 50f: dadd
      // 510: ldc2_w -4368578552785660244
      // 513: lload 1
      // 514: invokedynamic ï (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 519: ldc2_w -4366520952461798948
      // 51c: lload 1
      // 51d: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 522: ldc2_w -4364194028042986024
      // 525: lload 1
      // 526: invokedynamic Í (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52b: bipush 5
      // 52c: bipush 3
      // 52d: ishr
      // 52e: bipush 1
      // 52f: dup
      // 530: pop2
      // 531: ldc2_w -4368578552785660244
      // 534: lload 1
      // 535: invokedynamic ï (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53a: ldc2_w -4366520952461798948
      // 53d: lload 1
      // 53e: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 543: ldc2_w -4368277698643885935
      // 546: lload 1
      // 547: invokedynamic F (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54c: invokespecial net/minecraft/class_2828$class_2829.<init> (DDDZZ)V
      // 54f: ldc2_w -4365961996303903370
      // 552: lload 1
      // 553: invokedynamic Í (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 558: ldc2_w -4368578552785660244
      // 55b: lload 1
      // 55c: invokedynamic ï (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 561: ldc2_w -4366520952461798948
      // 564: lload 1
      // 565: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56a: ldc2_w -4370232347622664920
      // 56d: lload 1
      // 56e: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_634; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 573: new net/minecraft/class_2828$class_2829
      // 576: dup
      // 577: ldc2_w -4368578552785660244
      // 57a: lload 1
      // 57b: invokedynamic ï (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 580: ldc2_w -4366520952461798948
      // 583: lload 1
      // 584: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 589: ldc2_w -4368018076535636261
      // 58c: lload 1
      // 58d: invokedynamic Í (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 592: ldc2_w -4368578552785660244
      // 595: lload 1
      // 596: invokedynamic ï (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59b: ldc2_w -4366520952461798948
      // 59e: lload 1
      // 59f: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a4: ldc2_w -4370731512899967132
      // 5a7: lload 1
      // 5a8: invokedynamic Í (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5ad: dconst_1
      // 5ae: dadd
      // 5af: ldc2_w -4368578552785660244
      // 5b2: lload 1
      // 5b3: invokedynamic ï (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b8: ldc2_w -4366520952461798948
      // 5bb: lload 1
      // 5bc: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c1: ldc2_w -4364194028042986024
      // 5c4: lload 1
      // 5c5: invokedynamic Í (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5ca: bipush 3
      // 5cb: bipush 2
      // 5cc: ishr
      // 5cd: bipush 1
      // 5ce: dup
      // 5cf: pop2
      // 5d0: ldc2_w -4368578552785660244
      // 5d3: lload 1
      // 5d4: invokedynamic ï (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d9: ldc2_w -4366520952461798948
      // 5dc: lload 1
      // 5dd: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e2: ldc2_w -4368277698643885935
      // 5e5: lload 1
      // 5e6: invokedynamic F (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5eb: invokespecial net/minecraft/class_2828$class_2829.<init> (DDDZZ)V
      // 5ee: aload 3
      // 5ef: ifnull 7a0
      // 5f2: ldc2_w -4365961996303903370
      // 5f5: lload 1
      // 5f6: invokedynamic Í (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5fb: aload 4
      // 5fd: ldc2_w -4366996755130871877
      // 600: lload 1
      // 601: invokedynamic F (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 606: ldc2_w -4362610549146073255
      // 609: lload 1
      // 60a: invokedynamic Í (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60f: checkcast java/lang/Boolean
      // 612: ldc2_w -4365458301838370253
      // 615: lload 1
      // 616: invokedynamic Í (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61b: ifeq 6fb
      // 61e: goto 62b
      // 621: ldc2_w -4365040117463118385
      // 624: lload 1
      // 625: invokedynamic G (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62a: athrow
      // 62b: ldc2_w -4368578552785660244
      // 62e: lload 1
      // 62f: invokedynamic ï (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 634: ldc2_w -4366520952461798948
      // 637: lload 1
      // 638: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63d: ldc2_w -4370232347622664920
      // 640: lload 1
      // 641: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_634; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 646: new net/minecraft/class_2828$class_2830
      // 649: dup
      // 64a: ldc2_w -4368578552785660244
      // 64d: lload 1
      // 64e: invokedynamic ï (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 653: ldc2_w -4366520952461798948
      // 656: lload 1
      // 657: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65c: ldc2_w -4368018076535636261
      // 65f: lload 1
      // 660: invokedynamic Í (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 665: ldc2_w -4368578552785660244
      // 668: lload 1
      // 669: invokedynamic ï (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66e: ldc2_w -4366520952461798948
      // 671: lload 1
      // 672: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 677: ldc2_w -4370731512899967132
      // 67a: lload 1
      // 67b: invokedynamic Í (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 680: ldc2_w 1.16
      // 683: dadd
      // 684: ldc2_w -4368578552785660244
      // 687: lload 1
      // 688: invokedynamic ï (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68d: ldc2_w -4366520952461798948
      // 690: lload 1
      // 691: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 696: ldc2_w -4364194028042986024
      // 699: lload 1
      // 69a: invokedynamic Í (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69f: ldc2_w -4368578552785660244
      // 6a2: lload 1
      // 6a3: invokedynamic ï (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a8: ldc2_w -4366520952461798948
      // 6ab: lload 1
      // 6ac: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b1: ldc2_w -4370507885087267479
      // 6b4: lload 1
      // 6b5: invokedynamic Í (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6ba: ldc_w 90.0
      // 6bd: bipush 3
      // 6be: bipush 3
      // 6bf: ixor
      // 6c0: bipush 1
      // 6c1: dup
      // 6c2: pop2
      // 6c3: ldc2_w -4368578552785660244
      // 6c6: lload 1
      // 6c7: invokedynamic ï (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6cc: ldc2_w -4366520952461798948
      // 6cf: lload 1
      // 6d0: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d5: ldc2_w -4368277698643885935
      // 6d8: lload 1
      // 6d9: invokedynamic F (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6de: invokespecial net/minecraft/class_2828$class_2830.<init> (DDDFFZZ)V
      // 6e1: ldc2_w -4365961996303903370
      // 6e4: lload 1
      // 6e5: invokedynamic Í (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6ea: aload 3
      // 6eb: ifnonnull 7a9
      // 6ee: goto 6fb
      // 6f1: ldc2_w -4365040117463118385
      // 6f4: lload 1
      // 6f5: invokedynamic G (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6fa: athrow
      // 6fb: ldc2_w -4368578552785660244
      // 6fe: lload 1
      // 6ff: invokedynamic ï (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 704: ldc2_w -4366520952461798948
      // 707: lload 1
      // 708: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 70d: ldc2_w -4370232347622664920
      // 710: lload 1
      // 711: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_634; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 716: new net/minecraft/class_2828$class_2829
      // 719: dup
      // 71a: ldc2_w -4368578552785660244
      // 71d: lload 1
      // 71e: invokedynamic ï (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 723: ldc2_w -4366520952461798948
      // 726: lload 1
      // 727: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72c: ldc2_w -4368018076535636261
      // 72f: lload 1
      // 730: invokedynamic Í (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 735: ldc2_w -4368578552785660244
      // 738: lload 1
      // 739: invokedynamic ï (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73e: ldc2_w -4366520952461798948
      // 741: lload 1
      // 742: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 747: ldc2_w -4370731512899967132
      // 74a: lload 1
      // 74b: invokedynamic Í (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 750: ldc2_w 1.16
      // 753: dadd
      // 754: ldc2_w -4368578552785660244
      // 757: lload 1
      // 758: invokedynamic ï (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75d: ldc2_w -4366520952461798948
      // 760: lload 1
      // 761: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 766: ldc2_w -4364194028042986024
      // 769: lload 1
      // 76a: invokedynamic Í (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 76f: bipush 3
      // 770: bipush 4
      // 771: iand
      // 772: bipush 1
      // 773: dup
      // 774: pop2
      // 775: ldc2_w -4368578552785660244
      // 778: lload 1
      // 779: invokedynamic ï (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77e: ldc2_w -4366520952461798948
      // 781: lload 1
      // 782: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 787: ldc2_w -4368277698643885935
      // 78a: lload 1
      // 78b: invokedynamic F (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 790: invokespecial net/minecraft/class_2828$class_2829.<init> (DDDZZ)V
      // 793: goto 7a0
      // 796: ldc2_w -4365040117463118385
      // 799: lload 1
      // 79a: invokedynamic G (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79f: athrow
      // 7a0: ldc2_w -4365961996303903370
      // 7a3: lload 1
      // 7a4: invokedynamic Í (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a9: ldc2_w -4368578552785660244
      // 7ac: lload 1
      // 7ad: invokedynamic ï (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b2: ldc2_w -4366520952461798948
      // 7b5: lload 1
      // 7b6: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7bb: ldc2_w -4368578552785660244
      // 7be: lload 1
      // 7bf: invokedynamic ï (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c4: ldc2_w -4366520952461798948
      // 7c7: lload 1
      // 7c8: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7cd: ldc2_w -4368018076535636261
      // 7d0: lload 1
      // 7d1: invokedynamic Í (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d6: ldc2_w -4368578552785660244
      // 7d9: lload 1
      // 7da: invokedynamic ï (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7df: ldc2_w -4366520952461798948
      // 7e2: lload 1
      // 7e3: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e8: ldc2_w -4370731512899967132
      // 7eb: lload 1
      // 7ec: invokedynamic Í (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f1: ldc2_w 1.16
      // 7f4: dadd
      // 7f5: ldc2_w -4368578552785660244
      // 7f8: lload 1
      // 7f9: invokedynamic ï (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7fe: ldc2_w -4366520952461798948
      // 801: lload 1
      // 802: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 807: ldc2_w -4364194028042986024
      // 80a: lload 1
      // 80b: invokedynamic Í (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 810: ldc2_w -4366907718629794227
      // 813: lload 1
      // 814: invokedynamic Í (Ljava/lang/Object;DDDJJ)V bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 819: iload 5
      // 81b: aload 4
      // 81d: dup_x1
      // 81e: ldc2_w -4366996755130871877
      // 821: lload 1
      // 822: invokedynamic F (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 827: ldc2_w -4362610549146073255
      // 82a: lload 1
      // 82b: invokedynamic Í (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 830: checkcast java/lang/Boolean
      // 833: ldc2_w -4365458301838370253
      // 836: lload 1
      // 837: invokedynamic Í (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 83c: ldc2_w -4366667675042190204
      // 83f: lload 1
      // 840: invokedynamic Í (Ljava/lang/Object;IZJJ)V bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 845: ldc2_w -4368578552785660244
      // 848: lload 1
      // 849: invokedynamic ï (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84e: ldc2_w -4366520952461798948
      // 851: lload 1
      // 852: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 857: ldc2_w -4368578552785660244
      // 85a: lload 1
      // 85b: invokedynamic ï (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 860: ldc2_w -4366520952461798948
      // 863: lload 1
      // 864: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 869: ldc2_w -4368018076535636261
      // 86c: lload 1
      // 86d: invokedynamic Í (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 872: ldc2_w -4368578552785660244
      // 875: lload 1
      // 876: invokedynamic ï (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 87b: ldc2_w -4366520952461798948
      // 87e: lload 1
      // 87f: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 884: ldc2_w -4370731512899967132
      // 887: lload 1
      // 888: invokedynamic Í (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 88d: ldc2_w 1.16
      // 890: dsub
      // 891: ldc2_w -4368578552785660244
      // 894: lload 1
      // 895: invokedynamic ï (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89a: ldc2_w -4366520952461798948
      // 89d: lload 1
      // 89e: invokedynamic F (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8a3: ldc2_w -4364194028042986024
      // 8a6: lload 1
      // 8a7: invokedynamic Í (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8ac: ldc2_w -4366907718629794227
      // 8af: lload 1
      // 8b0: invokedynamic Í (Ljava/lang/Object;DDDJJ)V bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8b5: return
   }

   private int Ѹ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_B604C7.a J
      // 003: ldc2_w 119071826825774
      // 006: lxor
      // 007: lstore 1
      // 008: aload 0
      // 009: astore 4
      // 00b: ldc2_w 2902609955416930291
      // 00e: lload 1
      // 00f: invokedynamic G (JJ)[Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 014: bipush -1
      // 015: bipush 1
      // 016: dup
      // 017: pop2
      // 018: istore 0
      // 019: astore 3
      // 01a: aload 4
      // 01c: ldc2_w 2917776126944934830
      // 01f: lload 1
      // 020: invokedynamic F (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 025: ldc2_w 2911541071936498762
      // 028: lload 1
      // 029: invokedynamic Í (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02e: checkcast java/lang/Boolean
      // 031: ldc2_w 2916640623351968032
      // 034: lload 1
      // 035: invokedynamic Í (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03a: aload 3
      // 03b: ifnull 1b2
      // 03e: ifeq 19a
      // 041: goto 04e
      // 044: ldc2_w 2918183986913273564
      // 047: lload 1
      // 048: invokedynamic G (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04d: athrow
      // 04e: aload 4
      // 050: ldc2_w 2915191858108613814
      // 053: lload 1
      // 054: invokedynamic F (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 059: ldc2_w 2911541071936498762
      // 05c: lload 1
      // 05d: invokedynamic Í (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 062: checkcast java/lang/Boolean
      // 065: ldc2_w 2916640623351968032
      // 068: lload 1
      // 069: invokedynamic Í (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06e: aload 3
      // 06f: ifnull 0ad
      // 072: goto 07f
      // 075: ldc2_w 2918183986913273564
      // 078: lload 1
      // 079: invokedynamic G (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07e: athrow
      // 07f: ifeq 0ac
      // 082: goto 08f
      // 085: ldc2_w 2918183986913273564
      // 088: lload 1
      // 089: invokedynamic G (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e: athrow
      // 08f: ldc2_w 2917070825471167969
      // 092: lload 1
      // 093: invokedynamic ï (JJ)Lnet/minecraft/class_1792; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 098: bipush 1
      // 099: dup
      // 09a: pop2
      // 09b: bipush 3
      // 09c: bipush 5
      // 09d: iand
      // 09e: dup
      // 09f: dup_x1
      // 0a0: dup
      // 0a1: pop2
      // 0a2: ldc2_w 2911466717809478370
      // 0a5: lload 1
      // 0a6: invokedynamic G (Ljava/lang/Object;ZZJJ)I bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: istore 0
      // 0ac: iload 0
      // 0ad: bipush -1
      // 0ae: bipush 1
      // 0af: dup
      // 0b0: pop2
      // 0b1: aload 3
      // 0b2: ifnull 139
      // 0b5: if_icmpne 123
      // 0b8: goto 0c5
      // 0bb: ldc2_w 2918183986913273564
      // 0be: lload 1
      // 0bf: invokedynamic G (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: athrow
      // 0c5: aload 4
      // 0c7: ldc2_w 2914354512634928257
      // 0ca: lload 1
      // 0cb: invokedynamic F (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d0: ldc2_w 2911541071936498762
      // 0d3: lload 1
      // 0d4: invokedynamic Í (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9: checkcast java/lang/Boolean
      // 0dc: ldc2_w 2916640623351968032
      // 0df: lload 1
      // 0e0: invokedynamic Í (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e5: aload 3
      // 0e6: ifnull 124
      // 0e9: goto 0f6
      // 0ec: ldc2_w 2918183986913273564
      // 0ef: lload 1
      // 0f0: invokedynamic G (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5: athrow
      // 0f6: ifeq 123
      // 0f9: goto 106
      // 0fc: ldc2_w 2918183986913273564
      // 0ff: lload 1
      // 100: invokedynamic G (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: athrow
      // 106: ldc2_w 2902788999870507874
      // 109: lload 1
      // 10a: invokedynamic ï (JJ)Lnet/minecraft/class_1792; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: bipush 1
      // 110: dup
      // 111: pop2
      // 112: bipush 2
      // 113: bipush 3
      // 114: ixor
      // 115: dup
      // 116: dup_x1
      // 117: dup
      // 118: pop2
      // 119: ldc2_w 2911466717809478370
      // 11c: lload 1
      // 11d: invokedynamic G (Ljava/lang/Object;ZZJJ)I bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 122: istore 0
      // 123: iload 0
      // 124: aload 3
      // 125: ifnull 169
      // 128: bipush -1
      // 129: bipush 1
      // 12a: dup
      // 12b: pop2
      // 12c: goto 139
      // 12f: ldc2_w 2918183986913273564
      // 132: lload 1
      // 133: invokedynamic G (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 138: athrow
      // 139: if_icmpne 1b3
      // 13c: aload 4
      // 13e: ldc2_w 2917686061027661903
      // 141: lload 1
      // 142: invokedynamic F (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 147: ldc2_w 2911541071936498762
      // 14a: lload 1
      // 14b: invokedynamic Í (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 150: checkcast java/lang/Boolean
      // 153: ldc2_w 2916640623351968032
      // 156: lload 1
      // 157: invokedynamic Í (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15c: goto 169
      // 15f: ldc2_w 2918183986913273564
      // 162: lload 1
      // 163: invokedynamic G (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 168: athrow
      // 169: aload 3
      // 16a: ifnull 197
      // 16d: ifeq 1b3
      // 170: goto 17d
      // 173: ldc2_w 2918183986913273564
      // 176: lload 1
      // 177: invokedynamic G (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17c: athrow
      // 17d: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, org/rusherhack/client/impl/Module_B604C7.lambda$getBlockSlot$0 (Lnet/minecraft/class_1799;)Z, (Lnet/minecraft/class_1799;)Z ]
      // 182: bipush 1
      // 183: dup
      // 184: pop2
      // 185: bipush 4
      // 186: bipush 5
      // 187: ixor
      // 188: dup
      // 189: dup_x1
      // 18a: dup
      // 18b: pop2
      // 18c: ldc2_w 2914736616015014434
      // 18f: lload 1
      // 190: invokedynamic G (Ljava/lang/Object;ZZJJ)I bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 195: dup
      // 196: istore 0
      // 197: goto 1b4
      // 19a: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, org/rusherhack/client/impl/Module_B604C7.lambda$getBlockSlot$1 (Lnet/minecraft/class_1799;)Z, (Lnet/minecraft/class_1799;)Z ]
      // 19f: bipush 1
      // 1a0: dup
      // 1a1: pop2
      // 1a2: bipush 4
      // 1a3: bipush 5
      // 1a4: ixor
      // 1a5: dup
      // 1a6: dup_x1
      // 1a7: dup
      // 1a8: pop2
      // 1a9: ldc2_w 2914736616015014434
      // 1ac: lload 1
      // 1ad: invokedynamic G (Ljava/lang/Object;ZZJJ)I bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b2: istore 0
      // 1b3: iload 0
      // 1b4: sipush 5919
      // 1b7: ldc2_w 3644985345570018779
      // 1ba: lload 1
      // 1bb: lxor
      // 1bc: invokedynamic l (IJ)I bsm=org/rusherhack/client/impl/Module_B604C7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c1: bipush 1
      // 1c2: dup
      // 1c3: pop2
      // 1c4: aload 3
      // 1c5: ifnull 1e7
      // 1c8: if_icmpge 1ea
      // 1cb: goto 1d8
      // 1ce: ldc2_w 2918183986913273564
      // 1d1: lload 1
      // 1d2: invokedynamic G (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d7: athrow
      // 1d8: bipush -1
      // 1d9: bipush 1
      // 1da: goto 1e7
      // 1dd: ldc2_w 2918183986913273564
      // 1e0: lload 1
      // 1e1: invokedynamic G (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_B604C7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e6: athrow
      // 1e7: dup
      // 1e8: pop2
      // 1e9: ireturn
      // 1ea: iload 0
      // 1eb: ireturn
   }

   static {
      b();
      long var16 = a ^ 85091327068083L;
      Cipher var18;
      Cipher var10000 = var18 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var16 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var19 = 1; var19 < 8; var19++) {
         var10003[var19] = (byte)((int)(var16 << var19 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var25 = new String[15];
      int var23 = 0;
      String var22 = "\u0086\u0086\u0082'\t\u0082}\u0095\u008a#\u0084¥\u0093ö\u0087È¥ÙLN-Éèk£ÆfÜngÆ\u0014íá\t½õp\u001cö\u0015V\u0000a;®²í÷\u0016YÇ\u0088oäªP¹|\u0000È\u000eÀ\\\u009b´àÒ\u001efé\u0017!A\u000f \u0012\bm\u0082Æ\u008e¾pT\u000f:\fµzÒ¨ô´\u0018\r\u0088·R{\u0019¡I>ÒÒy¨-\u000b\u000eU\u008dnÔ\u0092y/\u0090ZßQ\u001a_¤\u009aD£µ\u0003Û§[Ùuêw\u0010\u0094-m\u0083{[ñì:å\u0012ØX\b\u0002=\u0010UMÈ(Ê5ê\u001ae\u0012¥8\u0010\fÔX\u00105r±#o{\u0010á!Á\u008cK~08Ç\u0018\u000f_\u001bR3~Î¦\n\u0001\u008dW£\u0090ÿ\u008açÃ½Õ\u008bÉ~a\u0018Kí²\u0093AG\u0089Oä\u0016&ÙVÏ5\u008ab^Hkç@\fx@T\b\u0099'o\u007f\u00adò³Ñ·Ö¦Ìg³Y\u0089¿QÍ3`)\u0089'\u009b\tÑç_H\u0004d5ý\u009bó\u0005l·ÁúoO\u0010J\u0088î\u009e²\u0080ª³\u0016§\u008fùiê\u008aCÝ\u001fH´À\u0096ÑÏ\bN\u0011CR\u001d÷ïmµÜ\u001f=:tÁ`\u0001ÎÞÓ[û×\u0086\u0017õÙ5¶3ªYb\u001bÔ¶X!Cê\u0092ö¾\u0083\u001a6>n\r\u008cNeý\u0087-O¾{\u0091«õë¼¹+$ \u000f?V]\"åa\u0092Îçã\u0086LêÀñ\u0090\u0019 p\u0094\u0016y(¸\u008dÜ®À+ãÚ\u0010r`¹v5úØÃq¸Gî~ZX¯PU\u0017Ï5!¸Ðå\u0097\u008fÎÕ&È2~Ë[>UE¢\\)c1ñ\u0089òij¨Ù( X\u0010\u0098\u0098½\u0086/\u0080\u009f\u007fëï\u009bBÊKjþÛ'cïÊÌàg+°F<çg\u0084q\u009a\rvÊ{?\u0011ã'ª½ \u0084#Èè\u0094ÂS\u0087\u0016JÅ\u0085S\u007fB\u0000;´åè\u008fÔÏ<Ð(£;gàK¡";
      int var24 = "\u0086\u0086\u0082'\t\u0082}\u0095\u008a#\u0084¥\u0093ö\u0087È¥ÙLN-Éèk£ÆfÜngÆ\u0014íá\t½õp\u001cö\u0015V\u0000a;®²í÷\u0016YÇ\u0088oäªP¹|\u0000È\u000eÀ\\\u009b´àÒ\u001efé\u0017!A\u000f \u0012\bm\u0082Æ\u008e¾pT\u000f:\fµzÒ¨ô´\u0018\r\u0088·R{\u0019¡I>ÒÒy¨-\u000b\u000eU\u008dnÔ\u0092y/\u0090ZßQ\u001a_¤\u009aD£µ\u0003Û§[Ùuêw\u0010\u0094-m\u0083{[ñì:å\u0012ØX\b\u0002=\u0010UMÈ(Ê5ê\u001ae\u0012¥8\u0010\fÔX\u00105r±#o{\u0010á!Á\u008cK~08Ç\u0018\u000f_\u001bR3~Î¦\n\u0001\u008dW£\u0090ÿ\u008açÃ½Õ\u008bÉ~a\u0018Kí²\u0093AG\u0089Oä\u0016&ÙVÏ5\u008ab^Hkç@\fx@T\b\u0099'o\u007f\u00adò³Ñ·Ö¦Ìg³Y\u0089¿QÍ3`)\u0089'\u009b\tÑç_H\u0004d5ý\u009bó\u0005l·ÁúoO\u0010J\u0088î\u009e²\u0080ª³\u0016§\u008fùiê\u008aCÝ\u001fH´À\u0096ÑÏ\bN\u0011CR\u001d÷ïmµÜ\u001f=:tÁ`\u0001ÎÞÓ[û×\u0086\u0017õÙ5¶3ªYb\u001bÔ¶X!Cê\u0092ö¾\u0083\u001a6>n\r\u008cNeý\u0087-O¾{\u0091«õë¼¹+$ \u000f?V]\"åa\u0092Îçã\u0086LêÀñ\u0090\u0019 p\u0094\u0016y(¸\u008dÜ®À+ãÚ\u0010r`¹v5úØÃq¸Gî~ZX¯PU\u0017Ï5!¸Ðå\u0097\u008fÎÕ&È2~Ë[>UE¢\\)c1ñ\u0089òij¨Ù( X\u0010\u0098\u0098½\u0086/\u0080\u009f\u007fëï\u009bBÊKjþÛ'cïÊÌàg+°F<çg\u0084q\u009a\rvÊ{?\u0011ã'ª½ \u0084#Èè\u0094ÂS\u0087\u0016JÅ\u0085S\u007fB\u0000;´åè\u008fÔÏ<Ð(£;gàK¡"
         .length();
      char var21 = '8';
      int var28 = -1;

      label56:
      while (true) {
         String var29 = var22.substring(++var28, var28 + var21);
         int var10001 = -1;

         while (true) {
            byte[] var26 = var18.doFinal(var29.getBytes("ISO-8859-1"));
            String var40 = a(var26).intern();
            switch (var10001) {
               case 0:
                  var25[var23++] = var40;
                  if ((var28 += var21) >= var24) {
                     b = var25;
                     c = new String[15];
                     i = new HashMap(13);
                     Cipher var5;
                     var10000 = var5 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var16 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var6 = 1; var6 < 8; var6++) {
                        var10003[var6] = (byte)((int)(var16 << var6 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var11 = new long[3];
                     int var8 = 0;
                     String var9 = "l\u009f),9><Á@\u008d'ÿ\u001bîUYÇ\u000f²ç)Äu-";
                     int var10 = "l\u009f),9><Á@\u008d'ÿ\u001bîUYÇ\u000f²ç)Äu-".length();
                     byte var7 = 0;

                     do {
                        var10001 = var7;
                        var7 += 8;
                        byte[] var12 = var9.substring(var10001, var7).getBytes("ISO-8859-1");
                        var10001 = var8++;
                        long var13 = ((long)var12[0] & 255L) << 56
                           | ((long)var12[1] & 255L) << 48
                           | ((long)var12[2] & 255L) << 40
                           | ((long)var12[3] & 255L) << 32
                           | ((long)var12[4] & 255L) << 24
                           | ((long)var12[5] & 255L) << 16
                           | ((long)var12[6] & 255L) << 8
                           | (long)var12[7] & 255L;
                        byte[] var15 = var5.doFinal(
                           new byte[]{
                              (byte)((int)(var13 >>> 56)),
                              (byte)((int)(var13 >>> 48)),
                              (byte)((int)(var13 >>> 40)),
                              (byte)((int)(var13 >>> 32)),
                              (byte)((int)(var13 >>> 24)),
                              (byte)((int)(var13 >>> 16)),
                              (byte)((int)(var13 >>> 8)),
                              (byte)((int)var13)
                           }
                        );
                        long var10004 = ((long)var15[0] & 255L) << 56
                           | ((long)var15[1] & 255L) << 48
                           | ((long)var15[2] & 255L) << 40
                           | ((long)var15[3] & 255L) << 32
                           | ((long)var15[4] & 255L) << 24
                           | ((long)var15[5] & 255L) << 16
                           | ((long)var15[6] & 255L) << 8
                           | (long)var15[7] & 255L;
                        byte var47 = -1;
                        var11[var10001] = var10004;
                     } while (var7 < var10);

                     f = var11;
                     g = new Integer[3];
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var16 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var16 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = 7571080661735134332L;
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
                     long var45 = ((long)var4[0] & 255L) << 56
                        | ((long)var4[1] & 255L) << 48
                        | ((long)var4[2] & 255L) << 40
                        | ((long)var4[3] & 255L) << 32
                        | ((long)var4[4] & 255L) << 24
                        | ((long)var4[5] & 255L) << 16
                        | ((long)var4[6] & 255L) << 8
                        | (long)var4[7] & 255L;
                     byte var38 = -1;
                     j = var45;
                     return;
                  }

                  var21 = var22.charAt(var28);
                  break;
               default:
                  var25[var23++] = var40;
                  if ((var28 += var21) < var24) {
                     var21 = var22.charAt(var28);
                     continue label56;
                  }

                  var22 = "HÙ«\u000b\u0081¦¤\u0005\u0099§<uÔé\u0080\u0097\u0081\"$~\u0007ËÑêo\u0083~ãâv[\u0003\u0010ÕÐ®¶W~¯')\u0081>ùß¢kO";
                  var24 = "HÙ«\u000b\u0081¦¤\u0005\u0099§<uÔé\u0080\u0097\u0081\"$~\u0007ËÑêo\u0083~ãâv[\u0003\u0010ÕÐ®¶W~¯')\u0081>ùß¢kO".length();
                  var21 = ' ';
                  var28 = -1;
            }

            var29 = var22.substring(++var28, var28 + var21);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 2551;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_B604C7", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_B604C7" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 10925;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_B604C7", var14);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_B604C7" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 0;
               case 1 -> 26;
               case 2 -> 28;
               case 3 -> 48;
               case 4 -> 33;
               case 5 -> 57;
               case 6 -> 58;
               case 7 -> 53;
               case 8 -> 55;
               case 9 -> 13;
               case 10 -> 46;
               case 11 -> 30;
               case 12 -> 25;
               case 13 -> 61;
               case 14 -> 16;
               case 15 -> 1;
               case 16 -> 37;
               case 17 -> 32;
               case 18 -> 40;
               case 19 -> 5;
               case 20 -> 31;
               case 21 -> 49;
               case 22 -> 11;
               case 23 -> 38;
               case 24 -> 19;
               case 25 -> 4;
               case 26 -> 15;
               case 27 -> 63;
               case 28 -> 10;
               case 29 -> 42;
               case 30 -> 3;
               case 31 -> 22;
               case 32 -> 44;
               case 33 -> 18;
               case 34 -> 6;
               case 35 -> 35;
               case 36 -> 2;
               case 37 -> 24;
               case 38 -> 12;
               case 39 -> 14;
               case 40 -> 7;
               case 41 -> 52;
               case 42 -> 17;
               case 43 -> 50;
               case 44 -> 27;
               case 45 -> 21;
               case 46 -> 9;
               case 47 -> 54;
               case 48 -> 29;
               case 49 -> 45;
               case 50 -> 23;
               case 51 -> 39;
               case 52 -> 47;
               case 53 -> 59;
               case 54 -> 56;
               case 55 -> 20;
               case 56 -> 51;
               case 57 -> 43;
               case 58 -> 60;
               case 59 -> 41;
               case 60 -> 8;
               case 61 -> 36;
               case 62 -> 34;
               default -> 62;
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
      k[0] = "\u0001\u001bFhpk\u0001\u001bQ4|d\u001bPQ*|q\u001c!\u0005r+";
      k[1] = "3d\u0007\u0019]73d\u0010EQ8)/\u0010[Q-.^A\u0004\u0003f";
      k[2] = "#pmbff#pz>ji9;z j|>J+\u007f87ivu-x|\u0012'*\u007f2";
      k[3] = "\u0004:|T@3\u0018 ~\bZ'\b#5\u0019^/\u000e&oT[+\u001b$5ĺ";
      k[4] = long.class;
      l[4] = "java/lang/Long";
      k[5] = int.class;
      l[5] = "java/lang/Integer";
      k[6] = boolean.class;
      l[6] = "java/lang/Boolean";
      k[7] = "&jL\u0002_C&j[^SL<![@SY;P\u000b\u001d\u0002";
      k[8] = "/j\u000e%0>3p\fy**#sGh-9%6\u001an6?)v\u000e%\u0011.4l\u0000e%";
      k[9] = "\u007f:.tJZt5?;+T\u007f>;a";
      k[10] = "\u001bSX8\u001e\b\u0010\\Iw}\u0005\u0005Z";
      k[11] = double.class;
      l[11] = "java/lang/Double";
      k[12] = "jTa7{-jTvkw\"p\u001fvuw7wn#*.";
      k[13] = void.class;
      l[13] = "java/lang/Void";
      k[14] = "=\u000b'\u0012^V6\u00046]2U8\u00064\u0012\u001e";
      k[15] = "\u0000\fY\u0004Zz\u001c\u0016[X@n\f\u0015\u0010IG}\nPMO\\{\u0006\u0010Y\u0004j`\u0000\u0012[KF\\\n\nJCFh";
      k[16] = ",+\"l#Y,+50/V6`5./C1\u0011dtv\u0000";
      k[17] = "`_2]b\u000e`_%\u0001n\u0001z\u0014%\u001fn\u0014}ep@;";
      k[18] = "w!q!iBw!f}eMmjfceXj\u001b7:=\u001d";
      k[19] = "X#}p\u000f.D9\u007f,\u0015:T:4=\u0012)R\u007ft1\t2Q8y?\t2X?4\u0010\u0012/^7s=\u001c/^>t\n\u0004+R";
      k[20] = "t>Da\u0017Sh$F=\rGx'\r,\tO~\"Wa\fKk \rǟ";
      k[21] = "-n)zGEXN\"uV\n%V1r_CM";
      k[22] = "\f\u000bn\u0011\u00182\u0007\u0004\u007f^e'\u0015\u001e}\u001d";
      k[23] = "%mM!T\u001e9wO}N\n)t\u0004lJ\u0002/q^!G\u001b#1LjG\u001f?mO!K\u0004.jFj\b&%{_cC";
      k[24] = "Pu{~=\b[zj1@\u0010H}cx";
      k[25] = "y:z\u001e\\\u0006e xBF\u0012u#3SA\u0001sfnUZ\u0007\u007f&z\u001ek\u001dc%NUZ\u0007\u007f&z";
      k[26] = "[8#T\n\u000f[84\b\u0006\u0000As4\u0016\u0006\u0015F\u0002fOV";
      k[27] = "\u000b\u00181Y\ry\u0017\u00023\u0005\u0017m\u0007\u0001x\u0014\u0013e\u0001\u0004\"Y\u0016a\u0014\u0006xə";
      k[28] = float.class;
      l[28] = "java/lang/Float";
      k[29] = "6.&:9n*4$f#z:7ow'r<25:*k0r'q*o,.$:&t=)-qeO6;&x.z;0$Y$\u007f,0$";
      k[30] = "Al\":KR]v fQFMukwVUK0&{TJOp!:\\_M{5`PH@mkWVJC\u007f+p|_M{5`PH@";
      k[31] = "t\u0000=30<h\u001a?o*(x\u0019t~. ~\u001c.3#9r\\\u001dq-+z\u001e)";
      k[32] = "%i.wnE9s,+tQ)pg:pY/u=w}@#5/<}D?i,w\u007f_'v(7x\u001e+i.wL\\+b,+NU,~;<rS/";
      k[33] = "\u0016\u0006(2]\u000b??4(_W%+$+\u0014F\"8\"nI@9>..]\u000b\u001e/34SK*q";
      k[34] = "j7l\"%cv-n~?wf.%o;\u007f`+\u007f\"6flkmi6bp7n\":ya0giy[j!~`2Ud1nk8d|";
      k[35] = "\bBv<Oc!{j&M?;oz%\u0006.<||`[('zp Oc\u0000km:A#45";
      k[36] = "(a\rUbg(a\u001a\tnh2*\u001a\u0017n}5[HL67";
      k[37] = "u|{\u0012V7u|lNZ8o7lPZ-hF>\u000b\u0002l";
      k[38] = "\u0000do\u0010f$\u001c~mL|0\f}&]x8\nx|\u0010u!\u00068}J}=\u001c8APb4\u0001bgLm\u0004\u001b\u007fdM";
      k[39] = "i\u0011xP${i\u0011o\f(tsZo\u0012(at+>Jz";
      k[40] = "wJT6G\tkPVj]\u001d{S\u001d{Y\u0015}VG6ѳ";
      k[41] = "*\u001aDI\u001d(*\u001aS\u0015\u0011'0QS\u000b\u001127 \u0002TEq";
      k[42] = "`<,\u0011\u001fk`<;M\u0013dzw;S\u0013q}\u0006i\rD:";
      k[43] = "b\u0000`8\u0007U~\u001abd\u001dAn\u0019)u\u0019Ih\u001cs8¿";
      k[44] = "q4fn\u0001.q4q2\r!k\u007fq,\r4l\u000e!yZr";
      k[45] = "T~\u007f%\u0003\u0010Hd}y\u0019\u0004Xg6h\u001d\f^bl%\u0010\u0015R\"m\u007f\u0018\tH\"Od\u0003\t_Ylb\u001d\u0016";
      k[46] = "R#IQlAR#^\r`NHh^\u0013`[O\u0019\fF3\u001a";
      k[47] = "'7M8\u0004I'7Zd\bF=|Zz\bS:\r\b.Y\u0012";
      k[48] = "?s W4\u001f!{:\u0018|\u001f;q\"_u\u0004{B$S~\u00036s\"S";
      k[49] = "!V5\u000f\n2!V\"S\u0006=;\u001d\"M\u0006(<lp\u0016Sl";
      k[50] = "[R)qKe[R>-GjA\u0019>3G\u007fFhom\u00124";
      k[51] = "\u001fy\u000e\u001a\u00068\u001fy\u0019F\n7\u00052\u0019X\n\"\u0002CK\u0003Yb";
      k[52] = "D(\u0006p`pD(\u0011,l\u007f^c\u00112ljY\u0012Ci>,";
      k[53] = "`^f3c\u001c`^qoo\u0013z\u0015qqo\u0006}d (7";
      k[54] = "Zpl~\u0012\u0016Zp{\"\u001e\u0019@;{<\u001e\fGJ*fJ";
      k[55] = ")t=(*\u0003)t*t&\f3?*j&\u00194N{5\u007f";
      k[56] = "j1~'3kv+|{)\u007ff(7j-w`-m' nlm|\u007f$pq07g$jr,kbo[s&w}\u0011\u007ff(|}";
      k[57] = "F\u0004\u0016eW\u0007\u0019W\u001dZ\b\u0016\u0004\n\u00146:ADWJgm\u001c\t\u0018C4]\u0011\u0013\u0018s";
      k[58] = "e2#\u0010\u0012S/0~Uh\bx<%\u000e\u0004:*\u007f|Ph\u001f($+\u0000\u0017\u0004i#8i";
      k[59] = "-+)!8\u001c 1)\u00113A6:<}\u0001\u0016wgc*V\u0015.afq&Tsc'\u0011";
      k[60] = "!}UyE]#~U=,Ӿ\u001b!@pS\u0003x*I9\u0013";
      k[61] = "<M`\u0002\u0019R<J\u007f\u0002%\u0001mG@\u001dO3lWg\u0001C\u0007z+|\u0007YQxSp\u0006O\u0004\u0001\u001ar\\\u0019\u0014oVq\u0019\\h";
      k[62] = "zy\u001f_Qlir\u000bF7bb}\ngKaf\u001b\u001f\u0017\fsm+Y^\bh\u0003'\u000b\u001aW=xa\u001c\\W\f?vZF\u0006wya\u001cF77ar\u0003@Sg3x\u0000&";
      k[63] = "k\u001a\u0010WUIk\u001d\u000fWi\u001c;\u00005\\\r\u000e;|UP\u0014O&\u0016\u0002L\fIV";
      k[64] = "%~@yD\r7~\u001aw/\f6ci,H\b8GD3/\u0019gvIqF\u001d0f\u001aHH\u0012)/MxE\b)\u001f";
      k[65] = "\\=FZtLL-N^\u001a\u0015C=B\\v'\u0011\u007f\u001b\u0002\u001aKL(G]~\u001b\u001e\"D;#HLzY\u0007jLJpP;";
      k[66] = "[t@7\u001cOH\u007fT.zTOjy)\u0006EKlb*\u001dS\"-['\u001fIF}\t-\u001c/\u0013\u007f\u0005r\u0006A_|@7z";
      k[67] = "\u0006$nv\u0003\u0005Cbk|\u0011|PsoU\u0007\u0017\\so\r\u0005\u0019R\u007fy0\u0000@\u0002g\u0013";
      k[68] = "Wos\u0006\u00059\b<x9Z(\u0015aqUh\u007fU1,\t?y\u0004=v\bD?\u0013{v9";
      k[69] = ".JN\u0003c6(\u001f\u0019M\f4rH\u0014\u001f[c-\u0015Os<6\"\u001b\tN4>,D";
      k[70] = "C8TT\r6GoD\u00074:Tx]YX\b\u0000<\u0006\u00074o\bfO\u0006L=\u0003e^>\u0004n[v\u0005FVeXg=\u000e\u0005=K<E\\\u000e>Z\u0004G\u0002]5\u0000mCUMf9";
      k[71] = "|W+78ojEh%\u0001}r[p&hqKUp6l\u0017)Q(+0loFn+\u0001";
      k[72] = ";q\u0011ED\u0017gr\b\u0004Qwg%\u0015\u001eH\u001bUqPF\u0010w;r\u0003\u0007\u0012\u0012y!\u0017\u0015\u0012w";
      k[73] = "~f\u001dG\\iz1\r\u0014ene7\u0010A29?gM-U1f(LU\u0007:e9";
      k[74] = "XJ|\u000fh9\u0011Nz\u0005a\u0005\u0004\u001fbTti6M \u000b,\u0005\u0019\u001du\u0005n=\u0007C/S\u0013";
      k[75] = "x\t: y\u0019'Z1\u001f&\b:\u00078s\u0014Z}^o.C\u001fz\u000e5&*\u001b-\u001ef\u001f";
      k[76] = "X\b:\u00184pZ\u000b:\\]мbT$\t8*\u0006\u0004v\u0003;L";
      k[77] = "cQ`y.[9Ip(\u0013E8\\wn\u0013\u001bmYb,kIfZs\u0014#\u001a>I(lq\u0011=X\u0010";
      k[78] = ".6!&QG/b!<;\u0017?d%-lId9xABHev/q\u0004\u0001am";
      k[79] = "-\u000f\u000e\u0000I((\b\n\u000ey?+\u001eT\u0018\u0015\r{X\u000bOFZ-\u0007Y\u001e\u0013g(^\t\u0006yk/^\b\u0003\u0017',\u001bM\u007f";
      k[80] = "g8=jnqv?lo\u0005BQ\u0005KZ\u0005clnfk{rk?c";
      k[81] = "zW\\~L\u0010%\u0004WA\u0013\u00018Y^-!V\u007f\u0002\u0003xv\\u[Ky\u000e\u000e~XZA";
      k[82] = "[&\u001bSgGC,\u000b\r\u0018YF&\u0000\u000eO\n\u0017r\\bdZXz\u001b\u0012|PH$";
      k[83] = "\u00112\u0007%BM\u0015e\u0017v{J\nc\n#,\u001dP3TOK\u0015\t|V7\u0019\u001e\nm";
      k[84] = "=5pB>\u00160/pr5K&$e\u001e\u0007\u001fb~<IP\u001d8-g\u00144Mj'dr";
      k[85] = "\u0014tR_\u00062\u0002f\u0011M?4\u0014{\u0010Nx$}#\u0000\u001f_{\u0006e\u0017Y_J\u0014tR_\u00062\u0002f\u0011M?";
      k[86] = "\u001e%B\u000eMG\u001c&BJ$Ȩ$+E\u0017\u001b\u0000Fs\u000fHE";
      k[87] = "\u001fK\ncq\u000f\u0012Q\nSq^\u0015^\u0014\u0004&\u0007I\n@SxN\n\n\u0016cuT\n";
      k[88] = "\u0016\u000b=v\u000f9\u0014\b=2fÄ,\u0005:oY~N]p0\u0007";
      k[89] = "R\u0000~<h\u0015\f\u0013s!\u0016\rP\u0005o\u001fq\n\\\rb2\u007f\n\\\u0004eYz\u0011\f\th'k\u0016]\f\u00039(\u001aW\u001eh!j\u0011Qc20*JA\r~3o\u000f=";
      k[90] = "h-\u001e}Wvl$Ni(ŉ\u0015<\tnYm{+\b~S\u000fi,\u000f3W\u007fq&\u001fm(3x}\u00103Suo;\u0010\u0002\u0014b)!AyRuo!p";
      k[91] = "\u001b\u0001RLn\u0000\u0016ZL\u001b\u000b\u0007\u0000EE\u0014pjG]QL{\u0000\u0010AIJ\u000bV\u0014\u0004LAp\u0010\u0003BLp";
      k[92] = "S\u0010'6\u000f^Q\u0013'rfŜi\u001772\b\u0001T\u0013a>\b";
      k[93] = "^Fk o\u0011\\Ekd\u0006Dd@qdg\u001dTQ&'x-\u0005G+96\u001d\u0014\u0010h&\u0006";
      k[94] = "G/c?'*_%saX4Z/xb\u000fg\u000bz,\u000e$7Dsc~<=T-";
      k[95] = "K7\u0005>\u0017uFl\u001birxSb\u001ad\u001b{)5\u0019k\u0017yMeKa\u0014\u001f";
      k[96] = "\u0001Q 9{L\u0003R }\u0012\u05f8;\n1}rA@L&;r";
      k[97] = "@5\u0017+p6Mn\t|\u0015\u001aeV,^Q\\@5\u0017+p6Mn\t|";
      k[98] = "g\u0000Z8\u0004\u001doYX7c\fc\u000f\b\"\u000ep5\t[z\u001f\u001ey\n\u001e?c";
      k[99] = "^\u000e:\u0015YN\u0002\r#TL.\u0002Z>NUB0\u000e{\u0017\n.[Z~N\u0003U\u001dM8N2";
      k[100] = "Gp+u\u001f]\u0013~:%$\u0002@3'~H0\u0017q}#\u001cgR,yiM\u0005J/6'$\u0000\\=ww\u0014\rF=G \u001d\u001f\u0016$'|\u001e\u0006W1G";
      k[101] = "J:\u0015\u0010gZ\u0015i\u001e/8K\b4\u0017C\n\u0018LhK/lOHh\fA L\r-p";
      k[102] = "\u0015\r[+\r\u0003A\u0003J{6\\\u0012NW ZnE\f\r|\n9\u0000Q\t7_[\u0018RFy6^\u000e@\u0007)\u0006S\u0014@7{[\u0005\u001f\u0003L=LC\u001f2";
      k[103] = "\n\u001f#z#v\b\u001c#>Jӂ0\u0011$cu1RIn<+";
      k[104] = "dn\u000fG`wi5\u0011\u0010\u0005\\@\f-2CA\u00065H\u00059xl8\u0013\u001bn";
      k[105] = "de&}\u0006fff&9oβ^e+w_4nh1w";
      k[106] = "\u0001MSH[z^\u001eXw\u0004kCCQ\u001b6<\u0004\u0018\u000fHa6\u000eADO\u0019d\u0005BUw";
      k[107] = "0\u00066\u0013@:jJ9\u001c/-U\u001bh\u0000E|>\u0003*\u000bC\u00015E:\u0006Rj-\u00071\u0000/";
      k[108] = "SY?/8t@R+6^zK]*\u0017\"yO;69,,I\u00049hg+*\u0007+j>%QA<,>\u0014\u0016Vz6ooPA<6^/HR#0:\u007f\u001aX V";
      k[109] = "\u0010\u0017aV!j\u001d\raf*7\u000b\u0006t\n\u0018cO^,ZO=\u0006\u0014#\b\u007f0\u001c\u0014\u0013";
      k[110] = "TDeH/lY^ex$1OUp\u0014\u0016e\u000b\u000f)@AgQ\\r\u001e%7\u0003Vqx";
      k[111] = "'\u0018=LyZxK6s-Gt\u00124$~\u0017&HXO.\u001ayG#\t9\\y";
      k[112] = "R~)\u000e\u0010\u001dT+~@\u007f\u001f\u000e|s\u0012(HP++~A\u001f\n.-\u0002\u001eL\u0001";
      k[113] = "\u0013\u0012\u0011M=\fI\n\u0001\u001c\u0000\u0015F\u0003a\u00101\u001e^@\u0019B:\u001dOxQ\u0011b\u000e\u0014\u0000\u0003\u001aa\u001f,";
      k[114] = "D`\t0m(\u001as\u0004-\u00130F\u007f22o*Erti~wK2\u000f/i1K\u0003E</wWm\t?j2+";
      k[115] = "V01\nM\u0005T31N$Ԏl>6\u0013\u001bB\u000ef|LE";
      k[116] = "aI\u000bg:09\u001aYx)H=\u001d\u001ev,$\u000fIZ)tHaI\u001a- (=J\u0003l5H";
      k[117] = "\u0016\u007f8Y!T\u0014|8\u001dHǂ,#&H-\u000eHstB.h\u0010uxAy\u0013Vb>AHYE$x]&\u0015Fa=!";
      k[118] = "a\u001aNC\f\u001el\u0000Ns\u0007Cz\u000b[\u001f5\u0017>S\fObIw\u0019\f\u001dRDm\u0019<";
      k[119] = "\\bPE\u0001\"G#WVh8C#TL\u0004\n\u001fb\n\u0017h7\u00113X\u0010Rc\u001f\"\b+";
      k[120] = "\u001es\b!QQ@`\u0005</H\u001c\u007f\u0014?S_\u000bK\u00188SS\u0017\u007f\u000eDHU\r)\f<DT\u001b|uuF\u000eMl\u001b9EK\b\u0010";
      k[121] = "[\u0007\u0005\u001bt\bY\u0004\u0005_\u001dpa\t\u0002\u0002\"O\u0003QH]|";
      k[122] = "1w\na\u0006Dn$\u0001^YUsy\b2k\u0005? S^\f\tmkW&^\u0002nzon\rZ}!\u0017<\u0006Yl\u0019_o^J7a\rd][\u000f(\u0006b\u0000Dad\u0005'E8";
      k[123] = "#\u007f@N`\u0014!|@\n\t֢\u0019b\u0000_c\u0011pfWO0(";
      k[124] = "\u0017IP{:W\u0006N\u0001~Qh=`&\u0011=NJD\no,I\u001bA";
      k[125] = "f\u0013\u000b\b\u000edbD\u001b[7c}B\u0006\u000e`4'\u0012Zb\u0007<~]Z\u001aU7}L";
      k[126] = "C:\t\u0010#`]dSF^=V)\u0002F2\u000f\u0004dZ\u0010^!\nn\u001dOngCj\u0006!";
      k[127] = "\u00168\\\u001aR\t\u001e0RE+QK(\rCGc\u0016oW\u001c+SW&]J\u001b^M&mN\u0014XJoW\u001a\u001aI\u001aT";
      k[128] = "J?Z8f=[eXi\nˮ'bN9kiFsJdlV";
      k[129] = "\u0005\u0016\u001cr LA\u001dI6\u001aҜ~\u001bW<*EN\u0016M<\u001aP\u001dM\u0019\u007feG\u001dEWN`\u0017\u0017\u0016\u001f'd@\u0007E&";
      k[130] = "7\u000e,\u0015%\u0010 \u000e$[\u0014\u0001-\u0000yFCVuU&\u0014\u0014\u0014/\\\"\u001bk\u0003/Tl";
      k[131] = "3Nky)y2\u001akcC)\"\u001cor\u0014w\u007fO5\u001e:vx\u000ee.|?|\u0015";
      k[132] = "i*Q\u0001X\u0017csF\n'\u001bz`Y\u0006A\f[{F\u0006b\u0011c~B\u0010'Knk\\\tD@g\"\u001ck";
      k[133] = "\u0002\u0017w\bGT\n\u001fyW>\f_\u0007&QR>\u000bK~\f\u0000i\u000bA,O\u0003\fI\u00128]\u0003i\u000e\u0016zV\u000f\u0012H\u0001<V>";
      k[134] = "\u001e\u0011j\u0016\u0017s\u0013\u000bj&\u001c.\u0005\u0000\u007fJ.zAX&\u001cy$\b\u0012(HI)\u0012\u0012\u0018";
      k[135] = "O_A-Q!\u001bQP}j~H\u001cM&\u0006L\u0018Y\u0016\u007fU\u001b\u0019\r\u0011![`_\u001aW!j";
      k[136] = "n/8qX/1|3N\f2=%1\u0019]oaq]<\u001e71/a,\u000e?5";
      k[137] = "=n\u007f:bA.ek#\u0004N)p].`L/pk/DF8fo9_E#p\u0006xfH!jb(4B\"\f";
      k[138] = "\u0014Nh\u0013'\u001f\u0016MhWNӶ.@o\nqXL\u0018%U/";
      k[139] = "U[\u0017\b8E\n\b\u001c7lX\u0006Q\u001e`9\bW\tr\\o\u0003\u0014\u0005\u0000Yh\u0007\u001a";
      k[140] = ";>yf#\u001cdmrY|\ry0{5NZ>k%i\u0019P42naa\u0002?1\u007fY";
      k[141] = "*.84h#(-8p\u0001Ś\u0010 ?->drxur`";
      k[142] = "N\b'\u000e\u0005;\u0019N/\u0015zZo)S$zcSCq\u0017D4\u0015Kj";
      k[143] = ",n%G< s=.xc1n`'\u0014Qg,<}D\u0006>h:=Ig./<px";
      k[144] = "xHh;9\u0003&[e&G\u001bzMy\u0018 \u001cvEt5.\u001cvLs^+\u0007&A~ :\u0000wD\u0015>y\f}V~&;\u0007{+.<.\u0005qO~n$\u0006\u0017\u001a|b{\u001cyV\u007f'>`";
      k[145] = "?\"7\u0010nw$qnR\u0007%[rnAmt0j,Jk\t;,<Gzb#n7A\u0007";
      k[146] = "\u0019K\u001eO-#\u0012C\u0017^\u0017&\u00169\u0013L)3\u0012U\u0015\u0019~}";
      k[147] = "zCcr\"t8\u0010w`\"\u0011&\u0014ukx}\u0014H85\u001fv2\u000b9e/{(\u000b\t2%{:Dlpvo(D\t";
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
               var12 = D(673785804387386L, 0L);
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
               var23 = D(673785804387386L, 0L);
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
               var23 = D(673785804387386L, 0L);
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
         if (var8 != 'F' && var8 != 't' && var8 != 239 && var8 != 'P') {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 205) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'G') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'F') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 't') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 239) {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_B604C7" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
