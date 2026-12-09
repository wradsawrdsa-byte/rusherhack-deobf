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
import net.minecraft.class_151;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.ChatUtils;
import org.rusherhack.client.impl.events.game.C_BBF07A;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class Module_812704 extends ToggleableModule {
   private final Timer Ϊ;
   private final NumberSetting<Float> ώ;
   private final BooleanSetting ű;
   private static final long a = C_D10D50.a(-3057541665232989186L, -1501731783146030356L, MethodHandles.lookup().lookupClass()).a(204091199754641L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[54];
   private static final String[] g = new String[54];

   public Module_812704() {
      long var1 = a ^ 94669282543567L;
      short var10005 = 12535;
      long var10006 = 5373143970384972459L ^ var1;
      short var10 = 30110;
      long var10007 = 7457206634958409668L ^ var1;
      var10007 = -6661314791586025745L;
      super("AutoRespawn", "Automatically respawn when you die", ModuleCategory.MISC);
      short var13 = 8534;
      long var10008 = 24924660935858957L ^ var1;
      var10008 = -6661598035869964203L;
      int var18 = 2 & 5;
      boolean var10010 = true;
      long var10009 = -6661779523074462636L;
      this.ű = new BooleanSetting("AutoRespawn", Boolean.valueOf((boolean)var18));
      short var11 = 31814;
      var10007 = 8935744661095695903L ^ var1;
      var10007 = -6662149396419618220L;
      var10008 = -6661862978086339704L;
      Float var16 = 0.0F;
      var10009 = -6661862978086339704L;
      Float var20 = 0.0F;
      long var22 = -6661862978086339704L;
      this.ώ = new NumberSetting<>("Automatically respawn when you die", var16, var20, 10.0F);
      this.Ϊ = new Timer();
      int var10003 = 1;
      Setting[] var10001 = new Setting[2];
      var10003 = (boolean)1;
      var10003 = 2 & 5;
      int var6 = 1;
      long var7 = -6664922101700026645L;
      var10001[var10003] = this.ű;
      var10003 = 3 & 5;
      var6 = 3 & 5;
      long var9 = -6660892583111436350L;
      var10001[var10003] = this.ώ;
      d<"þ">(this, var10001, -6661180476905784422L, var1);
   }

   @Subscribe(
      stage = Stage.PRE
   )
   private void Į(EventUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_812704.a J
      // 003: ldc2_w 75346580379379
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 3652665262968940713
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_95FCAA.Ӆ ()I
      // 011: istore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: ldc2_w 3654300341802087903
      // 01a: lload 2
      // 01b: pop2
      // 01c: pop2
      // 01d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 020: ldc2_w 3653312122834320011
      // 023: lload 2
      // 024: pop2
      // 025: pop2
      // 026: getfield net/minecraft/class_310.field_1755 Lnet/minecraft/class_437;
      // 029: instanceof net/minecraft/class_418
      // 02c: iload 4
      // 02e: ifeq 0a0
      // 031: ifeq 0f8
      // 034: goto 044
      // 037: ldc2_w 3653389895202855706
      // 03a: lload 2
      // 03b: pop2
      // 03c: pop2
      // 03d: checkcast net/minecraft/class_151
      // 040: invokestatic org/rusherhack/client/impl/Module_812704.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 043: athrow
      // 044: aload 1
      // 045: iload 4
      // 047: ifeq 0e5
      // 04a: goto 05a
      // 04d: ldc2_w 3653389895202855706
      // 050: lload 2
      // 051: pop2
      // 052: pop2
      // 053: checkcast net/minecraft/class_151
      // 056: invokestatic org/rusherhack/client/impl/Module_812704.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 059: athrow
      // 05a: dup
      // 05b: ldc2_w 3656268169471614254
      // 05e: lload 2
      // 05f: pop2
      // 060: pop2
      // 061: getfield org/rusherhack/client/impl/Module_812704.Ϊ Lorg/rusherhack/core/utils/Timer;
      // 064: swap
      // 065: ldc2_w 3653496696891393790
      // 068: lload 2
      // 069: pop2
      // 06a: pop2
      // 06b: getfield org/rusherhack/client/impl/Module_812704.ώ Lorg/rusherhack/core/setting/NumberSetting;
      // 06e: ldc2_w 3656308029112317821
      // 071: lload 2
      // 072: pop2
      // 073: pop2
      // 074: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 077: checkcast java/lang/Float
      // 07a: ldc2_w 3654340026721199788
      // 07d: lload 2
      // 07e: pop2
      // 07f: pop2
      // 080: invokevirtual java/lang/Float.floatValue ()F
      // 083: ldc 1000.0
      // 085: fmul
      // 086: f2d
      // 087: ldc2_w 3653014520147250448
      // 08a: lload 2
      // 08b: pop2
      // 08c: pop2
      // 08d: invokevirtual org/rusherhack/core/utils/Timer.passed (D)Z
      // 090: goto 0a0
      // 093: ldc2_w 3653389895202855706
      // 096: lload 2
      // 097: pop2
      // 098: pop2
      // 099: checkcast net/minecraft/class_151
      // 09c: invokestatic org/rusherhack/client/impl/Module_812704.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 09f: athrow
      // 0a0: ifeq 10b
      // 0a3: ldc2_w 3654300341802087903
      // 0a6: lload 2
      // 0a7: pop2
      // 0a8: pop2
      // 0a9: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0ac: ldc2_w 3656126735244446607
      // 0af: lload 2
      // 0b0: pop2
      // 0b1: pop2
      // 0b2: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0b5: ldc2_w 3652778792227895364
      // 0b8: lload 2
      // 0b9: pop2
      // 0ba: pop2
      // 0bb: invokevirtual net/minecraft/class_746.method_7331 ()V
      // 0be: ldc2_w 3654300341802087903
      // 0c1: lload 2
      // 0c2: pop2
      // 0c3: pop2
      // 0c4: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0c7: aconst_null
      // 0c8: ldc2_w 3652911339300840057
      // 0cb: lload 2
      // 0cc: pop2
      // 0cd: pop2
      // 0ce: checkcast net/minecraft/class_437
      // 0d1: invokevirtual net/minecraft/class_310.method_1507 (Lnet/minecraft/class_437;)V
      // 0d4: aload 1
      // 0d5: goto 0e5
      // 0d8: ldc2_w 3653389895202855706
      // 0db: lload 2
      // 0dc: pop2
      // 0dd: pop2
      // 0de: checkcast net/minecraft/class_151
      // 0e1: invokestatic org/rusherhack/client/impl/Module_812704.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e4: athrow
      // 0e5: ldc2_w 3656268169471614254
      // 0e8: lload 2
      // 0e9: pop2
      // 0ea: pop2
      // 0eb: getfield org/rusherhack/client/impl/Module_812704.Ϊ Lorg/rusherhack/core/utils/Timer;
      // 0ee: ldc2_w 3653409484037358005
      // 0f1: lload 2
      // 0f2: pop2
      // 0f3: pop2
      // 0f4: invokevirtual org/rusherhack/core/utils/Timer.reset ()V
      // 0f7: return
      // 0f8: aload 1
      // 0f9: ldc2_w 3656268169471614254
      // 0fc: lload 2
      // 0fd: pop2
      // 0fe: pop2
      // 0ff: getfield org/rusherhack/client/impl/Module_812704.Ϊ Lorg/rusherhack/core/utils/Timer;
      // 102: ldc2_w 3653409484037358005
      // 105: lload 2
      // 106: pop2
      // 107: pop2
      // 108: invokevirtual org/rusherhack/core/utils/Timer.reset ()V
      // 10b: return
   }

   @Subscribe
   private void š(C_BBF07A var1) {
      long var2 = a ^ 115436736954978L;
      Module_812704 var5 = this;

      try {
         long var8 = -1861026449268188346L;
         var8 = -1860834661169749012L;
         Boolean var10000 = (Boolean)var5.ű.getValue();
         var8 = -1863388765723044649L;
         if (var10000) {
            short var6 = 354;
            var8 = 5960504783629581975L ^ var2;
            var8 = -1864489123289387528L;
            int var10003 = 1;
            Object[] var13 = new Object[3];
            var10003 = (boolean)1;
            var10003 = 3 >> 2;
            int var10005 = 1;
            long var10004 = -1862376196723416754L;
            long var23 = -1861104167476125922L;
            long var24 = -1862767956393795442L;
            int var18 = (int)Globals.mc.field_1724.method_23317();
            long var25 = -1860646805933127098L;
            var13[var10003] = var18;
            var10003 = 2 ^ 3;
            var10005 = 2 ^ 3;
            var10004 = -1862376196723416754L;
            long var27 = -1861104167476125922L;
            long var28 = -1864236038540209137L;
            int var20 = (int)Globals.mc.field_1724.method_23318();
            long var29 = -1860646805933127098L;
            var13[var10003] = var20;
            boolean var30 = true;
            var10004 = -1862376196723416754L;
            long var31 = -1861104167476125922L;
            long var32 = -1864165007997822697L;
            int var22 = (int)Globals.mc.field_1724.method_23321();
            long var33 = -1860646805933127098L;
            var13[2] = var22;
            String var7 = d<"Â">("You died at X:%d, Y:%d, Z:%d", var13, -1862400896788842649L, var2);
            var8 = -1862482985979799817L;
            ChatUtils.print(var7);
         }
      } catch (class_151 var4) {
         long var10001 = -1863823138089169013L;
         throw a(var4);
      }
   }

   static {
      b();
      long var0 = a ^ 136708634384341L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[5];
      int var7 = 0;
      String var6 = "\u0096Ë\u008a\u001cÛÜ\u008cCZ \u0002L}%wm1äf\u000eÏ¬â\u008dTc\u0085C\u0010\u0094C\u0081à\u00907\u0016s\u0097\nùY»¹\u001e\u0015èc\u0014\u0010\u0019D)\u00adÉÁ\u0099\u001eõ8r\u0087#¸MÐ@\u0019\u0000Þ\u001e«]\u001fE¹ÝêÁ\u000bA1ð¢±tçÎÞ\u007fök\u0088iÐ\u008cS\u0094ª\u001cÂ\fbBñgÚ@c$ö <ý%\u0096ÝPY\u0099 \u0016\u0082ÝÇL\u001e\t\u001f ñ";
      int var8 = "\u0096Ë\u008a\u001cÛÜ\u008cCZ \u0002L}%wm1äf\u000eÏ¬â\u008dTc\u0085C\u0010\u0094C\u0081à\u00907\u0016s\u0097\nùY»¹\u001e\u0015èc\u0014\u0010\u0019D)\u00adÉÁ\u0099\u001eõ8r\u0087#¸MÐ@\u0019\u0000Þ\u001e«]\u001fE¹ÝêÁ\u000bA1ð¢±tçÎÞ\u007fök\u0088iÐ\u008cS\u0094ª\u001cÂ\fbBñgÚ@c$ö <ý%\u0096ÝPY\u0099 \u0016\u0082ÝÇL\u001e\t\u001f ñ"
         .length();
      char var5 = '0';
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
                     c = new String[5];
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

                  var6 = "õ¤×Ú\u0081C\u001cÚ\u0087oËMÐ\u0004\u0019\u0001öÒ\u0004\u0014`î\u008f\u0099 NÜ¬\u0099EÑ¸Ä}º²\u0018zºíÝ\u001akcH7é\u0014\u00127Uî*8ºDt";
                  var8 = "õ¤×Ú\u0081C\u001cÚ\u0087oËMÐ\u0004\u0019\u0001öÒ\u0004\u0014`î\u008f\u0099 NÜ¬\u0099EÑ¸Ä}º²\u0018zºíÝ\u001akcH7é\u0014\u00127Uî*8ºDt"
                     .length();
                  var5 = 24;
                  var12 = -1;
            }

            var13 = var6.substring(++var12, var12 + var5);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 6622;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_812704", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_812704" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 30;
               case 1 -> 41;
               case 2 -> 57;
               case 3 -> 43;
               case 4 -> 0;
               case 5 -> 55;
               case 6 -> 21;
               case 7 -> 50;
               case 8 -> 18;
               case 9 -> 32;
               case 10 -> 14;
               case 11 -> 8;
               case 12 -> 39;
               case 13 -> 49;
               case 14 -> 23;
               case 15 -> 2;
               case 16 -> 31;
               case 17 -> 48;
               case 18 -> 29;
               case 19 -> 19;
               case 20 -> 1;
               case 21 -> 28;
               case 22 -> 56;
               case 23 -> 17;
               case 24 -> 13;
               case 25 -> 22;
               case 26 -> 9;
               case 27 -> 53;
               case 28 -> 6;
               case 29 -> 34;
               case 30 -> 63;
               case 31 -> 4;
               case 32 -> 40;
               case 33 -> 7;
               case 34 -> 20;
               case 35 -> 44;
               case 36 -> 25;
               case 37 -> 54;
               case 38 -> 58;
               case 39 -> 59;
               case 40 -> 5;
               case 41 -> 16;
               case 42 -> 62;
               case 43 -> 38;
               case 44 -> 37;
               case 45 -> 26;
               case 46 -> 51;
               case 47 -> 24;
               case 48 -> 42;
               case 49 -> 33;
               case 50 -> 10;
               case 51 -> 45;
               case 52 -> 11;
               case 53 -> 36;
               case 54 -> 46;
               case 55 -> 12;
               case 56 -> 47;
               case 57 -> 27;
               case 58 -> 15;
               case 59 -> 3;
               case 60 -> 61;
               case 61 -> 60;
               case 62 -> 52;
               default -> 35;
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
      f[0] = "3kJ\"j18d[m\u000216kH";
      f[1] = float.class;
      g[1] = "java/lang/Float";
      f[2] = "9\u001cV\r\u001a2%\u0006TQ\u0000&5\u0005\u001f@\u0004.3\u0000E\r\u0001*&\u0002\u001fѯ";
      f[3] = "%\u0006m\tB\f9\u001coUX\u0018)\u001f$D_\u000b/ZyBD\r#\u001am\tr\u0016%\u0018oF^*/\u0000~N^\u001e";
      f[4] = "\u001eO>]8Y\u0015@/\u0012TZ\u001bB-]x";
      f[5] = boolean.class;
      g[5] = "java/lang/Boolean";
      f[6] = "YGK/H\fE]IsR\u0018U^\u0002bV\u0010S[X/[\t_\u001bJd[\rCGI/W\u0016R@@d\u00144YQYm_:WAIfU\u000bO";
      f[7] = "HSe\u0019\f1TIgE\u0016%DJ,T\u00116B\u000fwC\u0017(T\u000fTR\f7NNl";
      f[8] = "29Z^\u0003\t96K\u0011~\u0011*1BX";
      f[9] = "|B(y\u000fe`X*%\u0015qp[a4\u0011yv^;y\u001c`z\u001e)2\u001cdfB*y\u0010\u007fwE#2S]|T:;\u0018";
      f[10] = "i\t&,xv@0:6z*Z$*51;]7,pl=F1 0xva =*v6U~";
      f[11] = void.class;
      g[11] = "java/lang/Void";
      f[12] = "`?\u0019^bv|%\u001b\u0002xbl&P\u0013\u007fqjc\r\u0015dwf#\u0019^^vb/\u001b\u0002Cf{9\u0017\u001ew";
      f[13] = "\u0001\u000f\u007f-nw\u001d\u0015}qtc\r\u00166`sp\u000bSmwun\u001dSLjqg\u001c";
      f[14] = "\u000f>xFEQ\u000f>o\u001aI^\u0015uo\u0004IK\u0012\u0004;\\\u001e";
      f[15] = double.class;
      g[15] = "java/lang/Double";
      f[16] = ",+F\u0015F&'$WZ!$2/W\u0011\u001a";
      f[17] = int.class;
      g[17] = "java/lang/Integer";
      f[18] = "\f/,(qn\f/;t}a\u0016d;j}t\u0011\u0015k7,";
      f[19] = "3\u0004!\b-|/\u001e#T7h?\u001dhE0{9X5C+}5\u0018!\b\fl(\u0002/H8";
      f[20] = "!G$\u0016Ak*H5Y e!C1\u0003";
      f[21] = ")B-\u0016\tU)B:J\u0005Z3\t:T\u0005O4xh\rU";
      f[22] = "!CV{sbTc]tb-5mV\u007ffwA";
      f[23] = "#6\n\u0019'=?,\bE=)//CT9!)*\u0019\u001948%j\u0018C<$?j._4<\u00190\u0004[&";
      f[24] = "~\u0017\u0007\u00162\bb\r\u0005J(\u001cr\u000eN[,\u0014t\u000b\u0014\u0016!\rxK'T/\u001fp\t\u0013";
      f[25] = "  #d\u001bl<:!8\u0001x,9j)\u0005p*<0d\u0000t?>j̶";
      f[26] = "\u0006\u001b\u0013pi;\u0006\u001b\u0004,e4\u001cP\u00042e!\u001b!Sm3";
      f[27] = "'g@vJ\n.6\u0011t,O$?Wbk_M1X6\u0017\t6aKwN1'g@vJ\n.6\u0011t,";
      f[28] = "sD1\u0011\u001d\u000b2CiTrĜJ\u0002bU\u0012\b2\u0002~PC";
      f[29] = "##i\u0002\t\u001c$>1I2\u001b).1_eLwyi3[J:;>\rV\u0004!'";
      f[30] = "s@X62p~MR\u007f\u000e%r]=/j7r!\u000f93-m\u001f\u001b?~:\u001f";
      f[31] = "9op^4nxh(\u001b[\u03a2\u0000\"t^a8?)'Y:";
      f[32] = "R\rf&r.\u0001\u001a{e\u0000\u001a/0]Z<9\u001e\u0017d+o.\u0003T";
      f[33] = "C\f\fCzBH_\u000b\u0018B\u0005\u001bMH\u0014.}\u001bP\u000eF(\u0003\u001dGLEBF\u0016\fY\u0005(\u001f\b_\u000fy";
      f[34] = "+\u0002\u0006K&\u0014{F\u0001LC\u0000w^__*\fNP_O.j+]\u0001X?\u0000rCR\u000eC";
      f[35] = "Crm)6\r\u0006ev%\n\u001c\u0010rrbv\u000b\u0007F~ev\u0007\u001brh\u00195Z\u0019po}l\u001aC,\u0013)0\u001b\u0006rzct\u001b\r\u001d";
      f[36] = "\u000f4mTRdN35\u0011=c6%+\u000fS:\u0007:o\u0011\u0006\n[07\u0005\r;Dt)P=";
      f[37] = "\u0010\u001a\u000fgLA\u0017\u0007W,wF\u001a\u0017W: \u0011DG\u000eV\u0016G\u001f\u0011]fLH\u0006J";
      f[38] = "B\u0012to\u0004Y\u0003\u0015,*kϱ{^5<\u0012H\u0002\u0005w0S";
      f[39] = "c>\u0006n\u001adhm\u00015\"!?\u007fT(\"khyB;K!,yIT";
      f[40] = "6u_Q\\wreZk^gnqX,N\u000e33X\u0015E|e0EW 2sf\u000f\u0017Yvcc5";
      f[41] = "RKlV\\K_\u0005wJ7\u0010V\b~I[\"\u0001O%\u0014\u000euR\u0012#\u0011]\u000bT\u0005a\u00127";
      f[42] = "$\u0003\u000eza\u0006>\u000f\u001b'\u0006ҨD\b\u0000\u007f=]?X\u0013>de";
      f[43] = "j9\u0013<\u0006h:}\u0014;ch8fS($xQ9J\u007f\tj;`T,_\u0016j9\u0013<\u0006h:}\u0014;c";
      f[44] = "Hb0.\u0007{E,+2l L!\"1\u0000\u0012\u001efyolu\u001b 99\u0005?_ 2V";
      f[45] = "/H{jew-M{~\u000ef\u0012\u001c|v6+`EcjqJ/[d,o8vDxk\u000e";
      f[46] = "[\u001eJ7RGVPQ+9\u001c_]X(U.\b\u001a\u0003v\ty[G\u0005pS\u0007]PGs9";
      f[47] = "$!\u0014\u001fGw#<LT|{\"=HI\u0010Iv|\u0010\u0011|\u007f %C@L%/<\u0018.L$2:GG\u0006`21(";
      f[48] = "i34T\u0012_0,(\u0013sC333\u0005\u000f-i34T\u0012_0,(\u0013sC12m\n\u000e\u00100 9lNW6q7\u001e\u0017H*6V";
      f[49] = "R#p\u0018l2B!d\u001eU(G{h\u0007UmGx6\u001a'4Xdq{ej@aa\u0012/.@j\u000e";
      f[50] = "ggu>W`#wp\u0004E}<wcZB}&s\u001f=\u0014t%{mk\u0017ig\u001e";
      f[51] = "6b\u000b\tn?h5J\u001b\n42\u0005\u001f\u00166`bl\u0018\u000bn+";
      f[52] = "5<HCUs>oO\u0018m`\u0004;\r\u001bU-vb\u0012\u0007\u0012L9|\u0015A\f>`c\t\u0006m";
      f[53] = "FbS\u0011\r0K,H\rfkB!A\u000e\nY\u0015f\u001aPY\u000eF;\u001cV\fp@,^Uf";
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
               var12 = D(1411001144919717L, 0L);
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
               var23 = D(1411001144919717L, 0L);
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
               var23 = D(1411001144919717L, 0L);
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
         if (var8 != 236 && var8 != 'y' && var8 != 'a' && var8 != 238) {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 254) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 194) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 236) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'y') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'a') {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_812704" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
