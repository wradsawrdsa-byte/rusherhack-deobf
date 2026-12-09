package org.rusherhack.client.api.ui.notification;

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
import org.rusherhack.client.api.render.IRenderable2D;
import org.rusherhack.client.api.utils.ChatUtils;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.interfaces.IClickable;
import org.rusherhack.core.notification.NotificationType;
import org.rusherhack.core.notification.type.LivingNotification;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public abstract class RenderableNotification extends LivingNotification implements IRenderable2D, IClickable {
   private final class_2561 ɹ;
   private static String[] š;
   private static final long a = C_D10D50.a(-6142916172664683908L, -7440380521814019901L, MethodHandles.lookup().lookupClass()).a(123241483125203L);
   private static final Object[] p = new Object[15];
   private static final String[] q = new String[15];

   public RenderableNotification(String var1, NotificationType var2, int var3) {
      this(class_2561.method_43470(var1), var2, var3);
   }

   public class_2561 getComponent() {
      long var1 = a ^ 47648998280498L;
      long var10001 = -7378092702158115652L;
      return this.ɹ;
   }

   public RenderableNotification(class_2561 param1, NotificationType param2, int param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/ui/notification/RenderableNotification.a J
      // 03: ldc2_w 115095177958513
      // 06: lxor
      // 07: lstore 4
      // 09: aload 0
      // 0a: aload 1
      // 0b: astore 0
      // 0c: astore 1
      // 0d: ldc2_w -4550801260614324690
      // 10: lload 4
      // 12: pop2
      // 13: pop2
      // 14: invokestatic org/rusherhack/client/api/ui/notification/RenderableNotification.ӥ ()[Ljava/lang/String;
      // 17: aload 0
      // 18: aload 1
      // 19: dup_x1
      // 1a: aload 0
      // 1b: invokeinterface net/minecraft/class_2561.getString ()Ljava/lang/String; 1
      // 20: invokestatic org/rusherhack/client/api/utils/ChatUtils.stripFormatting (Ljava/lang/String;)Ljava/lang/String;
      // 23: aload 2
      // 24: iload 3
      // 25: invokespecial org/rusherhack/core/notification/type/LivingNotification.<init> (Ljava/lang/String;Lorg/rusherhack/core/notification/NotificationType;I)V
      // 28: putfield org/rusherhack/client/api/ui/notification/RenderableNotification.ɹ Lnet/minecraft/class_2561;
      // 2b: astore 6
      // 2d: aload 6
      // 2f: ifnonnull 6d
      // 32: ldc2_w -4550574882227565304
      // 35: lload 4
      // 37: pop2
      // 38: pop2
      // 39: invokestatic org/rusherhack/core/setting/Setting.ԉ ()Z
      // 3c: ifeq 62
      // 3f: goto 50
      // 42: ldc2_w -4550398012267090746
      // 45: lload 4
      // 47: pop2
      // 48: pop2
      // 49: checkcast net/minecraft/class_151
      // 4c: invokestatic org/rusherhack/client/api/ui/notification/RenderableNotification.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4f: athrow
      // 50: bipush 0
      // 51: goto 63
      // 54: ldc2_w -4550398012267090746
      // 57: lload 4
      // 59: pop2
      // 5a: pop2
      // 5b: checkcast net/minecraft/class_151
      // 5e: invokestatic org/rusherhack/client/api/ui/notification/RenderableNotification.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 61: athrow
      // 62: bipush 1
      // 63: ldc2_w -4550864143284128232
      // 66: lload 4
      // 68: pop2
      // 69: pop2
      // 6a: invokestatic org/rusherhack/core/setting/Setting.Ǭ (Z)V
      // 6d: return
   }

   public RenderableNotification(String var1, NotificationType var2) {
      this(class_2561.method_43470(var1), var2);
   }

   public RenderableNotification(class_2561 var1, NotificationType var2) {
      long var3 = a ^ 135965828955173L;
      long var9 = -1689873119236077958L;
      ӥ();
      super(ChatUtils.stripFormatting(var1.getString()), var2);
      this.ɹ = var1;

      try {
         var9 = -1689677494004751012L;
         if (Setting.ԉ()) {
            e<"W">(new String[1], -1689482466627302985L, var3);
         }
      } catch (class_151 var6) {
         long var10001 = -1689502861690403694L;
         throw b(var6);
      }
   }

   public static void շ(String[] var0) {
      š = var0;
   }

   public static String[] ӥ() {
      return š;
   }

   static {
      long var0 = a ^ 91323165639826L;
      c();
      long var10000 = 5781344281017286349L;
      if (ӥ() == null) {
         e<"W">(new String[3], 5781188167178350848L, var0);
      }
   }

   private static class_151 b(class_151 var0) {
      return var0;
   }

   private static int m(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (q[var4] != null) {
         return var4;
      } else {
         Object var5 = p[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 47;
               case 1 -> 42;
               case 2 -> 25;
               case 3 -> 58;
               case 4 -> 37;
               case 5 -> 56;
               case 6 -> 62;
               case 7 -> 53;
               case 8 -> 5;
               case 9 -> 15;
               case 10 -> 13;
               case 11 -> 43;
               case 12 -> 14;
               case 13 -> 32;
               case 14 -> 2;
               case 15 -> 59;
               case 16 -> 40;
               case 17 -> 30;
               case 18 -> 52;
               case 19 -> 49;
               case 20 -> 27;
               case 21 -> 41;
               case 22 -> 51;
               case 23 -> 23;
               case 24 -> 11;
               case 25 -> 34;
               case 26 -> 12;
               case 27 -> 19;
               case 28 -> 1;
               case 29 -> 39;
               case 30 -> 7;
               case 31 -> 44;
               case 32 -> 46;
               case 33 -> 4;
               case 34 -> 20;
               case 35 -> 31;
               case 36 -> 24;
               case 37 -> 9;
               case 38 -> 63;
               case 39 -> 60;
               case 40 -> 54;
               case 41 -> 0;
               case 42 -> 26;
               case 43 -> 28;
               case 44 -> 33;
               case 45 -> 10;
               case 46 -> 45;
               case 47 -> 55;
               case 48 -> 6;
               case 49 -> 3;
               case 50 -> 61;
               case 51 -> 57;
               case 52 -> 22;
               case 53 -> 38;
               case 54 -> 21;
               case 55 -> 50;
               case 56 -> 35;
               case 57 -> 18;
               case 58 -> 17;
               case 59 -> 8;
               case 60 -> 36;
               case 61 -> 16;
               case 62 -> 29;
               default -> 48;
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

            q[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void c() {
      p[0] = "\\=\u00052\u0000_@'\u0007n\u001aKP$L\u007f\u001dXVa\u0011y\u0006^Z!\u00052!OG;\u000br\u0015";
      p[1] = boolean.class;
      q[1] = "java/lang/Boolean";
      p[2] = "\u007f\u00112UZ]c\u000b0\t@Is\b{\u0018DAu\r!UIXyM \u0012\u0006F\u007f\u0017<\u001dAKq\u0017<\u0014F\u0006B\u0006;\u001fMZq\u00019\u001efGd\n3\u0012KId\n:\u0015";
      p[3] = "9\u007fsZqAL_xU`\u000e1GkRiGY";
      p[4] = void.class;
      q[4] = "java/lang/Void";
      p[5] = "J%7OF$?\u0005<@WkB\u001d/G^\"*";
      p[6] = "0t#Z\u007f)0t4\u0006s&*?4\u0018s3-NfA#";
      p[7] = "4U\u001e\u0013[r4U\tOW}.\u001e\tQWh)oX\b\u0000*";
      p[8] = "4?\b\u0005BE?0\u0019J#K4;\u001d\u0010";
      p[9] = "\bg\u000b\ts/R2\u001dmԝD\u0010bH\u0002}:\u0005~\u0014m";
      p[10] = ";\u0006\u0015b\u000eFr\fZr0ՙ\u0002MZx^\u0019k\u001dI.W&9G\u0014q\u0001Xc\u0011U)0";
      p[11] = "\u001fTjFu`V^%VKj&\u0018(\\weOI.T1\u0000\u001aX>\n.iK^6LK";
      p[12] = "/Ef7f\u0000fO)'Xҍ\u0016\u000e)-6_\u007f^:{?`";
      p[13] = "-8Xx\u000b!wmN\u001cƀJ5=\u001bs\u00054 !G\u001c_{s2\u001bb\u0005-2j*";
      p[14] = "\u0019m\r9\u001d\rPgB)#Ȝ  RuH\u0012P\"U$Q";
   }

   private static Class n(long var0, long var2) {
      Class var5 = null;
      int var4 = m(var0, var2);
      Object var6 = p[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(q[var4]);
            p[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field g(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field h(Class var0, String var1, Class var2) {
      Field var3 = g(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = h(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field o(long var0, long var2) {
      int var4 = m(var0, var2);
      Object var5 = p[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = q[var4];
         int var7 = var6.indexOf(8);
         Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = n(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = g(var12, var10, var11);
            if (var13 != null) {
               p[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = h(var14[var15], var10, var11);
                  if (var13 != null) {
                     p[var4] = var13;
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
               var12 = n(606306872131000L, 0L);
            }
         }
      }
   }

   private static Method g(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method h(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = g(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = h(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method p(long var0, long var2) {
      int var4 = m(var0, var2);
      Object var5 = p[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = q[var4];
         int var7 = var6.indexOf(8);
         Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = n(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = g(var23, var10, var15, var13, var14);
            if (var26 != null) {
               p[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = n(606306872131000L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = h(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     p[var4] = var19;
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
               var23 = n(606306872131000L, 0L);
            }
         }
      }
   }

   private static MethodHandle d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'F' && var8 != 'Y' && var8 != 'm' && var8 != 234) {
            var11 = p(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 197) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'W') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'F') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'Y') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'm') {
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

   private static Object d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = d(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/api/ui/notification/RenderableNotification" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
