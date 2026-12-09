package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.C_D4316F;
import org.rusherhack.client.api.events.internal.EventRusherHack$PostInit;
import org.rusherhack.client.api.feature.window.ResizeableWindow;
import org.rusherhack.client.api.render.graphic.VectorGraphic;
import org.rusherhack.client.api.ui.window.view.TabbedView;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.client.api.utils.objects.PlayerRelation;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.logging.Logger;
import org.rusherhack.local.LocalAccess;

public final class C_E7E43C extends ResizeableWindow {
   private final C_BB05DF у;
   private final List<C_EEE3A1> ɤ;
   private final C_BB05DF ȱ;
   private final TabbedView Λ;
   private final List<C_EEE3A1> Ь;
   public static C_E7E43C Ҡ;
   private static final long c = C_D10D50.a(8870229020269179550L, -6481507096875264452L, MethodHandles.lookup().lookupClass()).a(243966670390184L);
   private static final String[] e;
   private static final String[] p;
   private static final Map q = new HashMap(13);
   private static final long[] r;
   private static final Integer[] s;
   private static final Map t;
   private static final Object[] u = new Object[53];
   private static final String[] D = new String[53];

   public C_E7E43C() {
      long var1 = c ^ 2288741264949L;
      C_E7E43C var3 = this;
      short var10003 = 2822;
      long var10004 = 7455432528599515249L ^ var1;
      super(C_86EDD6.p("Relations"), 300.0, 310.0, 150.0, 100.0);
      this.Ь = new ArrayList<>();
      this.ɤ = new ArrayList<>();
      long var10001 = -5944778523528622614L;
      Ҡ = this;

      C_E7E43C var6;
      label13: {
         try {
            var10003 = 22540;
            var10004 = 4267335208863945592L ^ var1;
            var10004 = -5948293150774683714L;
            String var17 = "rusherhack/graphics/windows/relations_window.svg";
            int var23 = e<"n">(23526, 4822856625118041446L ^ var1);
            boolean var31 = true;
            int var10005 = e<"n">(14341, 1693517221717751428L ^ var1);
            boolean var10007 = true;
            VectorGraphic var10 = new VectorGraphic(var17, var23, var10005);
            long var13 = -5946926166593362990L;
            var3.setIcon(var10);
         } catch (Exception var4) {
            long var10000 = -5948205776672518862L;
            Logger var5 = C_D4316F.Ԥ;
            short var8 = 8905;
            long var10002 = 1679047008152955324L ^ var1;
            var10002 = -5948478490949256190L;
            String var9 = C_86EDD6.p("<enc:5c430208>");
            int var18 = 3 >> 1;
            Object[] var12 = new Object[3 >> 1];
            boolean var19 = true;
            int var20 = 3 & 4;
            boolean var10006 = true;
            var12[var20] = var4;
            o<"í">(var5, var9, var12, -5945153594876040900L, var1);
            var6 = this;
            break label13;
         }

         var6 = this;
      }

      long var14 = -5945847636727325108L;
      var6.setMinWidth(100.0);
      var10004 = -5944838048675616459L;
      this.setMinHeight(100.0);
      short var27 = 553;
      long var32 = 5296384154205358426L ^ var1;
      var32 = -5948293150774683714L;
      String var34 = "Friends";
      long var10009 = -5946949394551750839L;
      this.у = new C_BB05DF(this, var34, this, this.Ь);
      short var25 = 2749;
      long var28 = 5069582421166948811L ^ var1;
      long var29 = -5948478490949256190L;
      String var30 = C_86EDD6.p("<enc:9a72eee>");
      long var10008 = -5945749297026575705L;
      this.ȱ = new C_BB05DF(this, var30, this, this.ɤ);
      var10004 = -5945515086692062576L;
      var32 = -5945576124084517711L;
      var32 = -5948583064139467321L;
      this.Λ = new TabbedView(this, List.of(this.у, this.ȱ));
      long var7 = -5945357307215372345L;
      var14 = -5948546975029054744L;
      C_D4316F.Վ.subscribe(this);
   }

   @Override
   public WindowView getRootView() {
      long var1 = c ^ 84764592812583L;
      long var10001 = 3561225763207334803L;
      return this.Λ;
   }

   @Subscribe
   private void Ӹ(EventRusherHack$PostInit var1) {
      long var2 = c ^ 102671342005941L;
      long var10001 = -1297429331962079640L;
      this.յ();
   }

   public void յ() {
      long var1 = c ^ 32019428560179L;
      C_E7E43C var4 = this;
      long var10000 = -3567091177832145510L;
      boolean var11 = C_4DBC7D.ę();
      long var10002 = -3567363263174615985L;
      var10002 = -3568294529462440452L;
      this.Ь.clear();
      boolean var3 = var11;
      var10000 = -3567168481023050137L;
      long var10001 = -3567230986303222678L;
      C_188B1C var13 = C_D4316F.π.Ӗ();
      var10001 = -3568106851293548727L;
      List var14 = var13.getFriends();
      var10001 = -3569734388488958231L;
      Iterator var8;
      Iterator var15 = var8 = var14.iterator();

      while (true) {
         var10001 = -3568391723180170257L;
         if (var15.hasNext()) {
            var10001 = -3569901756618139353L;
            PlayerRelation var5 = (PlayerRelation)var8.next();

            try {
               var15 = var8;
               var10002 = -3567363263174615985L;
               List var29 = var4.Ь;
               long var10007 = -3568163118388868714L;
               C_EEE3A1 var40 = new C_EEE3A1(var4, var5, var4.у);
               long var10003 = -3568808112245956609L;
               var29.add(var40);
               if (!var3) {
                  continue;
               }
               break;
            } catch (class_151 var7) {
               var10001 = -3568693582296032887L;
               throw e(var7);
            }
         }

         var10002 = -3568163118388868714L;
         var10002 = -3570197258742924188L;
         var4.у.resort();
         var10001 = -3568421489289612895L;
         var10001 = -3568294529462440452L;
         var4.ɤ.clear();
         var10000 = -3567168481023050137L;
         var10001 = -3567230986303222678L;
         C_188B1C var17 = C_D4316F.π.Ӗ();
         var10001 = -3569033348359039265L;
         List var18 = var17.getEnemies();
         var10001 = -3569734388488958231L;
         var15 = var18.iterator();
         break;
      }

      Iterator var9 = var15;

      while (true) {
         var10001 = -3568391723180170257L;
         if (!var15.hasNext()) {
            var10001 = -3568243917997447241L;
            var10001 = -3570197258742924188L;
            var4.ȱ.resort();
            break;
         }

         var10001 = -3569901756618139353L;
         PlayerRelation var10 = (PlayerRelation)var9.next();

         try {
            if (var3) {
               break;
            }

            var15 = var9;
            var10002 = -3568421489289612895L;
            List var33 = var4.ɤ;
            long var44 = -3568243917997447241L;
            C_EEE3A1 var42 = new C_EEE3A1(var4, var10, var4.ȱ);
            long var43 = -3568808112245956609L;
            var33.add(var42);
         } catch (class_151 var6) {
            var10001 = -3568693582296032887L;
            throw e(var6);
         }
      }
   }

   static {
      j();
      long var11 = c ^ 32873423219596L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)((int)(var11 << var14 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[5];
      int var18 = 0;
      String var17 = "\u0017\bé\u0011ÍeRå½÷{g¼\u0011|3Ã\u0001z\u0085`K<vkº\u000e/\"B+z\u0010ñ\u0019BdÈ\u0090¦5Á³2Â\u0087'¼FP]3\f \u0015Ûv&~^I*l\u0015\u0092ôÅ[]\u0094±(5X§\u009b$ú\u0096û«`ZfÒ\u0081ÜiåB\u0080Qþµ\u000eþÒD¦·¢D\u0091lR#\u009b\u0018\u009c'= òÇÜ£-wìpÙ-\u0011\u0096\u0011U\u008cÿÛK";
      int var19 = "\u0017\bé\u0011ÍeRå½÷{g¼\u0011|3Ã\u0001z\u0085`K<vkº\u000e/\"B+z\u0010ñ\u0019BdÈ\u0090¦5Á³2Â\u0087'¼FP]3\f \u0015Ûv&~^I*l\u0015\u0092ôÅ[]\u0094±(5X§\u009b$ú\u0096û«`ZfÒ\u0081ÜiåB\u0080Qþµ\u000eþÒD¦·¢D\u0091lR#\u009b\u0018\u009c'= òÇÜ£-wìpÙ-\u0011\u0096\u0011U\u008cÿÛK"
         .length();
      char var16 = ' ';
      int var23 = -1;

      label45:
      while (true) {
         String var24 = var17.substring(++var23, var23 + var16);
         int var10001 = -1;

         while (true) {
            byte[] var21 = var13.doFinal(var24.getBytes("ISO-8859-1"));
            String var33 = f(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var33;
                  if ((var23 += var16) >= var19) {
                     e = var20;
                     p = new String[5];
                     t = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var11 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[2];
                     int var3 = 0;
                     String var4 = "Q\u008f\u000byä\u0015\u0088EÑ\u008f\u0016éé,Lb";
                     int var5 = "Q\u008f\u000byä\u0015\u0088EÑ\u008f\u0016éé,Lb".length();
                     byte var2 = 0;

                     do {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        var10001 = var3++;
                        long var8 = ((long)var7[0] & 255L) << 56
                           | ((long)var7[1] & 255L) << 48
                           | ((long)var7[2] & 255L) << 40
                           | ((long)var7[3] & 255L) << 32
                           | ((long)var7[4] & 255L) << 24
                           | ((long)var7[5] & 255L) << 16
                           | ((long)var7[6] & 255L) << 8
                           | (long)var7[7] & 255L;
                        byte[] var10 = var0.doFinal(
                           new byte[]{
                              (byte)((int)(var8 >>> 56)),
                              (byte)((int)(var8 >>> 48)),
                              (byte)((int)(var8 >>> 40)),
                              (byte)((int)(var8 >>> 32)),
                              (byte)((int)(var8 >>> 24)),
                              (byte)((int)(var8 >>> 16)),
                              (byte)((int)(var8 >>> 8)),
                              (byte)((int)var8)
                           }
                        );
                        long var10004 = ((long)var10[0] & 255L) << 56
                           | ((long)var10[1] & 255L) << 48
                           | ((long)var10[2] & 255L) << 40
                           | ((long)var10[3] & 255L) << 32
                           | ((long)var10[4] & 255L) << 24
                           | ((long)var10[5] & 255L) << 16
                           | ((long)var10[6] & 255L) << 8
                           | (long)var10[7] & 255L;
                        byte var38 = -1;
                        var6[var10001] = var10004;
                     } while (var2 < var5);

                     r = var6;
                     s = new Integer[2];
                     return;
                  }

                  var16 = var17.charAt(var23);
                  break;
               default:
                  var20[var18++] = var33;
                  if ((var23 += var16) < var19) {
                     var16 = var17.charAt(var23);
                     continue label45;
                  }

                  var17 = "Ú¹GÐ\u0098{Mm@\u008cl\u0091¢-4\u0099\u009bA\u0004q¢ÂuXáØüóE~*Zðof%\u0093n)\u008aýËgò\u008a\u007f\r\u008e<xjpÆ\u0013x«Ê¨\tGXÕrXfÌÝ\u0007ÔDþ\u009aB¡\u0017#Ø\tNãN\u009c_\u0013zý÷\u00ad\u0010ñ\"_p\u001bì\u000b\bZ\u00ad\u0003Ñ\u009b¬ó±";
                  var19 = "Ú¹GÐ\u0098{Mm@\u008cl\u0091¢-4\u0099\u009bA\u0004q¢ÂuXáØüóE~*Zðof%\u0093n)\u008aýËgò\u008a\u007f\r\u008e<xjpÆ\u0013x«Ê¨\tGXÕrXfÌÝ\u0007ÔDþ\u009aB¡\u0017#Ø\tNãN\u009c_\u0013zý÷\u00ad\u0010ñ\"_p\u001bì\u000b\bZ\u00ad\u0003Ñ\u009b¬ó±"
                     .length();
                  var16 = 'X';
                  var23 = -1;
            }

            var24 = var17.substring(++var23, var23 + var16);
            var10001 = 0;
         }
      }
   }

   private static class_151 e(class_151 var0) {
      return var0;
   }

   private static String f(byte[] var0) {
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

   private static String d(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 9731;
      if (p[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])q.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               q.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/C_E7E43C", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = e[var5].getBytes("ISO-8859-1");
         p[var5] = f(((Cipher)var4[0]).doFinal(var9));
      }

      return p[var5];
   }

   private static Object d(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = d(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_E7E43C" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 9204;
      if (s[var3] == null) {
         byte[] var4 = new byte[]{
            (byte)((int)(var1 >>> 56)),
            (byte)((int)(var1 >>> 48)),
            (byte)((int)(var1 >>> 40)),
            (byte)((int)(var1 >>> 32)),
            (byte)((int)(var1 >>> 24)),
            (byte)((int)(var1 >>> 16)),
            (byte)((int)(var1 >>> 8)),
            (byte)((int)var1)
         };
         long var5 = r[var3];
         byte[] var7 = new byte[]{
            (byte)((int)(var5 >>> 56)),
            (byte)((int)(var5 >>> 48)),
            (byte)((int)(var5 >>> 40)),
            (byte)((int)(var5 >>> 32)),
            (byte)((int)(var5 >>> 24)),
            (byte)((int)(var5 >>> 16)),
            (byte)((int)(var5 >>> 8)),
            (byte)((int)var5)
         };
         Long var8 = Thread.currentThread().threadId();
         Object[] var9 = (Object[])t.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               t.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("org/rusherhack/client/impl/C_E7E43C", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         s[var3] = var15;
      }

      return s[var3];
   }

   private static int e(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = e(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("e".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_E7E43C" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int K(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (D[var4] != null) {
         return var4;
      } else {
         Object var5 = u[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 11;
               case 1 -> 63;
               case 2 -> 22;
               case 3 -> 12;
               case 4 -> 40;
               case 5 -> 39;
               case 6 -> 36;
               case 7 -> 17;
               case 8 -> 59;
               case 9 -> 34;
               case 10 -> 37;
               case 11 -> 45;
               case 12 -> 13;
               case 13 -> 14;
               case 14 -> 2;
               case 15 -> 25;
               case 16 -> 56;
               case 17 -> 0;
               case 18 -> 60;
               case 19 -> 31;
               case 20 -> 20;
               case 21 -> 18;
               case 22 -> 44;
               case 23 -> 55;
               case 24 -> 3;
               case 25 -> 50;
               case 26 -> 42;
               case 27 -> 35;
               case 28 -> 54;
               case 29 -> 33;
               case 30 -> 57;
               case 31 -> 5;
               case 32 -> 15;
               case 33 -> 61;
               case 34 -> 16;
               case 35 -> 8;
               case 36 -> 7;
               case 37 -> 58;
               case 38 -> 41;
               case 39 -> 26;
               case 40 -> 62;
               case 41 -> 48;
               case 42 -> 30;
               case 43 -> 47;
               case 44 -> 23;
               case 45 -> 53;
               case 46 -> 21;
               case 47 -> 6;
               case 48 -> 1;
               case 49 -> 4;
               case 50 -> 43;
               case 51 -> 28;
               case 52 -> 19;
               case 53 -> 27;
               case 54 -> 24;
               case 55 -> 52;
               case 56 -> 51;
               case 57 -> 38;
               case 58 -> 46;
               case 59 -> 9;
               case 60 -> 10;
               case 61 -> 49;
               case 62 -> 29;
               default -> 32;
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

            D[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void j() {
      u[0] = "koB\rd<wu@Q~(gv\u000b@z asQ\rw9m3PJ8>msALagrt@T8\u0005mnQu\u007f,s";
      u[1] = void.class;
      D[1] = "java/lang/Void";
      u[2] = "IKs@\"8UQq\u001c8,ER:\r<$CW`@9 VU:ǒ";
      u[3] = "~\u0005[\u0006F'`\rAI$;g\u0010";
      u[4] = "T^>G%\u001b_Q/\bD\u0015TZ+R";
      u[5] = boolean.class;
      D[5] = "java/lang/Boolean";
      u[6] = "\u001aCs[Uo\u0004Ki\u00142n\u0015PdN\u0014h";
      u[7] = "Rq'c\u0017pNk%?\rd^hn.\tlXm4c\fhMonʮ";
      u[8] = "8\u007f!Q\u0001\b8\u007f6\r\r\u0007\"46\u0013\r\u0012%EdJ]";
      u[9] = "SF-\u0006D5O\\/Z^!__dKZ)YZ>\u0006_-LXdц";
      u[10] = "AG\u001eT\u0017z]]\u001c\b\rnM^W\u0019\tfK[\rTк";
      u[11] = "\b6Zdm\u007f\u0014,X8wk\u0004/\u0013)sc\u0002*Idvg\u0017(\u0013Ι";
      u[12] = "\u001aJ4K\u001ad\u0006P6\u0017\u0000p\u0016S}\u0006\u0004x\u0010V'K\ta\u001c\u0016&\fFf\u001cV7\n\u001f?\u0003Q6\u0012FE\u0014Z1\u0000\fG\u001c]$";
      u[13] = "y\u0007<=\u000eKe\u001d>a\u0014_u\u001eup\u0013Ls[7|\u001bY\u007f\u001b<=5ry\u0012";
      u[14] = "A\ftW\u001eGJ\u0003e\u0018c_Y\u0004lQ";
      u[15] = "}\u0017\u0017\u0001`.\b7\u001c\u000eqai9\u0017\u0005u;\u001d";
      u[16] = "~\u000f''bMb\u0015%{xYr\u0016nj\u007fJtS%\u007fuVeS\u0005\u007fuVe?5z";
      u[17] = "1ABT/y-[@\b5m=X\u000b\u00191e;]QT4a._\u000bϲ";
      u[18] = "x'iW\u0012Yd=k\u000b\bMt> \u001a\u000f^r{m\u0016\rAv;jW\u0005Tt0~\r\tCy& =\t_g4z\u001a\bio6k\t\u0014Ex;";
      u[19] = "\r&=2 G\u0011<?n:S\u0001?t\u007f>[\u0007:.23B\u000bz<y3F\u0017&?2%[\f05k|`\u0007'3f7S\u00008?K;\\\u0006;-";
      u[20] = double.class;
      D[20] = "java/lang/Double";
      u[21] = "Yip0\r2Esrl\u0017&Up9}\u00105S5{q\u0018 _up03(Q|rl";
      u[22] = "t\u001bv%[\\h\u0001tyAHx\u0002?hE@~\u0007e%HYrGwnH]n\u001bt%^@u\r~|\u0007~r\u0007ud^";
      u[23] = "&\u0005\u001a4#<:\u001f\u0018h9(*\u001cSy= ,\u0019\t409 Y\u000f\u007f?-,\u0005S}#(9\u001f\u0014y\u007f\u0000\u000e\u0005\u001cj9 *";
      u[24] = ",H6V3{w\u0012!:$mgE4F^z O7B:9z\\N";
      u[25] = "\u0010vx\u0014q@C}(\u001b\u0017ND\u001c|\u0018'\u0017Hf5\u0015/V*'(G)KPn%Oh)\u0010vx\u0014q@C}(\u001b\u0017";
      u[26] = "Y\u0011\u000e\u0006E}H\u0018QS vN\u0017N\bZlY\u00105XO=\r\u001fO\u0011B5L}O_MtK\u0019\f\u0005^\r";
      u[27] = "\u000b\u001eJ3\u0004,YN\u0005%y5`NI7\u0001'Z\u001d\u0016`\u0013M\t\u001b\u001e$\u0013wZDI6y";
      u[28] = ";%Fw\u0014y>>Ih+$j,V\u0006\u0010-7bH|Y ?#*";
      u[29] = "<\u000f\u0000:Nq0C\u001a067PZE:Nqj\t\u001am\\\u001b9\u000f\u0012)\\!jPE;6";
      u[30] = "'6f,[Z{m8}0Ԛ\u0018;bf\u000fK&41{\f";
      u[31] = "]J\u00194=\f\u000eAI;[\u0004\u001bM\\>'\u0002\u001d \u001a.7\u0014X\u001b\u001f58\u000bg";
      u[32] = "`\u000f+l\u0001b0\u0015/j1xa\u0018SbW\\m\bjc1n1\u0005)>\bq1\u000ei\u0003K?a\u001dng\berd";
      u[33] = "?_[S1bqALPOɿ\u0003\u001bZ\u001e,ujHQN#";
      u[34] = "\u0003x\u0010D\u001b]\u0006c\u001f[$\u0006Vz:XT\u001a?:\f\u000eG\u001eEo\u0017\u0004\u0014f";
      u[35] = "\u0013P-Lx<@[}C\u001e>MW{U\u001e/\u0015WkWzlOD\u0012";
      u[36] = "EI\u007fnGZ\u000bWhm9Ȓy\tt,BL\u0004U*,X";
      u[37] = "j Z(|&$>M+\u0002МV`Qjy0+<\u000fjc";
      u[38] = "uaDL}N1+X\t\f\u001a\"%dMm\u0018)5Q76\u001fp:L^e\u0014 5*";
      u[39] = "]'P\u0015?N\u0001|\u000eDTդb.\u0007\u00141G\u0012?\u000eKd";
      u[40] = "\u001b\u0001SXs5_KO\u001d\u0002aLEpEok@TF#8d\u001eZ[JkoNU=";
      u[41] = " 4s^JEn*d]4Χ\u001czrFJH#&vE\b";
      u[42] = "S$?7h(Z 8iP}\u0018?dwPy^.{gj*\u0001yi\r:(\u001e\u007fxr<`\b*\u0003wl}\u001b=g46nb";
      u[43] = "cmC>\u001bk-sT=eէ_i\u0014!\u001cb;*N2e";
      u[44] = "&!\"g\u00063u*rh`3p'\u001d?\u000fj\")gv\u0002bcK&t[9d1soQj\u001c";
      u[45] = "N\u001ebI\u000e=\u0000\u0000uJp!r^4\u0002\u001b7O\f6B\u0016LL]0P\u000bq\u001e_p]p";
      u[46] = "Y(pPsm\t2tVCwX?\b^%LX\"\"_?\fX~,\u0000~5G~'@Cv\t.4G'5S=M";
      u[47] = "\u001f\u001fZ\u0013XrQ\u0001M\u0010&ҫ#]O\nT}R\u0013Q\u001dW";
      u[48] = "\u0007\u001f\r\u0007\u0013\u0007I\u0001\u001a\u0004mђ;[\fJ\u000e\u0010R\b\u0007\u001a\u0001";
      u[49] = "\u0006\u0011^j_\u0005U@Vuo\u0003\u0005\fos\b\u001eh\u001f\u0013\"PD\u0016\u001f\u0015!_x\u0012LCa\u0017\u001cQ\u0016P\u0018";
      u[50] = "GivX\u001ft\u001b2(\ttӆx0u\f\u000fiCt?\u0010J\u0018";
      u[51] = "\u0011h7\u000eL\u0000M3i_'Τ.4o\u000f\u001d\u0007Bh4QL";
      u[52] = "&y>\u0002v&h4e\u001c\u0013Ņ\u00192+Bp,cg0H#T";
   }

   private static Class L(long var0, long var2) {
      Class var5 = null;
      int var4 = K(var0, var2);
      Object var6 = u[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(D[var4]);
            u[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field s(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field t(Class var0, String var1, Class var2) {
      Field var3 = s(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = t(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field M(long var0, long var2) {
      int var4 = K(var0, var2);
      Object var5 = u[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = D[var4];
         int var7 = var6.indexOf(8);
         Class var8 = L(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = L(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = s(var12, var10, var11);
            if (var13 != null) {
               u[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = t(var14[var15], var10, var11);
                  if (var13 != null) {
                     u[var4] = var13;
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
               var12 = L(350458798395920L, 0L);
            }
         }
      }
   }

   private static Method s(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method t(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = s(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = t(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method N(long var0, long var2) {
      int var4 = K(var0, var2);
      Object var5 = u[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = D[var4];
         int var7 = var6.indexOf(8);
         Class var8 = L(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = L(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = s(var23, var10, var15, var13, var14);
            if (var26 != null) {
               u[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = L(350458798395920L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = t(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     u[var4] = var19;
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
               var23 = L(350458798395920L, 0L);
            }
         }
      }
   }

   private static MethodHandle j(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 170 && var8 != 'p' && var8 != 240 && var8 != 'G') {
            var11 = N(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 237) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 242) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = M(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 170) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'p') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 240) {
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

   private static Object j(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = j(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite o(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("j".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_E7E43C" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
