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
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.events.game.C_107C0D;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Module_A373A4 extends ToggleableModule {
   private final NumberSetting<Float> Ơ;
   private static final long a = C_D10D50.a(1410697164838948058L, -2297215741099583323L, MethodHandles.lookup().lookupClass()).a(167507035543410L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[31];
   private static final String[] g = new String[31];

   @Subscribe
   private void ʐ(C_107C0D param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_A373A4.a J
      // 003: ldc2_w 107113941060677
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 6961906785730071106
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 0
      // 018: ldc2_w 6961806301816222060
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: invokevirtual org/rusherhack/client/impl/events/game/C_107C0D.ҭ ()Lnet/minecraft/class_2248;
      // 021: instanceof net/minecraft/class_2386
      // 024: aload 4
      // 026: ifnull 0cc
      // 029: ifne 0b8
      // 02c: goto 03c
      // 02f: ldc2_w 6962276968131897248
      // 032: lload 2
      // 033: pop2
      // 034: pop2
      // 035: checkcast net/minecraft/class_151
      // 038: invokestatic org/rusherhack/client/impl/Module_A373A4.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 03b: athrow
      // 03c: aload 0
      // 03d: ldc2_w 6961806301816222060
      // 040: lload 2
      // 041: pop2
      // 042: pop2
      // 043: invokevirtual org/rusherhack/client/impl/events/game/C_107C0D.ҭ ()Lnet/minecraft/class_2248;
      // 046: ldc2_w 6962437938380143824
      // 049: lload 2
      // 04a: pop2
      // 04b: pop2
      // 04c: getstatic net/minecraft/class_2246.field_10225 Lnet/minecraft/class_2248;
      // 04f: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 052: aload 4
      // 054: ifnull 0cc
      // 057: goto 067
      // 05a: ldc2_w 6962276968131897248
      // 05d: lload 2
      // 05e: pop2
      // 05f: pop2
      // 060: checkcast net/minecraft/class_151
      // 063: invokestatic org/rusherhack/client/impl/Module_A373A4.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 066: athrow
      // 067: ifne 0b8
      // 06a: goto 07a
      // 06d: ldc2_w 6962276968131897248
      // 070: lload 2
      // 071: pop2
      // 072: pop2
      // 073: checkcast net/minecraft/class_151
      // 076: invokestatic org/rusherhack/client/impl/Module_A373A4.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 079: athrow
      // 07a: aload 0
      // 07b: ldc2_w 6961806301816222060
      // 07e: lload 2
      // 07f: pop2
      // 080: pop2
      // 081: invokevirtual org/rusherhack/client/impl/events/game/C_107C0D.ҭ ()Lnet/minecraft/class_2248;
      // 084: ldc2_w 6961754372413158141
      // 087: lload 2
      // 088: pop2
      // 089: pop2
      // 08a: getstatic net/minecraft/class_2246.field_10384 Lnet/minecraft/class_2248;
      // 08d: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 090: aload 4
      // 092: ifnull 0d0
      // 095: goto 0a5
      // 098: ldc2_w 6962276968131897248
      // 09b: lload 2
      // 09c: pop2
      // 09d: pop2
      // 09e: checkcast net/minecraft/class_151
      // 0a1: invokestatic org/rusherhack/client/impl/Module_A373A4.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0a4: athrow
      // 0a5: ifeq 0cf
      // 0a8: goto 0b8
      // 0ab: ldc2_w 6962276968131897248
      // 0ae: lload 2
      // 0af: pop2
      // 0b0: pop2
      // 0b1: checkcast net/minecraft/class_151
      // 0b4: invokestatic org/rusherhack/client/impl/Module_A373A4.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b7: athrow
      // 0b8: bipush 1
      // 0b9: dup
      // 0ba: dup
      // 0bb: pop2
      // 0bc: goto 0cc
      // 0bf: ldc2_w 6962276968131897248
      // 0c2: lload 2
      // 0c3: pop2
      // 0c4: pop2
      // 0c5: checkcast net/minecraft/class_151
      // 0c8: invokestatic org/rusherhack/client/impl/Module_A373A4.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0cb: athrow
      // 0cc: goto 0d3
      // 0cf: bipush 0
      // 0d0: bipush 1
      // 0d1: dup
      // 0d2: pop2
      // 0d3: istore 5
      // 0d5: iload 5
      // 0d7: ifeq 113
      // 0da: aload 0
      // 0db: aload 1
      // 0dc: ldc2_w 6962200559429399454
      // 0df: lload 2
      // 0e0: pop2
      // 0e1: pop2
      // 0e2: getfield org/rusherhack/client/impl/Module_A373A4.Ơ Lorg/rusherhack/core/setting/NumberSetting;
      // 0e5: ldc2_w 6962083261777172599
      // 0e8: lload 2
      // 0e9: pop2
      // 0ea: pop2
      // 0eb: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0ee: checkcast java/lang/Float
      // 0f1: ldc2_w 6961579578899170965
      // 0f4: lload 2
      // 0f5: pop2
      // 0f6: pop2
      // 0f7: invokevirtual java/lang/Float.floatValue ()F
      // 0fa: ldc2_w 6961470436141261093
      // 0fd: lload 2
      // 0fe: pop2
      // 0ff: pop2
      // 100: invokevirtual org/rusherhack/client/impl/events/game/C_107C0D.Ǐ (F)V
      // 103: goto 113
      // 106: ldc2_w 6962276968131897248
      // 109: lload 2
      // 10a: pop2
      // 10b: pop2
      // 10c: checkcast net/minecraft/class_151
      // 10f: invokestatic org/rusherhack/client/impl/Module_A373A4.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 112: athrow
      // 113: return
   }

   public Module_A373A4() {
      long var1 = a ^ 30234874159960L;
      int var10001 = 3 & 5;
      short var10004 = 16646;
      long var10005 = 1781573854672551632L ^ var1;
      short var6 = 28307;
      long var10006 = 6103422142450094406L ^ var1;
      String var7 = C_7B66BF.Ӿ("Go fast on ice");
      var10006 = 1117833410514561307L;
      super("IceSpeed", var7, ModuleCategory.MOVEMENT);
      short var8 = 7127;
      var10006 = 3092239969529996291L ^ var1;
      var10006 = 1117387511413175811L;
      long var10007 = 1117625176744396477L;
      Float var14 = 1.5F;
      long var10008 = 1117625176744396477L;
      Float var15 = 1.0F;
      long var10009 = 1117625176744396477L;
      this.Ơ = new NumberSetting<>("IceSpeed", var14, var15, 2.0F);
      int var10003 = 1;
      Setting[] var3 = new Setting[var10001];
      var10003 = (boolean)1;
      var10003 = 3 & 4;
      boolean var9 = true;
      var10005 = 1117964257054940291L;
      var3[var10003] = this.Ơ;
      d<"W">(this, var3, 1117092978282270411L, var1);
   }

   static {
      b();
      long var0 = a ^ 91142126845690L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[3];
      int var7 = 0;
      String var6 = "q\u0088â^\u0084°H%ÀÆBÿ@\u0094ù- 0\u001d \u009eíÊ¯Þ: oþéß¼L\u0095ÿ÷\u009ey´5\u0085ÊÞn\u009dRéÂ\u0092 ä~8ê}ÌyÛ\u0002¬º\r\u0087\u0089RÜÈ\u0090\u0016ÇE\u0091,/ %Ïü\u0087\u0088O¢";
      int var8 = "q\u0088â^\u0084°H%ÀÆBÿ@\u0094ù- 0\u001d \u009eíÊ¯Þ: oþéß¼L\u0095ÿ÷\u009ey´5\u0085ÊÞn\u009dRéÂ\u0092 ä~8ê}ÌyÛ\u0002¬º\r\u0087\u0089RÜÈ\u0090\u0016ÇE\u0091,/ %Ïü\u0087\u0088O¢"
         .length();
      char var5 = 16;
      int var4 = -1;

      while (true) {
         byte[] var10 = var2.doFinal(var6.substring(++var4, var4 + var5).getBytes("ISO-8859-1"));
         String var13 = a(var10).intern();
         byte var10001 = -1;
         var9[var7++] = var13;
         if ((var4 += var5) >= var8) {
            b = var9;
            c = new String[3];
            return;
         }

         var5 = var6.charAt(var4);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 12370;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_A373A4", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_A373A4" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 1 -> 29;
               case 2 -> 4;
               case 3 -> 19;
               case 4 -> 23;
               case 5 -> 1;
               case 6 -> 36;
               case 7 -> 32;
               case 8 -> 35;
               case 9 -> 37;
               case 10 -> 34;
               case 11 -> 45;
               case 12 -> 33;
               case 13 -> 41;
               case 14 -> 52;
               case 15 -> 24;
               case 16 -> 25;
               case 17 -> 60;
               case 18 -> 3;
               case 19 -> 17;
               case 20 -> 15;
               case 21 -> 55;
               case 22 -> 61;
               case 23 -> 7;
               case 24 -> 26;
               case 25 -> 28;
               case 26 -> 27;
               case 27 -> 10;
               case 28 -> 9;
               case 29 -> 14;
               case 30 -> 13;
               case 31 -> 43;
               case 32 -> 39;
               case 33 -> 22;
               case 34 -> 48;
               case 35 -> 21;
               case 36 -> 54;
               case 37 -> 58;
               case 38 -> 42;
               case 39 -> 18;
               case 40 -> 46;
               case 41 -> 8;
               case 42 -> 47;
               case 43 -> 38;
               case 44 -> 40;
               case 45 -> 5;
               case 46 -> 53;
               case 47 -> 20;
               case 48 -> 56;
               case 49 -> 51;
               case 50 -> 50;
               case 51 -> 59;
               case 52 -> 44;
               case 53 -> 11;
               case 54 -> 12;
               case 55 -> 0;
               case 56 -> 30;
               case 57 -> 63;
               case 58 -> 31;
               case 59 -> 16;
               case 60 -> 62;
               case 61 -> 6;
               case 62 -> 49;
               default -> 57;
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
      f[0] = " \u0015$\u000b\u0019\u001a+\u001a5Dq\u001a%\u0015&";
      f[1] = float.class;
      g[1] = "java/lang/Float";
      f[2] = "2\u0007b\t:9.\u001d`U ->\u001e+D$%8\u001bq\t)<4[cB)8(\u0007`\t%#9\u0000iBf\u00012\u0011pK-\u000f<\u0001`@'>$";
      f[3] = "\f_|\u0012v\u0019\u0010E~Nl\r\u0000F5_h\u0005\u0006Co\u0012m\u0001\u0013A5ʟ";
      f[4] = "\u0012@?\u0001.\\\u000eZ=]4H\u001eYvL3[\u0018\u001c+J(]\u0014\\?\u0001\u0012\\\u0010P=]\u000fL\tF1A;";
      f[5] = "5\u0004\u0010Uu\r)\u001e\u0012\to\u00199\u001dY\u0018k\u0011?\u0018\u0003Uf\b3X\u0011\u001ef\f/\u0004\u0012Uj\u0017>\u0003\u001b\u001e)55\u0012\u0002\u0017b";
      f[6] = "n:\f7,mG\u0003\u0010-.1]\u0017\u0000.e Z\u0004\u0006k8&A\u0002\n+,mf\u0013\u00171\"-RM";
      f[7] = void.class;
      g[7] = "java/lang/Void";
      f[8] = "\u007fkuVd{cqw\n~osr<\u001by|u7g\f\u007fbc7F\u0011{kb";
      f[9] = "\u00015(E5S\n:9\nHK\u0019=0C";
      f[10] = "=tI\u0011r\n=t^M~\u0005'?^S~\u0010 N\u000f\r+U";
      f[11] = "\u0013\u001dy\u0017)7\u0013\u001dnK%8\tVnU%-\u000e'?\u000bpf";
      f[12] = "(>[|>\u000f4$Y $\u001b$'\u00121#\b\"bO78\u000e.\"[|\u001f\u001f38U<+";
      f[13] = "Z t\u0004qwQ/eK\u0010yZ$a\u0011";
      f[14] = "s\f-Ys\u000es\f:\u0005\u007f\u0001iG:\u001b\u007f\u0014n6hB/";
      f[15] = "\u000e~>\\\u000e\u0014\u0012d<\u0000\u0014\u0000\u0002gw\u0011\u0010\b\u0004b-\\\u0015\f\u0011`w\u0017\n\u0004\u000fx*\\\u001b\u0000\fiwɉ";
      f[16] = "./\u0003O,\u000325\u0001\u00136\u0017\"6J\u00022\u001f$3\u0010O7\u001b11Jđ";
      f[17] = "_8\u0007\u0004V*v\u0001\u001b\u001eTvl\u0015\u000b\u001d\u001fgk\u0006\rXBap\u0000\u0001\u0018V*W\u0011\u001c\u0002XjcO";
      f[18] = "\u001dMz\bJ^SB+\n,QCBrZ{\u0006\u001a\u0015,\u000b,\u0000^\u0013'IJ]A]k";
      f[19] = "?;i\u0016Wx;6?|\u0010nd(>;\u0000\u0007r?j\u0013\u000ebk')|Qi:?j\u0003UdlU";
      f[20] = "RTd\u001f[\u0013Q\u000f2\u0007%0,lC'h3727\u0004O\b\u0015T4_\u0019\u0010";
      f[21] = "D,`oQ*\u001b ihl8\u0019!Xl\b*\u0019]7:\u0005o\u001b&ic\u000e:t";
      f[22] = "?^7\u0004 \u0005;K)\u0015\u0018Ǐ\u0005\u001coPa\u001ahUd\u001bd";
      f[23] = "s\r~hlcw\u0018`yThIEa43x7L%=2\u0001x\b,b-\u007fqL%cT";
      f[24] = "\u000fR\\\u0005\u0019PA]\r\u0007\u007f_Q]TW(\b\b\u000b\u0000\u0007\u007f\u000eL\f\u0001D\u0019SSBM";
      f[25] = "\u0003m%BNz\u0013rz\u0002pӡj1;\u000fA;\fl$A\rD";
      f[26] = "\rO\\`FN]\u0014A7#ìgAE1^ZZU\u0007\"L'";
      f[27] = "O#\u0007apw\t,\u0019~Af\u00191\u0002`=q\u000e\u0005\u000eg=}\u00121\u0018\u001b+a\u0018#\u001e&?#\u000b1c&-a\u001a`[}q{\u000b^";
      f[28] = "nlQJ`'~s\u000e\n^Ǟ\u0007}Y\u00021ybdAA^$kr]\u0005f\u007f7hL;";
      f[29] = "\u0004\u00060~\n\n\u0000\u000bf\u0014]\u0011\\\u0001vJZ\u0011F\u0005\nfYLT\bo\u007fA\u000f;";
      f[30] = "4,\b[%cc W\u001fKq\tlZT*9f9\u000fI&]79@D/2bl]HK";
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
               var12 = D(934572036273962L, 0L);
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
               var23 = D(934572036273962L, 0L);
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
               var23 = D(934572036273962L, 0L);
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
         if (var8 != 'N' && var8 != 232 && var8 != 202 && var8 != 250) {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'W') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'R') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'N') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 232) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 202) {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_A373A4" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
