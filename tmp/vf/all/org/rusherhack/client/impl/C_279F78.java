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
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_419;
import net.minecraft.class_437;
import net.minecraft.class_5244;
import net.minecraft.class_5250;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.gui.IMixinDisconnectedScreen;
import org.rusherhack.local.LocalAccess;

public final class C_279F78 extends class_419 {
   private boolean ø;
   private final Future<Boolean> τ;
   private static final long a = C_D10D50.a(1113890096007672438L, -7555125588292795538L, MethodHandles.lookup().lookupClass()).a(163706134639530L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[33];
   private static final String[] f = new String[33];

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public void method_25393() {
      long var1 = a ^ 15569638157412L;
      long var10000 = 4540454765153088155L;
      boolean var3 = C_4DBC7D.ę();
      C_279F78 var5 = this;

      label56: {
         label48: {
            label47: {
               try {
                  var5.method_25393();
                  long var21 = 4539713535401888410L;
                  var21 = 4540699750979925027L;
                  var11 = var5.τ.isDone();
                  if (var3) {
                     break label47;
                  }

                  if (!var11) {
                     return;
                  }
               } catch (InterruptedException var9) {
                  long var10001 = 4540066035606467496L;
                  throw a(var9);
               }

               try {
                  try {
                     var12 = var5;
                     if (var3) {
                        break label56;
                     }

                     long var25 = 4539713535401888410L;
                     var25 = 4539909173875242900L;
                     Boolean var13 = var5.τ.get();
                     var25 = 4540596315220529900L;
                     var11 = var13;
                  } catch (InterruptedException var6) {
                     long var24 = 4540066035606467496L;
                     throw a(var6);
                  }
               } catch (ExecutionException | InterruptedException var8) {
                  boolean var23 = false;
                  break label48;
               }
            }

            try {
               if (var11) {
                  int var29 = 3 >> 1;
                  int var10003 = 3 >> 1;
                  long var10002 = 4539694967772021377L;
                  var5.ø = (boolean)var29;
               }
            } catch (ExecutionException | InterruptedException var7) {
               boolean var28 = false;
            }
         }

         IMixinDisconnectedScreen var14 = (IMixinDisconnectedScreen)this;
         long var30 = 4540381244754869199L;
         var12 = var14.getParent();
      }

      Object var4 = var12;
      long var31 = 4539694967772021377L;
      class_5250 var10;
      if (this.ø) {
         short var15 = 7680;
         var31 = 305983757432516882L ^ var1;
         var31 = 4543412721513387476L;
         String var16 = "[rusherhack] Successfully re-authenticated. Please try joining the server again.";
         var31 = 4539779195300980391L;
         var10 = class_2561.method_43470(var16);
      } else {
         short var17 = 13993;
         var31 = 8602984839146133944L ^ var1;
         var31 = 4540500617279822109L;
         String var18 = C_7B66BF.Ӿ("<enc:430344bf>");
         var31 = 4539779195300980391L;
         var10 = class_2561.method_43470(var18);
      }

      var10000 = 4540215210208816776L;
      class_310 var20 = Globals.mc;
      long var10005 = 4540323460477411358L;
      class_419 var38 = new class_419((class_437)var4, super.field_22785, var10);
      long var39 = 4540677407657259987L;
      var20.method_1507((class_437)var38);
   }

   public Future<Boolean> ȩ() {
      long var1 = a ^ 64344323383765L;
      long var10001 = -5570537380523276501L;
      return this.τ;
   }

   public boolean Ҹ() {
      long var1 = a ^ 41387232977108L;
      long var10001 = -5498869819891544527L;
      return this.ø;
   }

   public C_279F78(class_437 var1, Future<Boolean> var2) {
      long var3 = a ^ 93993398782640L;
      int var10003 = 2 & 5;
      long var10006 = 1861589086965054976L;
      short var10007 = 22614;
      long var10008 = 4047520499130470801L ^ var3;
      super(var1, class_5244.field_26625, class_2561.method_43470(C_7B66BF.Ӿ("[rusherhack] Session failed, attempting to automatically re-authenticate you.")));
      boolean var10005 = true;
      long var10004 = 1861226692472415317L;
      this.ø = (boolean)var10003;
      this.τ = var2;
   }

   static {
      a();
      long var0 = a ^ 36000449984877L;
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
      String var6 = "\u009a\u0018À\u0099\u0086ìÍÏ|\u001cUv'X\"ìÀ\u0081}Ë¿²\u008b/¼Ì<l\u0002\u00ad·\t¤\u001b\u001døsæÞËÕ\u0002\u001b\u00037\u0097ÔQUR£\u008cþÖÉÅõ\u008eWVî6÷¡\u009aNÑA\rAÏ¸Å3\u001e|ÿøÞX42%\u001fñ²\u0013\u000bÉÈL¹@\u0095îÂ`8i\u0002\u001a\".Mí\rz¡x1,8PÊÛÝ\u000bNuhÍ(÷\u0091É\n\\.\u0080\u009f\u007fÂi\u0011\u0081uP»Ü¯×Ê¸\u009c\u008d`wü+_²Æ\u0002®\u000b¾!øB\u0014\u0084ä\u009f*CTKsñÌ\u008d¶áð\b\u009dô\u009ck.â¯\u007f£\u0000±àêM¼ãî=ë\u0007\u0014»ëOdp$~\u0001\u0087\u000b\u0010\\,ÄÇ\u0086ý©\u0082!7\u008a\u0097ä! Zé8Ñrè&ÝÂK@PS\u008e\u0001D(L&>jÿÓä¹¶cõ\u0002Q¤#\u001e\\W\u0088\u0014g÷³¾^í\u001bzH\u0081\u0082Bç\u0098Jd\u0003UµÂïS\u008dT\u000bµýç¥\u0012½\u009e»\u0092¯fÜ;Ç´è¤´\u000fY¥\u008dþKÍ~&\u0013¼8Cf¹}B½Q?\u009f-Ò¼®\u00adKô\u001eï¸aÆAÖII²qG_îâr7ïødÙ1\u009aèb~#±Eß/\u0096\u001f%g\u008a8¡\u0089\u0006\u0014\u00adÅ\u001aEþ¦<á\u0088F\nd\u0005[Æ\u000f\u001a\u0093;)é(\u0081";
      int var8 = "\u009a\u0018À\u0099\u0086ìÍÏ|\u001cUv'X\"ìÀ\u0081}Ë¿²\u008b/¼Ì<l\u0002\u00ad·\t¤\u001b\u001døsæÞËÕ\u0002\u001b\u00037\u0097ÔQUR£\u008cþÖÉÅõ\u008eWVî6÷¡\u009aNÑA\rAÏ¸Å3\u001e|ÿøÞX42%\u001fñ²\u0013\u000bÉÈL¹@\u0095îÂ`8i\u0002\u001a\".Mí\rz¡x1,8PÊÛÝ\u000bNuhÍ(÷\u0091É\n\\.\u0080\u009f\u007fÂi\u0011\u0081uP»Ü¯×Ê¸\u009c\u008d`wü+_²Æ\u0002®\u000b¾!øB\u0014\u0084ä\u009f*CTKsñÌ\u008d¶áð\b\u009dô\u009ck.â¯\u007f£\u0000±àêM¼ãî=ë\u0007\u0014»ëOdp$~\u0001\u0087\u000b\u0010\\,ÄÇ\u0086ý©\u0082!7\u008a\u0097ä! Zé8Ñrè&ÝÂK@PS\u008e\u0001D(L&>jÿÓä¹¶cõ\u0002Q¤#\u001e\\W\u0088\u0014g÷³¾^í\u001bzH\u0081\u0082Bç\u0098Jd\u0003UµÂïS\u008dT\u000bµýç¥\u0012½\u009e»\u0092¯fÜ;Ç´è¤´\u000fY¥\u008dþKÍ~&\u0013¼8Cf¹}B½Q?\u009f-Ò¼®\u00adKô\u001eï¸aÆAÖII²qG_îâr7ïødÙ1\u009aèb~#±Eß/\u0096\u001f%g\u008a8¡\u0089\u0006\u0014\u00adÅ\u001aEþ¦<á\u0088F\nd\u0005[Æ\u000f\u001a\u0093;)é(\u0081"
         .length();
      char var5 = 128;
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

   private static InterruptedException a(InterruptedException var0) {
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

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 20502;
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
            throw new RuntimeException("org/rusherhack/client/impl/C_279F78", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/C_279F78" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (f[var4] != null) {
         return var4;
      } else {
         Object var5 = e[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 28;
               case 1 -> 46;
               case 2 -> 37;
               case 3 -> 6;
               case 4 -> 25;
               case 5 -> 48;
               case 6 -> 61;
               case 7 -> 60;
               case 8 -> 10;
               case 9 -> 39;
               case 10 -> 33;
               case 11 -> 45;
               case 12 -> 17;
               case 13 -> 27;
               case 14 -> 43;
               case 15 -> 38;
               case 16 -> 51;
               case 17 -> 55;
               case 18 -> 7;
               case 19 -> 1;
               case 20 -> 36;
               case 21 -> 22;
               case 22 -> 12;
               case 23 -> 57;
               case 24 -> 9;
               case 25 -> 35;
               case 26 -> 30;
               case 27 -> 11;
               case 28 -> 31;
               case 29 -> 32;
               case 30 -> 49;
               case 31 -> 40;
               case 32 -> 5;
               case 33 -> 3;
               case 34 -> 8;
               case 35 -> 62;
               case 36 -> 19;
               case 37 -> 18;
               case 38 -> 63;
               case 39 -> 59;
               case 40 -> 15;
               case 41 -> 53;
               case 42 -> 41;
               case 43 -> 34;
               case 44 -> 44;
               case 45 -> 29;
               case 46 -> 14;
               case 47 -> 47;
               case 48 -> 16;
               case 49 -> 4;
               case 50 -> 0;
               case 51 -> 2;
               case 52 -> 56;
               case 53 -> 42;
               case 54 -> 50;
               case 55 -> 58;
               case 56 -> 23;
               case 57 -> 20;
               case 58 -> 24;
               case 59 -> 13;
               case 60 -> 54;
               case 61 -> 21;
               case 62 -> 26;
               default -> 52;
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

            f[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      e[0] = "\u0002B\u0010wJw\u0002B\u0007+Fx\u0018\t\u00075Fm\u001fxQk\u0013*";
      e[1] = "<=+x1R<=<$=]&v<:=H!\u0007mcj\n";
      e[2] = "\"n&\u0012A|>t$N[h.wo__`(r5\u0012Zd=poΦ";
      e[3] = boolean.class;
      f[3] = "java/lang/Boolean";
      e[4] = " }4\u0006}\u007f+r%I\u001a}>y0\u0015&c>y&\"+p/l6\u000e<}";
      e[5] = "xW\n\u0015t1f_\u0010Z9+|U\t\u0006(!|BR2/0gD\u0019";
      e[6] = "CejM+THj{\u0002JZCa\u007fX";
      e[7] = "@){fr\u001bK&j)\u000f\u0003X!c`";
      e[8] = "x<Wo\u00139x<@3\u001f6bw@-\u001f#e\u0006\u0016sK`";
      e[9] = "\u0017\u001fZ_Tf\u001c\u0010K\u00108e\u0012\u0012I_\u0014";
      e[10] = "Pw1TVCLm3\bLW\\nx\u0019H_Zk\"TM[Oix»";
      e[11] = "\u001ak+\u000f-Q\u001ak<S!^\u0000 <M!K\u0007Ql\u0010p";
      e[12] = "#0JlK}#0]0Gr9{].Gg>\n\nq\u0011";
      e[13] = void.class;
      f[13] = "java/lang/Void";
      e[14] = "RCG>O+NYEbU?^Z\u000esQ7X_T>\\.T\u001fg|R<\\]S";
      e[15] = "*f;nQ06|92K$&\u007fr#O, z(nJ(5xrΓ";
      e[16] = "I$\u001f\"+9U>\u001d~1-E=Vo5%C8\f\"8<Ox\u0019o:)U%\u0017~*bA#\u0011\"\u0010\u0001O.\u0011b\u001d%U5\u0017b7)E\"\u001dh\n/T3\u001db";
      e[17] = "\u0002H;?T\u0005\u001eR9cN\u0011\u000eQrrJ\u0019\bT(?G\u0000\u0004\u0014)x\b5\u0001_1tH\u0004/[/t";
      e[18] = "L\u0015Rg+>\u0019^H\n! \u001fK_]u\u007fL\u0015\u000e\nv}\u001fTNc#&\u0017\u0011";
      e[19] = "I\u0018\u0013\u0006dS\u0011\u000b]H\u0004ApY\f\u00009K\u0010\u000b\u0019T:(K\f[\u0004gH\u0019\u0019\u000f\u0007\u0004";
      e[20] = "\nE/^V\u0001RVa\u00106ζ3\u0004<_]\b\u0003Z:Q\\";
      e[21] = "-\u000f\u000bx*8u\u001cE6J³\u0014O\u0010>!%,E\u0004./";
      e[22] = "G=Os,n\u0019;Ar^1\u0011#q$3`\u0010.\u001av41\u0005_";
      e[23] = "x~wEnk-%\u007f\u0000\u0013g,>zY\u007fU}y&\u0001+\u0002||c_r2+.eN\u0013?8.+R~3p>'>";
      e[24] = "\u0005_{u,5CQpaJ2\\_rg#>eQrw'X\u0001Roa,`\u000bF\u007foJ";
      e[25] = "\u000bR!\u0007h\bQWs\u0012\u0013ҙ4\n\"\u000fr\u000e\u0004]p\tco\t\te\u0017r_^[c\u0006\u0013";
      e[26] = "_}\u0000B\u000e<\u0001{\u000eC|m\u001fSYO\u0011\f^uGB\u001a4TaWL|";
      e[27] = "eW>=STdC!2oI7V<<\u0003{c\u0017ddo\u001c#Qe WF!Wg[^\u0013`I#c\u0014@bH\\";
      e[28] = "5I3Ai-mZ}\u000f\t8m^&\u0012^l6\frC\to0^9\u0003`:kV|";
      e[29] = "1)P?y_g.O`\u000b\u00003\u0010\u000b,i\u0003dh\n8v\f";
      e[30] = "\u0017\u0019<9$V\u0011\u000e!#UŹ~D'8>\u000eFN3(0h";
      e[31] = ",x\u001dTq;-yGW\u000f/+c{\u0005u- c#\\v;\u007fd\u001b\u0006t=}\u001f";
      e[32] = "\u0001z|s\u0004Z\u0006ls54\u001ck8!wUQ[osqD0V;foU\u0000\u0001i`~4";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4]);
            e[var4] = var5;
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = f[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               e[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     e[var4] = var13;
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
               var12 = b(446235925253066L, 0L);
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = f[var4];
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
               e[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(446235925253066L, 0L);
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
                     e[var4] = var19;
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
               var23 = b(446235925253066L, 0L);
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
         if (var8 != 192 && var8 != 'H' && var8 != 251 && var8 != 't') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 's') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 203) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 192) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'H') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 251) {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_279F78" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
