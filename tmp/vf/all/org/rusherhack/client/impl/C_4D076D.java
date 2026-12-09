package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;
import net.minecraft.class_151;
import org.rusherhack.client.api.render.DrawMode;
import org.rusherhack.core.serialize.TextSerializable;
import org.rusherhack.local.LocalAccess;

public final class C_4D076D implements TextSerializable {
   public final List<String> յ = new ArrayList<>();
   private static final long a = C_D10D50.a(5327378581845033133L, 1184765846339689198L, MethodHandles.lookup().lookupClass()).a(32846354232704L);
   private static final Object[] b = new Object[36];
   private static final String[] c = new String[36];

   public String È() {
      long var1 = a ^ 140341408275055L;
      long var10000 = 3768212991997064370L;
      String var9 = Module_A8CD24.i();
      StringBuilder var4 = new StringBuilder();
      String var3 = var9;
      long var10001 = 3767811408914418874L;
      var10001 = 3768101915738852620L;
      Iterator var8;
      Iterator var10 = var8 = this.յ.iterator();

      while (true) {
         label21: {
            try {
               var10001 = 3766547607627608972L;
               if (var10.hasNext()) {
                  var10001 = 3768334736030450925L;
                  var11 = (String)var8.next();
                  if (var3 != null) {
                     break;
                  }
                  break label21;
               }
            } catch (class_151 var7) {
               var10001 = 3767535282672348809L;
               throw a(var7);
            }

            var10001 = 3767316944639654563L;
            var11 = var4.toString();
            break;
         }

         String var6 = var11;
         var10 = var8;
         long var10003 = 3767953594950081923L;
         StringBuilder var17 = var4.append(var6);
         var10003 = 3766664047512131614L;
         String var10002 = "\r";
         var10003 = 3767953594950081923L;
         var17.append(var10002);
      }

      return var11;
   }

   public boolean ſ(String var1) {
      long var2 = a ^ 52657749320221L;
      long var10004 = -3730206704345090872L;
      var10004 = -3731375695291816589L;
      this.յ.clear();
      long var10003 = -3731237028961691181L;
      String var10002 = "O";
      var10004 = -3731099111851673403L;
      String var10001 = var1.replace(var10002, "");
      var10003 = -3731319457410523028L;
      var10002 = DrawMode.$("\r");
      var10003 = -3730135942136023886L;
      String[] var5 = var10001.split(var10002);
      long var8 = -3730206704345090872L;
      List var7 = this.յ;
      List var9 = a<"Ô">(var5, -3730709163013482325L, var2);
      long var11 = -3730996312882918275L;
      var7.addAll(var9);
      int var12 = 2 ^ 3;
      return (boolean)(2 ^ 3);
   }

   public List<String> ɦ() {
      long var1 = a ^ 30878299309149L;
      long var10003 = 7672892644795896456L;
      ArrayList var4;
      ArrayList var10000 = var4 = new ArrayList<>(this.յ);
      Predicate var10001 = String::isBlank;
      long var10002 = 7672447807983039013L;
      var10000.removeIf(var10001);
      return var4;
   }

   @Override
   public boolean shouldSerialize(boolean param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_4D076D.a J
      // 03: ldc2_w 130994245099149
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -1105236506063867824
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_A8CD24.i ()Ljava/lang/String;
      // 11: astore 4
      // 13: aload 0
      // 14: iload 1
      // 15: istore 0
      // 16: astore 1
      // 17: iload 0
      // 18: aload 4
      // 1a: ifnonnull 48
      // 1d: ifne 44
      // 20: goto 30
      // 23: ldc2_w -1104804812499424661
      // 26: lload 2
      // 27: pop2
      // 28: pop2
      // 29: checkcast net/minecraft/class_151
      // 2c: invokestatic org/rusherhack/client/impl/C_4D076D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2f: athrow
      // 30: bipush 2
      // 31: bipush 3
      // 32: ixor
      // 33: dup
      // 34: dup
      // 35: pop2
      // 36: ireturn
      // 37: ldc2_w -1104804812499424661
      // 3a: lload 2
      // 3b: pop2
      // 3c: pop2
      // 3d: checkcast net/minecraft/class_151
      // 40: invokestatic org/rusherhack/client/impl/C_4D076D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 43: athrow
      // 44: bipush 0
      // 45: bipush 1
      // 46: dup
      // 47: pop2
      // 48: ireturn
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
               case 0 -> 25;
               case 1 -> 33;
               case 2 -> 56;
               case 3 -> 61;
               case 4 -> 36;
               case 5 -> 40;
               case 6 -> 15;
               case 7 -> 5;
               case 8 -> 24;
               case 9 -> 35;
               case 10 -> 45;
               case 11 -> 20;
               case 12 -> 28;
               case 13 -> 58;
               case 14 -> 48;
               case 15 -> 52;
               case 16 -> 51;
               case 17 -> 27;
               case 18 -> 18;
               case 19 -> 13;
               case 20 -> 26;
               case 21 -> 31;
               case 22 -> 3;
               case 23 -> 30;
               case 24 -> 19;
               case 25 -> 55;
               case 26 -> 6;
               case 27 -> 54;
               case 28 -> 14;
               case 29 -> 2;
               case 30 -> 11;
               case 31 -> 32;
               case 32 -> 37;
               case 33 -> 9;
               case 34 -> 12;
               case 35 -> 47;
               case 36 -> 46;
               case 37 -> 57;
               case 38 -> 21;
               case 39 -> 41;
               case 40 -> 39;
               case 41 -> 29;
               case 42 -> 8;
               case 43 -> 53;
               case 44 -> 63;
               case 45 -> 10;
               case 46 -> 43;
               case 47 -> 1;
               case 48 -> 49;
               case 49 -> 17;
               case 50 -> 38;
               case 51 -> 23;
               case 52 -> 16;
               case 53 -> 60;
               case 54 -> 4;
               case 55 -> 22;
               case 56 -> 7;
               case 57 -> 50;
               case 58 -> 44;
               case 59 -> 0;
               case 60 -> 59;
               case 61 -> 42;
               case 62 -> 34;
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
      b[0] = "9@72'3%Z5n='5Y~\u007f9/3\\$2<+&^~ʾ";
      b[1] = "\u0018@\u001d\u001f1\u000f\u0006H\u0007PS\u0013\u0001U";
      b[2] = "sLI\u0017EpxCXX8hkDQ\u0011";
      b[3] = "\u0019\u0003?\u0011@\u007fl#4\u001eQ0\u0011;'\u0019Xyy";
      b[4] = "\u0005\"#?-X\u001b*9pB_\u001d\",-";
      b[5] = "E\u0019f\u0002,_09m\r=\u0010Q7f\u00069J%";
      b[6] = "cq9\n\u0016\u001bh~(E{\u001fhb\u001c\u000eI\u0002l~,\u000e";
      b[7] = "\rU\u001a5?\u0003\u0013]\u0000zR\u0019\u000bX\t7e\u001f\bZ";
      b[8] = boolean.class;
      c[8] = "java/lang/Boolean";
      b[9] = void.class;
      c[9] = "java/lang/Void";
      b[10] = ";V\u0015p}2'L\u0017,g&7O\\=c.1J\u0006pn7=\n\u0000;a#1V\\\u001a}&#i\u001d:j";
      b[11] = ">Mn\u007f\u00197\"Wl#\u0003#2T'2\u0007+4Q}\u007f\n28\u0011o4\n6$Ml\u007f\b-<Rh?\u000fl0Mn\u007f.,2Wh?\u001f\u00104Yl#\u000e,2Z";
      b[12] = "%\u0006Q\u001b6H;\u000eKT~H!\u0004S\u0013wSa7U\u001f|T,\u0006S\u001f";
      b[13] = "^\u0019$\u0004\u0017jU\u00165KjrF\u0011<\u0002{s]\u00146\u0000K";
      b[14] = "!\u0019\u000b\b\u0018;!\u0019\u001cT\u00144;R\u001cJ\u0014!<#N\u0013D";
      b[15] = "\u0014\u0011B@U>\b\u000b@\u001cO*\u0018\b\u000b\rK\"\u001e\rQ@N&\u000b\u000f\u000bɇ";
      b[16] = "le\u000b]H\u0005rm\u0011\u0012/\u0004cv\u001cH\t\u0002";
      b[17] = "q+l)dpz$}f\u0005~q/y<";
      b[18] = "\u0019-]sw?\u001dsB\u0019Է@K|Izs&Nt@)";
      b[19] = "J\u0012\u00123hA\u0014\u0017@aR\u0005\u000b\fN&RG\tUF`m\u0019\f\u0007\u0014Zh\u001fB\u0016_0*\u000e\u001eX/";
      b[20] = "=\u0016\u000f3\u0010%8\u001e\u0006`)9i\u001a\r.D\u0002j\u007fZ;Mr8\u0012\u0016i\u0012:\u0004AS*\u0011;9\u0011\f LC";
      b[21] = "wz52:3\"k$k\u0003(!@1-b2)\u001bt->=|$*(loF";
      b[22] = "\u0013d\u001a3%h\u0017:\u0005Yq\u0017\u0011a\u0016+x'CdS \u0018~E!\u00199(,@d\u0012Y";
      b[23] = "Fe1xqgB;.\u0012\u008c\u0018\u0014'}{v'J\"/)L";
      b[24] = "\u0013\u0004sF\u0018CF\u000f\u007fBz\u0019zSw\u0010\u0013BE\rrBAx";
      b[25] = ",q\u0010@\u0013o(/\u000f*ř\u0010~3\\C\u0014/ 6\u000e\u0011..~3YR\u0013~!9\u0004*";
      b[26] = "L+%C+uK,6^QvK5)9:)\\#*XonH'U";
      b[27] = "?7pa\u000fac$;?f8~\u0002  \u001aQ9z?2\u000b,{4?:fhl#\"b\u0000md*q[";
      b[28] = "\u007f\u0012Ew'~*\u0003T.\u001ep6\u000bPtr\u0019w\t\u0000{$&)\fR)\u001e(/\u000bX+y}>\u001a\u0001\u0012";
      b[29] = "J\u001d\u000f\u0018}W\u0014\u0018]JG\u0012\u001e\u001fV\u0018,\u0005s[RO;U\u0018\u0000\bJ$hO\u0007\f\rz\u0003\u0014]\t\u0012GQ\tZ[Kx\u000f\f\b\tq";
      b[30] = "\u0014(\u0007\u007fXV\u0011 \u000e,aQQ,\u0018u\u001dWWA\br\u0011JW$\u000fu\u0002W-";
      b[31] = "\u0015^{Osj\u0010Vr\u001cJe@[WH.\f\u0011\b'T:k\u0017UaWJ2\u0015M&TwbJG{,";
      b[32] = "|*Us i{-FnZl\u007f?cd*p\u0016z\u001csbt+*Cy?\f";
      b[33] = "UA.J\u0002CPI'\u0019;N\bE\"S;\u001b\nP*KZU\u000fY-)";
      b[34] = "&9T\\0\u0007 nL\u0019K\u001a\u00199W^\"\f&gR\fp6 z\u0010\nq\t~\u007fBXK";
      b[35] = "\u000f@\u0010Y-8X\u0003\u001e\u001f\u0013x?B\u000b_zn\u0000\u001c\u000e\r(T\u0006\u0001L\u000b)kX\u0004\u001eY\u0013";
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
               var12 = b(1223708453824159L, 0L);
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
               var23 = b(1223708453824159L, 0L);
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
               var23 = b(1223708453824159L, 0L);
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
         if (var8 != 227 && var8 != 'T' && var8 != 'l' && var8 != 'N') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'W') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 212) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 227) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'T') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'l') {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_4D076D" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
