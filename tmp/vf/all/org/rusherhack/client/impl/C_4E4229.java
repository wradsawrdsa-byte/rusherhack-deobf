package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import net.minecraft.class_151;
import org.rusherhack.client.api.ui.panel.PanelBase;
import org.rusherhack.core.setting.ListSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class C_4E4229<T> extends ԁ<ListSetting<T>> {
   private static final long j = C_D10D50.a(8204822213201100467L, 6312542574017153306L, MethodHandles.lookup().lookupClass()).a(142859939105453L);
   private static final Object[] l = new Object[23];
   private static final String[] m = new String[23];

   @Override
   public boolean mouseClicked(double param1, double param3, int param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_4E4229.j J
      // 003: ldc2_w 98910451051393
      // 006: lxor
      // 007: lstore 6
      // 009: ldc2_w -2781827077905854505
      // 00c: lload 6
      // 00e: pop2
      // 00f: pop2
      // 010: invokestatic org/rusherhack/client/impl/C_1842E9.İ ()Z
      // 013: istore 8
      // 015: aload 0
      // 016: iload 5
      // 018: istore 0
      // 019: astore 5
      // 01b: aload 5
      // 01d: ldc2_w -2782503715771206836
      // 020: lload 6
      // 022: pop2
      // 023: pop2
      // 024: getfield org/rusherhack/client/impl/C_A80DA6.ƀ Lorg/rusherhack/core/setting/Setting;
      // 027: checkcast org/rusherhack/core/setting/ListSetting
      // 02a: ldc2_w -2782093946460400274
      // 02d: lload 6
      // 02f: pop2
      // 030: pop2
      // 031: invokevirtual org/rusherhack/core/setting/ListSetting.isToggleable ()Z
      // 034: iload 8
      // 036: ifne 136
      // 039: ifeq 12e
      // 03c: goto 04d
      // 03f: ldc2_w -2782010892403958547
      // 042: lload 6
      // 044: pop2
      // 045: pop2
      // 046: checkcast net/minecraft/class_151
      // 049: invokestatic org/rusherhack/client/impl/C_4E4229.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 04c: athrow
      // 04d: aload 5
      // 04f: dload 1
      // 050: dload 3
      // 051: ldc2_w -2781654443414468580
      // 054: lload 6
      // 056: pop2
      // 057: pop2
      // 058: invokevirtual org/rusherhack/client/impl/C_007646.ͷ (DD)Z
      // 05b: iload 8
      // 05d: ifne 136
      // 060: goto 071
      // 063: ldc2_w -2782010892403958547
      // 066: lload 6
      // 068: pop2
      // 069: pop2
      // 06a: checkcast net/minecraft/class_151
      // 06d: invokestatic org/rusherhack/client/impl/C_4E4229.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 070: athrow
      // 071: ifeq 12e
      // 074: goto 085
      // 077: ldc2_w -2782010892403958547
      // 07a: lload 6
      // 07c: pop2
      // 07d: pop2
      // 07e: checkcast net/minecraft/class_151
      // 081: invokestatic org/rusherhack/client/impl/C_4E4229.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 084: athrow
      // 085: iload 0
      // 086: iload 8
      // 088: ifne 136
      // 08b: goto 09c
      // 08e: ldc2_w -2782010892403958547
      // 091: lload 6
      // 093: pop2
      // 094: pop2
      // 095: checkcast net/minecraft/class_151
      // 098: invokestatic org/rusherhack/client/impl/C_4E4229.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 09b: athrow
      // 09c: ifne 12e
      // 09f: goto 0b0
      // 0a2: ldc2_w -2782010892403958547
      // 0a5: lload 6
      // 0a7: pop2
      // 0a8: pop2
      // 0a9: checkcast net/minecraft/class_151
      // 0ac: invokestatic org/rusherhack/client/impl/C_4E4229.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0af: athrow
      // 0b0: aload 5
      // 0b2: ldc2_w -2782503715771206836
      // 0b5: lload 6
      // 0b7: pop2
      // 0b8: pop2
      // 0b9: getfield org/rusherhack/client/impl/C_A80DA6.ƀ Lorg/rusherhack/core/setting/Setting;
      // 0bc: checkcast org/rusherhack/core/setting/ListSetting
      // 0bf: aload 5
      // 0c1: ldc2_w -2782503715771206836
      // 0c4: lload 6
      // 0c6: pop2
      // 0c7: pop2
      // 0c8: getfield org/rusherhack/client/impl/C_A80DA6.ƀ Lorg/rusherhack/core/setting/Setting;
      // 0cb: checkcast org/rusherhack/core/setting/ListSetting
      // 0ce: ldc2_w -2781736850091691847
      // 0d1: lload 6
      // 0d3: pop2
      // 0d4: pop2
      // 0d5: invokevirtual org/rusherhack/core/setting/ListSetting.isToggled ()Z
      // 0d8: iload 8
      // 0da: ifne 11a
      // 0dd: goto 0ee
      // 0e0: ldc2_w -2782010892403958547
      // 0e3: lload 6
      // 0e5: pop2
      // 0e6: pop2
      // 0e7: checkcast net/minecraft/class_151
      // 0ea: invokestatic org/rusherhack/client/impl/C_4E4229.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ed: athrow
      // 0ee: ifne 119
      // 0f1: goto 102
      // 0f4: ldc2_w -2782010892403958547
      // 0f7: lload 6
      // 0f9: pop2
      // 0fa: pop2
      // 0fb: checkcast net/minecraft/class_151
      // 0fe: invokestatic org/rusherhack/client/impl/C_4E4229.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 101: athrow
      // 102: bipush 3
      // 103: bipush 1
      // 104: ishr
      // 105: dup
      // 106: dup
      // 107: pop2
      // 108: goto 11d
      // 10b: ldc2_w -2782010892403958547
      // 10e: lload 6
      // 110: pop2
      // 111: pop2
      // 112: checkcast net/minecraft/class_151
      // 115: invokestatic org/rusherhack/client/impl/C_4E4229.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 118: athrow
      // 119: bipush 0
      // 11a: bipush 1
      // 11b: dup
      // 11c: pop2
      // 11d: ldc2_w -2782416016751062487
      // 120: lload 6
      // 122: pop2
      // 123: pop2
      // 124: invokevirtual org/rusherhack/core/setting/ListSetting.setToggled (Z)V
      // 127: bipush 5
      // 128: bipush 2
      // 129: ishr
      // 12a: dup
      // 12b: dup
      // 12c: pop2
      // 12d: ireturn
      // 12e: aload 5
      // 130: dload 1
      // 131: dload 3
      // 132: iload 0
      // 133: invokespecial org/rusherhack/client/impl/C_A80DA6.mouseClicked (DDI)Z
      // 136: ireturn
   }

   public C_4E4229(PanelBase<?> var1, C_007646 var2, ListSetting<T> var3) {
      super(var1, var2, var3);
   }

   @Override
   public void ы(List<Setting<?>> var1) {
      long var2 = j ^ 138101962676567L;
      long var10006 = -1462763486875522164L;
      C_DA556C var10003 = new C_DA556C(this, super.panel, this);
      long var10004 = -1462585503645820559L;
      this.addSubItem(var10003);
      super.ы(var1);
   }

   @Override
   public boolean ф() {
      long var1 = j ^ 33761340458517L;
      long var10001 = -795227431903912232L;
      ListSetting var10000 = (ListSetting)super.ƀ;
      var10001 = -796839907387269843L;
      return var10000.isToggled();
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
               case 0 -> 38;
               case 1 -> 37;
               case 2 -> 53;
               case 3 -> 49;
               case 4 -> 56;
               case 5 -> 26;
               case 6 -> 22;
               case 7 -> 30;
               case 8 -> 10;
               case 9 -> 6;
               case 10 -> 15;
               case 11 -> 58;
               case 12 -> 36;
               case 13 -> 31;
               case 14 -> 25;
               case 15 -> 24;
               case 16 -> 41;
               case 17 -> 17;
               case 18 -> 0;
               case 19 -> 52;
               case 20 -> 44;
               case 21 -> 2;
               case 22 -> 63;
               case 23 -> 60;
               case 24 -> 48;
               case 25 -> 4;
               case 26 -> 3;
               case 27 -> 40;
               case 28 -> 1;
               case 29 -> 55;
               case 30 -> 20;
               case 31 -> 42;
               case 32 -> 28;
               case 33 -> 29;
               case 34 -> 61;
               case 35 -> 18;
               case 36 -> 33;
               case 37 -> 50;
               case 38 -> 9;
               case 39 -> 21;
               case 40 -> 43;
               case 41 -> 54;
               case 42 -> 8;
               case 43 -> 39;
               case 44 -> 35;
               case 45 -> 7;
               case 46 -> 62;
               case 47 -> 5;
               case 48 -> 59;
               case 49 -> 47;
               case 50 -> 27;
               case 51 -> 23;
               case 52 -> 57;
               case 53 -> 13;
               case 54 -> 45;
               case 55 -> 19;
               case 56 -> 51;
               case 57 -> 34;
               case 58 -> 46;
               case 59 -> 11;
               case 60 -> 12;
               case 61 -> 16;
               case 62 -> 14;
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

            m[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void j() {
      l[0] = "N7yh-\u0002R-{47\u0016B.0%3\u001eD+jh6\u001aQ)0Շ";
      l[1] = "R8Pp,yN\"R,6m^!\u0019=1~XdD;*xT$Pp\riI>^09";
      l[2] = "X(P\u0015\u001f\u001bD2RI\u0005\u000fT1\u0019X\u0002\u001cRtD^\u0019\u001a^4P\u0015!\u0007D.d^\u0019\u001a^4P";
      l[3] = boolean.class;
      m[3] = "java/lang/Boolean";
      l[4] = "\u0000H?cGz\u001cR=?]n\fQv.Yf\nT,c\\b\u001fVvĐ";
      l[5] = double.class;
      m[5] = "java/lang/Double";
      l[6] = void.class;
      m[6] = "java/lang/Void";
      l[7] = "0Lm\u00064w,VoZ.c<U$K*k:P~\u0006/o/R$ч";
      l[8] = "dK[\u0006$(dKLZ('~\u0000LD(2yq\u001e\u001dx";
      l[9] = "-\u0003;\u0006~{1\u00199Zdo!\u001arK`g'\u001f(\u0006ec2\u001drȋ";
      l[10] = "+\u001fhZz'7\u0005j\u0006`3'\u0006!\u0017d;!\u0003{Zi\"-Cz\u001d&\"%\u0003j\u0018&\u0002%\u0003j\u0018A&!\u0000M\u0015{7";
      l[11] = "Om|\u007fURSw~#OFCt52KNEqo\u007fFWI1n8\tWAq~=\twAq~=eFSz";
      l[12] = "e6Pdf%y,R8|1i/\u0019)x9o*Cdu cjB#: k*R&:\u0019Z%Y/x\u0019~!Z";
      l[13] = "X\u0003S5qDS\fBz\u0010JX\u0007F ";
      l[14] = "m.\t%wAm)\u0005-\t@90:%fT0!\nB3A;|\u0014-gF:wf~d\u000703\\ vB.L";
      l[15] = ">`qG^ 9'4vƽ\u001ecg#\u0014\u000f|+a%\u001c";
      l[16] = "2=-khQ2:!c\u0016Jp\u0003%cyOf3B6lD;--bkE0_";
      l[17] = "WE0W(\u000e\u0014\u001d?\u000bL\u000f\u0001C0^LH\u0018Ug@1\u001e\u000e\u001fg";
      l[18] = "|\u000b\u000fC\f0?S\u0000\u001fh /\u00079S\u0002\b?\u0006\u0007.X(/\n\u000eWRy'\bb\u0012\u0005u'\u0014XL\u001709k";
      l[19] = ">G%Be\u0007n\u0018f\u000f\u001ḋ\u0005Ff\u0003 Hg\u000b<\u000f'x9@ B-\u001at\u001a,E\u001dB\u007f\u0015l\rr\u0016x\u0014g\u007f";
      l[20] = "\u001b8\u0003I;3M(^\rR:'w_\ti*^ Y_4S\u001a)\u0001\u000f+*M/WRR";
      l[21] = "3a\u007fSq\f3fs[\u000f\u0017q_w[`\u0012gjzPbv0y\u007f\u0004}\u0019d~~\u000f\u000f";
      l[22] = "Esu\u001fKZJ0iC.ğ{0\u007f\u0016\u001eU\u0014dx\u0017\u0015'";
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
               var12 = H(960622402859307L, 0L);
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
               var23 = H(960622402859307L, 0L);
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
               var23 = H(960622402859307L, 0L);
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
         if (var8 != 238 && var8 != 229 && var8 != 212 && var8 != 248) {
            var11 = J(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 163) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'z') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = I(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 238) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 229) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 212) {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_4E4229" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
