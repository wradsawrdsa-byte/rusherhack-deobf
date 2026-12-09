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
import org.rusherhack.client.impl.render.C_B3684F;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Module_E23B24 extends ToggleableModule {
   private final NumberSetting<Integer> ę;
   private static final long a = C_D10D50.a(8024039319972093684L, 4788491089840012562L, MethodHandles.lookup().lookupClass()).a(240660264554784L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final long f;
   private static final Object[] g = new Object[32];
   private static final String[] i = new String[32];

   public Module_E23B24() {
      long var1 = a ^ 75440103068140L;
      int var10001 = 2 ^ 3;
      short var10004 = 23395;
      long var10005 = 2131703220898371532L ^ var1;
      short var6 = 28982;
      long var10006 = 8823568306668354968L ^ var1;
      String var7 = C_B3684F.ȭ("Removes the vanilla jump delay when holding jump button");
      var10006 = -7688124926654608661L;
      super("NoJumpDelay", var7, ModuleCategory.MOVEMENT);
      short var8 = 21937;
      var10006 = 4735216230261627164L ^ var1;
      var10006 = -7688517160476097873L;
      int var14 = 3 >> 2;
      int var10008 = 1;
      long var10007 = -7688059238986042497L;
      Integer var15 = var14;
      int var16 = 3 ^ 3;
      boolean var10009 = true;
      long var18 = -7688059238986042497L;
      Integer var17 = var16;
      var10008 = (int)f;
      boolean var10010 = true;
      long var20 = -7688059238986042497L;
      this.ę = new NumberSetting<>("NoJumpDelay", var15, var17, var10008);
      int var10003 = 1;
      Setting[] var3 = new Setting[var10001];
      var10003 = (boolean)1;
      var10003 = 2 & 5;
      boolean var9 = true;
      var10005 = -7688405882316832901L;
      var3[var10003] = this.ę;
      d<"ï">(this, var3, -7688732236008686222L, var1);
   }

   @Subscribe
   private void ҷ(EventUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_E23B24.a J
      // 03: ldc2_w 24358393444200
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 8343410015278564863
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: ldc2_w 8343172543470483671
      // 1a: lload 2
      // 1b: pop2
      // 1c: pop2
      // 1d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 20: ldc2_w 8343642439834981430
      // 23: lload 2
      // 24: pop2
      // 25: pop2
      // 26: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 29: checkcast org/rusherhack/client/api/accessors/entity/IMixinLivingEntity
      // 2c: dup
      // 2d: astore 0
      // 2e: aload 4
      // 30: ifnull 81
      // 33: ldc2_w 8343938648086034636
      // 36: lload 2
      // 37: pop2
      // 38: pop2
      // 39: invokeinterface org/rusherhack/client/api/accessors/entity/IMixinLivingEntity.getNoJumpDelay ()I 1
      // 3e: aload 1
      // 3f: ldc2_w 8343227470485641727
      // 42: lload 2
      // 43: pop2
      // 44: pop2
      // 45: getfield org/rusherhack/client/impl/Module_E23B24.ę Lorg/rusherhack/core/setting/NumberSetting;
      // 48: ldc2_w 8343279324446505996
      // 4b: lload 2
      // 4c: pop2
      // 4d: pop2
      // 4e: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 51: checkcast java/lang/Integer
      // 54: ldc2_w 8343444334743145833
      // 57: lload 2
      // 58: pop2
      // 59: pop2
      // 5a: invokevirtual java/lang/Integer.intValue ()I
      // 5d: if_icmple ab
      // 60: goto 70
      // 63: ldc2_w 8343603967073458105
      // 66: lload 2
      // 67: pop2
      // 68: pop2
      // 69: checkcast net/minecraft/class_151
      // 6c: invokestatic org/rusherhack/client/impl/Module_E23B24.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6f: athrow
      // 70: aload 0
      // 71: goto 81
      // 74: ldc2_w 8343603967073458105
      // 77: lload 2
      // 78: pop2
      // 79: pop2
      // 7a: checkcast net/minecraft/class_151
      // 7d: invokestatic org/rusherhack/client/impl/Module_E23B24.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 80: athrow
      // 81: aload 1
      // 82: ldc2_w 8343227470485641727
      // 85: lload 2
      // 86: pop2
      // 87: pop2
      // 88: getfield org/rusherhack/client/impl/Module_E23B24.ę Lorg/rusherhack/core/setting/NumberSetting;
      // 8b: ldc2_w 8343279324446505996
      // 8e: lload 2
      // 8f: pop2
      // 90: pop2
      // 91: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 94: checkcast java/lang/Integer
      // 97: ldc2_w 8343444334743145833
      // 9a: lload 2
      // 9b: pop2
      // 9c: pop2
      // 9d: invokevirtual java/lang/Integer.intValue ()I
      // a0: ldc2_w 8342929559975123147
      // a3: lload 2
      // a4: pop2
      // a5: pop2
      // a6: invokeinterface org/rusherhack/client/api/accessors/entity/IMixinLivingEntity.setNoJumpDelay (I)V 2
      // ab: return
   }

   static {
      b();
      long var5 = a ^ 42398998850306L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var5 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)((int)(var5 << var8 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var14 = new String[3];
      int var12 = 0;
      String var11 = "\u0089\u0096\u0015#ÛwÀ/½¤F\u009fu¾¬Jz\u0010Ód\u0012\u0005ë¬P\u009f\u009e|ô\u008b«Xy`\u001b\u0091\u001fÌ\bb&¬~ll\nç\u0095K\u0013Êüz\u009dd\u009býÈUí%BÔ#å\u0091\u00adÅÛ\u000bzEÓ¸4×+ÛMì\fàwlFÛ\"º2÷ù¢üè\u009cNÒqìa3Õ4«È\u0010d\u009f®ÑÙ\u009a7\u0085\u008aFSÊýéÛo";
      int var13 = "\u0089\u0096\u0015#ÛwÀ/½¤F\u009fu¾¬Jz\u0010Ód\u0012\u0005ë¬P\u009f\u009e|ô\u008b«Xy`\u001b\u0091\u001fÌ\bb&¬~ll\nç\u0095K\u0013Êüz\u009dd\u009býÈUí%BÔ#å\u0091\u00adÅÛ\u000bzEÓ¸4×+ÛMì\fàwlFÛ\"º2÷ù¢üè\u009cNÒqìa3Õ4«È\u0010d\u009f®ÑÙ\u009a7\u0085\u008aFSÊýéÛo"
         .length();
      char var10 = 24;
      int var9 = -1;

      while (true) {
         byte[] var15 = var7.doFinal(var11.substring(++var9, var9 + var10).getBytes("ISO-8859-1"));
         String var20 = a(var15).intern();
         byte var10001 = -1;
         var14[var12++] = var20;
         if ((var9 += var10) >= var13) {
            b = var14;
            c = new String[3];
            Cipher var0;
            var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)((int)(var5 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

            for (int var1 = 1; var1 < 8; var1++) {
               var10003[var1] = (byte)((int)(var5 << var1 * 8 >>> 56));
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long var2 = -2053133294158865046L;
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
            long var23 = ((long)var4[0] & 255L) << 56
               | ((long)var4[1] & 255L) << 48
               | ((long)var4[2] & 255L) << 40
               | ((long)var4[3] & 255L) << 32
               | ((long)var4[4] & 255L) << 24
               | ((long)var4[5] & 255L) << 16
               | ((long)var4[6] & 255L) << 8
               | (long)var4[7] & 255L;
            var10001 = -1;
            f = var23;
            return;
         }

         var10 = var11.charAt(var9);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 23012;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_E23B24", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_E23B24" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 11;
               case 1 -> 52;
               case 2 -> 38;
               case 3 -> 58;
               case 4 -> 57;
               case 5 -> 51;
               case 6 -> 19;
               case 7 -> 53;
               case 8 -> 36;
               case 9 -> 55;
               case 10 -> 7;
               case 11 -> 50;
               case 12 -> 33;
               case 13 -> 6;
               case 14 -> 46;
               case 15 -> 4;
               case 16 -> 5;
               case 17 -> 32;
               case 18 -> 27;
               case 19 -> 20;
               case 20 -> 62;
               case 21 -> 17;
               case 22 -> 21;
               case 23 -> 12;
               case 24 -> 24;
               case 25 -> 41;
               case 26 -> 15;
               case 27 -> 8;
               case 28 -> 40;
               case 29 -> 54;
               case 30 -> 48;
               case 31 -> 16;
               case 32 -> 26;
               case 33 -> 29;
               case 34 -> 9;
               case 35 -> 25;
               case 36 -> 28;
               case 37 -> 44;
               case 38 -> 31;
               case 39 -> 61;
               case 40 -> 39;
               case 41 -> 14;
               case 42 -> 22;
               case 43 -> 3;
               case 44 -> 0;
               case 45 -> 10;
               case 46 -> 43;
               case 47 -> 34;
               case 48 -> 56;
               case 49 -> 42;
               case 50 -> 18;
               case 51 -> 45;
               case 52 -> 13;
               case 53 -> 35;
               case 54 -> 49;
               case 55 -> 37;
               case 56 -> 23;
               case 57 -> 1;
               case 58 -> 30;
               case 59 -> 60;
               case 60 -> 2;
               case 61 -> 63;
               case 62 -> 59;
               default -> 47;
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
      g[0] = "\\7%s1.@-'/+:P.l>/2V+6s\"+Zk#> >@6-/0uV+647\"\u001d\f\u000f4;2]\t++*5T\u0000,)*/J";
      g[1] = int.class;
      i[1] = "java/lang/Integer";
      g[2] = "\u007f\u0019\u0006\"=/c\u0003\u0004~';s\u0000Oo#3u\u0005\u0015\"&7`\u0007O˭";
      g[3] = "\u0012{MR\u0000|\u0012{Z\u000e\fs\b0Z\u0010\ff\u000fA\bI\\";
      g[4] = "\u001fab'RI\u001fau{^F\u0005*ue^S\u0002[%8\u000f";
      g[5] = "\r\u0012DZ\b$\r\u0012S\u0006\u0004+\u0017YS\u0018\u0004>\u0010(\u0007@S";
      g[6] = "NZqtl\u0003R@s(v\u0017BC89q\u0004D\u0006e?j\u0002HFqtM\u0013U\\\u007f4y";
      g[7] = "fo\u0011qI{m`\u0000>(ufk\u0004d";
      g[8] = "R-\u007fvt\u0018N7}*n\f^46;i\u001fXqk=r\u0019T1\u007fvH\u0018P=}*U\bI+q6a";
      g[9] = "]iRs5IVfC<RKCmCwi";
      g[10] = "\tG\u0014P\u0007P\u0015]\u0016\f\u001dD\u0005^]\u001d\u0019L\u0003[\u0007P\u001cH\u0016Y]Ď";
      g[11] = "v\u0005j+u\u001e_<v1wBE(f2<SB;`waUY=l7u\u001e~,q-{^Jr";
      g[12] = void.class;
      i[12] = "java/lang/Void";
      g[13] = "HF\u007f\u000fCrT\\}SYfD_6B]nBZl\u000fPwN\u001a_M^eFXk";
      g[14] = "\\{(\u0018i2@a*Ds&PbaUw.Vg;\u0018z7Z')Sz3F{*\u0018v(W|#S5\n\\m:Z~\u0004R}*Qt5J";
      g[15] = "a;=\u0019\tj}!?E\u0013~m\"tT\u0017vk'.\u0019\u001aogg<R\u001ak{;?\u0019\u0016pj<6RURa-/[\u001e";
      g[16] = "\u000e\n&'Ch'3:=A4='*>\n%:4,{W#!2 ;Ch\u0006#=!M(2}";
      g[17] = "\u0006=U\u0013 \u000b\u001a'WO:\u001f\n$\u001c^=\f\faQR?\u0013\b!V\u0013\"\f\u0006,WN!\u0017\u0007(\u001c~=\u0013\u0004.\\Y\u0002\f\u0006,WN!\u0017\u0007(aT<\u0015";
      g[18] = "0I)o*\u000f;F8 W\u0017(A1i";
      g[19] = ")<!Nns$h>r0!dC<0\")`I6\u00166=\u0018z!L>tjk8\f_";
      g[20] = ">3\t\u001f!,>2\u0010[\u001c#\u0007j\u000e\u001cfqilQ\u0003zJ=1\u0016\u001f'$;n\t\u0003\u001c";
      g[21] = "=\u0006sF`\u000fe\u0003(Z\u001f5\u0013eYsR6\b;}\u000bx\u0000+D%\u000e#\u001c";
      g[22] = ",`8\t^hku>O\"d{{<\u001fet\u0012`;LC\"`q\"\f\"$mf:\u000ePcx`|r";
      g[23] = "\u0015lx%x\rT\u007fx2\u001cXN~n#K\u000f\u0010)6O'V]mr?g\rA-";
      g[24] = "\"W\u0015\u0006\tt\"EHQsxs@-\u0006\u0017js<N\u000e\u000bn']C\u0003\u001az\u001e";
      g[25] = "\\N\u0006d\u0019f\\O\u001f $đe\u0010\u001c`V<TI\u0011bO";
      g[26] = "E\n_\u0005\u0007f\u0002\u001fYC{u\u001d\tx\u0017\u001fi\u0016uY\u0004EuC\u0007H\u001d\u0005\u0014";
      g[27] = "\u0004~F\u000e<9\\8\u0016\bAÎ;)\u0018\r%cD(O\u0014+\u0005";
      g[28] = "M!O\u001dYTF4LI5TI+M_IC^\u001fAXIOB+W$_\u001fE J[^H\\.,\u0014THOx\u0012NREBD";
      g[29] = "f3\u001d\u001c\u0007[kg\u0002 M\t+L\u0000bK\u0001/F\nD_\u0015Wu\u001d\u001eW\\%d\u0004^6T6l\f\u001c\b\u000e0a\u0001 ";
      g[30] = "\u0007E\u001c\u0016\f\u0010P[\u0004Iu\u0012])G\t\u0007\u001dR\u0012\u0006\u001a\u0007\n";
      g[31] = "eA`\u0002iFm\fv\r\u0002\u001b\u000e\u0016~Ax\\2\u0006=\u0016{7e\u000f=\ni\u000buLj\t\u0002";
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
               var12 = D(560595553209158L, 0L);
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
               var23 = D(560595553209158L, 0L);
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
               var23 = D(560595553209158L, 0L);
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
         if (var8 != 221 && var8 != 'O' && var8 != 'W' && var8 != 217) {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 239) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 206) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 221) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'O') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'W') {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_E23B24" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
