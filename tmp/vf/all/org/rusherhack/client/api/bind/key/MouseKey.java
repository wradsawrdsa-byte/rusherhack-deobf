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
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.client.impl.render.C_1DE792;
import org.rusherhack.local.LocalAccess;

public final class MouseKey extends GLFWKey {
   private static final long b = C_D10D50.a(-8098009234418144689L, -5156315665248978561L, MethodHandles.lookup().lookupClass()).a(62040235622526L);
   private static final Object[] h = new Object[24];
   private static final String[] i = new String[24];

   @Override
   public int hashCode() {
      long var1 = b ^ 63069566111755L;
      int var10001 = 3 >> 1;
      int var10003 = 3 >> 1;
      long var10002 = 8858778967952367958L;
      String var10000 = this.getLabel((boolean)var10001);
      long var5 = 8858866304448419847L;
      int var3 = var10000.hashCode();
      var10002 = 8858712696227179908L;
      int var4 = var3 + this.getKeyCode();
      var10002 = 8858843263002241481L;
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
      // 00: getstatic org/rusherhack/client/api/bind/key/MouseKey.b J
      // 03: ldc2_w 81656673210119
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -1874181640511314322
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
      // 18: instanceof org/rusherhack/client/api/bind/key/MouseKey
      // 1b: aload 4
      // 1d: ifnonnull bd
      // 20: ifeq b9
      // 23: goto 33
      // 26: ldc2_w -1874314975994559000
      // 29: lload 2
      // 2a: pop2
      // 2b: pop2
      // 2c: checkcast net/minecraft/class_151
      // 2f: invokestatic org/rusherhack/client/api/bind/key/MouseKey.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 32: athrow
      // 33: aload 0
      // 34: checkcast org/rusherhack/client/api/bind/key/MouseKey
      // 37: dup
      // 38: astore 0
      // 39: ldc2_w -1874610856540982648
      // 3c: lload 2
      // 3d: pop2
      // 3e: pop2
      // 3f: invokevirtual org/rusherhack/client/api/bind/key/GLFWKey.getKeyCode ()I
      // 42: aload 1
      // 43: ldc2_w -1874610856540982648
      // 46: lload 2
      // 47: pop2
      // 48: pop2
      // 49: invokevirtual org/rusherhack/client/api/bind/key/GLFWKey.getKeyCode ()I
      // 4c: aload 4
      // 4e: ifnonnull b6
      // 51: if_icmpne b4
      // 54: goto 64
      // 57: ldc2_w -1874314975994559000
      // 5a: lload 2
      // 5b: pop2
      // 5c: pop2
      // 5d: checkcast net/minecraft/class_151
      // 60: invokestatic org/rusherhack/client/api/bind/key/MouseKey.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 63: athrow
      // 64: aload 0
      // 65: ldc2_w -1874451707832174907
      // 68: lload 2
      // 69: pop2
      // 6a: pop2
      // 6b: invokevirtual org/rusherhack/client/api/bind/key/GLFWKey.getScanCode ()I
      // 6e: aload 1
      // 6f: ldc2_w -1874451707832174907
      // 72: lload 2
      // 73: pop2
      // 74: pop2
      // 75: invokevirtual org/rusherhack/client/api/bind/key/GLFWKey.getScanCode ()I
      // 78: aload 4
      // 7a: ifnonnull b6
      // 7d: goto 8d
      // 80: ldc2_w -1874314975994559000
      // 83: lload 2
      // 84: pop2
      // 85: pop2
      // 86: checkcast net/minecraft/class_151
      // 89: invokestatic org/rusherhack/client/api/bind/key/MouseKey.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 8c: athrow
      // 8d: if_icmpne b4
      // 90: goto a0
      // 93: ldc2_w -1874314975994559000
      // 96: lload 2
      // 97: pop2
      // 98: pop2
      // 99: checkcast net/minecraft/class_151
      // 9c: invokestatic org/rusherhack/client/api/bind/key/MouseKey.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 9f: athrow
      // a0: bipush 3
      // a1: bipush 1
      // a2: ishr
      // a3: dup
      // a4: dup
      // a5: pop2
      // a6: ireturn
      // a7: ldc2_w -1874314975994559000
      // aa: lload 2
      // ab: pop2
      // ac: pop2
      // ad: checkcast net/minecraft/class_151
      // b0: invokestatic org/rusherhack/client/api/bind/key/MouseKey.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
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

   public MouseKey(int var1) {
      boolean var10004 = true;
      super(var1, -1);
   }

   @Override
   public String getLabel(boolean var1) {
      long var2 = b ^ 126142363532152L;
      long var10001 = 1261909109860222711L;
      int var6 = this.getKeyCode();
      long var10002 = 1261962277605523050L;
      return GLFWConstants.getMouseKeyString(var6, var1);
   }

   @Override
   public String getDisplayLabel() {
      long var1 = b ^ 17379691683727L;
      int var10001 = 3 & 5;
      int var10003 = 3 & 5;
      long var10002 = -5371525402637603118L;
      String var10000 = this.getLabel((boolean)var10001);
      var10002 = -5371201645219536967L;
      String var3 = C_1DE792.Ǥ("j");
      long var5 = -5372068470660456096L;
      return var10000.replace(var3, "");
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
      // 00: getstatic org/rusherhack/client/api/bind/key/MouseKey.b J
      // 03: ldc2_w 16914015775427
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 16277841832657834
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/api/bind/key/GLFWKey.Z ()[Ljava/lang/String;
      // 11: astore 3
      // 12: ldc2_w 17481490199249559
      // 15: lload 1
      // 16: pop2
      // 17: pop2
      // 18: invokestatic org/lwjgl/glfw/GLFW.glfwGetCurrentContext ()J
      // 1b: aload 0
      // 1c: ldc2_w 15848900144289612
      // 1f: lload 1
      // 20: pop2
      // 21: pop2
      // 22: invokevirtual org/rusherhack/client/api/bind/key/GLFWKey.getKeyCode ()I
      // 25: ldc2_w 17678750981611086
      // 28: lload 1
      // 29: pop2
      // 2a: pop2
      // 2b: invokestatic org/lwjgl/glfw/GLFW.glfwGetMouseButton (JI)I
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
      // 3e: ldc2_w 16146687122776108
      // 41: lload 1
      // 42: pop2
      // 43: pop2
      // 44: checkcast net/minecraft/class_151
      // 47: invokestatic org/rusherhack/client/api/bind/key/MouseKey.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4a: athrow
      // 4b: bipush 5
      // 4c: bipush 2
      // 4d: ishr
      // 4e: dup
      // 4f: dup
      // 50: pop2
      // 51: ireturn
      // 52: ldc2_w 16146687122776108
      // 55: lload 1
      // 56: pop2
      // 57: pop2
      // 58: checkcast net/minecraft/class_151
      // 5b: invokestatic org/rusherhack/client/api/bind/key/MouseKey.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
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
               case 0 -> 63;
               case 1 -> 30;
               case 2 -> 58;
               case 3 -> 9;
               case 4 -> 41;
               case 5 -> 23;
               case 6 -> 42;
               case 7 -> 2;
               case 8 -> 53;
               case 9 -> 24;
               case 10 -> 35;
               case 11 -> 22;
               case 12 -> 25;
               case 13 -> 51;
               case 14 -> 21;
               case 15 -> 39;
               case 16 -> 20;
               case 17 -> 44;
               case 18 -> 48;
               case 19 -> 34;
               case 20 -> 14;
               case 21 -> 49;
               case 22 -> 61;
               case 23 -> 17;
               case 24 -> 7;
               case 25 -> 13;
               case 26 -> 31;
               case 27 -> 32;
               case 28 -> 54;
               case 29 -> 56;
               case 30 -> 50;
               case 31 -> 28;
               case 32 -> 57;
               case 33 -> 10;
               case 34 -> 33;
               case 35 -> 3;
               case 36 -> 37;
               case 37 -> 6;
               case 38 -> 8;
               case 39 -> 15;
               case 40 -> 62;
               case 41 -> 26;
               case 42 -> 16;
               case 43 -> 60;
               case 44 -> 52;
               case 45 -> 43;
               case 46 -> 0;
               case 47 -> 11;
               case 48 -> 5;
               case 49 -> 59;
               case 50 -> 38;
               case 51 -> 29;
               case 52 -> 27;
               case 53 -> 40;
               case 54 -> 1;
               case 55 -> 36;
               case 56 -> 18;
               case 57 -> 46;
               case 58 -> 4;
               case 59 -> 12;
               case 60 -> 19;
               case 61 -> 47;
               case 62 -> 45;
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

            i[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void c() {
      h[0] = "\u0004qHvd6\u0001dCvo-\rt\u0001\u001fD\u0007<";
      h[1] = long.class;
      i[1] = "java/lang/Long";
      h[2] = int.class;
      i[2] = "java/lang/Integer";
      h[3] = "N\u0015\u0000e|\u001cR\u000f\u00029f\bB\fI(b\u0000D\t\u0013eo\u0019HI\u0005\"`\r\u000f\f\u00022 $N\u0012\u0014.E\fX";
      h[4] = "/Mz-gj/Mmqke5\u0006mokp2w?6;";
      h[5] = "Gv),E\u0016[l+p_\u0002Ko`a[\nMj:,V\u0013A*,kY\u0007\u0006o+{\u0019$dB\u0019IR\u001a";
      h[6] = "^\nr8\u0002{+*y7\u00134V2j0\u001a}>";
      h[7] = boolean.class;
      i[7] = "java/lang/Boolean";
      h[8] = "q4/\u001c6\u0019z;>SK\u0001i<7\u001a";
      h[9] = "\u0016\raN\u0019\u0007\n\u0017c\u0012\u0003\u0013\u001a\u0014(\u0003\u0007\u001b\u001c\u0011rN\n\u0002\u0010Qd\t\u0005\u0016W\u0014c\u0019E559Q#\u0004\u001c\n\u000bg\u000e\u001f\u0001";
      h[10] = "_F\u0002xy\u0017C\\\u0000$c\u0003S_K5g\u000bUZ\u0011xb\u000f@XK$n\fTQ\u0017xԪ";
      h[11] = "5T@,\u0016\t>[Qc{\r>Ge(I\u0010:[U(";
      h[12] = "\u0001\tS0\u001f)\n\u0006B\u007f~'\u0001\rF%";
      h[13] = "l\u00137v\u0011l*O3\u0006\u000eb<\f\u0015k\u001dM/\t k\u0007z\u0019\u0014<z\fv.scl\u0007c \u001d1:\u000e|R";
      h[14] = "\riRsT\u0001K5V\u0003K\u000f]vpnX.TtDnn\u0016OuXe$RYoZqJ\u0000\u000ffE\u0003\u001d\u000f\u0002mEg\u0019\fQw?:@ZWs[>C\tM\t";
      h[15] = "I\u0015lx$\u000b\r\u0018-%\u001d\f\u0019\u0011r.v\u001btVp#dH\u0018\u000ei+xvK\u000fr>#\u001a\u0013\u0016z\"\u001dK\b\u0013)~`\u000f\u0005RtG";
      h[16] = "\u0013\u0013\u000bY\u001d\u0016WHWQ#\u001d)B\u0007[B\u0004T\u0005\u0013M@t\u0012\u0014\f\\S\tU\u0000\u001a^#";
      h[17] = "\"j8\r\u0006\u0011fgyP?\fvm\"yX\u0000r\u0016{V\u000e\ber\u007fU]\u0012\u001f";
      h[18] = "h.\u0011Sf\u000ec \u0001G[9Sp\u001b\u001b&\u001644\u0015]ck";
      h[19] = "LZ\u001fV[A\u0011\u0003\u0011\u00060ǏsZ\u001c\u0013\u000f\u001a\u000e\u001e\u0011RR#N\u001b\u001aV\t^\n\u0016[\u000b0";
      h[20] = "\u0003.84>#\b ( \u0003)U0\u0012+r\r_ <F:\"\t(+\">!Z2Q";
      h[21] = "=\u000eX.)h;\f\t(K7n\u000eqq6#n1Yg\u0010$y\u0013RyKagCPl/ed\u0010J\u0016w*d\rYxv5o\u00114+7\"<KIo:car";
      h[22] = "\u0003\u0007&\u0013.\\\b\t6\u0007\u0013VU\u0019\u0014\nz_s\u0002#\f\u0013\u0000\\T+\u001bw\u0004_\u00071a";
      h[23] = ".za5?\u001fj!==\u0001\u0012ylD8k\u0010p\u0010<#f\u0002y~=<m\u001e\u0014-|+>Diiqjc}";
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
               var12 = j(854501659702783L, 0L);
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
               var23 = j(854501659702783L, 0L);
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
               var23 = j(854501659702783L, 0L);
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
         if (var8 != 'S' && var8 != 230 && var8 != 209 && var8 != 'j') {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'i') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 221) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'S') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 230) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 209) {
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
         throw new RuntimeException("org/rusherhack/client/api/bind/key/MouseKey" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
