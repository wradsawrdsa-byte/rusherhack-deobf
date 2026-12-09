package org.rusherhack.client.impl;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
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
import net.minecraft.class_151;
import org.rusherhack.core.bind.IBindable;
import org.rusherhack.local.LocalAccess;

public final class C_473D90 extends C_06A278 {
   private static final String ϴ;
   private static final long b = C_D10D50.a(7532788808400719126L, -2411170104952530573L, MethodHandles.lookup().lookupClass()).a(16933842658785L);
   private static final String[] f;
   private static final String[] g;
   private static final Map h = new HashMap(13);
   private static final Object[] k = new Object[43];
   private static final String[] l = new String[43];

   @Override
   public boolean ǖ(String var1) {
      long var2 = b ^ 129668683871966L;
      long var10001 = 6405510257282742937L;
      String var10000 = var1.toLowerCase();
      short var4 = 1279;
      long var10002 = 8787697963214132954L ^ var2;
      var10002 = 6407185800498455085L;
      return var10000.startsWith("macro_");
   }

   public C_473D90(C_2EDE41 var1) {
      super(var1);
      this.ĭ = var1;
   }

   @Override
   public boolean ը(JsonElement param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_473D90.b J
      // 003: ldc2_w 73911851606763
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -8299762728646610273
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_2EDE41.і ()[Lorg/rusherhack/core/setting/Setting;
      // 011: astore 4
      // 013: aload 0
      // 014: astore 6
      // 016: aload 1
      // 017: ldc2_w -8295892373342664417
      // 01a: lload 2
      // 01b: pop2
      // 01c: pop2
      // 01d: invokevirtual com/google/gson/JsonElement.getAsJsonArray ()Lcom/google/gson/JsonArray;
      // 020: ldc2_w -8299791713795799215
      // 023: lload 2
      // 024: pop2
      // 025: pop2
      // 026: invokevirtual com/google/gson/JsonArray.iterator ()Ljava/util/Iterator;
      // 029: dup
      // 02a: astore 1
      // 02b: ldc2_w -8296747996898437242
      // 02e: lload 2
      // 02f: pop2
      // 030: pop2
      // 031: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 036: ifeq 1a4
      // 039: aload 1
      // 03a: ldc2_w -8299857437228989128
      // 03d: lload 2
      // 03e: pop2
      // 03f: pop2
      // 040: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 045: checkcast com/google/gson/JsonElement
      // 048: ldc2_w -8296028642828607058
      // 04b: lload 2
      // 04c: pop2
      // 04d: pop2
      // 04e: invokevirtual com/google/gson/JsonElement.getAsJsonObject ()Lcom/google/gson/JsonObject;
      // 051: dup
      // 052: astore 8
      // 054: dup
      // 055: sipush 16642
      // 058: ldc2_w 5867293145661851412
      // 05b: lload 2
      // 05c: lxor
      // 05d: pop2
      // 05e: pop
      // 05f: ldc "<enc:60155d7f>"
      // 061: ldc2_w -8299179542694237409
      // 064: lload 2
      // 065: pop2
      // 066: pop2
      // 067: checkcast java/lang/String
      // 06a: invokestatic org/rusherhack/client/impl/render/C_1F2043.ӭ (Ljava/lang/String;)Ljava/lang/String;
      // 06d: ldc2_w -8296118131133557298
      // 070: lload 2
      // 071: pop2
      // 072: pop2
      // 073: checkcast java/lang/String
      // 076: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 079: ldc2_w -8299235592667139916
      // 07c: lload 2
      // 07d: pop2
      // 07e: pop2
      // 07f: invokevirtual com/google/gson/JsonElement.getAsString ()Ljava/lang/String;
      // 082: astore 0
      // 083: sipush 12110
      // 086: ldc2_w 7638623733881317721
      // 089: lload 2
      // 08a: lxor
      // 08b: pop2
      // 08c: pop
      // 08d: ldc "^=L"
      // 08f: ldc2_w -8299998649698199187
      // 092: lload 2
      // 093: pop2
      // 094: pop2
      // 095: checkcast java/lang/String
      // 098: invokestatic org/rusherhack/client/impl/render/C_1DE792.Ǥ (Ljava/lang/String;)Ljava/lang/String;
      // 09b: ldc2_w -8296118131133557298
      // 09e: lload 2
      // 09f: pop2
      // 0a0: pop2
      // 0a1: checkcast java/lang/String
      // 0a4: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 0a7: ldc2_w -8299235592667139916
      // 0aa: lload 2
      // 0ab: pop2
      // 0ac: pop2
      // 0ad: invokevirtual com/google/gson/JsonElement.getAsString ()Ljava/lang/String;
      // 0b0: ldc2_w -8299091406291689694
      // 0b3: lload 2
      // 0b4: pop2
      // 0b5: pop2
      // 0b6: checkcast java/lang/String
      // 0b9: invokestatic org/rusherhack/client/api/bind/key/GLFWConstants.fromLabel (Ljava/lang/String;)Lorg/rusherhack/core/bind/key/IKey;
      // 0bc: astore 7
      // 0be: aload 0
      // 0bf: sipush 28265
      // 0c2: ldc2_w 3388665738315884666
      // 0c5: lload 2
      // 0c6: lxor
      // 0c7: pop2
      // 0c8: pop
      // 0c9: ldc "macro_"
      // 0cb: aload 4
      // 0cd: ifnull 122
      // 0d0: ldc2_w -8295679580013005288
      // 0d3: lload 2
      // 0d4: pop2
      // 0d5: pop2
      // 0d6: checkcast java/lang/String
      // 0d9: invokevirtual java/lang/String.startsWith (Ljava/lang/String;)Z
      // 0dc: aload 4
      // 0de: ifnull 1a8
      // 0e1: goto 0f1
      // 0e4: ldc2_w -8296565269427858120
      // 0e7: lload 2
      // 0e8: pop2
      // 0e9: pop2
      // 0ea: checkcast net/minecraft/class_151
      // 0ed: invokestatic org/rusherhack/client/impl/C_473D90.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0f0: athrow
      // 0f1: ifne 115
      // 0f4: goto 104
      // 0f7: ldc2_w -8296565269427858120
      // 0fa: lload 2
      // 0fb: pop2
      // 0fc: pop2
      // 0fd: checkcast net/minecraft/class_151
      // 100: invokestatic org/rusherhack/client/impl/C_473D90.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 103: athrow
      // 104: aload 1
      // 105: goto 02b
      // 108: ldc2_w -8296565269427858120
      // 10b: lload 2
      // 10c: pop2
      // 10d: pop2
      // 10e: checkcast net/minecraft/class_151
      // 111: invokestatic org/rusherhack/client/impl/C_473D90.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 114: athrow
      // 115: aload 0
      // 116: sipush 1279
      // 119: ldc2_w 8787677820386181871
      // 11c: lload 2
      // 11d: lxor
      // 11e: pop2
      // 11f: pop
      // 120: ldc "macro_"
      // 122: ldc2_w -8295746168744896314
      // 125: lload 2
      // 126: pop2
      // 127: pop2
      // 128: invokevirtual java/lang/String.length ()I
      // 12b: ldc2_w -8296627068402384551
      // 12e: lload 2
      // 12f: pop2
      // 130: pop2
      // 131: invokevirtual java/lang/String.substring (I)Ljava/lang/String;
      // 134: astore 0
      // 135: new org/rusherhack/client/impl/C_17A0D4
      // 138: dup
      // 139: invokespecial org/rusherhack/client/impl/C_17A0D4.<init> ()V
      // 13c: astore 5
      // 13e: aload 1
      // 13f: aload 5
      // 141: aload 8
      // 143: sipush 12260
      // 146: ldc2_w 8835429073725368816
      // 149: lload 2
      // 14a: lxor
      // 14b: pop2
      // 14c: pop
      // 14d: ldc "aroac"
      // 14f: aload 6
      // 151: aload 5
      // 153: aload 0
      // 154: ldc2_w -8295967366433962804
      // 157: lload 2
      // 158: pop2
      // 159: pop2
      // 15a: checkcast java/lang/String
      // 15d: invokevirtual org/rusherhack/client/impl/C_17A0D4.б (Ljava/lang/String;)V
      // 160: ldc2_w -8299923180045231310
      // 163: lload 2
      // 164: pop2
      // 165: pop2
      // 166: getfield org/rusherhack/client/impl/C_473D90.ĭ Lorg/rusherhack/client/impl/C_2EDE41;
      // 169: aload 5
      // 16b: aload 7
      // 16d: ldc2_w -8299056025903948813
      // 170: lload 2
      // 171: pop2
      // 172: pop2
      // 173: checkcast org/rusherhack/core/bind/key/IKey
      // 176: checkcast org/rusherhack/core/bind/IBindable
      // 179: invokevirtual org/rusherhack/core/bind/BindManagerBase.register (Lorg/rusherhack/core/bind/IBindable;Lorg/rusherhack/core/bind/key/IKey;)V
      // 17c: ldc2_w -8299179542694237409
      // 17f: lload 2
      // 180: pop2
      // 181: pop2
      // 182: checkcast java/lang/String
      // 185: invokestatic org/rusherhack/client/impl/render/C_1F2043.ӭ (Ljava/lang/String;)Ljava/lang/String;
      // 188: ldc2_w -8296118131133557298
      // 18b: lload 2
      // 18c: pop2
      // 18d: pop2
      // 18e: checkcast java/lang/String
      // 191: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 194: ldc2_w -8299680579609744069
      // 197: lload 2
      // 198: pop2
      // 199: pop2
      // 19a: checkcast com/google/gson/JsonElement
      // 19d: invokevirtual org/rusherhack/client/impl/C_17A0D4.ĺ (Lcom/google/gson/JsonElement;)Z
      // 1a0: pop
      // 1a1: goto 02b
      // 1a4: bipush 1
      // 1a5: dup
      // 1a6: dup
      // 1a7: pop2
      // 1a8: ireturn
   }

   @Override
   public void ͼ(IBindable param1, JsonObject param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_473D90.b J
      // 03: ldc2_w 75961752963410
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w 2839616234001553702
      // 0b: lload 3
      // 0c: invokedynamic D (JJ)[Lorg/rusherhack/core/setting/Setting; bsm=org/rusherhack/client/impl/C_473D90.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 5
      // 13: aload 0
      // 14: astore 6
      // 16: aload 1
      // 17: aload 5
      // 19: ifnull 3d
      // 1c: instanceof org/rusherhack/client/impl/C_17A0D4
      // 1f: ifeq 45
      // 22: goto 2f
      // 25: ldc2_w 2838864217389235841
      // 28: lload 3
      // 29: invokedynamic D (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_473D90.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e: athrow
      // 2f: aload 1
      // 30: goto 3d
      // 33: ldc2_w 2838864217389235841
      // 36: lload 3
      // 37: invokedynamic D (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_473D90.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: athrow
      // 3d: checkcast org/rusherhack/client/impl/C_17A0D4
      // 40: astore 0
      // 41: aload 2
      // 42: goto 46
      // 45: return
      // 46: sipush 14466
      // 49: ldc2_w 2794888120188835113
      // 4c: lload 3
      // 4d: lxor
      // 4e: pop2
      // 4f: pop
      // 50: ldc "X9V*Z"
      // 52: ldc2_w 2839938594286727892
      // 55: lload 3
      // 56: invokedynamic D (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_473D90.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: aload 0
      // 5c: ldc2_w 2839301564877052423
      // 5f: lload 3
      // 60: invokedynamic ÿ (Ljava/lang/Object;JJ)Lcom/google/gson/JsonElement; bsm=org/rusherhack/client/impl/C_473D90.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65: ldc2_w 2839049884856314309
      // 68: lload 3
      // 69: invokedynamic ÿ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_473D90.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e: return
   }

   static {
      b();
      long var0 = b ^ 87854127616135L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[7];
      int var7 = 0;
      String var6 = "1&ÒF×Ç\u008cHvíhñ½¬Kj\u0010Hþ\u0012:çu4J\r\u008f\u0010 \u0097\u009eÒ\u0004\u0010}KòÊ9\u0083´nRGn\u0087uÐ§\u001c\u0010\u0019g¢ý´ÎÞ'ÏWs\u0016CÊô! ÿD²Î[Ý\n_Í(\u0081×\bÃ\u0019çÉp\u0081U`µ\u009c\u0085p©AÍå¦Ç\u001d";
      int var8 = "1&ÒF×Ç\u008cHvíhñ½¬Kj\u0010Hþ\u0012:çu4J\r\u008f\u0010 \u0097\u009eÒ\u0004\u0010}KòÊ9\u0083´nRGn\u0087uÐ§\u001c\u0010\u0019g¢ý´ÎÞ'ÏWs\u0016CÊô! ÿD²Î[Ý\n_Í(\u0081×\bÃ\u0019çÉp\u0081U`µ\u009c\u0085p©AÍå¦Ç\u001d"
         .length();
      char var5 = 16;
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var6.substring(++var12, var12 + var5);
         byte var10001 = -1;

         while (true) {
            byte[] var10 = var2.doFinal(var13.getBytes("ISO-8859-1"));
            String var21 = b(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var21;
                  if ((var12 += var5) >= var8) {
                     f = var9;
                     g = new String[7];
                     short var15 = 10697;
                     long var19 = 6548328591785516468L ^ var0;
                     ϴ = "macro_";
                     return;
                  }

                  var5 = var6.charAt(var12);
                  break;
               default:
                  var9[var7++] = var21;
                  if ((var12 += var5) < var8) {
                     var5 = var6.charAt(var12);
                     continue label27;
                  }

                  var6 = "\u0098á\u00167\u00adµBéhF&\u0096LÎ¬ì\u0010Ë#H» >Ï\u009a\u001bíÔöé%ÚÜ";
                  var8 = "\u0098á\u00167\u00adµBéhF&\u0096LÎ¬ì\u0010Ë#H» >Ï\u009a\u001bíÔöé%ÚÜ".length();
                  var5 = 16;
                  var12 = -1;
            }

            var13 = var6.substring(++var12, var12 + var5);
            var10001 = 0;
         }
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

   private static String b(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 2756;
      if (g[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])h.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               h.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/C_473D90", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = f[var5].getBytes("ISO-8859-1");
         g[var5] = b(((Cipher)var4[0]).doFinal(var9));
      }

      return g[var5];
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = b(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_473D90" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (l[var4] != null) {
         return var4;
      } else {
         Object var5 = k[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 20;
               case 1 -> 35;
               case 2 -> 16;
               case 3 -> 36;
               case 4 -> 17;
               case 5 -> 27;
               case 6 -> 40;
               case 7 -> 26;
               case 8 -> 23;
               case 9 -> 3;
               case 10 -> 52;
               case 11 -> 62;
               case 12 -> 9;
               case 13 -> 56;
               case 14 -> 10;
               case 15 -> 60;
               case 16 -> 18;
               case 17 -> 58;
               case 18 -> 11;
               case 19 -> 41;
               case 20 -> 31;
               case 21 -> 4;
               case 22 -> 48;
               case 23 -> 50;
               case 24 -> 15;
               case 25 -> 5;
               case 26 -> 47;
               case 27 -> 25;
               case 28 -> 14;
               case 29 -> 55;
               case 30 -> 33;
               case 31 -> 43;
               case 32 -> 29;
               case 33 -> 30;
               case 34 -> 32;
               case 35 -> 46;
               case 36 -> 2;
               case 37 -> 63;
               case 38 -> 34;
               case 39 -> 49;
               case 40 -> 24;
               case 41 -> 1;
               case 42 -> 22;
               case 43 -> 51;
               case 44 -> 13;
               case 45 -> 19;
               case 46 -> 59;
               case 47 -> 7;
               case 48 -> 21;
               case 49 -> 45;
               case 50 -> 6;
               case 51 -> 0;
               case 52 -> 53;
               case 53 -> 37;
               case 54 -> 38;
               case 55 -> 61;
               case 56 -> 54;
               case 57 -> 44;
               case 58 -> 12;
               case 59 -> 39;
               case 60 -> 42;
               case 61 -> 8;
               case 62 -> 28;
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

            l[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      k[0] = "'J.9iC+B/r K7J-9D_+K\u0006{kA!K7";
      k[1] = "py^\u0010\u0011P{vO_lHhqF\u0016";
      k[2] = "\u0003?ME\u000f\u0011\u001f%O\u0019\u0015\u0005\u000f&\u0004\b\u0011\r\t#^E\u0014\t\u001c!\u0004\u0019\u0018\n\b(XEŤ";
      k[3] = "G^9E(x[D;\u00192lKGp\b6dMB*E;}A\u0002<\u00024i\u0006G;\u0012tJdj\t(5c[X?\u0005.~";
      k[4] = "iKQm5;uQS1//eR\u0018 (<c\u0017T*)*(RS:i\u0007M\\O";
      k[5] = "D<F\u001aV1X&DFL%H%\u000fWK6N`C]J \u0005\fHZ@\tJ @SA6i/RQ";
      k[6] = ">\u001a\u001e6&\u0013\"\u0000\u001cj<\u00072\u0003W{;\u00144F\u001bq:\u0002\u007f!;q:\u00020\n\u0015}";
      k[7] = void.class;
      l[7] = "java/lang/Void";
      k[8] = "O(b*\u0018\u0019S2`v\u0002\rC1+g\u0006\u0005E4q*\u0003\u0001P6+v\u000f\u0002D?w*Ջ";
      k[9] = "rNh%$wnTjy>c~W!h:kxR{%?omP!շ";
      k[10] = "\u0007(.6\u001b.\u001b2,j\u0001:\u000b1g{\u00052\r4=6\u00006\u00186gĘ";
      k[11] = "_\f\u00015q\u0017A\u0004\u001bz\u0016\u0016P\u001f\u0016 0\u0010";
      k[12] = "\u0001ikC3\b\nfz\fR\u0006\u0001m~V";
      k[13] = "vGu~)PzOt5`XfGv~\u0004LzFY\"<^l";
      k[14] = ":,Np\rZ\u0013\u0015Rj\u000f\u0006\t\u0001BiD\u0017\u000e\u0012D,\u0019\u0011\u0015\u0014Hl\rZ2\u0005Uv\u0003\u001a\u0006[";
      k[15] = "C\u0014{N\u0002X_\u000ey\u0012\u0018LO\r2\u0003\u001cDI\bhN\u0019@\\\n2ƛ";
      k[16] = boolean.class;
      l[16] = "java/lang/Boolean";
      k[17] = "JmB:\u0013\u0001FeCqZ\tZmA:>\u001dFl`v\u001e\u000bJv";
      k[18] = int.class;
      l[18] = "java/lang/Integer";
      k[19] = "ri>=\u0006_ri)a\nPh\")\u007f\nEoS{&Z";
      k[20] = "\rM\u0002\u007f;:\u0011\r\u0003\u001b9-\u0011>D@*:\f\u0011P\u001bo,S\u001eN{68\u0015\u0015?";
      k[21] = "`\b\"\u007fsF;As=LӓY@t:%G9\u0019`|.6`\u0015&m=V9\u0001`fL";
      k[22] = "\u0003Mx(1\"B\u001f0'\r4CGo\u0002d0TD\n\u007fadPQj&u\"[ 09|(\\]6 m'9";
      k[23] = "\u001e\b_}h;\u001f\u0017^.\u001a{H\u001f\u0005mfl_pX\u007f'g\u0014\u000e\u000esyd%J\u001bghdXL\u0002vg\u0001\u0018H\u0002thg\u001f\u000f\u001cs\u001a";
      k[24] = "I\u0005vF&*\u0016WvH\u001aԧwTv\u001e~*\rH6\u001f\u001a-\u001b\t#_|$F\n%#";
      k[25] = "\rTRi\u0010\u000fJPRv/Ǔ3TC9FNS\rW\u007fM?\n\u0001\u0011n^_S\u0015We/";
      k[26] = "\u0017h)\u0017\u0019\u0007H:)\u0019%ŏ)f~\u0011F\fW((BU";
      k[27] = "0?]F\\-re\u001cWf'm%\u001a9V/p*\u001bP\u001b'r2f";
      k[28] = "5p;@]&b&:Bg6xt.Y\u001b0~\u0019dZ\\(>u&\u0000\u001d9\u0004";
      k[29] = "\u0001-\u0006!?hO{U2Yш>)Ts>zY0\n{%\u0016";
      k[30] = "(+~e\u0004S,&e\">ŚA;;$Z\u0005;'{%>\u0002-fneX\u000bpeh\u0019";
      k[31] = "\u001a\u00185}A\u0006C\fsv0\u001aD0lk]\u001ch\u001dpy0_OJbeP\u0006[\fi\u0014";
      k[32] = "{!+[[d\u007f,0\u001caě\u00121n\u001a\u00052h-.\u001ba";
      k[33] = "y]r74\\k\u000ecw\u000b\u000e\u007f\u0010\u0000qg_{\u001d`(s\u0019pl`r6\u0005\u007f\u0016|27a";
      k[34] = "B\u0010R[zO^PS?xX^c\u0014}lRDm\u0005]z^^*\u0004\u000eeJ\u001d\u0017\u0016]t\n\"";
      k[35] = "V/)^hWR\"2\u0019Rѕ?f:\u001c;\u001d_?.Z0l\u0002g0@ \n\u0005 .GR";
      k[36] = "O.\u0006\u0005*\u007fSn\u0007a(hS]@#<bI]A\u001b.t/%R\u000e7?^r\u0004\u000f5\u0005";
      k[37] = "8`\n1EJ*3\u001bqz\u001e?=xw\u0016I: \u0018.\u0002\u000f1Q\u0018tG\u0013>+\u00044Fwni\u001e,\b\u0011i.\u0000+z";
      k[38] = "tx]\u0002\u0014=-l\u001b\te9 r\f\u0017\u0005]&s\u0007\u000b\u0002=wz\u001a\u0002e";
      k[39] = "HxVYE}\u0011l\u0010R4f\r}\u0012LOB\u0010h\b0\rqO}\u0019PTe\tvhZX \u001eh\u000eS\u0005#\u0018\u0014";
      k[40] = "A|\u007f|0x\u0003&>m\nt\u0018m\u0002nzhq|(>eh\u0017uu=c\u0014";
      k[41] = "\f\u0004F\"\u00127U\u0010\u0000)c,H\u0002\u00037\u00196S\u0007x \u00043U\u000f\u0018q\r.\\hA']>D\b\u00183\u001b55";
      k[42] = "s7!i\"4,e!g\u001e0Mj{|za<z|utY!fkh&(1abf\u001e";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = k[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(l[var4]);
            k[var4] = var5;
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
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = l[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               k[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     k[var4] = var13;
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
               var12 = f(857453808621300L, 0L);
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
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = l[var4];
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
               k[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f(857453808621300L, 0L);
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
                     k[var4] = var19;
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
               var23 = f(857453808621300L, 0L);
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
         if (var8 != 253 && var8 != 246 && var8 != 170 && var8 != 'p') {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 255) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'D') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 253) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 246) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 170) {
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

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_473D90" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
