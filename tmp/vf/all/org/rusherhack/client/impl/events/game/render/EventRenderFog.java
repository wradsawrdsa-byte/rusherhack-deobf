package org.rusherhack.client.impl.events.game.render;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_151;
import net.minecraft.class_758.class_4596;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.event.type.Event;
import org.rusherhack.local.LocalAccess;

public final class EventRenderFog extends Event {
   private float ɟ;
   private float ý;
   private float ϩ;
   private float Я;
   private float ѥ;
   private float щ;
   private float Ǌ;
   private float ʒ;
   private float ŧ;
   private float ʞ;
   private final class_4596 ϓ;
   private static final long a = C_D10D50.a(8413097274806148480L, -4723598881331003125L, MethodHandles.lookup().lookupClass()).a(99406353097443L);
   private static final Object[] b = new Object[25];
   private static final String[] d = new String[25];

   public float getSkyEnd() {
      long var1 = a ^ 68228476294413L;
      long var10001 = -9091946032450632836L;
      return this.ŧ;
   }

   public float getEnvironmentalStart() {
      long var1 = a ^ 70069882426904L;
      long var10001 = -4411551871776070871L;
      return this.щ;
   }

   public float getRed() {
      long var1 = a ^ 71006477898723L;
      long var10001 = 521765728536319352L;
      return this.Я;
   }

   public float getRenderDistanceStart() {
      long var1 = a ^ 125285988706389L;
      long var10001 = 8974875737147184533L;
      return this.ʞ;
   }

   public float ԝ() {
      long var1 = a ^ 48831764034727L;
      long var10001 = -6883726596661673578L;
      return this.щ;
   }

   public void ɧ(float var1) {
      long var2 = a ^ 88110697138814L;
      long var10002 = -7016180035864749041L;
      this.ŧ = var1;
   }

   public float getGreen() {
      long var1 = a ^ 95540158038507L;
      long var10001 = -3083923427664750143L;
      return this.ϩ;
   }

   public float getAlpha() {
      long var1 = a ^ 84792755292145L;
      long var10001 = 5994053076625126445L;
      return this.ý;
   }

   public void Ѝ(float var1) {
      long var2 = a ^ 62114100566844L;
      long var10002 = 1144568393034803424L;
      this.ý = var1;
   }

   public void Ǐ(float var1) {
      long var2 = a ^ 27850305182834L;
      long var10002 = 5236831953571355369L;
      this.Я = var1;
   }

   public class_4596 u() {
      long var1 = a ^ 108066755851287L;
      long var10001 = 6975780575183368537L;
      return this.ϓ;
   }

   public void Ĕ(float var1) {
      long var2 = a ^ 18529697928705L;
      long var10002 = 4817151506106486315L;
      this.ϩ = var1;
   }

   public void Ӎ(float var1) {
      long var2 = a ^ 19721745716140L;
      long var10008 = -8686400972818118319L;
      this.Ǌ = var1;
      long var10006 = -8686139208463349395L;
      this.ѥ = var1;
      long var10004 = -8686383050576099875L;
      this.ŧ = var1;
      long var10002 = -8685771380814296873L;
      this.ɟ = var1;
   }

   public void Ķ(float var1) {
      long var2 = a ^ 67475338356512L;
      long var10002 = -5476490499816243747L;
      this.Ǌ = var1;
   }

   public float getRenderDistanceEnd() {
      long var1 = a ^ 45803729961353L;
      long var10001 = -7687193564817974456L;
      return this.ѥ;
   }

   public void Ł(float var1) {
      long var2 = a ^ 6565832489786L;
      long var10002 = -5772851118706384389L;
      this.ѥ = var1;
   }

   public float getBlue() {
      long var1 = a ^ 24157577340679L;
      long var10001 = -5487556394350319096L;
      return this.ʒ;
   }

   public float ή() {
      long var1 = a ^ 38716336456815L;
      long var10001 = 1202609053479411346L;
      return this.Ǌ;
   }

   public void ś(float var1) {
      long var2 = a ^ 10919129724338L;
      long var10002 = 7020360433011439805L;
      this.ʒ = var1;
   }

   public float getEnvironmentalEnd() {
      long var1 = a ^ 89851985464278L;
      long var10001 = 6848272997528719659L;
      return this.Ǌ;
   }

   public float getCloudEnd() {
      long var1 = a ^ 81994362218251L;
      long var10001 = 3734235675357084784L;
      return this.ɟ;
   }

   public EventRenderFog(
      class_4596 param1,
      float param2,
      float param3,
      float param4,
      float param5,
      float param6,
      float param7,
      float param8,
      float param9,
      float param10,
      float param11
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/events/game/render/EventRenderFog.a J
      // 03: ldc2_w 11853995920213
      // 06: lxor
      // 07: lstore 12
      // 09: aload 0
      // 0a: fload 11
      // 0c: fstore 0
      // 0d: astore 11
      // 0f: ldc2_w 2272191732073619769
      // 12: lload 12
      // 14: pop2
      // 15: pop2
      // 16: invokestatic org/rusherhack/client/impl/events/game/render/C_A63281.Ü ()[Ljava/lang/String;
      // 19: fload 0
      // 1a: aload 11
      // 1c: dup_x1
      // 1d: fload 10
      // 1f: fload 9
      // 21: aload 11
      // 23: dup_x1
      // 24: fload 8
      // 26: fload 7
      // 28: aload 11
      // 2a: dup_x1
      // 2b: fload 6
      // 2d: fload 5
      // 2f: aload 11
      // 31: dup_x1
      // 32: fload 4
      // 34: fload 3
      // 35: aload 11
      // 37: dup_x1
      // 38: fload 2
      // 39: aload 1
      // 3a: aload 11
      // 3c: dup_x1
      // 3d: invokespecial org/rusherhack/core/event/type/Event.<init> ()V
      // 40: putfield org/rusherhack/client/impl/events/game/render/EventRenderFog.ϓ Lnet/minecraft/class_758$class_4596;
      // 43: ldc2_w 2272683455396920932
      // 46: lload 12
      // 48: pop2
      // 49: pop2
      // 4a: putfield org/rusherhack/client/impl/events/game/render/EventRenderFog.щ F
      // 4d: ldc2_w 2272821919206281640
      // 50: lload 12
      // 52: pop2
      // 53: pop2
      // 54: putfield org/rusherhack/client/impl/events/game/render/EventRenderFog.Ǌ F
      // 57: ldc2_w 2273564487510619797
      // 5a: lload 12
      // 5c: pop2
      // 5d: pop2
      // 5e: putfield org/rusherhack/client/impl/events/game/render/EventRenderFog.ʞ F
      // 61: ldc2_w 2273677076041142676
      // 64: lload 12
      // 66: pop2
      // 67: pop2
      // 68: putfield org/rusherhack/client/impl/events/game/render/EventRenderFog.ѥ F
      // 6b: ldc2_w 2272874751764634916
      // 6e: lload 12
      // 70: pop2
      // 71: pop2
      // 72: putfield org/rusherhack/client/impl/events/game/render/EventRenderFog.ŧ F
      // 75: ldc2_w 2273451237424615470
      // 78: lload 12
      // 7a: pop2
      // 7b: pop2
      // 7c: putfield org/rusherhack/client/impl/events/game/render/EventRenderFog.ɟ F
      // 7f: ldc2_w 2273162748746681806
      // 82: lload 12
      // 84: pop2
      // 85: pop2
      // 86: putfield org/rusherhack/client/impl/events/game/render/EventRenderFog.Я F
      // 89: ldc2_w 2273737098145059711
      // 8c: lload 12
      // 8e: pop2
      // 8f: pop2
      // 90: putfield org/rusherhack/client/impl/events/game/render/EventRenderFog.ϩ F
      // 93: ldc2_w 2272725409667008090
      // 96: lload 12
      // 98: pop2
      // 99: pop2
      // 9a: putfield org/rusherhack/client/impl/events/game/render/EventRenderFog.ʒ F
      // 9d: ldc2_w 2273016377913358473
      // a0: lload 12
      // a2: pop2
      // a3: pop2
      // a4: putfield org/rusherhack/client/impl/events/game/render/EventRenderFog.ý F
      // a7: astore 14
      // a9: aload 14
      // ab: ifnonnull e9
      // ae: ldc2_w 2273484508513303827
      // b1: lload 12
      // b3: pop2
      // b4: pop2
      // b5: invokestatic org/rusherhack/core/setting/Setting.ϓ ()Z
      // b8: ifeq de
      // bb: goto cc
      // be: ldc2_w 2272971167517144701
      // c1: lload 12
      // c3: pop2
      // c4: pop2
      // c5: checkcast net/minecraft/class_151
      // c8: invokestatic org/rusherhack/client/impl/events/game/render/EventRenderFog.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // cb: athrow
      // cc: bipush 0
      // cd: goto df
      // d0: ldc2_w 2272971167517144701
      // d3: lload 12
      // d5: pop2
      // d6: pop2
      // d7: checkcast net/minecraft/class_151
      // da: invokestatic org/rusherhack/client/impl/events/game/render/EventRenderFog.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // dd: athrow
      // de: bipush 1
      // df: ldc2_w 2273108181053750040
      // e2: lload 12
      // e4: pop2
      // e5: pop2
      // e6: invokestatic org/rusherhack/core/setting/Setting.Ǭ (Z)V
      // e9: return
   }

   public void ǡ(float var1) {
      long var2 = a ^ 26715613720221L;
      long var10002 = 4198832943350567773L;
      this.ʞ = var1;
   }

   public void ϒ(float var1) {
      long var2 = a ^ 18919428707809L;
      long var10002 = -9135287789259501926L;
      this.ɟ = var1;
   }

   public void ԓ(float var1) {
      long var2 = a ^ 79782933802118L;
      long var10002 = -551282177928734281L;
      this.щ = var1;
   }

   public void ѭ(float var1) {
      long var2 = a ^ 66232926972663L;
      long var10004 = -132847988657233978L;
      this.щ = var1;
      long var10002 = -130775767194691785L;
      this.ʞ = var1;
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
               case 0 -> 35;
               case 1 -> 7;
               case 2 -> 40;
               case 3 -> 18;
               case 4 -> 50;
               case 5 -> 5;
               case 6 -> 63;
               case 7 -> 43;
               case 8 -> 47;
               case 9 -> 45;
               case 10 -> 60;
               case 11 -> 34;
               case 12 -> 61;
               case 13 -> 58;
               case 14 -> 26;
               case 15 -> 4;
               case 16 -> 48;
               case 17 -> 21;
               case 18 -> 0;
               case 19 -> 62;
               case 20 -> 51;
               case 21 -> 28;
               case 22 -> 44;
               case 23 -> 52;
               case 24 -> 13;
               case 25 -> 39;
               case 26 -> 53;
               case 27 -> 32;
               case 28 -> 57;
               case 29 -> 9;
               case 30 -> 38;
               case 31 -> 42;
               case 32 -> 31;
               case 33 -> 15;
               case 34 -> 10;
               case 35 -> 54;
               case 36 -> 12;
               case 37 -> 27;
               case 38 -> 59;
               case 39 -> 33;
               case 40 -> 25;
               case 41 -> 29;
               case 42 -> 37;
               case 43 -> 8;
               case 44 -> 23;
               case 45 -> 19;
               case 46 -> 11;
               case 47 -> 46;
               case 48 -> 14;
               case 49 -> 56;
               case 50 -> 1;
               case 51 -> 17;
               case 52 -> 49;
               case 53 -> 6;
               case 54 -> 30;
               case 55 -> 55;
               case 56 -> 2;
               case 57 -> 20;
               case 58 -> 24;
               case 59 -> 22;
               case 60 -> 16;
               case 61 -> 3;
               case 62 -> 36;
               default -> 41;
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
      b[0] = "5{\u001a`Zx)a\u0018<@l9bS-Dd?g\t`A`*eS+^h4}\u000e`Ol7lS<Mc>l\u000f`m{?g\t\u001cMc>l\u000f\bGj";
      b[1] = float.class;
      d[1] = "java/lang/Float";
      b[2] = ")vw\"\u001d\u0014)v`~\u0011\u001b3=``\u0011\u000e4L49HY$\u007fb\u007f\u0003\"s&::";
      b[3] = "NbRX\u0002\u0013RxP\u0004\u0018\u0007B{\u001b\u0015\u001f\u0014D>F\u0013\u0004\u0012H~RX#\u0003Ud\\\u0018\u0017";
      b[4] = boolean.class;
      d[4] = "java/lang/Boolean";
      b[5] = "\u001doqxGm\u001dof$Kb\u0007$f:Kw\u0000U4c\u001b";
      b[6] = void.class;
      d[6] = "java/lang/Void";
      b[7] = "jM(TwLvW*\bmXfTa\u0019iP`Q;TlTuSa\u001fs\\kK<TbXhZa\b`WaZ=Tɳ";
      b[8] = "aiW:\u001d\"\u0014I\\5\fmiQO2\u0005$\u0001";
      b[9] = "<E(|\u000bU7J93j[<A=i";
      b[10] = "\u00121Ss\u0015\u0000BaI\u0011Ȯz\u0012h\u001bo\t\u001dQ=\u0018h";
      b[11] = "r/\r\u000bvv\"\u007f\u0017iρ\fr!\u001c\u0016#<z>\u0001U";
      b[12] = "[xn\\/f\u000b(t>˕\u001c[!&@3{\u0018t%G";
      b[13] = "\u0007!\\Zi\u0010\u0007{\rU\u0019κ=x\fZy\u000bP;[Rxa";
      b[14] = "wtN\fj\u0014'$Tnϧnw-\u0006\u0010v\t4x\u0005\u0017";
      b[15] = "]JvJbv\r\u001al(ѣ\f]\u0013>V~k\u001eF=Q";
      b[16] = "\b]=*tCX\r'Hʂ9\b\u0004u6h^KQv1";
      b[17] = "EEP/x1\u0015\u0015JMѕKE\u001c\u00183d,\u0006I\u001b4";
      b[18] = "`}~Z\u001fR0-d8Ĝ(`$6F\u0003O#q5A";
      b[19] = "\u0010@Cr\u001cp@\u0010Y\u0010Ʋ\n\u0010\u0019\u000bn\u0000mSL\bi";
      b[20] = "V;l\u000ep?\u0006kvléEVb$\u0012l\"\u00157'\u0015";
      b[21] = "qcT\u000e\"\u0014!3Nl'nsfW\u001d!\u0011t?I\u0011NU,pT\u00031RunXl";
      b[22] = "_v5\bi[\u000f&/jТ!_/}\u0014uF\u001cz~\u0013";
      b[23] = "\u000fx;\rM{\u000f\"j\u0002=Ǯ5!k\r]`Xb<\u0005\\\n\twf@\u0001pUez\u0004=";
      b[24] = "\u0006[XdhaFYZ#XÖ;\u0007J'2aIFY!7\u0002";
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
               var12 = f(651243512147052L, 0L);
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
               var23 = f(651243512147052L, 0L);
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
               var23 = f(651243512147052L, 0L);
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
         if (var8 != 'Q' && var8 != 'X' && var8 != 225 && var8 != 224) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 243) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 254) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'Q') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'X') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 225) {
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
         throw new RuntimeException("org/rusherhack/client/impl/events/game/render/EventRenderFog" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
