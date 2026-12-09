package org.rusherhack.client.api.events.client.input;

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
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.local.LocalAccess;

public final class EventKeyboard extends EventCancellable {
   private final int Ղ;
   private final int Ǒ;
   private final int Ȗ;
   private final int Σ;
   private static final long a = C_D10D50.a(1144810354323568994L, -8996033272477773749L, MethodHandles.lookup().lookupClass()).a(173015902861384L);
   private static final Object[] b = new Object[17];
   private static final String[] e = new String[17];

   public int getKey() {
      long var1 = a ^ 121620049767179L;
      long var10001 = 5044330553606265023L;
      return this.Σ;
   }

   @Override
   public Stage getStage() {
      return super.getStage();
   }

   public int getAction() {
      long var1 = a ^ 128060304130660L;
      long var10001 = 8029583859616955260L;
      return this.Ǒ;
   }

   public EventKeyboard(int param1, int param2, int param3, int param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/events/client/input/EventKeyboard.a J
      // 03: ldc2_w 16431606023189
      // 06: lxor
      // 07: lstore 5
      // 09: aload 0
      // 0a: iload 4
      // 0c: istore 0
      // 0d: astore 4
      // 0f: ldc2_w 2961208308062682622
      // 12: lload 5
      // 14: pop2
      // 15: pop2
      // 16: invokestatic org/rusherhack/client/api/events/client/input/EventMouse.ϋ ()[I
      // 19: iload 0
      // 1a: aload 4
      // 1c: dup_x1
      // 1d: iload 3
      // 1e: iload 2
      // 1f: aload 4
      // 21: dup_x1
      // 22: iload 1
      // 23: aload 4
      // 25: invokespecial org/rusherhack/core/event/type/EventCancellable.<init> ()V
      // 28: putfield org/rusherhack/client/api/events/client/input/EventKeyboard.Σ I
      // 2b: putfield org/rusherhack/client/api/events/client/input/EventKeyboard.Ȗ I
      // 2e: putfield org/rusherhack/client/api/events/client/input/EventKeyboard.Ǒ I
      // 31: putfield org/rusherhack/client/api/events/client/input/EventKeyboard.Ղ I
      // 34: astore 7
      // 36: aload 7
      // 38: ifnull 76
      // 3b: ldc2_w 2962968423863648551
      // 3e: lload 5
      // 40: pop2
      // 41: pop2
      // 42: invokestatic org/rusherhack/core/setting/Setting.ϓ ()Z
      // 45: ifeq 6b
      // 48: goto 59
      // 4b: ldc2_w 2962852515663067215
      // 4e: lload 5
      // 50: pop2
      // 51: pop2
      // 52: checkcast net/minecraft/class_151
      // 55: invokestatic org/rusherhack/client/api/events/client/input/EventKeyboard.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 58: athrow
      // 59: bipush 0
      // 5a: goto 6c
      // 5d: ldc2_w 2962852515663067215
      // 60: lload 5
      // 62: pop2
      // 63: pop2
      // 64: checkcast net/minecraft/class_151
      // 67: invokestatic org/rusherhack/client/api/events/client/input/EventKeyboard.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6a: athrow
      // 6b: bipush 1
      // 6c: ldc2_w 2963086824225847333
      // 6f: lload 5
      // 71: pop2
      // 72: pop2
      // 73: invokestatic org/rusherhack/core/setting/Setting.Ǭ (Z)V
      // 76: return
   }

   public int getScanCode() {
      long var1 = a ^ 136835822146124L;
      long var10001 = 4559429268011513778L;
      return this.Ȗ;
   }

   public int getModifiers() {
      long var1 = a ^ 16756334920761L;
      long var10001 = 7580649857414735353L;
      return this.Ղ;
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
               case 0 -> 56;
               case 1 -> 24;
               case 2 -> 22;
               case 3 -> 36;
               case 4 -> 31;
               case 5 -> 0;
               case 6 -> 55;
               case 7 -> 39;
               case 8 -> 49;
               case 9 -> 8;
               case 10 -> 51;
               case 11 -> 6;
               case 12 -> 7;
               case 13 -> 12;
               case 14 -> 61;
               case 15 -> 59;
               case 16 -> 11;
               case 17 -> 26;
               case 18 -> 25;
               case 19 -> 16;
               case 20 -> 32;
               case 21 -> 50;
               case 22 -> 30;
               case 23 -> 52;
               case 24 -> 53;
               case 25 -> 47;
               case 26 -> 14;
               case 27 -> 3;
               case 28 -> 43;
               case 29 -> 62;
               case 30 -> 58;
               case 31 -> 28;
               case 32 -> 13;
               case 33 -> 44;
               case 34 -> 33;
               case 35 -> 45;
               case 36 -> 4;
               case 37 -> 23;
               case 38 -> 35;
               case 39 -> 19;
               case 40 -> 9;
               case 41 -> 17;
               case 42 -> 63;
               case 43 -> 18;
               case 44 -> 38;
               case 45 -> 37;
               case 46 -> 54;
               case 47 -> 1;
               case 48 -> 15;
               case 49 -> 27;
               case 50 -> 57;
               case 51 -> 5;
               case 52 -> 41;
               case 53 -> 29;
               case 54 -> 42;
               case 55 -> 48;
               case 56 -> 21;
               case 57 -> 10;
               case 58 -> 40;
               case 59 -> 46;
               case 60 -> 34;
               case 61 -> 20;
               case 62 -> 2;
               default -> 60;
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
      b[0] = "RZsv@}N@q*Zi^C:;^aXF`vSxT\u0006q.WfI[:;^aXF`v[fM]`vw~XF`\u0013Wq_Gu*V";
      b[1] = int.class;
      e[1] = "java/lang/Integer";
      b[2] = "4,95;|4,.i7s.g.w7f)\u0016|.g";
      b[3] = "%WA(\t`9MCt\u0013t)N\be\u0014g/\u000bUc\u000fa#KA((p>QOh\u001c";
      b[4] = boolean.class;
      e[4] = "java/lang/Boolean";
      b[5] = void.class;
      e[5] = "java/lang/Void";
      b[6] = "ix)W\u00151ub+\u000b\u000f%ea`\u001a\u000b-cd:W\u00064o$+\u000f\u0002*ry`\u001a\u000b-cd:W\u000e*v\u007f:W\"2cd:4\b1uo";
      b[7] = ":q";
      b[8] = "\u001e@e\u000e9\f\u0015OtAX\u0002\u001eDp\u001b";
      b[9] = "w~B\u0007?Qj-Gji1,cF\u001byOt}D\u0014\u0000\bjw\\\u0013~PtuSj";
      b[10] = "$|\u001d6w\u0001|x\u001fl\u0016Ǚ\u001ez\u0014:tC/!\u001dj+=\"y\u0007+wWn#\u00158\u0016";
      b[11] = "li{*'\r4mypFϪVor&$Og4{v{1";
      b[12] = "0`K\u000b2m-3NfΦ\rk=[\u001b3v3}\u001b]";
      b[13] = "zi\u001bf@5g:\u001e\u000bɡU!4\u000bvA.ytK0";
      b[14] = "pF\u001f%[tm\u0015\u001aHԮ\u0014+\u001b\u000f5Zos[Os";
      b[15] = "Hg\u007f|I\u000fU4z\u0011Ưo\u0013:olH\u0014Kz/*";
      b[16] = "{#@nX\u0010:'\u0004/fϬG C&[E9\"Fh\u000f/";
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
               var12 = j(599427790677009L, 0L);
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
               var23 = j(599427790677009L, 0L);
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
               var23 = j(599427790677009L, 0L);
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
         if (var8 != 250 && var8 != 199 && var8 != 244 && var8 != 249) {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 218) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'm') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 250) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 199) {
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
         throw new RuntimeException("org/rusherhack/client/api/events/client/input/EventKeyboard" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
