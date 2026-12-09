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
import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_243;
import org.rusherhack.client.api.events.client.EventQuit;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Module_2C3908 extends ToggleableModule {
   private final BooleanSetting ӟ;
   private final Map<class_1297, class_243> Ѧ;
   private final BooleanSetting ɿ;
   private final BooleanSetting ŗ;
   private final BooleanSetting ȟ;
   private final BooleanSetting ź;
   private final BooleanSetting Ψ;
   private static final long a = C_D10D50.a(612182549201245586L, -2943822867714890816L, MethodHandles.lookup().lookupClass()).a(17124141848115L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final long f;
   private static final Object[] g = new Object[112];
   private static final String[] i = new String[112];

   @Subscribe
   private void є(EventUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_2C3908.a J
      // 003: ldc2_w 129623254011082
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 8242263586869040025
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_69A968.ʰ ()[Ljava/lang/String;
      // 011: astore 4
      // 013: aload 0
      // 014: astore 5
      // 016: aload 5
      // 018: ldc2_w 8244153448127953962
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/client/impl/Module_2C3908.ӟ Lorg/rusherhack/core/setting/BooleanSetting;
      // 021: ldc2_w 8247560993419920339
      // 024: lload 2
      // 025: pop2
      // 026: pop2
      // 027: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 02a: checkcast java/lang/Boolean
      // 02d: ldc2_w 8248082904574237932
      // 030: lload 2
      // 031: pop2
      // 032: pop2
      // 033: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 036: ifne 047
      // 039: return
      // 03a: ldc2_w 8244974442035230778
      // 03d: lload 2
      // 03e: pop2
      // 03f: pop2
      // 040: checkcast net/minecraft/class_151
      // 043: invokestatic org/rusherhack/client/impl/Module_2C3908.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 046: athrow
      // 047: ldc2_w 8245772758502259001
      // 04a: lload 2
      // 04b: pop2
      // 04c: pop2
      // 04d: invokestatic org/rusherhack/client/api/utils/WorldUtils.getEntities ()Ljava/util/List;
      // 050: ldc2_w 8248308073512830508
      // 053: lload 2
      // 054: pop2
      // 055: pop2
      // 056: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 05b: astore 1
      // 05c: aload 1
      // 05d: ldc2_w 8241755200016877022
      // 060: lload 2
      // 061: pop2
      // 062: pop2
      // 063: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 068: ifeq 261
      // 06b: aload 1
      // 06c: ldc2_w 8245860443711843132
      // 06f: lload 2
      // 070: pop2
      // 071: pop2
      // 072: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 077: checkcast net/minecraft/class_1297
      // 07a: dup
      // 07b: astore 0
      // 07c: instanceof net/minecraft/class_1309
      // 07f: aload 4
      // 081: ifnull 09b
      // 084: ifeq 05c
      // 087: goto 097
      // 08a: ldc2_w 8244974442035230778
      // 08d: lload 2
      // 08e: pop2
      // 08f: pop2
      // 090: checkcast net/minecraft/class_151
      // 093: invokestatic org/rusherhack/client/impl/Module_2C3908.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 096: athrow
      // 097: aload 0
      // 098: instanceof net/minecraft/class_1657
      // 09b: aload 4
      // 09d: ifnull 0f0
      // 0a0: ifeq 0c4
      // 0a3: goto 0b3
      // 0a6: ldc2_w 8244974442035230778
      // 0a9: lload 2
      // 0aa: pop2
      // 0ab: pop2
      // 0ac: checkcast net/minecraft/class_151
      // 0af: invokestatic org/rusherhack/client/impl/Module_2C3908.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b2: athrow
      // 0b3: aload 1
      // 0b4: goto 05d
      // 0b7: ldc2_w 8244974442035230778
      // 0ba: lload 2
      // 0bb: pop2
      // 0bc: pop2
      // 0bd: checkcast net/minecraft/class_151
      // 0c0: invokestatic org/rusherhack/client/impl/Module_2C3908.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c3: athrow
      // 0c4: aload 5
      // 0c6: ldc2_w 8241604151963338380
      // 0c9: lload 2
      // 0ca: pop2
      // 0cb: pop2
      // 0cc: getfield org/rusherhack/client/impl/Module_2C3908.Ѧ Ljava/util/Map;
      // 0cf: aload 0
      // 0d0: aload 4
      // 0d2: ifnull 246
      // 0d5: ldc2_w 8247257947586379347
      // 0d8: lload 2
      // 0d9: pop2
      // 0da: pop2
      // 0db: invokeinterface java/util/Map.containsKey (Ljava/lang/Object;)Z 2
      // 0e0: goto 0f0
      // 0e3: ldc2_w 8244974442035230778
      // 0e6: lload 2
      // 0e7: pop2
      // 0e8: pop2
      // 0e9: checkcast net/minecraft/class_151
      // 0ec: invokestatic org/rusherhack/client/impl/Module_2C3908.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ef: athrow
      // 0f0: ifeq 23a
      // 0f3: aload 5
      // 0f5: ldc2_w 8241604151963338380
      // 0f8: lload 2
      // 0f9: pop2
      // 0fa: pop2
      // 0fb: getfield org/rusherhack/client/impl/Module_2C3908.Ѧ Ljava/util/Map;
      // 0fe: aload 0
      // 0ff: ldc2_w 8245534690623290313
      // 102: lload 2
      // 103: pop2
      // 104: pop2
      // 105: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 10a: checkcast net/minecraft/class_243
      // 10d: astore 6
      // 10f: aload 0
      // 110: aload 4
      // 112: ifnull 234
      // 115: aload 6
      // 117: ldc2_w 8245045276755928498
      // 11a: lload 2
      // 11b: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/Module_2C3908.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 120: ldc2_w 8244835821472129844
      // 123: lload 2
      // 124: pop2
      // 125: pop2
      // 126: invokestatic java/lang/Math.sqrt (D)D
      // 129: ldc2_w 255.0
      // 12c: dcmpl
      // 12d: aload 5
      // 12f: swap
      // 130: ifle 215
      // 133: goto 143
      // 136: ldc2_w 8244974442035230778
      // 139: lload 2
      // 13a: pop2
      // 13b: pop2
      // 13c: checkcast net/minecraft/class_151
      // 13f: invokestatic org/rusherhack/client/impl/Module_2C3908.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 142: athrow
      // 143: ldc2_w 8241954096731813505
      // 146: lload 2
      // 147: pop2
      // 148: pop2
      // 149: getstatic org/rusherhack/core/notification/NotificationType.INFO Lorg/rusherhack/core/notification/NotificationType;
      // 14c: sipush 19222
      // 14f: ldc2_w 7695586284783111765
      // 152: lload 2
      // 153: lxor
      // 154: pop2
      // 155: pop
      // 156: ldc "%s has teleported to X: %s, Y: %s, Z: %s"
      // 158: ldc2_w 8244787770243801892
      // 15b: lload 2
      // 15c: pop2
      // 15d: pop2
      // 15e: checkcast java/lang/String
      // 161: bipush 4
      // 162: bipush 1
      // 163: dup
      // 164: pop2
      // 165: anewarray 88
      // 168: bipush 1
      // 169: dup
      // 16a: pop2
      // 16b: dup
      // 16c: bipush 2
      // 16d: bipush 5
      // 16e: iand
      // 16f: bipush 1
      // 170: dup
      // 171: pop2
      // 172: aload 0
      // 173: ldc2_w 8245393304253069350
      // 176: lload 2
      // 177: invokedynamic $ (Ljava/lang/Object;JJ)Lnet/minecraft/class_2561; bsm=org/rusherhack/client/impl/Module_2C3908.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17c: ldc2_w 8245259530347087627
      // 17f: lload 2
      // 180: pop2
      // 181: pop2
      // 182: invokeinterface net/minecraft/class_2561.getString ()Ljava/lang/String; 1
      // 187: aastore
      // 188: dup
      // 189: bipush 4
      // 18a: bipush 5
      // 18b: ixor
      // 18c: dup
      // 18d: dup
      // 18e: pop2
      // 18f: aload 0
      // 190: ldc2_w 8244028132520557557
      // 193: lload 2
      // 194: invokedynamic $ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/Module_2C3908.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 199: ldc2_w 8247381399216697518
      // 19c: lload 2
      // 19d: pop2
      // 19e: pop2
      // 19f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1a2: aastore
      // 1a3: dup
      // 1a4: bipush 2
      // 1a5: bipush 1
      // 1a6: dup
      // 1a7: pop2
      // 1a8: aload 0
      // 1a9: ldc2_w 8242368555507172716
      // 1ac: lload 2
      // 1ad: invokedynamic $ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/Module_2C3908.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b2: ldc2_w 8247381399216697518
      // 1b5: lload 2
      // 1b6: pop2
      // 1b7: pop2
      // 1b8: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1bb: aastore
      // 1bc: dup
      // 1bd: bipush 3
      // 1be: bipush 1
      // 1bf: dup
      // 1c0: pop2
      // 1c1: aload 0
      // 1c2: ldc2_w 8245356861676794135
      // 1c5: lload 2
      // 1c6: invokedynamic $ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/Module_2C3908.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cb: ldc2_w 8247381399216697518
      // 1ce: lload 2
      // 1cf: pop2
      // 1d0: pop2
      // 1d1: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 1d4: aastore
      // 1d5: ldc2_w 8245201023367933437
      // 1d8: lload 2
      // 1d9: invokedynamic Ð (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_2C3908.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1de: ldc2_w 8244585713681437668
      // 1e1: lload 2
      // 1e2: pop2
      // 1e3: pop2
      // 1e4: checkcast java/lang/String
      // 1e7: checkcast org/rusherhack/core/notification/NotificationType
      // 1ea: invokevirtual org/rusherhack/client/api/feature/module/Module.sendNotification (Lorg/rusherhack/core/notification/NotificationType;Ljava/lang/String;)V
      // 1ed: aload 5
      // 1ef: ldc2_w 8241604151963338380
      // 1f2: lload 2
      // 1f3: pop2
      // 1f4: pop2
      // 1f5: getfield org/rusherhack/client/impl/Module_2C3908.Ѧ Ljava/util/Map;
      // 1f8: aload 0
      // 1f9: ldc2_w 8247672820137199491
      // 1fc: lload 2
      // 1fd: pop2
      // 1fe: pop2
      // 1ff: invokeinterface java/util/Map.remove (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 204: pop
      // 205: goto 05c
      // 208: ldc2_w 8244974442035230778
      // 20b: lload 2
      // 20c: pop2
      // 20d: pop2
      // 20e: checkcast net/minecraft/class_151
      // 211: invokestatic org/rusherhack/client/impl/Module_2C3908.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 214: athrow
      // 215: ldc2_w 8241604151963338380
      // 218: lload 2
      // 219: pop2
      // 21a: pop2
      // 21b: getfield org/rusherhack/client/impl/Module_2C3908.Ѧ Ljava/util/Map;
      // 21e: aload 0
      // 21f: dup
      // 220: ldc2_w 8247592984501520227
      // 223: lload 2
      // 224: invokedynamic $ (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/impl/Module_2C3908.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 229: ldc2_w 8243913703824958690
      // 22c: lload 2
      // 22d: pop2
      // 22e: pop2
      // 22f: invokeinterface java/util/Map.replace (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 234: pop
      // 235: aload 4
      // 237: ifnonnull 05c
      // 23a: aload 5
      // 23c: ldc2_w 8241604151963338380
      // 23f: lload 2
      // 240: pop2
      // 241: pop2
      // 242: getfield org/rusherhack/client/impl/Module_2C3908.Ѧ Ljava/util/Map;
      // 245: aload 0
      // 246: dup
      // 247: ldc2_w 8247592984501520227
      // 24a: lload 2
      // 24b: invokedynamic $ (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/impl/Module_2C3908.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 250: ldc2_w 8242202728117562704
      // 253: lload 2
      // 254: pop2
      // 255: pop2
      // 256: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 25b: pop
      // 25c: aload 4
      // 25e: ifnonnull 05c
      // 261: return
   }

   public Module_2C3908() {
      long var1 = a ^ 24379568200479L;
      int var10001 = (int)f;
      int var10009 = 11032;
      long var10010 = 2383792929496758660L ^ var1;
      short var34 = 25469;
      long var10011 = 4748098826118672877L ^ var1;
      var10011 = 7329555488900990281L;
      super("CoordLogger", "Prints coords of sounds that play", ModuleCategory.WORLD);
      short var43 = 30230;
      long var10012 = 8553014029156263044L ^ var1;
      var10012 = 7331364328083289329L;
      int var50 = 4 ^ 5;
      int var10014 = 4 ^ 5;
      long var10013 = 7331741460538606156L;
      this.ӟ = new BooleanSetting("Teleportation", Boolean.valueOf((boolean)var50));
      short var35 = 12883;
      var10011 = 2714323685783920836L ^ var1;
      var10011 = 7331372830212255273L;
      String var36 = "EntityTeleportation";
      int var46 = 2 ^ 3;
      int var53 = 2 ^ 3;
      var10012 = 7331741460538606156L;
      this.ŗ = new BooleanSetting(var36, Boolean.valueOf((boolean)var46));
      var10009 = (short)16019;
      var10010 = 6774633837083749385L ^ var1;
      var10010 = 7331364328083289329L;
      String var28 = "EndPortals";
      int var39 = 3 >> 1;
      int var52 = 3 >> 1;
      var10011 = 7331741460538606156L;
      this.ź = new BooleanSetting(var28, Boolean.valueOf((boolean)var39));
      int var10008 = 11211;
      long var29 = 3824211555116906847L ^ var1;
      long var30 = 7331372830212255273L;
      String var22 = "EnderDragon";
      var10009 = 3 >> 1;
      int var48 = 3 >> 1;
      var10010 = 7331741460538606156L;
      this.ȟ = new BooleanSetting(var22, Boolean.valueOf((boolean)var10009));
      int var10007 = 8418;
      long var23 = 565716993734537850L ^ var1;
      long var24 = 7331364328083289329L;
      var10008 = 3 >> 1;
      int var41 = 3 >> 1;
      long var32 = 7331741460538606156L;
      this.Ψ = new BooleanSetting("Withers", Boolean.valueOf((boolean)var10008));
      short var10006 = 27733;
      long var19 = 3473953225250193094L ^ var1;
      long var20 = 7331372830212255273L;
      String var18 = "OtherSounds";
      var10007 = 5 >> 2;
      var10009 = 5 >> 2;
      long var26 = 7331741460538606156L;
      this.ɿ = new BooleanSetting(var18, Boolean.valueOf((boolean)var10007));
      this.Ѧ = new HashMap<>();
      int var10003 = 1;
      Setting[] var3 = new Setting[var10001];
      var10003 = (boolean)1;
      var10003 = 3 & 4;
      int var10005 = 1;
      long var7 = 7330873011215035391L;
      var3[var10003] = this.ӟ;
      var10003 = 4 ^ 5;
      var10005 = 4 ^ 5;
      long var9 = 7331123602245820923L;
      var3[var10003] = this.ŗ;
      boolean var10 = true;
      long var11 = 7323706608864630389L;
      var3[2] = this.ź;
      var10 = true;
      long var13 = 7323026064255393754L;
      var3[3] = this.ȟ;
      var10 = true;
      long var15 = 7331464220745412571L;
      var3[4] = this.Ψ;
      var10 = true;
      long var17 = 7330416651646519086L;
      var3[5] = this.ɿ;
      d<"$">(this, var3, 7328778663718827702L, var1);
   }

   @Subscribe
   private void Έ(EventPacket$Receive param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_2C3908.a J
      // 003: ldc2_w 25604903441601
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 7667666153226455954
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_69A968.ʰ ()[Ljava/lang/String;
      // 011: astore 4
      // 013: aload 0
      // 014: astore 5
      // 016: aload 1
      // 017: ldc2_w 7673362184949444301
      // 01a: lload 2
      // 01b: pop2
      // 01c: pop2
      // 01d: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 020: dup
      // 021: astore 6
      // 023: instanceof net/minecraft/class_2767
      // 026: aload 4
      // 028: ifnull 495
      // 02b: ifeq 470
      // 02e: goto 03e
      // 031: ldc2_w 7667213713203601457
      // 034: lload 2
      // 035: pop2
      // 036: pop2
      // 037: checkcast net/minecraft/class_151
      // 03a: invokestatic org/rusherhack/client/impl/Module_2C3908.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 03d: athrow
      // 03e: aload 6
      // 040: checkcast net/minecraft/class_2767
      // 043: astore 0
      // 044: aconst_null
      // 045: astore 6
      // 047: aload 0
      // 048: ldc2_w 7667308907812997885
      // 04b: lload 2
      // 04c: pop2
      // 04d: pop2
      // 04e: invokevirtual net/minecraft/class_2767.method_11894 ()Lnet/minecraft/class_6880;
      // 051: ldc2_w 7667008617797573991
      // 054: lload 2
      // 055: pop2
      // 056: pop2
      // 057: invokeinterface net/minecraft/class_6880.comp_349 ()Ljava/lang/Object; 1
      // 05c: ldc2_w 7665523707485144773
      // 05f: lload 2
      // 060: pop2
      // 061: pop2
      // 062: getstatic net/minecraft/class_3417.field_14981 Lnet/minecraft/class_3414;
      // 065: aload 4
      // 067: ifnull 164
      // 06a: if_acmpne 146
      // 06d: goto 07d
      // 070: ldc2_w 7667213713203601457
      // 073: lload 2
      // 074: pop2
      // 075: pop2
      // 076: checkcast net/minecraft/class_151
      // 079: invokestatic org/rusherhack/client/impl/Module_2C3908.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 07c: athrow
      // 07d: aload 5
      // 07f: ldc2_w 7673299504017349035
      // 082: lload 2
      // 083: pop2
      // 084: pop2
      // 085: getfield org/rusherhack/client/impl/Module_2C3908.ź Lorg/rusherhack/core/setting/BooleanSetting;
      // 088: ldc2_w 7673671607013317592
      // 08b: lload 2
      // 08c: pop2
      // 08d: pop2
      // 08e: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 091: checkcast java/lang/Boolean
      // 094: aload 4
      // 096: ifnull 15b
      // 099: goto 0a9
      // 09c: ldc2_w 7667213713203601457
      // 09f: lload 2
      // 0a0: pop2
      // 0a1: pop2
      // 0a2: checkcast net/minecraft/class_151
      // 0a5: invokestatic org/rusherhack/client/impl/Module_2C3908.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0a8: athrow
      // 0a9: ldc2_w 7673132240040133863
      // 0ac: lload 2
      // 0ad: pop2
      // 0ae: pop2
      // 0af: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0b2: ifeq 146
      // 0b5: goto 0c5
      // 0b8: ldc2_w 7667213713203601457
      // 0bb: lload 2
      // 0bc: pop2
      // 0bd: pop2
      // 0be: checkcast net/minecraft/class_151
      // 0c1: invokestatic org/rusherhack/client/impl/Module_2C3908.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c4: athrow
      // 0c5: sipush 12170
      // 0c8: ldc2_w 2726096836217991887
      // 0cb: lload 2
      // 0cc: lxor
      // 0cd: pop2
      // 0ce: pop
      // 0cf: ldc_w "End portal was activated at X: %s, Y: %s, Z: %s"
      // 0d2: ldc2_w 7665203373631365623
      // 0d5: lload 2
      // 0d6: pop2
      // 0d7: pop2
      // 0d8: checkcast java/lang/String
      // 0db: invokestatic org/rusherhack/core/utils/Version.$ (Ljava/lang/String;)Ljava/lang/String;
      // 0de: bipush 3
      // 0df: bipush 1
      // 0e0: dup
      // 0e1: pop2
      // 0e2: anewarray 88
      // 0e5: bipush 1
      // 0e6: dup
      // 0e7: pop2
      // 0e8: dup
      // 0e9: bipush 3
      // 0ea: bipush 3
      // 0eb: ixor
      // 0ec: bipush 1
      // 0ed: dup
      // 0ee: pop2
      // 0ef: aload 0
      // 0f0: ldc2_w 7666437840402473495
      // 0f3: lload 2
      // 0f4: pop2
      // 0f5: pop2
      // 0f6: invokevirtual net/minecraft/class_2767.method_11890 ()D
      // 0f9: ldc2_w 7674123880110729381
      // 0fc: lload 2
      // 0fd: pop2
      // 0fe: pop2
      // 0ff: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 102: aastore
      // 103: dup
      // 104: bipush 3
      // 105: bipush 5
      // 106: iand
      // 107: dup
      // 108: dup
      // 109: pop2
      // 10a: aload 0
      // 10b: ldc2_w 7666261650572189339
      // 10e: lload 2
      // 10f: pop2
      // 110: pop2
      // 111: invokevirtual net/minecraft/class_2767.method_11889 ()D
      // 114: ldc2_w 7674123880110729381
      // 117: lload 2
      // 118: pop2
      // 119: pop2
      // 11a: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 11d: aastore
      // 11e: dup
      // 11f: bipush 2
      // 120: bipush 1
      // 121: dup
      // 122: pop2
      // 123: aload 0
      // 124: ldc2_w 7667508097234183062
      // 127: lload 2
      // 128: pop2
      // 129: pop2
      // 12a: invokevirtual net/minecraft/class_2767.method_11893 ()D
      // 12d: ldc2_w 7674123880110729381
      // 130: lload 2
      // 131: pop2
      // 132: pop2
      // 133: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 136: aastore
      // 137: ldc2_w 7667294839434016246
      // 13a: lload 2
      // 13b: invokedynamic Ð (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_2C3908.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 140: dup
      // 141: astore 6
      // 143: goto 443
      // 146: aload 0
      // 147: ldc2_w 7667308907812997885
      // 14a: lload 2
      // 14b: pop2
      // 14c: pop2
      // 14d: invokevirtual net/minecraft/class_2767.method_11894 ()Lnet/minecraft/class_6880;
      // 150: ldc2_w 7667008617797573991
      // 153: lload 2
      // 154: pop2
      // 155: pop2
      // 156: invokeinterface net/minecraft/class_6880.comp_349 ()Ljava/lang/Object; 1
      // 15b: ldc2_w 7666580050239317288
      // 15e: lload 2
      // 15f: pop2
      // 160: pop2
      // 161: getstatic net/minecraft/class_3417.field_14773 Lnet/minecraft/class_3414;
      // 164: aload 4
      // 166: ifnull 278
      // 169: if_acmpne 245
      // 16c: goto 17c
      // 16f: ldc2_w 7667213713203601457
      // 172: lload 2
      // 173: pop2
      // 174: pop2
      // 175: checkcast net/minecraft/class_151
      // 178: invokestatic org/rusherhack/client/impl/Module_2C3908.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 17b: athrow
      // 17c: aload 5
      // 17e: ldc2_w 7673742398432907268
      // 181: lload 2
      // 182: pop2
      // 183: pop2
      // 184: getfield org/rusherhack/client/impl/Module_2C3908.ȟ Lorg/rusherhack/core/setting/BooleanSetting;
      // 187: ldc2_w 7673671607013317592
      // 18a: lload 2
      // 18b: pop2
      // 18c: pop2
      // 18d: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 190: checkcast java/lang/Boolean
      // 193: aload 4
      // 195: ifnull 25a
      // 198: goto 1a8
      // 19b: ldc2_w 7667213713203601457
      // 19e: lload 2
      // 19f: pop2
      // 1a0: pop2
      // 1a1: checkcast net/minecraft/class_151
      // 1a4: invokestatic org/rusherhack/client/impl/Module_2C3908.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1a7: athrow
      // 1a8: ldc2_w 7673132240040133863
      // 1ab: lload 2
      // 1ac: pop2
      // 1ad: pop2
      // 1ae: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 1b1: ifeq 245
      // 1b4: goto 1c4
      // 1b7: ldc2_w 7667213713203601457
      // 1ba: lload 2
      // 1bb: pop2
      // 1bc: pop2
      // 1bd: checkcast net/minecraft/class_151
      // 1c0: invokestatic org/rusherhack/client/impl/Module_2C3908.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1c3: athrow
      // 1c4: sipush 13106
      // 1c7: ldc2_w 2792959026117832306
      // 1ca: lload 2
      // 1cb: lxor
      // 1cc: pop2
      // 1cd: pop
      // 1ce: ldc_w "Ender dragon was killed at X: %s, Y: %s, Z: %s"
      // 1d1: ldc2_w 7665192976900160303
      // 1d4: lload 2
      // 1d5: pop2
      // 1d6: pop2
      // 1d7: checkcast java/lang/String
      // 1da: invokestatic org/rusherhack/core/command/CommandUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // 1dd: bipush 3
      // 1de: bipush 1
      // 1df: dup
      // 1e0: pop2
      // 1e1: anewarray 88
      // 1e4: bipush 1
      // 1e5: dup
      // 1e6: pop2
      // 1e7: dup
      // 1e8: bipush 3
      // 1e9: bipush 3
      // 1ea: ixor
      // 1eb: bipush 1
      // 1ec: dup
      // 1ed: pop2
      // 1ee: aload 0
      // 1ef: ldc2_w 7666437840402473495
      // 1f2: lload 2
      // 1f3: pop2
      // 1f4: pop2
      // 1f5: invokevirtual net/minecraft/class_2767.method_11890 ()D
      // 1f8: ldc2_w 7674123880110729381
      // 1fb: lload 2
      // 1fc: pop2
      // 1fd: pop2
      // 1fe: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 201: aastore
      // 202: dup
      // 203: bipush 4
      // 204: bipush 5
      // 205: ixor
      // 206: dup
      // 207: dup
      // 208: pop2
      // 209: aload 0
      // 20a: ldc2_w 7666261650572189339
      // 20d: lload 2
      // 20e: pop2
      // 20f: pop2
      // 210: invokevirtual net/minecraft/class_2767.method_11889 ()D
      // 213: ldc2_w 7674123880110729381
      // 216: lload 2
      // 217: pop2
      // 218: pop2
      // 219: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 21c: aastore
      // 21d: dup
      // 21e: bipush 2
      // 21f: bipush 1
      // 220: dup
      // 221: pop2
      // 222: aload 0
      // 223: ldc2_w 7667508097234183062
      // 226: lload 2
      // 227: pop2
      // 228: pop2
      // 229: invokevirtual net/minecraft/class_2767.method_11893 ()D
      // 22c: ldc2_w 7674123880110729381
      // 22f: lload 2
      // 230: pop2
      // 231: pop2
      // 232: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 235: aastore
      // 236: ldc2_w 7667294839434016246
      // 239: lload 2
      // 23a: invokedynamic Ð (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_2C3908.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23f: dup
      // 240: astore 6
      // 242: goto 443
      // 245: aload 0
      // 246: ldc2_w 7667308907812997885
      // 249: lload 2
      // 24a: pop2
      // 24b: pop2
      // 24c: invokevirtual net/minecraft/class_2767.method_11894 ()Lnet/minecraft/class_6880;
      // 24f: ldc2_w 7667008617797573991
      // 252: lload 2
      // 253: pop2
      // 254: pop2
      // 255: invokeinterface net/minecraft/class_6880.comp_349 ()Ljava/lang/Object; 1
      // 25a: aload 4
      // 25c: ifnull 29f
      // 25f: ldc2_w 7666147106695318424
      // 262: lload 2
      // 263: pop2
      // 264: pop2
      // 265: getstatic net/minecraft/class_3417.field_14792 Lnet/minecraft/class_3414;
      // 268: goto 278
      // 26b: ldc2_w 7667213713203601457
      // 26e: lload 2
      // 26f: pop2
      // 270: pop2
      // 271: checkcast net/minecraft/class_151
      // 274: invokestatic org/rusherhack/client/impl/Module_2C3908.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 277: athrow
      // 278: if_acmpne 344
      // 27b: aload 5
      // 27d: ldc2_w 7665292285581991941
      // 280: lload 2
      // 281: pop2
      // 282: pop2
      // 283: getfield org/rusherhack/client/impl/Module_2C3908.Ψ Lorg/rusherhack/core/setting/BooleanSetting;
      // 286: ldc2_w 7673671607013317592
      // 289: lload 2
      // 28a: pop2
      // 28b: pop2
      // 28c: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 28f: goto 29f
      // 292: ldc2_w 7667213713203601457
      // 295: lload 2
      // 296: pop2
      // 297: pop2
      // 298: checkcast net/minecraft/class_151
      // 29b: invokestatic org/rusherhack/client/impl/Module_2C3908.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 29e: athrow
      // 29f: checkcast java/lang/Boolean
      // 2a2: ldc2_w 7673132240040133863
      // 2a5: lload 2
      // 2a6: pop2
      // 2a7: pop2
      // 2a8: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 2ab: aload 4
      // 2ad: ifnull 379
      // 2b0: ifeq 344
      // 2b3: goto 2c3
      // 2b6: ldc2_w 7667213713203601457
      // 2b9: lload 2
      // 2ba: pop2
      // 2bb: pop2
      // 2bc: checkcast net/minecraft/class_151
      // 2bf: invokestatic org/rusherhack/client/impl/Module_2C3908.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2c2: athrow
      // 2c3: sipush 32379
      // 2c6: ldc2_w 1085549789251052348
      // 2c9: lload 2
      // 2ca: lxor
      // 2cb: pop2
      // 2cc: pop
      // 2cd: ldc_w "Wither has been spawned at X: %s, Y: %s, Z: %s"
      // 2d0: ldc2_w 7665203373631365623
      // 2d3: lload 2
      // 2d4: pop2
      // 2d5: pop2
      // 2d6: checkcast java/lang/String
      // 2d9: invokestatic org/rusherhack/core/utils/Version.$ (Ljava/lang/String;)Ljava/lang/String;
      // 2dc: bipush 3
      // 2dd: bipush 1
      // 2de: dup
      // 2df: pop2
      // 2e0: anewarray 88
      // 2e3: bipush 1
      // 2e4: dup
      // 2e5: pop2
      // 2e6: dup
      // 2e7: bipush 3
      // 2e8: bipush 4
      // 2e9: iand
      // 2ea: bipush 1
      // 2eb: dup
      // 2ec: pop2
      // 2ed: aload 0
      // 2ee: ldc2_w 7666437840402473495
      // 2f1: lload 2
      // 2f2: pop2
      // 2f3: pop2
      // 2f4: invokevirtual net/minecraft/class_2767.method_11890 ()D
      // 2f7: ldc2_w 7674123880110729381
      // 2fa: lload 2
      // 2fb: pop2
      // 2fc: pop2
      // 2fd: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 300: aastore
      // 301: dup
      // 302: bipush 5
      // 303: bipush 2
      // 304: ishr
      // 305: dup
      // 306: dup
      // 307: pop2
      // 308: aload 0
      // 309: ldc2_w 7666261650572189339
      // 30c: lload 2
      // 30d: pop2
      // 30e: pop2
      // 30f: invokevirtual net/minecraft/class_2767.method_11889 ()D
      // 312: ldc2_w 7674123880110729381
      // 315: lload 2
      // 316: pop2
      // 317: pop2
      // 318: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 31b: aastore
      // 31c: dup
      // 31d: bipush 2
      // 31e: bipush 1
      // 31f: dup
      // 320: pop2
      // 321: aload 0
      // 322: ldc2_w 7667508097234183062
      // 325: lload 2
      // 326: pop2
      // 327: pop2
      // 328: invokevirtual net/minecraft/class_2767.method_11893 ()D
      // 32b: ldc2_w 7674123880110729381
      // 32e: lload 2
      // 32f: pop2
      // 330: pop2
      // 331: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 334: aastore
      // 335: ldc2_w 7667294839434016246
      // 338: lload 2
      // 339: invokedynamic Ð (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_2C3908.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33e: dup
      // 33f: astore 6
      // 341: goto 443
      // 344: new net/minecraft/class_243
      // 347: dup
      // 348: aload 0
      // 349: ldc2_w 7666437840402473495
      // 34c: lload 2
      // 34d: pop2
      // 34e: pop2
      // 34f: invokevirtual net/minecraft/class_2767.method_11890 ()D
      // 352: aload 0
      // 353: ldc2_w 7666261650572189339
      // 356: lload 2
      // 357: pop2
      // 358: pop2
      // 359: invokevirtual net/minecraft/class_2767.method_11889 ()D
      // 35c: aload 0
      // 35d: ldc2_w 7667508097234183062
      // 360: lload 2
      // 361: pop2
      // 362: pop2
      // 363: invokevirtual net/minecraft/class_2767.method_11893 ()D
      // 366: invokespecial net/minecraft/class_243.<init> (DDD)V
      // 369: ldc2_w 7673018677584675178
      // 36c: lload 2
      // 36d: pop2
      // 36e: pop2
      // 36f: checkcast net/minecraft/class_243
      // 372: invokestatic org/rusherhack/client/C_B160FD.Ο (Lnet/minecraft/class_243;)F
      // 375: ldc_w 255.0
      // 378: fcmpl
      // 379: aload 4
      // 37b: ifnull 3c1
      // 37e: ifle 441
      // 381: goto 391
      // 384: ldc2_w 7667213713203601457
      // 387: lload 2
      // 388: pop2
      // 389: pop2
      // 38a: checkcast net/minecraft/class_151
      // 38d: invokestatic org/rusherhack/client/impl/Module_2C3908.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 390: athrow
      // 391: aload 5
      // 393: ldc2_w 7666497100927191280
      // 396: lload 2
      // 397: pop2
      // 398: pop2
      // 399: getfield org/rusherhack/client/impl/Module_2C3908.ɿ Lorg/rusherhack/core/setting/BooleanSetting;
      // 39c: ldc2_w 7673671607013317592
      // 39f: lload 2
      // 3a0: pop2
      // 3a1: pop2
      // 3a2: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 3a5: checkcast java/lang/Boolean
      // 3a8: ldc2_w 7673132240040133863
      // 3ab: lload 2
      // 3ac: pop2
      // 3ad: pop2
      // 3ae: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 3b1: goto 3c1
      // 3b4: ldc2_w 7667213713203601457
      // 3b7: lload 2
      // 3b8: pop2
      // 3b9: pop2
      // 3ba: checkcast net/minecraft/class_151
      // 3bd: invokestatic org/rusherhack/client/impl/Module_2C3908.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3c0: athrow
      // 3c1: ifeq 441
      // 3c4: sipush 2003
      // 3c7: ldc2_w 3226362645815024272
      // 3ca: lload 2
      // 3cb: lxor
      // 3cc: pop2
      // 3cd: pop
      // 3ce: ldc_w "Unknown sound at X: %s, Y: %s, Z: %s"
      // 3d1: ldc2_w 7665192976900160303
      // 3d4: lload 2
      // 3d5: pop2
      // 3d6: pop2
      // 3d7: checkcast java/lang/String
      // 3da: invokestatic org/rusherhack/core/command/CommandUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // 3dd: bipush 3
      // 3de: bipush 1
      // 3df: dup
      // 3e0: pop2
      // 3e1: anewarray 88
      // 3e4: bipush 1
      // 3e5: dup
      // 3e6: pop2
      // 3e7: dup
      // 3e8: bipush 5
      // 3e9: bipush 3
      // 3ea: ishr
      // 3eb: bipush 1
      // 3ec: dup
      // 3ed: pop2
      // 3ee: aload 0
      // 3ef: ldc2_w 7666437840402473495
      // 3f2: lload 2
      // 3f3: pop2
      // 3f4: pop2
      // 3f5: invokevirtual net/minecraft/class_2767.method_11890 ()D
      // 3f8: ldc2_w 7674123880110729381
      // 3fb: lload 2
      // 3fc: pop2
      // 3fd: pop2
      // 3fe: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 401: aastore
      // 402: dup
      // 403: bipush 2
      // 404: bipush 3
      // 405: ixor
      // 406: dup
      // 407: dup
      // 408: pop2
      // 409: aload 0
      // 40a: ldc2_w 7666261650572189339
      // 40d: lload 2
      // 40e: pop2
      // 40f: pop2
      // 410: invokevirtual net/minecraft/class_2767.method_11889 ()D
      // 413: ldc2_w 7674123880110729381
      // 416: lload 2
      // 417: pop2
      // 418: pop2
      // 419: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 41c: aastore
      // 41d: dup
      // 41e: bipush 2
      // 41f: bipush 1
      // 420: dup
      // 421: pop2
      // 422: aload 0
      // 423: ldc2_w 7667508097234183062
      // 426: lload 2
      // 427: pop2
      // 428: pop2
      // 429: invokevirtual net/minecraft/class_2767.method_11893 ()D
      // 42c: ldc2_w 7674123880110729381
      // 42f: lload 2
      // 430: pop2
      // 431: pop2
      // 432: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 435: aastore
      // 436: ldc2_w 7667294839434016246
      // 439: lload 2
      // 43a: invokedynamic Ð (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_2C3908.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43f: astore 6
      // 441: aload 6
      // 443: ifnull 743
      // 446: aload 5
      // 448: ldc2_w 7667993235564293770
      // 44b: lload 2
      // 44c: pop2
      // 44d: pop2
      // 44e: getstatic org/rusherhack/core/notification/NotificationType.INFO Lorg/rusherhack/core/notification/NotificationType;
      // 451: aload 6
      // 453: ldc2_w 7665625382196874223
      // 456: lload 2
      // 457: pop2
      // 458: pop2
      // 459: checkcast java/lang/String
      // 45c: checkcast org/rusherhack/core/notification/NotificationType
      // 45f: invokevirtual org/rusherhack/client/api/feature/module/Module.sendNotification (Lorg/rusherhack/core/notification/NotificationType;Ljava/lang/String;)V
      // 462: return
      // 463: ldc2_w 7667213713203601457
      // 466: lload 2
      // 467: pop2
      // 468: pop2
      // 469: checkcast net/minecraft/class_151
      // 46c: invokestatic org/rusherhack/client/impl/Module_2C3908.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 46f: athrow
      // 470: aload 1
      // 471: ldc2_w 7673362184949444301
      // 474: lload 2
      // 475: pop2
      // 476: pop2
      // 477: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 47a: dup
      // 47b: astore 6
      // 47d: aload 4
      // 47f: ifnull 49a
      // 482: instanceof net/minecraft/class_2777
      // 485: goto 495
      // 488: ldc2_w 7667213713203601457
      // 48b: lload 2
      // 48c: pop2
      // 48d: pop2
      // 48e: checkcast net/minecraft/class_151
      // 491: invokestatic org/rusherhack/client/impl/Module_2C3908.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 494: athrow
      // 495: ifeq 743
      // 498: aload 6
      // 49a: checkcast net/minecraft/class_2777
      // 49d: astore 1
      // 49e: aload 5
      // 4a0: ldc2_w 7666080352677670437
      // 4a3: lload 2
      // 4a4: pop2
      // 4a5: pop2
      // 4a6: getfield org/rusherhack/client/impl/Module_2C3908.ŗ Lorg/rusherhack/core/setting/BooleanSetting;
      // 4a9: ldc2_w 7673671607013317592
      // 4ac: lload 2
      // 4ad: pop2
      // 4ae: pop2
      // 4af: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 4b2: checkcast java/lang/Boolean
      // 4b5: ldc2_w 7673132240040133863
      // 4b8: lload 2
      // 4b9: pop2
      // 4ba: pop2
      // 4bb: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 4be: ifeq 743
      // 4c1: ldc2_w 7667648526599625049
      // 4c4: lload 2
      // 4c5: pop2
      // 4c6: pop2
      // 4c7: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 4ca: ldc2_w 7673560403254178095
      // 4cd: lload 2
      // 4ce: pop2
      // 4cf: pop2
      // 4d0: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 4d3: aload 1
      // 4d4: ldc2_w 7673891266533365214
      // 4d7: lload 2
      // 4d8: pop2
      // 4d9: pop2
      // 4da: invokevirtual net/minecraft/class_2777.comp_3237 ()I
      // 4dd: ldc2_w 7665902837608905033
      // 4e0: lload 2
      // 4e1: pop2
      // 4e2: pop2
      // 4e3: invokevirtual net/minecraft/class_638.method_8469 (I)Lnet/minecraft/class_1297;
      // 4e6: dup
      // 4e7: astore 6
      // 4e9: ifnull 523
      // 4ec: ldc2_w 7667648526599625049
      // 4ef: lload 2
      // 4f0: pop2
      // 4f1: pop2
      // 4f2: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 4f5: ldc2_w 7666760747858375303
      // 4f8: lload 2
      // 4f9: pop2
      // 4fa: pop2
      // 4fb: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 4fe: aload 6
      // 500: ldc2_w 7667402954537492404
      // 503: lload 2
      // 504: pop2
      // 505: pop2
      // 506: checkcast net/minecraft/class_1297
      // 509: invokevirtual net/minecraft/class_1297.method_5739 (Lnet/minecraft/class_1297;)F
      // 50c: ldc_w 255.0
      // 50f: fcmpg
      // 510: ifge 531
      // 513: goto 523
      // 516: ldc2_w 7667213713203601457
      // 519: lload 2
      // 51a: pop2
      // 51b: pop2
      // 51c: checkcast net/minecraft/class_151
      // 51f: invokestatic org/rusherhack/client/impl/Module_2C3908.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 522: athrow
      // 523: return
      // 524: ldc2_w 7667213713203601457
      // 527: lload 2
      // 528: pop2
      // 529: pop2
      // 52a: checkcast net/minecraft/class_151
      // 52d: invokestatic org/rusherhack/client/impl/Module_2C3908.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 530: athrow
      // 531: aload 1
      // 532: ldc2_w 7674029269785959910
      // 535: lload 2
      // 536: pop2
      // 537: pop2
      // 538: invokevirtual net/minecraft/class_2777.comp_3238 ()Lnet/minecraft/class_10182;
      // 53b: ldc2_w 7665759357191502631
      // 53e: lload 2
      // 53f: pop2
      // 540: pop2
      // 541: invokevirtual net/minecraft/class_10182.comp_3148 ()Lnet/minecraft/class_243;
      // 544: astore 1
      // 545: aload 6
      // 547: instanceof net/minecraft/class_1657
      // 54a: aload 4
      // 54c: ifnull 61f
      // 54f: aload 6
      // 551: swap
      // 552: ifeq 61c
      // 555: goto 565
      // 558: ldc2_w 7667213713203601457
      // 55b: lload 2
      // 55c: pop2
      // 55d: pop2
      // 55e: checkcast net/minecraft/class_151
      // 561: invokestatic org/rusherhack/client/impl/Module_2C3908.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 564: athrow
      // 565: checkcast net/minecraft/class_1657
      // 568: ldc2_w 7668413458359610122
      // 56b: lload 2
      // 56c: pop2
      // 56d: pop2
      // 56e: invokevirtual net/minecraft/class_1657.method_5477 ()Lnet/minecraft/class_2561;
      // 571: ldc2_w 7666931372582248192
      // 574: lload 2
      // 575: pop2
      // 576: pop2
      // 577: invokeinterface net/minecraft/class_2561.getString ()Ljava/lang/String; 1
      // 57c: astore 7
      // 57e: aload 5
      // 580: ldc2_w 7667993235564293770
      // 583: lload 2
      // 584: pop2
      // 585: pop2
      // 586: getstatic org/rusherhack/core/notification/NotificationType.INFO Lorg/rusherhack/core/notification/NotificationType;
      // 589: sipush 32699
      // 58c: ldc2_w 5660847901793395444
      // 58f: lload 2
      // 590: lxor
      // 591: pop2
      // 592: pop
      // 593: ldc_w "%s teleported in the direction of X: %s, Y: %s, Z: %s"
      // 596: ldc2_w 7665203373631365623
      // 599: lload 2
      // 59a: pop2
      // 59b: pop2
      // 59c: checkcast java/lang/String
      // 59f: invokestatic org/rusherhack/core/utils/Version.$ (Ljava/lang/String;)Ljava/lang/String;
      // 5a2: bipush 4
      // 5a3: bipush 1
      // 5a4: dup
      // 5a5: pop2
      // 5a6: anewarray 88
      // 5a9: bipush 1
      // 5aa: dup
      // 5ab: pop2
      // 5ac: dup
      // 5ad: bipush 3
      // 5ae: bipush 3
      // 5af: ixor
      // 5b0: bipush 1
      // 5b1: dup
      // 5b2: pop2
      // 5b3: aload 7
      // 5b5: aastore
      // 5b6: dup
      // 5b7: bipush 5
      // 5b8: bipush 2
      // 5b9: ishr
      // 5ba: dup
      // 5bb: dup
      // 5bc: pop2
      // 5bd: aload 1
      // 5be: ldc2_w 7665477367998670054
      // 5c1: lload 2
      // 5c2: pop2
      // 5c3: pop2
      // 5c4: getfield net/minecraft/class_243.field_1352 D
      // 5c7: ldc2_w 7674123880110729381
      // 5ca: lload 2
      // 5cb: pop2
      // 5cc: pop2
      // 5cd: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 5d0: aastore
      // 5d1: dup
      // 5d2: bipush 2
      // 5d3: bipush 1
      // 5d4: dup
      // 5d5: pop2
      // 5d6: aload 1
      // 5d7: ldc2_w 7673231990852150496
      // 5da: lload 2
      // 5db: pop2
      // 5dc: pop2
      // 5dd: getfield net/minecraft/class_243.field_1351 D
      // 5e0: ldc2_w 7674123880110729381
      // 5e3: lload 2
      // 5e4: pop2
      // 5e5: pop2
      // 5e6: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 5e9: aastore
      // 5ea: dup
      // 5eb: bipush 3
      // 5ec: bipush 1
      // 5ed: dup
      // 5ee: pop2
      // 5ef: aload 1
      // 5f0: ldc2_w 7668071016792326000
      // 5f3: lload 2
      // 5f4: pop2
      // 5f5: pop2
      // 5f6: getfield net/minecraft/class_243.field_1350 D
      // 5f9: ldc2_w 7674123880110729381
      // 5fc: lload 2
      // 5fd: pop2
      // 5fe: pop2
      // 5ff: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 602: aastore
      // 603: ldc2_w 7667294839434016246
      // 606: lload 2
      // 607: invokedynamic Ð (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_2C3908.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60c: ldc2_w 7665625382196874223
      // 60f: lload 2
      // 610: pop2
      // 611: pop2
      // 612: checkcast java/lang/String
      // 615: checkcast org/rusherhack/core/notification/NotificationType
      // 618: invokevirtual org/rusherhack/client/api/feature/module/Module.sendNotification (Lorg/rusherhack/core/notification/NotificationType;Ljava/lang/String;)V
      // 61b: return
      // 61c: instanceof net/minecraft/class_6025
      // 61f: ifeq 743
      // 622: aload 6
      // 624: checkcast net/minecraft/class_6025
      // 627: dup
      // 628: astore 0
      // 629: ldc2_w 7665893819113210975
      // 62c: lload 2
      // 62d: pop2
      // 62e: pop2
      // 62f: invokeinterface net/minecraft/class_6025.method_66287 ()Lnet/minecraft/class_10583; 1
      // 634: aload 4
      // 636: ifnull 668
      // 639: ifnull 743
      // 63c: goto 64c
      // 63f: ldc2_w 7667213713203601457
      // 642: lload 2
      // 643: pop2
      // 644: pop2
      // 645: checkcast net/minecraft/class_151
      // 648: invokestatic org/rusherhack/client/impl/Module_2C3908.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 64b: athrow
      // 64c: aload 0
      // 64d: ldc2_w 7665893819113210975
      // 650: lload 2
      // 651: pop2
      // 652: pop2
      // 653: invokeinterface net/minecraft/class_6025.method_66287 ()Lnet/minecraft/class_10583; 1
      // 658: goto 668
      // 65b: ldc2_w 7667213713203601457
      // 65e: lload 2
      // 65f: pop2
      // 660: pop2
      // 661: checkcast net/minecraft/class_151
      // 664: invokestatic org/rusherhack/client/impl/Module_2C3908.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 667: athrow
      // 668: ldc2_w 7668100609827442273
      // 66b: lload 2
      // 66c: pop2
      // 66d: pop2
      // 66e: invokevirtual net/minecraft/class_10583.method_66263 ()Ljava/util/UUID;
      // 671: ldc2_w 7667570837398512492
      // 674: lload 2
      // 675: pop2
      // 676: pop2
      // 677: invokevirtual java/util/UUID.toString ()Ljava/lang/String;
      // 67a: ldc2_w 7668161934444394254
      // 67d: lload 2
      // 67e: pop2
      // 67f: pop2
      // 680: checkcast java/lang/String
      // 683: invokestatic org/rusherhack/client/C_FB8FB9.ձ (Ljava/lang/String;)Ljava/lang/String;
      // 686: astore 7
      // 688: aload 6
      // 68a: ldc2_w 7667069591445397549
      // 68d: lload 2
      // 68e: pop2
      // 68f: pop2
      // 690: invokevirtual net/minecraft/class_1297.method_5477 ()Lnet/minecraft/class_2561;
      // 693: ldc2_w 7666931372582248192
      // 696: lload 2
      // 697: pop2
      // 698: pop2
      // 699: invokeinterface net/minecraft/class_2561.getString ()Ljava/lang/String; 1
      // 69e: astore 0
      // 69f: aload 5
      // 6a1: ldc2_w 7667993235564293770
      // 6a4: lload 2
      // 6a5: pop2
      // 6a6: pop2
      // 6a7: getstatic org/rusherhack/core/notification/NotificationType.INFO Lorg/rusherhack/core/notification/NotificationType;
      // 6aa: sipush 23724
      // 6ad: ldc2_w 2398610607052784109
      // 6b0: lload 2
      // 6b1: lxor
      // 6b2: pop2
      // 6b3: pop
      // 6b4: ldc_w "%s's %s teleported in the direction of X: %s, Y: %s, Z: %s"
      // 6b7: ldc2_w 7665192976900160303
      // 6ba: lload 2
      // 6bb: pop2
      // 6bc: pop2
      // 6bd: checkcast java/lang/String
      // 6c0: invokestatic org/rusherhack/core/command/CommandUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // 6c3: bipush 5
      // 6c4: bipush 1
      // 6c5: dup
      // 6c6: pop2
      // 6c7: anewarray 88
      // 6ca: bipush 1
      // 6cb: dup
      // 6cc: pop2
      // 6cd: dup
      // 6ce: bipush 3
      // 6cf: bipush 4
      // 6d0: iand
      // 6d1: bipush 1
      // 6d2: dup
      // 6d3: pop2
      // 6d4: aload 7
      // 6d6: aastore
      // 6d7: dup
      // 6d8: bipush 5
      // 6d9: bipush 2
      // 6da: ishr
      // 6db: dup
      // 6dc: dup
      // 6dd: pop2
      // 6de: aload 0
      // 6df: aastore
      // 6e0: dup
      // 6e1: bipush 2
      // 6e2: bipush 1
      // 6e3: dup
      // 6e4: pop2
      // 6e5: aload 1
      // 6e6: ldc2_w 7665477367998670054
      // 6e9: lload 2
      // 6ea: pop2
      // 6eb: pop2
      // 6ec: getfield net/minecraft/class_243.field_1352 D
      // 6ef: ldc2_w 7674123880110729381
      // 6f2: lload 2
      // 6f3: pop2
      // 6f4: pop2
      // 6f5: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 6f8: aastore
      // 6f9: dup
      // 6fa: bipush 3
      // 6fb: bipush 1
      // 6fc: dup
      // 6fd: pop2
      // 6fe: aload 1
      // 6ff: ldc2_w 7673231990852150496
      // 702: lload 2
      // 703: pop2
      // 704: pop2
      // 705: getfield net/minecraft/class_243.field_1351 D
      // 708: ldc2_w 7674123880110729381
      // 70b: lload 2
      // 70c: pop2
      // 70d: pop2
      // 70e: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 711: aastore
      // 712: dup
      // 713: bipush 4
      // 714: bipush 1
      // 715: dup
      // 716: pop2
      // 717: aload 1
      // 718: ldc2_w 7668071016792326000
      // 71b: lload 2
      // 71c: pop2
      // 71d: pop2
      // 71e: getfield net/minecraft/class_243.field_1350 D
      // 721: ldc2_w 7674123880110729381
      // 724: lload 2
      // 725: pop2
      // 726: pop2
      // 727: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 72a: aastore
      // 72b: ldc2_w 7667294839434016246
      // 72e: lload 2
      // 72f: invokedynamic Ð (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_2C3908.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 734: ldc2_w 7665625382196874223
      // 737: lload 2
      // 738: pop2
      // 739: pop2
      // 73a: checkcast java/lang/String
      // 73d: checkcast org/rusherhack/core/notification/NotificationType
      // 740: invokevirtual org/rusherhack/client/api/feature/module/Module.sendNotification (Lorg/rusherhack/core/notification/NotificationType;Ljava/lang/String;)V
      // 743: return
   }

   @Subscribe
   private void ռ(EventQuit var1) {
      long var2 = a ^ 124198121129797L;
      long var10001 = -5048805258050007805L;
      var10001 = -5045784746119001327L;
      this.Ѧ.clear();
   }

   static {
      b();
      long var5 = a ^ 54373550431860L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var5 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)((int)(var5 << var8 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var14 = new String[15];
      int var12 = 0;
      String var11 = "\u0006\b\u008d¦\u0002\u001d\u0006\u0093Áír\u0012s@¦øxµ4â\u0096\u008dzËæ^S(\u001a,hÐH\u0013.W\u0097ç¼6ø\u0085hK\u000b7G\u0019,ö$Úì\u001d«\u0098D\u0091\u0080çsM¤£¦R\u0015I» \u0001\r\u0083\u0016c·¢º`Gæ¯åöGB\u0002oÆ51\u009b~£\u008bö\u001c²/ò×\u0096+¾-\u0010Fó:¤:lf-K¥û3éÊ\u000e#P~}Ð\u00adC§\u0017\u0006\u0096ÕßS^0GMç]\u0084nl\u0018QTz×4ñIÝ\u00056\u0007\u0094¹®A¨\u0011Q[£\u0080UÚ·ã\u008bràZe\u0017\u009b2q§GkZDüÜk¼O.2\u001f\\\u0090úÜ\u0012z\u008a¯*Ú¦HÅ\u0091\u0089&\u0007KR¤U\u0090\u0016\u0013(p\u0097ÃO\u0098\u0086\u0016ÓÅ5q3\u001axÀmAùè||hgi¼&¹;k\u0011ù¨n\u0083/\u000bôS>Àu:¾z\u009b¨D'\tÁï±Ù\\1±\u0001\u0002\u009eh 0¡\u001aüÙ:d\u001c=|\u0003Ì\u0019ø^¤FkoxÃç÷<±«(\u0091\u008e\u001dÂ·õëÔù¯ÛrËyÖ\u0092.¶°,b\u0098º`q¨ê\nøÙ\u0016×|_Mºõ'ª§O,@Æ×|ú3ÓsÕs®\u008b\u008b^tE\rµ\u0018£Ó¥\fÎz_fOä\f\u0096\u0084q\u0095\u0018´+\u008eõ\u0087Úã\u0011ùV=7\u009eÅÚ¾\u0017¢)dþÖù\u008aHD\u001fý¥>¸\u0011-ÄS\u008eºÝSËÚ´èn\u0005¸YÁ]ãÚ\u0097\u0013\u001bÚÔL¨¯\u0080ÞGBUn£\u0019h\u0086£\u007f®Ç\u0096§%Ñ\u0017\u0018\tJòÎg9\u0018÷Ì½\u0000\u001böZ\u008aµ\u0019± %zÉCûüÝr\u0089Ò ¥q±ºÙ{q\u0015ê]êîjW%£ß#£\u00adY Õ^)\u001f&Ç\u0083Ï\u007fZ\u0093\u000b=2\u0089:Y/V\u009f«\u000eÓ¢è:1a²6\u001aSH`ô\u0089Pä²âTTdäMñ!\b\f?tçX\u0085ÅðPIsiü¡©êºúv\u008aMO\u0085\u001fÍ[Ù\"*È®\bò\u0086,ë\u0087ÿØÝ\u0017·Åt8©%K\u0093ûHoÏ\u0093\u0004§\u0099`OP+©zíÄ\u008fn´Ið¨\u0006A\u0001³Ý¾x^óNú¦\r¹§NYJm\u0080Ê\u0082S¢\u0084x\u0083á\u001f\u001fôâ¸Q\u009cos=-\u0088°Ëjh\u0097â=\u0001%§Z~\u0000^ë\u001a¿\u0088 FZìsª\u001c\u0088\u009aµ\u0004!¾¦\u0097æ°\u0088\u009c`Ñ×4E\u008bP$£dz\b×\u0084í¹|V÷²\u0000Â!\u0090\u0015ñ\u0084ª\u008d\u0087\u0015¸ð\u0084ø¯\u001b\u0099³Ðßrq<\u0089ÒÅ\u0014\u0010%'H1i&[ù\u008dÂ\u0092ç@Ï\u0080Éfg\u000eÈ½3î\u00042à-\f_b®Ö²8}\u00962Û";
      int var13 = "\u0006\b\u008d¦\u0002\u001d\u0006\u0093Áír\u0012s@¦øxµ4â\u0096\u008dzËæ^S(\u001a,hÐH\u0013.W\u0097ç¼6ø\u0085hK\u000b7G\u0019,ö$Úì\u001d«\u0098D\u0091\u0080çsM¤£¦R\u0015I» \u0001\r\u0083\u0016c·¢º`Gæ¯åöGB\u0002oÆ51\u009b~£\u008bö\u001c²/ò×\u0096+¾-\u0010Fó:¤:lf-K¥û3éÊ\u000e#P~}Ð\u00adC§\u0017\u0006\u0096ÕßS^0GMç]\u0084nl\u0018QTz×4ñIÝ\u00056\u0007\u0094¹®A¨\u0011Q[£\u0080UÚ·ã\u008bràZe\u0017\u009b2q§GkZDüÜk¼O.2\u001f\\\u0090úÜ\u0012z\u008a¯*Ú¦HÅ\u0091\u0089&\u0007KR¤U\u0090\u0016\u0013(p\u0097ÃO\u0098\u0086\u0016ÓÅ5q3\u001axÀmAùè||hgi¼&¹;k\u0011ù¨n\u0083/\u000bôS>Àu:¾z\u009b¨D'\tÁï±Ù\\1±\u0001\u0002\u009eh 0¡\u001aüÙ:d\u001c=|\u0003Ì\u0019ø^¤FkoxÃç÷<±«(\u0091\u008e\u001dÂ·õëÔù¯ÛrËyÖ\u0092.¶°,b\u0098º`q¨ê\nøÙ\u0016×|_Mºõ'ª§O,@Æ×|ú3ÓsÕs®\u008b\u008b^tE\rµ\u0018£Ó¥\fÎz_fOä\f\u0096\u0084q\u0095\u0018´+\u008eõ\u0087Úã\u0011ùV=7\u009eÅÚ¾\u0017¢)dþÖù\u008aHD\u001fý¥>¸\u0011-ÄS\u008eºÝSËÚ´èn\u0005¸YÁ]ãÚ\u0097\u0013\u001bÚÔL¨¯\u0080ÞGBUn£\u0019h\u0086£\u007f®Ç\u0096§%Ñ\u0017\u0018\tJòÎg9\u0018÷Ì½\u0000\u001böZ\u008aµ\u0019± %zÉCûüÝr\u0089Ò ¥q±ºÙ{q\u0015ê]êîjW%£ß#£\u00adY Õ^)\u001f&Ç\u0083Ï\u007fZ\u0093\u000b=2\u0089:Y/V\u009f«\u000eÓ¢è:1a²6\u001aSH`ô\u0089Pä²âTTdäMñ!\b\f?tçX\u0085ÅðPIsiü¡©êºúv\u008aMO\u0085\u001fÍ[Ù\"*È®\bò\u0086,ë\u0087ÿØÝ\u0017·Åt8©%K\u0093ûHoÏ\u0093\u0004§\u0099`OP+©zíÄ\u008fn´Ið¨\u0006A\u0001³Ý¾x^óNú¦\r¹§NYJm\u0080Ê\u0082S¢\u0084x\u0083á\u001f\u001fôâ¸Q\u009cos=-\u0088°Ëjh\u0097â=\u0001%§Z~\u0000^ë\u001a¿\u0088 FZìsª\u001c\u0088\u009aµ\u0004!¾¦\u0097æ°\u0088\u009c`Ñ×4E\u008bP$£dz\b×\u0084í¹|V÷²\u0000Â!\u0090\u0015ñ\u0084ª\u008d\u0087\u0015¸ð\u0084ø¯\u001b\u0099³Ðßrq<\u0089ÒÅ\u0014\u0010%'H1i&[ù\u008dÂ\u0092ç@Ï\u0080Éfg\u000eÈ½3î\u00042à-\f_b®Ö²8}\u00962Û"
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
                     c = new String[15];
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var5 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var5 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = 2606146323404884410L;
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

                  var11 = "p&\u0006TÌxÊ\u0086\u001eAú`>ù\u0007æA6á\u008b\u000b\u0097e~±\u0082w{#\u0019ú·ù\nJÑ\u0014PÓ\u0088 ©!Þá\u008ch¦\u0018\tÃÏÕE\"pI\u001e±½jIs¨\u0098Á]ÛHÑ\u0088³N";
                  var13 = "p&\u0006TÌxÊ\u0086\u001eAú`>ù\u0007æA6á\u008b\u000b\u0097e~±\u0082w{#\u0019ú·ù\nJÑ\u0014PÓ\u0088 ©!Þá\u008ch¦\u0018\tÃÏÕE\"pI\u001e±½jIs¨\u0098Á]ÛHÑ\u0088³N"
                     .length();
                  var10 = '(';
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 14135;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_2C3908", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_2C3908" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 11;
               case 1 -> 54;
               case 2 -> 38;
               case 3 -> 58;
               case 4 -> 57;
               case 5 -> 23;
               case 6 -> 30;
               case 7 -> 27;
               case 8 -> 37;
               case 9 -> 49;
               case 10 -> 55;
               case 11 -> 47;
               case 12 -> 4;
               case 13 -> 18;
               case 14 -> 0;
               case 15 -> 3;
               case 16 -> 32;
               case 17 -> 25;
               case 18 -> 24;
               case 19 -> 17;
               case 20 -> 21;
               case 21 -> 43;
               case 22 -> 52;
               case 23 -> 44;
               case 24 -> 8;
               case 25 -> 13;
               case 26 -> 62;
               case 27 -> 31;
               case 28 -> 36;
               case 29 -> 5;
               case 30 -> 16;
               case 31 -> 40;
               case 32 -> 61;
               case 33 -> 50;
               case 34 -> 33;
               case 35 -> 60;
               case 36 -> 41;
               case 37 -> 10;
               case 38 -> 6;
               case 39 -> 34;
               case 40 -> 19;
               case 41 -> 22;
               case 42 -> 46;
               case 43 -> 53;
               case 44 -> 1;
               case 45 -> 7;
               case 46 -> 48;
               case 47 -> 9;
               case 48 -> 29;
               case 49 -> 26;
               case 50 -> 14;
               case 51 -> 20;
               case 52 -> 2;
               case 53 -> 59;
               case 54 -> 51;
               case 55 -> 12;
               case 56 -> 45;
               case 57 -> 39;
               case 58 -> 35;
               case 59 -> 42;
               case 60 -> 28;
               case 61 -> 63;
               case 62 -> 15;
               default -> 56;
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
      g[0] = "\b\t]*\t)\b\tJv\u0005&\u0012BJh\u00053\u00153\u001f<\\p";
      g[1] = "\u001eA|Y1K\u0015Nm\u0016PE\u001eEiL";
      g[2] = ":I\u001b+tr:I\fwx} \u0002\fixh's^7 ,";
      g[3] = "'3\u001fkFj'3\b7Je=x\b)Jp:\tYp\u001d2";
      g[4] = "iW#\u0001c}iW4]ors\u001c4Cogtme\u00189#";
      g[5] = int.class;
      i[5] = "java/lang/Integer";
      g[6] = "H\u001b>;`\u007fH\u001b)glpRP)yleU!y!<!";
      g[7] = "?<O\u0000ne?<X\\bj%wXBb\u007f\"\u0006\b\u001a28";
      g[8] = "W7?N}:W7(\u0012q5M|(\fq J\rzP!k\u000b";
      g[9] = "0\u001fc8s7;\u0010rw\u00194/\u001cy<";
      g[10] = double.class;
      i[10] = "java/lang/Double";
      g[11] = "\u0015OvV!\u0016\u0015Oa\n-\u0019\u000f\u0004a\u0014-\f\bu1I|";
      g[12] = " \u000b}\u0006-= \u000bjZ!2:@jD!'=1>\u001cv";
      g[13] = "FR$\u0016\u000e\u0007ZH&J\u0014\u0013JKm[\u0013\u0000L\u000e0]\b\u0006@N$\u0016/\u0017]T*V\u001b";
      g[14] = "X\\l\u0011ZnDFnM@zTE%\\DrR@\u007f\u0011AvGB%Ϸ";
      g[15] = "+P'\u0002CV7J%^YB'InO^Q!\f3IEW-L'\u0002sL+N%M_p!V4E_D";
      g[16] = "\u0004+\u001bI>\u0016\u0004+\f\u00152\u0019\u001e`\f\u000b2\f\u0019\u0011]PeH";
      g[17] = "\fV,sc\u000f\u0010L./y\u001b\u0000Oe>}\u0013\u0006J?sp\n\n\n.+t\u0014\u0017We3t\u000e\u0014K96??\u0015A%)A\u001b\u0000O.)";
      g[18] = "N\u001f@<L5N\u001fW`@:TTW~@/S%\u0006'\u0018j";
      g[19] = "C5'rbAC50.nNY~00n[^\u000feo7";
      g[20] = "r\u0004\u001aIYZn\u001e\u0018\u0015CN~\u001dS\u0004GFx\u0018\tIi";
      g[21] = "Z\u0000~C\ttZ\u0000i\u001f\u0005{@Ki\u0001\u0005nG:8YW";
      g[22] = float.class;
      i[22] = "java/lang/Float";
      g[23] = "4kZ+UR?dKd9Q1fI+\u0015";
      g[24] = boolean.class;
      i[24] = "java/lang/Boolean";
      g[25] = " OJ/[( O]sW':\u0004]mW2=u\u000f7\u0003v";
      g[26] = "\u0002\r/j/r\u001e\u0017-65f\u000e\u0014f'2u\bQ&+)n\u000b\u0016+%)n\u0002\u0011f\n2s\u0004\u0019!'<s\u0004\u0010&\u0010$w\b";
      g[27] = "\u001e\u0016(\u001c0@\u001e\u0016?@<O\u0004]?^<Z\u0003,m\u0002h\u0011C";
      g[28] = "\u0001C-b\u001b%\u001fK7-`\u0005\"f";
      g[29] = "}3O{ORa)M'UFq*\u00066QNw/\\{͆";
      g[30] = "Wgci\u00100\\hr&m(Oo{o";
      g[31] = "(9\u000fVb\u00074#\r\nx\u0013$ F\u001b|\u001b\"%\u001cVy\u001f7'FǨ";
      g[32] = "\u0000-\u0007D\u007fJu\r\fKn\u0005\b\u0015\u001fLgL`";
      g[33] = "\b*T1i\u0012\b*Cme\u001d\u0012aCse\b\u0015\u0010\u0016/6N";
      g[34] = "\u001aI`jWT\u0006Sb6M@\u0016P)'IH\u0010UsjDQ\u001c\u0015a!DU\u0000IbjHN\u0011Nk!\u000bl\u001a_r(@";
      g[35] = void.class;
      i[35] = "java/lang/Void";
      g[36] = "\u001a\\eDT\u0011\u0006Fg\u0018N\u0005\u0016E,\tI\u0016\u0010\u0000a\u0005K\t\u0014@fDe\u000b\u0018Cc\u0004B1\u0001Gn\u0019";
      g[37] = "\u000b=t\u0000\"Q\u0017'v\\8E\u0007$=M?V\u0001afZ9H\u0017aEK\"W\r }";
      g[38] = "L*\u001c{kWL*\u000b'gXVa\u000b9gMQ\u0010Y`7";
      g[39] = "@\u000fG\u0018Ec5/L\u0017T,T!G\u001cPv ";
      g[40] = "D\u000e^\u0016\u0013wX\u0014\\J\tcH\u0017\u0017[\rkN\u0012M\u0016\u0000rBR~T\u000e`J\u0010J";
      g[41] = "Mtec\u0012|Qng?\bhAm,.\f`Ghvc\u0001yK(d(\u0001}Wtgc\rfFsn(NDMbw!\u0005JCrg*\u000f{[";
      g[42] = "k\u0003t\u0005OOB:h\u001fM\u0013X.x\u001c\u0006\u0002_=~Y[\u0004D;r\u0019OOc*o\u0003A\u000fWt";
      g[43] = "W*Y.]\u001dI\"Ca>\tM";
      g[44] = "0x~\u007fb\u0007,b|#x\u0013<a72|\u001b:dm\u007fq\u00026$l%y\u001e,$N>b\u001e;_m8|\u0001";
      g[45] = "9zY2DD'rC}&X o";
      g[46] = "+\u0014L+\u0018.5\u001cVd\u007f/$\u0007[>Y)";
      g[47] = "\"Ww-t!)Xfb\u0017,<^";
      g[48] = "-\u000e\u0010\u0015\u000bixL\r@exqR\f~^)-\bt\u0015_v-^\u0006P\u0000tx7";
      g[49] = "d+s[gqw|iV\u000bu~|d]jxbYuE\u000be&}&[2u$p\u0018Tb&cgv\u00044{)\u001a";
      g[50] = "\n%\\c\u000e|_gA6`mVy@\b[<\n,8b\u001blMy[8\u0018`L\u001c";
      g[51] = "'L>\u0007,\u0011&[aFP_pGy\u001b\u0017O\u0019\u001ch\u001b\"SdSz\u001b9!'L>\u0007,\u0011&[aFP";
      g[52] = "\u0012SK\u001b-A\u001aD\u0014\u0005M\u001bF_N\u0001!)\u0014\u0018\u0017V|~F@SV(O\u0010BH\u0016M";
      g[53] = "#T\nj?u\"\u000eE?Z}\u007fCd;>o\u007f?Am=,}\u0006Qo0\u0012";
      g[54] = "_0 lf?\rg$f[ɉ6`d.74\u0006iz}c";
      g[55] = "LM9=,?_\u001a#0@*\\\u00195,-PJC5l/iZA8R;oVB=k+m[|";
      g[56] = "?LH\u0016yTm\u001bL\u001cDŇV\u001c\fT(_f\u0015\u0012\u0007|";
      g[57] = "\t?\u0011\"lc\t;\u0014\"Vt\u000e8rq=x\u000e8*s(|\t%K#2j\u001aD";
      g[58] = "g\u001bl@:8tLvMV<~GnUV0}\u0013`\u001eo+\"Fv/";
      g[59] = "Y7\u001eE?F\u00157I\u001b\u0001I\b3\u0017\u0019V\u001eWnLum@T2\u0018\u0012<N\n/";
      g[60] = ",5K\u000bJN~j\u000e\n3ϡAh\u0015\u0018\u0003\u0013p>\u0017\u0003Cv/a\b\u0015BJ+y\u0012\u000b3";
      g[61] = "\u0017>\f\u001db2\b7\u0018MXe\u001fa\u0011O1i&o\u0011_5\u000f\u0018oMX%aH9\u0010\u0012X";
      g[62] = "\f\u001d-K7y\u0016A'\u0012V#\u000e\u0011'B*%\b|\"@=%\tGlM9:r";
      g[63] = "}\u0015\u001df|>+\u0017\u0006&\u0019aq\u001b\u0004:N6+KYV&c}\u0004\u0012+iq}\u001f";
      g[64] = "*SDd\u007fo9\u0004^i\u0013z:\u001aKbxmW\u0019\u0010l-on\t\u0012a\u0013{h\u0005\u0011d*kj\b/p,gi\r\u0016`.jW";
      g[65] = "J<`R68\u0018kdX\u000bĆ#l$\u0010g3\u0013e:C3";
      g[66] = "`\u00137NS\u00138U.R4\u0002=@-LcU`\u0012x\u001a4Q=\u0016/@\r\t7M6";
      g[67] = "[`\u0012\u007fo6SwMa\u000fl\u000fl\u0017ec^X+L;0\t]|\u001ap}t\u0012n\u001ak\u000f";
      g[68] = "B\u0006.L\u0006v\u0018\u0005\"Mc~\u0018\u0018<gX,CMD]\u0000hO\u0018u\u000b\u0002s\u000f}";
      g[69] = "\u0018J|\u0014k}J\u001dx\u001eVӋq\u001a8V:vA\u0013&\u0005n";
      g[70] = "AqO\u000f\u0015\u0015\u0019;O\u0006/\u001aJ=^\u000bC(\u0019\u007f\u0004\\\u0010\u007fF9[\u001e\u0015\u001eW(^V/";
      g[71] = "\u0007h[\u0015\b\u0010Vf\u0005\bc\u0012\u0006s\u0006\u001e\u000f [3XHcKQj]\u0010\u0011\u000e\u000eh\byZ\u0007\u000er\u0006FR\u0010Qlf";
      g[72] = "m\u001boY\u000bg;\u0019t\u0019n8a\u0015v\u00059o;E(iQ:m\n`\u0014\u001e(m\u0011";
      g[73] = "d\u001dZ8^y<[C$9h9N@:n?d\u0012\u0014o9;9\u0018B6\u0000c3C[";
      g[74] = "Rj\u0011\u0010 \u0011Mc\u0005@\u001aRT6\u0015B]B=2\u0001\u0017`QSbWJ*,Rj\u0011\u0010 \u0011Mc\u0005@\u001a";
      g[75] = "\u0006r\u0012Jxn\u000fwBUIi\f,E}.n\u0000$HP n\u0000-O;(#\u001apJ\u0005xn\u00016)X8}\u001aqWU+n\u0002JN\\puPsU\u0003%ca";
      g[76] = "k\u0006>f\u0013\u0015h\u000e8ac\u0001\u0013\u000b,d\u0018\u0016m\u0006?w\u0000-p\u00192pXS}\n!hc";
      g[77] = "!\u0005aXc[gR3G\nKX\\zHq\\&Qi[ig;Nd\\1\u00196]wD\n";
      g[78] = "-\t\u000ejbP\u007f^\n`_ΑDYJ(3[tPT{g";
      g[79] = "{t\u0014>\u000f%?+Npbg}j\f\u0001]pib\u0002|\u0012biyp>\u000eqvb\rq\u001cqm\u0010";
      g[80] = " >\"\tDp()}\u0017$*t2'\u0013H\u0018$q\u007fK$\"z3w\u0011\u0015tx(7t\u001b#t<5\tT1t'G";
      g[81] = "\u0010h\u0000;YsB?\u00041d{y(R/\u0019h\tnV~\u0007\u0012\u0000<Q<\u001ebF8\u0000\"d";
      g[82] = "'\u001dL*\u001f\u0004*\u000e_2$\u0014#\u0016F8Xz'\u001dL*\u001f\u0004*\u000e_2$\u0000%\u0017^6B\u0014>\\XQG\u000b+\u0017\u0018/J\u00188\u000f#";
      g[83] = "km`]6)fi2]\u000e>lw=Xb\f82m\u000e2[8g,R75n37?";
      g[84] = "\u007f\u0005\u0010=%\u0001w\u0012O#E[+\t\u0015')i|NNz|>y\u0019\u001827C6\u000b\u0018)E";
      g[85] = "zEcc%x~B uJ,-\u0006\u0000y0\"&\u0015[f;,;A%k(?#z";
      g[86] = "I=_{\u000f\u0002\u001fiD\u0016]\u000b\u0015)y-\n]p*\u0011q\b\u0003I:\u0013|6";
      g[87] = ".]\u0000Q\u0010u&J_Op/zQ\u0005K\u001c\u001d*\u0011Z\u0013pp(\u0015\u0003CKt/V\u0015,";
      g[88] = "T7jgt/\fqs{\u0013>\tdpeDiT6+2\u0013m\t2ri*5\u0003ik";
      g[89] = "Qk+E\u000bjB<1HgjA&@QXb\u00125yAZo,!\u007fMYj\u00151}@g";
      g[90] = "D\rUh\rrS\u0019[j`tT\u0014yg\u001czE\tYz`eX\u0018T`[\u007f\u0004\u0012\r\u0001";
      g[91] = "[3=xH(\u00173j&v'\n74$!pT`lHF5\u0019%!w\t\"\u0012 ";
      g[92] = "XRiX~7UV;XF _H4]*\u0012\u000b\rd\nwE\rX9H48BJ9SF";
      g[93] = "d4\u0002`\r#*9\u0006\u007fv~v/\u0015\u0007\r'|a\u0006>\u001d%q_";
      g[94] = "&\u00069]7!+\u0002k]\u000f6!\u001cdXc\u0004uY4\u000e7Ss\fiM}.<\u001eiV\u000f";
      g[95] = "b9\\^\u0002\u001c0nXT?Ȋ\u000bi\u0018\u001cS\u0017;`\u0006O\u0007";
      g[96] = "Tg,.1\t]b|1\u0000\u000f^0v$|\u0018I\u0004z#|\u0014U0l_|\u000fK/'3r\u000eT6\u00178gLTn.#8\u0019B_";
      g[97] = "3t,,l\ra#(&QЂZ0\"=>\u00005#u'3";
      g[98] = "+M_\u0006;q6\nNVZ$&NA\u000f6\u0016v\u000e\u001eWZ{t\nG\u0007a\u007fsIQh";
      g[99] = "\u0004\u001bN|6OJ\u0016JcM\u0014\u0012\u000bcv=\b{\u0010L#7\t\u0015@\u001a~}t";
      g[100] = "PO'fbO\u0000\u0002< \u00010w0\u001b\\`@JD?b0\rQ\u0002";
      g[101] = "=zD:OBkx_z*\u001d1t]f}Jk$\u0001\n\u0015\u001f=kKwZ\r=p";
      g[102] = "y4Q\u001f$\th%TW\u001e\ru0T\nr?&r\u000eS%hz(\u000f\u0017o\r|%Q\r\u001e";
      g[103] = "U`SyY\u0019TePp&Ԁ6m\u001bu]BH`\bfEyU\u007f\u0005a\u001d\u0007Xl\u0016y&";
      g[104] = "]^\u001c\"nCZ\u001aN;\u0002ʘ8\u0007Egk\u0018_\r\u0018!< ";
      g[105] = "<*\f)n\u0013/}\u0016$\u0002\u0004<gg==\u001b\u007ft^-?\u0016A`X!<\u0013xpZ,\u0002\u0007~|Y);\u0017|qg";
      g[106] = "hY^P\u0005$`N\u0001Ne~<U[J\tLk\u0012\u0000\u0014U\u001bnEV_\u0017f!WVDe";
      g[107] = "(<\tlbA9,\u0006l\u0006f\u0014\u001f.\u0019\u0006B*&S1~S:)S";
      g[108] = "2P[\f\u0019\u000b}GP\thQoPI\u0014\u0004c?\u0013\u0012Bh\rrIT\u0013W\u0005e\u0016Js\u0006P|\\XO\u0002HfB)";
      g[109] = ";qf[;'6u4[\u00030<k;^o\u0002h.k\b8Un{6Kq(!i6P\u0003";
      g[110] = "e\u0016rV\u001b\u0002c\u001b,Lj\u001b`)5V\u000b\u0001hr*]\u0005\u001c<\f'N\u0016\u0004\u0007";
      g[111] = "I\u000fA]R\u0010\n\u0000IJ1\u0010X~\u001a[\\E\r\u001fV[\u000b\u001b";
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
               var12 = D(79592259066815L, 0L);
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
               var23 = D(79592259066815L, 0L);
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
               var23 = D(79592259066815L, 0L);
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
         if (var8 != 225 && var8 != 249 && var8 != 253 && var8 != 239) {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == '$') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 208) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 225) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 249) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 253) {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_2C3908" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
