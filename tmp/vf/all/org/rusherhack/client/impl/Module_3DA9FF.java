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
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Module_3DA9FF extends ToggleableModule {
   private final BooleanSetting С;
   private final BooleanSetting ѝ;
   private final BooleanSetting ȫ;
   private final BooleanSetting ɏ;
   private static final long a = C_D10D50.a(4272954218409846087L, 8366322506146867815L, MethodHandles.lookup().lookupClass()).a(61539917372711L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final long f;
   private static final Object[] g = new Object[63];
   private static final String[] i = new String[63];

   public Module_3DA9FF() {
      long var1 = a ^ 138310484426250L;
      int var10006 = 11456;
      long var10007 = 8991851301423881770L ^ var1;
      String var14 = C_A4B63F.U("^SkI^E|CoR");
      short var20 = 11319;
      long var10008 = 4866967304382553815L ^ var1;
      var10008 = 5205738800585079046L;
      super(var14, "Automatically accept tpa requests and duel requests", ModuleCategory.MISC);
      short var27 = 29039;
      long var10009 = 6796592519344046978L ^ var1;
      var10009 = 5204611762089015946L;
      String var28 = C_A4B63F.U("[Cq_");
      int var35 = 3 >> 1;
      int var10011 = 3 >> 1;
      long var10010 = 5204473131867033953L;
      this.ȫ = new BooleanSetting(var28, Boolean.valueOf((boolean)var35));
      short var21 = 29076;
      var10008 = 249620034033107830L ^ var1;
      var10008 = 5205004150427260819L;
      int var31 = 2 ^ 3;
      int var38 = 2 ^ 3;
      var10009 = 5204473131867033953L;
      this.ѝ = new BooleanSetting("Friends", Boolean.valueOf((boolean)var31));
      var10006 = (short)10143;
      var10007 = 7164323156122703225L ^ var1;
      var10007 = 5204611762089015946L;
      String var16 = C_A4B63F.U("rOg");
      int var24 = 2 ^ 3;
      int var37 = 2 ^ 3;
      var10008 = 5204473131867033953L;
      this.С = new BooleanSetting(var16, Boolean.valueOf((boolean)var24));
      short var10005 = 10447;
      long var17 = 6884956564296473126L ^ var1;
      long var18 = 5205004150427260819L;
      var10006 = 3 & 5;
      int var33 = 3 & 5;
      var10007 = 5204473131867033953L;
      this.ɏ = new BooleanSetting("Duels", Boolean.valueOf((boolean)var10006));
      int var10003 = 1;
      Setting[] var10001 = new Setting[4];
      var10003 = (boolean)1;
      var10003 = 5 >> 3;
      int var6 = 1;
      long var7 = 5204363279316429678L;
      var10001[var10003] = this.ȫ;
      var10003 = 3 & 5;
      var6 = 3 & 5;
      long var9 = 5205293945431398253L;
      var10001[var10003] = this.ѝ;
      boolean var10 = true;
      long var11 = 5205763361343725313L;
      var10001[2] = this.С;
      var10 = true;
      long var13 = 5201928278867655482L;
      var10001[3] = this.ɏ;
      d<"ø">(this, var10001, 5205241971754304861L, var1);
   }

   @Subscribe
   private void ҹ(EventPacket$Receive param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_3DA9FF.a J
      // 003: ldc2_w 10367942837600
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 8311203018670054362
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_95FCAA.ǘ ()I
      // 011: istore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 0
      // 018: ldc2_w 8311141589092465525
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 021: dup
      // 022: astore 0
      // 023: iload 4
      // 025: ifne 04f
      // 028: instanceof net/minecraft/class_7439
      // 02b: ifeq 414
      // 02e: goto 03e
      // 031: ldc2_w 8309447825492853826
      // 034: lload 2
      // 035: pop2
      // 036: pop2
      // 037: checkcast net/minecraft/class_151
      // 03a: invokestatic org/rusherhack/client/impl/Module_3DA9FF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 03d: athrow
      // 03e: aload 0
      // 03f: goto 04f
      // 042: ldc2_w 8309447825492853826
      // 045: lload 2
      // 046: pop2
      // 047: pop2
      // 048: checkcast net/minecraft/class_151
      // 04b: invokestatic org/rusherhack/client/impl/Module_3DA9FF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 04e: athrow
      // 04f: checkcast net/minecraft/class_7439
      // 052: ldc2_w 8310790503527437343
      // 055: lload 2
      // 056: pop2
      // 057: pop2
      // 058: invokevirtual net/minecraft/class_7439.comp_763 ()Lnet/minecraft/class_2561;
      // 05b: ldc2_w 8309981448136694645
      // 05e: lload 2
      // 05f: pop2
      // 060: pop2
      // 061: invokeinterface net/minecraft/class_2561.getString ()Ljava/lang/String; 1
      // 066: astore 0
      // 067: aload 1
      // 068: ldc2_w 8311005966814948359
      // 06b: lload 2
      // 06c: pop2
      // 06d: pop2
      // 06e: getfield org/rusherhack/client/impl/Module_3DA9FF.ѝ Lorg/rusherhack/core/setting/BooleanSetting;
      // 071: ldc2_w 8310345475906101270
      // 074: lload 2
      // 075: pop2
      // 076: pop2
      // 077: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 07a: checkcast java/lang/Boolean
      // 07d: ldc2_w 8310939744661831808
      // 080: lload 2
      // 081: pop2
      // 082: pop2
      // 083: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 086: iload 4
      // 088: ifne 141
      // 08b: ifeq 122
      // 08e: goto 09e
      // 091: ldc2_w 8309447825492853826
      // 094: lload 2
      // 095: pop2
      // 096: pop2
      // 097: checkcast net/minecraft/class_151
      // 09a: invokestatic org/rusherhack/client/impl/Module_3DA9FF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 09d: athrow
      // 09e: bipush 5
      // 09f: bipush 3
      // 0a0: ishr
      // 0a1: bipush 1
      // 0a2: dup
      // 0a3: pop2
      // 0a4: istore 5
      // 0a6: ldc2_w 8309741593723499594
      // 0a9: lload 2
      // 0aa: pop2
      // 0ab: pop2
      // 0ac: getstatic org/rusherhack/client/џ.π Lorg/rusherhack/client/џ;
      // 0af: ldc2_w 8310153505266216344
      // 0b2: lload 2
      // 0b3: invokedynamic ø (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_188B1C; bsm=org/rusherhack/client/impl/Module_3DA9FF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8: ldc2_w 8309658378725451897
      // 0bb: lload 2
      // 0bc: pop2
      // 0bd: pop2
      // 0be: invokevirtual org/rusherhack/client/impl/C_188B1C.getFriends ()Ljava/util/List;
      // 0c1: ldc2_w 8310865963144797815
      // 0c4: lload 2
      // 0c5: pop2
      // 0c6: pop2
      // 0c7: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 0cc: astore 6
      // 0ce: aload 6
      // 0d0: ldc2_w 8309506144884978061
      // 0d3: lload 2
      // 0d4: pop2
      // 0d5: pop2
      // 0d6: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0db: ifeq 11c
      // 0de: aload 6
      // 0e0: ldc2_w 8310415123424530588
      // 0e3: lload 2
      // 0e4: pop2
      // 0e5: pop2
      // 0e6: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0eb: checkcast org/rusherhack/client/api/utils/objects/PlayerRelation
      // 0ee: astore 7
      // 0f0: aload 0
      // 0f1: aload 7
      // 0f3: ldc2_w 8310563185829369704
      // 0f6: lload 2
      // 0f7: pop2
      // 0f8: pop2
      // 0f9: invokevirtual org/rusherhack/client/api/utils/objects/PlayerRelation.username ()Ljava/lang/String;
      // 0fc: ldc2_w 8310006408390800994
      // 0ff: lload 2
      // 100: pop2
      // 101: pop2
      // 102: checkcast java/lang/CharSequence
      // 105: invokevirtual java/lang/String.contains (Ljava/lang/CharSequence;)Z
      // 108: ifeq 0ce
      // 10b: bipush 2
      // 10c: bipush 3
      // 10d: ixor
      // 10e: dup
      // 10f: dup
      // 110: pop2
      // 111: dup
      // 112: istore 5
      // 114: iload 4
      // 116: ifne 108
      // 119: goto 11e
      // 11c: iload 5
      // 11e: ifne 122
      // 121: return
      // 122: aload 1
      // 123: ldc2_w 8310516342845662315
      // 126: lload 2
      // 127: pop2
      // 128: pop2
      // 129: getfield org/rusherhack/client/impl/Module_3DA9FF.С Lorg/rusherhack/core/setting/BooleanSetting;
      // 12c: ldc2_w 8310345475906101270
      // 12f: lload 2
      // 130: pop2
      // 131: pop2
      // 132: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 135: checkcast java/lang/Boolean
      // 138: ldc2_w 8310939744661831808
      // 13b: lload 2
      // 13c: pop2
      // 13d: pop2
      // 13e: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 141: iload 4
      // 143: ifne 25f
      // 146: ifeq 240
      // 149: goto 159
      // 14c: ldc2_w 8309447825492853826
      // 14f: lload 2
      // 150: pop2
      // 151: pop2
      // 152: checkcast net/minecraft/class_151
      // 155: invokestatic org/rusherhack/client/impl/Module_3DA9FF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 158: athrow
      // 159: aload 0
      // 15a: sipush 27722
      // 15d: ldc2_w 8564861312202630596
      // 160: lload 2
      // 161: lxor
      // 162: pop2
      // 163: pop
      // 164: ldc "<enc:78e1625f>"
      // 166: ldc2_w 8309152812741460448
      // 169: lload 2
      // 16a: pop2
      // 16b: pop2
      // 16c: checkcast java/lang/String
      // 16f: invokestatic org/rusherhack/client/impl/C_A4B63F.U (Ljava/lang/String;)Ljava/lang/String;
      // 172: ldc2_w 8310006408390800994
      // 175: lload 2
      // 176: pop2
      // 177: pop2
      // 178: checkcast java/lang/CharSequence
      // 17b: invokevirtual java/lang/String.contains (Ljava/lang/CharSequence;)Z
      // 17e: iload 4
      // 180: ifne 25f
      // 183: goto 193
      // 186: ldc2_w 8309447825492853826
      // 189: lload 2
      // 18a: pop2
      // 18b: pop2
      // 18c: checkcast net/minecraft/class_151
      // 18f: invokestatic org/rusherhack/client/impl/Module_3DA9FF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 192: athrow
      // 193: ifeq 240
      // 196: goto 1a6
      // 199: ldc2_w 8309447825492853826
      // 19c: lload 2
      // 19d: pop2
      // 19e: pop2
      // 19f: checkcast net/minecraft/class_151
      // 1a2: invokestatic org/rusherhack/client/impl/Module_3DA9FF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1a5: athrow
      // 1a6: ldc2_w 8309830369674777326
      // 1a9: lload 2
      // 1aa: pop2
      // 1ab: pop2
      // 1ac: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1af: ldc2_w 8310709783700158891
      // 1b2: lload 2
      // 1b3: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_3DA9FF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b8: ldc2_w 8309382137353435130
      // 1bb: lload 2
      // 1bc: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_634; bsm=org/rusherhack/client/impl/Module_3DA9FF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c1: aload 1
      // 1c2: ldc2_w 8310241318911086596
      // 1c5: lload 2
      // 1c6: pop2
      // 1c7: pop2
      // 1c8: getfield org/rusherhack/client/impl/Module_3DA9FF.ȫ Lorg/rusherhack/core/setting/BooleanSetting;
      // 1cb: ldc2_w 8310345475906101270
      // 1ce: lload 2
      // 1cf: pop2
      // 1d0: pop2
      // 1d1: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1d4: checkcast java/lang/Boolean
      // 1d7: ldc2_w 8310939744661831808
      // 1da: lload 2
      // 1db: pop2
      // 1dc: pop2
      // 1dd: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 1e0: ifeq 21d
      // 1e3: goto 1f3
      // 1e6: ldc2_w 8309447825492853826
      // 1e9: lload 2
      // 1ea: pop2
      // 1eb: pop2
      // 1ec: checkcast net/minecraft/class_151
      // 1ef: invokestatic org/rusherhack/client/impl/Module_3DA9FF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1f2: athrow
      // 1f3: sipush 32235
      // 1f6: ldc2_w 798068022906221670
      // 1f9: lload 2
      // 1fa: lxor
      // 1fb: pop2
      // 1fc: pop
      // 1fd: ldc_w "tpdeny"
      // 200: ldc2_w 8309588906112756985
      // 203: lload 2
      // 204: pop2
      // 205: pop2
      // 206: checkcast java/lang/String
      // 209: pop
      // 20a: ldc_w "tpdeny"
      // 20d: goto 236
      // 210: ldc2_w 8309447825492853826
      // 213: lload 2
      // 214: pop2
      // 215: pop2
      // 216: checkcast net/minecraft/class_151
      // 219: invokestatic org/rusherhack/client/impl/Module_3DA9FF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 21c: athrow
      // 21d: sipush 5157
      // 220: ldc2_w 5355950973538540970
      // 223: lload 2
      // 224: lxor
      // 225: pop2
      // 226: pop
      // 227: ldc_w "kV~E|CoR"
      // 22a: ldc2_w 8309152812741460448
      // 22d: lload 2
      // 22e: pop2
      // 22f: pop2
      // 230: checkcast java/lang/String
      // 233: invokestatic org/rusherhack/client/impl/C_A4B63F.U (Ljava/lang/String;)Ljava/lang/String;
      // 236: ldc2_w 8309336701691534920
      // 239: lload 2
      // 23a: invokedynamic ø (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_3DA9FF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23f: return
      // 240: aload 1
      // 241: ldc2_w 8312099627892539472
      // 244: lload 2
      // 245: pop2
      // 246: pop2
      // 247: getfield org/rusherhack/client/impl/Module_3DA9FF.ɏ Lorg/rusherhack/core/setting/BooleanSetting;
      // 24a: ldc2_w 8310345475906101270
      // 24d: lload 2
      // 24e: pop2
      // 24f: pop2
      // 250: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 253: checkcast java/lang/Boolean
      // 256: ldc2_w 8310939744661831808
      // 259: lload 2
      // 25a: pop2
      // 25b: pop2
      // 25c: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 25f: iload 4
      // 261: ifne 2ae
      // 264: ifeq 414
      // 267: goto 277
      // 26a: ldc2_w 8309447825492853826
      // 26d: lload 2
      // 26e: pop2
      // 26f: pop2
      // 270: checkcast net/minecraft/class_151
      // 273: invokestatic org/rusherhack/client/impl/Module_3DA9FF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 276: athrow
      // 277: aload 0
      // 278: sipush 20402
      // 27b: ldc2_w 2673176413279700537
      // 27e: lload 2
      // 27f: lxor
      // 280: pop2
      // 281: pop
      // 282: ldc_w "Duel request received from"
      // 285: ldc2_w 8309588906112756985
      // 288: lload 2
      // 289: pop2
      // 28a: pop2
      // 28b: checkcast java/lang/String
      // 28e: pop
      // 28f: ldc_w "Duel request received from"
      // 292: ldc2_w 8310006408390800994
      // 295: lload 2
      // 296: pop2
      // 297: pop2
      // 298: checkcast java/lang/CharSequence
      // 29b: invokevirtual java/lang/String.contains (Ljava/lang/CharSequence;)Z
      // 29e: goto 2ae
      // 2a1: ldc2_w 8309447825492853826
      // 2a4: lload 2
      // 2a5: pop2
      // 2a6: pop2
      // 2a7: checkcast net/minecraft/class_151
      // 2aa: invokestatic org/rusherhack/client/impl/Module_3DA9FF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2ad: athrow
      // 2ae: iload 4
      // 2b0: ifne 2f9
      // 2b3: ifeq 414
      // 2b6: goto 2c6
      // 2b9: ldc2_w 8309447825492853826
      // 2bc: lload 2
      // 2bd: pop2
      // 2be: pop2
      // 2bf: checkcast net/minecraft/class_151
      // 2c2: invokestatic org/rusherhack/client/impl/Module_3DA9FF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2c5: athrow
      // 2c6: aload 0
      // 2c7: ldc_w "\u0006"
      // 2ca: ldc2_w 8309152812741460448
      // 2cd: lload 2
      // 2ce: pop2
      // 2cf: pop2
      // 2d0: checkcast java/lang/String
      // 2d3: invokestatic org/rusherhack/client/impl/C_A4B63F.U (Ljava/lang/String;)Ljava/lang/String;
      // 2d6: ldc2_w 8311391536996073688
      // 2d9: lload 2
      // 2da: pop2
      // 2db: pop2
      // 2dc: checkcast java/lang/String
      // 2df: invokevirtual java/lang/String.lastIndexOf (Ljava/lang/String;)I
      // 2e2: bipush 4
      // 2e3: bipush 5
      // 2e4: ixor
      // 2e5: dup
      // 2e6: dup
      // 2e7: pop2
      // 2e8: iadd
      // 2e9: goto 2f9
      // 2ec: ldc2_w 8309447825492853826
      // 2ef: lload 2
      // 2f0: pop2
      // 2f1: pop2
      // 2f2: checkcast net/minecraft/class_151
      // 2f5: invokestatic org/rusherhack/client/impl/Module_3DA9FF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2f8: athrow
      // 2f9: aload 0
      // 2fa: dup
      // 2fb: dup_x2
      // 2fc: ldc2_w 8310109201858362644
      // 2ff: lload 2
      // 300: pop2
      // 301: pop2
      // 302: invokevirtual java/lang/String.length ()I
      // 305: bipush 4
      // 306: bipush 5
      // 307: ixor
      // 308: dup
      // 309: dup
      // 30a: pop2
      // 30b: isub
      // 30c: ldc2_w 8310651411693766297
      // 30f: lload 2
      // 310: pop2
      // 311: pop2
      // 312: invokevirtual java/lang/String.charAt (I)C
      // 315: getstatic org/rusherhack/client/impl/Module_3DA9FF.f J
      // 318: l2i
      // 319: bipush 1
      // 31a: dup
      // 31b: pop2
      // 31c: iload 4
      // 31e: ifne 354
      // 321: if_icmpne 358
      // 324: goto 334
      // 327: ldc2_w 8309447825492853826
      // 32a: lload 2
      // 32b: pop2
      // 32c: pop2
      // 32d: checkcast net/minecraft/class_151
      // 330: invokestatic org/rusherhack/client/impl/Module_3DA9FF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 333: athrow
      // 334: aload 0
      // 335: ldc2_w 8310109201858362644
      // 338: lload 2
      // 339: pop2
      // 33a: pop2
      // 33b: invokevirtual java/lang/String.length ()I
      // 33e: bipush 3
      // 33f: bipush 1
      // 340: ishr
      // 341: dup
      // 342: dup
      // 343: pop2
      // 344: goto 354
      // 347: ldc2_w 8309447825492853826
      // 34a: lload 2
      // 34b: pop2
      // 34c: pop2
      // 34d: checkcast net/minecraft/class_151
      // 350: invokestatic org/rusherhack/client/impl/Module_3DA9FF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 353: athrow
      // 354: isub
      // 355: goto 362
      // 358: aload 0
      // 359: ldc2_w 8310109201858362644
      // 35c: lload 2
      // 35d: pop2
      // 35e: pop2
      // 35f: invokevirtual java/lang/String.length ()I
      // 362: ldc2_w 8311279035122447663
      // 365: lload 2
      // 366: pop2
      // 367: pop2
      // 368: invokevirtual java/lang/String.substring (II)Ljava/lang/String;
      // 36b: astore 5
      // 36d: ldc2_w 8309830369674777326
      // 370: lload 2
      // 371: pop2
      // 372: pop2
      // 373: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 376: ldc2_w 8310709783700158891
      // 379: lload 2
      // 37a: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_3DA9FF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37f: ldc2_w 8309382137353435130
      // 382: lload 2
      // 383: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_634; bsm=org/rusherhack/client/impl/Module_3DA9FF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 388: aload 1
      // 389: ldc2_w 8310241318911086596
      // 38c: lload 2
      // 38d: pop2
      // 38e: pop2
      // 38f: getfield org/rusherhack/client/impl/Module_3DA9FF.ȫ Lorg/rusherhack/core/setting/BooleanSetting;
      // 392: ldc2_w 8310345475906101270
      // 395: lload 2
      // 396: pop2
      // 397: pop2
      // 398: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 39b: checkcast java/lang/Boolean
      // 39e: ldc2_w 8310939744661831808
      // 3a1: lload 2
      // 3a2: pop2
      // 3a3: pop2
      // 3a4: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 3a7: ifeq 3d6
      // 3aa: sipush 28352
      // 3ad: ldc2_w 8342535008154478402
      // 3b0: lload 2
      // 3b1: lxor
      // 3b2: pop2
      // 3b3: pop
      // 3b4: ldc_w " deny "
      // 3b7: ldc2_w 8309588906112756985
      // 3ba: lload 2
      // 3bb: pop2
      // 3bc: pop2
      // 3bd: checkcast java/lang/String
      // 3c0: pop
      // 3c1: ldc_w " deny "
      // 3c4: aload 5
      // 3c6: goto 3f1
      // 3c9: ldc2_w 8309447825492853826
      // 3cc: lload 2
      // 3cd: pop2
      // 3ce: pop2
      // 3cf: checkcast net/minecraft/class_151
      // 3d2: invokestatic org/rusherhack/client/impl/Module_3DA9FF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3d5: athrow
      // 3d6: sipush 17850
      // 3d9: ldc2_w 7084472136732757051
      // 3dc: lload 2
      // 3dd: lxor
      // 3de: pop2
      // 3df: pop
      // 3e0: ldc_w "<enc:596792bc>"
      // 3e3: ldc2_w 8309152812741460448
      // 3e6: lload 2
      // 3e7: pop2
      // 3e8: pop2
      // 3e9: checkcast java/lang/String
      // 3ec: invokestatic org/rusherhack/client/impl/C_A4B63F.U (Ljava/lang/String;)Ljava/lang/String;
      // 3ef: aload 5
      // 3f1: astore 8
      // 3f3: astore 9
      // 3f5: sipush 6939
      // 3f8: ldc2_w 7842154092452876946
      // 3fb: lload 2
      // 3fc: lxor
      // 3fd: pop2
      // 3fe: pop
      // 3ff: ldc_w "duel"
      // 402: aload 9
      // 404: aload 8
      // 406: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001" ]
      // 40b: ldc2_w 8309336701691534920
      // 40e: lload 2
      // 40f: invokedynamic ø (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_3DA9FF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 414: return
   }

   static {
      b();
      long var5 = a ^ 58357896040134L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var5 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)((int)(var5 << var8 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var14 = new String[13];
      int var12 = 0;
      String var11 = "¥dýt@\u0081qúæ\"\u0017\u008aÀÀùÔÊ-O(\u001eþÔl¢R\u0010º\u0013\u0095\u0011ÌÒÞ|G\u001ag\u0098\u0080J?,\u008a(ëQ6XÒ¦\u0005=áíç\u0081I\u008bö\u008a2Æ±4áú\u008f\u0017]R\u0011Ðº\u008d!´\u0080skÞ.,}öÎÞêf¯\u0006o\u0016\u001a\u0092*úÂ¢`\u001a£\u0093\u0093&ç¹vWWÌÊ<\u0083Ä¸h\u008fRúÜJ\u0095ã@Ó4øÅìñqC\u0089pú\u0081\u0010$\u001f´Á°¾´çq\u0086eûð¦cV\u0010\u0018ðcz\u000e\u001a\u0003î\" \u0003gÖ´ÃÊ íÙÈ±SAÅ\u0093»Ï\u0094}e:úz(ÒK9@£O\u0011¨Y.©.D?æ8ùÙõ\u008ei\u009b\u001f\u000eP\u008f\u000ekÞzî¬¯\u0015\u0099O\t\u009dè©õqÍÝ\u001eÁÃ5>µ\u0011Ü\u0086]\u0004±ë¿z7y\u008f\u001e]\u0090ð\u0086\u0097Õ\u0006Ü\u0005\u0010\b\u008e(¡è,~bZÌ\u0096\u0010\u0096ù\u0003\u0080\u0010r\u0087wr#\u0006Õ>õ\u0006\u0095\u0000\u0015¯UÄ\u0010øÉÀ¾S\u0098´vÃ@\u008eTKÅ\u0095E\u0010\u000595UkT\u001b\t\u0006\u000b\u0010Ï'¦qÏ ¡\u0016rÛP\u009ejì\u0090ó\u0012Îe\u0001ËfàÎ\u0014\u001bÍ£{Ü\u0004è\u009a3;Ë48";
      int var13 = "¥dýt@\u0081qúæ\"\u0017\u008aÀÀùÔÊ-O(\u001eþÔl¢R\u0010º\u0013\u0095\u0011ÌÒÞ|G\u001ag\u0098\u0080J?,\u008a(ëQ6XÒ¦\u0005=áíç\u0081I\u008bö\u008a2Æ±4áú\u008f\u0017]R\u0011Ðº\u008d!´\u0080skÞ.,}öÎÞêf¯\u0006o\u0016\u001a\u0092*úÂ¢`\u001a£\u0093\u0093&ç¹vWWÌÊ<\u0083Ä¸h\u008fRúÜJ\u0095ã@Ó4øÅìñqC\u0089pú\u0081\u0010$\u001f´Á°¾´çq\u0086eûð¦cV\u0010\u0018ðcz\u000e\u001a\u0003î\" \u0003gÖ´ÃÊ íÙÈ±SAÅ\u0093»Ï\u0094}e:úz(ÒK9@£O\u0011¨Y.©.D?æ8ùÙõ\u008ei\u009b\u001f\u000eP\u008f\u000ekÞzî¬¯\u0015\u0099O\t\u009dè©õqÍÝ\u001eÁÃ5>µ\u0011Ü\u0086]\u0004±ë¿z7y\u008f\u001e]\u0090ð\u0086\u0097Õ\u0006Ü\u0005\u0010\b\u008e(¡è,~bZÌ\u0096\u0010\u0096ù\u0003\u0080\u0010r\u0087wr#\u0006Õ>õ\u0006\u0095\u0000\u0015¯UÄ\u0010øÉÀ¾S\u0098´vÃ@\u008eTKÅ\u0095E\u0010\u000595UkT\u001b\t\u0006\u000b\u0010Ï'¦qÏ ¡\u0016rÛP\u009ejì\u0090ó\u0012Îe\u0001ËfàÎ\u0014\u001bÍ£{Ü\u0004è\u009a3;Ë48"
         .length();
      char var10 = '0';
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
                     c = new String[13];
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var5 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var5 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = 117447169872122534L;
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

                  var11 = "?\u008b*Ê\u0007b\u0014iÊ\u008a\u0011\b2\u0004^i\u0001IuH:o¦Õ\u0010¿6èÞxK\u001f\u0086\u001c×ìc\u0002\u0017a\u0086";
                  var13 = "?\u008b*Ê\u0007b\u0014iÊ\u008a\u0011\b2\u0004^i\u0001IuH:o¦Õ\u0010¿6èÞxK\u001f\u0086\u001c×ìc\u0002\u0017a\u0086".length();
                  var10 = 24;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 31446;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_3DA9FF", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_3DA9FF" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 23;
               case 1 -> 45;
               case 2 -> 7;
               case 3 -> 10;
               case 4 -> 58;
               case 5 -> 9;
               case 6 -> 4;
               case 7 -> 63;
               case 8 -> 17;
               case 9 -> 1;
               case 10 -> 31;
               case 11 -> 42;
               case 12 -> 40;
               case 13 -> 11;
               case 14 -> 22;
               case 15 -> 21;
               case 16 -> 34;
               case 17 -> 30;
               case 18 -> 56;
               case 19 -> 55;
               case 20 -> 6;
               case 21 -> 39;
               case 22 -> 20;
               case 23 -> 47;
               case 24 -> 27;
               case 25 -> 48;
               case 26 -> 52;
               case 27 -> 46;
               case 28 -> 51;
               case 29 -> 49;
               case 30 -> 60;
               case 31 -> 12;
               case 32 -> 26;
               case 33 -> 14;
               case 34 -> 25;
               case 35 -> 57;
               case 36 -> 8;
               case 37 -> 5;
               case 38 -> 18;
               case 39 -> 37;
               case 40 -> 13;
               case 41 -> 19;
               case 42 -> 36;
               case 43 -> 3;
               case 44 -> 54;
               case 45 -> 33;
               case 46 -> 24;
               case 47 -> 35;
               case 48 -> 15;
               case 49 -> 53;
               case 50 -> 61;
               case 51 -> 29;
               case 52 -> 38;
               case 53 -> 50;
               case 54 -> 16;
               case 55 -> 41;
               case 56 -> 28;
               case 57 -> 43;
               case 58 -> 2;
               case 59 -> 0;
               case 60 -> 44;
               case 61 -> 32;
               case 62 -> 62;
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

            i[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      g[0] = "}Yf=oqaCdaueq@/pqmwEu=tibG/ե";
      g[1] = "\u0016ls$-)\nvqx7=\u001au:i0.\u001c0go+(\u0010ps$\u001d3\u0016rqk1\u000f\u001cj`c1;";
      g[2] = "&'0d/P:=285D*>y)2W,{6$4H(!>%3\u000b\b;>'<Q :9";
      g[3] = "m WLJtf/F\u00037lu(OJ";
      g[4] = ">\u001b\u007fU\u0018#5\u0014n\u001at ;\u0016lUX";
      g[5] = boolean.class;
      i[5] = "java/lang/Boolean";
      g[6] = "'=_\u000bPS;']WJG+$\u0016FNO-!L\u000bCV!a^@CR==]\u000bOI,:T@\fk'+MIGe);]BMT1";
      g[7] = "nG.\u000b\u0016vr],W\fbb^gF\bjd[=\u000b\rnqYgΌ";
      g[8] = "M\u000f%eMVQ\u0015'9WBA\u0016l(SJG\u00136e^SKS$.^WW\u000f'eRLF\b..\u0011nM\u00197'Z";
      g[9] = "lSKJy\u0003EjWP{__~GS0NXmA\u0016mHCkMVy\u0003dzPLwCP$";
      g[10] = void.class;
      i[10] = "java/lang/Void";
      g[11] = int.class;
      i[11] = "java/lang/Integer";
      g[12] = char.class;
      i[12] = "java/lang/Character";
      g[13] = "F\u00028\u0019K^Z\u0018:EQJJ\u001bqTUBL\u001e+\u0019X[@^*CPGZ^0USNJ\u0004,\u0019iGH\t:EkNE\u0011+^VE";
      g[14] = "b\u0018s\u0017Afb\u0018dKMixSdUM|\u007f\"0\r\u001f6";
      g[15] = "=7|*Y|=7kvUs'|khUf \r:1\u0002$";
      g[16] = "7zw[Y*7z`\u0007U%-1`\u0019U0*@0D\u0004";
      g[17] = "\u0006\rgq\fK\u0006\rp-\u0000D\u001cFp3\u0000Q\u001b7$kW";
      g[18] = "+\u0007\u0019\u0005Ho7\u001d\u001bYR{'\u001ePHUh![\rNNn-\u001b\u0019\u0005i\u007f0\u0001\u0017E]";
      g[19] = "}8uL\\nv7d\u0003=`}<`Y";
      g[20] = "-G6)fY3O,f\u0001X\"T!<'^";
      g[21] = "ih,\u001c{<ur.@a(eqeQe ct?\u001c`$vve͎";
      g[22] = "\u001f\u0007\u0014(x*\u0003\u001d\u0016tb>\u0013\u001e]ef6\u0015\u001b\u0007(k/\u0019[\u0016po1\u0004\u0006]ho+\u0007\u001a\u0001m$\u001a\u0006\u0010\u001drZ>\u0013\u001e\u0016r";
      g[23] = "`p\u000eu \u0015`p\u0019),\u001az;\u00197,\u000f}JHntJ";
      g[24] = "oh\u007fcZ>q`e,8\"v}";
      g[25] = "*\u000ejk\\\t*\u000e}7P\u00060E})P\u001374/p\u0000";
      g[26] = ",2)iZO0(+5@[ +`$DS&.:iAW3,`ǻ";
      g[27] = "*\u0001\u000elV2*\u0001\u00190Z=0J\u0019.Z(7;Lq\u000f";
      g[28] = " mG\u000bT\u000f+bVD9\u000b+~b\u000f\u000b\u0016/bR\u000f";
      g[29] = "a\u007fh2\u0003\r}ejn\u0019\u0019mf!\u007f\u001d\u0011kc{2Ю";
      g[30] = "#<Ag\"/?&C;8;/%\b*<3) Rg1*%`a%?8-\"U";
      g[31] = "\u0017*Z\u000bH\\\fm\u0005`ɲlE>U]Q\u0013\u00184@\\";
      g[32] = "y-\b@!I<0\u001bC\\N#<\u0013c %sm\u001b\u0010lL/$\n\u0010\\\u0015;3\u0010[5\u0015%+\u0003*";
      g[33] = "]>K5wJ\u000f;\u0013+JZ\u00170\n0#B\u0001]J.+M\u00111\u000f38Nl";
      g[34] = "E\u0001qx(X\u0010\u0005-1HWKYe]w\u0002\u0017<tm1\u0005TAlm&\r,";
      g[35] = "`*E>J6q ^<p?k#]*'h5t\u0005F\u001a/h1\ty\u001741#";
      g[36] = "EP\u0010\u0000X\u007fTUQ\u0005* CKs\u0011N2C7A\u001cV>DG\u0016\bO4.";
      g[37] = "M.\u000e\u001d\b<H{\f[3G0\u0010&a\u000fg\u00127V_\n2\u0010q";
      g[38] = "\u00198\u001a@~+\u0002\u007fE+Ъ\u001bK,\u0015\u0016gd\u0016&\u0000\u0017";
      g[39] = "j\u0001H\u007f@^dVB.?_jJRNS]{KD>\u0004IbA.";
      g[40] = "G*UBp\u0017O+\u001fZOƥ*b]KuEC>\u0014Zuu";
      g[41] = "l9 \u001eE;n:?\u0007zmo)\b\t\u0011ao)P\u000f\u0019md$-\u0012\u0016gcU";
      g[42] = "\"U@c/\u001cgHS`R\u0014qV]H4\u001cu]fgRJ`LKt>\u000f}_H\tbHj\u0017\u0011`>\u0001{\u0017!";
      g[43] = "!o\u0006\u0017\"Ydr\u0015\u0014_Nf}\u001c\u0001%T}xgMgG!'\u000e\u0011.V!\u0017WE-\u000f+~\u000b\f<\u000f\u001b-\u001f\u001c5Hwh\u0002\u000f65";
      g[44] = "\u0016S\u0016w;;]SU{Z*J\u0004\b\u007f3&s\n\bo7@\u0016\u001cT|+*O\u001c\u0010hZ";
      g[45] = "54p|wyd.{!Fw&(g%:q Epw '%\"~ *vZ";
      g[46] = "*\u00039Dk\u0016tF>G\u001a\u0010yU=\\f\u0007na1[f\u000brU''$\tr^0N~\u0006n\u0002\\\u0018#\u0004uJc\u001csTl:";
      g[47] = "G+ \u0005Zs\\l\u007fnѲC\u0015?/SC<H5:R";
      g[48] = "I)+V\u000b(G~!\u0007t/Mi\u000b\n\u00043$)2_\u001a>Np2\u001b\u000eO";
      g[49] = "<7+mC_'pt\u0006Wo7-p?\u000e\rkw1>>\u000f2qp6\\Sh0q\u0006";
      g[50] = "\u0007#c\u001am8\\#'\u001e\u0015l\u000b'\u0013]tn\u00007&'zr\u000bklH+h\u00006]";
      g[51] = "AJ'b;\u000f\u0011Zk.\nCx\u000e.s`\u0012\u0014K3`coBL7xw\u0003\u0007Q${\n";
      g[52] = "\u001e[P~zDU[\u0013r\u001bAL\u000fWv\\Q%PU#uNO\tUga?\u001e[P~zDU[\u0013r\u001b";
      g[53] = "n(XM\u0007}9c@S6CRc@I\\c>&]Z_\u001eh!YBKr-<JA6";
      g[54] = "C?C%C.N$\u001a7s\u007fH,E6$*\u0018}\u001dZ\u0011-WxFj\r!\u0014 ";
      g[55] = "\u0013\\E&5-\u000fP\u0006~Rx\u001c\u001c[x>JM]\u0004$j\u001dK\u0018Zu/q\u000e\u0005IvR\"H\u000eZom&\u0018^C\u001f";
      g[56] = ".+Pn\u0007{k6Cmzsy5^x\u001a\u0017$kC>J~x\"R>z";
      g[57] = "mE\u0002g&l(X\u0011d[k0[\u001fd:f,=\u0001|:|(V\b}??W\u0006\u001c55q=_\u001cq!\u0000";
      g[58] = "C\u0006\u0018wP\u0000XAG\u001cȎ0\u0011\u0012\u0017!IOL\u0018\u0002 ";
      g[59] = "Cv&\u0013:']$+\u001b\u0000ӆ (5F=`\u001bs5\u00029\u0018";
      g[60] = "\u0004f0PpqX|j\u0016\u0011d\f\u0019=\fmy]~,\u0006v{";
      g[61] = "\u000e'670<\u0010u;?\nϋm{b7a9Re0:i";
      g[62] = "^H|q3nFHkyK|ZS^41rQ@\u0005r3r]Ri7.a^/";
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
               var12 = D(1381870036843012L, 0L);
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
               var23 = D(1381870036843012L, 0L);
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
               var23 = D(1381870036843012L, 0L);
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
         if (var8 != 'k' && var8 != 239 && var8 != 'q' && var8 != 219) {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 248) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'O') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'k') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 239) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'q') {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_3DA9FF" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
