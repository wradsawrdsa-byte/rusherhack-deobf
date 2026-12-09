package org.rusherhack.client.api.utils.objects;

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
import org.rusherhack.client.api.feature.command.arg.PlayerReference;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.notification.type.Notification;
import org.rusherhack.local.LocalAccess;

public enum Dimension {
   NETHER,
   OVERWORLD,
   END;

   private final String ӳ;
   private static final long a = C_D10D50.a(711404239035698434L, 7553541520239349835L, MethodHandles.lookup().lookupClass()).a(92392125917248L);
   private static final Object[] b = new Object[37];
   private static final String[] c = new String[37];

   private Dimension(String var3) {
      this.ӳ = var3;
   }

   public boolean isEnd() {
      long var1 = a ^ 56786024247977L;

      try {
         long var4 = -2276692572516790515L;
         if (this == END) {
            int var5 = 4 ^ 5;
            return (boolean)(4 ^ 5);
         }
      } catch (class_151 var3) {
         long var10001 = -2276571920586712891L;
         throw a(var3);
      }

      boolean var10002 = true;
      return false;
   }

   public boolean isOverworld() {
      long var1 = a ^ 101275391686640L;

      try {
         long var4 = -6543152218060036977L;
         if (this == OVERWORLD) {
            int var5 = 5 >> 2;
            return (boolean)(5 >> 2);
         }
      } catch (class_151 var3) {
         long var10001 = -6539628668371624548L;
         throw a(var3);
      }

      boolean var10002 = true;
      return false;
   }

   public boolean isLoaded() {
      long var1 = a ^ 101675285634353L;
      long var10001 = 1152190822688881363L;
      Dimension var3 = getLoaded();
      long var10002 = 1152027399659888066L;
      return this.equals(var3);
   }

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      long var9 = a ^ 94257716454868L;
      a();
      Cipher var1;
      Cipher var10000 = var1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var9 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var2 = 1; var2 < 8; var2++) {
         var10003[var2] = (byte)((int)(var9 << var2 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var0 = new String[6];
      int var6 = 0;
      String var5 = "|Ý\u0013ç^\u0015Ð\u0011\b\u001d&\u008fò\u0007Oë:\u0010\u008fN#ùÿá+>å\u0010³¯½\u009f¨\u0099\u0010í3U{lõ\u0082ê\u001f\b\u0089ß\u008a1A\u001d";
      int var7 = "|Ý\u0013ç^\u0015Ð\u0011\b\u001d&\u008fò\u0007Oë:\u0010\u008fN#ùÿá+>å\u0010³¯½\u009f¨\u0099\u0010í3U{lõ\u0082ê\u001f\b\u0089ß\u008a1A\u001d"
         .length();
      char var4 = '\b';
      int var12 = -1;

      label28:
      while (true) {
         String var13 = var5.substring(++var12, var12 + var4);
         byte var10001 = -1;

         while (true) {
            byte[] var8 = var1.doFinal(var13.getBytes("ISO-8859-1"));
            String var20 = a(var8).intern();
            switch (var10001) {
               case 0:
                  var0[var6++] = var20;
                  if ((var12 += var4) >= var7) {
                     String var23 = var0[2];
                     long var29 = -5252999164778118844L;
                     String var24 = Notification.$(var23);
                     int var30 = 3 ^ 3;
                     int var10005 = 1;
                     String var10004 = var0[4];
                     long var36 = -5253627641640391737L;
                     OVERWORLD = new Dimension(PlayerReference.$(var10004));
                     String var25 = var0[5];
                     long var31 = -5252999164778118844L;
                     String var26 = Notification.$(var25);
                     int var32 = 3 & 5;
                     var10005 = 3 & 5;
                     var10004 = var0[3];
                     long var38 = -5253627641640391737L;
                     NETHER = new Dimension(PlayerReference.$(var10004));
                     String var27 = var0[0];
                     long var33 = -5252999164778118844L;
                     String var28 = Notification.$(var27);
                     boolean var39 = true;
                     var10004 = var0[1];
                     long var40 = -5253627641640391737L;
                     END = new Dimension(PlayerReference.$(var10004));
                     long var15 = -5252417348556926205L;
                     return;
                  }

                  var4 = var5.charAt(var12);
                  break;
               default:
                  var0[var6++] = var20;
                  if ((var12 += var4) < var7) {
                     var4 = var5.charAt(var12);
                     continue label28;
                  }

                  var5 = "°ÎÔE\u0098ù\u008f\u0004áõÍ\u0081½½aÏ\b\u009cÖ\u0003u\u009bØIÿ";
                  var7 = "°ÎÔE\u0098ù\u008f\u0004áõÍ\u0081½½aÏ\b\u009cÖ\u0003u\u009bØIÿ".length();
                  var4 = 16;
                  var12 = -1;
            }

            var13 = var5.substring(++var12, var12 + var4);
            var10001 = 0;
         }
      }
   }

   public String getDisplayName() {
      long var1 = a ^ 7337710948551L;
      long var10001 = -4465120959824455767L;
      return this.ӳ;
   }

   public static Dimension getLoaded() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/utils/objects/Dimension.a J
      // 03: ldc2_w 77179006923966
      // 06: lxor
      // 07: lstore 0
      // 08: ldc2_w -1841192032518214028
      // 0b: lload 0
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/api/utils/objects/PlayerInput.Օ ()Ljava/lang/String;
      // 11: astore 2
      // 12: ldc2_w -1838383955296765347
      // 15: lload 0
      // 16: pop2
      // 17: pop2
      // 18: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1b: ldc2_w -1841085452927637740
      // 1e: lload 0
      // 1f: pop2
      // 20: pop2
      // 21: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 24: aload 2
      // 25: ifnonnull 5c
      // 28: ifnonnull 4a
      // 2b: goto 3b
      // 2e: ldc2_w -1841822223274615086
      // 31: lload 0
      // 32: pop2
      // 33: pop2
      // 34: checkcast net/minecraft/class_151
      // 37: invokestatic org/rusherhack/client/api/utils/objects/Dimension.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3a: athrow
      // 3b: aconst_null
      // 3c: areturn
      // 3d: ldc2_w -1841822223274615086
      // 40: lload 0
      // 41: pop2
      // 42: pop2
      // 43: checkcast net/minecraft/class_151
      // 46: invokestatic org/rusherhack/client/api/utils/objects/Dimension.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 49: athrow
      // 4a: ldc2_w -1838383955296765347
      // 4d: lload 0
      // 4e: pop2
      // 4f: pop2
      // 50: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 53: ldc2_w -1841085452927637740
      // 56: lload 0
      // 57: pop2
      // 58: pop2
      // 59: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 5c: ldc2_w -1841407839722701679
      // 5f: lload 0
      // 60: pop2
      // 61: pop2
      // 62: invokevirtual net/minecraft/class_1937.method_40134 ()Lnet/minecraft/class_6880;
      // 65: dup
      // 66: astore 3
      // 67: ldc2_w -1841574442914827796
      // 6a: lload 0
      // 6b: pop2
      // 6c: pop2
      // 6d: getstatic net/minecraft/class_7134.field_37667 Lnet/minecraft/class_5321;
      // 70: ldc2_w -1841234444580596319
      // 73: lload 0
      // 74: pop2
      // 75: pop2
      // 76: checkcast net/minecraft/class_5321
      // 79: invokeinterface net/minecraft/class_6880.method_40225 (Lnet/minecraft/class_5321;)Z 2
      // 7e: aload 2
      // 7f: ifnonnull c4
      // 82: ifeq ac
      // 85: goto 95
      // 88: ldc2_w -1841822223274615086
      // 8b: lload 0
      // 8c: pop2
      // 8d: pop2
      // 8e: checkcast net/minecraft/class_151
      // 91: invokestatic org/rusherhack/client/api/utils/objects/Dimension.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 94: athrow
      // 95: ldc2_w -1838345211735407055
      // 98: lload 0
      // 99: pop2
      // 9a: pop2
      // 9b: getstatic org/rusherhack/client/api/utils/objects/Dimension.NETHER Lorg/rusherhack/client/api/utils/objects/Dimension;
      // 9e: areturn
      // 9f: ldc2_w -1841822223274615086
      // a2: lload 0
      // a3: pop2
      // a4: pop2
      // a5: checkcast net/minecraft/class_151
      // a8: invokestatic org/rusherhack/client/api/utils/objects/Dimension.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // ab: athrow
      // ac: aload 3
      // ad: ldc2_w -1841035847636485211
      // b0: lload 0
      // b1: pop2
      // b2: pop2
      // b3: getstatic net/minecraft/class_7134.field_37668 Lnet/minecraft/class_5321;
      // b6: ldc2_w -1841234444580596319
      // b9: lload 0
      // ba: pop2
      // bb: pop2
      // bc: checkcast net/minecraft/class_5321
      // bf: invokeinterface net/minecraft/class_6880.method_40225 (Lnet/minecraft/class_5321;)Z 2
      // c4: ifeq de
      // c7: ldc2_w -1841719639800100582
      // ca: lload 0
      // cb: pop2
      // cc: pop2
      // cd: getstatic org/rusherhack/client/api/utils/objects/Dimension.END Lorg/rusherhack/client/api/utils/objects/Dimension;
      // d0: areturn
      // d1: ldc2_w -1841822223274615086
      // d4: lload 0
      // d5: pop2
      // d6: pop2
      // d7: checkcast net/minecraft/class_151
      // da: invokestatic org/rusherhack/client/api/utils/objects/Dimension.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // dd: athrow
      // de: ldc2_w -1838568622716573759
      // e1: lload 0
      // e2: pop2
      // e3: pop2
      // e4: getstatic org/rusherhack/client/api/utils/objects/Dimension.OVERWORLD Lorg/rusherhack/client/api/utils/objects/Dimension;
      // e7: areturn
   }

   public boolean isNether() {
      long var1 = a ^ 27548710432322L;

      try {
         long var4 = 4359693323345812685L;
         if (this == NETHER) {
            int var5 = 3 >> 1;
            return (boolean)(3 >> 1);
         }
      } catch (class_151 var3) {
         long var10001 = 4363098868185302062L;
         throw a(var3);
      }

      boolean var10002 = true;
      return false;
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

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (c[var4] != null) {
         return var4;
      } else {
         Object var5 = b[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 5;
               case 1 -> 41;
               case 2 -> 44;
               case 3 -> 29;
               case 4 -> 43;
               case 5 -> 8;
               case 6 -> 21;
               case 7 -> 13;
               case 8 -> 54;
               case 9 -> 53;
               case 10 -> 52;
               case 11 -> 58;
               case 12 -> 36;
               case 13 -> 61;
               case 14 -> 17;
               case 15 -> 50;
               case 16 -> 31;
               case 17 -> 10;
               case 18 -> 7;
               case 19 -> 57;
               case 20 -> 38;
               case 21 -> 45;
               case 22 -> 12;
               case 23 -> 34;
               case 24 -> 32;
               case 25 -> 18;
               case 26 -> 0;
               case 27 -> 37;
               case 28 -> 11;
               case 29 -> 22;
               case 30 -> 40;
               case 31 -> 63;
               case 32 -> 14;
               case 33 -> 42;
               case 34 -> 24;
               case 35 -> 23;
               case 36 -> 55;
               case 37 -> 46;
               case 38 -> 26;
               case 39 -> 20;
               case 40 -> 47;
               case 41 -> 56;
               case 42 -> 39;
               case 43 -> 16;
               case 44 -> 27;
               case 45 -> 9;
               case 46 -> 49;
               case 47 -> 33;
               case 48 -> 35;
               case 49 -> 30;
               case 50 -> 25;
               case 51 -> 48;
               case 52 -> 60;
               case 53 -> 15;
               case 54 -> 3;
               case 55 -> 2;
               case 56 -> 19;
               case 57 -> 6;
               case 58 -> 4;
               case 59 -> 28;
               case 60 -> 1;
               case 61 -> 51;
               case 62 -> 59;
               default -> 62;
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

            c[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      b[0] = "d&j\u000b:\u0006x<hW \u0012h?#F$\u001an:y\u000b)\u0003bzxQ!\u001fxzbG\"\u0016h ~\u000b\f\u001af1cV!\u001ce";
      b[1] = "@A&,M{ix:6O'sl*5\u00046wd,0^{z} p_!ra:pE7qh**Y{_d$;D&rb'e";
      b[2] = ">\u0013\u0015\u007fEZ\"\t\u0017#_N2\n\\2X]4O\u001c>CF7\b\u00110CF>\u000f\\%N_4O<>CF7\b\u00110CF>\u000f";
      b[3] = "g>(hn\fl19'\u0013\u0014\u007f60n";
      b[4] = "N3'`\u001a#R)%<\u00007B*n-\u0004?D/4`\t&Ho&+\t\"T3%`\u000b9L,! \fx@3'`8:@8%<:3G$2+\u00065D";
      b[5] = "\u0010:3.1\u000e\u001b5\"aP\u0000\u0010>&;";
      b[6] = boolean.class;
      c[6] = "java/lang/Boolean";
      b[7] = "H\u0017\u0003\u00103|H\u0017\u0014L?sR\\\u0014R?fU-F\u000bo";
      b[8] = "jzC{{,jzT'w#p1T9w6w@\u0000d%q";
      b[9] = "\n\u0000%vte\n\u00002*xj\u0010K24x\u007f\u0017:dk+=";
      b[10] = "7(\u0013*1\u00107(\u0004v=\u001f-c\u0004h=\n*\u0012Q7d";
      b[11] = "\td\u0018s]d\td\u000f/Qk\u0013/\u000f1Q~\u0014^Ze\b=";
      b[12] = "'1~v!I;+|*;]+(7;?U--mv2L!ml,:P;mv:9Y+7jv\u0003P):|*\u001aR86m";
      b[13] = "=\u0012^d\u007fx=\u0012I8sw'YI&sb (\u0019{\"";
      b[14] = "wZ0^xSk@2\u0002bG{Cy\u0013fO}F#^kVq\u0006\u0010\u001ceDyD$";
      b[15] = "\f\u0018E\rU7\u0007\u0017TB>5\u0013\u0014";
      b[16] = "\u001b8rF\u00151\u00107c\tx1\u0010*w";
      b[17] = "607.y\u0013\u001f\t+4{O\u0005\u001d;70^\u0001\u0015=2j\u0013\f\f1rkI\u0004\u0010+rq_\u0007\u0019;(m\u0013)\u001559pN\u0004\u00136g";
      b[18] = "S\u0015h7I4\u000e\brOx\u0003\u007fgn=S=O\u00163 I";
      b[19] = "Ag1\u0000A\u0013\u001cz+xTb\u001c*-\u0003\\\rM+h\u0013=_\u001eo,\u0019R\u000e\u001f*<x";
      b[20] = "\u001bq8lz\u001fD;*(\u0003\u0012Gm5=TG\u0019>on\u0003BK}77n\fV:(";
      b[21] = "xD$svk%Y>\u000bĺ\u001arF|suy'X{z";
      b[22] = "\u0004$4[omY9.#Ө\u001c^j\"Ipy\u00162,B";
      b[23] = "\"\\Z0As\u007fA@HȽ\u0002(^\u00020Ba}@\u00059=";
      b[24] = "\u007f\\lZA\n\"Av\"R\u0016cjmKQ\u0016s.jP[\u0003c_7MA{";
      b[25] = "\u0002\u0006'r\u001a:F\ri8!4PJx%M\u0006\u0001\u000e!y\u001dQ\u0002J!;\u00103[N&2!";
      b[26] = "|=/.\u001d\u001b6:)ztԹL|r4\u001e\u0007)4*:\u0015d";
      b[27] = "Z\u0005.Qp]\u0003\u0001)XAZ\b\u0005wO-hYA-\u0012|?[\u0014jN'R\u0015\t-QA\u0003\n\u0010.T!\u000e\u0000G-(";
      b[28] = "F\u0011R}~N\u0019[@9\u0007C\u001a\r_,P\u0016D^\u0005p\u0007\u0013\u0016\u001d]&j]\u000bZB";
      b[29] = "BUh\u001c2Q\u0015Ci\u001eKG\u0012VnI\u001c\u0010M\u000b5%t\u0019L\u000b1N0\u0012\u0002A";
      b[30] = ")8\u001fK\u0019{t%\u00053\bs4#\u001dHe145\u001dV\u0001w+s\u00063Ye s\u0005STowpy";
      b[31] = "M\u0018^f^rHA\u0007.8:tE\u0001.Ru\u0011\rY Y\u0016NCM4[s\u0006\u001bC?8";
      b[32] = "Zp\u001aKq\u0012\u0002d\u0004N\rQZz\u001dGJA3t\u0006ZaTKy\u0004Hp/\t\"\u0010@nJAz\u001eK\rF]d\u0001V0\u001eIz\u0004*";
      b[33] = "\b|p\b>\u0005Uajp\u0005*%TI7\u00180$\u000ev\u0002$\f\u0014\u007f+\u001f>";
      b[34] = "j\u0001k@{m7\u001cq8AQV3@b\u0007|x\u0015uDv!e\u000f";
      b[35] = "-\u0006I6E@b\u0005K7:Nw}\bcX\u0012e\u0005_uY\u0010";
      b[36] = "\u001fR=,_8\u001eA/l9u%\u0016|mS:@^$cXY\u001f\u00100wZ<WH>|9";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4]);
            b[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field b(Class var0, String var1, Class var2) {
      Field var3 = a(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = b(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field c(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = c[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               b[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     b[var4] = var13;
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
               var12 = b(391867899861236L, 0L);
            }
         }
      }
   }

   private static Method a(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method b(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = a(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = b(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method d(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = c[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = b(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = a(var23, var10, var15, var13, var14);
            if (var26 != null) {
               b[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(391867899861236L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = b(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     b[var4] = var19;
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
               var23 = b(391867899861236L, 0L);
            }
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 255 && var8 != 229 && var8 != 198 && var8 != 239) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 249) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'w') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 255) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 229) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 198) {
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

   private static Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = a(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/api/utils/objects/Dimension" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
