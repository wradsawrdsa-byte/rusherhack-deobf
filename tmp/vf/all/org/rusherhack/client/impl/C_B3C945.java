package org.rusherhack.client.impl;

import com.mojang.authlib.GameProfile;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import net.minecraft.class_151;
import net.minecraft.class_640;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.feature.command.arg.PlayerReference;
import org.rusherhack.core.command.CommandData$ArgumentData;
import org.rusherhack.core.command.argument.parser.IArg;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.local.LocalAccess;

public final class C_B3C945 implements IArg<PlayerReference> {
   private static final long a = C_D10D50.a(-2634747180465606649L, 21868309448328797L, MethodHandles.lookup().lookupClass()).a(168945782492325L);
   private static final Object[] c = new Object[34];
   private static final String[] d = new String[34];

   public PlayerReference Ȑ(CommandProcessingSink var1, String var2) {
      long var3 = a ^ 114654597343890L;
      long var10000 = 2369020079051030726L;
      boolean var10 = C_4E6970.Ĭ();
      class_640 var9 = null;
      boolean var5 = var10;
      var10000 = 2373346933096429585L;
      long var10001 = 2372667049960553651L;
      if (Globals.mc.field_1724 != null) {
         var10000 = 2373052289981208284L;
         var10001 = 2372507978413836302L;
         Collection var13 = C_A3BEC9.ѣ.getOnlinePlayers();
         var10001 = 2373157545966923223L;
         Iterator var8 = var13.iterator();

         label21:
         while (true) {
            var10001 = 2373271641875825659L;
            if (!var8.hasNext()) {
               break;
            }

            var10001 = 2372887189682364211L;
            class_640 var7;
            class_640 var14 = var7 = (class_640)var8.next();

            do {
               var10001 = 2368938404699732404L;
               GameProfile var15 = var14.method_2966();
               var10001 = 2372942176715605378L;
               String var16 = var15.name();
               long var10002 = 2372802819991632854L;
               if (!var16.equalsIgnoreCase(var2)) {
                  continue label21;
               }

               var14 = var7;
            } while (var5);

            var9 = var7;
            break;
         }
      }

      return new PlayerReference(var2, var9);
   }

   @Override
   public List<String> getSuggestions(CommandProcessingSink var1, CommandData$ArgumentData var2, String var3) {
      long var4 = a ^ 5791497336210L;
      long var10000 = -8973978769743930L;
      boolean var11 = C_4E6970.Ĭ();
      ArrayList var10 = new ArrayList();
      boolean var6 = var11;
      var10000 = -4574563738949871L;
      long var10001 = -5342393829956685L;
      if (Globals.mc.field_1724 != null) {
         var10000 = -4877985695004196L;
         var10001 = -5424522848315634L;
         Collection var14 = C_A3BEC9.ѣ.getOnlinePlayers();
         var10001 = -4702381421186345L;
         Iterator var9 = var14.iterator();

         while (true) {
            var10001 = -4537716244243205L;
            if (!var9.hasNext()) {
               break;
            }

            var10001 = -4963947715739597L;
            class_640 var7;
            class_640 var15 = var7 = (class_640)var9.next();

            label27: {
               try {
                  var10001 = -8930306987415884L;
                  GameProfile var16 = var15.method_2966();
                  var10001 = -5049691011884414L;
                  String var17 = var16.name();
                  var10001 = -4835816995119354L;
                  String var18 = var17.toLowerCase();
                  long var10002 = -4835816995119354L;
                  String var28 = var3.toLowerCase();
                  var10002 = -4766903434613492L;
                  boolean var19 = var18.contains(var28);
                  if (var6) {
                     break label27;
                  }

                  if (!var19) {
                     continue;
                  }
               } catch (class_151 var8) {
                  var10001 = -5387737540783152L;
                  throw a(var8);
               }

               long var32 = -8930306987415884L;
               GameProfile var29 = var7.method_2966();
               var32 = -5049691011884414L;
               String var30 = var29.name();
               var32 = -5277516966640756L;
               var10.add(var30);
            }

            if (var6) {
               break;
            }
         }
      }

      return var10;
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
         Object var5 = c[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 28;
               case 1 -> 32;
               case 2 -> 25;
               case 3 -> 4;
               case 4 -> 3;
               case 5 -> 8;
               case 6 -> 21;
               case 7 -> 11;
               case 8 -> 45;
               case 9 -> 30;
               case 10 -> 29;
               case 11 -> 16;
               case 12 -> 6;
               case 13 -> 53;
               case 14 -> 48;
               case 15 -> 61;
               case 16 -> 14;
               case 17 -> 41;
               case 18 -> 24;
               case 19 -> 57;
               case 20 -> 10;
               case 21 -> 27;
               case 22 -> 34;
               case 23 -> 59;
               case 24 -> 26;
               case 25 -> 49;
               case 26 -> 12;
               case 27 -> 22;
               case 28 -> 56;
               case 29 -> 19;
               case 30 -> 15;
               case 31 -> 55;
               case 32 -> 40;
               case 33 -> 38;
               case 34 -> 5;
               case 35 -> 33;
               case 36 -> 9;
               case 37 -> 47;
               case 38 -> 7;
               case 39 -> 46;
               case 40 -> 31;
               case 41 -> 36;
               case 42 -> 51;
               case 43 -> 50;
               case 44 -> 17;
               case 45 -> 62;
               case 46 -> 2;
               case 47 -> 1;
               case 48 -> 20;
               case 49 -> 44;
               case 50 -> 54;
               case 51 -> 58;
               case 52 -> 42;
               case 53 -> 60;
               case 54 -> 37;
               case 55 -> 0;
               case 56 -> 39;
               case 57 -> 35;
               case 58 -> 13;
               case 59 -> 43;
               case 60 -> 63;
               case 61 -> 23;
               case 62 -> 18;
               default -> 52;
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
      c[0] = "9J=Q;\u0004%P?\r!\u00105St\u001c%\u00183V.Q \u001c&Ttũ";
      c[1] = "s'<\u007fC\u000fs'+#O\u0000il+=O\u0015n\u001dyd\u001f";
      c[2] = "~E3w\u000f3b_1+\u0015'r\\z:\u0011/tY w\u0014+a[zɦ";
      c[3] = "5l;\u00137\u0018+d!\\Z\u00023a(\u0011m\u00040c";
      c[4] = "]B\u001d:j\u007fCJ\u0007u\bcDW";
      c[5] = "~\b^5\u0016>u\u0007Ozw0~\fK ";
      c[6] = boolean.class;
      d[6] = "java/lang/Boolean";
      c[7] = "\u0000GAn'=\u0000GV2+2\u001a\fV,+'\u001d}\u0006qz";
      c[8] = "_D\u000eMM\u001c_D\u0019\u0011A\u0013E\u000f\u0019\u000fA\u0006B~MW\u0016";
      c[9] = "$uI{h\t:}S4\u000f\b+f^n)\u000e";
      c[10] = "o\u001b\u0019\u001a4Of\u0015\u001aSwAy\u0000\u001cX0B\"3\u0015Y<p~\u001b\u0012]5E";
      c[11] = "sg\"wA~xh38<fko:q";
      c[12] = " $i#k\u0010++xl\u0006\u0014+7L'4\t/+|'";
      c[13] = "\u0001 \u00034U&\u001d:\u0001hO2\r9JyK:\u000b<\u00104F#\u0007|#vH1\u000f>\u0017";
      c[14] = "?&7\u000e9B?& R5M%m L5X\"\u001cu\u0014d";
      c[15] = "J9\u001f\u0012V_V#\u001dNLKF V_HC@%\f\u0012MGU'VҘ";
      c[16] = "l9*\"C\u000fp#(~Y\u001b` co^\bfe.c\\\u0017b%)\"A\bl((\u007fB\u0013m,cO^\u0017n*#ha\bl((\u007fB\u0013m,\u001ee_\u0011";
      c[17] = "[\u000b\u001eSG\bG\u0011\u001c\u000f]\u001cW\u0012W\u001eY\u0014Q\u0017\rST\r]W\u001f\u0018T\tA\u000b\u001cSV\u0012Y\u0014\u0018\u0013QSU\u000b\u001eSe\u0011U\u0000\u001c\u000fg\u0018R\u001c\u000b\u0018[\u001eQ";
      c[18] = "e\u001cCq*\u001bi\u0003\u0006\u0001{r(\n\u0015~uH$\t\u0010\u0001o\u0015:\u0012\u001d;c\u0016?m";
      c[19] = "_H\u0006(d\\WV\n%\u001dM\u000bO\"*yC\u0000^=(tS\u000bI\u001eL'[_Z\u0007ucBV]e";
      c[20] = "aV\"z\u001d-<X03`57KZ6Y3)K:z\tdf'fq\u0019!%K=v_e[";
      c[21] = "\rW\u0000E@x[P\u0012_$)Q[\tTs~\u000f\fQ8\u0019\"\u000bS\n\u0004Jv\rV";
      c[22] = "R\u0016XuTn^\t\u001d\u0005ɴ\u0007\b\u001f\u0002<\u000b>\u001e\u0000_dl8\u001b\b\u001b\u007f\nz\u000e\u0007\u0002\u0005\u0007nY\f\u0011{\u000bvYXa";
      c[23] = "9;\t\u0000}y{.\u0006\u0019\u0007r\u007f?\u000f\u001e|^i$\u0001\u0000jTo9\u000bz8fi8\u001c\u001czsf!fF|f{<\n\u001d{ ?B";
      c[24] = "q@l\u007fJ8+C*5q;\"InDMd K~$\u00014w\u0004\u0012";
      c[25] = "D&7fXf\u0001'7o8>\u0012\">\u0016\u0007!\u0014=)pE4\u001b$S";
      c[26] = "lSuz2\u0003.FzcH\u00194n}\u007f%\u001f\u0018CamHZ*E`z.\u0018?Jy\u0000";
      c[27] = "mRQ31~eL]>HѫT\u0010I4,y*\u0018W8!";
      c[28] = "Q5d\u001a\u0016\u0010\u0015,m\u001dtH\u0017!'\u001a\bN\u0011Lc\n\n\u0012P)9\tLXk";
      c[29] = "wn1o\u001cC5{>vfN/q\"|\u0007C3\u0017ns\u000f\u001fsq&hXKH+%l\u001b[$p\"*_%";
      c[30] = "acuO\u0016\u001f;`3\u0005-\u001a6aM\u0019]\u0006_&p\rP\u00043}wK\u0014z";
      c[31] = "f*./1 %!*6\u000f\"<Jx)b:3u..p ";
      c[32] = "\u0004@\bd#\fK\u0004\b\u007f\u001dRXC\n\u007fq`\u000f\u000eT&\u001d\bT[\u001ax#MU[\u0013\u0018";
      c[33] = "\u000b+!Yl\u0019\u0004n5B\u0000Śa-?^}\u0000\rv8\u00189~";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4]);
            c[var4] = var5;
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
      Object var5 = c[var4];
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
               c[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     c[var4] = var13;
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
               var12 = f(410391766754789L, 0L);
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
      Object var5 = c[var4];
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
               c[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f(410391766754789L, 0L);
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
                     c[var4] = var19;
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
               var23 = f(410391766754789L, 0L);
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
         if (var8 != 220 && var8 != 195 && var8 != 218 && var8 != 't') {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'U') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 237) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 220) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 195) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 218) {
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

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_B3C945" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
