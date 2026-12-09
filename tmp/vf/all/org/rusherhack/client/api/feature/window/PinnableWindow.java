package org.rusherhack.client.api.feature.window;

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
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.interfaces.IPinnable;
import org.rusherhack.local.LocalAccess;

public abstract class PinnableWindow extends Window implements IPinnable {
   private boolean ҍ;
   private static String Չ;
   private static final long a = C_D10D50.a(4477554595414959579L, 4004419572456621117L, MethodHandles.lookup().lookupClass()).a(38420086279477L);
   private static final String[] j;
   private static final String[] k;
   private static final Map l = new HashMap(13);
   private static final Object[] x = new Object[27];
   private static final String[] y = new String[27];

   public PinnableWindow(String var1, double var2, double var4) {
      long var6 = a ^ 109996417764006L;
      int var10001 = 3 ^ 3;
      super(var1, var2, var4);
      boolean var10003 = true;
      long var10002 = -5751747028194787167L;
      this.ҍ = (boolean)var10001;
   }

   @Override
   public boolean deserialize(JsonElement param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/feature/window/PinnableWindow.a J
      // 03: ldc2_w 895027422573
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 6909398005125786607
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/api/feature/window/Window.ʧ ()[Lorg/rusherhack/core/setting/Setting;
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 1
      // 18: aload 0
      // 19: invokespecial org/rusherhack/client/api/feature/window/Window.deserialize (Lcom/google/gson/JsonElement;)Z
      // 1c: aload 4
      // 1e: ifnonnull ca
      // 21: ifeq c6
      // 24: goto 34
      // 27: ldc2_w 6910203958491991338
      // 2a: lload 2
      // 2b: pop2
      // 2c: pop2
      // 2d: checkcast net/minecraft/class_151
      // 30: invokestatic org/rusherhack/client/api/feature/window/PinnableWindow.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 33: athrow
      // 34: aload 0
      // 35: ldc2_w 6909882554653214534
      // 38: lload 2
      // 39: pop2
      // 3a: pop2
      // 3b: invokevirtual com/google/gson/JsonElement.getAsJsonObject ()Lcom/google/gson/JsonObject;
      // 3e: dup
      // 3f: astore 0
      // 40: sipush 26822
      // 43: ldc2_w 8260695488270593012
      // 46: lload 2
      // 47: lxor
      // 48: pop2
      // 49: pop
      // 4a: ldc "5}+z p"
      // 4c: ldc2_w 6910238195702029384
      // 4f: lload 2
      // 50: pop2
      // 51: pop2
      // 52: checkcast java/lang/String
      // 55: ldc2_w 6910036002865535696
      // 58: lload 2
      // 59: pop2
      // 5a: pop2
      // 5b: checkcast java/lang/String
      // 5e: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 61: aload 4
      // 63: ifnonnull c5
      // 66: ifeq c1
      // 69: goto 79
      // 6c: ldc2_w 6910203958491991338
      // 6f: lload 2
      // 70: pop2
      // 71: pop2
      // 72: checkcast net/minecraft/class_151
      // 75: invokestatic org/rusherhack/client/api/feature/window/PinnableWindow.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 78: athrow
      // 79: aload 1
      // 7a: aload 0
      // 7b: sipush 18501
      // 7e: ldc2_w 6497622764376083318
      // 81: lload 2
      // 82: lxor
      // 83: pop2
      // 84: pop
      // 85: ldc "(\\6[=Q"
      // 87: ldc2_w 6909731511439417366
      // 8a: lload 2
      // 8b: pop2
      // 8c: pop2
      // 8d: checkcast java/lang/String
      // 90: invokestatic org/rusherhack/client/impl/render/C_1DE792.Ǥ (Ljava/lang/String;)Ljava/lang/String;
      // 93: ldc2_w 6909824280015879724
      // 96: lload 2
      // 97: pop2
      // 98: pop2
      // 99: checkcast java/lang/String
      // 9c: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 9f: ldc2_w 6909981353483874162
      // a2: lload 2
      // a3: pop2
      // a4: pop2
      // a5: invokevirtual com/google/gson/JsonElement.getAsBoolean ()Z
      // a8: ldc2_w 6910444151060852586
      // ab: lload 2
      // ac: pop2
      // ad: pop2
      // ae: putfield org/rusherhack/client/api/feature/window/PinnableWindow.ҍ Z
      // b1: goto c1
      // b4: ldc2_w 6910203958491991338
      // b7: lload 2
      // b8: pop2
      // b9: pop2
      // ba: checkcast net/minecraft/class_151
      // bd: invokestatic org/rusherhack/client/api/feature/window/PinnableWindow.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // c0: athrow
      // c1: bipush 1
      // c2: dup
      // c3: dup
      // c4: pop2
      // c5: ireturn
      // c6: bipush 0
      // c7: bipush 1
      // c8: dup
      // c9: pop2
      // ca: ireturn
   }

   @Override
   public void setPinned(boolean var1) {
      long var2 = a ^ 94044471319044L;
      long var10002 = -6877136201649975293L;
      this.ҍ = var1;
   }

   @Override
   public boolean isPinned() {
      long var1 = a ^ 17295756717745L;
      long var10001 = -7765653551458704202L;
      return this.ҍ;
   }

   public PinnableWindow(String var1, double var2, double var4, double var6, double var8) {
      long var10 = a ^ 65775746363083L;
      int var10001 = 5 >> 3;
      super(var1, var2, var4, var6, var8);
      boolean var10003 = true;
      long var10002 = -3152256589329734452L;
      this.ҍ = (boolean)var10001;
   }

   @Override
   public JsonElement serialize() {
      long var1 = a ^ 106222528327170L;
      JsonObject var10000 = h<"L">(super.serialize(), -7742895188672132055L, var1);
      short var10002 = 32323;
      long var10003 = 1896199827052574237L ^ var1;
      h<"L">(
         var10000,
         h<"o">("(\\6[=Q", -7743046236274381959L, var1),
         h<"o">(h<"ò">(this, -7743460051398712315L, var1), -7742618193483699053L, var1),
         -7743591245906739531L,
         var1
      );
      return var10000;
   }

   public static void ύ(String var0) {
      Չ = var0;
   }

   public static String ʖ() {
      return Չ;
   }

   static {
      long var9 = a ^ 99991259183009L;
      d();
      long var10001 = 948539838446268115L;
      ύ("kAI5cb");
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var9 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)((int)(var9 << var1 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[3];
      int var5 = 0;
      String var4 = "ùjî\u001c4j_²x\u009b\"2£\u0095O\u0003\u0010¹n|\u0098Ø«,p§ÇÏ\u0014\u0007¦7\u0084\u0010E§ûe\u0092\u00014Üa\u000b \rù\u000fp8";
      int var6 = "ùjî\u001c4j_²x\u009b\"2£\u0095O\u0003\u0010¹n|\u0098Ø«,p§ÇÏ\u0014\u0007¦7\u0084\u0010E§ûe\u0092\u00014Üa\u000b \rù\u000fp8".length();
      char var3 = 16;
      int var2 = -1;

      while (true) {
         byte[] var8 = var0.doFinal(var4.substring(++var2, var2 + var3).getBytes("ISO-8859-1"));
         String var14 = d(var8).intern();
         byte var12 = -1;
         var7[var5++] = var14;
         if ((var2 += var3) >= var6) {
            j = var7;
            k = new String[3];
            return;
         }

         var3 = var4.charAt(var2);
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

   private static String b(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 23763;
      if (k[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])l.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               l.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/api/feature/window/PinnableWindow", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = j[var5].getBytes("ISO-8859-1");
         k[var5] = d(((Cipher)var4[0]).doFinal(var9));
      }

      return k[var5];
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
         throw new RuntimeException("org/rusherhack/client/api/feature/window/PinnableWindow" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (y[var4] != null) {
         return var4;
      } else {
         Object var5 = x[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 17;
               case 1 -> 0;
               case 2 -> 38;
               case 3 -> 27;
               case 4 -> 24;
               case 5 -> 7;
               case 6 -> 53;
               case 7 -> 56;
               case 8 -> 1;
               case 9 -> 42;
               case 10 -> 26;
               case 11 -> 11;
               case 12 -> 63;
               case 13 -> 44;
               case 14 -> 20;
               case 15 -> 32;
               case 16 -> 58;
               case 17 -> 50;
               case 18 -> 2;
               case 19 -> 61;
               case 20 -> 43;
               case 21 -> 49;
               case 22 -> 33;
               case 23 -> 46;
               case 24 -> 57;
               case 25 -> 59;
               case 26 -> 62;
               case 27 -> 8;
               case 28 -> 22;
               case 29 -> 19;
               case 30 -> 5;
               case 31 -> 55;
               case 32 -> 28;
               case 33 -> 51;
               case 34 -> 30;
               case 35 -> 3;
               case 36 -> 12;
               case 37 -> 13;
               case 38 -> 6;
               case 39 -> 4;
               case 40 -> 31;
               case 41 -> 40;
               case 42 -> 23;
               case 43 -> 54;
               case 44 -> 9;
               case 45 -> 29;
               case 46 -> 52;
               case 47 -> 36;
               case 48 -> 48;
               case 49 -> 16;
               case 50 -> 21;
               case 51 -> 45;
               case 52 -> 60;
               case 53 -> 15;
               case 54 -> 39;
               case 55 -> 10;
               case 56 -> 34;
               case 57 -> 37;
               case 58 -> 47;
               case 59 -> 18;
               case 60 -> 41;
               case 61 -> 35;
               case 62 -> 14;
               default -> 25;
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

            y[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void d() {
      x[0] = "EtB[fAN{S\u0014\nB@yQ[&";
      x[1] = boolean.class;
      y[1] = "java/lang/Boolean";
      x[2] = "JO\r\u000b\u001b\u0006VU\u000fW\u0001\u0012FVDF\u0005\u001a@S\u001e\u000b\u0000\u001eUQDW\f\u001dAX\u0018\u000bՈ";
      x[3] = "\u001ei\u0019\u001e\u001c|\u0015f\bQad\u0006a\u0001\u0018";
      x[4] = ".\u001fHJ/x\"\u0017I\u0001fp>\u001fKJ\u0002d\"\u001e`\b-z(\u001eQ";
      x[5] = "$CG\u000f\u0001D(KFDHL4CD\u000f,X(BeC\fN$X";
      x[6] = void.class;
      y[6] = "java/lang/Void";
      x[7] = "X<\u001a|\f\u0010D&\u0018 \u0016\u0004T%S1\u0012\fR \t|\u001f\u0015^`\u001b7\u001f\u0011B<\u0018|\t\fY*\u0012%P5^ \u00133\u001c\tR\u0019\u0014<\u001a\n@";
      x[8] = "Q\"\u007f\u0019\u00182M8}E\u0002&];6T\u0006.[>l\u0019\u000b7W~~R\u000b3K\"}\u0019\u001d.P4w@D\u0010W>|X\u001d";
      x[9] = "\u0003{\f\u0019_\u0016*B\u0010\u0003]J0V\u0000\u0000\u0016[7E\u0006EK],C\n\u0005_\u0016\u000bR\u0017\u001fQV?\f";
      x[10] = "T^>4e\u0007T^)hi\bN\u0015)vi\u001dId{/9";
      x[11] = " \u0003?X\u000fM<\u0019=\u0004\u0015Y,\u001av\u0015\u0011Q*\u001f,X\u001cH&_-\u001fS}#\u00145\u0013\u0013L\r\u0010+\u0013";
      x[12] = ".@\u000eX)`%O\u001f\u0017Hn.D\u001bM";
      x[13] = "qr@zk\u001e\"nVuZ˞L=Dy7\u0012*iBe!q";
      x[14] = "5y_{8@g(J\u001f:\u0019?8YX*p):Kt\"L\"tQ\u001f*L0!H/x\u001d%E";
      x[15] = "\u0017uZ\u0019].Os\\\f9\u007fG0]\fXzN*B\u001b9)Q;\u000b\f\u0003iC-[vKlU VJ@\"OK";
      x[16] = "\u000emd9\u000eEFp2\"vƑ7*`r\tDOjf-\u0015}\r+j<O\u0005M-5 v";
      x[17] = ">\u0011lOd&f\u0017jZ\u0000`nUgIdzqB\u0006\u001a{k8U<Zi}h/";
      x[18] = "r>sv\u000f@2,e&u\u0015%9J67\u0001/#D'\u0017\u0017#9\u0003v\u0004\u0007q}?#\u0007\u0007\"E";
      x[19] = "\u0014#\u0002!&+A \u0002r\u001exB.\u007f\"%&Pk\u0007b#yLREcn,Uh\u0005qx|/";
      x[20] = "t\nf*_!!\tfyg}&\u0000\u001b)\\,0BciZs,{il\u0018v)Gb\"\u0002\u001d";
      x[21] = "CftbUj\u0003tb2/?\u0014aM\"e7\u001eyi0IP\u000bb{2Il\u0000,aY";
      x[22] = "X8?^t\b\u0000>9K\u0010\\e9d\nb\u000f\u0017~-\rq5Z7nC*G\u001d~iP\u0010";
      x[23] = "Xm.ETE\u0000k(P0νei\u007f\u001bOA\u001d)yDSxY/tW\u000f\u0003X1*A0";
      x[24] = "$\u000ete%Oq\rt6\u001d\u001as\u0013Q&z\u000br\u0005u-\u001dI$Nvee\t\"\u0011j\\sOt\u001bul!\u001ea\u007f5 -\u000e \u00044>s\u0018\u001f";
      x[25] = "dCV\u0002\u0000':\u0002E\u0013|1[\u0002\u000eR\u0003$#B\b\r\u001f\u001da\u0003\u0004\u001cEe!\u0005[\u0000|";
      x[26] = "-\u0015>kAcu\u00138~%ӛ\u0010Y+{N8,Rea";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = x[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(y[var4]);
            x[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field e(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field f(Class var0, String var1, Class var2) {
      Field var3 = e(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = f(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field k(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = x[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = y[var4];
         int var7 = var6.indexOf(8);
         Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = e(var12, var10, var11);
            if (var13 != null) {
               x[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = f(var14[var15], var10, var11);
                  if (var13 != null) {
                     x[var4] = var13;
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
               var12 = j(874993919172161L, 0L);
            }
         }
      }
   }

   private static Method e(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method f(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = e(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = f(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method l(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = x[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = y[var4];
         int var7 = var6.indexOf(8);
         Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = j(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = e(var23, var10, var15, var13, var14);
            if (var26 != null) {
               x[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = j(874993919172161L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = f(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     x[var4] = var19;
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
               var23 = j(874993919172161L, 0L);
            }
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 242 && var8 != 226 && var8 != 193 && var8 != 252) {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'L') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'o') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 242) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 226) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 193) {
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

   private static Object c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = c(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite h(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/api/feature/window/PinnableWindow" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
