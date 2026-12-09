package org.rusherhack.core.event.type;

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
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public class EventCancellable extends Event {
   private boolean ȼ;
   private static String Ҽ;
   private static final long d = C_D10D50.a(5841526952817595248L, 4102047719889495324L, MethodHandles.lookup().lookupClass()).a(11354887817863L);
   private static final Object[] g = new Object[18];
   private static final String[] j = new String[18];

   public void setCancelled(boolean var1) {
      long var2 = d ^ 63208352543523L;
      long var10002 = 4534297218271452564L;
      this.ȼ = var1;
   }

   public EventCancellable() {
      long var1 = d ^ 139182085355684L;
      long var10000 = -762056586114410850L;
      Event.Ɂ();
      int var10002 = 2 & 5;
      super();
      boolean var10004 = true;
      long var10003 = -762717322694928877L;
      this.ȼ = (boolean)var10002;

      try {
         var10000 = -761699855740369712L;
         if (!Setting.ϓ()) {
            b<"F">(new Setting[1], -761780379379579294L, var1);
         }
      } catch (class_151 var4) {
         long var10001 = -761950638173294906L;
         throw b(var4);
      }
   }

   public boolean isCancelled() {
      long var1 = d ^ 101450107582446L;
      long var10001 = -5034907338026968743L;
      return this.ȼ;
   }

   public EventCancellable(Stage param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/core/event/type/EventCancellable.d J
      // 03: ldc2_w 22092072558094
      // 06: lxor
      // 07: lstore 2
      // 08: aload 0
      // 09: aload 1
      // 0a: astore 0
      // 0b: astore 1
      // 0c: ldc2_w 6036735623891906612
      // 0f: lload 2
      // 10: pop2
      // 11: pop2
      // 12: invokestatic org/rusherhack/core/event/type/Event.Ɂ ()[Lorg/rusherhack/core/setting/Setting;
      // 15: bipush 3
      // 16: bipush 4
      // 17: iand
      // 18: aload 1
      // 19: dup_x1
      // 1a: aload 0
      // 1b: invokespecial org/rusherhack/core/event/type/Event.<init> (Lorg/rusherhack/core/event/stage/Stage;)V
      // 1e: bipush 1
      // 1f: dup
      // 20: pop2
      // 21: ldc2_w 6034861024603664569
      // 24: lload 2
      // 25: pop2
      // 26: pop2
      // 27: putfield org/rusherhack/core/event/type/EventCancellable.ȼ Z
      // 2a: astore 4
      // 2c: aload 4
      // 2e: ifnonnull 68
      // 31: ldc2_w 6036948333703176826
      // 34: lload 2
      // 35: pop2
      // 36: pop2
      // 37: invokestatic org/rusherhack/core/setting/Setting.ϓ ()Z
      // 3a: ifeq 5e
      // 3d: goto 4d
      // 40: ldc2_w 6036911937511409772
      // 43: lload 2
      // 44: pop2
      // 45: pop2
      // 46: checkcast net/minecraft/class_151
      // 49: invokestatic org/rusherhack/core/event/type/EventCancellable.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4c: athrow
      // 4d: bipush 0
      // 4e: goto 5f
      // 51: ldc2_w 6036911937511409772
      // 54: lload 2
      // 55: pop2
      // 56: pop2
      // 57: checkcast net/minecraft/class_151
      // 5a: invokestatic org/rusherhack/core/event/type/EventCancellable.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5d: athrow
      // 5e: bipush 1
      // 5f: ldc2_w 6036823606254670970
      // 62: lload 2
      // 63: pop2
      // 64: pop2
      // 65: invokestatic org/rusherhack/core/setting/Setting.Ǭ (Z)V
      // 68: return
   }

   public static void ы(String var0) {
      Ҽ = var0;
   }

   public static String Ƣ() {
      return Ҽ;
   }

   static {
      long var0 = d ^ 137035802712019L;
      b();
      long var10000 = -2730310846146537282L;
      if (Ƣ() == null) {
         long var10001 = -2729965162060585550L;
         ы("tJBVUb");
      }
   }

   private static class_151 b(class_151 var0) {
      return var0;
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (j[var4] != null) {
         return var4;
      } else {
         Object var5 = g[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 10;
               case 1 -> 27;
               case 2 -> 32;
               case 3 -> 11;
               case 4 -> 52;
               case 5 -> 34;
               case 6 -> 2;
               case 7 -> 5;
               case 8 -> 43;
               case 9 -> 53;
               case 10 -> 40;
               case 11 -> 41;
               case 12 -> 1;
               case 13 -> 21;
               case 14 -> 13;
               case 15 -> 4;
               case 16 -> 46;
               case 17 -> 3;
               case 18 -> 22;
               case 19 -> 18;
               case 20 -> 54;
               case 21 -> 6;
               case 22 -> 48;
               case 23 -> 19;
               case 24 -> 57;
               case 25 -> 49;
               case 26 -> 12;
               case 27 -> 37;
               case 28 -> 29;
               case 29 -> 28;
               case 30 -> 58;
               case 31 -> 20;
               case 32 -> 47;
               case 33 -> 26;
               case 34 -> 50;
               case 35 -> 60;
               case 36 -> 42;
               case 37 -> 51;
               case 38 -> 63;
               case 39 -> 56;
               case 40 -> 24;
               case 41 -> 8;
               case 42 -> 38;
               case 43 -> 55;
               case 44 -> 33;
               case 45 -> 45;
               case 46 -> 30;
               case 47 -> 44;
               case 48 -> 39;
               case 49 -> 0;
               case 50 -> 25;
               case 51 -> 61;
               case 52 -> 16;
               case 53 -> 14;
               case 54 -> 59;
               case 55 -> 9;
               case 56 -> 35;
               case 57 -> 62;
               case 58 -> 15;
               case 59 -> 7;
               case 60 -> 36;
               case 61 -> 17;
               case 62 -> 23;
               default -> 31;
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

            j[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      g[0] = "MKTYkKQQV\u0005q_AR\u001d\u0014vLG\u0017V\u0001|PV\u0017G\u000ei[\f|E\u0012wJ";
      g[1] = "\u0004w1(\u0012$-N-2\u0010x7Z=1[i0I;t\u0006o+O74\u0012$\f^*.\u001cd8\u0000";
      g[2] = "+yBwn\u00137c@+t\u0007'`\u000b:s\u0014!%@/y\b0%Q l\u0003jNS<r\u0012\u0007jK:y\n(jG5y";
      g[3] = "\u0016c{\u000bPF\u0016clW\\I\f(lI\\\\\u000bY>\u0010\f";
      g[4] = "\u0006~c\u001f0\u001f\u001adaC*\u000b\ng*R-\u0018\f\"wT6\u001e\u0000bc\u001f\u0011\u000f\u001dxm_%";
      g[5] = boolean.class;
      j[5] = "java/lang/Boolean";
      g[6] = void.class;
      j[6] = "java/lang/Void";
      g[7] = "k8*`\u007f\n`7;/\u0002\u0012s02f";
      g[8] = "\u0017FYEnX>\u007fE_l\u0004$kU\\'\u0015#xS\u0019z\u00138~_YnX\u001foBC`\u0018+1";
      g[9] = "G`Km\u001a(LoZ\"{&Gd^x";
      g[10] = "j\u0019k\"L\u001fh\u0015gBɾ`7R&{P\u00031\u0002i 7";
      g[11] = "\u007fHD]\u0005{+\\\u0010CfƲF\u0011JM](w\u0016DI\u001a\u0018";
      g[12] = "Zgv\u0016wf\u000es\"\b\u0014oc9'Vlu\u0005<u\t\u007f\u0005Y=$\u0013dc\\o{\u0000\u0014";
      g[13] = "^)\"Z\nI\u001elp^{ǎe-;Z\u001aG\u001ez8G\u0000*Y\u007f9\u001cC\u001aT}$H{";
      g[14] = "\u000f\u0007R9T:\r\u000b^YղERL\u001f`H&T\u001cP;/y\u0005\u000f\u001fa\u001ft\u0007\u0012KY";
      g[15] = "kV7Y9p+\u0013e]HψPR.Y)~+\u0005-D3\u0013";
      g[16] = ")7\u0005R\u0015A}#QLvѡ\u0010n\u000bBM\u0012!i\u0005F\n\",:\u0012\u0010N\u0012!8\u000fDv";
      g[17] = ",6&e_\u0000x\"r{<ɗ\u0015i3a]\u000en>0|G";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = g[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(j[var4]);
            g[var4] = var5;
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = j[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               g[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     g[var4] = var13;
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
               var12 = f(636458275615090L, 0L);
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = j[var4];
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
               g[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f(636458275615090L, 0L);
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
                     g[var4] = var19;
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
               var23 = f(636458275615090L, 0L);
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
         if (var8 != 235 && var8 != 'A' && var8 != 164 && var8 != 227) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 231) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'F') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 235) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'A') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 164) {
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
         throw new RuntimeException("org/rusherhack/core/event/type/EventCancellable" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
