package org.rusherhack.client.api.utils;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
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
import java.util.UUID;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public final class WebUtils$UUIDSerializer extends TypeAdapter<UUID> {
   private static final long a = C_D10D50.a(4017218085377717226L, 5918882045532470117L, MethodHandles.lookup().lookupClass()).a(183121802902830L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[28];
   private static final String[] f = new String[28];

   public void write(JsonWriter var1, UUID var2) {
      long var3 = a ^ 115717758272782L;
      long var10002 = 6874280493055989517L;
      String var10001 = fromUUID(var2);
      var10002 = 6874505563582904617L;
      var1.value(var10001);
   }

   public UUID read(JsonReader var1) {
      long var2 = a ^ 135823813338640L;
      long var10001 = 8970765533366701930L;
      String var10000 = var1.nextString();
      var10001 = 8970853004887789919L;
      return fromString(var10000);
   }

   public static UUID fromString(String param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/utils/WebUtils$UUIDSerializer.a J
      // 03: ldc2_w 73728541301510
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -9119934099258674707
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/api/utils/ItemUtils.ү ()Ljava/lang/String;
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnonnull 2b
      // 17: ifnull 4d
      // 1a: goto 2a
      // 1d: ldc2_w -9120209693020533758
      // 20: lload 1
      // 21: pop2
      // 22: pop2
      // 23: checkcast net/minecraft/class_151
      // 26: invokestatic org/rusherhack/client/api/utils/WebUtils$UUIDSerializer.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 29: athrow
      // 2a: aload 0
      // 2b: ldc ""
      // 2d: aload 3
      // 2e: ifnonnull 72
      // 31: ldc2_w -9120295189652084783
      // 34: lload 1
      // 35: pop2
      // 36: pop2
      // 37: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 3a: ifeq 5c
      // 3d: goto 4d
      // 40: ldc2_w -9120209693020533758
      // 43: lload 1
      // 44: pop2
      // 45: pop2
      // 46: checkcast net/minecraft/class_151
      // 49: invokestatic org/rusherhack/client/api/utils/WebUtils$UUIDSerializer.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4c: athrow
      // 4d: aconst_null
      // 4e: areturn
      // 4f: ldc2_w -9120209693020533758
      // 52: lload 1
      // 53: pop2
      // 54: pop2
      // 55: checkcast net/minecraft/class_151
      // 58: invokestatic org/rusherhack/client/api/utils/WebUtils$UUIDSerializer.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5b: athrow
      // 5c: aload 0
      // 5d: sipush 25773
      // 60: ldc2_w 3081734838865688710
      // 63: lload 1
      // 64: lxor
      // 65: pop2
      // 66: pop
      // 67: ldc "(\\\\w{8})(\\\\w{4})(\\\\w{4})(\\\\w{4})(\\\\w{12})"
      // 69: ldc2_w -9120453804546520808
      // 6c: lload 1
      // 6d: pop2
      // 6e: pop2
      // 6f: checkcast java/lang/String
      // 72: sipush 28293
      // 75: ldc2_w 4886648795339649711
      // 78: lload 1
      // 79: lxor
      // 7a: pop2
      // 7b: pop
      // 7c: ldc "=X4M+D=Z4M-D=\\"
      // 7e: ldc2_w -9119927822242518469
      // 81: lload 1
      // 82: pop2
      // 83: pop2
      // 84: checkcast java/lang/String
      // 87: pop
      // 88: ldc "$1-$2-$3-$4-$5"
      // 8a: ldc2_w -9120362219448814496
      // 8d: lload 1
      // 8e: pop2
      // 8f: pop2
      // 90: checkcast java/lang/String
      // 93: checkcast java/lang/String
      // 96: invokevirtual java/lang/String.replaceFirst (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
      // 99: ldc2_w -9119853879275598619
      // 9c: lload 1
      // 9d: pop2
      // 9e: pop2
      // 9f: checkcast java/lang/String
      // a2: invokestatic java/util/UUID.fromString (Ljava/lang/String;)Ljava/util/UUID;
      // a5: areturn
   }

   public static String fromUUID(UUID param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/utils/WebUtils$UUIDSerializer.a J
      // 03: ldc2_w 95684989544878
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -880620536416533691
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/api/utils/ItemUtils.ү ()Ljava/lang/String;
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnonnull 3b
      // 17: ifnonnull 3a
      // 1a: goto 2a
      // 1d: ldc2_w -880852219381694806
      // 20: lload 1
      // 21: pop2
      // 22: pop2
      // 23: checkcast net/minecraft/class_151
      // 26: invokestatic org/rusherhack/client/api/utils/WebUtils$UUIDSerializer.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 29: athrow
      // 2a: ldc ""
      // 2c: areturn
      // 2d: ldc2_w -880852219381694806
      // 30: lload 1
      // 31: pop2
      // 32: pop2
      // 33: checkcast net/minecraft/class_151
      // 36: invokestatic org/rusherhack/client/api/utils/WebUtils$UUIDSerializer.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 39: athrow
      // 3a: aload 0
      // 3b: ldc2_w -881216495602506503
      // 3e: lload 1
      // 3f: pop2
      // 40: pop2
      // 41: invokevirtual java/util/UUID.toString ()Ljava/lang/String;
      // 44: ldc "\u0011"
      // 46: ldc2_w -881096261172102224
      // 49: lload 1
      // 4a: pop2
      // 4b: pop2
      // 4c: checkcast java/lang/String
      // 4f: ldc ""
      // 51: ldc2_w -880769795930911414
      // 54: lload 1
      // 55: pop2
      // 56: pop2
      // 57: checkcast java/lang/CharSequence
      // 5a: checkcast java/lang/CharSequence
      // 5d: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 60: areturn
   }

   static {
      a();
      long var0 = a ^ 68157802352571L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[2];
      int var7 = 0;
      String var6 = "¾2\u0089Sq\u000bÛsràJã¯\u0080Ê5\u0003`-¤¡\u0007\"\u0081@/\f\f\u0088\u0096-ÿ\u008e×ØNÁ\u000bi\u0005YL\u0090µ\u0081\u0016:µ\u0014r8¼yf\u009aÿî®lf\u0014÷-È\u000bv\u007f\u008a»¦Nvé\u0010?¤e,Æä\u0017jT4Ä~Ô+ñ";
      int var8 = "¾2\u0089Sq\u000bÛsràJã¯\u0080Ê5\u0003`-¤¡\u0007\"\u0081@/\f\f\u0088\u0096-ÿ\u008e×ØNÁ\u000bi\u0005YL\u0090µ\u0081\u0016:µ\u0014r8¼yf\u009aÿî®lf\u0014÷-È\u000bv\u007f\u008a»¦Nvé\u0010?¤e,Æä\u0017jT4Ä~Ô+ñ"
         .length();
      char var5 = 24;
      int var4 = -1;

      while (true) {
         byte[] var10 = var2.doFinal(var6.substring(++var4, var4 + var5).getBytes("ISO-8859-1"));
         String var13 = a(var10).intern();
         byte var10001 = -1;
         var9[var7++] = var13;
         if ((var4 += var5) >= var8) {
            b = var9;
            c = new String[2];
            return;
         }

         var5 = var6.charAt(var4);
      }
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 7489;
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
            throw new RuntimeException("org/rusherhack/client/api/utils/WebUtils$UUIDSerializer", var10);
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
         throw new RuntimeException("org/rusherhack/client/api/utils/WebUtils$UUIDSerializer" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 15;
               case 1 -> 18;
               case 2 -> 27;
               case 3 -> 22;
               case 4 -> 12;
               case 5 -> 23;
               case 6 -> 32;
               case 7 -> 31;
               case 8 -> 39;
               case 9 -> 48;
               case 10 -> 63;
               case 11 -> 7;
               case 12 -> 41;
               case 13 -> 57;
               case 14 -> 47;
               case 15 -> 54;
               case 16 -> 21;
               case 17 -> 46;
               case 18 -> 43;
               case 19 -> 19;
               case 20 -> 50;
               case 21 -> 25;
               case 22 -> 20;
               case 23 -> 56;
               case 24 -> 62;
               case 25 -> 44;
               case 26 -> 36;
               case 27 -> 59;
               case 28 -> 61;
               case 29 -> 14;
               case 30 -> 49;
               case 31 -> 5;
               case 32 -> 3;
               case 33 -> 24;
               case 34 -> 17;
               case 35 -> 16;
               case 36 -> 35;
               case 37 -> 9;
               case 38 -> 58;
               case 39 -> 4;
               case 40 -> 30;
               case 41 -> 53;
               case 42 -> 10;
               case 43 -> 60;
               case 44 -> 6;
               case 45 -> 28;
               case 46 -> 1;
               case 47 -> 26;
               case 48 -> 37;
               case 49 -> 55;
               case 50 -> 2;
               case 51 -> 11;
               case 52 -> 51;
               case 53 -> 13;
               case 54 -> 29;
               case 55 -> 40;
               case 56 -> 42;
               case 57 -> 38;
               case 58 -> 0;
               case 59 -> 34;
               case 60 -> 45;
               case 61 -> 33;
               case 62 -> 52;
               default -> 8;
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
      e[0] = "V\u0015\u0012P5}J\u000f\u0010\f/iZ\f[\u001d+a\\\t\u0001P&xPI\u0000\n.dJI<\n\"el\u0013\u001c\u00124";
      e[1] = "qSyF5\u0012z\\h\tH\ni[a@";
      e[2] = "d;\tkpwo4\u0018$\u001dso(,o/nk4\u001co";
      e[3] = "f\r\u001bykdz\u0017\u0019%qpj\u0014R4uxl\u0011\byxa`Q\t#p}zQ+2{D}\u0016\u0010$=D\\68\u0004|c`\u001e\u0010>ct{";
      e[4] = "\u0015i\u0011:F\u0019\u0015i\u0006fJ\u0016\u000f\"\u0006xJ\u0003\bST!\u001a";
      e[5] = "\f\\\u001br~ \u0012T\u0001=\u0005\u0000/y";
      e[6] = "\t\u0014Y{b^\u0015\u000e['xJ\u0005\r\u00106|B\u0003\bJ{q[\u000fHK!yG\u0015HQ7zN\u0005\u0012M{CH\u0014\tR9rJ\u0014";
      e[7] = "\"\u007fuJ\u0014\u0010.wt\u0001]\u00182\u007fvJ\u0000\u000b3uy\t]52\u007fv6\u0016\u001e%uj";
      e[8] = "zD9\u001fO\u001avL8T\u0006\u0012jD:\u001f[\u0001kN5\\\u0006?jD:fZ\u001cmN&";
      e[9] = void.class;
      f[9] = "java/lang/Void";
      e[10] = "x,2fDfd60:^rt5{+Zzr0!fWc~p !\u0018d~01'A=@7;,YdA70?~ry:9-DQv-0";
      e[11] = "v?arQ\b}0p=0\u0006v;tg";
      e[12] = boolean.class;
      f[12] = "java/lang/Boolean";
      e[13] = "Fo\u007fi\u000fyMi+;\u007f;\u0011c,VB{Mf:&\u001c'\fw@m\u0005\"\u00101#l\u0016'\u0010\n";
      e[14] = "NLud,,EJ!6\\z\u000eN/\u0000 n\u0015O%[e\u007f\r\u0010&% -\u0016\u0016J`&w\u0018\u0012)a5r\u0018)";
      e[15] = "F$\u001e<N\u0015\u0018x_-4\u0003\u0016nS\u000bH\u001f\u001ax@P\r\u000e\u0002'C.H\\\u0019!/";
      e[16] = "UtFlR/S}\r\u0006ҍO\u0005qD?F1@#_9*";
      e[17] = "kQ;oK\u0000l\u0002{~0@<\f}h0\u0007>\u00119iNBl\n?\u0005\u000e\u0007n\u0002{;\tT.\u0013\u0000";
      e[18] = "\tk[lK\u0000\bx^lp\rHv][\f\u0019SwW\u0000I\bK(T~\fZP.8;\n\u0000^*[:\u0019\u0005^\u0011";
      e[19] = "\u000f\u001b7\u001b&3TY0ZAg0\u001d'[x'NXu@~K\tO5\u001b-5L\u001d.\u001dA";
      e[20] = "jfR\u0001\u0018\u000ea`\u0006ShX*d\bc5w\u001c\u0003VD\u000bZk`WW\u000eZP:\u0006GQZ.\u007fT\\W6";
      e[21] = "eut&Ex 'o )k%cd{R\u0006cacb\u0010wb qs)6<sb\u007f\u0018yfz}\u001f";
      e[22] = "|W)$;\u001d9\u00052\"W\u0019(D4t<\u000eE\u0005/`6\u00059N!rnc|C-|1\u001f7M?$WZ.Eiq)\u001f|^o\u001d";
      e[23] = "\t42+ul\u00022fy\u0005=3kqtyeT``s?T\t-mh43\u0002<j.\u0005";
      e[24] = "$\u001f6q t%\f3q\u001bkx>)gzqpelvb.s\u001b)$y(\u001f";
      e[25] = "y[\u001d5l'r]Ig\u001c`9_^g\u001c!z\u0005Hq\"&)EY\n'e R\u0019i&v%R\"4w##OHku{ >";
      e[26] = "8((y(\u001b}z3\u007fD\u001fl;5)/\bO\"+;8e8((y(\u001b}z3\u007fD\\j:h,:\u00198!n@}\u000exz=>8\\c|Q";
      e[27] = "\\m.\u0011\u0006k\u0003`-Xgv`:(\u0010^6\u001e\u007fz\u000bXZYh:P\u000b$\u001c:!Vg";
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
               var12 = b(802436097510913L, 0L);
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
               var23 = b(802436097510913L, 0L);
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
               var23 = b(802436097510913L, 0L);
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
         if (var8 != 186 && var8 != 'g' && var8 != 248 && var8 != 245) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 227) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'G') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 186) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'g') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 248) {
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
         throw new RuntimeException("org/rusherhack/client/api/utils/WebUtils$UUIDSerializer" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
