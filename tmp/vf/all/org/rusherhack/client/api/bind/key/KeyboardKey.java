package org.rusherhack.client.api.bind.key;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_151;
import org.lwjgl.glfw.GLFW;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.local.LocalAccess;

public final class KeyboardKey extends GLFWKey {
   private static final long b = C_D10D50.a(1332741541239527149L, -1448464971945531991L, MethodHandles.lookup().lookupClass()).a(95383918274312L);
   private static final Object[] h = new Object[24];
   private static final String[] i = new String[24];

   @Override
   public int hashCode() {
      long var1 = b ^ 59312292683181L;
      int var10001 = 4 ^ 5;
      int var10003 = 4 ^ 5;
      long var10002 = -1659995840629945482L;
      String var10000 = this.getLabel((boolean)var10001);
      long var5 = -1659596570998153694L;
      int var3 = var10000.hashCode();
      var10002 = -1660080980376257686L;
      int var4 = var3 + this.getKeyCode();
      var10002 = -1659909918486310498L;
      return var4 + this.getScanCode();
   }

   @Override
   public boolean equals(Object param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/bind/key/KeyboardKey.b J
      // 03: ldc2_w 99643087746821
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 4782777617333040250
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/api/bind/key/GLFWKey.Z ()[Ljava/lang/String;
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 0
      // 18: instanceof org/rusherhack/client/api/bind/key/KeyboardKey
      // 1b: aload 4
      // 1d: ifnonnull bd
      // 20: ifeq b9
      // 23: goto 33
      // 26: ldc2_w 4782581486712596524
      // 29: lload 2
      // 2a: pop2
      // 2b: pop2
      // 2c: checkcast net/minecraft/class_151
      // 2f: invokestatic org/rusherhack/client/api/bind/key/KeyboardKey.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 32: athrow
      // 33: aload 0
      // 34: checkcast org/rusherhack/client/api/bind/key/KeyboardKey
      // 37: dup
      // 38: astore 0
      // 39: ldc2_w 4782359130817024450
      // 3c: lload 2
      // 3d: pop2
      // 3e: pop2
      // 3f: invokevirtual org/rusherhack/client/api/bind/key/GLFWKey.getKeyCode ()I
      // 42: aload 1
      // 43: ldc2_w 4782359130817024450
      // 46: lload 2
      // 47: pop2
      // 48: pop2
      // 49: invokevirtual org/rusherhack/client/api/bind/key/GLFWKey.getKeyCode ()I
      // 4c: aload 4
      // 4e: ifnonnull b6
      // 51: if_icmpne b4
      // 54: goto 64
      // 57: ldc2_w 4782581486712596524
      // 5a: lload 2
      // 5b: pop2
      // 5c: pop2
      // 5d: checkcast net/minecraft/class_151
      // 60: invokestatic org/rusherhack/client/api/bind/key/KeyboardKey.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 63: athrow
      // 64: aload 0
      // 65: ldc2_w 4782470784646019894
      // 68: lload 2
      // 69: pop2
      // 6a: pop2
      // 6b: invokevirtual org/rusherhack/client/api/bind/key/GLFWKey.getScanCode ()I
      // 6e: aload 1
      // 6f: ldc2_w 4782470784646019894
      // 72: lload 2
      // 73: pop2
      // 74: pop2
      // 75: invokevirtual org/rusherhack/client/api/bind/key/GLFWKey.getScanCode ()I
      // 78: aload 4
      // 7a: ifnonnull b6
      // 7d: goto 8d
      // 80: ldc2_w 4782581486712596524
      // 83: lload 2
      // 84: pop2
      // 85: pop2
      // 86: checkcast net/minecraft/class_151
      // 89: invokestatic org/rusherhack/client/api/bind/key/KeyboardKey.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 8c: athrow
      // 8d: if_icmpne b4
      // 90: goto a0
      // 93: ldc2_w 4782581486712596524
      // 96: lload 2
      // 97: pop2
      // 98: pop2
      // 99: checkcast net/minecraft/class_151
      // 9c: invokestatic org/rusherhack/client/api/bind/key/KeyboardKey.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 9f: athrow
      // a0: bipush 4
      // a1: bipush 5
      // a2: ixor
      // a3: dup
      // a4: dup
      // a5: pop2
      // a6: ireturn
      // a7: ldc2_w 4782581486712596524
      // aa: lload 2
      // ab: pop2
      // ac: pop2
      // ad: checkcast net/minecraft/class_151
      // b0: invokestatic org/rusherhack/client/api/bind/key/KeyboardKey.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // b3: athrow
      // b4: bipush 0
      // b5: bipush 1
      // b6: dup
      // b7: pop2
      // b8: ireturn
      // b9: bipush 0
      // ba: bipush 1
      // bb: dup
      // bc: pop2
      // bd: ireturn
   }

   @Override
   public String getDisplayLabel() {
      long var1 = b ^ 51129176588335L;
      int var10001 = 5 >> 3;
      boolean var10003 = true;
      long var10002 = -5371499258548971788L;
      String var10000 = this.getLabel((boolean)var10001);
      var10002 = -5372049936790195498L;
      String var3 = Animation.$("B");
      long var5 = -5372000005666311021L;
      return var10000.replace(var3, "");
   }

   public KeyboardKey(int var1) {
      super(var1, GLFW.glfwGetKeyScancode(var1));
   }

   @Override
   public String getLabel(boolean var1) {
      long var2 = b ^ 92321277617368L;
      long var10001 = 1261943727473918495L;
      int var6 = this.getKeyCode();
      long var10002 = 1261659223516458662L;
      return GLFWConstants.getKeyboardKeyString(var6, var1);
   }

   @Override
   public boolean isKeyDown() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/bind/key/KeyboardKey.b J
      // 03: ldc2_w 50770537297251
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 16222555364750876
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/api/bind/key/GLFWKey.Z ()[Ljava/lang/String;
      // 11: astore 3
      // 12: ldc2_w 17498698214294243
      // 15: lload 1
      // 16: pop2
      // 17: pop2
      // 18: invokestatic org/lwjgl/glfw/GLFW.glfwGetCurrentContext ()J
      // 1b: aload 0
      // 1c: ldc2_w 15814247921456036
      // 1f: lload 1
      // 20: pop2
      // 21: pop2
      // 22: invokevirtual org/rusherhack/client/api/bind/key/GLFWKey.getKeyCode ()I
      // 25: ldc2_w 15898669688398960
      // 28: lload 1
      // 29: pop2
      // 2a: pop2
      // 2b: invokestatic org/lwjgl/glfw/GLFW.glfwGetKey (JI)I
      // 2e: bipush 2
      // 2f: bipush 3
      // 30: ixor
      // 31: dup
      // 32: dup
      // 33: pop2
      // 34: aload 3
      // 35: ifnonnull 61
      // 38: if_icmpne 5f
      // 3b: goto 4b
      // 3e: ldc2_w 16132270722345546
      // 41: lload 1
      // 42: pop2
      // 43: pop2
      // 44: checkcast net/minecraft/class_151
      // 47: invokestatic org/rusherhack/client/api/bind/key/KeyboardKey.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4a: athrow
      // 4b: bipush 4
      // 4c: bipush 5
      // 4d: ixor
      // 4e: dup
      // 4f: dup
      // 50: pop2
      // 51: ireturn
      // 52: ldc2_w 16132270722345546
      // 55: lload 1
      // 56: pop2
      // 57: pop2
      // 58: checkcast net/minecraft/class_151
      // 5b: invokestatic org/rusherhack/client/api/bind/key/KeyboardKey.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5e: athrow
      // 5f: bipush 0
      // 60: bipush 1
      // 61: dup
      // 62: pop2
      // 63: ireturn
   }

   static {
      c();
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (i[var4] != null) {
         return var4;
      } else {
         Object var5 = h[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 46;
               case 1 -> 62;
               case 2 -> 23;
               case 3 -> 21;
               case 4 -> 25;
               case 5 -> 6;
               case 6 -> 45;
               case 7 -> 35;
               case 8 -> 10;
               case 9 -> 29;
               case 10 -> 19;
               case 11 -> 40;
               case 12 -> 51;
               case 13 -> 60;
               case 14 -> 41;
               case 15 -> 50;
               case 16 -> 2;
               case 17 -> 15;
               case 18 -> 4;
               case 19 -> 54;
               case 20 -> 49;
               case 21 -> 38;
               case 22 -> 9;
               case 23 -> 43;
               case 24 -> 5;
               case 25 -> 26;
               case 26 -> 59;
               case 27 -> 31;
               case 28 -> 28;
               case 29 -> 58;
               case 30 -> 48;
               case 31 -> 44;
               case 32 -> 11;
               case 33 -> 7;
               case 34 -> 61;
               case 35 -> 22;
               case 36 -> 3;
               case 37 -> 13;
               case 38 -> 18;
               case 39 -> 0;
               case 40 -> 14;
               case 41 -> 39;
               case 42 -> 8;
               case 43 -> 30;
               case 44 -> 52;
               case 45 -> 36;
               case 46 -> 27;
               case 47 -> 47;
               case 48 -> 16;
               case 49 -> 53;
               case 50 -> 32;
               case 51 -> 63;
               case 52 -> 20;
               case 53 -> 37;
               case 54 -> 12;
               case 55 -> 42;
               case 56 -> 55;
               case 57 -> 57;
               case 58 -> 1;
               case 59 -> 33;
               case 60 -> 17;
               case 61 -> 24;
               case 62 -> 34;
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

            i[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void c() {
      h[0] = "EY8Cyz@L3CraL\\q*YK}";
      h[1] = long.class;
      i[1] = "java/lang/Long";
      h[2] = "!6c@Fb=,a\u001c\\v-/*\rX~+*p@Ug'jf\u0007Zs`/a\u0017\u001a\\+=f\u0001Ue*\u000fa\u0017";
      h[3] = "TGj@\u007f*TG}\u001cs%N\f}\u0002s0I}/[#";
      h[4] = "A<w$^h]&uxD|M%>i@tK d$MmG`rcBy\u0000%us\u0002Zb\bGAId";
      h[5] = "p$ \u0002\u007f*\u0005\u0004+\rnex\u001c8\ng,\u0010";
      h[6] = int.class;
      i[6] = "java/lang/Integer";
      h[7] = "6_<\u0014a\u001f*E>H{\u000b:FuY|\u0018<\u0003:Tz\u00078Y2U}D\u0018C2Wr\u001e0B5";
      h[8] = "CW\u000e~\t/HX\u001f1t7[_\u0016x";
      h[9] = boolean.class;
      i[9] = "java/lang/Boolean";
      h[10] = "X\t\u0002\u00143\bS\u0006\u0013[^\fS\u001a'\u0010l\u0011W\u0006\u0017\u0010";
      h[11] = "b]+tHM~G)(RYnDb9VQhA8t[Hd\u0001.3T\\#D)#\u0014\u007fAi\u001b\u0019UV~[-4NK";
      h[12] = "C\\\u001fjD3HS\u000e%%=CX\n\u007f";
      h[13] = ":D\u0014\u0007xKg@R{(Dk\u0001`\u0016;kx\u0004U\u0016!\\N\u0019I\u0007*Py~\u0016\u0012)\u001b{F@G{\u0010\u0005";
      h[14] = "\u0016nlJmLWnhPWLFdv@<[+#yK(\b\u0010{iO96\u0014wpVi\rLgtGW\u000bYbq\u0013-JYfk)";
      h[15] = "-UK(\u000b{nD^+w3\u0010\u0005]'\u0014%jD]#\u000e\u001f-JQ:MelJU w";
      h[16] = "ooe?n\\<w~3\u0010ZV'8xmQ*{v>+3l\"><rO0lxz\u0010";
      h[17] = "\u0010vk\u0011\tzS} \u0019r{BzY\r\u0003~Ho`\f1y^]f\u001a\u0013r@\u0006&\u000b\u0000,Nby_\u0003q/8a\n\u0018m\u0010mcY\u000f\u0014\u0012td\u0003HnSt`\u0019r";
      h[18] = "{|\u0016:X<:|\u0012 b&/u\b\u0012\u0005*+\u000eT2\u0010~'j\u000bf\u0013#F";
      h[19] = "\u0012.4|FU\u0019< b?6)z\"{\u000e\nMy!}Xd";
      h[20] = "v4j/\u0012I+0,SBF'q\u001e>Qa$\u007fQjDLrpi<\u0011\u001ey\u000em8_\u001a(j2l\\GI2:!\u0015C-mn\"H\"";
      h[21] = "\fEFFR,\u0007WRX+rZVoWZVPFA:\u0017vE\u0012M^H\"FO,";
      h[22] = "a\u0006\u0011.%vj\u0014\u00050\\(7\u0015 95!\u0011\u000e\u0017?\\{1\u001bC38$e\u0018\u001eR";
      h[23] = "Lf=\u0010y*\u001f~&\u001c\u0007*\u0018h\u001b\u0007m(\u0011\u0014a\u0015m/\f+4\u0017>8u)-\u0010d\u007f\u000fh-\u0014~E";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = h[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4]);
            h[var4] = var5;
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = e(var12, var10, var11);
            if (var13 != null) {
               h[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = f(var14[var15], var10, var11);
                  if (var13 != null) {
                     h[var4] = var13;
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
               var12 = j(847442999135245L, 0L);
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = i[var4];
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
               h[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = j(847442999135245L, 0L);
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
                     h[var4] = var19;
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
               var23 = j(847442999135245L, 0L);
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
         if (var8 != 216 && var8 != 163 && var8 != 226 && var8 != 205) {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 210) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 235) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 216) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 163) {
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
         throw new RuntimeException("org/rusherhack/client/api/bind/key/KeyboardKey" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
