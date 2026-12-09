package org.rusherhack.client.api.ui.window.view;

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
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public final class TabbedView extends SimpleView {
   private WindowView ԍ;
   private static final long a = C_D10D50.a(598159216516358346L, -540546433155496034L, MethodHandles.lookup().lookupClass()).a(168165457524747L);
   private static final Object[] c = new Object[26];
   private static final String[] f = new String[26];

   public void setActiveTabView(WindowView var1) {
      long var2 = a ^ 23441788760063L;
      long var10002 = 5098094730289193477L;
      this.ԍ = var1;
   }

   public double getTabViewHeight() {
      long var1 = a ^ 66628904454687L;
      long var10001 = 2533011791679080037L;
      double var10000 = this.getHeight();
      long var10002 = 2532988208910198770L;
      return var10000 - this.getPersistentContentHeight();
   }

   public double getPersistentContentHeight() {
      long var1 = a ^ 9496203932893L;
      long var10000 = 2153896831818354049L;
      boolean var3 = WindowView.ɽ();
      TabbedView var6 = this;
      long var10002 = 2154232105666845914L;
      double var4 = super.topPadding;
      long var10001 = 2153957319232470027L;
      List var9 = this.getContent();
      var10001 = 2154406185174350978L;
      Iterator var8;
      Iterator var10 = var8 = var9.iterator();

      while (true) {
         var10001 = 2153995910295454271L;
         if (!var10.hasNext()) {
            var11 = var4;
            break;
         }

         var10001 = 2153548030093505745L;
         WindowContent var7 = (WindowContent)var8.next();
         var10002 = 2153392627372214372L;
         double var15 = var7.getHeight();
         long var10003 = 2153751154525940616L;
         var11 = var4 + var15 + var6.contentPadding;
         if (!var3) {
            break;
         }

         var4 = var11;
         var10 = var8;
      }

      return var11;
   }

   public TabbedView(String var1, Window var2, List<WindowContent> var3) {
      long var4 = a ^ 31791193658617L;
      super(var1, var2, var3);
      long var10002 = -4772096392021780221L;
      this.ԍ = null;
   }

   public List<WindowView> getTabs() {
      long var1 = a ^ 115976853874509L;
      long var10000 = -3569252915816827013L;
      boolean var9 = WindowView.Ť();
      ArrayList var4 = new ArrayList();
      long var10002 = -3570556916511507418L;
      var10002 = -3569774664139313390L;
      Iterator var8 = super.contentList.iterator();
      boolean var3 = var9;

      while (true) {
         long var10001 = -3569975683398512209L;
         if (!var8.hasNext()) {
            break;
         }

         var10001 = -3570631730051750079L;
         WindowContent var6;
         WindowContent var10 = var6 = (WindowContent)var8.next();

         label25: {
            try {
               boolean var11 = var10 instanceof WindowView;
               if (var3) {
                  break label25;
               }

               if (!var11) {
                  continue;
               }
            } catch (class_151 var7) {
               var10001 = -3569380607275473938L;
               throw a(var7);
            }

            WindowView var14 = (WindowView)var6;
            var10002 = -3570322442968358469L;
            var4.add(var14);
         }

         if (var3) {
            break;
         }
      }

      return var4;
   }

   public WindowView getActiveTabView() {
      long var1 = a ^ 62083365227573L;
      long var10001 = -1942671009660403249L;
      return this.ԍ;
   }

   @Override
   public double getLeftOffset() {
      return super.getLeftOffset();
   }

   public TabbedView(Window var1, List<WindowContent> var2) {
      long var3 = a ^ 60190177097283L;
      super(var1, var2);
      long var10002 = 6880429077041232825L;
      this.ԍ = null;
   }

   @Override
   public void renderViewContent(double var1, double var3) {
      super.renderViewContent(var1, var3);
   }

   @Override
   public List<WindowContent> getContent() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/ui/window/view/TabbedView.a J
      // 03: ldc2_w 39565661027887
      // 06: lxor
      // 07: lstore 1
      // 08: aload 0
      // 09: astore 5
      // 0b: ldc2_w 1663303690354896409
      // 0e: lload 1
      // 0f: pop2
      // 10: pop2
      // 11: invokestatic org/rusherhack/client/api/ui/window/view/WindowView.Ť ()Z
      // 14: new java/util/ArrayList
      // 17: dup
      // 18: invokespecial java/util/ArrayList.<init> ()V
      // 1b: astore 4
      // 1d: istore 3
      // 1e: aload 5
      // 20: ldc2_w 1662004046971708740
      // 23: lload 1
      // 24: pop2
      // 25: pop2
      // 26: getfield org/rusherhack/client/api/ui/window/view/WindowView.contentList Ljava/util/List;
      // 29: ldc2_w 1664034285777041008
      // 2c: lload 1
      // 2d: pop2
      // 2e: pop2
      // 2f: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 34: dup
      // 35: astore 0
      // 36: ldc2_w 1663706782951344333
      // 39: lload 1
      // 3a: pop2
      // 3b: pop2
      // 3c: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 41: ifeq 95
      // 44: aload 0
      // 45: ldc2_w 1662069995682676259
      // 48: lload 1
      // 49: pop2
      // 4a: pop2
      // 4b: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 50: checkcast org/rusherhack/client/api/ui/window/content/WindowContent
      // 53: dup
      // 54: astore 6
      // 56: instanceof org/rusherhack/client/api/ui/window/view/WindowView
      // 59: iload 3
      // 5a: ifne 90
      // 5d: ifeq 81
      // 60: goto 70
      // 63: ldc2_w 1663316697058884236
      // 66: lload 1
      // 67: pop2
      // 68: pop2
      // 69: checkcast net/minecraft/class_151
      // 6c: invokestatic org/rusherhack/client/api/ui/window/view/TabbedView.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6f: athrow
      // 70: aload 0
      // 71: goto 36
      // 74: ldc2_w 1663316697058884236
      // 77: lload 1
      // 78: pop2
      // 79: pop2
      // 7a: checkcast net/minecraft/class_151
      // 7d: invokestatic org/rusherhack/client/api/ui/window/view/TabbedView.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 80: athrow
      // 81: aload 4
      // 83: aload 6
      // 85: ldc2_w 1662356171480299737
      // 88: lload 1
      // 89: pop2
      // 8a: pop2
      // 8b: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 90: pop
      // 91: aload 0
      // 92: goto 36
      // 95: aload 4
      // 97: areturn
   }

   @Override
   public double getTopOffset() {
      long var1 = a ^ 28581543586607L;
      long var10001 = 150739661834135013L;
      return this.getTabViewHeight();
   }

   static {
      d();
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static int m(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (f[var4] != null) {
         return var4;
      } else {
         Object var5 = c[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 45;
               case 1 -> 1;
               case 2 -> 17;
               case 3 -> 3;
               case 4 -> 41;
               case 5 -> 20;
               case 6 -> 8;
               case 7 -> 14;
               case 8 -> 36;
               case 9 -> 9;
               case 10 -> 54;
               case 11 -> 48;
               case 12 -> 42;
               case 13 -> 21;
               case 14 -> 28;
               case 15 -> 23;
               case 16 -> 6;
               case 17 -> 4;
               case 18 -> 32;
               case 19 -> 44;
               case 20 -> 38;
               case 21 -> 51;
               case 22 -> 19;
               case 23 -> 59;
               case 24 -> 15;
               case 25 -> 37;
               case 26 -> 62;
               case 27 -> 22;
               case 28 -> 50;
               case 29 -> 7;
               case 30 -> 12;
               case 31 -> 39;
               case 32 -> 31;
               case 33 -> 55;
               case 34 -> 52;
               case 35 -> 5;
               case 36 -> 11;
               case 37 -> 35;
               case 38 -> 63;
               case 39 -> 27;
               case 40 -> 47;
               case 41 -> 61;
               case 42 -> 18;
               case 43 -> 43;
               case 44 -> 49;
               case 45 -> 16;
               case 46 -> 60;
               case 47 -> 58;
               case 48 -> 10;
               case 49 -> 13;
               case 50 -> 33;
               case 51 -> 26;
               case 52 -> 2;
               case 53 -> 46;
               case 54 -> 53;
               case 55 -> 25;
               case 56 -> 24;
               case 57 -> 40;
               case 58 -> 57;
               case 59 -> 56;
               case 60 -> 0;
               case 61 -> 29;
               case 62 -> 34;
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

            f[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void d() {
      c[0] = "GVY\u001bU|[L[GOhKO\u0010VK`MJJ\u001bFyA\nK\\\t~AJZZP'^M[B\tZAINYB_AAI";
      c[1] = double.class;
      f[1] = "java/lang/Double";
      c[2] = "\u0007,&?05\u001b6$c*!\u000b5or.)\r05?#0\u0001p4xl7\u00010%~5n\u000b1/e'.\u001cp\u0016x,$\u0007)\u0002~,4\r05";
      c[3] = " J\u001fRJ|>B\u0005\u001d-}/Y\bG\u000b{";
      c[4] = "6\u001fAd)J=\u0010P+HD6\u001bTq";
      c[5] = "?_?\u001b8N!W%TZR&J";
      c[6] = "]\u0004U&\"\u001bA\u001eWz8\u000fQ\u001d\u001ck<\u0007W\u0018F&1\u001e[XGa~\u0019[\u0018Vg'@D\u001fW\u007f~9[\u0018Vg'8[\u0013E";
      c[7] = boolean.class;
      f[7] = "java/lang/Boolean";
      c[8] = "RQ\f\"\u0004qNK\u000e~\u001ee^HEo\u001amXM\u001f\"\u0017tT\r\u001eeXsTM\u000fc\u0001*KJ\u000e{XP\\A\ti\u0012RTF\u001c";
      c[9] = "UKle=HUK{91GO\u0000{'1RHq)~a";
      c[10] = "=\u0007k6N@mOdMNEbBd+YzmRe,CM\u0004BksNCuQ4<";
      c[11] = "Yc\u007f%\u0004\u0010X}\u007fo5I\u000em\u0013/H@]qmk\u000b\u001f\b\u0001.uI]\u00121l~Z\u0010b";
      c[12] = "7ez-HYvh77:Ԣ\n)<5VVue\"qS";
      c[13] = "R$\u0012|3/\n\"\u0013j\r8\u0005a5jl8\bau{oi\u0003|\u0004h0&h";
      c[14] = "\twycTWEi=f%CRh|bCTqo{s%\u0013Wb0>\u0015\u0012Ibz";
      c[15] = "[:\fR.\u0010\u0002lA@@H\fq\r\"zS\u0001>\u0001\\>\u0010^kq";
      c[16] = "]P5\tOE\u0011Nq\f>U\fU\f\b_U\u0001UL\u0019\\\u0004\nH=\n\u0003Ka";
      c[17] = "\u0011\u0010\u0010#\u000fOAX\u001fX\u0018JPq\u001b4\bLNFr$\u0006\u0013CH\u00037Y\\";
      c[18] = "vG\u0018}G\u00127JUg5\u0003&K{u_2*ZX\\X\r$W[\u001cI\u000eu\\FmZQ:7";
      c[19] = "\u001a,kH\u0011q\u001b2k\u0002  ]#}\u0011\\&[N=C]1Opd\u0015\u0010#!";
      c[20] = "y8=ck%5&yf\u001aȯE|$sg*u>/`*Z";
      c[21] = "}\u0011IljA<\u001c\u0004v\u0018P-\u001d=j~C-\u0007\n\r#],QG=\"C,\u001bv";
      c[22] = ":,c8Ixcz.*'&ilX%W:\u0000*~4Z60hu'\u0017F";
      c[23] = "DBXJ\u0011E\u0005O\u0015PcT\u0014N?F\u0019@\u0018I\u001bF\u0005G2U\u0001W\u000e]\u0005r\nJ\f[\u00052\u001bI]P\u0018C\b\u0016\u0012;";
      c[24] = "\u001f\u0016T\u000b\u0010vS\b\u0010\u000eať#RM\u001b\u001cy\u0013\u0010F\bQ\t";
      c[25] = ",q\u001f\u001dO\u000fm|R\u0007=\u0018\u0011?D\u0002Q\t)yN\u001bBq/e^\u0010EIioG\u0003=";
   }

   private static Class n(long var0, long var2) {
      Class var5 = null;
      int var4 = m(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4]);
            c[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field g(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field h(Class var0, String var1, Class var2) {
      Field var3 = g(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = h(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field o(long var0, long var2) {
      int var4 = m(var0, var2);
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = f[var4];
         int var7 = var6.indexOf(8);
         Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = n(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = g(var12, var10, var11);
            if (var13 != null) {
               c[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = h(var14[var15], var10, var11);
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
               var12 = n(289102687732775L, 0L);
            }
         }
      }
   }

   private static Method g(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method h(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = g(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = h(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method p(long var0, long var2) {
      int var4 = m(var0, var2);
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = f[var4];
         int var7 = var6.indexOf(8);
         Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = n(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = g(var23, var10, var15, var13, var14);
            if (var26 != null) {
               c[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = n(289102687732775L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = h(var27[var18], var10, var15, var13, var14);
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
               var23 = n(289102687732775L, 0L);
            }
         }
      }
   }

   private static MethodHandle d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'f' && var8 != 'T' && var8 != 'w' && var8 != 'x') {
            var11 = p(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'Y') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'I') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'f') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'T') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'w') {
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

   private static Object d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = d(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/api/ui/window/view/TabbedView" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
