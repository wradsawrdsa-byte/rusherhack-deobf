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
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import net.minecraft.class_151;
import net.minecraft.class_2561;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public class RichTextView extends ScrollableView {
   private final List<RichTextView$RichTextComponent> ɜ;
   private final Queue<RichTextView$RichTextComponent> ϳ;
   private static final long a = C_D10D50.a(-3745821832444034110L, 2132403677243808783L, MethodHandles.lookup().lookupClass()).a(256488888615549L);
   private static final Object[] v = new Object[34];
   private static final String[] w = new String[34];

   public RichTextView(String var1, Window var2) {
      long var3 = a ^ 84320094138956L;
      super(var1, var2, null);
      this.ɜ = new ArrayList<>();
      this.ϳ = new ConcurrentLinkedQueue<>();
      long var10002 = -7333100630228156226L;
      var10002 = -7334019054487168951L;
      this.setContentList(this.ɜ);
   }

   public void add(class_2561 var1, int var2) {
      long var3 = a ^ 129345733098062L;
      RichTextView$RichTextComponent var6 = new RichTextView$RichTextComponent(g<"Ý">(this, -3298677591493014783L, var3), var1);
      g<"Ý">(this, var6, var2, -3297982789397237690L, var3);
   }

   public void newComponent(RichTextView$RichTextComponent var1, int var2) {
      long var3 = a ^ 105700601136574L;
      long var10003 = 3299287248384676834L;
      var1.setColor(var2);
      long var10001 = 3299193799953879560L;
      long var10002 = 3299445097324530379L;
      this.ϳ.add(var1);
   }

   @Override
   public void renderViewContent(double var1, double var3) {
      long var5 = a ^ 2406722287471L;
      RichTextView var10000 = this;
      super.renderViewContent(var1, var3);

      try {
         while (true) {
            long var10 = 2240669826684494041L;
            var10 = 2241659472451201283L;
            if (var10000.ϳ.isEmpty()) {
               return;
            }

            long var10002 = 2240779771021575581L;
            List var9 = this.ɜ;
            var10002 = 2240669826684494041L;
            var10002 = 2240855230053532605L;
            RichTextView$RichTextComponent var12 = this.ϳ.poll();
            var10002 = 2241587830468883478L;
            var9.add(var12);
            var10000 = this;
         }
      } catch (class_151 var7) {
         long var10001 = 2241111354420523574L;
         throw a(var7);
      }
   }

   public void add(String param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/ui/window/view/RichTextView.a J
      // 03: ldc2_w 15651492300197
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w 3302098414227692657
      // 0b: lload 3
      // 0c: invokedynamic Á (JJ)Z bsm=org/rusherhack/client/api/ui/window/view/RichTextView.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 5
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: iload 5
      // 19: ifeq 5a
      // 1c: aload 0
      // 1d: ldc "§"
      // 1f: ldc2_w 3302146009873955996
      // 22: lload 3
      // 23: invokedynamic Ý (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/ui/window/view/RichTextView.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: ifeq 5b
      // 2b: goto 38
      // 2e: ldc2_w 3301150532774936828
      // 31: lload 3
      // 32: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/ui/window/view/RichTextView.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: aload 1
      // 39: aload 0
      // 3a: ldc2_w 3301307137501456979
      // 3d: lload 3
      // 3e: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=org/rusherhack/client/api/ui/window/view/RichTextView.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43: iload 2
      // 44: ldc2_w 3304814276983096102
      // 47: lload 3
      // 48: invokedynamic Ý (Ljava/lang/Object;Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/api/ui/window/view/RichTextView.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: goto 5a
      // 50: ldc2_w 3301150532774936828
      // 53: lload 3
      // 54: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/ui/window/view/RichTextView.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: athrow
      // 5a: return
      // 5b: new org/rusherhack/client/api/ui/window/view/RichTextView$RichTextComponent
      // 5e: dup
      // 5f: aload 1
      // 60: ldc2_w 3302200288569357546
      // 63: lload 3
      // 64: invokedynamic Ý (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/feature/window/Window; bsm=org/rusherhack/client/api/ui/window/view/RichTextView.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69: aload 0
      // 6a: invokespecial org/rusherhack/client/api/ui/window/view/RichTextView$RichTextComponent.<init> (Lorg/rusherhack/client/api/feature/window/Window;Ljava/lang/String;)V
      // 6d: astore 0
      // 6e: aload 1
      // 6f: aload 0
      // 70: iload 2
      // 71: ldc2_w 3301224013379588013
      // 74: lload 3
      // 75: invokedynamic Ý (Ljava/lang/Object;Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/api/ui/window/view/RichTextView.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a: return
   }

   @Override
   public boolean shouldAutoJumpToBottom() {
      int var10002 = 4 ^ 5;
      return (boolean)(4 ^ 5);
   }

   public RichTextView(Window var1) {
      long var2 = a ^ 92109036338848L;
      super(var1, null);
      this.ɜ = new ArrayList<>();
      this.ϳ = new ConcurrentLinkedQueue<>();
      long var10002 = -7577437619564786606L;
      var10002 = -7578348763853450075L;
      this.setContentList(this.ɜ);
   }

   public void clear() {
      long var1 = a ^ 3252981183077L;
      RichTextView var3 = this;
      long var10001 = 1878226920733171263L;
      synchronized (this.getContent()) {
         var10001 = 1878803212979749015L;
         var10001 = 1881789275492653969L;
         var3.ɜ.clear();
      }
   }

   static {
      e();
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static int q(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (w[var4] != null) {
         return var4;
      } else {
         Object var5 = v[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 2;
               case 1 -> 54;
               case 2 -> 36;
               case 3 -> 46;
               case 4 -> 19;
               case 5 -> 29;
               case 6 -> 43;
               case 7 -> 34;
               case 8 -> 13;
               case 9 -> 51;
               case 10 -> 4;
               case 11 -> 53;
               case 12 -> 55;
               case 13 -> 39;
               case 14 -> 3;
               case 15 -> 52;
               case 16 -> 57;
               case 17 -> 8;
               case 18 -> 58;
               case 19 -> 44;
               case 20 -> 6;
               case 21 -> 18;
               case 22 -> 33;
               case 23 -> 50;
               case 24 -> 23;
               case 25 -> 9;
               case 26 -> 48;
               case 27 -> 31;
               case 28 -> 59;
               case 29 -> 25;
               case 30 -> 10;
               case 31 -> 62;
               case 32 -> 27;
               case 33 -> 21;
               case 34 -> 45;
               case 35 -> 7;
               case 36 -> 17;
               case 37 -> 12;
               case 38 -> 20;
               case 39 -> 22;
               case 40 -> 49;
               case 41 -> 15;
               case 42 -> 16;
               case 43 -> 28;
               case 44 -> 63;
               case 45 -> 47;
               case 46 -> 5;
               case 47 -> 38;
               case 48 -> 26;
               case 49 -> 40;
               case 50 -> 37;
               case 51 -> 1;
               case 52 -> 56;
               case 53 -> 35;
               case 54 -> 24;
               case 55 -> 41;
               case 56 -> 32;
               case 57 -> 14;
               case 58 -> 60;
               case 59 -> 30;
               case 60 -> 0;
               case 61 -> 61;
               case 62 -> 42;
               default -> 11;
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

            w[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void e() {
      v[0] = "a\u000fDgb\u001c}\u0015F;x\bm\u0016\r*|\u0000k\u0013Wgq\u0019gSV >\u001eg\u0013G&gGx\u0014F>>>g\u0013G&g?g\u0018T";
      v[1] = "\u0016>r-,!\b6hbN=\u000f+";
      v[2] = void.class;
      w[2] = "java/lang/Void";
      v[3] = "d\u0004\t`h]x\u001e\u000b<rIh\u001d@-vAn\u0018\u001a`{XbX\u001b'4_b\u0018\n!m\u0006}\u001f\u000b94zb\u0015\u0006\u001a\u007fP\u007f \u0007+m";
      v[4] = "\u0003\bc\u00127-\u001f\u0012aN-9\u000f\u0011*_)1\t\u0014p\u0012$(\u0005TqUk/\u0005\u0014`S2v\u001a\u0013aKk\n\u0005\u0019lh  \u0018,mY2|>\u0013gT\u0011=\u0014\u000eGS((\u0003\u0014aR1";
      v[5] = int.class;
      w[5] = "java/lang/Integer";
      v[6] = "M~\\8\u000f1Qd^d\u0015%Ag\u0015u\u0011-GbO8\u001c4K\"N\u007fS3Kb_y\njAcUb\u0018*V\"l\u007f\u0013 M{xy\u00130GbO";
      v[7] = "\u001aq\u0006\u000eoU\u0006k\u0004RuA\u0016hOCqI\u0010m\u0015\u000e|P\u001c-\u0007E|T\u0000q\u0004\u000ejI\u001bg\u000eW3w\u001cm\u0005Oj";
      v[8] = "\n\\r$\u0017K\n\\ex\u001bD\u0010\u0017ef\u001bQ\u0017f7?K";
      v[9] = "<iA\\*m<iV\u0000&b&\"V\u001e&w!S\u0007Gq5";
      v[10] = "c\u001c\u0011?\u0010Zh\u0013\u0000pmB{\u0014\t9";
      v[11] = "\u0010Z}\u0012|\u0017\u0010ZjNp\u0018\n\u0011jPp\r\r`<\u000e$N";
      v[12] = boolean.class;
      w[12] = "java/lang/Boolean";
      v[13] = "\u001d\u000ee\u0015$}\u0016\u0001tZIy\u0016\u001d@\u0011{d\u0012\u0001p\u0011";
      v[14] = "\u0003<m\b\u0018a\u001d4wGga\f(~";
      v[15] = ",#D2BJ09FnX^ :\r\u007f\\V&?W2QO*\u007fVu\u001eH*?GsG\u0011 >MhUQ7\u007f@s]O,?FrD\u0011\u00130Q}WM\"!K__R3>My^K";
      v[16] = "~4[E97u;J\nX9~0NP";
      v[17] = "\t\u000e:K9}\u0012Ek$' \u0010|cB  \nK@E'1l\u000e4N:)\u0000\rzX6MUZf\u001f7/P\b~F\\";
      v[18] = "-^H\u0010^\t.]\u0015H7\u0006?*J\nK\u0016DWB\u0013\t\b?\u001a\u0013\rIg";
      v[19] = "\u0006WzO]\u0000\u0005\u0019lC9\u0005S\u000b\u0010CASY\r*J\u0002\tZg DXRP\u001cm\u0015F\u0012?";
      v[20] = "\u0019pky{9S5nn\u0005/Nv@s`1DofryI\u0018b:de,\\64v\u0005rDm2jw Sb7\u0014<$A2`v9vYk\u000b";
      v[21] = "]+?u7h\u0017n:bIqgo;v.'\u00176/'\"\u0018Z61\u007fvh\u0003\"`sI";
      v[22] = "V'9\f\u000f<Mlhc\u0005aOU`\u0005\u0016aUb\u0007ZZfUzkY\u0014pY\u001e";
      v[23] = "F-\u0018Sl@\u001d$\u000f\r\t\u0015\u0015;\u0002Te'D|^\f1pGw\u001b\u0003e\u0016H6RX\t@@$\bXk\u0002\u0017z\u00053";
      v[24] = "5i+\f+?.\"zcȻ\u000f`=t]!t-lj\u001dN";
      v[25] = "*\u000bm^{e)\b0\u0006\u0012s$Vn<xs|T`\u0006q0&W\n";
      v[26] = "o\f\u0017UEW0\u001e\u001bN%]>\u0013!UC^4\u0010~\bZS(Q\u0018WE\u000foo";
      v[27] = "\u0017t\\N\u0002c\u00185\u0015\u0015nnO\"Y\u0017\u000fcSD\u0014NWoO\"B\u000e\u0015c(tH\u001fPjS9\u0019\u0001\u0010\u0005";
      v[28] = "zYS\u000b?h0\u001cV\u001cAϣ@I\n\u0001#q.J\t\\{";
      v[29] = "\u0001R\u001a~]X\t\b\u0000\"6\u001d\u0005I4zR\u0001\u00125DzR_\u0016G\u0016m]Zh\f\u0012\u007f\r\r\n\t@gTf";
      v[30] = "\\EF\u0010S\n\u0016\u0000C\u0007-Ȯf\u0005\u0016\u0017K\u001e\n\u0006X\u0001G";
      v[31] = "Q\u000f&\u0019s/R\f{A\u001a(TZA\u0011b~^\\{\u0018!$]6q\u0016{\u007fWM<Ge?8";
      v[32] = "\u001b#M0!*\u0018m[<E-F~N,E\u007fOq\u001c='z\u001diEV";
      v[33] = "NF=NT@\u0004\u00038Y*Y\u0018S]\u001d@J\u0014ZmFI]J?fDN\t\nM4SA\ft\u00060A\u0011[\u0016\u0003bYH0";
   }

   private static Class r(long var0, long var2) {
      Class var5 = null;
      int var4 = q(var0, var2);
      Object var6 = v[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(w[var4]);
            v[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field i(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field j(Class var0, String var1, Class var2) {
      Field var3 = i(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = j(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field s(long var0, long var2) {
      int var4 = q(var0, var2);
      Object var5 = v[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = w[var4];
         int var7 = var6.indexOf(8);
         Class var8 = r(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = r(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = i(var12, var10, var11);
            if (var13 != null) {
               v[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = j(var14[var15], var10, var11);
                  if (var13 != null) {
                     v[var4] = var13;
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
               var12 = r(1188286555606366L, 0L);
            }
         }
      }
   }

   private static Method i(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method j(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = i(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = j(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method t(long var0, long var2) {
      int var4 = q(var0, var2);
      Object var5 = v[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = w[var4];
         int var7 = var6.indexOf(8);
         Class var8 = r(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = r(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = i(var23, var10, var15, var13, var14);
            if (var26 != null) {
               v[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = r(1188286555606366L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = j(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     v[var4] = var19;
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
               var23 = r(1188286555606366L, 0L);
            }
         }
      }
   }

   private static MethodHandle e(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 186 && var8 != 'T' && var8 != 'I' && var8 != 255) {
            var11 = t(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 221) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 193) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = s(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 186) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'T') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'I') {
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

   private static Object e(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = e(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite g(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("e".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/api/ui/window/view/RichTextView" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
