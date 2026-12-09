package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.class_151;
import org.rusherhack.client.C_D4316F;
import org.rusherhack.client.api.system.waypoint.IWaypointManager;
import org.rusherhack.client.api.system.waypoint.Waypoint;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class C_74E8E5 implements IWaypointManager {
   private final C_C0B028 F;
   private static String ͺ;
   private static final long a = C_D10D50.a(-1893121121854504809L, 4367950216136675337L, MethodHandles.lookup().lookupClass()).a(62638675910239L);
   private static final Object[] b = new Object[41];
   private static final String[] c = new String[41];

   public void ρ() {
      long var1 = a ^ 127759025284183L;
      long var10000 = -3845653914849415882L;
      long var10001 = -3841982439054053909L;
      C_75C6FC var3 = C_D4316F.π.ʬ();
      long var10002 = -3841906847826860846L;
      var10002 = -3842378632791029828L;
      var3.saveConfig(this.F);
      var10001 = -3841689476376524722L;
      var10002 = -3842502164433485341L;
      C_49536B.Օ.ę();
   }

   @Override
   public void removeWaypoint(Waypoint var1) {
      long var2 = a ^ 54036309941782L;
      long var10001 = 8137875904123444883L;
      var10001 = 8137742693269832598L;
      List var6 = this.F.ɖ();
      long var10002 = 8133686022178538178L;
      var6.remove(var1);
      var10001 = 8137677769965711887L;
      var10002 = 8137430257991646114L;
      C_49536B.Օ.ę();
   }

   @Override
   public List<Waypoint> getWaypoints() {
      long var1 = a ^ 27659416197421L;
      long var10001 = 4023019613345241512L;
      var10001 = 4022903999559845037L;
      return this.F.ɖ();
   }

   @Override
   public List<Waypoint> getWaypointsForServer(String var1) {
      long var2 = a ^ 917268841753L;
      long var10000 = -6057624556167552894L;
      String var10 = ѵ();
      ArrayList var5 = new ArrayList();
      String var4 = var10;
      long var10001 = -6061639539610761828L;
      var10001 = -6061809716641277799L;
      List var11 = this.F.ɖ();
      var10001 = -6057881743318617329L;
      Iterator var9 = var11.iterator();

      while (true) {
         var10001 = -6057512679412436333L;
         if (!var9.hasNext()) {
            break;
         }

         var10001 = -6061742319464542331L;
         Waypoint var7;
         Waypoint var12 = var7 = (Waypoint)var9.next();

         label25: {
            try {
               var10001 = -6061089410868652355L;
               String var13 = var12.getServer();
               long var10002 = -6060849610091804378L;
               boolean var14 = var13.equalsIgnoreCase(var1);
               if (var4 != null) {
                  break label25;
               }

               if (!var14) {
                  continue;
               }
            } catch (class_151 var8) {
               var10001 = -6057801488727487029L;
               throw a(var8);
            }

            long var21 = -6060968054067782053L;
            var5.add(var7);
         }

         if (var4 != null) {
            break;
         }
      }

      return var5;
   }

   @Override
   public Waypoint getWaypointForCurrentServer(String var1) {
      long var2 = a ^ 77577379010866L;
      long var10000 = 4018821464908545193L;
      String var8 = ѵ();
      long var10002 = 4020584923330795959L;
      var10002 = 4020419749399774386L;
      List var10001 = this.F.ɖ();
      var10002 = 4018709491012792100L;
      Iterator var5 = var10001.iterator();
      String var4 = var8;

      label26:
      while (true) {
         long var13 = 4018374237291540152L;
         if (!var5.hasNext()) {
            return null;
         }

         long var14 = 4020336924886078382L;
         Waypoint var7;
         Waypoint var9 = var7 = (Waypoint)var5.next();

         do {
            long var15 = 4020053088610774714L;
            String var10 = var9.getName();
            var10002 = 4019690540207199501L;
            boolean var11 = var10.equalsIgnoreCase(var1);
            if (var4 == null) {
               if (!var11) {
                  continue label26;
               }

               long var16 = 4020000400759278230L;
               String var12 = var7.getServer();
               long var17 = 4020248079934147310L;
               var10002 = 4018842537108345268L;
               String var18 = C_A3BEC9.ѣ.getServerIP();
               var10002 = 4019690540207199501L;
               var11 = var12.equalsIgnoreCase(var18);
            }

            if (!var11) {
               continue label26;
            }

            var9 = var7;
         } while (var4 != null);

         return var7;
      }
   }

   public C_74E8E5() {
      long var1 = a ^ 55245725709794L;
      super();
      long var10000 = 6563376765695414393L;
      ѵ();
      this.F = new C_C0B028();
      long var10001 = 6562932333358742659L;
      long var10002 = 6565068889228475486L;
      C_75C6FC var6 = C_D4316F.π.ʬ();
      long var10004 = 6564990548844295527L;
      var10004 = 6564990548844295527L;
      var10004 = 6563839879388215710L;
      var6.registerConfig(this.F, this.F);

      try {
         var10000 = 6564264920472345292L;
         if (!Setting.ϓ()) {
            var10001 = 6564560581075386639L;
            Α("uS486b");
         }
      } catch (class_151 var4) {
         var10001 = 6563274417931042096L;
         throw a(var4);
      }
   }

   @Override
   public void addWaypoint(Waypoint var1) {
      long var2 = a ^ 8902776049896L;
      long var10001 = -4750820173433286547L;
      long var10002 = -4747103936555052520L;
      this.F.ͷ(var1);
      long var6 = -4751033807322940175L;
      var10001 = -4750228292326804132L;
      C_49536B.Օ.ę();
   }

   public static void Α(String var0) {
      ͺ = var0;
   }

   public static String ѵ() {
      return ͺ;
   }

   static {
      long var0 = a ^ 126728364316006L;
      a();
      long var10000 = 4292367055097409789L;
      if (ѵ() != null) {
         long var10001 = 4295941934666457483L;
         Α("qbzdZb");
      }
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (c[var4] != null) {
         return var4;
      } else {
         Object var5 = b[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 22;
               case 1 -> 25;
               case 2 -> 10;
               case 3 -> 14;
               case 4 -> 57;
               case 5 -> 16;
               case 6 -> 38;
               case 7 -> 53;
               case 8 -> 59;
               case 9 -> 9;
               case 10 -> 45;
               case 11 -> 47;
               case 12 -> 42;
               case 13 -> 62;
               case 14 -> 6;
               case 15 -> 41;
               case 16 -> 36;
               case 17 -> 37;
               case 18 -> 33;
               case 19 -> 54;
               case 20 -> 20;
               case 21 -> 63;
               case 22 -> 31;
               case 23 -> 51;
               case 24 -> 21;
               case 25 -> 29;
               case 26 -> 49;
               case 27 -> 4;
               case 28 -> 34;
               case 29 -> 5;
               case 30 -> 28;
               case 31 -> 12;
               case 32 -> 24;
               case 33 -> 55;
               case 34 -> 1;
               case 35 -> 13;
               case 36 -> 7;
               case 37 -> 39;
               case 38 -> 30;
               case 39 -> 0;
               case 40 -> 11;
               case 41 -> 46;
               case 42 -> 26;
               case 43 -> 27;
               case 44 -> 23;
               case 45 -> 15;
               case 46 -> 40;
               case 47 -> 60;
               case 48 -> 3;
               case 49 -> 32;
               case 50 -> 61;
               case 51 -> 48;
               case 52 -> 44;
               case 53 -> 52;
               case 54 -> 8;
               case 55 -> 56;
               case 56 -> 35;
               case 57 -> 50;
               case 58 -> 17;
               case 59 -> 58;
               case 60 -> 19;
               case 61 -> 43;
               case 62 -> 2;
               default -> 18;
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

            c[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      b[0] = "!$vcv[=>t?lO-=?.hG+8ecmC>:?պ";
      b[1] = "fA4{CpmN%4>h~I,}";
      b[2] = void.class;
      c[2] = "java/lang/Void";
      b[3] = "- 1E/%1:3\u001951!9x\b2\"'|%\u000e)$+<1E\u000e56&?\u0005:";
      b[4] = boolean.class;
      c[4] = "java/lang/Boolean";
      b[5] = "u8\u0017F)\ri\"\u0015\u001a3\u0019y!^\u000b7\u0011\u007f$\u0004FЄ";
      b[6] = "y\u0014\u0013 =,e\u000e\u0011|'8u\rZm#0s\b\u0000 &4f\nZõ";
      b[7] = "\u00011\u0011\b>\f\u001d+\u0013T$\u0018\r(XE \u0010\u000b-\u0002\b%\u0014\u001e/XӼ";
      b[8] = "\u0003\u000bWY\u000bW\u0003\u000b@\u0005\u0007X\u0019@@\u001b\u0007M\u001e1\u0012BW";
      b[9] = "}J[\u007f\u0000\u0017aPY#\u001a\u0003qS\u00122\u001e\u000bwVH\u007f\u0013\u0012{\u0016_>\u001c\u0004{_\u0012\u0012\u001d\ftQ[$\u0000\u0003fQS?";
      b[10] = "D8]T\b}X\"_\b\u0012iH!\u0014\u0019\u0015zNdI\u001f\baJ&S\u0000\u001f&b\u0019_\b\u0013iG#@\u001b\u0018dN";
      b[11] = "\u00059iL\b\b\u0019#k\u0010\u0012\u001c\t  \u0001\u0016\u0014\u000f%zL\u0013\u0010\u001a' ձ";
      b[12] = ".<k\u001dyK2&iAc_\"%\"PgW$ x\u001djN(`\u007fJxJ$#\"DjG1!e]\u007f\u0010\u0016/uCdW/:";
      b[13] = "\r\u001f\u0001g|}\u0011\u0005\u0003;fi\u0001\u0006H*ba\u0007\u0003\u0012gge\u0012\u0001Hˉ";
      b[14] = "Jv4zB%T~.5 9Sc";
      b[15] = "}\u0002\u0017\u0004'Tv\r\u0006KFZ}\u0006\u0002\u0011";
      b[16] = "SWt\u0002%\u000eM_nMB\u000f\\Dc\u0017d\t";
      b[17] = "VDYO%\u0004J^[\u0013?\u0010Z]\u0010\u0002;\u0018\\XJO>\u001cIZ\u0010ɞ";
      b[18] = "P?T\u0007\n[\u0018mL\u0007vĪ`l^_G\u0004\u0019<[XJ;";
      b[19] = "h\u0017Z6]+?\t\u0017?a-5\u0004p)\u001b<5\u0002+}P,e\u001bR*Z,<x";
      b[20] = "fm/\u0002\u0005>91o\u0010i(3-r'\u000e542plW=en{\u000e\t!e:\u001fW\u0006o1otW\u0002.1S";
      b[21] = "\u007fJ\u0004C/m.\u000e\u001c\\D\u007fz\u001beD )v\u0017\u001eK4j.w^Bx}*\u001c^F9}\u0016";
      b[22] = "\n-V\u000b\u001dZ\\gVUcϪ0&F\u0006\b\r[&BG\b1";
      b[23] = "Ex#\u0014~a\u0012r#M\u001du\u00054$MfY\u0013/*SpS\u00152 )$)\u0012t.Ps#\u0012-M\u0012r$\u0017u&\u0012ve\u0017I";
      b[24] = "c\u0003&.\u0013EnTs(*Sd\u0015bTCQ6\u0005~/LEu]\u001e";
      b[25] = "I2Cw>\b\u0013'\u00103Aȴx1\u0010m/\u0001\u0003`Tu0j";
      b[26] = "%4(A\u0010(w>c\u001d.ʷ\u001ex&\u001c@\u007fs'z\\R\u0013";
      b[27] = "/TwY X1Q'7\f`p\u001b|H)\n>\u0001\"N";
      b[28] = "\u000eN4\u001d80YPy\u0014\u00046S]\u0003\u0006a4>\u0018t\u00019:GO~\u0001`Y";
      b[29] = "\u00198A\u0003E=\u0007=\u0011mξ\u0005C7\u0014PD|\u0014=\u0014\t'<\u0019aKR^l\u001cfFm";
      b[30] = "YFJ\u0005\u000e3\u0011\u0014R\u0005rԎi\u001cISM/\tT\u001bKM";
      b[31] = ".vSj\u000fQ#b\u0006%5ЅDm\u0018 ET{`\fu\n";
      b[32] = "}fgiL7cc7\u0007G\u000f#$`xIpw(ax.2bd#`Qfne#\u0007";
      b[33] = "isR!~&87J>\u0015<|#I&i:zNY)-'9>T~x!\u0000";
      b[34] = "Z\u0015rt\u0004\fD\u0010\"\u001aЛ4\u0000\u001a''\u0005MW\u0010'~f";
      b[35] = "\u001dSf\u0015=\u000b\u0010G3Z\u0007[\u001a^\u0007\b}J\u001aX\u001d=\u0007\rFLa\u0006~ZLL8e";
      b[36] = "$\u007fLvFB)(\u0019p\u007fR'b2a\u000fNN\"\u001b0\u0014\u000e%\"\u001fq\u00142";
      b[37] = ")EOI/[{O\u0004\u0015\u0011Ψ\u0012\u000e\u000f\u0014|^)\\\u0005_ ";
      b[38] = "\f\u0016ko]\u0017B\f5i6̂0W4aDAY\u0000*,M}\t\u0004<!\t\u0004Y\u0001;,6";
      b[39] = "e?\b\u0017O\u00004{\u0010\b$\u0001ag\u000e\u0007I{efV\u0019D\u0000jr\u0015A$@c>\u0002EO@g\u007f\u0002y";
      b[40] = "zWobH\u000f%\u000b/p$\u0018+\u0006>wX\u000f<\"8jJ\u0003)iab\u001b_\"\u000b?~\u001b\u000bFV`kX\t(\u00032eYb\u007f\n8=\u001b\u001b/\u000f?0$";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4]);
            b[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field b(Class var0, String var1, Class var2) {
      Field var3 = a(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = b(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field c(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = c[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               b[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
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
               var12 = b(1075429505260260L, 0L);
            }
         }
      }
   }

   private static Method a(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method b(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = a(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = b(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method d(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = c[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = b(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = a(var23, var10, var15, var13, var14);
            if (var26 != null) {
               b[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(1075429505260260L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = b(var27[var18], var10, var15, var13, var14);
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
               var23 = b(1075429505260260L, 0L);
            }
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 192 && var8 != 164 && var8 != 'L' && var8 != 248) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 250) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'X') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 192) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 164) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'L') {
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

   private static Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = a(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_74E8E5" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
