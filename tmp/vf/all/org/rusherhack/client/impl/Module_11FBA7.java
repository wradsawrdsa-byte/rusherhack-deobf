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
import java.util.function.Consumer;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_1799;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_3965;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.client.input.EventInputTick;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.events.world.EventLoadWorld;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.render.C_1F2043;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class Module_11FBA7 extends ToggleableModule {
   private boolean H;
   private class_2338 с;
   private final EnumSetting<Enum_1B0193> Ќ;
   private final Timer ϴ;
   private boolean ֆ;
   private class_3965 Ӫ;
   private final NumberSetting<Float> τ;
   private int Ɩ;
   private int щ;
   private static final long a = C_D10D50.a(8103758849572068435L, -9121007331744733788L, MethodHandles.lookup().lookupClass()).a(226869773096230L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map i;
   private static final Object[] j = new Object[294];
   private static final String[] k = new String[294];

   private float ͱ(class_2680 param1, class_2338 param2, class_1799 param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_11FBA7.a J
      // 003: ldc2_w 140542510767336
      // 006: lxor
      // 007: lstore 4
      // 009: ldc2_w 57829460853322497
      // 00c: lload 4
      // 00e: pop2
      // 00f: pop2
      // 010: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 013: astore 6
      // 015: aload 0
      // 016: astore 7
      // 018: aload 1
      // 019: ldc2_w 50686876253053991
      // 01c: lload 4
      // 01e: pop2
      // 01f: pop2
      // 020: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 023: ldc2_w 56514615637643601
      // 026: lload 4
      // 028: pop2
      // 029: pop2
      // 02a: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 02d: aload 2
      // 02e: ldc2_w 60861661161765144
      // 031: lload 4
      // 033: pop2
      // 034: pop2
      // 035: checkcast net/minecraft/class_2338
      // 038: checkcast net/minecraft/class_1922
      // 03b: invokevirtual net/minecraft/class_4970$class_4971.method_26214 (Lnet/minecraft/class_1922;Lnet/minecraft/class_2338;)F
      // 03e: dup
      // 03f: fstore 2
      // 040: ldc -1.0
      // 042: aload 6
      // 044: ifnull 07c
      // 047: fcmpl
      // 048: ifne 06c
      // 04b: goto 05c
      // 04e: ldc2_w 51023016577353278
      // 051: lload 4
      // 053: pop2
      // 054: pop2
      // 055: checkcast net/minecraft/class_151
      // 058: invokestatic org/rusherhack/client/impl/Module_11FBA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 05b: athrow
      // 05c: fconst_0
      // 05d: freturn
      // 05e: ldc2_w 51023016577353278
      // 061: lload 4
      // 063: pop2
      // 064: pop2
      // 065: checkcast net/minecraft/class_151
      // 068: invokestatic org/rusherhack/client/impl/Module_11FBA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 06b: athrow
      // 06c: aload 3
      // 06d: aload 1
      // 06e: ldc2_w 55708313534668133
      // 071: lload 4
      // 073: pop2
      // 074: pop2
      // 075: checkcast net/minecraft/class_2680
      // 078: invokevirtual net/minecraft/class_1799.method_7924 (Lnet/minecraft/class_2680;)F
      // 07b: dup
      // 07c: fstore 0
      // 07d: fconst_1
      // 07e: fcmpl
      // 07f: aload 6
      // 081: ifnull 14a
      // 084: ifle 113
      // 087: goto 098
      // 08a: ldc2_w 51023016577353278
      // 08d: lload 4
      // 08f: pop2
      // 090: pop2
      // 091: checkcast net/minecraft/class_151
      // 094: invokestatic org/rusherhack/client/impl/Module_11FBA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 097: athrow
      // 098: aload 3
      // 099: ldc2_w 59240518665781965
      // 09c: lload 4
      // 09e: pop2
      // 09f: pop2
      // 0a0: invokevirtual net/minecraft/class_1799.method_7960 ()Z
      // 0a3: aload 6
      // 0a5: ifnull 14a
      // 0a8: goto 0b9
      // 0ab: ldc2_w 51023016577353278
      // 0ae: lload 4
      // 0b0: pop2
      // 0b1: pop2
      // 0b2: checkcast net/minecraft/class_151
      // 0b5: invokestatic org/rusherhack/client/impl/Module_11FBA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b8: athrow
      // 0b9: ifne 113
      // 0bc: goto 0cd
      // 0bf: ldc2_w 51023016577353278
      // 0c2: lload 4
      // 0c4: pop2
      // 0c5: pop2
      // 0c6: checkcast net/minecraft/class_151
      // 0c9: invokestatic org/rusherhack/client/impl/Module_11FBA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0cc: athrow
      // 0cd: ldc2_w 64131126426247139
      // 0d0: lload 4
      // 0d2: pop2
      // 0d3: pop2
      // 0d4: getstatic net/minecraft/class_1893.field_9131 Lnet/minecraft/class_5321;
      // 0d7: aload 3
      // 0d8: ldc2_w 54261447013125950
      // 0db: lload 4
      // 0dd: pop2
      // 0de: pop2
      // 0df: checkcast net/minecraft/class_1799
      // 0e2: checkcast net/minecraft/class_5321
      // 0e5: invokestatic org/rusherhack/client/C_C69C99.Đ (Lnet/minecraft/class_5321;Lnet/minecraft/class_1799;)I
      // 0e8: dup
      // 0e9: istore 8
      // 0eb: aload 6
      // 0ed: ifnull 14a
      // 0f0: ifle 113
      // 0f3: goto 104
      // 0f6: ldc2_w 51023016577353278
      // 0f9: lload 4
      // 0fb: pop2
      // 0fc: pop2
      // 0fd: checkcast net/minecraft/class_151
      // 100: invokestatic org/rusherhack/client/impl/Module_11FBA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 103: athrow
      // 104: fload 0
      // 105: iload 8
      // 107: dup
      // 108: imul
      // 109: bipush 3
      // 10a: bipush 1
      // 10b: ishr
      // 10c: dup
      // 10d: dup
      // 10e: pop2
      // 10f: iadd
      // 110: i2f
      // 111: fadd
      // 112: fstore 0
      // 113: ldc2_w 50686876253053991
      // 116: lload 4
      // 118: pop2
      // 119: pop2
      // 11a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 11d: ldc2_w 54859002871372941
      // 120: lload 4
      // 122: pop2
      // 123: pop2
      // 124: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 127: aload 6
      // 129: ifnull 192
      // 12c: ldc2_w 56182482097846128
      // 12f: lload 4
      // 131: pop2
      // 132: pop2
      // 133: checkcast net/minecraft/class_1309
      // 136: invokestatic net/minecraft/class_1292.method_5576 (Lnet/minecraft/class_1309;)Z
      // 139: goto 14a
      // 13c: ldc2_w 51023016577353278
      // 13f: lload 4
      // 141: pop2
      // 142: pop2
      // 143: checkcast net/minecraft/class_151
      // 146: invokestatic org/rusherhack/client/impl/Module_11FBA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 149: athrow
      // 14a: ifeq 17e
      // 14d: fload 0
      // 14e: fconst_1
      // 14f: ldc2_w 50686876253053991
      // 152: lload 4
      // 154: pop2
      // 155: pop2
      // 156: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 159: ldc2_w 54859002871372941
      // 15c: lload 4
      // 15e: pop2
      // 15f: pop2
      // 160: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 163: ldc2_w 63036603839493561
      // 166: lload 4
      // 168: pop2
      // 169: pop2
      // 16a: checkcast net/minecraft/class_1309
      // 16d: invokestatic net/minecraft/class_1292.method_5575 (Lnet/minecraft/class_1309;)I
      // 170: bipush 3
      // 171: bipush 5
      // 172: iand
      // 173: dup
      // 174: dup
      // 175: pop2
      // 176: iadd
      // 177: i2f
      // 178: ldc 0.2
      // 17a: fmul
      // 17b: fadd
      // 17c: fmul
      // 17d: fstore 0
      // 17e: ldc2_w 50686876253053991
      // 181: lload 4
      // 183: pop2
      // 184: pop2
      // 185: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 188: ldc2_w 54859002871372941
      // 18b: lload 4
      // 18d: pop2
      // 18e: pop2
      // 18f: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 192: ldc2_w 60169595157533462
      // 195: lload 4
      // 197: pop2
      // 198: pop2
      // 199: getstatic net/minecraft/class_1294.field_5901 Lnet/minecraft/class_6880;
      // 19c: ldc2_w 55471951054274338
      // 19f: lload 4
      // 1a1: pop2
      // 1a2: pop2
      // 1a3: checkcast net/minecraft/class_6880
      // 1a6: invokevirtual net/minecraft/class_1309.method_6112 (Lnet/minecraft/class_6880;)Lnet/minecraft/class_1293;
      // 1a9: dup
      // 1aa: astore 8
      // 1ac: ifnull 22f
      // 1af: fload 0
      // 1b0: aload 8
      // 1b2: ldc2_w 57718756532368193
      // 1b5: lload 4
      // 1b7: pop2
      // 1b8: pop2
      // 1b9: invokevirtual net/minecraft/class_1293.method_5578 ()I
      // 1bc: tableswitch 111 0 2 42 82 106
      // 1d8: ldc2_w 51023016577353278
      // 1db: lload 4
      // 1dd: pop2
      // 1de: pop2
      // 1df: checkcast net/minecraft/class_151
      // 1e2: invokestatic org/rusherhack/client/impl/Module_11FBA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1e5: athrow
      // 1e6: ldc 0.3
      // 1e8: goto 1f9
      // 1eb: ldc2_w 51023016577353278
      // 1ee: lload 4
      // 1f0: pop2
      // 1f1: pop2
      // 1f2: checkcast net/minecraft/class_151
      // 1f5: invokestatic org/rusherhack/client/impl/Module_11FBA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1f8: athrow
      // 1f9: bipush 0
      // 1fa: ifne 215
      // 1fd: goto 22d
      // 200: ldc2_w 51023016577353278
      // 203: lload 4
      // 205: pop2
      // 206: pop2
      // 207: checkcast net/minecraft/class_151
      // 20a: invokestatic org/rusherhack/client/impl/Module_11FBA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 20d: athrow
      // 20e: ldc 0.09
      // 210: aload 6
      // 212: ifnonnull 22d
      // 215: goto 1f9
      // 218: ldc2_w 51023016577353278
      // 21b: lload 4
      // 21d: pop2
      // 21e: pop2
      // 21f: checkcast net/minecraft/class_151
      // 222: invokestatic org/rusherhack/client/impl/Module_11FBA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 225: athrow
      // 226: ldc 0.0027
      // 228: goto 22d
      // 22b: ldc 8.1E-4
      // 22d: fmul
      // 22e: fstore 0
      // 22f: ldc2_w 50686876253053991
      // 232: lload 4
      // 234: pop2
      // 235: pop2
      // 236: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 239: ldc2_w 54859002871372941
      // 23c: lload 4
      // 23e: pop2
      // 23f: pop2
      // 240: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 243: ldc2_w 55616616070419924
      // 246: lload 4
      // 248: pop2
      // 249: pop2
      // 24a: getstatic net/minecraft/class_3486.field_15517 Lnet/minecraft/class_6862;
      // 24d: ldc2_w 60686318990081926
      // 250: lload 4
      // 252: pop2
      // 253: pop2
      // 254: checkcast net/minecraft/class_6862
      // 257: invokevirtual net/minecraft/class_1297.method_5777 (Lnet/minecraft/class_6862;)Z
      // 25a: aload 6
      // 25c: ifnull 2e1
      // 25f: ifeq 2c3
      // 262: goto 273
      // 265: ldc2_w 51023016577353278
      // 268: lload 4
      // 26a: pop2
      // 26b: pop2
      // 26c: checkcast net/minecraft/class_151
      // 26f: invokestatic org/rusherhack/client/impl/Module_11FBA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 272: athrow
      // 273: ldc2_w 50686876253053991
      // 276: lload 4
      // 278: pop2
      // 279: pop2
      // 27a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 27d: ldc2_w 54859002871372941
      // 280: lload 4
      // 282: pop2
      // 283: pop2
      // 284: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 287: ldc2_w 65197308087498219
      // 28a: lload 4
      // 28c: pop2
      // 28d: pop2
      // 28e: checkcast net/minecraft/class_1309
      // 291: invokestatic org/rusherhack/client/C_C69C99.Ȩ (Lnet/minecraft/class_1309;)Z
      // 294: aload 6
      // 296: ifnull 2e1
      // 299: goto 2aa
      // 29c: ldc2_w 51023016577353278
      // 29f: lload 4
      // 2a1: pop2
      // 2a2: pop2
      // 2a3: checkcast net/minecraft/class_151
      // 2a6: invokestatic org/rusherhack/client/impl/Module_11FBA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2a9: athrow
      // 2aa: ifne 2c3
      // 2ad: goto 2be
      // 2b0: ldc2_w 51023016577353278
      // 2b3: lload 4
      // 2b5: pop2
      // 2b6: pop2
      // 2b7: checkcast net/minecraft/class_151
      // 2ba: invokestatic org/rusherhack/client/impl/Module_11FBA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2bd: athrow
      // 2be: fload 0
      // 2bf: ldc 5.0
      // 2c1: fdiv
      // 2c2: fstore 0
      // 2c3: ldc2_w 50686876253053991
      // 2c6: lload 4
      // 2c8: pop2
      // 2c9: pop2
      // 2ca: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2cd: ldc2_w 54859002871372941
      // 2d0: lload 4
      // 2d2: pop2
      // 2d3: pop2
      // 2d4: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 2d7: ldc2_w 63123552736687973
      // 2da: lload 4
      // 2dc: pop2
      // 2dd: pop2
      // 2de: invokevirtual net/minecraft/class_1297.method_24828 ()Z
      // 2e1: ifne 2e9
      // 2e4: fload 0
      // 2e5: ldc 5.0
      // 2e7: fdiv
      // 2e8: fstore 0
      // 2e9: fload 0
      // 2ea: fload 2
      // 2eb: aload 6
      // 2ed: ifnull 346
      // 2f0: fdiv
      // 2f1: aload 1
      // 2f2: ldc2_w 63261893232790945
      // 2f5: lload 4
      // 2f7: pop2
      // 2f8: pop2
      // 2f9: invokevirtual net/minecraft/class_4970$class_4971.method_29291 ()Z
      // 2fc: ifeq 333
      // 2ff: goto 310
      // 302: ldc2_w 51023016577353278
      // 305: lload 4
      // 307: pop2
      // 308: pop2
      // 309: checkcast net/minecraft/class_151
      // 30c: invokestatic org/rusherhack/client/impl/Module_11FBA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 30f: athrow
      // 310: aload 3
      // 311: aload 1
      // 312: ldc2_w 61120362766724821
      // 315: lload 4
      // 317: pop2
      // 318: pop2
      // 319: checkcast net/minecraft/class_2680
      // 31c: invokevirtual net/minecraft/class_1799.method_7951 (Lnet/minecraft/class_2680;)Z
      // 31f: ifeq 349
      // 322: goto 333
      // 325: ldc2_w 51023016577353278
      // 328: lload 4
      // 32a: pop2
      // 32b: pop2
      // 32c: checkcast net/minecraft/class_151
      // 32f: invokestatic org/rusherhack/client/impl/Module_11FBA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 332: athrow
      // 333: ldc 30.0
      // 335: goto 346
      // 338: ldc2_w 51023016577353278
      // 33b: lload 4
      // 33d: pop2
      // 33e: pop2
      // 33f: checkcast net/minecraft/class_151
      // 342: invokestatic org/rusherhack/client/impl/Module_11FBA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 345: athrow
      // 346: goto 34b
      // 349: ldc 100.0
      // 34b: fdiv
      // 34c: freturn
   }

   @Subscribe
   private void ӟ(EventLoadWorld var1) {
      long var2 = a ^ 89654238528582L;
      long var10005 = 6347386019240291291L;
      this.с = null;
      boolean var10004 = true;
      long var4 = 6346331358743670236L;
      this.Ɩ = -1;
      long var10002 = 6345729529511512223L;
      this.щ = -1;
   }

   @Override
   public String getMetadata() {
      long var1 = a ^ 75427558407293L;
      long var10001 = 2328265570308111934L;
      var10001 = 2323861187232526582L;
      return this.Ќ.getDisplayValue();
   }

   @Subscribe(
      stage = Stage.ALL,
      priority = -998
   )
   private void ʝ(EventPlayerUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_11FBA7.a J
      // 003: ldc2_w 51991343964186
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -4882144931762778125
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Ű.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 011: astore 4
      // 013: aload 0
      // 014: astore 5
      // 016: aload 5
      // 018: ldc2_w -4888443112584043943
      // 01b: lload 2
      // 01c: invokedynamic i (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/EnumSetting; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 021: ldc2_w -4883287490134819508
      // 024: lload 2
      // 025: pop2
      // 026: pop2
      // 027: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 02a: ldc2_w -4889017444768810576
      // 02d: lload 2
      // 02e: pop2
      // 02f: pop2
      // 030: getstatic org/rusherhack/client/impl/ġ.LEGIT Lorg/rusherhack/client/impl/ġ;
      // 033: aload 4
      // 035: ifnull 0e4
      // 038: if_acmpeq 0c7
      // 03b: goto 048
      // 03e: ldc2_w -4879907814877758772
      // 041: lload 2
      // 042: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 047: athrow
      // 048: aload 5
      // 04a: ldc2_w -4888443112584043943
      // 04d: lload 2
      // 04e: invokedynamic i (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/EnumSetting; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053: ldc2_w -4883287490134819508
      // 056: lload 2
      // 057: pop2
      // 058: pop2
      // 059: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 05c: ldc2_w -4884542436165047478
      // 05f: lload 2
      // 060: pop2
      // 061: pop2
      // 062: getstatic org/rusherhack/client/impl/ġ.NEW_GRIM Lorg/rusherhack/client/impl/ġ;
      // 065: aload 4
      // 067: ifnull 0e4
      // 06a: goto 077
      // 06d: ldc2_w -4879907814877758772
      // 070: lload 2
      // 071: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: athrow
      // 077: if_acmpeq 0c7
      // 07a: goto 087
      // 07d: ldc2_w -4879907814877758772
      // 080: lload 2
      // 081: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 086: athrow
      // 087: aload 1
      // 088: ldc2_w -4888716482503022372
      // 08b: lload 2
      // 08c: pop2
      // 08d: pop2
      // 08e: invokevirtual org/rusherhack/client/api/events/player/EventPlayerUpdate.getStage ()Lorg/rusherhack/core/event/stage/Stage;
      // 091: aload 4
      // 093: ifnull 0db
      // 096: goto 0a3
      // 099: ldc2_w -4879907814877758772
      // 09c: lload 2
      // 09d: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2: athrow
      // 0a3: ldc2_w -4894506760455788589
      // 0a6: lload 2
      // 0a7: pop2
      // 0a8: pop2
      // 0a9: getstatic org/rusherhack/core/event/stage/Stage.PRE Lorg/rusherhack/core/event/stage/Stage;
      // 0ac: if_acmpeq 0c7
      // 0af: goto 0bc
      // 0b2: ldc2_w -4879907814877758772
      // 0b5: lload 2
      // 0b6: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bb: athrow
      // 0bc: return
      // 0bd: ldc2_w -4879907814877758772
      // 0c0: lload 2
      // 0c1: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6: athrow
      // 0c7: aload 5
      // 0c9: ldc2_w -4888443112584043943
      // 0cc: lload 2
      // 0cd: invokedynamic i (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/EnumSetting; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2: ldc2_w -4883287490134819508
      // 0d5: lload 2
      // 0d6: pop2
      // 0d7: pop2
      // 0d8: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0db: ldc2_w -4889017444768810576
      // 0de: lload 2
      // 0df: pop2
      // 0e0: pop2
      // 0e1: getstatic org/rusherhack/client/impl/ġ.LEGIT Lorg/rusherhack/client/impl/ġ;
      // 0e4: if_acmpeq 171
      // 0e7: ldc2_w -4880138475213498155
      // 0ea: lload 2
      // 0eb: pop2
      // 0ec: pop2
      // 0ed: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0f0: ldc2_w -4886206157731274625
      // 0f3: lload 2
      // 0f4: invokedynamic i (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f9: ldc2_w -4883202166347949572
      // 0fc: lload 2
      // 0fd: invokedynamic º (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102: aload 4
      // 104: ifnull 15b
      // 107: goto 114
      // 10a: ldc2_w -4879907814877758772
      // 10d: lload 2
      // 10e: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 113: athrow
      // 114: ifne 170
      // 117: goto 124
      // 11a: ldc2_w -4879907814877758772
      // 11d: lload 2
      // 11e: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 123: athrow
      // 124: ldc2_w -4889743532040677282
      // 127: lload 2
      // 128: pop2
      // 129: pop2
      // 12a: invokestatic org/rusherhack/client/api/utils/PlayerUtils.getFallDistance ()F
      // 12d: aload 5
      // 12f: ldc2_w -4881978689257790695
      // 132: lload 2
      // 133: invokedynamic i (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 138: ldc2_w -4883287490134819508
      // 13b: lload 2
      // 13c: pop2
      // 13d: pop2
      // 13e: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 141: checkcast java/lang/Float
      // 144: ldc2_w -4885742407517938121
      // 147: lload 2
      // 148: pop2
      // 149: pop2
      // 14a: invokevirtual java/lang/Float.floatValue ()F
      // 14d: fcmpg
      // 14e: goto 15b
      // 151: ldc2_w -4879907814877758772
      // 154: lload 2
      // 155: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15a: athrow
      // 15b: aload 4
      // 15d: ifnull 195
      // 160: ifge 171
      // 163: goto 170
      // 166: ldc2_w -4879907814877758772
      // 169: lload 2
      // 16a: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16f: athrow
      // 170: return
      // 171: ldc2_w -4880138475213498155
      // 174: lload 2
      // 175: pop2
      // 176: pop2
      // 177: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 17a: ldc2_w -4883319633182551312
      // 17d: lload 2
      // 17e: pop2
      // 17f: pop2
      // 180: getfield net/minecraft/class_310.field_1761 Lnet/minecraft/class_636;
      // 183: ldc2_w -4890813365783862405
      // 186: lload 2
      // 187: pop2
      // 188: pop2
      // 189: invokevirtual net/minecraft/class_636.method_2920 ()Lnet/minecraft/class_1934;
      // 18c: ldc2_w -4885561559770459944
      // 18f: lload 2
      // 190: pop2
      // 191: pop2
      // 192: invokevirtual net/minecraft/class_1934.method_8388 ()Z
      // 195: aload 4
      // 197: ifnull 1cb
      // 19a: ifne 1ab
      // 19d: goto 1aa
      // 1a0: ldc2_w -4879907814877758772
      // 1a3: lload 2
      // 1a4: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a9: athrow
      // 1aa: return
      // 1ab: aload 5
      // 1ad: ldc2_w -4888443112584043943
      // 1b0: lload 2
      // 1b1: invokedynamic i (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/EnumSetting; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b6: ldc2_w -4883287490134819508
      // 1b9: lload 2
      // 1ba: pop2
      // 1bb: pop2
      // 1bc: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1bf: checkcast org/rusherhack/client/impl/Enum_1B0193
      // 1c2: ldc2_w -4885248795096779232
      // 1c5: lload 2
      // 1c6: invokedynamic º (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cb: tableswitch 1316 0 5 37 1316 446 78 176 801
      // 1f0: aload 1
      // 1f1: bipush 0
      // 1f2: ifne 4e9
      // 1f5: bipush 4
      // 1f6: bipush 5
      // 1f7: ixor
      // 1f8: dup
      // 1f9: dup
      // 1fa: pop2
      // 1fb: ldc2_w -4879762319585015401
      // 1fe: lload 2
      // 1ff: pop2
      // 200: pop2
      // 201: invokevirtual org/rusherhack/client/api/events/player/EventPlayerUpdate.setOnGround (Z)V
      // 204: fconst_0
      // 205: ldc2_w -4895380640856876293
      // 208: lload 2
      // 209: pop2
      // 20a: pop2
      // 20b: invokestatic org/rusherhack/client/api/utils/PlayerUtils.setFallDistance (F)V
      // 20e: return
      // 20f: ldc2_w -4879907814877758772
      // 212: lload 2
      // 213: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 218: athrow
      // 219: ldc2_w -4880138475213498155
      // 21c: lload 2
      // 21d: pop2
      // 21e: pop2
      // 21f: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 222: ldc2_w -4886206157731274625
      // 225: lload 2
      // 226: invokedynamic i (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22b: ldc2_w -4882658156030585691
      // 22e: lload 2
      // 22f: invokedynamic º (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 234: astore 0
      // 235: ldc2_w -4880138475213498155
      // 238: lload 2
      // 239: pop2
      // 23a: pop2
      // 23b: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 23e: ldc2_w -4886206157731274625
      // 241: lload 2
      // 242: invokedynamic i (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 247: aload 0
      // 248: ldc2_w -4884502818273893112
      // 24b: lload 2
      // 24c: pop2
      // 24d: pop2
      // 24e: getfield net/minecraft/class_243.field_1352 D
      // 251: aload 0
      // 252: ldc2_w -4895095754573859275
      // 255: lload 2
      // 256: pop2
      // 257: pop2
      // 258: getfield net/minecraft/class_243.field_1351 D
      // 25b: dconst_1
      // 25c: dadd
      // 25d: aload 0
      // 25e: ldc2_w -4889704265849940289
      // 261: lload 2
      // 262: pop2
      // 263: pop2
      // 264: getfield net/minecraft/class_243.field_1350 D
      // 267: ldc2_w -4887616984282905695
      // 26a: lload 2
      // 26b: invokedynamic º (Ljava/lang/Object;DDDJJ)V bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 270: fconst_0
      // 271: ldc2_w -4895380640856876293
      // 274: lload 2
      // 275: pop2
      // 276: pop2
      // 277: invokestatic org/rusherhack/client/api/utils/PlayerUtils.setFallDistance (F)V
      // 27a: return
      // 27b: aload 5
      // 27d: aload 4
      // 27f: ifnull 2aa
      // 282: ldc2_w -4882419048013637517
      // 285: lload 2
      // 286: invokedynamic º (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28b: ifeq 6ef
      // 28e: goto 29b
      // 291: ldc2_w -4879907814877758772
      // 294: lload 2
      // 295: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29a: athrow
      // 29b: aload 5
      // 29d: goto 2aa
      // 2a0: ldc2_w -4879907814877758772
      // 2a3: lload 2
      // 2a4: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a9: athrow
      // 2aa: ldc2_w -4887481784519674736
      // 2ad: lload 2
      // 2ae: invokedynamic º (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b3: astore 0
      // 2b4: fconst_0
      // 2b5: ldc2_w -4895380640856876293
      // 2b8: lload 2
      // 2b9: pop2
      // 2ba: pop2
      // 2bb: invokestatic org/rusherhack/client/api/utils/PlayerUtils.setFallDistance (F)V
      // 2be: ldc2_w -4880138475213498155
      // 2c1: lload 2
      // 2c2: pop2
      // 2c3: pop2
      // 2c4: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2c7: ldc2_w -4886206157731274625
      // 2ca: lload 2
      // 2cb: invokedynamic i (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d0: ldc2_w -4879117953194162688
      // 2d3: lload 2
      // 2d4: invokedynamic i (Ljava/lang/Object;JJ)Lnet/minecraft/class_634; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d9: new net/minecraft/class_2828$class_2829
      // 2dc: dup
      // 2dd: aload 0
      // 2de: ldc2_w -4886907464054464134
      // 2e1: lload 2
      // 2e2: pop2
      // 2e3: pop2
      // 2e4: invokevirtual net/minecraft/class_2382.method_10263 ()I
      // 2e7: i2d
      // 2e8: aload 0
      // 2e9: ldc2_w -4882211173751892165
      // 2ec: lload 2
      // 2ed: pop2
      // 2ee: pop2
      // 2ef: invokevirtual net/minecraft/class_2382.method_10264 ()I
      // 2f2: i2d
      // 2f3: aload 0
      // 2f4: ldc2_w -4886369634601668215
      // 2f7: lload 2
      // 2f8: pop2
      // 2f9: pop2
      // 2fa: invokevirtual net/minecraft/class_2382.method_10260 ()I
      // 2fd: i2d
      // 2fe: bipush 3
      // 2ff: bipush 1
      // 300: ishr
      // 301: dup
      // 302: dup
      // 303: pop2
      // 304: ldc2_w -4880138475213498155
      // 307: lload 2
      // 308: pop2
      // 309: pop2
      // 30a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 30d: ldc2_w -4886206157731274625
      // 310: lload 2
      // 311: invokedynamic i (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 316: ldc2_w -4886167017509448118
      // 319: lload 2
      // 31a: invokedynamic i (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31f: invokespecial net/minecraft/class_2828$class_2829.<init> (DDDZZ)V
      // 322: ldc2_w -4883984203994809062
      // 325: lload 2
      // 326: invokedynamic º (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32b: ldc2_w -4880138475213498155
      // 32e: lload 2
      // 32f: pop2
      // 330: pop2
      // 331: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 334: ldc2_w -4886206157731274625
      // 337: lload 2
      // 338: invokedynamic i (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33d: aload 0
      // 33e: ldc2_w -4886907464054464134
      // 341: lload 2
      // 342: pop2
      // 343: pop2
      // 344: invokevirtual net/minecraft/class_2382.method_10263 ()I
      // 347: i2d
      // 348: aload 0
      // 349: ldc2_w -4882211173751892165
      // 34c: lload 2
      // 34d: pop2
      // 34e: pop2
      // 34f: invokevirtual net/minecraft/class_2382.method_10264 ()I
      // 352: i2d
      // 353: aload 0
      // 354: ldc2_w -4886369634601668215
      // 357: lload 2
      // 358: pop2
      // 359: pop2
      // 35a: invokevirtual net/minecraft/class_2382.method_10260 ()I
      // 35d: i2d
      // 35e: ldc2_w -4878175256271066399
      // 361: lload 2
      // 362: invokedynamic º (Ljava/lang/Object;DDDJJ)V bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 367: ldc2_w -4880138475213498155
      // 36a: lload 2
      // 36b: pop2
      // 36c: pop2
      // 36d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 370: ldc2_w -4886206157731274625
      // 373: lload 2
      // 374: invokedynamic i (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 379: bipush 2
      // 37a: bipush 3
      // 37b: ixor
      // 37c: dup
      // 37d: dup
      // 37e: pop2
      // 37f: ldc2_w -4889833347153777454
      // 382: lload 2
      // 383: invokedynamic º (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 388: return
      // 389: aload 1
      // 38a: ldc2_w -4888716482503022372
      // 38d: lload 2
      // 38e: pop2
      // 38f: pop2
      // 390: invokevirtual org/rusherhack/client/api/events/player/EventPlayerUpdate.getStage ()Lorg/rusherhack/core/event/stage/Stage;
      // 393: ldc2_w -4888082091854840067
      // 396: lload 2
      // 397: pop2
      // 398: pop2
      // 399: getstatic org/rusherhack/core/event/stage/Stage.POST Lorg/rusherhack/core/event/stage/Stage;
      // 39c: ldc2_w -4885056618723604874
      // 39f: lload 2
      // 3a0: pop2
      // 3a1: pop2
      // 3a2: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 3a5: ifne 3b3
      // 3a8: return
      // 3a9: ldc2_w -4879907814877758772
      // 3ac: lload 2
      // 3ad: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b2: athrow
      // 3b3: new net/minecraft/class_3959
      // 3b6: dup
      // 3b7: ldc2_w -4880138475213498155
      // 3ba: lload 2
      // 3bb: pop2
      // 3bc: pop2
      // 3bd: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 3c0: ldc2_w -4886206157731274625
      // 3c3: lload 2
      // 3c4: invokedynamic i (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c9: ldc2_w -4883920892513678218
      // 3cc: lload 2
      // 3cd: invokedynamic º (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d2: ldc2_w -4880138475213498155
      // 3d5: lload 2
      // 3d6: pop2
      // 3d7: pop2
      // 3d8: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 3db: ldc2_w -4886206157731274625
      // 3de: lload 2
      // 3df: invokedynamic i (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e4: ldc2_w -4883920892513678218
      // 3e7: lload 2
      // 3e8: invokedynamic º (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ed: ldc2_w -4880138475213498155
      // 3f0: lload 2
      // 3f1: pop2
      // 3f2: pop2
      // 3f3: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 3f6: ldc2_w -4886206157731274625
      // 3f9: lload 2
      // 3fa: invokedynamic i (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ff: ldc2_w -4882658156030585691
      // 402: lload 2
      // 403: invokedynamic º (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 408: ldc2_w 3.5
      // 40b: ldc2_w 1.5
      // 40e: dup2_x2
      // 40f: ldc2_w -4882295404587558141
      // 412: lload 2
      // 413: pop2
      // 414: pop2
      // 415: invokevirtual net/minecraft/class_243.method_18805 (DDD)Lnet/minecraft/class_243;
      // 418: ldc2_w -4885379562328525144
      // 41b: lload 2
      // 41c: pop2
      // 41d: pop2
      // 41e: checkcast net/minecraft/class_243
      // 421: invokevirtual net/minecraft/class_243.method_1019 (Lnet/minecraft/class_243;)Lnet/minecraft/class_243;
      // 424: ldc2_w -4879433755944679411
      // 427: lload 2
      // 428: pop2
      // 429: pop2
      // 42a: getstatic net/minecraft/class_3959$class_3960.field_17559 Lnet/minecraft/class_3959$class_3960;
      // 42d: ldc2_w -4888221071585155458
      // 430: lload 2
      // 431: pop2
      // 432: pop2
      // 433: getstatic net/minecraft/class_3959$class_242.field_1348 Lnet/minecraft/class_3959$class_242;
      // 436: ldc2_w -4880138475213498155
      // 439: lload 2
      // 43a: pop2
      // 43b: pop2
      // 43c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 43f: ldc2_w -4886206157731274625
      // 442: lload 2
      // 443: invokedynamic i (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 448: invokespecial net/minecraft/class_3959.<init> (Lnet/minecraft/class_243;Lnet/minecraft/class_243;Lnet/minecraft/class_3959$class_3960;Lnet/minecraft/class_3959$class_242;Lnet/minecraft/class_1297;)V
      // 44b: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, org/rusherhack/client/impl/Module_11FBA7.lambda$onPlayerUpdate$1 (Lnet/minecraft/class_2338;)Z, (Lnet/minecraft/class_2338;)Z ]
      // 450: ldc2_w -4894333022196038226
      // 453: lload 2
      // 454: pop2
      // 455: pop2
      // 456: checkcast java/util/function/Predicate
      // 459: checkcast net/minecraft/class_3959
      // 45c: invokestatic org/rusherhack/client/ц.ǆ (Lnet/minecraft/class_3959;Ljava/util/function/Predicate;)Lnet/minecraft/class_3965;
      // 45f: dup
      // 460: astore 0
      // 461: ldc2_w -4894114127181029969
      // 464: lload 2
      // 465: pop2
      // 466: pop2
      // 467: invokevirtual net/minecraft/class_3965.method_17783 ()Lnet/minecraft/class_239$class_240;
      // 46a: ldc2_w -4884982647574549070
      // 46d: lload 2
      // 46e: pop2
      // 46f: pop2
      // 470: getstatic net/minecraft/class_239$class_240.field_1332 Lnet/minecraft/class_239$class_240;
      // 473: if_acmpeq 481
      // 476: return
      // 477: ldc2_w -4879907814877758772
      // 47a: lload 2
      // 47b: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 480: athrow
      // 481: ldc2_w -4880138475213498155
      // 484: lload 2
      // 485: pop2
      // 486: pop2
      // 487: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 48a: ldc2_w -4886206157731274625
      // 48d: lload 2
      // 48e: invokedynamic i (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 493: ldc2_w -4879117953194162688
      // 496: lload 2
      // 497: invokedynamic i (Ljava/lang/Object;JJ)Lnet/minecraft/class_634; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49c: new net/minecraft/class_2885
      // 49f: dup
      // 4a0: ldc2_w -4884662617502788074
      // 4a3: lload 2
      // 4a4: pop2
      // 4a5: pop2
      // 4a6: getstatic net/minecraft/class_1268.field_5810 Lnet/minecraft/class_1268;
      // 4a9: ldc2_w -4887896257622779898
      // 4ac: lload 2
      // 4ad: pop2
      // 4ae: pop2
      // 4af: getstatic net/minecraft/class_243.field_1353 Lnet/minecraft/class_243;
      // 4b2: ldc2_w -4878595721798223314
      // 4b5: lload 2
      // 4b6: pop2
      // 4b7: pop2
      // 4b8: getstatic net/minecraft/class_2350.field_11036 Lnet/minecraft/class_2350;
      // 4bb: ldc2_w -4886761570214218851
      // 4be: lload 2
      // 4bf: pop2
      // 4c0: pop2
      // 4c1: getstatic net/minecraft/class_2338.field_10980 Lnet/minecraft/class_2338;
      // 4c4: ldc2_w -4890616683351265664
      // 4c7: lload 2
      // 4c8: pop2
      // 4c9: pop2
      // 4ca: checkcast net/minecraft/class_2338
      // 4cd: checkcast net/minecraft/class_2350
      // 4d0: checkcast net/minecraft/class_243
      // 4d3: invokestatic net/minecraft/class_3965.method_17778 (Lnet/minecraft/class_243;Lnet/minecraft/class_2350;Lnet/minecraft/class_2338;)Lnet/minecraft/class_3965;
      // 4d6: bipush 3
      // 4d7: bipush 2
      // 4d8: ishr
      // 4d9: bipush 1
      // 4da: dup
      // 4db: pop2
      // 4dc: invokespecial net/minecraft/class_2885.<init> (Lnet/minecraft/class_1268;Lnet/minecraft/class_3965;I)V
      // 4df: ldc2_w -4883984203994809062
      // 4e2: lload 2
      // 4e3: invokedynamic º (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e8: return
      // 4e9: goto 1f1
      // 4ec: ldc2_w -4877426767541132582
      // 4ef: lload 2
      // 4f0: invokedynamic P (JJ)[I bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f5: aload 1
      // 4f6: ldc2_w -4888716482503022372
      // 4f9: lload 2
      // 4fa: pop2
      // 4fb: pop2
      // 4fc: invokevirtual org/rusherhack/client/api/events/player/EventPlayerUpdate.getStage ()Lorg/rusherhack/core/event/stage/Stage;
      // 4ff: ldc2_w -4887143065480615473
      // 502: lload 2
      // 503: pop2
      // 504: pop2
      // 505: invokevirtual java/lang/Enum.ordinal ()I
      // 508: iaload
      // 509: lookupswitch 486 2 1 27 2 122
      // 524: aload 5
      // 526: goto 533
      // 529: ldc2_w -4879907814877758772
      // 52c: lload 2
      // 52d: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 532: athrow
      // 533: bipush 0
      // 534: ifne 580
      // 537: ldc2_w -4894223955479428847
      // 53a: lload 2
      // 53b: invokedynamic i (Ljava/lang/Object;JJ)Lnet/minecraft/class_3965; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 540: ifnull 6ef
      // 543: goto 550
      // 546: ldc2_w -4879907814877758772
      // 549: lload 2
      // 54a: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54f: athrow
      // 550: ldc2_w -4889469578891477588
      // 553: lload 2
      // 554: pop2
      // 555: pop2
      // 556: invokestatic org/rusherhack/client/api/RusherHackAPI.getRotationManager ()Lorg/rusherhack/client/api/system/IRotationManager;
      // 559: aload 5
      // 55b: ldc2_w -4894223955479428847
      // 55e: lload 2
      // 55f: invokedynamic i (Ljava/lang/Object;JJ)Lnet/minecraft/class_3965; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 564: ldc_w 180.0
      // 567: ldc2_w -4880185499150966002
      // 56a: lload 2
      // 56b: pop2
      // 56c: pop2
      // 56d: checkcast net/minecraft/class_3965
      // 570: invokeinterface org/rusherhack/client/api/system/IRotationManager.updateRotation (Lnet/minecraft/class_3965;F)V 3
      // 575: return
      // 576: ldc2_w -4879907814877758772
      // 579: lload 2
      // 57a: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57f: athrow
      // 580: goto 533
      // 583: aload 5
      // 585: aload 4
      // 587: ifnull 6e5
      // 58a: ldc2_w -4878258619811795773
      // 58d: lload 2
      // 58e: invokedynamic i (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 593: bipush -1
      // 594: bipush 1
      // 595: dup
      // 596: pop2
      // 597: if_icmpeq 6e3
      // 59a: goto 5a7
      // 59d: ldc2_w -4879907814877758772
      // 5a0: lload 2
      // 5a1: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a6: athrow
      // 5a7: aload 5
      // 5a9: aload 4
      // 5ab: ifnull 61a
      // 5ae: goto 5bb
      // 5b1: ldc2_w -4879907814877758772
      // 5b4: lload 2
      // 5b5: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5ba: athrow
      // 5bb: ldc2_w -4894223955479428847
      // 5be: lload 2
      // 5bf: invokedynamic i (Ljava/lang/Object;JJ)Lnet/minecraft/class_3965; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c4: ifnull 618
      // 5c7: goto 5d4
      // 5ca: ldc2_w -4879907814877758772
      // 5cd: lload 2
      // 5ce: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d3: athrow
      // 5d4: ldc2_w -4889469578891477588
      // 5d7: lload 2
      // 5d8: pop2
      // 5d9: pop2
      // 5da: invokestatic org/rusherhack/client/api/RusherHackAPI.getRotationManager ()Lorg/rusherhack/client/api/system/IRotationManager;
      // 5dd: aload 5
      // 5df: ldc2_w -4894223955479428847
      // 5e2: lload 2
      // 5e3: invokedynamic i (Ljava/lang/Object;JJ)Lnet/minecraft/class_3965; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e8: ldc2_w -4886109219827245052
      // 5eb: lload 2
      // 5ec: pop2
      // 5ed: pop2
      // 5ee: checkcast net/minecraft/class_3965
      // 5f1: invokeinterface org/rusherhack/client/api/system/IRotationManager.isLookingAt (Lnet/minecraft/class_3965;)Z 2
      // 5f6: aload 4
      // 5f8: ifnull 633
      // 5fb: goto 608
      // 5fe: ldc2_w -4879907814877758772
      // 601: lload 2
      // 602: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 607: athrow
      // 608: ifne 628
      // 60b: goto 618
      // 60e: ldc2_w -4879907814877758772
      // 611: lload 2
      // 612: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 617: athrow
      // 618: aload 5
      // 61a: bipush -1
      // 61b: bipush 1
      // 61c: dup
      // 61d: pop2
      // 61e: ldc2_w -4878258619811795773
      // 621: lload 2
      // 622: invokedynamic è (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 627: return
      // 628: aload 5
      // 62a: ldc2_w -4878258619811795773
      // 62d: lload 2
      // 62e: invokedynamic i (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 633: sipush 3913
      // 636: ldc2_w 6176657198838402387
      // 639: lload 2
      // 63a: lxor
      // 63b: invokedynamic v (IJ)I bsm=org/rusherhack/client/impl/Module_11FBA7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 640: bipush 1
      // 641: dup
      // 642: pop2
      // 643: if_icmpge 65c
      // 646: ldc2_w -4887445097283864743
      // 649: lload 2
      // 64a: pop2
      // 64b: pop2
      // 64c: getstatic net/minecraft/class_1268.field_5808 Lnet/minecraft/class_1268;
      // 64f: goto 665
      // 652: ldc2_w -4879907814877758772
      // 655: lload 2
      // 656: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65b: athrow
      // 65c: ldc2_w -4884662617502788074
      // 65f: lload 2
      // 660: pop2
      // 661: pop2
      // 662: getstatic net/minecraft/class_1268.field_5810 Lnet/minecraft/class_1268;
      // 665: astore 0
      // 666: aload 0
      // 667: ldc2_w -4887445097283864743
      // 66a: lload 2
      // 66b: pop2
      // 66c: pop2
      // 66d: getstatic net/minecraft/class_1268.field_5808 Lnet/minecraft/class_1268;
      // 670: if_acmpne 6a5
      // 673: aload 5
      // 675: ldc2_w -4878258619811795773
      // 678: lload 2
      // 679: invokedynamic i (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67e: sipush 4612
      // 681: ldc2_w 6834057652917063706
      // 684: lload 2
      // 685: lxor
      // 686: invokedynamic v (IJ)I bsm=org/rusherhack/client/impl/Module_11FBA7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68b: bipush 1
      // 68c: dup
      // 68d: pop2
      // 68e: isub
      // 68f: ldc2_w -4894764125465510546
      // 692: lload 2
      // 693: pop2
      // 694: pop2
      // 695: invokestatic org/rusherhack/client/api/utils/InventoryUtils.setHotbarSlot (I)V
      // 698: goto 6a5
      // 69b: ldc2_w -4879907814877758772
      // 69e: lload 2
      // 69f: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a4: athrow
      // 6a5: ldc2_w -4880138475213498155
      // 6a8: lload 2
      // 6a9: pop2
      // 6aa: pop2
      // 6ab: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 6ae: ldc2_w -4883319633182551312
      // 6b1: lload 2
      // 6b2: pop2
      // 6b3: pop2
      // 6b4: getfield net/minecraft/class_310.field_1761 Lnet/minecraft/class_636;
      // 6b7: ldc2_w -4880138475213498155
      // 6ba: lload 2
      // 6bb: pop2
      // 6bc: pop2
      // 6bd: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 6c0: ldc2_w -4886206157731274625
      // 6c3: lload 2
      // 6c4: invokedynamic i (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c9: aload 0
      // 6ca: ldc2_w -4883702281117978800
      // 6cd: lload 2
      // 6ce: invokedynamic º (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_1269; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d3: aload 5
      // 6d5: bipush -1
      // 6d6: bipush 1
      // 6d7: dup
      // 6d8: pop2
      // 6d9: ldc2_w -4878258619811795773
      // 6dc: lload 2
      // 6dd: invokedynamic è (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e2: pop
      // 6e3: aload 5
      // 6e5: aconst_null
      // 6e6: ldc2_w -4894223955479428847
      // 6e9: lload 2
      // 6ea: invokedynamic è (Ljava/lang/Object;Lnet/minecraft/class_3965;JJ)V bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6ef: return
   }

   private class_2338 s() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_11FBA7.a J
      // 003: ldc2_w 56580190123366
      // 006: lxor
      // 007: lstore 1
      // 008: aload 0
      // 009: astore 5
      // 00b: ldc2_w 2973289661230406287
      // 00e: lload 1
      // 00f: pop2
      // 010: pop2
      // 011: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 014: ldc2_w 2970792272730934697
      // 017: lload 1
      // 018: pop2
      // 019: pop2
      // 01a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 01d: ldc2_w 2975939683343496451
      // 020: lload 1
      // 021: pop2
      // 022: pop2
      // 023: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 026: ldc2_w 2975076592063929189
      // 029: lload 1
      // 02a: pop2
      // 02b: pop2
      // 02c: invokevirtual net/minecraft/class_1297.method_31478 ()I
      // 02f: bipush 5
      // 030: bipush 2
      // 031: ishr
      // 032: dup
      // 033: dup
      // 034: pop2
      // 035: isub
      // 036: istore 4
      // 038: astore 3
      // 039: iload 4
      // 03b: ldc2_w 2968490636372577919
      // 03e: lload 1
      // 03f: pop2
      // 040: pop2
      // 041: invokestatic org/rusherhack/client/api/utils/WorldUtils.getMinY ()I
      // 044: if_icmple 131
      // 047: new net/minecraft/class_2338
      // 04a: dup
      // 04b: ldc2_w 2970792272730934697
      // 04e: lload 1
      // 04f: pop2
      // 050: pop2
      // 051: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 054: ldc2_w 2975939683343496451
      // 057: lload 1
      // 058: pop2
      // 059: pop2
      // 05a: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 05d: ldc2_w 2985259070499865204
      // 060: lload 1
      // 061: pop2
      // 062: pop2
      // 063: invokevirtual net/minecraft/class_1297.method_31477 ()I
      // 066: iload 4
      // 068: ldc2_w 2970792272730934697
      // 06b: lload 1
      // 06c: pop2
      // 06d: pop2
      // 06e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 071: ldc2_w 2975939683343496451
      // 074: lload 1
      // 075: pop2
      // 076: pop2
      // 077: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 07a: ldc2_w 2973830139771541358
      // 07d: lload 1
      // 07e: pop2
      // 07f: pop2
      // 080: invokevirtual net/minecraft/class_1297.method_31479 ()I
      // 083: invokespecial net/minecraft/class_2338.<init> (III)V
      // 086: astore 0
      // 087: ldc2_w 2970792272730934697
      // 08a: lload 1
      // 08b: pop2
      // 08c: pop2
      // 08d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 090: aload 3
      // 091: ifnull 13a
      // 094: ldc2_w 2974217544858024159
      // 097: lload 1
      // 098: pop2
      // 099: pop2
      // 09a: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 09d: aload 0
      // 09e: ldc2_w 2981147225395487176
      // 0a1: lload 1
      // 0a2: pop2
      // 0a3: pop2
      // 0a4: checkcast net/minecraft/class_2338
      // 0a7: invokevirtual net/minecraft/class_1937.method_8320 (Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;
      // 0aa: dup
      // 0ab: astore 6
      // 0ad: ldc2_w 2980775905602591127
      // 0b0: lload 1
      // 0b1: pop2
      // 0b2: pop2
      // 0b3: invokevirtual net/minecraft/class_4970$class_4971.method_26215 ()Z
      // 0b6: aload 3
      // 0b7: ifnull 0f2
      // 0ba: ifeq 0e4
      // 0bd: goto 0cd
      // 0c0: ldc2_w 2970978888063807408
      // 0c3: lload 1
      // 0c4: pop2
      // 0c5: pop2
      // 0c6: checkcast net/minecraft/class_151
      // 0c9: invokestatic org/rusherhack/client/impl/Module_11FBA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0cc: athrow
      // 0cd: iinc 4 -1
      // 0d0: aload 3
      // 0d1: ifnonnull 039
      // 0d4: goto 0e4
      // 0d7: ldc2_w 2970978888063807408
      // 0da: lload 1
      // 0db: pop2
      // 0dc: pop2
      // 0dd: checkcast net/minecraft/class_151
      // 0e0: invokestatic org/rusherhack/client/impl/Module_11FBA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e3: athrow
      // 0e4: aload 6
      // 0e6: ldc2_w 2978198511760425375
      // 0e9: lload 1
      // 0ea: pop2
      // 0eb: pop2
      // 0ec: invokevirtual net/minecraft/class_4970$class_4971.method_26204 ()Lnet/minecraft/class_2248;
      // 0ef: instanceof net/minecraft/class_2404
      // 0f2: ifeq 12f
      // 0f5: new net/minecraft/class_2338
      // 0f8: dup
      // 0f9: aload 0
      // 0fa: ldc2_w 2977490343347401734
      // 0fd: lload 1
      // 0fe: pop2
      // 0ff: pop2
      // 100: invokevirtual net/minecraft/class_2382.method_10263 ()I
      // 103: aload 0
      // 104: ldc2_w 2973214618113524295
      // 107: lload 1
      // 108: pop2
      // 109: pop2
      // 10a: invokevirtual net/minecraft/class_2382.method_10264 ()I
      // 10d: bipush 3
      // 10e: bipush 1
      // 10f: ishr
      // 110: dup
      // 111: dup
      // 112: pop2
      // 113: iadd
      // 114: aload 0
      // 115: ldc2_w 2975820010477020405
      // 118: lload 1
      // 119: pop2
      // 11a: pop2
      // 11b: invokevirtual net/minecraft/class_2382.method_10260 ()I
      // 11e: invokespecial net/minecraft/class_2338.<init> (III)V
      // 121: areturn
      // 122: ldc2_w 2970978888063807408
      // 125: lload 1
      // 126: pop2
      // 127: pop2
      // 128: checkcast net/minecraft/class_151
      // 12b: invokestatic org/rusherhack/client/impl/Module_11FBA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 12e: athrow
      // 12f: aload 0
      // 130: areturn
      // 131: ldc2_w 2970792272730934697
      // 134: lload 1
      // 135: pop2
      // 136: pop2
      // 137: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 13a: ldc2_w 2975939683343496451
      // 13d: lload 1
      // 13e: pop2
      // 13f: pop2
      // 140: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 143: ldc2_w 2972709469850493310
      // 146: lload 1
      // 147: pop2
      // 148: pop2
      // 149: invokevirtual net/minecraft/class_1297.method_24515 ()Lnet/minecraft/class_2338;
      // 14c: areturn
   }

   @Override
   public void onEnable() {
      long var1 = a ^ 84152153726830L;
      int var10006 = 2 ^ 3;
      int var10008 = 2 ^ 3;
      long var10007 = -4369184272625912813L;
      this.ֆ = (boolean)var10006;
      long var10005 = -4377941979323322125L;
      this.с = null;
      boolean var10004 = true;
      long var3 = -4378994463882201356L;
      this.Ɩ = -1;
      long var10002 = -4379589689136573513L;
      this.щ = -1;
   }

   @Subscribe
   private void ʌ(EventPacket$Receive param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_11FBA7.a J
      // 03: ldc2_w 131632467112646
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 7990366486678576431
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 0
      // 18: ldc2_w 7991155607044296497
      // 1b: lload 2
      // 1c: pop2
      // 1d: pop2
      // 1e: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 21: instanceof net/minecraft/class_2708
      // 24: aload 4
      // 26: ifnull 74
      // 29: ifeq 91
      // 2c: goto 3c
      // 2f: ldc2_w 7970048916834560016
      // 32: lload 2
      // 33: pop2
      // 34: pop2
      // 35: checkcast net/minecraft/class_151
      // 38: invokestatic org/rusherhack/client/impl/Module_11FBA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3b: athrow
      // 3c: aload 1
      // 3d: ldc2_w 7995184643246583941
      // 40: lload 2
      // 41: pop2
      // 42: pop2
      // 43: getfield org/rusherhack/client/impl/Module_11FBA7.Ќ Lorg/rusherhack/core/setting/EnumSetting;
      // 46: ldc2_w 7991438629060767632
      // 49: lload 2
      // 4a: pop2
      // 4b: pop2
      // 4c: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 4f: checkcast org/rusherhack/client/impl/Enum_1B0193
      // 52: ldc2_w 7992418714364967318
      // 55: lload 2
      // 56: pop2
      // 57: pop2
      // 58: getstatic org/rusherhack/client/impl/Enum_1B0193.NEW_GRIM Lorg/rusherhack/client/impl/Enum_1B0193;
      // 5b: ldc2_w 7994308732131144706
      // 5e: lload 2
      // 5f: pop2
      // 60: pop2
      // 61: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 64: goto 74
      // 67: ldc2_w 7970048916834560016
      // 6a: lload 2
      // 6b: pop2
      // 6c: pop2
      // 6d: checkcast net/minecraft/class_151
      // 70: invokestatic org/rusherhack/client/impl/Module_11FBA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 73: athrow
      // 74: ifeq 91
      // 77: fconst_0
      // 78: ldc2_w 7983832996031563815
      // 7b: lload 2
      // 7c: pop2
      // 7d: pop2
      // 7e: invokestatic org/rusherhack/client/api/utils/PlayerUtils.setFallDistance (F)V
      // 81: goto 91
      // 84: ldc2_w 7970048916834560016
      // 87: lload 2
      // 88: pop2
      // 89: pop2
      // 8a: checkcast net/minecraft/class_151
      // 8d: invokestatic org/rusherhack/client/impl/Module_11FBA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 90: athrow
      // 91: return
   }

   @Subscribe(
      priority = 1
   )
   private void X(EventInputTick param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_11FBA7.a J
      // 003: ldc2_w 35648219260592
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 4221328810176072025
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 1
      // 018: ldc2_w 4231499589795940241
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/client/impl/Module_11FBA7.H Z
      // 021: aload 4
      // 023: ifnull 077
      // 026: ifeq 141
      // 029: goto 039
      // 02c: ldc2_w 4246079232400850022
      // 02f: lload 2
      // 030: pop2
      // 031: pop2
      // 032: checkcast net/minecraft/class_151
      // 035: invokestatic org/rusherhack/client/impl/Module_11FBA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 038: athrow
      // 039: aload 0
      // 03a: ldc2_w 4223100400236821413
      // 03d: lload 2
      // 03e: pop2
      // 03f: pop2
      // 040: invokevirtual org/rusherhack/client/api/events/client/input/EventInputTick.getInput ()Lorg/rusherhack/client/api/utils/objects/PlayerInput$Builder;
      // 043: ldc2_w 4217749492379663870
      // 046: lload 2
      // 047: pop2
      // 048: pop2
      // 049: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput$Builder.release ()V
      // 04c: ldc2_w 4245852985089482367
      // 04f: lload 2
      // 050: pop2
      // 051: pop2
      // 052: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 055: ldc2_w 4222892391498868437
      // 058: lload 2
      // 059: pop2
      // 05a: pop2
      // 05b: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 05e: ldc2_w 4231163942124686653
      // 061: lload 2
      // 062: pop2
      // 063: pop2
      // 064: invokevirtual net/minecraft/class_1297.method_24828 ()Z
      // 067: goto 077
      // 06a: ldc2_w 4246079232400850022
      // 06d: lload 2
      // 06e: pop2
      // 06f: pop2
      // 070: checkcast net/minecraft/class_151
      // 073: invokestatic org/rusherhack/client/impl/Module_11FBA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 076: athrow
      // 077: aload 4
      // 079: ifnull 098
      // 07c: ifne 121
      // 07f: goto 08f
      // 082: ldc2_w 4246079232400850022
      // 085: lload 2
      // 086: pop2
      // 087: pop2
      // 088: checkcast net/minecraft/class_151
      // 08b: invokestatic org/rusherhack/client/impl/Module_11FBA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 08e: athrow
      // 08f: ldc2_w 4220845510308405855
      // 092: lload 2
      // 093: pop2
      // 094: pop2
      // 095: invokestatic org/rusherhack/client/api/utils/PlayerUtils.isStuck ()Z
      // 098: aload 4
      // 09a: ifnull 0db
      // 09d: ifne 121
      // 0a0: goto 0b0
      // 0a3: ldc2_w 4246079232400850022
      // 0a6: lload 2
      // 0a7: pop2
      // 0a8: pop2
      // 0a9: checkcast net/minecraft/class_151
      // 0ac: invokestatic org/rusherhack/client/impl/Module_11FBA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0af: athrow
      // 0b0: ldc2_w 4245852985089482367
      // 0b3: lload 2
      // 0b4: pop2
      // 0b5: pop2
      // 0b6: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0b9: ldc2_w 4222892391498868437
      // 0bc: lload 2
      // 0bd: pop2
      // 0be: pop2
      // 0bf: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0c2: ldc2_w 4222823437100877283
      // 0c5: lload 2
      // 0c6: pop2
      // 0c7: pop2
      // 0c8: invokevirtual net/minecraft/class_1297.method_5799 ()Z
      // 0cb: goto 0db
      // 0ce: ldc2_w 4246079232400850022
      // 0d1: lload 2
      // 0d2: pop2
      // 0d3: pop2
      // 0d4: checkcast net/minecraft/class_151
      // 0d7: invokestatic org/rusherhack/client/impl/Module_11FBA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0da: athrow
      // 0db: aload 4
      // 0dd: ifnull 11e
      // 0e0: ifne 121
      // 0e3: goto 0f3
      // 0e6: ldc2_w 4246079232400850022
      // 0e9: lload 2
      // 0ea: pop2
      // 0eb: pop2
      // 0ec: checkcast net/minecraft/class_151
      // 0ef: invokestatic org/rusherhack/client/impl/Module_11FBA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0f2: athrow
      // 0f3: ldc2_w 4245852985089482367
      // 0f6: lload 2
      // 0f7: pop2
      // 0f8: pop2
      // 0f9: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0fc: ldc2_w 4222892391498868437
      // 0ff: lload 2
      // 100: pop2
      // 101: pop2
      // 102: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 105: ldc2_w 4243824175493953736
      // 108: lload 2
      // 109: pop2
      // 10a: pop2
      // 10b: invokevirtual net/minecraft/class_1297.method_5771 ()Z
      // 10e: goto 11e
      // 111: ldc2_w 4246079232400850022
      // 114: lload 2
      // 115: pop2
      // 116: pop2
      // 117: checkcast net/minecraft/class_151
      // 11a: invokestatic org/rusherhack/client/impl/Module_11FBA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 11d: athrow
      // 11e: ifeq 141
      // 121: aload 1
      // 122: bipush 5
      // 123: bipush 3
      // 124: ishr
      // 125: bipush 1
      // 126: dup
      // 127: pop2
      // 128: ldc2_w 4231499589795940241
      // 12b: lload 2
      // 12c: pop2
      // 12d: pop2
      // 12e: putfield org/rusherhack/client/impl/Module_11FBA7.H Z
      // 131: goto 141
      // 134: ldc2_w 4246079232400850022
      // 137: lload 2
      // 138: pop2
      // 139: pop2
      // 13a: checkcast net/minecraft/class_151
      // 13d: invokestatic org/rusherhack/client/impl/Module_11FBA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 140: athrow
      // 141: return
   }

   private void Л() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_11FBA7.a J
      // 003: ldc2_w 91613570921336
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w -1198697375577596783
      // 00b: lload 1
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Ű.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 011: astore 3
      // 012: aload 0
      // 013: astore 4
      // 015: aload 4
      // 017: ldc2_w -1213593465379971867
      // 01a: lload 1
      // 01b: invokedynamic i (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 020: ifnull 0c2
      // 023: ldc2_w -1214775686877574217
      // 026: lload 1
      // 027: pop2
      // 028: pop2
      // 029: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 02c: ldc2_w -1201676632870964451
      // 02f: lload 1
      // 030: invokedynamic i (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 035: ldc2_w -1193332914140260107
      // 038: lload 1
      // 039: invokedynamic º (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03e: aload 3
      // 03f: ifnull 0bf
      // 042: goto 04f
      // 045: ldc2_w -1214448349361362514
      // 048: lload 1
      // 049: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e: athrow
      // 04f: ifne 089
      // 052: goto 05f
      // 055: ldc2_w -1214448349361362514
      // 058: lload 1
      // 059: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05e: athrow
      // 05f: ldc2_w -1199356520432142441
      // 062: lload 1
      // 063: pop2
      // 064: pop2
      // 065: invokestatic org/rusherhack/client/api/utils/PlayerUtils.isStuck ()Z
      // 068: aload 3
      // 069: ifnull 0bf
      // 06c: goto 079
      // 06f: ldc2_w -1214448349361362514
      // 072: lload 1
      // 073: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 078: athrow
      // 079: ifeq 0c2
      // 07c: goto 089
      // 07f: ldc2_w -1214448349361362514
      // 082: lload 1
      // 083: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 088: athrow
      // 089: aload 4
      // 08b: aload 3
      // 08c: ifnull 0c5
      // 08f: goto 09c
      // 092: ldc2_w -1214448349361362514
      // 095: lload 1
      // 096: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b: athrow
      // 09c: ldc2_w -1199635782690110363
      // 09f: lload 1
      // 0a0: invokedynamic i (Ljava/lang/Object;JJ)Lorg/rusherhack/core/utils/Timer; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: bipush 5
      // 0a6: bipush 1
      // 0a7: dup
      // 0a8: pop2
      // 0a9: ldc2_w -1203213197034102146
      // 0ac: lload 1
      // 0ad: pop2
      // 0ae: pop2
      // 0af: invokevirtual org/rusherhack/core/utils/Timer.ticksPassed (I)Z
      // 0b2: goto 0bf
      // 0b5: ldc2_w -1214448349361362514
      // 0b8: lload 1
      // 0b9: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: athrow
      // 0bf: ifne 0c3
      // 0c2: return
      // 0c3: aload 4
      // 0c5: ldc2_w -1213593465379971867
      // 0c8: lload 1
      // 0c9: invokedynamic i (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce: astore 0
      // 0cf: ldc2_w -1214775686877574217
      // 0d2: lload 1
      // 0d3: pop2
      // 0d4: pop2
      // 0d5: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0d8: ldc2_w -1199950645994127679
      // 0db: lload 1
      // 0dc: invokedynamic i (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: aload 0
      // 0e2: ldc2_w -1206602150257547306
      // 0e5: lload 1
      // 0e6: invokedynamic º (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb: dup
      // 0ec: astore 5
      // 0ee: aload 3
      // 0ef: ifnull 124
      // 0f2: ldc2_w -1205918225581760631
      // 0f5: lload 1
      // 0f6: invokedynamic º (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb: ifeq 122
      // 0fe: goto 10b
      // 101: ldc2_w -1214448349361362514
      // 104: lload 1
      // 105: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a: athrow
      // 10b: aload 4
      // 10d: aconst_null
      // 10e: ldc2_w -1213593465379971867
      // 111: lload 1
      // 112: invokedynamic è (Ljava/lang/Object;Lnet/minecraft/class_2338;JJ)V bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: return
      // 118: ldc2_w -1214448349361362514
      // 11b: lload 1
      // 11c: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 121: athrow
      // 122: aload 5
      // 124: ldc2_w -1203921374282250367
      // 127: lload 1
      // 128: invokedynamic º (Ljava/lang/Object;JJ)Lnet/minecraft/class_2248; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12d: astore 7
      // 12f: aload 4
      // 131: aload 7
      // 133: aload 5
      // 135: aload 0
      // 136: invokedynamic test (Lorg/rusherhack/client/impl/Module_11FBA7;Lnet/minecraft/class_2248;Lnet/minecraft/class_2680;Lnet/minecraft/class_2338;)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, org/rusherhack/client/impl/Module_11FBA7.lambda$tryMLGItemRetrieval$2 (Lnet/minecraft/class_2248;Lnet/minecraft/class_2680;Lnet/minecraft/class_2338;Lnet/minecraft/class_1799;)Z, (Lnet/minecraft/class_1799;)Z ]
      // 13b: bipush 1
      // 13c: dup
      // 13d: pop2
      // 13e: bipush 3
      // 13f: bipush 5
      // 140: iand
      // 141: dup
      // 142: dup_x1
      // 143: dup
      // 144: pop2
      // 145: ldc2_w -1203776629248319866
      // 148: lload 1
      // 149: pop2
      // 14a: pop2
      // 14b: checkcast java/util/function/Predicate
      // 14e: invokestatic org/rusherhack/client/api/utils/InventoryUtils.findItem (Ljava/util/function/Predicate;ZZ)I
      // 151: istore 5
      // 153: ldc2_w -1213684848331719029
      // 156: lload 1
      // 157: pop2
      // 158: pop2
      // 159: getstatic org/rusherhack/client/impl/Ɛ.ǵ Lorg/rusherhack/client/impl/Ɛ;
      // 15c: ldc2_w -1198651056175077347
      // 15f: lload 1
      // 160: pop2
      // 161: pop2
      // 162: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 165: aload 3
      // 166: ifnull 1cb
      // 169: ifeq 1c9
      // 16c: goto 179
      // 16f: ldc2_w -1214448349361362514
      // 172: lload 1
      // 173: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 178: athrow
      // 179: ldc2_w -1213684848331719029
      // 17c: lload 1
      // 17d: pop2
      // 17e: pop2
      // 17f: getstatic org/rusherhack/client/impl/Ɛ.ǵ Lorg/rusherhack/client/impl/Ɛ;
      // 182: ldc2_w -1213285850033508908
      // 185: lload 1
      // 186: pop2
      // 187: pop2
      // 188: getfield org/rusherhack/client/impl/Ɛ.Ȯ Lorg/rusherhack/core/setting/EnumSetting;
      // 18b: ldc2_w -1199804689648390610
      // 18e: lload 1
      // 18f: pop2
      // 190: pop2
      // 191: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 194: ldc2_w -1199691652236337687
      // 197: lload 1
      // 198: pop2
      // 199: pop2
      // 19a: getstatic org/rusherhack/client/impl/ǌ.PACKET Lorg/rusherhack/client/impl/ǌ;
      // 19d: if_acmpne 1c9
      // 1a0: goto 1ad
      // 1a3: ldc2_w -1214448349361362514
      // 1a6: lload 1
      // 1a7: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ac: athrow
      // 1ad: ldc2_w -1206806236088629504
      // 1b0: lload 1
      // 1b1: pop2
      // 1b2: pop2
      // 1b3: invokestatic org/rusherhack/client/api/utils/InventoryUtils.getSelectedHotbarSlot ()I
      // 1b6: sipush 18914
      // 1b9: ldc2_w 2499517647152011421
      // 1bc: lload 1
      // 1bd: lxor
      // 1be: invokedynamic v (IJ)I bsm=org/rusherhack/client/impl/Module_11FBA7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c3: bipush 1
      // 1c4: dup
      // 1c5: pop2
      // 1c6: iadd
      // 1c7: istore 5
      // 1c9: iload 5
      // 1cb: aload 3
      // 1cc: ifnull 21e
      // 1cf: sipush 18914
      // 1d2: ldc2_w 2499517647152011421
      // 1d5: lload 1
      // 1d6: lxor
      // 1d7: invokedynamic v (IJ)I bsm=org/rusherhack/client/impl/Module_11FBA7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1dc: bipush 1
      // 1dd: dup
      // 1de: pop2
      // 1df: if_icmpge 206
      // 1e2: goto 1ef
      // 1e5: ldc2_w -1214448349361362514
      // 1e8: lload 1
      // 1e9: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ee: athrow
      // 1ef: aload 4
      // 1f1: aconst_null
      // 1f2: ldc2_w -1213593465379971867
      // 1f5: lload 1
      // 1f6: invokedynamic è (Ljava/lang/Object;Lnet/minecraft/class_2338;JJ)V bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fb: return
      // 1fc: ldc2_w -1214448349361362514
      // 1ff: lload 1
      // 200: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 205: athrow
      // 206: aload 0
      // 207: ldc2_w -1203434282869704260
      // 20a: lload 1
      // 20b: pop2
      // 20c: pop2
      // 20d: checkcast net/minecraft/class_2382
      // 210: invokestatic org/rusherhack/client/B.Г (Lnet/minecraft/class_2382;)F
      // 213: f2d
      // 214: ldc2_w -1200530940421513183
      // 217: lload 1
      // 218: pop2
      // 219: pop2
      // 21a: invokestatic org/rusherhack/client/api/utils/PlayerUtils.getBlockReach ()D
      // 21d: dcmpl
      // 21e: ifle 222
      // 221: return
      // 222: ldc2_w -1204887406758105394
      // 225: lload 1
      // 226: pop2
      // 227: pop2
      // 228: invokestatic org/rusherhack/client/api/RusherHackAPI.getRotationManager ()Lorg/rusherhack/client/api/system/IRotationManager;
      // 22b: astore 6
      // 22d: aload 0
      // 22e: aload 6
      // 230: dup_x1
      // 231: aload 0
      // 232: ldc2_w -1202082937987615622
      // 235: lload 1
      // 236: pop2
      // 237: pop2
      // 238: checkcast net/minecraft/class_2338
      // 23b: invokeinterface org/rusherhack/client/api/system/IRotationManager.updateRotation (Lnet/minecraft/class_2338;)V 2
      // 240: ldc2_w -1203057431460306175
      // 243: lload 1
      // 244: pop2
      // 245: pop2
      // 246: checkcast net/minecraft/class_2338
      // 249: invokeinterface org/rusherhack/client/api/system/IRotationManager.getLookRaycast (Lnet/minecraft/class_2338;)Lnet/minecraft/class_3965; 2
      // 24e: dup
      // 24f: astore 0
      // 250: ldc2_w -1191517407992607027
      // 253: lload 1
      // 254: pop2
      // 255: pop2
      // 256: invokevirtual net/minecraft/class_3965.method_17783 ()Lnet/minecraft/class_239$class_240;
      // 259: ldc2_w -1212379936978273704
      // 25c: lload 1
      // 25d: pop2
      // 25e: pop2
      // 25f: getstatic net/minecraft/class_239$class_240.field_1333 Lnet/minecraft/class_239$class_240;
      // 262: if_acmpne 270
      // 265: return
      // 266: ldc2_w -1214448349361362514
      // 269: lload 1
      // 26a: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26f: athrow
      // 270: iload 5
      // 272: sipush 3827
      // 275: ldc2_w 2494973732346797960
      // 278: lload 1
      // 279: lxor
      // 27a: invokedynamic v (IJ)I bsm=org/rusherhack/client/impl/Module_11FBA7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27f: bipush 1
      // 280: dup
      // 281: pop2
      // 282: if_icmpge 29b
      // 285: ldc2_w -1202968458772028357
      // 288: lload 1
      // 289: pop2
      // 28a: pop2
      // 28b: getstatic net/minecraft/class_1268.field_5808 Lnet/minecraft/class_1268;
      // 28e: goto 2a4
      // 291: ldc2_w -1214448349361362514
      // 294: lload 1
      // 295: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29a: athrow
      // 29b: ldc2_w -1201250392649595532
      // 29e: lload 1
      // 29f: pop2
      // 2a0: pop2
      // 2a1: getstatic net/minecraft/class_1268.field_5810 Lnet/minecraft/class_1268;
      // 2a4: astore 6
      // 2a6: ldc2_w -1206806236088629504
      // 2a9: lload 1
      // 2aa: pop2
      // 2ab: pop2
      // 2ac: invokestatic org/rusherhack/client/api/utils/InventoryUtils.getSelectedHotbarSlot ()I
      // 2af: istore 8
      // 2b1: aload 6
      // 2b3: ldc2_w -1202968458772028357
      // 2b6: lload 1
      // 2b7: pop2
      // 2b8: pop2
      // 2b9: getstatic net/minecraft/class_1268.field_5808 Lnet/minecraft/class_1268;
      // 2bc: if_acmpne 2e8
      // 2bf: iload 5
      // 2c1: sipush 18914
      // 2c4: ldc2_w 2499517647152011421
      // 2c7: lload 1
      // 2c8: lxor
      // 2c9: invokedynamic v (IJ)I bsm=org/rusherhack/client/impl/Module_11FBA7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ce: bipush 1
      // 2cf: dup
      // 2d0: pop2
      // 2d1: isub
      // 2d2: ldc2_w -1193399005170487796
      // 2d5: lload 1
      // 2d6: pop2
      // 2d7: pop2
      // 2d8: invokestatic org/rusherhack/client/api/utils/InventoryUtils.setHotbarSlot (I)V
      // 2db: goto 2e8
      // 2de: ldc2_w -1214448349361362514
      // 2e1: lload 1
      // 2e2: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e7: athrow
      // 2e8: aload 7
      // 2ea: instanceof net/minecraft/class_2263
      // 2ed: aload 3
      // 2ee: ifnull 367
      // 2f1: ifeq 327
      // 2f4: goto 301
      // 2f7: ldc2_w -1214448349361362514
      // 2fa: lload 1
      // 2fb: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 300: athrow
      // 301: aload 0
      // 302: aload 4
      // 304: dup_x1
      // 305: dup_x2
      // 306: iload 5
      // 308: ldc2_w -1211875415477567583
      // 30b: lload 1
      // 30c: invokedynamic è (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 311: ldc2_w -1191689025677798797
      // 314: lload 1
      // 315: invokedynamic è (Ljava/lang/Object;Lnet/minecraft/class_3965;JJ)V bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31a: goto 36a
      // 31d: ldc2_w -1214448349361362514
      // 320: lload 1
      // 321: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 326: athrow
      // 327: ldc2_w -1214775686877574217
      // 32a: lload 1
      // 32b: pop2
      // 32c: pop2
      // 32d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 330: ldc2_w -1200056803640360558
      // 333: lload 1
      // 334: pop2
      // 335: pop2
      // 336: getfield net/minecraft/class_310.field_1761 Lnet/minecraft/class_636;
      // 339: aload 0
      // 33a: ldc2_w -1214361675162471936
      // 33d: lload 1
      // 33e: pop2
      // 33f: pop2
      // 340: invokevirtual net/minecraft/class_3965.method_17777 ()Lnet/minecraft/class_2338;
      // 343: aload 0
      // 344: ldc2_w -1206685880847340719
      // 347: lload 1
      // 348: pop2
      // 349: pop2
      // 34a: invokevirtual net/minecraft/class_3965.method_17780 ()Lnet/minecraft/class_2350;
      // 34d: ldc2_w -1212793406257345511
      // 350: lload 1
      // 351: pop2
      // 352: pop2
      // 353: checkcast net/minecraft/class_2350
      // 356: checkcast net/minecraft/class_2338
      // 359: invokevirtual net/minecraft/class_636.method_2902 (Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;)Z
      // 35c: iload 8
      // 35e: ldc2_w -1193399005170487796
      // 361: lload 1
      // 362: pop2
      // 363: pop2
      // 364: invokestatic org/rusherhack/client/api/utils/InventoryUtils.setHotbarSlot (I)V
      // 367: pop
      // 368: aload 4
      // 36a: aconst_null
      // 36b: ldc2_w -1213593465379971867
      // 36e: lload 1
      // 36f: invokedynamic è (Ljava/lang/Object;Lnet/minecraft/class_2338;JJ)V bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 374: return
   }

   public static void Ù(int param0, int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_11FBA7.a J
      // 003: ldc2_w 30831437396104
      // 006: lxor
      // 007: lstore 2
      // 008: iload 0
      // 009: iload 1
      // 00a: istore 0
      // 00b: istore 1
      // 00c: ldc2_w -6580585550958864543
      // 00f: lload 2
      // 010: pop2
      // 011: pop2
      // 012: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 015: ldc2_w -6569502080453066681
      // 018: lload 2
      // 019: pop2
      // 01a: pop2
      // 01b: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 01e: ldc2_w -6581793250644882846
      // 021: lload 2
      // 022: pop2
      // 023: pop2
      // 024: getfield net/minecraft/class_310.field_1761 Lnet/minecraft/class_636;
      // 027: ldc2_w -6569502080453066681
      // 02a: lload 2
      // 02b: pop2
      // 02c: pop2
      // 02d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 030: ldc2_w -6583552229367547667
      // 033: lload 2
      // 034: pop2
      // 035: pop2
      // 036: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 039: ldc2_w -6591474294750167208
      // 03c: lload 2
      // 03d: pop2
      // 03e: pop2
      // 03f: getfield net/minecraft/class_1657.field_7512 Lnet/minecraft/class_1703;
      // 042: ldc2_w -6580151009040087714
      // 045: lload 2
      // 046: pop2
      // 047: pop2
      // 048: getfield net/minecraft/class_1703.field_7763 I
      // 04b: iload 1
      // 04c: iload 0
      // 04d: ldc2_w -6592532060296661085
      // 050: lload 2
      // 051: pop2
      // 052: pop2
      // 053: getstatic net/minecraft/class_1713.field_7791 Lnet/minecraft/class_1713;
      // 056: ldc2_w -6569502080453066681
      // 059: lload 2
      // 05a: pop2
      // 05b: pop2
      // 05c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 05f: ldc2_w -6583552229367547667
      // 062: lload 2
      // 063: pop2
      // 064: pop2
      // 065: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 068: ldc2_w -6569219210880700892
      // 06b: lload 2
      // 06c: pop2
      // 06d: pop2
      // 06e: checkcast net/minecraft/class_1657
      // 071: checkcast net/minecraft/class_1713
      // 074: invokevirtual net/minecraft/class_636.method_2906 (IIILnet/minecraft/class_1713;Lnet/minecraft/class_1657;)V
      // 077: ldc2_w -6569502080453066681
      // 07a: lload 2
      // 07b: pop2
      // 07c: pop2
      // 07d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 080: ldc2_w -6581793250644882846
      // 083: lload 2
      // 084: pop2
      // 085: pop2
      // 086: getfield net/minecraft/class_310.field_1761 Lnet/minecraft/class_636;
      // 089: ldc2_w -6582180046682481412
      // 08c: lload 2
      // 08d: pop2
      // 08e: pop2
      // 08f: invokevirtual net/minecraft/class_636.method_2927 ()V
      // 092: astore 4
      // 094: ldc2_w -6569502080453066681
      // 097: lload 2
      // 098: pop2
      // 099: pop2
      // 09a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 09d: aload 4
      // 09f: ifnull 0da
      // 0a2: ldc2_w -6566258491093925106
      // 0a5: lload 2
      // 0a6: pop2
      // 0a7: pop2
      // 0a8: getfield net/minecraft/class_310.field_1755 Lnet/minecraft/class_437;
      // 0ab: instanceof net/minecraft/class_465
      // 0ae: ifne 123
      // 0b1: goto 0c1
      // 0b4: ldc2_w -6569301661418266018
      // 0b7: lload 2
      // 0b8: pop2
      // 0b9: pop2
      // 0ba: checkcast net/minecraft/class_151
      // 0bd: invokestatic org/rusherhack/client/impl/Module_11FBA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c0: athrow
      // 0c1: ldc2_w -6569502080453066681
      // 0c4: lload 2
      // 0c5: pop2
      // 0c6: pop2
      // 0c7: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0ca: goto 0da
      // 0cd: ldc2_w -6569301661418266018
      // 0d0: lload 2
      // 0d1: pop2
      // 0d2: pop2
      // 0d3: checkcast net/minecraft/class_151
      // 0d6: invokestatic org/rusherhack/client/impl/Module_11FBA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d9: athrow
      // 0da: ldc2_w -6583552229367547667
      // 0dd: lload 2
      // 0de: pop2
      // 0df: pop2
      // 0e0: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0e3: ldc2_w -6567418885142176110
      // 0e6: lload 2
      // 0e7: pop2
      // 0e8: pop2
      // 0e9: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 0ec: new net/minecraft/class_2815
      // 0ef: dup
      // 0f0: ldc2_w -6569502080453066681
      // 0f3: lload 2
      // 0f4: pop2
      // 0f5: pop2
      // 0f6: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0f9: ldc2_w -6583552229367547667
      // 0fc: lload 2
      // 0fd: pop2
      // 0fe: pop2
      // 0ff: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 102: ldc2_w -6591474294750167208
      // 105: lload 2
      // 106: pop2
      // 107: pop2
      // 108: getfield net/minecraft/class_1657.field_7512 Lnet/minecraft/class_1703;
      // 10b: ldc2_w -6580151009040087714
      // 10e: lload 2
      // 10f: pop2
      // 110: pop2
      // 111: getfield net/minecraft/class_1703.field_7763 I
      // 114: invokespecial net/minecraft/class_2815.<init> (I)V
      // 117: ldc2_w -6581261548477733496
      // 11a: lload 2
      // 11b: pop2
      // 11c: pop2
      // 11d: checkcast net/minecraft/class_2596
      // 120: invokevirtual net/minecraft/class_8673.method_52787 (Lnet/minecraft/class_2596;)V
      // 123: return
   }

   public Module_11FBA7() {
      long var1 = a ^ 77394183327699L;
      short var10001 = 21331;
      long var10002 = 46207950214643894L ^ var1;
      String var3 = C_1F2043.ӭ("GfOhee");
      short var6 = 25106;
      long var10003 = 8605693859052089846L ^ var1;
      var10003 = 1438126738627943030L;
      super(var3, "Stops fall damage on some servers", ModuleCategory.MOVEMENT);
      short var7 = 2400;
      var10003 = 2002853647346997890L ^ var1;
      var10003 = 1431466386930250616L;
      String var8 = C_1F2043.ӭ("<enc:680a5de1>");
      var10003 = 1434891328179712517L;
      EnumSetting var4 = new EnumSetting<>(var8, Enum_1B0193.GRIM);
      Consumer var9 = var1x -> {
         long var2 = a ^ 23147194682450L;
         int var10001x = 2 ^ 3;
         int var10003x = 2 ^ 3;
         long var10002x = 1180457166411360047L;
         this.ֆ = (boolean)var10001x;
      };
      var10003 = 1439063328497653970L;
      this.Ќ = var4.onChange(var9);
      short var10010 = 10647;
      long var10011 = 5239748897920301680L ^ var1;
      var10011 = 1430331407159455694L;
      long var10012 = 1435235667465330002L;
      Float var24 = 3.0F;
      long var10013 = 1435235667465330002L;
      Float var25 = 1.0F;
      long var10014 = 1435235667465330002L;
      this.τ = new NumberSetting<>("Stops fall damage on some servers", var24, var25, 10.0F);
      this.ϴ = new Timer();
      boolean var10007 = true;
      long var10006 = 1406698182246253322L;
      this.щ = -1;
      int var10005 = 1;
      long var10004 = 1407275201205560905L;
      this.Ɩ = -1;
      boolean var15 = true;
      Setting[] var5 = new Setting[2];
      boolean var16 = true;
      int var17 = 3 & 4;
      var10005 = (boolean)1;
      long var20 = 1432615037077392784L;
      var5[var17] = this.Ќ;
      int var18 = 3 & 5;
      var10005 = 3 & 5;
      long var22 = 1438569222041734352L;
      var5[var18] = this.τ;
      e<"º">(this, var5, 1435549760745614824L, var1);
   }

   private float ɱ(class_2680 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_11FBA7.a J
      // 003: ldc2_w 134665510881653
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -7687514553983670628
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 011: astore 4
      // 013: aload 0
      // 014: astore 5
      // 016: aload 1
      // 017: aload 4
      // 019: ifnull 054
      // 01c: ldc2_w -7686934806351404995
      // 01f: lload 2
      // 020: pop2
      // 021: pop2
      // 022: getstatic net/minecraft/class_3481.field_36327 Lnet/minecraft/class_6862;
      // 025: ldc2_w -7691085365468013484
      // 028: lload 2
      // 029: pop2
      // 02a: pop2
      // 02b: checkcast net/minecraft/class_6862
      // 02e: invokevirtual net/minecraft/class_4970$class_4971.method_26164 (Lnet/minecraft/class_6862;)Z
      // 031: ifeq 053
      // 034: goto 044
      // 037: ldc2_w -7698832639894432861
      // 03a: lload 2
      // 03b: pop2
      // 03c: pop2
      // 03d: checkcast net/minecraft/class_151
      // 040: invokestatic org/rusherhack/client/impl/Module_11FBA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 043: athrow
      // 044: fconst_0
      // 045: freturn
      // 046: ldc2_w -7698832639894432861
      // 049: lload 2
      // 04a: pop2
      // 04b: pop2
      // 04c: checkcast net/minecraft/class_151
      // 04f: invokestatic org/rusherhack/client/impl/Module_11FBA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 052: athrow
      // 053: aload 1
      // 054: ldc2_w -7689924076076171892
      // 057: lload 2
      // 058: pop2
      // 059: pop2
      // 05a: invokevirtual net/minecraft/class_4970$class_4971.method_26204 ()Lnet/minecraft/class_2248;
      // 05d: dup
      // 05e: astore 0
      // 05f: instanceof net/minecraft/class_5635
      // 062: aload 4
      // 064: ifnull 08e
      // 067: ifne 0d4
      // 06a: goto 07a
      // 06d: ldc2_w -7698832639894432861
      // 070: lload 2
      // 071: pop2
      // 072: pop2
      // 073: checkcast net/minecraft/class_151
      // 076: invokestatic org/rusherhack/client/impl/Module_11FBA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 079: athrow
      // 07a: aload 0
      // 07b: instanceof net/minecraft/class_2490
      // 07e: goto 08e
      // 081: ldc2_w -7698832639894432861
      // 084: lload 2
      // 085: pop2
      // 086: pop2
      // 087: checkcast net/minecraft/class_151
      // 08a: invokestatic org/rusherhack/client/impl/Module_11FBA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 08d: athrow
      // 08e: aload 4
      // 090: ifnull 0d1
      // 093: ifeq 0e3
      // 096: goto 0a6
      // 099: ldc2_w -7698832639894432861
      // 09c: lload 2
      // 09d: pop2
      // 09e: pop2
      // 09f: checkcast net/minecraft/class_151
      // 0a2: invokestatic org/rusherhack/client/impl/Module_11FBA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0a5: athrow
      // 0a6: ldc2_w -7698596958725148230
      // 0a9: lload 2
      // 0aa: pop2
      // 0ab: pop2
      // 0ac: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0af: ldc2_w -7683175804372530928
      // 0b2: lload 2
      // 0b3: pop2
      // 0b4: pop2
      // 0b5: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0b8: ldc2_w -7686167292541530190
      // 0bb: lload 2
      // 0bc: pop2
      // 0bd: pop2
      // 0be: invokevirtual net/minecraft/class_1297.method_21750 ()Z
      // 0c1: goto 0d1
      // 0c4: ldc2_w -7698832639894432861
      // 0c7: lload 2
      // 0c8: pop2
      // 0c9: pop2
      // 0ca: checkcast net/minecraft/class_151
      // 0cd: invokestatic org/rusherhack/client/impl/Module_11FBA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d0: athrow
      // 0d1: ifne 0e3
      // 0d4: fconst_0
      // 0d5: freturn
      // 0d6: ldc2_w -7698832639894432861
      // 0d9: lload 2
      // 0da: pop2
      // 0db: pop2
      // 0dc: checkcast net/minecraft/class_151
      // 0df: invokestatic org/rusherhack/client/impl/Module_11FBA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e2: athrow
      // 0e3: ldc2_w -7688927585315213007
      // 0e6: lload 2
      // 0e7: pop2
      // 0e8: pop2
      // 0e9: invokestatic org/rusherhack/client/api/utils/PlayerUtils.getFallDistance ()F
      // 0ec: ldc_w 10.0
      // 0ef: ldc2_w -7687962817047956196
      // 0f2: lload 2
      // 0f3: pop2
      // 0f4: pop2
      // 0f5: invokestatic java/lang/Math.max (FF)F
      // 0f8: fstore 6
      // 0fa: fconst_1
      // 0fb: fstore 7
      // 0fd: aload 0
      // 0fe: instanceof net/minecraft/class_2244
      // 101: aload 4
      // 103: ifnull 13a
      // 106: ifeq 126
      // 109: goto 119
      // 10c: ldc2_w -7698832639894432861
      // 10f: lload 2
      // 110: pop2
      // 111: pop2
      // 112: checkcast net/minecraft/class_151
      // 115: invokestatic org/rusherhack/client/impl/Module_11FBA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 118: athrow
      // 119: fload 6
      // 11b: ldc_w 0.5
      // 11e: fmul
      // 11f: fstore 6
      // 121: aload 4
      // 123: ifnonnull 23e
      // 126: aload 0
      // 127: instanceof net/minecraft/class_2380
      // 12a: goto 13a
      // 12d: ldc2_w -7698832639894432861
      // 130: lload 2
      // 131: pop2
      // 132: pop2
      // 133: checkcast net/minecraft/class_151
      // 136: invokestatic org/rusherhack/client/impl/Module_11FBA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 139: athrow
      // 13a: aload 4
      // 13c: ifnull 16f
      // 13f: ifeq 15b
      // 142: goto 152
      // 145: ldc2_w -7698832639894432861
      // 148: lload 2
      // 149: pop2
      // 14a: pop2
      // 14b: checkcast net/minecraft/class_151
      // 14e: invokestatic org/rusherhack/client/impl/Module_11FBA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 151: athrow
      // 152: ldc 0.2
      // 154: fstore 7
      // 156: aload 4
      // 158: ifnonnull 23e
      // 15b: aload 0
      // 15c: instanceof net/minecraft/class_4622
      // 15f: goto 16f
      // 162: ldc2_w -7698832639894432861
      // 165: lload 2
      // 166: pop2
      // 167: pop2
      // 168: checkcast net/minecraft/class_151
      // 16b: invokestatic org/rusherhack/client/impl/Module_11FBA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 16e: athrow
      // 16f: aload 4
      // 171: ifnull 1a4
      // 174: ifeq 190
      // 177: goto 187
      // 17a: ldc2_w -7698832639894432861
      // 17d: lload 2
      // 17e: pop2
      // 17f: pop2
      // 180: checkcast net/minecraft/class_151
      // 183: invokestatic org/rusherhack/client/impl/Module_11FBA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 186: athrow
      // 187: ldc 0.2
      // 189: fstore 7
      // 18b: aload 4
      // 18d: ifnonnull 23e
      // 190: aload 0
      // 191: instanceof net/minecraft/class_5689
      // 194: goto 1a4
      // 197: ldc2_w -7698832639894432861
      // 19a: lload 2
      // 19b: pop2
      // 19c: pop2
      // 19d: checkcast net/minecraft/class_151
      // 1a0: invokestatic org/rusherhack/client/impl/Module_11FBA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1a3: athrow
      // 1a4: aload 4
      // 1a6: ifnull 263
      // 1a9: ifeq 23e
      // 1ac: goto 1bc
      // 1af: ldc2_w -7698832639894432861
      // 1b2: lload 2
      // 1b3: pop2
      // 1b4: pop2
      // 1b5: checkcast net/minecraft/class_151
      // 1b8: invokestatic org/rusherhack/client/impl/Module_11FBA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1bb: athrow
      // 1bc: aload 1
      // 1bd: ldc2_w -7688138958705216885
      // 1c0: lload 2
      // 1c1: pop2
      // 1c2: pop2
      // 1c3: getstatic net/minecraft/class_5689.field_28050 Lnet/minecraft/class_2754;
      // 1c6: ldc2_w -7689796366566218329
      // 1c9: lload 2
      // 1ca: pop2
      // 1cb: pop2
      // 1cc: checkcast net/minecraft/class_2769
      // 1cf: invokevirtual net/minecraft/class_2688.method_11654 (Lnet/minecraft/class_2769;)Ljava/lang/Comparable;
      // 1d2: aload 4
      // 1d4: ifnull 229
      // 1d7: goto 1e7
      // 1da: ldc2_w -7698832639894432861
      // 1dd: lload 2
      // 1de: pop2
      // 1df: pop2
      // 1e0: checkcast net/minecraft/class_151
      // 1e3: invokestatic org/rusherhack/client/impl/Module_11FBA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1e6: athrow
      // 1e7: ldc2_w -7699771925465148607
      // 1ea: lload 2
      // 1eb: pop2
      // 1ec: pop2
      // 1ed: getstatic net/minecraft/class_2350.field_11036 Lnet/minecraft/class_2350;
      // 1f0: if_acmpne 23e
      // 1f3: goto 203
      // 1f6: ldc2_w -7698832639894432861
      // 1f9: lload 2
      // 1fa: pop2
      // 1fb: pop2
      // 1fc: checkcast net/minecraft/class_151
      // 1ff: invokestatic org/rusherhack/client/impl/Module_11FBA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 202: athrow
      // 203: aload 1
      // 204: ldc2_w -7700523224993484103
      // 207: lload 2
      // 208: pop2
      // 209: pop2
      // 20a: getstatic net/minecraft/class_5689.field_28051 Lnet/minecraft/class_2754;
      // 20d: ldc2_w -7689796366566218329
      // 210: lload 2
      // 211: pop2
      // 212: pop2
      // 213: checkcast net/minecraft/class_2769
      // 216: invokevirtual net/minecraft/class_2688.method_11654 (Lnet/minecraft/class_2769;)Ljava/lang/Comparable;
      // 219: goto 229
      // 21c: ldc2_w -7698832639894432861
      // 21f: lload 2
      // 220: pop2
      // 221: pop2
      // 222: checkcast net/minecraft/class_151
      // 225: invokestatic org/rusherhack/client/impl/Module_11FBA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 228: athrow
      // 229: ldc2_w -7687307360014221885
      // 22c: lload 2
      // 22d: pop2
      // 22e: pop2
      // 22f: getstatic net/minecraft/class_5691.field_28065 Lnet/minecraft/class_5691;
      // 232: if_acmpne 23e
      // 235: fload 6
      // 237: fconst_2
      // 238: fadd
      // 239: fstore 6
      // 23b: fconst_2
      // 23c: fstore 7
      // 23e: ldc2_w -7698596958725148230
      // 241: lload 2
      // 242: pop2
      // 243: pop2
      // 244: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 247: ldc2_w -7683175804372530928
      // 24a: lload 2
      // 24b: pop2
      // 24c: pop2
      // 24d: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 250: checkcast org/rusherhack/client/api/accessors/entity/IMixinLivingEntity
      // 253: fload 6
      // 255: f2d
      // 256: fload 7
      // 258: ldc2_w -7685107349878548066
      // 25b: lload 2
      // 25c: pop2
      // 25d: pop2
      // 25e: invokeinterface org/rusherhack/client/api/accessors/entity/IMixinLivingEntity.invokeCalculateFallDamage (DF)I 4
      // 263: i2f
      // 264: dup
      // 265: fstore 1
      // 266: fconst_0
      // 267: aload 4
      // 269: ifnull 2d5
      // 26c: fcmpg
      // 26d: ifgt 28f
      // 270: goto 280
      // 273: ldc2_w -7698832639894432861
      // 276: lload 2
      // 277: pop2
      // 278: pop2
      // 279: checkcast net/minecraft/class_151
      // 27c: invokestatic org/rusherhack/client/impl/Module_11FBA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 27f: athrow
      // 280: fconst_0
      // 281: freturn
      // 282: ldc2_w -7698832639894432861
      // 285: lload 2
      // 286: pop2
      // 287: pop2
      // 288: checkcast net/minecraft/class_151
      // 28b: invokestatic org/rusherhack/client/impl/Module_11FBA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 28e: athrow
      // 28f: ldc2_w -7698596958725148230
      // 292: lload 2
      // 293: pop2
      // 294: pop2
      // 295: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 298: ldc2_w -7683175804372530928
      // 29b: lload 2
      // 29c: pop2
      // 29d: pop2
      // 29e: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 2a1: ldc2_w -7698596958725148230
      // 2a4: lload 2
      // 2a5: pop2
      // 2a6: pop2
      // 2a7: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2aa: ldc2_w -7683175804372530928
      // 2ad: lload 2
      // 2ae: pop2
      // 2af: pop2
      // 2b0: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 2b3: ldc2_w -7691806162458514378
      // 2b6: lload 2
      // 2b7: pop2
      // 2b8: pop2
      // 2b9: invokevirtual net/minecraft/class_1297.method_48923 ()Lnet/minecraft/class_8109;
      // 2bc: ldc2_w -7701126132989907059
      // 2bf: lload 2
      // 2c0: pop2
      // 2c1: pop2
      // 2c2: invokevirtual net/minecraft/class_8109.method_48827 ()Lnet/minecraft/class_1282;
      // 2c5: ldc2_w -7699978261030549386
      // 2c8: lload 2
      // 2c9: pop2
      // 2ca: pop2
      // 2cb: checkcast net/minecraft/class_1282
      // 2ce: checkcast net/minecraft/class_1309
      // 2d1: invokestatic org/rusherhack/client/C_C69C99.F (Lnet/minecraft/class_1309;Lnet/minecraft/class_1282;)F
      // 2d4: dup
      // 2d5: fstore 0
      // 2d6: aload 4
      // 2d8: ifnull 2fd
      // 2db: fconst_0
      // 2dc: fcmpl
      // 2dd: ifle 2fc
      // 2e0: goto 2f0
      // 2e3: ldc2_w -7698832639894432861
      // 2e6: lload 2
      // 2e7: pop2
      // 2e8: pop2
      // 2e9: checkcast net/minecraft/class_151
      // 2ec: invokestatic org/rusherhack/client/impl/Module_11FBA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2ef: athrow
      // 2f0: fload 1
      // 2f1: fload 0
      // 2f2: ldc2_w -7686653273825520729
      // 2f5: lload 2
      // 2f6: pop2
      // 2f7: pop2
      // 2f8: invokestatic net/minecraft/class_1280.method_5497 (FF)F
      // 2fb: fstore 1
      // 2fc: fload 1
      // 2fd: freturn
   }

   @Subscribe(
      priority = 1000
   )
   private void Ќ(EventUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_11FBA7.a J
      // 003: ldc2_w 32830494910126
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -5004887182064465593
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Ű.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 011: astore 4
      // 013: aload 0
      // 014: astore 5
      // 016: ldc2_w -4975789863346053535
      // 019: lload 2
      // 01a: pop2
      // 01b: pop2
      // 01c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 01f: ldc2_w -5003846389032250300
      // 022: lload 2
      // 023: pop2
      // 024: pop2
      // 025: getfield net/minecraft/class_310.field_1761 Lnet/minecraft/class_636;
      // 028: ldc2_w -5002261433043229233
      // 02b: lload 2
      // 02c: pop2
      // 02d: pop2
      // 02e: invokevirtual net/minecraft/class_636.method_2920 ()Lnet/minecraft/class_1934;
      // 031: ldc2_w -5006088296682613140
      // 034: lload 2
      // 035: pop2
      // 036: pop2
      // 037: invokevirtual net/minecraft/class_1934.method_8388 ()Z
      // 03a: aload 4
      // 03c: ifnull 070
      // 03f: ifne 050
      // 042: goto 04f
      // 045: ldc2_w -4975590142205690760
      // 048: lload 2
      // 049: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e: athrow
      // 04f: return
      // 050: aload 5
      // 052: ldc2_w -4999857116055132947
      // 055: lload 2
      // 056: invokedynamic i (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/EnumSetting; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05b: ldc2_w -5003743877374559240
      // 05e: lload 2
      // 05f: pop2
      // 060: pop2
      // 061: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 064: checkcast org/rusherhack/client/impl/Enum_1B0193
      // 067: ldc2_w -5007951621893394284
      // 06a: lload 2
      // 06b: invokedynamic º (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 070: lookupswitch 3287 2 1 28 5 420
      // 08c: ldc2_w -4975789863346053535
      // 08f: lload 2
      // 090: pop2
      // 091: pop2
      // 092: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 095: bipush 0
      // 096: ifne 211
      // 099: ldc2_w -5006727413997771061
      // 09c: lload 2
      // 09d: invokedynamic i (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2: ldc2_w -5003689322734182584
      // 0a5: lload 2
      // 0a6: invokedynamic º (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: aload 4
      // 0ad: ifnull 116
      // 0b0: goto 0bd
      // 0b3: ldc2_w -4975590142205690760
      // 0b6: lload 2
      // 0b7: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc: athrow
      // 0bd: ifne 119
      // 0c0: goto 0cd
      // 0c3: ldc2_w -4975590142205690760
      // 0c6: lload 2
      // 0c7: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cc: athrow
      // 0cd: ldc2_w -5003474202224124182
      // 0d0: lload 2
      // 0d1: pop2
      // 0d2: pop2
      // 0d3: invokestatic org/rusherhack/client/api/utils/PlayerUtils.getFallDistance ()F
      // 0d6: aload 4
      // 0d8: ifnull 207
      // 0db: goto 0e8
      // 0de: ldc2_w -4975590142205690760
      // 0e1: lload 2
      // 0e2: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: athrow
      // 0e8: aload 5
      // 0ea: ldc2_w -5004756281502128723
      // 0ed: lload 2
      // 0ee: invokedynamic i (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3: ldc2_w -5003743877374559240
      // 0f6: lload 2
      // 0f7: pop2
      // 0f8: pop2
      // 0f9: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0fc: checkcast java/lang/Float
      // 0ff: ldc2_w -5006197695241594749
      // 102: lload 2
      // 103: pop2
      // 104: pop2
      // 105: invokevirtual java/lang/Float.floatValue ()F
      // 108: fcmpg
      // 109: goto 116
      // 10c: ldc2_w -4975590142205690760
      // 10f: lload 2
      // 110: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 115: athrow
      // 116: ifge 11a
      // 119: return
      // 11a: ldc2_w -4975789863346053535
      // 11d: lload 2
      // 11e: pop2
      // 11f: pop2
      // 120: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 123: ldc2_w -5006727413997771061
      // 126: lload 2
      // 127: invokedynamic i (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12c: ldc2_w -4972582565571755852
      // 12f: lload 2
      // 130: invokedynamic i (Ljava/lang/Object;JJ)Lnet/minecraft/class_634; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 135: new net/minecraft/class_2828$class_2830
      // 138: dup
      // 139: ldc2_w -4975789863346053535
      // 13c: lload 2
      // 13d: pop2
      // 13e: pop2
      // 13f: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 142: ldc2_w -5006727413997771061
      // 145: lload 2
      // 146: invokedynamic i (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14b: ldc2_w -4999747051763429102
      // 14e: lload 2
      // 14f: invokedynamic º (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 154: ldc2_w -4975789863346053535
      // 157: lload 2
      // 158: pop2
      // 159: pop2
      // 15a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 15d: ldc2_w -5006727413997771061
      // 160: lload 2
      // 161: invokedynamic i (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 166: ldc2_w -4972984531222558699
      // 169: lload 2
      // 16a: invokedynamic º (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16f: ldc2_w 1.0E-9
      // 172: dadd
      // 173: ldc2_w -4975789863346053535
      // 176: lload 2
      // 177: pop2
      // 178: pop2
      // 179: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 17c: ldc2_w -5006727413997771061
      // 17f: lload 2
      // 180: invokedynamic i (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 185: ldc2_w -5000124256058522828
      // 188: lload 2
      // 189: invokedynamic º (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18e: ldc2_w -4975789863346053535
      // 191: lload 2
      // 192: pop2
      // 193: pop2
      // 194: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 197: ldc2_w -5006727413997771061
      // 19a: lload 2
      // 19b: invokedynamic i (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a0: ldc2_w -4972906300418839125
      // 1a3: lload 2
      // 1a4: invokedynamic º (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a9: ldc2_w -4975789863346053535
      // 1ac: lload 2
      // 1ad: pop2
      // 1ae: pop2
      // 1af: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1b2: ldc2_w -5006727413997771061
      // 1b5: lload 2
      // 1b6: invokedynamic i (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bb: ldc2_w -4972354148608161826
      // 1be: lload 2
      // 1bf: invokedynamic º (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c4: ldc2_w -4975789863346053535
      // 1c7: lload 2
      // 1c8: pop2
      // 1c9: pop2
      // 1ca: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1cd: ldc2_w -5006727413997771061
      // 1d0: lload 2
      // 1d1: invokedynamic i (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d6: ldc2_w -4997271002354938589
      // 1d9: lload 2
      // 1da: invokedynamic º (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1df: ldc2_w -4975789863346053535
      // 1e2: lload 2
      // 1e3: pop2
      // 1e4: pop2
      // 1e5: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1e8: ldc2_w -5006727413997771061
      // 1eb: lload 2
      // 1ec: invokedynamic i (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f1: ldc2_w -5006619125205397250
      // 1f4: lload 2
      // 1f5: invokedynamic i (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fa: invokespecial net/minecraft/class_2828$class_2830.<init> (DDDFFZZ)V
      // 1fd: ldc2_w -5004439625265103954
      // 200: lload 2
      // 201: invokedynamic º (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 206: fconst_0
      // 207: ldc2_w -4997817267857335217
      // 20a: lload 2
      // 20b: pop2
      // 20c: pop2
      // 20d: invokestatic org/rusherhack/client/api/utils/PlayerUtils.setFallDistance (F)V
      // 210: return
      // 211: goto 095
      // 214: aload 5
      // 216: dup
      // 217: dup_x1
      // 218: bipush -1
      // 219: bipush 1
      // 21a: dup
      // 21b: pop2
      // 21c: ldc2_w -4974011162475926921
      // 21f: lload 2
      // 220: invokedynamic è (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 225: ldc2_w -4972712574735674542
      // 228: lload 2
      // 229: invokedynamic º (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22e: aload 4
      // 230: ifnull 354
      // 233: ldc2_w -4973382537500930252
      // 236: lload 2
      // 237: invokedynamic i (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23c: bipush -1
      // 23d: bipush 1
      // 23e: dup
      // 23f: pop2
      // 240: if_icmpeq 352
      // 243: goto 250
      // 246: ldc2_w -4975590142205690760
      // 249: lload 2
      // 24a: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24f: athrow
      // 250: aload 5
      // 252: aload 4
      // 254: ifnull 354
      // 257: goto 264
      // 25a: ldc2_w -4975590142205690760
      // 25d: lload 2
      // 25e: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 263: athrow
      // 264: ldc2_w -4972469156169397965
      // 267: lload 2
      // 268: invokedynamic i (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26d: ifnonnull 352
      // 270: goto 27d
      // 273: ldc2_w -4975590142205690760
      // 276: lload 2
      // 277: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27c: athrow
      // 27d: aload 5
      // 27f: aload 4
      // 281: ifnull 354
      // 284: goto 291
      // 287: ldc2_w -4975590142205690760
      // 28a: lload 2
      // 28b: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 290: athrow
      // 291: ldc2_w -5004546930071711309
      // 294: lload 2
      // 295: invokedynamic i (Ljava/lang/Object;JJ)Lorg/rusherhack/core/utils/Timer; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29a: bipush 5
      // 29b: bipush 1
      // 29c: dup
      // 29d: pop2
      // 29e: ldc2_w -5000370588450211928
      // 2a1: lload 2
      // 2a2: pop2
      // 2a3: pop2
      // 2a4: invokevirtual org/rusherhack/core/utils/Timer.ticksPassed (I)Z
      // 2a7: ifeq 352
      // 2aa: goto 2b7
      // 2ad: ldc2_w -4975590142205690760
      // 2b0: lload 2
      // 2b1: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b6: athrow
      // 2b7: aload 5
      // 2b9: aload 4
      // 2bb: ifnull 321
      // 2be: goto 2cb
      // 2c1: ldc2_w -4975590142205690760
      // 2c4: lload 2
      // 2c5: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ca: athrow
      // 2cb: ldc2_w -4973382537500930252
      // 2ce: lload 2
      // 2cf: invokedynamic i (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d4: sipush 18914
      // 2d7: ldc2_w 2499599528617151819
      // 2da: lload 2
      // 2db: lxor
      // 2dc: invokedynamic v (IJ)I bsm=org/rusherhack/client/impl/Module_11FBA7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e1: bipush 1
      // 2e2: dup
      // 2e3: pop2
      // 2e4: if_icmpge 31f
      // 2e7: goto 2f4
      // 2ea: ldc2_w -4975590142205690760
      // 2ed: lload 2
      // 2ee: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f3: athrow
      // 2f4: aload 5
      // 2f6: dup
      // 2f7: ldc2_w -4973382537500930252
      // 2fa: lload 2
      // 2fb: invokedynamic i (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 300: ldc2_w -5001565596923243818
      // 303: lload 2
      // 304: pop2
      // 305: pop2
      // 306: invokestatic org/rusherhack/client/api/utils/InventoryUtils.getSelectedHotbarSlot ()I
      // 309: ldc2_w -5001762252130645595
      // 30c: lload 2
      // 30d: invokedynamic z (IIJJ)V bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 312: goto 345
      // 315: ldc2_w -4975590142205690760
      // 318: lload 2
      // 319: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31e: athrow
      // 31f: aload 5
      // 321: dup
      // 322: ldc2_w -4973382537500930252
      // 325: lload 2
      // 326: invokedynamic i (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32b: sipush 18914
      // 32e: ldc2_w 2499599528617151819
      // 331: lload 2
      // 332: lxor
      // 333: invokedynamic v (IJ)I bsm=org/rusherhack/client/impl/Module_11FBA7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 338: bipush 1
      // 339: dup
      // 33a: pop2
      // 33b: isub
      // 33c: ldc2_w -4997166664783528998
      // 33f: lload 2
      // 340: pop2
      // 341: pop2
      // 342: invokestatic org/rusherhack/client/api/utils/InventoryUtils.setHotbarSlot (I)V
      // 345: bipush -1
      // 346: bipush 1
      // 347: dup
      // 348: pop2
      // 349: ldc2_w -4973382537500930252
      // 34c: lload 2
      // 34d: invokedynamic è (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 352: aload 5
      // 354: ldc2_w -4972218822733522581
      // 357: lload 2
      // 358: invokedynamic P (JJ)Lnet/minecraft/class_2248; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35d: ldc2_w -5002717453473874572
      // 360: lload 2
      // 361: invokedynamic º (Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 366: ldc2_w -4973802037478133672
      // 369: lload 2
      // 36a: invokedynamic º (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36f: fstore 1
      // 370: aconst_null
      // 371: astore 7
      // 373: fconst_0
      // 374: fstore 10
      // 376: ldc2_w -4975789863346053535
      // 379: lload 2
      // 37a: pop2
      // 37b: pop2
      // 37c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 37f: ldc2_w -5006727413997771061
      // 382: lload 2
      // 383: invokedynamic i (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 388: ldc2_w -5007520324672927571
      // 38b: lload 2
      // 38c: invokedynamic º (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 391: bipush 3
      // 392: bipush 1
      // 393: ishr
      // 394: dup
      // 395: dup
      // 396: pop2
      // 397: isub
      // 398: dup
      // 399: istore 0
      // 39a: ldc2_w -4973631846399009353
      // 39d: lload 2
      // 39e: pop2
      // 39f: pop2
      // 3a0: invokestatic org/rusherhack/client/api/utils/WorldUtils.getMinY ()I
      // 3a3: if_icmple 523
      // 3a6: ldc2_w -4975789863346053535
      // 3a9: lload 2
      // 3aa: pop2
      // 3ab: pop2
      // 3ac: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 3af: ldc2_w -5006727413997771061
      // 3b2: lload 2
      // 3b3: invokedynamic i (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b8: ldc2_w -5004377413019825470
      // 3bb: lload 2
      // 3bc: invokedynamic º (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c1: ldc2_w -4975789863346053535
      // 3c4: lload 2
      // 3c5: pop2
      // 3c6: pop2
      // 3c7: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 3ca: ldc2_w -5006727413997771061
      // 3cd: lload 2
      // 3ce: invokedynamic i (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d3: ldc2_w -5005360847799184879
      // 3d6: lload 2
      // 3d7: invokedynamic º (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3dc: ldc2_w -5005865614772899812
      // 3df: lload 2
      // 3e0: pop2
      // 3e1: pop2
      // 3e2: checkcast net/minecraft/class_243
      // 3e5: invokevirtual net/minecraft/class_243.method_1019 (Lnet/minecraft/class_243;)Lnet/minecraft/class_243;
      // 3e8: astore 8
      // 3ea: new net/minecraft/class_2338
      // 3ed: dup
      // 3ee: aload 8
      // 3f0: ldc2_w -5007175943361797188
      // 3f3: lload 2
      // 3f4: pop2
      // 3f5: pop2
      // 3f6: getfield net/minecraft/class_243.field_1352 D
      // 3f9: ldc2_w -5000061942595450343
      // 3fc: lload 2
      // 3fd: pop2
      // 3fe: pop2
      // 3ff: invokestatic net/minecraft/class_3532.method_15357 (D)I
      // 402: iload 0
      // 403: aload 8
      // 405: ldc2_w -5003370051959042037
      // 408: lload 2
      // 409: pop2
      // 40a: pop2
      // 40b: getfield net/minecraft/class_243.field_1350 D
      // 40e: ldc2_w -5000061942595450343
      // 411: lload 2
      // 412: pop2
      // 413: pop2
      // 414: invokestatic net/minecraft/class_3532.method_15357 (D)I
      // 417: invokespecial net/minecraft/class_2338.<init> (III)V
      // 41a: astore 9
      // 41c: ldc2_w -4975789863346053535
      // 41f: lload 2
      // 420: pop2
      // 421: pop2
      // 422: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 425: ldc2_w -5003879929522050281
      // 428: lload 2
      // 429: invokedynamic i (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42e: aload 9
      // 430: ldc2_w -5001520935966576128
      // 433: lload 2
      // 434: invokedynamic º (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 439: dup
      // 43a: astore 6
      // 43c: ldc2_w -5001817711217292705
      // 43f: lload 2
      // 440: invokedynamic º (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 445: aload 4
      // 447: ifnull 520
      // 44a: ifne 51c
      // 44d: goto 45a
      // 450: ldc2_w -4975590142205690760
      // 453: lload 2
      // 454: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 459: athrow
      // 45a: aload 6
      // 45c: ldc2_w -4975789863346053535
      // 45f: lload 2
      // 460: pop2
      // 461: pop2
      // 462: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 465: ldc2_w -5003879929522050281
      // 468: lload 2
      // 469: invokedynamic i (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46e: aload 9
      // 470: ldc2_w -4999006443047204662
      // 473: lload 2
      // 474: invokedynamic º (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_265; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 479: ldc2_w -4999234144780433807
      // 47c: lload 2
      // 47d: pop2
      // 47e: pop2
      // 47f: invokevirtual net/minecraft/class_265.method_1110 ()Z
      // 482: aload 4
      // 484: ifnull 4da
      // 487: goto 494
      // 48a: ldc2_w -4975590142205690760
      // 48d: lload 2
      // 48e: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 493: athrow
      // 494: ifeq 4ef
      // 497: goto 4a4
      // 49a: ldc2_w -4975590142205690760
      // 49d: lload 2
      // 49e: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a3: athrow
      // 4a4: aload 9
      // 4a6: ldc2_w -5000034467437567224
      // 4a9: lload 2
      // 4aa: pop2
      // 4ab: pop2
      // 4ac: invokevirtual net/minecraft/class_2338.method_10074 ()Lnet/minecraft/class_2338;
      // 4af: aload 4
      // 4b1: ifnull 507
      // 4b4: goto 4c1
      // 4b7: ldc2_w -4975590142205690760
      // 4ba: lload 2
      // 4bb: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c0: athrow
      // 4c1: ldc2_w -5007142649409599564
      // 4c4: lload 2
      // 4c5: pop2
      // 4c6: pop2
      // 4c7: checkcast net/minecraft/class_2338
      // 4ca: invokestatic org/rusherhack/client/api/utils/WorldUtils.isReplaceble (Lnet/minecraft/class_2338;)Z
      // 4cd: goto 4da
      // 4d0: ldc2_w -4975590142205690760
      // 4d3: lload 2
      // 4d4: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d9: athrow
      // 4da: ifeq 4ef
      // 4dd: aload 4
      // 4df: ifnonnull 51c
      // 4e2: goto 4ef
      // 4e5: ldc2_w -4975590142205690760
      // 4e8: lload 2
      // 4e9: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ee: athrow
      // 4ef: aload 9
      // 4f1: ldc2_w -5002912300978802205
      // 4f4: lload 2
      // 4f5: pop2
      // 4f6: pop2
      // 4f7: invokevirtual net/minecraft/class_2338.method_10084 ()Lnet/minecraft/class_2338;
      // 4fa: goto 507
      // 4fd: ldc2_w -4975590142205690760
      // 500: lload 2
      // 501: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 506: athrow
      // 507: dup
      // 508: astore 7
      // 50a: aload 5
      // 50c: aload 6
      // 50e: ldc2_w -4973802037478133672
      // 511: lload 2
      // 512: invokedynamic º (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 517: fstore 10
      // 519: goto 525
      // 51c: iinc 0 -1
      // 51f: iload 0
      // 520: goto 39a
      // 523: aload 7
      // 525: ifnonnull 529
      // 528: return
      // 529: bipush -1
      // 52a: bipush 1
      // 52b: dup
      // 52c: pop2
      // 52d: istore 0
      // 52e: sipush 3827
      // 531: fload 10
      // 533: fstore 8
      // 535: ldc2_w 2494892959100783198
      // 538: lload 2
      // 539: lxor
      // 53a: bipush 5
      // 53b: bipush 3
      // 53c: ishr
      // 53d: bipush 1
      // 53e: dup
      // 53f: pop2
      // 540: istore 9
      // 542: invokedynamic v (IJ)I bsm=org/rusherhack/client/impl/Module_11FBA7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 547: bipush 1
      // 548: dup
      // 549: pop2
      // 54a: dup
      // 54b: istore 6
      // 54d: sipush 15418
      // 550: ldc2_w 4051744568190335122
      // 553: lload 2
      // 554: lxor
      // 555: invokedynamic v (IJ)I bsm=org/rusherhack/client/impl/Module_11FBA7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55a: bipush 1
      // 55b: dup
      // 55c: pop2
      // 55d: if_icmplt 7c4
      // 560: iload 6
      // 562: sipush 4120
      // 565: ldc2_w 4931792042720154804
      // 568: lload 2
      // 569: lxor
      // 56a: invokedynamic v (IJ)I bsm=org/rusherhack/client/impl/Module_11FBA7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56f: bipush 1
      // 570: dup
      // 571: pop2
      // 572: aload 4
      // 574: ifnull 987
      // 577: goto 584
      // 57a: ldc2_w -4975590142205690760
      // 57d: lload 2
      // 57e: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 583: athrow
      // 584: aload 4
      // 586: ifnull 5ca
      // 589: goto 596
      // 58c: ldc2_w -4975590142205690760
      // 58f: lload 2
      // 590: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 595: athrow
      // 596: if_icmpne 5d2
      // 599: goto 5a6
      // 59c: ldc2_w -4975590142205690760
      // 59f: lload 2
      // 5a0: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a5: athrow
      // 5a6: iload 0
      // 5a7: aload 4
      // 5a9: ifnull 5cf
      // 5ac: goto 5b9
      // 5af: ldc2_w -4975590142205690760
      // 5b2: lload 2
      // 5b3: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b8: athrow
      // 5b9: bipush -1
      // 5ba: bipush 1
      // 5bb: dup
      // 5bc: pop2
      // 5bd: goto 5ca
      // 5c0: ldc2_w -4975590142205690760
      // 5c3: lload 2
      // 5c4: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c9: athrow
      // 5ca: if_icmpeq 5d2
      // 5cd: iload 9
      // 5cf: goto 7c6
      // 5d2: ldc2_w -4975789863346053535
      // 5d5: lload 2
      // 5d6: pop2
      // 5d7: pop2
      // 5d8: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 5db: ldc2_w -5006727413997771061
      // 5de: lload 2
      // 5df: invokedynamic i (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e4: ldc2_w -4972289870640283872
      // 5e7: lload 2
      // 5e8: invokedynamic i (Ljava/lang/Object;JJ)Lnet/minecraft/class_1723; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5ed: iload 6
      // 5ef: ldc2_w -4996881228617251880
      // 5f2: lload 2
      // 5f3: pop2
      // 5f4: pop2
      // 5f5: invokevirtual net/minecraft/class_1703.method_7611 (I)Lnet/minecraft/class_1735;
      // 5f8: ldc2_w -5004585100444340849
      // 5fb: lload 2
      // 5fc: invokedynamic º (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 601: dup
      // 602: astore 11
      // 604: ldc2_w -5002350224326199157
      // 607: lload 2
      // 608: invokedynamic º (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60d: ifeq 622
      // 610: aload 4
      // 612: ifnonnull 7bc
      // 615: goto 622
      // 618: ldc2_w -4975590142205690760
      // 61b: lload 2
      // 61c: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 621: athrow
      // 622: aload 5
      // 624: aload 11
      // 626: ldc2_w -5006250577666900938
      // 629: lload 2
      // 62a: invokedynamic º (Ljava/lang/Object;Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62f: dup
      // 630: fstore 12
      // 632: fload 8
      // 634: fcmpg
      // 635: aload 4
      // 637: ifnull 79f
      // 63a: ifgt 79b
      // 63d: goto 64a
      // 640: ldc2_w -4975590142205690760
      // 643: lload 2
      // 644: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 649: athrow
      // 64a: aload 11
      // 64c: ldc2_w -4974032884353407740
      // 64f: lload 2
      // 650: invokedynamic º (Ljava/lang/Object;JJ)Lnet/minecraft/class_1792; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 655: dup
      // 656: astore 14
      // 658: instanceof net/minecraft/class_1747
      // 65b: aload 4
      // 65d: ifnull 796
      // 660: ifeq 787
      // 663: goto 670
      // 666: ldc2_w -4975590142205690760
      // 669: lload 2
      // 66a: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66f: athrow
      // 670: aload 14
      // 672: checkcast net/minecraft/class_1747
      // 675: astore 13
      // 677: ldc2_w -5003474202224124182
      // 67a: lload 2
      // 67b: pop2
      // 67c: pop2
      // 67d: invokestatic org/rusherhack/client/api/utils/PlayerUtils.getFallDistance ()F
      // 680: aload 5
      // 682: ldc2_w -5004756281502128723
      // 685: lload 2
      // 686: invokedynamic i (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68b: ldc2_w -5003743877374559240
      // 68e: lload 2
      // 68f: pop2
      // 690: pop2
      // 691: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 694: checkcast java/lang/Float
      // 697: ldc2_w -5006197695241594749
      // 69a: lload 2
      // 69b: pop2
      // 69c: pop2
      // 69d: invokevirtual java/lang/Float.floatValue ()F
      // 6a0: fcmpl
      // 6a1: aload 4
      // 6a3: ifnull 796
      // 6a6: iflt 787
      // 6a9: goto 6b6
      // 6ac: ldc2_w -4975590142205690760
      // 6af: lload 2
      // 6b0: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b5: athrow
      // 6b6: aload 13
      // 6b8: ldc2_w -4998525906920064157
      // 6bb: lload 2
      // 6bc: invokedynamic º (Ljava/lang/Object;JJ)Lnet/minecraft/class_2248; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6c1: ldc2_w -5002717453473874572
      // 6c4: lload 2
      // 6c5: invokedynamic º (Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6ca: ldc2_w -4975789863346053535
      // 6cd: lload 2
      // 6ce: pop2
      // 6cf: pop2
      // 6d0: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 6d3: ldc2_w -5003879929522050281
      // 6d6: lload 2
      // 6d7: invokedynamic i (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6dc: aload 7
      // 6de: ldc2_w -4999006443047204662
      // 6e1: lload 2
      // 6e2: invokedynamic º (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_265; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e7: dup
      // 6e8: astore 14
      // 6ea: ldc2_w -4999234144780433807
      // 6ed: lload 2
      // 6ee: pop2
      // 6ef: pop2
      // 6f0: invokevirtual net/minecraft/class_265.method_1110 ()Z
      // 6f3: aload 4
      // 6f5: ifnull 7c1
      // 6f8: ifne 7bc
      // 6fb: goto 708
      // 6fe: ldc2_w -4975590142205690760
      // 701: lload 2
      // 702: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 707: athrow
      // 708: ldc2_w -4975789863346053535
      // 70b: lload 2
      // 70c: pop2
      // 70d: pop2
      // 70e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 711: ldc2_w -5003879929522050281
      // 714: lload 2
      // 715: invokedynamic i (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71a: aconst_null
      // 71b: aload 14
      // 71d: aload 7
      // 71f: ldc2_w -5000678803547215922
      // 722: lload 2
      // 723: pop2
      // 724: pop2
      // 725: invokevirtual net/minecraft/class_2382.method_10263 ()I
      // 728: i2d
      // 729: aload 7
      // 72b: ldc2_w -5004954530669309553
      // 72e: lload 2
      // 72f: pop2
      // 730: pop2
      // 731: invokevirtual net/minecraft/class_2382.method_10264 ()I
      // 734: i2d
      // 735: aload 7
      // 737: ldc2_w -5006856931241494723
      // 73a: lload 2
      // 73b: pop2
      // 73c: pop2
      // 73d: invokevirtual net/minecraft/class_2382.method_10260 ()I
      // 740: i2d
      // 741: ldc2_w -5003517419139884502
      // 744: lload 2
      // 745: pop2
      // 746: pop2
      // 747: invokevirtual net/minecraft/class_265.method_1096 (DDD)Lnet/minecraft/class_265;
      // 74a: ldc2_w -5000996900051272618
      // 74d: lload 2
      // 74e: invokedynamic º (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 753: aload 4
      // 755: ifnull 796
      // 758: goto 765
      // 75b: ldc2_w -4975590142205690760
      // 75e: lload 2
      // 75f: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 764: athrow
      // 765: ifne 787
      // 768: goto 775
      // 76b: ldc2_w -4975590142205690760
      // 76e: lload 2
      // 76f: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 774: athrow
      // 775: aload 4
      // 777: ifnonnull 7bc
      // 77a: goto 787
      // 77d: ldc2_w -4975590142205690760
      // 780: lload 2
      // 781: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 786: athrow
      // 787: iload 6
      // 789: goto 796
      // 78c: ldc2_w -4975590142205690760
      // 78f: lload 2
      // 790: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 795: athrow
      // 796: istore 0
      // 797: fload 12
      // 799: fstore 8
      // 79b: fload 12
      // 79d: fload 1
      // 79e: fcmpg
      // 79f: aload 4
      // 7a1: ifnull 7c1
      // 7a4: ifge 7bc
      // 7a7: goto 7b4
      // 7aa: ldc2_w -4975590142205690760
      // 7ad: lload 2
      // 7ae: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b3: athrow
      // 7b4: bipush 3
      // 7b5: bipush 1
      // 7b6: ishr
      // 7b7: dup
      // 7b8: dup
      // 7b9: pop2
      // 7ba: istore 9
      // 7bc: iinc 6 -1
      // 7bf: iload 6
      // 7c1: goto 54d
      // 7c4: iload 9
      // 7c6: ifne 836
      // 7c9: aload 5
      // 7cb: ldc2_w -4999598808948093485
      // 7ce: lload 2
      // 7cf: invokedynamic i (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d4: aload 4
      // 7d6: ifnull 874
      // 7d9: goto 7e6
      // 7dc: ldc2_w -4975590142205690760
      // 7df: lload 2
      // 7e0: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e5: athrow
      // 7e6: ifeq 836
      // 7e9: goto 7f6
      // 7ec: ldc2_w -4975590142205690760
      // 7ef: lload 2
      // 7f0: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f5: athrow
      // 7f6: aload 5
      // 7f8: ldc2_w -5000317145915974469
      // 7fb: lload 2
      // 7fc: pop2
      // 7fd: pop2
      // 7fe: getstatic org/rusherhack/core/notification/NotificationType.ERROR Lorg/rusherhack/core/notification/NotificationType;
      // 801: sipush 4376
      // 804: ldc2_w 3000373747829877635
      // 807: lload 2
      // 808: lxor
      // 809: pop2
      // 80a: pop
      // 80b: ldc_w "<enc:25ebe548>"
      // 80e: ldc2_w -4998770596904887803
      // 811: lload 2
      // 812: pop2
      // 813: pop2
      // 814: checkcast java/lang/String
      // 817: invokestatic org/rusherhack/client/impl/render/ę.ӭ (Ljava/lang/String;)Ljava/lang/String;
      // 81a: ldc2_w -5007907947475559611
      // 81d: lload 2
      // 81e: pop2
      // 81f: pop2
      // 820: checkcast java/lang/String
      // 823: checkcast org/rusherhack/core/notification/NotificationType
      // 826: invokevirtual org/rusherhack/client/api/feature/module/Module.sendNotification (Lorg/rusherhack/core/notification/NotificationType;Ljava/lang/String;)V
      // 829: goto 836
      // 82c: ldc2_w -4975590142205690760
      // 82f: lload 2
      // 830: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 835: athrow
      // 836: aload 5
      // 838: bipush 5
      // 839: bipush 3
      // 83a: ishr
      // 83b: bipush 1
      // 83c: dup
      // 83d: pop2
      // 83e: ldc2_w -4999598808948093485
      // 841: lload 2
      // 842: invokedynamic è (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 847: aload 4
      // 849: ifnull 8e1
      // 84c: ldc2_w -4975789863346053535
      // 84f: lload 2
      // 850: pop2
      // 851: pop2
      // 852: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 855: ldc2_w -5006727413997771061
      // 858: lload 2
      // 859: invokedynamic i (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 85e: ldc2_w -5003689322734182584
      // 861: lload 2
      // 862: invokedynamic º (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 867: goto 874
      // 86a: ldc2_w -4975590142205690760
      // 86d: lload 2
      // 86e: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 873: athrow
      // 874: ifne 8c3
      // 877: ldc2_w -5003474202224124182
      // 87a: lload 2
      // 87b: pop2
      // 87c: pop2
      // 87d: invokestatic org/rusherhack/client/api/utils/PlayerUtils.getFallDistance ()F
      // 880: aload 5
      // 882: ldc2_w -5004756281502128723
      // 885: lload 2
      // 886: invokedynamic i (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 88b: ldc2_w -5003743877374559240
      // 88e: lload 2
      // 88f: pop2
      // 890: pop2
      // 891: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 894: checkcast java/lang/Float
      // 897: ldc2_w -5006197695241594749
      // 89a: lload 2
      // 89b: pop2
      // 89c: pop2
      // 89d: invokevirtual java/lang/Float.floatValue ()F
      // 8a0: fcmpg
      // 8a1: aload 4
      // 8a3: ifnull 8e6
      // 8a6: goto 8b3
      // 8a9: ldc2_w -4975590142205690760
      // 8ac: lload 2
      // 8ad: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8b2: athrow
      // 8b3: ifge 8e2
      // 8b6: goto 8c3
      // 8b9: ldc2_w -4975590142205690760
      // 8bc: lload 2
      // 8bd: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8c2: athrow
      // 8c3: aload 5
      // 8c5: bipush 5
      // 8c6: bipush 3
      // 8c7: ishr
      // 8c8: bipush 1
      // 8c9: dup
      // 8ca: pop2
      // 8cb: ldc2_w -4996897971289127025
      // 8ce: lload 2
      // 8cf: invokedynamic è (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8d4: goto 8e1
      // 8d7: ldc2_w -4975590142205690760
      // 8da: lload 2
      // 8db: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8e0: athrow
      // 8e1: return
      // 8e2: fload 10
      // 8e4: fload 1
      // 8e5: fcmpg
      // 8e6: aload 4
      // 8e8: ifnull 94d
      // 8eb: ifge 917
      // 8ee: goto 8fb
      // 8f1: ldc2_w -4975590142205690760
      // 8f4: lload 2
      // 8f5: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8fa: athrow
      // 8fb: aload 5
      // 8fd: bipush 3
      // 8fe: bipush 1
      // 8ff: ishr
      // 900: dup
      // 901: dup
      // 902: pop2
      // 903: ldc2_w -4996897971289127025
      // 906: lload 2
      // 907: invokedynamic è (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 90c: return
      // 90d: ldc2_w -4975590142205690760
      // 910: lload 2
      // 911: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 916: athrow
      // 917: aload 5
      // 919: aload 4
      // 91b: ifnull 96b
      // 91e: ldc2_w -5004546930071711309
      // 921: lload 2
      // 922: invokedynamic i (Ljava/lang/Object;JJ)Lorg/rusherhack/core/utils/Timer; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 927: sipush 14285
      // 92a: ldc2_w 5638302938835546982
      // 92d: lload 2
      // 92e: lxor
      // 92f: invokedynamic v (IJ)I bsm=org/rusherhack/client/impl/Module_11FBA7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 934: bipush 1
      // 935: dup
      // 936: pop2
      // 937: ldc2_w -5000370588450211928
      // 93a: lload 2
      // 93b: pop2
      // 93c: pop2
      // 93d: invokevirtual org/rusherhack/core/utils/Timer.ticksPassed (I)Z
      // 940: goto 94d
      // 943: ldc2_w -4975590142205690760
      // 946: lload 2
      // 947: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 94c: athrow
      // 94d: ifeq 969
      // 950: aload 5
      // 952: aconst_null
      // 953: ldc2_w -4972469156169397965
      // 956: lload 2
      // 957: invokedynamic è (Ljava/lang/Object;Lnet/minecraft/class_2338;JJ)V bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 95c: goto 969
      // 95f: ldc2_w -4975590142205690760
      // 962: lload 2
      // 963: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 968: athrow
      // 969: aload 5
      // 96b: ldc2_w -4972469156169397965
      // 96e: lload 2
      // 96f: invokedynamic i (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 974: ifnull 982
      // 977: return
      // 978: ldc2_w -4975590142205690760
      // 97b: lload 2
      // 97c: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 981: athrow
      // 982: iload 0
      // 983: bipush -1
      // 984: bipush 1
      // 985: dup
      // 986: pop2
      // 987: if_icmpne 98b
      // 98a: return
      // 98b: ldc2_w -4975789863346053535
      // 98e: lload 2
      // 98f: pop2
      // 990: pop2
      // 991: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 994: ldc2_w -5006727413997771061
      // 997: lload 2
      // 998: invokedynamic i (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 99d: ldc2_w -4972289870640283872
      // 9a0: lload 2
      // 9a1: invokedynamic i (Ljava/lang/Object;JJ)Lnet/minecraft/class_1723; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9a6: iload 0
      // 9a7: ldc2_w -4996881228617251880
      // 9aa: lload 2
      // 9ab: pop2
      // 9ac: pop2
      // 9ad: invokevirtual net/minecraft/class_1703.method_7611 (I)Lnet/minecraft/class_1735;
      // 9b0: ldc2_w -5004585100444340849
      // 9b3: lload 2
      // 9b4: invokedynamic º (Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9b9: ldc2_w -4974032884353407740
      // 9bc: lload 2
      // 9bd: invokedynamic º (Ljava/lang/Object;JJ)Lnet/minecraft/class_1792; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9c2: dup
      // 9c3: astore 6
      // 9c5: aload 4
      // 9c7: ifnull 9ec
      // 9ca: instanceof net/minecraft/class_1747
      // 9cd: ifeq a35
      // 9d0: goto 9dd
      // 9d3: ldc2_w -4975590142205690760
      // 9d6: lload 2
      // 9d7: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9dc: athrow
      // 9dd: aload 6
      // 9df: goto 9ec
      // 9e2: ldc2_w -4975590142205690760
      // 9e5: lload 2
      // 9e6: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9eb: athrow
      // 9ec: checkcast net/minecraft/class_1747
      // 9ef: dup
      // 9f0: astore 11
      // 9f2: ldc2_w -4998525906920064157
      // 9f5: lload 2
      // 9f6: invokedynamic º (Ljava/lang/Object;JJ)Lnet/minecraft/class_2248; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9fb: ldc2_w -4997769842664798729
      // 9fe: lload 2
      // 9ff: invokedynamic P (JJ)Lnet/minecraft/class_2248; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a04: if_acmpne a35
      // a07: ldc2_w -4975789863346053535
      // a0a: lload 2
      // a0b: pop2
      // a0c: pop2
      // a0d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // a10: ldc2_w -5006727413997771061
      // a13: lload 2
      // a14: invokedynamic i (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a19: bipush 3
      // a1a: bipush 3
      // a1b: ixor
      // a1c: bipush 1
      // a1d: dup
      // a1e: pop2
      // a1f: ldc2_w -5002847360135740849
      // a22: lload 2
      // a23: invokedynamic º (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a28: goto a35
      // a2b: ldc2_w -4975590142205690760
      // a2e: lload 2
      // a2f: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a34: athrow
      // a35: ldc2_w -5007837919391894025
      // a38: lload 2
      // a39: pop2
      // a3a: pop2
      // a3b: invokestatic org/rusherhack/client/api/utils/PlayerUtils.getBlockReach ()D
      // a3e: ldc2_w 3.0
      // a41: dadd
      // a42: dstore 11
      // a44: aload 5
      // a46: dup
      // a47: aload 7
      // a49: ldc2_w -4997031459149134641
      // a4c: lload 2
      // a4d: pop2
      // a4e: pop2
      // a4f: invokestatic net/minecraft/class_259.method_1073 ()Lnet/minecraft/class_265;
      // a52: bipush 1
      // a53: dup
      // a54: pop2
      // a55: bipush 3
      // a56: bipush 1
      // a57: ishr
      // a58: dup
      // a59: dup_x1
      // a5a: dup
      // a5b: pop2
      // a5c: dload 11
      // a5e: ldc2_w -5003060324580973378
      // a61: lload 2
      // a62: invokedynamic z (Ljava/lang/Object;Ljava/lang/Object;ZZDJJ)Lnet/minecraft/class_3965; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a67: ldc2_w -4998982750366398555
      // a6a: lload 2
      // a6b: invokedynamic è (Ljava/lang/Object;Lnet/minecraft/class_3965;JJ)V bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a70: aload 4
      // a72: ifnull a9b
      // a75: ldc2_w -4998982750366398555
      // a78: lload 2
      // a79: invokedynamic i (Ljava/lang/Object;JJ)Lnet/minecraft/class_3965; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a7e: ifnonnull a99
      // a81: goto a8e
      // a84: ldc2_w -4975590142205690760
      // a87: lload 2
      // a88: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a8d: athrow
      // a8e: return
      // a8f: ldc2_w -4975590142205690760
      // a92: lload 2
      // a93: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a98: athrow
      // a99: aload 5
      // a9b: bipush 4
      // a9c: bipush 5
      // a9d: ixor
      // a9e: dup
      // a9f: dup
      // aa0: pop2
      // aa1: ldc2_w -4996897971289127025
      // aa4: lload 2
      // aa5: invokedynamic è (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // aaa: ldc2_w -5003165209109316840
      // aad: lload 2
      // aae: pop2
      // aaf: pop2
      // ab0: invokestatic org/rusherhack/client/api/RusherHackAPI.getRotationManager ()Lorg/rusherhack/client/api/system/IRotationManager;
      // ab3: checkcast org/rusherhack/client/impl/C_89894F
      // ab6: dup
      // ab7: astore 13
      // ab9: aload 5
      // abb: dup_x1
      // abc: ldc2_w -4998982750366398555
      // abf: lload 2
      // ac0: invokedynamic i (Ljava/lang/Object;JJ)Lnet/minecraft/class_3965; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ac5: ldc_w 180.0
      // ac8: ldc2_w -5005903164843784179
      // acb: lload 2
      // acc: invokedynamic º (Ljava/lang/Object;Ljava/lang/Object;FJJ)V bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ad1: ldc2_w -4998982750366398555
      // ad4: lload 2
      // ad5: invokedynamic i (Ljava/lang/Object;JJ)Lnet/minecraft/class_3965; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ada: ldc2_w -4973170458261561135
      // add: lload 2
      // ade: pop2
      // adf: pop2
      // ae0: invokevirtual net/minecraft/class_239.method_17784 ()Lnet/minecraft/class_243;
      // ae3: ldc2_w -5004085173532842565
      // ae6: lload 2
      // ae7: pop2
      // ae8: pop2
      // ae9: checkcast net/minecraft/class_243
      // aec: invokestatic org/rusherhack/client/B.Ο (Lnet/minecraft/class_243;)F
      // aef: f2d
      // af0: ldc2_w -5007837919391894025
      // af3: lload 2
      // af4: pop2
      // af5: pop2
      // af6: invokestatic org/rusherhack/client/api/utils/PlayerUtils.getBlockReach ()D
      // af9: dcmpl
      // afa: aload 4
      // afc: ifnull b15
      // aff: ifle b10
      // b02: goto b0f
      // b05: ldc2_w -4975590142205690760
      // b08: lload 2
      // b09: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b0e: athrow
      // b0f: return
      // b10: aload 6
      // b12: instanceof net/minecraft/class_1755
      // b15: aload 13
      // b17: swap
      // b18: ifeq b5b
      // b1b: aload 5
      // b1d: ldc2_w -4998982750366398555
      // b20: lload 2
      // b21: invokedynamic i (Ljava/lang/Object;JJ)Lnet/minecraft/class_3965; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b26: ldc2_w -4975361635335870506
      // b29: lload 2
      // b2a: pop2
      // b2b: pop2
      // b2c: invokevirtual net/minecraft/class_3965.method_17777 ()Lnet/minecraft/class_2338;
      // b2f: aload 13
      // b31: dup
      // b32: ldc2_w -5002138193615696917
      // b35: lload 2
      // b36: pop2
      // b37: pop2
      // b38: getfield org/rusherhack/client/impl/Ŕ.ȁ F
      // b3b: swap
      // b3c: ldc2_w -4997465055843916337
      // b3f: lload 2
      // b40: pop2
      // b41: pop2
      // b42: getfield org/rusherhack/client/impl/Ŕ.ѳ F
      // b45: ldc2_w -4972629749524462467
      // b48: lload 2
      // b49: invokedynamic º (Ljava/lang/Object;Ljava/lang/Object;FFJJ)Lnet/minecraft/class_3965; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b4e: goto b78
      // b51: ldc2_w -4975590142205690760
      // b54: lload 2
      // b55: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b5a: athrow
      // b5b: aload 5
      // b5d: ldc2_w -4998982750366398555
      // b60: lload 2
      // b61: invokedynamic i (Ljava/lang/Object;JJ)Lnet/minecraft/class_3965; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b66: ldc2_w -4975361635335870506
      // b69: lload 2
      // b6a: pop2
      // b6b: pop2
      // b6c: invokevirtual net/minecraft/class_3965.method_17777 ()Lnet/minecraft/class_2338;
      // b6f: ldc2_w -5005768914345420755
      // b72: lload 2
      // b73: invokedynamic º (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_3965; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b78: astore 14
      // b7a: aload 14
      // b7c: ldc2_w -4998802400978576613
      // b7f: lload 2
      // b80: pop2
      // b81: pop2
      // b82: invokevirtual net/minecraft/class_3965.method_17783 ()Lnet/minecraft/class_239$class_240;
      // b85: ldc2_w -4973508531438473330
      // b88: lload 2
      // b89: pop2
      // b8a: pop2
      // b8b: getstatic net/minecraft/class_239$class_240.field_1333 Lnet/minecraft/class_239$class_240;
      // b8e: if_acmpne b9c
      // b91: return
      // b92: ldc2_w -4975590142205690760
      // b95: lload 2
      // b96: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b9b: athrow
      // b9c: iload 0
      // b9d: sipush 3827
      // ba0: ldc2_w 2494892959100783198
      // ba3: lload 2
      // ba4: lxor
      // ba5: invokedynamic v (IJ)I bsm=org/rusherhack/client/impl/Module_11FBA7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // baa: bipush 1
      // bab: dup
      // bac: pop2
      // bad: if_icmpge bc6
      // bb0: ldc2_w -5001111016935673363
      // bb3: lload 2
      // bb4: pop2
      // bb5: pop2
      // bb6: getstatic net/minecraft/class_1268.field_5808 Lnet/minecraft/class_1268;
      // bb9: goto bcf
      // bbc: ldc2_w -4975590142205690760
      // bbf: lload 2
      // bc0: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bc5: athrow
      // bc6: ldc2_w -5007435813974716254
      // bc9: lload 2
      // bca: pop2
      // bcb: pop2
      // bcc: getstatic net/minecraft/class_1268.field_5810 Lnet/minecraft/class_1268;
      // bcf: astore 1
      // bd0: aload 1
      // bd1: ldc2_w -5001111016935673363
      // bd4: lload 2
      // bd5: pop2
      // bd6: pop2
      // bd7: getstatic net/minecraft/class_1268.field_5808 Lnet/minecraft/class_1268;
      // bda: if_acmpne ce3
      // bdd: aload 5
      // bdf: ldc2_w -4973382537500930252
      // be2: lload 2
      // be3: invokedynamic i (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // be8: bipush -1
      // be9: bipush 1
      // bea: dup
      // beb: pop2
      // bec: aload 4
      // bee: ifnull c85
      // bf1: goto bfe
      // bf4: ldc2_w -4975590142205690760
      // bf7: lload 2
      // bf8: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bfd: athrow
      // bfe: if_icmpne c74
      // c01: goto c0e
      // c04: ldc2_w -4975590142205690760
      // c07: lload 2
      // c08: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c0d: athrow
      // c0e: aload 5
      // c10: iload 0
      // c11: sipush 18914
      // c14: ldc2_w 2499599528617151819
      // c17: lload 2
      // c18: lxor
      // c19: invokedynamic v (IJ)I bsm=org/rusherhack/client/impl/Module_11FBA7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c1e: bipush 1
      // c1f: dup
      // c20: pop2
      // c21: aload 4
      // c23: ifnull c6a
      // c26: goto c33
      // c29: ldc2_w -4975590142205690760
      // c2c: lload 2
      // c2d: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c32: athrow
      // c33: if_icmpge c51
      // c36: goto c43
      // c39: ldc2_w -4975590142205690760
      // c3c: lload 2
      // c3d: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c42: athrow
      // c43: iload 0
      // c44: goto c6b
      // c47: ldc2_w -4975590142205690760
      // c4a: lload 2
      // c4b: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c50: athrow
      // c51: ldc2_w -5001565596923243818
      // c54: lload 2
      // c55: pop2
      // c56: pop2
      // c57: invokestatic org/rusherhack/client/api/utils/InventoryUtils.getSelectedHotbarSlot ()I
      // c5a: sipush 18914
      // c5d: ldc2_w 2499599528617151819
      // c60: lload 2
      // c61: lxor
      // c62: invokedynamic v (IJ)I bsm=org/rusherhack/client/impl/Module_11FBA7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c67: bipush 1
      // c68: dup
      // c69: pop2
      // c6a: iadd
      // c6b: ldc2_w -4973382537500930252
      // c6e: lload 2
      // c6f: invokedynamic è (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c74: iload 0
      // c75: sipush 18914
      // c78: ldc2_w 2499599528617151819
      // c7b: lload 2
      // c7c: lxor
      // c7d: invokedynamic v (IJ)I bsm=org/rusherhack/client/impl/Module_11FBA7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c82: bipush 1
      // c83: dup
      // c84: pop2
      // c85: aload 4
      // c87: ifnull cd9
      // c8a: if_icmpge cc8
      // c8d: goto c9a
      // c90: ldc2_w -4975590142205690760
      // c93: lload 2
      // c94: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c99: athrow
      // c9a: iload 0
      // c9b: ldc2_w -5001565596923243818
      // c9e: lload 2
      // c9f: pop2
      // ca0: pop2
      // ca1: invokestatic org/rusherhack/client/api/utils/InventoryUtils.getSelectedHotbarSlot ()I
      // ca4: ldc2_w -5001762252130645595
      // ca7: lload 2
      // ca8: invokedynamic z (IIJJ)V bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cad: ldc2_w -5001565596923243818
      // cb0: lload 2
      // cb1: pop2
      // cb2: pop2
      // cb3: invokestatic org/rusherhack/client/api/utils/InventoryUtils.getSelectedHotbarSlot ()I
      // cb6: sipush 18914
      // cb9: ldc2_w 2499599528617151819
      // cbc: lload 2
      // cbd: lxor
      // cbe: invokedynamic v (IJ)I bsm=org/rusherhack/client/impl/Module_11FBA7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cc3: bipush 1
      // cc4: dup
      // cc5: pop2
      // cc6: iadd
      // cc7: istore 0
      // cc8: iload 0
      // cc9: sipush 18914
      // ccc: ldc2_w 2499599528617151819
      // ccf: lload 2
      // cd0: lxor
      // cd1: invokedynamic v (IJ)I bsm=org/rusherhack/client/impl/Module_11FBA7.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cd6: bipush 1
      // cd7: dup
      // cd8: pop2
      // cd9: isub
      // cda: ldc2_w -4997166664783528998
      // cdd: lload 2
      // cde: pop2
      // cdf: pop2
      // ce0: invokestatic org/rusherhack/client/api/utils/InventoryUtils.setHotbarSlot (I)V
      // ce3: aload 6
      // ce5: instanceof net/minecraft/class_1755
      // ce8: ifne d0d
      // ceb: aload 5
      // ced: aload 14
      // cef: aload 1
      // cf0: bipush 4
      // cf1: bipush 5
      // cf2: ixor
      // cf3: dup
      // cf4: dup
      // cf5: pop2
      // cf6: ldc2_w -5000743732839838525
      // cf9: lload 2
      // cfa: invokedynamic z (Ljava/lang/Object;Ljava/lang/Object;ZJJ)Z bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cff: pop
      // d00: goto d1a
      // d03: ldc2_w -4975590142205690760
      // d06: lload 2
      // d07: invokedynamic z (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d0c: athrow
      // d0d: aload 5
      // d0f: dup
      // d10: iload 0
      // d11: ldc2_w -4974011162475926921
      // d14: lload 2
      // d15: invokedynamic è (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d1a: bipush 1
      // d1b: dup
      // d1c: dup
      // d1d: pop2
      // d1e: ldc2_w -4996897971289127025
      // d21: lload 2
      // d22: invokedynamic è (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d27: aload 5
      // d29: dup
      // d2a: aload 7
      // d2c: ldc2_w -4972469156169397965
      // d2f: lload 2
      // d30: invokedynamic è (Ljava/lang/Object;Lnet/minecraft/class_2338;JJ)V bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d35: ldc2_w -5004546930071711309
      // d38: lload 2
      // d39: invokedynamic i (Ljava/lang/Object;JJ)Lorg/rusherhack/core/utils/Timer; bsm=org/rusherhack/client/impl/Module_11FBA7.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d3e: ldc2_w -5003293152198750230
      // d41: lload 2
      // d42: pop2
      // d43: pop2
      // d44: invokevirtual org/rusherhack/core/utils/Timer.reset ()V
      // d47: return
   }

   private float ԛ(class_1799 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_11FBA7.a J
      // 003: ldc2_w 39397159680081
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 2626776781682497464
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 011: astore 4
      // 013: aload 0
      // 014: astore 5
      // 016: aload 1
      // 017: ldc2_w 2596203684166204411
      // 01a: lload 2
      // 01b: pop2
      // 01c: pop2
      // 01d: invokevirtual net/minecraft/class_1799.method_7909 ()Lnet/minecraft/class_1792;
      // 020: dup
      // 021: astore 1
      // 022: instanceof net/minecraft/class_1755
      // 025: aload 4
      // 027: ifnull 115
      // 02a: ifeq 0fc
      // 02d: goto 03d
      // 030: ldc2_w 2597478777117041287
      // 033: lload 2
      // 034: pop2
      // 035: pop2
      // 036: checkcast net/minecraft/class_151
      // 039: invokestatic org/rusherhack/client/impl/Module_11FBA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 03c: athrow
      // 03d: aload 1
      // 03e: checkcast net/minecraft/class_1755
      // 041: checkcast org/rusherhack/client/api/accessors/world/IMixinBucketItem
      // 044: ldc2_w 2628591201822467037
      // 047: lload 2
      // 048: pop2
      // 049: pop2
      // 04a: invokeinterface org/rusherhack/client/api/accessors/world/IMixinBucketItem.getContent ()Lnet/minecraft/class_3611; 1
      // 04f: dup
      // 050: astore 0
      // 051: ldc2_w 2595583344136576194
      // 054: lload 2
      // 055: pop2
      // 056: pop2
      // 057: getstatic net/minecraft/class_3612.field_15910 Lnet/minecraft/class_3609;
      // 05a: aload 4
      // 05c: ifnull 0b0
      // 05f: if_acmpne 0a6
      // 062: goto 072
      // 065: ldc2_w 2597478777117041287
      // 068: lload 2
      // 069: pop2
      // 06a: pop2
      // 06b: checkcast net/minecraft/class_151
      // 06e: invokestatic org/rusherhack/client/impl/Module_11FBA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 071: athrow
      // 072: ldc2_w 2596098241552178991
      // 075: lload 2
      // 076: pop2
      // 077: pop2
      // 078: getstatic org/rusherhack/client/api/utils/objects/Dimension.NETHER Lorg/rusherhack/client/api/utils/objects/Dimension;
      // 07b: ldc2_w 2627487637351158033
      // 07e: lload 2
      // 07f: pop2
      // 080: pop2
      // 081: invokevirtual org/rusherhack/client/api/utils/objects/Dimension.isLoaded ()Z
      // 084: ifne 0a6
      // 087: goto 097
      // 08a: ldc2_w 2597478777117041287
      // 08d: lload 2
      // 08e: pop2
      // 08f: pop2
      // 090: checkcast net/minecraft/class_151
      // 093: invokestatic org/rusherhack/client/impl/Module_11FBA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 096: athrow
      // 097: fconst_0
      // 098: freturn
      // 099: ldc2_w 2597478777117041287
      // 09c: lload 2
      // 09d: pop2
      // 09e: pop2
      // 09f: checkcast net/minecraft/class_151
      // 0a2: invokestatic org/rusherhack/client/impl/Module_11FBA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0a5: athrow
      // 0a6: aload 0
      // 0a7: ldc2_w 2623444914014346916
      // 0aa: lload 2
      // 0ab: pop2
      // 0ac: pop2
      // 0ad: getstatic net/minecraft/class_3612.field_15908 Lnet/minecraft/class_3609;
      // 0b0: if_acmpne 202
      // 0b3: ldc2_w 2597819920805609630
      // 0b6: lload 2
      // 0b7: pop2
      // 0b8: pop2
      // 0b9: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0bc: ldc2_w 2628899311114156084
      // 0bf: lload 2
      // 0c0: pop2
      // 0c1: pop2
      // 0c2: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0c5: ldc2_w 2594955025353069923
      // 0c8: lload 2
      // 0c9: pop2
      // 0ca: pop2
      // 0cb: getstatic net/minecraft/class_1294.field_5918 Lnet/minecraft/class_6880;
      // 0ce: ldc2_w 2621611461796564053
      // 0d1: lload 2
      // 0d2: pop2
      // 0d3: pop2
      // 0d4: checkcast net/minecraft/class_6880
      // 0d7: invokevirtual net/minecraft/class_1309.method_6059 (Lnet/minecraft/class_6880;)Z
      // 0da: ifeq 202
      // 0dd: goto 0ed
      // 0e0: ldc2_w 2597478777117041287
      // 0e3: lload 2
      // 0e4: pop2
      // 0e5: pop2
      // 0e6: checkcast net/minecraft/class_151
      // 0e9: invokestatic org/rusherhack/client/impl/Module_11FBA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ec: athrow
      // 0ed: fconst_0
      // 0ee: freturn
      // 0ef: ldc2_w 2597478777117041287
      // 0f2: lload 2
      // 0f3: pop2
      // 0f4: pop2
      // 0f5: checkcast net/minecraft/class_151
      // 0f8: invokestatic org/rusherhack/client/impl/Module_11FBA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0fb: athrow
      // 0fc: aload 1
      // 0fd: aload 4
      // 0ff: ifnull 119
      // 102: instanceof net/minecraft/class_1747
      // 105: goto 115
      // 108: ldc2_w 2597478777117041287
      // 10b: lload 2
      // 10c: pop2
      // 10d: pop2
      // 10e: checkcast net/minecraft/class_151
      // 111: invokestatic org/rusherhack/client/impl/Module_11FBA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 114: athrow
      // 115: ifeq 202
      // 118: aload 1
      // 119: checkcast net/minecraft/class_1747
      // 11c: ldc2_w 2620696018940372380
      // 11f: lload 2
      // 120: pop2
      // 121: pop2
      // 122: invokevirtual net/minecraft/class_1747.method_7711 ()Lnet/minecraft/class_2248;
      // 125: dup
      // 126: astore 0
      // 127: aload 4
      // 129: ifnull 18d
      // 12c: ldc2_w 2625027886398268299
      // 12f: lload 2
      // 130: pop2
      // 131: pop2
      // 132: invokevirtual net/minecraft/class_2248.method_9564 ()Lnet/minecraft/class_2680;
      // 135: ldc2_w 2597819920805609630
      // 138: lload 2
      // 139: pop2
      // 13a: pop2
      // 13b: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 13e: ldc2_w 2626051272618817000
      // 141: lload 2
      // 142: pop2
      // 143: pop2
      // 144: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 147: ldc2_w 2622696575519583190
      // 14a: lload 2
      // 14b: pop2
      // 14c: pop2
      // 14d: getstatic net/minecraft/class_2338.field_10980 Lnet/minecraft/class_2338;
      // 150: ldc2_w 2621315087587202613
      // 153: lload 2
      // 154: pop2
      // 155: pop2
      // 156: checkcast net/minecraft/class_2338
      // 159: checkcast net/minecraft/class_1922
      // 15c: invokevirtual net/minecraft/class_4970$class_4971.method_26220 (Lnet/minecraft/class_1922;Lnet/minecraft/class_2338;)Lnet/minecraft/class_265;
      // 15f: ldc2_w 2621122502714349710
      // 162: lload 2
      // 163: pop2
      // 164: pop2
      // 165: invokevirtual net/minecraft/class_265.method_1110 ()Z
      // 168: ifeq 18c
      // 16b: goto 17b
      // 16e: ldc2_w 2597478777117041287
      // 171: lload 2
      // 172: pop2
      // 173: pop2
      // 174: checkcast net/minecraft/class_151
      // 177: invokestatic org/rusherhack/client/impl/Module_11FBA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 17a: athrow
      // 17b: ldc_w 999.0
      // 17e: freturn
      // 17f: ldc2_w 2597478777117041287
      // 182: lload 2
      // 183: pop2
      // 184: pop2
      // 185: checkcast net/minecraft/class_151
      // 188: invokestatic org/rusherhack/client/impl/Module_11FBA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 18b: athrow
      // 18c: aload 0
      // 18d: ldc2_w 2619798390997228296
      // 190: lload 2
      // 191: pop2
      // 192: pop2
      // 193: getstatic net/minecraft/class_2246.field_10030 Lnet/minecraft/class_2248;
      // 196: if_acmpne 1aa
      // 199: ldc_w 0.1
      // 19c: freturn
      // 19d: ldc2_w 2597478777117041287
      // 1a0: lload 2
      // 1a1: pop2
      // 1a2: pop2
      // 1a3: checkcast net/minecraft/class_151
      // 1a6: invokestatic org/rusherhack/client/impl/Module_11FBA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1a9: athrow
      // 1aa: aload 5
      // 1ac: aload 0
      // 1ad: ldc2_w 2625027886398268299
      // 1b0: lload 2
      // 1b1: pop2
      // 1b2: pop2
      // 1b3: invokevirtual net/minecraft/class_2248.method_9564 ()Lnet/minecraft/class_2680;
      // 1b6: ldc2_w 2595972693342416551
      // 1b9: lload 2
      // 1ba: pop2
      // 1bb: pop2
      // 1bc: checkcast net/minecraft/class_2680
      // 1bf: invokevirtual org/rusherhack/client/impl/Module_11FBA7.ɱ (Lnet/minecraft/class_2680;)F
      // 1c2: ldc2_w 2597819920805609630
      // 1c5: lload 2
      // 1c6: pop2
      // 1c7: pop2
      // 1c8: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1cb: ldc2_w 2628899311114156084
      // 1ce: lload 2
      // 1cf: pop2
      // 1d0: pop2
      // 1d1: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 1d4: ldc2_w 2627698231348714241
      // 1d7: lload 2
      // 1d8: pop2
      // 1d9: pop2
      // 1da: getstatic net/minecraft/class_1294.field_5913 Lnet/minecraft/class_6880;
      // 1dd: ldc2_w 2621611461796564053
      // 1e0: lload 2
      // 1e1: pop2
      // 1e2: pop2
      // 1e3: checkcast net/minecraft/class_6880
      // 1e6: invokevirtual net/minecraft/class_1309.method_6059 (Lnet/minecraft/class_6880;)Z
      // 1e9: ifeq 1ff
      // 1ec: ldc_w 0.1
      // 1ef: goto 200
      // 1f2: ldc2_w 2597478777117041287
      // 1f5: lload 2
      // 1f6: pop2
      // 1f7: pop2
      // 1f8: checkcast net/minecraft/class_151
      // 1fb: invokestatic org/rusherhack/client/impl/Module_11FBA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1fe: athrow
      // 1ff: fconst_0
      // 200: fadd
      // 201: freturn
      // 202: ldc_w 999.0
      // 205: freturn
   }

   private boolean մ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_11FBA7.a J
      // 03: ldc2_w 19922467041277
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 3735769264985653268
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 11: astore 3
      // 12: aload 0
      // 13: astore 4
      // 15: ldc2_w 3720394121964836658
      // 18: lload 1
      // 19: pop2
      // 1a: pop2
      // 1b: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1e: ldc2_w 3735604176724258712
      // 21: lload 1
      // 22: pop2
      // 23: pop2
      // 24: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 27: ldc2_w 3734250514250777086
      // 2a: lload 1
      // 2b: pop2
      // 2c: pop2
      // 2d: invokevirtual net/minecraft/class_1297.method_31478 ()I
      // 30: bipush 2
      // 31: bipush 3
      // 32: ixor
      // 33: dup
      // 34: dup
      // 35: pop2
      // 36: isub
      // 37: dup
      // 38: istore 0
      // 39: ldc2_w 3722528465321170148
      // 3c: lload 1
      // 3d: pop2
      // 3e: pop2
      // 3f: invokestatic org/rusherhack/client/api/utils/WorldUtils.getMinY ()I
      // 42: if_icmple f4
      // 45: new net/minecraft/class_2338
      // 48: dup
      // 49: ldc2_w 3720394121964836658
      // 4c: lload 1
      // 4d: pop2
      // 4e: pop2
      // 4f: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 52: ldc2_w 3735604176724258712
      // 55: lload 1
      // 56: pop2
      // 57: pop2
      // 58: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 5b: ldc2_w 3744430991227771119
      // 5e: lload 1
      // 5f: pop2
      // 60: pop2
      // 61: invokevirtual net/minecraft/class_1297.method_31477 ()I
      // 64: iload 0
      // 65: ldc2_w 3720394121964836658
      // 68: lload 1
      // 69: pop2
      // 6a: pop2
      // 6b: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 6e: ldc2_w 3735604176724258712
      // 71: lload 1
      // 72: pop2
      // 73: pop2
      // 74: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 77: ldc2_w 3737437568134729205
      // 7a: lload 1
      // 7b: pop2
      // 7c: pop2
      // 7d: invokevirtual net/minecraft/class_1297.method_31479 ()I
      // 80: invokespecial net/minecraft/class_2338.<init> (III)V
      // 83: astore 5
      // 85: ldc2_w 3720394121964836658
      // 88: lload 1
      // 89: pop2
      // 8a: pop2
      // 8b: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 8e: ldc2_w 3737330673469301316
      // 91: lload 1
      // 92: pop2
      // 93: pop2
      // 94: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 97: aload 5
      // 99: ldc2_w 3730116219419163475
      // 9c: lload 1
      // 9d: pop2
      // 9e: pop2
      // 9f: checkcast net/minecraft/class_2338
      // a2: invokevirtual net/minecraft/class_1937.method_8320 (Lnet/minecraft/class_2338;)Lnet/minecraft/class_2680;
      // a5: ldc2_w 3730940438145417996
      // a8: lload 1
      // a9: pop2
      // aa: pop2
      // ab: invokevirtual net/minecraft/class_4970$class_4971.method_26215 ()Z
      // ae: aload 3
      // af: ifnull f8
      // b2: aload 3
      // b3: ifnull f1
      // b6: goto c6
      // b9: ldc2_w 3720018259971044651
      // bc: lload 1
      // bd: pop2
      // be: pop2
      // bf: checkcast net/minecraft/class_151
      // c2: invokestatic org/rusherhack/client/impl/Module_11FBA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // c5: athrow
      // c6: ifne ed
      // c9: goto d9
      // cc: ldc2_w 3720018259971044651
      // cf: lload 1
      // d0: pop2
      // d1: pop2
      // d2: checkcast net/minecraft/class_151
      // d5: invokestatic org/rusherhack/client/impl/Module_11FBA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // d8: athrow
      // d9: bipush 2
      // da: bipush 3
      // db: ixor
      // dc: dup
      // dd: dup
      // de: pop2
      // df: ireturn
      // e0: ldc2_w 3720018259971044651
      // e3: lload 1
      // e4: pop2
      // e5: pop2
      // e6: checkcast net/minecraft/class_151
      // e9: invokestatic org/rusherhack/client/impl/Module_11FBA7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // ec: athrow
      // ed: iinc 0 -1
      // f0: iload 0
      // f1: goto 39
      // f4: bipush 0
      // f5: bipush 1
      // f6: dup
      // f7: pop2
      // f8: ireturn
   }

   static {
      b();
      long var11 = a ^ 102081511347641L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)((int)(var11 << var14 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[5];
      int var18 = 0;
      String var17 = "\u0084\u0018\u0089\u0098\u0018IÊG\u0088Ã;\u0002;m@ø\u0018èá·fÈ³g\u009f~Q\u0002P\u008a¾ç\u0087\u0004°K+@\u0086:kÕô\u000ee{\u0095\u0094¢ó\\FÖ\u009amóê(ÙþºMÑ3U\u0016\u0012Û\u0080¾\u008fõÊú§z½|\u009b#ìF2Oø¦\u001dæöGT±K=¥Ø ¨ø\u009b\u0015\rÕo;\u0091°ãq$\u0089õì\u000f\u009dcàð\u0093´÷\u008eµ?q\u000e*\u0081B@ò\u007fWb\u0099N\u008aô7êfYD\u001c¹\u008a>}\u000eù+D2\nê\u0005H5ÀÚ\u0099UÖ\u001bÍ-èP\u001aRÉ§Fóþ\u0012\u001e\u008c\u0081(YQ¤D\\S \u0007º\u008c´g\u0010£";
      int var19 = "\u0084\u0018\u0089\u0098\u0018IÊG\u0088Ã;\u0002;m@ø\u0018èá·fÈ³g\u009f~Q\u0002P\u008a¾ç\u0087\u0004°K+@\u0086:kÕô\u000ee{\u0095\u0094¢ó\\FÖ\u009amóê(ÙþºMÑ3U\u0016\u0012Û\u0080¾\u008fõÊú§z½|\u009b#ìF2Oø¦\u001dæöGT±K=¥Ø ¨ø\u009b\u0015\rÕo;\u0091°ãq$\u0089õì\u000f\u009dcàð\u0093´÷\u008eµ?q\u000e*\u0081B@ò\u007fWb\u0099N\u008aô7êfYD\u001c¹\u008a>}\u000eù+D2\nê\u0005H5ÀÚ\u0099UÖ\u001bÍ-èP\u001aRÉ§Fóþ\u0012\u001e\u008c\u0081(YQ¤D\\S \u0007º\u008c´g\u0010£"
         .length();
      char var16 = '`';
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
                     c = new String[5];
                     i = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var11 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[7];
                     int var3 = 0;
                     String var4 = "å·\u0083Ë\u008dw\u0017M2_\u001bòIâ+±Êæý²ãôßB÷\u0096Ò\u0097ð+N·Rûú\u0088Húµ\u0095";
                     int var5 = "å·\u0083Ë\u008dw\u0017M2_\u001bòIâ+±Êæý²ãôßB÷\u0096Ò\u0097ð+N·Rûú\u0088Húµ\u0095".length();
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
                                    f = var6;
                                    g = new Integer[7];
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var45;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "TS·\r.\u008fÍ\u008bHJ¼\u0096\u001bñC×";
                                 var5 = "TS·\r.\u008fÍ\u008bHJ¼\u0096\u001bñC×".length();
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

                  var17 = "×o\u0019\u008aV/NÍçaÍ\u00138\u00adÑ¤\u0010ÒxI\u0014\u00867S¡b:\u0083*¡ßQÇ";
                  var19 = "×o\u0019\u008aV/NÍçaÍ\u00138\u00adÑ¤\u0010ÒxI\u0014\u00867S¡b:\u0083*¡ßQÇ".length();
                  var16 = 16;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 32;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_11FBA7", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_11FBA7" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 32275;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_11FBA7", var14);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_11FBA7" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 30;
               case 1 -> 31;
               case 2 -> 8;
               case 3 -> 44;
               case 4 -> 28;
               case 5 -> 37;
               case 6 -> 54;
               case 7 -> 42;
               case 8 -> 56;
               case 9 -> 14;
               case 10 -> 6;
               case 11 -> 29;
               case 12 -> 51;
               case 13 -> 36;
               case 14 -> 55;
               case 15 -> 49;
               case 16 -> 23;
               case 17 -> 47;
               case 18 -> 16;
               case 19 -> 11;
               case 20 -> 58;
               case 21 -> 19;
               case 22 -> 4;
               case 23 -> 59;
               case 24 -> 1;
               case 25 -> 7;
               case 26 -> 0;
               case 27 -> 2;
               case 28 -> 18;
               case 29 -> 10;
               case 30 -> 39;
               case 31 -> 32;
               case 32 -> 5;
               case 33 -> 12;
               case 34 -> 52;
               case 35 -> 9;
               case 36 -> 3;
               case 37 -> 48;
               case 38 -> 22;
               case 39 -> 46;
               case 40 -> 45;
               case 41 -> 33;
               case 42 -> 15;
               case 43 -> 35;
               case 44 -> 63;
               case 45 -> 41;
               case 46 -> 57;
               case 47 -> 38;
               case 48 -> 53;
               case 49 -> 25;
               case 50 -> 50;
               case 51 -> 61;
               case 52 -> 27;
               case 53 -> 20;
               case 54 -> 21;
               case 55 -> 62;
               case 56 -> 13;
               case 57 -> 24;
               case 58 -> 43;
               case 59 -> 34;
               case 60 -> 26;
               case 61 -> 40;
               case 62 -> 60;
               default -> 17;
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
      j[0] = "\u0000\u001b\u000eC\u0011\u0002\u0000\u001b\u0019\u001f\u001d\r\u001aP\u0019\u0001\u001d\u0018\u001d!HYO";
      j[1] = double.class;
      k[1] = "java/lang/Double";
      j[2] = "\u000eMu\u0018F\u000e\u000eMbDJ\u0001\u0014\u0006bZJ\u0014\u0013w6\u0002\u001d";
      j[3] = "\u000e-[\u0013u1\u00127YOo%\u00024\u0012^k-\u00041H\u0013n)\u00113\u0012ϓ";
      j[4] = "^~I^uk^~^\u0002ydD5^\u001cyqCD\u000eI.7";
      j[5] = "hK&HF\u0010hK1\u0014J\u001fr\u00001\nJ\nuq`U\u0012]eB3\u0015X&4\u001ab";
      j[6] = "\u0001 |\u001bh%\u001d:~Gr1\r95Vu\"\u000b|~C\u007f>\u001a|hA{7\u000b|HA{7\u000b";
      j[7] = "yJCV\u0005vePA\n\u001fbuS\n\u001b\u001bjsVPVб";
      j[8] = "$<\u0019e\u001fE$<\u000e9\u0013J>w\u000e'\u0013_9\u0006^rG\u0015";
      j[9] = "<N=y0\u0002\"F'6x\u00028L?qq\u0019x\u007f9}z\u001e5N?}";
      j[10] = boolean.class;
      k[10] = "java/lang/Boolean";
      j[11] = "\u0004T\u000bH~P\u0018N\t\u0014dD\bMB\u0005cW\u000e\b\u001f\u0003xQ\u0002H\u000bH_@\u001fR\u0005\bk";
      j[12] = "E7QR?{N8@\u001d^uE3DG";
      j[13] = "nJixLlrPk$VxbS 5RpdVzx_ih\u0016{\"Wur\u0016G8H|oLa$GLuQb%";
      j[14] = int.class;
      k[14] = "java/lang/Integer";
      j[15] = void.class;
      k[15] = "java/lang/Void";
      j[16] = "\u001f>V\u0017\u0013I\u001f>AK\u001fF\u0005uAU\u001fS\u0002\u0004\u0011\bN";
      j[17] = "Yi/\u001bp0Yi8G|?C\"8Y|*DSm\u0006+";
      j[18] = "Ul`,'zUlwp+uO'wn+`HV%4\u007f$";
      j[19] = "g\u000b+?f$g\u000b<cj+}@<}j>z1n#=u";
      j[20] = "\t\u0010c=\u0015]\t\u0010ta\u0019R\u0013[t\u007f\u0019G\u0014*&!N\r";
      j[21] = "Y\u007fV_P\u001dEeT\u0003J\tUf\u001f\u0012N\u0001ScE_C\u0018_#D\u0005K\u0004E#a\u001dC\u0011S\u007fd\u0005K\u0004E";
      j[22] = float.class;
      k[22] = "java/lang/Float";
      j[23] = "\u001b*wQSR\u001b*`\r_]\u0001a`\u0013_H\u0006\u00105L\n";
      j[24] = "\u0017W&d#k\u0017W18/d\r\u001c1&/q\nm`\u007fw4";
      j[25] = "\u0006Muk9 \u0006Mb75/\u001c\u0006b)5:\u001bw3vgq";
      j[26] = "f\tc\u000f\u0001.z\u0013aS\u001b:j\u0010*B\u001f2l\u0015p\u000f\u001a6y\u0017*Ā";
      j[27] = "'~\\\u0007\u0006.,qMHn.\"~^";
      j[28] = "\u0011\u001fU~O\\\u0011\u001fB\"CS\u000bTB<CF\f%\u0010i\u0011\u0001";
      j[29] = "E\u0007\u0006\u00108?Y\u001d\u0004L\"+I\u001eO]&#O\u001b\u0015\u0010+:C[\u0012G9>O\u0018Ow\u0018%^\u0014\u0015W%$g\u0014\u000f_-/X";
      j[30] = "\u001f\u0003\u0019\u0012\u0005U\u001f\u0003\u000eN\tZ\u0005H\u000eP\tO\u00029^\u0005]\u0005U\u0005\u0001]\u001bO.TY\u000e";
      j[31] = ",.\u0016aWY04\u0014=MM 7_,J^&r\u0002*QX*2\u0016a`B61\"*QX*2\u0016";
      j[32] = "r\u001eQ\"_Wn\u0004S~EC~\u0007\u0018oAKx\u0002B\"LRtBSzHLi\u001f\u0018|ACd\tD\"hTx\u0002B\\ACd\tDY]F|\u0018S";
      j[33] = "\u001b\u0018\u001a 'J\u0007\u0002\u0018|=^\u0017\u0001Sm9V\u0011\u0004\t <R\u0004\u0006Sʫ";
      j[34] = ">h";
      j[35] = "L\u0019\r\n?]P\u0003\u000fV%I@\u0000DG!AF\u0005\u001e\n,XJE8Q>@F\u0019\"E.Cb;#";
      j[36] = "mScBVxmSt\u001eZww\u0018t\u0000Zbpi%_\u000e!";
      j[37] = "\u0014kV/\u001fk\u0014kAs\u0013d\u000e Am\u0013q\tQ\u00118G;^mN`\u0001q%=\u001b7B";
      j[38] = "A&\u000ex?F]<\f$%RM?G5!ZK:\u001dx$^^8GĦ";
      j[39] = "VC-b@B\u007fz1xB\u001een!{\t\u000fb}'>T\ty{+~@B^j6dN\u0002j4";
      j[40] = "vGD\"\u0012\u0007vGS~\u001e\bl\fS`\u001e\u001dk}\u00019N";
      j[41] = "~\u00178SoOb\r:\u000fu[r\u000eq\u001erHtK,\u0018iNx\u000b8SSO|\u0007:\u000fN_e\u00116\u0013z";
      j[42] = "\u007fdUwN'c~W+T3s}\u001c:P;uxFw]\"y8u5S0qzA";
      j[43] = "\u0019yZ\\\u0004l\u0005cX\u0000\u001ex\u0015`\u0013\u0011\u001ap\u0013eI\\\u0017i\u001f%X\u0004\u0013w\u0002x\u0013\u001c\u0013m\u0001dO\u0019X\\\u0000nS\u0006&x\u0015`X\u0006";
      j[44] = "|?' B\u0011b7=o\n\u0011x=%(\u0003\n8\u001d>/\u001f\u0011{;#";
      j[45] = "E>K,9wY$Ip#cI'\u0002a'kO\"X,\"oZ \u0002p.lN)^,Œ";
      j[46] = "S\u0001$LKUX\u000e5\u00036MK\t<J";
      j[47] = "^tr\u001d.gBnpA4sRm;P0{Tha\u001d=bX(sV=fDtp\u001d1}UsyVr_^b`_9QPrpT3`H";
      j[48] = "@k#>pE\\q!bjQLrjsnYJw0>c@F7\"ucDZk!>o_Kl(u,}@}1|g";
      j[49] = "N\u0018/P\u0004+g!3J\u0006w}5#IMfz&%\f\u0010`a )L\u0004+F14V\nkro";
      j[50] = "4\b9SVW(\u0012;\u000fLC8\u0011p\u001eHK>\u0014*SER2T8\u0018EV.\b;SGM6\u0017?\u0013@\f:\b9SaL8\u0012?\u0013Pp>\u001c;\u000fAL8\u001f";
      j[51] = "v\u0016@_vxv\u0016W\u0003zwl]W\u001dzbk,\u0005F*\"";
      j[52] = "L+&x|sL+1$p|V`1:piQ\u0011ca!)";
      j[53] = "qn\u0012o<oqn\u000530`k%\u0005-0ulTRrf";
      j[54] = "\u001b1S\u0018\u0014\u000e\u0007+QD\u000e\u001a\u0017(\u001aU\n\u0012\u0011-@\u0018Đ";
      j[55] = "\u0002\r\u0018G\u0007L\u0002\r\u000f\u001b\u000bC\u0018F\u000f\u0005\u000bV\u001f7]ZZ\u001c";
      j[56] = "a/{(#\u001ca/lt/\u0013{dlj/\u0006|\u00159>vE";
      j[57] = "H8q\u0002;qH8f^7~Rsf@7kU\u00024\u001eo+";
      j[58] = "?7<\u0014\u001c\r?7+H\u0010\u0002%|+V\u0010\u0017\"\r{\u000eIR";
      j[59] = "<1&\u0019_\u000e<11ES\u0001&z1[S\u0014!\u000bd\u000f\u0004U";
      j[60] = "\u0001\f}e\t:\u0001\fj9\u00055\u001bGj'\u0005 \u001c68|]j";
      j[61] = "fo\rG\u001b\u0018fo\u001a\u001b\u0017\u0017|$\u001a\u0005\u0017\u0002{UK_NA";
      j[62] = "t\t7\"&St\t ~*\\nB `*Ii3r>r\b";
      j[63] = "\u0005\u001eNbU6\u0005\u001eY>Y9\u001fUY Y,\u0018$\u000b~\u0001k";
      j[64] = "\u0019o\u0006?My\u0019o\u0011cAv\u0003$\u0011}Ac\u0004UD\"\u0018";
      j[65] = "*W^M/w*WI\u0011#x0\u001cI\u000f#m7m\u001b[{-";
      j[66] = "`M#x\u007f\u001a`M4$s\u0015z\u00064:s\u0000}wbe B";
      j[67] = "zm[uFHzmL)JG`&L7JRgW\u001eb\u0019\u0013";
      j[68] = "\u0013_'\u001ai5\u000fE%Fs!\u001fFnWw)\u0019C4\u001az0\u0015\u0003!Wx%\u000f^/Fhn\u000bB2X\u007fn5`)Lr.>X#_~45Y%Y";
      j[69] = "1-Stk%1-D(g*+fD6g?,\u0017\u0014l7}";
      j[70] = "F(\"*\u000e>F(5v\u00021\\c5h\u0002$[\u0012e2Re";
      j[71] = "\u0003gB\u0014F7\u0003gUHJ8\u0019,UVJ-\u001e]\u0007\r\u0012l";
      j[72] = "\u0018p\u0000Bb>\u0018p\u0017\u001en1\u0002;\u0017\u0000n$\u0005JF^;o";
      j[73] = ";\u0018E\u0010.\u001e'\u0002GL4\n7\u0001\f]0\u00021\u0004V\u0010=\u001b=DWJ5\u0007'DuQ.\u00070?VW0\u0018";
      j[74] = "d}M:*6xgOf0\"hd\u0004w4*na^:93b!_`1/x!Ev2&h{Y:\b/jvOf\u0011-{z^0\u001a6bcNq*";
      j[75] = "\u0004S$+e,\u0018I&w\u007f8\bJmf{0\u000eO7+v)\u0002\u000f&sr7\u001fRmf{0\u000eO7+~7\u001bT7+R/\u000eO7Ly)\u001eU\u0017lt2";
      j[76] = "@\u0007o\u001e7=@\u0007xB;2ZLx\\;']=*\u0007nc";
      j[77] = "xG\u0005kxCxG\u00127tLb\f\u0012)tYe}Cs ";
      j[78] = "\u0016|. }P\u0016|9|q_\f79bqJ\u000bFk9\"\n";
      j[79] = "O$q\u001aAvO$fFMyUofXMlR\u001e4\u0003\u001f*";
      j[80] = "5\u0001\u001eT=9)\u001b\u001c\b'-9\u0018W\u0019#%?\u001d\rT\r";
      j[81] = "5dnMwj5dy\u0011{e//y\u000f{p(^(V#";
      j[82] = "RwS\t9\nNmQU#\u001e^n\u001aD$\rX+AS\"\u0013N+`N&\u001aO";
      j[83] = "\u00178N\u001cW\u0006\u000b\"L@M\u0012\u001b!\u0007QI\u001a\u001d$]\u001cL\u001e\b&\u0007Ŧ";
      j[84] = "8C\rOd88C\u001a\u0013h7\"\b\u001a\rh\"%yKS=g";
      j[85] = "ektmJ:yqv1P.ir= W=o7},L&lpp\"L&ew=\rW;c\u007fz Y;cv}\u0017A?o";
      j[86] = "OH\u001b\n\u0001:SR\u0019V\u001b.CQRG\u001f&ET\b\n¹";
      j[87] = "m\u0002\u000e`\u0016\u0018m\u0002\u0019<\u001a\u0017wI\u0019\"\u001a\u0002p8K|BF";
      j[88] = "BP B\u00152BP7\u001e\u0019=X\u001b7\u0000\u0019(_jgYKi";
      j[89] = "|\nF\u000fp\u0005`\u0010DSj\u0011p\u0013\u000fBn\u0019v\u0016U\u000fk\u001dc\u0014\u000fǭ";
      j[90] = "$\u001bZ\u001c\u007f\u00078\u0001X@e\u0013(\u0002\u0013Qa\u001b.\u0007I\u001cd\u001f;\u0005\u0013Ƣ";
      j[91] = "S\u007f\u0004Y\u0014cS\u007f\u0013\u0005\u0018lI4\u0013\u001b\u0018yNEBDA8";
      j[92] = "hp2$J\ttj0xP\u001ddi{iT\u0015bl!$Y\fn,3oY\brp0$U\u0013cw9o\u0016(he2f]\u001den0GW\u0018rn0";
      j[93] = "|+\f&8^`1\u000ez\"Jp2Ek&Bv7\u001f&+[zw\u001e|#G`w\u0004j Np-\u0018&\u000eB~<\u0005{#D}";
      j[94] = "[\u001958bR[\u0019\"dn]AR\"znHF#r ?\u0002";
      j[95] = "\u001aX\u0005!Rm\u001aX\u0012}^b\u0000\u0013\u0012c^w\u0007bB;\u00075";
      j[96] = "M\r0\u0010\u000b\u001eQ\u00172L\u0011\nA\u0014y]\u0015\u0002G\u0011#\u0010\u0018\u001bKQ6]\u001a\u000eQ\f8L\nEG\u0011#W\r\u0012\f6\u001aW\u0001\u0002L3>H\u0010\u0005E:9J\u0010\u001f[";
      j[97] = "O0bp\u0011RO0u,\u001d]U{u2\u001dHR\n'lD\u000b";
      j[98] = "BVy0prBVnl|}X\u001dnr|h_l5/-\"";
      j[99] = "O\u0015`adKO\u0015w=hDU^w#hQR/&x?\u001b";
      j[100] = "E$\u0017@\u001fvN+\u0006\u000fruB5\u0000SPxC ";
      j[101] = "lc\",:;lc5p64v(5n6!qYc4ok";
      j[102] = "B6&\\|\u001fB61\u0000p\u0010X}1\u001ep\u0005_\f`E$B";
      j[103] = "+G0`n[+G'<bT1\f'\"bA6}u|;\u0000";
      j[104] = "\u001d\u0018]z^\u0013\u0016\u0017L5=\u001e\u0003\u0011";
      j[105] = "/B#k\tr/B47\u0005}5\t4)\u0005h2xbs]*";
      j[106] = "\u001fgvC]?\u001b0n\u0010\u0000UȆ^6\u0010\u00069YchODkX^0\u0016\u0004'Zd>@^.&";
      j[107] = "\u0004\u0013Ak\u001eV\u0004\u0014E5\u000e5X\u001e\u0002o\u0007YjLA6Y5\u0004\u001e\u00177\u001f\t\u0001\u0001\u0005oY5";
      j[108] = "I]\u001cIsy\u001fA\u0006\u0011\ti\u0011W\u001f@^8M\u0003A,0?\u0016HJ\u0012{>\bEB";
      j[109] = "\u001c:\b\u0014_|];\rJ`Ӧ&cN\u0013\u001c<H%\u0000\u0016\r";
      j[110] = "\u000et|\no`\u0011ge\u0016\u0010Ӹpso\u0016|q\u001e7m\u0013(\u001d\u000f`d\u001d|sKbaI\u0010";
      j[111] = "\u001d\u007f'K\u001fj[1\"Z'aJ}$PKS\u001e>{\u0007\u001c\u0004\u001ce IEnL{~\\'";
      j[112] = "w\u0018\u0011vE\\6\u0019\u0014(zdMD\u0015/\bXwJCu\u0001";
      j[113] = "`\u0015ah\u0011,<Ihn-\u001a\u00069\u0001oL\"gHo3\u0010+a";
      j[114] = "M \u001eRs\u0014\u0000e\u001a\u000eMƵp!DEv\u0014K&\u0005\u0000+{N.\u0003D0\u001bMz\u001cCMA\u000e|\u0003\u0006#\u0007@y\u0012>";
      j[115] = "\u001fK \u0006\u0000JH\u0015'\u001aG/CG1\u0004YCq\u0015s]\u0007/O\u0013)\u0007ZO\u0016S1\u0005>\u0016GQ1\u0007_\u0016IE=\u0007>";
      j[116] = "\u0003~Ne\bwN)Vlk1_2d3\u0017 [4\u007f0\f62'\u001d0\b.R~](\nJXvB4\u0001$K#\u001e,k";
      j[117] = "\u0010IK\u0017\u0019bFUQOcyDRL\u0015\u000fK\u0013\u0012\u001cHS\u001c\u0016\u0012\u0011\u0000\u001f&\u0018DK\tc";
      j[118] = "H\u001eTS\u001c\fILSZ\u0016g\u0014\u0010DP\u0018\u000b&D\u0000\u000fDgH\u001dT\u000f\u0018\u0019OBR\r\u0003g";
      j[119] = "[B<\nvq\u001f\u00102\\bO\u0007\u0011 \rj#5FmW<vbC`P\u007f3XM6\nvO";
      j[120] = "\u001ch\u0000c\u0004\nE7\u0007!\u0006dў\f\u0013-N\u000bF0\u0019vU\n";
      j[121] = "\u000e;\bSuC\u000eu\u0015.rS\t`\u0005y%\tY=i\u0017#\t\u001ff\u0007Pu\u0002\u0004";
      j[122] = "wqYW!r!mC\u000f[i#j^U7[u/\u0002\rd\f'/ZQ?l~oBS[";
      j[123] = "]w^ 2YU8Eati\n'K5e>U\u007f\u001dh\tP\rzYhy\u0003\u00039G:";
      j[124] = "\u0005d\u001d\u00106!\u0003y\u001eOu\u001cR`\u0011J\"K\u00059D\u0015v\u001c\u0005l\u0015\u00161 \u0000s\u0007Nw";
      j[125] = "Ky)vNXG~0;2\u0012H9\u0019#V\ri$,6[\u000fN(W$\u0002\u0019J&k.Y\u0002KE=rT\tO+.'\b\u0011%";
      j[126] = "\fPU,&\u0000\u001dJ\u0017+]A}^\u0006+1\u0001\u0013\u001a\u0004.em\u0002M\r 1\u0003FO\bt]";
      j[127] = "- \f\u0004`I-'\u0010\u000e\u0006@>1\u001a\u0004Q\u0011`mGhtR-0\u0018\u000ftU1:";
      j[128] = "a'5>N4 08/\u0010T\u0015\u001b_\u0005zTa'5>N4 08/\u0010";
      j[129] = "%Y\u0010zfjr\u0007V3\u007f\u0004`\\@``\\uFPnw\u0004u\u0004O`\u007fd,DWb\u001b; \u0000Y\u007f!5vZP\u0003";
      j[130] = "?`?z\u0015ui|%\"onk{8x\u0003\\<<c%V\u000b?8cd\rexnh\u007fo";
      j[131] = "W\u001ao-p7DL*+\f?Y\fT(k3n\u0019a$e+Hpp 2:H\u0011.sm04Jn,phZ\f )aP";
      j[132] = "+\u0001dN\u001e&}\u001d~\u0016d=\u007f\u001acL\b\u000f.V2\u0011_X+\u0019j\u0012\u0004\"b\u0004;B\u001bX";
      j[133] = "\u001eZY\u001cn<@\t\u0006\u0016\u00128\u0013I\u0007\u0011~\nG\r]H)]\u0017\f\u0003\u0015v=NL\u001b\u0017\u0012";
      j[134] = "#+r}t\u0012'1|!3#ЁI(7?\u001a{.m1i\\|I\u007f}\u007fLyuu&dM\u001a";
      j[135] = "P[]c\u0003\u0003\u000e\b\u0002i\u007f\fQY\u0007e([\b\u0005S1\u007f\u0002_\n\tu\u001e\\\fU\u0003";
      j[136] = "}2w\t\u0011\\!n~\u000f-U;?vTDVA:.VNV!cnNL2";
      j[137] = ";\\\u000b\\G'c\u0015\u0001S;*#\u0019\u001aT@Gj\u0005\u0013^\u0005~!\u000f\u001fN;xfY\u0001L\u0001v0\u0003\b0";
      j[138] = "\t\u001bm\u0003UN@\u0013bZZ1Ŷ}3\u0019FM\b\u0013uWC\\0\u0011r\u0003FRU\u0005l\u000bA1\u000fA4\u0015Y\u000b\u0001\u0017n\u001c%\u000e\f@{\u001b\u001f\u0000Z\u001arg";
      j[139] = "^vzY\u0006-\\th\u0002Q\u0011\u0002$d]P}0t%\u0002\n\u0011^s'QH,\u0000,e\u0003I\u0011\u000ep|^SqW0d\\7";
      j[140] = "rU}*\u001cZfKu-\u007fQ\u007fC}%(\u0002.\u0016)I\u0013DzMz,\u0007ZrJ";
      j[141] = "\b7\u000eW=hI6\u000b\t\u0002k24Y\rhlSj\nRb\u0010";
      j[142] = "\b)\u000e\f\u0019?]f\tK\u0002_Tt\u0014\u0014\u00183f)VMF_\b~\u0001\u000fC>\u000erU\u0005\u0012_\by\u0004K\u0018!\u000f&\u0002I\u0003_\u000e%U\u0006\u0003e\u0000s\u000f\u000f\u007f";
      j[143] = "LO\u001dg\u000e)\b\u001d\u00131\u001a\u0017\u0010\u001c\u0001`\u0012{\"KC9K+uH@>\u000e'H\u0003M:\u0007ouNA=\u0007kO@\u0017g\u000e\u0017";
      j[144] = "\u001e\u000f\u0018\u000fZ\u0018VKFGR\u007fB\\_\u0016D\u0013p\u000e\u0012K\u001a\u007f\u001e\u000fC\u0011XAZ]MGL\u007f\u0018\r\u001e\u0004_E\u0016[D\r#";
      j[145] = "(\u001bAyQy/DG{J\u0007t\u0016Q&QkFB\u0014\u007f\u000e\u0007.G\u00104J= \u0011J=6";
      j[146] = "Y\u0016'Q(^\u001dD)\u0007<`\u0005E;V4\f7\u0012y\fiX`\u0011-\ri_\u0007\u0012=Y3\r`H(\b9\u001c\u0001\u0016{W3`YH+\t4\u001e^\u0017-\u000b/`";
      j[147] = "U-\u0017t1\u0004\u00031\r,K\u001f\u00016\u0010v'-Uz@)szUuKj)\u0014\u0012#@qKCSq\u000bs%\u0004\u0005z\u0010\u0011rEW1\u0012\u007f5\u0013\\*p{s\u001c\f \u001eh&@\u0014J";
      j[148] = "\u0016y9IH\u001bR+7\u001f\\%J*%NTIx}g\u0014\n\u0019/~3\u0015\t\u001aH}#ASH/'6\u0010YYNyeOS%Aw)AP\u0019K,2@3";
      j[149] = "]BZxZ=\u0001\u001eS~f\u000b&xfCZ2\u0001\u0018\u0006-\u0006n\b\u001e";
      j[150] = "qzOH?x'fU\u0010Ec%aHJ)Qv%\u0015\u001cE?ssIV\":8cOVE9t ZQ\u007f7\"zS-";
      j[151] = "<Dh\u0011V\u0001<\nulQ\u0011;\u001fe;\u0006Kk@\t\u0006\u0000\u0011+\u0012x\u0006N\f";
      j[152] = "6\u0015\u0010~Hz`\t\n&2ab\u000e\u0017|^S5IL\"\r\u00046ML`Pjq\u001bG{2";
      j[153] = "7\f9C7Qz[!JT\u0002gZ?3(\u0001c<mC(\u0016{\\n\u00177\u0011\u0006\u0003oO&\u0010<\r9\u0015/l9\u0000n\u0000(V7V4\tT\u0005?X0\u00164\\\u007f@2r";
      j[154] = "\u0003Z\u0016\\vKB[\u0013\u0002Iֽ9\u0006\u0012\u0005;O\u0003\bD_2";
      j[155] = "\u000f1\u0016Fq;\f/\u0011\u000e\u0013>\r \b\u001aDiWq\\vp,\u0016}\u000e\u001ds2\u00115";
      j[156] = "E[UR{f\u001b\b\nX\u0007bHH\u000b_kP\u001c\fS\u0007;\u0007E[UR{f\u001b\b\nX\u0007";
      j[157] = "W8\u001d\u0004.zV#\u0019K3\u001f\u000b-\u0000\u001b9s9yA@c nyC@%}\u0000>\u0015K>\u001f\u0007y\u0018\u0018:\u007f^9\u0000\u001a^";
      j[158] = "5b\u0010\u001a?Rtc\u0015D\u0000Ю\u000feL\u000ec\u00135pT\u0002=";
      j[159] = "mx xf\u0006)*..r81+<\u007fzT\u0003|~%%\u0004T\u007f-v%Ghz2d}\u0001T";
      j[160] = "TS!DXTAK-\u001aa\u0001]K\u001dF\u001a\u0016T^ y\b\nMZQX\r\t\\[?\u001c\u000f\f\b7";
      j[161] = "A^0dA.\u0005\f>2U\u0010\u001d\r,c]|/Yi=\u0007,xY ;\u0007!F\u001fl2T}xY d\u0001wG\u00197nVmx";
      j[162] = "GJ\u0002_LvXMB\u0005,)OSi\u001aE)O/\u000e\u0007L}\u001eAR[E{\"";
      j[163] = "EhoX$'\u0013<:]p^\u001293Fv\tAif\u001b\u001agG6?Y}b\f&9Y";
      j[164] = "\u0018\u001b\u001fn\u0019\u0018N\u0007\u00056c\u0003L\u0000\u0018l\u000f1\u001cBF3cY\u001dA\nwYWK\u001b\u0003\u000b\t^G\u001c\u0012e\u001a\u000b\u001b\u0004x";
      j[165] = "c\u0002\u0003\u001d`?=Q\\\u0017\u001c;n\u0011]\u0010p\t:U\u0005G ^c\u0002\u0003\u001d`?=Q\\\u0017\u001c";
      j[166] = "u\u001d%\u0017\u001e\u001dp\u00027OX!)\u001d0O\u0006M\u001bAq\u0011]!uN,H\u001a\u001f1\u001c\"\u001e\u000e!";
      j[167] = "5F}{\u0005Mm\u000fwtyi\u00191DKyLl\u0006ik\u0019\u0014%\ff";
      j[168] = "_{%]+\u0018\u0012;y\u001eM\u0005Bl&\u00181\u0012UX*\u001f1\u001eIl<c<\u0011Hi.]vNSqG\tu\u0019Oi)\u001a EW\u0003";
      j[169] = "Us\u0000w\u001c#_a@~xw_cdt\u0004qN~Yu=qTvQ~\u0002\u0018QuAq\u0004\u007fB#\u0004wx";
      j[170] = "r}=N\u000b\u0000$a'\u0016q\u001b&f:L\u001d)v%e\u0014qGv$!\u001bL\f{ (SqAw'(WKO!}!+";
      j[171] = "\u0018*\u0012Rl*Q\"\u001d\u000bcUђL\u0016Y\"?]-H\n}5!u\u0016Z#2_rI\\!)!sJ\u000bn)\u001b}\u001cQgU\u001epKD`o\u0010&\u0011M\u001cl\u001ew\rTr+H|\u00166&+B0NX`eG!v";
      j[172] = "\rTN:H}\r\u001aSGOm\n\u000fC\u0010\u00187ZS/~\u001e7\u001c\tA9H<\u0007";
      j[173] = "\u0006\u0017\"J2v\n\u0010;\u0007N(\u0005W\u0012\u001f*#$J'\n'!\u0003F\\\u0018~7\u0007H`\u0012%,\u0006+";
      j[174] = "@nM*!c\u0001oHt\u001e͢z4K.y`Dp\u0019 /tzm\u001aptg\u001b3I/~\u001bC3N7g|\u000bw\u0010\u007fo\u001b\u0014=\u0005!}'\u001ef\u001e \u001e";
      j[175] = "\u0015<\u0016n@zBbP'Y\u0014V5VzA\u0014F`KwWzU5\u0017o=";
      j[176] = "\u0018\u0018k/'S\u001f\u0013-ry>O\u0015>w/i\u0018Ib+s>\u0018\b:/>S\u001b\bip ";
      j[177] = "\u0002a,W\u001fsW.+\u0010\u0004\u0013^<6O\u001e\u007flaq\u0015A\u0013[>tE\u0005r\u0005m+Oy*\u00051-TGnW?{@y";
      j[178] = "#dL=y1uxVe\u0003*w\u007fK?o\u0018 ?\u001bc;O%?\u0016*\u007fu+iL#\u0003%\"eK2m6w9SX";
      j[179] = "y\"G/kF m\u000f*\u0000\tq9H#G\u0019\u00183\u0005>o\u0014$9^%nwy\"G/kF m\u000f*\u0000";
      j[180] = "WnZ\n=\u001bV8\u0003\u0007, \u0014mY\n:[\u0003\u0000W_5@\u0004nD\niXn";
      j[181] = ":\t\"b\u001b\u0014{\b'<$½\u0000\u0003#bG\b`ZczEliS~e@\f0\u0013fg$\u00068\fzlJ\u0015mPb\u0006";
      j[182] = "\u007f\u001d/3Dy2J7:'+#Q\u001eoC)%Q(ng#2G,x| )QEk\u001e -I%2^8/-";
      j[183] = "\u0016@z flP\u000e\u007f1^gABy;2U\u0015\u0001&lf\u0002T\u0007)l<y\u001c\u0001e8^";
      j[184] = "c\u000btHr\u0004<\u0007yIe;4\u001bsPsl`J&\t';c\b\"W\u007f\u0004;\u0015$Ng";
      j[185] = "=r*m>\u001e{</|\u0006\u0015jp)vj'>3v.6pm3(lo\u0001m}5\u0011~I7<+j6O{hIqiNmp(/:\u0011g\fsoe\f?b5!`\u001d\u0007";
      j[186] = "&4\n\u0007/ibf\u0004Q;Wzg\u0016\u00003;H0TZmj\u001f5V]&+%;\u0000\u0007/W";
      j[187] = "iz]lb/j-\u001d5dO6+TTm\u007f#-Ghg$8,$:3?<!\u00180h$=BJds 0~@?h!S";
      j[188] = ";?d6~\u007f93yg\u001c'=)bjp\u0015jd85\u001c!j82df'1:<\r";
      j[189] = "\u0019\rhRsAQI6\u001a{&E^/KmJw\fb\u00152&\u001f\u000fnYv\u001c\u0011Y4P\n";
      j[190] = "]\u0012B\u000e\rK\u0004MEL\u000f%ɭvQ@GJ\u0007J[\u001b\\K";
      j[191] = "\u001fyK\u0005B^G0A\n>q$\u0000vi_\u0006\u0006-O\t\u0007O\f\"";
      j[192] = "2\u0019lF)%5\u0012l@-\u001fnO`[-s\\\u001f!\u0004z\u001fb\u001bxX.\u007f;[`ZJ";
      j[193] = "w>(\u0006\u0016Et!<\u001do¿\u000e,=\u0018\u0005\u001d0fb\u0003\u001dt";
      j[194] = "-on\u001b_?/lnF\u001fBunM@\u000f-px}'_~)gm\u001dQ(sn\u0011";
      j[195] = "4=MD\u0013\fu<H\u001a,θ\u000e%\n\u001aQ\u0011t9\u0019R\u0014";
      j[196] = "E\u001b\u0006$XqG[\u000fkD\u000e\u0011C\u0000qPYE\u0012U+\u0001\u000eE\u001b\u0006$XqG[\u000fkD";
      j[197] = "}4\\\fp\u000b<5YROԏGhXU=\u000f}f\u000e\u000f4s";
      j[198] = "sRp\u0002Gx-\u0001/\b;|~A.\u000fWN*\u0005tV\u0007\u0019z\u0004*\u000b_y#D2\t;";
      j[199] = "d2_%R\bd|BX^\u0014rmY4l@>=\u0006e;@16E:U\u0007g=^X\u0002F5v\\6E\u0010>m>a\u0004BuoP&RIn\rTgZ\u0004g|T)Gy";
      j[200] = "\bZ=}i\u0002^F'%\u0013\u0019\\A:\u007f\u007f+\b\re)#|[\u0002;ez\r[L&\u0018";
      j[201] = "X>#\u0015\u001b\u0010\u000e\"9Ma\u000b\f%$\u0017\r9[eyI\\n\u00016z\u001a\u001d\u000f_e%\u0010a";
      j[202] = "j:KO33k?I\u001elO=&K\u001a0\u0018hy\u001dDcOjz\u0018\u0005lr!w\u001c\f$";
      j[203] = "-\u0019m=4\r/_,lh3u\u0019R:1_y\u000e\u0016bd\u000ef\u001e,l2Tob";
      j[204] = "%EQ\u0014}cs\u0011\u0004\u0011)\u001ar\u0014\r\n/M!DYUC#'\u001b\u0001\u0015$&l\u000b\u0007\u0015";
      j[205] = "\"6B{f\u001a\"$\u0016<\u001ab\u001a\u001a>CWa\u0001D\ft+Z!y\ff\u007f\u001d";
      j[206] = "lr\u0017/AS?|\r5E90a\u00005\u0018U\u00021@d@9;<\f:\u001c\u00051g\u0017;\u007fWe|\u00136C]>g\u0012U\u0011\t%c\u001fi\u001bR>b|";
      j[207] = "CQ\u001fv\u000f\u0000\bP\u0001{\u0007>\u0014\b\u0014`RiEVG?>WC\r\u001a`^\u000e\u0003\u0015\u0018";
      j[208] = "`f\u001b\u000f7\u001b6z\u0001WM\u00004}\u001c\r!2g8FZMZe<\u000e\u0016wT3f\u0007j";
      j[209] = "/S\t9\u001c^%[\u0002(vXr\u001f0-\u0012Jrc^%\u0016Y!Z\u0015/\u001aI\u001f";
      j[210] = "\u0019>\u000bA~\u0017\u001ea\rCeiE3\u001b\u001e~\u0005wg_O'i\u0019a\\\u0005{\u0007^7W\u001e\u0019P\u001fe\u001c\u001cw\u0017In\u0007~ V\u001b%\u0005\u0010g\u0000\u0010>gGy\u0005\u001f9\u0019@&\u0003\u001d\"g";
      j[211] = "\u0001\u0016\u0005S;\r]\u001fF\u0007*\u007f`&t{\u001d#8VF\u0002;\u0014J\nOAo\u0005";
      j[212] = "J6C;\u000fl\u001c*Ycuw\u001e-D9\u0019EIh\u001bcM\u0012Lm\u0019,\t(B;C%u";
      j[213] = "=Xg\\Eh\u007f\tv\u001c79-\u001c_H\\5-\u001c\u0007A\n).\\9QP2y`";
      j[214] = "n`.\u0005T*h5oV??ebp\nhh;1-fT;b4v[V7\u007fe";
      j[215] = "'|?I\u0006\u001d!)~\u001am\b,~aF:_s#:*TV+kcJ\u0001\u0019,,x";
      j[216] = "\u0002E\u0006M\n~\u000eB\u001f\u0000v.\u0017\"\u0004\f\u001d,lFDL\u00043VH\u0012\u0016\rO";
      j[217] = ")[\u0010j.\u000b\u007fG\n2T\u0010}@\u0017h8\"+\u0005K0euy\u0005\u0013l0\u0015 E\u000bnT";
      j[218] = "`\u000fzAHDd\u0015t\u001d\u000fuώmsNR\b0\u001cs\u0000Ou7]i\u001ePI=\u0006r\u001f3";
      j[219] = "{'\u001bZaqy+\u0006\u000b\u0003)}1\u001d\u0006o\u001b*|DP\u0003 -.E\u00068&. \rao7t.\u001e\u0004{)|)}\f>>m!F_j\"aM";
      j[220] = "\u0014!_L\u0012'U Z\u0012-Σ.{\u0003\u0013T\"@,]U\u001d;";
      j[221] = "2U:l\u0018\u00102[.`\u0018qnY=p\u001c\u001d\\\u000b\u007f/Dq2\nzi\u0002\u0016zN$!\nq";
      j[222] = "6N\u0018I8\u0015`R\u0002\u0011B\u000ebU\u001fK.<0\u0012F\u001cske\u0016\u001eQ+\u001aeX\u0003,";
      j[223] = "b{:PV\u001e\u007f-rHo\u0017`=(P\u0003%0{w\u0007Prm|7YSL}&,\u000eo\u00185'(]\u0001\u000b`{07";
      j[224] = "#z\r\u0000\u0005!uf\u0017X\u007f:wa\n\u0002\u0013\b$$S_\u007ff!s\u000b\u001e\u0018cjc\r\u001e\u007ff!m\u0017\u0006Ea*m\u0011\u0002\u007f";
      j[225] = "CdW\u001c\u001b|\u001bxK\u001d\u0016\r\u001brs\u001b\u0000i\u0013bD\u001c\u001c`ziFH\u0012q\u001b7\u0015\u0017\u0018\rE5\u0014\u0004\u00047KcN\rx";
      j[226] = ":_Y?EP=SMcR(m\u0002Y9E\u007f:^\td\u0016(:^\n&\u0019\u0015qS\u000e/Q";
      j[227] = ".71oP\u0011fso'XvrdvvN\u001a@6;,\u0015v.7jqRHjed'Fvy9zyJJsbax)";
      j[228] = "8LU4\n,yKKdV\\`W[l\u00041JXA`\u001a8hMHE\u000e8e}Ln\u000e3l1\u001c4\\'c_[bW<\u0001_\u0015{\b?=UN`\t\\h\bAh\u0003<1HYjg";
      j[229] = "}v~yF\u001fihv~%\u0014p`~vrG!4\"\u001aI\u0001uny\u007f]\u001f}i";
      j[230] = "cb/x\u001f*c,2\u0005\u0018:d9\"RO`4gN<I`r? {\u001fki";
      j[231] = "KIE8nY\u0013\u0000O7\u0012\u007fg.j\u001bHxoq\\ljUV\u0011\u0004%`Z";
      j[232] = "A@\u001dI,\u0002CL\u0000\u0018NZGV\u001b\u0015\"h\u0010\u001bAMNU\u0012L\u001b\u0018 FG\u0010\u0003r";
      j[233] = "@\u0006hu\u001el\u0010\u00186`|h\u001a\u000fhg+?@Y6\u000bGb\u001f\u001cna\u0017|A\t";
      j[234] = "\r1KmS<\u000f3Y6\u0004\u0000QcUi\u0005lc3\u00146\\\u0000\r4\u0016e\u001d=SkT7\u001c\u0000\u000b2\u0014{\u001e:\u0005dNrb";
      j[235] = "\u001e;\u0004\u001fU/H'\u001eG/4J \u0003\u001dC\u0006\u001ce_E\u001fQNe\u0007\u0019K1\u0017%\u001f\u001b/";
      j[236] = "\u0018l%CH\u000eU,y\u0000.\u0012\u0005r+;I\u0015\tz&\u0016G\u0015\ts!}\u0017\u000fXh)\u001dV\u0018Uyw}Q\u0005\u000fx+\u0013\u0015\u0007\n,G\u0017\u0016\u000f\b~)\u0004CS\u0010\u0014";
      j[237] = "8*<rut`c6}\ts#~%x`pY{}zjp9\"=bh\u0014";
      j[238] = "\u0002YF^[\u0012^\u0005OXg\u0011GEO\u0001\u001c|\u000eYF\u000bYEESJ\u001bgC\u0002\u0005T\u0019]MT_]e";
      j[239] = "\u000f&%\u0018\b\u0013\u0003!<UtM\ff\u0011@\u0013I\u0002@6M\u001fBa#d\u001f\u000f@\u000fd2\u0014\u0014\"";
      j[240] = "k\u0012`*\u000bl2Mgh\t\u0002/\u000eq=Mo\b\u0011a=Mc5\u0010\u001dnOa.Ns(\u0001d?vsdAm1Jy?ZlR\u001c%2Qh<\u000fpnI\u0002";
      j[241] = "s,FZAy`z\u0003\\=ch*PDPDw:PD\\yvFYW\u0003tl'\u0007\u0004\\~\u0010,\u0001^]t~?T\u0002E\u001e";
      j[242] = "\"mz\u001e'\u0000{2}\\%ntd{$z\txSn\u0011v\u0007`u\u0007\u0000rPquf^!\u000f{\t=\u001e~\u0012#g{P{\u0003\u001b";
      j[243] = "B\u0012A\b\u0012|B\\\\u\u001e`TMG\u0019,4\u0010\u0014\u0011u\u00112IPI\u0004\u0011|T-JJ\u001apA\\J\u0004\u0007\r";
      j[244] = "\u000fd1hK%V+ym z\n|*u~}\nf.\tN$\u001et 5D\u007f\u0005uC";
      j[245] = "]QOfA\u0006\u001cPJ8~խg\u000bI9\u0007\u0007\u0000C\rgO\u000fg\\Gr\u0011\u001d[V\u001ci\u0010~";
      j[246] = "\u0001\u001aiMQ\\\u0007AkC8C\u000f\\d\u001aTqR\u001b4M8\u0019^\u001dv\u0001\u0002\u0017\bG\u007f}";
      j[247] = "L9HR\rgHnP\u0001P\rŭ\u0000\bRUrLp[\\\u0016l\u001e\u0000\b\u0005Rt\fg@A\f<\u0004\u0000X\u0002\rn\u0011`\u0001B\u0015lu";
      j[248] = "\u000b\u001e'\n5'\\\u00186T5E]\u001c2u!=O\rN\r)\"_\u001fu\f\u007f{R\u000eN";
      j[249] = "L@l+}3_\u0016)-\u00015Tnt.b5IEZ5\u0001nQIoqo(\u001fL~I>h\u0012Xos0>HQ\u0013";
      j[250] = "Hy\u001f}\\Y]a\u0013#e\u0004JV\u000fw\u0003\fA\u001d\u0011$\u0005\u0019N!\be\u0018\f,y\u000bn\u0006Z\u0016l\u0013bXc";
      j[251] = "\u0005\u0014M}\u000fsF\u0018\u001a=\u001c\tS\u0013VJ\u0018o@\u0013L}\u007f0WBA0\u0004d^\u0004Ns\u007f";
      j[252] = "p<^<?c& DdEx$'Y>)Jtd\bhE\"ufK%\u007f,#<BY";
      j[253] = "\u0019--\u0013ooG~r\u0019\u0013k\u0014>s\u001e\u007fY@z)G+\u000e\u0010{w\u001awnI;o\u0018\u0013";
      j[254] = "DP9\\#4\u0012L#\u0004Y$\u001cZ:U\u000ewL\b`9fv@E\"\u0003h \u001aL";
      j[255] = "XERsD,^\u0010\u0013 /9SG\f|xn\r\u0010T\u0010\u00160UO\u0012n@,O\u0017";
      j[256] = "E>\u0001d><\f#P4!F\u0019,\u0014=9*+}Xmdy|x\u001a=$?Fz\u0019<g9|";
      j[257] = "\u0007:G/8EQ&]wB^S!@-.l\u0003b\u001fsB\u0004\u0002`R6x\nT:[J";
      j[258] = "\u0013\u0007}mp\u0006\u0013\n~h\u0012δv\u001182hSK\u000f d#";
      j[259] = "\u0004V`\u0002+7B\u0018e\u0013\u0013<STc\u0019\u007f\u000e\u0007\u0017<N/YT\u0017b\u0003z(TY\u007f~";
      j[260] = "\u001683wW5\u00113u*\tXA5f/_\u000f\u0016i:r\u000bX\u0016(bwN5\u0015(1(P";
      j[261] = "\u0018(\u000by,|@4\u0017x!\rN(\tV.kpE\u001c*+nE%Ej3l!";
      j[262] = "n__7hs/^ZiWƕTU^74o4\f\u001e/6";
      j[263] = "$X?\u0018hotFa\r\nk~Q?\n]<$\u0007`f1a{B9\fa\u007f%W";
      j[264] = "UP|\u0002r\u0016\n\\q\u0003e)\u0002@{\u001as~V\u0011.C&)US*\u001d\u007f\u0016\rN,\u0004g";
      j[265] = "\u000eEb^Q\u0012XYx\u0006+\tZ^e\\G;\n\u0012<\u0007+U\b\u0019~YE\u0012^\u0012e;\u0012S\fYgUU\u0005\u0007B\u0005\u0002\u0014WL@kEB\\W\"o\u0003M\f]L|V\u0011\u00147";
      j[266] = "2D\tY%y4\u0011H\nNl9FWV\u0019;g\u0016\u000e:w;5\u0015\tDpf4AZ";
      j[267] = "offGnW.gc\u0019QɖU<`C6Tkx2M`@UknS>Lia5H?/";
      j[268] = "\u000f&]M++\b-\u001b\u0010uFX+\b\u0015#\u0011\u000fwTIqF\u000f!Y\u001a~=[(\u001f\u0015=";
      j[269] = "\f48M\bW\u000ery\u001cTis\u0002\u001fm)35v8V\u0004\u0005\u000bt~\u0017UY";
      j[270] = "(\u000f;~_ci\u000e> `њ\u0012\u0005:~\u0003\u007fr\\zf\u0001";
      j[271] = "v\u0017} ZD>S#hR#*D:9DO\u0018\u0016wa\u0012#vE!3Q]p\u0013?>\u001b#";
      j[272] = "Q@n)k\u0001U\u0017vz6k&y.z0\u0007\u0017Dp%rU\u0016y.2o\u0011\u0011C,1nR\u0017yyp\u007f\u0004\u000bEs+d\u0005h";
      j[273] = "*z$\u00183y,g'GpD}~(B'\u0013*'x\u001asD*r,\u001e4x/m>Fr";
      j[274] = "%\u00040\u000e7az\u0001#\u001b+\u001bȺ}(\u000f'x%G=\u0017+&";
      j[275] = ".A\u00029\u000e\nfGNml\u001f7\u0015Ve;Ho@\t7l\toH\u0002k\u0017Ai\u0004V";
      j[276] = "qWwB\u00163.RdW\nIƵ.2^\n,(Tm[\u001994";
      j[277] = "`#6F\u000f)!\"3\u00180ИZ a\u001cZ-;~2CP";
      j[278] = "< *D\u0007sj<0\u001c}cd*)M*29v}!Dlh%sD\u00132o94";
      j[279] = "\u0005rAXNQSn[\u00004JQiFZXx\u0007+\u001a\u0000\t/R%VRW\u0013X~MS4";
      j[280] = "5'VX*Ct&S\u0006\u0015Ш\u000f.VZuQa=\u0003\u0006m;";
      j[281] = "}\u00199ALa\u007f\u0015$\u0010.9{\u000f?\u001dB\u000b,Bg@.<yM5\u0006Ob*\u0012?zVe&C=\u0001\u001ecj\u0017_E\u0012ad\u000feKD;ms";
      j[282] = "s\u0012fH#\u001a%\u000e|\u0010Y\n+\u0018eA\u000e_{I=-6^8\u00128A+\bp\n";
      j[283] = "\u001dG\n5PMD\u0018\rwR#κ#\u0017$TIXBIw\u000bC$MG;\u0005@\u0018G\u001c \u0004#J\u0013\u0007$\t\u001f@H\u001c%j\u0019Z@\u000bs\u0004_\u0014E\u001aK";
      j[284] = "=\n\u001eq;dk\u0016\u0004)A\u007fi\u0011\u0019s-M>VB-q\u001a=RBo#tz\u0004ItA";
      j[285] = "yu\u001a.mQ/!O+9(.$F0?\u007f}t\u0012dS\u0011{+J/4\u00140;L/";
      j[286] = "\u0002'&Ik\u0018G\u007f|\u001dW\u001f\u001aurI\u0000HD%+\u0014W\bD(z\u0019>M\u001cr.";
      j[287] = "4hv;\u000e(btlct3`sq9\u0018\u000161-cHVc?a1\u0017jidz0t";
      j[288] = "I*Ksg\u0004K&V\"\u0005\\O<M/in\u0018q\u0015v\u0005P\u001b$N,e\t[<LHl\u0000F#I(5@^!-!<]A$Mx|EC@_4wUD'_3k_\",\u0010+=^\u0019*\u0013%u9HxK(oW[-\u00170\u0005";
      j[289] = "$\u000eJVexe\u000fO\bZi\u001e\u0016\u0019P;k!\u0017\u0002O&\u0000e\u0006\u0010S1?d\u001d\u000fNZ";
      j[290] = "P\u0017\u001dP\u0001\u0002\u0016Y\u0018A9\t\u0007\u0015\u001eKU;SVA\u0013\u0006l\n\u0006@FE\rTU\u001fL9";
      j[291] = "a%|P8E~\"<\nX\u000ei<\u000b\u000f\u0017\u000fc=*\u0005XJ8}>\u0015bDn'7i2Mb &\u0007!\u0018>8L";
      j[292] = "fz\"[6jc'2\u0001I?q\u001c\"\ns9qg$_2j";
      j[293] = "b~@\u001ep(q(\u0005\u0018\f2yxV\u0000a\u0015fhV\u0000m(g\u0014\u0005\u0002o39zCLj\"\u0001z\u000f\fc,=pT\u0017bOk,Y\u001cf!xy\u0005\u0004\f";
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
               var12 = D(864624840005299L, 0L);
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
               var23 = D(864624840005299L, 0L);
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
               var23 = D(864624840005299L, 0L);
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
         if (var8 != 'i' && var8 != 232 && var8 != 'P' && var8 != 'p') {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 186) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'z') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'i') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 232) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'P') {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_11FBA7" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
