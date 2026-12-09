package org.rusherhack.client.api.events.network;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.UUID;
import net.minecraft.class_151;
import net.minecraft.class_640;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.event.type.Event;
import org.rusherhack.local.LocalAccess;

public final class EventPlayerConnection extends Event {
   private final String Г;
   private final EventPlayerConnection$Action Ɔ;
   private final UUID Ţ;
   @Nullable
   private final class_640 ҁ;
   private static final long a = C_D10D50.a(-8738250830280247408L, -6748016537143516350L, MethodHandles.lookup().lookupClass()).a(54937116794373L);
   private static final Object[] b = new Object[19];
   private static final String[] d = new String[19];

   public EventPlayerConnection$Action getAction() {
      long var1 = a ^ 58530038079318L;
      long var10001 = -5259975947553818863L;
      return this.Ɔ;
   }

   public UUID getUUID() {
      long var1 = a ^ 75042907684478L;
      long var10001 = -7624746324059952124L;
      return this.Ţ;
   }

   public EventPlayerConnection(EventPlayerConnection$Action param1, UUID param2, String param3, @Nullable class_640 param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/events/network/EventPlayerConnection.a J
      // 03: ldc2_w 9454631120700
      // 06: lxor
      // 07: lstore 5
      // 09: aload 0
      // 0a: aload 4
      // 0c: astore 0
      // 0d: astore 4
      // 0f: ldc2_w -8688386919067938945
      // 12: lload 5
      // 14: pop2
      // 15: pop2
      // 16: invokestatic org/rusherhack/client/api/events/network/EventPacket.î ()Ljava/lang/String;
      // 19: aload 0
      // 1a: aload 4
      // 1c: dup_x1
      // 1d: aload 3
      // 1e: aload 2
      // 1f: aload 4
      // 21: dup_x1
      // 22: aload 1
      // 23: aload 4
      // 25: invokespecial org/rusherhack/core/event/type/Event.<init> ()V
      // 28: putfield org/rusherhack/client/api/events/network/EventPlayerConnection.Ɔ Lorg/rusherhack/client/api/events/network/EventPlayerConnection$Action;
      // 2b: putfield org/rusherhack/client/api/events/network/EventPlayerConnection.Ţ Ljava/util/UUID;
      // 2e: putfield org/rusherhack/client/api/events/network/EventPlayerConnection.Г Ljava/lang/String;
      // 31: putfield org/rusherhack/client/api/events/network/EventPlayerConnection.ҁ Lnet/minecraft/class_640;
      // 34: astore 7
      // 36: aload 7
      // 38: ifnonnull 76
      // 3b: ldc2_w -8689001010414827615
      // 3e: lload 5
      // 40: pop2
      // 41: pop2
      // 42: invokestatic org/rusherhack/core/setting/Setting.ϓ ()Z
      // 45: ifeq 6b
      // 48: goto 59
      // 4b: ldc2_w -8689122214287978179
      // 4e: lload 5
      // 50: pop2
      // 51: pop2
      // 52: checkcast net/minecraft/class_151
      // 55: invokestatic org/rusherhack/client/api/events/network/EventPlayerConnection.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 58: athrow
      // 59: bipush 0
      // 5a: goto 6c
      // 5d: ldc2_w -8689122214287978179
      // 60: lload 5
      // 62: pop2
      // 63: pop2
      // 64: checkcast net/minecraft/class_151
      // 67: invokestatic org/rusherhack/client/api/events/network/EventPlayerConnection.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6a: athrow
      // 6b: bipush 1
      // 6c: ldc2_w -8688121511477594956
      // 6f: lload 5
      // 71: pop2
      // 72: pop2
      // 73: invokestatic org/rusherhack/core/setting/Setting.Ǭ (Z)V
      // 76: return
   }

   public String getName() {
      long var1 = a ^ 85845460143068L;
      long var10001 = 2561862852111269995L;
      return this.Г;
   }

   @Nullable
   public class_640 getPlayerInfo() {
      long var1 = a ^ 120235438010286L;
      long var10001 = 576241362568629655L;
      return this.ҁ;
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
               case 0 -> 26;
               case 1 -> 30;
               case 2 -> 20;
               case 3 -> 33;
               case 4 -> 5;
               case 5 -> 54;
               case 6 -> 1;
               case 7 -> 53;
               case 8 -> 42;
               case 9 -> 41;
               case 10 -> 13;
               case 11 -> 45;
               case 12 -> 37;
               case 13 -> 29;
               case 14 -> 40;
               case 15 -> 8;
               case 16 -> 52;
               case 17 -> 31;
               case 18 -> 49;
               case 19 -> 32;
               case 20 -> 50;
               case 21 -> 6;
               case 22 -> 44;
               case 23 -> 4;
               case 24 -> 23;
               case 25 -> 56;
               case 26 -> 7;
               case 27 -> 12;
               case 28 -> 16;
               case 29 -> 2;
               case 30 -> 21;
               case 31 -> 17;
               case 32 -> 28;
               case 33 -> 43;
               case 34 -> 47;
               case 35 -> 51;
               case 36 -> 57;
               case 37 -> 63;
               case 38 -> 27;
               case 39 -> 62;
               case 40 -> 15;
               case 41 -> 59;
               case 42 -> 10;
               case 43 -> 25;
               case 44 -> 48;
               case 45 -> 36;
               case 46 -> 39;
               case 47 -> 58;
               case 48 -> 46;
               case 49 -> 9;
               case 50 -> 38;
               case 51 -> 19;
               case 52 -> 14;
               case 53 -> 60;
               case 54 -> 0;
               case 55 -> 35;
               case 56 -> 34;
               case 57 -> 22;
               case 58 -> 18;
               case 59 -> 24;
               case 60 -> 11;
               case 61 -> 3;
               case 62 -> 55;
               default -> 61;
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
      b[0] = "XTby\u001c\u0018DN`%\u0006\fTM+4\u0002\u0004RHqy\u000f\u001d^\b`!\u000b\u0003CU+9\u000b\u0019@Iw<@(ACk#>\u0001V_`%-\u0002YH`4\u001a\u0004XH";
      b[1] = "x4J\u001b8\\f<PTC|[\u0011";
      b[2] = "\u0005\u0006$w\u0015s\u0019\u001c&+\u000fg\t\u001fm:\u000bo\u000f\u001a7w\u0006v\u0003Z&/\u0002h\u001e\u0007m7\u0002r\u001d\u001b12IC\u001c\u0011--7g\t\u001f&-";
      b[3] = "P%\u0007:X;[*\u0016u%#H-\u001f<";
      b[4] = "\u00064WMM\u0003\u001a.U\u0011W\u0017\n-\u001e\u0000P\u0004\fhC\u0006K\u0002\u0000(WMl\u0013\u001d2Y\rX";
      b[5] = boolean.class;
      d[5] = "java/lang/Boolean";
      b[6] = void.class;
      d[6] = "java/lang/Void";
      b[7] = "%\u0011?x'5%\u0011($+:?Z(:+/8+zc{";
      b[8] = "X>]Q\u0006%X>J\r\n*BuJ\u0013\n?E\u0004\u001fK[";
      b[9] = "' 9\u0004fe;:;X|q+9pIxy-<*\u0004u`!|;\\q~<!pDqd?=,A:U>70^D|)+;XW\u007f&<;I`y'<zkwd!=0";
      b[10] = "df@\u001d?coiQR^mdbU\b";
      b[11] = "a)\u001e\u0018\fO&:\u001e\u0018v\u0091X}\u001c\u0012\u0006\u00072~\u001fINw";
      b[12] = "?\u001f|+7WxTrTҎn>_w;e\u001f;\u0016}$";
      b[13] = "8\f\u001cPJ\u0017\u007fG\u0012/Đ.=\u000e\bL\u001c\u001f8V\nC";
      b[14] = "r\u000eM@\u0014{5EC?пBtMAOT(wN\u001a\u0007";
      b[15] = "eUM\u001a\u0010o \u0003S\u0015oƶ^\u0002M\u001fVi,P^\u001b\u0013Rb\u0006L\fV/3RV\u001fo";
      b[16] = "\u001e\bk#.\u0012[^u,Qϴ%_k&h\u0014W\rx\"-/";
      b[17] = "_\u00044\u00015\u0005\u0018O:~l<_Bd\u000fuZ\u0013E#D\u0005\u0000\u001c\u0007/\u000ecL\u001b@d~";
      b[18] = "\u001fG?a~jX\f1\u001eǀS\u001d\u0013:%)3RAea";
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
               var12 = f(739874296746014L, 0L);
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
               var23 = f(739874296746014L, 0L);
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
               var23 = f(739874296746014L, 0L);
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
         if (var8 != 205 && var8 != 199 && var8 != 'X' && var8 != 'g') {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'r') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'n') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 205) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 199) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'X') {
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
         throw new RuntimeException("org/rusherhack/client/api/events/network/EventPlayerConnection" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
