package org.rusherhack.client.impl;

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
import org.rusherhack.client.api.ui.window.content.ListItemContent;
import org.rusherhack.client.api.ui.window.view.ListView$Column;
import org.rusherhack.core.setting.ListSetting;
import org.rusherhack.local.LocalAccess;

public final class C_8FCD42 extends ListItemContent {
   private final C_86236B Ӵ;
   private final T Ɋ;
   private static final long c = C_D10D50.a(-2383579758279165932L, 8217145495487829819L, MethodHandles.lookup().lookupClass()).a(49991414180795L);
   private static final String d;
   private static final Object[] e = new Object[29];
   private static final String[] f = new String[29];

   public C_8FCD42(T var1, C_86236B var2, C_86236B var3) {
      super(var1, var3);
      this.Ʀ = var1;
      this.Ɋ = (T)var2;
      this.Ӵ = var3;
   }

   @Override
   public void onDoubleClick() {
      long var1 = c ^ 21190153195562L;
      long var10001 = -4552262796728908951L;
      var10001 = -4552867688800721402L;
      var10001 = -4552026333240035316L;
      ListSetting var10000 = (ListSetting)this.Ʀ.ǩ.Ց();
      long var10002 = -4552412159739978047L;
      var10002 = -4553137749020140416L;
      var10000.remove(this.Ɋ);
      var10002 = -4552262796728908951L;
      int var7 = 2 ^ 3;
      int var10004 = 2 ^ 3;
      long var10003 = -4552151775816736608L;
      this.Ʀ.Ԕ = (boolean)var7;
   }

   @Override
   public String getAsString(ListView$Column param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_8FCD42.c J
      // 003: ldc2_w 79500123276486
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -7765053057992025027
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_1842E9.İ ()Z
      // 011: istore 4
      // 013: aload 0
      // 014: astore 5
      // 016: bipush 3
      // 017: bipush 3
      // 018: ixor
      // 019: bipush 1
      // 01a: dup
      // 01b: pop2
      // 01c: dup
      // 01d: istore 0
      // 01e: aload 5
      // 020: ldc2_w -7764687687125308318
      // 023: lload 2
      // 024: pop2
      // 025: pop2
      // 026: getfield org/rusherhack/client/impl/C_8FCD42.Ӵ Lorg/rusherhack/client/impl/C_86236B;
      // 029: ldc2_w -7764569343835145886
      // 02c: lload 2
      // 02d: pop2
      // 02e: pop2
      // 02f: getfield org/rusherhack/client/impl/C_86236B.ɖ [Ljava/lang/String;
      // 032: arraylength
      // 033: if_icmpge 0fd
      // 036: aload 5
      // 038: ldc2_w -7764687687125308318
      // 03b: lload 2
      // 03c: pop2
      // 03d: pop2
      // 03e: getfield org/rusherhack/client/impl/C_8FCD42.Ӵ Lorg/rusherhack/client/impl/C_86236B;
      // 041: ldc2_w -7764569343835145886
      // 044: lload 2
      // 045: pop2
      // 046: pop2
      // 047: getfield org/rusherhack/client/impl/C_86236B.ɖ [Ljava/lang/String;
      // 04a: iload 0
      // 04b: aaload
      // 04c: astore 6
      // 04e: aload 1
      // 04f: ldc2_w -7764933749654885987
      // 052: lload 2
      // 053: pop2
      // 054: pop2
      // 055: invokevirtual org/rusherhack/client/api/ui/window/view/ListView$Column.getName ()Ljava/lang/String;
      // 058: iload 4
      // 05a: ifne 10c
      // 05d: aload 6
      // 05f: ldc2_w -7764465648077510472
      // 062: lload 2
      // 063: pop2
      // 064: pop2
      // 065: checkcast java/lang/String
      // 068: invokevirtual java/lang/String.equalsIgnoreCase (Ljava/lang/String;)Z
      // 06b: iload 4
      // 06d: ifne 0fa
      // 070: goto 080
      // 073: ldc2_w -7765271908023654677
      // 076: lload 2
      // 077: pop2
      // 078: pop2
      // 079: checkcast net/minecraft/class_151
      // 07c: invokestatic org/rusherhack/client/impl/C_8FCD42.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 07f: athrow
      // 080: ifeq 0f6
      // 083: goto 093
      // 086: ldc2_w -7765271908023654677
      // 089: lload 2
      // 08a: pop2
      // 08b: pop2
      // 08c: checkcast net/minecraft/class_151
      // 08f: invokestatic org/rusherhack/client/impl/C_8FCD42.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 092: athrow
      // 093: aload 5
      // 095: ldc2_w -7764410192331466875
      // 098: lload 2
      // 099: pop2
      // 09a: pop2
      // 09b: getfield org/rusherhack/client/impl/C_8FCD42.Ʀ Lorg/rusherhack/client/impl/C_1842E9;
      // 09e: ldc2_w -7765140350309780758
      // 0a1: lload 2
      // 0a2: pop2
      // 0a3: pop2
      // 0a4: getfield org/rusherhack/client/impl/C_1842E9.ǩ Lorg/rusherhack/client/impl/C_4E4229;
      // 0a7: ldc2_w -7764294675219436320
      // 0aa: lload 2
      // 0ab: pop2
      // 0ac: pop2
      // 0ad: invokevirtual org/rusherhack/client/impl/C_A80DA6.Ց ()Lorg/rusherhack/core/setting/Setting;
      // 0b0: checkcast org/rusherhack/core/setting/ListSetting
      // 0b3: aload 5
      // 0b5: ldc2_w -7764541894401340883
      // 0b8: lload 2
      // 0b9: pop2
      // 0ba: pop2
      // 0bb: getfield org/rusherhack/client/impl/C_8FCD42.Ɋ Ljava/lang/Object;
      // 0be: ldc2_w -7764727358281595221
      // 0c1: lload 2
      // 0c2: pop2
      // 0c3: pop2
      // 0c4: invokevirtual org/rusherhack/core/setting/ListSetting.getElementAttributes (Ljava/lang/Object;)[Ljava/lang/String;
      // 0c7: dup
      // 0c8: astore 6
      // 0ca: arraylength
      // 0cb: iload 4
      // 0cd: ifne 0fa
      // 0d0: iload 0
      // 0d1: if_icmple 0f6
      // 0d4: goto 0e4
      // 0d7: ldc2_w -7765271908023654677
      // 0da: lload 2
      // 0db: pop2
      // 0dc: pop2
      // 0dd: checkcast net/minecraft/class_151
      // 0e0: invokestatic org/rusherhack/client/impl/C_8FCD42.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e3: athrow
      // 0e4: aload 6
      // 0e6: iload 0
      // 0e7: aaload
      // 0e8: areturn
      // 0e9: ldc2_w -7765271908023654677
      // 0ec: lload 2
      // 0ed: pop2
      // 0ee: pop2
      // 0ef: checkcast net/minecraft/class_151
      // 0f2: invokestatic org/rusherhack/client/impl/C_8FCD42.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0f5: athrow
      // 0f6: iinc 0 1
      // 0f9: iload 0
      // 0fa: goto 01e
      // 0fd: getstatic org/rusherhack/client/impl/C_8FCD42.d Ljava/lang/String;
      // 100: ldc2_w -7765991779041869305
      // 103: lload 2
      // 104: pop2
      // 105: pop2
      // 106: checkcast java/lang/String
      // 109: invokestatic org/rusherhack/client/impl/render/C_1F2043.ӭ (Ljava/lang/String;)Ljava/lang/String;
      // 10c: areturn
   }

   static {
      c();
      long var0 = c ^ 101425213915783L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("Ën\u001cªDå\u009e|".getBytes("ISO-8859-1"));
      String var5 = a(var4).intern();
      byte var10001 = -1;
      d = var5;
   }

   private static class_151 b(class_151 var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = 255 & var0[var4]) < 192) {
            var3[var1++] = (char)var5;
         } else if (var5 < 224) {
            char var6 = (char)((char)(var5 & 31) << 6);
            byte var8 = var0[++var4];
            var6 = (char)(var6 | (char)(var8 & 63));
            var3[var1++] = var6;
         } else if (var4 < var2 - 2) {
            char var12 = (char)((char)(var5 & 15) << '\f');
            byte var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63) << 6);
            var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63));
            var3[var1++] = var12;
         }
      }

      return new String(var3, 0, var1);
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (f[var4] != null) {
         return var4;
      } else {
         Object var5 = e[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 57;
               case 1 -> 24;
               case 2 -> 41;
               case 3 -> 4;
               case 4 -> 11;
               case 5 -> 58;
               case 6 -> 17;
               case 7 -> 10;
               case 8 -> 14;
               case 9 -> 61;
               case 10 -> 63;
               case 11 -> 36;
               case 12 -> 48;
               case 13 -> 16;
               case 14 -> 7;
               case 15 -> 27;
               case 16 -> 49;
               case 17 -> 34;
               case 18 -> 5;
               case 19 -> 42;
               case 20 -> 8;
               case 21 -> 60;
               case 22 -> 3;
               case 23 -> 1;
               case 24 -> 20;
               case 25 -> 59;
               case 26 -> 47;
               case 27 -> 23;
               case 28 -> 0;
               case 29 -> 43;
               case 30 -> 29;
               case 31 -> 25;
               case 32 -> 28;
               case 33 -> 40;
               case 34 -> 35;
               case 35 -> 44;
               case 36 -> 51;
               case 37 -> 38;
               case 38 -> 37;
               case 39 -> 26;
               case 40 -> 9;
               case 41 -> 2;
               case 42 -> 50;
               case 43 -> 52;
               case 44 -> 62;
               case 45 -> 39;
               case 46 -> 13;
               case 47 -> 31;
               case 48 -> 32;
               case 49 -> 30;
               case 50 -> 46;
               case 51 -> 53;
               case 52 -> 45;
               case 53 -> 19;
               case 54 -> 22;
               case 55 -> 12;
               case 56 -> 33;
               case 57 -> 18;
               case 58 -> 15;
               case 59 -> 54;
               case 60 -> 6;
               case 61 -> 21;
               case 62 -> 55;
               default -> 56;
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

   private static void c() {
      e[0] = "f%\u0018%7Kz?\u001ay-_j<Qh)Wl9\u000b%,Sy;Qʾ";
      e[1] = "\u000e\\P#?2\u0005SAl^<\u000eXE6";
      e[2] = "5}'ylw)g%%vc9dn4rk?a4ywo*cnɴ";
      e[3] = boolean.class;
      f[3] = "java/lang/Boolean";
      e[4] = "S\u001a@HiiO\u0000B\u0014s}_\u0003\t\u0005wuY\u0006SHrqL\u0004\tէ";
      e[5] = "\":\u001fE\"#> \u001d\u001987.#V\b?$(f\u000b\u000e$\"$&\u001fE\u000339<\u0011\u00057";
      e[6] = "hk\t_F{tq\u000b\u0003\\odr@\u0012[|b7\u001d\u0014@znw\t_xgtm=\u0014@znw\t";
      e[7] = "_h\u0010|<(Cr\u0012 &<SqY1\"4Ut\u0003|'0@vYн";
      e[8] = "5F\u007f6W\n)\\}jM\u001e9_6{I\u0016?Zl6L\u0012*X6j@\u0011>Qj6ļ";
      e[9] = "e\r}zj\u007fn\u0002l5\u0017g}\u0005e|";
      e[10] = "%~M=l\u001d9dOav\t)g\u0004pr\u0001/b^=w\u0005:`\u0004i";
      e[11] = "\u0018\u0007oi9\u000em'df(A\u0010?wa!\bx";
      e[12] = "\u0005xM/\u001ckpXF \r$\r@U'\u0004me";
      e[13] = "!92XOM!9%\u0004CB;r%\u001aCW<\u0003wC\u0013";
      e[14] = "\r\u0007\u001b<1J\u0011\u001d\u0019`+^\u0001\u001eRq/V\u0007\u001b\b<\"O\u000b[\t{mH\u000b\u001b\u0018}4\u0011\u0014\u001c\u0019ems\u000b\u0006\bD*Z\u0015Q?}/J\u000f\u001b";
      e[15] = "1N\u001e%,N`JA;\u0011Ӈ\f\n\u0006(lD0X\u001a|+\"2H\u0015:w\u001e`TA}\u0011";
      e[16] = "x@L/[g>B\u0014\u0012ҝY|[I+Q3=K\rl";
      e[17] = "/7\u0010\t\u0000\"c:CQa2~%>W\f8~?\u000fz\u001d!i8\u0019N\u001d0hYJ_\u001c-#aNO\u0006b\u0013i\u0011]_ax?\u0015^\u001a]";
      e[18] = "=x8\u001f/N{z`\"ɗp?m{R%H;}a\u001d";
      e[19] = "\u0007c2\u001c\u0004XFsv[4ɬ81kK\n\u000eSgoHO";
      e[20] = "%lr/E\u0019cn*\u0012Ǒ''t.,CKny4r";
      e[21] = "Jx\u0006\u0010\u000bZ\u0018dRWm\u000b\ry\u0000\t\u0016'\u001bb\u000e\u0017\u0000-\u001d\u007f\u0004mS\u001a\u001by\u000fQ\u0001\u0006O>iW\t\u0018\t<\u000fV\u001f\u000f\u001d\u0004";
      e[22] = "$y\u007f!: mte\u007f\u0006Ր\u001d\"ya{t{#ovo";
      e[23] = "G\u0017\\~\u00074MTZqmԟ|\u0013H,\n>\u0003TV:\u0010F";
      e[24] = "DQZH\u0010`\b\\\t\u0010qe\u0015Z^\f\u001c\u001fASD\u0002A'EC^Mq%\u001cADJ\u0017$\nVPr";
      e[25] = "?o\u0012!q\u0019ymJ\u001c!'5\u007fIzvMesUbK\u0016msJ!!FaoR\u001c";
      e[26] = "-\ru P?d\u0000o~lū\u0014Vs`\u0011krWew\u0005S";
      e[27] = "~'Jbu 7*P<IƭG{\u0011.#r )B0w";
      e[28] = "~(6KSu *5\u0016bq\"-\u000f\u001d\u0007sOo5\u001b\u001fxs=)OX\u001e";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4]);
            e[var4] = var5;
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = f[var4];
         int var7 = var6.indexOf(8);
         Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = e(var12, var10, var11);
            if (var13 != null) {
               e[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = f(var14[var15], var10, var11);
                  if (var13 != null) {
                     e[var4] = var13;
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
               var12 = j(140657628206455L, 0L);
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = f[var4];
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
               e[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = j(140657628206455L, 0L);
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
                     e[var4] = var19;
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
               var23 = j(140657628206455L, 0L);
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
         if (var8 != 204 && var8 != 250 && var8 != 'i' && var8 != 218) {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'I') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 214) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 204) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 250) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'i') {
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

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_8FCD42" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
