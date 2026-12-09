package org.rusherhack.client.api.utils.registry;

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
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1299;
import net.minecraft.class_151;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public final class EntityTypeRegistry {
   public static final HashMap<String[], class_1299<?>[]> WILD_CARDS;
   public static final Map<String, class_1299<?>> ENTITY_TYPES;
   private static final long a = C_D10D50.a(-2175533125924306697L, 110211697667910462L, MethodHandles.lookup().lookupClass()).a(200840311391223L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[69];
   private static final String[] f = new String[69];

   static {
      long var9 = a ^ 37749396057741L;
      a();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var9 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)((int)(var9 << var1 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[5];
      int var5 = 0;
      String var4 = "$\u009a\tÆ\rÏ\u0011çV  \u0091ó%\u001a9\u001e¹Îë\u0014Å©K\u0018º±M:ò}æ×¡\fÛÍ[£\u009b\u0096\u00166\u00ad=ìRãµ Að\u0096\u000bè\u001c\u009e\u0005\u000b\u0002E¿\u0016Ù\u0015çûñ«\u0010¼;\u007fX\u0014ï¾\u009fÎI\u0084\u0088";
      int var6 = "$\u009a\tÆ\rÏ\u0011çV  \u0091ó%\u001a9\u001e¹Îë\u0014Å©K\u0018º±M:ò}æ×¡\fÛÍ[£\u009b\u0096\u00166\u00ad=ìRãµ Að\u0096\u000bè\u001c\u009e\u0005\u000b\u0002E¿\u0016Ù\u0015çûñ«\u0010¼;\u007fX\u0014ï¾\u009fÎI\u0084\u0088"
         .length();
      char var3 = 24;
      int var15 = -1;

      label37:
      while (true) {
         String var16 = var4.substring(++var15, var15 + var3);
         byte var10001 = -1;

         while (true) {
            byte[] var8 = var0.doFinal(var16.getBytes("ISO-8859-1"));
            String var24 = a(var8).intern();
            switch (var10001) {
               case 0:
                  var7[var5++] = var24;
                  if ((var15 += var3) >= var6) {
                     b = var7;
                     c = new String[5];
                     ENTITY_TYPES = new HashMap<>();
                     WILD_CARDS = new HashMap<>();
                     ArrayList var11 = new ArrayList();
                     Iterator var12 = b<"Í">(b<"¥">(5363129864451628561L, var9), 5361913457055222967L, var9);

                     while (b<"Í">(var12, 5363635272512850554L, var9)) {
                        class_1299 var13 = (class_1299)b<"Í">(var12, 5363456083852934361L, var9);
                        b<"Í">(
                           b<"¥">(5363156667926313050L, var9),
                           b<"Í">(b<"Í">(b<"¥">(5363129864451628561L, var9), var13, 5362728615861586250L, var9), 5361557509026525124L, var9),
                           var13,
                           5362063946397641148L,
                           var9
                        );
                        if (b<"Í">(var13, b<"¥">(5363063114708258457L, var9), 5361613158135570355L, var9)) {
                           b<"Í">(var11, var13, 5362219443836573701L, var9);
                        }
                     }

                     HashMap var18 = b<"¥">(5362310815503940080L, var9);
                     int var27 = 5 >> 2;
                     String[] var22 = new String[5 >> 2];
                     boolean var28 = true;
                     int var29 = 5 >> 3;
                     boolean var10005 = true;
                     var22[var29] = b<"r">(a<"q">(7284, 2736603069169801671L ^ var9), 5362380040774676707L, var9);
                     int var30 = 3 ^ 3;
                     var10005 = true;
                     class_1299[] var31 = new class_1299[var30];
                     var10005 = true;
                     b<"Í">(var18, var22, (class_1299[])b<"Í">(var11, var31, 5365130591489641709L, var9), 5365254883686394981L, var9);
                     return;
                  }

                  var3 = var4.charAt(var15);
                  break;
               default:
                  var7[var5++] = var24;
                  if ((var15 += var3) < var6) {
                     var3 = var4.charAt(var15);
                     continue label37;
                  }

                  var4 = "±¿A£ M«ë4Z!ÅN\u0092è\u0018\u0085Úw7v²ö\u001d\u0010 \u001e\u0014þ\u008a&Ç\b\u009a\u000f\u009b ÐfM\u008a";
                  var6 = "±¿A£ M«ë4Z!ÅN\u0092è\u0018\u0085Úw7v²ö\u001d\u0010 \u001e\u0014þ\u008a&Ç\b\u009a\u000f\u009b ÐfM\u008a".length();
                  var3 = 24;
                  var15 = -1;
            }

            var16 = var4.substring(++var15, var15 + var3);
            var10001 = 0;
         }
      }
   }

   public static String getID(class_1299<?> var0) {
      long var1 = a ^ 90983837941635L;
      return b<"Í">(b<"Í">(b<"¥">(-2638024332459307233L, var1), var0, -2638461040299337660L, var1), -2637309690679509302L, var1);
   }

   public static class_1299<?>[] findEntityTypes(String param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/api/utils/registry/EntityTypeRegistry.a J
      // 003: ldc2_w 87452471363432
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w 7172711957827634564
      // 00b: lload 1
      // 00c: invokedynamic r (JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/utils/registry/EntityTypeRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 3
      // 012: aload 0
      // 013: astore 5
      // 015: aload 5
      // 017: ldc2_w 7173949094582695731
      // 01a: lload 1
      // 01b: invokedynamic Í (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/utils/registry/EntityTypeRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 020: dup
      // 021: astore 5
      // 023: sipush 13020
      // 026: ldc2_w 5292383597806263951
      // 029: lload 1
      // 02a: lxor
      // 02b: invokedynamic q (IJ)Ljava/lang/String; bsm=org/rusherhack/client/api/utils/registry/EntityTypeRegistry.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 030: ldc2_w 7173792068562508038
      // 033: lload 1
      // 034: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/utils/registry/EntityTypeRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 039: aload 3
      // 03a: ifnull 07b
      // 03d: ldc2_w 7174757475175222414
      // 040: lload 1
      // 041: invokedynamic Í (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/utils/registry/EntityTypeRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 046: ifeq 08f
      // 049: goto 056
      // 04c: ldc2_w 7173571147365851740
      // 04f: lload 1
      // 050: invokedynamic r (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/utils/registry/EntityTypeRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055: athrow
      // 056: aload 5
      // 058: sipush 17068
      // 05b: ldc2_w 8797967882207162110
      // 05e: lload 1
      // 05f: lxor
      // 060: invokedynamic q (IJ)Ljava/lang/String; bsm=org/rusherhack/client/api/utils/registry/EntityTypeRegistry.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 065: ldc2_w 7173046611509853809
      // 068: lload 1
      // 069: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/utils/registry/EntityTypeRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06e: goto 07b
      // 071: ldc2_w 7173571147365851740
      // 074: lload 1
      // 075: invokedynamic r (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/utils/registry/EntityTypeRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07a: athrow
      // 07b: ldc2_w 7174630703770797063
      // 07e: lload 1
      // 07f: invokedynamic Í (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/api/utils/registry/EntityTypeRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 084: ldc2_w 7173637053487949430
      // 087: lload 1
      // 088: invokedynamic Í (Ljava/lang/Object;IJJ)Ljava/lang/String; bsm=org/rusherhack/client/api/utils/registry/EntityTypeRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: astore 5
      // 08f: new java/util/HashSet
      // 092: dup
      // 093: invokespecial java/util/HashSet.<init> ()V
      // 096: astore 4
      // 098: ldc2_w 7172175163254493631
      // 09b: lload 1
      // 09c: invokedynamic ¥ (JJ)Ljava/util/Map; bsm=org/rusherhack/client/api/utils/registry/EntityTypeRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a1: ldc2_w 7172943395037398820
      // 0a4: lload 1
      // 0a5: invokedynamic Í (Ljava/lang/Object;JJ)Ljava/util/Set; bsm=org/rusherhack/client/api/utils/registry/EntityTypeRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: ldc2_w 7172802245546459728
      // 0ad: lload 1
      // 0ae: invokedynamic Í (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=org/rusherhack/client/api/utils/registry/EntityTypeRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: astore 0
      // 0b4: aload 0
      // 0b5: ldc2_w 7172571746846401439
      // 0b8: lload 1
      // 0b9: invokedynamic Í (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/utils/registry/EntityTypeRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: ifeq 12e
      // 0c1: aload 0
      // 0c2: ldc2_w 7173037081380001084
      // 0c5: lload 1
      // 0c6: invokedynamic Í (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/api/utils/registry/EntityTypeRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: checkcast java/util/Map$Entry
      // 0ce: dup
      // 0cf: astore 6
      // 0d1: ldc2_w 7172678462089377625
      // 0d4: lload 1
      // 0d5: invokedynamic Í (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/api/utils/registry/EntityTypeRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0da: checkcast java/lang/String
      // 0dd: dup
      // 0de: astore 7
      // 0e0: aload 5
      // 0e2: ldc2_w 7174541943389944068
      // 0e5: lload 1
      // 0e6: invokedynamic Í (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/utils/registry/EntityTypeRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb: aload 3
      // 0ec: ifnull 154
      // 0ef: aload 3
      // 0f0: ifnull 129
      // 0f3: goto 100
      // 0f6: ldc2_w 7173571147365851740
      // 0f9: lload 1
      // 0fa: invokedynamic r (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/utils/registry/EntityTypeRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff: athrow
      // 100: ifeq 0b4
      // 103: goto 110
      // 106: ldc2_w 7173571147365851740
      // 109: lload 1
      // 10a: invokedynamic r (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/utils/registry/EntityTypeRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: athrow
      // 110: aload 4
      // 112: aload 6
      // 114: ldc2_w 7172516886959158169
      // 117: lload 1
      // 118: invokedynamic Í (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/api/utils/registry/EntityTypeRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11d: checkcast net/minecraft/class_1299
      // 120: ldc2_w 7173322640007311970
      // 123: lload 1
      // 124: invokedynamic Í (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/utils/registry/EntityTypeRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 129: pop
      // 12a: aload 3
      // 12b: ifnonnull 0b4
      // 12e: ldc2_w 7174142509108613141
      // 131: lload 1
      // 132: invokedynamic ¥ (JJ)Ljava/util/HashMap; bsm=org/rusherhack/client/api/utils/registry/EntityTypeRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 137: ldc2_w 7173247816579946456
      // 13a: lload 1
      // 13b: invokedynamic Í (Ljava/lang/Object;JJ)Ljava/util/Set; bsm=org/rusherhack/client/api/utils/registry/EntityTypeRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 140: ldc2_w 7172802245546459728
      // 143: lload 1
      // 144: invokedynamic Í (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=org/rusherhack/client/api/utils/registry/EntityTypeRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 149: astore 0
      // 14a: aload 0
      // 14b: ldc2_w 7172571746846401439
      // 14e: lload 1
      // 14f: invokedynamic Í (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/utils/registry/EntityTypeRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 154: ifeq 1ef
      // 157: aload 0
      // 158: ldc2_w 7173037081380001084
      // 15b: lload 1
      // 15c: invokedynamic Í (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/api/utils/registry/EntityTypeRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 161: checkcast java/util/Map$Entry
      // 164: dup
      // 165: astore 6
      // 167: ldc2_w 7172678462089377625
      // 16a: lload 1
      // 16b: invokedynamic Í (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/api/utils/registry/EntityTypeRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 170: checkcast [Ljava/lang/String;
      // 173: dup
      // 174: astore 7
      // 176: arraylength
      // 177: istore 8
      // 179: bipush 3
      // 17a: bipush 3
      // 17b: ixor
      // 17c: bipush 1
      // 17d: dup
      // 17e: pop2
      // 17f: dup
      // 180: istore 9
      // 182: iload 8
      // 184: if_icmpge 14a
      // 187: aload 7
      // 189: iload 9
      // 18b: aaload
      // 18c: astore 10
      // 18e: aload 5
      // 190: aload 10
      // 192: ldc2_w 7174541943389944068
      // 195: lload 1
      // 196: invokedynamic Í (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/utils/registry/EntityTypeRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19b: aload 3
      // 19c: ifnull 17f
      // 19f: aload 3
      // 1a0: ifnull 154
      // 1a3: aload 3
      // 1a4: ifnull 1ec
      // 1a7: ifeq 1e7
      // 1aa: goto 1b7
      // 1ad: ldc2_w 7173571147365851740
      // 1b0: lload 1
      // 1b1: invokedynamic r (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/utils/registry/EntityTypeRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b6: athrow
      // 1b7: aload 4
      // 1b9: aload 6
      // 1bb: ldc2_w 7172516886959158169
      // 1be: lload 1
      // 1bf: invokedynamic Í (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/api/utils/registry/EntityTypeRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c4: checkcast [Lnet/minecraft/class_1299;
      // 1c7: ldc2_w 7173820838405016666
      // 1ca: lload 1
      // 1cb: invokedynamic r (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/api/utils/registry/EntityTypeRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d0: ldc2_w 7173682994690032287
      // 1d3: lload 1
      // 1d4: invokedynamic Í (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/utils/registry/EntityTypeRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d9: pop
      // 1da: goto 1e7
      // 1dd: ldc2_w 7173571147365851740
      // 1e0: lload 1
      // 1e1: invokedynamic r (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/utils/registry/EntityTypeRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e6: athrow
      // 1e7: iinc 9 1
      // 1ea: iload 9
      // 1ec: goto 182
      // 1ef: aload 4
      // 1f1: bipush 2
      // 1f2: bipush 5
      // 1f3: iand
      // 1f4: bipush 1
      // 1f5: dup
      // 1f6: pop2
      // 1f7: anewarray 180
      // 1fa: bipush 1
      // 1fb: dup
      // 1fc: pop2
      // 1fd: ldc2_w 7172274961582401031
      // 200: lload 1
      // 201: invokedynamic Í (Ljava/lang/Object;Ljava/lang/Object;JJ)[Ljava/lang/Object; bsm=org/rusherhack/client/api/utils/registry/EntityTypeRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 206: checkcast [Lnet/minecraft/class_1299;
      // 209: ldc2_w 7174208146429631717
      // 20c: lload 1
      // 20d: invokedynamic r (JJ)Z bsm=org/rusherhack/client/api/utils/registry/EntityTypeRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 212: ifne 22e
      // 215: ldc_w "EI0c5"
      // 218: ldc2_w 7174075223480913761
      // 21b: lload 1
      // 21c: invokedynamic r (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/utils/registry/EntityTypeRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 221: goto 22e
      // 224: ldc2_w 7173571147365851740
      // 227: lload 1
      // 228: invokedynamic r (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/utils/registry/EntityTypeRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22d: athrow
      // 22e: areturn
   }

   public static class_1299<?>[] getEntityTypes(String param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/api/utils/registry/EntityTypeRegistry.a J
      // 003: ldc2_w 114451039776174
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w 670104077978251074
      // 00b: lload 1
      // 00c: invokedynamic r (JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/utils/registry/EntityTypeRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 3
      // 012: aload 0
      // 013: astore 5
      // 015: aload 5
      // 017: ldc2_w 669025539905445365
      // 01a: lload 1
      // 01b: invokedynamic Í (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/utils/registry/EntityTypeRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 020: dup
      // 021: astore 5
      // 023: sipush 11822
      // 026: ldc2_w 7011679519715256504
      // 029: lload 1
      // 02a: lxor
      // 02b: invokedynamic q (IJ)Ljava/lang/String; bsm=org/rusherhack/client/api/utils/registry/EntityTypeRegistry.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 030: ldc2_w 668866453646259136
      // 033: lload 1
      // 034: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/utils/registry/EntityTypeRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 039: ldc2_w 673284258043373128
      // 03c: lload 1
      // 03d: invokedynamic Í (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/utils/registry/EntityTypeRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 042: aload 3
      // 043: ifnull 096
      // 046: ifeq 082
      // 049: goto 056
      // 04c: ldc2_w 669773476476209306
      // 04f: lload 1
      // 050: invokedynamic r (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/utils/registry/EntityTypeRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055: athrow
      // 056: aload 5
      // 058: sipush 31226
      // 05b: ldc2_w 1042642972094218093
      // 05e: lload 1
      // 05f: lxor
      // 060: invokedynamic q (IJ)Ljava/lang/String; bsm=org/rusherhack/client/api/utils/registry/EntityTypeRegistry.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 065: ldc2_w 670438749920908471
      // 068: lload 1
      // 069: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/utils/registry/EntityTypeRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06e: ldc2_w 673093541810073281
      // 071: lload 1
      // 072: invokedynamic Í (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/api/utils/registry/EntityTypeRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: ldc2_w 669848299218848944
      // 07a: lload 1
      // 07b: invokedynamic Í (Ljava/lang/Object;IJJ)Ljava/lang/String; bsm=org/rusherhack/client/api/utils/registry/EntityTypeRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 080: astore 5
      // 082: ldc2_w 670623827906378617
      // 085: lload 1
      // 086: invokedynamic ¥ (JJ)Ljava/util/Map; bsm=org/rusherhack/client/api/utils/registry/EntityTypeRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: aload 5
      // 08d: ldc2_w 670904292782216917
      // 090: lload 1
      // 091: invokedynamic Í (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/utils/registry/EntityTypeRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: aload 3
      // 097: ifnull 0bd
      // 09a: ifeq 0e3
      // 09d: goto 0aa
      // 0a0: ldc2_w 669773476476209306
      // 0a3: lload 1
      // 0a4: invokedynamic r (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/utils/registry/EntityTypeRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a9: athrow
      // 0aa: bipush 5
      // 0ab: bipush 2
      // 0ac: ishr
      // 0ad: dup
      // 0ae: dup
      // 0af: pop2
      // 0b0: goto 0bd
      // 0b3: ldc2_w 669773476476209306
      // 0b6: lload 1
      // 0b7: invokedynamic r (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/utils/registry/EntityTypeRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc: athrow
      // 0bd: anewarray 180
      // 0c0: bipush 1
      // 0c1: dup
      // 0c2: pop2
      // 0c3: dup
      // 0c4: bipush 3
      // 0c5: bipush 2
      // 0c6: ishr
      // 0c7: bipush 1
      // 0c8: dup
      // 0c9: pop2
      // 0ca: ldc2_w 670623827906378617
      // 0cd: lload 1
      // 0ce: invokedynamic ¥ (JJ)Ljava/util/Map; bsm=org/rusherhack/client/api/utils/registry/EntityTypeRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: aload 5
      // 0d5: ldc2_w 670582009747079045
      // 0d8: lload 1
      // 0d9: invokedynamic Í (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/api/utils/registry/EntityTypeRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de: checkcast net/minecraft/class_1299
      // 0e1: aastore
      // 0e2: areturn
      // 0e3: ldc2_w 669218869602073299
      // 0e6: lload 1
      // 0e7: invokedynamic ¥ (JJ)Ljava/util/HashMap; bsm=org/rusherhack/client/api/utils/registry/EntityTypeRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: ldc2_w 669445884029992222
      // 0ef: lload 1
      // 0f0: invokedynamic Í (Ljava/lang/Object;JJ)Ljava/util/Set; bsm=org/rusherhack/client/api/utils/registry/EntityTypeRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5: ldc2_w 670137208258668694
      // 0f8: lload 1
      // 0f9: invokedynamic Í (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=org/rusherhack/client/api/utils/registry/EntityTypeRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fe: astore 4
      // 100: aload 4
      // 102: ldc2_w 669980393753282905
      // 105: lload 1
      // 106: invokedynamic Í (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/utils/registry/EntityTypeRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10b: ifeq 18d
      // 10e: aload 4
      // 110: ldc2_w 670359761311531002
      // 113: lload 1
      // 114: invokedynamic Í (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/api/utils/registry/EntityTypeRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 119: checkcast java/util/Map$Entry
      // 11c: dup
      // 11d: astore 8
      // 11f: ldc2_w 670014422038797727
      // 122: lload 1
      // 123: invokedynamic Í (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/api/utils/registry/EntityTypeRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: checkcast [Ljava/lang/String;
      // 12b: dup
      // 12c: astore 6
      // 12e: arraylength
      // 12f: istore 7
      // 131: bipush 5
      // 132: bipush 3
      // 133: ishr
      // 134: bipush 1
      // 135: dup
      // 136: pop2
      // 137: dup
      // 138: istore 0
      // 139: iload 7
      // 13b: if_icmpge 100
      // 13e: aload 6
      // 140: iload 0
      // 141: aaload
      // 142: astore 9
      // 144: aload 5
      // 146: aload 9
      // 148: ldc2_w 670205696606731878
      // 14b: lload 1
      // 14c: invokedynamic Í (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/utils/registry/EntityTypeRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 151: aload 3
      // 152: ifnull 137
      // 155: aload 3
      // 156: ifnull 10b
      // 159: aload 3
      // 15a: ifnull 18a
      // 15d: ifeq 186
      // 160: goto 16d
      // 163: ldc2_w 669773476476209306
      // 166: lload 1
      // 167: invokedynamic r (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/utils/registry/EntityTypeRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16c: athrow
      // 16d: aload 8
      // 16f: ldc2_w 670967647556114783
      // 172: lload 1
      // 173: invokedynamic Í (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/api/utils/registry/EntityTypeRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 178: checkcast [Lnet/minecraft/class_1299;
      // 17b: areturn
      // 17c: ldc2_w 669773476476209306
      // 17f: lload 1
      // 180: invokedynamic r (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/utils/registry/EntityTypeRegistry.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 185: athrow
      // 186: iinc 0 1
      // 189: iload 0
      // 18a: goto 139
      // 18d: bipush 0
      // 18e: bipush 1
      // 18f: dup
      // 190: pop2
      // 191: anewarray 180
      // 194: bipush 1
      // 195: dup
      // 196: pop2
      // 197: areturn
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

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 20435;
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
            throw new RuntimeException("org/rusherhack/client/api/utils/registry/EntityTypeRegistry", var10);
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
         throw new RuntimeException("org/rusherhack/client/api/utils/registry/EntityTypeRegistry" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 41;
               case 1 -> 15;
               case 2 -> 13;
               case 3 -> 58;
               case 4 -> 4;
               case 5 -> 23;
               case 6 -> 27;
               case 7 -> 60;
               case 8 -> 46;
               case 9 -> 17;
               case 10 -> 21;
               case 11 -> 36;
               case 12 -> 2;
               case 13 -> 61;
               case 14 -> 16;
               case 15 -> 29;
               case 16 -> 6;
               case 17 -> 55;
               case 18 -> 25;
               case 19 -> 31;
               case 20 -> 39;
               case 21 -> 28;
               case 22 -> 42;
               case 23 -> 56;
               case 24 -> 22;
               case 25 -> 57;
               case 26 -> 51;
               case 27 -> 7;
               case 28 -> 19;
               case 29 -> 24;
               case 30 -> 43;
               case 31 -> 8;
               case 32 -> 10;
               case 33 -> 38;
               case 34 -> 20;
               case 35 -> 45;
               case 36 -> 34;
               case 37 -> 52;
               case 38 -> 5;
               case 39 -> 62;
               case 40 -> 48;
               case 41 -> 37;
               case 42 -> 40;
               case 43 -> 63;
               case 44 -> 1;
               case 45 -> 11;
               case 46 -> 0;
               case 47 -> 30;
               case 48 -> 33;
               case 49 -> 9;
               case 50 -> 26;
               case 51 -> 14;
               case 52 -> 44;
               case 53 -> 49;
               case 54 -> 32;
               case 55 -> 53;
               case 56 -> 3;
               case 57 -> 59;
               case 58 -> 50;
               case 59 -> 18;
               case 60 -> 47;
               case 61 -> 35;
               case 62 -> 12;
               default -> 54;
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
      e[0] = "\u007fd*ue2\u007fd=)i=e/=7i(b^ib:i";
      e[1] = "KXh/M\u0004@Wy`,\nK\\}:";
      e[2] = "0N\u0014a\f(0N\u0003=\u0000'*\u0005\u0003#\u00002-tRvWq";
      e[3] = "\u001ah$wb<\u001ah3+n3\u0000#35n&\u0007Rg`=f";
      e[4] = "bC\np\u001cmiL\u001b?auzK\u0012v";
      e[5] = "S4\u0016csKM<\f,\u0015_J=-c-";
      e[6] = "\u001c\r\u0017\u0019\u000b~\u0002\u0005\rVvn\u0002";
      e[7] = "PIMhU7NAW'6#J\f~g\u000f0C";
      e[8] = "\u0010\u00006> \u007f\u000e\b,qCk\n";
      e[9] = boolean.class;
      f[9] = "java/lang/Boolean";
      e[10] = "\u001bN(@A\u0001\u0007T*\u001c[\u0015\u0017Wa\r_\u001d\u0011R;@R\u0004\u001d\u0012:\u001aZ\u0018\u0007\u0012=\u000bT\u001d\u0007H=\u0017\u001d1\u001aH&\u001aJ \rL*<V\u0013\u001dO;\u001cJ";
      e[11] = "@\u0010\r\u0001#r\\\n\u000f]9fL\tDL=nJ\f\u001e\u00010wFL\u001fF\u007fpF\f\u000e@&)L\r\u0004[4\u007f[L)@?sJ\u001a\u001en2sF\r\u0004";
      e[12] = "\u0017zS\tvM\u000b`QUlY\u001bc\u001aDhQ\u001df@\teH\u0011&RBeL\rzQ\tgW\u0015eUI`\u0016\u0019zS\tFT\u0017k_ua^\u001dzQIg]";
      e[13] = "b''4\"f|/={Egm40!ca";
      e[14] = int.class;
      f[14] = "java/lang/Integer";
      e[15] = "-h\u0004\f\u001271r\u0006P\b#!qMA\f+'t\u0017\f\u00012+4\u0016V\t.14\u0011G\u0007+1n\u0011[N\u0000.u\u0000I2'%s\u0010V\u0012;";
      e[16] = "\b$z\u0004Z\u0013\b$mXV\u001c\u0012omFV\t\u0015\u001e?\u001f\u0006";
      e[17] = "\u0013#p\u0018!\u0001\r+jWG\u0015\n*U\u001c{";
      e[18] = "!C/_kSTc$Pz\u001c5m/[~FA";
      e[19] = "7nr7e\"BNy8tm#@r3p7W";
      e[20] = void.class;
      f[20] = "java/lang/Void";
      e[21] = "!\u001fa\n~B=\u0005cVdV-\u0006(GcE+CuAxC'\u0003a\n_R:\u0019oJk";
      e[22] = "L\u001f`Kw\u0011R\u0017z\u0004\u001a\u000bJ\u0012sI-\rI\u0010";
      e[23] = "M3bS8pS;x\u001cWwU3mA";
      e[24] = "\u0010,~OzKe\fu@k\u0004\u0004\u0002~Ko^p";
      e[25] = "]'\u001dfv\u0012C/\u0007)\u0014\u000eD2";
      e[26] = "o\u0014t\bT\"d\u001beG9&d\u0007Q\f\u000b;`\u001ba\f";
      e[27] = "N,L\u0017WnN,[K[aTg[U[tS\u0016\u000b\r\u00024";
      e[28] = "`jw\t\u000eh`j`U\u0002gz!`K\u0002r}P5\u001fU3";
      e[29] = "z\u007fF\fpDz\u007fQP|K`4QN|^gE\u0003\u0010$\u0014";
      e[30] = "1)CV\u0019[D\tHY\b\u0014%\u0007CR\fNQ";
      e[31] = "m+1ui\u0011\u0018\u000b:zx^y\u00051q|\u0004\r";
      e[32] = "G8]X;\u001e\u001b'\u000f7oO\u0006<U[]\u001bBf\b\u000e\n\u001bK#O[fP\u001f3M70\u001a\u0004e\u000f]7G\u001fm2";
      e[33] = "m:.&\u001e^biz2z\u0019aCj2\u0013\u0014\u0006nq\"K\u0014y5 2Gebkzy\u000b\u001a9:juz";
      e[34] = "4\\\u001e}L\u001eg\u0002\u001fbs\u0014d\u0018}d\u0017\u0006dd\u001a<\f\u0006e\bQh\u001c\u0004\t";
      e[35] = "Ro9nNg\u0011(l)4l\bs/zUa\u0014V>b4>^j.\u007fXu\nz,\u0013\ni\u0005|()R{\u0002yS";
      e[36] = "uI\"U,[6\u000ew\u0012VT%OH\u0011gD5_$Z3T73q\u0019)F$_:M9DH";
      e[37] = "\u0001-9\n6\u0004\u0005-4\n\u000b\u0011\u0002y3\u001d\\B_(oM\u000b\u001d\u0006sj\u0017e\u0000\u0004(g";
      e[38] = "@\u0017:)4(\u0011\u00138<\n)\u001bG!5]{C\u0013zf\nz\u001eE*h6&\u0001\u0017";
      e[39] = "M#ULd\u001d\u0017|I\tZi4\u001fwh\u000bs.\u0012ny\u0001$O9\\I D\f~\t\u000e";
      e[40] = "%x5fFxf?`!<u~~%jgud\u0002c+Cw{82 Fj\u0018";
      e[41] = "`m\t\u0002\u000e\u00167x\u0014E3\u000b\"~\u0005XH'4e\u000bF^-2x\u0001<\b\b>=QL_\u001d#zl\u0002]\f2xVZO\u000b7\u0003";
      e[42] = "K\u001cxBb#B\u0000gN\u001dn{Jw\u001a#\u007f\u000b\u001db\u0007dB@\u001f|A 2\u0017\na\u0006\u001d";
      e[43] = "u@(\u0007\u0007q~L7\t?i)\u00005k\u0006>;\r%\u0007Mj+\u000fI";
      e[44] = "\u0001wW;.%R)V$\u0011/Q3)&`@\u0005~\u00156},N*\u00054\u0011";
      e[45] = "\u0002N@zf\u0002\tB_t^\u001cZ\u0005g{.\u00003@O|7\u0007\t\u0018]{2|";
      e[46] = "\u001dM\u0005yp\u001bLF\u0000d\u0013@]\u0010\u0000\u007foF[}K&rM\u0019\u0003@*mC!";
      e[47] = "\u000599Er`\u0001 iI\u0013\u0002l{6^-a\u001c,#Cj\\";
      e[48] = "x\u0010@*\u000er\u007fM[\"3}/T^t_O{\u0012\u000e(\t\u0018yF[-\u000eh.SFj3";
      e[49] = "8\u007fc\u001d\u000b\u0017\"{{\tpI6`~\u0015\u001c{a$$KH,9yyO\u0016B${\"Bp\u00125vw\tJJ'qrr";
      e[50] = "zY\ren?-L\u0010\"S4<]\u0013').'Xh2kv1\t\n=6!37S56q|G\u0004 +6A";
      e[51] = "w\fv<~\u0013-Sjy@CH\u0006v(%G0\u0000()%*\"\u000fy!-R$Qx!@";
      e[52] = "/\u001e.\u0000|Hw\u000b$\u0014CYr\u00132\u0015\u0018YhotT<[wU%_9F\u0014";
      e[53] = "B<\u001d\\[\u001c\u001e#O3\u000b\\\u0012\"\u001bO\rZ\u007fiBR\u0006\u0018\u0001bNM\b ";
      e[54] = "M\u007f~\rujB,*\u0019\u00118J#@Z .[#,\u0011t>YO~\r{8]u&\u001f|=&";
      e[55] = "\u000ev/}K\"M1z:1:NpE9\u0000=N`)rT-L\f|1N?_`7e^=35t\u007fL._~ oNB";
      e[56] = "\u0004DlH\\\b\u0000]<D=Αm\u0006cS\u0003\t\u001dQvND4\u0001BcY\u0005\u0005\u001fBuD=";
      e[57] = "}e\u00102t-m.\u00041\u0016:q{j3',`{\u0006xs<b\u0017Td|:f-\fv{?\u001d";
      e[58] = "!B\u000e|`Q}@\u0001#^ϯL\u000e\u000e(7OvV\u001c/24";
      e[59] = "S\u001d7`c3\tB+%]U-9\u0018O\u0016C61\u000f\u0018f{\n\u0019kd>n\u0000\r";
      e[60] = "\u0002h\u0005_g\u000e\u0002m\u0005\u0016YG=4\u000eCgVMc\u001b^ k\u0006a\u0005\u0018d\u001bQt\u0018_Y";
      e[61] = "tf\u0014,E6{5@8!ds:c&E\rq6L'\u0018</5E%!3q<C9\u001bkc;FB";
      e[62] = "fp\\%>l1eAb\u0003`:Z^dnf\u0016wBv\u0003'3{\u0007&sp&f@\u001b";
      e[63] = "-N\f/!9;\u0014\u0001'M 95\u001d01I&\u0010\u0016z<6}A\u0006vM)0\u000bD)39{\u001fGK";
      e[64] = "R13H\u000f\t\u0005$.\u000f2\u001d\u000499\nRy\u0000go\u0006\f\u001b\u000f:8\u00042";
      e[65] = "N\u0014ST,\u0011\u0019\u0001N\u0013\u0011\n\u0012\u001cJ\u0003p\u0007\u000ezWQ`\u0001\u001b\n\r\u0003c\u0004uDX\u0000x\u001aO\u001cJ\u0007}a";
      e[66] = " TtOlrwAi\bQygSk\r*]zFqqjl~\u0004,\u0001=ycC\u0011O?hrA+\u0017-ow:";
      e[67] = "[K>f1!K\u0000*eS#\\p>$:.;]%4b.D\u0006t$n__X.o\" \u0004\t>cS";
      e[68] = "TAs\f\u0006\u0012\fTy\u00189\u0016\u0012L\u0015Q\b\u0011\u0012\\y\u001a\\\u0001\u00100,YF\u0013\u0003\\g\rV\u0011o\t$\u0017D\u0002\u0003Bp\u0007Fn";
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
               var12 = b(129523712114048L, 0L);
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
               var23 = b(129523712114048L, 0L);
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
               var23 = b(129523712114048L, 0L);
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
         if (var8 != 's' && var8 != 'j' && var8 != 165 && var8 != 'a') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 205) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'r') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 's') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'j') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 165) {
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
         throw new RuntimeException("org/rusherhack/client/api/utils/registry/EntityTypeRegistry" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
