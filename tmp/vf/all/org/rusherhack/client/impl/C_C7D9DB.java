package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_151;
import org.rusherhack.client.api.events.client.EventQuit;
import org.rusherhack.core.event.listener.EventListener;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.local.LocalAccess;

public final class C_C7D9DB implements EventListener {
   private static final long a = C_D10D50.a(3939072022333353436L, -3805674164335559934L, MethodHandles.lookup().lookupClass()).a(74990695442824L);
   private static final Object[] b = new Object[29];
   private static final String[] c = new String[29];

   private C_C7D9DB(Module_20654F var1) {
      this.Ц = var1;
   }

   @Subscribe(
      stage = Stage.PRE
   )
   private void Ǘ(EventQuit param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_C7D9DB.a J
      // 03: ldc2_w 80685290322785
      // 06: lxor
      // 07: lstore 2
      // 08: aload 0
      // 09: aload 1
      // 0a: astore 0
      // 0b: astore 1
      // 0c: aload 0
      // 0d: ldc2_w 1774173892453222359
      // 10: lload 2
      // 11: pop2
      // 12: pop2
      // 13: invokevirtual org/rusherhack/client/api/events/client/EventQuit.getReason ()Lorg/rusherhack/client/api/events/client/EventQuit$Reason;
      // 16: ldc2_w 1773757013637220896
      // 19: lload 2
      // 1a: pop2
      // 1b: pop2
      // 1c: getstatic org/rusherhack/client/api/events/client/EventQuit$Reason.DISCONNECT Lorg/rusherhack/client/api/events/client/EventQuit$Reason;
      // 1f: if_acmpne 47
      // 22: ldc2_w 1773835692078323812
      // 25: lload 2
      // 26: pop2
      // 27: pop2
      // 28: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2b: ldc2_w 1773710543668416709
      // 2e: lload 2
      // 2f: pop2
      // 30: pop2
      // 31: invokevirtual net/minecraft/class_310.method_1542 ()Z
      // 34: ifeq 55
      // 37: goto 47
      // 3a: ldc2_w 1774211144361596217
      // 3d: lload 2
      // 3e: pop2
      // 3f: pop2
      // 40: checkcast net/minecraft/class_151
      // 43: invokestatic org/rusherhack/client/impl/C_C7D9DB.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 46: athrow
      // 47: return
      // 48: ldc2_w 1774211144361596217
      // 4b: lload 2
      // 4c: pop2
      // 4d: pop2
      // 4e: checkcast net/minecraft/class_151
      // 51: invokestatic org/rusherhack/client/impl/C_C7D9DB.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 54: athrow
      // 55: aload 1
      // 56: ldc2_w 1773314179281274722
      // 59: lload 2
      // 5a: pop2
      // 5b: pop2
      // 5c: getfield org/rusherhack/client/impl/C_C7D9DB.Ц Lorg/rusherhack/client/impl/Module_20654F;
      // 5f: ldc2_w 1774132069023260588
      // 62: lload 2
      // 63: pop2
      // 64: pop2
      // 65: invokevirtual org/rusherhack/client/impl/Module_20654F.Ā ()V
      // 68: return
   }

   @Override
   public boolean isListening() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_C7D9DB.a J
      // 03: ldc2_w 85058552585962
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -4821640587856104737
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_9862F5.ƒ ()[I
      // 11: astore 3
      // 12: aload 0
      // 13: ldc2_w -4821358590912109847
      // 16: lload 1
      // 17: pop2
      // 18: pop2
      // 19: getfield org/rusherhack/client/impl/C_C7D9DB.Ц Lorg/rusherhack/client/impl/Module_20654F;
      // 1c: ldc2_w -4821860481480349424
      // 1f: lload 1
      // 20: pop2
      // 21: pop2
      // 22: getfield org/rusherhack/client/impl/Module_20654F.н Lorg/rusherhack/core/setting/BooleanSetting;
      // 25: ldc2_w -4822072279523621604
      // 28: lload 1
      // 29: pop2
      // 2a: pop2
      // 2b: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2e: checkcast java/lang/Boolean
      // 31: ldc2_w -4821881014027130673
      // 34: lload 1
      // 35: pop2
      // 36: pop2
      // 37: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 3a: aload 3
      // 3b: ifnonnull f3
      // 3e: ifeq ef
      // 41: goto 51
      // 44: ldc2_w -4822150563403075406
      // 47: lload 1
      // 48: pop2
      // 49: pop2
      // 4a: checkcast net/minecraft/class_151
      // 4d: invokestatic org/rusherhack/client/impl/C_C7D9DB.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 50: athrow
      // 51: aload 0
      // 52: ldc2_w -4821358590912109847
      // 55: lload 1
      // 56: pop2
      // 57: pop2
      // 58: getfield org/rusherhack/client/impl/C_C7D9DB.Ц Lorg/rusherhack/client/impl/Module_20654F;
      // 5b: ldc2_w -4821785811198364711
      // 5e: lload 1
      // 5f: pop2
      // 60: pop2
      // 61: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 64: aload 3
      // 65: ifnonnull ee
      // 68: goto 78
      // 6b: ldc2_w -4822150563403075406
      // 6e: lload 1
      // 6f: pop2
      // 70: pop2
      // 71: checkcast net/minecraft/class_151
      // 74: invokestatic org/rusherhack/client/impl/C_C7D9DB.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 77: athrow
      // 78: ifne da
      // 7b: goto 8b
      // 7e: ldc2_w -4822150563403075406
      // 81: lload 1
      // 82: pop2
      // 83: pop2
      // 84: checkcast net/minecraft/class_151
      // 87: invokestatic org/rusherhack/client/impl/C_C7D9DB.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 8a: athrow
      // 8b: aload 0
      // 8c: ldc2_w -4821358590912109847
      // 8f: lload 1
      // 90: pop2
      // 91: pop2
      // 92: getfield org/rusherhack/client/impl/C_C7D9DB.Ц Lorg/rusherhack/client/impl/Module_20654F;
      // 95: ldc2_w -4821956215855245373
      // 98: lload 1
      // 99: pop2
      // 9a: pop2
      // 9b: getfield org/rusherhack/client/impl/Module_20654F.ҕ Lorg/rusherhack/core/setting/BooleanSetting;
      // 9e: ldc2_w -4822072279523621604
      // a1: lload 1
      // a2: pop2
      // a3: pop2
      // a4: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // a7: checkcast java/lang/Boolean
      // aa: ldc2_w -4821881014027130673
      // ad: lload 1
      // ae: pop2
      // af: pop2
      // b0: invokevirtual java/lang/Boolean.booleanValue ()Z
      // b3: aload 3
      // b4: ifnonnull f3
      // b7: goto c7
      // ba: ldc2_w -4822150563403075406
      // bd: lload 1
      // be: pop2
      // bf: pop2
      // c0: checkcast net/minecraft/class_151
      // c3: invokestatic org/rusherhack/client/impl/C_C7D9DB.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // c6: athrow
      // c7: ifeq ef
      // ca: goto da
      // cd: ldc2_w -4822150563403075406
      // d0: lload 1
      // d1: pop2
      // d2: pop2
      // d3: checkcast net/minecraft/class_151
      // d6: invokestatic org/rusherhack/client/impl/C_C7D9DB.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // d9: athrow
      // da: bipush 1
      // db: dup
      // dc: dup
      // dd: pop2
      // de: goto ee
      // e1: ldc2_w -4822150563403075406
      // e4: lload 1
      // e5: pop2
      // e6: pop2
      // e7: checkcast net/minecraft/class_151
      // ea: invokestatic org/rusherhack/client/impl/C_C7D9DB.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // ed: athrow
      // ee: ireturn
      // ef: bipush 0
      // f0: bipush 1
      // f1: dup
      // f2: pop2
      // f3: ireturn
   }

   static {
      a();
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (c[var4] != null) {
         return var4;
      } else {
         Object var5 = b[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 22;
               case 1 -> 50;
               case 2 -> 7;
               case 3 -> 0;
               case 4 -> 38;
               case 5 -> 10;
               case 6 -> 33;
               case 7 -> 31;
               case 8 -> 49;
               case 9 -> 17;
               case 10 -> 53;
               case 11 -> 25;
               case 12 -> 40;
               case 13 -> 16;
               case 14 -> 34;
               case 15 -> 36;
               case 16 -> 20;
               case 17 -> 42;
               case 18 -> 29;
               case 19 -> 5;
               case 20 -> 48;
               case 21 -> 39;
               case 22 -> 58;
               case 23 -> 44;
               case 24 -> 62;
               case 25 -> 9;
               case 26 -> 51;
               case 27 -> 45;
               case 28 -> 30;
               case 29 -> 32;
               case 30 -> 61;
               case 31 -> 59;
               case 32 -> 27;
               case 33 -> 3;
               case 34 -> 19;
               case 35 -> 35;
               case 36 -> 47;
               case 37 -> 8;
               case 38 -> 13;
               case 39 -> 63;
               case 40 -> 2;
               case 41 -> 55;
               case 42 -> 23;
               case 43 -> 54;
               case 44 -> 28;
               case 45 -> 46;
               case 46 -> 43;
               case 47 -> 57;
               case 48 -> 14;
               case 49 -> 11;
               case 50 -> 56;
               case 51 -> 37;
               case 52 -> 60;
               case 53 -> 18;
               case 54 -> 26;
               case 55 -> 21;
               case 56 -> 4;
               case 57 -> 24;
               case 58 -> 12;
               case 59 -> 1;
               case 60 -> 41;
               case 61 -> 52;
               case 62 -> 6;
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

            c[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      b[0] = "p\u00148\u0005\rWl\u000e:Y\u0017C|\rqH\u0013Kz\b+\u0005\u001eRvH:]\u001aLk\u0015qH\u0013Kz\b+\u0005:Tz\b+z\nKk";
      b[1] = "<\u0006\u0007+7? \u001c\u0005w-+0\u001fNf)#6\u001a\u0014+$::Z\u0005s $'\u0007Nf)#6\u001a\u0014+\u0000<6\u001a\u0014T0#'P2`$9<\u001a";
      b[2] = "s]0\u0002-8oG2^7,\u007fDyO3$yA#\u00026 lCyպ";
      b[3] = "\u007f\u001d\u0001\"s(\u007f\u001d\u0016~\u007f'eV\u0016`\u007f2b'D9/";
      b[4] = "\u0018\u0016}\u0006\u001c\u0001\u0004\f\u007fZ\u0006\u0015\u0014\u000f4K\u0002\u001d\u0012\nn\u0006\u0007\u0019\u0007\b4ɑ";
      b[5] = void.class;
      c[5] = "java/lang/Void";
      b[6] = "koZn\u0010\u0017koM2\u001c\u0018q$M,\u001c\rvU\u001dqM";
      b[7] = boolean.class;
      c[7] = "java/lang/Boolean";
      b[8] = "K\u0012\u001eF!nW\b\u001c\u001a;zG\u000bW\u000b?rA\u000e\rF2kMN>\u0004<yE\f\n";
      b[9] = "NZl\u0017\u000b0R@nK\u0011$BC%Z\u00167D\u0006x\\\r1HFl\u0017* U\\bW\u001e";
      b[10] = "\u001a\u0003>\u0003\u0011R\u0011\f/Lp\\\u001a\u0007+\u0016";
      b[11] = "U\u001f#1B\nI\u0005!mX\u001eY\u0006j|_\r_C7zD\u000bS\u0003#1r\u0010U\u0001!~^,_\u00190v^\u0018";
      b[12] = "\u0011Ja]\u0002b\u001aEp\u0012na\u0014Gr]B";
      b[13] = "PE%\u00134CL_'O.W\\\\l^*_ZY6\u0013'FV\u0019$X'BJE'\u0013+Y[B.XhbPP%Q#W]['p)RJ['";
      b[14] = "mU{T*pqOy\b0daL2\u00194lgIhT1hrK2Ǘ";
      b[15] = "C.";
      b[16] = "}\u0002r\u0010O }\u0007}yY)<bu\u0010M#&8iI\bz?Sw\u0019ZD";
      b[17] = "f\u000f<BX\u00182\u000byEf\u0014_S\"M[\u001b>\u0010t@\u0014}e\u000e4\u0001\u0000\u001c&X9Nf";
      b[18] = "A\u000f!I@9G\u0010\"\u001012\u0012\r\u001f\u0018U \u0012q~KZ3\u001f\u0018x\u000f\b1\u007f";
      b[19] = "s\u0010\u000e'{$&\u0003K=\u0011҂HK[0`xyF\r,p";
      b[20] = "]\u0018Gp\u0010-V\u0000R`)7\n\u0001Zt@;3\u000fZdD]PY^!W4\u0014\u001bCu)";
      b[21] = "#[\u0016V}DvHSL\u0017ъ\u0018\u0000CAf\u0018)\r\u0015]v";
      b[22] = "H\u000eM%\u0018yG\f\u000b{zw\u0002oQr\u0015r\u0014_6 EvAM_d\u0007k\u00153";
      b[23] = "G(\u000fY\u001e\u0016\u0012;JCtĥ|\u007f\u000fY\u0018S\u0015-B\u0013H-";
      b[24] = "O\u000e42\f_\u0005L/2sƹ~\u001c.gC@GEnxH#";
      b[25] = "~C,\u0013\u0013E?F<\u0012hC/Y.E\u0004q{\u0018r\u0018h\u001b}Ev\\\u0001_?X\"\"";
      b[26] = "i<e`eKwl7^VaCG\u001c\u0018\\mSP[/*\u001e&s01zL";
      b[27] = "\u0012C{\n\nF\u001e\u001a$X{\u001cD%xS\u0019HTF9V\tI";
      b[28] = "V{\u000fO-8\u0002\u007fJH\u0013ѳo&\u001d\rb7Ts\u000eHx";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = b[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(c[var4]);
            b[var4] = var5;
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = c[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               b[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     b[var4] = var13;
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
               var12 = b(717535983006049L, 0L);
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
      Object var5 = b[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = c[var4];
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
               b[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(717535983006049L, 0L);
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
                     b[var4] = var19;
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
               var23 = b(717535983006049L, 0L);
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
         if (var8 != 193 && var8 != 'i' && var8 != 'G' && var8 != 195) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 207) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 214) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 193) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'i') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'G') {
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

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_C7D9DB" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
