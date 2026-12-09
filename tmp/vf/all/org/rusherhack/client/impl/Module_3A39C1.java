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
import net.minecraft.class_1792;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.events.player.EventInteract;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Module_3A39C1 extends ToggleableModule {
   private final BooleanSetting Ɉ;
   private final BooleanSetting Ձ;
   private boolean ƶ;
   private final BooleanSetting ȭ;
   public static Module_3A39C1 Î;
   public class_1792 ϣ;
   private static final long a = C_D10D50.a(5365262674125836522L, -3476387193461542412L, MethodHandles.lookup().lookupClass()).a(92001038780531L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[90];
   private static final String[] g = new String[90];

   public Module_3A39C1() {
      long var1 = a ^ 71506730747385L;
      short var10006 = 21782;
      long var10007 = 6320934729100794158L ^ var1;
      short var13 = 32632;
      long var10008 = 1884186116857869127L ^ var1;
      var10008 = 3953110328815087072L;
      super("ForcePlace", "Places a block on blocks where you normally would open a gui by sneaking", ModuleCategory.WORLD);
      short var19 = 5332;
      long var10009 = 4854826596297267434L ^ var1;
      var10009 = 3946543486715783552L;
      short var27 = 5331;
      long var10010 = 6320320626417064169L ^ var1;
      var10010 = 3946543486715783552L;
      int var33 = 4 ^ 5;
      int var10012 = 4 ^ 5;
      long var10011 = 3952748314851289847L;
      this.ȭ = new BooleanSetting("Blocks", "Place blocks on containers", Boolean.valueOf((boolean)var33));
      short var14 = 21794;
      var10008 = 2854037883093752094L ^ var1;
      var10008 = 3946543486715783552L;
      short var22 = 2600;
      var10009 = 9179250136232216085L ^ var1;
      var10009 = 3946543486715783552L;
      int var30 = 3 & 4;
      boolean var36 = true;
      var10010 = 3952748314851289847L;
      this.Ձ = new BooleanSetting("Entities", "Open entity containers", Boolean.valueOf((boolean)var30));
      var10006 = 22631;
      var10007 = 4543250550999880798L ^ var1;
      var10007 = 3946543486715783552L;
      short var17 = 7867;
      var10008 = 5033354948708749952L ^ var1;
      var10008 = 3946543486715783552L;
      int var25 = 2 & 5;
      boolean var35 = true;
      var10009 = 3952748314851289847L;
      this.Ɉ = new BooleanSetting("Fireworks", "Spawn fireworks on containers", Boolean.valueOf((boolean)var25));
      long var10003 = 3952002861190597467L;
      Î = this;
      boolean var3 = true;
      Setting[] var10001 = new Setting[3];
      boolean var4 = true;
      int var5 = 3 >> 2;
      int var10005 = 1;
      long var7 = 3953269320656667509L;
      var10001[var5] = this.ȭ;
      int var6 = 4 ^ 5;
      var10005 = 4 ^ 5;
      long var9 = 3946737895426739729L;
      var10001[var6] = this.Ձ;
      boolean var10 = true;
      long var11 = 3951971185065708543L;
      var10001[2] = this.Ɉ;
      d<"À">(this, var10001, 3947183780169297503L, var1);
   }

   @Subscribe
   public void ǉ(EventInteract param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_3A39C1.a J
      // 03: ldc2_w 41800757436758
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 5942188330562668654
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_69A968.ʰ ()[Ljava/lang/String;
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 1
      // 18: ldc2_w 5938777002671516350
      // 1b: lload 2
      // 1c: pop2
      // 1d: pop2
      // 1e: getfield org/rusherhack/client/impl/Module_3A39C1.Ձ Lorg/rusherhack/core/setting/BooleanSetting;
      // 21: ldc2_w 5938660855056648516
      // 24: lload 2
      // 25: pop2
      // 26: pop2
      // 27: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2a: checkcast java/lang/Boolean
      // 2d: ldc2_w 5938525436501083124
      // 30: lload 2
      // 31: pop2
      // 32: pop2
      // 33: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 36: ifeq 74
      // 39: aload 0
      // 3a: aload 4
      // 3c: ifnull 83
      // 3f: goto 4f
      // 42: ldc2_w 5940817576604323582
      // 45: lload 2
      // 46: pop2
      // 47: pop2
      // 48: checkcast net/minecraft/class_151
      // 4b: invokestatic org/rusherhack/client/impl/Module_3A39C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4e: athrow
      // 4f: ldc2_w 5941467864951588839
      // 52: lload 2
      // 53: pop2
      // 54: pop2
      // 55: invokevirtual org/rusherhack/client/api/events/player/EventInteract.getAction ()Lorg/rusherhack/client/api/events/player/EventInteract$Action;
      // 58: ldc2_w 5941978710919021806
      // 5b: lload 2
      // 5c: pop2
      // 5d: pop2
      // 5e: getstatic org/rusherhack/client/api/events/player/EventInteract$Action.ATTACK Lorg/rusherhack/client/api/events/player/EventInteract$Action;
      // 61: if_acmpne 82
      // 64: goto 74
      // 67: ldc2_w 5940817576604323582
      // 6a: lload 2
      // 6b: pop2
      // 6c: pop2
      // 6d: checkcast net/minecraft/class_151
      // 70: invokestatic org/rusherhack/client/impl/Module_3A39C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 73: athrow
      // 74: return
      // 75: ldc2_w 5940817576604323582
      // 78: lload 2
      // 79: pop2
      // 7a: pop2
      // 7b: checkcast net/minecraft/class_151
      // 7e: invokestatic org/rusherhack/client/impl/Module_3A39C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 81: athrow
      // 82: aload 0
      // 83: bipush 4
      // 84: bipush 5
      // 85: ixor
      // 86: dup
      // 87: dup
      // 88: pop2
      // 89: ldc2_w 5940531636290128606
      // 8c: lload 2
      // 8d: pop2
      // 8e: pop2
      // 8f: invokevirtual org/rusherhack/client/api/events/player/EventInteract.setUsingSecondaryAction (Z)V
      // 92: return
   }

   public boolean ǵ(class_1792 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_3A39C1.a J
      // 003: ldc2_w 92264884549294
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 400417000138973078
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_69A968.ʰ ()[Ljava/lang/String;
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 1
      // 018: ldc2_w 400585313384790184
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/client/impl/Module_3A39C1.Ɉ Lorg/rusherhack/core/setting/BooleanSetting;
      // 021: ldc2_w 401428926050344636
      // 024: lload 2
      // 025: pop2
      // 026: pop2
      // 027: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 02a: checkcast java/lang/Boolean
      // 02d: ldc2_w 401265144331736076
      // 030: lload 2
      // 031: pop2
      // 032: pop2
      // 033: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 036: aload 4
      // 038: ifnull 0ad
      // 03b: ifeq 08e
      // 03e: goto 04e
      // 041: ldc2_w 399259001671555334
      // 044: lload 2
      // 045: pop2
      // 046: pop2
      // 047: checkcast net/minecraft/class_151
      // 04a: invokestatic org/rusherhack/client/impl/Module_3A39C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 04d: athrow
      // 04e: aload 0
      // 04f: instanceof net/minecraft/class_1781
      // 052: aload 4
      // 054: ifnull 0ad
      // 057: goto 067
      // 05a: ldc2_w 399259001671555334
      // 05d: lload 2
      // 05e: pop2
      // 05f: pop2
      // 060: checkcast net/minecraft/class_151
      // 063: invokestatic org/rusherhack/client/impl/Module_3A39C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 066: athrow
      // 067: ifeq 08e
      // 06a: goto 07a
      // 06d: ldc2_w 399259001671555334
      // 070: lload 2
      // 071: pop2
      // 072: pop2
      // 073: checkcast net/minecraft/class_151
      // 076: invokestatic org/rusherhack/client/impl/Module_3A39C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 079: athrow
      // 07a: bipush 3
      // 07b: bipush 5
      // 07c: iand
      // 07d: dup
      // 07e: dup
      // 07f: pop2
      // 080: ireturn
      // 081: ldc2_w 399259001671555334
      // 084: lload 2
      // 085: pop2
      // 086: pop2
      // 087: checkcast net/minecraft/class_151
      // 08a: invokestatic org/rusherhack/client/impl/Module_3A39C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 08d: athrow
      // 08e: aload 1
      // 08f: ldc2_w 399632218186772514
      // 092: lload 2
      // 093: pop2
      // 094: pop2
      // 095: getfield org/rusherhack/client/impl/Module_3A39C1.ȭ Lorg/rusherhack/core/setting/BooleanSetting;
      // 098: ldc2_w 401428926050344636
      // 09b: lload 2
      // 09c: pop2
      // 09d: pop2
      // 09e: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0a1: checkcast java/lang/Boolean
      // 0a4: ldc2_w 401265144331736076
      // 0a7: lload 2
      // 0a8: pop2
      // 0a9: pop2
      // 0aa: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0ad: aload 4
      // 0af: ifnull 1f2
      // 0b2: ifeq 1ee
      // 0b5: goto 0c5
      // 0b8: ldc2_w 399259001671555334
      // 0bb: lload 2
      // 0bc: pop2
      // 0bd: pop2
      // 0be: checkcast net/minecraft/class_151
      // 0c1: invokestatic org/rusherhack/client/impl/Module_3A39C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c4: athrow
      // 0c5: aload 0
      // 0c6: instanceof net/minecraft/class_1747
      // 0c9: aload 4
      // 0cb: ifnull 109
      // 0ce: goto 0de
      // 0d1: ldc2_w 399259001671555334
      // 0d4: lload 2
      // 0d5: pop2
      // 0d6: pop2
      // 0d7: checkcast net/minecraft/class_151
      // 0da: invokestatic org/rusherhack/client/impl/Module_3A39C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0dd: athrow
      // 0de: ifeq 105
      // 0e1: goto 0f1
      // 0e4: ldc2_w 399259001671555334
      // 0e7: lload 2
      // 0e8: pop2
      // 0e9: pop2
      // 0ea: checkcast net/minecraft/class_151
      // 0ed: invokestatic org/rusherhack/client/impl/Module_3A39C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0f0: athrow
      // 0f1: bipush 2
      // 0f2: bipush 3
      // 0f3: ixor
      // 0f4: dup
      // 0f5: dup
      // 0f6: pop2
      // 0f7: ireturn
      // 0f8: ldc2_w 399259001671555334
      // 0fb: lload 2
      // 0fc: pop2
      // 0fd: pop2
      // 0fe: checkcast net/minecraft/class_151
      // 101: invokestatic org/rusherhack/client/impl/Module_3A39C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 104: athrow
      // 105: aload 0
      // 106: instanceof net/minecraft/class_1795
      // 109: aload 4
      // 10b: ifnull 139
      // 10e: ifeq 135
      // 111: goto 121
      // 114: ldc2_w 399259001671555334
      // 117: lload 2
      // 118: pop2
      // 119: pop2
      // 11a: checkcast net/minecraft/class_151
      // 11d: invokestatic org/rusherhack/client/impl/Module_3A39C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 120: athrow
      // 121: bipush 3
      // 122: bipush 5
      // 123: iand
      // 124: dup
      // 125: dup
      // 126: pop2
      // 127: ireturn
      // 128: ldc2_w 399259001671555334
      // 12b: lload 2
      // 12c: pop2
      // 12d: pop2
      // 12e: checkcast net/minecraft/class_151
      // 131: invokestatic org/rusherhack/client/impl/Module_3A39C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 134: athrow
      // 135: aload 0
      // 136: instanceof net/minecraft/class_1755
      // 139: aload 4
      // 13b: ifnull 1f2
      // 13e: ifeq 1ee
      // 141: goto 151
      // 144: ldc2_w 399259001671555334
      // 147: lload 2
      // 148: pop2
      // 149: pop2
      // 14a: checkcast net/minecraft/class_151
      // 14d: invokestatic org/rusherhack/client/impl/Module_3A39C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 150: athrow
      // 151: aload 0
      // 152: checkcast net/minecraft/class_1755
      // 155: astore 0
      // 156: ldc2_w 399336032517823409
      // 159: lload 2
      // 15a: pop2
      // 15b: pop2
      // 15c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 15f: ldc2_w 401219133379609795
      // 162: lload 2
      // 163: invokedynamic æ (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/Module_3A39C1.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 168: ldc2_w 399336032517823409
      // 16b: lload 2
      // 16c: pop2
      // 16d: pop2
      // 16e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 171: ldc2_w 401807298157084765
      // 174: lload 2
      // 175: invokedynamic æ (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_3A39C1.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17a: aload 0
      // 17b: checkcast org/rusherhack/client/api/accessors/world/IMixinBucketItem
      // 17e: ldc2_w 402137234426708186
      // 181: lload 2
      // 182: pop2
      // 183: pop2
      // 184: invokeinterface org/rusherhack/client/api/accessors/world/IMixinBucketItem.getContent ()Lnet/minecraft/class_3611; 1
      // 189: ldc2_w 400724339444699238
      // 18c: lload 2
      // 18d: invokedynamic ô (JJ)Lnet/minecraft/class_3611; bsm=org/rusherhack/client/impl/Module_3A39C1.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 192: if_acmpne 1ae
      // 195: ldc2_w 401495964328396689
      // 198: lload 2
      // 199: pop2
      // 19a: pop2
      // 19b: getstatic net/minecraft/class_3959$class_242.field_1345 Lnet/minecraft/class_3959$class_242;
      // 19e: goto 1b7
      // 1a1: ldc2_w 399259001671555334
      // 1a4: lload 2
      // 1a5: pop2
      // 1a6: pop2
      // 1a7: checkcast net/minecraft/class_151
      // 1aa: invokestatic org/rusherhack/client/impl/Module_3A39C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1ad: athrow
      // 1ae: ldc2_w 402167920373362830
      // 1b1: lload 2
      // 1b2: pop2
      // 1b3: pop2
      // 1b4: getstatic net/minecraft/class_3959$class_242.field_1348 Lnet/minecraft/class_3959$class_242;
      // 1b7: ldc2_w 399167404912226255
      // 1ba: lload 2
      // 1bb: invokedynamic g (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_3965; bsm=org/rusherhack/client/impl/Module_3A39C1.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c0: ldc2_w 401802743317704759
      // 1c3: lload 2
      // 1c4: pop2
      // 1c5: pop2
      // 1c6: invokevirtual net/minecraft/class_3965.method_17783 ()Lnet/minecraft/class_239$class_240;
      // 1c9: ldc2_w 400954896417405083
      // 1cc: lload 2
      // 1cd: pop2
      // 1ce: pop2
      // 1cf: getstatic net/minecraft/class_239$class_240.field_1333 Lnet/minecraft/class_239$class_240;
      // 1d2: if_acmpeq 1e9
      // 1d5: bipush 2
      // 1d6: bipush 3
      // 1d7: ixor
      // 1d8: dup
      // 1d9: dup
      // 1da: pop2
      // 1db: ireturn
      // 1dc: ldc2_w 399259001671555334
      // 1df: lload 2
      // 1e0: pop2
      // 1e1: pop2
      // 1e2: checkcast net/minecraft/class_151
      // 1e5: invokestatic org/rusherhack/client/impl/Module_3A39C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1e8: athrow
      // 1e9: bipush 0
      // 1ea: bipush 1
      // 1eb: dup
      // 1ec: pop2
      // 1ed: ireturn
      // 1ee: bipush 0
      // 1ef: bipush 1
      // 1f0: dup
      // 1f1: pop2
      // 1f2: ireturn
   }

   @Subscribe(
      stage = Stage.ALL
   )
   private void Ī(EventPacket$Send param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_3A39C1.a J
      // 003: ldc2_w 42694877685963
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -7211419563389353485
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_69A968.ʰ ()[Ljava/lang/String;
      // 011: astore 4
      // 013: aload 0
      // 014: astore 6
      // 016: aload 1
      // 017: ldc2_w -7209012082157568360
      // 01a: lload 2
      // 01b: pop2
      // 01c: pop2
      // 01d: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 020: dup
      // 021: astore 0
      // 022: aload 4
      // 024: ifnull 04e
      // 027: instanceof net/minecraft/class_2885
      // 02a: ifeq 058
      // 02d: goto 03d
      // 030: ldc2_w -7210537001350789277
      // 033: lload 2
      // 034: pop2
      // 035: pop2
      // 036: checkcast net/minecraft/class_151
      // 039: invokestatic org/rusherhack/client/impl/Module_3A39C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 03c: athrow
      // 03d: aload 0
      // 03e: goto 04e
      // 041: ldc2_w -7210537001350789277
      // 044: lload 2
      // 045: pop2
      // 046: pop2
      // 047: checkcast net/minecraft/class_151
      // 04a: invokestatic org/rusherhack/client/impl/Module_3A39C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 04d: athrow
      // 04e: checkcast net/minecraft/class_2885
      // 051: astore 5
      // 053: aload 6
      // 055: goto 059
      // 058: return
      // 059: ldc2_w -7208987689916218603
      // 05c: lload 2
      // 05d: pop2
      // 05e: pop2
      // 05f: getfield org/rusherhack/client/impl/Module_3A39C1.ϣ Lnet/minecraft/class_1792;
      // 062: ifnonnull 0b2
      // 065: aload 6
      // 067: ldc2_w -7210316605575494188
      // 06a: lload 2
      // 06b: pop2
      // 06c: pop2
      // 06d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 070: ldc2_w -7208305162434142664
      // 073: lload 2
      // 074: pop2
      // 075: pop2
      // 076: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 079: aload 5
      // 07b: ldc2_w -7212252784305192802
      // 07e: lload 2
      // 07f: pop2
      // 080: pop2
      // 081: invokevirtual net/minecraft/class_2885.method_12546 ()Lnet/minecraft/class_1268;
      // 084: ldc2_w -7208493581272227001
      // 087: lload 2
      // 088: pop2
      // 089: pop2
      // 08a: checkcast net/minecraft/class_1268
      // 08d: invokevirtual net/minecraft/class_1309.method_5998 (Lnet/minecraft/class_1268;)Lnet/minecraft/class_1799;
      // 090: ldc2_w -7211771421584534643
      // 093: lload 2
      // 094: pop2
      // 095: pop2
      // 096: invokevirtual net/minecraft/class_1799.method_7909 ()Lnet/minecraft/class_1792;
      // 099: ldc2_w -7208987689916218603
      // 09c: lload 2
      // 09d: pop2
      // 09e: pop2
      // 09f: putfield org/rusherhack/client/impl/Module_3A39C1.ϣ Lnet/minecraft/class_1792;
      // 0a2: goto 0b2
      // 0a5: ldc2_w -7210537001350789277
      // 0a8: lload 2
      // 0a9: pop2
      // 0aa: pop2
      // 0ab: checkcast net/minecraft/class_151
      // 0ae: invokestatic org/rusherhack/client/impl/Module_3A39C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b1: athrow
      // 0b2: aload 6
      // 0b4: dup
      // 0b5: ldc2_w -7208987689916218603
      // 0b8: lload 2
      // 0b9: pop2
      // 0ba: pop2
      // 0bb: getfield org/rusherhack/client/impl/Module_3A39C1.ϣ Lnet/minecraft/class_1792;
      // 0be: ldc2_w -7211516122080503125
      // 0c1: lload 2
      // 0c2: pop2
      // 0c3: pop2
      // 0c4: checkcast net/minecraft/class_1792
      // 0c7: invokevirtual org/rusherhack/client/impl/Module_3A39C1.ǵ (Lnet/minecraft/class_1792;)Z
      // 0ca: aload 4
      // 0cc: ifnull 119
      // 0cf: ifne 0fc
      // 0d2: goto 0e2
      // 0d5: ldc2_w -7210537001350789277
      // 0d8: lload 2
      // 0d9: pop2
      // 0da: pop2
      // 0db: checkcast net/minecraft/class_151
      // 0de: invokestatic org/rusherhack/client/impl/Module_3A39C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e1: athrow
      // 0e2: aload 6
      // 0e4: aconst_null
      // 0e5: ldc2_w -7208987689916218603
      // 0e8: lload 2
      // 0e9: pop2
      // 0ea: pop2
      // 0eb: putfield org/rusherhack/client/impl/Module_3A39C1.ϣ Lnet/minecraft/class_1792;
      // 0ee: return
      // 0ef: ldc2_w -7210537001350789277
      // 0f2: lload 2
      // 0f3: pop2
      // 0f4: pop2
      // 0f5: checkcast net/minecraft/class_151
      // 0f8: invokestatic org/rusherhack/client/impl/Module_3A39C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0fb: athrow
      // 0fc: ldc2_w -7208613069089010349
      // 0ff: lload 2
      // 100: pop2
      // 101: pop2
      // 102: getstatic org/rusherhack/client/impl/C_DE2272.Ǚ [I
      // 105: aload 1
      // 106: ldc2_w -7212413888212351394
      // 109: lload 2
      // 10a: pop2
      // 10b: pop2
      // 10c: invokevirtual org/rusherhack/core/event/type/Event.getStage ()Lorg/rusherhack/core/event/stage/Stage;
      // 10f: ldc2_w -7211965960495113611
      // 112: lload 2
      // 113: pop2
      // 114: pop2
      // 115: invokevirtual java/lang/Enum.ordinal ()I
      // 118: iaload
      // 119: lookupswitch 446 2 1 27 2 217
      // 134: ldc2_w -7210356690191835379
      // 137: lload 2
      // 138: pop2
      // 139: pop2
      // 13a: invokestatic org/rusherhack/client/api/RusherHackAPI.getServerState ()Lorg/rusherhack/client/api/system/IServerState;
      // 13d: bipush 0
      // 13e: ifne 1ef
      // 141: ldc2_w -7208130629614138952
      // 144: lload 2
      // 145: pop2
      // 146: pop2
      // 147: invokeinterface org/rusherhack/client/api/system/IServerState.isPlayerSneaking ()Z 1
      // 14c: ifne 2d7
      // 14f: goto 15f
      // 152: ldc2_w -7210537001350789277
      // 155: lload 2
      // 156: pop2
      // 157: pop2
      // 158: checkcast net/minecraft/class_151
      // 15b: invokestatic org/rusherhack/client/impl/Module_3A39C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 15e: athrow
      // 15f: ldc2_w -7210316605575494188
      // 162: lload 2
      // 163: pop2
      // 164: pop2
      // 165: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 168: ldc2_w -7208305162434142664
      // 16b: lload 2
      // 16c: pop2
      // 16d: pop2
      // 16e: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 171: ldc2_w -7210697116643608660
      // 174: lload 2
      // 175: pop2
      // 176: pop2
      // 177: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 17a: new net/minecraft/class_2851
      // 17d: dup
      // 17e: new org/rusherhack/client/api/utils/InputBuilder
      // 181: dup
      // 182: ldc2_w -7210316605575494188
      // 185: lload 2
      // 186: pop2
      // 187: pop2
      // 188: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 18b: ldc2_w -7208305162434142664
      // 18e: lload 2
      // 18f: pop2
      // 190: pop2
      // 191: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 194: ldc2_w -7212076215791246379
      // 197: lload 2
      // 198: pop2
      // 199: pop2
      // 19a: getfield net/minecraft/class_746.field_3913 Lnet/minecraft/class_744;
      // 19d: ldc2_w -7212507179524474056
      // 1a0: lload 2
      // 1a1: pop2
      // 1a2: pop2
      // 1a3: getfield net/minecraft/class_744.field_54155 Lnet/minecraft/class_10185;
      // 1a6: invokespecial org/rusherhack/client/api/utils/InputBuilder.<init> (Lnet/minecraft/class_10185;)V
      // 1a9: bipush 4
      // 1aa: bipush 5
      // 1ab: ixor
      // 1ac: dup
      // 1ad: dup
      // 1ae: pop2
      // 1af: ldc2_w -7211271873972071009
      // 1b2: lload 2
      // 1b3: pop2
      // 1b4: pop2
      // 1b5: invokevirtual org/rusherhack/client/api/utils/InputBuilder.shift (Z)Lorg/rusherhack/client/api/utils/InputBuilder;
      // 1b8: ldc2_w -7210562773239532445
      // 1bb: lload 2
      // 1bc: pop2
      // 1bd: pop2
      // 1be: invokevirtual org/rusherhack/client/api/utils/InputBuilder.build ()Lnet/minecraft/class_10185;
      // 1c1: invokespecial net/minecraft/class_2851.<init> (Lnet/minecraft/class_10185;)V
      // 1c4: ldc2_w -7211591838636218702
      // 1c7: lload 2
      // 1c8: pop2
      // 1c9: pop2
      // 1ca: checkcast net/minecraft/class_2596
      // 1cd: invokevirtual net/minecraft/class_8673.method_52787 (Lnet/minecraft/class_2596;)V
      // 1d0: aload 6
      // 1d2: bipush 3
      // 1d3: bipush 5
      // 1d4: iand
      // 1d5: dup
      // 1d6: dup
      // 1d7: pop2
      // 1d8: ldc2_w -7212209274052307535
      // 1db: lload 2
      // 1dc: pop2
      // 1dd: pop2
      // 1de: putfield org/rusherhack/client/impl/Module_3A39C1.ƶ Z
      // 1e1: return
      // 1e2: ldc2_w -7210537001350789277
      // 1e5: lload 2
      // 1e6: pop2
      // 1e7: pop2
      // 1e8: checkcast net/minecraft/class_151
      // 1eb: invokestatic org/rusherhack/client/impl/Module_3A39C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1ee: athrow
      // 1ef: goto 13d
      // 1f2: ldc2_w -7210316605575494188
      // 1f5: lload 2
      // 1f6: pop2
      // 1f7: pop2
      // 1f8: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1fb: ldc2_w -7208305162434142664
      // 1fe: lload 2
      // 1ff: pop2
      // 200: pop2
      // 201: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 204: ldc2_w -7208654857371930827
      // 207: lload 2
      // 208: pop2
      // 209: pop2
      // 20a: invokevirtual net/minecraft/class_746.method_5715 ()Z
      // 20d: aload 4
      // 20f: ifnull 255
      // 212: ifne 2cb
      // 215: goto 225
      // 218: ldc2_w -7210537001350789277
      // 21b: lload 2
      // 21c: pop2
      // 21d: pop2
      // 21e: checkcast net/minecraft/class_151
      // 221: invokestatic org/rusherhack/client/impl/Module_3A39C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 224: athrow
      // 225: aload 6
      // 227: aload 4
      // 229: ifnull 2cd
      // 22c: goto 23c
      // 22f: ldc2_w -7210537001350789277
      // 232: lload 2
      // 233: pop2
      // 234: pop2
      // 235: checkcast net/minecraft/class_151
      // 238: invokestatic org/rusherhack/client/impl/Module_3A39C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 23b: athrow
      // 23c: ldc2_w -7212209274052307535
      // 23f: lload 2
      // 240: pop2
      // 241: pop2
      // 242: getfield org/rusherhack/client/impl/Module_3A39C1.ƶ Z
      // 245: goto 255
      // 248: ldc2_w -7210537001350789277
      // 24b: lload 2
      // 24c: pop2
      // 24d: pop2
      // 24e: checkcast net/minecraft/class_151
      // 251: invokestatic org/rusherhack/client/impl/Module_3A39C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 254: athrow
      // 255: ifeq 2cb
      // 258: ldc2_w -7210316605575494188
      // 25b: lload 2
      // 25c: pop2
      // 25d: pop2
      // 25e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 261: ldc2_w -7208305162434142664
      // 264: lload 2
      // 265: pop2
      // 266: pop2
      // 267: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 26a: ldc2_w -7210697116643608660
      // 26d: lload 2
      // 26e: pop2
      // 26f: pop2
      // 270: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 273: new net/minecraft/class_2851
      // 276: dup
      // 277: ldc2_w -7210316605575494188
      // 27a: lload 2
      // 27b: pop2
      // 27c: pop2
      // 27d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 280: ldc2_w -7208305162434142664
      // 283: lload 2
      // 284: pop2
      // 285: pop2
      // 286: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 289: ldc2_w -7212076215791246379
      // 28c: lload 2
      // 28d: pop2
      // 28e: pop2
      // 28f: getfield net/minecraft/class_746.field_3913 Lnet/minecraft/class_744;
      // 292: ldc2_w -7212507179524474056
      // 295: lload 2
      // 296: pop2
      // 297: pop2
      // 298: getfield net/minecraft/class_744.field_54155 Lnet/minecraft/class_10185;
      // 29b: invokespecial net/minecraft/class_2851.<init> (Lnet/minecraft/class_10185;)V
      // 29e: ldc2_w -7211591838636218702
      // 2a1: lload 2
      // 2a2: pop2
      // 2a3: pop2
      // 2a4: checkcast net/minecraft/class_2596
      // 2a7: invokevirtual net/minecraft/class_8673.method_52787 (Lnet/minecraft/class_2596;)V
      // 2aa: aload 6
      // 2ac: bipush 3
      // 2ad: bipush 4
      // 2ae: iand
      // 2af: bipush 1
      // 2b0: dup
      // 2b1: pop2
      // 2b2: ldc2_w -7212209274052307535
      // 2b5: lload 2
      // 2b6: pop2
      // 2b7: pop2
      // 2b8: putfield org/rusherhack/client/impl/Module_3A39C1.ƶ Z
      // 2bb: goto 2cb
      // 2be: ldc2_w -7210537001350789277
      // 2c1: lload 2
      // 2c2: pop2
      // 2c3: pop2
      // 2c4: checkcast net/minecraft/class_151
      // 2c7: invokestatic org/rusherhack/client/impl/Module_3A39C1.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2ca: athrow
      // 2cb: aload 6
      // 2cd: aconst_null
      // 2ce: ldc2_w -7208987689916218603
      // 2d1: lload 2
      // 2d2: pop2
      // 2d3: pop2
      // 2d4: putfield org/rusherhack/client/impl/Module_3A39C1.ϣ Lnet/minecraft/class_1792;
      // 2d7: return
   }

   static {
      b();
      long var0 = a ^ 116724561615842L;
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
      String var6 = "Ù\u0006j\u0017Uë9s+>5\u008c\u0088_\u0095z§r§\u0083q\u0080Å\u0089úô§Ø\fôô`«RñÔ·X ÇdL ñÅíÈ}0X\u0086\u009b¤2ÃÛ&\f\u0080\u0094G\u0086÷á]\u0011ì\u007fêØ\u0085ÏrÁ\r<è÷¶±\u0019ÔÑo£xÜ/|¤×Ç\u0096xj\u0001q \u0085\u0096Þ9ÇÿÔ\u001fÑx\u008b]ð½ðéÀ\u009f»AD\u0013²\u0017å\u000f\n\u000f>cµª\u0018\u0088OÌuÞ\u0013dw\u009e\u0084´uA:$\u0085\f¡A\r\u0094\t|Ì\u0080µ\u0090Ä^-ÒÕn¤3\u0013w£·\u00884\t\u009d~Eñv~ô\u0082à(Øz»:¦é@°\u001fRb\u009e\tØ\u0093\u0019\u0019Ø5N:\u00ad¸_U¨¹Êú\u0080B^×|{¥;\f¡\u0084ÊÿÁ\u009eøÐ\u0017¢eáµ\u0014]]f5t\u0015TþÌAÉÐrö\u009f\u007féS\u0014\u0090\u009b\u0082úVéÜ_\rZvPÏ2\u0098n\u00199\u0017A{éóÊKQõÄ/\u0001\u0010\u0092døD\u001c!¬\u009f\nÙs\u0096Ù-ãz";
      int var8 = "Ù\u0006j\u0017Uë9s+>5\u008c\u0088_\u0095z§r§\u0083q\u0080Å\u0089úô§Ø\fôô`«RñÔ·X ÇdL ñÅíÈ}0X\u0086\u009b¤2ÃÛ&\f\u0080\u0094G\u0086÷á]\u0011ì\u007fêØ\u0085ÏrÁ\r<è÷¶±\u0019ÔÑo£xÜ/|¤×Ç\u0096xj\u0001q \u0085\u0096Þ9ÇÿÔ\u001fÑx\u008b]ð½ðéÀ\u009f»AD\u0013²\u0017å\u000f\n\u000f>cµª\u0018\u0088OÌuÞ\u0013dw\u009e\u0084´uA:$\u0085\f¡A\r\u0094\t|Ì\u0080µ\u0090Ä^-ÒÕn¤3\u0013w£·\u00884\t\u009d~Eñv~ô\u0082à(Øz»:¦é@°\u001fRb\u009e\tØ\u0093\u0019\u0019Ø5N:\u00ad¸_U¨¹Êú\u0080B^×|{¥;\f¡\u0084ÊÿÁ\u009eøÐ\u0017¢eáµ\u0014]]f5t\u0015TþÌAÉÐrö\u009f\u007féS\u0014\u0090\u009b\u0082úVéÜ_\rZvPÏ2\u0098n\u00199\u0017A{éóÊKQõÄ/\u0001\u0010\u0092døD\u001c!¬\u009f\nÙs\u0096Ù-ãz"
         .length();
      char var5 = '0';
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

                  var6 = "\u0016P\u0093;\u0011\u001dTÕ·ÃLLê\u00142½Ftê\u0087¿/\"\\O8ä\u009c\n\u0016\u0080\u0016ôVSÉëcß( \u009f{\u001e±W\u0016 ÑÍ\u0018ëq±¨ô\u001d\u0088Nò |\u0015ÛÈR\u0015ïê1\u0089\u0011¶";
                  var8 = "\u0016P\u0093;\u0011\u001dTÕ·ÃLLê\u00142½Ftê\u0087¿/\"\\O8ä\u009c\n\u0016\u0080\u0016ôVSÉëcß( \u009f{\u001e±W\u0016 ÑÍ\u0018ëq±¨ô\u001d\u0088Nò |\u0015ÛÈR\u0015ïê1\u0089\u0011¶"
                     .length();
                  var5 = '(';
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 31475;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_3A39C1", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_3A39C1" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 7;
               case 1 -> 28;
               case 2 -> 25;
               case 3 -> 14;
               case 4 -> 34;
               case 5 -> 20;
               case 6 -> 21;
               case 7 -> 35;
               case 8 -> 16;
               case 9 -> 42;
               case 10 -> 33;
               case 11 -> 27;
               case 12 -> 53;
               case 13 -> 46;
               case 14 -> 17;
               case 15 -> 41;
               case 16 -> 24;
               case 17 -> 43;
               case 18 -> 6;
               case 19 -> 13;
               case 20 -> 57;
               case 21 -> 0;
               case 22 -> 63;
               case 23 -> 49;
               case 24 -> 48;
               case 25 -> 18;
               case 26 -> 12;
               case 27 -> 4;
               case 28 -> 54;
               case 29 -> 10;
               case 30 -> 5;
               case 31 -> 19;
               case 32 -> 45;
               case 33 -> 37;
               case 34 -> 39;
               case 35 -> 3;
               case 36 -> 62;
               case 37 -> 32;
               case 38 -> 56;
               case 39 -> 47;
               case 40 -> 61;
               case 41 -> 60;
               case 42 -> 40;
               case 43 -> 55;
               case 44 -> 1;
               case 45 -> 58;
               case 46 -> 9;
               case 47 -> 8;
               case 48 -> 52;
               case 49 -> 31;
               case 50 -> 51;
               case 51 -> 50;
               case 52 -> 2;
               case 53 -> 44;
               case 54 -> 36;
               case 55 -> 30;
               case 56 -> 15;
               case 57 -> 11;
               case 58 -> 29;
               case 59 -> 22;
               case 60 -> 23;
               case 61 -> 59;
               case 62 -> 38;
               default -> 26;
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
      f[0] = "THC`C6THT<O9N\u0003T\"O,Ir\u0001}\u001a";
      f[1] = "uT<V\f2uT+\n\u0000=o\u001f+\u0014\u0000(hnzMXm";
      f[2] = void.class;
      g[2] = "java/lang/Void";
      f[3] = "tqs\u0012<\thkqN&\u001dxh:_\"\u0015~m`\u0012'\u0011ko:Ƭ";
      f[4] = ",(<\u0013OHY\b7\u001c^\u0007$\u0010$\u001bWNL";
      f[5] = "\u0016XMOT]\u0016XZ\u0013XR\f\u0013Z\rXG\u000bb\u000eU\u000f";
      f[6] = "J\u001fk\u001bT\u001dJ\u001f|GX\u0012PT|YX\u0007W%.\u0007\u000fL";
      f[7] = "\u0010??\\TT\u0010?(\u0000X[\nt(\u001eXN\r\u0005zE\u0000\u0004";
      f[8] = "\u0018\u0001hMh%\u0004\u001bj\u0011r1\u0014\u0018!\u0000v9\u0012\u001d{Ms=\u0007\u001f!\u0092";
      f[9] = "b\u0012)\u0019_xb\u0012>ESwxY>[Sb\u007f(l\u0000\u000b#";
      f[10] = boolean.class;
      g[10] = "java/lang/Boolean";
      f[11] = "xHso\u0011[dRq3\u000bOtQ:\"\f\\r\u0014q7\u0006@c\u0014`8\u0013K9\u007fb$\rZ";
      f[12] = "|XM)>\u000e`BOu$\u001apA\u0004d#\tv\u0004Oq)\u0015g\u0004Ys-\u001cv\u0004ys-\u001cv";
      f[13] = "pN&7\u0019UpN1k\u0015Zj\u00051u\u0015Omte-@";
      f[14] = "+}\u000f\t=\"+}\u0018U1-16\u0018K186GJ\u0017asp";
      f[15] = "$\u001b!Uw\f$\u001b6\t{\u0003>P6\u0017{\u00169!fJ*";
      f[16] = "\u0002yj3qO\u0002y}o}@\u00182}q}U\u001fC,%$\u0013";
      f[17] = "$\f\u0003|k]8\u0016\u0001 qI(\u0015J1uA.\u0010\u0010|xX\"P\u0017+j\\.\u0013J\u001bJM9\b\u0001 J\\*\n\u0001";
      f[18] = int.class;
      g[18] = "java/lang/Integer";
      f[19] = "\r0,_\u007f(\u0011*.\u0003e<\u0001)e\u0012a4\u0007,?_l-\u000bl.\u0007h3\u00161e\u001fh)\u0015-9\u001a#\u0018\u0014'%\u0005]<\u0001).\u0005";
      f[20] = "\u0006\u0014\rQ\u001c\u000b\u001a\u000e\u000f\r\u0006\u001f\n\rD\u001c\u0002\u0017\f\b\u001eQ\u000f\u000e\u0000H\u001f\u000b\u0007\u0012\u001aH#\u0011\u001e\u000b\u001d$\u001f\u0016\u0002\u001a\f\u0014";
      f[21] = "1]#D\t2-G!\u0018\u0013&=Dj\t\u0017.;A0D\u0012*.Cj΅";
      f[22] = "`D";
      f[23] = "\u001bXe\u00024=\u001bXr^82\u0001\u0013r@8'\u0006b \u0019h";
      f[24] = "4\u0019p\u0013\u001e-(\u0003rO\u000498\u00009^\u00001>\u0005c\u0013\r(2EPQ\u0003::\u0007d";
      f[25] = "O\f1\f:\u001bS\u00163P \u000fC\u0015xA$\u0007E\u0010\"\f)\u001eIP\u0004W;\u0006E\f\u001eC+\u0005a.\u001f";
      f[26] = "]%`;G\rA?bg]\u0019Q<)vY\u0011W9s;T\b[yra\\\u0014Ayhw_\u001dQ#t;e\u0014S.bg|\u0016B\"s";
      f[27] = "5^|\u001d?a>QmRBy-Vd\u001b";
      f[28] = "6s\n$\u0003q=|\u001bkor3~\u0019$C";
      f[29] = "5>=\u0015\u000b\u000f)$?I\u0011\u001b9'tX\u0016\b?b)^\r\u000e3\"=\u0015;\u00155 ?Z\u0017)?8.R\u0017\u001d";
      f[30] = "WA\u001dd\u001a\u0011K[\u001f8\u0000\u0005[XT)\u0004\r]]\u000ed\t\u0014Q\u001d\u001c/\t\u0010MA\u001fd\u0005\u000b\\F\u0016/F)WW\u000f&\r'YG\u001f-\u0007\u0016A";
      f[31] = "v\">\u0001yKj8<]c_z;wLgW|>-\u0001jNp~?JjJl\"<\u0001fQ}%5J%sv4,Cn";
      f[32] = "bfAG^1K_]]\\mQKM^\u0017|VXK\u001bJzM^G[^1jOZAPq^\u0011";
      f[33] = "hN\u0019j@\ntT\u001b6Z\u001edWP'^\u0016bR\njS\u000fn\u0012\u001b2W\u0011sOP4^\u001e~Y\fjw\tbR\n\r\\\u000bbN\u001f'F[F_\n-]\u0011";
      f[34] = "r},\u0001.lng.]4x~deL3kx!8J(mta,\u0001\u000f|i{\"A;";
      f[35] = "p\u0013aENb{\u001cp\n/lp\u0017tP";
      f[36] = "=d&5@\u001d!~$iZ\t1}ox^\u00017x55S\u0018;8$mW\u0006&eok^\t+s35w\u001e7x5R\\\u001c7d xF";
      f[37] = "\u000b4}@\u001f\f\u0017.\u007f\u001c\u0005\u0018\u0007-4\r\u0001\u0010\u0001(n@\f\t\rh{\r\u000e\u001c\u00175u\u001c\u001eW\u0013)h\u0002\tW-\u000bs\u0016\u0004\u0017&3y\u0005\b\r-2\u007f\u0003";
      f[38] = "p]3-M$p]$qA+j\u0016$oA>mgt5\u0011|";
      f[39] = "W[ 6\u0019+W[7j\u0015$M\u00107t\u00151Jag!A{\u001d]8y\u00071f\f`*";
      f[40] = "#qAS{j#qV\u000fwe9:V\u0011wp>K\u0006D 6";
      f[41] = "\u0016<?\u0018L8\u0016<(D@7\fw(Z@\"\u000b\u0006y\u0005\u0018u\u001b5*ER\u000eJm{";
      f[42] = " h(\u001e\u001f= h?B\u00132:#?\\\u0013'=Rj\u0003J";
      f[43] = "\u001d0\u000e,Wd\u001d0\u0019p[k\u0007{\u0019n[~\u0000\nK;\t:";
      f[44] = "-lI-\u0003]-l^q\u000fR7'^o\u000fG0V\f5[\u0003";
      f[45] = "xH\u007fGCLxHh\u001bOCb\u0003h\u0005OVer8_\u001f\u0017";
      f[46] = "\b\u001866V~\u0011\u0018n}jz\u001d\u0016\u001bj\fi\u001d\f,\r\u0013eO\nim\u0011u\u0014QP";
      f[47] = "\u00071%)B%L5n/09\u001c7:{gnFfn\u0017J<\u0006d,e\u00018Mb";
      f[48] = ":>Ec\fO?oC?hAl#]c\u0004s<n\f4h\u0018{eAa\u0016Jc/D\u0004U\u0014{`\u0002>\u0007\u001f>$=";
      f[49] = "E0!~TZ\u0000f*vnNS|!v\u0002|\u0007?~!U+Eg9h\u0010LOc.~n";
      f[50] = "`LNk\u0015-yFXun{hE@k9,6\u0012\u0018\u0007UtqO@lP%w\u0013";
      f[51] = "S3$\u001e\u0002K\u000fhsI;\u00192c4MDMVf?_X5Sy,QCQVr>M;";
      f[52] = "p\u0000WFnm'\u0002\u000eQ\u0013ozDhHw}z8QKz=n\u0005_M||\u0017";
      f[53] = "Yw@\".$\u0012s\u000b$\\8Bq_p\u000bo\u0018 \u0006\u001c&=X\"Inm9\u0013$";
      f[54] = "\u0000\u0013Z,\u0007}X\u0012\u001ai?՞=\u000f\u0004`Yn\u0005]\u001d.@";
      f[55] = ",\u001c.Ez\u0007x\u001fo\u001b\u001dZ<-0HlV=.2LtX&\u0013;!\"\u0006(L1M{]z\u0015T";
      f[56] = "\u0019>V\u001bvo\f7E\u001cK<\u0018,bL 0\u0018,:\u001c{5\u001f2FC$8\u0005P";
      f[57] = "]Ip.\rhDCf0v>U@~.!i\n\u001d%B\n6]\\&)\nlIQ";
      f[58] = "-\u001f\u0007XV6+\t\u0006Qm7(\b\bY\u0004;\u0011\u0006\bI\u0000]pR\u0003\r\b1)\tQTm";
      f[59] = "&`%aFV~ae$~ϗ\u001b!e$\u0014\u0001dnt`E";
      f[60] = "c1xQCo=~%U)ukc(MUb|W$JUn`c26Lme=(JGmmbI\f\u0013`<u-Q\u0014by\f";
      f[61] = "8Q5N\u0011\u001e2U\"Xo\u0017\"[)[8@x\rv7\u0014\u001e;O3P\u001e\u001a,Y";
      f[62] = "\u000f\u001cq?\u001e\u0017_\u0012~5~ƫb\u0016'c\u0001\u0010\u0006\u0000$iA";
      f[63] = "q\u0003n\n&StRhVB]'\u001ev\n.ow]/PB\u0007w\r/\b.^,_vm";
      f[64] = "\u0002\u0015\u000bMo~Z\u0014K\bWɔ?\tU\u00011m\u0007[LO(";
      f[65] = "QG/~S\u0019\tFo;kµl\u0005k8\u0016K\u0006]jxS";
      f[66] = "?K:X\u0017qzYm\u000b|$ J9\n+s|\u0016eX|31\u0018=_\u001c1!Cf";
      f[67] = "0?M.Syb4\bjl&`sWv\u0000\u00142>\u000f l}v7],\u00132gs\f\u0011";
      f[68] = "\t4\u0016\u001e<o^)Mq!\u007fE.H\u001d\u0013/\u0003q\u001fND+\t(E\u00138tV%_q~(VtV\u0015#/T1/";
      f[69] = "\u0001\u001a\u001cR]p\u0014\u0012\u000e\r%H87;&f\u0001\u0001\u001a\u001cR]p\u0014\u0012\u000e\r";
      f[70] = "#C)N~\u001dkW8P\u001c˙\u0019\u0016d\u001f\u007f\u0001bR*\u001bca";
      f[71] = "\u0014g\u001c_XULf\\\u001a`ǂ)&\\\u001a\n\u0002ViM^[?\u0016%H\u001b\u0005SO~\u001aB`";
      f[72] = "\u001d\u000bsIny_\u0015k\u0013\u0012dO\u0005BV{dOy)@t4SEfI+v\"";
      f[73] = "\\1r\u0005E\b\u001c5f\f?^\f<kPh\rQh2\u0001?\u0001\u0010+jY\u0000TQ7n";
      f[74] = ".%\u001bPa\u0004 *\u001c\u0004\u000fX)0\u0004]cj}vY\u00061=x6^FjC*.\u0014C\u000f";
      f[75] = "Me \u0012\u0011JKs!\u001b*_Fq6\u0013mO/*v\u0011\u0013DCs-CJ!Me \u0012\u0011JKs!\u001b*";
      f[76] = "\u001f0xch9^vkd\t1\nwMju?\u0000m\u0004dx0Xsuqp\"\u0007\u000b";
      f[77] = "I~=\u007f:[\u0011\u007f}:\u0002Ət>;m;T\u0018g`?b";
      f[78] = "\u0012\u001a\nC/V]\u0013U\u0001^\rX\u001c\r\u001a7\u000e\"\u001b\u0017M$QO\u001b\b\u0018nj";
      f[79] = "g)\r\u007f:vbx\u000b#^s=%\u0011t\t&mqN\u0018o}!q\u000f /y5x";
      f[80] = "HLBYPYM\u001dD\u00054\\\u0012@^Rc\tB\u0011\u0006>\u0004HJBBCSU\u0011";
      f[81] = "w\rd\t\u000f\u001e-Kz\fu8S+B<u\u0004h\u0013\u007f\n\f^.\rz";
      f[82] = "OG^\u0010\u0005\u001cC\u0011\u0006T8\b_O^F8S_T_O\u0007\u0006\u001eH[*";
      f[83] = "pjF~\u0007k(k\u0006;?ȤMv\u00182Yxu$\u0001|@";
      f[84] = "ai`\u0014\u001fQ.x$E\"K2n8\u0019Ny`\"gD\"So~5GN\u0013;-%~_W3vc\u0006@\u0017dyX\u0004IUa`*OM\u001eg\u0012#NBAecf\u0018II_";
      f[85] = "T$\u000e\u0001\u001fm\f%ND'ni5DC_;\u0012dNCL\u0007\u0007*\n\u0004\u001b|V \n\u0017'";
      f[86] = "*\u00143L_D=\u001d$\u0019<K.o?\u0014VB>W&\u001e@\\";
      f[87] = "/b\u0002\u0012\u0002c>#\rXm4\"n'O\u0017%\"h'^\u0004'\"\u0012\u0017K\u0017?(.CHVaO";
      f[88] = "\u0002\u001f\n\u000b2&\u000eIRO\u000f#\u000f\u0017\u0000M\u000fgR\u0019WTc>\tK\u000e1b1\u000bLSOngS\bn";
      f[89] = "C\u0013Ne\u0012l\u0002U]bspVTo|\u0012mTs_l\u0014mWAHv:`GIUas4\u0006G\u000bb\u001fm]\u0015R\u0007I1T\u0012Kc\u00146VW2";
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
               var12 = D(2469267275579309L, 0L);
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
               var23 = D(2469267275579309L, 0L);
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
               var23 = D(2469267275579309L, 0L);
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
         if (var8 != 230 && var8 != 'P' && var8 != 244 && var8 != 'B') {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 192) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'g') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 230) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'P') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 244) {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_3A39C1" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
