package org.rusherhack.client.api.ui.window;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_151;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public abstract class WindowViewHandlerBase {
   public final WindowHandlerBase windowHandler;
   private static String Û;
   private static final long a = C_D10D50.a(789767324730938969L, 8482910890576355434L, MethodHandles.lookup().lookupClass()).a(19632952558693L);
   private static final Object[] c = new Object[28];
   private static final String[] d = new String[28];

   public static String $(String param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/ui/window/WindowViewHandlerBase.a J
      // 03: ldc2_w 80359735945643
      // 06: lxor
      // 07: lstore 1
      // 08: aload 0
      // 09: astore 5
      // 0b: bipush 3
      // 0c: bipush 5
      // 0d: ixor
      // 0e: bipush 4
      // 0f: ishl
      // 10: bipush 2
      // 11: dup
      // 12: ishl
      // 13: bipush 4
      // 14: bipush 5
      // 15: ixor
      // 16: ixor
      // 17: ixor
      // 18: bipush 5
      // 19: bipush 4
      // 1a: ishl
      // 1b: bipush 3
      // 1c: bipush 3
      // 1d: bipush 5
      // 1e: iand
      // 1f: ishl
      // 20: ixor
      // 21: bipush 3
      // 22: dup
      // 23: ishl
      // 24: bipush 3
      // 25: bipush 1
      // 26: ishr
      // 27: ixor
      // 28: aload 5
      // 2a: checkcast java/lang/String
      // 2d: dup
      // 2e: astore 5
      // 30: ldc2_w -7297034786580716781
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
      // 40: bipush 5
      // 41: bipush 2
      // 42: ishr
      // 43: isub
      // 44: dup_x2
      // 45: istore 0
      // 46: astore 3
      // 47: istore 6
      // 49: dup_x2
      // 4a: pop2
      // 4b: istore 4
      // 4d: iflt a1
      // 50: aload 3
      // 51: aload 5
      // 53: iload 0
      // 54: dup_x1
      // 55: ldc2_w -7296501525867616411
      // 58: lload 1
      // 59: pop2
      // 5a: pop2
      // 5b: invokevirtual java/lang/String.charAt (I)C
      // 5e: iinc 0 -1
      // 61: iload 4
      // 63: ixor
      // 64: i2c
      // 65: castore
      // 66: iload 0
      // 67: iflt a1
      // 6a: goto 7a
      // 6d: ldc2_w -7297498682753492837
      // 70: lload 1
      // 71: pop2
      // 72: pop2
      // 73: checkcast net/minecraft/class_151
      // 76: invokestatic org/rusherhack/client/api/ui/window/WindowViewHandlerBase.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 79: athrow
      // 7a: aload 3
      // 7b: aload 5
      // 7d: iload 0
      // 7e: iinc 0 -1
      // 81: dup_x1
      // 82: ldc2_w -7296501525867616411
      // 85: lload 1
      // 86: pop2
      // 87: pop2
      // 88: invokevirtual java/lang/String.charAt (I)C
      // 8b: iload 6
      // 8d: ixor
      // 8e: i2c
      // 8f: castore
      // 90: iload 0
      // 91: goto 4d
      // 94: ldc2_w -7297498682753492837
      // 97: lload 1
      // 98: pop2
      // 99: pop2
      // 9a: checkcast net/minecraft/class_151
      // 9d: invokestatic org/rusherhack/client/api/ui/window/WindowViewHandlerBase.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // a0: athrow
      // a1: new java/lang/String
      // a4: dup
      // a5: aload 3
      // a6: invokespecial java/lang/String.<init> ([C)V
      // a9: areturn
   }

   public boolean handleViewMouseClicked(WindowView param1, double param2, double param4, int param6) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/ui/window/WindowViewHandlerBase.a J
      // 03: ldc2_w 120924708620946
      // 06: lxor
      // 07: lstore 7
      // 09: aload 0
      // 0a: astore 11
      // 0c: ldc2_w 4143601643180572983
      // 0f: lload 7
      // 11: invokedynamic H (JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/ui/window/WindowViewHandlerBase.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16: bipush 2
      // 17: bipush 5
      // 18: iand
      // 19: bipush 1
      // 1a: dup
      // 1b: pop2
      // 1c: istore 10
      // 1e: astore 9
      // 20: aload 1
      // 21: ldc2_w 4144126959776891657
      // 24: lload 7
      // 26: invokedynamic ü (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/api/ui/window/WindowViewHandlerBase.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: ldc2_w 4143727829547003006
      // 2e: lload 7
      // 30: invokedynamic ü (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=org/rusherhack/client/api/ui/window/WindowViewHandlerBase.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35: astore 0
      // 36: aload 0
      // 37: ldc2_w 4143735756365198863
      // 3a: lload 7
      // 3c: invokedynamic ü (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/ui/window/WindowViewHandlerBase.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: ifeq b2
      // 44: aload 0
      // 45: ldc2_w 4144434086626851481
      // 48: lload 7
      // 4a: invokedynamic ü (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/api/ui/window/WindowViewHandlerBase.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: checkcast org/rusherhack/client/api/ui/window/content/WindowContent
      // 52: astore 12
      // 54: aload 11
      // 56: ldc2_w 4143900956023068195
      // 59: lload 7
      // 5b: invokedynamic G (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/ui/window/WindowHandlerBase; bsm=org/rusherhack/client/api/ui/window/WindowViewHandlerBase.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60: ldc2_w 4144354521711099964
      // 63: lload 7
      // 65: invokedynamic ü (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/ui/window/WindowContentHandlerBase; bsm=org/rusherhack/client/api/ui/window/WindowViewHandlerBase.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a: aload 12
      // 6c: dload 2
      // 6d: dload 4
      // 6f: iload 6
      // 71: aload 1
      // 72: ldc2_w 4143972341799141666
      // 75: lload 7
      // 77: invokedynamic ü (Ljava/lang/Object;Ljava/lang/Object;DDILjava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/ui/window/WindowViewHandlerBase.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c: aload 9
      // 7e: ifnull b4
      // 81: aload 9
      // 83: ifnull ab
      // 86: goto 94
      // 89: ldc2_w 4144217038138014626
      // 8c: lload 7
      // 8e: invokedynamic H (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/ui/window/WindowViewHandlerBase.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 93: athrow
      // 94: ifeq 36
      // 97: goto a5
      // 9a: ldc2_w 4144217038138014626
      // 9d: lload 7
      // 9f: invokedynamic H (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/ui/window/WindowViewHandlerBase.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a4: athrow
      // a5: bipush 5
      // a6: bipush 2
      // a7: ishr
      // a8: dup
      // a9: dup
      // aa: pop2
      // ab: istore 10
      // ad: aload 9
      // af: ifnonnull 36
      // b2: iload 10
      // b4: ireturn
   }

   public void handleRenderViewContent(WindowView var1, double var2, double var4) {
      long var6 = a ^ 68834633588982L;
      long var10003 = 6045853471048787184L;
      var1.renderViewContent(var2, var4);
   }

   public WindowViewHandlerBase(WindowHandlerBase var1) {
      this.windowHandler = var1;
   }

   public static void Ъ(String var0) {
      Û = var0;
   }

   public static String y() {
      return Û;
   }

   static {
      long var0 = a ^ 8055704911826L;
      a();
      long var10000 = -8304236301878528905L;
      if (y() == null) {
         long var10001 = -8304191305775388131L;
         Ъ("bcEZpc");
      }
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (d[var4] != null) {
         return var4;
      } else {
         Object var5 = c[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 6;
               case 1 -> 55;
               case 2 -> 53;
               case 3 -> 42;
               case 4 -> 14;
               case 5 -> 5;
               case 6 -> 27;
               case 7 -> 21;
               case 8 -> 17;
               case 9 -> 35;
               case 10 -> 40;
               case 11 -> 62;
               case 12 -> 22;
               case 13 -> 9;
               case 14 -> 19;
               case 15 -> 38;
               case 16 -> 47;
               case 17 -> 33;
               case 18 -> 11;
               case 19 -> 10;
               case 20 -> 24;
               case 21 -> 3;
               case 22 -> 43;
               case 23 -> 25;
               case 24 -> 59;
               case 25 -> 32;
               case 26 -> 15;
               case 27 -> 39;
               case 28 -> 51;
               case 29 -> 31;
               case 30 -> 34;
               case 31 -> 30;
               case 32 -> 4;
               case 33 -> 48;
               case 34 -> 0;
               case 35 -> 61;
               case 36 -> 13;
               case 37 -> 56;
               case 38 -> 16;
               case 39 -> 7;
               case 40 -> 41;
               case 41 -> 12;
               case 42 -> 1;
               case 43 -> 54;
               case 44 -> 44;
               case 45 -> 37;
               case 46 -> 8;
               case 47 -> 60;
               case 48 -> 50;
               case 49 -> 36;
               case 50 -> 2;
               case 51 -> 28;
               case 52 -> 29;
               case 53 -> 52;
               case 54 -> 46;
               case 55 -> 18;
               case 56 -> 23;
               case 57 -> 45;
               case 58 -> 58;
               case 59 -> 26;
               case 60 -> 49;
               case 61 -> 63;
               case 62 -> 20;
               default -> 57;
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

            d[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      c[0] = "T\"\fpN\u001a_-\u001d?3\u0002L*\u0014v";
      c[1] = int.class;
      d[1] = "java/lang/Integer";
      c[2] = char.class;
      d[2] = "java/lang/Character";
      c[3] = "n'\t\"\u001ezr=\u000b~\u0004nb>@o\u0000fd;\u001a\"\r\u007fh{\u001beBxh;\nc\u001b!V<\u0000h\u0003xW<\u000b{$no1\u0002i\u001eM`&\u000b";
      c[4] = "py;%\u000espy,y\u0002|j2,g\u0002imC~>R";
      c[5] = ";>1\u0002IQ%6+M.P4-&\u0017\bV";
      c[6] = "\tkw9&>\u0002dfvG0\tob,";
      c[7] = "\u0002M}I\u0015\b\u001eW\u007f\u0015\u000f\u001c\u000eT4\u0004\u000b\u0014\bQnI\u0006\r\u0004\u0011o\u000eI\n\u0004Q~\b\u0010S:Vt\u0003\b\n%^t\u0003\u000b\u0018\u001f}{\u0014\u0002";
      c[8] = "[@\u0012\u0017T\u0012GZ\u0010KN\u0006WY[ZJ\u000eQ\\\u0001\u0017G\u0017]\u001c\u0000P\b\u0010]\\\u0011VQIc[\u001b]I\u0010w]\u001bMC\t@z\u0014WB\u000bQ@7XU\u0002";
      c[9] = "$@W=o,8ZUau8(Y\u001epq0.\\D=|)\"\u001cEz3.\"\\T|jw(]^gx7?\u001cgzs=$Es|s-.\\D";
      c[10] = double.class;
      d[10] = "java/lang/Double";
      c[11] = "=##T3i!9!\b)}1:j\u0019-u7?0T l;\u007f1\u0013ok;? \u001562$8!\roK;? \u00156J;43";
      c[12] = boolean.class;
      d[12] = "java/lang/Boolean";
      c[13] = "\u0018\u0004$D\u007fI\u0006\f>\u000b\u001dU\u0001\u0011";
      c[14] = void.class;
      d[14] = "java/lang/Void";
      c[15] = ">N;\u0019/T\"\u0017P\r%L9=,f|\u001a)\u0014:\u001a7\u001c-OP_4\u001e9\u0019?])E t";
      c[16] = "!Yeb(\ft\u001b;$Q\f|\u000550+(p\u000e&\u00166\u0010m\u000e?!QIx\u001b)/ \u0004!\u0007?]n\u001fi\u0013+,#Fu\u0005Yl+\u0019x\u0000(e:\u0011{c";
      c[17] = "e\u0002\u0014[sZ>\u0002\u001a\u0003\tC_\u0002\u0012\u000bwU3K\u0001\bv*dPBLvF-CAM\t";
      c[18] = "\u0014)xO\u0010&B#rWwyB>44K{\u0016)'R\f`@3H";
      c[19] = "2\\b\u0013Fe3\u0001=\f7`b\u001f\u0015\bQsb\u0005\"/^ic\u00073\u001572s\u001d3\u0016K`f\u0012'o";
      c[20] = " \f\u001e\u0013/fr\u0019\u0011\u0007Vzt\u0016\f\u001a;_z\r\u001b\u0013\u001d~|\u001b\u0003\u0013:\u001a#\u0014Y\u0007<|~J\f\u0001V%t\b\u0010\f'h-\u0014\u0006~ise\u0000\u0012\u000f$*y\u0016`Gip}\u001a\u001c\fot&pPDj%d\n\u0005\u00064c\u001d@\u001aD,w'\u000e\u001e\u001e-\u001a";
      c[21] = "\u0019saD2}Bso\u001cHrB.bJ7MJ.bI%w#u1\u00114|ItlN+";
      c[22] = "lf\f_4,9$R\u0019M91 {\u0007+*1:L`|421U\u0001)od\"0";
      c[23] = "\u0015U!\u0012X\r\t\fJ\t_\u001a\u0007\u0013*m\u000bC\u0002\u000f \u0011@E\u0006TJ";
      c[24] = "pg?^}7%<iM\u00187=h+Zd1;\u0005jT(-&<<^\"5A";
      c[25] = "\u0011{\u0007&#hJ{\t~Yi+=R$&rZ!\u000bO";
      c[26] = "(\u001a_w4+s\u001aQ/Nѹ\u0012\\\nu11c@S\u001e\u007f!}HSov0uK0";
      c[27] = "X@\u000e\u0001g@\u000eJ\u0004\u0019\u0000\u0019\n\\x\u0017p\u0005c\u0017D@z\u0014YY@\u001a{y";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4]);
            c[var4] = var5;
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = d[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               c[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     c[var4] = var13;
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
               var12 = b(465614749108830L, 0L);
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = d[var4];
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
               c[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(465614749108830L, 0L);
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
                     c[var4] = var19;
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
               var23 = b(465614749108830L, 0L);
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
         if (var8 != 'G' && var8 != 217 && var8 != 'a' && var8 != 'R') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 252) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'H') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'G') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 217) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'a') {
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
         throw new RuntimeException("org/rusherhack/client/api/ui/window/WindowViewHandlerBase" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
