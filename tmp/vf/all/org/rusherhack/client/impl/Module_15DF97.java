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
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Module_15DF97 extends ToggleableModule {
   public final BooleanSetting ʱ;
   private final BooleanSetting ҥ;
   public final BooleanSetting Ơ;
   private final BooleanSetting ǥ;
   private final ColorSetting М;
   private final BooleanSetting А;
   public final ColorSetting Ƶ;
   public final ColorSetting ώ;
   public final BooleanSetting ӄ;
   private final BooleanSetting Ϋ;
   public final BooleanSetting Х;
   private final ColorSetting ӿ;
   public final ColorSetting ʡ;
   private final ColorSetting ŗ;
   public static Module_15DF97 Ӝ;
   public final ColorSetting ɣ;
   public final BooleanSetting Э;
   public final BooleanSetting Щ;
   public final ColorSetting l;
   private static final long a = C_D10D50.a(6770883166183451078L, -7398272121112446535L, MethodHandles.lookup().lookupClass()).a(152126318723844L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[43];
   private static final String[] g = new String[43];

   public Module_15DF97() {
      long var1 = a ^ 52288554354562L;
      int var10020 = 25014;
      long var10021 = 6573708913104307098L ^ var1;
      short var184 = 26641;
      long var10022 = 4053501187729017379L ^ var1;
      var10022 = -7241489097652970561L;
      super("Environment", "Modifies the environment", ModuleCategory.WORLD);
      short var192 = 11813;
      long var10023 = 2129224920770382865L ^ var1;
      var10023 = -7241224702707575780L;
      short var200 = 17375;
      long var10024 = 3925017831611720166L ^ var1;
      var10024 = -7237751473074456068L;
      int var203 = 3 & 4;
      boolean var10026 = true;
      long var10025 = -7241698980476224302L;
      this.ʱ = new BooleanSetting("World", "Changes the color of the world", Boolean.valueOf((boolean)var203));
      short var185 = 30984;
      var10022 = 82134376388746041L ^ var1;
      var10022 = -7241224702707575780L;
      var10022 = -7238401536961356064L;
      ColorSetting var10019 = new ColorSetting("Color", Color.CYAN);
      var10020 = 3 ^ 3;
      boolean var196 = true;
      var10021 = -7238091882255773617L;
      this.ʡ = var10019.setAlphaAllowed((boolean)var10020);
      int var179 = 24678;
      var10021 = 4920680529956880989L ^ var1;
      var10021 = -7237751473074456068L;
      int var189 = 3 ^ 3;
      boolean var201 = true;
      var10022 = -7241698980476224302L;
      this.ǥ = new BooleanSetting("Fog", Boolean.valueOf((boolean)var189));
      short var173 = 26686;
      long var180 = 3752991440905226752L ^ var1;
      long var181 = -7241224702707575780L;
      var179 = 3 & 5;
      int var198 = 3 & 5;
      var10021 = -7241698980476224302L;
      this.А = new BooleanSetting("Overworld", Boolean.valueOf((boolean)var179));
      int var10018 = 3662;
      long var174 = 3619962533180353659L ^ var1;
      long var175 = -7237751473074456068L;
      long var176 = -7238401536961356064L;
      this.ӿ = new ColorSetting("Color", Color.CYAN);
      short var10017 = 28512;
      long var169 = 430119266086407511L ^ var1;
      long var170 = -7241224702707575780L;
      var10018 = 4 ^ 5;
      var179 = 4 ^ 5;
      long var177 = -7241698980476224302L;
      this.ҥ = new BooleanSetting("Nether", Boolean.valueOf((boolean)var10018));
      int var10016 = 8801;
      long var164 = 147162841960284251L ^ var1;
      long var165 = -7237751473074456068L;
      long var166 = -7238401536961356064L;
      this.М = new ColorSetting("Color", Color.CYAN);
      int var10015 = 27647;
      long var160 = 7069488920308402639L ^ var1;
      long var161 = -7241224702707575780L;
      var10016 = 4 ^ 5;
      var10018 = 4 ^ 5;
      long var167 = -7241698980476224302L;
      this.Ϋ = new BooleanSetting("End", Boolean.valueOf((boolean)var10016));
      short var10014 = 8801;
      long var153 = 147162841960284251L ^ var1;
      long var154 = -7237751473074456068L;
      long var155 = -7238401536961356064L;
      this.ŗ = new ColorSetting("Color", Color.CYAN);
      int var10013 = 16729;
      long var149 = 8650658071979385716L ^ var1;
      long var150 = -7241224702707575780L;
      var10014 = 22696;
      long var156 = 3303811437650803358L ^ var1;
      long var157 = -7237751473074456068L;
      var10015 = 3 ^ 3;
      boolean var168 = true;
      long var163 = -7241698980476224302L;
      this.Щ = new BooleanSetting("Sky", "Changes the color of the sky", Boolean.valueOf((boolean)var10015));
      short var10012 = 6633;
      long var145 = 1362076348281043926L ^ var1;
      long var146 = -7241224702707575780L;
      var10013 = 4 ^ 5;
      var10015 = 4 ^ 5;
      long var152 = -7241698980476224302L;
      this.ӄ = new BooleanSetting("Overworld", Boolean.valueOf((boolean)var10013));
      int var10011 = 8801;
      long var140 = 147162841960284251L ^ var1;
      long var141 = -7237751473074456068L;
      long var142 = -7238401536961356064L;
      ColorSetting var10009 = new ColorSetting("Color", Color.CYAN);
      int var10010 = 2 & 5;
      boolean var143 = true;
      long var135 = -7238091882255773617L;
      this.Ƶ = var10009.setAlphaAllowed((boolean)var10010);
      short var128 = 16427;
      long var136 = 4812427896497791512L ^ var1;
      long var137 = -7241224702707575780L;
      var10011 = 4 ^ 5;
      var10013 = 4 ^ 5;
      long var144 = -7241698980476224302L;
      this.Э = new BooleanSetting("Nether", Boolean.valueOf((boolean)var10011));
      short var122 = 8801;
      long var129 = 147162841960284251L ^ var1;
      long var130 = -7237751473074456068L;
      long var131 = -7238401536961356064L;
      ColorSetting var10007 = new ColorSetting("Color", Color.CYAN);
      int var10008 = 5 >> 3;
      boolean var132 = true;
      long var123 = -7238091882255773617L;
      this.ώ = var10007.setAlphaAllowed((boolean)var10008);
      short var114 = 3700;
      long var124 = 7290861978533080155L ^ var1;
      long var125 = -7241224702707575780L;
      int var126 = 2 ^ 3;
      var10011 = 2 ^ 3;
      long var133 = -7241698980476224302L;
      this.Ơ = new BooleanSetting("End", Boolean.valueOf((boolean)var126));
      short var109 = 8801;
      long var115 = 147162841960284251L ^ var1;
      long var116 = -7237751473074456068L;
      long var117 = -7238401536961356064L;
      ColorSetting var10005 = new ColorSetting("Color", Color.CYAN);
      int var10006 = 3 ^ 3;
      int var118 = 1;
      long var110 = -7238091882255773617L;
      this.l = var10005.setAlphaAllowed((boolean)var10006);
      short var104 = 18461;
      long var111 = 5742249111668419104L ^ var1;
      long var112 = -7241224702707575780L;
      short var113 = 25399;
      long var119 = 2015780360009957647L ^ var1;
      long var120 = -7237751473074456068L;
      var118 = 2 & 5;
      var132 = true;
      long var127 = -7241698980476224302L;
      this.Х = new BooleanSetting("Cloud", "Changes the color of clouds", Boolean.valueOf((boolean)var118));
      short var68 = 14612;
      long var105 = 7459111595296660264L ^ var1;
      long var106 = -7241224702707575780L;
      long var107 = -7238401536961356064L;
      ColorSetting var10003 = new ColorSetting("Color", Color.CYAN);
      int var10004 = 3 ^ 3;
      boolean var108 = true;
      long var69 = -7238091882255773617L;
      this.ɣ = var10003.setAlphaAllowed((boolean)var10004);
      long var10002 = -7241721510213836797L;
      Ӝ = this;
      long var10001 = -7237857535076044533L;
      BooleanSetting var10000 = this.ʱ;
      int var32 = 2 ^ 3;
      Setting[] var12 = new Setting[2 ^ 3];
      boolean var33 = true;
      int var34 = 2 & 5;
      boolean var70 = true;
      long var71 = -7237362034407557851L;
      var12[var34] = this.ʡ;
      d<"Ø">(var10000, var12, -7238219340902893751L, var1);
      var10001 = -7237839229526053521L;
      var10000 = this.ǥ;
      boolean var35 = true;
      Setting[] var14 = new Setting[3];
      boolean var36 = true;
      int var37 = 3 >> 2;
      boolean var72 = true;
      long var73 = -7238054748094207536L;
      var14[var37] = this.А;
      int var38 = 5 >> 2;
      int var74 = 5 >> 2;
      long var75 = -7241061049592299472L;
      var14[var38] = this.ҥ;
      boolean var76 = true;
      long var77 = -7237295180760355568L;
      var14[2] = this.Ϋ;
      d<"Ø">(var10000, var14, -7238219340902893751L, var1);
      var10001 = -7238054748094207536L;
      var10000 = this.А;
      int var39 = 5 >> 2;
      Setting[] var16 = new Setting[5 >> 2];
      boolean var40 = true;
      int var41 = 2 & 5;
      boolean var78 = true;
      long var79 = -7237459075963997322L;
      var16[var41] = this.ӿ;
      d<"Ø">(var10000, var16, -7238219340902893751L, var1);
      var10001 = -7241061049592299472L;
      var10000 = this.ҥ;
      int var42 = 4 ^ 5;
      Setting[] var18 = new Setting[4 ^ 5];
      boolean var43 = true;
      int var44 = 2 & 5;
      boolean var80 = true;
      long var81 = -7241342136770365471L;
      var18[var44] = this.М;
      d<"Ø">(var10000, var18, -7238219340902893751L, var1);
      var10001 = -7237295180760355568L;
      var10000 = this.Ϋ;
      int var45 = 2 ^ 3;
      Setting[] var20 = new Setting[2 ^ 3];
      boolean var46 = true;
      int var47 = 2 & 5;
      boolean var82 = true;
      long var83 = -7238309415600187974L;
      var20[var47] = this.ŗ;
      d<"Ø">(var10000, var20, -7238219340902893751L, var1);
      var10001 = -7241630333262361596L;
      var10000 = this.Щ;
      boolean var48 = true;
      Setting[] var22 = new Setting[3];
      boolean var49 = true;
      int var50 = 2 & 5;
      boolean var84 = true;
      long var85 = -7237514367943957853L;
      var22[var50] = this.ӄ;
      int var51 = 3 & 5;
      int var86 = 3 & 5;
      long var87 = -7241115491581445311L;
      var22[var51] = this.Э;
      boolean var88 = true;
      long var89 = -7237593962914083357L;
      var22[2] = this.Ơ;
      d<"Ø">(var10000, var22, -7238219340902893751L, var1);
      var10001 = -7237514367943957853L;
      var10000 = this.ӄ;
      int var52 = 3 >> 1;
      Setting[] var24 = new Setting[3 >> 1];
      boolean var53 = true;
      int var54 = 3 & 4;
      boolean var90 = true;
      long var91 = -7241569638465740322L;
      var24[var54] = this.Ƶ;
      d<"Ø">(var10000, var24, -7238219340902893751L, var1);
      var10001 = -7241115491581445311L;
      var10000 = this.Э;
      int var55 = 3 >> 1;
      Setting[] var26 = new Setting[3 >> 1];
      boolean var56 = true;
      int var57 = 3 >> 2;
      boolean var92 = true;
      long var93 = -7237957173692097066L;
      var26[var57] = this.ώ;
      d<"Ø">(var10000, var26, -7238219340902893751L, var1);
      var10001 = -7237593962914083357L;
      var10000 = this.Ơ;
      int var58 = 5 >> 2;
      Setting[] var28 = new Setting[5 >> 2];
      boolean var59 = true;
      int var60 = 2 & 5;
      boolean var94 = true;
      long var95 = -7241246822296376815L;
      var28[var60] = this.l;
      d<"Ø">(var10000, var28, -7238219340902893751L, var1);
      var10001 = -7241380831254938818L;
      var10000 = this.Х;
      int var61 = 3 >> 1;
      Setting[] var30 = new Setting[3 >> 1];
      boolean var62 = true;
      int var63 = 3 & 4;
      boolean var96 = true;
      long var97 = -7238139546927794707L;
      var30[var63] = this.ɣ;
      d<"Ø">(var10000, var30, -7238219340902893751L, var1);
      boolean var64 = true;
      Setting[] var31 = new Setting[3];
      boolean var65 = true;
      int var66 = 3 & 4;
      boolean var98 = true;
      long var99 = -7237857535076044533L;
      var31[var66] = this.ʱ;
      int var67 = 3 & 5;
      int var100 = 3 & 5;
      long var101 = -7241630333262361596L;
      var31[var67] = this.Щ;
      boolean var102 = true;
      long var103 = -7241380831254938818L;
      var31[2] = this.Х;
      d<"Ø">(this, var31, -7237679917136424733L, var1);
   }

   static {
      b();
      long var0 = a ^ 94872902378494L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[19];
      int var7 = 0;
      String var6 = "\u009e\u0015Ùê\u007fì\u009fÒ\\¨þ\u009d\u0000Gp\u0093\u0010IZµY\u0016;ÛÜÏ¿w\u008c4Umù\u0018ËåÔE+\u0087Ì\u000fXN\fÿºæÂBêàÖñ\u0005'h± §m0îì\u0016\bÕ\u008b\u0010;\u0080Lfæ\u0015\b\nGÄ½\u0093Ñ»°Ê\u0019Ö¥Õh\u00100î¨ÁìæÒÄÌlìµ**\u0090Ö¹ «¯ì\u009f¿\u00858i¡\u001d\u007f@´êÊ\u000fqsã\u0087ñ¾\u008c¦©\u001b wM\u008c58Ùï=Þ§ã0\u000f+\u008eûD\u0090Êà?øG®7\u0094\u0006\u00052¶êÌìoÎ§ZL\"§ÛÐ.\u0012\u0087\u0084t|\u0092ïÝ4(¤\u0018\u0098Zå\u0089*¢\u0010\u001eÄ\u009fÇ°q\u000bò\u0002ÒP\u001eÂ¬\\\u0084\u0010©3n;~ù\u001e~mÛd\\Db\u0086@\u0010\u008a©eô^Î³6µåxÃíûnÃ\u0010bá«ýè]\u0080ãûÆõýÉ]\u007f}\u0010L;æ\b,8\u008ejàp$hF\u001e\u009bá0w\\3ª\u0001\u000fÀ^\u000b\u008d\tt%~áõM`\u0004Ëµwºh\u0099;$U³ªm¨bÍ@é,G\u0085ªLày#\u0097]\u0089à\u0010±Õkü£|!ÁUâ\u000ba\u00814\u009d\u0012\u0010y\u008fïêö¬^½\u0019×\u0084Å\u0098-?\u0089\u0010Hi\u0094êçÑë\u001eÄ'Þ&qö\u0094\u00190¢6\u0081~\\Ü6$¨\u0085L³Ö\u0082\u0012\u0003`\u0006Ær\u0016Cd\u0091?\u0015%Å@\u0082f\u0003A,\u0004,³^ë\nÃ\u000bÛ®ß\u001aÜ\u0080\u0010k\u0097ÞÔ£\u009aOv«?§ßöqÙ¶";
      int var8 = "\u009e\u0015Ùê\u007fì\u009fÒ\\¨þ\u009d\u0000Gp\u0093\u0010IZµY\u0016;ÛÜÏ¿w\u008c4Umù\u0018ËåÔE+\u0087Ì\u000fXN\fÿºæÂBêàÖñ\u0005'h± §m0îì\u0016\bÕ\u008b\u0010;\u0080Lfæ\u0015\b\nGÄ½\u0093Ñ»°Ê\u0019Ö¥Õh\u00100î¨ÁìæÒÄÌlìµ**\u0090Ö¹ «¯ì\u009f¿\u00858i¡\u001d\u007f@´êÊ\u000fqsã\u0087ñ¾\u008c¦©\u001b wM\u008c58Ùï=Þ§ã0\u000f+\u008eûD\u0090Êà?øG®7\u0094\u0006\u00052¶êÌìoÎ§ZL\"§ÛÐ.\u0012\u0087\u0084t|\u0092ïÝ4(¤\u0018\u0098Zå\u0089*¢\u0010\u001eÄ\u009fÇ°q\u000bò\u0002ÒP\u001eÂ¬\\\u0084\u0010©3n;~ù\u001e~mÛd\\Db\u0086@\u0010\u008a©eô^Î³6µåxÃíûnÃ\u0010bá«ýè]\u0080ãûÆõýÉ]\u007f}\u0010L;æ\b,8\u008ejàp$hF\u001e\u009bá0w\\3ª\u0001\u000fÀ^\u000b\u008d\tt%~áõM`\u0004Ëµwºh\u0099;$U³ªm¨bÍ@é,G\u0085ªLày#\u0097]\u0089à\u0010±Õkü£|!ÁUâ\u000ba\u00814\u009d\u0012\u0010y\u008fïêö¬^½\u0019×\u0084Å\u0098-?\u0089\u0010Hi\u0094êçÑë\u001eÄ'Þ&qö\u0094\u00190¢6\u0081~\\Ü6$¨\u0085L³Ö\u0082\u0012\u0003`\u0006Ær\u0016Cd\u0091?\u0015%Å@\u0082f\u0003A,\u0004,³^ë\nÃ\u000bÛ®ß\u001aÜ\u0080\u0010k\u0097ÞÔ£\u009aOv«?§ßöqÙ¶"
         .length();
      char var5 = 16;
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var6.substring(++var12, var12 + var5);
         byte var10001 = -1;

         while (true) {
            byte[] var10 = var2.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = a(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var19;
                  if ((var12 += var5) >= var8) {
                     b = var9;
                     c = new String[19];
                     return;
                  }

                  var5 = var6.charAt(var12);
                  break;
               default:
                  var9[var7++] = var19;
                  if ((var12 += var5) < var8) {
                     var5 = var6.charAt(var12);
                     continue label27;
                  }

                  var6 = "¾Ý\u001eþ \u00135\u000bb²røìµÁmA4¶i\u009a\u0010\t{VDArÖeâ(\u0010o\r\u0094\u008cÈ\u007f\u0016\u001b\u008d+Úq£V\u0012=";
                  var8 = "¾Ý\u001eþ \u00135\u000bb²røìµÁmA4¶i\u009a\u0010\t{VDArÖeâ(\u0010o\r\u0094\u008cÈ\u007f\u0016\u001b\u008d+Úq£V\u0012=".length();
                  var5 = ' ';
                  var12 = -1;
            }

            var13 = var6.substring(++var12, var12 + var5);
            var10001 = 0;
         }
      }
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 14773;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_15DF97", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_15DF97" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int C(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (g[var4] != null) {
         return var4;
      } else {
         Object var5 = f[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 20;
               case 1 -> 58;
               case 2 -> 55;
               case 3 -> 5;
               case 4 -> 22;
               case 5 -> 28;
               case 6 -> 26;
               case 7 -> 56;
               case 8 -> 37;
               case 9 -> 18;
               case 10 -> 33;
               case 11 -> 40;
               case 12 -> 53;
               case 13 -> 44;
               case 14 -> 62;
               case 15 -> 4;
               case 16 -> 59;
               case 17 -> 14;
               case 18 -> 29;
               case 19 -> 57;
               case 20 -> 15;
               case 21 -> 31;
               case 22 -> 13;
               case 23 -> 12;
               case 24 -> 16;
               case 25 -> 39;
               case 26 -> 36;
               case 27 -> 38;
               case 28 -> 35;
               case 29 -> 45;
               case 30 -> 27;
               case 31 -> 41;
               case 32 -> 49;
               case 33 -> 2;
               case 34 -> 9;
               case 35 -> 52;
               case 36 -> 51;
               case 37 -> 61;
               case 38 -> 47;
               case 39 -> 50;
               case 40 -> 24;
               case 41 -> 43;
               case 42 -> 48;
               case 43 -> 21;
               case 44 -> 3;
               case 45 -> 7;
               case 46 -> 10;
               case 47 -> 60;
               case 48 -> 1;
               case 49 -> 42;
               case 50 -> 6;
               case 51 -> 30;
               case 52 -> 19;
               case 53 -> 23;
               case 54 -> 25;
               case 55 -> 11;
               case 56 -> 46;
               case 57 -> 8;
               case 58 -> 17;
               case 59 -> 63;
               case 60 -> 54;
               case 61 -> 0;
               case 62 -> 34;
               default -> 32;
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

            g[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      f[0] = "\u000fp\u0012\u001af\u000b\u0012eJ8'\u0006\nc";
      f[1] = "D\u001f9\u0002.ZX\u0005;^4NH\u0006pO0FN\u0003*\u00025B[\u0001pҬ";
      f[2] = ">0q%yM\"*sycY2)8hgQ4,b%jH8len\u007fL8,q%HW=-dXnL%+xl";
      f[3] = "\u000f8\\@\u001d\u0012\u0013\"^\u001c\u0007\u0006\u0003!\u0015\r\u0000\u0015\u0005dH\u000b\u001b\u0013\t$\\@<\u0002\u0014>R\u0000\b";
      f[4] = "T{*xnN}B6bl\u0012gV&a'\u0003`E $z\u0005{C,dnN\\R1~`\u000eh\f";
      f[5] = void.class;
      g[5] = "java/lang/Void";
      f[6] = boolean.class;
      g[6] = "java/lang/Boolean";
      f[7] = "U@7:]\u0011IZ5fG\u0005YY~w@\u0016_\u001c#q[\u0010S\\7:m\u000bU^5uA7_F$}A\u0003";
      f[8] = "4p\"g8~(j ;\"j8ik*%y>,' $ou@,'.F:l$./y\u0019c6,";
      f[9] = "u51V(U~: \u0019UMm=)P";
      f[10] = "\u000eb\b\u0019_\u0014\u0012x\nEE\u0000\u0002{ATA\b\u0004~\u001b\u0019L\u0011\b>\tRL\u0015\u0014b\n\u0019@\u000e\u0005e\u0003R\u0003,\u000et\u001a[H";
      f[11] = "\u0005\u001bJ>ep,\"V$g,66F',=1%@bq;*#L\"ep\r2Q8k09l";
      f[12] = "Jv*<ETAy;s)WO{9<\u0005";
      f[13] = "%F7v\u0005e9\\5*\u001fq)_~;\u001by/Z$v\u0016`#\u001a6=\u0016d?F5v\u001a\u007f.A<=Y]%P%4\u0012S+@5?\u0018b3";
      f[14] = "\u0004\u001b^u~\u0002\u0018\u0001\\)d\u0016\b\u0002\u00178c\u0005\u000eGZ4a\u001a\n\u0007]ui\u000f\b\fI/e\u0018\u0005\u001a\u0017\u0018c\u001a\u0006\bW?I\u000f\b\fI/e\u0018\u0005";
      f[15] = "W]q\u001fXP\\R`P9^WYd\n";
      f[16] = "e'Mf+Ea,_\u000f\u000fs\u0011\u0010=25R19Z6>@";
      f[17] = "&\u0018%0\u0013j+\u0004 ^į\u0006b\t?a\t7g\t.>";
      f[18] = "MF\u000b\u0014\u001f:\u001eLV\u001b/n\u001bD0\u0006E\\\u001aT\u0017\u001aIh\f(T\u0002V<\u001cIQ\u0018\u0013dw\u0013\f\u0007^d\u0012\u0019\u000e\u0016\u0011\u0007";
      f[19] = "h\u0014,7Y_e\b)Yɑ3,\u00056fC\u0002)\u0005'9";
      f[20] = ",<;up\b)<**\tBx,\u0002.qY|\u0019/.nFx<Kve[z5{6j[*Pr&y\u0006law&hY\u0015";
      f[21] = "-\u001e\u0010H*Q \u0002\u0015&ё=mX\u0017\u0018(_?\\EH";
      f[22] = "\u001bef\r\u001c-\u0016yccιA_t|\\\u0006pZtm\u0003";
      f[23] = "XD23@=UX7]ʚQ\u0018\u00025cB3J\u0006g3";
      f[24] = "9<n=*_4 kSƤ3yzim(Q+~;=";
      f[25] = "\t|E3/y[9G%\u0015i7z[(o(I/\u0002%uE\t#C-x;\\zN7\u0015";
      f[26] = "b \u001bq\u0016M95\u0018tnI1?\u001cv\u0012^&\u000b\u0010q\u0012R:?\u0006\rQJ%k\u0016lTP`3}6\tO-3\u0018<\u000b^bP";
      f[27] = "20Yk~0?,\\\u0005Ƶ\\rv^;|> r\fk";
      f[28] = "G\u0014(XQ\u0017J\b-6Ӿ{\u0007R/\bS\u0019UV}X";
      f[29] = "d!;})\u000bi=>\u0013ҽg 0!,3V%00s";
      f[30] = "Z#\u0001G?@W?\u0004)˵,\u001e2\u001b\u0016%\u001d\u001b2\nI";
      f[31] = "iB\u0000I(\nd^\u0005'Ϩf)\u0004\u0007\u0019*\u0004{\u0000UI";
      f[32] = "lz\u0003'\u0019baf\u0006IҮ\u000elz\u0003'\u0019baf\u0006";
      f[33] = "&W/GJ{j\\+T6<\u007fB;Tq,\u0016\u001a*[Y'&Z%[\tB&W/GJ{j\\+T6";
      f[34] = "I\u001a\u001a4\u00184D\u0006\u001fZњX\t\\\u001dd\u001a:[XO4";
      f[35] = "&\u0018xC\u001f2+\u0004}-ǁ^b\tb\u0012\u0005og\tsM";
      f[36] = "_t+wox\u000e12eSE)\u0014\u0010XS+T17(1z\u0011(%";
      f[37] = "jDG\u0018m\u001fgXBvУs*\u0002@Ho\u0011x\u0006\u0012\u0018";
      f[38] = "d%?`FZi9:\u000eб6 4%1\\\u0007%44n";
      f[39] = "\u000e\u001fpI3j\u0003\u0003u'4\u0006J\u000ej\u0018)7O\u000e{G";
      f[40] = "1\u0006h7_(?\rn\"b{XT5/\u0018:&\u0001l\"\u0002Wf\r-*\u000f)3T 0b";
      f[41] = "\u0014<k\u001fY^\u0019 nqП2TzlO[P\u0006~>\u001f";
      f[42] = "\u0000\u0004sJgi\r\u0018v$ҩ\u0005@Bt\u001aeg\u0012F&J";
   }

   private static Class D(long var0, long var2) {
      Class var5 = null;
      int var4 = C(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4]);
            f[var4] = var5;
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = g[var4];
         int var7 = var6.indexOf(8);
         Class var8 = D(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = D(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = o(var12, var10, var11);
            if (var13 != null) {
               f[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = p(var14[var15], var10, var11);
                  if (var13 != null) {
                     f[var4] = var13;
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
               var12 = D(1108203447212795L, 0L);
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = g[var4];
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
               f[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = D(1108203447212795L, 0L);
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
                     f[var4] = var19;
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
               var23 = D(1108203447212795L, 0L);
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
         if (var8 != 'P' && var8 != 162 && var8 != 'T' && var8 != 'v') {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 216) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 224) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'P') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 162) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'T') {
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

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("h".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/Module_15DF97" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
