package org.rusherhack.client.api.events.render;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_11659;
import net.minecraft.class_11954;
import net.minecraft.class_151;
import net.minecraft.class_2586;
import net.minecraft.class_4587;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.type.EventCancellable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class EventRenderBlockEntity extends EventCancellable {
   private final boolean ü;
   private final float ѯ;
   private class_11659 ŧ;
   private final int ɫ;
   private final class_11954 є;
   private final class_4587 ì;
   private final class_2586 Ņ;
   private static final long a = C_D10D50.a(8807861200564414705L, 8238400764244684173L, MethodHandles.lookup().lookupClass()).a(281203437748771L);
   private static final Object[] b = new Object[28];
   private static final String[] e = new String[28];

   public int getPackedLight() {
      long var1 = a ^ 45310662023192L;
      long var10001 = -3480384587584550568L;
      return this.ɫ;
   }

   public boolean isWorldRender() {
      long var1 = a ^ 6315922288448L;
      long var10001 = 4100891015788492532L;
      return this.ü;
   }

   @Override
   public Stage getStage() {
      return super.getStage();
   }

   public void setNodeCollector(class_11659 var1) {
      long var2 = a ^ 33774086907063L;
      long var10002 = 3683021363131308218L;
      this.ŧ = var1;
   }

   public class_11954 getRenderState() {
      long var1 = a ^ 85138776164839L;
      long var10001 = 6795523994828707960L;
      return this.є;
   }

   public class_2586 getBlockEntity() {
      long var1 = a ^ 137393505807813L;
      long var10001 = 8821984952398316156L;
      return this.Ņ;
   }

   public class_11659 getNodeCollector() {
      long var1 = a ^ 84063797000251L;
      long var10001 = -1184188687925377994L;
      return this.ŧ;
   }

   @Override
   public Stage getPreferredStage() {
      long var1 = a ^ 131698735287648L;
      long var10000 = 6541493760667572383L;
      return Stage.PRE;
   }

   public class_4587 getPoseStack() {
      long var1 = a ^ 74214083983077L;
      long var10001 = 2399685965304112931L;
      return this.ì;
   }

   public float getPartialTicks() {
      long var1 = a ^ 80611101116103L;
      long var10001 = -3356279658527762436L;
      return this.ѯ;
   }

   public EventRenderBlockEntity(class_2586 var1, class_11954 var2, float var3, class_4587 var4, class_11659 var5, int var6, boolean var7) {
      long var8 = a ^ 100082647565340L;
      long var14 = -3190907603466325863L;
      EventRender.Ѿ();
      super();
      this.Ņ = var1;
      this.є = var2;
      this.ѯ = var3;
      this.ì = var4;
      long var10007 = -3190802691860842479L;
      this.ŧ = var5;
      this.ɫ = var6;
      this.ü = var7;

      try {
         var14 = -3191513807385237845L;
         if (Setting.ԉ()) {
            c<"ì">(new int[2], -3191776338313105587L, var8);
         }
      } catch (class_151 var11) {
         long var10001 = -3191364595912264741L;
         throw a(var11);
      }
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
               case 0 -> 16;
               case 1 -> 37;
               case 2 -> 2;
               case 3 -> 11;
               case 4 -> 21;
               case 5 -> 5;
               case 6 -> 9;
               case 7 -> 44;
               case 8 -> 4;
               case 9 -> 28;
               case 10 -> 48;
               case 11 -> 59;
               case 12 -> 57;
               case 13 -> 35;
               case 14 -> 6;
               case 15 -> 18;
               case 16 -> 62;
               case 17 -> 36;
               case 18 -> 63;
               case 19 -> 22;
               case 20 -> 54;
               case 21 -> 38;
               case 22 -> 43;
               case 23 -> 29;
               case 24 -> 60;
               case 25 -> 15;
               case 26 -> 26;
               case 27 -> 61;
               case 28 -> 34;
               case 29 -> 24;
               case 30 -> 8;
               case 31 -> 10;
               case 32 -> 27;
               case 33 -> 39;
               case 34 -> 19;
               case 35 -> 13;
               case 36 -> 20;
               case 37 -> 1;
               case 38 -> 32;
               case 39 -> 12;
               case 40 -> 51;
               case 41 -> 33;
               case 42 -> 25;
               case 43 -> 7;
               case 44 -> 47;
               case 45 -> 0;
               case 46 -> 49;
               case 47 -> 53;
               case 48 -> 46;
               case 49 -> 55;
               case 50 -> 14;
               case 51 -> 3;
               case 52 -> 52;
               case 53 -> 41;
               case 54 -> 40;
               case 55 -> 23;
               case 56 -> 50;
               case 57 -> 58;
               case 58 -> 56;
               case 59 -> 17;
               case 60 -> 42;
               case 61 -> 45;
               case 62 -> 31;
               default -> 30;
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
      b[0] = "%\u000bVj/\b9\u0011T65\u001c)\u0012\u001f'2\u000f/WT28\u0013>WB0<\u001a/Wb0<\u001a/";
      b[1] = "\u0007.$ [@\u001b4&|AT\u000b7mmE\\\r27 HE\u0001r&xL[\u001c/m|L[\f91 lC\r27\\L[\f91LEZ\u000b7\u0006`]\\\u001c%";
      b[2] = boolean.class;
      e[2] = "java/lang/Boolean";
      b[3] = "l4b{MXp.`'WL`-+6P_fhv0KYj(b{lHw2l;X";
      b[4] = "\u00184!\u0017~\u0007\u0004.#Kd\u0013\u0014-hZ`\u001b\u0012(2\u0017m\u0002\u001eh#Oi\u001c\u00035hKi\u001c\u0013#4\u0017I\u0004\u0012(2ki\u001c\u0013#4";
      b[5] = "51";
      b[6] = void.class;
      e[6] = "java/lang/Void";
      b[7] = "\u0015-[n]9\u0015-L2Q6\u000ffL,Q#\b\u0017\u001eq\u0006eB";
      b[8] = "^a";
      b[9] = "2@\b@aK2@\u001f\u001cmD(\u000b\u001f\u0002mQ/zM[=";
      b[10] = "fBB\u0001\u0003\u0016fBU]\u000f\u0019|\tUC\u000f\f{x\u0004\u001aVI";
      b[11] = int.class;
      e[11] = "java/lang/Integer";
      b[12] = float.class;
      e[12] = "java/lang/Float";
      b[13] = "B\u001f\"\u001a\u0016YB\u001f5F\u001aVXT5X\u001aC_%b\u0001C\u0007";
      b[14] = "dk\u0014x<\rdk\u0003$0\u0002~ \u0003:0\u0017yQQghQ>";
      b[15] = "=#\u0012Qdk6,\u0003\u001e\u0005e='\u0007D";
      b[16] = "\b\u0005\u0003{+\u0011V\u001f^0Fշ2Z\u0002w;HL\u0018\u001c{\u007fv";
      b[17] = "#cmB\u0016\u001cp.z\u0011p\u0089\u001aep\u000e\rCd'n\u0002I";
      b[18] = "TG{\u0001W\n\u0007\nlR1\u0002mFmA_\u0012Q\u001fdBJkS\u0015q^HW\n\u001crK1";
      b[19] = "}Mg \u0010M.\u0000psvѰD\u001b&\u007f\u0014U<\u0011nr\u0010";
      b[20] = "eNHD?Y6\u0003_\u0017YÜ\\@\t\u000e)V$\u0014\u000bD6";
      b[21] = "\u00064\u001b&P\u0005\u0019i\t\u00162b+\u000e\u0005,\u0014\b\\3\u001aq\u0006";
      b[22] = "wD-\u00033h$\t:PUńND2Q0e6E7Nm";
      b[23] = "%^<\u0018ad}B!\u0013YЫ\u001f\u0019=\u0015$9n^,G6\\#B$J`-eH9\u0012Y";
      b[24] = "`9H\u001c\u001613t_OpȳY6ZA\u001e*!:R_\u0002";
      b[25] = "\u0016X5\u0006\f\u0002E\u0015\"UjЄ/W1O\u0015\u0003U_5^\u0000";
      b[26] = "6\u001fP\t>peRGZXž\u000f\u001d\u0011E<-oC\u0015\u0004i";
      b[27] = "J`YDs\u0015\u0012|DOKћp'XI6H\u0001`I\u001b$-";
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
               var12 = j(1077550146550192L, 0L);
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
               var23 = j(1077550146550192L, 0L);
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
               var23 = j(1077550146550192L, 0L);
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
         if (var8 != 'L' && var8 != 't' && var8 != 227 && var8 != 195) {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 198) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 236) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'L') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 't') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 227) {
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
         throw new RuntimeException("org/rusherhack/client/api/events/render/EventRenderBlockEntity" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
