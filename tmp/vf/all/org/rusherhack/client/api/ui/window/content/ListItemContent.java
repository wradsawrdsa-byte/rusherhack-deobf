package org.rusherhack.client.api.ui.window.content;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.ui.window.view.ListView;
import org.rusherhack.client.api.ui.window.view.ListView$Column;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public abstract class ListItemContent extends WindowContent {
   public final ListView<?> listView;
   private long Е;
   private static final long a = C_D10D50.a(-2709680003678072294L, -9087979170586656338L, MethodHandles.lookup().lookupClass()).a(155077328021088L);
   private static final long g;
   private static final Object[] h = new Object[26];
   private static final String[] i = new String[26];

   public void onDoubleClick() {
   }

   public boolean isSelected() {
      long var1 = a ^ 42270968340807L;

      try {
         long var4 = -2235578062340944328L;
         var4 = -2233792390798397493L;
         if (this.listView.getSelectedItem() == this) {
            int var6 = 2 ^ 3;
            return (boolean)(2 ^ 3);
         }
      } catch (class_151 var3) {
         long var10001 = -2235503634486513644L;
         throw a(var3);
      }

      boolean var10002 = true;
      return false;
   }

   @Override
   public double getWidth() {
      long var1 = a ^ 120007065399722L;
      long var10001 = 8076338195388604117L;
      var10001 = 8076044149738052230L;
      return this.listView.getWidth();
   }

   @Override
   public double getHeight() {
      long var1 = a ^ 53071778773432L;
      long var10001 = -575477235658599390L;
      IFontRenderer var10000 = this.getFontRenderer();
      var10001 = -575594977404067418L;
      return var10000.getFontHeight() + 2.0;
   }

   public ListView<?> getListView() {
      long var1 = a ^ 104610354205779L;
      long var10001 = 1580157420524469036L;
      return this.listView;
   }

   @Override
   public boolean keyTyped(int var1, int var2, int var3) {
      int var10000 = 3 ^ 3;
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
      // 000: getstatic org/rusherhack/client/api/ui/window/content/ListItemContent.a J
      // 003: ldc2_w 137180079216860
      // 006: lxor
      // 007: lstore 6
      // 009: ldc2_w -2781991603576674512
      // 00c: lload 6
      // 00e: pop2
      // 00f: pop2
      // 010: invokestatic org/rusherhack/client/api/ui/window/content/WindowContent.ǭ ()[I
      // 013: astore 8
      // 015: aload 0
      // 016: iload 5
      // 018: istore 0
      // 019: astore 5
      // 01b: aload 5
      // 01d: dload 1
      // 01e: dload 3
      // 01f: ldc2_w -2781621244062421622
      // 022: lload 6
      // 024: pop2
      // 025: pop2
      // 026: invokevirtual org/rusherhack/client/api/ui/window/content/WindowContent.isHovered (DD)Z
      // 029: aload 8
      // 02b: ifnonnull 168
      // 02e: ifeq 164
      // 031: goto 042
      // 034: ldc2_w -2782450532189533809
      // 037: lload 6
      // 039: pop2
      // 03a: pop2
      // 03b: checkcast net/minecraft/class_151
      // 03e: invokestatic org/rusherhack/client/api/ui/window/content/ListItemContent.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 041: athrow
      // 042: iload 0
      // 043: aload 8
      // 045: ifnonnull 136
      // 048: goto 059
      // 04b: ldc2_w -2782450532189533809
      // 04e: lload 6
      // 050: pop2
      // 051: pop2
      // 052: checkcast net/minecraft/class_151
      // 055: invokestatic org/rusherhack/client/api/ui/window/content/ListItemContent.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 058: athrow
      // 059: ifne 105
      // 05c: goto 06d
      // 05f: ldc2_w -2782450532189533809
      // 062: lload 6
      // 064: pop2
      // 065: pop2
      // 066: checkcast net/minecraft/class_151
      // 069: invokestatic org/rusherhack/client/api/ui/window/content/ListItemContent.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 06c: athrow
      // 06d: aload 5
      // 06f: ldc2_w -2782047834117673179
      // 072: lload 6
      // 074: pop2
      // 075: pop2
      // 076: invokevirtual org/rusherhack/client/api/ui/window/content/ListItemContent.isSelected ()Z
      // 079: aload 8
      // 07b: ifnonnull 136
      // 07e: goto 08f
      // 081: ldc2_w -2782450532189533809
      // 084: lload 6
      // 086: pop2
      // 087: pop2
      // 088: checkcast net/minecraft/class_151
      // 08b: invokestatic org/rusherhack/client/api/ui/window/content/ListItemContent.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 08e: athrow
      // 08f: ifeq 105
      // 092: goto 0a3
      // 095: ldc2_w -2782450532189533809
      // 098: lload 6
      // 09a: pop2
      // 09b: pop2
      // 09c: checkcast net/minecraft/class_151
      // 09f: invokestatic org/rusherhack/client/api/ui/window/content/ListItemContent.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0a2: athrow
      // 0a3: ldc2_w -2781811099322102497
      // 0a6: lload 6
      // 0a8: pop2
      // 0a9: pop2
      // 0aa: invokestatic java/lang/System.currentTimeMillis ()J
      // 0ad: aload 5
      // 0af: ldc2_w -2781866248804524651
      // 0b2: lload 6
      // 0b4: pop2
      // 0b5: pop2
      // 0b6: getfield org/rusherhack/client/api/ui/window/content/ListItemContent.Е J
      // 0b9: lsub
      // 0ba: getstatic org/rusherhack/client/api/ui/window/content/ListItemContent.g J
      // 0bd: lcmp
      // 0be: aload 8
      // 0c0: ifnonnull 136
      // 0c3: goto 0d4
      // 0c6: ldc2_w -2782450532189533809
      // 0c9: lload 6
      // 0cb: pop2
      // 0cc: pop2
      // 0cd: checkcast net/minecraft/class_151
      // 0d0: invokestatic org/rusherhack/client/api/ui/window/content/ListItemContent.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d3: athrow
      // 0d4: ifge 105
      // 0d7: goto 0e8
      // 0da: ldc2_w -2782450532189533809
      // 0dd: lload 6
      // 0df: pop2
      // 0e0: pop2
      // 0e1: checkcast net/minecraft/class_151
      // 0e4: invokestatic org/rusherhack/client/api/ui/window/content/ListItemContent.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e7: athrow
      // 0e8: aload 5
      // 0ea: ldc2_w -2781733401975174043
      // 0ed: lload 6
      // 0ef: pop2
      // 0f0: pop2
      // 0f1: invokevirtual org/rusherhack/client/api/ui/window/content/ListItemContent.onDoubleClick ()V
      // 0f4: goto 105
      // 0f7: ldc2_w -2782450532189533809
      // 0fa: lload 6
      // 0fc: pop2
      // 0fd: pop2
      // 0fe: checkcast net/minecraft/class_151
      // 101: invokestatic org/rusherhack/client/api/ui/window/content/ListItemContent.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 104: athrow
      // 105: aload 5
      // 107: dup
      // 108: ldc2_w -2782385459581798493
      // 10b: lload 6
      // 10d: pop2
      // 10e: pop2
      // 10f: getfield org/rusherhack/client/api/ui/window/content/ListItemContent.listView Lorg/rusherhack/client/api/ui/window/view/ListView;
      // 112: aload 5
      // 114: ldc2_w -2782648836975770037
      // 117: lload 6
      // 119: pop2
      // 11a: pop2
      // 11b: checkcast org/rusherhack/client/api/ui/window/content/ListItemContent
      // 11e: invokevirtual org/rusherhack/client/api/ui/window/view/ListView.setSelectedItem (Lorg/rusherhack/client/api/ui/window/content/ListItemContent;)V
      // 121: ldc2_w -2781811099322102497
      // 124: lload 6
      // 126: pop2
      // 127: pop2
      // 128: invokestatic java/lang/System.currentTimeMillis ()J
      // 12b: ldc2_w -2781866248804524651
      // 12e: lload 6
      // 130: pop2
      // 131: pop2
      // 132: putfield org/rusherhack/client/api/ui/window/content/ListItemContent.Е J
      // 135: iload 0
      // 136: aload 8
      // 138: ifnonnull 168
      // 13b: ifne 164
      // 13e: goto 14f
      // 141: ldc2_w -2782450532189533809
      // 144: lload 6
      // 146: pop2
      // 147: pop2
      // 148: checkcast net/minecraft/class_151
      // 14b: invokestatic org/rusherhack/client/api/ui/window/content/ListItemContent.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 14e: athrow
      // 14f: bipush 3
      // 150: bipush 5
      // 151: iand
      // 152: dup
      // 153: dup
      // 154: pop2
      // 155: ireturn
      // 156: ldc2_w -2782450532189533809
      // 159: lload 6
      // 15b: pop2
      // 15c: pop2
      // 15d: checkcast net/minecraft/class_151
      // 160: invokestatic org/rusherhack/client/api/ui/window/content/ListItemContent.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 163: athrow
      // 164: bipush 0
      // 165: bipush 1
      // 166: dup
      // 167: pop2
      // 168: ireturn
   }

   @Override
   public void renderContent(double var1, double var3, WindowView var5) {
   }

   @Override
   public boolean mouseScrolled(double var1, double var3, double var5) {
      int var10000 = 3 >> 2;
      boolean var10002 = true;
      return (boolean)var10000;
   }

   public abstract String getAsString(ListView$Column var1);

   public ListItemContent(Window var1, ListView<?> var2) {
      long var3 = a ^ 73783433453302L;
      super(var1);
      long var10004 = -2355685271293879361L;
      this.Е = 0L;
      this.listView = var2;
   }

   @Override
   public boolean charTyped(char var1) {
      int var10000 = 3 ^ 3;
      boolean var10002 = true;
      return (boolean)var10000;
   }

   static {
      b();
      long var0 = a ^ 107587460272628L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = 8986161116089182800L;
      byte[] var6 = var2.doFinal(
         new byte[]{
            (byte)((int)(var4 >>> 56)),
            (byte)((int)(var4 >>> 48)),
            (byte)((int)(var4 >>> 40)),
            (byte)((int)(var4 >>> 32)),
            (byte)((int)(var4 >>> 24)),
            (byte)((int)(var4 >>> 16)),
            (byte)((int)(var4 >>> 8)),
            (byte)((int)var4)
         }
      );
      long var7 = ((long)var6[0] & 255L) << 56
         | ((long)var6[1] & 255L) << 48
         | ((long)var6[2] & 255L) << 40
         | ((long)var6[3] & 255L) << 32
         | ((long)var6[4] & 255L) << 24
         | ((long)var6[5] & 255L) << 16
         | ((long)var6[6] & 255L) << 8
         | (long)var6[7] & 255L;
      byte var10001 = -1;
      g = var7;
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static int e(long var0, long var2) {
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
               case 0 -> 44;
               case 1 -> 36;
               case 2 -> 59;
               case 3 -> 37;
               case 4 -> 12;
               case 5 -> 45;
               case 6 -> 22;
               case 7 -> 7;
               case 8 -> 57;
               case 9 -> 8;
               case 10 -> 33;
               case 11 -> 3;
               case 12 -> 23;
               case 13 -> 34;
               case 14 -> 17;
               case 15 -> 2;
               case 16 -> 48;
               case 17 -> 41;
               case 18 -> 0;
               case 19 -> 63;
               case 20 -> 26;
               case 21 -> 32;
               case 22 -> 19;
               case 23 -> 53;
               case 24 -> 62;
               case 25 -> 56;
               case 26 -> 21;
               case 27 -> 54;
               case 28 -> 24;
               case 29 -> 9;
               case 30 -> 39;
               case 31 -> 29;
               case 32 -> 14;
               case 33 -> 42;
               case 34 -> 1;
               case 35 -> 6;
               case 36 -> 43;
               case 37 -> 18;
               case 38 -> 46;
               case 39 -> 20;
               case 40 -> 5;
               case 41 -> 52;
               case 42 -> 38;
               case 43 -> 25;
               case 44 -> 30;
               case 45 -> 60;
               case 46 -> 27;
               case 47 -> 15;
               case 48 -> 47;
               case 49 -> 40;
               case 50 -> 11;
               case 51 -> 16;
               case 52 -> 49;
               case 53 -> 58;
               case 54 -> 50;
               case 55 -> 51;
               case 56 -> 35;
               case 57 -> 31;
               case 58 -> 10;
               case 59 -> 55;
               case 60 -> 13;
               case 61 -> 61;
               case 62 -> 28;
               default -> 4;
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

   private static void b() {
      h[0] = "M\u000e!#\u001f}Q\u0014#\u007f\u0005iA\u0017hn\u0001aG\u00122#\fxKR4h\u0003lG\u000ehk\u0002fVR\u000fK\u0002fV.#c\tmP\u00194";
      h[1] = double.class;
      i[1] = "java/lang/Double";
      h[2] = "xF#\b6 d\\!T,4t_jE(<rZ0\b%%~\u001a1Oj\"~Z I3{t[*R!;c\u001a\u0013O*1xC\u0007I*!rZ0";
      h[3] = ".\u000esY\f/2\u0014q\u0005\u0016;\"\u0017:\u0014\u00123$\u0012`Y\u001f*(Ra\u001eP-(\u0012p\u0018\tt\"\u0013z\u0003\u001b45RX\u001e\r.\b\bq\u001a=5/\bq\u0019\n";
      h[4] = long.class;
      i[4] = "java/lang/Long";
      h[5] = "\\RmQ4\\@Ho\r.HPK$\u001c*@VN~Q'YZ\u000e\u007f\u0016h^ZNn\u00101\u0007EIo\bheZS~)/LD";
      h[6] = "$\u0011\u0000\u000ff4$\u0011\u0017Sj;>Z\u0017Mj.9+E\u0014:";
      h[7] = void.class;
      i[7] = "java/lang/Void";
      h[8] = "4\u000f8`OQ?\u0000)/2D-\u001a+l";
      h[9] = boolean.class;
      i[9] = "java/lang/Boolean";
      h[10] = "\u0005f";
      h[11] = "r\u0007fp\\en\u001dd,Fq~\u001e/=Byx\u001bupO`t[t7\u0000gt\u001be1Y>k\u001cd)\u0000Gt\u001be1YFt\u0010v";
      h[12] = "\u0010\u0019Gk)\u0000\u001b\u0016V$H\u000e\u0010\u001dR~";
      h[13] = "]S;>U\u001e\u0003\u0012fp6Y\u000bPZmRO\rPllw^\u000bI\u0001:L\u0018^N{g\u000e\\\\,<kLE\u001f\u0010cx\u0007Sf";
      h[14] = "V\u0006<\u0014(U\u000bDx\u0016JK\r\u0007zr+B\u0013|=Sp\u0011\u000f@c\u0012-_";
      h[15] = "SkIWw\u0018\u000e)\rU\u0015\u000bi-\u0017_\u007f\u0002VwK\u001e$bUuC\u0005u]\u000f)\u0002^\u0015";
      h[16] = "E(F9o-\u0018j\u0002;\r0\u0019\u001e\u001b|g3\u0012\u0019\u0018`f4\u007fo\u0017{j.C0\u00040|W";
      h[17] = "7\u00196r\bf1]0vw6w\u0019,v\u0011!V\u00023v2<n\u00077`wff\u001fiiN2:\u00138\u001b";
      h[18] = "p\u007f4nyn?s)kGl\"\u007f\bn+\u007f/\u0003n7)n>j*j}|O";
      h[19] = "~ \u0013\u0015i,z7\u0018\u0016T7<\r\u001f\u00069,*!xAl8*<\u0011\u00051l8MA@:;6$\u0005\u001dn)Gs\u001c\t)?-uC\u0016hV";
      h[20] = "L\u000f\r|vjH\u0018\u0006\u007fKǵu]\u0007(ql\u001c\u0019V)6\u0010";
      h[21] = "\u0015BP|\\|H\u0000\u0014~>gTc\u0007 SmSU\u0006D\u0000b^E\u0003.\u0006=A\u0004j";
      h[22] = "y\u0013_~4;$Q\u001b|VќCR\t:i3z\u0006U68";
      h[23] = "f,)\u0014\u0010:8mtZsi0/HG\u0017k6/~F2z06\u0013\u0010\t<e1iMKxgS";
      h[24] = "\u0019\u0011DMUs\u0003Ft^Ih&\u001d\u0012Mdy\t\u0015\u0014M$-P\u0014\u0019@Mi\r@\u000b1";
      h[25] = "s'35u}w086Hh'6\u0016?.{\u0010'>4%}'0X)#76;?3t\u0007";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               h[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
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
               var12 = f(889339991741453L, 0L);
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = i[var4];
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
               h[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f(889339991741453L, 0L);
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
               var23 = f(889339991741453L, 0L);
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
         if (var8 != 'n' && var8 != 'v' && var8 != 209 && var8 != 203) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 216) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 249) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'n') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'v') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 209) {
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

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/api/ui/window/content/ListItemContent" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
