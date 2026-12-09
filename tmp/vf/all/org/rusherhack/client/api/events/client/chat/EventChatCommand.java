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
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.local.LocalAccess;

public final class EventChatCommand extends EventCancellable {
   private String ͺ;
   private static final long a = C_D10D50.a(571232655971947880L, 1917267561212827951L, MethodHandles.lookup().lookupClass()).a(153911784459169L);
   private static final Object[] b = new Object[14];
   private static final String[] e = new String[14];

   public String getCommand() {
      long var1 = a ^ 91489568484374L;
      long var10001 = 5900408293812077137L;
      return this.ͺ;
   }

   public void setCommand(String var1) {
      long var2 = a ^ 134942441770249L;
      long var10002 = 3530082806296503118L;
      this.ͺ = var1;
   }

   public EventChatCommand(String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/events/client/chat/EventChatCommand.a J
      // 03: ldc2_w 134157007467515
      // 06: lxor
      // 07: lstore 2
      // 08: aload 0
      // 09: aload 1
      // 0a: astore 0
      // 0b: astore 1
      // 0c: ldc2_w -8210337581794780183
      // 0f: lload 2
      // 10: pop2
      // 11: pop2
      // 12: invokestatic org/rusherhack/client/api/events/client/chat/EventAddChat.Ԕ ()[Lorg/rusherhack/core/setting/Setting;
      // 15: aload 0
      // 16: aload 1
      // 17: dup_x1
      // 18: invokespecial org/rusherhack/core/event/type/EventCancellable.<init> ()V
      // 1b: ldc2_w -8210238993597669956
      // 1e: lload 2
      // 1f: pop2
      // 20: pop2
      // 21: putfield org/rusherhack/client/api/events/client/chat/EventChatCommand.ͺ Ljava/lang/String;
      // 24: astore 4
      // 26: aload 4
      // 28: ifnull 62
      // 2b: ldc2_w -8210414096697343311
      // 2e: lload 2
      // 2f: pop2
      // 30: pop2
      // 31: invokestatic org/rusherhack/core/setting/Setting.ϓ ()Z
      // 34: ifeq 58
      // 37: goto 47
      // 3a: ldc2_w -8210603669695450425
      // 3d: lload 2
      // 3e: pop2
      // 3f: pop2
      // 40: checkcast net/minecraft/class_151
      // 43: invokestatic org/rusherhack/client/api/events/client/chat/EventChatCommand.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 46: athrow
      // 47: bipush 0
      // 48: goto 59
      // 4b: ldc2_w -8210603669695450425
      // 4e: lload 2
      // 4f: pop2
      // 50: pop2
      // 51: checkcast net/minecraft/class_151
      // 54: invokestatic org/rusherhack/client/api/events/client/chat/EventChatCommand.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 57: athrow
      // 58: bipush 1
      // 59: ldc2_w -8210356053545486892
      // 5c: lload 2
      // 5d: pop2
      // 5e: pop2
      // 5f: invokestatic org/rusherhack/core/setting/Setting.Ǭ (Z)V
      // 62: return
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
               case 0 -> 57;
               case 1 -> 5;
               case 2 -> 38;
               case 3 -> 55;
               case 4 -> 10;
               case 5 -> 4;
               case 6 -> 0;
               case 7 -> 16;
               case 8 -> 21;
               case 9 -> 28;
               case 10 -> 26;
               case 11 -> 51;
               case 12 -> 33;
               case 13 -> 39;
               case 14 -> 58;
               case 15 -> 53;
               case 16 -> 46;
               case 17 -> 15;
               case 18 -> 62;
               case 19 -> 36;
               case 20 -> 19;
               case 21 -> 35;
               case 22 -> 32;
               case 23 -> 40;
               case 24 -> 30;
               case 25 -> 42;
               case 26 -> 48;
               case 27 -> 63;
               case 28 -> 44;
               case 29 -> 22;
               case 30 -> 52;
               case 31 -> 23;
               case 32 -> 12;
               case 33 -> 24;
               case 34 -> 59;
               case 35 -> 61;
               case 36 -> 54;
               case 37 -> 37;
               case 38 -> 27;
               case 39 -> 14;
               case 40 -> 34;
               case 41 -> 41;
               case 42 -> 17;
               case 43 -> 25;
               case 44 -> 6;
               case 45 -> 7;
               case 46 -> 18;
               case 47 -> 11;
               case 48 -> 43;
               case 49 -> 50;
               case 50 -> 49;
               case 51 -> 47;
               case 52 -> 2;
               case 53 -> 8;
               case 54 -> 29;
               case 55 -> 3;
               case 56 -> 1;
               case 57 -> 60;
               case 58 -> 56;
               case 59 -> 31;
               case 60 -> 13;
               case 61 -> 45;
               case 62 -> 20;
               default -> 9;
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
      b[0] = "\u0014(q2S.\b2snI:\u001818\u007fM2\u001e4b2@+\u0012tsjD5\u000f)8\u007fM2\u001e4b2B3\u001a.8YW>\u0015.Ut@/85{q@5\u001f";
      b[1] = "583~nn>7\"1\u0013v-0+x";
      b[2] = "@\f4E#2@\f#\u0019/=ZG#\u0007/(]6q^\u007f";
      b[3] = "jt\u00163Zdvn\u0014o@pfm_~Gc`(\u0002x\\elh\u00163{tqr\u0018sO";
      b[4] = boolean.class;
      e[4] = "java/lang/Boolean";
      b[5] = void.class;
      e[5] = "java/lang/Void";
      b[6] = "\u001c;l\b\u001d \u0000!nT\u00074\u0010\"%E\u0003<\u0016'\u007f\b\u000e%\u001agnP\n;\u0007:%E\u0003<\u0016'\u007f\b\f=\u0012=%c\u00190\u001d=JB\u000b\u0016\u001b(\u007f";
      b[7] = "\u000b/m,\u0005b\"\u0016q6\u0007>8\u0002a5L/?\u0011gp\u0011)$\u0017k0\u0005b\u0003\u0006v*\u000b\"7X";
      b[8] = "@]ecI\u001fKRt,(\u0011@Ypv";
      b[9] = "1\u0007\\7\u0000\u00019\u0003OM\u00070c\u000fY7\u000e\u000e(Q\u0000vn\t5\tJ-PBkP\u000bM";
      b[10] = "%t7UB5xj\u007f]xƽ\u001f)v\u000f\u00065 n6\f\u001bY$h$\u0000I<{#tTx";
      b[11] = "\\\u0015Y\u0015\"P\u0001\u000b\u0011\u001d\u0018ϧfH\u0018OfPY\u000fXL{<";
      b[12] = "<AqKq\u00194Eb1ͭ((\\b\n/\u0011:\u001de";
      b[13] = "!dz&ua\u007fvk~\u0014Ղ\u001d0f,h#-uuvf^";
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
               var12 = j(579508013780778L, 0L);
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
               var23 = j(579508013780778L, 0L);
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
               var23 = j(579508013780778L, 0L);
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
         if (var8 != 200 && var8 != 195 && var8 != 'U' && var8 != 201) {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 218) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'h') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 200) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 195) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'U') {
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
         throw new RuntimeException("org/rusherhack/client/api/events/client/chat/EventChatCommand" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
