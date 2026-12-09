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
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.џ;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.bind.key.KeyboardKey;
import org.rusherhack.client.api.feature.command.ModuleCommand;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.ui.panel.PanelHandlerBase;
import org.rusherhack.core.bind.IBindable;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Module_653C6C extends ToggleableModule {
   public static Module_653C6C ш;
   public static final BooleanSetting ʓ;
   public static final NumberSetting<Float> Ĺ;
   private static final long a = C_D10D50.a(-7412239534557722050L, 472101097553785715L, MethodHandles.lookup().lookupClass()).a(254703715269248L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final long f;
   private static final Object[] g = new Object[56];
   private static final String[] i = new String[56];

   static {
      long var14 = a ^ 140307130855362L;
      b();
      Cipher var5;
      Cipher var10000 = var5 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var14 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var6 = 1; var6 < 8; var6++) {
         var10003[var6] = (byte)((int)(var14 << var6 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var12 = new String[8];
      int var10 = 0;
      String var9 = "\u0095¢xu4q&\u0019>\u0095Eþ\u0004*\u0000\u0013Òë.¼_@s\u000eÍÑ;F-¦kX{þ@XçÄ\u0006ëÅ\u009cbaã+\u0013 8!\u009f\u0086\u0010ÊÐ¿QÔK´\u001bx Ý]\u0097¶2Þj\tÊ\u0098\u00032¸eT\u0090\u0083¹\u0080K\u0014ÝE\u001ao\u0088à>A\u001bV\\¥È\u0084âº\u0018+\u007f·:\u0010FOöÏ\\5\u0098p¨Ï¸wl¼\u001bS\u0010á-\u0012¦ìó\u0099v2O0aC\u0015\u0080/@ô{Ï/\u0001ÿPNëÛ3¾¹(¶\\\u0019\u0083i¡´\u0097ÅÒ«\u0016n±Ë\u0014`>\u001fv\u0085ÙØn¼0\u008fc¢aÿÍ\u0006\u0083KïC½\u008e:ÿD\u0011/Q²\u0001\u00146d\u0010ñ\u0010Ú\u0084e\u001c\u0091cÃBÄ\u0004ö;çg";
      int var11 = "\u0095¢xu4q&\u0019>\u0095Eþ\u0004*\u0000\u0013Òë.¼_@s\u000eÍÑ;F-¦kX{þ@XçÄ\u0006ëÅ\u009cbaã+\u0013 8!\u009f\u0086\u0010ÊÐ¿QÔK´\u001bx Ý]\u0097¶2Þj\tÊ\u0098\u00032¸eT\u0090\u0083¹\u0080K\u0014ÝE\u001ao\u0088à>A\u001bV\\¥È\u0084âº\u0018+\u007f·:\u0010FOöÏ\\5\u0098p¨Ï¸wl¼\u001bS\u0010á-\u0012¦ìó\u0099v2O0aC\u0015\u0080/@ô{Ï/\u0001ÿPNëÛ3¾¹(¶\\\u0019\u0083i¡´\u0097ÅÒ«\u0016n±Ë\u0014`>\u001fv\u0085ÙØn¼0\u008fc¢aÿÍ\u0006\u0083KïC½\u008e:ÿD\u0011/Q²\u0001\u00146d\u0010ñ\u0010Ú\u0084e\u001c\u0091cÃBÄ\u0004ö;çg"
         .length();
      char var8 = '0';
      int var17 = -1;

      label37:
      while (true) {
         String var18 = var9.substring(++var17, var17 + var8);
         int var10001 = -1;

         while (true) {
            byte[] var13 = var5.doFinal(var18.getBytes("ISO-8859-1"));
            String var28 = a(var13).intern();
            switch (var10001) {
               case 0:
                  var12[var10++] = var28;
                  if ((var17 += var8) >= var11) {
                     b = var12;
                     c = new String[8];
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var14 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var14 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = 1967522035331690903L;
                     byte[] var4 = var0.doFinal(
                        new byte[]{
                           (byte)((int)(var2 >>> 56)),
                           (byte)((int)(var2 >>> 48)),
                           (byte)((int)(var2 >>> 40)),
                           (byte)((int)(var2 >>> 32)),
                           (byte)((int)(var2 >>> 24)),
                           (byte)((int)(var2 >>> 16)),
                           (byte)((int)(var2 >>> 8)),
                           (byte)((int)var2)
                        }
                     );
                     long var32 = ((long)var4[0] & 255L) << 56
                        | ((long)var4[1] & 255L) << 48
                        | ((long)var4[2] & 255L) << 40
                        | ((long)var4[3] & 255L) << 32
                        | ((long)var4[4] & 255L) << 24
                        | ((long)var4[5] & 255L) << 16
                        | ((long)var4[6] & 255L) << 8
                        | (long)var4[7] & 255L;
                     var10001 = (byte)-1;
                     f = var32;
                     short var33 = 11953;
                     long var37 = 2548650732369044450L ^ var14;
                     long var38 = 5996328820037851596L;
                     short var39 = 10100;
                     long var10004 = 3180294727916612128L ^ var14;
                     var10004 = 5995348010858964801L;
                     long var10005 = 5994291352174531216L;
                     Float var45 = 1.0F;
                     long var10006 = 5994291352174531216L;
                     Float var47 = 0.0F;
                     long var10007 = 5994291352174531216L;
                     Ĺ = new NumberSetting_F4E1EB("Scale", "Change how big the ClickGUI is", var45, var47, 1.0F);
                     short var34 = 30228;
                     long var40 = 2571615529906944836L ^ var14;
                     long var41 = 5996328820037851596L;
                     int var42 = 3 ^ 3;
                     boolean var48 = true;
                     var10004 = 5994467965799336715L;
                     BooleanSetting var21 = new BooleanSetting("AllowExternalModulesInDefaultCategories", Boolean.valueOf((boolean)var42));
                     var10001 = 5 >> 2;
                     int var43 = 5 >> 2;
                     long var35 = 5996061632104630412L;
                     ʓ = var21.setHidden((boolean)var10001);
                     return;
                  }

                  var8 = var9.charAt(var17);
                  break;
               default:
                  var12[var10++] = var28;
                  if ((var17 += var8) < var11) {
                     var8 = var9.charAt(var17);
                     continue label37;
                  }

                  var9 = "\u0084C\u001fx\u001b\u008f'³\u0002ë9i\u0017ùR³\u000f\u0098fÌ¡nÑ\u0019\u0004\u0002(J\u001cÐA®\u0010w\u001a6ívùYÌçº\u009a\tDè¾ö";
                  var11 = "\u0084C\u001fx\u001b\u008f'³\u0002ë9i\u0017ùR³\u000f\u0098fÌ¡nÑ\u0019\u0004\u0002(J\u001cÐA®\u0010w\u001a6ívùYÌçº\u009a\tDè¾ö"
                     .length();
                  var8 = ' ';
                  var17 = -1;
            }

            var18 = var9.substring(++var17, var17 + var8);
            var10001 = 0;
         }
      }
   }

   @Override
   public void onEnable() {
      long var1 = a ^ 117668060872578L;
      long var10000 = -4362096720635260375L;
      C_B4FC8B var5 = d<"á">(џ.π, -4363118742207654527L, var1);
      long var10001 = -4363902203484777844L;
      C_A5A566 var4 = var5.ċ();
      long var10002 = -4362019453830572495L;
      long var10003 = -4363633818387015799L;
      var10003 = -4363227404146484790L;
      var4.ʰ(Globals.mc.field_1755);
      var10001 = -4362019453830572495L;
      var10003 = -4361758725853765872L;
      Globals.mc.method_1507(var4);
      var10001 = -4361874232065906971L;
      this.toggle();
   }

   public Module_653C6C() {
      long var1 = a ^ 28703415037977L;
      short var10003 = 993;
      long var10004 = 6687698437391946088L ^ var1;
      short var13 = 373;
      long var10005 = 9017120605389984763L ^ var1;
      var10005 = -8292665408605110438L;
      super("ClickGUI", "Screen to configure modules", ModuleCategory.CLIENT);
      int var4 = 1;
      String[] var10001 = new String[3];
      var4 = (boolean)1;
      var4 = 3 & 4;
      boolean var23 = true;
      short var14 = 30157;
      var10005 = 1936144109849896768L ^ var1;
      var10005 = -8293197566972184422L;
      var10001[var4] = "gui";
      var4 = 5 >> 2;
      int var26 = 5 >> 2;
      short var15 = 15279;
      var10005 = 1888974528568371491L ^ var1;
      var10005 = -8292155187164756457L;
      var10001[var4] = "click";
      boolean var29 = true;
      short var16 = 28952;
      var10005 = 2686233977250833298L ^ var1;
      var10005 = -8293197566972184422L;
      var10001[2] = "menu";
      d<"á">(this, var10001, -8292388649563950086L, var1);
      var4 = 5 >> 3;
      var10005 = -8293017631153481736L;
      ш = this;
      var10004 = -8291750081925685838L;
      C_2EDE41 var18 = d<"á">(џ.π, -8292732805462716760L, var1);
      int var10008 = (int)f;
      boolean var10010 = true;
      KeyboardKey var10006 = new KeyboardKey(var10008);
      long var10007 = -8293324231389826486L;
      var18.setBind(this, (IBindable)var10006);
      boolean var33 = true;
      var10004 = -8293113277668120720L;
      this.setNotify((boolean)var4);
      int var9 = 1;
      Setting[] var3 = new Setting[2];
      var9 = (boolean)1;
      var9 = 3 >> 2;
      boolean var34 = true;
      var10004 = -8293055584378875870L;
      var3[var9] = Ĺ;
      var9 = 4 ^ 5;
      int var35 = 4 ^ 5;
      var10004 = -8292222467590967057L;
      var3[var9] = ʓ;
      d<"á">(this, var3, -8292899841771175715L, var1);
   }

   @Override
   public boolean reset() {
      long var1 = a ^ 127150829547386L;
      boolean var4 = super.reset();
      long var10000 = -3202445791983795503L;
      C_B4FC8B var5 = d<"á">(џ.π, -3203451047018101383L, var1);
      long var10001 = -3202616152052717558L;
      PanelHandlerBase var6 = var5.getClickGuiHandler();
      var10001 = -3205207820973510389L;
      var6.setDefaultPositions();
      return var4;
   }

   public ModuleCommand ѩ() {
      return new C_35E6E6(this, this);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 7791;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_653C6C", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_653C6C" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int C(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (i[var4] != null) {
         return var4;
      } else {
         Object var5 = g[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 15;
               case 1 -> 5;
               case 2 -> 32;
               case 3 -> 38;
               case 4 -> 29;
               case 5 -> 42;
               case 6 -> 13;
               case 7 -> 10;
               case 8 -> 16;
               case 9 -> 45;
               case 10 -> 41;
               case 11 -> 47;
               case 12 -> 9;
               case 13 -> 55;
               case 14 -> 31;
               case 15 -> 40;
               case 16 -> 17;
               case 17 -> 26;
               case 18 -> 57;
               case 19 -> 59;
               case 20 -> 60;
               case 21 -> 28;
               case 22 -> 51;
               case 23 -> 62;
               case 24 -> 20;
               case 25 -> 12;
               case 26 -> 22;
               case 27 -> 35;
               case 28 -> 48;
               case 29 -> 4;
               case 30 -> 30;
               case 31 -> 37;
               case 32 -> 53;
               case 33 -> 61;
               case 34 -> 56;
               case 35 -> 11;
               case 36 -> 58;
               case 37 -> 8;
               case 38 -> 14;
               case 39 -> 33;
               case 40 -> 1;
               case 41 -> 39;
               case 42 -> 52;
               case 43 -> 23;
               case 44 -> 0;
               case 45 -> 19;
               case 46 -> 24;
               case 47 -> 18;
               case 48 -> 50;
               case 49 -> 25;
               case 50 -> 54;
               case 51 -> 34;
               case 52 -> 63;
               case 53 -> 43;
               case 54 -> 21;
               case 55 -> 44;
               case 56 -> 49;
               case 57 -> 6;
               case 58 -> 36;
               case 59 -> 3;
               case 60 -> 2;
               case 61 -> 46;
               case 62 -> 27;
               default -> 7;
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

            i[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      g[0] = "N(.\u001c*`R2,@0tB1gQ4|D4=\u001c1xQ6gƲ";
      g[1] = "/\u001a\u001b\u000eI!3\u0000\u0019RS5#\u0003RCW=%\u0006\b\u000eZ$)F\u001aEZ 5\u001a\u0019\u000eX;-\u0005\u001dN_z\r\u0007\u0018UW1\u0003\u0007\u0011MZ:$";
      g[2] = "\u001b\f=\u0017V\u007f\u0007\u0016?KLk\u0017\u0015tZHc\u0011\u0010.\u0017Ez\u001dP/P\nO\u0018\u001b7\\J~<\u001f4]Ho\u0006<;JA";
      g[3] = void.class;
      i[3] = "java/lang/Void";
      g[4] = "j('\u0010/vv2%L5bf1n]1j`44\u0010Ђ";
      g[5] = "\u0017|lvG7\u000bfn*]#\u001be%;Y+\u001d`\u007fv\\/\bb%Ӹ";
      g[6] = "2T\u0019\u000ei\u0001.N\u001bRs\u0015>MPCw\u001d8H\n\u000ez\u00044\b\u000bI5\u0004<H\u001bL5$<H\u001bLS\u00153B\u0012Ei6<U\u001b";
      g[7] = "n\u0007%g\u0000sr\u001d';\u001agb\u001el*\u001eod\u001b6g\u001bkq\u0019lɷ";
      g[8] = "em\u0004\u001cbjyw\u0006@x~itMQ|voq\u0017\u001cqoc1\u0005Wqk\u007fm\u0006\u001c}pnj\u000fW>Kex\u0004^u~hs\u0006\u007f\u007f{\u007fs\u0006";
      g[9] = "Q\u001avaS+M\u0000t=I?]\u0003?,M7[\u0006eaH3N\u0004?Ŝ";
      g[10] = "\u0002B~oFc\u0002Bi3Jl\u0018\ti-Jy\u001fx>r\u001c";
      g[11] = "\u0006!\u0015\r\u0002~\u0006!\u0002Q\u000eq\u001cj\u0002O\u000ed\u001b\u001bR\u0012_";
      g[12] = "ra]U\u00075n{_\t\u001d!~x\u0014\u0018\u0019)x}NU\u00140t=}\u0017\u001a\"|\u007fI";
      g[13] = "2s\u0017=mv.i\u0015awb>j^psj8o\u0004=~s4/\u0016v~w(s\u0015=rl9t\u001cv1N2e\u0005\u007fz@<u\u0015tpq$";
      g[14] = "\u0004W1n(F\u0018M322R\bNx#5A\u000e\u000b4)4WEg?.>~\nK7'?A)D%%";
      g[15] = "\u0018\\<XTA\u0004F>\u0004NU\u0014Eu\u0015IF\u0012\u00009\u001fHPYg\u0019\u001fHP\u0016L7\u0013";
      g[16] = "\u001e2`$&z\u0002(bx<n\u0012+)i;}\u0014nec:k_+bszF:%~";
      g[17] = "Ib$xbhUx&$x|E{m5|tC~7xqmO>%3qiSb&x}rBe/3>PIt6:u";
      g[18] = boolean.class;
      i[18] = "java/lang/Boolean";
      g[19] = "w\u001e$`9Kk\u0004&<#_{\u0007m-'W}\u00027`*NqB6:\"RkB\n ;Kl.6''Z}\u001e";
      g[20] = "]b\bA(\u001aVm\u0019\u000eU\u0002Ej\u0010G";
      g[21] = "g|>h\f<\u0012\\5g\u001dsoD&`\u0014:\u0007";
      g[22] = "|\u0015S(\tr`\u000fQt\u0013fp\f\u001ae\u0014uvIAr\u0012k`Iyg\u000foF\u0013]j\b";
      g[23] = "nf\n\u0010k\u0007r|\bLq\u0013b\u007fC]v\u0000d:\u001e[m\u0006hz\n\u0010W\u0007lv\bLJ\u0017u`\u0004P~";
      g[24] = "V!fZ\u001c\u007fJ;d\u0006\u0006kZ8/\u0017\u0001x\\}r\u0011\u001a~P=fZ,eV?d\u0015\u0000Y\\'u\u001d\u0000m";
      g[25] = "\u0000C&\u001eK\u001e)z:\u0004IB3n*\u0007\u0002S4},B_U/{ \u0002K\u001e\bj=\u0018E^<4";
      g[26] = "c\u000e+(P\u000e\u007f\u0014)tJ\u001ao\u0017beN\u0012i\u00128(K\u0016|\u0010bĆ";
      g[27] = "ggTDqXlhE\u000b\u0019XbgV";
      g[28] = float.class;
      i[28] = "java/lang/Float";
      g[29] = "[o#i~\u0019P`2&\u0012\u001a^b0i>";
      g[30] = "\u001f\f^\t1n\u0014\u0003OFP`\u001f\bK\u001c";
      g[31] = "e!\u0002\"&<2%Cg\u001c$1>rvr6!&BC{$=>_|z$\\x\u000f%!50=Xea_";
      g[32] = "\u0017qY\u0015g!\u0013*\u0002S\rե,sU\u0011a'SqH\u0007tZ";
      g[33] = "No'\u0004^`\u0013)v\u001bog\u0012m\u0007\u001b\tp\u007fx<\u0011^|\u001a`1\u0019\n\u001c\u0015w$\u0000_~\u0019|?\u0011o&N/p\u0010\u0003c\u0019o0z";
      g[34] = ">\u000bQ\u0018E;(_\fX+/8G{AW5;J=MH>nWMTL8:;\u0007\u0017\u0015i?WB@U)U";
      g[35] = "y\u000b\u001d\u0016\u0015\u0006~\u0018\u0016\u0017iW\u0015\u000b\u001f\u000e\u0018\u0005oV\u000f\u0017\u0019{x\u0006\u0006\u0006\u0017\u0001%\u0016\u001f\u0007i";
      g[36] = "~\u0002\u007f]iC'\\p7ёs~\u0002\u007f]iC'\\p";
      g[37] = "6[\u0013+d%o\u0005\u001cAĭ\u0015<SS `mc\u000f@!";
      g[38] = "nZ\u0018f\u0012\u0016\"S\u0002}/ʓP\u001eDbDI!\u001aJ>F+j\u0010D9EG/G\u0004y/";
      g[39] = "J`\u00170\u0012~\\4Jp|kL?\u001au\u0000|[\u000b\u0016r\u0000pG?\u0000\u000e\u001cu\u001d<\u0003|M`^k{4M/\u001c:\u0017q\u001ao\\P";
      g[40] = "\u0006\u001dtM\u0005X\u0002F/\u000boӊ=Ev\f\u0001\u001e_\u001de^\u001f#";
      g[41] = "|K\u001d|jd!\u0010\u00041\u001b:-\u001f\u0003!LmsOZM$j*\u0019\u0005< dv\u001b";
      g[42] = "k\u001a\u0006\u0004*c2D\tnгS7B]\u00059om\u0015\u0000\u000bR";
      g[43] = "Uyj3CN]sy2 8 \u0003NM|sUyj3CN]sy2";
      g[44] = "\t'qQ?m\u0015v;OSu\u0002)wX\u0014ek/vGb{\b,xV9\u000b\t'qQ?m\u0015v;OS";
      g[45] = "bd?\u001cb\u001c`y)\t\u001fŠY>{J~\\<ox\u0011fc";
      g[46] = "\u001dQ| nk\u0003\bf8\u0007y\u0017W}+@i~Xc,<k\u000eAg*h\u0007\u001dQ| nk\u0003\bf8\u0007";
      g[47] = "eE_y4\ts\u0011\u00029Z\u000fb\u0019z#;\u000fu\u0018HG7\u0005t\u0019P7 VwK3}kX3\u001f_8<\u0018su";
      g[48] = "p'Q\u000e7\u001er.R\t\u000eL\u001e.Q\u0017\u007f\u001edsA\u000e~`s#H\u001fp\u001a.3Q\u001e\u000e";
      g[49] = "S9pk\u0017F\ng\u007f\u0001˴vY:->\u000e\u001a\ta00";
      g[50] = ").gGs\u0019.4>@\u001f\u001es%aGrb.{0\u001eu\u000ek,p^\u001f";
      g[51] = "\u0004?<\n\u007f\u0001Yd%G\u000eTYz&\\bf\r;~\u0004\u000e\u000e\n`-Y\u007f\n\u0004</;4\u0000\n;,WqWJ{F";
      g[52] = "1k\u0017H5%3v\u0001]H5gp&@)1iC\u0010E\b3l`\tI2Z61\u0012\u001dt5v7\u0014DH";
      g[53] = "&0\u007f:ZWvkb4;@$*]dWW$0\u001dnXQr:mw\\W&VrcY\u0004(:\"8D\nI";
      g[54] = "R \\A\nkV{\u0007\u0007`Ϙi\"\u000eT\u001ez\u0012&U\u000fX";
      g[55] = "\u001f\u0005_\b\tx\u0012\u0011PJwrDu\u0011L\r&^EL\u0017\u0014k";
   }

   private static Class D(long var0, long var2) {
      Class var5 = null;
      int var4 = C(var0, var2);
      Object var6 = g[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4]);
            g[var4] = var5;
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = D(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = D(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = o(var12, var10, var11);
            if (var13 != null) {
               g[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = p(var14[var15], var10, var11);
                  if (var13 != null) {
                     g[var4] = var13;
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
               var12 = D(2137586816358032L, 0L);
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = i[var4];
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
               g[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = D(2137586816358032L, 0L);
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
                     g[var4] = var19;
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
               var23 = D(2137586816358032L, 0L);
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
         if (var8 != 'g' && var8 != 226 && var8 != 207 && var8 != 224) {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 225) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 200) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'g') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 226) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 207) {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_653C6C" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
