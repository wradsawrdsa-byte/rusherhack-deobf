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
import java.util.LinkedList;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.feature.hud.TextHudElement;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Pair;
import org.rusherhack.local.LocalAccess;

public final class ӕ extends TextHudElement {
   private double Ρ;
   private final EnumSetting<к> Ӳ;
   private final LinkedList<Double> º;
   private final NumberSetting<Double> Ǹ;
   private final BooleanSetting ě;
   private static final long e = yd.a(3403876052908016333L, -5140213111381931480L, MethodHandles.lookup().lookupClass()).a(252452947656254L);
   private static final String[] f;
   private static final String[] o;
   private static final Map p = new HashMap(13);
   private static final Object[] q = new Object[62];
   private static final String[] u = new String[62];

   public String getText() {
      long var1 = e ^ 133656522701516L;
      ӕ var4 = this;
      double var10000 = e<"ç">(var4, -5297187405861452091L, var1);
      int var10003 = 1;
      String var3 = e<"á">(var10000, 2, -5297281197654603361L, var1) + c<"h">(31001, 6642824266204759952L ^ var1);
      var10000 = e<"ç">(var4, -5297187405861452091L, var1) * 3.6;
      var10003 = 4 ^ 5;
      String var7 = e<"á">(var10000, 4 ^ 5, -5297281197654603361L, var1) + c<"h">(22412, 8603631800770783494L ^ var1);

      try {
         switch (e<"È">((к)e<"È">(e<"ç">(var4, -5296386592361721981L, var1), -5296526100530952492L, var1), -5298242825766039739L, var1)) {
            case 0:
               break;
            case 1:
               return var7;
            case 2:
               return var7 + c<"h">(24549, 3343197421271277933L ^ var1) + var3 + ")";
            default:
               throw new MatchException(null, null);
         }
      } catch (MatchException var6) {
         throw e<"á">(var6, -5296352606502616986L, var1);
      }

      String var9 = var3;

      try {
         while (false) {
         }

         return var9;
      } catch (MatchException var5) {
         throw e<"á">(var5, -5296352606502616986L, var1);
      }
   }

   @Subscribe
   private void Ⱦ(EventPlayerUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/ӕ.e J
      // 003: ldc2_w 61492615964970
      // 006: lxor
      // 007: lstore 2
      // 008: aload 0
      // 009: aload 1
      // 00a: astore 0
      // 00b: astore 1
      // 00c: ldc2_w -1900752592827195839
      // 00f: lload 2
      // 010: invokedynamic á (JJ)[Lorg/rusherhack/core/setting/Setting; bsm=org/rusherhack/client/impl/ӕ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 015: ldc2_w -1901681831587444049
      // 018: lload 2
      // 019: invokedynamic á (JJ)D bsm=org/rusherhack/client/impl/ӕ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01e: ldc2_w -1902412671533826463
      // 021: lload 2
      // 022: invokedynamic x (JJ)F bsm=org/rusherhack/client/impl/ӕ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 027: f2d
      // 028: dmul
      // 029: ldc2_w 20.0
      // 02c: dmul
      // 02d: dstore 5
      // 02f: astore 4
      // 031: aload 1
      // 032: dup
      // 033: ldc2_w -1901566874583174818
      // 036: lload 2
      // 037: invokedynamic ç (Ljava/lang/Object;JJ)Ljava/util/LinkedList; bsm=org/rusherhack/client/impl/ӕ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03c: dload 5
      // 03e: ldc2_w -1902540409072970441
      // 041: lload 2
      // 042: invokedynamic á (DJJ)Ljava/lang/Double; bsm=org/rusherhack/client/impl/ӕ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 047: ldc2_w -1901440075385859665
      // 04a: lload 2
      // 04b: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/ӕ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 050: pop
      // 051: ldc2_w -1901566874583174818
      // 054: lload 2
      // 055: invokedynamic ç (Ljava/lang/Object;JJ)Ljava/util/LinkedList; bsm=org/rusherhack/client/impl/ӕ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a: ldc2_w -1901280698837981056
      // 05d: lload 2
      // 05e: invokedynamic È (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/ӕ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 063: i2d
      // 064: aload 1
      // 065: ldc2_w -1901860372837766494
      // 068: lload 2
      // 069: invokedynamic ç (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/ӕ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06e: ldc2_w -1902564199166520014
      // 071: lload 2
      // 072: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/ӕ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: checkcast java/lang/Double
      // 07a: ldc2_w -1901997720941394598
      // 07d: lload 2
      // 07e: invokedynamic È (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/ӕ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 083: ldc2_w 20.0
      // 086: dmul
      // 087: dcmpl
      // 088: ifle 0bf
      // 08b: aload 1
      // 08c: dup
      // 08d: ldc2_w -1901566874583174818
      // 090: lload 2
      // 091: invokedynamic ç (Ljava/lang/Object;JJ)Ljava/util/LinkedList; bsm=org/rusherhack/client/impl/ӕ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: ldc2_w -1901582780759435767
      // 099: lload 2
      // 09a: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/ӕ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09f: pop
      // 0a0: aload 4
      // 0a2: ifnonnull 0e4
      // 0a5: goto 0b2
      // 0a8: ldc2_w -1902246102447697024
      // 0ab: lload 2
      // 0ac: invokedynamic á (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/ӕ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1: athrow
      // 0b2: goto 051
      // 0b5: ldc2_w -1902246102447697024
      // 0b8: lload 2
      // 0b9: invokedynamic á (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/ӕ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: athrow
      // 0bf: aload 1
      // 0c0: aload 4
      // 0c2: ifnonnull 14a
      // 0c5: ldc2_w -1901004406720421057
      // 0c8: lload 2
      // 0c9: invokedynamic ç (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/ӕ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce: ldc2_w -1902564199166520014
      // 0d1: lload 2
      // 0d2: invokedynamic È (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/ӕ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d7: goto 0e4
      // 0da: ldc2_w -1902246102447697024
      // 0dd: lload 2
      // 0de: invokedynamic á (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/ӕ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e3: athrow
      // 0e4: checkcast java/lang/Boolean
      // 0e7: ldc2_w -1902111526083335794
      // 0ea: lload 2
      // 0eb: invokedynamic È (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/ӕ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f0: ifeq 149
      // 0f3: aload 1
      // 0f4: aload 4
      // 0f6: ifnonnull 14a
      // 0f9: goto 106
      // 0fc: ldc2_w -1902246102447697024
      // 0ff: lload 2
      // 100: invokedynamic á (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/impl/ӕ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: athrow
      // 106: ldc2_w -1901566874583174818
      // 109: lload 2
      // 10a: invokedynamic ç (Ljava/lang/Object;JJ)Ljava/util/LinkedList; bsm=org/rusherhack/client/impl/ӕ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: ldc2_w -1901222390623254643
      // 112: lload 2
      // 113: invokedynamic È (Ljava/lang/Object;JJ)Ljava/util/stream/Stream; bsm=org/rusherhack/client/impl/ӕ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 118: invokedynamic applyAsDouble ()Ljava/util/function/ToDoubleFunction; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)D, java/lang/Number.doubleValue ()D, (Ljava/lang/Double;)D ]
      // 11d: ldc2_w -1902326954011029298
      // 120: lload 2
      // 121: invokedynamic È (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/stream/DoubleStream; bsm=org/rusherhack/client/impl/ӕ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 126: ldc2_w -1901046341603528709
      // 129: lload 2
      // 12a: invokedynamic È (Ljava/lang/Object;JJ)Ljava/util/OptionalDouble; bsm=org/rusherhack/client/impl/ӕ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12f: dup
      // 130: astore 0
      // 131: ldc2_w -1900719271612651514
      // 134: lload 2
      // 135: invokedynamic È (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/ӕ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13a: ifeq 149
      // 13d: aload 0
      // 13e: ldc2_w -1901431124198229595
      // 141: lload 2
      // 142: invokedynamic È (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/ӕ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 147: dstore 5
      // 149: aload 1
      // 14a: dload 5
      // 14c: ldc2_w -1901976459556301533
      // 14f: lload 2
      // 150: invokedynamic É (Ljava/lang/Object;DJJ)V bsm=org/rusherhack/client/impl/ӕ.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 155: return
      // try (36 -> 69): 70 java/lang/MatchException
      // try (58 -> 75): 75 java/lang/MatchException
      // try (79 -> 88): 89 java/lang/MatchException
      // try (93 -> 101): 102 java/lang/MatchException
   }

   public ӕ() {
      long var1 = e ^ 80408928792501L;
      String var10002 = c<"h">(31309, 4319434666312061371L ^ var1);
      super(Pair.$(c<"h">(25706, 6683326208139153310L ^ var1)));
      this.Ӳ = new EnumSetting(e<"á">(c<"h">(23516, 5261309702419542062L ^ var1), 2523362640449962699L, var1), e<"x">(2522468209541054138L, var1));
      String var10010 = e<"á">(c<"h">(13232, 7507775656345245767L ^ var1), 2523999580972518717L, var1);
      int var10011 = 2 & 5;
      boolean var10013 = true;
      this.ě = new BooleanSetting(var10010, e<"á">((var10011 != 0), 2522699174093777786L, var1));
      this.Ǹ = new NumberSetting(
         e<"á">(c<"h">(10562, 8433426201155076791L ^ var1), 2523362640449962699L, var1),
         e<"á">(2.0, 2524178938960663464L, var1),
         e<"á">(0.5, 2524178938960663464L, var1),
         e<"á">(10.0, 2524178938960663464L, var1)
      );
      this.º = new LinkedList<>();
      e<"É">(this, 0.0, 2523613039213220796L, var1);
      e<"È">(this, e<"á">(var10002, 2523999580972518717L, var1), 2522774502176349151L, var1);
      BooleanSetting var10000 = e<"ç">(this, 2522359236522861984L, var1);
      int var10003 = 5 >> 2;
      Setting[] var10001 = new Setting[5 >> 2];
      int var4 = 1;
      var4 = 5 >> 3;
      int var10005 = 1;
      var10001[var4] = e<"ç">(this, 2523215211221494845L, var1);
      e<"È">(var10000, var10001, 2524068574809199859L, var1);
      int var6 = 1;
      var10001 = new Setting[2];
      var6 = true;
      var6 = 2 & 5;
      var10005 = true;
      var10001[var6] = e<"ç">(this, 2523780345708337914L, var1);
      var10005 = 5 >> 2;
      var10001[5 >> 2] = e<"ç">(this, 2522359236522861984L, var1);
      e<"È">(this, var10001, 2523170448481983452L, var1);
   }

   static {
      _clinit_done: {
      l();
      long var0 = e ^ 113477560900242L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var0 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)(var0 << var3 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[8];
      int var7 = 0;
      String var6 = "\u000bèÔ\u0002½\u008c«z\u008fq>å\u001aOÀE\u0018Gÿ(LûìBª&\u0090\u0099\u001ds\u0094\u0005:ièª*ûÝ©.8q¸\u0016âÚ\u0080Ô\u0005×áÎ{H\u009c/}|ÛI\u0086x\u0084±F\u001c÷\u009dÓäÅ\"\u001eÂ¦ÇjgR\u0086\u00adA\u009f\u0001 µó·Û\"\u0012>¿±ü¹à\u0010ÈÚ°:\nKÄðÚst`k7\u0085è\u0010ÿ÷\u0095\u0095\u0084G\r`¯AÞ\u001c\u0085-¡w\u0010àÛ\u0016k\u00ad8Ñ\u001dO\u0088BC\u0013|Q\u008f";
      int var8 = "\u000bèÔ\u0002½\u008c«z\u008fq>å\u001aOÀE\u0018Gÿ(LûìBª&\u0090\u0099\u001ds\u0094\u0005:ièª*ûÝ©.8q¸\u0016âÚ\u0080Ô\u0005×áÎ{H\u009c/}|ÛI\u0086x\u0084±F\u001c÷\u009dÓäÅ\"\u001eÂ¦ÇjgR\u0086\u00adA\u009f\u0001 µó·Û\"\u0012>¿±ü¹à\u0010ÈÚ°:\nKÄðÚst`k7\u0085è\u0010ÿ÷\u0095\u0095\u0084G\r`¯AÞ\u001c\u0085-¡w\u0010àÛ\u0016k\u00ad8Ñ\u001dO\u0088BC\u0013|Q\u008f".length();
      int var5 = 16;
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var6.substring(++var12, var12 + var5);
         int var10001 = -1;

         while (true) {
            byte[] var10 = var2.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = e(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var19;
                  if ((var12 += var5) >= var8) {
                     f = var9;
                     o = new String[8];
                     break _clinit_done;
                  }

                  var5 = var6.charAt(var12);
                  break;
               default:
                  var9[var7++] = var19;
                  if ((var12 += var5) < var8) {
                     var5 = var6.charAt(var12);
                     continue label27;
                  }

                  var6 = "L§\u0006rúþ\u0084õT\u0080Ð\u0089Z\u0012Ú\u0013k©CðÀìÌ¹ü\u0006\u001dJUJ± \u0010«)+uúÌ ºÀXÛ,Úxc\u009a";
                  var8 = "L§\u0006rúþ\u0084õT\u0080Ð\u0089Z\u0012Ú\u0013k©CðÀìÌ¹ü\u0006\u001dJUJ± \u0010«)+uúÌ ºÀXÛ,Úxc\u009a".length();
                  var5 = 32;
                  var12 = -1;
            }

            var13 = var6.substring(++var12, var12 + var5);
            var10001 = 0;
         }
      }
      }
   }

   private static MatchException a(MatchException var0) {
      return var0;
   }

   private static String e(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = 255 & var0[var4]) < 192) {
            var3[var1++] = (char)var5;
         } else if (var5 < 224) {
            int var6 = (char)((char)(var5 & 31) << 6);
            var5 = var0[++var4];
            var6 = (char)(var6 | (char)(var5 & 63));
            var3[var1++] = (char)var6;
         } else if (var4 < var2 - 2) {
            int var12 = (char)((char)(var5 & 15) << '\f');
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63) << 6);
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63));
            var3[var1++] = (char)var12;
         }
      }

      return new String(var3, 0, var1);
   }

   private static String c(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 2299;
      if (o[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])p.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               p.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/ӕ", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)(var1 >>> 56);

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = f[var5].getBytes("ISO-8859-1");
         o[var5] = e(((Cipher)var4[0]).doFinal(var9));
      }

      return o[var5];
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
         throw new RuntimeException("org/rusherhack/client/impl/ӕ" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int S(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (u[var4] != null) {
         return var4;
      }

      Object var5 = q[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      int var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 28;
         case 1 -> 52;
         case 2 -> 17;
         case 3 -> 36;
         case 4 -> 53;
         case 5 -> 29;
         case 6 -> 49;
         case 7 -> 25;
         case 8 -> 31;
         case 9 -> 62;
         case 10 -> 60;
         case 11 -> 33;
         case 12 -> 59;
         case 13 -> 11;
         case 14 -> 6;
         case 15 -> 2;
         case 16 -> 12;
         case 17 -> 15;
         case 18 -> 38;
         case 19 -> 20;
         case 20 -> 56;
         case 21 -> 0;
         case 22 -> 19;
         case 23 -> 30;
         case 24 -> 50;
         case 25 -> 63;
         case 26 -> 37;
         case 27 -> 26;
         case 28 -> 22;
         case 29 -> 7;
         case 30 -> 34;
         case 31 -> 5;
         case 32 -> 55;
         case 33 -> 48;
         case 34 -> 32;
         case 35 -> 10;
         case 36 -> 3;
         case 37 -> 44;
         case 38 -> 8;
         case 39 -> 21;
         case 40 -> 46;
         case 41 -> 4;
         case 42 -> 43;
         case 43 -> 27;
         case 44 -> 58;
         case 45 -> 13;
         case 46 -> 40;
         case 47 -> 39;
         case 48 -> 45;
         case 49 -> 61;
         case 50 -> 47;
         case 51 -> 41;
         case 52 -> 57;
         case 53 -> 24;
         case 54 -> 1;
         case 55 -> 42;
         case 56 -> 14;
         case 57 -> 54;
         case 58 -> 9;
         case 59 -> 18;
         case 60 -> 35;
         case 61 -> 16;
         case 62 -> 51;
         default -> 23;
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

      u[var4] = new String(var13);
      return var4;
   }

   private static void l() {
      q[0] = ".)J\u0019\u0013{%&[Vyx1*P\u001d";
      q[1] = double.class;
      u[1] = "java/lang/Double";
      q[2] = "V\u0001_0\u0010+J\u001b]l\n?Z\u0018\u0016}\u000e7\\\u001dL0\u000b3I\u001f\u0016Ӌ";
      q[3] = "we9_\u001d3im#\u0010\u007f/so*Z\u007f/np";
      q[4] = "\u000f6&zh`\u0004975\tn\u000f23o";
      q[5] = "b#GN\u0013'|+]\u0001r\"|+^A\\>L-DMQ7";
      q[6] = "\u0017|\u0005*\u0001t\u000bf\u0007v\u001b`\u001beLg\u001cs\u001d \u0011a\u0007u\u0011`\u0005* d\fz\u000bj\u0014";
      q[7] = boolean.class;
      u[7] = "java/lang/Boolean";
      q[8] = int.class;
      u[8] = "java/lang/Integer";
      q[9] = "Q[\u007f>PNMA}bJZ]B6sNR[Gl>KVNE6ա";
      q[10] = float.class;
      u[10] = "java/lang/Float";
      q[11] = "\u0013m(u\u00049\u0018b9:g4\ro6QR6\u001c|*}E;";
      q[12] = "\u0016>uW8e\b6o\u0018ed\u000e:b[8C\b-fW{";
      q[13] = "\f\u0007\u00048kn\u0010\u001d\u0006dqz\u0000\u001eMuvi\u0006[\u0010smo\n\u001b\u00048[t\f\u0019\u0006wwH\u0006\u0001\u0017\u007fw|";
      q[14] = "]zu\"9\u0016Cromq\u0016Yxw*x\r\u0019Ol\u0007x\u0016Uwf\u0005b\rToj,y";
      q[15] = "5u\u001b^\u001a~+}\u0001\u0011G\u007f-q\fR\u001aO0a\u000fSQX+f\b^Y";
      q[16] = "W\u00069Cz\u007f\\\t(\f\u0016|R\u000b*C:";
      q[17] = "GyG\u001cl\f[cE@v\u0018K`\u000eQq\u000bM%SWj\rAeG\u001cP\fEiE@M\u001c\\\u007fI\\y";
      q[18] = "\u001fUfP\u0004\u000e\u0003Od\f\u001e\u001a\u0013L/\u001d\u001a\u0012\u0015IuP\u0017\u000b\u0019\tt\n\u001f\u0017\u0003\tQ\u0012\u0017\u0002\u0015UT\n\u001f\u0017\u0003";
      q[19] = "t0!K,\u0004h*#\u00176\u0010x)h\u00062\u0018~,2K7\u001ck.hр";
      q[20] = "B\u000f_\u001b-Zk6C\u0001/\u0006q\"S\u0002d\u0017v1UG9\u0011m7Y\u0007-ZJ&D\u001d#\u001a~x";
      q[21] = "z\u0017ph<jf\rr4&~v\u000e9%!mpKd#:k|\u000bph\u000bq`\bD#:k|\u000bp";
      q[22] = ";gO2)L'}Mn3X7~\u0006\u007f4K1;]h2U';e}/Q\u0001aAp(";
      q[23] = "yy;\u001dTeec9ANqu`rPJyse(\u001dO}fgrЉ";
      q[24] = "Bd8r6J^~:.,^N}q?+MH8*(-S^8\u000f=-M";
      q[25] = "\u0015\u000e6\nlp\u001e\u0001'E\u0011h\r\u0006.\f";
      q[26] = "u\u001d\u0001\u000142\\$\u001d\u001b6nF0\r\u0018}\u007fA#\u000b] yZ%\u0007\u001d42}4\u001a\u0007:rIj";
      q[27] = void.class;
      u[27] = "java/lang/Void";
      q[28] = "O2\u0000+U\u0019S(\u0002wO\rC+IfK\u0005E.\u0013+F\u001cIn\u0001`F\u0018U2\u0002+O\u0019Dn/pC)L%\n`I\u0018";
      q[29] = "p_\u001f\u0011}<lE\u001dMg(|FV\\`;z\u0003\u001eZn=j_\u001d\u0011F\u000fzL\fJ},\\B\u0016Yf.j_\u0019]c,";
      q[30] = "K2!j\\Ub\u000b=p^\tx\u001f-s\u0015\u0018\u007f\f+6H\u001ed\n'v\\UC\u001b:lR\u0015wE";
      q[31] = "7\"n\tw`+8lUmt;;'Di|=>}\tde1~|Sly+~fEop;$z\tVv*?eKgt*";
      q[32] = "&v*<'T;%0#^\bF( :,Fvt+ =$&'/(<\u0014z,59^";
      q[33] = "35\u007f;_\u001f6j79b\u0016c7\u001c \b$b';<\u0004\u0010t[$ \u0004\u001f4jwcXD\u000f9wcZ\u0003}c.0\u0018\u007f";
      q[34] = "[\u00079|7.@\rb\u0017/~\\KjP?\u0017EJhfn(^\u000e{\u00172&\u0006]a.),]6";
      q[35] = "e2C\u001f\u000b\u0017`m\u000b\u001d6\u00184 %\u0010R\n4\\@E\\Nb0\u0006\u001dL\u0019Y";
      q[36] = "87X`b+g(@&\u001bе\u0006qN|a5d/A~d";
      q[37] = "\u0003\bGA43\n\u0015V\u001dUҭ:\u0018C\u001ao)F\u0015\u0002\u00018";
      q[38] = "0!I\u0014)\b9<XHH\u0005\tc@X4\u00176g\nO*l6-AT3S2gVJH";
      q[39] = "C\u007f/\u0002\f>\u0016{&Pa0\u001acC[-2\u000eq{Qa<M#&U\u000b8\u001fkf<\u000bo\u0001rf^\u0018j\u0003v\u001f";
      q[40] = "\u000771aJt\u0001f,:wg\n`$l\u001ek3n$|\u001a\rQy':Mc\u0006{=|w";
      q[41] = "vX`\u0001J%`[>N{/\u007fJeR{(dXr\u0001D3 K\u0003\u0003\u00054%\u000bm[\u0007+h7~B\u0014$'\be\u0006\u0007U";
      q[42] = "\f_+x0G\u0005B:$QΊ5_/+ \u001c\nDk8";
      q[43] = "56_n_\u000b.<\u0004\u0005UU+m\u0005hg[2z\f\u0005DN9v^:_\n*\u0007";
      q[44] = "\u001dC9\\\"\\B\u001f+\u0019X@\u0013I!\u001c$W\u0004}-\u001b$[\u0018I;g;G\u0018F{Vh\u0004D\u001d@\u0005h\u0004FZ2_1W\u0004&";
      q[45] = "0\u0013I}~G9\u000eX!\u001fǓ\t\u0005\u00003oM3\u0014X# ";
      q[46] = "{h}1Trsmx+:t}kX(@a}qo\u000eBv}{\u0013(Fta(,3\u0002g\u0010";
      q[47] = "Z\u00055\u001cMW\\BaC$\t>\u001eeMVG\u000eBnWG%^\u0011j_F\u0015\u0002\u001apN$";
      q[48] = "w:FtlF~'W(\r\u0090N}X.gN46O&t";
      q[49] = "7:Z=5q|-R.Yq`9[)4El&G+Y016\u0005l5vi&RW";
      q[50] = "\u0017\u0014}\u001b\u007f\"I\u0006`\u001b\u0010rA\u001aO\u001b\\zQ\fb\r\u0010`P\tw_/{\u0014\u001a\u0006";
      q[51] = "/BN\u001e!ndUF\rM}yH(Oq~,\u001fD\t)n{$\u0014\n*//JC\b0i\u0015";
      q[52] = "t\u0002M7\u001a\u0006?\u0015E$v\u0007/\u0016F]K\u0002/Y\u00173\u0013\u00000\u0014+";
      q[53] = "-&\u0013tH\u0013+w\u000e/u\u0014.r\u001fy2\u0004G*\u001csNP)}\u001ei\bj-&\u0013tH\u0013+w\u000e/u";
      q[54] = "\b ,q;\u0016\u000b\"-pIS\u0007 \u0004l2C\u0010=0}(O\f\\(n)Z\blte3Kj>x?qT\u0018d!l3(";
      q[55] = "f4b\u0017q\u001c-#j\u0004\u001d\u001d (i\u0014xfl64Cp\r92=\u0011\u001d";
      q[56] = "\u0005.O\u0013\u0000g\f3^OaĐ<b\tRZ|A<^S\u001f";
      q[57] = "\u0000<\u0002\u0004\u001e,\u00139\u0000\u0000g'\u0014k\n\u0004\b#j=\u0002\u0016\u001c!Uc\u0010\u000b\u001cN";
      q[58] = "F\u00118I\u0014nOL&O(Xqs_\u001f\u0011u\u0010\u0014#\u0016Lk\u0016";
      q[59] = "'cIdEF.>Wby]26O;\u0010^HgP<D\u0006&?R#\t:";
      q[60] = ")n=\u001b\u0018Mw| \u001bw\u0013iD<\r\f\u001ft`F\\\t\u0015)&(\u000b\u000b\u000fo\u001c";
      q[61] = "\"\u000fxBvo+\fw\u001fMʕN\u0006j\u001c-,\u007fU)@v\u0017";
   }

   private static Class T(long var0, long var2) {
      Class var5 = null;
      int var4 = S(var0, var2);
      Object var6 = q[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(u[var4]);
            q[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field w(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field x(Class var0, String var1, Class var2) {
      Field var3 = w(var0, var1, var2);
      if (var3 != null) {
         return var3;
      }

      Class[] var4 = var0.getInterfaces();
      if (var4 != null) {
         for (int var5 = 0; var5 < var4.length; var5++) {
            var3 = x(var4[var5], var1, var2);
            if (var3 != null) {
               return var3;
            }
         }
      }

      return null;
   }

   private static Field U(long var0, long var2) {
      int var4 = S(var0, var2);
      Object var5 = q[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      }

      String var6 = u[var4];
      int var7 = var6.indexOf(8);
      Class var8 = T(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = T(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = w(var12, var10, var11);
         if (var13 != null) {
            q[var4] = var13;
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = x(var14[var15], var10, var11);
               if (var13 != null) {
                  q[var4] = var13;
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
            var12 = T(316828696883883L, 0L);
         }
      }
   }

   private static Method w(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method x(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = w(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      }

      Class[] var6 = var0.getInterfaces();
      if (var6 != null) {
         for (int var7 = 0; var7 < var6.length; var7++) {
            var5 = x(var6[var7], var1, var2, var3, var4);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return null;
   }

   private static Method V(long var0, long var2) {
      int var4 = S(var0, var2);
      Object var5 = q[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      }

      String var6 = u[var4];
      int var7 = var6.indexOf(8);
      Class var8 = T(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
         var15 = T(Long.parseLong(var6.substring(var12, var17), 36), 0L);
         if (var16 < var13) {
            var14[var16] = var15;
         }

         var12 = var17 + 1;
      }

      Class var23 = var8;

      while (true) {
         Method var26 = w(var23, var10, var15, var13, var14);
         if (var26 != null) {
            q[var4] = var26;
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = T(316828696883883L, 0L);
            break;
         }
      }

      var23 = var8;

      while (true) {
         Class[] var27;
         if ((var27 = var23.getInterfaces()) != null) {
            for (int var18 = 0; var18 < var27.length; var18++) {
               Method var19 = x(var27[var18], var10, var15, var13, var14);
               if (var19 != null) {
                  q[var4] = var19;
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
            var23 = T(316828696883883L, 0L);
         }
      }
   }

   private static MethodHandle l(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      int var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 231 && var8 != 201 && var8 != 120 && var8 != 113) {
            var11 = V(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 200) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 225) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = U(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 231) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 201) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 120) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments(var9, var3.parameterCount() - 2, long.class, long.class);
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

   private static Object l(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = l(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("l".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/ӕ" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
