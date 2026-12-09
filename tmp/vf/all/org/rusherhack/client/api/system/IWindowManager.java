package org.rusherhack.client.api.system;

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
import org.jetbrains.annotations.Nullable;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.ui.window.WindowHandlerBase;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.feature.IFeatureManager;
import org.rusherhack.local.LocalAccess;

public interface IWindowManager extends IFeatureManager<Window> {
   long a = C_D10D50.a(8443492949335726736L, 7573948414025078736L, MethodHandles.lookup().lookupClass()).a(264230903412023L);
   Object[] f = new Object[35];
   String[] g = new String[35];

   IFontRenderer getFontRenderer();

   WindowHandlerBase getWindowHandler();

   IRenderer2D getRenderer();

   void popupWindow(Window var1);

   void closePopup(Window var1);

   void moveToTop(Window var1);

   @Nullable
   default Window getFocusedWindow() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/system/IWindowManager.a J
      // 03: ldc2_w 117073421741373
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -5617114823413007189
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/api/system/Colors$ColorMode.S ()Z
      // 11: istore 3
      // 12: aload 0
      // 13: astore 4
      // 15: aload 4
      // 17: ldc2_w -5617672175140458619
      // 1a: lload 1
      // 1b: pop2
      // 1c: pop2
      // 1d: invokeinterface org/rusherhack/client/api/system/IWindowManager.getVisibleWindows ()Ljava/util/List; 1
      // 22: dup
      // 23: astore 0
      // 24: iload 3
      // 25: ifne 74
      // 28: ldc2_w -5617980908313598534
      // 2b: lload 1
      // 2c: pop2
      // 2d: pop2
      // 2e: invokeinterface java/util/List.isEmpty ()Z 1
      // 33: ifeq 55
      // 36: goto 46
      // 39: ldc2_w -5618709466157902086
      // 3c: lload 1
      // 3d: pop2
      // 3e: pop2
      // 3f: checkcast net/minecraft/class_151
      // 42: invokestatic org/rusherhack/client/api/system/IWindowManager.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 45: athrow
      // 46: aconst_null
      // 47: areturn
      // 48: ldc2_w -5618709466157902086
      // 4b: lload 1
      // 4c: pop2
      // 4d: pop2
      // 4e: checkcast net/minecraft/class_151
      // 51: invokestatic org/rusherhack/client/api/system/IWindowManager.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 54: athrow
      // 55: aload 0
      // 56: dup
      // 57: ldc2_w -5617324403504101392
      // 5a: lload 1
      // 5b: pop2
      // 5c: pop2
      // 5d: invokeinterface java/util/List.size ()I 1
      // 62: bipush 3
      // 63: bipush 5
      // 64: iand
      // 65: dup
      // 66: dup
      // 67: pop2
      // 68: isub
      // 69: ldc2_w -5617193344128927199
      // 6c: lload 1
      // 6d: pop2
      // 6e: pop2
      // 6f: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 74: checkcast org/rusherhack/client/api/feature/window/Window
      // 77: dup
      // 78: astore 0
      // 79: iload 3
      // 7a: ifne aa
      // 7d: ldc2_w -5617503630521644001
      // 80: lload 1
      // 81: pop2
      // 82: pop2
      // 83: invokevirtual org/rusherhack/client/api/feature/window/Window.isFocused ()Z
      // 86: ifeq ab
      // 89: goto 99
      // 8c: ldc2_w -5618709466157902086
      // 8f: lload 1
      // 90: pop2
      // 91: pop2
      // 92: checkcast net/minecraft/class_151
      // 95: invokestatic org/rusherhack/client/api/system/IWindowManager.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 98: athrow
      // 99: aload 0
      // 9a: goto aa
      // 9d: ldc2_w -5618709466157902086
      // a0: lload 1
      // a1: pop2
      // a2: pop2
      // a3: checkcast net/minecraft/class_151
      // a6: invokestatic org/rusherhack/client/api/system/IWindowManager.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // a9: athrow
      // aa: areturn
      // ab: aconst_null
      // ac: areturn
   }

   default List<Window> getVisibleWindows() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/api/system/IWindowManager.a J
      // 003: ldc2_w 131334143550041
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w -4796365639500631089
      // 00b: lload 1
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/api/system/Colors$ColorMode.S ()Z
      // 011: istore 3
      // 012: aload 0
      // 013: astore 4
      // 015: ldc2_w -4800235685626205904
      // 018: lload 1
      // 019: pop2
      // 01a: pop2
      // 01b: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 01e: ldc2_w -4796967719602473712
      // 021: lload 1
      // 022: pop2
      // 023: pop2
      // 024: getfield net/minecraft/class_310.field_1755 Lnet/minecraft/class_437;
      // 027: ldc2_w -4797055845117523189
      // 02a: lload 1
      // 02b: pop2
      // 02c: pop2
      // 02d: invokestatic org/rusherhack/client/api/RusherHackAPI.getThemeManager ()Lorg/rusherhack/client/api/ui/theme/IThemeManager;
      // 030: ldc2_w -4797435928565213170
      // 033: lload 1
      // 034: pop2
      // 035: pop2
      // 036: invokeinterface org/rusherhack/client/api/ui/theme/IThemeManager.getWindowsScreen ()Lnet/minecraft/class_437; 1
      // 03b: if_acmpeq 054
      // 03e: bipush 2
      // 03f: bipush 3
      // 040: ixor
      // 041: dup
      // 042: dup
      // 043: pop2
      // 044: goto 058
      // 047: ldc2_w -4800194492482807394
      // 04a: lload 1
      // 04b: pop2
      // 04c: pop2
      // 04d: checkcast net/minecraft/class_151
      // 050: invokestatic org/rusherhack/client/api/system/IWindowManager.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 053: athrow
      // 054: bipush 0
      // 055: bipush 1
      // 056: dup
      // 057: pop2
      // 058: istore 7
      // 05a: new java/util/ArrayList
      // 05d: dup
      // 05e: invokespecial java/util/ArrayList.<init> ()V
      // 061: astore 5
      // 063: aload 4
      // 065: ldc2_w -4799992995788925292
      // 068: lload 1
      // 069: pop2
      // 06a: pop2
      // 06b: invokeinterface org/rusherhack/core/feature/IFeatureManager.getFeatures ()Ljava/lang/Iterable; 1
      // 070: ldc2_w -4797324266324913119
      // 073: lload 1
      // 074: pop2
      // 075: pop2
      // 076: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
      // 07b: astore 6
      // 07d: aload 6
      // 07f: ldc2_w -4796915989589644102
      // 082: lload 1
      // 083: pop2
      // 084: pop2
      // 085: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 08a: ifeq 14c
      // 08d: aload 6
      // 08f: ldc2_w -4796577402382724419
      // 092: lload 1
      // 093: pop2
      // 094: pop2
      // 095: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 09a: checkcast org/rusherhack/client/api/feature/window/Window
      // 09d: astore 0
      // 09e: iload 7
      // 0a0: iload 3
      // 0a1: ifne 122
      // 0a4: ifeq 118
      // 0a7: goto 0b7
      // 0aa: ldc2_w -4800194492482807394
      // 0ad: lload 1
      // 0ae: pop2
      // 0af: pop2
      // 0b0: checkcast net/minecraft/class_151
      // 0b3: invokestatic org/rusherhack/client/api/system/IWindowManager.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b6: athrow
      // 0b7: aload 0
      // 0b8: instanceof org/rusherhack/client/api/feature/window/PinnableWindow
      // 0bb: iload 3
      // 0bc: ifne 0ef
      // 0bf: goto 0cf
      // 0c2: ldc2_w -4800194492482807394
      // 0c5: lload 1
      // 0c6: pop2
      // 0c7: pop2
      // 0c8: checkcast net/minecraft/class_151
      // 0cb: invokestatic org/rusherhack/client/api/system/IWindowManager.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ce: athrow
      // 0cf: ifeq 07d
      // 0d2: goto 0e2
      // 0d5: ldc2_w -4800194492482807394
      // 0d8: lload 1
      // 0d9: pop2
      // 0da: pop2
      // 0db: checkcast net/minecraft/class_151
      // 0de: invokestatic org/rusherhack/client/api/system/IWindowManager.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e1: athrow
      // 0e2: aload 0
      // 0e3: checkcast org/rusherhack/client/api/feature/window/PinnableWindow
      // 0e6: ldc2_w -4797255154224177621
      // 0e9: lload 1
      // 0ea: pop2
      // 0eb: pop2
      // 0ec: invokevirtual org/rusherhack/client/api/feature/window/PinnableWindow.isPinned ()Z
      // 0ef: iload 3
      // 0f0: ifne 122
      // 0f3: ifne 118
      // 0f6: goto 106
      // 0f9: ldc2_w -4800194492482807394
      // 0fc: lload 1
      // 0fd: pop2
      // 0fe: pop2
      // 0ff: checkcast net/minecraft/class_151
      // 102: invokestatic org/rusherhack/client/api/system/IWindowManager.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 105: athrow
      // 106: aload 6
      // 108: goto 07f
      // 10b: ldc2_w -4800194492482807394
      // 10e: lload 1
      // 10f: pop2
      // 110: pop2
      // 111: checkcast net/minecraft/class_151
      // 114: invokestatic org/rusherhack/client/api/system/IWindowManager.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 117: athrow
      // 118: aload 0
      // 119: ldc2_w -4797169304411942184
      // 11c: lload 1
      // 11d: pop2
      // 11e: pop2
      // 11f: invokevirtual org/rusherhack/client/api/feature/window/Window.isHidden ()Z
      // 122: iload 3
      // 123: ifne 147
      // 126: ifne 07d
      // 129: goto 139
      // 12c: ldc2_w -4800194492482807394
      // 12f: lload 1
      // 130: pop2
      // 131: pop2
      // 132: checkcast net/minecraft/class_151
      // 135: invokestatic org/rusherhack/client/api/system/IWindowManager.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 138: athrow
      // 139: aload 5
      // 13b: aload 0
      // 13c: ldc2_w -4796654211951947213
      // 13f: lload 1
      // 140: pop2
      // 141: pop2
      // 142: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 147: pop
      // 148: iload 3
      // 149: ifeq 07d
      // 14c: aload 5
      // 14e: areturn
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
      if (g[var4] != null) {
         return var4;
      } else {
         Object var5 = f[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 55;
               case 1 -> 15;
               case 2 -> 8;
               case 3 -> 22;
               case 4 -> 10;
               case 5 -> 44;
               case 6 -> 7;
               case 7 -> 29;
               case 8 -> 61;
               case 9 -> 5;
               case 10 -> 31;
               case 11 -> 47;
               case 12 -> 62;
               case 13 -> 59;
               case 14 -> 42;
               case 15 -> 24;
               case 16 -> 45;
               case 17 -> 39;
               case 18 -> 58;
               case 19 -> 35;
               case 20 -> 17;
               case 21 -> 28;
               case 22 -> 63;
               case 23 -> 9;
               case 24 -> 26;
               case 25 -> 40;
               case 26 -> 6;
               case 27 -> 51;
               case 28 -> 19;
               case 29 -> 20;
               case 30 -> 41;
               case 31 -> 56;
               case 32 -> 27;
               case 33 -> 2;
               case 34 -> 49;
               case 35 -> 37;
               case 36 -> 54;
               case 37 -> 3;
               case 38 -> 13;
               case 39 -> 53;
               case 40 -> 0;
               case 41 -> 12;
               case 42 -> 11;
               case 43 -> 16;
               case 44 -> 30;
               case 45 -> 21;
               case 46 -> 1;
               case 47 -> 23;
               case 48 -> 4;
               case 49 -> 48;
               case 50 -> 38;
               case 51 -> 36;
               case 52 -> 14;
               case 53 -> 46;
               case 54 -> 50;
               case 55 -> 34;
               case 56 -> 52;
               case 57 -> 32;
               case 58 -> 18;
               case 59 -> 25;
               case 60 -> 60;
               case 61 -> 43;
               case 62 -> 33;
               default -> 57;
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
      f[0] = "F\u0016R-$TX\u001eHbFH_\u0003";
      f[1] = ";zWiyc0uF&\u0018m;~B|";
      f[2] = boolean.class;
      g[2] = "java/lang/Boolean";
      f[3] = "\u0013\u0012\u0019sZM\r\u001a\u0003<=L\u001c\u0001\u000ef\u001bJ";
      f[4] = "y/U^;;e5W\u0002!/u6\u001c\u0013%'s3F^(>\u007fsA\t::s0\u001c3&\"y/AT\n!z2@=&*s";
      f[5] = "\u000b_\u001fCuk\u0000P\u000e\f\u0012s\u0004L\b@7b";
      f[6] = "`!cy\u0004D|;a%\u001ePl8*4\u001aXj=py\u0017Af}q>XEg6i2Xx[;a:\u0013|n=e0\u0013C";
      f[7] = "\u0002]w\u001d/]\u0002]`A#R\u0018\u0016`_#G\u001fg7\u0000u";
      f[8] = "\u0004v,xvX\u0018l.$lL\boe5hD\u000ej?xe]\u0002*-3eY\u001ev.xsD\u0005`$!*}\u0002j%7fA\u000eS\"8`B\u001c";
      f[9] = "1VI\u001e\fg-LKB\u0016s=O\u0000S\u0012{;JZ\u001e\u001fb7\n|E\rz;VfQ\u001dy\u001ftg";
      f[10] = "V2:0\u001bdJ(8l\u0001pZ+s}\u0005x\\.)0\baPn;{\beL280\u001exW$2iGFP.9q\u001e";
      f[11] = "I\u001f7 \u00049I\u001f |\b6ST b\b#T%p?Y";
      f[12] = "dQRB>\u001exKP\u001e$\nhH\u001b\u000f \u0002nMAB-\u001bb\rF\u0015?\u001fnN\u001b%\u001b\u0002eGZ\u001b\u0001\neBR\t>";
      f[13] = " _SmiY _D1eV:\u0014D/eC=e\u0016v5";
      f[14] = "8E7]\fC$_5\u0001\u0016W4\\~\u0010\u0012_2Y$]\u001fF>\u0019\u0017\u001f\u0011T6[#";
      f[15] = ">\u0010='f\u007f\"\n?{|k2\ttj{x4L<lu~$\u0010?']L4\u0003.|fo\u001c\u00034hso#";
      f[16] = int.class;
      g[16] = "java/lang/Integer";
      f[17] = "2C2SfboX6M\t6oTPMr8hLcsh?nOqW\tg}\u0016g\u00142'bN\u000e";
      f[18] = "f2S\u001c\t\u0007&-\u000buXP4M\u001cOR\\%=\u0007\u001e[<a6\u000b\t\u0001E:&V\t1";
      f[19] = "&\bu~\rje_u fjbwj*\u001bptU\rx\u001dme\tt#\r0e9";
      f[20] = "_ue\u0004e[\u001fj=m&\u0001\u0013g[\u0007=\u0000\u0001w;\u0000a\u0012\u001e\n";
      f[21] = "/w\u0014\u0003$.lqL\u0004D*xa\nn5vvq\u000b\u001e.'\u007f\u0011";
      f[22] = "61\u00194\u000eol1\u00119wT\r5S9\u000b?tnCd\u000b\u000f";
      f[23] = "\u001f`l,U7_\u007f4E\u0002a]\u001f8%\rl\\\u007f?y\u001fs!nh&\rqQu9/m";
      f[24] = ";\u0013\u0016\rJK;\u001b\u0000K;E|\u001f\u0000\u0018GCzr@\u0017YI`\u0010\u0003\u0011\u0001N\u0000";
      f[25] = "\u001bH/&K\bZ\u000f  +ZJM\u001c$MY@N8\u001e@OJ\\%E\u0017KU\n25BXV^C";
      f[26] = "k\u0006_5\u001f\u0007+\u0019\u0007\\FG\u0018\u001c\u0019 V<l\u0002\u0007 \u0017E7\u0012Z '";
      f[27] = "\u0004_L\u001bXKH\u0001A\n<FBe\\\u0003ZJU=\u0004\u001eZ[\tD_\u000e\u0007[9";
      f[28] = "5\u0012pP3.z\u0011l\u0007\\.f\u000eW\n1$f7b\f5.f\b\u000bV%-h\u00126\u0017b\"nr";
      f[29] = "^:\u0017\u0014 \u007f\u001dm\u0017JK\u007f\u001aK\u000eG's\u0007\u000bVP-bQr\r@pba";
      f[30] = ")CfBdSjE>E\u0004Qz^BBtM\u0013\u001c\u007fIx\u0001jGo\u0014x1";
      f[31] = "OA\u0013M\u0011\u0002\u000e\bK\u000e\u007f\u0007\u001e\u0015\u001e\u0019(P@EGuC\u0017\rC\u000b\u0005\u0016\u0004\u000e\u0017";
      f[32] = "Z#\u0012\"%^\u00078\u0016<J\fjyA#5\u0001\u00115\u0013g7e['P\".\u001e\u0017u\u0014 J";
      f[33] = ">5dg$ro+8y\u001d*dL0 twa'qi,4";
      f[34] = "\u0010@w\u000b-\u001bG\u001bvXO\t\u0014]@^&\u001a\u0004[cHO]\u0018MrB ]\u0010[43";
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
               var12 = b(96119080696235L, 0L);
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
               var23 = b(96119080696235L, 0L);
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
               var23 = b(96119080696235L, 0L);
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
         if (var8 != 218 && var8 != 'S' && var8 != 'a' && var8 != 246) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 181) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 203) {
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
            } else if (var8 == 'S') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'a') {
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
         throw new RuntimeException("org/rusherhack/client/api/system/IWindowManager" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
