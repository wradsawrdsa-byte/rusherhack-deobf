package org.rusherhack.client.api.ui.window.view;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.system.IWindowManager;
import org.rusherhack.client.api.ui.window.WindowHandlerBase;
import org.rusherhack.client.api.ui.window.WindowViewHandlerBase;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.local.LocalAccess;

public abstract class WindowView extends WindowContent implements INamed {
   public double viewWidth;
   public double viewHeight;
   public List<? extends WindowContent> contentList;
   public String viewName;
   private static boolean ϗ;
   private static final long e = C_D10D50.a(6336073076013183371L, -7462549817143132456L, MethodHandles.lookup().lookupClass()).a(163350538272802L);
   private static final String g;
   private static final Object[] p = new Object[55];
   private static final String[] q = new String[55];

   @Override
   public double getHeight() {
      long var1 = e ^ 132723386469999L;
      long var10001 = -572922912831087665L;
      return this.viewHeight;
   }

   public void setViewWidth(double var1) {
      long var3 = e ^ 139971222619772L;
      long var10002 = -1144721138633485501L;
      this.viewWidth = var1;
   }

   public WindowView(String var1, Window var2, List<? extends WindowContent> var3) {
      long var4 = e ^ 8740150030361L;
      super(var2);
      long var10004 = -8755069852408520812L;
      this.viewName = var1;
      long var10002 = -8756741867169804411L;
      this.contentList = var3;
   }

   public void remove(WindowContent var1) {
      long var2 = e ^ 13740228650831L;
      long var10001 = -7985238552519055560L;
      List var6 = this.getContent();
      long var10002 = -7987009122858808062L;
      var6.remove(var1);
   }

   @Override
   public String getName() {
      long var1 = e ^ 102600621075267L;
      long var10001 = -7123035475649084210L;
      return this.viewName;
   }

   public double getViewHeight() {
      long var1 = e ^ 121498166150087L;
      long var10001 = -745827874050244371L;
      return this.getHeight();
   }

   @Override
   public void tick() {
      long var1 = e ^ 120354509960845L;
      long var10001 = 66893385756313873L;
      var10001 = 63233388280529384L;
      Iterator var5;
      Iterator var10000 = var5 = this.contentList.iterator();

      try {
         while (true) {
            var10001 = 67325196348624344L;
            if (!var10000.hasNext()) {
               return;
            }

            var10001 = 63479112488005254L;
            WindowContent var6 = (WindowContent)var5.next();
            var10001 = 65998028837929783L;
            var6.tick();
            var10000 = var5;
         }
      } catch (class_151 var4) {
         var10001 = 67202759962501100L;
         throw c(var4);
      }
   }

   public double getViewWidth() {
      long var1 = e ^ 102109765731330L;
      long var10001 = -5592819555829063977L;
      return this.getWidth();
   }

   public WindowView(Window var1, List<? extends WindowContent> var2) {
      long var3 = e ^ 114893318466121L;
      this(g, var1, var2);
   }

   @Override
   public double getWidth() {
      long var1 = e ^ 41609580791421L;
      long var10001 = 8078464503531328322L;
      return this.viewWidth;
   }

   @Override
   public void mouseReleased(double var1, double var3, int var5) {
      long var6 = e ^ 66300028782463L;
      long var10001 = 3539818400407501027L;
      var10001 = 3536160601415741466L;
      Iterator var10;
      Iterator var10000 = var10 = this.contentList.iterator();

      try {
         while (true) {
            var10001 = 3539124324045765674L;
            if (!var10000.hasNext()) {
               return;
            }

            var10001 = 3536404122317823860L;
            WindowContent var11 = (WindowContent)var10.next();
            long var10004 = 3537951390108768460L;
            var11.mouseReleased(var1, var3, var5);
            var10000 = var10;
         }
      } catch (class_151 var9) {
         var10001 = 3538863623462432286L;
         throw c(var9);
      }
   }

   public void setViewHeight(double var1) {
      long var3 = e ^ 127974510183613L;
      long var10002 = 8277226299587612957L;
      this.viewHeight = var1;
   }

   @Override
   public boolean mouseScrolled(double param1, double param3, double param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/ui/window/view/WindowView.e J
      // 03: ldc2_w 43608903057172
      // 06: lxor
      // 07: lstore 7
      // 09: aload 0
      // 0a: astore 11
      // 0c: bipush 3
      // 0d: bipush 2
      // 0e: ishr
      // 0f: bipush 1
      // 10: dup
      // 11: pop2
      // 12: istore 10
      // 14: ldc2_w -3928953776824175388
      // 17: lload 7
      // 19: pop2
      // 1a: pop2
      // 1b: invokestatic org/rusherhack/client/api/ui/window/view/WindowView.ɽ ()Z
      // 1e: aload 11
      // 20: ldc2_w -3930254954284400504
      // 23: lload 7
      // 25: pop2
      // 26: pop2
      // 27: getfield org/rusherhack/client/api/ui/window/view/WindowView.contentList Ljava/util/List;
      // 2a: ldc2_w -3928848954068105103
      // 2d: lload 7
      // 2f: pop2
      // 30: pop2
      // 31: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 36: astore 0
      // 37: istore 9
      // 39: aload 0
      // 3a: ldc2_w -3929842335684770751
      // 3d: lload 7
      // 3f: pop2
      // 40: pop2
      // 41: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 46: ifeq a5
      // 49: aload 0
      // 4a: ldc2_w -3929162844775520481
      // 4d: lload 7
      // 4f: pop2
      // 50: pop2
      // 51: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 56: checkcast org/rusherhack/client/api/ui/window/content/WindowContent
      // 59: dload 1
      // 5a: dload 3
      // 5b: dload 5
      // 5d: ldc2_w -3929015307451368594
      // 60: lload 7
      // 62: pop2
      // 63: pop2
      // 64: invokeinterface org/rusherhack/core/interfaces/IScrollable.mouseScrolled (DDD)Z 7
      // 69: iload 9
      // 6b: ifeq a7
      // 6e: iload 9
      // 70: ifeq 9e
      // 73: goto 84
      // 76: ldc2_w -3929520062624344459
      // 79: lload 7
      // 7b: pop2
      // 7c: pop2
      // 7d: checkcast net/minecraft/class_151
      // 80: invokestatic org/rusherhack/client/api/ui/window/view/WindowView.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 83: athrow
      // 84: ifeq 39
      // 87: goto 98
      // 8a: ldc2_w -3929520062624344459
      // 8d: lload 7
      // 8f: pop2
      // 90: pop2
      // 91: checkcast net/minecraft/class_151
      // 94: invokestatic org/rusherhack/client/api/ui/window/view/WindowView.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 97: athrow
      // 98: bipush 3
      // 99: bipush 5
      // 9a: iand
      // 9b: dup
      // 9c: dup
      // 9d: pop2
      // 9e: istore 10
      // a0: iload 9
      // a2: ifne 39
      // a5: iload 10
      // a7: ireturn
   }

   public List<WindowContent> getContent() {
      long var1 = e ^ 119437596565881L;
      long var10001 = 1664545123578420965L;
      return this.contentList;
   }

   @Override
   public void unfocus() {
      long var1 = e ^ 16626318196707L;
      long var10001 = 685608477658054783L;
      var10001 = 688703328795609222L;
      Iterator var5;
      Iterator var10000 = var5 = this.contentList.iterator();

      try {
         while (true) {
            var10001 = 684913838655603894L;
            if (!var10000.hasNext()) {
               return;
            }

            var10001 = 689023820867774440L;
            WindowContent var6 = (WindowContent)var5.next();
            var10001 = 685931726497034071L;
            var6.unfocus();
            var10000 = var5;
         }
      } catch (class_151 var4) {
         var10001 = 684726247546656386L;
         throw c(var4);
      }
   }

   @Override
   public boolean mouseClicked(double var1, double var3, int var5) {
      long var6 = e ^ 57385446862603L;
      return d<"o">(d<"o">(this, -2779959087985426284L, var6), this, var1, var3, var5, -2780630474772120749L, var6);
   }

   @Override
   public boolean keyTyped(int param1, int param2, int param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/ui/window/view/WindowView.e J
      // 03: ldc2_w 116304183500126
      // 06: lxor
      // 07: lstore 4
      // 09: aload 0
      // 0a: astore 8
      // 0c: ldc2_w 3113046400142726830
      // 0f: lload 4
      // 11: pop2
      // 12: pop2
      // 13: invokestatic org/rusherhack/client/api/ui/window/view/WindowView.ɽ ()Z
      // 16: bipush 5
      // 17: bipush 3
      // 18: ishr
      // 19: bipush 1
      // 1a: dup
      // 1b: pop2
      // 1c: istore 7
      // 1e: istore 6
      // 20: aload 8
      // 22: ldc2_w 3116107895843791554
      // 25: lload 4
      // 27: pop2
      // 28: pop2
      // 29: getfield org/rusherhack/client/api/ui/window/view/WindowView.contentList Ljava/util/List;
      // 2c: ldc2_w 3113010847786265147
      // 2f: lload 4
      // 31: pop2
      // 32: pop2
      // 33: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 38: astore 0
      // 39: aload 0
      // 3a: ldc2_w 3115412707085395467
      // 3d: lload 4
      // 3f: pop2
      // 40: pop2
      // 41: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 46: ifeq a4
      // 49: aload 0
      // 4a: ldc2_w 3112692522537321813
      // 4d: lload 4
      // 4f: pop2
      // 50: pop2
      // 51: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 56: checkcast org/rusherhack/client/api/ui/window/content/WindowContent
      // 59: iload 1
      // 5a: iload 2
      // 5b: iload 3
      // 5c: ldc2_w 3115646677935415244
      // 5f: lload 4
      // 61: pop2
      // 62: pop2
      // 63: invokeinterface org/rusherhack/core/interfaces/ITypeable.keyTyped (III)Z 4
      // 68: iload 6
      // 6a: ifeq a6
      // 6d: iload 6
      // 6f: ifeq 9d
      // 72: goto 83
      // 75: ldc2_w 3115862282427872319
      // 78: lload 4
      // 7a: pop2
      // 7b: pop2
      // 7c: checkcast net/minecraft/class_151
      // 7f: invokestatic org/rusherhack/client/api/ui/window/view/WindowView.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 82: athrow
      // 83: ifeq 39
      // 86: goto 97
      // 89: ldc2_w 3115862282427872319
      // 8c: lload 4
      // 8e: pop2
      // 8f: pop2
      // 90: checkcast net/minecraft/class_151
      // 93: invokestatic org/rusherhack/client/api/ui/window/view/WindowView.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 96: athrow
      // 97: bipush 4
      // 98: bipush 5
      // 99: ixor
      // 9a: dup
      // 9b: dup
      // 9c: pop2
      // 9d: istore 7
      // 9f: iload 6
      // a1: ifne 39
      // a4: iload 7
      // a6: ireturn
   }

   public void setContentList(List<? extends WindowContent> var1) {
      long var2 = e ^ 131481418356057L;
      long var10002 = 7149954571043367621L;
      this.contentList = var1;
   }

   public abstract void renderViewContent(double var1, double var3);

   @Override
   public boolean charTyped(char param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/ui/window/view/WindowView.e J
      // 03: ldc2_w 54951518811420
      // 06: lxor
      // 07: lstore 2
      // 08: aload 0
      // 09: astore 6
      // 0b: ldc2_w 251900839155119664
      // 0e: lload 2
      // 0f: pop2
      // 10: pop2
      // 11: invokestatic org/rusherhack/client/api/ui/window/view/WindowView.Ť ()Z
      // 14: bipush 3
      // 15: bipush 2
      // 16: ishr
      // 17: bipush 1
      // 18: dup
      // 19: pop2
      // 1a: istore 5
      // 1c: aload 6
      // 1e: ldc2_w 251352354002438784
      // 21: lload 2
      // 22: pop2
      // 23: pop2
      // 24: getfield org/rusherhack/client/api/ui/window/view/WindowView.contentList Ljava/util/List;
      // 27: ldc2_w 248255303797555833
      // 2a: lload 2
      // 2b: pop2
      // 2c: pop2
      // 2d: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 32: astore 0
      // 33: istore 4
      // 35: aload 0
      // 36: ldc2_w 251765505178275401
      // 39: lload 2
      // 3a: pop2
      // 3b: pop2
      // 3c: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 41: ifeq 99
      // 44: aload 0
      // 45: ldc2_w 247937015047466263
      // 48: lload 2
      // 49: pop2
      // 4a: pop2
      // 4b: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 50: checkcast org/rusherhack/client/api/ui/window/content/WindowContent
      // 53: iload 1
      // 54: ldc2_w 248724023106431698
      // 57: lload 2
      // 58: pop2
      // 59: pop2
      // 5a: invokeinterface org/rusherhack/core/interfaces/ITypeable.charTyped (C)Z 2
      // 5f: iload 4
      // 61: ifne 9b
      // 64: iload 4
      // 66: ifne 92
      // 69: goto 79
      // 6c: ldc2_w 252091634570730621
      // 6f: lload 2
      // 70: pop2
      // 71: pop2
      // 72: checkcast net/minecraft/class_151
      // 75: invokestatic org/rusherhack/client/api/ui/window/view/WindowView.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 78: athrow
      // 79: ifeq 35
      // 7c: goto 8c
      // 7f: ldc2_w 252091634570730621
      // 82: lload 2
      // 83: pop2
      // 84: pop2
      // 85: checkcast net/minecraft/class_151
      // 88: invokestatic org/rusherhack/client/api/ui/window/view/WindowView.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 8b: athrow
      // 8c: bipush 4
      // 8d: bipush 5
      // 8e: ixor
      // 8f: dup
      // 90: dup
      // 91: pop2
      // 92: istore 5
      // 94: iload 4
      // 96: ifeq 35
      // 99: iload 5
      // 9b: ireturn
   }

   public WindowViewHandlerBase getViewHandler() {
      long var1 = e ^ 19016313850929L;
      long var10000 = -407599926502894189L;
      IWindowManager var3 = RusherHackAPI.getWindowManager();
      long var10001 = -407839276949570938L;
      WindowHandlerBase var4 = var3.getWindowHandler();
      var10001 = -409557148792560565L;
      return var4.getViewHandler();
   }

   @Override
   public void renderContent(double var1, double var3, WindowView var5) {
      long var6 = e ^ 65535448475639L;
      var5 = this;
      synchronized (d<"o">(this, 5879040559784011648L, var6)) {
         IRenderer2D var8;
         d<"o">(
            var8 = d<"o">(var5, 5880344255493375304L, var6),
            d<"o">(var5, 5880433343897711571L, var6),
            d<"o">(var5, 5879717044287978697L, var6),
            d<"o">(var5, 5879228836092296482L, var6),
            d<"o">(var5, 5878917814845056221L, var6),
            5878789536553181261L,
            var6
         );
         d<"o">(d<"o">(var5, 5879333158432671848L, var6), var5, var1, var3, 5880047035514101070L, var6);
         d<"o">(var8, 5880495141346281402L, var6);
      }
   }

   public void add(WindowContent var1) {
      long var2 = e ^ 139255549256037L;
      long var10001 = -2953014446183571182L;
      List var6 = this.getContent();
      long var10002 = -2952893886214889382L;
      var6.add(var1);
   }

   public WindowHandlerBase getHandler() {
      long var1 = e ^ 37480071067769L;
      long var10000 = 5629457047669072347L;
      IWindowManager var3 = RusherHackAPI.getWindowManager();
      long var10001 = 5629256592424980174L;
      return var3.getWindowHandler();
   }

   public static void ӷ(boolean var0) {
      ϗ = var0;
   }

   public static boolean ɽ() {
      return ϗ;
   }

   public static boolean Ť() {
      boolean var0 = ɽ();

      try {
         return !var0;
      } catch (class_151 var1) {
         throw c(var1);
      }
   }

   static {
      long var3 = e ^ 129565408230045L;
      b();
      long var10000 = -3679195545815338643L;
      if (!ɽ()) {
         long var10001 = -3675417304394585096L;
         ӷ(true);
      }

      Cipher var0;
      Cipher var5 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var3 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)((int)(var3 << var1 * 8 >>> 56));
      }

      var5.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var2 = var0.doFinal("\u009d\u008fjA9¬\u0087º".getBytes("ISO-8859-1"));
      String var7 = a(var2).intern();
      byte var6 = -1;
      g = var7;
   }

   private static class_151 c(class_151 var0) {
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

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (q[var4] != null) {
         return var4;
      } else {
         Object var5 = p[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 50;
               case 1 -> 61;
               case 2 -> 38;
               case 3 -> 10;
               case 4 -> 24;
               case 5 -> 18;
               case 6 -> 56;
               case 7 -> 12;
               case 8 -> 0;
               case 9 -> 47;
               case 10 -> 22;
               case 11 -> 28;
               case 12 -> 2;
               case 13 -> 55;
               case 14 -> 14;
               case 15 -> 51;
               case 16 -> 31;
               case 17 -> 16;
               case 18 -> 36;
               case 19 -> 5;
               case 20 -> 57;
               case 21 -> 1;
               case 22 -> 48;
               case 23 -> 52;
               case 24 -> 4;
               case 25 -> 49;
               case 26 -> 6;
               case 27 -> 54;
               case 28 -> 63;
               case 29 -> 21;
               case 30 -> 46;
               case 31 -> 33;
               case 32 -> 8;
               case 33 -> 11;
               case 34 -> 30;
               case 35 -> 23;
               case 36 -> 19;
               case 37 -> 25;
               case 38 -> 32;
               case 39 -> 42;
               case 40 -> 45;
               case 41 -> 41;
               case 42 -> 20;
               case 43 -> 9;
               case 44 -> 26;
               case 45 -> 59;
               case 46 -> 34;
               case 47 -> 13;
               case 48 -> 53;
               case 49 -> 27;
               case 50 -> 39;
               case 51 -> 40;
               case 52 -> 60;
               case 53 -> 62;
               case 54 -> 3;
               case 55 -> 15;
               case 56 -> 37;
               case 57 -> 43;
               case 58 -> 17;
               case 59 -> 35;
               case 60 -> 29;
               case 61 -> 7;
               case 62 -> 58;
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

            q[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      p[0] = "\u0006K[\r\u000f8\u001aQYQ\u0015,\nR\u0012@\u0011$\fWH\r\u001c=\u0000\u0017IJS:\u0000WXL\nc\u001fPYTS\u001a\u0000WXL\n\u001b\u0000\\K";
      p[1] = double.class;
      q[1] = "java/lang/Double";
      p[2] = "xON+pNxOYw|Ab\u0004Yi|Teu\u000b0,";
      p[3] = "_\u0019\nO\u001b:A\u0011\u0010\u0000y&F\f";
      p[4] = "\u001e\u000bF\u0002C%\u0000\u0003\\M$$\u0011\u0018Q\u0017\u0002\"";
      p[5] = "#X\u0003m[B(W\u0012\":L#\\\u0016x";
      p[6] = "p.tA~yl4v\u001ddm|7=\fc~zrz\u0001xim:r\fi\u007f1\u0015P\u0003eot=q\u0003i";
      p[7] = int.class;
      q[7] = "java/lang/Integer";
      p[8] = void.class;
      q[8] = "java/lang/Void";
      p[9] = boolean.class;
      q[9] = "java/lang/Boolean";
      p[10] = "tR[=9>hHYa#*xK\u0012p$9~\u000eU}?.iF]p.85iop9$wL]q'.";
      p[11] = "2\u001b@l\u001d^9\u0014Q#`F*\u0013Xj";
      p[12] = "\u0000GZmet\u001c]X1\u007f`\f^\u0013 xs\n\u001bT-cd\u001dS\\ rrA|i:gd\u000eWQ&";
      p[13] = char.class;
      q[13] = "java/lang/Character";
      p[14] = "ZGzp\u000e?F]x,\u0014+V^3=\u0010#P[ip\u001d:\\\u001bh7R=\\[y1\u000bdb\\s:\u0013=c\\x)4+[Qq;\u000e\bTFx";
      p[15] = "Iz\\Lv*U`^\u0010l>Ec\u0015\u0001k-C&R\fp:TnZ\u0001a,\bAo\u000bg4GjW\u0007";
      p[16] = "\u0000\u0016{F\u0019|\u001c\fy\u001a\u0003h\f\u000f2\u000b\u0007`\n\nhF\ny\u0006Jo\u0011\u0018}\n\t2!<`\u0001\u0000s\u001f&h\u0001\u0005{\r\u0019";
      p[17] = "M7\u0006\tmAQ-\u0004UwUA.ODs]G+\u0015\t~DKk\u0014N1CK+\u0005Hh\u001au,\u000fCpCj$\u000fCsQP\u0007\u0000Tz";
      p[18] = "Z\u0013ucd\u0016F\tw?~\u0002V\n<.z\nP\u000ffcw\u0013\\O@8e\u000bP\u0013Z,u\bt1[";
      p[19] = "XT^3noDN\\ot{TM\u0017~psRHM3}j^\bLt2m^H]rk4TIWiytC\bntr~XQzrrnRHM";
      p[20] = "v(qGyNj2s\u001bcZz18\ngR|4bGjKptd\fe_|(8 Y^w>s\u001bnI+\u001e";
      p[21] = "(\u0007W&Lt4\u001dUzV`$\u001e\u001ekRh\"\u001bD&_q.[BmPe\"\u0007\u001eAmb.\u0006CgL`%\u0019U";
      p[22] = "\u00179|L|\u007fD9*\rE \u0016!\u00100=?E\"$R/ @]";
      p[23] = "Y+fFBH\u0019$&\u0004&\u001c\t0 `W\u000f\u00045Z\rK\nP)aG\u001dOPYd]\u001f\f\u0013c1\u0007GKi";
      p[24] = "JtzYst\u0019t,\u0018J+Kl\u0017%24\u0018o\"G +\u001d\u0010";
      p[25] = ")\u0012N)\u0014iz\u0012\u0018h-6(\n)8K5(\f\u001e/-5;\r\u00185W&#\u0011\u000fU";
      p[26] = "V`w\u0003UM\u0014*5\u0002:Y\u0000*s>\u0001BQ&e\u0005WF\f3\u000f";
      p[27] = "6.\tx\u000b\u001fcdVfz\u001d?f=l\u001b\u001e#y\u001cM\u001d\u0015X#\u0017l\u001d\u0006%u_v\u0019e";
      p[28] = "?\u0001u\u0011J'rDwC/>gAp\u0016t0z[o\u001fB7\u0000D{EP>bVd@/#p\u0002t\u001eM1o\u0007\u000b\u0003_e\u007fYi\u0011@`\u0000\u0002jBT!:W0\u001a\u0013[";
      p[29] = "\u0002\u001fx\u007fQqW\u001bo)hr\u0002Dl \u0005H\u0006Dl)\u0012L\nO\u007f\u000f\u000ft\u0017Of8h(R\u001cpx\u0002*Q\u0018\u0000<\u0018,\u0014Gb.\u0007)kZpz\u0017w\tHo\u007fh/\u001aIg'\u0015yRScD";
      p[30] = "@\u0010MX\u0013r\u001dLN\u000f}k\u0006@[\u000f\u0001m\u0000-\u001a\\\u00057\u0015_X\u0016G6z";
      p[31] = "\u00017<DXi\u0003484ȑ\u0003\u0005o;O\u001e9P5c\bd";
      p[32] = "+\u0010\u001c$\u0004riZ^%k`yQ\"t\u001b|\u0010\u0014\u0005 \u0010z*A_xW\u0000";
      p[33] = ":#y\u001c\u001evo'nJ'u:xmCJK2s~b@h(sJCF~0sm'\u001d,mn=M\u001f/i\u001eyW\u0019j6|kH\u001c\u0015+n?XBw9q:'\u001a\u007fjs}IX|>w\u0001\u0019F,(d;L\u001cto\u001e";
      p[34] = "j\u0015T\u001abPh\u0016PjĲ:nMS\u0011$\u0000;\u0017\u000bV^";
      p[35] = "gnz\u0007+M2$%\u0019ZLb?n\u0003=MC9ex\"G7!p\u001a0X2^m\bdHl<\u007f\u0017a7q.+\u0007?Uc1.x\"G7!p\u001a0X2^(\t1Pj#~A+T\t";
      p[36] = ",|\b;1[lsHyU\u0007q\u007fh0-\tp\u000e\t+l\t``K(8\r\u001c3^x8\u0018rq],<d!d\r,)\ncgY(UZ}7O;o\u000f'o\bA";
      p[37] = "\u0015:QU\u001e\t\u00179U%ӝc\u0011bV^XYD8\u000e\u0019\"^^h\bF_\b\u0016r\f%";
      p[38] = "&g\u0001$)B$d\u0005TkIq!\u007f9tG|\"?,e\u0016c;]>z\u0013";
      p[39] = "\u00124-w\u000fj\u00107)\u0007X\u0000\u0011o/6V?\u0012sxz39J1\"b\f:Vfn\u0007";
      p[40] = "[D[z]R\u0006\u0018X-3C\r\u00157\u007fN\u0016\u001d\u0013\f)JK\by\t%\nQ\u001bC\\\u007fR\u0016a";
      p[41] = "`>~\u0005\u001fsb=zuLt&X!\u0019_yZ\u007f0K\\|8m/N#";
      p[42] = "x\u0019\u0018_2\u000bz\u001a\u001c/e\u0006$\\KIr%#[Z/4\\.\u001eHWi\u0000-I";
      p[43] = "\u0013\u0010Eb\u0004\u0010\u0011\u0013A\u0012W\u0017Uw\u001a\u007fG:@O\u0017vU\u0000)@Fj\u0003CJ\u0015B}Uz";
      p[44] = "/c9>\u0004]-`=NFVx%X/TKuZ\u007f>\u0006Hp8m!\u0003";
      p[45] = "qI3\u001c\u0005esJ7lVb70`\rVo7pu\u001c\u0007p.\u0012g\u0003\u0002\u000f";
      p[46] = "\u001b2&#YOOs${!\u001a\u001dr@\"L\n0gx/E\u0018\n\u000ew~YNIm\"zN\u0018p";
      p[47] = "\u0001!\u001b \u0003\n\u0003\"\u001fPP\rGSB6C\r]d%j\u0002\f\u0005v]7^\u000fR\u0018";
      p[48] = "<]cL!,k]nCO gKyD\u0015(d[kR\")\u0000Nr\u00170 b\\m\u0012O=p\b}L-/o\r\u0002\u0014%|mJlV&(i6?X$\"cKi\u0010>&\u0000";
      p[49] = "HcEU\u0015!\u0018;@Pd/O${\u000e\u0002,E'd\u0006\u0002,F5^o\u000f|\u001a8\\U[=\u0018`$";
      p[50] = "=8\u0007|~^5zMt@V;8b$&U1;x,&P9)GE*\u00027~L$zZ2{=";
      p[51] = "30RW?]13V'}Vdv*NfZ\t6\u001dEzUfj\u0001\u0016\u007f";
      p[52] = "O[\u001f7tq\u0012\u0007\u001c`\u001as\u0018\u0003\u0014ww\tN\u001bOup2\u0018\u001f\u0012`\u001a7\u0014_\bs bN\u0007O\t";
      p[53] = "D\u0003\f\nv/I\n\u001a\r\u000b8L\n\u0014c65F\u0006\u0014\u001e`}\\\u0002w";
      p[54] = "`\u0012Gw\u000bs3\u0012\u001162>j\u0018\u001d`O8\fK\u000b`U q\u001dCzQC";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = p[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(q[var4]);
            p[var4] = var5;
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
      Object var5 = p[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = q[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               p[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     p[var4] = var13;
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
               var12 = f(389690421427378L, 0L);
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
      Object var5 = p[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = q[var4];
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
               p[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f(389690421427378L, 0L);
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
                     p[var4] = var19;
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
               var23 = f(389690421427378L, 0L);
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
         if (var8 != 213 && var8 != 232 && var8 != 'i' && var8 != 'F') {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'o') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'P') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 213) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 232) {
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

   private static Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = b(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/api/ui/window/view/WindowView" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
