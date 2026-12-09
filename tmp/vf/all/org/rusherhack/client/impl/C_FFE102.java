package org.rusherhack.client.impl;

import com.google.gson.annotations.SerializedName;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_151;
import org.rusherhack.local.LocalAccess;

public class C_FFE102 {
   @SerializedName("error")
   public String â;
   @SerializedName("error_description")
   public String Ѵ;
   private static final long a = C_D10D50.a(-4234062980622502065L, 7212069836564069802L, MethodHandles.lookup().lookupClass()).a(210294093813759L);
   private static final Object[] b = new Object[11];
   private static final String[] c = new String[11];

   public boolean ĝ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_FFE102.a J
      // 03: ldc2_w 79039317642734
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 4629021626552981951
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_E50EBB.Ѐ ()Z
      // 11: istore 3
      // 12: aload 0
      // 13: ldc2_w 4629078578600303471
      // 16: lload 1
      // 17: pop2
      // 18: pop2
      // 19: getfield org/rusherhack/client/impl/C_FFE102.â Ljava/lang/String;
      // 1c: ldc2_w 4629147282714036439
      // 1f: lload 1
      // 20: pop2
      // 21: pop2
      // 22: invokevirtual java/lang/String.isEmpty ()Z
      // 25: iload 3
      // 26: ifeq 54
      // 29: ifne 50
      // 2c: goto 3c
      // 2f: ldc2_w 4629281632161124545
      // 32: lload 1
      // 33: pop2
      // 34: pop2
      // 35: checkcast net/minecraft/class_151
      // 38: invokestatic org/rusherhack/client/impl/C_FFE102.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3b: athrow
      // 3c: bipush 4
      // 3d: bipush 5
      // 3e: ixor
      // 3f: dup
      // 40: dup
      // 41: pop2
      // 42: ireturn
      // 43: ldc2_w 4629281632161124545
      // 46: lload 1
      // 47: pop2
      // 48: pop2
      // 49: checkcast net/minecraft/class_151
      // 4c: invokestatic org/rusherhack/client/impl/C_FFE102.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4f: athrow
      // 50: bipush 0
      // 51: bipush 1
      // 52: dup
      // 53: pop2
      // 54: ireturn
   }

   public C_FFE102() {
      long var1 = a ^ 96770638278666L;
      super();
      long var10004 = 4456828125394773643L;
      this.â = "";
      long var10002 = 4456949084343658620L;
      this.Ѵ = "";
   }

   static {
      a();
   }

   private static class_151 a(class_151 var0) {
      return var0;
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
               case 0 -> 11;
               case 1 -> 44;
               case 2 -> 47;
               case 3 -> 5;
               case 4 -> 33;
               case 5 -> 24;
               case 6 -> 30;
               case 7 -> 38;
               case 8 -> 0;
               case 9 -> 40;
               case 10 -> 3;
               case 11 -> 6;
               case 12 -> 9;
               case 13 -> 50;
               case 14 -> 55;
               case 15 -> 46;
               case 16 -> 4;
               case 17 -> 17;
               case 18 -> 62;
               case 19 -> 43;
               case 20 -> 23;
               case 21 -> 19;
               case 22 -> 7;
               case 23 -> 26;
               case 24 -> 37;
               case 25 -> 2;
               case 26 -> 63;
               case 27 -> 29;
               case 28 -> 32;
               case 29 -> 41;
               case 30 -> 18;
               case 31 -> 61;
               case 32 -> 16;
               case 33 -> 34;
               case 34 -> 57;
               case 35 -> 12;
               case 36 -> 13;
               case 37 -> 14;
               case 38 -> 59;
               case 39 -> 49;
               case 40 -> 35;
               case 41 -> 21;
               case 42 -> 42;
               case 43 -> 8;
               case 44 -> 10;
               case 45 -> 48;
               case 46 -> 27;
               case 47 -> 51;
               case 48 -> 36;
               case 49 -> 15;
               case 50 -> 25;
               case 51 -> 53;
               case 52 -> 52;
               case 53 -> 20;
               case 54 -> 1;
               case 55 -> 22;
               case 56 -> 45;
               case 57 -> 39;
               case 58 -> 54;
               case 59 -> 28;
               case 60 -> 58;
               case 61 -> 60;
               case 62 -> 31;
               default -> 56;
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
      b[0] = "a>0C'>}$2\u001f=*m'y\u000e9\"k\"#C<&~ y\u0099";
      b[1] = "o|J\u001dM\u0003ds[R0\u001bwtR\u001b";
      b[2] = "\u007fMlh\\\"\u007fM{4P-e\u0006{*P8bw)s\u0000";
      b[3] = "~x.-4Sbb,q.Grag`*Otd=-/Kafgh";
      b[4] = boolean.class;
      c[4] = "java/lang/Boolean";
      b[5] = "8@_Bd\u001f3ON\r\u0005\u00118DJW";
      b[6] = "\u0003ek\u001e\u0016\u0003Hex\u0010.Ѷ94z@L\u0000Zlc\u000bA~";
      b[7] = "\u0007~\u001f<e)^+K[ã\u0016^-\u00135ov\u0000}M$";
      b[8] = "C2R<b\u000e\u001db\f-\u0004\u000f\u0001AV*x\u001fz6Ohf\u0010\u0019nV#kn";
      b[9] = "5\u001fXE@*lJ\f\"ѐ\u0015lLTLJu2\u001c\n]";
      b[10] = "\u000fy#\r\u001blV,wj\u001eSVl+S\fb\u001fy(\u0015wj\u0017qw\u0011F#\u0002r1j";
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
               var12 = b(404052954330000L, 0L);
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
               var23 = b(404052954330000L, 0L);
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
               var23 = b(404052954330000L, 0L);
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
         if (var8 != 246 && var8 != 193 && var8 != 225 && var8 != 224) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'h') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'Q') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 246) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 193) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 225) {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_FFE102" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
