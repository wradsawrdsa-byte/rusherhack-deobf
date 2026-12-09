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
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.C_D4316F;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.system.IWindowManager;
import org.rusherhack.client.api.ui.window.context.ContextAction;
import org.rusherhack.client.api.ui.window.view.ListView;
import org.rusherhack.core.command.exceptions.DispatchException;
import org.rusherhack.local.LocalAccess;

public final class C_663825 extends ListView<C_DAAD1A> {
   private static final long c = C_D10D50.a(6638072390271354580L, -3362454054401510837L, MethodHandles.lookup().lookupClass()).a(54351296741402L);
   private static final String[] d;
   private static final String[] f;
   private static final Map h = new HashMap(13);
   private static final Object[] k = new Object[38];
   private static final String[] l = new String[38];

   public C_663825(String var1, List<C_DAAD1A> var2, List var3) {
      long var4 = c ^ 125312030731365L;
      short var8 = 19498;
      long var10001 = 4836001479413423256L ^ var4;
      super(var2, this.Ǯ = var1, var3);
      long var10003 = 7640125805212300353L;
      String var10002 = "Feea";
      var10003 = 7639730200848656428L;
      this.addColumn(var10002);
      short var10004 = 7725;
      long var10005 = 5743827352017145502L ^ var4;
      var10005 = 7640253995668043578L;
      String var17 = "Last Used";
      var10005 = 7639730200848656428L;
      this.addColumn(var17);
      Consumer var9 = var1x -> {
         long var2x = c ^ 134943132165576L;
         long var6 = -6654679449798116115L;
         long var10001x = -6653897982289446589L;
         C_338860 var7 = C_D4316F.π.ȟ();
         long var10002x = -6653076729522990307L;
         var10002x = -6654889235800779907L;
         var7.ѫ(var1x.A);
         var10001x = -6653119427115664744L;
         var10001x = -6653171218025555574L;
         this.Ǯ.ʱ();
      };
      long var12 = 7640672945965373183L;
      this.setDeleteCallback(var9);
      short var16 = 3451;
      long var18 = 7780170180361919947L ^ var4;
      long var19 = 7640125805212300353L;
      ContextAction var10 = new ContextAction(DispatchException.$("New"), () -> {
         long var1x = c ^ 44444191456256L;

         IWindowManager var4x;
         C_7E35EB var5;
         C_7E35EB var10002x;
         C_34358E var10003x;
         int var10004x;
         label17: {
            try {
               long var10000 = -401421287638289666L;
               var4x = RusherHackAPI.getWindowManager();
               var5 = new C_7E35EB;
               var10002x = var5;
               long var10005x = -404464215348321456L;
               var10003x = this.Ǯ;
               var10005x = -404309259121494977L;
               long var10006 = -404464215348321456L;
               var10006 = -401600794575471825L;
               if (super.contentList == this.Ǯ.Î) {
                  var10004x = 4 ^ 5;
                  int var10x = 4 ^ 5;
                  break label17;
               }
            } catch (class_151 var3x) {
               long var10001x = -405304418160486059L;
               throw a(var3x);
            }

            var10004x = 0;
            boolean var9x = true;
         }

         var10002x./* $VF: Unable to resugar constructor */<init>(var10003x, (boolean)var10004x);
         long var6 = -404739369701580814L;
         var4x.popupWindow(var5);
      });
      long var13 = 7640332997570689321L;
      List var11 = List.of(var10);
      long var14 = 7640755817821522263L;
      this.setContextMenu(var11);
   }

   static {
      d();
      long var0 = c ^ 87565884561945L;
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
      String var6 = "^Óï3AYt\u0015T\u0004/\u0004\u0007\u000f²> C9[Õü?Ç(|=Þ´bH£xÿ\u008fcÔr\u00803à%\u0091\u009e´tù\u000eF\u0010¨\u0095&Ón-æ¸Å¥Ã/ì\u008a/È";
      int var8 = "^Óï3AYt\u0015T\u0004/\u0004\u0007\u000f²> C9[Õü?Ç(|=Þ´bH£xÿ\u008fcÔr\u00803à%\u0091\u009e´tù\u000eF\u0010¨\u0095&Ón-æ¸Å¥Ã/ì\u008a/È".length();
      char var5 = 16;
      int var4 = -1;

      while (true) {
         byte[] var10 = var2.doFinal(var6.substring(++var4, var4 + var5).getBytes("ISO-8859-1"));
         String var13 = b(var10).intern();
         byte var10001 = -1;
         var9[var7++] = var13;
         if ((var4 += var5) >= var8) {
            d = var9;
            f = new String[3];
            return;
         }

         var5 = var6.charAt(var4);
      }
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

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 31410;
      if (f[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])h.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               h.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/C_663825", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = d[var5].getBytes("ISO-8859-1");
         f[var5] = b(((Cipher)var4[0]).doFinal(var9));
      }

      return f[var5];
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = a(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_663825" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int m(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (l[var4] != null) {
         return var4;
      } else {
         Object var5 = k[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 34;
               case 1 -> 10;
               case 2 -> 55;
               case 3 -> 51;
               case 4 -> 39;
               case 5 -> 46;
               case 6 -> 3;
               case 7 -> 40;
               case 8 -> 5;
               case 9 -> 54;
               case 10 -> 62;
               case 11 -> 28;
               case 12 -> 27;
               case 13 -> 29;
               case 14 -> 6;
               case 15 -> 63;
               case 16 -> 7;
               case 17 -> 41;
               case 18 -> 61;
               case 19 -> 13;
               case 20 -> 50;
               case 21 -> 36;
               case 22 -> 21;
               case 23 -> 60;
               case 24 -> 45;
               case 25 -> 37;
               case 26 -> 11;
               case 27 -> 26;
               case 28 -> 2;
               case 29 -> 22;
               case 30 -> 4;
               case 31 -> 20;
               case 32 -> 35;
               case 33 -> 32;
               case 34 -> 33;
               case 35 -> 58;
               case 36 -> 47;
               case 37 -> 15;
               case 38 -> 57;
               case 39 -> 48;
               case 40 -> 1;
               case 41 -> 9;
               case 42 -> 56;
               case 43 -> 17;
               case 44 -> 12;
               case 45 -> 44;
               case 46 -> 8;
               case 47 -> 0;
               case 48 -> 23;
               case 49 -> 18;
               case 50 -> 31;
               case 51 -> 25;
               case 52 -> 59;
               case 53 -> 38;
               case 54 -> 16;
               case 55 -> 14;
               case 56 -> 53;
               case 57 -> 42;
               case 58 -> 52;
               case 59 -> 43;
               case 60 -> 24;
               case 61 -> 30;
               case 62 -> 49;
               default -> 19;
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

            l[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void d() {
      k[0] = ".11D\u0014\u007f2+3\u0018\u000ek\"(x\t\nc$-\"D\u0007z(m#\u0003H}(-2\u0005\u0011$7*3\u001dHF(0\"<\u000fo6";
      k[1] = "Vjl;5-]e}tH5Nbt=";
      k[2] = "q$*%S\u001am>(yI\u000e}=chM\u0006{89%@\u001fwx8b\u000f\u0018w8)dVAh?(|\u000f#w%9]H\nir\u000edM\u001as8";
      k[3] = "K\nkH?\tW\u0010i\u0014%\u001dG\u0013\"\u0005\"\u000eAVo\t \u0011E\u0016hH(\u0004G\u001d|\u0012$\u0013J\u000b\"\"$\u000fT\u0019x\u0005%9\\\u001bi\u00169\u0015K\u0016";
      k[4] = " \u0010\u001a=,S<\n\u0018a6G,\tSp1T*L\u001fz0Ba \u0014}:k.\f\u001ct;T\r\u0003\u000ev";
      k[5] = "K\u000fiGsUU\u0007s\b\u0011IR\u001a";
      k[6] = "\u0000_=\u0017oB\u000bP,X\u000eL\u0000[(\u0002";
      k[7] = "gv$A\u0002\u0005y~>\u000eJ\u0005ct&IC\u001e#T=N_\u0005`r ";
      k[8] = void.class;
      l[8] = "java/lang/Void";
      k[9] = "7\u0006'\u0016P\u0002+\u001c%JJ\u0016;\u001fn[N\u001e=\u001a4\u0016C\u00071Z5Q\f\u00001\u001a$WUY;\u001b.LG\u0019,Z\u0017QL\u00137\u0003\u0003WL\u0003=\u001a4";
      k[10] = "2TH~+\u0003.NJ\"1\u0017>M\u000135\u001f8H[~І";
      k[11] = "R\u00152~\u0007`N\u000f0\"\u001dt^\f{3\u0019|X\t!~\u001cxM\u000b{ƈ";
      k[12] = "3\u000f\u001aQ\b\f/\u0015\u0018\r\u0012\u0018?\u0016S\u001c\u0016\u00109\u0013\tQ\u0013\u0014,\u0011Sĥ";
      k[13] = "@jw\u0001}8\\pu]g,Ls>Lc$Jvd\u0001f _t>ӌ";
      k[14] = "_.\t;'6C4\u000bg=\"S7@v9*U2\u001a;<.@0@ʭ";
      k[15] = "z-Iwpcf7K+jwv4\u0000:n\u007fp1Zwk{e3\u0000Х";
      k[16] = "\u0010\u0012\u001faXx\u0010\u0012\b=Tw\nY\b#Tb\r(Zz\u0004";
      k[17] = "v\u0013[^/\u0018j\tY\u00025\fz\n\u0012\u00131\u0004|\u000fH^<\u001dpOI\u0019s\u001ap\u000fX\u001f*Co\bY\u0007s:p\u000fX\u001f*;p\u0004K";
      k[18] = "0!tF6o,;v\u001a,{<8=\u000b(s:=gF%j6}`\u00117n:>=!\u0013s17|\u001f\t{12t\r6";
      k[19] = ":1YdnJ&+[8t^6(\u0010)pV0-Jd}O<mX/}K 1[dkV;'Q=2h<-Z%k";
      k[20] = "^@}\n\u0019,BZ\u007fV\u00038RY4G\u00070T\\n\n\n)X\u001cHQ\u00181T@RE\b2pbS";
      k[21] = "c8`Rvpc`\u007fJ\u0015fRn}\u000f,dhf&\fz\u000f8a$\n~50:'\\\u0015";
      k[22] = "gt\u0015\u000fbR {S\u0014\rȡX+\u000f\u0000|\f`x\u0014\u001fr6";
      k[23] = "\u0019r`/];H#\u007fM\u0004iJXh)\u0010`@\u0013p,\u0012aBlf+\u000b\u0005\u001f|0+\u000bi\u0017rs7m";
      k[24] = "|ew~:iwts _ʻL*3%bg!)%\u007f-\u0002";
      k[25] = "I\u001b\u0005\\vWIC\u001aD\u0015ǎx\u0017\u000f\u0004wM\u0013\u001c\u001e\u0000)";
      k[26] = "].\u0010lH5Ld\u0002<6L4}\u0014x\u0007jMi\u0014:\u000b";
      k[27] = "%c_Vf $d\nX\u000b\"(z\u001cXm5\u000b}\u001bI\u000br,n\u000fNj+#~\u0010";
      k[28] = "\u0000\u0017Vk@P\u0004\u0005\u0002~?\u0018:\u0005\\l[PE\u0013[u?K[\u0005Yw@]\\\u001c=";
      k[29] = "Gn\\x\u0010\u0001TlUg*\u001eKiHau\u0007J}Rf*\nCpOs\u0017VTaO\u0019\u0017\u001b\u0015,Pt\u0014\rOc5";
      k[30] = "{\u0018Tf^J-\u0017J1!\r@\u000bY(EE?\u001d^1!^!\u000b\\3^H&\u00128";
      k[31] = "(SbA\u000f\u0016q\\r^t\u0010}0,C\u0004\r}[j\u0012\u0012N\u0013\u000bs\\\u001b\frR|L\u0004w";
      k[32] = "\u0010f\u0016f\b\u0019C}\th2т/i\u0016o\u0003NV}\u0016-\u000f!\u0012}B*WL\u0011k\u0018e2";
      k[33] = "[\n\u0011r\u0005SP\u001b\u0015,`þkCKb\u000fC\n\u001aDr\u0010";
      k[34] = "\u0011&-WD\u000f\u0007b)\u000fx\u001d\u0011d\fS\u001e\u001e\u001bg\u0016[\u001e\u001b\u0013u)2\u0013\r\u0015yiU\u0000\u000f\u001cfS";
      k[35] = "\u001a24\bdi]=r\u0013\u000bυ%m(\u0016ibA*'Pr";
      k[36] = "f7:\u0004jn7f%f!=%\u001a8\u00027,4\u001d<\u0002>:0=6fg9+-<\r<1hnU['id38X13+V";
      k[37] = "\u0019\fhuE\u000bI\u0012dq)AJ\u0012EpOFJ\u001erRD\\Zn5t[U\\\u000fl{KJ'Ss.\u0014_JPet[:";
   }

   private static Class n(long var0, long var2) {
      Class var5 = null;
      int var4 = m(var0, var2);
      Object var6 = k[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(l[var4]);
            k[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field g(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field h(Class var0, String var1, Class var2) {
      Field var3 = g(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = h(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field o(long var0, long var2) {
      int var4 = m(var0, var2);
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = l[var4];
         int var7 = var6.indexOf(8);
         Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = n(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = g(var12, var10, var11);
            if (var13 != null) {
               k[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = h(var14[var15], var10, var11);
                  if (var13 != null) {
                     k[var4] = var13;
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
               var12 = n(448381084330045L, 0L);
            }
         }
      }
   }

   private static Method g(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method h(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = g(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = h(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method p(long var0, long var2) {
      int var4 = m(var0, var2);
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = l[var4];
         int var7 = var6.indexOf(8);
         Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = n(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = g(var23, var10, var15, var13, var14);
            if (var26 != null) {
               k[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = n(448381084330045L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = h(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     k[var4] = var19;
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
               var23 = n(448381084330045L, 0L);
            }
         }
      }
   }

   private static MethodHandle d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 208 && var8 != 199 && var8 != 'U' && var8 != 239) {
            var11 = p(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 163) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 224) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 208) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 199) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'U') {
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

   private static Object d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = d(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_663825" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
