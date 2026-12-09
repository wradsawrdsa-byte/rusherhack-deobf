package org.rusherhack.client.api.events.internal;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_151;
import net.minecraft.class_2561;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.Event;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class EventCommand extends Event {
   private class_2561 Ֆ;
   private final String ά;
   private static final long a = C_D10D50.a(4703078151846347169L, -7208777121105569456L, MethodHandles.lookup().lookupClass()).a(6489388346751L);
   private static final Object[] b = new Object[18];
   private static final String[] d = new String[18];

   @Nullable
   public class_2561 getOutputAsComponent() {
      long var1 = a ^ 40669892091552L;
      long var10001 = 1375636817109112938L;
      return this.Ֆ;
   }

   public void setOutput(class_2561 var1) {
      long var2 = a ^ 26021977269623L;
      long var10002 = -6287010571217640515L;
      this.Ֆ = var1;
   }

   @Override
   public Stage getStage() {
      return super.getStage();
   }

   public String getInput() {
      long var1 = a ^ 16490241948394L;
      long var10001 = -623175960851683020L;
      return this.ά;
   }

   @Deprecated
   @Nullable
   public String getOutput() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/events/internal/EventCommand.a J
      // 03: ldc2_w 137836166692876
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 5601123494092372700
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/api/events/internal/EventRusherHack.Ѥ ()[Ljava/lang/String;
      // 11: astore 3
      // 12: aload 0
      // 13: ldc2_w 5601184656398780102
      // 16: lload 1
      // 17: pop2
      // 18: pop2
      // 19: getfield org/rusherhack/client/api/events/internal/EventCommand.Ֆ Lnet/minecraft/class_2561;
      // 1c: aload 3
      // 1d: ifnonnull 4c
      // 20: ifnonnull 42
      // 23: goto 33
      // 26: ldc2_w 5601290670490162490
      // 29: lload 1
      // 2a: pop2
      // 2b: pop2
      // 2c: checkcast net/minecraft/class_151
      // 2f: invokestatic org/rusherhack/client/api/events/internal/EventCommand.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 32: athrow
      // 33: aconst_null
      // 34: areturn
      // 35: ldc2_w 5601290670490162490
      // 38: lload 1
      // 39: pop2
      // 3a: pop2
      // 3b: checkcast net/minecraft/class_151
      // 3e: invokestatic org/rusherhack/client/api/events/internal/EventCommand.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 41: athrow
      // 42: aload 0
      // 43: ldc2_w 5601184656398780102
      // 46: lload 1
      // 47: pop2
      // 48: pop2
      // 49: getfield org/rusherhack/client/api/events/internal/EventCommand.Ֆ Lnet/minecraft/class_2561;
      // 4c: ldc2_w 5601367676457727080
      // 4f: lload 1
      // 50: pop2
      // 51: pop2
      // 52: invokeinterface net/minecraft/class_2561.getString ()Ljava/lang/String; 1
      // 57: areturn
   }

   public EventCommand(String var1) {
      long var2 = a ^ 27123778970071L;
      long var8 = 7809336118931708679L;
      EventRusherHack.Ѥ();
      super();
      long var10005 = 7809244174123902749L;
      this.Ֆ = null;
      this.ά = var1;

      try {
         var8 = 7809790637977892942L;
         if (Setting.ԉ()) {
            b<"í">(new String[1], 7809467162679912633L, var2);
         }
      } catch (class_151 var5) {
         long var10001 = 7809432825659372769L;
         throw a(var5);
      }
   }

   static {
      b();
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (d[var4] != null) {
         return var4;
      } else {
         Object var5 = b[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 4;
               case 1 -> 9;
               case 2 -> 24;
               case 3 -> 5;
               case 4 -> 60;
               case 5 -> 13;
               case 6 -> 41;
               case 7 -> 16;
               case 8 -> 32;
               case 9 -> 48;
               case 10 -> 45;
               case 11 -> 17;
               case 12 -> 50;
               case 13 -> 3;
               case 14 -> 33;
               case 15 -> 54;
               case 16 -> 14;
               case 17 -> 63;
               case 18 -> 55;
               case 19 -> 8;
               case 20 -> 35;
               case 21 -> 61;
               case 22 -> 23;
               case 23 -> 10;
               case 24 -> 26;
               case 25 -> 15;
               case 26 -> 2;
               case 27 -> 31;
               case 28 -> 36;
               case 29 -> 19;
               case 30 -> 53;
               case 31 -> 47;
               case 32 -> 0;
               case 33 -> 43;
               case 34 -> 18;
               case 35 -> 40;
               case 36 -> 57;
               case 37 -> 52;
               case 38 -> 11;
               case 39 -> 59;
               case 40 -> 34;
               case 41 -> 6;
               case 42 -> 27;
               case 43 -> 21;
               case 44 -> 7;
               case 45 -> 1;
               case 46 -> 51;
               case 47 -> 62;
               case 48 -> 12;
               case 49 -> 49;
               case 50 -> 22;
               case 51 -> 28;
               case 52 -> 37;
               case 53 -> 46;
               case 54 -> 58;
               case 55 -> 44;
               case 56 -> 29;
               case 57 -> 20;
               case 58 -> 25;
               case 59 -> 42;
               case 60 -> 30;
               case 61 -> 39;
               case 62 -> 56;
               default -> 38;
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

   private static void b() {
      b[0] = "K.y\u000ee5W4{R\u007f!G70Cx2ArmEc4M2y\u000eD%P(wNp";
      b[1] = boolean.class;
      d[1] = "java/lang/Boolean";
      b[2] = "#H\nK_d?R\b\u0017Ep/QC\u0006Ax)T\u0019KLa%\u0014\b\u0013H\u007f8IC\fCe)H\u0003\u0004A?\tL\b\u000bYR#W\u0000\u0004Cu";
      b[3] = "t\"?}xlt\"(!tcni(?tvi\u0018yf#4";
      b[4] = "[}\u0011#,@[}\u0006\u007f OA6\u0006a ZFGT8p";
      b[5] = "\u0014 ^9QX\b:\\eKL\u00189\u0017tOD\u001e<M9B]\u0012|\\aFC\u000f!\u0017~MY\u001e WvO\u0003>$\\yW\u007f\u000e!QrQe\u001a1R";
      b[6] = "{wD\u0004\u001b\u0014\u000eWO\u000b\n[sO\\\f\u0003\u0012\u001b";
      b[7] = "Y\u0004*g\u00166,$!h\u0007yQ<2o\u000e09";
      b[8] = void.class;
      d[8] = "java/lang/Void";
      b[9] = "t\"[)op\u007f-Jf\u0012hl*C/";
      b[10] = "&x\u000e N\u0015-w\u001fo/\u001b&|\u001b5";
      b[11] = "*\u00057k\u0019\u0003,\u001c\u0006՛x\u00017\u001f}+\nE%\u001e\u0006";
      b[12] = "sA\u0015\u0012\u001dPsB\u0001\u000fv\u0530J\u0019\t\u0001\u001d\u001e*M[\u001dH";
      b[13] = "/,L#\b>,4N>lо\u0014tSf\u0013h(7Rd\bR";
      b[14] = "/b%|HJ/a1a#\u001d\u0016;<d\u001f\t&gmp@t-k.!^Dq::~#";
      b[15] = "8Ee\u00054M;]g\u0018Pɫ\u0003\u001dz@/\u001b?^{B4!>[`A\"N{H3\u001aP";
      b[16] = "p\u0019\u0010\fLkp\u001a\u0004\u0011'ϱIE\u001d\u0011^2'\u001c\u000bQ]";
      b[17] = "y\u0018k<!^-JwiQQ.\nB++_%\u0019\u0019i.B:\u0011w08\u00029v";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4]);
            b[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field c(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field d(Class var0, String var1, Class var2) {
      Field var3 = c(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = d(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field g(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = d[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               b[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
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
               var12 = f(725698438056493L, 0L);
            }
         }
      }
   }

   private static Method c(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method d(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = c(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = d(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method h(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = d[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = f(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = c(var23, var10, var15, var13, var14);
            if (var26 != null) {
               b[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f(725698438056493L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = d(var27[var18], var10, var15, var13, var14);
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
               var23 = f(725698438056493L, 0L);
            }
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 209 && var8 != 'R' && var8 != 242 && var8 != 170) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 194) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 237) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 209) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'R') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 242) {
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

   private static Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = b(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/api/events/internal/EventCommand" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
