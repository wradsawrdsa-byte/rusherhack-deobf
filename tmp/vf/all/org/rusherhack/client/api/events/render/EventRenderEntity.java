package org.rusherhack.client.api.events.render;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_10017;
import net.minecraft.class_11659;
import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_4587;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.local.LocalAccess;

public final class EventRenderEntity extends EventCancellable {
   private final double Ϣ;
   private final float Ŏ;
   private final class_4587 Ҟ;
   private final float ƽ;
   private final class_1297 ӏ;
   private final double ɹ;
   private final double η;
   private final class_10017 ʧ;
   private class_11659 ϡ;
   private final int Ǳ;
   private boolean o;
   private static final long a = C_D10D50.a(4442955109164122932L, -4804037528311631223L, MethodHandles.lookup().lookupClass()).a(73113032165551L);
   private static final Object[] b = new Object[32];
   private static final String[] e = new String[32];

   public float getRotationYaw() {
      long var1 = a ^ 41035158803588L;
      long var10001 = 6628596925514852343L;
      return this.Ŏ;
   }

   public double getZ() {
      long var1 = a ^ 72110731265760L;
      long var10001 = -8531463766537138600L;
      return this.ɹ;
   }

   public double getX() {
      long var1 = a ^ 54722662130113L;
      long var10001 = 7978714433952119333L;
      return this.Ϣ;
   }

   public class_4587 getMatrixStack() {
      long var1 = a ^ 79721797455684L;
      long var10001 = 17113206888460449L;
      return this.Ҟ;
   }

   public double getY() {
      long var1 = a ^ 4914679366661L;
      long var10001 = -3783105303018780531L;
      return this.η;
   }

   @Override
   public Stage getStage() {
      return super.getStage();
   }

   public void setNodeCollector(class_11659 var1) {
      long var2 = a ^ 80368589259791L;
      long var10002 = -3785970239255959981L;
      this.ϡ = var1;
   }

   public int getPackedLight() {
      long var1 = a ^ 40530845132072L;
      long var10001 = 7660907515028165382L;
      return this.Ǳ;
   }

   public class_10017 getRenderState() {
      long var1 = a ^ 129298059858761L;
      long var10001 = -7191809606976591629L;
      return this.ʧ;
   }

   public void setRenderModel(boolean var1) {
      long var2 = a ^ 66579566912864L;
      long var10002 = 7645959239483820160L;
      this.o = var1;
   }

   public EventRenderEntity(
      class_1297 param1,
      class_10017 param2,
      double param3,
      double param5,
      double param7,
      float param9,
      float param10,
      class_4587 param11,
      class_11659 param12,
      int param13
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/events/render/EventRenderEntity.a J
      // 03: ldc2_w 140016407598324
      // 06: lxor
      // 07: lstore 14
      // 09: aload 0
      // 0a: iload 13
      // 0c: istore 0
      // 0d: astore 13
      // 0f: ldc2_w -2626677318370382906
      // 12: lload 14
      // 14: pop2
      // 15: pop2
      // 16: invokestatic org/rusherhack/client/api/events/render/EventRender.Ѿ ()[I
      // 19: iload 0
      // 1a: aload 13
      // 1c: dup_x1
      // 1d: aload 12
      // 1f: aload 11
      // 21: aload 13
      // 23: dup_x1
      // 24: fload 10
      // 26: fload 9
      // 28: aload 13
      // 2a: dup_x1
      // 2b: dload 7
      // 2d: dload 5
      // 2f: aload 13
      // 31: dup_x2
      // 32: dload 3
      // 33: aload 2
      // 34: aload 13
      // 36: dup_x1
      // 37: aload 1
      // 38: bipush 3
      // 39: bipush 5
      // 3a: iand
      // 3b: aload 13
      // 3d: dup_x1
      // 3e: invokespecial org/rusherhack/core/event/type/EventCancellable.<init> ()V
      // 41: bipush 1
      // 42: dup
      // 43: pop2
      // 44: ldc2_w -2625698918362564332
      // 47: lload 14
      // 49: pop2
      // 4a: pop2
      // 4b: putfield org/rusherhack/client/api/events/render/EventRenderEntity.o Z
      // 4e: putfield org/rusherhack/client/api/events/render/EventRenderEntity.ӏ Lnet/minecraft/class_1297;
      // 51: putfield org/rusherhack/client/api/events/render/EventRenderEntity.ʧ Lnet/minecraft/class_10017;
      // 54: putfield org/rusherhack/client/api/events/render/EventRenderEntity.Ϣ D
      // 57: putfield org/rusherhack/client/api/events/render/EventRenderEntity.η D
      // 5a: putfield org/rusherhack/client/api/events/render/EventRenderEntity.ɹ D
      // 5d: putfield org/rusherhack/client/api/events/render/EventRenderEntity.Ŏ F
      // 60: putfield org/rusherhack/client/api/events/render/EventRenderEntity.ƽ F
      // 63: putfield org/rusherhack/client/api/events/render/EventRenderEntity.Ҟ Lnet/minecraft/class_4587;
      // 66: ldc2_w -2625952212916324696
      // 69: lload 14
      // 6b: pop2
      // 6c: pop2
      // 6d: putfield org/rusherhack/client/api/events/render/EventRenderEntity.ϡ Lnet/minecraft/class_11659;
      // 70: putfield org/rusherhack/client/api/events/render/EventRenderEntity.Ǳ I
      // 73: astore 16
      // 75: aload 16
      // 77: ifnull b5
      // 7a: ldc2_w -2626085033538197043
      // 7d: lload 14
      // 7f: pop2
      // 80: pop2
      // 81: invokestatic org/rusherhack/core/setting/Setting.ԉ ()Z
      // 84: ifeq aa
      // 87: goto 98
      // 8a: ldc2_w -2626616666963988403
      // 8d: lload 14
      // 8f: pop2
      // 90: pop2
      // 91: checkcast net/minecraft/class_151
      // 94: invokestatic org/rusherhack/client/api/events/render/EventRenderEntity.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 97: athrow
      // 98: bipush 0
      // 99: goto ab
      // 9c: ldc2_w -2626616666963988403
      // 9f: lload 14
      // a1: pop2
      // a2: pop2
      // a3: checkcast net/minecraft/class_151
      // a6: invokestatic org/rusherhack/client/api/events/render/EventRenderEntity.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // a9: athrow
      // aa: bipush 1
      // ab: ldc2_w -2626421974833276159
      // ae: lload 14
      // b0: pop2
      // b1: pop2
      // b2: invokestatic org/rusherhack/core/setting/Setting.Ǭ (Z)V
      // b5: return
   }

   public class_11659 getNodeCollector() {
      long var1 = a ^ 12988894602476L;
      long var10001 = -1470765129875945808L;
      return this.ϡ;
   }

   @Override
   public Stage getPreferredStage() {
      long var1 = a ^ 104636694484403L;
      long var10000 = 6541486536697521914L;
      return Stage.PRE;
   }

   public boolean shouldRenderModel() {
      long var1 = a ^ 96329138725206L;
      long var10001 = 7939156176824667318L;
      return this.o;
   }

   public class_1297 getEntity() {
      long var1 = a ^ 125006307047282L;
      long var10001 = -5184846780608684881L;
      return this.ӏ;
   }

   public float getPartialTicks() {
      long var1 = a ^ 129414133902858L;
      long var10001 = -2201697911428399060L;
      return this.ƽ;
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
               case 0 -> 27;
               case 1 -> 37;
               case 2 -> 29;
               case 3 -> 55;
               case 4 -> 15;
               case 5 -> 12;
               case 6 -> 56;
               case 7 -> 20;
               case 8 -> 38;
               case 9 -> 11;
               case 10 -> 46;
               case 11 -> 31;
               case 12 -> 51;
               case 13 -> 49;
               case 14 -> 23;
               case 15 -> 7;
               case 16 -> 17;
               case 17 -> 26;
               case 18 -> 14;
               case 19 -> 32;
               case 20 -> 42;
               case 21 -> 9;
               case 22 -> 30;
               case 23 -> 52;
               case 24 -> 4;
               case 25 -> 61;
               case 26 -> 45;
               case 27 -> 1;
               case 28 -> 28;
               case 29 -> 24;
               case 30 -> 19;
               case 31 -> 53;
               case 32 -> 39;
               case 33 -> 62;
               case 34 -> 50;
               case 35 -> 13;
               case 36 -> 59;
               case 37 -> 6;
               case 38 -> 3;
               case 39 -> 63;
               case 40 -> 16;
               case 41 -> 41;
               case 42 -> 57;
               case 43 -> 60;
               case 44 -> 36;
               case 45 -> 8;
               case 46 -> 10;
               case 47 -> 0;
               case 48 -> 22;
               case 49 -> 35;
               case 50 -> 2;
               case 51 -> 33;
               case 52 -> 40;
               case 53 -> 18;
               case 54 -> 43;
               case 55 -> 5;
               case 56 -> 25;
               case 57 -> 47;
               case 58 -> 58;
               case 59 -> 44;
               case 60 -> 34;
               case 61 -> 48;
               case 62 -> 21;
               default -> 54;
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
      b[0] = "`\u0014\nO>\u0002|\u000e\b\u0013$\u0016l\rC\u0002 \u001ej\b\u0019O-\u0007fH\b\u0017)\u0019{\u0015C\u0013)\u0019k\u0003\u001fO\t\u0001j\b\u00193)\u0019k\u0003\u001f$\"\u0003f\u0012\u0014";
      b[1] = boolean.class;
      e[1] = "java/lang/Boolean";
      b[2] = "\u00131k9\u0012o\u00131|e\u001e`\tz|{\u001eu\u000e\u000b.'O7J";
      b[3] = float.class;
      e[3] = "java/lang/Float";
      b[4] = double.class;
      e[4] = "java/lang/Double";
      b[5] = "+]`\u0018z@+]wDvO1\u0016wZvZ6g%\u0007!\u001c|";
      b[6] = "NUBu8xRO@)\"lBL\u000b8%\u007fD\t@-/cU\tV/+jD\tv/+jD";
      b[7] = "Oi*z~8Ss(&d,Cpc7c?E5>1x9Iu*z_(To$:k";
      b[8] = "b\u0006%McUb\u00062\u0011oZxM2\u000foO\u007f<`V?";
      b[9] = "M\"_(17Q8]t+#A;\u0016e/+G>L(\"2K~]p&,V#\u0016t&,F5J(\u00064G>LT&,F5J";
      b[10] = "i\u0019";
      b[11] = void.class;
      e[11] = "java/lang/Void";
      b[12] = "\u0007Z,9Y,\u0007Z;eU#\u001d\u0011;{U6\u001a`l\"\fr";
      b[13] = "(1xi/ (1o5#/2zo+#:5\u000b=u{~";
      b[14] = int.class;
      e[14] = "java/lang/Integer";
      b[15] = "Oor\u0007ZmD`cH;cOkg\u0012";
      b[16] = "l\u0004\u001cWD<#\u0004\\V$ԆQS\\S_j;\u0014Q\u0017Z\u0007";
      b[17] = "b\u0001@\u0013A\u001f:\u0016[xȌ$>\u0016@\u0000\u0018D<[\u0004\u0006";
      b[18] = "*-\"\u0010x\br:9{ϻ3v:\"\u0003!Stwf\u0005";
      b[19] = "8x\u000eWu:`o\u0015<Π\u0001en\bRr>et\u0001A";
      b[20] = "\u0015&\u000700FM1\u001c[Ϧ}I1\u0007#i\u001dK|C%";
      b[21] = "\u0007\u0011\u000eX\u0011^\u0006MMMmta06\u0016\u0001\u0014I\u0001D\u0017]W\\";
      b[22] = "4\u0012\u0011R=,l\u0005\n9ƴ\u0017hDRH:z2M\u0005\t";
      b[23] = "q@m]\u0004:)Wv6_\u0001.\u001bnMUki\u0016*H";
      b[24] = "5Rp1dsmEkZ1HnKk\";-n\b03Xu,Qv9=uo\ngZ";
      b[25] = "Q\u0002R\tq\r\u0016P\u0010[@ъoTJSyL^\rF\u0001z<";
      b[26] = "D\\\t}\fA\u001cK\u0012\u0016Ҧz\u0012D\u0007/Z\u0004A\u0007\u001do";
      b[27] = "\u0006Wzx\n*^@a\u0013ʙ\u0011Y\\o.[,[\tc\u007f";
      b[28] = "\u000b]\u0015\u001ey\u0018SJ\u000euƼ#\u0004\u0006\rO:\u0019\u0003\u0001\u0002\u0014";
      b[29] = "\u0012xE\u001f\tX]x\u0005\u001eiƇ//\u0005\u001b\u0012\u000eEh\b_\u0017c\u0010kCY\u0019\r^+_Wi";
      b[30] = "s&K\u0000\u000e|+1PkŴG/p\b\u001a\t*uy_[";
      b[31] = "t34\u0014;Z,$/\u007fӀa#4#\u0012j\nj0$\u0012";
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
               var12 = j(1071143178062498L, 0L);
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
               var23 = j(1071143178062498L, 0L);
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
               var23 = j(1071143178062498L, 0L);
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
         if (var8 != 230 && var8 != 'I' && var8 != 164 && var8 != 'q') {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 241) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'A') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 230) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'I') {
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
         throw new RuntimeException("org/rusherhack/client/api/events/render/EventRenderEntity" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
