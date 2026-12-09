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
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.BooleanSupplier;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1792;
import net.minecraft.class_2248;
import org.rusherhack.client.џ;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.BlockListSetting;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.ListSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Module_8C7096 extends ToggleableModule {
   private final EnumSetting<Enum_7EDEAC> Ս;
   private final ListSetting<class_2248> р;
   private final ListSetting<class_2248> Ϻ;
   private final NumberSetting<Integer> ѣ;
   public static Module_8C7096 ջ;
   private static final long a = C_D10D50.a(7850525049012400926L, -3878283439296532406L, MethodHandles.lookup().lookupClass()).a(156955974060828L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[96];
   private static final String[] g = new String[96];

   public class_2248 ʞ(class_1792... param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_8C7096.a J
      // 003: ldc2_w 119729920586625
      // 006: lxor
      // 007: lstore 2
      // 008: aload 0
      // 009: astore 5
      // 00b: ldc2_w 2833074687991781095
      // 00e: lload 2
      // 00f: pop2
      // 010: pop2
      // 011: invokestatic org/rusherhack/client/impl/Module_69A968.ʰ ()[Ljava/lang/String;
      // 014: aload 1
      // 015: dup
      // 016: astore 1
      // 017: arraylength
      // 018: istore 7
      // 01a: astore 4
      // 01c: bipush 3
      // 01d: bipush 4
      // 01e: iand
      // 01f: bipush 1
      // 020: dup
      // 021: pop2
      // 022: dup
      // 023: istore 6
      // 025: iload 7
      // 027: if_icmpge 105
      // 02a: aload 1
      // 02b: iload 6
      // 02d: aaload
      // 02e: dup
      // 02f: astore 0
      // 030: instanceof net/minecraft/class_1747
      // 033: aload 4
      // 035: ifnull 06c
      // 038: ifeq 068
      // 03b: goto 04b
      // 03e: ldc2_w 2830727496497122603
      // 041: lload 2
      // 042: pop2
      // 043: pop2
      // 044: checkcast java/lang/MatchException
      // 047: invokestatic org/rusherhack/client/impl/Module_8C7096.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 04a: athrow
      // 04b: aload 0
      // 04c: checkcast net/minecraft/class_1747
      // 04f: dup
      // 050: pop
      // 051: ldc2_w 2830532001900908643
      // 054: lload 2
      // 055: pop2
      // 056: pop2
      // 057: invokevirtual net/minecraft/class_1747.method_7711 ()Lnet/minecraft/class_2248;
      // 05a: areturn
      // 05b: ldc2_w 2830727496497122603
      // 05e: lload 2
      // 05f: pop2
      // 060: pop2
      // 061: checkcast java/lang/MatchException
      // 064: invokestatic org/rusherhack/client/impl/Module_8C7096.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 067: athrow
      // 068: aload 0
      // 069: instanceof net/minecraft/class_1755
      // 06c: aload 4
      // 06e: ifnull 102
      // 071: ifeq 0fd
      // 074: goto 084
      // 077: ldc2_w 2830727496497122603
      // 07a: lload 2
      // 07b: pop2
      // 07c: pop2
      // 07d: checkcast java/lang/MatchException
      // 080: invokestatic org/rusherhack/client/impl/Module_8C7096.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 083: athrow
      // 084: aload 0
      // 085: checkcast net/minecraft/class_1755
      // 088: dup
      // 089: pop
      // 08a: checkcast org/rusherhack/client/api/accessors/world/IMixinBucketItem
      // 08d: ldc2_w 2834040389197971591
      // 090: lload 2
      // 091: pop2
      // 092: pop2
      // 093: invokeinterface org/rusherhack/client/api/accessors/world/IMixinBucketItem.getContent ()Lnet/minecraft/class_3611; 1
      // 098: dup
      // 099: astore 0
      // 09a: aload 4
      // 09c: ifnull 0e1
      // 09f: ldc2_w 2834944886457828538
      // 0a2: lload 2
      // 0a3: pop2
      // 0a4: pop2
      // 0a5: getstatic net/minecraft/class_3612.field_15906 Lnet/minecraft/class_3611;
      // 0a8: if_acmpne 0d0
      // 0ab: goto 0bb
      // 0ae: ldc2_w 2830727496497122603
      // 0b1: lload 2
      // 0b2: pop2
      // 0b3: pop2
      // 0b4: checkcast java/lang/MatchException
      // 0b7: invokestatic org/rusherhack/client/impl/Module_8C7096.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0ba: athrow
      // 0bb: aload 4
      // 0bd: ifnonnull 0fd
      // 0c0: goto 0d0
      // 0c3: ldc2_w 2830727496497122603
      // 0c6: lload 2
      // 0c7: pop2
      // 0c8: pop2
      // 0c9: checkcast java/lang/MatchException
      // 0cc: invokestatic org/rusherhack/client/impl/Module_8C7096.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0cf: athrow
      // 0d0: aload 0
      // 0d1: goto 0e1
      // 0d4: ldc2_w 2830727496497122603
      // 0d7: lload 2
      // 0d8: pop2
      // 0d9: pop2
      // 0da: checkcast java/lang/MatchException
      // 0dd: invokestatic org/rusherhack/client/impl/Module_8C7096.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0e0: athrow
      // 0e1: ldc2_w 2834288802808945737
      // 0e4: lload 2
      // 0e5: pop2
      // 0e6: pop2
      // 0e7: invokevirtual net/minecraft/class_3611.method_15785 ()Lnet/minecraft/class_3610;
      // 0ea: ldc2_w 2831187287561386401
      // 0ed: lload 2
      // 0ee: pop2
      // 0ef: pop2
      // 0f0: invokevirtual net/minecraft/class_3610.method_15759 ()Lnet/minecraft/class_2680;
      // 0f3: ldc2_w 2834428302294181876
      // 0f6: lload 2
      // 0f7: pop2
      // 0f8: pop2
      // 0f9: invokevirtual net/minecraft/class_4970$class_4971.method_26204 ()Lnet/minecraft/class_2248;
      // 0fc: areturn
      // 0fd: iinc 6 1
      // 100: iload 6
      // 102: goto 025
      // 105: aconst_null
      // 106: areturn
   }

   private boolean Ȟ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_8C7096.a J
      // 003: ldc2_w 35155471511530
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w -4955532481993373044
      // 00b: lload 1
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_69A968.ʰ ()[Ljava/lang/String;
      // 011: astore 3
      // 012: aload 0
      // 013: astore 4
      // 015: ldc2_w -4956132508530229251
      // 018: lload 1
      // 019: pop2
      // 01a: pop2
      // 01b: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 01e: ldc2_w -4954262212468091168
      // 021: lload 1
      // 022: pop2
      // 023: pop2
      // 024: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 027: ldc2_w -4955742746628604810
      // 02a: lload 1
      // 02b: pop2
      // 02c: pop2
      // 02d: invokevirtual net/minecraft/class_1309.method_6047 ()Lnet/minecraft/class_1799;
      // 030: ldc2_w -4956199570460848860
      // 033: lload 1
      // 034: pop2
      // 035: pop2
      // 036: invokevirtual net/minecraft/class_1799.method_7960 ()Z
      // 039: aload 3
      // 03a: ifnull 084
      // 03d: ifeq 0b2
      // 040: goto 050
      // 043: ldc2_w -4961928074965626560
      // 046: lload 1
      // 047: pop2
      // 048: pop2
      // 049: checkcast java/lang/MatchException
      // 04c: invokestatic org/rusherhack/client/impl/Module_8C7096.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 04f: athrow
      // 050: ldc2_w -4956132508530229251
      // 053: lload 1
      // 054: pop2
      // 055: pop2
      // 056: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 059: ldc2_w -4954262212468091168
      // 05c: lload 1
      // 05d: pop2
      // 05e: pop2
      // 05f: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 062: ldc2_w -4962183162133103662
      // 065: lload 1
      // 066: pop2
      // 067: pop2
      // 068: invokevirtual net/minecraft/class_1309.method_6079 ()Lnet/minecraft/class_1799;
      // 06b: ldc2_w -4956199570460848860
      // 06e: lload 1
      // 06f: pop2
      // 070: pop2
      // 071: invokevirtual net/minecraft/class_1799.method_7960 ()Z
      // 074: goto 084
      // 077: ldc2_w -4961928074965626560
      // 07a: lload 1
      // 07b: pop2
      // 07c: pop2
      // 07d: checkcast java/lang/MatchException
      // 080: invokestatic org/rusherhack/client/impl/Module_8C7096.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 083: athrow
      // 084: aload 3
      // 085: ifnull 0b1
      // 088: ifeq 0b2
      // 08b: goto 09b
      // 08e: ldc2_w -4961928074965626560
      // 091: lload 1
      // 092: pop2
      // 093: pop2
      // 094: checkcast java/lang/MatchException
      // 097: invokestatic org/rusherhack/client/impl/Module_8C7096.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 09a: athrow
      // 09b: bipush 5
      // 09c: bipush 2
      // 09d: ishr
      // 09e: dup
      // 09f: dup
      // 0a0: pop2
      // 0a1: goto 0b1
      // 0a4: ldc2_w -4961928074965626560
      // 0a7: lload 1
      // 0a8: pop2
      // 0a9: pop2
      // 0aa: checkcast java/lang/MatchException
      // 0ad: invokestatic org/rusherhack/client/impl/Module_8C7096.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0b0: athrow
      // 0b1: ireturn
      // 0b2: aload 4
      // 0b4: bipush 2
      // 0b5: bipush 1
      // 0b6: dup
      // 0b7: pop2
      // 0b8: anewarray 54
      // 0bb: bipush 1
      // 0bc: dup
      // 0bd: pop2
      // 0be: dup
      // 0bf: bipush 2
      // 0c0: bipush 5
      // 0c1: iand
      // 0c2: bipush 1
      // 0c3: dup
      // 0c4: pop2
      // 0c5: ldc2_w -4956132508530229251
      // 0c8: lload 1
      // 0c9: pop2
      // 0ca: pop2
      // 0cb: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0ce: ldc2_w -4954262212468091168
      // 0d1: lload 1
      // 0d2: pop2
      // 0d3: pop2
      // 0d4: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0d7: ldc2_w -4955742746628604810
      // 0da: lload 1
      // 0db: pop2
      // 0dc: pop2
      // 0dd: invokevirtual net/minecraft/class_1309.method_6047 ()Lnet/minecraft/class_1799;
      // 0e0: ldc2_w -4955157132214028823
      // 0e3: lload 1
      // 0e4: pop2
      // 0e5: pop2
      // 0e6: invokevirtual net/minecraft/class_1799.method_7909 ()Lnet/minecraft/class_1792;
      // 0e9: aastore
      // 0ea: dup
      // 0eb: bipush 2
      // 0ec: bipush 3
      // 0ed: ixor
      // 0ee: dup
      // 0ef: dup
      // 0f0: pop2
      // 0f1: ldc2_w -4956132508530229251
      // 0f4: lload 1
      // 0f5: pop2
      // 0f6: pop2
      // 0f7: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0fa: ldc2_w -4954262212468091168
      // 0fd: lload 1
      // 0fe: pop2
      // 0ff: pop2
      // 100: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 103: ldc2_w -4962183162133103662
      // 106: lload 1
      // 107: pop2
      // 108: pop2
      // 109: invokevirtual net/minecraft/class_1309.method_6079 ()Lnet/minecraft/class_1799;
      // 10c: ldc2_w -4955157132214028823
      // 10f: lload 1
      // 110: pop2
      // 111: pop2
      // 112: invokevirtual net/minecraft/class_1799.method_7909 ()Lnet/minecraft/class_1792;
      // 115: aastore
      // 116: ldc2_w -4954208592753045739
      // 119: lload 1
      // 11a: invokedynamic I (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2248; bsm=org/rusherhack/client/impl/Module_8C7096.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11f: dup
      // 120: astore 0
      // 121: aload 3
      // 122: ifnull 15c
      // 125: ifnull 218
      // 128: goto 138
      // 12b: ldc2_w -4961928074965626560
      // 12e: lload 1
      // 12f: pop2
      // 130: pop2
      // 131: checkcast java/lang/MatchException
      // 134: invokestatic org/rusherhack/client/impl/Module_8C7096.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 137: athrow
      // 138: aload 4
      // 13a: ldc2_w -4955335146872883675
      // 13d: lload 1
      // 13e: pop2
      // 13f: pop2
      // 140: getfield org/rusherhack/client/impl/Module_8C7096.Ս Lorg/rusherhack/core/setting/EnumSetting;
      // 143: ldc2_w -4962225143425679836
      // 146: lload 1
      // 147: pop2
      // 148: pop2
      // 149: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 14c: goto 15c
      // 14f: ldc2_w -4961928074965626560
      // 152: lload 1
      // 153: pop2
      // 154: pop2
      // 155: checkcast java/lang/MatchException
      // 158: invokestatic org/rusherhack/client/impl/Module_8C7096.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 15b: athrow
      // 15c: checkcast org/rusherhack/client/impl/Enum_7EDEAC
      // 15f: ldc2_w -4962793735226491918
      // 162: lload 1
      // 163: pop2
      // 164: pop2
      // 165: invokevirtual java/lang/Enum.ordinal ()I
      // 168: aload 3
      // 169: ifnull 1e8
      // 16c: lookupswitch 41 2 0 64 1 103
      // 188: ldc2_w -4961928074965626560
      // 18b: lload 1
      // 18c: pop2
      // 18d: pop2
      // 18e: checkcast java/lang/MatchException
      // 191: invokestatic org/rusherhack/client/impl/Module_8C7096.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 194: athrow
      // 195: new java/lang/MatchException
      // 198: dup
      // 199: aconst_null
      // 19a: dup
      // 19b: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 19e: athrow
      // 19f: ldc2_w -4961928074965626560
      // 1a2: lload 1
      // 1a3: pop2
      // 1a4: pop2
      // 1a5: checkcast java/lang/MatchException
      // 1a8: invokestatic org/rusherhack/client/impl/Module_8C7096.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1ab: athrow
      // 1ac: aload 4
      // 1ae: bipush 0
      // 1af: ifne 1ae
      // 1b2: ldc2_w -4955397198799473051
      // 1b5: lload 1
      // 1b6: pop2
      // 1b7: pop2
      // 1b8: getfield org/rusherhack/client/impl/Module_8C7096.Ϻ Lorg/rusherhack/core/setting/ListSetting;
      // 1bb: aload 0
      // 1bc: ldc2_w -4962872560339112435
      // 1bf: lload 1
      // 1c0: pop2
      // 1c1: pop2
      // 1c2: invokevirtual org/rusherhack/core/setting/ListSetting.contains (Ljava/lang/Object;)Z
      // 1c5: ireturn
      // 1c6: ldc2_w -4961928074965626560
      // 1c9: lload 1
      // 1ca: pop2
      // 1cb: pop2
      // 1cc: checkcast java/lang/MatchException
      // 1cf: invokestatic org/rusherhack/client/impl/Module_8C7096.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1d2: athrow
      // 1d3: aload 4
      // 1d5: ldc2_w -4955922957160653931
      // 1d8: lload 1
      // 1d9: pop2
      // 1da: pop2
      // 1db: getfield org/rusherhack/client/impl/Module_8C7096.р Lorg/rusherhack/core/setting/ListSetting;
      // 1de: aload 0
      // 1df: ldc2_w -4962872560339112435
      // 1e2: lload 1
      // 1e3: pop2
      // 1e4: pop2
      // 1e5: invokevirtual org/rusherhack/core/setting/ListSetting.contains (Ljava/lang/Object;)Z
      // 1e8: aload 3
      // 1e9: ifnull 217
      // 1ec: ifne 213
      // 1ef: goto 1ff
      // 1f2: ldc2_w -4961928074965626560
      // 1f5: lload 1
      // 1f6: pop2
      // 1f7: pop2
      // 1f8: checkcast java/lang/MatchException
      // 1fb: invokestatic org/rusherhack/client/impl/Module_8C7096.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1fe: athrow
      // 1ff: bipush 4
      // 200: bipush 5
      // 201: ixor
      // 202: dup
      // 203: dup
      // 204: pop2
      // 205: ireturn
      // 206: ldc2_w -4961928074965626560
      // 209: lload 1
      // 20a: pop2
      // 20b: pop2
      // 20c: checkcast java/lang/MatchException
      // 20f: invokestatic org/rusherhack/client/impl/Module_8C7096.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 212: athrow
      // 213: bipush 0
      // 214: bipush 1
      // 215: dup
      // 216: pop2
      // 217: ireturn
      // 218: bipush 0
      // 219: bipush 1
      // 21a: dup
      // 21b: pop2
      // 21c: ireturn
   }

   public Module_8C7096() {
      long var1 = a ^ 25158815540659L;
      Module_8C7096 var6 = this;
      short var10002 = 1125;
      long var10003 = 2647222555157750713L ^ var1;
      String var45 = C_7B66BF.Ӿ("FastPlace");
      short var55 = 16249;
      long var10004 = 5571366118769744044L ^ var1;
      var10004 = -1053618371830939246L;
      super(var45, "Place blocks faster", ModuleCategory.WORLD);
      short var74 = 9220;
      long var10005 = 7428270783028446172L ^ var1;
      var10005 = -1052423569358558772L;
      String var75 = C_7B66BF.Ӿ("<enc:4155e85d>");
      var10005 = -1045410261796150629L;
      this.Ս = new EnumSetting<>(var75, Enum_7EDEAC.BLACKLIST);
      short var56 = 27172;
      var10004 = 9183390964249759216L ^ var1;
      var10004 = -1046170771543007017L;
      short var78 = 6159;
      var10005 = 8925610353934958550L ^ var1;
      var10005 = -1052423569358558772L;
      String var79 = C_7B66BF.Ӿ("<enc:16e2a7be>");
      int var93 = 2 & 5;
      short var10007 = 1;
      class_2248[] var94 = new class_2248[var93];
      var10007 = (boolean)1;
      BlockListSetting var10001 = new BlockListSetting("Whitelist", var79, var94);
      BooleanSupplier var46 = () -> {
         long var1x = a ^ 139862114771133L;
         long var10001x = -5445841246596810382L;
         var10001x = -5443230957759450765L;
         Enum_7EDEAC var10000x = this.Ս.getValue();
         var10001x = -5444975430397600654L;
         long var10002x = -5443654798686683590L;
         return var10000x.equals(Enum_7EDEAC.WHITELIST);
      };
      var10003 = -1051943743347961631L;
      this.Ϻ = var10001.setVisibility(var46);
      short var58 = 2109;
      var10004 = 3123770128380948451L ^ var1;
      var10004 = -1046170771543007017L;
      short var82 = 6449;
      var10005 = 8249483559582760672L ^ var1;
      var10005 = -1052423569358558772L;
      String var83 = C_7B66BF.Ӿ("<enc:10e85525>");
      int var97 = 2 & 5;
      var10007 = (boolean)1;
      class_2248[] var98 = new class_2248[var97];
      var10007 = (boolean)1;
      var10001 = new BlockListSetting("Blacklist", var83, var98);
      BooleanSupplier var47 = () -> {
         long var1x = a ^ 58722456510634L;
         long var10001x = -5441695934005167771L;
         var10001x = -5448642976448990876L;
         Enum_7EDEAC var10000x = this.Ս.getValue();
         var10001x = -5447992781756831870L;
         long var10002x = -5448499505614815699L;
         return var10000x.equals(Enum_7EDEAC.BLACKLIST);
      };
      var10003 = -1051943743347961631L;
      this.р = var10001.setVisibility(var47);
      short var10006 = 26169;
      long var112 = 8211324309546271204L ^ var1;
      long var113 = -1046170771543007017L;
      var10007 = 15727;
      long var10008 = 3889940210131065524L ^ var1;
      var10008 = -1052423569358558772L;
      String var115 = C_7B66BF.Ӿ("<enc:6a670dcc>");
      int var117 = 3 ^ 3;
      boolean var10010 = true;
      long var10009 = -1046304934193319374L;
      Integer var118 = var117;
      int var119 = 3 ^ 3;
      boolean var10011 = true;
      long var121 = -1046304934193319374L;
      Integer var120 = var119;
      boolean var10012 = true;
      long var122 = -1046304934193319374L;
      this.ѣ = new NumberSetting<>("Delay", var115, var118, var120, 3);
      var10003 = -1046827057768602725L;
      ջ = this;
      boolean var61 = true;
      Setting[] var29 = new Setting[4];
      boolean var62 = true;
      int var63 = 3 ^ 3;
      boolean var99 = true;
      var10005 = -1053255273444705156L;
      var29[var63] = this.Ս;
      int var64 = 5 >> 2;
      int var101 = 5 >> 2;
      var10005 = -1052736649178366916L;
      var29[var64] = this.Ϻ;
      boolean var103 = true;
      var10005 = -1053825497888517684L;
      var29[2] = this.р;
      boolean var105 = true;
      var10005 = -1052850822228881731L;
      var29[3] = this.ѣ;
      d<"I">(this, var29, -1052345600967426574L, var1);
      var10002 = 17737;
      var10003 = 2107605788611388051L ^ var1;
      var10003 = -1046170771543007017L;
      short var67 = 16090;
      var10004 = 8169958393953048844L ^ var1;
      var10004 = -1052423569358558772L;
      C_063B22 var7 = new C_063B22("fastplace", C_7B66BF.Ӿ(" />32+>4#"));
      long var10000 = -1052891860520451883L;
      String[] var16 = Module_69A968.ʰ();
      short var68 = 26944;
      var10004 = 3479179115757538975L ^ var1;
      var10004 = -1046170771543007017L;
      short var88 = 16930;
      var10005 = 758609561313388021L ^ var1;
      var10005 = -1052423569358558772L;
      C_063B22 var5 = new C_063B22("fastplace", C_7B66BF.Ӿ("5+6$<+>4#"));
      String[] var3 = var16;

      label77: {
         label76: {
            label75: {
               label83: {
                  try {
                     File var17 = d<"I">(var7, -1052983324785488767L, var1);
                     long var31 = -1046583660515570472L;
                     var18 = var17.exists();
                     if (var3 == null) {
                        break label75;
                     }

                     if (!var18) {
                        break label83;
                     }
                  } catch (MatchException var12) {
                     long var30 = -1046319813120124135L;
                     throw a(var12);
                  }

                  d<"I">(var7, var7, -1047009073511738974L, var1);
                  List var19 = d<"I">(var7, -1053754843135716564L, var1);
                  long var32 = -1046772614994131605L;
                  Iterator var13;
                  var20 = var13 = var19.iterator();

                  while (true) {
                     long var33 = -1052264140131951877L;
                     if (!var20.hasNext()) {
                        var10000 = -1052062935759637756L;
                        C_E4830C var22 = d<"I">(d<"I">(џ.π, -1052505709714246220L, var1), -1046186603739265245L, var1);
                        long var51 = -1052736649178366916L;
                        d<"I">(var22, var6.Ϻ, -1053032648606453135L, var1);
                        break;
                     }

                     long var34 = -1052645870387297049L;
                     C_BA9177 var4 = (C_BA9177)var13.next();

                     try {
                        var20 = var13;
                        long var49 = -1052736649178366916L;
                        ListSetting var36 = var6.Ϻ;
                        var10003 = -1046924183473911823L;
                        class_2248 var50 = var4.Ҟ();
                        var10003 = -1053158190265677994L;
                        var36.add(var50);
                        if (var3 == null) {
                           break label77;
                        }
                     } catch (MatchException var10) {
                        long var35 = -1046319813120124135L;
                        throw a(var10);
                     }
                  }
               }

               try {
                  var23 = var5;
                  if (var3 == null) {
                     break label76;
                  }

                  File var24 = d<"I">(var5, -1052983324785488767L, var1);
                  long var38 = -1046583660515570472L;
                  var18 = var24.exists();
               } catch (MatchException var11) {
                  long var37 = -1046319813120124135L;
                  throw a(var11);
               }
            }

            try {
               if (!var18) {
                  return;
               }

               var23 = var5;
               d<"I">(var5, var5, -1047009073511738974L, var1);
            } catch (MatchException var9) {
               long var39 = -1046319813120124135L;
               throw a(var9);
            }
         }

         List var25 = d<"I">(var23, -1053754843135716564L, var1);
         long var40 = -1046772614994131605L;
         var20 = var25.iterator();
      }

      Iterator var14 = var20;

      while (true) {
         long var41 = -1052264140131951877L;
         if (!var20.hasNext()) {
            var10000 = -1052062935759637756L;
            C_E4830C var27 = d<"I">(d<"I">(џ.π, -1052505709714246220L, var1), -1046186603739265245L, var1);
            long var54 = -1053825497888517684L;
            d<"I">(var27, var6.р, -1053032648606453135L, var1);
            break;
         }

         long var42 = -1052645870387297049L;
         C_BA9177 var15 = (C_BA9177)var14.next();

         try {
            if (var3 == null) {
               break;
            }

            var20 = var14;
            long var52 = -1053825497888517684L;
            ListSetting var44 = var6.р;
            var10003 = -1046924183473911823L;
            class_2248 var53 = var15.Ҟ();
            var10003 = -1053158190265677994L;
            var44.add(var53);
         } catch (MatchException var8) {
            long var43 = -1046319813120124135L;
            throw a(var8);
         }
      }
   }

   @Subscribe(
      stage = Stage.PRE
   )
   private void ӣ(EventUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_8C7096.a J
      // 003: ldc2_w 40909937314158
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -7080129502582658040
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_69A968.ʰ ()[Ljava/lang/String;
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: ldc2_w -7080646584171095687
      // 01a: lload 2
      // 01b: pop2
      // 01c: pop2
      // 01d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 020: ldc2_w -7081112132382691228
      // 023: lload 2
      // 024: pop2
      // 025: pop2
      // 026: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 029: ifnonnull 03a
      // 02c: return
      // 02d: ldc2_w -7086543236993452092
      // 030: lload 2
      // 031: pop2
      // 032: pop2
      // 033: checkcast java/lang/MatchException
      // 036: invokestatic org/rusherhack/client/impl/Module_8C7096.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 039: athrow
      // 03a: aload 1
      // 03b: ldc2_w -7081232861998889006
      // 03e: lload 2
      // 03f: pop2
      // 040: pop2
      // 041: invokevirtual org/rusherhack/client/impl/Module_8C7096.Ȟ ()Z
      // 044: aload 4
      // 046: ifnull 098
      // 049: ifeq 100
      // 04c: goto 05c
      // 04f: ldc2_w -7086543236993452092
      // 052: lload 2
      // 053: pop2
      // 054: pop2
      // 055: checkcast java/lang/MatchException
      // 058: invokestatic org/rusherhack/client/impl/Module_8C7096.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 05b: athrow
      // 05c: ldc2_w -7080646584171095687
      // 05f: lload 2
      // 060: pop2
      // 061: pop2
      // 062: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 065: checkcast org/rusherhack/client/api/accessors/client/IMixinMinecraft
      // 068: aload 4
      // 06a: ifnull 0d6
      // 06d: goto 07d
      // 070: ldc2_w -7086543236993452092
      // 073: lload 2
      // 074: pop2
      // 075: pop2
      // 076: checkcast java/lang/MatchException
      // 079: invokestatic org/rusherhack/client/impl/Module_8C7096.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 07c: athrow
      // 07d: ldc2_w -7081620877093485807
      // 080: lload 2
      // 081: pop2
      // 082: pop2
      // 083: invokeinterface org/rusherhack/client/api/accessors/client/IMixinMinecraft.getRightClickDelay ()I 1
      // 088: goto 098
      // 08b: ldc2_w -7086543236993452092
      // 08e: lload 2
      // 08f: pop2
      // 090: pop2
      // 091: checkcast java/lang/MatchException
      // 094: invokestatic org/rusherhack/client/impl/Module_8C7096.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 097: athrow
      // 098: aload 1
      // 099: ldc2_w -7080021359453363616
      // 09c: lload 2
      // 09d: pop2
      // 09e: pop2
      // 09f: getfield org/rusherhack/client/impl/Module_8C7096.ѣ Lorg/rusherhack/core/setting/NumberSetting;
      // 0a2: ldc2_w -7086809521272285024
      // 0a5: lload 2
      // 0a6: pop2
      // 0a7: pop2
      // 0a8: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0ab: checkcast java/lang/Integer
      // 0ae: ldc2_w -7081353095288122504
      // 0b1: lload 2
      // 0b2: pop2
      // 0b3: pop2
      // 0b4: invokevirtual java/lang/Integer.intValue ()I
      // 0b7: if_icmple 100
      // 0ba: ldc2_w -7080646584171095687
      // 0bd: lload 2
      // 0be: pop2
      // 0bf: pop2
      // 0c0: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0c3: checkcast org/rusherhack/client/api/accessors/client/IMixinMinecraft
      // 0c6: goto 0d6
      // 0c9: ldc2_w -7086543236993452092
      // 0cc: lload 2
      // 0cd: pop2
      // 0ce: pop2
      // 0cf: checkcast java/lang/MatchException
      // 0d2: invokestatic org/rusherhack/client/impl/Module_8C7096.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0d5: athrow
      // 0d6: aload 1
      // 0d7: ldc2_w -7080021359453363616
      // 0da: lload 2
      // 0db: pop2
      // 0dc: pop2
      // 0dd: getfield org/rusherhack/client/impl/Module_8C7096.ѣ Lorg/rusherhack/core/setting/NumberSetting;
      // 0e0: ldc2_w -7086809521272285024
      // 0e3: lload 2
      // 0e4: pop2
      // 0e5: pop2
      // 0e6: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0e9: checkcast java/lang/Integer
      // 0ec: ldc2_w -7081353095288122504
      // 0ef: lload 2
      // 0f0: pop2
      // 0f1: pop2
      // 0f2: invokevirtual java/lang/Integer.intValue ()I
      // 0f5: ldc2_w -7080612411509798738
      // 0f8: lload 2
      // 0f9: pop2
      // 0fa: pop2
      // 0fb: invokeinterface org/rusherhack/client/api/accessors/client/IMixinMinecraft.setRightClickDelay (I)V 2
      // 100: return
   }

   static {
      b();
      long var0 = a ^ 36796934761456L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[13];
      int var7 = 0;
      String var6 = "¥\u001aÊq\u0088\u009bÂö\u008f\u008eÏnt\t\u009bM  NÐõÈf\u0002°\u0099ôÝJ¬\u009erÀyPÏÖ\u008d\u0019v\u0093 âÃ[;(tq\u0018\u009eê\u0094ú\u0099û\u0085\u009f \u000f\u0087:ÉÝ\u00868ÁE\u0084\\.s3E\u0018\u0019»\u008aI\u0095ÓêªæÍ\u008c×z±i~&#×b\u0007|J®8\u009b¨T²Ý\u007f»±¶ª½mY\u0081\u000b¯â\u0096[wÁ{,¨ë*h\u0085ê8Íp\u009f¨9W,áØ\u0005®\u0017+û:§Óf\u008dà¼1ú\u001fÛÁ\u0010÷p°ñ\u007fR\f\u0005ê°DoÕ$QÂ0èÜÁÞ-9¿íÿÌTê\u0000\u009b\u0091bøýâ¡q\u0089ã@zÉ\u0090\u008eáÜWð\u0086\u0082\u0014\u009dÑ©É\u0006}Uâý¾\u009cuc\u0018ê<Év&·\u0099K\u0014TYP:è\u008aZd²S\u0097\u0006ë©\u0098(Á\u001b&\u0001²ä¬78cuj\u0002á´\u0094~ò\u0011Í\u008fz\u0017l'¾cø\u0099ÇS×Î\u0098ÂÂÁ\u0010îÈ åðR´û2\\o#^ë9b±³8vùkzÉ1Å?{cË\u0012\u008bä$A ¡Æ\u001fë\u0081În_f\u009eX@®qü3\u0091\u009b\u0094ª\b/#JUÉS¥Å(\tS";
      int var8 = "¥\u001aÊq\u0088\u009bÂö\u008f\u008eÏnt\t\u009bM  NÐõÈf\u0002°\u0099ôÝJ¬\u009erÀyPÏÖ\u008d\u0019v\u0093 âÃ[;(tq\u0018\u009eê\u0094ú\u0099û\u0085\u009f \u000f\u0087:ÉÝ\u00868ÁE\u0084\\.s3E\u0018\u0019»\u008aI\u0095ÓêªæÍ\u008c×z±i~&#×b\u0007|J®8\u009b¨T²Ý\u007f»±¶ª½mY\u0081\u000b¯â\u0096[wÁ{,¨ë*h\u0085ê8Íp\u009f¨9W,áØ\u0005®\u0017+û:§Óf\u008dà¼1ú\u001fÛÁ\u0010÷p°ñ\u007fR\f\u0005ê°DoÕ$QÂ0èÜÁÞ-9¿íÿÌTê\u0000\u009b\u0091bøýâ¡q\u0089ã@zÉ\u0090\u008eáÜWð\u0086\u0082\u0014\u009dÑ©É\u0006}Uâý¾\u009cuc\u0018ê<Év&·\u0099K\u0014TYP:è\u008aZd²S\u0097\u0006ë©\u0098(Á\u001b&\u0001²ä¬78cuj\u0002á´\u0094~ò\u0011Í\u008fz\u0017l'¾cø\u0099ÇS×Î\u0098ÂÂÁ\u0010îÈ åðR´û2\\o#^ë9b±³8vùkzÉ1Å?{cË\u0012\u008bä$A ¡Æ\u001fë\u0081În_f\u009eX@®qü3\u0091\u009b\u0094ª\b/#JUÉS¥Å(\tS"
         .length();
      char var5 = 16;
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
                     c = new String[13];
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

                  var6 = "¶Ú &ÃW34|\r\u0090cò\u0005Ô\u0092Â*\u009b\u0088V\u0018\u0091é8´ý*´à\u000f¯v\u007fÛÇH2®\u001b*KÀÄ\u0089aG£\u0093Û\u0091ÞD\rJ\u0085ÿ§¸i\u001e®$\u00823ü¡àõWuG\u0098\u0082\u0096!hÓ\u0096\u0097ð";
                  var8 = "¶Ú &ÃW34|\r\u0090cò\u0005Ô\u0092Â*\u009b\u0088V\u0018\u0091é8´ý*´à\u000f¯v\u007fÛÇH2®\u001b*KÀÄ\u0089aG£\u0093Û\u0091ÞD\rJ\u0085ÿ§¸i\u001e®$\u00823ü¡àõWuG\u0098\u0082\u0096!hÓ\u0096\u0097ð"
                     .length();
                  var5 = 24;
                  var12 = -1;
            }

            var13 = var6.substring(++var12, var12 + var5);
            var10001 = 0;
         }
      }
   }

   private static MatchException a(MatchException var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 5803;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_8C7096", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_8C7096" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int C(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (g[var4] != null) {
         return var4;
      } else {
         Object var5 = f[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 8;
               case 1 -> 28;
               case 2 -> 29;
               case 3 -> 39;
               case 4 -> 9;
               case 5 -> 6;
               case 6 -> 21;
               case 7 -> 43;
               case 8 -> 44;
               case 9 -> 7;
               case 10 -> 63;
               case 11 -> 45;
               case 12 -> 12;
               case 13 -> 56;
               case 14 -> 55;
               case 15 -> 47;
               case 16 -> 40;
               case 17 -> 10;
               case 18 -> 62;
               case 19 -> 27;
               case 20 -> 58;
               case 21 -> 38;
               case 22 -> 11;
               case 23 -> 51;
               case 24 -> 0;
               case 25 -> 46;
               case 26 -> 53;
               case 27 -> 18;
               case 28 -> 42;
               case 29 -> 22;
               case 30 -> 5;
               case 31 -> 1;
               case 32 -> 30;
               case 33 -> 2;
               case 34 -> 48;
               case 35 -> 41;
               case 36 -> 33;
               case 37 -> 19;
               case 38 -> 50;
               case 39 -> 35;
               case 40 -> 16;
               case 41 -> 20;
               case 42 -> 61;
               case 43 -> 17;
               case 44 -> 26;
               case 45 -> 37;
               case 46 -> 31;
               case 47 -> 3;
               case 48 -> 49;
               case 49 -> 57;
               case 50 -> 32;
               case 51 -> 52;
               case 52 -> 34;
               case 53 -> 15;
               case 54 -> 60;
               case 55 -> 14;
               case 56 -> 36;
               case 57 -> 23;
               case 58 -> 13;
               case 59 -> 24;
               case 60 -> 25;
               case 61 -> 54;
               case 62 -> 4;
               default -> 59;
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

            g[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      f[0] = "\u0011\u0013I#LA\r\tK\u007fVU\u001d\n\u0000nR]\u001b\u000fZ#WY\u000e\r\u0000ζ";
      f[1] = "Jo|D BVu~\u0018:VFv5\t>^@soD;ZUq5Չ";
      f[2] = "s\u0006\u0012$%7x\t\u0003kF:m\u0004\f\u0000s8|\u0017\u0010,d5";
      f[3] = "T*w\u001dw__%fR\u0010]J.f\u0019+";
      f[4] = int.class;
      g[4] = "java/lang/Integer";
      f[5] = "b\u0011B\r\u0007\b~\u000b@Q\u001d\u001cn\b\u000b@\u0019\u0014h\rQ\r\u001c\u0010}\u000f\u000bØ";
      f[6] = "E\\\rq8)YF\u000f-\"=IED<&5O@\u001eq#1ZBDȃ";
      f[7] = "W_}kn}KE\u007f7ti[F4&pa]Cnk}xQ\u0003o1udK\u0003S1yemYs)o";
      f[8] = "\u0002H`{}\\\tGq4\u0000D\u001a@x}";
      f[9] = "+\u0018\byHm5\u0010\u00126/l$\u000b\u001fl\tj";
      f[10] = "\u0012 8{\u0012\u001e\u0019/)4s\u0010\u0012$-n";
      f[11] = "7Ns=Ye+TqaCq;W:pGy=R`=Ѵ";
      f[12] = "J\b!m\tgV\u0012#1\u0013sF\u0011h \u0017{@\u00142m\u001abLT%,\u0015tL\u001dh\t\b}K9)-\u001d{B\u000f4\"\u000f{J\u0014";
      f[13] = "'i\u007fi\u0018|;s}5\u0002h+p6$\u0005{-5k\"\u0018`)wq=\u000f'\u0001H}5\u0003h$rb&\be-";
      f[14] = void.class;
      g[14] = "java/lang/Void";
      f[15] = "\u0003j\"\u0011>\u0001\u001fp M$\u0015\u000fsk\\ \u001d\tv1\u0011%\u0019\u001ctkϵ";
      f[16] = "Y%8N\u0006wY%/\u0012\nxCn/\f\nmD\u001f~R_&";
      f[17] = "FLQZ\u0018ZXDK\u0015zF_Y";
      f[18] = "+4\fDeC7.\u000e\u0018\u007fW'-E\t{_!(\u001fD~[4*E«";
      f[19] = "Gm%s\\\u001d[w'/F\tKtl>B\u0001Mq6sO\u0018A1$8O\u001c]m'sC\u0007Lj.8\u0000%G{71K";
      f[20] = "tS\u0015/Nq]j\t5L-G~\u00196\u0007<@m\u001fsZ:[k\u00133Nq|z\u000e)@1H$";
      f[21] = boolean.class;
      g[21] = "java/lang/Boolean";
      f[22] = "F.2\tceZ40UyqJ7{D~bLr&Bed@22\tT~\\1\u0006Bed@22";
      f[23] = "hG'}\u001e\u001ft]%!\u0004\u000bd^n0\u0003\u0018b\u001b36\u0018\u001en['} \u0003tA\u00136\u0018\u001en['";
      f[24] = "09ut?\u0015,#w(%\u0001< <9\"\u0012:e{49\u0005--s9(\u0013q\u0002@?+\u0005-.|9(\u0001='w";
      f[25] = "\u0005n_ux+\u0019t])b?\tw\u00168f7\u000frLuk.\u00032[4d8\u0003{\u0016\u0018e0\fu_.x?\u001euW5";
      f[26] = "*KT\u0002\u001f\f/\u0004d\n]\u0000";
      f[27] = "`\f\u0001#B#|\u0016\u0003\u007fX7l\u0015Hn\\?j\u0010\u0012#Y;\u007f\u0012HƝ";
      f[28] = "\u0007VVy|\u000erv]vmA\u000fnNqd\bg";
      f[29] = "\u0015M\u00179\u0014:\tW\u0015e\u000e.\u0019T^t\t=\u001f\u0011\u0003r\u0012;\u0013Q\u00179(:\u0017]\u0015e5*\u000eK\u0019y\u0001";
      f[30] = "\\/4\\x\f@56\u0000b\u0018P6}\u0011f\u0010V3'\\c\u0014C1}˲";
      f[31] = "a%QDT\u001f}?S\u0018N\u000bm<\u0018\tJ\u0003k9BDG\u001agyP\u000fG\u001e{%SDK\u0005j\"Z\u000f\b'a3C\u0006C)o#S\rI\u0018w";
      f[32] = "\" Y \u001fd<(CoWd&\"[(^\u007ff\u0003@.]t)/|4Aa$(J3";
      f[33] = "\u0017R1\n\b\u0019\u000bH3V\u0012\r\u001bKxG\u0015\u001e\u001d\u000e%A\u000e\u0018\u0011N1\n)\t\fT?J\u001d";
      f[34] = "\u0007\u0018H\u0003}~\u0007\u0018__qq\u001dS_Aqd\u001a\"\r\u001a$ ";
      f[35] = "\r\u00185JC\r\u0011\u00027\u0016Y\u0019\u0001\u0001|\u0007]\u0011\u0007\u0004&JP\b\u000bD3\u0007R\u001d\u0011\u0019=\u0016BV\u0015\u0005 \bUV+';\u001cX\u0016 \u001f1\u000fT\f+\u001e7\t";
      f[36] = "\u0014\u0019x;-G\u0014\u0019og!H\u000eRoy!]\t#?#q\u001f";
      f[37] = "%D\u0018dg+%D\u000f8k$?\u000f\u000f&k18~_|;r";
      f[38] = "\u001fu(y8\n\u001fu?%4\u0005\u0005>?;4\u0010\u0002OnamS";
      f[39] = "\u0013j2P\nB\u0013j%\f\u0006M\t!%\u0012\u0006X\u000ePuHV\u0019";
      f[40] = "evS-{uevDqwz\u007f=DowoxL\u00142&";
      f[41] = "\u000e\u0010/\tT+\u000e\u00108UX$\u0014[8KX1\u0013*l\u0013\u000f";
      f[42] = "F-y54 Z7{i.4J40x*<L1j5'%@q\u007fx%0Z,qi5{J3w~(!\u0007\u0016Sr><G\u0012wu#6[>xo";
      f[43] = "r\u0000OM\u001fen\u001aM\u0011\u0005q~\u0019\u0006\u0000\u0001yx\u001c\\M\f`t\\o\u000f\u0002r|\u001e[";
      f[44] = "1\u001b0\u0007d:1\u001b'[h5+P'Eh ,!u\u001e0j";
      f[45] = "3G@:Cl\u0005b@:T0\tmZqT.\tx]\u0000\u0006uQ9\u0015";
      f[46] = "\nI\u0018u\b{\nI\u000f)\u0004t\u0010\u0002\u000f7\u0004a\u0017s]l\\ ";
      f[47] = "G@3c\u0017\u0002\u0013Kl_3{ey\u001f\u001b8dp27-\u0016\u0003B\u000fc&I";
      f[48] = "E9h236\u001127\u000e0rS\"cu]4Gsgb';R%b\u000e0n@6xv:;T\"\u0007";
      f[49] = "g\u001dYYK\u00069\u001cO]1\u001fm[AA]-?\u0018\u0018\u001f1\u0010`X\u001bA\u0001\u0017g\u001e\u0018&";
      f[50] = "e\u001b7IO:6M\"_=1\\\u001a9M\u0001;fDxJ\rXe]$\u0012^b;\u001c#\u001e=";
      f[51] = "Uiqpyo\t~-uE}\u0006ak#\u0002mo?f6<;\fors4\u0003Uiqpyo\t~-uE";
      f[52] = "#BGL\u00118|^D\u0019hɡ\u0018\u001f]]\u0003$&]]^\u0004A";
      f[53] = "\fSc/\u001e\u001bZ\fl)s]1^;/\u0001\u0014AS0y\tq\f\u000410\u0016\u0001\u0001\u000fg8s";
      f[54] = "\u0016)>Z'w\u0001p\"\u0019E)\u001dk\u0004\n!;\u001d\u0017e\n}&\u001cmj\u001f+#p";
      f[55] = "6 ${6}+c%}X!'gux4\u0013t#*.X95`vyi$'uh\u001f";
      f[56] = "`\"*\u0004fIs\"x\u001e\u001aWtf#\u001cve '|F+2`b2\u0011|Cc~9\u0001\u001a";
      f[57] = "-^0KO<t\u001d,K?8pJ9.\u000espD'\u0016N2!MUG\u0001\u007fc\u001b$\u0015@s\"#";
      f[58] = "R\u000b Q>\u000eKJ:SRӪ;\u0010=Eh\u001b\u000b\u0017:\u0003k|";
      f[59] = "\u0005`q9w?V6d/\u0005Ԯ<a9.b/^2o;t";
      f[60] = "0\u0004ffN\u0006b\u0012; 5\u001b&\u001b~5I\u001d v:3\u0005\u0011d\u000fk6T\u0003Z";
      f[61] = "Ge'\u0000@\u001f\u0015o8\r\u007f\fOo9\n\u001e\u0001S\tz\nG\u0007Dsu\u001f\u0011\u0002(d \r\u0002\u0018Pnu\u0019\u0016g";
      f[62] = "UIQ`\b\u007f\u0001B\u000e\\\u00018RZX5\u0002B\u0004KF%^!T_\u0003-f";
      f[63] = "9\u001e\u0018c+:=J\u0019gSk(N\bp(\u00065J\u001dq,~?\u001f\teS";
      f[64] = "\u007f476\u0018^,b\" jʪFr*?\u000f\f60;<\u0015<,l8k\r\f+k~hj";
      f[65] = "j+I9|\u000bgiU*BϸZ#\u001d9.\u000ea._%=";
      f[66] = "i8%6wd;2:;Hgk(\u001943}l5#44m\u00061&41,ge.d/\u001ci8%6wd;2:;H";
      f[67] = "\u0018{:W\u000fD\u00199.\u000f>M\u0012x\u000bWX^\u0012b<0FIGe/PS\u001f\u0013d@";
      f[68] = "9V`\u0019\nl,\u00004\u0018ei,A8\u001f\t[x\u0000gHX\f8\u00051\u0007\u0019w+\u0005c\u001de";
      f[69] = "\u0001ndiS\u0004R8q\u007f!ɰ8;q`\\\u0019@1$tHf";
      f[70] = "diO,\u000evguD<hbpm^!\u0004P'/\u0004~T\u0007wqA|\u000f7pv\u0007\u007fh";
      f[71] = "\u0015KJ\\6\u000eU\u0019PZL^\u000fOS\n\u001b\tQ\u0018\u000bf0\u000b_FY_-H^@";
      f[72] = "j8\u001b%66o-\u00044\re{*.6bjj\u001d\u00106fiZ;\u0010>|\n,&\f.5i|2I&\r";
      f[73] = "-\u0005\u0018*u\u0018|\u0000I8K\u0007~\u001aTAt\b+\nD;{\u001d}\u000f(";
      f[74] = "\u0017\u001cz\u00170\f\u001a^f\u0004\u000eʓ'\u001fw\u0018`N^@k\u001b57";
      f[75] = "rM|\\IW.Z YuZ.]E\u000b\u0011F%!!\u0012\rBpBq\u0006HJH";
      f[76] = "\u000bu+T$.X08V\u001cӣgp1Xnp\u0017}:\u000ef\u0015Z*;GyeW!mO\u001c";
      f[77] = "P6Fj4x\u0003f\\=W8Q6Fz+/F\u0002J}+#Z6\\\u0001:-Q9Lk7r_f'hi\u007fBaV:(s\u0003Y";
      f[78] = "LW$P\u0013*\u001dRuB-3\u001bCRV]/rUqUP,\n_$ADS";
      f[79] = "FPp|w*VF}#\u0006#]RusQt\u0001\u000e)!\u00065W\u0007ppf \u0001Sq";
      f[80] = "DK\u0018/nn\u0017\u001d\r9\u001cՉ}\u001d\u0010,ql\u001f\u001e\u0002wl";
      f[81] = "\tP9\u0001m~[Z&\fRo\nP[];>\u0006P!R.h\u0003<6\u0007<{\u0019D<R(of";
      f[82] = "o\"fp\u0016\u0018r0snpL\u007f!}t\u001c~-l%\"pWc'on\u000bC##x\u0013";
      f[83] = "\u0012r&]\u000fUPr%ZjѢ.kgP\u0018\u0016N;gNZkCn7K\u0015\u0013I;#_j";
      f[84] = "RJ,\u001e;(\nI&@\\7_KSB852V,H3 \u000eRxI7X";
      f[85] = "\"\u001f\u0002x[G8\r\u0007?kʓC\u0001B!\u0012E%\fP$\u0014+";
      f[86] = "M)\u0004}\u0007#\u001e\u007f\u0011kuЪtr\u0016x\u0018pJm\u001fs\u000e";
      f[87] = "l@\u007f\u0014xX?\u0016j\u0002\nψU\u0017c\u0011i\u0005-Ei\u000ed";
      f[88] = "9&Kw`yjp^a\u0012ѓ\u0000qWrq$x#]m|";
      f[89] = "pX\u001a(OGuO\u0016u!ɩ\u0014[\u0001-\u001bLh\t\u0017p]7";
      f[90] = "f)5|\u0018x{j4zv$wnd\u007f\u001a\u0016$*8'v<eig~G!w|y\u0018";
      f[91] = "\u007f[:\u001bu7p\\g\u0018I\u0013\\z\u001f3I(`A?C2'g\u001c<";
      f[92] = "_\u00035^\n:B\u0011 @lnO\u0000.Z\u0000\\\u001dMp\u0005lfG\u00123B\u0014l\u0012\u0006'=";
      f[93] = "\u0003=}3\u001c]\u00021'>fZ\u0014Oe*\u001b\u0005\u0005q%x\u0001\u0003";
      f[94] = "o|I\u0001*@jiV\u0010\u0011\u0007~n|\u0012~\u001coYB\u0012z\u001f_\u007fB\u001a`|)b^\n)\u001fyv\u001b\u0002\u0011\u0015-/XK`Gl#\u0019s";
      f[95] = "\u0010H\u0010r_FDCONn;:f2\np ':\u0014<^G\u0015\u0007@7\u0001";
   }

   private static Class D(long var0, long var2) {
      Class var5 = null;
      int var4 = C(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4]);
            f[var4] = var5;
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = g[var4];
         int var7 = var6.indexOf(8);
         Class var8 = D(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = D(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = o(var12, var10, var11);
            if (var13 != null) {
               f[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = p(var14[var15], var10, var11);
                  if (var13 != null) {
                     f[var4] = var13;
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
               var12 = D(739168632874498L, 0L);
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = g[var4];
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
               f[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = D(739168632874498L, 0L);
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
                     f[var4] = var19;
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
               var23 = D(739168632874498L, 0L);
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
         if (var8 != 'L' && var8 != 250 && var8 != 202 && var8 != 'p') {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'I') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'n') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'L') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 250) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 202) {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_8C7096" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
