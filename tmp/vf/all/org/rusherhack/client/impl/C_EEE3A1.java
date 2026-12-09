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
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.C_50E836;
import org.rusherhack.client.C_D4316F;
import org.rusherhack.client.api.ui.window.content.ListItemContent;
import org.rusherhack.client.api.ui.window.context.ContextAction;
import org.rusherhack.client.api.ui.window.view.ListView;
import org.rusherhack.client.api.ui.window.view.ListView$Column;
import org.rusherhack.client.api.utils.objects.PlayerRelation;
import org.rusherhack.local.LocalAccess;

public final class C_EEE3A1 extends ListItemContent {
   private final PlayerRelation ʗ;
   private static final long c = C_D10D50.a(-786344696473882704L, 5010293637952779146L, MethodHandles.lookup().lookupClass()).a(218437919355024L);
   private static final String[] d;
   private static final String[] e;
   private static final Map f = new HashMap(13);
   private static final Object[] j = new Object[28];
   private static final String[] k = new String[28];

   public C_EEE3A1(PlayerRelation var1, ListView<C_EEE3A1> var2, ListView var3) {
      long var4 = c ^ 82280658256028L;
      super(var1, var3);
      this.ʗ = var2;
      long var10001 = -1349689062248093874L;
      List var8 = super.contextMenu;
      short var10003 = 3126;
      long var10004 = 6212274198620324136L ^ var4;
      var10004 = -1349895496280960114L;
      ContextAction var9 = new ContextAction(C_50E836.ˤ("qxYxAx"), () -> {
         long var1x = c ^ 83667649322672L;
         long var10000 = -907339398240813075L;
         long var10001x = -906427361814539085L;
         C_188B1C var3x = C_D4316F.π.Ӗ();
         long var10002x = -906604873404243521L;
         var10002x = -905890855360781911L;
         String var4x = this.ʗ.username();
         var10002x = -906536298220191953L;
         var3x.removeFriend(var4x);
      });
      long var10002 = -1349384351138098345L;
      var8.add(var9);
   }

   @Override
   public String getAsString(ListView$Column param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_EEE3A1.c J
      // 03: ldc2_w 110926396996068
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -7764620044487819589
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_4DBC7D.Σ ()Z
      // 11: istore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 0
      // 18: ldc2_w -7765163928451725671
      // 1b: lload 2
      // 1c: pop2
      // 1d: pop2
      // 1e: invokevirtual org/rusherhack/client/api/ui/window/view/ListView$Column.getName ()Ljava/lang/String;
      // 21: iload 4
      // 23: ifeq 93
      // 26: sipush 1526
      // 29: ldc2_w 8097398097275203987
      // 2c: lload 2
      // 2d: lxor
      // 2e: pop2
      // 2f: pop
      // 30: ldc "0y x+k(o"
      // 32: ldc2_w -7764661329467859185
      // 35: lload 2
      // 36: pop2
      // 37: pop2
      // 38: checkcast java/lang/String
      // 3b: ldc2_w -7764552669182004542
      // 3e: lload 2
      // 3f: pop2
      // 40: pop2
      // 41: checkcast java/lang/String
      // 44: invokevirtual java/lang/String.equalsIgnoreCase (Ljava/lang/String;)Z
      // 47: ifeq 7b
      // 4a: goto 5a
      // 4d: ldc2_w -7764260685540169473
      // 50: lload 2
      // 51: pop2
      // 52: pop2
      // 53: checkcast net/minecraft/class_151
      // 56: invokestatic org/rusherhack/client/impl/C_EEE3A1.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 59: athrow
      // 5a: aload 1
      // 5b: ldc2_w -7764417616547723541
      // 5e: lload 2
      // 5f: pop2
      // 60: pop2
      // 61: getfield org/rusherhack/client/impl/C_EEE3A1.ʗ Lorg/rusherhack/client/api/utils/objects/PlayerRelation;
      // 64: ldc2_w -7766024442629896451
      // 67: lload 2
      // 68: pop2
      // 69: pop2
      // 6a: invokevirtual org/rusherhack/client/api/utils/objects/PlayerRelation.username ()Ljava/lang/String;
      // 6d: areturn
      // 6e: ldc2_w -7764260685540169473
      // 71: lload 2
      // 72: pop2
      // 73: pop2
      // 74: checkcast net/minecraft/class_151
      // 77: invokestatic org/rusherhack/client/impl/C_EEE3A1.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 7a: athrow
      // 7b: sipush 1649
      // 7e: ldc2_w 4876733078464279061
      // 81: lload 2
      // 82: lxor
      // 83: pop2
      // 84: pop
      // 85: ldc "[hYq"
      // 87: ldc2_w -7765301949853635850
      // 8a: lload 2
      // 8b: pop2
      // 8c: pop2
      // 8d: checkcast java/lang/String
      // 90: invokestatic org/rusherhack/client/C_50E836.ˤ (Ljava/lang/String;)Ljava/lang/String;
      // 93: areturn
   }

   static {
      c();
      long var0 = c ^ 4306984455896L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[3];
      int var7 = 0;
      String var6 = "\u008büø\u0016 fn\u0002\u0003ü}«Ã9ÃÙ\u0018ÊM)iN·é\"\u0095\u0018ISorÏ\u0088°Öø¤ÑaÓ'\u0010¦\u0088CNEÈ[Ìb\t¦êô!)o";
      int var8 = "\u008büø\u0016 fn\u0002\u0003ü}«Ã9ÃÙ\u0018ÊM)iN·é\"\u0095\u0018ISorÏ\u0088°Öø¤ÑaÓ'\u0010¦\u0088CNEÈ[Ìb\t¦êô!)o".length();
      char var5 = 16;
      int var4 = -1;

      while (true) {
         byte[] var10 = var2.doFinal(var6.substring(++var4, var4 + var5).getBytes("ISO-8859-1"));
         String var13 = a(var10).intern();
         byte var10001 = -1;
         var9[var7++] = var13;
         if ((var4 += var5) >= var8) {
            d = var9;
            e = new String[3];
            return;
         }

         var5 = var6.charAt(var4);
      }
   }

   private static class_151 b(class_151 var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 8286;
      if (e[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])f.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               f.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/C_EEE3A1", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = d[var5].getBytes("ISO-8859-1");
         e[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return e[var5];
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
         throw new RuntimeException("org/rusherhack/client/impl/C_EEE3A1" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (k[var4] != null) {
         return var4;
      } else {
         Object var5 = j[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 40;
               case 1 -> 18;
               case 2 -> 31;
               case 3 -> 55;
               case 4 -> 37;
               case 5 -> 15;
               case 6 -> 54;
               case 7 -> 4;
               case 8 -> 30;
               case 9 -> 17;
               case 10 -> 32;
               case 11 -> 63;
               case 12 -> 8;
               case 13 -> 25;
               case 14 -> 14;
               case 15 -> 35;
               case 16 -> 57;
               case 17 -> 45;
               case 18 -> 23;
               case 19 -> 42;
               case 20 -> 49;
               case 21 -> 52;
               case 22 -> 39;
               case 23 -> 46;
               case 24 -> 33;
               case 25 -> 27;
               case 26 -> 19;
               case 27 -> 43;
               case 28 -> 59;
               case 29 -> 11;
               case 30 -> 41;
               case 31 -> 13;
               case 32 -> 38;
               case 33 -> 10;
               case 34 -> 3;
               case 35 -> 5;
               case 36 -> 50;
               case 37 -> 34;
               case 38 -> 7;
               case 39 -> 29;
               case 40 -> 9;
               case 41 -> 44;
               case 42 -> 6;
               case 43 -> 61;
               case 44 -> 62;
               case 45 -> 56;
               case 46 -> 28;
               case 47 -> 36;
               case 48 -> 24;
               case 49 -> 53;
               case 50 -> 51;
               case 51 -> 0;
               case 52 -> 47;
               case 53 -> 16;
               case 54 -> 12;
               case 55 -> 22;
               case 56 -> 48;
               case 57 -> 58;
               case 58 -> 60;
               case 59 -> 1;
               case 60 -> 2;
               case 61 -> 20;
               case 62 -> 26;
               default -> 21;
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

            k[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void c() {
      j[0] = "GE-\u001dx\f[_/Ab\u0018K\\dPf\u0010MY>\u001dk\tA\u0019?Gc\u0015[\u0019%Q`\u001cKC9\u001dZ\u0015IN/AX\u001cDV>Ze\u0017";
      j[1] = "\u0013vhQ>K\u0018yy\u001eCS\u000b~pW";
      j[2] = "v3}2\u001eTj)\u007fn\u0004@z*4\u007f\u0000H|/n2\rQpohy\u0002E|34N\tO}$h_\u0003Om$bh";
      j[3] = boolean.class;
      k[3] = "java/lang/Boolean";
      j[4] = "aRqC0W}Hs\u001f*CmK8\u000e.KkNbC+O~L8ξ";
      j[5] = "W)\u0002\u0007mcK3\u0000[ww[0KJs\u007f]5\u0011\u0007v{H7KӔ";
      j[6] = "CD\n\u001d(SCD\u001dA$\\Y\u000f\u001d_$I^~O\u0006t";
      j[7] = "A\u000e\n=W)]\u0014\baM=M\u0017CpI5K\u0012\u0019=ϡ";
      j[8] = "}8\u001f8\u0010Ia\"\u001dd\n]q!Vu\u000eUw$\f8\u0003L{d\r\u007fLK{$\u001cy\u0015\u0012d#\u001daLp{9\f@\u000bYen;y\u000eI\u007f$";
      j[9] = "a6#\f\t\u001e},!P\u0013\nm/jA\u0017\u0002k*0\f\u0012\u0006~(jƞ";
      j[10] = void.class;
      k[10] = "java/lang/Void";
      j[11] = "=\u001d7$ r!\u00075x:f1\u0004~i>n7\u0001$$Ѝ";
      j[12] = "6s3Ic;({)\u0006\u0001'/f";
      j[13] = "rb\u001a:C!ym\u000bu\"/rf\u000f/";
      j[14] = "\u001f\u000b\f$(\u001a\u0003\u0011\u000ex2\u000e\u0013\u0012Ei6\u0006\u0015\u0017\u001f$;\u001f\u0019W\u001ect\u0018\u0019\u0017\u000fe-A\u0013\u0016\u0005~?\u0001\u0004W<c4\u000b\u001f\u000e(e4\u001b\u0015\u0017\u001f";
      j[15] = "Rl!8\u007fJW29\u0001~^Zv!hfH75~xa^Ls(x|%";
      j[16] = "\u001dx*M\u0014iM(;Xy4$ cL\u001bc_f5L\u0006\u0018\u001d #W\u0002c[v#Jy";
      j[17] = "\u0001\u0001(\u001dc\u001fH\u001co\u001c]\u000f]\u000eWN4\u000b\r\u00049\u0013<\u0002Nbm\u0010?\u0003J\\8\u001fg\u00041";
      j[18] = "\u0002t<]f3D\"<@\u001d%B0,[f\tT+\"Ep\u0003R6(?$qB/>Db'B2E\u0005r*^6{P}rYM";
      j[19] = "\\!W]s\b\u00007_QIώfkQC,\u001eX>^\u001b+e";
      j[20] = "5\u0019Y\u0014\b8`\u0017\n\u0014ixf\u0018\\\r\u0004Lq\u001cV\u0015\u0005\u00022DB\u0011\u0012yt\u0012B\fi=k\u001aY\b\u0003pq@Cs";
      j[21] = "WsN4\u0001H\u0015j\u0019`sʰld\u00147JS\u0003aJ/";
      j[22] = "2\u001fi$/Np\u0006>p]C\tQ4z/Cx\u000fn&b)5\nh37XkP4~]";
      j[23] = "\u001fNl'iED\u0012)6\u0017ӻ \u001707pD\u001aB>dp%";
      j[24] = "]<\u0019=\r\r\u0006`\\,sΥbdFw\u0001\u0013\u0002?\u001a2\u0010";
      j[25] = "DQE^YJ\u0000T\u0015[b˝ySAA\u0000J\u0002\u0015\u0017A\u001d1@S\u0001Z\u0019J\u0006\u0005\u0001Gb";
      j[26] = "\u001e\u0005j\rb#\u0005Bh\u0010_,\u0010]i\u001e/;2Vs\u000e_w\u0014DwM&>\t\u0003v";
      j[27] = "\f-\u0013j\u0011\u0004^q@ya\u0000\\7d~\u0004\u00021r\u001bn\u0003\u0014J4Mn\u001eo";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = j[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(k[var4]);
            j[var4] = var5;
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
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = k[var4];
         int var7 = var6.indexOf(8);
         Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = e(var12, var10, var11);
            if (var13 != null) {
               j[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = f(var14[var15], var10, var11);
                  if (var13 != null) {
                     j[var4] = var13;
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
               var12 = j(943357931063924L, 0L);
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
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = k[var4];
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
               j[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = j(943357931063924L, 0L);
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
                     j[var4] = var19;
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
               var23 = j(943357931063924L, 0L);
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
         if (var8 != 'J' && var8 != 219 && var8 != 226 && var8 != 't') {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'b') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 242) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'J') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 219) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 226) {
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

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_EEE3A1" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
