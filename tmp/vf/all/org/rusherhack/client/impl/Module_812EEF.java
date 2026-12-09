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
import net.minecraft.class_1656;
import net.minecraft.class_1934;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.player.EventMove;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.render.C_B3684F;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Module_812EEF extends ToggleableModule {
   private final NumberSetting<Double> Л;
   private final NumberSetting<Float> ÿ;
   private final BooleanSetting ĕ;
   private int ҥ;
   private final NumberSetting<Double> ȝ;
   private final NumberSetting<Float> Ѳ;
   private final BooleanSetting Ɖ;
   private final BooleanSetting Ѝ;
   private double Ř;
   private int ǖ;
   private final EnumSetting<Enum_F51D30> ø;
   private static final long a = C_D10D50.a(3813262368002747552L, 321161971634062376L, MethodHandles.lookup().lookupClass()).a(5377902503142L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map i;
   private static final Object[] j = new Object[108];
   private static final String[] k = new String[108];

   public Module_812EEF() {
      long var1 = a ^ 131358868516118L;
      short var10003 = 9337;
      long var10004 = 2927122574065316106L ^ var1;
      String var11 = C_B3684F.ȭ("Vsyxxk");
      short var27 = 8817;
      long var10005 = 6242752009731520257L ^ var1;
      String var28 = C_7B66BF.Ӿ("knT\"AkFg\\rc\\r`DpI");
      var10005 = 4890594175543954204L;
      super(var11, var28, ModuleCategory.MOVEMENT);
      short var37 = 4607;
      long var10006 = 7850344198094849160L ^ var1;
      var10006 = 4889730741425734955L;
      String var38 = C_B3684F.ȭ("]ptz");
      var10006 = 4889565572595377012L;
      this.ø = new EnumSetting<>(var38, Enum_F51D30.NORMAL);
      short var29 = 27265;
      var10005 = 1238571060291370997L ^ var1;
      var10005 = 4882160580058250447L;
      String var30 = C_7B66BF.Ӿ("<enc:552cd6ad>");
      var10006 = 4882638127723857100L;
      Float var41 = 1.0F;
      long var10007 = 4882638127723857100L;
      Float var64 = 0.1F;
      long var10008 = 4882638127723857100L;
      NumberSetting var10002 = new NumberSetting<>(var30, var41, var64, 10.0F);
      var10004 = 4883559509395869797L;
      this.Ѳ = var10002.incremental(0.1);
      var10003 = 12662;
      var10004 = 8401656824806450179L ^ var1;
      var10004 = 4889730741425734955L;
      String var13 = C_B3684F.ȭ("Iumdvs~|L`zu{");
      var10005 = 4882638127723857100L;
      Float var34 = 1.0F;
      var10006 = 4882638127723857100L;
      Float var43 = 0.1F;
      var10007 = 4882638127723857100L;
      NumberSetting var10001 = new NumberSetting<>(var13, var34, var43, 10.0F);
      BooleanSupplier var9 = () -> {
         long var1x = a ^ 73323331891088L;

         try {
            long var4x = -4513037337695767322L;
            var4x = -4512810359505046479L;
            Object var10000x = this.ø.getValue();
            var4x = -4513437865198067214L;
            if (var10000x == Enum_F51D30.NORMAL) {
               int var7x = 2 ^ 3;
               return (boolean)(2 ^ 3);
            }
         } catch (class_151 var3x) {
            long var10001x = -4513361834144078569L;
            throw a(var3x);
         }

         boolean var10002x = true;
         return false;
      };
      long var14 = 4884134440885763916L;
      this.ÿ = var10001.setVisibility(var9);
      int var10 = 2 & 5;
      int var10011 = 434;
      long var10012 = 4403836240638579907L ^ var1;
      var10012 = 4882160580058250447L;
      String var85 = C_7B66BF.Ӿ("<enc:1062f767>");
      int var96 = 2 ^ 3;
      int var10014 = 2 ^ 3;
      long var10013 = 4883426134348657278L;
      this.Ѝ = new BooleanSetting(var85, Boolean.valueOf((boolean)var96));
      var10011 = (short)6153;
      var10012 = 2953146084601695607L ^ var1;
      var10012 = 4889730741425734955L;
      String var87 = C_B3684F.ȭ("RprYyg");
      int var99 = 3 & 5;
      var10014 = 3 & 5;
      var10013 = 4883426134348657278L;
      BooleanSetting var10009 = new BooleanSetting(var87, Boolean.valueOf((boolean)var99));
      int var10010 = 3 >> 1;
      int var100 = 3 >> 1;
      long var88 = 4883925931495013559L;
      this.Ɖ = var10009.setHidden((boolean)var10010);
      short var78 = 30388;
      long var89 = 5726922357078975435L ^ var1;
      long var90 = 4882160580058250447L;
      String var79 = C_7B66BF.Ӿ("<enc:6d9020e6>");
      var10011 = 2 & 5;
      boolean var105 = true;
      var10012 = 4883426134348657278L;
      this.ĕ = new BooleanSetting(var79, Boolean.valueOf((boolean)var10011));
      short var72 = 28394;
      long var80 = 6614206632315616156L ^ var1;
      long var81 = 4889730741425734955L;
      String var73 = C_B3684F.ȭ("L`zu{");
      long var92 = 4889003497893834508L;
      Double var82 = 1.0;
      var10012 = 4889003497893834508L;
      Double var93 = 0.0;
      var10013 = 4889003497893834508L;
      NumberSetting var68 = new NumberSetting<>(var73, var82, var93, 2.0);
      long var74 = 4883559509395869797L;
      this.Л = var68.incremental(0.05);
      short var69 = 32637;
      long var75 = 4510184142192667151L ^ var1;
      long var76 = 4882160580058250447L;
      String var70 = C_7B66BF.Ӿ("<enc:4a3d0660>");
      long var83 = 4889003497893834508L;
      Double var77 = 2.0;
      long var94 = 4889003497893834508L;
      Double var84 = 1.0;
      var10012 = 4889003497893834508L;
      NumberSetting var66 = new NumberSetting<>(var70, var77, var84, 10.0);
      var10008 = 4883559509395869797L;
      this.ȝ = var66.incremental(0.1);
      var10005 = 4883016417594088119L;
      this.Ř = 0.0;
      boolean var35 = true;
      long var15 = 4882318550372859719L;
      this.ǖ = var10;
      long var4 = 4885626561681690500L;
      BooleanSetting var10000 = this.ĕ;
      int var16 = 1;
      Setting[] var5 = new Setting[2];
      var16 = (boolean)1;
      var16 = 3 ^ 3;
      boolean var45 = true;
      var10005 = 4889330445559652988L;
      var5[var16] = this.Л;
      var16 = 2 ^ 3;
      int var47 = 2 ^ 3;
      var10005 = 4883650256323348285L;
      var5[var16] = this.ȝ;
      e<"Ê">(var10000, var5, 4890497267803785091L, var1);
      long var6 = 4882093427427945743L;
      var10000 = this.Ѝ;
      var16 = 5 >> 2;
      Setting[] var7 = new Setting[5 >> 2];
      int var21 = 1;
      var21 = 3 >> 2;
      boolean var49 = true;
      var10005 = 4881904133431669590L;
      var7[var21] = this.Ɖ;
      e<"Ê">(var10000, var7, 4890497267803785091L, var1);
      int var23 = 1;
      Setting[] var8 = new Setting[5];
      var23 = (boolean)1;
      var23 = 3 >> 2;
      boolean var51 = true;
      var10005 = 4888742763908380256L;
      var8[var23] = this.ø;
      var23 = 2 ^ 3;
      int var53 = 2 ^ 3;
      var10005 = 4882869440111246672L;
      var8[var23] = this.Ѳ;
      boolean var55 = true;
      var10005 = 4885527912691491218L;
      var8[2] = this.ÿ;
      boolean var57 = true;
      var10005 = 4882093427427945743L;
      var8[3] = this.Ѝ;
      boolean var59 = true;
      var10005 = 4885626561681690500L;
      var8[4] = this.ĕ;
      e<"Ê">(this, var8, 4882775328344540040L, var1);
   }

   private double Ɣ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_812EEF.a J
      // 003: ldc2_w 75884922001013
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w -5138849198173987226
      // 00b: lload 1
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 011: astore 3
      // 012: aload 0
      // 013: ldc2_w -5142209665893447627
      // 016: lload 1
      // 017: pop2
      // 018: pop2
      // 019: getfield org/rusherhack/client/impl/Module_812EEF.Ɖ Lorg/rusherhack/core/setting/BooleanSetting;
      // 01c: ldc2_w -5135720643542069804
      // 01f: lload 1
      // 020: pop2
      // 021: pop2
      // 022: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 025: checkcast java/lang/Boolean
      // 028: ldc2_w -5135363189473316636
      // 02b: lload 1
      // 02c: pop2
      // 02d: pop2
      // 02e: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 031: aload 3
      // 032: ifnull 0fc
      // 035: ifeq 0dc
      // 038: goto 048
      // 03b: ldc2_w -5136259749112832782
      // 03e: lload 1
      // 03f: pop2
      // 040: pop2
      // 041: checkcast net/minecraft/class_151
      // 044: invokestatic org/rusherhack/client/impl/Module_812EEF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 047: athrow
      // 048: ldc2_w -5138749280029262872
      // 04b: lload 1
      // 04c: pop2
      // 04d: pop2
      // 04e: invokestatic org/rusherhack/client/api/utils/PlayerUtils.getInput ()Lorg/rusherhack/client/api/utils/objects/PlayerInput;
      // 051: ldc2_w -5141613905339450511
      // 054: lload 1
      // 055: pop2
      // 056: pop2
      // 057: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput.hasHorizontalInput ()Z
      // 05a: aload 3
      // 05b: ifnull 0fc
      // 05e: goto 06e
      // 061: ldc2_w -5136259749112832782
      // 064: lload 1
      // 065: pop2
      // 066: pop2
      // 067: checkcast net/minecraft/class_151
      // 06a: invokestatic org/rusherhack/client/impl/Module_812EEF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 06d: athrow
      // 06e: ifne 0dc
      // 071: goto 081
      // 074: ldc2_w -5136259749112832782
      // 077: lload 1
      // 078: pop2
      // 079: pop2
      // 07a: checkcast net/minecraft/class_151
      // 07d: invokestatic org/rusherhack/client/impl/Module_812EEF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 080: athrow
      // 081: aload 0
      // 082: ldc2_w -5142731763713071877
      // 085: lload 1
      // 086: pop2
      // 087: pop2
      // 088: getfield org/rusherhack/client/impl/Module_812EEF.ҥ I
      // 08b: lookupswitch 79 2 0 38 1 75
      // 0a4: ldc2_w -5136259749112832782
      // 0a7: lload 1
      // 0a8: pop2
      // 0a9: pop2
      // 0aa: checkcast net/minecraft/class_151
      // 0ad: invokestatic org/rusherhack/client/impl/Module_812EEF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b0: athrow
      // 0b1: ldc2_w -0.04
      // 0b4: goto 0c4
      // 0b7: ldc2_w -5136259749112832782
      // 0ba: lload 1
      // 0bb: pop2
      // 0bc: pop2
      // 0bd: checkcast net/minecraft/class_151
      // 0c0: invokestatic org/rusherhack/client/impl/Module_812EEF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c3: athrow
      // 0c4: bipush 0
      // 0c5: ifne 0c4
      // 0c8: dreturn
      // 0c9: ldc2_w -5136259749112832782
      // 0cc: lload 1
      // 0cd: pop2
      // 0ce: pop2
      // 0cf: checkcast net/minecraft/class_151
      // 0d2: invokestatic org/rusherhack/client/impl/Module_812EEF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d5: athrow
      // 0d6: ldc2_w 0.04
      // 0d9: dreturn
      // 0da: dconst_0
      // 0db: dreturn
      // 0dc: ldc2_w -5139709649759791202
      // 0df: lload 1
      // 0e0: pop2
      // 0e1: pop2
      // 0e2: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0e5: ldc2_w -5142388531860202730
      // 0e8: lload 1
      // 0e9: pop2
      // 0ea: pop2
      // 0eb: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0ee: ldc2_w -5141116900136091071
      // 0f1: lload 1
      // 0f2: pop2
      // 0f3: pop2
      // 0f4: getfield net/minecraft/class_1297.field_6012 I
      // 0f7: bipush 2
      // 0f8: bipush 1
      // 0f9: dup
      // 0fa: pop2
      // 0fb: irem
      // 0fc: ifne 110
      // 0ff: ldc2_w 0.04
      // 102: dreturn
      // 103: ldc2_w -5136259749112832782
      // 106: lload 1
      // 107: pop2
      // 108: pop2
      // 109: checkcast net/minecraft/class_151
      // 10c: invokestatic org/rusherhack/client/impl/Module_812EEF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 10f: athrow
      // 110: ldc2_w -0.04
      // 113: dreturn
   }

   @Override
   public String getMetadata() {
      long var1 = a ^ 122304505663147L;
      long var10001 = 2334366402475611613L;
      var10001 = 2340809697003124473L;
      return this.ø.getDisplayValue();
   }

   @Subscribe
   private void п(EventMove param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_812EEF.a J
      // 003: ldc2_w 105556379617581
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -6343593969043455682
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 011: astore 4
      // 013: aload 0
      // 014: astore 5
      // 016: ldc2_w -6342972524111983643
      // 019: lload 2
      // 01a: pop2
      // 01b: pop2
      // 01c: getstatic org/rusherhack/client/impl/C_C80E8A.ˁ Lorg/rusherhack/client/impl/C_3EA4D3;
      // 01f: ldc2_w -6342806447717537869
      // 022: lload 2
      // 023: pop2
      // 024: pop2
      // 025: invokeinterface org/rusherhack/client/impl/C_3EA4D3.ʦ ()Z 1
      // 02a: aload 4
      // 02c: ifnull 05d
      // 02f: ifne 060
      // 032: goto 042
      // 035: ldc2_w -6349947947539692630
      // 038: lload 2
      // 039: pop2
      // 03a: pop2
      // 03b: checkcast net/minecraft/class_151
      // 03e: invokestatic org/rusherhack/client/impl/Module_812EEF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 041: athrow
      // 042: aload 5
      // 044: ldc2_w -6342636582520562820
      // 047: lload 2
      // 048: pop2
      // 049: pop2
      // 04a: getfield org/rusherhack/client/impl/Module_812EEF.ǖ I
      // 04d: goto 05d
      // 050: ldc2_w -6349947947539692630
      // 053: lload 2
      // 054: pop2
      // 055: pop2
      // 056: checkcast net/minecraft/class_151
      // 059: invokestatic org/rusherhack/client/impl/Module_812EEF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 05c: athrow
      // 05d: ifle 061
      // 060: return
      // 061: ldc2_w -6343500648035867472
      // 064: lload 2
      // 065: pop2
      // 066: pop2
      // 067: invokestatic org/rusherhack/client/api/utils/PlayerUtils.getInput ()Lorg/rusherhack/client/api/utils/objects/PlayerInput;
      // 06a: astore 0
      // 06b: aload 5
      // 06d: dup
      // 06e: ldc2_w -6343187472293291669
      // 071: lload 2
      // 072: pop2
      // 073: pop2
      // 074: getfield org/rusherhack/client/impl/Module_812EEF.Ѳ Lorg/rusherhack/core/setting/NumberSetting;
      // 077: ldc2_w -6349402245324615028
      // 07a: lload 2
      // 07b: pop2
      // 07c: pop2
      // 07d: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 080: checkcast java/lang/Float
      // 083: ldc2_w -6342046218712553728
      // 086: lload 2
      // 087: pop2
      // 088: pop2
      // 089: invokevirtual java/lang/Float.floatValue ()F
      // 08c: f2d
      // 08d: ldc2_w -6349788219668976313
      // 090: lload 2
      // 091: pop2
      // 092: pop2
      // 093: invokevirtual org/rusherhack/client/impl/Module_812EEF.Ś (D)D
      // 096: dstore 6
      // 098: aload 5
      // 09a: ldc2_w -6349131144474799525
      // 09d: lload 2
      // 09e: pop2
      // 09f: pop2
      // 0a0: getfield org/rusherhack/client/impl/Module_812EEF.ø Lorg/rusherhack/core/setting/EnumSetting;
      // 0a3: ldc2_w -6349402245324615028
      // 0a6: lload 2
      // 0a7: pop2
      // 0a8: pop2
      // 0a9: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0ac: checkcast org/rusherhack/client/impl/Enum_F51D30
      // 0af: ldc2_w -6349896358712127301
      // 0b2: lload 2
      // 0b3: pop2
      // 0b4: pop2
      // 0b5: invokevirtual java/lang/Enum.ordinal ()I
      // 0b8: lookupswitch 400 2 0 28 1 326
      // 0d4: bipush 0
      // 0d5: goto 0e5
      // 0d8: ldc2_w -6349947947539692630
      // 0db: lload 2
      // 0dc: pop2
      // 0dd: pop2
      // 0de: checkcast net/minecraft/class_151
      // 0e1: invokestatic org/rusherhack/client/impl/Module_812EEF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e4: athrow
      // 0e5: bipush 0
      // 0e6: ifne 0e5
      // 0e9: bipush 1
      // 0ea: aload 4
      // 0ec: ifnull 0e6
      // 0ef: dup
      // 0f0: pop2
      // 0f1: istore 8
      // 0f3: aload 0
      // 0f4: ldc2_w -6349603123987252837
      // 0f7: lload 2
      // 0f8: pop2
      // 0f9: pop2
      // 0fa: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput.jumping ()Z
      // 0fd: aload 4
      // 0ff: ifnull 122
      // 102: ifeq 118
      // 105: goto 115
      // 108: ldc2_w -6349947947539692630
      // 10b: lload 2
      // 10c: pop2
      // 10d: pop2
      // 10e: checkcast net/minecraft/class_151
      // 111: invokestatic org/rusherhack/client/impl/Module_812EEF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 114: athrow
      // 115: iinc 8 1
      // 118: aload 0
      // 119: ldc2_w -6341666392526786634
      // 11c: lload 2
      // 11d: pop2
      // 11e: pop2
      // 11f: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput.sneaking ()Z
      // 122: aload 4
      // 124: ifnull 13f
      // 127: ifeq 13d
      // 12a: goto 13a
      // 12d: ldc2_w -6349947947539692630
      // 130: lload 2
      // 131: pop2
      // 132: pop2
      // 133: checkcast net/minecraft/class_151
      // 136: invokestatic org/rusherhack/client/impl/Module_812EEF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 139: athrow
      // 13a: iinc 8 -1
      // 13d: iload 8
      // 13f: aload 4
      // 141: ifnull 187
      // 144: ifne 18a
      // 147: goto 157
      // 14a: ldc2_w -6349947947539692630
      // 14d: lload 2
      // 14e: pop2
      // 14f: pop2
      // 150: checkcast net/minecraft/class_151
      // 153: invokestatic org/rusherhack/client/impl/Module_812EEF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 156: athrow
      // 157: aload 5
      // 159: ldc2_w -6342271813050152652
      // 15c: lload 2
      // 15d: pop2
      // 15e: pop2
      // 15f: getfield org/rusherhack/client/impl/Module_812EEF.Ѝ Lorg/rusherhack/core/setting/BooleanSetting;
      // 162: ldc2_w -6349402245324615028
      // 165: lload 2
      // 166: pop2
      // 167: pop2
      // 168: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 16b: checkcast java/lang/Boolean
      // 16e: ldc2_w -6349051384108650564
      // 171: lload 2
      // 172: pop2
      // 173: pop2
      // 174: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 177: goto 187
      // 17a: ldc2_w -6349947947539692630
      // 17d: lload 2
      // 17e: pop2
      // 17f: pop2
      // 180: checkcast net/minecraft/class_151
      // 183: invokestatic org/rusherhack/client/impl/Module_812EEF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 186: athrow
      // 187: ifne 1c9
      // 18a: aload 1
      // 18b: iload 8
      // 18d: i2f
      // 18e: aload 5
      // 190: ldc2_w -6343330279523121751
      // 193: lload 2
      // 194: pop2
      // 195: pop2
      // 196: getfield org/rusherhack/client/impl/Module_812EEF.ÿ Lorg/rusherhack/core/setting/NumberSetting;
      // 199: ldc2_w -6349402245324615028
      // 19c: lload 2
      // 19d: pop2
      // 19e: pop2
      // 19f: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1a2: checkcast java/lang/Float
      // 1a5: ldc2_w -6342046218712553728
      // 1a8: lload 2
      // 1a9: pop2
      // 1aa: pop2
      // 1ab: invokevirtual java/lang/Float.floatValue ()F
      // 1ae: fmul
      // 1af: f2d
      // 1b0: ldc2_w -6349521553883207929
      // 1b3: lload 2
      // 1b4: pop2
      // 1b5: pop2
      // 1b6: invokevirtual org/rusherhack/client/api/events/player/EventMove.setY (D)V
      // 1b9: goto 1c9
      // 1bc: ldc2_w -6349947947539692630
      // 1bf: lload 2
      // 1c0: pop2
      // 1c1: pop2
      // 1c2: checkcast net/minecraft/class_151
      // 1c5: invokestatic org/rusherhack/client/impl/Module_812EEF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1c8: athrow
      // 1c9: dload 6
      // 1cb: ldc2_w -6341220261508340451
      // 1ce: lload 2
      // 1cf: pop2
      // 1d0: pop2
      // 1d1: invokestatic org/rusherhack/client/api/utils/PlayerUtils.getDirectionalSpeed (D)[D
      // 1d4: astore 0
      // 1d5: aload 5
      // 1d7: aload 0
      // 1d8: bipush 5
      // 1d9: bipush 2
      // 1da: ishr
      // 1db: aload 1
      // 1dc: dup_x2
      // 1dd: aload 0
      // 1de: bipush 3
      // 1df: bipush 2
      // 1e0: ishr
      // 1e1: bipush 1
      // 1e2: dup
      // 1e3: pop2
      // 1e4: daload
      // 1e5: ldc2_w -6343606092101602404
      // 1e8: lload 2
      // 1e9: pop2
      // 1ea: pop2
      // 1eb: invokevirtual org/rusherhack/client/api/events/player/EventMove.setX (D)V
      // 1ee: bipush 1
      // 1ef: dup
      // 1f0: pop2
      // 1f1: daload
      // 1f2: ldc2_w -6341141712642115783
      // 1f5: lload 2
      // 1f6: pop2
      // 1f7: pop2
      // 1f8: invokevirtual org/rusherhack/client/api/events/player/EventMove.setZ (D)V
      // 1fb: goto 24a
      // 1fe: ldc2_w -6344392878085076794
      // 201: lload 2
      // 202: pop2
      // 203: pop2
      // 204: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 207: ldc2_w -6342557131618843570
      // 20a: lload 2
      // 20b: pop2
      // 20c: pop2
      // 20d: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 210: ldc2_w -6344293199701882700
      // 213: lload 2
      // 214: pop2
      // 215: pop2
      // 216: invokevirtual net/minecraft/class_1657.method_31549 ()Lnet/minecraft/class_1656;
      // 219: dup
      // 21a: astore 8
      // 21c: dup
      // 21d: bipush 3
      // 21e: bipush 1
      // 21f: ishr
      // 220: dup
      // 221: dup
      // 222: pop2
      // 223: dup_x1
      // 224: ldc2_w -6342373312907020568
      // 227: lload 2
      // 228: pop2
      // 229: pop2
      // 22a: putfield net/minecraft/class_1656.field_7479 Z
      // 22d: ldc2_w -6343443402744444480
      // 230: lload 2
      // 231: pop2
      // 232: pop2
      // 233: putfield net/minecraft/class_1656.field_7478 Z
      // 236: aload 8
      // 238: ldc2_w 0.05000000074505806
      // 23b: dload 6
      // 23d: dmul
      // 23e: d2f
      // 23f: ldc2_w -6341441378856266800
      // 242: lload 2
      // 243: pop2
      // 244: pop2
      // 245: invokevirtual net/minecraft/class_1656.method_7248 (F)V
      // 248: aload 5
      // 24a: ldc2_w -6342271813050152652
      // 24d: lload 2
      // 24e: pop2
      // 24f: pop2
      // 250: getfield org/rusherhack/client/impl/Module_812EEF.Ѝ Lorg/rusherhack/core/setting/BooleanSetting;
      // 253: ldc2_w -6349402245324615028
      // 256: lload 2
      // 257: pop2
      // 258: pop2
      // 259: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 25c: checkcast java/lang/Boolean
      // 25f: ldc2_w -6349051384108650564
      // 262: lload 2
      // 263: pop2
      // 264: pop2
      // 265: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 268: aload 4
      // 26a: ifnull 2ab
      // 26d: ifeq 36c
      // 270: goto 280
      // 273: ldc2_w -6349947947539692630
      // 276: lload 2
      // 277: pop2
      // 278: pop2
      // 279: checkcast net/minecraft/class_151
      // 27c: invokestatic org/rusherhack/client/impl/Module_812EEF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 27f: athrow
      // 280: ldc2_w -6344392878085076794
      // 283: lload 2
      // 284: pop2
      // 285: pop2
      // 286: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 289: ldc2_w -6342557131618843570
      // 28c: lload 2
      // 28d: pop2
      // 28e: pop2
      // 28f: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 292: ldc2_w -6349252444568376453
      // 295: lload 2
      // 296: pop2
      // 297: pop2
      // 298: invokevirtual net/minecraft/class_1297.method_24828 ()Z
      // 29b: goto 2ab
      // 29e: ldc2_w -6349947947539692630
      // 2a1: lload 2
      // 2a2: pop2
      // 2a3: pop2
      // 2a4: checkcast net/minecraft/class_151
      // 2a7: invokestatic org/rusherhack/client/impl/Module_812EEF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2aa: athrow
      // 2ab: aload 4
      // 2ad: ifnull 2ff
      // 2b0: ifne 36c
      // 2b3: goto 2c3
      // 2b6: ldc2_w -6349947947539692630
      // 2b9: lload 2
      // 2ba: pop2
      // 2bb: pop2
      // 2bc: checkcast net/minecraft/class_151
      // 2bf: invokestatic org/rusherhack/client/impl/Module_812EEF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2c2: athrow
      // 2c3: ldc2_w -6344392878085076794
      // 2c6: lload 2
      // 2c7: pop2
      // 2c8: pop2
      // 2c9: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2cc: ldc2_w -6342557131618843570
      // 2cf: lload 2
      // 2d0: pop2
      // 2d1: pop2
      // 2d2: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 2d5: ldc2_w -6341296494364943079
      // 2d8: lload 2
      // 2d9: pop2
      // 2da: pop2
      // 2db: getfield net/minecraft/class_1297.field_6012 I
      // 2de: sipush 17260
      // 2e1: ldc2_w 8923494014592296277
      // 2e4: lload 2
      // 2e5: lxor
      // 2e6: invokedynamic i (IJ)I bsm=org/rusherhack/client/impl/Module_812EEF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2eb: bipush 1
      // 2ec: dup
      // 2ed: pop2
      // 2ee: irem
      // 2ef: goto 2ff
      // 2f2: ldc2_w -6349947947539692630
      // 2f5: lload 2
      // 2f6: pop2
      // 2f7: pop2
      // 2f8: checkcast net/minecraft/class_151
      // 2fb: invokestatic org/rusherhack/client/impl/Module_812EEF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2fe: athrow
      // 2ff: aload 4
      // 301: ifnull 35c
      // 304: ifne 36c
      // 307: goto 317
      // 30a: ldc2_w -6349947947539692630
      // 30d: lload 2
      // 30e: pop2
      // 30f: pop2
      // 310: checkcast net/minecraft/class_151
      // 313: invokestatic org/rusherhack/client/impl/Module_812EEF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 316: athrow
      // 317: aload 1
      // 318: aload 4
      // 31a: ifnull 360
      // 31d: goto 32d
      // 320: ldc2_w -6349947947539692630
      // 323: lload 2
      // 324: pop2
      // 325: pop2
      // 326: checkcast net/minecraft/class_151
      // 329: invokestatic org/rusherhack/client/impl/Module_812EEF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 32c: athrow
      // 32d: ldc2_w -6344370207156282862
      // 330: lload 2
      // 331: pop2
      // 332: pop2
      // 333: invokevirtual org/rusherhack/client/api/events/player/EventMove.getY ()D
      // 336: dconst_0
      // 337: aload 5
      // 339: ldc2_w -6343780660816375130
      // 33c: lload 2
      // 33d: pop2
      // 33e: pop2
      // 33f: invokevirtual org/rusherhack/client/impl/Module_812EEF.Ɣ ()D
      // 342: ldc2_w -6342515416598305076
      // 345: lload 2
      // 346: pop2
      // 347: pop2
      // 348: invokestatic java/lang/Math.max (DD)D
      // 34b: dcmpl
      // 34c: goto 35c
      // 34f: ldc2_w -6349947947539692630
      // 352: lload 2
      // 353: pop2
      // 354: pop2
      // 355: checkcast net/minecraft/class_151
      // 358: invokestatic org/rusherhack/client/impl/Module_812EEF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 35b: athrow
      // 35c: ifle 36c
      // 35f: aload 1
      // 360: ldc2_w -0.04
      // 363: ldc2_w -6349521553883207929
      // 366: lload 2
      // 367: pop2
      // 368: pop2
      // 369: invokevirtual org/rusherhack/client/api/events/player/EventMove.setY (D)V
      // 36c: return
   }

   @Subscribe(
      stage = Stage.POST,
      priority = -100
   )
   private void Ȓ(EventPacket$Receive param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_812EEF.a J
      // 03: ldc2_w 106618846818084
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -4468127054467586249
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 11: astore 4
      // 13: aload 0
      // 14: astore 5
      // 16: aload 1
      // 17: ldc2_w -4473326630291281642
      // 1a: lload 2
      // 1b: pop2
      // 1c: pop2
      // 1d: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 20: dup
      // 21: astore 0
      // 22: instanceof net/minecraft/class_2743
      // 25: aload 4
      // 27: ifnull 5a
      // 2a: ifeq d9
      // 2d: goto 3d
      // 30: ldc2_w -4473918290236643933
      // 33: lload 2
      // 34: pop2
      // 35: pop2
      // 36: checkcast net/minecraft/class_151
      // 39: invokestatic org/rusherhack/client/impl/Module_812EEF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3c: athrow
      // 3d: aload 0
      // 3e: checkcast net/minecraft/class_2743
      // 41: ldc2_w -4470781112349497359
      // 44: lload 2
      // 45: pop2
      // 46: pop2
      // 47: invokevirtual net/minecraft/class_2743.method_11818 ()I
      // 4a: goto 5a
      // 4d: ldc2_w -4473918290236643933
      // 50: lload 2
      // 51: pop2
      // 52: pop2
      // 53: checkcast net/minecraft/class_151
      // 56: invokestatic org/rusherhack/client/impl/Module_812EEF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 59: athrow
      // 5a: aload 4
      // 5c: ifnull a7
      // 5f: ldc2_w -4468361712159428913
      // 62: lload 2
      // 63: pop2
      // 64: pop2
      // 65: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 68: ldc2_w -4471030872065023417
      // 6b: lload 2
      // 6c: pop2
      // 6d: pop2
      // 6e: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 71: ldc2_w -4473158424886270799
      // 74: lload 2
      // 75: pop2
      // 76: pop2
      // 77: invokevirtual net/minecraft/class_1297.method_5628 ()I
      // 7a: if_icmpne d9
      // 7d: goto 8d
      // 80: ldc2_w -4473918290236643933
      // 83: lload 2
      // 84: pop2
      // 85: pop2
      // 86: checkcast net/minecraft/class_151
      // 89: invokestatic org/rusherhack/client/impl/Module_812EEF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 8c: athrow
      // 8d: aload 1
      // 8e: ldc2_w -4470594239283551023
      // 91: lload 2
      // 92: pop2
      // 93: pop2
      // 94: invokevirtual org/rusherhack/core/event/type/EventCancellable.isCancelled ()Z
      // 97: goto a7
      // 9a: ldc2_w -4473918290236643933
      // 9d: lload 2
      // 9e: pop2
      // 9f: pop2
      // a0: checkcast net/minecraft/class_151
      // a3: invokestatic org/rusherhack/client/impl/Module_812EEF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // a6: athrow
      // a7: aload 4
      // a9: ifnull c0
      // ac: ifne d9
      // af: goto bf
      // b2: ldc2_w -4473918290236643933
      // b5: lload 2
      // b6: pop2
      // b7: pop2
      // b8: checkcast net/minecraft/class_151
      // bb: invokestatic org/rusherhack/client/impl/Module_812EEF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // be: athrow
      // bf: bipush 4
      // c0: aload 5
      // c2: dup_x1
      // c3: dconst_0
      // c4: ldc2_w -4471544400818268027
      // c7: lload 2
      // c8: pop2
      // c9: pop2
      // ca: putfield org/rusherhack/client/impl/Module_812EEF.Ř D
      // cd: bipush 1
      // ce: dup
      // cf: pop2
      // d0: ldc2_w -4471109767849722507
      // d3: lload 2
      // d4: pop2
      // d5: pop2
      // d6: putfield org/rusherhack/client/impl/Module_812EEF.ǖ I
      // d9: return
   }

   private double Ś(double param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_812EEF.a J
      // 003: ldc2_w 110737678362358
      // 006: lxor
      // 007: lstore 3
      // 008: ldc2_w 588848205821865701
      // 00b: lload 3
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 011: dload 1
      // 012: dstore 6
      // 014: astore 5
      // 016: aload 0
      // 017: aload 5
      // 019: ifnull 12b
      // 01c: ldc2_w 589171889529242724
      // 01f: lload 3
      // 020: pop2
      // 021: pop2
      // 022: getfield org/rusherhack/client/impl/Module_812EEF.ĕ Lorg/rusherhack/core/setting/BooleanSetting;
      // 025: ldc2_w 592611460251811159
      // 028: lload 3
      // 029: pop2
      // 02a: pop2
      // 02b: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 02e: checkcast java/lang/Boolean
      // 031: ldc2_w 592407864823890023
      // 034: lload 3
      // 035: pop2
      // 036: pop2
      // 037: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 03a: ifeq 12a
      // 03d: goto 04d
      // 040: ldc2_w 593198943858633841
      // 043: lload 3
      // 044: pop2
      // 045: pop2
      // 046: checkcast net/minecraft/class_151
      // 049: invokestatic org/rusherhack/client/impl/Module_812EEF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 04c: athrow
      // 04d: aload 0
      // 04e: ldc2_w 586565540019032407
      // 051: lload 3
      // 052: pop2
      // 053: pop2
      // 054: getfield org/rusherhack/client/impl/Module_812EEF.Ř D
      // 057: dload 1
      // 058: dcmpl
      // 059: aload 5
      // 05b: ifnull 09e
      // 05e: goto 06e
      // 061: ldc2_w 593198943858633841
      // 064: lload 3
      // 065: pop2
      // 066: pop2
      // 067: checkcast net/minecraft/class_151
      // 06a: invokestatic org/rusherhack/client/impl/Module_812EEF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 06d: athrow
      // 06e: ifle 08c
      // 071: goto 081
      // 074: ldc2_w 593198943858633841
      // 077: lload 3
      // 078: pop2
      // 079: pop2
      // 07a: checkcast net/minecraft/class_151
      // 07d: invokestatic org/rusherhack/client/impl/Module_812EEF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 080: athrow
      // 081: aload 0
      // 082: ldc2_w 586565540019032407
      // 085: lload 3
      // 086: pop2
      // 087: pop2
      // 088: getfield org/rusherhack/client/impl/Module_812EEF.Ř D
      // 08b: dstore 1
      // 08c: ldc2_w 588950597800364907
      // 08f: lload 3
      // 090: pop2
      // 091: pop2
      // 092: invokestatic org/rusherhack/client/api/utils/PlayerUtils.getInput ()Lorg/rusherhack/client/api/utils/objects/PlayerInput;
      // 095: ldc2_w 587280867087535090
      // 098: lload 3
      // 099: pop2
      // 09a: pop2
      // 09b: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput.hasHorizontalInput ()Z
      // 09e: ifeq 0cb
      // 0a1: dload 1
      // 0a2: aload 0
      // 0a3: ldc2_w 592918164709091740
      // 0a6: lload 3
      // 0a7: pop2
      // 0a8: pop2
      // 0a9: getfield org/rusherhack/client/impl/Module_812EEF.Л Lorg/rusherhack/core/setting/NumberSetting;
      // 0ac: ldc2_w 592611460251811159
      // 0af: lload 3
      // 0b0: pop2
      // 0b1: pop2
      // 0b2: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0b5: checkcast java/lang/Double
      // 0b8: ldc2_w 592451253029430948
      // 0bb: lload 3
      // 0bc: pop2
      // 0bd: pop2
      // 0be: invokevirtual java/lang/Double.doubleValue ()D
      // 0c1: ldc2_w 20.0
      // 0c4: ddiv
      // 0c5: dadd
      // 0c6: dup2
      // 0c7: dstore 1
      // 0c8: goto 0da
      // 0cb: aload 0
      // 0cc: dload 6
      // 0ce: ldc2_w 586565540019032407
      // 0d1: lload 3
      // 0d2: pop2
      // 0d3: pop2
      // 0d4: putfield org/rusherhack/client/impl/Module_812EEF.Ř D
      // 0d7: dload 6
      // 0d9: dreturn
      // 0da: aload 0
      // 0db: ldc2_w 587198341506354397
      // 0de: lload 3
      // 0df: pop2
      // 0e0: pop2
      // 0e1: getfield org/rusherhack/client/impl/Module_812EEF.ȝ Lorg/rusherhack/core/setting/NumberSetting;
      // 0e4: ldc2_w 592611460251811159
      // 0e7: lload 3
      // 0e8: pop2
      // 0e9: pop2
      // 0ea: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0ed: checkcast java/lang/Double
      // 0f0: ldc2_w 592451253029430948
      // 0f3: lload 3
      // 0f4: pop2
      // 0f5: pop2
      // 0f6: invokevirtual java/lang/Double.doubleValue ()D
      // 0f9: dcmpl
      // 0fa: ifle 11d
      // 0fd: aload 0
      // 0fe: ldc2_w 587198341506354397
      // 101: lload 3
      // 102: pop2
      // 103: pop2
      // 104: getfield org/rusherhack/client/impl/Module_812EEF.ȝ Lorg/rusherhack/core/setting/NumberSetting;
      // 107: ldc2_w 592611460251811159
      // 10a: lload 3
      // 10b: pop2
      // 10c: pop2
      // 10d: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 110: checkcast java/lang/Double
      // 113: ldc2_w 592451253029430948
      // 116: lload 3
      // 117: pop2
      // 118: pop2
      // 119: invokevirtual java/lang/Double.doubleValue ()D
      // 11c: dstore 1
      // 11d: aload 0
      // 11e: dload 1
      // 11f: ldc2_w 586565540019032407
      // 122: lload 3
      // 123: pop2
      // 124: pop2
      // 125: putfield org/rusherhack/client/impl/Module_812EEF.Ř D
      // 128: dload 1
      // 129: dreturn
      // 12a: aload 0
      // 12b: dload 6
      // 12d: ldc2_w 586565540019032407
      // 130: lload 3
      // 131: pop2
      // 132: pop2
      // 133: putfield org/rusherhack/client/impl/Module_812EEF.Ř D
      // 136: dload 1
      // 137: dreturn
   }

   @Override
   public void onDisable() {
      long var1 = a ^ 79715286624409L;
      long var10000 = -4160430615406075766L;
      Setting[] var3 = Module_C7F15E.Ã();

      label22: {
         try {
            var10000 = -4161298797916460686L;
            long var13 = -4157212351954131462L;
            var8 = Globals.mc.field_1724;
            if (var3 == null) {
               break label22;
            }

            if (Globals.mc.field_1724 == null) {
               return;
            }
         } catch (class_151 var5) {
            long var10001 = -4155595964272844258L;
            throw a(var5);
         }

         int var10003 = 5 >> 3;
         boolean var10005 = true;
         long var10004 = -4157309389715031352L;
         this.ǖ = var10003;
         long var10002 = -4157860279451551521L;
         var10002 = -4155049164787502280L;
         Float var14 = this.Ѳ.getValue();
         var10002 = -4158882871138711884L;
         double var15 = (double)var14.floatValue();
         var10002 = -4157725743301976264L;
         this.Ř = var15;
         var10000 = -4161298797916460686L;
         long var16 = -4157212351954131462L;
         var8 = Globals.mc.field_1724;
      }

      long var17 = -4161147444592989952L;
      class_1656 var6 = var8.method_31549();
      var10000 = -4161298797916460686L;
      var17 = -4154832421733479106L;
      var17 = -4160586786140313458L;
      class_1934 var11 = Globals.mc.field_1761.method_2920();
      long var24 = -4161080462021186178L;
      var11.method_8382(var6);
      var24 = -4158365985795313052L;
      var6.method_7248(0.05F);
      var10000 = -4161298797916460686L;
      var17 = -4157212351954131462L;
      long var26 = -4157948458031592247L;
      Globals.mc.field_1724.method_18800(0.0, 0.0, 0.0);
   }

   @Subscribe
   private void ŗ(EventUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_812EEF.a J
      // 003: ldc2_w 50270731913091
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 2979495492498902928
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: ldc2_w 2978974614222439755
      // 01a: lload 2
      // 01b: pop2
      // 01c: pop2
      // 01d: getstatic org/rusherhack/client/impl/C_C80E8A.ˁ Lorg/rusherhack/client/impl/C_3EA4D3;
      // 020: ldc2_w 2979024073111218461
      // 023: lload 2
      // 024: pop2
      // 025: pop2
      // 026: invokeinterface org/rusherhack/client/impl/C_3EA4D3.ʦ ()Z 1
      // 02b: aload 4
      // 02d: ifnull 074
      // 030: ifeq 06a
      // 033: goto 043
      // 036: ldc2_w 2976384867248475396
      // 039: lload 2
      // 03a: pop2
      // 03b: pop2
      // 03c: checkcast net/minecraft/class_151
      // 03f: invokestatic org/rusherhack/client/impl/Module_812EEF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 042: athrow
      // 043: bipush 4
      // 044: aload 1
      // 045: dup_x1
      // 046: dconst_0
      // 047: ldc2_w 2978760960421195810
      // 04a: lload 2
      // 04b: pop2
      // 04c: pop2
      // 04d: putfield org/rusherhack/client/impl/Module_812EEF.Ř D
      // 050: bipush 1
      // 051: dup
      // 052: pop2
      // 053: ldc2_w 2978040551064622546
      // 056: lload 2
      // 057: pop2
      // 058: pop2
      // 059: putfield org/rusherhack/client/impl/Module_812EEF.ǖ I
      // 05c: return
      // 05d: ldc2_w 2976384867248475396
      // 060: lload 2
      // 061: pop2
      // 062: pop2
      // 063: checkcast net/minecraft/class_151
      // 066: invokestatic org/rusherhack/client/impl/Module_812EEF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 069: athrow
      // 06a: aload 1
      // 06b: ldc2_w 2978040551064622546
      // 06e: lload 2
      // 06f: pop2
      // 070: pop2
      // 071: getfield org/rusherhack/client/impl/Module_812EEF.ǖ I
      // 074: aload 4
      // 076: ifnull 0d4
      // 079: ifle 0b5
      // 07c: goto 08c
      // 07f: ldc2_w 2976384867248475396
      // 082: lload 2
      // 083: pop2
      // 084: pop2
      // 085: checkcast net/minecraft/class_151
      // 088: invokestatic org/rusherhack/client/impl/Module_812EEF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 08b: athrow
      // 08c: aload 1
      // 08d: dup
      // 08e: ldc2_w 2978040551064622546
      // 091: lload 2
      // 092: pop2
      // 093: pop2
      // 094: getfield org/rusherhack/client/impl/Module_812EEF.ǖ I
      // 097: bipush 5
      // 098: bipush 2
      // 099: ishr
      // 09a: dup
      // 09b: dup
      // 09c: pop2
      // 09d: isub
      // 09e: ldc2_w 2978040551064622546
      // 0a1: lload 2
      // 0a2: pop2
      // 0a3: pop2
      // 0a4: putfield org/rusherhack/client/impl/Module_812EEF.ǖ I
      // 0a7: return
      // 0a8: ldc2_w 2976384867248475396
      // 0ab: lload 2
      // 0ac: pop2
      // 0ad: pop2
      // 0ae: checkcast net/minecraft/class_151
      // 0b1: invokestatic org/rusherhack/client/impl/Module_812EEF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b4: athrow
      // 0b5: aload 1
      // 0b6: ldc2_w 2978555953662707610
      // 0b9: lload 2
      // 0ba: pop2
      // 0bb: pop2
      // 0bc: getfield org/rusherhack/client/impl/Module_812EEF.Ѝ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0bf: ldc2_w 2975799582619294754
      // 0c2: lload 2
      // 0c3: pop2
      // 0c4: pop2
      // 0c5: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0c8: checkcast java/lang/Boolean
      // 0cb: ldc2_w 2976297574435971346
      // 0ce: lload 2
      // 0cf: pop2
      // 0d0: pop2
      // 0d1: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0d4: aload 4
      // 0d6: ifnull 117
      // 0d9: ifeq 22b
      // 0dc: goto 0ec
      // 0df: ldc2_w 2976384867248475396
      // 0e2: lload 2
      // 0e3: pop2
      // 0e4: pop2
      // 0e5: checkcast net/minecraft/class_151
      // 0e8: invokestatic org/rusherhack/client/impl/Module_812EEF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0eb: athrow
      // 0ec: ldc2_w 2979832585177532008
      // 0ef: lload 2
      // 0f0: pop2
      // 0f1: pop2
      // 0f2: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0f5: ldc2_w 2978278331673316064
      // 0f8: lload 2
      // 0f9: pop2
      // 0fa: pop2
      // 0fb: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0fe: ldc2_w 2975930693389133269
      // 101: lload 2
      // 102: pop2
      // 103: pop2
      // 104: invokevirtual net/minecraft/class_1297.method_24828 ()Z
      // 107: goto 117
      // 10a: ldc2_w 2976384867248475396
      // 10d: lload 2
      // 10e: pop2
      // 10f: pop2
      // 110: checkcast net/minecraft/class_151
      // 113: invokestatic org/rusherhack/client/impl/Module_812EEF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 116: athrow
      // 117: aload 4
      // 119: ifnull 19b
      // 11c: ifne 22b
      // 11f: goto 12f
      // 122: ldc2_w 2976384867248475396
      // 125: lload 2
      // 126: pop2
      // 127: pop2
      // 128: checkcast net/minecraft/class_151
      // 12b: invokestatic org/rusherhack/client/impl/Module_812EEF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 12e: athrow
      // 12f: aload 1
      // 130: dup
      // 131: ldc2_w 2978902496225539341
      // 134: lload 2
      // 135: pop2
      // 136: pop2
      // 137: getfield org/rusherhack/client/impl/Module_812EEF.ҥ I
      // 13a: bipush 5
      // 13b: bipush 2
      // 13c: ishr
      // 13d: dup
      // 13e: dup
      // 13f: pop2
      // 140: iadd
      // 141: ldc2_w 2978902496225539341
      // 144: lload 2
      // 145: pop2
      // 146: pop2
      // 147: putfield org/rusherhack/client/impl/Module_812EEF.ҥ I
      // 14a: ldc2_w 2979832585177532008
      // 14d: lload 2
      // 14e: pop2
      // 14f: pop2
      // 150: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 153: ldc2_w 2978278331673316064
      // 156: lload 2
      // 157: pop2
      // 158: pop2
      // 159: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 15c: aload 4
      // 15e: ifnull 1d0
      // 161: goto 171
      // 164: ldc2_w 2976384867248475396
      // 167: lload 2
      // 168: pop2
      // 169: pop2
      // 16a: checkcast net/minecraft/class_151
      // 16d: invokestatic org/rusherhack/client/impl/Module_812EEF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 170: athrow
      // 171: ldc2_w 2977299194503369655
      // 174: lload 2
      // 175: pop2
      // 176: pop2
      // 177: getfield net/minecraft/class_1297.field_6012 I
      // 17a: sipush 16955
      // 17d: ldc2_w 7995146464156035757
      // 180: lload 2
      // 181: lxor
      // 182: invokedynamic i (IJ)I bsm=org/rusherhack/client/impl/Module_812EEF.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 187: bipush 1
      // 188: dup
      // 189: pop2
      // 18a: irem
      // 18b: goto 19b
      // 18e: ldc2_w 2976384867248475396
      // 191: lload 2
      // 192: pop2
      // 193: pop2
      // 194: checkcast net/minecraft/class_151
      // 197: invokestatic org/rusherhack/client/impl/Module_812EEF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 19a: athrow
      // 19b: ifne 1be
      // 19e: aload 1
      // 19f: bipush 3
      // 1a0: bipush 4
      // 1a1: iand
      // 1a2: bipush 1
      // 1a3: dup
      // 1a4: pop2
      // 1a5: ldc2_w 2978902496225539341
      // 1a8: lload 2
      // 1a9: pop2
      // 1aa: pop2
      // 1ab: putfield org/rusherhack/client/impl/Module_812EEF.ҥ I
      // 1ae: goto 1be
      // 1b1: ldc2_w 2976384867248475396
      // 1b4: lload 2
      // 1b5: pop2
      // 1b6: pop2
      // 1b7: checkcast net/minecraft/class_151
      // 1ba: invokestatic org/rusherhack/client/impl/Module_812EEF.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1bd: athrow
      // 1be: ldc2_w 2979832585177532008
      // 1c1: lload 2
      // 1c2: pop2
      // 1c3: pop2
      // 1c4: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1c7: ldc2_w 2978278331673316064
      // 1ca: lload 2
      // 1cb: pop2
      // 1cc: pop2
      // 1cd: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 1d0: ldc2_w 2979832585177532008
      // 1d3: lload 2
      // 1d4: pop2
      // 1d5: pop2
      // 1d6: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1d9: ldc2_w 2978278331673316064
      // 1dc: lload 2
      // 1dd: pop2
      // 1de: pop2
      // 1df: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 1e2: ldc2_w 2975518451391186600
      // 1e5: lload 2
      // 1e6: pop2
      // 1e7: pop2
      // 1e8: invokevirtual net/minecraft/class_1297.method_18798 ()Lnet/minecraft/class_243;
      // 1eb: ldc2_w 2976969775928395285
      // 1ee: lload 2
      // 1ef: pop2
      // 1f0: pop2
      // 1f1: getfield net/minecraft/class_243.field_1352 D
      // 1f4: aload 1
      // 1f5: ldc2_w 2979149440814717960
      // 1f8: lload 2
      // 1f9: pop2
      // 1fa: pop2
      // 1fb: invokevirtual org/rusherhack/client/impl/Module_812EEF.Ɣ ()D
      // 1fe: ldc2_w 2979832585177532008
      // 201: lload 2
      // 202: pop2
      // 203: pop2
      // 204: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 207: ldc2_w 2978278331673316064
      // 20a: lload 2
      // 20b: pop2
      // 20c: pop2
      // 20d: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 210: ldc2_w 2975518451391186600
      // 213: lload 2
      // 214: pop2
      // 215: pop2
      // 216: invokevirtual net/minecraft/class_1297.method_18798 ()Lnet/minecraft/class_243;
      // 219: ldc2_w 2978827382029235800
      // 21c: lload 2
      // 21d: pop2
      // 21e: pop2
      // 21f: getfield net/minecraft/class_243.field_1350 D
      // 222: ldc2_w 2977331049042617299
      // 225: lload 2
      // 226: pop2
      // 227: pop2
      // 228: invokevirtual net/minecraft/class_1297.method_18800 (DDD)V
      // 22b: return
   }

   static {
      b();
      long var11 = a ^ 8289899247064L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)((int)(var11 << var14 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[10];
      int var18 = 0;
      String var17 = "}éÓo\u0004Ü,#éIãöÀRNL\u0010b3BÞâ·f³\u009c6·ú\u0099^sy OiâÓ\u0080LÇ\u009e\u0090ÊäX×g\f¹\u0006òÂ¨\u0018860\u0097Å\u009cJ\u008dÔÉ?\u0010]3ÆSðw×ràÆ|\nñ\u0013Å\u0000\u0010ÂÁ#\u000bÌ-f\u0082\tÖWùø\u0017\u0095m ùþíY%\u0003\u0019ÓJ\u008bË®\u0010v±ìs\u0093\u000fG\u0084\u0019§Wp\u0095z[Ã\u0094Þn Ý07\u0094\u00824ÛðZZ\u0080/ÑDw\u0007RêÏÅ\u0096ÊùáË'\u0017æ~ª'\u0004 dæ\u008e~©qm\u009e\u0010¾\u0099\u0097p¿²¾\u0080\u009eÈþ\u001b´[!²r*(LûhP";
      int var19 = "}éÓo\u0004Ü,#éIãöÀRNL\u0010b3BÞâ·f³\u009c6·ú\u0099^sy OiâÓ\u0080LÇ\u009e\u0090ÊäX×g\f¹\u0006òÂ¨\u0018860\u0097Å\u009cJ\u008dÔÉ?\u0010]3ÆSðw×ràÆ|\nñ\u0013Å\u0000\u0010ÂÁ#\u000bÌ-f\u0082\tÖWùø\u0017\u0095m ùþíY%\u0003\u0019ÓJ\u008bË®\u0010v±ìs\u0093\u000fG\u0084\u0019§Wp\u0095z[Ã\u0094Þn Ý07\u0094\u00824ÛðZZ\u0080/ÑDw\u0007RêÏÅ\u0096ÊùáË'\u0017æ~ª'\u0004 dæ\u008e~©qm\u009e\u0010¾\u0099\u0097p¿²¾\u0080\u009eÈþ\u001b´[!²r*(LûhP"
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
                     c = new String[10];
                     i = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var11 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[2];
                     int var3 = 0;
                     String var4 = "È=\u009f%æ}f;eèªôó½\u0015.";
                     int var5 = "È=\u009f%æ}f;eèªôó½\u0015.".length();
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
                     g = new Integer[2];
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

                  var17 = "Ó\u0010i\u001f\u0018\u0094S\u000fx)#ªi4CA\u0091:\u0093æ>\tF%\u0014¨R\u0099\u0088Èb\u008d\u0010\u0019+j\u000fü¬ÚÚ©µµ\u0092\u008eú?´";
                  var19 = "Ó\u0010i\u001f\u0018\u0094S\u000fx)#ªi4CA\u0091:\u0093æ>\tF%\u0014¨R\u0099\u0088Èb\u008d\u0010\u0019+j\u000fü¬ÚÚ©µµ\u0092\u008eú?´"
                     .length();
                  var16 = ' ';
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 22178;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_812EEF", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_812EEF" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 16854;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_812EEF", var14);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_812EEF" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 10;
               case 1 -> 27;
               case 2 -> 2;
               case 3 -> 14;
               case 4 -> 8;
               case 5 -> 34;
               case 6 -> 3;
               case 7 -> 56;
               case 8 -> 58;
               case 9 -> 9;
               case 10 -> 40;
               case 11 -> 16;
               case 12 -> 62;
               case 13 -> 0;
               case 14 -> 36;
               case 15 -> 19;
               case 16 -> 45;
               case 17 -> 42;
               case 18 -> 7;
               case 19 -> 25;
               case 20 -> 46;
               case 21 -> 37;
               case 22 -> 32;
               case 23 -> 51;
               case 24 -> 30;
               case 25 -> 60;
               case 26 -> 29;
               case 27 -> 53;
               case 28 -> 49;
               case 29 -> 50;
               case 30 -> 35;
               case 31 -> 38;
               case 32 -> 17;
               case 33 -> 61;
               case 34 -> 4;
               case 35 -> 54;
               case 36 -> 26;
               case 37 -> 33;
               case 38 -> 59;
               case 39 -> 1;
               case 40 -> 44;
               case 41 -> 6;
               case 42 -> 13;
               case 43 -> 21;
               case 44 -> 52;
               case 45 -> 11;
               case 46 -> 48;
               case 47 -> 24;
               case 48 -> 57;
               case 49 -> 18;
               case 50 -> 22;
               case 51 -> 41;
               case 52 -> 47;
               case 53 -> 31;
               case 54 -> 23;
               case 55 -> 39;
               case 56 -> 28;
               case 57 -> 20;
               case 58 -> 15;
               case 59 -> 43;
               case 60 -> 63;
               case 61 -> 12;
               case 62 -> 55;
               default -> 5;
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
      j[0] = "Dm2\u0005+CXw0Y1WHt{H6DN1&N-BBq2\u0005\u001cX^r\u0006N-BBq2";
      j[1] = "~0w\u0000$au?fOYyf8o\u0006";
      j[2] = ">\u0006jR(&\"\u001ch\u000e222\u001f#\u001f6:4\u001ayR3>!\u0018#ȇ";
      j[3] = "O?C\u0011n\u0000S%AMt\u0014C&\n\\p\u001cE#P\u0011u\u0018P!\nMy\u001bD(V\u0011ɱ";
      j[4] = "2UrK649Zc\u0004^47Up";
      j[5] = float.class;
      k[5] = "java/lang/Float";
      j[6] = "\u0019\u001dZ-`D\u0005\u0007XqzP\u0015\u0004\u0013`}C\u0013ANffE\u001f\u0001Z-\\D\u001b\rXqAT\u0002\u001bTmu";
      j[7] = "h!ubc:t;w>y.d8</~=b}a)e;n=ubB*s'{\"v";
      j[8] = "BJ\u0015}i<ks\tgk`qg\u0019d qvt\u001f!}wmr\u0013ai<Jc\u000e{g|~=";
      j[9] = void.class;
      k[9] = "java/lang/Void";
      j[10] = "\u0006$\u0007|\u00013\u001a>\u0005 \u001b'\n=N1\u001f/\f8\u0014|\u00126\u0000x\u00067\u00122\u001c$\u0005|\u001e)\r#\f7]\u000b\u00062\u0015>\u0016\u0005\b\"\u00055\u001c4\u0010";
      j[11] = "s+jXQLx${\u0017;Ol(p\\";
      j[12] = double.class;
      k[12] = "java/lang/Double";
      j[13] = int.class;
      k[13] = "java/lang/Integer";
      j[14] = "\u001d*\u000f8j\f\u0016%\u001ew\u0006\u000f\u0018'\u001c8*";
      j[15] = boolean.class;
      k[15] = "java/lang/Boolean";
      j[16] = "W|f1$\u000eKfdm>\u001a[e/|9\t] rz\"\u000fQ`f1\u0014\u0014Wbd~8(]zuv8\u001c";
      j[17] = "{K,M\u0004]gQ.\u0011\u001eIwRe\u0000\u001aAqW?M\u001fEdUe¢";
      j[18] = "ZSP(\nFFIRt\u0010RVJ\u0019e\u0014ZPOC(\u0019C\\\u000fQc\u0019G@SR(\u0015\\QT[cV~ZEBj\u001d";
      j[19] = "_=MPyLv\u0004QJ{\u0010l\u0010AI0\u0001k\u0003G\fm\u0007p\u0005KLyLW\u0014VVw\fcJ";
      j[20] = "'#p5e\u001d;9ri\u007f\t+:9x{\u0001-?c5~\u00058=9ƻ";
      j[21] = "Z2%'vRD:?h>R^0'/7I\u001e\u0011<)4BQ=\u00003(W\\:64";
      j[22] = "*T=\u001f#q*T*C/~0\u001f*]/k7n~\u0005x";
      j[23] = " \u001b)b\u0000\u0015 \u001b>>\f\u001a:P> \f\u000f=!o{YO";
      j[24] = "P:hXa\u001eP:\u007f\u0004m\u0011Jq\u007f\u001am\u0004M\u0000/G<";
      j[25] = "B;W/Q\u0005^!UsK\u0011N\"\u001ebO\u0019H'D/B\u0000DgUwF\u001eY:\u001eoF\u0004Z&Bj\r5[,^us\u0011N\"Uu";
      j[26] = "axg/\r=axps\u00012{3pm\u0001'|B!4Yb";
      j[27] = "^1?x7oB+=$-{R(v5)sT-,x,wA/vĦ";
      j[28] = "\u0013=\fUP}:\u0004\u0010OR! \u0010\u0000L\u00190'\u0003\u0006\tD6<\u0005\nIP}\u001b\u0014\u0017S^=/J";
      j[29] = "a[\u0001C\u00122a[\u0016\u001f\u001e={\u0010\u0016\u0001\u001e(|aDXN";
      j[30] = ")}J7E\u001d5gHk_\t%d\u0003zX\u001a#!HoR\u00062!Y`G\rhJ[|Y\u001c\u0005nCzR\u0004*nOuR";
      j[31] = "W\"0G\u00178K82\u001b\r,[;y\n\t$]>#G\u0004=Q~\u0010\u0005\n/Y<$";
      j[32] = "HHXQv;CGI\u001e\u00175HLMD";
      j[33] = "h\u001b0i\u0017ot\u000125\r{d\u0002y$\tsb\u0007#i\u0004jnG\"3\fvtG8%\u000f\u007fd\u001d$i5vf\u001025,tw\u001c#";
      j[34] = ":ylt H1v};CE$p";
      j[35] = "zYM\"2\fzYZ~>\u0003`\u0012Z`>\u0016gc\b:jS";
      j[36] = "\u001dkr<\u0007\u0017\u0001qp`\u001d\u0003\u0011r;q\u0019\u000b\u0017wa<\u001c\u000f\u0002u;ϗ";
      j[37] = "\u000f&\u001es\u0013+\u0013<\u001c/\t?\u0003?W>\r7\u0005:\rs\b3\u00108WƮ";
      j[38] = "v|h}\u0001<jfj!\u001b(ze!0\u001f |`{}\u00129p j%\u0016'm}!#\u001f(`k}}6?|`{\u001e\u001c?|";
      j[39] = "\u001ak4k\u0004_\u0006q67\u001eK\u0016r}&\u001aC\u0010w'k\u0017Z\u001c7&1\u001fF\u00067\u0003)\u0017S\u0010k\u00061\u001fF\u0006";
      j[40] = "Qr";
      j[41] = ";\u000fOP\u000eW;\u000fX\f\u0002X!DX\u0012\u0002M&5\tJP";
      j[42] = "\u007f~'\rVM\u007f~0QZBe50OZWbDe\u0010\r";
      j[43] = "X\"6z^EX\"!&RJBi!8R_E\u0018sm\u0000\u0018";
      j[44] = "Bpf@11\u0012h-D@9Awv\\,\u000b\u00115,\u000b@mJysGy Wb*;";
      j[45] = "\u0018\t\u0012\u000b!\u0004H\u0011Y\u000fP\f\u001b\u000e\u0002\u0017<>OB]A`i\r\t\u0001@ \b\u001d\nS@P";
      j[46] = "?V):.HfI.m\\CnTN~6qoDib:Ey8wz,\u0015>\u0001vc\"Z\u0002\u0006tbfLeSt`b*";
      j[47] = "\u0014\u0014B4\u001b\u0005\u0010\u0012\u0018hr\u007fl(3\u0010?|wvA7N[BIE1\u0014\u0007";
      j[48] = "{\u0007`<{6p\nh2G9\"_q`\u0000)K\u000brr;|5T70<G{\u0007`<{6p\nh2G";
      j[49] = "Y\u001c\u0006s\u00191\u0000\u0003\u0001$k<\t\u000ed#\u000f.\tr_3\u0015+\u0016\u001eD{\u00105d";
      j[50] = "}I{\u0005D&%\nm\u001b-\"pGQ\u0013F.pG\t\u001bD6dU8\u001fUv\u007f;";
      j[51] = "TFQx\u00199\u0004^\u001a|h1WAAd\u0004\u0003\u0000\u0001\u00119XTSRAb\u0012.PT[ch";
      j[52] = "]P\u0007&\u0019,L\u0016\u0011-|$\\\u0001\u0019z+s\u0002RD\u0016\u0000(Y\u0006EvD2B\u001c";
      j[53] = "^$NJ^u\u0016;\fY1ûg=KTXm\\.JN";
      j[54] = "\u00013\f\u0007*p\u0006`A\u0015R~\u000fh\u0015\u0014;r6f\u0015\u0004?\u0014\u0001`\u0011\u0018(n\u0002f\u000b\u0019R";
      j[55] = "H\u000b\u0004Z}\u0004C\u0006\fTA\u0019\u001fJ\u0002\u000f,+\u0011S\u0015\u0006AE\u0006H\u0014P?\u001aC\n\u0013k";
      j[56] = "E\u0006\f\u0003RgJ\u0018ND?Yo=q5{\u001fE\u0006\f\u0003RgJ\u0018ND";
      j[57] = "c#\u0005*rg+<G9\u001dpZ:Glak';\u00126b\u00199e@+od80\u001a(\u001d";
      j[58] = "\u0015n* ]o\u001aphg0p\u0002cs9Ysx>t-UkAsi6\f\u0017";
      j[59] = "6Qnc\u001f\u001dt\u0015*hvɂ\f\u001c8x\u0018\u0019k\n90v\u0017b\u001e8t\u0011\u0001cVV";
      j[60] = "\u001bF \u0015\nwSYb\u0006eś\"\f \u0017\u00192\\SeU\u001e\t\u0012B!\u0014^wM\u0007c\u0013e";
      j[61] = "oC!\nw\u0000'\\c\u0019\u0018ѭV\u00054LtA,Zd\u0012#";
      j[62] = "V{5M\u0012\u001d\b#oH#\u000eM&rCE\u00030*eBB\u0016J)cXCl";
      j[63] = "\u001d-M\u0003Z%\u0016*\u0011Tb!\t1}>R$\u001b1\u0017@\raY6,\u0000\u0003;^+KU\u00039ZM";
      j[64] = "?&<\u000bX~/%n\u000b(q%0;W\u007f&\u007f`e;\u0018a;!dEG$y&";
      j[65] = "Du\frE\u0011C&A`=\u000bD-\faz\u001b- \u001el\\\u000fW#\u0018v]uDu\frE\u0011C&A`=";
      j[66] = "1&\nhfF-0A9_@;!\u0010f3rigL1_\u0019jc\u000e9c\u00149-\u0015\u0001aD7g\u0016f4D5cp";
      j[67] = "Wz\u00008'k\b*^o\u0018p\rzA9}|\rmR0\u0018!\u0015nGof~P,@T$zP}\u0004.{*\u000e*;";
      j[68] = "YuLGDZ\tm\u0007C5YVcXPb\t\u000f7\u0006<\u0004QEk@\u0005IL^2";
      j[69] = "P\\#Q\b%@\u0010~\u0005m4G\u001cU\u000b\u00176A\u001cx\r\u000b2N;a\u0007\u00007*Pg\u0015\u0011`T\u000f\"W\u0016[P\u001c!\b\u00000E[b\u0018m";
      j[70] = "3m,B7J8jp\u0015\u000fN'q\u001f\u007f?K5qv\u0001`\u000ewvMAnTpk*\u0014nVt\r";
      j[71] = "\u0006`yZ'9Vx2^V1\u0005giF:\u0003Q+9\u0019nTXev]m*\u0007 4ZVd\u0016du\u001a(;S&r!f*\u0017g2_9oU`\t\u001f75R}nJ77V\u001b";
      j[72] = "i\u0001\u0016\u0002\u0012\u0003{^\u0002\u0004t\u0013n\u001f(Z\u0018\u0004n\u0005hR\u001b\bb\u0019\u0012Q\u001d\u0012cc\u0002Y\nQe\b\u0010\u0006\u001eW\u0003";
      j[73] = "\u0001A mwy\u0006O'=\u001dh\u001ec*jvd\u0001L.`\u001d`\nH\"vgc\fR#\f";
      j[74] = ")K\u0000\\\r\u001bv\u0005HG|\u0007wR\u001bZ\"\u0000wH\u001f&@U-KJ\u001aM\u0006cPr";
      j[75] = "\u000e\u001bw\u001em\bQK)IR\t_\f\u0012\u0013)\u0013X\u0011(\u0013.\u00032\u001d4\u001foH\u000b\f1\u00135r\u000e\u001bw\u001em\bQK)IR";
      j[76] = "wJ}\u001a\u001c,?U?\tsɇN\fh\\\u001fm4S8\u0002H";
      j[77] = "8\u000e.L^^fVtIoO7MQD\u0015N,Qw_\u0006K\u001fPi^\u0013/7YqB\u0015U4_kCo";
      j[78] = "\u0005\f+!9h\u0007\u001d##If\u0007\u001f(>%TSZx`y\u0003[\u0005:<5:\u0016\u0018!eI";
      j[79] = "?\u007f\b9^Va'R<o\\?*^5\u000eA6G^9\u000fF#=]?\u0015GY";
      j[80] = "18x\u0018D=\"9bqMk.\u000fz\nZb;2E\u0018F{?Ck\u001fPh,$}\u001e\u0018\u0006";
      j[81] = "\u0010H}%+\u0013XW?6DƳ)\u0003e*!\u0011\u0010Nx1x";
      j[82] = "cf%/a\u000br 3$\u0004\u0003b7;sST<`c\u001fj\u0016s!.r:\u000e8%";
      j[83] = "\u001a{#\u000f\u001a/\u0010~=_~{\u0015qF\u0002\u0000a\u0000:8]E#\u0007\u0001vL\u0001bG\u007f)\tCe|18M\u0002%\u0002n}\u000f\u0005\u001e";
      j[84] = "6BUfZ)~]\u0017u5ǖ\u000fRIe\f1d@\u0016q\n";
      j[85] = "H1\u001a\u001f@>T'QNy3N'\u0004\u001a.b\u0013uQv\u00102O+\u001a\f\u00134U*";
      j[86] = "\u0004,G\u0003[OL3\u0005\u00104д=<[\u0000\rWV.\u0004\u0014\u000b";
      j[87] = "\"\u001c\u0010%|Y&\u0019RdGҕI\u0003Ck)\u001d.\u0015B#G\u0013'\u0001Cg \u0005&I-";
      j[88] = "ATlIt\u0010\u0016UaRNQGKaN2FP\u007fmI2JLK{5,RZ\u001b<\f-KTT\u0000\u000b/J\u0010Bg^/H\u0014$";
      j[89] = "u0\u001at?\u0016=/XgPВLv\u000f2<W6)_lk";
      j[90] = "E6x\\B}U5*\\2r_ \u007f\u0000e%\u0005p#l\u0002bA1 \u0012]'\u00036";
      j[91] = "Jbg+nO\u0002}%8\u0001šs(g)}\n\rw\"kz";
      j[92] = "\u0001uT19s\u000bs^%X˂y7H7>;\u001a \u0002$ ";
      j[93] = "/_gCmig@%P\u0002Һ\u0016\u0014\u007fLgk/YbW>";
      j[94] = "-\u001e\u001c\u0014qirPT\u000f\u0000e~\u0004\u0013\u0003Gu\u0017\\RP~#+Q\u0001\u001ee\u001b-\u001e\u001c\u0014qirPT\u000f\u0000";
      j[95] = "i\r@#C3~GS=s˾\u0011\u001eF%\u0012*k\u001d@?\u0013P";
      j[96] = "A&\u0010.i1\t9R=\u0006Œx6\f-?)\u0013$S99";
      j[97] = "\u0019\\\\\u0010^aQC\u001e\u00031ƃ \u0016\\\u0012M$^I\u0019PJ\u001f";
      j[98] = "/\u0010h_g&k\nsE_#>\u000elR3\u0011iC6\r_;bJn\u0005`\u007f6\rv5";
      j[99] = "\u0013i#,9$\u0018n\u007f{\u0001 \u0007u\u0012\u00111%\u0015uyon`WrB/`:Po%z`8T\t";
      j[100] = "\u0014[@VN\u0018M\u000fL\u0014-ëv\u0004D]\u0012\u001cO\u0005]S] ";
      j[101] = "\"P%\u00119Z2\u001cxE\\K5\u0010^L$Y$ly\u0012cKi\u001d'J9NX";
      j[102] = ";\u00009N\u0001i'\u0016r\u001f8d=\u0016'Ko5`Ds'Qe<\u001a9]Rc&\u001b";
      j[103] = "']:\u0004JFoBx\u0017%Ï\u001e\u001b/BI\u0007dD\u007f\u001c\u001e";
      j[104] = "WA-zM\u0006\fFjh.\u001dX>r8THVXc~BC";
      j[105] = ";Q~=n(0V\"jV8/MN\u0000f)=M$~9l\u007fJ\u001f";
      j[106] = "x\u0016G\u0000!1(\u000e\f\u0004P9{\u0011W\u001c<\u000b-T\nGa\\q\u0016M\u0012i?m\u0000\u0006CP";
      j[107] = "\u001fB_P\u0007:[\u0016\u0018H7`\u000f\u000f\u0007U[RRHW\b7b\u0019\t\u000e\u000bT~\u000fB_2\td\u0003I\u0001U\\d\u0001Mg";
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
               var12 = D(2310153752554583L, 0L);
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
               var23 = D(2310153752554583L, 0L);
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
               var23 = D(2310153752554583L, 0L);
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
         if (var8 != 213 && var8 != 233 && var8 != 194 && var8 != 'Z') {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 202) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'h') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 213) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 233) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 194) {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_812EEF" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
