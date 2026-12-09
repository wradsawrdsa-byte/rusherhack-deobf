package org.rusherhack.client.impl.render;

import java.awt.image.BufferedImage;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_151;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public record C_258B41() {
   private final double Ƿ;
   private final double o;
   private final int ͺ;
   private final int Ƨ;
   private final double Ǚ;
   private final BufferedImage ɾ;
   private static final long a = C_D10D50.a(4918535742018342952L, -6983381892955798817L, MethodHandles.lookup().lookupClass()).a(207215256557795L);
   private static final Object[] b = new Object[16];
   private static final String[] c = new String[16];

   private boolean Ѳ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/render/C_258B41.a J
      // 03: ldc2_w 35147511588823
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -7606325634970528880
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/render/C_416E32.ѭ ()[Ljava/lang/String;
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnull 44
      // 17: ldc2_w -7606144938297154291
      // 1a: lload 1
      // 1b: pop2
      // 1c: pop2
      // 1d: getfield org/rusherhack/client/impl/render/C_258B41.ɾ Ljava/awt/image/BufferedImage;
      // 20: ifnull a9
      // 23: goto 33
      // 26: ldc2_w -7606512476247385705
      // 29: lload 1
      // 2a: pop2
      // 2b: pop2
      // 2c: checkcast net/minecraft/class_151
      // 2f: invokestatic org/rusherhack/client/impl/render/C_258B41.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 32: athrow
      // 33: aload 0
      // 34: goto 44
      // 37: ldc2_w -7606512476247385705
      // 3a: lload 1
      // 3b: pop2
      // 3c: pop2
      // 3d: checkcast net/minecraft/class_151
      // 40: invokestatic org/rusherhack/client/impl/render/C_258B41.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 43: athrow
      // 44: ldc2_w -7606500889672565984
      // 47: lload 1
      // 48: pop2
      // 49: pop2
      // 4a: getfield org/rusherhack/client/impl/render/C_258B41.ͺ I
      // 4d: aload 3
      // 4e: ifnull ad
      // 51: ifle a9
      // 54: goto 64
      // 57: ldc2_w -7606512476247385705
      // 5a: lload 1
      // 5b: pop2
      // 5c: pop2
      // 5d: checkcast net/minecraft/class_151
      // 60: invokestatic org/rusherhack/client/impl/render/C_258B41.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 63: athrow
      // 64: aload 0
      // 65: ldc2_w -7606246008412617818
      // 68: lload 1
      // 69: pop2
      // 6a: pop2
      // 6b: getfield org/rusherhack/client/impl/render/C_258B41.Ƨ I
      // 6e: aload 3
      // 6f: ifnull ad
      // 72: goto 82
      // 75: ldc2_w -7606512476247385705
      // 78: lload 1
      // 79: pop2
      // 7a: pop2
      // 7b: checkcast net/minecraft/class_151
      // 7e: invokestatic org/rusherhack/client/impl/render/C_258B41.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 81: athrow
      // 82: ifle a9
      // 85: goto 95
      // 88: ldc2_w -7606512476247385705
      // 8b: lload 1
      // 8c: pop2
      // 8d: pop2
      // 8e: checkcast net/minecraft/class_151
      // 91: invokestatic org/rusherhack/client/impl/render/C_258B41.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 94: athrow
      // 95: bipush 5
      // 96: bipush 2
      // 97: ishr
      // 98: dup
      // 99: dup
      // 9a: pop2
      // 9b: ireturn
      // 9c: ldc2_w -7606512476247385705
      // 9f: lload 1
      // a0: pop2
      // a1: pop2
      // a2: checkcast net/minecraft/class_151
      // a5: invokestatic org/rusherhack/client/impl/render/C_258B41.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // a8: athrow
      // a9: bipush 0
      // aa: bipush 1
      // ab: dup
      // ac: pop2
      // ad: ireturn
   }

   public double ҙ() {
      long var1 = a ^ 14093382642032L;
      long var10001 = 1790094928086968371L;
      return this.Ǚ;
   }

   public BufferedImage Ԇ() {
      long var1 = a ^ 94181220246992L;
      long var10001 = -7748793742467422454L;
      return this.ɾ;
   }

   public int Ϸ() {
      long var1 = a ^ 37383656510620L;
      long var10001 = -1929209177474518803L;
      return this.Ƨ;
   }

   public double Е() {
      long var1 = a ^ 58279335132659L;
      long var10001 = -8334492948269064779L;
      return this.o;
   }

   public double C() {
      long var1 = a ^ 23111181553703L;
      long var10001 = -6809051111030180910L;
      return this.Ƿ;
   }

   public int H() {
      long var1 = a ^ 48127545709681L;
      long var10001 = -1885192335505307514L;
      return this.ͺ;
   }

   private C_258B41(int var1, int var2, double var3, double var5, double var7, BufferedImage var9) {
      this.ͺ = var1;
      this.Ƨ = var2;
      this.o = var3;
      this.Ƿ = var5;
      this.Ǚ = var7;
      this.ɾ = var9;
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
               case 0 -> 35;
               case 1 -> 32;
               case 2 -> 3;
               case 3 -> 18;
               case 4 -> 15;
               case 5 -> 34;
               case 6 -> 9;
               case 7 -> 19;
               case 8 -> 24;
               case 9 -> 54;
               case 10 -> 43;
               case 11 -> 48;
               case 12 -> 17;
               case 13 -> 30;
               case 14 -> 45;
               case 15 -> 31;
               case 16 -> 46;
               case 17 -> 23;
               case 18 -> 5;
               case 19 -> 4;
               case 20 -> 60;
               case 21 -> 14;
               case 22 -> 61;
               case 23 -> 51;
               case 24 -> 10;
               case 25 -> 2;
               case 26 -> 44;
               case 27 -> 62;
               case 28 -> 7;
               case 29 -> 33;
               case 30 -> 6;
               case 31 -> 11;
               case 32 -> 29;
               case 33 -> 0;
               case 34 -> 52;
               case 35 -> 39;
               case 36 -> 37;
               case 37 -> 38;
               case 38 -> 20;
               case 39 -> 27;
               case 40 -> 16;
               case 41 -> 50;
               case 42 -> 12;
               case 43 -> 40;
               case 44 -> 1;
               case 45 -> 55;
               case 46 -> 49;
               case 47 -> 26;
               case 48 -> 58;
               case 49 -> 25;
               case 50 -> 47;
               case 51 -> 36;
               case 52 -> 41;
               case 53 -> 56;
               case 54 -> 53;
               case 55 -> 21;
               case 56 -> 42;
               case 57 -> 8;
               case 58 -> 28;
               case 59 -> 57;
               case 60 -> 22;
               case 61 -> 59;
               case 62 -> 13;
               default -> 63;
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
      b[0] = ">[{z\u0002V\"Ay&\u0018B2B27\u001cJ4Ghz\u0019N!E2&\u0015M5LnzѢ";
      b[1] = double.class;
      c[1] = "java/lang/Double";
      b[2] = int.class;
      c[2] = "java/lang/Integer";
      b[3] = "Pkn`C\u0015M~6h\u0000\u0015]o6C\u0018\u0012\\ojd\t=Wk\u007fd";
      b[4] = "\u0000WN\u0003\\a\u0000WY_Pn\u001a\u001cYAP{\u001dm\u000b\u0018\u0000";
      b[5] = "8Gr\u0019=g$]pE's4^;T#{2[a\u0019&\u007f'Y;E*|3Pg\u0019ɕ";
      b[6] = "S!6\u000e3w&\u0001=\u0001\"8[\u0019.\u0006+q3";
      b[7] = "\u001bKV%\u0013!\u0010DGjr/\u001bOC0";
      b[8] = "d\n\u001f;RGr\u0016U^͂8;\u001cA&JF9ZS ";
      b[9] = "Q+xc\u000bPG72\u0006\u0000/\r53}\u001bS\u0006'&\u007fi\u0015E=2t\u0015\u001eW(0\u0006";
      b[10] = ";[16dI0Fyk\\ц\u0000\u0004<?8\\bT$`d#";
      b[11] = "\u0000\u0017,?!'\u0016\u000bfZƒX\u0016\u001ec:=c\u001a\u0005$";
      b[12] = "\u0006\u0002q\u001aoF\u0010\u001e;\u007fǲ9\u0010\u000b>\u001fs\u0002\u001c\u0010y";
      b[13] = "q@l%J>g\\&@ƇA.V28R?,\u0010 >";
      b[14] = "W\fYc\u0017JA\u0010\u0013\u0006\u00125A\u0005\u0016f\u000b\u000eM\u001eQ";
      b[15] = "\u0011QK\u0006[=\u0007M\u0001cɏBMY\u0016\u0013\u00063H^\u0006\u001b";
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
               var12 = b(502500872222332L, 0L);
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
               var23 = b(502500872222332L, 0L);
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
               var23 = b(502500872222332L, 0L);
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
         if (var8 != 216 && var8 != 'n' && var8 != 162 && var8 != 244) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 217) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 165) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 216) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'n') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 162) {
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
         throw new RuntimeException("org/rusherhack/client/impl/render/C_258B41" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
