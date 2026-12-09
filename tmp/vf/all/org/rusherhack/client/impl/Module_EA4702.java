package org.rusherhack.client.impl;

import java.awt.Color;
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
import net.minecraft.class_1676;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.feature.command.arg.BlockReference;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.utils.objects.Scrollbar;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.local.LocalAccess;

public final class Module_EA4702 extends ToggleableModule {
   private final BooleanSetting մ;
   private final BooleanSetting Ѩ;
   private final BooleanSetting ƶ;
   private final BooleanSetting Ȋ;
   private final BooleanSetting ʙ;
   private final BooleanSetting ԁ;
   private final BooleanSetting Ė;
   private final BooleanSetting Ӓ;
   private final NumberSetting<Integer> ņ;
   private final ColorSetting Ն;
   private final Setting_68FECE ɽ;
   private final BooleanSetting ұ;
   private final BooleanSetting Ü;
   private static final long a = C_D10D50.a(-2954994313120541430L, -2624669115088450985L, MethodHandles.lookup().lookupClass()).a(280237710537552L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map i;
   private static final Object[] j = new Object[95];
   private static final String[] k = new String[95];

   public Module_EA4702() {
      long var1 = a ^ 67484625154141L;
      short var10014 = 23680;
      long var10015 = 373117841780223521L ^ var1;
      short var105 = 23098;
      long var10016 = 3792104318567491732L ^ var1;
      var10016 = -8244455342949649317L;
      super("Trajectories", "Draws a line to where projectiles will land.", ModuleCategory.RENDER);
      short var114 = 23261;
      long var10017 = 1859149995350665341L ^ var1;
      var10017 = -8244612552844262478L;
      String var115 = Scrollbar.$("Prediction");
      int var123 = 2 ^ 3;
      int var10019 = 2 ^ 3;
      long var10018 = -8248307899743494914L;
      this.մ = new BooleanSetting(var115, Boolean.valueOf((boolean)var123));
      short var106 = 19352;
      var10016 = 4990815616246331700L ^ var1;
      var10016 = -8243996101432113483L;
      String var107 = BlockReference.$("Others");
      int var118 = 2 ^ 3;
      int var126 = 2 ^ 3;
      var10017 = -8248307899743494914L;
      this.Ė = new BooleanSetting(var107, Boolean.valueOf((boolean)var118));
      Setting_68FECE var10012 = new Setting_68FECE();
      int var97 = 1;
      int var10013 = 5 >> 3;
      boolean var108 = true;
      var97 = 3 >> 2;
      int var119 = 5 >> 2;
      int var120 = 5 >> 3;
      boolean var127 = true;
      int var125 = 3 ^ 3;
      boolean var128 = true;
      var10012 = e<"S">(var10012, (boolean)var119, (boolean)var10013, (boolean)var97, (boolean)var120, (boolean)var125, -8245822063845186824L, var1);
      var10013 = 3 ^ 3;
      boolean var110 = true;
      this.ɽ = e<"S">(var10012, (boolean)var10013, -8244534855775494279L, var1);
      int var90 = 24062;
      long var100 = 7702362765553413974L ^ var1;
      long var101 = -8244612552844262478L;
      String var91 = Scrollbar.$("AirBorne");
      var97 = 4 ^ 5;
      int var121 = 4 ^ 5;
      var10015 = -8248307899743494914L;
      this.Ȋ = new BooleanSetting(var91, Boolean.valueOf((boolean)var97));
      short var81 = 4214;
      long var92 = 5020371605215470303L ^ var1;
      long var93 = -8243996101432113483L;
      String var82 = BlockReference.$("Arrows");
      var90 = 2 ^ 3;
      int var112 = 2 ^ 3;
      long var103 = -8248307899743494914L;
      this.ƶ = new BooleanSetting(var82, Boolean.valueOf((boolean)var90));
      int var10011 = 498;
      long var83 = 3389044902140801879L ^ var1;
      long var84 = -8244612552844262478L;
      int var85 = 3 >> 1;
      var97 = 3 >> 1;
      long var95 = -8248307899743494914L;
      this.ʙ = new BooleanSetting("Fireballs", Boolean.valueOf((boolean)var85));
      int var10010 = 29283;
      long var75 = 856680586507124935L ^ var1;
      long var76 = -8243996101432113483L;
      String var68 = BlockReference.$("Pearls");
      var10011 = 3 & 5;
      var90 = 3 & 5;
      long var86 = -8248307899743494914L;
      this.Ӓ = new BooleanSetting(var68, Boolean.valueOf((boolean)var10011));
      int var10009 = 30433;
      long var69 = 4855341915675427910L ^ var1;
      long var70 = -8244612552844262478L;
      String var60 = Scrollbar.$("BowDraw");
      var10010 = 2 & 5;
      boolean var87 = true;
      long var78 = -8248307899743494914L;
      this.Ѩ = new BooleanSetting(var60, Boolean.valueOf((boolean)var10010));
      int var10008 = 15674;
      long var61 = 6617384073824653200L ^ var1;
      long var62 = -8243996101432113483L;
      String var52 = BlockReference.$("Target");
      var10009 = 5 >> 2;
      var10011 = 5 >> 2;
      long var72 = -8248307899743494914L;
      this.ұ = new BooleanSetting(var52, Boolean.valueOf((boolean)var10009));
      int var10007 = 16845;
      long var53 = 1952476752709464930L ^ var1;
      long var54 = -8244612552844262478L;
      String var44 = Scrollbar.$("Fill");
      var10008 = 4 ^ 5;
      var10010 = 4 ^ 5;
      long var64 = -8248307899743494914L;
      this.ԁ = new BooleanSetting(var44, Boolean.valueOf((boolean)var10008));
      int var10006 = 21380;
      long var45 = 1248589972075585833L ^ var1;
      long var46 = -8243996101432113483L;
      String var39 = BlockReference.$("Outline");
      var10007 = 3 >> 1;
      var10009 = 3 >> 1;
      long var56 = -8248307899743494914L;
      this.Ü = new BooleanSetting(var39, Boolean.valueOf((boolean)var10007));
      short var10005 = 1637;
      long var40 = 1078137347100701891L ^ var1;
      long var41 = -8244612552844262478L;
      boolean var57 = true;
      long var48 = -8246876074788818009L;
      Integer var42 = 2;
      var10007 = 2 ^ 3;
      var10009 = 2 ^ 3;
      long var58 = -8246876074788818009L;
      Integer var50 = var10007;
      boolean var74 = true;
      long var67 = -8246876074788818009L;
      this.ņ = new NumberSetting<>("Width", var42, var50, 5);
      short var10004 = 7655;
      long var22 = 1174703363731812172L ^ var1;
      long var23 = -8243996101432113483L;
      String var21 = BlockReference.$("Color");
      long var24 = -8246971564176363453L;
      Color var25 = Color.CYAN;
      var10006 = d<"v">(21164, 6559857702044618833L ^ var1);
      var57 = true;
      long var51 = -8245975527483594380L;
      this.Ն = new ColorSetting(var21, ColorUtils.transparency(var25, (int)((Color)var10006)));
      BooleanSetting var10000 = e<"K">(this, -8244219936811925498L, var1);
      int var10003 = 1;
      Setting[] var10001 = new Setting[3];
      var10003 = (boolean)1;
      var10003 = 3 >> 2;
      int var26 = 1;
      var10001[var10003] = e<"K">(this, -8245930837602045243L, var1);
      var26 = 4 ^ 5;
      var10001[4 ^ 5] = e<"K">(this, -8247924254309111640L, var1);
      int var28 = 1;
      var10001[2] = e<"K">(this, -8247884539107290434L, var1);
      e<"S">(var10000, var10001, -8246851753238305522L, var1);
      var10000 = e<"K">(this, -8245788622455498942L, var1);
      int var11 = 1;
      var10001 = new Setting[2];
      var11 = (boolean)1;
      var11 = 3 ^ 3;
      var28 = (boolean)1;
      var10001[var11] = e<"K">(this, -8247704519394827965L, var1);
      var28 = 4 ^ 5;
      var10001[4 ^ 5] = e<"K">(this, -8244129315814620516L, var1);
      e<"S">(var10000, var10001, -8246851753238305522L, var1);
      var10000 = e<"K">(this, -8244740741880460702L, var1);
      var11 = 5 >> 2;
      var10001 = new Setting[5 >> 2];
      int var15 = 1;
      var15 = 5 >> 3;
      int var31 = 1;
      var10001[var15] = e<"K">(this, -8248189806007185054L, var1);
      e<"S">(var10000, var10001, -8246851753238305522L, var1);
      int var7 = d<"v">(31113, 1177310577689197426L ^ var1);
      int var17 = 1;
      var10001 = new Setting[var7];
      var17 = (boolean)1;
      var17 = 2 & 5;
      var31 = (boolean)1;
      var10001[var17] = e<"K">(this, -8245232892896574198L, var1);
      var31 = 4 ^ 5;
      var10001[4 ^ 5] = e<"K">(this, -8244740741880460702L, var1);
      boolean var34 = true;
      var10001[2] = e<"K">(this, -8244219936811925498L, var1);
      var34 = true;
      var10001[3] = e<"K">(this, -8246666167944925885L, var1);
      var34 = true;
      var10001[4] = e<"K">(this, -8245788622455498942L, var1);
      var34 = true;
      var10001[5] = e<"K">(this, -8244297398454486153L, var1);
      var17 = d<"v">(8687, 5446742612770693907L ^ var1);
      var34 = true;
      var10001[var17] = e<"K">(this, -8247818992913011785L, var1);
      e<"S">(this, var10001, -8244849344955340197L, var1);
   }

   @Subscribe
   private void j(EventRender3D param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_EA4702.a J
      // 003: ldc2_w 133020063687799
      // 006: lxor
      // 007: lstore 2
      // 008: aload 0
      // 009: astore 5
      // 00b: ldc2_w 6465263916454464673
      // 00e: lload 2
      // 00f: pop2
      // 010: pop2
      // 011: invokestatic org/rusherhack/client/impl/Ͱ.Շ ()Ljava/lang/String;
      // 014: aload 1
      // 015: ldc2_w 6458623711446121317
      // 018: lload 2
      // 019: pop2
      // 01a: pop2
      // 01b: invokevirtual org/rusherhack/client/api/events/render/EventRender3D.getRenderer ()Lorg/rusherhack/client/api/render/IRenderer3D;
      // 01e: astore 12
      // 020: astore 4
      // 022: aload 5
      // 024: dup
      // 025: ldc2_w 6459175376916316061
      // 028: lload 2
      // 029: invokedynamic K (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/setting/ColorSetting; bsm=org/rusherhack/client/impl/Module_EA4702.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02e: ldc2_w 6459972968051102849
      // 031: lload 2
      // 032: pop2
      // 033: pop2
      // 034: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getValue ()Ljava/awt/Color;
      // 037: ldc2_w 6465140441496539766
      // 03a: lload 2
      // 03b: pop2
      // 03c: pop2
      // 03d: invokevirtual java/awt/Color.getRGB ()I
      // 040: istore 13
      // 042: ldc2_w 6459175376916316061
      // 045: lload 2
      // 046: invokedynamic K (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/setting/ColorSetting; bsm=org/rusherhack/client/impl/Module_EA4702.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04b: ldc2_w 6459972968051102849
      // 04e: lload 2
      // 04f: pop2
      // 050: pop2
      // 051: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getValue ()Ljava/awt/Color;
      // 054: ldc2_w 6465140441496539766
      // 057: lload 2
      // 058: pop2
      // 059: pop2
      // 05a: invokevirtual java/awt/Color.getRGB ()I
      // 05d: fconst_1
      // 05e: ldc2_w 6459097241397433064
      // 061: lload 2
      // 062: pop2
      // 063: pop2
      // 064: invokestatic org/rusherhack/core/utils/ColorUtils.transparency (IF)I
      // 067: istore 7
      // 069: aload 5
      // 06b: aload 12
      // 06d: dup_x1
      // 06e: aload 1
      // 06f: ldc2_w 6458788525676070301
      // 072: lload 2
      // 073: pop2
      // 074: pop2
      // 075: invokevirtual org/rusherhack/client/api/events/render/EventRender3D.getMatrixStack ()Lnet/minecraft/class_4587;
      // 078: ldc2_w 6464990648316429384
      // 07b: lload 2
      // 07c: pop2
      // 07d: pop2
      // 07e: checkcast net/minecraft/class_4587
      // 081: invokeinterface org/rusherhack/client/api/render/IRenderer3D.begin (Lnet/minecraft/class_4587;)V 2
      // 086: ldc2_w 6466072479873478493
      // 089: lload 2
      // 08a: invokedynamic K (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/Module_EA4702.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f: ldc2_w 6460378507761971523
      // 092: lload 2
      // 093: pop2
      // 094: pop2
      // 095: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 098: checkcast java/lang/Integer
      // 09b: ldc2_w 6466566376229496524
      // 09e: lload 2
      // 09f: pop2
      // 0a0: pop2
      // 0a1: invokevirtual java/lang/Integer.intValue ()I
      // 0a4: i2f
      // 0a5: ldc2_w 6465790924339759738
      // 0a8: lload 2
      // 0a9: pop2
      // 0aa: pop2
      // 0ab: invokeinterface org/rusherhack/client/api/render/IRenderer3D.setLineWidth (F)V 2
      // 0b0: ldc2_w 6466139411655046560
      // 0b3: lload 2
      // 0b4: pop2
      // 0b5: pop2
      // 0b6: invokestatic org/rusherhack/client/api/utils/WorldUtils.getEntities ()Ljava/util/List;
      // 0b9: ldc2_w 6458580784646430050
      // 0bc: lload 2
      // 0bd: pop2
      // 0be: pop2
      // 0bf: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 0c4: astore 1
      // 0c5: aload 1
      // 0c6: ldc2_w 6466682643112657669
      // 0c9: lload 2
      // 0ca: pop2
      // 0cb: pop2
      // 0cc: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0d1: ifeq 5f5
      // 0d4: aload 1
      // 0d5: ldc2_w 6466440913596772351
      // 0d8: lload 2
      // 0d9: pop2
      // 0da: pop2
      // 0db: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0e0: checkcast net/minecraft/class_1297
      // 0e3: dup
      // 0e4: astore 8
      // 0e6: instanceof net/minecraft/class_1676
      // 0e9: aload 4
      // 0eb: ifnull 2a5
      // 0ee: ifeq 28e
      // 0f1: goto 0fe
      // 0f4: ldc2_w 6458699733460802834
      // 0f7: lload 2
      // 0f8: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_EA4702.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd: athrow
      // 0fe: aload 8
      // 100: checkcast net/minecraft/class_1676
      // 103: astore 9
      // 105: aload 5
      // 107: ldc2_w 6466289725792130092
      // 10a: lload 2
      // 10b: invokedynamic K (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_EA4702.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 110: ldc2_w 6460378507761971523
      // 113: lload 2
      // 114: pop2
      // 115: pop2
      // 116: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 119: checkcast java/lang/Boolean
      // 11c: ldc2_w 6458446246539020881
      // 11f: lload 2
      // 120: pop2
      // 121: pop2
      // 122: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 125: aload 4
      // 127: ifnull 155
      // 12a: ifne 148
      // 12d: goto 13a
      // 130: ldc2_w 6458699733460802834
      // 133: lload 2
      // 134: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_EA4702.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 139: athrow
      // 13a: aload 1
      // 13b: goto 0c6
      // 13e: ldc2_w 6458699733460802834
      // 141: lload 2
      // 142: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_EA4702.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 147: athrow
      // 148: aload 5
      // 14a: aload 9
      // 14c: ldc2_w 6467026413718509122
      // 14f: lload 2
      // 150: invokedynamic S (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_EA4702.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 155: ifne 166
      // 158: aload 1
      // 159: goto 0c6
      // 15c: ldc2_w 6458699733460802834
      // 15f: lload 2
      // 160: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_EA4702.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 165: athrow
      // 166: aload 9
      // 168: sipush 22115
      // 16b: ldc2_w 8025798814684184759
      // 16e: lload 2
      // 16f: lxor
      // 170: invokedynamic v (IJ)I bsm=org/rusherhack/client/impl/Module_EA4702.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 175: bipush 1
      // 176: dup
      // 177: pop2
      // 178: ldc2_w 6464931111282590232
      // 17b: lload 2
      // 17c: invokedynamic ò (Ljava/lang/Object;IJJ)Lorg/rusherhack/client/C_4C5DD2; bsm=org/rusherhack/client/impl/Module_EA4702.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 181: dup
      // 182: astore 10
      // 184: aload 4
      // 186: ifnull 1a9
      // 189: ifnonnull 1a7
      // 18c: goto 199
      // 18f: ldc2_w 6458699733460802834
      // 192: lload 2
      // 193: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_EA4702.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 198: athrow
      // 199: aload 1
      // 19a: goto 0c6
      // 19d: ldc2_w 6458699733460802834
      // 1a0: lload 2
      // 1a1: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_EA4702.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a6: athrow
      // 1a7: aload 10
      // 1a9: ldc2_w 6465111546950660585
      // 1ac: lload 2
      // 1ad: invokedynamic S (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/Module_EA4702.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b2: astore 11
      // 1b4: bipush 3
      // 1b5: bipush 3
      // 1b6: ixor
      // 1b7: bipush 1
      // 1b8: dup
      // 1b9: pop2
      // 1ba: dup
      // 1bb: istore 0
      // 1bc: aload 11
      // 1be: ldc2_w 6458266740626652058
      // 1c1: lload 2
      // 1c2: pop2
      // 1c3: pop2
      // 1c4: invokeinterface java/util/List.size ()I 1
      // 1c9: if_icmpge 0c5
      // 1cc: aload 11
      // 1ce: iload 0
      // 1cf: ldc2_w 6458935609283010055
      // 1d2: lload 2
      // 1d3: pop2
      // 1d4: pop2
      // 1d5: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 1da: checkcast net/minecraft/class_243
      // 1dd: astore 6
      // 1df: aload 4
      // 1e1: ifnull 246
      // 1e4: iload 0
      // 1e5: aload 11
      // 1e7: ldc2_w 6458266740626652058
      // 1ea: lload 2
      // 1eb: pop2
      // 1ec: pop2
      // 1ed: invokeinterface java/util/List.size ()I 1
      // 1f2: bipush 3
      // 1f3: bipush 1
      // 1f4: ishr
      // 1f5: dup
      // 1f6: dup
      // 1f7: pop2
      // 1f8: isub
      // 1f9: aload 4
      // 1fb: ifnull 1bb
      // 1fe: goto 20b
      // 201: ldc2_w 6458699733460802834
      // 204: lload 2
      // 205: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_EA4702.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20a: athrow
      // 20b: aload 4
      // 20d: ifnull 1bb
      // 210: if_icmpne 24b
      // 213: aload 12
      // 215: aload 6
      // 217: dup
      // 218: ldc2_w 0.1
      // 21b: dconst_0
      // 21c: dup2_x2
      // 21d: ldc2_w 6458379376360389644
      // 220: lload 2
      // 221: pop2
      // 222: pop2
      // 223: invokevirtual net/minecraft/class_243.method_1031 (DDD)Lnet/minecraft/class_243;
      // 226: iload 7
      // 228: ldc2_w 6458325883507382468
      // 22b: lload 2
      // 22c: pop2
      // 22d: pop2
      // 22e: checkcast net/minecraft/class_243
      // 231: checkcast net/minecraft/class_243
      // 234: invokeinterface org/rusherhack/client/api/render/IRenderer3D.drawLine (Lnet/minecraft/class_243;Lnet/minecraft/class_243;I)V 4
      // 239: goto 246
      // 23c: ldc2_w 6458699733460802834
      // 23f: lload 2
      // 240: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_EA4702.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 245: athrow
      // 246: aload 4
      // 248: ifnonnull 287
      // 24b: aload 12
      // 24d: aload 6
      // 24f: aload 11
      // 251: iload 0
      // 252: bipush 4
      // 253: bipush 5
      // 254: ixor
      // 255: dup
      // 256: dup
      // 257: pop2
      // 258: iadd
      // 259: ldc2_w 6458935609283010055
      // 25c: lload 2
      // 25d: pop2
      // 25e: pop2
      // 25f: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 264: checkcast net/minecraft/class_243
      // 267: iload 7
      // 269: ldc2_w 6458325883507382468
      // 26c: lload 2
      // 26d: pop2
      // 26e: pop2
      // 26f: checkcast net/minecraft/class_243
      // 272: checkcast net/minecraft/class_243
      // 275: invokeinterface org/rusherhack/client/api/render/IRenderer3D.drawLine (Lnet/minecraft/class_243;Lnet/minecraft/class_243;I)V 4
      // 27a: goto 287
      // 27d: ldc2_w 6458699733460802834
      // 280: lload 2
      // 281: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_EA4702.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 286: athrow
      // 287: iinc 0 1
      // 28a: iload 0
      // 28b: goto 1bc
      // 28e: aload 8
      // 290: aload 4
      // 292: ifnull 2aa
      // 295: instanceof net/minecraft/class_1309
      // 298: goto 2a5
      // 29b: ldc2_w 6458699733460802834
      // 29e: lload 2
      // 29f: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_EA4702.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a4: athrow
      // 2a5: ifeq 0c5
      // 2a8: aload 8
      // 2aa: checkcast net/minecraft/class_1309
      // 2ad: astore 8
      // 2af: aload 5
      // 2b1: ldc2_w 6465279851064480032
      // 2b4: lload 2
      // 2b5: invokedynamic K (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_EA4702.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ba: ldc2_w 6460378507761971523
      // 2bd: lload 2
      // 2be: pop2
      // 2bf: pop2
      // 2c0: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2c3: checkcast java/lang/Boolean
      // 2c6: ldc2_w 6458446246539020881
      // 2c9: lload 2
      // 2ca: pop2
      // 2cb: pop2
      // 2cc: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 2cf: aload 4
      // 2d1: ifnull 312
      // 2d4: ifne 2f2
      // 2d7: goto 2e4
      // 2da: ldc2_w 6458699733460802834
      // 2dd: lload 2
      // 2de: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_EA4702.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e3: athrow
      // 2e4: aload 1
      // 2e5: goto 0c6
      // 2e8: ldc2_w 6458699733460802834
      // 2eb: lload 2
      // 2ec: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_EA4702.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f1: athrow
      // 2f2: aload 5
      // 2f4: ldc2_w 6466762662611951176
      // 2f7: lload 2
      // 2f8: invokedynamic K (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_EA4702.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fd: ldc2_w 6460378507761971523
      // 300: lload 2
      // 301: pop2
      // 302: pop2
      // 303: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 306: checkcast java/lang/Boolean
      // 309: ldc2_w 6458446246539020881
      // 30c: lload 2
      // 30d: pop2
      // 30e: pop2
      // 30f: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 312: aload 4
      // 314: ifnull 37c
      // 317: ifne 35c
      // 31a: goto 327
      // 31d: ldc2_w 6458699733460802834
      // 320: lload 2
      // 321: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_EA4702.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 326: athrow
      // 327: aload 8
      // 329: instanceof net/minecraft/class_746
      // 32c: aload 4
      // 32e: ifnull 37c
      // 331: goto 33e
      // 334: ldc2_w 6458699733460802834
      // 337: lload 2
      // 338: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_EA4702.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33d: athrow
      // 33e: ifne 35c
      // 341: goto 34e
      // 344: ldc2_w 6458699733460802834
      // 347: lload 2
      // 348: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_EA4702.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34d: athrow
      // 34e: aload 1
      // 34f: goto 0c6
      // 352: ldc2_w 6458699733460802834
      // 355: lload 2
      // 356: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_EA4702.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35b: athrow
      // 35c: aload 5
      // 35e: ldc2_w 6466762662611951176
      // 361: lload 2
      // 362: invokedynamic K (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_EA4702.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 367: ldc2_w 6460378507761971523
      // 36a: lload 2
      // 36b: pop2
      // 36c: pop2
      // 36d: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 370: checkcast java/lang/Boolean
      // 373: ldc2_w 6458446246539020881
      // 376: lload 2
      // 377: pop2
      // 378: pop2
      // 379: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 37c: aload 4
      // 37e: ifnull 3b4
      // 381: ifeq 3fe
      // 384: goto 391
      // 387: ldc2_w 6458699733460802834
      // 38a: lload 2
      // 38b: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_EA4702.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 390: athrow
      // 391: aload 5
      // 393: ldc2_w 6458951904017335624
      // 396: lload 2
      // 397: invokedynamic K (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/Setting_68FECE; bsm=org/rusherhack/client/impl/Module_EA4702.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39c: aload 8
      // 39e: ldc2_w 6466511847104699041
      // 3a1: lload 2
      // 3a2: invokedynamic S (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_EA4702.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a7: goto 3b4
      // 3aa: ldc2_w 6458699733460802834
      // 3ad: lload 2
      // 3ae: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_EA4702.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b3: athrow
      // 3b4: aload 4
      // 3b6: ifnull 3ed
      // 3b9: ifne 3fe
      // 3bc: goto 3c9
      // 3bf: ldc2_w 6458699733460802834
      // 3c2: lload 2
      // 3c3: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_EA4702.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c8: athrow
      // 3c9: aload 8
      // 3cb: aload 4
      // 3cd: ifnull 400
      // 3d0: goto 3dd
      // 3d3: ldc2_w 6458699733460802834
      // 3d6: lload 2
      // 3d7: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_EA4702.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3dc: athrow
      // 3dd: instanceof net/minecraft/class_746
      // 3e0: goto 3ed
      // 3e3: ldc2_w 6458699733460802834
      // 3e6: lload 2
      // 3e7: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_EA4702.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ec: athrow
      // 3ed: ifne 3fe
      // 3f0: aload 1
      // 3f1: goto 0c6
      // 3f4: ldc2_w 6458699733460802834
      // 3f7: lload 2
      // 3f8: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_EA4702.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3fd: athrow
      // 3fe: aload 8
      // 400: aload 5
      // 402: ldc2_w 6460327127355095401
      // 405: lload 2
      // 406: invokedynamic K (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_EA4702.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40b: ldc2_w 6460378507761971523
      // 40e: lload 2
      // 40f: pop2
      // 410: pop2
      // 411: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 414: checkcast java/lang/Boolean
      // 417: ldc2_w 6458446246539020881
      // 41a: lload 2
      // 41b: pop2
      // 41c: pop2
      // 41d: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 420: sipush 13235
      // 423: ldc2_w 2629615099157996902
      // 426: lload 2
      // 427: lxor
      // 428: invokedynamic v (IJ)I bsm=org/rusherhack/client/impl/Module_EA4702.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42d: bipush 1
      // 42e: dup
      // 42f: pop2
      // 430: ldc2_w 6465961680441946108
      // 433: lload 2
      // 434: invokedynamic ò (Ljava/lang/Object;ZIJJ)Lorg/rusherhack/client/C_4C5DD2; bsm=org/rusherhack/client/impl/Module_EA4702.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 439: dup
      // 43a: astore 10
      // 43c: aload 4
      // 43e: ifnull 461
      // 441: ifnonnull 45f
      // 444: goto 451
      // 447: ldc2_w 6458699733460802834
      // 44a: lload 2
      // 44b: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_EA4702.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 450: athrow
      // 451: aload 1
      // 452: goto 0c6
      // 455: ldc2_w 6458699733460802834
      // 458: lload 2
      // 459: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_EA4702.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45e: athrow
      // 45f: aload 10
      // 461: ldc2_w 6465111546950660585
      // 464: lload 2
      // 465: invokedynamic S (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/Module_EA4702.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46a: astore 11
      // 46c: bipush 3
      // 46d: bipush 2
      // 46e: ishr
      // 46f: bipush 1
      // 470: dup
      // 471: pop2
      // 472: dup
      // 473: istore 0
      // 474: aload 11
      // 476: ldc2_w 6458266740626652058
      // 479: lload 2
      // 47a: pop2
      // 47b: pop2
      // 47c: invokeinterface java/util/List.size ()I 1
      // 481: if_icmpge 541
      // 484: aload 11
      // 486: iload 0
      // 487: ldc2_w 6458935609283010055
      // 48a: lload 2
      // 48b: pop2
      // 48c: pop2
      // 48d: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 492: checkcast net/minecraft/class_243
      // 495: astore 6
      // 497: aload 4
      // 499: ifnull 4f9
      // 49c: iload 0
      // 49d: aload 11
      // 49f: ldc2_w 6458266740626652058
      // 4a2: lload 2
      // 4a3: pop2
      // 4a4: pop2
      // 4a5: invokeinterface java/util/List.size ()I 1
      // 4aa: bipush 4
      // 4ab: bipush 5
      // 4ac: ixor
      // 4ad: dup
      // 4ae: dup
      // 4af: pop2
      // 4b0: isub
      // 4b1: aload 4
      // 4b3: ifnull 473
      // 4b6: goto 4c3
      // 4b9: ldc2_w 6458699733460802834
      // 4bc: lload 2
      // 4bd: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_EA4702.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c2: athrow
      // 4c3: if_icmpne 4fe
      // 4c6: aload 12
      // 4c8: aload 6
      // 4ca: dup
      // 4cb: ldc2_w 0.1
      // 4ce: dconst_0
      // 4cf: dup2_x2
      // 4d0: ldc2_w 6458379376360389644
      // 4d3: lload 2
      // 4d4: pop2
      // 4d5: pop2
      // 4d6: invokevirtual net/minecraft/class_243.method_1031 (DDD)Lnet/minecraft/class_243;
      // 4d9: iload 7
      // 4db: ldc2_w 6458325883507382468
      // 4de: lload 2
      // 4df: pop2
      // 4e0: pop2
      // 4e1: checkcast net/minecraft/class_243
      // 4e4: checkcast net/minecraft/class_243
      // 4e7: invokeinterface org/rusherhack/client/api/render/IRenderer3D.drawLine (Lnet/minecraft/class_243;Lnet/minecraft/class_243;I)V 4
      // 4ec: goto 4f9
      // 4ef: ldc2_w 6458699733460802834
      // 4f2: lload 2
      // 4f3: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_EA4702.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f8: athrow
      // 4f9: aload 4
      // 4fb: ifnonnull 53a
      // 4fe: aload 12
      // 500: aload 6
      // 502: aload 11
      // 504: iload 0
      // 505: bipush 2
      // 506: bipush 3
      // 507: ixor
      // 508: dup
      // 509: dup
      // 50a: pop2
      // 50b: iadd
      // 50c: ldc2_w 6458935609283010055
      // 50f: lload 2
      // 510: pop2
      // 511: pop2
      // 512: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 517: checkcast net/minecraft/class_243
      // 51a: iload 7
      // 51c: ldc2_w 6458325883507382468
      // 51f: lload 2
      // 520: pop2
      // 521: pop2
      // 522: checkcast net/minecraft/class_243
      // 525: checkcast net/minecraft/class_243
      // 528: invokeinterface org/rusherhack/client/api/render/IRenderer3D.drawLine (Lnet/minecraft/class_243;Lnet/minecraft/class_243;I)V 4
      // 52d: goto 53a
      // 530: ldc2_w 6458699733460802834
      // 533: lload 2
      // 534: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_EA4702.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 539: athrow
      // 53a: iinc 0 1
      // 53d: iload 0
      // 53e: goto 474
      // 541: aload 10
      // 543: ldc2_w 6465464946565095418
      // 546: lload 2
      // 547: invokedynamic S (Ljava/lang/Object;JJ)Lnet/minecraft/class_239; bsm=org/rusherhack/client/impl/Module_EA4702.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54c: dup
      // 54d: astore 6
      // 54f: aload 4
      // 551: ifnull 569
      // 554: instanceof net/minecraft/class_3965
      // 557: ifeq 0c5
      // 55a: goto 567
      // 55d: ldc2_w 6458699733460802834
      // 560: lload 2
      // 561: invokedynamic ò (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_EA4702.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 566: athrow
      // 567: aload 6
      // 569: checkcast net/minecraft/class_3965
      // 56c: astore 0
      // 56d: aload 5
      // 56f: ldc2_w 6465857848989303656
      // 572: lload 2
      // 573: invokedynamic K (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_EA4702.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 578: ldc2_w 6460378507761971523
      // 57b: lload 2
      // 57c: pop2
      // 57d: pop2
      // 57e: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 581: checkcast java/lang/Boolean
      // 584: ldc2_w 6458446246539020881
      // 587: lload 2
      // 588: pop2
      // 589: pop2
      // 58a: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 58d: ifeq 0c5
      // 590: aload 0
      // 591: ldc2_w 6465559779664562264
      // 594: lload 2
      // 595: pop2
      // 596: pop2
      // 597: invokevirtual net/minecraft/class_3965.method_17777 ()Lnet/minecraft/class_2338;
      // 59a: astore 6
      // 59c: aload 12
      // 59e: aload 6
      // 5a0: aload 5
      // 5a2: ldc2_w 6458163975781528937
      // 5a5: lload 2
      // 5a6: invokedynamic K (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_EA4702.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5ab: ldc2_w 6460378507761971523
      // 5ae: lload 2
      // 5af: pop2
      // 5b0: pop2
      // 5b1: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 5b4: checkcast java/lang/Boolean
      // 5b7: ldc2_w 6458446246539020881
      // 5ba: lload 2
      // 5bb: pop2
      // 5bc: pop2
      // 5bd: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 5c0: aload 5
      // 5c2: ldc2_w 6466251566755387062
      // 5c5: lload 2
      // 5c6: invokedynamic K (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_EA4702.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5cb: ldc2_w 6460378507761971523
      // 5ce: lload 2
      // 5cf: pop2
      // 5d0: pop2
      // 5d1: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 5d4: checkcast java/lang/Boolean
      // 5d7: ldc2_w 6458446246539020881
      // 5da: lload 2
      // 5db: pop2
      // 5dc: pop2
      // 5dd: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 5e0: iload 13
      // 5e2: ldc2_w 6466836615833595425
      // 5e5: lload 2
      // 5e6: pop2
      // 5e7: pop2
      // 5e8: checkcast net/minecraft/class_2338
      // 5eb: invokeinterface org/rusherhack/client/api/render/IRenderer3D.drawBox (Lnet/minecraft/class_2338;ZZI)V 5
      // 5f0: aload 4
      // 5f2: ifnonnull 0c5
      // 5f5: aload 12
      // 5f7: ldc2_w 6460106386236084755
      // 5fa: lload 2
      // 5fb: pop2
      // 5fc: pop2
      // 5fd: invokeinterface org/rusherhack/client/api/render/IRenderer3D.end ()V 1
      // 602: return
   }

   private boolean a(class_1676 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_EA4702.a J
      // 003: ldc2_w 4327950669140
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -1685964383001641598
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
      // 018: instanceof net/minecraft/class_1667
      // 01b: aload 4
      // 01d: ifnull 0c5
      // 020: ifeq 0c1
      // 023: goto 033
      // 026: ldc2_w -1692629824146379727
      // 029: lload 2
      // 02a: pop2
      // 02b: pop2
      // 02c: checkcast net/minecraft/class_151
      // 02f: invokestatic org/rusherhack/client/impl/Module_EA4702.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 032: athrow
      // 033: aload 0
      // 034: checkcast net/minecraft/class_1667
      // 037: astore 5
      // 039: aload 1
      // 03a: ldc2_w -1686124066271914036
      // 03d: lload 2
      // 03e: pop2
      // 03f: pop2
      // 040: getfield org/rusherhack/client/impl/Module_EA4702.ƶ Lorg/rusherhack/core/setting/BooleanSetting;
      // 043: ldc2_w -1692057055186468768
      // 046: lload 2
      // 047: pop2
      // 048: pop2
      // 049: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 04c: checkcast java/lang/Boolean
      // 04f: ldc2_w -1692656712617854094
      // 052: lload 2
      // 053: pop2
      // 054: pop2
      // 055: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 058: aload 4
      // 05a: ifnull 0c0
      // 05d: ifeq 0bc
      // 060: goto 070
      // 063: ldc2_w -1692629824146379727
      // 066: lload 2
      // 067: pop2
      // 068: pop2
      // 069: checkcast net/minecraft/class_151
      // 06c: invokestatic org/rusherhack/client/impl/Module_EA4702.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 06f: athrow
      // 070: aload 5
      // 072: checkcast org/rusherhack/client/api/accessors/entity/IMixinAbstractArrow
      // 075: ldc2_w -1685791875572853519
      // 078: lload 2
      // 079: pop2
      // 07a: pop2
      // 07b: invokeinterface org/rusherhack/client/api/accessors/entity/IMixinAbstractArrow.rh_invokeIsInGround ()Z 1
      // 080: aload 4
      // 082: ifnull 0c0
      // 085: goto 095
      // 088: ldc2_w -1692629824146379727
      // 08b: lload 2
      // 08c: pop2
      // 08d: pop2
      // 08e: checkcast net/minecraft/class_151
      // 091: invokestatic org/rusherhack/client/impl/Module_EA4702.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 094: athrow
      // 095: ifne 0bc
      // 098: goto 0a8
      // 09b: ldc2_w -1692629824146379727
      // 09e: lload 2
      // 09f: pop2
      // 0a0: pop2
      // 0a1: checkcast net/minecraft/class_151
      // 0a4: invokestatic org/rusherhack/client/impl/Module_EA4702.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0a7: athrow
      // 0a8: bipush 3
      // 0a9: bipush 5
      // 0aa: iand
      // 0ab: dup
      // 0ac: dup
      // 0ad: pop2
      // 0ae: ireturn
      // 0af: ldc2_w -1692629824146379727
      // 0b2: lload 2
      // 0b3: pop2
      // 0b4: pop2
      // 0b5: checkcast net/minecraft/class_151
      // 0b8: invokestatic org/rusherhack/client/impl/Module_EA4702.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0bb: athrow
      // 0bc: bipush 0
      // 0bd: bipush 1
      // 0be: dup
      // 0bf: pop2
      // 0c0: ireturn
      // 0c1: aload 0
      // 0c2: instanceof net/minecraft/class_3855
      // 0c5: aload 4
      // 0c7: ifnull 113
      // 0ca: ifeq 10f
      // 0cd: goto 0dd
      // 0d0: ldc2_w -1692629824146379727
      // 0d3: lload 2
      // 0d4: pop2
      // 0d5: pop2
      // 0d6: checkcast net/minecraft/class_151
      // 0d9: invokestatic org/rusherhack/client/impl/Module_EA4702.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0dc: athrow
      // 0dd: aload 0
      // 0de: checkcast net/minecraft/class_3855
      // 0e1: pop
      // 0e2: aload 1
      // 0e3: ldc2_w -1693280785295356511
      // 0e6: lload 2
      // 0e7: pop2
      // 0e8: pop2
      // 0e9: getfield org/rusherhack/client/impl/Module_EA4702.ʙ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0ec: ldc2_w -1692057055186468768
      // 0ef: lload 2
      // 0f0: pop2
      // 0f1: pop2
      // 0f2: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0f5: checkcast java/lang/Boolean
      // 0f8: ldc2_w -1692656712617854094
      // 0fb: lload 2
      // 0fc: pop2
      // 0fd: pop2
      // 0fe: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 101: ireturn
      // 102: ldc2_w -1692629824146379727
      // 105: lload 2
      // 106: pop2
      // 107: pop2
      // 108: checkcast net/minecraft/class_151
      // 10b: invokestatic org/rusherhack/client/impl/Module_EA4702.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 10e: athrow
      // 10f: aload 0
      // 110: instanceof net/minecraft/class_1684
      // 113: aload 4
      // 115: ifnull 161
      // 118: ifeq 15d
      // 11b: goto 12b
      // 11e: ldc2_w -1692629824146379727
      // 121: lload 2
      // 122: pop2
      // 123: pop2
      // 124: checkcast net/minecraft/class_151
      // 127: invokestatic org/rusherhack/client/impl/Module_EA4702.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 12a: athrow
      // 12b: aload 0
      // 12c: checkcast net/minecraft/class_1684
      // 12f: pop
      // 130: aload 1
      // 131: ldc2_w -1693179487225071689
      // 134: lload 2
      // 135: pop2
      // 136: pop2
      // 137: getfield org/rusherhack/client/impl/Module_EA4702.Ӓ Lorg/rusherhack/core/setting/BooleanSetting;
      // 13a: ldc2_w -1692057055186468768
      // 13d: lload 2
      // 13e: pop2
      // 13f: pop2
      // 140: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 143: checkcast java/lang/Boolean
      // 146: ldc2_w -1692656712617854094
      // 149: lload 2
      // 14a: pop2
      // 14b: pop2
      // 14c: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 14f: ireturn
      // 150: ldc2_w -1692629824146379727
      // 153: lload 2
      // 154: pop2
      // 155: pop2
      // 156: checkcast net/minecraft/class_151
      // 159: invokestatic org/rusherhack/client/impl/Module_EA4702.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 15c: athrow
      // 15d: bipush 0
      // 15e: bipush 1
      // 15f: dup
      // 160: pop2
      // 161: ireturn
   }

   static {
      b();
      long var11 = a ^ 5294347601619L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)((int)(var11 << var14 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[14];
      int var18 = 0;
      String var17 = "Ñ*üß\b\\)ó#<TÅ6Ùo\u0010\u0010{£\u0014û\u007fV\u0093fm\u0001Gü\u0087°í¿P¯ÚÕY\u0085>4\u009a\u009cp\u0017ð\u0000üÛ9vIÛy{{Z)¶/ \u0001[\u0014òå\u0087ù[ÿÔ\n\u0010'E/ðÒì\u0000&S!^Nh\u0006:=R\u0004\u008a2I\u0000ù.âQ³¡í%\u0003\"K¤D%\\kz\u00ad\u0000\u0010ÓG=Ë~wåÜ\u0094\u009b5Ü,íÇ\u0089 0YwFWÅ¼ÿéy1\fÍ´\u0090g(\u001bwj\u0017¼í\u0001 \u001d¹\u00ad\u0006Õ\u007fá\u0010,\u008el5,±û\u0016WÀ\u0019»ëH\u0087´\u0010\u000b°²O\u0092\u007f\u0007ã\u0087ÁØ¦\u0017R\u0002¬\u0010\u0080´þ\u009c{lÄò\u0089ÜzIvgéI\u0010Õ\fÛO\u0082\u0099\u00888SJBnk\u001dw\u009f \u0082RÉéÛÉé,á\u007f£\u0097\u0017í\u0097\u008bÃå+\u00936lJ\u0083\u001e^\u0089\rF·n_\u0010?\u0015\u0013gmGéBxÔç\u009a_&íº\u00103ö\u0086¾ï\u009d²¹ÖÄ\\\u009d,K\u0086Ç";
      int var19 = "Ñ*üß\b\\)ó#<TÅ6Ùo\u0010\u0010{£\u0014û\u007fV\u0093fm\u0001Gü\u0087°í¿P¯ÚÕY\u0085>4\u009a\u009cp\u0017ð\u0000üÛ9vIÛy{{Z)¶/ \u0001[\u0014òå\u0087ù[ÿÔ\n\u0010'E/ðÒì\u0000&S!^Nh\u0006:=R\u0004\u008a2I\u0000ù.âQ³¡í%\u0003\"K¤D%\\kz\u00ad\u0000\u0010ÓG=Ë~wåÜ\u0094\u009b5Ü,íÇ\u0089 0YwFWÅ¼ÿéy1\fÍ´\u0090g(\u001bwj\u0017¼í\u0001 \u001d¹\u00ad\u0006Õ\u007fá\u0010,\u008el5,±û\u0016WÀ\u0019»ëH\u0087´\u0010\u000b°²O\u0092\u007f\u0007ã\u0087ÁØ¦\u0017R\u0002¬\u0010\u0080´þ\u009c{lÄò\u0089ÜzIvgéI\u0010Õ\fÛO\u0082\u0099\u00888SJBnk\u001dw\u009f \u0082RÉéÛÉé,á\u007f£\u0097\u0017í\u0097\u008bÃå+\u00936lJ\u0083\u001e^\u0089\rF·n_\u0010?\u0015\u0013gmGéBxÔç\u009a_&íº\u00103ö\u0086¾ï\u009d²¹ÖÄ\\\u009d,K\u0086Ç"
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
                     b = var20;
                     c = new String[14];
                     i = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var11 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[5];
                     int var3 = 0;
                     String var4 = "jÍ\r\u0018%þ\u0001¿3 ¢ÞyÏr\u0083\u0012\u00183\u0080}bÕÒ";
                     int var5 = "jÍ\r\u0018%þ\u0001¿3 ¢ÞyÏr\u0083\u0012\u00183\u0080}bÕÒ".length();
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
                                    g = new Integer[5];
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var45;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "\u009c\u009b3\u0083óiÔ^8àI\u0099\u0012\u0087þ?";
                                 var5 = "\u009c\u009b3\u0083óiÔ^8àI\u0099\u0012\u0087þ?".length();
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

                  var17 = "Ö\u00adC{\u0012s\u0083\u0095\u0015\u0099n¿nEt\u008a\u0013Ã\u001bè\u0019}\fÜØÈD¦ÍNÏ\u0091\u0018Ó?ý\u009b×<ª\t\u008bñ²\u0085\u0097ôú¨Ö¨Ñ\u0004úÜ¨m";
                  var19 = "Ö\u00adC{\u0012s\u0083\u0095\u0015\u0099n¿nEt\u008a\u0013Ã\u001bè\u0019}\fÜØÈD¦ÍNÏ\u0091\u0018Ó?ý\u009b×<ª\t\u008bñ²\u0085\u0097ôú¨Ö¨Ñ\u0004úÜ¨m"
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 32554;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_EA4702", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_EA4702" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 3961;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_EA4702", var14);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_EA4702" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 46;
               case 1 -> 39;
               case 2 -> 57;
               case 3 -> 53;
               case 4 -> 40;
               case 5 -> 34;
               case 6 -> 50;
               case 7 -> 63;
               case 8 -> 43;
               case 9 -> 42;
               case 10 -> 1;
               case 11 -> 44;
               case 12 -> 5;
               case 13 -> 13;
               case 14 -> 3;
               case 15 -> 45;
               case 16 -> 33;
               case 17 -> 38;
               case 18 -> 9;
               case 19 -> 37;
               case 20 -> 8;
               case 21 -> 29;
               case 22 -> 18;
               case 23 -> 11;
               case 24 -> 17;
               case 25 -> 26;
               case 26 -> 52;
               case 27 -> 12;
               case 28 -> 58;
               case 29 -> 30;
               case 30 -> 41;
               case 31 -> 27;
               case 32 -> 62;
               case 33 -> 59;
               case 34 -> 19;
               case 35 -> 51;
               case 36 -> 54;
               case 37 -> 32;
               case 38 -> 7;
               case 39 -> 56;
               case 40 -> 20;
               case 41 -> 60;
               case 42 -> 2;
               case 43 -> 31;
               case 44 -> 55;
               case 45 -> 23;
               case 46 -> 4;
               case 47 -> 48;
               case 48 -> 6;
               case 49 -> 14;
               case 50 -> 47;
               case 51 -> 0;
               case 52 -> 35;
               case 53 -> 21;
               case 54 -> 49;
               case 55 -> 15;
               case 56 -> 22;
               case 57 -> 10;
               case 58 -> 25;
               case 59 -> 36;
               case 60 -> 16;
               case 61 -> 61;
               case 62 -> 24;
               default -> 28;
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
      j[0] = "\u007f3~2+\u0010c)|n1\u0004s*7\u007f5\fu/m28\u0015yojy-\u0011y/~2\u001a\n|.kO<\u0011d(w{";
      j[1] = "i\u0003[;@Lt\u0016\u0003\u0019\u0001Al\u0010";
      j[2] = "{JW<9lgPU`#xwS\u001eq'pqVD<\"tdT\u001eđ";
      j[3] = "1pTTS!-jV\bI5=i\u001d\u0019M=;lGT@$7,A\u001fO0;p\u001d3s10fV\bD&mF";
      j[4] = void.class;
      k[4] = "java/lang/Void";
      j[5] = "\"y\u0004IDL>c\u0006\u0015^X.`M\u0004YK(%\u0010\u0002BM$e\u0004IxL i\u0006\u0015e\\9\u007f\n\tQ";
      j[6] = "EcZ=_hYyXaE|Iz\u0013pAtO\u007fI=LmC?HgDqY?j|_qNDIzAn";
      j[7] = "&R_\u0006Is8ZEI+o?G";
      j[8] = "n`PJ\u0007\u001erzR\u0016\u001d\nby\u0019\u0007\u001a\u0019d<D\u0001\u0001\u001fh|PJ7\u0004n~R\u0005\u001b8dfC\r\u001b\f";
      j[9] = "+\u001axW(T7\u0000z\u000b2@'\u00031\u001a5S!Fl\u001c.U-\u0006xW\tD0\u001cv\u0017=";
      j[10] = "s@\u0000k\u007f xO\u0011$\u001e.sD\u0015~";
      j[11] = int.class;
      k[11] = "java/lang/Integer";
      j[12] = "X\n\u0018/z\\X\n\u000fsvSBA\u000fmvFE0^5$";
      j[13] = "zF\u001a\u0006\u0016tdN\u0000IquuU\r\u0013Ws";
      j[14] = "*\u0012P\u0015h/6\bRIr;&\u000b\u0019Xv3 \u000eC\u0015s75\f\u0019ȼ";
      j[15] = "\u007f;h>(%\u007f;\u007fb$*ep\u007f|$?b\u0001-\"|{";
      j[16] = boolean.class;
      k[16] = "java/lang/Boolean";
      j[17] = double.class;
      k[17] = "java/lang/Double";
      j[18] = "h\u0016\u001cm\u0010dc\u0019\r\"wfv\u0012\riL";
      j[19] = "<F$BH%7I5\r$&9K7B\b";
      j[20] = "\u0019bk\n3/\u0019b|V? \u0003)|H?5\u0004X-\u0017m~";
      j[21] = "X;w{\u0003[D!u'\u0019OT\">6\u001dGR'd{\u0010^^gu#\u0014@C:>'\u0014@S,b{4XR'd\u0007\u0014@S,bf5";
      j[22] = "b{\u0017rzrb{\u0000.v}x0\u00000vh\u007fARi&";
      j[23] = "\f \u000ew?n\f \u0019+3a\u0016k\u001953t\u0011\u001aKoe1";
      j[24] = "EPK\u0016\u0011\u0001YJIJ\u000b\u0015II\u0002[\u000f\u001dOLX\u0016˄";
      j[25] = "\u0011='3CL\r'%oYX\u001d$n~]P\u001b!43ц";
      j[26] = "\u0016Hv$N\u0000\u0016HaxB\u000f\f\u0003afB\u001a\u000br6?\u001b^";
      j[27] = "eay4&Jy{{h<^ix0y8Vo}j4=Rz\u007f0ͪ";
      j[28] = "-_!\u000fA@&P0@<X5W9\t";
      j[29] = "Us\u0012^S1Us\u0005\u0002_>O8\u0005\u001c_+HITC\u0007";
      j[30] = "\u0019r%cQ3\u0019r2?]<\u000392!])\u0004Hbt\no";
      j[31] = float.class;
      k[31] = "java/lang/Float";
      j[32] = "E\u001ev\u001c<rE\u001ea@0}_Ua^0hX$3\u0001a\"";
      j[33] = "LX\u0014{\u001cAPB\u0016'\u0006U@A]6\u0001FF\u0004\u0006!\u0007XP\u00040:\u0002[Q\u007f\u0007<\u0002G";
      j[34] = "9\b\u0019O\u0006K%\u0012\u001b\u0013\u001c_5\u0011P\u0002\u0018W3\u0014\nO\u0015N?T\u0018\u0004\u0015J#\b\u001bO\u0019Q2\u000f\u0012\u0004Zs9\u001e\u000b\r\u0011}7\u000e\u001b\u0006\u001bL/";
      j[35] = "GB\u0006D\u001d!n{\u001a^\u001f}to\n]Tls|\f\u0018\tjhz\u0000X\u001d!Ok\u001dB\u0013a{5";
      j[36] = "!\u0018l\u0010\nS=\u0002nL\u0010G-\u0001%]\u0014O+\u0004\u007f\u0010\u0019V'Dm[\u0019R;\u0018n\u0010\u001bI#\u0007jP\u001c\b/\u0018l\u0010:J!\t`l\u001d@+\u0018nP\u001bC";
      j[37] = "i\\\u001cXT6uF\u001e\u0004N\"eEU\u0015J*c@\u000fXG3o\u0000\u001d\u0013G7s\\\u001eXK,b[\u0017\u0013\b\u000eiJ\u000e\u001aC";
      j[38] = "+\t\fO@\u0001\u00020\u0010UB]\u0018$\u0000V\tL\u001f7\u0006\u0013TJ\u00041\nS@\u0001# \u0017INA\u0017~";
      j[39] = "\"aAe-\u0001>{C97\u0015.x\b(3\u001d(}Re>\u0004$=S?6\u0018>=I)5\u0011.gUe\f\u0017?|J'=\u0015?";
      j[40] = "\tjqZq\u0016\u0015ps\u0006k\u0002\u0005s8\u0017o\n\u0003vbZb\u0013\u000f6w\u0017`\u0006\u0015ky\u0006pM\u0003vb\u001dw\u001aHQ[\u001d{\n\bYt\u0007w\u0011\u0007{b5q\u0011\to";
      j[41] = "\u0005\u001a@\u001f\u00151\b@\u0018y\u0016a\u0010z\u0013\u001d\u0004al\u001d\u0011\u0001\u0014l\u001e\u001c\u0011F\u0012\f";
      j[42] = "74]z h64\u001a|@Q_\u0016c\u0017yqv2Eexq14";
      j[43] = "mo_2\u0016O)gA'sF1h3d\u001eL8~R#\u001eBo\u0004";
      j[44] = "/)\u0003Ox?+6\u0002A\u001a(}%7Mp\u001a|5\u0010Q|.jI\u0015O%?nqVHf0\u0011r\u0001Wu;p5\u0001Y\"A";
      j[45] = ")\u0015l!\u0018?s\u000ek4jq+\u0011k4-aBE)gU5>\u0010d9\u0001\u000f)\u0015l!\u0018?s\u000ek4j";
      j[46] = "7_\u0012IwotA\u0019M\rѡ\u000e\u0012\u0015BumaQH@j";
      j[47] = "\u0018\u001f\bp~D\u001c\u0000\t~\u001cUK\u00039fxGK\u007fY~}\u0004E\u0003^m`\u0004&";
      j[48] = "\u00059#\u0012EEF'(\u0016?Ԣ<t$\u0019GGS7y\u001bX";
      j[49] = "KX>HHEKX?Q3^\u0017\u00173/\u0003\u001aHZdSVW\u0016\u000e^";
      j[50] = "\"06.)Ff8(;LNb2%\u0007-Du[j.tG|43~4\u0012\u0018k7{)Fw2g;|\"(dd|v^}):(L\u0019u<59-^u2bC";
      j[51] = "\u0016'\u0011\bD\u001aOwQ] \u0010K6I\nL\"\u001fr\u0012T \u001fX1K\u001fX\tO+OmJ\u000b]([\u0015\\\u001cG,)\u0007^\u000eD8Q\u0011I\u0014@J\u0019\u0000\u0018\u0010B%@PXE&";
      j[52] = "yE8Vo<p\u0018}P\r9r\u0013`\u0005d5K\u001d`\u0015`S\u007f\u0018>SolgLeT\r";
      j[53] = "\"$U\u0018&r\"$T\u0001]sctO\u0016!ue\u0019\u0004\u0010:`s)K\u001f=+\u001f";
      j[54] = "VK+s;xR\u000bsy\u0006uVGO/`vVAx8\u0006 PWx'bdXImB";
      j[55] = "\u0000B*3\u001fDC\\!7eC9\\,5\u0018F@_23\u0019*WU*)\tSTK,(e";
      j[56] = "LY!Z9oH\u0019yP\u0004bLUZ\u0002xw@YD\u0017mfB)~\fi|\u0011Y\"\u0016mm!";
      j[57] = "l\u001ap=\u00174eG5;u%iO1n25\u0000A 9N9?YtbI[l\u001ap=\u00174eG5;u";
      j[58] = ".\u00178y~A.\u00179`\u0005N~VX.:\u001f,\u0010${wAx*fod\u001fpVa|y\u001f\u0013";
      j[59] = "8l\u001b zU{r\u0010$\u0000Ɏ\u0001uAv0^d|D9y";
      j[60] = "/\u001ee3ldl\u0000n7\u0016ʛ\u0016Sb8nfy\u0010?:q";
      j[61] = "{Y\bwDmzD\u001c3xjdN\u001c0\u0000\u007fdJ\u001c \t\u0016.\u0018DtBj{U\u001a xrcMJs\u0011pzY\bKH) \u0018@7\u001dd~Lz";
      j[62] = ".eO8k\u0018m{D<\u0011Ը\u0017|\u0010ew\u001a*qJ=";
      j[63] = "\u000fUm\u0012\\NLKf\u0016&Ӻ6\u0018j\u0019^LY[7\u001bA";
      j[64] = "8tk!JZ{j`%0ź\u000187*^Lmh3/K";
      j[65] = "MOFTV\b\u001f\u0014S\u001d?\f\u001cP{BC\u0002\rM[_?^LLQ__^LMH$";
      j[66] = "i\blZn~*\u0016g^\u0014ÄPEkQl|?\u00066Ss";
      j[67] = "\u001e\u0004ak,%]\u001ajoVɉ'If`.'H\n;b1";
      j[68] = ";3\u0014*\u0004e9z\u0004\u007fc,\\#\u0012&]1d?\u001b*\u0006\u0000>'\u0015yR8\".\u0019\"c";
      j[69] = "\u0001[\fA5\u0000NT\u000b\nYV]D\u00173gAQ\n\bO`RL\nk";
      j[70] = "\u0012\f|2;0\u001b\t3{^;{^(ln7\u0014EthcU\u0011[w9<j\t\u000f,>^";
      j[71] = "s\u0006.F\u0004X)\u001d)Sv\t~\u001a\nW\u0012\u0015ufd\u0001HW\"\u001a1L\u0016\u0003\u0018";
      j[72] = "\n$Yl} Jo^3D(\u001ezRt8?\tN^s83\u0015zH\u000f=-LkL7~*\u000fd34)5\u001coRs);K\u0015";
      j[73] = "i\t)\u007fI\u0019&\u0006.4%I1\u001d\b`UUX\f\"7\u001eKg\u0014vl\u0019)";
      j[74] = "\u0011G\\7z;RYW3\u0000ŋ(\n[<x9GI\u0006>g";
      j[75] = "c<)r\f\u0013'47gi\u001b#>:U\u000e\u0007Y:.p\u0000\u000fh+~d\bw3;\u007f$\u000bH+o$#i\u001d5m~}V\u0005a6y\u001fYHgh\u007fc\f\u00059<E$\u0004\u00106-$c\u0004\u001eaW";
      j[76] = "P.M9\fbN9\u0003j|(**U`B5\u00126\\l\u0019\u0004H.R?M<T'^d|";
      j[77] = "^E*\u0014\u0019\\\u001d[!\u0010c[gZ+\u000fX\u000eVW \f\u00052\rYqH\u0001\r\u0015\r*Oc";
      j[78] = "\u001e\u0016\u0005D\u000eTA\u0016\bR3w4j/si-\u001e\u0016\u0005D\u000eTA\u0016\bR";
      j[79] = "K\u0004QX}\u0007B\u0001\u001e\u0011\u0018М\"U\fR#\u0000\u001dMX\t$bK\u0004QX}\u0007B\u0001\u001e\u0011\u0018";
      j[80] = " \t#\u0015v:)\u000f/D\rеO\u001f1X66~\u0012:[k\n\u007fOo\u001b7v*\u00021O\rj+M=\u001ek5s\u0012/$";
      j[81] = "-\u000e([s+i\u00066N\u0016%z\n%P\u0016.p\b5\u0006frj\f$6-\"p\n>Wj\"~]D";
      j[82] = ")SZ\u0011&gv\u000b\u0005\u0003\u001cյI\nZ\u001d{z)\nZ\u001cb\u0001";
      j[83] = "\u0014\u0007\u0013\u0016`1\u0015\u0007T\u0010\u0000,@\u001014JC\u001dSUD:?H\u001e\u000b\u0010\u0000";
      j[84] = ">\u0003 7G\u0003$\u0013{;vԦ_\u0011 5HXg\r)9\u0013i";
      j[85] = "y\u0002\u001c6tg:\u001c\u00172\u000eյ@O\u001b=ve/\fF?i";
      j[86] = "\u0005\u001a\u0006\u000155OUR\u001aI5\u001f?\n\f7(\u001c\u0005*\u0011\b)0\u0012\f\u0017/#\u007f\u0002\u0007Pr-@\u001aS\u000buO";
      j[87] = "v\u0011\u0000y0\")I_k\nˠ\u0016\u0016\\{r{lH]-{D";
      j[88] = ".7=mr\u001c/*))N\u001b1 )*6\u000e1$):?gr\"7<.\u0015s\"p:NWtwpk2\u00029)$Qw\f3$/#v\ft\"O";
      j[89] = "9Oc[-\u00000\u0014z^\u0010\u00040\u000fs\u0007|6dL,_/a0\u0018|\thP!Hh\u0001\u0010";
      j[90] = "mKZ\rO/dN\u0015D*Ύ\u0004\u001a\u0007\u0007\u0011(;\u0002S\\\u0016Jn\u001cQ\u0006HuvH\n\u0001* hJP_\u00158<\u0011W=@&>K\t\u0002XreLkWFp?\u0012TO\u0012+8p\u0002\u0006\u001bza\u0015\u000b\u0003T3\u0004";
      j[91] = "UlY\u0006\n[\u0016rR\u0002pƋl!^\r\bY\u0003b\u0003\u000f\u0017";
      j[92] = "6k\u0017&\u001fMrc\t3zRa|?*\u001cDSa\u00177\u001a)h}\u0011{B@jd\u00059z\u0012ag\u00141\u001bUaiCK";
      j[93] = "U\u0002\u000e\u001efE\u0016\u001c\u0005\u001a\u001cҒlO\t\u0015dG\u0003\fT\u0017{";
      j[94] = "$$g\u001e+\u0004-\"kOPѠK8q\u001e3N/awW04!1/\u00142\u000b9et\u0013P\u0004tc*\u0015,Q9=~/0Pv1/Io\b)#\u0015";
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
               var12 = D(706702350616458L, 0L);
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
               var23 = D(706702350616458L, 0L);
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
               var23 = D(706702350616458L, 0L);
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
         if (var8 != 'K' && var8 != 232 && var8 != 221 && var8 != 204) {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'S') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 242) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'K') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 232) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 221) {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_EA4702" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
