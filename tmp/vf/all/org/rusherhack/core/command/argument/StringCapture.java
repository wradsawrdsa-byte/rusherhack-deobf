package org.rusherhack.core.command.argument;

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
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public record StringCapture() {
   private final String w;
   private static Setting[] Ћ;
   private static final long a = C_D10D50.a(-2012375149310745388L, -2146005695195683425L, MethodHandles.lookup().lookupClass()).a(148101989210628L);
   private static final Object[] b = new Object[19];
   private static final String[] c = new String[19];

   public StringCapture(String var1) {
      long var2 = a ^ 15433743516096L;
      long var10000 = -1980679738697324016L;
      Setting[] var4 = ǵ();
      super();
      this.w = var1;
      if (var4 == null) {
         label18: {
            try {
               var10000 = -1980455104157607348L;
               if (Setting.ϓ()) {
                  var10 = false;
                  break label18;
               }
            } catch (class_151 var5) {
               long var10001 = -1980367454822160324L;
               throw a(var5);
            }

            var10 = true;
         }

         long var11 = -1980463157548122197L;
         Setting.Ǭ(var10);
      }
   }

   public static String $(String param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/core/command/argument/StringCapture.a J
      // 03: ldc2_w 120474554839032
      // 06: lxor
      // 07: lstore 1
      // 08: aload 0
      // 09: astore 5
      // 0b: bipush 5
      // 0c: bipush 4
      // 0d: ishl
      // 0e: bipush 3
      // 0f: bipush 5
      // 10: ixor
      // 11: bipush 3
      // 12: bipush 1
      // 13: ishr
      // 14: ishl
      // 15: ixor
      // 16: bipush 4
      // 17: dup
      // 18: ishl
      // 19: bipush 3
      // 1a: bipush 2
      // 1b: ishl
      // 1c: bipush 3
      // 1d: ixor
      // 1e: ixor
      // 1f: bipush 4
      // 20: dup
      // 21: ishl
      // 22: bipush 3
      // 23: bipush 2
      // 24: ishl
      // 25: bipush 3
      // 26: ixor
      // 27: ixor
      // 28: aload 5
      // 2a: checkcast java/lang/String
      // 2d: dup
      // 2e: astore 5
      // 30: ldc2_w -8449907702597626666
      // 33: lload 1
      // 34: pop2
      // 35: pop2
      // 36: invokevirtual java/lang/String.length ()I
      // 39: dup
      // 3a: newarray 5
      // 3c: bipush 1
      // 3d: dup
      // 3e: pop2
      // 3f: swap
      // 40: bipush 2
      // 41: bipush 3
      // 42: ixor
      // 43: isub
      // 44: dup_x2
      // 45: istore 0
      // 46: astore 3
      // 47: istore 6
      // 49: dup_x2
      // 4a: pop
      // 4b: istore 4
      // 4d: pop
      // 4e: iflt a2
      // 51: aload 3
      // 52: aload 5
      // 54: iload 0
      // 55: dup_x1
      // 56: ldc2_w -8450146073919784684
      // 59: lload 1
      // 5a: pop2
      // 5b: pop2
      // 5c: invokevirtual java/lang/String.charAt (I)C
      // 5f: iinc 0 -1
      // 62: iload 4
      // 64: ixor
      // 65: i2c
      // 66: castore
      // 67: iload 0
      // 68: iflt a2
      // 6b: goto 7b
      // 6e: ldc2_w -8449824024798444028
      // 71: lload 1
      // 72: pop2
      // 73: pop2
      // 74: checkcast net/minecraft/class_151
      // 77: invokestatic org/rusherhack/core/command/argument/StringCapture.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 7a: athrow
      // 7b: aload 3
      // 7c: aload 5
      // 7e: iload 0
      // 7f: iinc 0 -1
      // 82: dup_x1
      // 83: ldc2_w -8450146073919784684
      // 86: lload 1
      // 87: pop2
      // 88: pop2
      // 89: invokevirtual java/lang/String.charAt (I)C
      // 8c: iload 6
      // 8e: ixor
      // 8f: i2c
      // 90: castore
      // 91: iload 0
      // 92: goto 4e
      // 95: ldc2_w -8449824024798444028
      // 98: lload 1
      // 99: pop2
      // 9a: pop2
      // 9b: checkcast net/minecraft/class_151
      // 9e: invokestatic org/rusherhack/core/command/argument/StringCapture.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // a1: athrow
      // a2: new java/lang/String
      // a5: dup
      // a6: aload 3
      // a7: invokespecial java/lang/String.<init> ([C)V
      // aa: areturn
   }

   public String string() {
      long var1 = a ^ 91211191752879L;
      long var10001 = 4461904646380998686L;
      return this.w;
   }

   public static void ӹ(Setting[] var0) {
      Ћ = var0;
   }

   public static Setting[] ǵ() {
      return Ћ;
   }

   static {
      long var0 = a ^ 42579340051676L;
      a();
      long var10000 = 7034375181222899468L;
      if (ǵ() == null) {
         a<"D">(new Setting[1], 7034316666311741725L, var0);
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
               case 0 -> 30;
               case 1 -> 34;
               case 2 -> 1;
               case 3 -> 18;
               case 4 -> 14;
               case 5 -> 59;
               case 6 -> 9;
               case 7 -> 31;
               case 8 -> 27;
               case 9 -> 22;
               case 10 -> 52;
               case 11 -> 61;
               case 12 -> 7;
               case 13 -> 60;
               case 14 -> 5;
               case 15 -> 16;
               case 16 -> 62;
               case 17 -> 25;
               case 18 -> 23;
               case 19 -> 11;
               case 20 -> 58;
               case 21 -> 43;
               case 22 -> 32;
               case 23 -> 8;
               case 24 -> 26;
               case 25 -> 57;
               case 26 -> 38;
               case 27 -> 35;
               case 28 -> 41;
               case 29 -> 20;
               case 30 -> 10;
               case 31 -> 3;
               case 32 -> 45;
               case 33 -> 28;
               case 34 -> 0;
               case 35 -> 4;
               case 36 -> 17;
               case 37 -> 21;
               case 38 -> 29;
               case 39 -> 19;
               case 40 -> 39;
               case 41 -> 56;
               case 42 -> 15;
               case 43 -> 46;
               case 44 -> 33;
               case 45 -> 49;
               case 46 -> 6;
               case 47 -> 53;
               case 48 -> 13;
               case 49 -> 51;
               case 50 -> 44;
               case 51 -> 63;
               case 52 -> 54;
               case 53 -> 50;
               case 54 -> 36;
               case 55 -> 12;
               case 56 -> 42;
               case 57 -> 47;
               case 58 -> 48;
               case 59 -> 37;
               case 60 -> 2;
               case 61 -> 40;
               case 62 -> 24;
               default -> 55;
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
      b[0] = "Yw\u0012$\u0016SEm\u0010x\fGUn[i\u000bTS+\u0016e\tKWk\u0011$\u0005TQp\u0018o\nR\u0018V\u0001x\rHQF\u0014z\u0010SD`";
      b[1] = ":R97\u0001\u0016\u0013k%-\u0003J\t\u007f5.H[\u000el3k\u0015]\u0015j?+\u0001\u00162{\"1\u000fV\u0006%";
      b[2] = "}j4F \u0017TS(\\\"KNG8_iZIT>\u001a4\\RR2Z \u0017uC/@.WA\u001d";
      b[3] = void.class;
      c[3] = "java/lang/Void";
      b[4] = "\u0013\u0014LmA!\u000f\u000eN1[5\u001f\r\u0005 \\&\u0019HX&G \u0015\bLm`1\b\u0012B-T";
      b[5] = boolean.class;
      c[5] = "java/lang/Boolean";
      b[6] = "\n\u0007\u0003,4\u0013\n\u0007\u0014p8\u001c\u0010L\u0014n8\t\u0017=F7h";
      b[7] = "T\u0011*C\u001b\u0006_\u001e;\ff\u001eL\u00192E";
      b[8] = int.class;
      c[8] = "java/lang/Integer";
      b[9] = char.class;
      c[9] = "java/lang/Character";
      b[10] = "u\nF\u0005]\t~\u0005WJ<\u0007u\u000eS\u0010";
      b[11] = "\u00166Iz[2G+NEӀQN)K!\u000f-\u001a7\u0017x1k\u00148\u001a)W?\u0006,\u0015E";
      b[12] = "Y\u00037i\u001d\u0019\b\u001e0VƊz\u0001\u001c52I\u0006U\u0002ikw";
      b[13] = "}\u0015i\b)f*X?\u0006Oo A.\"3\u0004~\u0014-\t3a|Dl\u0014O:%F-\u0005>}%F3k";
      b[14] = "\u0017P>\u007fu'@\u001dhq\u0013!G\u000bl`sE\u0014Qz~o \u0016\u0001;c\u0013";
      b[15] = "\u001c-\u0006lD[Z\u007f\\n\u007fƀ'/F=\u001f\u0000\u0018.Z!Bd\u001dwT8\u0013\u0002Ie@7\u007f";
      b[16] = "+\u001f/Nr'mMuLIσ\u0010\u001do\u001f)|/\u001cs\u0003t\u0018";
      b[17] = "\u007fROG\u0002h.OHx\u0001\u000b\"WND\u000e6!N\u0006\u0007h7x\bK\u001eU4a@\bx";
      b[18] = "u\u0015%CH+$\b\"|]H)K \u001fD*~\u0006v\u0011";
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
               var12 = b(754718561570963L, 0L);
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
               var23 = b(754718561570963L, 0L);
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
               var23 = b(754718561570963L, 0L);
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
         if (var8 != '$' && var8 != 212 && var8 != 235 && var8 != 225) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'd') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'D') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == '$') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 212) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 235) {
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
         throw new RuntimeException("org/rusherhack/core/command/argument/StringCapture" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
