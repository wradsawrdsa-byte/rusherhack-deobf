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
import java.util.SortedSet;
import java.util.function.BooleanSupplier;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.internal.EventKeybindPress;
import org.rusherhack.client.api.events.player.EventMove;
import org.rusherhack.client.api.events.player.EventMove$Mount;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.BindSetting;
import org.rusherhack.client.impl.events.game.C_8ADD44;
import org.rusherhack.client.impl.events.game.C_8FBDD2;
import org.rusherhack.client.impl.events.game.render.C_78B05A;
import org.rusherhack.core.bind.key.IKey;
import org.rusherhack.core.bind.key.NullKey;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class Module_AD3BE8 extends ToggleableModule {
   private final Timer Ӫ;
   private final EnumSetting<Enum_F1B90A> μ;
   private boolean ք;
   private final NumberSetting<Float> ґ;
   private boolean º;
   private final BindSetting Ƕ;
   private static final long a = C_D10D50.a(2134826937038695221L, 7603694920102362641L, MethodHandles.lookup().lookupClass()).a(55071043108820L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map i;
   private static final Object[] j = new Object[172];
   private static final String[] k = new String[172];

   @Subscribe
   private void Ԅ(EventMove$Mount param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_AD3BE8.a J
      // 03: ldc2_w 31084848198922
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -8086228870209873655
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
      // 18: iload 4
      // 1a: ifeq 5c
      // 1d: ldc2_w -8088092518670843056
      // 20: lload 2
      // 21: pop2
      // 22: pop2
      // 23: getfield org/rusherhack/client/impl/Module_AD3BE8.μ Lorg/rusherhack/core/setting/EnumSetting;
      // 26: ldc2_w -8073218791553529593
      // 29: lload 2
      // 2a: pop2
      // 2b: pop2
      // 2c: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2f: ldc2_w -8071421976424056872
      // 32: lload 2
      // 33: pop2
      // 34: pop2
      // 35: getstatic org/rusherhack/client/impl/Enum_F1B90A.SAND Lorg/rusherhack/client/impl/Enum_F1B90A;
      // 38: if_acmpne ab
      // 3b: goto 4b
      // 3e: ldc2_w -8087953688143837058
      // 41: lload 2
      // 42: pop2
      // 43: pop2
      // 44: checkcast net/minecraft/class_151
      // 47: invokestatic org/rusherhack/client/impl/Module_AD3BE8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4a: athrow
      // 4b: aload 1
      // 4c: goto 5c
      // 4f: ldc2_w -8087953688143837058
      // 52: lload 2
      // 53: pop2
      // 54: pop2
      // 55: checkcast net/minecraft/class_151
      // 58: invokestatic org/rusherhack/client/impl/Module_AD3BE8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5b: athrow
      // 5c: aload 0
      // 5d: iload 4
      // 5f: ifeq d4
      // 62: ldc2_w -8070616424217609295
      // 65: lload 2
      // 66: pop2
      // 67: pop2
      // 68: invokevirtual org/rusherhack/client/api/events/player/EventMove$Mount.getEntity ()Lnet/minecraft/class_1297;
      // 6b: aload 0
      // 6c: ldc2_w -8070616424217609295
      // 6f: lload 2
      // 70: pop2
      // 71: pop2
      // 72: invokevirtual org/rusherhack/client/api/events/player/EventMove$Mount.getEntity ()Lnet/minecraft/class_1297;
      // 75: ldc2_w -8087085202425406773
      // 78: lload 2
      // 79: pop2
      // 7a: pop2
      // 7b: invokevirtual net/minecraft/class_1297.method_5829 ()Lnet/minecraft/class_238;
      // 7e: ldc2_w -8071533612954677470
      // 81: lload 2
      // 82: pop2
      // 83: pop2
      // 84: checkcast net/minecraft/class_238
      // 87: checkcast net/minecraft/class_1297
      // 8a: invokevirtual org/rusherhack/client/impl/Module_AD3BE8.ɸ (Lnet/minecraft/class_1297;Lnet/minecraft/class_238;)Ljava/util/SortedSet;
      // 8d: ldc2_w -8086868512782430020
      // 90: lload 2
      // 91: pop2
      // 92: pop2
      // 93: invokeinterface java/util/Set.isEmpty ()Z 1
      // 98: ifeq b9
      // 9b: goto ab
      // 9e: ldc2_w -8087953688143837058
      // a1: lload 2
      // a2: pop2
      // a3: pop2
      // a4: checkcast net/minecraft/class_151
      // a7: invokestatic org/rusherhack/client/impl/Module_AD3BE8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // aa: athrow
      // ab: return
      // ac: ldc2_w -8087953688143837058
      // af: lload 2
      // b0: pop2
      // b1: pop2
      // b2: checkcast net/minecraft/class_151
      // b5: invokestatic org/rusherhack/client/impl/Module_AD3BE8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // b8: athrow
      // b9: aload 0
      // ba: ldc2_w -8070616424217609295
      // bd: lload 2
      // be: pop2
      // bf: pop2
      // c0: invokevirtual org/rusherhack/client/api/events/player/EventMove$Mount.getEntity ()Lnet/minecraft/class_1297;
      // c3: bipush 5
      // c4: bipush 2
      // c5: ishr
      // c6: dup
      // c7: dup
      // c8: pop2
      // c9: ldc2_w -8087889329782518627
      // cc: lload 2
      // cd: pop2
      // ce: pop2
      // cf: putfield net/minecraft/class_1297.field_5960 Z
      // d2: aload 1
      // d3: aload 0
      // d4: ldc2_w -8071490142057046230
      // d7: lload 2
      // d8: pop2
      // d9: pop2
      // da: checkcast org/rusherhack/client/api/events/player/EventMove
      // dd: invokevirtual org/rusherhack/client/impl/Module_AD3BE8.ϫ (Lorg/rusherhack/client/api/events/player/EventMove;)V
      // e0: return
   }

   public Module_AD3BE8() {
      long var1 = a ^ 30412065316974L;
      short var10002 = 5600;
      long var10003 = 8954046054555499459L ^ var1;
      short var8 = 7829;
      long var10004 = 2894405080960086196L ^ var1;
      var10004 = -7304902123591702186L;
      super("Phase", "Phase through blocks", ModuleCategory.PLAYER);
      short var22 = 28414;
      long var10005 = 4956769106892177624L ^ var1;
      var10005 = -7304136033702898874L;
      String var23 = "Mode";
      var10005 = -7301043009265206191L;
      this.μ = new EnumSetting<>(var23, Enum_F1B90A.PEARL);
      short var9 = 10551;
      var10004 = 7103419335672137490L ^ var1;
      var10004 = -7308586801582022937L;
      String var10 = "Speed";
      var10005 = -7304534029817476552L;
      Float var26 = 1.0F;
      long var10006 = -7304534029817476552L;
      Float var33 = 0.1F;
      long var10007 = -7304534029817476552L;
      NumberSetting var10001 = new NumberSetting<>(var10, var26, var33, 5.0F);
      BooleanSupplier var5 = () -> {
         long var1x = a ^ 110252010804238L;

         try {
            long var4x = -5853225173208767916L;
            var4x = -5840515280679950333L;
            Object var10000 = this.μ.getValue();
            var4x = -5851015951003367375L;
            if (var10000 != Enum_F1B90A.PEARL) {
               int var7x = 2 ^ 3;
               return (boolean)(2 ^ 3);
            }
         } catch (class_151 var3x) {
            long var10001x = -5853086342681630342L;
            throw a(var3x);
         }

         boolean var10002x = true;
         return false;
      };
      var10003 = -7306593631280630908L;
      this.ґ = var10001.setVisibility(var5);
      var10002 = 22087;
      var10003 = 7216430853988022373L ^ var1;
      var10003 = -7304136033702898874L;
      short var14 = 16666;
      var10004 = 4909162192276746042L ^ var1;
      var10004 = -7308586801582022937L;
      String var15 = "Key to throw the pearl";
      var10004 = -7306669025457568093L;
      BindSetting var3 = new BindSetting("Throw", var15, NullKey.INSTANCE);
      BooleanSupplier var7 = () -> {
         long var1x = a ^ 137542588403301L;

         try {
            long var4x = -5427343423731697601L;
            var4x = -5433228918536818072L;
            Object var10000 = this.μ.getValue();
            var4x = -5429623025385090470L;
            if (var10000 == Enum_F1B90A.PEARL) {
               int var7x = 3 & 5;
               return (boolean)(3 & 5);
            }
         } catch (class_151 var3x) {
            long var10001x = -5427205177328635119L;
            throw a(var3x);
         }

         boolean var10002x = true;
         return false;
      };
      var10003 = -7303896773875045424L;
      this.Ƕ = var3.setVisibility(var7);
      this.Ӫ = new Timer();
      boolean var17 = true;
      Setting[] var4 = new Setting[3];
      boolean var18 = true;
      int var19 = 3 >> 2;
      boolean var34 = true;
      var10005 = -7303337377031956940L;
      var4[var19] = this.μ;
      int var20 = 2 ^ 3;
      int var36 = 2 ^ 3;
      var10005 = -7303708518854965119L;
      var4[var20] = this.ґ;
      boolean var38 = true;
      var10005 = -7306848318962009662L;
      var4[2] = this.Ƕ;
      e<"f">(this, var4, -7303537532017504066L, var1);
   }

   @Subscribe
   private void Ǝ(EventMove param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_AD3BE8.a J
      // 03: ldc2_w 123917156110297
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 8441522304012083635
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_9EA2A6.Ō ()I
      // 11: istore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 1
      // 18: iload 4
      // 1a: ifne 5c
      // 1d: ldc2_w 8435873508518967683
      // 20: lload 2
      // 21: pop2
      // 22: pop2
      // 23: getfield org/rusherhack/client/impl/Module_AD3BE8.μ Lorg/rusherhack/core/setting/EnumSetting;
      // 26: ldc2_w 8441230859779339220
      // 29: lload 2
      // 2a: pop2
      // 2b: pop2
      // 2c: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2f: ldc2_w 8444214719076732171
      // 32: lload 2
      // 33: pop2
      // 34: pop2
      // 35: getstatic org/rusherhack/client/impl/Enum_F1B90A.SAND Lorg/rusherhack/client/impl/Enum_F1B90A;
      // 38: if_acmpne b5
      // 3b: goto 4b
      // 3e: ldc2_w 8436011823641637549
      // 41: lload 2
      // 42: pop2
      // 43: pop2
      // 44: checkcast net/minecraft/class_151
      // 47: invokestatic org/rusherhack/client/impl/Module_AD3BE8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4a: athrow
      // 4b: aload 1
      // 4c: goto 5c
      // 4f: ldc2_w 8436011823641637549
      // 52: lload 2
      // 53: pop2
      // 54: pop2
      // 55: checkcast net/minecraft/class_151
      // 58: invokestatic org/rusherhack/client/impl/Module_AD3BE8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5b: athrow
      // 5c: iload 4
      // 5e: ifne e5
      // 61: ldc2_w 8438302679587281606
      // 64: lload 2
      // 65: pop2
      // 66: pop2
      // 67: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 6a: ldc2_w 8435707700389028425
      // 6d: lload 2
      // 6e: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_AD3BE8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73: ldc2_w 8438302679587281606
      // 76: lload 2
      // 77: pop2
      // 78: pop2
      // 79: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 7c: ldc2_w 8435707700389028425
      // 7f: lload 2
      // 80: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_AD3BE8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 85: ldc2_w 8437747112598143195
      // 88: lload 2
      // 89: invokedynamic f (Ljava/lang/Object;JJ)Lnet/minecraft/class_238; bsm=org/rusherhack/client/impl/Module_AD3BE8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8e: ldc2_w 8444049223094236657
      // 91: lload 2
      // 92: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/SortedSet; bsm=org/rusherhack/client/impl/Module_AD3BE8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 97: ldc2_w 8437149862935931503
      // 9a: lload 2
      // 9b: pop2
      // 9c: pop2
      // 9d: invokeinterface java/util/Set.isEmpty ()Z 1
      // a2: ifeq c3
      // a5: goto b5
      // a8: ldc2_w 8436011823641637549
      // ab: lload 2
      // ac: pop2
      // ad: pop2
      // ae: checkcast net/minecraft/class_151
      // b1: invokestatic org/rusherhack/client/impl/Module_AD3BE8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // b4: athrow
      // b5: return
      // b6: ldc2_w 8436011823641637549
      // b9: lload 2
      // ba: pop2
      // bb: pop2
      // bc: checkcast net/minecraft/class_151
      // bf: invokestatic org/rusherhack/client/impl/Module_AD3BE8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // c2: athrow
      // c3: ldc2_w 8438302679587281606
      // c6: lload 2
      // c7: pop2
      // c8: pop2
      // c9: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // cc: ldc2_w 8435707700389028425
      // cf: lload 2
      // d0: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_AD3BE8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d5: bipush 3
      // d6: bipush 5
      // d7: iand
      // d8: dup
      // d9: dup
      // da: pop2
      // db: ldc2_w 8436624926661687162
      // de: lload 2
      // df: invokedynamic ö (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/Module_AD3BE8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e4: aload 1
      // e5: aload 0
      // e6: ldc2_w 8444005814487262713
      // e9: lload 2
      // ea: pop2
      // eb: pop2
      // ec: checkcast org/rusherhack/client/api/events/player/EventMove
      // ef: invokevirtual org/rusherhack/client/impl/Module_AD3BE8.ϫ (Lorg/rusherhack/client/api/events/player/EventMove;)V
      // f2: return
   }

   @Subscribe(
      stage = Stage.ALL,
      priority = -997
   )
   private void Ӹ(EventPlayerUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_AD3BE8.a J
      // 003: ldc2_w 126113164425659
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -4362123980540635720
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Ș.ς ()I
      // 011: istore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 1
      // 018: ldc2_w -4363921782857986079
      // 01b: lload 2
      // 01c: invokedynamic í (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/EnumSetting; bsm=org/rusherhack/client/impl/Module_AD3BE8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 021: ldc2_w -4375452926299486794
      // 024: lload 2
      // 025: pop2
      // 026: pop2
      // 027: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 02a: ldc2_w -4361713101836278396
      // 02d: lload 2
      // 02e: pop2
      // 02f: pop2
      // 030: getstatic org/rusherhack/client/impl/ª.PEARL Lorg/rusherhack/client/impl/ª;
      // 033: if_acmpne 061
      // 036: ldc2_w -4361492609096913756
      // 039: lload 2
      // 03a: pop2
      // 03b: pop2
      // 03c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 03f: ldc2_w -4362961691072752597
      // 042: lload 2
      // 043: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_AD3BE8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 048: ldc2_w -4375051113279252573
      // 04b: lload 2
      // 04c: invokedynamic f (Ljava/lang/Object;JJ)Lnet/minecraft/class_1297; bsm=org/rusherhack/client/impl/Module_AD3BE8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 051: ifnull 06c
      // 054: goto 061
      // 057: ldc2_w -4363779069680548657
      // 05a: lload 2
      // 05b: invokedynamic ã (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_AD3BE8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 060: athrow
      // 061: return
      // 062: ldc2_w -4363779069680548657
      // 065: lload 2
      // 066: invokedynamic ã (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_AD3BE8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06b: athrow
      // 06c: aload 1
      // 06d: ldc2_w -4374271845194474992
      // 070: lload 2
      // 071: invokedynamic í (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_AD3BE8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: iload 4
      // 078: ifeq 0a7
      // 07b: ifne 08c
      // 07e: goto 08b
      // 081: ldc2_w -4363779069680548657
      // 084: lload 2
      // 085: invokedynamic ã (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_AD3BE8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: athrow
      // 08b: return
      // 08c: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, org/rusherhack/client/impl/Module_AD3BE8.lambda$onPlayerUpdate$2 (Lnet/minecraft/class_1799;)Z, (Lnet/minecraft/class_1799;)Z ]
      // 091: bipush 1
      // 092: dup
      // 093: pop2
      // 094: bipush 3
      // 095: bipush 5
      // 096: iand
      // 097: dup
      // 098: dup_x1
      // 099: dup
      // 09a: pop2
      // 09b: ldc2_w -4363354600167316413
      // 09e: lload 2
      // 09f: pop2
      // 0a0: pop2
      // 0a1: checkcast java/util/function/Predicate
      // 0a4: invokestatic org/rusherhack/client/api/utils/InventoryUtils.findItem (Ljava/util/function/Predicate;ZZ)I
      // 0a7: dup
      // 0a8: istore 8
      // 0aa: bipush -1
      // 0ab: bipush 1
      // 0ac: dup
      // 0ad: pop2
      // 0ae: iload 4
      // 0b0: ifeq 0d2
      // 0b3: if_icmpne 110
      // 0b6: goto 0c3
      // 0b9: ldc2_w -4363779069680548657
      // 0bc: lload 2
      // 0bd: invokedynamic ã (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_AD3BE8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: athrow
      // 0c3: bipush 3
      // 0c4: bipush 4
      // 0c5: goto 0d2
      // 0c8: ldc2_w -4363779069680548657
      // 0cb: lload 2
      // 0cc: invokedynamic ã (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_AD3BE8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: athrow
      // 0d2: iand
      // 0d3: aload 1
      // 0d4: dup_x1
      // 0d5: ldc2_w -4374177506954288801
      // 0d8: lload 2
      // 0d9: pop2
      // 0da: pop2
      // 0db: getstatic org/rusherhack/core/notification/NotificationType.ERROR Lorg/rusherhack/core/notification/NotificationType;
      // 0de: sipush 18741
      // 0e1: ldc2_w 2947151496555544260
      // 0e4: lload 2
      // 0e5: lxor
      // 0e6: pop2
      // 0e7: pop
      // 0e8: ldc_w "You have no ender pearls!"
      // 0eb: ldc2_w -4361991453882824045
      // 0ee: lload 2
      // 0ef: pop2
      // 0f0: pop2
      // 0f1: checkcast java/lang/String
      // 0f4: ldc2_w -4373317685530792574
      // 0f7: lload 2
      // 0f8: pop2
      // 0f9: pop2
      // 0fa: checkcast java/lang/String
      // 0fd: checkcast org/rusherhack/core/notification/NotificationType
      // 100: invokevirtual org/rusherhack/client/api/feature/module/Module.sendNotification (Lorg/rusherhack/core/notification/NotificationType;Ljava/lang/String;)V
      // 103: bipush 1
      // 104: dup
      // 105: pop2
      // 106: ldc2_w -4374271845194474992
      // 109: lload 2
      // 10a: invokedynamic ö (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/Module_AD3BE8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: return
      // 110: aload 1
      // 111: ldc2_w -4361492609096913756
      // 114: lload 2
      // 115: pop2
      // 116: pop2
      // 117: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 11a: ldc2_w -4362961691072752597
      // 11d: lload 2
      // 11e: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_AD3BE8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 123: ldc2_w -4361492609096913756
      // 126: lload 2
      // 127: pop2
      // 128: pop2
      // 129: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 12c: ldc2_w -4362961691072752597
      // 12f: lload 2
      // 130: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_AD3BE8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 135: ldc2_w -4360922276188506439
      // 138: lload 2
      // 139: invokedynamic f (Ljava/lang/Object;JJ)Lnet/minecraft/class_238; bsm=org/rusherhack/client/impl/Module_AD3BE8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13e: ldc2_w -4361492609096913756
      // 141: lload 2
      // 142: pop2
      // 143: pop2
      // 144: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 147: ldc2_w -4362961691072752597
      // 14a: lload 2
      // 14b: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_AD3BE8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 150: ldc2_w -4360922276188506439
      // 153: lload 2
      // 154: invokedynamic f (Ljava/lang/Object;JJ)Lnet/minecraft/class_238; bsm=org/rusherhack/client/impl/Module_AD3BE8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 159: ldc2_w -4361816445141230021
      // 15c: lload 2
      // 15d: pop2
      // 15e: pop2
      // 15f: getfield net/minecraft/class_238.field_1322 D
      // 162: dconst_1
      // 163: dadd
      // 164: ldc2_w -4373382274242838411
      // 167: lload 2
      // 168: pop2
      // 169: pop2
      // 16a: invokevirtual net/minecraft/class_238.method_35578 (D)Lnet/minecraft/class_238;
      // 16d: ldc2_w -0.1
      // 170: ldc2_w 0.5
      // 173: dup2_x2
      // 174: ldc2_w -4360667696853653328
      // 177: lload 2
      // 178: pop2
      // 179: pop2
      // 17a: invokevirtual net/minecraft/class_238.method_1009 (DDD)Lnet/minecraft/class_238;
      // 17d: ldc2_w -4373760467731070061
      // 180: lload 2
      // 181: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/SortedSet; bsm=org/rusherhack/client/impl/Module_AD3BE8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 186: dup
      // 187: astore 6
      // 189: iload 4
      // 18b: ifeq 200
      // 18e: ldc2_w -4362645425614250995
      // 191: lload 2
      // 192: pop2
      // 193: pop2
      // 194: invokeinterface java/util/Set.isEmpty ()Z 1
      // 199: ifeq 1f3
      // 19c: goto 1a9
      // 19f: ldc2_w -4363779069680548657
      // 1a2: lload 2
      // 1a3: invokedynamic ã (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_AD3BE8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a8: athrow
      // 1a9: bipush 5
      // 1aa: bipush 3
      // 1ab: ishr
      // 1ac: aload 1
      // 1ad: dup_x1
      // 1ae: ldc2_w -4374177506954288801
      // 1b1: lload 2
      // 1b2: pop2
      // 1b3: pop2
      // 1b4: getstatic org/rusherhack/core/notification/NotificationType.ERROR Lorg/rusherhack/core/notification/NotificationType;
      // 1b7: sipush 19013
      // 1ba: ldc2_w 6512818166839262647
      // 1bd: lload 2
      // 1be: lxor
      // 1bf: pop2
      // 1c0: pop
      // 1c1: ldc_w "You are not standing against a block!"
      // 1c4: ldc2_w -4375310684714694862
      // 1c7: lload 2
      // 1c8: pop2
      // 1c9: pop2
      // 1ca: checkcast java/lang/String
      // 1cd: ldc2_w -4373317685530792574
      // 1d0: lload 2
      // 1d1: pop2
      // 1d2: pop2
      // 1d3: checkcast java/lang/String
      // 1d6: checkcast org/rusherhack/core/notification/NotificationType
      // 1d9: invokevirtual org/rusherhack/client/api/feature/module/Module.sendNotification (Lorg/rusherhack/core/notification/NotificationType;Ljava/lang/String;)V
      // 1dc: bipush 1
      // 1dd: dup
      // 1de: pop2
      // 1df: ldc2_w -4374271845194474992
      // 1e2: lload 2
      // 1e3: invokedynamic ö (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/Module_AD3BE8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e8: return
      // 1e9: ldc2_w -4363779069680548657
      // 1ec: lload 2
      // 1ed: invokedynamic ã (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_AD3BE8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f2: athrow
      // 1f3: aload 6
      // 1f5: ldc2_w -4374413110623906055
      // 1f8: lload 2
      // 1f9: pop2
      // 1fa: pop2
      // 1fb: invokeinterface java/util/SortedSet.first ()Ljava/lang/Object; 1
      // 200: checkcast net/minecraft/class_2338
      // 203: astore 6
      // 205: ldc2_w -4362201024164204092
      // 208: lload 2
      // 209: pop2
      // 20a: pop2
      // 20b: invokestatic org/rusherhack/client/api/RusherHackAPI.getRotationManager ()Lorg/rusherhack/client/api/system/IRotationManager;
      // 20e: checkcast org/rusherhack/client/impl/C_89894F
      // 211: astore 7
      // 213: ldc2_w -4363692198133952930
      // 216: lload 2
      // 217: invokedynamic ß (JJ)[I bsm=org/rusherhack/client/impl/Module_AD3BE8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21c: aload 0
      // 21d: ldc2_w -4363755611574402447
      // 220: lload 2
      // 221: pop2
      // 222: pop2
      // 223: invokevirtual org/rusherhack/client/api/events/player/EventPlayerUpdate.getStage ()Lorg/rusherhack/core/event/stage/Stage;
      // 226: ldc2_w -4373447289038766063
      // 229: lload 2
      // 22a: pop2
      // 22b: pop2
      // 22c: invokevirtual java/lang/Enum.ordinal ()I
      // 22f: iaload
      // 230: lookupswitch 648 2 1 28 2 240
      // 24c: aload 6
      // 24e: goto 25b
      // 251: ldc2_w -4363779069680548657
      // 254: lload 2
      // 255: invokedynamic ã (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_AD3BE8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25a: athrow
      // 25b: bipush 0
      // 25c: ifne 31d
      // 25f: ldc2_w -4374614636521914829
      // 262: lload 2
      // 263: pop2
      // 264: pop2
      // 265: invokevirtual net/minecraft/class_2338.method_46558 ()Lnet/minecraft/class_243;
      // 268: ldc2_w -4360705352330831954
      // 26b: lload 2
      // 26c: pop2
      // 26d: pop2
      // 26e: checkcast net/minecraft/class_243
      // 271: invokestatic org/rusherhack/client/api/utils/RotationUtils.getRotations (Lnet/minecraft/class_243;)[F
      // 274: astore 0
      // 275: ldc_w 90.0
      // 278: dup
      // 279: fstore 5
      // 27b: aload 0
      // 27c: bipush 3
      // 27d: bipush 1
      // 27e: ishr
      // 27f: dup
      // 280: dup
      // 281: pop2
      // 282: faload
      // 283: fcmpl
      // 284: ifle 2f8
      // 287: aload 7
      // 289: iload 4
      // 28b: ifeq 301
      // 28e: goto 29b
      // 291: ldc2_w -4363779069680548657
      // 294: lload 2
      // 295: invokedynamic ã (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_AD3BE8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29a: athrow
      // 29b: aload 6
      // 29d: aload 0
      // 29e: bipush 3
      // 29f: bipush 4
      // 2a0: iand
      // 2a1: bipush 1
      // 2a2: dup
      // 2a3: pop2
      // 2a4: faload
      // 2a5: fload 5
      // 2a7: ldc2_w -4362321145079459161
      // 2aa: lload 2
      // 2ab: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;FFJJ)Lnet/minecraft/class_3965; bsm=org/rusherhack/client/impl/Module_AD3BE8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b0: ldc2_w -4375690853551433013
      // 2b3: lload 2
      // 2b4: pop2
      // 2b5: pop2
      // 2b6: invokevirtual net/minecraft/class_3965.method_17783 ()Lnet/minecraft/class_239$class_240;
      // 2b9: ldc2_w -4363539486798500126
      // 2bc: lload 2
      // 2bd: pop2
      // 2be: pop2
      // 2bf: getstatic net/minecraft/class_239$class_240.field_1333 Lnet/minecraft/class_239$class_240;
      // 2c2: if_acmpeq 2ee
      // 2c5: goto 2d2
      // 2c8: ldc2_w -4363779069680548657
      // 2cb: lload 2
      // 2cc: invokedynamic ã (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_AD3BE8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d1: athrow
      // 2d2: aload 0
      // 2d3: bipush 4
      // 2d4: bipush 5
      // 2d5: ixor
      // 2d6: dup
      // 2d7: dup
      // 2d8: pop2
      // 2d9: fload 5
      // 2db: fastore
      // 2dc: iload 4
      // 2de: ifne 2f8
      // 2e1: goto 2ee
      // 2e4: ldc2_w -4363779069680548657
      // 2e7: lload 2
      // 2e8: invokedynamic ã (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_AD3BE8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ed: athrow
      // 2ee: fload 5
      // 2f0: fconst_1
      // 2f1: fsub
      // 2f2: dup
      // 2f3: fstore 5
      // 2f5: goto 27b
      // 2f8: ldc2_w -4362201024164204092
      // 2fb: lload 2
      // 2fc: pop2
      // 2fd: pop2
      // 2fe: invokestatic org/rusherhack/client/api/RusherHackAPI.getRotationManager ()Lorg/rusherhack/client/api/system/IRotationManager;
      // 301: aload 0
      // 302: bipush 3
      // 303: bipush 3
      // 304: ixor
      // 305: bipush 1
      // 306: dup
      // 307: pop2
      // 308: faload
      // 309: aload 0
      // 30a: bipush 2
      // 30b: bipush 3
      // 30c: ixor
      // 30d: dup
      // 30e: dup
      // 30f: pop2
      // 310: faload
      // 311: ldc2_w -4363175541962072893
      // 314: lload 2
      // 315: pop2
      // 316: pop2
      // 317: invokeinterface org/rusherhack/client/api/system/IRotationManager.updateRotation (FF)V 3
      // 31c: return
      // 31d: goto 25b
      // 320: aload 7
      // 322: aload 6
      // 324: ldc2_w -4373018414949272136
      // 327: lload 2
      // 328: pop2
      // 329: pop2
      // 32a: checkcast net/minecraft/class_2338
      // 32d: invokeinterface org/rusherhack/client/api/system/IRotationManager.isLookingAt (Lnet/minecraft/class_2338;)Z 2
      // 332: iload 4
      // 334: ifeq 34a
      // 337: ifne 348
      // 33a: goto 347
      // 33d: ldc2_w -4363779069680548657
      // 340: lload 2
      // 341: invokedynamic ã (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_AD3BE8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 346: athrow
      // 347: return
      // 348: iload 8
      // 34a: sipush 21088
      // 34d: ldc2_w 1302575507189437247
      // 350: lload 2
      // 351: lxor
      // 352: invokedynamic y (IJ)I bsm=org/rusherhack/client/impl/Module_AD3BE8.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 357: bipush 1
      // 358: dup
      // 359: pop2
      // 35a: if_icmpge 373
      // 35d: ldc2_w -4373143609415951484
      // 360: lload 2
      // 361: pop2
      // 362: pop2
      // 363: getstatic net/minecraft/class_1268.field_5808 Lnet/minecraft/class_1268;
      // 366: goto 37c
      // 369: ldc2_w -4363779069680548657
      // 36c: lload 2
      // 36d: invokedynamic ã (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_AD3BE8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 372: athrow
      // 373: ldc2_w -4374996640430300266
      // 376: lload 2
      // 377: pop2
      // 378: pop2
      // 379: getstatic net/minecraft/class_1268.field_5810 Lnet/minecraft/class_1268;
      // 37c: astore 0
      // 37d: ldc2_w -4362568640426589422
      // 380: lload 2
      // 381: pop2
      // 382: pop2
      // 383: invokestatic org/rusherhack/client/api/utils/InventoryUtils.getSelectedHotbarSlot ()I
      // 386: istore 5
      // 388: iload 8
      // 38a: sipush 30175
      // 38d: ldc2_w 8817622133410411650
      // 390: lload 2
      // 391: lxor
      // 392: invokedynamic y (IJ)I bsm=org/rusherhack/client/impl/Module_AD3BE8.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 397: bipush 1
      // 398: dup
      // 399: pop2
      // 39a: iload 4
      // 39c: ifeq 3c0
      // 39f: if_icmpge 3ce
      // 3a2: goto 3af
      // 3a5: ldc2_w -4363779069680548657
      // 3a8: lload 2
      // 3a9: invokedynamic ã (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_AD3BE8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ae: athrow
      // 3af: iload 8
      // 3b1: iload 5
      // 3b3: goto 3c0
      // 3b6: ldc2_w -4363779069680548657
      // 3b9: lload 2
      // 3ba: invokedynamic ã (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_AD3BE8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3bf: athrow
      // 3c0: ldc2_w -4377018900852935431
      // 3c3: lload 2
      // 3c4: pop2
      // 3c5: pop2
      // 3c6: invokestatic org/rusherhack/client/api/utils/InventoryUtils.swapSlots (II)V
      // 3c9: iload 4
      // 3cb: ifne 411
      // 3ce: aload 0
      // 3cf: ldc2_w -4373143609415951484
      // 3d2: lload 2
      // 3d3: pop2
      // 3d4: pop2
      // 3d5: getstatic net/minecraft/class_1268.field_5808 Lnet/minecraft/class_1268;
      // 3d8: if_acmpne 411
      // 3db: goto 3e8
      // 3de: ldc2_w -4363779069680548657
      // 3e1: lload 2
      // 3e2: invokedynamic ã (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_AD3BE8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e7: athrow
      // 3e8: iload 8
      // 3ea: sipush 31747
      // 3ed: ldc2_w 3938564913530748253
      // 3f0: lload 2
      // 3f1: lxor
      // 3f2: invokedynamic y (IJ)I bsm=org/rusherhack/client/impl/Module_AD3BE8.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f7: bipush 1
      // 3f8: dup
      // 3f9: pop2
      // 3fa: isub
      // 3fb: ldc2_w -4375380510227395307
      // 3fe: lload 2
      // 3ff: pop2
      // 400: pop2
      // 401: invokestatic org/rusherhack/client/api/utils/InventoryUtils.setHotbarSlot (I)V
      // 404: goto 411
      // 407: ldc2_w -4363779069680548657
      // 40a: lload 2
      // 40b: invokedynamic ã (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_AD3BE8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 410: athrow
      // 411: ldc2_w -4361492609096913756
      // 414: lload 2
      // 415: pop2
      // 416: pop2
      // 417: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 41a: ldc2_w -4376135202642307374
      // 41d: lload 2
      // 41e: pop2
      // 41f: pop2
      // 420: getfield net/minecraft/class_310.field_1761 Lnet/minecraft/class_636;
      // 423: ldc2_w -4361492609096913756
      // 426: lload 2
      // 427: pop2
      // 428: pop2
      // 429: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 42c: ldc2_w -4362961691072752597
      // 42f: lload 2
      // 430: invokedynamic í (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_AD3BE8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 435: aload 0
      // 436: ldc2_w -4375871413559460112
      // 439: lload 2
      // 43a: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_1269; bsm=org/rusherhack/client/impl/Module_AD3BE8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43f: pop
      // 440: iload 8
      // 442: sipush 31747
      // 445: ldc2_w 3938564913530748253
      // 448: lload 2
      // 449: lxor
      // 44a: invokedynamic y (IJ)I bsm=org/rusherhack/client/impl/Module_AD3BE8.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44f: bipush 1
      // 450: dup
      // 451: pop2
      // 452: iload 4
      // 454: ifeq 478
      // 457: if_icmpge 485
      // 45a: goto 467
      // 45d: ldc2_w -4363779069680548657
      // 460: lload 2
      // 461: invokedynamic ã (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_AD3BE8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 466: athrow
      // 467: iload 8
      // 469: iload 5
      // 46b: goto 478
      // 46e: ldc2_w -4363779069680548657
      // 471: lload 2
      // 472: invokedynamic ã (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_AD3BE8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 477: athrow
      // 478: ldc2_w -4377018900852935431
      // 47b: lload 2
      // 47c: pop2
      // 47d: pop2
      // 47e: invokestatic org/rusherhack/client/api/utils/InventoryUtils.swapSlots (II)V
      // 481: aload 1
      // 482: goto 4ab
      // 485: aload 0
      // 486: ldc2_w -4373143609415951484
      // 489: lload 2
      // 48a: pop2
      // 48b: pop2
      // 48c: getstatic net/minecraft/class_1268.field_5808 Lnet/minecraft/class_1268;
      // 48f: if_acmpne 4aa
      // 492: iload 5
      // 494: ldc2_w -4375380510227395307
      // 497: lload 2
      // 498: pop2
      // 499: pop2
      // 49a: invokestatic org/rusherhack/client/api/utils/InventoryUtils.setHotbarSlot (I)V
      // 49d: goto 4aa
      // 4a0: ldc2_w -4363779069680548657
      // 4a3: lload 2
      // 4a4: invokedynamic ã (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_AD3BE8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a9: athrow
      // 4aa: aload 1
      // 4ab: bipush 0
      // 4ac: bipush 1
      // 4ad: dup
      // 4ae: pop2
      // 4af: ldc2_w -4374271845194474992
      // 4b2: lload 2
      // 4b3: invokedynamic ö (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/Module_AD3BE8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b8: return
   }

   private void ϫ(EventMove param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_AD3BE8.a J
      // 003: ldc2_w 14258000827377
      // 006: lxor
      // 007: lstore 2
      // 008: aload 0
      // 009: astore 5
      // 00b: ldc2_w 2971497370319552498
      // 00e: lload 2
      // 00f: pop2
      // 010: pop2
      // 011: invokestatic org/rusherhack/client/impl/Module_9EA2A6.ς ()I
      // 014: ldc2_w 2968500075124321982
      // 017: lload 2
      // 018: pop2
      // 019: pop2
      // 01a: invokestatic org/rusherhack/client/api/utils/PlayerUtils.getInput ()Lorg/rusherhack/client/api/utils/objects/PlayerInput;
      // 01d: astore 0
      // 01e: aload 1
      // 01f: dconst_0
      // 020: ldc2_w 2955293329882184825
      // 023: lload 2
      // 024: pop2
      // 025: pop2
      // 026: invokevirtual org/rusherhack/client/api/events/player/EventMove.setY (D)V
      // 029: istore 4
      // 02b: ldc2_w 2968615219095897838
      // 02e: lload 2
      // 02f: pop2
      // 030: pop2
      // 031: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 034: ldc2_w 2958019178168293080
      // 037: lload 2
      // 038: pop2
      // 039: pop2
      // 03a: invokevirtual net/minecraft/class_310.method_1569 ()Z
      // 03d: iload 4
      // 03f: ifeq 06f
      // 042: ifeq 113
      // 045: goto 055
      // 048: ldc2_w 2970898331488153221
      // 04b: lload 2
      // 04c: pop2
      // 04d: pop2
      // 04e: checkcast net/minecraft/class_151
      // 051: invokestatic org/rusherhack/client/impl/Module_AD3BE8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 054: athrow
      // 055: aload 0
      // 056: ldc2_w 2954926886068384288
      // 059: lload 2
      // 05a: pop2
      // 05b: pop2
      // 05c: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput.jumping ()Z
      // 05f: goto 06f
      // 062: ldc2_w 2970898331488153221
      // 065: lload 2
      // 066: pop2
      // 067: pop2
      // 068: checkcast net/minecraft/class_151
      // 06b: invokestatic org/rusherhack/client/impl/Module_AD3BE8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 06e: athrow
      // 06f: iload 4
      // 071: ifeq 0d0
      // 074: ifeq 0c6
      // 077: goto 087
      // 07a: ldc2_w 2970898331488153221
      // 07d: lload 2
      // 07e: pop2
      // 07f: pop2
      // 080: checkcast net/minecraft/class_151
      // 083: invokestatic org/rusherhack/client/impl/Module_AD3BE8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 086: athrow
      // 087: aload 1
      // 088: aload 5
      // 08a: ldc2_w 2970991001074498334
      // 08d: lload 2
      // 08e: pop2
      // 08f: pop2
      // 090: getfield org/rusherhack/client/impl/Module_AD3BE8.ґ Lorg/rusherhack/core/setting/NumberSetting;
      // 093: ldc2_w 2958085377098199036
      // 096: lload 2
      // 097: pop2
      // 098: pop2
      // 099: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 09c: checkcast java/lang/Float
      // 09f: ldc2_w 2956213202344661189
      // 0a2: lload 2
      // 0a3: pop2
      // 0a4: pop2
      // 0a5: invokevirtual java/lang/Float.floatValue ()F
      // 0a8: ldc_w 10.0
      // 0ab: fdiv
      // 0ac: f2d
      // 0ad: ldc2_w 2955293329882184825
      // 0b0: lload 2
      // 0b1: pop2
      // 0b2: pop2
      // 0b3: invokevirtual org/rusherhack/client/api/events/player/EventMove.setY (D)V
      // 0b6: goto 0c6
      // 0b9: ldc2_w 2970898331488153221
      // 0bc: lload 2
      // 0bd: pop2
      // 0be: pop2
      // 0bf: checkcast net/minecraft/class_151
      // 0c2: invokestatic org/rusherhack/client/impl/Module_AD3BE8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c5: athrow
      // 0c6: aload 0
      // 0c7: ldc2_w 2970379894102300018
      // 0ca: lload 2
      // 0cb: pop2
      // 0cc: pop2
      // 0cd: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput.sneaking ()Z
      // 0d0: ifeq 113
      // 0d3: aload 1
      // 0d4: aload 5
      // 0d6: ldc2_w 2970991001074498334
      // 0d9: lload 2
      // 0da: pop2
      // 0db: pop2
      // 0dc: getfield org/rusherhack/client/impl/Module_AD3BE8.ґ Lorg/rusherhack/core/setting/NumberSetting;
      // 0df: ldc2_w 2958085377098199036
      // 0e2: lload 2
      // 0e3: pop2
      // 0e4: pop2
      // 0e5: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0e8: checkcast java/lang/Float
      // 0eb: ldc2_w 2956213202344661189
      // 0ee: lload 2
      // 0ef: pop2
      // 0f0: pop2
      // 0f1: invokevirtual java/lang/Float.floatValue ()F
      // 0f4: fneg
      // 0f5: ldc_w 10.0
      // 0f8: fdiv
      // 0f9: f2d
      // 0fa: ldc2_w 2955293329882184825
      // 0fd: lload 2
      // 0fe: pop2
      // 0ff: pop2
      // 100: invokevirtual org/rusherhack/client/api/events/player/EventMove.setY (D)V
      // 103: goto 113
      // 106: ldc2_w 2970898331488153221
      // 109: lload 2
      // 10a: pop2
      // 10b: pop2
      // 10c: checkcast net/minecraft/class_151
      // 10f: invokestatic org/rusherhack/client/impl/Module_AD3BE8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 112: athrow
      // 113: return
   }

   @Override
   public void onDisable() {
      long var1 = a ^ 60809803005107L;
      int var10001 = 2 & 5;
      boolean var10003 = true;
      long var10002 = -4160425471297069288L;
      this.º = (boolean)var10001;
   }

   @Subscribe
   private void ԉ(C_8ADD44 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_AD3BE8.a J
      // 003: ldc2_w 22643103152350
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -9073634552275348259
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_9EA2A6.ς ()I
      // 011: istore 4
      // 013: aload 0
      // 014: astore 5
      // 016: aload 5
      // 018: iload 4
      // 01a: ifeq 05d
      // 01d: ldc2_w -9066053112560293026
      // 020: lload 2
      // 021: pop2
      // 022: pop2
      // 023: getfield org/rusherhack/client/impl/Module_AD3BE8.ք Z
      // 026: ifne 069
      // 029: goto 039
      // 02c: ldc2_w -9073108218943945302
      // 02f: lload 2
      // 030: pop2
      // 031: pop2
      // 032: checkcast net/minecraft/class_151
      // 035: invokestatic org/rusherhack/client/impl/Module_AD3BE8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 038: athrow
      // 039: aload 5
      // 03b: ldc2_w -9073246465347137916
      // 03e: lload 2
      // 03f: pop2
      // 040: pop2
      // 041: getfield org/rusherhack/client/impl/Module_AD3BE8.μ Lorg/rusherhack/core/setting/EnumSetting;
      // 044: ldc2_w -9069648672396245805
      // 047: lload 2
      // 048: pop2
      // 049: pop2
      // 04a: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 04d: goto 05d
      // 050: ldc2_w -9073108218943945302
      // 053: lload 2
      // 054: pop2
      // 055: pop2
      // 056: checkcast net/minecraft/class_151
      // 059: invokestatic org/rusherhack/client/impl/Module_AD3BE8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 05c: athrow
      // 05d: ldc2_w -9067851994672301556
      // 060: lload 2
      // 061: pop2
      // 062: pop2
      // 063: getstatic org/rusherhack/client/impl/Enum_F1B90A.SAND Lorg/rusherhack/client/impl/Enum_F1B90A;
      // 066: if_acmpeq 077
      // 069: return
      // 06a: ldc2_w -9073108218943945302
      // 06d: lload 2
      // 06e: pop2
      // 06f: pop2
      // 070: checkcast net/minecraft/class_151
      // 073: invokestatic org/rusherhack/client/impl/Module_AD3BE8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 076: athrow
      // 077: ldc2_w -9070887643158794815
      // 07a: lload 2
      // 07b: pop2
      // 07c: pop2
      // 07d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 080: iload 4
      // 082: ifeq 0de
      // 085: ldc2_w -9072849589811554994
      // 088: lload 2
      // 089: pop2
      // 08a: pop2
      // 08b: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 08e: ldc2_w -9066357265508641082
      // 091: lload 2
      // 092: pop2
      // 093: pop2
      // 094: invokevirtual net/minecraft/class_1297.method_49694 ()Lnet/minecraft/class_1297;
      // 097: ifnull 0d5
      // 09a: goto 0aa
      // 09d: ldc2_w -9073108218943945302
      // 0a0: lload 2
      // 0a1: pop2
      // 0a2: pop2
      // 0a3: checkcast net/minecraft/class_151
      // 0a6: invokestatic org/rusherhack/client/impl/Module_AD3BE8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0a9: athrow
      // 0aa: ldc2_w -9070887643158794815
      // 0ad: lload 2
      // 0ae: pop2
      // 0af: pop2
      // 0b0: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0b3: ldc2_w -9072849589811554994
      // 0b6: lload 2
      // 0b7: pop2
      // 0b8: pop2
      // 0b9: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0bc: ldc2_w -9066357265508641082
      // 0bf: lload 2
      // 0c0: pop2
      // 0c1: pop2
      // 0c2: invokevirtual net/minecraft/class_1297.method_49694 ()Lnet/minecraft/class_1297;
      // 0c5: goto 0e7
      // 0c8: ldc2_w -9073108218943945302
      // 0cb: lload 2
      // 0cc: pop2
      // 0cd: pop2
      // 0ce: checkcast net/minecraft/class_151
      // 0d1: invokestatic org/rusherhack/client/impl/Module_AD3BE8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d4: athrow
      // 0d5: ldc2_w -9070887643158794815
      // 0d8: lload 2
      // 0d9: pop2
      // 0da: pop2
      // 0db: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0de: ldc2_w -9072849589811554994
      // 0e1: lload 2
      // 0e2: pop2
      // 0e3: pop2
      // 0e4: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0e7: astore 0
      // 0e8: iload 4
      // 0ea: ifeq 14b
      // 0ed: aload 5
      // 0ef: aload 0
      // 0f0: dup
      // 0f1: ldc2_w -9074491537293404385
      // 0f4: lload 2
      // 0f5: pop2
      // 0f6: pop2
      // 0f7: invokevirtual net/minecraft/class_1297.method_5829 ()Lnet/minecraft/class_238;
      // 0fa: ldc2_w -9067947082719100170
      // 0fd: lload 2
      // 0fe: pop2
      // 0ff: pop2
      // 100: checkcast net/minecraft/class_238
      // 103: checkcast net/minecraft/class_1297
      // 106: invokevirtual org/rusherhack/client/impl/Module_AD3BE8.ɸ (Lnet/minecraft/class_1297;Lnet/minecraft/class_238;)Ljava/util/SortedSet;
      // 109: ldc2_w -9074292336799457944
      // 10c: lload 2
      // 10d: pop2
      // 10e: pop2
      // 10f: invokeinterface java/util/Set.isEmpty ()Z 1
      // 114: ifeq 135
      // 117: goto 127
      // 11a: ldc2_w -9073108218943945302
      // 11d: lload 2
      // 11e: pop2
      // 11f: pop2
      // 120: checkcast net/minecraft/class_151
      // 123: invokestatic org/rusherhack/client/impl/Module_AD3BE8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 126: athrow
      // 127: return
      // 128: ldc2_w -9073108218943945302
      // 12b: lload 2
      // 12c: pop2
      // 12d: pop2
      // 12e: checkcast net/minecraft/class_151
      // 131: invokestatic org/rusherhack/client/impl/Module_AD3BE8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 134: athrow
      // 135: aload 1
      // 136: ldc2_w -9070217844585066907
      // 139: lload 2
      // 13a: pop2
      // 13b: pop2
      // 13c: invokestatic net/minecraft/class_259.method_1073 ()Lnet/minecraft/class_265;
      // 13f: ldc2_w -9070874856950475379
      // 142: lload 2
      // 143: pop2
      // 144: pop2
      // 145: checkcast net/minecraft/class_265
      // 148: invokevirtual org/rusherhack/client/impl/events/game/C_8ADD44.à (Lnet/minecraft/class_265;)V
      // 14b: return
   }

   @Subscribe
   private void ɧ(C_8FBDD2 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_AD3BE8.a J
      // 03: ldc2_w 57824778705021
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -2125122967513074153
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_9EA2A6.Ō ()I
      // 11: istore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 0
      // 18: iload 4
      // 1a: ifne 51
      // 1d: ldc2_w -2123068298507074380
      // 20: lload 2
      // 21: pop2
      // 22: pop2
      // 23: invokevirtual org/rusherhack/client/impl/events/game/C_8FBDD2.ҽ ()Lorg/rusherhack/client/impl/events/game/Enum_8A3BC9;
      // 26: ldc2_w -2123561983432046689
      // 29: lload 2
      // 2a: pop2
      // 2b: pop2
      // 2c: getstatic org/rusherhack/client/impl/events/game/Enum_8A3BC9.BLOCK Lorg/rusherhack/client/impl/events/game/Enum_8A3BC9;
      // 2f: if_acmpeq 50
      // 32: goto 42
      // 35: ldc2_w -2110226515796876023
      // 38: lload 2
      // 39: pop2
      // 3a: pop2
      // 3b: checkcast net/minecraft/class_151
      // 3e: invokestatic org/rusherhack/client/impl/Module_AD3BE8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 41: athrow
      // 42: return
      // 43: ldc2_w -2110226515796876023
      // 46: lload 2
      // 47: pop2
      // 48: pop2
      // 49: checkcast net/minecraft/class_151
      // 4c: invokestatic org/rusherhack/client/impl/Module_AD3BE8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4f: athrow
      // 50: aload 0
      // 51: bipush 3
      // 52: bipush 1
      // 53: ishr
      // 54: dup
      // 55: dup
      // 56: pop2
      // 57: ldc2_w -2122278611566863618
      // 5a: lload 2
      // 5b: pop2
      // 5c: pop2
      // 5d: invokevirtual org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // 60: return
   }

   @Override
   public String getMetadata() {
      long var1 = a ^ 18633572883073L;
      long var10001 = 2326775524536020187L;
      var10001 = 2326546414524886111L;
      return this.μ.getDisplayValue();
   }

   @Subscribe
   private void Ȫ(EventUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_AD3BE8.a J
      // 003: ldc2_w 42649099147782
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -6847413485671238548
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_9EA2A6.Ō ()I
      // 011: istore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 1
      // 018: ldc2_w -6859712052805276580
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/client/impl/Module_AD3BE8.μ Lorg/rusherhack/core/setting/EnumSetting;
      // 021: ldc2_w -6847141832782797301
      // 024: lload 2
      // 025: pop2
      // 026: pop2
      // 027: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 02a: ldc2_w -6862006498963503559
      // 02d: lload 2
      // 02e: pop2
      // 02f: pop2
      // 030: getstatic org/rusherhack/client/impl/Enum_F1B90A.PEARL Lorg/rusherhack/client/impl/Enum_F1B90A;
      // 033: if_acmpne 044
      // 036: return
      // 037: ldc2_w -6859568858591500430
      // 03a: lload 2
      // 03b: pop2
      // 03c: pop2
      // 03d: checkcast net/minecraft/class_151
      // 040: invokestatic org/rusherhack/client/impl/Module_AD3BE8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 043: athrow
      // 044: ldc2_w -6861926803838922983
      // 047: lload 2
      // 048: pop2
      // 049: pop2
      // 04a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 04d: ldc2_w -6859280147577374826
      // 050: lload 2
      // 051: pop2
      // 052: pop2
      // 053: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 056: iload 4
      // 058: ifne 2ce
      // 05b: ldc2_w -6859465356095142832
      // 05e: lload 2
      // 05f: pop2
      // 060: pop2
      // 061: getfield net/minecraft/class_1297.field_5976 Z
      // 064: ifeq 2bb
      // 067: goto 077
      // 06a: ldc2_w -6859568858591500430
      // 06d: lload 2
      // 06e: pop2
      // 06f: pop2
      // 070: checkcast net/minecraft/class_151
      // 073: invokestatic org/rusherhack/client/impl/Module_AD3BE8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 076: athrow
      // 077: ldc2_w -6861926803838922983
      // 07a: lload 2
      // 07b: pop2
      // 07c: pop2
      // 07d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 080: ldc2_w -6861276968182466201
      // 083: lload 2
      // 084: pop2
      // 085: pop2
      // 086: getfield net/minecraft/class_310.field_1690 Lnet/minecraft/class_315;
      // 089: ldc2_w -6847632798585118409
      // 08c: lload 2
      // 08d: pop2
      // 08e: pop2
      // 08f: getfield net/minecraft/class_315.field_1867 Lnet/minecraft/class_304;
      // 092: iload 4
      // 094: ifne 2ce
      // 097: goto 0a7
      // 09a: ldc2_w -6859568858591500430
      // 09d: lload 2
      // 09e: pop2
      // 09f: pop2
      // 0a0: checkcast net/minecraft/class_151
      // 0a3: invokestatic org/rusherhack/client/impl/Module_AD3BE8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0a6: athrow
      // 0a7: ldc2_w -6848590727454586730
      // 0aa: lload 2
      // 0ab: pop2
      // 0ac: pop2
      // 0ad: invokevirtual net/minecraft/class_304.method_1434 ()Z
      // 0b0: ifeq 2bb
      // 0b3: goto 0c3
      // 0b6: ldc2_w -6859568858591500430
      // 0b9: lload 2
      // 0ba: pop2
      // 0bb: pop2
      // 0bc: checkcast net/minecraft/class_151
      // 0bf: invokestatic org/rusherhack/client/impl/Module_AD3BE8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c2: athrow
      // 0c3: ldc2_w -6861926803838922983
      // 0c6: lload 2
      // 0c7: pop2
      // 0c8: pop2
      // 0c9: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0cc: ldc2_w -6859280147577374826
      // 0cf: lload 2
      // 0d0: pop2
      // 0d1: pop2
      // 0d2: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0d5: ldc2_w -6861464473872119881
      // 0d8: lload 2
      // 0d9: pop2
      // 0da: pop2
      // 0db: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 0de: new net/minecraft/class_2828$class_2829
      // 0e1: dup
      // 0e2: ldc2_w -6861926803838922983
      // 0e5: lload 2
      // 0e6: pop2
      // 0e7: pop2
      // 0e8: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0eb: ldc2_w -6859280147577374826
      // 0ee: lload 2
      // 0ef: pop2
      // 0f0: pop2
      // 0f1: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0f4: ldc2_w -6859126259935299175
      // 0f7: lload 2
      // 0f8: pop2
      // 0f9: pop2
      // 0fa: invokevirtual net/minecraft/class_1297.method_23317 ()D
      // 0fd: ldc2_w -6861926803838922983
      // 100: lload 2
      // 101: pop2
      // 102: pop2
      // 103: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 106: ldc2_w -6859280147577374826
      // 109: lload 2
      // 10a: pop2
      // 10b: pop2
      // 10c: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 10f: ldc2_w -6861417618257539173
      // 112: lload 2
      // 113: pop2
      // 114: pop2
      // 115: invokevirtual net/minecraft/class_1297.method_23318 ()D
      // 118: ldc2_w 0.05
      // 11b: dsub
      // 11c: ldc2_w -6861926803838922983
      // 11f: lload 2
      // 120: pop2
      // 121: pop2
      // 122: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 125: ldc2_w -6859280147577374826
      // 128: lload 2
      // 129: pop2
      // 12a: pop2
      // 12b: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 12e: ldc2_w -6848450674473294139
      // 131: lload 2
      // 132: pop2
      // 133: pop2
      // 134: invokevirtual net/minecraft/class_1297.method_23321 ()D
      // 137: bipush 5
      // 138: bipush 2
      // 139: ishr
      // 13a: dup
      // 13b: dup
      // 13c: pop2
      // 13d: ldc2_w -6861926803838922983
      // 140: lload 2
      // 141: pop2
      // 142: pop2
      // 143: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 146: ldc2_w -6859280147577374826
      // 149: lload 2
      // 14a: pop2
      // 14b: pop2
      // 14c: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 14f: ldc2_w -6859465356095142832
      // 152: lload 2
      // 153: pop2
      // 154: pop2
      // 155: getfield net/minecraft/class_1297.field_5976 Z
      // 158: invokespecial net/minecraft/class_2828$class_2829.<init> (DDDZZ)V
      // 15b: ldc2_w -6848182261905853430
      // 15e: lload 2
      // 15f: pop2
      // 160: pop2
      // 161: checkcast net/minecraft/class_2596
      // 164: invokevirtual net/minecraft/class_8673.method_52787 (Lnet/minecraft/class_2596;)V
      // 167: ldc2_w -6861926803838922983
      // 16a: lload 2
      // 16b: pop2
      // 16c: pop2
      // 16d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 170: ldc2_w -6859280147577374826
      // 173: lload 2
      // 174: pop2
      // 175: pop2
      // 176: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 179: ldc2_w -6861464473872119881
      // 17c: lload 2
      // 17d: pop2
      // 17e: pop2
      // 17f: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 182: new net/minecraft/class_2828$class_2829
      // 185: dup
      // 186: ldc2_w -6861926803838922983
      // 189: lload 2
      // 18a: pop2
      // 18b: pop2
      // 18c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 18f: ldc2_w -6859280147577374826
      // 192: lload 2
      // 193: pop2
      // 194: pop2
      // 195: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 198: ldc2_w -6859126259935299175
      // 19b: lload 2
      // 19c: pop2
      // 19d: pop2
      // 19e: invokevirtual net/minecraft/class_1297.method_23317 ()D
      // 1a1: ldc2_w -6861926803838922983
      // 1a4: lload 2
      // 1a5: pop2
      // 1a6: pop2
      // 1a7: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1aa: ldc2_w -6859280147577374826
      // 1ad: lload 2
      // 1ae: pop2
      // 1af: pop2
      // 1b0: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 1b3: ldc2_w -6861417618257539173
      // 1b6: lload 2
      // 1b7: pop2
      // 1b8: pop2
      // 1b9: invokevirtual net/minecraft/class_1297.method_23318 ()D
      // 1bc: ldc2_w -6861926803838922983
      // 1bf: lload 2
      // 1c0: pop2
      // 1c1: pop2
      // 1c2: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1c5: ldc2_w -6859280147577374826
      // 1c8: lload 2
      // 1c9: pop2
      // 1ca: pop2
      // 1cb: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 1ce: ldc2_w -6848450674473294139
      // 1d1: lload 2
      // 1d2: pop2
      // 1d3: pop2
      // 1d4: invokevirtual net/minecraft/class_1297.method_23321 ()D
      // 1d7: bipush 2
      // 1d8: bipush 3
      // 1d9: ixor
      // 1da: dup
      // 1db: dup
      // 1dc: pop2
      // 1dd: ldc2_w -6861926803838922983
      // 1e0: lload 2
      // 1e1: pop2
      // 1e2: pop2
      // 1e3: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1e6: ldc2_w -6859280147577374826
      // 1e9: lload 2
      // 1ea: pop2
      // 1eb: pop2
      // 1ec: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 1ef: ldc2_w -6859465356095142832
      // 1f2: lload 2
      // 1f3: pop2
      // 1f4: pop2
      // 1f5: getfield net/minecraft/class_1297.field_5976 Z
      // 1f8: invokespecial net/minecraft/class_2828$class_2829.<init> (DDDZZ)V
      // 1fb: ldc2_w -6848182261905853430
      // 1fe: lload 2
      // 1ff: pop2
      // 200: pop2
      // 201: checkcast net/minecraft/class_2596
      // 204: invokevirtual net/minecraft/class_8673.method_52787 (Lnet/minecraft/class_2596;)V
      // 207: ldc2_w -6861926803838922983
      // 20a: lload 2
      // 20b: pop2
      // 20c: pop2
      // 20d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 210: ldc2_w -6859280147577374826
      // 213: lload 2
      // 214: pop2
      // 215: pop2
      // 216: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 219: ldc2_w -6861464473872119881
      // 21c: lload 2
      // 21d: pop2
      // 21e: pop2
      // 21f: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 222: new net/minecraft/class_2828$class_2829
      // 225: dup
      // 226: ldc2_w -6861926803838922983
      // 229: lload 2
      // 22a: pop2
      // 22b: pop2
      // 22c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 22f: ldc2_w -6859280147577374826
      // 232: lload 2
      // 233: pop2
      // 234: pop2
      // 235: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 238: ldc2_w -6859126259935299175
      // 23b: lload 2
      // 23c: pop2
      // 23d: pop2
      // 23e: invokevirtual net/minecraft/class_1297.method_23317 ()D
      // 241: ldc2_w -6861926803838922983
      // 244: lload 2
      // 245: pop2
      // 246: pop2
      // 247: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 24a: ldc2_w -6859280147577374826
      // 24d: lload 2
      // 24e: pop2
      // 24f: pop2
      // 250: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 253: ldc2_w -6861417618257539173
      // 256: lload 2
      // 257: pop2
      // 258: pop2
      // 259: invokevirtual net/minecraft/class_1297.method_23318 ()D
      // 25c: ldc2_w 0.05
      // 25f: dsub
      // 260: ldc2_w -6861926803838922983
      // 263: lload 2
      // 264: pop2
      // 265: pop2
      // 266: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 269: ldc2_w -6859280147577374826
      // 26c: lload 2
      // 26d: pop2
      // 26e: pop2
      // 26f: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 272: ldc2_w -6848450674473294139
      // 275: lload 2
      // 276: pop2
      // 277: pop2
      // 278: invokevirtual net/minecraft/class_1297.method_23321 ()D
      // 27b: bipush 3
      // 27c: bipush 1
      // 27d: ishr
      // 27e: dup
      // 27f: dup
      // 280: pop2
      // 281: ldc2_w -6861926803838922983
      // 284: lload 2
      // 285: pop2
      // 286: pop2
      // 287: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 28a: ldc2_w -6859280147577374826
      // 28d: lload 2
      // 28e: pop2
      // 28f: pop2
      // 290: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 293: ldc2_w -6859465356095142832
      // 296: lload 2
      // 297: pop2
      // 298: pop2
      // 299: getfield net/minecraft/class_1297.field_5976 Z
      // 29c: invokespecial net/minecraft/class_2828$class_2829.<init> (DDDZZ)V
      // 29f: ldc2_w -6848182261905853430
      // 2a2: lload 2
      // 2a3: pop2
      // 2a4: pop2
      // 2a5: checkcast net/minecraft/class_2596
      // 2a8: invokevirtual net/minecraft/class_8673.method_52787 (Lnet/minecraft/class_2596;)V
      // 2ab: goto 2bb
      // 2ae: ldc2_w -6859568858591500430
      // 2b1: lload 2
      // 2b2: pop2
      // 2b3: pop2
      // 2b4: checkcast net/minecraft/class_151
      // 2b7: invokestatic org/rusherhack/client/impl/Module_AD3BE8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2ba: athrow
      // 2bb: aload 1
      // 2bc: ldc2_w -6859712052805276580
      // 2bf: lload 2
      // 2c0: pop2
      // 2c1: pop2
      // 2c2: getfield org/rusherhack/client/impl/Module_AD3BE8.μ Lorg/rusherhack/core/setting/EnumSetting;
      // 2c5: ldc2_w -6847141832782797301
      // 2c8: lload 2
      // 2c9: pop2
      // 2ca: pop2
      // 2cb: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2ce: ldc2_w -6860871916933673570
      // 2d1: lload 2
      // 2d2: pop2
      // 2d3: pop2
      // 2d4: getstatic org/rusherhack/client/impl/Enum_F1B90A.DOOR Lorg/rusherhack/client/impl/Enum_F1B90A;
      // 2d7: if_acmpne 5b6
      // 2da: ldc2_w -6861926803838922983
      // 2dd: lload 2
      // 2de: pop2
      // 2df: pop2
      // 2e0: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2e3: ldc2_w -6859280147577374826
      // 2e6: lload 2
      // 2e7: pop2
      // 2e8: pop2
      // 2e9: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 2ec: ldc2_w -6846713531835261217
      // 2ef: lload 2
      // 2f0: pop2
      // 2f1: pop2
      // 2f2: invokevirtual net/minecraft/class_1297.method_5735 ()Lnet/minecraft/class_2350;
      // 2f5: ldc2_w -6848664161295186618
      // 2f8: lload 2
      // 2f9: pop2
      // 2fa: pop2
      // 2fb: invokevirtual net/minecraft/class_2350.method_10148 ()I
      // 2fe: i2d
      // 2ff: ldc2_w 0.1
      // 302: dmul
      // 303: dstore 5
      // 305: ldc2_w -6861926803838922983
      // 308: lload 2
      // 309: pop2
      // 30a: pop2
      // 30b: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 30e: ldc2_w -6859280147577374826
      // 311: lload 2
      // 312: pop2
      // 313: pop2
      // 314: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 317: ldc2_w -6846713531835261217
      // 31a: lload 2
      // 31b: pop2
      // 31c: pop2
      // 31d: invokevirtual net/minecraft/class_1297.method_5735 ()Lnet/minecraft/class_2350;
      // 320: ldc2_w -6847504006747256191
      // 323: lload 2
      // 324: pop2
      // 325: pop2
      // 326: invokevirtual net/minecraft/class_2350.method_10165 ()I
      // 329: i2d
      // 32a: ldc2_w 0.1
      // 32d: dmul
      // 32e: dstore 7
      // 330: ldc2_w -6861926803838922983
      // 333: lload 2
      // 334: pop2
      // 335: pop2
      // 336: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 339: ldc2_w -6859280147577374826
      // 33c: lload 2
      // 33d: pop2
      // 33e: pop2
      // 33f: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 342: ldc2_w -6859465356095142832
      // 345: lload 2
      // 346: pop2
      // 347: pop2
      // 348: getfield net/minecraft/class_1297.field_5976 Z
      // 34b: iload 4
      // 34d: ifne 39e
      // 350: ifeq 5b6
      // 353: goto 363
      // 356: ldc2_w -6859568858591500430
      // 359: lload 2
      // 35a: pop2
      // 35b: pop2
      // 35c: checkcast net/minecraft/class_151
      // 35f: invokestatic org/rusherhack/client/impl/Module_AD3BE8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 362: athrow
      // 363: aload 1
      // 364: ldc2_w -6846595622193911127
      // 367: lload 2
      // 368: pop2
      // 369: pop2
      // 36a: getfield org/rusherhack/client/impl/Module_AD3BE8.Ӫ Lorg/rusherhack/core/utils/Timer;
      // 36d: iload 4
      // 36f: ifne 5ad
      // 372: goto 382
      // 375: ldc2_w -6859568858591500430
      // 378: lload 2
      // 379: pop2
      // 37a: pop2
      // 37b: checkcast net/minecraft/class_151
      // 37e: invokestatic org/rusherhack/client/impl/Module_AD3BE8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 381: athrow
      // 382: ldc2_w 200.0
      // 385: ldc2_w -6847336445608205642
      // 388: lload 2
      // 389: pop2
      // 38a: pop2
      // 38b: invokevirtual org/rusherhack/core/utils/Timer.passed (D)Z
      // 38e: goto 39e
      // 391: ldc2_w -6859568858591500430
      // 394: lload 2
      // 395: pop2
      // 396: pop2
      // 397: checkcast net/minecraft/class_151
      // 39a: invokestatic org/rusherhack/client/impl/Module_AD3BE8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 39d: athrow
      // 39e: ifeq 5b6
      // 3a1: ldc2_w -6861926803838922983
      // 3a4: lload 2
      // 3a5: pop2
      // 3a6: pop2
      // 3a7: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 3aa: ldc2_w -6859280147577374826
      // 3ad: lload 2
      // 3ae: pop2
      // 3af: pop2
      // 3b0: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 3b3: ldc2_w -6861464473872119881
      // 3b6: lload 2
      // 3b7: pop2
      // 3b8: pop2
      // 3b9: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 3bc: new net/minecraft/class_2828$class_2829
      // 3bf: dup
      // 3c0: ldc2_w -6861926803838922983
      // 3c3: lload 2
      // 3c4: pop2
      // 3c5: pop2
      // 3c6: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 3c9: ldc2_w -6859280147577374826
      // 3cc: lload 2
      // 3cd: pop2
      // 3ce: pop2
      // 3cf: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 3d2: ldc2_w -6859126259935299175
      // 3d5: lload 2
      // 3d6: pop2
      // 3d7: pop2
      // 3d8: invokevirtual net/minecraft/class_1297.method_23317 ()D
      // 3db: ldc2_w -6861926803838922983
      // 3de: lload 2
      // 3df: pop2
      // 3e0: pop2
      // 3e1: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 3e4: ldc2_w -6859280147577374826
      // 3e7: lload 2
      // 3e8: pop2
      // 3e9: pop2
      // 3ea: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 3ed: ldc2_w -6861417618257539173
      // 3f0: lload 2
      // 3f1: pop2
      // 3f2: pop2
      // 3f3: invokevirtual net/minecraft/class_1297.method_23318 ()D
      // 3f6: ldc2_w 0.05
      // 3f9: dadd
      // 3fa: ldc2_w -6861926803838922983
      // 3fd: lload 2
      // 3fe: pop2
      // 3ff: pop2
      // 400: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 403: ldc2_w -6859280147577374826
      // 406: lload 2
      // 407: pop2
      // 408: pop2
      // 409: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 40c: ldc2_w -6848450674473294139
      // 40f: lload 2
      // 410: pop2
      // 411: pop2
      // 412: invokevirtual net/minecraft/class_1297.method_23321 ()D
      // 415: bipush 4
      // 416: bipush 5
      // 417: ixor
      // 418: dup
      // 419: dup
      // 41a: pop2
      // 41b: ldc2_w -6861926803838922983
      // 41e: lload 2
      // 41f: pop2
      // 420: pop2
      // 421: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 424: ldc2_w -6859280147577374826
      // 427: lload 2
      // 428: pop2
      // 429: pop2
      // 42a: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 42d: ldc2_w -6859465356095142832
      // 430: lload 2
      // 431: pop2
      // 432: pop2
      // 433: getfield net/minecraft/class_1297.field_5976 Z
      // 436: invokespecial net/minecraft/class_2828$class_2829.<init> (DDDZZ)V
      // 439: ldc2_w -6848182261905853430
      // 43c: lload 2
      // 43d: pop2
      // 43e: pop2
      // 43f: checkcast net/minecraft/class_2596
      // 442: invokevirtual net/minecraft/class_8673.method_52787 (Lnet/minecraft/class_2596;)V
      // 445: ldc2_w -6861926803838922983
      // 448: lload 2
      // 449: pop2
      // 44a: pop2
      // 44b: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 44e: ldc2_w -6859280147577374826
      // 451: lload 2
      // 452: pop2
      // 453: pop2
      // 454: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 457: ldc2_w -6861464473872119881
      // 45a: lload 2
      // 45b: pop2
      // 45c: pop2
      // 45d: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 460: new net/minecraft/class_2828$class_2829
      // 463: dup
      // 464: ldc2_w -6861926803838922983
      // 467: lload 2
      // 468: pop2
      // 469: pop2
      // 46a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 46d: ldc2_w -6859280147577374826
      // 470: lload 2
      // 471: pop2
      // 472: pop2
      // 473: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 476: ldc2_w -6859126259935299175
      // 479: lload 2
      // 47a: pop2
      // 47b: pop2
      // 47c: invokevirtual net/minecraft/class_1297.method_23317 ()D
      // 47f: dload 5
      // 481: ldc2_w 4.0
      // 484: dmul
      // 485: dadd
      // 486: ldc2_w -6861926803838922983
      // 489: lload 2
      // 48a: pop2
      // 48b: pop2
      // 48c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 48f: ldc2_w -6859280147577374826
      // 492: lload 2
      // 493: pop2
      // 494: pop2
      // 495: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 498: ldc2_w -6861417618257539173
      // 49b: lload 2
      // 49c: pop2
      // 49d: pop2
      // 49e: invokevirtual net/minecraft/class_1297.method_23318 ()D
      // 4a1: ldc2_w -6861926803838922983
      // 4a4: lload 2
      // 4a5: pop2
      // 4a6: pop2
      // 4a7: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 4aa: ldc2_w -6859280147577374826
      // 4ad: lload 2
      // 4ae: pop2
      // 4af: pop2
      // 4b0: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 4b3: ldc2_w -6848450674473294139
      // 4b6: lload 2
      // 4b7: pop2
      // 4b8: pop2
      // 4b9: invokevirtual net/minecraft/class_1297.method_23321 ()D
      // 4bc: dload 7
      // 4be: ldc2_w 4.0
      // 4c1: dmul
      // 4c2: dadd
      // 4c3: bipush 2
      // 4c4: bipush 3
      // 4c5: ixor
      // 4c6: dup
      // 4c7: dup
      // 4c8: pop2
      // 4c9: ldc2_w -6861926803838922983
      // 4cc: lload 2
      // 4cd: pop2
      // 4ce: pop2
      // 4cf: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 4d2: ldc2_w -6859280147577374826
      // 4d5: lload 2
      // 4d6: pop2
      // 4d7: pop2
      // 4d8: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 4db: ldc2_w -6859465356095142832
      // 4de: lload 2
      // 4df: pop2
      // 4e0: pop2
      // 4e1: getfield net/minecraft/class_1297.field_5976 Z
      // 4e4: invokespecial net/minecraft/class_2828$class_2829.<init> (DDDZZ)V
      // 4e7: ldc2_w -6848182261905853430
      // 4ea: lload 2
      // 4eb: pop2
      // 4ec: pop2
      // 4ed: checkcast net/minecraft/class_2596
      // 4f0: invokevirtual net/minecraft/class_8673.method_52787 (Lnet/minecraft/class_2596;)V
      // 4f3: ldc2_w -6861926803838922983
      // 4f6: lload 2
      // 4f7: pop2
      // 4f8: pop2
      // 4f9: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 4fc: ldc2_w -6859280147577374826
      // 4ff: lload 2
      // 500: pop2
      // 501: pop2
      // 502: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 505: ldc2_w -6861464473872119881
      // 508: lload 2
      // 509: pop2
      // 50a: pop2
      // 50b: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 50e: new net/minecraft/class_2828$class_2829
      // 511: dup
      // 512: ldc2_w -6861926803838922983
      // 515: lload 2
      // 516: pop2
      // 517: pop2
      // 518: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 51b: ldc2_w -6859280147577374826
      // 51e: lload 2
      // 51f: pop2
      // 520: pop2
      // 521: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 524: ldc2_w -6859126259935299175
      // 527: lload 2
      // 528: pop2
      // 529: pop2
      // 52a: invokevirtual net/minecraft/class_1297.method_23317 ()D
      // 52d: ldc2_w -6861926803838922983
      // 530: lload 2
      // 531: pop2
      // 532: pop2
      // 533: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 536: ldc2_w -6859280147577374826
      // 539: lload 2
      // 53a: pop2
      // 53b: pop2
      // 53c: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 53f: ldc2_w -6861417618257539173
      // 542: lload 2
      // 543: pop2
      // 544: pop2
      // 545: invokevirtual net/minecraft/class_1297.method_23318 ()D
      // 548: ldc2_w -6861926803838922983
      // 54b: lload 2
      // 54c: pop2
      // 54d: pop2
      // 54e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 551: ldc2_w -6859280147577374826
      // 554: lload 2
      // 555: pop2
      // 556: pop2
      // 557: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 55a: ldc2_w -6848450674473294139
      // 55d: lload 2
      // 55e: pop2
      // 55f: pop2
      // 560: invokevirtual net/minecraft/class_1297.method_23321 ()D
      // 563: bipush 4
      // 564: bipush 5
      // 565: ixor
      // 566: dup
      // 567: dup
      // 568: pop2
      // 569: ldc2_w -6861926803838922983
      // 56c: lload 2
      // 56d: pop2
      // 56e: pop2
      // 56f: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 572: ldc2_w -6859280147577374826
      // 575: lload 2
      // 576: pop2
      // 577: pop2
      // 578: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 57b: ldc2_w -6859465356095142832
      // 57e: lload 2
      // 57f: pop2
      // 580: pop2
      // 581: getfield net/minecraft/class_1297.field_5976 Z
      // 584: invokespecial net/minecraft/class_2828$class_2829.<init> (DDDZZ)V
      // 587: ldc2_w -6848182261905853430
      // 58a: lload 2
      // 58b: pop2
      // 58c: pop2
      // 58d: checkcast net/minecraft/class_2596
      // 590: invokevirtual net/minecraft/class_8673.method_52787 (Lnet/minecraft/class_2596;)V
      // 593: aload 1
      // 594: ldc2_w -6846595622193911127
      // 597: lload 2
      // 598: pop2
      // 599: pop2
      // 59a: getfield org/rusherhack/client/impl/Module_AD3BE8.Ӫ Lorg/rusherhack/core/utils/Timer;
      // 59d: goto 5ad
      // 5a0: ldc2_w -6859568858591500430
      // 5a3: lload 2
      // 5a4: pop2
      // 5a5: pop2
      // 5a6: checkcast net/minecraft/class_151
      // 5a9: invokestatic org/rusherhack/client/impl/Module_AD3BE8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5ac: athrow
      // 5ad: ldc2_w -6860654409704758008
      // 5b0: lload 2
      // 5b1: pop2
      // 5b2: pop2
      // 5b3: invokevirtual org/rusherhack/core/utils/Timer.reset ()V
      // 5b6: return
   }

   private SortedSet<class_2338> ɸ(class_1297 param1, class_238 param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_AD3BE8.a J
      // 03: ldc2_w 93493001520613
      // 06: lxor
      // 07: lstore 3
      // 08: aload 0
      // 09: aload 1
      // 0a: astore 0
      // 0b: astore 1
      // 0c: new java/util/TreeSet
      // 0f: dup
      // 10: aload 0
      // 11: invokedynamic applyAsDouble (Lnet/minecraft/class_1297;)Ljava/util/function/ToDoubleFunction; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)D, org/rusherhack/client/impl/Module_AD3BE8.lambda$getCollidingPositions$3 (Lnet/minecraft/class_1297;Lnet/minecraft/class_2338;)D, (Lnet/minecraft/class_2338;)D ]
      // 16: ldc2_w 4546707763284406230
      // 19: lload 3
      // 1a: pop2
      // 1b: pop2
      // 1c: checkcast java/util/function/ToDoubleFunction
      // 1f: invokestatic java/util/Comparator.comparingDouble (Ljava/util/function/ToDoubleFunction;)Ljava/util/Comparator;
      // 22: invokespecial java/util/TreeSet.<init> (Ljava/util/Comparator;)V
      // 25: astore 6
      // 27: ldc2_w 4551090708065380838
      // 2a: lload 3
      // 2b: pop2
      // 2c: pop2
      // 2d: invokestatic org/rusherhack/client/impl/Module_9EA2A6.ς ()I
      // 30: aload 1
      // 31: bipush 2
      // 32: bipush 3
      // 33: ixor
      // 34: dup
      // 35: dup
      // 36: pop2
      // 37: ldc2_w 4545725398570194533
      // 3a: lload 3
      // 3b: pop2
      // 3c: pop2
      // 3d: putfield org/rusherhack/client/impl/Module_AD3BE8.ք Z
      // 40: istore 5
      // 42: new net/minecraft/class_5329
      // 45: dup
      // 46: ldc2_w 4550599555475935482
      // 49: lload 3
      // 4a: pop2
      // 4b: pop2
      // 4c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 4f: ldc2_w 4547123074853317782
      // 52: lload 3
      // 53: pop2
      // 54: pop2
      // 55: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 58: aload 0
      // 59: aload 2
      // 5a: bipush 3
      // 5b: bipush 4
      // 5c: iand
      // 5d: bipush 1
      // 5e: dup
      // 5f: pop2
      // 60: aload 6
      // 62: invokedynamic apply (Ljava/util/SortedSet;)Ljava/util/function/BiFunction; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;, org/rusherhack/client/impl/Module_AD3BE8.lambda$getCollidingPositions$4 (Ljava/util/SortedSet;Lnet/minecraft/class_2338$class_2339;Lnet/minecraft/class_265;)Lnet/minecraft/class_2338;, (Lnet/minecraft/class_2338$class_2339;Lnet/minecraft/class_265;)Lnet/minecraft/class_2338; ]
      // 67: invokespecial net/minecraft/class_5329.<init> (Lnet/minecraft/class_1941;Lnet/minecraft/class_1297;Lnet/minecraft/class_238;ZLjava/util/function/BiFunction;)V
      // 6a: dup
      // 6b: astore 0
      // 6c: ldc2_w 4551612355567716745
      // 6f: lload 3
      // 70: pop2
      // 71: pop2
      // 72: invokevirtual com/google/common/collect/AbstractIterator.hasNext ()Z
      // 75: ifeq a9
      // 78: iload 5
      // 7a: ifeq b9
      // 7d: goto 8d
      // 80: ldc2_w 4552745278034213009
      // 83: lload 3
      // 84: pop2
      // 85: pop2
      // 86: checkcast net/minecraft/class_151
      // 89: invokestatic org/rusherhack/client/impl/Module_AD3BE8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 8c: athrow
      // 8d: aload 0
      // 8e: dup
      // 8f: ldc2_w 4550047270125176480
      // 92: lload 3
      // 93: pop2
      // 94: pop2
      // 95: invokevirtual com/google/common/collect/AbstractIterator.next ()Ljava/lang/Object;
      // 98: pop
      // 99: goto 6c
      // 9c: ldc2_w 4552745278034213009
      // 9f: lload 3
      // a0: pop2
      // a1: pop2
      // a2: checkcast net/minecraft/class_151
      // a5: invokestatic org/rusherhack/client/impl/Module_AD3BE8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // a8: athrow
      // a9: aload 1
      // aa: bipush 3
      // ab: bipush 3
      // ac: ixor
      // ad: bipush 1
      // ae: dup
      // af: pop2
      // b0: ldc2_w 4545725398570194533
      // b3: lload 3
      // b4: pop2
      // b5: pop2
      // b6: putfield org/rusherhack/client/impl/Module_AD3BE8.ք Z
      // b9: aload 6
      // bb: areturn
   }

   @Subscribe
   private void Ӧ(C_78B05A var1) {
      long var2 = a ^ 24345544005897L;
      C_78B05A var5 = var1;

      try {
         long var10000 = -6644294873776911338L;
         long var6 = -6646818397086157671L;
         var6 = -6646899133745543329L;
         if (Globals.mc.field_1724.field_5976) {
            int var8 = 5 >> 2;
            int var10003 = 5 >> 2;
            long var10002 = -6631545590041699446L;
            var5.setCancelled((boolean)var8);
         }
      } catch (class_151 var4) {
         long var10001 = -6646509749100256131L;
         throw a(var4);
      }
   }

   @Subscribe
   private void Ϟ(EventKeybindPress var1) {
      long var2 = a ^ 58173766292211L;
      EventKeybindPress var5 = var1;
      Module_AD3BE8 var6 = this;

      try {
         long var10002 = -1727707242508154017L;
         var10002 = -1725156948539019522L;
         IKey var7 = (IKey)var6.Ƕ.getValue();
         var10002 = -1715011576403113964L;
         if (var5.doesMatch(var7)) {
            int var8 = 3 & 5;
            int var10003 = 3 & 5;
            var10002 = -1728484276342492840L;
            var6.º = (boolean)var8;
         }
      } catch (class_151 var4) {
         long var10001 = -1713346610742087801L;
         throw a(var4);
      }
   }

   static {
      b();
      long var11 = a ^ 64747615730800L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)((int)(var11 << var14 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[8];
      int var18 = 0;
      String var17 = "ðwlÞ`>Ê|\u001eû®>aFp\u00848Oü\u0003n\u001d[|]â\u001dyÐo\u009eÌ\u0090\fY·¦øfa}\u0007½{\r\u0085\u0085\\\u009aîLzª\u009bÖÖNw\u0082®J\u0092+âÀ\u0019Ç&ãjòQfH\u0084ð\u0091¸ÿF}º©\u0000>*s®_ª|\u0091&A\u0084,,zÎ¾ý¯+§\u001flø¬ô\u0088\u0097î\u009cByª\u0097º\u009bd-ew§°½\u0087MCÅí],\f\u001dÓøTôÞa>¬\u0019ëÎ\u0010Ñ4p¦\u0015¤o\u0007gJ\u009d¸\u0017¾ÓK(÷ÆÊ\u0015\u000e\u000b*\u0013nZ\u0002/O+YpTÊÔ/+SÇ\u008d\b~Å\tbT7F¤ËP\u001bwÔ4Ü(Lu\u008e\u0080Â\u0098ÿ\u0080_ä´k\u0014èÌB0ÕcV\u0083ún°[àV3\b\u0003<çñÀ\u0093\u0016\r1-\u0011";
      int var19 = "ðwlÞ`>Ê|\u001eû®>aFp\u00848Oü\u0003n\u001d[|]â\u001dyÐo\u009eÌ\u0090\fY·¦øfa}\u0007½{\r\u0085\u0085\\\u009aîLzª\u009bÖÖNw\u0082®J\u0092+âÀ\u0019Ç&ãjòQfH\u0084ð\u0091¸ÿF}º©\u0000>*s®_ª|\u0091&A\u0084,,zÎ¾ý¯+§\u001flø¬ô\u0088\u0097î\u009cByª\u0097º\u009bd-ew§°½\u0087MCÅí],\f\u001dÓøTôÞa>¬\u0019ëÎ\u0010Ñ4p¦\u0015¤o\u0007gJ\u009d¸\u0017¾ÓK(÷ÆÊ\u0015\u000e\u000b*\u0013nZ\u0002/O+YpTÊÔ/+SÇ\u008d\b~Å\tbT7F¤ËP\u001bwÔ4Ü(Lu\u008e\u0080Â\u0098ÿ\u0080_ä´k\u0014èÌB0ÕcV\u0083ún°[àV3\b\u0003<çñÀ\u0093\u0016\r1-\u0011"
         .length();
      char var16 = 16;
      int var23 = -1;

      label45:
      while (true) {
         String var24 = var17.substring(++var23, var23 + var16);
         int var10001 = -1;

         while (true) {
            byte[] var21 = var13.doFinal(var24.getBytes("ISO-8859-1"));
            String var33 = a(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var33;
                  if ((var23 += var16) >= var19) {
                     b = var20;
                     c = new String[8];
                     i = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var11 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[3];
                     int var3 = 0;
                     String var4 = "\u0016U5Ç\u0094l\u0017!\u0003I\u001f\u0089:Þ`ì;Gè`\u00adÎ6\u0016";
                     int var5 = "\u0016U5Ç\u0094l\u0017!\u0003I\u001f\u0089:Þ`ì;Gè`\u00adÎ6\u0016".length();
                     byte var2 = 0;

                     do {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        var10001 = var3++;
                        long var8 = ((long)var7[0] & 255L) << 56
                           | ((long)var7[1] & 255L) << 48
                           | ((long)var7[2] & 255L) << 40
                           | ((long)var7[3] & 255L) << 32
                           | ((long)var7[4] & 255L) << 24
                           | ((long)var7[5] & 255L) << 16
                           | ((long)var7[6] & 255L) << 8
                           | (long)var7[7] & 255L;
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
                        long var10004 = ((long)var10[0] & 255L) << 56
                           | ((long)var10[1] & 255L) << 48
                           | ((long)var10[2] & 255L) << 40
                           | ((long)var10[3] & 255L) << 32
                           | ((long)var10[4] & 255L) << 24
                           | ((long)var10[5] & 255L) << 16
                           | ((long)var10[6] & 255L) << 8
                           | (long)var10[7] & 255L;
                        byte var38 = -1;
                        var6[var10001] = var10004;
                     } while (var2 < var5);

                     f = var6;
                     g = new Integer[3];
                     return;
                  }

                  var16 = var17.charAt(var23);
                  break;
               default:
                  var20[var18++] = var33;
                  if ((var23 += var16) < var19) {
                     var16 = var17.charAt(var23);
                     continue label45;
                  }

                  var17 = "jí\"\u008b\u000eL\u0094\u0007ä.8¯V\u0019¯È\u0010ã\u00aduÔ¬zÞÆð7%·kK\u001fþ";
                  var19 = "jí\"\u008b\u000eL\u0094\u0007ä.8¯V\u0019¯È\u0010ã\u00aduÔ¬zÞÆð7%·kK\u001fþ".length();
                  var16 = 16;
                  var23 = -1;
            }

            var24 = var17.substring(++var23, var23 + var16);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 13474;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_AD3BE8", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_AD3BE8" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 525;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_AD3BE8", var14);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_AD3BE8" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 45;
               case 1 -> 55;
               case 2 -> 13;
               case 3 -> 9;
               case 4 -> 63;
               case 5 -> 60;
               case 6 -> 33;
               case 7 -> 36;
               case 8 -> 27;
               case 9 -> 0;
               case 10 -> 50;
               case 11 -> 14;
               case 12 -> 2;
               case 13 -> 22;
               case 14 -> 40;
               case 15 -> 25;
               case 16 -> 15;
               case 17 -> 38;
               case 18 -> 29;
               case 19 -> 56;
               case 20 -> 43;
               case 21 -> 23;
               case 22 -> 53;
               case 23 -> 3;
               case 24 -> 54;
               case 25 -> 5;
               case 26 -> 44;
               case 27 -> 6;
               case 28 -> 46;
               case 29 -> 51;
               case 30 -> 24;
               case 31 -> 4;
               case 32 -> 26;
               case 33 -> 21;
               case 34 -> 52;
               case 35 -> 18;
               case 36 -> 42;
               case 37 -> 58;
               case 38 -> 34;
               case 39 -> 59;
               case 40 -> 62;
               case 41 -> 12;
               case 42 -> 41;
               case 43 -> 39;
               case 44 -> 7;
               case 45 -> 8;
               case 46 -> 48;
               case 47 -> 37;
               case 48 -> 20;
               case 49 -> 57;
               case 50 -> 11;
               case 51 -> 28;
               case 52 -> 19;
               case 53 -> 1;
               case 54 -> 16;
               case 55 -> 17;
               case 56 -> 31;
               case 57 -> 10;
               case 58 -> 30;
               case 59 -> 47;
               case 60 -> 35;
               case 61 -> 32;
               case 62 -> 49;
               default -> 61;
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
      j[0] = "+ase\u000en7{q9\u0014z'x:(\u0013i!=g.\bo-}se9u1~G.\bo-}s";
      j[1] = "Z \b1A\u0002Q/\u0019~<\u001aB(\u00107";
      j[2] = "\u001f{R01<\u0003aPl+(\u0013b\u001b}/ \u0015gA0*$\u0000e\u001bΣ";
      j[3] = "a\u0004\u0000\u00179\r}\u001e\u0002K#\u0019m\u001dIZ'\u0011k\u0018\u0013\u0017*\bgX\u0014@8\fk\u001bIp\u0019\u0017z\u0017\u0013P$\u0016C\u0017\tX,\u001d|";
      j[4] = float.class;
      k[4] = "java/lang/Float";
      j[5] = void.class;
      k[5] = "java/lang/Void";
      j[6] = "\u0019\u000ey\u0018\u0007'\u0005\u0014{D\u001d3\u0015\u00170U\u0019;\u0013\u0012j\u0018\u0014\"\u001fRkB\u001c>\u0005RWX\u00037\u0018\bqD\f\u0007\u0002\u0015rE";
      j[7] = int.class;
      k[7] = "java/lang/Integer";
      j[8] = "F3z\u007fPxF3m#\\w\\xm=\\b[\t=h\u000b$";
      j[9] = "\u001f.\u000b}^c\u001f.\u001c!Rl\u0005e\u001c?Ry\u0002\u0014M`\n.\u0012'\u001e @UC\u007fO";
      j[10] = "\u0014-K\u000bf\"\u0014-\\Wj-\u000ef\\Ij8\t\u0017\f\u0014;";
      j[11] = "c?Ec\u0013fc?R?\u001fiytR!\u001f|~\u0005\u0006yH";
      j[12] = "-U(>~}1O*bdi!Lascz'\t<ux|+I(>_m6S&~k";
      j[13] = "7ut/\u000fU<ze`n[7qa:";
      j[14] = "BB\u0012z\u0012|^X\u0010&\bhN[[7\f`H^\u0001z\u0001yD\u001e\u0000=N~D^\u0011;\u0017'zY\u001b0\u000f~{Y\u0010#(hCT\u00191\u0012KLC\u0010";
      j[15] = "!3Q[\u0015|=)S\u0007\u000fh-*\u0018\u0016\u000b`+/B[\u0006y'oS\u0003\u0002g:2\u0018\u0005\u000bh7$D[\"\u007f+/B%\u000bh7$D \u0017m/5S";
      j[16] = "\u000f7by5\u0006\u0013-`%/\u0012\u0003.+4(\u0001\u0005k`!\"\u001d\u0014kv#&\u0014\u0005kV#&\u0014\u0005";
      j[17] = "0D\fO\u0002S0D\u001b\u0013\u000e\\*\u000f\u001b\r\u000eI-~IT^";
      j[18] = "^I\u0019kI\u0006^I\u000e7E\tD\u0002\u000e)E\u001cCs[v\u0012";
      j[19] = "\u0004Y<lh;\u0018C>0r/\b@u!v'\u000eE/ls#\u001bGuƶ";
      j[20] = "\u001d\u001d";
      j[21] = "0<+ \"\u00110<<|.\u001e*w<b.\u000b-\u0006n8zO";
      j[22] = " \u000f\"&=p \u000f5z1\u007f:D5d1j=5g:f!";
      j[23] = "!Smm<x!Sz10w;\u0018z/0b<i(qg(";
      j[24] = "}d(ZVDa~*\u0006LPq}a\u0017HXwx;ZEA{8\u001d\u0001WYwd\u0007\u0015GZSF\u0006";
      j[25] = "* *vn}* =*br0k=4bg7\u001alk0,";
      j[26] = "k\t\u001d\r`>k\t\nQl1qB\nOl$v3[\u0017>";
      j[27] = "D@tz]qZHn5 k\\Ug\u007f aZ";
      j[28] = "Og>\u0000\u0001ZS}<\\\u001bNC~wM\u001fFE{-\u0000\u001aBPywȶ";
      j[29] = "?Gv\u001clJ#]t@v^3^?QrV5[e\u001c\u007fO9\u001bdFwS#\u001b~PtZ3Ab\u001cM\\\"Z}^|^\"";
      j[30] = boolean.class;
      k[30] = "java/lang/Boolean";
      j[31] = "\u000b)\rT?\u0012\u00173\u000f\b%\u0006\u00070D\u0019\"\u0015\u0001u\u0004\u00159\u000e\u00022\t\u001b9\u000e\u000b5D4\"\u0013\r=\u0003\u0019,\u0013\r4\u0004.4\u0017\u0001";
      j[32] = "X\bp\u0001gtX\bg]k{BCgCknE26\u001c2";
      j[33] = double.class;
      k[33] = "java/lang/Double";
      j[34] = "\u001c\u001c\u001ce#&\u001c\u001c\u000b9/)\u0006W\u000b'/<\u0001&Yywx";
      j[35] = "35\u0003Z*T//\u0001\u00060@?,J\u00174H9)\u0010Z9Q5i\u0002\u00119U)5\u0001Z5N82\b\u0011vl3#\u0011\u0018=";
      j[36] = "\u0018H\u007f]DB\u0004R}\u0001^V\u0014Q6\u0010Z^\u0012Tl]_Z\u0007V6ħ";
      j[37] = "/45\u000e.\u00113.7R4\u0005#-|C0\r%(&\u000e=\u0014)h'T5\b3h\u0000O(\u00054/=N\t\u0010)*!";
      j[38] = "m9";
      j[39] = "`\u000b#lDv|\u0011!0^bl\u0012j!Zjj\u00170l_n\u007f\u0015jè";
      j[40] = "9;\u00160# %!\u0014l945\"_}=<3'\u000500%?g6r>77%\u0002";
      j[41] = "*hf\u0005B[4`|J\n[.jd\r\u0003@nYb\u0001\bG#hd\u0001";
      j[42] = "zAMT\u007fozAZ\bs``\nZ\u0016sug{\u000bO+";
      j[43] = "\t\b{g\u001cn\t\bl;\u0010a\u0013Cl%\u0010t\u00142=\u007fD";
      j[44] = "i\u0011\u0005gu_u\u000b\u0007;oKe\bL*kCc\r\u0016gnGv\u000fL,qOh\u0017\u0011g`Kk\u0006Lϵ";
      j[45] = "\u00011\u0003\t?\u0007\n>\u0012FW\u0007\u00041\u0001";
      j[46] = "f}\u007f\u0000\u0015 zg}\\\u000f4jd6M\b'l!kK\u0013!`a\u007f\u0000) dm}\\40}{q@\u0000";
      j[47] = "i\r`J{}@4|Py!Z lS20]3j\u0016o6F5fV{}a${Lu=Uz";
      j[48] = "\u0015LA\u0019uV\tVCEoB\u0019U\bTkJ\u001fPR\u0019fS\u0013\u0010URsW\u0013PA\u0019EJ\u0014ZuRsW\u0013PA";
      j[49] = "\u007f)-\u0018\u0015Ra!7W]R{+/\u0010TI;\n4\u0016WBt&\b\fKWy!>\u000b";
      j[50] = "F\u0012DlcnZ\bF0yzJ\u000b\r!~iLNA+\u007f\u007f\u0007\u000bF;?U\\\fO\ttb";
      j[51] = "UU^`g\u0016IO\\<}\u0002YL\u0017-y\n_IM`t\u0013S\t_+t\u0017OU\\`x\f^RU+;.UCL\"p [S\\)z\u0011C";
      j[52] = "n3d\u001d\"#r)fA87b*-P<?d/w\u001d1&hofE58u2-Z>\"d3mR<xD7f]$\u001dd8aZ>2Q3f@#";
      j[53] = "\u00115%M\u001b\n\r/'\u0011\u0001\u001e\u001d,l\u0000\u0006\r\u001bi \n\u0007\u001bP,'\u001aG65\";";
      j[54] = "\u0011?o\u0019h2\u0011?xEd=\u000btx[d(\f\u0005.\u00047b";
      j[55] = "V\u001a6Gb2H\u0012,\b\u000f(Q\u000b!T-3S\t";
      j[56] = "\u0012\nGH\u001e\u0010\f\u0002]\u0007V\u0010\u0016\bE@_\u000bV?^m_\u0010\u001a\u0007ToE\u000b\u001b\u001fXF^";
      j[57] = "5Ta\u001dJ)5TvAF&/\u001fv_F3(n#\u0000\u001f";
      j[58] = "$FR)U\u001c$FEuY\u0013>\rEkY\u00069|\u00170\u0001C";
      j[59] = " fF:E; fQfI4:-QxI!=\\\u0003#\u0011k";
      j[60] = "\u0014Fr\fqH\u0014FeP}G\u000e\reN}R\t|7\u0015%\u0013";
      j[61] = "\u0012Dxk83\u0012Do74<\b\u000fo)4)\u000f~>vmh";
      j[62] = "r\u0000\u0006\u0010)nn\u001a\u0004L3z~\u0019O]7rx\u001c\u0015\u0010:kt\\\u0004H>ui\u0001ON7zd\u0017\u0013\u0010\u001emx\u001c\u0015s4mxV,Q.ui";
      j[63] = "t\u0010\u000f*65h\n\rv,!x\tFg()~\f\u001c*%0rL\rr!.o\u0011Ft(!b\u0007\u001a*\u00016~\f\u001cI+6~";
      j[64] = "\u0003>&6)b\u0003>1j%m\u0019u1t%x\u001e\u0004`+w3I8>y7x2ia+}";
      j[65] = "VGeQ=~VGr\r1qL\fr\u00131dK}'Ld";
      j[66] = "\u0006xy@'n\u0006xn\u001c+a\u001c3n\u0002+t\u001bB?[s1";
      j[67] = "~N\u001efJ:bT\u001c:P.rWW+W=t\u0012\f<Q#b\u0012-!U*c";
      j[68] = "[\u007fJ\u0002S\"[\u007f]^_-A4]@_8FE\f\u001f\u000b{";
      j[69] = "\\sg0$\u000b\\spl(\u0004F8pr(\u0011AI .}";
      j[70] = "\u007f-)\u0015z\u0000\u007f->Iv\u000fef>Wv\u001ab\u0017n\n\"";
      j[71] = "Z?\u0015T7QF%\u0017\b-EV&\\\u0019)MP#\u0006T$T\\c\u0007\u000e,HFc\u001d\u0018/AV9\u0001T\u0015HT4\u0017\b\fJE8\u0006";
      j[72] = "xt[#<hdnY\u007f&|tm\u0012n\"trhH#/m~(Iy'qd(la/drtiy'qd";
      j[73] = "\tq,v\u00118\u0015k.*\u000b,\u0005he;\f?\u0003-..\u0006#\u0012-?!\u0013(HF==\r9%b%;\u0006!\nb)4\u0006";
      j[74] = "\u001e\u0003|3e9\u0002\u0019~o\u007f-\u0012\u001a5~{%\u0014\u001fo3~!\u0001\u001d5xa)\u001f\u0005h3p-\u001c\u00145ʮ";
      j[75] = "\u001d\u001c!2\t\u0014\u0001\u0006#n\u0013\u0000\u0011\u0005h\u007f\u0017\b\u0017\u000022\u0012\f\u0002\u0002hy\r\u0004\u001c\u001a52\u001c\u0000\u001f\u000bhȰ";
      j[76] = "\u001eG[F>b^GZ\u0018PӠ'\u001d]\u0018`xX\\IB+}";
      j[77] = "_mr4ov\n1$ e\u0018\u0003<1%dt1n|}?\u0018_l$>;i\n+)t3\u0018\u0002h'${a\u0001 )x\u0003";
      j[78] = "\nA|fL\u0016\u000eBr)\u0016iyk^Ski\nA|fL\u0016\u000eBr)\u0016";
      j[79] = "\u0011H\"v7}\u0016F$tGxR\u001e1Q#dQ\fI68?J\u001exu,eQwuu{dDF6a!\u007f-L+w:9DG7a:\u0003";
      j[80] = "e\\^XNm5X@U-f5[]VATa\u0018\u0002\u0001\u0016\u0003fMFQD\u007f2YT_-";
      j[81] = "\u0012CTp\tu^\u0019\u00107tuO\u0007L(\u0018G\u001d@\u0011pt)\u001eD]#\u001a|B\u0012I)t";
      j[82] = "NNav\u0017{\u0002\u0014%1j{\u0013\ny.\u0006ICI\"tj'\u0014\u001bz.\u0006g\u001dNkqj";
      j[83] = "\u0006\u001b9)\u001bM\u0001\u001c/$cAT\u0007 !\u000fs\u0000F~wc@\u0000\u0011!>\u001aCH\u001f}F";
      j[84] = "3V5H'I`['\u0011^JnN\u0014\u0018:Xn2{\u0012'Em\u0003.\u000eg\u0015\u0003";
      j[85] = "Sb_\u000ff!\u0007&E]{C\u0001?_\u001cs9\u000b>U(}>\u0000<Wd#y\u0018\"\u0006\u0002t\"\u0000&]d#y\u000f3F\u0006w=\u0015a[d";
      j[86] = "`\u000e4 \u0007(qX(*{o\tK:'\u001f?s_(a{9j\f=f\u0001-xJY";
      j[87] = "yZup\u001bx~Tsrk}(\u0019^k\u0017l,\u001fEh\fzEYa0\fot\u001auj\u0017\u0006~\u0007cqQou\u001buqk";
      j[88] = "\t2q#T\u0011\u000e *2(Ķkn7gO\u001bZ-#=Tr";
      j[89] = "7\u0013\t\\\u0015Kv\u0007S\u0017\u00104v\u0013\u0014\u0017\u0002X\u000e\u001c\u0006\f\u001f\u000e\u007f\u0010\u0013\u000e\u00004jC\u0005\r\u0017Mi\u000b\u000bQo";
      j[90] = "\u0007\u0015~#y?\u0000\u0012h.\u00018Y\u0018c Vo\u0007K>Lj4UO|vg2\u0003E";
      j[91] = "G\u001am`\u001e\u0000@\u001d{mf\u0007\u0019\u0017pc1PFJ+\u000f_R\u001fAo>\u0014\u0011\u0004\u001cj";
      j[92] = "\u00118\u000f.\u0006\u0012Tl\u0018fxG\u0000!\by\u0014uTeW%x_\u00070\u000f#BA\rb\u0015\u001e";
      j[93] = "]\n3l0\u0000\t\u001c-h':\n\u0000 h9m]Qs3U\u0003\u000e\u0011r6o_\u001bQ?n";
      j[94] = "~bc\u00104\\sd5\u001aO\u0003x|nM#1/17\u001bO\u000bg:>@?\\dqj*!\tsdqVq\u0003rb\u000eE \u000b|<tO\u007f\u0000)\u0000";
      j[95] = "\u0012pgp.?Ry2aqSNwvs.?|#2*wn+&u/.:\u001aeau5S";
      j[96] = "\u001e\\\u0007y6yJ_\u001d>;G\\\\\u000bJ4!L\\\u0013e0+'UNk<?^V\u0006e`G\u001cS\n|g.\u0017O\u001c|]";
      j[97] = "D^o,\u001f+Y\u0003`:~0I@17\u0012\u0002\u0018\u0002lmNUEU=l\u0004/ZDm(~";
      j[98] = "zbdy\u0013Y%#b'+Ezhbf+\u001axkyt\u001aOd+)\u001a";
      j[99] = "x\u0011wg\rE0H,50rN;@\u0017j*x\u0011wg\rE0H,5";
      j[100] = "C6\u0002NzD\u00036\u0003\u0010\u0014\u0096z1T\u001cu\\\u00032\u001c\u0012)";
      j[101] = "\\\b0&{-\u0014Wh.~@\u0000Ts*c,2\u00045u4\u007fe\u0000f&x=\u0015\b}tnxe\u0002m7yz\f\tq!y@";
      j[102] = "\\x\u0007b^K\u0005d\u0015#:>bF0F:\u0017\\l\tx\u0002N@~H";
      j[103] = "Z\u0006#\u001dP%\u001a\u0006\"C>\u05c9c\u0001uO_=\u001a\u0002=A\u0003";
      j[104] = "\f$\u0000\u001fwjQu\u0003\u001d*\u0017W5\f\u0018tqZH\rY\u007fvM1\u000e\u0011q*5";
      j[105] = "*ef}}Kf?\":\u0000Kw!~%ly f%x9.|4~2:_p!|-\u0000";
      j[106] = "\u0002y6\u0006trRs7\u0000\u000b`\r{4\u000e\\3\\/hbea\nr/\u001e5k\u000bt";
      j[107] = "HX9Cs#\u0004\u0002}\u0004\u000e#\u0015\u001c!\u001bb\u0011DQ\u007fM2F\u001fXyC1+C\u0001=@\u000e";
      j[108] = "?\u000f\u0004C\u001f- \u001eT\u0007e23\u001a\b\u0018\t\u0000dZYB^WgX\u0003\r\u0003:!\u0005\u0001\u0013^W?\u000f\u0004C\u001f- \u001eT\u0007e";
      j[109] = "\n\u0010Fs\nZMD\u0018{J;HM\u0003Rt]Z@\u000f9\u0005QOB\u0010\u0003OYN]EjDEX]\u007f";
      j[110] = "\tzc\rI`Is6\u001c\u0016\fU}r\u000eI`g)6W\u0012<0,qRIe\u0001oe\bR\f";
      j[111] = "Ld&j!\u000e\u0010qf'y4\u0010c*5|X\"7jn'4\u00117<4cM\u0012\u007f2h\u001b";
      j[112] = ",m\rvq -2Ln\u000e,<0\u0014ug/F`\n/i\"w#\u001eurK";
      j[113] = "3j\u000exqNt$\bf4$e8HP,Xk)E\u001d-\u001c2j\u000bpqEvi4";
      j[114] = "\u000f]HVWYS[U\u000b3]\u0005Y\\|TZ\tQQQZZ\tXV:WB\u0018AT\u0002\u000e^\n\u00000@P\u001b\fCJTB]h\u0004RGN\u001c\u0001\u000fNQN&";
      j[115] = "t\u0006\u0005Z\u0019d)_\u001c\u000e}{|\u0018\u0003Y\u0011I*Y^\u0001M\u001ew\r\u0003NGo{\u0018\u0001Q}{s\u0002\u0007Z\u0007&*\u001bS>";
      j[116] = "**[k~Zz Zm\u0001H%(YcV\u001bt}\r\u000foI\"!Bs?C#'";
      j[117] = "3Y;\u0013qotY?X,\u0015ҿ6=\u000f$knI9\f*$46";
      j[118] = "m\u0015x)&4.\u000e.4L(,7y4/(1\u001cW/L)5Mb224hBtS(p=\u0012f*+83N\u001e";
      j[119] = "\u0001m)-*8\u001fg{7\u0017g\u0011{$-{UE>}r\u0017fEm%2ne\rcyJ";
      j[120] = "uiyNf\u001c)0=MY\u0014\u007f-!\u00165&/nyNY\u0010{=}\u000b#\u000fjm9q?\u0018r!{\u00003\rp>A";
      j[121] = "\u0000;s_L=\u001fah^)D4[UloN?\u0000{\u001eS\u007f\u00178dDH~";
      j[122] = "\u0007x\u0014\u0018%_\u0007-E\u0018BR\u001dz\u0016\n\u001cU\u001d`\u0012vxN\u0005g\u001cI?P\u001cd\u007f";
      j[123] = "\u0006lz_F\u0015\u0017/*A<\u0016\u0014*\u0015FG\f\u00137/F@\u001cy')J\u0002Q@;z\u0016\u0002m\u0006lz_F\u0015\u0017/*A<";
      j[124] = "y\nI\u0011\u0012\\9\nHO|Ɍ@\u000e\u001e\u0011C\u0003-RGU@<%\u000b@M\u0018FxRY\u0019|]0\u0014E\u0011\u000e\u0002q\u0012\u001b)";
      j[125] = "?I\u0007e\r{\u007fI\u0006;cϸ\u0006\u0013Xd\u0013egT\f:\u001b%\u0006\u0011\n \u001e!o\u001a\u00166\u001e\u001b";
      j[126] = "4uYDKO'tYF:.\u0007Wsy@\u0011(,NCS\u0010(.";
      j[127] = "b\u0004i9@M\"\u0004hg.Ǔ[\u0017eb_N;\u0015kd@";
      j[128] = "\u001dD{'Y\u0012\u001aJ}%)\u0002@\u001d|\u001aU\u0001D{k;I\u0010N\u001c{'QT!\u001f)1H\u0014X\u001ca?\u0014lEBz:Q\u0015F\ntf)P^Gw2\u0018\u0013J\u001dl[";
      j[129] = "vT\u0017's':\u000eS`\u000e'+\u0010\u000f\u007fb\u0015|WT!1B \u0005\u000fh43,\u0010\rw\u000e";
      j[130] = "\u007fPOQc&<K\u0019L\t&=Z@Wd\u0001\"J@Wh<#6\u0013Yu!&\tTGl\"E\f[Ws8zKENp[~TTV32uHBV\t";
      j[131] = "5Y/$\u001d\u001ch\b,&@awS+2\u001c\u0000jZF?F\u000bmM?<\u000e\u000515";
      j[132] = "\u0014_/Q1\u001bH\u0006kR\u000e\u0018\u0012\ns\u0002YKBY/njO\u0019\u0006o\u0017i\u0007\u0017Z";
      j[133] = "~\u001c:a3Q2F~&NZ/I&2\u0019\t\u007f\u001b|^*\r$E:')E*\u0019";
      j[134] = "l&\u0002i\u0005w7`PT\u0016uvW\n/\u0001|cj5=\u001deg\u001b\u00117D|va\u0005%\u0002\u0018";
      j[135] = "F*rLT\u000eA-dA,\t\u0018'oO{^Fp7#\u001c_\u0001uvFP\u0005E2";
      j[136] = "U\t\u001fqz1\u0006V\u0007-)T\tT\u0003)-8;\u0000GqtnlY\u001dw65\u0012D@x T";
      j[137] = "h_(_sG(_)\u0001\u001dΓQZz\u000e [>\u0001<\\";
      j[138] = "n_?F7\u001b>X.\u001eP\u001ejF\u0014\u00039\u001ej:%N(\u0014xQ$\u0011i\f\u0007";
      j[139] = "fPs\n4\b&PrTZ\u0001_X%W$\u00056\u000f%]$h4\nyL7\u0001c\nsLZ";
      j[140] = "lXJ\u0017\u0014<,XKIzӅUD\u001f\u001e\u0002&-U\\N\u001c";
      j[141] = "[:\u0012&\u0001!^jC~jӿ7?\u00022\u0007dO=\u001b:Q";
      j[142] = "x'\u0010N`F$!\r\u0013\u0004Cr*\tYxTe\u001e\u0005^xXy*\u0013\"t\u0001ot\u0012\u0019t\u0007t5h\u0019fDb\u007f\u0001\u0012zRbE";
      j[143] = "\u001c6GN;[H\"U@RIC1XB\u0005\u001e\u0019g\u0007.lMY<UR8YK2";
      j[144] = ";2Pcp\u0005h-\u000b'L\u0012961|0\u0014(+\f}\t\u00142#\u0004v6}n,\ra&\u0000-7[|L";
      j[145] = "NT?(_ALZ97<ZSK\u00028G@TV88@P>F>4\u0002\u001d\u0007Zmh\u0002!NT?(_ALZ97<";
      j[146] = "O2&w.L\u0003hb0SG\u001eg:$\u0004\u0014N4fH7\u0010\u0015k&14X\u001b7";
      j[147] = "G\u00187\u0010h2@\nl\u0001\u0014Λ%DqTs8\u0014\u0007e\u000ehQ";
      j[148] = "/\u0011Rs\u00181n\u0005\b8\u001dNl\u0015O.\u001eN-\u001aI>X'&\u0006_>b";
      j[149] = "yEu\u0000OH{VkNt\u000e\u001aTx\u0002\u0010^`@jDtXy\u0013\u007fC\u000eLkU\u001b";
      j[150] = "G1zRJ)\u0012vw\u0018BX\u001baoI\u00154)3\"\u0011CXG1nCH9@b+M\u001fX";
      j[151] = "yLKBv;$\u0015R\u0016\u0012/}CIJEx'\u0014\u0017&t(|^\u0017Wx=~A";
      j[152] = "Ke'sgMK0vs\u0000P\\d1pG@5:>azM\n} xy.Ke'sgMK0vs\u0000";
      j[153] = "\u001f\u0018mj.\\\f\u0019mh_*\";QW%\u0002\u0003Azm6\u0003\u0003C";
      j[154] = "\b\n._\u00190WK(\u0001!#\u001276D]3i\u001ejV@:\u0010\u001d\"X\u001cB";
      j[155] = "\u0019XOv~]QPVw#m@\bUH(\u001d\\aJ7/\fX\u0018I\u007f!P ";
      j[156] = "}+) i_\"j/~QDp7Tr2T|5e'.\u0014,[0z;Ld\"325\u0010\u001c";
      j[157] = "_|&q\u001bUXr skD\u000e?\u0016`\u000fF\b? a+L\u001f)$w0O\u0004?M1\u0014\u0017\u0004*|r\u0000M\u001fC";
      j[158] = "^XVH\u0015xK\u000fCJtϘ&QSJ\b'XL\u000eE\u001eF\u001cCM\u000e\u0017y[]T\rt|TMK\u0017K;JTHtI=EXR\u001a\u00199[U1";
      j[159] = "*\fOB(xvU\u000bA\u0017p H\u0017\u001a{Bp\u0004ML\u0017p/R\u0013\u0019m-vKG}";
      j[160] = "W5<>S]\u001boxy.V\u0006` my\u0003V1x\u0001\u0017\tXa;l_V\u0000i>";
      j[161] = "z\u000eB]SQ6T\u0006\u001a.Q'JZ\u0005Bcp\r\u0001[\u001e4,_Z\u0012\u0014E JX\r.";
      j[162] = "h+3$*2$qwcW25o+|;\u0000e#q*W2:u/\u007f-ocl{\u001b";
      j[163] = "\u001fHY\u001dg\r\u0018OO\u0010\u001f\nAED\u001eH]\u001e\u0019\u0018r&\u000f^HEHr\u0019@LR";
      j[164] = "c\f\u0014UZi8\u000fM\u0013D\t6S\u001bR~`&_\u0016)\u00020a\b\u0011DD4eF\u000e)_00U\u000eP\\x>\tv";
      j[165] = "h3\u001d\u000f]\u001f ;\u0004\u000e\u0000/7g\f\u000bf\u001e2s\u001c\u0019WK.3Lw";
      j[166] = "\u0016\u007fL~O\\K&U*+C\u001eaJ}GqJ%\u0012++@\u001a}Z ZL\u000f\u007fE\u001aMO\u0013m\u0010kAZ\u0011r*|BF\u0003'[pWD\u001c\u001dOxMB\u0017g\u0012!T\u0016s";
      j[167] = "8W\u0007t>,,\u0012H0\u00039,\u0015/*\u007f?=\b\u0012+xV \u0000\u0019qy,?\u0011I5\u0003/9\u0010\u0004$}4&\u000b\u0017M";
      j[168] = "y\u000b\u007f[hV0]gD-g/\nq{6\u001f=\u001b\r\u0003<\u000e?\u0005p^m\r=X\r";
      j[169] = "/{(\u000fO\r<z(\r>o\u0018V\u0014v>M1ysC\u0004^0yq";
      j[170] = "^n:YR\rD(-\u000f,VO\u0014j_U\\\\}mXCQ";
      j[171] = "(a!K wdd~\f\u0018ûU}v\u001b\u007f.oc|Ie\u0013nba\u000b\"ze~w\u000b\u0018";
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
               var12 = D(972537204861548L, 0L);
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
               var23 = D(972537204861548L, 0L);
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
               var23 = D(972537204861548L, 0L);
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
         if (var8 != 237 && var8 != 246 && var8 != 223 && var8 != 236) {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'f') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 227) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 237) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 246) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 223) {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_AD3BE8" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
