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
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_2561;
import net.minecraft.class_327;
import net.minecraft.class_355;
import net.minecraft.class_5250;
import net.minecraft.class_640;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.input.EventKeyboard;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.impl.events.game.C_3EE415;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Module_43DA93 extends ToggleableModule {
   public final NumberSetting<Integer> á;
   public final EnumSetting<Enum_13B799> ɺ;
   private static final Comparator<class_640> օ;
   public static Module_43DA93 v;
   public final BooleanSetting Ƞ;
   private boolean º;
   public final ColorSetting Ū;
   public final BooleanSetting Ɋ;
   public final BooleanSetting ĭ;
   public final BooleanSetting ſ;
   public final EnumSetting<Enum_3B2FE6> ɉ;
   public final ColorSetting ɹ;
   public final BooleanSetting ϑ;
   public final ColorSetting ҝ;
   public final NumberSetting<Integer> ϯ;
   public final BooleanSetting č;
   private final BooleanSetting Ȋ;
   private static final Comparator<class_640> Ҟ;
   public final BooleanSetting Ȩ;
   public final ColorSetting ʁ;
   private static final long a = C_D10D50.a(-5976978239773754199L, 4437621766056927438L, MethodHandles.lookup().lookupClass()).a(273199353351756L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map i;
   private static final Object[] j = new Object[143];
   private static final String[] k = new String[143];

   public Module_43DA93() {
      long var1 = a ^ 93528799547982L;
      int var10003 = 3 & 4;
      int var10020 = 1220;
      long var10021 = 8188940404830318803L ^ var1;
      short var156 = 22006;
      long var10022 = 2696846503501849062L ^ var1;
      var10022 = 7203656153094975367L;
      super("ExtraTab", "Modifications to the tablist", ModuleCategory.MISC);
      short var169 = 18614;
      long var10023 = 2116713356112034976L ^ var1;
      var10023 = 7197809114965761822L;
      String var170 = "Sorting";
      var10023 = 7196933259630486077L;
      this.ɺ = new EnumSetting<>(var170, Enum_13B799.NORMAL);
      short var157 = 29809;
      var10022 = 6220025438431527030L ^ var1;
      var10022 = 7201080197594943600L;
      String var158 = "Ping";
      var10022 = 7199167733052028562L;
      this.ɉ = new EnumSetting<>(var158, Enum_3B2FE6.NORMAL);
      var10020 = (short)23268;
      var10021 = 8919926227225997045L ^ var1;
      var10021 = 7197809114965761822L;
      String var145 = "OnlyShow";
      int var161 = 3 ^ 3;
      boolean var180 = true;
      var10022 = 7198052562865628751L;
      this.ſ = new BooleanSetting(var145, Boolean.valueOf((boolean)var161));
      int var10019 = 19907;
      long var146 = 377603896097929691L ^ var1;
      long var147 = 7201080197594943600L;
      String var134 = "L7c d!y";
      var10020 = 3 >> 1;
      int var175 = 3 >> 1;
      var10021 = 7198052562865628751L;
      this.Ȩ = new BooleanSetting(var134, Boolean.valueOf((boolean)var10020));
      int var10018 = 11926;
      long var135 = 91048171126299282L ^ var1;
      long var136 = 7197809114965761822L;
      String var123 = "Enemies";
      var10019 = 3 >> 1;
      int var163 = 3 >> 1;
      long var149 = 7198052562865628751L;
      this.ĭ = new BooleanSetting(var123, Boolean.valueOf((boolean)var10019));
      int var10017 = 10793;
      long var124 = 8171648733595999805L ^ var1;
      long var125 = 7201080197594943600L;
      String var116 = "Z)k<o7y";
      var10018 = d<"y">(17354, 7489922212609763140L ^ var1);
      int var150 = 1;
      long var138 = 7203946778695017460L;
      Integer var127 = var10018;
      var10019 = 3 & 4;
      boolean var164 = true;
      long var151 = 7203946778695017460L;
      Integer var140 = var10019;
      var150 = d<"y">(21839, 4291481878273372611L ^ var1);
      boolean var176 = true;
      var10021 = 7203946778695017460L;
      this.ϯ = new NumberSetting<>(var116, var127, var140, var150);
      int var10016 = 11999;
      long var117 = 4316933195617770188L ^ var1;
      long var118 = 7197809114965761822L;
      String var109 = "MaxHeight";
      var10017 = (short)14214;
      long var128 = 7265578133506950040L ^ var1;
      long var129 = 7201080197594943600L;
      String var120 = "Change the maximum number of rows before creating a new column";
      int var130 = d<"y">(14415, 5096374647187233986L ^ var1);
      int var153 = 1;
      long var141 = 7203946778695017460L;
      Integer var131 = var130;
      boolean var166 = true;
      long var154 = 7203946778695017460L;
      var140 = 5;
      var153 = d<"y">(18905, 2576645566449823062L ^ var1);
      boolean var177 = true;
      var10021 = 7203946778695017460L;
      this.á = new NumberSetting<>(var109, var120, var131, var140, var153);
      int var10015 = 32478;
      long var110 = 2632386131205507779L ^ var1;
      long var111 = 7197809114965761822L;
      String var104 = "Toggle";
      var10016 = 3 & 4;
      boolean var132 = true;
      long var121 = 7198052562865628751L;
      this.Ȋ = new BooleanSetting(var104, Boolean.valueOf((boolean)var10016));
      short var10014 = 22439;
      long var105 = 8998631650956960693L ^ var1;
      long var106 = 7201080197594943600L;
      String var101 = "Colors";
      var10015 = 5 >> 2;
      var10017 = 5 >> 2;
      long var113 = 7198052562865628751L;
      this.ϑ = new BooleanSetting(var101, Boolean.valueOf((boolean)var10015));
      int var10013 = 30468;
      long var102 = 296903997419995906L ^ var1;
      long var103 = 7197809114965761822L;
      String var97 = "Background";
      var10016 = d<"y">(27787, 6873195935273224192L ^ var1);
      int var143 = 3 >> 1;
      this.ҝ = new ColorSetting(var97, new Color(var10016, (boolean)(3 >> 1)));
      short var10012 = 442;
      long var98 = 1000592660587689377L ^ var1;
      long var99 = 7201080197594943600L;
      String var93 = "Item";
      var10015 = d<"y">(8865, 9093331939145893411L ^ var1);
      int var133 = 5 >> 2;
      this.ɹ = new ColorSetting(var93, new Color(var10015, (boolean)(5 >> 2)));
      int var10011 = 14056;
      long var94 = 7387170458526352114L ^ var1;
      long var95 = 7197809114965761822L;
      String var88 = "Names";
      boolean var115 = true;
      this.Ū = new ColorSetting(var88, new Color(-1));
      int var10010 = 26204;
      long var89 = 3964007296964743753L ^ var1;
      long var90 = 7201080197594943600L;
      String var81 = "Self";
      var10011 = 5 >> 2;
      var10013 = 5 >> 2;
      long var96 = 7198052562865628751L;
      this.Ɋ = new BooleanSetting(var81, Boolean.valueOf((boolean)var10011));
      int var10009 = 13831;
      long var82 = 5316508524744442398L ^ var1;
      long var83 = 7197809114965761822L;
      String var75 = "Color";
      long var84 = 7204339600759311194L;
      ColorSetting var10007 = new ColorSetting(var75, Color.CYAN);
      int var10008 = 3 >> 1;
      var10010 = 3 >> 1;
      long var76 = 7198819360835207401L;
      this.ʁ = var10007.setRainbow((boolean)var10008);
      int var70 = 14334;
      long var77 = 675021648757064673L ^ var1;
      long var78 = 7201080197594943600L;
      String var71 = "L7c d!y";
      var10009 = 5 >> 2;
      var10011 = 5 >> 2;
      long var86 = 7198052562865628751L;
      this.č = new BooleanSetting(var71, Boolean.valueOf((boolean)var10009));
      short var68 = 22100;
      long var72 = 9050747917269459528L ^ var1;
      long var73 = 7197809114965761822L;
      String var69 = "Enemies";
      var70 = 3 & 5;
      var10010 = 3 & 5;
      long var80 = 7198052562865628751L;
      this.Ƞ = new BooleanSetting(var69, Boolean.valueOf((boolean)var70));
      boolean var10005 = true;
      long var10004 = 7200382177405625642L;
      this.º = (boolean)var10003;
      long var10002 = 7193490596446827465L;
      v = this;
      long var10001 = 7198212558619416877L;
      BooleanSetting var10000 = this.Ɋ;
      var10003 = 2 ^ 3;
      Setting[] var9 = new Setting[2 ^ 3];
      int var22 = 1;
      var22 = 3 & 4;
      var10005 = true;
      long var38 = 7196868151055887266L;
      var9[var22] = this.ʁ;
      e<"Ü">(var10000, var9, 7203882127903446560L, var1);
      long var6 = 7199088452684610970L;
      int var7 = C_95FCAA.Ӆ();
      var10002 = 7194466975779967056L;
      BooleanSetting var10 = this.ſ;
      boolean var24 = true;
      Setting[] var15 = new Setting[2];
      boolean var25 = true;
      int var26 = 3 & 4;
      int var10006 = 1;
      long var39 = 7200171774219849096L;
      var15[var26] = this.Ȩ;
      int var27 = 3 & 5;
      var10006 = 3 & 5;
      long var41 = 7197404171160046380L;
      var15[var27] = this.ĭ;
      e<"Ü">(var10, var15, 7203882127903446560L, var1);
      var10002 = 7197375854574303688L;
      BooleanSetting var11 = this.ϑ;
      int var17 = d<"y">(31349, 6692878576776781565L ^ var1);
      boolean var28 = true;
      Setting[] var18 = new Setting[var17];
      boolean var29 = true;
      int var30 = 3 >> 2;
      int var42 = 1;
      long var43 = 7198437322739851331L;
      var18[var30] = this.ҝ;
      int var31 = 2 ^ 3;
      var42 = 2 ^ 3;
      long var45 = 7199921163929655766L;
      var18[var31] = this.ɹ;
      int var46 = 1;
      long var47 = 7199562890415217355L;
      var18[2] = this.Ū;
      var46 = (boolean)1;
      long var49 = 7198212558619416877L;
      var18[3] = this.Ɋ;
      var46 = (boolean)1;
      long var51 = 7197684792143532266L;
      var18[4] = this.č;
      var46 = (boolean)1;
      long var53 = 7200913886157496380L;
      var18[5] = this.Ƞ;
      e<"Ü">(var11, var18, 7203882127903446560L, var1);
      int var19 = d<"y">(31392, 6552010120530796073L ^ var1);
      boolean var32 = true;
      Setting[] var20 = new Setting[var19];
      boolean var33 = true;
      int var34 = 3 & 4;
      var46 = (boolean)1;
      long var55 = 7199398534347740239L;
      var20[var34] = this.ɺ;
      int var35 = 5 >> 2;
      var46 = 5 >> 2;
      long var57 = 7203813945492511061L;
      var20[var35] = this.ɉ;
      boolean var58 = true;
      long var59 = 7194466975779967056L;
      var20[2] = this.ſ;
      var58 = true;
      long var61 = 7194191275163029972L;
      var20[3] = this.ϯ;
      var58 = true;
      long var63 = 7198327959833843585L;
      var20[4] = this.á;
      var58 = true;
      long var65 = 7198644269925724213L;
      var20[5] = this.Ȋ;
      int var36 = d<"y">(9410, 4580346022535053384L ^ var1);
      var58 = true;
      long var67 = 7197375854574303688L;
      var20[var36] = this.ϑ;
      e<"Ü">(this, var20, 7200245179813288202L, var1);
      int var3 = var7;

      try {
         long var8 = 7198272345591992085L;
         if (Setting.ԉ()) {
            var3++;
            var10001 = 7204220709635471573L;
            C_95FCAA.ϝ(var3);
         }
      } catch (class_151 var4) {
         var10001 = 7194092883071952541L;
         throw a(var4);
      }
   }

   public class_5250 ѹ(class_640 param1, class_5250 param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_43DA93.a J
      // 003: ldc2_w 102869542136006
      // 006: lxor
      // 007: lstore 3
      // 008: ldc2_w -7394835471970728174
      // 00b: lload 3
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_95FCAA.Ӆ ()I
      // 011: istore 5
      // 013: aload 0
      // 014: aload 2
      // 015: astore 0
      // 016: astore 2
      // 017: aload 2
      // 018: ldc2_w -7392025831909620928
      // 01b: lload 3
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/client/impl/Module_43DA93.ϑ Lorg/rusherhack/core/setting/BooleanSetting;
      // 021: ldc2_w -7390348169096857871
      // 024: lload 3
      // 025: pop2
      // 026: pop2
      // 027: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 02a: checkcast java/lang/Boolean
      // 02d: ldc2_w -7390426770467036369
      // 030: lload 3
      // 031: pop2
      // 032: pop2
      // 033: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 036: ifne 048
      // 039: aload 0
      // 03a: areturn
      // 03b: ldc2_w -7395326465380672491
      // 03e: lload 3
      // 03f: pop2
      // 040: pop2
      // 041: checkcast net/minecraft/class_151
      // 044: invokestatic org/rusherhack/client/impl/Module_43DA93.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 047: athrow
      // 048: aload 1
      // 049: ldc2_w -7396007213857235094
      // 04c: lload 3
      // 04d: pop2
      // 04e: pop2
      // 04f: invokevirtual net/minecraft/class_640.method_2966 ()Lcom/mojang/authlib/GameProfile;
      // 052: ldc2_w -7393202847520215893
      // 055: lload 3
      // 056: pop2
      // 057: pop2
      // 058: invokevirtual com/mojang/authlib/GameProfile.name ()Ljava/lang/String;
      // 05b: astore 1
      // 05c: aload 2
      // 05d: ldc2_w -7391189083300568155
      // 060: lload 3
      // 061: pop2
      // 062: pop2
      // 063: getfield org/rusherhack/client/impl/Module_43DA93.Ɋ Lorg/rusherhack/core/setting/BooleanSetting;
      // 066: ldc2_w -7390348169096857871
      // 069: lload 3
      // 06a: pop2
      // 06b: pop2
      // 06c: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 06f: checkcast java/lang/Boolean
      // 072: ldc2_w -7390426770467036369
      // 075: lload 3
      // 076: pop2
      // 077: pop2
      // 078: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 07b: iload 5
      // 07d: ifeq 15f
      // 080: ifeq 140
      // 083: goto 093
      // 086: ldc2_w -7395326465380672491
      // 089: lload 3
      // 08a: pop2
      // 08b: pop2
      // 08c: checkcast net/minecraft/class_151
      // 08f: invokestatic org/rusherhack/client/impl/Module_43DA93.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 092: athrow
      // 093: aload 1
      // 094: ldc2_w -7395602241492732693
      // 097: lload 3
      // 098: pop2
      // 099: pop2
      // 09a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 09d: ldc2_w -7392743515810793224
      // 0a0: lload 3
      // 0a1: pop2
      // 0a2: pop2
      // 0a3: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0a6: ldc2_w -7391297574029549689
      // 0a9: lload 3
      // 0aa: pop2
      // 0ab: pop2
      // 0ac: invokevirtual net/minecraft/class_1657.method_7334 ()Lcom/mojang/authlib/GameProfile;
      // 0af: ldc2_w -7393202847520215893
      // 0b2: lload 3
      // 0b3: pop2
      // 0b4: pop2
      // 0b5: invokevirtual com/mojang/authlib/GameProfile.name ()Ljava/lang/String;
      // 0b8: ldc2_w -7395351099686346389
      // 0bb: lload 3
      // 0bc: pop2
      // 0bd: pop2
      // 0be: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0c1: iload 5
      // 0c3: ifeq 15f
      // 0c6: goto 0d6
      // 0c9: ldc2_w -7395326465380672491
      // 0cc: lload 3
      // 0cd: pop2
      // 0ce: pop2
      // 0cf: checkcast net/minecraft/class_151
      // 0d2: invokestatic org/rusherhack/client/impl/Module_43DA93.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d5: athrow
      // 0d6: ifeq 140
      // 0d9: goto 0e9
      // 0dc: ldc2_w -7395326465380672491
      // 0df: lload 3
      // 0e0: pop2
      // 0e1: pop2
      // 0e2: checkcast net/minecraft/class_151
      // 0e5: invokestatic org/rusherhack/client/impl/Module_43DA93.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e8: athrow
      // 0e9: aload 0
      // 0ea: ldc2_w -7390868264919498168
      // 0ed: lload 3
      // 0ee: pop2
      // 0ef: pop2
      // 0f0: invokeinterface net/minecraft/class_2561.getString ()Ljava/lang/String; 1
      // 0f5: ldc2_w -7393252508775157334
      // 0f8: lload 3
      // 0f9: pop2
      // 0fa: pop2
      // 0fb: checkcast java/lang/String
      // 0fe: invokestatic net/minecraft/class_2561.method_43470 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 101: ldc2_w -7392191385649942947
      // 104: lload 3
      // 105: pop2
      // 106: pop2
      // 107: getstatic net/minecraft/class_2583.field_24360 Lnet/minecraft/class_2583;
      // 10a: aload 2
      // 10b: ldc2_w -7392551119549247190
      // 10e: lload 3
      // 10f: pop2
      // 110: pop2
      // 111: getfield org/rusherhack/client/impl/Module_43DA93.ʁ Lorg/rusherhack/client/api/setting/ColorSetting;
      // 114: ldc2_w -7390545220970081648
      // 117: lload 3
      // 118: pop2
      // 119: pop2
      // 11a: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getValueRGB ()I
      // 11d: ldc2_w -7394580873840429587
      // 120: lload 3
      // 121: pop2
      // 122: pop2
      // 123: invokevirtual net/minecraft/class_2583.method_36139 (I)Lnet/minecraft/class_2583;
      // 126: ldc2_w -7393487181491899541
      // 129: lload 3
      // 12a: pop2
      // 12b: pop2
      // 12c: checkcast net/minecraft/class_2583
      // 12f: invokevirtual net/minecraft/class_5250.method_27696 (Lnet/minecraft/class_2583;)Lnet/minecraft/class_5250;
      // 132: areturn
      // 133: ldc2_w -7395326465380672491
      // 136: lload 3
      // 137: pop2
      // 138: pop2
      // 139: checkcast net/minecraft/class_151
      // 13c: invokestatic org/rusherhack/client/impl/Module_43DA93.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 13f: athrow
      // 140: aload 2
      // 141: ldc2_w -7391716843873260958
      // 144: lload 3
      // 145: pop2
      // 146: pop2
      // 147: getfield org/rusherhack/client/impl/Module_43DA93.č Lorg/rusherhack/core/setting/BooleanSetting;
      // 14a: ldc2_w -7390348169096857871
      // 14d: lload 3
      // 14e: pop2
      // 14f: pop2
      // 150: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 153: checkcast java/lang/Boolean
      // 156: ldc2_w -7390426770467036369
      // 159: lload 3
      // 15a: pop2
      // 15b: pop2
      // 15c: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 15f: iload 5
      // 161: ifeq 23c
      // 164: ifeq 21d
      // 167: goto 177
      // 16a: ldc2_w -7395326465380672491
      // 16d: lload 3
      // 16e: pop2
      // 16f: pop2
      // 170: checkcast net/minecraft/class_151
      // 173: invokestatic org/rusherhack/client/impl/Module_43DA93.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 176: athrow
      // 177: ldc2_w -7392281869948064373
      // 17a: lload 3
      // 17b: pop2
      // 17c: pop2
      // 17d: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 180: ldc2_w -7395487691746746881
      // 183: lload 3
      // 184: pop2
      // 185: pop2
      // 186: invokevirtual org/rusherhack/client/C_D4316F.Ӗ ()Lorg/rusherhack/client/impl/C_188B1C;
      // 189: aload 1
      // 18a: ldc2_w -7389808874484091370
      // 18d: lload 3
      // 18e: pop2
      // 18f: pop2
      // 190: checkcast java/lang/String
      // 193: invokevirtual org/rusherhack/client/impl/C_188B1C.isFriend (Ljava/lang/String;)Z
      // 196: iload 5
      // 198: ifeq 23c
      // 19b: goto 1ab
      // 19e: ldc2_w -7395326465380672491
      // 1a1: lload 3
      // 1a2: pop2
      // 1a3: pop2
      // 1a4: checkcast net/minecraft/class_151
      // 1a7: invokestatic org/rusherhack/client/impl/Module_43DA93.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1aa: athrow
      // 1ab: ifeq 21d
      // 1ae: goto 1be
      // 1b1: ldc2_w -7395326465380672491
      // 1b4: lload 3
      // 1b5: pop2
      // 1b6: pop2
      // 1b7: checkcast net/minecraft/class_151
      // 1ba: invokestatic org/rusherhack/client/impl/Module_43DA93.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1bd: athrow
      // 1be: aload 0
      // 1bf: ldc2_w -7390868264919498168
      // 1c2: lload 3
      // 1c3: pop2
      // 1c4: pop2
      // 1c5: invokeinterface net/minecraft/class_2561.getString ()Ljava/lang/String; 1
      // 1ca: ldc2_w -7393252508775157334
      // 1cd: lload 3
      // 1ce: pop2
      // 1cf: pop2
      // 1d0: checkcast java/lang/String
      // 1d3: invokestatic net/minecraft/class_2561.method_43470 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 1d6: ldc2_w -7392191385649942947
      // 1d9: lload 3
      // 1da: pop2
      // 1db: pop2
      // 1dc: getstatic net/minecraft/class_2583.field_24360 Lnet/minecraft/class_2583;
      // 1df: ldc2_w -7392398329431575406
      // 1e2: lload 3
      // 1e3: pop2
      // 1e4: pop2
      // 1e5: getstatic org/rusherhack/client/impl/Module_6E4AC5.ü Lorg/rusherhack/client/impl/Module_6E4AC5;
      // 1e8: ldc2_w -7390729855046927509
      // 1eb: lload 3
      // 1ec: pop2
      // 1ed: pop2
      // 1ee: getfield org/rusherhack/client/impl/Module_6E4AC5.ȶ Lorg/rusherhack/client/api/setting/ColorSetting;
      // 1f1: ldc2_w -7390545220970081648
      // 1f4: lload 3
      // 1f5: pop2
      // 1f6: pop2
      // 1f7: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getValueRGB ()I
      // 1fa: ldc2_w -7394580873840429587
      // 1fd: lload 3
      // 1fe: pop2
      // 1ff: pop2
      // 200: invokevirtual net/minecraft/class_2583.method_36139 (I)Lnet/minecraft/class_2583;
      // 203: ldc2_w -7393487181491899541
      // 206: lload 3
      // 207: pop2
      // 208: pop2
      // 209: checkcast net/minecraft/class_2583
      // 20c: invokevirtual net/minecraft/class_5250.method_27696 (Lnet/minecraft/class_2583;)Lnet/minecraft/class_5250;
      // 20f: areturn
      // 210: ldc2_w -7395326465380672491
      // 213: lload 3
      // 214: pop2
      // 215: pop2
      // 216: checkcast net/minecraft/class_151
      // 219: invokestatic org/rusherhack/client/impl/Module_43DA93.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 21c: athrow
      // 21d: aload 2
      // 21e: ldc2_w -7393008877777478988
      // 221: lload 3
      // 222: pop2
      // 223: pop2
      // 224: getfield org/rusherhack/client/impl/Module_43DA93.Ƞ Lorg/rusherhack/core/setting/BooleanSetting;
      // 227: ldc2_w -7390348169096857871
      // 22a: lload 3
      // 22b: pop2
      // 22c: pop2
      // 22d: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 230: checkcast java/lang/Boolean
      // 233: ldc2_w -7390426770467036369
      // 236: lload 3
      // 237: pop2
      // 238: pop2
      // 239: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 23c: iload 5
      // 23e: ifeq 31f
      // 241: ifeq 2fa
      // 244: goto 254
      // 247: ldc2_w -7395326465380672491
      // 24a: lload 3
      // 24b: pop2
      // 24c: pop2
      // 24d: checkcast net/minecraft/class_151
      // 250: invokestatic org/rusherhack/client/impl/Module_43DA93.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 253: athrow
      // 254: ldc2_w -7392281869948064373
      // 257: lload 3
      // 258: pop2
      // 259: pop2
      // 25a: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 25d: ldc2_w -7395487691746746881
      // 260: lload 3
      // 261: pop2
      // 262: pop2
      // 263: invokevirtual org/rusherhack/client/C_D4316F.Ӗ ()Lorg/rusherhack/client/impl/C_188B1C;
      // 266: aload 1
      // 267: ldc2_w -7393885012864606042
      // 26a: lload 3
      // 26b: pop2
      // 26c: pop2
      // 26d: checkcast java/lang/String
      // 270: invokevirtual org/rusherhack/client/impl/C_188B1C.isEnemy (Ljava/lang/String;)Z
      // 273: iload 5
      // 275: ifeq 31f
      // 278: goto 288
      // 27b: ldc2_w -7395326465380672491
      // 27e: lload 3
      // 27f: pop2
      // 280: pop2
      // 281: checkcast net/minecraft/class_151
      // 284: invokestatic org/rusherhack/client/impl/Module_43DA93.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 287: athrow
      // 288: ifeq 2fa
      // 28b: goto 29b
      // 28e: ldc2_w -7395326465380672491
      // 291: lload 3
      // 292: pop2
      // 293: pop2
      // 294: checkcast net/minecraft/class_151
      // 297: invokestatic org/rusherhack/client/impl/Module_43DA93.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 29a: athrow
      // 29b: aload 0
      // 29c: ldc2_w -7390868264919498168
      // 29f: lload 3
      // 2a0: pop2
      // 2a1: pop2
      // 2a2: invokeinterface net/minecraft/class_2561.getString ()Ljava/lang/String; 1
      // 2a7: ldc2_w -7393252508775157334
      // 2aa: lload 3
      // 2ab: pop2
      // 2ac: pop2
      // 2ad: checkcast java/lang/String
      // 2b0: invokestatic net/minecraft/class_2561.method_43470 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 2b3: ldc2_w -7392191385649942947
      // 2b6: lload 3
      // 2b7: pop2
      // 2b8: pop2
      // 2b9: getstatic net/minecraft/class_2583.field_24360 Lnet/minecraft/class_2583;
      // 2bc: ldc2_w -7392398329431575406
      // 2bf: lload 3
      // 2c0: pop2
      // 2c1: pop2
      // 2c2: getstatic org/rusherhack/client/impl/Module_6E4AC5.ü Lorg/rusherhack/client/impl/Module_6E4AC5;
      // 2c5: ldc2_w -7392358551527566002
      // 2c8: lload 3
      // 2c9: pop2
      // 2ca: pop2
      // 2cb: getfield org/rusherhack/client/impl/Module_6E4AC5.Ȃ Lorg/rusherhack/client/api/setting/ColorSetting;
      // 2ce: ldc2_w -7390545220970081648
      // 2d1: lload 3
      // 2d2: pop2
      // 2d3: pop2
      // 2d4: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getValueRGB ()I
      // 2d7: ldc2_w -7394580873840429587
      // 2da: lload 3
      // 2db: pop2
      // 2dc: pop2
      // 2dd: invokevirtual net/minecraft/class_2583.method_36139 (I)Lnet/minecraft/class_2583;
      // 2e0: ldc2_w -7393487181491899541
      // 2e3: lload 3
      // 2e4: pop2
      // 2e5: pop2
      // 2e6: checkcast net/minecraft/class_2583
      // 2e9: invokevirtual net/minecraft/class_5250.method_27696 (Lnet/minecraft/class_2583;)Lnet/minecraft/class_5250;
      // 2ec: areturn
      // 2ed: ldc2_w -7395326465380672491
      // 2f0: lload 3
      // 2f1: pop2
      // 2f2: pop2
      // 2f3: checkcast net/minecraft/class_151
      // 2f6: invokestatic org/rusherhack/client/impl/Module_43DA93.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2f9: athrow
      // 2fa: aload 2
      // 2fb: ldc2_w -7394359927213170621
      // 2fe: lload 3
      // 2ff: pop2
      // 300: pop2
      // 301: getfield org/rusherhack/client/impl/Module_43DA93.Ū Lorg/rusherhack/client/api/setting/ColorSetting;
      // 304: ldc2_w -7389755635370484803
      // 307: lload 3
      // 308: pop2
      // 309: pop2
      // 30a: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getValue ()Ljava/awt/Color;
      // 30d: ldc2_w -7395107260555457317
      // 310: lload 3
      // 311: pop2
      // 312: pop2
      // 313: getstatic java/awt/Color.WHITE Ljava/awt/Color;
      // 316: ldc2_w -7394211823745119774
      // 319: lload 3
      // 31a: pop2
      // 31b: pop2
      // 31c: invokevirtual java/awt/Color.equals (Ljava/lang/Object;)Z
      // 31f: ifeq 331
      // 322: aload 0
      // 323: areturn
      // 324: ldc2_w -7395326465380672491
      // 327: lload 3
      // 328: pop2
      // 329: pop2
      // 32a: checkcast net/minecraft/class_151
      // 32d: invokestatic org/rusherhack/client/impl/Module_43DA93.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 330: athrow
      // 331: aload 0
      // 332: ldc2_w -7392191385649942947
      // 335: lload 3
      // 336: pop2
      // 337: pop2
      // 338: getstatic net/minecraft/class_2583.field_24360 Lnet/minecraft/class_2583;
      // 33b: aload 2
      // 33c: ldc2_w -7394359927213170621
      // 33f: lload 3
      // 340: pop2
      // 341: pop2
      // 342: getfield org/rusherhack/client/impl/Module_43DA93.Ū Lorg/rusherhack/client/api/setting/ColorSetting;
      // 345: ldc2_w -7390545220970081648
      // 348: lload 3
      // 349: pop2
      // 34a: pop2
      // 34b: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getValueRGB ()I
      // 34e: ldc2_w -7394580873840429587
      // 351: lload 3
      // 352: pop2
      // 353: pop2
      // 354: invokevirtual net/minecraft/class_2583.method_36139 (I)Lnet/minecraft/class_2583;
      // 357: ldc2_w -7393487181491899541
      // 35a: lload 3
      // 35b: pop2
      // 35c: pop2
      // 35d: checkcast net/minecraft/class_2583
      // 360: invokevirtual net/minecraft/class_5250.method_27696 (Lnet/minecraft/class_2583;)Lnet/minecraft/class_5250;
      // 363: areturn
   }

   @Override
   public void onEnable() {
      long var1 = a ^ 85379890688706L;
      int var10001 = 5 >> 3;
      boolean var10003 = true;
      long var10002 = -4368212604263250522L;
      this.º = (boolean)var10001;
   }

   @Subscribe
   private void ʗ(EventKeyboard param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_43DA93.a J
      // 003: ldc2_w 27332619418676
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -3633840825509850144
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_95FCAA.Ӆ ()I
      // 011: istore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 1
      // 018: ldc2_w -3630757710558962097
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/client/impl/Module_43DA93.Ȋ Lorg/rusherhack/core/setting/BooleanSetting;
      // 021: ldc2_w -3638222223152274941
      // 024: lload 2
      // 025: pop2
      // 026: pop2
      // 027: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 02a: checkcast java/lang/Boolean
      // 02d: ldc2_w -3630557335139633187
      // 030: lload 2
      // 031: pop2
      // 032: pop2
      // 033: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 036: iload 4
      // 038: ifeq 078
      // 03b: ifne 06e
      // 03e: goto 04e
      // 041: ldc2_w -3626311840983234329
      // 044: lload 2
      // 045: pop2
      // 046: pop2
      // 047: checkcast net/minecraft/class_151
      // 04a: invokestatic org/rusherhack/client/impl/Module_43DA93.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 04d: athrow
      // 04e: aload 1
      // 04f: bipush 3
      // 050: bipush 4
      // 051: iand
      // 052: bipush 1
      // 053: dup
      // 054: pop2
      // 055: ldc2_w -3632530526526682288
      // 058: lload 2
      // 059: pop2
      // 05a: pop2
      // 05b: putfield org/rusherhack/client/impl/Module_43DA93.º Z
      // 05e: goto 06e
      // 061: ldc2_w -3626311840983234329
      // 064: lload 2
      // 065: pop2
      // 066: pop2
      // 067: checkcast net/minecraft/class_151
      // 06a: invokestatic org/rusherhack/client/impl/Module_43DA93.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 06d: athrow
      // 06e: aload 0
      // 06f: ldc2_w -3633633415034260558
      // 072: lload 2
      // 073: pop2
      // 074: pop2
      // 075: invokevirtual org/rusherhack/client/api/events/client/input/EventKeyboard.getAction ()I
      // 078: bipush 3
      // 079: bipush 1
      // 07a: ishr
      // 07b: dup
      // 07c: dup
      // 07d: pop2
      // 07e: iload 4
      // 080: ifeq 0d3
      // 083: if_icmpeq 097
      // 086: goto 096
      // 089: ldc2_w -3626311840983234329
      // 08c: lload 2
      // 08d: pop2
      // 08e: pop2
      // 08f: checkcast net/minecraft/class_151
      // 092: invokestatic org/rusherhack/client/impl/Module_43DA93.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 095: athrow
      // 096: return
      // 097: aload 0
      // 098: ldc2_w -3634309381411062035
      // 09b: lload 2
      // 09c: pop2
      // 09d: pop2
      // 09e: invokevirtual org/rusherhack/client/api/events/client/input/EventKeyboard.getKey ()I
      // 0a1: ldc2_w -3625450867061661671
      // 0a4: lload 2
      // 0a5: pop2
      // 0a6: pop2
      // 0a7: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0aa: ldc2_w -3626438695796630084
      // 0ad: lload 2
      // 0ae: pop2
      // 0af: pop2
      // 0b0: getfield net/minecraft/class_310.field_1690 Lnet/minecraft/class_315;
      // 0b3: ldc2_w -3630396465707930933
      // 0b6: lload 2
      // 0b7: pop2
      // 0b8: pop2
      // 0b9: getfield net/minecraft/class_315.field_1907 Lnet/minecraft/class_304;
      // 0bc: checkcast org/rusherhack/client/api/accessors/client/IMixinKeyMapping
      // 0bf: ldc2_w -3637875225450227952
      // 0c2: lload 2
      // 0c3: pop2
      // 0c4: pop2
      // 0c5: invokeinterface org/rusherhack/client/api/accessors/client/IMixinKeyMapping.getKey ()Lnet/minecraft/class_3675$class_306; 1
      // 0ca: ldc2_w -3631111467832798222
      // 0cd: lload 2
      // 0ce: pop2
      // 0cf: pop2
      // 0d0: invokevirtual net/minecraft/class_3675$class_306.method_1444 ()I
      // 0d3: if_icmpne 12c
      // 0d6: aload 1
      // 0d7: dup
      // 0d8: ldc2_w -3632530526526682288
      // 0db: lload 2
      // 0dc: pop2
      // 0dd: pop2
      // 0de: getfield org/rusherhack/client/impl/Module_43DA93.º Z
      // 0e1: iload 4
      // 0e3: ifeq 120
      // 0e6: goto 0f6
      // 0e9: ldc2_w -3626311840983234329
      // 0ec: lload 2
      // 0ed: pop2
      // 0ee: pop2
      // 0ef: checkcast net/minecraft/class_151
      // 0f2: invokestatic org/rusherhack/client/impl/Module_43DA93.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0f5: athrow
      // 0f6: ifne 11f
      // 0f9: goto 109
      // 0fc: ldc2_w -3626311840983234329
      // 0ff: lload 2
      // 100: pop2
      // 101: pop2
      // 102: checkcast net/minecraft/class_151
      // 105: invokestatic org/rusherhack/client/impl/Module_43DA93.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 108: athrow
      // 109: bipush 5
      // 10a: bipush 2
      // 10b: ishr
      // 10c: dup
      // 10d: dup
      // 10e: pop2
      // 10f: goto 123
      // 112: ldc2_w -3626311840983234329
      // 115: lload 2
      // 116: pop2
      // 117: pop2
      // 118: checkcast net/minecraft/class_151
      // 11b: invokestatic org/rusherhack/client/impl/Module_43DA93.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 11e: athrow
      // 11f: bipush 0
      // 120: bipush 1
      // 121: dup
      // 122: pop2
      // 123: ldc2_w -3632530526526682288
      // 126: lload 2
      // 127: pop2
      // 128: pop2
      // 129: putfield org/rusherhack/client/impl/Module_43DA93.º Z
      // 12c: return
   }

   public List<class_640> ȹ(List<class_640> param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_43DA93.a J
      // 003: ldc2_w 49884973698455
      // 006: lxor
      // 007: lstore 2
      // 008: aload 0
      // 009: aload 1
      // 00a: astore 0
      // 00b: astore 1
      // 00c: ldc2_w -274380374877052349
      // 00f: lload 2
      // 010: pop2
      // 011: pop2
      // 012: invokestatic org/rusherhack/client/impl/C_95FCAA.Ӆ ()I
      // 015: new java/util/ArrayList
      // 018: dup
      // 019: aload 0
      // 01a: invokespecial java/util/ArrayList.<init> (Ljava/util/Collection;)V
      // 01d: astore 0
      // 01e: istore 4
      // 020: aload 1
      // 021: ldc2_w -274685921054471274
      // 024: lload 2
      // 025: pop2
      // 026: pop2
      // 027: getfield org/rusherhack/client/impl/Module_43DA93.ɺ Lorg/rusherhack/core/setting/EnumSetting;
      // 02a: ldc2_w -278865083593747552
      // 02d: lload 2
      // 02e: pop2
      // 02f: pop2
      // 030: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 033: checkcast org/rusherhack/client/impl/Enum_13B799
      // 036: ldc2_w -273570366230838051
      // 039: lload 2
      // 03a: pop2
      // 03b: pop2
      // 03c: getstatic org/rusherhack/client/impl/Enum_13B799.FRIENDS Lorg/rusherhack/client/impl/Enum_13B799;
      // 03f: ldc2_w -271399463155541712
      // 042: lload 2
      // 043: pop2
      // 044: pop2
      // 045: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 048: iload 4
      // 04a: ifeq 155
      // 04d: ifeq 136
      // 050: goto 060
      // 053: ldc2_w -283738789978310332
      // 056: lload 2
      // 057: pop2
      // 058: pop2
      // 059: checkcast net/minecraft/class_151
      // 05c: invokestatic org/rusherhack/client/impl/Module_43DA93.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 05f: athrow
      // 060: new java/util/ArrayList
      // 063: dup
      // 064: invokespecial java/util/ArrayList.<init> ()V
      // 067: astore 5
      // 069: aload 0
      // 06a: ldc2_w -270396473467669881
      // 06d: lload 2
      // 06e: pop2
      // 06f: pop2
      // 070: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 075: astore 6
      // 077: aload 6
      // 079: ldc2_w -274051098998632979
      // 07c: lload 2
      // 07d: pop2
      // 07e: pop2
      // 07f: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 084: ifeq 10d
      // 087: aload 6
      // 089: ldc2_w -272487535783085662
      // 08c: lload 2
      // 08d: pop2
      // 08e: pop2
      // 08f: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 094: checkcast net/minecraft/class_640
      // 097: astore 7
      // 099: ldc2_w -272425859505714982
      // 09c: lload 2
      // 09d: pop2
      // 09e: pop2
      // 09f: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 0a2: ldc2_w -284707603340183378
      // 0a5: lload 2
      // 0a6: pop2
      // 0a7: pop2
      // 0a8: invokevirtual org/rusherhack/client/C_D4316F.Ӗ ()Lorg/rusherhack/client/impl/C_188B1C;
      // 0ab: aload 7
      // 0ad: ldc2_w -284454318156318149
      // 0b0: lload 2
      // 0b1: pop2
      // 0b2: pop2
      // 0b3: invokevirtual net/minecraft/class_640.method_2966 ()Lcom/mojang/authlib/GameProfile;
      // 0b6: ldc2_w -272641501509334534
      // 0b9: lload 2
      // 0ba: pop2
      // 0bb: pop2
      // 0bc: invokevirtual com/mojang/authlib/GameProfile.name ()Ljava/lang/String;
      // 0bf: ldc2_w -278256522952191161
      // 0c2: lload 2
      // 0c3: pop2
      // 0c4: pop2
      // 0c5: checkcast java/lang/String
      // 0c8: invokevirtual org/rusherhack/client/impl/C_188B1C.isFriend (Ljava/lang/String;)Z
      // 0cb: iload 4
      // 0cd: ifeq 11e
      // 0d0: iload 4
      // 0d2: ifeq 107
      // 0d5: goto 0e5
      // 0d8: ldc2_w -283738789978310332
      // 0db: lload 2
      // 0dc: pop2
      // 0dd: pop2
      // 0de: checkcast net/minecraft/class_151
      // 0e1: invokestatic org/rusherhack/client/impl/Module_43DA93.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e4: athrow
      // 0e5: ifeq 077
      // 0e8: goto 0f8
      // 0eb: ldc2_w -283738789978310332
      // 0ee: lload 2
      // 0ef: pop2
      // 0f0: pop2
      // 0f1: checkcast net/minecraft/class_151
      // 0f4: invokestatic org/rusherhack/client/impl/Module_43DA93.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0f7: athrow
      // 0f8: aload 5
      // 0fa: aload 7
      // 0fc: ldc2_w -284181053788017428
      // 0ff: lload 2
      // 100: pop2
      // 101: pop2
      // 102: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 107: pop
      // 108: iload 4
      // 10a: ifne 077
      // 10d: aload 0
      // 10e: aload 5
      // 110: ldc2_w -272896047833658351
      // 113: lload 2
      // 114: pop2
      // 115: pop2
      // 116: checkcast java/util/Collection
      // 119: invokeinterface java/util/List.removeAll (Ljava/util/Collection;)Z 2
      // 11e: aload 0
      // 11f: bipush 2
      // 120: bipush 5
      // 121: iand
      // 122: bipush 1
      // 123: dup
      // 124: pop2
      // 125: aload 5
      // 127: ldc2_w -271633365586770067
      // 12a: lload 2
      // 12b: pop2
      // 12c: pop2
      // 12d: checkcast java/util/Collection
      // 130: invokeinterface java/util/List.addAll (ILjava/util/Collection;)Z 3
      // 135: pop2
      // 136: aload 1
      // 137: ldc2_w -284120581382058103
      // 13a: lload 2
      // 13b: pop2
      // 13c: pop2
      // 13d: getfield org/rusherhack/client/impl/Module_43DA93.ſ Lorg/rusherhack/core/setting/BooleanSetting;
      // 140: ldc2_w -278865083593747552
      // 143: lload 2
      // 144: pop2
      // 145: pop2
      // 146: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 149: checkcast java/lang/Boolean
      // 14c: ldc2_w -270604295141783938
      // 14f: lload 2
      // 150: pop2
      // 151: pop2
      // 152: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 155: iload 4
      // 157: ifeq 1b2
      // 15a: ifeq 193
      // 15d: goto 16d
      // 160: ldc2_w -283738789978310332
      // 163: lload 2
      // 164: pop2
      // 165: pop2
      // 166: checkcast net/minecraft/class_151
      // 169: invokestatic org/rusherhack/client/impl/Module_43DA93.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 16c: athrow
      // 16d: aload 0
      // 16e: aload 1
      // 16f: invokedynamic test (Lorg/rusherhack/client/impl/Module_43DA93;)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, org/rusherhack/client/impl/Module_43DA93.lambda$getTablistPlayers$1 (Lnet/minecraft/class_640;)Z, (Lnet/minecraft/class_640;)Z ]
      // 174: ldc2_w -270978142284928989
      // 177: lload 2
      // 178: pop2
      // 179: pop2
      // 17a: checkcast java/util/function/Predicate
      // 17d: invokeinterface java/util/Collection.removeIf (Ljava/util/function/Predicate;)Z 2
      // 182: pop
      // 183: goto 193
      // 186: ldc2_w -283738789978310332
      // 189: lload 2
      // 18a: pop2
      // 18b: pop2
      // 18c: checkcast net/minecraft/class_151
      // 18f: invokestatic org/rusherhack/client/impl/Module_43DA93.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 192: athrow
      // 193: aload 1
      // 194: ldc2_w -274685921054471274
      // 197: lload 2
      // 198: pop2
      // 199: pop2
      // 19a: getfield org/rusherhack/client/impl/Module_43DA93.ɺ Lorg/rusherhack/core/setting/EnumSetting;
      // 19d: ldc2_w -278865083593747552
      // 1a0: lload 2
      // 1a1: pop2
      // 1a2: pop2
      // 1a3: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1a6: checkcast org/rusherhack/client/impl/Enum_13B799
      // 1a9: ldc2_w -271828907231078781
      // 1ac: lload 2
      // 1ad: pop2
      // 1ae: pop2
      // 1af: invokevirtual java/lang/Enum.ordinal ()I
      // 1b2: lookupswitch 111 2 2 67 3 26
      // 1cc: aload 0
      // 1cd: dup
      // 1ce: ldc2_w -284051034662476410
      // 1d1: lload 2
      // 1d2: pop2
      // 1d3: pop2
      // 1d4: getstatic org/rusherhack/client/impl/Module_43DA93.օ Ljava/util/Comparator;
      // 1d7: ldc2_w -284348798249920000
      // 1da: lload 2
      // 1db: pop2
      // 1dc: pop2
      // 1dd: checkcast java/util/Comparator
      // 1e0: invokeinterface java/util/List.sort (Ljava/util/Comparator;)V 2
      // 1e5: goto 222
      // 1e8: ldc2_w -283738789978310332
      // 1eb: lload 2
      // 1ec: pop2
      // 1ed: pop2
      // 1ee: checkcast net/minecraft/class_151
      // 1f1: invokestatic org/rusherhack/client/impl/Module_43DA93.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1f4: athrow
      // 1f5: aload 0
      // 1f6: bipush 0
      // 1f7: ifne 1f6
      // 1fa: ldc2_w -278772425388627335
      // 1fd: lload 2
      // 1fe: pop2
      // 1ff: pop2
      // 200: getstatic org/rusherhack/client/impl/Module_43DA93.Ҟ Ljava/util/Comparator;
      // 203: ldc2_w -284348798249920000
      // 206: lload 2
      // 207: pop2
      // 208: pop2
      // 209: checkcast java/util/Comparator
      // 20c: invokeinterface java/util/List.sort (Ljava/util/Comparator;)V 2
      // 211: goto 221
      // 214: ldc2_w -283738789978310332
      // 217: lload 2
      // 218: pop2
      // 219: pop2
      // 21a: checkcast net/minecraft/class_151
      // 21d: invokestatic org/rusherhack/client/impl/Module_43DA93.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 220: athrow
      // 221: aload 0
      // 222: bipush 0
      // 223: bipush 1
      // 224: dup
      // 225: pop2
      // 226: aload 1
      // 227: ldc2_w -283833877092233715
      // 22a: lload 2
      // 22b: pop2
      // 22c: pop2
      // 22d: getfield org/rusherhack/client/impl/Module_43DA93.ϯ Lorg/rusherhack/core/setting/NumberSetting;
      // 230: ldc2_w -278865083593747552
      // 233: lload 2
      // 234: pop2
      // 235: pop2
      // 236: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 239: checkcast java/lang/Integer
      // 23c: ldc2_w -273375444639833244
      // 23f: lload 2
      // 240: pop2
      // 241: pop2
      // 242: invokevirtual java/lang/Integer.intValue ()I
      // 245: bipush 3
      // 246: bipush 3
      // 247: ixor
      // 248: bipush 1
      // 249: dup
      // 24a: pop2
      // 24b: aload 0
      // 24c: ldc2_w -270659417797429656
      // 24f: lload 2
      // 250: pop2
      // 251: pop2
      // 252: invokeinterface java/util/List.size ()I 1
      // 257: ldc2_w -273065782571465088
      // 25a: lload 2
      // 25b: pop2
      // 25c: pop2
      // 25d: invokestatic org/rusherhack/core/utils/MathUtils.clamp (III)I
      // 260: ldc2_w -271449572810711448
      // 263: lload 2
      // 264: pop2
      // 265: pop2
      // 266: invokeinterface java/util/List.subList (II)Ljava/util/List; 3
      // 26b: areturn
   }

   static {
      long var20 = a ^ 88247873654520L;
      b();
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var20 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)((int)(var20 << var12 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[19];
      int var16 = 0;
      String var15 = "N]!Üæ\u009fòØDl)\u0011c1i¯\u0018³Öc·þä4£¶÷G\u0089\u0004?\u0011¬ú\u0089\u001c\u0011R\u008cÑy\u0010WRN\u0003ÚS¿z\u0082\u0094?\u001cþ\u0013I\f\u0010º)^W\u0016Ð\u0082\u009e]+Ç\u0005Ä7Y\u008e\u0010nGú\u0001»M\u00127\u0099ZnÒTæ÷± ÖÆ\u0095§\u00806EßP4ç\u0006\u008cÈ¾5:\u0084\u009aw,qJRRûp4'Ô\u001aB8\u008døqoI\u0014\u0016£[Ç¢©6ò\rDQÿè\u0095FQEÚ\u0089jK\u0085t\u000e¥\u0098µ¹C4&\u00adÜý\u009fn\u0004;Ìoçæ§D\u0004ñ\u0013ãôÇ\u0018»ñ\n~¸\u0015\u008cê\n\u0094ò\u0081INfÊÆa\u0017\u0091\u0006\tkj`\u0011êÉ'ýÑ)¶\n]Ó¿'ÐØ|Ü\u0086¶·oJí\b1¿N-\u0002\u0086ö\u0096ç!Þ-¶%¢y\u0018a,\n\u0082«(\u0097ß\u009c´\u0097Rô¬ã%Ô:q\\:\u0012\u0080\u0019 \u0013(Â\u0087\u0080ä\u0088\u0083Ü|ó¢I\u001d~wXy¤\u0017þ\u009e ¬1\rÕXHC\u0010&czß\u008f\u009cÞjÛ\u009e6\u0012 PRU\u0010\u007fj\u0002\r¥à2w\u007f\u0080êDlSGÀ\u00101u+«\u008a¼\u0094xb`å0Ý½ÔÝ\u0010¿#jê /\"_9¥}Ëâvì¨\u0010\fH\u009c/\u000bîÃ|Íä\tÓ\u008eæ\u0006¨\u0010îNíÿP\u0011ð^ÂûÒ*\u0018\u0095\u0003´\u0010>÷e½ü\u0015\u0094\b\u00982\u0003ö0ÖÞJ\u0018q,ïâè;\u0007Ù\u009d\u009aú#íMf\\éâ½\u001fî\u0007PÑ";
      int var17 = "N]!Üæ\u009fòØDl)\u0011c1i¯\u0018³Öc·þä4£¶÷G\u0089\u0004?\u0011¬ú\u0089\u001c\u0011R\u008cÑy\u0010WRN\u0003ÚS¿z\u0082\u0094?\u001cþ\u0013I\f\u0010º)^W\u0016Ð\u0082\u009e]+Ç\u0005Ä7Y\u008e\u0010nGú\u0001»M\u00127\u0099ZnÒTæ÷± ÖÆ\u0095§\u00806EßP4ç\u0006\u008cÈ¾5:\u0084\u009aw,qJRRûp4'Ô\u001aB8\u008døqoI\u0014\u0016£[Ç¢©6ò\rDQÿè\u0095FQEÚ\u0089jK\u0085t\u000e¥\u0098µ¹C4&\u00adÜý\u009fn\u0004;Ìoçæ§D\u0004ñ\u0013ãôÇ\u0018»ñ\n~¸\u0015\u008cê\n\u0094ò\u0081INfÊÆa\u0017\u0091\u0006\tkj`\u0011êÉ'ýÑ)¶\n]Ó¿'ÐØ|Ü\u0086¶·oJí\b1¿N-\u0002\u0086ö\u0096ç!Þ-¶%¢y\u0018a,\n\u0082«(\u0097ß\u009c´\u0097Rô¬ã%Ô:q\\:\u0012\u0080\u0019 \u0013(Â\u0087\u0080ä\u0088\u0083Ü|ó¢I\u001d~wXy¤\u0017þ\u009e ¬1\rÕXHC\u0010&czß\u008f\u009cÞjÛ\u009e6\u0012 PRU\u0010\u007fj\u0002\r¥à2w\u007f\u0080êDlSGÀ\u00101u+«\u008a¼\u0094xb`å0Ý½ÔÝ\u0010¿#jê /\"_9¥}Ëâvì¨\u0010\fH\u009c/\u000bîÃ|Íä\tÓ\u008eæ\u0006¨\u0010îNíÿP\u0011ð^ÂûÒ*\u0018\u0095\u0003´\u0010>÷e½ü\u0015\u0094\b\u00982\u0003ö0ÖÞJ\u0018q,ïâè;\u0007Ù\u009d\u009aú#íMf\\éâ½\u001fî\u0007PÑ"
         .length();
      char var14 = 16;
      int var24 = -1;

      label54:
      while (true) {
         String var25 = var15.substring(++var24, var24 + var14);
         int var10001 = -1;

         while (true) {
            byte[] var19 = var11.doFinal(var25.getBytes("ISO-8859-1"));
            String var40 = a(var19).intern();
            switch (var10001) {
               case 0:
                  var18[var16++] = var40;
                  if ((var24 += var14) >= var17) {
                     b = var18;
                     c = new String[19];
                     i = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var20 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var20 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[9];
                     int var3 = 0;
                     String var4 = "\u0003ì\rb>°ân|\t=¹I_\u0087A`!.Þ\u0097!D\u0097\u001a\u0015\u001d?]ÖvU\u0003 ÒÒý\u0080Åa%ïaÞO<\u0014OÎ±Ú\u001fÐne#";
                     int var5 = "\u0003ì\rb>°ân|\t=¹I_\u0087A`!.Þ\u0097!D\u0097\u001a\u0015\u001d?]ÖvU\u0003 ÒÒý\u0080Åa%ïaÞO<\u0014OÎ±Ú\u001fÐne#".length();
                     byte var2 = 0;

                     label36:
                     while (true) {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        long[] var28 = var6;
                        var10001 = var3++;
                        long var44 = ((long)var7[0] & 255L) << 56
                           | ((long)var7[1] & 255L) << 48
                           | ((long)var7[2] & 255L) << 40
                           | ((long)var7[3] & 255L) << 32
                           | ((long)var7[4] & 255L) << 24
                           | ((long)var7[5] & 255L) << 16
                           | ((long)var7[6] & 255L) << 8
                           | (long)var7[7] & 255L;
                        byte var47 = -1;

                        while (true) {
                           long var8 = var44;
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
                           long var49 = ((long)var10[0] & 255L) << 56
                              | ((long)var10[1] & 255L) << 48
                              | ((long)var10[2] & 255L) << 40
                              | ((long)var10[3] & 255L) << 32
                              | ((long)var10[4] & 255L) << 24
                              | ((long)var10[5] & 255L) << 16
                              | ((long)var10[6] & 255L) << 8
                              | (long)var10[7] & 255L;
                           switch (var47) {
                              case 0:
                                 var28[var10001] = var49;
                                 if (var2 >= var5) {
                                    f = var6;
                                    g = new Integer[9];
                                    Function var29 = class_640::method_2959;
                                    long var37 = -4655756257505069331L;
                                    Ҟ = Comparator.comparing(var29);
                                    Function var30 = var0x -> {
                                       long var1x = a ^ 110329886456937L;
                                       long var10000x = 5616748664908865604L;
                                       long var10001x = 5606130771454977125L;
                                       class_327 var3x = Globals.mc.field_1772;
                                       var10001x = 5616748664908865604L;
                                       long var10002x = 5606755498905838162L;
                                       var10002x = 5616585614625403987L;
                                       class_355 var6x = Globals.mc.field_1705.method_1750();
                                       long var10003x = 5606301594665474834L;
                                       class_2561 var7x = var6x.method_1918(var0x);
                                       var10002x = 5604482861486592723L;
                                       String var8x = var7x.getString();
                                       var10002x = 5611298112722550260L;
                                       int var4x = var3x.method_1727(var8x);
                                       var10001x = 5611131252536020435L;
                                       return var4x;
                                    };
                                    long var38 = -4655756257505069331L;
                                    օ = Comparator.comparing(var30);
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var49;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "§@\u009fæ\u0089\u0005\u0016\u001fö\u0005Q´7©\u0087N";
                                 var5 = "§@\u009fæ\u0089\u0005\u0016\u001fö\u0005Q´7©\u0087N".length();
                                 var2 = 0;
                           }

                           byte var36 = var2;
                           var2 += 8;
                           var7 = var4.substring(var36, var2).getBytes("ISO-8859-1");
                           var28 = var6;
                           var10001 = var3++;
                           var44 = ((long)var7[0] & 255L) << 56
                              | ((long)var7[1] & 255L) << 48
                              | ((long)var7[2] & 255L) << 40
                              | ((long)var7[3] & 255L) << 32
                              | ((long)var7[4] & 255L) << 24
                              | ((long)var7[5] & 255L) << 16
                              | ((long)var7[6] & 255L) << 8
                              | (long)var7[7] & 255L;
                           var47 = 0;
                        }
                     }
                  }

                  var14 = var15.charAt(var24);
                  break;
               default:
                  var18[var16++] = var40;
                  if ((var24 += var14) < var17) {
                     var14 = var15.charAt(var24);
                     continue label54;
                  }

                  var15 = "ú¶B\u001f\u009e`{2(Z_\u001a\u0010\fÑÀ\u0010\u0010Û\u0019ê·%5ÆÀb\u0010(\u008fk\u001f%";
                  var17 = "ú¶B\u001f\u009e`{2(Z_\u001a\u0010\fÑÀ\u0010\u0010Û\u0019ê·%5ÆÀb\u0010(\u008fk\u001f%".length();
                  var14 = 16;
                  var24 = -1;
            }

            var25 = var15.substring(++var24, var24 + var14);
            var10001 = 0;
         }
      }
   }

   @Subscribe
   private void С(C_3EE415 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_43DA93.a J
      // 03: ldc2_w 94490632689395
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 7445408222754440790
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_95FCAA.ǘ ()I
      // 11: istore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 0
      // 18: ldc2_w 7445728691775990499
      // 1b: lload 2
      // 1c: pop2
      // 1d: pop2
      // 1e: invokevirtual org/rusherhack/client/impl/events/game/C_B136F3.Ŷ ()Lnet/minecraft/class_304;
      // 21: ldc2_w 7451349132459035358
      // 24: lload 2
      // 25: pop2
      // 26: pop2
      // 27: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2a: ldc2_w 7452050093353809787
      // 2d: lload 2
      // 2e: pop2
      // 2f: pop2
      // 30: getfield net/minecraft/class_310.field_1690 Lnet/minecraft/class_315;
      // 33: ldc2_w 7447107212481101836
      // 36: lload 2
      // 37: pop2
      // 38: pop2
      // 39: getfield net/minecraft/class_315.field_1907 Lnet/minecraft/class_304;
      // 3c: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 3f: iload 4
      // 41: ifne 86
      // 44: ifeq db
      // 47: goto 57
      // 4a: ldc2_w 7452205849003188768
      // 4d: lload 2
      // 4e: pop2
      // 4f: pop2
      // 50: checkcast net/minecraft/class_151
      // 53: invokestatic org/rusherhack/client/impl/Module_43DA93.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 56: athrow
      // 57: aload 1
      // 58: ldc2_w 7447748936948118664
      // 5b: lload 2
      // 5c: pop2
      // 5d: pop2
      // 5e: getfield org/rusherhack/client/impl/Module_43DA93.Ȋ Lorg/rusherhack/core/setting/BooleanSetting;
      // 61: ldc2_w 7441421036095604932
      // 64: lload 2
      // 65: pop2
      // 66: pop2
      // 67: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 6a: checkcast java/lang/Boolean
      // 6d: ldc2_w 7447518359863336218
      // 70: lload 2
      // 71: pop2
      // 72: pop2
      // 73: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 76: goto 86
      // 79: ldc2_w 7452205849003188768
      // 7c: lload 2
      // 7d: pop2
      // 7e: pop2
      // 7f: checkcast net/minecraft/class_151
      // 82: invokestatic org/rusherhack/client/impl/Module_43DA93.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 85: athrow
      // 86: iload 4
      // 88: ifne b8
      // 8b: ifeq db
      // 8e: goto 9e
      // 91: ldc2_w 7452205849003188768
      // 94: lload 2
      // 95: pop2
      // 96: pop2
      // 97: checkcast net/minecraft/class_151
      // 9a: invokestatic org/rusherhack/client/impl/Module_43DA93.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 9d: athrow
      // 9e: aload 1
      // 9f: ldc2_w 7444984069501739415
      // a2: lload 2
      // a3: pop2
      // a4: pop2
      // a5: getfield org/rusherhack/client/impl/Module_43DA93.º Z
      // a8: goto b8
      // ab: ldc2_w 7452205849003188768
      // ae: lload 2
      // af: pop2
      // b0: pop2
      // b1: checkcast net/minecraft/class_151
      // b4: invokestatic org/rusherhack/client/impl/Module_43DA93.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // b7: athrow
      // b8: ifeq db
      // bb: aload 0
      // bc: bipush 3
      // bd: bipush 1
      // be: ishr
      // bf: dup
      // c0: dup
      // c1: pop2
      // c2: ldc2_w 7446646824711081742
      // c5: lload 2
      // c6: pop2
      // c7: pop2
      // c8: invokevirtual org/rusherhack/client/impl/events/game/C_3EE415.Ļ (Z)V
      // cb: goto db
      // ce: ldc2_w 7452205849003188768
      // d1: lload 2
      // d2: pop2
      // d3: pop2
      // d4: checkcast net/minecraft/class_151
      // d7: invokestatic org/rusherhack/client/impl/Module_43DA93.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // da: athrow
      // db: return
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 22497;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_43DA93", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_43DA93" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 1917;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_43DA93", var14);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_43DA93" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 47;
               case 1 -> 20;
               case 2 -> 19;
               case 3 -> 51;
               case 4 -> 30;
               case 5 -> 60;
               case 6 -> 14;
               case 7 -> 6;
               case 8 -> 27;
               case 9 -> 13;
               case 10 -> 15;
               case 11 -> 32;
               case 12 -> 0;
               case 13 -> 5;
               case 14 -> 37;
               case 15 -> 50;
               case 16 -> 2;
               case 17 -> 12;
               case 18 -> 40;
               case 19 -> 49;
               case 20 -> 25;
               case 21 -> 4;
               case 22 -> 24;
               case 23 -> 8;
               case 24 -> 45;
               case 25 -> 48;
               case 26 -> 62;
               case 27 -> 22;
               case 28 -> 43;
               case 29 -> 17;
               case 30 -> 56;
               case 31 -> 44;
               case 32 -> 35;
               case 33 -> 53;
               case 34 -> 28;
               case 35 -> 11;
               case 36 -> 10;
               case 37 -> 29;
               case 38 -> 55;
               case 39 -> 34;
               case 40 -> 31;
               case 41 -> 61;
               case 42 -> 54;
               case 43 -> 23;
               case 44 -> 63;
               case 45 -> 1;
               case 46 -> 52;
               case 47 -> 33;
               case 48 -> 57;
               case 49 -> 38;
               case 50 -> 7;
               case 51 -> 9;
               case 52 -> 36;
               case 53 -> 46;
               case 54 -> 26;
               case 55 -> 58;
               case 56 -> 21;
               case 57 -> 16;
               case 58 -> 18;
               case 59 -> 3;
               case 60 -> 59;
               case 61 -> 41;
               case 62 -> 39;
               default -> 42;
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
      j[0] = "\n\u001fEW6z\u0016\u0005G\u000b,n\u0006\u0006\f\u001a(f\u0000\u0003VW-b\u0015\u0001\f̅";
      j[1] = int.class;
      k[1] = "java/lang/Integer";
      j[2] = "\"sG,w\u001e>iEpm\n.j\u000eai\u0002(oT,d\u001b$/Aaf\u000e>rOpvE.mIgk\u001fcHmk}\u0002#JE{H\n=qIlb";
      j[3] = ";\\7?\u0006,;\\ c\n#!\u0017 }\n6&fp'\\pqZ/p\u00186\n\ns'";
      j[4] = "\u0003~3GDL\u001fd1\u001b^X\u000fgz\nZP\tb GWI\u0005\"1\u001fSW\u0018\u007fz\nZP\tb G_W\u001cy GsO\tb \"S@\u000ec5\u001bR";
      j[5] = ">'dKh/>'s\u0017d $ls\td5#\u001d#T0";
      j[6] = "\u000bnxO\u0003\u0002\u000bno\u0013\u000f\r\u0011%o\r\u000f\u0018\u0016T?QZ";
      j[7] = "B?U\u0004\u001d\u000e^%WX\u0007\u001aN&\u001cI\u0000\tHcAO\u001b\u000fD#U\u0004<\u001eY9[D\b";
      j[8] = "aZ\bT\nejU\u0019\u001bkka^\u001dA";
      j[9] = "~kF<|S~kQ`p\\d Q~pIcQ\u0001#!";
      j[10] = "3$u;k1/>wgq%?=<vu-98f;p),:<Ѥ";
      j[11] = "0\u000fa\u001eL\\0\u000fvB@S*Dv\\@F-5$\u0005\u0010";
      j[12] = "\u0007%L\b(%\f*]GD&\u0002(_\bh";
      j[13] = boolean.class;
      k[13] = "java/lang/Boolean";
      j[14] = "\u0018@yg\u0003Y\u0004Z{;\u0019M\u0014Y0*\u001e^\u0012\u001cm,\u0005X\u001e\\yg3C\u0018^{(\u001f\u007f\u0012Fj \u001fK";
      j[15] = "!G8\u001aT\n=]:FN\u001e-^qWJ\u0016+[+\u001aG\u000f'\u001b\u0018XI\u001d/Y,";
      j[16] = "\u001c'=\u0001\t]\u0000=?]\u0013I\u0010>tL\u0017A\u0016;.\u0001\u0012E\u00039tƓ";
      j[17] = "6/xH\r1= i\u0007p).'`N";
      j[18] = "@c!\u001eN?@c6BB0Z(6\\B%]Yb\u0004\u0015";
      j[19] = "X5\u0001\u0017O8Q;\u0002^\f6N.\u0004UK5\u0015\u001d\rTG\u0007I5\nPN2";
      j[20] = "\u00124hO!C\u000e.j\u0013;W\u001e-!\u0002?_\u0018({OЌ";
      j[21] = "\u0006\u000f \u000e\u0006)\u0006\u000f7R\n&\u001cD7L\n3\u001b5b\u0014[";
      j[22] = "!(p!C\u001b? jn!\u00078=";
      j[23] = "\u000e\u001c3_}+\u0010\u0014)\u0010\u00101\b\u0011 ]'7\u000b\u0013";
      j[24] = "IrN\u0003GHWzTL*RNcY\u0010\bILa";
      j[25] = "iR\u0014@\u000ffwZ\u000e\u000fhgfA\u0003UNa";
      j[26] = "B$\u0017[y\u0016^>\u0015\u0007c\u0002N=^\u0016g\nH8\u0004[b\u000e]:^ˬ";
      j[27] = "cp^$\u001c\u001ah\u007fOk{\u0018}tO @";
      j[28] = "jH@U_pvRB\tEdfQ\t\u0018Bw`\u0014R\u000fDiv\u0014j\u001aYmPNN\u0017^";
      j[29] = "Zy\u000fm&\u007fFc\r1<kV`F ;xP%\u001b& ~\\e\u000fm\u0011d@f;& ~\\e\u000f";
      j[30] = "\u0010Es@\u0004\u0016\u000eMi\u000fL\u0016\u0014GqHE\rTtwDN\n\u0019EqD";
      j[31] = "D5\r\b\u001cCX/\u000fT\u0006WH,DE\u0001DNi\u0019C\u001aBB)\r\b CF%\u000fT=S_3\u0003H\t";
      j[32] = void.class;
      k[32] = "java/lang/Void";
      j[33] = "O*$5&PO*3i*_Ua3w*JR\u0010c.~";
      j[34] = "sDvBZfsDa\u001eVii\u000fa\u0000V|n~0Y\u0001>";
      j[35] = "o\u0011*\u0004BYo\u0011=XNVuZ=FNCr+m\u0018\u0016";
      j[36] = "cm]sSLcmJ/_Cy&J1_V~W\u001ao\t";
      j[37] = "\u0018$j0V5\u0004>hlL!\u0014=#}H)\u00128y0M-\u0007:#{R%\u0019\"~0C!\u001a3#Z";
      j[38] = "A:3y7%] 1%-1M#z4)9K& y,=^$z235@<'y\"1C-zב";
      j[39] = "K\u0002\n\u001ad\u0006W\u0018\bF~\u0012G\u001bCWz\u001aA\u001e\u0019\u001aw\u0003M^\u001eQb\u0007M\u001e\n\u001aU\u001cH\u001f\u001fgs\u0007P\u0019\u0003S";
      j[40] = "et^\u007f\u001aixa\u0006][d`g";
      j[41] = "(i\u001bP&\u00154s\u0019\f<\u0001$pR\u001d8\t\"u\bP=\r7wRĘ";
      j[42] = "o|vJh+o|a\u0016d$u7a\bd1rF7V0r";
      j[43] = "?\u000fm\u0002>\f?\u000fz^2\u0003%Dz@2\u0016\"5+\u0019kV";
      j[44] = "$8A\u0011A\u0012:0[^\t\u0012 :C\u0019\u0000\t`\u001fB\u001e\f\u0013'6Y";
      j[45] = "s;\u001d\u0001\u00145Z\u0002\u0001\u001b\u0016i@\u0016\u0011\u0018]xG\u0005\u0017]\u0000~\\\u0003\u001b\u001d\u00145{\u0012\u0006\u0007\u001auOL";
      j[46] = "D\u0019Wm\u000e\u000bX\u0003U1\u0014\u001fH\u0000\u001e \u0010\u0017N\u0005Dm\u001d\u000eBEB&\u0012\u001aN\u0019\u001e\u0011\u0019\u0010O\u000eB\u0000\u0013\u0010_\u000eH7";
      j[47] = "(EH_e\u00144_J\u0003\u007f\u0000$\\\u0001\u0012{\b\"Y[_v\u0011.\u0019I\u0014v\u00152EJ_z\u000e#BC\u00149,(SZ\u001dr\"&CJ\u0016x\u0013>";
      j[48] = "X\u001doTN5D\u0007m\bT!T\u0004&\u0019P)R\u0001|T]0^An\u001f]4B\u001dmTQ/S\u001ad\u001f\u0012\rX\u000b}\u0016Y";
      j[49] = "LA\u0001yRJex\u001dcP\u0016\u007fl\r`\u001b\u0007x\u007f\u000b%F\u0001cy\u0007eRJDh\u001a\u007f\\\np6";
      j[50] = "Q,}\u000e\f\fM6\u007fR\u0016\u0018]54C\u0012\u0010[0n\u000e\u0017\u0014N24Ԓ";
      j[51] = "\u007f\u00159y\u007f8c\u000f;%e,s\fp4b?uI+#d!cI\b2\u007f>y\b0";
      j[52] = ":HeJ8;0Lh@Y5+e\u007fN42<+oP&l?JkL+%P\u001a4P:0.S`\u0011(T";
      j[53] = "*\u001b\u0001@1r/\u0018A\u0010Oc=YfE+q=%B] i9^\u0001RpkP";
      j[54] = "_}\u0014\fm\u0019\u0010-N3ϟf\u00120A^h\u0006\u0003+X3o\u001a\u001f8^Mj\u001cS,$";
      j[55] = "\u000bI/\u0015JtHF\u007f\u0017#D q\u0006pY~\u001e])\u000b\u001aqN_";
      j[56] = "z\"bl\tl;ke=`ɜEpz<\u0002`\u007f~rd\u001a";
      j[57] = "X((R\u0003T\b?a\\3F\t-\u0002]Yt\b=%AU@\u001eA(NCTZx>I\tNe$%PIU\u001b!#\u001c]/";
      j[58] = ")0\t\u00030\u000f4t^\u0011W\u0014\"i\u0019\u0003\u0010\u0004Kp\u0016\u000b:\b+a\r\u0012W\bv`\t\t2\u001527\u001bn";
      j[59] = "+Q\r.b\u0005|W\u000f3\u000f\b\u007fVw%~g(K\u000f+4\u0018)DQ$\u000f";
      j[60] = "7Y\u0010t\u0014(gNYz$<gL?o@.g0\\`\u001d=mS\u001e7I0\n";
      j[61] = "h\u0019Oe7W~\u0015SdTM}\tP`8\u007f)J\n8TBo\n\bh5Fs\u0007A\u0007)Zu\u0018Rg8Alu";
      j[62] = "\u001e$8#aW\u001fk&g\u001f\" \r\u001c\u001f`\u0015\u000ej)/aZ\u0010.";
      j[63] = "-\u000bjriJlBm#\u0000ҭ\u0012Z(9>Ij\u0003s0p";
      j[64] = "o\u0014\u001a\u00076Xb\u001dH\u0015\u000fJ`\u000f\u001dwrCd\u0010\u0012\u0017cX}}";
      j[65] = "?\u001e\u007f\u0005~\u0016:\u001d?U\u0000\u0013(\\\u001c\u0000a\u000e/G9i1Y:C\"\u0017x\r{QF\u0013>Q)^8\u0016=\u0011y ";
      j[66] = "lu\u0011\u001e\u0015MivQNk\\{7v\u001b\u000fN{\u0011g8kNd.E\u0010\u000b_\u007f7(";
      j[67] = "\u0014\u0010\u0018@<UE\f\u0004[N@C\u0017\u0004D'Lz\u0019\u0004T#*\u0015A\u001fJ*T\\\u0015^XN";
      j[68] = ":-\u0012\u0012Nj7$@\u0000wb()\u0002\u000b\u000bd.D\u0018\u001bF8l;\u0004\u000bIiT";
      j[69] = "\u0011=\u0015go3S6\u001ed\u000e`\u0000+5btn\u000b8ntqpU8\u000fpm}\u001cW";
      j[70] = "@zSnj_\u00013T?\u0003Ȭ\u007fzR1zD\u0002sI#~";
      j[71] = "O{B,F\t\u0005#C('ɉ4aMzK\tJdN:\u001b";
      j[72] = "jk^B'R+\"Y\u0013NɡUk_\u001d7I(bD\u000f3";
      j[73] = "a`\u000bZm-1wBT]\u0557\\8KW>2\"q\u001f\u0016,V";
      j[74] = "@E^]S9\u0001\fY\f:¡\u007f\u0010F\u0002^*@\u001f\u001c\u0000[";
      j[75] = "&\u0001|R\u001fRgH{\u0003vҶ\u0019J=[\u001a]gO>\u001bJ";
      j[76] = "M\u0003W\u001cH?@\n\u0005\u000eq,N\u000fZ\u0012\u001c\u0017MjYQJ<\u001a[\u0002\b\u0018?#[\f\u0013\u00122]\u0012XR\u0000V";
      j[77] = "6\u0017\u000fw|t6T\u0014(D\"kB\u001b}\u0013u;\u0017@\u0011xqpO\u0006+x*5^";
      j[78] = "}X\u0004;\u000eV,D\u0018 |W$\\\u0001?;GM\tM-\u001fM3@\u0019l\r)}X\u0004;\u000eV,D\u0018 |";
      j[79] = "4Rx o\u001eoJz'\u0002\u00182Ks8n*`\f(c\u0002\u0011`\\\u007f=l\u0017;Pl_";
      j[80] = "\u0007\u0019\u00104\u001bM\u001bO[#*\u0015\u001cDA*C\u0016fUR)G\u0010\u0006DI0*";
      j[81] = "hV7{X\t)\u001f0*1ŽWV6$H\u0012*_-6L";
      j[82] = "]N&(dCPGt:]C_K\u0005<9*NU)5?J_N0X2HT\u001fs)>H_\u001eLilUPC2 8\u0014B'";
      j[83] = "\u001cC`q\rYUO3\u007f6\nnDtb\u000eI\u000f@hoG&\u0004Qt%YG\u0000Myl6";
      j[84] = "l\u0013\u007f\nAR-Zx[(ϺS\u0013~UQI.\u001aeGU";
      j[85] = "];GUEW\u001cr@\u0004,ăb;F\nUL\u001f2]\u0018Q";
      j[86] = "8B3Y\u001eL$\u0014xN/\u001e \u000ejETsd\u0015:OH\u0010&BnB/Bh\f`EQ\u000b<Mr!";
      j[87] = "uz\u001c?'yxsN-\u001ekfy2.el\u001bn\u0004*sr{\u007f\u001f3\u001emiv\u001b-~|rov!wzk*\u001f,~(y\u0013";
      j[88] = "Z\u001a\u0011!`T\u0010B\u0010%\u0001Ƞ!\u0000\u001ewmT_\u0005\u001d7=";
      j[89] = "H60,b9\u001f;pc[Ξ%5ef*oJbh&e";
      j[90] = "Z'\u001e,](M-Apl~Fq\u001f#;*\u001b'Ewlm\u001cy\u0018~Tz\u0016&D";
      j[91] = "`\u0007\u00017\u0000\u0001a\b_8;\u001b7\u001aZ3W)cZ\u0006h;\u0003(\u0003W6[\u00123\u001a:";
      j[92] = "&\u007fyYVD-l$\u001e0\u001a-q\u001dZJ\u0014&bFLO\nxb'HS\u00071\r";
      j[93] = "8\f\r!\u0019DyE\nppʼ\u0007GL(\u001cKyBOhL";
      j[94] = "\u0016\u001d\u0014L_\u001a\nK_[nc0va}*%\u0016\u001d\u0014L_\u001a\nK_[";
      j[95] = "+\u0013C7DIaKB3%ÃP\b\u0012iJV.BJhN";
      j[96] = ")#}\"Q^$*/0hM*/p,\u0005~#.\u0017=\nP\u007fuf1\n[~J&c\u0017T#4o7VFG";
      j[97] = "\u0010+aT)\u0003\fy<\u001fFJo.![~\t\u000e*=V7f\u0005;!\u001c)\u0007\u0001',UF";
      j[98] = "\u001e\u000bhPC\u001e\u001a\u00037I/\rA\b<WxZ\u001f_d;D\u0006K\u001a5X\u001f\u001eI\u001d";
      j[99] = "\\+%93\u001bX7(p\\\u0017O)3e';Y2={11_/7\u00016\u0005Il5`2\u0019D%Z0m\u0005U0$y9DGT";
      j[100] = "Te1Y6#R>=JT+Q?75>2Gb5T:.J+Z";
      j[101] = "C\fT:Qo\f\\\u000e\u0005Ǧ\u0010\u000eA\u0001hTp\u001fZ\u0018\u0005";
      j[102] = "kR\u001cr~8wB\u0013#F!f[QI{!2EJ*9vfH-";
      j[103] = "5e`\t\u0001]t,gXhȄ\neaV\u0011FwlzD\u0015";
      j[104] = "7+\"O&;u )LGb&=9Q+Pq~g\u0007y\u00076z<Uv?!pc\tG{!: W{9*1#6";
      j[105] = "w#@@P\\ku\u000bWa-LS=~-8\u0016sA\b\u0019R)o\u0017C\u000e";
      j[106] = ".\u0016R\u0017\\R3R\u0005\u0005;V*Wa\u0013_J!+B\b^Z.KS\u0013G7";
      j[107] = "\u000e~,,y\"\u0005mqk\u001fv\u0005ps4sDT7/l'\u0013\u0002slkpr\u0006oa\"\u001fo\u0002wj2#-\t|iS";
      j[108] = "8GxaA:y\u000e\u007f0(ɫ\u0007Gy>Q!zNb,U";
      j[109] = "\u0003\u0016*Q*\u000fB\u001c+]U\u0017\u001e\u0016(G)\u0000\t\"$@)\f\u0015\u00162<$\u0003\u0003\u0002v\u00052\u0004I\u0018IY)\u001d\t\u00037\\/Q\u001dy";
      j[110] = "')\bmJ\n\u007f-\u000be7\u001b!$V\u007f7\r7(^eW\u001c,13zE\u0015(/Sk^\fE0AbZ\u0012%!Z{7\r7(^eW\u001c,13";
      j[111] = "Nv5t>V\u000f?2%W\u0095qv{;4C\u000f?/z&";
      j[112] = "+\fo\"\u0017p7\u001c`s/o\"\u000e\u0018t_sKDofLk5\r;'^\u000f";
      j[113] = "\u0015J&\u0016(\u000fT\u0003!GAȏ*\u0001g\u001f-\u0000T\u0004d_}";
      j[114] = "\u0002\u0004>f8P\b\u00003lY^\u0013*8n<Nh\r!|aP\t\t=q(?YV!`=A\u0010\u0002`rY";
      j[115] = "vE\u0017HH{rMHQ$h)FCOs?w\u0014\u001d#\\j7ID\\Jf+H";
      j[116] = "o\u001d\u000f\u0003n%.\u001b\u0004\n_69Yv\u0007.Y)WP\u0007=98LIj";
      j[117] = "\u001a/T2~hY \u00040\u0017~\u0019#R3l\u0013]8\u00029pp\u001foV4\u0017\"Q!X3ik\u0005`JW";
      j[118] = "\u0018n\ba~\u0010\u0001>[!\u0018H\u0013/W:tzGb\u000em\u0018@\u000fn\u000be&M\u000f9\u000b]~_A,QluL\u001ck7";
      j[119] = "u\nDUD*q\u000fU[.ġ\rD\u001aOMvs\rN\u000e_\u0012h\t[JTlm\u000f\u0017^.";
      j[120] = "6l\u0015\u0000\u0002D!fJ\\3\u0019&+\u0010\u0004_+piIX\u0002|6%\u0015\u000eQ\u001c'>\fcNG.4A[YMqhp";
      j[121] = "xl3\n\nM9%4[cɎG>+Z\u0001A}0#\u0002\u0019";
      j[122] = "i~@k\u0013\u001f.(\u0014voă\u0010/\u0018l\u000f\u0004*/C)\u001e}";
      j[123] = "@\u001f@*\bJ\u0001VG{ař\u007fT\u0001#\rE\u0001Q\u0002c]";
      j[124] = "[+\u007ff;w_# \u007fWd\u0004(+a\u00003Z}r\r0v\u0019~+sk{\u0018|";
      j[125] = "\\Ry%\u007f6\u0013\u0002#\u001aӕI\u0011\u001f,wz)\u0000\u00045\u001a";
      j[126] = "-\u0014e\u001f\u0006[4Qm\u0019ef\u0018tX1! -\u0014e\u001f\u0006[4Qm\u0019";
      j[127] = "\u007f\u00108\u0005zr>\u00163\fKa)TK\u00077o#N\u0002\u00119k)Jb\u0000\"rD";
      j[128] = "-\u0011\u0004\u0006#R \u0018V\u0014\u001aR/\u0014nK|\u0002-\u001f\r\t+V x_GeX'\u0006\u0016\u0013$JC";
      j[129] = "_\u0004K0{`\u001c\u000b\u001b2\u0012De4x\u0018\u0012aT\u001aA<i\"[JC";
      j[130] = "/U\u0006\bHgn\u001c\u0001Y!֛\u0010\u0004DC\u001fdh]\u001fJQ";
      j[131] = "!m\u0004>\"z`$\u0003oKż\u001em\u0005a2acd\u001es6";
      j[132] = "!)VRDD%!\tK(W~*\u0002U\u007f\u0000!v^9\u0014\u0001o!^\u0001\u0014Bt~";
      j[133] = "\u000fY\u0014x\u000by\u000bE\u00191du\u001c[\u0002$\u001f\u0018X@R.\u0003{\u001a\u0017\u0006#d)TY\b$\u001a`\u0000\u0018\u001a@";
      j[134] = "6*9K\b0wc>\u001aa(\t+\u007f\u0001\u000f=0y7E\rA9\"<\u0015\u001dxkjx\u0017a";
      j[135] = "\u0013\n=mW\fRC:<>Κ,_%2Z\u001f\u0013P\u007f0_";
      j[136] = "\u001a6)s\u0001\u000bA;(qe\u0010\u001065/\t\"Duhpe\u0013@ui.X\n\u0010&)H";
      j[137] = "8\u001aJB\u0001daAC\fsw?BI\u0015\t}>H1\u0001\f{bV@GH|''QA\b\"*_\b\u001a\u0001lX";
      j[138] = "d,,\u000bz$wb \n\u00148fS`\t$6a.d\u0001{/";
      j[139] = "\u0012`U\u00153\u001eEm\u0015Z\nү\u007fd\r\u0004o\u0010\u0010n\t\teq";
      j[140] = "K&\u001eOALF&IOy\u0017K+C\u0014\u0015%\u001cf\u001dMy\u001e\u0019<O\u0011\u0017\u0018B0\\s";
      j[141] = "\u0014)gdi_U``5\u0000P+')+0GZf`,a";
      j[142] = "C:\u0018T\u0018jN3JF!xJ)\u000e$A>Vm\u0000\\\u0018e_#rA]sW)\fD[?CS";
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
               var12 = D(572797813398428L, 0L);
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
               var23 = D(572797813398428L, 0L);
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
               var23 = D(572797813398428L, 0L);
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
         if (var8 != 197 && var8 != 'd' && var8 != 243 && var8 != 'q') {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 220) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 214) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 197) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'd') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 243) {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_43DA93" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
