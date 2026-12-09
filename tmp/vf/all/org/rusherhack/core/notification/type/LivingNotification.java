package org.rusherhack.core.notification.type;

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
import org.rusherhack.core.interfaces.ITickable;
import org.rusherhack.core.notification.NotificationType;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public abstract class LivingNotification extends Notification implements ITickable {
   private boolean ſ;
   private final Timer ҕ;
   private final long ͻ;
   private static final long c = C_D10D50.a(-8069849164849414031L, 5333552899760373277L, MethodHandles.lookup().lookupClass()).a(229366946148566L);
   private static final Object[] n = new Object[23];
   private static final String[] o = new String[23];

   public void kill() {
      long var1 = c ^ 120405077138076L;
      int var10001 = 2 ^ 3;
      int var10003 = 2 ^ 3;
      long var10002 = 8816544779457375742L;
      this.ſ = (boolean)var10001;
   }

   public boolean shouldKillSelf() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/core/notification/type/LivingNotification.c J
      // 03: ldc2_w 69668801955346
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 2797786714236802815
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/core/notification/type/Notification.Ի ()Ljava/lang/String;
      // 11: astore 3
      // 12: aload 0
      // 13: dup
      // 14: ldc2_w 2798177305428253336
      // 17: lload 1
      // 18: pop2
      // 19: pop2
      // 1a: getfield org/rusherhack/core/notification/type/LivingNotification.ҕ Lorg/rusherhack/core/utils/Timer;
      // 1d: swap
      // 1e: ldc2_w 2797887519686795077
      // 21: lload 1
      // 22: pop2
      // 23: pop2
      // 24: getfield org/rusherhack/core/notification/type/LivingNotification.ͻ J
      // 27: l2d
      // 28: ldc2_w 2798346042165388079
      // 2b: lload 1
      // 2c: pop2
      // 2d: pop2
      // 2e: invokevirtual org/rusherhack/core/utils/Timer.passed (D)Z
      // 31: aload 3
      // 32: ifnull 8d
      // 35: ifne 79
      // 38: goto 48
      // 3b: ldc2_w 2797855162017342571
      // 3e: lload 1
      // 3f: pop2
      // 40: pop2
      // 41: checkcast net/minecraft/class_151
      // 44: invokestatic org/rusherhack/core/notification/type/LivingNotification.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 47: athrow
      // 48: aload 0
      // 49: ldc2_w 2798136280495092080
      // 4c: lload 1
      // 4d: pop2
      // 4e: pop2
      // 4f: getfield org/rusherhack/core/notification/type/LivingNotification.ſ Z
      // 52: aload 3
      // 53: ifnull 92
      // 56: goto 66
      // 59: ldc2_w 2797855162017342571
      // 5c: lload 1
      // 5d: pop2
      // 5e: pop2
      // 5f: checkcast net/minecraft/class_151
      // 62: invokestatic org/rusherhack/core/notification/type/LivingNotification.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 65: athrow
      // 66: ifeq 8e
      // 69: goto 79
      // 6c: ldc2_w 2797855162017342571
      // 6f: lload 1
      // 70: pop2
      // 71: pop2
      // 72: checkcast net/minecraft/class_151
      // 75: invokestatic org/rusherhack/core/notification/type/LivingNotification.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 78: athrow
      // 79: bipush 1
      // 7a: dup
      // 7b: dup
      // 7c: pop2
      // 7d: goto 8d
      // 80: ldc2_w 2797855162017342571
      // 83: lload 1
      // 84: pop2
      // 85: pop2
      // 86: checkcast net/minecraft/class_151
      // 89: invokestatic org/rusherhack/core/notification/type/LivingNotification.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 8c: athrow
      // 8d: ireturn
      // 8e: bipush 0
      // 8f: bipush 1
      // 90: dup
      // 91: pop2
      // 92: ireturn
   }

   public long getLifeSpan() {
      long var1 = c ^ 80684132746910L;
      long var10001 = 2763065971618684873L;
      return this.ͻ;
   }

   public Timer getTimer() {
      long var1 = c ^ 15557925960090L;
      long var10001 = 1827667688291001616L;
      return this.ҕ;
   }

   public LivingNotification(String var1, NotificationType var2) {
      long var3 = c ^ 64696956702792L;
      long var9 = 3497530798914551973L;
      Notification.Ի();
      int var10005 = 3 >> 2;
      super(var1, var2);
      boolean var10007 = true;
      long var10006 = 3499014977524918058L;
      this.ſ = (boolean)var10005;
      this.ҕ = new Timer();
      long var10003 = 3497399342148683932L;
      this.ͻ = var2.getLifeSpan();

      try {
         var9 = 3498928444304929706L;
         if (!Setting.ϓ()) {
            long var11 = 3499087193646809599L;
            Notification.Ŏ("l9Kfcb");
         }
      } catch (class_151 var6) {
         long var10001 = 3497608027826516529L;
         throw c(var6);
      }
   }

   public LivingNotification(String param1, NotificationType param2, int param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/core/notification/type/LivingNotification.c J
      // 03: ldc2_w 20954353837513
      // 06: lxor
      // 07: lstore 4
      // 09: aload 0
      // 0a: aload 2
      // 0b: astore 0
      // 0c: astore 2
      // 0d: ldc2_w 4974384541755258148
      // 10: lload 4
      // 12: pop2
      // 13: pop2
      // 14: invokestatic org/rusherhack/core/notification/type/Notification.Ի ()Ljava/lang/String;
      // 17: aload 0
      // 18: aload 2
      // 19: dup
      // 1a: dup_x2
      // 1b: bipush 3
      // 1c: bipush 2
      // 1d: ishr
      // 1e: aload 2
      // 1f: aload 1
      // 20: aload 0
      // 21: iload 3
      // 22: invokespecial org/rusherhack/core/notification/type/Notification.<init> (Ljava/lang/String;Lorg/rusherhack/core/notification/NotificationType;I)V
      // 25: bipush 1
      // 26: dup
      // 27: pop2
      // 28: ldc2_w 4976431738947015339
      // 2b: lload 4
      // 2d: pop2
      // 2e: pop2
      // 2f: putfield org/rusherhack/core/notification/type/LivingNotification.ſ Z
      // 32: new org/rusherhack/core/utils/Timer
      // 35: aload 2
      // 36: dup
      // 37: pop2
      // 38: dup
      // 39: invokespecial org/rusherhack/core/utils/Timer.<init> ()V
      // 3c: putfield org/rusherhack/core/notification/type/LivingNotification.ҕ Lorg/rusherhack/core/utils/Timer;
      // 3f: ldc2_w 4974344476861103389
      // 42: lload 4
      // 44: pop2
      // 45: pop2
      // 46: invokevirtual org/rusherhack/core/notification/NotificationType.getLifeSpan ()J
      // 49: putfield org/rusherhack/core/notification/type/LivingNotification.ͻ J
      // 4c: astore 6
      // 4e: aload 6
      // 50: ifnonnull 8e
      // 53: ldc2_w 4974261889591563125
      // 56: lload 4
      // 58: pop2
      // 59: pop2
      // 5a: invokestatic org/rusherhack/core/setting/Setting.ԉ ()Z
      // 5d: ifeq 83
      // 60: goto 71
      // 63: ldc2_w 4974461229443123120
      // 66: lload 4
      // 68: pop2
      // 69: pop2
      // 6a: checkcast net/minecraft/class_151
      // 6d: invokestatic org/rusherhack/core/notification/type/LivingNotification.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 70: athrow
      // 71: bipush 0
      // 72: goto 84
      // 75: ldc2_w 4974461229443123120
      // 78: lload 4
      // 7a: pop2
      // 7b: pop2
      // 7c: checkcast net/minecraft/class_151
      // 7f: invokestatic org/rusherhack/core/notification/type/LivingNotification.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 82: athrow
      // 83: bipush 1
      // 84: ldc2_w 4976326987538251183
      // 87: lload 4
      // 89: pop2
      // 8a: pop2
      // 8b: invokestatic org/rusherhack/core/setting/Setting.Ǭ (Z)V
      // 8e: return
   }

   static {
      b();
   }

   private static class_151 c(class_151 var0) {
      return var0;
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (o[var4] != null) {
         return var4;
      } else {
         Object var5 = n[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 45;
               case 1 -> 48;
               case 2 -> 21;
               case 3 -> 62;
               case 4 -> 60;
               case 5 -> 52;
               case 6 -> 3;
               case 7 -> 38;
               case 8 -> 13;
               case 9 -> 35;
               case 10 -> 50;
               case 11 -> 2;
               case 12 -> 19;
               case 13 -> 11;
               case 14 -> 56;
               case 15 -> 25;
               case 16 -> 43;
               case 17 -> 1;
               case 18 -> 32;
               case 19 -> 12;
               case 20 -> 7;
               case 21 -> 5;
               case 22 -> 16;
               case 23 -> 22;
               case 24 -> 4;
               case 25 -> 24;
               case 26 -> 63;
               case 27 -> 53;
               case 28 -> 46;
               case 29 -> 59;
               case 30 -> 18;
               case 31 -> 40;
               case 32 -> 6;
               case 33 -> 39;
               case 34 -> 41;
               case 35 -> 57;
               case 36 -> 61;
               case 37 -> 8;
               case 38 -> 14;
               case 39 -> 42;
               case 40 -> 26;
               case 41 -> 51;
               case 42 -> 31;
               case 43 -> 17;
               case 44 -> 44;
               case 45 -> 0;
               case 46 -> 20;
               case 47 -> 28;
               case 48 -> 23;
               case 49 -> 27;
               case 50 -> 55;
               case 51 -> 29;
               case 52 -> 37;
               case 53 -> 58;
               case 54 -> 33;
               case 55 -> 47;
               case 56 -> 36;
               case 57 -> 34;
               case 58 -> 54;
               case 59 -> 30;
               case 60 -> 49;
               case 61 -> 9;
               case 62 -> 10;
               default -> 15;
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

            o[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      n[0] = "6\b\u0018YT~*\u0012\u001a\u0005Nj:\u0011Q\u0014Iy<T\u0011\u0018Rb?\u0013\u001c\u0016Rb6\u0014Q\u0003_{<T1\u0018Rb?\u0013\u001c\u0016Rb6\u0014";
      n[1] = "Of\u0005h\tHDi\u0014'tPWn\u001dn";
      n[2] = "\u000f\u0011\u001f I\"\u0013\u000b\u001d|S6\u0003\bVmT%\u0005M\u000bkO#\t\r\u001f h2\u0014\u0017\u0011`\\";
      n[3] = boolean.class;
      o[3] = "java/lang/Boolean";
      n[4] = "g\u00192X~F{\u00030\u0004dRk\u0000{\u0015cAmE;\u0019xZn\u00026\u0017xZg\u0005{\u0002uCmE\u0019\u001fzZf\f\u001b\u0019xZn\u00026\u0017xZg\u0005";
      n[5] = ".8>g-b2\"<;7v\"!w*0e$d7&+~'#:(+~.$w\u00070c(,0*>c(%7\u001d&g$";
      n[6] = long.class;
      o[6] = "java/lang/Long";
      n[7] = ",\"mXR9,\"z\u0004^66iz\u001a^#1\u0018(C\u000e";
      n[8] = void.class;
      o[8] = "java/lang/Void";
      n[9] = "\u0006[>)fP\u001aA<u|D\nBwd{W\f\u0007,s}I\u001a\u0007\rny@\u001b";
      n[10] = double.class;
      o[10] = "java/lang/Double";
      n[11] = "qtR\u0010\u0001Rz{C_`\\qpG\u0005";
      n[12] = "j_G?|V!FT7\u001bլS\u001aGl\"\u001d1\u001fU}'m";
      n[13] = "f\u0000TM\fo#\r@\u0018=<0\u0003z\u0010S>\u0006\u0007W\u0017=omC\u000e\u0000@>`\u0016^q";
      n[14] = "D2$~\u0011@\u001ev5\u0018Ԝ~_s3\"\u001f\u0012Gb-\u0018";
      n[15] = "@g>1,eC5lpFg{dd$8cF??uv\fFi>0)1\u001d2o~F";
      n[16] = "F17J2\u0013Ece\u000bX̉}3m\th\u000b\u0000b`\\8";
      n[17] = "~Xv\u0002]V5Ae\n:ƉG\u001dvQ\u0003\u001d%\u0018d@\u0006mz@x\bBV.FvM:";
      n[18] = "\u0013\u001dg\t0JX\u0004t\u0001WΪ*XgZn\u0001H]uKkq";
      n[19] = "C\u0017\u0006K\u001a\b@ET\npĖx\u0013\u0002WI\u0011\u001a\u0016\u0010FL";
      n[20] = "4n\u001fP\u0014'7<M\u0011~ӓ\u000fn\u0010F\u0019~o+OB\u001e";
      n[21] = "/N=J\u0011\fu\n,,ũ24\u000f*\u0016\u001f^,\u001e4,\u0012U*M.\u0017FS$\bV";
      n[22] = "yM\nCZ><\u0012\u000eDj&.S\u0018I\u0006^x\u0012\u0001A[%=\u0012\\Bjd)KZT\ba;Z_$";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = n[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(o[var4]);
            n[var4] = var5;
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
      Object var5 = n[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = o[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               n[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     n[var4] = var13;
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
               var12 = f(820840111928052L, 0L);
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
      Object var5 = n[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = o[var4];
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
               n[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f(820840111928052L, 0L);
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
                     n[var4] = var19;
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
               var23 = f(820840111928052L, 0L);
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
         if (var8 != 'I' && var8 != 'a' && var8 != 'G' && var8 != 'n') {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'E') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'Y') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'I') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'a') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'G') {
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

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/core/notification/type/LivingNotification" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
