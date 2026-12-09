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
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_1671;
import net.minecraft.class_1923;
import net.minecraft.class_243;
import net.minecraft.class_2596;
import net.minecraft.class_638;
import net.minecraft.class_1297.class_5529;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.entity.IMixinFireworkRocketEntity;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.events.player.EventMove;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.events.world.EventEntity$Remove;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.client.impl.events.game.C_72D21F;
import org.rusherhack.client.impl.events.game.C_B475E8;
import org.rusherhack.client.impl.render.C_B3684F;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class Module_1C12D4 extends ToggleableModule {
   public final NumberSetting<Double> ͽ;
   private final BooleanSetting ʐ;
   public static Module_1C12D4 q;
   private final BooleanSetting ѱ;
   public final BooleanSetting í;
   public final NumberSetting<Double> Ƣ;
   public boolean љ;
   private final BooleanSetting ə;
   private int ӌ;
   private final Timer á;
   private double Ц;
   private boolean ɻ;
   private boolean ū;
   private class_243 ό;
   private int Ɇ;
   public long Ҽ;
   private final BooleanSetting Ϣ;
   private boolean Ӱ;
   private final NumberSetting<Integer> Ԏ;
   private final BooleanSetting Ԧ;
   private final BooleanSetting Á;
   private boolean ϗ;
   private final Queue<class_2596<?>> ȋ;
   private final Timer Ş;
   private final HashSet<class_1923> Щ;
   private final NumberSetting<Integer> ũ;
   private boolean ѳ;
   private final BooleanSetting v;
   private int Ӊ;
   private class_1268 ƫ;
   private int î;
   private final BooleanSetting ξ;
   private static final long a = C_D10D50.a(-8429057287390093033L, -1480690919454817355L, MethodHandles.lookup().lookupClass()).a(199658935741582L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map i;
   private static final Object[] j = new Object[268];
   private static final String[] k = new String[268];

   @Override
   public void onDisable() {
      long var1 = a ^ 97687807167009L;
      boolean var10005 = true;
      long var10004 = -4147866031593425284L;
      this.Ɇ = -1;
      long var10002 = -4145194807721818394L;
      this.ʛ();
      long var10001 = -4150622306431934911L;
      var10001 = -4145225500587729236L;
      this.ȋ.clear();
   }

   public static boolean ʦ() {
      long var0 = a ^ 5511911112885L;
      int var10000 = 2 & 5;
      int var10002 = 1;
      int var3 = var10000;
      long var9 = 5541181602583447236L;
      Setting[] var10 = Module_C7F15E.Ã();
      long var10001 = 5543814822138156512L;
      List var15 = WorldUtils.getEntities();
      long var23 = 5539675590532923013L;
      Iterator var4 = var15.iterator();
      Setting[] var2 = var10;

      label51:
      while (true) {
         var10001 = 5542456278744341766L;
         var10000 = var4.hasNext();

         do {
            if (var10000 == 0) {
               return (boolean)var3;
            }

            var10001 = 5543065884001183261L;
            class_1297 var5;
            class_1297 var12 = var5 = (class_1297)var4.next();

            label46: {
               try {
                  if (var2 == null) {
                     break label46;
                  }

                  if (!(var12 instanceof class_1671)) {
                     continue label51;
                  }
               } catch (ArrayIndexOutOfBoundsException var7) {
                  var10001 = 5546715496314065186L;
                  throw a(var7);
               }

               var12 = var5;
            }

            IMixinFireworkRocketEntity var8;
            IMixinFireworkRocketEntity var13 = var8 = (IMixinFireworkRocketEntity)((class_1671)var12);

            label39: {
               try {
                  var10001 = 5545437339477408959L;
                  var14 = var13.getAttachedEntity();
                  if (var2 == null) {
                     break label39;
                  }

                  if (var14 == null) {
                     continue label51;
                  }
               } catch (ArrayIndexOutOfBoundsException var6) {
                  var10001 = 5546715496314065186L;
                  throw a(var6);
               }

               var10001 = 5545437339477408959L;
               var14 = var8.getAttachedEntity();
            }

            var10001 = 5516815904958066093L;
            long var24 = 5546143108197611889L;
            long var25 = 5542159290547195609L;
            if (!var14.equals(Globals.mc.field_1724)) {
               continue label51;
            }

            var10000 = 2 ^ 3;
            var10002 = 2 ^ 3;
         } while (var2 == null);

         return (boolean)var10000;
      }
   }

   @Subscribe
   private void ћ(C_B475E8 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_1C12D4.a J
      // 03: ldc2_w 70742283335991
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 8459024652637880134
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 1
      // 18: ldc2_w 8458455835823763895
      // 1b: lload 2
      // 1c: pop2
      // 1d: pop2
      // 1e: getfield org/rusherhack/client/impl/Module_1C12D4.ѱ Lorg/rusherhack/core/setting/BooleanSetting;
      // 21: ldc2_w 8457889335829621523
      // 24: lload 2
      // 25: pop2
      // 26: pop2
      // 27: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2a: checkcast java/lang/Boolean
      // 2d: ldc2_w 8455043773615213035
      // 30: lload 2
      // 31: pop2
      // 32: pop2
      // 33: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 36: aload 4
      // 38: ifnull 74
      // 3b: ifeq 77
      // 3e: goto 4e
      // 41: ldc2_w 8465537008303761568
      // 44: lload 2
      // 45: pop2
      // 46: pop2
      // 47: checkcast java/lang/Throwable
      // 4a: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 4d: athrow
      // 4e: aload 1
      // 4f: ldc2_w 8453638395824208810
      // 52: lload 2
      // 53: pop2
      // 54: pop2
      // 55: getfield org/rusherhack/client/impl/Module_1C12D4.Ş Lorg/rusherhack/core/utils/Timer;
      // 58: ldc2_w 1500.0
      // 5b: ldc2_w 8454693071857076683
      // 5e: lload 2
      // 5f: pop2
      // 60: pop2
      // 61: invokevirtual org/rusherhack/core/utils/Timer.passed (D)Z
      // 64: goto 74
      // 67: ldc2_w 8465537008303761568
      // 6a: lload 2
      // 6b: pop2
      // 6c: pop2
      // 6d: checkcast java/lang/Throwable
      // 70: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 73: athrow
      // 74: ifeq 78
      // 77: return
      // 78: aload 0
      // 79: bipush 2
      // 7a: bipush 3
      // 7b: ixor
      // 7c: dup
      // 7d: dup
      // 7e: pop2
      // 7f: ldc2_w 8458688892832746948
      // 82: lload 2
      // 83: pop2
      // 84: pop2
      // 85: invokevirtual org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // 88: return
   }

   @Subscribe
   private void D(EventEntity$Remove param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_1C12D4.a J
      // 003: ldc2_w 64516131130988
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 4773539495045728285
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 011: astore 4
      // 013: aload 0
      // 014: astore 5
      // 016: aload 5
      // 018: ldc2_w 4773260156499751664
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/client/impl/Module_1C12D4.Ԧ Lorg/rusherhack/core/setting/BooleanSetting;
      // 021: ldc2_w 4772425211055135816
      // 024: lload 2
      // 025: pop2
      // 026: pop2
      // 027: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 02a: checkcast java/lang/Boolean
      // 02d: ldc2_w 4759499380628242096
      // 030: lload 2
      // 031: pop2
      // 032: pop2
      // 033: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 036: ifeq 13c
      // 039: aload 1
      // 03a: ldc2_w 4769248125261870453
      // 03d: lload 2
      // 03e: pop2
      // 03f: pop2
      // 040: invokevirtual org/rusherhack/client/api/events/world/EventEntity.getEntity ()Lnet/minecraft/class_1297;
      // 043: dup
      // 044: astore 0
      // 045: aload 4
      // 047: ifnull 071
      // 04a: instanceof net/minecraft/class_1671
      // 04d: ifeq 13c
      // 050: goto 060
      // 053: ldc2_w 4765050251765702651
      // 056: lload 2
      // 057: pop2
      // 058: pop2
      // 059: checkcast java/lang/Throwable
      // 05c: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 05f: athrow
      // 060: aload 0
      // 061: goto 071
      // 064: ldc2_w 4765050251765702651
      // 067: lload 2
      // 068: pop2
      // 069: pop2
      // 06a: checkcast java/lang/Throwable
      // 06d: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 070: athrow
      // 071: checkcast net/minecraft/class_1671
      // 074: checkcast org/rusherhack/client/api/accessors/entity/IMixinFireworkRocketEntity
      // 077: dup
      // 078: astore 0
      // 079: ldc2_w 4768298595322032742
      // 07c: lload 2
      // 07d: pop2
      // 07e: pop2
      // 07f: invokeinterface org/rusherhack/client/api/accessors/entity/IMixinFireworkRocketEntity.getAttachedEntity ()Lnet/minecraft/class_1309; 1
      // 084: aload 4
      // 086: ifnull 0b8
      // 089: ifnull 13c
      // 08c: goto 09c
      // 08f: ldc2_w 4765050251765702651
      // 092: lload 2
      // 093: pop2
      // 094: pop2
      // 095: checkcast java/lang/Throwable
      // 098: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 09b: athrow
      // 09c: aload 0
      // 09d: ldc2_w 4768298595322032742
      // 0a0: lload 2
      // 0a1: pop2
      // 0a2: pop2
      // 0a3: invokeinterface org/rusherhack/client/api/accessors/entity/IMixinFireworkRocketEntity.getAttachedEntity ()Lnet/minecraft/class_1309; 1
      // 0a8: goto 0b8
      // 0ab: ldc2_w 4765050251765702651
      // 0ae: lload 2
      // 0af: pop2
      // 0b0: pop2
      // 0b1: checkcast java/lang/Throwable
      // 0b4: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0b7: athrow
      // 0b8: ldc2_w 4780172397411378036
      // 0bb: lload 2
      // 0bc: pop2
      // 0bd: pop2
      // 0be: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0c1: ldc2_w 4769000206581397416
      // 0c4: lload 2
      // 0c5: pop2
      // 0c6: pop2
      // 0c7: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0ca: ldc2_w 4769465030156959744
      // 0cd: lload 2
      // 0ce: pop2
      // 0cf: pop2
      // 0d0: invokevirtual net/minecraft/class_1297.equals (Ljava/lang/Object;)Z
      // 0d3: aload 4
      // 0d5: ifnull 106
      // 0d8: ifeq 13c
      // 0db: goto 0eb
      // 0de: ldc2_w 4765050251765702651
      // 0e1: lload 2
      // 0e2: pop2
      // 0e3: pop2
      // 0e4: checkcast java/lang/Throwable
      // 0e7: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0ea: athrow
      // 0eb: aload 5
      // 0ed: ldc2_w 4765568889594147377
      // 0f0: lload 2
      // 0f1: pop2
      // 0f2: pop2
      // 0f3: getfield org/rusherhack/client/impl/Module_1C12D4.Ɇ I
      // 0f6: goto 106
      // 0f9: ldc2_w 4765050251765702651
      // 0fc: lload 2
      // 0fd: pop2
      // 0fe: pop2
      // 0ff: checkcast java/lang/Throwable
      // 102: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 105: athrow
      // 106: bipush -1
      // 107: bipush 1
      // 108: dup
      // 109: pop2
      // 10a: if_icmpeq 13c
      // 10d: aload 1
      // 10e: aload 5
      // 110: bipush 3
      // 111: bipush 1
      // 112: ishr
      // 113: dup
      // 114: dup_x2
      // 115: dup
      // 116: pop2
      // 117: ldc2_w 4771782947897986955
      // 11a: lload 2
      // 11b: pop2
      // 11c: pop2
      // 11d: putfield org/rusherhack/client/impl/Module_1C12D4.ϗ Z
      // 120: bipush 1
      // 121: dup
      // 122: pop2
      // 123: ldc2_w 4771623457184660127
      // 126: lload 2
      // 127: pop2
      // 128: pop2
      // 129: invokevirtual org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // 12c: goto 13c
      // 12f: ldc2_w 4765050251765702651
      // 132: lload 2
      // 133: pop2
      // 134: pop2
      // 135: checkcast java/lang/Throwable
      // 138: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 13b: athrow
      // 13c: return
   }

   @Subscribe
   private void Ԡ(EventPlayerUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_1C12D4.a J
      // 003: ldc2_w 64990833899251
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 4224382324612722818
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
      // 018: ldc2_w 4230807676919665493
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/client/impl/Module_1C12D4.í Lorg/rusherhack/core/setting/BooleanSetting;
      // 021: ldc2_w 4225518598787572951
      // 024: lload 2
      // 025: pop2
      // 026: pop2
      // 027: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 02a: checkcast java/lang/Boolean
      // 02d: ldc2_w 4220474072406738479
      // 030: lload 2
      // 031: pop2
      // 032: pop2
      // 033: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 036: aload 4
      // 038: ifnull 059
      // 03b: ifne 04f
      // 03e: goto 04e
      // 041: ldc2_w 4233342158865966948
      // 044: lload 2
      // 045: pop2
      // 046: pop2
      // 047: checkcast java/lang/Throwable
      // 04a: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 04d: athrow
      // 04e: return
      // 04f: aload 1
      // 050: ldc2_w 4225313588483168022
      // 053: lload 2
      // 054: pop2
      // 055: pop2
      // 056: getfield org/rusherhack/client/impl/Module_1C12D4.ӌ I
      // 059: bipush -1
      // 05a: bipush 1
      // 05b: dup
      // 05c: pop2
      // 05d: aload 4
      // 05f: ifnull 0a5
      // 062: if_icmpne 076
      // 065: goto 075
      // 068: ldc2_w 4233342158865966948
      // 06b: lload 2
      // 06c: pop2
      // 06d: pop2
      // 06e: checkcast java/lang/Throwable
      // 071: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 074: athrow
      // 075: return
      // 076: aload 1
      // 077: aload 4
      // 079: ifnull 158
      // 07c: ldc2_w 4225313588483168022
      // 07f: lload 2
      // 080: pop2
      // 081: pop2
      // 082: getfield org/rusherhack/client/impl/Module_1C12D4.ӌ I
      // 085: sipush 6431
      // 088: ldc2_w 6638909981892760089
      // 08b: lload 2
      // 08c: lxor
      // 08d: invokedynamic y (IJ)I bsm=org/rusherhack/client/impl/Module_1C12D4.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 092: bipush 1
      // 093: dup
      // 094: pop2
      // 095: goto 0a5
      // 098: ldc2_w 4233342158865966948
      // 09b: lload 2
      // 09c: pop2
      // 09d: pop2
      // 09e: checkcast java/lang/Throwable
      // 0a1: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0a4: athrow
      // 0a5: if_icmplt 12e
      // 0a8: aload 1
      // 0a9: aload 4
      // 0ab: ifnull 158
      // 0ae: goto 0be
      // 0b1: ldc2_w 4233342158865966948
      // 0b4: lload 2
      // 0b5: pop2
      // 0b6: pop2
      // 0b7: checkcast java/lang/Throwable
      // 0ba: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0bd: athrow
      // 0be: ldc2_w 4225313588483168022
      // 0c1: lload 2
      // 0c2: pop2
      // 0c3: pop2
      // 0c4: getfield org/rusherhack/client/impl/Module_1C12D4.ӌ I
      // 0c7: sipush 13116
      // 0ca: ldc2_w 6352742119953135675
      // 0cd: lload 2
      // 0ce: lxor
      // 0cf: invokedynamic y (IJ)I bsm=org/rusherhack/client/impl/Module_1C12D4.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d4: bipush 1
      // 0d5: dup
      // 0d6: pop2
      // 0d7: if_icmpgt 12e
      // 0da: goto 0ea
      // 0dd: ldc2_w 4233342158865966948
      // 0e0: lload 2
      // 0e1: pop2
      // 0e2: pop2
      // 0e3: checkcast java/lang/Throwable
      // 0e6: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0e9: athrow
      // 0ea: sipush 14212
      // 0ed: ldc2_w 6598327782330825866
      // 0f0: lload 2
      // 0f1: lxor
      // 0f2: invokedynamic y (IJ)I bsm=org/rusherhack/client/impl/Module_1C12D4.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f7: bipush 1
      // 0f8: dup
      // 0f9: pop2
      // 0fa: aload 1
      // 0fb: ldc2_w 4225313588483168022
      // 0fe: lload 2
      // 0ff: pop2
      // 100: pop2
      // 101: getfield org/rusherhack/client/impl/Module_1C12D4.ӌ I
      // 104: sipush 6431
      // 107: ldc2_w 6638909981892760089
      // 10a: lload 2
      // 10b: lxor
      // 10c: invokedynamic y (IJ)I bsm=org/rusherhack/client/impl/Module_1C12D4.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 111: bipush 1
      // 112: dup
      // 113: pop2
      // 114: isub
      // 115: ldc2_w 4223962164717707373
      // 118: lload 2
      // 119: pop2
      // 11a: pop2
      // 11b: invokestatic org/rusherhack/client/api/utils/InventoryUtils.swapSlots (II)V
      // 11e: goto 12e
      // 121: ldc2_w 4233342158865966948
      // 124: lload 2
      // 125: pop2
      // 126: pop2
      // 127: checkcast java/lang/Throwable
      // 12a: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 12d: athrow
      // 12e: aload 1
      // 12f: dup
      // 130: ldc2_w 4231918018018250728
      // 133: lload 2
      // 134: pop2
      // 135: pop2
      // 136: getfield org/rusherhack/client/impl/Module_1C12D4.Ԏ Lorg/rusherhack/core/setting/NumberSetting;
      // 139: ldc2_w 4225518598787572951
      // 13c: lload 2
      // 13d: pop2
      // 13e: pop2
      // 13f: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 142: checkcast java/lang/Integer
      // 145: ldc2_w 4229979139865406010
      // 148: lload 2
      // 149: pop2
      // 14a: pop2
      // 14b: invokevirtual java/lang/Integer.intValue ()I
      // 14e: ldc2_w 4224270784554892547
      // 151: lload 2
      // 152: pop2
      // 153: pop2
      // 154: putfield org/rusherhack/client/impl/Module_1C12D4.Ӊ I
      // 157: aload 1
      // 158: bipush -1
      // 159: bipush 1
      // 15a: dup
      // 15b: pop2
      // 15c: ldc2_w 4225313588483168022
      // 15f: lload 2
      // 160: pop2
      // 161: pop2
      // 162: putfield org/rusherhack/client/impl/Module_1C12D4.ӌ I
      // 165: return
   }

   @Subscribe
   private void Β(EventRender3D param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_1C12D4.a J
      // 03: ldc2_w 95846424664012
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 1990425453746442685
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 1
      // 18: ldc2_w 1984316237064434282
      // 1b: lload 2
      // 1c: pop2
      // 1d: pop2
      // 1e: getfield org/rusherhack/client/impl/Module_1C12D4.í Lorg/rusherhack/core/setting/BooleanSetting;
      // 21: ldc2_w 1989292473528288744
      // 24: lload 2
      // 25: pop2
      // 26: pop2
      // 27: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2a: checkcast java/lang/Boolean
      // 2d: ldc2_w 1994337066749912848
      // 30: lload 2
      // 31: pop2
      // 32: pop2
      // 33: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 36: aload 4
      // 38: ifnull a0
      // 3b: ifeq da
      // 3e: goto 4e
      // 41: ldc2_w 1981784443235141211
      // 44: lload 2
      // 45: pop2
      // 46: pop2
      // 47: checkcast java/lang/Throwable
      // 4a: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 4d: athrow
      // 4e: ldc2_w 2015071656218294996
      // 51: lload 2
      // 52: pop2
      // 53: pop2
      // 54: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 57: ldc2_w 1985676136817896968
      // 5a: lload 2
      // 5b: pop2
      // 5c: pop2
      // 5d: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 60: aload 4
      // 62: ifnull c5
      // 65: goto 75
      // 68: ldc2_w 1981784443235141211
      // 6b: lload 2
      // 6c: pop2
      // 6d: pop2
      // 6e: checkcast java/lang/Throwable
      // 71: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 74: athrow
      // 75: ldc2_w 2015188289452071778
      // 78: lload 2
      // 79: pop2
      // 7a: pop2
      // 7b: invokevirtual net/minecraft/class_1297.method_18376 ()Lnet/minecraft/class_4050;
      // 7e: ldc2_w 1993661276677602475
      // 81: lload 2
      // 82: pop2
      // 83: pop2
      // 84: getstatic net/minecraft/class_4050.field_18077 Lnet/minecraft/class_4050;
      // 87: ldc2_w 2015006016283847376
      // 8a: lload 2
      // 8b: pop2
      // 8c: pop2
      // 8d: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 90: goto a0
      // 93: ldc2_w 1981784443235141211
      // 96: lload 2
      // 97: pop2
      // 98: pop2
      // 99: checkcast java/lang/Throwable
      // 9c: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 9f: athrow
      // a0: ifeq da
      // a3: ldc2_w 2015071656218294996
      // a6: lload 2
      // a7: pop2
      // a8: pop2
      // a9: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // ac: ldc2_w 1985676136817896968
      // af: lload 2
      // b0: pop2
      // b1: pop2
      // b2: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // b5: goto c5
      // b8: ldc2_w 1981784443235141211
      // bb: lload 2
      // bc: pop2
      // bd: pop2
      // be: checkcast java/lang/Throwable
      // c1: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // c4: athrow
      // c5: ldc2_w 1989088659643538853
      // c8: lload 2
      // c9: pop2
      // ca: pop2
      // cb: getstatic net/minecraft/class_4050.field_18076 Lnet/minecraft/class_4050;
      // ce: ldc2_w 1985502953435733926
      // d1: lload 2
      // d2: pop2
      // d3: pop2
      // d4: checkcast net/minecraft/class_4050
      // d7: invokevirtual net/minecraft/class_1297.method_18380 (Lnet/minecraft/class_4050;)V
      // da: return
   }

   private void ş(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_1C12D4.a J
      // 003: ldc2_w 37286367172850
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -3125181872372441469
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 011: astore 4
      // 013: aload 0
      // 014: astore 6
      // 016: iload 1
      // 017: sipush 16952
      // 01a: ldc2_w 553363166559463225
      // 01d: lload 2
      // 01e: lxor
      // 01f: invokedynamic y (IJ)I bsm=org/rusherhack/client/impl/Module_1C12D4.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 024: bipush 1
      // 025: dup
      // 026: pop2
      // 027: aload 4
      // 029: ifnull 10e
      // 02c: if_icmpge 10c
      // 02f: goto 03f
      // 032: ldc2_w -3116842025301915291
      // 035: lload 2
      // 036: pop2
      // 037: pop2
      // 038: checkcast java/lang/Throwable
      // 03b: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 03e: athrow
      // 03f: aload 6
      // 041: ldc2_w -3120528910286845118
      // 044: lload 2
      // 045: pop2
      // 046: pop2
      // 047: getfield org/rusherhack/client/impl/Module_1C12D4.Á Lorg/rusherhack/core/setting/BooleanSetting;
      // 04a: ldc2_w -3124068546167911722
      // 04d: lload 2
      // 04e: pop2
      // 04f: pop2
      // 050: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 053: checkcast java/lang/Boolean
      // 056: ldc2_w -3129095483617302482
      // 059: lload 2
      // 05a: pop2
      // 05b: pop2
      // 05c: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 05f: aload 4
      // 061: ifnull 088
      // 064: goto 074
      // 067: ldc2_w -3116842025301915291
      // 06a: lload 2
      // 06b: pop2
      // 06c: pop2
      // 06d: checkcast java/lang/Throwable
      // 070: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 073: athrow
      // 074: ifeq 0a4
      // 077: goto 087
      // 07a: ldc2_w -3116842025301915291
      // 07d: lload 2
      // 07e: pop2
      // 07f: pop2
      // 080: checkcast java/lang/Throwable
      // 083: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 086: athrow
      // 087: iload 1
      // 088: bipush -1
      // 089: bipush 1
      // 08a: dup
      // 08b: pop2
      // 08c: aload 4
      // 08e: ifnull 0bb
      // 091: if_icmpne 0a5
      // 094: goto 0a4
      // 097: ldc2_w -3116842025301915291
      // 09a: lload 2
      // 09b: pop2
      // 09c: pop2
      // 09d: checkcast java/lang/Throwable
      // 0a0: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0a3: athrow
      // 0a4: return
      // 0a5: ldc2_w -3122300061199467312
      // 0a8: lload 2
      // 0a9: pop2
      // 0aa: pop2
      // 0ab: getstatic net/minecraft/class_1802.field_8162 Lnet/minecraft/class_1792;
      // 0ae: ldc2_w -3122228657809614907
      // 0b1: lload 2
      // 0b2: pop2
      // 0b3: pop2
      // 0b4: checkcast net/minecraft/class_1792
      // 0b7: invokestatic org/rusherhack/client/api/utils/InventoryUtils.findItemHotbar (Lnet/minecraft/class_1792;)I
      // 0ba: dup
      // 0bb: istore 0
      // 0bc: bipush -1
      // 0bd: bipush 1
      // 0be: dup
      // 0bf: pop2
      // 0c0: aload 4
      // 0c2: ifnull 107
      // 0c5: if_icmpne 0e9
      // 0c8: goto 0d8
      // 0cb: ldc2_w -3116842025301915291
      // 0ce: lload 2
      // 0cf: pop2
      // 0d0: pop2
      // 0d1: checkcast java/lang/Throwable
      // 0d4: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0d7: athrow
      // 0d8: sipush 5231
      // 0db: ldc2_w 7507093449464492385
      // 0de: lload 2
      // 0df: lxor
      // 0e0: invokedynamic y (IJ)I bsm=org/rusherhack/client/impl/Module_1C12D4.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e5: bipush 1
      // 0e6: dup
      // 0e7: pop2
      // 0e8: istore 0
      // 0e9: iload 1
      // 0ea: iload 0
      // 0eb: ldc2_w -3125606137684390292
      // 0ee: lload 2
      // 0ef: pop2
      // 0f0: pop2
      // 0f1: invokestatic org/rusherhack/client/api/utils/InventoryUtils.swapSlots (II)V
      // 0f4: iload 0
      // 0f5: sipush 6431
      // 0f8: ldc2_w 6638938647833459736
      // 0fb: lload 2
      // 0fc: lxor
      // 0fd: invokedynamic y (IJ)I bsm=org/rusherhack/client/impl/Module_1C12D4.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102: bipush 1
      // 103: dup
      // 104: pop2
      // 105: iadd
      // 106: dup
      // 107: istore 5
      // 109: goto 110
      // 10c: iload 1
      // 10d: dup
      // 10e: istore 5
      // 110: sipush 14274
      // 113: ldc2_w 227176488753861313
      // 116: lload 2
      // 117: lxor
      // 118: invokedynamic y (IJ)I bsm=org/rusherhack/client/impl/Module_1C12D4.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11d: bipush 1
      // 11e: dup
      // 11f: pop2
      // 120: if_icmpge 13c
      // 123: ldc2_w -3127916853324212241
      // 126: lload 2
      // 127: pop2
      // 128: pop2
      // 129: getstatic net/minecraft/class_1268.field_5808 Lnet/minecraft/class_1268;
      // 12c: goto 145
      // 12f: ldc2_w -3116842025301915291
      // 132: lload 2
      // 133: pop2
      // 134: pop2
      // 135: checkcast java/lang/Throwable
      // 138: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 13b: athrow
      // 13c: ldc2_w -3118465298517437663
      // 13f: lload 2
      // 140: pop2
      // 141: pop2
      // 142: getstatic net/minecraft/class_1268.field_5810 Lnet/minecraft/class_1268;
      // 145: astore 0
      // 146: aload 4
      // 148: ifnull 24b
      // 14b: aload 0
      // 14c: ldc2_w -3127916853324212241
      // 14f: lload 2
      // 150: pop2
      // 151: pop2
      // 152: getstatic net/minecraft/class_1268.field_5808 Lnet/minecraft/class_1268;
      // 155: if_acmpne 1b4
      // 158: goto 168
      // 15b: ldc2_w -3116842025301915291
      // 15e: lload 2
      // 15f: pop2
      // 160: pop2
      // 161: checkcast java/lang/Throwable
      // 164: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 167: athrow
      // 168: iload 5
      // 16a: sipush 6431
      // 16d: ldc2_w 6638938647833459736
      // 170: lload 2
      // 171: lxor
      // 172: invokedynamic y (IJ)I bsm=org/rusherhack/client/impl/Module_1C12D4.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 177: bipush 1
      // 178: dup
      // 179: pop2
      // 17a: isub
      // 17b: ldc2_w -3129461773742183955
      // 17e: lload 2
      // 17f: pop2
      // 180: pop2
      // 181: invokestatic org/rusherhack/client/api/utils/InventoryUtils.setHotbarSlot (I)V
      // 184: ldc2_w -3114082753215547926
      // 187: lload 2
      // 188: pop2
      // 189: pop2
      // 18a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 18d: ldc2_w -3124218365966267348
      // 190: lload 2
      // 191: pop2
      // 192: pop2
      // 193: getfield net/minecraft/class_310.field_1761 Lnet/minecraft/class_636;
      // 196: checkcast org/rusherhack/client/api/accessors/client/IMixinMultiPlayerGameMode
      // 199: ldc2_w -3117745181848564799
      // 19c: lload 2
      // 19d: pop2
      // 19e: pop2
      // 19f: invokeinterface org/rusherhack/client/api/accessors/client/IMixinMultiPlayerGameMode.invokeEnsureHasSentCarriedItem ()V 1
      // 1a4: goto 1b4
      // 1a7: ldc2_w -3116842025301915291
      // 1aa: lload 2
      // 1ab: pop2
      // 1ac: pop2
      // 1ad: checkcast java/lang/Throwable
      // 1b0: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1b3: athrow
      // 1b4: ldc2_w -3114082753215547926
      // 1b7: lload 2
      // 1b8: pop2
      // 1b9: pop2
      // 1ba: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1bd: ldc2_w -3123411392405398658
      // 1c0: lload 2
      // 1c1: pop2
      // 1c2: pop2
      // 1c3: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 1c6: checkcast org/rusherhack/client/api/accessors/world/IMixinClientLevel
      // 1c9: ldc2_w -3123019874462058886
      // 1cc: lload 2
      // 1cd: pop2
      // 1ce: pop2
      // 1cf: invokeinterface org/rusherhack/client/api/accessors/world/IMixinClientLevel.invokeGetBlockStatePredictionHandler ()Lnet/minecraft/class_7202; 1
      // 1d4: dup
      // 1d5: ldc2_w -3119445361619879389
      // 1d8: lload 2
      // 1d9: pop2
      // 1da: pop2
      // 1db: invokevirtual net/minecraft/class_7202.method_41937 ()Lnet/minecraft/class_7202;
      // 1de: ldc2_w -3129810115812358306
      // 1e1: lload 2
      // 1e2: pop2
      // 1e3: pop2
      // 1e4: invokevirtual net/minecraft/class_7202.method_41942 ()I
      // 1e7: istore 5
      // 1e9: ldc2_w -3117988470983367954
      // 1ec: lload 2
      // 1ed: pop2
      // 1ee: pop2
      // 1ef: invokevirtual net/minecraft/class_7202.close ()V
      // 1f2: ldc2_w -3114082753215547926
      // 1f5: lload 2
      // 1f6: pop2
      // 1f7: pop2
      // 1f8: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1fb: ldc2_w -3120713961977945802
      // 1fe: lload 2
      // 1ff: pop2
      // 200: pop2
      // 201: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 204: ldc2_w -3113813823477612737
      // 207: lload 2
      // 208: pop2
      // 209: pop2
      // 20a: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 20d: new net/minecraft/class_2886
      // 210: dup
      // 211: aload 0
      // 212: iload 5
      // 214: ldc2_w -3113172854821946992
      // 217: lload 2
      // 218: pop2
      // 219: pop2
      // 21a: invokestatic org/rusherhack/client/api/RusherHackAPI.getServerState ()Lorg/rusherhack/client/api/system/IServerState;
      // 21d: ldc2_w -3118986565213769616
      // 220: lload 2
      // 221: pop2
      // 222: pop2
      // 223: invokeinterface org/rusherhack/client/api/system/IServerState.getPlayerYaw ()F 1
      // 228: ldc2_w -3113172854821946992
      // 22b: lload 2
      // 22c: pop2
      // 22d: pop2
      // 22e: invokestatic org/rusherhack/client/api/RusherHackAPI.getServerState ()Lorg/rusherhack/client/api/system/IServerState;
      // 231: ldc2_w -3119655529510407402
      // 234: lload 2
      // 235: pop2
      // 236: pop2
      // 237: invokeinterface org/rusherhack/client/api/system/IServerState.getPlayerPitch ()F 1
      // 23c: invokespecial net/minecraft/class_2886.<init> (Lnet/minecraft/class_1268;IFF)V
      // 23f: ldc2_w -3118186428010532105
      // 242: lload 2
      // 243: pop2
      // 244: pop2
      // 245: checkcast net/minecraft/class_2596
      // 248: invokevirtual net/minecraft/class_8673.method_52787 (Lnet/minecraft/class_2596;)V
      // 24b: iload 1
      // 24c: sipush 6431
      // 24f: ldc2_w 6638938647833459736
      // 252: lload 2
      // 253: lxor
      // 254: invokedynamic y (IJ)I bsm=org/rusherhack/client/impl/Module_1C12D4.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 259: bipush 1
      // 25a: dup
      // 25b: pop2
      // 25c: aload 4
      // 25e: ifnull 28e
      // 261: if_icmpge 297
      // 264: goto 274
      // 267: ldc2_w -3116842025301915291
      // 26a: lload 2
      // 26b: pop2
      // 26c: pop2
      // 26d: checkcast java/lang/Throwable
      // 270: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 273: athrow
      // 274: iload 1
      // 275: ldc2_w -3121134432645266375
      // 278: lload 2
      // 279: pop2
      // 27a: pop2
      // 27b: invokestatic org/rusherhack/client/api/utils/InventoryUtils.getSelectedHotbarSlot ()I
      // 27e: goto 28e
      // 281: ldc2_w -3116842025301915291
      // 284: lload 2
      // 285: pop2
      // 286: pop2
      // 287: checkcast java/lang/Throwable
      // 28a: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 28d: athrow
      // 28e: ldc2_w -3125606137684390292
      // 291: lload 2
      // 292: pop2
      // 293: pop2
      // 294: invokestatic org/rusherhack/client/api/utils/InventoryUtils.swapSlots (II)V
      // 297: return
   }

   @Subscribe
   private void ǡ(EventMove param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_1C12D4.a J
      // 003: ldc2_w 47415429372450
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 6228783208905350227
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 011: astore 4
      // 013: aload 0
      // 014: astore 5
      // 016: aload 5
      // 018: aload 4
      // 01a: ifnull 17a
      // 01d: ldc2_w 6227964476690142253
      // 020: lload 2
      // 021: pop2
      // 022: pop2
      // 023: getfield org/rusherhack/client/impl/Module_1C12D4.ə Lorg/rusherhack/core/setting/BooleanSetting;
      // 026: ldc2_w 6229919483357054982
      // 029: lload 2
      // 02a: pop2
      // 02b: pop2
      // 02c: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 02f: checkcast java/lang/Boolean
      // 032: ldc2_w 6215867757453290238
      // 035: lload 2
      // 036: pop2
      // 037: pop2
      // 038: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 03b: ifeq 16d
      // 03e: goto 04e
      // 041: ldc2_w 6228137744206810037
      // 044: lload 2
      // 045: pop2
      // 046: pop2
      // 047: checkcast java/lang/Throwable
      // 04a: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 04d: athrow
      // 04e: ldc2_w 6203854492070459194
      // 051: lload 2
      // 052: pop2
      // 053: pop2
      // 054: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 057: ldc2_w 6224244998352364518
      // 05a: lload 2
      // 05b: pop2
      // 05c: pop2
      // 05d: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 060: ldc2_w 6230012465104728427
      // 063: lload 2
      // 064: pop2
      // 065: pop2
      // 066: invokevirtual net/minecraft/class_1309.method_6128 ()Z
      // 069: aload 4
      // 06b: ifnull 09a
      // 06e: goto 07e
      // 071: ldc2_w 6228137744206810037
      // 074: lload 2
      // 075: pop2
      // 076: pop2
      // 077: checkcast java/lang/Throwable
      // 07a: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 07d: athrow
      // 07e: ifeq 16d
      // 081: goto 091
      // 084: ldc2_w 6228137744206810037
      // 087: lload 2
      // 088: pop2
      // 089: pop2
      // 08a: checkcast java/lang/Throwable
      // 08d: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 090: athrow
      // 091: ldc2_w 6228419542584801843
      // 094: lload 2
      // 095: pop2
      // 096: pop2
      // 097: invokestatic org/rusherhack/client/impl/Module_1C12D4.ʦ ()Z
      // 09a: ifeq 16d
      // 09d: aload 1
      // 09e: dup
      // 09f: ldc2_w 6227130330048568872
      // 0a2: lload 2
      // 0a3: pop2
      // 0a4: pop2
      // 0a5: invokevirtual org/rusherhack/client/api/events/player/EventMove.getMotion ()Lnet/minecraft/class_243;
      // 0a8: dup
      // 0a9: astore 0
      // 0aa: ldc2_w 6227195636464499916
      // 0ad: lload 2
      // 0ae: pop2
      // 0af: pop2
      // 0b0: getfield net/minecraft/class_243.field_1352 D
      // 0b3: aload 5
      // 0b5: ldc2_w 6228388517628726205
      // 0b8: lload 2
      // 0b9: pop2
      // 0ba: pop2
      // 0bb: getfield org/rusherhack/client/impl/Module_1C12D4.Ц D
      // 0be: dmul
      // 0bf: aload 0
      // 0c0: ldc2_w 6215657057983652093
      // 0c3: lload 2
      // 0c4: pop2
      // 0c5: pop2
      // 0c6: getfield net/minecraft/class_243.field_1351 D
      // 0c9: aload 5
      // 0cb: ldc2_w 6228388517628726205
      // 0ce: lload 2
      // 0cf: pop2
      // 0d0: pop2
      // 0d1: getfield org/rusherhack/client/impl/Module_1C12D4.Ц D
      // 0d4: dmul
      // 0d5: aload 0
      // 0d6: ldc2_w 6231979508668787576
      // 0d9: lload 2
      // 0da: pop2
      // 0db: pop2
      // 0dc: getfield net/minecraft/class_243.field_1350 D
      // 0df: aload 5
      // 0e1: ldc2_w 6228388517628726205
      // 0e4: lload 2
      // 0e5: pop2
      // 0e6: pop2
      // 0e7: getfield org/rusherhack/client/impl/Module_1C12D4.Ц D
      // 0ea: dmul
      // 0eb: ldc2_w 6204591120960270739
      // 0ee: lload 2
      // 0ef: pop2
      // 0f0: pop2
      // 0f1: invokevirtual org/rusherhack/client/api/events/player/EventMove.setMotion (DDD)V
      // 0f4: aload 5
      // 0f6: ldc2_w 6228388517628726205
      // 0f9: lload 2
      // 0fa: pop2
      // 0fb: pop2
      // 0fc: getfield org/rusherhack/client/impl/Module_1C12D4.Ц D
      // 0ff: aload 5
      // 101: dup_x2
      // 102: ldc2_w 6230648129857062612
      // 105: lload 2
      // 106: pop2
      // 107: pop2
      // 108: getfield org/rusherhack/client/impl/Module_1C12D4.ͽ Lorg/rusherhack/core/setting/NumberSetting;
      // 10b: ldc2_w 6229919483357054982
      // 10e: lload 2
      // 10f: pop2
      // 110: pop2
      // 111: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 114: checkcast java/lang/Double
      // 117: ldc2_w 6230237505124360911
      // 11a: lload 2
      // 11b: pop2
      // 11c: pop2
      // 11d: invokevirtual java/lang/Double.doubleValue ()D
      // 120: ldc2_w 20.0
      // 123: ddiv
      // 124: dadd
      // 125: aload 5
      // 127: ldc2_w 6227695644409276809
      // 12a: lload 2
      // 12b: pop2
      // 12c: pop2
      // 12d: getfield org/rusherhack/client/impl/Module_1C12D4.Ƣ Lorg/rusherhack/core/setting/NumberSetting;
      // 130: ldc2_w 6229919483357054982
      // 133: lload 2
      // 134: pop2
      // 135: pop2
      // 136: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 139: checkcast java/lang/Double
      // 13c: ldc2_w 6230237505124360911
      // 13f: lload 2
      // 140: pop2
      // 141: pop2
      // 142: invokevirtual java/lang/Double.doubleValue ()D
      // 145: ldc2_w 6230126707909602336
      // 148: lload 2
      // 149: pop2
      // 14a: pop2
      // 14b: invokestatic java/lang/Math.min (DD)D
      // 14e: ldc2_w 6228388517628726205
      // 151: lload 2
      // 152: pop2
      // 153: pop2
      // 154: putfield org/rusherhack/client/impl/Module_1C12D4.Ц D
      // 157: aload 5
      // 159: aload 1
      // 15a: ldc2_w 6227130330048568872
      // 15d: lload 2
      // 15e: pop2
      // 15f: pop2
      // 160: invokevirtual org/rusherhack/client/api/events/player/EventMove.getMotion ()Lnet/minecraft/class_243;
      // 163: ldc2_w 6231059286253336526
      // 166: lload 2
      // 167: pop2
      // 168: pop2
      // 169: putfield org/rusherhack/client/impl/Module_1C12D4.ό Lnet/minecraft/class_243;
      // 16c: return
      // 16d: aload 5
      // 16f: dup
      // 170: dconst_1
      // 171: ldc2_w 6228388517628726205
      // 174: lload 2
      // 175: pop2
      // 176: pop2
      // 177: putfield org/rusherhack/client/impl/Module_1C12D4.Ц D
      // 17a: ldc2_w 6231059286253336526
      // 17d: lload 2
      // 17e: pop2
      // 17f: pop2
      // 180: getfield org/rusherhack/client/impl/Module_1C12D4.ό Lnet/minecraft/class_243;
      // 183: ifnull 1e2
      // 186: aconst_null
      // 187: aload 1
      // 188: aload 5
      // 18a: dup_x2
      // 18b: ldc2_w 6231059286253336526
      // 18e: lload 2
      // 18f: pop2
      // 190: pop2
      // 191: getfield org/rusherhack/client/impl/Module_1C12D4.ό Lnet/minecraft/class_243;
      // 194: ldc2_w 6226621085446071910
      // 197: lload 2
      // 198: pop2
      // 199: pop2
      // 19a: checkcast net/minecraft/class_243
      // 19d: invokevirtual org/rusherhack/client/api/events/player/EventMove.setMotion (Lnet/minecraft/class_243;)V
      // 1a0: ldc2_w 6203854492070459194
      // 1a3: lload 2
      // 1a4: pop2
      // 1a5: pop2
      // 1a6: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1a9: ldc2_w 6224244998352364518
      // 1ac: lload 2
      // 1ad: pop2
      // 1ae: pop2
      // 1af: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 1b2: aload 5
      // 1b4: ldc2_w 6231059286253336526
      // 1b7: lload 2
      // 1b8: pop2
      // 1b9: pop2
      // 1ba: getfield org/rusherhack/client/impl/Module_1C12D4.ό Lnet/minecraft/class_243;
      // 1bd: ldc2_w 6232226199414888881
      // 1c0: lload 2
      // 1c1: pop2
      // 1c2: pop2
      // 1c3: checkcast net/minecraft/class_243
      // 1c6: invokevirtual net/minecraft/class_1297.method_18799 (Lnet/minecraft/class_243;)V
      // 1c9: ldc2_w 6231059286253336526
      // 1cc: lload 2
      // 1cd: pop2
      // 1ce: pop2
      // 1cf: putfield org/rusherhack/client/impl/Module_1C12D4.ό Lnet/minecraft/class_243;
      // 1d2: goto 1e2
      // 1d5: ldc2_w 6228137744206810037
      // 1d8: lload 2
      // 1d9: pop2
      // 1da: pop2
      // 1db: checkcast java/lang/Throwable
      // 1de: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1e1: athrow
      // 1e2: return
   }

   @Subscribe(
      stage = Stage.ALL
   )
   private void Ϸ(EventUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_1C12D4.a J
      // 003: ldc2_w 74386714644835
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -7120052558443817198
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Ű.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 0
      // 018: ldc2_w -7123766181268414331
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: invokevirtual org/rusherhack/client/api/events/client/EventUpdate.getStage ()Lorg/rusherhack/core/event/stage/Stage;
      // 021: ldc2_w -7133610981170717693
      // 024: lload 2
      // 025: pop2
      // 026: pop2
      // 027: getstatic org/rusherhack/core/event/stage/Stage.PRE Lorg/rusherhack/core/event/stage/Stage;
      // 02a: ldc2_w -7121085128871744902
      // 02d: lload 2
      // 02e: pop2
      // 02f: pop2
      // 030: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 033: aload 4
      // 035: ifnull 1ce
      // 038: ifeq 1b2
      // 03b: goto 048
      // 03e: ldc2_w -7120293265491459852
      // 041: lload 2
      // 042: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_1C12D4.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 047: athrow
      // 048: bipush 5
      // 049: bipush 2
      // 04a: ishr
      // 04b: aload 1
      // 04c: dup_x1
      // 04d: dup_x2
      // 04e: bipush -1
      // 04f: bipush 1
      // 050: dup
      // 051: pop2
      // 052: ldc2_w -7119297184557092730
      // 055: lload 2
      // 056: invokedynamic H (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/Module_1C12D4.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05b: bipush 1
      // 05c: dup
      // 05d: pop2
      // 05e: ldc2_w -7116106113484524281
      // 061: lload 2
      // 062: invokedynamic H (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/Module_1C12D4.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 067: aload 4
      // 069: ifnull 1af
      // 06c: goto 079
      // 06f: ldc2_w -7120293265491459852
      // 072: lload 2
      // 073: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_1C12D4.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 078: athrow
      // 079: ldc2_w -7124586376656823632
      // 07c: lload 2
      // 07d: invokedynamic y (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_1C12D4.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: ldc2_w -7118934838254992569
      // 085: lload 2
      // 086: pop2
      // 087: pop2
      // 088: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 08b: checkcast java/lang/Boolean
      // 08e: ldc2_w -7133039411583884865
      // 091: lload 2
      // 092: pop2
      // 093: pop2
      // 094: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 097: ifeq 19e
      // 09a: goto 0a7
      // 09d: ldc2_w -7120293265491459852
      // 0a0: lload 2
      // 0a1: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_1C12D4.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a6: athrow
      // 0a7: aload 1
      // 0a8: dup
      // 0a9: ldc2_w -7132697024611674115
      // 0ac: lload 2
      // 0ad: invokedynamic y (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_1C12D4.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b2: dup_x1
      // 0b3: bipush 3
      // 0b4: bipush 5
      // 0b5: iand
      // 0b6: dup
      // 0b7: dup
      // 0b8: pop2
      // 0b9: iadd
      // 0ba: ldc2_w -7132697024611674115
      // 0bd: lload 2
      // 0be: invokedynamic H (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/Module_1C12D4.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c3: aload 4
      // 0c5: ifnull 13e
      // 0c8: goto 0d5
      // 0cb: ldc2_w -7120293265491459852
      // 0ce: lload 2
      // 0cf: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_1C12D4.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d4: athrow
      // 0d5: aload 1
      // 0d6: ldc2_w -7116343797176445879
      // 0d9: lload 2
      // 0da: invokedynamic y (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/Module_1C12D4.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0df: ldc2_w -7118934838254992569
      // 0e2: lload 2
      // 0e3: pop2
      // 0e4: pop2
      // 0e5: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0e8: checkcast java/lang/Integer
      // 0eb: ldc2_w -7123675218855342678
      // 0ee: lload 2
      // 0ef: pop2
      // 0f0: pop2
      // 0f1: invokevirtual java/lang/Integer.intValue ()I
      // 0f4: if_icmpge 122
      // 0f7: goto 104
      // 0fa: ldc2_w -7120293265491459852
      // 0fd: lload 2
      // 0fe: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_1C12D4.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 103: athrow
      // 104: aload 1
      // 105: dup
      // 106: bipush 5
      // 107: bipush 2
      // 108: ishr
      // 109: dup
      // 10a: dup
      // 10b: pop2
      // 10c: ldc2_w -7132784411176529474
      // 10f: lload 2
      // 110: invokedynamic H (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/Module_1C12D4.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 115: goto 1ef
      // 118: ldc2_w -7120293265491459852
      // 11b: lload 2
      // 11c: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_1C12D4.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 121: athrow
      // 122: aload 1
      // 123: aload 4
      // 125: ifnull 19b
      // 128: ldc2_w -7129225311801648493
      // 12b: lload 2
      // 12c: invokedynamic y (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_1C12D4.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 131: goto 13e
      // 134: ldc2_w -7120293265491459852
      // 137: lload 2
      // 138: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_1C12D4.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13d: athrow
      // 13e: ifle 17a
      // 141: bipush 2
      // 142: bipush 5
      // 143: iand
      // 144: aload 1
      // 145: dup_x1
      // 146: dup_x2
      // 147: dup
      // 148: ldc2_w -7129225311801648493
      // 14b: lload 2
      // 14c: invokedynamic y (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_1C12D4.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 151: bipush 3
      // 152: bipush 1
      // 153: ishr
      // 154: dup
      // 155: dup
      // 156: pop2
      // 157: isub
      // 158: ldc2_w -7129225311801648493
      // 15b: lload 2
      // 15c: invokedynamic H (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/Module_1C12D4.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 161: bipush 1
      // 162: dup
      // 163: pop2
      // 164: ldc2_w -7132784411176529474
      // 167: lload 2
      // 168: invokedynamic H (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/Module_1C12D4.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16d: goto 1ef
      // 170: ldc2_w -7120293265491459852
      // 173: lload 2
      // 174: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_1C12D4.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 179: athrow
      // 17a: aload 1
      // 17b: bipush 3
      // 17c: bipush 1
      // 17d: ishr
      // 17e: aload 1
      // 17f: dup_x1
      // 180: bipush 3
      // 181: bipush 2
      // 182: ishr
      // 183: bipush 1
      // 184: dup
      // 185: pop2
      // 186: ldc2_w -7132697024611674115
      // 189: lload 2
      // 18a: invokedynamic H (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/Module_1C12D4.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18f: bipush 1
      // 190: dup
      // 191: pop2
      // 192: ldc2_w -7132784411176529474
      // 195: lload 2
      // 196: invokedynamic H (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/Module_1C12D4.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19b: goto 1ef
      // 19e: aload 1
      // 19f: dup
      // 1a0: bipush 3
      // 1a1: bipush 5
      // 1a2: iand
      // 1a3: dup
      // 1a4: dup
      // 1a5: pop2
      // 1a6: ldc2_w -7132784411176529474
      // 1a9: lload 2
      // 1aa: invokedynamic H (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/Module_1C12D4.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1af: goto 1ef
      // 1b2: aload 0
      // 1b3: ldc2_w -7123766181268414331
      // 1b6: lload 2
      // 1b7: pop2
      // 1b8: pop2
      // 1b9: invokevirtual org/rusherhack/client/api/events/client/EventUpdate.getStage ()Lorg/rusherhack/core/event/stage/Stage;
      // 1bc: ldc2_w -7131514443363204634
      // 1bf: lload 2
      // 1c0: pop2
      // 1c1: pop2
      // 1c2: getstatic org/rusherhack/core/event/stage/Stage.POST Lorg/rusherhack/core/event/stage/Stage;
      // 1c5: ldc2_w -7121085128871744902
      // 1c8: lload 2
      // 1c9: pop2
      // 1ca: pop2
      // 1cb: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 1ce: ifeq 1ee
      // 1d1: aload 1
      // 1d2: bipush 5
      // 1d3: bipush 3
      // 1d4: ishr
      // 1d5: bipush 1
      // 1d6: dup
      // 1d7: pop2
      // 1d8: ldc2_w -7116106113484524281
      // 1db: lload 2
      // 1dc: invokedynamic H (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/Module_1C12D4.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e1: goto 1ee
      // 1e4: ldc2_w -7120293265491459852
      // 1e7: lload 2
      // 1e8: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_1C12D4.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ed: athrow
      // 1ee: aload 1
      // 1ef: ldc2_w -7122828091568130875
      // 1f2: lload 2
      // 1f3: invokedynamic y (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_1C12D4.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f8: ldc2_w -7118934838254992569
      // 1fb: lload 2
      // 1fc: pop2
      // 1fd: pop2
      // 1fe: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 201: checkcast java/lang/Boolean
      // 204: ldc2_w -7133039411583884865
      // 207: lload 2
      // 208: pop2
      // 209: pop2
      // 20a: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 20d: aload 4
      // 20f: ifnull 24b
      // 212: ifeq 260
      // 215: goto 222
      // 218: ldc2_w -7120293265491459852
      // 21b: lload 2
      // 21c: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_1C12D4.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 221: athrow
      // 222: aload 0
      // 223: ldc2_w -7123766181268414331
      // 226: lload 2
      // 227: pop2
      // 228: pop2
      // 229: invokevirtual org/rusherhack/client/api/events/client/EventUpdate.getStage ()Lorg/rusherhack/core/event/stage/Stage;
      // 22c: ldc2_w -7121483222876607779
      // 22f: lload 2
      // 230: pop2
      // 231: pop2
      // 232: getstatic org/rusherhack/core/event/stage/Stage.ON Lorg/rusherhack/core/event/stage/Stage;
      // 235: ldc2_w -7121085128871744902
      // 238: lload 2
      // 239: pop2
      // 23a: pop2
      // 23b: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 23e: goto 24b
      // 241: ldc2_w -7120293265491459852
      // 244: lload 2
      // 245: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_1C12D4.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24a: athrow
      // 24b: aload 4
      // 24d: ifnull 273
      // 250: ifne 261
      // 253: goto 260
      // 256: ldc2_w -7120293265491459852
      // 259: lload 2
      // 25a: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_1C12D4.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25f: athrow
      // 260: return
      // 261: ldc2_w -7121451895026048819
      // 264: lload 2
      // 265: pop2
      // 266: pop2
      // 267: getstatic org/rusherhack/client/impl/Ű.ӊ Lorg/rusherhack/client/impl/Ű;
      // 26a: ldc2_w -7119847773735200993
      // 26d: lload 2
      // 26e: pop2
      // 26f: pop2
      // 270: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 273: aload 4
      // 275: ifnull 370
      // 278: ifeq 343
      // 27b: goto 288
      // 27e: ldc2_w -7120293265491459852
      // 281: lload 2
      // 282: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_1C12D4.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 287: athrow
      // 288: ldc2_w -7121451895026048819
      // 28b: lload 2
      // 28c: pop2
      // 28d: pop2
      // 28e: getstatic org/rusherhack/client/impl/Ű.ӊ Lorg/rusherhack/client/impl/Ű;
      // 291: ldc2_w -7116259199446195471
      // 294: lload 2
      // 295: pop2
      // 296: pop2
      // 297: getfield org/rusherhack/client/impl/Ű.ŝ Lorg/rusherhack/core/setting/EnumSetting;
      // 29a: ldc2_w -7118934838254992569
      // 29d: lload 2
      // 29e: pop2
      // 29f: pop2
      // 2a0: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2a3: checkcast org/rusherhack/client/impl/Enum_99D23D
      // 2a6: ldc2_w -7116840096441744264
      // 2a9: lload 2
      // 2aa: pop2
      // 2ab: pop2
      // 2ac: getstatic org/rusherhack/client/impl/ǖ.PACKET Lorg/rusherhack/client/impl/ǖ;
      // 2af: ldc2_w -7122593190605986540
      // 2b2: lload 2
      // 2b3: pop2
      // 2b4: pop2
      // 2b5: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 2b8: aload 4
      // 2ba: ifnull 32d
      // 2bd: goto 2ca
      // 2c0: ldc2_w -7120293265491459852
      // 2c3: lload 2
      // 2c4: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_1C12D4.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c9: athrow
      // 2ca: ifeq 30e
      // 2cd: goto 2da
      // 2d0: ldc2_w -7120293265491459852
      // 2d3: lload 2
      // 2d4: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_1C12D4.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d9: athrow
      // 2da: ldc2_w -7121451895026048819
      // 2dd: lload 2
      // 2de: pop2
      // 2df: pop2
      // 2e0: getstatic org/rusherhack/client/impl/Ű.ӊ Lorg/rusherhack/client/impl/Ű;
      // 2e3: ldc2_w -7121897104766610847
      // 2e6: lload 2
      // 2e7: pop2
      // 2e8: pop2
      // 2e9: getfield org/rusherhack/client/impl/Ű.Ʃ I
      // 2ec: aload 4
      // 2ee: ifnull 32d
      // 2f1: goto 2fe
      // 2f4: ldc2_w -7120293265491459852
      // 2f7: lload 2
      // 2f8: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_1C12D4.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fd: athrow
      // 2fe: ifgt 342
      // 301: goto 30e
      // 304: ldc2_w -7120293265491459852
      // 307: lload 2
      // 308: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_1C12D4.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30d: athrow
      // 30e: ldc2_w -7121451895026048819
      // 311: lload 2
      // 312: pop2
      // 313: pop2
      // 314: getstatic org/rusherhack/client/impl/Ű.ӊ Lorg/rusherhack/client/impl/Ű;
      // 317: ldc2_w -7121275050565327290
      // 31a: lload 2
      // 31b: pop2
      // 31c: pop2
      // 31d: getfield org/rusherhack/client/impl/Ű.ĩ Z
      // 320: goto 32d
      // 323: ldc2_w -7120293265491459852
      // 326: lload 2
      // 327: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_1C12D4.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32c: athrow
      // 32d: aload 4
      // 32f: ifnull 370
      // 332: ifeq 343
      // 335: goto 342
      // 338: ldc2_w -7120293265491459852
      // 33b: lload 2
      // 33c: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_1C12D4.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 341: athrow
      // 342: return
      // 343: ldc2_w -7108390559161320325
      // 346: lload 2
      // 347: pop2
      // 348: pop2
      // 349: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 34c: ldc2_w -7124240093511178073
      // 34f: lload 2
      // 350: invokedynamic y (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_1C12D4.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 355: ldc2_w -7123964308588245556
      // 358: lload 2
      // 359: pop2
      // 35a: pop2
      // 35b: getstatic net/minecraft/class_1304.field_6174 Lnet/minecraft/class_1304;
      // 35e: ldc2_w -7132635537435499117
      // 361: lload 2
      // 362: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=org/rusherhack/client/impl/Module_1C12D4.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 367: ldc2_w -7120184096983066640
      // 36a: lload 2
      // 36b: invokedynamic ß (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_1C12D4.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 370: aload 4
      // 372: ifnull 3a3
      // 375: ifeq 386
      // 378: goto 385
      // 37b: ldc2_w -7120293265491459852
      // 37e: lload 2
      // 37f: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_1C12D4.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 384: athrow
      // 385: return
      // 386: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, org/rusherhack/client/api/utils/ItemUtils.isGlideable (Lnet/minecraft/class_1799;)Z, (Lnet/minecraft/class_1799;)Z ]
      // 38b: bipush 1
      // 38c: dup
      // 38d: pop2
      // 38e: bipush 3
      // 38f: bipush 3
      // 390: ixor
      // 391: bipush 3
      // 392: bipush 5
      // 393: iand
      // 394: dup_x1
      // 395: dup
      // 396: pop2
      // 397: ldc2_w -7117736461116705240
      // 39a: lload 2
      // 39b: pop2
      // 39c: pop2
      // 39d: checkcast java/util/function/Predicate
      // 3a0: invokestatic org/rusherhack/client/api/utils/InventoryUtils.findItem (Ljava/util/function/Predicate;ZZ)I
      // 3a3: istore 0
      // 3a4: aload 1
      // 3a5: ldc2_w -7132784411176529474
      // 3a8: lload 2
      // 3a9: invokedynamic y (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_1C12D4.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ae: aload 4
      // 3b0: ifnull 3d8
      // 3b3: ifne 3c4
      // 3b6: goto 3c3
      // 3b9: ldc2_w -7120293265491459852
      // 3bc: lload 2
      // 3bd: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_1C12D4.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c2: athrow
      // 3c3: return
      // 3c4: aload 1
      // 3c5: ldc2_w -7122524422482215324
      // 3c8: lload 2
      // 3c9: pop2
      // 3ca: pop2
      // 3cb: invokestatic java/lang/System.currentTimeMillis ()J
      // 3ce: ldc2_w -7123043773807068524
      // 3d1: lload 2
      // 3d2: invokedynamic H (Ljava/lang/Object;JJJ)V bsm=org/rusherhack/client/impl/Module_1C12D4.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d7: iload 0
      // 3d8: sipush 6431
      // 3db: ldc2_w 6638971915960710537
      // 3de: lload 2
      // 3df: lxor
      // 3e0: invokedynamic y (IJ)I bsm=org/rusherhack/client/impl/Module_1C12D4.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e5: bipush 1
      // 3e6: dup
      // 3e7: pop2
      // 3e8: aload 4
      // 3ea: ifnull 41b
      // 3ed: if_icmplt 54f
      // 3f0: goto 3fd
      // 3f3: ldc2_w -7120293265491459852
      // 3f6: lload 2
      // 3f7: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_1C12D4.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3fc: athrow
      // 3fd: iload 0
      // 3fe: sipush 4351
      // 401: ldc2_w 4060140461075037294
      // 404: lload 2
      // 405: lxor
      // 406: invokedynamic y (IJ)I bsm=org/rusherhack/client/impl/Module_1C12D4.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40b: bipush 1
      // 40c: dup
      // 40d: pop2
      // 40e: goto 41b
      // 411: ldc2_w -7120293265491459852
      // 414: lload 2
      // 415: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_1C12D4.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41a: athrow
      // 41b: aload 4
      // 41d: ifnull 45f
      // 420: if_icmpgt 54f
      // 423: goto 430
      // 426: ldc2_w -7120293265491459852
      // 429: lload 2
      // 42a: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_1C12D4.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42f: athrow
      // 430: sipush 25162
      // 433: ldc2_w 1764249284060384985
      // 436: lload 2
      // 437: lxor
      // 438: invokedynamic y (IJ)I bsm=org/rusherhack/client/impl/Module_1C12D4.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43d: bipush 1
      // 43e: dup
      // 43f: pop2
      // 440: iload 0
      // 441: sipush 6431
      // 444: ldc2_w 6638971915960710537
      // 447: lload 2
      // 448: lxor
      // 449: invokedynamic y (IJ)I bsm=org/rusherhack/client/impl/Module_1C12D4.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44e: bipush 1
      // 44f: dup
      // 450: pop2
      // 451: isub
      // 452: goto 45f
      // 455: ldc2_w -7120293265491459852
      // 458: lload 2
      // 459: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_1C12D4.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45e: athrow
      // 45f: ldc2_w -7129480192739588099
      // 462: lload 2
      // 463: pop2
      // 464: pop2
      // 465: invokestatic org/rusherhack/client/api/utils/InventoryUtils.swapSlots (II)V
      // 468: aload 1
      // 469: dup
      // 46a: iload 0
      // 46b: ldc2_w -7119297184557092730
      // 46e: lload 2
      // 46f: invokedynamic H (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/Module_1C12D4.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 474: ldc2_w -7108390559161320325
      // 477: lload 2
      // 478: pop2
      // 479: pop2
      // 47a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 47d: ldc2_w -7124240093511178073
      // 480: lload 2
      // 481: invokedynamic y (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_1C12D4.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 486: ldc2_w -7108685044005062994
      // 489: lload 2
      // 48a: invokedynamic y (Ljava/lang/Object;JJ)Lnet/minecraft/class_634; bsm=org/rusherhack/client/impl/Module_1C12D4.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48f: new net/minecraft/class_2848
      // 492: dup
      // 493: ldc2_w -7108390559161320325
      // 496: lload 2
      // 497: pop2
      // 498: pop2
      // 499: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 49c: ldc2_w -7124240093511178073
      // 49f: lload 2
      // 4a0: invokedynamic y (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_1C12D4.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a5: ldc2_w -7132229821339951664
      // 4a8: lload 2
      // 4a9: pop2
      // 4aa: pop2
      // 4ab: getstatic net/minecraft/class_2848$class_2849.field_12982 Lnet/minecraft/class_2848$class_2849;
      // 4ae: invokespecial net/minecraft/class_2848.<init> (Lnet/minecraft/class_1297;Lnet/minecraft/class_2848$class_2849;)V
      // 4b1: ldc2_w -7122271595977720986
      // 4b4: lload 2
      // 4b5: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_1C12D4.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ba: aload 4
      // 4bc: ifnull 545
      // 4bf: ldc2_w -7116724023535937914
      // 4c2: lload 2
      // 4c3: invokedynamic y (Ljava/lang/Object;JJ)Lnet/minecraft/class_1268; bsm=org/rusherhack/client/impl/Module_1C12D4.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c8: ifnull 54f
      // 4cb: goto 4d8
      // 4ce: ldc2_w -7120293265491459852
      // 4d1: lload 2
      // 4d2: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_1C12D4.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d7: athrow
      // 4d8: ldc2_w -7108390559161320325
      // 4db: lload 2
      // 4dc: pop2
      // 4dd: pop2
      // 4de: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 4e1: ldc2_w -7124240093511178073
      // 4e4: lload 2
      // 4e5: invokedynamic y (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_1C12D4.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ea: ldc2_w -7108685044005062994
      // 4ed: lload 2
      // 4ee: invokedynamic y (Ljava/lang/Object;JJ)Lnet/minecraft/class_634; bsm=org/rusherhack/client/impl/Module_1C12D4.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f3: new net/minecraft/class_2886
      // 4f6: dup
      // 4f7: aload 1
      // 4f8: ldc2_w -7116724023535937914
      // 4fb: lload 2
      // 4fc: invokedynamic y (Ljava/lang/Object;JJ)Lnet/minecraft/class_1268; bsm=org/rusherhack/client/impl/Module_1C12D4.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 501: bipush 2
      // 502: bipush 5
      // 503: iand
      // 504: bipush 1
      // 505: dup
      // 506: pop2
      // 507: ldc2_w -7123582421471523523
      // 50a: lload 2
      // 50b: pop2
      // 50c: pop2
      // 50d: getstatic org/rusherhack/client/impl/ȿ.ѣ Lorg/rusherhack/client/impl/ȿ;
      // 510: ldc2_w -7116535085538875835
      // 513: lload 2
      // 514: invokedynamic ß (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/Module_1C12D4.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 519: ldc2_w -7123582421471523523
      // 51c: lload 2
      // 51d: pop2
      // 51e: pop2
      // 51f: getstatic org/rusherhack/client/impl/ȿ.ѣ Lorg/rusherhack/client/impl/ȿ;
      // 522: ldc2_w -7131737090566800468
      // 525: lload 2
      // 526: invokedynamic ß (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/Module_1C12D4.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52b: invokespecial net/minecraft/class_2886.<init> (Lnet/minecraft/class_1268;IFF)V
      // 52e: ldc2_w -7122271595977720986
      // 531: lload 2
      // 532: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_1C12D4.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 537: aload 1
      // 538: goto 545
      // 53b: ldc2_w -7120293265491459852
      // 53e: lload 2
      // 53f: invokedynamic K (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_1C12D4.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 544: athrow
      // 545: aconst_null
      // 546: ldc2_w -7116724023535937914
      // 549: lload 2
      // 54a: invokedynamic H (Ljava/lang/Object;Lnet/minecraft/class_1268;JJ)V bsm=org/rusherhack/client/impl/Module_1C12D4.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54f: return
   }

   @Subscribe
   private void ħ(EventPacket$Send param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_1C12D4.a J
      // 003: ldc2_w 111279948472187
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -3231232156992333558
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
      // 018: ldc2_w -3230953080540765209
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/client/impl/Module_1C12D4.Ԧ Lorg/rusherhack/core/setting/BooleanSetting;
      // 021: ldc2_w -3230117868476052129
      // 024: lload 2
      // 025: pop2
      // 026: pop2
      // 027: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 02a: checkcast java/lang/Boolean
      // 02d: ldc2_w -3235136078787563609
      // 030: lload 2
      // 031: pop2
      // 032: pop2
      // 033: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 036: aload 4
      // 038: ifnull 0d7
      // 03b: ifeq 0a3
      // 03e: goto 04e
      // 041: ldc2_w -3226965003802652948
      // 044: lload 2
      // 045: pop2
      // 046: pop2
      // 047: checkcast java/lang/Throwable
      // 04a: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 04d: athrow
      // 04e: aload 0
      // 04f: ldc2_w -3229909353706157251
      // 052: lload 2
      // 053: pop2
      // 054: pop2
      // 055: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 058: instanceof net/minecraft/class_6374
      // 05b: aload 4
      // 05d: ifnull 0d7
      // 060: goto 070
      // 063: ldc2_w -3226965003802652948
      // 066: lload 2
      // 067: pop2
      // 068: pop2
      // 069: checkcast java/lang/Throwable
      // 06c: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 06f: athrow
      // 070: ifeq 0a3
      // 073: goto 083
      // 076: ldc2_w -3226965003802652948
      // 079: lload 2
      // 07a: pop2
      // 07b: pop2
      // 07c: checkcast java/lang/Throwable
      // 07f: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 082: athrow
      // 083: aload 1
      // 084: bipush 3
      // 085: bipush 5
      // 086: iand
      // 087: dup
      // 088: dup
      // 089: pop2
      // 08a: ldc2_w -3226187765739117336
      // 08d: lload 2
      // 08e: pop2
      // 08f: pop2
      // 090: putfield org/rusherhack/client/impl/Module_1C12D4.ū Z
      // 093: goto 0a3
      // 096: ldc2_w -3226965003802652948
      // 099: lload 2
      // 09a: pop2
      // 09b: pop2
      // 09c: checkcast java/lang/Throwable
      // 09f: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0a2: athrow
      // 0a3: aload 1
      // 0a4: aload 4
      // 0a6: ifnull 0db
      // 0a9: ldc2_w -3224991831136191779
      // 0ac: lload 2
      // 0ad: pop2
      // 0ae: pop2
      // 0af: getfield org/rusherhack/client/impl/Module_1C12D4.í Lorg/rusherhack/core/setting/BooleanSetting;
      // 0b2: ldc2_w -3230117868476052129
      // 0b5: lload 2
      // 0b6: pop2
      // 0b7: pop2
      // 0b8: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0bb: checkcast java/lang/Boolean
      // 0be: ldc2_w -3235136078787563609
      // 0c1: lload 2
      // 0c2: pop2
      // 0c3: pop2
      // 0c4: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0c7: goto 0d7
      // 0ca: ldc2_w -3226965003802652948
      // 0cd: lload 2
      // 0ce: pop2
      // 0cf: pop2
      // 0d0: checkcast java/lang/Throwable
      // 0d3: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0d6: athrow
      // 0d7: ifeq 189
      // 0da: aload 1
      // 0db: ldc2_w -3232327077615527778
      // 0de: lload 2
      // 0df: pop2
      // 0e0: pop2
      // 0e1: getfield org/rusherhack/client/impl/Module_1C12D4.ƫ Lnet/minecraft/class_1268;
      // 0e4: ifnonnull 189
      // 0e7: aload 0
      // 0e8: ldc2_w -3229909353706157251
      // 0eb: lload 2
      // 0ec: pop2
      // 0ed: pop2
      // 0ee: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 0f1: dup
      // 0f2: astore 5
      // 0f4: aload 4
      // 0f6: ifnull 121
      // 0f9: instanceof net/minecraft/class_2886
      // 0fc: ifeq 189
      // 0ff: goto 10f
      // 102: ldc2_w -3226965003802652948
      // 105: lload 2
      // 106: pop2
      // 107: pop2
      // 108: checkcast java/lang/Throwable
      // 10b: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 10e: athrow
      // 10f: aload 5
      // 111: goto 121
      // 114: ldc2_w -3226965003802652948
      // 117: lload 2
      // 118: pop2
      // 119: pop2
      // 11a: checkcast java/lang/Throwable
      // 11d: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 120: athrow
      // 121: checkcast net/minecraft/class_2886
      // 124: astore 0
      // 125: ldc2_w -3224072794194202013
      // 128: lload 2
      // 129: pop2
      // 12a: pop2
      // 12b: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 12e: ldc2_w -3226341003068381505
      // 131: lload 2
      // 132: pop2
      // 133: pop2
      // 134: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 137: aload 0
      // 138: ldc2_w -3224636395693472961
      // 13b: lload 2
      // 13c: pop2
      // 13d: pop2
      // 13e: invokevirtual net/minecraft/class_2886.method_12551 ()Lnet/minecraft/class_1268;
      // 141: ldc2_w -3226862977983780198
      // 144: lload 2
      // 145: pop2
      // 146: pop2
      // 147: checkcast net/minecraft/class_1268
      // 14a: invokevirtual net/minecraft/class_1309.method_5998 (Lnet/minecraft/class_1268;)Lnet/minecraft/class_1799;
      // 14d: ldc2_w -3224847690038505494
      // 150: lload 2
      // 151: pop2
      // 152: pop2
      // 153: getstatic net/minecraft/class_1802.field_8639 Lnet/minecraft/class_1792;
      // 156: ldc2_w -3225598447835200631
      // 159: lload 2
      // 15a: pop2
      // 15b: pop2
      // 15c: checkcast net/minecraft/class_1792
      // 15f: invokevirtual net/minecraft/class_1799.method_31574 (Lnet/minecraft/class_1792;)Z
      // 162: ifeq 189
      // 165: aload 1
      // 166: aload 0
      // 167: ldc2_w -3224636395693472961
      // 16a: lload 2
      // 16b: pop2
      // 16c: pop2
      // 16d: invokevirtual net/minecraft/class_2886.method_12551 ()Lnet/minecraft/class_1268;
      // 170: ldc2_w -3232327077615527778
      // 173: lload 2
      // 174: pop2
      // 175: pop2
      // 176: putfield org/rusherhack/client/impl/Module_1C12D4.ƫ Lnet/minecraft/class_1268;
      // 179: goto 189
      // 17c: ldc2_w -3226965003802652948
      // 17f: lload 2
      // 180: pop2
      // 181: pop2
      // 182: checkcast java/lang/Throwable
      // 185: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 188: athrow
      // 189: return
   }

   @Subscribe(
      stage = Stage.POST,
      priority = -100
   )
   private void Ħ(EventPacket$Receive param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_1C12D4.a J
      // 03: ldc2_w 20863897743293
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -2022630023665735220
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 11: astore 4
      // 13: aload 0
      // 14: astore 5
      // 16: aload 1
      // 17: ldc2_w -2023390280591852549
      // 1a: lload 2
      // 1b: pop2
      // 1c: pop2
      // 1d: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 20: dup
      // 21: astore 0
      // 22: instanceof net/minecraft/class_2743
      // 25: aload 4
      // 27: ifnull 5a
      // 2a: ifeq c6
      // 2d: goto 3d
      // 30: ldc2_w -2021566881722008022
      // 33: lload 2
      // 34: pop2
      // 35: pop2
      // 36: checkcast java/lang/Throwable
      // 39: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 3c: athrow
      // 3d: aload 0
      // 3e: checkcast net/minecraft/class_2743
      // 41: ldc2_w -2024763631985992345
      // 44: lload 2
      // 45: pop2
      // 46: pop2
      // 47: invokevirtual net/minecraft/class_2743.method_11818 ()I
      // 4a: goto 5a
      // 4d: ldc2_w -2021566881722008022
      // 50: lload 2
      // 51: pop2
      // 52: pop2
      // 53: checkcast java/lang/Throwable
      // 56: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 59: athrow
      // 5a: aload 4
      // 5c: ifnull a7
      // 5f: ldc2_w -2051463106336947547
      // 62: lload 2
      // 63: pop2
      // 64: pop2
      // 65: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 68: ldc2_w -2017669536090761607
      // 6b: lload 2
      // 6c: pop2
      // 6d: pop2
      // 6e: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 71: ldc2_w -2023174658059121402
      // 74: lload 2
      // 75: pop2
      // 76: pop2
      // 77: invokevirtual net/minecraft/class_1297.method_5628 ()I
      // 7a: if_icmpne c6
      // 7d: goto 8d
      // 80: ldc2_w -2021566881722008022
      // 83: lload 2
      // 84: pop2
      // 85: pop2
      // 86: checkcast java/lang/Throwable
      // 89: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 8c: athrow
      // 8d: aload 1
      // 8e: ldc2_w -2021997954647411643
      // 91: lload 2
      // 92: pop2
      // 93: pop2
      // 94: invokevirtual org/rusherhack/core/event/type/EventCancellable.isCancelled ()Z
      // 97: goto a7
      // 9a: ldc2_w -2021566881722008022
      // 9d: lload 2
      // 9e: pop2
      // 9f: pop2
      // a0: checkcast java/lang/Throwable
      // a3: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // a6: athrow
      // a7: ifne c6
      // aa: aload 5
      // ac: dconst_1
      // ad: ldc2_w -2021949392562127326
      // b0: lload 2
      // b1: pop2
      // b2: pop2
      // b3: putfield org/rusherhack/client/impl/Module_1C12D4.Ц D
      // b6: goto c6
      // b9: ldc2_w -2021566881722008022
      // bc: lload 2
      // bd: pop2
      // be: pop2
      // bf: checkcast java/lang/Throwable
      // c2: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // c5: athrow
      // c6: return
   }

   @Subscribe(
      stage = Stage.ALL
   )
   private void џ(C_72D21F param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_1C12D4.a J
      // 003: ldc2_w 139199902142520
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 2047801745430795849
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
      // 018: ldc2_w 2052969264694162846
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/client/impl/Module_1C12D4.í Lorg/rusherhack/core/setting/BooleanSetting;
      // 021: ldc2_w 2048939123718423068
      // 024: lload 2
      // 025: pop2
      // 026: pop2
      // 027: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 02a: checkcast java/lang/Boolean
      // 02d: ldc2_w 2042777495369277668
      // 030: lload 2
      // 031: pop2
      // 032: pop2
      // 033: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 036: aload 4
      // 038: ifnull 061
      // 03b: ifne 04f
      // 03e: goto 04e
      // 041: ldc2_w 2050439388026700207
      // 044: lload 2
      // 045: pop2
      // 046: pop2
      // 047: checkcast java/lang/Throwable
      // 04a: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 04d: athrow
      // 04e: return
      // 04f: ldc2_w 2049340166480011670
      // 052: lload 2
      // 053: pop2
      // 054: pop2
      // 055: getstatic org/rusherhack/client/impl/Module_C7F15E.ӊ Lorg/rusherhack/client/impl/Module_C7F15E;
      // 058: ldc2_w 2047454553827432004
      // 05b: lload 2
      // 05c: pop2
      // 05d: pop2
      // 05e: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 061: aload 4
      // 063: ifnull 0b9
      // 066: ifeq 131
      // 069: goto 079
      // 06c: ldc2_w 2050439388026700207
      // 06f: lload 2
      // 070: pop2
      // 071: pop2
      // 072: checkcast java/lang/Throwable
      // 075: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 078: athrow
      // 079: ldc2_w 2049340166480011670
      // 07c: lload 2
      // 07d: pop2
      // 07e: pop2
      // 07f: getstatic org/rusherhack/client/impl/Module_C7F15E.ӊ Lorg/rusherhack/client/impl/Module_C7F15E;
      // 082: ldc2_w 2046546056840012714
      // 085: lload 2
      // 086: pop2
      // 087: pop2
      // 088: getfield org/rusherhack/client/impl/Module_C7F15E.ŝ Lorg/rusherhack/core/setting/EnumSetting;
      // 08b: ldc2_w 2048939123718423068
      // 08e: lload 2
      // 08f: pop2
      // 090: pop2
      // 091: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 094: checkcast org/rusherhack/client/impl/Enum_99D23D
      // 097: ldc2_w 2044874603257316643
      // 09a: lload 2
      // 09b: pop2
      // 09c: pop2
      // 09d: getstatic org/rusherhack/client/impl/Enum_99D23D.PACKET Lorg/rusherhack/client/impl/Enum_99D23D;
      // 0a0: ldc2_w 2052596926034732111
      // 0a3: lload 2
      // 0a4: pop2
      // 0a5: pop2
      // 0a6: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 0a9: goto 0b9
      // 0ac: ldc2_w 2050439388026700207
      // 0af: lload 2
      // 0b0: pop2
      // 0b1: pop2
      // 0b2: checkcast java/lang/Throwable
      // 0b5: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0b8: athrow
      // 0b9: aload 4
      // 0bb: ifnull 12d
      // 0be: ifeq 10b
      // 0c1: goto 0d1
      // 0c4: ldc2_w 2050439388026700207
      // 0c7: lload 2
      // 0c8: pop2
      // 0c9: pop2
      // 0ca: checkcast java/lang/Throwable
      // 0cd: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0d0: athrow
      // 0d1: ldc2_w 2049340166480011670
      // 0d4: lload 2
      // 0d5: pop2
      // 0d6: pop2
      // 0d7: getstatic org/rusherhack/client/impl/Module_C7F15E.ӊ Lorg/rusherhack/client/impl/Module_C7F15E;
      // 0da: ldc2_w 2049926646538654522
      // 0dd: lload 2
      // 0de: pop2
      // 0df: pop2
      // 0e0: getfield org/rusherhack/client/impl/Module_C7F15E.Ʃ I
      // 0e3: aload 4
      // 0e5: ifnull 12d
      // 0e8: goto 0f8
      // 0eb: ldc2_w 2050439388026700207
      // 0ee: lload 2
      // 0ef: pop2
      // 0f0: pop2
      // 0f1: checkcast java/lang/Throwable
      // 0f4: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0f7: athrow
      // 0f8: ifgt 130
      // 0fb: goto 10b
      // 0fe: ldc2_w 2050439388026700207
      // 101: lload 2
      // 102: pop2
      // 103: pop2
      // 104: checkcast java/lang/Throwable
      // 107: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 10a: athrow
      // 10b: ldc2_w 2049340166480011670
      // 10e: lload 2
      // 10f: pop2
      // 110: pop2
      // 111: getstatic org/rusherhack/client/impl/Module_C7F15E.ӊ Lorg/rusherhack/client/impl/Module_C7F15E;
      // 114: ldc2_w 2051138047561967389
      // 117: lload 2
      // 118: pop2
      // 119: pop2
      // 11a: getfield org/rusherhack/client/impl/Module_C7F15E.ĩ Z
      // 11d: goto 12d
      // 120: ldc2_w 2050439388026700207
      // 123: lload 2
      // 124: pop2
      // 125: pop2
      // 126: checkcast java/lang/Throwable
      // 129: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 12c: athrow
      // 12d: ifeq 131
      // 130: return
      // 131: aload 0
      // 132: aload 1
      // 133: ldc2_w 2046250567827682396
      // 136: lload 2
      // 137: pop2
      // 138: pop2
      // 139: getfield org/rusherhack/client/impl/Module_1C12D4.Ӱ Z
      // 13c: aload 4
      // 13e: ifnull 1e1
      // 141: ifeq 1e0
      // 144: goto 154
      // 147: ldc2_w 2050439388026700207
      // 14a: lload 2
      // 14b: pop2
      // 14c: pop2
      // 14d: checkcast java/lang/Throwable
      // 150: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 153: athrow
      // 154: aload 0
      // 155: ldc2_w 2044501209421805595
      // 158: lload 2
      // 159: pop2
      // 15a: pop2
      // 15b: invokevirtual org/rusherhack/core/event/type/Event.getStage ()Lorg/rusherhack/core/event/stage/Stage;
      // 15e: ldc2_w 2049231842783177606
      // 161: lload 2
      // 162: pop2
      // 163: pop2
      // 164: getstatic org/rusherhack/core/event/stage/Stage.ON Lorg/rusherhack/core/event/stage/Stage;
      // 167: ldc2_w 2051371971228461857
      // 16a: lload 2
      // 16b: pop2
      // 16c: pop2
      // 16d: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 170: aload 4
      // 172: ifnull 1e1
      // 175: goto 185
      // 178: ldc2_w 2050439388026700207
      // 17b: lload 2
      // 17c: pop2
      // 17d: pop2
      // 17e: checkcast java/lang/Throwable
      // 181: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 184: athrow
      // 185: ifeq 1e0
      // 188: goto 198
      // 18b: ldc2_w 2050439388026700207
      // 18e: lload 2
      // 18f: pop2
      // 190: pop2
      // 191: checkcast java/lang/Throwable
      // 194: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 197: athrow
      // 198: aload 1
      // 199: ldc2_w 2042522494214770917
      // 19c: lload 2
      // 19d: pop2
      // 19e: pop2
      // 19f: getfield org/rusherhack/client/impl/Module_1C12D4.љ Z
      // 1a2: aload 4
      // 1a4: ifnull 1e1
      // 1a7: goto 1b7
      // 1aa: ldc2_w 2050439388026700207
      // 1ad: lload 2
      // 1ae: pop2
      // 1af: pop2
      // 1b0: checkcast java/lang/Throwable
      // 1b3: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1b6: athrow
      // 1b7: ifeq 1e0
      // 1ba: goto 1ca
      // 1bd: ldc2_w 2050439388026700207
      // 1c0: lload 2
      // 1c1: pop2
      // 1c2: pop2
      // 1c3: checkcast java/lang/Throwable
      // 1c6: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1c9: athrow
      // 1ca: bipush 3
      // 1cb: bipush 1
      // 1cc: ishr
      // 1cd: dup
      // 1ce: dup
      // 1cf: pop2
      // 1d0: goto 1e4
      // 1d3: ldc2_w 2050439388026700207
      // 1d6: lload 2
      // 1d7: pop2
      // 1d8: pop2
      // 1d9: checkcast java/lang/Throwable
      // 1dc: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1df: athrow
      // 1e0: bipush 0
      // 1e1: bipush 1
      // 1e2: dup
      // 1e3: pop2
      // 1e4: ldc2_w 2043968449535543433
      // 1e7: lload 2
      // 1e8: pop2
      // 1e9: pop2
      // 1ea: invokevirtual org/rusherhack/client/impl/events/game/C_72D21F.ʦ (Z)V
      // 1ed: return
   }

   @Subscribe
   private void Ҍ(EventUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_1C12D4.a J
      // 003: ldc2_w 92529360191498
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 889859412897744507
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 011: astore 4
      // 013: aload 0
      // 014: astore 6
      // 016: aload 6
      // 018: ldc2_w 885834471713319399
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/client/impl/Module_1C12D4.ɻ Z
      // 021: aload 4
      // 023: ifnull 0b3
      // 026: ifeq 093
      // 029: goto 039
      // 02c: ldc2_w 884593937511092637
      // 02f: lload 2
      // 030: pop2
      // 031: pop2
      // 032: checkcast java/lang/Throwable
      // 035: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 038: athrow
      // 039: bipush 3
      // 03a: bipush 2
      // 03b: ishr
      // 03c: aload 6
      // 03e: dup_x1
      // 03f: bipush 3
      // 040: bipush 2
      // 041: ishr
      // 042: bipush -1
      // 043: aload 6
      // 045: dup_x1
      // 046: dup_x2
      // 047: bipush 5
      // 048: bipush 3
      // 049: ishr
      // 04a: bipush 1
      // 04b: dup
      // 04c: pop2
      // 04d: ldc2_w 891336443531133421
      // 050: lload 2
      // 051: pop2
      // 052: pop2
      // 053: putfield org/rusherhack/client/impl/Module_1C12D4.ϗ Z
      // 056: bipush 1
      // 057: dup
      // 058: pop2
      // 059: ldc2_w 884074612455390295
      // 05c: lload 2
      // 05d: pop2
      // 05e: pop2
      // 05f: putfield org/rusherhack/client/impl/Module_1C12D4.Ɇ I
      // 062: ldc2_w 887846533097868493
      // 065: lload 2
      // 066: pop2
      // 067: pop2
      // 068: invokevirtual org/rusherhack/client/impl/Module_1C12D4.ʛ ()V
      // 06b: bipush 1
      // 06c: dup
      // 06d: pop2
      // 06e: ldc2_w 890715696362493865
      // 071: lload 2
      // 072: pop2
      // 073: pop2
      // 074: putfield org/rusherhack/client/impl/Module_1C12D4.ѳ Z
      // 077: bipush 1
      // 078: dup
      // 079: pop2
      // 07a: ldc2_w 885834471713319399
      // 07d: lload 2
      // 07e: pop2
      // 07f: pop2
      // 080: putfield org/rusherhack/client/impl/Module_1C12D4.ɻ Z
      // 083: goto 093
      // 086: ldc2_w 884593937511092637
      // 089: lload 2
      // 08a: pop2
      // 08b: pop2
      // 08c: checkcast java/lang/Throwable
      // 08f: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 092: athrow
      // 093: aload 6
      // 095: ldc2_w 891550779135264906
      // 098: lload 2
      // 099: pop2
      // 09a: pop2
      // 09b: getfield org/rusherhack/client/impl/Module_1C12D4.ѱ Lorg/rusherhack/core/setting/BooleanSetting;
      // 09e: ldc2_w 890976033308545582
      // 0a1: lload 2
      // 0a2: pop2
      // 0a3: pop2
      // 0a4: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0a7: checkcast java/lang/Boolean
      // 0aa: ldc2_w 894894655923613910
      // 0ad: lload 2
      // 0ae: pop2
      // 0af: pop2
      // 0b0: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0b3: aload 4
      // 0b5: ifnull 0f2
      // 0b8: ifeq 245
      // 0bb: goto 0cb
      // 0be: ldc2_w 884593937511092637
      // 0c1: lload 2
      // 0c2: pop2
      // 0c3: pop2
      // 0c4: checkcast java/lang/Throwable
      // 0c7: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0ca: athrow
      // 0cb: aload 6
      // 0cd: ldc2_w 895177449388245655
      // 0d0: lload 2
      // 0d1: pop2
      // 0d2: pop2
      // 0d3: getfield org/rusherhack/client/impl/Module_1C12D4.Ş Lorg/rusherhack/core/utils/Timer;
      // 0d6: ldc2_w 1000.0
      // 0d9: ldc2_w 893981003741212918
      // 0dc: lload 2
      // 0dd: pop2
      // 0de: pop2
      // 0df: invokevirtual org/rusherhack/core/utils/Timer.passed (D)Z
      // 0e2: goto 0f2
      // 0e5: ldc2_w 884593937511092637
      // 0e8: lload 2
      // 0e9: pop2
      // 0ea: pop2
      // 0eb: checkcast java/lang/Throwable
      // 0ee: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0f1: athrow
      // 0f2: aload 4
      // 0f4: ifnull 113
      // 0f7: ifeq 245
      // 0fa: goto 10a
      // 0fd: ldc2_w 884593937511092637
      // 100: lload 2
      // 101: pop2
      // 102: pop2
      // 103: checkcast java/lang/Throwable
      // 106: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 109: athrow
      // 10a: ldc2_w 884875599517605915
      // 10d: lload 2
      // 10e: pop2
      // 10f: pop2
      // 110: invokestatic org/rusherhack/client/impl/Module_1C12D4.ʦ ()Z
      // 113: aload 4
      // 115: ifnull 15b
      // 118: ifne 245
      // 11b: goto 12b
      // 11e: ldc2_w 884593937511092637
      // 121: lload 2
      // 122: pop2
      // 123: pop2
      // 124: checkcast java/lang/Throwable
      // 127: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 12a: athrow
      // 12b: aload 6
      // 12d: ldc2_w 886202901898521402
      // 130: lload 2
      // 131: pop2
      // 132: pop2
      // 133: getfield org/rusherhack/client/impl/Module_1C12D4.ʐ Lorg/rusherhack/core/setting/BooleanSetting;
      // 136: ldc2_w 890976033308545582
      // 139: lload 2
      // 13a: pop2
      // 13b: pop2
      // 13c: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 13f: checkcast java/lang/Boolean
      // 142: ldc2_w 894894655923613910
      // 145: lload 2
      // 146: pop2
      // 147: pop2
      // 148: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 14b: goto 15b
      // 14e: ldc2_w 884593937511092637
      // 151: lload 2
      // 152: pop2
      // 153: pop2
      // 154: checkcast java/lang/Throwable
      // 157: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 15a: athrow
      // 15b: aload 4
      // 15d: ifnull 1e1
      // 160: ifne 1b6
      // 163: goto 173
      // 166: ldc2_w 884593937511092637
      // 169: lload 2
      // 16a: pop2
      // 16b: pop2
      // 16c: checkcast java/lang/Throwable
      // 16f: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 172: athrow
      // 173: ldc2_w 878478948137463058
      // 176: lload 2
      // 177: pop2
      // 178: pop2
      // 179: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 17c: ldc2_w 885110027121932750
      // 17f: lload 2
      // 180: invokedynamic y (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_1C12D4.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 185: ldc2_w 894092729024021783
      // 188: lload 2
      // 189: invokedynamic ß (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_1C12D4.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18e: aload 4
      // 190: ifnull 1e1
      // 193: goto 1a3
      // 196: ldc2_w 884593937511092637
      // 199: lload 2
      // 19a: pop2
      // 19b: pop2
      // 19c: checkcast java/lang/Throwable
      // 19f: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1a2: athrow
      // 1a3: ifne 245
      // 1a6: goto 1b6
      // 1a9: ldc2_w 884593937511092637
      // 1ac: lload 2
      // 1ad: pop2
      // 1ae: pop2
      // 1af: checkcast java/lang/Throwable
      // 1b2: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1b5: athrow
      // 1b6: ldc2_w 878478948137463058
      // 1b9: lload 2
      // 1ba: pop2
      // 1bb: pop2
      // 1bc: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1bf: ldc2_w 885110027121932750
      // 1c2: lload 2
      // 1c3: invokedynamic y (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_1C12D4.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c8: ldc2_w 885256587651251285
      // 1cb: lload 2
      // 1cc: invokedynamic ß (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_1C12D4.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d1: goto 1e1
      // 1d4: ldc2_w 884593937511092637
      // 1d7: lload 2
      // 1d8: pop2
      // 1d9: pop2
      // 1da: checkcast java/lang/Throwable
      // 1dd: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1e0: athrow
      // 1e1: aload 4
      // 1e3: ifnull 22d
      // 1e6: ifne 245
      // 1e9: goto 1f9
      // 1ec: ldc2_w 884593937511092637
      // 1ef: lload 2
      // 1f0: pop2
      // 1f1: pop2
      // 1f2: checkcast java/lang/Throwable
      // 1f5: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1f8: athrow
      // 1f9: ldc2_w 878478948137463058
      // 1fc: lload 2
      // 1fd: pop2
      // 1fe: pop2
      // 1ff: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 202: ldc2_w 885110027121932750
      // 205: lload 2
      // 206: invokedynamic y (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_1C12D4.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20b: ldc2_w 895497895903744433
      // 20e: lload 2
      // 20f: invokedynamic ã (JJ)Lnet/minecraft/class_6880; bsm=org/rusherhack/client/impl/Module_1C12D4.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 214: ldc2_w 887509803290390195
      // 217: lload 2
      // 218: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_1C12D4.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21d: goto 22d
      // 220: ldc2_w 884593937511092637
      // 223: lload 2
      // 224: pop2
      // 225: pop2
      // 226: checkcast java/lang/Throwable
      // 229: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 22c: athrow
      // 22d: aload 4
      // 22f: ifnull 262
      // 232: ifeq 246
      // 235: goto 245
      // 238: ldc2_w 884593937511092637
      // 23b: lload 2
      // 23c: pop2
      // 23d: pop2
      // 23e: checkcast java/lang/Throwable
      // 241: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 244: athrow
      // 245: return
      // 246: ldc2_w 886711109815226523
      // 249: lload 2
      // 24a: invokedynamic ã (JJ)Lnet/minecraft/class_1792; bsm=org/rusherhack/client/impl/Module_1C12D4.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24f: bipush 1
      // 250: dup
      // 251: pop2
      // 252: bipush 3
      // 253: bipush 1
      // 254: ishr
      // 255: dup
      // 256: dup_x1
      // 257: dup
      // 258: pop2
      // 259: ldc2_w 890268759236361934
      // 25c: lload 2
      // 25d: invokedynamic K (Ljava/lang/Object;ZZJJ)I bsm=org/rusherhack/client/impl/Module_1C12D4.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 262: dup
      // 263: istore 1
      // 264: aload 6
      // 266: ldc2_w 885470470211294138
      // 269: lload 2
      // 26a: pop2
      // 26b: pop2
      // 26c: getfield org/rusherhack/client/impl/Module_1C12D4.Á Lorg/rusherhack/core/setting/BooleanSetting;
      // 26f: ldc2_w 890976033308545582
      // 272: lload 2
      // 273: pop2
      // 274: pop2
      // 275: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 278: checkcast java/lang/Boolean
      // 27b: ldc2_w 894894655923613910
      // 27e: lload 2
      // 27f: pop2
      // 280: pop2
      // 281: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 284: aload 4
      // 286: ifnull 2bf
      // 289: ifeq 2b2
      // 28c: goto 29c
      // 28f: ldc2_w 884593937511092637
      // 292: lload 2
      // 293: pop2
      // 294: pop2
      // 295: checkcast java/lang/Throwable
      // 298: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 29b: athrow
      // 29c: bipush 3
      // 29d: bipush 2
      // 29e: ishr
      // 29f: bipush 1
      // 2a0: dup
      // 2a1: pop2
      // 2a2: goto 2c2
      // 2a5: ldc2_w 884593937511092637
      // 2a8: lload 2
      // 2a9: pop2
      // 2aa: pop2
      // 2ab: checkcast java/lang/Throwable
      // 2ae: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 2b1: athrow
      // 2b2: sipush 6431
      // 2b5: ldc2_w 6638950475116274912
      // 2b8: lload 2
      // 2b9: lxor
      // 2ba: invokedynamic y (IJ)I bsm=org/rusherhack/client/impl/Module_1C12D4.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bf: bipush 1
      // 2c0: dup
      // 2c1: pop2
      // 2c2: if_icmpge 2c6
      // 2c5: return
      // 2c6: ldc2_w 889448882763635905
      // 2c9: lload 2
      // 2ca: pop2
      // 2cb: pop2
      // 2cc: invokestatic org/rusherhack/client/api/utils/InventoryUtils.getSelectedHotbarSlot ()I
      // 2cf: istore 5
      // 2d1: ldc2_w 878478948137463058
      // 2d4: lload 2
      // 2d5: pop2
      // 2d6: pop2
      // 2d7: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2da: ldc2_w 885110027121932750
      // 2dd: lload 2
      // 2de: invokedynamic y (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_1C12D4.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e3: ldc2_w 885959757114891429
      // 2e6: lload 2
      // 2e7: pop2
      // 2e8: pop2
      // 2e9: getstatic net/minecraft/class_1304.field_6174 Lnet/minecraft/class_1304;
      // 2ec: ldc2_w 894771863732024570
      // 2ef: lload 2
      // 2f0: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_1799; bsm=org/rusherhack/client/impl/Module_1C12D4.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f5: dup
      // 2f6: astore 0
      // 2f7: ldc2_w 878548151710611033
      // 2fa: lload 2
      // 2fb: invokedynamic ã (JJ)Lnet/minecraft/class_1792; bsm=org/rusherhack/client/impl/Module_1C12D4.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 300: ldc2_w 886486060036693240
      // 303: lload 2
      // 304: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_1C12D4.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 309: dup
      // 30a: istore 7
      // 30c: aload 4
      // 30e: ifnull 36d
      // 311: ifne 36c
      // 314: goto 324
      // 317: ldc2_w 884593937511092637
      // 31a: lload 2
      // 31b: pop2
      // 31c: pop2
      // 31d: checkcast java/lang/Throwable
      // 320: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 323: athrow
      // 324: aload 0
      // 325: ldc2_w 889761960292697753
      // 328: lload 2
      // 329: invokedynamic ß (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_1C12D4.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32e: aload 4
      // 330: ifnull 36d
      // 333: goto 343
      // 336: ldc2_w 884593937511092637
      // 339: lload 2
      // 33a: pop2
      // 33b: pop2
      // 33c: checkcast java/lang/Throwable
      // 33f: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 342: athrow
      // 343: ifne 36c
      // 346: goto 356
      // 349: ldc2_w 884593937511092637
      // 34c: lload 2
      // 34d: pop2
      // 34e: pop2
      // 34f: checkcast java/lang/Throwable
      // 352: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 355: athrow
      // 356: bipush 2
      // 357: bipush 3
      // 358: ixor
      // 359: dup
      // 35a: dup
      // 35b: pop2
      // 35c: goto 370
      // 35f: ldc2_w 884593937511092637
      // 362: lload 2
      // 363: pop2
      // 364: pop2
      // 365: checkcast java/lang/Throwable
      // 368: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 36b: athrow
      // 36c: bipush 0
      // 36d: bipush 1
      // 36e: dup
      // 36f: pop2
      // 370: istore 8
      // 372: ldc2_w 878548151710611033
      // 375: lload 2
      // 376: invokedynamic ã (JJ)Lnet/minecraft/class_1792; bsm=org/rusherhack/client/impl/Module_1C12D4.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37b: bipush 1
      // 37c: dup
      // 37d: pop2
      // 37e: bipush 3
      // 37f: bipush 5
      // 380: iand
      // 381: dup
      // 382: dup_x1
      // 383: dup
      // 384: pop2
      // 385: ldc2_w 890268759236361934
      // 388: lload 2
      // 389: invokedynamic K (Ljava/lang/Object;ZZJJ)I bsm=org/rusherhack/client/impl/Module_1C12D4.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38e: istore 0
      // 38f: iload 7
      // 391: aload 4
      // 393: ifnull 48f
      // 396: ifne 428
      // 399: goto 3a9
      // 39c: ldc2_w 884593937511092637
      // 39f: lload 2
      // 3a0: pop2
      // 3a1: pop2
      // 3a2: checkcast java/lang/Throwable
      // 3a5: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 3a8: athrow
      // 3a9: iload 0
      // 3aa: aload 6
      // 3ac: ldc2_w 885470470211294138
      // 3af: lload 2
      // 3b0: pop2
      // 3b1: pop2
      // 3b2: getfield org/rusherhack/client/impl/Module_1C12D4.Á Lorg/rusherhack/core/setting/BooleanSetting;
      // 3b5: ldc2_w 890976033308545582
      // 3b8: lload 2
      // 3b9: pop2
      // 3ba: pop2
      // 3bb: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 3be: checkcast java/lang/Boolean
      // 3c1: ldc2_w 894894655923613910
      // 3c4: lload 2
      // 3c5: pop2
      // 3c6: pop2
      // 3c7: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 3ca: aload 4
      // 3cc: ifnull 415
      // 3cf: goto 3df
      // 3d2: ldc2_w 884593937511092637
      // 3d5: lload 2
      // 3d6: pop2
      // 3d7: pop2
      // 3d8: checkcast java/lang/Throwable
      // 3db: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 3de: athrow
      // 3df: ifeq 408
      // 3e2: goto 3f2
      // 3e5: ldc2_w 884593937511092637
      // 3e8: lload 2
      // 3e9: pop2
      // 3ea: pop2
      // 3eb: checkcast java/lang/Throwable
      // 3ee: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 3f1: athrow
      // 3f2: bipush 3
      // 3f3: bipush 2
      // 3f4: ishr
      // 3f5: bipush 1
      // 3f6: dup
      // 3f7: pop2
      // 3f8: goto 418
      // 3fb: ldc2_w 884593937511092637
      // 3fe: lload 2
      // 3ff: pop2
      // 400: pop2
      // 401: checkcast java/lang/Throwable
      // 404: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 407: athrow
      // 408: sipush 6431
      // 40b: ldc2_w 6638950475116274912
      // 40e: lload 2
      // 40f: lxor
      // 410: invokedynamic y (IJ)I bsm=org/rusherhack/client/impl/Module_1C12D4.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 415: bipush 1
      // 416: dup
      // 417: pop2
      // 418: if_icmpge 41c
      // 41b: return
      // 41c: aload 6
      // 41e: iload 0
      // 41f: ldc2_w 886953618967080150
      // 422: lload 2
      // 423: pop2
      // 424: pop2
      // 425: invokevirtual org/rusherhack/client/impl/Module_1C12D4.ş (I)V
      // 428: ldc2_w 878478948137463058
      // 42b: lload 2
      // 42c: pop2
      // 42d: pop2
      // 42e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 431: ldc2_w 885110027121932750
      // 434: lload 2
      // 435: invokedynamic y (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_1C12D4.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43a: ldc2_w 878755108419315655
      // 43d: lload 2
      // 43e: invokedynamic y (Ljava/lang/Object;JJ)Lnet/minecraft/class_634; bsm=org/rusherhack/client/impl/Module_1C12D4.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 443: new net/minecraft/class_2848
      // 446: dup
      // 447: ldc2_w 878478948137463058
      // 44a: lload 2
      // 44b: pop2
      // 44c: pop2
      // 44d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 450: ldc2_w 885110027121932750
      // 453: lload 2
      // 454: invokedynamic y (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_1C12D4.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 459: ldc2_w 895140196700589241
      // 45c: lload 2
      // 45d: pop2
      // 45e: pop2
      // 45f: getstatic net/minecraft/class_2848$class_2849.field_12982 Lnet/minecraft/class_2848$class_2849;
      // 462: invokespecial net/minecraft/class_2848.<init> (Lnet/minecraft/class_1297;Lnet/minecraft/class_2848$class_2849;)V
      // 465: ldc2_w 883141174858230287
      // 468: lload 2
      // 469: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_1C12D4.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46e: iload 8
      // 470: aload 6
      // 472: dup
      // 473: iload 1
      // 474: ldc2_w 886953618967080150
      // 477: lload 2
      // 478: pop2
      // 479: pop2
      // 47a: invokevirtual org/rusherhack/client/impl/Module_1C12D4.ş (I)V
      // 47d: ldc2_w 895177449388245655
      // 480: lload 2
      // 481: pop2
      // 482: pop2
      // 483: getfield org/rusherhack/client/impl/Module_1C12D4.Ş Lorg/rusherhack/core/utils/Timer;
      // 486: ldc2_w 888467206882877095
      // 489: lload 2
      // 48a: pop2
      // 48b: pop2
      // 48c: invokevirtual org/rusherhack/core/utils/Timer.reset ()V
      // 48f: aload 4
      // 491: ifnull 4c5
      // 494: ifeq 4c3
      // 497: goto 4a7
      // 49a: ldc2_w 884593937511092637
      // 49d: lload 2
      // 49e: pop2
      // 49f: pop2
      // 4a0: checkcast java/lang/Throwable
      // 4a3: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 4a6: athrow
      // 4a7: aload 6
      // 4a9: iload 0
      // 4aa: ldc2_w 886953618967080150
      // 4ad: lload 2
      // 4ae: pop2
      // 4af: pop2
      // 4b0: invokevirtual org/rusherhack/client/impl/Module_1C12D4.ş (I)V
      // 4b3: goto 4c3
      // 4b6: ldc2_w 884593937511092637
      // 4b9: lload 2
      // 4ba: pop2
      // 4bb: pop2
      // 4bc: checkcast java/lang/Throwable
      // 4bf: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 4c2: athrow
      // 4c3: iload 5
      // 4c5: ldc2_w 894420643756388629
      // 4c8: lload 2
      // 4c9: pop2
      // 4ca: pop2
      // 4cb: invokestatic org/rusherhack/client/api/utils/InventoryUtils.setHotbarSlot (I)V
      // 4ce: return
   }

   @Subscribe
   private void ԥ(EventPacket$Receive param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_1C12D4.a J
      // 003: ldc2_w 15202984402104
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 5830810904011709129
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 011: astore 4
      // 013: aload 0
      // 014: astore 5
      // 016: aload 5
      // 018: ldc2_w 5836084450179922206
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/client/impl/Module_1C12D4.í Lorg/rusherhack/core/setting/BooleanSetting;
      // 021: ldc2_w 5831941680674590364
      // 024: lload 2
      // 025: pop2
      // 026: pop2
      // 027: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 02a: checkcast java/lang/Boolean
      // 02d: ldc2_w 5825709611908443236
      // 030: lload 2
      // 031: pop2
      // 032: pop2
      // 033: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 036: aload 4
      // 038: ifnull 11e
      // 03b: ifeq 103
      // 03e: goto 04e
      // 041: ldc2_w 5833547502385188143
      // 044: lload 2
      // 045: pop2
      // 046: pop2
      // 047: checkcast java/lang/Throwable
      // 04a: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 04d: athrow
      // 04e: aload 1
      // 04f: ldc2_w 5831711168146868478
      // 052: lload 2
      // 053: pop2
      // 054: pop2
      // 055: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 058: dup
      // 059: astore 6
      // 05b: instanceof net/minecraft/class_2767
      // 05e: aload 4
      // 060: ifnull 11e
      // 063: ifeq 103
      // 066: goto 076
      // 069: ldc2_w 5833547502385188143
      // 06c: lload 2
      // 06d: pop2
      // 06e: pop2
      // 06f: checkcast java/lang/Throwable
      // 072: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 075: athrow
      // 076: aload 6
      // 078: checkcast net/minecraft/class_2767
      // 07b: dup
      // 07c: astore 0
      // 07d: ldc2_w 5826765678338581234
      // 080: lload 2
      // 081: pop2
      // 082: pop2
      // 083: invokevirtual net/minecraft/class_2767.method_11894 ()Lnet/minecraft/class_6880;
      // 086: ldc2_w 5833360085948556506
      // 089: lload 2
      // 08a: pop2
      // 08b: pop2
      // 08c: invokeinterface net/minecraft/class_6880.comp_349 ()Ljava/lang/Object; 1
      // 091: checkcast net/minecraft/class_3414
      // 094: ldc2_w 5829054197008207309
      // 097: lload 2
      // 098: pop2
      // 099: pop2
      // 09a: invokevirtual net/minecraft/class_3414.comp_3319 ()Lnet/minecraft/class_2960;
      // 09d: ldc2_w 5836179607747683908
      // 0a0: lload 2
      // 0a1: pop2
      // 0a2: pop2
      // 0a3: invokevirtual net/minecraft/class_2960.method_12832 ()Ljava/lang/String;
      // 0a6: sipush 27401
      // 0a9: ldc2_w 8506454228653607527
      // 0ac: lload 2
      // 0ad: lxor
      // 0ae: pop2
      // 0af: pop
      // 0b0: ldc_w "vRzK1GmKpT1CnSvV"
      // 0b3: ldc2_w 5801711653558947525
      // 0b6: lload 2
      // 0b7: pop2
      // 0b8: pop2
      // 0b9: checkcast java/lang/String
      // 0bc: invokestatic org/rusherhack/client/impl/C_A4B63F.U (Ljava/lang/String;)Ljava/lang/String;
      // 0bf: ldc2_w 5834079427511120814
      // 0c2: lload 2
      // 0c3: pop2
      // 0c4: pop2
      // 0c5: checkcast java/lang/String
      // 0c8: invokevirtual java/lang/String.startsWith (Ljava/lang/String;)Z
      // 0cb: aload 4
      // 0cd: ifnull 11e
      // 0d0: ifeq 103
      // 0d3: goto 0e3
      // 0d6: ldc2_w 5833547502385188143
      // 0d9: lload 2
      // 0da: pop2
      // 0db: pop2
      // 0dc: checkcast java/lang/Throwable
      // 0df: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0e2: athrow
      // 0e3: aload 1
      // 0e4: bipush 2
      // 0e5: bipush 3
      // 0e6: ixor
      // 0e7: dup
      // 0e8: dup
      // 0e9: pop2
      // 0ea: ldc2_w 5831036983908083787
      // 0ed: lload 2
      // 0ee: pop2
      // 0ef: pop2
      // 0f0: invokevirtual org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // 0f3: goto 103
      // 0f6: ldc2_w 5833547502385188143
      // 0f9: lload 2
      // 0fa: pop2
      // 0fb: pop2
      // 0fc: checkcast java/lang/Throwable
      // 0ff: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 102: athrow
      // 103: ldc2_w 5801377420917158304
      // 106: lload 2
      // 107: pop2
      // 108: pop2
      // 109: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 10c: ldc2_w 5835208355473548668
      // 10f: lload 2
      // 110: pop2
      // 111: pop2
      // 112: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 115: ldc2_w 5831974154923784177
      // 118: lload 2
      // 119: pop2
      // 11a: pop2
      // 11b: invokevirtual net/minecraft/class_1309.method_6128 ()Z
      // 11e: aload 4
      // 120: ifnull 1cb
      // 123: ifne 1ab
      // 126: goto 136
      // 129: ldc2_w 5833547502385188143
      // 12c: lload 2
      // 12d: pop2
      // 12e: pop2
      // 12f: checkcast java/lang/Throwable
      // 132: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 135: athrow
      // 136: aload 5
      // 138: ldc2_w 5831375649332122680
      // 13b: lload 2
      // 13c: pop2
      // 13d: pop2
      // 13e: getfield org/rusherhack/client/impl/Module_1C12D4.ѱ Lorg/rusherhack/core/setting/BooleanSetting;
      // 141: ldc2_w 5831941680674590364
      // 144: lload 2
      // 145: pop2
      // 146: pop2
      // 147: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 14a: checkcast java/lang/Boolean
      // 14d: ldc2_w 5825709611908443236
      // 150: lload 2
      // 151: pop2
      // 152: pop2
      // 153: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 156: aload 4
      // 158: ifnull 1cb
      // 15b: goto 16b
      // 15e: ldc2_w 5833547502385188143
      // 161: lload 2
      // 162: pop2
      // 163: pop2
      // 164: checkcast java/lang/Throwable
      // 167: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 16a: athrow
      // 16b: ifne 1ab
      // 16e: goto 17e
      // 171: ldc2_w 5833547502385188143
      // 174: lload 2
      // 175: pop2
      // 176: pop2
      // 177: checkcast java/lang/Throwable
      // 17a: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 17d: athrow
      // 17e: bipush -1
      // 17f: aload 5
      // 181: dup_x1
      // 182: bipush 3
      // 183: bipush 4
      // 184: iand
      // 185: bipush 1
      // 186: dup
      // 187: pop2
      // 188: ldc2_w 5831299714268650847
      // 18b: lload 2
      // 18c: pop2
      // 18d: pop2
      // 18e: putfield org/rusherhack/client/impl/Module_1C12D4.ϗ Z
      // 191: bipush 1
      // 192: dup
      // 193: pop2
      // 194: ldc2_w 5833996435342844133
      // 197: lload 2
      // 198: pop2
      // 199: pop2
      // 19a: putfield org/rusherhack/client/impl/Module_1C12D4.Ɇ I
      // 19d: return
      // 19e: ldc2_w 5833547502385188143
      // 1a1: lload 2
      // 1a2: pop2
      // 1a3: pop2
      // 1a4: checkcast java/lang/Throwable
      // 1a7: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1aa: athrow
      // 1ab: aload 5
      // 1ad: ldc2_w 5830527284500062244
      // 1b0: lload 2
      // 1b1: pop2
      // 1b2: pop2
      // 1b3: getfield org/rusherhack/client/impl/Module_1C12D4.Ԧ Lorg/rusherhack/core/setting/BooleanSetting;
      // 1b6: ldc2_w 5831941680674590364
      // 1b9: lload 2
      // 1ba: pop2
      // 1bb: pop2
      // 1bc: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1bf: checkcast java/lang/Boolean
      // 1c2: ldc2_w 5825709611908443236
      // 1c5: lload 2
      // 1c6: pop2
      // 1c7: pop2
      // 1c8: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 1cb: aload 4
      // 1cd: ifnull 3f6
      // 1d0: ifeq 3e9
      // 1d3: goto 1e3
      // 1d6: ldc2_w 5833547502385188143
      // 1d9: lload 2
      // 1da: pop2
      // 1db: pop2
      // 1dc: checkcast java/lang/Throwable
      // 1df: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1e2: athrow
      // 1e3: aload 1
      // 1e4: ldc2_w 5831711168146868478
      // 1e7: lload 2
      // 1e8: pop2
      // 1e9: pop2
      // 1ea: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 1ed: aload 4
      // 1ef: ifnull 297
      // 1f2: instanceof net/minecraft/class_2708
      // 1f5: ifeq 28d
      // 1f8: goto 208
      // 1fb: ldc2_w 5833547502385188143
      // 1fe: lload 2
      // 1ff: pop2
      // 200: pop2
      // 201: checkcast java/lang/Throwable
      // 204: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 207: athrow
      // 208: aload 5
      // 20a: dup
      // 20b: bipush 3
      // 20c: bipush 1
      // 20d: ishr
      // 20e: dup
      // 20f: dup
      // 210: pop2
      // 211: ldc2_w 5831647774769433371
      // 214: lload 2
      // 215: pop2
      // 216: pop2
      // 217: putfield org/rusherhack/client/impl/Module_1C12D4.ѳ Z
      // 21a: goto 22a
      // 21d: ldc2_w 5833547502385188143
      // 220: lload 2
      // 221: pop2
      // 222: pop2
      // 223: checkcast java/lang/Throwable
      // 226: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 229: athrow
      // 22a: ldc2_w 5836473852971469016
      // 22d: lload 2
      // 22e: pop2
      // 22f: pop2
      // 230: getfield org/rusherhack/client/impl/Module_1C12D4.ȋ Ljava/util/Queue;
      // 233: ldc2_w 5832763242120222815
      // 236: lload 2
      // 237: pop2
      // 238: pop2
      // 239: invokeinterface java/util/Collection.isEmpty ()Z 1
      // 23e: ifne 3e9
      // 241: aload 5
      // 243: ldc2_w 5836473852971469016
      // 246: lload 2
      // 247: pop2
      // 248: pop2
      // 249: getfield org/rusherhack/client/impl/Module_1C12D4.ȋ Ljava/util/Queue;
      // 24c: ldc2_w 5833978331114128156
      // 24f: lload 2
      // 250: pop2
      // 251: pop2
      // 252: invokeinterface java/util/Queue.poll ()Ljava/lang/Object; 1
      // 257: checkcast net/minecraft/class_2596
      // 25a: ldc2_w 5825889028182831934
      // 25d: lload 2
      // 25e: pop2
      // 25f: pop2
      // 260: checkcast net/minecraft/class_2596
      // 263: invokestatic org/rusherhack/client/impl/Module_425F2B.ƫ (Lnet/minecraft/class_2596;)V
      // 266: aload 5
      // 268: aload 4
      // 26a: ifnull 432
      // 26d: goto 27d
      // 270: ldc2_w 5833547502385188143
      // 273: lload 2
      // 274: pop2
      // 275: pop2
      // 276: checkcast java/lang/Throwable
      // 279: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 27c: athrow
      // 27d: goto 22a
      // 280: ldc2_w 5833547502385188143
      // 283: lload 2
      // 284: pop2
      // 285: pop2
      // 286: checkcast java/lang/Throwable
      // 289: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 28c: athrow
      // 28d: aload 1
      // 28e: ldc2_w 5831711168146868478
      // 291: lload 2
      // 292: pop2
      // 293: pop2
      // 294: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 297: dup
      // 298: astore 6
      // 29a: instanceof net/minecraft/class_6373
      // 29d: aload 4
      // 29f: ifnull 3f6
      // 2a2: ifeq 3e9
      // 2a5: goto 2b5
      // 2a8: ldc2_w 5833547502385188143
      // 2ab: lload 2
      // 2ac: pop2
      // 2ad: pop2
      // 2ae: checkcast java/lang/Throwable
      // 2b1: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 2b4: athrow
      // 2b5: aload 6
      // 2b7: checkcast net/minecraft/class_6373
      // 2ba: astore 0
      // 2bb: aload 5
      // 2bd: ldc2_w 5833996435342844133
      // 2c0: lload 2
      // 2c1: pop2
      // 2c2: pop2
      // 2c3: getfield org/rusherhack/client/impl/Module_1C12D4.Ɇ I
      // 2c6: aload 4
      // 2c8: ifnull 3f6
      // 2cb: bipush -1
      // 2cc: bipush 1
      // 2cd: dup
      // 2ce: pop2
      // 2cf: if_icmpeq 3e9
      // 2d2: goto 2e2
      // 2d5: ldc2_w 5833547502385188143
      // 2d8: lload 2
      // 2d9: pop2
      // 2da: pop2
      // 2db: checkcast java/lang/Throwable
      // 2de: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 2e1: athrow
      // 2e2: aload 5
      // 2e4: ldc2_w 5831299714268650847
      // 2e7: lload 2
      // 2e8: pop2
      // 2e9: pop2
      // 2ea: getfield org/rusherhack/client/impl/Module_1C12D4.ϗ Z
      // 2ed: aload 4
      // 2ef: ifnull 3f6
      // 2f2: goto 302
      // 2f5: ldc2_w 5833547502385188143
      // 2f8: lload 2
      // 2f9: pop2
      // 2fa: pop2
      // 2fb: checkcast java/lang/Throwable
      // 2fe: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 301: athrow
      // 302: ifeq 3e9
      // 305: goto 315
      // 308: ldc2_w 5833547502385188143
      // 30b: lload 2
      // 30c: pop2
      // 30d: pop2
      // 30e: checkcast java/lang/Throwable
      // 311: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 314: athrow
      // 315: aload 5
      // 317: dup
      // 318: aload 1
      // 319: bipush 3
      // 31a: bipush 5
      // 31b: iand
      // 31c: dup
      // 31d: dup
      // 31e: pop2
      // 31f: ldc2_w 5831036983908083787
      // 322: lload 2
      // 323: pop2
      // 324: pop2
      // 325: invokevirtual org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // 328: ldc2_w 5836473852971469016
      // 32b: lload 2
      // 32c: pop2
      // 32d: pop2
      // 32e: getfield org/rusherhack/client/impl/Module_1C12D4.ȋ Ljava/util/Queue;
      // 331: aload 0
      // 332: ldc2_w 5826634917356680391
      // 335: lload 2
      // 336: pop2
      // 337: pop2
      // 338: invokeinterface java/util/Queue.add (Ljava/lang/Object;)Z 2
      // 33d: pop
      // 33e: ldc2_w 5836473852971469016
      // 341: lload 2
      // 342: pop2
      // 343: pop2
      // 344: getfield org/rusherhack/client/impl/Module_1C12D4.ȋ Ljava/util/Queue;
      // 347: aload 4
      // 349: ifnull 3a4
      // 34c: goto 35c
      // 34f: ldc2_w 5833547502385188143
      // 352: lload 2
      // 353: pop2
      // 354: pop2
      // 355: checkcast java/lang/Throwable
      // 358: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 35b: athrow
      // 35c: ldc2_w 5824308742500337780
      // 35f: lload 2
      // 360: pop2
      // 361: pop2
      // 362: invokeinterface java/util/Collection.size ()I 1
      // 367: bipush 3
      // 368: bipush 1
      // 369: dup
      // 36a: pop2
      // 36b: if_icmple 3a5
      // 36e: goto 37e
      // 371: ldc2_w 5833547502385188143
      // 374: lload 2
      // 375: pop2
      // 376: pop2
      // 377: checkcast java/lang/Throwable
      // 37a: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 37d: athrow
      // 37e: aload 5
      // 380: ldc2_w 5836473852971469016
      // 383: lload 2
      // 384: pop2
      // 385: pop2
      // 386: getfield org/rusherhack/client/impl/Module_1C12D4.ȋ Ljava/util/Queue;
      // 389: ldc2_w 5833978331114128156
      // 38c: lload 2
      // 38d: pop2
      // 38e: pop2
      // 38f: invokeinterface java/util/Queue.poll ()Ljava/lang/Object; 1
      // 394: goto 3a4
      // 397: ldc2_w 5833547502385188143
      // 39a: lload 2
      // 39b: pop2
      // 39c: pop2
      // 39d: checkcast java/lang/Throwable
      // 3a0: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 3a3: athrow
      // 3a4: pop
      // 3a5: return
      // 3a6: astore 0
      // 3a7: aload 5
      // 3a9: ldc2_w 5826413451063423800
      // 3ac: lload 2
      // 3ad: pop2
      // 3ae: pop2
      // 3af: invokevirtual org/rusherhack/client/api/feature/module/Module.getLogger ()Lorg/rusherhack/core/logging/ILogger;
      // 3b2: sipush 29529
      // 3b5: ldc2_w 6484166533524755005
      // 3b8: lload 2
      // 3b9: lxor
      // 3ba: pop2
      // 3bb: pop
      // 3bc: ldc_w "Yqv|zt?dp0wqqtsu?`~stuk"
      // 3bf: ldc2_w 5827470516625195590
      // 3c2: lload 2
      // 3c3: pop2
      // 3c4: pop2
      // 3c5: checkcast java/lang/String
      // 3c8: invokestatic org/rusherhack/client/impl/render/C_B3684F.ȭ (Ljava/lang/String;)Ljava/lang/String;
      // 3cb: bipush 3
      // 3cc: bipush 5
      // 3cd: iand
      // 3ce: dup
      // 3cf: dup
      // 3d0: pop2
      // 3d1: anewarray 277
      // 3d4: bipush 1
      // 3d5: dup
      // 3d6: pop2
      // 3d7: dup
      // 3d8: bipush 2
      // 3d9: bipush 5
      // 3da: iand
      // 3db: bipush 1
      // 3dc: dup
      // 3dd: pop2
      // 3de: aload 0
      // 3df: aastore
      // 3e0: ldc2_w 5829077531875696693
      // 3e3: lload 2
      // 3e4: invokedynamic ß (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_1C12D4.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e9: aload 1
      // 3ea: ldc2_w 5831711168146868478
      // 3ed: lload 2
      // 3ee: pop2
      // 3ef: pop2
      // 3f0: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 3f3: instanceof net/minecraft/class_2708
      // 3f6: aload 4
      // 3f8: ifnull 43e
      // 3fb: ifeq 524
      // 3fe: goto 40e
      // 401: ldc2_w 5833547502385188143
      // 404: lload 2
      // 405: pop2
      // 406: pop2
      // 407: checkcast java/lang/Throwable
      // 40a: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 40d: athrow
      // 40e: aload 5
      // 410: ldc2_w 5835119683824684561
      // 413: lload 2
      // 414: pop2
      // 415: pop2
      // 416: getfield org/rusherhack/client/impl/Module_1C12D4.ξ Lorg/rusherhack/core/setting/BooleanSetting;
      // 419: ldc2_w 5831941680674590364
      // 41c: lload 2
      // 41d: pop2
      // 41e: pop2
      // 41f: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 422: goto 432
      // 425: ldc2_w 5833547502385188143
      // 428: lload 2
      // 429: pop2
      // 42a: pop2
      // 42b: checkcast java/lang/Throwable
      // 42e: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 431: athrow
      // 432: checkcast java/lang/Boolean
      // 435: ldc2_w 5825709611908443236
      // 438: lload 2
      // 439: pop2
      // 43a: pop2
      // 43b: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 43e: ifeq 524
      // 441: ldc2_w 5828395577274665453
      // 444: lload 2
      // 445: pop2
      // 446: pop2
      // 447: invokestatic org/rusherhack/client/api/utils/WorldUtils.getEntities ()Ljava/util/List;
      // 44a: ldc2_w 5831573594662036104
      // 44d: lload 2
      // 44e: pop2
      // 44f: pop2
      // 450: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 455: astore 0
      // 456: aload 0
      // 457: ldc2_w 5829850679586160907
      // 45a: lload 2
      // 45b: pop2
      // 45c: pop2
      // 45d: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 462: ifeq 524
      // 465: aload 0
      // 466: ldc2_w 5828192132183570960
      // 469: lload 2
      // 46a: pop2
      // 46b: pop2
      // 46c: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 471: checkcast net/minecraft/class_1297
      // 474: dup
      // 475: astore 6
      // 477: aload 4
      // 479: ifnull 494
      // 47c: instanceof net/minecraft/class_1671
      // 47f: ifeq 456
      // 482: goto 492
      // 485: ldc2_w 5833547502385188143
      // 488: lload 2
      // 489: pop2
      // 48a: pop2
      // 48b: checkcast java/lang/Throwable
      // 48e: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 491: athrow
      // 492: aload 6
      // 494: checkcast net/minecraft/class_1671
      // 497: checkcast org/rusherhack/client/api/accessors/entity/IMixinFireworkRocketEntity
      // 49a: dup
      // 49b: astore 1
      // 49c: ldc2_w 5834502592318791858
      // 49f: lload 2
      // 4a0: pop2
      // 4a1: pop2
      // 4a2: invokeinterface org/rusherhack/client/api/accessors/entity/IMixinFireworkRocketEntity.getAttachedEntity ()Lnet/minecraft/class_1309; 1
      // 4a7: aload 4
      // 4a9: ifnull 4cb
      // 4ac: ifnull 456
      // 4af: goto 4bf
      // 4b2: ldc2_w 5833547502385188143
      // 4b5: lload 2
      // 4b6: pop2
      // 4b7: pop2
      // 4b8: checkcast java/lang/Throwable
      // 4bb: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 4be: athrow
      // 4bf: aload 1
      // 4c0: ldc2_w 5834502592318791858
      // 4c3: lload 2
      // 4c4: pop2
      // 4c5: pop2
      // 4c6: invokeinterface org/rusherhack/client/api/accessors/entity/IMixinFireworkRocketEntity.getAttachedEntity ()Lnet/minecraft/class_1309; 1
      // 4cb: ldc2_w 5801377420917158304
      // 4ce: lload 2
      // 4cf: pop2
      // 4d0: pop2
      // 4d1: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 4d4: ldc2_w 5835208355473548668
      // 4d7: lload 2
      // 4d8: pop2
      // 4d9: pop2
      // 4da: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 4dd: aload 4
      // 4df: ifnull 501
      // 4e2: ldc2_w 5828990879008772820
      // 4e5: lload 2
      // 4e6: pop2
      // 4e7: pop2
      // 4e8: invokevirtual net/minecraft/class_1297.equals (Ljava/lang/Object;)Z
      // 4eb: ifeq 456
      // 4ee: goto 4fe
      // 4f1: ldc2_w 5833547502385188143
      // 4f4: lload 2
      // 4f5: pop2
      // 4f6: pop2
      // 4f7: checkcast java/lang/Throwable
      // 4fa: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 4fd: athrow
      // 4fe: aload 6
      // 500: dup
      // 501: ldc2_w 5833875745226228588
      // 504: lload 2
      // 505: pop2
      // 506: pop2
      // 507: getstatic net/minecraft/class_1297$class_5529.field_26999 Lnet/minecraft/class_1297$class_5529;
      // 50a: ldc2_w 5833153884108588044
      // 50d: lload 2
      // 50e: pop2
      // 50f: pop2
      // 510: checkcast net/minecraft/class_1297$class_5529
      // 513: invokevirtual net/minecraft/class_1297.method_31745 (Lnet/minecraft/class_1297$class_5529;)V
      // 516: ldc2_w 5832042228805843615
      // 519: lload 2
      // 51a: pop2
      // 51b: pop2
      // 51c: invokevirtual net/minecraft/class_1297.method_36209 ()V
      // 51f: aload 4
      // 521: ifnonnull 456
      // 524: return
   }

   @Override
   public void onEnable() {
      long var1 = a ^ 131341327306496L;
      int var10001 = 5 >> 3;
      int var10005 = 3 ^ 3;
      boolean var10013 = true;
      long var10012 = -4373278367037394083L;
      this.Ɇ = -1;
      long var10010 = -4373573370997219681L;
      this.Ц = 1.0;
      long var10008 = -4369768155283922196L;
      this.ό = null;
      boolean var10007 = true;
      long var10006 = -4364881348384684816L;
      this.Ӊ = var10005;
      boolean var3 = true;
      long var10004 = -4372968584136986907L;
      this.ӌ = -1;
      boolean var10003 = true;
      long var10002 = -4368310171666855522L;
      this.î = var10001;
   }

   public Module_1C12D4() {
      long var1 = a ^ 19209443026557L;
      int var10005 = 5 >> 3;
      int var10009 = 3 ^ 3;
      int var10011 = 3 ^ 3;
      int var10015 = 2 & 5;
      int var10021 = 3 ^ 3;
      int var10023 = 3 ^ 3;
      int var10025 = 3 ^ 3;
      int var10029 = 2 & 5;
      int var10047 = 17889;
      long var10048 = 1221522719458041420L ^ var1;
      String var138 = C_B3684F.ȭ("Usikb~Dhu~{l");
      short var150 = 1528;
      long var10049 = 2642310635433516628L ^ var1;
      String var151 = C_A4B63F.U("Quality of life improvements for elytra flying");
      var10049 = 7650833171115367930L;
      super(var138, var151, ModuleCategory.MOVEMENT);
      short var164 = 18788;
      long var10050 = 221666935080653527L ^ var1;
      var10050 = 7645503738378647683L;
      String var165 = C_B3684F.ȭ("YygBpstukTzcf~|");
      int var175 = 3 & 4;
      boolean var10052 = true;
      long var10051 = 7645931043094790243L;
      this.ξ = new BooleanSetting(var165, Boolean.valueOf((boolean)var175));
      short var152 = 20215;
      var10049 = 8977568225220924759L ^ var1;
      var10049 = 7658035444383953920L;
      String var153 = C_A4B63F.U("QI]IjH|C");
      int var168 = 2 & 5;
      boolean var179 = true;
      var10050 = 7645931043094790243L;
      this.v = new BooleanSetting(var153, Boolean.valueOf((boolean)var168));
      var10047 = (short)18012;
      var10048 = 3608523865131982329L ^ var1;
      var10048 = 7645503738378647683L;
      String var140 = C_B3684F.ȭ("V~{zVsiv~x");
      int var156 = 3 & 4;
      boolean var177 = true;
      var10049 = 7645931043094790243L;
      this.í = new BooleanSetting(var140, Boolean.valueOf((boolean)var156));
      int var10046 = 18292;
      long var141 = 2193526252831546565L ^ var1;
      long var142 = 7658035444383953920L;
      String var128 = C_A4B63F.U("djTlR");
      var10047 = 3 ^ 3;
      boolean var170 = true;
      var10048 = 7645931043094790243L;
      this.Ϣ = new BooleanSetting(var128, Boolean.valueOf((boolean)var10047));
      short var10045 = 25489;
      long var129 = 7432640331464947747L ^ var1;
      long var130 = 7645503738378647683L;
      String var121 = C_B3684F.ȭ("]emck");
      var10046 = d<"y">(22334, 2038514234010520757L ^ var1);
      boolean var158 = true;
      long var144 = 7650983169460029541L;
      Integer var132 = var10046;
      var10047 = 2 & 5;
      boolean var171 = true;
      var10048 = 7650983169460029541L;
      Integer var146 = var10047;
      int var160 = d<"y">(12465, 6013447710088407867L ^ var1);
      boolean var178 = true;
      var10049 = 7650983169460029541L;
      this.ũ = new NumberSetting<>(var121, var132, var146, var160);
      int var10044 = 16486;
      long var122 = 7010992912514489282L ^ var1;
      long var123 = 7658035444383953920L;
      String var113 = C_A4B63F.U("bzJ~_");
      boolean var147 = true;
      long var133 = 7650983169460029541L;
      Integer var124 = 5;
      int var134 = 3 >> 2;
      boolean var161 = true;
      long var148 = 7650983169460029541L;
      Integer var135 = var134;
      int var149 = d<"y">(12465, 6013447710088407867L ^ var1);
      boolean var173 = true;
      var10048 = 7650983169460029541L;
      this.Ԏ = new NumberSetting<>(var113, var124, var135, var149);
      short var10043 = 15503;
      long var114 = 6216117431176029990L ^ var1;
      long var115 = 7645503738378647683L;
      String var105 = C_B3684F.ȭ("<enc:6f3059ad>");
      var10044 = 2 & 5;
      boolean var136 = true;
      long var125 = 7645931043094790243L;
      this.ə = new BooleanSetting(var105, Boolean.valueOf((boolean)var10044));
      int var10042 = 17690;
      long var106 = 2094309210691313336L ^ var1;
      long var107 = 7658035444383953920L;
      String var96 = C_A4B63F.U("uoCzB");
      long var117 = 7643102542616354100L;
      Double var108 = 0.1;
      long var126 = 7643102542616354100L;
      Double var118 = 0.01;
      long var137 = 7643102542616354100L;
      NumberSetting var10040 = new NumberSetting<>(var96, var108, var118, 1.0);
      long var97 = 7644882929348999328L;
      this.ͽ = var10040.incremental(0.1);
      int var10041 = 31346;
      long var98 = 1104426517678137821L ^ var1;
      long var99 = 7645503738378647683L;
      String var86 = C_B3684F.ȭ("]~hL`zu{");
      long var109 = 7643102542616354100L;
      Double var100 = 5.5;
      long var119 = 7643102542616354100L;
      Double var110 = 1.0;
      long var127 = 7643102542616354100L;
      NumberSetting var10039 = new NumberSetting<>(var86, var100, var110, 10.0);
      long var87 = 7644882929348999328L;
      this.Ƣ = var10039.incremental(0.1);
      short var78 = 21934;
      long var88 = 4074053216997936646L ^ var1;
      long var89 = 7658035444383953920L;
      String var79 = C_A4B63F.U("XTvKMI|MzR");
      var10041 = (short)27025;
      long var101 = 3830093844515271227L ^ var1;
      long var102 = 7645503738378647683L;
      String var91 = C_B3684F.ȭ("<enc:7c5024c1>");
      var10042 = 2 ^ 3;
      var10044 = 2 ^ 3;
      long var111 = 7645931043094790243L;
      this.Ԧ = new BooleanSetting(var79, var91, Boolean.valueOf((boolean)var10042));
      short var71 = 13068;
      long var80 = 3647267666948909227L ^ var1;
      long var81 = 7658035444383953920L;
      String var72 = C_A4B63F.U("XTvK[OlG}JzT");
      short var82 = 29569;
      long var92 = 6027774199336347695L ^ var1;
      long var93 = 7645503738378647683L;
      String var83 = C_B3684F.ȭ("<enc:595be089>");
      var10041 = 2 & 5;
      boolean var112 = true;
      long var104 = 7645931043094790243L;
      this.ѱ = new BooleanSetting(var72, var83, Boolean.valueOf((boolean)var10041));
      int var10038 = 9596;
      long var73 = 4597211014302596826L ^ var1;
      long var74 = 7658035444383953920L;
      String var66 = C_A4B63F.U("PHXTpSqB");
      int var75 = 5 >> 3;
      boolean var95 = true;
      long var84 = 7645931043094790243L;
      BooleanSetting var10036 = new BooleanSetting(var66, Boolean.valueOf((boolean)var75));
      int var10037 = 3 & 5;
      int var76 = 3 & 5;
      long var67 = 7651650117629154139L;
      this.ʐ = var10036.setHidden((boolean)var10037);
      short var64 = 25462;
      long var68 = 9158903122182781141L ^ var1;
      long var69 = 7645503738378647683L;
      String var65 = C_B3684F.ȭ("V~iuqdpbf");
      var10038 = 4 ^ 5;
      int var85 = 4 ^ 5;
      long var77 = 7645931043094790243L;
      this.Á = new BooleanSetting(var65, Boolean.valueOf((boolean)var10038));
      this.á = new Timer();
      this.Ş = new Timer();
      this.Щ = new HashSet<>();
      this.ȋ = new ArrayDeque<>();
      boolean var10031 = true;
      long var10030 = 7649905592456898458L;
      this.ϗ = (boolean)var10029;
      boolean var63 = true;
      long var10028 = 7652627807930571296L;
      this.Ɇ = -1;
      boolean var10027 = true;
      long var10026 = 7655049662405221870L;
      this.ū = (boolean)var10025;
      boolean var62 = true;
      long var10024 = 7650261631396442590L;
      this.ѳ = (boolean)var10023;
      boolean var61 = true;
      long var10022 = 7655090898491330448L;
      this.ɻ = (boolean)var10021;
      long var10020 = 7651778753188984802L;
      this.Ц = 0.0;
      long var10018 = 7648819773464333201L;
      this.ό = null;
      boolean var10017 = true;
      long var10016 = 7647342988555715097L;
      this.Ӱ = (boolean)var10015;
      long var10014 = 7654869987707784586L;
      this.Ҽ = 0L;
      boolean var10013 = true;
      long var10012 = 7643089633712156045L;
      this.Ӊ = var10011;
      boolean var60 = true;
      long var10010 = 7646482180536656099L;
      this.î = var10009;
      boolean var59 = true;
      long var10008 = 7650910091524032408L;
      this.ӌ = -1;
      boolean var10007 = true;
      long var10006 = 7646285890961401504L;
      this.љ = (boolean)var10005;
      long var10004 = 7647679428991000984L;
      this.ƫ = null;
      long var10002 = 7658155353586162094L;
      q = this;
      long var10001 = 7654135064801608667L;
      BooleanSetting var10000 = this.í;
      int var10003 = 3 & 5;
      Setting[] var6 = new Setting[3 & 5];
      int var15 = 1;
      var15 = 2 & 5;
      int var33 = 1;
      long var34 = 7655609945466645934L;
      var6[var15] = this.Ϣ;
      e<"ß">(var10000, var6, 7643003537373776947L, var1);
      var10001 = 7655609945466645934L;
      var10000 = this.Ϣ;
      int var17 = 1;
      Setting[] var8 = new Setting[2];
      var17 = (boolean)1;
      var17 = 5 >> 3;
      var33 = (boolean)1;
      long var36 = 7648231307709424471L;
      var8[var17] = this.ũ;
      var17 = 5 >> 2;
      var33 = 5 >> 2;
      long var38 = 7652989500667977574L;
      var8[var17] = this.Ԏ;
      e<"ß">(var10000, var8, 7643003537373776947L, var1);
      var10001 = 7651922352624248946L;
      var10000 = this.ə;
      int var21 = 1;
      Setting[] var10 = new Setting[2];
      var21 = (boolean)1;
      var21 = 2 & 5;
      int var39 = 1;
      long var40 = 7649521271260134027L;
      var10[var21] = this.ͽ;
      var21 = 3 >> 1;
      var39 = 3 >> 1;
      long var42 = 7652181285541451222L;
      var10[var21] = this.Ƣ;
      e<"ß">(var10000, var10, 7643003537373776947L, var1);
      var10001 = 7649410055950233341L;
      var10000 = this.ѱ;
      int var25 = 1;
      Setting[] var12 = new Setting[2];
      var25 = (boolean)1;
      var25 = 3 ^ 3;
      int var43 = 1;
      long var44 = 7654757652135054669L;
      var12[var25] = this.ʐ;
      var25 = 3 & 5;
      var43 = 3 & 5;
      long var46 = 7655723459190240717L;
      var12[var25] = this.Á;
      e<"ß">(var10000, var12, 7643003537373776947L, var1);
      int var13 = d<"y">(25162, 1764159531901581767L ^ var1);
      int var29 = 1;
      Setting[] var14 = new Setting[var13];
      var29 = (boolean)1;
      var29 = 3 >> 2;
      int var47 = 1;
      long var48 = 7656012460435551444L;
      var14[var29] = this.ξ;
      var29 = 4 ^ 5;
      var47 = 4 ^ 5;
      long var50 = 7651531288794551973L;
      var14[var29] = this.v;
      boolean var51 = true;
      long var52 = 7654135064801608667L;
      var14[2] = this.í;
      var51 = true;
      long var54 = 7651922352624248946L;
      var14[3] = this.ə;
      var51 = true;
      long var56 = 7651383801249159905L;
      var14[4] = this.Ԧ;
      var51 = true;
      long var58 = 7649410055950233341L;
      var14[5] = this.ѱ;
      e<"ß">(this, var14, 7648760116205394836L, var1);
   }

   @Subscribe
   private void Ұ(EventPlayerUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_1C12D4.a J
      // 003: ldc2_w 32320575248489
      // 006: lxor
      // 007: lstore 2
      // 008: aload 0
      // 009: astore 5
      // 00b: ldc2_w 6069202108144655896
      // 00e: lload 2
      // 00f: pop2
      // 010: pop2
      // 011: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 014: aload 1
      // 015: ldc2_w 6067216514538400735
      // 018: lload 2
      // 019: pop2
      // 01a: pop2
      // 01b: invokevirtual org/rusherhack/client/api/events/player/EventPlayerUpdate.getPlayer ()Lnet/minecraft/class_746;
      // 01e: astore 1
      // 01f: astore 4
      // 021: aload 5
      // 023: ldc2_w 6069481322622838005
      // 026: lload 2
      // 027: pop2
      // 028: pop2
      // 029: getfield org/rusherhack/client/impl/Module_1C12D4.Ԧ Lorg/rusherhack/core/setting/BooleanSetting;
      // 02c: ldc2_w 6070334126055180877
      // 02f: lload 2
      // 030: pop2
      // 031: pop2
      // 032: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 035: checkcast java/lang/Boolean
      // 038: ldc2_w 6055094853739849909
      // 03b: lload 2
      // 03c: pop2
      // 03d: pop2
      // 03e: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 041: aload 4
      // 043: ifnull 617
      // 046: ifeq 60d
      // 049: goto 059
      // 04c: ldc2_w 6063529813390215678
      // 04f: lload 2
      // 050: pop2
      // 051: pop2
      // 052: checkcast java/lang/Throwable
      // 055: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 058: athrow
      // 059: aload 5
      // 05b: ldc2_w 6064166174697726970
      // 05e: lload 2
      // 05f: pop2
      // 060: pop2
      // 061: getfield org/rusherhack/client/impl/Module_1C12D4.ū Z
      // 064: aload 4
      // 066: ifnull 127
      // 069: goto 079
      // 06c: ldc2_w 6063529813390215678
      // 06f: lload 2
      // 070: pop2
      // 071: pop2
      // 072: checkcast java/lang/Throwable
      // 075: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 078: athrow
      // 079: ifeq 11c
      // 07c: goto 08c
      // 07f: ldc2_w 6063529813390215678
      // 082: lload 2
      // 083: pop2
      // 084: pop2
      // 085: checkcast java/lang/Throwable
      // 088: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 08b: athrow
      // 08c: aload 5
      // 08e: ldc2_w 6055192677740463910
      // 091: lload 2
      // 092: pop2
      // 093: pop2
      // 094: getfield org/rusherhack/client/impl/Module_1C12D4.Щ Ljava/util/HashSet;
      // 097: ldc2_w 6067865156058546436
      // 09a: lload 2
      // 09b: pop2
      // 09c: pop2
      // 09d: invokevirtual java/util/HashSet.clear ()V
      // 0a0: ldc2_w 6067774040019268808
      // 0a3: lload 2
      // 0a4: pop2
      // 0a5: pop2
      // 0a6: invokestatic org/rusherhack/client/api/utils/WorldUtils.getChunks ()Ljava/util/List;
      // 0a9: ldc2_w 6070001271659882073
      // 0ac: lload 2
      // 0ad: pop2
      // 0ae: pop2
      // 0af: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 0b4: dup
      // 0b5: astore 0
      // 0b6: ldc2_w 6068278309338842586
      // 0b9: lload 2
      // 0ba: pop2
      // 0bb: pop2
      // 0bc: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0c1: ifeq 10b
      // 0c4: aload 0
      // 0c5: ldc2_w 6066618542165540545
      // 0c8: lload 2
      // 0c9: pop2
      // 0ca: pop2
      // 0cb: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0d0: checkcast net/minecraft/class_2818
      // 0d3: astore 6
      // 0d5: aload 0
      // 0d6: aload 5
      // 0d8: ldc2_w 6055192677740463910
      // 0db: lload 2
      // 0dc: pop2
      // 0dd: pop2
      // 0de: getfield org/rusherhack/client/impl/Module_1C12D4.Щ Ljava/util/HashSet;
      // 0e1: aload 6
      // 0e3: ldc2_w 6063772722366516885
      // 0e6: lload 2
      // 0e7: pop2
      // 0e8: pop2
      // 0e9: invokevirtual net/minecraft/class_2791.method_12004 ()Lnet/minecraft/class_1923;
      // 0ec: ldc2_w 6062770738665221616
      // 0ef: lload 2
      // 0f0: pop2
      // 0f1: pop2
      // 0f2: invokevirtual java/util/HashSet.add (Ljava/lang/Object;)Z
      // 0f5: pop
      // 0f6: aload 4
      // 0f8: ifnull 4f8
      // 0fb: goto 0b6
      // 0fe: ldc2_w 6063529813390215678
      // 101: lload 2
      // 102: pop2
      // 103: pop2
      // 104: checkcast java/lang/Throwable
      // 107: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 10a: athrow
      // 10b: aload 5
      // 10d: bipush 3
      // 10e: bipush 2
      // 10f: ishr
      // 110: bipush 1
      // 111: dup
      // 112: pop2
      // 113: ldc2_w 6064166174697726970
      // 116: lload 2
      // 117: pop2
      // 118: pop2
      // 119: putfield org/rusherhack/client/impl/Module_1C12D4.ū Z
      // 11c: aload 5
      // 11e: ldc2_w 6063978630383756340
      // 121: lload 2
      // 122: pop2
      // 123: pop2
      // 124: getfield org/rusherhack/client/impl/Module_1C12D4.Ɇ I
      // 127: bipush -1
      // 128: bipush 1
      // 129: dup
      // 12a: pop2
      // 12b: aload 4
      // 12d: ifnull 232
      // 130: if_icmpeq 230
      // 133: goto 143
      // 136: ldc2_w 6063529813390215678
      // 139: lload 2
      // 13a: pop2
      // 13b: pop2
      // 13c: checkcast java/lang/Throwable
      // 13f: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 142: athrow
      // 143: aload 1
      // 144: ldc2_w 6070365414891303712
      // 147: lload 2
      // 148: pop2
      // 149: pop2
      // 14a: invokevirtual net/minecraft/class_1309.method_6128 ()Z
      // 14d: aload 4
      // 14f: ifnull 1f6
      // 152: goto 162
      // 155: ldc2_w 6063529813390215678
      // 158: lload 2
      // 159: pop2
      // 15a: pop2
      // 15b: checkcast java/lang/Throwable
      // 15e: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 161: athrow
      // 162: ifne 1df
      // 165: goto 175
      // 168: ldc2_w 6063529813390215678
      // 16b: lload 2
      // 16c: pop2
      // 16d: pop2
      // 16e: checkcast java/lang/Throwable
      // 171: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 174: athrow
      // 175: aload 5
      // 177: ldc2_w 6069768141957353705
      // 17a: lload 2
      // 17b: pop2
      // 17c: pop2
      // 17d: getfield org/rusherhack/client/impl/Module_1C12D4.ѱ Lorg/rusherhack/core/setting/BooleanSetting;
      // 180: ldc2_w 6070334126055180877
      // 183: lload 2
      // 184: pop2
      // 185: pop2
      // 186: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 189: checkcast java/lang/Boolean
      // 18c: ldc2_w 6055094853739849909
      // 18f: lload 2
      // 190: pop2
      // 191: pop2
      // 192: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 195: aload 4
      // 197: ifnull 1f6
      // 19a: goto 1aa
      // 19d: ldc2_w 6063529813390215678
      // 1a0: lload 2
      // 1a1: pop2
      // 1a2: pop2
      // 1a3: checkcast java/lang/Throwable
      // 1a6: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1a9: athrow
      // 1aa: ifne 1df
      // 1ad: goto 1bd
      // 1b0: ldc2_w 6063529813390215678
      // 1b3: lload 2
      // 1b4: pop2
      // 1b5: pop2
      // 1b6: checkcast java/lang/Throwable
      // 1b9: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1bc: athrow
      // 1bd: aload 5
      // 1bf: dup
      // 1c0: bipush 3
      // 1c1: bipush 1
      // 1c2: ishr
      // 1c3: dup
      // 1c4: dup
      // 1c5: pop2
      // 1c6: ldc2_w 6070637302206451658
      // 1c9: lload 2
      // 1ca: pop2
      // 1cb: pop2
      // 1cc: putfield org/rusherhack/client/impl/Module_1C12D4.ѳ Z
      // 1cf: goto 401
      // 1d2: ldc2_w 6063529813390215678
      // 1d5: lload 2
      // 1d6: pop2
      // 1d7: pop2
      // 1d8: checkcast java/lang/Throwable
      // 1db: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1de: athrow
      // 1df: aload 5
      // 1e1: ldc2_w 6069326883445080124
      // 1e4: lload 2
      // 1e5: pop2
      // 1e6: pop2
      // 1e7: getfield org/rusherhack/client/impl/Module_1C12D4.á Lorg/rusherhack/core/utils/Timer;
      // 1ea: ldc2_w 55000.0
      // 1ed: ldc2_w 6056013005571516565
      // 1f0: lload 2
      // 1f1: pop2
      // 1f2: pop2
      // 1f3: invokevirtual org/rusherhack/core/utils/Timer.passed (D)Z
      // 1f6: aload 4
      // 1f8: ifnull 234
      // 1fb: ifeq 230
      // 1fe: goto 20e
      // 201: ldc2_w 6063529813390215678
      // 204: lload 2
      // 205: pop2
      // 206: pop2
      // 207: checkcast java/lang/Throwable
      // 20a: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 20d: athrow
      // 20e: aload 5
      // 210: dup
      // 211: bipush 4
      // 212: bipush 5
      // 213: ixor
      // 214: dup
      // 215: dup
      // 216: pop2
      // 217: ldc2_w 6070637302206451658
      // 21a: lload 2
      // 21b: pop2
      // 21c: pop2
      // 21d: putfield org/rusherhack/client/impl/Module_1C12D4.ѳ Z
      // 220: goto 401
      // 223: ldc2_w 6063529813390215678
      // 226: lload 2
      // 227: pop2
      // 228: pop2
      // 229: checkcast java/lang/Throwable
      // 22c: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 22f: athrow
      // 230: bipush 0
      // 231: bipush 1
      // 232: dup
      // 233: pop2
      // 234: istore 0
      // 235: aload 1
      // 236: dup
      // 237: ldc2_w 6068861548104619964
      // 23a: lload 2
      // 23b: pop2
      // 23c: pop2
      // 23d: invokevirtual net/minecraft/class_1297.method_24515 ()Lnet/minecraft/class_2338;
      // 240: astore 6
      // 242: ldc2_w 6068780575395296787
      // 245: lload 2
      // 246: pop2
      // 247: pop2
      // 248: invokevirtual net/minecraft/class_1297.method_18798 ()Lnet/minecraft/class_243;
      // 24b: astore 7
      // 24d: new net/minecraft/class_2338
      // 250: dup
      // 251: aload 6
      // 253: ldc2_w 6056978560672381564
      // 256: lload 2
      // 257: pop2
      // 258: pop2
      // 259: invokevirtual net/minecraft/class_2382.method_10263 ()I
      // 25c: i2d
      // 25d: aload 7
      // 25f: ldc2_w 6061923210103832199
      // 262: lload 2
      // 263: pop2
      // 264: pop2
      // 265: getfield net/minecraft/class_243.field_1352 D
      // 268: ldc2_w 5.0
      // 26b: dmul
      // 26c: dadd
      // 26d: d2i
      // 26e: aload 6
      // 270: ldc2_w 6068712665688191593
      // 273: lload 2
      // 274: pop2
      // 275: pop2
      // 276: invokevirtual net/minecraft/class_2382.method_10264 ()I
      // 279: aload 6
      // 27b: ldc2_w 6065016270313514245
      // 27e: lload 2
      // 27f: pop2
      // 280: pop2
      // 281: invokevirtual net/minecraft/class_2382.method_10260 ()I
      // 284: i2d
      // 285: aload 7
      // 287: ldc2_w 6068396138070567219
      // 28a: lload 2
      // 28b: pop2
      // 28c: pop2
      // 28d: getfield net/minecraft/class_243.field_1350 D
      // 290: ldc2_w 5.0
      // 293: dmul
      // 294: dadd
      // 295: d2i
      // 296: invokespecial net/minecraft/class_2338.<init> (III)V
      // 299: astore 8
      // 29b: aload 5
      // 29d: ldc2_w 6055192677740463910
      // 2a0: lload 2
      // 2a1: pop2
      // 2a2: pop2
      // 2a3: getfield org/rusherhack/client/impl/Module_1C12D4.Щ Ljava/util/HashSet;
      // 2a6: ldc2_w 6066409633908434887
      // 2a9: lload 2
      // 2aa: pop2
      // 2ab: pop2
      // 2ac: invokevirtual java/util/HashSet.iterator ()Ljava/util/Iterator;
      // 2af: astore 9
      // 2b1: aload 9
      // 2b3: ldc2_w 6068278309338842586
      // 2b6: lload 2
      // 2b7: pop2
      // 2b8: pop2
      // 2b9: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 2be: ifeq 376
      // 2c1: aload 9
      // 2c3: ldc2_w 6066618542165540545
      // 2c6: lload 2
      // 2c7: pop2
      // 2c8: pop2
      // 2c9: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 2ce: checkcast net/minecraft/class_1923
      // 2d1: astore 10
      // 2d3: aload 8
      // 2d5: ldc2_w 6056978560672381564
      // 2d8: lload 2
      // 2d9: pop2
      // 2da: pop2
      // 2db: invokevirtual net/minecraft/class_2382.method_10263 ()I
      // 2de: aload 10
      // 2e0: ldc2_w 6066016897366745813
      // 2e3: lload 2
      // 2e4: pop2
      // 2e5: pop2
      // 2e6: invokevirtual net/minecraft/class_1923.method_8326 ()I
      // 2e9: aload 4
      // 2eb: ifnull 307
      // 2ee: if_icmplt 2b1
      // 2f1: aload 8
      // 2f3: ldc2_w 6056978560672381564
      // 2f6: lload 2
      // 2f7: pop2
      // 2f8: pop2
      // 2f9: invokevirtual net/minecraft/class_2382.method_10263 ()I
      // 2fc: aload 10
      // 2fe: ldc2_w 6069426679027222981
      // 301: lload 2
      // 302: pop2
      // 303: pop2
      // 304: invokevirtual net/minecraft/class_1923.method_8327 ()I
      // 307: aload 4
      // 309: ifnull 335
      // 30c: if_icmpgt 2b1
      // 30f: goto 31f
      // 312: ldc2_w 6063529813390215678
      // 315: lload 2
      // 316: pop2
      // 317: pop2
      // 318: checkcast java/lang/Throwable
      // 31b: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 31e: athrow
      // 31f: aload 8
      // 321: ldc2_w 6065016270313514245
      // 324: lload 2
      // 325: pop2
      // 326: pop2
      // 327: invokevirtual net/minecraft/class_2382.method_10260 ()I
      // 32a: aload 10
      // 32c: ldc2_w 6069724478775172170
      // 32f: lload 2
      // 330: pop2
      // 331: pop2
      // 332: invokevirtual net/minecraft/class_1923.method_8328 ()I
      // 335: aload 4
      // 337: ifnull 363
      // 33a: if_icmplt 2b1
      // 33d: goto 34d
      // 340: ldc2_w 6063529813390215678
      // 343: lload 2
      // 344: pop2
      // 345: pop2
      // 346: checkcast java/lang/Throwable
      // 349: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 34c: athrow
      // 34d: aload 8
      // 34f: ldc2_w 6065016270313514245
      // 352: lload 2
      // 353: pop2
      // 354: pop2
      // 355: invokevirtual net/minecraft/class_2382.method_10260 ()I
      // 358: aload 10
      // 35a: ldc2_w 6075557446063669237
      // 35d: lload 2
      // 35e: pop2
      // 35f: pop2
      // 360: invokevirtual net/minecraft/class_1923.method_8329 ()I
      // 363: if_icmpgt 2b1
      // 366: bipush 2
      // 367: bipush 3
      // 368: ixor
      // 369: dup
      // 36a: dup
      // 36b: pop2
      // 36c: dup
      // 36d: istore 0
      // 36e: aload 4
      // 370: ifnull 2de
      // 373: goto 377
      // 376: iload 0
      // 377: ifne 3ff
      // 37a: aload 5
      // 37c: dup
      // 37d: bipush 3
      // 37e: bipush 5
      // 37f: iand
      // 380: dup
      // 381: dup
      // 382: pop2
      // 383: ldc2_w 6070637302206451658
      // 386: lload 2
      // 387: pop2
      // 388: pop2
      // 389: putfield org/rusherhack/client/impl/Module_1C12D4.ѳ Z
      // 38c: goto 39c
      // 38f: ldc2_w 6063529813390215678
      // 392: lload 2
      // 393: pop2
      // 394: pop2
      // 395: checkcast java/lang/Throwable
      // 398: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 39b: athrow
      // 39c: ldc2_w 6065859129160518665
      // 39f: lload 2
      // 3a0: pop2
      // 3a1: pop2
      // 3a2: getfield org/rusherhack/client/impl/Module_1C12D4.ȋ Ljava/util/Queue;
      // 3a5: ldc2_w 6062746652636880014
      // 3a8: lload 2
      // 3a9: pop2
      // 3aa: pop2
      // 3ab: invokeinterface java/util/Collection.isEmpty ()Z 1
      // 3b0: ifne 3ff
      // 3b3: aload 5
      // 3b5: ldc2_w 6065859129160518665
      // 3b8: lload 2
      // 3b9: pop2
      // 3ba: pop2
      // 3bb: getfield org/rusherhack/client/impl/Module_1C12D4.ȋ Ljava/util/Queue;
      // 3be: ldc2_w 6063926299560658893
      // 3c1: lload 2
      // 3c2: pop2
      // 3c3: pop2
      // 3c4: invokeinterface java/util/Queue.poll ()Ljava/lang/Object; 1
      // 3c9: checkcast net/minecraft/class_2596
      // 3cc: ldc2_w 6055273879171692527
      // 3cf: lload 2
      // 3d0: pop2
      // 3d1: pop2
      // 3d2: checkcast net/minecraft/class_2596
      // 3d5: invokestatic org/rusherhack/client/impl/Module_425F2B.ƫ (Lnet/minecraft/class_2596;)V
      // 3d8: aload 5
      // 3da: aload 4
      // 3dc: ifnull 401
      // 3df: goto 3ef
      // 3e2: ldc2_w 6063529813390215678
      // 3e5: lload 2
      // 3e6: pop2
      // 3e7: pop2
      // 3e8: checkcast java/lang/Throwable
      // 3eb: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 3ee: athrow
      // 3ef: goto 39c
      // 3f2: ldc2_w 6063529813390215678
      // 3f5: lload 2
      // 3f6: pop2
      // 3f7: pop2
      // 3f8: checkcast java/lang/Throwable
      // 3fb: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 3fe: athrow
      // 3ff: aload 5
      // 401: ldc2_w 6070637302206451658
      // 404: lload 2
      // 405: pop2
      // 406: pop2
      // 407: getfield org/rusherhack/client/impl/Module_1C12D4.ѳ Z
      // 40a: aload 4
      // 40c: ifnull 474
      // 40f: ifeq 46a
      // 412: goto 422
      // 415: ldc2_w 6063529813390215678
      // 418: lload 2
      // 419: pop2
      // 41a: pop2
      // 41b: checkcast java/lang/Throwable
      // 41e: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 421: athrow
      // 422: bipush 5
      // 423: bipush 3
      // 424: ishr
      // 425: aload 5
      // 427: dup
      // 428: dup_x2
      // 429: bipush -1
      // 42a: aload 5
      // 42c: bipush 3
      // 42d: bipush 4
      // 42e: iand
      // 42f: bipush 1
      // 430: dup
      // 431: pop2
      // 432: ldc2_w 6070254744528869774
      // 435: lload 2
      // 436: pop2
      // 437: pop2
      // 438: putfield org/rusherhack/client/impl/Module_1C12D4.ϗ Z
      // 43b: bipush 1
      // 43c: dup
      // 43d: pop2
      // 43e: ldc2_w 6063978630383756340
      // 441: lload 2
      // 442: pop2
      // 443: pop2
      // 444: putfield org/rusherhack/client/impl/Module_1C12D4.Ɇ I
      // 447: ldc2_w 6066642221897159854
      // 44a: lload 2
      // 44b: pop2
      // 44c: pop2
      // 44d: invokevirtual org/rusherhack/client/impl/Module_1C12D4.ʛ ()V
      // 450: bipush 1
      // 451: dup
      // 452: pop2
      // 453: ldc2_w 6070637302206451658
      // 456: lload 2
      // 457: pop2
      // 458: pop2
      // 459: putfield org/rusherhack/client/impl/Module_1C12D4.ѳ Z
      // 45c: return
      // 45d: ldc2_w 6063529813390215678
      // 460: lload 2
      // 461: pop2
      // 462: pop2
      // 463: checkcast java/lang/Throwable
      // 466: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 469: athrow
      // 46a: aload 1
      // 46b: ldc2_w 6070365414891303712
      // 46e: lload 2
      // 46f: pop2
      // 470: pop2
      // 471: invokevirtual net/minecraft/class_1309.method_6128 ()Z
      // 474: aload 4
      // 476: ifnull 4bc
      // 479: ifne 4d4
      // 47c: goto 48c
      // 47f: ldc2_w 6063529813390215678
      // 482: lload 2
      // 483: pop2
      // 484: pop2
      // 485: checkcast java/lang/Throwable
      // 488: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 48b: athrow
      // 48c: aload 5
      // 48e: ldc2_w 6069768141957353705
      // 491: lload 2
      // 492: pop2
      // 493: pop2
      // 494: getfield org/rusherhack/client/impl/Module_1C12D4.ѱ Lorg/rusherhack/core/setting/BooleanSetting;
      // 497: ldc2_w 6070334126055180877
      // 49a: lload 2
      // 49b: pop2
      // 49c: pop2
      // 49d: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 4a0: checkcast java/lang/Boolean
      // 4a3: ldc2_w 6055094853739849909
      // 4a6: lload 2
      // 4a7: pop2
      // 4a8: pop2
      // 4a9: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 4ac: goto 4bc
      // 4af: ldc2_w 6063529813390215678
      // 4b2: lload 2
      // 4b3: pop2
      // 4b4: pop2
      // 4b5: checkcast java/lang/Throwable
      // 4b8: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 4bb: athrow
      // 4bc: aload 4
      // 4be: ifnull 617
      // 4c1: ifeq 60d
      // 4c4: goto 4d4
      // 4c7: ldc2_w 6063529813390215678
      // 4ca: lload 2
      // 4cb: pop2
      // 4cc: pop2
      // 4cd: checkcast java/lang/Throwable
      // 4d0: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 4d3: athrow
      // 4d4: ldc2_w 6067349611104570684
      // 4d7: lload 2
      // 4d8: pop2
      // 4d9: pop2
      // 4da: invokestatic org/rusherhack/client/api/utils/WorldUtils.getEntities ()Ljava/util/List;
      // 4dd: ldc2_w 6070001271659882073
      // 4e0: lload 2
      // 4e1: pop2
      // 4e2: pop2
      // 4e3: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 4e8: goto 4f8
      // 4eb: ldc2_w 6063529813390215678
      // 4ee: lload 2
      // 4ef: pop2
      // 4f0: pop2
      // 4f1: checkcast java/lang/Throwable
      // 4f4: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 4f7: athrow
      // 4f8: astore 0
      // 4f9: aload 0
      // 4fa: ldc2_w 6068278309338842586
      // 4fd: lload 2
      // 4fe: pop2
      // 4ff: pop2
      // 500: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 505: ifeq 60d
      // 508: aload 0
      // 509: ldc2_w 6066618542165540545
      // 50c: lload 2
      // 50d: pop2
      // 50e: pop2
      // 50f: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 514: checkcast net/minecraft/class_1297
      // 517: dup
      // 518: astore 6
      // 51a: aload 4
      // 51c: ifnull 54c
      // 51f: instanceof net/minecraft/class_1671
      // 522: aload 4
      // 524: ifnull 617
      // 527: goto 537
      // 52a: ldc2_w 6063529813390215678
      // 52d: lload 2
      // 52e: pop2
      // 52f: pop2
      // 530: checkcast java/lang/Throwable
      // 533: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 536: athrow
      // 537: ifeq 4f9
      // 53a: goto 54a
      // 53d: ldc2_w 6063529813390215678
      // 540: lload 2
      // 541: pop2
      // 542: pop2
      // 543: checkcast java/lang/Throwable
      // 546: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 549: athrow
      // 54a: aload 6
      // 54c: checkcast net/minecraft/class_1671
      // 54f: dup
      // 550: astore 7
      // 552: checkcast org/rusherhack/client/api/accessors/entity/IMixinFireworkRocketEntity
      // 555: dup
      // 556: astore 8
      // 558: ldc2_w 6064450423326368867
      // 55b: lload 2
      // 55c: pop2
      // 55d: pop2
      // 55e: invokeinterface org/rusherhack/client/api/accessors/entity/IMixinFireworkRocketEntity.getAttachedEntity ()Lnet/minecraft/class_1309; 1
      // 563: ifnull 4f9
      // 566: aload 8
      // 568: ldc2_w 6064450423326368867
      // 56b: lload 2
      // 56c: pop2
      // 56d: pop2
      // 56e: invokeinterface org/rusherhack/client/api/accessors/entity/IMixinFireworkRocketEntity.getAttachedEntity ()Lnet/minecraft/class_1309; 1
      // 573: aload 1
      // 574: ldc2_w 6067946171263571461
      // 577: lload 2
      // 578: pop2
      // 579: pop2
      // 57a: invokevirtual net/minecraft/class_1297.equals (Ljava/lang/Object;)Z
      // 57d: aload 4
      // 57f: ifnull 505
      // 582: aload 4
      // 584: ifnull 5cb
      // 587: ifne 5ab
      // 58a: goto 59a
      // 58d: ldc2_w 6063529813390215678
      // 590: lload 2
      // 591: pop2
      // 592: pop2
      // 593: checkcast java/lang/Throwable
      // 596: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 599: athrow
      // 59a: aload 0
      // 59b: goto 4fa
      // 59e: ldc2_w 6063529813390215678
      // 5a1: lload 2
      // 5a2: pop2
      // 5a3: pop2
      // 5a4: checkcast java/lang/Throwable
      // 5a7: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 5aa: athrow
      // 5ab: aload 5
      // 5ad: aload 4
      // 5af: ifnull 5f7
      // 5b2: ldc2_w 6063978630383756340
      // 5b5: lload 2
      // 5b6: pop2
      // 5b7: pop2
      // 5b8: getfield org/rusherhack/client/impl/Module_1C12D4.Ɇ I
      // 5bb: goto 5cb
      // 5be: ldc2_w 6063529813390215678
      // 5c1: lload 2
      // 5c2: pop2
      // 5c3: pop2
      // 5c4: checkcast java/lang/Throwable
      // 5c7: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 5ca: athrow
      // 5cb: bipush -1
      // 5cc: bipush 1
      // 5cd: dup
      // 5ce: pop2
      // 5cf: if_icmpeq 5e0
      // 5d2: return
      // 5d3: ldc2_w 6063529813390215678
      // 5d6: lload 2
      // 5d7: pop2
      // 5d8: pop2
      // 5d9: checkcast java/lang/Throwable
      // 5dc: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 5df: athrow
      // 5e0: aload 5
      // 5e2: dup
      // 5e3: aload 7
      // 5e5: ldc2_w 6065428322333875519
      // 5e8: lload 2
      // 5e9: pop2
      // 5ea: pop2
      // 5eb: invokevirtual net/minecraft/class_1297.method_5628 ()I
      // 5ee: ldc2_w 6063978630383756340
      // 5f1: lload 2
      // 5f2: pop2
      // 5f3: pop2
      // 5f4: putfield org/rusherhack/client/impl/Module_1C12D4.Ɇ I
      // 5f7: ldc2_w 6069326883445080124
      // 5fa: lload 2
      // 5fb: pop2
      // 5fc: pop2
      // 5fd: getfield org/rusherhack/client/impl/Module_1C12D4.á Lorg/rusherhack/core/utils/Timer;
      // 600: ldc2_w 6068373402410485444
      // 603: lload 2
      // 604: pop2
      // 605: pop2
      // 606: invokevirtual org/rusherhack/core/utils/Timer.reset ()V
      // 609: aload 0
      // 60a: goto 4fa
      // 60d: aload 1
      // 60e: ldc2_w 6070365414891303712
      // 611: lload 2
      // 612: pop2
      // 613: pop2
      // 614: invokevirtual net/minecraft/class_1309.method_6128 ()Z
      // 617: aload 4
      // 619: ifnull 65f
      // 61c: ifeq 69c
      // 61f: goto 62f
      // 622: ldc2_w 6063529813390215678
      // 625: lload 2
      // 626: pop2
      // 627: pop2
      // 628: checkcast java/lang/Throwable
      // 62b: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 62e: athrow
      // 62f: aload 5
      // 631: ldc2_w 6069655167300397233
      // 634: lload 2
      // 635: pop2
      // 636: pop2
      // 637: getfield org/rusherhack/client/impl/Module_1C12D4.v Lorg/rusherhack/core/setting/BooleanSetting;
      // 63a: ldc2_w 6070334126055180877
      // 63d: lload 2
      // 63e: pop2
      // 63f: pop2
      // 640: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 643: checkcast java/lang/Boolean
      // 646: ldc2_w 6055094853739849909
      // 649: lload 2
      // 64a: pop2
      // 64b: pop2
      // 64c: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 64f: goto 65f
      // 652: ldc2_w 6063529813390215678
      // 655: lload 2
      // 656: pop2
      // 657: pop2
      // 658: checkcast java/lang/Throwable
      // 65b: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 65e: athrow
      // 65f: ifeq 69c
      // 662: ldc2_w 6076396793345160561
      // 665: lload 2
      // 666: pop2
      // 667: pop2
      // 668: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 66b: ldc2_w 6069820334302239717
      // 66e: lload 2
      // 66f: pop2
      // 670: pop2
      // 671: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 674: aload 4
      // 676: ifnull 6af
      // 679: goto 689
      // 67c: ldc2_w 6063529813390215678
      // 67f: lload 2
      // 680: pop2
      // 681: pop2
      // 682: checkcast java/lang/Throwable
      // 685: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 688: athrow
      // 689: ifnonnull 69d
      // 68c: goto 69c
      // 68f: ldc2_w 6063529813390215678
      // 692: lload 2
      // 693: pop2
      // 694: pop2
      // 695: checkcast java/lang/Throwable
      // 698: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 69b: athrow
      // 69c: return
      // 69d: ldc2_w 6076396793345160561
      // 6a0: lload 2
      // 6a1: pop2
      // 6a2: pop2
      // 6a3: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 6a6: ldc2_w 6069820334302239717
      // 6a9: lload 2
      // 6aa: pop2
      // 6ab: pop2
      // 6ac: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 6af: new net/minecraft/class_3959
      // 6b2: dup
      // 6b3: aload 1
      // 6b4: ldc2_w 6070196122714534149
      // 6b7: lload 2
      // 6b8: pop2
      // 6b9: pop2
      // 6ba: invokevirtual net/minecraft/class_1297.method_73189 ()Lnet/minecraft/class_243;
      // 6bd: aload 1
      // 6be: ldc2_w 6070196122714534149
      // 6c1: lload 2
      // 6c2: pop2
      // 6c3: pop2
      // 6c4: invokevirtual net/minecraft/class_1297.method_73189 ()Lnet/minecraft/class_243;
      // 6c7: ldc2_w -0.05
      // 6ca: dconst_0
      // 6cb: dup2_x2
      // 6cc: ldc2_w 6056191817493774301
      // 6cf: lload 2
      // 6d0: pop2
      // 6d1: pop2
      // 6d2: invokevirtual net/minecraft/class_243.method_1031 (DDD)Lnet/minecraft/class_243;
      // 6d5: ldc2_w 6067564367449011136
      // 6d8: lload 2
      // 6d9: pop2
      // 6da: pop2
      // 6db: getstatic net/minecraft/class_3959$class_3960.field_17558 Lnet/minecraft/class_3959$class_3960;
      // 6de: ldc2_w 6067303079390358320
      // 6e1: lload 2
      // 6e2: pop2
      // 6e3: pop2
      // 6e4: getstatic net/minecraft/class_3959$class_242.field_1348 Lnet/minecraft/class_3959$class_242;
      // 6e7: aload 1
      // 6e8: invokespecial net/minecraft/class_3959.<init> (Lnet/minecraft/class_243;Lnet/minecraft/class_243;Lnet/minecraft/class_3959$class_3960;Lnet/minecraft/class_3959$class_242;Lnet/minecraft/class_1297;)V
      // 6eb: ldc2_w 6075469151033213402
      // 6ee: lload 2
      // 6ef: pop2
      // 6f0: pop2
      // 6f1: checkcast net/minecraft/class_3959
      // 6f4: invokeinterface net/minecraft/class_1922.method_17742 (Lnet/minecraft/class_3959;)Lnet/minecraft/class_3965; 2
      // 6f9: ldc2_w 6055767931948698757
      // 6fc: lload 2
      // 6fd: pop2
      // 6fe: pop2
      // 6ff: invokevirtual net/minecraft/class_3965.method_17783 ()Lnet/minecraft/class_239$class_240;
      // 702: ldc2_w 6062254630160988987
      // 705: lload 2
      // 706: pop2
      // 707: pop2
      // 708: getstatic net/minecraft/class_239$class_240.field_1332 Lnet/minecraft/class_239$class_240;
      // 70b: if_acmpne 773
      // 70e: aload 1
      // 70f: dup
      // 710: dup_x1
      // 711: dconst_0
      // 712: dup2
      // 713: dup2_x2
      // 714: ldc2_w 6056513506710708761
      // 717: lload 2
      // 718: pop2
      // 719: pop2
      // 71a: invokevirtual net/minecraft/class_1297.method_18800 (DDD)V
      // 71d: ldc2_w 6076302218707376138
      // 720: lload 2
      // 721: pop2
      // 722: pop2
      // 723: invokevirtual net/minecraft/class_1309.method_66281 ()V
      // 726: ldc2_w 6076128162812133284
      // 729: lload 2
      // 72a: pop2
      // 72b: pop2
      // 72c: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 72f: new net/minecraft/class_2828$class_5911
      // 732: dup
      // 733: bipush 4
      // 734: bipush 5
      // 735: ixor
      // 736: dup
      // 737: dup
      // 738: pop2
      // 739: ldc2_w 6076396793345160561
      // 73c: lload 2
      // 73d: pop2
      // 73e: pop2
      // 73f: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 742: ldc2_w 6065156431293735341
      // 745: lload 2
      // 746: pop2
      // 747: pop2
      // 748: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 74b: ldc2_w 6065007681569849870
      // 74e: lload 2
      // 74f: pop2
      // 750: pop2
      // 751: getfield net/minecraft/class_1297.field_5976 Z
      // 754: invokespecial net/minecraft/class_2828$class_5911.<init> (ZZ)V
      // 757: ldc2_w 6062625179362620012
      // 75a: lload 2
      // 75b: pop2
      // 75c: pop2
      // 75d: checkcast net/minecraft/class_2596
      // 760: invokevirtual net/minecraft/class_8673.method_52787 (Lnet/minecraft/class_2596;)V
      // 763: goto 773
      // 766: ldc2_w 6063529813390215678
      // 769: lload 2
      // 76a: pop2
      // 76b: pop2
      // 76c: checkcast java/lang/Throwable
      // 76f: invokestatic org/rusherhack/client/impl/Module_1C12D4.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 772: athrow
      // 773: return
   }

   private void ʛ() {
      long var1 = a ^ 34796894747032L;
      Module_1C12D4 var4 = this;
      long var10000 = -5347142844758392855L;
      Setting[] var12 = Module_C7F15E.Ã();
      long var10001 = -5349558841000661811L;
      List var19 = WorldUtils.getEntities();
      long var10002 = -5346340930329770072L;
      Iterator var11 = var19.iterator();
      Setting[] var3 = var12;

      label59:
      while (true) {
         Iterator var13 = var11;

         class_1297 var5;
         while (true) {
            var10001 = -5348068296061262805L;
            if (!var13.hasNext()) {
               return;
            }

            var10001 = -5349722568369119440L;
            class_1297 var14 = var5 = (class_1297)var11.next();

            label42: {
               try {
                  if (var3 == null) {
                     break label42;
                  }

                  if (!(var14 instanceof class_1671)) {
                     continue label59;
                  }
               } catch (ArrayIndexOutOfBoundsException var8) {
                  var10001 = -5344366492165494769L;
                  throw a(var8);
               }

               var14 = var5;
            }

            IMixinFireworkRocketEntity var6;
            IMixinFireworkRocketEntity var15 = var6 = (IMixinFireworkRocketEntity)((class_1671)var14);

            label49: {
               try {
                  var10001 = -5343446983360051822L;
                  var16 = var15.getAttachedEntity();
                  if (var3 == null) {
                     break label49;
                  }

                  if (var16 == null) {
                     continue label59;
                  }
               } catch (ArrayIndexOutOfBoundsException var9) {
                  var10001 = -5344366492165494769L;
                  throw a(var9);
               }

               var10001 = -5343446983360051822L;
               var16 = var6.getAttachedEntity();
            }

            try {
               var10001 = -5358526609163955072L;
               var10002 = -5342745376127156132L;
               var10002 = -5348958986580281356L;
               if (var16.equals(Globals.mc.field_1724)) {
                  break;
               }

               var13 = var11;
            } catch (ArrayIndexOutOfBoundsException var10) {
               var10001 = -5344366492165494769L;
               throw a(var10);
            }
         }

         try {
            var10000 = -5358526609163955072L;
            var10001 = -5346520770327348716L;
            class_638 var18 = Globals.mc.field_1687;
            var10002 = -5344904885354481198L;
            int var30 = var5.method_5628();
            var10002 = -5344077986393299380L;
            long var36 = -5334007054721684123L;
            var18.method_2945(var30, class_5529.field_26999);
         } catch (ArrayIndexOutOfBoundsException var7) {
            int var28 = 5 >> 2;
            int var10003 = 5 >> 2;
            var10002 = -5343144648486612875L;
            var4.ɻ = (boolean)var28;
            if (var3 == null) {
               return;
            }
         }
      }
   }

   static {
      b();
      long var11 = a ^ 95660907911164L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)((int)(var11 << var14 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[19];
      int var18 = 0;
      String var17 = "\u009e\u0018w¥ªº!\u0090â{$q\u0098\u00017MHæÒ'\u0014;¯ WüÑ¤\u009e'\u0002£\u0010\u0007»%\u0013\u0084\u00920X\\¤ñ\u001a³&TV0\u0015Z\u0005¾\u0099ß÷=º|A5#ªb/Ø\u0088\t\u001dÇö;]üQE%\u000eK\u0083Oÿ\u0019ËÇ\u0099þ\u0012¸Â´\u0007%Ø§Ð×\u0018òNÿìBë{Îa ¹Ô*\u0082ú½4îíªû»Ã© \"\u001d¦\u0080\u0085\u0005Ú¡Ý×7áÅw\u00ad%»½¢Õ\t\u001d^êücX\u0099êT\u0002\u0093 \u0083®\u0010ÛûÝ\u008bÓf¡EE%9\u0090Â\u0081WÅJ\u0091Ì\u001d\bÎ'¸\u0080o\u000fm±\u0018/=þÔÙ¨SwTsFö\u0092õÔ\u0084´k\u0014\u0002R©(\u0090\u0010^\u0006Ný+\"¢Ø'ö\u009bêK1\u0088\n(\u0015Ú\u0098à\u0096½8Ü\u0085¶±ÜrY2ÃÈu\u001f\u0001Î\u001cf\u0096¤C|?å\u0018í)\u001bËÿ¥%5\u001bYPÛÑk\u001bm\u0014Ê4\u0019WJÚ'«2\u0006\u001bÇS2Lyk[Üjêù9\u0094ý\u009cÔ\u000eöp{oêä¢\u0096Ûêî+qëÀ\u0080\u0001$åF\u008dÛÌÍ\u0088:¼~\u009aÖ\u0090\u0090\u0086\u0085ëÑ]Î¶¢\u009aÂk\u0083}G(Ê·zú#NHôËæÔÊbÌ3F+\bJU\u0004w×\u000fvòá©t¡Ñ\u009a\u00ad\u0000ó-«Pd/ í\u0080=Sm\\ÎËÞ\u0083I\u0005úÏ²\u0085\u0093ó\u0017@/Á\u008d!\u0010\u001d\u0002Ö\u0095<Úâ ô\u0006\u0091\n`æþ²Z¿ ¯\u0019_\u00071Ç»õ{x]\u0093E\u0094Ü\u008f\u007fÐ\u0099\u008c\u000exBC\u009aäu\b\t½xþ7J(ÄÚx¯Á+êaa\u0085\u0099âZ½P\u0093*Ä¾\u0083«=Û×Äe\u008f½;Ú:º\u009e-Ä;ìô\u001bÖc[\u0081bEº\nG±\u0096\u00ad\u009f?{uÒË\rÇ\u0084SV°ª\u0015t\u009c\u001eVºVF]ÙHb-\u0087#p2\u0011\u001bJ±U?ØÏÏáà}$úÜE{\u0007Ó¼ÀlV\u0014õ\u0093 \u0090P\u0084Ú\u0019ë\u0007\u0098Äa\u0013\u0097uä\nò:\u0005\u0019©óà¶\t\u0018æ\u001f\u0095É×¼ëP\u0004o\u001b\u0082G\"mE\u001b\u008aÂY\u009døDrûh\u0085A¥Ýü\u001c¬K\u0015J¨\u0005\u0090ïÔ%È:k\u001c2¡ð\u009fÐ¡\u008e3@Î[ªÂ\u0087#ü\r\u009c1¡×ÍÎÄ]{Û©?©÷\u0012\u0089þ2\u0016\u0097\flÛ\u001eÿ ÿ?þ\u001d±\u000e<É\u0090\u008e[(=â\f\u000b¡[Du^\u0001`G%§ñ\u001fzã~ö";
      int var19 = "\u009e\u0018w¥ªº!\u0090â{$q\u0098\u00017MHæÒ'\u0014;¯ WüÑ¤\u009e'\u0002£\u0010\u0007»%\u0013\u0084\u00920X\\¤ñ\u001a³&TV0\u0015Z\u0005¾\u0099ß÷=º|A5#ªb/Ø\u0088\t\u001dÇö;]üQE%\u000eK\u0083Oÿ\u0019ËÇ\u0099þ\u0012¸Â´\u0007%Ø§Ð×\u0018òNÿìBë{Îa ¹Ô*\u0082ú½4îíªû»Ã© \"\u001d¦\u0080\u0085\u0005Ú¡Ý×7áÅw\u00ad%»½¢Õ\t\u001d^êücX\u0099êT\u0002\u0093 \u0083®\u0010ÛûÝ\u008bÓf¡EE%9\u0090Â\u0081WÅJ\u0091Ì\u001d\bÎ'¸\u0080o\u000fm±\u0018/=þÔÙ¨SwTsFö\u0092õÔ\u0084´k\u0014\u0002R©(\u0090\u0010^\u0006Ný+\"¢Ø'ö\u009bêK1\u0088\n(\u0015Ú\u0098à\u0096½8Ü\u0085¶±ÜrY2ÃÈu\u001f\u0001Î\u001cf\u0096¤C|?å\u0018í)\u001bËÿ¥%5\u001bYPÛÑk\u001bm\u0014Ê4\u0019WJÚ'«2\u0006\u001bÇS2Lyk[Üjêù9\u0094ý\u009cÔ\u000eöp{oêä¢\u0096Ûêî+qëÀ\u0080\u0001$åF\u008dÛÌÍ\u0088:¼~\u009aÖ\u0090\u0090\u0086\u0085ëÑ]Î¶¢\u009aÂk\u0083}G(Ê·zú#NHôËæÔÊbÌ3F+\bJU\u0004w×\u000fvòá©t¡Ñ\u009a\u00ad\u0000ó-«Pd/ í\u0080=Sm\\ÎËÞ\u0083I\u0005úÏ²\u0085\u0093ó\u0017@/Á\u008d!\u0010\u001d\u0002Ö\u0095<Úâ ô\u0006\u0091\n`æþ²Z¿ ¯\u0019_\u00071Ç»õ{x]\u0093E\u0094Ü\u008f\u007fÐ\u0099\u008c\u000exBC\u009aäu\b\t½xþ7J(ÄÚx¯Á+êaa\u0085\u0099âZ½P\u0093*Ä¾\u0083«=Û×Äe\u008f½;Ú:º\u009e-Ä;ìô\u001bÖc[\u0081bEº\nG±\u0096\u00ad\u009f?{uÒË\rÇ\u0084SV°ª\u0015t\u009c\u001eVºVF]ÙHb-\u0087#p2\u0011\u001bJ±U?ØÏÏáà}$úÜE{\u0007Ó¼ÀlV\u0014õ\u0093 \u0090P\u0084Ú\u0019ë\u0007\u0098Äa\u0013\u0097uä\nò:\u0005\u0019©óà¶\t\u0018æ\u001f\u0095É×¼ëP\u0004o\u001b\u0082G\"mE\u001b\u008aÂY\u009døDrûh\u0085A¥Ýü\u001c¬K\u0015J¨\u0005\u0090ïÔ%È:k\u001c2¡ð\u009fÐ¡\u008e3@Î[ªÂ\u0087#ü\r\u009c1¡×ÍÎÄ]{Û©?©÷\u0012\u0089þ2\u0016\u0097\flÛ\u001eÿ ÿ?þ\u001d±\u000e<É\u0090\u008e[(=â\f\u000b¡[Du^\u0001`G%§ñ\u001fzã~ö"
         .length();
      char var16 = ' ';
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
                     b = var20;
                     c = new String[19];
                     i = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var11 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[10];
                     int var3 = 0;
                     String var4 = "!2±\b.§M\u000e\u0019}æ§¾¯ÝÆ\u0019Û¹\u0002±Ð\u009b\u0082\th&f%\u0014N\u009dÕæ]\u008bÝ\u0015Ô0»ï\u001dàè\t$õO=fN\u000b\u0090\u0090\u0002cg ¹^.i$";
                     int var5 = "!2±\b.§M\u000e\u0019}æ§¾¯ÝÆ\u0019Û¹\u0002±Ð\u009b\u0082\th&f%\u0014N\u009dÕæ]\u008bÝ\u0015Ô0»ï\u001dàè\t$õO=fN\u000b\u0090\u0090\u0002cg ¹^.i$"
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
                                    f = var6;
                                    g = new Integer[10];
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var45;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "Q86CÌS¸ööwmr\\´+t";
                                 var5 = "Q86CÌS¸ööwmr\\´+t".length();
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

                  var17 = "\u008ctþ¨ãÅ\u007fÝviéì¼\u001e\u0084ì\u0010b\u008fV^\u0010ÌgÊV\u008d\u0080\u0013\u0084ÊI#";
                  var19 = "\u008ctþ¨ãÅ\u007fÝviéì¼\u001e\u0084ì\u0010b\u008fV^\u0010ÌgÊV\u008d\u0080\u0013\u0084ÊI#".length();
                  var16 = 16;
                  var24 = -1;
            }

            var25 = var17.substring(++var24, var24 + var16);
            var10001 = 0;
         }
      }
   }

   private static Throwable a(Throwable var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 12709;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_1C12D4", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_1C12D4" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 29071;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_1C12D4", var14);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_1C12D4" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 35;
               case 1 -> 11;
               case 2 -> 14;
               case 3 -> 59;
               case 4 -> 47;
               case 5 -> 13;
               case 6 -> 10;
               case 7 -> 63;
               case 8 -> 32;
               case 9 -> 54;
               case 10 -> 37;
               case 11 -> 23;
               case 12 -> 15;
               case 13 -> 26;
               case 14 -> 36;
               case 15 -> 4;
               case 16 -> 57;
               case 17 -> 12;
               case 18 -> 58;
               case 19 -> 44;
               case 20 -> 1;
               case 21 -> 20;
               case 22 -> 52;
               case 23 -> 29;
               case 24 -> 43;
               case 25 -> 18;
               case 26 -> 55;
               case 27 -> 39;
               case 28 -> 40;
               case 29 -> 46;
               case 30 -> 30;
               case 31 -> 45;
               case 32 -> 16;
               case 33 -> 41;
               case 34 -> 49;
               case 35 -> 38;
               case 36 -> 27;
               case 37 -> 51;
               case 38 -> 8;
               case 39 -> 17;
               case 40 -> 21;
               case 41 -> 24;
               case 42 -> 7;
               case 43 -> 31;
               case 44 -> 60;
               case 45 -> 9;
               case 46 -> 62;
               case 47 -> 19;
               case 48 -> 53;
               case 49 -> 42;
               case 50 -> 5;
               case 51 -> 33;
               case 52 -> 56;
               case 53 -> 2;
               case 54 -> 61;
               case 55 -> 6;
               case 56 -> 48;
               case 57 -> 34;
               case 58 -> 50;
               case 59 -> 22;
               case 60 -> 0;
               case 61 -> 3;
               case 62 -> 28;
               default -> 25;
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
      j[0] = ">\n\u0014v\u0016\\\"\u0010\u0016*\fH2\u0013];\b@4\u0016\u0007v\u0005Y8V\u0006,\rE\"V:6\u0012L?\f\u001c*\u001d|%\u0011\u001f+";
      j[1] = int.class;
      k[1] = "java/lang/Integer";
      j[2] = void.class;
      k[2] = "java/lang/Void";
      j[3] = "\u0007?}3Vp\u001b%\u007foLd\u000b&4~Hl\r#n3Mh\u0018!4Є";
      j[4] = "+GWpX\u0013 HF?\"\u00173IVp\u0014\u0013$";
      j[5] = "/:FU(+3 D\t2?##\u000f\u00185,%fR\u001e.*)&FU\u00181/$D\u001a4\r%<U\u001249";
      j[6] = "\u0018\u007f\u0016\u0015[n\u0004e\u0014IAz\u0014f_XEr\u0012c\u0005\u0015Hk\u001e#\u0010XJ~\u0004~\u001eIZ5\u0000b\u0003WM5>@\u0018C@u4a\u0018^Go;h\u0007^E";
      j[7] = "x\u0006\u000bg0\bx\u0006\u001c;<\u0007bM\u001c%<\u0012e<H{mS";
      j[8] = "1\fJR\u001941\f]\u000e\u0015;+G]\u0010\u0015.,6\rMD";
      j[9] = "GUuENNGUb\u0019BA]\u001eb\u0007BTZo6_\u0015";
      j[10] = "\u0003]ZWG+\u001fGX\u000b]?\u000fD\u0013\u001aZ,\t\u0001N\u001cA*\u0005AZWf;\u0018[T\u0017R";
      j[11] = "\u0012\u0005;cFN\u0019\n*,'@\u0012\u0001.v";
      j[12] = "q SL'Aq D\u0010+NkkD\u000e+[l\u001a\u0016Zz\u001a";
      j[13] = "V2m\u0017AvV2zKMyLyzUMlK\b(\u000e\u0015-";
      j[14] = "\u0019m\u0010\"\u0007k\u0019m\u0007~\u000bd\u0003&\u0007`\u000bq\u0004WR?\\";
      j[15] = "\u0002\u001d,\u0018\u0016?\u0002\u001d;D\u001a0\u0018V;Z\u001a%\u001f'n\u0005C";
      j[16] = "1\u0015?pH):\u001a.?$*4\u0018,p\b";
      j[17] = boolean.class;
      k[17] = "java/lang/Boolean";
      j[18] = "uh\u000e\u000es\u0015ir\fRi\u0001yqGCm\t\u007ft\u001d\u000e`\u0010s4\u001aYr\u0014\u007fwGiR\u0005hl\fRR\u0014{n\f";
      j[19] = float.class;
      k[19] = "java/lang/Float";
      j[20] = "MX\u001c\f)UMX\u000bP%ZW\u0013\u000bN%OPb^\u0011p";
      j[21] = ".\r)\u0011S\u0010.\r>M_\u001f4F>S_\n37o\n\u0007O";
      j[22] = "=likdU=l~7hZ''~)hO V,w?\u0004";
      j[23] = "\u0016wr\"\u0014\f\nmp~\u000e\u0018\u001an;o\n\u0010\u001cka\"\u0007\t\u0010+to\u0005\u001c\nvz~\u0015W\u001ai|i\b\rWLXe\u001e\u0010\u0017H``\u0012\u0010)itu\u0003\u000b>dxi+\u0016\u001d`";
      j[24] = "\tc~D{N\u0015y|\u0018aZ\u0005z7\teR\u0003\u007fmD`V\u0016}7Ě";
      j[25] = ",M f6\u0000\u0005t<|4\\\u001f`,\u007f\u007fM\u0018s*:\"K\u0003u&z6\u0000$d;`8@\u0010:";
      j[26] = "@t\u0013B/#\\n\u0011\u001e57LmZ\u000f1?Jh\u0000B<&F(3\u000024Nj\u0007";
      j[27] = "466(+\n(,4t1\u001e8/\u007fe5\u0016>*%(8\u000f2j\u0003s*\u0017>6\u0019g:\u0014\u001a\u0014\u0018";
      j[28] = "{\u000f(9+Z{\u000f?e'UaD?{'@f5m \u007f\n";
      j[29] = ">\u0016X}/\u000e>\u0016O!#\u0001$]O?#\u0014#,\u001ekzQ";
      j[30] = "K\u0019CG\u0018SW\u0003A\u001b\u0002GG\u0000\n\n\u0006OA\u0005PG\u000bVMEA\u001f\u000fHP\u0018\n\u0007\u000fRS\u0004V\u0002DcR\u000eJ\u001d:GG\u0000A\u001d";
      j[31] = "5Rz~T;)Hx\"N/9K33J'?Ni~G>3\u000eh$O\")\u000eJ?T\">ui9J=";
      j[32] = "-A.\u000bH03I4D*,4T";
      j[33] = "\u0001`q\u001f/\u0011\u001fhkPH\u0010\u000esf\nn\u0016";
      j[34] = "3@s\u001bym/ZqGcy?Y:Vgq9\\`\u001bjh5\u001cuVh}/A{Gx69\\`\\\u007far{Y\\sq2t}Gno3@\u007fgd{7W`pel5Fm";
      j[35] = "F}BFR|F}U\u001a^s\\6U\u0004^f[G\u0007[\u000f,";
      j[36] = "9w\\z|\u00039wK&p\f#<K8p\u0019$M\u0019f(]sqD5b\u0019\b'\u001df(";
      j[37] = "S{ \u001fJ!S{7CF.I07]F;NAe\u0003\u001e\u007f";
      j[38] = "lu,(N-po.tT9`leeS*f).pY6w)8r]?f)\u0018r]?f";
      j[39] = "(\u0010b53f(\u0010ui?i2[uw?|5*'(n;";
      j[40] = "/\\I5%^3FKi?J#E\u0000x;B%@Z56[)\u0000Km2E4]\u0000x;B%@Z5\u0012]%@ZN'O!ZK";
      j[41] = "N[;l\u00131ET*#t3P_*hO";
      j[42] = "}ZC\u000euna@ARozqC\nCkrwFP\u000envbD\nȟ";
      j[43] = ">]pHt-\"Gr\u0014n92D9\u0005j14AcHo5!C9ư";
      j[44] = long.class;
      k[44] = "java/lang/Long";
      j[45] = "_<?Dv\u007fC&=\u0018lkS%v\tkxU`+\u000fp~Y ?DJ\u007f],=\u0018WoD:1\u0004c";
      j[46] = "j\u0019xtd-v\u0003z(~9f\u000019y*`El?b,l\u0005xtS6p\u0006L?b,l\u0005x";
      j[47] = "[0u#4\u001eP?dlI\u000bB%f/";
      j[48] = "E&f/#QE&qs/^_mqm/KX\u001c 9z\u0000\u000f ~`=Ktq*5w";
      j[49] = "Iv^a\u0011\u0010Ul\\=\u000b\u0004Eo\u0017,\u000f\fCjMa\u0002\u0015O*_*\u0002\u0011Sv\\a\u000e\nBqU*M1Ic^#\u0006\u0004Dh\\\u0002\f\u0001Sh\\";
      j[50] = "}?n\"\u0004'c7tmL'y=l*E<9\u000ej&N;t?l&";
      j[51] = "D9\u00123N\u001eD9\u0005oB\u0011^r\u0005qB\u0004Y\u0003T*\u0017D";
      j[52] = ",\u0012T\u0012M\u00040\bVNW\u0010 \u000b\u001d_P\u0003&NVJZ\u001f7NGEO\u0014m%EYQ\u0005\u0000\u0001]_Z\u001d/\u0001QPZ";
      j[53] = double.class;
      k[53] = "java/lang/Double";
      j[54] = "{\u000e8\n^l{\u000e/VRcaE/HRvf4~\u0017\u0000=";
      j[55] = "\r\u001c\u0014\n=y\r\u001c\u0003V1v\u0017W\u0003H1c\u0010&R\u0010c";
      j[56] = "z0@0\\Lz0WlPC`{WrPVg\n\u0007'\u0007\u0010";
      j[57] = "\u0007\"!,+s\u0007\"6p'|\u001di6n'i\u001a\u0018g1\u007f>\n+4q5E[se";
      j[58] = "\u001d\u0003\\f^\u0019\u0001\u0019^:D\r\u0011\u001a\u0015+C\u001e\u0017_N<E\u0000\u0001_o!A\t\u0000";
      j[59] = "0A\u0011T0E.I\u000b\u001bVQ)H4Pj";
      j[60] = "n2uN\u0016br(w\u0012\fvb+<\u0003\b~d.fN\rzq,<Έ";
      j[61] = "\"M\u001c!\u0002\u0011<E\u0006n}\u0011-Y\u000f";
      j[62] = "s[\u001b\u001b*{s[\fG&ti\u0010\fY&ana]\rv*";
      j[63] = "k-4\n1\u0005k-#V=\nqf#H=\u001fv\u0017q\u001dn_";
      j[64] = "h\u000b#\nk=h\u000b4Vg2r@4Hg'u1d\u001d3m\"\r;Eu'Y\\c\u0016";
      j[65] = "+\u0014n\u001b[\u007f7\u000elGAk'\r'VEc!\b}\u001bHz-HlCLd0\u0015'EEk=\u0003{\u001bl|!\b}eEk=\u0003{`Yn%\u0012l";
      j[66] = "\u001b-zu\u0002\t\u001b-m)\u000e\u0006\u0001fm7\u000e\u0013\u0006\u0017?mXQ";
      j[67] = "P+\u0010rtFP+\u0007.xIJ`\u00070x\\M\u0011We,\u0016\u001a-\b=j\\a}]j)";
      j[68] = "\u00121-0*z\u00121:l&u\bz:r&`\u000f\u000bj'r*";
      j[69] = ":>\u0002(QJ:>\u0015t]E u\u0015j]P'\u0004B6\t\u0013";
      j[70] = ">t!\u007f\u0007\u000f\u0017M=e\u0005S\rY-fNB\nJ+#\u0013D\u0011L'c\u0007\u000f6]:y\tO\u0002\u0003";
      j[71] = "*K\"h216Q 4(%&Rk%,- W1h!4,\u0017##!00K h-+!L)#n\t*]0*%\u0007$M !/6<";
      j[72] = "\u000e7bH5\u0003\u00058s\u0007_\u0000\u00114xL";
      j[73] = "QVh59bMLji#v]O!x'~[J{5*gW\ni~*cKVj5&xZQc~eZQ@zw.";
      j[74] = "\u0011R$qq\u000b8k8ksW\"\u007f(h8F%l.-e@>j\"mq\u000b\u0019{?w\u007fK-%";
      j[75] = "yB,j\u0013DeX.6\tPu[e'\rXs^?j\b\\f\\e6\u0004_rU9jȌ";
      j[76] = "\u0017`\u0014]GW\u001co\u0005\u0012:O\u000fh\f[";
      j[77] = "Ha\u0013Mq/T{\u0011\u0011k;DxZ\u0000o3B}\u0000Mj7W\u007fZϊ";
      j[78] = "F`*:\u0002pZz(f\u0018dJycw\u001clL|9:\u0011u@<(b\u0015k]acd\u001cdPw?:5sL|9Y\u001fsL";
      j[79] = "\u000e{Z\u001f\u0015\n\u0005tKPv\u0007\u0010r";
      j[80] = "l)i-6?l)~q:0vb~o:%q\u0013+;cf";
      j[81] = "\u00159joE4\t#h3_ \u0019 #\"X3\u001fea.P&\u0013%jo~\r\u0015,j$E";
      j[82] = "=\u001cdn\u000f?=\u001cs2\u00030'Ws,\u0003% &\"yTf";
      j[83] = "B\u000e@>[\u0001^\u0014BbA\u0015N\u0017\tsF\u0006HRK\u007fN\u0013D\u0012@>`8B\u001b";
      j[84] = "\u0013\b\b%=sf(\u0003*,<\u0007&\b!(fs";
      j[85] = "\u0013\u0018\u0018|\u0012P\u0013\u0018\u000f \u001e_\tS\u000f>\u001eJ\u000e\"_fN\r";
      j[86] = "-u<u\\\u0006-u+)P\t7>+7P\u001c0Ozl\u0007X";
      j[87] = "U\u001a{'\u0013\fI\u0000y{\t\u0018Y\u00032j\u000e\u000b_Fy\u007f\u0004\u0017NFhp\u0011\u001c\u0014-jl\u000f\r";
      j[88] = "q\u0002A!81m\u0018C}\"%}\u001b\bl&-{\u001eR!#)n\u001c\bj<!p\u0004U!-%s\u0015\bЌ";
      j[89] = "B\u0014L]jeB\u0014[\u0001fjX_[\u001ff\u007f_.\tA>8";
      j[90] = "|o,C\u001fF`u.\u001f\u0005Rpve\u000e\u0001Zvs?C\fCz3.\u001b\b]gne\u001a\u0002A\u007fye(\u001bV}i\u000e\u0003\u0019Zgd";
      j[91] = "(\u001d\u0007\\<Mr\u0014\u0002!vB%\u0006?EjA7~\u001eZoC'@TQ<=6\u0005\u0006_f\u0003|\u000eU!4@%N\u0015N|P-Ed";
      j[92] = "\"L6\u0018HafS:O/qpQ\u001c\fECqA;\u0010Iwg=~\u001fFh|\u0004x\u001cWv-=~\fF(mR6\u001cN#\u001c";
      j[93] = "\n\u0004Q8\u0005\u001bOY@%\u0000uH[M3\u007f\u000fHXA5AEC\u000b?";
      j[94] = "a9\\[~te-\u001bW~\u0004&=\u0007O-C6TZ\u000bqg`%XS}e`TZ_\u007fmf$^K8afT";
      j[95] = "`gN_@X?eK\u0014{ҦZzMG\u0005\fd0F\u0014";
      j[96] = "\u0010P%={\u001b\u0019\n2:ozL\u0007%<c\u0016~Sfc4A)Sb'\u007fDLTb'a\u0004)";
      j[97] = "[&<T7[\u001d6?]^?x\u0011_N$\u0004A5c\b4\u0007H";
      j[98] = "\u0010Lw`~IJEr\u001d4T\bosa%P\u000etpz39\u000eTvc$\u0007D_%\u001dvD\u001d\u001fer>T\u0015\u0014\u0014";
      j[99] = "\u0015Jk]pd\u0012ZdQgYCJqrr6CJw6,:WM5\\\u007f\"\u0016H`6";
      j[100] = ".Qtn\u0007Oy\b~k\u0016to\u0004or\u000b\u0018\u0017T-8\u0005LfVu4\u0007L\u0017\u0006}4X\u000bm\u0014k9\u001dt";
      j[101] = "\u000f\u001aPu\u001c^C\u0005\u001dumT\\\u0000\u0000b\u0001f\u000b@P?]1Z\u0015];\u0012KH\u0003P~m";
      j[102] = ">E=v=}x\u00057x(@b\u0012qs?,PF5(a@>F<p`1<\u001e0r`@>F<p`1<\u001e0r`@>F<p`1<\u001e0r`@>E=v=}x\u00057x(@";
      j[103] = "x*Z\b\u0001z!+\u001e\u001fgr(kD\u0006\u000b@y.\u0015]]\u0017?lF\u001f\f)ug\u0015a";
      j[104] = "\u001b6M_TBD4H\u0014oќ!h\bK\u000f\u0016\u001e6\u000fK\r\u001e";
      j[105] = "]b+e]u\u000f\u007f?peyPh%z\fuif%j\b\u0013\\f|)\u001aiNpqle";
      j[106] = "\u0019\u0002<\fn\u0002\u0014D?L\u0003\r\u001d\u0003`Po?JN<\n\u0003\u0012\u000b\u001d~\\=X\u0000N\u0000Pq\u0007\u0015\u0007a\n\u007f\u0005M\u007f9JjX\u0001\u0010qZbSp";
      j[107] = ":.3\u0016S!>~.\u0006\u0014SƠ\u0013,\u0007Kba\"'\u001eQb\u0003*<\u0015\u001d\"lb,\u001d\u0016S";
      j[108] = "])\u001a~\u000f,\u001bi\u0010p\u001a\u0011\nrG\u007f\u0006F](\u0017\"j(]\"I#\u001b*\u0005.K#";
      j[109] = "\u0003Z>\u000bO>\\X;@tѐ9V/LJ~CD9A\u000f";
      j[110] = "*\u007fnb\\\bu}k)gÑ\u0010bmz\u0019\\.(f)";
      j[111] = "\r\u001b$9\u0016nA\u0004i9gd^\u0001t.\u000bV\rD-yg{\b\u0004+'\u001ea_\u0013xI\u0005aACe2\u0017bQ\u0019\u0014";
      j[112] = "^eCwh\u0015\u00072Wx)rɂ\n\u0016w\"C\u0004rJul\u000e\u0007\n\u0016w\"C\u0004rJul\u000e\u0007\n";
      j[113] = "8AT\u0000yI}\u0005U]j*oXH\u0005y}<\b\u001d[\u0015\u0013cXYQd\u00169Z]\u001e";
      j[114] = "\u001b}l\u0018HvB\"pSTHMwo2D!Mw\u0013\u0010B+As/VR(H\u001a";
      j[115] = "l-R22^9z\u0013o5c0y_46\u000f\u0002-\u001bnoXUnX6/\bk$SeQ";
      j[116] = "_))z.d\u001222eCtN!*j\u0014#\u0015}~<CjJ+2k='Q0-";
      j[117] = "78\u0019f\"mh:\u001c-\u0019Ą\rf]|~361\u0004v{\"";
      j[118] = "4~Q\u001bt;fcE\u000eL#7wF\u0004\u000b3^xRTr\"$jDY7]4~Q\u001bt;fcE\u000eL";
      j[119] = "^\nd(*\u000f\u001a\u0006f,fd\t\u0000f'z3^Q3|)d^\nd(*\u000f\u001a\u0006f,f";
      j[120] = "[%%\u0016\u001djU-9Uq?T'$\u0006&l\u0005rpj\u001f>P6,Q\u00116Lu";
      j[121] = "l\u000by\n\u001d\u0006r\u000ecWy\u001bt\u0004i]\u001c\u0017t\u0013zTyC+^p\b\bAsRr\by\u0004v\u0005)T\u0005\u001as\u001ft0";
      j[122] = "l\u0019)\u0013/\\6]6Hv2˻a&\u001d,\f*\u001b4\u000b!IUX0\u001d!C:\u0010 \u0015*2";
      j[123] = "CTF*C\"]\u0002L{#uRAp~JkRGp{_q_=D\u007fAf^SEsRh?";
      j[124] = "\u000fV 2\u007f/J\u000b1/zA_\u0004\"T5q\u000b\u000b &;zZ\u0018N?l|\b\u00174-zqMh";
      j[125] = "ajL\n98-u\u0001\nH22p\u001c\u001d$\u0000f<LBpWf5M\u0019p&dmA\u001bpWf5M\u0019p&dmA\u001bpWf5M\u0019p&dmA\u001bpWfq\u0015J98.a\u001dAH";
      j[126] = "\u0003J^\u0018\fi[G\u001e[\u0003\u0000_AS\u0000Tlm\u0015\u0016P\u0002<:\u0015M\u0001O0K\u0010\u0017\u0003K\u007f:";
      j[127] = "\u001dU:/\u001du[E9&t\u0011#t\u0005L\r3\u0007L0pK#\u0004E";
      j[128] = "g'\u0004\tB_+8I\t3U4=T\u001e_ggy\tH3\t; HIB\fa\"L\u00063[0|\n\u0006II&qOy";
      j[129] = "Pr:\u001d\u0015M\u000fp?V.ζj,xWK\u0017Wj8]E\u0002";
      j[130] = "\u001d/)T\u0007`G&,)Xq\u001f \u000bU[uy=4WQ-H<qU\u000f\u0010\u0012%w\u0017Ij\u00003zR6{\u0010qtVLi\u0006|1)Lk\u001b2!\u0017\u0006`HL";
      j[131] = "\\j\u0011P\u0001'Wx\u0005\u001csrCm\f\u000b\u001f@\u0017(\\UC\u0017Tj\u000e\u0012\u0018)\u001ea]l";
      j[132] = "\u0016t\u0000I|\u001bF-S\u001a\u007fdA%\u0000\u0013,3\u0016\u007fQG@]\u001f)SK?\rFz\u0000H";
      j[133] = "PX\u0010\u0011\u001aZ\u0014\u0018\u0013P\u00021\u0006\u0004\u0005v\u0007X\u0018\u0004\u0003.]WY\u0019\bA\u0011H\u0014\u0019y";
      j[134] = "\u0003 hRpPStk_\u0001^Yaj\flpRcG\u000bfT\\Dq\u0006}Rge`\u0003`TC~j\tAVYsi\u0002{?\u0002\"s\u0006gR[#7\u0011\u0001";
      j[135] = "\u001b3&\bze\u001d0+\f\u0019j\u0013u\r\ned\u0002h-\u0017\u0019`\u001cy.\u0011g:\u0000p,l";
      j[136] = "\u0000=j~\u0004LN$jz8_Q |.o\u0001\ts\"B\t]Auf8EWA,";
      j[137] = "3I61Z\u0010mN63R/k\b5+XSm\u000eX4@\u0012f\u0004!*\b^mt";
      j[138] = "\n\\TL4;\u0014\u0014\u0018GD$\u0002]\u0015 trRN\u0007Rzy\u0003]i";
      j[139] = "\"P\u0006\fodxY\u0003q0u _$\r3q\u0006T\u0019\u001b7nF\u0002\t\u0000fj<N\u0003\u0000?\u0014<H\u0007\u000f5*vCTq";
      j[140] = "V0\u0001Le:\u0013m\u0010Q`T\u0004j\u0002CeTVs\u0006\u001an;\u001ec\u000e\u0011\u001f";
      j[141] = "{e\u0010\rt5$g\u0015FOʙA;\u0015\u001e\u007f{.s\u0005\u0016t\n";
      j[142] = "e\u00020\u0011]jb\u0012?\u001dJW&\u00029\u001bC+1\u0015\r\u0017D+=\t9\u00018n2\u0006&\u001a\u0001h1\u00178K8n!\u0006f\u000bW&1\u000emz";
      j[143] = " R|B%+m\u0003#\\\u001e\u0014\u0014$\u0005nBL R|B%+m\u0003#\\";
      j[144] = "x\\=\u0018\u0010U4Cp\u0018a_+Fm\u000f\rm\u007f\n2YP:\u007f\u0000=\r\u0004\u00079@7\u0003\u0011:\u007fGdX\u0010U7WlSa";
      j[145] = "E'Q/XE\u001a%TdcǙ\u007f.F0\u001f\u0016D N,\\";
      j[146] = "\u0017j\u0019wc1\t\"U|\u0013(\u001b`bvc4rpM&-7\bb[+hH";
      j[147] = "\u0000<(}.\u001d\u001ej\",NJ\u0011)\u001e)'T\u0011/\u0017$1%\u00100$1/K\u0011<7?N";
      j[148] = "?\u00003,\u0002#y@9\"\u0017\u001eh[n-\u000bI?\u0001>qg'?\u000b`q\u0016%g\u0007bq";
      j[149] = "z.\u001e\u0006\u0014\u001d-w\u0014\u0003\u0005&9\u007f\u0005\f\t&zo\u0017Q\u0004I2\u007f\u001fZu";
      j[150] = "n\u000f\f\u0010:\u007f1\r\t[\u0001ġT\u0016\u0010\u0000;$(\b\u0015\u001af";
      j[151] = "!\u0014\u00057 \u0006zT\n*EŪAQ\bl:Fx\u0011\u00163<";
      j[152] = "\u000bp*nRK\u0003&!=K+\\x>0D|\u000b&ni\u0018+\u000bp*nRK\u0003&!=K";
      j[153] = "JC\u0017'G3\u0015Z\u0016=\u0019J\u001e]\u0015;_JJG_mF2\u0016E\u0011 EJJB\u0015eEsKL\u000b&\u0018JJZ\u0006lT%\u0002J\u000eg%";
      j[154] = "`re\u0002\f9?p`I7ӾZ~tE\ty lbHL";
      j[155] = "W\u0007]l1o\r\u000eX\u0011orO?SumtO\tRQgcY\rDJdxOdDjbaXZ\u000ea1\u001f";
      j[156] = "*\u001a~iiAt\u001d~ka~xC}`x~*Zy9s\u0011bJq2\u0002";
      j[157] = ";V\fS+1=U\u0001WH>3\u0010!W57=\u0017jR*!0\u0011\u0014\b6(2l";
      j[158] = "o6\u0014aS\u0004miCcQ~=7\u001aw}EmiN\u000f\u0013\u001a;*\u001cbKFf6\r\u000f";
      j[159] = "D,\u001dI\u001a3O,\u0010\u0018fdZ1\u001f\u0016\u001d\t\u0013|K\u0011\b{\u001dw\u001a\u0002fbJqH\r\u001cp\\|\rr";
      j[160] = "(t\u0017\u007fr-:w\u0007%\u00033'h\u0005&o\u0001u%[y\u0003=#)[>y/5$\u001eA";
      j[161] = "ehO\"\u0004n>(@?a\u009c\u0005kM)\u00117<mN8\u000ff\u0005";
      j[162] = " N.\"u\u0001r\u001d~z)0|\u00138}s\\NN\u007f'+0c\u0005&c\u007f\u000e)\u000eu\u001d";
      j[163] = "u5[e\u0015\u001b*7^..ÍOk\u001f\u007fIEt<FuLT";
      j[164] = "3w5I/;x n\u000fV89\u00110\u001a9=/!W\u001e?d|2-\f)i9M";
      j[165] = "a|mo\u0005\u000b>~h$>Ԛ['.m\u0003\u0005d\"/*A";
      j[166] = "3Wti\u0014|a\u0004$1HMo\nb6\u0012!]W%lEMp\u001c|(\u001es:\u0017/V";
      j[167] = "\u0010$]CS=O&X\bh|*\u007f\u001eAU3\u0015z\u001f\u0006\u0017";
      j[168] = "V+GQ}p\u0003|\u0006\fzM\n\u007fJWy!8+\u000e\r qohMU`&Q\"F\u0006\u001e";
      j[169] = "kzrfL\u007f'e?f=u8`\"qQGh\"x&=j.~<}\u0003 %-B";
      j[170] = "gY\u0011T\u0011h+F\\T`b4CAC\fPc\u0003\u001c\u001d]\u0007`\u0006PB\u0003:5Q\u0011\u001f\u0004\u0007";
      j[171] = "CVO\u001dm6\u000fI\u0002\u001d\u001c<\u0010L\u001f\np\u000eD\u0000@\\,YD\nO\byd\u0002JE\u0006lY";
      j[172] = ";&iU\u007f8d$l\u001eDӃ\u0001;jM:l?qa\u001e";
      j[173] = "\u001a'/\u00165y\u0013u!\u0013pFf\fA;\f\u000be\u0017\u001fO%vC7 FwxFr";
      j[174] = "W`x\u0002d\rH?9B\u0016KEb;_Q[,|=Ph^\u001266\u0003\u0016NJ8v@.Q\u0015y62";
      j[175] = "LR6\u001fZE\u0016[3b\u0005TN]\u0014\u001e\u0006P(\u00009\u0013SKRL3\u0013\n5CXh\\\u0014OQNe\u0019k^A\fk\u001d\u0011LW\u0001.b\u0011NJO>\\[E\u00191";
      j[176] = "[\u001c\n(:@\u0017\u0003G(KJ\b\u0006Z?'x[C\u0000hKD\fG\u0004'1V\u001aJAX";
      j[177] = "%/\u007f\u0018jYa0sO\rOv\"P\u0018i]v^>A0Cu,0JaP\u001b";
      j[178] = "g\u0000y\u0017 3g]5F:R;\u0003!zdko\u0001\u007f\u000bf3c\u0003\u007fzdko\u0001\u007f\u000bf3c\u0003\u007fzdko\u0001\u007f\u000bf3c\u0003\u007fz";
      j[179] = "vCa\u0004yH\u007fYm\u001f\u0017JcEa\u0005{x5\u0007;Z&/7DhRf@\u007fT`Y\u0017";
      j[180] = "\u0007.e.x[U5x$\u001eD\t)L,uH\t)\u0014(eMU7%#|WUU";
      j[181] = "\u0014&\u0017=9\u001cK$\u0012v\u0002ј.*\u0006z<\\T8\u0010wy";
      j[182] = "#=I\u000eC\u001eg1K\n\u000fut7K\u0001\u0013\"#f\u001eZAu#=I\u000eC\u001eg1K\n\u000f";
      j[183] = "\u0019OnzMFL\r6o&DF\u00127{q\u0013\u0018Aj\u0017\u0017RN\u0006#vV\u001a\u001d\u0016";
      j[184] = "U`\u00001q\u000e\u0000\"X$\u001a\f\n=Y0M[U`\u0002\\s\u001fWkP6~YT+";
      j[185] = "c=RzD^<?W1\u007fИYf\u0011xBPfc\u0010?\u0000";
      j[186] = "IIg\u0016S{\u0013Un\u0014.dPFm\u0011RbV+r\t\u0013i\\RlA_b,";
      j[187] = "5KZb_ojI_)d̥\u000fRFr^4sLCh\u0003";
      j[188] = "I{P\u0019y\u0004Mo\u0017\u0015yt\u001cq\u0012\u001a#\u0019.\u007f\u000b\r*tI/^\u0013\u007f\u0005KwR\u0011\u007ft";
      j[189] = "Z*EH\u0004>\u0002cP\u001eE\u000f\u0018\u007fAi\u0011i\b\u007fYF\u0015ccyT\u001fFp\u0019kB\u0012\u0003\u000fZoT\u0012\t`\u0012\u007f\\\u0019x";
      j[190] = "\n?3'50U=6l\u000eϐ03\"`0pJ!4mu";
      j[191] = "?,r\u001aa\u0002s3?\u001a\u0010\bl6\"\r|:>q{Z!m8pr\u000fuP~0x\u0001`m";
      j[192] = ".\t\n'Y~fQ\u00049A\u0018l\u0005\u0019\f^dv\u000f\u0003I\u0000\"'\r\u0000tFb-\u0003\u0015I\u0000e~X\u0014&HuvSe";
      j[193] = "kd\u0014|brb~\u0018g\fp~b\u0014}`B. N*\foh|\nq2%c/t";
      j[194] = ",%]cU8?&\u001e:+8,eF8G\n|#\u0019o\u0014],b@nIl'{Zn+d<p\u0016.D,,x\u001d_";
      j[195] = "hX;/A\"aB74/ }^;.C\u0012+\u001bdu\u0012EwP4,W$-^6t/|mKk8@4}C`I";
      j[196] = "i\f44\u0006c7\u000b46\u000e\\9]6T]lmR4&Sg<AZ?\u0004anN -\u0012l+1";
      j[197] = "J(d\u000b\u001b\u0012\u000fuu\u0016\u001e|\u0012mG\b\u0019\u0000\u0002\u0016a\u0004\\B\fls\u0012Q\u0007s";
      j[198] = "P\u0016\u0016\u0006\u001b+^\u001e\nEw~_\u0014\u0017\u0016 -\u000e@Kz\u0019\u007f[\u0005\u001fA\u0017wGF";
      j[199] = "\u0011&\u001a\u0011eRJf\u0015\f\u0000Ǌqf\r\u0011~\u0000O,\u0006B";
      j[200] = "\u0000\u0000f['?F@lU2\u0002W[;Z.U\u0000\u0001k\u0004B;\u0000\u000b5\u000639X\u00077\u0006";
      j[201] = "+3\u0001\"?Vck\u000f<'0}?\u0012\t8Ls5\bLf\n\"7\u000bq J(9\u001eL";
      j[202] = "aO\u001e}xv>M\u001b6CՏ[V\u0002my-'H\u0007w$";
      j[203] = "FZhyCp\u0010\u000e;/3,OO5w^\u0000OJ/n^\r@J\tyU1bX(nR Ep.yVM\u0010L;$B\"X\\3/3";
      j[204] = "\b|:yrb\u000f|:g2\u0007_&,f P\b|z8L>\n<:<)9\n<$|";
      j[205] = "\u0015M%c #S]&jIX*7?z*|\u0005\u000byj)u";
      j[206] = "rH+\"\u001e|)\b$?{҇\u0012\u0012},\u0019 +I=#\u0004";
      j[207] = "a?$MZJ8>`Z<L8e!I<\u001e!kjUSV1ca$";
      j[208] = "KIIR?\u000b\u0010\tFOZē+\u0018L\rdMQ\nZ\u0000!";
      j[209] = "Z\u0010-\u0003`\u0013\u0005\u0012(H[Ɔ`\t1\u0013aH\u001c\u00174\t<";
      j[210] = "A0\u00103X\u001dCkL|Tw\u001db\u0000mB\u001b/6F5\u001dKx6Lg\u001a\u0016Id\u001f7BJx";
      j[211] = "J1\u0012y,u\f!\u0011pE$J6\u0018~>I\u0003{Ly+;\rp\u001djE\"ZvOe?0L{\n\u001a";
      j[212] = " \u00071\u0000\u0003OeZ \u001d\u0006!a^;\u0002y\u0011)\u0004<\b\u000b\u001f\"U/f";
      j[213] = "rSzTkJ(]x\f\u0013EtLq]D\u0011+\u0010$\u0000\u0013LgNpIr\u0016iL(";
      j[214] = "\u0000B\u000f_]-\\@A\u0012^UB^V\u0014B.fCC\u000e>lY\u0012\u000e\rF0[\\C\u000e>>P\u001f\u0001\u0011D,F\u0012Dn";
      j[215] = "|\t8Tm\u0013#\u000b=\u001fVɢF\u0014;L(Gx^0\u001f";
      j[216] = "\u0017\fC\u001d\rtOEVKLEOOp\u001e\u0017.CP_\u001a\u001dEE]\u0006I\u000e?WK\u000b\fq";
      j[217] = "\f B\u0007Hk\t!\u0005Ey/]gz[\u00158]}:Q\u0010i\u000ed@C\u0006dK\u001b\u0006\u0001\u0001i\u0001$\u0003\u0000F+0";
      j[218] = "\u001f\u0014b$v`@\u0016goM˱%\u0018scs _\nen6_";
      j[219] = ".#++M\u0010q!.`vЁ\u0014}j`\u0015\u0017e\u007f2l\u0017\u0017";
      j[220] = "k5Sw\u0001\u0013noQsNb90WsfYnf2;\u0001_19@5\n\u000e\"W";
      j[221] = "b\u0001IGcw=\u0003L\fXșXZ\nEeyg_\u000b\u0002'";
      j[222] = "u]\u0003\u0007\u001bn*_\u0006L 8O\u0001K\u0018\u001b0+Q\u0007\u001e\u001cQt\n\u001eFA5$F\u0018A ";
      j[223] = "\u0002BC\u007fO:N]\u000e\u007f>0QX\u0013hR\u0002\u0001\u0015B?>;SA\u000fc\u00055[]L\u000f\\5N\u001a\u0002tN6^@s";
      j[224] = "P1f1/}\u001c.+1^w\u0003+6&2EShgp^y\u0007jh>$k\u0011g-A";
      j[225] = ",dYtQLsf\\?jΙ\u0016?\u001avWB):\u001b1\u0015";
      j[226] = "2\u0016njlz6\u0006enkEd\u0002iZ79j\u0013d\u0017)?k\t{p %g\u0012\u0015";
      j[227] = "T,+T19\u000b..\u001f\nÏnwhV77Qri\u0011u";
      j[228] = "|2:\u001f<9)e{B;\u0004 f7\u00198h\u00122sCa<Eq0\u001b!o{;;H_";
      j[229] = "\u001ff4\u001a\u0006\bSyy\u001aw\t@m`\u0006 Z\u0010?:j\u001c\u000e\u001c>{\u0010\u000e\u0018\u0011{";
      j[230] = "/%\u0010I8KzgH\\SIpxIH\u0004\u001e./\u0011$mA!e\\K!^le";
      j[231] = "|\"\\\u001d6-# YV\rΤFy\u001f\u001f0#y|\u001eXr";
      j[232] = "ra\u001d?\r>-c\u0018t6ɲHm\fx\b~2\u007f\u001auM";
      j[233] = "\"1kRq\f}3n\u0019JŐ\u0018=z\u0015tLb/l\u00181";
      j[234] = "(t~9\u001eZ2#ijpM3\"cj'\u001dkp;\u0006\n\u0018+pi\u007f\u0010O<#";
      j[235] = "A[[|\u001f\b\rD\u0016|n\u0002\u0012A\u000bk\u00020F\rP<VgFV\u0004gR\f\u0002Z\u0006c\u001egF@\u0002<\u001f\b\u000eP\n7n";
      j[236] = "$6/tM<.1up5)/7\u0000sI/)+$cx >*5~5!\" rs\u000f*\"-#\u000f";
      j[237] = "{gl[\u001cvz22Pr{m!\b]\u001b{m]*[\u0011wialK\u0012~\u0000";
      j[238] = "\"}Hek\u0012=\"\t%\u0019K?g(<}W4\u001b\f.{T2%F%(*";
      j[239] = "+KgXb?5\u001dm\t\u0002ѬW^`\u00062go@6\fc";
      j[240] = "UN,[>O\nL)\u0010\u0005ɳo\u0010jOc\n\u0001U7^~\u000f";
      j[241] = "F]fFv\u0004T^v\u001c\u0007\u001aIAt\u001fk(\u001f\u0004)G;\u007f\u0015Qe@y\u0005Y[e\u0019\u0007\u0014M\u0000*\u0007}\u0006[\rox";
      j[242] = "N\u0018q\u0010;\u0015\u001cK!Hg$\u0012EgO=H \u0018 \u0015d$\rSyQ1\u001aGX*/";
      j[243] = "\u000fq\\[*tVp\u0018LL|_0BU N\u000eu\u0013\ts\u0019\u000fq\\[*tVp\u0018LL";
      j[244] = "Hh'\u007f\u000b\u001f\u00104zc\u001ar\u0014a6e\u000f\u001e&5p5SHq5*5Y\u0011\ti({\u0014\u0012q";
      j[245] = "nIJ{\u000f\u000e1KO04ʩT\u0012\ty\t\u0000k\u0017\b>K";
      j[246] = "\u0000!\u001aFY<\r?\u001bM4k\u0006&,I]u\u0006 ,LHo\u000bZ\u0018HVx\n4\u0019DEvk";
      j[247] = "AU\u0018z)`\u001eW\u001d1\u0012ӫ{O\u0018~`6\u0018^\u001bby";
      j[248] = "uG\u007fe1_*Ez.\nķOZ|}t\u000bq\u0010w.\nY2I7ne\u0011\"A<\u001f";
      j[249] = "\re*sIl\u0000{+x$;\u000bb\u001c|M%\u000bd\u0015q[T\n{&dE:\u000bw5j$";
      j[250] = "\u0016,\u0004Rs}I.\u0001\u0019H§,wGPus\u0013rF\u00177";
      j[251] = "UYD\\\u0004#\u0003U\u0013\u001b\u0010\u0019\t]TF\u0019u;\r\u0016\u001cN\u0019\u0016KJX\u0015'\\@\u0019&";
      j[252] = "=7:D\u001e.s.:@\"=l*,\u0014uc3|yx\u0013?|\u007f6\u0002_5|&";
      j[253] = "^kqu\n:\u0013:.k10Z+\"pJ]\u0013fvw_/\u001dm'd16JkukK$\\f0\u0014";
      j[254] = "A%60\tFD&#v7\u0016C%2bQ\u0001b>-br\u001cZ;)t7\u0000F!:fT\u0011E=#\u000f";
      j[255] = "ur\u0000\u0010BEv}\u0019K(R{g\u0004\u0014D`/!YN\u00117xt\u0001\u000fD\fv|\u001dL(";
      j[256] = "\"\u000bujQll\u0012unm\u007fs\u0016c::!\"@<V\\}cCy,\u0010wc\u001a";
      j[257] = "\tpH:3yEo\u0005:BsZj\u0018-.A\u000e&Cu|\u0016\u000e}\u0017!~}Jq\u0015%2\u0016";
      j[258] = "J(yyV\u0007O&;%O~.H:u\u0014O\u00100fwZ\u0002\u0013H:u\u0014O\u00100fwZ\u0002\u0013H";
      j[259] = "K)&9Gz\u00076k96{\u0014\"r%a.Ds*I[)\u000esh,H*M*";
      j[260] = "?w2\u0018 >sh\u007f\u0018Q4lmb\u000f=\u0006?/8XhQ8lkX >p|cSQ";
      j[261] = "Iu1h\nM\u0016w4#1\u000bs(.jKILw,o\u0000";
      j[262] = "\u0005^=Zm=AR?^!VQL/X5-<\u0005b\f28N\u000bi]!VW\\o\u000f.,EJbJQ";
      j[263] = "br>m8\u0015=dz7J\u000eh\u001e}aw\u0006hr(#/\u0013";
      j[264] = "f\u001c\u001d'\u0010pkZ\u001eg}\u007fb\u001dA{\u0011M6^\u001e G\u001a6\u000bXqB#b\u0010\u001f!\u000f\u001a6[]}\u0002{?\u0001Jz\u0016\u001a";
      j[265] = "\u0007O\u001bgSXO\u0017\u0015yK>EC\bLTB_I\u0012\t\n\u0007\u000fMLx\b_\u0003OL\t\n\u0007\u000fMLx\b_\u0003OL\t\n\u0007\u000fMLx\b_\u0003OL\t\nCW\u001e\u0005fBS_\u0015t";
      j[266] = "\u0006x}Yd$\t:q\u001aYw\t=EJ#f\t;E[0d\tAu\\7s\tyxB6xd";
      j[267] = "\u0000O\t#=]R\u001cY{al\\\u0012\u001f|;\u0000nOX&mlC\u0004\u0001b7R\t\u000fR\u001c";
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
               var12 = D(835484855137701L, 0L);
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
               var23 = D(835484855137701L, 0L);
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
               var23 = D(835484855137701L, 0L);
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
         if (var8 != 'y' && var8 != 'H' && var8 != 227 && var8 != 'a') {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 223) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'K') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'y') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'H') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 227) {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_1C12D4" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
