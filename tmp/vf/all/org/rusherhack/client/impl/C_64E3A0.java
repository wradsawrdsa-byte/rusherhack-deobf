package org.rusherhack.client.impl;

import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_151;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.ui.panel.PanelBase;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.local.LocalAccess;

public final class C_64E3A0 extends ԁ<ColorSetting> {
   private static final long j = C_D10D50.a(-4002694053001622372L, 5599988027921501939L, MethodHandles.lookup().lookupClass()).a(90951762885517L);
   private static final Object[] l = new Object[43];
   private static final String[] m = new String[43];

   @Override
   public boolean mouseClicked(double param1, double param3, int param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_64E3A0.j J
      // 03: ldc2_w 30313750518025
      // 06: lxor
      // 07: lstore 6
      // 09: ldc2_w -2781931397775552818
      // 0c: lload 6
      // 0e: pop2
      // 0f: pop2
      // 10: invokestatic org/rusherhack/client/impl/C_1842E9.Д ()Z
      // 13: istore 8
      // 15: aload 0
      // 16: iload 5
      // 18: istore 0
      // 19: astore 5
      // 1b: iload 0
      // 1c: iload 8
      // 1e: ifeq be
      // 21: ifne b6
      // 24: goto 35
      // 27: ldc2_w -2780692679470416681
      // 2a: lload 6
      // 2c: pop2
      // 2d: pop2
      // 2e: checkcast net/minecraft/class_151
      // 31: invokestatic org/rusherhack/client/impl/C_64E3A0.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 34: athrow
      // 35: aload 5
      // 37: ldc2_w -2780454267933042053
      // 3a: lload 6
      // 3c: pop2
      // 3d: pop2
      // 3e: invokevirtual org/rusherhack/client/impl/C_007646.c ()Ljava/util/List;
      // 41: ldc2_w -2780519240146439862
      // 44: lload 6
      // 46: pop2
      // 47: pop2
      // 48: invokeinterface java/util/List.isEmpty ()Z 1
      // 4d: iload 8
      // 4f: ifeq be
      // 52: goto 63
      // 55: ldc2_w -2780692679470416681
      // 58: lload 6
      // 5a: pop2
      // 5b: pop2
      // 5c: checkcast net/minecraft/class_151
      // 5f: invokestatic org/rusherhack/client/impl/C_64E3A0.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 62: athrow
      // 63: ifne b6
      // 66: goto 77
      // 69: ldc2_w -2780692679470416681
      // 6c: lload 6
      // 6e: pop2
      // 6f: pop2
      // 70: checkcast net/minecraft/class_151
      // 73: invokestatic org/rusherhack/client/impl/C_64E3A0.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 76: athrow
      // 77: aload 5
      // 79: dload 1
      // 7a: dload 3
      // 7b: ldc2_w -2781278573249796981
      // 7e: lload 6
      // 80: pop2
      // 81: pop2
      // 82: invokevirtual org/rusherhack/client/impl/C_007646.ͷ (DD)Z
      // 85: iload 8
      // 87: ifeq be
      // 8a: goto 9b
      // 8d: ldc2_w -2780692679470416681
      // 90: lload 6
      // 92: pop2
      // 93: pop2
      // 94: checkcast net/minecraft/class_151
      // 97: invokestatic org/rusherhack/client/impl/C_64E3A0.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 9a: athrow
      // 9b: ifeq b6
      // 9e: goto af
      // a1: ldc2_w -2780692679470416681
      // a4: lload 6
      // a6: pop2
      // a7: pop2
      // a8: checkcast net/minecraft/class_151
      // ab: invokestatic org/rusherhack/client/impl/C_64E3A0.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // ae: athrow
      // af: bipush 3
      // b0: bipush 1
      // b1: ishr
      // b2: dup
      // b3: dup
      // b4: pop2
      // b5: istore 0
      // b6: aload 5
      // b8: dload 1
      // b9: dload 3
      // ba: iload 0
      // bb: invokespecial org/rusherhack/client/impl/C_A80DA6.mouseClicked (DDI)Z
      // be: ireturn
   }

   @Override
   public boolean Ѣ() {
      return super.Ѣ();
   }

   @Override
   public void render(RenderContext var1, double var2, double var4) {
      long var6 = j ^ 38436983974203L;
      long var10004 = -6245231288576595279L;
      PanelBase var10003 = this.getPanel();
      var10004 = -6243902728548929205L;
      IRenderer2D var9 = var10003.getRenderer();
      long var14 = -6245231288576595279L;
      PanelBase var11 = this.getPanel();
      long var15 = -6243495247186256578L;
      var11.getFontRenderer();
      var10004 = -6244926363751911492L;
      int var12 = this.ԏ(var2, var4);
      long var16 = -6245325094334181610L;
      super.Ƈ = var12;
      super.render(var1, var2, var4);
      long var13 = -6243829887750402920L;
      double var10 = this.getWidth() - 22.0;
      long var10007 = -6245032590461074022L;
      ColorSetting var10006 = (ColorSetting)super.ƀ;
      var10007 = -6245002093544651447L;
      Color var19 = var10006.getValue();
      var10007 = -6245213076112048841L;
      int var20 = var19.getRGB();
      long var10008 = -6243725948202656999L;
      int var21 = ColorUtils.transparency(var20, 1.0F);
      var10007 = -6243364890379276307L;
      var10008 = -6245213076112048841L;
      int var25 = Color.BLACK.getRGB();
      var10008 = -6243555268322609070L;
      var9.drawOutlinedRectangle(var10, 2.0, 8.0, 8.0, 1.0F, var21, var25);
   }

   public C_64E3A0(PanelBase<?> var1, C_007646 var2, ColorSetting var3) {
      long var4 = j ^ 138794361420099L;
      long var10000 = -491176547120959868L;
      boolean var6 = C_1842E9.Д();
      ColorSetting var9 = var3;
      C_64E3A0 var10 = this;
      super(var1, var2, var3);
      C_5A063F var10002 = new C_5A063F(var1, this, var3);
      long var10003 = -491573761368804675L;
      this.addSubItem(var10002);
      long var10001 = -494757564771672649L;
      boolean var12 = var3.isThemeSyncAllowed();
      if (var6) {
         try {
            if (var12) {
               C_E162DC var14 = new C_E162DC(var1, var10, var9);
               long var18 = -491573761368804675L;
               var10.addSubItem(var14);
            }
         } catch (class_151 var8) {
            var10001 = -494662482507473763L;
            throw a(var8);
         }

         var10001 = -494509637251583672L;
         var12 = var3.isRainbowAllowed();
      }

      try {
         if (var12) {
            C_9C50B3 var17 = new C_9C50B3(var1, var10, var9);
            long var19 = -491573761368804675L;
            var10.addSubItem(var17);
         }
      } catch (class_151 var7) {
         var10001 = -494662482507473763L;
         throw a(var7);
      }
   }

   static {
      j();
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static int G(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (m[var4] != null) {
         return var4;
      } else {
         Object var5 = l[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 61;
               case 1 -> 7;
               case 2 -> 33;
               case 3 -> 27;
               case 4 -> 9;
               case 5 -> 10;
               case 6 -> 35;
               case 7 -> 19;
               case 8 -> 38;
               case 9 -> 60;
               case 10 -> 47;
               case 11 -> 17;
               case 12 -> 8;
               case 13 -> 34;
               case 14 -> 15;
               case 15 -> 30;
               case 16 -> 21;
               case 17 -> 16;
               case 18 -> 59;
               case 19 -> 25;
               case 20 -> 37;
               case 21 -> 36;
               case 22 -> 56;
               case 23 -> 54;
               case 24 -> 48;
               case 25 -> 6;
               case 26 -> 12;
               case 27 -> 42;
               case 28 -> 63;
               case 29 -> 18;
               case 30 -> 4;
               case 31 -> 43;
               case 32 -> 62;
               case 33 -> 11;
               case 34 -> 46;
               case 35 -> 39;
               case 36 -> 13;
               case 37 -> 5;
               case 38 -> 1;
               case 39 -> 2;
               case 40 -> 40;
               case 41 -> 52;
               case 42 -> 24;
               case 43 -> 23;
               case 44 -> 58;
               case 45 -> 57;
               case 46 -> 49;
               case 47 -> 0;
               case 48 -> 45;
               case 49 -> 20;
               case 50 -> 3;
               case 51 -> 28;
               case 52 -> 50;
               case 53 -> 14;
               case 54 -> 41;
               case 55 -> 26;
               case 56 -> 32;
               case 57 -> 22;
               case 58 -> 55;
               case 59 -> 53;
               case 60 -> 29;
               case 61 -> 31;
               case 62 -> 51;
               default -> 44;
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

            m[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void j() {
      l[0] = "[48oZhG.:3@|W-q\"DtQ(+oApD*qɢ";
      l[1] = boolean.class;
      m[1] = "java/lang/Boolean";
      l[2] = "\u0002\u0013UZQ\u0007\u001e\tW\u0006K\u0013\u000e\n\u001c\u0017O\u001b\b\u000fFZB\u0002\u0004OG\u001d\r\u0002\f\u000fW\u0018\r\"\f\u000fW\u0018j\u0006\b\fp\u0015P\u0017";
      l[3] = "f\u0003-a1Kz\u0019/=+_j\u001ad,/Wl\u001f>a\"N`_?&mNh\u001f/#mwY\u0010$*/w}\u0014'";
      l[4] = void.class;
      m[4] = "java/lang/Void";
      l[5] = "dmWPF'xwU\f\\3ht\u001e\u001dX;nqDPU\"b1C\u001b@&bqWPw=gpB-Q&\u007fv^\u0019";
      l[6] = "UWX\n\u0013\"IMZV\t6YN\u0011G\r>_KK\n\b:JI\u0011Ϗ";
      l[7] = "X\\k\u001e%\u001bX\\|B)\u0014B\u0017|\\)\u0001Ef.\u0005y";
      l[8] = "l6&N~(q#~l?%i%";
      l[9] = "(j\u0000WM<4p\u0002\u000bW($sI\u001aS \"v\u0013WV$7tIո";
      l[10] = "Z\bv STF\u0012t|I@V\u0011?mNSPTbkUU\\\u0014v rDA\u000ex`F";
      l[11] = "\u001e_ijVP\u0002Ek6LD\u0012F 'HL\u0014CzjMH\u0001A \u001e";
      l[12] = double.class;
      m[12] = "java/lang/Double";
      l[13] = int.class;
      m[13] = "java/lang/Integer";
      l[14] = "\u0005\u0011\u0003\u0012s\u001a\u0019\u000b\u0001Ni\u000e\t\bJ_m\u0006\u000f\r\u0010\u0012`\u001f\u0003M\u0011U/\u001f\u000b\r\u0001P/?\u000b\r\u0001PC\u000e\u0019\u0006";
      l[15] = ",`lgI^0zn;SJ y%*WB&|\u007fgRF3~%ɫ";
      l[16] = "\u0001{va^r\u001dat=Df\rb?,@n\u000bgeaMw\u0007'c*Bc\u000b{?\u0006~b\u0000mt=Iu\\M";
      l[17] = float.class;
      m[17] = "java/lang/Float";
      l[18] = "\u0004,N\u0006s)\u00186LZi=\b5\u0007Km5\u000e0]\u0006`,\u0002p[Mo8\u000e,\u0007Nn2\u001fp`nn2\u001f\fLFe9\u0019;[";
      l[19] = "j={;9Dv'yg#Pf$2v'X`!h;\"\\u#2ň";
      l[20] = "?D]cz\u0014#^_?`\u00003]\u0014.g\u00135\u0018O9a\r#\u0018y\"d\u000e\"cN$d\u0012";
      l[21] = "8x\fR{L&p\u0016\u001d\u0019P!m";
      l[22] = "-\rnU:&&\u0002\u007f\u001a[(-\t{@";
      l[23] = "M5;ib\u007f\u001e6:\u0012В\u000eDlscgb\u00114~w\u000e";
      l[24] = "\b\b\rb5vQ\u0003\rxXu^\u000f=j<g^s^~\"k\\\n\bre*3";
      l[25] = "\u0012W]]T\u0013MH\u0004P=ƥ,\u0012X\u0011GNH\u001dF\u001f\f";
      l[26] = "\\|j!ml\u0015hj-U=\ttT6?\u0015\u0019ujKo9[%s-ok\u001fc\u000fq.-Z'v\",1\u000b\u0018";
      l[27] = "H\u0006Kb\"\rH\u0015\bp^Էx_\u0014lbN\u0011\u0010\u0007n=0H\f\u001b< Y\u0007\u001f\u0019c^\u0001HQ\u000e9dH\u0019\u0014\f\u0000";
      l[28] = "%pW\rz\u0015ldW\u0001BBqhj\u000e$@x\u0014\u0003\u001c'C\"wQ\u001fzA\u001c";
      l[29] = "4sNP&w#\u007fF\u0017\u001eƈ],\u001f\u0011g>geNTe";
      l[30] = "m/|\u0017\u00063mp~Rk̥\u0001~aBW$h1r@\bZ1-n\u0012\u00153~>lMkc;<sG\u00076c1g.";
      l[31] = "\u0007O|\u001fl6QC;^\u0003 WN\\!IO\u000b\u00028\u0017:uBS}\u0015\u0003";
      l[32] = "\u001c\u001cmu6BE\u0017mo[O\\=ju=D@\u0018Jp?IX\no\u0014b\u0014U\u0016jx7LX\u0002\u0003";
      l[33] = "/s\u0000\u0011`Iy\u007fGP\u000fzVG1#\u000f\rot\u000b\u000fv[c3J";
      l[34] = "\u0007y\u001c:dt\u0007&\u001e\u007f\tvkv_j{}\u0001%\u000192\u001d";
      l[35] = "\u001d1Bi^sNo\u0011 >x\bANcBhs5\u0011iOp\u001f`Id[\u0019";
      l[36] = "X\u0014\u0001Q*\u0010\u0003\u000f\u0014J\u0010\u0013H\u0004\u001bmm\u0003V\f\u0002G|%_\u0006\u0018Cv\u0010V\u0000d\u001as\u0013\u000e\u0013\rU`\u0011QmTI|CL\u0004\u001bZ~\u001c2]\u0007F,\u0001[\u0012\u0014Ds\u007f\u0002\u000e\b\u0016n\u0016M\u001d\nI\u0010\u0014XR\u000f\u0014+E\u000b\u000b\u000f*!O\f\u0014]\u0010h\u001eI\u0016d\u001b AKT^Rq\u0004Im^Qi@\r\u0014\rSu\u00112";
      l[37] = "?Y|q|\bfR|k\u0011\u0005\u007f~r}t\t_St{X\u0000`Em}}d=\u0018`ax\bh@mu\u0011";
      l[38] = "y\u001e%q-\u0006{\u00136\u007fCWEH=*2[&\u00103v2>x\u0017ae&] \u0019=eC";
      l[39] = "a\u001a%`x83\u0019xbF4=\u001d\u000ei '\n\f&b+!=\u001b@e:k?\u0004>s=11a";
      l[40] = "\u0010g\u001edUQ\u00108\u001c!8W\u0011z?<TD\u001c\u0006P>T\u0004\u0002o\u001f-V[|";
      l[41] = "5\u00165\u0003C6g\u0015h\u0001}:i\u0011\n\u0000\u001b9i\u0017=\u0017}?}\b+W\u0012df\u001d0m";
      l[42] = "Aw\u0006e)C\u0014?\u0016&EGWn\u0000a=RWj\u0000q4;\u001c7Xc|\u0001Uf\u001daEPG8\r$~\u0001\u0014a\r\u001at\u000b\u0013~_ =ZV|f";
   }

   private static Class H(long var0, long var2) {
      Class var5 = null;
      int var4 = G(var0, var2);
      Object var6 = l[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(m[var4]);
            l[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field q(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field r(Class var0, String var1, Class var2) {
      Field var3 = q(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = r(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field I(long var0, long var2) {
      int var4 = G(var0, var2);
      Object var5 = l[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = m[var4];
         int var7 = var6.indexOf(8);
         Class var8 = H(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = H(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = q(var12, var10, var11);
            if (var13 != null) {
               l[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = r(var14[var15], var10, var11);
                  if (var13 != null) {
                     l[var4] = var13;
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
               var12 = H(1613816131052283L, 0L);
            }
         }
      }
   }

   private static Method q(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method r(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = q(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = r(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method J(long var0, long var2) {
      int var4 = G(var0, var2);
      Object var5 = l[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = m[var4];
         int var7 = var6.indexOf(8);
         Class var8 = H(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = H(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = q(var23, var10, var15, var13, var14);
            if (var26 != null) {
               l[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = H(1613816131052283L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = r(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     l[var4] = var19;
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
               var23 = H(1613816131052283L, 0L);
            }
         }
      }
   }

   private static MethodHandle i(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 240 && var8 != 217 && var8 != 225 && var8 != 'V') {
            var11 = J(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'S') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'h') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = I(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 240) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 217) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 225) {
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

   private static Object i(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = i(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("i".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_64E3A0" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
