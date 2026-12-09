package org.rusherhack.client.impl;

import java.awt.Color;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2382;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_3486;
import net.minecraft.class_3610;
import net.minecraft.class_3965;
import net.minecraft.class_638;
import net.minecraft.class_746;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.internal.EventBaritoneControl;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.command.arg.ItemReference;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.IRenderer3D;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.client.api.utils.objects.Scrollbar;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.core.utils.Timer;

public final class Module_76BBAF extends ToggleableModule {
   private HashMap<class_2338, class_3965> C_04D7;
   private final ColorSetting Module_82CD12;
   private final BooleanSetting Rusherhack$152;
   private final BooleanSetting Χ;
   private final BooleanSetting ArgImpl9;
   private final EnumSetting<C_0217> ґ;
   private final NumberSetting<Float> Rusherhack$35;
   private long ListHudElement$ListItem$2;
   private class_3965 BooleanSetting$6;
   private final BooleanSetting Ǭ;
   private final BooleanSetting Rusherhack$13;
   private final Timer Rusherhack$43;
   private class_2338 ӊ;
   private final BooleanSetting ɂ;
   private final NumberSetting<Integer> C_0171;
   private final BooleanSetting Ū;
   private final BooleanSetting ǭ;
   private final BooleanSetting Ó;
   private final NumberSetting<Float> Module_D18B59;
   private static final long a = 101551467569047L;
   private static final Map e = new HashMap(13);
   private static final long j;

   public Module_76BBAF() {
      Ɛ.C_02B0();
      super(
         Scrollbar.$("o!I<_+n+Q!J+N"),
         ItemReference.$("n\u001fD\u001a[V_\u0017\\\u0013ZVI\u0018LVD\u0017^\u0017\b\u0005G\u0003Z\u0015M\u0005\b\u0001A\u0002@VJ\u001aG\u0015C\u0005"),
         ModuleCategory.WORLD
      );
      this.ґ = new EnumSetting<>(Scrollbar.$("\u001eN'S<U:E"), C_0217.LOWEST);
      this.Module_D18B59 = new NumberSetting<>(ItemReference.$("$I\u0018O\u0013"), 4.0F, 1.0F, 6.0F);
      String var10023 = Scrollbar.$("x+P/E");
      int var10026 = 4 ^ 5;
      Integer var10024 = 4 ^ 5;
      int var10025 = 3 >> 2;
      boolean var10027 = true;
      Integer var52 = var10025;
      boolean var10028 = true;
      this.C_0171 = new NumberSetting<>(var10023, var10024, var52, 20);
      String var10022 = ItemReference.$("z\u0019\\\u0017\\\u0013");
      int var53 = 5 >> 2;
      this.Rusherhack$13 = new BooleanSetting(var10022, Boolean.valueOf((5 >> 2 != 0)));
      (new NumberSetting<Float>(Scrollbar.$("o>Y+X"), 180.0F, 20.0F, 180.0F)).Rusherhack$35 = NumberSetting.incremental(1.0);
      String var10021 = ItemReference.$("z\u0017Q\u0002Z\u0017K\u0013");
      int var51 = 2 ^ 3;
      this.Ǭ = new BooleanSetting(var10021, true ^ true);
      String var10020 = Scrollbar.$("o:N'_:x'N");
      int var50 = 2 ^ 3;
      this.Rusherhack$152 = new BooleanSetting(var10020, true ^ true);
      String var10019 = ItemReference.$("{\u0001I\u0006");
      int var49 = 5 >> 2;
      this.Ū = new BooleanSetting(var10019, Boolean.valueOf((5 >> 2 != 0)));
      String var10018 = Scrollbar.$("k/H+N");
      int var48 = 3 >> 1;
      this.ɂ = new BooleanSetting(var10018, Boolean.valueOf((3 >> 1 != 0)));
      String var10017 = ItemReference.$("4]\u0014J\u001aM5G\u001a]\u001bF\u0005");
      int var47 = 3 & 5;
      this.Χ = new BooleanSetting(var10017, true & true);
      String var10016 = Scrollbar.$("\u0002]8]");
      int var46 = 5 >> 2;
      this.ǭ = new BooleanSetting(var10016, Boolean.valueOf((5 >> 2 != 0)));
      String var10015 = ItemReference.$("z\u0013F\u0012M\u0004");
      int var44 = 4 ^ 5;
      this.ArgImpl9 = new BooleanSetting(var10015, true ^ true);
      String var10014 = Scrollbar.$("\u007f!P!N");
      boolean var45 = true;
      int var8 = 50;
      ColorSetting var10012 = new ColorSetting(var10014, ColorUtils.transparency(Color.CYAN, var8));
      int var41 = 3 >> 1;
      var10012.Module_82CD12 = ColorSetting.setThemeSync((3 >> 1 != 0));
      var10014 = ItemReference.$("&I\u0003[\u0013j\u0017Z\u001f\\\u0019F\u0013");
      int var42 = 3 >> 2;
      boolean var43 = true;
      this.Ó = new BooleanSetting(var10014, Boolean.valueOf((var42 != 0)));
      this.Rusherhack$43 = new Timer();
      long var9 = System.currentTimeMillis();
      this.ListHudElement$ListItem$2 = var9;
      HashMap var11 = new HashMap();
      this.C_04D7 = var11;
      Module_76BBAF var12 = this;
      this.BooleanSetting$6 = var12;
      Object var13 = null;
      this.ӊ = (class_2338)var13;
      BooleanSetting var10003 = ((Module_76BBAF)null).Rusherhack$13;
      int var10006 = 5 >> 2;
      Setting[] var10004 = new Setting[5 >> 2];
      int var15 = 1;
      var15 = 5 >> 3;
      int var10008 = 1;
      var10004[var15] = this.Rusherhack$35;
      Setting.addSubSettings(var10004);
      BooleanSetting var3 = var10003;
      var15 = 3 & 5;
      var10004 = new Setting[3 & 5];
      int var18 = 1;
      var18 = 5 >> 3;
      var10008 = true;
      var10004[var18] = this.Module_82CD12;
      Setting.addSubSettings(var10004);
      int var10007 = 4 ^ 5;
      Setting[] var10005 = new Setting[4 ^ 5];
      int var21 = 1;
      var21 = 3 & 4;
      int var10009 = 1;
      var10005[var21] = this.Χ;
      Setting.addSubSettings(var10005);
      var10008 = true;
      IFeature var20 = new Setting[10];
      var10008 = true;
      var10008 = 3 >> 2;
      int var10010 = 1;
      ((Object[])var20)[var10008] = this.ґ;
      var10010 = 5 >> 2;
      ((Object[])var20)[5 >> 2] = this.Module_D18B59;
      boolean var32 = true;
      ((Object[])var20)[2] = this.C_0171;
      var32 = true;
      ((Object[])var20)[3] = this.Rusherhack$13;
      var32 = true;
      ((Object[])var20)[4] = this.Ǭ;
      var32 = true;
      ((Object[])var20)[5] = this.Rusherhack$152;
      var32 = true;
      ((Object[])var20)[6] = this.Ū;
      var32 = true;
      ((Object[])var20)[7] = this.ɂ;
      var32 = true;
      ((Object[])var20)[8] = this.ǭ;
      var32 = true;
      ((Object[])var20)[9] = this.ArgImpl9;
      if (var3 != null) {
         Module.registerSettings((Setting<?>[])var20);
         if (!org.rusherhack.client.RusherhackImpl49.Ƴ) {
            return;
         }

         var20 = this;
         var10009 = 4 ^ 5;
         Setting[] var23 = new Setting[4 ^ 5];
         int var29 = 1;
         var29 = 2 & 5;
         boolean var10011 = true;
         var23[var29] = this.Ó;
      }

      Module.registerSettings((Setting<?>[])var20);
   }

   private HashMap<class_2338, class_3965> ԑ() {
      Module_76BBAF var6 = this;
      Ɛ.C_02B0();
      HashMap var8 = new HashMap();
      class_746.method_24515();
      Float var10004 = (Float)Setting.getValue();
      float var14 = Float.floatValue();
      List var25 = WorldUtils.getSphere((class_2382)var10004, var14);
      Iterator var5 = List.iterator();
      List var3 = var25;

      label113:
      while (true) {
         Iterator var10005 = Iterator.hasNext();

         while (var10005 != false) {
            var10005 = var5;
            class_2338 var21 = (class_2338)Iterator.next();
            class_2680 var7 = class_638.method_8320(var21);
            class_3610 var4 = class_638.method_8316(var21);
            class_2248 var9 = class_2680.method_26204();
            if (!class_3610.method_15771()) {
               continue label113;
            }

            Object var10011 = class_2680.method_45474();
            if (var3 != null) {
               if (var3 != null) {
                  if (var10011 == 0) {
                     continue label113;
                  }

                  var10011 = WorldUtils.checkCollision(var21);
               }

               if (var3 != null) {
                  if (var10011 == 0) {
                     continue label113;
                  }

                  var10011 = var4;
                  class_3610.method_15767(class_3486.field_15517);
               }

               label105:
               if (var3 != null) {
                  if (var10011 != 0) {
                     var10011 = var6.ɂ;
                     Boolean var10012 = (Boolean)Setting.getValue();
                     BooleanSetting var10013 = Boolean.booleanValue();
                     if (var3 != null) {
                        if (var10013 == false) {
                           continue label113;
                        }

                        var10013 = var6.Χ;
                        Boolean var10014 = (Boolean)Setting.getValue();
                        Boolean.booleanValue();
                     }

                     if (var3 == null) {
                        break label105;
                     }

                     if (var10013 == false && var9 == class_2246.field_10422) {
                        continue label113;
                     }
                  }

                  var10011 = var4;
                  class_3610.method_15767(class_3486.field_15518);
               }

               label97:
               if (var3 != null) {
                  if (var10011 != 0) {
                     var10011 = var6.ǭ;
                     Boolean var26 = (Boolean)Setting.getValue();
                     boolean var27 = Boolean.booleanValue();
                     if (var3 == null) {
                        break label97;
                     }

                     if (!var27) {
                        continue label113;
                     }
                  }

                  var10011 = Ɉ.D;
                  ToggleableModule.isToggled();
               }

               class_3965 var24;
               class_3965 var10017;
               if (var10011 != 0) {
                  class_746.method_73189();
                  double var29 = class_2338.method_10263();
                  class_243 var22;
                  class_2350.method_10142(
                     (var22 = class_243.method_1023(class_2338.method_10264(), (double)var21, class_2338.method_10260())).field_1352,
                     var22.field_1351,
                     var22.field_1350
                  );
                  class_2350 var23 = class_2350.method_10153();
                  int var10021 = 5 >> 3;
                  boolean var10023 = true;
                  int var15 = var10021;
                  class_2350 var16 = var23;
                  class_243 var10019 = org.rusherhack.client.GlobalsImpl11.Rusherhack$17(var21, var16, (var15 != 0));
                  int var10022 = 3 & 4;
                  boolean var10024 = true;
                  var10017 = var24 = new class_3965(var10019, var23, var21, (var10022 != 0));
               } else {
                  Boolean var28 = (Boolean)Setting.getValue();
                  Boolean.booleanValue();
                  Boolean var10016 = (Boolean)Setting.getValue();
                  Object var30 = Boolean.booleanValue();
                  NumberSetting var10018 = var6.Module_D18B59;
                  Float var31 = (Float)Setting.getValue();
                  double var17 = Float.floatValue();
                  Float var19 = var31;
                  NumberSetting var20 = var10018;
                  var10017 = var24 = org.rusherhack.client.GlobalsImpl7.Rusherhack$284((class_2338)var30, (boolean)var20, (boolean)var19, var17);
               }

               if (var10017 != null) {
                  HashMap.put(var21, var24);
               }
               continue label113;
            }
         }

         return var8;
      }
   }

   @Subscribe
   private void Rusherhack$119(EventRender3D var1) {
      String[] var4 = Ɛ.C_02B0();
      Module_76BBAF var5 = this;
      Boolean var10001 = (Boolean)Setting.getValue();
      if (Boolean.booleanValue()) {
         IRenderer3D var15 = EventRender3D.getRenderer();
         IRenderer3D.begin(EventRender3D.getMatrixStack());
         class_2338 var16 = ((Module_76BBAF)var1).ӊ;
         HashMap.keySet();
         Iterator var6 = Set.iterator();

         while (true) {
            if (!Iterator.hasNext()) {
               IRenderer3D.end();
               break;
            }

            class_2338 var7 = (class_2338)Iterator.next();
            if (var4 == null) {
               break;
            }

            Object var10013 = class_2338.equals(var16);
            int var10014 = 2 ^ 3;
            int var10016 = 2 ^ 3;
            ColorSetting var10015 = var5.Module_82CD12;
            int var12 = ColorSetting.getValueRGB();
            ColorSetting var13 = var10015;
            int var14 = var10014;
            IRenderer3D.drawBox((class_2338)var10013, (var14 != 0), (boolean)var13, var12);
         }
      }
   }

   @Subscribe
   private void Rusherhack$144(EventUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 000: invokestatic org/rusherhack/client/impl/Ɛ.C_02B0 ()[Ljava/lang/String;
      // 003: astore 4
      // 005: aload 0
      // 006: aload 1
      // 007: astore 0
      // 008: astore 1
      // 009: aload 1
      // 00a: dup
      // 00b: dup_x1
      // 00c: invokestatic org/rusherhack/client/impl/Module_76BBAF.ԑ ()Ljava/util/HashMap;
      // 00f: astore 14
      // 011: checkcast org/rusherhack/client/impl/Module_76BBAF
      // 014: aload 14
      // 016: putfield org/rusherhack/client/impl/Module_76BBAF.C_04D7 Ljava/util/HashMap;
      // 019: checkcast org/rusherhack/client/impl/Module_76BBAF
      // 01c: getfield org/rusherhack/client/impl/Module_76BBAF.C_04D7 Ljava/util/HashMap;
      // 01f: invokestatic java/util/HashMap.isEmpty ()Z
      // 022: aload 4
      // 024: ifnull 07e
      // 027: ifeq 054
      // 02a: goto 034
      // 02d: checkcast net/minecraft/class_151
      // 030: invokestatic org/rusherhack/client/impl/Module_76BBAF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 033: athrow
      // 034: aconst_null
      // 035: aload 1
      // 036: dup_x1
      // 037: aconst_null
      // 038: astore 15
      // 03a: checkcast org/rusherhack/client/impl/Module_76BBAF
      // 03d: aload 15
      // 03f: putfield org/rusherhack/client/impl/Module_76BBAF.ӊ Lnet/minecraft/class_2338;
      // 042: astore 16
      // 044: checkcast org/rusherhack/client/impl/Module_76BBAF
      // 047: aload 16
      // 049: putfield org/rusherhack/client/impl/Module_76BBAF.BooleanSetting$6 Lnet/minecraft/class_3965;
      // 04c: return
      // 04d: checkcast net/minecraft/class_151
      // 050: invokestatic org/rusherhack/client/impl/Module_76BBAF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 053: athrow
      // 054: aload 1
      // 055: aload 4
      // 057: ifnull 1de
      // 05a: dup
      // 05b: checkcast org/rusherhack/client/impl/Module_76BBAF
      // 05e: getfield org/rusherhack/client/impl/Module_76BBAF.Rusherhack$43 Lorg/rusherhack/core/utils/Timer;
      // 061: swap
      // 062: checkcast org/rusherhack/client/impl/Module_76BBAF
      // 065: getfield org/rusherhack/client/impl/Module_76BBAF.C_0171 Lorg/rusherhack/core/setting/NumberSetting;
      // 068: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 06b: checkcast java/lang/Integer
      // 06e: invokestatic java/lang/Integer.intValue ()I
      // 071: invokestatic org/rusherhack/core/utils/Timer.ticksPassed (I)Z
      // 074: goto 07e
      // 077: checkcast net/minecraft/class_151
      // 07a: invokestatic org/rusherhack/client/impl/Module_76BBAF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 07d: athrow
      // 07e: ifeq 1dd
      // 081: aconst_null
      // 082: astore 0
      // 083: aconst_null
      // 084: astore 5
      // 086: aload 1
      // 087: checkcast org/rusherhack/client/impl/Module_76BBAF
      // 08a: getfield org/rusherhack/client/impl/Module_76BBAF.C_04D7 Ljava/util/HashMap;
      // 08d: invokestatic java/util/HashMap.entrySet ()Ljava/util/Set;
      // 090: invokestatic java/util/Set.iterator ()Ljava/util/Iterator;
      // 093: astore 8
      // 095: aload 8
      // 097: invokestatic java/util/Iterator.hasNext ()Z
      // 09a: ifeq 1c4
      // 09d: aload 8
      // 09f: invokestatic java/util/Iterator.next ()Ljava/lang/Object;
      // 0a2: checkcast java/util/Map$Entry
      // 0a5: dup
      // 0a6: astore 7
      // 0a8: invokestatic java/util/Map$Entry.getKey ()Ljava/lang/Object;
      // 0ab: checkcast net/minecraft/class_2338
      // 0ae: astore 6
      // 0b0: aload 7
      // 0b2: invokestatic java/util/Map$Entry.getValue ()Ljava/lang/Object;
      // 0b5: checkcast net/minecraft/class_3965
      // 0b8: astore 9
      // 0ba: aload 4
      // 0bc: ifnull 1dd
      // 0bf: aload 0
      // 0c0: aload 4
      // 0c2: ifnull 0f2
      // 0c5: goto 0cf
      // 0c8: checkcast net/minecraft/class_151
      // 0cb: invokestatic org/rusherhack/client/impl/Module_76BBAF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ce: athrow
      // 0cf: ifnonnull 0e8
      // 0d2: goto 0dc
      // 0d5: checkcast net/minecraft/class_151
      // 0d8: invokestatic org/rusherhack/client/impl/Module_76BBAF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0db: athrow
      // 0dc: aload 6
      // 0de: astore 0
      // 0df: aload 9
      // 0e1: astore 5
      // 0e3: aload 8
      // 0e5: goto 097
      // 0e8: aload 1
      // 0e9: checkcast org/rusherhack/client/impl/Module_76BBAF
      // 0ec: getfield org/rusherhack/client/impl/Module_76BBAF.ґ Lorg/rusherhack/core/setting/EnumSetting;
      // 0ef: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0f2: checkcast org/rusherhack/client/impl/C_0217
      // 0f5: invokestatic org/rusherhack/client/impl/C_0217.ordinal ()I
      // 0f8: tableswitch 199 0 2 28 125 165
      // 114: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 117: goto 121
      // 11a: checkcast net/minecraft/class_151
      // 11d: invokestatic org/rusherhack/client/impl/Module_76BBAF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 120: athrow
      // 121: bipush 0
      // 122: ifne 19a
      // 125: checkcast net/minecraft/class_310
      // 128: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 12b: aload 6
      // 12d: invokestatic net/minecraft/class_2338.method_10263 ()I
      // 130: i2d
      // 131: aload 6
      // 133: invokestatic net/minecraft/class_2338.method_10264 ()I
      // 136: i2d
      // 137: aload 6
      // 139: invokestatic net/minecraft/class_2338.method_10260 ()I
      // 13c: i2d
      // 13d: invokestatic net/minecraft/class_746.method_5649 (DDD)D
      // 140: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 143: checkcast net/minecraft/class_310
      // 146: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 149: aload 0
      // 14a: invokestatic net/minecraft/class_2338.method_10263 ()I
      // 14d: i2d
      // 14e: aload 0
      // 14f: invokestatic net/minecraft/class_2338.method_10264 ()I
      // 152: i2d
      // 153: aload 0
      // 154: invokestatic net/minecraft/class_2338.method_10260 ()I
      // 157: i2d
      // 158: invokestatic net/minecraft/class_746.method_5649 (DDD)D
      // 15b: dcmpl
      // 15c: ifle 095
      // 15f: goto 169
      // 162: checkcast net/minecraft/class_151
      // 165: invokestatic org/rusherhack/client/impl/Module_76BBAF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 168: athrow
      // 169: aload 6
      // 16b: astore 0
      // 16c: aload 9
      // 16e: astore 5
      // 170: aload 4
      // 172: ifnonnull 095
      // 175: aload 6
      // 177: aload 4
      // 179: ifnull 192
      // 17c: invokestatic net/minecraft/class_2338.method_10264 ()I
      // 17f: aload 0
      // 180: invokestatic net/minecraft/class_2338.method_10264 ()I
      // 183: if_icmpge 095
      // 186: goto 190
      // 189: checkcast net/minecraft/class_151
      // 18c: invokestatic org/rusherhack/client/impl/Module_76BBAF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 18f: athrow
      // 190: aload 6
      // 192: astore 0
      // 193: aload 9
      // 195: astore 5
      // 197: goto 095
      // 19a: goto 121
      // 19d: aload 6
      // 19f: aload 4
      // 1a1: ifnull 1ba
      // 1a4: invokestatic net/minecraft/class_2338.method_10264 ()I
      // 1a7: aload 0
      // 1a8: invokestatic net/minecraft/class_2338.method_10264 ()I
      // 1ab: if_icmple 095
      // 1ae: goto 1b8
      // 1b1: checkcast net/minecraft/class_151
      // 1b4: invokestatic org/rusherhack/client/impl/Module_76BBAF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1b7: athrow
      // 1b8: aload 6
      // 1ba: astore 0
      // 1bb: aload 9
      // 1bd: astore 5
      // 1bf: aload 4
      // 1c1: ifnonnull 095
      // 1c4: aload 1
      // 1c5: aload 5
      // 1c7: aload 1
      // 1c8: aload 0
      // 1c9: astore 17
      // 1cb: checkcast org/rusherhack/client/impl/Module_76BBAF
      // 1ce: aload 17
      // 1d0: putfield org/rusherhack/client/impl/Module_76BBAF.ӊ Lnet/minecraft/class_2338;
      // 1d3: astore 18
      // 1d5: checkcast org/rusherhack/client/impl/Module_76BBAF
      // 1d8: aload 18
      // 1da: putfield org/rusherhack/client/impl/Module_76BBAF.BooleanSetting$6 Lnet/minecraft/class_3965;
      // 1dd: aload 1
      // 1de: checkcast org/rusherhack/client/impl/Module_76BBAF
      // 1e1: getfield org/rusherhack/client/impl/Module_76BBAF.BooleanSetting$6 Lnet/minecraft/class_3965;
      // 1e4: ifnonnull 1ef
      // 1e7: return
      // 1e8: checkcast net/minecraft/class_151
      // 1eb: invokestatic org/rusherhack/client/impl/Module_76BBAF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1ee: athrow
      // 1ef: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, org/rusherhack/client/impl/Module_76BBAF.lambda$onUpdate$0 (Lnet/minecraft/class_1799;)Z, (Lnet/minecraft/class_1799;)Z ]
      // 1f4: checkcast java/util/function/Predicate
      // 1f7: invokestatic org/rusherhack/client/api/utils/InventoryUtils.findItemHotbar (Ljava/util/function/Predicate;)I
      // 1fa: dup
      // 1fb: istore 0
      // 1fc: aload 4
      // 1fe: ifnull 21d
      // 201: bipush -1
      // 202: bipush 1
      // 203: dup
      // 204: pop2
      // 205: if_icmpne 21a
      // 208: goto 212
      // 20b: checkcast net/minecraft/class_151
      // 20e: invokestatic org/rusherhack/client/impl/Module_76BBAF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 211: athrow
      // 212: return
      // 213: checkcast net/minecraft/class_151
      // 216: invokestatic org/rusherhack/client/impl/Module_76BBAF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 219: athrow
      // 21a: getstatic org/rusherhack/client/C_045F.Ƴ Z
      // 21d: aload 4
      // 21f: ifnull 29d
      // 222: ifeq 273
      // 225: goto 22f
      // 228: checkcast net/minecraft/class_151
      // 22b: invokestatic org/rusherhack/client/impl/Module_76BBAF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 22e: athrow
      // 22f: aload 1
      // 230: checkcast org/rusherhack/client/impl/Module_76BBAF
      // 233: getfield org/rusherhack/client/impl/Module_76BBAF.Ó Lorg/rusherhack/core/setting/BooleanSetting;
      // 236: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 239: checkcast java/lang/Boolean
      // 23c: invokestatic java/lang/Boolean.booleanValue ()Z
      // 23f: aload 4
      // 241: ifnull 29d
      // 244: goto 24e
      // 247: checkcast net/minecraft/class_151
      // 24a: invokestatic org/rusherhack/client/impl/Module_76BBAF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 24d: athrow
      // 24e: ifeq 273
      // 251: goto 25b
      // 254: checkcast net/minecraft/class_151
      // 257: invokestatic org/rusherhack/client/impl/Module_76BBAF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 25a: athrow
      // 25b: aload 1
      // 25c: invokestatic java/lang/System.currentTimeMillis ()J
      // 25f: lstore 19
      // 261: checkcast org/rusherhack/client/impl/Module_76BBAF
      // 264: lload 19
      // 266: putfield org/rusherhack/client/impl/Module_76BBAF.ListHudElement$ListItem$2 J
      // 269: goto 273
      // 26c: checkcast net/minecraft/class_151
      // 26f: invokestatic org/rusherhack/client/impl/Module_76BBAF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 272: athrow
      // 273: aload 1
      // 274: dup
      // 275: aload 4
      // 277: ifnull 2a3
      // 27a: checkcast org/rusherhack/client/impl/Module_76BBAF
      // 27d: getfield org/rusherhack/client/impl/Module_76BBAF.Rusherhack$43 Lorg/rusherhack/core/utils/Timer;
      // 280: swap
      // 281: checkcast org/rusherhack/client/impl/Module_76BBAF
      // 284: getfield org/rusherhack/client/impl/Module_76BBAF.C_0171 Lorg/rusherhack/core/setting/NumberSetting;
      // 287: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 28a: checkcast java/lang/Integer
      // 28d: invokestatic java/lang/Integer.intValue ()I
      // 290: invokestatic org/rusherhack/core/utils/Timer.ticksPassed (I)Z
      // 293: goto 29d
      // 296: checkcast net/minecraft/class_151
      // 299: invokestatic org/rusherhack/client/impl/Module_76BBAF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 29c: athrow
      // 29d: ifne 2a1
      // 2a0: return
      // 2a1: aload 1
      // 2a2: dup
      // 2a3: dup_x1
      // 2a4: checkcast org/rusherhack/client/impl/Module_76BBAF
      // 2a7: getfield org/rusherhack/client/impl/Module_76BBAF.BooleanSetting$6 Lnet/minecraft/class_3965;
      // 2aa: invokestatic net/minecraft/class_3965.method_17777 ()Lnet/minecraft/class_2338;
      // 2ad: astore 5
      // 2af: checkcast org/rusherhack/client/impl/Module_76BBAF
      // 2b2: getfield org/rusherhack/client/impl/Module_76BBAF.BooleanSetting$6 Lnet/minecraft/class_3965;
      // 2b5: invokestatic net/minecraft/class_3965.method_17780 ()Lnet/minecraft/class_2350;
      // 2b8: astore 8
      // 2ba: checkcast org/rusherhack/client/impl/Module_76BBAF
      // 2bd: getfield org/rusherhack/client/impl/Module_76BBAF.Rusherhack$13 Lorg/rusherhack/core/setting/BooleanSetting;
      // 2c0: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2c3: checkcast java/lang/Boolean
      // 2c6: invokestatic java/lang/Boolean.booleanValue ()Z
      // 2c9: aload 4
      // 2cb: ifnull 38b
      // 2ce: ifeq 388
      // 2d1: goto 2db
      // 2d4: checkcast net/minecraft/class_151
      // 2d7: invokestatic org/rusherhack/client/impl/Module_76BBAF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2da: athrow
      // 2db: invokestatic org/rusherhack/client/api/RusherHackAPI.getRotationManager ()Lorg/rusherhack/client/api/system/IRotationManager;
      // 2de: dup
      // 2df: astore 7
      // 2e1: aload 5
      // 2e3: aload 8
      // 2e5: aload 1
      // 2e6: checkcast org/rusherhack/client/impl/Module_76BBAF
      // 2e9: getfield org/rusherhack/client/impl/Module_76BBAF.Rusherhack$35 Lorg/rusherhack/core/setting/NumberSetting;
      // 2ec: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2ef: checkcast java/lang/Float
      // 2f2: invokestatic java/lang/Float.floatValue ()F
      // 2f5: astore 21
      // 2f7: astore 22
      // 2f9: checkcast net/minecraft/class_2338
      // 2fc: aload 22
      // 2fe: checkcast net/minecraft/class_2350
      // 301: aload 21
      // 303: invokestatic org/rusherhack/client/api/system/IRotationManager.updateRotation (Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;F)V
      // 306: getstatic org/rusherhack/client/impl/Ɉ.D Lorg/rusherhack/client/impl/Ɉ;
      // 309: invokestatic org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 30c: aload 4
      // 30e: ifnull 38b
      // 311: ifne 388
      // 314: goto 31e
      // 317: checkcast net/minecraft/class_151
      // 31a: invokestatic org/rusherhack/client/impl/Module_76BBAF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 31d: athrow
      // 31e: aload 7
      // 320: aload 5
      // 322: aload 8
      // 324: astore 23
      // 326: checkcast net/minecraft/class_2338
      // 329: aload 23
      // 32b: checkcast net/minecraft/class_2350
      // 32e: invokestatic org/rusherhack/client/api/system/IRotationManager.isLookingAt (Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;)Z
      // 331: aload 4
      // 333: ifnull 38b
      // 336: goto 340
      // 339: checkcast net/minecraft/class_151
      // 33c: invokestatic org/rusherhack/client/impl/Module_76BBAF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 33f: athrow
      // 340: ifne 388
      // 343: goto 34d
      // 346: checkcast net/minecraft/class_151
      // 349: invokestatic org/rusherhack/client/impl/Module_76BBAF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 34c: athrow
      // 34d: aload 7
      // 34f: aload 5
      // 351: aload 8
      // 353: checkcast net/minecraft/class_2350
      // 356: invokestatic net/minecraft/class_2338.method_10093 (Lnet/minecraft/class_2350;)Lnet/minecraft/class_2338;
      // 359: aload 8
      // 35b: invokestatic net/minecraft/class_2350.method_10153 ()Lnet/minecraft/class_2350;
      // 35e: astore 24
      // 360: checkcast net/minecraft/class_2338
      // 363: aload 24
      // 365: checkcast net/minecraft/class_2350
      // 368: invokestatic org/rusherhack/client/api/system/IRotationManager.isLookingAt (Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;)Z
      // 36b: aload 4
      // 36d: ifnull 38b
      // 370: goto 37a
      // 373: checkcast net/minecraft/class_151
      // 376: invokestatic org/rusherhack/client/impl/Module_76BBAF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 379: athrow
      // 37a: ifne 388
      // 37d: goto 387
      // 380: checkcast net/minecraft/class_151
      // 383: invokestatic org/rusherhack/client/impl/Module_76BBAF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 386: athrow
      // 387: return
      // 388: invokestatic org/rusherhack/client/api/utils/InventoryUtils.getSelectedHotbarSlot ()I
      // 38b: istore 7
      // 38d: aload 1
      // 38e: checkcast org/rusherhack/client/impl/Module_76BBAF
      // 391: getfield org/rusherhack/client/impl/Module_76BBAF.Ū Lorg/rusherhack/core/setting/BooleanSetting;
      // 394: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 397: checkcast java/lang/Boolean
      // 39a: invokestatic java/lang/Boolean.booleanValue ()Z
      // 39d: aload 4
      // 39f: ifnull 433
      // 3a2: ifeq 3eb
      // 3a5: goto 3af
      // 3a8: checkcast net/minecraft/class_151
      // 3ab: invokestatic org/rusherhack/client/impl/Module_76BBAF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3ae: athrow
      // 3af: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 3b2: checkcast net/minecraft/class_310
      // 3b5: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 3b8: invokestatic net/minecraft/class_746.method_6047 ()Lnet/minecraft/class_1799;
      // 3bb: invokestatic net/minecraft/class_1799.method_7909 ()Lnet/minecraft/class_1792;
      // 3be: instanceof net/minecraft/class_1747
      // 3c1: aload 4
      // 3c3: ifnull 433
      // 3c6: goto 3d0
      // 3c9: checkcast net/minecraft/class_151
      // 3cc: invokestatic org/rusherhack/client/impl/Module_76BBAF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3cf: athrow
      // 3d0: ifne 3eb
      // 3d3: goto 3dd
      // 3d6: checkcast net/minecraft/class_151
      // 3d9: invokestatic org/rusherhack/client/impl/Module_76BBAF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3dc: athrow
      // 3dd: iload 0
      // 3de: invokestatic org/rusherhack/client/api/utils/InventoryUtils.setHotbarSlot (I)V
      // 3e1: goto 3eb
      // 3e4: checkcast net/minecraft/class_151
      // 3e7: invokestatic org/rusherhack/client/impl/Module_76BBAF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3ea: athrow
      // 3eb: aload 1
      // 3ec: checkcast org/rusherhack/client/impl/Module_76BBAF
      // 3ef: getfield org/rusherhack/client/impl/Module_76BBAF.BooleanSetting$6 Lnet/minecraft/class_3965;
      // 3f2: getstatic net/minecraft/class_1268.field_5808 Lnet/minecraft/class_1268;
      // 3f5: bipush 3
      // 3f6: bipush 1
      // 3f7: ishr
      // 3f8: dup
      // 3f9: dup
      // 3fa: pop2
      // 3fb: istore 25
      // 3fd: astore 26
      // 3ff: checkcast net/minecraft/class_3965
      // 402: aload 26
      // 404: checkcast net/minecraft/class_1268
      // 407: iload 25
      // 409: invokestatic org/rusherhack/client/GlobalsImpl7.Rusherhack$53 (Lnet/minecraft/class_3965;Lnet/minecraft/class_1268;Z)Z
      // 40c: iload 7
      // 40e: invokestatic org/rusherhack/client/api/utils/InventoryUtils.setHotbarSlot (I)V
      // 411: aconst_null
      // 412: aload 1
      // 413: dup_x1
      // 414: dup_x2
      // 415: aconst_null
      // 416: astore 27
      // 418: checkcast org/rusherhack/client/impl/Module_76BBAF
      // 41b: aload 27
      // 41d: putfield org/rusherhack/client/impl/Module_76BBAF.BooleanSetting$6 Lnet/minecraft/class_3965;
      // 420: astore 28
      // 422: checkcast org/rusherhack/client/impl/Module_76BBAF
      // 425: aload 28
      // 427: putfield org/rusherhack/client/impl/Module_76BBAF.ӊ Lnet/minecraft/class_2338;
      // 42a: checkcast org/rusherhack/client/impl/Module_76BBAF
      // 42d: getfield org/rusherhack/client/impl/Module_76BBAF.Rusherhack$43 Lorg/rusherhack/core/utils/Timer;
      // 430: invokestatic org/rusherhack/core/utils/Timer.reset ()V
      // 433: pop
      // 434: return
   }

   @Subscribe
   private void BooleanSetting$6(EventBaritoneControl var1) {
      Module_76BBAF var2 = this;
      if (System.currentTimeMillis() - var2.ListHudElement$ListItem$2 <= j) {
         int var10003 = 5 >> 2;
         EventCancellable.setCancelled((5 >> 2 != 0));
      }
   }

   static {
      long var16 = a ^ 92592747359405L;
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var16 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var16 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = 3119305527699338679L;
      int var4 = (int)var0.doFinal(new byte[]{(byte)(var2 >>> 56), (byte)(var2 >>> 48), (byte)(var2 >>> 40), (byte)(var2 >>> 32), (byte)(var2 >>> 24), (byte)(var2 >>> 16), (byte)(var2 >>> 8), (byte)var2});
      long var18 = (((Object[])var4)[0] & 255L) << 56 | (((Object[])var4)[1] & 255L) << 48 | (((Object[])var4)[2] & 255L) << 40 | (((Object[])var4)[3] & 255L) << 32 | (((Object[])var4)[4] & 255L) << 24 | (((Object[])var4)[5] & 255L) << 16 | (((Object[])var4)[6] & 255L) << 8 | ((Object[])var4)[7] & 255L;
      int var10001 = -1;
      j = var18;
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
