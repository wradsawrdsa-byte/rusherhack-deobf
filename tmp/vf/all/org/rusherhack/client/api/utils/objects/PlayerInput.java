package org.rusherhack.client.api.utils.objects;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_10185;
import net.minecraft.class_151;
import net.minecraft.class_241;
import net.minecraft.class_746;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public record PlayerInput() {
   private final boolean ɾ;
   private final boolean Ǒ;
   private final boolean ё;
   private final boolean ά;
   private final boolean ϲ;
   private final boolean Ǽ;
   private static String ʫ;
   private static final long a = C_D10D50.a(7173111014994492990L, -1122508497235716706L, MethodHandles.lookup().lookupClass()).a(30280694605635L);
   private static final Object[] b = new Object[31];
   private static final String[] c = new String[31];

   public boolean right() {
      long var1 = a ^ 116931506210482L;
      long var10001 = 8249676987093459230L;
      return this.ɾ;
   }

   public float y() {
      long var1 = a ^ 20479571679018L;
      PlayerInput var4 = this;
      long var10000 = 2586805179552627660L;
      String var7 = Օ();
      float var6 = 0.0F;
      String var3 = var7;

      label25: {
         label24: {
            try {
               long var9 = 2586278054018949212L;
               var8 = var4.forward();
               if (var3 != null) {
                  break label25;
               }

               if (!var8) {
                  break label24;
               }
            } catch (class_151 var5) {
               long var10001 = 2587262125454159422L;
               throw a(var5);
            }

            var6++;
         }

         long var10 = 2587214329162923769L;
         var8 = this.backwards();
      }

      if (var8) {
         var6--;
      }

      return var6;
   }

   public boolean backwards() {
      long var1 = a ^ 117554246667853L;
      long var10001 = 4216187634549912606L;
      return this.Ǽ;
   }

   public boolean forward() {
      long var1 = a ^ 114451445080456L;
      long var10001 = 1533268371593119399L;
      return this.ά;
   }

   public static String $(String param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/utils/objects/PlayerInput.a J
      // 03: ldc2_w 81040160690369
      // 06: lxor
      // 07: lstore 1
      // 08: aload 0
      // 09: astore 5
      // 0b: bipush 2
      // 0c: bipush 5
      // 0d: ixor
      // 0e: bipush 3
      // 0f: ishl
      // 10: bipush 5
      // 11: ixor
      // 12: bipush 5
      // 13: bipush 4
      // 14: ishl
      // 15: bipush 2
      // 16: dup
      // 17: ishl
      // 18: bipush 3
      // 19: ixor
      // 1a: ixor
      // 1b: bipush 2
      // 1c: bipush 5
      // 1d: ixor
      // 1e: bipush 4
      // 1f: ishl
      // 20: bipush 5
      // 21: ixor
      // 22: aload 5
      // 24: checkcast java/lang/String
      // 27: dup
      // 28: astore 5
      // 2a: ldc2_w -2013171857492114594
      // 2d: lload 1
      // 2e: pop2
      // 2f: pop2
      // 30: invokevirtual java/lang/String.length ()I
      // 33: dup
      // 34: newarray 5
      // 36: bipush 1
      // 37: dup
      // 38: pop2
      // 39: swap
      // 3a: bipush 3
      // 3b: bipush 1
      // 3c: ishr
      // 3d: isub
      // 3e: dup_x2
      // 3f: istore 0
      // 40: astore 3
      // 41: istore 6
      // 43: dup_x2
      // 44: pop2
      // 45: istore 4
      // 47: iflt 9b
      // 4a: aload 3
      // 4b: aload 5
      // 4d: iload 0
      // 4e: dup_x1
      // 4f: ldc2_w -2014752116751829108
      // 52: lload 1
      // 53: pop2
      // 54: pop2
      // 55: invokevirtual java/lang/String.charAt (I)C
      // 58: iinc 0 -1
      // 5b: iload 4
      // 5d: ixor
      // 5e: i2c
      // 5f: castore
      // 60: iload 0
      // 61: iflt 9b
      // 64: goto 74
      // 67: ldc2_w -2014069847198946859
      // 6a: lload 1
      // 6b: pop2
      // 6c: pop2
      // 6d: checkcast net/minecraft/class_151
      // 70: invokestatic org/rusherhack/client/api/utils/objects/PlayerInput.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 73: athrow
      // 74: aload 3
      // 75: aload 5
      // 77: iload 0
      // 78: iinc 0 -1
      // 7b: dup_x1
      // 7c: ldc2_w -2014752116751829108
      // 7f: lload 1
      // 80: pop2
      // 81: pop2
      // 82: invokevirtual java/lang/String.charAt (I)C
      // 85: iload 6
      // 87: ixor
      // 88: i2c
      // 89: castore
      // 8a: iload 0
      // 8b: goto 47
      // 8e: ldc2_w -2014069847198946859
      // 91: lload 1
      // 92: pop2
      // 93: pop2
      // 94: checkcast net/minecraft/class_151
      // 97: invokestatic org/rusherhack/client/api/utils/objects/PlayerInput.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 9a: athrow
      // 9b: new java/lang/String
      // 9e: dup
      // 9f: aload 3
      // a0: invokespecial java/lang/String.<init> ([C)V
      // a3: areturn
   }

   public class_241 horizontalVector() {
      long var1 = a ^ 120357251736045L;
      long var10003 = 1522734413759219247L;
      float var10002 = this.x();
      long var10004 = 1522521179237891576L;
      return new class_241(var10002, this.y());
   }

   public float x() {
      long var1 = a ^ 135732446834617L;
      PlayerInput var4 = this;
      long var10000 = 6590248706283438943L;
      String var7 = Օ();
      float var6 = 0.0F;
      String var3 = var7;

      label25: {
         label24: {
            try {
               long var9 = 6589403069468253251L;
               var8 = var4.left();
               if (var3 != null) {
                  break label25;
               }

               if (!var8) {
                  break label24;
               }
            } catch (class_151 var5) {
               long var10001 = 6590073449905591981L;
               throw a(var5);
            }

            var6++;
         }

         long var10 = 6590818456814636862L;
         var8 = this.right();
      }

      if (var8) {
         var6--;
      }

      return var6;
   }

   public PlayerInput(boolean var1, boolean var2, boolean var3, boolean var4, boolean var5, boolean var6) {
      this.ά = var1;
      this.Ǽ = var2;
      this.ё = var3;
      this.ɾ = var4;
      this.Ǒ = var5;
      this.ϲ = var6;
   }

   public PlayerInput(class_10185 var1) {
      this(var1.comp_3159(), var1.comp_3160(), var1.comp_3161(), var1.comp_3162(), var1.comp_3163(), var1.comp_3164());
   }

   public boolean left() {
      long var1 = a ^ 63160049035495L;
      long var10001 = 2030213516929020205L;
      return this.ё;
   }

   public boolean sneaking() {
      long var1 = a ^ 131905752071914L;
      long var10001 = -8491695455582036022L;
      return this.ϲ;
   }

   public boolean jumping() {
      long var1 = a ^ 89778102757073L;
      long var10001 = 1304963775956133737L;
      return this.Ǒ;
   }

   public PlayerInput(class_746 var1) {
      long var2 = a ^ 98170798759874L;
      long var10002 = 3102597086504112972L;
      var10002 = 3101272236238075317L;
      this(var1.field_3913.field_54155);
   }

   public boolean hasHorizontalInput() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/utils/objects/PlayerInput.a J
      // 03: ldc2_w 98376524864439
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -1190245235841157295
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/api/utils/objects/PlayerInput.Օ ()Ljava/lang/String;
      // 11: astore 3
      // 12: aload 0
      // 13: ldc2_w -1190108163042673547
      // 16: lload 1
      // 17: pop2
      // 18: pop2
      // 19: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput.x ()F
      // 1c: fconst_0
      // 1d: fcmpl
      // 1e: aload 3
      // 1f: ifnonnull 7c
      // 22: ifne 68
      // 25: goto 35
      // 28: ldc2_w -1190490817596382557
      // 2b: lload 1
      // 2c: pop2
      // 2d: pop2
      // 2e: checkcast net/minecraft/class_151
      // 31: invokestatic org/rusherhack/client/api/utils/objects/PlayerInput.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 34: athrow
      // 35: aload 0
      // 36: ldc2_w -1190321401591609438
      // 39: lload 1
      // 3a: pop2
      // 3b: pop2
      // 3c: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput.y ()F
      // 3f: fconst_0
      // 40: fcmpl
      // 41: aload 3
      // 42: ifnonnull 81
      // 45: goto 55
      // 48: ldc2_w -1190490817596382557
      // 4b: lload 1
      // 4c: pop2
      // 4d: pop2
      // 4e: checkcast net/minecraft/class_151
      // 51: invokestatic org/rusherhack/client/api/utils/objects/PlayerInput.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 54: athrow
      // 55: ifeq 7d
      // 58: goto 68
      // 5b: ldc2_w -1190490817596382557
      // 5e: lload 1
      // 5f: pop2
      // 60: pop2
      // 61: checkcast net/minecraft/class_151
      // 64: invokestatic org/rusherhack/client/api/utils/objects/PlayerInput.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 67: athrow
      // 68: bipush 1
      // 69: dup
      // 6a: dup
      // 6b: pop2
      // 6c: goto 7c
      // 6f: ldc2_w -1190490817596382557
      // 72: lload 1
      // 73: pop2
      // 74: pop2
      // 75: checkcast net/minecraft/class_151
      // 78: invokestatic org/rusherhack/client/api/utils/objects/PlayerInput.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 7b: athrow
      // 7c: ireturn
      // 7d: bipush 0
      // 7e: bipush 1
      // 7f: dup
      // 80: pop2
      // 81: ireturn
   }

   public static void g(String var0) {
      ʫ = var0;
   }

   public static String Օ() {
      return ʫ;
   }

   static {
      long var0 = a ^ 61266272010576L;
      a();
      long var10000 = 3862971935246183862L;
      if (Օ() != null) {
         long var10001 = 3863893415002054548L;
         g("TEySUc");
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
               case 1 -> 32;
               case 2 -> 15;
               case 3 -> 31;
               case 4 -> 40;
               case 5 -> 63;
               case 6 -> 38;
               case 7 -> 50;
               case 8 -> 16;
               case 9 -> 42;
               case 10 -> 53;
               case 11 -> 49;
               case 12 -> 44;
               case 13 -> 2;
               case 14 -> 51;
               case 15 -> 21;
               case 16 -> 25;
               case 17 -> 58;
               case 18 -> 14;
               case 19 -> 41;
               case 20 -> 27;
               case 21 -> 17;
               case 22 -> 52;
               case 23 -> 36;
               case 24 -> 24;
               case 25 -> 23;
               case 26 -> 26;
               case 27 -> 39;
               case 28 -> 11;
               case 29 -> 57;
               case 30 -> 35;
               case 31 -> 10;
               case 32 -> 61;
               case 33 -> 20;
               case 34 -> 54;
               case 35 -> 3;
               case 36 -> 34;
               case 37 -> 19;
               case 38 -> 56;
               case 39 -> 45;
               case 40 -> 37;
               case 41 -> 13;
               case 42 -> 47;
               case 43 -> 5;
               case 44 -> 12;
               case 45 -> 29;
               case 46 -> 22;
               case 47 -> 4;
               case 48 -> 0;
               case 49 -> 8;
               case 50 -> 6;
               case 51 -> 9;
               case 52 -> 62;
               case 53 -> 55;
               case 54 -> 59;
               case 55 -> 28;
               case 56 -> 7;
               case 57 -> 46;
               case 58 -> 1;
               case 59 -> 33;
               case 60 -> 43;
               case 61 -> 48;
               case 62 -> 60;
               default -> 18;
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
      b[0] = "/\u001e7\u0007{0/\u001e [w?5U Ew*2$t\u001d\"";
      b[1] = "\u0004*i\fy\u0006\u0004*~Pu\t\u001ea~Nu\u001c\u0019\u0010,\u0012%W_";
      b[2] = "\u0006yK#]\u0017\u0006y\\\u007fQ\u0018\u001c2\\aQ\r\u001bC\b9\u0006";
      b[3] = "Fo908[Zu;l\"OJvp}&GLs*0+^@3+j#BZ31| KJi-0\u001aBHd;l\u0003@Yh*";
      b[4] = boolean.class;
      c[4] = "java/lang/Boolean";
      b[5] = "\u0011s\u001d\\\u0014\u0003\u001a|\f\u0013i\u001b\t{\u0005Z";
      b[6] = "Mh\u000b\r\u0019UMh\u001cQ\u0015ZW#\u001cO\u0015OPRN\u0016E";
      b[7] = int.class;
      c[7] = "java/lang/Integer";
      b[8] = char.class;
      c[8] = "java/lang/Character";
      b[9] = void.class;
      c[9] = "java/lang/Void";
      b[10] = float.class;
      c[10] = "java/lang/Float";
      b[11] = ")GJbW\u0006\"H[-6\b)C_w";
      b[12] = "\u001a@Xq\u0005}^ROtldMNT\u001fWm\u001e\u0019WfVyJR(";
      b[13] = "auexi\u00180je#\u0015\u0018:g'Qisg73hw\u00149o?x\u0015Mgnaf~\u0003?4:\u0018";
      b[14] = "GY\u001e\u001e{g\u0010\u001bXfhy\u0013\u0000\u000b1;$GYZf?t\u0007\u0016\u0006W=\"\u0014\b";
      b[15] = "AQ\u0011?2\u000e\u0005C\u0006:[Ъ{\n\fob\f\u0002\u000b\u0018;)";
      b[16] = "\u001c\u0014r-AkX\u0006e((Ջ&Oy{HjM\u001ef{\u0013\u0016";
      b[17] = "`9W%[3$+@ 2?ZfLsSr$gA-\fN";
      b[18] = ",+\u0001Cx\bh9\u0016F\u0011\u0005\u0016t\u001a\u0015pIhu\u0017K/u";
      b[19] = "d%XS0.gb\r\bJ~<4W_\u001d+l`\b3s-$!NL$ob";
      b[20] = "\nA.Wj=NS9R\u0003κ0\u001a3\u0007:?I\u001b'Sq";
      b[21] = "p9\u0000\u00132,4+\u0017\u0016[ƈJb\u001dCb.3c\t\u0017)";
      b[22] = "\u0007^w~TcCL`{=tTUdoTdQE\u0007+P \u0004A~*DtO>";
      b[23] = "\u0019T\u0014Sz)]F\u0003V\u0013=#\b\u0006\u0005q+LL\u001cPkT\u001fV\\_l;[L\tE\u0013";
      b[24] = "z,Ai\u0016k>>Vl\u007fl!#Q{\u007f--r\bx\u0006,9&C\u0007";
      b[25] = "\u001d+H-\u000fPY9_(fC@1G*\u001cA'pU}_R^qA)\u0014-";
      b[26] = "!vGOXVpiG\u0014$Ywk\u0010SD='4\u0011_FZyl\u001dO$";
      b[27] = ".{*\u0013A+ji=\u0016(Ƞ\u0014 7C\u0011)m!#\u0017Z";
      b[28] = "\u0001lNUD\u0010E~YP-ω;7S\u0005\u0014\u0012B6GQ_";
      b[29] = "WAO3\\\u0000\u0013SX65\u0012m\u001aDeU\u0001\u0006K[e\u000e}S\u0011@1N\u0002UX\u000e,5";
      b[30] = "S\nL|\u0011\u001b\u0017\u0018[yxƒiQQ,A\u0019\u0010PEx\n";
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
               var12 = b(835205473293466L, 0L);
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
               var23 = b(835205473293466L, 0L);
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
               var23 = b(835205473293466L, 0L);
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
         if (var8 != 251 && var8 != 209 && var8 != 'B' && var8 != 208) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 248) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'X') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 251) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 209) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'B') {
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
         throw new RuntimeException("org/rusherhack/client/api/utils/objects/PlayerInput" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
