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
import net.minecraft.class_10017;
import net.minecraft.class_11239;
import net.minecraft.class_11659;
import net.minecraft.class_11661;
import net.minecraft.class_11684;
import net.minecraft.class_12075;
import net.minecraft.class_151;
import net.minecraft.class_308;
import net.minecraft.class_4587;
import net.minecraft.class_898;
import net.minecraft.class_308.class_11274;
import net.minecraft.class_4597.class_4598;
import org.joml.Quaternionf;
import org.joml.Quaternionfc;
import org.joml.Vector3f;
import org.rusherhack.client.api.Globals;
import org.rusherhack.local.LocalAccess;

public final class C_FDBE74 extends class_11239<C_C80A42> {
   private final class_898 ք;
   private static final long a = C_D10D50.a(5077461050408771124L, -5322427598100479570L, MethodHandles.lookup().lookupClass()).a(41874148973733L);
   private static final String b;
   private static final Object[] c = new Object[49];
   private static final String[] d = new String[49];

   public String method_70906() {
      long var1 = a ^ 90476771060188L;
      long var10001 = 1616974568878330088L;
      return C_7B66BF.Ӿ(b);
   }

   public Class<C_C80A42> method_70903() {
      return C_C80A42.class;
   }

   public C_FDBE74(class_4598 var1, class_898 var2) {
      super(var1);
      this.ք = var2;
   }

   public void ҡ(C_C80A42 var1, class_4587 var2) {
      long var3 = a ^ 131536615760753L;
      long var10000 = 6691980140146552448L;
      long var10001 = 6691859029525143651L;
      var10001 = 6688463417211859916L;
      class_308 var11 = Globals.mc.field_1773.method_71114();
      var10001 = 6692226746763430091L;
      long var10002 = 6692060498332668220L;
      var11.method_71034(class_11274.field_60028);
      var10001 = 6688588711242899320L;
      Vector3f var8 = var1.ă();
      long var10006 = 6691293646324026464L;
      var10006 = 6691274794318892353L;
      long var10007 = 6688871151850861635L;
      var10007 = 6688714782904954648L;
      var2.method_46416(var8.x, var8.y, var8.z);
      long var10003 = 6691775935712879995L;
      Quaternionf var25 = var1.Ӊ();
      var10003 = 6691466377897411803L;
      var2.method_22907((Quaternionfc)var25);
      var10001 = 6691618032351071443L;
      Quaternionf var9 = var1.ҍ();
      class_12075 var6 = new class_12075();

      try {
         if (var9 != null) {
            Quaternionf var26 = new Quaternionf();
            var10003 = 6691793359082697126L;
            Quaternionf var19 = var9.conjugate(var26);
            var10003 = 6692345259114340534L;
            Quaternionf var20 = var19.rotateY((float) Math.PI);
            var10002 = 6691520263209543934L;
            var6.field_63081 = var20;
         }
      } catch (class_151 var7) {
         var10001 = 6692123941446012421L;
         throw a(var7);
      }

      var10000 = 6691980140146552448L;
      var10001 = 6691859029525143651L;
      var10001 = 6688798483705567765L;
      class_11684 var10;
      class_11684 var13 = var10 = Globals.mc.field_1773.method_72911();
      var10002 = 6688543867726210212L;
      class_898 var23 = this.ք;
      var10003 = 6691401107270654610L;
      class_10017 var29 = var1.ǜ();
      long var10009 = 6688961665800449462L;
      class_11661 var10008 = var10.method_73003();
      var10009 = 6688684344339654804L;
      var23.method_72976(var29, var6, 0.0, 0.0, 0.0, var2, (class_10017)((class_12075)((class_4587)((class_11659)var10008))));
      var10001 = 6692158945566185887L;
      var13.method_73002();
   }

   public float method_70907(int var1, int var2) {
      return (float)var1 / 2.0F;
   }

   static {
      a();
      long var0 = a ^ 30045075753794L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("ãÖ $\u001f\u0003\u0004\u0084BÌÇ[Ã;^;C\u009aQ\nóL¸\u0097".getBytes("ISO-8859-1"));
      String var5 = a(var4).intern();
      byte var10001 = -1;
      b = var5;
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
      if (d[var4] != null) {
         return var4;
      } else {
         Object var5 = c[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 14;
               case 1 -> 39;
               case 2 -> 59;
               case 3 -> 27;
               case 4 -> 55;
               case 5 -> 28;
               case 6 -> 11;
               case 7 -> 0;
               case 8 -> 33;
               case 9 -> 20;
               case 10 -> 58;
               case 11 -> 46;
               case 12 -> 7;
               case 13 -> 44;
               case 14 -> 25;
               case 15 -> 51;
               case 16 -> 8;
               case 17 -> 16;
               case 18 -> 62;
               case 19 -> 63;
               case 20 -> 22;
               case 21 -> 5;
               case 22 -> 19;
               case 23 -> 34;
               case 24 -> 32;
               case 25 -> 24;
               case 26 -> 36;
               case 27 -> 38;
               case 28 -> 4;
               case 29 -> 29;
               case 30 -> 40;
               case 31 -> 41;
               case 32 -> 35;
               case 33 -> 42;
               case 34 -> 60;
               case 35 -> 61;
               case 36 -> 12;
               case 37 -> 13;
               case 38 -> 1;
               case 39 -> 48;
               case 40 -> 9;
               case 41 -> 43;
               case 42 -> 53;
               case 43 -> 50;
               case 44 -> 10;
               case 45 -> 56;
               case 46 -> 23;
               case 47 -> 47;
               case 48 -> 15;
               case 49 -> 18;
               case 50 -> 6;
               case 51 -> 30;
               case 52 -> 17;
               case 53 -> 54;
               case 54 -> 57;
               case 55 -> 49;
               case 56 -> 37;
               case 57 -> 31;
               case 58 -> 21;
               case 59 -> 52;
               case 60 -> 26;
               case 61 -> 3;
               case 62 -> 45;
               default -> 2;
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

            d[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      c[0] = ";M\u0019\u001c\u0016=9SPd\u00191 P\f\u0001\u001a";
      c[1] = float.class;
      d[1] = "java/lang/Float";
      c[2] = "2mak\u0017Q2mv7\u001b^(&v)\u001bK/W!pB\u000f";
      c[3] = void.class;
      d[3] = "java/lang/Void";
      c[4] = "o\u001a*\u000f\u000b_o\u001a=S\u0007PuQ=M\u0007Er i\u0014Q";
      c[5] = "~W\u00004qm~W\u0017h}bd\u001c\u0017v}wcmE+*<$";
      c[6] = "d7FXjZx-D\u0004pNh.\u000f\u0015tFn+UXqB{)\u000f\u0001";
      c[7] = "\fwv=<v\fwaa0y\u0016<a\u007f0l\u0011M3#a.U";
      c[8] = "8QrmM=:O;\u0012R3#Fg-N=9Ev";
      c[9] = "?\t\b#,(?\t\u001f\u007f '%B\u001fa 2\"3M<ww`";
      c[10] = "b\u0000F\u0007i\u0000b\u0000Q[e\u000fxKQEe\u001a\u007f:\u0001\u0019<";
      c[11] = "*Fava\u00176\\c*{\u0003&_(;\u007f\u000b Zrvz\u000f5X(ǀ";
      c[12] = "\u0017.3Wcx\u0017.$\u000bow\re$\u0015ob\n\u0014vL?";
      c[13] = "H \u001cJL,H \u000b\u0016@#Rk\u000b\b@6U\u001aP]\u0019";
      c[14] = "'^f\u001aZ\u001c'^qFV\u0013=\u0015qXV\u0006:d!\u0004\u000fQ*WsGD*x\n \u0003\u0003";
      c[15] = "\u0000\u000e3I\u001d3\u0002\u0010z6\u0002=\u001b\u0019&\t\u001e3\u0001\u001a";
      c[16] = ":*o|N\\:*x BS ax>BF'\u0010*`\u0013\u0002a";
      c[17] = double.class;
      d[17] = "java/lang/Double";
      c[18] = "sS/\u0001#'sS8]/(i\u00188C/=nij\u001ex{$";
      c[19] = "\u001b-r\u0011\u000eW\u001b-eM\u0002X\u0001feS\u0002M\u0006\u00175\u000eS";
      c[20] = "t\u0011u$]\u0011h\u000bwxG\u0005x\b<iC\r~\rf$N\u0014rMUf@\u0006z\u000fa";
      c[21] = "\u0012q==3K\u000ek?a)_\u001ehtp-W\u0018m.=(S\rotÒ";
      c[22] = "z\fNl'}q\u0003_#Zeb\u0004Vj";
      c[23] = "Gk\f58iLd\u001dzYgGo\u0019 ";
      c[24] = "\u000b(\u0014P-\u0000X9\u000f]C\\_5\nV/n\u000ewV\b}9M-RJ TH(\b1<]\n2\t\\9XPI\u0015U{BQ$\u0010P!9\b \u0012\u000b2\\\b'\u0004QC";
      c[25] = "\t\\^E^B\t\\YHeM_KZN\t\u007f\r\r\u000b\u0010\\(\tN[\u0017\u000eZ^OJ[e";
      c[26] = "\\M\u0017mO[\u0002\u001eL\u0000\\c\u001a\u0016\u001f{M\u000e\u001f\u0013E";
      c[27] = "Q\b\\F<\u001a\u0006\tM\nW\r\u0007\r]\u001f;?UJ\u0005@lhT\u0012AB2\nV\u0000V\u001aW";
      c[28] = "\b\u0017\u000e\u0000dp\b\u0017\t\r_\u007f^\u0000\n\u000b3M\fESUc\u001a\f\u0017V\u001e8tO\u0019\u0011P_";
      c[29] = "\n/mq*/\fox~@\u05cd5`c\u007f&9N7zm|";
      c[30] = "GOS=\u0015H\u0015@\u0006\"vħ{\u0016\u0005|\u001bMCHV'v";
      c[31] = "\u0016AfGKgAXt\u001d3yJTlF_K\u0018\u0012=\u001e\r\u001c\u001aJ3B\u000fn_\u00125]3v\u0019Ea\u0011X\u007f\u0018Lg!YaKXc\\S XR\fKNpWGqA\u000fc](f\\_lHUl\u001dLf'\u0011m_Rr\u001eB|D_\u001cLNu\u001fX%\u001dFv\\3&NP6PV&IFl!";
      c[32] = "K\u0011~FusB\u0010w@Ev@BwG\u0012&\u001a\u0017#\u0012Eq@W/A8vBC~";
      c[33] = "{\u0004\u0007\rc\u0002)\u000bR\u0012\u0000ӣG\r\u000f\u0004<\f:\n\r\u0010mf";
      c[34] = "\u0002W}+_\u001b\u0011\u0013\u007f bғl\u0005np]T\u0002\u0001,6\u0001e\u0002\u0015*uS\u000b\u0006Wl)b";
      c[35] = "l\u001d\bH\u001bG>\u0012]WxӢP\u0014\u0000ADI-\u0013\u0002U\u0015#";
      c[36] = "\u001f\u0016 \u000e\u001cVAE{c\fnYM(\u0018\u001e\u0003\\Hr";
      c[37] = "I\u001b^;p\u001d\u0017H\u0005Va%\u000f@V-rH\nE\f";
      c[38] = "\u001b\u000fephRI\u00000o\u000bǢ'Rn>h\nU\u001768w6";
      c[39] = "E\u0006&\u0013\u0019l\u0016\u0017=\u001ew0\u0011\u001b8\u0015\u001b\u0002F]iJHUA\u001f=\u0019Ll\u0005\bf\u0016wo\u0015\u001fb\u0003\u0012o\u0012\t8r";
      c[40] = "Sfw{|/U&bt\u0016(l(o&h1\u0007'h|jA\\g)af*S`sc\u0016";
      c[41] = "y\u0010!\u0016\u0017N.\u00110Z|Y/\u0015 O\u0010k}Rx\u0010F<x\u00008\u0012\rYx\u0007.H|";
      c[42] = "n2:Idb<?&\n\u0014tfc8ZC$?6f\u0006\u0014s;h#Fl!6t`";
      c[43] = "qT%-\u0014\u0014vV1|~\u0013\u007fI4m\u00138\u0018J9)\u0005\nuO<s~\u0000yMa{\u0003\u0007{Y0\u0011";
      c[44] = "H%#.Q9O'7\u007f;/F\"9oT-])[{Z<\u001d.&|X(LD2sCxK95qW)!";
      c[45] = "%jk I\\,pw>yH(`s1.\u001fv2,]BM-a,7BM*l";
      c[46] = "gfPd6\"x/QyR&aW\\a.>:-U{2 ";
      c[47] = "3AD{\u0001ZpO\u00035fQaV\u0018n\nc3\u0013@2Z4e\u0016\u001ev\u0016L7\u001b\u00025f\u000eeRBx\u0003\u000ebD\u0018\t";
      c[48] = "\u00028ly\r\u0006\u0004xyvgӁ=zkt\u0016\u000bY(d!\th\u0004'u|\tQW6nqgRT>1l\u0002RS(k\u001d";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4]);
            c[var4] = var5;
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = d[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               c[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     c[var4] = var13;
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
               var12 = b(1664737678611866L, 0L);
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = d[var4];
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
               c[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(1664737678611866L, 0L);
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
                     c[var4] = var19;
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
               var23 = b(1664737678611866L, 0L);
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
         if (var8 != 221 && var8 != 237 && var8 != 226 && var8 != 198) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'O') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == '$') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 221) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 237) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 226) {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_FDBE74" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
