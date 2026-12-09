package org.rusherhack.client.api.ui.window.content.component;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.function.Consumer;
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public final class CheckBoxComponent extends WindowContent {
   public Consumer<Boolean> valueConsumer;
   public boolean value;
   public String label;
   public final double size;
   private static final long a = C_D10D50.a(7071087884874470088L, 7903382413400482082L, MethodHandles.lookup().lookupClass()).a(233375302286433L);
   private static final Object[] c = new Object[26];
   private static final String[] d = new String[26];

   public boolean getValue() {
      long var1 = a ^ 133065643949451L;
      long var10001 = -9183581761661166579L;
      return this.value;
   }

   @Override
   public boolean keyTyped(int var1, int var2, int var3) {
      int var10000 = 5 >> 3;
      boolean var10002 = true;
      return (boolean)var10000;
   }

   public void setLabel(String var1) {
      long var2 = a ^ 18924790587399L;
      long var10002 = 6701451704123172817L;
      this.label = var1;
   }

   @Override
   public double getHeight() {
      long var1 = a ^ 31656846230791L;
      long var10001 = -574583308245373188L;
      return this.size;
   }

   public CheckBoxComponent(Window var1, double var2, String var4, boolean var5) {
      this(var1, var2, var4, var5, null);
   }

   @Override
   public boolean mouseScrolled(double var1, double var3, double var5) {
      int var10000 = 3 & 4;
      boolean var10002 = true;
      return (boolean)var10000;
   }

   @Override
   public boolean mouseClicked(double param1, double param3, int param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/api/ui/window/content/component/CheckBoxComponent.a J
      // 003: ldc2_w 88294502311011
      // 006: lxor
      // 007: lstore 6
      // 009: ldc2_w -2782659483750501279
      // 00c: lload 6
      // 00e: pop2
      // 00f: pop2
      // 010: invokestatic org/rusherhack/client/api/ui/window/content/component/TextComponent.æ ()[I
      // 013: astore 8
      // 015: aload 0
      // 016: iload 5
      // 018: istore 0
      // 019: astore 5
      // 01b: aload 5
      // 01d: dload 1
      // 01e: dload 3
      // 01f: ldc2_w -2781633644910832210
      // 022: lload 6
      // 024: pop2
      // 025: pop2
      // 026: invokevirtual org/rusherhack/client/api/ui/window/content/WindowContent.isHovered (DD)Z
      // 029: aload 8
      // 02b: ifnonnull 131
      // 02e: ifeq 12d
      // 031: goto 042
      // 034: ldc2_w -2781906061015196293
      // 037: lload 6
      // 039: pop2
      // 03a: pop2
      // 03b: checkcast net/minecraft/class_151
      // 03e: invokestatic org/rusherhack/client/api/ui/window/content/component/CheckBoxComponent.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 041: athrow
      // 042: iload 0
      // 043: aload 8
      // 045: ifnonnull 131
      // 048: goto 059
      // 04b: ldc2_w -2781906061015196293
      // 04e: lload 6
      // 050: pop2
      // 051: pop2
      // 052: checkcast net/minecraft/class_151
      // 055: invokestatic org/rusherhack/client/api/ui/window/content/component/CheckBoxComponent.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 058: athrow
      // 059: ifne 12d
      // 05c: goto 06d
      // 05f: ldc2_w -2781906061015196293
      // 062: lload 6
      // 064: pop2
      // 065: pop2
      // 066: checkcast net/minecraft/class_151
      // 069: invokestatic org/rusherhack/client/api/ui/window/content/component/CheckBoxComponent.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 06c: athrow
      // 06d: aload 5
      // 06f: dup
      // 070: ldc2_w -2781864328130276694
      // 073: lload 6
      // 075: pop2
      // 076: pop2
      // 077: invokevirtual org/rusherhack/client/api/ui/window/content/component/CheckBoxComponent.getValue ()Z
      // 07a: aload 8
      // 07c: ifnonnull 0bc
      // 07f: goto 090
      // 082: ldc2_w -2781906061015196293
      // 085: lload 6
      // 087: pop2
      // 088: pop2
      // 089: checkcast net/minecraft/class_151
      // 08c: invokestatic org/rusherhack/client/api/ui/window/content/component/CheckBoxComponent.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 08f: athrow
      // 090: ifne 0bb
      // 093: goto 0a4
      // 096: ldc2_w -2781906061015196293
      // 099: lload 6
      // 09b: pop2
      // 09c: pop2
      // 09d: checkcast net/minecraft/class_151
      // 0a0: invokestatic org/rusherhack/client/api/ui/window/content/component/CheckBoxComponent.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0a3: athrow
      // 0a4: bipush 3
      // 0a5: bipush 1
      // 0a6: ishr
      // 0a7: dup
      // 0a8: dup
      // 0a9: pop2
      // 0aa: goto 0bf
      // 0ad: ldc2_w -2781906061015196293
      // 0b0: lload 6
      // 0b2: pop2
      // 0b3: pop2
      // 0b4: checkcast net/minecraft/class_151
      // 0b7: invokestatic org/rusherhack/client/api/ui/window/content/component/CheckBoxComponent.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ba: athrow
      // 0bb: bipush 0
      // 0bc: bipush 1
      // 0bd: dup
      // 0be: pop2
      // 0bf: ldc2_w -2781977654047390691
      // 0c2: lload 6
      // 0c4: pop2
      // 0c5: pop2
      // 0c6: invokevirtual org/rusherhack/client/api/ui/window/content/component/CheckBoxComponent.setValue (Z)V
      // 0c9: aload 5
      // 0cb: ldc2_w -2781568219134920096
      // 0ce: lload 6
      // 0d0: pop2
      // 0d1: pop2
      // 0d2: getfield org/rusherhack/client/api/ui/window/content/component/CheckBoxComponent.valueConsumer Ljava/util/function/Consumer;
      // 0d5: aload 8
      // 0d7: ifnonnull 10b
      // 0da: ifnull 12d
      // 0dd: goto 0ee
      // 0e0: ldc2_w -2781906061015196293
      // 0e3: lload 6
      // 0e5: pop2
      // 0e6: pop2
      // 0e7: checkcast net/minecraft/class_151
      // 0ea: invokestatic org/rusherhack/client/api/ui/window/content/component/CheckBoxComponent.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ed: athrow
      // 0ee: aload 5
      // 0f0: ldc2_w -2781568219134920096
      // 0f3: lload 6
      // 0f5: pop2
      // 0f6: pop2
      // 0f7: getfield org/rusherhack/client/api/ui/window/content/component/CheckBoxComponent.valueConsumer Ljava/util/function/Consumer;
      // 0fa: goto 10b
      // 0fd: ldc2_w -2781906061015196293
      // 100: lload 6
      // 102: pop2
      // 103: pop2
      // 104: checkcast net/minecraft/class_151
      // 107: invokestatic org/rusherhack/client/api/ui/window/content/component/CheckBoxComponent.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 10a: athrow
      // 10b: aload 5
      // 10d: ldc2_w -2781864328130276694
      // 110: lload 6
      // 112: pop2
      // 113: pop2
      // 114: invokevirtual org/rusherhack/client/api/ui/window/content/component/CheckBoxComponent.getValue ()Z
      // 117: ldc2_w -2782513989664389871
      // 11a: lload 6
      // 11c: pop2
      // 11d: pop2
      // 11e: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 121: ldc2_w -2781227859307395077
      // 124: lload 6
      // 126: pop2
      // 127: pop2
      // 128: invokeinterface java/util/function/Consumer.accept (Ljava/lang/Object;)V 2
      // 12d: bipush 0
      // 12e: bipush 1
      // 12f: dup
      // 130: pop2
      // 131: ireturn
   }

   public void setValueConsumer(Consumer<Boolean> var1) {
      long var2 = a ^ 1449509528077L;
      long var10002 = -2374607093547107314L;
      this.valueConsumer = var1;
   }

   @Override
   public boolean charTyped(char var1) {
      int var10000 = 2 & 5;
      boolean var10002 = true;
      return (boolean)var10000;
   }

   public CheckBoxComponent(Window var1, String var2, boolean var3) {
      this(var1, 12.0, var2, var3, null);
   }

   public double getSize() {
      long var1 = a ^ 19395126954326L;
      long var10001 = -840019256117665107L;
      return this.size;
   }

   @Override
   public double getWidth() {
      long var1 = a ^ 72203787210005L;
      long var10001 = 8076351505595098862L;
      double var10000 = this.size + 2.0;
      long var10002 = 8075357357024604749L;
      IFontRenderer var3 = this.getFontRenderer();
      long var10003 = 8075524008198507203L;
      var10003 = 8075834025921895771L;
      return var10000 + var3.getStringWidth(this.label);
   }

   public String getLabel() {
      long var1 = a ^ 43276319019343L;
      long var10001 = -6032465340707481959L;
      return this.label;
   }

   public CheckBoxComponent(Window var1, double var2, String var4, boolean var5, Consumer<Boolean> var6) {
      long var7 = a ^ 60936233523593L;
      super(var1);
      this.size = var2;
      long var10006 = 7245852598028508767L;
      this.label = var4;
      long var10004 = 7246031651897341967L;
      this.value = var5;
      long var10002 = 7246156935564478346L;
      this.valueConsumer = var6;
   }

   @Override
   public void renderContent(double var1, double var3, WindowView var5) {
   }

   public void setValue(boolean var1) {
      long var2 = a ^ 17067615829020L;
      long var10002 = 4691109839960792474L;
      this.value = var1;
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
               case 0 -> 12;
               case 1 -> 39;
               case 2 -> 46;
               case 3 -> 2;
               case 4 -> 28;
               case 5 -> 9;
               case 6 -> 61;
               case 7 -> 1;
               case 8 -> 37;
               case 9 -> 43;
               case 10 -> 56;
               case 11 -> 17;
               case 12 -> 51;
               case 13 -> 58;
               case 14 -> 29;
               case 15 -> 19;
               case 16 -> 20;
               case 17 -> 32;
               case 18 -> 38;
               case 19 -> 42;
               case 20 -> 35;
               case 21 -> 33;
               case 22 -> 31;
               case 23 -> 59;
               case 24 -> 15;
               case 25 -> 25;
               case 26 -> 30;
               case 27 -> 18;
               case 28 -> 53;
               case 29 -> 4;
               case 30 -> 3;
               case 31 -> 13;
               case 32 -> 7;
               case 33 -> 60;
               case 34 -> 50;
               case 35 -> 44;
               case 36 -> 63;
               case 37 -> 48;
               case 38 -> 40;
               case 39 -> 14;
               case 40 -> 23;
               case 41 -> 62;
               case 42 -> 52;
               case 43 -> 26;
               case 44 -> 27;
               case 45 -> 11;
               case 46 -> 41;
               case 47 -> 22;
               case 48 -> 21;
               case 49 -> 6;
               case 50 -> 54;
               case 51 -> 0;
               case 52 -> 47;
               case 53 -> 5;
               case 54 -> 49;
               case 55 -> 36;
               case 56 -> 16;
               case 57 -> 55;
               case 58 -> 57;
               case 59 -> 34;
               case 60 -> 8;
               case 61 -> 10;
               case 62 -> 45;
               default -> 24;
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
      c[0] = "\u00169<qP5\n#>-J!\u001a u<N)\u001c%/qC0\u0010e.6\f7\u0010%?0Un\u001a$5+G.\re80O0\u0016%>1Vn:#><I\u0002\u00163\u00180O0\u0016%>1V";
      c[1] = double.class;
      d[1] = "java/lang/Double";
      c[2] = "=\u0004x[*16\u000bi\u0014W)%\f`]";
      c[3] = boolean.class;
      d[3] = "java/lang/Boolean";
      c[4] = "\u0004(H\\\u001bQ\u001a R\u0013SQ\u0000*JTZJ@\nQSFQ\u0003,L";
      c[5] = "\u000eT|?\u0010Q\u0012N~c\nE\u0002M5r\u000eM\u0004Ho?\u0003T\b\bnxLS\bH\u007f~\u0015\n\u0002Iue\u0007J\u0015\bx~\u000fT\u000eH~\u007f\u0016\n5Cce!K\fVt\u007f\u0007J\u0015";
      c[6] = "!\u0002";
      c[7] = "\u001a\u0018yE6g\u0011\u0017h\nZd\u001f\u0015jEv";
      c[8] = "G\rdqD\u0015[\u0017f-^\u0001K\u0014-<Z\tM\u0011wqW\u0010AQv6\u0018\u0017A\u0011g0ANK\u0010m+S\u000e\\QT6X\u0004G\b@0X\u0014M\u0011w";
      c[9] = void.class;
      d[9] = "java/lang/Void";
      c[10] = ":+y\u001c77:+n@;8 `n^;-'\u0011<\u0007k";
      c[11] = "n\fze\fwe\u0003k*myn\bop";
      c[12] = "A@\r\u0010\u000b(]Z\u000fL\u0011<MYD]\u00154K\\\u001e\u0010\u0018-G\u001c\u0018[\u00179K@DX\u00163Z\u001c#x\u00163Z`\u000fP\u001d8\\W\u0018";
      c[13] = "$,xz0\u001fdi=\u007fN\u008a\u0018*=t'\u0002{&$h$d";
      c[14] = "Rk\\\u0011\u001a_Ff@t\u001cRFd2\u000fW\u0003Sv\u0002\u001f\u001aN";
      c[15] = "yU]\rA\u0013\u007f\r\u000b\u0010:\u001c-\tF\u0007}\fDW^\f_\u000e(Q\u0004\u0011JbyU]\rA\u0013\u007f\r\u000b\u0010:";
      c[16] = "671\u0001\n.\":-d\t+4(2dM'603\bK}+%";
      c[17] = "A[uFT!MQqK-p\u001cL\u0017SW~\u0017_\u0013NAc\u00110uL@ \u001fY1\u001eL#qK|\u001fJ`A[1R-";
      c[18] = "St`*Z\u000eGy|OY\u000bQkc\u0004@\u0004Nkk\"]b\u000e\u007fn\u007fI\bGsc3";
      c[19] = "8\t\t{\u0015}9\u001b\u0010tjq~8\nh\u0007jh\u0014mmZ b\u0007]}\u0017m\u0005\u0003]&\ro5\u0013\u0010kj*`\u001e\bz\u0006,:\u0003\u001d\u0016";
      c[20] = ")~~p\\\u000f=sb\u0015Z\u000e3Byq\\\u000eO&usD\u000f# /nQcqruu\u001e]3q`s!";
      c[21] = " \b@w!W4\u0005\\\u00128R,\u0007J\u0012eX+U@{!\n'V";
      c[22] = "`c\u0017q\u0012\u007ftn\u000b\u0014\u0000~z_\u0010p\u0012~\u0006;\u001cr\n\u007fj=Fo\u001f\u0013";
      c[23] = "38\u0013g\u0013\u001c'5\u000f\u0002\u0007pj6Am\u000e\u001b7!\u001cknO9f\u0012b\u0005\u0012.;\u0014\u0002";
      c[24] = "k\u0011Xj\u0006\"j\u0003Aey ;\u001cr`\u001f3\f\rZk\u00145;\u001a<7\u0012v?\u0019\u0002;\u0018r2`";
      c[25] = "wP}\u000ez\u001b>\\pB\u0014\u0018'RpFhq|P&BrNs]aP\u0014O\"\\}\u0001*\r!I{>";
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
               var12 = f(840990374436147L, 0L);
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
               var23 = f(840990374436147L, 0L);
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
               var23 = f(840990374436147L, 0L);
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
         if (var8 != 232 && var8 != 216 && var8 != 'k' && var8 != 220) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 250) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 241) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 232) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 216) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'k') {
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
         throw new RuntimeException("org/rusherhack/client/api/ui/window/content/component/CheckBoxComponent" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
