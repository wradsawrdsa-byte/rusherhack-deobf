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
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.ui.panel.PanelBase;
import org.rusherhack.core.bind.key.NullKey;
import org.rusherhack.local.LocalAccess;

public final class C_70BF95 extends C_D22D0D {
   private static final long i = C_D10D50.a(2327216834330551104L, -4571074654200663450L, MethodHandles.lookup().lookupClass()).a(270656806889271L);
   private static final String[] j;
   private static final String[] l;
   private static final Map m = new HashMap(13);
   private static final Object[] q = new Object[18];
   private static final String[] r = new String[18];

   public C_70BF95(PanelBase<?> var1, Module var2) {
      long var3 = i ^ 48146124683087L;
      long var10000 = -1031427564390840241L;
      int var5 = C_254901.ʲ();
      Module var7 = var2;
      Module var11 = var2;
      super(var1, var2);
      if (var5 == 0) {
         try {
            if (!(var11 instanceof ToggleableModule)) {
               return;
            }

            var11 = var7;
         } catch (class_151 var6) {
            long var10001 = -1033442715775470854L;
            throw a(var6);
         }
      }

      ToggleableModule var8 = (ToggleableModule)var11;
      short var10008 = 31265;
      long var10009 = 1487067195209093613L ^ var3;
      var10009 = -1033551163646299316L;
      String var13 = "x{Tv";
      short var15 = 17649;
      long var10010 = 3844010481769819964L ^ var3;
      var10010 = -1031591948175438200L;
      String var16 = "Keybind to toggle this module";
      var10010 = -1031367364866439410L;
      C_E7F300 var12 = new C_E7F300(var1, this, new C_254901(this, var13, var16, NullKey.INSTANCE, var8));
      long var10002 = -1031487087301208736L;
      this.addSubItem(var12);
   }

   static {
      i();
      long var0 = i ^ 29586195012053L;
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
      String var6 = "|7P\u000fÐ\u0085w= ^\u0081÷ÀºÎ\u0088Ü\u0096\u0094ÚÓ\u008dÏ\u009b\u009e!+J_ÞÛ\u009c\u009e\u0096\u0013ò\u001bX¯O\u00003¤ª.øÎ\u001b+8\u0093\u0086¾þoP\u0010ª;åí²ü¨l^\u000f\u0094\u0001EC1v";
      int var8 = "|7P\u000fÐ\u0085w= ^\u0081÷ÀºÎ\u0088Ü\u0096\u0094ÚÓ\u008dÏ\u009b\u009e!+J_ÞÛ\u009c\u009e\u0096\u0013ò\u001bX¯O\u00003¤ª.øÎ\u001b+8\u0093\u0086¾þoP\u0010ª;åí²ü¨l^\u000f\u0094\u0001EC1v"
         .length();
      char var5 = '8';
      int var4 = -1;

      while (true) {
         byte[] var10 = var2.doFinal(var6.substring(++var4, var4 + var5).getBytes("ISO-8859-1"));
         String var13 = b(var10).intern();
         byte var10001 = -1;
         var9[var7++] = var13;
         if ((var4 += var5) >= var8) {
            j = var9;
            l = new String[2];
            return;
         }

         var5 = var6.charAt(var4);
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

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 6753;
      if (l[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])m.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               m.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/C_70BF95", var10);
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
         l[var5] = b(((Cipher)var4[0]).doFinal(var9));
      }

      return l[var5];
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
         throw new RuntimeException("org/rusherhack/client/impl/C_70BF95" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int C(long var0, long var2) {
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
               case 0 -> 52;
               case 1 -> 35;
               case 2 -> 29;
               case 3 -> 5;
               case 4 -> 46;
               case 5 -> 12;
               case 6 -> 53;
               case 7 -> 34;
               case 8 -> 24;
               case 9 -> 31;
               case 10 -> 57;
               case 11 -> 21;
               case 12 -> 14;
               case 13 -> 13;
               case 14 -> 49;
               case 15 -> 4;
               case 16 -> 44;
               case 17 -> 58;
               case 18 -> 8;
               case 19 -> 48;
               case 20 -> 28;
               case 21 -> 10;
               case 22 -> 32;
               case 23 -> 60;
               case 24 -> 27;
               case 25 -> 45;
               case 26 -> 15;
               case 27 -> 36;
               case 28 -> 40;
               case 29 -> 16;
               case 30 -> 2;
               case 31 -> 26;
               case 32 -> 55;
               case 33 -> 62;
               case 34 -> 0;
               case 35 -> 47;
               case 36 -> 42;
               case 37 -> 54;
               case 38 -> 33;
               case 39 -> 51;
               case 40 -> 9;
               case 41 -> 22;
               case 42 -> 38;
               case 43 -> 6;
               case 44 -> 7;
               case 45 -> 37;
               case 46 -> 25;
               case 47 -> 18;
               case 48 -> 63;
               case 49 -> 11;
               case 50 -> 20;
               case 51 -> 43;
               case 52 -> 19;
               case 53 -> 3;
               case 54 -> 41;
               case 55 -> 61;
               case 56 -> 50;
               case 57 -> 17;
               case 58 -> 39;
               case 59 -> 59;
               case 60 -> 56;
               case 61 -> 23;
               case 62 -> 1;
               default -> 30;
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

   private static void i() {
      q[0] = "z)#</jf3!`5~v0jq1vp50<<o|u1{sot5!~sOt5!~\u0014kp6\u0006s.z";
      q[1] = "sq|+|\u0015ok~wf\u0001\u007fh5fb\tymo+o\u0010u-nl \u0010}m~i )Lbu`b)hfv";
      q[2] = void.class;
      r[2] = "java/lang/Void";
      q[3] = "\u0019\u0012c\u0000P\u0010\u0005\ba\\J\u0004\u0015\u000b*MM\u0017\u0013NfGL\u0001X\"m@F(\u0017\u000eeIG\u00174\u0001wK";
      q[4] = "rMPlJJyBA#7RjEHj";
      q[5] = "\u0016\u001c\n\u0000>3\n\u0006\b\\$'\u001a\u0005CM /\u001c\u0000\u0019\u0000%+\t\u0002Cп";
      q[6] = int.class;
      r[6] = "java/lang/Integer";
      q[7] = "8QP~I,$KR\"S84H\u00193T+2\rU9U=yHR)\u0015\u0017\"O[\u001b^ ";
      q[8] = ":\u0005I\u0010\u001ej&\u001fKL\u0004~6\u001c\u0000]\u0003m0YMQ\u0001r4\u0019J\u0010\tg6\u0012^J\u0005p;\u0004\u0000}\u0003r8\u0016@Z)g6\u0012^J\u0005p;";
      q[9] = "t_'/\u0015ThE%s\u000f@xFnb\u000bH~C4/\u000eLkAn\u0530";
      q[10] = "zk\u0016\u007f\f\u0004zk\u0001#\u0000\u000b` \u0001=\u0000\u001egQSdP";
      q[11] = "G_T#\u001e^LPEl\u007fPG[A6";
      q[12] = "\u0000uTKPtQp\u000bUn(:*\u001eS\u0002bDz_\u0012\t\u0004\u0000a\u0011A\bzP PJn";
      q[13] = "T~9mh#]p1\u0010nv\b\u001a*zFf\t$W)=!Z*g(l#\u0002Ans8e\u001fx3i~gd";
      q[14] = "_A\u0013\u00005_X\u0003\u0011\u001dLʆd\u0004\u0007\u001e*\f\u001b]\u0007\u0002q<";
      q[15] = "\u0018A\u000b\u0010oy\u0014\b\u0002F^Bbh=3\u0018Hi3]\b4i\u0015IQA=?";
      q[16] = "hwu2gEhpqs\\\u000bU/b20A+\u007f#s;'odm :Y?%,+\\";
      q[17] = "^\u0006\u0019w\u0016\u007f\rVM/t-`R\u001fx\t&\u0001\u0007[-\u0005D_RNk\u0016%\n\u0016\u001bgt";
   }

   private static Class D(long var0, long var2) {
      Class var5 = null;
      int var4 = C(var0, var2);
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

   private static Field o(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field p(Class var0, String var1, Class var2) {
      Field var3 = o(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = p(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field E(long var0, long var2) {
      int var4 = C(var0, var2);
      Object var5 = q[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = r[var4];
         int var7 = var6.indexOf(8);
         Class var8 = D(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = D(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = o(var12, var10, var11);
            if (var13 != null) {
               q[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = p(var14[var15], var10, var11);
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
               var12 = D(815790223057091L, 0L);
            }
         }
      }
   }

   private static Method o(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method p(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = o(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = p(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method F(long var0, long var2) {
      int var4 = C(var0, var2);
      Object var5 = q[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = r[var4];
         int var7 = var6.indexOf(8);
         Class var8 = D(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = D(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = o(var23, var10, var15, var13, var14);
            if (var26 != null) {
               q[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = D(815790223057091L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = p(var27[var18], var10, var15, var13, var14);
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
               var23 = D(815790223057091L, 0L);
            }
         }
      }
   }

   private static MethodHandle h(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 's' && var8 != 200 && var8 != 'k' && var8 != 216) {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 181) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'K') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 's') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 200) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'k') {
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

   private static Object h(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = h(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("h".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_70BF95" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
