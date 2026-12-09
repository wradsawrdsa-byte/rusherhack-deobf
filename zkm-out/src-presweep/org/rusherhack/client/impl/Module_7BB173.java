package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1297;
import net.minecraft.class_1304;
import net.minecraft.class_151;
import net.minecraft.class_1560;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2334;
import net.minecraft.class_2338;
import net.minecraft.class_2423;
import net.minecraft.class_243;
import net.minecraft.class_259;
import net.minecraft.class_2680;
import net.minecraft.class_2818;
import net.minecraft.class_4770;
import net.minecraft.class_638;
import net.minecraft.class_746;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.player.EventMove;
import org.rusherhack.client.api.events.player.EventMove$Mount;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.core.command.argument.StringCapture;
import org.rusherhack.core.command.exceptions.DispatchException;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;

public final class Module_7BB173 extends ToggleableModule {
   private final BooleanSetting Rusherhack$53;
   private final BooleanSetting H;
   private final EnumSetting<C_0171> FeatureManagerImpl;
   public boolean GlobalsImpl14;
   private final BooleanSetting INamed$2;
   public static Module_7BB173 ShortListHudElementImpl2;
   private final BooleanSetting y;
   private final BooleanSetting Ʀ;
   private static final long a = 3495107801277L;
   private static final Map e = new HashMap(13);
   private static final long f;

   @Subscribe
   private void C_0584(EventPlayerUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 000: invokestatic org/rusherhack/client/impl/Ɛ.C_02B0 ()[Ljava/lang/String;
      // 003: astore 4
      // 005: aload 0
      // 006: astore 5
      // 008: aload 5
      // 00a: checkcast org/rusherhack/client/impl/Module_7BB173
      // 00d: getfield org/rusherhack/client/impl/Module_7BB173.FeatureManagerImpl Lorg/rusherhack/core/setting/EnumSetting;
      // 010: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 013: checkcast org/rusherhack/client/impl/C_0171
      // 016: invokestatic org/rusherhack/client/impl/C_0171.ordinal ()I
      // 019: lookupswitch 387 2 1 27 2 142
      // 034: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 037: goto 041
      // 03a: checkcast net/minecraft/class_151
      // 03d: invokestatic org/rusherhack/client/impl/Module_7BB173.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 040: athrow
      // 041: bipush 0
      // 042: ifne 0a4
      // 045: checkcast net/minecraft/class_310
      // 048: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 04b: invokestatic net/minecraft/class_638.method_18112 ()Ljava/lang/Iterable;
      // 04e: invokestatic java/lang/Iterable.iterator ()Ljava/util/Iterator;
      // 051: astore 0
      // 052: aload 0
      // 053: invokestatic java/util/Iterator.hasNext ()Z
      // 056: ifeq 19c
      // 059: aload 0
      // 05a: invokestatic java/util/Iterator.next ()Ljava/lang/Object;
      // 05d: checkcast net/minecraft/class_1297
      // 060: dup
      // 061: astore 6
      // 063: instanceof net/minecraft/class_1560
      // 066: aload 4
      // 068: ifnull 095
      // 06b: ifeq 052
      // 06e: goto 078
      // 071: checkcast net/minecraft/class_151
      // 074: invokestatic org/rusherhack/client/impl/Module_7BB173.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 077: athrow
      // 078: aload 5
      // 07a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 07d: checkcast net/minecraft/class_310
      // 080: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 083: aload 6
      // 085: checkcast net/minecraft/class_1560
      // 088: astore 16
      // 08a: checkcast net/minecraft/class_1657
      // 08d: aload 16
      // 08f: checkcast net/minecraft/class_1560
      // 092: invokestatic org/rusherhack/client/impl/Module_7BB173.Ӭ (Lnet/minecraft/class_1657;Lnet/minecraft/class_1560;)Z
      // 095: ifeq 052
      // 098: aload 1
      // 099: ldc 90.0
      // 09b: invokestatic org/rusherhack/client/api/events/player/EventPlayerUpdate.setPitch (F)V
      // 09e: aload 4
      // 0a0: ifnull 052
      // 0a3: return
      // 0a4: goto 041
      // 0a7: aconst_null
      // 0a8: astore 0
      // 0a9: ldc2_w 200.0
      // 0ac: dstore 6
      // 0ae: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0b1: checkcast net/minecraft/class_310
      // 0b4: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 0b7: invokestatic net/minecraft/class_638.method_18112 ()Ljava/lang/Iterable;
      // 0ba: invokestatic java/lang/Iterable.iterator ()Ljava/util/Iterator;
      // 0bd: astore 8
      // 0bf: aload 8
      // 0c1: invokestatic java/util/Iterator.hasNext ()Z
      // 0c4: ifeq 163
      // 0c7: aload 8
      // 0c9: invokestatic java/util/Iterator.next ()Ljava/lang/Object;
      // 0cc: checkcast net/minecraft/class_1297
      // 0cf: astore 9
      // 0d1: aload 4
      // 0d3: ifnull 19c
      // 0d6: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0d9: checkcast net/minecraft/class_310
      // 0dc: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0df: aload 9
      // 0e1: checkcast net/minecraft/class_1297
      // 0e4: invokestatic net/minecraft/class_746.method_6057 (Lnet/minecraft/class_1297;)Z
      // 0e7: aload 4
      // 0e9: ifnull 108
      // 0ec: goto 0f6
      // 0ef: checkcast net/minecraft/class_151
      // 0f2: invokestatic org/rusherhack/client/impl/Module_7BB173.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0f5: athrow
      // 0f6: ifeq 0bf
      // 0f9: goto 103
      // 0fc: checkcast net/minecraft/class_151
      // 0ff: invokestatic org/rusherhack/client/impl/Module_7BB173.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 102: athrow
      // 103: aload 9
      // 105: instanceof net/minecraft/class_1560
      // 108: aload 4
      // 10a: ifnull 122
      // 10d: ifeq 0bf
      // 110: goto 11a
      // 113: checkcast net/minecraft/class_151
      // 116: invokestatic org/rusherhack/client/impl/Module_7BB173.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 119: athrow
      // 11a: aload 9
      // 11c: checkcast net/minecraft/class_1560
      // 11f: invokestatic net/minecraft/class_1560.method_6510 ()Z
      // 122: aload 4
      // 124: ifnull 0c4
      // 127: ifne 0bf
      // 12a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 12d: checkcast net/minecraft/class_310
      // 130: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 133: aload 9
      // 135: checkcast net/minecraft/class_1297
      // 138: invokestatic net/minecraft/class_746.method_5739 (Lnet/minecraft/class_1297;)F
      // 13b: f2d
      // 13c: dup2
      // 13d: dstore 10
      // 13f: aload 4
      // 141: ifnull 15c
      // 144: dload 6
      // 146: dcmpg
      // 147: ifge 0bf
      // 14a: goto 154
      // 14d: checkcast net/minecraft/class_151
      // 150: invokestatic org/rusherhack/client/impl/Module_7BB173.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 153: athrow
      // 154: aload 9
      // 156: checkcast net/minecraft/class_1560
      // 159: astore 0
      // 15a: dload 10
      // 15c: dstore 6
      // 15e: aload 4
      // 160: ifnonnull 0bf
      // 163: aload 0
      // 164: aload 4
      // 166: ifnull 177
      // 169: ifnull 19c
      // 16c: goto 176
      // 16f: checkcast net/minecraft/class_151
      // 172: invokestatic org/rusherhack/client/impl/Module_7BB173.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 175: athrow
      // 176: aload 0
      // 177: invokestatic net/minecraft/class_1560.method_33571 ()Lnet/minecraft/class_243;
      // 17a: checkcast net/minecraft/class_243
      // 17d: invokestatic org/rusherhack/client/api/utils/RotationUtils.getRotations (Lnet/minecraft/class_243;)[F
      // 180: dup
      // 181: astore 8
      // 183: bipush 5
      // 184: bipush 2
      // 185: ishr
      // 186: aload 1
      // 187: dup_x2
      // 188: aload 8
      // 18a: bipush 5
      // 18b: bipush 3
      // 18c: ishr
      // 18d: bipush 1
      // 18e: dup
      // 18f: pop2
      // 190: faload
      // 191: invokestatic org/rusherhack/client/api/events/player/EventPlayerUpdate.setYaw (F)V
      // 194: bipush 1
      // 195: dup
      // 196: pop2
      // 197: faload
      // 198: invokestatic org/rusherhack/client/api/events/player/EventPlayerUpdate.setPitch (F)V
      // 19b: return
      // 19c: return
   }

   @Subscribe
   private void ListItemContent$5(org.rusherhack.client.impl.events.game.EventCancellableImpl9 var1) {
      class_746 var4;
      Module_7BB173 var5;
      Object var10005;
      var5 = this;
      Ɛ.C_02B0();
      class_746 var10001 = Globals.mc.field_1724;
      class_746.method_5829();
      var4 = var10001;
      org.rusherhack.client.impl.events.game.EventCancellableImpl9.EventCancellableImpl18();
      var6 = class_2680.method_26204();
      Boolean var10004 = (Boolean)Setting.getValue();
      var10005 = Boolean.booleanValue();
      label115:
      if (var4 != null) {
         label113:
         if (var10005 != 0) {
            label118: {
               var10005 = var6 instanceof class_2423;
               if (var4 != null) {
                  if (var10005 != 0) {
                     break label118;
                  }

                  var10005 = var6 instanceof class_2334;
               }

               if (var4 == null) {
                  break label115;
               }

               if (var10005 == 0) {
                  break label113;
               }
            }

            org.rusherhack.client.impl.events.game.EventCancellableImpl9.à(class_259.method_1077());
         }

         var10005 = Globals.mc.field_1724;
         class_746.method_24828();
      }

      label100:
      if (var4 != null) {
         if (var10005 == 0) {
            var10005 = Globals.mc.field_1724;
            double var10;
            int var10006 = (var10 = class_746.method_18798().field_1351 - 0.0) == 0.0 ? 0 : (var10 < 0.0 ? -1 : 1);
            if (var4 == null) {
               break label100;
            }

            if (var10006 < 0) {
               return;
            }
         }

         var10005 = var5.H;
         Boolean var7 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      label93:
      if (var4 != null) {
         if (var10005 != 0) {
            var10005 = var6 instanceof class_4770;
            if (var4 == null) {
               break label93;
            }

            if (var10005 != 0) {
               org.rusherhack.client.impl.events.game.EventCancellableImpl9.à(class_259.method_1077());
               return;
            }
         }

         var10005 = var5.y;
         Boolean var8 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      label86:
      if (var4 != null) {
         if (var10005 != 0) {
            var10005 = var6.equals(class_2246.field_10029);
            if (var4 == null) {
               break label86;
            }

            if (var10005 != 0) {
               org.rusherhack.client.impl.events.game.EventCancellableImpl9.à(class_259.method_1077());
               return;
            }
         }

         var10005 = var5.INamed$2;
         Boolean var9 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      if (var4 != null) {
         if (var10005 == 0) {
            return;
         }

         var10005 = var6.equals(class_2246.field_10343);
      }

      if (var10005 != 0) {
         org.rusherhack.client.impl.events.game.EventCancellableImpl9.à(class_259.method_1077());
      }
   }

   private boolean Ӭ(class_1657 var1, class_1560 var2) {
      String[] var5 = Ɛ.C_02B0();
      class_1657 var10 = var1;
      if (var5 != null) {
         class_746.method_6118(class_1304.field_6169);
         class_1799.method_7909();
         if (class_2246.field_10147.equals(class_2248.method_8389())) {
            int var10003 = 3 ^ 3;
            boolean var10005 = true;
            return (var10003 != 0);
         }
      }

      class_1657.method_5720();
      class_243 var7 = class_243.method_1029();
      new class_243();
      class_1560.method_23317();
      double var10006 = var10 - class_1657.method_23317();
      double var10009 = var2 + class_1560.method_5751();
      this((double)var2, class_1560.method_23321(), var10 - class_1657.method_23321());
      double var8 = class_243.method_1033();
      class_243 var6 = class_243.method_1029();
      double var11;
      int var10013 = (var11 = class_243.method_1026(var6) - (1.0 - 0.025 / var8)) == 0.0 ? 0 : (var11 < 0.0 ? -1 : 1);
      if (var5 != null) {
         if (var10013 > 0) {
            boolean var10014 = class_1657.method_6057(var2);
            if (var5 == null) {
               return (boolean)var10;
            }

            if (var10014) {
               int var10016 = 3 & 5;
               return true & true;
            }
         }

         var10013 = 0;
         boolean var10015 = true;
      }

      return (var10013 != 0);
   }

   @Subscribe(priority = -999)
   private void BindSetting$2(EventMove var1) {
      String[] var4 = Ɛ.C_02B0();
      Module_7BB173 var5 = this;
      int var10002 = 3 >> 2;
      boolean var10004 = true;
      int var10 = var10002;
      var5.GlobalsImpl14 = (var10 != 0);
      Boolean var10001 = (Boolean)Setting.getValue();
      if (Boolean.booleanValue()) {
         class_746.method_73189();
         class_2338 var12 = class_2338.method_49638(class_243.method_1019(EventMove.getMotion()));
         if (var4 != null) {
            class_638.method_8500(var12);
            if (!class_2818.method_12223()) {
               return;
            }
         }

         class_746.method_18799(class_243.field_1353);
         Object var10007 = 5 >> 2;
         EventMove.setMotion(class_243.field_1353);
         boolean var10010 = true;
         EventMove var11 = var1;
         ((Module_7BB173)var10007).GlobalsImpl14 = (boolean)var11;
      }
   }

   public Module_7BB173() {
      int var10001 = (int)f;
      int var10004 = 3 ^ 3;
      super(StringCapture.$("\u000e9 &+"), DispatchException.$("+0\u0005/\u000ef\u000e'\u0004!\u000f4\u00053\u0019f\u00192\u001f \f"), ModuleCategory.WORLD);
      String var10013 = StringCapture.$("\t&=*");
      int var10016 = 4 ^ 5;
      this.H = new BooleanSetting(var10013, true ^ true);
      String var10012 = DispatchException.$("\u0005\u000b%\u001e3\u0019");
      int var10015 = 3 & 5;
      this.y = new BooleanSetting(var10012, true & true);
      String var10011 = StringCapture.$("\u0018*-");
      int var10014 = 4 ^ 5;
      this.INamed$2 = new BooleanSetting(var10011, true ^ true);
      String var10010 = DispatchException.$("\u0016\u00054\u001e'\u0006");
      int var16 = 2 & 5;
      boolean var18 = true;
      this.Rusherhack$53 = new BooleanSetting(var10010, Boolean.valueOf((var16 != 0)));
      this.FeatureManagerImpl = new EnumSetting<>(
         StringCapture.$("\n!+*=\"*!"),
         DispatchException.$("+0\u0005/\u000ef\u0006)\u0005-\u0003(\rf\u0003(\u001e)J2\u0002#J#\u0013#\u0019f\u0005 J#\u0004\"\u000f4\u0007#\u0004"),
         C_0171.OFF
      );
      String var10008 = StringCapture.$("\u001a!# .+*+");
      int var17 = 5 >> 2;
      this.Ʀ = new BooleanSetting(var10008, Boolean.valueOf((5 >> 2 != 0)));
      boolean var10006 = true;
      int var7 = var10004;
      this.GlobalsImpl14 = (var7 != 0);
      ShortListHudElementImpl2 = this;
      int var10003 = 1;
      Setting[] var8 = new Setting[var10001];
      var10003 = true;
      var10003 = 3 & 4;
      int var10005 = 1;
      var8[var10003] = this.H;
      var10005 = 5 >> 2;
      var8[5 >> 2] = this.y;
      boolean var12 = true;
      var8[2] = this.INamed$2;
      var12 = true;
      var8[3] = this.Rusherhack$53;
      var12 = true;
      var8[4] = this.FeatureManagerImpl;
      var12 = true;
      var8[5] = this.Ʀ;
      Module.registerSettings(var8);
   }

   @Subscribe(priority = -900)
   private void Module_AEAE70(EventMove$Mount var1) {
      String[] var4 = Ɛ.C_02B0();
      Boolean var10001 = (Boolean)Setting.getValue();
      if (Boolean.booleanValue()) {
         if (var4 == null || (this = EventMove$Mount.getEntity()) != null) {
            class_1297.method_73189();
            class_2338 var6 = class_2338.method_49638(class_243.method_1019(EventMove.getMotion()));
            class_638.method_8500(var6);
            if (class_2818.method_12223()) {
               int var10009 = 3 >> 1;
               class_1297.method_18799(class_243.field_1353);
               EventMove.setMotion(class_243.field_1353);
               boolean var10013 = true;
               Object var11 = this;
               ((Module_7BB173)var1).GlobalsImpl14 = (boolean)var11;
            }
         }
      }
   }

   static {
      long var5 = a ^ 10769188414439L;
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = -8314945739811396528L;
      int var4 = (int)var0.doFinal(new byte[]{(byte)(var2 >>> 56), (byte)(var2 >>> 48), (byte)(var2 >>> 40), (byte)(var2 >>> 32), (byte)(var2 >>> 24), (byte)(var2 >>> 16), (byte)(var2 >>> 8), (byte)var2});
      long var7 = (((Object[])var4)[0] & 255L) << 56 | (((Object[])var4)[1] & 255L) << 48 | (((Object[])var4)[2] & 255L) << 40 | (((Object[])var4)[3] & 255L) << 32 | (((Object[])var4)[4] & 255L) << 24 | (((Object[])var4)[5] & 255L) << 16 | (((Object[])var4)[6] & 255L) << 8 | ((Object[])var4)[7] & 255L;
      int var10001 = -1;
      f = var7;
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
            int var6 = (char)((char)(var5 & 31) << 6);
            var5 = var0[++var4];
            var6 = (char)(var6 | (char)(var5 & 63));
            var3[var1++] = (char)var6;
         } else if (var4 < var2 - 2) {
            int var12 = (char)((char)(var5 & 15) << '\f');
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63) << 6);
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63));
            var3[var1++] = (char)var12;
         }
      }

      return new String(var3, 0, var1);
   }
}
