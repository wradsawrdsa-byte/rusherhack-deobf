package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_151;
import net.minecraft.class_1657;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_746;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.DrawMode;
import org.rusherhack.client.api.system.IFieldRegistry$Accessor;
import org.rusherhack.client.api.system.IRelationManager;
import org.rusherhack.client.api.system.IRotationManager;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.api.utils.RotationUtils;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.core.command.argument.StringCapture;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;

public final class a extends ToggleableModule {
   public static a Ũ;
   private final C_0207 C_03E3;
   private final NumberSetting<Integer> Ҥ;
   private class_1309 Rusherhack$146;
   private float[] C_0236;
   private static final long a = 97675874811207L;
   private static final Map e = new HashMap(13);
   private static final long f;

   public a() {
      super(DrawMode.$("EkpEnieks"), StringCapture.$("\u000e:; \".;&,.##6o.&\"<o6 :=o- 8"), ModuleCategory.COMBAT);
      C_0207 var10003 = new C_0207();
      boolean var10005 = true;
      var10003.C_03E3 = C_0207.Є(true ^ true, true & true);
      String var9 = DrawMode.$("B|svfthhfpnki");
      String var10006 = StringCapture.$("\u0007 8o\".!6o;&,$<o&!o;'*o):;:=*o; o*7;=._q #.;*");
      int var10007 = 3 & 4;
      int var10009 = 1;
      Integer var13 = var10007;
      int var10008 = 2 & 5;
      boolean var10010 = true;
      Integer var14 = var10008;
      var10009 = (int)f;
      boolean var10011 = true;
      this.Ҥ = new NumberSetting<>(var9, var10006, var13, var14, var10009);
      Ũ = this;
      org.rusherhack.client.RusherhackImpl49.Ɣ();
      String var10004 = DrawMode.$("pfv`as");
      IFieldRegistry$Accessor var7 = this::į;
      FieldRegistryImpl.registerField(this, var10004, var7);
      boolean var10 = true;
      Setting[] var8 = new Setting[2];
      boolean var11 = true;
      int var12 = 3 ^ 3;
      boolean var15 = true;
      var8[var12] = this.C_03E3;
      int var16 = 5 >> 2;
      var8[5 >> 2] = this.Ҥ;
      Module.registerSettings(var8);
   }

   public float[] Ώ() {
      return this.C_0236;
   }

   public boolean RusherhackImpl10() {
      if (this.C_0236 != null) {
         int var1 = 2 ^ 3;
         return true ^ true;
      } else {
         boolean var10002 = true;
         return false;
      }
   }

   public class_1309 į() {
      int[] var3 = org.rusherhack.client.impl.Module_9862F5.ƒ();
      return var3 == null && !ToggleableModule.isToggled() ? null : this.Rusherhack$146;
   }

   private class_1309 Rusherhack$70() {
      a var9 = this;
      class_1309 var10 = null;
      double var5 = 100.0;
      Object var10000 = 5 >> 3;
      boolean var10002 = true;
      Object var7 = var10000;
      org.rusherhack.client.impl.Module_9862F5.ƒ();
      Object var10001 = 2 & 5;
      boolean var10003 = true;
      Object var8 = var10001;
      var10001 = WorldUtils.getEntities();
      Iterator var14 = List.iterator();
      List var3 = (List)var10001;

      do {
         class_1309 var11;
         while (true) {
            class_1297 var4;
            Object var10004;
            while (true) {
               if (!Iterator.hasNext()) {
                  return var10;
               }

               class_1297 var17 = var4 = (class_1297)Iterator.next();
               if (var3 == null) {
                  if (!(var17 instanceof class_1309)) {
                     continue;
                  }

                  var17 = var4;
               }

               var11 = (class_1309)var17;
               var10004 = C_0207.f(var11);
               if (var3 != null) {
                  break;
               }

               if (var10004 != 0) {
                  var10004 = var4 instanceof class_1657;
                  break;
               }
            }

            label104:
            if (var3 == null) {
               if (var10004 != 0) {
                  class_1657 var12 = (class_1657)var4;
                  var10004 = var9.C_03E3;
                  boolean var10005 = C_0207.EnumSetting$2();
                  if (var3 != null) {
                     break label104;
                  }

                  if (var10005) {
                     RusherHackAPI.getRelationManager();
                     class_1657.method_5477();
                     var7 = IRelationManager.isEnemy(class_2561.getString());
                  }
               }

               var10004 = var7;
            }

            label118:
            if (var3 == null) {
               if (var10004 == 0) {
                  var10004 = var8;
                  if (var3 != null) {
                     break label118;
                  }

                  if (var8 != false) {
                     continue;
                  }
               }

               var10004 = Globals.mc.field_1724;
               if (var3 != null) {
                  break;
               }

               class_746.method_6057(var4);
            }

            if (var10004 != 0) {
               break;
            }
         }

         Object var18;
         label90: {
            label89: {
               class_746.method_33571();
               double var15;
               var18 = var15 = class_243.method_1022(class_1297.method_73189());
               if (var3 == null) {
                  if (!(var18 < var5)) {
                     var18 = var7;
                     if (var3 != null) {
                        break label90;
                     }

                     if (var7 == false) {
                        break label89;
                     }

                     var18 = var8;
                     if (var3 != null) {
                        break label90;
                     }

                     if (var8 != false) {
                        break label89;
                     }
                  }

                  var18 = var15;
               }

               var5 = (double)var18;
               var10 = var11;
            }

            var18 = var7;
         }

         var8 = var18;
      } while (var3 == null);

      return var10;
   }

   @Subscribe
   private void Ά(EventUpdate var1) {
      int[] var4;
      a var5;
      Object var10002;
      label37: {
         var5 = this;
         int[] var10000 = org.rusherhack.client.impl.Module_9862F5.ƒ();
         Object var10 = null;
         var5.Rusherhack$146 = (class_1309)var10;
         Object var11 = null;
         var5.C_0236 = (float[])var11;
         var4 = var10000;
         class_746 var10001 = class_746.method_6115();
         if (var4 == null) {
            if (var10001 == false) {
               return;
            }

            var10001 = Globals.mc.field_1724;
            var10002 = var4;
            if (var4 != null) {
               break label37;
            }

            ItemUtils.isRangedWeapon(class_746.method_5998(class_746.method_6058()));
         }

         if (var10001 == false) {
            return;
         }

         class_1309 var12 = Rusherhack$70();
         var5.Rusherhack$146 = var12;
         var10002 = var5.Rusherhack$146;
      }

      if (var4 != null || var10002 != null) {
         class_1309.method_5829();
         class_238.method_1005();
         NumberSetting var10006 = var5.Ҥ;
         Integer var10007 = (Integer)Setting.getValue();
         int var13 = Integer.intValue();
         Integer var14 = var10007;
         class_243 var17;
         float[] var16 = RotationUtils.getRotations(var17 = org.rusherhack.client.GlobalsImpl2.ύ((class_243)var10006, (class_1309)var14, var13));
         Object var18 = 3 >> 1;
         int var10009 = 3 >> 1;
         int var10013 = 3 >> 1;
         ((Object[])var16[3 >> 1])[Globals.mc.field_1724] = (double)((float)(class_746.method_33571() + class_243.method_1022(var17) * -0.15000000596046448));
         IRotationManager var10010 = RusherHackAPI.getRotationManager();
         int var10012 = 3 ^ 3;
         boolean var10014 = true;
         float var10011 = var16[var10012];
         int var10015 = 5 >> 2;
         IRotationManager.updateRotation(var10011, var16[5 >> 2]);
         IRotationManager var15 = var10010;
         ((a)var18).C_0236 = (float[])var15;
      }
   }

   static {
      long var5 = a ^ 132147894281324L;
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var5 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var5 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = -7672149853482856123L;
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
