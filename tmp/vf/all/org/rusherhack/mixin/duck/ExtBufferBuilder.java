package org.rusherhack.mixin.duck;

import com.mojang.blaze3d.vertex.VertexFormatElement;
import com.mojang.blaze3d.vertex.VertexFormatElement.Type;
import com.mojang.blaze3d.vertex.VertexFormatElement.Usage;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_4588;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public interface ExtBufferBuilder extends class_4588 {
   VertexFormatElement OUTLINE_COLOR_VERTEX_ATTRIBUTE_ELEMENT;
   VertexFormatElement RADIUS_VERTEX_ATTRIBUTE_ELEMENT;
   VertexFormatElement DIMENSIONS_VERTEX_ATTRIBUTE_ELEMENT;
   VertexFormatElement LOCAL_COORD_VERTEX_ATTRIBUTE_ELEMENT;
   Object[] a = new Object[10];
   String[] b = new String[10];

   class_4588 rusherhack$setLocalCoord(float var1, float var2);

   static {
      long var0 = C_D10D50.a(7249030327041177531L, -2273233366800556521L, MethodHandles.lookup().lookupClass()).a(58812630217231L) ^ 15062076812421L;
      a();
      boolean var10002 = true;
      int var10001 = 3 >> 2;
      boolean var10003 = true;
      Type var5 = a<"f">(5485095209638865869L, var0);
      Usage var12 = a<"f">(5484850679102129833L, var0);
      int var10006 = 3 >> 1;
      RADIUS_VERTEX_ATTRIBUTE_ELEMENT = a<"Ñ">(60, var10001, var5, var12, 3 >> 1, 5484608727049153278L, var0);
      var10002 = true;
      var10001 = 3 ^ 3;
      var10003 = true;
      Type var7 = a<"f">(5484999397974263806L, var0);
      Usage var14 = a<"f">(5484637664817944105L, var0);
      boolean var19 = true;
      OUTLINE_COLOR_VERTEX_ATTRIBUTE_ELEMENT = a<"Ñ">(61, var10001, var7, var14, 4, 5484608727049153278L, var0);
      var10002 = true;
      var10001 = 3 ^ 3;
      var10003 = true;
      Type var9 = a<"f">(5485095209638865869L, var0);
      Usage var16 = a<"f">(5484850679102129833L, var0);
      var19 = true;
      LOCAL_COORD_VERTEX_ATTRIBUTE_ELEMENT = a<"Ñ">(62, var10001, var9, var16, 2, 5484608727049153278L, var0);
      var10002 = true;
      var10001 = 5 >> 3;
      var10003 = true;
      Type var11 = a<"f">(5485095209638865869L, var0);
      Usage var18 = a<"f">(5484850679102129833L, var0);
      var19 = true;
      DIMENSIONS_VERTEX_ATTRIBUTE_ELEMENT = a<"Ñ">(63, var10001, var11, var18, 2, 5484608727049153278L, var0);
   }

   class_4588 rusherhack$setRadius(float var1);

   class_4588 rusherhack$setDimensions(float var1, float var2);

   class_4588 rusherhack$setOutlineColor(int var1);

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (b[var4] != null) {
         return var4;
      } else {
         Object var5 = a[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 48;
               case 1 -> 54;
               case 2 -> 41;
               case 3 -> 24;
               case 4 -> 21;
               case 5 -> 62;
               case 6 -> 13;
               case 7 -> 5;
               case 8 -> 40;
               case 9 -> 58;
               case 10 -> 22;
               case 11 -> 6;
               case 12 -> 50;
               case 13 -> 31;
               case 14 -> 10;
               case 15 -> 11;
               case 16 -> 3;
               case 17 -> 49;
               case 18 -> 14;
               case 19 -> 39;
               case 20 -> 17;
               case 21 -> 26;
               case 22 -> 7;
               case 23 -> 60;
               case 24 -> 29;
               case 25 -> 30;
               case 26 -> 1;
               case 27 -> 4;
               case 28 -> 33;
               case 29 -> 46;
               case 30 -> 35;
               case 31 -> 42;
               case 32 -> 16;
               case 33 -> 56;
               case 34 -> 8;
               case 35 -> 32;
               case 36 -> 61;
               case 37 -> 0;
               case 38 -> 43;
               case 39 -> 2;
               case 40 -> 47;
               case 41 -> 44;
               case 42 -> 59;
               case 43 -> 9;
               case 44 -> 53;
               case 45 -> 51;
               case 46 -> 55;
               case 47 -> 18;
               case 48 -> 23;
               case 49 -> 19;
               case 50 -> 28;
               case 51 -> 27;
               case 52 -> 37;
               case 53 -> 25;
               case 54 -> 20;
               case 55 -> 52;
               case 56 -> 63;
               case 57 -> 57;
               case 58 -> 12;
               case 59 -> 45;
               case 60 -> 15;
               case 61 -> 38;
               case 62 -> 34;
               default -> 36;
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

            b[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      a[0] = ")T#\np$ Z C3)&Z4A./dM+Vi.2\u0015\u0018Ao?/C\bKo&+O\u000bHx&/U:\u0000H8+\\+";
      a[1] = "\u001aN\u000e0}\u0013\u0013@\ry>\u001e\u0015@\u0019{#\u0018WW\u0006ld\u0019\u0001\u000f5{b\b\u001cY%qb\u0011\u0018U&ru\u0011\u001cO\u0017:D\u0005\tD";
      a[2] = "\u001a-\u0017bs\u0015\u0013#\u0014+0\u0018\u0015#\u0000)-\u001eW4\u001f>j\u001f\u0001l,)l\u000e\u001c:<#l\u0017\u00186? {\u0017\u001c,\u000e";
      a[3] = int.class;
      b[3] = "java/lang/Integer";
      a[4] = "\\hFY\\+WgW\u0016=%\\lSL";
      a[5] = "!JH\u001cmV3\u001c\u0007mIj\u00047-,M'!JH\u001cmV3\u001c\u0007";
      a[6] = "\u0014LXxqc\u0015\u001cK\u001c^W\"ly\u001caz\u0018ADl`*\u000b";
      a[7] = "\u0003\u00026w1Z\u0002R%\u0013\r`#7\u0006\u0013!C\u000f\u000f*c \u0013\u001c";
      a[8] = "g\bD#DPu^\u000bRdf@\u007f!RL\u0011;I\u0010#^Gt";
      a[9] = "\u001c\u0004=-H\u0005\u001aH/}+EH\u001a$fWR_u\u007fpHSX\u000b.~\u0016P%O(~GB[\u001e& D?T\u001c8yJOUL+\u001dH\u000f\u001a\u0004.lZYUu\u007fpHSX\u000b.~\u0016P%L4e\u001b\\\u001fJxwK?";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = a[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(b[var4]);
            a[var4] = var5;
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
      Object var5 = a[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = b[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               a[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     a[var4] = var13;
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
               var12 = b(297358186513759L, 0L);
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
      Object var5 = a[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = b[var4];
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
               a[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(297358186513759L, 0L);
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
                     a[var4] = var19;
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
               var23 = b(297358186513759L, 0L);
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
         if (var8 != 'y' && var8 != 224 && var8 != 'f' && var8 != 205) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 239) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 209) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'y') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 224) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'f') {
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
         throw new RuntimeException("org/rusherhack/mixin/duck/ExtBufferBuilder" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
