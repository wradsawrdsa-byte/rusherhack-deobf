package org.rusherhack.client.impl;

import com.google.gson.JsonElement;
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
import org.rusherhack.client.api.utils.objects.PlayerInput;
import org.rusherhack.client.api.utils.objects.PlayerRelation;
import org.rusherhack.local.LocalAccess;

public final class C_14A130 extends ʀ<PlayerRelation> {
   private static final long c = C_D10D50.a(2352028216699456648L, 676506015162341693L, MethodHandles.lookup().lookupClass()).a(179230682964090L);
   private static final String[] n;
   private static final String[] o;
   private static final Map p = new HashMap(13);
   private static final Object[] q = new Object[25];
   private static final String[] r = new String[25];

   public C_14A130() {
      long var1 = c ^ 51314596763030L;
      super(PlayerInput.$(d<"e">(15896, 8403842074537062886L ^ var1)));
   }

   public PlayerRelation ę(JsonElement param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_14A130.c J
      // 03: ldc2_w 42417480690442
      // 06: lxor
      // 07: lstore 2
      // 08: aload 0
      // 09: aload 1
      // 0a: astore 0
      // 0b: astore 1
      // 0c: ldc2_w 3200184487425362549
      // 0f: lload 2
      // 10: invokedynamic Ì (JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_14A130.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15: aload 0
      // 16: ldc2_w 3200339458135718266
      // 19: lload 2
      // 1a: invokedynamic ã (Ljava/lang/Object;JJ)Lcom/google/gson/JsonObject; bsm=org/rusherhack/client/impl/C_14A130.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f: dup
      // 20: dup_x1
      // 21: sipush 24120
      // 24: ldc2_w 4058261922628906843
      // 27: lload 2
      // 28: lxor
      // 29: invokedynamic e (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_14A130.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e: ldc2_w 3200402609336230739
      // 31: lload 2
      // 32: invokedynamic Ì (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_14A130.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: ldc2_w 3200247381432934080
      // 3a: lload 2
      // 3b: invokedynamic ã (Ljava/lang/Object;Ljava/lang/Object;JJ)Lcom/google/gson/JsonElement; bsm=org/rusherhack/client/impl/C_14A130.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40: ldc2_w 3202054460982993062
      // 43: lload 2
      // 44: invokedynamic ã (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_14A130.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: astore 0
      // 4a: sipush 9251
      // 4d: ldc2_w 8661542318294619459
      // 50: lload 2
      // 51: lxor
      // 52: invokedynamic e (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_14A130.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: ldc2_w 3200047085358099039
      // 5a: lload 2
      // 5b: invokedynamic Ì (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_14A130.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60: ldc2_w 3200247381432934080
      // 63: lload 2
      // 64: invokedynamic ã (Ljava/lang/Object;Ljava/lang/Object;JJ)Lcom/google/gson/JsonElement; bsm=org/rusherhack/client/impl/C_14A130.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69: ldc2_w 3202054460982993062
      // 6c: lload 2
      // 6d: invokedynamic ã (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_14A130.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72: astore 5
      // 74: sipush 3183
      // 77: ldc2_w 8528127846870088974
      // 7a: lload 2
      // 7b: lxor
      // 7c: invokedynamic e (IJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_14A130.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 81: ldc2_w 3200402609336230739
      // 84: lload 2
      // 85: invokedynamic Ì (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_14A130.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8a: ldc2_w 3200247381432934080
      // 8d: lload 2
      // 8e: invokedynamic ã (Ljava/lang/Object;Ljava/lang/Object;JJ)Lcom/google/gson/JsonElement; bsm=org/rusherhack/client/impl/C_14A130.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 93: ldc2_w 3202054460982993062
      // 96: lload 2
      // 97: invokedynamic ã (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_14A130.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9c: ldc2_w 3199880269587934174
      // 9f: lload 2
      // a0: invokedynamic Ì (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/utils/objects/PlayerRelation$State; bsm=org/rusherhack/client/impl/C_14A130.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a5: astore 6
      // a7: astore 4
      // a9: new org/rusherhack/client/api/utils/objects/PlayerRelation
      // ac: dup
      // ad: aload 0
      // ae: aload 5
      // b0: aload 6
      // b2: invokespecial org/rusherhack/client/api/utils/objects/PlayerRelation.<init> (Ljava/lang/String;Ljava/lang/String;Lorg/rusherhack/client/api/utils/objects/PlayerRelation$State;)V
      // b5: aload 4
      // b7: ifnull eb
      // ba: ldc2_w 3200135764319750812
      // bd: lload 2
      // be: invokedynamic Ì (JJ)Z bsm=org/rusherhack/client/impl/C_14A130.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c3: ifeq e1
      // c6: goto d3
      // c9: ldc2_w 3201945448737632684
      // cc: lload 2
      // cd: invokedynamic Ì (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_14A130.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d2: athrow
      // d3: bipush 0
      // d4: goto e2
      // d7: ldc2_w 3201945448737632684
      // da: lload 2
      // db: invokedynamic Ì (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_14A130.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e0: athrow
      // e1: bipush 1
      // e2: ldc2_w 3200014996832494336
      // e5: lload 2
      // e6: invokedynamic Ì (ZJJ)V bsm=org/rusherhack/client/impl/C_14A130.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // eb: areturn
   }

   static {
      d();
      long var0 = c ^ 95433941746815L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[4];
      int var7 = 0;
      String var6 = "\u0088;Ñü¿î\u009ca9tÅ\u009bÞèK;\nýâ ±,±@ X\u001d\u001e\u0089IGí¦woUæ\r\u0094\u008b\u008e\u0003\u0000\u0080Ôÿ¤\u0082\u0019:\u0089\u0019é\u0010°¹|";
      int var8 = "\u0088;Ñü¿î\u009ca9tÅ\u009bÞèK;\nýâ ±,±@ X\u001d\u001e\u0089IGí¦woUæ\r\u0094\u008b\u008e\u0003\u0000\u0080Ôÿ¤\u0082\u0019:\u0089\u0019é\u0010°¹|"
         .length();
      char var5 = 24;
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var6.substring(++var12, var12 + var5);
         byte var10001 = -1;

         while (true) {
            byte[] var10 = var2.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = d(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var19;
                  if ((var12 += var5) >= var8) {
                     n = var9;
                     o = new String[4];
                     return;
                  }

                  var5 = var6.charAt(var12);
                  break;
               default:
                  var9[var7++] = var19;
                  if ((var12 += var5) < var8) {
                     var5 = var6.charAt(var12);
                     continue label27;
                  }

                  var6 = "]6\u0010'ßÞ¨îoD=2w\u0098¦K\u0010ZrÖx\u0098ÿýå\u008d¨1\u0090Ng\u001cQ";
                  var8 = "]6\u0010'ßÞ¨îoD=2w\u0098¦K\u0010ZrÖx\u0098ÿýå\u008d¨1\u0090Ng\u001cQ".length();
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

   private static String d(byte[] var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 23822;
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
            throw new RuntimeException("org/rusherhack/client/impl/C_14A130", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = n[var5].getBytes("ISO-8859-1");
         o[var5] = d(((Cipher)var4[0]).doFinal(var9));
      }

      return o[var5];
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
         throw new RuntimeException("org/rusherhack/client/impl/C_14A130" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int m(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (r[var4] != null) {
         return var4;
      } else {
         Object var5 = q[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 61;
               case 1 -> 54;
               case 2 -> 59;
               case 3 -> 35;
               case 4 -> 23;
               case 5 -> 58;
               case 6 -> 41;
               case 7 -> 3;
               case 8 -> 28;
               case 9 -> 57;
               case 10 -> 13;
               case 11 -> 7;
               case 12 -> 1;
               case 13 -> 40;
               case 14 -> 17;
               case 15 -> 9;
               case 16 -> 38;
               case 17 -> 21;
               case 18 -> 22;
               case 19 -> 24;
               case 20 -> 53;
               case 21 -> 46;
               case 22 -> 56;
               case 23 -> 52;
               case 24 -> 60;
               case 25 -> 5;
               case 26 -> 34;
               case 27 -> 20;
               case 28 -> 16;
               case 29 -> 0;
               case 30 -> 25;
               case 31 -> 6;
               case 32 -> 29;
               case 33 -> 30;
               case 34 -> 51;
               case 35 -> 62;
               case 36 -> 36;
               case 37 -> 26;
               case 38 -> 14;
               case 39 -> 44;
               case 40 -> 18;
               case 41 -> 42;
               case 42 -> 11;
               case 43 -> 8;
               case 44 -> 32;
               case 45 -> 48;
               case 46 -> 33;
               case 47 -> 27;
               case 48 -> 4;
               case 49 -> 55;
               case 50 -> 43;
               case 51 -> 39;
               case 52 -> 63;
               case 53 -> 45;
               case 54 -> 19;
               case 55 -> 50;
               case 56 -> 47;
               case 57 -> 12;
               case 58 -> 15;
               case 59 -> 49;
               case 60 -> 2;
               case 61 -> 37;
               case 62 -> 31;
               default -> 10;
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

            r[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void d() {
      q[0] = "\u0012\u000eS{n\u0004\u001e\u0006R0'\f\u0002\u000eP{C\u0018\u001e\u000f{9l\u0006\u0014\u000fJ";
      q[1] = "zM/j$hqB>%YpbE7l";
      q[2] = "8xjb\u000f\u0018$bh>\u0015\f4a#/\u0011\u00042dyb\u001c\u001d>$x8\u0014\u0001$$b.\u0017\b4~~b-\u00016sh>/\b;ky%\u0012\u0003sYy-\t\b";
      q[3] = "3v\u0011\u0010yE/l\u0013LcQ?oX]gY9j\u0002\u0010j@5*\u0003Jb\\/*\u0019\\aU?p\u0005\u0010[\\=}\u0013LB^,q\u0002";
      q[4] = "~NB{D[bT@'^OrW\u000b6Y\\t\u0012V0BZxRB{eKeHL;Q";
      q[5] = boolean.class;
      r[5] = "java/lang/Boolean";
      q[6] = "2\u0003=xwM>\u000b<3>E\"\u0003>xZQ>\u0002\u001f4zG2\u0018";
      q[7] = "\u0007\u0006x=fj\u001b\u001cza|~\u000b\u001f1pxv\r\u001ak=}r\u0018\u00181ά";
      q[8] = "!zq\u0015\u0017H!zfI\u001bG;1fW\u001bR<@4\u000eK";
      q[9] = void.class;
      r[9] = "java/lang/Void";
      q[10] = "\u000ejc\u001ds\u0001\u0012paAi\u0015\u0002s*Pm\u001d\u0004vp\u001dh\u0019\u0011t*Ə";
      q[11] = "Gh\u0016C6\u0012[r\u0014\u001f,\u0006Kq_\u000e(\u000eMt\u0005C%\u0017A4\u0017\b%\u0013]h\u0014C'\bEw\u0010\u0003 IIh\u0016C\u0001\tKr\u0010\u000305M|\u0014\u001f!\tK\u007f";
      q[12] = "\u0004eh_`;\u0018\u007fj\u0003z/\b|!\u0012~'\u000ey{_s>\u00029z\u0005{\"\u00189`\u0013x+\bc|_B\"\nnj\u0003@+\u0007v{\u0018} ";
      q[13] = "d..u\u0019\u001do!?:x\u0013d*;`";
      q[14] = "H\u001d>\u007fmS\u001fN#z\u0015Cu\u001ej/{I\t[>#t*K\u001baqvV\u000eOm~\u0015";
      q[15] = "a3>=oV)moVj[,\u001d{\ryL12oV<]41r*?M!n\u0000";
      q[16] = "\u0015D0y/4B\u0017-|WŜ(H8'<'H\u0000fvW}N\u001a\" > D\u001e/\u0019";
      q[17] = ",P l3\u001ci\fz#S\b\u007f\u000e;~\u0014\u0018\u0016S-w6\u0004jP=biv,P l3\u001ci\fz#S";
      q[18] = "BLt\u0011n;\u0002\u001d`\u000e\u0004ƶyIu\u0000?0\u0003\u001cf\u00115RG\u0012<\u0003~2GBo\u0005\u0004";
      q[19] = "D6\u0014Y<\u0010\u001bk\u000b\u0007]X~m\u0006\u00018\u0006\u0002n\u0016\u0014gtG?\t\u0000/\bD/\u001c_]";
      q[20] = "-H\u0014`G)m\u0019\u0000\u007f-Λ\u0016M\u0015q\u0016\"l\u0018\u0006`\u001c@";
      q[21] = "\u0001b;tYaW<!{>Α>5./[yB6>:\u0004\u000b";
      q[22] = "mO9\u0002\u0017\u0016/Ni\u0012/\t<VUGD\u00024X)DT\u0017k*d\u0019\u0011\r;J,G@f";
      q[23] = "]\u0014p<Bd\u0015J!WGi\u0010:5\u0015Sc\n4$5Eo\u0010sr2DxT\u000303\u0014hl";
      q[24] = "KaoZQw\u0005%k]i&{a=G\fx\u0007b-RS\nB32F\u001bvA#'\u0019i";
   }

   private static Class n(long var0, long var2) {
      Class var5 = null;
      int var4 = m(var0, var2);
      Object var6 = q[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(r[var4]);
            q[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field g(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field h(Class var0, String var1, Class var2) {
      Field var3 = g(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = h(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field o(long var0, long var2) {
      int var4 = m(var0, var2);
      Object var5 = q[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = r[var4];
         int var7 = var6.indexOf(8);
         Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = n(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = g(var12, var10, var11);
            if (var13 != null) {
               q[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = h(var14[var15], var10, var11);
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
               var12 = n(920421384480262L, 0L);
            }
         }
      }
   }

   private static Method g(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method h(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = g(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = h(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method p(long var0, long var2) {
      int var4 = m(var0, var2);
      Object var5 = q[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = r[var4];
         int var7 = var6.indexOf(8);
         Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = n(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = g(var23, var10, var15, var13, var14);
            if (var26 != null) {
               q[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = n(920421384480262L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = h(var27[var18], var10, var15, var13, var14);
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
               var23 = n(920421384480262L, 0L);
            }
         }
      }
   }

   private static MethodHandle d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 228 && var8 != 'V' && var8 != 192 && var8 != 181) {
            var11 = p(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 227) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 204) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 228) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'V') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 192) {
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

   private static Object d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = d(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_14A130" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
