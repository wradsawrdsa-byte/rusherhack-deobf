package org.rusherhack.client.api.ui.theme;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_437;
import org.rusherhack.client.api.ui.hud.HudHandlerBase;
import org.rusherhack.client.api.ui.panel.PanelHandlerBase;
import org.rusherhack.client.api.ui.window.WindowHandlerBase;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public interface IThemeManager {
   long a = C_D10D50.a(1254095432078887781L, -1113710435026794554L, MethodHandles.lookup().lookupClass()).a(166438480938061L);
   Object[] d = new Object[12];
   String[] e = new String[12];

   ITheme getDefaultTheme();

   void registerTheme(ITheme var1);

   class_437 getClickGuiScreen();

   class_437 getWindowsScreen();

   default PanelHandlerBase<?> getClickGuiHandler() {
      long var1 = a ^ 22836832211842L;
      long var10001 = -8593544715388856755L;
      ITheme var10000 = this.getClickGuiTheme();
      var10001 = -8593209885858158226L;
      return var10000.getClickGuiHandler();
   }

   ITheme getHudTheme();

   @Deprecated
   default ITheme getCurrentTheme() {
      long var1 = a ^ 16939333876416L;
      long var10001 = 7061507044233199375L;
      return this.getClickGuiTheme();
   }

   default HudHandlerBase getHudHandler() {
      long var1 = a ^ 90208664740418L;
      long var10001 = -468822449965411682L;
      ITheme var10000 = this.getHudTheme();
      var10001 = -469021508365753255L;
      return var10000.getHudHandler();
   }

   default WindowHandlerBase getWindowHandler() {
      long var1 = a ^ 111158456788922L;
      long var10001 = -4862146796466677984L;
      ITheme var10000 = this.getWindowsTheme();
      var10001 = -4861920828273789055L;
      return var10000.getWindowHandler();
   }

   ITheme getWindowsTheme();

   class_437 getHudEditorScreen();

   ITheme getClickGuiTheme();

   static {
      a();
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (e[var4] != null) {
         return var4;
      } else {
         Object var5 = d[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 27;
               case 1 -> 22;
               case 2 -> 56;
               case 3 -> 51;
               case 4 -> 5;
               case 5 -> 23;
               case 6 -> 41;
               case 7 -> 59;
               case 8 -> 18;
               case 9 -> 36;
               case 10 -> 24;
               case 11 -> 57;
               case 12 -> 34;
               case 13 -> 62;
               case 14 -> 16;
               case 15 -> 55;
               case 16 -> 48;
               case 17 -> 10;
               case 18 -> 49;
               case 19 -> 40;
               case 20 -> 31;
               case 21 -> 35;
               case 22 -> 60;
               case 23 -> 44;
               case 24 -> 29;
               case 25 -> 14;
               case 26 -> 58;
               case 27 -> 53;
               case 28 -> 26;
               case 29 -> 30;
               case 30 -> 45;
               case 31 -> 11;
               case 32 -> 9;
               case 33 -> 46;
               case 34 -> 47;
               case 35 -> 61;
               case 36 -> 50;
               case 37 -> 28;
               case 38 -> 25;
               case 39 -> 6;
               case 40 -> 15;
               case 41 -> 3;
               case 42 -> 54;
               case 43 -> 7;
               case 44 -> 12;
               case 45 -> 33;
               case 46 -> 52;
               case 47 -> 37;
               case 48 -> 1;
               case 49 -> 20;
               case 50 -> 42;
               case 51 -> 0;
               case 52 -> 21;
               case 53 -> 13;
               case 54 -> 8;
               case 55 -> 17;
               case 56 -> 63;
               case 57 -> 39;
               case 58 -> 2;
               case 59 -> 4;
               case 60 -> 38;
               case 61 -> 43;
               case 62 -> 19;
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

            e[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      d[0] = "\u001c5\u0014\u001dZ&\u0000/\u0016A@2\u0010,]PD:\u0016)\u0007\u001dI#\u001ai\u0006Z\u0006'\u001b\"\u001eV\u0006\u001a'/\u0016^M\u001e\u0012)\u0012TM!";
      d[1] = "-;\u0004\u0004201!\u0006X($!\"MI,,''\u0017\u0004!5+g\u0016Cn1*,\u000eOn\f\u0016!\u0006G%";
      d[2] = " gj!\u0005\u000e<}h}\u001f\u001a,~#l\u001b\u0012*{y!\u0016\u000b&;xfY\u000b.{hcY+.{hc?\u001a!qaj\u00059.fh";
      d[3] = "RBut,{NXw(6o^[<92gX^ft?~T\u001eg3pfHT<\u0012+juQ|>2kOrs);";
      d[4] = "^'G\u0010d\"B=EL~6R>\u000e]z>T;T\u0010w'X{UW8 X;DQayf<NZy y4NZz2C\u0017AMs";
      d[5] = "\bt\u007fZ$.\u0003{n\u0015E \bpjO";
      d[6] = "\u001f\u00026Ye?A\u0005p`{5\u00056*\u0001\u007f;6\u0000/<t5\u001c\u0010NYxi\u0007\u00160\u0004/&E}";
      d[7] = "\u001c\u001178QkAFxz:zH\u0001F;VUL\u001bj\"Wo%Go|^uB\u0001\u007f6D\u0015";
      d[8] = "UGurE(\u000b@3K[\"Oxp'h/^]`K\r#\u0002Ff5PtM\u0004\r";
      d[9] = "-0M\u0016Des7\u000b/Zo7\u0010TIYe44iOXg&O\fC\u0004| 1Q\u0014K>K";
      d[10] = "\"+,<d\u0000\u007f|c~\u000f\u0011v;B#i\u0012|8]+i\u0012\u007f*gB4\u0017$=yyhD {\u001d";
      d[11] = "O,c+\u007f]\u0012{,i\u0014L\u001b<\u00191uH\u0015\u000f/4TJ\u0010,68n#O;\"n(R\u0012#6<\u0014";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = d[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(e[var4]);
            d[var4] = var5;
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
      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = e[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               d[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     d[var4] = var13;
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
               var12 = b(359960981621324L, 0L);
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
      Object var5 = d[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = e[var4];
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
               d[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(359960981621324L, 0L);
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
                     d[var4] = var19;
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
               var23 = b(359960981621324L, 0L);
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
         if (var8 != 'A' && var8 != 193 && var8 != 'd' && var8 != 222) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'p') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'Z') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'A') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 193) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'd') {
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
         throw new RuntimeException("org/rusherhack/client/api/ui/theme/IThemeManager" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
