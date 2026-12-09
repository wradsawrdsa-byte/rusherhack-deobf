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
import net.minecraft.class_3532;
import org.rusherhack.client.api.events.client.input.EventInputTick;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.events.player.EventTravel;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.objects.PlayerInput;
import org.rusherhack.client.impl.events.game.C_3EE415;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Module_1ECB3E extends ToggleableModule {
   private final BooleanSetting Ŷ;
   private float ւ;
   private final BooleanSetting τ;
   private PlayerInput ļ;
   public static Module_1ECB3E Ý;
   private final BooleanSetting γ;
   private int f;
   public final BooleanSetting ű;
   private static final long a = C_D10D50.a(2283299375636002149L, 4850403058221764791L, MethodHandles.lookup().lookupClass()).a(257800273158388L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final Object[] g = new Object[110];
   private static final String[] i = new String[110];

   @Subscribe
   private void о(EventPlayerUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_1ECB3E.a J
      // 003: ldc2_w 98043206637071
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -6236084775684320545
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
      // 018: ldc2_w -6233593744179980433
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: invokevirtual org/rusherhack/client/impl/Module_1ECB3E.ȩ ()Z
      // 021: aload 4
      // 023: ifnull 077
      // 026: ifne 057
      // 029: goto 039
      // 02c: ldc2_w -6234549720104014394
      // 02f: lload 2
      // 030: pop2
      // 031: pop2
      // 032: checkcast net/minecraft/class_151
      // 035: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 038: athrow
      // 039: aload 1
      // 03a: bipush 2
      // 03b: bipush 5
      // 03c: iand
      // 03d: bipush 1
      // 03e: dup
      // 03f: pop2
      // 040: ldc2_w -6233885414133267356
      // 043: lload 2
      // 044: pop2
      // 045: pop2
      // 046: putfield org/rusherhack/client/impl/Module_1ECB3E.f I
      // 049: return
      // 04a: ldc2_w -6234549720104014394
      // 04d: lload 2
      // 04e: pop2
      // 04f: pop2
      // 050: checkcast net/minecraft/class_151
      // 053: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 056: athrow
      // 057: ldc2_w -6235325952892976333
      // 05a: lload 2
      // 05b: pop2
      // 05c: pop2
      // 05d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 060: ldc2_w -6234757172272491209
      // 063: lload 2
      // 064: pop2
      // 065: pop2
      // 066: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 069: checkcast org/rusherhack/client/api/accessors/entity/IMixinLocalPlayer
      // 06c: ldc2_w -6235763161127803725
      // 06f: lload 2
      // 070: pop2
      // 071: pop2
      // 072: invokeinterface org/rusherhack/client/api/accessors/entity/IMixinLocalPlayer.invokeCanStartSprinting ()Z 1
      // 077: aload 4
      // 079: ifnull 0d3
      // 07c: ifeq 14e
      // 07f: goto 08f
      // 082: ldc2_w -6234549720104014394
      // 085: lload 2
      // 086: pop2
      // 087: pop2
      // 088: checkcast net/minecraft/class_151
      // 08b: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 08e: athrow
      // 08f: aload 1
      // 090: aload 4
      // 092: ifnull 14f
      // 095: goto 0a5
      // 098: ldc2_w -6234549720104014394
      // 09b: lload 2
      // 09c: pop2
      // 09d: pop2
      // 09e: checkcast net/minecraft/class_151
      // 0a1: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0a4: athrow
      // 0a5: ldc2_w -6235419924623031020
      // 0a8: lload 2
      // 0a9: pop2
      // 0aa: pop2
      // 0ab: getfield org/rusherhack/client/impl/Module_1ECB3E.Ŷ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0ae: ldc2_w -6241674536324468263
      // 0b1: lload 2
      // 0b2: pop2
      // 0b3: pop2
      // 0b4: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0b7: checkcast java/lang/Boolean
      // 0ba: ldc2_w -6241132844151341883
      // 0bd: lload 2
      // 0be: pop2
      // 0bf: pop2
      // 0c0: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0c3: goto 0d3
      // 0c6: ldc2_w -6234549720104014394
      // 0c9: lload 2
      // 0ca: pop2
      // 0cb: pop2
      // 0cc: checkcast net/minecraft/class_151
      // 0cf: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d2: athrow
      // 0d3: ifne 14e
      // 0d6: aload 1
      // 0d7: aload 4
      // 0d9: ifnull 14f
      // 0dc: goto 0ec
      // 0df: ldc2_w -6234549720104014394
      // 0e2: lload 2
      // 0e3: pop2
      // 0e4: pop2
      // 0e5: checkcast net/minecraft/class_151
      // 0e8: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0eb: athrow
      // 0ec: ldc2_w -6233328422614998560
      // 0ef: lload 2
      // 0f0: pop2
      // 0f1: pop2
      // 0f2: getfield org/rusherhack/client/impl/Module_1ECB3E.ű Lorg/rusherhack/core/setting/BooleanSetting;
      // 0f5: ldc2_w -6241674536324468263
      // 0f8: lload 2
      // 0f9: pop2
      // 0fa: pop2
      // 0fb: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0fe: checkcast java/lang/Boolean
      // 101: ldc2_w -6241132844151341883
      // 104: lload 2
      // 105: pop2
      // 106: pop2
      // 107: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 10a: ifeq 14e
      // 10d: goto 11d
      // 110: ldc2_w -6234549720104014394
      // 113: lload 2
      // 114: pop2
      // 115: pop2
      // 116: checkcast net/minecraft/class_151
      // 119: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 11c: athrow
      // 11d: ldc2_w -6235325952892976333
      // 120: lload 2
      // 121: pop2
      // 122: pop2
      // 123: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 126: ldc2_w -6234757172272491209
      // 129: lload 2
      // 12a: pop2
      // 12b: pop2
      // 12c: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 12f: bipush 5
      // 130: bipush 2
      // 131: ishr
      // 132: dup
      // 133: dup
      // 134: pop2
      // 135: ldc2_w -6241349778996012173
      // 138: lload 2
      // 139: pop2
      // 13a: pop2
      // 13b: invokevirtual net/minecraft/class_1309.method_5728 (Z)V
      // 13e: goto 14e
      // 141: ldc2_w -6234549720104014394
      // 144: lload 2
      // 145: pop2
      // 146: pop2
      // 147: checkcast net/minecraft/class_151
      // 14a: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 14d: athrow
      // 14e: aload 1
      // 14f: aload 4
      // 151: ifnull 284
      // 154: ldc2_w -6233969331402024637
      // 157: lload 2
      // 158: pop2
      // 159: pop2
      // 15a: getfield org/rusherhack/client/impl/Module_1ECB3E.ļ Lorg/rusherhack/client/api/utils/objects/PlayerInput;
      // 15d: ifnull 283
      // 160: goto 170
      // 163: ldc2_w -6234549720104014394
      // 166: lload 2
      // 167: pop2
      // 168: pop2
      // 169: checkcast net/minecraft/class_151
      // 16c: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 16f: athrow
      // 170: aload 1
      // 171: aload 4
      // 173: ifnull 284
      // 176: goto 186
      // 179: ldc2_w -6234549720104014394
      // 17c: lload 2
      // 17d: pop2
      // 17e: pop2
      // 17f: checkcast net/minecraft/class_151
      // 182: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 185: athrow
      // 186: ldc2_w -6233969331402024637
      // 189: lload 2
      // 18a: pop2
      // 18b: pop2
      // 18c: getfield org/rusherhack/client/impl/Module_1ECB3E.ļ Lorg/rusherhack/client/api/utils/objects/PlayerInput;
      // 18f: ldc2_w -6233470316234651721
      // 192: lload 2
      // 193: pop2
      // 194: pop2
      // 195: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput.hasHorizontalInput ()Z
      // 198: ifeq 283
      // 19b: goto 1ab
      // 19e: ldc2_w -6234549720104014394
      // 1a1: lload 2
      // 1a2: pop2
      // 1a3: pop2
      // 1a4: checkcast net/minecraft/class_151
      // 1a7: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1aa: athrow
      // 1ab: aload 1
      // 1ac: aload 4
      // 1ae: ifnull 268
      // 1b1: goto 1c1
      // 1b4: ldc2_w -6234549720104014394
      // 1b7: lload 2
      // 1b8: pop2
      // 1b9: pop2
      // 1ba: checkcast net/minecraft/class_151
      // 1bd: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1c0: athrow
      // 1c1: ldc2_w -6233328422614998560
      // 1c4: lload 2
      // 1c5: pop2
      // 1c6: pop2
      // 1c7: getfield org/rusherhack/client/impl/Module_1ECB3E.ű Lorg/rusherhack/core/setting/BooleanSetting;
      // 1ca: ldc2_w -6241674536324468263
      // 1cd: lload 2
      // 1ce: pop2
      // 1cf: pop2
      // 1d0: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1d3: checkcast java/lang/Boolean
      // 1d6: ldc2_w -6241132844151341883
      // 1d9: lload 2
      // 1da: pop2
      // 1db: pop2
      // 1dc: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 1df: ifeq 267
      // 1e2: goto 1f2
      // 1e5: ldc2_w -6234549720104014394
      // 1e8: lload 2
      // 1e9: pop2
      // 1ea: pop2
      // 1eb: checkcast net/minecraft/class_151
      // 1ee: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1f1: athrow
      // 1f2: aload 1
      // 1f3: aload 4
      // 1f5: ifnull 268
      // 1f8: goto 208
      // 1fb: ldc2_w -6234549720104014394
      // 1fe: lload 2
      // 1ff: pop2
      // 200: pop2
      // 201: checkcast net/minecraft/class_151
      // 204: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 207: athrow
      // 208: ldc2_w -6235419924623031020
      // 20b: lload 2
      // 20c: pop2
      // 20d: pop2
      // 20e: getfield org/rusherhack/client/impl/Module_1ECB3E.Ŷ Lorg/rusherhack/core/setting/BooleanSetting;
      // 211: ldc2_w -6241674536324468263
      // 214: lload 2
      // 215: pop2
      // 216: pop2
      // 217: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 21a: checkcast java/lang/Boolean
      // 21d: ldc2_w -6241132844151341883
      // 220: lload 2
      // 221: pop2
      // 222: pop2
      // 223: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 226: ifeq 267
      // 229: goto 239
      // 22c: ldc2_w -6234549720104014394
      // 22f: lload 2
      // 230: pop2
      // 231: pop2
      // 232: checkcast net/minecraft/class_151
      // 235: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 238: athrow
      // 239: aload 1
      // 23a: aload 0
      // 23b: dup_x1
      // 23c: ldc2_w -6234621158702320492
      // 23f: lload 2
      // 240: pop2
      // 241: pop2
      // 242: invokevirtual org/rusherhack/client/api/events/player/EventPlayerUpdate.getYaw ()F
      // 245: ldc2_w -6234904791442056745
      // 248: lload 2
      // 249: pop2
      // 24a: pop2
      // 24b: invokevirtual org/rusherhack/client/impl/Module_1ECB3E.ų (F)F
      // 24e: ldc2_w -6235950270377256938
      // 251: lload 2
      // 252: pop2
      // 253: pop2
      // 254: invokevirtual org/rusherhack/client/api/events/player/EventPlayerUpdate.setYaw (F)V
      // 257: goto 267
      // 25a: ldc2_w -6234549720104014394
      // 25d: lload 2
      // 25e: pop2
      // 25f: pop2
      // 260: checkcast net/minecraft/class_151
      // 263: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 266: athrow
      // 267: aload 1
      // 268: dup
      // 269: ldc2_w -6233885414133267356
      // 26c: lload 2
      // 26d: pop2
      // 26e: pop2
      // 26f: getfield org/rusherhack/client/impl/Module_1ECB3E.f I
      // 272: bipush 5
      // 273: bipush 2
      // 274: ishr
      // 275: dup
      // 276: dup
      // 277: pop2
      // 278: iadd
      // 279: ldc2_w -6233885414133267356
      // 27c: lload 2
      // 27d: pop2
      // 27e: pop2
      // 27f: putfield org/rusherhack/client/impl/Module_1ECB3E.f I
      // 282: return
      // 283: aload 1
      // 284: bipush 3
      // 285: bipush 2
      // 286: ishr
      // 287: bipush 1
      // 288: dup
      // 289: pop2
      // 28a: ldc2_w -6233885414133267356
      // 28d: lload 2
      // 28e: pop2
      // 28f: pop2
      // 290: putfield org/rusherhack/client/impl/Module_1ECB3E.f I
      // 293: return
   }

   public boolean ȩ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_1ECB3E.a J
      // 003: ldc2_w 77383345370271
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w 5468749446232911951
      // 00b: lload 1
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 011: astore 3
      // 012: ldc2_w 5469537491982000547
      // 015: lload 1
      // 016: pop2
      // 017: pop2
      // 018: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 01b: ldc2_w 5470094712690964391
      // 01e: lload 1
      // 01f: invokedynamic Ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_1ECB3E.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 024: ifnonnull 03b
      // 027: bipush 3
      // 028: bipush 3
      // 029: ixor
      // 02a: bipush 1
      // 02b: dup
      // 02c: pop2
      // 02d: ireturn
      // 02e: ldc2_w 5470309240826400598
      // 031: lload 1
      // 032: pop2
      // 033: pop2
      // 034: checkcast net/minecraft/class_151
      // 037: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 03a: athrow
      // 03b: ldc2_w 5471742988456980516
      // 03e: lload 1
      // 03f: pop2
      // 040: pop2
      // 041: getstatic org/rusherhack/client/џ.π Lorg/rusherhack/client/џ;
      // 044: ldc2_w 5472960770124575063
      // 047: lload 1
      // 048: invokedynamic î (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_89894F; bsm=org/rusherhack/client/impl/Module_1ECB3E.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04d: ldc2_w 5471635570217611135
      // 050: lload 1
      // 051: pop2
      // 052: pop2
      // 053: invokevirtual org/rusherhack/client/impl/C_89894F.Ί ()Z
      // 056: aload 3
      // 057: ifnull 1c2
      // 05a: ifne 1be
      // 05d: goto 06d
      // 060: ldc2_w 5470309240826400598
      // 063: lload 1
      // 064: pop2
      // 065: pop2
      // 066: checkcast net/minecraft/class_151
      // 069: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 06c: athrow
      // 06d: ldc2_w 5469537491982000547
      // 070: lload 1
      // 071: pop2
      // 072: pop2
      // 073: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 076: ldc2_w 5470094712690964391
      // 079: lload 1
      // 07a: invokedynamic Ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_1ECB3E.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07f: ldc2_w 5473790766029361765
      // 082: lload 1
      // 083: invokedynamic î (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_1ECB3E.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 088: aload 3
      // 089: ifnull 1c2
      // 08c: goto 09c
      // 08f: ldc2_w 5470309240826400598
      // 092: lload 1
      // 093: pop2
      // 094: pop2
      // 095: checkcast net/minecraft/class_151
      // 098: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 09b: athrow
      // 09c: ifne 1be
      // 09f: goto 0af
      // 0a2: ldc2_w 5470309240826400598
      // 0a5: lload 1
      // 0a6: pop2
      // 0a7: pop2
      // 0a8: checkcast net/minecraft/class_151
      // 0ab: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ae: athrow
      // 0af: ldc2_w 5471043865560388727
      // 0b2: lload 1
      // 0b3: pop2
      // 0b4: pop2
      // 0b5: invokestatic org/rusherhack/client/impl/Module_E15C8D.ӓ ()Z
      // 0b8: aload 3
      // 0b9: ifnull 1c2
      // 0bc: goto 0cc
      // 0bf: ldc2_w 5470309240826400598
      // 0c2: lload 1
      // 0c3: pop2
      // 0c4: pop2
      // 0c5: checkcast net/minecraft/class_151
      // 0c8: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0cb: athrow
      // 0cc: ifne 1be
      // 0cf: goto 0df
      // 0d2: ldc2_w 5470309240826400598
      // 0d5: lload 1
      // 0d6: pop2
      // 0d7: pop2
      // 0d8: checkcast net/minecraft/class_151
      // 0db: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0de: athrow
      // 0df: aload 0
      // 0e0: ldc2_w 5469821030502020428
      // 0e3: lload 1
      // 0e4: pop2
      // 0e5: pop2
      // 0e6: getfield org/rusherhack/client/impl/Module_1ECB3E.γ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0e9: ldc2_w 5472156527526253385
      // 0ec: lload 1
      // 0ed: pop2
      // 0ee: pop2
      // 0ef: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0f2: checkcast java/lang/Boolean
      // 0f5: ldc2_w 5472742112117857877
      // 0f8: lload 1
      // 0f9: pop2
      // 0fa: pop2
      // 0fb: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0fe: aload 3
      // 0ff: ifnull 1bd
      // 102: goto 112
      // 105: ldc2_w 5470309240826400598
      // 108: lload 1
      // 109: pop2
      // 10a: pop2
      // 10b: checkcast net/minecraft/class_151
      // 10e: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 111: athrow
      // 112: ifne 1a9
      // 115: goto 125
      // 118: ldc2_w 5470309240826400598
      // 11b: lload 1
      // 11c: pop2
      // 11d: pop2
      // 11e: checkcast net/minecraft/class_151
      // 121: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 124: athrow
      // 125: ldc2_w 5469537491982000547
      // 128: lload 1
      // 129: pop2
      // 12a: pop2
      // 12b: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 12e: ldc2_w 5470094712690964391
      // 131: lload 1
      // 132: invokedynamic Ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_1ECB3E.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 137: ldc2_w 5470002729816613318
      // 13a: lload 1
      // 13b: invokedynamic î (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_1ECB3E.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 140: aload 3
      // 141: ifnull 1c2
      // 144: goto 154
      // 147: ldc2_w 5470309240826400598
      // 14a: lload 1
      // 14b: pop2
      // 14c: pop2
      // 14d: checkcast net/minecraft/class_151
      // 150: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 153: athrow
      // 154: ifne 1be
      // 157: goto 167
      // 15a: ldc2_w 5470309240826400598
      // 15d: lload 1
      // 15e: pop2
      // 15f: pop2
      // 160: checkcast net/minecraft/class_151
      // 163: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 166: athrow
      // 167: ldc2_w 5469537491982000547
      // 16a: lload 1
      // 16b: pop2
      // 16c: pop2
      // 16d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 170: ldc2_w 5470094712690964391
      // 173: lload 1
      // 174: invokedynamic Ê (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_1ECB3E.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 179: ldc2_w 5469745625444888732
      // 17c: lload 1
      // 17d: invokedynamic î (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_1ECB3E.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 182: aload 3
      // 183: ifnull 1c2
      // 186: goto 196
      // 189: ldc2_w 5470309240826400598
      // 18c: lload 1
      // 18d: pop2
      // 18e: pop2
      // 18f: checkcast net/minecraft/class_151
      // 192: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 195: athrow
      // 196: ifne 1be
      // 199: goto 1a9
      // 19c: ldc2_w 5470309240826400598
      // 19f: lload 1
      // 1a0: pop2
      // 1a1: pop2
      // 1a2: checkcast net/minecraft/class_151
      // 1a5: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1a8: athrow
      // 1a9: bipush 1
      // 1aa: dup
      // 1ab: dup
      // 1ac: pop2
      // 1ad: goto 1bd
      // 1b0: ldc2_w 5470309240826400598
      // 1b3: lload 1
      // 1b4: pop2
      // 1b5: pop2
      // 1b6: checkcast net/minecraft/class_151
      // 1b9: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1bc: athrow
      // 1bd: ireturn
      // 1be: bipush 0
      // 1bf: bipush 1
      // 1c0: dup
      // 1c1: pop2
      // 1c2: ireturn
   }

   public boolean Լ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_1ECB3E.a J
      // 003: ldc2_w 73119077690564
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w 6034790811248011284
      // 00b: lload 1
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 011: astore 3
      // 012: aload 0
      // 013: ldc2_w 6032228856946617764
      // 016: lload 1
      // 017: pop2
      // 018: pop2
      // 019: invokevirtual org/rusherhack/client/impl/Module_1ECB3E.ȩ ()Z
      // 01c: aload 3
      // 01d: ifnull 059
      // 020: ifne 047
      // 023: goto 033
      // 026: ldc2_w 6030730727230248717
      // 029: lload 1
      // 02a: pop2
      // 02b: pop2
      // 02c: checkcast net/minecraft/class_151
      // 02f: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 032: athrow
      // 033: bipush 2
      // 034: bipush 5
      // 035: iand
      // 036: bipush 1
      // 037: dup
      // 038: pop2
      // 039: ireturn
      // 03a: ldc2_w 6030730727230248717
      // 03d: lload 1
      // 03e: pop2
      // 03f: pop2
      // 040: checkcast net/minecraft/class_151
      // 043: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 046: athrow
      // 047: ldc2_w 6033699597460218091
      // 04a: lload 1
      // 04b: pop2
      // 04c: pop2
      // 04d: invokestatic org/rusherhack/client/api/utils/PlayerUtils.getInput ()Lorg/rusherhack/client/api/utils/objects/PlayerInput;
      // 050: ldc2_w 6031824502059679100
      // 053: lload 1
      // 054: pop2
      // 055: pop2
      // 056: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput.hasHorizontalInput ()Z
      // 059: aload 3
      // 05a: ifnull 106
      // 05d: ifeq 102
      // 060: goto 070
      // 063: ldc2_w 6030730727230248717
      // 066: lload 1
      // 067: pop2
      // 068: pop2
      // 069: checkcast net/minecraft/class_151
      // 06c: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 06f: athrow
      // 070: aload 0
      // 071: ldc2_w 6033782496524795871
      // 074: lload 1
      // 075: pop2
      // 076: pop2
      // 077: getfield org/rusherhack/client/impl/Module_1ECB3E.Ŷ Lorg/rusherhack/core/setting/BooleanSetting;
      // 07a: ldc2_w 6028637369368873746
      // 07d: lload 1
      // 07e: pop2
      // 07f: pop2
      // 080: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 083: checkcast java/lang/Boolean
      // 086: ldc2_w 6028086887127844366
      // 089: lload 1
      // 08a: pop2
      // 08b: pop2
      // 08c: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 08f: aload 3
      // 090: ifnull 101
      // 093: goto 0a3
      // 096: ldc2_w 6030730727230248717
      // 099: lload 1
      // 09a: pop2
      // 09b: pop2
      // 09c: checkcast net/minecraft/class_151
      // 09f: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0a2: athrow
      // 0a3: ifeq 0ed
      // 0a6: goto 0b6
      // 0a9: ldc2_w 6030730727230248717
      // 0ac: lload 1
      // 0ad: pop2
      // 0ae: pop2
      // 0af: checkcast net/minecraft/class_151
      // 0b2: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b5: athrow
      // 0b6: aload 0
      // 0b7: ldc2_w 6032520666891091631
      // 0ba: lload 1
      // 0bb: pop2
      // 0bc: pop2
      // 0bd: getfield org/rusherhack/client/impl/Module_1ECB3E.f I
      // 0c0: bipush 3
      // 0c1: bipush 1
      // 0c2: ishr
      // 0c3: dup
      // 0c4: dup
      // 0c5: pop2
      // 0c6: aload 3
      // 0c7: ifnull 104
      // 0ca: goto 0da
      // 0cd: ldc2_w 6030730727230248717
      // 0d0: lload 1
      // 0d1: pop2
      // 0d2: pop2
      // 0d3: checkcast net/minecraft/class_151
      // 0d6: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d9: athrow
      // 0da: if_icmple 102
      // 0dd: goto 0ed
      // 0e0: ldc2_w 6030730727230248717
      // 0e3: lload 1
      // 0e4: pop2
      // 0e5: pop2
      // 0e6: checkcast net/minecraft/class_151
      // 0e9: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ec: athrow
      // 0ed: bipush 1
      // 0ee: dup
      // 0ef: dup
      // 0f0: pop2
      // 0f1: goto 101
      // 0f4: ldc2_w 6030730727230248717
      // 0f7: lload 1
      // 0f8: pop2
      // 0f9: pop2
      // 0fa: checkcast net/minecraft/class_151
      // 0fd: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 100: athrow
      // 101: ireturn
      // 102: bipush 0
      // 103: bipush 1
      // 104: dup
      // 105: pop2
      // 106: ireturn
   }

   @Subscribe
   private void ύ(C_3EE415 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_1ECB3E.a J
      // 003: ldc2_w 28455283019291
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -1053638740052473141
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
      // 018: ldc2_w -1051147072892940421
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: invokevirtual org/rusherhack/client/impl/Module_1ECB3E.ȩ ()Z
      // 021: aload 4
      // 023: ifnull 062
      // 026: ifne 03a
      // 029: goto 039
      // 02c: ldc2_w -1049850235406764590
      // 02f: lload 2
      // 030: pop2
      // 031: pop2
      // 032: checkcast net/minecraft/class_151
      // 035: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 038: athrow
      // 039: return
      // 03a: aload 0
      // 03b: ldc2_w -1049758787621513140
      // 03e: lload 2
      // 03f: pop2
      // 040: pop2
      // 041: invokevirtual org/rusherhack/client/impl/events/game/C_B136F3.Ŷ ()Lnet/minecraft/class_304;
      // 044: ldc2_w -1052737446250144985
      // 047: lload 2
      // 048: pop2
      // 049: pop2
      // 04a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 04d: ldc2_w -1053752037996549874
      // 050: lload 2
      // 051: pop2
      // 052: pop2
      // 053: getfield net/minecraft/class_310.field_1690 Lnet/minecraft/class_315;
      // 056: ldc2_w -1048036001633030594
      // 059: lload 2
      // 05a: pop2
      // 05b: pop2
      // 05c: getfield net/minecraft/class_315.field_1867 Lnet/minecraft/class_304;
      // 05f: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 062: aload 4
      // 064: ifnull 150
      // 067: ifeq 128
      // 06a: goto 07a
      // 06d: ldc2_w -1049850235406764590
      // 070: lload 2
      // 071: pop2
      // 072: pop2
      // 073: checkcast net/minecraft/class_151
      // 076: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 079: athrow
      // 07a: aload 1
      // 07b: ldc2_w -1050882318179780108
      // 07e: lload 2
      // 07f: pop2
      // 080: pop2
      // 081: getfield org/rusherhack/client/impl/Module_1ECB3E.ű Lorg/rusherhack/core/setting/BooleanSetting;
      // 084: ldc2_w -1047827030461175347
      // 087: lload 2
      // 088: pop2
      // 089: pop2
      // 08a: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 08d: checkcast java/lang/Boolean
      // 090: ldc2_w -1047286522205854511
      // 093: lload 2
      // 094: pop2
      // 095: pop2
      // 096: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 099: aload 4
      // 09b: ifnull 0f0
      // 09e: goto 0ae
      // 0a1: ldc2_w -1049850235406764590
      // 0a4: lload 2
      // 0a5: pop2
      // 0a6: pop2
      // 0a7: checkcast net/minecraft/class_151
      // 0aa: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ad: athrow
      // 0ae: ifeq 108
      // 0b1: goto 0c1
      // 0b4: ldc2_w -1049850235406764590
      // 0b7: lload 2
      // 0b8: pop2
      // 0b9: pop2
      // 0ba: checkcast net/minecraft/class_151
      // 0bd: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c0: athrow
      // 0c1: aload 1
      // 0c2: ldc2_w -1052973323698578176
      // 0c5: lload 2
      // 0c6: pop2
      // 0c7: pop2
      // 0c8: getfield org/rusherhack/client/impl/Module_1ECB3E.Ŷ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0cb: ldc2_w -1047827030461175347
      // 0ce: lload 2
      // 0cf: pop2
      // 0d0: pop2
      // 0d1: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0d4: checkcast java/lang/Boolean
      // 0d7: ldc2_w -1047286522205854511
      // 0da: lload 2
      // 0db: pop2
      // 0dc: pop2
      // 0dd: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0e0: goto 0f0
      // 0e3: ldc2_w -1049850235406764590
      // 0e6: lload 2
      // 0e7: pop2
      // 0e8: pop2
      // 0e9: checkcast net/minecraft/class_151
      // 0ec: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ef: athrow
      // 0f0: aload 4
      // 0f2: ifnull 150
      // 0f5: ifeq 128
      // 0f8: goto 108
      // 0fb: ldc2_w -1049850235406764590
      // 0fe: lload 2
      // 0ff: pop2
      // 100: pop2
      // 101: checkcast net/minecraft/class_151
      // 104: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 107: athrow
      // 108: aload 0
      // 109: bipush 2
      // 10a: bipush 3
      // 10b: ixor
      // 10c: dup
      // 10d: dup
      // 10e: pop2
      // 10f: ldc2_w -1049635842218725425
      // 112: lload 2
      // 113: pop2
      // 114: pop2
      // 115: invokevirtual org/rusherhack/client/impl/events/game/C_3EE415.Ļ (Z)V
      // 118: goto 128
      // 11b: ldc2_w -1049850235406764590
      // 11e: lload 2
      // 11f: pop2
      // 120: pop2
      // 121: checkcast net/minecraft/class_151
      // 124: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 127: athrow
      // 128: aload 0
      // 129: ldc2_w -1049758787621513140
      // 12c: lload 2
      // 12d: pop2
      // 12e: pop2
      // 12f: invokevirtual org/rusherhack/client/impl/events/game/C_B136F3.Ŷ ()Lnet/minecraft/class_304;
      // 132: ldc2_w -1052737446250144985
      // 135: lload 2
      // 136: pop2
      // 137: pop2
      // 138: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 13b: ldc2_w -1053752037996549874
      // 13e: lload 2
      // 13f: pop2
      // 140: pop2
      // 141: getfield net/minecraft/class_310.field_1690 Lnet/minecraft/class_315;
      // 144: ldc2_w -1047420894705887753
      // 147: lload 2
      // 148: pop2
      // 149: pop2
      // 14a: getfield net/minecraft/class_315.field_1903 Lnet/minecraft/class_304;
      // 14d: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 150: aload 4
      // 152: ifnull 197
      // 155: ifeq 2a7
      // 158: goto 168
      // 15b: ldc2_w -1049850235406764590
      // 15e: lload 2
      // 15f: pop2
      // 160: pop2
      // 161: checkcast net/minecraft/class_151
      // 164: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 167: athrow
      // 168: aload 1
      // 169: ldc2_w -1053474539669790634
      // 16c: lload 2
      // 16d: pop2
      // 16e: pop2
      // 16f: getfield org/rusherhack/client/impl/Module_1ECB3E.τ Lorg/rusherhack/core/setting/BooleanSetting;
      // 172: ldc2_w -1047827030461175347
      // 175: lload 2
      // 176: pop2
      // 177: pop2
      // 178: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 17b: checkcast java/lang/Boolean
      // 17e: ldc2_w -1047286522205854511
      // 181: lload 2
      // 182: pop2
      // 183: pop2
      // 184: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 187: goto 197
      // 18a: ldc2_w -1049850235406764590
      // 18d: lload 2
      // 18e: pop2
      // 18f: pop2
      // 190: checkcast net/minecraft/class_151
      // 193: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 196: athrow
      // 197: aload 4
      // 199: ifnull 1da
      // 19c: ifeq 2a7
      // 19f: goto 1af
      // 1a2: ldc2_w -1049850235406764590
      // 1a5: lload 2
      // 1a6: pop2
      // 1a7: pop2
      // 1a8: checkcast net/minecraft/class_151
      // 1ab: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1ae: athrow
      // 1af: ldc2_w -1052737446250144985
      // 1b2: lload 2
      // 1b3: pop2
      // 1b4: pop2
      // 1b5: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1b8: ldc2_w -1049917431156749021
      // 1bb: lload 2
      // 1bc: pop2
      // 1bd: pop2
      // 1be: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 1c1: ldc2_w -1047990218894909758
      // 1c4: lload 2
      // 1c5: pop2
      // 1c6: pop2
      // 1c7: invokevirtual net/minecraft/class_1297.method_24828 ()Z
      // 1ca: goto 1da
      // 1cd: ldc2_w -1049850235406764590
      // 1d0: lload 2
      // 1d1: pop2
      // 1d2: pop2
      // 1d3: checkcast net/minecraft/class_151
      // 1d6: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1d9: athrow
      // 1da: aload 4
      // 1dc: ifnull 214
      // 1df: ifeq 2a7
      // 1e2: goto 1f2
      // 1e5: ldc2_w -1049850235406764590
      // 1e8: lload 2
      // 1e9: pop2
      // 1ea: pop2
      // 1eb: checkcast net/minecraft/class_151
      // 1ee: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1f1: athrow
      // 1f2: ldc2_w -1052898167396826572
      // 1f5: lload 2
      // 1f6: pop2
      // 1f7: pop2
      // 1f8: invokestatic org/rusherhack/client/api/utils/PlayerUtils.getInput ()Lorg/rusherhack/client/api/utils/objects/PlayerInput;
      // 1fb: ldc2_w -1051024212301701213
      // 1fe: lload 2
      // 1ff: pop2
      // 200: pop2
      // 201: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput.hasHorizontalInput ()Z
      // 204: goto 214
      // 207: ldc2_w -1049850235406764590
      // 20a: lload 2
      // 20b: pop2
      // 20c: pop2
      // 20d: checkcast net/minecraft/class_151
      // 210: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 213: athrow
      // 214: aload 4
      // 216: ifnull 280
      // 219: ifne 266
      // 21c: goto 22c
      // 21f: ldc2_w -1049850235406764590
      // 222: lload 2
      // 223: pop2
      // 224: pop2
      // 225: checkcast net/minecraft/class_151
      // 228: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 22b: athrow
      // 22c: ldc2_w -1047558857027384665
      // 22f: lload 2
      // 230: pop2
      // 231: pop2
      // 232: getstatic org/rusherhack/client/impl/Module_940F2C.Б Lorg/rusherhack/client/impl/Module_940F2C;
      // 235: ldc2_w -1050296008310257937
      // 238: lload 2
      // 239: pop2
      // 23a: pop2
      // 23b: invokevirtual org/rusherhack/client/impl/Module_940F2C.ǥ ()Z
      // 23e: aload 4
      // 240: ifnull 280
      // 243: goto 253
      // 246: ldc2_w -1049850235406764590
      // 249: lload 2
      // 24a: pop2
      // 24b: pop2
      // 24c: checkcast net/minecraft/class_151
      // 24f: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 252: athrow
      // 253: ifeq 2a7
      // 256: goto 266
      // 259: ldc2_w -1049850235406764590
      // 25c: lload 2
      // 25d: pop2
      // 25e: pop2
      // 25f: checkcast net/minecraft/class_151
      // 262: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 265: athrow
      // 266: aload 1
      // 267: ldc2_w -1051437729636590480
      // 26a: lload 2
      // 26b: pop2
      // 26c: pop2
      // 26d: getfield org/rusherhack/client/impl/Module_1ECB3E.f I
      // 270: goto 280
      // 273: ldc2_w -1049850235406764590
      // 276: lload 2
      // 277: pop2
      // 278: pop2
      // 279: checkcast net/minecraft/class_151
      // 27c: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 27f: athrow
      // 280: bipush 2
      // 281: bipush 1
      // 282: dup
      // 283: pop2
      // 284: if_icmple 2a7
      // 287: aload 0
      // 288: bipush 3
      // 289: bipush 1
      // 28a: ishr
      // 28b: dup
      // 28c: dup
      // 28d: pop2
      // 28e: ldc2_w -1049635842218725425
      // 291: lload 2
      // 292: pop2
      // 293: pop2
      // 294: invokevirtual org/rusherhack/client/impl/events/game/C_3EE415.Ļ (Z)V
      // 297: goto 2a7
      // 29a: ldc2_w -1049850235406764590
      // 29d: lload 2
      // 29e: pop2
      // 29f: pop2
      // 2a0: checkcast net/minecraft/class_151
      // 2a3: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2a6: athrow
      // 2a7: return
   }

   @Subscribe
   private void ԟ(EventInputTick param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_1ECB3E.a J
      // 003: ldc2_w 62946817361705
      // 006: lxor
      // 007: lstore 2
      // 008: aload 0
      // 009: aload 1
      // 00a: astore 0
      // 00b: astore 1
      // 00c: ldc2_w -553210499686464519
      // 00f: lload 2
      // 010: pop2
      // 011: pop2
      // 012: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 015: aload 0
      // 016: ldc2_w -551436165317637042
      // 019: lload 2
      // 01a: pop2
      // 01b: pop2
      // 01c: invokevirtual org/rusherhack/client/api/events/client/input/EventInputTick.getInput ()Lorg/rusherhack/client/api/utils/objects/PlayerInput$Builder;
      // 01f: astore 0
      // 020: astore 4
      // 022: aload 1
      // 023: aload 0
      // 024: dup_x1
      // 025: ldc2_w -552938085007706388
      // 028: lload 2
      // 029: pop2
      // 02a: pop2
      // 02b: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput$Builder.build ()Lorg/rusherhack/client/api/utils/objects/PlayerInput;
      // 02e: ldc2_w -551095051109070747
      // 031: lload 2
      // 032: pop2
      // 033: pop2
      // 034: putfield org/rusherhack/client/impl/Module_1ECB3E.ļ Lorg/rusherhack/client/api/utils/objects/PlayerInput;
      // 037: ldc2_w -551364764667901151
      // 03a: lload 2
      // 03b: pop2
      // 03c: pop2
      // 03d: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput$Builder.forward ()Z
      // 040: aload 4
      // 042: ifnull 102
      // 045: ifne 0ee
      // 048: goto 058
      // 04b: ldc2_w -550549544203371296
      // 04e: lload 2
      // 04f: pop2
      // 050: pop2
      // 051: checkcast net/minecraft/class_151
      // 054: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 057: athrow
      // 058: aload 0
      // 059: ldc2_w -556651205754657523
      // 05c: lload 2
      // 05d: pop2
      // 05e: pop2
      // 05f: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput$Builder.backwards ()Z
      // 062: aload 4
      // 064: ifnull 102
      // 067: goto 077
      // 06a: ldc2_w -550549544203371296
      // 06d: lload 2
      // 06e: pop2
      // 06f: pop2
      // 070: checkcast net/minecraft/class_151
      // 073: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 076: athrow
      // 077: ifne 0ee
      // 07a: goto 08a
      // 07d: ldc2_w -550549544203371296
      // 080: lload 2
      // 081: pop2
      // 082: pop2
      // 083: checkcast net/minecraft/class_151
      // 086: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 089: athrow
      // 08a: aload 0
      // 08b: ldc2_w -551219149299273456
      // 08e: lload 2
      // 08f: pop2
      // 090: pop2
      // 091: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput$Builder.left ()Z
      // 094: aload 4
      // 096: ifnull 102
      // 099: goto 0a9
      // 09c: ldc2_w -550549544203371296
      // 09f: lload 2
      // 0a0: pop2
      // 0a1: pop2
      // 0a2: checkcast net/minecraft/class_151
      // 0a5: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0a8: athrow
      // 0a9: ifne 0ee
      // 0ac: goto 0bc
      // 0af: ldc2_w -550549544203371296
      // 0b2: lload 2
      // 0b3: pop2
      // 0b4: pop2
      // 0b5: checkcast net/minecraft/class_151
      // 0b8: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0bb: athrow
      // 0bc: aload 0
      // 0bd: ldc2_w -550870938440381768
      // 0c0: lload 2
      // 0c1: pop2
      // 0c2: pop2
      // 0c3: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput$Builder.right ()Z
      // 0c6: aload 4
      // 0c8: ifnull 106
      // 0cb: goto 0db
      // 0ce: ldc2_w -550549544203371296
      // 0d1: lload 2
      // 0d2: pop2
      // 0d3: pop2
      // 0d4: checkcast net/minecraft/class_151
      // 0d7: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0da: athrow
      // 0db: ifeq 105
      // 0de: goto 0ee
      // 0e1: ldc2_w -550549544203371296
      // 0e4: lload 2
      // 0e5: pop2
      // 0e6: pop2
      // 0e7: checkcast net/minecraft/class_151
      // 0ea: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ed: athrow
      // 0ee: bipush 1
      // 0ef: dup
      // 0f0: dup
      // 0f1: pop2
      // 0f2: goto 102
      // 0f5: ldc2_w -550549544203371296
      // 0f8: lload 2
      // 0f9: pop2
      // 0fa: pop2
      // 0fb: checkcast net/minecraft/class_151
      // 0fe: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 101: athrow
      // 102: goto 109
      // 105: bipush 0
      // 106: bipush 1
      // 107: dup
      // 108: pop2
      // 109: istore 5
      // 10b: aload 1
      // 10c: ldc2_w -551509776431927098
      // 10f: lload 2
      // 110: pop2
      // 111: pop2
      // 112: getfield org/rusherhack/client/impl/Module_1ECB3E.ű Lorg/rusherhack/core/setting/BooleanSetting;
      // 115: ldc2_w -556337487288065793
      // 118: lload 2
      // 119: pop2
      // 11a: pop2
      // 11b: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 11e: checkcast java/lang/Boolean
      // 121: ldc2_w -556921699453063709
      // 124: lload 2
      // 125: pop2
      // 126: pop2
      // 127: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 12a: aload 4
      // 12c: ifnull 171
      // 12f: ifeq 22f
      // 132: goto 142
      // 135: ldc2_w -550549544203371296
      // 138: lload 2
      // 139: pop2
      // 13a: pop2
      // 13b: checkcast net/minecraft/class_151
      // 13e: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 141: athrow
      // 142: aload 1
      // 143: ldc2_w -553601312935979982
      // 146: lload 2
      // 147: pop2
      // 148: pop2
      // 149: getfield org/rusherhack/client/impl/Module_1ECB3E.Ŷ Lorg/rusherhack/core/setting/BooleanSetting;
      // 14c: ldc2_w -556337487288065793
      // 14f: lload 2
      // 150: pop2
      // 151: pop2
      // 152: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 155: checkcast java/lang/Boolean
      // 158: ldc2_w -556921699453063709
      // 15b: lload 2
      // 15c: pop2
      // 15d: pop2
      // 15e: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 161: goto 171
      // 164: ldc2_w -550549544203371296
      // 167: lload 2
      // 168: pop2
      // 169: pop2
      // 16a: checkcast net/minecraft/class_151
      // 16d: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 170: athrow
      // 171: aload 4
      // 173: ifnull 18b
      // 176: ifeq 22f
      // 179: goto 189
      // 17c: ldc2_w -550549544203371296
      // 17f: lload 2
      // 180: pop2
      // 181: pop2
      // 182: checkcast net/minecraft/class_151
      // 185: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 188: athrow
      // 189: iload 5
      // 18b: aload 4
      // 18d: ifnull 1bd
      // 190: ifeq 22f
      // 193: goto 1a3
      // 196: ldc2_w -550549544203371296
      // 199: lload 2
      // 19a: pop2
      // 19b: pop2
      // 19c: checkcast net/minecraft/class_151
      // 19f: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1a2: athrow
      // 1a3: aload 1
      // 1a4: ldc2_w -550649095140719031
      // 1a7: lload 2
      // 1a8: pop2
      // 1a9: pop2
      // 1aa: invokevirtual org/rusherhack/client/impl/Module_1ECB3E.ȩ ()Z
      // 1ad: goto 1bd
      // 1b0: ldc2_w -550549544203371296
      // 1b3: lload 2
      // 1b4: pop2
      // 1b5: pop2
      // 1b6: checkcast net/minecraft/class_151
      // 1b9: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1bc: athrow
      // 1bd: ifeq 22f
      // 1c0: aload 0
      // 1c1: bipush 2
      // 1c2: bipush 3
      // 1c3: ixor
      // 1c4: aload 1
      // 1c5: dup
      // 1c6: dup_x1
      // 1c7: ldc2_w -551095051109070747
      // 1ca: lload 2
      // 1cb: pop2
      // 1cc: pop2
      // 1cd: getfield org/rusherhack/client/impl/Module_1ECB3E.ļ Lorg/rusherhack/client/api/utils/objects/PlayerInput;
      // 1d0: ldc2_w -556241635077111608
      // 1d3: lload 2
      // 1d4: pop2
      // 1d5: pop2
      // 1d6: checkcast org/rusherhack/client/api/utils/objects/PlayerInput
      // 1d9: invokevirtual org/rusherhack/client/impl/Module_1ECB3E.Ӫ (Lorg/rusherhack/client/api/utils/objects/PlayerInput;)F
      // 1dc: ldc2_w -558355132618414216
      // 1df: lload 2
      // 1e0: pop2
      // 1e1: pop2
      // 1e2: putfield org/rusherhack/client/impl/Module_1ECB3E.ւ F
      // 1e5: bipush 1
      // 1e6: dup
      // 1e7: pop2
      // 1e8: ldc2_w -550057869338503846
      // 1eb: lload 2
      // 1ec: pop2
      // 1ed: pop2
      // 1ee: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput$Builder.forward (Z)Lorg/rusherhack/client/api/utils/objects/PlayerInput$Builder;
      // 1f1: bipush 3
      // 1f2: bipush 2
      // 1f3: ishr
      // 1f4: bipush 1
      // 1f5: dup
      // 1f6: pop2
      // 1f7: ldc2_w -553141346416142851
      // 1fa: lload 2
      // 1fb: pop2
      // 1fc: pop2
      // 1fd: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput$Builder.backwards (Z)Lorg/rusherhack/client/api/utils/objects/PlayerInput$Builder;
      // 200: bipush 3
      // 201: bipush 4
      // 202: iand
      // 203: bipush 1
      // 204: dup
      // 205: pop2
      // 206: ldc2_w -552845910825191046
      // 209: lload 2
      // 20a: pop2
      // 20b: pop2
      // 20c: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput$Builder.left (Z)Lorg/rusherhack/client/api/utils/objects/PlayerInput$Builder;
      // 20f: bipush 2
      // 210: bipush 5
      // 211: iand
      // 212: bipush 1
      // 213: dup
      // 214: pop2
      // 215: ldc2_w -558202414235166644
      // 218: lload 2
      // 219: pop2
      // 21a: pop2
      // 21b: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput$Builder.right (Z)Lorg/rusherhack/client/api/utils/objects/PlayerInput$Builder;
      // 21e: pop
      // 21f: goto 22f
      // 222: ldc2_w -550549544203371296
      // 225: lload 2
      // 226: pop2
      // 227: pop2
      // 228: checkcast net/minecraft/class_151
      // 22b: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 22e: athrow
      // 22f: return
   }

   public Module_1ECB3E() {
      long var1 = a ^ 127749177666555L;
      int var10003 = 3 >> 2;
      short var10008 = 29266;
      long var10009 = 628241367891484574L ^ var1;
      short var24 = 22306;
      long var10010 = 7169038313668492010L ^ var1;
      var10010 = 6094009008508685831L;
      super("Sprint", "Automatically sprint", ModuleCategory.MOVEMENT);
      short var33 = 15015;
      long var10011 = 7101860504873457513L ^ var1;
      var10011 = 6091708634272506457L;
      int var42 = 3 & 4;
      boolean var10013 = true;
      long var10012 = 6091544366335607380L;
      this.γ = new BooleanSetting("Water", Boolean.valueOf((boolean)var42));
      short var25 = 29100;
      var10010 = 8946751831366769766L ^ var1;
      var10010 = 6095516740596483671L;
      int var36 = 2 & 5;
      boolean var46 = true;
      var10011 = 6091544366335607380L;
      this.τ = new BooleanSetting("AutoJump", Boolean.valueOf((boolean)var36));
      var10008 = 15428;
      var10009 = 7026973167985250699L ^ var1;
      var10009 = 6091708634272506457L;
      short var28 = 11896;
      var10010 = 1442759781275419571L ^ var1;
      var10010 = 6095516740596483671L;
      int var39 = 3 >> 2;
      boolean var47 = true;
      var10011 = 6091544366335607380L;
      this.ű = new BooleanSetting("Omnidirectional", "Lets you sprint in all directions", Boolean.valueOf((boolean)var39));
      short var10007 = 6446;
      long var21 = 650707014197245155L ^ var1;
      long var22 = 6091708634272506457L;
      var10008 = 26180;
      var10009 = 3313481285921704845L ^ var1;
      var10009 = 6095516740596483671L;
      int var31 = 3 >> 1;
      int var45 = 3 >> 1;
      var10010 = 6091544366335607380L;
      this.Ŷ = new BooleanSetting("Strict", "Bypass stricter anticheats", Boolean.valueOf((boolean)var31));
      int var10005 = 1;
      long var10004 = 6091372732493265296L;
      this.f = var10003;
      long var10002 = 6089970977297520388L;
      Ý = this;
      long var10001 = 6091938559281077268L;
      BooleanSetting var10000 = this.ű;
      var10003 = 3 & 5;
      Setting[] var3 = new Setting[3 & 5];
      int var6 = 1;
      var6 = 3 ^ 3;
      var10005 = (boolean)1;
      long var13 = 6089847022048278752L;
      var3[var6] = this.Ŷ;
      d<"î">(var10000, var3, 6094433380752027194L, var1);
      int var8 = 1;
      Setting[] var4 = new Setting[3];
      var8 = (boolean)1;
      var8 = 3 & 4;
      var10005 = (boolean)1;
      long var15 = 6092393319329802792L;
      var4[var8] = this.γ;
      var8 = 3 & 5;
      var10005 = 3 & 5;
      long var17 = 6089187420543370678L;
      var4[var8] = this.τ;
      boolean var18 = true;
      long var19 = 6091938559281077268L;
      var4[2] = this.ű;
      d<"î">(this, var4, 6093119652618073645L, var1);
   }

   public float Ӫ(PlayerInput param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_1ECB3E.a J
      // 003: ldc2_w 65295200854872
      // 006: lxor
      // 007: lstore 2
      // 008: aload 0
      // 009: astore 6
      // 00b: ldc2_w 2027635394578540424
      // 00e: lload 2
      // 00f: pop2
      // 010: pop2
      // 011: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 014: aload 1
      // 015: dup
      // 016: ldc2_w 2029486902711274626
      // 019: lload 2
      // 01a: pop2
      // 01b: pop2
      // 01c: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput.y ()F
      // 01f: fstore 1
      // 020: ldc2_w 2030701546543541464
      // 023: lload 2
      // 024: pop2
      // 025: pop2
      // 026: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput.x ()F
      // 029: fstore 5
      // 02b: astore 4
      // 02d: ldc2_w 2026846731962676836
      // 030: lload 2
      // 031: pop2
      // 032: pop2
      // 033: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 036: ldc2_w 2030792664737161312
      // 039: lload 2
      // 03a: pop2
      // 03b: pop2
      // 03c: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 03f: ldc2_w 2027465624949566525
      // 042: lload 2
      // 043: pop2
      // 044: pop2
      // 045: invokevirtual net/minecraft/class_1297.method_36454 ()F
      // 048: fstore 0
      // 049: fload 1
      // 04a: fconst_0
      // 04b: fcmpl
      // 04c: aload 4
      // 04e: ifnull 1b5
      // 051: ifeq 1b1
      // 054: goto 064
      // 057: ldc2_w 2030292501959661713
      // 05a: lload 2
      // 05b: pop2
      // 05c: pop2
      // 05d: checkcast net/minecraft/class_151
      // 060: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 063: athrow
      // 064: fload 5
      // 066: fconst_0
      // 067: fcmpl
      // 068: aload 4
      // 06a: ifnull 114
      // 06d: goto 07d
      // 070: ldc2_w 2030292501959661713
      // 073: lload 2
      // 074: pop2
      // 075: pop2
      // 076: checkcast net/minecraft/class_151
      // 079: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 07c: athrow
      // 07d: ifle 0fb
      // 080: goto 090
      // 083: ldc2_w 2030292501959661713
      // 086: lload 2
      // 087: pop2
      // 088: pop2
      // 089: checkcast net/minecraft/class_151
      // 08c: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 08f: athrow
      // 090: fload 0
      // 091: ldc_w 90.0
      // 094: fload 1
      // 095: fconst_0
      // 096: fcmpl
      // 097: aload 4
      // 099: ifnull 0ea
      // 09c: goto 0ac
      // 09f: ldc2_w 2030292501959661713
      // 0a2: lload 2
      // 0a3: pop2
      // 0a4: pop2
      // 0a5: checkcast net/minecraft/class_151
      // 0a8: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ab: athrow
      // 0ac: ifle 0d2
      // 0af: goto 0bf
      // 0b2: ldc2_w 2030292501959661713
      // 0b5: lload 2
      // 0b6: pop2
      // 0b7: pop2
      // 0b8: checkcast net/minecraft/class_151
      // 0bb: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0be: athrow
      // 0bf: ldc_w -0.5
      // 0c2: goto 0f4
      // 0c5: ldc2_w 2030292501959661713
      // 0c8: lload 2
      // 0c9: pop2
      // 0ca: pop2
      // 0cb: checkcast net/minecraft/class_151
      // 0ce: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d1: athrow
      // 0d2: fload 1
      // 0d3: aload 4
      // 0d5: ifnull 0f0
      // 0d8: fconst_0
      // 0d9: fcmpg
      // 0da: goto 0ea
      // 0dd: ldc2_w 2030292501959661713
      // 0e0: lload 2
      // 0e1: pop2
      // 0e2: pop2
      // 0e3: checkcast net/minecraft/class_151
      // 0e6: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e9: athrow
      // 0ea: ifge 0f3
      // 0ed: ldc_w 0.5
      // 0f0: goto 0f4
      // 0f3: fconst_0
      // 0f4: fmul
      // 0f5: fadd
      // 0f6: fstore 0
      // 0f7: fload 1
      // 0f8: goto 17f
      // 0fb: fload 5
      // 0fd: fconst_0
      // 0fe: aload 4
      // 100: ifnull 12b
      // 103: fcmpg
      // 104: goto 114
      // 107: ldc2_w 2030292501959661713
      // 10a: lload 2
      // 10b: pop2
      // 10c: pop2
      // 10d: checkcast net/minecraft/class_151
      // 110: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 113: athrow
      // 114: ifge 17e
      // 117: fload 0
      // 118: ldc_w -90.0
      // 11b: goto 12b
      // 11e: ldc2_w 2030292501959661713
      // 121: lload 2
      // 122: pop2
      // 123: pop2
      // 124: checkcast net/minecraft/class_151
      // 127: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 12a: athrow
      // 12b: fload 1
      // 12c: fconst_0
      // 12d: fcmpl
      // 12e: aload 4
      // 130: ifnull 171
      // 133: ifle 159
      // 136: goto 146
      // 139: ldc2_w 2030292501959661713
      // 13c: lload 2
      // 13d: pop2
      // 13e: pop2
      // 13f: checkcast net/minecraft/class_151
      // 142: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 145: athrow
      // 146: ldc_w -0.5
      // 149: goto 17b
      // 14c: ldc2_w 2030292501959661713
      // 14f: lload 2
      // 150: pop2
      // 151: pop2
      // 152: checkcast net/minecraft/class_151
      // 155: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 158: athrow
      // 159: fload 1
      // 15a: aload 4
      // 15c: ifnull 177
      // 15f: fconst_0
      // 160: fcmpg
      // 161: goto 171
      // 164: ldc2_w 2030292501959661713
      // 167: lload 2
      // 168: pop2
      // 169: pop2
      // 16a: checkcast net/minecraft/class_151
      // 16d: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 170: athrow
      // 171: ifge 17a
      // 174: ldc_w 0.5
      // 177: goto 17b
      // 17a: fconst_0
      // 17b: fmul
      // 17c: fadd
      // 17d: fstore 0
      // 17e: fload 1
      // 17f: fconst_0
      // 180: aload 4
      // 182: ifnull 1af
      // 185: fcmpg
      // 186: ifge 1f7
      // 189: goto 199
      // 18c: ldc2_w 2030292501959661713
      // 18f: lload 2
      // 190: pop2
      // 191: pop2
      // 192: checkcast net/minecraft/class_151
      // 195: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 198: athrow
      // 199: fload 0
      // 19a: ldc_w 180.0
      // 19d: fadd
      // 19e: dup
      // 19f: goto 1af
      // 1a2: ldc2_w 2030292501959661713
      // 1a5: lload 2
      // 1a6: pop2
      // 1a7: pop2
      // 1a8: checkcast net/minecraft/class_151
      // 1ab: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1ae: athrow
      // 1af: fstore 0
      // 1b0: freturn
      // 1b1: fload 5
      // 1b3: fconst_0
      // 1b4: fcmpl
      // 1b5: aload 4
      // 1b7: ifnull 1ee
      // 1ba: ifle 1d5
      // 1bd: goto 1cd
      // 1c0: ldc2_w 2030292501959661713
      // 1c3: lload 2
      // 1c4: pop2
      // 1c5: pop2
      // 1c6: checkcast net/minecraft/class_151
      // 1c9: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1cc: athrow
      // 1cd: fload 0
      // 1ce: ldc_w 90.0
      // 1d1: fsub
      // 1d2: dup
      // 1d3: fstore 0
      // 1d4: freturn
      // 1d5: fload 5
      // 1d7: aload 4
      // 1d9: ifnull 1f8
      // 1dc: fconst_0
      // 1dd: fcmpg
      // 1de: goto 1ee
      // 1e1: ldc2_w 2030292501959661713
      // 1e4: lload 2
      // 1e5: pop2
      // 1e6: pop2
      // 1e7: checkcast net/minecraft/class_151
      // 1ea: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1ed: athrow
      // 1ee: ifge 1f7
      // 1f1: fload 0
      // 1f2: ldc_w 90.0
      // 1f5: fadd
      // 1f6: fstore 0
      // 1f7: fload 0
      // 1f8: freturn
   }

   @Subscribe
   private void δ(EventPacket$Send param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_1ECB3E.a J
      // 003: ldc2_w 33032534642773
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -1211821456554322811
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 0
      // 018: ldc2_w -1208210104364762343
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 021: dup
      // 022: astore 5
      // 024: aload 4
      // 026: ifnull 051
      // 029: instanceof net/minecraft/class_2828
      // 02c: ifeq 1c8
      // 02f: goto 03f
      // 032: ldc2_w -1215926620564542564
      // 035: lload 2
      // 036: pop2
      // 037: pop2
      // 038: checkcast net/minecraft/class_151
      // 03b: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 03e: athrow
      // 03f: aload 5
      // 041: goto 051
      // 044: ldc2_w -1215926620564542564
      // 047: lload 2
      // 048: pop2
      // 049: pop2
      // 04a: checkcast net/minecraft/class_151
      // 04d: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 050: athrow
      // 051: checkcast net/minecraft/class_2828
      // 054: dup
      // 055: astore 0
      // 056: ldc2_w -1208644272224540443
      // 059: lload 2
      // 05a: pop2
      // 05b: pop2
      // 05c: invokevirtual net/minecraft/class_2828.method_36172 ()Z
      // 05f: ifeq 1c8
      // 062: aload 1
      // 063: ldc2_w -1214218395107123431
      // 066: lload 2
      // 067: pop2
      // 068: pop2
      // 069: getfield org/rusherhack/client/impl/Module_1ECB3E.ļ Lorg/rusherhack/client/api/utils/objects/PlayerInput;
      // 06c: aload 4
      // 06e: ifnull 0ae
      // 071: goto 081
      // 074: ldc2_w -1215926620564542564
      // 077: lload 2
      // 078: pop2
      // 079: pop2
      // 07a: checkcast net/minecraft/class_151
      // 07d: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 080: athrow
      // 081: ifnull 1c8
      // 084: goto 094
      // 087: ldc2_w -1215926620564542564
      // 08a: lload 2
      // 08b: pop2
      // 08c: pop2
      // 08d: checkcast net/minecraft/class_151
      // 090: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 093: athrow
      // 094: aload 1
      // 095: ldc2_w -1214218395107123431
      // 098: lload 2
      // 099: pop2
      // 09a: pop2
      // 09b: getfield org/rusherhack/client/impl/Module_1ECB3E.ļ Lorg/rusherhack/client/api/utils/objects/PlayerInput;
      // 09e: goto 0ae
      // 0a1: ldc2_w -1215926620564542564
      // 0a4: lload 2
      // 0a5: pop2
      // 0a6: pop2
      // 0a7: checkcast net/minecraft/class_151
      // 0aa: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ad: athrow
      // 0ae: ldc2_w -1214840606747328019
      // 0b1: lload 2
      // 0b2: pop2
      // 0b3: pop2
      // 0b4: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput.hasHorizontalInput ()Z
      // 0b7: aload 4
      // 0b9: ifnull 0fe
      // 0bc: ifeq 1c8
      // 0bf: goto 0cf
      // 0c2: ldc2_w -1215926620564542564
      // 0c5: lload 2
      // 0c6: pop2
      // 0c7: pop2
      // 0c8: checkcast net/minecraft/class_151
      // 0cb: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ce: athrow
      // 0cf: aload 1
      // 0d0: ldc2_w -1214700920666806342
      // 0d3: lload 2
      // 0d4: pop2
      // 0d5: pop2
      // 0d6: getfield org/rusherhack/client/impl/Module_1ECB3E.ű Lorg/rusherhack/core/setting/BooleanSetting;
      // 0d9: ldc2_w -1208273987894233213
      // 0dc: lload 2
      // 0dd: pop2
      // 0de: pop2
      // 0df: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0e2: checkcast java/lang/Boolean
      // 0e5: ldc2_w -1208849678357316961
      // 0e8: lload 2
      // 0e9: pop2
      // 0ea: pop2
      // 0eb: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0ee: goto 0fe
      // 0f1: ldc2_w -1215926620564542564
      // 0f4: lload 2
      // 0f5: pop2
      // 0f6: pop2
      // 0f7: checkcast net/minecraft/class_151
      // 0fa: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0fd: athrow
      // 0fe: aload 4
      // 100: ifnull 145
      // 103: ifeq 1c8
      // 106: goto 116
      // 109: ldc2_w -1215926620564542564
      // 10c: lload 2
      // 10d: pop2
      // 10e: pop2
      // 10f: checkcast net/minecraft/class_151
      // 112: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 115: athrow
      // 116: aload 1
      // 117: ldc2_w -1212293221421628594
      // 11a: lload 2
      // 11b: pop2
      // 11c: pop2
      // 11d: getfield org/rusherhack/client/impl/Module_1ECB3E.Ŷ Lorg/rusherhack/core/setting/BooleanSetting;
      // 120: ldc2_w -1208273987894233213
      // 123: lload 2
      // 124: pop2
      // 125: pop2
      // 126: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 129: checkcast java/lang/Boolean
      // 12c: ldc2_w -1208849678357316961
      // 12f: lload 2
      // 130: pop2
      // 131: pop2
      // 132: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 135: goto 145
      // 138: ldc2_w -1215926620564542564
      // 13b: lload 2
      // 13c: pop2
      // 13d: pop2
      // 13e: checkcast net/minecraft/class_151
      // 141: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 144: athrow
      // 145: aload 4
      // 147: ifnull 177
      // 14a: ifeq 1c8
      // 14d: goto 15d
      // 150: ldc2_w -1215926620564542564
      // 153: lload 2
      // 154: pop2
      // 155: pop2
      // 156: checkcast net/minecraft/class_151
      // 159: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 15c: athrow
      // 15d: aload 1
      // 15e: ldc2_w -1213838134690623179
      // 161: lload 2
      // 162: pop2
      // 163: pop2
      // 164: invokevirtual org/rusherhack/client/impl/Module_1ECB3E.ȩ ()Z
      // 167: goto 177
      // 16a: ldc2_w -1215926620564542564
      // 16d: lload 2
      // 16e: pop2
      // 16f: pop2
      // 170: checkcast net/minecraft/class_151
      // 173: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 176: athrow
      // 177: ifeq 1c8
      // 17a: aload 0
      // 17b: checkcast org/rusherhack/client/api/accessors/packet/IMixinServerboundMovePlayerPacket
      // 17e: aload 1
      // 17f: aload 0
      // 180: ldc2_w -1212054109848009367
      // 183: lload 2
      // 184: pop2
      // 185: pop2
      // 186: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 189: ldc2_w -1214856706717232275
      // 18c: lload 2
      // 18d: pop2
      // 18e: pop2
      // 18f: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 192: ldc2_w -1211991297052516560
      // 195: lload 2
      // 196: pop2
      // 197: pop2
      // 198: invokevirtual net/minecraft/class_1297.method_36454 ()F
      // 19b: ldc2_w -1215482394056143873
      // 19e: lload 2
      // 19f: pop2
      // 1a0: pop2
      // 1a1: invokevirtual net/minecraft/class_2828.method_12271 (F)F
      // 1a4: ldc2_w -1215008719632834675
      // 1a7: lload 2
      // 1a8: pop2
      // 1a9: pop2
      // 1aa: invokevirtual org/rusherhack/client/impl/Module_1ECB3E.ų (F)F
      // 1ad: ldc2_w -1212566922948828901
      // 1b0: lload 2
      // 1b1: pop2
      // 1b2: pop2
      // 1b3: invokeinterface org/rusherhack/client/api/accessors/packet/IMixinServerboundMovePlayerPacket.setYaw (F)V 2
      // 1b8: goto 1c8
      // 1bb: ldc2_w -1215926620564542564
      // 1be: lload 2
      // 1bf: pop2
      // 1c0: pop2
      // 1c1: checkcast net/minecraft/class_151
      // 1c4: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1c7: athrow
      // 1c8: return
   }

   @Subscribe
   private void Ƹ(EventTravel param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_1ECB3E.a J
      // 003: ldc2_w 25556858122759
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -8251518129357752617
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
      // 018: ldc2_w -8253517494481046681
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: invokevirtual org/rusherhack/client/impl/Module_1ECB3E.ȩ ()Z
      // 021: aload 4
      // 023: ifnull 068
      // 026: ifeq 080
      // 029: goto 039
      // 02c: ldc2_w -8254499867296904754
      // 02f: lload 2
      // 030: pop2
      // 031: pop2
      // 032: checkcast net/minecraft/class_151
      // 035: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 038: athrow
      // 039: aload 1
      // 03a: ldc2_w -8253256682552048152
      // 03d: lload 2
      // 03e: pop2
      // 03f: pop2
      // 040: getfield org/rusherhack/client/impl/Module_1ECB3E.ű Lorg/rusherhack/core/setting/BooleanSetting;
      // 043: ldc2_w -8256980475924097583
      // 046: lload 2
      // 047: pop2
      // 048: pop2
      // 049: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 04c: checkcast java/lang/Boolean
      // 04f: ldc2_w -8256429986971920179
      // 052: lload 2
      // 053: pop2
      // 054: pop2
      // 055: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 058: goto 068
      // 05b: ldc2_w -8254499867296904754
      // 05e: lload 2
      // 05f: pop2
      // 060: pop2
      // 061: checkcast net/minecraft/class_151
      // 064: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 067: athrow
      // 068: aload 4
      // 06a: ifnull 0b5
      // 06d: ifne 081
      // 070: goto 080
      // 073: ldc2_w -8254499867296904754
      // 076: lload 2
      // 077: pop2
      // 078: pop2
      // 079: checkcast net/minecraft/class_151
      // 07c: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 07f: athrow
      // 080: return
      // 081: aload 1
      // 082: aload 4
      // 084: ifnull 0b9
      // 087: ldc2_w -8250849018272177892
      // 08a: lload 2
      // 08b: pop2
      // 08c: pop2
      // 08d: getfield org/rusherhack/client/impl/Module_1ECB3E.Ŷ Lorg/rusherhack/core/setting/BooleanSetting;
      // 090: ldc2_w -8256980475924097583
      // 093: lload 2
      // 094: pop2
      // 095: pop2
      // 096: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 099: checkcast java/lang/Boolean
      // 09c: ldc2_w -8256429986971920179
      // 09f: lload 2
      // 0a0: pop2
      // 0a1: pop2
      // 0a2: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0a5: goto 0b5
      // 0a8: ldc2_w -8254499867296904754
      // 0ab: lload 2
      // 0ac: pop2
      // 0ad: pop2
      // 0ae: checkcast net/minecraft/class_151
      // 0b1: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b4: athrow
      // 0b5: ifeq 144
      // 0b8: aload 1
      // 0b9: ldc2_w -8253915072239731381
      // 0bc: lload 2
      // 0bd: pop2
      // 0be: pop2
      // 0bf: getfield org/rusherhack/client/impl/Module_1ECB3E.ļ Lorg/rusherhack/client/api/utils/objects/PlayerInput;
      // 0c2: aload 4
      // 0c4: ifnull 109
      // 0c7: ifnull 1ce
      // 0ca: goto 0da
      // 0cd: ldc2_w -8254499867296904754
      // 0d0: lload 2
      // 0d1: pop2
      // 0d2: pop2
      // 0d3: checkcast net/minecraft/class_151
      // 0d6: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d9: athrow
      // 0da: aload 1
      // 0db: aload 4
      // 0dd: ifnull 126
      // 0e0: goto 0f0
      // 0e3: ldc2_w -8254499867296904754
      // 0e6: lload 2
      // 0e7: pop2
      // 0e8: pop2
      // 0e9: checkcast net/minecraft/class_151
      // 0ec: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ef: athrow
      // 0f0: ldc2_w -8253915072239731381
      // 0f3: lload 2
      // 0f4: pop2
      // 0f5: pop2
      // 0f6: getfield org/rusherhack/client/impl/Module_1ECB3E.ļ Lorg/rusherhack/client/api/utils/objects/PlayerInput;
      // 0f9: goto 109
      // 0fc: ldc2_w -8254499867296904754
      // 0ff: lload 2
      // 100: pop2
      // 101: pop2
      // 102: checkcast net/minecraft/class_151
      // 105: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 108: athrow
      // 109: ldc2_w -8253394066967469121
      // 10c: lload 2
      // 10d: pop2
      // 10e: pop2
      // 10f: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput.hasHorizontalInput ()Z
      // 112: ifeq 1ce
      // 115: aload 1
      // 116: goto 126
      // 119: ldc2_w -8254499867296904754
      // 11c: lload 2
      // 11d: pop2
      // 11e: pop2
      // 11f: checkcast net/minecraft/class_151
      // 122: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 125: athrow
      // 126: aload 0
      // 127: dup_x1
      // 128: ldc2_w -8254190947061322055
      // 12b: lload 2
      // 12c: pop2
      // 12d: pop2
      // 12e: invokevirtual org/rusherhack/client/api/events/player/EventTravel.getYaw ()F
      // 131: ldc2_w -8254705362271912481
      // 134: lload 2
      // 135: pop2
      // 136: pop2
      // 137: invokevirtual org/rusherhack/client/impl/Module_1ECB3E.ų (F)F
      // 13a: ldc2_w -8256503951881500532
      // 13d: lload 2
      // 13e: pop2
      // 13f: pop2
      // 140: invokevirtual org/rusherhack/client/api/events/player/EventTravel.setYaw (F)V
      // 143: return
      // 144: ldc2_w -8250783157341815256
      // 147: lload 2
      // 148: pop2
      // 149: pop2
      // 14a: invokestatic org/rusherhack/client/api/utils/PlayerUtils.getInput ()Lorg/rusherhack/client/api/utils/objects/PlayerInput;
      // 14d: dup
      // 14e: astore 5
      // 150: ldc2_w -8253394066967469121
      // 153: lload 2
      // 154: pop2
      // 155: pop2
      // 156: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput.hasHorizontalInput ()Z
      // 159: aload 4
      // 15b: ifnull 1b2
      // 15e: ifeq 1ce
      // 161: goto 171
      // 164: ldc2_w -8254499867296904754
      // 167: lload 2
      // 168: pop2
      // 169: pop2
      // 16a: checkcast net/minecraft/class_151
      // 16d: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 170: athrow
      // 171: aload 0
      // 172: aload 4
      // 174: ifnull 1b6
      // 177: goto 187
      // 17a: ldc2_w -8254499867296904754
      // 17d: lload 2
      // 17e: pop2
      // 17f: pop2
      // 180: checkcast net/minecraft/class_151
      // 183: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 186: athrow
      // 187: ldc2_w -8254980856437417001
      // 18a: lload 2
      // 18b: pop2
      // 18c: pop2
      // 18d: invokevirtual org/rusherhack/client/api/events/player/EventTravel.getAction ()Lorg/rusherhack/client/api/events/player/EventTravel$Action;
      // 190: ldc2_w -8253869376956279282
      // 193: lload 2
      // 194: pop2
      // 195: pop2
      // 196: getstatic org/rusherhack/client/api/events/player/EventTravel$Action.JUMP Lorg/rusherhack/client/api/events/player/EventTravel$Action;
      // 199: ldc2_w -8256598551403983082
      // 19c: lload 2
      // 19d: pop2
      // 19e: pop2
      // 19f: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 1a2: goto 1b2
      // 1a5: ldc2_w -8254499867296904754
      // 1a8: lload 2
      // 1a9: pop2
      // 1aa: pop2
      // 1ab: checkcast net/minecraft/class_151
      // 1ae: invokestatic org/rusherhack/client/impl/Module_1ECB3E.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1b1: athrow
      // 1b2: ifeq 1ce
      // 1b5: aload 0
      // 1b6: aload 1
      // 1b7: aload 5
      // 1b9: ldc2_w -8256792260206578202
      // 1bc: lload 2
      // 1bd: pop2
      // 1be: pop2
      // 1bf: checkcast org/rusherhack/client/api/utils/objects/PlayerInput
      // 1c2: invokevirtual org/rusherhack/client/impl/Module_1ECB3E.Ӫ (Lorg/rusherhack/client/api/utils/objects/PlayerInput;)F
      // 1c5: ldc2_w -8256503951881500532
      // 1c8: lload 2
      // 1c9: pop2
      // 1ca: pop2
      // 1cb: invokevirtual org/rusherhack/client/api/events/player/EventTravel.setYaw (F)V
      // 1ce: return
   }

   private float ų(float var1) {
      long var2 = a ^ 69749751606091L;
      long var10001 = 6062501124736928538L;
      float var6 = this.ւ - var1;
      long var10002 = 6063314543564587712L;
      return var1 + class_3532.method_15393(var6);
   }

   static {
      b();
      long var0 = a ^ 67620208801475L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[8];
      int var7 = 0;
      String var6 = "ò2ä³\u0005ýØð±»\tÐïd'ô¶v_©ì\u008cÀG\u0010dø\\,UáµÑ\u008bôÕ&\u0002¨Òå\u0010KèÈ!\u0088\u00011w\u000e\u008eÃÍ>È÷µ\u0010\u000fµD;/ÛÂµ&\u001d@\u0089Prrw@\u0012bñª/9k;m\u0015\u0090(üá\u0098$9pN!æ{\u001al¹cj\u008bU!écï¶©\u001d\u0099z'\u0010=\u001c\u008eÁl\u008aP$\u001b\u0019Õ\u009c¶\u000f\\MGdX\u0097\fgäô DÈY½¯¼O\foLá\u000b@k,gIã¶\u0000ll§\u0091!;ÿ*f\u0086cù";
      int var8 = "ò2ä³\u0005ýØð±»\tÐïd'ô¶v_©ì\u008cÀG\u0010dø\\,UáµÑ\u008bôÕ&\u0002¨Òå\u0010KèÈ!\u0088\u00011w\u000e\u008eÃÍ>È÷µ\u0010\u000fµD;/ÛÂµ&\u001d@\u0089Prrw@\u0012bñª/9k;m\u0015\u0090(üá\u0098$9pN!æ{\u001al¹cj\u008bU!écï¶©\u001d\u0099z'\u0010=\u001c\u008eÁl\u008aP$\u001b\u0019Õ\u009c¶\u000f\\MGdX\u0097\fgäô DÈY½¯¼O\foLá\u000b@k,gIã¶\u0000ll§\u0091!;ÿ*f\u0086cù"
         .length();
      char var5 = 24;
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var6.substring(++var12, var12 + var5);
         byte var10001 = -1;

         while (true) {
            byte[] var10 = var2.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = a(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var19;
                  if ((var12 += var5) >= var8) {
                     b = var9;
                     c = new String[8];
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

                  var6 = "æöp\u0096|}&\u0000)\f!É\u0014\u008e\u007fì\u008cÄå\u007fv9¨AÛ\u0011^\u0004ºú7.sÄlR\u0018²\nN4ÊYÇ©éÐÒ(1ü úO\u0083u\u00ad$$ö\u000b¯9\u0091Æ7\u0015Þ(ó=\u0080Õ\u001fU\u008e®\u001eGFÁ!¹\u007f¦êA¯=";
                  var8 = "æöp\u0096|}&\u0000)\f!É\u0014\u008e\u007fì\u008cÄå\u007fv9¨AÛ\u0011^\u0004ºú7.sÄlR\u0018²\nN4ÊYÇ©éÐÒ(1ü úO\u0083u\u00ad$$ö\u000b¯9\u0091Æ7\u0015Þ(ó=\u0080Õ\u001fU\u008e®\u001eGFÁ!¹\u007f¦êA¯="
                     .length();
                  var5 = '0';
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 14678;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_1ECB3E", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_1ECB3E" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 13;
               case 1 -> 4;
               case 2 -> 5;
               case 3 -> 39;
               case 4 -> 10;
               case 5 -> 47;
               case 6 -> 27;
               case 7 -> 25;
               case 8 -> 6;
               case 9 -> 31;
               case 10 -> 60;
               case 11 -> 62;
               case 12 -> 58;
               case 13 -> 53;
               case 14 -> 28;
               case 15 -> 8;
               case 16 -> 45;
               case 17 -> 7;
               case 18 -> 19;
               case 19 -> 2;
               case 20 -> 22;
               case 21 -> 48;
               case 22 -> 14;
               case 23 -> 51;
               case 24 -> 12;
               case 25 -> 21;
               case 26 -> 33;
               case 27 -> 0;
               case 28 -> 11;
               case 29 -> 43;
               case 30 -> 57;
               case 31 -> 59;
               case 32 -> 36;
               case 33 -> 17;
               case 34 -> 35;
               case 35 -> 16;
               case 36 -> 34;
               case 37 -> 23;
               case 38 -> 26;
               case 39 -> 50;
               case 40 -> 44;
               case 41 -> 30;
               case 42 -> 1;
               case 43 -> 54;
               case 44 -> 52;
               case 45 -> 56;
               case 46 -> 3;
               case 47 -> 20;
               case 48 -> 38;
               case 49 -> 55;
               case 50 -> 32;
               case 51 -> 29;
               case 52 -> 49;
               case 53 -> 40;
               case 54 -> 42;
               case 55 -> 24;
               case 56 -> 63;
               case 57 -> 18;
               case 58 -> 61;
               case 59 -> 41;
               case 60 -> 15;
               case 61 -> 37;
               case 62 -> 9;
               default -> 46;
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
      g[0] = "v>2i'\fj$05=\u0018z'{$:\u000b|b&\"!\rp\"2i\u0006\u001cm8<)2";
      g[1] = "\u0015\u0006#\u0013Dc\u001e\t2\\%m\u0015\u00026\u0006";
      g[2] = "EM2q\u0005XYW0-\u001fLIT{<\u001bDOQ!q\u001e@ZS{˳";
      g[3] = boolean.class;
      i[3] = "java/lang/Boolean";
      g[4] = "GT\u007ff$\"L[n)H!BYlfd";
      g[5] = "xT[8F8dNYd\\,tM\u0012uX$rHH8] gJ\u0012Ŧ";
      g[6] = "\\\t@(\u0019pu0\\2\u001b,o$L1P=h7Jt\r;s1F4\u0019pT [.\u00170`~";
      g[7] = "dhC(:oxrAt {hq\ne$sntP()jb4Qr!vx4tj)cnhqr!vx";
      g[8] = "w)^\u0016\"\u001dk3\\J8\t{0\u0017[<\u0001}5M\u00161\u0018quLL9\u0004kuVZ:\r{/J\u0016\u0000\u0004y\"\\J\u0019\u0006h.M";
      g[9] = int.class;
      i[9] = "java/lang/Integer";
      g[10] = "(I\\Lw94S^\u0010m-$P\u0015\u0001j>\"\u0015H\u0007q8.U\\LG#(W^\u0003k\u001f\"OO\u000bk+";
      g[11] = "f\u001cM_g\u0011f\u001cZ\u0003k\u001e|WZ\u001dk\u000b{&\bD;";
      g[12] = float.class;
      i[12] = "java/lang/Float";
      g[13] = "\u0003eU\nXd\u001f\u007fWVBp\u000f|\u001cGFx\tyF\nKa\u00059GPC}\u001f9]F@t\u000fcA\nz}\rnWVc\u007f\u001cbF\u0000hd\u0005{VAX";
      g[14] = "\u007fj^$J\u001fcp\\xP\u000bss\u0017iT\u0003uvM$Y\u001ay6\\|]\u0004dk\u0017iT\u0003uvM$Q\u0004`mM$}\u001cuvMCV\u001aelmc[\u0001";
      g[15] = "\u001ejJ1xL\u001ej]mtC\u0004!]stV\u0003P\r.%";
      g[16] = "1Y^$/`1YIx#o+\u0012If#z,c\u001d>t";
      g[17] = "(\u000b[\u001fXb4\u0011YCBv$\u0012\u0012RF~\"\u0017H\u001fKg.WYGOy3\n\u0012_Oc0\u0016NZ\u0004R1\u001cREzv$\u0012YE";
      g[18] = "_tc\u0013$\u001b_ttO(\u0014E?tQ(\u0001BN%\bpD";
      g[19] = "|\u0011pZ-]|\u0011g\u0006!RfZg\u0018!Ga+6Lr\f";
      g[20] = "(w4jW)4m66M=$n}'I5\"k'jD,.+\u0014(J>&i ";
      g[21] = "h<ATu\u0003t&C\bo\u0017d%\b\u0019k\u001fb RTf\u0006n`G\u0019d\u0013t=I\btXw/E\u0011b\u0002)\u0007k\u0013\u007f\u001fi\u001dC\bq\u0013u,I\u000fi\u0012J!P\u001fW\u001af7C\bW\u0017d%C\u000e";
      g[22] = void.class;
      i[22] = "java/lang/Void";
      g[23] = "e\u0017fp\u0014`y\rd,\u000eti\u000e/=\n|o\u000bup\u000fxz\t/\u0096";
      g[24] = "{\f@5f g\u0016Bi|4w\u0015\txx<q\u0010S5ы";
      g[25] = "}6:/;#a,8s!7q/sb%?w*)/ ;b(sŕ";
      g[26] = "n\u0015:v^Er\u000f8*DQb\fs;@Yd\t)vE]q\u000bs=ZUo\u0013.vKQl\u0002s\u001c";
      g[27] = "tI+\fRqhS)PHexPbALm~U8\fIikWbGVauO?\fGev^b֤";
      g[28] = "\u00020\\\u0014\n\u0000\u00020KH\u0006\u000f\u0018{KV\u0006\u001a\u001f\n\u001b\nS";
      g[29] = ")(J*R\u000f)(]v^\u00003c]h^\u00154\u0012\r5\n";
      g[30] = "W\u001c@ImKK\u0006B\u0015w_[\u0005\t\u0004sW]\u0000SIvSH\u0002\t˲";
      g[31] = "`\b\"\nn\u0012|\u0012 Vt\u0006l\u0011kGp\u000ej\u00141\n}\u0017fT Ry\t{\tkTp\u0006v\u001f7\nY\u0011j\u00141tp\u0006v\u001f7ql\u0003n\u000e ";
      g[32] = "uos\u0011\u001dLiuqM\u0007Xyv:\\\u0003P\u007fs`\u0011\u000eIs3u\\\f\\in{M\u001c\u0017\u007fs`V\u001b@4TYV\u0017PtQ{\\\u000eUJquF\nK";
      g[33] = "\u001a\u0013\u007fpjl\u001a\u0013h,fc\u0000Xh2fv\u0007)8k47";
      g[34] = "D\"a\u0005pum\u001b}\u001fr)w\u000fm\u001c98p\u001ckYd>k\u001ag\u0019puL\u000bz\u0003~5xU";
      g[35] = "\u0002\\\u0016@\u0003U\u001eF\u0014\u001c\u0019A\u000eE_\r\u001dI\b@\u0005@\u0010P\u0004\u0000\u0017\u000b\u0010T\u0018\\\u0014@\u001cO\t[\u001d\u000b_m\u0002J\u0004\u0002\u0014c\fZ\u0014\t\u001eR\u0014";
      g[36] = "~\u00195&^Ub\u00037zDAr\u0000|k@It\u0005&&MPxE4mMTd\u00197&AOu\u001e>m\u0002m~\u000f'dI";
      g[37] = "3u\u007fZMo\u001aLc@O3\u0000XsC\u0004\"\u0007Ku\u0006Y$\u001cMyFMo;\\d\\C/\u000f\u0002";
      g[38] = "\u007fnZ*\u000e\u0003ctXv\u0014\u0017sw\u0013g\u0013\u0004u2^k\u0011\u001bqrY*\u001d\u0004wiPa\u0012\u0002>OIv\u0015\u0018w_\\t\b\u0003by";
      g[39] = "K]66&*@R'y[2SU.0";
      g[40] = "Ig_\r+vU}]Q1bE~\u0016@5jC{L\r8sO;MJwFJpUF7wdtKF";
      g[41] = ">a\u0010\u007fqI\"{\u0012#k]2xY2oU4}\u0003\u007fbL8=\u0012'fR%`Y!o](v\u0005\u007fFJ4}\u0003\u0005q]'v\u001buB_%z\u0018?";
      g[42] = "p\u001foK\u001a*l\u0005m\u0017\u0000>|\u0006&\u0006\u00046z\u0003|K\t/vCm\u0013\r1k\u001e&\u0015\u0004>f\bzK-)z\u0003|1\u001a>i\bd";
      g[43] = "\u001c\u0003/n\u000fiK\b}\u0011\r~N?n{?\u007f^\u0018rw\u000bi\"\u001d\",\u0005|E\tp!\u001d\u0012L\u000e\u007fi\nsI\u001a(qd";
      g[44] = "?\u001dODAW\u007f\u0004\tN0֯\u0006P\u001b\u0016N\u0018{\u0010\b\u0017P";
      g[45] = "TJ%@\u000b\nVI|Ot(tqQ`9+o/{@M\bLHyC\u0014\u0007";
      g[46] = "\u0002M\"Ib(PF#]\u0002#RG H\u0002cQG&_df\u0002D+43<QU Ea7PA@";
      g[47] = "SEhPh\u001cW[$R\u0005\u001fTUy\ri-\u0007\u0010#Z\u0005@[F\u007f\u0001cE\bErj";
      g[48] = "U\u0002\u0001Gi~\u0002\tS8mh\u0017;T\\\u007fhk\\\u0004[<nT\u0000@Zl\u0005";
      g[49] = "b\u0015\t\n\u001c\u00048\u0019W\u000b#\niU\b\nO8=\u0014S\\\u0018o4E\n\u0013\u001e\u0012tV\u000b\r#_hK\u0016P^\u001f{J\bm";
      g[50] = "`\u0015&\u0010*\u001f \f`\u001a[ҏYUx\u0019aP\"\u0014bC7mi\u0004|^f\u0010)\u0017}@[";
      g[51] = "mE'+\u0019@k\u0010\".y\u0010k\t\u0000,\u0012\u001ck\tX.\u001dC\u007f\u001b>8F\u0003fu";
      g[52] = "lS2MXE>X3Y8^4]3OQN1MP\nZ[;]6\u000f\tX66";
      g[53] = "\u000bp\\-6.\u0004{WwTr\nnQv8@\\,\b.n\u0017]p^w?qX#]zT";
      g[54] = "gZ \u000e OcDl\fML`J1S!~7\na\u000e})7T>R&O2\u0007=_M";
      g[55] = "R\u001b\u0005Q^P[\rWS'^P\u0012\rBp\t\u0001AV.EQA\u0016\u0004U_BC\u001e";
      g[56] = "7Eeu'd7W9s\u0018okOagqcRAawu\u00056Jjlsc3\u0019ia\u0018";
      g[57] = "\u0007\u000e(!*P\u0003PhqPE\u0016O\u0002$/>K_13mC\u000bL0-PP\u0011_+#1U\u0005\b3M";
      g[58] = "J!\u000e\u000e\u001f*M.\u0016\u000e{83?\u001d\u0004\u0006x\\>\b@\u0018\u0014I/MC\u0017{H:\t]{";
      g[59] = "b\u001d\t{%LmE]wLѩ\u0002FWm)NiJOc+q";
      g[60] = "\u0010 YZ\u0001(NqKGbрt{\nD\u0010:\u0005%[V\r";
      g[61] = "Ty<CQ\u0000PgpA<\u0003Si-\u001eP1\u0003*wI<\\\\z+\u0012ZY\u000fy&yR\fRm#\u0018W\u0018\u0005uM";
      g[62] = "Y\u001a[\u0017T\u0002P\f\t\u0015-\f[\u0013S\u0004z[\u000bF\fhO\u0003J\u0017Z\u0013U\u0010H\u001f";
      g[63] = "OU# ; JG>&W+MV-{,F\r\u0012'!<yQV&qW|VD\"t1y\u0005G/\u001f";
      g[64] = "\u0018\u0006'LXOM\u0015b\f:Үw^?Y\\\u001e\u0011[lZQu";
      g[65] = "u\r5\n[v4\u0017o\\f|H[`R\u001805\u001bsS\u0006\r";
      g[66] = "]uo\u0013.P]g3\u0015\u0011O\u000f|r\u0001V_f\"m\u0003wZ\u0000'>\u0000z1]uo\u0013.P]g3\u0015\u0011";
      g[67] = "#\u00184t/&c\u0001r~^ɵ\u001a_n+8?|Z=(5T";
      g[68] = "]\u0000W\u0017M0X\u0012J\u0011!\u0014{;h(Z(AA\\N_:\\G";
      g[69] = "DbR\u001b\u0019T\u0004{\u0014\u0011hĒ}\"\f\u0012R\u001b\u0006c\u0016H\u0004";
      g[70] = "`U\u0002W# 2^\u0003CC+0_\u0000VCk3_\u0006A%n`\\\u000b*";
      g[71] = "TaP<I%\u0014x\u0016689m\"\u0007}\u0003g\\v\u0003t@";
      g[72] = "|$\u0017\u0001:%p<\u0019\u0003\u0005ό\u001c\u007f\u001f\u000bc%zzL\bnN";
      g[73] = "hO\u0011^0%:D\u0010JP:>P\fJ*8Y\u0010\u0011L6??\u0015BO;T";
      g[74] = "\u0010o\u0007c\u0007}\u001f7SonΈp4\u0003 \u0012)M;[t\u001e";
      g[75] = "hp],\u0012::{\\8r/4{CQH)6sT7Mz5~?";
      g[76] = "\u0013/1Z?N\u0012v/WF\u0005hi>\f;E\u0007h+H%)\u0012ynK*F\u0013l*UF";
      g[77] = "/N6wr7nTl!O,{SO*5-`Oi1&(SNw03L(J`+$*-\u0019c&O";
      g[78] = "\u001fntR<W\u0012pyGY\tCiDY!\u001bR\u00154Z;\u001bNdfQ:\u000f.";
      g[79] = "\u001bNou\u0010\u001f[W)\u007faĔ\"\fi)\u001d\n\u001eY.(\u000b";
      g[80] = "!B\u001bB<da[]HMŭ\u0018\u000fO\u00103+eO\\\u0011-\u0016(SA\fpkh@@\u0012M";
      g[81] = "#\"8xAe'<tz,f$2)%@Ttqxs,9+!/)J<x\"\"B";
      g[82] = "Y*VH5G_?CGDHQ6UF\u0013\u001f\u000fa\r*.JAa\\L*T\rc";
      g[83] = "L\u0014\u0000Lg \r\u000eZ\u001aZ+qBU\u0014$f\f\u0002F\u0015:[";
      g[84] = "]\u0013\u0002\u0004\n\u001bYMBTp\u001aLR0\u0003\f\u0014FHy\u0013\u000e\u0012\u001eB\u001f\u0016\u001c\u000f\u0018.";
      g[85] = "\u001b{iv^H\u001fe%t3K\u001ckx+_yL('u3\u0014\u0013x~'U\u0011@{sL";
      g[86] = "2\b\u0015h\u0003Tr\u0011SbrΝ\u000bJ\u00134\u000eA7\u001fT5\u0018";
      g[87] = "6f?Q$\u000fh7-LGƓRc1L!\u00154fbO,~";
      g[88] = "\fK\u000bq\r\u001e\u0013@Ii7\\\u0006V\u0011mKK\u0011b\u001djKG\rV\u000b\u0016N\u0017VX\u001eqZE[@px]J\u0013W\u0011}I\u001d\u000b9";
      g[89] = "gA\\q@!c\u001f\u001c!: v\u0000vtEO+\u0010Ec\u00072k\u0003D}:";
      g[90] = "ve\\x.\u0004$n]lN\u001b zAl4\u0019G:\\j(\u001e!?\u000fi%uve\\x.\u0004$n]lN";
      g[91] = ")_Akf:&TJ1\u0004f(AL0hT|\u0007\u0016h=\u0003uQN)9~5BO7\u00043)_Rjys:^LW";
      g[92] = "\u000e^\bT]\u0017R_\u001aR;\u0016\u0007A(\u0004DyZQ\u001b\u0013\u0006\u0004\u001aB\u001a\r;";
      g[93] = "\u007f\u00054h7\n?\u001crbF\u0011FGi(7\u0019+\u00114 ?xy\u001d|)'\u0015/@t!F";
      g[94] = "T 1~'h^,;z\u0019ı5&h{\u007fiS#;xr\u0002[vflwc^b1t\u0019";
      g[95] = "WDy3L3W^\u007f*)Ų6]!$@aMG2&H\f";
      g[96] = "4UU)pltL\u0013#\u0001ϒ\r\u0017Su}y1B\u0014tk";
      g[97] = "Gm\u0017f#\u0000\u001bl\u0005`E\u0015Nr76:n\u0013b\u0004!x\u0013Sq\u0005?E\u0000Ib\u001e1$\u0005]5\u0006_";
      g[98] = "XpE\u0013\u0003c\n{D\u0007cv\u0004{[nYp\u0006sL\b\\#\u0005~'_\u0006p\u0014uV\r\rq\u0000\u0015";
      g[99] = "\u0007i k6\u0011Ub!\u007fV\nKm&zV]P5x+-\u001cJo.\u0016";
      g[100] = "d+T`Z\u0003b>Ao+\fl7Wn|[3k\u000b\u0002H\u0006a%JbA\u00103'";
      g[101] = "yE\rW0\u0012}[AU]\u0011~U\u001c\n1#(\u0017@Pat#E\u001e\u0013`\tcV\u001f\r]";
      g[102] = "lw\u0002^2L>|\u0003JRW4y\u0003\\;G1i`\u00190R;y\u0006\u001ccQ6\u0012QF0@=c\u0003M1T]";
      g[103] = "\f]Dx]\u001fU\u0005U{2¶0\u001f\u00147S\u0013W\u000bF:K}";
      g[104] = "7W\u001d\u0007\u00151jT\u001eEi/g\u0012?\u001c\u0011=vnC\u001cPz7\u0015\u0002\u0006\n,\n";
      g[105] = "%\fZE(\be\u0015\u001cOYĄ\u001cN\\\u0019%\u001d \u001b\u001b\u00183";
      g[106] = "S2''y%\\h6~H'U\f?6/ Om9#:/";
      g[107] = "\u0000=mI/\u0016@$+C^±9y(An\u0015K91\u0007d";
      g[108] = "2\\\u0005`\u0017UoX\u0019u|^1^\u0010r\u0011t>F,m\u0015E+{\u000fk\u001dY+A\u0011~|\u00055O\u0011z\u001a\u0000fL\u001c\u0011";
      g[109] = "U\u0016d~x\u001e\u0003\u0016a?\u0012YVT[(m\"\u000bDh?/_KWi!\u0012LQDr/sIE\u0013jA";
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
               var12 = D(105962148969243L, 0L);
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
               var23 = D(105962148969243L, 0L);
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
               var23 = D(105962148969243L, 0L);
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
         if (var8 != 202 && var8 != 233 && var8 != 251 && var8 != 'k') {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 238) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 199) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 202) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 233) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 251) {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_1ECB3E" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
