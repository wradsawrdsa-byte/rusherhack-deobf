package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_2596;
import net.minecraft.class_745;
import org.rusherhack.client.api.events.client.EventQuit;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.events.game.C_BBF07A;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class Module_60D6F7 extends ToggleableModule {
   public static Module_60D6F7 Ҵ;
   private final Timer ì;
   private final Queue<class_2596<?>> ǜ;
   public class_745 ռ;
   private final NumberSetting<Float> ҟ;
   private static final long a = C_D10D50.a(7804436585804852901L, -8127292817676450198L, MethodHandles.lookup().lookupClass()).a(145753428939152L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final long f;
   private static final Object[] g = new Object[76];
   private static final String[] i = new String[76];

   @Override
   public void onDisable() {
   }

   @Subscribe
   private void ϗ(C_BBF07A var1) {
      long var2 = a ^ 98515112180744L;
      long var10001 = 6995972934897034778L;
      this.toggle();
   }

   @Subscribe
   private void ӻ(EventQuit var1) {
      long var2 = a ^ 123528455628344L;
      long var10001 = -349423072870433750L;
      this.toggle();
   }

   @Subscribe
   private void ɿ(EventUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_60D6F7.a J
      // 03: ldc2_w 48355441871926
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -3371549098205643156
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_9EA2A6.ς ()I
      // 11: istore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 1
      // 18: ldc2_w -3374614485193246076
      // 1b: lload 2
      // 1c: pop2
      // 1d: pop2
      // 1e: getfield org/rusherhack/client/impl/Module_60D6F7.ҟ Lorg/rusherhack/core/setting/NumberSetting;
      // 21: ldc2_w -3372673009388079068
      // 24: lload 2
      // 25: pop2
      // 26: pop2
      // 27: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2a: checkcast java/lang/Float
      // 2d: ldc2_w -3374756698846940179
      // 30: lload 2
      // 31: pop2
      // 32: pop2
      // 33: invokevirtual java/lang/Float.floatValue ()F
      // 36: fconst_0
      // 37: fcmpl
      // 38: iload 4
      // 3a: ifeq ac
      // 3d: ifeq b9
      // 40: goto 50
      // 43: ldc2_w -3371318266398859591
      // 46: lload 2
      // 47: pop2
      // 48: pop2
      // 49: checkcast net/minecraft/class_151
      // 4c: invokestatic org/rusherhack/client/impl/Module_60D6F7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4f: athrow
      // 50: aload 1
      // 51: iload 4
      // 53: ifeq b0
      // 56: goto 66
      // 59: ldc2_w -3371318266398859591
      // 5c: lload 2
      // 5d: pop2
      // 5e: pop2
      // 5f: checkcast net/minecraft/class_151
      // 62: invokestatic org/rusherhack/client/impl/Module_60D6F7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 65: athrow
      // 66: dup
      // 67: ldc2_w -3374731611380236862
      // 6a: lload 2
      // 6b: pop2
      // 6c: pop2
      // 6d: getfield org/rusherhack/client/impl/Module_60D6F7.ì Lorg/rusherhack/core/utils/Timer;
      // 70: swap
      // 71: ldc2_w -3374614485193246076
      // 74: lload 2
      // 75: pop2
      // 76: pop2
      // 77: getfield org/rusherhack/client/impl/Module_60D6F7.ҟ Lorg/rusherhack/core/setting/NumberSetting;
      // 7a: ldc2_w -3372673009388079068
      // 7d: lload 2
      // 7e: pop2
      // 7f: pop2
      // 80: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 83: checkcast java/lang/Float
      // 86: ldc2_w -3374756698846940179
      // 89: lload 2
      // 8a: pop2
      // 8b: pop2
      // 8c: invokevirtual java/lang/Float.floatValue ()F
      // 8f: ldc 1000.0
      // 91: fmul
      // 92: f2d
      // 93: ldc2_w -3372375465256799504
      // 96: lload 2
      // 97: pop2
      // 98: pop2
      // 99: invokevirtual org/rusherhack/core/utils/Timer.passed (D)Z
      // 9c: goto ac
      // 9f: ldc2_w -3371318266398859591
      // a2: lload 2
      // a3: pop2
      // a4: pop2
      // a5: checkcast net/minecraft/class_151
      // a8: invokestatic org/rusherhack/client/impl/Module_60D6F7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // ab: athrow
      // ac: ifeq b9
      // af: aload 1
      // b0: ldc2_w -3375234398086277596
      // b3: lload 2
      // b4: pop2
      // b5: pop2
      // b6: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.toggle ()V
      // b9: return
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
      // 00: getstatic org/rusherhack/client/impl/Module_60D6F7.a J
      // 03: ldc2_w 93593142337141
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -4362115499211428817
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_9EA2A6.ς ()I
      // 11: istore 3
      // 12: iload 3
      // 13: ifeq 7a
      // 16: ldc2_w -4365852317415073077
      // 19: lload 1
      // 1a: pop2
      // 1b: pop2
      // 1c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1f: ldc2_w -4363843359273594465
      // 22: lload 1
      // 23: pop2
      // 24: pop2
      // 25: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 28: ifnull 60
      // 2b: goto 3b
      // 2e: ldc2_w -4362346451277345542
      // 31: lload 1
      // 32: pop2
      // 33: pop2
      // 34: checkcast net/minecraft/class_151
      // 37: invokestatic org/rusherhack/client/impl/Module_60D6F7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3a: athrow
      // 3b: ldc2_w -4365852317415073077
      // 3e: lload 1
      // 3f: pop2
      // 40: pop2
      // 41: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 44: ldc2_w -4362186381486207360
      // 47: lload 1
      // 48: pop2
      // 49: pop2
      // 4a: invokevirtual net/minecraft/class_310.method_1542 ()Z
      // 4d: ifeq 7b
      // 50: goto 60
      // 53: ldc2_w -4362346451277345542
      // 56: lload 1
      // 57: pop2
      // 58: pop2
      // 59: checkcast net/minecraft/class_151
      // 5c: invokestatic org/rusherhack/client/impl/Module_60D6F7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5f: athrow
      // 60: aload 0
      // 61: ldc2_w -4365187780481104793
      // 64: lload 1
      // 65: pop2
      // 66: pop2
      // 67: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.toggle ()V
      // 6a: goto 7a
      // 6d: ldc2_w -4362346451277345542
      // 70: lload 1
      // 71: pop2
      // 72: pop2
      // 73: checkcast net/minecraft/class_151
      // 76: invokestatic org/rusherhack/client/impl/Module_60D6F7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 79: athrow
      // 7a: return
      // 7b: aload 0
      // 7c: dup
      // 7d: dup_x1
      // 7e: new org/rusherhack/client/C_39B1C0
      // 81: dup
      // 82: ldc2_w -4365852317415073077
      // 85: lload 1
      // 86: pop2
      // 87: pop2
      // 88: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 8b: ldc2_w -4363327234514796062
      // 8e: lload 1
      // 8f: pop2
      // 90: pop2
      // 91: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 94: invokespecial org/rusherhack/client/C_39B1C0.<init> (Lnet/minecraft/class_1657;)V
      // 97: ldc2_w -4363901087735166761
      // 9a: lload 1
      // 9b: pop2
      // 9c: pop2
      // 9d: putfield org/rusherhack/client/impl/Module_60D6F7.ռ Lnet/minecraft/class_745;
      // a0: ldc2_w -4363901087735166761
      // a3: lload 1
      // a4: pop2
      // a5: pop2
      // a6: getfield org/rusherhack/client/impl/Module_60D6F7.ռ Lnet/minecraft/class_745;
      // a9: getstatic org/rusherhack/client/impl/Module_60D6F7.f J
      // ac: l2i
      // ad: bipush 1
      // ae: dup
      // af: pop2
      // b0: ldc2_w -4362922887736400047
      // b3: lload 1
      // b4: pop2
      // b5: pop2
      // b6: invokevirtual net/minecraft/class_1297.method_5838 (I)V
      // b9: ldc2_w -4365852317415073077
      // bc: lload 1
      // bd: pop2
      // be: pop2
      // bf: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // c2: ldc2_w -4363843359273594465
      // c5: lload 1
      // c6: pop2
      // c7: pop2
      // c8: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // cb: aload 0
      // cc: ldc2_w -4363901087735166761
      // cf: lload 1
      // d0: pop2
      // d1: pop2
      // d2: getfield org/rusherhack/client/impl/Module_60D6F7.ռ Lnet/minecraft/class_745;
      // d5: ldc2_w -4363734651773831898
      // d8: lload 1
      // d9: pop2
      // da: pop2
      // db: checkcast net/minecraft/class_1297
      // de: invokevirtual net/minecraft/class_638.method_53875 (Lnet/minecraft/class_1297;)V
      // e1: ldc2_w -4365688299545088127
      // e4: lload 1
      // e5: pop2
      // e6: pop2
      // e7: getfield org/rusherhack/client/impl/Module_60D6F7.ì Lorg/rusherhack/core/utils/Timer;
      // ea: ldc2_w -4362526181778478212
      // ed: lload 1
      // ee: pop2
      // ef: pop2
      // f0: invokevirtual org/rusherhack/core/utils/Timer.reset ()V
      // f3: return
   }

   public Module_60D6F7() {
      long var1 = a ^ 36202092490300L;
      int var10001 = 3 & 5;
      short var10006 = 27608;
      long var10007 = 8523719514990541224L ^ var1;
      short var8 = 14060;
      long var10008 = 558012236224341151L ^ var1;
      var10008 = -5531531029526259136L;
      super("Blink", "Holds your packets until you disable it", ModuleCategory.PLAYER);
      short var10 = 4576;
      long var10009 = 2643760029943825302L ^ var1;
      var10009 = -5538856190904728406L;
      short var12 = 30143;
      long var10010 = 7919497904151652296L ^ var1;
      var10010 = -5531016612371403405L;
      long var10011 = -5531327935091641363L;
      Float var14 = 0.0F;
      long var10012 = -5531327935091641363L;
      Float var15 = 0.0F;
      long var10013 = -5531327935091641363L;
      this.ҟ = new NumberSetting<>("TimeLimit", "Seconds after enabling in which blink will be disabled", var14, var15, 15.0F);
      this.ǜ = new ArrayDeque<>();
      this.ì = new Timer();
      long var10003 = -5530528535718642298L;
      Ҵ = this;
      boolean var4 = true;
      Setting[] var3 = new Setting[var10001];
      boolean var5 = true;
      int var6 = 2 & 5;
      boolean var10005 = true;
      long var7 = -5539149266438039410L;
      var3[var6] = this.ҟ;
      d<"Æ">(this, var3, -5530734877644445071L, var1);
   }

   @Override
   public String getMetadata() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_60D6F7.a J
      // 03: ldc2_w 102321990761830
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 2333674376137614944
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_9EA2A6.Ō ()I
      // 11: istore 3
      // 12: aload 0
      // 13: iload 3
      // 14: ifne a3
      // 17: ldc2_w 2340324742993398740
      // 1a: lload 1
      // 1b: pop2
      // 1c: pop2
      // 1d: getfield org/rusherhack/client/impl/Module_60D6F7.ҟ Lorg/rusherhack/core/setting/NumberSetting;
      // 20: ldc2_w 2333336509847357812
      // 23: lload 1
      // 24: pop2
      // 25: pop2
      // 26: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 29: checkcast java/lang/Float
      // 2c: ldc2_w 2340185553499931325
      // 2f: lload 1
      // 30: pop2
      // 31: pop2
      // 32: invokevirtual java/lang/Float.floatValue ()F
      // 35: fconst_0
      // 36: fcmpl
      // 37: ifeq a2
      // 3a: goto 4a
      // 3d: ldc2_w 2334796530571309033
      // 40: lload 1
      // 41: pop2
      // 42: pop2
      // 43: checkcast net/minecraft/class_151
      // 46: invokestatic org/rusherhack/client/impl/Module_60D6F7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 49: athrow
      // 4a: aload 0
      // 4b: ldc2_w 2340324742993398740
      // 4e: lload 1
      // 4f: pop2
      // 50: pop2
      // 51: getfield org/rusherhack/client/impl/Module_60D6F7.ҟ Lorg/rusherhack/core/setting/NumberSetting;
      // 54: ldc2_w 2333336509847357812
      // 57: lload 1
      // 58: pop2
      // 59: pop2
      // 5a: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 5d: checkcast java/lang/Float
      // 60: ldc2_w 2340185553499931325
      // 63: lload 1
      // 64: pop2
      // 65: pop2
      // 66: invokevirtual java/lang/Float.floatValue ()F
      // 69: ldc 1000.0
      // 6b: fmul
      // 6c: aload 0
      // 6d: ldc2_w 2340461750524103826
      // 70: lload 1
      // 71: pop2
      // 72: pop2
      // 73: getfield org/rusherhack/client/impl/Module_60D6F7.ì Lorg/rusherhack/core/utils/Timer;
      // 76: ldc2_w 2334256030758608655
      // 79: lload 1
      // 7a: pop2
      // 7b: pop2
      // 7c: invokevirtual org/rusherhack/core/utils/Timer.getTime ()J
      // 7f: l2f
      // 80: fsub
      // 81: f2l
      // 82: sipush 18683
      // 85: ldc2_w 1565313959127894483
      // 88: lload 1
      // 89: lxor
      // 8a: pop2
      // 8b: pop
      // 8c: ldc_w "ms"
      // 8f: invokedynamic makeConcatWithConstants (JLjava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 94: areturn
      // 95: ldc2_w 2334796530571309033
      // 98: lload 1
      // 99: pop2
      // 9a: pop2
      // 9b: checkcast net/minecraft/class_151
      // 9e: invokestatic org/rusherhack/client/impl/Module_60D6F7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // a1: athrow
      // a2: aload 0
      // a3: ldc2_w 2340461750524103826
      // a6: lload 1
      // a7: pop2
      // a8: pop2
      // a9: getfield org/rusherhack/client/impl/Module_60D6F7.ì Lorg/rusherhack/core/utils/Timer;
      // ac: ldc2_w 2334256030758608655
      // af: lload 1
      // b0: pop2
      // b1: pop2
      // b2: invokevirtual org/rusherhack/core/utils/Timer.getTime ()J
      // b5: sipush 25789
      // b8: ldc2_w 6162569395044246934
      // bb: lload 1
      // bc: lxor
      // bd: pop2
      // be: pop
      // bf: ldc_w "ms"
      // c2: invokedynamic makeConcatWithConstants (JLjava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // c7: areturn
   }

   @Subscribe(
      priority = -1002,
      ignoreCancelled = true
   )
   private void ō(EventPacket$Send param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_60D6F7.a J
      // 03: ldc2_w 39509942439419
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -3388727955930480735
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_9EA2A6.ς ()I
      // 11: istore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: ldc2_w -3393719043700717243
      // 1a: lload 2
      // 1b: pop2
      // 1c: pop2
      // 1d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 20: ldc2_w -3387782173537840532
      // 23: lload 2
      // 24: pop2
      // 25: pop2
      // 26: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 29: ldc2_w -3387691597693062346
      // 2c: lload 2
      // 2d: pop2
      // 2e: pop2
      // 2f: invokevirtual net/minecraft/class_1309.method_5805 ()Z
      // 32: iload 4
      // 34: ifeq 8c
      // 37: ifeq e4
      // 3a: goto 4a
      // 3d: ldc2_w -3387934028136407180
      // 40: lload 2
      // 41: pop2
      // 42: pop2
      // 43: checkcast net/minecraft/class_151
      // 46: invokestatic org/rusherhack/client/impl/Module_60D6F7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 49: athrow
      // 4a: ldc2_w -3387700786646602084
      // 4d: lload 2
      // 4e: pop2
      // 4f: pop2
      // 50: getstatic org/rusherhack/client/impl/Module_425F2B.ά Lorg/rusherhack/client/impl/Module_425F2B;
      // 53: ldc2_w -3394374918369206677
      // 56: lload 2
      // 57: pop2
      // 58: pop2
      // 59: getfield org/rusherhack/client/impl/Module_425F2B.Ё Ljava/util/List;
      // 5c: aload 0
      // 5d: ldc2_w -3386943073581522402
      // 60: lload 2
      // 61: pop2
      // 62: pop2
      // 63: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 66: ldc2_w -3387131327021704109
      // 69: lload 2
      // 6a: pop2
      // 6b: pop2
      // 6c: invokeinterface net/minecraft/class_2596.method_65080 ()Lnet/minecraft/class_9145; 1
      // 71: ldc2_w -3388391039645876493
      // 74: lload 2
      // 75: pop2
      // 76: pop2
      // 77: invokeinterface java/util/List.contains (Ljava/lang/Object;)Z 2
      // 7c: goto 8c
      // 7f: ldc2_w -3387934028136407180
      // 82: lload 2
      // 83: pop2
      // 84: pop2
      // 85: checkcast net/minecraft/class_151
      // 88: invokestatic org/rusherhack/client/impl/Module_60D6F7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 8b: athrow
      // 8c: iload 4
      // 8e: ifeq e3
      // 91: ifeq e4
      // 94: goto a4
      // 97: ldc2_w -3387934028136407180
      // 9a: lload 2
      // 9b: pop2
      // 9c: pop2
      // 9d: checkcast net/minecraft/class_151
      // a0: invokestatic org/rusherhack/client/impl/Module_60D6F7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // a3: athrow
      // a4: aload 1
      // a5: ldc2_w -3394443261687081942
      // a8: lload 2
      // a9: pop2
      // aa: pop2
      // ab: getfield org/rusherhack/client/impl/Module_60D6F7.ǜ Ljava/util/Queue;
      // ae: aload 0
      // af: ldc2_w -3386943073581522402
      // b2: lload 2
      // b3: pop2
      // b4: pop2
      // b5: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // b8: ldc2_w -3394574000777778903
      // bb: lload 2
      // bc: pop2
      // bd: pop2
      // be: invokeinterface java/util/Queue.add (Ljava/lang/Object;)Z 2
      // c3: aload 0
      // c4: bipush 3
      // c5: bipush 5
      // c6: iand
      // c7: dup
      // c8: dup
      // c9: pop2
      // ca: ldc2_w -3388867722868688111
      // cd: lload 2
      // ce: pop2
      // cf: pop2
      // d0: invokevirtual org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // d3: goto e3
      // d6: ldc2_w -3387934028136407180
      // d9: lload 2
      // da: pop2
      // db: pop2
      // dc: checkcast net/minecraft/class_151
      // df: invokestatic org/rusherhack/client/impl/Module_60D6F7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // e2: athrow
      // e3: pop
      // e4: return
   }

   @Override
   public void setToggled(boolean param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_60D6F7.a J
      // 003: ldc2_w 99988934886102
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 6905611419072622732
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_9EA2A6.ς ()I
      // 011: istore 4
      // 013: aload 0
      // 014: iload 1
      // 015: istore 0
      // 016: astore 1
      // 017: aload 1
      // 018: ldc2_w 6902052557104764889
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 021: iload 4
      // 023: ifeq 03a
      // 026: ifeq 19b
      // 029: goto 039
      // 02c: ldc2_w 6905947789232902233
      // 02f: lload 2
      // 030: pop2
      // 031: pop2
      // 032: checkcast net/minecraft/class_151
      // 035: invokestatic org/rusherhack/client/impl/Module_60D6F7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 038: athrow
      // 039: iload 0
      // 03a: ifne 19b
      // 03d: ldc2_w 6902452103031686760
      // 040: lload 2
      // 041: pop2
      // 042: pop2
      // 043: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 046: iload 4
      // 048: ifeq 090
      // 04b: goto 05b
      // 04e: ldc2_w 6905947789232902233
      // 051: lload 2
      // 052: pop2
      // 053: pop2
      // 054: checkcast net/minecraft/class_151
      // 057: invokestatic org/rusherhack/client/impl/Module_60D6F7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 05a: athrow
      // 05b: ldc2_w 6905017113564302652
      // 05e: lload 2
      // 05f: pop2
      // 060: pop2
      // 061: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 064: ifnull 09c
      // 067: goto 077
      // 06a: ldc2_w 6905947789232902233
      // 06d: lload 2
      // 06e: pop2
      // 06f: pop2
      // 070: checkcast net/minecraft/class_151
      // 073: invokestatic org/rusherhack/client/impl/Module_60D6F7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 076: athrow
      // 077: ldc2_w 6902452103031686760
      // 07a: lload 2
      // 07b: pop2
      // 07c: pop2
      // 07d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 080: goto 090
      // 083: ldc2_w 6905947789232902233
      // 086: lload 2
      // 087: pop2
      // 088: pop2
      // 089: checkcast net/minecraft/class_151
      // 08c: invokestatic org/rusherhack/client/impl/Module_60D6F7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 08f: athrow
      // 090: ldc2_w 6905541559866184227
      // 093: lload 2
      // 094: pop2
      // 095: pop2
      // 096: invokevirtual net/minecraft/class_310.method_1542 ()Z
      // 099: ifeq 0c2
      // 09c: aload 1
      // 09d: dup
      // 09e: ldc2_w 6902323648674913031
      // 0a1: lload 2
      // 0a2: pop2
      // 0a3: pop2
      // 0a4: getfield org/rusherhack/client/impl/Module_60D6F7.ǜ Ljava/util/Queue;
      // 0a7: ldc2_w 6905193395362051068
      // 0aa: lload 2
      // 0ab: pop2
      // 0ac: pop2
      // 0ad: invokeinterface java/util/Collection.clear ()V 1
      // 0b2: goto 19c
      // 0b5: ldc2_w 6905947789232902233
      // 0b8: lload 2
      // 0b9: pop2
      // 0ba: pop2
      // 0bb: checkcast net/minecraft/class_151
      // 0be: invokestatic org/rusherhack/client/impl/Module_60D6F7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c1: athrow
      // 0c2: aload 1
      // 0c3: ldc2_w 6902323648674913031
      // 0c6: lload 2
      // 0c7: pop2
      // 0c8: pop2
      // 0c9: getfield org/rusherhack/client/impl/Module_60D6F7.ǜ Ljava/util/Queue;
      // 0cc: ldc2_w 6905991666484421382
      // 0cf: lload 2
      // 0d0: pop2
      // 0d1: pop2
      // 0d2: invokeinterface java/util/Collection.isEmpty ()Z 1
      // 0d7: ifne 124
      // 0da: aload 1
      // 0db: ldc2_w 6902323648674913031
      // 0de: lload 2
      // 0df: pop2
      // 0e0: pop2
      // 0e1: getfield org/rusherhack/client/impl/Module_60D6F7.ǜ Ljava/util/Queue;
      // 0e4: ldc2_w 6901836568615366618
      // 0e7: lload 2
      // 0e8: pop2
      // 0e9: pop2
      // 0ea: invokeinterface java/util/Queue.poll ()Ljava/lang/Object; 1
      // 0ef: checkcast net/minecraft/class_2596
      // 0f2: ldc2_w 6906216123175652886
      // 0f5: lload 2
      // 0f6: pop2
      // 0f7: pop2
      // 0f8: checkcast net/minecraft/class_2596
      // 0fb: invokestatic org/rusherhack/client/impl/Module_425F2B.Ӳ (Lnet/minecraft/class_2596;)V
      // 0fe: aload 1
      // 0ff: iload 4
      // 101: ifeq 125
      // 104: goto 114
      // 107: ldc2_w 6905947789232902233
      // 10a: lload 2
      // 10b: pop2
      // 10c: pop2
      // 10d: checkcast net/minecraft/class_151
      // 110: invokestatic org/rusherhack/client/impl/Module_60D6F7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 113: athrow
      // 114: goto 0c3
      // 117: ldc2_w 6905947789232902233
      // 11a: lload 2
      // 11b: pop2
      // 11c: pop2
      // 11d: checkcast net/minecraft/class_151
      // 120: invokestatic org/rusherhack/client/impl/Module_60D6F7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 123: athrow
      // 124: aload 1
      // 125: iload 4
      // 127: ifeq 191
      // 12a: ldc2_w 6904934103698134132
      // 12d: lload 2
      // 12e: pop2
      // 12f: pop2
      // 130: getfield org/rusherhack/client/impl/Module_60D6F7.ռ Lnet/minecraft/class_745;
      // 133: ifnull 19b
      // 136: goto 146
      // 139: ldc2_w 6905947789232902233
      // 13c: lload 2
      // 13d: pop2
      // 13e: pop2
      // 13f: checkcast net/minecraft/class_151
      // 142: invokestatic org/rusherhack/client/impl/Module_60D6F7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 145: athrow
      // 146: ldc2_w 6902452103031686760
      // 149: lload 2
      // 14a: pop2
      // 14b: pop2
      // 14c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 14f: ldc2_w 6905017113564302652
      // 152: lload 2
      // 153: pop2
      // 154: pop2
      // 155: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 158: aload 1
      // 159: ldc2_w 6904934103698134132
      // 15c: lload 2
      // 15d: pop2
      // 15e: pop2
      // 15f: getfield org/rusherhack/client/impl/Module_60D6F7.ռ Lnet/minecraft/class_745;
      // 162: ldc2_w 6904614002960844390
      // 165: lload 2
      // 166: pop2
      // 167: pop2
      // 168: invokevirtual net/minecraft/class_1297.method_5628 ()I
      // 16b: ldc2_w 6902032156388988797
      // 16e: lload 2
      // 16f: pop2
      // 170: pop2
      // 171: getstatic net/minecraft/class_1297$class_5529.field_26999 Lnet/minecraft/class_1297$class_5529;
      // 174: ldc2_w 6905248991173321521
      // 177: lload 2
      // 178: pop2
      // 179: pop2
      // 17a: checkcast net/minecraft/class_1297$class_5529
      // 17d: invokevirtual net/minecraft/class_638.method_2945 (ILnet/minecraft/class_1297$class_5529;)V
      // 180: aload 1
      // 181: goto 191
      // 184: ldc2_w 6905947789232902233
      // 187: lload 2
      // 188: pop2
      // 189: pop2
      // 18a: checkcast net/minecraft/class_151
      // 18d: invokestatic org/rusherhack/client/impl/Module_60D6F7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 190: athrow
      // 191: aconst_null
      // 192: ldc2_w 6904934103698134132
      // 195: lload 2
      // 196: pop2
      // 197: pop2
      // 198: putfield org/rusherhack/client/impl/Module_60D6F7.ռ Lnet/minecraft/class_745;
      // 19b: aload 1
      // 19c: iload 0
      // 19d: invokespecial org/rusherhack/client/api/feature/module/ToggleableModule.setToggled (Z)V
      // 1a0: return
   }

   static {
      b();
      long var5 = a ^ 136939127792046L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var5 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)((int)(var5 << var8 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var14 = new String[6];
      int var12 = 0;
      String var11 = "7hËø$\u0002\u0085Ý\u0096\u0007\u0087^m\u001e®w@\u0010¥é\u0099\u0083èicù\fÂ0 ¤zçIØ@P°º\u0095{\"n.,ªì×6\u0096z\u008eo&p$Zó\u0017',:\u0093M¨h\u0001ÈpVkq\u007f\u001cÎ6\u0014\u0002\u0086TÓ\u0010$K\u000end\u008f \u009f´FwsQ°lô\u0018%\u008a\u0095éâ1®¨ôÁ\n\u008eåLÕ©r2Kåð:°¸";
      int var13 = "7hËø$\u0002\u0085Ý\u0096\u0007\u0087^m\u001e®w@\u0010¥é\u0099\u0083èicù\fÂ0 ¤zçIØ@P°º\u0095{\"n.,ªì×6\u0096z\u008eo&p$Zó\u0017',:\u0093M¨h\u0001ÈpVkq\u007f\u001cÎ6\u0014\u0002\u0086TÓ\u0010$K\u000end\u008f \u009f´FwsQ°lô\u0018%\u008a\u0095éâ1®¨ôÁ\n\u008eåLÕ©r2Kåð:°¸"
         .length();
      char var10 = 16;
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
                     c = new String[6];
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var5 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var5 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = -5815731912167534587L;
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

                  var11 = "o\u0006Ãª)\n\u0014\u001cr÷r\u009f\u008bÈ\u001a\u007f\u0094}¶bA£SÇ\u0092\u0090\u009c¸Ú[£BXïÐh[r\u009bê\u0095\u0086§{`´}©Ëê¡\u0085ÒN¤Õ$;>fó9ïÃÞ(cËAØ\u009f\u0087W¿H%\u0004\u0013['ª)\u0088¾²ý\u00adxü\u0013lù«ÂþøçÉ*÷àdÀ\u0099\u008eBÎFoô |\t\u0017d¨\u0005\u0011\u0018$\u0010";
                  var13 = "o\u0006Ãª)\n\u0014\u001cr÷r\u009f\u008bÈ\u001a\u007f\u0094}¶bA£SÇ\u0092\u0090\u009c¸Ú[£BXïÐh[r\u009bê\u0095\u0086§{`´}©Ëê¡\u0085ÒN¤Õ$;>fó9ïÃÞ(cËAØ\u009f\u0087W¿H%\u0004\u0013['ª)\u0088¾²ý\u00adxü\u0013lù«ÂþøçÉ*÷àdÀ\u0099\u008eBÎFoô |\t\u0017d¨\u0005\u0011\u0018$\u0010"
                     .length();
                  var10 = ' ';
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 8512;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_60D6F7", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_60D6F7" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 1 -> 59;
               case 2 -> 14;
               case 3 -> 55;
               case 4 -> 30;
               case 5 -> 10;
               case 6 -> 39;
               case 7 -> 53;
               case 8 -> 41;
               case 9 -> 2;
               case 10 -> 28;
               case 11 -> 37;
               case 12 -> 1;
               case 13 -> 33;
               case 14 -> 21;
               case 15 -> 25;
               case 16 -> 11;
               case 17 -> 18;
               case 18 -> 0;
               case 19 -> 5;
               case 20 -> 29;
               case 21 -> 24;
               case 22 -> 56;
               case 23 -> 58;
               case 24 -> 8;
               case 25 -> 50;
               case 26 -> 36;
               case 27 -> 22;
               case 28 -> 49;
               case 29 -> 15;
               case 30 -> 27;
               case 31 -> 42;
               case 32 -> 26;
               case 33 -> 35;
               case 34 -> 4;
               case 35 -> 47;
               case 36 -> 20;
               case 37 -> 17;
               case 38 -> 7;
               case 39 -> 60;
               case 40 -> 46;
               case 41 -> 3;
               case 42 -> 31;
               case 43 -> 51;
               case 44 -> 16;
               case 45 -> 34;
               case 46 -> 57;
               case 47 -> 52;
               case 48 -> 48;
               case 49 -> 32;
               case 50 -> 12;
               case 51 -> 63;
               case 52 -> 6;
               case 53 -> 45;
               case 54 -> 61;
               case 55 -> 62;
               case 56 -> 44;
               case 57 -> 54;
               case 58 -> 38;
               case 59 -> 13;
               case 60 -> 40;
               case 61 -> 9;
               case 62 -> 43;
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
      g[0] = "S&,`|)O<.<f=_?e-b5Y:?`g1L8eԭ";
      g[1] = "NDw]\u0018'ND`\u0001\u0014(T\u000f`\u001f\u0014=S~2FD";
      g[2] = "mFa v\u0010q\\c|l\u0004a_(mh\fgZr m\brX(Ϧ";
      g[3] = "\u001eY\u000e\u0000\f\u0014\u001eY\u0019\\\u0000\u001b\u0004\u0012\u0019B\u0000\u000e\u0003cI\u001fQ";
      g[4] = "@@|\u0001lx@@k]`wZ\u000bkC`b]z?\u001b7";
      g[5] = boolean.class;
      i[5] = "java/lang/Boolean";
      g[6] = "N&P\u0002%\fR<R^?\u0018B?\u0019O;\u0010D:C\u00026\tHzRZ2\u0017U'\u0019B2\rV;EGy<W1YX\u0007\u0018B?RX";
      g[7] = "\f\nHWsj\f\n_\u000b\u007fe\u0016A_\u0015\u007fp\u00110\u000eL'5";
      g[8] = "C\u001c]R!\u000f]\u0014G\u001dC\u0013Z\t";
      g[9] = "N\u0000b=`+E\u000fsr\u0001%N\u0004w(";
      g[10] = "\u001b_E>F~\u001b_RbJq\u0001\u0014R|Jd\u0006e\b!\u001f\"";
      g[11] = "\u0016x\u0011~9<\bp\u000b1F<\u0019l\u0002";
      g[12] = "^/e}\u0013\u0000B5g!\t\u0014R6,0\u000e\u0007Tsg%\u0004\u001bEsv*\u0011\u0010\u001f\u0018t6\u000f\u0001r<l0\u0004\u0019]<`?\u0004";
      g[13] = void.class;
      i[13] = "java/lang/Void";
      g[14] = "eI\u007f\tI!yS}US5iP6DW=oUl\tZ$c\u0015_KT6kWk";
      g[15] = "zYT_\u0000@fCV\u0003\u001aTv@\u001d\u0012\u001e\\pEG_\u001bXeG\u001dɩ";
      g[16] = int.class;
      i[16] = "java/lang/Integer";
      g[17] = "b,[\u0016#\u0002i#JYK\u0002g,Y";
      g[18] = float.class;
      i[18] = "java/lang/Float";
      g[19] = "_1\u0003V%\u001eC+\u0001\n?\nS(J\u001b8\u0019Um\u0007\u0017:\u0006Q-\u0000V\u0014\u0004].\u0005\u00163>D*\b\u000b";
      g[20] = "S\u001c[6\n^X\u0013JywFK\u0014C0";
      g[21] = "b?N#Ad~%L\u007f[pn&\u0007n\\chc\\yZ}~czyAxc*|yZ}~";
      g[22] = "!%P\u0004R\u0006=?RXH\u0012-<\u0019IL\u001a+9C\u0004A\u0003'yQOA\u0007;%R\u0004M\u001c*\"[O\u000e>!3BFE";
      g[23] = "\u0012E2a5\u0000;|.{7\\!h>x|M&{8=!K=}4}5\u0000\u001al)g;@.2";
      g[24] = "q+/&zWm1-z`C}2fkgP{w;m|Vw7/&FWs;-z[Gj-!fo";
      g[25] = "\b@_fW4\u0014Z]:M \u0004Y\u0016+I(\u0002\\LfD1\u000e\u001c^-D5\u0012@]fH.\u0003GT-\u000b\f\bVM$@\u0002\u0006F]/J3\u001e";
      g[26] = "U4`>c\u000fI.bby\u001bY-)s~\b_htue\u000eS(`>B\u001fN2n~v";
      g[27] = "hRma\u000e\ftHo=\u0014\u0018dK$,\u0013\u000bb\u000e\u007f;\u0015\u0015t\u000e^&\u0011\u001cu";
      g[28] = double.class;
      i[28] = "java/lang/Double";
      g[29] = "\u0013U;F:!\u000fO9\u001a 5\u001fLr\u000b$=\u0019I(F)$\u0015\t:\r) \tU9F%;\u0018R0\rf\u0000\u0013@;\u0004-5\u001eK9%'0\tK9";
      g[30] = long.class;
      i[30] = "java/lang/Long";
      g[31] = "3|\u00135\u000fy3|\u0004i\u0003v)7\u0004w\u0003c.FP/W";
      g[32] = "@{\u0004+ej@{\u0013wieZ0\u0013iip]AF60";
      g[33] = "6_y\u0014%p6_nH)\u007f,\u0014nV)j+e<\bq.";
      g[34] = "$\u000e|\tG\u0014$\u000ekUK\u001b>EkKK\u000e949\u0015\u0013Jn\bdFY\u000e\u0015^=\u0015\u0013";
      g[35] = "0'\u0016\u0011h\u0010+x\u001b\u0010\u0014\u00139;\u0018Ox!iwC\u0018\u0014\u001c.x\nEq\u0016+&\b(%\u0015;6\u001aCp\u0016k|x";
      g[36] = "p$)&K_+jt6rϋIc0>\rVy8~c\u001d";
      g[37] = "}\"x\r\"\u000e<\"k\u000e\\\u000e&(n\u001d\u000bYx\u007f6qg\n}~n\u000e,\u000b*<";
      g[38] = "e\u001cM~I]=\u0015\u0006s+\ni\u0004cuO\u0018ix\u0003e@\u0015`\u001cAsNX\u0004";
      g[39] = "\"-\u007fmeri,(/\u0001ht;%1mZ$w}k\u00011 (;/o=#69V";
      g[40] = "(V\u00072jG3\t\n3\u0016D!J\tlzvq\bS;\u0016K6\t\u001bfsA3W\u0019\u000b";
      g[41] = "c\u001a_]2+/\u0010\u001d\u001b^;2\u0000z\r572\u0000\"Y<9.\u0016\\\u00183=2|";
      g[42] = "1 >a~s.zp}\u001bd:bujw\u001c0 >g+{b%?{\u001b jvp~u,ihr\u0007";
      g[43] = "\u0003n_J3n\u000ez\\\u0010TĔjkIK&=\u000faL\u0015$P";
      g[44] = "m\u000f\bs\u0012\u000b,\u0000\fox\u0010=\u0011\u0005e\u0014\"nP]2@uo\u0001\f:\u001eL-\u001cY<x";
      g[45] = "\u007f'WQ\u0017\ny!\u0003jԙr'~\u0000S\u0011\u0014<!\rR";
      g[46] = "|S/Yp#=S<Z\u000e#'Y9IYtx\u0004b%k0)\u0004>B|&yK";
      g[47] = "\u007fv[TFqh`\u000b\u001b%swwT\u0003IA'0\u0004[\u0018\u0016|3E\tFus3H\r%'ydE\u0006Nrz4\u000fd";
      g[48] = "ZgNM{`\u0007e\u0003@Bu\u0001oW\u0007B/\u0006mO\u001f)z\u0005=\u0005}";
      g[49] = "\u0003\u0019C\u001c5!\u0014\u000f\u0013SV#\u000b\u0018LK:\u0011\\U\u0010\u0011V,\u001c[^A3&\u0019\u0005\\,1{\u0017ZAHiv]\r,\u001d5)\u0017\u0006GH6y]d";
      g[50] = "\u000eB\u001f+Fe\u000eJ[!v}\rG\u0006?\nj\u001as\n8\nf\u0006G\u001cD\u00199\u0010V\n~\u0007y\u001eFgu\u0015h\u0011J\f \u00168[(";
      g[51] = "FR\u00144\u0015\u0006Y\bZ(p\u0006I\u0017x3\u0015\u0004$\u000f\u001b,\u0012\rI\u0019M2\u0017i";
      g[52] = "Z\u000fD~MOZ\u0010\u0011x(^\u0007\u0001j|NN\u0007\u0019ExD%VDNkQKZGPi(\u0014\t\u0012PwCA\nB\u001a\u0015";
      g[53] = "u~(o`\u00104~;l\u001e\u001b\"e:tr)v$f)\u001eBvv$jpNuh&\u0013";
      g[54] = "/:\u001b\u0003@\u0013\".\u0018Y'ϧF?\r\u0002U@#5\b\\W-";
      g[55] = "VIY\u001d\u001ftPO\r&ә\fVIY\u001d\u001ftPO\r";
      g[56] = "m\u001c38D\u0007rF}$!\u0012b^n\"!YlJr<J\fo\u001a8^";
      g[57] = "\u0016WC}^9F\u0007Qo=\u00052~lKg]\u0016WC}^9F\u0007Qo";
      g[58] = "\n\u000bYf\u0015a\u0007\u001bW'r.\b\u0002M{5>a\r@,\u0014j\u0010]W/\u0000P\n\u000bYf\u0015a\u0007\u001bW'r";
      g[59] = "\u0018\u0014m\u0005~\u001e\u001e\u00129>mf\\B&\u0002y\u0016FW(>|\tV\u0011)Nf\u001cX-";
      g[60] = "\u0001[U}F*\\Y\u0018p\u007f5Es@5\u0003%>\u0002\u001c\"\u0001-P\u000e\u001f<\u0003T";
      g[61] = "%k\u0017zT})z\u001e8,-\u007fs\u000e+M c\u0015L;G6|q\u000e-I{\u0018)K-R?v%H3PF";
      g[62] = "\u0007\u0004#fpo\u000e\u0002}c\u0000)k\r0bdfS])bd\u0005\u0007\u0011={c=W\b={\u0000";
      g[63] = "&6qKL\u0010}x,[uӚ\u001futY\u0004Ja4{]\u0018 .+yE\u0017K{()\u000fu";
      g[64] = "CZ\\\u0010\b-\u001eX\u0011\u001d1+\u001b[H \u000f*\u0017OHDM<\u0019\u0002,";
      g[65] = "x%\u00180Y\fv~Lm?D\u0015/S)[\u000b-\u007fJ)[hy3^0\\P)*^0?";
      g[66] = "\u001ffpH\u0017e\u0000:u\bu\u007f\u001b8`Q\u0018\u0003M4`D\u0017h\u001870\u000eu";
      g[67] = "EC>8\u0001\u0014\u001dNtol\u001eC\u0013+j;J\u001cO~7l\u0017\u001f\u000fqk\bO\u0012E&";
      g[68] = "W \u000f\u0016\r6H|\nVo1OM\u0017\u0004\u00004Y}pWV?Jh\u001e[U!H\u0011";
      g[69] = "\b$]zgIU&\u0010w^^[--t'\\G%I61R\nA\u0011s1IN/\u001dp/K7";
      g[70] = "sDO~PZ(\n\u0012niѣJ\u0007VdQ\u0012q\u000bGm\u0013";
      g[71] = "I\u001aLo9QO\u001c\u0018TƗ)JF\u0005dzW\u0017DHi";
      g[72] = "N\u007f-|s\u0015Co#=\u0014JAu-pJMAo)\f\u007fT\u001ft~}/C\u001c`D";
      g[73] = "(Y{/AT$Jn3;]r#+2IDgMj2ZG";
      g[74] = "a/\u001dr[~g)IIҶ\u00062iY [|l/C1";
      g[75] = "Z\u0006\u0013.iL\\\u0000G\u0015÷4\u0004\u0006\u001asv[\u001b\\To";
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
               var12 = D(683722107826781L, 0L);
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
               var23 = D(683722107826781L, 0L);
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
               var23 = D(683722107826781L, 0L);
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
         if (var8 != 'S' && var8 != 'z' && var8 != 'H' && var8 != 227) {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 198) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 216) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'S') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'z') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'H') {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_60D6F7" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
