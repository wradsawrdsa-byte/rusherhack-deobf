package org.rusherhack.client.api.ui.window.content.component;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public class ParagraphComponent extends TextComponent {
   public double heightCache;
   public int color;
   public double lineSpacing;
   public WindowView parent;
   private static final long a = C_D10D50.a(-2228576102506433641L, 8707634918349303106L, MethodHandles.lookup().lookupClass()).a(128611627398115L);
   private static final Object[] h = new Object[31];
   private static final String[] i = new String[31];

   public void setLineSpacing(double var1) {
      long var3 = a ^ 98223295705009L;
      long var10002 = -4589751750670026560L;
      this.lineSpacing = var1;
   }

   public void setColor(int var1) {
      long var2 = a ^ 124811084959226L;
      long var10002 = -2161048681519135824L;
      this.color = var1;
   }

   @Override
   public double getHeight() {
      long var1 = a ^ 125096255756282L;
      long var10001 = -576141959213072667L;
      return this.heightCache;
   }

   public ParagraphComponent(Window var1, String var2) {
      this(var1, var2, 1.0);
   }

   @Override
   public void renderContent(double var1, double var3, WindowView var5) {
      long var6 = a ^ 55982861237858L;
      b<"b">(this, var5, 5879577540806056358L, var6);
      b<"b">(
         this,
         b<"l">(
            b<"l">(this, 5880515929174802550L, var6),
            b<"l">(this, 5880241112697837091L, var6),
            b<"ü">(this, 5881416191873100577L, var6),
            b<"ü">(this, 5880384760619409505L, var6),
            b<"ü">(this, 5880059292795891752L, var6),
            b<"l">(this, 5880478879270901441L, var6),
            b<"ü">(this, 5881286212194232595L, var6),
            5879606729522764793L,
            var6
         ),
         5879839487546464125L,
         var6
      );
   }

   @Override
   public double getWidth() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/ui/window/content/component/ParagraphComponent.a J
      // 03: ldc2_w 49099326267368
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 8076112859421549903
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/api/ui/window/content/component/TextComponent.æ ()[I
      // 11: astore 3
      // 12: aload 0
      // 13: ldc2_w 8075634533756844076
      // 16: lload 1
      // 17: pop2
      // 18: pop2
      // 19: getfield org/rusherhack/client/api/ui/window/content/component/ParagraphComponent.parent Lorg/rusherhack/client/api/ui/window/view/WindowView;
      // 1c: aload 3
      // 1d: ifnonnull 67
      // 20: ifnull 54
      // 23: goto 33
      // 26: ldc2_w 8075250799577574876
      // 29: lload 1
      // 2a: pop2
      // 2b: pop2
      // 2c: checkcast net/minecraft/class_151
      // 2f: invokestatic org/rusherhack/client/api/ui/window/content/component/ParagraphComponent.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 32: athrow
      // 33: aload 0
      // 34: ldc2_w 8075634533756844076
      // 37: lload 1
      // 38: pop2
      // 39: pop2
      // 3a: getfield org/rusherhack/client/api/ui/window/content/component/ParagraphComponent.parent Lorg/rusherhack/client/api/ui/window/view/WindowView;
      // 3d: ldc2_w 8075081785383593293
      // 40: lload 1
      // 41: pop2
      // 42: pop2
      // 43: invokevirtual org/rusherhack/client/api/ui/window/view/WindowView.getViewWidth ()D
      // 46: dreturn
      // 47: ldc2_w 8075250799577574876
      // 4a: lload 1
      // 4b: pop2
      // 4c: pop2
      // 4d: checkcast net/minecraft/class_151
      // 50: invokestatic org/rusherhack/client/api/ui/window/content/component/ParagraphComponent.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 53: athrow
      // 54: aload 0
      // 55: ldc2_w 8075560635326005049
      // 58: lload 1
      // 59: pop2
      // 5a: pop2
      // 5b: invokevirtual org/rusherhack/client/api/ui/window/content/WindowContent.getWindow ()Lorg/rusherhack/client/api/feature/window/Window;
      // 5e: ldc2_w 8075971890026384650
      // 61: lload 1
      // 62: pop2
      // 63: pop2
      // 64: invokevirtual org/rusherhack/client/api/feature/window/Window.getRootView ()Lorg/rusherhack/client/api/ui/window/view/WindowView;
      // 67: ldc2_w 8075081785383593293
      // 6a: lload 1
      // 6b: pop2
      // 6c: pop2
      // 6d: invokevirtual org/rusherhack/client/api/ui/window/view/WindowView.getViewWidth ()D
      // 70: dreturn
   }

   public void updateHeight() {
      long var1 = a ^ 56743549981159L;
      b<"b">(
         this,
         (double)b<"l">(
               b<"l">(
                  b<"l">(this, 4476238718261325811L, var1),
                  b<"l">(this, 4476526705714788774L, var1),
                  b<"l">(this, 4476200980090485060L, var1),
                  4475688671996952188L,
                  var1
               ),
               4475520894501870229L,
               var1
            )
            * b<"l">(b<"l">(this, 4476238718261325811L, var1), 4476001394510929007L, var1)
            * b<"ü">(this, 4475320013981484694L, var1),
         4475561725758339320L,
         var1
      );
   }

   public ParagraphComponent(Window var1, String var2, double var3) {
      long var5 = a ^ 109144046290572L;
      super(var1, var2);
      long var10008 = 2986122986041905661L;
      this.lineSpacing = 1.0;
      long var10006 = 2987913446345994131L;
      this.heightCache = 9.0;
      boolean var10005 = true;
      long var10004 = 2987148153683183814L;
      this.color = -1;
      long var10002 = 2986122986041905661L;
      this.lineSpacing = var3;
   }

   public ParagraphComponent(Window var1) {
      long var2 = a ^ 54836904987255L;
      super(var1);
      long var10006 = -1906283148764914426L;
      this.lineSpacing = 1.0;
      long var10004 = -1906040887734623384L;
      this.heightCache = 9.0;
      boolean var10003 = true;
      long var10002 = -1905258002594282435L;
      this.color = -1;
   }

   static {
      c();
   }

   private static class_151 b(class_151 var0) {
      return var0;
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (i[var4] != null) {
         return var4;
      } else {
         Object var5 = h[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 9;
               case 1 -> 33;
               case 2 -> 42;
               case 3 -> 16;
               case 4 -> 11;
               case 5 -> 48;
               case 6 -> 49;
               case 7 -> 59;
               case 8 -> 7;
               case 9 -> 27;
               case 10 -> 51;
               case 11 -> 47;
               case 12 -> 45;
               case 13 -> 38;
               case 14 -> 53;
               case 15 -> 25;
               case 16 -> 28;
               case 17 -> 43;
               case 18 -> 24;
               case 19 -> 34;
               case 20 -> 50;
               case 21 -> 37;
               case 22 -> 55;
               case 23 -> 10;
               case 24 -> 32;
               case 25 -> 0;
               case 26 -> 22;
               case 27 -> 4;
               case 28 -> 17;
               case 29 -> 19;
               case 30 -> 52;
               case 31 -> 31;
               case 32 -> 20;
               case 33 -> 54;
               case 34 -> 18;
               case 35 -> 57;
               case 36 -> 1;
               case 37 -> 14;
               case 38 -> 35;
               case 39 -> 21;
               case 40 -> 3;
               case 41 -> 8;
               case 42 -> 40;
               case 43 -> 5;
               case 44 -> 63;
               case 45 -> 46;
               case 46 -> 26;
               case 47 -> 41;
               case 48 -> 30;
               case 49 -> 2;
               case 50 -> 61;
               case 51 -> 62;
               case 52 -> 29;
               case 53 -> 12;
               case 54 -> 23;
               case 55 -> 44;
               case 56 -> 36;
               case 57 -> 60;
               case 58 -> 56;
               case 59 -> 39;
               case 60 -> 6;
               case 61 -> 58;
               case 62 -> 13;
               default -> 15;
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

            i[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void c() {
      h[0] = "{|\u0001FS@gf\u0003\u001aITweH\u000bM\\q`\u0012F@E} \u0013\u0001\u000fB}`\u0002\u0007V\u001bwa\b\u001cD[` \u0005\u0007LE{`\u0003\u0006U\u001b@k\u001e\u001cbZy~\t\u0006D[`";
      h[1] = "\bA";
      h[2] = "3[\u000f'3'/A\r{)3?BFj-;9G\u001c' \"5\u0007\u000el &)[\r'6;2M\u0007~o\u00055G\ff6";
      h[3] = "\u0019s\u0019[H#\u0005i\u001b\u0007R7\u0015jP\u0016V?\u0013o\n[[&\u001f/\u000b\u001c\u0014!\u001fo\u001a\u001aMx\u0000h\u001b\u0002\u0014\u0001\u001fo\u001a\u001aM\u0000\u001fd\t";
      h[4] = "\u0016w%>[\u001b\nm'bA\u000f\u001anlsE\u0007\u001ck6>H\u001e\u0010+7y\u0007\u0019\u0010k&\u007f^@\u001aj,dL\u0000\r+!\u007fD\u001e\u0016k'~]@)d0qN\u001c\u0018u*SF\u0003\tj,uG\u001a";
      h[5] = "@)R\u0003Q\u0017\\3P_K\u0003L0\u001bNO\u000bJ5A\u0003B\u0012Fu@D\r\u0015F5QBTLL4[YF\f[ubDM\u0006@,vBM\u0016J5A";
      h[6] = ")ja&j\u0016)jvzf\u00193!vdf\f4P$=6";
      h[7] = double.class;
      i[7] = "java/lang/Double";
      h[8] = int.class;
      i[8] = "java/lang/Integer";
      h[9] = "M\u0014\u001b+&^S\u001c\u0001dDBT\u0001";
      h[10] = "\u0011n\u0002*4D\rt\u0000v.P\u001dwKg*X\u001br\u0011*'A\u00172\u0017a(U\u001bnKb)_\n2,B)_\nN\u0000j\"T\fy\u0017";
      h[11] = "@ \u0004_\u0016/K/\u0015\u0010k7X(\u001cY";
      h[12] = "<!6\u0004\u0017\n7.'Kv\u0004<%#\u0011";
      h[13] = "\u0013\"}\b0\\\u001e1jwî>\rjvF>^\b9aw";
      h[14] = "\u0006hp\u001a\u0002\u000eMmsC>\u0005=0w[WKBk&\u001bG";
      h[15] = "LB$%E\"K\fgk<=\u0017Us@D0\u001dRxt<d\u001cLw%C?M\fg";
      h[16] = "7Um2/B0\u001b.|VY`E8l*rdO7aV\u0004g[>2)_6\u001b.";
      h[17] = "Iv\u00062QINz\r&0\u000f\u0016o\u0007T\r\u0012\u001c \u0017*S\t\u001c}j";
      h[18] = "5n\u00180+y0u\u0018#U2rkI1\u000e5pnN\"Uy:qS-5rztGMh#uf\u001623r5v(s>%ln\u0015t2.x\u000f";
      h[19] = "e9|f\u000b16+%p481+AhS+\u00026vp4mljrtLimo'\u000f";
      h[20] = "uC\u0017\u0016*ur\rTXSv&H@N/\u000eu\u0002\u0010A(vq\u0003\u0015\u0014";
      h[21] = "q\u0000|a?h:\u0005\u007f8\u0003|'\u0019N>e\u007f-\u001a\u0011fmt#Zw5\u007f-5e";
      h[22] = "0B\u007f:mv5Y\u007f)\u0013)b_\u0001 u:ON.(s:\u000f\u001e%8zxpEtxjF";
      h[23] = "[cM?\u0000~^xM,~\"\u001ek\u0002\u001d\u0004'\u001cz\u0010.\"#\u0014~}rN0\u001fb\u001dy\u000e5\u000b\u0002@(\u0001'Z}\u001byA7d?\u0017=\u0017p\u001bdF}\u0007NYd\u0016\u007f\u00030\u0007\u007f\u0016\"~s\u000e}\u0014|\u0001(_=\u0004BC$\u001bkC=\u0018u[{}\u007f\u00141\r<\u0002$Eq\u001d\u0002";
      h[24] = "H1h\b\u001c2\u00034kQ 8sioIIw\f2>\tY";
      h[25] = " +\u00153@2'eV}9#\u001af@g\u00060+6\u0014tPI&5E2@xvaVd9";
      h[26] = "Dwn+YF\u000frmreR\u0012nMr\u0003A%\u007fey\bG\u0012h\u0003*\u0004\r\u0002l3/\u001f\r\u0011\u0012";
      h[27] = "\u0015\u0006eS#S\u0012H&\u001dZGB\u000b\u0000\f6TOwb\u0007%A\u0011\b9VeQ/";
      h[28] = "8\u0000;\u001b|O<\u0001>N\u0007XoLX\u0013jH]Qj\u000eg7?Zy\u001b9Hd\u000b9\u000b\u0007";
      h[29] = "\u00058jF2F\u0002v)\bKVX-7\u0002K\u0000Y\"m\u00055^B\"0";
      h[30] = ">aEeBC3rR\u001a\u001dL\"LXj\u000e!n Ka\u0012Ae`Nur";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = h[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4]);
            h[var4] = var5;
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = e(var12, var10, var11);
            if (var13 != null) {
               h[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = f(var14[var15], var10, var11);
                  if (var13 != null) {
                     h[var4] = var13;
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
               var12 = j(847708855968111L, 0L);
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = i[var4];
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
               h[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = j(847708855968111L, 0L);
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
                     h[var4] = var19;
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
               var23 = j(847708855968111L, 0L);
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
         if (var8 != 252 && var8 != 'b' && var8 != 'p' && var8 != 'g') {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'l') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 198) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 252) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'b') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'p') {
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

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/api/ui/window/content/component/ParagraphComponent" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
