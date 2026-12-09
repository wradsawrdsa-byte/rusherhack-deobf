package org.rusherhack.core.setting;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import net.minecraft.class_151;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public abstract class OptionSetting<T> extends Setting<T> {
   public final ArrayList<T> options;
   private static final long b = C_D10D50.a(-5568458851768574448L, 5176953897248703099L, MethodHandles.lookup().lookupClass()).a(152617278202762L);
   private static final Object[] j = new Object[30];
   private static final String[] k = new String[30];

   public OptionSetting(String var1, T var2, T... var3) {
      this(var1, "", (T)var2, (T[])var3);
   }

   public OptionSetting(String var1, String var2, T var3, T... var4) {
      long var5 = b ^ 689838243190L;
      super(var1, var2, (T)var3);
      this.options = new ArrayList<>();
      if (var3 != null) {
         long var10001 = 2477730272841594923L;
         long var10002 = 2477038547459921567L;
         this.options.add((T)var3);
      }

      long var10 = 2477730272841594923L;
      ArrayList var9 = this.options;
      List var11 = c<"Í">(var4, 2477541608552407818L, var5);
      long var12 = 2477306269572627673L;
      var9.addAll(var11);
   }

   public OptionSetting<T> onChange(Runnable var1) {
      return (OptionSetting<T>)super.onChange(var1);
   }

   public void sort(Comparator<T> var1) {
      long var2 = b ^ 32477500691210L;
      long var10001 = 5485023325774157399L;
      long var10002 = 5485149655197696692L;
      this.options.sort(var1);
   }

   public OptionSetting<T> setVisibility(BooleanSupplier var1) {
      return (OptionSetting<T>)super.setVisibility(var1);
   }

   public OptionSetting<T> onChange(Consumer<T> var1) {
      return (OptionSetting<T>)super.onChange(var1);
   }

   public OptionSetting<T> setShouldSerialize(boolean var1) {
      return (OptionSetting<T>)super.setShouldSerialize(var1);
   }

   public OptionSetting<T> setDescription(String var1) {
      return (OptionSetting<T>)super.setDescription(var1);
   }

   public OptionSetting<T> addOption(T param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/core/setting/OptionSetting.b J
      // 03: ldc2_w 30782909213797
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 8318519790332340714
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/core/setting/BooleanSetting.i ()Z
      // 11: istore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 1
      // 18: iload 4
      // 1a: ifeq 68
      // 1d: ldc2_w 8318625500356028728
      // 20: lload 2
      // 21: pop2
      // 22: pop2
      // 23: getfield org/rusherhack/core/setting/OptionSetting.options Ljava/util/ArrayList;
      // 26: aload 0
      // 27: ldc2_w 8319231230305249635
      // 2a: lload 2
      // 2b: pop2
      // 2c: pop2
      // 2d: invokevirtual java/util/ArrayList.contains (Ljava/lang/Object;)Z
      // 30: ifeq 52
      // 33: goto 43
      // 36: ldc2_w 8318663429110165682
      // 39: lload 2
      // 3a: pop2
      // 3b: pop2
      // 3c: checkcast net/minecraft/class_151
      // 3f: invokestatic org/rusherhack/core/setting/OptionSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 42: athrow
      // 43: aload 1
      // 44: areturn
      // 45: ldc2_w 8318663429110165682
      // 48: lload 2
      // 49: pop2
      // 4a: pop2
      // 4b: checkcast net/minecraft/class_151
      // 4e: invokestatic org/rusherhack/core/setting/OptionSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 51: athrow
      // 52: aload 1
      // 53: dup
      // 54: ldc2_w 8318625500356028728
      // 57: lload 2
      // 58: pop2
      // 59: pop2
      // 5a: getfield org/rusherhack/core/setting/OptionSetting.options Ljava/util/ArrayList;
      // 5d: aload 0
      // 5e: ldc2_w 8319043724495685516
      // 61: lload 2
      // 62: pop2
      // 63: pop2
      // 64: invokevirtual java/util/ArrayList.add (Ljava/lang/Object;)Z
      // 67: pop
      // 68: areturn
   }

   public OptionSetting<T> setHidden(boolean var1) {
      return (OptionSetting<T>)super.setHidden(var1);
   }

   public ArrayList<T> getOptions() {
      long var1 = b ^ 63372193086950L;
      long var10001 = -6705134664196360005L;
      return this.options;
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
      if (k[var4] != null) {
         return var4;
      } else {
         Object var5 = j[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 12;
               case 1 -> 3;
               case 2 -> 57;
               case 3 -> 37;
               case 4 -> 8;
               case 5 -> 41;
               case 6 -> 32;
               case 7 -> 47;
               case 8 -> 38;
               case 9 -> 45;
               case 10 -> 9;
               case 11 -> 29;
               case 12 -> 61;
               case 13 -> 62;
               case 14 -> 2;
               case 15 -> 26;
               case 16 -> 20;
               case 17 -> 40;
               case 18 -> 0;
               case 19 -> 52;
               case 20 -> 24;
               case 21 -> 35;
               case 22 -> 5;
               case 23 -> 14;
               case 24 -> 15;
               case 25 -> 46;
               case 26 -> 23;
               case 27 -> 51;
               case 28 -> 49;
               case 29 -> 22;
               case 30 -> 63;
               case 31 -> 33;
               case 32 -> 31;
               case 33 -> 60;
               case 34 -> 34;
               case 35 -> 18;
               case 36 -> 48;
               case 37 -> 1;
               case 38 -> 10;
               case 39 -> 50;
               case 40 -> 59;
               case 41 -> 44;
               case 42 -> 54;
               case 43 -> 55;
               case 44 -> 53;
               case 45 -> 19;
               case 46 -> 16;
               case 47 -> 17;
               case 48 -> 21;
               case 49 -> 30;
               case 50 -> 56;
               case 51 -> 36;
               case 52 -> 11;
               case 53 -> 27;
               case 54 -> 39;
               case 55 -> 7;
               case 56 -> 43;
               case 57 -> 6;
               case 58 -> 13;
               case 59 -> 4;
               case 60 -> 25;
               case 61 -> 28;
               case 62 -> 58;
               default -> 42;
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

            k[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      j[0] = "^\u0010LZ:vB\nN\u0006 bR\t\u0005\u0017'qTLX\u0011<wX\fLZ\u0007sE\u000bD\u001a\u001bfE\u0016B\u001a/";
      j[1] = boolean.class;
      k[1] = "java/lang/Boolean";
      j[2] = "]Du\u000e%\u0011CLoAm\u0011YFw\u0006d\n\u0019gl\u0000g\u0001VKP\u001a{\u0014[Lf\u001d";
      j[3] = ",y)v{\u001f2q39\u0014\u00184y&[<\u00192";
      j[4] = "\u0015<V8X\u0004\u000b4Lw5\u001e\u0012-A+\u0017\u0005\u0010/";
      j[5] = void.class;
      k[5] = "java/lang/Void";
      j[6] = "g\r'H\u0013@y\u0005=\u0007[@c\u000f%@R[#/>GN@`\t#";
      j[7] = "iTT*fnb[Ee\u001bvq\\L,";
      j[8] = "{@\u0019\u00114\npO\b^U\u0004{D\f\u0004";
      j[9] = "J Sk\u001b\u0000V:Q7\u0001\u0014F9\u001a&\u0006\u0007@|G \u001d\u0001L<Sk+\u001aJ>Q$\u0007&@&@,\u0007\u0012";
      j[10] = "3gXLbx3gO\u0010nw),O\u000enb.]\u001dW>";
      j[11] = "\n\u001cO\fal\u0014\u0014UC\fv\f\u0011\\\u000e;p\u000f\u0013";
      j[12] = "Io:;U=Wg t::Qo5)";
      j[13] = "3\u001c;;\frF<04\u001d='2;?\u0019gS";
      j[14] = "\u000bw\u001aYU\u001f\u0015\u007f\u0000\u00167\u0003\u0012b";
      j[15] = ": i*0`1/xeLy>/~)ri";
      j[16] = "\fs!\u0013AB\u0011)ckC\u0012\u0011\u0004>\u0010S\u0005\f0/\n_\u0019mu3U^\u0012\u0014)b[S\u007f\fs!\u0013AB\u0011)ck";
      j[17] = "\u0005j\u001faq>Eg\u0002mN9Sfd3?;Uw\tc<!E\n]>7oEh[m+i?";
      j[18] = "b'h9N?\"*u5q:?!o?\u00107#G.'\u001a;%*~$\u0000+X~#/N+:xp3HQ";
      j[19] = "Sn\\C]1N4\u001e;_aN\u0015OWHaTU\u0017\u000b]3H7\u0011XA524\u0015I\\u\u000f)O\u000b$";
      j[20] = "X-I-n\bEw\u000bUlXEM[2jQUMV/v\\]wI8\u0017\f\to\u0004/u\nZs\u0002Uv\u000eKnBhkT\t\u0016";
      j[21] = "Xl3\u001a\n[\u0018a.\u00165\\\u000e`\u0001\u0011Q5R<u\fP\t\fbpH5\fRuw\u000fW\n\u0001iqu";
      j[22] = "O\u0013]$>PG\u0019\u001b2X]\u00048B%$4NBB>bH@\u001aX4X\u0005\r\u0002H,!TA\u0001X^";
      j[23] = "\u0007S\u0007jS<\u001a\tE\u0012Ql\u001a6\u0014iKk\u0007\f\u0014n[\u0001_\u0018\u0005)\u0012xV\u0017\u0018b*`]\u001a\rk\u0017}\u0007Xu";
      j[24] = "\u0016\u0006e6Mc\u0019\u0005q<$}(@,(\u001bfJF\u007f4\u001d\u001c";
      j[25] = "\rjT;\u0004L\u00100\u0016C\u001a\u0017'1O%\u0012\u001cl8]\u007f\u0000\t\\,G.\u0003q\rjT;\u0004L\u00100\u0016C";
      j[26] = "6XA\u000b!;+\u0002\u0003s1\u0006h\n\f\u001d86;\u001aM\u001cX9>\\]\u0013hj.\u001d\\s";
      j[27] = "\u0007H\u0010a\r\"\u001a\u0012R\u0019\u0013g\u001a\u0012\u0005\u007f\u000f\u001f\\\u0013\u0019vKq\u001c\u001e\u0004z";
      j[28] = "d\u0017K<t\u001fyM\tDjDNLP\"bO\u0005\u0010P=2PcSWy\u007f\"d\u0017K<t\u001fyM\tD";
      j[29] = "R\u000e-ZMo\u0012\u00030Vrz\u000f\u0014*5I0Y\u001e1\\\u0002:\u0006TV\u000e\njU\u001e-E\n~\u0018n";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = j[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(k[var4]);
            j[var4] = var5;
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
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = k[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               j[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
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
               var12 = b(604683672970131L, 0L);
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
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = k[var4];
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
               j[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(604683672970131L, 0L);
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
               var23 = b(604683672970131L, 0L);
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
         if (var8 != 248 && var8 != 233 && var8 != 242 && var8 != 246) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 162) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 205) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 248) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 233) {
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

   private static Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = a(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/core/setting/OptionSetting" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
