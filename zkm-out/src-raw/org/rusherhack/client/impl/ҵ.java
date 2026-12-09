package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_151;
import net.minecraft.class_243;
import net.minecraft.class_2708;
import net.minecraft.class_2828;
import net.minecraft.class_6373;
import net.minecraft.class_746;
import org.rusherhack.client.api.events.client.EventTimerSpeed;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.PlayerUtils;
import org.rusherhack.client.api.utils.objects.PlayerInput;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.MathUtils;

public final class ҵ extends ToggleableModule {
   private final BooleanSetting ө;
   private final BooleanSetting Ȯ;
   private float ѷ;
   private final NumberSetting<Integer> Ϛ;
   private final EnumSetting<Ü> Ҕ = new EnumSetting<>(MathUtils.$("QIxC"), Ü.NORMAL);
   public static ҵ Ǔ;
   private int ƀ;
   public boolean Ҳ;
   private static final Map e = new HashMap(13);

   @Subscribe
   private void ȵ(EventTimerSpeed var1) {
      int var4 = Ș.ς();
      EventTimerSpeed var5 = var1;
      ҵ var6 = this;
      IFeature var7 = var6;
      if (var4 != 0) {
         var7 = var6.Ҕ;
         if (Setting.getValue() != Ü.TIMER) {
            return;
         }
      }

      float var10;
      int var8 = (var10 = ((ҵ)var7).ѷ - 1.0F) == 0.0F ? 0 : (var10 < 0.0F ? -1 : 1);
      if (var4 != 0) {
         if (!var8) {
            return;
         }

         int var9 = 5 >> 2;
      }

      EventTimerSpeed.setSpeed(var6.ѷ);
      boolean var10004 = true;
      EventTimerSpeed.setOverrideTimer((boolean)var5);
   }

   @Override
   public String getMetadata() {
      return String.valueOf(Math.min((Integer)Setting.getValue(), Integer.intValue()));
   }

   @Subscribe
   private void ȑ(EventUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 000: invokestatic org/rusherhack/client/impl/Ș.Ō ()I
      // 003: istore 4
      // 005: aload 0
      // 006: aload 1
      // 007: astore 0
      // 008: astore 1
      // 009: aload 1
      // 00a: checkcast org/rusherhack/client/impl/ҵ
      // 00d: getfield org/rusherhack/client/impl/ҵ.Ҳ Z
      // 010: iload 4
      // 012: ifne 036
      // 015: ifeq 023
      // 018: goto 022
      // 01b: checkcast net/minecraft/class_151
      // 01e: invokestatic org/rusherhack/client/impl/ҵ.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 021: athrow
      // 022: return
      // 023: aload 1
      // 024: iload 4
      // 026: ifne 20d
      // 029: invokestatic org/rusherhack/client/impl/ҵ.հ ()Z
      // 02c: goto 036
      // 02f: checkcast net/minecraft/class_151
      // 032: invokestatic org/rusherhack/client/impl/ҵ.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 035: athrow
      // 036: ifeq 20c
      // 039: aload 1
      // 03a: checkcast org/rusherhack/client/impl/ҵ
      // 03d: getfield org/rusherhack/client/impl/ҵ.Ҕ Lorg/rusherhack/core/setting/EnumSetting;
      // 040: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 043: checkcast org/rusherhack/client/impl/Ü
      // 046: invokestatic org/rusherhack/client/impl/Ü.ordinal ()I
      // 049: lookupswitch 450 2 0 34 1 275
      // 064: checkcast net/minecraft/class_151
      // 067: invokestatic org/rusherhack/client/impl/ҵ.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 06a: athrow
      // 06b: aload 1
      // 06c: goto 076
      // 06f: checkcast net/minecraft/class_151
      // 072: invokestatic org/rusherhack/client/impl/ҵ.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 075: athrow
      // 076: bipush 0
      // 077: ifne 159
      // 07a: checkcast org/rusherhack/client/impl/ҵ
      // 07d: getfield org/rusherhack/client/impl/ҵ.ƀ I
      // 080: iload 4
      // 082: ifne 0bd
      // 085: goto 08f
      // 088: checkcast net/minecraft/class_151
      // 08b: invokestatic org/rusherhack/client/impl/ҵ.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 08e: athrow
      // 08f: ifle 147
      // 092: goto 09c
      // 095: checkcast net/minecraft/class_151
      // 098: invokestatic org/rusherhack/client/impl/ҵ.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 09b: athrow
      // 09c: bipush 5
      // 09d: bipush 3
      // 09e: ishr
      // 09f: aload 1
      // 0a0: bipush 3
      // 0a1: bipush 1
      // 0a2: ishr
      // 0a3: dup
      // 0a4: dup
      // 0a5: pop2
      // 0a6: istore 9
      // 0a8: checkcast org/rusherhack/client/impl/ҵ
      // 0ab: iload 9
      // 0ad: putfield org/rusherhack/client/impl/ҵ.Ҳ Z
      // 0b0: bipush 1
      // 0b1: dup
      // 0b2: pop2
      // 0b3: goto 0bd
      // 0b6: checkcast net/minecraft/class_151
      // 0b9: invokestatic org/rusherhack/client/impl/ҵ.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0bc: athrow
      // 0bd: dup
      // 0be: istore 0
      // 0bf: aload 1
      // 0c0: dup
      // 0c1: checkcast org/rusherhack/client/impl/ҵ
      // 0c4: getfield org/rusherhack/client/impl/ҵ.ƀ I
      // 0c7: swap
      // 0c8: checkcast org/rusherhack/client/impl/ҵ
      // 0cb: getfield org/rusherhack/client/impl/ҵ.Ϛ Lorg/rusherhack/core/setting/NumberSetting;
      // 0ce: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0d1: checkcast java/lang/Integer
      // 0d4: invokestatic java/lang/Integer.intValue ()I
      // 0d7: invokestatic java/lang/Math.min (II)I
      // 0da: if_icmpge 106
      // 0dd: iinc 0 1
      // 0e0: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0e3: checkcast net/minecraft/class_310
      // 0e6: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0e9: invokestatic net/minecraft/class_746.method_5773 ()V
      // 0ec: iload 0
      // 0ed: iload 4
      // 0ef: ifne 136
      // 0f2: goto 0fc
      // 0f5: checkcast net/minecraft/class_151
      // 0f8: invokestatic org/rusherhack/client/impl/ҵ.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0fb: athrow
      // 0fc: goto 0bf
      // 0ff: checkcast net/minecraft/class_151
      // 102: invokestatic org/rusherhack/client/impl/ҵ.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 105: athrow
      // 106: aload 1
      // 107: dup
      // 108: bipush 3
      // 109: bipush 3
      // 10a: ixor
      // 10b: bipush 1
      // 10c: dup
      // 10d: pop2
      // 10e: istore 10
      // 110: checkcast org/rusherhack/client/impl/ҵ
      // 113: iload 10
      // 115: putfield org/rusherhack/client/impl/ҵ.Ҳ Z
      // 118: iload 4
      // 11a: ifne 148
      // 11d: checkcast org/rusherhack/client/impl/ҵ
      // 120: getfield org/rusherhack/client/impl/ҵ.Ȯ Lorg/rusherhack/core/setting/BooleanSetting;
      // 123: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 126: checkcast java/lang/Boolean
      // 129: invokestatic java/lang/Boolean.booleanValue ()Z
      // 12c: goto 136
      // 12f: checkcast net/minecraft/class_151
      // 132: invokestatic org/rusherhack/client/impl/ҵ.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 135: athrow
      // 136: ifeq 147
      // 139: aload 1
      // 13a: invokestatic org/rusherhack/client/api/feature/module/ToggleableModule.toggle ()V
      // 13d: goto 147
      // 140: checkcast net/minecraft/class_151
      // 143: invokestatic org/rusherhack/client/impl/ҵ.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 146: athrow
      // 147: aload 1
      // 148: bipush 3
      // 149: bipush 3
      // 14a: ixor
      // 14b: bipush 1
      // 14c: dup
      // 14d: pop2
      // 14e: istore 11
      // 150: checkcast org/rusherhack/client/impl/ҵ
      // 153: iload 11
      // 155: putfield org/rusherhack/client/impl/ҵ.ƀ I
      // 158: return
      // 159: goto 076
      // 15c: aload 1
      // 15d: checkcast org/rusherhack/client/impl/ҵ
      // 160: getfield org/rusherhack/client/impl/ҵ.ƀ I
      // 163: iload 4
      // 165: ifne 1ae
      // 168: ifle 231
      // 16b: goto 175
      // 16e: checkcast net/minecraft/class_151
      // 171: invokestatic org/rusherhack/client/impl/ҵ.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 174: athrow
      // 175: aload 1
      // 176: dup
      // 177: dup
      // 178: checkcast org/rusherhack/client/impl/ҵ
      // 17b: getfield org/rusherhack/client/impl/ҵ.ƀ I
      // 17e: bipush 5
      // 17f: bipush 2
      // 180: ishr
      // 181: dup
      // 182: dup
      // 183: pop2
      // 184: isub
      // 185: istore 12
      // 187: checkcast org/rusherhack/client/impl/ҵ
      // 18a: iload 12
      // 18c: putfield org/rusherhack/client/impl/ҵ.ƀ I
      // 18f: iload 4
      // 191: ifne 1f9
      // 194: goto 19e
      // 197: checkcast net/minecraft/class_151
      // 19a: invokestatic org/rusherhack/client/impl/ҵ.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 19d: athrow
      // 19e: checkcast org/rusherhack/client/impl/ҵ
      // 1a1: getfield org/rusherhack/client/impl/ҵ.ƀ I
      // 1a4: goto 1ae
      // 1a7: checkcast net/minecraft/class_151
      // 1aa: invokestatic org/rusherhack/client/impl/ҵ.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1ad: athrow
      // 1ae: ifne 1f8
      // 1b1: aload 1
      // 1b2: iload 4
      // 1b4: ifne 1ec
      // 1b7: goto 1c1
      // 1ba: checkcast net/minecraft/class_151
      // 1bd: invokestatic org/rusherhack/client/impl/ҵ.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1c0: athrow
      // 1c1: checkcast org/rusherhack/client/impl/ҵ
      // 1c4: getfield org/rusherhack/client/impl/ҵ.Ȯ Lorg/rusherhack/core/setting/BooleanSetting;
      // 1c7: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1ca: checkcast java/lang/Boolean
      // 1cd: invokestatic java/lang/Boolean.booleanValue ()Z
      // 1d0: ifeq 1eb
      // 1d3: goto 1dd
      // 1d6: checkcast net/minecraft/class_151
      // 1d9: invokestatic org/rusherhack/client/impl/ҵ.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1dc: athrow
      // 1dd: aload 1
      // 1de: invokestatic org/rusherhack/client/api/feature/module/ToggleableModule.toggle ()V
      // 1e1: goto 1eb
      // 1e4: checkcast net/minecraft/class_151
      // 1e7: invokestatic org/rusherhack/client/impl/ҵ.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1ea: athrow
      // 1eb: aload 1
      // 1ec: fconst_1
      // 1ed: fstore 13
      // 1ef: checkcast org/rusherhack/client/impl/ҵ
      // 1f2: fload 13
      // 1f4: putfield org/rusherhack/client/impl/ҵ.ѷ F
      // 1f7: return
      // 1f8: aload 1
      // 1f9: dup
      // 1fa: checkcast org/rusherhack/client/impl/ҵ
      // 1fd: getfield org/rusherhack/client/impl/ҵ.ƀ I
      // 200: i2f
      // 201: fstore 14
      // 203: checkcast org/rusherhack/client/impl/ҵ
      // 206: fload 14
      // 208: putfield org/rusherhack/client/impl/ҵ.ѷ F
      // 20b: return
      // 20c: aload 1
      // 20d: fconst_1
      // 20e: aload 1
      // 20f: dup
      // 210: checkcast org/rusherhack/client/impl/ҵ
      // 213: getfield org/rusherhack/client/impl/ҵ.ƀ I
      // 216: bipush 3
      // 217: bipush 1
      // 218: ishr
      // 219: dup
      // 21a: dup
      // 21b: pop2
      // 21c: iadd
      // 21d: istore 15
      // 21f: checkcast org/rusherhack/client/impl/ҵ
      // 222: iload 15
      // 224: putfield org/rusherhack/client/impl/ҵ.ƀ I
      // 227: fstore 16
      // 229: checkcast org/rusherhack/client/impl/ҵ
      // 22c: fload 16
      // 22e: putfield org/rusherhack/client/impl/ҵ.ѷ F
      // 231: return
   }

   public ҵ() {
      super(MathUtils.$("ruEwutOzR"), org.rusherhack.client.τ.ˤ("L@x@x\u0015hE=XrCxXx[iF=Bu\\qP=FiTsQt[z\u0015nAtYq"), ModuleCategory.PLAYER);
      String var10010 = org.rusherhack.client.τ.ˤ("I\\~^n");
      boolean var10013 = true;
      Integer var10011 = 20;
      int var10014 = 3 >> 1;
      Integer var10012 = 3 >> 1;
      boolean var10015 = true;
      this.Ϛ = new NumberSetting<>(var10010, var10011, var10012, 100);
      String var10009 = MathUtils.$("giRsbuU}DpC");
      int var13 = 3 ^ 3;
      boolean var15 = true;
      this.Ȯ = new BooleanSetting(var10009, Boolean.valueOf((var13 != 0)));
      String var10008 = org.rusherhack.client.τ.ˤ("\u0007\u007f\u0007i");
      int var14 = 3 & 5;
      this.ө = new BooleanSetting(var10008, true & true);
      float var7 = 1.0F;
      this.ѷ = var7;
      Ǔ = this;
      int var10003 = 1;
      Setting[] var10001 = new Setting[4];
      var10003 = true;
      var10003 = 3 & 4;
      int var10005 = 1;
      var10001[var10003] = this.Ҕ;
      var10005 = 3 >> 1;
      var10001[3 >> 1] = this.Ϛ;
      boolean var11 = true;
      var10001[2] = this.Ȯ;
      var11 = true;
      var10001[3] = this.ө;
      Module.registerSettings(var10001);
   }

   private boolean հ() {
      int var3 = Ș.Ō();
      class_243 var5;
      double var6;
      int var10001 = (var6 = (var5 = class_746.method_18798()).field_1352 - 0.0) == 0.0 ? 0 : (var6 < 0.0 ? -1 : 1);
      if (var3 == 0) {
         if (var10001 == 0) {
            double var7;
            var10001 = (var7 = Math.abs(var5.field_1351) - 0.1) == 0.0 ? 0 : (var7 < 0.0 ? -1 : 1);
            if (var3 != 0) {
               return (var10001 != 0);
            }

            if (var10001 <= 0) {
               double var8;
               var10001 = (var8 = var5.field_1350 - 0.0) == 0.0 ? 0 : (var8 < 0.0 ? -1 : 1);
               if (var3 != 0) {
                  return (var10001 != 0);
               }

               label41:
               if (var10001 == 0) {
                  PlayerUtils.getInput();
                  boolean var10002 = PlayerInput.hasHorizontalInput();
                  if (var3 == 0) {
                     if (var10002) {
                        break label41;
                     }

                     var10002 = false;
                     boolean var10004 = true;
                  }

                  return var10002;
               }
            }
         }

         var10001 = 1;
         boolean var10003 = true;
      }

      return (var10001 != 0);
   }

   @Subscribe
   private void К(EventPacket$Receive var1) {
      int var4 = Ș.ς();
      EventPacket$Receive var10 = var1;
      ҵ var11 = this;
      Object var10001 = EventPacket.getPacket() instanceof class_2708;
      if (var4 != 0) {
         if (var10001 != 0) {
            int var10003 = 5 >> 3;
            boolean var10005 = true;
            int var9 = var10003;
            var11.ƀ = var9;
            if (var4 != 0) {
               Boolean var13 = (Boolean)Setting.getValue();
               if (!Boolean.booleanValue()) {
                  return;
               }
            }

            ToggleableModule.toggle();
            return;
         }

         var10001 = var11.ө;
         Boolean var10002 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      if (var4 != 0) {
         if (var10001 == 0) {
            return;
         }

         var10001 = var11;
         հ();
      }

      label75: {
         label67:
         if (var4 != 0) {
            if (var10001 != 0) {
               var10001 = var11.ƀ;
               if (var4 == 0) {
                  break label67;
               }

               if (var11.ƀ <= 0) {
                  return;
               }
            }

            var10001 = var10;
            if (var4 == 0) {
               break label75;
            }

            boolean var12 = EventPacket.getPacket() instanceof class_6373;
         }

         if (var10001 == 0) {
            return;
         }
      }

      int var10004 = 5 >> 2;
      EventCancellable.setCancelled((5 >> 2 != 0));
   }

   @Subscribe
   private void í(EventPacket$Send var1) {
      int var4 = Ș.Ō();
      EventPacket$Send var5 = var1;
      ҵ var6 = this;
      Boolean var10001 = (Boolean)Setting.getValue();
      Object var10002 = Boolean.booleanValue();
      if (var4 == 0) {
         if (var10002 != 0) {
            return;
         }

         var10002 = var6;
         հ();
      }

      label40: {
         if (var4 == 0) {
            if (var10002 != 0) {
               return;
            }

            var10002 = var5;
            if (var4 != 0) {
               break label40;
            }

            boolean var10003 = EventPacket.getPacket() instanceof class_2828;
         }

         if (var10002 == 0) {
            return;
         }
      }

      int var10005 = 4 ^ 5;
      EventCancellable.setCancelled(true ^ true);
   }

   @Override
   public void onEnable() {
      int var10003 = 5 >> 3;
      boolean var10005 = true;
      int var7 = var10003;
      this.ƀ = var7;
      float var8 = 1.0F;
      this.ѷ = var8;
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
