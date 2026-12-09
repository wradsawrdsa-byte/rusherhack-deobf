package org.rusherhack.client.api.events.player;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_151;
import net.minecraft.class_746;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.local.LocalAccess;

public final class EventPlayerUpdate extends EventCancellable {
   private double ͷ;
   private float ϣ;
   private double Ϟ;
   private boolean Ҩ;
   private final class_746 ȇ;
   private float ӳ;
   private boolean Ј;
   private double з;
   private static final long a = C_D10D50.a(1413612735870597274L, 6723151121491758463L, MethodHandles.lookup().lookupClass()).a(260379729681122L);
   private static final Object[] b = new Object[34];
   private static final String[] e = new String[34];

   public double getZ() {
      long var1 = a ^ 50993602939138L;
      long var10001 = 2709378891645028526L;
      return this.Ϟ;
   }

   public void setOnGround(boolean var1) {
      long var2 = a ^ 4209525148615L;
      long var10002 = -6387177871145781433L;
      this.Ј = var1;
   }

   public void setZ(double var1) {
      long var3 = a ^ 52678547530082L;
      long var10002 = 1007016547018580174L;
      this.Ϟ = var1;
   }

   public void setHorizontalCollision(boolean var1) {
      long var2 = a ^ 132167174637250L;
      long var10002 = 3051651308567875685L;
      this.Ҩ = var1;
   }

   public float getPitch() {
      long var1 = a ^ 61977770349467L;
      long var10001 = -4683045719429909549L;
      return this.ӳ;
   }

   public void setYaw(float var1) {
      long var2 = a ^ 56731234872132L;
      long var10002 = -4048324565262299664L;
      this.ϣ = var1;
   }

   public void setY(double var1) {
      long var3 = a ^ 98629139843179L;
      long var10002 = -6561351105839224941L;
      this.з = var1;
   }

   public float getYaw() {
      long var1 = a ^ 86099821715151L;
      long var10001 = 3628225195793086587L;
      return this.ϣ;
   }

   public double getX() {
      long var1 = a ^ 44204058853583L;
      long var10001 = 3193422619345267098L;
      return this.ͷ;
   }

   public void setPitch(float var1) {
      long var2 = a ^ 106380157105420L;
      long var10002 = 6455103179992503620L;
      this.ӳ = var1;
   }

   public EventPlayerUpdate(class_746 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/events/player/EventPlayerUpdate.a J
      // 03: ldc2_w 27644130702199
      // 06: lxor
      // 07: lstore 2
      // 08: aload 0
      // 09: aload 1
      // 0a: astore 0
      // 0b: astore 1
      // 0c: ldc2_w -2310606061918440723
      // 0f: lload 2
      // 10: pop2
      // 11: pop2
      // 12: invokestatic org/rusherhack/client/api/events/player/EventMove.Ý ()Ljava/lang/String;
      // 15: aload 1
      // 16: dup
      // 17: dup2
      // 18: dup2
      // 19: aload 0
      // 1a: dup
      // 1b: aload 1
      // 1c: dup_x2
      // 1d: aload 0
      // 1e: aload 1
      // 1f: invokespecial org/rusherhack/core/event/type/EventCancellable.<init> ()V
      // 22: putfield org/rusherhack/client/api/events/player/EventPlayerUpdate.ȇ Lnet/minecraft/class_746;
      // 25: ldc2_w -2310943902116520296
      // 28: lload 2
      // 29: pop2
      // 2a: pop2
      // 2b: invokevirtual net/minecraft/class_1297.method_73189 ()Lnet/minecraft/class_243;
      // 2e: astore 5
      // 30: ldc2_w -2311364353872903784
      // 33: lload 2
      // 34: pop2
      // 35: pop2
      // 36: invokevirtual net/minecraft/class_1297.method_36454 ()F
      // 39: ldc2_w -2314185015149161021
      // 3c: lload 2
      // 3d: pop2
      // 3e: pop2
      // 3f: putfield org/rusherhack/client/api/events/player/EventPlayerUpdate.ϣ F
      // 42: aload 0
      // 43: ldc2_w -2310462670832814941
      // 46: lload 2
      // 47: pop2
      // 48: pop2
      // 49: invokevirtual net/minecraft/class_1297.method_36455 ()F
      // 4c: ldc2_w -2310808675010473153
      // 4f: lload 2
      // 50: pop2
      // 51: pop2
      // 52: putfield org/rusherhack/client/api/events/player/EventPlayerUpdate.ӳ F
      // 55: aload 5
      // 57: ldc2_w -2310754372992188229
      // 5a: lload 2
      // 5b: pop2
      // 5c: pop2
      // 5d: getfield net/minecraft/class_243.field_1352 D
      // 60: ldc2_w -2312209303904495070
      // 63: lload 2
      // 64: pop2
      // 65: pop2
      // 66: putfield org/rusherhack/client/api/events/player/EventPlayerUpdate.ͷ D
      // 69: aload 5
      // 6b: ldc2_w -2310986417135100706
      // 6e: lload 2
      // 6f: pop2
      // 70: pop2
      // 71: getfield net/minecraft/class_243.field_1351 D
      // 74: ldc2_w -2311149830848029553
      // 77: lload 2
      // 78: pop2
      // 79: pop2
      // 7a: putfield org/rusherhack/client/api/events/player/EventPlayerUpdate.з D
      // 7d: aload 5
      // 7f: ldc2_w -2314223081920760107
      // 82: lload 2
      // 83: pop2
      // 84: pop2
      // 85: getfield net/minecraft/class_243.field_1350 D
      // 88: ldc2_w -2311310899741166885
      // 8b: lload 2
      // 8c: pop2
      // 8d: pop2
      // 8e: putfield org/rusherhack/client/api/events/player/EventPlayerUpdate.Ϟ D
      // 91: aload 0
      // 92: ldc2_w -2310404886816877332
      // 95: lload 2
      // 96: pop2
      // 97: pop2
      // 98: invokevirtual net/minecraft/class_1297.method_24828 ()Z
      // 9b: ldc2_w -2311413816463077385
      // 9e: lload 2
      // 9f: pop2
      // a0: pop2
      // a1: putfield org/rusherhack/client/api/events/player/EventPlayerUpdate.Ј Z
      // a4: aload 0
      // a5: ldc2_w -2310499268300822243
      // a8: lload 2
      // a9: pop2
      // aa: pop2
      // ab: getfield net/minecraft/class_1297.field_5976 Z
      // ae: ldc2_w -2311255206649485872
      // b1: lload 2
      // b2: pop2
      // b3: pop2
      // b4: putfield org/rusherhack/client/api/events/player/EventPlayerUpdate.Ҩ Z
      // b7: astore 4
      // b9: aload 4
      // bb: ifnull f5
      // be: ldc2_w -2312040765627746087
      // c1: lload 2
      // c2: pop2
      // c3: pop2
      // c4: invokestatic org/rusherhack/core/setting/Setting.ԉ ()Z
      // c7: ifeq eb
      // ca: goto da
      // cd: ldc2_w -2312127620700732448
      // d0: lload 2
      // d1: pop2
      // d2: pop2
      // d3: checkcast net/minecraft/class_151
      // d6: invokestatic org/rusherhack/client/api/events/player/EventPlayerUpdate.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // d9: athrow
      // da: bipush 0
      // db: goto ec
      // de: ldc2_w -2312127620700732448
      // e1: lload 2
      // e2: pop2
      // e3: pop2
      // e4: checkcast net/minecraft/class_151
      // e7: invokestatic org/rusherhack/client/api/events/player/EventPlayerUpdate.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // ea: athrow
      // eb: bipush 1
      // ec: ldc2_w -2311085748434318282
      // ef: lload 2
      // f0: pop2
      // f1: pop2
      // f2: invokestatic org/rusherhack/core/setting/Setting.Ǭ (Z)V
      // f5: return
   }

   @Override
   public Stage getStage() {
      return super.getStage();
   }

   public boolean isOnGround() {
      long var1 = a ^ 67537742596274L;
      long var10001 = -2006053287442844622L;
      return this.Ј;
   }

   @Override
   public Stage getPreferredStage() {
      long var1 = a ^ 81374852527696L;
      long var10000 = 6541932847891347533L;
      return Stage.PRE;
   }

   public class_746 getPlayer() {
      long var1 = a ^ 127030969571631L;
      long var10001 = -741299146259775566L;
      return this.ȇ;
   }

   public void setX(double var1) {
      long var3 = a ^ 55261533730215L;
      long var10002 = -7405806175248573198L;
      this.ͷ = var1;
   }

   public double getY() {
      long var1 = a ^ 115404321239159L;
      long var10001 = 6696101303692353423L;
      return this.з;
   }

   public boolean getHorizontalCollision() {
      long var1 = a ^ 113194536816588L;
      long var10001 = -6676662907241113237L;
      return this.Ҩ;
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
               case 0 -> 49;
               case 1 -> 41;
               case 2 -> 47;
               case 3 -> 55;
               case 4 -> 38;
               case 5 -> 62;
               case 6 -> 63;
               case 7 -> 0;
               case 8 -> 18;
               case 9 -> 34;
               case 10 -> 54;
               case 11 -> 8;
               case 12 -> 25;
               case 13 -> 30;
               case 14 -> 11;
               case 15 -> 24;
               case 16 -> 46;
               case 17 -> 60;
               case 18 -> 28;
               case 19 -> 43;
               case 20 -> 5;
               case 21 -> 1;
               case 22 -> 19;
               case 23 -> 31;
               case 24 -> 61;
               case 25 -> 10;
               case 26 -> 36;
               case 27 -> 37;
               case 28 -> 56;
               case 29 -> 4;
               case 30 -> 32;
               case 31 -> 58;
               case 32 -> 16;
               case 33 -> 27;
               case 34 -> 23;
               case 35 -> 15;
               case 36 -> 52;
               case 37 -> 50;
               case 38 -> 40;
               case 39 -> 42;
               case 40 -> 45;
               case 41 -> 3;
               case 42 -> 2;
               case 43 -> 51;
               case 44 -> 17;
               case 45 -> 13;
               case 46 -> 57;
               case 47 -> 21;
               case 48 -> 7;
               case 49 -> 35;
               case 50 -> 26;
               case 51 -> 39;
               case 52 -> 22;
               case 53 -> 33;
               case 54 -> 9;
               case 55 -> 59;
               case 56 -> 14;
               case 57 -> 53;
               case 58 -> 29;
               case 59 -> 20;
               case 60 -> 44;
               case 61 -> 12;
               case 62 -> 6;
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

            e[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void c() {
      b[0] = "bv'\u0005\u0006B~l%Y\u001cVnonH\u0018^hj4\u0005\u0015Gd*%]\u0011Yywn[\u0018Vta2\u00051Ahj4{\u0018Vta2~\u0004Slp%";
      b[1] = float.class;
      e[1] = "java/lang/Float";
      b[2] = "*qU&p.*qBz|!0:Bd|47K\u0016<+";
      b[3] = double.class;
      e[3] = "java/lang/Double";
      b[4] = "s\u000b%\u0015\u0001\u0017s\u000b2I\r\u0018i@2W\r\rn1`\u000e]";
      b[5] = "i\b)cv\u0001u\u0012+?l\u0015e\u0011`.k\u0006cT=(p\u0000o\u0014)cW\u0011r\u000e'#c";
      b[6] = boolean.class;
      e[6] = "java/lang/Boolean";
      b[7] = "`yl\\-\u001d`y{\u0000!\u0012z2{\u001e!\u0007}C*Fs";
      b[8] = ")\u00183N@\u00025\u00021\u0012Z\u0016%\u0001z\u0003^\u001e#\u0004 NS\u0007/D1\u0016W\u00192\u0019z\u0010^\u0016?\u000f&Nw\u0001#\u0004 -]\u0001#";
      b[9] = "s\u0016rF\u0004%x\u0019c\ty=k\u001ej@";
      b[10] = void.class;
      e[10] = "java/lang/Void";
      b[11] = "%\u001dalyq9\u0007c0ce)\u0004(!dv/Ac4nj>Au6jc/AU6jc/";
      b[12] = "<o2E\u001dN7`#\n|@<k'P";
      b[13] = "\"BB\u0007Sk=HX{̗\u0015x@Z\u001b\u0002-8^\u0017J";
      b[14] = "TBpY\u001b\fKHj%Ir\u000eTm\u001b]\u0012KHh_ HOV*X@\rSSn%";
      b[15] = "8rX@\u0015+eyP\u001e%ԛ\u0003?\n\u0007I|il\r\u001cG\u001a";
      b[16] = "\u001d\u000e9\u000bA(\u0002\u0004#wɵVD\u00079\u001e\u00003D\u0006l\u0011";
      b[17] = "E\u0006\u001aK&'Z\f\u00007ӦY]S\u0001Nm<\u001eRB";
      b[18] = "uDVp)Ex\u000bR\"\u0019B)\u0018]\u007fN\u0015sH\u0003\u0013#C4\u0015S+c]yD";
      b[19] = "@@A3ME\u001bW\u0002r?\"%t9wF\u0002\u0004K\u0006,QAE";
      b[20] = "\b\"BS<\bRb\u001fSG¡6\"M\u0005w\u001eSnS\u0004\u007ft";
      b[21] = "h:,E(\th;yJR\u000203,@\u0005Q`av,nS(2.F=T3<";
      b[22] = "\u007f,.Mo}\u007f-{B\u0015}+4*CyO}vv\u0019(\u0018>p5]e}}qv$";
      b[23] = "P\n<O\u0013<P\u000bi@i<\u0004\u00128A\u0005\u000eSRh\u001cYYUQ!J\u000f3\u0006V:Di";
      b[24] = "N%\u0001!R(Q/\u001b]ѩV\u0012w\u001c1\u000f<Ap\u0007?";
      b[25] = "fg.`c*ff{o\u0019*2\u007f*nu\u0018d=v4%O';5pi*d:v\t";
      b[26] = "iX0)vjvR*UΛ\u00143Z(5',sDed";
      b[27] = "\bC0hdk\u0017I*\u0014ӿ\u0015T\u0011-x9\u007f\u0007\u00166v";
      b[28] = "_*\u001bSd@@ \u0001/Ѡ>\u0005(\u0003O5\u0006E6N\u001e";
      b[29] = "JA_\u0016W\u001d\u0017JWHgǈq\f\rQ\u000bJ\u001b_\nJ\u0005,NYWU\u0000U\u001e^LWg";
      b[30] = "mqT5lc`>Pg\\d1-_:\u000b3k}\u0002Vfe, Qn&{aq";
      b[31] = "\u001b\\^~)&\u001b]\u000bqS&ODZp?\u0014\u001d\u0003\u0003'bC\u001f\tUtc*\u0012FQ&S";
      b[32] = "qiSw,`|&W%\u001cg-5XxK0we\u0004\u0014&f08V,fx}i";
      b[33] = "var\ro\u0007ikhqοyn4i\b$\u001c-5*";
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
               var12 = j(888836223055064L, 0L);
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
               var23 = j(888836223055064L, 0L);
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
               var23 = j(888836223055064L, 0L);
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
         if (var8 != 241 && var8 != 'h' && var8 != 'X' && var8 != 202) {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'F') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'C') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 241) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'h') {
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
         throw new RuntimeException("org/rusherhack/client/api/events/player/EventPlayerUpdate" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
