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
import net.minecraft.class_20;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.render.EventRender2D;
import org.rusherhack.client.api.events.render.EventRenderBlockEntity;
import org.rusherhack.client.api.events.render.EventRenderEntity;
import org.rusherhack.client.api.events.render.EventRenderEntity$Armor;
import org.rusherhack.client.api.events.render.EventRenderEntity$ItemFrameParts;
import org.rusherhack.client.api.events.render.EventRenderEntity$ItemFrameParts$Part;
import org.rusherhack.client.api.events.render.EventRenderScreen$Background;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.events.game.C_DAC10A;
import org.rusherhack.client.impl.events.game.render.C_6D9C63;
import org.rusherhack.client.impl.events.game.render.C_763167;
import org.rusherhack.client.impl.events.game.render.C_78B05A;
import org.rusherhack.client.impl.events.game.render.C_7CAB7A;
import org.rusherhack.client.impl.events.game.render.C_B63244;
import org.rusherhack.client.impl.events.game.render.C_C4FD03;
import org.rusherhack.client.impl.events.game.render.C_E4FEAC;
import org.rusherhack.client.impl.events.game.render.C_EECB6D;
import org.rusherhack.client.impl.events.game.render.EventRenderFog;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NullSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

public final class Module_6562B6 extends ToggleableModule {
   private final BooleanSetting Ѫ;
   private final BooleanSetting ɵ;
   private double ΰ;
   private final BooleanSetting ϲ;
   private final BooleanSetting Ѝ;
   private final NullSetting Ռ;
   private double ʡ;
   private final BooleanSetting Ϧ;
   private final NumberSetting<Float> Ƀ;
   private final BooleanSetting Ւ;
   private final BooleanSetting Ġ;
   private final BooleanSetting Ǒ;
   private final NumberSetting<Integer> ŋ;
   private int b;
   private final BooleanSetting G;
   private final BooleanSetting ɑ;
   private final NullSetting ŏ;
   private final BooleanSetting Ί;
   private final BooleanSetting Օ;
   private final BooleanSetting Ƒ;
   private final BooleanSetting ű;
   public static Module_6562B6 Ƥ;
   private final BooleanSetting ʆ;
   private final BooleanSetting Ϥ;
   private final BooleanSetting ǝ;
   private final BooleanSetting Р;
   private final NumberSetting<Float> ӛ;
   private final BooleanSetting ү;
   private final NullSetting Ʒ;
   private final BooleanSetting ϖ;
   private final BooleanSetting ϴ;
   private final BooleanSetting ժ;
   private final BooleanSetting Ɗ;
   private final NullSetting β;
   private double Ή;
   private final NumberSetting<Integer> â;
   private final BooleanSetting ο;
   private final BooleanSetting ǹ;
   private final BooleanSetting ċ;
   private final BooleanSetting ɒ;
   private final NullSetting ƹ;
   private final BooleanSetting ќ;
   private final BooleanSetting ҩ;
   private final BooleanSetting Ι;
   private final BooleanSetting խ;
   private final BooleanSetting Ϸ;
   private final Setting<Integer> ˠ;
   private final BooleanSetting ɰ;
   private final BooleanSetting ս;
   public final BooleanSetting ϳ;
   private final BooleanSetting Ҋ;
   private final BooleanSetting Ի;
   private final BooleanSetting ɿ;
   private final BooleanSetting ǉ;
   private final BooleanSetting Ū;
   private final BooleanSetting Վ;
   private static final long a = C_D10D50.a(-844146149918553947L, 4725632886467155053L, MethodHandles.lookup().lookupClass()).a(47703935737692L);
   private static final String[] c;
   private static final String[] e;
   private static final Map f = new HashMap(13);
   private static final long[] g;
   private static final Integer[] i;
   private static final Map j;
   private static final Object[] k = new Object[177];
   private static final String[] l = new String[177];

   @Subscribe
   private void ϝ(EventRenderEntity$Armor var1) {
      long var2 = a ^ 65994880819750L;
      EventRenderEntity$Armor var5 = var1;
      Module_6562B6 var6 = this;

      try {
         long var8 = -7985011197733296236L;
         var8 = -7987178482598970970L;
         Boolean var7 = (Boolean)var6.G.getValue();
         var8 = -7986291609255234932L;
         if (var7) {
            int var11 = 3 >> 1;
            int var10003 = 3 >> 1;
            long var10002 = -7987835864410583432L;
            var5.setCancelled((boolean)var11);
         }
      } catch (class_151 var4) {
         long var10001 = -7993713991413318842L;
         throw a(var4);
      }
   }

   public void Ϛ(CallbackInfo var1) {
      long var2 = a ^ 113979411494025L;
      CallbackInfo var5 = var1;
      Module_6562B6 var6 = this;

      try {
         long var8 = 5154699930631632750L;
         var8 = 5154524601395687177L;
         Boolean var7 = (Boolean)var6.ɒ.getValue();
         var8 = 5153707543030162467L;
         if (var7) {
            e<"C">(var5, 5159509874844833124L, var2);
         }
      } catch (class_151 var4) {
         long var10001 = 5170067322635152873L;
         throw a(var4);
      }
   }

   @Subscribe
   private void Ԉ(C_7CAB7A var1) {
      long var2 = a ^ 132443641291104L;
      C_7CAB7A var5 = var1;
      Module_6562B6 var6 = this;

      try {
         long var8 = 1322212285486735270L;
         var8 = 1324501452593822432L;
         Boolean var7 = (Boolean)var6.Ū.getValue();
         var8 = 1327640951995511242L;
         if (var7) {
            int var11 = 3 & 5;
            int var10003 = 3 & 5;
            long var10002 = 1325120328903560510L;
            var5.setCancelled((boolean)var11);
         }
      } catch (class_151 var4) {
         long var10001 = 1321484382596347904L;
         throw a(var4);
      }
   }

   @Subscribe
   private void Ҡ(C_C4FD03 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_6562B6.a J
      // 003: ldc2_w 102608656771107
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -7271109062380523824
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_1796C2.Շ ()Ljava/lang/String;
      // 011: astore 4
      // 013: aload 0
      // 014: astore 5
      // 016: ldc2_w -7264855775617786380
      // 019: lload 2
      // 01a: pop2
      // 01b: pop2
      // 01c: getstatic org/rusherhack/client/impl/C_50DCBA.Ù [I
      // 01f: aload 4
      // 021: ifnull 147
      // 024: aload 1
      // 025: ldc2_w -7268290737209519117
      // 028: lload 2
      // 029: pop2
      // 02a: pop2
      // 02b: invokevirtual org/rusherhack/client/impl/events/game/render/C_C4FD03.Ӏ ()Lorg/rusherhack/client/impl/events/game/render/Enum_9629E1;
      // 02e: ldc2_w -7267511018493436235
      // 031: lload 2
      // 032: pop2
      // 033: pop2
      // 034: invokevirtual java/lang/Enum.ordinal ()I
      // 037: iaload
      // 038: tableswitch 251 1 6 53 53 93 128 163 216
      // 060: ldc2_w -7271626550328872637
      // 063: lload 2
      // 064: pop2
      // 065: pop2
      // 066: checkcast net/minecraft/class_151
      // 069: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 06c: athrow
      // 06d: bipush 0
      // 06e: goto 07e
      // 071: ldc2_w -7271626550328872637
      // 074: lload 2
      // 075: pop2
      // 076: pop2
      // 077: checkcast net/minecraft/class_151
      // 07a: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 07d: athrow
      // 07e: bipush 0
      // 07f: ifne 100
      // 082: bipush 1
      // 083: dup
      // 084: pop2
      // 085: goto 153
      // 088: ldc2_w -7271626550328872637
      // 08b: lload 2
      // 08c: pop2
      // 08d: pop2
      // 08e: checkcast net/minecraft/class_151
      // 091: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 094: athrow
      // 095: aload 5
      // 097: ldc2_w -7271162752225006896
      // 09a: lload 2
      // 09b: pop2
      // 09c: pop2
      // 09d: getfield org/rusherhack/client/impl/Module_6562B6.Ϸ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0a0: ldc2_w -7268046551833939037
      // 0a3: lload 2
      // 0a4: pop2
      // 0a5: pop2
      // 0a6: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0a9: checkcast java/lang/Boolean
      // 0ac: ldc2_w -7264412508443854711
      // 0af: lload 2
      // 0b0: pop2
      // 0b1: pop2
      // 0b2: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0b5: goto 153
      // 0b8: aload 5
      // 0ba: ldc2_w -7268964861082261881
      // 0bd: lload 2
      // 0be: pop2
      // 0bf: pop2
      // 0c0: getfield org/rusherhack/client/impl/Module_6562B6.ү Lorg/rusherhack/core/setting/BooleanSetting;
      // 0c3: ldc2_w -7268046551833939037
      // 0c6: lload 2
      // 0c7: pop2
      // 0c8: pop2
      // 0c9: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0cc: checkcast java/lang/Boolean
      // 0cf: ldc2_w -7264412508443854711
      // 0d2: lload 2
      // 0d3: pop2
      // 0d4: pop2
      // 0d5: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0d8: goto 153
      // 0db: aload 5
      // 0dd: ldc2_w -7269067378778934026
      // 0e0: lload 2
      // 0e1: pop2
      // 0e2: pop2
      // 0e3: getfield org/rusherhack/client/impl/Module_6562B6.ϴ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0e6: ldc2_w -7268046551833939037
      // 0e9: lload 2
      // 0ea: pop2
      // 0eb: pop2
      // 0ec: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0ef: checkcast java/lang/Boolean
      // 0f2: ldc2_w -7264412508443854711
      // 0f5: lload 2
      // 0f6: pop2
      // 0f7: pop2
      // 0f8: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0fb: aload 4
      // 0fd: ifnonnull 153
      // 100: goto 07e
      // 103: ldc2_w -7271626550328872637
      // 106: lload 2
      // 107: pop2
      // 108: pop2
      // 109: checkcast net/minecraft/class_151
      // 10c: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 10f: athrow
      // 110: aload 5
      // 112: ldc2_w -7270293866053117419
      // 115: lload 2
      // 116: pop2
      // 117: pop2
      // 118: getfield org/rusherhack/client/impl/Module_6562B6.ɑ Lorg/rusherhack/core/setting/BooleanSetting;
      // 11b: ldc2_w -7268046551833939037
      // 11e: lload 2
      // 11f: pop2
      // 120: pop2
      // 121: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 124: checkcast java/lang/Boolean
      // 127: ldc2_w -7264412508443854711
      // 12a: lload 2
      // 12b: pop2
      // 12c: pop2
      // 12d: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 130: goto 153
      // 133: aload 5
      // 135: ldc2_w -7264617938706134947
      // 138: lload 2
      // 139: pop2
      // 13a: pop2
      // 13b: getfield org/rusherhack/client/impl/Module_6562B6.ǉ Lorg/rusherhack/core/setting/BooleanSetting;
      // 13e: ldc2_w -7268046551833939037
      // 141: lload 2
      // 142: pop2
      // 143: pop2
      // 144: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 147: checkcast java/lang/Boolean
      // 14a: ldc2_w -7264412508443854711
      // 14d: lload 2
      // 14e: pop2
      // 14f: pop2
      // 150: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 153: istore 0
      // 154: iload 0
      // 155: ifeq 178
      // 158: aload 1
      // 159: bipush 3
      // 15a: bipush 5
      // 15b: iand
      // 15c: dup
      // 15d: dup
      // 15e: pop2
      // 15f: ldc2_w -7268562624948042627
      // 162: lload 2
      // 163: pop2
      // 164: pop2
      // 165: invokevirtual org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // 168: goto 178
      // 16b: ldc2_w -7271626550328872637
      // 16e: lload 2
      // 16f: pop2
      // 170: pop2
      // 171: checkcast net/minecraft/class_151
      // 174: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 177: athrow
      // 178: return
   }

   @Subscribe
   private void Θ(C_EECB6D var1) {
      long var2 = a ^ 41816786514225L;
      C_EECB6D var5 = var1;
      Module_6562B6 var6 = this;

      try {
         long var8 = -9075622005504465236L;
         var8 = -9065520162788971855L;
         Boolean var7 = (Boolean)var6.ʆ.getValue();
         var8 = -9061836093427441253L;
         if (var7) {
            int var11 = 3 >> 1;
            int var10003 = 3 >> 1;
            long var10002 = -9065012023569965713L;
            var5.setCancelled((boolean)var11);
         }
      } catch (class_151 var4) {
         long var10001 = -9077139774935652271L;
         throw a(var4);
      }
   }

   @Subscribe
   private void ѝ(C_78B05A var1) {
      long var2 = a ^ 13903227946896L;
      C_78B05A var5 = var1;
      Module_6562B6 var6 = this;

      try {
         long var8 = -5432463267311130716L;
         var8 = -5435308341795464176L;
         Boolean var7 = (Boolean)var6.Ι.getValue();
         var8 = -5432239758494165190L;
         if (var7) {
            int var11 = 3 >> 1;
            int var10003 = 3 >> 1;
            long var10002 = -5434805458609787954L;
            var5.setCancelled((boolean)var11);
         }
      } catch (class_151 var4) {
         long var10001 = -5429458947626623248L;
         throw a(var4);
      }
   }

   @Subscribe
   private void Ќ(EventRenderEntity param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_6562B6.a J
      // 003: ldc2_w 125595279679839
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -3284254714285185108
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_1796C2.Շ ()Ljava/lang/String;
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 0
      // 018: ldc2_w -3289038031402115853
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: invokevirtual org/rusherhack/client/api/events/render/EventRenderEntity.getEntity ()Lnet/minecraft/class_1297;
      // 021: dup
      // 022: astore 5
      // 024: instanceof net/minecraft/class_1533
      // 027: aload 4
      // 029: ifnull 18a
      // 02c: ifeq 185
      // 02f: goto 03f
      // 032: ldc2_w -3284864354631583681
      // 035: lload 2
      // 036: pop2
      // 037: pop2
      // 038: checkcast net/minecraft/class_151
      // 03b: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 03e: athrow
      // 03f: aload 1
      // 040: ldc2_w -3286403790515528300
      // 043: lload 2
      // 044: pop2
      // 045: pop2
      // 046: getfield org/rusherhack/client/impl/Module_6562B6.ս Lorg/rusherhack/core/setting/BooleanSetting;
      // 049: ldc2_w -3288022164281672993
      // 04c: lload 2
      // 04d: pop2
      // 04e: pop2
      // 04f: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 052: checkcast java/lang/Boolean
      // 055: ldc2_w -3291093216920407563
      // 058: lload 2
      // 059: pop2
      // 05a: pop2
      // 05b: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 05e: aload 4
      // 060: ifnull 0b5
      // 063: goto 073
      // 066: ldc2_w -3284864354631583681
      // 069: lload 2
      // 06a: pop2
      // 06b: pop2
      // 06c: checkcast net/minecraft/class_151
      // 06f: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 072: athrow
      // 073: ifeq 4d8
      // 076: goto 086
      // 079: ldc2_w -3284864354631583681
      // 07c: lload 2
      // 07d: pop2
      // 07e: pop2
      // 07f: checkcast net/minecraft/class_151
      // 082: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 085: athrow
      // 086: aload 1
      // 087: ldc2_w -3287105868190822757
      // 08a: lload 2
      // 08b: pop2
      // 08c: pop2
      // 08d: getfield org/rusherhack/client/impl/Module_6562B6.ο Lorg/rusherhack/core/setting/BooleanSetting;
      // 090: ldc2_w -3288022164281672993
      // 093: lload 2
      // 094: pop2
      // 095: pop2
      // 096: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 099: checkcast java/lang/Boolean
      // 09c: ldc2_w -3291093216920407563
      // 09f: lload 2
      // 0a0: pop2
      // 0a1: pop2
      // 0a2: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0a5: goto 0b5
      // 0a8: ldc2_w -3284864354631583681
      // 0ab: lload 2
      // 0ac: pop2
      // 0ad: pop2
      // 0ae: checkcast net/minecraft/class_151
      // 0b1: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b4: athrow
      // 0b5: aload 4
      // 0b7: ifnull 164
      // 0ba: ifeq 114
      // 0bd: goto 0cd
      // 0c0: ldc2_w -3284864354631583681
      // 0c3: lload 2
      // 0c4: pop2
      // 0c5: pop2
      // 0c6: checkcast net/minecraft/class_151
      // 0c9: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0cc: athrow
      // 0cd: aload 1
      // 0ce: ldc2_w -3287790078298138789
      // 0d1: lload 2
      // 0d2: pop2
      // 0d3: pop2
      // 0d4: getfield org/rusherhack/client/impl/Module_6562B6.ǹ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0d7: ldc2_w -3288022164281672993
      // 0da: lload 2
      // 0db: pop2
      // 0dc: pop2
      // 0dd: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0e0: checkcast java/lang/Boolean
      // 0e3: ldc2_w -3291093216920407563
      // 0e6: lload 2
      // 0e7: pop2
      // 0e8: pop2
      // 0e9: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0ec: aload 4
      // 0ee: ifnull 164
      // 0f1: goto 101
      // 0f4: ldc2_w -3284864354631583681
      // 0f7: lload 2
      // 0f8: pop2
      // 0f9: pop2
      // 0fa: checkcast net/minecraft/class_151
      // 0fd: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 100: athrow
      // 101: ifne 167
      // 104: goto 114
      // 107: ldc2_w -3284864354631583681
      // 10a: lload 2
      // 10b: pop2
      // 10c: pop2
      // 10d: checkcast net/minecraft/class_151
      // 110: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 113: athrow
      // 114: ldc2_w -3285197635737820433
      // 117: lload 2
      // 118: pop2
      // 119: pop2
      // 11a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 11d: ldc2_w -3286213659710907282
      // 120: lload 2
      // 121: pop2
      // 122: pop2
      // 123: invokevirtual net/minecraft/class_310.method_1560 ()Lnet/minecraft/class_1297;
      // 126: aload 5
      // 128: ldc2_w -3284497128829967275
      // 12b: lload 2
      // 12c: pop2
      // 12d: pop2
      // 12e: checkcast net/minecraft/class_1297
      // 131: invokevirtual net/minecraft/class_1297.method_5739 (Lnet/minecraft/class_1297;)F
      // 134: aload 1
      // 135: ldc2_w -3287523721677355803
      // 138: lload 2
      // 139: pop2
      // 13a: pop2
      // 13b: getfield org/rusherhack/client/impl/Module_6562B6.Ƀ Lorg/rusherhack/core/setting/NumberSetting;
      // 13e: ldc2_w -3288022164281672993
      // 141: lload 2
      // 142: pop2
      // 143: pop2
      // 144: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 147: checkcast java/lang/Float
      // 14a: ldc2_w -3287445050153701772
      // 14d: lload 2
      // 14e: pop2
      // 14f: pop2
      // 150: invokevirtual java/lang/Float.floatValue ()F
      // 153: fcmpl
      // 154: goto 164
      // 157: ldc2_w -3284864354631583681
      // 15a: lload 2
      // 15b: pop2
      // 15c: pop2
      // 15d: checkcast net/minecraft/class_151
      // 160: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 163: athrow
      // 164: iflt 4d8
      // 167: aload 0
      // 168: bipush 2
      // 169: bipush 3
      // 16a: ixor
      // 16b: dup
      // 16c: dup
      // 16d: pop2
      // 16e: ldc2_w -3288525318049706751
      // 171: lload 2
      // 172: pop2
      // 173: pop2
      // 174: invokevirtual org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // 177: return
      // 178: ldc2_w -3284864354631583681
      // 17b: lload 2
      // 17c: pop2
      // 17d: pop2
      // 17e: checkcast net/minecraft/class_151
      // 181: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 184: athrow
      // 185: aload 5
      // 187: instanceof net/minecraft/class_1540
      // 18a: aload 4
      // 18c: ifnull 1fe
      // 18f: ifne 1cf
      // 192: goto 1a2
      // 195: ldc2_w -3284864354631583681
      // 198: lload 2
      // 199: pop2
      // 19a: pop2
      // 19b: checkcast net/minecraft/class_151
      // 19e: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1a1: athrow
      // 1a2: aload 5
      // 1a4: instanceof net/minecraft/class_1541
      // 1a7: aload 4
      // 1a9: ifnull 224
      // 1ac: goto 1bc
      // 1af: ldc2_w -3284864354631583681
      // 1b2: lload 2
      // 1b3: pop2
      // 1b4: pop2
      // 1b5: checkcast net/minecraft/class_151
      // 1b8: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1bb: athrow
      // 1bc: ifeq 21f
      // 1bf: goto 1cf
      // 1c2: ldc2_w -3284864354631583681
      // 1c5: lload 2
      // 1c6: pop2
      // 1c7: pop2
      // 1c8: checkcast net/minecraft/class_151
      // 1cb: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1ce: athrow
      // 1cf: aload 1
      // 1d0: ldc2_w -3290240825239665877
      // 1d3: lload 2
      // 1d4: pop2
      // 1d5: pop2
      // 1d6: getfield org/rusherhack/client/impl/Module_6562B6.Ի Lorg/rusherhack/core/setting/BooleanSetting;
      // 1d9: ldc2_w -3288022164281672993
      // 1dc: lload 2
      // 1dd: pop2
      // 1de: pop2
      // 1df: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1e2: checkcast java/lang/Boolean
      // 1e5: ldc2_w -3291093216920407563
      // 1e8: lload 2
      // 1e9: pop2
      // 1ea: pop2
      // 1eb: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 1ee: goto 1fe
      // 1f1: ldc2_w -3284864354631583681
      // 1f4: lload 2
      // 1f5: pop2
      // 1f6: pop2
      // 1f7: checkcast net/minecraft/class_151
      // 1fa: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1fd: athrow
      // 1fe: ifeq 4d8
      // 201: aload 0
      // 202: bipush 3
      // 203: bipush 1
      // 204: ishr
      // 205: dup
      // 206: dup
      // 207: pop2
      // 208: ldc2_w -3288525318049706751
      // 20b: lload 2
      // 20c: pop2
      // 20d: pop2
      // 20e: invokevirtual org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // 211: return
      // 212: ldc2_w -3284864354631583681
      // 215: lload 2
      // 216: pop2
      // 217: pop2
      // 218: checkcast net/minecraft/class_151
      // 21b: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 21e: athrow
      // 21f: aload 5
      // 221: instanceof net/minecraft/class_1542
      // 224: aload 4
      // 226: ifnull 2ab
      // 229: ifeq 28c
      // 22c: goto 23c
      // 22f: ldc2_w -3284864354631583681
      // 232: lload 2
      // 233: pop2
      // 234: pop2
      // 235: checkcast net/minecraft/class_151
      // 238: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 23b: athrow
      // 23c: aload 1
      // 23d: ldc2_w -3293034093766576208
      // 240: lload 2
      // 241: pop2
      // 242: pop2
      // 243: getfield org/rusherhack/client/impl/Module_6562B6.Օ Lorg/rusherhack/core/setting/BooleanSetting;
      // 246: ldc2_w -3288022164281672993
      // 249: lload 2
      // 24a: pop2
      // 24b: pop2
      // 24c: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 24f: checkcast java/lang/Boolean
      // 252: ldc2_w -3291093216920407563
      // 255: lload 2
      // 256: pop2
      // 257: pop2
      // 258: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 25b: ifeq 4d8
      // 25e: goto 26e
      // 261: ldc2_w -3284864354631583681
      // 264: lload 2
      // 265: pop2
      // 266: pop2
      // 267: checkcast net/minecraft/class_151
      // 26a: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 26d: athrow
      // 26e: aload 0
      // 26f: bipush 2
      // 270: bipush 3
      // 271: ixor
      // 272: dup
      // 273: dup
      // 274: pop2
      // 275: ldc2_w -3288525318049706751
      // 278: lload 2
      // 279: pop2
      // 27a: pop2
      // 27b: invokevirtual org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // 27e: return
      // 27f: ldc2_w -3284864354631583681
      // 282: lload 2
      // 283: pop2
      // 284: pop2
      // 285: checkcast net/minecraft/class_151
      // 288: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 28b: athrow
      // 28c: aload 1
      // 28d: ldc2_w -3290137375967380773
      // 290: lload 2
      // 291: pop2
      // 292: pop2
      // 293: getfield org/rusherhack/client/impl/Module_6562B6.ű Lorg/rusherhack/core/setting/BooleanSetting;
      // 296: ldc2_w -3288022164281672993
      // 299: lload 2
      // 29a: pop2
      // 29b: pop2
      // 29c: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 29f: checkcast java/lang/Boolean
      // 2a2: ldc2_w -3291093216920407563
      // 2a5: lload 2
      // 2a6: pop2
      // 2a7: pop2
      // 2a8: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 2ab: aload 4
      // 2ad: ifnull 37f
      // 2b0: ifeq 37a
      // 2b3: goto 2c3
      // 2b6: ldc2_w -3284864354631583681
      // 2b9: lload 2
      // 2ba: pop2
      // 2bb: pop2
      // 2bc: checkcast net/minecraft/class_151
      // 2bf: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2c2: athrow
      // 2c3: ldc2_w -3285197635737820433
      // 2c6: lload 2
      // 2c7: pop2
      // 2c8: pop2
      // 2c9: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2cc: ldc2_w -3285484369176484836
      // 2cf: lload 2
      // 2d0: pop2
      // 2d1: pop2
      // 2d2: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 2d5: ldc2_w -3287763730201724082
      // 2d8: lload 2
      // 2d9: pop2
      // 2da: pop2
      // 2db: invokevirtual net/minecraft/class_1297.method_5854 ()Lnet/minecraft/class_1297;
      // 2de: aload 4
      // 2e0: ifnull 37c
      // 2e3: goto 2f3
      // 2e6: ldc2_w -3284864354631583681
      // 2e9: lload 2
      // 2ea: pop2
      // 2eb: pop2
      // 2ec: checkcast net/minecraft/class_151
      // 2ef: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2f2: athrow
      // 2f3: ifnull 37a
      // 2f6: goto 306
      // 2f9: ldc2_w -3284864354631583681
      // 2fc: lload 2
      // 2fd: pop2
      // 2fe: pop2
      // 2ff: checkcast net/minecraft/class_151
      // 302: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 305: athrow
      // 306: aload 0
      // 307: ldc2_w -3289038031402115853
      // 30a: lload 2
      // 30b: pop2
      // 30c: pop2
      // 30d: invokevirtual org/rusherhack/client/api/events/render/EventRenderEntity.getEntity ()Lnet/minecraft/class_1297;
      // 310: ldc2_w -3285197635737820433
      // 313: lload 2
      // 314: pop2
      // 315: pop2
      // 316: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 319: ldc2_w -3285484369176484836
      // 31c: lload 2
      // 31d: pop2
      // 31e: pop2
      // 31f: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 322: ldc2_w -3287763730201724082
      // 325: lload 2
      // 326: pop2
      // 327: pop2
      // 328: invokevirtual net/minecraft/class_1297.method_5854 ()Lnet/minecraft/class_1297;
      // 32b: ldc2_w -3290932571737521980
      // 32e: lload 2
      // 32f: pop2
      // 330: pop2
      // 331: invokevirtual net/minecraft/class_1297.equals (Ljava/lang/Object;)Z
      // 334: aload 4
      // 336: ifnull 37f
      // 339: goto 349
      // 33c: ldc2_w -3284864354631583681
      // 33f: lload 2
      // 340: pop2
      // 341: pop2
      // 342: checkcast net/minecraft/class_151
      // 345: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 348: athrow
      // 349: ifeq 37a
      // 34c: goto 35c
      // 34f: ldc2_w -3284864354631583681
      // 352: lload 2
      // 353: pop2
      // 354: pop2
      // 355: checkcast net/minecraft/class_151
      // 358: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 35b: athrow
      // 35c: aload 0
      // 35d: bipush 3
      // 35e: bipush 1
      // 35f: ishr
      // 360: dup
      // 361: dup
      // 362: pop2
      // 363: ldc2_w -3288525318049706751
      // 366: lload 2
      // 367: pop2
      // 368: pop2
      // 369: invokevirtual org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // 36c: return
      // 36d: ldc2_w -3284864354631583681
      // 370: lload 2
      // 371: pop2
      // 372: pop2
      // 373: checkcast net/minecraft/class_151
      // 376: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 379: athrow
      // 37a: aload 5
      // 37c: instanceof net/minecraft/class_1531
      // 37f: aload 4
      // 381: ifnull 406
      // 384: ifeq 3e7
      // 387: goto 397
      // 38a: ldc2_w -3284864354631583681
      // 38d: lload 2
      // 38e: pop2
      // 38f: pop2
      // 390: checkcast net/minecraft/class_151
      // 393: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 396: athrow
      // 397: aload 1
      // 398: ldc2_w -3284619155576620748
      // 39b: lload 2
      // 39c: pop2
      // 39d: pop2
      // 39e: getfield org/rusherhack/client/impl/Module_6562B6.ǝ Lorg/rusherhack/core/setting/BooleanSetting;
      // 3a1: ldc2_w -3288022164281672993
      // 3a4: lload 2
      // 3a5: pop2
      // 3a6: pop2
      // 3a7: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 3aa: checkcast java/lang/Boolean
      // 3ad: ldc2_w -3291093216920407563
      // 3b0: lload 2
      // 3b1: pop2
      // 3b2: pop2
      // 3b3: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 3b6: ifeq 4d8
      // 3b9: goto 3c9
      // 3bc: ldc2_w -3284864354631583681
      // 3bf: lload 2
      // 3c0: pop2
      // 3c1: pop2
      // 3c2: checkcast net/minecraft/class_151
      // 3c5: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3c8: athrow
      // 3c9: aload 0
      // 3ca: bipush 4
      // 3cb: bipush 5
      // 3cc: ixor
      // 3cd: dup
      // 3ce: dup
      // 3cf: pop2
      // 3d0: ldc2_w -3288525318049706751
      // 3d3: lload 2
      // 3d4: pop2
      // 3d5: pop2
      // 3d6: invokevirtual org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // 3d9: return
      // 3da: ldc2_w -3284864354631583681
      // 3dd: lload 2
      // 3de: pop2
      // 3df: pop2
      // 3e0: checkcast net/minecraft/class_151
      // 3e3: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3e6: athrow
      // 3e7: aload 1
      // 3e8: ldc2_w -3286548213293388973
      // 3eb: lload 2
      // 3ec: pop2
      // 3ed: pop2
      // 3ee: getfield org/rusherhack/client/impl/Module_6562B6.Ѫ Lorg/rusherhack/core/setting/BooleanSetting;
      // 3f1: ldc2_w -3288022164281672993
      // 3f4: lload 2
      // 3f5: pop2
      // 3f6: pop2
      // 3f7: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 3fa: checkcast java/lang/Boolean
      // 3fd: ldc2_w -3291093216920407563
      // 400: lload 2
      // 401: pop2
      // 402: pop2
      // 403: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 406: aload 4
      // 408: ifnull 488
      // 40b: ifeq 469
      // 40e: goto 41e
      // 411: ldc2_w -3284864354631583681
      // 414: lload 2
      // 415: pop2
      // 416: pop2
      // 417: checkcast net/minecraft/class_151
      // 41a: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 41d: athrow
      // 41e: aload 5
      // 420: instanceof net/minecraft/class_1676
      // 423: aload 4
      // 425: ifnull 488
      // 428: goto 438
      // 42b: ldc2_w -3284864354631583681
      // 42e: lload 2
      // 42f: pop2
      // 430: pop2
      // 431: checkcast net/minecraft/class_151
      // 434: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 437: athrow
      // 438: ifeq 469
      // 43b: goto 44b
      // 43e: ldc2_w -3284864354631583681
      // 441: lload 2
      // 442: pop2
      // 443: pop2
      // 444: checkcast net/minecraft/class_151
      // 447: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 44a: athrow
      // 44b: aload 0
      // 44c: bipush 3
      // 44d: bipush 5
      // 44e: iand
      // 44f: dup
      // 450: dup
      // 451: pop2
      // 452: ldc2_w -3288525318049706751
      // 455: lload 2
      // 456: pop2
      // 457: pop2
      // 458: invokevirtual org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // 45b: return
      // 45c: ldc2_w -3284864354631583681
      // 45f: lload 2
      // 460: pop2
      // 461: pop2
      // 462: checkcast net/minecraft/class_151
      // 465: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 468: athrow
      // 469: aload 1
      // 46a: ldc2_w -3291463938444754069
      // 46d: lload 2
      // 46e: pop2
      // 46f: pop2
      // 470: getfield org/rusherhack/client/impl/Module_6562B6.ϲ Lorg/rusherhack/core/setting/BooleanSetting;
      // 473: ldc2_w -3288022164281672993
      // 476: lload 2
      // 477: pop2
      // 478: pop2
      // 479: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 47c: checkcast java/lang/Boolean
      // 47f: ldc2_w -3291093216920407563
      // 482: lload 2
      // 483: pop2
      // 484: pop2
      // 485: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 488: aload 4
      // 48a: ifnull 4b5
      // 48d: ifeq 4d8
      // 490: goto 4a0
      // 493: ldc2_w -3284864354631583681
      // 496: lload 2
      // 497: pop2
      // 498: pop2
      // 499: checkcast net/minecraft/class_151
      // 49c: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 49f: athrow
      // 4a0: aload 5
      // 4a2: instanceof net/minecraft/class_1303
      // 4a5: goto 4b5
      // 4a8: ldc2_w -3284864354631583681
      // 4ab: lload 2
      // 4ac: pop2
      // 4ad: pop2
      // 4ae: checkcast net/minecraft/class_151
      // 4b1: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4b4: athrow
      // 4b5: ifeq 4d8
      // 4b8: aload 0
      // 4b9: bipush 4
      // 4ba: bipush 5
      // 4bb: ixor
      // 4bc: dup
      // 4bd: dup
      // 4be: pop2
      // 4bf: ldc2_w -3288525318049706751
      // 4c2: lload 2
      // 4c3: pop2
      // 4c4: pop2
      // 4c5: invokevirtual org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // 4c8: goto 4d8
      // 4cb: ldc2_w -3284864354631583681
      // 4ce: lload 2
      // 4cf: pop2
      // 4d0: pop2
      // 4d1: checkcast net/minecraft/class_151
      // 4d4: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4d7: athrow
      // 4d8: return
   }

   @Subscribe
   private void ă(C_763167 var1) {
      long var2 = a ^ 32129139212598L;
      C_763167 var5 = var1;
      Module_6562B6 var6 = this;

      try {
         long var8 = 3613270719369144271L;
         var8 = 3618631588667513526L;
         Boolean var7 = (Boolean)var6.ќ.getValue();
         var8 = 3619450601377304988L;
         if (var7) {
            int var11 = 2 ^ 3;
            int var10003 = 2 ^ 3;
            long var10002 = 3617974516076850536L;
            var5.setCancelled((boolean)var11);
         }
      } catch (class_151 var4) {
         long var10001 = 3603088914941646934L;
         throw a(var4);
      }
   }

   @Subscribe
   private void Ҭ(C_DAC10A var1) {
      long var2 = a ^ 139224114026623L;
      C_DAC10A var5 = var1;
      Module_6562B6 var6 = this;

      try {
         long var8 = 7742452392393021105L;
         var8 = 7745793228120163327L;
         Boolean var7 = (Boolean)var6.Ǒ.getValue();
         var8 = 7742739451836188885L;
         if (var7) {
            int var11 = 2 ^ 3;
            int var10003 = 2 ^ 3;
            long var10002 = 7745279865198179361L;
            var5.setCancelled((boolean)var11);
         }
      } catch (class_151 var4) {
         long var10001 = 7730954190357053727L;
         throw a(var4);
      }
   }

   @Subscribe(
      stage = Stage.PRE
   )
   private void µ(EventRender2D param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_6562B6.a J
      // 003: ldc2_w 91323634013419
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -1738430651647585768
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Ͱ.Շ ()Ljava/lang/String;
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 1
      // 018: dup
      // 019: bipush 2
      // 01a: bipush 5
      // 01b: iand
      // 01c: bipush 1
      // 01d: dup
      // 01e: pop2
      // 01f: ldc2_w -1734393719753091568
      // 022: lload 2
      // 023: invokedynamic ÿ (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/Module_6562B6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 028: ldc2_w -1741375742202789652
      // 02b: lload 2
      // 02c: invokedynamic r (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_6562B6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 031: ldc2_w -1735371882025906325
      // 034: lload 2
      // 035: pop2
      // 036: pop2
      // 037: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 03a: checkcast java/lang/Boolean
      // 03d: ldc2_w -1736259618859465663
      // 040: lload 2
      // 041: pop2
      // 042: pop2
      // 043: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 046: ifeq 11c
      // 049: ldc2_w -1739371236596590757
      // 04c: lload 2
      // 04d: pop2
      // 04e: pop2
      // 04f: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 052: ldc2_w -1742826181562987864
      // 055: lload 2
      // 056: pop2
      // 057: pop2
      // 058: getfield net/minecraft/class_310.field_1705 Lnet/minecraft/class_329;
      // 05b: checkcast org/rusherhack/client/api/accessors/gui/IMixinGui
      // 05e: ldc2_w -1734748367939770189
      // 061: lload 2
      // 062: pop2
      // 063: pop2
      // 064: invokeinterface org/rusherhack/client/api/accessors/gui/IMixinGui.getOverlayMessageString ()Lnet/minecraft/class_2561; 1
      // 069: astore 0
      // 06a: aload 1
      // 06b: ldc2_w -1739051774305386196
      // 06e: lload 2
      // 06f: invokedynamic r (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_6562B6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074: ldc2_w -1735371882025906325
      // 077: lload 2
      // 078: pop2
      // 079: pop2
      // 07a: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 07d: checkcast java/lang/Boolean
      // 080: ldc2_w -1736259618859465663
      // 083: lload 2
      // 084: pop2
      // 085: pop2
      // 086: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 089: ifeq 0f7
      // 08c: aload 0
      // 08d: aload 4
      // 08f: ifnull 0b0
      // 092: goto 09f
      // 095: ldc2_w -1738969511361294965
      // 098: lload 2
      // 099: invokedynamic Å (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_6562B6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09e: athrow
      // 09f: ifnull 0f7
      // 0a2: goto 0af
      // 0a5: ldc2_w -1738969511361294965
      // 0a8: lload 2
      // 0a9: invokedynamic Å (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_6562B6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae: athrow
      // 0af: aload 0
      // 0b0: ldc2_w -1741947232151253868
      // 0b3: lload 2
      // 0b4: pop2
      // 0b5: pop2
      // 0b6: invokeinterface net/minecraft/class_2561.getString ()Ljava/lang/String; 1
      // 0bb: ldc2_w -1737267221314605065
      // 0be: lload 2
      // 0bf: pop2
      // 0c0: pop2
      // 0c1: invokevirtual java/lang/String.toLowerCase ()Ljava/lang/String;
      // 0c4: sipush 7272
      // 0c7: ldc2_w 2415486865661302638
      // 0ca: lload 2
      // 0cb: lxor
      // 0cc: pop2
      // 0cd: pop
      // 0ce: ldc_w "2b2t.org"
      // 0d1: ldc2_w -1737041512299765069
      // 0d4: lload 2
      // 0d5: pop2
      // 0d6: pop2
      // 0d7: checkcast java/lang/String
      // 0da: invokestatic org/rusherhack/client/api/ui/window/context/ContextAction.$ (Ljava/lang/String;)Ljava/lang/String;
      // 0dd: ldc2_w -1739216891854048154
      // 0e0: lload 2
      // 0e1: pop2
      // 0e2: pop2
      // 0e3: checkcast java/lang/CharSequence
      // 0e6: invokevirtual java/lang/String.contains (Ljava/lang/CharSequence;)Z
      // 0e9: ifne 0f7
      // 0ec: return
      // 0ed: ldc2_w -1738969511361294965
      // 0f0: lload 2
      // 0f1: invokedynamic Å (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_6562B6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f6: athrow
      // 0f7: ldc2_w -1739371236596590757
      // 0fa: lload 2
      // 0fb: pop2
      // 0fc: pop2
      // 0fd: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 100: ldc2_w -1742826181562987864
      // 103: lload 2
      // 104: pop2
      // 105: pop2
      // 106: getfield net/minecraft/class_310.field_1705 Lnet/minecraft/class_329;
      // 109: aconst_null
      // 10a: bipush 5
      // 10b: bipush 3
      // 10c: ishr
      // 10d: bipush 1
      // 10e: dup
      // 10f: pop2
      // 110: ldc2_w -1738843690614316849
      // 113: lload 2
      // 114: pop2
      // 115: pop2
      // 116: checkcast net/minecraft/class_2561
      // 119: invokevirtual net/minecraft/class_329.method_1758 (Lnet/minecraft/class_2561;Z)V
      // 11c: return
   }

   @Subscribe
   private void í(EventRenderEntity$ItemFrameParts var1) {
      long var2 = a ^ 89550752215958L;
      long var10000 = 4657523510189536613L;
      String var4 = Module_1796C2.Շ();
      Module_6562B6 var7 = this;

      label38: {
         try {
            long var13 = 4660515752385875805L;
            var13 = 4654393297972799510L;
            Boolean var9 = (Boolean)var7.ս.getValue();
            var13 = 4655195272945820476L;
            var10 = var9;
            if (var4 == null) {
               break label38;
            }

            if (var10 == 0) {
               return;
            }
         } catch (class_151 var5) {
            long var10001 = 4656988155438099190L;
            throw a(var5);
         }

         var10000 = 4656074306743995586L;
         int[] var12 = C_50DCBA.i;
         long var10002 = 4660991576845674313L;
         EventRenderEntity$ItemFrameParts$Part var16 = var1.getPart();
         var10002 = 4655798491374816545L;
         var10 = var12[var16.ordinal()];
      }

      switch (var10) {
         case 1:
            while (true) {
               boolean var19 = false;

               while (!var19) {
                  long var26 = 4659248592389921874L;
                  var26 = 4654393297972799510L;
                  Boolean var20 = (Boolean)var7.ο.getValue();
                  var26 = 4655195272945820476L;
                  var19 = var20;
                  if (var4 != null) {
                     var26 = 4653886295830257608L;
                     var1.setCancelled(var19);
                     return;
                  }
               }
            }
         case 2:
            long var22 = 4653994262050751890L;
            var22 = 4654393297972799510L;
            Boolean var17 = (Boolean)this.ǹ.getValue();
            var22 = 4655195272945820476L;
            boolean var18 = var17;
            var22 = 4653886295830257608L;
            var1.setCancelled(var18);
      }
   }

   public Module_6562B6() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_6562B6.a J
      // 003: ldc2_w 109931144018719
      // 006: lxor
      // 007: lstore 1
      // 008: aload 0
      // 009: dup
      // 00a: dup_x1
      // 00b: dup2
      // 00c: dup2
      // 00d: dup2
      // 00e: dup2
      // 00f: dup2
      // 010: dup2
      // 011: dup2
      // 012: dup2
      // 013: dup2
      // 014: dup2
      // 015: dup2
      // 016: dup2
      // 017: dup2
      // 018: dup2
      // 019: dup2
      // 01a: dup2
      // 01b: dup2
      // 01c: dup2
      // 01d: dup2
      // 01e: dup2
      // 01f: dup2
      // 020: dup2
      // 021: dup2
      // 022: dup2
      // 023: sipush 27733
      // 026: ldc2_w 5061705650510973069
      // 029: lload 1
      // 02a: lxor
      // 02b: pop2
      // 02c: pop
      // 02d: ldc_w "NoRender"
      // 030: sipush 12759
      // 033: ldc2_w 593723957999113527
      // 036: lload 1
      // 037: lxor
      // 038: pop2
      // 039: pop
      // 03a: ldc_w "Prevents rendering of certain things"
      // 03d: ldc2_w -4024665346913823815
      // 040: lload 1
      // 041: pop2
      // 042: pop2
      // 043: getstatic org/rusherhack/client/api/feature/module/ModuleCategory.RENDER Lorg/rusherhack/client/api/feature/module/ModuleCategory;
      // 046: invokespecial org/rusherhack/client/api/feature/module/ToggleableModule.<init> (Ljava/lang/String;Ljava/lang/String;Lorg/rusherhack/client/api/feature/module/ModuleCategory;)V
      // 049: new org/rusherhack/core/setting/NullSetting
      // 04c: aload 0
      // 04d: dup_x2
      // 04e: dup
      // 04f: pop2
      // 050: dup
      // 051: sipush 1222
      // 054: ldc2_w 7857768225243963424
      // 057: lload 1
      // 058: lxor
      // 059: pop2
      // 05a: pop
      // 05b: ldc_w "Player"
      // 05e: ldc2_w -4030447857947783865
      // 061: lload 1
      // 062: pop2
      // 063: pop2
      // 064: checkcast java/lang/String
      // 067: invokespecial org/rusherhack/core/setting/NullSetting.<init> (Ljava/lang/String;)V
      // 06a: putfield org/rusherhack/client/impl/Module_6562B6.β Lorg/rusherhack/core/setting/NullSetting;
      // 06d: new org/rusherhack/core/setting/BooleanSetting
      // 070: aload 0
      // 071: dup
      // 072: pop2
      // 073: dup
      // 074: sipush 25058
      // 077: ldc2_w 2747877609508848915
      // 07a: lload 1
      // 07b: lxor
      // 07c: pop2
      // 07d: pop
      // 07e: ldc_w "Overlays"
      // 081: ldc2_w -4026531211280152271
      // 084: lload 1
      // 085: pop2
      // 086: pop2
      // 087: checkcast java/lang/String
      // 08a: bipush 3
      // 08b: bipush 5
      // 08c: iand
      // 08d: dup
      // 08e: dup
      // 08f: pop2
      // 090: ldc2_w -4030678424676481414
      // 093: lload 1
      // 094: pop2
      // 095: pop2
      // 096: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 099: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 09c: putfield org/rusherhack/client/impl/Module_6562B6.ǉ Lorg/rusherhack/core/setting/BooleanSetting;
      // 09f: new org/rusherhack/core/setting/BooleanSetting
      // 0a2: aload 0
      // 0a3: dup
      // 0a4: pop2
      // 0a5: dup
      // 0a6: sipush 30186
      // 0a9: ldc2_w 1367148597859143964
      // 0ac: lload 1
      // 0ad: lxor
      // 0ae: pop2
      // 0af: pop
      // 0b0: ldc_w "Bobbing"
      // 0b3: ldc2_w -4030447857947783865
      // 0b6: lload 1
      // 0b7: pop2
      // 0b8: pop2
      // 0b9: checkcast java/lang/String
      // 0bc: bipush 3
      // 0bd: bipush 2
      // 0be: ishr
      // 0bf: bipush 1
      // 0c0: dup
      // 0c1: pop2
      // 0c2: ldc2_w -4030678424676481414
      // 0c5: lload 1
      // 0c6: pop2
      // 0c7: pop2
      // 0c8: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0cb: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 0ce: putfield org/rusherhack/client/impl/Module_6562B6.ќ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0d1: new org/rusherhack/core/setting/BooleanSetting
      // 0d4: aload 0
      // 0d5: dup
      // 0d6: pop2
      // 0d7: dup
      // 0d8: sipush 9304
      // 0db: ldc2_w 1637761687759487153
      // 0de: lload 1
      // 0df: lxor
      // 0e0: pop2
      // 0e1: pop
      // 0e2: ldc_w "Hurtcam"
      // 0e5: ldc2_w -4026531211280152271
      // 0e8: lload 1
      // 0e9: pop2
      // 0ea: pop2
      // 0eb: checkcast java/lang/String
      // 0ee: bipush 3
      // 0ef: bipush 2
      // 0f0: ishr
      // 0f1: bipush 1
      // 0f2: dup
      // 0f3: pop2
      // 0f4: ldc2_w -4030678424676481414
      // 0f7: lload 1
      // 0f8: pop2
      // 0f9: pop2
      // 0fa: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0fd: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 100: putfield org/rusherhack/client/impl/Module_6562B6.Ί Lorg/rusherhack/core/setting/BooleanSetting;
      // 103: new org/rusherhack/core/setting/BooleanSetting
      // 106: aload 0
      // 107: dup
      // 108: pop2
      // 109: dup
      // 10a: sipush 28087
      // 10d: ldc2_w 1564365808167340355
      // 110: lload 1
      // 111: lxor
      // 112: pop2
      // 113: pop
      // 114: ldc_w "Blindness"
      // 117: ldc2_w -4030447857947783865
      // 11a: lload 1
      // 11b: pop2
      // 11c: pop2
      // 11d: checkcast java/lang/String
      // 120: bipush 3
      // 121: bipush 1
      // 122: ishr
      // 123: dup
      // 124: dup
      // 125: pop2
      // 126: ldc2_w -4030678424676481414
      // 129: lload 1
      // 12a: pop2
      // 12b: pop2
      // 12c: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 12f: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 132: putfield org/rusherhack/client/impl/Module_6562B6.ɵ Lorg/rusherhack/core/setting/BooleanSetting;
      // 135: new org/rusherhack/core/setting/BooleanSetting
      // 138: aload 0
      // 139: dup
      // 13a: pop2
      // 13b: dup
      // 13c: sipush 22501
      // 13f: ldc2_w 5195735694956655408
      // 142: lload 1
      // 143: lxor
      // 144: pop2
      // 145: pop
      // 146: ldc_w "TotemPop"
      // 149: ldc2_w -4026531211280152271
      // 14c: lload 1
      // 14d: pop2
      // 14e: pop2
      // 14f: checkcast java/lang/String
      // 152: bipush 3
      // 153: bipush 1
      // 154: ishr
      // 155: dup
      // 156: dup
      // 157: pop2
      // 158: ldc2_w -4030678424676481414
      // 15b: lload 1
      // 15c: pop2
      // 15d: pop2
      // 15e: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 161: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 164: putfield org/rusherhack/client/impl/Module_6562B6.ʆ Lorg/rusherhack/core/setting/BooleanSetting;
      // 167: new org/rusherhack/core/setting/NullSetting
      // 16a: aload 0
      // 16b: dup
      // 16c: pop2
      // 16d: dup
      // 16e: sipush 3362
      // 171: ldc2_w 3248247122347862490
      // 174: lload 1
      // 175: lxor
      // 176: pop2
      // 177: pop
      // 178: ldc_w "|8"
      // 17b: ldc2_w -4030447857947783865
      // 17e: lload 1
      // 17f: pop2
      // 180: pop2
      // 181: checkcast java/lang/String
      // 184: invokespecial org/rusherhack/core/setting/NullSetting.<init> (Ljava/lang/String;)V
      // 187: putfield org/rusherhack/client/impl/Module_6562B6.ŏ Lorg/rusherhack/core/setting/NullSetting;
      // 18a: new org/rusherhack/core/setting/BooleanSetting
      // 18d: aload 0
      // 18e: dup
      // 18f: pop2
      // 190: dup
      // 191: sipush 5341
      // 194: ldc2_w 1973915159570591802
      // 197: lload 1
      // 198: lxor
      // 199: pop2
      // 19a: pop
      // 19b: ldc_w "Background"
      // 19e: ldc2_w -4026531211280152271
      // 1a1: lload 1
      // 1a2: pop2
      // 1a3: pop2
      // 1a4: checkcast java/lang/String
      // 1a7: bipush 5
      // 1a8: bipush 3
      // 1a9: ishr
      // 1aa: bipush 1
      // 1ab: dup
      // 1ac: pop2
      // 1ad: ldc2_w -4030678424676481414
      // 1b0: lload 1
      // 1b1: pop2
      // 1b2: pop2
      // 1b3: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 1b6: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 1b9: putfield org/rusherhack/client/impl/Module_6562B6.Ϥ Lorg/rusherhack/core/setting/BooleanSetting;
      // 1bc: new org/rusherhack/core/setting/BooleanSetting
      // 1bf: aload 0
      // 1c0: dup
      // 1c1: pop2
      // 1c2: dup
      // 1c3: sipush 4466
      // 1c6: ldc2_w 8641622690045015469
      // 1c9: lload 1
      // 1ca: lxor
      // 1cb: pop2
      // 1cc: pop
      // 1cd: ldc_w "Scoreboard"
      // 1d0: ldc2_w -4030447857947783865
      // 1d3: lload 1
      // 1d4: pop2
      // 1d5: pop2
      // 1d6: checkcast java/lang/String
      // 1d9: bipush 2
      // 1da: bipush 5
      // 1db: iand
      // 1dc: bipush 1
      // 1dd: dup
      // 1de: pop2
      // 1df: ldc2_w -4030678424676481414
      // 1e2: lload 1
      // 1e3: pop2
      // 1e4: pop2
      // 1e5: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 1e8: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 1eb: putfield org/rusherhack/client/impl/Module_6562B6.ϴ Lorg/rusherhack/core/setting/BooleanSetting;
      // 1ee: new org/rusherhack/core/setting/BooleanSetting
      // 1f1: aload 0
      // 1f2: dup
      // 1f3: pop2
      // 1f4: dup
      // 1f5: sipush 13262
      // 1f8: ldc2_w 9031744446609954611
      // 1fb: lload 1
      // 1fc: lxor
      // 1fd: pop2
      // 1fe: pop
      // 1ff: ldc_w "PotionOverlay"
      // 202: ldc2_w -4026531211280152271
      // 205: lload 1
      // 206: pop2
      // 207: pop2
      // 208: checkcast java/lang/String
      // 20b: bipush 3
      // 20c: bipush 1
      // 20d: ishr
      // 20e: dup
      // 20f: dup
      // 210: pop2
      // 211: ldc2_w -4030678424676481414
      // 214: lload 1
      // 215: pop2
      // 216: pop2
      // 217: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 21a: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 21d: putfield org/rusherhack/client/impl/Module_6562B6.Ϸ Lorg/rusherhack/core/setting/BooleanSetting;
      // 220: new org/rusherhack/core/setting/BooleanSetting
      // 223: aload 0
      // 224: dup
      // 225: pop2
      // 226: dup
      // 227: sipush 23611
      // 22a: ldc2_w 8522556356646664384
      // 22d: lload 1
      // 22e: lxor
      // 22f: pop2
      // 230: pop
      // 231: ldc_w "PotionInventory"
      // 234: ldc2_w -4030447857947783865
      // 237: lload 1
      // 238: pop2
      // 239: pop2
      // 23a: checkcast java/lang/String
      // 23d: bipush 3
      // 23e: bipush 2
      // 23f: ishr
      // 240: bipush 1
      // 241: dup
      // 242: pop2
      // 243: ldc2_w -4030678424676481414
      // 246: lload 1
      // 247: pop2
      // 248: pop2
      // 249: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 24c: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 24f: putfield org/rusherhack/client/impl/Module_6562B6.ү Lorg/rusherhack/core/setting/BooleanSetting;
      // 252: new org/rusherhack/core/setting/BooleanSetting
      // 255: aload 0
      // 256: dup
      // 257: pop2
      // 258: dup
      // 259: sipush 4144
      // 25c: ldc2_w 1328154537540433121
      // 25f: lload 1
      // 260: lxor
      // 261: pop2
      // 262: pop
      // 263: ldc_w "ToastNotifications"
      // 266: ldc2_w -4026531211280152271
      // 269: lload 1
      // 26a: pop2
      // 26b: pop2
      // 26c: checkcast java/lang/String
      // 26f: bipush 4
      // 270: bipush 5
      // 271: ixor
      // 272: dup
      // 273: dup
      // 274: pop2
      // 275: ldc2_w -4030678424676481414
      // 278: lload 1
      // 279: pop2
      // 27a: pop2
      // 27b: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 27e: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 281: putfield org/rusherhack/client/impl/Module_6562B6.ɑ Lorg/rusherhack/core/setting/BooleanSetting;
      // 284: new org/rusherhack/core/setting/BooleanSetting
      // 287: aload 0
      // 288: dup
      // 289: pop2
      // 28a: dup
      // 28b: sipush 24000
      // 28e: ldc2_w 8364323070279153928
      // 291: lload 1
      // 292: lxor
      // 293: pop2
      // 294: pop
      // 295: ldc_w "ActionText"
      // 298: ldc2_w -4030447857947783865
      // 29b: lload 1
      // 29c: pop2
      // 29d: pop2
      // 29e: checkcast java/lang/String
      // 2a1: bipush 5
      // 2a2: bipush 2
      // 2a3: ishr
      // 2a4: dup
      // 2a5: dup
      // 2a6: pop2
      // 2a7: ldc2_w -4030678424676481414
      // 2aa: lload 1
      // 2ab: pop2
      // 2ac: pop2
      // 2ad: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 2b0: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 2b3: putfield org/rusherhack/client/impl/Module_6562B6.Ւ Lorg/rusherhack/core/setting/BooleanSetting;
      // 2b6: new org/rusherhack/core/setting/BooleanSetting
      // 2b9: aload 0
      // 2ba: dup
      // 2bb: pop2
      // 2bc: dup
      // 2bd: sipush 9407
      // 2c0: ldc2_w 5455324921435816027
      // 2c3: lload 1
      // 2c4: lxor
      // 2c5: pop2
      // 2c6: pop
      // 2c7: ldc_w "Only2b2t"
      // 2ca: ldc2_w -4026531211280152271
      // 2cd: lload 1
      // 2ce: pop2
      // 2cf: pop2
      // 2d0: checkcast java/lang/String
      // 2d3: bipush 3
      // 2d4: bipush 1
      // 2d5: ishr
      // 2d6: dup
      // 2d7: dup
      // 2d8: pop2
      // 2d9: ldc2_w -4030678424676481414
      // 2dc: lload 1
      // 2dd: pop2
      // 2de: pop2
      // 2df: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 2e2: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 2e5: putfield org/rusherhack/client/impl/Module_6562B6.ɿ Lorg/rusherhack/core/setting/BooleanSetting;
      // 2e8: new org/rusherhack/core/setting/NullSetting
      // 2eb: aload 0
      // 2ec: dup
      // 2ed: pop2
      // 2ee: dup
      // 2ef: sipush 2562
      // 2f2: ldc2_w 9044515976569925356
      // 2f5: lload 1
      // 2f6: lxor
      // 2f7: pop2
      // 2f8: pop
      // 2f9: ldc_w "Entities"
      // 2fc: ldc2_w -4030447857947783865
      // 2ff: lload 1
      // 300: pop2
      // 301: pop2
      // 302: checkcast java/lang/String
      // 305: invokespecial org/rusherhack/core/setting/NullSetting.<init> (Ljava/lang/String;)V
      // 308: putfield org/rusherhack/client/impl/Module_6562B6.ƹ Lorg/rusherhack/core/setting/NullSetting;
      // 30b: new org/rusherhack/core/setting/BooleanSetting
      // 30e: aload 0
      // 30f: dup
      // 310: pop2
      // 311: dup
      // 312: sipush 6956
      // 315: ldc2_w 6137208896446349286
      // 318: lload 1
      // 319: lxor
      // 31a: pop2
      // 31b: pop
      // 31c: ldc_w "NoCluster"
      // 31f: ldc2_w -4026531211280152271
      // 322: lload 1
      // 323: pop2
      // 324: pop2
      // 325: checkcast java/lang/String
      // 328: bipush 3
      // 329: bipush 3
      // 32a: ixor
      // 32b: bipush 1
      // 32c: dup
      // 32d: pop2
      // 32e: ldc2_w -4030678424676481414
      // 331: lload 1
      // 332: pop2
      // 333: pop2
      // 334: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 337: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 33a: putfield org/rusherhack/client/impl/Module_6562B6.Ϧ Lorg/rusherhack/core/setting/BooleanSetting;
      // 33d: new org/rusherhack/core/setting/NumberSetting
      // 340: aload 0
      // 341: dup
      // 342: pop2
      // 343: dup
      // 344: sipush 31458
      // 347: ldc2_w 443767667633577521
      // 34a: lload 1
      // 34b: lxor
      // 34c: pop2
      // 34d: pop
      // 34e: ldc_w "Range"
      // 351: ldc2_w -4030447857947783865
      // 354: lload 1
      // 355: pop2
      // 356: pop2
      // 357: checkcast java/lang/String
      // 35a: ldc_w 3.0
      // 35d: ldc2_w -4028086804660764516
      // 360: lload 1
      // 361: pop2
      // 362: pop2
      // 363: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 366: fconst_1
      // 367: ldc2_w -4028086804660764516
      // 36a: lload 1
      // 36b: pop2
      // 36c: pop2
      // 36d: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 370: ldc_w 10.0
      // 373: ldc2_w -4028086804660764516
      // 376: lload 1
      // 377: pop2
      // 378: pop2
      // 379: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 37c: invokespecial org/rusherhack/core/setting/NumberSetting.<init> (Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;)V
      // 37f: putfield org/rusherhack/client/impl/Module_6562B6.ӛ Lorg/rusherhack/core/setting/NumberSetting;
      // 382: new org/rusherhack/core/setting/NumberSetting
      // 385: aload 0
      // 386: dup
      // 387: pop2
      // 388: dup
      // 389: sipush 13908
      // 38c: ldc2_w 1586020746495988355
      // 38f: lload 1
      // 390: lxor
      // 391: pop2
      // 392: pop
      // 393: ldc_w "Opacity"
      // 396: ldc2_w -4026531211280152271
      // 399: lload 1
      // 39a: pop2
      // 39b: pop2
      // 39c: checkcast java/lang/String
      // 39f: sipush 9119
      // 3a2: ldc2_w 4179999245078626666
      // 3a5: lload 1
      // 3a6: lxor
      // 3a7: invokedynamic c (IJ)I bsm=org/rusherhack/client/impl/Module_6562B6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ac: bipush 1
      // 3ad: dup
      // 3ae: pop2
      // 3af: ldc2_w -4026696872351774821
      // 3b2: lload 1
      // 3b3: pop2
      // 3b4: pop2
      // 3b5: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 3b8: bipush 3
      // 3b9: bipush 3
      // 3ba: ixor
      // 3bb: bipush 1
      // 3bc: dup
      // 3bd: pop2
      // 3be: ldc2_w -4026696872351774821
      // 3c1: lload 1
      // 3c2: pop2
      // 3c3: pop2
      // 3c4: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 3c7: sipush 7157
      // 3ca: ldc2_w 986834328366397710
      // 3cd: lload 1
      // 3ce: lxor
      // 3cf: invokedynamic c (IJ)I bsm=org/rusherhack/client/impl/Module_6562B6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d4: bipush 1
      // 3d5: dup
      // 3d6: pop2
      // 3d7: ldc2_w -4026696872351774821
      // 3da: lload 1
      // 3db: pop2
      // 3dc: pop2
      // 3dd: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 3e0: invokespecial org/rusherhack/core/setting/NumberSetting.<init> (Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;)V
      // 3e3: putfield org/rusherhack/client/impl/Module_6562B6.ˠ Lorg/rusherhack/core/setting/Setting;
      // 3e6: new org/rusherhack/core/setting/BooleanSetting
      // 3e9: aload 0
      // 3ea: dup
      // 3eb: pop2
      // 3ec: dup
      // 3ed: sipush 963
      // 3f0: ldc2_w 3128960853562304313
      // 3f3: lload 1
      // 3f4: lxor
      // 3f5: pop2
      // 3f6: pop
      // 3f7: ldc_w "Armor"
      // 3fa: ldc2_w -4030447857947783865
      // 3fd: lload 1
      // 3fe: pop2
      // 3ff: pop2
      // 400: checkcast java/lang/String
      // 403: bipush 2
      // 404: bipush 5
      // 405: iand
      // 406: bipush 1
      // 407: dup
      // 408: pop2
      // 409: ldc2_w -4030678424676481414
      // 40c: lload 1
      // 40d: pop2
      // 40e: pop2
      // 40f: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 412: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 415: putfield org/rusherhack/client/impl/Module_6562B6.G Lorg/rusherhack/core/setting/BooleanSetting;
      // 418: new org/rusherhack/core/setting/BooleanSetting
      // 41b: aload 0
      // 41c: dup
      // 41d: pop2
      // 41e: dup
      // 41f: sipush 23646
      // 422: ldc2_w 8221409666388981934
      // 425: lload 1
      // 426: lxor
      // 427: pop2
      // 428: pop
      // 429: ldc_w "ItemFrames"
      // 42c: ldc2_w -4026531211280152271
      // 42f: lload 1
      // 430: pop2
      // 431: pop2
      // 432: checkcast java/lang/String
      // 435: bipush 3
      // 436: bipush 2
      // 437: ishr
      // 438: bipush 1
      // 439: dup
      // 43a: pop2
      // 43b: ldc2_w -4030678424676481414
      // 43e: lload 1
      // 43f: pop2
      // 440: pop2
      // 441: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 444: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 447: putfield org/rusherhack/client/impl/Module_6562B6.ս Lorg/rusherhack/core/setting/BooleanSetting;
      // 44a: new org/rusherhack/core/setting/NumberSetting
      // 44d: aload 0
      // 44e: dup
      // 44f: pop2
      // 450: dup
      // 451: sipush 10277
      // 454: ldc2_w 157591986932583620
      // 457: lload 1
      // 458: lxor
      // 459: pop2
      // 45a: pop
      // 45b: ldc_w "OccludeDistance"
      // 45e: ldc2_w -4030447857947783865
      // 461: lload 1
      // 462: pop2
      // 463: pop2
      // 464: checkcast java/lang/String
      // 467: sipush 5163
      // 46a: ldc2_w 6831008164138528992
      // 46d: lload 1
      // 46e: lxor
      // 46f: pop2
      // 470: pop
      // 471: ldc_w "Item frames further than this distance will be hidden"
      // 474: ldc2_w -4026531211280152271
      // 477: lload 1
      // 478: pop2
      // 479: pop2
      // 47a: checkcast java/lang/String
      // 47d: ldc_w 180.0
      // 480: ldc2_w -4028086804660764516
      // 483: lload 1
      // 484: pop2
      // 485: pop2
      // 486: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 489: fconst_0
      // 48a: ldc2_w -4028086804660764516
      // 48d: lload 1
      // 48e: pop2
      // 48f: pop2
      // 490: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 493: ldc_w 180.0
      // 496: ldc2_w -4028086804660764516
      // 499: lload 1
      // 49a: pop2
      // 49b: pop2
      // 49c: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 49f: invokespecial org/rusherhack/core/setting/NumberSetting.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;)V
      // 4a2: dconst_1
      // 4a3: ldc2_w -4028916333529530573
      // 4a6: lload 1
      // 4a7: pop2
      // 4a8: pop2
      // 4a9: invokevirtual org/rusherhack/core/setting/NumberSetting.incremental (D)Lorg/rusherhack/core/setting/NumberSetting;
      // 4ac: putfield org/rusherhack/client/impl/Module_6562B6.Ƀ Lorg/rusherhack/core/setting/NumberSetting;
      // 4af: new org/rusherhack/core/setting/BooleanSetting
      // 4b2: aload 0
      // 4b3: dup
      // 4b4: pop2
      // 4b5: dup
      // 4b6: sipush 29481
      // 4b9: ldc2_w 864821062444537796
      // 4bc: lload 1
      // 4bd: lxor
      // 4be: pop2
      // 4bf: pop
      // 4c0: ldc_w "Entity"
      // 4c3: ldc2_w -4030447857947783865
      // 4c6: lload 1
      // 4c7: pop2
      // 4c8: pop2
      // 4c9: checkcast java/lang/String
      // 4cc: bipush 2
      // 4cd: bipush 3
      // 4ce: ixor
      // 4cf: dup
      // 4d0: dup
      // 4d1: pop2
      // 4d2: ldc2_w -4030678424676481414
      // 4d5: lload 1
      // 4d6: pop2
      // 4d7: pop2
      // 4d8: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 4db: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 4de: putfield org/rusherhack/client/impl/Module_6562B6.ο Lorg/rusherhack/core/setting/BooleanSetting;
      // 4e1: new org/rusherhack/core/setting/BooleanSetting
      // 4e4: aload 0
      // 4e5: dup
      // 4e6: pop2
      // 4e7: dup
      // 4e8: sipush 10445
      // 4eb: ldc2_w 4161540618007514159
      // 4ee: lload 1
      // 4ef: lxor
      // 4f0: pop2
      // 4f1: pop
      // 4f2: ldc_w "Item"
      // 4f5: ldc2_w -4026531211280152271
      // 4f8: lload 1
      // 4f9: pop2
      // 4fa: pop2
      // 4fb: checkcast java/lang/String
      // 4fe: bipush 2
      // 4ff: bipush 3
      // 500: ixor
      // 501: dup
      // 502: dup
      // 503: pop2
      // 504: ldc2_w -4030678424676481414
      // 507: lload 1
      // 508: pop2
      // 509: pop2
      // 50a: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 50d: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 510: putfield org/rusherhack/client/impl/Module_6562B6.ǹ Lorg/rusherhack/core/setting/BooleanSetting;
      // 513: new org/rusherhack/core/setting/BooleanSetting
      // 516: aload 0
      // 517: dup
      // 518: pop2
      // 519: dup
      // 51a: sipush 27387
      // 51d: ldc2_w 949388735856168453
      // 520: lload 1
      // 521: lxor
      // 522: pop2
      // 523: pop
      // 524: ldc_w "MapDecorations"
      // 527: ldc2_w -4030447857947783865
      // 52a: lload 1
      // 52b: pop2
      // 52c: pop2
      // 52d: checkcast java/lang/String
      // 530: bipush 2
      // 531: bipush 5
      // 532: iand
      // 533: bipush 1
      // 534: dup
      // 535: pop2
      // 536: ldc2_w -4030678424676481414
      // 539: lload 1
      // 53a: pop2
      // 53b: pop2
      // 53c: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 53f: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 542: putfield org/rusherhack/client/impl/Module_6562B6.Ġ Lorg/rusherhack/core/setting/BooleanSetting;
      // 545: new org/rusherhack/core/setting/BooleanSetting
      // 548: aload 0
      // 549: dup
      // 54a: pop2
      // 54b: dup
      // 54c: sipush 24970
      // 54f: ldc2_w 3548240451180053887
      // 552: lload 1
      // 553: lxor
      // 554: pop2
      // 555: pop
      // 556: ldc_w "FallingBlocks"
      // 559: ldc2_w -4026531211280152271
      // 55c: lload 1
      // 55d: pop2
      // 55e: pop2
      // 55f: checkcast java/lang/String
      // 562: bipush 3
      // 563: bipush 4
      // 564: iand
      // 565: bipush 1
      // 566: dup
      // 567: pop2
      // 568: ldc2_w -4030678424676481414
      // 56b: lload 1
      // 56c: pop2
      // 56d: pop2
      // 56e: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 571: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 574: putfield org/rusherhack/client/impl/Module_6562B6.Ի Lorg/rusherhack/core/setting/BooleanSetting;
      // 577: new org/rusherhack/core/setting/BooleanSetting
      // 57a: aload 0
      // 57b: dup
      // 57c: pop2
      // 57d: dup
      // 57e: sipush 20219
      // 581: ldc2_w 8256916333698378278
      // 584: lload 1
      // 585: lxor
      // 586: pop2
      // 587: pop
      // 588: ldc_w "Items"
      // 58b: ldc2_w -4030447857947783865
      // 58e: lload 1
      // 58f: pop2
      // 590: pop2
      // 591: checkcast java/lang/String
      // 594: bipush 2
      // 595: bipush 5
      // 596: iand
      // 597: bipush 1
      // 598: dup
      // 599: pop2
      // 59a: ldc2_w -4030678424676481414
      // 59d: lload 1
      // 59e: pop2
      // 59f: pop2
      // 5a0: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 5a3: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 5a6: putfield org/rusherhack/client/impl/Module_6562B6.Օ Lorg/rusherhack/core/setting/BooleanSetting;
      // 5a9: new org/rusherhack/core/setting/BooleanSetting
      // 5ac: aload 0
      // 5ad: dup
      // 5ae: pop2
      // 5af: dup
      // 5b0: sipush 17173
      // 5b3: ldc2_w 4865977541500757955
      // 5b6: lload 1
      // 5b7: lxor
      // 5b8: pop2
      // 5b9: pop
      // 5ba: ldc_w "RidingEntity"
      // 5bd: ldc2_w -4026531211280152271
      // 5c0: lload 1
      // 5c1: pop2
      // 5c2: pop2
      // 5c3: checkcast java/lang/String
      // 5c6: bipush 2
      // 5c7: bipush 5
      // 5c8: iand
      // 5c9: bipush 1
      // 5ca: dup
      // 5cb: pop2
      // 5cc: ldc2_w -4030678424676481414
      // 5cf: lload 1
      // 5d0: pop2
      // 5d1: pop2
      // 5d2: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 5d5: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 5d8: putfield org/rusherhack/client/impl/Module_6562B6.ű Lorg/rusherhack/core/setting/BooleanSetting;
      // 5db: new org/rusherhack/core/setting/BooleanSetting
      // 5de: aload 0
      // 5df: dup
      // 5e0: pop2
      // 5e1: dup
      // 5e2: sipush 28150
      // 5e5: ldc2_w 1689781053786835256
      // 5e8: lload 1
      // 5e9: lxor
      // 5ea: pop2
      // 5eb: pop
      // 5ec: ldc_w "ArmorStands"
      // 5ef: ldc2_w -4030447857947783865
      // 5f2: lload 1
      // 5f3: pop2
      // 5f4: pop2
      // 5f5: checkcast java/lang/String
      // 5f8: bipush 2
      // 5f9: bipush 5
      // 5fa: iand
      // 5fb: bipush 1
      // 5fc: dup
      // 5fd: pop2
      // 5fe: ldc2_w -4030678424676481414
      // 601: lload 1
      // 602: pop2
      // 603: pop2
      // 604: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 607: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 60a: putfield org/rusherhack/client/impl/Module_6562B6.ǝ Lorg/rusherhack/core/setting/BooleanSetting;
      // 60d: new org/rusherhack/core/setting/BooleanSetting
      // 610: aload 0
      // 611: dup
      // 612: pop2
      // 613: dup
      // 614: sipush 13626
      // 617: ldc2_w 3531522122575319519
      // 61a: lload 1
      // 61b: lxor
      // 61c: pop2
      // 61d: pop
      // 61e: ldc_w "Projectiles"
      // 621: ldc2_w -4026531211280152271
      // 624: lload 1
      // 625: pop2
      // 626: pop2
      // 627: checkcast java/lang/String
      // 62a: bipush 3
      // 62b: bipush 3
      // 62c: ixor
      // 62d: bipush 1
      // 62e: dup
      // 62f: pop2
      // 630: ldc2_w -4030678424676481414
      // 633: lload 1
      // 634: pop2
      // 635: pop2
      // 636: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 639: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 63c: putfield org/rusherhack/client/impl/Module_6562B6.Ѫ Lorg/rusherhack/core/setting/BooleanSetting;
      // 63f: new org/rusherhack/core/setting/BooleanSetting
      // 642: aload 0
      // 643: dup
      // 644: pop2
      // 645: dup
      // 646: sipush 7471
      // 649: ldc2_w 1078760478763235829
      // 64c: lload 1
      // 64d: lxor
      // 64e: pop2
      // 64f: pop
      // 650: ldc_w "q!"
      // 653: ldc2_w -4030447857947783865
      // 656: lload 1
      // 657: pop2
      // 658: pop2
      // 659: checkcast java/lang/String
      // 65c: bipush 5
      // 65d: bipush 3
      // 65e: ishr
      // 65f: bipush 1
      // 660: dup
      // 661: pop2
      // 662: ldc2_w -4030678424676481414
      // 665: lload 1
      // 666: pop2
      // 667: pop2
      // 668: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 66b: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 66e: putfield org/rusherhack/client/impl/Module_6562B6.ϲ Lorg/rusherhack/core/setting/BooleanSetting;
      // 671: new org/rusherhack/core/setting/NullSetting
      // 674: aload 0
      // 675: dup
      // 676: pop2
      // 677: dup
      // 678: sipush 8489
      // 67b: ldc2_w 1749164349499344377
      // 67e: lload 1
      // 67f: lxor
      // 680: pop2
      // 681: pop
      // 682: ldc_w "World"
      // 685: ldc2_w -4026531211280152271
      // 688: lload 1
      // 689: pop2
      // 68a: pop2
      // 68b: checkcast java/lang/String
      // 68e: invokespecial org/rusherhack/core/setting/NullSetting.<init> (Ljava/lang/String;)V
      // 691: putfield org/rusherhack/client/impl/Module_6562B6.Ʒ Lorg/rusherhack/core/setting/NullSetting;
      // 694: new org/rusherhack/core/setting/BooleanSetting
      // 697: aload 0
      // 698: dup
      // 699: pop2
      // 69a: dup
      // 69b: sipush 7514
      // 69e: ldc2_w 1714425157324061094
      // 6a1: lload 1
      // 6a2: lxor
      // 6a3: pop2
      // 6a4: pop
      // 6a5: ldc_w "Weather"
      // 6a8: ldc2_w -4030447857947783865
      // 6ab: lload 1
      // 6ac: pop2
      // 6ad: pop2
      // 6ae: checkcast java/lang/String
      // 6b1: bipush 4
      // 6b2: bipush 5
      // 6b3: ixor
      // 6b4: dup
      // 6b5: dup
      // 6b6: pop2
      // 6b7: ldc2_w -4030678424676481414
      // 6ba: lload 1
      // 6bb: pop2
      // 6bc: pop2
      // 6bd: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 6c0: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 6c3: putfield org/rusherhack/client/impl/Module_6562B6.Ǒ Lorg/rusherhack/core/setting/BooleanSetting;
      // 6c6: new org/rusherhack/core/setting/BooleanSetting
      // 6c9: aload 0
      // 6ca: dup
      // 6cb: pop2
      // 6cc: dup
      // 6cd: sipush 19610
      // 6d0: ldc2_w 7986227668895361137
      // 6d3: lload 1
      // 6d4: lxor
      // 6d5: pop2
      // 6d6: pop
      // 6d7: ldc_w "EndFlashes"
      // 6da: ldc2_w -4026531211280152271
      // 6dd: lload 1
      // 6de: pop2
      // 6df: pop2
      // 6e0: checkcast java/lang/String
      // 6e3: bipush 5
      // 6e4: bipush 2
      // 6e5: ishr
      // 6e6: dup
      // 6e7: dup
      // 6e8: pop2
      // 6e9: ldc2_w -4030678424676481414
      // 6ec: lload 1
      // 6ed: pop2
      // 6ee: pop2
      // 6ef: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 6f2: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 6f5: putfield org/rusherhack/client/impl/Module_6562B6.ϳ Lorg/rusherhack/core/setting/BooleanSetting;
      // 6f8: new org/rusherhack/core/setting/BooleanSetting
      // 6fb: aload 0
      // 6fc: dup
      // 6fd: pop2
      // 6fe: dup
      // 6ff: sipush 16118
      // 702: ldc2_w 7672433033529236031
      // 705: lload 1
      // 706: lxor
      // 707: pop2
      // 708: pop
      // 709: ldc_w "Fog"
      // 70c: ldc2_w -4030447857947783865
      // 70f: lload 1
      // 710: pop2
      // 711: pop2
      // 712: checkcast java/lang/String
      // 715: bipush 3
      // 716: bipush 3
      // 717: ixor
      // 718: bipush 1
      // 719: dup
      // 71a: pop2
      // 71b: ldc2_w -4030678424676481414
      // 71e: lload 1
      // 71f: pop2
      // 720: pop2
      // 721: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 724: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 727: putfield org/rusherhack/client/impl/Module_6562B6.ϖ Lorg/rusherhack/core/setting/BooleanSetting;
      // 72a: new org/rusherhack/core/setting/BooleanSetting
      // 72d: aload 0
      // 72e: dup
      // 72f: pop2
      // 730: dup
      // 731: sipush 27844
      // 734: ldc2_w 3463865318141020171
      // 737: lload 1
      // 738: lxor
      // 739: pop2
      // 73a: pop
      // 73b: ldc_w "CaveCulling"
      // 73e: ldc2_w -4026531211280152271
      // 741: lload 1
      // 742: pop2
      // 743: pop2
      // 744: checkcast java/lang/String
      // 747: bipush 3
      // 748: bipush 2
      // 749: ishr
      // 74a: bipush 1
      // 74b: dup
      // 74c: pop2
      // 74d: ldc2_w -4030678424676481414
      // 750: lload 1
      // 751: pop2
      // 752: pop2
      // 753: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 756: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 759: putfield org/rusherhack/client/impl/Module_6562B6.Ι Lorg/rusherhack/core/setting/BooleanSetting;
      // 75c: new org/rusherhack/core/setting/BooleanSetting
      // 75f: aload 0
      // 760: dup
      // 761: pop2
      // 762: dup
      // 763: sipush 30765
      // 766: ldc2_w 3076761611125415106
      // 769: lload 1
      // 76a: lxor
      // 76b: pop2
      // 76c: pop
      // 76d: ldc_w "BeaconBeams"
      // 770: ldc2_w -4030447857947783865
      // 773: lload 1
      // 774: pop2
      // 775: pop2
      // 776: checkcast java/lang/String
      // 779: bipush 3
      // 77a: bipush 4
      // 77b: iand
      // 77c: bipush 1
      // 77d: dup
      // 77e: pop2
      // 77f: ldc2_w -4030678424676481414
      // 782: lload 1
      // 783: pop2
      // 784: pop2
      // 785: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 788: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 78b: putfield org/rusherhack/client/impl/Module_6562B6.ɰ Lorg/rusherhack/core/setting/BooleanSetting;
      // 78e: new org/rusherhack/core/setting/BooleanSetting
      // 791: aload 0
      // 792: dup
      // 793: pop2
      // 794: dup
      // 795: sipush 23702
      // 798: ldc2_w 8308983191599937647
      // 79b: lload 1
      // 79c: lxor
      // 79d: pop2
      // 79e: pop
      // 79f: ldc_w "BlockEntityLimit"
      // 7a2: ldc2_w -4026531211280152271
      // 7a5: lload 1
      // 7a6: pop2
      // 7a7: pop2
      // 7a8: checkcast java/lang/String
      // 7ab: bipush 5
      // 7ac: bipush 3
      // 7ad: ishr
      // 7ae: bipush 1
      // 7af: dup
      // 7b0: pop2
      // 7b1: ldc2_w -4030678424676481414
      // 7b4: lload 1
      // 7b5: pop2
      // 7b6: pop2
      // 7b7: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 7ba: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 7bd: putfield org/rusherhack/client/impl/Module_6562B6.խ Lorg/rusherhack/core/setting/BooleanSetting;
      // 7c0: new org/rusherhack/core/setting/NumberSetting
      // 7c3: aload 0
      // 7c4: dup
      // 7c5: pop2
      // 7c6: dup
      // 7c7: sipush 30480
      // 7ca: ldc2_w 6730838822997218298
      // 7cd: lload 1
      // 7ce: lxor
      // 7cf: pop2
      // 7d0: pop
      // 7d1: ldc_w "Limit"
      // 7d4: ldc2_w -4030447857947783865
      // 7d7: lload 1
      // 7d8: pop2
      // 7d9: pop2
      // 7da: checkcast java/lang/String
      // 7dd: sipush 15259
      // 7e0: ldc2_w 3806963653634726246
      // 7e3: lload 1
      // 7e4: lxor
      // 7e5: invokedynamic c (IJ)I bsm=org/rusherhack/client/impl/Module_6562B6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7ea: bipush 1
      // 7eb: dup
      // 7ec: pop2
      // 7ed: ldc2_w -4026696872351774821
      // 7f0: lload 1
      // 7f1: pop2
      // 7f2: pop2
      // 7f3: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 7f6: bipush 3
      // 7f7: bipush 2
      // 7f8: ishr
      // 7f9: bipush 1
      // 7fa: dup
      // 7fb: pop2
      // 7fc: ldc2_w -4026696872351774821
      // 7ff: lload 1
      // 800: pop2
      // 801: pop2
      // 802: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 805: sipush 7193
      // 808: ldc2_w 4710049391257829099
      // 80b: lload 1
      // 80c: lxor
      // 80d: invokedynamic c (IJ)I bsm=org/rusherhack/client/impl/Module_6562B6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 812: bipush 1
      // 813: dup
      // 814: pop2
      // 815: ldc2_w -4026696872351774821
      // 818: lload 1
      // 819: pop2
      // 81a: pop2
      // 81b: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 81e: invokespecial org/rusherhack/core/setting/NumberSetting.<init> (Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;)V
      // 821: putfield org/rusherhack/client/impl/Module_6562B6.ŋ Lorg/rusherhack/core/setting/NumberSetting;
      // 824: new org/rusherhack/core/setting/NumberSetting
      // 827: aload 0
      // 828: dup
      // 829: pop2
      // 82a: dup
      // 82b: sipush 21469
      // 82e: ldc2_w 531127753267902261
      // 831: lload 1
      // 832: lxor
      // 833: pop2
      // 834: pop
      // 835: ldc_w "Range"
      // 838: ldc2_w -4026531211280152271
      // 83b: lload 1
      // 83c: pop2
      // 83d: pop2
      // 83e: checkcast java/lang/String
      // 841: sipush 9335
      // 844: ldc2_w 3777321540538467975
      // 847: lload 1
      // 848: lxor
      // 849: invokedynamic c (IJ)I bsm=org/rusherhack/client/impl/Module_6562B6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84e: bipush 1
      // 84f: dup
      // 850: pop2
      // 851: ldc2_w -4026696872351774821
      // 854: lload 1
      // 855: pop2
      // 856: pop2
      // 857: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 85a: bipush 3
      // 85b: bipush 2
      // 85c: ishr
      // 85d: bipush 1
      // 85e: dup
      // 85f: pop2
      // 860: ldc2_w -4026696872351774821
      // 863: lload 1
      // 864: pop2
      // 865: pop2
      // 866: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 869: sipush 3272
      // 86c: ldc2_w 1326296115030830642
      // 86f: lload 1
      // 870: lxor
      // 871: invokedynamic c (IJ)I bsm=org/rusherhack/client/impl/Module_6562B6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 876: bipush 1
      // 877: dup
      // 878: pop2
      // 879: ldc2_w -4026696872351774821
      // 87c: lload 1
      // 87d: pop2
      // 87e: pop2
      // 87f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 882: invokespecial org/rusherhack/core/setting/NumberSetting.<init> (Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Ljava/lang/Number;)V
      // 885: putfield org/rusherhack/client/impl/Module_6562B6.â Lorg/rusherhack/core/setting/NumberSetting;
      // 888: new org/rusherhack/core/setting/BooleanSetting
      // 88b: aload 0
      // 88c: dup
      // 88d: pop2
      // 88e: dup
      // 88f: sipush 15097
      // 892: ldc2_w 691827322389110317
      // 895: lload 1
      // 896: lxor
      // 897: pop2
      // 898: pop
      // 899: ldc_w "SignText"
      // 89c: ldc2_w -4030447857947783865
      // 89f: lload 1
      // 8a0: pop2
      // 8a1: pop2
      // 8a2: checkcast java/lang/String
      // 8a5: bipush 3
      // 8a6: bipush 2
      // 8a7: ishr
      // 8a8: bipush 1
      // 8a9: dup
      // 8aa: pop2
      // 8ab: ldc2_w -4030678424676481414
      // 8ae: lload 1
      // 8af: pop2
      // 8b0: pop2
      // 8b1: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 8b4: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 8b7: putfield org/rusherhack/client/impl/Module_6562B6.ɒ Lorg/rusherhack/core/setting/BooleanSetting;
      // 8ba: new org/rusherhack/core/setting/NullSetting
      // 8bd: aload 0
      // 8be: dup
      // 8bf: pop2
      // 8c0: dup
      // 8c1: sipush 3206
      // 8c4: ldc2_w 2521218079015774292
      // 8c7: lload 1
      // 8c8: lxor
      // 8c9: pop2
      // 8ca: pop
      // 8cb: ldc_w "Particles"
      // 8ce: ldc2_w -4026531211280152271
      // 8d1: lload 1
      // 8d2: pop2
      // 8d3: pop2
      // 8d4: checkcast java/lang/String
      // 8d7: invokespecial org/rusherhack/core/setting/NullSetting.<init> (Ljava/lang/String;)V
      // 8da: putfield org/rusherhack/client/impl/Module_6562B6.Ռ Lorg/rusherhack/core/setting/NullSetting;
      // 8dd: new org/rusherhack/core/setting/BooleanSetting
      // 8e0: aload 0
      // 8e1: dup
      // 8e2: pop2
      // 8e3: dup
      // 8e4: sipush 17044
      // 8e7: ldc2_w 6678022710367905399
      // 8ea: lload 1
      // 8eb: lxor
      // 8ec: pop2
      // 8ed: pop
      // 8ee: ldc_w "Fireworks"
      // 8f1: ldc2_w -4030447857947783865
      // 8f4: lload 1
      // 8f5: pop2
      // 8f6: pop2
      // 8f7: checkcast java/lang/String
      // 8fa: bipush 3
      // 8fb: bipush 1
      // 8fc: ishr
      // 8fd: dup
      // 8fe: dup
      // 8ff: pop2
      // 900: ldc2_w -4030678424676481414
      // 903: lload 1
      // 904: pop2
      // 905: pop2
      // 906: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 909: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 90c: putfield org/rusherhack/client/impl/Module_6562B6.Ƒ Lorg/rusherhack/core/setting/BooleanSetting;
      // 90f: new org/rusherhack/core/setting/BooleanSetting
      // 912: aload 0
      // 913: dup
      // 914: pop2
      // 915: dup
      // 916: sipush 6917
      // 919: ldc2_w 1393954597696946162
      // 91c: lload 1
      // 91d: lxor
      // 91e: pop2
      // 91f: pop
      // 920: ldc_w "Barriers"
      // 923: ldc2_w -4026531211280152271
      // 926: lload 1
      // 927: pop2
      // 928: pop2
      // 929: checkcast java/lang/String
      // 92c: bipush 2
      // 92d: bipush 5
      // 92e: iand
      // 92f: bipush 1
      // 930: dup
      // 931: pop2
      // 932: ldc2_w -4030678424676481414
      // 935: lload 1
      // 936: pop2
      // 937: pop2
      // 938: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 93b: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 93e: putfield org/rusherhack/client/impl/Module_6562B6.Ҋ Lorg/rusherhack/core/setting/BooleanSetting;
      // 941: new org/rusherhack/core/setting/BooleanSetting
      // 944: aload 0
      // 945: dup
      // 946: pop2
      // 947: dup
      // 948: sipush 14754
      // 94b: ldc2_w 2626802279974346094
      // 94e: lload 1
      // 94f: lxor
      // 950: pop2
      // 951: pop
      // 952: ldc_w "Explosions"
      // 955: ldc2_w -4030447857947783865
      // 958: lload 1
      // 959: pop2
      // 95a: pop2
      // 95b: checkcast java/lang/String
      // 95e: bipush 3
      // 95f: bipush 3
      // 960: ixor
      // 961: bipush 1
      // 962: dup
      // 963: pop2
      // 964: ldc2_w -4030678424676481414
      // 967: lload 1
      // 968: pop2
      // 969: pop2
      // 96a: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 96d: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 970: putfield org/rusherhack/client/impl/Module_6562B6.ժ Lorg/rusherhack/core/setting/BooleanSetting;
      // 973: new org/rusherhack/core/setting/BooleanSetting
      // 976: aload 0
      // 977: dup
      // 978: pop2
      // 979: dup
      // 97a: sipush 4867
      // 97d: ldc2_w 5300298506744248285
      // 980: lload 1
      // 981: lxor
      // 982: pop2
      // 983: pop
      // 984: ldc_w "BlockBreak"
      // 987: ldc2_w -4026531211280152271
      // 98a: lload 1
      // 98b: pop2
      // 98c: pop2
      // 98d: checkcast java/lang/String
      // 990: bipush 3
      // 991: bipush 2
      // 992: ishr
      // 993: bipush 1
      // 994: dup
      // 995: pop2
      // 996: ldc2_w -4030678424676481414
      // 999: lload 1
      // 99a: pop2
      // 99b: pop2
      // 99c: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 99f: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 9a2: putfield org/rusherhack/client/impl/Module_6562B6.Ѝ Lorg/rusherhack/core/setting/BooleanSetting;
      // 9a5: new org/rusherhack/core/setting/BooleanSetting
      // 9a8: aload 0
      // 9a9: dup
      // 9aa: pop2
      // 9ab: dup
      // 9ac: sipush 12509
      // 9af: ldc2_w 8880133731399078961
      // 9b2: lload 1
      // 9b3: lxor
      // 9b4: pop2
      // 9b5: pop
      // 9b6: ldc_w "Eating"
      // 9b9: ldc2_w -4030447857947783865
      // 9bc: lload 1
      // 9bd: pop2
      // 9be: pop2
      // 9bf: checkcast java/lang/String
      // 9c2: bipush 3
      // 9c3: bipush 2
      // 9c4: ishr
      // 9c5: bipush 1
      // 9c6: dup
      // 9c7: pop2
      // 9c8: ldc2_w -4030678424676481414
      // 9cb: lload 1
      // 9cc: pop2
      // 9cd: pop2
      // 9ce: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 9d1: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 9d4: putfield org/rusherhack/client/impl/Module_6562B6.Ū Lorg/rusherhack/core/setting/BooleanSetting;
      // 9d7: new org/rusherhack/core/setting/BooleanSetting
      // 9da: aload 0
      // 9db: dup
      // 9dc: pop2
      // 9dd: dup
      // 9de: sipush 3382
      // 9e1: ldc2_w 824574359346817514
      // 9e4: lload 1
      // 9e5: lxor
      // 9e6: pop2
      // 9e7: pop
      // 9e8: ldc_w "Criticals"
      // 9eb: ldc2_w -4026531211280152271
      // 9ee: lload 1
      // 9ef: pop2
      // 9f0: pop2
      // 9f1: checkcast java/lang/String
      // 9f4: bipush 2
      // 9f5: bipush 5
      // 9f6: iand
      // 9f7: bipush 1
      // 9f8: dup
      // 9f9: pop2
      // 9fa: ldc2_w -4030678424676481414
      // 9fd: lload 1
      // 9fe: pop2
      // 9ff: pop2
      // a00: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // a03: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // a06: putfield org/rusherhack/client/impl/Module_6562B6.Р Lorg/rusherhack/core/setting/BooleanSetting;
      // a09: new org/rusherhack/core/setting/BooleanSetting
      // a0c: aload 0
      // a0d: dup
      // a0e: pop2
      // a0f: dup
      // a10: sipush 6252
      // a13: ldc2_w 1528594980673174675
      // a16: lload 1
      // a17: lxor
      // a18: pop2
      // a19: pop
      // a1a: ldc_w "PotionEffects"
      // a1d: ldc2_w -4030447857947783865
      // a20: lload 1
      // a21: pop2
      // a22: pop2
      // a23: checkcast java/lang/String
      // a26: bipush 3
      // a27: bipush 3
      // a28: ixor
      // a29: bipush 1
      // a2a: dup
      // a2b: pop2
      // a2c: ldc2_w -4030678424676481414
      // a2f: lload 1
      // a30: pop2
      // a31: pop2
      // a32: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // a35: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // a38: putfield org/rusherhack/client/impl/Module_6562B6.ҩ Lorg/rusherhack/core/setting/BooleanSetting;
      // a3b: new org/rusherhack/core/setting/BooleanSetting
      // a3e: aload 0
      // a3f: dup
      // a40: pop2
      // a41: dup
      // a42: sipush 27957
      // a45: ldc2_w 2907913458794842566
      // a48: lload 1
      // a49: lxor
      // a4a: pop2
      // a4b: pop
      // a4c: ldc_w "TotemPops"
      // a4f: ldc2_w -4026531211280152271
      // a52: lload 1
      // a53: pop2
      // a54: pop2
      // a55: checkcast java/lang/String
      // a58: bipush 2
      // a59: bipush 5
      // a5a: iand
      // a5b: bipush 1
      // a5c: dup
      // a5d: pop2
      // a5e: ldc2_w -4030678424676481414
      // a61: lload 1
      // a62: pop2
      // a63: pop2
      // a64: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // a67: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // a6a: putfield org/rusherhack/client/impl/Module_6562B6.ċ Lorg/rusherhack/core/setting/BooleanSetting;
      // a6d: new org/rusherhack/core/setting/BooleanSetting
      // a70: aload 0
      // a71: dup
      // a72: pop2
      // a73: dup
      // a74: sipush 31878
      // a77: ldc2_w 8046041959610996831
      // a7a: lload 1
      // a7b: lxor
      // a7c: pop2
      // a7d: pop
      // a7e: ldc_w "Sprinting"
      // a81: ldc2_w -4030447857947783865
      // a84: lload 1
      // a85: pop2
      // a86: pop2
      // a87: checkcast java/lang/String
      // a8a: bipush 3
      // a8b: bipush 2
      // a8c: ishr
      // a8d: bipush 1
      // a8e: dup
      // a8f: pop2
      // a90: ldc2_w -4030678424676481414
      // a93: lload 1
      // a94: pop2
      // a95: pop2
      // a96: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // a99: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // a9c: putfield org/rusherhack/client/impl/Module_6562B6.Ɗ Lorg/rusherhack/core/setting/BooleanSetting;
      // a9f: new org/rusherhack/core/setting/BooleanSetting
      // aa2: aload 0
      // aa3: dup
      // aa4: pop2
      // aa5: dup
      // aa6: sipush 26926
      // aa9: ldc2_w 5613958276753182197
      // aac: lload 1
      // aad: lxor
      // aae: pop2
      // aaf: pop
      // ab0: ldc_w "FallingLeaves"
      // ab3: ldc2_w -4026531211280152271
      // ab6: lload 1
      // ab7: pop2
      // ab8: pop2
      // ab9: checkcast java/lang/String
      // abc: bipush 3
      // abd: bipush 3
      // abe: ixor
      // abf: bipush 1
      // ac0: dup
      // ac1: pop2
      // ac2: ldc2_w -4030678424676481414
      // ac5: lload 1
      // ac6: pop2
      // ac7: pop2
      // ac8: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // acb: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // ace: putfield org/rusherhack/client/impl/Module_6562B6.Վ Lorg/rusherhack/core/setting/BooleanSetting;
      // ad1: aload 0
      // ad2: dup
      // ad3: dup_x1
      // ad4: bipush 3
      // ad5: bipush 3
      // ad6: ixor
      // ad7: bipush 1
      // ad8: dup
      // ad9: pop2
      // ada: ldc2_w -4027903702894839324
      // add: lload 1
      // ade: pop2
      // adf: pop2
      // ae0: putfield org/rusherhack/client/impl/Module_6562B6.b I
      // ae3: ldc2_w -4028412699405006111
      // ae6: lload 1
      // ae7: pop2
      // ae8: pop2
      // ae9: putstatic org/rusherhack/client/impl/Module_6562B6.Ƥ Lorg/rusherhack/client/impl/Module_6562B6;
      // aec: ldc2_w -4029043150102576431
      // aef: lload 1
      // af0: pop2
      // af1: pop2
      // af2: getfield org/rusherhack/client/impl/Module_6562B6.β Lorg/rusherhack/core/setting/NullSetting;
      // af5: bipush 5
      // af6: bipush 1
      // af7: dup
      // af8: pop2
      // af9: anewarray 105
      // afc: bipush 1
      // afd: dup
      // afe: pop2
      // aff: dup
      // b00: bipush 3
      // b01: bipush 2
      // b02: ishr
      // b03: bipush 1
      // b04: dup
      // b05: pop2
      // b06: aload 0
      // b07: ldc2_w -4029918128443106463
      // b0a: lload 1
      // b0b: pop2
      // b0c: pop2
      // b0d: getfield org/rusherhack/client/impl/Module_6562B6.ǉ Lorg/rusherhack/core/setting/BooleanSetting;
      // b10: aastore
      // b11: dup
      // b12: bipush 3
      // b13: bipush 1
      // b14: ishr
      // b15: dup
      // b16: dup
      // b17: pop2
      // b18: aload 0
      // b19: ldc2_w -4031403016980095514
      // b1c: lload 1
      // b1d: pop2
      // b1e: pop2
      // b1f: getfield org/rusherhack/client/impl/Module_6562B6.ќ Lorg/rusherhack/core/setting/BooleanSetting;
      // b22: aastore
      // b23: dup
      // b24: bipush 2
      // b25: bipush 1
      // b26: dup
      // b27: pop2
      // b28: aload 0
      // b29: ldc2_w -4024552700291660568
      // b2c: lload 1
      // b2d: pop2
      // b2e: pop2
      // b2f: getfield org/rusherhack/client/impl/Module_6562B6.Ί Lorg/rusherhack/core/setting/BooleanSetting;
      // b32: aastore
      // b33: dup
      // b34: bipush 3
      // b35: bipush 1
      // b36: dup
      // b37: pop2
      // b38: aload 0
      // b39: ldc2_w -4027433213080232832
      // b3c: lload 1
      // b3d: pop2
      // b3e: pop2
      // b3f: getfield org/rusherhack/client/impl/Module_6562B6.ɵ Lorg/rusherhack/core/setting/BooleanSetting;
      // b42: aastore
      // b43: dup
      // b44: bipush 4
      // b45: bipush 1
      // b46: dup
      // b47: pop2
      // b48: aload 0
      // b49: ldc2_w -4025465805321966462
      // b4c: lload 1
      // b4d: pop2
      // b4e: pop2
      // b4f: getfield org/rusherhack/client/impl/Module_6562B6.ʆ Lorg/rusherhack/core/setting/BooleanSetting;
      // b52: aastore
      // b53: ldc2_w -4031826547544988590
      // b56: lload 1
      // b57: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_6562B6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b5c: ldc2_w -4022864016112140820
      // b5f: lload 1
      // b60: pop2
      // b61: pop2
      // b62: invokestatic org/rusherhack/client/impl/Module_1796C2.Շ ()Ljava/lang/String;
      // b65: aload 0
      // b66: ldc2_w -4027767418492446000
      // b69: lload 1
      // b6a: pop2
      // b6b: pop2
      // b6c: getfield org/rusherhack/client/impl/Module_6562B6.ŏ Lorg/rusherhack/core/setting/NullSetting;
      // b6f: sipush 10032
      // b72: ldc2_w 2741692520981104072
      // b75: lload 1
      // b76: lxor
      // b77: invokedynamic c (IJ)I bsm=org/rusherhack/client/impl/Module_6562B6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b7c: bipush 1
      // b7d: dup
      // b7e: pop2
      // b7f: anewarray 105
      // b82: bipush 1
      // b83: dup
      // b84: pop2
      // b85: dup
      // b86: bipush 3
      // b87: bipush 4
      // b88: iand
      // b89: bipush 1
      // b8a: dup
      // b8b: pop2
      // b8c: aload 0
      // b8d: ldc2_w -4026855949001014835
      // b90: lload 1
      // b91: pop2
      // b92: pop2
      // b93: getfield org/rusherhack/client/impl/Module_6562B6.Ϥ Lorg/rusherhack/core/setting/BooleanSetting;
      // b96: aastore
      // b97: dup
      // b98: bipush 4
      // b99: bipush 5
      // b9a: ixor
      // b9b: dup
      // b9c: dup
      // b9d: pop2
      // b9e: aload 0
      // b9f: ldc2_w -4025326284392355894
      // ba2: lload 1
      // ba3: pop2
      // ba4: pop2
      // ba5: getfield org/rusherhack/client/impl/Module_6562B6.ϴ Lorg/rusherhack/core/setting/BooleanSetting;
      // ba8: aastore
      // ba9: dup
      // baa: bipush 2
      // bab: bipush 1
      // bac: dup
      // bad: pop2
      // bae: aload 0
      // baf: ldc2_w -4022951789609092628
      // bb2: lload 1
      // bb3: pop2
      // bb4: pop2
      // bb5: getfield org/rusherhack/client/impl/Module_6562B6.Ϸ Lorg/rusherhack/core/setting/BooleanSetting;
      // bb8: aastore
      // bb9: dup
      // bba: bipush 3
      // bbb: bipush 1
      // bbc: dup
      // bbd: pop2
      // bbe: aload 0
      // bbf: ldc2_w -4025289728677546565
      // bc2: lload 1
      // bc3: pop2
      // bc4: pop2
      // bc5: getfield org/rusherhack/client/impl/Module_6562B6.ү Lorg/rusherhack/core/setting/BooleanSetting;
      // bc8: aastore
      // bc9: dup
      // bca: bipush 4
      // bcb: bipush 1
      // bcc: dup
      // bcd: pop2
      // bce: aload 0
      // bcf: ldc2_w -4024383434084087511
      // bd2: lload 1
      // bd3: pop2
      // bd4: pop2
      // bd5: getfield org/rusherhack/client/impl/Module_6562B6.ɑ Lorg/rusherhack/core/setting/BooleanSetting;
      // bd8: aastore
      // bd9: dup
      // bda: bipush 5
      // bdb: bipush 1
      // bdc: dup
      // bdd: pop2
      // bde: aload 0
      // bdf: ldc2_w -4025845294853820648
      // be2: lload 1
      // be3: pop2
      // be4: pop2
      // be5: getfield org/rusherhack/client/impl/Module_6562B6.Ւ Lorg/rusherhack/core/setting/BooleanSetting;
      // be8: aastore
      // be9: ldc2_w -4031826547544988590
      // bec: lload 1
      // bed: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_6562B6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bf2: astore 3
      // bf3: aload 0
      // bf4: ldc2_w -4026744342934369369
      // bf7: lload 1
      // bf8: pop2
      // bf9: pop2
      // bfa: getfield org/rusherhack/client/impl/Module_6562B6.ƹ Lorg/rusherhack/core/setting/NullSetting;
      // bfd: sipush 5305
      // c00: ldc2_w 3169427672702891594
      // c03: lload 1
      // c04: lxor
      // c05: invokedynamic c (IJ)I bsm=org/rusherhack/client/impl/Module_6562B6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c0a: bipush 1
      // c0b: dup
      // c0c: pop2
      // c0d: anewarray 105
      // c10: bipush 1
      // c11: dup
      // c12: pop2
      // c13: dup
      // c14: bipush 5
      // c15: bipush 3
      // c16: ishr
      // c17: bipush 1
      // c18: dup
      // c19: pop2
      // c1a: aload 0
      // c1b: ldc2_w -4028798200688968019
      // c1e: lload 1
      // c1f: pop2
      // c20: pop2
      // c21: getfield org/rusherhack/client/impl/Module_6562B6.G Lorg/rusherhack/core/setting/BooleanSetting;
      // c24: aastore
      // c25: dup
      // c26: bipush 4
      // c27: bipush 5
      // c28: ixor
      // c29: dup
      // c2a: dup
      // c2b: pop2
      // c2c: aload 0
      // c2d: ldc2_w -4025011992319424556
      // c30: lload 1
      // c31: pop2
      // c32: pop2
      // c33: getfield org/rusherhack/client/impl/Module_6562B6.ս Lorg/rusherhack/core/setting/BooleanSetting;
      // c36: aastore
      // c37: dup
      // c38: bipush 2
      // c39: bipush 1
      // c3a: dup
      // c3b: pop2
      // c3c: aload 0
      // c3d: ldc2_w -4028849576775247509
      // c40: lload 1
      // c41: pop2
      // c42: pop2
      // c43: getfield org/rusherhack/client/impl/Module_6562B6.Ի Lorg/rusherhack/core/setting/BooleanSetting;
      // c46: aastore
      // c47: dup
      // c48: bipush 3
      // c49: bipush 1
      // c4a: dup
      // c4b: pop2
      // c4c: aload 0
      // c4d: ldc2_w -4031606561175179792
      // c50: lload 1
      // c51: pop2
      // c52: pop2
      // c53: getfield org/rusherhack/client/impl/Module_6562B6.Օ Lorg/rusherhack/core/setting/BooleanSetting;
      // c56: aastore
      // c57: dup
      // c58: bipush 4
      // c59: bipush 1
      // c5a: dup
      // c5b: pop2
      // c5c: aload 0
      // c5d: ldc2_w -4028746135287603045
      // c60: lload 1
      // c61: pop2
      // c62: pop2
      // c63: getfield org/rusherhack/client/impl/Module_6562B6.ű Lorg/rusherhack/core/setting/BooleanSetting;
      // c66: aastore
      // c67: dup
      // c68: bipush 5
      // c69: bipush 1
      // c6a: dup
      // c6b: pop2
      // c6c: aload 0
      // c6d: ldc2_w -4023225716418583692
      // c70: lload 1
      // c71: pop2
      // c72: pop2
      // c73: getfield org/rusherhack/client/impl/Module_6562B6.ǝ Lorg/rusherhack/core/setting/BooleanSetting;
      // c76: aastore
      // c77: dup
      // c78: sipush 17153
      // c7b: ldc2_w 8963176021842813424
      // c7e: lload 1
      // c7f: lxor
      // c80: invokedynamic c (IJ)I bsm=org/rusherhack/client/impl/Module_6562B6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c85: bipush 1
      // c86: dup
      // c87: pop2
      // c88: aload 0
      // c89: ldc2_w -4025158064079507181
      // c8c: lload 1
      // c8d: pop2
      // c8e: pop2
      // c8f: getfield org/rusherhack/client/impl/Module_6562B6.Ѫ Lorg/rusherhack/core/setting/BooleanSetting;
      // c92: aastore
      // c93: dup
      // c94: sipush 11717
      // c97: ldc2_w 7188201772513988401
      // c9a: lload 1
      // c9b: lxor
      // c9c: invokedynamic c (IJ)I bsm=org/rusherhack/client/impl/Module_6562B6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ca1: bipush 1
      // ca2: dup
      // ca3: pop2
      // ca4: aload 0
      // ca5: ldc2_w -4030071590494398165
      // ca8: lload 1
      // ca9: pop2
      // caa: pop2
      // cab: getfield org/rusherhack/client/impl/Module_6562B6.ϲ Lorg/rusherhack/core/setting/BooleanSetting;
      // cae: aastore
      // caf: ldc2_w -4031826547544988590
      // cb2: lload 1
      // cb3: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_6562B6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cb8: aload 0
      // cb9: ldc2_w -4023918244676677176
      // cbc: lload 1
      // cbd: pop2
      // cbe: pop2
      // cbf: getfield org/rusherhack/client/impl/Module_6562B6.Ʒ Lorg/rusherhack/core/setting/NullSetting;
      // cc2: sipush 9158
      // cc5: ldc2_w 2042392346775093562
      // cc8: lload 1
      // cc9: lxor
      // cca: invokedynamic c (IJ)I bsm=org/rusherhack/client/impl/Module_6562B6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ccf: bipush 1
      // cd0: dup
      // cd1: pop2
      // cd2: anewarray 105
      // cd5: bipush 1
      // cd6: dup
      // cd7: pop2
      // cd8: dup
      // cd9: bipush 5
      // cda: bipush 3
      // cdb: ishr
      // cdc: bipush 1
      // cdd: dup
      // cde: pop2
      // cdf: aload 0
      // ce0: ldc2_w -4029971760645392943
      // ce3: lload 1
      // ce4: pop2
      // ce5: pop2
      // ce6: getfield org/rusherhack/client/impl/Module_6562B6.Ǒ Lorg/rusherhack/core/setting/BooleanSetting;
      // ce9: aastore
      // cea: dup
      // ceb: bipush 3
      // cec: bipush 5
      // ced: iand
      // cee: dup
      // cef: dup
      // cf0: pop2
      // cf1: aload 0
      // cf2: ldc2_w -4025602240193262392
      // cf5: lload 1
      // cf6: pop2
      // cf7: pop2
      // cf8: getfield org/rusherhack/client/impl/Module_6562B6.ϳ Lorg/rusherhack/core/setting/BooleanSetting;
      // cfb: aastore
      // cfc: dup
      // cfd: bipush 2
      // cfe: bipush 1
      // cff: dup
      // d00: pop2
      // d01: aload 0
      // d02: ldc2_w -4027529327117170554
      // d05: lload 1
      // d06: pop2
      // d07: pop2
      // d08: getfield org/rusherhack/client/impl/Module_6562B6.ϖ Lorg/rusherhack/core/setting/BooleanSetting;
      // d0b: aastore
      // d0c: dup
      // d0d: bipush 3
      // d0e: bipush 1
      // d0f: dup
      // d10: pop2
      // d11: aload 0
      // d12: ldc2_w -4029860430247090962
      // d15: lload 1
      // d16: pop2
      // d17: pop2
      // d18: getfield org/rusherhack/client/impl/Module_6562B6.ɰ Lorg/rusherhack/core/setting/BooleanSetting;
      // d1b: aastore
      // d1c: dup
      // d1d: bipush 4
      // d1e: bipush 1
      // d1f: dup
      // d20: pop2
      // d21: aload 0
      // d22: ldc2_w -4029758294214010069
      // d25: lload 1
      // d26: pop2
      // d27: pop2
      // d28: getfield org/rusherhack/client/impl/Module_6562B6.Ι Lorg/rusherhack/core/setting/BooleanSetting;
      // d2b: aastore
      // d2c: dup
      // d2d: bipush 5
      // d2e: bipush 1
      // d2f: dup
      // d30: pop2
      // d31: aload 0
      // d32: ldc2_w -4027033954269845439
      // d35: lload 1
      // d36: pop2
      // d37: pop2
      // d38: getfield org/rusherhack/client/impl/Module_6562B6.խ Lorg/rusherhack/core/setting/BooleanSetting;
      // d3b: aastore
      // d3c: dup
      // d3d: sipush 17153
      // d40: ldc2_w 8963176021842813424
      // d43: lload 1
      // d44: lxor
      // d45: invokedynamic c (IJ)I bsm=org/rusherhack/client/impl/Module_6562B6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d4a: bipush 1
      // d4b: dup
      // d4c: pop2
      // d4d: aload 0
      // d4e: ldc2_w -4026455475454478088
      // d51: lload 1
      // d52: pop2
      // d53: pop2
      // d54: getfield org/rusherhack/client/impl/Module_6562B6.ɒ Lorg/rusherhack/core/setting/BooleanSetting;
      // d57: aastore
      // d58: ldc2_w -4031826547544988590
      // d5b: lload 1
      // d5c: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_6562B6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d61: aload 0
      // d62: ldc2_w -4023607657573985083
      // d65: lload 1
      // d66: pop2
      // d67: pop2
      // d68: getfield org/rusherhack/client/impl/Module_6562B6.Ռ Lorg/rusherhack/core/setting/NullSetting;
      // d6b: sipush 4554
      // d6e: ldc2_w 3916849600563721021
      // d71: lload 1
      // d72: lxor
      // d73: invokedynamic c (IJ)I bsm=org/rusherhack/client/impl/Module_6562B6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d78: bipush 1
      // d79: dup
      // d7a: pop2
      // d7b: anewarray 105
      // d7e: bipush 1
      // d7f: dup
      // d80: pop2
      // d81: dup
      // d82: bipush 5
      // d83: bipush 3
      // d84: ishr
      // d85: bipush 1
      // d86: dup
      // d87: pop2
      // d88: aload 0
      // d89: ldc2_w -4031332009337806773
      // d8c: lload 1
      // d8d: pop2
      // d8e: pop2
      // d8f: getfield org/rusherhack/client/impl/Module_6562B6.Ƒ Lorg/rusherhack/core/setting/BooleanSetting;
      // d92: aastore
      // d93: dup
      // d94: bipush 2
      // d95: bipush 3
      // d96: ixor
      // d97: dup
      // d98: dup
      // d99: pop2
      // d9a: aload 0
      // d9b: ldc2_w -4025774459216819488
      // d9e: lload 1
      // d9f: pop2
      // da0: pop2
      // da1: getfield org/rusherhack/client/impl/Module_6562B6.Ҋ Lorg/rusherhack/core/setting/BooleanSetting;
      // da4: aastore
      // da5: dup
      // da6: bipush 2
      // da7: bipush 1
      // da8: dup
      // da9: pop2
      // daa: aload 0
      // dab: ldc2_w -4030611497251707267
      // dae: lload 1
      // daf: pop2
      // db0: pop2
      // db1: getfield org/rusherhack/client/impl/Module_6562B6.ժ Lorg/rusherhack/core/setting/BooleanSetting;
      // db4: aastore
      // db5: dup
      // db6: bipush 3
      // db7: bipush 1
      // db8: dup
      // db9: pop2
      // dba: aload 0
      // dbb: ldc2_w -4025575768091445191
      // dbe: lload 1
      // dbf: pop2
      // dc0: pop2
      // dc1: getfield org/rusherhack/client/impl/Module_6562B6.Ѝ Lorg/rusherhack/core/setting/BooleanSetting;
      // dc4: aastore
      // dc5: dup
      // dc6: bipush 4
      // dc7: bipush 1
      // dc8: dup
      // dc9: pop2
      // dca: aload 0
      // dcb: ldc2_w -4024411986465864231
      // dce: lload 1
      // dcf: pop2
      // dd0: pop2
      // dd1: getfield org/rusherhack/client/impl/Module_6562B6.Ū Lorg/rusherhack/core/setting/BooleanSetting;
      // dd4: aastore
      // dd5: dup
      // dd6: bipush 5
      // dd7: bipush 1
      // dd8: dup
      // dd9: pop2
      // dda: aload 0
      // ddb: ldc2_w -4030170206093528038
      // dde: lload 1
      // ddf: pop2
      // de0: pop2
      // de1: getfield org/rusherhack/client/impl/Module_6562B6.Р Lorg/rusherhack/core/setting/BooleanSetting;
      // de4: aastore
      // de5: dup
      // de6: sipush 17153
      // de9: ldc2_w 8963176021842813424
      // dec: lload 1
      // ded: lxor
      // dee: invokedynamic c (IJ)I bsm=org/rusherhack/client/impl/Module_6562B6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // df3: bipush 1
      // df4: dup
      // df5: pop2
      // df6: aload 0
      // df7: ldc2_w -4030420708815541417
      // dfa: lload 1
      // dfb: pop2
      // dfc: pop2
      // dfd: getfield org/rusherhack/client/impl/Module_6562B6.ҩ Lorg/rusherhack/core/setting/BooleanSetting;
      // e00: aastore
      // e01: dup
      // e02: sipush 9158
      // e05: ldc2_w 2042392346775093562
      // e08: lload 1
      // e09: lxor
      // e0a: invokedynamic c (IJ)I bsm=org/rusherhack/client/impl/Module_6562B6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e0f: bipush 1
      // e10: dup
      // e11: pop2
      // e12: aload 0
      // e13: ldc2_w -4030556527272196027
      // e16: lload 1
      // e17: pop2
      // e18: pop2
      // e19: getfield org/rusherhack/client/impl/Module_6562B6.ċ Lorg/rusherhack/core/setting/BooleanSetting;
      // e1c: aastore
      // e1d: dup
      // e1e: sipush 21277
      // e21: ldc2_w 6113325368725631467
      // e24: lload 1
      // e25: lxor
      // e26: invokedynamic c (IJ)I bsm=org/rusherhack/client/impl/Module_6562B6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e2b: bipush 1
      // e2c: dup
      // e2d: pop2
      // e2e: aload 0
      // e2f: ldc2_w -4029267311452063550
      // e32: lload 1
      // e33: pop2
      // e34: pop2
      // e35: getfield org/rusherhack/client/impl/Module_6562B6.Ɗ Lorg/rusherhack/core/setting/BooleanSetting;
      // e38: aastore
      // e39: dup
      // e3a: sipush 15211
      // e3d: ldc2_w 5338805759916480914
      // e40: lload 1
      // e41: lxor
      // e42: invokedynamic c (IJ)I bsm=org/rusherhack/client/impl/Module_6562B6.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e47: bipush 1
      // e48: dup
      // e49: pop2
      // e4a: aload 0
      // e4b: ldc2_w -4026965030424613977
      // e4e: lload 1
      // e4f: pop2
      // e50: pop2
      // e51: getfield org/rusherhack/client/impl/Module_6562B6.Վ Lorg/rusherhack/core/setting/BooleanSetting;
      // e54: aastore
      // e55: ldc2_w -4031826547544988590
      // e58: lload 1
      // e59: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_6562B6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e5e: aload 0
      // e5f: ldc2_w -4027033954269845439
      // e62: lload 1
      // e63: pop2
      // e64: pop2
      // e65: getfield org/rusherhack/client/impl/Module_6562B6.խ Lorg/rusherhack/core/setting/BooleanSetting;
      // e68: bipush 2
      // e69: bipush 1
      // e6a: dup
      // e6b: pop2
      // e6c: anewarray 105
      // e6f: bipush 1
      // e70: dup
      // e71: pop2
      // e72: dup
      // e73: bipush 2
      // e74: bipush 5
      // e75: iand
      // e76: bipush 1
      // e77: dup
      // e78: pop2
      // e79: aload 0
      // e7a: ldc2_w -4029382105628432696
      // e7d: lload 1
      // e7e: pop2
      // e7f: pop2
      // e80: getfield org/rusherhack/client/impl/Module_6562B6.ŋ Lorg/rusherhack/core/setting/NumberSetting;
      // e83: aastore
      // e84: dup
      // e85: bipush 3
      // e86: bipush 1
      // e87: ishr
      // e88: dup
      // e89: dup
      // e8a: pop2
      // e8b: aload 0
      // e8c: ldc2_w -4023688703954105219
      // e8f: lload 1
      // e90: pop2
      // e91: pop2
      // e92: getfield org/rusherhack/client/impl/Module_6562B6.â Lorg/rusherhack/core/setting/NumberSetting;
      // e95: aastore
      // e96: ldc2_w -4031826547544988590
      // e99: lload 1
      // e9a: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_6562B6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e9f: aload 0
      // ea0: ldc2_w -4025011992319424556
      // ea3: lload 1
      // ea4: pop2
      // ea5: pop2
      // ea6: getfield org/rusherhack/client/impl/Module_6562B6.ս Lorg/rusherhack/core/setting/BooleanSetting;
      // ea9: bipush 4
      // eaa: bipush 1
      // eab: dup
      // eac: pop2
      // ead: anewarray 105
      // eb0: bipush 1
      // eb1: dup
      // eb2: pop2
      // eb3: dup
      // eb4: bipush 3
      // eb5: bipush 2
      // eb6: ishr
      // eb7: bipush 1
      // eb8: dup
      // eb9: pop2
      // eba: aload 0
      // ebb: ldc2_w -4026130832290849115
      // ebe: lload 1
      // ebf: pop2
      // ec0: pop2
      // ec1: getfield org/rusherhack/client/impl/Module_6562B6.Ƀ Lorg/rusherhack/core/setting/NumberSetting;
      // ec4: aastore
      // ec5: dup
      // ec6: bipush 2
      // ec7: bipush 3
      // ec8: ixor
      // ec9: dup
      // eca: dup
      // ecb: pop2
      // ecc: aload 0
      // ecd: ldc2_w -4025712971003177765
      // ed0: lload 1
      // ed1: pop2
      // ed2: pop2
      // ed3: getfield org/rusherhack/client/impl/Module_6562B6.ο Lorg/rusherhack/core/setting/BooleanSetting;
      // ed6: aastore
      // ed7: dup
      // ed8: bipush 2
      // ed9: bipush 1
      // eda: dup
      // edb: pop2
      // edc: aload 0
      // edd: ldc2_w -4026361454785311461
      // ee0: lload 1
      // ee1: pop2
      // ee2: pop2
      // ee3: getfield org/rusherhack/client/impl/Module_6562B6.ǹ Lorg/rusherhack/core/setting/BooleanSetting;
      // ee6: aastore
      // ee7: dup
      // ee8: bipush 3
      // ee9: bipush 1
      // eea: dup
      // eeb: pop2
      // eec: aload 0
      // eed: ldc2_w -4023354250904464481
      // ef0: lload 1
      // ef1: pop2
      // ef2: pop2
      // ef3: getfield org/rusherhack/client/impl/Module_6562B6.Ġ Lorg/rusherhack/core/setting/BooleanSetting;
      // ef6: aastore
      // ef7: ldc2_w -4031826547544988590
      // efa: lload 1
      // efb: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_6562B6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // f00: aload 0
      // f01: ldc2_w -4025845294853820648
      // f04: lload 1
      // f05: pop2
      // f06: pop2
      // f07: getfield org/rusherhack/client/impl/Module_6562B6.Ւ Lorg/rusherhack/core/setting/BooleanSetting;
      // f0a: bipush 5
      // f0b: bipush 2
      // f0c: ishr
      // f0d: dup
      // f0e: dup
      // f0f: pop2
      // f10: anewarray 105
      // f13: bipush 1
      // f14: dup
      // f15: pop2
      // f16: dup
      // f17: bipush 5
      // f18: bipush 3
      // f19: ishr
      // f1a: bipush 1
      // f1b: dup
      // f1c: pop2
      // f1d: aload 0
      // f1e: ldc2_w -4023520596879348008
      // f21: lload 1
      // f22: pop2
      // f23: pop2
      // f24: getfield org/rusherhack/client/impl/Module_6562B6.ɿ Lorg/rusherhack/core/setting/BooleanSetting;
      // f27: aastore
      // f28: ldc2_w -4031826547544988590
      // f2b: lload 1
      // f2c: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_6562B6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // f31: aload 0
      // f32: bipush 5
      // f33: bipush 1
      // f34: dup
      // f35: pop2
      // f36: anewarray 105
      // f39: bipush 1
      // f3a: dup
      // f3b: pop2
      // f3c: dup
      // f3d: bipush 3
      // f3e: bipush 3
      // f3f: ixor
      // f40: bipush 1
      // f41: dup
      // f42: pop2
      // f43: aload 0
      // f44: ldc2_w -4029043150102576431
      // f47: lload 1
      // f48: pop2
      // f49: pop2
      // f4a: getfield org/rusherhack/client/impl/Module_6562B6.β Lorg/rusherhack/core/setting/NullSetting;
      // f4d: aastore
      // f4e: dup
      // f4f: bipush 3
      // f50: bipush 5
      // f51: iand
      // f52: dup
      // f53: dup
      // f54: pop2
      // f55: aload 0
      // f56: ldc2_w -4027767418492446000
      // f59: lload 1
      // f5a: pop2
      // f5b: pop2
      // f5c: getfield org/rusherhack/client/impl/Module_6562B6.ŏ Lorg/rusherhack/core/setting/NullSetting;
      // f5f: aastore
      // f60: dup
      // f61: bipush 2
      // f62: bipush 1
      // f63: dup
      // f64: pop2
      // f65: aload 0
      // f66: ldc2_w -4026744342934369369
      // f69: lload 1
      // f6a: pop2
      // f6b: pop2
      // f6c: getfield org/rusherhack/client/impl/Module_6562B6.ƹ Lorg/rusherhack/core/setting/NullSetting;
      // f6f: aastore
      // f70: dup
      // f71: bipush 3
      // f72: bipush 1
      // f73: dup
      // f74: pop2
      // f75: aload 0
      // f76: ldc2_w -4023918244676677176
      // f79: lload 1
      // f7a: pop2
      // f7b: pop2
      // f7c: getfield org/rusherhack/client/impl/Module_6562B6.Ʒ Lorg/rusherhack/core/setting/NullSetting;
      // f7f: aastore
      // f80: dup
      // f81: bipush 4
      // f82: bipush 1
      // f83: dup
      // f84: pop2
      // f85: aload 0
      // f86: ldc2_w -4023607657573985083
      // f89: lload 1
      // f8a: pop2
      // f8b: pop2
      // f8c: getfield org/rusherhack/client/impl/Module_6562B6.Ռ Lorg/rusherhack/core/setting/NullSetting;
      // f8f: aastore
      // f90: ldc2_w -4027589329993374609
      // f93: lload 1
      // f94: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_6562B6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // f99: aload 3
      // f9a: ifnonnull fd4
      // f9d: ldc2_w -4025874668029944696
      // fa0: lload 1
      // fa1: pop2
      // fa2: pop2
      // fa3: invokestatic org/rusherhack/core/setting/Setting.ϓ ()Z
      // fa6: ifeq fca
      // fa9: goto fb9
      // fac: ldc2_w -4023473115587059073
      // faf: lload 1
      // fb0: pop2
      // fb1: pop2
      // fb2: checkcast net/minecraft/class_151
      // fb5: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // fb8: athrow
      // fb9: bipush 0
      // fba: goto fcb
      // fbd: ldc2_w -4023473115587059073
      // fc0: lload 1
      // fc1: pop2
      // fc2: pop2
      // fc3: checkcast net/minecraft/class_151
      // fc6: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // fc9: athrow
      // fca: bipush 1
      // fcb: ldc2_w -4027312720990897711
      // fce: lload 1
      // fcf: pop2
      // fd0: pop2
      // fd1: invokestatic org/rusherhack/core/setting/Setting.Ǭ (Z)V
      // fd4: return
   }

   @Subscribe
   private void ɼ(EventRenderFog param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_6562B6.a J
      // 03: ldc2_w 126532697867525
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 8516863876072244214
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_1796C2.Շ ()Ljava/lang/String;
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 1
      // 18: ldc2_w 8503156210306725532
      // 1b: lload 2
      // 1c: pop2
      // 1d: pop2
      // 1e: getfield org/rusherhack/client/impl/Module_6562B6.ϖ Lorg/rusherhack/core/setting/BooleanSetting;
      // 21: ldc2_w 8504089594510483077
      // 24: lload 2
      // 25: pop2
      // 26: pop2
      // 27: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2a: checkcast java/lang/Boolean
      // 2d: ldc2_w 8505524024087369135
      // 30: lload 2
      // 31: pop2
      // 32: pop2
      // 33: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 36: aload 4
      // 38: ifnull 7a
      // 3b: ifeq a7
      // 3e: goto 4e
      // 41: ldc2_w 8517380478810119269
      // 44: lload 2
      // 45: pop2
      // 46: pop2
      // 47: checkcast net/minecraft/class_151
      // 4a: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4d: athrow
      // 4e: aload 0
      // 4f: ldc2_w 8516997873073476317
      // 52: lload 2
      // 53: pop2
      // 54: pop2
      // 55: invokevirtual org/rusherhack/client/impl/events/game/render/EventRenderFog.u ()Lnet/minecraft/class_758$class_4596;
      // 58: ldc2_w 8506767335239720557
      // 5b: lload 2
      // 5c: pop2
      // 5d: pop2
      // 5e: getstatic net/minecraft/class_758$class_4596.field_60102 Lnet/minecraft/class_758$class_4596;
      // 61: ldc2_w 8519051054188982293
      // 64: lload 2
      // 65: pop2
      // 66: pop2
      // 67: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 6a: goto 7a
      // 6d: ldc2_w 8517380478810119269
      // 70: lload 2
      // 71: pop2
      // 72: pop2
      // 73: checkcast net/minecraft/class_151
      // 76: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 79: athrow
      // 7a: ifeq a7
      // 7d: ldc_w 1000000.0
      // 80: aload 0
      // 81: dup_x1
      // 82: ldc_w -1.0
      // 85: ldc2_w 8503457292650784942
      // 88: lload 2
      // 89: pop2
      // 8a: pop2
      // 8b: invokevirtual org/rusherhack/client/impl/events/game/render/EventRenderFog.ѭ (F)V
      // 8e: ldc2_w 8520632153825207636
      // 91: lload 2
      // 92: pop2
      // 93: pop2
      // 94: invokevirtual org/rusherhack/client/impl/events/game/render/EventRenderFog.Ӎ (F)V
      // 97: goto a7
      // 9a: ldc2_w 8517380478810119269
      // 9d: lload 2
      // 9e: pop2
      // 9f: pop2
      // a0: checkcast net/minecraft/class_151
      // a3: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // a6: athrow
      // a7: return
   }

   @Subscribe(
      stage = Stage.PRE
   )
   private void Ѕ(EventRenderBlockEntity param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_6562B6.a J
      // 003: ldc2_w 79073639511489
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -8721838138586598606
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_1796C2.Շ ()Ljava/lang/String;
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 1
      // 018: ldc2_w -8736070794188724577
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/client/impl/Module_6562B6.խ Lorg/rusherhack/core/setting/BooleanSetting;
      // 021: ldc2_w -8736793527350497727
      // 024: lload 2
      // 025: pop2
      // 026: pop2
      // 027: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 02a: checkcast java/lang/Boolean
      // 02d: ldc2_w -8733176805139896981
      // 030: lload 2
      // 031: pop2
      // 032: pop2
      // 033: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 036: aload 4
      // 038: ifnull 068
      // 03b: ifeq 06b
      // 03e: goto 04e
      // 041: ldc2_w -8721250823354372959
      // 044: lload 2
      // 045: pop2
      // 046: pop2
      // 047: checkcast net/minecraft/class_151
      // 04a: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 04d: athrow
      // 04e: aload 0
      // 04f: ldc2_w -8734728763383890178
      // 052: lload 2
      // 053: pop2
      // 054: pop2
      // 055: invokevirtual org/rusherhack/client/api/events/render/EventRenderBlockEntity.isWorldRender ()Z
      // 058: goto 068
      // 05b: ldc2_w -8721250823354372959
      // 05e: lload 2
      // 05f: pop2
      // 060: pop2
      // 061: checkcast net/minecraft/class_151
      // 064: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 067: athrow
      // 068: ifne 06c
      // 06b: return
      // 06c: aload 1
      // 06d: dup
      // 06e: ldc2_w -8735814505541355718
      // 071: lload 2
      // 072: pop2
      // 073: pop2
      // 074: getfield org/rusherhack/client/impl/Module_6562B6.b I
      // 077: swap
      // 078: ldc2_w -8733915350765410282
      // 07b: lload 2
      // 07c: pop2
      // 07d: pop2
      // 07e: getfield org/rusherhack/client/impl/Module_6562B6.ŋ Lorg/rusherhack/core/setting/NumberSetting;
      // 081: ldc2_w -8736793527350497727
      // 084: lload 2
      // 085: pop2
      // 086: pop2
      // 087: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 08a: checkcast java/lang/Integer
      // 08d: ldc2_w -8720964976656598099
      // 090: lload 2
      // 091: pop2
      // 092: pop2
      // 093: invokevirtual java/lang/Integer.intValue ()I
      // 096: if_icmpge 113
      // 099: ldc2_w -8721616539719911823
      // 09c: lload 2
      // 09d: pop2
      // 09e: pop2
      // 09f: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0a2: ldc2_w -8720753870385090430
      // 0a5: lload 2
      // 0a6: pop2
      // 0a7: pop2
      // 0a8: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0ab: ldc2_w -8736227819516569561
      // 0ae: lload 2
      // 0af: pop2
      // 0b0: pop2
      // 0b1: invokevirtual net/minecraft/class_1297.method_73189 ()Lnet/minecraft/class_243;
      // 0b4: aload 0
      // 0b5: ldc2_w -8736298545540375734
      // 0b8: lload 2
      // 0b9: pop2
      // 0ba: pop2
      // 0bb: invokevirtual org/rusherhack/client/api/events/render/EventRenderBlockEntity.getBlockEntity ()Lnet/minecraft/class_2586;
      // 0be: ldc2_w -8734838540800340631
      // 0c1: lload 2
      // 0c2: pop2
      // 0c3: pop2
      // 0c4: invokevirtual net/minecraft/class_2586.method_11016 ()Lnet/minecraft/class_2338;
      // 0c7: ldc2_w -8732607083318975472
      // 0ca: lload 2
      // 0cb: pop2
      // 0cc: pop2
      // 0cd: checkcast net/minecraft/class_2382
      // 0d0: invokestatic net/minecraft/class_243.method_24953 (Lnet/minecraft/class_2382;)Lnet/minecraft/class_243;
      // 0d3: ldc2_w -8731775571910318627
      // 0d6: lload 2
      // 0d7: pop2
      // 0d8: pop2
      // 0d9: checkcast net/minecraft/class_243
      // 0dc: invokevirtual net/minecraft/class_243.method_1022 (Lnet/minecraft/class_243;)D
      // 0df: aload 1
      // 0e0: ldc2_w -8721545718828367197
      // 0e3: lload 2
      // 0e4: pop2
      // 0e5: pop2
      // 0e6: getfield org/rusherhack/client/impl/Module_6562B6.â Lorg/rusherhack/core/setting/NumberSetting;
      // 0e9: ldc2_w -8736793527350497727
      // 0ec: lload 2
      // 0ed: pop2
      // 0ee: pop2
      // 0ef: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0f2: checkcast java/lang/Integer
      // 0f5: ldc2_w -8720964976656598099
      // 0f8: lload 2
      // 0f9: pop2
      // 0fa: pop2
      // 0fb: invokevirtual java/lang/Integer.intValue ()I
      // 0fe: i2d
      // 0ff: dcmpl
      // 100: ifle 131
      // 103: goto 113
      // 106: ldc2_w -8721250823354372959
      // 109: lload 2
      // 10a: pop2
      // 10b: pop2
      // 10c: checkcast net/minecraft/class_151
      // 10f: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 112: athrow
      // 113: aload 0
      // 114: bipush 4
      // 115: bipush 5
      // 116: ixor
      // 117: dup
      // 118: dup
      // 119: pop2
      // 11a: ldc2_w -8736144945973126753
      // 11d: lload 2
      // 11e: pop2
      // 11f: pop2
      // 120: invokevirtual org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // 123: return
      // 124: ldc2_w -8721250823354372959
      // 127: lload 2
      // 128: pop2
      // 129: pop2
      // 12a: checkcast net/minecraft/class_151
      // 12d: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 130: athrow
      // 131: aload 1
      // 132: dup
      // 133: ldc2_w -8735814505541355718
      // 136: lload 2
      // 137: pop2
      // 138: pop2
      // 139: getfield org/rusherhack/client/impl/Module_6562B6.b I
      // 13c: bipush 5
      // 13d: bipush 2
      // 13e: ishr
      // 13f: dup
      // 140: dup
      // 141: pop2
      // 142: iadd
      // 143: ldc2_w -8735814505541355718
      // 146: lload 2
      // 147: pop2
      // 148: pop2
      // 149: putfield org/rusherhack/client/impl/Module_6562B6.b I
      // 14c: return
   }

   public void ĩ(CallbackInfo var1) {
      long var2 = a ^ 43843995156320L;
      CallbackInfo var5 = var1;
      Module_6562B6 var6 = this;

      try {
         long var8 = -8328198798045060975L;
         var8 = -8331152876216294176L;
         Boolean var7 = (Boolean)var6.ɰ.getValue();
         var8 = -8328028733222637622L;
         if (var7) {
            e<"C">(var5, -8326308344987132275L, var2);
         }
      } catch (class_151 var4) {
         long var10001 = -8334328239131384320L;
         throw a(var4);
      }
   }

   @Subscribe
   private void ď(EventRenderScreen$Background var1) {
      long var2 = a ^ 68363154601312L;
      EventRenderScreen$Background var5 = var1;
      Module_6562B6 var6 = this;

      try {
         long var8 = -8763188972250591310L;
         var8 = -8763488841992671520L;
         Boolean var7 = (Boolean)var6.Ϥ.getValue();
         var8 = -8760349889414650422L;
         if (var7) {
            int var11 = 3 & 5;
            int var10003 = 3 & 5;
            long var10002 = -8763015645625804482L;
            var5.setCancelled((boolean)var11);
         }
      } catch (class_151 var4) {
         long var10001 = -8766646646544323584L;
         throw a(var4);
      }
   }

   @Subscribe
   private void ӫ(C_6D9C63 var1) {
      long var2 = a ^ 16611112608986L;
      C_6D9C63 var5 = var1;
      Module_6562B6 var6 = this;

      try {
         long var8 = 6332208705298783021L;
         var8 = 6330904814399111002L;
         Boolean var7 = (Boolean)var6.Ί.getValue();
         var8 = 6329471752098444400L;
         if (var7) {
            int var11 = 5 >> 2;
            int var10003 = 5 >> 2;
            long var10002 = 6330287033326782596L;
            var5.setCancelled((boolean)var11);
         }
      } catch (class_151 var4) {
         long var10001 = 6335628321361493434L;
         throw a(var4);
      }
   }

   public void ʀ(CallbackInfoReturnable<Iterable<class_20>> param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_6562B6.a J
      // 03: ldc2_w 99574623752271
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -2054816710917810500
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_1796C2.Շ ()Ljava/lang/String;
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 1
      // 18: ldc2_w -2056894333926822780
      // 1b: lload 2
      // 1c: pop2
      // 1d: pop2
      // 1e: getfield org/rusherhack/client/impl/Module_6562B6.ս Lorg/rusherhack/core/setting/BooleanSetting;
      // 21: ldc2_w -2067519563348243505
      // 24: lload 2
      // 25: pop2
      // 26: pop2
      // 27: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2a: checkcast java/lang/Boolean
      // 2d: ldc2_w -2070643669838937883
      // 30: lload 2
      // 31: pop2
      // 32: pop2
      // 33: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 36: aload 4
      // 38: ifnull 7d
      // 3b: ifeq a3
      // 3e: goto 4e
      // 41: ldc2_w -2055336947496040145
      // 44: lload 2
      // 45: pop2
      // 46: pop2
      // 47: checkcast net/minecraft/class_151
      // 4a: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4d: athrow
      // 4e: aload 1
      // 4f: ldc2_w -2055306317017237297
      // 52: lload 2
      // 53: pop2
      // 54: pop2
      // 55: getfield org/rusherhack/client/impl/Module_6562B6.Ġ Lorg/rusherhack/core/setting/BooleanSetting;
      // 58: ldc2_w -2067519563348243505
      // 5b: lload 2
      // 5c: pop2
      // 5d: pop2
      // 5e: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 61: checkcast java/lang/Boolean
      // 64: ldc2_w -2070643669838937883
      // 67: lload 2
      // 68: pop2
      // 69: pop2
      // 6a: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 6d: goto 7d
      // 70: ldc2_w -2055336947496040145
      // 73: lload 2
      // 74: pop2
      // 75: pop2
      // 76: checkcast net/minecraft/class_151
      // 79: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 7c: athrow
      // 7d: ifeq a3
      // 80: aload 0
      // 81: ldc2_w -2069079142509590289
      // 84: lload 2
      // 85: pop2
      // 86: pop2
      // 87: invokestatic java/util/List.of ()Ljava/util/List;
      // 8a: ldc2_w -2057920545386271773
      // 8d: lload 2
      // 8e: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_6562B6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 93: goto a3
      // 96: ldc2_w -2055336947496040145
      // 99: lload 2
      // 9a: pop2
      // 9b: pop2
      // 9c: checkcast net/minecraft/class_151
      // 9f: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // a2: athrow
      // a3: return
   }

   @Subscribe
   private void Ӄ(EventUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_6562B6.a J
      // 03: ldc2_w 126808037689908
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -5115813395480949561
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_1796C2.Շ ()Ljava/lang/String;
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 1
      // 18: ldc2_w -5102368941725094485
      // 1b: lload 2
      // 1c: pop2
      // 1d: pop2
      // 1e: getfield org/rusherhack/client/impl/Module_6562B6.ɵ Lorg/rusherhack/core/setting/BooleanSetting;
      // 21: ldc2_w -5101003681631022668
      // 24: lload 2
      // 25: pop2
      // 26: pop2
      // 27: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2a: checkcast java/lang/Boolean
      // 2d: ldc2_w -5100131649416357218
      // 30: lload 2
      // 31: pop2
      // 32: pop2
      // 33: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 36: aload 4
      // 38: ifnull 85
      // 3b: ifeq d5
      // 3e: goto 4e
      // 41: ldc2_w -5115297342079495340
      // 44: lload 2
      // 45: pop2
      // 46: pop2
      // 47: checkcast net/minecraft/class_151
      // 4a: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4d: athrow
      // 4e: ldc2_w -5115065216443774588
      // 51: lload 2
      // 52: pop2
      // 53: pop2
      // 54: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 57: ldc2_w -5112539741661802633
      // 5a: lload 2
      // 5b: pop2
      // 5c: pop2
      // 5d: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 60: ldc2_w -5098529458697598754
      // 63: lload 2
      // 64: pop2
      // 65: pop2
      // 66: getstatic net/minecraft/class_1294.field_5916 Lnet/minecraft/class_6880;
      // 69: ldc2_w -5113314475898210516
      // 6c: lload 2
      // 6d: pop2
      // 6e: pop2
      // 6f: checkcast net/minecraft/class_6880
      // 72: invokevirtual net/minecraft/class_1309.method_6016 (Lnet/minecraft/class_6880;)Z
      // 75: goto 85
      // 78: ldc2_w -5115297342079495340
      // 7b: lload 2
      // 7c: pop2
      // 7d: pop2
      // 7e: checkcast net/minecraft/class_151
      // 81: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 84: athrow
      // 85: ldc2_w -5115065216443774588
      // 88: lload 2
      // 89: pop2
      // 8a: pop2
      // 8b: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 8e: ldc2_w -5112539741661802633
      // 91: lload 2
      // 92: pop2
      // 93: pop2
      // 94: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 97: ldc2_w -5101189515957948527
      // 9a: lload 2
      // 9b: pop2
      // 9c: pop2
      // 9d: getstatic net/minecraft/class_1294.field_5919 Lnet/minecraft/class_6880;
      // a0: ldc2_w -5113314475898210516
      // a3: lload 2
      // a4: pop2
      // a5: pop2
      // a6: checkcast net/minecraft/class_6880
      // a9: invokevirtual net/minecraft/class_1309.method_6016 (Lnet/minecraft/class_6880;)Z
      // ac: ldc2_w -5115065216443774588
      // af: lload 2
      // b0: pop2
      // b1: pop2
      // b2: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // b5: ldc2_w -5112539741661802633
      // b8: lload 2
      // b9: pop2
      // ba: pop2
      // bb: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // be: ldc2_w -5100101017568415877
      // c1: lload 2
      // c2: pop2
      // c3: pop2
      // c4: getstatic net/minecraft/class_1294.field_38092 Lnet/minecraft/class_6880;
      // c7: ldc2_w -5113314475898210516
      // ca: lload 2
      // cb: pop2
      // cc: pop2
      // cd: checkcast net/minecraft/class_6880
      // d0: invokevirtual net/minecraft/class_1309.method_6016 (Lnet/minecraft/class_6880;)Z
      // d3: pop
      // d4: pop2
      // d5: return
   }

   @Subscribe
   private void Ð(C_E4FEAC param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_6562B6.a J
      // 003: ldc2_w 70473292956807
      // 006: lxor
      // 007: lstore 2
      // 008: aload 0
      // 009: aload 1
      // 00a: astore 0
      // 00b: astore 1
      // 00c: ldc2_w -597912641667530124
      // 00f: lload 2
      // 010: pop2
      // 011: pop2
      // 012: invokestatic org/rusherhack/client/impl/Module_1796C2.Շ ()Ljava/lang/String;
      // 015: aload 0
      // 016: dup
      // 017: ldc2_w -594722272614878593
      // 01a: lload 2
      // 01b: pop2
      // 01c: pop2
      // 01d: invokevirtual org/rusherhack/client/impl/events/game/render/C_E4FEAC.Ӗ ()Lnet/minecraft/class_2394;
      // 020: astore 5
      // 022: ldc2_w -608119135985277868
      // 025: lload 2
      // 026: pop2
      // 027: pop2
      // 028: invokevirtual org/rusherhack/client/impl/events/game/render/C_E4FEAC.ƚ ()Lnet/minecraft/class_703;
      // 02b: astore 6
      // 02d: astore 4
      // 02f: aload 5
      // 031: aload 4
      // 033: ifnull 04b
      // 036: ifnull 30f
      // 039: goto 049
      // 03c: ldc2_w -598447240599085593
      // 03f: lload 2
      // 040: pop2
      // 041: pop2
      // 042: checkcast net/minecraft/class_151
      // 045: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 048: athrow
      // 049: aload 5
      // 04b: aload 4
      // 04d: ifnull 0f5
      // 050: ldc2_w -598033629282301754
      // 053: lload 2
      // 054: pop2
      // 055: pop2
      // 056: getstatic net/minecraft/class_2398.field_11248 Lnet/minecraft/class_2400;
      // 059: if_acmpeq 0d2
      // 05c: goto 06c
      // 05f: ldc2_w -598447240599085593
      // 062: lload 2
      // 063: pop2
      // 064: pop2
      // 065: checkcast net/minecraft/class_151
      // 068: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 06b: athrow
      // 06c: aload 5
      // 06e: aload 4
      // 070: ifnull 0f5
      // 073: goto 083
      // 076: ldc2_w -598447240599085593
      // 079: lload 2
      // 07a: pop2
      // 07b: pop2
      // 07c: checkcast net/minecraft/class_151
      // 07f: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 082: athrow
      // 083: ldc2_w -595357461303557087
      // 086: lload 2
      // 087: pop2
      // 088: pop2
      // 089: getstatic net/minecraft/class_2398.field_11203 Lnet/minecraft/class_2400;
      // 08c: if_acmpeq 0d2
      // 08f: goto 09f
      // 092: ldc2_w -598447240599085593
      // 095: lload 2
      // 096: pop2
      // 097: pop2
      // 098: checkcast net/minecraft/class_151
      // 09b: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 09e: athrow
      // 09f: aload 5
      // 0a1: aload 4
      // 0a3: ifnull 124
      // 0a6: goto 0b6
      // 0a9: ldc2_w -598447240599085593
      // 0ac: lload 2
      // 0ad: pop2
      // 0ae: pop2
      // 0af: checkcast net/minecraft/class_151
      // 0b2: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b5: athrow
      // 0b6: ldc2_w -611383817357345999
      // 0b9: lload 2
      // 0ba: pop2
      // 0bb: pop2
      // 0bc: getstatic net/minecraft/class_2398.field_17909 Lnet/minecraft/class_2396;
      // 0bf: if_acmpne 122
      // 0c2: goto 0d2
      // 0c5: ldc2_w -598447240599085593
      // 0c8: lload 2
      // 0c9: pop2
      // 0ca: pop2
      // 0cb: checkcast net/minecraft/class_151
      // 0ce: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d1: athrow
      // 0d2: aload 1
      // 0d3: ldc2_w -606306967612547117
      // 0d6: lload 2
      // 0d7: pop2
      // 0d8: pop2
      // 0d9: getfield org/rusherhack/client/impl/Module_6562B6.Ƒ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0dc: ldc2_w -610612265859604729
      // 0df: lload 2
      // 0e0: pop2
      // 0e1: pop2
      // 0e2: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0e5: goto 0f5
      // 0e8: ldc2_w -598447240599085593
      // 0eb: lload 2
      // 0ec: pop2
      // 0ed: pop2
      // 0ee: checkcast net/minecraft/class_151
      // 0f1: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0f4: athrow
      // 0f5: checkcast java/lang/Boolean
      // 0f8: ldc2_w -609250363315137491
      // 0fb: lload 2
      // 0fc: pop2
      // 0fd: pop2
      // 0fe: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 101: ifeq 122
      // 104: aload 0
      // 105: bipush 3
      // 106: bipush 1
      // 107: ishr
      // 108: dup
      // 109: dup
      // 10a: pop2
      // 10b: ldc2_w -611084889943119655
      // 10e: lload 2
      // 10f: pop2
      // 110: pop2
      // 111: invokevirtual org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // 114: return
      // 115: ldc2_w -598447240599085593
      // 118: lload 2
      // 119: pop2
      // 11a: pop2
      // 11b: checkcast net/minecraft/class_151
      // 11e: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 121: athrow
      // 122: aload 5
      // 124: ldc2_w -608173919054356446
      // 127: lload 2
      // 128: pop2
      // 129: pop2
      // 12a: getstatic net/minecraft/class_2398.field_11205 Lnet/minecraft/class_2400;
      // 12d: aload 4
      // 12f: ifnull 1b5
      // 132: if_acmpne 195
      // 135: goto 145
      // 138: ldc2_w -598447240599085593
      // 13b: lload 2
      // 13c: pop2
      // 13d: pop2
      // 13e: checkcast net/minecraft/class_151
      // 141: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 144: athrow
      // 145: aload 1
      // 146: ldc2_w -609720498540999806
      // 149: lload 2
      // 14a: pop2
      // 14b: pop2
      // 14c: getfield org/rusherhack/client/impl/Module_6562B6.Р Lorg/rusherhack/core/setting/BooleanSetting;
      // 14f: ldc2_w -610612265859604729
      // 152: lload 2
      // 153: pop2
      // 154: pop2
      // 155: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 158: checkcast java/lang/Boolean
      // 15b: ldc2_w -609250363315137491
      // 15e: lload 2
      // 15f: pop2
      // 160: pop2
      // 161: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 164: ifeq 195
      // 167: goto 177
      // 16a: ldc2_w -598447240599085593
      // 16d: lload 2
      // 16e: pop2
      // 16f: pop2
      // 170: checkcast net/minecraft/class_151
      // 173: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 176: athrow
      // 177: aload 0
      // 178: bipush 5
      // 179: bipush 2
      // 17a: ishr
      // 17b: dup
      // 17c: dup
      // 17d: pop2
      // 17e: ldc2_w -611084889943119655
      // 181: lload 2
      // 182: pop2
      // 183: pop2
      // 184: invokevirtual org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // 187: return
      // 188: ldc2_w -598447240599085593
      // 18b: lload 2
      // 18c: pop2
      // 18d: pop2
      // 18e: checkcast net/minecraft/class_151
      // 191: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 194: athrow
      // 195: aload 5
      // 197: aload 4
      // 199: ifnull 208
      // 19c: ldc2_w -594542859205276497
      // 19f: lload 2
      // 1a0: pop2
      // 1a1: pop2
      // 1a2: getstatic net/minecraft/class_2398.field_11226 Lnet/minecraft/class_2396;
      // 1a5: goto 1b5
      // 1a8: ldc2_w -598447240599085593
      // 1ab: lload 2
      // 1ac: pop2
      // 1ad: pop2
      // 1ae: checkcast net/minecraft/class_151
      // 1b1: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1b4: athrow
      // 1b5: if_acmpeq 1e5
      // 1b8: aload 5
      // 1ba: aload 4
      // 1bc: ifnull 237
      // 1bf: goto 1cf
      // 1c2: ldc2_w -598447240599085593
      // 1c5: lload 2
      // 1c6: pop2
      // 1c7: pop2
      // 1c8: checkcast net/minecraft/class_151
      // 1cb: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1ce: athrow
      // 1cf: instanceof net/minecraft/class_9381
      // 1d2: ifeq 235
      // 1d5: goto 1e5
      // 1d8: ldc2_w -598447240599085593
      // 1db: lload 2
      // 1dc: pop2
      // 1dd: pop2
      // 1de: checkcast net/minecraft/class_151
      // 1e1: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1e4: athrow
      // 1e5: aload 1
      // 1e6: ldc2_w -609900907387824945
      // 1e9: lload 2
      // 1ea: pop2
      // 1eb: pop2
      // 1ec: getfield org/rusherhack/client/impl/Module_6562B6.ҩ Lorg/rusherhack/core/setting/BooleanSetting;
      // 1ef: ldc2_w -610612265859604729
      // 1f2: lload 2
      // 1f3: pop2
      // 1f4: pop2
      // 1f5: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1f8: goto 208
      // 1fb: ldc2_w -598447240599085593
      // 1fe: lload 2
      // 1ff: pop2
      // 200: pop2
      // 201: checkcast net/minecraft/class_151
      // 204: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 207: athrow
      // 208: checkcast java/lang/Boolean
      // 20b: ldc2_w -609250363315137491
      // 20e: lload 2
      // 20f: pop2
      // 210: pop2
      // 211: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 214: ifeq 235
      // 217: aload 0
      // 218: bipush 2
      // 219: bipush 3
      // 21a: ixor
      // 21b: dup
      // 21c: dup
      // 21d: pop2
      // 21e: ldc2_w -611084889943119655
      // 221: lload 2
      // 222: pop2
      // 223: pop2
      // 224: invokevirtual org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // 227: return
      // 228: ldc2_w -598447240599085593
      // 22b: lload 2
      // 22c: pop2
      // 22d: pop2
      // 22e: checkcast net/minecraft/class_151
      // 231: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 234: athrow
      // 235: aload 5
      // 237: aload 4
      // 239: ifnull 2bf
      // 23c: ldc2_w -611971748700015257
      // 23f: lload 2
      // 240: pop2
      // 241: pop2
      // 242: getstatic net/minecraft/class_2398.field_11220 Lnet/minecraft/class_2400;
      // 245: if_acmpne 2bd
      // 248: goto 258
      // 24b: ldc2_w -598447240599085593
      // 24e: lload 2
      // 24f: pop2
      // 250: pop2
      // 251: checkcast net/minecraft/class_151
      // 254: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 257: athrow
      // 258: aload 1
      // 259: ldc2_w -610037833921382435
      // 25c: lload 2
      // 25d: pop2
      // 25e: pop2
      // 25f: getfield org/rusherhack/client/impl/Module_6562B6.ċ Lorg/rusherhack/core/setting/BooleanSetting;
      // 262: ldc2_w -610612265859604729
      // 265: lload 2
      // 266: pop2
      // 267: pop2
      // 268: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 26b: checkcast java/lang/Boolean
      // 26e: ldc2_w -609250363315137491
      // 271: lload 2
      // 272: pop2
      // 273: pop2
      // 274: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 277: aload 4
      // 279: ifnull 2c2
      // 27c: goto 28c
      // 27f: ldc2_w -598447240599085593
      // 282: lload 2
      // 283: pop2
      // 284: pop2
      // 285: checkcast net/minecraft/class_151
      // 288: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 28b: athrow
      // 28c: ifeq 2bd
      // 28f: goto 29f
      // 292: ldc2_w -598447240599085593
      // 295: lload 2
      // 296: pop2
      // 297: pop2
      // 298: checkcast net/minecraft/class_151
      // 29b: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 29e: athrow
      // 29f: aload 0
      // 2a0: bipush 4
      // 2a1: bipush 5
      // 2a2: ixor
      // 2a3: dup
      // 2a4: dup
      // 2a5: pop2
      // 2a6: ldc2_w -611084889943119655
      // 2a9: lload 2
      // 2aa: pop2
      // 2ab: pop2
      // 2ac: invokevirtual org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // 2af: return
      // 2b0: ldc2_w -598447240599085593
      // 2b3: lload 2
      // 2b4: pop2
      // 2b5: pop2
      // 2b6: checkcast net/minecraft/class_151
      // 2b9: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2bc: athrow
      // 2bd: aload 5
      // 2bf: instanceof net/minecraft/class_2388
      // 2c2: ifeq 73b
      // 2c5: aload 0
      // 2c6: aload 1
      // 2c7: dup_x1
      // 2c8: aload 1
      // 2c9: aload 0
      // 2ca: dup_x1
      // 2cb: ldc2_w -596873216021444703
      // 2ce: lload 2
      // 2cf: pop2
      // 2d0: pop2
      // 2d1: invokevirtual org/rusherhack/client/impl/events/game/render/C_E4FEAC.Ҹ ()D
      // 2d4: ldc2_w -609877245522735641
      // 2d7: lload 2
      // 2d8: pop2
      // 2d9: pop2
      // 2da: putfield org/rusherhack/client/impl/Module_6562B6.Ή D
      // 2dd: ldc2_w -595417878867881011
      // 2e0: lload 2
      // 2e1: pop2
      // 2e2: pop2
      // 2e3: invokevirtual org/rusherhack/client/impl/events/game/render/C_E4FEAC.c ()D
      // 2e6: ldc2_w -611780437318971493
      // 2e9: lload 2
      // 2ea: pop2
      // 2eb: pop2
      // 2ec: putfield org/rusherhack/client/impl/Module_6562B6.ΰ D
      // 2ef: ldc2_w -598139515095245295
      // 2f2: lload 2
      // 2f3: pop2
      // 2f4: pop2
      // 2f5: invokevirtual org/rusherhack/client/impl/events/game/render/C_E4FEAC.Ֆ ()D
      // 2f8: ldc2_w -596713900858863171
      // 2fb: lload 2
      // 2fc: pop2
      // 2fd: pop2
      // 2fe: putfield org/rusherhack/client/impl/Module_6562B6.ʡ D
      // 301: return
      // 302: ldc2_w -598447240599085593
      // 305: lload 2
      // 306: pop2
      // 307: pop2
      // 308: checkcast net/minecraft/class_151
      // 30b: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 30e: athrow
      // 30f: aload 6
      // 311: aload 4
      // 313: ifnull 32b
      // 316: ifnull 73b
      // 319: goto 329
      // 31c: ldc2_w -598447240599085593
      // 31f: lload 2
      // 320: pop2
      // 321: pop2
      // 322: checkcast net/minecraft/class_151
      // 325: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 328: athrow
      // 329: aload 6
      // 32b: instanceof net/minecraft/class_677$class_678
      // 32e: aload 4
      // 330: ifnull 3a2
      // 333: ifne 373
      // 336: goto 346
      // 339: ldc2_w -598447240599085593
      // 33c: lload 2
      // 33d: pop2
      // 33e: pop2
      // 33f: checkcast net/minecraft/class_151
      // 342: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 345: athrow
      // 346: aload 6
      // 348: instanceof net/minecraft/class_677$class_681
      // 34b: aload 4
      // 34d: ifnull 3dd
      // 350: goto 360
      // 353: ldc2_w -598447240599085593
      // 356: lload 2
      // 357: pop2
      // 358: pop2
      // 359: checkcast net/minecraft/class_151
      // 35c: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 35f: athrow
      // 360: ifeq 3d8
      // 363: goto 373
      // 366: ldc2_w -598447240599085593
      // 369: lload 2
      // 36a: pop2
      // 36b: pop2
      // 36c: checkcast net/minecraft/class_151
      // 36f: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 372: athrow
      // 373: aload 1
      // 374: ldc2_w -606306967612547117
      // 377: lload 2
      // 378: pop2
      // 379: pop2
      // 37a: getfield org/rusherhack/client/impl/Module_6562B6.Ƒ Lorg/rusherhack/core/setting/BooleanSetting;
      // 37d: ldc2_w -610612265859604729
      // 380: lload 2
      // 381: pop2
      // 382: pop2
      // 383: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 386: checkcast java/lang/Boolean
      // 389: ldc2_w -609250363315137491
      // 38c: lload 2
      // 38d: pop2
      // 38e: pop2
      // 38f: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 392: goto 3a2
      // 395: ldc2_w -598447240599085593
      // 398: lload 2
      // 399: pop2
      // 39a: pop2
      // 39b: checkcast net/minecraft/class_151
      // 39e: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3a1: athrow
      // 3a2: aload 4
      // 3a4: ifnull 3dd
      // 3a7: ifeq 3d8
      // 3aa: goto 3ba
      // 3ad: ldc2_w -598447240599085593
      // 3b0: lload 2
      // 3b1: pop2
      // 3b2: pop2
      // 3b3: checkcast net/minecraft/class_151
      // 3b6: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3b9: athrow
      // 3ba: aload 0
      // 3bb: bipush 5
      // 3bc: bipush 2
      // 3bd: ishr
      // 3be: dup
      // 3bf: dup
      // 3c0: pop2
      // 3c1: ldc2_w -611084889943119655
      // 3c4: lload 2
      // 3c5: pop2
      // 3c6: pop2
      // 3c7: invokevirtual org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // 3ca: return
      // 3cb: ldc2_w -598447240599085593
      // 3ce: lload 2
      // 3cf: pop2
      // 3d0: pop2
      // 3d1: checkcast net/minecraft/class_151
      // 3d4: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3d7: athrow
      // 3d8: aload 6
      // 3da: instanceof net/minecraft/class_6734
      // 3dd: aload 4
      // 3df: ifnull 45f
      // 3e2: ifeq 45a
      // 3e5: goto 3f5
      // 3e8: ldc2_w -598447240599085593
      // 3eb: lload 2
      // 3ec: pop2
      // 3ed: pop2
      // 3ee: checkcast net/minecraft/class_151
      // 3f1: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3f4: athrow
      // 3f5: aload 1
      // 3f6: ldc2_w -596251315381422728
      // 3f9: lload 2
      // 3fa: pop2
      // 3fb: pop2
      // 3fc: getfield org/rusherhack/client/impl/Module_6562B6.Ҋ Lorg/rusherhack/core/setting/BooleanSetting;
      // 3ff: ldc2_w -610612265859604729
      // 402: lload 2
      // 403: pop2
      // 404: pop2
      // 405: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 408: checkcast java/lang/Boolean
      // 40b: ldc2_w -609250363315137491
      // 40e: lload 2
      // 40f: pop2
      // 410: pop2
      // 411: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 414: aload 4
      // 416: ifnull 45f
      // 419: goto 429
      // 41c: ldc2_w -598447240599085593
      // 41f: lload 2
      // 420: pop2
      // 421: pop2
      // 422: checkcast net/minecraft/class_151
      // 425: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 428: athrow
      // 429: ifeq 45a
      // 42c: goto 43c
      // 42f: ldc2_w -598447240599085593
      // 432: lload 2
      // 433: pop2
      // 434: pop2
      // 435: checkcast net/minecraft/class_151
      // 438: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 43b: athrow
      // 43c: aload 0
      // 43d: bipush 3
      // 43e: bipush 5
      // 43f: iand
      // 440: dup
      // 441: dup
      // 442: pop2
      // 443: ldc2_w -611084889943119655
      // 446: lload 2
      // 447: pop2
      // 448: pop2
      // 449: invokevirtual org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // 44c: return
      // 44d: ldc2_w -598447240599085593
      // 450: lload 2
      // 451: pop2
      // 452: pop2
      // 453: checkcast net/minecraft/class_151
      // 456: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 459: athrow
      // 45a: aload 6
      // 45c: instanceof net/minecraft/class_711
      // 45f: aload 4
      // 461: ifnull 4e1
      // 464: ifeq 4dc
      // 467: goto 477
      // 46a: ldc2_w -598447240599085593
      // 46d: lload 2
      // 46e: pop2
      // 46f: pop2
      // 470: checkcast net/minecraft/class_151
      // 473: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 476: athrow
      // 477: aload 1
      // 478: ldc2_w -609900907387824945
      // 47b: lload 2
      // 47c: pop2
      // 47d: pop2
      // 47e: getfield org/rusherhack/client/impl/Module_6562B6.ҩ Lorg/rusherhack/core/setting/BooleanSetting;
      // 481: ldc2_w -610612265859604729
      // 484: lload 2
      // 485: pop2
      // 486: pop2
      // 487: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 48a: checkcast java/lang/Boolean
      // 48d: ldc2_w -609250363315137491
      // 490: lload 2
      // 491: pop2
      // 492: pop2
      // 493: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 496: aload 4
      // 498: ifnull 4e1
      // 49b: goto 4ab
      // 49e: ldc2_w -598447240599085593
      // 4a1: lload 2
      // 4a2: pop2
      // 4a3: pop2
      // 4a4: checkcast net/minecraft/class_151
      // 4a7: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4aa: athrow
      // 4ab: ifeq 4dc
      // 4ae: goto 4be
      // 4b1: ldc2_w -598447240599085593
      // 4b4: lload 2
      // 4b5: pop2
      // 4b6: pop2
      // 4b7: checkcast net/minecraft/class_151
      // 4ba: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4bd: athrow
      // 4be: aload 0
      // 4bf: bipush 3
      // 4c0: bipush 5
      // 4c1: iand
      // 4c2: dup
      // 4c3: dup
      // 4c4: pop2
      // 4c5: ldc2_w -611084889943119655
      // 4c8: lload 2
      // 4c9: pop2
      // 4ca: pop2
      // 4cb: invokevirtual org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // 4ce: return
      // 4cf: ldc2_w -598447240599085593
      // 4d2: lload 2
      // 4d3: pop2
      // 4d4: pop2
      // 4d5: checkcast net/minecraft/class_151
      // 4d8: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4db: athrow
      // 4dc: aload 6
      // 4de: instanceof net/minecraft/class_8253
      // 4e1: aload 4
      // 4e3: ifnull 563
      // 4e6: ifeq 55e
      // 4e9: goto 4f9
      // 4ec: ldc2_w -598447240599085593
      // 4ef: lload 2
      // 4f0: pop2
      // 4f1: pop2
      // 4f2: checkcast net/minecraft/class_151
      // 4f5: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4f8: athrow
      // 4f9: aload 1
      // 4fa: ldc2_w -610946655339883457
      // 4fd: lload 2
      // 4fe: pop2
      // 4ff: pop2
      // 500: getfield org/rusherhack/client/impl/Module_6562B6.Վ Lorg/rusherhack/core/setting/BooleanSetting;
      // 503: ldc2_w -610612265859604729
      // 506: lload 2
      // 507: pop2
      // 508: pop2
      // 509: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 50c: checkcast java/lang/Boolean
      // 50f: ldc2_w -609250363315137491
      // 512: lload 2
      // 513: pop2
      // 514: pop2
      // 515: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 518: aload 4
      // 51a: ifnull 563
      // 51d: goto 52d
      // 520: ldc2_w -598447240599085593
      // 523: lload 2
      // 524: pop2
      // 525: pop2
      // 526: checkcast net/minecraft/class_151
      // 529: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 52c: athrow
      // 52d: ifeq 55e
      // 530: goto 540
      // 533: ldc2_w -598447240599085593
      // 536: lload 2
      // 537: pop2
      // 538: pop2
      // 539: checkcast net/minecraft/class_151
      // 53c: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 53f: athrow
      // 540: aload 0
      // 541: bipush 4
      // 542: bipush 5
      // 543: ixor
      // 544: dup
      // 545: dup
      // 546: pop2
      // 547: ldc2_w -611084889943119655
      // 54a: lload 2
      // 54b: pop2
      // 54c: pop2
      // 54d: invokevirtual org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // 550: return
      // 551: ldc2_w -598447240599085593
      // 554: lload 2
      // 555: pop2
      // 556: pop2
      // 557: checkcast net/minecraft/class_151
      // 55a: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 55d: athrow
      // 55e: aload 6
      // 560: instanceof net/minecraft/class_727
      // 563: aload 4
      // 565: ifnull 5a2
      // 568: ifeq 73b
      // 56b: goto 57b
      // 56e: ldc2_w -598447240599085593
      // 571: lload 2
      // 572: pop2
      // 573: pop2
      // 574: checkcast net/minecraft/class_151
      // 577: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 57a: athrow
      // 57b: aload 1
      // 57c: ldc2_w -609877245522735641
      // 57f: lload 2
      // 580: pop2
      // 581: pop2
      // 582: getfield org/rusherhack/client/impl/Module_6562B6.Ή D
      // 585: aload 0
      // 586: ldc2_w -596873216021444703
      // 589: lload 2
      // 58a: pop2
      // 58b: pop2
      // 58c: invokevirtual org/rusherhack/client/impl/events/game/render/C_E4FEAC.Ҹ ()D
      // 58f: dsub
      // 590: dconst_0
      // 591: dcmpl
      // 592: goto 5a2
      // 595: ldc2_w -598447240599085593
      // 598: lload 2
      // 599: pop2
      // 59a: pop2
      // 59b: checkcast net/minecraft/class_151
      // 59e: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5a1: athrow
      // 5a2: aload 4
      // 5a4: ifnull 64f
      // 5a7: ifeq 64e
      // 5aa: goto 5ba
      // 5ad: ldc2_w -598447240599085593
      // 5b0: lload 2
      // 5b1: pop2
      // 5b2: pop2
      // 5b3: checkcast net/minecraft/class_151
      // 5b6: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5b9: athrow
      // 5ba: aload 1
      // 5bb: ldc2_w -611780437318971493
      // 5be: lload 2
      // 5bf: pop2
      // 5c0: pop2
      // 5c1: getfield org/rusherhack/client/impl/Module_6562B6.ΰ D
      // 5c4: aload 0
      // 5c5: ldc2_w -595417878867881011
      // 5c8: lload 2
      // 5c9: pop2
      // 5ca: pop2
      // 5cb: invokevirtual org/rusherhack/client/impl/events/game/render/C_E4FEAC.c ()D
      // 5ce: dsub
      // 5cf: dconst_0
      // 5d0: dcmpl
      // 5d1: aload 4
      // 5d3: ifnull 64f
      // 5d6: goto 5e6
      // 5d9: ldc2_w -598447240599085593
      // 5dc: lload 2
      // 5dd: pop2
      // 5de: pop2
      // 5df: checkcast net/minecraft/class_151
      // 5e2: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5e5: athrow
      // 5e6: ifeq 64e
      // 5e9: goto 5f9
      // 5ec: ldc2_w -598447240599085593
      // 5ef: lload 2
      // 5f0: pop2
      // 5f1: pop2
      // 5f2: checkcast net/minecraft/class_151
      // 5f5: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5f8: athrow
      // 5f9: aload 1
      // 5fa: ldc2_w -596713900858863171
      // 5fd: lload 2
      // 5fe: pop2
      // 5ff: pop2
      // 600: getfield org/rusherhack/client/impl/Module_6562B6.ʡ D
      // 603: aload 0
      // 604: ldc2_w -598139515095245295
      // 607: lload 2
      // 608: pop2
      // 609: pop2
      // 60a: invokevirtual org/rusherhack/client/impl/events/game/render/C_E4FEAC.Ֆ ()D
      // 60d: dsub
      // 60e: dconst_0
      // 60f: dcmpl
      // 610: aload 4
      // 612: ifnull 64f
      // 615: goto 625
      // 618: ldc2_w -598447240599085593
      // 61b: lload 2
      // 61c: pop2
      // 61d: pop2
      // 61e: checkcast net/minecraft/class_151
      // 621: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 624: athrow
      // 625: ifeq 64e
      // 628: goto 638
      // 62b: ldc2_w -598447240599085593
      // 62e: lload 2
      // 62f: pop2
      // 630: pop2
      // 631: checkcast net/minecraft/class_151
      // 634: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 637: athrow
      // 638: bipush 3
      // 639: bipush 1
      // 63a: ishr
      // 63b: dup
      // 63c: dup
      // 63d: pop2
      // 63e: goto 652
      // 641: ldc2_w -598447240599085593
      // 644: lload 2
      // 645: pop2
      // 646: pop2
      // 647: checkcast net/minecraft/class_151
      // 64a: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 64d: athrow
      // 64e: bipush 0
      // 64f: bipush 1
      // 650: dup
      // 651: pop2
      // 652: istore 5
      // 654: aload 0
      // 655: iload 5
      // 657: aload 4
      // 659: ifnull 6b8
      // 65c: ifeq 6b6
      // 65f: goto 66f
      // 662: ldc2_w -598447240599085593
      // 665: lload 2
      // 666: pop2
      // 667: pop2
      // 668: checkcast net/minecraft/class_151
      // 66b: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 66e: athrow
      // 66f: aload 1
      // 670: ldc2_w -596045486031173727
      // 673: lload 2
      // 674: pop2
      // 675: pop2
      // 676: getfield org/rusherhack/client/impl/Module_6562B6.Ѝ Lorg/rusherhack/core/setting/BooleanSetting;
      // 679: ldc2_w -610612265859604729
      // 67c: lload 2
      // 67d: pop2
      // 67e: pop2
      // 67f: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 682: checkcast java/lang/Boolean
      // 685: ldc2_w -609250363315137491
      // 688: lload 2
      // 689: pop2
      // 68a: pop2
      // 68b: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 68e: aload 4
      // 690: ifnull 72b
      // 693: goto 6a3
      // 696: ldc2_w -598447240599085593
      // 699: lload 2
      // 69a: pop2
      // 69b: pop2
      // 69c: checkcast net/minecraft/class_151
      // 69f: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6a2: athrow
      // 6a3: ifne 717
      // 6a6: goto 6b6
      // 6a9: ldc2_w -598447240599085593
      // 6ac: lload 2
      // 6ad: pop2
      // 6ae: pop2
      // 6af: checkcast net/minecraft/class_151
      // 6b2: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6b5: athrow
      // 6b6: iload 5
      // 6b8: aload 4
      // 6ba: ifnull 72f
      // 6bd: ifne 72e
      // 6c0: goto 6d0
      // 6c3: ldc2_w -598447240599085593
      // 6c6: lload 2
      // 6c7: pop2
      // 6c8: pop2
      // 6c9: checkcast net/minecraft/class_151
      // 6cc: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6cf: athrow
      // 6d0: aload 1
      // 6d1: ldc2_w -608820094980569254
      // 6d4: lload 2
      // 6d5: pop2
      // 6d6: pop2
      // 6d7: getfield org/rusherhack/client/impl/Module_6562B6.Ɗ Lorg/rusherhack/core/setting/BooleanSetting;
      // 6da: ldc2_w -610612265859604729
      // 6dd: lload 2
      // 6de: pop2
      // 6df: pop2
      // 6e0: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 6e3: checkcast java/lang/Boolean
      // 6e6: ldc2_w -609250363315137491
      // 6e9: lload 2
      // 6ea: pop2
      // 6eb: pop2
      // 6ec: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 6ef: aload 4
      // 6f1: ifnull 72f
      // 6f4: goto 704
      // 6f7: ldc2_w -598447240599085593
      // 6fa: lload 2
      // 6fb: pop2
      // 6fc: pop2
      // 6fd: checkcast net/minecraft/class_151
      // 700: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 703: athrow
      // 704: ifeq 72e
      // 707: goto 717
      // 70a: ldc2_w -598447240599085593
      // 70d: lload 2
      // 70e: pop2
      // 70f: pop2
      // 710: checkcast net/minecraft/class_151
      // 713: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 716: athrow
      // 717: bipush 1
      // 718: dup
      // 719: dup
      // 71a: pop2
      // 71b: goto 72b
      // 71e: ldc2_w -598447240599085593
      // 721: lload 2
      // 722: pop2
      // 723: pop2
      // 724: checkcast net/minecraft/class_151
      // 727: invokestatic org/rusherhack/client/impl/Module_6562B6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 72a: athrow
      // 72b: goto 732
      // 72e: bipush 0
      // 72f: bipush 1
      // 730: dup
      // 731: pop2
      // 732: ldc2_w -611084889943119655
      // 735: lload 2
      // 736: pop2
      // 737: pop2
      // 738: invokevirtual org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // 73b: return
   }

   @Subscribe
   private void Ŏ(C_B63244 var1) {
      long var2 = a ^ 114154897376359L;
      C_B63244 var5 = var1;
      Module_6562B6 var6 = this;

      try {
         long var8 = -5230825296727992059L;
         var8 = -5231339248787038233L;
         Boolean var7 = (Boolean)var6.ժ.getValue();
         var8 = -5229904232326458163L;
         if (var7) {
            int var11 = 4 ^ 5;
            int var10003 = 4 ^ 5;
            long var10002 = -5231816842131494855L;
            var5.setCancelled((boolean)var11);
         }
      } catch (class_151 var4) {
         long var10001 = -5237188642957746937L;
         throw a(var4);
      }
   }

   static {
      b();
      long var11 = a ^ 25082639861135L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)((int)(var11 << var14 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[55];
      int var18 = 0;
      String var17 = "x\u001a\u0015¬¨¥²\u0003ý$\u0001\u0017Ö¡õh fM\u0086,ßR\u0012\u0098£\u0014Ãx\u0001XM©à¾ñYÑâ0:\u0089\u0016\u0016½@Ô\u001dM\u0010º\u0006S>\u000b\u001fR\u0084SêU1C@¿¾('NßE\u0019+\u008f$÷e³\"+Õ[u»ï\u0086,\u000b^Å\u00adGÜP\\ÜUè¿O[÷U\u0016zÅ¡\u0018\u0085ã|Ñô\u009eJ¤ÖÒÑ\u0098õ¡Ým+UFg\u009a\u0012@Þ nÄo(Êñ5Ð¢\u008cÉ5\u0084\"\u0014BC\u0089\u001e{×þvp8°SÉ5ù\"ù\u0010Nn\u0084ì\u000e\u001c\u009aL;qwÎÑ.û,\u0018ÉûP}u\u0013-ûb3\u0014´Ml\u0004Y\u0091\u0089/°Àéé\u000e\u0018G)ÑXUr\u007f\u008c©)9\u009fä3P\u008eÁ@'ã\u001a:a¡\u0018Rñ üg[ûÄ'\u001aÏW9\u009aÊ\u0088ân\u001c¾^*\u0085\u0000 \u009cä'\u000f)¨\u001d\u0013¯)8\u009aèh0z§\u0011l\u0086\u0090\u00ad¡·\u008f<´ÌèKÄb \u008cãÿ,e.Õ\u0007¼±ÂOf\u008b0þè®ô\u0010\u001eË\u001dYdaÈ\u0018þÏú\u009c\u0010ô\u0092\\Íf%Eö<å$\u00905\u009e¢d Uië\t±õgªR\u0005\u008cþ)\u008bÊ\u008d!.à;P\u008a]\rÙN\u0090ôÅÉF{\u0018÷->ªX\u0094¦Â\u0001éÉ_/¼Á2\u0090~8/5,aÀ ¾®>OÕs\u001cÅ\u00063ÝÈü\u009b\u00921DÁï\u0087ë½\u0089\u0019¾\u00adôÍ.\u009e\u009b7\u0010\u009db\u000fã\"\u0000)±\u0017±é\u0085\u008fUø\u008a\u0018ù\u001fÙû+Ü%\u001483\b¼UÂÏ&[\u0092\"\"\u009f«S\u001c\u0010õÒ)(0 ®\u0014\u000e*þ¬\u008e\u009fùù ôM\b/Æs7¡\u0016Ï#íW\u0007rê`ó^Í«ÿ¦\u007fÍ\u008dB³ãF4Â E\u00ad\u0002@D\u0006\u0004¥@%Î\u0014r\u0088\u0013\b\nå^F\u0001ßbe\\p\u00055¥ø4\u000f é\b\u0088\u0081òÉÉÕ\tÿ3l\u0089ö\u0094\u0000Á AñG\u001d§¯\"÷µ\t\u0085¡ 1\u0010\u0010êÙ\u008dS+í\u0086¤^\u0080µ¤Ü7Ø\u0010L@ûÂ¿r8ºÅ·f`¹\u0007[¿\u0010ûºì'VÃÍ·Ý4\u0081\u008aÍ\u009f\u0087K o\u001cdLµ¹h\u009dðA1ÍHM\u0086+8Â%)Vrk\u000bïC¦S+1c2@Î7¹\u0016lo)\u001fV\n\u001di®K![5Y\u009aQt\u0095Õ\u008a\u00918\u0011ö0kSù³ùþÝëüï½\u0007}×\u008evòN\u008d W\u001eëEéÕD\u0017ZÎë\u009f\n`°\u0018\u0088\r\u009e¨\u0006§ó\u00adÑ\u008aÍzg2Õ#ü\u0013\u008f\u0006+KR¤\u0010·U<7~N¤àLï\u008e©4\u001c\u0083è\u0018iUß¾\u00182v2m\u001b}\u009ekàËv\u0084(\u0003d?PÍª T2½2~ÇîCBË»ôU\u0084W\u0016Ês\u0007\u00adÄ\u000b;qSÕrÀ\u0013e¤% ¡¿;¹:â\u0006\u0019\u0086{þJÇ>EwíwØ(t,´'éúÖ´ó¾¦\u0083\u0010%ÖUß\u001eèQº\u009eCÎvFë\u007f\u001c Zÿ\u001eè·\u0095\u008a\u000f±fç±ÜLª;\u001f\u000f(60·\u001e\u009a\u0016\u0002AwáY\r\u001e ¥\u00013\u0095do®\u009b\u0005\"ÈH´±\u0086\u0094ÑQÊI`Js¦\u0096\u008cGuà\u009cbá .Æí\u008a#dªâ\u001b\u001e\u0087Îâêò°¢;[%*\u0084yy\u008c\u0088\u009eúè\u0002\u0087¿ cª±çê\u0005\u0088ã\u0011A!¥ É*óÁ\u0007\u0088¨5ùìÝ§\u0080º\nÊÕÀR\u0018[M\u009d6\u0013\u0015}iÏu\u0016\u0099]\u0083\u009fÖ\u0013\u0010h<\u0096\u0089\tÁ G\u009díUÂZÉ¼`¯mayvâöN\u001eãcT\u0011zÆmI]\u0092\u0017âVQ\u0010¯d¿*ì³M¬\u009d$Êü\u007f\u0084\"¢\u0018e?ÕU\u0086×ó3\u000f\u0082\u0007\"¨\rwÐ\u001dd`kVìK\u0081\u0010 Ð¡0À|\u00ad\u0004R\u0081O\u0001\u009dY^u\u0010nS!j\rrr3¶\u0000\u0087ç\u009fP\u0095\u008c(\u001fzbªY!\u000eô^®=lÌ|5 ê\u0085¯~Z\u008eð\n~à¹¡¨×Ä\u008bsþ\u00adB\u0088\u0001«ê QîuÚËKZý\u0088^b¼Ê\u0088\u007fò\u0000\u0090\u0004i¿\u0011\u0080Ö\u0086ÓD\t^eÑ\u0013\u0010æì¬fc Ý\u0082õ\u001b>}\u0019\u0010<\u0017 ¯M\u0014l»1>\u0085ZjW:ìuðàì\u001c\u001fRV³\u0002¥\\¯%s*Ç\u0083> ë©\u0083Ç\u0017A\u008eú8ï]ûu\u0098Ð\u0094<JÇ\u0086\u001dN\\Ï~'\u001bf\b-u$\u0018/>A\u0099\u001b®i\u00012ú_EÚt\u0013\u007fñ\u0094vEæ\u0016\u009a\u0081`í\"'Ýh}&ß$\u0099\u000fºv¾5Sõ_d\u00134ae +¶Y\u001fàt¸\bè\u008bòãXÝï4\u0090È±tQ\u0018wø;º\u0007Â\u0096\u00961¿ê\u0016\u008dº[\u008cNêFÅè%C/\u008f\u009eøâ6p\u001b\u009cöN=\u001dÈ\u0089ÆÈ\u000f*\u009e¾ã;ì\u009972 þÉ1¶\u0000ðcôàBû\u0003¤N\u0097NÐ²\rHÇÍ\u0098h«IuL.)\rJ\u0010Ïe\u0013/êßCf¬ËûnHõ§\u0095 \u0099-!=u»-Z¥\u0081\u000e\u008e>\u0012Gßu¥\tæ9\u009eº\r\u0082\u0015Í\u007f\u0018³Z\u008a";
      int var19 = "x\u001a\u0015¬¨¥²\u0003ý$\u0001\u0017Ö¡õh fM\u0086,ßR\u0012\u0098£\u0014Ãx\u0001XM©à¾ñYÑâ0:\u0089\u0016\u0016½@Ô\u001dM\u0010º\u0006S>\u000b\u001fR\u0084SêU1C@¿¾('NßE\u0019+\u008f$÷e³\"+Õ[u»ï\u0086,\u000b^Å\u00adGÜP\\ÜUè¿O[÷U\u0016zÅ¡\u0018\u0085ã|Ñô\u009eJ¤ÖÒÑ\u0098õ¡Ým+UFg\u009a\u0012@Þ nÄo(Êñ5Ð¢\u008cÉ5\u0084\"\u0014BC\u0089\u001e{×þvp8°SÉ5ù\"ù\u0010Nn\u0084ì\u000e\u001c\u009aL;qwÎÑ.û,\u0018ÉûP}u\u0013-ûb3\u0014´Ml\u0004Y\u0091\u0089/°Àéé\u000e\u0018G)ÑXUr\u007f\u008c©)9\u009fä3P\u008eÁ@'ã\u001a:a¡\u0018Rñ üg[ûÄ'\u001aÏW9\u009aÊ\u0088ân\u001c¾^*\u0085\u0000 \u009cä'\u000f)¨\u001d\u0013¯)8\u009aèh0z§\u0011l\u0086\u0090\u00ad¡·\u008f<´ÌèKÄb \u008cãÿ,e.Õ\u0007¼±ÂOf\u008b0þè®ô\u0010\u001eË\u001dYdaÈ\u0018þÏú\u009c\u0010ô\u0092\\Íf%Eö<å$\u00905\u009e¢d Uië\t±õgªR\u0005\u008cþ)\u008bÊ\u008d!.à;P\u008a]\rÙN\u0090ôÅÉF{\u0018÷->ªX\u0094¦Â\u0001éÉ_/¼Á2\u0090~8/5,aÀ ¾®>OÕs\u001cÅ\u00063ÝÈü\u009b\u00921DÁï\u0087ë½\u0089\u0019¾\u00adôÍ.\u009e\u009b7\u0010\u009db\u000fã\"\u0000)±\u0017±é\u0085\u008fUø\u008a\u0018ù\u001fÙû+Ü%\u001483\b¼UÂÏ&[\u0092\"\"\u009f«S\u001c\u0010õÒ)(0 ®\u0014\u000e*þ¬\u008e\u009fùù ôM\b/Æs7¡\u0016Ï#íW\u0007rê`ó^Í«ÿ¦\u007fÍ\u008dB³ãF4Â E\u00ad\u0002@D\u0006\u0004¥@%Î\u0014r\u0088\u0013\b\nå^F\u0001ßbe\\p\u00055¥ø4\u000f é\b\u0088\u0081òÉÉÕ\tÿ3l\u0089ö\u0094\u0000Á AñG\u001d§¯\"÷µ\t\u0085¡ 1\u0010\u0010êÙ\u008dS+í\u0086¤^\u0080µ¤Ü7Ø\u0010L@ûÂ¿r8ºÅ·f`¹\u0007[¿\u0010ûºì'VÃÍ·Ý4\u0081\u008aÍ\u009f\u0087K o\u001cdLµ¹h\u009dðA1ÍHM\u0086+8Â%)Vrk\u000bïC¦S+1c2@Î7¹\u0016lo)\u001fV\n\u001di®K![5Y\u009aQt\u0095Õ\u008a\u00918\u0011ö0kSù³ùþÝëüï½\u0007}×\u008evòN\u008d W\u001eëEéÕD\u0017ZÎë\u009f\n`°\u0018\u0088\r\u009e¨\u0006§ó\u00adÑ\u008aÍzg2Õ#ü\u0013\u008f\u0006+KR¤\u0010·U<7~N¤àLï\u008e©4\u001c\u0083è\u0018iUß¾\u00182v2m\u001b}\u009ekàËv\u0084(\u0003d?PÍª T2½2~ÇîCBË»ôU\u0084W\u0016Ês\u0007\u00adÄ\u000b;qSÕrÀ\u0013e¤% ¡¿;¹:â\u0006\u0019\u0086{þJÇ>EwíwØ(t,´'éúÖ´ó¾¦\u0083\u0010%ÖUß\u001eèQº\u009eCÎvFë\u007f\u001c Zÿ\u001eè·\u0095\u008a\u000f±fç±ÜLª;\u001f\u000f(60·\u001e\u009a\u0016\u0002AwáY\r\u001e ¥\u00013\u0095do®\u009b\u0005\"ÈH´±\u0086\u0094ÑQÊI`Js¦\u0096\u008cGuà\u009cbá .Æí\u008a#dªâ\u001b\u001e\u0087Îâêò°¢;[%*\u0084yy\u008c\u0088\u009eúè\u0002\u0087¿ cª±çê\u0005\u0088ã\u0011A!¥ É*óÁ\u0007\u0088¨5ùìÝ§\u0080º\nÊÕÀR\u0018[M\u009d6\u0013\u0015}iÏu\u0016\u0099]\u0083\u009fÖ\u0013\u0010h<\u0096\u0089\tÁ G\u009díUÂZÉ¼`¯mayvâöN\u001eãcT\u0011zÆmI]\u0092\u0017âVQ\u0010¯d¿*ì³M¬\u009d$Êü\u007f\u0084\"¢\u0018e?ÕU\u0086×ó3\u000f\u0082\u0007\"¨\rwÐ\u001dd`kVìK\u0081\u0010 Ð¡0À|\u00ad\u0004R\u0081O\u0001\u009dY^u\u0010nS!j\rrr3¶\u0000\u0087ç\u009fP\u0095\u008c(\u001fzbªY!\u000eô^®=lÌ|5 ê\u0085¯~Z\u008eð\n~à¹¡¨×Ä\u008bsþ\u00adB\u0088\u0001«ê QîuÚËKZý\u0088^b¼Ê\u0088\u007fò\u0000\u0090\u0004i¿\u0011\u0080Ö\u0086ÓD\t^eÑ\u0013\u0010æì¬fc Ý\u0082õ\u001b>}\u0019\u0010<\u0017 ¯M\u0014l»1>\u0085ZjW:ìuðàì\u001c\u001fRV³\u0002¥\\¯%s*Ç\u0083> ë©\u0083Ç\u0017A\u008eú8ï]ûu\u0098Ð\u0094<JÇ\u0086\u001dN\\Ï~'\u001bf\b-u$\u0018/>A\u0099\u001b®i\u00012ú_EÚt\u0013\u007fñ\u0094vEæ\u0016\u009a\u0081`í\"'Ýh}&ß$\u0099\u000fºv¾5Sõ_d\u00134ae +¶Y\u001fàt¸\bè\u008bòãXÝï4\u0090È±tQ\u0018wø;º\u0007Â\u0096\u00961¿ê\u0016\u008dº[\u008cNêFÅè%C/\u008f\u009eøâ6p\u001b\u009cöN=\u001dÈ\u0089ÆÈ\u000f*\u009e¾ã;ì\u009972 þÉ1¶\u0000ðcôàBû\u0003¤N\u0097NÐ²\rHÇÍ\u0098h«IuL.)\rJ\u0010Ïe\u0013/êßCf¬ËûnHõ§\u0095 \u0099-!=u»-Z¥\u0081\u000e\u008e>\u0012Gßu¥\tæ9\u009eº\r\u0082\u0015Í\u007f\u0018³Z\u008a"
         .length();
      char var16 = 16;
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
                     c = var20;
                     e = new String[55];
                     j = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var11 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[14];
                     int var3 = 0;
                     String var4 = "\rkÒ+\u001f\u0013\u009eB\u0010ïTNðÙ¯×ÄÓ.yZ\u000bU\u0099Û\u001e\u0084&\u0099)\u0007\u0099¬´DF\u0084\u0007ßd& \u0093\u0012XZº¶\u0011Þ\u008c\u009f,ì\u008dêÇ\u009cé\u0092Hßàû\u0083L{ËW\tq.\n\u009d/õ¿î·ü{ÑNrpÓ¨8ÃÊTååjÈ\u0017";
                     int var5 = "\rkÒ+\u001f\u0013\u009eB\u0010ïTNðÙ¯×ÄÓ.yZ\u000bU\u0099Û\u001e\u0084&\u0099)\u0007\u0099¬´DF\u0084\u0007ßd& \u0093\u0012XZº¶\u0011Þ\u008c\u009f,ì\u008dêÇ\u009cé\u0092Hßàû\u0083L{ËW\tq.\n\u009d/õ¿î·ü{ÑNrpÓ¨8ÃÊTååjÈ\u0017"
                        .length();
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
                                    g = var6;
                                    i = new Integer[14];
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var45;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "\u00175ÎgÇÄT\u008cvÆÝÈf\u008f5M";
                                 var5 = "\u00175ÎgÇÄT\u008cvÆÝÈf\u008f5M".length();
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

                  var17 = "_¼÷Däé8\u0087\u0018\u00956÷_Ú\\rÊýÃÆ¹\u001ag\u0007\u001eo/ò\u0011ß;\r Y\u0002?Q9èÝå£[sr¡\\è\u0097B¨\u009fh{m=\u00884\u0007Þ\u009a\u0006/¤\t";
                  var19 = "_¼÷Däé8\u0087\u0018\u00956÷_Ú\\rÊýÃÆ¹\u001ag\u0007\u001eo/ò\u0011ß;\r Y\u0002?Q9èÝå£[sr¡\\è\u0097B¨\u009fh{m=\u00884\u0007Þ\u009a\u0006/¤\t"
                     .length();
                  var16 = ' ';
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 27897;
      if (e[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])f.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               f.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/Module_6562B6", var10);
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
         e[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return e[var5];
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_6562B6" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 27378;
      if (i[var3] == null) {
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
         long var5 = g[var3];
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
         Object[] var9 = (Object[])j.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               j.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("org/rusherhack/client/impl/Module_6562B6", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         i[var3] = var15;
      }

      return i[var3];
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_6562B6" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 58;
               case 1 -> 53;
               case 2 -> 44;
               case 3 -> 17;
               case 4 -> 45;
               case 5 -> 9;
               case 6 -> 21;
               case 7 -> 56;
               case 8 -> 54;
               case 9 -> 32;
               case 10 -> 26;
               case 11 -> 25;
               case 12 -> 43;
               case 13 -> 3;
               case 14 -> 20;
               case 15 -> 49;
               case 16 -> 24;
               case 17 -> 27;
               case 18 -> 52;
               case 19 -> 15;
               case 20 -> 29;
               case 21 -> 22;
               case 22 -> 63;
               case 23 -> 61;
               case 24 -> 48;
               case 25 -> 12;
               case 26 -> 62;
               case 27 -> 4;
               case 28 -> 28;
               case 29 -> 41;
               case 30 -> 46;
               case 31 -> 16;
               case 32 -> 55;
               case 33 -> 5;
               case 34 -> 31;
               case 35 -> 59;
               case 36 -> 37;
               case 37 -> 39;
               case 38 -> 0;
               case 39 -> 19;
               case 40 -> 57;
               case 41 -> 35;
               case 42 -> 14;
               case 43 -> 50;
               case 44 -> 8;
               case 45 -> 36;
               case 46 -> 34;
               case 47 -> 11;
               case 48 -> 38;
               case 49 -> 18;
               case 50 -> 51;
               case 51 -> 30;
               case 52 -> 2;
               case 53 -> 33;
               case 54 -> 42;
               case 55 -> 13;
               case 56 -> 40;
               case 57 -> 23;
               case 58 -> 10;
               case 59 -> 1;
               case 60 -> 6;
               case 61 -> 60;
               case 62 -> 7;
               default -> 47;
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
      k[0] = "\u0010ue#7N\u0010ur\u007f;A\n>ra;T\rO&8b\u0003\u001d|p~)xJ%(;";
      k[1] = "v8,(\u001c\u001a}7=g}\u0014v<9=";
      k[2] = boolean.class;
      l[2] = "java/lang/Boolean";
      k[3] = "E U\u00111FY:WM+RI9\u001c\\,AO|AZ7GC<U\u0011\u0010V^&[Q$";
      k[4] = "[!(\u0010\tRG;*L\u0013FW8a]\u0017NQ=;\u0010\u0012JD?a͎";
      k[5] = "\u0002\u001f(% /\t\u00109j]7\u001a\u00170#";
      k[6] = "&\u0004WU=&:\u001eU\t'2*\u001d\u001e\u0018#:,\u0018DU&>9\u001a\u001e\u001e96'\u0002CU(2$\u0013\u001e\t*=-\u0013BU\n%,\u0018D)*=-\u0013B= 4";
      k[7] = float.class;
      l[7] = "java/lang/Float";
      k[8] = void.class;
      l[8] = "java/lang/Void";
      k[9] = ".9#V\u007fj%62\u0019\u0013i+40V?";
      k[10] = "NHDt+CRRF(1WBQ\r95_DTWt0[QV\rŖ";
      k[11] = "`{=fo\u0013|a?:u\u0007lbt+r\u0014j')-i\u0012fg=f_\t`e?)s5j}.!s\u0001";
      k[12] = "$%WBX\r$%@\u001eT\u0002>n@\u0000T\u00179\u001f\u0012Y\u0004";
      k[13] = "d~^cyHxd\\?c\\hg\u0017.dOn\"\\;nS\u007f\"M4{X%IO(eIHmW.nQgm[!n";
      k[14] = ";k`\u001aLj\u0012R|\u0000N6\bFl\u0003\u0005'\u000fUjFX!\u0014Sf\u0006Lj3B{\u001cB*\u0007\u001c";
      k[15] = "\u001e\u00197IoS\u0015\u0016&\u0006\bQ\u0000\u001d&M3";
      k[16] = int.class;
      l[16] = "java/lang/Integer";
      k[17] = "BW^L\u0012\u001d^M\\\u0010\b\tNN\u0017\u0001\u000f\u001aH\u000bJ\u0007\u0014\u001cDK^L.\u001dAIj\u0007\u0014\u001cDK^";
      k[18] = "\u0004\u001dL\u001fh0\u0018\u0007NCr$\b\u0004\u0005Rv,\u000e\u0001_\u001f{5\u0002A^Es)\u0018AbE\u007f(>\u001bB]i";
      k[19] = "e\u0010i\u0001ABy\nk][Vi\t L_^o\fz\u0001RGcL{F\u001d@c\fj@D\u0019i\r`[VO~LM@]Co\u001aznPCc\r`";
      k[20] = "V\u0011N'\u0001fJ\u000bL{\u001brZ\b\u0007j\u001ca\\MZl\u0007gP\rN'=fT\u0001L{ vM\u0017@g\u0014";
      k[21] = double.class;
      l[21] = "java/lang/Double";
      k[22] = "\u0016SA=4k\nICa.\u007f\u001aJ\bp*w\u001cOR='n\u0010\u000f@v'j\fSC=+q\u001dTJvhS\u0016ES\u007f#";
      k[23] = "1By\u0011y\u001b\u0018{e\u000b{G\u0002ou\b0V\u0005|sMmP\u001ez\u007f\ry\u001b9kb\u0017w[\r5";
      k[24] = "\tKI\u0013#i\u0015QKO9}\u0005R\u0000^=u\u0003WZ\u00130l\u000f\u0017HX0h\u0013KK\u0013<s\u0002LBX\u007fQ\t][Q4_\u0007MKZ>n\u001f";
      k[25] = "xnKJ\u0014FsaZ\u0005|F}nI";
      k[26] = "evX_\u0016\fylZ\u0003\f\u0018io\u0011\u0012\b\u0010ojK_\r\u0014zh\u0011\u0014\u0012\u001cdpL_\u0003\u0018ga\u0011\u0003\u0001\u0017naM_ӄ";
      k[27] = "DD\u00058\u001d\\DD\u0012d\u0011S^\u000f\u0012z\u0011FY~C%I\u0001";
      k[28] = "9a}wI79aj+E8#*j5E-$[;j\u001df";
      k[29] = "\u0014>LN=b\u0014>[\u00121m\u000eu[\f1x\t\u0004\nSi=";
      k[30] = "#}oC&\r#}x\u001f*\u000296x\u0001*\u0017>G)Y{T";
      k[31] = "Wu\f\u0006^\u0019Wu\u001bZR\u0016M>\u001bDR\u0003JOO\u0018\u0000";
      k[32] = "JGLs\u001dDJG[/\u0011KP\f[1\u0011^W}\u000fiF";
      k[33] = "h:\u0002\u000e\u0003Uh:\u0015R\u000fZrq\u0015L\u000fOu\u0000G\u0012W\u000b";
      k[34] = ".V\\3\nY.VKo\u0006V4\u001dKq\u0006C3l\u001b,W";
      k[35] = "k\u001fXK0\u0005w\u0005Z\u0017*\u0011g\u0006\u0011\u0006.\u0019a\u0003KK#\u0000mCx\t-\u0012e\u0001L";
      k[36] = "\u000eP\u000f\u001dRW\u0012J\rAHC\u0002IFPLK\u0004L\u001c\u001dAR\b\f\rEEL\u0015QFAEL\u0005G\u001a\u001deT\u0004L\u001caEL\u0005G\u001avNV\bV\u0011";
      k[37] = ",V\u001b\u0014h%,J\u001b_k:4A\u000e_\u007f{\"W\u0011\u0014v<;M\u0012\u0014r;)A\u001fNr:-\n\u001f[w9!E\u001fQ5\u0016\"H\u0010Xz6(m\u0012\\t";
      k[38] = "q%%\u0004+,q%2X'#kn2F'6l\u001fc\u001eu";
      k[39] = "\u0007U^Jn&\u0007UI\u0016b)\u001d\u001eI\bb<\u001ao\u0018W;}";
      k[40] = "L>|R\u0004>L>k\u000e\b1Vuk\u0010\b$Q\u0004:IQa";
      k[41] = "KyAI\u0017\u0005KyV\u0015\u001b\nQ2V\u000b\u001b\u001fVC\u0007TIT";
      k[42] = "NqQBY\\RkS\u001eCHBh\u0018\u000fG@DmBBJYH-S\u001aNGUp\u0018\u001eNGEfDBn_DmB>NGEfD.GFBhs\u0002_@Uz";
      k[43] = "G(4$\u0011\u0018G(#x\u001d\u0017]c#f\u001d\u0002Z\u0012s8E";
      k[44] = "xt:pc\u0019xt-,o\u0016b?-2o\u0003eN|k8A";
      k[45] = "%}r]\u0005W.rc\u0012hS.nWYZN*rgY";
      k[46] = "X\u0013L\u00109+D\tNL#?T\n\u0005]'7R\u000f_\u0010*.^OJ](;D\u0012DL8pP\u0014B\u0010\u0002\u0013^\u0019BP\f+^";
      k[47] = "!x'&dV?p=i\u0006J8m";
      k[48] = ":\u0000Yi7\u007f:\u001cY\"4`\"\u0017L\" !4\u0001Si)f-\u001bPi-a?\u0017]3-`;\\]&(c7\u0013],jL4\u001eR%%l>;P!+]0\u0006K5*n7\u001e[";
      k[49] = "V4o9P\bV4xe\\\u0007L\u007fx{\\\u0012K\u000e*%\u0004U";
      k[50] = "W%:#|_W%-\u007fpPMn-apEJ\u001fx5)\u0006";
      k[51] = "\u00130\"r\u0012)\u000f* .\b=\u001f)k?\f5\u0019,1r\u0001,\u0015l *\u00052\b1k.\u00052\u0018'7r%*\u0019,1\u000e\u00052\u0018'7\u0019\u000e(\u00156<x)(\u0019/\u0003.\u00011\u0019\u0012$.\u0014/X\u0012$.\u0014";
      k[52] = "#ncP*\u001c?ta\f0\b/w*\u001d4\u0000)rpP9\u0019%2a\b=\u00078o*\f=\u0007(yvP\u001d\u001f)rp,=\u0007(yv;6\u001d%h}Z\u0011\u001d)qB\f9\u0004)Le\f,\u001a";
      k[53] = "p#J&0Ql9Hz*E|:\u0003k.Mz?Y&+Io=\u0003Ņ";
      k[54] = "f@";
      k[55] = "\u0010\u0002PT'j\f\u0018R\b=~\u001c\u001b\u0019\u00199v\u001a\u001eCT<r\u000f\u001c\u0019\u001f#z\u0011\u0004DT2~\u0012\u0015\u0019\b0q\u001b\u0015ETћ";
      k[56] = "\u0006,f}Z{\u001a6d!@o\n5/0Dg\f0u}Ac\u00192/6^k\u0007*r}Oo\u0004;/!M`\r;s}ի";
      k[57] = "\u001ap";
      k[58] = "L+TLxnJvTB\u001fƞs-XMs6\u0011sT_p";
      k[59] = "MV6ol\\K\u000b6a\u000bѡrP:ng\u0004\u0010\u000e6|d";
      k[60] = "# TPC29%\r\u0006r%2=[S\u0016Nf&UQJ04$TSr";
      k[61] = "\r~\u0002C%5U?\u0000BD$[)%S.\u0016Z9\u0002O\"\"LE\u0011O*0R?\u001c\\$17x\u0003K+uI*\u0001J)M";
      k[62] = "+Q\u0007(v -\f\u0007&\u0011Ԕ\u0014W\u000b)}xv\t\u0007;~";
      k[63] = "Um\u001c\u000fsKIj\u0013TL\u0013Ar\u001d\u000b !\u00156GVL\u000fOo\u001eSq\u0013H`El!\u0010\u0015g\rW5\fW4}";
      k[64] = "/iez~r)4et\u0019Ί\u0010oi{u*r1eiv";
      k[65] = "$H\u001e\u0003D^\"\u0015\u001e\r#ɏ\u001bN\u0012\u0002O\u0006y\u0010\u001e\u0010L";
      k[66] = "rp\n\u0015m2s%R\u0013\u0016#bx\u000f\u0013Av3-ZE\u0016<{tP\u0012j!adP";
      k[67] = "E6tAGa\u0014~nZ.w\u001c(q^G{%&qNC\u001dB5wYCqC/)U.";
      k[68] = "\fxPyau\n%Pw\u0006Ϧ3~\\xj-Q Pji";
      k[69] = "lBf\u0007\nB*G!\u0018\u001d8\u0084z&[\u0000\u00055\u0007%\u0018\u0015C8";
      k[70] = "w\u007f^\u0004\u001bQq\"^\n|ǹHyR\u0005\u0010\t*'^\u0017\u0013";
      k[71] = "k6'\u0000\u0001$mk'\u000efƔT0+\u0001\n|6n'\u0013\t";
      k[72] = "L4\u0014\u0000(.Ji\u0014\u000eOφs`\u0019S&7Ht\u0005\u0011u";
      k[73] = "$K\u0004VU)\"\u0016\u0004X2ӡ\u001bM\bW^qy\u0013\u0004E]";
      k[74] = "U\"\r|.\u0003S\u007f\rrIтj$\u0001}%[\bz\ro&";
      k[75] = "P{~!\u000fuL|qz0-Dd\u007f%\\\u001f\u0013$.\u007f\u000bHSt\u007f&B&We. 01Jy|}\r-Mv'B";
      k[76] = "6J\rm@00\u0017\rc'Ի\tL\u0001lKhk\u0012\r~H";
      k[77] = "\u0013V\u000ey\u001e(B\u001e\u0014bw*DK\u0012f0:-\u0016\u0015i\u001d9A\u0017\u000f7\u0011T\u0013V\u000ey\u001e(B\u001e\u0014bw";
      k[78] = ")[zn9n#Ox<G-E\n\";%z=T\u007f9x\u0001~R\u007fg<y \u000f}:G";
      k[79] = "qZ#I7\u007fw\u0007#GPĕN\\/H<',\u0002#Z?";
      k[80] = "Q\u0004_J\u0006HV\u0012\u0004\u000f}\u0019R\u0004^[*N\nS\u0002\n}\u0014L\u0010J\f\u0011LP\u0012X";
      k[81] = "\u0014\u001av@Z\u001d\u0012GvN=č+\u001czAQEIBvSR";
      k[82] = "29\u0006x\u001d.ld\u0004%f*n\u001e_e\u000b,B3CwfmjdZa\u001e37f\u0007\u001a";
      k[83] = "d` \u0016\u001c?c3qN-Ǘ\u00058g\u000eB\u007fa,x\tDE";
      k[84] = ";;\r\u001cU\u001af+\u0013X>\u001102\u0015\r[\u001d0%\u0006\u0004>\u001d0`\u0006\u0010\u0005\t,\"U`S\u00124%\u0004\n\u000e\u0002*ao";
      k[85] = "3*g+=1+wdl[o4\u0011{)?b\u0015#z?6tOwf11c#v|o=\u000e";
      k[86] = "|nU\u000b[\u0014z3U\u0005<2ChY\nPL!6U\u0018S";
      k[87] = "MF\u0015_O\u0007K\u001b\u0015Q(՝r@\u0019^D_\u0010\u001e\u0015LG";
      k[88] = "D(Wk]6E}\u000fm&'T Rmqt\u0004t\b\u0001W1Tv[}J+Dv";
      k[89] = "uTP{Kes\tPu,ƎJR\\z@=(\fPhC";
      k[90] = "s\\mm1zu\u0001mcVΩL\u000e:6hu|\u001ay;2";
      k[91] = "x\u0005@[\u0001LxY\u0004Y\nt&G\u0014\u0003\u0002\u001d%=\u0012\b\u0007OyFC\u001f\u0003\u0018A";
      k[92] = "V>?\u000f=\u0015Un\u007f\u0016\r\u0002Isg\u0011vo\tdiH\u007fSI?6\u0016\rVJld\u0018aWP2hu";
      k[93] = "P?F['TPzzG)\u0001S/-\u0017pU\u000fyzN4PE,BNq";
      k[94] = "\t4\u001c\u001fVF\u000fi\u001c\u00111Ŭ6`\u0015\u0017MD\\=\u0005\t\t";
      k[95] = "Y|\tH$~\u001fyNW3\u0004\u0001DI\u0014.9\u00009JW;\u007f\r";
      k[96] = "8]F\u001d$.>\u0000F\u0013CΙ\u0007[J\u001c/ve\u0005F\u000e,";
      k[97] = "z\u0003M%z9y\n_)J$y\u0003]o63n7Qh6?r\u0003G\u0014%?z\u0011Yn(,t\u0010<)7;{TB{5:yl";
      k[98] = "Uk,8\u0004?R}w}\u007fnVk-)(9\b7qt\u007fc[k;.\u0014fPgs";
      k[99] = "\u007f\u0014Z\u000f\u00108yIZ\u0001wȬ@\u0012V\u000e\u001b`\"LZ\u001c\u0018";
      k[100] = "pv\u000f\u000f\u0016Fv+\u000f\u0001qŨO$XTOI\u007f0\u001bY\u0015";
      k[101] = "{&\u000f\u0001U_}{\u000f\u000f2\\Du\u000e\b\t\u000e?$\u0019\f^";
      k[102] = "J\u001f#&(ZCDs<\u0015W_\u0001\u0001\"iYN\fL\"%\tHM6!uIQ}";
      k[103] = "psI,\u0001\u001fv.I\"fώO'D\u007f\u000f\u0006t3X=\\";
      k[104] = "bD}6\u0003l;Br8\u007fsk_c+8c\u0002\u0007l6\u001ckgC##F\rbD}6\u0003l;Br8\u007f";
      k[105] = "Tq\u0006R)L]&L\u0007\u0011\u0011J@FS!F\u001czO\u0004k\u0013$";
      k[106] = "8wS\t=r?a\bLF#;wR\u0018\u0011tc \fLF.%cFO*v9aT";
      k[107] = "\u0012\t\u0016t\u0001.UJ\u0000qq{\u0005\u000e\u001a.\u001dIQKBpO\u001e\u0013\u0016\u0003'\n%QI\u001fpq";
      k[108] = "YAq\u001an`\bGv\u001c\u0004ѫe\u0014nVgh\u0000P!C=\u000eXUyI<p\nWxK\u0004";
      k[109] = "\u000bt:K\u0005&\r):Ebǣ4rhJ\b(]t5J\u0006";
      k[110] = "OzNY\"\u0002HjL\t\u0018Q\\vqHuDUcGsuEJcY[CBKkPY\u0018CN5QXiD\u000ffM6";
      k[111] = "\b:1\u007f\u0005\bZeg&YaV{2|\u0004\bU\u00014w\u0001Z\tze`\u0005\r1";
      k[112] = "Y\u000f\u0010\u00181\r_R\u0010\u0016Vƕf\t\u001c\u0019:U\u0004W\u0010\u000b9";
      k[113] = "Z6\u0006!K_\\k\u0006/,ɬe0\n @\u0007\u0007n\u00062C";
      k[114] = "@(}%}mA}%#\u0006|P x#Q/\u0000t-OwjPvq3jp@v";
      k[115] = "\u001c&7>L\u0007\u0002&\u007f.\"\b\u0014#'&N:Doz}\"\u000bIn=qX\b\u0019.$A";
      k[116] = "E'3U}`H/\"\\\u0003rE2%IDb,<2G84Wm%Co\fE'3U}`H/\"\\\u0003";
      k[117] = "Z#+F\u001eo\\~+HyƷeq|\u001dG`Ue?\u0010\u001d";
      k[118] = "D\u000b#XbsH\u0010'\u0019S//Hx\\1xW\u0016%^l\u0003\u0014\u0010%\u0000({JM']S";
      k[119] = ";EhAK\u001dc\u0004j@*\nl\u0002JEN\u0018l~-FMXsBm\u001d\u0012\u0006\u0001";
      k[120] = "\u0014\u0013\"\u0019Aj\u0012N\"\u0017&Յ+\u0015.\u0018J2IK\"\nI";
      k[121] = "%\u000f\u0003-S_#R\u0003#4Փ\u001a\t\u000f,X\u0007xW\u0003>[";
      k[122] = "k)i\u0002Z\u00162ajB\u0001/Қ\u0013(E\u000bM5zz\u001a]\u0014i\u0013";
      k[123] = "\u0002D\"2\u001aQ\u0004\u0019\"<}ϔ=B.3\u0011\t_\u001c\"!\u0012";
      k[124] = "5eQxdQ-8R?\u0002\u0001$}`de\u0005*LL|c\u00128\u0001P{nS91\u00178xVI";
      k[125] = "U^W{Ld\r\u001fUz-Ǹo\\QtGq\u0003]K*K\u001cR\u0018Ny\u0015b\u0000\u001aO{-";
      k[126] = "o-f\u0001XA;\"6W8G35\u0013W^W3-<ST<g3:TUPf)dX8\u0001#,7\u0006FS!-5>";
      k[127] = "tiHGh)ji\u0000W\u0006&|lX_j\u0014.+\u0001\b7ChsY[9~ttV\u0000\u0006";
      k[128] = "98\u0018\u0004\bE?e\u0018\noҋ\u0006>\u0014\u0005\u0003\u001dd`\u0018\u0017\u0000";
      k[129] = ":R@PMm<\u000f@^*ϸ\u0005TLQF5g\n@CE";
      k[130] = "\u0015?xr\u0005i\u0013bx|bѢ*9ts\u000e1Hgxa\r";
      k[131] = "M` \u0006\u0005RM%\u001c\u0019\u0013\u0017CxgtS\u0000M!nH\u0013[\u0012\u007f\u001cM\u0010\b@qpL\nVL\u001c";
      k[132] = "KI\u000f\b@hM\u0014\u000f\u0006'ЄtO\u0003\tK0\u0016\u0011\u000f\u001bH";
      k[133] = "8gB$\u0001Q>:B*fσ\u0007aN%\n\te?B7\t";
      k[134] = ")L\u000e\u000bw\u001b7LF\u001b\u0019\u0014!I\u001e\u0013u&r\rGJ\u0019\u00004TE\u0019e\u001d.DEt \u000b._\u0013\u0018!\u0011pS~";
      k[135] = "4\u00031Rp62^1\\\u0017ˑ\u000b\u0005=S{ni[1Ax";
      k[136] = "\u001e^QPA\u001a\u0018\u0003Q^&ԩ!X]QJBC\u0006QCI";
      k[137] = "!:\u0005Hs\fy{\u0007I\u0012ί\u001b8\u0003Gx\u0019w9\u0019\u0019tt";
      k[138] = "\u000e<\u000b1A,\ba\u000b?&ϲ1:\u00070JtSd\u000b\"I";
      k[139] = "\u0018\r\u0010L\u0001-\u001eP\u0010Bfӆ'\u000b\u001cM\nuEU\u0010_\t";
      k[140] = "\u0019gI vs\u001f:I.\u0011ɑ&3@(mqLnP6)";
      k[141] = "E$\u0016$`\bCy\u0016*\u0007ˈzp\u001bwn\u0011Ad\u00075=";
      k[142] = "1\u0010=nj\u000b.Qa8R\n,\u0011\u0001<.\f;\u000b\u000586\f,mb;5L3Q\"`j\u0012AP&4=I?\u0002$5?q";
      k[143] = "FE\u0012v&x\u001fC\u001dxZwB]\u0018z\u0004pBG\u001c\u0006fkVY\u0017c\"$C\u0003q";
      k[144] = "i7\r&'7nv^:I)y4i=3'r'2z*xv3J$wz+H";
      k[145] = "\u0016+\u001b4nB\u0011xJl_ӦwvT.f[\u0012mG7!8";
      k[146] = "\u0018>*A<:\u001f(q\u0004Gk\u001b>+P\u0010<Ciu\u0002Gf\u0016>=W,c\u001d2u";
      k[147] = "[_f-\f!DQu&m>]\u0002n0:i\u0003U6\\\b)L\u0010d6\u0016)\u0004\u0000";
      k[148] = "t\u0000rV\fCr]rXkňK\u0006~W\u0007\u001b)XrE\u0004";
      k[149] = "(i\u0002V~Ns?\u000f]z7~<\u0011`*MmQT\u0000{\u000etiT\\?\f\u007fQ";
      k[150] = "x5f\u001b.*u=w\u0012P'w8S\u00034;|Dg\u00003})?6\u00177*\u0011";
      k[151] = "\u0003X\fy\u0013E\u0005\u0005\fwtɵ<^\u0000x\u0018\u001d^\u0000\fj\u001b";
      k[152] = "L|qvp_\u001dzvp\u001aӴp)n:yW\u0015m!/#1Mhy%\"O\u001fjx'\u001a";
      k[153] = "My;j\u0005\u0004Rw(ad\u0010G57|\b\"\u0013ti#d\u0013\u001ax-+\u001e\u0010J84\u001b";
      k[154] = "^\u001f\"\u0003i9XB\"\r\u000eϒa\u0019.\u0002ba\u0003G\"\u0010a";
      k[155] = "@c=\u000b_\rKr5\u000f9fmL\u001b\"c<@c=\u000b_\rKr5\u000f";
      k[156] = "35v\b\u0001G5hv\u0006f՛\f3z\t\n\u001fnmv\u001b\t";
      k[157] = "\u0011uY EH\u000e{J+$W\u0017(Q=s\u0000I}\bQXE\u0014>_7\u0019AO7";
      k[158] = ",\u0003\f?;,+\u0015Wz@}/\u0003\r.\u0017*wTQy@p1\u0017\u0019y,(-\u0015\u000b";
      k[159] = "h\u001a2F{\"oIc\u001eJ3\tKi\u001b#(2_uYpX";
      k[160] = "\u007f0\u000f\u0003\u001e{x&TFe*|0\u000e\u00122}$gVNe'b$\u001aE\t\u007f~&\b";
      k[161] = "$K5E\u0006\u001a'\u001bu\\6\u0005/\u0007dXZ7\u007fD?\u000e6\u0006rJ~\u000fL\u0005\"\ng?\n\u00122\u0018bZN]'B\u0004";
      k[162] = "gp4$4m:v$qPԛ\\v5v2/$(htoT";
      k[163] = "K ,}\r\u000fM},sjΙt& |\u0006W\u0016x,n\u0005";
      k[164] = ">N<P\fv\u007fJgYfu/N>L\nG{\rc\u001bfm=\r9E\u0017j|^%+_j X3G^p~T^\u0016\u001bu-\n D\u0019t/2";
      k[165] = "Jwfr\u0017<L*f|pŽuqjs\u001cd\u0017/fa\u001f";
      k[166] = "c){[\u0018*dz*\u0003)Ԏ\u0002x \u0006@ 9l<D\u0013P";
      k[167] = "@xa3Z7F%a==Ƌ\u007f~m2Qo\u001d a R";
      k[168] = "vt\u000e[azp)\u000eU\u0006\u0557I&Y\u00008uy2\u001a\rb";
      k[169] = "\u0017X\t!\u0000-I\u0005\u000b|{>K]K*\u001a3W;I:\u001b<\u0016BG|Bn,\u0002M!\u00118@\u0003W\u007f\u001dU";
      k[170] = "#\u0015\u0019\u0004_9%H\u0019\n89\u001c\u001c\f\u0001C)cW\u0014\u0011FP,R\u001d\u0015A/gJ\r\u00108";
      k[171] = "m\u0007ABJRkZAL-ɌR\u0001MCA\n0_AQB";
      k[172] = ":(Ls~qk.Ku\u0014b\u0006&]sfp>&\u0018O";
      k[173] = "\u0017)(\u001f\u0019o\u0011t(\u0011~ƹ({\u007fD@`\u0018o<I\u001a";
      k[174] = "0I|m\u0006>6\u0014|ca½\u000f\u001due\u001d<e@e{Y";
      k[175] = "-.lS&sq?hPGw!^2\n+c+/-\u00048h";
      k[176] = "\u001b\u0015v7~S\u001cF'oOҙzD-j&YAP1(u)";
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
               var12 = D(134485913759780L, 0L);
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
               var23 = D(134485913759780L, 0L);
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
               var23 = D(134485913759780L, 0L);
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
         if (var8 != 'r' && var8 != 255 && var8 != 164 && var8 != 234) {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'C') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 197) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'r') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 255) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 164) {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_6562B6" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
