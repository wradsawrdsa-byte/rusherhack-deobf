package org.rusherhack.client;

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
import org.rusherhack.net.fabricmc.mapping.reader.v2.MappingGetter;
import org.rusherhack.net.fabricmc.mapping.reader.v2.TinyVisitor;

public final class C_B1DB53 implements TinyVisitor {
   private static boolean Ʃ;
   private static final long a = C_D10D50.a(-8544072921339171889L, 8838212266346981571L, MethodHandles.lookup().lookupClass()).a(257568926885431L);
   private static final Object[] b = new Object[21];
   private static final String[] c = new String[21];

   @Override
   public void pushField(MappingGetter var1, String var2) {
      long var3 = a ^ 139873818138354L;
      int var10002 = 3 & 4;
      boolean var10004 = true;
      long var10003 = 7552601093370225412L;
      String var5 = var1.get(var10002);
      int var10001 = 4 ^ 5;
      int var8 = 4 ^ 5;
      long var7 = 7552601093370225412L;
      var2 = var1.get(var10001);
      long var10000 = 7554371052767515754L;
      var10003 = 7552828037295800970L;
      C_A23D59.ů.put(var5, var2);
   }

   @Override
   public void pushMethod(MappingGetter var1, String var2) {
      long var3 = a ^ 67671711861348L;
      int var10002 = 5 >> 3;
      boolean var10004 = true;
      long var10003 = -844855839068405870L;
      String var5 = var1.get(var10002);
      int var10001 = 5 >> 2;
      int var8 = 5 >> 2;
      long var7 = -844855839068405870L;
      var2 = var1.get(var10001);
      long var10000 = -846575318708835353L;
      var10003 = -844623187134767588L;
      C_A23D59.Ġ.put(var5, var2);
   }

   @Override
   public void pushClass(MappingGetter param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/C_B1DB53.a J
      // 03: ldc2_w 101007080623190
      // 06: lxor
      // 07: lstore 2
      // 08: aload 0
      // 09: aload 1
      // 0a: astore 0
      // 0b: astore 1
      // 0c: ldc2_w 3635984004017128050
      // 0f: lload 2
      // 10: pop2
      // 11: pop2
      // 12: invokestatic org/rusherhack/client/C_B1DB53.ɺ ()Z
      // 15: aload 0
      // 16: dup
      // 17: bipush 3
      // 18: bipush 4
      // 19: iand
      // 1a: bipush 1
      // 1b: dup
      // 1c: pop2
      // 1d: ldc2_w 3635564088254822816
      // 20: lload 2
      // 21: pop2
      // 22: pop2
      // 23: invokeinterface org/rusherhack/net/fabricmc/mapping/reader/v2/MappingGetter.get (I)Ljava/lang/String; 2
      // 28: astore 0
      // 29: bipush 5
      // 2a: bipush 2
      // 2b: ishr
      // 2c: dup
      // 2d: dup
      // 2e: pop2
      // 2f: ldc2_w 3635564088254822816
      // 32: lload 2
      // 33: pop2
      // 34: pop2
      // 35: invokeinterface org/rusherhack/net/fabricmc/mapping/reader/v2/MappingGetter.get (I)Ljava/lang/String; 2
      // 3a: astore 5
      // 3c: istore 4
      // 3e: ldc2_w 3635930208339859666
      // 41: lload 2
      // 42: pop2
      // 43: pop2
      // 44: getstatic org/rusherhack/client/C_A23D59.ė Ljava/util/Map;
      // 47: aload 0
      // 48: aload 5
      // 4a: ldc2_w 3635862844034504750
      // 4d: lload 2
      // 4e: pop2
      // 4f: pop2
      // 50: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 55: pop
      // 56: ldc2_w 3635472481337065209
      // 59: lload 2
      // 5a: pop2
      // 5b: pop2
      // 5c: invokestatic org/rusherhack/core/setting/Setting.ԉ ()Z
      // 5f: ifeq 92
      // 62: iload 4
      // 64: ifeq 88
      // 67: goto 77
      // 6a: ldc2_w 3635200301646799330
      // 6d: lload 2
      // 6e: pop2
      // 6f: pop2
      // 70: checkcast net/minecraft/class_151
      // 73: invokestatic org/rusherhack/client/C_B1DB53.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 76: athrow
      // 77: bipush 0
      // 78: goto 89
      // 7b: ldc2_w 3635200301646799330
      // 7e: lload 2
      // 7f: pop2
      // 80: pop2
      // 81: checkcast net/minecraft/class_151
      // 84: invokestatic org/rusherhack/client/C_B1DB53.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 87: athrow
      // 88: bipush 1
      // 89: ldc2_w 3635092902261152702
      // 8c: lload 2
      // 8d: pop2
      // 8e: pop2
      // 8f: invokestatic org/rusherhack/client/C_B1DB53.Տ (Z)V
      // 92: return
   }

   public static void Տ(boolean var0) {
      Ʃ = var0;
   }

   public static boolean ɺ() {
      return Ʃ;
   }

   public static boolean ŵ() {
      boolean var0 = ɺ();

      try {
         return !var0;
      } catch (class_151 var1) {
         throw a(var1);
      }
   }

   static {
      long var0 = a ^ 13788883467666L;
      a();
      long var10000 = 266168381643432303L;
      if (!ŵ()) {
         long var10001 = 267444022366759546L;
         Տ(true);
      }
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
               case 0 -> 42;
               case 1 -> 55;
               case 2 -> 28;
               case 3 -> 0;
               case 4 -> 30;
               case 5 -> 11;
               case 6 -> 32;
               case 7 -> 40;
               case 8 -> 4;
               case 9 -> 31;
               case 10 -> 52;
               case 11 -> 49;
               case 12 -> 37;
               case 13 -> 34;
               case 14 -> 58;
               case 15 -> 27;
               case 16 -> 60;
               case 17 -> 59;
               case 18 -> 15;
               case 19 -> 61;
               case 20 -> 23;
               case 21 -> 1;
               case 22 -> 38;
               case 23 -> 24;
               case 24 -> 8;
               case 25 -> 25;
               case 26 -> 21;
               case 27 -> 16;
               case 28 -> 13;
               case 29 -> 6;
               case 30 -> 3;
               case 31 -> 18;
               case 32 -> 46;
               case 33 -> 7;
               case 34 -> 48;
               case 35 -> 19;
               case 36 -> 63;
               case 37 -> 17;
               case 38 -> 45;
               case 39 -> 41;
               case 40 -> 33;
               case 41 -> 10;
               case 42 -> 5;
               case 43 -> 9;
               case 44 -> 44;
               case 45 -> 43;
               case 46 -> 20;
               case 47 -> 29;
               case 48 -> 35;
               case 49 -> 22;
               case 50 -> 54;
               case 51 -> 39;
               case 52 -> 47;
               case 53 -> 62;
               case 54 -> 53;
               case 55 -> 36;
               case 56 -> 50;
               case 57 -> 57;
               case 58 -> 14;
               case 59 -> 12;
               case 60 -> 2;
               case 61 -> 51;
               case 62 -> 26;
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
      b[0] = "\u0006\u0010\rmj6\u0018\u0018\u0017\"\t\"\u001c";
      b[1] = "B\u0014=P\u0001\u0018I\u001b,\u001f`\u0016B\u0010(E";
      b[2] = "\u0012\u001cp@so\u000e\u0006r\u001ci{\u001e\u00059\u0000dnS\bv\fss\u001e\u0003t@l{\r\u001e~\u0000f4\u000f\u000bv\ndhS\u0018%@L{\r\u001e~\u0000f]\u0018\u001ac\u000bs";
      b[3] = int.class;
      c[3] = "java/lang/Integer";
      b[4] = ":b*\u000b\\X1m;D!@\"j2\r";
      b[5] = "\\A4\u0001$X@[6]>LPX}L:DV]'\u0001ž";
      b[6] = "Gi\u0012\u000b\u001d\u0011[s\u0010W\u0007\u0005Kp[F\u0000\u0016M5\u0006@\u001b\u0010Au\u0012\u000b<\u0001\\o\u001cK\b";
      b[7] = boolean.class;
      c[7] = "java/lang/Boolean";
      b[8] = "EjMd}TYpO8g@Is\u0004)cHOv^dǐ";
      b[9] = "^qVx4y^qA$8vD:A:8cCK\u0013ch";
      b[10] = void.class;
      c[10] = "java/lang/Void";
      b[11] = "S\u001fT\u0014{N\n_U\u0010\u0003ճoX\u001aU<\r\t\u001a\u0002\u001cqr";
      b[12] = "rQ;(.l+\u0014$,\u0017ĤN\r+)mw\u007f\u00000'";
      b[13] = "0%hXNH1\"uZ4շ\rzu]\u000bOk8m\u0014F02+v^O]l4:K4";
      b[14] = ">>*^zyg{5ZCž\u0002b:_9b3o!Q";
      b[15] = "qnIAWapiTC-pL3DYLt!n\u0016\u0003C\u0019rcN\\@t/1\u0014S-";
      b[16] = "|-\u007f)'fq6qS$*`Lx95&z.|9$l\u001cu+:-1~q++gW%&(\":5!&9h\\";
      b[17] = "\u0000I\u0017tw|Y\f\bpNă<\u0015\u0007u4g\r\u0018\u001c{";
      b[18] = "$PIQ1\u0016%WTSKȜ\u0019\u000fTTt\u0011\u007fML\u001d9n";
      b[19] = "=8fvE<<?{t?Ĺ\u0000g{s\u0000;f%c:MD";
      b[20] = "yWD}\u0004@qTHstQ-E%xD]<\u0005F;\u001d\u000109\u001f>E\\{_\u00182\u0006O@";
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
               var12 = b(133451240774007L, 0L);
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
               var23 = b(133451240774007L, 0L);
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
               var23 = b(133451240774007L, 0L);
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
         if (var8 != 162 && var8 != 'p' && var8 != 232 && var8 != 253) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 245) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'N') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 162) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'p') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 232) {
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
         throw new RuntimeException("org/rusherhack/client/C_B1DB53" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
