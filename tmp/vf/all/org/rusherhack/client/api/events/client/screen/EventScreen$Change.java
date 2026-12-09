package org.rusherhack.client.api.events.client.screen;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_151;
import net.minecraft.class_437;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.local.LocalAccess;

public final class EventScreen$Change extends EventCancellable {
   private class_437 χ;
   private final class_437 ë;
   private static final long a = C_D10D50.a(-3985964064083796275L, -1882350290184409421L, MethodHandles.lookup().lookupClass()).a(78929011402698L);
   private static final Object[] b = new Object[17];
   private static final String[] e = new String[17];

   public EventScreen$Change(class_437 param1, class_437 param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/events/client/screen/EventScreen$Change.a J
      // 03: ldc2_w 76647941678347
      // 06: lxor
      // 07: lstore 3
      // 08: aload 0
      // 09: aload 2
      // 0a: astore 0
      // 0b: astore 2
      // 0c: ldc2_w -757613344203402153
      // 0f: lload 3
      // 10: pop2
      // 11: pop2
      // 12: invokestatic org/rusherhack/client/api/events/client/screen/EventScreen.Ϲ ()Ljava/lang/String;
      // 15: aload 0
      // 16: aload 2
      // 17: dup_x1
      // 18: aload 1
      // 19: aload 2
      // 1a: invokespecial org/rusherhack/core/event/type/EventCancellable.<init> ()V
      // 1d: putfield org/rusherhack/client/api/events/client/screen/EventScreen$Change.ë Lnet/minecraft/class_437;
      // 20: ldc2_w -757950627153385966
      // 23: lload 3
      // 24: pop2
      // 25: pop2
      // 26: putfield org/rusherhack/client/api/events/client/screen/EventScreen$Change.χ Lnet/minecraft/class_437;
      // 29: astore 5
      // 2b: aload 5
      // 2d: ifnull 67
      // 30: ldc2_w -757294432014445393
      // 33: lload 3
      // 34: pop2
      // 35: pop2
      // 36: invokestatic org/rusherhack/core/setting/Setting.ԉ ()Z
      // 39: ifeq 5d
      // 3c: goto 4c
      // 3f: ldc2_w -757493842656125870
      // 42: lload 3
      // 43: pop2
      // 44: pop2
      // 45: checkcast net/minecraft/class_151
      // 48: invokestatic org/rusherhack/client/api/events/client/screen/EventScreen$Change.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4b: athrow
      // 4c: bipush 0
      // 4d: goto 5e
      // 50: ldc2_w -757493842656125870
      // 53: lload 3
      // 54: pop2
      // 55: pop2
      // 56: checkcast net/minecraft/class_151
      // 59: invokestatic org/rusherhack/client/api/events/client/screen/EventScreen$Change.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5c: athrow
      // 5d: bipush 1
      // 5e: ldc2_w -757569203132832572
      // 61: lload 3
      // 62: pop2
      // 63: pop2
      // 64: invokestatic org/rusherhack/core/setting/Setting.Ǭ (Z)V
      // 67: return
   }

   @Override
   public Stage getStage() {
      return super.getStage();
   }

   public class_437 getFrom() {
      long var1 = a ^ 8783651980727L;
      long var10001 = 1567677025598172325L;
      return this.ë;
   }

   public class_437 getTo() {
      long var1 = a ^ 71423696064297L;
      long var10001 = -6964479635469726672L;
      return this.χ;
   }

   @Override
   public Stage getPreferredStage() {
      long var1 = a ^ 58536203225785L;
      long var10000 = 6543256698018525696L;
      return Stage.PRE;
   }

   public void setScreen(class_437 var1) {
      long var2 = a ^ 71652823081656L;
      long var10002 = -952454745271049823L;
      this.χ = var1;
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
      if (e[var4] != null) {
         return var4;
      } else {
         Object var5 = b[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 40;
               case 1 -> 26;
               case 2 -> 34;
               case 3 -> 12;
               case 4 -> 3;
               case 5 -> 50;
               case 6 -> 1;
               case 7 -> 59;
               case 8 -> 32;
               case 9 -> 29;
               case 10 -> 6;
               case 11 -> 17;
               case 12 -> 55;
               case 13 -> 18;
               case 14 -> 61;
               case 15 -> 42;
               case 16 -> 63;
               case 17 -> 22;
               case 18 -> 51;
               case 19 -> 57;
               case 20 -> 19;
               case 21 -> 4;
               case 22 -> 62;
               case 23 -> 35;
               case 24 -> 16;
               case 25 -> 5;
               case 26 -> 23;
               case 27 -> 53;
               case 28 -> 9;
               case 29 -> 24;
               case 30 -> 38;
               case 31 -> 25;
               case 32 -> 47;
               case 33 -> 58;
               case 34 -> 60;
               case 35 -> 30;
               case 36 -> 45;
               case 37 -> 54;
               case 38 -> 7;
               case 39 -> 15;
               case 40 -> 20;
               case 41 -> 39;
               case 42 -> 46;
               case 43 -> 36;
               case 44 -> 0;
               case 45 -> 37;
               case 46 -> 11;
               case 47 -> 48;
               case 48 -> 33;
               case 49 -> 52;
               case 50 -> 41;
               case 51 -> 44;
               case 52 -> 8;
               case 53 -> 31;
               case 54 -> 27;
               case 55 -> 56;
               case 56 -> 2;
               case 57 -> 49;
               case 58 -> 43;
               case 59 -> 10;
               case 60 -> 21;
               case 61 -> 14;
               case 62 -> 13;
               default -> 28;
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

            e[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void c() {
      b[0] = "+0c\u0018j\t7*aDp\u001d')*Uw\u000e!la@}\u00120lwBy\u001b!lWBy\u001b!";
      b[1] = "L\u001b};\r\u0003P\u0001\u007fg\u0017\u0017@\u00024v\u0013\u001fF\u0007n;\u001e\u0006JG\u007fc\u001a\u0018W\u001a4v\u0013\u001fF\u0007n;\f\u0015Q\f\u007f{Q3U\fta,\u0015Q\f\u007f{[5K\btr\u001a";
      b[2] = "\r\u001dIq4I\r\u001d^-8F\u0017V^38S\u0010'\tln";
      b[3] = "{$6s\u0016kg>4/\f\u007fw=\u007f>\u000blqx\"8\u0010j}86s7{`\"83\u0003";
      b[4] = boolean.class;
      e[4] = "java/lang/Boolean";
      b[5] = "\u0012(\u000faeK\u0012(\u0018=iD\bc\u0018#iQ\u000f\u0012Jz9";
      b[6] = "<Rlq\u0000T Hn-\u001a@0K%<\u001eH6N\u007fq\u0013Q:\u000en)\u0017O'S%<\u001eH6N\u007fq\u0001B!En1\\d%Ee+!B!En1";
      b[7] = "ElPCq\bNcA\f\f\u0010]dHE";
      b[8] = void.class;
      e[8] = "java/lang/Void";
      b[9] = "@#XQ\u0000)K,I\u001ea'@'MD";
      b[10] = "N]Z\"f\u0012\r\r\u000ew\u001cԨtWH'%\u0012K\u0003S(w)";
      b[11] = ".M7\u000e#N.\u0010l\u000eNÑ\u0017M7N1KiL1\u0005 ";
      b[12] = "\u0012\u000b\u0012A+KJSNy\u0010n64KFx\f\u0018K\u0013\u001e$";
      b[13] = "P(CJ\f\u0013\\,\u0015\u00075Ϛlm\u0013H\t@\nn\u0014]K+";
      b[14] = "e/\"bf\u001f&\u007fv7\u001cǀ_%0g%\u001f`q+hw$bd2t`Ifd90\u001c";
      b[15] = "\rr:ORf\r/aO?s4scXE~M.:\t[\u001a\u000f(mL[cRq<R?";
      b[16] = "5GJ&\fD5\u001a\u0011&aϷ\fGJf\u001eArFL-\u000f";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(e[var4]);
            b[var4] = var5;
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = e[var4];
         int var7 = var6.indexOf(8);
         Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = e(var12, var10, var11);
            if (var13 != null) {
               b[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = f(var14[var15], var10, var11);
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
               var12 = j(674535190649290L, 0L);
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = e[var4];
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
               b[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = j(674535190649290L, 0L);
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
               var23 = j(674535190649290L, 0L);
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
         if (var8 != 227 && var8 != 'S' && var8 != 238 && var8 != 'j') {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'F') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'r') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 227) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'S') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 238) {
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
         throw new RuntimeException("org/rusherhack/client/api/events/client/screen/EventScreen$Change" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
