package org.rusherhack.client.api.events.client.internal;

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
import org.rusherhack.core.notification.NotificationType;
import org.rusherhack.local.LocalAccess;

public final class EventNotification extends EventCancellable {
   private final boolean ӛ;
   private final NotificationType ǔ;
   private final class_2561 Ñ;
   private final boolean Մ;
   private static String[] թ;
   private static final long a = C_D10D50.a(-7812049528924600157L, -7674161103217094745L, MethodHandles.lookup().lookupClass()).a(91295629594651L);
   private static final Object[] b = new Object[19];
   private static final String[] e = new String[19];

   public EventNotification(NotificationType param1, class_2561 param2, boolean param3, boolean param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/events/client/internal/EventNotification.a J
      // 03: ldc2_w 134746593203693
      // 06: lxor
      // 07: lstore 5
      // 09: aload 0
      // 0a: iload 4
      // 0c: istore 0
      // 0d: astore 4
      // 0f: ldc2_w 5990215789859254053
      // 12: lload 5
      // 14: pop2
      // 15: pop2
      // 16: invokestatic org/rusherhack/client/api/events/client/internal/EventNotification.ǧ ()[Ljava/lang/String;
      // 19: iload 0
      // 1a: aload 4
      // 1c: dup_x1
      // 1d: iload 3
      // 1e: aload 2
      // 1f: aload 4
      // 21: dup_x1
      // 22: aload 1
      // 23: aload 4
      // 25: invokespecial org/rusherhack/core/event/type/EventCancellable.<init> ()V
      // 28: putfield org/rusherhack/client/api/events/client/internal/EventNotification.ǔ Lorg/rusherhack/core/notification/NotificationType;
      // 2b: putfield org/rusherhack/client/api/events/client/internal/EventNotification.Ñ Lnet/minecraft/class_2561;
      // 2e: putfield org/rusherhack/client/api/events/client/internal/EventNotification.Մ Z
      // 31: putfield org/rusherhack/client/api/events/client/internal/EventNotification.ӛ Z
      // 34: astore 7
      // 36: aload 7
      // 38: ifnull 76
      // 3b: ldc2_w 5991653563975116908
      // 3e: lload 5
      // 40: pop2
      // 41: pop2
      // 42: invokestatic org/rusherhack/core/setting/Setting.ϓ ()Z
      // 45: ifeq 6b
      // 48: goto 59
      // 4b: ldc2_w 5991754713397211911
      // 4e: lload 5
      // 50: pop2
      // 51: pop2
      // 52: checkcast net/minecraft/class_151
      // 55: invokestatic org/rusherhack/client/api/events/client/internal/EventNotification.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 58: athrow
      // 59: bipush 0
      // 5a: goto 6c
      // 5d: ldc2_w 5991754713397211911
      // 60: lload 5
      // 62: pop2
      // 63: pop2
      // 64: checkcast net/minecraft/class_151
      // 67: invokestatic org/rusherhack/client/api/events/client/internal/EventNotification.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6a: athrow
      // 6b: bipush 1
      // 6c: ldc2_w 5991574642382391759
      // 6f: lload 5
      // 71: pop2
      // 72: pop2
      // 73: invokestatic org/rusherhack/core/setting/Setting.Ǭ (Z)V
      // 76: return
   }

   public NotificationType getType() {
      long var1 = a ^ 30232310784430L;
      long var10001 = -1773112637598330937L;
      return this.ǔ;
   }

   public class_2561 getText() {
      long var1 = a ^ 55179357759832L;
      long var10001 = 8040061676171720172L;
      return this.Ñ;
   }

   public boolean isChat() {
      long var1 = a ^ 51009990618789L;
      long var10001 = 2913819240050514286L;
      return this.Մ;
   }

   public boolean isHud() {
      long var1 = a ^ 106865379690498L;
      long var10001 = 1066848015596091883L;
      return this.ӛ;
   }

   public static void Ƨ(String[] var0) {
      թ = var0;
   }

   public static String[] ǧ() {
      return թ;
   }

   static {
      long var0 = a ^ 120380391499024L;
      c();
      long var10000 = -2027584701437009960L;
      if (ǧ() != null) {
         c<"î">(new String[1], -2028014475117615659L, var0);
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
               case 0 -> 63;
               case 1 -> 37;
               case 2 -> 12;
               case 3 -> 31;
               case 4 -> 54;
               case 5 -> 4;
               case 6 -> 60;
               case 7 -> 25;
               case 8 -> 16;
               case 9 -> 59;
               case 10 -> 1;
               case 11 -> 38;
               case 12 -> 53;
               case 13 -> 50;
               case 14 -> 48;
               case 15 -> 62;
               case 16 -> 40;
               case 17 -> 0;
               case 18 -> 7;
               case 19 -> 10;
               case 20 -> 21;
               case 21 -> 26;
               case 22 -> 24;
               case 23 -> 43;
               case 24 -> 32;
               case 25 -> 51;
               case 26 -> 9;
               case 27 -> 19;
               case 28 -> 44;
               case 29 -> 2;
               case 30 -> 29;
               case 31 -> 45;
               case 32 -> 58;
               case 33 -> 5;
               case 34 -> 41;
               case 35 -> 55;
               case 36 -> 23;
               case 37 -> 30;
               case 38 -> 14;
               case 39 -> 34;
               case 40 -> 20;
               case 41 -> 18;
               case 42 -> 13;
               case 43 -> 15;
               case 44 -> 35;
               case 45 -> 11;
               case 46 -> 3;
               case 47 -> 42;
               case 48 -> 47;
               case 49 -> 22;
               case 50 -> 27;
               case 51 -> 61;
               case 52 -> 49;
               case 53 -> 52;
               case 54 -> 46;
               case 55 -> 8;
               case 56 -> 57;
               case 57 -> 56;
               case 58 -> 17;
               case 59 -> 36;
               case 60 -> 28;
               case 61 -> 39;
               case 62 -> 33;
               default -> 6;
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
      b[0] = "0'p\u001b~\t,=rGd\u001d<>9V`\u0015:;c\u001bm\f6{rCi\u0012+&9V`\u0015:;c\u001be\u0012+0e[m\u0010q\u0010aPb\b\u0011:c\\j\u0015<4c\\c\u0012";
      b[1] = boolean.class;
      e[1] = "java/lang/Boolean";
      b[2] = "\f4B\u0019\u001cky\u0014I\u0016\r$\u0004\fZ\u0011\u0004ml";
      b[3] = void.class;
      e[3] = "java/lang/Void";
      b[4] = "-o5Bo*XO>M~e%W-Jw,M";
      b[5] = "kFz_YCw\\x\u0003CWg_3\u0012DDa\u001an\u0014_BmZz_xSp@t\u001fL";
      b[6] = "tT\u0016!:\ttT\u0001}6\u0006n\u001f\u0001c6\u0013inS:f";
      b[7] = "CV\u0010\u00115ZCV\u0007M9UY\u001d\u0007S9@^lV\nn\u0002";
      b[8] = "$C\u0012D\u007f+8Y\u0010\u0018e?(Z[\tb,.\u001f\u001b\u0005y7-X\u0016\u000by7$_[$b*\"W\u001c\tl*\"^\u001b>t..";
      b[9] = "lk\u0012g\u001eygd\u0003(\u007fwlo\u0007r";
      b[10] = "Y35=&\u0002\rq<Tԗ|K%ko8\u0004\f5i";
      b[11] = "O}`Sa\u0012\u001b?i:ǀl\u001e??Zc\u0007Bxd\\";
      b[12] = "d$(B#!0f!+Ǳ_05/A5%w!4O^eo'/V;524-+";
      b[13] = "Lm{W. \u0016i=G\u0013Ƽwwi\u0013(;\u000f0y\u0011\u0013b\u0013sgUv2N`e(";
      b[14] = "28\n[RJh<LKoϩ\t\"\u0018\u001fTQqe\b\u001do";
      b[15] = "\u0013%\u001f|QpGg\u0016\u0015E\u000e@n\u001eoE7\u0018d\u0005m,2M;\u0000|\u0015jG \u0002\u0015";
      b[16] = "&\u0011\u007f\u0004+grSvm҅\u00194\u0007!V5as\u0017#";
      b[17] = "cw:?_\u0004753Vûz1m2nI@}q'n";
      b[18] = ";)\u0003=:!ok\nTƨ_o8\u0004>,%(,\u001f0G";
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
               var12 = j(687827772550721L, 0L);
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
               var23 = j(687827772550721L, 0L);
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
               var23 = j(687827772550721L, 0L);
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
         if (var8 != 'q' && var8 != 232 && var8 != 219 && var8 != 164) {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'P') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 238) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'q') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 232) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 219) {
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
         throw new RuntimeException("org/rusherhack/client/api/events/client/internal/EventNotification" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
