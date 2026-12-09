package org.rusherhack.client.api.setting;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_124;
import net.minecraft.class_151;
import net.minecraft.class_1792;
import net.minecraft.class_2561;
import net.minecraft.class_2568;
import net.minecraft.class_2583;
import net.minecraft.class_5250;
import net.minecraft.class_2568.class_10613;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.local.LocalAccess;

public final class ItemListSetting$3 extends AbstractCommand {
   private static final long a = C_D10D50.a(189007652867447305L, -8056687907950963959L, MethodHandles.lookup().lookupClass()).a(182287102345755L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final Object[] g = new Object[43];
   private static final String[] h = new String[43];

   public ItemListSetting$3(ItemListSetting var1, AbstractCommand var2, String var3, String var4) {
      super(var2, var3, var4);
      this.this$0 = var1;
   }

   @CommandExecutor
   private class_2561 ϣ() {
      long var1 = a ^ 111730265041005L;
      ItemListSetting$3 var3 = this;
      int var10000 = 28070;
      long var10001 = 8001904122778042032L ^ var1;
      var10001 = -5128880240103501716L;
      String var13 = ", ";
      var10001 = -5129577847736473622L;
      class_5250 var7 = class_2561.method_43470(var13);
      long var10003 = -5128989496552344462L;
      var10003 = -5129330424002294922L;
      ArrayList var4;
      ArrayList var14 = var4 = new ArrayList(this.this$0.getList());
      long var10002 = -5128989496552344462L;
      Function var25 = this.this$0::getElementDisplayName;
      var10002 = -5129200832194595544L;
      Comparator var26 = Comparator.comparing(var25);
      var10002 = -5128912297808344877L;
      var14.sort(var26);
      var10000 = (short)19423;
      var10001 = 4783004935006132424L ^ var1;
      var10001 = -5125737693128934432L;
      String var16 = "%s {%s}: ";
      boolean var48 = true;
      Object[] var29 = new Object[2];
      boolean var49 = true;
      int var50 = 3 >> 2;
      int var10005 = 1;
      long var54 = -5128989496552344462L;
      long var55 = -5129063713838203429L;
      var29[var50] = this.this$0.getDisplayString();
      int var51 = 3 >> 1;
      var10005 = 3 >> 1;
      long var57 = -5129462804471067755L;
      int var10004 = var4.size();
      long var58 = -5125461455575046703L;
      var29[var51] = var10004;
      String var17 = b<"Æ">(var16, var29, -5129276792379416558L, var1);
      var10001 = -5129577847736473622L;
      class_5250 var5 = class_2561.method_43470(var17);
      var10000 = 3 ^ 3;
      boolean var37 = true;
      int var6 = var10000;

      while (true) {
         var10002 = -5129462804471067755L;
         if (var10000 >= var4.size()) {
            return var5;
         }

         var10002 = -5125415473506839394L;
         class_1792 var10 = (class_1792)var4.get(var6);

         try {
            if (var6 != 0) {
               var10002 = -5125264642856353426L;
               var5.method_10852((class_2561)var7);
            }
         } catch (class_151 var9) {
            var10001 = -5125715886207988519L;
            throw a(var9);
         }

         var10003 = -5125100756801514724L;
         String var41 = var10.method_7876();
         var10003 = -5129577847736473622L;
         class_10613 var8 = new class_10613(class_2561.method_43470(var41));
         long var19 = -5129166034162147991L;
         var10002 = -5125547078576812227L;
         class_2583 var20 = class_2583.field_24360.method_10949((class_2568)var8);
         var10001 = -5129413774623064768L;
         var10002 = -5125657114637253866L;
         class_2583 var12 = var20.method_10977(class_124.field_1060);
         var10001 = -5128989496552344462L;
         var10002 = -5125353805345890310L;
         String var21 = var3.this$0.getElementDisplayName(var10);
         var10001 = -5129577847736473622L;
         class_5250 var22 = class_2561.method_43470(var21);
         var10002 = -5125212216926407553L;
         class_5250 var11 = var22.method_27696(var12);
         var6++;
         var10002 = -5125264642856353426L;
         var5.method_10852((class_2561)var11);
         var10000 = var6;
      }
   }

   static {
      a();
      long var0 = a ^ 123297031753532L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[2];
      int var7 = 0;
      String var6 = "«`|$\u009f\u0013\u007fx~\u0010\u008ak[[¹Î .\u0080ª°WÛ«âqO0¢Ô\u001bb9ä\u001b\u008c:\u0019J> d\u009d\u009d¥?Àª2";
      int var8 = "«`|$\u009f\u0013\u007fx~\u0010\u008ak[[¹Î .\u0080ª°WÛ«âqO0¢Ô\u001bb9ä\u001b\u008c:\u0019J> d\u009d\u009d¥?Àª2".length();
      char var5 = 16;
      int var4 = -1;

      while (true) {
         byte[] var10 = var2.doFinal(var6.substring(++var4, var4 + var5).getBytes("ISO-8859-1"));
         String var13 = b(var10).intern();
         byte var10001 = -1;
         var9[var7++] = var13;
         if ((var4 += var5) >= var8) {
            b = var9;
            c = new String[2];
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 27598;
      if (c[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])d.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               d.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/api/setting/ItemListSetting$3", var10);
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
         c[var5] = b(((Cipher)var4[0]).doFinal(var9));
      }

      return c[var5];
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
         throw new RuntimeException("org/rusherhack/client/api/setting/ItemListSetting$3" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (h[var4] != null) {
         return var4;
      } else {
         Object var5 = g[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 36;
               case 1 -> 48;
               case 2 -> 52;
               case 3 -> 12;
               case 4 -> 58;
               case 5 -> 15;
               case 6 -> 28;
               case 7 -> 45;
               case 8 -> 33;
               case 9 -> 22;
               case 10 -> 30;
               case 11 -> 53;
               case 12 -> 38;
               case 13 -> 61;
               case 14 -> 25;
               case 15 -> 16;
               case 16 -> 49;
               case 17 -> 34;
               case 18 -> 31;
               case 19 -> 24;
               case 20 -> 14;
               case 21 -> 55;
               case 22 -> 63;
               case 23 -> 8;
               case 24 -> 10;
               case 25 -> 39;
               case 26 -> 18;
               case 27 -> 60;
               case 28 -> 4;
               case 29 -> 19;
               case 30 -> 62;
               case 31 -> 3;
               case 32 -> 41;
               case 33 -> 56;
               case 34 -> 0;
               case 35 -> 1;
               case 36 -> 51;
               case 37 -> 47;
               case 38 -> 59;
               case 39 -> 37;
               case 40 -> 54;
               case 41 -> 9;
               case 42 -> 17;
               case 43 -> 21;
               case 44 -> 57;
               case 45 -> 20;
               case 46 -> 2;
               case 47 -> 50;
               case 48 -> 6;
               case 49 -> 27;
               case 50 -> 46;
               case 51 -> 44;
               case 52 -> 23;
               case 53 -> 26;
               case 54 -> 11;
               case 55 -> 42;
               case 56 -> 43;
               case 57 -> 13;
               case 58 -> 5;
               case 59 -> 40;
               case 60 -> 35;
               case 61 -> 7;
               case 62 -> 32;
               default -> 29;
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

            h[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      g[0] = "<%HDt; ?J\u0018n/0<\u0001\ti<6yZ\u001eo\" y\u007f\u000bo<";
      g[1] = "~\u001e\u0010!kQu\u0011\u0001n\u0016If\u0016\b'";
      g[2] = "$\u0019]r*v8\u0003_.0b(\u0000\u0014?4j.\u0005Nr9s\"EI9,w\"\u0005]r\u0011w.\u0006v5+w\u0018\u000eN(1m,O\t";
      g[3] = ">(\u0010D\u000f\u0014>(\u0007\u0018\u0003\u001b$c\u0007\u0006\u0003\u000e#\u0012U_S";
      g[4] = "\u0011\u0019H]^w\u0011\u0019_\u0001Rx\u000bR_\u001fRm\f#\u000eF\u000b-";
      g[5] = "%oc\u0005S]%otY_R?$tG_G8U&\u0019\n";
      g[6] = "\u001cXHJUJ\u001cX_\u0016YE\u0006\u0013_\bYP\u0001b\u000eQ\u000e\u001b";
      g[7] = "\u000b'{4>J\u0000(j{YH\u0015#j0b";
      g[8] = int.class;
      h[8] = "java/lang/Integer";
      g[9] = "~\u0013xv\u001cd`\u001bb9scf\u0013w[[b`";
      g[10] = "dS68hto\\'w\tzdW#-";
      g[11] = "\u0007<m\u0012\u0013b\u001b&oN\tv\u000b%$_\r~\r ~\u0012\u0000g\u0001`yY\u0015c\u0001 m\u0012(c\r#FU\u0012c;+~H\by\u000f";
      g[12] = "\t[A_&3\t[V\u0003*<\u0013\u0010V\u001d*)\u0014a\u0004Frh";
      g[13] = "M6\u0015\u000br;M6\u0002W~4W}\u0002I~!P\fT\u0017*b";
      g[14] = "\u001c~\u001f\u0007z\u0002\u001c~\b[v\r\u00065\bEv\u0018\u0001DY\u001c!Z";
      g[15] = "?, \u0014=Q#6\"H'E35iY V5p4_;P90 \u0014\u0003M#*\u0014_;P90 ";
      g[16] = "_!S$VfA)Ik;|Y,@&\fzZ.";
      g[17] = "ufg&\u0011\u0017\u0000Fl)\u0000XaHg\"\u0004\u0002\u0015";
      g[18] = "SA\b\u001dp\tMI\u0012R\u001d\u0013TP\u001f\u000e?\bVR";
      g[19] = "W\u0019~\u0016w\u0019I\u0011dY?\u0019S\u001b|\u001e6\u0002\u0013>}\u0019:\u0018T\u0017f";
      g[20] = void.class;
      h[20] = "java/lang/Void";
      g[21] = "<\u0014E'$f \u000eG{>r0\r\fj:z6\bV'7c:HDl7g&\u0014G'5|>\u000bCg2=2\u0014E'\u0013}0\u000eCg\"A6\u0000G{3}0\u0003";
      g[22] = "c\u007feO\u001a\u00146{{>V,p:`CDAq;p>\u0000\u0011tz S\u0001\u0010d\u0007";
      g[23] = "8r@#\u0015\r>%]<j\u001a\u0002pJ1\u0017\u000e8w\u001c=\u0005s8&O%\u0017I?pC7j";
      g[24] = "\u0006h;\u0019\b0_evYc/P}+\u0006\u000f\u001d\u00049z^\\J\u0006f)\u0002\u00075\u00021*\u0013cqTq3\n\u0019(Y<sa";
      g[25] = "\u0002^\"e>![So%U>TK2z9\f\u0000\u000fc!d[\u0005K2`<4[K+aU`PG*v/9]\nj\u001d";
      g[26] = "xH\bH=a,G\bI\u0000!,F\u000bEG1E\u001f\rPya,M\u0012\u0011<_xH\bH=a,G\bI\u0000";
      g[27] = "\u0017I\u0001\u00049NDM\u000bVIHDQjP2_P\u0013\u0003\u0002-\u001e\u0015-UP;JOL\u0018\u0012q\u0018)";
      g[28] = "&\fvKC~tEs\u0012:a{@\u0003\u001fWk{Z27[unX'\n|gsQNKWu*[p\u0004U5g<4FDs(Q5GT\u000e";
      g[29] = "t.\u0005d\u0013U4xUeiI(>\fe\u0005{|z\\?S,,|\u0003<\n\u0012>3\u001dei\u001d)+\nx\u0010]\u007f{\u000b\u0002";
      g[30] = "#SEd,\u001dc\u0005\u0015eV\u0001\u007fCLe:3(\u0000\u00123hd)V\\z=\u001ep[\u0011:VU~VJx/\u0015(\u0006K\u0002";
      g[31] = "f0\u0011I[\u0017)2Q\u0004<L;!\n\u0012P~imUK<Sk#\u0017KQRj3j";
      g[32] = "\b*WiI \u001aeI0*{\fhX0FI]/\u0004h\u0012\u001e\u001b)F*\u0014s\u001a(VW\u001br\brB.[$Xs8";
      g[33] = "#rsv\u001a(pvy$j:|du\u001fW:eo&v\u0005%$*\u0018";
      g[34] = "\u0012L,Tnx\u0016\u001b/E\niHF*[]>\u0011\u0015v71`KH*H57HY";
      g[35] = "dI R\"mbIxUOi`Q\u0002V4z\rG#G~du\u0015{\t/\u0006";
      g[36] = "l\fw:%Im\rgGuClT`;\u001b^+Otyv_*_\t,w\u001fj_s9b\u0018n1szeY(\\r{u$";
      g[37] = "^|b7\u00029_=ec|*U !n\u0006 T*Yk\u0015*K=4w\u0013.KE5>GqL=4\u007f@%2";
      g[38] = "/<]rp\u000bv1\u00102\u001b\u001fu8IfLK(n\u00132\u001bJ}%Uaa\u0013ph\u0015";
      g[39] = "\u0010y\"\r`\u001d\u0016yz\n\r\u0019\u0014a\b\tv\u000e\u001dt53q\f\u0018{+hwK\u0007`z\u0005vJ\u0017\u001d";
      g[40] = "b5]\u0005tbdb@\u001a\u000b`8l@R3\u001ch=\u0003Nrl:t\u0006\u0017";
      g[41] = "\u001aPKI%iITA\u001bU{CN\\ 99\u001f\u0004^X8x\u0018P Mkz^V\u0010B/aO4";
      g[42] = "O&LP@\u007fFp\u001a^ /!d\u0017D]=Le\u0016T y\u001c`W\u0004Mx\u001dp*";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = g[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(h[var4]);
            g[var4] = var5;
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = h[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               g[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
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
               var12 = b(727799889541831L, 0L);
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = h[var4];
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
               g[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(727799889541831L, 0L);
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
               var23 = b(727799889541831L, 0L);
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
         if (var8 != 195 && var8 != 'q' && var8 != 199 && var8 != 224) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 226) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 198) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 195) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'q') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 199) {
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

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/api/setting/ItemListSetting$3" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
