package org.rusherhack.client.impl;

import java.awt.Color;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import net.minecraft.class_151;
import net.minecraft.class_243;
import net.minecraft.class_2535;
import net.minecraft.class_2561;
import net.minecraft.class_315;
import net.minecraft.class_4184;
import net.minecraft.class_634;
import net.minecraft.class_638;
import net.minecraft.class_7172;
import net.minecraft.class_746;
import net.minecraft.class_757;
import org.rusherhack.client.B;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.render.EventRender2D;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.command.ModuleCommand;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.IRenderer3D;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.system.waypoint.Waypoint;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.client.api.utils.objects.Dimension;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.core.utils.StringUtils;

public final class Module_B2AB97 extends ToggleableModule {
   private final BooleanSetting ƒ;
   private final BooleanSetting ӛ;
   private final BooleanSetting յ;
   private final BooleanSetting Җ;
   private final ColorSetting Ы;
   private final NumberSetting<Float> ή;
   private final NumberSetting<Float> PopupWindow$2;
   private final BooleanSetting ϩ;
   private final EnumSetting<C_0567> Ӵ = new EnumSetting<>(StringUtils.$(")>\u00004"), C_0567.COORDS);
   private final BooleanSetting Module_DC0F83;
   private final BooleanSetting m;
   private static final Map e = new HashMap(13);

   private HashMap<Waypoint, class_243> Ќ() {
      HashMap var8 = new HashMap();
      String var9 = C_023F.getServerIP();
      org.rusherhack.client.RusherhackImpl49.Ǿ();
      List var10 = Է.getWaypointsForServer(var9);
      String[] var10003 = Ɛ.C_02B0();
      Dimension var7 = Dimension.getLoaded();
      String[] var3 = var10003;
      Iterator var11 = List.iterator();

      label109:
      while (true) {
         Iterator var10005 = Iterator.hasNext();

         Waypoint var6;
         Object var10007;
         do {
            if (var10005 == false) {
               return var8;
            }

            var10005 = var11;
            var6 = (Waypoint)Iterator.next();
            var10007 = Waypoint.isEnabled();
            if (var3 != null) {
               if (var10007 == 0) {
                  continue label109;
               }

               var10007 = var7;
               Dimension.isEnd();
            }

            if (var3 == null) {
               break;
            }

            if (var10007 != 0) {
               Waypoint.getDimension();
               if (!Dimension.isEnd()) {
                  continue label109;
               }
            }

            var10007 = var7;
            Dimension.isEnd();
         } while (var3 == null);

         label93: {
            if (var3 != null) {
               if (var10007 != 0) {
                  break label93;
               }

               var10007 = var6;
               if (var3 == null) {
                  break label93;
               }

               Waypoint.getDimension();
               Dimension.isEnd();
            }

            if (var10007 != 0) {
               continue;
            }
         }

         class_243 var4;
         label115: {
            Object var10010;
            var4 = Waypoint.getPos();
            Waypoint.getDimension();
            var10010 = Dimension.isOverworld();
            label83:
            if (var3 != null) {
               if (var10010 != 0) {
                  var10010 = var7;
                  boolean var10011 = Dimension.isNether();
                  if (var3 == null) {
                     break label83;
                  }

                  if (var10011) {
                     var4 = new class_243(var4.field_1352 / 8.0, var4.field_1351, var4.field_1350 / 8.0);
                     break label115;
                  }
               }

               var10010 = var6;
               Waypoint.getDimension();
               Dimension.isNether();
            }

            if (var3 != null) {
               if (var10010 == 0) {
                  break label115;
               }

               var10010 = var7;
               Dimension.isOverworld();
            }

            if (var10010 != 0) {
               var4 = new class_243(var4.field_1352 * 8.0, var4.field_1351, var4.field_1350 * 8.0);
            }
         }

         HashMap.put(var6, var4);
      }
   }

   @Subscribe
   private void b(EventRender3D var1) {
      String[] var4 = Ɛ.C_02B0();
      Module_B2AB97 var5 = this;
      HashMap var24 = Ќ();
      if (!HashMap.isEmpty()) {
         IRenderer3D var6 = EventRender3D.getRenderer();
         class_315.method_42503();
         Integer var10005 = (Integer)class_7172.method_41753();
         int var7 = Integer.intValue();
         IRenderer3D.begin(EventRender3D.getMatrixStack());
         HashMap.entrySet();
         Iterator var28 = Set.iterator();

         while (true) {
            if (Iterator.hasNext()) {
               Entry var25 = (Entry)Iterator.next();
               Waypoint var10013 = (Waypoint)Entry.getKey();
               class_243 var26 = (class_243)Entry.getValue();
               if (var4 == null) {
                  break;
               }

               Boolean var10015 = (Boolean)Setting.getValue();
               if (Boolean.booleanValue()) {
                  double var10017 = var26.field_1352 - 0.3;
                  double var10019 = var26.field_1350 - 0.3;
                  double var10023 = (double)(5 >> 3);
                  boolean var10025 = true;
                  int var10026 = 2 ^ 3;
                  IRenderer3D.drawBox(var10019, 0.6, 2.0, 0.6, var10023, (double)(2 ^ 3), (boolean)var5.Ы, (boolean)ColorSetting.getValue(), Color.getRGB());
               }

               class_757.method_19418();
               class_243 var8 = class_4184.method_71156();
               double var9 = class_243.method_1022(var26);
               double var11 = (var7 - var7 / 8.0F) * 16.0F;
               double var37;
               BooleanSetting var32 = (var37 = var9 - var11) == 0.0 ? 0 : (var37 < 0.0 ? -1 : 1);
               if (var4 != null) {
                  if (var32 > 0) {
                     class_243.method_1020(var8);
                     class_243 var29 = class_243.method_1029();
                     var26 = class_243.method_1031(var29.field_1352 * var11, var29.field_1351 * var11, var29.field_1350 * var11);
                  }

                  var32 = var5.ϩ;
                  Boolean var10020 = (Boolean)Setting.getValue();
                  Boolean.booleanValue();
               }

               label64: {
                  if (var4 != null) {
                     if (var32 != false) {
                        Module_6E2431.Module_ADEFEA();
                        ColorSetting var10022 = var5.Ы;
                        Color var35 = ColorSetting.getValue();
                        int var21 = Color.getRGB();
                        Color var22 = var35;
                        IRenderer3D.drawLine((class_243)var10022, (class_243)var22, var21);
                     }

                     if (var4 == null) {
                        break label64;
                     }

                     var32 = var5.Module_DC0F83;
                     Boolean var33 = (Boolean)Setting.getValue();
                     Boolean.booleanValue();
                  }

                  if (var32 == false) {
                     continue;
                  }
               }

               var9 = var26.field_1352;
               var11 = WorldUtils.getMinY();
               double var13 = var26.field_1350;
               double var15 = class_638.method_31605();
               Color var10021 = ColorSetting.getValue();
               boolean var10024 = true;
               int var23 = 75;
               Color var27 = ColorUtils.transparency(var10021, var23);
               double var34 = var9 - 0.1;
               double var36 = var13 - 0.1;
               boolean var10029 = true;
               IRenderer3D.drawBox(var11, var36, 0.2, var15, 0.2, (double)(3 >> 1), true ^ true, (boolean)var27, Color.getRGB());
               if (var4 != null) {
                  continue;
               }
            }

            IRenderer3D.end();
            break;
         }
      }
   }

   @Subscribe
   private void RusherhackImpl53(EventRender2D param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 000: invokestatic org/rusherhack/client/impl/Ɛ.C_02B0 ()[Ljava/lang/String;
      // 003: astore 4
      // 005: aload 0
      // 006: astore 5
      // 008: aload 5
      // 00a: aload 4
      // 00c: ifnull 035
      // 00f: checkcast org/rusherhack/client/impl/Module_B2AB97
      // 012: getfield org/rusherhack/client/impl/Module_B2AB97.ƒ Lorg/rusherhack/core/setting/BooleanSetting;
      // 015: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 018: checkcast java/lang/Boolean
      // 01b: invokestatic java/lang/Boolean.booleanValue ()Z
      // 01e: ifne 033
      // 021: goto 02b
      // 024: checkcast net/minecraft/class_151
      // 027: invokestatic org/rusherhack/client/impl/Module_B2AB97.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 02a: athrow
      // 02b: return
      // 02c: checkcast net/minecraft/class_151
      // 02f: invokestatic org/rusherhack/client/impl/Module_B2AB97.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 032: athrow
      // 033: aload 5
      // 035: invokestatic org/rusherhack/client/impl/Module_B2AB97.Ќ ()Ljava/util/HashMap;
      // 038: dup
      // 039: astore 0
      // 03a: invokestatic java/util/HashMap.isEmpty ()Z
      // 03d: ifeq 048
      // 040: return
      // 041: checkcast net/minecraft/class_151
      // 044: invokestatic org/rusherhack/client/impl/Module_B2AB97.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 047: athrow
      // 048: aload 1
      // 049: invokestatic org/rusherhack/client/api/events/render/EventRender2D.getMatrixStack ()Lorg/joml/Matrix3x2fStack;
      // 04c: astore 13
      // 04e: invokestatic org/rusherhack/client/api/RusherHackAPI.getRenderer3D ()Lorg/rusherhack/client/api/render/IRenderer3D;
      // 051: astore 7
      // 053: invokestatic org/rusherhack/client/api/RusherHackAPI.getRenderer2D ()Lorg/rusherhack/client/api/render/IRenderer2D;
      // 056: astore 8
      // 058: aload 5
      // 05a: checkcast org/rusherhack/client/impl/Module_B2AB97
      // 05d: getfield org/rusherhack/client/impl/Module_B2AB97.Җ Lorg/rusherhack/core/setting/BooleanSetting;
      // 060: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 063: checkcast java/lang/Boolean
      // 066: invokestatic java/lang/Boolean.booleanValue ()Z
      // 069: ifeq 07c
      // 06c: invokestatic org/rusherhack/client/api/RusherHackAPI.fonts ()Lorg/rusherhack/client/api/system/Fonts;
      // 06f: invokestatic org/rusherhack/client/api/system/Fonts.getCustomFontRenderer ()Lorg/rusherhack/client/api/render/font/IFontRenderer;
      // 072: goto 082
      // 075: checkcast net/minecraft/class_151
      // 078: invokestatic org/rusherhack/client/impl/Module_B2AB97.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 07b: athrow
      // 07c: invokestatic org/rusherhack/client/api/RusherHackAPI.fonts ()Lorg/rusherhack/client/api/system/Fonts;
      // 07f: invokestatic org/rusherhack/client/api/system/Fonts.getVanillaFontRenderer ()Lorg/rusherhack/client/api/render/font/IFontRenderer;
      // 082: astore 9
      // 084: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 087: checkcast net/minecraft/class_310
      // 08a: getfield net/minecraft/class_310.field_1690 Lnet/minecraft/class_315;
      // 08d: invokestatic net/minecraft/class_315.method_42503 ()Lnet/minecraft/class_7172;
      // 090: invokestatic net/minecraft/class_7172.method_41753 ()Ljava/lang/Object;
      // 093: checkcast java/lang/Integer
      // 096: invokestatic java/lang/Integer.intValue ()I
      // 099: istore 10
      // 09b: aload 0
      // 09c: aload 8
      // 09e: aload 1
      // 09f: invokestatic org/rusherhack/client/api/events/render/EventRender2D.getGraphics ()Lnet/minecraft/class_332;
      // 0a2: aload 9
      // 0a4: astore 23
      // 0a6: checkcast net/minecraft/class_332
      // 0a9: aload 23
      // 0ab: checkcast org/rusherhack/client/api/render/font/IFontRenderer
      // 0ae: invokestatic org/rusherhack/client/api/render/IRenderer2D.begin (Lnet/minecraft/class_332;Lorg/rusherhack/client/api/render/font/IFontRenderer;)V
      // 0b1: invokestatic java/util/HashMap.entrySet ()Ljava/util/Set;
      // 0b4: invokestatic java/util/Set.iterator ()Ljava/util/Iterator;
      // 0b7: dup
      // 0b8: astore 1
      // 0b9: invokestatic java/util/Iterator.hasNext ()Z
      // 0bc: ifeq 3ce
      // 0bf: aload 1
      // 0c0: invokestatic java/util/Iterator.next ()Ljava/lang/Object;
      // 0c3: checkcast java/util/Map$Entry
      // 0c6: dup
      // 0c7: astore 0
      // 0c8: invokestatic java/util/Map$Entry.getKey ()Ljava/lang/Object;
      // 0cb: checkcast org/rusherhack/client/api/system/waypoint/Waypoint
      // 0ce: astore 11
      // 0d0: aload 0
      // 0d1: invokestatic java/util/Map$Entry.getValue ()Ljava/lang/Object;
      // 0d4: checkcast net/minecraft/class_243
      // 0d7: dup
      // 0d8: astore 0
      // 0d9: astore 12
      // 0db: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0de: checkcast net/minecraft/class_310
      // 0e1: getfield net/minecraft/class_310.field_1773 Lnet/minecraft/class_757;
      // 0e4: invokestatic net/minecraft/class_757.method_19418 ()Lnet/minecraft/class_4184;
      // 0e7: invokestatic net/minecraft/class_4184.method_71156 ()Lnet/minecraft/class_243;
      // 0ea: dup
      // 0eb: astore 6
      // 0ed: aload 0
      // 0ee: checkcast net/minecraft/class_243
      // 0f1: invokestatic net/minecraft/class_243.method_1022 (Lnet/minecraft/class_243;)D
      // 0f4: dstore 14
      // 0f6: iload 10
      // 0f8: i2f
      // 0f9: iload 10
      // 0fb: i2f
      // 0fc: ldc_w 8.0
      // 0ff: fdiv
      // 100: fsub
      // 101: ldc_w 16.0
      // 104: fmul
      // 105: f2d
      // 106: dstore 16
      // 108: aload 4
      // 10a: ifnull 3d3
      // 10d: dload 14
      // 10f: dload 16
      // 111: dcmpl
      // 112: ifle 155
      // 115: goto 11f
      // 118: checkcast net/minecraft/class_151
      // 11b: invokestatic org/rusherhack/client/impl/Module_B2AB97.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 11e: athrow
      // 11f: aload 0
      // 120: aload 6
      // 122: checkcast net/minecraft/class_243
      // 125: invokestatic net/minecraft/class_243.method_1020 (Lnet/minecraft/class_243;)Lnet/minecraft/class_243;
      // 128: invokestatic net/minecraft/class_243.method_1029 ()Lnet/minecraft/class_243;
      // 12b: astore 18
      // 12d: aload 6
      // 12f: aload 18
      // 131: checkcast net/minecraft/class_243
      // 134: getfield net/minecraft/class_243.field_1352 D
      // 137: dload 16
      // 139: dmul
      // 13a: aload 18
      // 13c: checkcast net/minecraft/class_243
      // 13f: getfield net/minecraft/class_243.field_1351 D
      // 142: dload 16
      // 144: dmul
      // 145: aload 18
      // 147: checkcast net/minecraft/class_243
      // 14a: getfield net/minecraft/class_243.field_1350 D
      // 14d: dload 16
      // 14f: dmul
      // 150: invokestatic net/minecraft/class_243.method_1031 (DDD)Lnet/minecraft/class_243;
      // 153: astore 12
      // 155: aload 7
      // 157: aload 12
      // 159: checkcast net/minecraft/class_243
      // 15c: invokestatic org/rusherhack/client/api/render/IRenderer3D.projectToScreen (Lnet/minecraft/class_243;)Lnet/minecraft/class_241;
      // 15f: dup
      // 160: astore 18
      // 162: aload 4
      // 164: ifnull 195
      // 167: ifnonnull 17f
      // 16a: goto 174
      // 16d: checkcast net/minecraft/class_151
      // 170: invokestatic org/rusherhack/client/impl/Module_B2AB97.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 173: athrow
      // 174: aload 1
      // 175: goto 0b9
      // 178: checkcast net/minecraft/class_151
      // 17b: invokestatic org/rusherhack/client/impl/Module_B2AB97.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 17e: athrow
      // 17f: aload 6
      // 181: aload 0
      // 182: checkcast net/minecraft/class_243
      // 185: invokestatic net/minecraft/class_243.method_1022 (Lnet/minecraft/class_243;)D
      // 188: dstore 14
      // 18a: aload 5
      // 18c: checkcast org/rusherhack/client/impl/Module_B2AB97
      // 18f: getfield org/rusherhack/client/impl/Module_B2AB97.PopupWindow$2 Lorg/rusherhack/core/setting/NumberSetting;
      // 192: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 195: checkcast java/lang/Float
      // 198: invokestatic java/lang/Float.floatValue ()F
      // 19b: f2d
      // 19c: ldc2_w 1.5
      // 19f: ddiv
      // 1a0: aload 5
      // 1a2: checkcast org/rusherhack/client/impl/Module_B2AB97
      // 1a5: getfield org/rusherhack/client/impl/Module_B2AB97.PopupWindow$2 Lorg/rusherhack/core/setting/NumberSetting;
      // 1a8: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1ab: checkcast java/lang/Float
      // 1ae: invokestatic java/lang/Float.floatValue ()F
      // 1b1: f2d
      // 1b2: ldc2_w 1.5
      // 1b5: ddiv
      // 1b6: ldc2_w 8.0
      // 1b9: dload 14
      // 1bb: ddiv
      // 1bc: dmul
      // 1bd: invokestatic java/lang/Math.max (DD)D
      // 1c0: dstore 14
      // 1c2: aload 13
      // 1c4: invokestatic org/joml/Matrix3x2fStack.pushMatrix ()Lorg/joml/Matrix3x2fStack;
      // 1c7: aload 13
      // 1c9: aload 18
      // 1cb: dup
      // 1cc: checkcast net/minecraft/class_241
      // 1cf: getfield net/minecraft/class_241.field_1343 F
      // 1d2: swap
      // 1d3: checkcast net/minecraft/class_241
      // 1d6: getfield net/minecraft/class_241.field_1342 F
      // 1d9: invokestatic org/joml/Matrix3x2fStack.translate (FF)Lorg/joml/Matrix3x2f;
      // 1dc: aload 13
      // 1de: dload 14
      // 1e0: d2f
      // 1e1: dload 14
      // 1e3: d2f
      // 1e4: invokestatic org/joml/Matrix3x2fStack.scale (FF)Lorg/joml/Matrix3x2f;
      // 1e7: new java/util/ArrayList
      // 1ea: dup
      // 1eb: invokespecial java/util/ArrayList.<init> ()V
      // 1ee: astore 12
      // 1f0: pop
      // 1f1: pop2
      // 1f2: aload 5
      // 1f4: checkcast org/rusherhack/client/impl/Module_B2AB97
      // 1f7: getfield org/rusherhack/client/impl/Module_B2AB97.m Lorg/rusherhack/core/setting/BooleanSetting;
      // 1fa: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1fd: checkcast java/lang/Boolean
      // 200: invokestatic java/lang/Boolean.booleanValue ()Z
      // 203: ifeq 213
      // 206: ldc_w ""
      // 209: goto 21d
      // 20c: checkcast net/minecraft/class_151
      // 20f: invokestatic org/rusherhack/client/impl/Module_B2AB97.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 212: athrow
      // 213: aload 11
      // 215: invokestatic org/rusherhack/client/api/system/waypoint/Waypoint.getName ()Ljava/lang/String;
      // 218: invokedynamic makeConcatWithConstants (Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001 " ]
      // 21d: astore 6
      // 21f: aload 5
      // 221: checkcast org/rusherhack/client/impl/Module_B2AB97
      // 224: getfield org/rusherhack/client/impl/Module_B2AB97.Ӵ Lorg/rusherhack/core/setting/EnumSetting;
      // 227: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 22a: checkcast org/rusherhack/client/impl/C_0567
      // 22d: invokestatic org/rusherhack/client/impl/C_0567.ordinal ()I
      // 230: lookupswitch 234 2 0 28 1 152
      // 24c: aload 6
      // 24e: goto 258
      // 251: checkcast net/minecraft/class_151
      // 254: invokestatic org/rusherhack/client/impl/Module_B2AB97.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 257: athrow
      // 258: bipush 0
      // 259: ifne 2c5
      // 25c: ldc_w "A\"LtJ`\u0002}DtJ`\u0002}DtJ`\u0002x"
      // 25f: checkcast java/lang/String
      // 262: invokestatic org/rusherhack/core/utils/StringUtils.$ (Ljava/lang/String;)Ljava/lang/String;
      // 265: bipush 4
      // 266: bipush 1
      // 267: dup
      // 268: pop2
      // 269: anewarray 438
      // 26c: bipush 1
      // 26d: dup
      // 26e: pop2
      // 26f: dup
      // 270: bipush 3
      // 271: bipush 2
      // 272: ishr
      // 273: bipush 1
      // 274: dup
      // 275: pop2
      // 276: getstatic net/minecraft/class_124.field_1080 Lnet/minecraft/class_124;
      // 279: aastore
      // 27a: dup
      // 27b: bipush 3
      // 27c: bipush 1
      // 27d: ishr
      // 27e: dup
      // 27f: dup
      // 280: pop2
      // 281: aload 0
      // 282: checkcast net/minecraft/class_243
      // 285: getfield net/minecraft/class_243.field_1352 D
      // 288: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 28b: aastore
      // 28c: dup
      // 28d: bipush 2
      // 28e: bipush 1
      // 28f: dup
      // 290: pop2
      // 291: aload 0
      // 292: checkcast net/minecraft/class_243
      // 295: getfield net/minecraft/class_243.field_1351 D
      // 298: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 29b: aastore
      // 29c: dup
      // 29d: bipush 3
      // 29e: bipush 1
      // 29f: dup
      // 2a0: pop2
      // 2a1: aload 0
      // 2a2: checkcast net/minecraft/class_243
      // 2a5: getfield net/minecraft/class_243.field_1350 D
      // 2a8: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 2ab: aastore
      // 2ac: astore 24
      // 2ae: checkcast java/lang/String
      // 2b1: aload 24
      // 2b3: checkcast [Ljava/lang/Object;
      // 2b6: invokestatic java/lang/String.format (Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
      // 2b9: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 2be: astore 6
      // 2c0: aload 5
      // 2c2: goto 31c
      // 2c5: goto 258
      // 2c8: aload 6
      // 2ca: ldc_w "8\u00115G3S{Bp\u0007i\u0007o\u00114"
      // 2cd: checkcast java/lang/String
      // 2d0: invokestatic org/rusherhack/core/animation/Animation.$ (Ljava/lang/String;)Ljava/lang/String;
      // 2d3: bipush 2
      // 2d4: bipush 1
      // 2d5: dup
      // 2d6: pop2
      // 2d7: anewarray 438
      // 2da: bipush 1
      // 2db: dup
      // 2dc: pop2
      // 2dd: dup
      // 2de: bipush 5
      // 2df: bipush 3
      // 2e0: ishr
      // 2e1: bipush 1
      // 2e2: dup
      // 2e3: pop2
      // 2e4: getstatic net/minecraft/class_124.field_1080 Lnet/minecraft/class_124;
      // 2e7: aastore
      // 2e8: dup
      // 2e9: bipush 5
      // 2ea: bipush 2
      // 2eb: ishr
      // 2ec: dup
      // 2ed: dup
      // 2ee: pop2
      // 2ef: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2f2: checkcast net/minecraft/class_310
      // 2f5: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 2f8: invokestatic net/minecraft/class_746.method_73189 ()Lnet/minecraft/class_243;
      // 2fb: aload 0
      // 2fc: checkcast net/minecraft/class_243
      // 2ff: invokestatic net/minecraft/class_243.method_1022 (Lnet/minecraft/class_243;)D
      // 302: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 305: aastore
      // 306: astore 25
      // 308: checkcast java/lang/String
      // 30b: aload 25
      // 30d: checkcast [Ljava/lang/Object;
      // 310: invokestatic java/lang/String.format (Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
      // 313: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 318: astore 6
      // 31a: aload 5
      // 31c: checkcast org/rusherhack/client/impl/Module_B2AB97
      // 31f: getfield org/rusherhack/client/impl/Module_B2AB97.m Lorg/rusherhack/core/setting/BooleanSetting;
      // 322: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 325: checkcast java/lang/Boolean
      // 328: invokestatic java/lang/Boolean.booleanValue ()Z
      // 32b: aload 4
      // 32d: ifnull 35c
      // 330: ifeq 352
      // 333: goto 33d
      // 336: checkcast net/minecraft/class_151
      // 339: invokestatic org/rusherhack/client/impl/Module_B2AB97.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 33c: athrow
      // 33d: aload 12
      // 33f: aload 11
      // 341: invokestatic org/rusherhack/client/api/system/waypoint/Waypoint.getName ()Ljava/lang/String;
      // 344: invokestatic java/util/List.add (Ljava/lang/Object;)Z
      // 347: pop
      // 348: goto 352
      // 34b: checkcast net/minecraft/class_151
      // 34e: invokestatic org/rusherhack/client/impl/Module_B2AB97.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 351: athrow
      // 352: aload 12
      // 354: aload 6
      // 356: invokestatic java/util/List.add (Ljava/lang/Object;)Z
      // 359: dconst_0
      // 35a: dstore 14
      // 35c: aload 12
      // 35e: invokestatic java/util/List.iterator ()Ljava/util/Iterator;
      // 361: astore 0
      // 362: pop
      // 363: aload 0
      // 364: invokestatic java/util/Iterator.hasNext ()Z
      // 367: ifeq 3c4
      // 36a: aload 0
      // 36b: invokestatic java/util/Iterator.next ()Ljava/lang/Object;
      // 36e: checkcast java/lang/String
      // 371: astore 11
      // 373: aload 0
      // 374: aload 11
      // 376: aload 9
      // 378: dup_x1
      // 379: aload 11
      // 37b: checkcast java/lang/String
      // 37e: invokestatic org/rusherhack/client/api/render/font/IFontRenderer.getStringWidth (Ljava/lang/String;)D
      // 381: ldc2_w 2.0
      // 384: ddiv
      // 385: dneg
      // 386: dload 14
      // 388: getstatic java/awt/Color.WHITE Ljava/awt/Color;
      // 38b: invokestatic java/awt/Color.getRGB ()I
      // 38e: bipush 4
      // 38f: bipush 5
      // 390: ixor
      // 391: dup
      // 392: dup
      // 393: pop2
      // 394: istore 26
      // 396: dstore 27
      // 398: dstore 29
      // 39a: astore 31
      // 39c: checkcast java/lang/String
      // 39f: aload 31
      // 3a1: dload 29
      // 3a3: dload 27
      // 3a5: iload 26
      // 3a7: invokestatic org/rusherhack/client/api/render/font/IFontRenderer.drawString (Ljava/lang/String;DDIZ)D
      // 3aa: dload 14
      // 3ac: aload 9
      // 3ae: invokestatic org/rusherhack/client/api/render/font/IFontRenderer.getFontHeight ()D
      // 3b1: dadd
      // 3b2: dstore 14
      // 3b4: pop2
      // 3b5: aload 4
      // 3b7: ifnull 3cb
      // 3ba: goto 364
      // 3bd: checkcast net/minecraft/class_151
      // 3c0: invokestatic org/rusherhack/client/impl/Module_B2AB97.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3c3: athrow
      // 3c4: aload 13
      // 3c6: invokestatic org/joml/Matrix3x2fStack.popMatrix ()Lorg/joml/Matrix3x2fStack;
      // 3c9: pop
      // 3ca: aload 1
      // 3cb: goto 0b9
      // 3ce: aload 8
      // 3d0: invokestatic org/rusherhack/client/api/render/IRenderer2D.end ()V
      // 3d3: return
   }

   @Subscribe
   private void RusherhackImpl13(EventUpdate var1) {
      label64: {
         String[] var4 = Ɛ.C_02B0();
         Boolean var10001 = (Boolean)Setting.getValue();
         if (Boolean.booleanValue()) {
            String var7 = C_023F.getServerIP();
            org.rusherhack.client.RusherhackImpl49.Ǿ();
            List var8 = Է.getWaypointsForServer(var7);
            Dimension var5 = Dimension.getLoaded();
            Iterator var9 = List.iterator();

            label57:
            while (true) {
               Iterator var10007 = Iterator.hasNext();

               do {
                  if (var10007 == false) {
                     return;
                  }

                  var10007 = var9;
                  Waypoint var6 = (Waypoint)Iterator.next();
                  if (var4 != null && !Waypoint.isEnabled()) {
                     continue label57;
                  }

                  if (Waypoint.getDimension() != var5) {
                     continue label57;
                  }

                  new class_243();
                  Object var10012 = Waypoint.getPos().field_1352;
                  this(class_746.method_23318(), (double)var6, Waypoint.getPos().field_1350);
                  B.Render$20((class_243)var10012);
                  if (!((Float)Setting.getValue() <= Float.floatValue())) {
                     continue label57;
                  }

                  if (var4 == null) {
                     break label64;
                  }

                  Boolean var10015 = (Boolean)Setting.getValue();
               } while (var4 == null);

               if (Boolean.booleanValue()) {
                  int var10017 = 3 ^ 3;
                  boolean var10019 = true;
                  ToggleableModule.setToggled((var10017 != 0));
               }

               class_634.method_48296();
               class_2535.method_10747(
                  class_2561.method_43470(
                     Animation.$(
                        "9o\u0017n\nx\u0010u\u0003~\t@BY\u000bn\u0001r\fs\u0007~\u0016x\u0006=\u0004o\rpBJ\u0003d\u0012r\u000bs\u0016nBO\u0003s\u0005x"
                     )
                  )
               );
               break label64;
            }
         }

         return;
      }

      int var10 = 3 & 4;
      boolean var11 = true;
      Setting.setValue(Boolean.valueOf((var10 != 0)));
   }

   public Module_B2AB97() {
      super(
         StringUtils.$("\u0006\u0005(\u0014>\r?\u0010\""),
         Animation.$("1|\u0014xBm\rt\fi\u0011=\u000bsBi\nxBj\ro\u000eyB|\fyBk\u000bx\u0015=\u0016u\u0007p"),
         ModuleCategory.WORLD
      );
      String var10013 = Animation.$("S\u0003p\u0007i\u0003z");
      int var10016 = 2 ^ 3;
      this.ƒ = new BooleanSetting(var10013, true ^ true);
      String var10012 = StringUtils.$("'$\u0017%\u000b<\">\n%");
      int var10015 = 5 >> 2;
      this.Җ = new BooleanSetting(var10012, Boolean.valueOf((5 >> 2 != 0)));
      String var10011 = Animation.$("4x\u0010i\u000b~\u0003q");
      int var10014 = 3 & 5;
      this.m = new BooleanSetting(var10011, true & true);
      this.PopupWindow$2 = new NumberSetting<>(StringUtils.$("\u0002\u00070\b4"), 1.0F, 0.1F, 5.0F);
      String var10009 = Animation.$(" x\u0003p");
      int var27 = 3 & 5;
      this.Module_DC0F83 = new BooleanSetting(var10009, true & true);
      String var10008 = StringUtils.$("\u0013\u000b)");
      int var24 = 2 & 5;
      boolean var26 = true;
      this.յ = new BooleanSetting(var10008, Boolean.valueOf((var24 != 0)));
      String var10007 = Animation.$("6o\u0003~\u0007o");
      int var16 = 5 >> 3;
      boolean var10010 = true;
      this.ϩ = new BooleanSetting(var10007, Boolean.valueOf((var16 != 0)));
      String var10006 = StringUtils.$("%$\u0010> 8\u00172\u000b?\n4\u0007%");
      int var14 = 5 >> 3;
      boolean var25 = true;
      this.ӛ = new BooleanSetting(var10006, Boolean.valueOf((var14 != 0)));
      this.ή = new NumberSetting<>(Animation.$("O\u0003s\u0005x"), 20.0F, 0.0F, 100.0F);
      ColorSetting var10002 = new ColorSetting(StringUtils.$("\u0012\u000b=\u000b#"), Color.CYAN);
      int var10005 = 4 ^ 5;
      var10002.Ы = ColorSetting.setThemeSync(true ^ true);
      int var10004 = 1;
      Setting[] var1 = new Setting[3];
      var10004 = true;
      var10004 = 5 >> 3;
      boolean var8 = true;
      var1[var10004] = this.Җ;
      int var9 = 4 ^ 5;
      var1[4 ^ 5] = this.m;
      boolean var10 = true;
      var1[2] = this.PopupWindow$2;
      Setting.addSubSettings(var1);
      var10005 = 3 & 5;
      Setting[] var10003 = new Setting[3 & 5];
      int var6 = 1;
      var6 = 3 ^ 3;
      boolean var15 = true;
      var10003[var6] = this.ή;
      Setting.addSubSettings(var10003);
      boolean var11 = true;
      Setting[] var4 = new Setting[7];
      boolean var12 = true;
      int var13 = 3 & 4;
      boolean var17 = true;
      var4[var13] = this.Ӵ;
      int var18 = 2 ^ 3;
      var4[2 ^ 3] = this.ƒ;
      boolean var19 = true;
      var4[2] = this.Module_DC0F83;
      boolean var20 = true;
      var4[3] = this.յ;
      boolean var21 = true;
      var4[4] = this.ϩ;
      boolean var22 = true;
      var4[5] = this.ӛ;
      boolean var23 = true;
      var4[6] = this.Ы;
      Module.registerSettings(var4);
   }

   public ModuleCommand Module_C8F3C2() {
      return new ModuleCommand$4(this, this);
   }

   @Override
   public AbstractCommand createCommand() {
      return Module_C8F3C2();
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
