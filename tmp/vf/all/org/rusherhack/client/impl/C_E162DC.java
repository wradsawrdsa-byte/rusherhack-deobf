package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.ui.panel.PanelBase;
import org.rusherhack.client.impl.render.C_1F2043;
import org.rusherhack.local.LocalAccess;

public final class C_E162DC extends C_CB2D30 {
   private final ColorSetting Ы;
   private static final long h = C_D10D50.a(-4987913325359053991L, -1086721494386182164L, MethodHandles.lookup().lookupClass()).a(83098406516350L);
   private static final String i;
   private static final Object[] j = new Object[17];
   private static final String[] l = new String[17];

   @Override
   public boolean mouseClicked(double param1, double param3, int param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_E162DC.h J
      // 03: ldc2_w 112082641712948
      // 06: lxor
      // 07: lstore 6
      // 09: ldc2_w -2781738514757916401
      // 0c: lload 6
      // 0e: pop2
      // 0f: pop2
      // 10: invokestatic org/rusherhack/client/impl/C_204AD9.З ()Z
      // 13: istore 8
      // 15: aload 0
      // 16: iload 5
      // 18: istore 0
      // 19: astore 5
      // 1b: aload 5
      // 1d: dload 1
      // 1e: dload 3
      // 1f: ldc2_w -2782393516642483424
      // 22: lload 6
      // 24: pop2
      // 25: pop2
      // 26: invokevirtual org/rusherhack/client/impl/C_007646.ͷ (DD)Z
      // 29: iload 8
      // 2b: ifeq ee
      // 2e: ifeq e6
      // 31: goto 42
      // 34: ldc2_w -2782140942575184287
      // 37: lload 6
      // 39: pop2
      // 3a: pop2
      // 3b: checkcast net/minecraft/class_151
      // 3e: invokestatic org/rusherhack/client/impl/C_E162DC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 41: athrow
      // 42: iload 0
      // 43: iload 8
      // 45: ifeq ee
      // 48: goto 59
      // 4b: ldc2_w -2782140942575184287
      // 4e: lload 6
      // 50: pop2
      // 51: pop2
      // 52: checkcast net/minecraft/class_151
      // 55: invokestatic org/rusherhack/client/impl/C_E162DC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 58: athrow
      // 59: ifne e6
      // 5c: goto 6d
      // 5f: ldc2_w -2782140942575184287
      // 62: lload 6
      // 64: pop2
      // 65: pop2
      // 66: checkcast net/minecraft/class_151
      // 69: invokestatic org/rusherhack/client/impl/C_E162DC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6c: athrow
      // 6d: aload 5
      // 6f: dup
      // 70: ldc2_w -2782451668968871185
      // 73: lload 6
      // 75: pop2
      // 76: pop2
      // 77: getfield org/rusherhack/client/impl/C_E162DC.Ы Lorg/rusherhack/client/api/setting/ColorSetting;
      // 7a: swap
      // 7b: ldc2_w -2782451668968871185
      // 7e: lload 6
      // 80: pop2
      // 81: pop2
      // 82: getfield org/rusherhack/client/impl/C_E162DC.Ы Lorg/rusherhack/client/api/setting/ColorSetting;
      // 85: ldc2_w -2782545372654671180
      // 88: lload 6
      // 8a: pop2
      // 8b: pop2
      // 8c: invokevirtual org/rusherhack/client/api/setting/ColorSetting.isThemeSync ()Z
      // 8f: iload 8
      // 91: ifeq d1
      // 94: goto a5
      // 97: ldc2_w -2782140942575184287
      // 9a: lload 6
      // 9c: pop2
      // 9d: pop2
      // 9e: checkcast net/minecraft/class_151
      // a1: invokestatic org/rusherhack/client/impl/C_E162DC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // a4: athrow
      // a5: ifne d0
      // a8: goto b9
      // ab: ldc2_w -2782140942575184287
      // ae: lload 6
      // b0: pop2
      // b1: pop2
      // b2: checkcast net/minecraft/class_151
      // b5: invokestatic org/rusherhack/client/impl/C_E162DC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // b8: athrow
      // b9: bipush 5
      // ba: bipush 2
      // bb: ishr
      // bc: dup
      // bd: dup
      // be: pop2
      // bf: goto d4
      // c2: ldc2_w -2782140942575184287
      // c5: lload 6
      // c7: pop2
      // c8: pop2
      // c9: checkcast net/minecraft/class_151
      // cc: invokestatic org/rusherhack/client/impl/C_E162DC.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // cf: athrow
      // d0: bipush 0
      // d1: bipush 1
      // d2: dup
      // d3: pop2
      // d4: ldc2_w -2782210518714561414
      // d7: lload 6
      // d9: pop2
      // da: pop2
      // db: invokevirtual org/rusherhack/client/api/setting/ColorSetting.setThemeSync (Z)Lorg/rusherhack/client/api/setting/ColorSetting;
      // de: pop
      // df: bipush 2
      // e0: bipush 3
      // e1: ixor
      // e2: dup
      // e3: dup
      // e4: pop2
      // e5: ireturn
      // e6: aload 5
      // e8: dload 1
      // e9: dload 3
      // ea: iload 0
      // eb: invokespecial org/rusherhack/client/impl/C_CB2D30.mouseClicked (DDI)Z
      // ee: ireturn
   }

   public C_E162DC(PanelBase<?> var1, C_007646 var2, ColorSetting var3) {
      super(var1, var2);
      this.Ы = var3;
   }

   @Override
   public boolean ф() {
      long var1 = h ^ 38145902205600L;
      long var10001 = -795173736107817093L;
      var10001 = -795396640734525664L;
      return this.Ы.isThemeSync();
   }

   @Override
   public String Қ() {
      long var1 = h ^ 83296483422566L;
      long var10001 = -6976053394603134654L;
      return C_1F2043.ӭ(i);
   }

   static {
      h();
      long var0 = h ^ 61891862065903L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("µ\u000b\u0089\u0081\u0015âÚ;Åê#\u000b-|È{".getBytes("ISO-8859-1"));
      String var5 = b(var4).intern();
      byte var10001 = -1;
      i = var5;
   }

   private static class_151 a(class_151 var0) {
      return var0;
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

   private static int y(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (l[var4] != null) {
         return var4;
      } else {
         Object var5 = j[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 21;
               case 1 -> 56;
               case 2 -> 54;
               case 3 -> 28;
               case 4 -> 62;
               case 5 -> 1;
               case 6 -> 20;
               case 7 -> 30;
               case 8 -> 9;
               case 9 -> 29;
               case 10 -> 53;
               case 11 -> 63;
               case 12 -> 15;
               case 13 -> 58;
               case 14 -> 23;
               case 15 -> 26;
               case 16 -> 34;
               case 17 -> 45;
               case 18 -> 5;
               case 19 -> 3;
               case 20 -> 51;
               case 21 -> 36;
               case 22 -> 57;
               case 23 -> 19;
               case 24 -> 0;
               case 25 -> 47;
               case 26 -> 16;
               case 27 -> 17;
               case 28 -> 55;
               case 29 -> 42;
               case 30 -> 35;
               case 31 -> 44;
               case 32 -> 25;
               case 33 -> 40;
               case 34 -> 8;
               case 35 -> 11;
               case 36 -> 31;
               case 37 -> 48;
               case 38 -> 37;
               case 39 -> 2;
               case 40 -> 52;
               case 41 -> 7;
               case 42 -> 39;
               case 43 -> 4;
               case 44 -> 49;
               case 45 -> 38;
               case 46 -> 59;
               case 47 -> 61;
               case 48 -> 60;
               case 49 -> 43;
               case 50 -> 6;
               case 51 -> 46;
               case 52 -> 50;
               case 53 -> 18;
               case 54 -> 10;
               case 55 -> 33;
               case 56 -> 14;
               case 57 -> 12;
               case 58 -> 22;
               case 59 -> 41;
               case 60 -> 13;
               case 61 -> 27;
               case 62 -> 32;
               default -> 24;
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

            l[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void h() {
      j[0] = "|\u0004\u001fM]\u0012`\u001e\u001d\u0011G\u0006p\u001dV\u0000C\u000ev\u0018\fMF\nc\u001aV\u0011J\tw\u0013\nMĶ";
      j[1] = "`z*|&\u0014ku;3[\fxr2z";
      j[2] = "\u0003{Kr\u001ba\u001faI.\u0001u\u000fb\u0002?\u0005}\tgXr\u0000y\u001ce\u0002ȱ";
      j[3] = "^\u0006x\f5q^\u0006oP9~DMoN9kC<=\u0017i";
      j[4] = "*A&J%,6[$\u0016?8&Xo\u0007;0 ]5J>45_oĹ";
      j[5] = double.class;
      l[5] = "java/lang/Double";
      j[6] = boolean.class;
      l[6] = "java/lang/Boolean";
      j[7] = "bkM4w\u001a~qOhm\u000enr\u0004yi\u0006hw^4l\u0002}u\u0004Ĳ";
      j[8] = "!V\u0016X\u001aB=L\u0014\u0004\u0000V-O_\u0015\u0004^+J\u0005X\tG'\n\u0002\u0013\u001cC'J\u0016X+X\"K\u0003%\rC:M\u001f\u0011";
      j[9] = "J:D|\u0002;A5U3c5J>Qi";
      j[10] = "7(Gs\u0017#vk\u00140q:\u000ek\u00116\u001e<6*B'OS4:\u0005&\u001ekui\u0014wq";
      j[11] = "}P\u0017BCa=C\u000b\u0016(b-O1NE|-h\u001cHC\u0019|RUNTh;\u0003RU($#I\u0001EPd0UU.";
      j[12] = "Mo[\u0003QP\r|GW:I\u000bPA\u0002_E+}G\u0004:\u0014\u00114A\u0013KS@3Zo";
      j[13] = "O)<\u000b\u000e+O5-yӔF_v>\u0017U/\u0015)-yKxJ&5\u0010\u0001'YH";
      j[14] = "\u001c*:KhiVi2E\u000bͧ')>FvrDr;\u0000f\u0018\u001b)?\u0006a{@,y\u0016\u000b$F-b\u0007zc\u0017*y{";
      j[15] = "\u001d\u0001L\u0016!\u000e\\B\u001fUGѝ$E\u0012V+\u0015\\\u0005\u0001J\u007f";
      j[16] = "\u0006,y:\u001eO\u0007%$t С;)}<@BJn,;[>";
   }

   private static Class z(long var0, long var2) {
      Class var5 = null;
      int var4 = y(var0, var2);
      Object var6 = j[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(l[var4]);
            j[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field m(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field n(Class var0, String var1, Class var2) {
      Field var3 = m(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = n(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field A(long var0, long var2) {
      int var4 = y(var0, var2);
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = l[var4];
         int var7 = var6.indexOf(8);
         Class var8 = z(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = z(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = m(var12, var10, var11);
            if (var13 != null) {
               j[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = n(var14[var15], var10, var11);
                  if (var13 != null) {
                     j[var4] = var13;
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
               var12 = z(693037459172097L, 0L);
            }
         }
      }
   }

   private static Method m(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method n(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = m(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = n(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method B(long var0, long var2) {
      int var4 = y(var0, var2);
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = l[var4];
         int var7 = var6.indexOf(8);
         Class var8 = z(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = z(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = m(var23, var10, var15, var13, var14);
            if (var26 != null) {
               j[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = z(693037459172097L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = n(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     j[var4] = var19;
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
               var23 = z(693037459172097L, 0L);
            }
         }
      }
   }

   private static MethodHandle g(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 198 && var8 != 230 && var8 != 'F' && var8 != 193) {
            var11 = B(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'i') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 226) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = A(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 198) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 230) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'F') {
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

   private static Object g(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = g(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("g".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_E162DC" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
