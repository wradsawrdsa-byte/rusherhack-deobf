package org.rusherhack.client.impl;

import com.mojang.authlib.GameProfile;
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
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_320;
import org.rusherhack.client.C_D4316F;
import org.rusherhack.core.logging.Logger;
import org.rusherhack.local.LocalAccess;

public final class C_338860 {
   private final C_15D8DB ć;
   public static final boolean ε;
   private final ExecutorService հ;
   private static final long a = C_D10D50.a(-5645656923400358890L, -2657644782968188706L, MethodHandles.lookup().lookupClass()).a(145202944765041L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[109];
   private static final String[] f = new String[109];

   private class_320 ь(C_089153 var1) {
      long var2 = a ^ 104229099870055L;
      C_089153 var10000 = var1;
      long var10002 = -1465403077480320908L;
      String var6 = var1.Ǉ;

      try {
         long var14 = -1459645156049612977L;
         var14 = -1461768258352098364L;
         if (var10000.ѕ.isEmpty()) {
            long var12 = -1463035708268932465L;
            short var27 = 9185;
            long var34 = 5430991277687283150L ^ var2;
            String var20 = "Logged in with offline account: " + var6;
            var10002 = -1463312187426316982L;
            C_D4316F.Ԥ.info(var20);
            long var38 = -1462818341582699451L;
            UUID var35 = b<"Í">(var6.getBytes(), -1465239328808550739L, var2);
            long var41 = -1465126713095184339L;
            Optional var42 = Optional.empty();
            long var43 = -1465126713095184339L;
            return new class_320(var6, var35, "", var42, Optional.empty());
         }
      } catch (class_151 var5) {
         long var10001 = -1465711101797673415L;
         throw a((Throwable)var5);
      }

      C_E50EBB var7;
      C_E50EBB var9 = var7 = new C_E50EBB();
      long var10003 = -1462178936548041935L;
      var9.Ò(var1);
      long var16 = -1462952519762171019L;
      var9.Ҋ();
      long var10 = -1463035708268932465L;
      Logger var11 = C_D4316F.Ԥ;
      var10002 = -1459822837256482189L;
      GameProfile var17 = var7.Ǭ();
      var10002 = -1463133156630347845L;
      String var18 = var17.name();
      short var23 = 23920;
      var10003 = 2016917946012230492L ^ var2;
      String var19 = "Logged in with Microsoft: " + var18;
      var10002 = -1463312187426316982L;
      var11.info(var19);
      var10003 = -1459822837256482189L;
      GameProfile var25 = var7.Ǭ();
      var10003 = -1463133156630347845L;
      String var26 = var25.name();
      long var10004 = -1459822837256482189L;
      GameProfile var32 = var7.Ǭ();
      var10004 = -1462582386505797808L;
      UUID var33 = var32.id();
      long var10005 = -1465642070812529108L;
      String var37 = var7.Ư();
      var10005 = -1465126713095184339L;
      Optional var40 = Optional.empty();
      long var10006 = -1465126713095184339L;
      return new class_320(var26, var33, var37, var40, Optional.empty());
   }

   public boolean ʇ(C_089153 var1) {
      return false;
   }

   public List<C_089153> ҿ() {
      long var1 = a ^ 36997055477037L;
      long var10001 = -8503669361503871926L;
      var10001 = -8505317928083754683L;
      return this.ć.ɖ();
   }

   public void ѫ(C_089153 var1) {
      long var2 = a ^ 73598690963360L;
      long var10001 = 6012734944235587271L;
      var10001 = 6015235968813214664L;
      List var6 = this.ć.ɖ();
      long var10002 = 6012482287763206724L;
      var6.remove(var1);
      var10001 = 6012694145389420565L;
      var10002 = 6013334592011018483L;
      C_34358E.ƈ.ʱ();
   }

   public void ͽ(C_089153 var1) {
      long var2 = a ^ 34511075470950L;
      long var10001 = 1348787406803683073L;
      long var10002 = 1344371931331896248L;
      this.ć.ý(var1);
      long var6 = 1348613566805156307L;
      var10001 = 1348258956573860149L;
      C_34358E.ƈ.ʱ();
   }

   public Future<Boolean> Ĩ(C_089153 var1) {
      long var2 = a ^ 133284974097139L;
      long var10001 = 1019911758160567491L;
      ExecutorService var6 = this.հ;
      Callable var7 = () -> {
         long var2x = a ^ 117381768851483L;
         long var10002x = 5534582314069936272L;
         boolean var6x = this.ʇ(var1);
         long var10001x = 5533109414595522965L;
         return var6x;
      };
      long var10002 = 1026149504601618460L;
      return var6.submit(var7);
   }

   static {
      long var9 = a ^ 118763118141730L;
      a();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var9 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)((int)(var9 << var1 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[9];
      int var5 = 0;
      String var4 = "Ü²[\u008aJéÊ§\u009eâ'&ù<)tÌv\u0017OTY0\u009e\u0090\u0094oUª«çQ\u0092º\u0004ß9×é\u0017^¨õÙ\u001d!\u009b6IBq\t]|Ô  \u0086Æ\u0089¢Îy°\u000f×B°üGS¸¿ë\u0082³\u0000bï*³\u009c4GÔ\u0019\u0015ê± ÑU\u001eËu.1!Êó\u0096jÕÍ\u0006¼\u0080×~\u0095\u009aWe2\u0087\u001b)\u0088G.aR@Î\u0084\u0091\u0080ö7Sy)\r\u0018×5\u0017.\u008f4È\u0012Ë \u008c×è \b<]J¿AM_$û¸zBkÿýë\u008b ßZµ¦òNÕ\u000fNáFÅ\u00073Ç\u0098\u007fæ\"\n0]J\u009aO\u001eÎ\u0002ùQJ\u0097\u009d¯ÔÀ¬ÉFóÆLÓJ`>\u001a<ó&/@×¶RÈeF2{_©³SV3ÿu|\u0010Ý\u0000aÔ6~ q8\u0090¢´5p£©0°ìè%jê\u0090Y\u0000\u008a¼\u0096þçþ\u0019ßA\u0012ùF|\u009f\u001aw1[ÛÜ\u0097{º,ödØ\u0080¤Øæ\u0015S,eÚuöÁ";
      int var6 = "Ü²[\u008aJéÊ§\u009eâ'&ù<)tÌv\u0017OTY0\u009e\u0090\u0094oUª«çQ\u0092º\u0004ß9×é\u0017^¨õÙ\u001d!\u009b6IBq\t]|Ô  \u0086Æ\u0089¢Îy°\u000f×B°üGS¸¿ë\u0082³\u0000bï*³\u009c4GÔ\u0019\u0015ê± ÑU\u001eËu.1!Êó\u0096jÕÍ\u0006¼\u0080×~\u0095\u009aWe2\u0087\u001b)\u0088G.aR@Î\u0084\u0091\u0080ö7Sy)\r\u0018×5\u0017.\u008f4È\u0012Ë \u008c×è \b<]J¿AM_$û¸zBkÿýë\u008b ßZµ¦òNÕ\u000fNáFÅ\u00073Ç\u0098\u007fæ\"\n0]J\u009aO\u001eÎ\u0002ùQJ\u0097\u009d¯ÔÀ¬ÉFóÆLÓJ`>\u001a<ó&/@×¶RÈeF2{_©³SV3ÿu|\u0010Ý\u0000aÔ6~ q8\u0090¢´5p£©0°ìè%jê\u0090Y\u0000\u008a¼\u0096þçþ\u0019ßA\u0012ùF|\u009f\u001aw1[ÛÜ\u0097{º,ödØ\u0080¤Øæ\u0015S,eÚuöÁ"
         .length();
      char var3 = '8';
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var4.substring(++var12, var12 + var3);
         short var10001 = -1;

         while (true) {
            byte[] var8 = var0.doFinal(var13.getBytes("ISO-8859-1"));
            String var28 = a(var8).intern();
            switch (var10001) {
               case 0:
                  var7[var5++] = var28;
                  if ((var12 += var3) >= var6) {
                     b = var7;
                     c = new String[9];
                     short var15 = 17604;
                     long var21 = 2839729211551861929L ^ var9;
                     long var22 = -2455542195127864166L;
                     String var16 = "rusherhack.debug.altmanager";
                     var10001 = 1210;
                     long var31 = 6981450561079413979L ^ var9;
                     long var32 = -2451308356015492987L;
                     String var24 = "t[~Iw";
                     long var33 = -2451686508911008677L;
                     String var17 = System.getProperty(var16, var24);
                     var10001 = 31562;
                     long var34 = 484665085899272998L ^ var9;
                     long var35 = -2455542195127864166L;
                     String var26 = "true";
                     long var36 = -2453299214327619511L;
                     ε = var17.equalsIgnoreCase(var26);
                     return;
                  }

                  var3 = var4.charAt(var12);
                  break;
               default:
                  var7[var5++] = var28;
                  if ((var12 += var3) < var6) {
                     var3 = var4.charAt(var12);
                     continue label27;
                  }

                  var4 = "6ê\u008a\u0019o¹\u00890Ä÷¶`ö¿µ\u001a\u007f\u001b\u0000\u0090lÊ\"Ê&ù+\u0011)Ú\u0002£f¬è½Q©'LªÚàÇ)\u0087¶\u009fCàÔÔk9,Önï\u0019)\\â\u008aÜ\u0010\u0003\u009cbWj\u0016¤\u0087Ø'\u0007&\u0091 Cæ";
                  var6 = "6ê\u008a\u0019o¹\u00890Ä÷¶`ö¿µ\u001a\u007f\u001b\u0000\u0090lÊ\"Ê&ù+\u0011)Ú\u0002£f¬è½Q©'LªÚàÇ)\u0087¶\u009fCàÔÔk9,Önï\u0019)\\â\u008aÜ\u0010\u0003\u009cbWj\u0016¤\u0087Ø'\u0007&\u0091 Cæ"
                     .length();
                  var3 = '@';
                  var12 = -1;
            }

            var13 = var4.substring(++var12, var12 + var3);
            var10001 = 0;
         }
      }
   }

   public C_338860() {
      long var1 = a ^ 60742099757953L;
      super();
      this.ć = new C_15D8DB();
      long var10001 = -7540574382379091335L;
      this.հ = Executors.newSingleThreadExecutor();
      long var10000 = -7543080327843719935L;
      var10001 = -7541332457488497735L;
      C_75C6FC var3 = C_D4316F.π.ʬ();
      long var10003 = -7543261792014810394L;
      var10003 = -7543261792014810394L;
      var10003 = -7540983835698303791L;
      var3.registerConfig(this.ć, this.ć);
   }

   private static Throwable a(Throwable var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 21896;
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
            throw new RuntimeException("org/rusherhack/client/impl/C_338860", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/C_338860" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 50;
               case 1 -> 59;
               case 2 -> 52;
               case 3 -> 36;
               case 4 -> 1;
               case 5 -> 61;
               case 6 -> 18;
               case 7 -> 20;
               case 8 -> 42;
               case 9 -> 0;
               case 10 -> 29;
               case 11 -> 25;
               case 12 -> 35;
               case 13 -> 24;
               case 14 -> 55;
               case 15 -> 28;
               case 16 -> 54;
               case 17 -> 10;
               case 18 -> 21;
               case 19 -> 43;
               case 20 -> 30;
               case 21 -> 37;
               case 22 -> 38;
               case 23 -> 57;
               case 24 -> 39;
               case 25 -> 17;
               case 26 -> 40;
               case 27 -> 53;
               case 28 -> 22;
               case 29 -> 23;
               case 30 -> 44;
               case 31 -> 33;
               case 32 -> 5;
               case 33 -> 31;
               case 34 -> 26;
               case 35 -> 62;
               case 36 -> 2;
               case 37 -> 13;
               case 38 -> 34;
               case 39 -> 56;
               case 40 -> 60;
               case 41 -> 16;
               case 42 -> 3;
               case 43 -> 12;
               case 44 -> 49;
               case 45 -> 8;
               case 46 -> 19;
               case 47 -> 51;
               case 48 -> 27;
               case 49 -> 46;
               case 50 -> 48;
               case 51 -> 47;
               case 52 -> 6;
               case 53 -> 14;
               case 54 -> 15;
               case 55 -> 32;
               case 56 -> 7;
               case 57 -> 58;
               case 58 -> 63;
               case 59 -> 11;
               case 60 -> 4;
               case 61 -> 41;
               case 62 -> 9;
               default -> 45;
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
      e[0] = "\n?\u001d#~\u0000\u0016%\u001f\u007fd\u0014\u0006&Tn`\u001c\u0000#\u000e#e\u0018\u0015!Tʍ";
      e[1] = "\fKphL\u0005\u0012Cj'.\u0019\u0015^";
      e[2] = "|Y\u00125\u0016@`C\u0010i\fTp@[x\b\\vE\u00015\rXcG[ǃ";
      e[3] = "\u001ftu\t:7\u0003nwU #\u0013m<D$+\u0015hf\t!/\u0000j<Ҳ";
      e[4] = "\u001e\u001f\u0015!XD\u0015\u0010\u0004n%Q\u0007\n\u0006-";
      e[5] = "\u007f( V\"rt'1\u0019_jg 8P";
      e[6] = "|\n\u0004\u0004\u000eh`\u0010\u0006X\u0014|p\u0013MI\u0010tv\u0016\u0017\u0004\u001dmzV\u0016^\u0015q`V\fH\u0016xp\f\u0010\u0004,qr\u0001\u0006X5sc\r\u0017";
      e[7] = boolean.class;
      f[7] = "java/lang/Boolean";
      e[8] = "y]\u000eg`EeG\f;zQuDG*}Bs\u0001\n&\u007f]wA\rgwHuJ\u0019={_x\\G\n}]{N\u0007-WHuJ\u0019={_x";
      e[9] = "\u0007ke^`E\u0007kr\u0002lJ\u001d r\u001cl_\u001aQ\"A=";
      e[10] = "Wuv$o&Wuaxc)M>afc<JO182";
      e[11] = "w$\f\u0002\u000fDk>\u000e^\u0015P{=EO\u0011X}8\u001f\u0002\u0014\\h:Eѐ";
      e[12] = "\u0018B_8'I\u0013MNw]M\u0000L^8kI\u0017";
      e[13] = "w\u0016s6E\u0016k\fqj_\u0002{\u000f:{[\n}\n`6Ѩ";
      e[14] = "\u0001 &omU\u001d:$3wA\r9o\"sI\u000b<5ovM\u001e>oº";
      e[15] = "\u0012w\n\u0007\ri\u000em\b[\u0017}\u001enCJ\u0010n\u0018+\u0001F\u0018{\u0014k\n\u00073s\u001ab\b[";
      e[16] = "M!WtoDQ;U(uPA8\u001e9qXG=Dt|AK}Q9~TQ _(n\u001fA?Y?sE\f\u001a}3eXL\u001eY4xRP2V.";
      e[17] = "+BOQ.k+BX\r\"d1\tX\u0013\"q6x\u000eJq2";
      e[18] = void.class;
      f[18] = "java/lang/Void";
      e[19] = "a\\\tD~)}F\u000b\u0018d=mE@\tc.k\u0000\u001d\u000fx(g@\tD_9zZ\u0007\u0004k";
      e[20] = "$k#},z+~{Lp{6s";
      e[21] = "+`<\u007f$\n7z>#>\u001e'yu2:\u0016!|/\u007f?\u00124~u:";
      e[22] = ",Ph?K(%^kv\b&:Km}O%aRl\u007fC$=^ce\b\u0012<ZwPV.\u001cZwgO$*";
      e[23] = "\u0004\u001fBfEr\u0001Prn\u0007~";
      e[24] = "dP.](\u000bm^-\u0014k\u0005rK+\u001f,\u0006)F$\u0014!\u0016fL*\u001fk=`X'\u0001$\u0017nS\u0002\u00061\fbQ7\u001a&\u0005sV,\u001d\u0016\u0001uI*\u0010 ";
      e[25] = "\r%T<\u000b\u0003\r%C`\u0007\f\u0017nC~\u0007\u0019\u0010\u001f\u0015&T";
      e[26] = "$\u001e\u0015x\n\f:\u0016\u000f7`\u0018:\u001a";
      e[27] = "c+w\u0018f&\u007f1uD|2o2>U{!iw|Ys4e7w\u0018]\u001fc>";
      e[28] = "B>_\u0003{{7\u001eT\fj4V\u0010_\u0007nn\"";
      e[29] = "X^r\\-.DDp\u00007:TG;\u001132RBa\\>+^\u0002v\u001d1=^K;105QEr\u0007-:CEz\u001c";
      e[30] = "lO|B?\u0016pU~\u001e%\u0002`V5\u000f!\nfSoB$\u000esQ5Ķ";
      e[31] = "%P{~\tD%Pl\"\u0005K?\u001bl<\u0005^8j8eS\u0019";
      e[32] = "\u0017\u000eV=t\u0003\u0014\u0000\u000e:3\u0001\u0018Ap=.\u0005";
      e[33] = "IX\f\u000f$\u0004IX\u001bS(\u000bS\u0013\u001bM(\u001eTbO\u0014\u007fT";
      e[34] = "8]u\u0006yV8]bZuY\"\u0016bDuL%g6\u0010!\f";
      e[35] = "90f-%kL\u0010m\"4$-\u001ef)0~Y";
      e[36] = "\n\u0016\u001c>62\u0014\u001e\u0006qM\u0012)3";
      e[37] = "5\nvB\u001d\u0014)\u0010t\u001e\u0007\u00009\u0013?\u000f\u0003\b?\u0016eB\u000e\u00113VV\u0000\u0000\u0003;\u0014b";
      e[38] = "\u0004{\u0007~S/\u0018a\u0005\"I;\bbN3N(\u000e'\u00135S3\ne\t*Dt!z\u000f>r?\u0019`\u0001<H \nk\f5";
      e[39] = "\tq6\u0007g(\u0002~'H\u0006&\tu#\u0012";
      e[40] = "\u0000As.51\u001eIiax+\u0004Cp=i!\u0004T+\nc!\tUq i7";
      e[41] = ",B;\u0013\u007f\u00162J!\\2\f(@8\u0000#\u0006(Wc7)\u0006%V9\u001d#0#Q;\u001b2\u0006";
      e[42] = "\\\u000b\u00040j\b@\u0011\u0006lp\u001cP\u0012M}w\u000fVW\u0010{j\u0014R\u0015\nd}Sz*\u0006lq\u001c_\u0010\u0019\u007fz\u0011V";
      e[43] = "#ZFb+5=R\\-f/'XEqw%'O\u001e@d,%ZRo`";
      e[44] = "k\f\u0019]E(u\u0004\u0003\u0012\b2o\u000e\u001aN\u00198o\u0019Az\u001e)t\u001f\n";
      e[45] = "/d_/f>&j\\f%09\u007fZmb3bLSln\u0001>dThg4";
      e[46] = "\u00037";
      e[47] = "}'\u00198I\u0018c/\u0003w(\u001dc/\u00007\u0006\u0001";
      e[48] = "\u001c}";
      e[49] = "R\u0013\u000fcB\u000bY\u001c\u001e,.\bW\u001e\u001cc\u0002";
      e[50] = "s\t\u001c\f\u000f\u001ewKN\u0001aǉ\u001eMUV\bS$\u0010RY^n";
      e[51] = "CGyS\u0001kCL?\u000fdoz\u0011k\u0012\u0019w\u001fNa\u000b\u0018\u0006JLy\u0010\u0015c\u0015F`\u0011d";
      e[52] = "H\n\u0001jH\u0016K\b@\u0000Ãq\r\u001f@oW\u001aM\rGk6\u001a\u0005\u0001@kHA\u001dA\u0005\u0000";
      e[53] = "W]\u0001^\u0006b\u0010\\Y\u00059~k\u0005E\u0004PoQXB\u000b\u0006RPF\r]\u0004h\rA\u0002\u000b9";
      e[54] = "deTZplji\u0016B\u000eǘ[,\u001c\tg*aq\u001b\u00061";
      e[55] = "mP{\u00066f)H4GD\u007fkZ.Z8\u0004jN/V;ez\u000f-\u0001DygB+K;;\u007f\b.;";
      e[56] = "_fa#O9D:5a~;N:gB#\u001ck\u0011px\u001b\u0017V#gd~-[6us\u0015>\u001c94\u001f\u0006dLc;{\u001d8\u0018!\n";
      e[57] = ",u\u0001\n<*}pF\u0011]1+4\"\u000e4;+2!\r6+/,?\u0003;#)%\u0000j6z73\n\u001a3t9!z\u0001,:\u007f#\u0004Z4z:H";
      e[58] = "q\u001c(\nhee\u001e;\u0004\u0007ddY9\u001c\u0007y<L\"\u0002km>_,m";
      e[59] = "OK\u000e\u0016\u000fmO\u0015\u000bLbǵ#\u0015\u0013\u001a\\\u007fO\u0012\u0016\u0011\u0018\u0011HY\u0003O\to\u0013AC\nb";
      e[60] = "7\u0002\u0012VP43@@[>ԽZ@CP\u0000*6GF[DD";
      e[61] = "6r9<F\u000bgw~''\u001013\u001f'J\u0011\u00157#\u0007J\u0011\".)1'\u00050+?.B\u0011<\u007f&\\L\u001a,v)\"\u0017\u0002l3B";
      e[62] = "y'I_60#-\r\u0001\rc&-\u0015\\Z4yqN0b7>#\u0017Oti9=";
      e[63] = "4}Hd+\u0015ex\u000f\u007fJ\u00148>Tg'>$-Zx'(%-IM2\u0014\u0005-Iz+\u001e3@S94\u0017o8Hd&\u0007^ I=+\bb?\u000f}(u0,Wy8\u0010$ \u0003`J";
      e[64] = " @\u0007VM)l\u0006[\\ 8xG\u000fwG%\u007fX\r<C:|]\u000eUD|,Kb\u0001@//W\u000e\u0006E$k9";
      e[65] = "2)HY4\u0005nn\u0004\u000e\u000eʗV(\f\u0007g\u0003lu\u000b\b1>=b\u0004\u000ee@fzDK\u000e";
      e[66] = ",1+|\u0018\u0019}4lgy\u0002+p\nq\u0001\u001e<p1z\u00162!j,q\t\u0005Fh.w\u0002G6knq\u0017y-} %\u0012\u0007ve``y";
      e[67] = "\u0004dwMuCX#;\u001aOˁ`5:Sv\u0013\u001en\"\u00133x";
      e[68] = "1?T\r\"\u00005}\u0006\u0000Lª\\\u007f\u0017W/\u000e'q\u001b\u00157p71\u0015^'\u000el)U\u001bL";
      e[69] = "5~\u0002\u0004M:5 \u0007^ ΝY \u001f\b\u001e(5'\u001a\u0003ZF";
      e[70] = "K\u0015<mRr]K;s4qCw,rT\rAO/c_qDT(?4";
      e[71] = "_D\b\u0017hGN\u001f\u0006\u001dR[GD\u001cK\u0015K.\u001d\u0001JlKB\u001a\u0004A(%_D\b\u0017hGN\u001f\u0006\u001dR";
      e[72] = "*,rRfWvk>\u0005\\ǬNrt\u00002Vu.3Le";
      e[73] = "63=xw$>|od\r:=r3aa\bl2n63_63=xw$>|od\r";
      e[74] = "\u0002L\u0002kUb_K\r=h9ByWz\u0014)9\tRnV6U\u000eWe\u0012X";
      e[75] = "F>\u0007<\u0013\u0012F5A`vŰ\u007fb\u0019p\u0004\u0018\u0013>\u0007r\n";
      e[76] = "l5-CY\u001212\"\u0015dF07xC\u0018(l5-CY\u001212\"\u0015dO/ub\u0012[S27a*_Pg$ \u0010\u0002Whr\u001d";
      e[77] = "e\u0016ly\u0003=6\u0014k$z*7So~\u0016\u0018f\u00130 EO\"\u0016d%K+9J0gz";
      e[78] = "\f{\u0010OBQ\u0001uN\u0003\u007f϶=.HBN\u0003R#F\u001c\u0002";
      e[79] = "QfRj\\b\f;\u00053;j\u0005=[tV\u0010\u0012bW;[i\u000e4^x;-\b4\u0002dW*\r?F\n";
      e[80] = "g)J\rO%8#S\f>/:8p\u001dE;>+Xp\u00058g-\bJX?h{5";
      e[81] = "*2Ay<lp8\u0005'\u00074y)\u0019qk\u0006-hE&\u0007n-6\u0019ou=/1D\u0016";
      e[82] = "(\u0018Y\n+u&\u0014\u001b\u0012UЙ\u0017Q\u0011Y<3-\f\u0016Vj";
      e[83] = "k0\u0014\u000b\u0016\u0005k;RWsЬRi\u0019\u0005\u0010\u0016)g\u0015G\bhmo\bU\n\u001a>m\u000f\bs";
      e[84] = "P3O\u001f)vAsRKK-_$Otp4\t#\u0015N-3\u0006u(\u001f:<\u0000!VD\"|EJ";
      e[85] = "_RH<Q#\u0002UGjlt\u001dW\u00111\u0017X\u000bL\u001f/\u0001R\rQ\u0015UWaTCEo\nf[\u0015xh\fuZD\u0014o\t~\u001e*";
      e[86] = "A\u0002:K\u001eS[WdMb\u000fV\t1sY\u0011\u000f\u0005aI\u0004\u0016\u0000S\\";
      e[87] = "K1oE;\u0007F?1\t\u0006ˌzd*\u0011l\u0005\u0010(lMfh";
      e[88] = "P}nbGL]s0.zԏap+4\u0011A[ak)E";
      e[89] = "k+\fr\u0016e1!H,-=80TzA\u000flp\u0004\"-5ovP,@:5.L\u001d";
      e[90] = "\u0006J\u00000\u000bC\u0006AFlnʡ?\u0013\r>\rPD\u001d\u0001|\u0015.\u0002L\u00130\u0000B\u0005I\u0018tn";
      e[91] = "X?i\u001a$j\\};\u0017JҘ5+)\u0000sqKp1@6\u001a";
      e[92] = "\\uV `>\\~\u0010|\u0005ԫehI.8!\u0007,Qay";
      e[93] = "+\u0014\u0016K\r\bv\u0013\u0019\u001d0]}\u0010lSL_klV^YM|\u0007E\u0019V\f\u0010";
      e[94] = "6? $\u0002S,j~\"~\b$Q>%\u0015Uy5%yA\u0017H";
      e[95] = "A5LR66O9\u000eJHӟ~&M_3?\u001a$\u0016Rv";
      e[96] = ")l=ovk+g<4Oj1&7,O<3l9kua4coV(\u007fs#hi4b1 P=>wr7.f&77\\";
      e[97] = "[\u00014\u0019'BQ\u0011f\u0013LKM\u0017V\u0019*BD\u0005Q\u00186@I\u0004@\b!F]\u0014j\u0002LV@X0\n.\u0012X\u0017qx";
      e[98] = "\"*y\bnZ\"v#XQGto\u001e\u00186Pti:\u0013Q\u0013a#/_kNf,ybjP)z{X7W&,FY)\u0018p.|\u0004.\u0017&\u0013";
      e[99] = "H0@\u000e7B\u00195\u0007\u0015VYOqf\u0015;X\"2\u0002\r6[Pa\u0000\nk\"I|KW=\\\u0012d\u000b\u0012V";
      e[100] = "dZY,\u0006EgX\u0018FȦ\"a\u001fO&\u001fP<B\u0018\u007fx";
      e[101] = "\u0007_Ua<GVZ\u0012z]\\\u0000\u001ev{:I\f\u0006CB0V5\u000bO{\u0018N\u000b\u000bAl''\u000b\u0018Ch0B\r\u001aPe]L\u001c\u0012\u0017j#\u0017\u0004RR\u0001";
      e[102] = "\u001f!3\u001a_jL#4G&}Md0\u001dJO\u0019&oD&#X(9G\u001c~_'oz";
      e[103] = "\u001e\u0000in\"P\u001aB;cLǄs\u00016bt\\I\u001bc<r ";
      e[104] = "U\u0001lUZ=[\r.M$ЛjH$\u0006M{P\u0015#\t\u001b";
      e[105] = "7,o\n\u0007Yo%}\u0010;\u0019\nty]R\b0)~R\u00045171\u0004\u0006\u000fl0>R;";
      e[106] = "\t\u001c&t\"Y\u001a\u0014\"aC\u0004\u001ad\u007fl{\u000eJY%f?P";
      e[107] = "mw=57\u000bn7; \t\u001edu6)e,55k\u007f8{o480s\u0000g{j,\t\u0015em+<l\u0001i92Nm\u0005brh>nEdgV";
      e[108] = "In\u0007\"Y:\u0005([(4*\u0015x\u00033H=\u0002\\\u0005.Z1\u0017\u0017\u00011Y4\u0014~\u0006w\t\"xk\u0006*Oi\u0016-\u00199\rP\u0013f\u0012q_.H~R44";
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
               var12 = b(2748722083557983L, 0L);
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
               var23 = b(2748722083557983L, 0L);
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
               var23 = b(2748722083557983L, 0L);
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
         if (var8 != 244 && var8 != 246 && var8 != 253 && var8 != 'h') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'I') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 205) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 244) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 246) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 253) {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_338860" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
