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
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Module_E4C5BA extends ToggleableModule {
   public final BooleanSetting û;
   private final BooleanSetting Ό;
   public static Module_E4C5BA Ε;
   private final BooleanSetting x;
   private static final long a = C_D10D50.a(-2568455030879231067L, 6098828822568956721L, MethodHandles.lookup().lookupClass()).a(274480590815523L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[42];
   private static final String[] g = new String[42];

   public Module_E4C5BA() {
      long var1 = a ^ 45266890984679L;
      short var10006 = 18195;
      long var10007 = 1008609020651398696L ^ var1;
      short var13 = 11200;
      long var10008 = 6372795128277994233L ^ var1;
      var10008 = -102551116160904945L;
      super("EntityControl", "Ride entities without saddles and modify their speed", ModuleCategory.MOVEMENT);
      short var19 = 27725;
      long var10009 = 2183756036076522869L ^ var1;
      var10009 = -103319335984839802L;
      int var25 = 5 >> 2;
      int var10011 = 5 >> 2;
      long var10010 = -102783661538377314L;
      this.û = new BooleanSetting("Control", Boolean.valueOf((boolean)var25));
      short var14 = 24185;
      var10008 = 1624268514143174471L ^ var1;
      var10008 = -102971786191972665L;
      int var22 = 3 >> 1;
      int var28 = 3 >> 1;
      var10009 = -102783661538377314L;
      this.x = new BooleanSetting("HorseJump", Boolean.valueOf((boolean)var22));
      var10006 = 27233;
      var10007 = 1047720096604998491L ^ var1;
      var10007 = -103319335984839802L;
      int var17 = 3 >> 2;
      boolean var27 = true;
      var10008 = -102783661538377314L;
      this.Ό = new BooleanSetting("BoatFixYaw", Boolean.valueOf((boolean)var17));
      long var10003 = -102728588710535675L;
      Ε = this;
      boolean var3 = true;
      Setting[] var10001 = new Setting[3];
      boolean var4 = true;
      int var5 = 2 & 5;
      int var10005 = 1;
      long var7 = -99299861321827770L;
      var10001[var5] = this.û;
      int var6 = 2 ^ 3;
      var10005 = 2 ^ 3;
      long var9 = -102618240433937947L;
      var10001[var6] = this.x;
      boolean var10 = true;
      long var11 = -99884487275651468L;
      var10001[2] = this.Ό;
      d<"Ü">(this, var10001, -100178573831788643L, var1);
   }

   @Subscribe
   private void ʦ(EventUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_E4C5BA.a J
      // 003: ldc2_w 115514261705881
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -1809398865213601417
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 1
      // 018: ldc2_w -1806737960452114021
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/client/impl/Module_E4C5BA.x Lorg/rusherhack/core/setting/BooleanSetting;
      // 021: ldc2_w -1806800943329243308
      // 024: lload 2
      // 025: pop2
      // 026: pop2
      // 027: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 02a: checkcast java/lang/Boolean
      // 02d: ldc2_w -1809385530159137898
      // 030: lload 2
      // 031: pop2
      // 032: pop2
      // 033: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 036: aload 4
      // 038: ifnull 09e
      // 03b: ifeq 07f
      // 03e: goto 04e
      // 041: ldc2_w -1809682770175237643
      // 044: lload 2
      // 045: pop2
      // 046: pop2
      // 047: checkcast net/minecraft/class_151
      // 04a: invokestatic org/rusherhack/client/impl/Module_E4C5BA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 04d: athrow
      // 04e: ldc2_w -1810124156061110043
      // 051: lload 2
      // 052: pop2
      // 053: pop2
      // 054: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 057: ldc2_w -1807052505470034835
      // 05a: lload 2
      // 05b: pop2
      // 05c: pop2
      // 05d: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 060: checkcast org/rusherhack/client/api/accessors/entity/IMixinLocalPlayer
      // 063: fconst_1
      // 064: ldc2_w -1809832656846413158
      // 067: lload 2
      // 068: pop2
      // 069: pop2
      // 06a: invokeinterface org/rusherhack/client/api/accessors/entity/IMixinLocalPlayer.setJumpRidingScale (F)V 2
      // 06f: goto 07f
      // 072: ldc2_w -1809682770175237643
      // 075: lload 2
      // 076: pop2
      // 077: pop2
      // 078: checkcast net/minecraft/class_151
      // 07b: invokestatic org/rusherhack/client/impl/Module_E4C5BA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 07e: athrow
      // 07f: aload 1
      // 080: ldc2_w -1809493007789930998
      // 083: lload 2
      // 084: pop2
      // 085: pop2
      // 086: getfield org/rusherhack/client/impl/Module_E4C5BA.Ό Lorg/rusherhack/core/setting/BooleanSetting;
      // 089: ldc2_w -1806800943329243308
      // 08c: lload 2
      // 08d: pop2
      // 08e: pop2
      // 08f: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 092: checkcast java/lang/Boolean
      // 095: ldc2_w -1809385530159137898
      // 098: lload 2
      // 099: pop2
      // 09a: pop2
      // 09b: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 09e: ifeq 111
      // 0a1: ldc2_w -1810124156061110043
      // 0a4: lload 2
      // 0a5: pop2
      // 0a6: pop2
      // 0a7: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0aa: ldc2_w -1807052505470034835
      // 0ad: lload 2
      // 0ae: pop2
      // 0af: pop2
      // 0b0: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0b3: ldc2_w -1806597124443014761
      // 0b6: lload 2
      // 0b7: pop2
      // 0b8: pop2
      // 0b9: invokevirtual net/minecraft/class_1297.method_5854 ()Lnet/minecraft/class_1297;
      // 0bc: dup
      // 0bd: astore 0
      // 0be: aload 4
      // 0c0: ifnull 0ea
      // 0c3: instanceof net/minecraft/class_1690
      // 0c6: ifeq 111
      // 0c9: goto 0d9
      // 0cc: ldc2_w -1809682770175237643
      // 0cf: lload 2
      // 0d0: pop2
      // 0d1: pop2
      // 0d2: checkcast net/minecraft/class_151
      // 0d5: invokestatic org/rusherhack/client/impl/Module_E4C5BA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d8: athrow
      // 0d9: aload 0
      // 0da: goto 0ea
      // 0dd: ldc2_w -1809682770175237643
      // 0e0: lload 2
      // 0e1: pop2
      // 0e2: pop2
      // 0e3: checkcast net/minecraft/class_151
      // 0e6: invokestatic org/rusherhack/client/impl/Module_E4C5BA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e9: athrow
      // 0ea: checkcast net/minecraft/class_1690
      // 0ed: ldc2_w -1810124156061110043
      // 0f0: lload 2
      // 0f1: pop2
      // 0f2: pop2
      // 0f3: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0f6: ldc2_w -1807052505470034835
      // 0f9: lload 2
      // 0fa: pop2
      // 0fb: pop2
      // 0fc: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0ff: ldc2_w -1809571234226764048
      // 102: lload 2
      // 103: pop2
      // 104: pop2
      // 105: invokevirtual net/minecraft/class_1297.method_36454 ()F
      // 108: ldc2_w -1809649036940482211
      // 10b: lload 2
      // 10c: pop2
      // 10d: pop2
      // 10e: invokevirtual net/minecraft/class_1297.method_36456 (F)V
      // 111: return
   }

   static {
      b();
      long var0 = a ^ 114169495071587L;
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
      String var6 = "OaÀ\u0017R7\nA³×\u0012ô\u009e\u0084\u0010Ç\"4R¿Õ\u008e³\u00ad :[jS[îÎé\t»W/\n\u009bp\u0013c\u008eaýÎ\u008c%\u0091¯B\u00adÍÕN§\u001f\u0010¤{4:$a\u0098Z°k.]\u0010\u0093\u000b1";
      int var8 = "OaÀ\u0017R7\nA³×\u0012ô\u009e\u0084\u0010Ç\"4R¿Õ\u008e³\u00ad :[jS[îÎé\t»W/\n\u009bp\u0013c\u008eaýÎ\u008c%\u0091¯B\u00adÍÕN§\u001f\u0010¤{4:$a\u0098Z°k.]\u0010\u0093\u000b1"
         .length();
      char var5 = 24;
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

                  var6 = "\u0015~¶c^\f\u0097Ã Cp±Ê³\u0086Ì=Sî%^\u001f\u000e\u0085Ég\n\f\n\u0019o¶Cw\u0093ÃA\u0098´\u0003M5\u0002ùP9\nð[LH\u0084\u0019Þ¦½\nÁ[íý<X\u0098\u0007\u0000&\u0083U§\u0097±\t¶h\u0095«£¦ ¾E\u0094\u0000ìÔ\u009f\u009aä?\u0092µÿ\u0006\u008b\u001c\u0018[\u008b\u0099ën\u008b]ð\u0006\u009c±\u008cÚ·\u001e]ÿ(\u009eßºÞþ\u001b";
                  var8 = "\u0015~¶c^\f\u0097Ã Cp±Ê³\u0086Ì=Sî%^\u001f\u000e\u0085Ég\n\f\n\u0019o¶Cw\u0093ÃA\u0098´\u0003M5\u0002ùP9\nð[LH\u0084\u0019Þ¦½\nÁ[íý<X\u0098\u0007\u0000&\u0083U§\u0097±\t¶h\u0095«£¦ ¾E\u0094\u0000ìÔ\u009f\u009aä?\u0092µÿ\u0006\u008b\u001c\u0018[\u008b\u0099ën\u008b]ð\u0006\u009c±\u008cÚ·\u001e]ÿ(\u009eßºÞþ\u001b"
                     .length();
                  var5 = '`';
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 24495;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_E4C5BA", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_E4C5BA" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 2;
               case 1 -> 56;
               case 2 -> 47;
               case 3 -> 43;
               case 4 -> 42;
               case 5 -> 32;
               case 6 -> 6;
               case 7 -> 11;
               case 8 -> 27;
               case 9 -> 7;
               case 10 -> 33;
               case 11 -> 52;
               case 12 -> 46;
               case 13 -> 15;
               case 14 -> 3;
               case 15 -> 36;
               case 16 -> 57;
               case 17 -> 13;
               case 18 -> 1;
               case 19 -> 9;
               case 20 -> 53;
               case 21 -> 30;
               case 22 -> 59;
               case 23 -> 25;
               case 24 -> 31;
               case 25 -> 12;
               case 26 -> 23;
               case 27 -> 18;
               case 28 -> 34;
               case 29 -> 8;
               case 30 -> 10;
               case 31 -> 39;
               case 32 -> 20;
               case 33 -> 51;
               case 34 -> 41;
               case 35 -> 14;
               case 36 -> 21;
               case 37 -> 44;
               case 38 -> 58;
               case 39 -> 28;
               case 40 -> 19;
               case 41 -> 45;
               case 42 -> 62;
               case 43 -> 22;
               case 44 -> 55;
               case 45 -> 4;
               case 46 -> 48;
               case 47 -> 0;
               case 48 -> 50;
               case 49 -> 54;
               case 50 -> 63;
               case 51 -> 26;
               case 52 -> 29;
               case 53 -> 61;
               case 54 -> 37;
               case 55 -> 17;
               case 56 -> 40;
               case 57 -> 49;
               case 58 -> 38;
               case 59 -> 5;
               case 60 -> 16;
               case 61 -> 60;
               case 62 -> 24;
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
      f[0] = "7cz\f}S+yxPgG;z3A`T=?hVfJ+?MCfT";
      f[1] = "\u001f>R@\u000b\u0005\u00141C\u000fv\u001d\u00076JF";
      f[2] = "D+\u000bFN\u000bX1\t\u001aT\u001fH2B\u000bP\u0017N7\u0018FU\u0013[5BΊ";
      f[3] = "\u0003>\u001fn\u000fS\u001f$\u001d2\u0015G\u000f'V#\u0012T\tb\u000b%\tR\u0005\"\u001fn?I\u0003 \u001d!\u0013u\t8\f)\u0013A";
      f[4] = ",{Y2#\u00160a[n9\u0002 b\u0010\u007f=\n&gJ20\u0013*'Xy0\u00176{[2<\f'|Ry\u007f.,mKp4 \"}[{>\u0011:";
      f[5] = "y\u001a\u0001Yy\u0012e\u0000\u0003\u0005c\u0006u\u0003H\u0014g\u000es\u0006\u0012Yj\u0017\u007fF\u0013\u0003b\u000beF\t\u0015a\u0002u\u001c\u0015Y[\u000bw\u0011\u0003\u0005B\tf\u001d\u0012";
      f[6] = "]\ts\r\u0018TV\u0006bBtWX\u0004`\rX";
      f[7] = boolean.class;
      g[7] = "java/lang/Boolean";
      f[8] = "B=]p\u0003\u0010^'_,\u0019\u0004N$\u0014=\u001d\fH!Np\u0010\u0015Da\\;\u0010\u0011X=_p\u001c\nI:V;_(B+O2\u0014";
      f[9] = "\u0013RS&f\u001b:kO<dG \u007f_?/V'lYzrP<jU:f\u001b\u001b{H h[/%";
      f[10] = void.class;
      g[10] = "java/lang/Void";
      f[11] = "8i)\r\u0004:8i>Q\b5\"\">O\b %Sj\u0017_";
      f[12] = "Pm9\u000bp8Pm.W|7J&.I|\"MW|\u0017$f";
      f[13] = "\u0013d\u0019Qvm\u0013d\u000e\rzb\t/\u000e\u0013zw\u000e^^N+";
      f[14] = "\u0004Q\u0013gAQ\u0018K\u0011;[E\bHZ*\\V\u000e\r\u0007,GP\u0002M\u0013g`A\u001fW\u001d'T";
      f[15] = "A3jHa\u0011J<{\u0007\u0000\u001fA7\u007f]";
      f[16] = float.class;
      g[16] = "java/lang/Float";
      f[17] = "d\n\f\u0002Vix\u0010\u000e^L}h\u0013EOHun\u0016\u001f\u0002Mq{\u0014EŜ";
      f[18] = "sw>=n\bZN\"'lT@Z2$'EGI4azC\\O8!n\b{^%;`HO\u0000";
      f[19] = "JNuQL\u0013VTw\rV\u0007FW<\u001cR\u000f@RfQ_\u0016L\u0012s\u001c]\u0003VO}\rMH@Rf\u0016J\u001f\u000bu_\u0016F\u000fKp}\u001c_\nuPs\u0006[\u0014";
      f[20] = "\u0013\bX/\f\u001e\u0013\bOs\u0000\u0011\tCOm\u0000\u0004\u000e2\u001d7XG";
      f[21] = "p9QT\u001d\u0006p9F\b\u0011\tjrF\u0016\u0011\u001cm\u0003\u0014OA";
      f[22] = "'L\u000b2<#;V\tn&7+UB\u007f\"?-P\u00182/&!\u0010+p!4)R\u001f";
      f[23] = "\u000fr}(P0\u0005k>SM\n\u0011&p!\u0018q\u0014kmS\u001f7\u001fiy(\u001az\u0002\u001b";
      f[24] = "%Mz\u001b\u000bl,@b\u001e6Θ\u001c\u0013}B\u000f8u\u001apZ\n";
      f[25] = ";\fbU\u001062\u0001zP-/\u0002Qe\u0014T1z\u0007~\u0006\\";
      f[26] = ":\f\\,\u0010\u0004{\u0018S#--G-x\u0003`.\\s\u000f9D\u0002=\u001fN-K\r";
      f[27] = "7jyEK\u00117ozO%\u0006j.x\u0018I4:b%C%S{,'D\u001a\u001ae1%\u007f";
      f[28] = "DWU'9}@\u0018\u0001pBh\u007fWVf0=\u0004R\u001b{B:BY\u0019o9?\u000fDk";
      f[29] = "\u0007m=>&%R#,nF9W<)n\u0011n\tkq\u0002voWk#pvjTa";
      f[30] = "8vR(W;l3Ce(k<7f}Ly<KQiQ}jv\u0005~J;Q";
      f[31] = "\u0015p/?}kVl8;E,@m45\u0002<)4)9t+\u0012u$>\u007fR\u0015p/?}kVl8;E";
      f[32] = "~5@\u001f\"Vw8X\u001a\u001fλGhG^fQ?>\\Ln";
      f[33] = "4jQ\u0003Hs4oR\t&di.P^JV?l\f\u0004\u001a\u0001n(O\\A?{kQ]&";
      f[34] = ")s\u00107\u0006Hjo\u00073>\u001brm\u0012=W\u0017Kc\u0012-Sq(j\u0017aGJig\u0010j>";
      f[35] = "\u0004\u000e2g\u0018<\fK.h(\u009en\u0019/?V1\u0004\u000028HU";
      f[36] = "QZ$yk\rVYkt\u0019\u0015\u0002\n5ce\u0002\u0015>9de\u000e\t\n/\u0018r\r\t\u001b0rk\u0010\u000e\u0005T'zS\n\u0005j%k\u0013\u000be";
      f[37] = "Y\u00166J^9HC(\u0004g+XT\u0006E\u0002(oI(Y\u0001?nC-\\\nP_R;]\u0000nJ\u0011%\\goV\u0014!XYmGT 8";
      f[38] = "l{\u00188\u001dekz\u001c=zdlf\u001e$\u0016V:$B~D\u0001k`\u0001&\u001d?~#\u001f'z>b&\u001b#D<sf\u001aC";
      f[39] = "\u0007\tI\u0001m\t\u000e\u0004Q\u0004P\t>\u0000\u0019\u00011]]\t\u0013_5`P^\u0010Ym\u0003YTN]P";
      f[40] = "\u001bnExdz\u0012c]}Yà\"3B9 }ZeY+(";
      f[41] = "z\u000e30y\u001bzL5t\u0006\u001d\u007ft83vDt\u0006m}g\u0014";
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
               var12 = D(1102327118559907L, 0L);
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
               var23 = D(1102327118559907L, 0L);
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
               var23 = D(1102327118559907L, 0L);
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
         if (var8 != 'I' && var8 != 'U' && var8 != 'e' && var8 != 'J') {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 220) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 199) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'I') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'U') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'e') {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_E4C5BA" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
