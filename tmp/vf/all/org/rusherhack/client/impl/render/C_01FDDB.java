package org.rusherhack.client.impl.render;

import com.mojang.blaze3d.buffers.Std140Builder;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import net.minecraft.class_11280.class_11281;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public record C_01FDDB() implements class_11281 {
   private final float Ն;
   private final float Û;
   private final float ж;
   private final float Ϸ;
   private static final long a = C_D10D50.a(-8216516691699824089L, -9147312001923766710L, MethodHandles.lookup().lookupClass()).a(126999471548185L);
   private static final Object[] b = new Object[11];
   private static final String[] c = new String[11];

   public float ɗ() {
      long var1 = a ^ 59993352491891L;
      long var10001 = -2463895121959568036L;
      return this.Û;
   }

   public float ӳ() {
      long var1 = a ^ 107037384900851L;
      long var10001 = 1030872299265986495L;
      return this.Ն;
   }

   public float Į() {
      long var1 = a ^ 39303547546221L;
      long var10001 = 7265253467583907928L;
      return this.Ϸ;
   }

   private C_01FDDB(float var1, float var2, float var3, float var4) {
      this.ж = var1;
      this.Ն = var2;
      this.Û = var3;
      this.Ϸ = var4;
   }

   public float ж() {
      long var1 = a ^ 46407243689630L;
      long var10001 = 6927582741815746942L;
      return this.ж;
   }

   public void method_71104(ByteBuffer var1) {
      long var2 = a ^ 88170210830737L;
      long var10001 = -6399707592686592767L;
      Std140Builder var6 = Std140Builder.intoBuffer(var1);
      long var10003 = -6400514707172415887L;
      var10003 = -6400646902666451235L;
      var10003 = -6399619655963963252L;
      var6 = var6.putVec2(this.ж, this.Ն);
      var10003 = -6400711489012480066L;
      var10003 = -6399845939994539100L;
      var10003 = -6399619655963963252L;
      var6.putVec2(this.Û, this.Ϸ);
   }

   static {
      a();
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (c[var4] != null) {
         return var4;
      } else {
         Object var5 = b[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 17;
               case 1 -> 1;
               case 2 -> 33;
               case 3 -> 62;
               case 4 -> 36;
               case 5 -> 12;
               case 6 -> 24;
               case 7 -> 57;
               case 8 -> 28;
               case 9 -> 58;
               case 10 -> 15;
               case 11 -> 46;
               case 12 -> 61;
               case 13 -> 38;
               case 14 -> 45;
               case 15 -> 7;
               case 16 -> 35;
               case 17 -> 30;
               case 18 -> 9;
               case 19 -> 63;
               case 20 -> 23;
               case 21 -> 41;
               case 22 -> 40;
               case 23 -> 11;
               case 24 -> 4;
               case 25 -> 18;
               case 26 -> 25;
               case 27 -> 20;
               case 28 -> 60;
               case 29 -> 53;
               case 30 -> 50;
               case 31 -> 55;
               case 32 -> 5;
               case 33 -> 59;
               case 34 -> 8;
               case 35 -> 3;
               case 36 -> 56;
               case 37 -> 6;
               case 38 -> 48;
               case 39 -> 44;
               case 40 -> 21;
               case 41 -> 32;
               case 42 -> 39;
               case 43 -> 34;
               case 44 -> 51;
               case 45 -> 27;
               case 46 -> 10;
               case 47 -> 43;
               case 48 -> 52;
               case 49 -> 26;
               case 50 -> 54;
               case 51 -> 31;
               case 52 -> 2;
               case 53 -> 49;
               case 54 -> 47;
               case 55 -> 37;
               case 56 -> 0;
               case 57 -> 29;
               case 58 -> 19;
               case 59 -> 14;
               case 60 -> 22;
               case 61 -> 42;
               case 62 -> 13;
               default -> 16;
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

            c[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      b[0] = " \u0010u\n\u0012'<\nwV\b3,\t<G\f;*\ff\n\t??\u000e<V\u0005<+\u0007`\nĿ";
      b[1] = float.class;
      c[1] = "java/lang/Float";
      b[2] = "\u0012\b!tU;\u001b\u0006\"=\u00166\u001d\u00066?\u000b0_\u00059<^1\u0003\u0014b\tL0@S|\u0018M=\u001d\u0003)(";
      b[3] = "<9BHRc?7\u001ak\u0005y3\u001aAO\u001ah$";
      b[4] = "ddR\u0002e>okCM\u00040d`G\u0017";
      b[5] = "M`\u0013; 6[=[[\u03a2\u000e\u0010:\\c,cOd\u0003#";
      b[6] = "5MS|.1aR\u0000:\\wqW0*75\f\u0012Sxd~aM\r'$\u000f5\u0016Q\u007f-bjH\u000e?\\6j\u0016U5bbuE\u0013G";
      b[7] = "0)Np-$d6\u001d6_{o3\u0014\u0001\"tg\"\tKe's-\u0019z-pp!sr9'2=M&&ttO";
      b[8] = "PajL\u001ekF<\",ԭS\r;%\u0014\u0012>RezT";
      b[9] = "z?hFmWlb &Ão'e'\u001ea\u0002x;x^";
      b[10] = ";\t\u0001\u0015\bj-TIuыRfSNM\u0004?9\r\u0011\r";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4]);
            b[var4] = var5;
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = c[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               b[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     b[var4] = var13;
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
               var12 = b(345088444349567L, 0L);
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = c[var4];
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
               b[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(345088444349567L, 0L);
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
                     b[var4] = var19;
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
               var23 = b(345088444349567L, 0L);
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
         if (var8 != 224 && var8 != 249 && var8 != 198 && var8 != 'f') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 236) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'I') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 224) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 249) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 198) {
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

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/render/C_01FDDB" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
