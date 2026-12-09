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
import java.util.function.BooleanSupplier;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Module_76467B extends ToggleableModule {
   public final EnumSetting<Enum_A8B4FB> Ȳ;
   public final NumberSetting<Float> Ҟ;
   public static Module_76467B Ų;
   public final NumberSetting<Float> ț;
   private static final long a = C_D10D50.a(7163291685135214752L, 8815137218309065473L, MethodHandles.lookup().lookupClass()).a(185855004771224L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[83];
   private static final String[] g = new String[83];

   public Module_76467B() {
      long var1 = a ^ 111350025352747L;
      short var10002 = 16573;
      long var10003 = 7958385639424900109L ^ var1;
      short var9 = 7843;
      long var10004 = 5642825871358747152L ^ var1;
      var10004 = 3431916761661985467L;
      super("Reach", "Extends your interaction distance", ModuleCategory.PLAYER);
      short var23 = 26865;
      long var10005 = 3620879706910200900L ^ var1;
      var10005 = 3439187952931806043L;
      String var24 = "Mode";
      var10005 = 3432254428211897053L;
      this.Ȳ = new EnumSetting<>(var24, Enum_A8B4FB.NORMAL);
      short var10 = 20217;
      var10004 = 4990190888584688200L ^ var1;
      var10004 = 3431869266604293340L;
      String var11 = "EntityReach";
      var10005 = 3432192272093781618L;
      Float var27 = 6.0F;
      long var10006 = 3432192272093781618L;
      Float var33 = 0.1F;
      long var10007 = 3432192272093781618L;
      NumberSetting var10001 = new NumberSetting<>(var11, var27, var33, 6.0F);
      BooleanSupplier var5 = () -> {
         long var1x = a ^ 17355317394172L;

         try {
            long var4x = -2056426887353712218L;
            var4x = -2057141676882329261L;
            Object var10000 = this.Ȳ.getValue();
            var4x = -2056249768561660406L;
            if (var10000 == Enum_A8B4FB.NORMAL) {
               int var7x = 5 >> 2;
               return (boolean)(5 >> 2);
            }
         } catch (class_151 var3x) {
            long var10001x = -2056481132165041809L;
            throw a(var3x);
         }

         boolean var10002x = true;
         return false;
      };
      var10003 = 3440037530753940610L;
      this.ț = var10001.setVisibility(var5);
      var10002 = 30423;
      var10003 = 2996059169201457765L ^ var1;
      var10003 = 3439187952931806043L;
      String var7 = "BlockReach";
      var10004 = 3432192272093781618L;
      Float var15 = 6.0F;
      var10005 = 3432192272093781618L;
      Float var29 = 0.1F;
      var10006 = 3432192272093781618L;
      var10001 = new NumberSetting<>(var7, var15, var29, 6.0F);
      BooleanSupplier var8 = () -> {
         long var1x = a ^ 80756095600387L;

         try {
            long var4x = -7022980857449464743L;
            var4x = -7022002209023558484L;
            Object var10000 = this.Ȳ.getValue();
            var4x = -7022803965443812363L;
            if (var10000 == Enum_A8B4FB.NORMAL) {
               int var7x = 5 >> 2;
               return (boolean)(5 >> 2);
            }
         } catch (class_151 var3x) {
            long var10001x = -7022607202365928304L;
            throw a(var3x);
         }

         boolean var10002x = true;
         return false;
      };
      var10003 = 3440037530753940610L;
      this.Ҟ = var10001.setVisibility(var8);
      var10003 = 3431992076657085341L;
      Ų = this;
      boolean var18 = true;
      Setting[] var4 = new Setting[3];
      boolean var19 = true;
      int var20 = 5 >> 3;
      boolean var35 = true;
      var10005 = 3432147713964871025L;
      var4[var20] = this.Ȳ;
      int var21 = 5 >> 2;
      int var37 = 5 >> 2;
      var10005 = 3440704537579026324L;
      var4[var21] = this.ț;
      boolean var39 = true;
      var10005 = 3433261732080604904L;
      var4[2] = this.Ҟ;
      d<"Ç">(this, var4, 3432543059249086109L, var1);
   }

   @Subscribe(
      stage = Stage.ALL
   )
   private void Ҹ(EventPacket$Send param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_76467B.a J
      // 003: ldc2_w 98894324441377
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -528602793999489974
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_9EA2A6.ς ()I
      // 011: istore 4
      // 013: aload 0
      // 014: astore 5
      // 016: aload 5
      // 018: ldc2_w -528244292881524101
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/client/impl/Module_76467B.Ȳ Lorg/rusherhack/core/setting/EnumSetting;
      // 021: ldc2_w -527265637738472818
      // 024: lload 2
      // 025: pop2
      // 026: pop2
      // 027: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 02a: ldc2_w -525179859662911507
      // 02d: lload 2
      // 02e: pop2
      // 02f: pop2
      // 030: getstatic org/rusherhack/client/impl/Enum_A8B4FB.INFINITE Lorg/rusherhack/client/impl/Enum_A8B4FB;
      // 033: if_acmpeq 044
      // 036: return
      // 037: ldc2_w -528962437612737870
      // 03a: lload 2
      // 03b: pop2
      // 03c: pop2
      // 03d: checkcast net/minecraft/class_151
      // 040: invokestatic org/rusherhack/client/impl/Module_76467B.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 043: athrow
      // 044: ldc2_w -524777531546593503
      // 047: lload 2
      // 048: pop2
      // 049: pop2
      // 04a: getstatic net/minecraft/class_243.field_1353 Lnet/minecraft/class_243;
      // 04d: astore 0
      // 04e: ldc2_w 69420.0
      // 051: dstore 6
      // 053: aload 1
      // 054: ldc2_w -526975466614348900
      // 057: lload 2
      // 058: pop2
      // 059: pop2
      // 05a: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 05d: dup
      // 05e: astore 9
      // 060: instanceof net/minecraft/class_2846
      // 063: iload 4
      // 065: ifeq 100
      // 068: ifeq 0f0
      // 06b: goto 07b
      // 06e: ldc2_w -528962437612737870
      // 071: lload 2
      // 072: pop2
      // 073: pop2
      // 074: checkcast net/minecraft/class_151
      // 077: invokestatic org/rusherhack/client/impl/Module_76467B.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 07a: athrow
      // 07b: aload 9
      // 07d: checkcast net/minecraft/class_2846
      // 080: dup
      // 081: astore 8
      // 083: ldc2_w -525375320356345886
      // 086: lload 2
      // 087: pop2
      // 088: pop2
      // 089: invokevirtual net/minecraft/class_2846.method_12362 ()Lnet/minecraft/class_2338;
      // 08c: iload 4
      // 08e: ifeq 0c6
      // 091: ldc2_w -525448801656582192
      // 094: lload 2
      // 095: pop2
      // 096: pop2
      // 097: getstatic net/minecraft/class_2338.field_10980 Lnet/minecraft/class_2338;
      // 09a: if_acmpne 0bb
      // 09d: goto 0ad
      // 0a0: ldc2_w -528962437612737870
      // 0a3: lload 2
      // 0a4: pop2
      // 0a5: pop2
      // 0a6: checkcast net/minecraft/class_151
      // 0a9: invokestatic org/rusherhack/client/impl/Module_76467B.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ac: athrow
      // 0ad: return
      // 0ae: ldc2_w -528962437612737870
      // 0b1: lload 2
      // 0b2: pop2
      // 0b3: pop2
      // 0b4: checkcast net/minecraft/class_151
      // 0b7: invokestatic org/rusherhack/client/impl/Module_76467B.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ba: athrow
      // 0bb: aload 8
      // 0bd: ldc2_w -525375320356345886
      // 0c0: lload 2
      // 0c1: pop2
      // 0c2: pop2
      // 0c3: invokevirtual net/minecraft/class_2846.method_12362 ()Lnet/minecraft/class_2338;
      // 0c6: aload 8
      // 0c8: ldc2_w -526687134338659170
      // 0cb: lload 2
      // 0cc: pop2
      // 0cd: pop2
      // 0ce: invokevirtual net/minecraft/class_2846.method_12360 ()Lnet/minecraft/class_2350;
      // 0d1: ldc2_w -525670960023253266
      // 0d4: lload 2
      // 0d5: pop2
      // 0d6: pop2
      // 0d7: checkcast net/minecraft/class_2350
      // 0da: checkcast net/minecraft/class_2338
      // 0dd: invokestatic org/rusherhack/client/C_A5B9D1.ҿ (Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;)Lnet/minecraft/class_243;
      // 0e0: astore 0
      // 0e1: ldc2_w -525014162392207229
      // 0e4: lload 2
      // 0e5: pop2
      // 0e6: pop2
      // 0e7: invokestatic org/rusherhack/client/api/utils/PlayerUtils.getBlockReach ()D
      // 0ea: dstore 6
      // 0ec: aload 0
      // 0ed: goto 1d3
      // 0f0: aload 1
      // 0f1: ldc2_w -526975466614348900
      // 0f4: lload 2
      // 0f5: pop2
      // 0f6: pop2
      // 0f7: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 0fa: dup
      // 0fb: astore 9
      // 0fd: instanceof net/minecraft/class_2885
      // 100: iload 4
      // 102: ifeq 164
      // 105: ifeq 13f
      // 108: goto 118
      // 10b: ldc2_w -528962437612737870
      // 10e: lload 2
      // 10f: pop2
      // 110: pop2
      // 111: checkcast net/minecraft/class_151
      // 114: invokestatic org/rusherhack/client/impl/Module_76467B.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 117: athrow
      // 118: aload 9
      // 11a: checkcast net/minecraft/class_2885
      // 11d: ldc2_w -526872970235898539
      // 120: lload 2
      // 121: pop2
      // 122: pop2
      // 123: invokevirtual net/minecraft/class_2885.method_12543 ()Lnet/minecraft/class_3965;
      // 126: ldc2_w -529119949165592386
      // 129: lload 2
      // 12a: pop2
      // 12b: pop2
      // 12c: invokevirtual net/minecraft/class_239.method_17784 ()Lnet/minecraft/class_243;
      // 12f: astore 0
      // 130: ldc2_w -525014162392207229
      // 133: lload 2
      // 134: pop2
      // 135: pop2
      // 136: invokestatic org/rusherhack/client/api/utils/PlayerUtils.getBlockReach ()D
      // 139: dstore 6
      // 13b: aload 0
      // 13c: goto 1d3
      // 13f: aload 1
      // 140: ldc2_w -526975466614348900
      // 143: lload 2
      // 144: pop2
      // 145: pop2
      // 146: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 149: dup
      // 14a: astore 9
      // 14c: iload 4
      // 14e: ifeq 169
      // 151: instanceof net/minecraft/class_2824
      // 154: goto 164
      // 157: ldc2_w -528962437612737870
      // 15a: lload 2
      // 15b: pop2
      // 15c: pop2
      // 15d: checkcast net/minecraft/class_151
      // 160: invokestatic org/rusherhack/client/impl/Module_76467B.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 163: athrow
      // 164: ifeq 1d2
      // 167: aload 9
      // 169: checkcast net/minecraft/class_2824
      // 16c: astore 8
      // 16e: ldc2_w -524888724856804748
      // 171: lload 2
      // 172: pop2
      // 173: pop2
      // 174: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 177: ldc2_w -529037204221426452
      // 17a: lload 2
      // 17b: invokedynamic Ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/Module_76467B.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 180: aload 8
      // 182: checkcast org/rusherhack/client/api/accessors/packet/IMixinServerboundInteractPacket
      // 185: ldc2_w -525141180206189405
      // 188: lload 2
      // 189: pop2
      // 18a: pop2
      // 18b: invokeinterface org/rusherhack/client/api/accessors/packet/IMixinServerboundInteractPacket.getEntityId ()I 1
      // 190: ldc2_w -525557703391116766
      // 193: lload 2
      // 194: invokedynamic Ç (Ljava/lang/Object;IJJ)Lnet/minecraft/class_1297; bsm=org/rusherhack/client/impl/Module_76467B.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 199: dup
      // 19a: astore 9
      // 19c: iload 4
      // 19e: ifeq 1b7
      // 1a1: ifnonnull 1b5
      // 1a4: goto 1b4
      // 1a7: ldc2_w -528962437612737870
      // 1aa: lload 2
      // 1ab: pop2
      // 1ac: pop2
      // 1ad: checkcast net/minecraft/class_151
      // 1b0: invokestatic org/rusherhack/client/impl/Module_76467B.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1b3: athrow
      // 1b4: return
      // 1b5: aload 9
      // 1b7: bipush 3
      // 1b8: bipush 3
      // 1b9: ixor
      // 1ba: bipush 1
      // 1bb: dup
      // 1bc: pop2
      // 1bd: ldc2_w -528633890104390842
      // 1c0: lload 2
      // 1c1: invokedynamic ô (Ljava/lang/Object;ZJJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/impl/Module_76467B.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c6: astore 0
      // 1c7: ldc2_w -525027026008072561
      // 1ca: lload 2
      // 1cb: pop2
      // 1cc: pop2
      // 1cd: invokestatic org/rusherhack/client/api/utils/PlayerUtils.getEntityReach ()D
      // 1d0: dstore 6
      // 1d2: aload 0
      // 1d3: ldc2_w -524777531546593503
      // 1d6: lload 2
      // 1d7: pop2
      // 1d8: pop2
      // 1d9: getstatic net/minecraft/class_243.field_1353 Lnet/minecraft/class_243;
      // 1dc: if_acmpeq 2c4
      // 1df: aload 0
      // 1e0: ldc2_w -527138208453604996
      // 1e3: lload 2
      // 1e4: pop2
      // 1e5: pop2
      // 1e6: checkcast net/minecraft/class_243
      // 1e9: invokestatic org/rusherhack/client/C_B160FD.Ԃ (Lnet/minecraft/class_243;)F
      // 1ec: f2d
      // 1ed: dload 6
      // 1ef: dcmpl
      // 1f0: ifle 2c4
      // 1f3: goto 203
      // 1f6: ldc2_w -528962437612737870
      // 1f9: lload 2
      // 1fa: pop2
      // 1fb: pop2
      // 1fc: checkcast net/minecraft/class_151
      // 1ff: invokestatic org/rusherhack/client/impl/Module_76467B.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 202: athrow
      // 203: aload 1
      // 204: ldc2_w -525726029796513970
      // 207: lload 2
      // 208: pop2
      // 209: pop2
      // 20a: invokevirtual org/rusherhack/core/event/type/Event.getStage ()Lorg/rusherhack/core/event/stage/Stage;
      // 20d: ldc2_w -524685338792307186
      // 210: lload 2
      // 211: pop2
      // 212: pop2
      // 213: getstatic org/rusherhack/core/event/stage/Stage.POST Lorg/rusherhack/core/event/stage/Stage;
      // 216: if_acmpne 245
      // 219: goto 229
      // 21c: ldc2_w -528962437612737870
      // 21f: lload 2
      // 220: pop2
      // 221: pop2
      // 222: checkcast net/minecraft/class_151
      // 225: invokestatic org/rusherhack/client/impl/Module_76467B.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 228: athrow
      // 229: ldc2_w -524888724856804748
      // 22c: lload 2
      // 22d: pop2
      // 22e: pop2
      // 22f: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 232: ldc2_w -527319922402907706
      // 235: lload 2
      // 236: invokedynamic Ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_76467B.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23b: ldc2_w -528849135600652903
      // 23e: lload 2
      // 23f: invokedynamic Ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/impl/Module_76467B.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 244: astore 0
      // 245: ldc2_w -524888724856804748
      // 248: lload 2
      // 249: pop2
      // 24a: pop2
      // 24b: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 24e: ldc2_w -527319922402907706
      // 251: lload 2
      // 252: invokedynamic Ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_76467B.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 257: ldc2_w -525320459360914036
      // 25a: lload 2
      // 25b: invokedynamic Ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_634; bsm=org/rusherhack/client/impl/Module_76467B.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 260: new net/minecraft/class_2828$class_2829
      // 263: dup
      // 264: aload 0
      // 265: ldc2_w -525650734999431756
      // 268: lload 2
      // 269: pop2
      // 26a: pop2
      // 26b: getfield net/minecraft/class_243.field_1352 D
      // 26e: aload 0
      // 26f: ldc2_w -528784863178657915
      // 272: lload 2
      // 273: pop2
      // 274: pop2
      // 275: getfield net/minecraft/class_243.field_1351 D
      // 278: aload 0
      // 279: ldc2_w -528728741196356622
      // 27c: lload 2
      // 27d: pop2
      // 27e: pop2
      // 27f: getfield net/minecraft/class_243.field_1350 D
      // 282: ldc2_w -524888724856804748
      // 285: lload 2
      // 286: pop2
      // 287: pop2
      // 288: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 28b: ldc2_w -527319922402907706
      // 28e: lload 2
      // 28f: invokedynamic Ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_76467B.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 294: ldc2_w -527046159520566981
      // 297: lload 2
      // 298: invokedynamic Ç (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_76467B.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29d: ldc2_w -524888724856804748
      // 2a0: lload 2
      // 2a1: pop2
      // 2a2: pop2
      // 2a3: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2a6: ldc2_w -527319922402907706
      // 2a9: lload 2
      // 2aa: invokedynamic Ä (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_76467B.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2af: ldc2_w -527453395694907759
      // 2b2: lload 2
      // 2b3: invokedynamic Ä (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_76467B.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b8: invokespecial net/minecraft/class_2828$class_2829.<init> (DDDZZ)V
      // 2bb: ldc2_w -528321137880719395
      // 2be: lload 2
      // 2bf: invokedynamic Ç (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_76467B.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c4: return
   }

   static {
      b();
      long var0 = a ^ 86039257623299L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[5];
      int var7 = 0;
      String var6 = "çø&>\u001b\u0015;&\u0001!M»LÜë-O(\u0012\tõMç)H÷ñ\u009fÚ\u0098\u000br\u0010.¦àË\u009f\u0085ñîö¸1ZòæÅ2H^sØs£Kêºù\u0002\u001cãù©\u0096\u0011´îßk1\u000f\u0095Ç®\u0016^\u009cË\u001bÀ\u009b{Ëî%\u0013q¿³=\u0082\u0005Þ\u00898+>_w\u00907víej\u009780a¹9\"f¹\"¡e\"Æ\bæ";
      int var8 = "çø&>\u001b\u0015;&\u0001!M»LÜë-O(\u0012\tõMç)H÷ñ\u009fÚ\u0098\u000br\u0010.¦àË\u009f\u0085ñîö¸1ZòæÅ2H^sØs£Kêºù\u0002\u001cãù©\u0096\u0011´îßk1\u000f\u0095Ç®\u0016^\u009cË\u001bÀ\u009b{Ëî%\u0013q¿³=\u0082\u0005Þ\u00898+>_w\u00907víej\u009780a¹9\"f¹\"¡e\"Æ\bæ"
         .length();
      char var5 = ' ';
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
                     c = new String[5];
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

                  var6 = "§,\u007fþ1Äôær¾dø\u0080e\u0015\tÛo°\u000f\u008b\u009eÔ\u009aw/\f·û\u008e\u008f\u0011\u0010u\"2Ufd\u0018?\u008dþj\\qlé\u009c";
                  var8 = "§,\u007fþ1Äôær¾dø\u0080e\u0015\tÛo°\u000f\u008b\u009eÔ\u009aw/\f·û\u008e\u008f\u0011\u0010u\"2Ufd\u0018?\u008dþj\\qlé\u009c".length();
                  var5 = ' ';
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 21279;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_76467B", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_76467B" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 56;
               case 1 -> 63;
               case 2 -> 5;
               case 3 -> 53;
               case 4 -> 30;
               case 5 -> 61;
               case 6 -> 29;
               case 7 -> 2;
               case 8 -> 49;
               case 9 -> 52;
               case 10 -> 37;
               case 11 -> 57;
               case 12 -> 39;
               case 13 -> 62;
               case 14 -> 41;
               case 15 -> 50;
               case 16 -> 25;
               case 17 -> 7;
               case 18 -> 22;
               case 19 -> 47;
               case 20 -> 31;
               case 21 -> 38;
               case 22 -> 33;
               case 23 -> 3;
               case 24 -> 35;
               case 25 -> 40;
               case 26 -> 13;
               case 27 -> 48;
               case 28 -> 27;
               case 29 -> 55;
               case 30 -> 6;
               case 31 -> 19;
               case 32 -> 1;
               case 33 -> 42;
               case 34 -> 0;
               case 35 -> 8;
               case 36 -> 12;
               case 37 -> 36;
               case 38 -> 10;
               case 39 -> 11;
               case 40 -> 54;
               case 41 -> 20;
               case 42 -> 46;
               case 43 -> 45;
               case 44 -> 16;
               case 45 -> 28;
               case 46 -> 18;
               case 47 -> 24;
               case 48 -> 51;
               case 49 -> 59;
               case 50 -> 21;
               case 51 -> 15;
               case 52 -> 34;
               case 53 -> 23;
               case 54 -> 58;
               case 55 -> 32;
               case 56 -> 44;
               case 57 -> 60;
               case 58 -> 9;
               case 59 -> 14;
               case 60 -> 26;
               case 61 -> 17;
               case 62 -> 43;
               default -> 4;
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
      f[0] = "&Wr\u0010.l:MpL4x*N;]0p,Ka\u00105t9I;ʚ";
      f[1] = "M-8\u0004LFQ7:XVRA4qIQAGq,OJGK18\u0004{]W2\fOJGK18";
      f[2] = "A$<2\u0017P]>>n\rDM=u\u007f\tLK8/2\fH^:uƟ";
      f[3] = "\u0004C<?\u0002\u0011\u000fL-pj\u0011\u0001C>";
      f[4] = float.class;
      g[4] = "java/lang/Float";
      f[5] = "18q\u001eT\"-\"sBN6=!8SI%;deUR#7$q\u001eh\"3(sBu2*>\u007f^A";
      f[6] = "\u0012v:*!=\u000el8v;)\u001eosg?!\u0018j)*28\u0014*;a2<\bv8*>'\u0019q1a}\u0005\u0012`(h6";
      f[7] = "H1\u0002'\u0005(a\b\u001e=\u0007t{\u001c\u000e>Le|\u000f\b{\u0011cg\t\u0004;\u0005(@\u0018\u0019!\u000bhtF";
      f[8] = void.class;
      g[8] = "java/lang/Void";
      f[9] = "1\u0016\u000f4\u001b\u0000/\u001e\u0015{S\u00005\u0014\r<Z\u001bu5\u0016:Y\u0010:\u0019* E\u00057\u001e\u001c'";
      f[10] = "dL=Aq\u0016xV?\u001dk\u0002hUt\fl\u0011n\u00109\u0000n\u000ejP>As\u0011d]?\u001cp\neYt,l\u000ef_4\u000bS\u0011d]?\u001cp\neY\t\u0006m\b";
      f[11] = "\u0012O\u0011\u0019\f\t\u0019@\u0000Vq\u0011\nG\t\u001f";
      f[12] = "P\u0006ba\u0012\fL\u001c`=\b\u0018\\\u001f+,\f\u0010Z\u001aqa\u0001\tVZc*\u0001\rJ\u0006`a\r\u0016[\u0001i*N4P\u0010p#\u0005:^\u0000`(\u000f\u000bF";
      f[13] = "\u0019p0=Py\u0005j2aJm\u0015iypM~\u0013,\"gK`\u0005,\u0003zOi\u0004";
      f[14] = "k.~Z6qw4|\u0006,eg77\u0017+varj\u00110pm2~Z\u0017ap(p\u001a#";
      f[15] = "\tt2[{b\u0002{#\u0014\u001al\tp'N";
      f[16] = "\u0006\u001fixt\f\u0006\u001f~$x\u0003\u001cT~:x\u0016\u001b%,c(";
      f[17] = "@dY;?'@dNg3(Z/Ny3=]^\u001a!d";
      f[18] = boolean.class;
      g[18] = "java/lang/Boolean";
      f[19] = "\u0014\u001e/&u-\u0014\u001e8zy\"\u000eU8dy7\t$h9(";
      f[20] = "V\u0012cL,`J\ba\u00106tZ\u000b*\u00012|\\\u000epL\u001c";
      f[21] = "Z\u001e\"c\u0015\u000eZ\u001e5?\u0019\u0001@U5!\u0019\u0014G$dyK";
      f[22] = "\u0000cy\u001eVa\u001cy{BLu\fz0SH}\n\u007fj\u001eEd\u0006?{FAz\u001bb0^A`\u0018~l[\nQ\u0019tpDtu\fz{D";
      f[23] = "m%3mt\u001am%$1x\u0015wn$/x\u0000p\u001fuv E";
      f[24] = "'t<6\u001f;'t+j\u00134=?+t\u0013!:N~+J";
      f[25] = "4A-\u001eM\u00184A:BA\u0017.\n:\\A\u0002){j\t\u0016D";
      f[26] = double.class;
      g[26] = "java/lang/Double";
      f[27] = "\u0015\u0006Hj'V\t\u001cJ6=B\u0019\u001f\u0001'9J\u001f\u001a[jГ";
      f[28] = "\bb$\u0012\u0011\u001b\bb3N\u001d\u0014\u0012)3P\u001d\u0001\u0015Xa\u000eEE";
      f[29] = "NN\u0001\".rRT\u0003~4fBWHo0nDR\u0012\"5jQPHȔ";
      f[30] = int.class;
      g[30] = "java/lang/Integer";
      f[31] = "w~iS$\u000fw~~\u000f(\u0000m5~\u0011(\u0015jD+N}";
      f[32] = "aw1osYaw&3\u007fV{<&-\u007fC|Mwr-\b";
      f[33] = "t\u0002)'Ist\u0002>{E|nI>eEii8o:\u0011*";
      f[34] = "uw\u0002,heim\u0000prqynKaub\u007f+\u0000t\u007f~n+\u0011{ju4@\u0013gtd";
      f[35] = ">6H\u0017\u001f$\",JK\u000502/\u0001Z\u0002#4jJO\b?%j\\M\f64j|M\f64";
      f[36] = "f\u001d\u0002l\u0015zf\u001d\u00150\u0019u|V\u0015.\u0019`{'DzL%";
      f[37] = "5D\rt;&)^\u000f(!29]D9%:?X\u001et(#3\u0018\u000b9*6)E\u0005(:}*W\t1,'t\u007f'31:4e\u000f(?6(T\u0005/'7\u0013X\u001e?;29B:;*8?B";
      f[38] = "wzd\u0004\b\u000bk`fX\u0012\u001f{c-I\u0016\u0017}fw\u0004\u001b\u000eq&v^\u0013\u0012k&SF\u001b\u0007}zV^\u0013\u0012k";
      f[39] = "~\u0012F[a\nb\bD\u0007{\u001er\u000b\u000f\u0016\u007f\u0016t\u000eU[r\u000fxNf\u0019|\u001dp\fR";
      f[40] = "V_J(DHV_]tHGL\u0014]jHRKe\f>\u0011\u0014";
      f[41] = "k\u00020O3pnL3M^y`\u001dk]\t*0O112/z\u0013uT.)e\u0000";
      f[42] = ")RZpG?!\u0016\bx(auS=zLsu/\nk\u0013~sI\u0003cGs\u0018";
      f[43] = "i{9BTQ>r'\roAdx-\u00108\u0016:/u|\u0005]:k$\u001b\u0000\u00139i";
      f[44] = "5ue\b\u001889q%tӳIim?\u0015\u0001%hl`\u001d";
      f[45] = "F1G_>=Hj\u0001X^Չ+`\u0019\u001a3\u007f\u0015q\u0003CdC\u0011r\u001dEb&IqES^";
      f[46] = "@T:\u0011R\u001a\u0012X=J#JCO\u001a\u0019HFCOB\u001eRICV:\u0001[HS3";
      f[47] = "i\u0005VR\u0016\u0010lKUP{\u0012n\u000b\tK\u0017 9KY\u0016KwoO\u0012O\u0001\u0012sI\r\\{";
      f[48] = "\u0003\u0010Y\u0016`UT\u0019GY[E\u000e\u0013MD\f\u0012QN\u0016(4V\u000e\u0002G\u0015`\u0014U\u0018";
      f[49] = ")\u007fUO<D/gUBE\u001a${SI)(p8\f\u001ey\u007f$b\bCyA5xQ\u0014E";
      f[50] = "E\u0015DUv[\u0007KX\u0017\u0018S\u0014E]\u0011dD\u0003qQ\u0016dH\u001fEGj%\u0010\u0019OA\nrK\u0004\u0012<T\"P\u0015ZZS%\u0013A*";
      f[51] = "\u0011{Yhcq\u001d\u007f\u0019\u0014w\u0000\u001cg\u0005vtf\u0019?\u0000i\u001ej\u0015b\u0001~xoMg\u001e\u0014";
      f[52] = "0\u001dZ$3L!\u0007\u0003s\u000f\u001c<\u0015\u0005%XKfEXIn\u0010<CQ86\rm\u0012";
      f[53] = "\u0019\\\u0003N\u0016i\u001c\u0012\u0000L{k\u001eR\\W\u0017YL\u0015\u0005\u0000J\u000e\u001eK\u0007]G0\u000fQ^\n{";
      f[54] = "qt(N95t19\u001f]˺\u0010m>\u000f>ama#\u0012 X|7(\u0017'=`17\u0004]5u4>Hc$omit";
      f[55] = "Bgp\u0003O-S})Ts}No/\u0002$*\u0014?sn\u0012qN9{\u001fJl\u001fh";
      f[56] = "\u0011qD\tA\u0012Vh_\u0003,T/3\u001c\u001dCCKe\u001e\u0015Ex\u001f=X\b\u0017\u001cI?P\u000e,";
      f[57] = "f\u0014-se-n\u0010+.\u001bΊ\u0005\u0019y3f#`E8p`@";
      f[58] = "p\u0015bw5R|\u0011\"\u000bĲ#p\u0015bw5R|\u0011\"";
      f[59] = "%(\u0013mRL+ \u0015mh+Q\u0007{N2s%(\u0013mRL+ \u0015m";
      f[60] = "\u0000Mx46$\fI8HɱU^\u0002/-tn\tJ+-";
      f[61] = "c7\u0016N\u001f\"k.\u0018J >j,INL\f:j\u0016\u0019\u001f[i!EDE#v(DT e=)EYFb:j\u0011)";
      f[62] = "\u000bBy^e>_\u000e,S\n\u0015uhWfNS\u000bBy^e>_\u000e,S";
      f[63] = "bp\u000ef12'wW1Z=1/Cl\u001d-XqA`>\u007f=)B8(Cbp\u000ef12'wW1Z";
      f[64] = "{\u0004wCW|~Af\u00123Ҧ\u001a\u001akI\u0002.%\u0000i\u0010C\u0011|Gt\u0019O|!\u0010w\u00013|\u007fDaE\rme\u001d6y";
      f[65] = "cl+Oe@\u007f/*E\u0007]i-H^n]iQtD8Ia,)Ge\u000b\u0004";
      f[66] = "\u0004GG\u0007\u00133P\u0005\u001c\u001d}k\u0006FF\u001c\u0011Y[\u0006\u0018J}jRB[\u0018\u00186\u0013\u0001]{\u001fc\u0010Y\u001f\u0006\u0013~\rG&";
      f[67] = "\u000f;\u001fJ\fX\u001e!F\u001d0\b\u00033@Kg_Yc\u001e'Q\u0004\u0003e\u0014V\t\u0019R4";
      f[68] = "V$0[5:I.bM\r`C;=UaR\u0017}f\f7\u0005K m\u00032:Q\"4B\r";
      f[69] = "\u0019\u0000lNVP\u0003\u00025\u000fi\u0001\u001d\n8\u0013>VDVlGi\n\u001bWm@V\u0010\u0019\u000e,";
      f[70] = "|!\u000b\tkQp%Kuȅ  9Q\u0014rL!8\u000e\u001c";
      f[71] = "v#\"-sKsm!/\u001eB}<y?I\u0017-m!SzK#6\"*rR-2";
      f[72] = "wte\u0002\u000b{g2kTh(c4\u0017\\\u0014&r9\u001bVh#70'Y\r\u007fvs!:";
      f[73] = "00-\n\fSd|x\u0007c\u007fO\u000e\u0007=\"bD@\u007f\u000b\bOf-+G]B";
      f[74] = "{/cnZyyktzddo*Gg\u0003`a\f`j\u000fk\u00027ob_;sor3\u000e\u000b";
      f[75] = "Z9X/uXX}O;KEN<{$7K_1l/\"AC@W *\u0011\u00131\u000f={@#";
      f[76] = "_~O\u0004ek^\u007f\u0010\f\u0001|\teq\u0004zf\u000exK\u0004}vd'T\u00039b\u0014hO\u001a9\u0007_~O\u0004ek^\u007f\u0010\f\u0001";
      f[77] = "\u0012\u0013#(ir\tY (\u0010.\u0003(&+`uSVq\"~:";
      f[78] = "y!\u001fQJ\u0001$\"B\u0013/$Y\u001c|*H\u001a!<EW\u0015\u0019|~";
      f[79] = "'L]!d@6V\u0004vX\u0010+D\u0002 \u000fGq\u0014]L5\u001bqDZr$\u0001(\u0013";
      f[80] = "(C.3T\u001ex\u0010p>oW\u0019\u0018v*\u0000@}Nt\"\u0006{)\u00162?T\u001f\u007f\u0014:9o";
      f[81] = "`'\u0005Pm\u0018ke\u0003[]\u0006w!Y\\14#g\u0004\u0007fcz%_Z$X|=_W]";
      f[82] = ">\r=?\u000e'!\u0007o)6}+\u001201ZO\u007fTkh\u000e\u0018 V(6Ju}\u0001+.6";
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
               var12 = D(1086435005741742L, 0L);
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
               var23 = D(1086435005741742L, 0L);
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
               var23 = D(1086435005741742L, 0L);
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
         if (var8 != 196 && var8 != 's' && var8 != 'n' && var8 != 213) {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 199) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 244) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 196) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 's') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'n') {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_76467B" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
