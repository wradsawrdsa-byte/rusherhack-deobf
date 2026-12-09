package org.rusherhack.client.impl.render;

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
import net.minecraft.class_1041;
import net.minecraft.class_12075;
import net.minecraft.class_1921;
import net.minecraft.class_2338;
import net.minecraft.class_241;
import net.minecraft.class_243;
import net.minecraft.class_265;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4604;
import net.minecraft.class_259.class_260;
import net.minecraft.class_4587.class_4665;
import net.minecraft.class_4597.class_4598;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.rusherhack.client.api.render.IRenderer3D;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public final class C_95F83B implements IRenderer3D {
   private boolean m;
   private static final class_1921 E;
   private class_4587 ϩ;
   private boolean ӭ;
   public Matrix4f Ǳ;
   private static final class_1921 Ϗ;
   public static final class_1921 ж;
   private static final class_1921 ΰ;
   public Matrix4f Ѡ;
   private static final class_1921 ԓ;
   private Matrix4f ɪ;
   public static final C_95F83B Ӑ;
   private class_4598 ļ;
   private final class_12075 Љ;
   public static final class_1921 Ɂ;
   private class_4604 ϥ;
   private static final long b = C_D10D50.a(4068562742983965644L, -7250087628636809434L, MethodHandles.lookup().lookupClass()).a(186307862999099L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final Object[] h = new Object[136];
   private static final String[] i = new String[136];

   private class_1921 Ǟ() {
      long var1 = b ^ 97092427380050L;

      try {
         if (c<"Í">(this, -8134482609730913386L, var1)) {
            return c<"å">(-8135960563789685479L, var1);
         }
      } catch (IllegalStateException var3) {
         throw c<"ì">(var3, -8141291023375402416L, var1);
      }

      return c<"å">(-8136643856974748931L, var1);
   }

   public C_95F83B() {
      long var1 = b ^ 45903813203568L;
      int var10001 = 3 ^ 3;
      int var10003 = 2 & 5;
      super();
      c<"Ó">(this, null, -6037615680043979022L, var1);
      c<"Ó">(this, null, -6035863923082856303L, var1);
      this.Љ = new class_12075();
      boolean var10005 = true;
      c<"Ó">(this, (boolean)var10003, -6036749698324550918L, var1);
      boolean var3 = true;
      c<"Ó">(this, (boolean)var10001, -6035119424313534284L, var1);
   }

   @Override
   public void setDepthTest(boolean var1) {
      long var2 = b ^ 124512051175472L;
      c<"Ó">(this, var1, -2702535422846357772L, var2);
   }

   public class_4604 Ǌ() {
      long var1 = b ^ 41809488623998L;
      return c<"Í">(this, -4383152371226982919L, var1);
   }

   public void ҿ(class_4184 var1, Matrix4f var2, Matrix4f var3, Matrix4f var4, class_4604 var5) {
      long var6 = b ^ 92295380982807L;
      c<"Ó">(this, var5, -6466430383775244144L, var6);
      c<"Ó">(this, var3, -6459191904279761781L, var6);
      c<"Ó">(this, var4, -6467073675412787031L, var6);
      c<"Ó">(this, var2, -6466589697265856074L, var6);
   }

   private class_1921 Ų() {
      long var1 = b ^ 68373782374440L;

      try {
         if (c<"Í">(this, -3285686764684761364L, var1)) {
            return c<"å">(-3279439511173016931L, var1);
         }
      } catch (IllegalStateException var3) {
         throw c<"ì">(var3, -3279125671405181142L, var1);
      }

      return c<"å">(-3285731258715278043L, var1);
   }

   @Override
   public void drawLine(double var1, double var3, double var5, double var7, double var9, double var11, float var13, int var14, int var15) {
      long var16 = b ^ 70098185883887L;
      class_4588 var18 = c<"Æ">(c<"Í">(this, 7684086282721312270L, var16), c<"Æ">(this, 7691699189862446974L, var16), 7687134073171200107L, var16);
      class_4665 var20 = c<"Æ">(c<"Í">(this, 7685677510870476909L, var16), 7683829918366444082L, var16);
      float var21 = (float)(var1 - c<"Æ">(c<"Í">(c<"Í">(this, 7679816124912226786L, var16), 7687348660542791837L, var16), 7686492155152858562L, var16));
      float var2 = (float)(var3 - c<"Æ">(c<"Í">(c<"Í">(this, 7679816124912226786L, var16), 7687348660542791837L, var16), 7679839960155204748L, var16));
      float var22 = (float)(var5 - c<"Æ">(c<"Í">(c<"Í">(this, 7679816124912226786L, var16), 7687348660542791837L, var16), 7690456628165090482L, var16));
      float var4 = (float)(var7 - c<"Æ">(c<"Í">(c<"Í">(this, 7679816124912226786L, var16), 7687348660542791837L, var16), 7686492155152858562L, var16));
      float var23 = (float)(var9 - c<"Æ">(c<"Í">(c<"Í">(this, 7679816124912226786L, var16), 7687348660542791837L, var16), 7679839960155204748L, var16));
      float var6 = (float)(var11 - c<"Æ">(c<"Í">(c<"Í">(this, 7679816124912226786L, var16), 7687348660542791837L, var16), 7690456628165090482L, var16));
      c<"Æ">(this, var18, var20, var21, var2, var22, var14, var4, var23, var6, var15, var13, 7690788872775368948L, var16);
   }

   private void ɲ(class_4588 var1, class_4665 var2, float var3, float var4, float var5, int var6, float var7, float var8, float var9, int var10, float var11) {
      long var12 = b ^ 17436029868261L;
      Vector3f var14 = c<"Æ">(new Vector3f(var7 - var3, var8 - var4, var9 - var5), -6728386664980151057L, var12);
      c<"Æ">(
         c<"Æ">(
            c<"Æ">(c<"Æ">(var1, var2, var3, var4, var5, -6724473926021917667L, var12), var6, -6728243299839114015L, var12),
            var2,
            var14,
            -6726907264675147255L,
            var12
         ),
         var11,
         -6728150123664218956L,
         var12
      );
      c<"Æ">(
         c<"Æ">(
            c<"Æ">(c<"Æ">(var1, var2, var7, var8, var9, -6724473926021917667L, var12), var10, -6728243299839114015L, var12),
            var2,
            var14,
            -6726907264675147255L,
            var12
         ),
         var11,
         -6728150123664218956L,
         var12
      );
   }

   static {
      long var9 = b ^ 112852603455114L;
      b();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var9 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)((int)(var9 << var1 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[8];
      int var5 = 0;
      String var4 = "SÎO¡L*®ýÖ\u0011\u0004\u008a\u001f\u0013è\u001b%\u001f1îöð-à¢¸\u009bèÜ\u008d\u0097à\u009a\u0004åG\u009e\u0093\u0006'ÃeI{ í;\u001dëÙ$Q Ì\u0006\u00182su¶f½Ó\u0084@\u0002Úe\"\u0007Õ\u008f¦ÐÖd\u001c×\u0014¨\u001cZÔìêÙ\u0085Ï>H\u0018ZâþyÔÐß¤Ô\tx\"ç´Huö\u0001(ÔðG*ù½\u0019\u0015Ê°²!,+µ\u00ad\u0003±O(ÏPa\u000e©\u001c\\?ÍÛ«\"K-¯\u0019©±&l]Á\u009eú\u000b\u008dÍ7/Ò\u007fQ\u0099\u0006\f;\u0007ß«\u000eP½\u00ad¢»\u0099\u0084\u0099\u0016\u001a×*)ü\u0010æSï.óó\u0084g1÷ÒG\u008b\u0087YÈ+ÓÄXæÂ\"\u0014sÁ2s\u008a©X\u0002±kã\u008bcm½x-þ6ØQÝUëi\u0015c±É7±R\u0095Òt\u0097<FÛ\u0014E$0ht!èaý\u000f¥!Ý-à[Sô\u001e\u000f*Ã\u0006µ¶ÿü>->]\u008e¼4ÑB)ì\u0000æ\\0!\u000fò¢HÕ\b\u0007á(£L2XY&Q.Â2\u0019WÂ\u008b¹\u008eÐ×ã\u008d²wP^,\u0016b£i2ÄÇ_\u0012ªæµ5[ç";
      int var6 = "SÎO¡L*®ýÖ\u0011\u0004\u008a\u001f\u0013è\u001b%\u001f1îöð-à¢¸\u009bèÜ\u008d\u0097à\u009a\u0004åG\u009e\u0093\u0006'ÃeI{ í;\u001dëÙ$Q Ì\u0006\u00182su¶f½Ó\u0084@\u0002Úe\"\u0007Õ\u008f¦ÐÖd\u001c×\u0014¨\u001cZÔìêÙ\u0085Ï>H\u0018ZâþyÔÐß¤Ô\tx\"ç´Huö\u0001(ÔðG*ù½\u0019\u0015Ê°²!,+µ\u00ad\u0003±O(ÏPa\u000e©\u001c\\?ÍÛ«\"K-¯\u0019©±&l]Á\u009eú\u000b\u008dÍ7/Ò\u007fQ\u0099\u0006\f;\u0007ß«\u000eP½\u00ad¢»\u0099\u0084\u0099\u0016\u001a×*)ü\u0010æSï.óó\u0084g1÷ÒG\u008b\u0087YÈ+ÓÄXæÂ\"\u0014sÁ2s\u008a©X\u0002±kã\u008bcm½x-þ6ØQÝUëi\u0015c±É7±R\u0095Òt\u0097<FÛ\u0014E$0ht!èaý\u000f¥!Ý-à[Sô\u001e\u000f*Ã\u0006µ¶ÿü>->]\u008e¼4ÑB)ì\u0000æ\\0!\u000fò¢HÕ\b\u0007á(£L2XY&Q.Â2\u0019WÂ\u008b¹\u008eÐ×ã\u008d²wP^,\u0016b£i2ÄÇ_\u0012ªæµ5[ç"
         .length();
      char var3 = '@';
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var4.substring(++var12, var12 + var3);
         byte var10001 = -1;

         while (true) {
            byte[] var8 = var0.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = a(var8).intern();
            switch (var10001) {
               case 0:
                  var7[var5++] = var19;
                  if ((var12 += var3) >= var6) {
                     c = var7;
                     d = new String[8];
                     Ӑ = new C_95F83B();
                     ж = c<"ì">(
                        c<"ì">(a<"a">(22230, 2149683876372407114L ^ var9), 4378593075152832724L, var9),
                        c<"Æ">(
                           c<"Æ">(
                              c<"Æ">(
                                 c<"ì">(c<"å">(4380549001180300921L, var9), 4378752535514849275L, var9),
                                 c<"å">(4381078930909409618L, var9),
                                 4381178039767014896L,
                                 var9
                              ),
                              c<"å">(4377706479360108875L, var9),
                              4381245946375435124L,
                              var9
                           ),
                           4379861617714419344L,
                           var9
                        ),
                        4386482412596941506L,
                        var9
                     );
                     Ɂ = c<"ì">(
                        c<"ì">(a<"a">(26569, 2963993796013281875L ^ var9), 4391051738585302392L, var9),
                        c<"Æ">(
                           c<"Æ">(
                              c<"ì">(c<"å">(4381300685363390806L, var9), 4378752535514849275L, var9),
                              c<"å">(4377706479360108875L, var9),
                              4381245946375435124L,
                              var9
                           ),
                           4379861617714419344L,
                           var9
                        ),
                        4386482412596941506L,
                        var9
                     );
                     ΰ = c<"ì">(
                        c<"ì">(a<"a">(20730, 4761236112329598308L ^ var9), 4378593075152832724L, var9),
                        c<"Æ">(
                           c<"Æ">(
                              c<"Æ">(c<"ì">(c<"å">(4379017379419033078L, var9), 4378752535514849275L, var9), 4379466228633180839L, var9),
                              c<"å">(4381078930909409618L, var9),
                              4381178039767014896L,
                              var9
                           ),
                           4379861617714419344L,
                           var9
                        ),
                        4386482412596941506L,
                        var9
                     );
                     E = c<"ì">(
                        c<"ì">(a<"a">(31957, 1507565075310561612L ^ var9), 4391051738585302392L, var9),
                        c<"Æ">(
                           c<"Æ">(
                              c<"Æ">(c<"ì">(c<"å">(4385723377820893788L, var9), 4378752535514849275L, var9), 4379466228633180839L, var9),
                              c<"å">(4381078930909409618L, var9),
                              4381178039767014896L,
                              var9
                           ),
                           4379861617714419344L,
                           var9
                        ),
                        4386482412596941506L,
                        var9
                     );
                     ԓ = c<"ì">(
                        c<"ì">(a<"a">(26864, 4902243629623926120L ^ var9), 4378593075152832724L, var9),
                        c<"Æ">(
                           c<"Æ">(c<"ì">(c<"å">(4379910583239082516L, var9), 4378752535514849275L, var9), 4379466228633180839L, var9),
                           4379861617714419344L,
                           var9
                        ),
                        4386482412596941506L,
                        var9
                     );
                     Ϗ = c<"ì">(
                        c<"ì">(a<"a">(22764, 3657321725348441463L ^ var9), 4391051738585302392L, var9),
                        c<"Æ">(
                           c<"Æ">(c<"ì">(c<"å">(4378498998269795926L, var9), 4378752535514849275L, var9), 4379466228633180839L, var9),
                           4379861617714419344L,
                           var9
                        ),
                        4386482412596941506L,
                        var9
                     );
                     return;
                  }

                  var3 = var4.charAt(var12);
                  break;
               default:
                  var7[var5++] = var19;
                  if ((var12 += var3) < var6) {
                     var3 = var4.charAt(var12);
                     continue label27;
                  }

                  var4 = "#DtÛ]\u00067ÆXBÆPmé\u0097ô\u0019\u009bU¡þh\u0081\toÞ²¶\u007f\u0000Úõ('9\u0091\u001e)\u0001\u0098 GüYÀ{\u0096/£\u0013Äük0\u000e6y\u0014_ÉÇ¥àö:\u001223n3d\u001eg";
                  var6 = "#DtÛ]\u00067ÆXBÆPmé\u0097ô\u0019\u009bU¡þh\u0081\toÞ²¶\u007f\u0000Úõ('9\u0091\u001e)\u0001\u0098 GüYÀ{\u0096/£\u0013Äük0\u000e6y\u0014_ÉÇ¥àö:\u001223n3d\u001eg"
                     .length();
                  var3 = '(';
                  var12 = -1;
            }

            var13 = var4.substring(++var12, var12 + var3);
            var10001 = 0;
         }
      }
   }

   private void ȡ(
      class_4588 var1,
      class_4665 var2,
      double var3,
      double var5,
      double var7,
      int var9,
      double var10,
      double var12,
      double var14,
      int var16,
      double var17,
      double var19,
      double var21,
      int var23,
      double var24,
      double var26,
      double var28,
      int var30
   ) {
      long var31 = b ^ 110859550312605L;
      c<"Æ">(
         this,
         var1,
         var2,
         (float)var3,
         (float)var5,
         (float)var7,
         var9,
         (float)var10,
         (float)var12,
         (float)var14,
         var16,
         (float)var17,
         (float)var19,
         (float)var21,
         var23,
         (float)var24,
         (float)var26,
         (float)var28,
         var30,
         -5562924867582629276L,
         var31
      );
   }

   @Override
   public void drawBox(class_2338 var1, double var2, boolean var4, boolean var5, float var6, int var7, int var8) {
      long var9 = b ^ 106447576643698L;
      double var11 = (double)c<"Æ">(var1, 4772204665038850671L, var9);
      double var13 = (double)c<"Æ">(var1, 4758490726802194979L, var9);
      double var15 = (double)c<"Æ">(var1, 4769835254165475673L, var9);
      double var17 = 1.0;
      double var19 = 1.0;
      double var21 = 1.0;
      var11 -= var2;
      var13 -= var2;
      var15 -= var2;
      var17 += var2 * 2.0;
      var19 += var2 * 2.0;
      var21 += var2 * 2.0;
      c<"Æ">(this, var11, var13, var15, var17, var19, var21, var4, var5, var6, var7, var8, 4773037600243605677L, var9);
   }

   @Override
   public void begin(class_4587 param1, class_4598 param2, class_12075 param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/render/C_95F83B.b J
      // 003: ldc2_w 45218565506201
      // 006: lxor
      // 007: lstore 4
      // 009: ldc2_w -4697996216434466142
      // 00c: lload 4
      // 00e: invokedynamic ì (JJ)[Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_95F83B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: astore 6
      // 015: aload 0
      // 016: aload 3
      // 017: astore 0
      // 018: astore 3
      // 019: aload 3
      // 01a: aload 6
      // 01c: ifnonnull 10e
      // 01f: ldc2_w -4697209615952562157
      // 022: lload 4
      // 024: invokedynamic Í (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/render/C_95F83B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 029: ifeq 065
      // 02c: goto 03a
      // 02f: ldc2_w -4697496731094496357
      // 032: lload 4
      // 034: invokedynamic ì (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=org/rusherhack/client/impl/render/C_95F83B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 039: athrow
      // 03a: new java/lang/IllegalStateException
      // 03d: dup
      // 03e: sipush 15930
      // 041: ldc2_w 8149130921355643318
      // 044: lload 4
      // 046: lxor
      // 047: invokedynamic a (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_95F83B.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04c: ldc2_w -4697064538566571321
      // 04f: lload 4
      // 051: invokedynamic ì (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_95F83B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 056: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 059: athrow
      // 05a: ldc2_w -4697496731094496357
      // 05d: lload 4
      // 05f: invokedynamic ì (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=org/rusherhack/client/impl/render/C_95F83B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 064: athrow
      // 065: aload 3
      // 066: dup
      // 067: dup_x1
      // 068: dup2
      // 069: aload 2
      // 06a: aload 3
      // 06b: dup_x2
      // 06c: aload 1
      // 06d: aload 3
      // 06e: bipush 2
      // 06f: bipush 3
      // 070: ixor
      // 071: dup
      // 072: dup
      // 073: pop2
      // 074: ldc2_w -4697209615952562157
      // 077: lload 4
      // 079: invokedynamic Ó (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/render/C_95F83B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07e: ldc2_w -4693010191231976421
      // 081: lload 4
      // 083: invokedynamic Ó (Ljava/lang/Object;Lnet/minecraft/class_4587;JJ)V bsm=org/rusherhack/client/impl/render/C_95F83B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 088: ldc2_w -4695762226479437192
      // 08b: lload 4
      // 08d: invokedynamic Ó (Ljava/lang/Object;Lnet/minecraft/class_4597$class_4598;JJ)V bsm=org/rusherhack/client/impl/render/C_95F83B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 092: ldc2_w -4692145037649836652
      // 095: lload 4
      // 097: invokedynamic Í (Ljava/lang/Object;JJ)Lnet/minecraft/class_12075; bsm=org/rusherhack/client/impl/render/C_95F83B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: aload 0
      // 09d: ldc2_w -4694751914732374805
      // 0a0: lload 4
      // 0a2: invokedynamic Í (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/impl/render/C_95F83B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: ldc2_w -4694751914732374805
      // 0aa: lload 4
      // 0ac: invokedynamic Ó (Ljava/lang/Object;Lnet/minecraft/class_243;JJ)V bsm=org/rusherhack/client/impl/render/C_95F83B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1: ldc2_w -4692145037649836652
      // 0b4: lload 4
      // 0b6: invokedynamic Í (Ljava/lang/Object;JJ)Lnet/minecraft/class_12075; bsm=org/rusherhack/client/impl/render/C_95F83B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bb: aload 0
      // 0bc: ldc2_w -4696495780953740669
      // 0bf: lload 4
      // 0c1: invokedynamic Í (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=org/rusherhack/client/impl/render/C_95F83B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6: ldc2_w -4696495780953740669
      // 0c9: lload 4
      // 0cb: invokedynamic Ó (Ljava/lang/Object;Lnet/minecraft/class_2338;JJ)V bsm=org/rusherhack/client/impl/render/C_95F83B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d0: ldc2_w -4692145037649836652
      // 0d3: lload 4
      // 0d5: invokedynamic Í (Ljava/lang/Object;JJ)Lnet/minecraft/class_12075; bsm=org/rusherhack/client/impl/render/C_95F83B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0da: aload 0
      // 0db: ldc2_w -4694162670427884253
      // 0de: lload 4
      // 0e0: invokedynamic Í (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/impl/render/C_95F83B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e5: ldc2_w -4694162670427884253
      // 0e8: lload 4
      // 0ea: invokedynamic Ó (Ljava/lang/Object;Lnet/minecraft/class_243;JJ)V bsm=org/rusherhack/client/impl/render/C_95F83B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ef: ldc2_w -4692145037649836652
      // 0f2: lload 4
      // 0f4: invokedynamic Í (Ljava/lang/Object;JJ)Lnet/minecraft/class_12075; bsm=org/rusherhack/client/impl/render/C_95F83B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f9: aload 0
      // 0fa: ldc2_w -4694911681652394542
      // 0fd: lload 4
      // 0ff: invokedynamic Í (Ljava/lang/Object;JJ)Lorg/joml/Quaternionf; bsm=org/rusherhack/client/impl/render/C_95F83B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: ldc2_w -4694911681652394542
      // 107: lload 4
      // 109: invokedynamic Ó (Ljava/lang/Object;Lorg/joml/Quaternionf;JJ)V bsm=org/rusherhack/client/impl/render/C_95F83B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: ldc2_w -4692145037649836652
      // 111: lload 4
      // 113: invokedynamic Í (Ljava/lang/Object;JJ)Lnet/minecraft/class_12075; bsm=org/rusherhack/client/impl/render/C_95F83B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 118: aload 0
      // 119: ldc2_w -4695190893944791690
      // 11c: lload 4
      // 11e: invokedynamic Í (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/render/C_95F83B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 123: ldc2_w -4695190893944791690
      // 126: lload 4
      // 128: invokedynamic Ó (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/render/C_95F83B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12d: return
   }

   @Override
   public class_241 projectToScreen(class_243 var1) {
      long var2 = b ^ 37802121076036L;
      c<"ì">(-1796841606578685057L, var2);
      class_243 var5 = c<"Í">(
         c<"Í">(c<"Æ">(c<"Í">(c<"å">(-1783794782262428408L, var2), -1798941928491777184L, var2), -1799420430199875914L, var2), -1798129335300236854L, var2),
         -1799769414204265162L,
         var2
      );
      class_1041 var6 = c<"Æ">(c<"å">(-1783794782262428408L, var2), -1799161970986764101L, var2);
      int var10003 = 1;
      int[] var10001 = new int[4];
      var10003 = (boolean)1;
      var10003 = 2 & 5;
      boolean var10005 = true;
      int var10004 = 3 >> 2;
      boolean var10006 = true;
      var10001[var10003] = var10004;
      boolean var24 = true;
      var10001[2 ^ 3] = 2 & 5;
      var10005 = true;
      var10001[2] = c<"Æ">(var6, -1795387876870474425L, var2);
      var10005 = true;
      var10001[3] = c<"Æ">(var6, -1800062687728340753L, var2);
      int[] var7 = var10001;
      double var8 = c<"Í">(var1, -1796946369623337507L, var2) - c<"Í">(var5, -1796946369623337507L, var2);
      double var10 = c<"Í">(var1, -1796662225933950245L, var2) - c<"Í">(var5, -1796662225933950245L, var2);
      double var12 = c<"Í">(var1, -1800386909750061419L, var2) - c<"Í">(var5, -1800386909750061419L, var2);
      Vector4f var17 = c<"Æ">(
         new Vector4f((float)var8, (float)var10, (float)var12, 1.0F), c<"Í">(this, -1796514593865019163L, var2), -1798761630725139512L, var2
      );
      Vector3f var18;
      Vector3f var20 = var18 = c<"Æ">(
         c<"Í">(this, -1797175123480334888L, var2),
         c<"Í">(var17, -1799558151782087810L, var2),
         c<"Í">(var17, -1799846744318807741L, var2),
         c<"Í">(var17, -1798854198189197753L, var2),
         var7,
         new Vector3f(),
         -1800240725102215951L,
         var2
      );

      try {
         if (c<"ì">(c<"Í">(var20, -1799371874026825236L, var2), -1799631614569038527L, var2) > 1.0F) {
            return null;
         }
      } catch (IllegalStateException var15) {
         throw c<"ì">(var15, -1796328368745311674L, var2);
      }

      try {
         class_241 var21 = new class_241(
            c<"Í">(var18, -1801331900826263583L, var2) / (float)c<"Æ">(var6, -1797659899063966023L, var2),
            ((float)c<"Æ">(var6, -1800062687728340753L, var2) - c<"Í">(var18, -1801379103063710157L, var2)) / (float)c<"Æ">(var6, -1797659899063966023L, var2)
         );
         if (!c<"ì">(-1797918492288804273L, var2)) {
            c<"ì">(new String[1], -1801271482853333793L, var2);
         }

         return var21;
      } catch (IllegalStateException var14) {
         throw c<"ì">(var14, -1796328368745311674L, var2);
      }
   }

   private void ǜ(class_4588 var1, class_4665 var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9, float var10) {
      long var11 = b ^ 109359207196268L;
      Vector3f var13 = c<"Æ">(new Vector3f(var6 - var3, var7 - var4, var8 - var5), -2587710135723001242L, var11);
      c<"Æ">(
         c<"Æ">(
            c<"Æ">(c<"Æ">(var1, var2, var3, var4, var5, -2583744323573437804L, var11), var9, -2582507689688991128L, var11),
            var2,
            var13,
            -2581594107488736128L,
            var11
         ),
         var10,
         -2582352928239969731L,
         var11
      );
      c<"Æ">(
         c<"Æ">(
            c<"Æ">(c<"Æ">(var1, var2, var6, var7, var8, -2583744323573437804L, var11), var9, -2582507689688991128L, var11),
            var2,
            var13,
            -2581594107488736128L,
            var11
         ),
         var10,
         -2582352928239969731L,
         var11
      );
   }

   private class_1921 Ԓ() {
      long var1 = b ^ 110725089677945L;

      try {
         if (c<"Í">(this, 2897995785467780285L, var1)) {
            return c<"å">(2896769353704806188L, var1);
         }
      } catch (IllegalStateException var3) {
         throw c<"ì">(var3, 2895654070300073339L, var1);
      }

      return c<"å">(2883281544324830934L, var1);
   }

   @Override
   public void end() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/render/C_95F83B.b J
      // 03: ldc2_w 49375190485379
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -876134170069094472
      // 0b: lload 1
      // 0c: invokedynamic ì (JJ)[Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_95F83B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnonnull 59
      // 17: ldc2_w -879840792508533495
      // 1a: lload 1
      // 1b: invokedynamic Í (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/render/C_95F83B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20: ifne 58
      // 23: goto 30
      // 26: ldc2_w -876752406951131519
      // 29: lload 1
      // 2a: invokedynamic ì (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=org/rusherhack/client/impl/render/C_95F83B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f: athrow
      // 30: new java/lang/IllegalStateException
      // 33: dup
      // 34: sipush 22449
      // 37: ldc2_w 7899622961370082597
      // 3a: lload 1
      // 3b: lxor
      // 3c: invokedynamic a (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_95F83B.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: ldc2_w -866542701315962255
      // 44: lload 1
      // 45: invokedynamic ì (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_95F83B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 4d: athrow
      // 4e: ldc2_w -876752406951131519
      // 51: lload 1
      // 52: invokedynamic ì (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=org/rusherhack/client/impl/render/C_95F83B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: athrow
      // 58: aload 0
      // 59: bipush 2
      // 5a: bipush 5
      // 5b: iand
      // 5c: aconst_null
      // 5d: aload 0
      // 5e: dup_x1
      // 5f: aconst_null
      // 60: bipush 3
      // 61: bipush 2
      // 62: ishr
      // 63: aload 0
      // 64: dup_x1
      // 65: ldc2_w -878403232072292510
      // 68: lload 1
      // 69: invokedynamic Í (Ljava/lang/Object;JJ)Lnet/minecraft/class_4597$class_4598; bsm=org/rusherhack/client/impl/render/C_95F83B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e: ldc2_w -881195219865089942
      // 71: lload 1
      // 72: invokedynamic Æ (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_95F83B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77: bipush 1
      // 78: dup
      // 79: pop2
      // 7a: ldc2_w -879840792508533495
      // 7d: lload 1
      // 7e: invokedynamic Ó (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/render/C_95F83B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 83: ldc2_w -881278563634106111
      // 86: lload 1
      // 87: invokedynamic Ó (Ljava/lang/Object;Lnet/minecraft/class_4587;JJ)V bsm=org/rusherhack/client/impl/render/C_95F83B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8c: ldc2_w -878403232072292510
      // 8f: lload 1
      // 90: invokedynamic Ó (Ljava/lang/Object;Lnet/minecraft/class_4597$class_4598;JJ)V bsm=org/rusherhack/client/impl/render/C_95F83B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 95: bipush 1
      // 96: dup
      // 97: pop2
      // 98: ldc2_w -878774170686519481
      // 9b: lload 1
      // 9c: invokedynamic Ó (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/render/C_95F83B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a1: return
   }

   @Override
   public void drawQuad(
      double var1,
      double var3,
      double var5,
      int var7,
      double var8,
      double var10,
      double var12,
      int var14,
      double var15,
      double var17,
      double var19,
      int var21,
      double var22,
      double var24,
      double var26,
      int var28
   ) {
      long var29 = b ^ 86045378379870L;
      class_4588 var31 = c<"Æ">(c<"Í">(this, -427232559873610049L, var29), c<"Æ">(this, -426707088061115854L, var29), -423516257730078502L, var29);
      class_4665 var33 = c<"Æ">(c<"Í">(this, -425463193659623204L, var29), -426994126789100925L, var29);
      c<"Æ">(
         this,
         var31,
         var33,
         var1 - c<"Æ">(c<"Í">(c<"Í">(this, -421858901194227373L, var29), -423475376015740884L, var29), -424861871779549837L, var29),
         var3 - c<"Æ">(c<"Í">(c<"Í">(this, -421858901194227373L, var29), -423475376015740884L, var29), -421873531653440451L, var29),
         var5 - c<"Æ">(c<"Í">(c<"Í">(this, -421858901194227373L, var29), -423475376015740884L, var29), -429939773812339709L, var29),
         var7,
         var8 - c<"Æ">(c<"Í">(c<"Í">(this, -421858901194227373L, var29), -423475376015740884L, var29), -424861871779549837L, var29),
         var10 - c<"Æ">(c<"Í">(c<"Í">(this, -421858901194227373L, var29), -423475376015740884L, var29), -421873531653440451L, var29),
         var12 - c<"Æ">(c<"Í">(c<"Í">(this, -421858901194227373L, var29), -423475376015740884L, var29), -429939773812339709L, var29),
         var14,
         var15 - c<"Æ">(c<"Í">(c<"Í">(this, -421858901194227373L, var29), -423475376015740884L, var29), -424861871779549837L, var29),
         var17 - c<"Æ">(c<"Í">(c<"Í">(this, -421858901194227373L, var29), -423475376015740884L, var29), -421873531653440451L, var29),
         var19 - c<"Æ">(c<"Í">(c<"Í">(this, -421858901194227373L, var29), -423475376015740884L, var29), -429939773812339709L, var29),
         var21,
         var22 - c<"Æ">(c<"Í">(c<"Í">(this, -421858901194227373L, var29), -423475376015740884L, var29), -424861871779549837L, var29),
         var24 - c<"Æ">(c<"Í">(c<"Í">(this, -421858901194227373L, var29), -423475376015740884L, var29), -421873531653440451L, var29),
         var26 - c<"Æ">(c<"Í">(c<"Í">(this, -421858901194227373L, var29), -423475376015740884L, var29), -429939773812339709L, var29),
         var28,
         -426787941059335652L,
         var29
      );
   }

   @Override
   public void drawShape(class_265 var1, double var2, double var4, double var6, boolean var8, boolean var9, float var10, int var11, int var12) {
      long var13 = b ^ 19802237132780L;
      String[] var15 = c<"ì">(2718035040139016663L, var13);
      class_265 var19 = var1;
      C_95F83B var20 = this;

      C_95F83B var25;
      label59: {
         label54: {
            try {
               var24 = c<"Æ">(var19, 2712166399841001159L, var13);
               if (var15 != null) {
                  break label54;
               }

               if (var24) {
                  return;
               }
            } catch (IllegalStateException var18) {
               throw c<"ì">(var18, 2718512530942742766L, var13);
            }

            try {
               var25 = var20;
               if (var15 != null) {
                  break label59;
               }

               var24 = c<"Æ">(
                  c<"Í">(var20, 2718448080094634859L, var13),
                  c<"Æ">(c<"Æ">(var19, 2718959585344813997L, var13), var2, var4, var6, 2713243776317782593L, var13),
                  2718605333105524484L,
                  var13
               );
            } catch (IllegalStateException var17) {
               throw c<"ì">(var17, 2718512530942742766L, var13);
            }
         }

         if (!var24) {
            return;
         }

         var19 = c<"Æ">(
            var1,
            var2 - c<"Æ">(c<"Í">(c<"Í">(this, 2708666480370818785L, var13), 2715071492597297054L, var13), 2713641016367329985L, var13),
            var4 - c<"Æ">(c<"Í">(c<"Í">(this, 2708666480370818785L, var13), 2715071492597297054L, var13), 2708748060914213775L, var13),
            var6 - c<"Æ">(c<"Í">(c<"Í">(this, 2708666480370818785L, var13), 2715071492597297054L, var13), 2718714354913727409L, var13),
            2718657880223069905L,
            var13
         );
         var25 = this;
      }

      class_4665 var21 = c<"Æ">(c<"Í">(var25, 2714033653034510190L, var13), 2711553291056538929L, var13);

      label43: {
         label42: {
            try {
               var26 = var8;
               if (var15 != null) {
                  break label43;
               }

               if (!var8) {
                  break label42;
               }
            } catch (IllegalStateException var16) {
               throw c<"ì">(var16, 2718512530942742766L, var13);
            }

            class_4588 var22 = c<"Æ">(c<"Í">(this, 2711296720351359245L, var13), c<"Æ">(this, 2713859296430328103L, var13), 2714828854259386216L, var13);
            c<"Æ">(
               var19,
               (class_260)(var4x, var6x, var8x, var10x, var12x, var14) -> {
                  long var16x = b ^ 32020993702278L;
                  float var20x = (float)(var10x - var4x);
                  float var11x = (float)(var12x - var6x);
                  float var21x = (float)(var14 - var8x);
                  c<"Æ">(
                     this,
                     var22,
                     var21,
                     (double)((float)var4x),
                     (double)((float)var6x),
                     (double)((float)var8x),
                     (double)var20x,
                     (double)var11x,
                     (double)var21x,
                     var11,
                     275492977483683740L,
                     var16x
                  );
               },
               2712432228045033547L,
               var13
            );
         }

         var26 = var9;
      }

      if (var26) {
         class_4588 var23 = c<"Æ">(c<"Í">(this, 2711296720351359245L, var13), c<"Æ">(this, 2719411572263778429L, var13), 2714828854259386216L, var13);
         c<"Æ">(
            var19,
            (class_260)(var5, var7, var9x, var11x, var13x, var15x) -> {
               long var17x = b ^ 96035607348902L;
               c<"Æ">(
                  this,
                  var23,
                  var21,
                  (float)var5,
                  (float)var7,
                  (float)var9x,
                  (float)var11x,
                  (float)var13x,
                  (float)var15x,
                  var12,
                  var10,
                  8997622625653401165L,
                  var17x
               );
            },
            2713043343410398739L,
            var13
         );
      }
   }

   private void C(
      class_4588 var1,
      class_4665 var2,
      float var3,
      float var4,
      float var5,
      int var6,
      float var7,
      float var8,
      float var9,
      int var10,
      float var11,
      float var12,
      float var13,
      int var14,
      float var15,
      float var16,
      float var17,
      int var18
   ) {
      long var19 = b ^ 51742161716490L;
      c<"Æ">(c<"Æ">(var1, var2, var3, var4, var5, 4558485337095064050L, var19), var6, 4561964493546363150L, var19);
      c<"Æ">(c<"Æ">(var1, var2, var7, var8, var9, 4558485337095064050L, var19), var10, 4561964493546363150L, var19);
      c<"Æ">(c<"Æ">(var1, var2, var11, var12, var13, 4558485337095064050L, var19), var14, 4561964493546363150L, var19);
      c<"Æ">(c<"Æ">(var1, var2, var15, var16, var17, 4558485337095064050L, var19), var18, 4561964493546363150L, var19);
   }

   private void ǌ(class_4588 var1, class_4665 var2, double var3, double var5, double var7, double var9, double var11, double var13, int var15) {
      long var16 = b ^ 82378751634661L;
      float var19 = (float)var3;
      float var4 = (float)var5;
      float var20 = (float)var7;
      float var6 = (float)((double)var19 + var9);
      float var21 = (float)((double)var4 + var11);
      float var8 = (float)((double)var20 + var13);
      c<"Æ">(
         this, var1, var2, var6, var4, var20, var15, var6, var21, var20, var15, var6, var21, var8, var15, var6, var4, var8, var15, 1636121069543443996L, var16
      );
      c<"Æ">(
         this,
         var1,
         var2,
         var19,
         var4,
         var20,
         var15,
         var19,
         var4,
         var8,
         var15,
         var19,
         var21,
         var8,
         var15,
         var19,
         var21,
         var20,
         var15,
         1636121069543443996L,
         var16
      );
      c<"Æ">(
         this,
         var1,
         var2,
         var19,
         var4,
         var20,
         var15,
         var19,
         var21,
         var20,
         var15,
         var6,
         var21,
         var20,
         var15,
         var6,
         var4,
         var20,
         var15,
         1636121069543443996L,
         var16
      );
      c<"Æ">(
         this, var1, var2, var6, var4, var8, var15, var6, var21, var8, var15, var19, var21, var8, var15, var19, var4, var8, var15, 1636121069543443996L, var16
      );
      c<"Æ">(
         this,
         var1,
         var2,
         var19,
         var21,
         var20,
         var15,
         var19,
         var21,
         var8,
         var15,
         var6,
         var21,
         var8,
         var15,
         var6,
         var21,
         var20,
         var15,
         1636121069543443996L,
         var16
      );
      c<"Æ">(
         this, var1, var2, var19, var4, var20, var15, var6, var4, var20, var15, var6, var4, var8, var15, var19, var4, var8, var15, 1636121069543443996L, var16
      );
   }

   @Override
   public void drawBox(
      double param1,
      double param3,
      double param5,
      double param7,
      double param9,
      double param11,
      boolean param13,
      boolean param14,
      float param15,
      int param16,
      int param17
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/render/C_95F83B.b J
      // 003: ldc2_w 26742479835201
      // 006: lxor
      // 007: lstore 18
      // 009: aload 0
      // 00a: astore 21
      // 00c: ldc2_w -6190923197055928710
      // 00f: lload 18
      // 011: invokedynamic ì (JJ)[Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_95F83B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 016: new net/minecraft/class_238
      // 019: dup
      // 01a: dload 1
      // 01b: dload 3
      // 01c: dload 5
      // 01e: dload 1
      // 01f: dload 7
      // 021: dadd
      // 022: dload 3
      // 023: dload 9
      // 025: dadd
      // 026: dload 5
      // 028: dload 11
      // 02a: dadd
      // 02b: invokespecial net/minecraft/class_238.<init> (DDDDDD)V
      // 02e: astore 0
      // 02f: astore 20
      // 031: aload 21
      // 033: aload 20
      // 035: ifnonnull 06c
      // 038: ldc2_w -6191090006683046714
      // 03b: lload 18
      // 03d: invokedynamic Í (Ljava/lang/Object;JJ)Lnet/minecraft/class_4604; bsm=org/rusherhack/client/impl/render/C_95F83B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 042: aload 0
      // 043: ldc2_w -6190365408886706007
      // 046: lload 18
      // 048: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/render/C_95F83B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04d: ifne 06a
      // 050: goto 05e
      // 053: ldc2_w -6190458346348748989
      // 056: lload 18
      // 058: invokedynamic ì (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=org/rusherhack/client/impl/render/C_95F83B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05d: athrow
      // 05e: return
      // 05f: ldc2_w -6190458346348748989
      // 062: lload 18
      // 064: invokedynamic ì (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=org/rusherhack/client/impl/render/C_95F83B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 069: athrow
      // 06a: aload 21
      // 06c: ldc2_w -6194941622059374397
      // 06f: lload 18
      // 071: invokedynamic Í (Ljava/lang/Object;JJ)Lnet/minecraft/class_4587; bsm=org/rusherhack/client/impl/render/C_95F83B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: ldc2_w -6193481882215454052
      // 079: lload 18
      // 07b: invokedynamic Æ (Ljava/lang/Object;JJ)Lnet/minecraft/class_4587$class_4665; bsm=org/rusherhack/client/impl/render/C_95F83B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 080: astore 0
      // 081: dload 1
      // 082: aload 21
      // 084: ldc2_w -6180601695915011764
      // 087: lload 18
      // 089: invokedynamic Í (Ljava/lang/Object;JJ)Lnet/minecraft/class_12075; bsm=org/rusherhack/client/impl/render/C_95F83B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e: ldc2_w -6196718393718955981
      // 091: lload 18
      // 093: invokedynamic Í (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/impl/render/C_95F83B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 098: ldc2_w -6195334122596156052
      // 09b: lload 18
      // 09d: invokedynamic Æ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/render/C_95F83B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a2: dsub
      // 0a3: dstore 1
      // 0a4: dload 3
      // 0a5: aload 21
      // 0a7: ldc2_w -6180601695915011764
      // 0aa: lload 18
      // 0ac: invokedynamic Í (Ljava/lang/Object;JJ)Lnet/minecraft/class_12075; bsm=org/rusherhack/client/impl/render/C_95F83B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1: ldc2_w -6196718393718955981
      // 0b4: lload 18
      // 0b6: invokedynamic Í (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/impl/render/C_95F83B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bb: ldc2_w -6180519432446776286
      // 0be: lload 18
      // 0c0: invokedynamic Æ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/render/C_95F83B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5: dsub
      // 0c6: dstore 3
      // 0c7: dload 5
      // 0c9: aload 21
      // 0cb: ldc2_w -6180601695915011764
      // 0ce: lload 18
      // 0d0: invokedynamic Í (Ljava/lang/Object;JJ)Lnet/minecraft/class_12075; bsm=org/rusherhack/client/impl/render/C_95F83B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: ldc2_w -6196718393718955981
      // 0d8: lload 18
      // 0da: invokedynamic Í (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/impl/render/C_95F83B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0df: ldc2_w -6190239341433922532
      // 0e2: lload 18
      // 0e4: invokedynamic Æ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/render/C_95F83B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e9: dsub
      // 0ea: dstore 5
      // 0ec: iload 13
      // 0ee: aload 20
      // 0f0: ifnonnull 14e
      // 0f3: ifeq 14c
      // 0f6: goto 104
      // 0f9: ldc2_w -6190458346348748989
      // 0fc: lload 18
      // 0fe: invokedynamic ì (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=org/rusherhack/client/impl/render/C_95F83B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 103: athrow
      // 104: aload 21
      // 106: ldc2_w -6193157227907055968
      // 109: lload 18
      // 10b: invokedynamic Í (Ljava/lang/Object;JJ)Lnet/minecraft/class_4597$class_4598; bsm=org/rusherhack/client/impl/render/C_95F83B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 110: aload 21
      // 112: dup_x1
      // 113: ldc2_w -6195656805208390006
      // 116: lload 18
      // 118: invokedynamic Æ (Ljava/lang/Object;JJ)Lnet/minecraft/class_1921; bsm=org/rusherhack/client/impl/render/C_95F83B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11d: ldc2_w -6196944130555180859
      // 120: lload 18
      // 122: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_4588; bsm=org/rusherhack/client/impl/render/C_95F83B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 127: aload 0
      // 128: dload 1
      // 129: dload 3
      // 12a: dload 5
      // 12c: dload 7
      // 12e: dload 9
      // 130: dload 11
      // 132: iload 16
      // 134: ldc2_w -6190837421942161829
      // 137: lload 18
      // 139: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;DDDDDDIJJ)V bsm=org/rusherhack/client/impl/render/C_95F83B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13e: goto 14c
      // 141: ldc2_w -6190458346348748989
      // 144: lload 18
      // 146: invokedynamic ì (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=org/rusherhack/client/impl/render/C_95F83B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14b: athrow
      // 14c: iload 14
      // 14e: ifeq 19b
      // 151: aload 21
      // 153: ldc2_w -6193157227907055968
      // 156: lload 18
      // 158: invokedynamic Í (Ljava/lang/Object;JJ)Lnet/minecraft/class_4597$class_4598; bsm=org/rusherhack/client/impl/render/C_95F83B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15d: aload 21
      // 15f: dup_x1
      // 160: ldc2_w -6192378868379945008
      // 163: lload 18
      // 165: invokedynamic Æ (Ljava/lang/Object;JJ)Lnet/minecraft/class_1921; bsm=org/rusherhack/client/impl/render/C_95F83B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16a: ldc2_w -6196944130555180859
      // 16d: lload 18
      // 16f: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_4588; bsm=org/rusherhack/client/impl/render/C_95F83B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 174: aload 0
      // 175: dload 1
      // 176: dload 3
      // 177: dload 5
      // 179: dload 7
      // 17b: dload 9
      // 17d: dload 11
      // 17f: fload 15
      // 181: iload 17
      // 183: ldc2_w -6190533372124722317
      // 186: lload 18
      // 188: invokedynamic Æ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;DDDDDDFIJJ)V bsm=org/rusherhack/client/impl/render/C_95F83B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18d: goto 19b
      // 190: ldc2_w -6190458346348748989
      // 193: lload 18
      // 195: invokedynamic ì (Ljava/lang/Object;JJ)Ljava/lang/IllegalStateException; bsm=org/rusherhack/client/impl/render/C_95F83B.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19a: athrow
      // 19b: return
   }

   private void ҥ(class_4588 var1, class_4665 var2, double var3, double var5, double var7, double var9, double var11, double var13, float var15, int var16) {
      long var17 = b ^ 15336500252687L;
      c<"Æ">(this, var1, var2, (float)var3, (float)var5, (float)var7, (float)(var3 + var9), (float)var5, (float)var7, var16, var15, 3059246731376193764L, var17);
      c<"Æ">(
         this,
         var1,
         var2,
         (float)(var3 + var9),
         (float)var5,
         (float)var7,
         (float)(var3 + var9),
         (float)var5,
         (float)(var7 + var13),
         var16,
         var15,
         3059246731376193764L,
         var17
      );
      c<"Æ">(
         this,
         var1,
         var2,
         (float)(var3 + var9),
         (float)var5,
         (float)(var7 + var13),
         (float)var3,
         (float)var5,
         (float)(var7 + var13),
         var16,
         var15,
         3059246731376193764L,
         var17
      );
      c<"Æ">(
         this, var1, var2, (float)var3, (float)var5, (float)(var7 + var13), (float)var3, (float)var5, (float)var7, var16, var15, 3059246731376193764L, var17
      );
      c<"Æ">(
         this,
         var1,
         var2,
         (float)var3,
         (float)(var5 + var11),
         (float)var7,
         (float)(var3 + var9),
         (float)(var5 + var11),
         (float)var7,
         var16,
         var15,
         3059246731376193764L,
         var17
      );
      c<"Æ">(
         this,
         var1,
         var2,
         (float)(var3 + var9),
         (float)(var5 + var11),
         (float)var7,
         (float)(var3 + var9),
         (float)(var5 + var11),
         (float)(var7 + var13),
         var16,
         var15,
         3059246731376193764L,
         var17
      );
      c<"Æ">(
         this,
         var1,
         var2,
         (float)(var3 + var9),
         (float)(var5 + var11),
         (float)(var7 + var13),
         (float)var3,
         (float)(var5 + var11),
         (float)(var7 + var13),
         var16,
         var15,
         3059246731376193764L,
         var17
      );
      c<"Æ">(
         this,
         var1,
         var2,
         (float)var3,
         (float)(var5 + var11),
         (float)(var7 + var13),
         (float)var3,
         (float)(var5 + var11),
         (float)var7,
         var16,
         var15,
         3059246731376193764L,
         var17
      );
      c<"Æ">(
         this, var1, var2, (float)var3, (float)var5, (float)var7, (float)var3, (float)(var5 + var11), (float)var7, var16, var15, 3059246731376193764L, var17
      );
      c<"Æ">(
         this,
         var1,
         var2,
         (float)(var3 + var9),
         (float)var5,
         (float)var7,
         (float)(var3 + var9),
         (float)(var5 + var11),
         (float)var7,
         var16,
         var15,
         3059246731376193764L,
         var17
      );
      c<"Æ">(
         this,
         var1,
         var2,
         (float)(var3 + var9),
         (float)var5,
         (float)(var7 + var13),
         (float)(var3 + var9),
         (float)(var5 + var11),
         (float)(var7 + var13),
         var16,
         var15,
         3059246731376193764L,
         var17
      );
      c<"Æ">(
         this,
         var1,
         var2,
         (float)var3,
         (float)var5,
         (float)(var7 + var13),
         (float)var3,
         (float)(var5 + var11),
         (float)(var7 + var13),
         var16,
         var15,
         3059246731376193764L,
         var17
      );
   }

   @Override
   public boolean isBuilding() {
      long var1 = b ^ 75169887716211L;
      return c<"Í">(this, -488000918086385671L, var1);
   }

   private static IllegalStateException a(IllegalStateException var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 2378;
      if (d[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])e.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               e.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/render/C_95F83B", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = c[var5].getBytes("ISO-8859-1");
         d[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return d[var5];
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
         throw new RuntimeException("org/rusherhack/client/impl/render/C_95F83B" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (i[var4] != null) {
         return var4;
      } else {
         Object var5 = h[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 22;
               case 1 -> 44;
               case 2 -> 61;
               case 3 -> 58;
               case 4 -> 1;
               case 5 -> 51;
               case 6 -> 18;
               case 7 -> 35;
               case 8 -> 19;
               case 9 -> 62;
               case 10 -> 25;
               case 11 -> 3;
               case 12 -> 26;
               case 13 -> 34;
               case 14 -> 63;
               case 15 -> 49;
               case 16 -> 47;
               case 17 -> 15;
               case 18 -> 54;
               case 19 -> 21;
               case 20 -> 56;
               case 21 -> 53;
               case 22 -> 43;
               case 23 -> 39;
               case 24 -> 33;
               case 25 -> 0;
               case 26 -> 17;
               case 27 -> 36;
               case 28 -> 2;
               case 29 -> 10;
               case 30 -> 31;
               case 31 -> 55;
               case 32 -> 52;
               case 33 -> 38;
               case 34 -> 59;
               case 35 -> 41;
               case 36 -> 40;
               case 37 -> 48;
               case 38 -> 30;
               case 39 -> 16;
               case 40 -> 29;
               case 41 -> 6;
               case 42 -> 23;
               case 43 -> 7;
               case 44 -> 24;
               case 45 -> 28;
               case 46 -> 13;
               case 47 -> 14;
               case 48 -> 11;
               case 49 -> 20;
               case 50 -> 50;
               case 51 -> 37;
               case 52 -> 12;
               case 53 -> 8;
               case 54 -> 9;
               case 55 -> 45;
               case 56 -> 4;
               case 57 -> 46;
               case 58 -> 5;
               case 59 -> 42;
               case 60 -> 27;
               case 61 -> 32;
               case 62 -> 60;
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

            i[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      h[0] = "/*N\u001eE@30LB_T#3\u0007S[\\%6]\u001e^X04\u0007BR[$=[\u001eϼ";
      h[1] = "'\"\u0012]%1,-\u0003\u0012B1!&\u0003]g\u000e9\"\u0010YN%.&\u0014Hb2#";
      h[2] = "\u001d\u0015>#YY\u001d\u0015)\u007fUV\u0007^)aUC\u0000/{4\u0006\u0001";
      h[3] = boolean.class;
      i[3] = "java/lang/Boolean";
      h[4] = "Z|mP\u0011WZ|z\f\u001dX@7z\u0012\u001dMGF-KD\u0006";
      h[5] = "9*\b\u001d;J9*\u001fA7E#a\u001f_7P$\u0010H\u0006n\u0014s,\u0010R%P\b{J\u0005c";
      h[6] = float.class;
      i[6] = "java/lang/Float";
      h[7] = "}jTP6\u007f\u007ft\u001d(9sfwAM:";
      h[8] = int.class;
      i[8] = "java/lang/Integer";
      h[9] = "A)|\u000f1\u001f]3~S+\u000bM05B/\u0003K5o\u000f*\u0007^75S&\u0004J>i\u000f\u0013\u0003^>wH-\u000fc:u@$\u000f\\";
      h[10] = "\u000f\u0014\u001a0D0\u0006\u001a\u0019y\u0007=\u0000\u001a\r{\u001a;B\u000b\u001enL3\u0005\u0015\u00120{:\u0002\u001f\u0012ly6\u001c\u001e\u001bwG:";
      h[11] = "$\u0014B\u0016\n.8\u000e@J\u0010:(\r\u000b[\u0017).HFW\u00156*\bA\u0016;4&\u000bDV\u001c\u000e?\u000fIK";
      h[12] = "r&K}K#y)Z26;j.S{";
      h[13] = "][O\u0010F\u0000][XLJ\u000fG\u0010XRJ\u001a@a\n\f\u0019]\u0004";
      h[14] = "6G:p\u0010\u001d6G-,\u001c\u0012,\f-2\u001c\u0007+}\u007flO@o\u0006-2\u001c\u0007+}\u007flO@`";
      h[15] = "2X4\u0017\u0017\u001a2X#K\u001b\u0015(\u0013#U\u001b\u0000/bq\u000bHGi";
      h[16] = "H5\u001cRL\u0005H5\u000b\u000e@\nR~\u000b\u0010@\u001fU\u000fYN\u0013X\u0010";
      h[17] = "\u000b\u0002+}`\u001b\u0017\u0018)!z\u000f\u0007\u001bb0~\u0007\u0001\u001e8}{\u0003\u0014\u001cbį";
      h[18] = void.class;
      i[18] = "java/lang/Void";
      h[19] = ";!ZA\u001ba;!M\u001d\u0017n!jM\u0003\u0017{&\u001b\u001f_B9";
      h[20] = "n[zR\u00043eTk\u001dg>pR";
      h[21] = "yF=S[{{Xt+Twb[(IW";
      h[22] = "\u0003\u000e6<?*\u0003\u000e!`3%\u0019E!~30\u001e4u'e";
      h[23] = "1BUA\u0017\u00141BB\u001d\u001b\u001b+\tB\u0003\u001b\u000e,x\u0010^LHg";
      h[24] = "\"\n o\u0002# \u0014i\f\t8?\u0011?u\u000e";
      h[25] = "fu";
      h[26] = "=\u001e\u0019o\u0000\u0016=\u001e\u000e3\f\u0019'U\u000e-\f\f $\\s]Hf";
      h[27] = "\u0019'S\nN\u0000\u0019'DVB\u000f\u0003lDHB\u001a\u0004\u001d\u0015\u0010\u0010";
      h[28] = "I8\\|+\u0003U\"^ 1\u0017E!\u001515\u001fC$O|0\u001bV&\u0015 <\u0018B/I|φ";
      h[29] = "n\u000f\u001b/\u001e\u0011\u001b/\u0010 \u000f^f7\u0003'\u0006\u0017\u000e";
      h[30] = double.class;
      i[30] = "java/lang/Double";
      h[31] = "@9L+j`\\#NwptL \u0005fwgJeX`laF%L+Kp[?Bk\u007f";
      h[32] = "\u000bug\bGT~Ul\u0007V\u001b\u0003M\u007f\u0000_Rk";
      h[33] = "\fwE\u0007II\fwR[EF\u0016<REES\u0011M\u0002\u0018\u0014";
      h[34] = "Hyi\u0007t\u001bTck[n\u000fD` Jj\u0007Bez\u0007g\u001eN%IEi\fFg}";
      h[35] = "%c\u0000Jc_'}I)hD8x\u001fPoS";
      h[36] = "Nv%VptNv2\n|{T=2\u0014|nSLcK.%";
      h[37] = "\u0006R\u0017u\r\u001e\u0006R\u0000)\u0001\u0011\u001c\u0019\u00007\u0001\u0004\u001bhWmPC";
      h[38] = "\u0004vx%NU\u0004voyBZ\u001e=ogBO\u0019L>8\u001b";
      h[39] = "\u000e\u0007\u0001\u001950\u000e\u0007\u0016E9?\u0014L\u0016[9*\u0013=A\u0002anD\u0001\u0019V+*?V@\u000e`";
      h[40] = "\u00038\u0005_i&\u00038\u0012\u0003e)\u0019s\u0012\u001de<\u001e\u0002ED<x";
      h[41] = "d:W71Id:@k=F~q@u=Sy\u0000\u0011/i";
      h[42] = "X\u001aBp\u000e\u0000X\u001aU,\u0002\u000fBQU2\u0002\u001aE \u0004kZMU\u0013W-\u00106\u0004I\u0006";
      h[43] = " *Llpn\"4\u0005\u0013o`;=Y,sn!>";
      h[44] = "XL\u0003bO\u001dSC\u0012-.\u0013XH\u0016w";
      h[45] = "+k\u007fd$_~;k\u001eŮ$-1yukF-+\u007fq\u0014";
      h[46] = "-l\u0011l\u0007P<c\u0015vxH,|\u001ar\u0014z}<J$x\u0010:i\u0007o\u001c\u0015}:\u000b\u0015";
      h[47] = "M(SX\u001ek\u0018xG\"e\u0010HaAXT(J/\u0005Y.+\u000e/V\u0013HyN.W\"\u0012s\u0018i_\u001e\u001f*\u001f(:\u001eMz\nt\u0006\u0013\u0014}K\u0011\u0006ADh\u0017-\u000b\u0018C)r,AKSj\u0016)\u0006\u0018_\u0010NrPZK,C+W\u001b.,\u0011{BG\u0012!H|\u0003\"\u0012s\u0018i_\u001e\u001f*\u001f(:\u001fUy\u000fk^\u001a\u0012*\u0003\u0011\u0006ADh\u0017-\u000b\u0018C)r-YHVuN \u0000O\u0017\u0010NrPZK,C+W\u001b.-\txGXJ(N+K\"\u0012s\u0018i_\u001e\u001f*\u001f(:\u001eMz\nt\u0006\u0013\u0014}K\u0011\u0006ADh\u0017-\u000b\u0018C)r,AKSj\u0016)\u0006\u0018_\u0010\u0019p@\u001cW}\u001bt[A.";
      h[48] = "\u007f/\u0011>iL*\u007f\u0005D07>'B8h\t+y\u001cD'\u0006zjIz2X$\u0016";
      h[49] = "ZWTb|>C\u0017\u0010e\u0006fN\u0017\u000bxjT\u0019PS.=\u0003Z\u0019W`~gL\f\u0000g\u00069\u001f\t\u0016d;~_ZP\u001f";
      h[50] = "\u0012.\u0003\u0000kV\u00168X_\u0017\r\u0004=\u0000V{?PyQ\u000f\u0017\u000b\u0018\u007f\u0018Ci\u0012\u000b/\u00031t\u0019W9\u0012Om\n\u0007\"`RfV\u00113\u001eKu\u0006\nA\u001b^tY\u0015\u007f\u001fH/\u0006i";
      h[51] = "\u0012\f]^\u001f6J\u001eC\t`n\u001e\b\\R\f\\JL\u0006\f]\u000b\u0010\u0005\u0002M\u0012u\t\u0016RV`";
      h[52] = "e\u0002\u0010 WU0R\u0004Zȅ.:\u0007\u0002g\u001fN=\u0006\u0010<";
      h[53] = "\u00063\t553\u00037\u0007pNȤ8b\u001egt\"BmA|s";
      h[54] = "\u007f@\b\u001eX={VSA$fiS\u000bHHT=\u0016S\u0010$zv\u0013\u0014W@lcD\u0013/";
      h[55] = "}k\"P\u001a;(;6*҇@x\"0PPxzltQ*{>l'\u001bL)~m&*I1|*9TP\",1KI[~: 5PH.!R([\u001480,1HD#B1:\u0014R2<()DI@!#uRX>80%I*#3l3XT: <(*\u0016#(*.\u0016\u001bz/kK\u0017Q)?(/\u0012\u0016z3R KP~;?\"OK#B";
      h[56] = " \u000bGw\nlu[S\rɀ\u0017%BUw@/'\f\u0011v:,c\fB<\\~#\rC\r\u0006tuJK1\u000b-r\u000b.1Y}gW\u0012<\u0000z&2\u0012nPoz\u000e\u001f7W.\u001f\u000fUdGm{\n\u00127K\u0017#QDu_+.\bC4:+|XVh\u0006&%_\u0017\r\u0006tuJK1\u000b-r\u000b.0A~bHJ5\u0006-n2\u0012nPoz\u000e\u001f7W.\u001fYOw\u0004nr[KlY\u0017";
      h[57] = "i\rX9;\\l\u0019\u0000.\u000bȰ\u000b\u0017\u0018?zT6\u000e\u0003ya$";
      h[58] = "ru#xL\u007f'%7\u0002Ƹ\u0004w<1x\u0006<uruy|?1r&3\u001amqs'\u0002\u001fus48|\u0006f#/Ja\r:5>4x\u001ej.L)sB|?20`\u0012gM/;<\u0004v36(l\u001f\u0004.=tz\u000ez7.$a|g<r2p\u0002~/\")\u0002A\u007f$10fD8w=Ji\u001d~s5'k\u0019e.L";
      h[59] = "HH-P8<\u0010Z3\u0007GoH](W\u00108\u0012\ru;$p\u0017H>E=cGS";
      h[60] = "m3\nQ|A8c\u001e+Ѳ:ki\f@3Xks\nD";
      h[61] = "ix`O\u00007<(t5ǉL6}r\bH,1|`S";
      h[62] = "\u001a\u001fU\u0013\"a\u001a\u0005S\u0017]fN\u0000Z\u001f1T\u001cA\u000bDe\u0003\u0013\u0006[\u0000c2\u001f@\nH]2N\fPA9cQ\u0015Zxd`L\u0017E\u001adzJ\u0013:";
      h[63] = "?\u0016oh[@jF{\u0012Ά;y\u00139o\u0011\u0006`S}h";
      h[64] = ".&>[S\u000f{v*!ϛt(|8J\u001c\u0016(f>N";
      h[65] = "LJF>hE\u0019\u001aRDƎ>J\u0010@/'\\J\nF+X";
      h[66] = "z)gK]1~?<\u0014!jl:d\u001dMX8\u007f<F!s?,h\u0016A~k vzJn{x}\u0017Hj`%\u0004";
      h[67] = "_}O \u001boQ{B3g9T\u007f\u001a10i\u000e#Neg=Z#\u0003!_3\\.\u0010";
      h[68] = "XPC\u001fo{\r\u0000Weз\u0000\u0007UQX'`\u0000TC\u0003";
      h[69] = "E}$\u0014wSShs\u0013\u000fRQsx\fc`\r?)klF\u0002wj\u0015uURl\u0018\b~\tD}f\u0011mY_\u000f{\u001a1ONqb\taT<vjWpOX`\u007f\u0000w7";
      h[70] = "I\\\u0002/.\u000bZ\u0019\n5\u0013UI\t\u0003#D\u0005\u0013\\Xp\u0013CEU\r=+Q\u0018\b\u0016";
      h[71] = "j~v}2\u00162lh*MEjksz\u001a\u00120;-\u0016.Z5~eh7Iee";
      h[72] = ";rSV\u001e+)/\u000eMlv.c\u0002[\u0000Dz'X\u0002W\u0013~d\u000bA\u0016w{#XMl";
      h[73] = "\u007f\u0012DV\"^{\u0004\u001f\t^\u0005i\u0001G\u000027=E\u0017V^\u001c:\u0017K\u000b>\u0011n\u001bUg5\u0001~C^\n7\u0005e\u001e'";
      h[74] = "\u0017Q\u0017\u001f\"m\u001fU\u0015\u0017Nώs\tN\r3nNN\u000e^u\u0015";
      h[75] = "6eK6 74+\u000f7ZjaiP+6X1+\u0000vf\u000f7i\u000e kie)\u000f!Z3o\u007fH)f>6x\tLflfmUpk5a,0p9etp\f}`b5\u0015\n<!uv-\bret\f";
      h[76] = "E wQBN\u0010pc+җ5@%|V\t\b\u0007e/\u0010";
      h[77] = "y&\u0003m(vh)\u0007wWnx6\bs;\\)vY)W6n#\u0015n33)p\u0019\u0014";
      h[78] = "FN3+\u0006F\u000f\u001aktjZvN .\u0012HGBf\u007fZvF\u0004;7TGJBj\u007fj";
      h[79] = "\u00127\u00053`2\u00173\u000bv\u001bһ,f\u0012a!#ViMz&";
      h[80] = "r3L\u0000\u001d}#,U\n$|.\"\\\rHN|c\rP\u001b\u0019|;VP[csdMW$(3b\u0004SYt~$\fj";
      h[81] = "\n\u0007)u\u00156\u0019B!o(h\nR(y\u007f8P\u0007s$(<W]1n\u0015{\u0017\u000ew";
      h[82] = "{\u0015@)\tI.ETSɰ2}OF8FP}U@<";
      h[83] = ")M\nI\u0015\u0011|\u001d\u001e3@j,H\u0001N^Wk\bR\b";
      h[84] = "\u0018\u0006~K<u\u001d\u0002p\u000eGէ&Wi\u0019}d\\X6\u0002z";
      h[85] = "]\u000fF[6=\b_R!j<\u000bIeFvF\u0001G\u0011Yt8\u0018TAB\u0006%\u0013\bWSx<\u0000XL!e7\\N]_|$\fU/Bwx\u001aDQ[d(\u00016LP8>\u0010HUCh%bU^\u001f~4\u001cLMOeFX\nM\\}{\u001fJ\u001e\u001a\u0006|^TRZ;;\u001e\u0007\u0014!:%\bNJ\u001d7|\u000f\u000f/\u001c}/\u001fLK\u0019:|\u00136\u0012Zo;\u0018R\u0017\u001d<7b]N[8?\u000f_J@eF";
      h[86] = "(*\u0000t\u001cU,<[+`\u000e>9\u0003\"\f<j|Z}`Qo'\u001e>]\u0016/tXE";
      h[87] = "|\b>\u0016F;\"\\/Uz/rU0\u0007-\u007f(\u0000dQz +]4VJ3nU.";
      h[88] = "4\u0004wi>J#W}h\u0004\u001f?A&wh-h\u0007x ?z>Q-i{\u0007/^)s\u0004";
      h[89] = "\u0010zrh\"_E*f\u0012Ħ$U${hkTO?{o";
      h[90] = "\u0002y\u000e/\u000e\u001f^4H'7\u0007^uRp[5\f4\u0003,\bb\u0002y\u000e/\u000e\u001f^4H'7";
      h[91] = ":\u0004Go)i-WMn\u00137=P\u0012zD`c\u0002M\u0016}20TLxn6;@";
      h[92] = "n,,%(58-eb\u0017,\u0003hw1o;?e.6.";
      h[93] = "\n~\u0016\u0003hQ\u000f}\u000e\u0001U\u000e\u001c:\u0010\u00029<K}O[mkJ:N\td\r\u0018zO\bU";
      h[94] = ")S\u0002\u0017\u0002A\u007fRKP=O9O:\u000eQL8UP\u0003XH!+W\u0011\u0005T{@\u0001\u0010L\u0013D";
      h[95] = ")yH>,\u007f|)\\Dȵ\u0004,0Z>f<.~\u001e?\u001c?j~Muzm*\u007fLD\u007fu(8S:ffx#!'m:n2_>~ju@B5\"|d>[&rg\u0016}Z-a~rx\u001d~m\u0004u1\u001f<nzl\"O'\u001cgg~Y6b~t.BD\u007fu(8S:ffx#!ygmk:E| >g@B5\"|d>[&rg\u0016#Pzdvh:C*\u007f\u0004u1\u001f<nzl\"O'\u001c9m)\\>x<*zPD\u007fu(8S:ffx#!'m:n2_>~ju@B5\"|d>[&rg\u0016}Z-a~rx\u001d~m\u0004}![zei\u007f%@'\u001c";
      h[96] = "U_+zpX\t\u0012mrI@\tSw%%r[\u0012&yy%UBg(pA\u0004]~\"I";
      h[97] = " \u000b%*u\u0003,\u0015#(\u0018Z&\u000e\u001a-{Y4\u0010& \"^uu&rrK)I++u\nL";
      h[98] = "jHe\u001bv:<I,\\I!\u0007\f>\u000f14;\u0001g\bp";
      h[99] = "s^6V\u0006ZvZ8\u0013}\u0381M\u000f!\u0004GK7\u0000~\u001f@";
      h[100] = "\rz-\u0001RC\u001e~&\u0015hH\u000em!\u000f\u0004z\\+pQR-\f!+\u0015TWRu:Vh";
      h[101] = "\u0000Y\u001df80\u0002\u000b\u0013dZ==\u000b\u001em\"*\u0001\u0006Gjc";
      h[102] = "By<ercP$a~\u0000>Whmhl\f\u0003,718[\u0007odrz?\u0002(7~\u0000";
      h[103] = "=\u0014\f{I}.Q\u0004at#=A\rw#sg\u0014Y#t,$M\u0002dIt6SU";
      h[104] = "\u001d2C\u0005\\3\u001f|\u0007\u0004&nJ>X\u0018J\\\u0019{\tB\u0017\u000b\u001c>\u0006\u0013\u0017mN~\u0007\u0012&6I\"Y\u001dY4\u001b,[\u007f\u001c{\\8BG\u001e5\u001898";
      h[105] = "\u0012d<\u0011x(\u0015e.J\u00000\b?%Ak4rd$Fx-Ni}A9HN;-TetCb*\u0015\u0000t\u00112?I<yH5~,`%H*.Mk&\ffG\u0011n(\u0013:8\u0013<&\u0011XzB`)\u0010'x\u0010n+r";
      h[106] = "O5mi>gJ1c,Eɜqdz;\u007fv\u000bk% x";
      h[107] = "Xf_\u0001v6Ii[\u001b\t.YvT\u001fe\u001c\b7\fF\tvOcI\u0002ms\b0Ex";
      h[108] = "l\u001f\u0019VZ<v\u0004\u0019Q#){\u0004\u0019KO\u001b)CE\u0013\u001cL/\u001b\u0016G\\./\u0001\u0010C#vf\u0003\u0003V\u001bt(G\u0002,";
      h[109] = "p\u0010Yv^^cUQlc\u0000pEXz4P*\u0010\f/c\u0013 \u0017\u0000j\u001f\u0012qMA";
      h[110] = "5et?\"%cd=x\u001d?X!/+e+d,v,$";
      h[111] = "\u0001\u0007,&_F\u0012B$<b\u0018\u0001R-*5H[\u0007vvb\u0017\u0018^\"9_O\n@u";
      h[112] = "YeE\u0012ZF\f5Qh\u038b=\u001ddJ\u000eW\u0007\u0018gR\f";
      h[113] = "\u0012\u0000\u0005\u0014N\u0003\b\u001b\u0005\u00137\u0016\u0005\u001b\u0005\t[$R]T_\fs\u0003\u0006\u001fPN\u001e\u0001\u0002\u0004\r7";
      h[114] = "?\ro\u0004l\u001dj]{~Λf9Wi\u0015#\u00049Mo\u0011";
      h[115] = "FJ\u0018\u0016\u000f\u007f\u0014O\f\u0011j/NY\u0010\u0005=\u007f\u0014\u0005KWj(QX\u000b\fTzTL\f";
      h[116] = "YcP\u0016S\u0012\u0005.\u0016\u001ej\n\u0005o\fI\u00068W.]\u0015So\u0002|]S\u0016W\fzP@j^\u0018/T\u0017\u0017\u0002Ui\\.";
      h[117] = "V\u000fbo<\u001e\nB$g\u0005\u0006\n\u0003>0i4XBol=c\u000e\u00012(`]\\\u0004&/\u0005R\u0017Cfnx\u000eZ\u0005nW";
      h[118] = ")e9(\"Hqw'\u007f]\u001b)p</\nLs `C>\u0004ve*='\u0017&~";
      h[119] = "p0G\"d\u0014u4Ig\u001fѠNaPp%\u00054n\u000fk\"";
      h[120] = "N\u0017DI\n|LEJKhrsEGB\u0010fOH\u001eEQ";
      h[121] = "+\nB\u0016:))XL\u0014X&\u0016XA\u001d 3*U\u0018\u001aa";
      h[122] = "*-]\u0013QS/9\u0005\u0004aǏH7\u001d\u0015\u0010[u.\u0006S\u000b+#3\u001dV\u0018F!7\u0006\u000ba";
      h[123] = "\u001fi:o\u0005\u000eG{$8zV\u0013m;c\u0016dG)a=D3\u001d`e|\bM\u0004s5gz";
      h[124] = "\u0016{{;]!C+oAնZ\u0010!}*\u00128\u0010;{.";
      h[125] = "c\u001f2ce\u0019aQvb\u001fD4\u0013)~svb^u \"!d\u0014 deEaSsh\u001f\u001b)\u00143c'\u0019gP2\u0019";
      h[126] = "r\u0010_a\u0004\u0007'@K\u001bԮ|tJYpK\u001etP_t4";
      h[127] = "\u0018\u0004g\tz7\u001aJ#\b\u0000jO\b|\u0014lX\u001dI&B0\u000f\u001e\u0017v\u000be3\u0013NqJ\u00005R\u000ff\t87\u001cKgs";
      h[128] = "oB;Pt7:\u0012/*\tLi\u0018=A;.i\u0002;E";
      h[129] = "i}VF'6m+DYZĦ\u0002qO^\"13}\t\u000fj\u000f2;TGd>>}\u0005\u000fZ";
      h[130] = "\u000f\"\u0012\u0010y\u000e\u0010+KE\u0014\u0013\u0002G\u0010\u0013%\u000fSw\u0007@/\u000e";
      h[131] = "\u001c>ol)0\u001elanK)F*jd/.S=\u000f0%/@2p2w!BP";
      h[132] = "~a\u00051K'+1\u0011KѺ\\ `\t+Fl3%\u00011";
      h[133] = "\"?K\u0003\u0016;z-UTic.;J\u000f\u0005Qz\u007f\u0010QU\u0006 6\u0014\u0010\u001bx9%D\u000bi";
      h[134] = "B\u0017#\f4{\u0017G7vǐ\u0000G^1\f~8E\u0010u\r\u0004;\u0001\u0010&GbiA\u0011'v8c\u0017V/J5:\u0010\u0017JJgj\u0005KvG>mD.v\u0015nx\u0018\u0012{Li9}\u0012)\u001c|eA\u001fp\u001b=\u0000AM \u000ea<L\u0014'O\u0004<\u001eD2\u001381GCsv9{\u0014S0\u0012<<G_JJgj\u0005KvG>mD.!\u0017~>\u0004C#\u0013ec}";
      h[135] = ":J@j!V(\u0017\u001dqS\u000b/[\u0011g?9{\u001fK>on\u007f\\\u0018})\nz\u001bKqS";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = h[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4]);
            h[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field c(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field d(Class var0, String var1, Class var2) {
      Field var3 = c(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = d(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field g(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               h[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     h[var4] = var13;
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
               var12 = f(3156306821726611L, 0L);
            }
         }
      }
   }

   private static Method c(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method d(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = c(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = d(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method h(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = f(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = c(var23, var10, var15, var13, var14);
            if (var26 != null) {
               h[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f(3156306821726611L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = d(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     h[var4] = var19;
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
               var23 = f(3156306821726611L, 0L);
            }
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 205 && var8 != 211 && var8 != 229 && var8 != 'S') {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 198) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 236) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 205) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 211) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 229) {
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

   private static Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = b(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/render/C_95F83B" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
