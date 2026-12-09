package org.rusherhack.client.api.system;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import net.minecraft.class_1297;
import net.minecraft.class_2561;
import org.rusherhack.client.api.utils.objects.PlayerRelation;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public interface IRelationManager {
   long a = C_D10D50.a(-3976838920863553225L, -304363387434985301L, MethodHandles.lookup().lookupClass()).a(279796661956824L);
   Object[] c = new Object[15];
   String[] d = new String[15];

   void addEnemy(String var1);

   default boolean isFriend(class_1297 var1) {
      long var2 = a ^ 33833501898847L;
      class_2561 var10001 = a<"ë">(var1, 360493462930205636L, var2);
      long var10002 = 360966343873149227L;
      String var6 = var10001.getString();
      var10002 = 361373424448074484L;
      return this.isFriend(var6);
   }

   boolean isFriend(String var1);

   void addFriend(String var1);

   void removeFriend(String var1);

   default boolean isEnemy(class_1297 var1) {
      long var2 = a ^ 124658137684601L;
      class_2561 var10001 = a<"ë">(var1, 7432862707018189282L, var2);
      long var10002 = 7432073391478233869L;
      String var6 = var10001.getString();
      var10002 = 7432273272312746908L;
      return this.isEnemy(var6);
   }

   boolean isEnemy(String var1);

   default void addFriend(class_1297 var1) {
      long var2 = a ^ 78306198287757L;
      class_2561 var10001 = a<"ë">(var1, 5247506209890854422L, var2);
      long var10002 = 5246747473138119929L;
      String var6 = var10001.getString();
      var10002 = 5246795036676717823L;
      this.addFriend(var6);
   }

   List<PlayerRelation> getEnemies();

   default void removeEnemy(class_1297 var1) {
      long var2 = a ^ 116194563754846L;
      class_2561 var10001 = a<"ë">(var1, 3891617562250713285L, var2);
      long var10002 = 3891989218930461226L;
      String var6 = var10001.getString();
      var10002 = 3891758922187577388L;
      this.removeEnemy(var6);
   }

   default void removeFriend(class_1297 var1) {
      long var2 = a ^ 137901206031144L;
      class_2561 var10001 = a<"ë">(var1, -686841498373400397L, var2);
      long var10002 = -687630908541056420L;
      String var6 = var10001.getString();
      var10002 = -687711036312304307L;
      this.removeFriend(var6);
   }

   default void addEnemy(class_1297 var1) {
      long var2 = a ^ 6632182343636L;
      class_2561 var10001 = a<"ë">(var1, -2698885257573305265L, var2);
      long var10002 = -2699503118035589472L;
      String var6 = var10001.getString();
      var10002 = -2699820956931077728L;
      this.addEnemy(var6);
   }

   void removeEnemy(String var1);

   List<PlayerRelation> getFriends();

   static {
      a();
   }

   private static int a(long var0, long var2) {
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
               case 0 -> 11;
               case 1 -> 55;
               case 2 -> 37;
               case 3 -> 44;
               case 4 -> 36;
               case 5 -> 33;
               case 6 -> 59;
               case 7 -> 30;
               case 8 -> 25;
               case 9 -> 12;
               case 10 -> 52;
               case 11 -> 7;
               case 12 -> 34;
               case 13 -> 9;
               case 14 -> 31;
               case 15 -> 27;
               case 16 -> 15;
               case 17 -> 13;
               case 18 -> 46;
               case 19 -> 39;
               case 20 -> 26;
               case 21 -> 48;
               case 22 -> 35;
               case 23 -> 2;
               case 24 -> 51;
               case 25 -> 43;
               case 26 -> 28;
               case 27 -> 40;
               case 28 -> 6;
               case 29 -> 38;
               case 30 -> 63;
               case 31 -> 16;
               case 32 -> 49;
               case 33 -> 1;
               case 34 -> 47;
               case 35 -> 24;
               case 36 -> 61;
               case 37 -> 19;
               case 38 -> 29;
               case 39 -> 17;
               case 40 -> 8;
               case 41 -> 18;
               case 42 -> 62;
               case 43 -> 10;
               case 44 -> 42;
               case 45 -> 50;
               case 46 -> 23;
               case 47 -> 5;
               case 48 -> 54;
               case 49 -> 58;
               case 50 -> 22;
               case 51 -> 21;
               case 52 -> 53;
               case 53 -> 45;
               case 54 -> 57;
               case 55 -> 20;
               case 56 -> 41;
               case 57 -> 3;
               case 58 -> 56;
               case 59 -> 60;
               case 60 -> 0;
               case 61 -> 14;
               case 62 -> 4;
               default -> 32;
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

   private static void a() {
      c[0] = "\u00032bY=p\u00032u\u00051\u007f\u0019yu\u001b1j\u001e\b'Ei.";
      c[1] = "W\u001f~\u000497W\u001fiX58MTiF5-J%8\u001fbo";
      c[2] = "/.\nph#34\b,r7#7C=v?%2\u0019p{&)r\u001e'i\"%1C\u0017H3,=\u00197u8\r=\u0003?}32";
      c[3] = "<1Ve\u007f&7>G*\u0002>$9Nc";
      c[4] = boolean.class;
      d[4] = "java/lang/Boolean";
      c[5] = void.class;
      d[5] = "java/lang/Void";
      c[6] = "<=7 -g72&oLi<9\"5";
      c[7] = "\u00199\u001e\u001eBsI;\u0004/Yy\\6\bCk)\u001ciP/\u0005+\u0011$T\u0011Z~_3o";
      c[8] = "v\u0011qh\u0014J2Z ?r\u001f G\u0000b\u001f\u0013=+wm\u0015G2S5\u007fI\u001cL\u00103?\f\f3\u0014#x\u0016v";
      c[9] = "B1o\u0003GM\u0006z>T!\u000b\u0015n4\u0011L<\u001ef6\u001e!K\u0011lb\u0011Y\t\u000309o\u001a\u000fCu)\u0010\u001e\u001f\u0004oS";
      c[10] = "\bD`\u0004PpL\u000f1S6-I0&\t[*^~f\u0001Q}L\u0006$\u0013\r&2Em\u000bPpUC;\u0012]L";
      c[11] = "\u0000@X\u0016\f\u0003D\u000b\tAjEW\u001f\u0003\u0004\u0007q@\u001b\t\u001c\u0006?\u0000\u0013\u0003K\u0014GB\u0001_\u0010j\u0004DA\u001a\u0000\u0015\u0000T\u0006\u0000z";
      c[12] = "AdrTe>\u001e1<C^o\u0015'\u0018Z$a\u001e4C\u001c7gI%;^%;\u0012[";
      c[13] = "\u000b%\\l\b\u001eOn\r;nK]s.z\u000fOWs`:\u0007E\u0000a\u0018x\u0015\u0019[\u001f[~U\\K`_n\u0012F1";
      c[14] = "\u001fB\u001bsT8[\tJ$2e^5ArWu%BNx\u0003z]\u0000\\$X\u0004\u001eIDy\u000ec\u0018\u001f]t2";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = d[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               c[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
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
               var12 = b(439217502440867L, 0L);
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = d[var4];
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
               c[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(439217502440867L, 0L);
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
               var23 = b(439217502440867L, 0L);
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
         if (var8 != 211 && var8 != 231 && var8 != 243 && var8 != 165) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 235) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'f') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 211) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 231) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 243) {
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
         throw new RuntimeException("org/rusherhack/client/api/system/IRelationManager" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
