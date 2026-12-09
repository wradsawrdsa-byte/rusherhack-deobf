package org.rusherhack.client.api.feature.window;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.system.IWindowManager;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.view.SimpleView;
import org.rusherhack.client.api.ui.window.view.SimpleView$Alignment;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public abstract class PopupWindow extends Window {
   public WindowView rootView;
   public final List<WindowContent> content;
   private static final long a = C_D10D50.a(2979583604348843105L, 8048362615544099806L, MethodHandles.lookup().lookupClass()).a(146556183676873L);
   private static final Object[] n = new Object[27];
   private static final String[] o = new String[27];

   @Override
   public WindowView getRootView() {
      long var1 = a ^ 127969046213010L;
      long var10001 = 3558957928854275650L;
      return this.rootView;
   }

   @Override
   public void onClose() {
      long var1 = a ^ 96257337978165L;
      long var10000 = 7909510126015160430L;
      IWindowManager var3 = RusherHackAPI.getWindowManager();
      long var10002 = 7909739322345055829L;
      var3.closePopup(this);
   }

   public PopupWindow(String var1, Window var2, double var3, double var5) {
      long var7 = a ^ 10923028144775L;
      long var10000 = -2128017072160533353L;
      Setting[] var9 = Window.ʧ();
      double var10002;
      double var10003;
      if (var2 != null) {
         var10002 = var2.getX() + var2.getWidth() / 2.0;
         var10003 = var3;
      } else {
         long var14 = -2128744660207472942L;
         var10002 = (double)((float)Globals.mc.method_22683().method_4486() / RusherHackAPI.getThemeManager().getWindowHandler().getScale() / 2.0F);
         var10003 = var3;
      }

      var10002 -= var10003 / 2.0;
      double var10004;
      if (var2 != null) {
         var10003 = var2.getY() + var2.getHeight() / 2.0;
         var10004 = var5;
      } else {
         long var18 = -2128744660207472942L;
         var10003 = (double)((float)Globals.mc.method_22683().method_4502() / RusherHackAPI.getThemeManager().getWindowHandler().getScale() / 2.0F);
         var10004 = var5;
      }

      super(var1, var10002, var10003 - var10004 / 2.0, var3, var5);
      this.content = new ArrayList<>();
      long var10005 = -2128250297968977793L;
      SimpleView var10001 = new SimpleView(this, this.content);
      long var19 = -2128043476157420210L;
      long var20 = -2128673741956476105L;
      var10001.setAlignment(SimpleView$Alignment.CENTER);
      long var16 = -2128363220697115305L;
      this.rootView = var10001;
      var10000 = -2128214164090206314L;
      if (Setting.ԉ()) {
         d<"Ë">(new Setting[4], -2128587549272475886L, var7);
      }
   }

   public void addContent(WindowContent var1) {
      long var2 = a ^ 109842975781703L;
      long var10001 = -885373316963268161L;
      long var10002 = -885437839319383577L;
      this.content.add(var1);
   }

   @Override
   public boolean shouldSerialize(boolean var1) {
      int var10000 = 2 & 5;
      boolean var10002 = true;
      return (boolean)var10000;
   }

   static {
      d();
   }

   private static int i(long var0, long var2) {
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
               case 0 -> 10;
               case 1 -> 43;
               case 2 -> 45;
               case 3 -> 11;
               case 4 -> 30;
               case 5 -> 39;
               case 6 -> 36;
               case 7 -> 61;
               case 8 -> 17;
               case 9 -> 24;
               case 10 -> 29;
               case 11 -> 0;
               case 12 -> 52;
               case 13 -> 7;
               case 14 -> 46;
               case 15 -> 60;
               case 16 -> 8;
               case 17 -> 23;
               case 18 -> 28;
               case 19 -> 58;
               case 20 -> 37;
               case 21 -> 21;
               case 22 -> 49;
               case 23 -> 18;
               case 24 -> 31;
               case 25 -> 1;
               case 26 -> 48;
               case 27 -> 63;
               case 28 -> 26;
               case 29 -> 44;
               case 30 -> 55;
               case 31 -> 54;
               case 32 -> 4;
               case 33 -> 13;
               case 34 -> 51;
               case 35 -> 6;
               case 36 -> 25;
               case 37 -> 19;
               case 38 -> 22;
               case 39 -> 62;
               case 40 -> 40;
               case 41 -> 9;
               case 42 -> 33;
               case 43 -> 35;
               case 44 -> 12;
               case 45 -> 47;
               case 46 -> 14;
               case 47 -> 38;
               case 48 -> 42;
               case 49 -> 34;
               case 50 -> 41;
               case 51 -> 56;
               case 52 -> 32;
               case 53 -> 20;
               case 54 -> 27;
               case 55 -> 15;
               case 56 -> 2;
               case 57 -> 5;
               case 58 -> 53;
               case 59 -> 16;
               case 60 -> 59;
               case 61 -> 3;
               case 62 -> 50;
               default -> 57;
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

   private static void d() {
      n[0] = "abeQ/w}xg\r5cm{,\u001c1kk~vQ<rg>q\u0006.vk},6\nk`tm\b\u0010c`qe\u001a/";
      n[1] = "Wp9uI\bKj;)S\u001c[ip8W\u0014]l*uZ\rQ,8>Z\tMp;uL\u0014Vf1,\u0015*Ql:4L";
      n[2] = void.class;
      o[2] = "java/lang/Void";
      n[3] = "P@k\f!`LZiP;t\\Y\"A?|Z\\x\f2eV\u001c^W }Z@DC0~~bE";
      n[4] = "\u0004\u00065\u001a@5\u0018\u001c7FZ!\b\u001f|W^)\u000e\u001a&\u001aS0\u0002Z4QS4\u001e\u00067\u001aE)\u0005\u0010=C\u001c\u0010\u0004\u0004'De)\u0005\u0010=C";
      n[5] = ".$cs9O2>a/#[\"=*>'S$8ps*J(xq4eM(8`2<\u00147?a*em(8`2<l(3s";
      n[6] = "e[|\u0011v\u0007yA~Ml\u0013iB5\\k\u0000o\u0007hZp\u0006cG|\u0011W\u0017~]rQc";
      n[7] = boolean.class;
      o[7] = "java/lang/Boolean";
      n[8] = "HmOX)\u0007TwM\u00043\u0013Dt\u0006\u00157\u001bBq\\X:\u0002N1]\u001fu\u0005NqL\u0019,\\QvM\u0001u!NrX\u001a>$Nz_R\u001a\u001eNxF\u001b>\u001cS";
      n[9] = "y6Tt\u0018DP\u000fHn\u001a\u0018J\u001bXmQ\tM\b^(\f\u000fV\u000eRh\u0018Dq\u001fOr\u0016\u0004EA";
      n[10] = "\\f\b++\u0016Bn\u0012dI\nEs";
      n[11] = "zWm\u0005hEfMoYrQvN$HvYpK~\u0005{@|\u000bMGuRtIy";
      n[12] = "W\u007f$w&KW\u007f3+*DM435*QJEch{";
      n[13] = "(Bu3'\f4Xwo=\u0018$[<~9\u0010\"^f34\t.\u001egt{\u000e.^vr\"W1Ywj{*.]bq0/.Ue";
      n[14] = "\u001al2g\n33U.}\bo)A>~C~.R8;\u001ex5T4{\n3\u0012E)a\u0004s&\u001b";
      n[15] = "Jjzcv\u0013Aek,\u0017\u001dJnov";
      n[16] = "Rf+ILO\u0004?7\f,Էn;#\u0012GTQ<.\n\u00126";
      n[17] = "\u000466\\\u0006\u0015\u0002iy!\u0011\u0003\u0006.ky\u001d\u001f\u001c-\u0006\u0018A\u0000ZlvZ\u0007\u0006\u0004U?O\u0006\u001c\u001f/eS\u001d\u001ea";
      n[18] = "g+ \u0005\r\u007f5!%XsY\u0017\u000b\u0004s)\u0012g+ \u0005\r\u007f5!%X";
      n[19] = "b0}`z: v{>C˥[:kb|79;\u007f!\u007fJ";
      n[20] = "3^p xYl\u000e\"{D]`_Ky<R0Sw-#V}3wb'_n\fpo?\n\f";
      n[21] = "ROT7\t\u007f\u000eH\u00121tw\u0005Ut3\u0012t\u000fVn;\u0012q\u0007DQR\u0011{XTW \u0017$\u0017)";
      n[22] = "+\u000bg]\u000fu!\u0011}Y`lv\u0010\u007fy\u0001{nw8Z\f}(\u00188F\u0007n";
      n[23] = "sf\u000f\u0006X<y|\u0015\u000274.|\u0017\u0011Q#I%\u0006G\u0007c$zV\u0015\\";
      n[24] = "\u0012(\u001fd\u000bh\u0015k\u0002ltiFUH`I1NmGpDg";
      n[25] = "\u001b| 'Tr\u0010,# :gG?\u00159[sL&1;F\u001c\u0017%$fDqE/!;:%D?'#@\u007fX$%]";
      n[26] = "!\u0003d\u000b-+cEbU\u0014ƞ\u0018\tr\t+&z\bfJ([!V\u007fKj!{JdI\u0014";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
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
      Object var5 = n[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = o[var4];
         int var7 = var6.indexOf(8);
         Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = e(var12, var10, var11);
            if (var13 != null) {
               n[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = f(var14[var15], var10, var11);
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
               var12 = j(1087939432182670L, 0L);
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
      Object var5 = n[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = o[var4];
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
               n[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = j(1087939432182670L, 0L);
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
               var23 = j(1087939432182670L, 0L);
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
         if (var8 != 164 && var8 != 226 && var8 != 206 && var8 != 214) {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'S') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 203) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 164) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 226) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 206) {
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

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/api/feature/window/PopupWindow" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
