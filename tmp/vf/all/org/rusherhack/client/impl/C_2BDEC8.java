package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.ui.panel.PanelBase;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.OptionSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.setting.StringSetting;
import org.rusherhack.core.utils.Version;
import org.rusherhack.local.LocalAccess;

public final class C_2BDEC8 extends C_A80DA6 {
   private C_7CE98F Ĵ;
   private static final long j = C_D10D50.a(-7504377433454858032L, 6348139193521014809L, MethodHandles.lookup().lookupClass()).a(87262966914445L);
   private static final String l;
   private static final Object[] m = new Object[40];
   private static final String[] q = new String[40];

   @Override
   public String Ъ() {
      long var1 = j ^ 43444552703835L;
      long var10001 = 6762178106331146080L;
      var10001 = 6761808712909535677L;
      return super.ƀ.getDisplayValue();
   }

   public C_2BDEC8(PanelBase<?> var1, C_007646 var2, StringSetting var3) {
      int var10006 = 3 & 5;
      this(var1, var2, var3, (boolean)(3 & 5));
   }

   public C_2BDEC8(PanelBase<?> var1, C_007646 var2, Setting var3, boolean var4) {
      long var5 = j ^ 102100870906951L;
      super(var1, var2, var3);
      long var10003 = -8733679999712365938L;
      this.Ĵ = null;
      if (var4) {
         var10003 = -8734139092670607711L;
         StringSetting var8 = new StringSetting(Version.$(l), "");
         long var10006 = -8735844081856921427L;
         C_7CE98F var13 = new C_7CE98F(super.panel, this, var8);
         long var10004 = -8733679999712365938L;
         this.Ĵ = var13;
         long var10002 = -8733679999712365938L;
         var10002 = -8735538471412534631L;
         this.addSubItem(this.Ĵ);
      }

      long var14 = -8735844081856921427L;
      C_75DDD5 var10001 = new C_75DDD5(this, super.panel, this);
      long var11 = -8735538471412534631L;
      this.addSubItem(var10001);
   }

   public C_2BDEC8(PanelBase<?> var1, C_007646 var2, EnumSetting<?> var3) {
      int var10004 = 3 & 4;
      boolean var10006 = true;
      this(var1, var2, var3, (boolean)var10004);
   }

   public C_2BDEC8(PanelBase<?> var1, C_007646 var2, OptionSetting var3) {
      int var10006 = 5 >> 2;
      this(var1, var2, var3, (boolean)(5 >> 2));
   }

   @Override
   public void render(RenderContext var1, double var2, double var4) {
      long var6 = j ^ 73116974017494L;
      long var10004 = -6244939516941279262L;
      PanelBase var10003 = this.getPanel();
      var10004 = -6243440734209926823L;
      var10003.getRenderer();
      long var11 = -6244939516941279262L;
      PanelBase var10002 = this.getPanel();
      long var12 = -6243646959372418992L;
      var10002.getFontRenderer();
      var10004 = -6244829192340849573L;
      int var10 = this.ԏ(var2, var4);
      long var13 = -6245150190422411935L;
      super.Ƈ = var10;
      super.render(var1, var2, var4);
   }

   @Override
   public boolean mouseClicked(double param1, double param3, int param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_2BDEC8.j J
      // 003: ldc2_w 135357669645284
      // 006: lxor
      // 007: lstore 6
      // 009: ldc2_w -2781824499701309624
      // 00c: lload 6
      // 00e: pop2
      // 00f: pop2
      // 010: invokestatic org/rusherhack/client/impl/C_1842E9.Д ()Z
      // 013: istore 8
      // 015: aload 0
      // 016: iload 5
      // 018: istore 0
      // 019: astore 5
      // 01b: aload 5
      // 01d: dload 1
      // 01e: dload 3
      // 01f: ldc2_w -2780573605752217745
      // 022: lload 6
      // 024: pop2
      // 025: pop2
      // 026: invokevirtual org/rusherhack/client/impl/C_007646.ͷ (DD)Z
      // 029: iload 8
      // 02b: ifeq 1cc
      // 02e: ifeq 1c4
      // 031: goto 042
      // 034: ldc2_w -2780889666894131826
      // 037: lload 6
      // 039: pop2
      // 03a: pop2
      // 03b: checkcast net/minecraft/class_151
      // 03e: invokestatic org/rusherhack/client/impl/C_2BDEC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 041: athrow
      // 042: iload 0
      // 043: iload 8
      // 045: ifeq 144
      // 048: goto 059
      // 04b: ldc2_w -2780889666894131826
      // 04e: lload 6
      // 050: pop2
      // 051: pop2
      // 052: checkcast net/minecraft/class_151
      // 055: invokestatic org/rusherhack/client/impl/C_2BDEC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 058: athrow
      // 059: lookupswitch 234 2 0 41 1 148
      // 074: ldc2_w -2780889666894131826
      // 077: lload 6
      // 079: pop2
      // 07a: pop2
      // 07b: checkcast net/minecraft/class_151
      // 07e: invokestatic org/rusherhack/client/impl/C_2BDEC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 081: athrow
      // 082: aload 5
      // 084: bipush 0
      // 085: ifne 084
      // 088: ldc2_w -2781173221675097121
      // 08b: lload 6
      // 08d: pop2
      // 08e: pop2
      // 08f: getfield org/rusherhack/client/impl/C_A80DA6.ƀ Lorg/rusherhack/core/setting/Setting;
      // 092: instanceof org/rusherhack/core/setting/EnumSetting
      // 095: iload 8
      // 097: ifeq 0fc
      // 09a: goto 0ab
      // 09d: ldc2_w -2780889666894131826
      // 0a0: lload 6
      // 0a2: pop2
      // 0a3: pop2
      // 0a4: checkcast net/minecraft/class_151
      // 0a7: invokestatic org/rusherhack/client/impl/C_2BDEC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0aa: athrow
      // 0ab: ifeq 0ed
      // 0ae: goto 0bf
      // 0b1: ldc2_w -2780889666894131826
      // 0b4: lload 6
      // 0b6: pop2
      // 0b7: pop2
      // 0b8: checkcast net/minecraft/class_151
      // 0bb: invokestatic org/rusherhack/client/impl/C_2BDEC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0be: athrow
      // 0bf: aload 5
      // 0c1: ldc2_w -2781173221675097121
      // 0c4: lload 6
      // 0c6: pop2
      // 0c7: pop2
      // 0c8: getfield org/rusherhack/client/impl/C_A80DA6.ƀ Lorg/rusherhack/core/setting/Setting;
      // 0cb: checkcast org/rusherhack/core/setting/EnumSetting
      // 0ce: ldc2_w -2781926382587407657
      // 0d1: lload 6
      // 0d3: pop2
      // 0d4: pop2
      // 0d5: invokevirtual org/rusherhack/core/setting/EnumSetting.increment ()V
      // 0d8: bipush 3
      // 0d9: bipush 1
      // 0da: ishr
      // 0db: dup
      // 0dc: dup
      // 0dd: pop2
      // 0de: ireturn
      // 0df: ldc2_w -2780889666894131826
      // 0e2: lload 6
      // 0e4: pop2
      // 0e5: pop2
      // 0e6: checkcast net/minecraft/class_151
      // 0e9: invokestatic org/rusherhack/client/impl/C_2BDEC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ec: athrow
      // 0ed: aload 5
      // 0ef: ldc2_w -2781173221675097121
      // 0f2: lload 6
      // 0f4: pop2
      // 0f5: pop2
      // 0f6: getfield org/rusherhack/client/impl/C_A80DA6.ƀ Lorg/rusherhack/core/setting/Setting;
      // 0f9: instanceof org/rusherhack/core/setting/EnumSetting
      // 0fc: iload 8
      // 0fe: ifeq 144
      // 101: ifeq 143
      // 104: goto 115
      // 107: ldc2_w -2780889666894131826
      // 10a: lload 6
      // 10c: pop2
      // 10d: pop2
      // 10e: checkcast net/minecraft/class_151
      // 111: invokestatic org/rusherhack/client/impl/C_2BDEC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 114: athrow
      // 115: aload 5
      // 117: ldc2_w -2781173221675097121
      // 11a: lload 6
      // 11c: pop2
      // 11d: pop2
      // 11e: getfield org/rusherhack/client/impl/C_A80DA6.ƀ Lorg/rusherhack/core/setting/Setting;
      // 121: checkcast org/rusherhack/core/setting/EnumSetting
      // 124: ldc2_w -2781392241738644609
      // 127: lload 6
      // 129: pop2
      // 12a: pop2
      // 12b: invokevirtual org/rusherhack/core/setting/EnumSetting.decrement ()V
      // 12e: bipush 3
      // 12f: bipush 1
      // 130: ishr
      // 131: dup
      // 132: dup
      // 133: pop2
      // 134: ireturn
      // 135: ldc2_w -2780889666894131826
      // 138: lload 6
      // 13a: pop2
      // 13b: pop2
      // 13c: checkcast net/minecraft/class_151
      // 13f: invokestatic org/rusherhack/client/impl/C_2BDEC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 142: athrow
      // 143: iload 0
      // 144: iload 8
      // 146: ifeq 1cc
      // 149: bipush 2
      // 14a: bipush 1
      // 14b: dup
      // 14c: pop2
      // 14d: if_icmpgt 1c4
      // 150: goto 161
      // 153: ldc2_w -2780889666894131826
      // 156: lload 6
      // 158: pop2
      // 159: pop2
      // 15a: checkcast net/minecraft/class_151
      // 15d: invokestatic org/rusherhack/client/impl/C_2BDEC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 160: athrow
      // 161: aload 5
      // 163: dup
      // 164: ldc2_w -2780468249914995449
      // 167: lload 6
      // 169: pop2
      // 16a: pop2
      // 16b: invokevirtual org/rusherhack/client/impl/C_007646.ż ()Z
      // 16e: iload 8
      // 170: ifeq 1b0
      // 173: goto 184
      // 176: ldc2_w -2780889666894131826
      // 179: lload 6
      // 17b: pop2
      // 17c: pop2
      // 17d: checkcast net/minecraft/class_151
      // 180: invokestatic org/rusherhack/client/impl/C_2BDEC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 183: athrow
      // 184: ifne 1af
      // 187: goto 198
      // 18a: ldc2_w -2780889666894131826
      // 18d: lload 6
      // 18f: pop2
      // 190: pop2
      // 191: checkcast net/minecraft/class_151
      // 194: invokestatic org/rusherhack/client/impl/C_2BDEC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 197: athrow
      // 198: bipush 3
      // 199: bipush 5
      // 19a: iand
      // 19b: dup
      // 19c: dup
      // 19d: pop2
      // 19e: goto 1b3
      // 1a1: ldc2_w -2780889666894131826
      // 1a4: lload 6
      // 1a6: pop2
      // 1a7: pop2
      // 1a8: checkcast net/minecraft/class_151
      // 1ab: invokestatic org/rusherhack/client/impl/C_2BDEC8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1ae: athrow
      // 1af: bipush 0
      // 1b0: bipush 1
      // 1b1: dup
      // 1b2: pop2
      // 1b3: ldc2_w -2781448098672343180
      // 1b6: lload 6
      // 1b8: pop2
      // 1b9: pop2
      // 1ba: invokevirtual org/rusherhack/client/impl/C_007646.Ŧ (Z)V
      // 1bd: bipush 2
      // 1be: bipush 3
      // 1bf: ixor
      // 1c0: dup
      // 1c1: dup
      // 1c2: pop2
      // 1c3: ireturn
      // 1c4: aload 5
      // 1c6: dload 1
      // 1c7: dload 3
      // 1c8: iload 0
      // 1c9: invokespecial org/rusherhack/client/impl/C_A80DA6.mouseClicked (DDI)Z
      // 1cc: ireturn
   }

   @Override
   public void Ǳ(IFontRenderer var1) {
   }

   static {
      j();
      long var0 = j ^ 118092170130861L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("N\u0002²\u0083\u00ad\u0094\u0087Ã".getBytes("ISO-8859-1"));
      String var5 = b(var4).intern();
      byte var10001 = -1;
      l = var5;
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static String b(byte[] var0) {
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

   private static int G(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (q[var4] != null) {
         return var4;
      } else {
         Object var5 = m[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 5;
               case 1 -> 41;
               case 2 -> 37;
               case 3 -> 28;
               case 4 -> 50;
               case 5 -> 8;
               case 6 -> 40;
               case 7 -> 32;
               case 8 -> 33;
               case 9 -> 20;
               case 10 -> 15;
               case 11 -> 23;
               case 12 -> 18;
               case 13 -> 29;
               case 14 -> 48;
               case 15 -> 52;
               case 16 -> 61;
               case 17 -> 6;
               case 18 -> 58;
               case 19 -> 60;
               case 20 -> 53;
               case 21 -> 4;
               case 22 -> 36;
               case 23 -> 0;
               case 24 -> 44;
               case 25 -> 12;
               case 26 -> 16;
               case 27 -> 49;
               case 28 -> 17;
               case 29 -> 47;
               case 30 -> 13;
               case 31 -> 25;
               case 32 -> 21;
               case 33 -> 30;
               case 34 -> 9;
               case 35 -> 22;
               case 36 -> 39;
               case 37 -> 45;
               case 38 -> 26;
               case 39 -> 55;
               case 40 -> 24;
               case 41 -> 43;
               case 42 -> 10;
               case 43 -> 38;
               case 44 -> 57;
               case 45 -> 54;
               case 46 -> 11;
               case 47 -> 34;
               case 48 -> 63;
               case 49 -> 2;
               case 50 -> 27;
               case 51 -> 7;
               case 52 -> 31;
               case 53 -> 42;
               case 54 -> 56;
               case 55 -> 35;
               case 56 -> 62;
               case 57 -> 3;
               case 58 -> 51;
               case 59 -> 1;
               case 60 -> 14;
               case 61 -> 59;
               case 62 -> 19;
               default -> 46;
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

            q[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void j() {
      m[0] = "\f1Z\u001d\u001b8\u0010+XA\u0001,\u0000(\u0013P\u0005$\u0006-I\u001d\u0000 \u0013/\u0013Բ";
      m[1] = "e+\u0005&FNy1\u0007z\\Zi2Lk[Iow\u0011m@Oc7\u0005&g^~-\u000bfS";
      m[2] = "r\u0018\u000evJ{y\u0017\u001f97cj\u0010\u0016p";
      m[3] = "\u0005>w\u000e/9\u0019$uR5-\t'>C1%\u000f\"d\u000e4!\u001a >z";
      m[4] = double.class;
      q[4] = "java/lang/Double";
      m[5] = int.class;
      q[5] = "java/lang/Integer";
      m[6] = " \u001bM}=S<\u0001O!'G,\u0002\u00040#O*\u0007^}.V&G_:aV.\u0007O?av.\u0007O?\u0006R*\u0004h2<C";
      m[7] = "[A,Y\t\u0006G[.\u0005\u0013\u0012WXe\u0014\u0017\u001aQ]?Y\u001a\u0003]\u001d>\u001eU\u0003U].\u001bU#U].\u001b9\u0012GV";
      m[8] = "QH%V\"*MR'\n8>]Ql\u001b<6[T6V92NVlɚ";
      m[9] = "ny\u001a\u0010\u0013Yrc\u0018L\tMb`S]\rEde\t\u0010\u0000\\h%\u000f[\u000fHdySX\u000eBu%4x\u000eBuY\u0018P\u0005Isn\u000f";
      m[10] = "P\u0012ZqH0L\bX-R$\\\u000b\u0013<V,Z\u000eIq[5VNO:T!Z\u0012\u0013\u0016h Q\u0004X-_7\r$";
      m[11] = "\u0007+W\u0000|)\u001b1U\\f=\u000b2\u001eMb5\r7D\u0000g1\u00185\u001eȍ";
      m[12] = boolean.class;
      q[12] = "java/lang/Boolean";
      m[13] = "\\\\_d_z@F]8EnPE\u0016)B}V\u0000K/Y{Z@_dhaFCk/Y{Z@_";
      m[14] = void.class;
      q[14] = "java/lang/Void";
      m[15] = "s\u0010\u00029]zo\n\u0000eGn\u007f\tKtCfy\f\u00119Fbl\u000eKŊ";
      m[16] = "\u0003e\u0003I\nT\u001f\u007f\u0001\u0015\u0010@\u000f|J\u0004\u0014H\ty\u0010I\u0011L\u001c{JҒ";
      m[17] = "x\"\u0005-lFx\"\u0012q`Ibi\u0012o`\\e\u0018@60";
      m[18] = "=*K)\u0016<!0Iu\f(13\u0002d\b 76X)\u00059;vYnJ936IkJ\u0000\u00029Bb\b\u0000&=A";
      m[19] = "\u001fxY\t8\u0017\u0003b[U\"\u0003\u0013a\u0010D%\u0010\u0015$KS#\u000e\u0003$hB8\u0011\u0019eP";
      m[20] = "=g\u000bS\u001bD!}\t\u000f\u0001P1~B\u001e\u0005X7{\u0018S\u0000\\\"yBҙ";
      m[21] = "cG\u000f(~\u0007hH\u001eg\u001f\tcC\u001a=";
      m[22] = "\u0011z7arrNk\"c\tЊ.1!8xgU|`hb\u0016";
      m[23] = "P/q\u0018\u000ef^`xZ|z\u0007zaM\u0019v\u0007m\u001b\u0011\u0001z\u0001`eO\u001a{\u001a\u0011";
      m[24] = "`r~ 3lr?&Rǐ\u0011pp'58\u007f5fl";
      m[25] = "dx[kLh:t\u0003dt/1tU\u007ftj7\"W#M8$tI";
      m[26] = "6Vu%t\rt\u0003(7\u000bծ\f\\u,m\u0016s\u0001%/si7Y:;t\u0016j\t9%\u000bR~\u0007&ed\u0011i\b']";
      m[27] = "C[(1\u000f4\u001dWp>7d\u0012M\u0013(Qf\u001b1v.\u0007dG\b$=Qz\u007f";
      m[28] = "1a~GH\u001dcz,\t(ğX5=WY\u0000#x|\u0007Cqix$WY\u000f7c%L(";
      m[29] = ")>\u0001}Rbw2Yrj4y89p\u0000\u001ci9\u0007\r\u0001 o>\u001aj\u0012\"i8b<\u0017<u%\u001cb\f=nT";
      m[30] = "1/Ni!ct|Y0\u001eƗ\u000f*E2s `iR=r";
      m[31] = "/16x\u000f*!~?:};sd&-\u0018:xs\\q\u00006~~\"/\u001b7e\u000f";
      m[32] = "\rBja\u0015\u001b_Y8/üd\u001do`\u0013\b\u001b@?c\rw_\u0018 w\n\b\u0002H#iuG\u001cF `\u000e\n]\u0016:\u0011";
      m[33] = "E\u001cf\u0000N}M\u000e1\u0001\u007fn)_aC\u0015+M\u000f:\u0000BB\u0013\\*[\u0016&C\u0007i\f\u007f";
      m[34] = "Y\u007f^4w9\u000bd\fz\u0017ġ0+\u001d$f$Kf\\t|U";
      m[35] = "\u0000,\u001c\u0006xME:WawN\u0003\u0010D\u001a`G\u0016-{\b|^\u0012\\\u001fXjI\u00168O\u0003)\u001e\u007f";
      m[36] = "!5p?2/z5p \f+K'a`e\"t<q5cB #61l};3c7\f";
      m[37] = "\u0012,g\u0016vF@?1\bN\u0010B?\u0019\u001e(\u0003u.1\u0015#\u0005B9WG*\u001eI|>\u0010<O\u001fC";
      m[38] = ".^A9\nU|M\u0017'2\u0003~M+;T\u0000~K\u001c,2Sq\r\u0016*K\u0010qC\u000fV";
      m[39] = "Rh\u001a2\u0006q\th\u001a-8Ġ8|\u000e3R \u0000{\u0007:\u0000";
   }

   private static Class H(long var0, long var2) {
      Class var5 = null;
      int var4 = G(var0, var2);
      Object var6 = m[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(q[var4]);
            m[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field q(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field r(Class var0, String var1, Class var2) {
      Field var3 = q(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = r(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field I(long var0, long var2) {
      int var4 = G(var0, var2);
      Object var5 = m[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = q[var4];
         int var7 = var6.indexOf(8);
         Class var8 = H(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = H(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = q(var12, var10, var11);
            if (var13 != null) {
               m[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = r(var14[var15], var10, var11);
                  if (var13 != null) {
                     m[var4] = var13;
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
               var12 = H(1508849646463083L, 0L);
            }
         }
      }
   }

   private static Method q(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method r(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = q(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = r(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method J(long var0, long var2) {
      int var4 = G(var0, var2);
      Object var5 = m[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = q[var4];
         int var7 = var6.indexOf(8);
         Class var8 = H(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = H(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = q(var23, var10, var15, var13, var14);
            if (var26 != null) {
               m[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = H(1508849646463083L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = r(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     m[var4] = var19;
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
               var23 = H(1508849646463083L, 0L);
            }
         }
      }
   }

   private static MethodHandle i(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 244 && var8 != 243 && var8 != 211 && var8 != 195) {
            var11 = J(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'Z') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 220) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = I(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 244) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 243) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 211) {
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

   private static Object i(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = i(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("i".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_2BDEC8" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
