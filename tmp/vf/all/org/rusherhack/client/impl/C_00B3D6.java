package org.rusherhack.client.impl;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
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
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.C_D4316F;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.config.JsonConfiguration;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.system.Fonts;
import org.rusherhack.client.api.system.IWindowManager;
import org.rusherhack.client.api.ui.window.WindowHandlerBase;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.local.LocalAccess;

public final class C_00B3D6 implements IWindowManager, JsonSerializable {
   private final Set<Window> ȣ;
   private final JsonConfiguration ʆ;
   private static int ŵ;
   private static final long b = C_D10D50.a(-2395465643996562122L, -8138124404911858332L, MethodHandles.lookup().lookupClass()).a(117744482750038L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final Object[] h = new Object[94];
   private static final String[] i = new String[94];

   public C_00B3D6() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_00B3D6.b J
      // 003: ldc2_w 113213445238191
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w 5970203201839741202
      // 00b: lload 1
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_00B3D6.ӱ ()I
      // 011: aload 0
      // 012: dup
      // 013: dup_x1
      // 014: dup2
      // 015: sipush 3662
      // 018: ldc2_w 3661157340192377745
      // 01b: lload 1
      // 01c: lxor
      // 01d: pop2
      // 01e: pop
      // 01f: ldc "^]GPFCZ"
      // 021: aload 0
      // 022: dup_x1
      // 023: invokespecial java/lang/Object.<init> ()V
      // 026: ldc2_w 5963245360853020364
      // 029: lload 1
      // 02a: pop2
      // 02b: pop2
      // 02c: checkcast java/lang/String
      // 02f: sipush 9673
      // 032: ldc2_w 9190717387493875735
      // 035: lload 1
      // 036: lxor
      // 037: pop2
      // 038: pop
      // 039: ldc "$&1(=3"
      // 03b: ldc2_w 5971329070604263403
      // 03e: lload 1
      // 03f: pop2
      // 040: pop2
      // 041: checkcast java/lang/String
      // 044: invokestatic org/rusherhack/core/event/subscribe/SubscriberBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // 047: ldc2_w 5964927585301821831
      // 04a: lload 1
      // 04b: pop2
      // 04c: pop2
      // 04d: checkcast java/lang/String
      // 050: checkcast java/lang/String
      // 053: invokestatic org/rusherhack/client/api/config/JsonConfiguration.createConfiguration (Ljava/lang/String;Ljava/lang/String;)Lorg/rusherhack/client/api/config/JsonConfiguration;
      // 056: putfield org/rusherhack/client/impl/C_00B3D6.ʆ Lorg/rusherhack/client/api/config/JsonConfiguration;
      // 059: new java/util/LinkedHashSet
      // 05c: aload 0
      // 05d: dup_x2
      // 05e: dup
      // 05f: pop2
      // 060: dup
      // 061: invokespecial java/util/LinkedHashSet.<init> ()V
      // 064: ldc2_w 5971476096149035432
      // 067: lload 1
      // 068: pop2
      // 069: pop2
      // 06a: checkcast java/util/Set
      // 06d: invokestatic java/util/Collections.synchronizedSet (Ljava/util/Set;)Ljava/util/Set;
      // 070: putfield org/rusherhack/client/impl/C_00B3D6.ȣ Ljava/util/Set;
      // 073: new org/rusherhack/client/impl/C_4DBC7D
      // 076: aload 0
      // 077: dup
      // 078: pop2
      // 079: dup
      // 07a: invokespecial org/rusherhack/client/impl/C_4DBC7D.<init> ()V
      // 07d: ldc2_w 5963268382981779232
      // 080: lload 1
      // 081: pop2
      // 082: pop2
      // 083: checkcast org/rusherhack/client/api/feature/window/Window
      // 086: invokevirtual org/rusherhack/client/impl/C_00B3D6.ҁ (Lorg/rusherhack/client/api/feature/window/Window;)V
      // 089: new org/rusherhack/client/impl/C_34358E
      // 08c: aload 0
      // 08d: dup
      // 08e: pop2
      // 08f: dup
      // 090: invokespecial org/rusherhack/client/impl/C_34358E.<init> ()V
      // 093: ldc2_w 5963268382981779232
      // 096: lload 1
      // 097: pop2
      // 098: pop2
      // 099: checkcast org/rusherhack/client/api/feature/window/Window
      // 09c: invokevirtual org/rusherhack/client/impl/C_00B3D6.ҁ (Lorg/rusherhack/client/api/feature/window/Window;)V
      // 09f: new org/rusherhack/client/impl/C_49536B
      // 0a2: aload 0
      // 0a3: dup
      // 0a4: pop2
      // 0a5: dup
      // 0a6: invokespecial org/rusherhack/client/impl/C_49536B.<init> ()V
      // 0a9: ldc2_w 5963268382981779232
      // 0ac: lload 1
      // 0ad: pop2
      // 0ae: pop2
      // 0af: checkcast org/rusherhack/client/api/feature/window/Window
      // 0b2: invokevirtual org/rusherhack/client/impl/C_00B3D6.ҁ (Lorg/rusherhack/client/api/feature/window/Window;)V
      // 0b5: new org/rusherhack/client/impl/C_E7E43C
      // 0b8: aload 0
      // 0b9: dup
      // 0ba: pop2
      // 0bb: dup
      // 0bc: invokespecial org/rusherhack/client/impl/C_E7E43C.<init> ()V
      // 0bf: ldc2_w 5963268382981779232
      // 0c2: lload 1
      // 0c3: pop2
      // 0c4: pop2
      // 0c5: checkcast org/rusherhack/client/api/feature/window/Window
      // 0c8: invokevirtual org/rusherhack/client/impl/C_00B3D6.ҁ (Lorg/rusherhack/client/api/feature/window/Window;)V
      // 0cb: new org/rusherhack/client/impl/C_D41B8A
      // 0ce: aload 0
      // 0cf: dup
      // 0d0: pop2
      // 0d1: dup
      // 0d2: invokespecial org/rusherhack/client/impl/C_D41B8A.<init> ()V
      // 0d5: ldc2_w 5963268382981779232
      // 0d8: lload 1
      // 0d9: pop2
      // 0da: pop2
      // 0db: checkcast org/rusherhack/client/api/feature/window/Window
      // 0de: invokevirtual org/rusherhack/client/impl/C_00B3D6.ҁ (Lorg/rusherhack/client/api/feature/window/Window;)V
      // 0e1: istore 3
      // 0e2: ldc2_w 5971258520395741719
      // 0e5: lload 1
      // 0e6: pop2
      // 0e7: pop2
      // 0e8: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 0eb: ldc2_w 5963853229719011588
      // 0ee: lload 1
      // 0ef: pop2
      // 0f0: pop2
      // 0f1: invokevirtual org/rusherhack/client/C_D4316F.ʬ ()Lorg/rusherhack/client/impl/C_75C6FC;
      // 0f4: aload 0
      // 0f5: ldc2_w 5971123172507046577
      // 0f8: lload 1
      // 0f9: pop2
      // 0fa: pop2
      // 0fb: getfield org/rusherhack/client/impl/C_00B3D6.ʆ Lorg/rusherhack/client/api/config/JsonConfiguration;
      // 0fe: aload 0
      // 0ff: ldc2_w 5964536040886984098
      // 102: lload 1
      // 103: pop2
      // 104: pop2
      // 105: checkcast org/rusherhack/core/serialize/ISerializable
      // 108: checkcast org/rusherhack/client/api/config/Configuration
      // 10b: invokevirtual org/rusherhack/client/impl/C_75C6FC.registerConfig (Lorg/rusherhack/client/api/config/Configuration;Lorg/rusherhack/core/serialize/ISerializable;)V
      // 10e: iload 3
      // 10f: ifne 149
      // 112: ldc2_w 5970657959768341858
      // 115: lload 1
      // 116: pop2
      // 117: pop2
      // 118: invokestatic org/rusherhack/core/setting/Setting.ϓ ()Z
      // 11b: ifeq 13f
      // 11e: goto 12e
      // 121: ldc2_w 5971155409045528983
      // 124: lload 1
      // 125: pop2
      // 126: pop2
      // 127: checkcast net/minecraft/class_151
      // 12a: invokestatic org/rusherhack/client/impl/C_00B3D6.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 12d: athrow
      // 12e: bipush 0
      // 12f: goto 140
      // 132: ldc2_w 5971155409045528983
      // 135: lload 1
      // 136: pop2
      // 137: pop2
      // 138: checkcast net/minecraft/class_151
      // 13b: invokestatic org/rusherhack/client/impl/C_00B3D6.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 13e: athrow
      // 13f: bipush 1
      // 140: ldc2_w 5970976673425599051
      // 143: lload 1
      // 144: pop2
      // 145: pop2
      // 146: invokestatic org/rusherhack/core/setting/Setting.Ǭ (Z)V
      // 149: return
   }

   @Override
   public Optional<Window> getFeature(String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_00B3D6.b J
      // 03: ldc2_w 125151280836125
      // 06: lxor
      // 07: lstore 2
      // 08: aload 0
      // 09: astore 6
      // 0b: ldc2_w -7968984254665033056
      // 0e: lload 2
      // 0f: pop2
      // 10: pop2
      // 11: invokestatic org/rusherhack/client/impl/C_00B3D6.ӱ ()I
      // 14: aload 6
      // 16: ldc2_w -7965067900370130358
      // 19: lload 2
      // 1a: pop2
      // 1b: pop2
      // 1c: getfield org/rusherhack/client/impl/C_00B3D6.ȣ Ljava/util/Set;
      // 1f: ldc2_w -7966724755087405760
      // 22: lload 2
      // 23: pop2
      // 24: pop2
      // 25: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 2a: astore 5
      // 2c: istore 4
      // 2e: aload 5
      // 30: ldc2_w -7966795909270901404
      // 33: lload 2
      // 34: pop2
      // 35: pop2
      // 36: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 3b: ifeq d2
      // 3e: aload 5
      // 40: ldc2_w -7966122004570473360
      // 43: lload 2
      // 44: pop2
      // 45: pop2
      // 46: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 4b: checkcast org/rusherhack/client/api/feature/window/Window
      // 4e: dup
      // 4f: astore 9
      // 51: ldc2_w -7964952559864346559
      // 54: lload 2
      // 55: pop2
      // 56: pop2
      // 57: invokeinterface org/rusherhack/core/interfaces/INamed.getAliases ()[Ljava/lang/String; 1
      // 5c: dup
      // 5d: astore 7
      // 5f: arraylength
      // 60: istore 8
      // 62: bipush 3
      // 63: bipush 3
      // 64: ixor
      // 65: bipush 1
      // 66: dup
      // 67: pop2
      // 68: dup
      // 69: istore 0
      // 6a: iload 8
      // 6c: if_icmpge 2e
      // 6f: aload 7
      // 71: iload 0
      // 72: aaload
      // 73: aload 1
      // 74: ldc2_w -7966267199785187326
      // 77: lload 2
      // 78: pop2
      // 79: pop2
      // 7a: checkcast java/lang/String
      // 7d: invokevirtual java/lang/String.equalsIgnoreCase (Ljava/lang/String;)Z
      // 80: iload 4
      // 82: ifeq 68
      // 85: goto 95
      // 88: ldc2_w -7966910545598914011
      // 8b: lload 2
      // 8c: pop2
      // 8d: pop2
      // 8e: checkcast net/minecraft/class_151
      // 91: invokestatic org/rusherhack/client/impl/C_00B3D6.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 94: athrow
      // 95: iload 4
      // 97: ifeq 3b
      // 9a: iload 4
      // 9c: ifeq cf
      // 9f: ifeq cb
      // a2: goto b2
      // a5: ldc2_w -7966910545598914011
      // a8: lload 2
      // a9: pop2
      // aa: pop2
      // ab: checkcast net/minecraft/class_151
      // ae: invokestatic org/rusherhack/client/impl/C_00B3D6.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // b1: athrow
      // b2: aload 9
      // b4: ldc2_w -7967041527280130243
      // b7: lload 2
      // b8: pop2
      // b9: pop2
      // ba: invokestatic java/util/Optional.of (Ljava/lang/Object;)Ljava/util/Optional;
      // bd: areturn
      // be: ldc2_w -7966910545598914011
      // c1: lload 2
      // c2: pop2
      // c3: pop2
      // c4: checkcast net/minecraft/class_151
      // c7: invokestatic org/rusherhack/client/impl/C_00B3D6.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // ca: athrow
      // cb: iinc 0 1
      // ce: iload 0
      // cf: goto 6a
      // d2: ldc2_w -7968900426779919802
      // d5: lload 2
      // d6: pop2
      // d7: pop2
      // d8: invokestatic java/util/Optional.empty ()Ljava/util/Optional;
      // db: areturn
   }

   @Override
   public void popupWindow(Window param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_00B3D6.b J
      // 03: ldc2_w 25706857556537
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 6145870173032667408
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_00B3D6.Ő ()I
      // 11: istore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: iload 4
      // 19: ifne 91
      // 1c: ldc2_w 6147853955295032569
      // 1f: lload 2
      // 20: pop2
      // 21: pop2
      // 22: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 25: ldc2_w 6148737756776620212
      // 28: lload 2
      // 29: pop2
      // 2a: pop2
      // 2b: getfield net/minecraft/class_310.field_1755 Lnet/minecraft/class_437;
      // 2e: instanceof org/rusherhack/client/impl/C_0DF0B1
      // 31: ifne 83
      // 34: goto 44
      // 37: ldc2_w 6146216827203397121
      // 3a: lload 2
      // 3b: pop2
      // 3c: pop2
      // 3d: checkcast net/minecraft/class_151
      // 40: invokestatic org/rusherhack/client/impl/C_00B3D6.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 43: athrow
      // 44: ldc2_w 6147853955295032569
      // 47: lload 2
      // 48: pop2
      // 49: pop2
      // 4a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 4d: new org/rusherhack/client/impl/C_6A1E03
      // 50: dup
      // 51: aload 0
      // 52: ldc2_w 6147853955295032569
      // 55: lload 2
      // 56: pop2
      // 57: pop2
      // 58: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 5b: ldc2_w 6148737756776620212
      // 5e: lload 2
      // 5f: pop2
      // 60: pop2
      // 61: getfield net/minecraft/class_310.field_1755 Lnet/minecraft/class_437;
      // 64: invokespecial org/rusherhack/client/impl/C_6A1E03.<init> (Lorg/rusherhack/client/api/feature/window/Window;Lnet/minecraft/class_437;)V
      // 67: ldc2_w 6145660084004710905
      // 6a: lload 2
      // 6b: pop2
      // 6c: pop2
      // 6d: checkcast net/minecraft/class_437
      // 70: invokevirtual net/minecraft/class_310.method_1507 (Lnet/minecraft/class_437;)V
      // 73: goto 83
      // 76: ldc2_w 6146216827203397121
      // 79: lload 2
      // 7a: pop2
      // 7b: pop2
      // 7c: checkcast net/minecraft/class_151
      // 7f: invokestatic org/rusherhack/client/impl/C_00B3D6.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 82: athrow
      // 83: aload 1
      // 84: aload 0
      // 85: ldc2_w 6147109017834737761
      // 88: lload 2
      // 89: pop2
      // 8a: pop2
      // 8b: checkcast org/rusherhack/client/api/feature/window/Window
      // 8e: invokevirtual org/rusherhack/client/impl/C_00B3D6.moveToTop (Lorg/rusherhack/client/api/feature/window/Window;)V
      // 91: return
   }

   public boolean β(JsonElement param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_00B3D6.b J
      // 003: ldc2_w 47305735822878
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -2202902077782397641
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_00B3D6.Ő ()I
      // 011: istore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 0
      // 018: ldc2_w -2201775423243132626
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: invokevirtual com/google/gson/JsonElement.isJsonArray ()Z
      // 021: iload 4
      // 023: ifne 151
      // 026: ifeq 14d
      // 029: goto 039
      // 02c: ldc2_w -2203241237564878298
      // 02f: lload 2
      // 030: pop2
      // 031: pop2
      // 032: checkcast net/minecraft/class_151
      // 035: invokestatic org/rusherhack/client/impl/C_00B3D6.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 038: athrow
      // 039: aload 0
      // 03a: ldc2_w -2202861957742913042
      // 03d: lload 2
      // 03e: pop2
      // 03f: pop2
      // 040: invokevirtual com/google/gson/JsonElement.getAsJsonArray ()Lcom/google/gson/JsonArray;
      // 043: ldc2_w -2201565901737905357
      // 046: lload 2
      // 047: pop2
      // 048: pop2
      // 049: invokevirtual com/google/gson/JsonArray.iterator ()Ljava/util/Iterator;
      // 04c: astore 0
      // 04d: aload 0
      // 04e: ldc2_w -2201385549272965785
      // 051: lload 2
      // 052: pop2
      // 053: pop2
      // 054: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 059: ifeq 148
      // 05c: aload 0
      // 05d: ldc2_w -2201700654612738957
      // 060: lload 2
      // 061: pop2
      // 062: pop2
      // 063: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 068: checkcast com/google/gson/JsonElement
      // 06b: dup
      // 06c: astore 5
      // 06e: iload 4
      // 070: ifne 0b7
      // 073: ldc2_w -2203038109694011006
      // 076: lload 2
      // 077: pop2
      // 078: pop2
      // 079: invokevirtual com/google/gson/JsonElement.isJsonObject ()Z
      // 07c: iload 4
      // 07e: ifne 14c
      // 081: goto 091
      // 084: ldc2_w -2203241237564878298
      // 087: lload 2
      // 088: pop2
      // 089: pop2
      // 08a: checkcast net/minecraft/class_151
      // 08d: invokestatic org/rusherhack/client/impl/C_00B3D6.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 090: athrow
      // 091: ifne 0b5
      // 094: goto 0a4
      // 097: ldc2_w -2203241237564878298
      // 09a: lload 2
      // 09b: pop2
      // 09c: pop2
      // 09d: checkcast net/minecraft/class_151
      // 0a0: invokestatic org/rusherhack/client/impl/C_00B3D6.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0a3: athrow
      // 0a4: aload 0
      // 0a5: goto 04e
      // 0a8: ldc2_w -2203241237564878298
      // 0ab: lload 2
      // 0ac: pop2
      // 0ad: pop2
      // 0ae: checkcast net/minecraft/class_151
      // 0b1: invokestatic org/rusherhack/client/impl/C_00B3D6.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b4: athrow
      // 0b5: aload 5
      // 0b7: ldc2_w -2203766773109917524
      // 0ba: lload 2
      // 0bb: pop2
      // 0bc: pop2
      // 0bd: invokevirtual com/google/gson/JsonElement.getAsJsonObject ()Lcom/google/gson/JsonObject;
      // 0c0: dup
      // 0c1: astore 5
      // 0c3: sipush 29284
      // 0c6: ldc2_w 8603376605315941385
      // 0c9: lload 2
      // 0ca: lxor
      // 0cb: pop2
      // 0cc: pop
      // 0cd: ldc_w "ZHYL"
      // 0d0: ldc2_w -2201985348121633411
      // 0d3: lload 2
      // 0d4: pop2
      // 0d5: pop2
      // 0d6: checkcast java/lang/String
      // 0d9: invokestatic org/rusherhack/client/api/utils/InputBuilder.$ (Ljava/lang/String;)Ljava/lang/String;
      // 0dc: ldc2_w -2200727613302853162
      // 0df: lload 2
      // 0e0: pop2
      // 0e1: pop2
      // 0e2: checkcast java/lang/String
      // 0e5: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 0e8: ldc2_w -2202189779186466707
      // 0eb: lload 2
      // 0ec: pop2
      // 0ed: pop2
      // 0ee: invokevirtual com/google/gson/JsonElement.getAsString ()Ljava/lang/String;
      // 0f1: astore 6
      // 0f3: aload 1
      // 0f4: aload 6
      // 0f6: ldc2_w -2201970487860404511
      // 0f9: lload 2
      // 0fa: pop2
      // 0fb: pop2
      // 0fc: checkcast java/lang/String
      // 0ff: invokevirtual org/rusherhack/client/impl/C_00B3D6.getFeature (Ljava/lang/String;)Ljava/util/Optional;
      // 102: dup
      // 103: astore 6
      // 105: ldc2_w -2203558799255654918
      // 108: lload 2
      // 109: pop2
      // 10a: pop2
      // 10b: invokevirtual java/util/Optional.isPresent ()Z
      // 10e: iload 4
      // 110: ifne 142
      // 113: ifeq 04d
      // 116: goto 126
      // 119: ldc2_w -2203241237564878298
      // 11c: lload 2
      // 11d: pop2
      // 11e: pop2
      // 11f: checkcast net/minecraft/class_151
      // 122: invokestatic org/rusherhack/client/impl/C_00B3D6.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 125: athrow
      // 126: aload 6
      // 128: ldc2_w -2203422957749491266
      // 12b: lload 2
      // 12c: pop2
      // 12d: pop2
      // 12e: invokevirtual java/util/Optional.get ()Ljava/lang/Object;
      // 131: checkcast org/rusherhack/client/api/feature/window/Window
      // 134: aload 5
      // 136: ldc2_w -2201452950041999048
      // 139: lload 2
      // 13a: pop2
      // 13b: pop2
      // 13c: checkcast com/google/gson/JsonElement
      // 13f: invokevirtual org/rusherhack/client/api/feature/window/Window.deserialize (Lcom/google/gson/JsonElement;)Z
      // 142: pop
      // 143: iload 4
      // 145: ifeq 04d
      // 148: bipush 1
      // 149: dup
      // 14a: dup
      // 14b: pop2
      // 14c: ireturn
      // 14d: bipush 0
      // 14e: bipush 1
      // 14f: dup
      // 150: pop2
      // 151: ireturn
   }

   @Override
   public WindowHandlerBase getWindowHandler() {
      long var1 = b ^ 34899997535211L;
      long var10000 = 1484589973052931155L;
      long var10001 = 1485202857868242457L;
      C_B4FC8B var3 = C_D4316F.π.Է();
      var10001 = 1486130016104188163L;
      return var3.getWindowHandler();
   }

   public void ҁ(Window var1) {
      long var2 = b ^ 52846944310497L;
      long var10001 = 7749047003046645942L;
      long var10002 = 7749449552239467441L;
      this.ȣ.add(var1);
      var10001 = 7750832515070182233L;
      var10002 = 7750472435075042524L;
      C_9A59AA var7 = C_D4316F.π.Ĥ();
      long var10003 = 7749703848935247867L;
      var7.register(var1);
   }

   @Override
   public void moveToTop(Window param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_00B3D6.b J
      // 003: ldc2_w 77844600328235
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -5810122815405210474
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_00B3D6.ӱ ()I
      // 011: istore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: iload 4
      // 019: ifeq 0ff
      // 01c: ldc2_w -5817593863416852757
      // 01f: lload 2
      // 020: pop2
      // 021: pop2
      // 022: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 025: ldc2_w -5816709237343053146
      // 028: lload 2
      // 029: pop2
      // 02a: pop2
      // 02b: getfield net/minecraft/class_310.field_1755 Lnet/minecraft/class_437;
      // 02e: instanceof org/rusherhack/client/impl/C_0DF0B1
      // 031: ifeq 0ef
      // 034: goto 044
      // 037: ldc2_w -5811352099541197805
      // 03a: lload 2
      // 03b: pop2
      // 03c: pop2
      // 03d: checkcast net/minecraft/class_151
      // 040: invokestatic org/rusherhack/client/impl/C_00B3D6.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 043: athrow
      // 044: aload 1
      // 045: ldc2_w -5818558438691482500
      // 048: lload 2
      // 049: pop2
      // 04a: pop2
      // 04b: getfield org/rusherhack/client/impl/C_00B3D6.ȣ Ljava/util/Set;
      // 04e: aload 0
      // 04f: ldc2_w -5817711282585944869
      // 052: lload 2
      // 053: pop2
      // 054: pop2
      // 055: invokeinterface java/util/Set.remove (Ljava/lang/Object;)Z 2
      // 05a: aload 1
      // 05b: ldc2_w -5818558438691482500
      // 05e: lload 2
      // 05f: pop2
      // 060: pop2
      // 061: getfield org/rusherhack/client/impl/C_00B3D6.ȣ Ljava/util/Set;
      // 064: aload 0
      // 065: ldc2_w -5818116820596629637
      // 068: lload 2
      // 069: pop2
      // 06a: pop2
      // 06b: invokeinterface java/util/Set.add (Ljava/lang/Object;)Z 2
      // 070: aload 1
      // 071: ldc2_w -5818558438691482500
      // 074: lload 2
      // 075: pop2
      // 076: pop2
      // 077: getfield org/rusherhack/client/impl/C_00B3D6.ȣ Ljava/util/Set;
      // 07a: ldc2_w -5816762767375895690
      // 07d: lload 2
      // 07e: pop2
      // 07f: pop2
      // 080: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 085: astore 5
      // 087: pop2
      // 088: aload 5
      // 08a: ldc2_w -5816831804145118382
      // 08d: lload 2
      // 08e: pop2
      // 08f: pop2
      // 090: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 095: ifeq 0ef
      // 098: aload 5
      // 09a: ldc2_w -5817365244141092282
      // 09d: lload 2
      // 09e: pop2
      // 09f: pop2
      // 0a0: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0a5: checkcast org/rusherhack/client/api/feature/window/Window
      // 0a8: dup
      // 0a9: astore 6
      // 0ab: iload 4
      // 0ad: ifeq 0f0
      // 0b0: iload 4
      // 0b2: ifeq 0db
      // 0b5: goto 0c5
      // 0b8: ldc2_w -5811352099541197805
      // 0bb: lload 2
      // 0bc: pop2
      // 0bd: pop2
      // 0be: checkcast net/minecraft/class_151
      // 0c1: invokestatic org/rusherhack/client/impl/C_00B3D6.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c4: athrow
      // 0c5: aload 0
      // 0c6: if_acmpeq 088
      // 0c9: goto 0d9
      // 0cc: ldc2_w -5811352099541197805
      // 0cf: lload 2
      // 0d0: pop2
      // 0d1: pop2
      // 0d2: checkcast net/minecraft/class_151
      // 0d5: invokestatic org/rusherhack/client/impl/C_00B3D6.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d8: athrow
      // 0d9: aload 6
      // 0db: bipush 2
      // 0dc: bipush 5
      // 0dd: iand
      // 0de: bipush 1
      // 0df: dup
      // 0e0: pop2
      // 0e1: ldc2_w -5818337832673571151
      // 0e4: lload 2
      // 0e5: pop2
      // 0e6: pop2
      // 0e7: invokevirtual org/rusherhack/client/api/feature/window/Window.setFocused (Z)V
      // 0ea: iload 4
      // 0ec: ifne 088
      // 0ef: aload 0
      // 0f0: bipush 5
      // 0f1: bipush 2
      // 0f2: ishr
      // 0f3: dup
      // 0f4: dup
      // 0f5: pop2
      // 0f6: ldc2_w -5818337832673571151
      // 0f9: lload 2
      // 0fa: pop2
      // 0fb: pop2
      // 0fc: invokevirtual org/rusherhack/client/api/feature/window/Window.setFocused (Z)V
      // 0ff: ldc2_w -5811849153126973210
      // 102: lload 2
      // 103: pop2
      // 104: pop2
      // 105: invokestatic org/rusherhack/core/setting/Setting.ϓ ()Z
      // 108: ifne 129
      // 10b: iinc 4 1
      // 10e: iload 4
      // 110: ldc2_w -5810918472845996470
      // 113: lload 2
      // 114: pop2
      // 115: pop2
      // 116: invokestatic org/rusherhack/client/impl/C_00B3D6.ë (I)V
      // 119: goto 129
      // 11c: ldc2_w -5811352099541197805
      // 11f: lload 2
      // 120: pop2
      // 121: pop2
      // 122: checkcast net/minecraft/class_151
      // 125: invokestatic org/rusherhack/client/impl/C_00B3D6.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 128: athrow
      // 129: return
   }

   @Override
   public IFontRenderer getFontRenderer() {
      long var1 = b ^ 65901459233023L;
      long var10000 = -1759123374958651454L;
      Fonts var3 = RusherHackAPI.fonts();
      long var10001 = -1760002286790020380L;
      return var3.getWindowFontRenderer();
   }

   @Override
   public Iterable<Window> getFeatures() {
      long var1 = b ^ 71441069071560L;
      long var10001 = -2043695416931116897L;
      return this.ȣ;
   }

   @Override
   public List<Window> getVisibleWindows() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_00B3D6.b J
      // 03: ldc2_w 17036296454676
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -4800549512315185495
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_00B3D6.ӱ ()I
      // 11: istore 3
      // 12: aload 0
      // 13: astore 4
      // 15: ldc2_w -4792805793077535532
      // 18: lload 1
      // 19: pop2
      // 1a: pop2
      // 1b: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1e: ldc2_w -4793610704013162343
      // 21: lload 1
      // 22: pop2
      // 23: pop2
      // 24: getfield net/minecraft/class_310.field_1755 Lnet/minecraft/class_437;
      // 27: dup
      // 28: astore 0
      // 29: iload 3
      // 2a: ifeq 54
      // 2d: instanceof org/rusherhack/client/impl/C_6A1E03
      // 30: ifeq 6a
      // 33: goto 43
      // 36: ldc2_w -4798963926424990164
      // 39: lload 1
      // 3a: pop2
      // 3b: pop2
      // 3c: checkcast net/minecraft/class_151
      // 3f: invokestatic org/rusherhack/client/impl/C_00B3D6.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 42: athrow
      // 43: aload 0
      // 44: goto 54
      // 47: ldc2_w -4798963926424990164
      // 4a: lload 1
      // 4b: pop2
      // 4c: pop2
      // 4d: checkcast net/minecraft/class_151
      // 50: invokestatic org/rusherhack/client/impl/C_00B3D6.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 53: athrow
      // 54: checkcast org/rusherhack/client/impl/C_6A1E03
      // 57: ldc2_w -4792392167567281977
      // 5a: lload 1
      // 5b: pop2
      // 5c: pop2
      // 5d: invokevirtual org/rusherhack/client/impl/C_6A1E03.ç ()Lorg/rusherhack/client/api/feature/window/Window;
      // 60: ldc2_w -4792852952428233968
      // 63: lload 1
      // 64: pop2
      // 65: pop2
      // 66: invokestatic java/util/List.of (Ljava/lang/Object;)Ljava/util/List;
      // 69: areturn
      // 6a: aload 4
      // 6c: invokespecial org/rusherhack/client/api/system/IWindowManager.getVisibleWindows ()Ljava/util/List;
      // 6f: areturn
   }

   public JsonElement ź() {
      long var1 = b ^ 13442574019458L;
      JsonArray var3 = new JsonArray();
      long var10001 = -3104922873586241579L;
      var10001 = -3102980273452742433L;
      Iterator var7;
      Iterator var10000 = var7 = this.ȣ.iterator();

      while (true) {
         var10001 = -3103194830157305605L;
         if (!var10000.hasNext()) {
            return var3;
         }

         var10001 = -3103582862019053073L;
         Window var5;
         Window var8 = var5 = (Window)var7.next();

         try {
            int var13 = 3 ^ 3;
            boolean var10003 = true;
            long var10002 = -3101235666489875213L;
            if (!var8.shouldSerialize((boolean)var13)) {
               var10000 = var7;
               continue;
            }
         } catch (class_151 var6) {
            var10001 = -3102798743599503430L;
            throw b(var6);
         }

         long var15 = -3101917235697142049L;
         JsonElement var14 = var5.serialize();
         var15 = -3101162813287889305L;
         var3.add(var14);
         var10000 = var7;
      }
   }

   @Override
   public void closePopup(Window param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_00B3D6.b J
      // 03: ldc2_w 140608202617289
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -8161950942625594656
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_00B3D6.Ő ()I
      // 11: istore 4
      // 13: aload 0
      // 14: astore 5
      // 16: ldc2_w -8168975461780295927
      // 19: lload 2
      // 1a: pop2
      // 1b: pop2
      // 1c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1f: ldc2_w -8168160930113832124
      // 22: lload 2
      // 23: pop2
      // 24: pop2
      // 25: getfield net/minecraft/class_310.field_1755 Lnet/minecraft/class_437;
      // 28: dup
      // 29: astore 0
      // 2a: instanceof org/rusherhack/client/impl/C_6A1E03
      // 2d: iload 4
      // 2f: ifne 77
      // 32: ifeq 60
      // 35: goto 45
      // 38: ldc2_w -8161693352944173583
      // 3b: lload 2
      // 3c: pop2
      // 3d: pop2
      // 3e: checkcast net/minecraft/class_151
      // 41: invokestatic org/rusherhack/client/impl/C_00B3D6.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 44: athrow
      // 45: aload 0
      // 46: checkcast org/rusherhack/client/impl/C_6A1E03
      // 49: ldc2_w -8168495553277664921
      // 4c: lload 2
      // 4d: pop2
      // 4e: pop2
      // 4f: invokevirtual org/rusherhack/client/impl/C_6A1E03.method_25419 ()V
      // 52: return
      // 53: ldc2_w -8161693352944173583
      // 56: lload 2
      // 57: pop2
      // 58: pop2
      // 59: checkcast net/minecraft/class_151
      // 5c: invokestatic org/rusherhack/client/impl/C_00B3D6.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5f: athrow
      // 60: aload 5
      // 62: ldc2_w -8168849397291321954
      // 65: lload 2
      // 66: pop2
      // 67: pop2
      // 68: getfield org/rusherhack/client/impl/C_00B3D6.ȣ Ljava/util/Set;
      // 6b: aload 1
      // 6c: ldc2_w -8169125911131153095
      // 6f: lload 2
      // 70: pop2
      // 71: pop2
      // 72: invokeinterface java/util/Set.remove (Ljava/lang/Object;)Z 2
      // 77: pop
      // 78: return
   }

   @Override
   public IRenderer2D getRenderer() {
      long var1 = b ^ 53230250259212L;
      long var10000 = -3717767581957185629L;
      return RusherHackAPI.getRenderer2D();
   }

   public static void ë(int var0) {
      ŵ = var0;
   }

   public static int ӱ() {
      return ŵ;
   }

   public static int Ő() {
      int var0 = ӱ();

      try {
         return var0 == 0 ? 10 : 0;
      } catch (class_151 var1) {
         throw b(var1);
      }
   }

   static {
      long var9 = b ^ 9523434027304L;
      b();
      long var10001 = 5068860799270037321L;
      ë(122);
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var9 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)((int)(var9 << var1 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[3];
      int var5 = 0;
      String var4 = "Æ\u0094I÷\u0016\u009e;È\n`Ã(4\r_þ\u0010\u008d}Í\u0090¬\u0018\u0096?b\u0097\u0092í\u0017>TH\u0010ê}*\u0086\u0017à¯à¥\u0091R^\u0016ª\u0016¶";
      int var6 = "Æ\u0094I÷\u0016\u009e;È\n`Ã(4\r_þ\u0010\u008d}Í\u0090¬\u0018\u0096?b\u0097\u0092í\u0017>TH\u0010ê}*\u0086\u0017à¯à¥\u0091R^\u0016ª\u0016¶"
         .length();
      char var3 = 16;
      int var2 = -1;

      while (true) {
         byte[] var8 = var0.doFinal(var4.substring(++var2, var2 + var3).getBytes("ISO-8859-1"));
         String var14 = a(var8).intern();
         byte var12 = -1;
         var7[var5++] = var14;
         if ((var2 += var3) >= var6) {
            c = var7;
            d = new String[3];
            return;
         }

         var3 = var4.charAt(var2);
      }
   }

   private static class_151 b(class_151 var0) {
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

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 22287;
      if (d[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])e.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               e.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/C_00B3D6", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = c[var5].getBytes("ISO-8859-1");
         d[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return d[var5];
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = a(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_00B3D6" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (i[var4] != null) {
         return var4;
      } else {
         Object var5 = h[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 13;
               case 1 -> 0;
               case 2 -> 55;
               case 3 -> 58;
               case 4 -> 8;
               case 5 -> 28;
               case 6 -> 4;
               case 7 -> 33;
               case 8 -> 10;
               case 9 -> 39;
               case 10 -> 37;
               case 11 -> 2;
               case 12 -> 22;
               case 13 -> 50;
               case 14 -> 3;
               case 15 -> 21;
               case 16 -> 63;
               case 17 -> 30;
               case 18 -> 52;
               case 19 -> 41;
               case 20 -> 26;
               case 21 -> 53;
               case 22 -> 11;
               case 23 -> 15;
               case 24 -> 61;
               case 25 -> 1;
               case 26 -> 43;
               case 27 -> 48;
               case 28 -> 62;
               case 29 -> 45;
               case 30 -> 36;
               case 31 -> 59;
               case 32 -> 17;
               case 33 -> 27;
               case 34 -> 18;
               case 35 -> 31;
               case 36 -> 56;
               case 37 -> 29;
               case 38 -> 42;
               case 39 -> 51;
               case 40 -> 47;
               case 41 -> 49;
               case 42 -> 57;
               case 43 -> 12;
               case 44 -> 35;
               case 45 -> 46;
               case 46 -> 32;
               case 47 -> 54;
               case 48 -> 9;
               case 49 -> 38;
               case 50 -> 20;
               case 51 -> 25;
               case 52 -> 24;
               case 53 -> 6;
               case 54 -> 7;
               case 55 -> 40;
               case 56 -> 14;
               case 57 -> 23;
               case 58 -> 34;
               case 59 -> 60;
               case 60 -> 44;
               case 61 -> 5;
               case 62 -> 16;
               default -> 19;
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
      h[0] = "_~]q#PCd_-9DSg\u0014<=LUbNq8H@`\u0014Ʈ";
      h[1] = "9T]z\t%%N_&\u001315M\u00147\u001793HNz\u001a ?\b\\1\u001a$#T_z\f98BU#U\u0007?H^;\f";
      h[2] = void.class;
      i[2] = "java/lang/Void";
      h[3] = "2k\u0012KJ<2k\u0005\u0017F3( \u0005\tF&/QWP\u0016";
      h[4] = "\u001e\u0007;\u0014>&\u0015\b*[C>\u0006\u000f#\u0012";
      h[5] = boolean.class;
      i[5] = "java/lang/Boolean";
      h[6] = "@\u0013\u001b6\u0018\u0013^\u001b\u0001y\u007f\u0012O\u0000\f#Y\u0014";
      h[7] = "4\t2(f\b?\u0006#g\u0007\u00064\r'=";
      h[8] = "r0T,/+l8NcR;l";
      h[9] = "\b\u0011\byP|\u0014\u000b\n%Jh\u0004\bA4M{\u0002M\u00069Vl\u0015\u0005\u000e4GzI*!6Ol\u0003";
      h[10] = "wmTz<c\u0002M_u-,\u007fULr$e\u0017";
      h[11] = int.class;
      i[11] = "java/lang/Integer";
      h[12] = "s\u000bLl\u0000>m\u0003V#a;m\u0003UcO'";
      h[13] = "!u%^\u00037=o'\u0002\u0019#-ll\u0013\u001d++i6^Ю";
      h[14] = "fa/j>\u000fz{-6$\u001bjxf' \u0013l}<j%\u0017y\u007ffӤ";
      h[15] = "\u001fH3&@\u0003\u0003R1zZ\u0017\u0013Qzk^\u001f\u0015T &S\u0006\u0019\u0014!a\u001c\u0001\u0019T0gEX'S:l]\u00018[:l^\u0013\u0002x5{W";
      h[16] = "h,\u007fGBlt6}\u001bXxd56\n\\pb0lGQinpk\u0010Cmb36/_ws-";
      h[17] = ")\u0001\u00193@55\u001b\u001boZ!%\u0018P~^)#\u001d\n3S0/]\fx\\$#\u0001P{].2]7[].2!\u001bsV%4\u0016\f";
      h[18] = "\u001d\u00114\\m^\u0001\u000b6\u0000wJ\u0011\b}\u0011sB\u0017\r'\\~[\u001bM\u0001\u0007lC\u0017\u0011\u001b\u0013|@33\u001a";
      h[19] = "R(\u0005]H`^ \u0004\u0016\u0001hB(\u0006]e|^)-\u001fJbT)\u001c";
      h[20] = "*\u0003i\t\u000eh6\u0019kU\u0014|&\u001a D\u0010t \u001fz\t\u001dm,_{S\u0015q6_GI\fh13{N\u0010y \u0003";
      h[21] = "\u000f'\u0011\u0012\u001a\u001a\u0003/\u0010YS\u0012\u001f'\u0012\u00127\u0006\u0003&=N\u000f\u0014\u0015";
      h[22] = "Bqn0w\u0000Nyo{>\bRqm0Z\u001cNpL|z\nBj";
      h[23] = "\u000e\u001f.5XB\u000e\u001f9iTM\u0014T9wTX\u0013%i*\u0005";
      h[24] = "d\u0011\u0018\u0005< d\u0011\u000fY0/~Z\u000fG0:y+X\u0018f";
      h[25] = "\u0003H\b\u001e/T\u001fR\nB5@\u000fQAS1H\tT\u001b\u001e<Q\u0005\u0014(\\2C\rV\u001c";
      h[26] = "Ex{GRjYby\u001bH~Ia2\nOmO$o\fTkCd{Gsz^~u\u0007G";
      h[27] = "\u0000#\u0005`\u0005\u001f\u001c9\u0007<\u001f\u000b\f:L-\u001b\u0003\n?\u0016`\u001e\u0007\u001f=L<";
      h[28] = "\u0002\u0019y^\u0007N\u001e\u0003{\u0002\u001dZ\u000e\u00000\u0013\u0019R\b\u0005j^\u001cV\u001d\u00070ɬ";
      h[29] = "dsX\rLhxiZQV|hj\u0011@Qon/VMJxyg^@[n%HmFXxydQ@[|imZ";
      h[30] = "K_\u0014~\u00109UW\u000e1}#MR\u0007|J%NP\u0011";
      h[31] = "\u0018xm\u0017~\u0016\u0004boKd\u0002\u0014a$Z`\n\u0012d~\u0017e\u000e\u0007f$Â";
      h[32] = "\u0014\\\u001dr\u0003q\bF\u001f.\u0019e\u0018ET?\u001dm\u001e@\u000er\u0010t\u0012\u0000\u00193\u001fb\u0012IT\u0016\u0002k\u0015m\u00152\u0017m\u001c[\b=\u0005m\u0014@";
      h[33] = "2\"*x\u0010D.8($\nP>;c5\rC8~( \u0007_)~>#\u0000B>\"$4\u0007\u001f\u000e%/%\u0001C42($ P.5";
      h[34] = "00\u007f+EK,*}w__<)6f[W:,l+VN6l{jYX6%6FXP9+\u007fpE_++wk";
      h[35] = "!L\u0014O\u0000\u0013=V\u0016\u0013\u001a\u0007-U]\u0002\u001d\u0014+\u0010\u0000\u0004\u0000\u000f/R\u001a\u001b\u0017H\u0007m\u0016\u0013\u001b\u0007\"W\t\u0000\u0010\n+";
      h[36] = "\u0006Q`krn\u0018Yz$\u0010r\u001fD";
      h[37] = "\u001bbp\t0y\u0007xrU*m\u0017{9D.e\u0011~c\t#|\u001d>eB,h\u0011b9n\u0010i\u001atrU'~FT";
      h[38] = "\u000e%\u000e\u00010\u000f\u001a%Q{6\u0018\u001cv2\u001c\u000f\u0018\u001a\u001b\u001c\u001b>\u0004] ^D-\u007f[z\u0015C7\u0013\u001ay\u0017\u0007S";
      h[39] = "b*ai\u000fi4tmhdԴS}ykXb04~t\u0006\u000b";
      h[40] = "\u0001k5c\u0010\u0003\u0017d}'v\u0015\u0000uM4F\u001fWp( G\u001f\b\u0019t9\rD\bu5:\u000f\u0000l";
      h[41] = "jW+\u0014\u0017%<\u001fpD+!mI<MG\u0001`T @O;\u007fCA\u0015\u0011f0L%KKef.}\u0013\u0017goJ#I\u00141\r";
      h[42] = "C9,\u0014Ho\n>3J!c\u001f=\u0011IG`\u0015>\u000eAG`\u0016,4(H~\u0000#+NX2B\u007fN";
      h[43] = "R{@azYFz@>\u0013SS7j!QGY-d0qQU7#4|\u0007\u0000{E\"-\\LK";
      h[44] = "5@\u0012(\u0010\tl\u0017G}u\u0017~tW~\u000e\u001bcP-/OJ8NIq\u0015In,";
      h[45] = "s\\\u0018TIvg\\G.ӓ\u0006/\bGQ\u0015?~\u000bIH*";
      h[46] = "G2!o5R\u001eet:PB\u001a\"\u001eimI\u001c?p.=DK^";
      h[47] = "\u001at*DYtC#\u007f\u0011<fO`i\u000e<;F'.\u001aCb\u0011r{\u007f";
      h[48] = "\\yb \u0000 \u0004p%taǾ=!&y\\xY\u007f|z\n\u001a\u0004|g}\u0005vE\u007fe9a";
      h[49] = "R\u0019X\f.B\u000bN\rYKZ\fuZ\n/V\u0003\u001b\u001dZ\"\u0001bE\u000b\bpX\u001d\u001c\\]%=";
      h[50] = "'\u0005P*\u000563\u0005\u000fP˨F.XV<\u0000 4PN>";
      h[51] = "n\u001cj(\n9z\u001c5R\u0003I8C;1\u0011q`\u001e1jisc\u0013i*Q+>\u00192R";
      h[52] = "2\u0006\u0003\u001c /j\u000fDHAώS^GE|w7\u0000\u001dF*\u0015";
      h[53] = "W-\u0013A\\CC,\u0013\u001e5G@_\u000b\u001dSaQ\u007f\u001d\u0011I&\u0007'LGWBY}O\u00115";
      h[54] = "C\u001f\u0014yY8W\u001e\u0014&02BS>9r&HI>8J4^/\u001a0HfIP\f?\u0000\"/";
      h[55] = "3\u000fQk\u0014F'\u000f\u000e\u0011į6o[\u000enH\u000f>X\u0000ww";
      h[56] = "\u000b!r&Ti\u001f!-\\Ņ\u0019\u000b/qg^|\u001f.q87";
      h[57] = "bO\u0007hn\u001avOX\u0012îj>\u001bXm2So\u0018Vt\rSo\n_va\u0012l\b\u001b\u0012";
      h[58] = "TZ\u0006#6n\\\rPbRrV\u0016\ft>@\u0002WT,RxGVP-3vIZU\u0013kv@R\b\u007f*uB\u0016l";
      h[59] = "Q-\u0017\u00018IE-H{ϡ9Q#\u0014@2\\E\"\u0014\u001f[\u0005\u0007/J\u0019?[],\u001c{";
      h[60] = "\u0017ApX*TA\u001f|YAϾ&\u0016vX!]D@(T ";
      h[61] = "vi\n\u0012Vl-k\b\u0015m!\u0010l\u0016N\u000f3,5[\u0014]\r*&^\u0014S1sk\u0004Fm";
      h[62] = "SYh]\u00105\u0011\u0006{&Tc[XlBN|L9i\u0016L5H\\}\u0017Lj!";
      h[63] = "2MJra\u000b2\rAs\n\u0016'\u0016[qp\n0\u0011B|f6;\f0/6\u0015*\u000bAcp\u0011=p\u000e-r\u0011-\u0001Bkv\u0006V";
      h[64] = "'\tM\u000fq63\bMP\u0018<&EgOC/1XH[\u0018i;\u0001L\n$0v[\u001e4";
      h[65] = "\"#?7 Rt}36KĜ\u0013':l'Pn/c.10";
      h[66] = "LT4\"i\b\u001fP4'QZ!U9\u007f3H\u001d\ft%av\u001b\u001fq%oJBR+wQ";
      h[67] = "N`*\u000e$=Z`utӎMP>'\u000fxv\u0012a4t~,Yf.\u0018?/[\"J";
      h[68] = "\u0003\u000fH'N\u0013ZB\u0012upB@\u0002\u0019!\u000bnV\u0019\u0017?\u001ddP\u0004\u001dEJ_\u0001\u001dNy\u0013\u0012[OpyJ\u0013\u0004\u001d\u0014'\u0010\u0010R\u007f";
      h[69] = "-?g\u0000*;9?8z&&=Oj\u001356;l\u0007@9s#?;\u0019t)q\u00017\u0016vp$~nA#%A";
      h[70] = "lV\"Q+4iK3U@o=F&5}44];[:d9\nZ";
      h[71] = "5\u00065&\u0006X!\u00075yo\\\"t-z\tt#L?lo\u0001c\nk\u007f\u000b_9\t=\u001d";
      h[72] = "n@Q\u0003y1xO\u0019G\u001f/\u007f_SQc)y2\u0015Xg*h\u000f\u0010Ev.\u0003";
      h[73] = "\u0011\u001ap0|\"\u001f\u001c>f\u0018,\u0016\u0003\u0011m~/\u001c\u0000\u0000k~?!\u0012(`u9\u0016\u0005Nfiy\u001dC#bj}\u000b\u007f";
      h[74] = "\u0002\u001c\u00068 ,@C\u0015Csz\u000b\u0011\u0011\"vs\u0011\u000e\u0006Cs'\u0013G\u0002&g&\u0013\u0018k\u007f%+M\u001e\u000f!\u007f(\u001b|";
      h[75] = "\u0004)\u000fOsTRw\u0003N\u0018ʒ5+\u001f\u0012w\u000f\u000e7\u0003Ch6";
      h[76] = "A77\u0014D=Inu\u0002$:N=m\u0003X-YRo\u001dU>\u00195o\u001dI{#km\u0003\u001c$O*n\u0001X@";
      h[77] = "c%k\u0013+bf8z\u0017@?6>U\u001a0#_y)K}=;'sH+_";
      h[78] = "VCL\u0003_n\u001a\u0005H\u0014$~\u0014\u0012N\u0016Xx\u0012\u007f\b\u001f\\{\u0003B\r\u0002M\u007fh";
      h[79] = "\u0004MPw4\u0011\f\u001a\u00066P\u0006\n\u0010^+\u0007QT@\u0007G?\u0014WA\u0004&1\u001a[D";
      h[80] = "&3Q7tWdlBL0\u0001(\u001d['6\u00179?<pqPi1X.+S?S\u0005-0T0?D.2\u0010T";
      h[81] = ">]J'ot5XN-\tô\\\u0012C#r$gP\u001c0\t";
      h[82] = "0$\rg.V;!\tmH\\?e\u0004i$nh$X7y9kx\u001f6,U*{\u001drH";
      h[83] = "_j\u007fn>b\u0013,{yEz\r:\u0007/xw\n7ih(z]V;(y.\u00032erzxa";
      h[84] = "-T:{\u0019X;\u0005a7)Q.G\u0001\u007fY\u0006!\u0005=&\u0014\\s;muJ\u0005*^ytJZC";
      h[85] = "\u001bVU\u0015)\r\u000fV\noɡ}ITM\u00131\f\u0005\u0012I\u0004";
      h[86] = "[[s\u0003wFL\u0006q\r\u000fV]D\u0014\u0010iU]B#\u00075u0Aq\u00190VS\t#\u0002w9";
      h[87] = ">O<?]wrCnk,sm_\u0019fMu{N+\u0002\u0013r1Y/8\u0014v1ZP";
      h[88] = "b \r;j2ht\t:Z/t\u001dNm>#{s\t=3t\u001aeN.1x`o\u001a*0H";
      h[89] = "l\u0005\u0012O\r\u001c C\u0016Xv\u0017?\\\rM\u001bmo\u0004\u000eX\u0017\u0003(T\u0003\u000fvQh\u0005WQ\u0012\u000f2\u0006\u00013";
      h[90] = "\u0006$tEWW\u001c,lG1Z\u0019*{U\\z\u0004!|H^L\u0019.nHVWc}b\u0011S\u000f_$/K\u00011Y7*K\u000f\r\u0000zp\u00191T\u0000!~OWN\b9|)";
      h[91] = "\tf\"Y\f\\\u0017i)\u00004Z\u0002\n$R^\u000f\rs,\u0005\bN";
      h[92] = "@B\u0013t:ZW\u001f\u0011zBKLGRqBON\u001f\u0012n#AHQD\n";
      h[93] = "Z\u0015~\u0011Q\u0006F\t/\u000ehGS\n\"\u0005\u0014PD.$\u0018\u0006\\Qe%\u0007\r\u0005R\u000e;\u0013\u0019P>\u0002:\u0014U\u0001ATrO\u0005=\u0007\u00048F\fQF\u0007:\u0002h";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = h[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4]);
            h[var4] = var5;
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
      } else {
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
   }

   private static Field g(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               h[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     h[var4] = var13;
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
               var12 = f(523578216577036L, 0L);
            }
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
      } else {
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
   }

   private static Method h(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = i[var4];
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
               h[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f(523578216577036L, 0L);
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
                     h[var4] = var19;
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
               var23 = f(523578216577036L, 0L);
            }
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'U' && var8 != 234 && var8 != 'P' && var8 != 'L') {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'v') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 221) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'U') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 234) {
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

   private static Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = b(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_00B3D6" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
