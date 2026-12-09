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
import java.util.function.Supplier;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_2596;
import net.minecraft.class_2960;
import net.minecraft.class_9094;
import net.minecraft.class_9145;
import net.minecraft.class_9152;
import org.rusherhack.local.LocalAccess;

public final class C_21404A {
   public static final HashMap<class_9145<?>, Supplier<String>> ħ;
   public static final HashMap<class_9145<?>, Supplier<String>> Ћ;
   private static final long a = C_D10D50.a(2980811003468647639L, -1881145105413627581L, MethodHandles.lookup().lookupClass()).a(17202271477410L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[82];
   private static final String[] f = new String[82];

   static {
      a();
      long var0 = a ^ 104395504916822L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[12];
      int var7 = 0;
      String var6 = "4ÉÙ¡¬µæÝ\u0099#\u0092\u009b4ä\u0091Ô\u0010ró®È\rt\f7®\u0005d^\u0098\u0017\u0010á\u0010q\u0011M\u0087ZrwÏ§\u0099\u0091ºQe\u009b\u0018\u0018óbÒà\n§Ã¤\u0001å6Â6\u0089X]é\u001f\u0010%\u0081¦aw\u0010AÒÝ{|(]ùôPM\u00144RZr\u0010ê\u008ejX\u009eù\"Ð\u001eM\u0019F\u000esÃ\n\u0018w\u0086¨å¾\u0081©ìÓÉ~ÏþóÒ²Ï\tÛ+kxGÂ\u0010+øqyãÉpËÜ¬àlÄàÎÈ\u0010\u00158¡Õ}\u0011'[\u007f\u009e\u0091Sv?~ÿ\u0010Z\b@@\u0092'\u0003¿Ûy[1 A+µ";
      int var8 = "4ÉÙ¡¬µæÝ\u0099#\u0092\u009b4ä\u0091Ô\u0010ró®È\rt\f7®\u0005d^\u0098\u0017\u0010á\u0010q\u0011M\u0087ZrwÏ§\u0099\u0091ºQe\u009b\u0018\u0018óbÒà\n§Ã¤\u0001å6Â6\u0089X]é\u001f\u0010%\u0081¦aw\u0010AÒÝ{|(]ùôPM\u00144RZr\u0010ê\u008ejX\u009eù\"Ð\u001eM\u0019F\u000esÃ\n\u0018w\u0086¨å¾\u0081©ìÓÉ~ÏþóÒ²Ï\tÛ+kxGÂ\u0010+øqyãÉpËÜ¬àlÄàÎÈ\u0010\u00158¡Õ}\u0011'[\u007f\u009e\u0091Sv?~ÿ\u0010Z\b@@\u0092'\u0003¿Ûy[1 A+µ"
         .length();
      char var5 = 16;
      int var14 = -1;

      label27:
      while (true) {
         String var15 = var6.substring(++var14, var14 + var5);
         byte var10001 = -1;

         while (true) {
            byte[] var10 = var2.doFinal(var15.getBytes("ISO-8859-1"));
            String var21 = a(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var21;
                  if ((var14 += var5) >= var8) {
                     b = var9;
                     c = new String[12];
                     ħ = new HashMap<>();
                     Ћ = new HashMap<>();
                     class_9094 var11 = new class_9094();
                     class_9152 var12 = new class_9152();
                     var11.equals(var12);
                     return;
                  }

                  var5 = var6.charAt(var14);
                  break;
               default:
                  var9[var7++] = var21;
                  if ((var14 += var5) < var8) {
                     var5 = var6.charAt(var14);
                     continue label27;
                  }

                  var6 = "\u009f-^¹Fl\u001dUõñ\u0099w²H4\u0012Ìß£ÆW\u008ad\u009a\u0010\u0093MAÏX\u0081e\u0013ußÅ\bÃ²\u007fH";
                  var8 = "\u009f-^¹Fl\u001dUõñ\u0099w²H4\u0012Ìß£ÆW\u008ad\u009a\u0010\u0093MAÏX\u0081e\u0013ußÅ\bÃ²\u007fH".length();
                  var5 = 24;
                  var14 = -1;
            }

            var15 = var6.substring(++var14, var14 + var5);
            var10001 = 0;
         }
      }
   }

   public static String Բ(class_2596<?> param0, boolean param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_21404A.a J
      // 003: ldc2_w 119070908362371
      // 006: lxor
      // 007: lstore 2
      // 008: aload 0
      // 009: astore 5
      // 00b: aload 5
      // 00d: invokeinterface net/minecraft/class_2596.getClass ()Ljava/lang/Class; 1
      // 012: astore 0
      // 013: ldc2_w -7643530866554418526
      // 016: lload 2
      // 017: pop2
      // 018: pop2
      // 019: invokestatic org/rusherhack/client/impl/C_95D639.ӧ ()[Ljava/lang/String;
      // 01c: new java/lang/StringBuilder
      // 01f: dup
      // 020: invokespecial java/lang/StringBuilder.<init> ()V
      // 023: astore 6
      // 025: aload 0
      // 026: ldc2_w -7641741872681591746
      // 029: lload 2
      // 02a: pop2
      // 02b: pop2
      // 02c: invokevirtual java/lang/Class.getName ()Ljava/lang/String;
      // 02f: ldc "6"
      // 031: ldc2_w -7641350753292287466
      // 034: lload 2
      // 035: pop2
      // 036: pop2
      // 037: checkcast java/lang/String
      // 03a: invokestatic org/rusherhack/client/impl/render/C_1F2043.ӭ (Ljava/lang/String;)Ljava/lang/String;
      // 03d: ldc "7"
      // 03f: ldc2_w -7641350753292287466
      // 042: lload 2
      // 043: pop2
      // 044: pop2
      // 045: checkcast java/lang/String
      // 048: invokestatic org/rusherhack/client/impl/render/C_1F2043.ӭ (Ljava/lang/String;)Ljava/lang/String;
      // 04b: ldc2_w -7641803279574786504
      // 04e: lload 2
      // 04f: pop2
      // 050: pop2
      // 051: checkcast java/lang/CharSequence
      // 054: checkcast java/lang/CharSequence
      // 057: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 05a: astore 7
      // 05c: astore 4
      // 05e: ldc2_w -7642566754653017783
      // 061: lload 2
      // 062: pop2
      // 063: pop2
      // 064: getstatic org/rusherhack/client/C_A23D59.ė Ljava/util/Map;
      // 067: aload 7
      // 069: dup
      // 06a: ldc2_w -7642298747006786512
      // 06d: lload 2
      // 06e: pop2
      // 06f: pop2
      // 070: invokeinterface java/util/Map.getOrDefault (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 075: checkcast java/lang/String
      // 078: dup
      // 079: astore 7
      // 07b: ldc "7"
      // 07d: ldc2_w -7641350753292287466
      // 080: lload 2
      // 081: pop2
      // 082: pop2
      // 083: checkcast java/lang/String
      // 086: invokestatic org/rusherhack/client/impl/render/C_1F2043.ӭ (Ljava/lang/String;)Ljava/lang/String;
      // 089: ldc2_w -7641054957520697541
      // 08c: lload 2
      // 08d: pop2
      // 08e: pop2
      // 08f: checkcast java/lang/String
      // 092: invokevirtual java/lang/String.lastIndexOf (Ljava/lang/String;)I
      // 095: dup
      // 096: istore 8
      // 098: aload 4
      // 09a: ifnonnull 118
      // 09d: iflt 0f1
      // 0a0: goto 0b0
      // 0a3: ldc2_w -7641639667002421009
      // 0a6: lload 2
      // 0a7: pop2
      // 0a8: pop2
      // 0a9: checkcast java/lang/Exception
      // 0ac: invokestatic org/rusherhack/client/impl/C_21404A.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0af: athrow
      // 0b0: aload 7
      // 0b2: iload 8
      // 0b4: bipush 2
      // 0b5: bipush 3
      // 0b6: ixor
      // 0b7: dup
      // 0b8: dup
      // 0b9: pop2
      // 0ba: iadd
      // 0bb: ldc2_w -7643043760692543782
      // 0be: lload 2
      // 0bf: pop2
      // 0c0: pop2
      // 0c1: invokevirtual java/lang/String.substring (I)Ljava/lang/String;
      // 0c4: ldc "<"
      // 0c6: ldc2_w -7641350753292287466
      // 0c9: lload 2
      // 0ca: pop2
      // 0cb: pop2
      // 0cc: checkcast java/lang/String
      // 0cf: invokestatic org/rusherhack/client/impl/render/C_1F2043.ӭ (Ljava/lang/String;)Ljava/lang/String;
      // 0d2: ldc "6"
      // 0d4: ldc2_w -7641350753292287466
      // 0d7: lload 2
      // 0d8: pop2
      // 0d9: pop2
      // 0da: checkcast java/lang/String
      // 0dd: invokestatic org/rusherhack/client/impl/render/C_1F2043.ӭ (Ljava/lang/String;)Ljava/lang/String;
      // 0e0: ldc2_w -7641803279574786504
      // 0e3: lload 2
      // 0e4: pop2
      // 0e5: pop2
      // 0e6: checkcast java/lang/CharSequence
      // 0e9: checkcast java/lang/CharSequence
      // 0ec: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 0ef: astore 7
      // 0f1: aload 6
      // 0f3: aload 7
      // 0f5: ldc2_w -7643505993907296121
      // 0f8: lload 2
      // 0f9: pop2
      // 0fa: pop2
      // 0fb: checkcast java/lang/String
      // 0fe: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 101: aload 4
      // 103: ifnonnull 320
      // 106: pop
      // 107: iload 1
      // 108: goto 118
      // 10b: ldc2_w -7641639667002421009
      // 10e: lload 2
      // 10f: pop2
      // 110: pop2
      // 111: checkcast java/lang/Exception
      // 114: invokestatic org/rusherhack/client/impl/C_21404A.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 117: athrow
      // 118: ifeq 31e
      // 11b: new java/util/ArrayList
      // 11e: dup
      // 11f: invokespecial java/util/ArrayList.<init> ()V
      // 122: astore 1
      // 123: aload 0
      // 124: dup
      // 125: astore 0
      // 126: ifnull 19e
      // 129: aload 4
      // 12b: ifnonnull 31e
      // 12e: goto 13e
      // 131: ldc2_w -7641639667002421009
      // 134: lload 2
      // 135: pop2
      // 136: pop2
      // 137: checkcast java/lang/Exception
      // 13a: invokestatic org/rusherhack/client/impl/C_21404A.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 13d: athrow
      // 13e: aload 0
      // 13f: aload 4
      // 141: ifnonnull 19b
      // 144: goto 154
      // 147: ldc2_w -7641639667002421009
      // 14a: lload 2
      // 14b: pop2
      // 14c: pop2
      // 14d: checkcast java/lang/Exception
      // 150: invokestatic org/rusherhack/client/impl/C_21404A.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 153: athrow
      // 154: ldc net/minecraft/class_2596
      // 156: if_acmpne 17a
      // 159: goto 169
      // 15c: ldc2_w -7641639667002421009
      // 15f: lload 2
      // 160: pop2
      // 161: pop2
      // 162: checkcast java/lang/Exception
      // 165: invokestatic org/rusherhack/client/impl/C_21404A.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 168: athrow
      // 169: aload 1
      // 16a: goto 19f
      // 16d: ldc2_w -7641639667002421009
      // 170: lload 2
      // 171: pop2
      // 172: pop2
      // 173: checkcast java/lang/Exception
      // 176: invokestatic org/rusherhack/client/impl/C_21404A.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 179: athrow
      // 17a: aload 1
      // 17b: aload 0
      // 17c: ldc2_w -7643595576541612156
      // 17f: lload 2
      // 180: pop2
      // 181: pop2
      // 182: invokevirtual java/lang/Class.getDeclaredFields ()[Ljava/lang/reflect/Field;
      // 185: ldc2_w -7643423044867308392
      // 188: lload 2
      // 189: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_21404A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18e: aload 0
      // 18f: ldc2_w -7642489252600642688
      // 192: lload 2
      // 193: pop2
      // 194: pop2
      // 195: invokevirtual java/lang/Class.getSuperclass ()Ljava/lang/Class;
      // 198: astore 0
      // 199: pop
      // 19a: aload 0
      // 19b: goto 126
      // 19e: aload 1
      // 19f: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, org/rusherhack/client/impl/C_21404A.lambda$deserializePacket$2 (Ljava/lang/reflect/Field;)Z, (Ljava/lang/reflect/Field;)Z ]
      // 1a4: ldc2_w -7642988259200126985
      // 1a7: lload 2
      // 1a8: pop2
      // 1a9: pop2
      // 1aa: checkcast java/util/function/Predicate
      // 1ad: invokeinterface java/util/Collection.removeIf (Ljava/util/function/Predicate;)Z 2
      // 1b2: aload 6
      // 1b4: sipush 30487
      // 1b7: ldc2_w 5373494548261901522
      // 1ba: lload 2
      // 1bb: lxor
      // 1bc: pop2
      // 1bd: pop
      // 1be: ldc_w "<enc:3c75ffeb>"
      // 1c1: ldc2_w -7641350753292287466
      // 1c4: lload 2
      // 1c5: pop2
      // 1c6: pop2
      // 1c7: checkcast java/lang/String
      // 1ca: invokestatic org/rusherhack/client/impl/render/C_1F2043.ӭ (Ljava/lang/String;)Ljava/lang/String;
      // 1cd: ldc2_w -7643505993907296121
      // 1d0: lload 2
      // 1d1: pop2
      // 1d2: pop2
      // 1d3: checkcast java/lang/String
      // 1d6: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 1d9: aload 1
      // 1da: ldc2_w -7641846440845873223
      // 1dd: lload 2
      // 1de: pop2
      // 1df: pop2
      // 1e0: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 1e5: astore 1
      // 1e6: pop2
      // 1e7: aload 1
      // 1e8: ldc2_w -7642438636554368175
      // 1eb: lload 2
      // 1ec: pop2
      // 1ed: pop2
      // 1ee: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 1f3: ifeq 300
      // 1f6: aload 1
      // 1f7: ldc2_w -7641191358335132798
      // 1fa: lload 2
      // 1fb: pop2
      // 1fc: pop2
      // 1fd: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 202: checkcast java/lang/reflect/Field
      // 205: astore 0
      // 206: aload 6
      // 208: sipush 10480
      // 20b: ldc2_w 6591751541640579896
      // 20e: lload 2
      // 20f: lxor
      // 210: pop2
      // 211: pop
      // 212: ldc_w "U8"
      // 215: aload 0
      // 216: bipush 4
      // 217: bipush 5
      // 218: ixor
      // 219: dup
      // 21a: dup
      // 21b: pop2
      // 21c: ldc2_w -7642826301394537898
      // 21f: lload 2
      // 220: pop2
      // 221: pop2
      // 222: invokevirtual java/lang/reflect/Field.setAccessible (Z)V
      // 225: ldc2_w -7641350753292287466
      // 228: lload 2
      // 229: pop2
      // 22a: pop2
      // 22b: checkcast java/lang/String
      // 22e: invokestatic org/rusherhack/client/impl/render/C_1F2043.ӭ (Ljava/lang/String;)Ljava/lang/String;
      // 231: ldc2_w -7643505993907296121
      // 234: lload 2
      // 235: pop2
      // 236: pop2
      // 237: checkcast java/lang/String
      // 23a: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 23d: aload 0
      // 23e: ldc2_w -7641566897697557238
      // 241: lload 2
      // 242: pop2
      // 243: pop2
      // 244: invokevirtual java/lang/reflect/Field.getName ()Ljava/lang/String;
      // 247: astore 7
      // 249: pop
      // 24a: ldc2_w -7641992999775053313
      // 24d: lload 2
      // 24e: pop2
      // 24f: pop2
      // 250: getstatic org/rusherhack/client/C_A23D59.ů Ljava/util/Map;
      // 253: aload 7
      // 255: dup
      // 256: ldc2_w -7642298747006786512
      // 259: lload 2
      // 25a: pop2
      // 25b: pop2
      // 25c: invokeinterface java/util/Map.getOrDefault (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 261: checkcast java/lang/String
      // 264: astore 7
      // 266: aload 6
      // 268: aload 7
      // 26a: ldc2_w -7643505993907296121
      // 26d: lload 2
      // 26e: pop2
      // 26f: pop2
      // 270: checkcast java/lang/String
      // 273: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 276: sipush 4452
      // 279: ldc2_w 8542080471683658415
      // 27c: lload 2
      // 27d: lxor
      // 27e: pop2
      // 27f: pop
      // 280: ldc_w "O8"
      // 283: ldc2_w -7641350753292287466
      // 286: lload 2
      // 287: pop2
      // 288: pop2
      // 289: checkcast java/lang/String
      // 28c: invokestatic org/rusherhack/client/impl/render/C_1F2043.ӭ (Ljava/lang/String;)Ljava/lang/String;
      // 28f: ldc2_w -7643505993907296121
      // 292: lload 2
      // 293: pop2
      // 294: pop2
      // 295: checkcast java/lang/String
      // 298: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 29b: pop
      // 29c: aload 6
      // 29e: aload 0
      // 29f: aload 5
      // 2a1: ldc2_w -7644208928442305004
      // 2a4: lload 2
      // 2a5: pop2
      // 2a6: pop2
      // 2a7: invokevirtual java/lang/reflect/Field.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 2aa: bipush 3
      // 2ab: bipush 4
      // 2ac: iand
      // 2ad: bipush 1
      // 2ae: dup
      // 2af: pop2
      // 2b0: ldc2_w -7643349542472852540
      // 2b3: lload 2
      // 2b4: pop2
      // 2b5: pop2
      // 2b6: invokestatic org/rusherhack/client/impl/C_21404A.ʯ (Ljava/lang/Object;I)Ljava/lang/String;
      // 2b9: ldc2_w -7643505993907296121
      // 2bc: lload 2
      // 2bd: pop2
      // 2be: pop2
      // 2bf: checkcast java/lang/String
      // 2c2: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 2c5: pop
      // 2c6: aload 6
      // 2c8: aload 4
      // 2ca: ifnonnull 31d
      // 2cd: goto 2e0
      // 2d0: ldc2_w -7641639667002421009
      // 2d3: lload 2
      // 2d4: pop2
      // 2d5: pop2
      // 2d6: checkcast java/lang/Exception
      // 2d9: invokestatic org/rusherhack/client/impl/C_21404A.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 2dc: athrow
      // 2dd: pop
      // 2de: aload 6
      // 2e0: ldc_w "\u0012"
      // 2e3: ldc2_w -7641350753292287466
      // 2e6: lload 2
      // 2e7: pop2
      // 2e8: pop2
      // 2e9: checkcast java/lang/String
      // 2ec: invokestatic org/rusherhack/client/impl/render/C_1F2043.ӭ (Ljava/lang/String;)Ljava/lang/String;
      // 2ef: ldc2_w -7643505993907296121
      // 2f2: lload 2
      // 2f3: pop2
      // 2f4: pop2
      // 2f5: checkcast java/lang/String
      // 2f8: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 2fb: pop
      // 2fc: aload 1
      // 2fd: goto 1e8
      // 300: aload 6
      // 302: ldc_w "e"
      // 305: ldc2_w -7641350753292287466
      // 308: lload 2
      // 309: pop2
      // 30a: pop2
      // 30b: checkcast java/lang/String
      // 30e: invokestatic org/rusherhack/client/impl/render/C_1F2043.ӭ (Ljava/lang/String;)Ljava/lang/String;
      // 311: ldc2_w -7643505993907296121
      // 314: lload 2
      // 315: pop2
      // 316: pop2
      // 317: checkcast java/lang/String
      // 31a: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 31d: pop
      // 31e: aload 6
      // 320: ldc2_w -7642791778739703330
      // 323: lload 2
      // 324: pop2
      // 325: pop2
      // 326: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 329: aload 4
      // 32b: ifnull 365
      // 32e: ldc2_w -7643121030978336965
      // 331: lload 2
      // 332: pop2
      // 333: pop2
      // 334: invokestatic org/rusherhack/core/setting/Setting.ԉ ()Z
      // 337: ifeq 35b
      // 33a: goto 34a
      // 33d: ldc2_w -7641639667002421009
      // 340: lload 2
      // 341: pop2
      // 342: pop2
      // 343: checkcast java/lang/Exception
      // 346: invokestatic org/rusherhack/client/impl/C_21404A.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 349: athrow
      // 34a: bipush 0
      // 34b: goto 35c
      // 34e: ldc2_w -7641639667002421009
      // 351: lload 2
      // 352: pop2
      // 353: pop2
      // 354: checkcast java/lang/Exception
      // 357: invokestatic org/rusherhack/client/impl/C_21404A.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 35a: athrow
      // 35b: bipush 1
      // 35c: ldc2_w -7642384904295962335
      // 35f: lload 2
      // 360: pop2
      // 361: pop2
      // 362: invokestatic org/rusherhack/core/setting/Setting.Ǭ (Z)V
      // 365: areturn
   }

   public static String ʯ(Object param0, int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_21404A.a J
      // 003: ldc2_w 116666660938098
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 6493556778185885011
      // 00b: lload 2
      // 00c: invokedynamic X (JJ)[Ljava/lang/String; bsm=org/rusherhack/client/impl/C_21404A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 4
      // 013: aload 0
      // 014: astore 5
      // 016: aload 5
      // 018: ifnonnull 03c
      // 01b: sipush 5304
      // 01e: ldc2_w 8783088271026043008
      // 021: lload 2
      // 022: lxor
      // 023: pop2
      // 024: pop
      // 025: ldc_w "<enc:702a2c6e>"
      // 028: ldc2_w 6486715810840202727
      // 02b: lload 2
      // 02c: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_21404A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 031: areturn
      // 032: ldc2_w 6485877689228631838
      // 035: lload 2
      // 036: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/C_21404A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03b: athrow
      // 03c: sipush 7862
      // 03f: ldc2_w 9161446090244108934
      // 042: lload 2
      // 043: lxor
      // 044: pop2
      // 045: pop
      // 046: ldc_w "U8"
      // 049: ldc2_w 6486715810840202727
      // 04c: lload 2
      // 04d: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_21404A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 052: iload 1
      // 053: ldc2_w 6493785476559968364
      // 056: lload 2
      // 057: invokedynamic h (Ljava/lang/Object;IJJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_21404A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05c: astore 0
      // 05d: aload 5
      // 05f: instanceof java/util/List
      // 062: aload 4
      // 064: ifnonnull 14e
      // 067: ifeq 149
      // 06a: goto 077
      // 06d: ldc2_w 6485877689228631838
      // 070: lload 2
      // 071: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/C_21404A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: athrow
      // 077: aload 5
      // 079: checkcast java/util/List
      // 07c: astore 7
      // 07e: new java/lang/StringBuilder
      // 081: dup
      // 082: invokespecial java/lang/StringBuilder.<init> ()V
      // 085: dup
      // 086: astore 6
      // 088: aload 0
      // 089: ldc2_w 6493567906960762742
      // 08c: lload 2
      // 08d: invokedynamic h (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=org/rusherhack/client/impl/C_21404A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 092: sipush 28459
      // 095: ldc2_w 2272916744252900120
      // 098: lload 2
      // 099: lxor
      // 09a: pop2
      // 09b: pop
      // 09c: ldc_w "<enc:214ef199>"
      // 09f: ldc2_w 6486715810840202727
      // 0a2: lload 2
      // 0a3: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_21404A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: ldc2_w 6493567906960762742
      // 0ab: lload 2
      // 0ac: invokedynamic h (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=org/rusherhack/client/impl/C_21404A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1: aload 7
      // 0b3: ldc2_w 6486225210694410312
      // 0b6: lload 2
      // 0b7: invokedynamic h (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=org/rusherhack/client/impl/C_21404A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc: astore 8
      // 0be: pop
      // 0bf: aload 8
      // 0c1: ldc2_w 6485637415211304096
      // 0c4: lload 2
      // 0c5: invokedynamic h (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_21404A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ca: ifeq 11c
      // 0cd: aload 8
      // 0cf: dup
      // 0d0: ldc2_w 6486325448114803827
      // 0d3: lload 2
      // 0d4: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_21404A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9: astore 9
      // 0db: aload 6
      // 0dd: aload 0
      // 0de: ldc2_w 6493567906960762742
      // 0e1: lload 2
      // 0e2: invokedynamic h (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=org/rusherhack/client/impl/C_21404A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: aload 9
      // 0e9: iload 1
      // 0ea: bipush 3
      // 0eb: bipush 1
      // 0ec: ishr
      // 0ed: dup
      // 0ee: dup
      // 0ef: pop2
      // 0f0: iadd
      // 0f1: ldc2_w 6493161822899737653
      // 0f4: lload 2
      // 0f5: invokedynamic X (Ljava/lang/Object;IJJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_21404A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fa: ldc2_w 6493567906960762742
      // 0fd: lload 2
      // 0fe: invokedynamic h (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=org/rusherhack/client/impl/C_21404A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 103: ldc_w "\u0012"
      // 106: ldc2_w 6486715810840202727
      // 109: lload 2
      // 10a: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_21404A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: ldc2_w 6493567906960762742
      // 112: lload 2
      // 113: invokedynamic h (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=org/rusherhack/client/impl/C_21404A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 118: pop
      // 119: goto 0c1
      // 11c: aload 6
      // 11e: dup
      // 11f: aload 0
      // 120: ldc2_w 6493567906960762742
      // 123: lload 2
      // 124: invokedynamic h (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=org/rusherhack/client/impl/C_21404A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 129: ldc_w "E"
      // 12c: ldc2_w 6486715810840202727
      // 12f: lload 2
      // 130: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_21404A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 135: ldc2_w 6493567906960762742
      // 138: lload 2
      // 139: invokedynamic h (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=org/rusherhack/client/impl/C_21404A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13e: pop
      // 13f: ldc2_w 6493732226954591791
      // 142: lload 2
      // 143: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_21404A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 148: areturn
      // 149: aload 5
      // 14b: instanceof java/util/Map
      // 14e: aload 4
      // 150: ifnonnull 28e
      // 153: ifeq 289
      // 156: goto 163
      // 159: ldc2_w 6485877689228631838
      // 15c: lload 2
      // 15d: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/C_21404A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 162: athrow
      // 163: aload 5
      // 165: checkcast java/util/Map
      // 168: astore 1
      // 169: new java/lang/StringBuilder
      // 16c: dup
      // 16d: invokespecial java/lang/StringBuilder.<init> ()V
      // 170: dup
      // 171: astore 6
      // 173: aload 0
      // 174: ldc2_w 6493567906960762742
      // 177: lload 2
      // 178: invokedynamic h (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=org/rusherhack/client/impl/C_21404A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17d: sipush 19544
      // 180: ldc2_w 7890272076398714989
      // 183: lload 2
      // 184: lxor
      // 185: pop2
      // 186: pop
      // 187: ldc_w "<enc:63d478a7>"
      // 18a: ldc2_w 6486715810840202727
      // 18d: lload 2
      // 18e: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_21404A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 193: ldc2_w 6493567906960762742
      // 196: lload 2
      // 197: invokedynamic h (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=org/rusherhack/client/impl/C_21404A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19c: aload 1
      // 19d: ldc2_w 6486843026841538017
      // 1a0: lload 2
      // 1a1: invokedynamic h (Ljava/lang/Object;JJ)Ljava/util/Set; bsm=org/rusherhack/client/impl/C_21404A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a6: ldc2_w 6485307354467686674
      // 1a9: lload 2
      // 1aa: invokedynamic h (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=org/rusherhack/client/impl/C_21404A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1af: astore 8
      // 1b1: pop
      // 1b2: aload 8
      // 1b4: ldc2_w 6485637415211304096
      // 1b7: lload 2
      // 1b8: invokedynamic h (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_21404A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bd: ifeq 25c
      // 1c0: aload 8
      // 1c2: ldc2_w 6486325448114803827
      // 1c5: lload 2
      // 1c6: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_21404A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cb: checkcast java/util/Map$Entry
      // 1ce: astore 9
      // 1d0: aload 8
      // 1d2: aload 6
      // 1d4: aload 0
      // 1d5: ldc2_w 6493567906960762742
      // 1d8: lload 2
      // 1d9: invokedynamic h (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=org/rusherhack/client/impl/C_21404A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1de: aload 9
      // 1e0: ldc2_w 6486000588396816900
      // 1e3: lload 2
      // 1e4: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_21404A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e9: bipush 2
      // 1ea: bipush 5
      // 1eb: iand
      // 1ec: bipush 1
      // 1ed: dup
      // 1ee: pop2
      // 1ef: ldc2_w 6493161822899737653
      // 1f2: lload 2
      // 1f3: invokedynamic X (Ljava/lang/Object;IJJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_21404A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f8: ldc2_w 6493567906960762742
      // 1fb: lload 2
      // 1fc: invokedynamic h (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=org/rusherhack/client/impl/C_21404A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 201: sipush 31842
      // 204: ldc2_w 1805375046566465619
      // 207: lload 2
      // 208: lxor
      // 209: pop2
      // 20a: pop
      // 20b: ldc_w "O8"
      // 20e: ldc2_w 6486715810840202727
      // 211: lload 2
      // 212: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_21404A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 217: ldc2_w 6493567906960762742
      // 21a: lload 2
      // 21b: invokedynamic h (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=org/rusherhack/client/impl/C_21404A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 220: aload 9
      // 222: ldc2_w 6487122443345912170
      // 225: lload 2
      // 226: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_21404A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22b: bipush 2
      // 22c: bipush 5
      // 22d: iand
      // 22e: bipush 1
      // 22f: dup
      // 230: pop2
      // 231: ldc2_w 6493161822899737653
      // 234: lload 2
      // 235: invokedynamic X (Ljava/lang/Object;IJJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_21404A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23a: ldc2_w 6493567906960762742
      // 23d: lload 2
      // 23e: invokedynamic h (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=org/rusherhack/client/impl/C_21404A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 243: ldc_w "\u0012"
      // 246: ldc2_w 6486715810840202727
      // 249: lload 2
      // 24a: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_21404A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24f: ldc2_w 6493567906960762742
      // 252: lload 2
      // 253: invokedynamic h (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=org/rusherhack/client/impl/C_21404A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 258: pop
      // 259: goto 1b4
      // 25c: aload 6
      // 25e: dup
      // 25f: aload 0
      // 260: ldc2_w 6493567906960762742
      // 263: lload 2
      // 264: invokedynamic h (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=org/rusherhack/client/impl/C_21404A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 269: ldc_w "e"
      // 26c: ldc2_w 6486715810840202727
      // 26f: lload 2
      // 270: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_21404A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 275: ldc2_w 6493567906960762742
      // 278: lload 2
      // 279: invokedynamic h (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=org/rusherhack/client/impl/C_21404A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27e: pop
      // 27f: ldc2_w 6493732226954591791
      // 282: lload 2
      // 283: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_21404A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 288: areturn
      // 289: aload 5
      // 28b: instanceof net/minecraft/class_3965
      // 28e: aload 4
      // 290: ifnonnull 409
      // 293: ifeq 404
      // 296: goto 2a3
      // 299: ldc2_w 6485877689228631838
      // 29c: lload 2
      // 29d: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/C_21404A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a2: athrow
      // 2a3: aload 5
      // 2a5: checkcast net/minecraft/class_3965
      // 2a8: astore 1
      // 2a9: new java/lang/StringBuilder
      // 2ac: dup
      // 2ad: invokespecial java/lang/StringBuilder.<init> ()V
      // 2b0: dup
      // 2b1: astore 6
      // 2b3: aload 0
      // 2b4: ldc2_w 6493567906960762742
      // 2b7: lload 2
      // 2b8: invokedynamic h (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=org/rusherhack/client/impl/C_21404A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bd: sipush 18943
      // 2c0: ldc2_w 7406923450166863305
      // 2c3: lload 2
      // 2c4: lxor
      // 2c5: pop2
      // 2c6: pop
      // 2c7: ldc_w "<enc:704d4991>"
      // 2ca: ldc2_w 6486715810840202727
      // 2cd: lload 2
      // 2ce: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_21404A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d3: ldc2_w 6493567906960762742
      // 2d6: lload 2
      // 2d7: invokedynamic h (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=org/rusherhack/client/impl/C_21404A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2dc: aload 6
      // 2de: aload 0
      // 2df: ldc2_w 6493567906960762742
      // 2e2: lload 2
      // 2e3: invokedynamic h (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=org/rusherhack/client/impl/C_21404A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e8: sipush 9554
      // 2eb: ldc2_w 423520714759637349
      // 2ee: lload 2
      // 2ef: lxor
      // 2f0: pop2
      // 2f1: pop
      // 2f2: ldc_w "<enc:512542aa>"
      // 2f5: ldc2_w 6486715810840202727
      // 2f8: lload 2
      // 2f9: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_21404A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fe: ldc2_w 6493567906960762742
      // 301: lload 2
      // 302: invokedynamic h (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=org/rusherhack/client/impl/C_21404A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 307: aload 1
      // 308: ldc2_w 6486114086366161138
      // 30b: lload 2
      // 30c: invokedynamic h (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/impl/C_21404A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 311: ldc2_w 6493336383021861659
      // 314: lload 2
      // 315: invokedynamic h (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=org/rusherhack/client/impl/C_21404A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31a: ldc_w "\u0012"
      // 31d: ldc2_w 6486715810840202727
      // 320: lload 2
      // 321: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_21404A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 326: ldc2_w 6493567906960762742
      // 329: lload 2
      // 32a: invokedynamic h (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=org/rusherhack/client/impl/C_21404A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32f: aload 6
      // 331: dup_x2
      // 332: aload 0
      // 333: ldc2_w 6493567906960762742
      // 336: lload 2
      // 337: invokedynamic h (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=org/rusherhack/client/impl/C_21404A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33c: sipush 14027
      // 33f: ldc2_w 5235622567473519353
      // 342: lload 2
      // 343: lxor
      // 344: pop2
      // 345: pop
      // 346: ldc_w "<enc:7b1a32e>"
      // 349: ldc2_w 6486715810840202727
      // 34c: lload 2
      // 34d: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_21404A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 352: ldc2_w 6493567906960762742
      // 355: lload 2
      // 356: invokedynamic h (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=org/rusherhack/client/impl/C_21404A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35b: aload 1
      // 35c: ldc2_w 6493263453600888016
      // 35f: lload 2
      // 360: invokedynamic h (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=org/rusherhack/client/impl/C_21404A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 365: ldc2_w 6493336383021861659
      // 368: lload 2
      // 369: invokedynamic h (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=org/rusherhack/client/impl/C_21404A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36e: ldc_w "\u0012"
      // 371: ldc2_w 6486715810840202727
      // 374: lload 2
      // 375: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_21404A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37a: ldc2_w 6493567906960762742
      // 37d: lload 2
      // 37e: invokedynamic h (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=org/rusherhack/client/impl/C_21404A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 383: aload 6
      // 385: aload 0
      // 386: ldc2_w 6493567906960762742
      // 389: lload 2
      // 38a: invokedynamic h (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=org/rusherhack/client/impl/C_21404A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38f: sipush 21511
      // 392: ldc2_w 3339603280212031548
      // 395: lload 2
      // 396: lxor
      // 397: pop2
      // 398: pop
      // 399: ldc_w "<enc:47e0e23f>"
      // 39c: ldc2_w 6486715810840202727
      // 39f: lload 2
      // 3a0: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_21404A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a5: ldc2_w 6493567906960762742
      // 3a8: lload 2
      // 3a9: invokedynamic h (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=org/rusherhack/client/impl/C_21404A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ae: aload 1
      // 3af: ldc2_w 6493902985134275009
      // 3b2: lload 2
      // 3b3: invokedynamic h (Ljava/lang/Object;JJ)Lnet/minecraft/class_2350; bsm=org/rusherhack/client/impl/C_21404A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b8: ldc2_w 6493336383021861659
      // 3bb: lload 2
      // 3bc: invokedynamic h (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=org/rusherhack/client/impl/C_21404A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c1: ldc_w "\u0012"
      // 3c4: ldc2_w 6486715810840202727
      // 3c7: lload 2
      // 3c8: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_21404A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3cd: ldc2_w 6493567906960762742
      // 3d0: lload 2
      // 3d1: invokedynamic h (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=org/rusherhack/client/impl/C_21404A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d6: aload 6
      // 3d8: aload 0
      // 3d9: ldc2_w 6493567906960762742
      // 3dc: lload 2
      // 3dd: invokedynamic h (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=org/rusherhack/client/impl/C_21404A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e2: ldc_w "e"
      // 3e5: ldc2_w 6486715810840202727
      // 3e8: lload 2
      // 3e9: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_21404A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ee: ldc2_w 6493567906960762742
      // 3f1: lload 2
      // 3f2: invokedynamic h (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/StringBuilder; bsm=org/rusherhack/client/impl/C_21404A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f7: pop
      // 3f8: pop2
      // 3f9: pop2
      // 3fa: ldc2_w 6493732226954591791
      // 3fd: lload 2
      // 3fe: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_21404A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 403: areturn
      // 404: aload 5
      // 406: instanceof net/minecraft/class_6880$class_6883
      // 409: aload 4
      // 40b: ifnonnull 460
      // 40e: ifeq 449
      // 411: goto 41e
      // 414: ldc2_w 6485877689228631838
      // 417: lload 2
      // 418: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/C_21404A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41d: athrow
      // 41e: aload 5
      // 420: checkcast net/minecraft/class_6880$class_6883
      // 423: ldc2_w 6487053694364113599
      // 426: lload 2
      // 427: invokedynamic h (Ljava/lang/Object;JJ)Lnet/minecraft/class_5321; bsm=org/rusherhack/client/impl/C_21404A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42c: ldc2_w 6485347788043233532
      // 42f: lload 2
      // 430: invokedynamic h (Ljava/lang/Object;JJ)Lnet/minecraft/class_2960; bsm=org/rusherhack/client/impl/C_21404A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 435: ldc2_w 6486538836636762538
      // 438: lload 2
      // 439: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_21404A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43e: areturn
      // 43f: ldc2_w 6485877689228631838
      // 442: lload 2
      // 443: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/C_21404A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 448: athrow
      // 449: aload 5
      // 44b: aload 4
      // 44d: ifnonnull 484
      // 450: instanceof net/minecraft/class_2596
      // 453: goto 460
      // 456: ldc2_w 6485877689228631838
      // 459: lload 2
      // 45a: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/C_21404A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45f: athrow
      // 460: ifeq 482
      // 463: aload 5
      // 465: checkcast net/minecraft/class_2596
      // 468: bipush 3
      // 469: bipush 5
      // 46a: iand
      // 46b: dup
      // 46c: dup
      // 46d: pop2
      // 46e: ldc2_w 6494178265726738296
      // 471: lload 2
      // 472: invokedynamic X (Ljava/lang/Object;ZJJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_21404A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 477: areturn
      // 478: ldc2_w 6485877689228631838
      // 47b: lload 2
      // 47c: invokedynamic X (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/C_21404A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 481: athrow
      // 482: aload 5
      // 484: invokevirtual java/lang/Object.toString ()Ljava/lang/String;
      // 487: areturn
   }

   public static void ԏ(class_9145<?> var0) {
      long var1 = a ^ 130399543885222L;
      long var10000 = 5103026372628396553L;
      HashMap var3 = Ћ;
      Supplier var10002 = () -> {
         long var1x = a ^ 137917005469066L;
         long var10001 = 3379140503215356837L;
         class_2960 var10000x = var0.comp_2231();
         var10001 = 3384710104654360267L;
         return var10000x.method_12832();
      };
      long var10003 = 5102322121421430410L;
      var3.put(var0, var10002);
   }

   public static void ɫ(class_9145<?> var0) {
      long var1 = a ^ 74632104055511L;
      long var10000 = -6223559425982228354L;
      HashMap var3 = ħ;
      Supplier var10002 = () -> {
         long var1x = a ^ 73328902195817L;
         long var10001 = 8144234068112663622L;
         class_2960 var10000x = var0.comp_2231();
         var10001 = 8150345678282649896L;
         return var10000x.method_12832();
      };
      long var10003 = -6215491308329242117L;
      var3.put(var0, var10002);
   }

   private static Exception a(Exception var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 30270;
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
            throw new RuntimeException("org/rusherhack/client/impl/C_21404A", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/C_21404A" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 29;
               case 1 -> 2;
               case 2 -> 35;
               case 3 -> 60;
               case 4 -> 59;
               case 5 -> 12;
               case 6 -> 18;
               case 7 -> 4;
               case 8 -> 13;
               case 9 -> 14;
               case 10 -> 32;
               case 11 -> 31;
               case 12 -> 57;
               case 13 -> 8;
               case 14 -> 38;
               case 15 -> 43;
               case 16 -> 1;
               case 17 -> 47;
               case 18 -> 55;
               case 19 -> 52;
               case 20 -> 51;
               case 21 -> 5;
               case 22 -> 34;
               case 23 -> 33;
               case 24 -> 6;
               case 25 -> 50;
               case 26 -> 30;
               case 27 -> 37;
               case 28 -> 48;
               case 29 -> 23;
               case 30 -> 53;
               case 31 -> 28;
               case 32 -> 24;
               case 33 -> 42;
               case 34 -> 58;
               case 35 -> 63;
               case 36 -> 25;
               case 37 -> 17;
               case 38 -> 26;
               case 39 -> 61;
               case 40 -> 39;
               case 41 -> 46;
               case 42 -> 0;
               case 43 -> 45;
               case 44 -> 44;
               case 45 -> 41;
               case 46 -> 22;
               case 47 -> 7;
               case 48 -> 20;
               case 49 -> 11;
               case 50 -> 15;
               case 51 -> 16;
               case 52 -> 56;
               case 53 -> 3;
               case 54 -> 49;
               case 55 -> 9;
               case 56 -> 27;
               case 57 -> 36;
               case 58 -> 62;
               case 59 -> 54;
               case 60 -> 40;
               case 61 -> 21;
               case 62 -> 10;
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

            f[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      e[0] = "\u0002g0#q\\\u001e}2\u007fkH\u000e~yno@\b{##jD\u001dyyп";
      e[1] = "\t?!r\u001b-\u00177;=}9\u00106\u001arE";
      e[2] = "s\"\u000b\u0003\u0000~x-\u001aLaps&\u001e\u0016";
      e[3] = "g\u000b?&\n?g\u000b(z\u00060}@(d\u0006%z1r9Sc";
      e[4] = "p4oW2?p4x\u000b>0j\u007fx\u0015>%m\u000e)@if";
      e[5] = "BGgy^QIHv6#IZO\u007f\u007f";
      e[6] = "H\u0001E\u0000#\u0011C\u000eTO\u007f\u0018D\fV\u0002ySd\tV\ri";
      e[7] = int.class;
      f[7] = "java/lang/Integer";
      e[8] = "W.\u0004%Hs\\!\u0015j\u0014z[#\u0017'\u00121p \u0016-\u0000vX=";
      e[9] = boolean.class;
      f[9] = "java/lang/Boolean";
      e[10] = "\u0015Y\bC4N\u0015Y\u001f\u001f8A\u000f\u0012\u001f\u00018T\bcNX`\u0011";
      e[11] = "qgV9\u000b\u0013ooLvh\u0007k\"e6Q\u0014b";
      e[12] = "x- SO\u0012x-7\u000fC\u001dbf7\u0011C\be\u0017bE\u001aK2+8\u001cQ\bI~lE\u0011";
      e[13] = "1\u0012.sD\u001b1\u00129/H\u0014+Y91H\u0001,(on\u001bC";
      e[14] = "d\u0004h Rxx\u001ej|Hlh\u001d!mLdn\u0018{ I`{\u001a!|Eco\u0013} Ĺ";
      e[15] = "\u0015wo7\u0000}\u001ex~x}e\r\u007fw1ld\u0016z}3\\";
      e[16] = "mrzOt5sz`\u0000\u0017!w";
      e[17] = "B/\\]nj\\'F\u0012\u0013z\\";
      e[18] = "%^wQ]V%^`\rQY?\u0015`\u0013QL8d0F\u0006\n";
      e[19] = "f(@h\u0010\u001ff(W4\u001c\u0010|cW*\u001c\u0005{\u0012\u0006uHF";
      e[20] = "\u000f'G\u0014dG\u0011/][\u0003F\u00004P\u0001%@";
      e[21] = "\u001c)I\rO^\u001c)^QCQ\u0006b^OCD\u0001\u0013\u000f\u0017\u0011";
      e[22] = "lCY463pY[h,'`Z\u0010y(/f_J4-+s]\u0010Ʋ";
      e[23] = "tP],hi\u0001pV#y&|hE$po\u0014";
      e[24] = "5m \u001f`S+e:P\u0002O,x";
      e[25] = "{\u0001eiF%p\u000et&-1r\u0005c|\u0001&\u007f";
      e[26] = "Dm{\u0012#\u0017DmlN/\u0018^&lP/\rYW=\u000f}F";
      e[27] = ",wQ`~30mS<d' n\u0018-`/&kB`Ĥ";
      e[28] = "r~\"Xhayq3\u0017\u0005eym\u0007\\7x}q7\\";
      e[29] = "VC\u0005\bz\u0017]L\u0014G\u0017\u0017]Q\u0000";
      e[30] = "Kwx\\QBWmz\u0000KVGn1\u0011LEA+l\u0017WCMkx\\pRPqv\u001cD";
      e[31] = void.class;
      f[31] = "java/lang/Void";
      e[32] = "PS(J=SN[2\u0005uSTQ*B|H\u0014b,NwOYS*N";
      e[33] = "2`y\u001c\u0007fG@r\u0013\u0016)\u001bIu\u0011\u0014d\u001d\u0002U\u0014\u0014k\r\u0017";
      e[34] = "\u0005?0v3G\u001b7*9^]\u00032#ti[\u000005";
      e[35] = "]#\u001f5\u0003FC+\u0005zn\\[.\f7YZX,";
      e[36] = "r\u001f1-6}\u0007?:\"'2f11)#h\u0012";
      e[37] = "NF?xc\u0007\u000e@9,\u0005S\u001f^\u001dvi]\u001cC5k~<OK`l?L\bX%t\u0005";
      e[38] = "b`X\u0018#P!t[\u0016D\\0l\u007f\u001d N0\u0010\u0018\u00055N%![\u000b?Y]";
      e[39] = "B7|E\u0017-Nn)\u001beq\u001f,,\u0013\tCNhvOZ\u0014C0 \r\u0007r\u0015=5De";
      e[40] = " \u0006T\tF7h\u0006[\u0011+ұ\u0011MD\tZ+|\u001b]\rNT*\r^\u0019T9|\u0014Z\r+";
      e[41] = "c\u0002v$Y95Gy0`f%';#\u001cf5|z#Xzd\f=0\u001db^B8 \u0007w'\u00068{^\u0007";
      e[42] = "AU\u001dy$5NGWt\u001f3MB\u001ddD3W>\f\u007fbf\u0017S[m}<+";
      e[43] = "Y\u0013\t\u0005qi\fR\u0018;ш\u0014\tS\u0014G7%PVZ\u000b";
      e[44] = "s\u0001)fi9&@8XżD#A4$/uzDzh";
      e[45] = "B\u0017\r\f\u001fnD\u001dW\u0012v0C\u0017\u0016}O'_\u001a\u0012L\f)U\rj";
      e[46] = "nQ\u001fAo\u0011$B\u001c_\u0006\b2a\u0002Tg\u0012::EUg\u0005*W\u0013Lc\u0011U";
      e[47] = "e\u001eE vD3\u0007A4\tM7\u001eX\u0010oE3\u0015c?\t\u0012%\u0004U.dD<\u0000AQ4@f\u0018\u001e!sS#\u0000$";
      e[48] = "_U\u0000F=.U\u0016O\u0019M0YQ\u001fF!\u0002\r\u0012@\u0011qUYP\u000eP/ePM\u0000\u0011M";
      e[49] = "\u0007Ti9\u0012>U\u0007<:lĢe\u000e9?\u0000~\u000e\u0001+u\r";
      e[50] = "|\u00103tgZ*\t7`\u0018M*\u00136lsZG\t ?iZ{\u0007kuh7%\u0019htu\u000b+R\"u\u0018\f<\n#zuZ%\u000e7\u0005";
      e[51] = "\u001c\u000b W\u000b/\u001cA!Oy-\u000f\u00166Y\u0005+\t{ @\u001e=\u001aC&JD#s";
      e[52] = " e\u000bB}#u$\u001a|.^)p\u0014\u001c5ewa\tFG>#f\b\u000e|`2{R|";
      e[53] = "P\rs+M@O\u001dsptN^\u0018D'\u0011L3_y/\u0005^^\t`+\u0011!";
      e[54] = "jvx~'\u0018)b{p@\u00148zB\u007f1{lwpo8J/yzx@";
      e[55] = "JOPJg\u000f\nIV\u001e\u0001[\u001bWqJdYv\u0010LBpK\u001bFUFd4";
      e[56] = "ew'UA+zg'\u000ex%kb\rM\u0000'|u2Y\u00031\u0006}?A\u001dsgb/AFJ";
      e[57] = "\u0001\r*`<{S^\u007fcBğcWzf.;\bXh,#";
      e[58] = "[\u0019\u001e9\no\u0005Q@=qƳ?\u001d\u000fn\u0016'FY\u000f5OW[E\u0010:\u00125AZO\u007fq";
      e[59] = "eA;6R\u0015cKa(;M`J\u001a*KQ\t\u000f#-\\]pK#v\u0005-";
      e[60] = "\u001aY0`NtMK/:rx\r^71\u000e~\u000b3!(\u0015h\u0018\u000b'\"Ovq";
      e[61] = "OV]&\u001dz@D\u0017+&~HA`0j|KTZ.Z\u0011\u001cLV7^ _B\\ &(TLZ2\u0017kZFMJ\u001f`T@_{\\n^W'";
      e[62] = "A!.,\u000eF\u000b2-2gF\u00176/$\u000btCp\u007fx]#A1.2\u0018N\u0017(*&g";
      e[63] = "/\u0011v&W%y\u001cco5&s\rz8Y\u0014$@#`\nC%\u001a{0\\&o\tx.5";
      e[64] = "c\rQq=}5\u0014UeBk%\u001cK|8q>\u00190=+(%L@z8m=v\u000b{#a'\u001b]b'uX";
      e[65] = "_:\u0016\u0003\u0002!\u0001rH\u0007yԘ;>\u0007T\u001eiBz\u0007\u000fG\u0019";
      e[66] = "\u000f\u001cfMC+Z]wsՃVYYy\u0003\u001dj\r\tnMyh\u0019\tb\u0003\u0000,\u0019R;sB-\u0007\u0012z\u001e\u00144\u0003\u0006\u0005";
      e[67] = "c0#|\u0013\u0015cz\"da\fa%(e\f7b@*\u007fZ\u0007}/t}\b\r\f~0q\u0006\u0006u:0*_v";
      e[68] = ")g~A\u0010\u0019x.g\u0012*\u000e$\u0005xTK\u0014,^?UK\u0003<3iLO\u0017C";
      e[69] = "w\u0011J;C57\u0017Lo%u&\td9Nc0\u000eL8AcKKR8B~2\u000fRc\u001b\u000e/\u0013MlFl5\f\u0012)%";
      e[70] = "}\u0013/NrbwP`\u0011\u0002|{\u00170NnN/To\u0019:\u0019z\u00123\u0012zpm\nnK\u0002";
      e[71] = "rhg(1@$qc<NW$kk02-tz>$t]3i{<N\u00162rw&#@+vcY";
      e[72] = "gM[\u0016q\u001fx][MH\u0011iXf\u001e#\u001am^G\u001f\u0006\u001fi@F\bH\u0018e@@\r*O:\u001b\u0015s";
      e[73] = "?gU\u0018`_ub\u0012\u0006\rNb=Q(7\u001f>a)DfDj1L\u000euGtX";
      e[74] = "\u0014O^B\u007f/E\u0006G\u0011E-\u0006\u000eIK)DE\rE\\:)\u0013\u0014AHE.G\fK\u0017.\u007f\u000e\u0015\u0018-";
      e[75] = "(A^@}JxJB\u0001\u0005ӌFNO\u001b{B;^[\u00179#";
      e[76] = "\f>[`CzY\u007fJ^˞\u0007\\0I#\u00016\u001f>C4y:\fyEd\t}\u001f<]^B|\u00040G3\u0014e\u0000$8";
      e[77] = "fT%8UDjPw,ePlA\u00022\u00019gTr7\u0001E1G92eA8\u0017{j\f\\=P.V[FjJ;/\u001fF1\u0013K";
      e[78] = ":]#H;\u0018k\u0014:\u001b\u0001\u001a(\u001c4Amsi\u0015(ZyB*\u001b\"M\u0001\u0019i\u001e6\u001djH \u0007e'";
      e[79] = "-`{B]T'#4\u001d-J+ddBAx\u007f';\u001a\u0012/'vb\u0019L\u0012#{d\u0015-";
      e[80] = "(i\u0011j`\u0002ho\u0017>\u0006Vyqv:wHiuGyyB~\rOrwDl<\f|}S\u0014";
      e[81] = "\t\u001e-8\u007f\u0015P\u001bct\u0003\\M]S}rUMYb>|_Z!j5rYH\u0010);xN0\u0018\"5~\\\u0001[,?i$";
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
               var12 = b(200208906644411L, 0L);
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
               var23 = b(200208906644411L, 0L);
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
               var23 = b(200208906644411L, 0L);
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
         if (var8 != 'S' && var8 != 194 && var8 != 'Z' && var8 != 'd') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'h') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'X') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'S') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 194) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'Z') {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_21404A" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
