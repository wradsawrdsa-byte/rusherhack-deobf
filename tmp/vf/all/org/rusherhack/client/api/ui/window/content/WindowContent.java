package org.rusherhack.client.api.ui.window.content;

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
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.ui.window.context.ContextAction;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.interfaces.IClickable;
import org.rusherhack.core.interfaces.IScrollable;
import org.rusherhack.core.interfaces.ITickable;
import org.rusherhack.core.interfaces.ITypeable;
import org.rusherhack.local.LocalAccess;

public abstract class WindowContent implements IClickable, ITypeable, IScrollable, ITickable {
   public double y;
   public final Window window;
   public double x;
   public List<ContextAction> contextMenu;
   private static int[] Ɂ;
   private static final long b = C_D10D50.a(-5859873555009412700L, 8502644271663046857L, MethodHandles.lookup().lookupClass()).a(149070825356666L);
   private static final Object[] n = new Object[24];
   private static final String[] o = new String[24];

   public abstract void renderContent(double var1, double var3, WindowView var5);

   public List<ContextAction> getContextMenu() {
      long var1 = b ^ 98888452316143L;
      long var10001 = -5051496405672957250L;
      return this.contextMenu;
   }

   public IFontRenderer getFontRenderer() {
      long var1 = b ^ 29546831310961L;
      long var10001 = 5944167853368300828L;
      var10001 = 5944063553744844454L;
      return this.window.getFontRenderer();
   }

   public IRenderer2D getRenderer() {
      long var1 = b ^ 89152063147798L;
      long var10001 = 3250093568349186683L;
      var10001 = 3250661325144916757L;
      return this.window.getRenderer();
   }

   public void unfocus() {
   }

   public double getX() {
      long var1 = b ^ 99161954680215L;
      long var10001 = 6889235924497980971L;
      return this.x;
   }

   public WindowContent(Window var1) {
      long var2 = b ^ 110209869861669L;
      super();
      ArrayList var10003 = new ArrayList();
      long var10004 = -1067556503948025228L;
      this.contextMenu = var10003;
      this.window = var1;
   }

   public abstract double getHeight();

   public Window getWindow() {
      long var1 = b ^ 64206302826714L;
      long var10001 = 8275027388277814711L;
      return this.window;
   }

   public double getY() {
      long var1 = b ^ 65014476857351L;
      long var10001 = 4759446761202159050L;
      return this.y;
   }

   public double setX(double var1) {
      long var3 = b ^ 133533061896724L;
      long var10003 = 8653764334136261032L;
      this.x = var1;
      return var1;
   }

   @Override
   public boolean isHovered(double param1, double param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/api/ui/window/content/WindowContent.b J
      // 003: ldc2_w 63483503869355
      // 006: lxor
      // 007: lstore 5
      // 009: ldc2_w 6890951065761943377
      // 00c: lload 5
      // 00e: pop2
      // 00f: pop2
      // 010: invokestatic org/rusherhack/client/api/ui/window/content/WindowContent.ǭ ()[I
      // 013: astore 7
      // 015: aload 0
      // 016: ldc2_w 6892704566677100742
      // 019: lload 5
      // 01b: pop2
      // 01c: pop2
      // 01d: getfield org/rusherhack/client/api/ui/window/content/WindowContent.window Lorg/rusherhack/client/api/feature/window/Window;
      // 020: dload 1
      // 021: dload 3
      // 022: ldc2_w 6892588191527975500
      // 025: lload 5
      // 027: pop2
      // 028: pop2
      // 029: invokevirtual org/rusherhack/client/api/feature/window/Window.isHovered (DD)Z
      // 02c: aload 7
      // 02e: ifnonnull 152
      // 031: ifeq 14e
      // 034: goto 045
      // 037: ldc2_w 6890592480316086252
      // 03a: lload 5
      // 03c: pop2
      // 03d: pop2
      // 03e: checkcast net/minecraft/class_151
      // 041: invokestatic org/rusherhack/client/api/ui/window/content/WindowContent.d (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 044: athrow
      // 045: dload 1
      // 046: aload 0
      // 047: ldc2_w 6892504149488360983
      // 04a: lload 5
      // 04c: pop2
      // 04d: pop2
      // 04e: getfield org/rusherhack/client/api/ui/window/content/WindowContent.x D
      // 051: dcmpl
      // 052: aload 7
      // 054: ifnonnull 152
      // 057: goto 068
      // 05a: ldc2_w 6890592480316086252
      // 05d: lload 5
      // 05f: pop2
      // 060: pop2
      // 061: checkcast net/minecraft/class_151
      // 064: invokestatic org/rusherhack/client/api/ui/window/content/WindowContent.d (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 067: athrow
      // 068: iflt 14e
      // 06b: goto 07c
      // 06e: ldc2_w 6890592480316086252
      // 071: lload 5
      // 073: pop2
      // 074: pop2
      // 075: checkcast net/minecraft/class_151
      // 078: invokestatic org/rusherhack/client/api/ui/window/content/WindowContent.d (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 07b: athrow
      // 07c: dload 1
      // 07d: aload 0
      // 07e: ldc2_w 6892504149488360983
      // 081: lload 5
      // 083: pop2
      // 084: pop2
      // 085: getfield org/rusherhack/client/api/ui/window/content/WindowContent.x D
      // 088: aload 0
      // 089: ldc2_w 6890511451434984920
      // 08c: lload 5
      // 08e: pop2
      // 08f: pop2
      // 090: invokevirtual org/rusherhack/client/api/ui/window/content/WindowContent.getWidth ()D
      // 093: dadd
      // 094: dcmpg
      // 095: aload 7
      // 097: ifnonnull 152
      // 09a: goto 0ab
      // 09d: ldc2_w 6890592480316086252
      // 0a0: lload 5
      // 0a2: pop2
      // 0a3: pop2
      // 0a4: checkcast net/minecraft/class_151
      // 0a7: invokestatic org/rusherhack/client/api/ui/window/content/WindowContent.d (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0aa: athrow
      // 0ab: ifgt 14e
      // 0ae: goto 0bf
      // 0b1: ldc2_w 6890592480316086252
      // 0b4: lload 5
      // 0b6: pop2
      // 0b7: pop2
      // 0b8: checkcast net/minecraft/class_151
      // 0bb: invokestatic org/rusherhack/client/api/ui/window/content/WindowContent.d (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0be: athrow
      // 0bf: dload 3
      // 0c0: aload 0
      // 0c1: ldc2_w 6890772418146111590
      // 0c4: lload 5
      // 0c6: pop2
      // 0c7: pop2
      // 0c8: getfield org/rusherhack/client/api/ui/window/content/WindowContent.y D
      // 0cb: dcmpl
      // 0cc: aload 7
      // 0ce: ifnonnull 152
      // 0d1: goto 0e2
      // 0d4: ldc2_w 6890592480316086252
      // 0d7: lload 5
      // 0d9: pop2
      // 0da: pop2
      // 0db: checkcast net/minecraft/class_151
      // 0de: invokestatic org/rusherhack/client/api/ui/window/content/WindowContent.d (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e1: athrow
      // 0e2: iflt 14e
      // 0e5: goto 0f6
      // 0e8: ldc2_w 6890592480316086252
      // 0eb: lload 5
      // 0ed: pop2
      // 0ee: pop2
      // 0ef: checkcast net/minecraft/class_151
      // 0f2: invokestatic org/rusherhack/client/api/ui/window/content/WindowContent.d (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0f5: athrow
      // 0f6: dload 3
      // 0f7: aload 0
      // 0f8: ldc2_w 6890772418146111590
      // 0fb: lload 5
      // 0fd: pop2
      // 0fe: pop2
      // 0ff: getfield org/rusherhack/client/api/ui/window/content/WindowContent.y D
      // 102: aload 0
      // 103: ldc2_w 6890918024148653324
      // 106: lload 5
      // 108: pop2
      // 109: pop2
      // 10a: invokevirtual org/rusherhack/client/api/ui/window/content/WindowContent.getHeight ()D
      // 10d: dadd
      // 10e: dcmpg
      // 10f: aload 7
      // 111: ifnonnull 152
      // 114: goto 125
      // 117: ldc2_w 6890592480316086252
      // 11a: lload 5
      // 11c: pop2
      // 11d: pop2
      // 11e: checkcast net/minecraft/class_151
      // 121: invokestatic org/rusherhack/client/api/ui/window/content/WindowContent.d (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 124: athrow
      // 125: ifgt 14e
      // 128: goto 139
      // 12b: ldc2_w 6890592480316086252
      // 12e: lload 5
      // 130: pop2
      // 131: pop2
      // 132: checkcast net/minecraft/class_151
      // 135: invokestatic org/rusherhack/client/api/ui/window/content/WindowContent.d (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 138: athrow
      // 139: bipush 3
      // 13a: bipush 5
      // 13b: iand
      // 13c: dup
      // 13d: dup
      // 13e: pop2
      // 13f: ireturn
      // 140: ldc2_w 6890592480316086252
      // 143: lload 5
      // 145: pop2
      // 146: pop2
      // 147: checkcast net/minecraft/class_151
      // 14a: invokestatic org/rusherhack/client/api/ui/window/content/WindowContent.d (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 14d: athrow
      // 14e: bipush 0
      // 14f: bipush 1
      // 150: dup
      // 151: pop2
      // 152: ireturn
   }

   public abstract double getWidth();

   public double setY(double var1) {
      long var3 = b ^ 11492632574117L;
      long var10003 = 1922688282333992296L;
      this.y = var1;
      return var1;
   }

   public void setContextMenu(List<ContextAction> var1) {
      long var2 = b ^ 14690629847980L;
      long var10002 = 3001137210287717117L;
      this.contextMenu = var1;
   }

   public static void ο(int[] var0) {
      Ɂ = var0;
   }

   public static int[] ǭ() {
      return Ɂ;
   }

   static {
      long var0 = b ^ 112057835446055L;
      a();
      long var10000 = -203278626188382755L;
      if (ǭ() != null) {
         c<"$">(new int[3], -203563821525826300L, var0);
      }
   }

   private static class_151 d(class_151 var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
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
               case 0 -> 4;
               case 1 -> 49;
               case 2 -> 63;
               case 3 -> 34;
               case 4 -> 38;
               case 5 -> 6;
               case 6 -> 41;
               case 7 -> 57;
               case 8 -> 14;
               case 9 -> 19;
               case 10 -> 62;
               case 11 -> 47;
               case 12 -> 10;
               case 13 -> 26;
               case 14 -> 23;
               case 15 -> 43;
               case 16 -> 15;
               case 17 -> 1;
               case 18 -> 18;
               case 19 -> 5;
               case 20 -> 46;
               case 21 -> 22;
               case 22 -> 3;
               case 23 -> 44;
               case 24 -> 11;
               case 25 -> 13;
               case 26 -> 35;
               case 27 -> 12;
               case 28 -> 16;
               case 29 -> 45;
               case 30 -> 2;
               case 31 -> 54;
               case 32 -> 61;
               case 33 -> 0;
               case 34 -> 17;
               case 35 -> 39;
               case 36 -> 53;
               case 37 -> 58;
               case 38 -> 9;
               case 39 -> 48;
               case 40 -> 29;
               case 41 -> 36;
               case 42 -> 40;
               case 43 -> 32;
               case 44 -> 55;
               case 45 -> 30;
               case 46 -> 31;
               case 47 -> 8;
               case 48 -> 25;
               case 49 -> 20;
               case 50 -> 21;
               case 51 -> 50;
               case 52 -> 33;
               case 53 -> 42;
               case 54 -> 56;
               case 55 -> 51;
               case 56 -> 28;
               case 57 -> 24;
               case 58 -> 59;
               case 59 -> 7;
               case 60 -> 52;
               case 61 -> 27;
               case 62 -> 37;
               default -> 60;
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

   private static void a() {
      n[0] = "R'/hOhN=-4U|^>f%QtX;<h\\mT{.#\\iH'-hJtS1'1\u0013JT;,)J";
      n[1] = double.class;
      o[1] = "java/lang/Double";
      n[2] = boolean.class;
      o[2] = "java/lang/Boolean";
      n[3] = "SR\u000f;\u000f{OH\rg\u0015o_KFv\u0011gYN\u001c;\u001c~U\u000e\u001d|SyUN\fz\n _O\u0006a\u0018`H\u000e?|\u0013jSW+z\u0013zYN\u001c";
      n[4] = "\u001aZMlT+\u001aZZ0X$\u0000\u0011Z.X1\u0007`\bw\b";
      n[5] = "KU";
      n[6] = "k\u001bX>Dqu\u0013Bq&mr\u000e";
      n[7] = "F`t\u0012UaZzvNOuJy=_K}L|g\u0012Fd@<aYIpL`=uuqGvvNBf\u001bV";
      n[8] = "w\u0012";
      n[9] = void.class;
      o[9] = "java/lang/Void";
      n[10] = "@C\\\u00139D\\Y^O#PLZ\u0015^'XJ_O\u0013*AF\u001fIX%UJC\u0015[$_[\u001fr{$_[c^S/T]TI";
      n[11] = "\u001f\u001d/Nq(\u0014\u0012>\u0001\u0010&\u001f\u0019:[";
      n[12] = "4eyH\u001d(\u007fy@TZ\u000e(g-OL\"O |K\\/\"t?\r\u0018Nv%>H@#\"fx\f!w5!.WH>#t15";
      n[13] = "eN7V\u0017K:_-C{[_\u001boT\u0006J2O,\u0012B";
      n[14] = "8nN\u0018\u000eVg\u007fT\rbIcdF\u0003\u001d6y~\u0013\u0019^P2b";
      n[15] = "] 3\"\u0001*\u0016<\n0P0h;l#g!@0g%P6&c;>^s\u001a5t?QL";
      n[16] = "\u000b\u0010DO\u0019]T\u0001^ZuQ1G\u0011X\u0004D\u0000EN\u0003\u0005=\nMKB\f\f\b\u0012\u0010Cu";
      n[17] = "]`Gn51\u0002q]{Y>\np|s5-\u0007\f\u001a.',\u0006aNmahg";
      n[18] = "\fO\n^rQS^\u0010K\u001e@6\u001aR\\cP[N\u0011\u001a'";
      n[19] = "juZ[P\u00185d@N<ϏP$@@N\u00192|]V\u0004xn}RFQG7'L\u001e<";
      n[20] = "#w\nb8\u0007|f\u0010wT\btg.s5\bygn'h\u0019dz\u0003s+_ \u001b";
      n[21] = "\u0015;V;r&J*L.\u001e-H1N*n:j:T:\u001ezIhK y9\u0010<\u000e";
      n[22] = "\u0001\u007f|\u0019\u0000\nJcE\u000bQ\u0010 n#\bQ\u0016\u0017yEXC\u0013\u0001{(\u0019\r\r\u0015\u0003";
      n[23] = "QYO\\\u00188\u000eHUItƽk\bUG\u00069\tPHQLX";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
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
      Object var5 = n[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = o[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               n[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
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
               var12 = b(819700726140287L, 0L);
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
      Object var5 = n[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = o[var4];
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
               n[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(819700726140287L, 0L);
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
               var23 = b(819700726140287L, 0L);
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
         if (var8 != 218 && var8 != 'W' && var8 != 249 && var8 != 'G') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'I') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == '$') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 218) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'W') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 249) {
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

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/api/ui/window/content/WindowContent" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
