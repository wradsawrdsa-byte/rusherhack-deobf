package org.rusherhack.client.api.utils;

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
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class InputBuilder {
   private boolean Ƀ;
   private boolean ŉ;
   private boolean ќ;
   private boolean V;
   private boolean ʫ;
   private boolean Į;
   private boolean ś;
   private static Setting[] Ԉ;
   private static final long a = C_D10D50.a(-695869785251900892L, 3623753433057203837L, MethodHandles.lookup().lookupClass()).a(107885068908183L);
   private static final Object[] b = new Object[35];
   private static final String[] c = new String[35];

   public InputBuilder shift(boolean var1) {
      long var2 = a ^ 128221576691444L;
      long var10003 = 7104527320923277508L;
      this.ŉ = var1;
      return this;
   }

   public InputBuilder backward(boolean var1) {
      long var2 = a ^ 25215110169687L;
      long var10003 = -2865710907990612239L;
      this.ʫ = var1;
      return this;
   }

   public InputBuilder jump(boolean var1) {
      long var2 = a ^ 132573340364968L;
      long var10003 = 7837724693202031349L;
      this.Į = var1;
      return this;
   }

   public InputBuilder(class_10185 var1) {
      long var2 = a ^ 91121420236082L;
      super();
      long var10014 = -1631062534278483455L;
      boolean var10013 = var1.comp_3159();
      var10014 = -1631179307104866382L;
      this.ќ = var10013;
      long var10012 = -1630901053868187936L;
      boolean var10011 = var1.comp_3160();
      var10012 = -1630383132860688492L;
      this.ʫ = var10011;
      long var10010 = -1630977761760315378L;
      boolean var10009 = var1.comp_3161();
      var10010 = -1631272905425683323L;
      this.V = var10009;
      long var10008 = -1630481761722117085L;
      boolean var10007 = var1.comp_3162();
      var10008 = -1632222619358222513L;
      this.ś = var10007;
      long var10006 = -1634170056365507311L;
      boolean var10005 = var1.comp_3163();
      var10006 = -1630554467249891473L;
      this.Į = var10005;
      long var10004 = -1631080897527250763L;
      boolean var10003 = var1.comp_3164();
      var10004 = -1630725591930699006L;
      this.ŉ = var10003;
      long var10002 = -1634178270237919879L;
      boolean var10001 = var1.comp_3165();
      var10002 = -1630585320553399361L;
      this.Ƀ = var10001;
   }

   public InputBuilder right(boolean var1) {
      long var2 = a ^ 41711555883247L;
      long var10003 = 3207786813860176530L;
      this.ś = var1;
      return this;
   }

   public InputBuilder left(boolean var1) {
      long var2 = a ^ 80096935195299L;
      long var10003 = 3372518725820168980L;
      this.V = var1;
      return this;
   }

   public static String $(String param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/utils/InputBuilder.a J
      // 03: ldc2_w 60111712288866
      // 06: lxor
      // 07: lstore 1
      // 08: aload 0
      // 09: astore 5
      // 0b: bipush 4
      // 0c: dup
      // 0d: ishl
      // 0e: bipush 5
      // 0f: bipush 2
      // 10: ishr
      // 11: dup
      // 12: ishl
      // 13: ixor
      // 14: bipush 5
      // 15: bipush 3
      // 16: ishl
      // 17: bipush 3
      // 18: bipush 1
      // 19: ishr
      // 1a: ixor
      // 1b: bipush 3
      // 1c: bipush 5
      // 1d: ixor
      // 1e: bipush 3
      // 1f: ishl
      // 20: bipush 4
      // 21: ixor
      // 22: aload 5
      // 24: checkcast java/lang/String
      // 27: dup
      // 28: astore 5
      // 2a: ldc2_w -7202247493397638855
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
      // 3a: bipush 4
      // 3b: bipush 5
      // 3c: ixor
      // 3d: isub
      // 3e: dup_x2
      // 3f: istore 0
      // 40: astore 3
      // 41: istore 6
      // 43: dup_x2
      // 44: pop
      // 45: istore 4
      // 47: pop
      // 48: iflt 9c
      // 4b: aload 3
      // 4c: aload 5
      // 4e: iload 0
      // 4f: dup_x1
      // 50: ldc2_w -7201729811520368718
      // 53: lload 1
      // 54: pop2
      // 55: pop2
      // 56: invokevirtual java/lang/String.charAt (I)C
      // 59: iinc 0 -1
      // 5c: iload 4
      // 5e: ixor
      // 5f: i2c
      // 60: castore
      // 61: iload 0
      // 62: iflt 9c
      // 65: goto 75
      // 68: ldc2_w -7202983789785325538
      // 6b: lload 1
      // 6c: pop2
      // 6d: pop2
      // 6e: checkcast net/minecraft/class_151
      // 71: invokestatic org/rusherhack/client/api/utils/InputBuilder.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 74: athrow
      // 75: aload 3
      // 76: aload 5
      // 78: iload 0
      // 79: iinc 0 -1
      // 7c: dup_x1
      // 7d: ldc2_w -7201729811520368718
      // 80: lload 1
      // 81: pop2
      // 82: pop2
      // 83: invokevirtual java/lang/String.charAt (I)C
      // 86: iload 6
      // 88: ixor
      // 89: i2c
      // 8a: castore
      // 8b: iload 0
      // 8c: goto 48
      // 8f: ldc2_w -7202983789785325538
      // 92: lload 1
      // 93: pop2
      // 94: pop2
      // 95: checkcast net/minecraft/class_151
      // 98: invokestatic org/rusherhack/client/api/utils/InputBuilder.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 9b: athrow
      // 9c: new java/lang/String
      // 9f: dup
      // a0: aload 3
      // a1: invokespecial java/lang/String.<init> ([C)V
      // a4: areturn
   }

   public InputBuilder sprint(boolean var1) {
      long var2 = a ^ 26303628751685L;
      long var10003 = 3398452426337058248L;
      this.Ƀ = var1;
      return this;
   }

   public class_10185 build() {
      long var1 = a ^ 63410562722574L;
      long var10004 = 8602025252244517262L;
      var10004 = 8602961992077953448L;
      long var10006 = 8602128842805699257L;
      var10006 = 8603358910729501043L;
      long var10008 = 8602843055396374867L;
      var10008 = 8602461065867402558L;
      long var10009 = 8602601234379056515L;
      return new class_10185(this.ќ, this.ʫ, this.V, this.ś, this.Į, this.ŉ, this.Ƀ);
   }

   public InputBuilder() {
      long var1 = a ^ 61850061750741L;
      long var10000 = 6753302130909896546L;
      ItemUtils.ү();
      int var10002 = 2 & 5;
      int var10004 = 3 ^ 3;
      int var10006 = 3 ^ 3;
      int var10008 = 3 & 4;
      int var10010 = 3 & 4;
      int var10012 = 3 & 4;
      int var10014 = 3 & 4;
      super();
      boolean var10016 = true;
      long var10015 = 6754143314756000597L;
      this.ќ = (boolean)var10014;
      boolean var12 = true;
      long var10013 = 6753391400149803891L;
      this.ʫ = (boolean)var10012;
      boolean var11 = true;
      long var10011 = 6754246535358597218L;
      this.V = (boolean)var10010;
      boolean var10 = true;
      long var10009 = 6754912029911028648L;
      this.ś = (boolean)var10008;
      boolean var9 = true;
      long var10007 = 6753272739373736840L;
      this.Į = (boolean)var10006;
      boolean var8 = true;
      long var10005 = 6753452384267188197L;
      this.ŉ = (boolean)var10004;
      boolean var7 = true;
      long var10003 = 6753593858369851224L;
      this.Ƀ = (boolean)var10002;

      try {
         var10000 = 6755028047563303338L;
         if (Setting.ԉ()) {
            long var6 = 6753674114921559300L;
            ItemUtils.Е("iad7H");
         }
      } catch (class_151 var4) {
         long var10001 = 6755067992813674921L;
         throw a(var4);
      }
   }

   public InputBuilder forward(boolean var1) {
      long var2 = a ^ 112572902457939L;
      long var10003 = 6790820954180507859L;
      this.ќ = var1;
      return this;
   }

   public static void ς(Setting[] var0) {
      Ԉ = var0;
   }

   public static Setting[] È() {
      return Ԉ;
   }

   static {
      long var0 = a ^ 117503408760015L;
      a();
      long var10000 = -531024769015567512L;
      if (È() == null) {
         a<"Ã">(new Setting[2], -526971954437399656L, var0);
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
               case 0 -> 1;
               case 1 -> 3;
               case 2 -> 26;
               case 3 -> 43;
               case 4 -> 12;
               case 5 -> 49;
               case 6 -> 34;
               case 7 -> 28;
               case 8 -> 6;
               case 9 -> 32;
               case 10 -> 22;
               case 11 -> 54;
               case 12 -> 36;
               case 13 -> 53;
               case 14 -> 20;
               case 15 -> 61;
               case 16 -> 31;
               case 17 -> 42;
               case 18 -> 52;
               case 19 -> 60;
               case 20 -> 57;
               case 21 -> 19;
               case 22 -> 41;
               case 23 -> 46;
               case 24 -> 14;
               case 25 -> 39;
               case 26 -> 16;
               case 27 -> 23;
               case 28 -> 45;
               case 29 -> 25;
               case 30 -> 47;
               case 31 -> 15;
               case 32 -> 37;
               case 33 -> 0;
               case 34 -> 7;
               case 35 -> 9;
               case 36 -> 4;
               case 37 -> 40;
               case 38 -> 55;
               case 39 -> 5;
               case 40 -> 59;
               case 41 -> 21;
               case 42 -> 33;
               case 43 -> 48;
               case 44 -> 11;
               case 45 -> 44;
               case 46 -> 17;
               case 47 -> 18;
               case 48 -> 2;
               case 49 -> 27;
               case 50 -> 30;
               case 51 -> 35;
               case 52 -> 10;
               case 53 -> 58;
               case 54 -> 8;
               case 55 -> 63;
               case 56 -> 13;
               case 57 -> 50;
               case 58 -> 51;
               case 59 -> 56;
               case 60 -> 24;
               case 61 -> 29;
               case 62 -> 38;
               default -> 62;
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
      b[0] = "W\u0010\u00163\u001e)K\n\u0014o\u0004=[\t_~\u00005]\f\u00053\r,QL\u0004i\u00050KL8s\u001c)L \u0004t\u00008]\u0010";
      b[1] = ":\u0004u:\u001au:\u0004bf\u0016z Obx\u0016o'>0!F";
      b[2] = "i\u007f/z;Gbp>5F_qw7|";
      b[3] = int.class;
      c[3] = "java/lang/Integer";
      b[4] = char.class;
      c[4] = "java/lang/Character";
      b[5] = boolean.class;
      c[5] = "java/lang/Boolean";
      b[6] = "U<w\u0017RWI&uKHCY%>ZOP_`c\\TVS w\u0017sGN:yWG";
      b[7] = "/\b\u0010GO=3\u0012\u0012\u001bU)#\u0011Y\nQ!%\u0014\u0003G\\8)T\u0002\u001dT$3T>\u001dX%\u0015\u000e\u001e\u0005N";
      b[8] = void.class;
      c[8] = "java/lang/Void";
      b[9] = "\u0012|,Y9R\u0012|;\u00055]\b7;\u001b5H\u000fFiGe\u0003I";
      b[10] = "\u000b\u001eY\\Cn\"'EFA283UE\n#? S\u0000W%$&_@Cn\u00037BZM.7i";
      b[11] = "}O4CaUTv(Yc\tNb8Z(\u0018Iq>\u001fu\u001eRw2_aUuf/Eo\u0015A8";
      b[12] = "c&?\\&\u0017h).\u0013G\u0019c\"*I";
      b[13] = "~8@\u0016G\u001dodC&Įf+bB\u001aM\u001f :_E";
      b[14] = "Qfs&0|R5 #Wԇm2\u007f`k6\u00149'}4\u0006";
      b[15] = "\u0006\u0019{!R\u000f\u0017Ex\u0011\u0001t\u0019\u001a> \u0012\u001fX@8\u0011\u0019LU\u0013yzX\u0016S\"";
      b[16] = "1orB-P 3qrŖ+d5pN'Romm\u0011";
      b[17] = "h\u0010r\u0002{\u001a<\u0017d\u0014\u0010J1\u0007n;l!k\u0003v\u0015*H:\bj\f\u0010\u001b.\u0003/\u0016aM7\u0010.r";
      b[18] = "\u0001\u001e&=KJ\u0010B%\rȺ1TD$1AH_\u001c9n";
      b[19] = "\u0001\u00058\u001dr\u001d\fEy\u000f\u001bѮ=M8\u0010k\u0018\u0006\u0019?\u0006}s\u0000\u0011 \u001bw\u001e_\t\u007f\u001f\u001b";
      b[20] = "\u0012D[|(1G]G~A+K\\^Hzy\u0012\u0003&$ :\u0010\t_/x'O9";
      b[21] = ">\u0019{\u0017q\u000f/Ex'ŭtkCy\u001b{\r`\u001bdD";
      b[22] = "=\u001eaa4I0^ s]Ҁ\u0001Val-L:\u0002fz;'";
      b[23] = "\u0007PC2\rc\u0016\f@\u0002ʔ\u0018R\nA>\u0007aYR\\a";
      b[24] = "\u0007`4G7^\u0016<7wÍ%V$%\u0012kCY#+\u0015\r";
      b[25] = "\u0012S\u001bwd\u0013FT\ra\u000fLFK\u0012{o(\u0011@\u001f`5A@K\u0003y\u000f";
      b[26] = "\u0011oH\u000b^4\u00003K;аOD5J\u0007T6OmWX";
      b[27] = "J\\7Y\"7[\u00004iFL\u001f\u00065U(5\u0014^(\n";
      b[28] = "yC^\u0012R!,ZB\u0010;; [[&\u0000iz\u000f#JZ*{\u000eZA\u00027$>";
      b[29] = "y-(c[/,44a25 5-W\tgylU;S${`,0\u000b9$P";
      b[30] = "k742/`>.(0Fz2/1\u0006}(krIj'kiz0a\u007fv6J";
      b[31] = "\u0011m7}y3Dt+\u007f\u0010)Hu2I+{\u0011)J%q8\u0013 3.)%L\u0010";
      b[32] = "=|P5oHheL7\u0006RddU\u0001=\u0000=:-mgC?1Tf?^`\u0001";
      b[33] = "k\b\u007f~j\u000f>\u0011c|\u0003\u00152\u0010zJ8GkH\u0002&b\u0004iE{-:\u00196u";
      b[34] = "nBEg9w\u007f\u001eFWω\f?\u0006T2ej0\u0001Z5\u00031e\u001fP;nn}@TW";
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
               var12 = b(889495712222993L, 0L);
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
               var23 = b(889495712222993L, 0L);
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
               var23 = b(889495712222993L, 0L);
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
         if (var8 != 'a' && var8 != 223 && var8 != 205 && var8 != 't') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 246) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 195) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'a') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 223) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 205) {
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
         throw new RuntimeException("org/rusherhack/client/api/utils/InputBuilder" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
