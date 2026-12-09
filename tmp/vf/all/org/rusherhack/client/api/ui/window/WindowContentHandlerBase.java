package org.rusherhack.client.api.ui.window;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_151;
import org.rusherhack.client.api.ui.window.content.ListItemContent;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.content.component.ButtonComponent;
import org.rusherhack.client.api.ui.window.content.component.CheckBoxComponent;
import org.rusherhack.client.api.ui.window.content.component.ComboBoxComponent;
import org.rusherhack.client.api.ui.window.content.component.TextFieldComponent;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public abstract class WindowContentHandlerBase {
   private static int C;
   private static final long a = C_D10D50.a(7460319042877339715L, 6855431028446131571L, MethodHandles.lookup().lookupClass()).a(223461640049149L);
   private static final Object[] f = new Object[31];
   private static final String[] g = new String[31];

   public abstract void renderComboBox(ComboBoxComponent var1, double var2, double var4, WindowView var6);

   public void handleRenderContent(WindowContent var1, double var2, double var4, WindowView var6) {
      long var7 = a ^ 135055370759697L;
      String var9 = b<"i">(9023880966211020399L, var7);
      WindowContent var15 = var1;

      label81: {
         boolean var21;
         label76: {
            try {
               var21 = var15 instanceof ButtonComponent;
               if (var9 == null) {
                  break label76;
               }

               if (var21) {
                  break label81;
               }
            } catch (class_151 var14) {
               throw b<"i">(var14, 9023039466203775023L, var7);
            }

            var21 = var1 instanceof CheckBoxComponent;
         }

         label82: {
            label66: {
               try {
                  if (var9 == null) {
                     break label66;
                  }

                  if (var21) {
                     break label82;
                  }
               } catch (class_151 var13) {
                  throw b<"i">(var13, 9023039466203775023L, var7);
               }

               var21 = var1 instanceof ComboBoxComponent;
            }

            label83: {
               boolean var10001;
               label56: {
                  try {
                     var10001 = var21;
                     var22 = var15;
                     if (var9 == null) {
                        break label56;
                     }

                     if (var21) {
                        break label83;
                     }
                  } catch (class_151 var12) {
                     throw b<"i">(var12, 9023039466203775023L, var7);
                  }

                  var10001 = var22 instanceof TextFieldComponent;
                  var22 = var1;
               }

               label84: {
                  label46: {
                     try {
                        if (var9 == null) {
                           break label46;
                        }

                        if (var10001) {
                           break label84;
                        }
                     } catch (class_151 var11) {
                        throw b<"i">(var11, 9023039466203775023L, var7);
                     }

                     var10001 = var22 instanceof ListItemContent;
                     var22 = var1;
                  }

                  if (var10001) {
                     ListItemContent var16 = (ListItemContent)var22;
                     b<"T">(this, var16, var2, var4, var6, 9023188667388453472L, var7);
                     return;
                  }

                  b<"T">(var22, var2, var4, var6, 9023508057439860745L, var7);
                  return;
               }

               TextFieldComponent var20 = (TextFieldComponent)var22;
               b<"T">(this, var20, var2, var4, var6, 9023809090676560253L, var7);
               return;
            }

            ComboBoxComponent var19 = (ComboBoxComponent)var22;
            b<"T">(this, var19, var2, var4, var6, 9022993248320996738L, var7);
            return;
         }

         CheckBoxComponent var18 = (CheckBoxComponent)var1;
         b<"T">(this, var18, var2, var4, var6, 9023527139039617761L, var7);
         return;
      }

      ButtonComponent var10 = (ButtonComponent)var1;
      b<"T">(this, var10, var2, var4, var6, 9024086801179484785L, var7);
   }

   public abstract void renderButton(ButtonComponent var1, double var2, double var4, WindowView var6);

   public abstract void renderCheckBox(CheckBoxComponent var1, double var2, double var4, WindowView var6);

   public static String $(String param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/ui/window/WindowContentHandlerBase.a J
      // 03: ldc2_w 140202766607792
      // 06: lxor
      // 07: lstore 1
      // 08: aload 0
      // 09: astore 5
      // 0b: bipush 4
      // 0c: dup
      // 0d: ishl
      // 0e: bipush 3
      // 0f: ixor
      // 10: bipush 2
      // 11: bipush 5
      // 12: ixor
      // 13: bipush 4
      // 14: ishl
      // 15: bipush 5
      // 16: bipush 4
      // 17: bipush 5
      // 18: ixor
      // 19: ishl
      // 1a: ixor
      // 1b: bipush 4
      // 1c: dup
      // 1d: ishl
      // 1e: bipush 5
      // 1f: ixor
      // 20: aload 5
      // 22: checkcast java/lang/String
      // 25: dup
      // 26: astore 5
      // 28: ldc2_w -677343420157587983
      // 2b: lload 1
      // 2c: pop2
      // 2d: pop2
      // 2e: invokevirtual java/lang/String.length ()I
      // 31: dup
      // 32: newarray 5
      // 34: bipush 1
      // 35: dup
      // 36: pop2
      // 37: swap
      // 38: bipush 2
      // 39: bipush 3
      // 3a: ixor
      // 3b: isub
      // 3c: dup_x2
      // 3d: istore 0
      // 3e: astore 3
      // 3f: istore 6
      // 41: dup_x2
      // 42: pop
      // 43: istore 4
      // 45: pop
      // 46: iflt 9a
      // 49: aload 3
      // 4a: aload 5
      // 4c: iload 0
      // 4d: dup_x1
      // 4e: ldc2_w -677638310649811589
      // 51: lload 1
      // 52: pop2
      // 53: pop2
      // 54: invokevirtual java/lang/String.charAt (I)C
      // 57: iinc 0 -1
      // 5a: iload 4
      // 5c: ixor
      // 5d: i2c
      // 5e: castore
      // 5f: iload 0
      // 60: iflt 9a
      // 63: goto 73
      // 66: ldc2_w -677435776390689906
      // 69: lload 1
      // 6a: pop2
      // 6b: pop2
      // 6c: checkcast net/minecraft/class_151
      // 6f: invokestatic org/rusherhack/client/api/ui/window/WindowContentHandlerBase.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 72: athrow
      // 73: aload 3
      // 74: aload 5
      // 76: iload 0
      // 77: iinc 0 -1
      // 7a: dup_x1
      // 7b: ldc2_w -677638310649811589
      // 7e: lload 1
      // 7f: pop2
      // 80: pop2
      // 81: invokevirtual java/lang/String.charAt (I)C
      // 84: iload 6
      // 86: ixor
      // 87: i2c
      // 88: castore
      // 89: iload 0
      // 8a: goto 46
      // 8d: ldc2_w -677435776390689906
      // 90: lload 1
      // 91: pop2
      // 92: pop2
      // 93: checkcast net/minecraft/class_151
      // 96: invokestatic org/rusherhack/client/api/ui/window/WindowContentHandlerBase.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 99: athrow
      // 9a: new java/lang/String
      // 9d: dup
      // 9e: aload 3
      // 9f: invokespecial java/lang/String.<init> ([C)V
      // a2: areturn
   }

   public boolean handleMouseClicked(WindowContent var1, double var2, double var4, int var6, WindowView var7) {
      long var8 = a ^ 137721927469455L;
      long var10004 = -2691921123314054132L;
      return var1.mouseClicked(var2, var4, var6);
   }

   public abstract void renderTextField(TextFieldComponent var1, double var2, double var4, WindowView var6);

   public abstract void renderListItem(ListItemContent var1, double var2, double var4, WindowView var6);

   public static void Ǖ(int var0) {
      C = var0;
   }

   public static int Ʀ() {
      return C;
   }

   public static int o() {
      int var0 = Ʀ();

      try {
         return var0 == 0 ? 79 : 0;
      } catch (class_151 var1) {
         throw a(var1);
      }
   }

   static {
      long var0 = a ^ 101725343227697L;
      a();
      long var10000 = -3739424390147428188L;
      if (Ʀ() == 0) {
         long var10001 = -3739206846956020255L;
         Ǖ(74);
      }
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (g[var4] != null) {
         return var4;
      } else {
         Object var5 = f[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 34;
               case 1 -> 27;
               case 2 -> 55;
               case 3 -> 60;
               case 4 -> 33;
               case 5 -> 25;
               case 6 -> 8;
               case 7 -> 48;
               case 8 -> 21;
               case 9 -> 45;
               case 10 -> 31;
               case 11 -> 19;
               case 12 -> 17;
               case 13 -> 50;
               case 14 -> 59;
               case 15 -> 61;
               case 16 -> 54;
               case 17 -> 12;
               case 18 -> 52;
               case 19 -> 4;
               case 20 -> 29;
               case 21 -> 47;
               case 22 -> 3;
               case 23 -> 10;
               case 24 -> 35;
               case 25 -> 9;
               case 26 -> 53;
               case 27 -> 44;
               case 28 -> 24;
               case 29 -> 38;
               case 30 -> 42;
               case 31 -> 26;
               case 32 -> 37;
               case 33 -> 0;
               case 34 -> 15;
               case 35 -> 39;
               case 36 -> 1;
               case 37 -> 32;
               case 38 -> 36;
               case 39 -> 46;
               case 40 -> 63;
               case 41 -> 13;
               case 42 -> 23;
               case 43 -> 7;
               case 44 -> 51;
               case 45 -> 62;
               case 46 -> 14;
               case 47 -> 11;
               case 48 -> 57;
               case 49 -> 40;
               case 50 -> 20;
               case 51 -> 5;
               case 52 -> 2;
               case 53 -> 49;
               case 54 -> 6;
               case 55 -> 22;
               case 56 -> 30;
               case 57 -> 58;
               case 58 -> 41;
               case 59 -> 28;
               case 60 -> 18;
               case 61 -> 16;
               case 62 -> 56;
               default -> 43;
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

            g[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      f[0] = "z*\u001a\u0017\u001etf0\u0018K\u0004`v3SZ\u0000hp6\t\u0017\rq|v\bPBv|6\u0019V\u001b/B1\u0013]\u0003vV7\u0013M\toa\u0010\u001cW\bmp*?X\u001fd";
      f[1] = int.class;
      g[1] = "java/lang/Integer";
      f[2] = void.class;
      g[2] = "java/lang/Void";
      f[3] = "\fxFFE\r\u0007wW\t8\u0015\u0014p^@";
      f[4] = char.class;
      g[4] = "java/lang/Character";
      f[5] = ">c\"e+,>c59'#$(5''6#Yg~w";
      f[6] = "J\fpSw\u0004V\u0016r\u000fm\u0010F\u00159\u001ej\u0003@P~\u0013q\u0014W\u0018v\u001e`\u0002\u000b7T\u0011l\u0012N\u001fu\u0011`";
      f[7] = double.class;
      g[7] = "java/lang/Double";
      f[8] = boolean.class;
      g[8] = "java/lang/Boolean";
      f[9] = "A@/y&\u001e]Z-%<\nMYf48\u0002K\\<y5\u001bG\u001c=>z\u001cG\\,8#EM]&#1\u0005Z\u001c\u001f>:\u000fAE\u000b8:\u001fK\\<";
      f[10] = "NU'#\u0013\u007fRO%\u007f\tkBLnn\rcDI4#\u0000zH\t5dO}HI$b\u0016$WN%zO]HI$b\u0016\\HB7";
      f[11] = "\u0017^7f\":\u000bD5:8.\u001bG~+<&\u001dB$f1?\u0011\u0002%!~8\u0011B4''a\u001bC><5!\f\u00023'=?\u0017B5&$a;C=*?\r\u0017T\u0013'=?\u0017B5&$";
      f[12] = "p^\r\ncZlD\u000fVyN|GDG}FzB\u001e\np_v\u0002\u001fM?XvB\u000eKf\u0001|C\u0004PtAk\u0002&Mb[VX\u000fIR@qX\u000fJe";
      f[13] = "Pwe\u001f5\u007fLmgC/k\\n,R+cZkv\u001f&zV+wXi}Vkf^0$hllU(}ilgF\u000fkQanT5H^vg";
      f[14] = "{t\u0001AAhgn\u0003\u001d[|wmH\f_tqh\u0012ARm}(\u0013\u0006\u001dj}h\u0002\u0000D3wi\b\u001bVs`(\u0005\u0000^m{h\u0003\u0001G3@c\u001e\u001butqj\u0002,\\pdi\b\n]i";
      f[15] = "kd\\t,\u001cw~^(6\bg}\u001592\u0000axOt?\u0019m8N3p\u001emx_5)GgyU.;\u0007p8X53\u0019kx^4*GFcO.1\u0007GyV*1\u0007axO";
      f[16] = "`T22WO|N0nM[lM{\u007fISjH!2DJf\b u\u000bMfH1sR\u0014lI;h@T{\b6sHJ`H0rQ\u0014LN0\u007fNx`^\u0016sHJ`H0rQ";
      f[17] = "26a:{\u001e99pu\u001a\u001022t/";
      f[18] = "qk!t\\ewb<*m}\"d7x\u0017L(d'x\u000b{O?1+\u0017~/e;m\u0012\u0007rheo\u0014g(b#jm8$;e,\u0002`!2d\u0015W>\"z>h\u000e>=?[";
      f[19] = "6\u0019q\u000e?\u000br\u001au\\\u0004_l\u001cj{x45LlN8Wj\u0014zX\u0004\u000fa\u000euT\u007fQf\ni2";
      f[20] = "\u0013[{\u000e%\f@Sjs)hG\u0016q\u001e&\u0011B\u0001~C@S\u0001\u000fx\u00159V\u0016\u0000%s";
      f[21] = "^@q\u0003(\u007f\rH`~7vW\u001cr\u0004\u0006|T\u001ax4*k1OoO0+\rAgE5\u001b\f\u001a!\u00044{V\u0010g\u0001M&[Ne\u0007-|Q\b`~rp\bN&\u0011*u\u0001O\u001fDtvI\u0015b\u001dti\fp";
      f[22] = "UYGf^>\u0006QV\u001bA7\\\u0005Da\u007f;A\u0015hgV?:YV\u007f\u00003\nY\u0012'KZ\u0007\u0003\u0017aB:]\tQd;gPWSb[=Z\u0011V\u001b\u00041\u0003W\u0010t\\4\nV)!\u00027B\fTx\u0002(\u0007i";
      f[23] = "95$\u0005kx}6 WP#n?*E0G:`9El$e8/SP";
      f[24] = "A'WyQq\u001bpWs-8p'B\u007f\u0011rOcA{CI";
      f[25] = "jC\u001fN-D9K\u000e32Mc\u001f\u001cI\u0014Mu\u000f?R%Dis\u0018X:\u001bkJK\nt\u0010\u0005N\u001b\r2Ye\u0014\u0011K7 8\u0019OI1@b\u0013\tLH\u001fnJO\n'GkCN3r\u0019h\u000b\u0014N+\u0019wNq";
      f[26] = "\u000e\fo3zI]\u0004~Ne@\u0007Pl4UP\u001d@f(\u001fGYD\u007fqeT\u0003U0N\"G_Fx.xM\u0019C\u0001su\u0013\u001bEa)\u007fU\u001e<>%&\u0013XSf /\u0012a\u00068#gH\u001c_8<\"-";
      f[27] = "W_~~\u0015=\u0004Wo\u0003ƭY\u0001Vl\u007fL:^\u000ezipc\u0001\u0002hf\r:\u0001\u001d-\u0003";
      f[28] = "Ys$e-oTn#`\u001c{\u0002l4vWz\u0004z,vp\u001eX{qae~\u0002q7d\u001c#\u000f/5b|y\u0005i0\u001b%'\u0019msxz\u007f\u000f{O%%.Y(skdc\u001c\u0011";
      f[29] = "xSFVJ(+[W+U!q\u000fEQd,z\bKaH<\u0017\tJ\u001a\u0011')\fKN\u0016L*\t\u0016QV,p\u0003PT/q}]RRO+w\u001bW+\u0010'.]\u0011DH\"'\\(\u0011\u0016!o\u0006UH\u0016>*c";
      f[30] = "\u0006K=/+jUC,RǠ\u000ePB/.rm\u000f\u001a98N";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4]);
            f[var4] = var5;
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = g[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               f[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     f[var4] = var13;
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
               var12 = b(1244785547526302L, 0L);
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = g[var4];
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
               f[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(1244785547526302L, 0L);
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
                     f[var4] = var19;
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
               var23 = b(1244785547526302L, 0L);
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
         if (var8 != 217 && var8 != 245 && var8 != 193 && var8 != 196) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'T') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'i') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 217) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 245) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 193) {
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

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/api/ui/window/WindowContentHandlerBase" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
