package org.rusherhack.client.api.events.client.chat;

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
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class EventAddChat extends EventCancellable {
   private class_2561 ǵ;
   private static Setting[] ŏ;
   private static final long a = C_D10D50.a(3377666559682689768L, 5550207568088060091L, MethodHandles.lookup().lookupClass()).a(50735824835611L);
   private static final Object[] b = new Object[14];
   private static final String[] e = new String[14];

   public EventAddChat(class_2561 var1) {
      long var2 = a ^ 26315106147109L;
      long var8 = -8588597781805900273L;
      Ԕ();
      super();
      long var10003 = -8588710536370648558L;
      this.ǵ = var1;

      try {
         var8 = -8588875030414326231L;
         if (Setting.ԉ()) {
            c<"H">(new Setting[4], -8588540206786231113L, var2);
         }
      } catch (class_151 var5) {
         long var10001 = -8588736846050713341L;
         throw a(var5);
      }
   }

   public void setChatComponent(class_2561 var1) {
      long var2 = a ^ 90086998776831L;
      long var10002 = -4029451436931986744L;
      this.ǵ = var1;
   }

   public class_2561 getChatComponent() {
      long var1 = a ^ 15141883288936L;
      long var10001 = 5657611220998933599L;
      return this.ǵ;
   }

   public static void ѳ(Setting[] var0) {
      ŏ = var0;
   }

   public static Setting[] Ԕ() {
      return ŏ;
   }

   static {
      long var0 = a ^ 104183625077598L;
      c();
      long var10000 = -9172597699231656332L;
      if (Ԕ() != null) {
         c<"H">(new Setting[4], -9172661459759149876L, var0);
      }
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
               case 0 -> 53;
               case 1 -> 28;
               case 2 -> 13;
               case 3 -> 21;
               case 4 -> 37;
               case 5 -> 0;
               case 6 -> 16;
               case 7 -> 51;
               case 8 -> 55;
               case 9 -> 35;
               case 10 -> 33;
               case 11 -> 47;
               case 12 -> 12;
               case 13 -> 38;
               case 14 -> 42;
               case 15 -> 59;
               case 16 -> 50;
               case 17 -> 22;
               case 18 -> 7;
               case 19 -> 14;
               case 20 -> 4;
               case 21 -> 23;
               case 22 -> 24;
               case 23 -> 5;
               case 24 -> 3;
               case 25 -> 30;
               case 26 -> 45;
               case 27 -> 34;
               case 28 -> 56;
               case 29 -> 25;
               case 30 -> 57;
               case 31 -> 1;
               case 32 -> 39;
               case 33 -> 6;
               case 34 -> 32;
               case 35 -> 11;
               case 36 -> 61;
               case 37 -> 19;
               case 38 -> 29;
               case 39 -> 41;
               case 40 -> 9;
               case 41 -> 49;
               case 42 -> 46;
               case 43 -> 20;
               case 44 -> 63;
               case 45 -> 40;
               case 46 -> 8;
               case 47 -> 36;
               case 48 -> 17;
               case 49 -> 60;
               case 50 -> 43;
               case 51 -> 52;
               case 52 -> 26;
               case 53 -> 27;
               case 54 -> 31;
               case 55 -> 48;
               case 56 -> 15;
               case 57 -> 54;
               case 58 -> 2;
               case 59 -> 18;
               case 60 -> 10;
               case 61 -> 62;
               case 62 -> 58;
               default -> 44;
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
      b[0] = "l\u0015k\u001fO<p\u000fiCU(`\f\"RQ f\tx\u001f\\9jIiGX'w\u0014\"RQ f\tx\u001f^!b\u0013\"tK,m\u0013MUY\nk\u0006x";
      b[1] = "\u0010|\u0018,\u001bm9E\u00046\u00191#Q\u00145R $B\u0012p\u000f&?D\u001e0\u001bm\u0018U\u0003*\u0015-,\u000b";
      b[2] = void.class;
      e[2] = "java/lang/Void";
      b[3] = "%v\u001d\u0001cX\fO\u0001\u001ba\u0004\u0016[\u0011\u0018*\u0015\u0011H\u0017]w\u0013\nN\u001b\u001dcX-_\u0006\u0007m\u0018\u0019\u0001";
      b[4] = "!#V ]G!#A|QH;hAbQ]<\u0019\u0010;\u0006\u001f";
      b[5] = "\u000e\u000ei+)f\u0012\u0014kw3r\u0002\u0017 f4a\u0004R}`/g\b\u0012i+\bv\u0015\bgk<";
      b[6] = boolean.class;
      e[6] = "java/lang/Boolean";
      b[7] = ";L4\u001fp1;L#C|>!\u0007#]|+&vq\u0004,";
      b[8] = "g(k\u0007\u0006@l'zHgNg,~\u0012";
      b[9] = "A\u000b\u0004'i#\u0017\t\t:\u000fՆzGJ(d \u0007EF3aG";
      b[10] = ".ThL\u0019#2T:\"ƄBr\u00031@\u001d/,\u0005kC";
      b[11] = "t!i\"\u007fzh!;Lv\u001b.!8*v'mye.\u001f&.p2%#ev-6L";
      b[12] = "\u0004|jJc\u0007\u0018|8$ѸfY 9Oz^\u0018q,\u0014\u0003_\u001e k^x[\u001f36$";
      b[13] = ":bKO\u0013x&b\u0019!կ\u0019g>\u0018J\n!&o\r\u0011s";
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
               var12 = j(572662575061689L, 0L);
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
               var23 = j(572662575061689L, 0L);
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
               var23 = j(572662575061689L, 0L);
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
         if (var8 != 225 && var8 != 'v' && var8 != 244 && var8 != 243) {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'l') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'H') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 225) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'v') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 244) {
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
         throw new RuntimeException("org/rusherhack/client/api/events/client/chat/EventAddChat" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
