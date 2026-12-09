package org.rusherhack.core.setting;

import com.google.gson.JsonElement;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public class NullSetting extends Setting<Object> {
   private static int[] ɪ;
   private static final long c = C_D10D50.a(-9040738173408042801L, -3153794844083691203L, MethodHandles.lookup().lookupClass()).a(89611082276246L);
   private static final String h;
   private static final Object[] l = new Object[20];
   private static final String[] m = new String[20];

   public NullSetting(String var1) {
      super(var1, null);
   }

   public NullSetting setVisibility(BooleanSupplier var1) {
      return (NullSetting)super.setVisibility(var1);
   }

   public NullSetting onChange(Consumer<Object> var1) {
      return (NullSetting)super.onChange(var1);
   }

   @Override
   public String getDisplayValue() {
      long var1 = c ^ 26041596810939L;
      long var10001 = 6694519256921383547L;
      return Timer.$(h);
   }

   @Override
   public AbstractCommand createCommand(AbstractCommand var1) {
      return null;
   }

   @Override
   public boolean deserializeValue(JsonElement var1) {
      int var10000 = 3 ^ 3;
      boolean var10002 = true;
      return (boolean)var10000;
   }

   public NullSetting onChange(Runnable var1) {
      return (NullSetting)super.onChange(var1);
   }

   public NullSetting setHidden(boolean var1) {
      return (NullSetting)super.setHidden(var1);
   }

   @Override
   public JsonElement serializeValue() {
      return null;
   }

   public NullSetting setShouldSerialize(boolean var1) {
      return (NullSetting)super.setShouldSerialize(var1);
   }

   @Override
   public Object parseValue(String var1, boolean var2) {
      return null;
   }

   @Override
   public void setValue(Object var1) {
   }

   public NullSetting setDescription(String var1) {
      return (NullSetting)super.setDescription(var1);
   }

   public NullSetting(String var1, String var2) {
      super(var1, var2, null);
   }

   public static void Ԧ(int[] var0) {
      ɪ = var0;
   }

   public static int[] Ħ() {
      return ɪ;
   }

   static {
      long var3 = c ^ 37705567056934L;
      c();
      long var10000 = -109765356748757093L;
      if (Ħ() == null) {
         c<"ó">(new int[4], -108778525015156716L, var3);
      }

      Cipher var0;
      Cipher var5 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var3 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)((int)(var3 << var1 * 8 >>> 56));
      }

      var5.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var2 = var0.doFinal("h<V\u009d(¼(U".getBytes("ISO-8859-1"));
      String var6 = b(var2).intern();
      byte var10001 = -1;
      h = var6;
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

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (m[var4] != null) {
         return var4;
      } else {
         Object var5 = l[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 31;
               case 1 -> 45;
               case 2 -> 54;
               case 3 -> 37;
               case 4 -> 5;
               case 5 -> 38;
               case 6 -> 9;
               case 7 -> 35;
               case 8 -> 60;
               case 9 -> 40;
               case 10 -> 63;
               case 11 -> 20;
               case 12 -> 19;
               case 13 -> 21;
               case 14 -> 52;
               case 15 -> 49;
               case 16 -> 62;
               case 17 -> 58;
               case 18 -> 3;
               case 19 -> 42;
               case 20 -> 30;
               case 21 -> 16;
               case 22 -> 8;
               case 23 -> 14;
               case 24 -> 51;
               case 25 -> 59;
               case 26 -> 43;
               case 27 -> 25;
               case 28 -> 28;
               case 29 -> 0;
               case 30 -> 15;
               case 31 -> 12;
               case 32 -> 33;
               case 33 -> 18;
               case 34 -> 41;
               case 35 -> 36;
               case 36 -> 48;
               case 37 -> 7;
               case 38 -> 53;
               case 39 -> 39;
               case 40 -> 4;
               case 41 -> 46;
               case 42 -> 27;
               case 43 -> 44;
               case 44 -> 50;
               case 45 -> 13;
               case 46 -> 22;
               case 47 -> 61;
               case 48 -> 6;
               case 49 -> 23;
               case 50 -> 57;
               case 51 -> 32;
               case 52 -> 47;
               case 53 -> 17;
               case 54 -> 26;
               case 55 -> 29;
               case 56 -> 55;
               case 57 -> 10;
               case 58 -> 24;
               case 59 -> 11;
               case 60 -> 2;
               case 61 -> 56;
               case 62 -> 1;
               default -> 34;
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

            m[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void c() {
      l[0] = "^#XjtlB9Z6nxR:\u0011'ikT\u007fJ0ouB\u007fk-k|C";
      l[1] = "})uY&~v&d\u0016[fe!m_";
      l[2] = ";Q9l\u0003X'K;0\u0019L7Hp!\u001e_1\r-'\u0005Y=M9l?X8O\r'\u0005Y=M9";
      l[3] = "L\t\u000b\u001d\u0019>G\u0006\u001aRe'H\u0006\u001c\u001e[7";
      l[4] = "`9";
      l[5] = void.class;
      m[5] = "java/lang/Void";
      l[6] = "\u0002S";
      l[7] = "2VeV\u0006\u000f,^\u007f\u0019N\u000f6Tg^G\u0014vu|XD\u001f9Y@BX\n4^vE";
      l[8] = boolean.class;
      m[8] = "java/lang/Boolean";
      l[9] = "t\u001bm\u001ae,j\u0013wU-,p\u0019o\u0012$709t\u00158,s\u001fi";
      l[10] = "2t\u0018'qT9{\th\u0010Z2p\r2";
      l[11] = "!\u001eY\u000b'\u007fiXPACiu\u001bk\u0019$o|\u000bk\u00149sq\u0003Q\u000b.\u0012%\u001c_\u0005},x\u001e\b\u0005C+a\u000eB\u001d.c'\u0007\by";
      l[12] = "ff\\\u0016g9. U\\\u0003/2cu\u0005o82y5Yx;#!\u000b\u0004zl#\u001f\f\u001dj&;rD[cl_";
      l[13] = "W\t4X\u0007\u0013\u001fO=\u0012c\u0005\u0003\f\u0003K\u0018\u001f\u0004\u00119K\u001f\u000fnM6[\u0018\u0014\u0007I3\u001b\u0003~W\t4X\u0007\u0013\u001fO=\u0012c";
      l[14] = "&<-Q{Pnz$\u001b\u001fԓ\u001fy8Iz\f/{)\u0013o=$#<Qd\u0005/!.X\u001f";
      l[15] = "8l\u0007\u0017O\np*\u000e]+\u0000g^\u000e\fM\bl\u0015P\u000e\u0013\u0019zi\u0007\u0001A_\u0001,\u0017\fY\u0003ldQ\u0005\u0013g";
      l[16] = "K\u001fQnF9\u0003YX$\"źrZDvGeBXU,RT";
      l[17] = "\u0018$4yg^Pb=3\u0003TG\u0016=be\\L]gs>\bD1$42M!d$bqWL,bk;3";
      l[18] = "\b\u001c3*,\u0018\u000bMiCi`X\u00184;)\u0012\u0007\u001f\"!EY_A+/7\u0006XW1C";
      l[19] = "\u0005\u001e\u0015|\n`MX\u001c6nvQ\u001b0c\u0015fF\u0006\u0004r\u000fjZgE0\tuP\u0015\u001a7\u001fo<^\u0005g\u001ciQ\u0016CnV\r";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = l[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(m[var4]);
            l[var4] = var5;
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
      Object var5 = l[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = m[var4];
         int var7 = var6.indexOf(8);
         Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = e(var12, var10, var11);
            if (var13 != null) {
               l[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = f(var14[var15], var10, var11);
                  if (var13 != null) {
                     l[var4] = var13;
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
               var12 = j(711738090993866L, 0L);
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
      Object var5 = l[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = m[var4];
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
               l[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = j(711738090993866L, 0L);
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
                     l[var4] = var19;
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
               var23 = j(711738090993866L, 0L);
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
         if (var8 != 'N' && var8 != 'I' && var8 != 'K' && var8 != 248) {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'H') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 243) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'N') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'I') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'K') {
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

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/core/setting/NullSetting" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
