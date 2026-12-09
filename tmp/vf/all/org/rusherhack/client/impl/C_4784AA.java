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
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_11661;
import net.minecraft.class_11684;
import net.minecraft.class_151;
import net.minecraft.class_1799;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_265;
import net.minecraft.class_4587;
import org.rusherhack.client.api.render.IRenderer3D;
import org.rusherhack.client.impl.render.C_A9D0D1;
import org.rusherhack.local.LocalAccess;

public class C_4784AA {
   private static class_11684 ǔ;
   private static final C_A9D0D1 Զ;
   private List<class_1799> Ѥ;
   private static final class_11661 Ӆ;
   public final class_2338 ȷ;
   private static boolean Ɵ;
   private static final long a = C_D10D50.a(-8620649797444677589L, -8774496611017852603L, MethodHandles.lookup().lookupClass()).a(254817061019674L);
   private static final long f;
   private static final Object[] g = new Object[120];
   private static final String[] h = new String[120];

   public void М(class_4587 var1) {
      long var2 = a ^ 118928045384090L;
      C_4784AA var12 = this;
      class_243 var5 = b<"s">(
         b<"s">(b<"X">(b<"ã">(299999893285578865L, var2), 299353265099724979L, var2), 297468567117865164L, var2), 301117452378395342L, var2
      );
      double var6 = 0.0;
      double var8 = 0.0;
      String var10000 = b<"ù">(298364433195632511L, var2);
      double var10 = 0.5;
      String var4 = var10000;
      Iterator var23 = b<"s">(b<"X">(this, 301049591023975419L, var2), 304852765094482542L, var2);

      while (true) {
         Iterator var24 = var23;

         class_1799 var13;
         while (true) {
            if (!b<"s">(var24, 298129130850598290L, var2)) {
               return;
            }

            class_1799 var25 = var13 = (class_1799)b<"s">(var23, 297907122232621201L, var2);

            try {
               if (!b<"s">(var25, 299570848170119499L, var2)) {
                  break;
               }

               var24 = var23;
            } catch (class_151 var22) {
               throw b<"ù">(var22, 299892000948662717L, var2);
            }
         }

         double var14 = (double)b<"s">(b<"X">(var12, 301676022632664035L, var2), 298761042491717495L, var2) + var6;
         double var16 = (double)b<"s">(b<"X">(var12, 301676022632664035L, var2), 299918323663285462L, var2) + 0.8 - var8;
         double var18 = (double)b<"s">(b<"X">(var12, 301676022632664035L, var2), 297603262091034600L, var2) + var10;
         b<"ù">(
            var1,
            var13,
            var14 - b<"X">(var5, 298549568266425542L, var2),
            var16 - b<"X">(var5, 305025003708570085L, var2),
            var18 - b<"X">(var5, 298271916704624182L, var2),
            0.25F,
            b<"s">(b<"X">(var12, 301676022632664035L, var2), 298214236935091328L, var2),
            304449928983440762L,
            var2
         );
         double var26 = var6 += 0.15;

         double var10001;
         label63: {
            label64: {
               try {
                  double var29;
                  var27 = (var29 = var26 - 1.0) == 0.0 ? 0 : (var29 < 0.0 ? -1 : 1);
                  if (var4 != null) {
                     break label64;
                  }

                  if (var27 < 0) {
                     continue;
                  }
               } catch (class_151 var21) {
                  throw b<"ù">(var21, 299892000948662717L, var2);
               }

               var6 = 0.0;
               var28 = var8 += 0.15;

               try {
                  var10001 = 1.0;
                  if (var4 != null) {
                     break label63;
                  }

                  double var30;
                  var27 = (var30 = var28 - 1.0) == 0.0 ? 0 : (var30 < 0.0 ? -1 : 1);
               } catch (class_151 var20) {
                  throw b<"ù">(var20, 299892000948662717L, var2);
               }
            }

            if (var27 < 0) {
               continue;
            }

            var8 = 0.0;
            var28 = var10;
            var10001 = 0.15;
         }

         var10 = var28 + var10001;
         if (var4 != null) {
            return;
         }
      }
   }

   public List<class_1799> Ϊ() {
      long var1 = a ^ 77123994538978L;
      ArrayList var4 = new ArrayList();
      String var10000 = b<"ù">(8528738874784412935L, var1);
      Iterator var8 = b<"s">(b<"X">(this, 8526898545887332739L, var1), 8521698862932090902L, var1);
      String var3 = var10000;

      while (b<"s">(var8, 8528411228515717098L, var1)) {
         class_1799 var6;
         class_1799 var9 = var6 = (class_1799)b<"s">(var8, 8528211298206452457L, var1);

         label25: {
            try {
               boolean var10 = b<"s">(var9, 8525419749290828595L, var1);
               if (var3 != null) {
                  break label25;
               }

               if (var10) {
                  continue;
               }
            } catch (class_151 var7) {
               throw b<"ù">(var7, 8525670479592997829L, var1);
            }

            b<"s">(var4, var6, 8527134490040361908L, var1);
         }

         if (var3 != null) {
            break;
         }
      }

      return var4;
   }

   public boolean Ո(Predicate<class_1799> var1) {
      long var2 = a ^ 138284495308357L;
      String var10000 = b<"ù">(-6630687120734150496L, var2);
      Iterator var7 = b<"s">(b<"s">(this, -6633473153112574051L, var2), -6637149064425228879L, var2);
      String var4 = var10000;

      while (b<"s">(var7, -6630359458409801139L, var2)) {
         class_1799 var6 = (class_1799)b<"s">(var7, -6630018703605538994L, var2);
         int var8 = b<"s">(var1, var6, -6629505132466426071L, var2);

         while (var8 != 0) {
            var8 = 2 ^ 3;
            int var10002 = 2 ^ 3;
            if (var4 == null) {
               return (boolean)var8;
            }
         }
      }

      boolean var9 = true;
      return false;
   }

   public int І() {
      long var1 = a ^ 46721154610720L;
      int var10000 = 5 >> 3;
      boolean var10002 = true;
      int var4 = var10000;
      String var8 = b<"ù">(-3198041122370203451L, var1);
      Iterator var7 = b<"s">(b<"X">(this, -3199863240855753663L, var1), -3206198250919672364L, var1);
      String var3 = var8;

      label32:
      while (true) {
         byte var9 = b<"s">(var7, -3199406722863109592L, var1);

         while (var9 != 0) {
            try {
               var9 = b<"s">((class_1799)b<"s">(var7, -3199765036301078741L, var1), -3201482858442340623L, var1);
               if (var3 != null) {
                  return var9;
               }

               if (var3 != null) {
                  continue;
               }
            } catch (class_151 var6) {
               throw b<"ù">(var6, -3201170398939814393L, var1);
            }

            if (var9 == 0) {
               continue label32;
            }

            var4++;
            if (var3 == null) {
               continue label32;
            }
            break;
         }

         return var4;
      }
   }

   public boolean ş() {
      long var1 = a ^ 30440525154445L;
      return b<"s">(b<"s">(this, 7870406742745200981L, var1), 7869440131985428534L, var1);
   }

   public int ѵ() {
      long var1 = a ^ 94266255487218L;
      return b<"ù">(b<"s">(b<"ã">(1532623245813855622L, var1), 1533079764661889471L, var1), 0.25F, 1533653835466040969L, var1);
   }

   public static void ǝ() {
      long var0 = a ^ 131376889991909L;
      String var2 = b<"ù">(3988812172355875840L, var0);

      int var10000;
      label22: {
         try {
            var10000 = b<"ã">(3987955740005752208L, var0);
            if (var2 != null) {
               break label22;
            }

            if (var10000 == 0) {
               return;
            }
         } catch (class_151 var3) {
            throw b<"ù">(var3, 3987503683116761794L, var0);
         }

         b<"s">(b<"ù">(3982941879618189843L, var0), 3986240014437163520L, var0);
         b<"s">(b<"ã">(3988903135893965739L, var0), 3988191179777740073L, var0);
         b<"s">(b<"s">(b<"s">(b<"ã">(3987597749813713678L, var0), 3983085026219324614L, var0), 3988432648502571470L, var0), 3989604065878766703L, var0);
         b<"s">(b<"s">(b<"s">(b<"ã">(3987597749813713678L, var0), 3983085026219324614L, var0), 3988396377941774218L, var0), 3989604065878766703L, var0);
         b<"s">(b<"s">(b<"s">(b<"ã">(3987597749813713678L, var0), 3983085026219324614L, var0), 3982794287262834896L, var0), 3982707422066552794L, var0);
         var10000 = 3 >> 2;
         boolean var10002 = true;
      }

      b<"m">((boolean)var10000, 3987955740005752208L, var0);
   }

   private static class_11684 Ԉ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_4784AA.a J
      // 03: ldc2_w 124224190485410
      // 06: lxor
      // 07: lstore 0
      // 08: ldc2_w 3899022224444994887
      // 0b: lload 0
      // 0c: invokedynamic ù (JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_4784AA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 2
      // 12: ldc2_w 3898972959536422053
      // 15: lload 0
      // 16: invokedynamic ã (JJ)Lnet/minecraft/class_11684; bsm=org/rusherhack/client/impl/C_4784AA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: aload 2
      // 1c: ifnonnull e5
      // 1f: ifnonnull dc
      // 22: goto 2f
      // 25: ldc2_w 3896021591101768581
      // 28: lload 0
      // 29: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_4784AA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e: athrow
      // 2f: new net/minecraft/class_11684
      // 32: dup
      // 33: ldc2_w 3899107664575449836
      // 36: lload 0
      // 37: invokedynamic ã (JJ)Lnet/minecraft/class_11661; bsm=org/rusherhack/client/impl/C_4784AA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: ldc2_w 3896120007522261577
      // 3f: lload 0
      // 40: invokedynamic ã (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/C_4784AA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45: ldc2_w 3897655084699255447
      // 48: lload 0
      // 49: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_776; bsm=org/rusherhack/client/impl/C_4784AA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e: ldc2_w 3896120007522261577
      // 51: lload 0
      // 52: invokedynamic ã (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/C_4784AA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: ldc2_w 3891608422090143105
      // 5a: lload 0
      // 5b: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_4599; bsm=org/rusherhack/client/impl/C_4784AA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60: ldc2_w 3899771872190132361
      // 63: lload 0
      // 64: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_4597$class_4598; bsm=org/rusherhack/client/impl/C_4784AA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69: ldc2_w 3896120007522261577
      // 6c: lload 0
      // 6d: invokedynamic ã (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/C_4784AA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72: ldc2_w 3897779935115780839
      // 75: lload 0
      // 76: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_11697; bsm=org/rusherhack/client/impl/C_4784AA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b: ldc2_w 3896120007522261577
      // 7e: lload 0
      // 7f: invokedynamic ã (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/C_4784AA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 84: ldc2_w 3891608422090143105
      // 87: lload 0
      // 88: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_4599; bsm=org/rusherhack/client/impl/C_4784AA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8d: ldc2_w 3891881706833224087
      // 90: lload 0
      // 91: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_4618; bsm=org/rusherhack/client/impl/C_4784AA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 96: ldc2_w 3896120007522261577
      // 99: lload 0
      // 9a: invokedynamic ã (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/C_4784AA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9f: ldc2_w 3891608422090143105
      // a2: lload 0
      // a3: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_4599; bsm=org/rusherhack/client/impl/C_4784AA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a8: ldc2_w 3899737775885225677
      // ab: lload 0
      // ac: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_4597$class_4598; bsm=org/rusherhack/client/impl/C_4784AA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b1: ldc2_w 3896120007522261577
      // b4: lload 0
      // b5: invokedynamic ã (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/C_4784AA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ba: ldc2_w 3896829520591130184
      // bd: lload 0
      // be: invokedynamic X (Ljava/lang/Object;JJ)Lnet/minecraft/class_327; bsm=org/rusherhack/client/impl/C_4784AA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c3: invokespecial net/minecraft/class_11684.<init> (Lnet/minecraft/class_11661;Lnet/minecraft/class_776;Lnet/minecraft/class_4597$class_4598;Lnet/minecraft/class_11697;Lnet/minecraft/class_4618;Lnet/minecraft/class_4597$class_4598;Lnet/minecraft/class_327;)V
      // c6: ldc2_w 3898972959536422053
      // c9: lload 0
      // ca: invokedynamic m (Lnet/minecraft/class_11684;JJ)V bsm=org/rusherhack/client/impl/C_4784AA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cf: goto dc
      // d2: ldc2_w 3896021591101768581
      // d5: lload 0
      // d6: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_4784AA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // db: athrow
      // dc: ldc2_w 3898972959536422053
      // df: lload 0
      // e0: invokedynamic ã (JJ)Lnet/minecraft/class_11684; bsm=org/rusherhack/client/impl/C_4784AA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e5: areturn
   }

   public void Ĳ(IRenderer3D var1) {
      long var2 = a ^ 71396920030829L;
      C_4784AA var4 = this;
      class_2338[] var7;
      int var6 = (var7 = b<"s">(this, 6039717285523522095L, var2)).length;
      int var10000 = 5 >> 3;
      boolean var10002 = true;

      for (int var5 = var10000; var10000 < var6; var10000 = var5) {
         class_2338 var9 = var7[var5];
         class_265 var8 = b<"s">(
            b<"s">(b<"X">(b<"ã">(6043545468134850438L, var2), 6038337022465447150L, var2), var9, 6042255448467215922L, var2),
            b<"X">(b<"ã">(6043545468134850438L, var2), 6038337022465447150L, var2),
            var9,
            6043745779593231496L,
            var2
         );
         double var10 = (double)b<"s">(var9, 6039966262868172928L, var2);
         double var10003 = (double)b<"s">(var9, 6043455651114187553L, var2);
         double var10004 = (double)b<"s">(var9, 6041121857129064479L, var2);
         int var10005 = 3 & 4;
         boolean var10007 = true;
         int var10006 = 5 >> 2;
         int var10008 = 5 >> 2;
         var5++;
         b<"s">(
            var1, var8, var10, var10003, var10004, (boolean)var10005, (boolean)var10006, b<"s">(var4, 6038441492098633653L, var2), 6042432882915405387L, var2
         );
      }
   }

   public C_4784AA(class_2338 var1, List<class_1799> var2) {
      long var3 = a ^ 77935755688344L;
      super();
      this.ȷ = var1;
      b<"z">(this, var2, 6642705863514317817L, var3);
   }

   public void σ(List<class_1799> var1) {
      long var2 = a ^ 116840963114102L;
      b<"z">(this, var1, 2432380769612504599L, var2);
   }

   public List<class_1799> Ȯ() {
      long var1 = a ^ 56300129232069L;
      return b<"X">(this, 104378960222142116L, var1);
   }

   static {
      long var5 = a ^ 101109719926264L;
      a();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var5 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)((int)(var5 << var1 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = 8137406489528564468L;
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
      long var8 = ((long)var4[0] & 255L) << 56
         | ((long)var4[1] & 255L) << 48
         | ((long)var4[2] & 255L) << 40
         | ((long)var4[3] & 255L) << 32
         | ((long)var4[4] & 255L) << 24
         | ((long)var4[5] & 255L) << 16
         | ((long)var4[6] & 255L) << 8
         | (long)var4[7] & 255L;
      byte var10001 = -1;
      f = var8;
      Ӆ = new class_11661();
      class_11661 var9 = b<"ã">(-6897752328983913290L, var5);
      boolean var10004 = true;
      int var10005 = 1;
      var10005 = 3 >> 2;
      boolean var10007 = true;
      Զ = new C_A9D0D1(var9, (boolean)var10005, -1, (boolean)var10005);
      b<"m">(null, -6899017437270111489L, var5);
      int var7 = 3 & 4;
      boolean var10 = true;
      b<"m">((boolean)var7, -6898041196859798899L, var5);
   }

   public boolean Ǣ(class_2338 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_4784AA.a J
      // 03: ldc2_w 104325749286872
      // 06: lxor
      // 07: lstore 2
      // 08: aload 0
      // 09: astore 5
      // 0b: ldc2_w 172880710785335613
      // 0e: lload 2
      // 0f: invokedynamic ù (JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_4784AA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14: aload 5
      // 16: ldc2_w 172399928413180826
      // 19: lload 2
      // 1a: invokedynamic s (Ljava/lang/Object;JJ)[Lnet/minecraft/class_2338; bsm=org/rusherhack/client/impl/C_4784AA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f: dup
      // 20: astore 7
      // 22: arraylength
      // 23: istore 6
      // 25: astore 4
      // 27: bipush 5
      // 28: bipush 3
      // 29: ishr
      // 2a: bipush 1
      // 2b: dup
      // 2c: pop2
      // 2d: dup
      // 2e: istore 0
      // 2f: iload 6
      // 31: if_icmpge 8e
      // 34: aload 7
      // 36: iload 0
      // 37: aaload
      // 38: aload 1
      // 39: ldc2_w 178778862761142680
      // 3c: lload 2
      // 3d: invokedynamic s (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_4784AA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42: aload 4
      // 44: ifnonnull 92
      // 47: goto 54
      // 4a: ldc2_w 174335160867272703
      // 4d: lload 2
      // 4e: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_4784AA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: athrow
      // 54: aload 4
      // 56: ifnonnull 8b
      // 59: goto 66
      // 5c: ldc2_w 174335160867272703
      // 5f: lload 2
      // 60: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_4784AA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65: athrow
      // 66: ifeq 87
      // 69: goto 76
      // 6c: ldc2_w 174335160867272703
      // 6f: lload 2
      // 70: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_4784AA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75: athrow
      // 76: bipush 4
      // 77: bipush 5
      // 78: ixor
      // 79: dup
      // 7a: dup
      // 7b: pop2
      // 7c: ireturn
      // 7d: ldc2_w 174335160867272703
      // 80: lload 2
      // 81: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_4784AA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 86: athrow
      // 87: iinc 0 1
      // 8a: iload 0
      // 8b: goto 2f
      // 8e: bipush 0
      // 8f: bipush 1
      // 90: dup
      // 91: pop2
      // 92: ireturn
   }

   public class_2338[] Ӿ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_4784AA.a J
      // 003: ldc2_w 94449834794313
      // 006: lxor
      // 007: lstore 1
      // 008: aload 0
      // 009: astore 4
      // 00b: ldc2_w 4104812342376709036
      // 00e: lload 1
      // 00f: invokedynamic ù (JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_4784AA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 014: ldc2_w 4105850870699988130
      // 017: lload 1
      // 018: invokedynamic ã (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/C_4784AA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01d: ldc2_w 4100649017941229514
      // 020: lload 1
      // 021: invokedynamic X (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/C_4784AA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 026: aload 4
      // 028: ldc2_w 4106435627421660976
      // 02b: lload 1
      // 02c: invokedynamic X (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=org/rusherhack/client/impl/C_4784AA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 031: ldc2_w 4104963322585484654
      // 034: lload 1
      // 035: invokedynamic s (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2586; bsm=org/rusherhack/client/impl/C_4784AA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03a: astore 0
      // 03b: astore 3
      // 03c: aload 4
      // 03e: ldc2_w 4106435627421660976
      // 041: lload 1
      // 042: invokedynamic X (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=org/rusherhack/client/impl/C_4784AA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 047: ifnull 06c
      // 04a: aload 0
      // 04b: aload 3
      // 04c: ifnonnull 082
      // 04f: goto 05c
      // 052: ldc2_w 4105690644326550894
      // 055: lload 1
      // 056: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_4784AA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05b: athrow
      // 05c: ifnonnull 081
      // 05f: goto 06c
      // 062: ldc2_w 4105690644326550894
      // 065: lload 1
      // 066: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_4784AA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06b: athrow
      // 06c: bipush 0
      // 06d: bipush 1
      // 06e: dup
      // 06f: pop2
      // 070: anewarray 514
      // 073: bipush 1
      // 074: dup
      // 075: pop2
      // 076: areturn
      // 077: ldc2_w 4105690644326550894
      // 07a: lload 1
      // 07b: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_4784AA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 080: athrow
      // 081: aload 0
      // 082: instanceof net/minecraft/class_2595
      // 085: aload 3
      // 086: ifnonnull 18f
      // 089: ifeq 18b
      // 08c: goto 099
      // 08f: ldc2_w 4105690644326550894
      // 092: lload 1
      // 093: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_4784AA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 098: athrow
      // 099: aload 0
      // 09a: checkcast net/minecraft/class_2595
      // 09d: pop
      // 09e: ldc2_w 4105850870699988130
      // 0a1: lload 1
      // 0a2: invokedynamic ã (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/C_4784AA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: ldc2_w 4100649017941229514
      // 0aa: lload 1
      // 0ab: invokedynamic X (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/C_4784AA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: aload 4
      // 0b2: ldc2_w 4106435627421660976
      // 0b5: lload 1
      // 0b6: invokedynamic X (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=org/rusherhack/client/impl/C_4784AA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bb: ldc2_w 4106845634720103702
      // 0be: lload 1
      // 0bf: invokedynamic s (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=org/rusherhack/client/impl/C_4784AA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: dup
      // 0c5: astore 0
      // 0c6: ldc2_w 4106165809954558824
      // 0c9: lload 1
      // 0ca: invokedynamic ã (JJ)Lnet/minecraft/class_2754; bsm=org/rusherhack/client/impl/C_4784AA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cf: aload 3
      // 0d0: ifnonnull 103
      // 0d3: ldc2_w 4104233530706080734
      // 0d6: lload 1
      // 0d7: invokedynamic s (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_4784AA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: ifeq 112
      // 0df: goto 0ec
      // 0e2: ldc2_w 4105690644326550894
      // 0e5: lload 1
      // 0e6: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_4784AA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb: athrow
      // 0ec: aload 0
      // 0ed: ldc2_w 4106165809954558824
      // 0f0: lload 1
      // 0f1: invokedynamic ã (JJ)Lnet/minecraft/class_2754; bsm=org/rusherhack/client/impl/C_4784AA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f6: goto 103
      // 0f9: ldc2_w 4105690644326550894
      // 0fc: lload 1
      // 0fd: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_4784AA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102: athrow
      // 103: ldc2_w 4103509112003931616
      // 106: lload 1
      // 107: invokedynamic s (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Comparable; bsm=org/rusherhack/client/impl/C_4784AA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c: checkcast net/minecraft/class_2745
      // 10f: goto 11b
      // 112: ldc2_w 4105664038371090598
      // 115: lload 1
      // 116: invokedynamic ã (JJ)Lnet/minecraft/class_2745; bsm=org/rusherhack/client/impl/C_4784AA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b: astore 5
      // 11d: aload 5
      // 11f: ldc2_w 4105664038371090598
      // 122: lload 1
      // 123: invokedynamic ã (JJ)Lnet/minecraft/class_2745; bsm=org/rusherhack/client/impl/C_4784AA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: ldc2_w 4103346211876493969
      // 12b: lload 1
      // 12c: invokedynamic s (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_4784AA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 131: aload 3
      // 132: ifnonnull 18f
      // 135: ifne 18b
      // 138: goto 145
      // 13b: ldc2_w 4105690644326550894
      // 13e: lload 1
      // 13f: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_4784AA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 144: athrow
      // 145: aload 0
      // 146: ldc2_w 4103991804914110802
      // 149: lload 1
      // 14a: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_2350; bsm=org/rusherhack/client/impl/C_4784AA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14f: astore 0
      // 150: bipush 2
      // 151: bipush 1
      // 152: dup
      // 153: pop2
      // 154: anewarray 514
      // 157: bipush 1
      // 158: dup
      // 159: pop2
      // 15a: dup
      // 15b: bipush 5
      // 15c: bipush 3
      // 15d: ishr
      // 15e: bipush 1
      // 15f: dup
      // 160: pop2
      // 161: aload 4
      // 163: ldc2_w 4106435627421660976
      // 166: lload 1
      // 167: invokedynamic X (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=org/rusherhack/client/impl/C_4784AA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16c: aastore
      // 16d: dup
      // 16e: bipush 4
      // 16f: bipush 5
      // 170: ixor
      // 171: dup
      // 172: dup
      // 173: pop2
      // 174: aload 4
      // 176: ldc2_w 4106435627421660976
      // 179: lload 1
      // 17a: invokedynamic X (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=org/rusherhack/client/impl/C_4784AA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17f: aload 0
      // 180: ldc2_w 4106728521877925983
      // 183: lload 1
      // 184: invokedynamic s (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=org/rusherhack/client/impl/C_4784AA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 189: aastore
      // 18a: areturn
      // 18b: bipush 1
      // 18c: dup
      // 18d: dup
      // 18e: pop2
      // 18f: anewarray 514
      // 192: bipush 1
      // 193: dup
      // 194: pop2
      // 195: dup
      // 196: bipush 3
      // 197: bipush 4
      // 198: iand
      // 199: bipush 1
      // 19a: dup
      // 19b: pop2
      // 19c: aload 4
      // 19e: ldc2_w 4106435627421660976
      // 1a1: lload 1
      // 1a2: invokedynamic X (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=org/rusherhack/client/impl/C_4784AA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a7: aastore
      // 1a8: areturn
   }

   public static void ƃ(class_4587 param0, class_1799 param1, double param2, double param4, double param6, float param8, int param9) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_4784AA.a J
      // 003: ldc2_w 97441464307512
      // 006: lxor
      // 007: lstore 10
      // 009: ldc2_w -1547491790842009123
      // 00c: lload 10
      // 00e: invokedynamic ù (JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_4784AA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: astore 12
      // 015: aload 0
      // 016: astore 13
      // 018: ldc2_w -1545890372930320685
      // 01b: lload 10
      // 01d: invokedynamic ã (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/C_4784AA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 022: ldc2_w -1542091481836737093
      // 025: lload 10
      // 027: invokedynamic X (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/C_4784AA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02c: ifnull 04b
      // 02f: aload 1
      // 030: ldc2_w -1546284244143833111
      // 033: lload 10
      // 035: invokedynamic s (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_4784AA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03a: ifeq 057
      // 03d: goto 04b
      // 040: ldc2_w -1546042425980657889
      // 043: lload 10
      // 045: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_4784AA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: athrow
      // 04b: return
      // 04c: ldc2_w -1546042425980657889
      // 04f: lload 10
      // 051: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_4784AA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 056: athrow
      // 057: new net/minecraft/class_10444
      // 05a: dup
      // 05b: invokespecial net/minecraft/class_10444.<init> ()V
      // 05e: astore 0
      // 05f: ldc2_w -1545890372930320685
      // 062: lload 10
      // 064: invokedynamic ã (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/C_4784AA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 069: ldc2_w -1546418388416375065
      // 06c: lload 10
      // 06e: invokedynamic s (Ljava/lang/Object;JJ)Lnet/minecraft/class_10442; bsm=org/rusherhack/client/impl/C_4784AA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 073: aload 0
      // 074: aload 1
      // 075: ldc2_w -1547004031854562624
      // 078: lload 10
      // 07a: invokedynamic ã (JJ)Lnet/minecraft/class_811; bsm=org/rusherhack/client/impl/C_4784AA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07f: ldc2_w -1545890372930320685
      // 082: lload 10
      // 084: invokedynamic ã (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/C_4784AA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: ldc2_w -1542091481836737093
      // 08c: lload 10
      // 08e: invokedynamic X (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/C_4784AA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093: aconst_null
      // 094: iload 9
      // 096: ldc2_w -1547213781422344281
      // 099: lload 10
      // 09b: invokedynamic s (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/C_4784AA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a0: aload 0
      // 0a1: ldc2_w -1547073885566359785
      // 0a4: lload 10
      // 0a6: invokedynamic s (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_4784AA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: aload 12
      // 0ad: ifnonnull 12b
      // 0b0: ifeq 0c2
      // 0b3: goto 0c1
      // 0b6: ldc2_w -1546042425980657889
      // 0b9: lload 10
      // 0bb: invokedynamic ù (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_4784AA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: athrow
      // 0c1: return
      // 0c2: aload 13
      // 0c4: aload 0
      // 0c5: fload 8
      // 0c7: aload 13
      // 0c9: dup_x1
      // 0ca: dup_x2
      // 0cb: dload 2
      // 0cc: aload 13
      // 0ce: ldc2_w -1545107221505148321
      // 0d1: lload 10
      // 0d3: invokedynamic s (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_4784AA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: dload 4
      // 0da: dload 6
      // 0dc: ldc2_w -1548644384246782832
      // 0df: lload 10
      // 0e1: invokedynamic s (Ljava/lang/Object;DDDJJ)V bsm=org/rusherhack/client/impl/C_4784AA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e6: fload 8
      // 0e8: dup
      // 0e9: ldc2_w -1542474279533299235
      // 0ec: lload 10
      // 0ee: invokedynamic s (Ljava/lang/Object;FFFJJ)V bsm=org/rusherhack/client/impl/C_4784AA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3: ldc2_w -1548121895080757915
      // 0f6: lload 10
      // 0f8: invokedynamic ã (JJ)Lorg/rusherhack/client/impl/render/C_A9D0D1; bsm=org/rusherhack/client/impl/C_4784AA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd: getstatic org/rusherhack/client/impl/C_4784AA.f J
      // 100: l2i
      // 101: ldc2_w -1542255717140563732
      // 104: lload 10
      // 106: invokedynamic ã (JJ)I bsm=org/rusherhack/client/impl/C_4784AA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10b: bipush 3
      // 10c: bipush 3
      // 10d: ixor
      // 10e: bipush 1
      // 10f: dup
      // 110: pop2
      // 111: ldc2_w -1549182588939060570
      // 114: lload 10
      // 116: invokedynamic s (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IIIJJ)V bsm=org/rusherhack/client/impl/C_4784AA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b: ldc2_w -1546185292499593343
      // 11e: lload 10
      // 120: invokedynamic s (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_4784AA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 125: bipush 2
      // 126: bipush 3
      // 127: ixor
      // 128: dup
      // 129: dup
      // 12a: pop2
      // 12b: ldc2_w -1547761086466097075
      // 12e: lload 10
      // 130: invokedynamic m (ZJJ)V bsm=org/rusherhack/client/impl/C_4784AA.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 135: return
   }

   private static class_151 a(class_151 var0) {
      return var0;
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
               case 0 -> 21;
               case 1 -> 44;
               case 2 -> 19;
               case 3 -> 30;
               case 4 -> 12;
               case 5 -> 55;
               case 6 -> 47;
               case 7 -> 28;
               case 8 -> 26;
               case 9 -> 36;
               case 10 -> 24;
               case 11 -> 63;
               case 12 -> 52;
               case 13 -> 23;
               case 14 -> 41;
               case 15 -> 61;
               case 16 -> 4;
               case 17 -> 40;
               case 18 -> 5;
               case 19 -> 11;
               case 20 -> 45;
               case 21 -> 42;
               case 22 -> 33;
               case 23 -> 18;
               case 24 -> 16;
               case 25 -> 53;
               case 26 -> 6;
               case 27 -> 9;
               case 28 -> 14;
               case 29 -> 35;
               case 30 -> 51;
               case 31 -> 34;
               case 32 -> 57;
               case 33 -> 8;
               case 34 -> 62;
               case 35 -> 10;
               case 36 -> 49;
               case 37 -> 25;
               case 38 -> 59;
               case 39 -> 38;
               case 40 -> 32;
               case 41 -> 3;
               case 42 -> 7;
               case 43 -> 48;
               case 44 -> 46;
               case 45 -> 54;
               case 46 -> 20;
               case 47 -> 2;
               case 48 -> 39;
               case 49 -> 29;
               case 50 -> 22;
               case 51 -> 50;
               case 52 -> 17;
               case 53 -> 60;
               case 54 -> 27;
               case 55 -> 15;
               case 56 -> 43;
               case 57 -> 37;
               case 58 -> 0;
               case 59 -> 31;
               case 60 -> 56;
               case 61 -> 58;
               case 62 -> 1;
               default -> 13;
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
      g[0] = "\";\u0016\u0014xo>!\u0014Hb{.\"_Yfs('\u0005\u0014cw=%_ǟ";
      g[1] = "X+BgP=X+U;\\2B`U%\\'E\u0011\u0007x\u000bl\u0002";
      g[2] = "|Q\u0006\u0002Jb|Q\u0011^Fmf\u001a\u0011@FxakA\u001d\u0017";
      g[3] = "\u001d+\u001d6k\\\u001d+\njgS\u0007`\ntgF\u0000\u0011]-?\f";
      g[4] = void.class;
      h[4] = "java/lang/Void";
      g[5] = "`K\n{t~`K\u001d'xqz\u0000\u001d9xd}qJc(/";
      g[6] = "*'SpwC*'D,{L0lD2{Y7\u001d\u0013k#\u001d`!K?iY\u001bv\u0012g\"";
      g[7] = boolean.class;
      h[7] = "java/lang/Boolean";
      g[8] = "^~\nkzL^~\u001d7vCD5\u001d)vVCDOt!\u0013\u0001";
      g[9] = "K\u00107IfMK\u0010 \u0015jBQ[ \u000bjWV*rR:";
      g[10] = "-\u0002]\u0019 \u001e1\u0018_E:\n!\u001b\u0014T>\u0002'\u001eN\u00193\u001b+^}[=\t#\u001cI";
      g[11] = "|N\t/3\u0007`T\u000bs)\u0013pW@b-\u001bvR\u001a/(\u001fcP@Ё";
      g[12] = "aeL\n\u0007\u0019jj]Ez\u0001ymT\f";
      g[13] = "+\u0002,\b?F+\u0002;T3I1I;J3\\68n\u0015j";
      g[14] = "Afgo\u0013`Afp3\u001fo[-p-\u001fz\\\\!rM1";
      g[15] = "<\\`\u000bP\t<\\wW\\\u0006&\u0017wI\\\u0013!f&\u0013\u0005P";
      g[16] = "\u0019\u0002\n`IP\u0019\u0002\u001d<E_\u0003I\u001d\"EJ\u00048L}\u0011\t";
      g[17] = "`\b^x6\u0018`\bI$:\u0017zCI::\u0002}2\u0018ccG";
      g[18] = ":|8-[r:|/qW} 7/oWh'F~4\u0002.";
      g[19] = "v\u001cg\u001cHK}\u0013vS)Ev\u0018r\t";
      g[20] = "9gPjhx9gG6dw#,G(db$]\u0016s3(";
      g[21] = "d3,Wc*o<=\u0018\u000e)c\";D,$b7";
      g[22] = "2tH\u00134q2t_O8~(?_Q8k/N\u000e\u000fa)";
      g[23] = "N\\\u001d\\l9N\\\n\u0000`6T\u0017\n\u001e`#Sf[E4d";
      g[24] = int.class;
      h[24] = "java/lang/Integer";
      g[25] = "G@VauKqeVab\u0017}jL*b\t}\u007fK[3V/4\u0003";
      g[26] = "-v<\fe\u000f-v+Pi\u00007=+Ni\u00150Ly\u001b:T";
      g[27] = "\u000b\u0017xGDQ\u000b\u0017o\u001bH^\u0011\\o\u0005HK\u0016->_\u001c";
      g[28] = "\u0018u\u0016\u0016WY\u0004o\u0014JMM\u0014l_[IE\u0012i\u0005\u0016D\\\u001e)\u0003]KH\u0012u_qwI\u0019c\u0014J@^DC";
      g[29] = double.class;
      h[29] = "java/lang/Double";
      g[30] = "eN8DJ~{F\"\u000b(b|[";
      g[31] = "=\u0000<- \u0017#\b&bG\u00162\u0013+8a\u0010";
      g[32] = "^Hue\n\n^Hb9\u0006\u0005D\u0003b'\u0006\u0010Cr0|^Z";
      g[33] = "tXcb>\u000bjPy-v\u000bpZaj\u007f\u00100igft\u0017}Xaf";
      g[34] = "\u001e();# \u001e(>g//\u0004c>y/:\u0003\u0012l%z}B";
      g[35] = "S[R\u000b\tKS[EW\u0005DI\u0010EI\u0005QNa\u0017\u0015P\u0016\t";
      g[36] = "\u001a\u001cGy\u0002[\u001a\u001cP%\u000eT\u0000WP;\u000eA\u0007&\u000bf^";
      g[37] = "'u6#\u0017\b'u!\u007f\u001b\u0007=>!a\u001b\u0012:Os4IV";
      g[38] = "DjW/lXDj@s`W^!@m`BYP\u001204\u0007\u001c";
      g[39] = ":K\u0018P)S&Q\u001a\f3G6RQ\u001d7O0W\u000bP2K%UQ\f>H1\\\rPơ";
      g[40] = "pbh\nr4pb\u007fV~;j)\u007fH~.mX(\u0011'j";
      g[41] = float.class;
      h[41] = "java/lang/Float";
      g[42] = "M\u0006&]\u0003%M\u00061\u0001\u000f*WM1\u001f\u000f?P<fE^t";
      g[43] = "R(.|ExR(9 IwHc9>IbO\u0012kc\u001e$\u0005";
      g[44] = "7\u0006xU$\u0002*\u0013 we\u000f2\u0015";
      g[45] = "\u0010{D\u0019.O\faFE4[\u001cb\rT3H\u001a'VC5V\f'`X0U\r\\W^0I";
      g[46] = "<nw\u000eB4<n`RN;&%`LN.!T7\u0011\u0017i";
      g[47] = "F\u001f\u000b*7\u001dF\u001f\u001cv;\u0012\\T\u001ch;\u0007[%M0i";
      g[48] = "o)K)\u001fto)\\u\u0013{ub\\k\u0013nr\u0013\b2E";
      g[49] = "|\n\u0010U=n|\n\u0007\t1afA\u0007\u00171ta0SLf";
      g[50] = "q9J\u0017\t\u001dq9]K\u0005\u0012kr]U\u0005\u0007l\u0003\u000f\bRM(";
      g[51] = "-\u001c\u0016+\u0000\u0014-\u001c\u0001w\f\u001b7W\u0001i\f\u000e0&Q7Z";
      g[52] = ";W`\u0005u)|SkeԏM;\u00030\u001ci,}\u0010n\u0003\u000f";
      g[53] = "+\u001cz]\u00185!Kw]'#;X.G\\N.N?[Vr<^~@'ss^z@\u0019\u007f C*#";
      g[54] = ",~Ya|6j4]mA\"xp\u0000f-\u0010/6Q=yG/n\u001c||6tk\u0005}A";
      g[55] = "Rg$?Rp\u0015c/_ƣ\u0014\u0011$\"9RyS6* (qTa/\"Rf\u001a'*_Kr\r1t2Z~\u001a1M<Nr\u0002a -Be\u0002X.9N}R5?5Y}k#)eSe\b)7\"\u0016\u0014\u0004$5gB(\u0010=4&(/\u0007\"$!D/\u000e)5_";
      g[56] = "\u007f p9a\u0014~u~n\u001f\u001a.g{3s(y !d\"\u007fxwa=a\u0013x~j,\u001f";
      g[57] = "\b6o#d^J$g:\u001eV\u001f6`\"rdHp1}#3\t.:>oP\u00030}{\u001eH\u0016p{4}B\b7>EeWH1q&oI\u000ft\u0000~rI\u001b4l~{B\nJ";
      g[58] = "hy\u0013\u0003v@it\u0017D\u0015\u0015u)\u000eSBA-xV\u0003\u0015\u0014h<RU)\u0000q=\u0013";
      g[59] = "?\u0011\u001b\u0007B\u001ad\u0014\u0002\u0006\u007f\u000eh\u000f\u0007\u001d\u0013<?H_BDk9H\f\u0017\u0001\u00008\u001d\u0002@\u007f";
      g[60] = "S\r\u0003#Wx\u0015G\u0007/jg\u000b\u0012^/=0TO\u0005C[e\u0011\u0016Q2\u000ff\u001a\u0005";
      g[61] = "+fFVm\u007f7zKL\u0012!3gRUn'5\nLNo\u007fuh\u0013F* O";
      g[62] = "\u001d[A\u001bG\u001fZ_J{р{K\u0018PCWG_\u0001Q\u0002=";
      g[63] = "LJx\u0011O%U\u001bn\f26]\u0017p\u0004ea\u0007G-hQ>Z\u0013-\u0005@2M\u0013";
      g[64] = "\u0011>7{'PV:<\u001bҐ4\u0015y`yb\u0005\u0019\u007fb ";
      g[65] = "h}Cn`y=xD;QǏXw\u0018m#g\"(@?:\u0016";
      g[66] = "5fF\u0000\u0007{aeM\u0013loiv]\u000e\u0000]41\u0007Plc=7CV\u0017ij:Ci\u00072ep\f\u0007\u001dn9l=";
      g[67] = "55UCU\u0004,dC^(\u0017$h]V\u007f@~8\u0003:K\u001f#l\u0000WZ\u00134l";
      g[68] = "J\u0019o/\ni@Nb/5wN\\26YE\u001a\u0018ho\u000e\u0012L\\*i_.XE+(5";
      g[69] = "@5ky~fA |y\u0018jK0rstX\u0018q/%(\u000fA /kdqJ/k{\u0018j\u0019upib}W3u\u0014`3\u0019#iz\"jE!\u0012la}Iv(y\u007f~[Lkl(oA)j\u007fs\u007f&#nl e\u001a7wma\u000f\u001d h}fc\u001d)cl\u0018";
      g[70] = "'3\u0018=d[ejD?\u001f[>bC>H\td6\u0017Rg\t``\\<%P<b";
      g[71] = ",\u0017t:+3'\u00180*W(&\u0007)\";\u001auFw}iMvJ2x4sz\u0019/(W";
      g[72] = "89\u0019[u<\u007f=\u0012;ӹXa{\f\ne3>9MU\u000f";
      g[73] = "fWSavO?J\u0007a\u001aXbR\u00029vj5\u001e^o*=b\u0016\u0010a%EdP\u0012$\u001a\u0000>U_=$\fmH\u000f^";
      g[74] = ";\u001b[Dz>`\u001eBEG*l\u0005G^+\u0018;B\u001f\u0001\u007fO=I\u001aX62gIDHG";
      g[75] = "\u0015sHkD8NvQjy,BmTq\u0015\u001e\u0015*\f.@I\u0013!\tw\b4I!Wgy";
      g[76] = "\u0004\u0007$OA(\u0004\u0017sN'|\u0007\u0007u\u0013KN[D(D'p\u0013J*\u0018U)\u000e\u001e*tM'\u0001\u001f,\u0005Fp\bC\u0015";
      g[77] = "O QrFV\b$Z\u0012ƫ2K.C/_\fG}^\u007f";
      g[78] = "\u001e\u0012XHs\u000b\u0012\u0014Z\u0011L_N\u0016\u0006M m\u001cPW\u0017p:\u0018\u0006\u001cC2V\u0018\u000f\u0017RL";
      g[79] = "\u0015dI\u0015H2S.M\u0019u-M{\u0014\u0019\"z\u0013)Ku\u0005!\u001cj\u001c\u0014\u0005>\\&";
      g[80] = "_2]Q\brXlOPebTqK4\tuArF\b\u001be\u0000i7\tTe\u0004i\t\u0005\u0007xT\n";
      g[81] = "3LmR\u001b6q^eKa>$LbS\r\fs\n3\f][*Vd]X6;Zs]a8/Vk\r\f)#Ak4\u0002=/Y;Y\u001318Y\u0002\u000f\r! Nn\u000f\u0004*10";
      g[82] = "\u0013pvUtV\u0013o6\u0019\u0018R\u000en&Nt`Z#z\u0010(7\u001dl$QjJ\u0000l\u007f\u0013\u0018";
      g[83] = "\t\u000e\u001a\u00120]\u0005\u0007\u0019\u0015YK\r\u0001\u0004\f!^\r\u0005\u0004\u001c(7\u0018\u0014\u001aO3\u000b\f\r\u001b\u000eYL\u0013R\u0019\u0006:F\r\u0015\\w6K\u000fP\bK\"R\u000e\u0011b";
      g[84] = "9PN\u0015l33\u0007C\u0015S-=\u0015\u0013\f?\u001fiQIUkH?\u0015\u000bS9t+\f\n\u0012S";
      g[85] = "AA\u001bQRIH\u0000\u0017\u001d6\u0015T\u0001\u001c\tMxA\u0017\r\u0015GDS\u0007L\u000e6E\u001c\u0007H\u000e\bIO\u001a\u0018m";
      g[86] = "X5r/|.\u001f1yOԸJ\u001bl|/w'Qv}5";
      g[87] = "x\u001eaFy\u0000!\u00035F\u0015\u0017|\u001b0\u001ey%(^nD)r|_\"F*\nz\u0019 \u0003\u0015\u001fj\u000e\"\u0016v\u001d~\u0004/y";
      g[88] = "(rt@w\u001bwz1\u001fM\u001f!pu\u007f!\u00124xxC3\u0002uc\t";
      g[89] = "\u0015\fb2\u0002p\u001e\u0003&\"~k\u001f\u001c?*\u0012YL]auB\u000e\b\u001c0+\u0004cJ\u000e82~s\u001c]?5\u001b\u007f\u0014\n:M\u0011r\nX5q\u0005k\u000b\u0019_\"\u0002vJ\nc6\u001bw\u000b`01\u00066\u0018\\$(\u0007wr[37\u0017p\u001e[:<\u0006\u000e";
      g[90] = "`\u0015U\u0004\u001fq:\u0015\u000b\u0014ni1Y\b\u0002\u0002[f\u001fYTU\fgI\u0012\f\u0010`g@\u0019\u001dn";
      g[91] = "8\u0003,;\u000e#$\u001f!!q}'\"')\rm\\Rs*L\u007fb^ 7\u001c\u001c";
      g[92] = "7\u001e\u0006a~o=I\u000baAt7\\[T&x3'Tc9,4\u001b@z8m^";
      g[93] = "f]<\u0000r\u00199Uy_H\u001bkT\u0007R8\u0007\u0002\u0012pDu\u0018<\u001e#Y%{";
      g[94] = "Juk~Ge\rq`\u001eǡ\u0001J!;g[`\f2ex";
      g[95] = "\u001c$4=2\u0000\u0005u\" O\u0013\ry<(\u0018DW)`D,\u001b\n}a)=\u0017\u001d}";
      g[96] = "\u0018W\u0007\baQ^\u001d\u0003\u0004\\N@HZ\u0004\u000b\u0019\u001e\u001a\u0004h.BM[Y\u00125\u001c\u0010L";
      g[97] = "/\\zP3\u0001,\u001c#]P\u00017J5d0\u00045NJ]k\b6MtP.\u0013-#)Y6\u0004tN8U!\u0004M@,Y9T Q N9m.E,Vi\u0000?I;VPP|Xw\\n\\/E'?m\\6\u001e)\u0001a\u000f+NJP,\u0015uIvD5\u00144#qS*\u00043OqZ!\u0015M";
      g[98] = "g_\u0013\u0007sL\u007fN\u001b\u000b\u0018{Wk*\u001c`\u0018|LG\u0004q\u0010p";
      g[99] = "M'j\u001eyV\u000f5b\u0007\u0003^Z'e\u001fol\ra4@8;\f7\u007f\u0011}W\f>t\u0000\u0003";
      g[100] = "\\}\u0013Q?;\b~\u0018BT/\u0000m\b_8\u001d]*R\u0000T#T,\u0016\u0007/)\u0003!\u00168=3\\.\u0004Jd.\b.h";
      g[101] = "}6|7?\\waq7\u0000Bys!.lp-7yx;'~1*-9Vuf#q\u0000N-2?v{Dz??I";
      g[102] = "@\u001b0N\bJ]\u001bk\fzRS\u00192Q\u0016`\u0001\\k\u000bD7NU>O\u0007JW\u0004(Rz";
      g[103] = "Z&:[\u0016X\u001d\"1;Ѐ<\u0007u=Q\u0013\u0003\u001bi0K";
      g[104] = "Y[{tzmEGvn\u0005;Q[\u0015rn*EF)`~k^7(/~o^\t$|c?=";
      g[105] = "\u001allYP\u001c]hg9ΈxG?kSUG[#fI*";
      g[106] = "j\u0010Im\u0012t,\u0003\u0017rtp>\u0007\u0010s\u0018Bl@H,N\u0015h\u0017\n}\nyh\u001e\u0001lt";
      g[107] = "im\u00144\u000f3q|\u001c8d1yiw\u001d.^{iUj\u000ebopT+d";
      g[108] = "{\u001b\nT~\u0004=Q\u000eXC\u0010/\u0015SS/\"{T\u000f\rC\u0004\u007fYHZ(N+X\\4";
      g[109] = "(\u0003Y_)F(\u0013\u000e^O\u0019'\u0012\f\b\u0018N~@W\\O\u0018$\u000f\u0011[wN7\u001c\u0018";
      g[110] = "i|hRtR.xc2ȱ69z<L1M3-1L";
      g[111] = "\u001cXw])'Z\u0012sQ\u00143HV.Zx\u0001\u001a\u0010q\u0005/VW\u00142Al3O\u0010w@\u0014";
      g[112] = "\u001b\\Cg\u000e\"\f\u0012\u0005bs=\u0013\u001f\u001ab\u001f\u000fARD=seO\u0018GfMi\u001c\u0005\u0017\u0005";
      g[113] = "d&rn]\u0018\"lvb`\f0(+i\f>cip>^i;-2c\u0006\u0000:8%c`";
      g[114] = "\u0011\u001c\rH\npS\u000e\u0005Qpx\u0006\u001c\u0002I\u001cJQZS\u0016A\u001dP\f\u0018G\u000eqP\u0005\u0013Vp";
      g[115] = "\u0015Ck.HcL^?.$t\u0011F:vHFF\u0004`(\u0014\u0011\u001d\u0004gq\u001b \u0007E=~$xE\u0007$._r\u0012\n$\u0011F*\u0019A4/Ko\u0002ZZ";
      g[116] = "W\u000fnI\\ \u0010\u000be)ODPTc[M>UKiN&z\nTuB\\\u007f\u0015^`)";
      g[117] = "\u001b\u0015H\u000fj.\u0012TDC\u000eq\u0016EB_Y&M\u0015\u0018\u0002\u000esJF\u001aW?z\u000bJV";
      g[118] = "\u0004:X5ukUeW+\u0017aP^\u0007=.d\u0006/Aw*h";
      g[119] = "\u0007|E,\"U\r+H,\u001dK\u00039\u00185qyW}Bl!.\u00019\u0000jw\u0012\u0015 \u0001+\u001d";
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
               var12 = b(1356148343290808L, 0L);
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
               var23 = b(1356148343290808L, 0L);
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
               var23 = b(1356148343290808L, 0L);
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
         if (var8 != 'X' && var8 != 'z' && var8 != 227 && var8 != 'm') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 's') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 249) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'X') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'z') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 227) {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_4784AA" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
