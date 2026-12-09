package org.rusherhack.client.api.ui.window.view;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.utils.objects.Scrollbar;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.animation.Easing;
import org.rusherhack.local.LocalAccess;

public class ScrollableView extends SimpleView {
   public boolean isDraggingScrollbarGrip;
   public double prevMax;
   public final Scrollbar scrollbar;
   public double dragDeltaY;
   private static final long c = C_D10D50.a(5557071039238532119L, 6121037945735743404L, MethodHandles.lookup().lookupClass()).a(93959901993636L);
   private static final long[] k;
   private static final Long[] l;
   private static final Map m = new HashMap(13);
   private static final Object[] t = new Object[40];
   private static final String[] u = new String[40];

   public boolean shouldAutoJumpToBottom() {
      int var10000 = 2 & 5;
      boolean var10002 = true;
      return (boolean)var10000;
   }

   public Scrollbar getScrollbar() {
      long var1 = c ^ 124490911867045L;
      long var10001 = 8336505134507684920L;
      return this.scrollbar;
   }

   @Override
   public void mouseReleased(double var1, double var3, int var5) {
      long var6 = c ^ 129848409661959L;
      int var10003 = 3 ^ 3;
      boolean var10005 = true;
      long var10004 = 3538929319358690107L;
      this.isDraggingScrollbarGrip = (boolean)var10003;
      super.mouseReleased(var1, var3, var5);
   }

   @Override
   public double getTopOffset() {
      long var1 = c ^ 31843282850049L;
      long var10001 = 150125733107762588L;
      var10001 = 150064995086913363L;
      return -this.scrollbar.getScrollOffset();
   }

   public void scrollToBottom() {
      long var1 = c ^ 7618436593792L;
      long var10001 = -1471364236134335362L;
      double var5 = this.getContentHeight();
      long var10003 = -1469817824241400418L;
      double var3 = var5 - this.getHeight();
      var10001 = -1471480170485617635L;
      int var7 = 5 >> 2;
      int var8 = 5 >> 2;
      long var10004 = -1469456684498205017L;
      this.scrollbar.clamp((boolean)var7, var3, var3);
   }

   public void scrollToTop() {
      long var1 = c ^ 35641404815163L;
      long var10001 = -2004271075497778266L;
      int var3 = 5 >> 2;
      int var10003 = 5 >> 2;
      long var10004 = -2008510420727871204L;
      this.scrollbar.clamp((boolean)var3, 0.0, 0.0);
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
      // 000: getstatic org/rusherhack/client/api/ui/window/view/ScrollableView.c J
      // 003: ldc2_w 120935018650220
      // 006: lxor
      // 007: lstore 7
      // 009: ldc2_w -3928319296409088289
      // 00c: lload 7
      // 00e: pop2
      // 00f: pop2
      // 010: invokestatic org/rusherhack/client/api/ui/window/view/WindowView.Ť ()Z
      // 013: istore 9
      // 015: aload 0
      // 016: astore 10
      // 018: aload 10
      // 01a: dload 1
      // 01b: dload 3
      // 01c: dload 5
      // 01e: invokespecial org/rusherhack/client/api/ui/window/view/SimpleView.mouseScrolled (DDD)Z
      // 021: dup
      // 022: istore 0
      // 023: iload 9
      // 025: ifne 114
      // 028: ifne 113
      // 02b: goto 03c
      // 02e: ldc2_w -3929554904588981073
      // 031: lload 7
      // 033: pop2
      // 034: pop2
      // 035: checkcast net/minecraft/class_151
      // 038: invokestatic org/rusherhack/client/api/ui/window/view/ScrollableView.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 03b: athrow
      // 03c: aload 10
      // 03e: dload 1
      // 03f: dload 3
      // 040: ldc2_w -3928951631904724494
      // 043: lload 7
      // 045: pop2
      // 046: pop2
      // 047: invokevirtual org/rusherhack/client/api/ui/window/content/WindowContent.isHovered (DD)Z
      // 04a: iload 9
      // 04c: ifne 114
      // 04f: goto 060
      // 052: ldc2_w -3929554904588981073
      // 055: lload 7
      // 057: pop2
      // 058: pop2
      // 059: checkcast net/minecraft/class_151
      // 05c: invokestatic org/rusherhack/client/api/ui/window/view/ScrollableView.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 05f: athrow
      // 060: ifeq 113
      // 063: goto 074
      // 066: ldc2_w -3929554904588981073
      // 069: lload 7
      // 06b: pop2
      // 06c: pop2
      // 06d: checkcast net/minecraft/class_151
      // 070: invokestatic org/rusherhack/client/api/ui/window/view/ScrollableView.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 073: athrow
      // 074: aload 10
      // 076: ldc2_w -3928358674580252505
      // 079: lload 7
      // 07b: pop2
      // 07c: pop2
      // 07d: invokevirtual org/rusherhack/client/api/ui/window/view/ScrollableView.canScroll ()Z
      // 080: iload 9
      // 082: ifne 114
      // 085: goto 096
      // 088: ldc2_w -3929554904588981073
      // 08b: lload 7
      // 08d: pop2
      // 08e: pop2
      // 08f: checkcast net/minecraft/class_151
      // 092: invokestatic org/rusherhack/client/api/ui/window/view/ScrollableView.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 095: athrow
      // 096: ifeq 113
      // 099: goto 0aa
      // 09c: ldc2_w -3929554904588981073
      // 09f: lload 7
      // 0a1: pop2
      // 0a2: pop2
      // 0a3: checkcast net/minecraft/class_151
      // 0a6: invokestatic org/rusherhack/client/api/ui/window/view/ScrollableView.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0a9: athrow
      // 0aa: aload 10
      // 0ac: dup
      // 0ad: ldc2_w -3929342827220480271
      // 0b0: lload 7
      // 0b2: pop2
      // 0b3: pop2
      // 0b4: getfield org/rusherhack/client/api/ui/window/view/ScrollableView.scrollbar Lorg/rusherhack/client/api/utils/objects/Scrollbar;
      // 0b7: dload 5
      // 0b9: dneg
      // 0ba: ldc2_w 20.0
      // 0bd: dmul
      // 0be: bipush 3
      // 0bf: bipush 2
      // 0c0: ishr
      // 0c1: bipush 1
      // 0c2: dup
      // 0c3: pop2
      // 0c4: ldc2_w -3929530499295015287
      // 0c7: lload 7
      // 0c9: pop2
      // 0ca: pop2
      // 0cb: invokevirtual org/rusherhack/client/api/utils/objects/Scrollbar.scroll (DZ)V
      // 0ce: ldc2_w -3929342827220480271
      // 0d1: lload 7
      // 0d3: pop2
      // 0d4: pop2
      // 0d5: getfield org/rusherhack/client/api/ui/window/view/ScrollableView.scrollbar Lorg/rusherhack/client/api/utils/objects/Scrollbar;
      // 0d8: bipush 3
      // 0d9: bipush 1
      // 0da: ishr
      // 0db: dup
      // 0dc: dup
      // 0dd: pop2
      // 0de: dconst_0
      // 0df: aload 10
      // 0e1: ldc2_w -3929178376944181614
      // 0e4: lload 7
      // 0e6: pop2
      // 0e7: pop2
      // 0e8: invokevirtual org/rusherhack/client/api/ui/window/view/ScrollableView.getContentHeight ()D
      // 0eb: aload 10
      // 0ed: ldc2_w -3929879505452472462
      // 0f0: lload 7
      // 0f2: pop2
      // 0f3: pop2
      // 0f4: invokevirtual org/rusherhack/client/api/ui/window/view/WindowView.getHeight ()D
      // 0f7: dsub
      // 0f8: ldc2_w -3929641367872052149
      // 0fb: lload 7
      // 0fd: pop2
      // 0fe: pop2
      // 0ff: invokevirtual org/rusherhack/client/api/utils/objects/Scrollbar.clamp (ZDD)V
      // 102: goto 113
      // 105: ldc2_w -3929554904588981073
      // 108: lload 7
      // 10a: pop2
      // 10b: pop2
      // 10c: checkcast net/minecraft/class_151
      // 10f: invokestatic org/rusherhack/client/api/ui/window/view/ScrollableView.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 112: athrow
      // 113: iload 0
      // 114: ireturn
   }

   public void setDraggingGrip(boolean var1, double var2) {
      long var4 = c ^ 127639629280092L;
      long var10004 = 2326055853825778272L;
      this.isDraggingScrollbarGrip = var1;
      long var10002 = 2325552721373841717L;
      this.dragDeltaY = var2;
   }

   public boolean canScroll() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/ui/window/view/ScrollableView.c J
      // 03: ldc2_w 93858537921328
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -4024156590482772254
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/api/ui/window/view/WindowView.ɽ ()Z
      // 11: istore 3
      // 12: aload 0
      // 13: ldc2_w -4024817610322042930
      // 16: lload 1
      // 17: pop2
      // 18: pop2
      // 19: invokevirtual org/rusherhack/client/api/ui/window/view/ScrollableView.getContentHeight ()D
      // 1c: aload 0
      // 1d: ldc2_w -4023267213758241234
      // 20: lload 1
      // 21: pop2
      // 22: pop2
      // 23: invokevirtual org/rusherhack/client/api/ui/window/view/WindowView.getHeight ()D
      // 26: dcmpl
      // 27: iload 3
      // 28: ifeq 56
      // 2b: ifle 52
      // 2e: goto 3e
      // 31: ldc2_w -4023031673338171917
      // 34: lload 1
      // 35: pop2
      // 36: pop2
      // 37: checkcast net/minecraft/class_151
      // 3a: invokestatic org/rusherhack/client/api/ui/window/view/ScrollableView.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3d: athrow
      // 3e: bipush 5
      // 3f: bipush 2
      // 40: ishr
      // 41: dup
      // 42: dup
      // 43: pop2
      // 44: ireturn
      // 45: ldc2_w -4023031673338171917
      // 48: lload 1
      // 49: pop2
      // 4a: pop2
      // 4b: checkcast net/minecraft/class_151
      // 4e: invokestatic org/rusherhack/client/api/ui/window/view/ScrollableView.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 51: athrow
      // 52: bipush 0
      // 53: bipush 1
      // 54: dup
      // 55: pop2
      // 56: ireturn
   }

   public boolean isDraggingScrollbarGrip() {
      long var1 = c ^ 132304050421382L;
      long var10001 = 7898683982234955706L;
      return this.isDraggingScrollbarGrip;
   }

   @Override
   public void renderViewContent(double param1, double param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/api/ui/window/view/ScrollableView.c J
      // 003: ldc2_w 83663459453965
      // 006: lxor
      // 007: lstore 5
      // 009: ldc2_w 2241186969121847775
      // 00c: lload 5
      // 00e: pop2
      // 00f: pop2
      // 010: invokestatic org/rusherhack/client/api/ui/window/view/WindowView.ɽ ()Z
      // 013: istore 7
      // 015: aload 0
      // 016: astore 10
      // 018: aload 10
      // 01a: ldc2_w 2241069677512182003
      // 01d: lload 5
      // 01f: pop2
      // 020: pop2
      // 021: invokevirtual org/rusherhack/client/api/ui/window/view/ScrollableView.getContentHeight ()D
      // 024: aload 10
      // 026: dup_x2
      // 027: ldc2_w 2240367655652503827
      // 02a: lload 5
      // 02c: pop2
      // 02d: pop2
      // 02e: invokevirtual org/rusherhack/client/api/ui/window/view/WindowView.getHeight ()D
      // 031: dsub
      // 032: dstore 8
      // 034: ldc2_w 2240833758981822608
      // 037: lload 5
      // 039: pop2
      // 03a: pop2
      // 03b: getfield org/rusherhack/client/api/ui/window/view/ScrollableView.scrollbar Lorg/rusherhack/client/api/utils/objects/Scrollbar;
      // 03e: ldc2_w 2240949489751315039
      // 041: lload 5
      // 043: pop2
      // 044: pop2
      // 045: invokevirtual org/rusherhack/client/api/utils/objects/Scrollbar.getScrollOffset ()D
      // 048: aload 10
      // 04a: ldc2_w 2241016259171572708
      // 04d: lload 5
      // 04f: pop2
      // 050: pop2
      // 051: getfield org/rusherhack/client/api/ui/window/view/ScrollableView.prevMax D
      // 054: aload 10
      // 056: ldc2_w 2240367655652503827
      // 059: lload 5
      // 05b: pop2
      // 05c: pop2
      // 05d: invokevirtual org/rusherhack/client/api/ui/window/view/WindowView.getHeight ()D
      // 060: ldc2_w 2.0
      // 063: ddiv
      // 064: dsub
      // 065: dcmpl
      // 066: iload 7
      // 068: ifeq 097
      // 06b: iflt 096
      // 06e: goto 07f
      // 071: ldc2_w 2240060638356290254
      // 074: lload 5
      // 076: pop2
      // 077: pop2
      // 078: checkcast net/minecraft/class_151
      // 07b: invokestatic org/rusherhack/client/api/ui/window/view/ScrollableView.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 07e: athrow
      // 07f: bipush 3
      // 080: bipush 5
      // 081: iand
      // 082: dup
      // 083: dup
      // 084: pop2
      // 085: goto 09a
      // 088: ldc2_w 2240060638356290254
      // 08b: lload 5
      // 08d: pop2
      // 08e: pop2
      // 08f: checkcast net/minecraft/class_151
      // 092: invokestatic org/rusherhack/client/api/ui/window/view/ScrollableView.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 095: athrow
      // 096: bipush 0
      // 097: bipush 1
      // 098: dup
      // 099: pop2
      // 09a: istore 0
      // 09b: aload 10
      // 09d: dup
      // 09e: dload 1
      // 09f: dload 3
      // 0a0: invokespecial org/rusherhack/client/api/ui/window/view/SimpleView.renderViewContent (DD)V
      // 0a3: ldc2_w 2240485060207142109
      // 0a6: lload 5
      // 0a8: pop2
      // 0a9: pop2
      // 0aa: invokevirtual org/rusherhack/client/api/ui/window/view/ScrollableView.shouldAutoJumpToBottom ()Z
      // 0ad: iload 7
      // 0af: ifeq 203
      // 0b2: ifeq 1e1
      // 0b5: goto 0c6
      // 0b8: ldc2_w 2240060638356290254
      // 0bb: lload 5
      // 0bd: pop2
      // 0be: pop2
      // 0bf: checkcast net/minecraft/class_151
      // 0c2: invokestatic org/rusherhack/client/api/ui/window/view/ScrollableView.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c5: athrow
      // 0c6: aload 10
      // 0c8: ldc2_w 2241016259171572708
      // 0cb: lload 5
      // 0cd: pop2
      // 0ce: pop2
      // 0cf: getfield org/rusherhack/client/api/ui/window/view/ScrollableView.prevMax D
      // 0d2: dload 8
      // 0d4: dcmpl
      // 0d5: iload 7
      // 0d7: ifeq 15d
      // 0da: goto 0eb
      // 0dd: ldc2_w 2240060638356290254
      // 0e0: lload 5
      // 0e2: pop2
      // 0e3: pop2
      // 0e4: checkcast net/minecraft/class_151
      // 0e7: invokestatic org/rusherhack/client/api/ui/window/view/ScrollableView.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ea: athrow
      // 0eb: ifeq 12a
      // 0ee: goto 0ff
      // 0f1: ldc2_w 2240060638356290254
      // 0f4: lload 5
      // 0f6: pop2
      // 0f7: pop2
      // 0f8: checkcast net/minecraft/class_151
      // 0fb: invokestatic org/rusherhack/client/api/ui/window/view/ScrollableView.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0fe: athrow
      // 0ff: iload 0
      // 100: iload 7
      // 102: ifeq 15d
      // 105: goto 116
      // 108: ldc2_w 2240060638356290254
      // 10b: lload 5
      // 10d: pop2
      // 10e: pop2
      // 10f: checkcast net/minecraft/class_151
      // 112: invokestatic org/rusherhack/client/api/ui/window/view/ScrollableView.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 115: athrow
      // 116: ifne 1c2
      // 119: goto 12a
      // 11c: ldc2_w 2240060638356290254
      // 11f: lload 5
      // 121: pop2
      // 122: pop2
      // 123: checkcast net/minecraft/class_151
      // 126: invokestatic org/rusherhack/client/api/ui/window/view/ScrollableView.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 129: athrow
      // 12a: aload 10
      // 12c: iload 7
      // 12e: ifeq 1c4
      // 131: goto 142
      // 134: ldc2_w 2240060638356290254
      // 137: lload 5
      // 139: pop2
      // 13a: pop2
      // 13b: checkcast net/minecraft/class_151
      // 13e: invokestatic org/rusherhack/client/api/ui/window/view/ScrollableView.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 141: athrow
      // 142: ldc2_w 2241257091703115462
      // 145: lload 5
      // 147: pop2
      // 148: pop2
      // 149: invokevirtual org/rusherhack/client/api/ui/window/view/ScrollableView.canScroll ()Z
      // 14c: goto 15d
      // 14f: ldc2_w 2240060638356290254
      // 152: lload 5
      // 154: pop2
      // 155: pop2
      // 156: checkcast net/minecraft/class_151
      // 159: invokestatic org/rusherhack/client/api/ui/window/view/ScrollableView.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 15c: athrow
      // 15d: ifeq 1c2
      // 160: aload 10
      // 162: ldc2_w 2240451400466362523
      // 165: lload 5
      // 167: pop2
      // 168: pop2
      // 169: invokevirtual org/rusherhack/client/api/ui/window/content/WindowContent.getWindow ()Lorg/rusherhack/client/api/feature/window/Window;
      // 16c: dup
      // 16d: astore 0
      // 16e: instanceof org/rusherhack/client/api/feature/window/ResizeableWindow
      // 171: iload 7
      // 173: ifeq 203
      // 176: ifeq 1e1
      // 179: goto 18a
      // 17c: ldc2_w 2240060638356290254
      // 17f: lload 5
      // 181: pop2
      // 182: pop2
      // 183: checkcast net/minecraft/class_151
      // 186: invokestatic org/rusherhack/client/api/ui/window/view/ScrollableView.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 189: athrow
      // 18a: aload 0
      // 18b: checkcast org/rusherhack/client/api/feature/window/ResizeableWindow
      // 18e: ldc2_w 2241647172430980632
      // 191: lload 5
      // 193: pop2
      // 194: pop2
      // 195: invokevirtual org/rusherhack/client/api/feature/window/ResizeableWindow.isResizing ()Z
      // 198: iload 7
      // 19a: ifeq 203
      // 19d: goto 1ae
      // 1a0: ldc2_w 2240060638356290254
      // 1a3: lload 5
      // 1a5: pop2
      // 1a6: pop2
      // 1a7: checkcast net/minecraft/class_151
      // 1aa: invokestatic org/rusherhack/client/api/ui/window/view/ScrollableView.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1ad: athrow
      // 1ae: ifeq 1e1
      // 1b1: goto 1c2
      // 1b4: ldc2_w 2240060638356290254
      // 1b7: lload 5
      // 1b9: pop2
      // 1ba: pop2
      // 1bb: checkcast net/minecraft/class_151
      // 1be: invokestatic org/rusherhack/client/api/ui/window/view/ScrollableView.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1c1: athrow
      // 1c2: aload 10
      // 1c4: ldc2_w 2240833758981822608
      // 1c7: lload 5
      // 1c9: pop2
      // 1ca: pop2
      // 1cb: getfield org/rusherhack/client/api/ui/window/view/ScrollableView.scrollbar Lorg/rusherhack/client/api/utils/objects/Scrollbar;
      // 1ce: bipush 2
      // 1cf: bipush 3
      // 1d0: ixor
      // 1d1: dup
      // 1d2: dup
      // 1d3: pop2
      // 1d4: dload 8
      // 1d6: dup2
      // 1d7: ldc2_w 2240041726386745898
      // 1da: lload 5
      // 1dc: pop2
      // 1dd: pop2
      // 1de: invokevirtual org/rusherhack/client/api/utils/objects/Scrollbar.clamp (ZDD)V
      // 1e1: aload 10
      // 1e3: iload 7
      // 1e5: ifeq 238
      // 1e8: ldc2_w 2241257091703115462
      // 1eb: lload 5
      // 1ed: pop2
      // 1ee: pop2
      // 1ef: invokevirtual org/rusherhack/client/api/ui/window/view/ScrollableView.canScroll ()Z
      // 1f2: goto 203
      // 1f5: ldc2_w 2240060638356290254
      // 1f8: lload 5
      // 1fa: pop2
      // 1fb: pop2
      // 1fc: checkcast net/minecraft/class_151
      // 1ff: invokestatic org/rusherhack/client/api/ui/window/view/ScrollableView.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 202: athrow
      // 203: ifeq 236
      // 206: aload 10
      // 208: ldc2_w 2240833758981822608
      // 20b: lload 5
      // 20d: pop2
      // 20e: pop2
      // 20f: getfield org/rusherhack/client/api/ui/window/view/ScrollableView.scrollbar Lorg/rusherhack/client/api/utils/objects/Scrollbar;
      // 212: bipush 3
      // 213: bipush 1
      // 214: ishr
      // 215: dup
      // 216: dup
      // 217: pop2
      // 218: dconst_0
      // 219: dload 8
      // 21b: ldc2_w 2240041726386745898
      // 21e: lload 5
      // 220: pop2
      // 221: pop2
      // 222: invokevirtual org/rusherhack/client/api/utils/objects/Scrollbar.clamp (ZDD)V
      // 225: goto 236
      // 228: ldc2_w 2240060638356290254
      // 22b: lload 5
      // 22d: pop2
      // 22e: pop2
      // 22f: checkcast net/minecraft/class_151
      // 232: invokestatic org/rusherhack/client/api/ui/window/view/ScrollableView.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 235: athrow
      // 236: aload 10
      // 238: dload 8
      // 23a: ldc2_w 2241016259171572708
      // 23d: lload 5
      // 23f: pop2
      // 240: pop2
      // 241: putfield org/rusherhack/client/api/ui/window/view/ScrollableView.prevMax D
      // 244: return
   }

   @Override
   public double getContentHeight() {
      long var1 = c ^ 52830029450535L;
      long var10000 = -7048072155428914955L;
      boolean var3 = WindowView.ɽ();
      ScrollableView var6 = this;
      long var10002 = -7047751690911580359L;
      double var4 = super.topPadding;
      long var10001 = -7047434676582357585L;
      var10001 = -7047639261194377559L;
      Iterator var8;
      Iterator var9 = var8 = super.contentList.iterator();

      while (true) {
         var10001 = -7048036831177504452L;
         if (!var9.hasNext()) {
            var10 = var4;
            break;
         }

         var10001 = -7047794762023406940L;
         WindowContent var7 = (WindowContent)var8.next();
         var10002 = -7047429681222845801L;
         double var14 = var7.getHeight();
         long var10003 = -7046193489116278256L;
         var10 = var4 + var14 + var6.contentPadding;
         if (!var3) {
            break;
         }

         var4 = var10;
         var9 = var8;
      }

      return var10;
   }

   public ScrollableView(Window var1, List<? extends WindowContent> var2) {
      long var3 = c ^ 43740756205198L;
      int var10005 = 5 >> 3;
      super(var1, var2);
      boolean var10007 = true;
      long var10006 = 5590546756845670322L;
      this.isDraggingScrollbarGrip = (boolean)var10005;
      long var10004 = 5590187864665171175L;
      this.dragDeltaY = 0.0;
      long var10002 = 5592023459199682919L;
      this.prevMax = 0.0;
      long var7 = 5592097700106783683L;
      this.scrollbar = new Scrollbar(new Animation(Easing.LINEAR, b<"p">(1502, 7648330568247809039L ^ var3)));
   }

   public ScrollableView(String var1, Window var2, List<? extends WindowContent> var3) {
      long var4 = c ^ 24866515687865L;
      int var10005 = 3 & 4;
      super(var1, var2, var3);
      boolean var10007 = true;
      long var10006 = -8457005893843269499L;
      this.isDraggingScrollbarGrip = (boolean)var10005;
      long var10004 = -8456801965157325872L;
      this.dragDeltaY = 0.0;
      long var10002 = -8453842674307936688L;
      this.prevMax = 0.0;
      long var8 = -8454331344127980300L;
      this.scrollbar = new Scrollbar(new Animation(Easing.LINEAR, b<"p">(26736, 1037197299568557719L ^ var4)));
   }

   static {
      d();
      long var0 = c ^ 138367747974560L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[2];
      int var5 = 0;
      String var6 = "}\u0085énk¢\u007f\u009f\u0005v¥F£Êûy";
      int var7 = "}\u0085énk¢\u007f\u009f\u0005v¥F£Êûy".length();
      byte var4 = 0;

      do {
         int var10001 = var4;
         var4 += 8;
         byte[] var9 = var6.substring(var10001, var4).getBytes("ISO-8859-1");
         var10001 = var5++;
         long var10 = ((long)var9[0] & 255L) << 56
            | ((long)var9[1] & 255L) << 48
            | ((long)var9[2] & 255L) << 40
            | ((long)var9[3] & 255L) << 32
            | ((long)var9[4] & 255L) << 24
            | ((long)var9[5] & 255L) << 16
            | ((long)var9[6] & 255L) << 8
            | (long)var9[7] & 255L;
         byte[] var12 = var2.doFinal(
            new byte[]{
               (byte)((int)(var10 >>> 56)),
               (byte)((int)(var10 >>> 48)),
               (byte)((int)(var10 >>> 40)),
               (byte)((int)(var10 >>> 32)),
               (byte)((int)(var10 >>> 24)),
               (byte)((int)(var10 >>> 16)),
               (byte)((int)(var10 >>> 8)),
               (byte)((int)var10)
            }
         );
         long var10004 = ((long)var12[0] & 255L) << 56
            | ((long)var12[1] & 255L) << 48
            | ((long)var12[2] & 255L) << 40
            | ((long)var12[3] & 255L) << 32
            | ((long)var12[4] & 255L) << 24
            | ((long)var12[5] & 255L) << 16
            | ((long)var12[6] & 255L) << 8
            | (long)var12[7] & 255L;
         byte var14 = -1;
         var8[var10001] = var10004;
      } while (var4 < var7);

      k = var8;
      l = new Long[2];
   }

   private static class_151 b(class_151 var0) {
      return var0;
   }

   private static long b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 23628;
      if (l[var3] == null) {
         byte[] var4 = new byte[]{
            (byte)((int)(var1 >>> 56)),
            (byte)((int)(var1 >>> 48)),
            (byte)((int)(var1 >>> 40)),
            (byte)((int)(var1 >>> 32)),
            (byte)((int)(var1 >>> 24)),
            (byte)((int)(var1 >>> 16)),
            (byte)((int)(var1 >>> 8)),
            (byte)((int)var1)
         };
         long var5 = k[var3];
         byte[] var7 = new byte[]{
            (byte)((int)(var5 >>> 56)),
            (byte)((int)(var5 >>> 48)),
            (byte)((int)(var5 >>> 40)),
            (byte)((int)(var5 >>> 32)),
            (byte)((int)(var5 >>> 24)),
            (byte)((int)(var5 >>> 16)),
            (byte)((int)(var5 >>> 8)),
            (byte)((int)var5)
         };
         Long var8 = Thread.currentThread().threadId();
         Object[] var9 = (Object[])m.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               m.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("org/rusherhack/client/api/ui/window/view/ScrollableView", var14);
         }

         long var15 = ((long)var10[0] & 255L) << 56
            | ((long)var10[1] & 255L) << 48
            | ((long)var10[2] & 255L) << 40
            | ((long)var10[3] & 255L) << 32
            | ((long)var10[4] & 255L) << 24
            | ((long)var10[5] & 255L) << 16
            | ((long)var10[6] & 255L) << 8
            | (long)var10[7] & 255L;
         l[var3] = var15;
      }

      return l[var3];
   }

   private static long b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      long var7 = b(var4, var5);
      MethodHandle var9 = MethodHandles.constant(long.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var9, 0, int.class, long.class));
      return var7;
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/api/ui/window/view/ScrollableView" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int m(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (u[var4] != null) {
         return var4;
      } else {
         Object var5 = t[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 14;
               case 1 -> 16;
               case 2 -> 63;
               case 3 -> 39;
               case 4 -> 0;
               case 5 -> 34;
               case 6 -> 47;
               case 7 -> 35;
               case 8 -> 8;
               case 9 -> 29;
               case 10 -> 59;
               case 11 -> 44;
               case 12 -> 13;
               case 13 -> 45;
               case 14 -> 19;
               case 15 -> 56;
               case 16 -> 62;
               case 17 -> 49;
               case 18 -> 27;
               case 19 -> 25;
               case 20 -> 50;
               case 21 -> 22;
               case 22 -> 4;
               case 23 -> 6;
               case 24 -> 42;
               case 25 -> 54;
               case 26 -> 11;
               case 27 -> 52;
               case 28 -> 48;
               case 29 -> 33;
               case 30 -> 55;
               case 31 -> 10;
               case 32 -> 53;
               case 33 -> 17;
               case 34 -> 43;
               case 35 -> 9;
               case 36 -> 32;
               case 37 -> 1;
               case 38 -> 30;
               case 39 -> 23;
               case 40 -> 28;
               case 41 -> 58;
               case 42 -> 20;
               case 43 -> 3;
               case 44 -> 51;
               case 45 -> 24;
               case 46 -> 36;
               case 47 -> 40;
               case 48 -> 7;
               case 49 -> 12;
               case 50 -> 46;
               case 51 -> 37;
               case 52 -> 38;
               case 53 -> 60;
               case 54 -> 57;
               case 55 -> 15;
               case 56 -> 18;
               case 57 -> 61;
               case 58 -> 31;
               case 59 -> 5;
               case 60 -> 2;
               case 61 -> 41;
               case 62 -> 26;
               default -> 21;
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

            u[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void d() {
      t[0] = "[MJ+WlGWHwMxWT\u0003fIpQQY+Di]\u0011Xl\u000bn]QIjR7BVHr\u000bJWMBiIxVSHSL|C";
      t[1] = "R\n\u007fQ\b\u0007N\u0010}\r\u0012\u0013^\u00136\u001c\u0016\u001bX\u0016lQ\u001b\u0002TVm\u000b\u0013\u001eNVw\u001d\u0010\u0017^\fkQ)\u0011O\u0017t\u0013\u0018\u0013O";
      t[2] = double.class;
      u[2] = "java/lang/Double";
      t[3] = "\u0003\n0\u0018W\u0016\u001f\u00102DM\u0002\u000f\u0013yUI\n\t\u0016#\u0018D\u0013\u0005V\"_\u000b\u0014\u0005\u00163YRM\u001a\u00112A\u000b4\u0005\u00163YR5\u0005\u001d ";
      t[4] = boolean.class;
      u[4] = "java/lang/Boolean";
      t[5] = void.class;
      u[5] = "java/lang/Void";
      t[6] = "\u0018'o\u0005|F\u0004=mYfR\u0014>&HaA\u0012{iEg^\u0016!aD`\u001d24{B`T";
      t[7] = "e\u0014'HH6y\u000e%\u0014R\"i\rn\u0005V*o\b4H[3cH5\u000f\u00144c\b$\tMm|\u000f%\u0011\u0014\u0010c\u000b0\n_\u0015c\u00037";
      t[8] = "y\u0004,5I\u0006g\f6z+\u001a`\u0011";
      t[9] = "= iH6i!:k\u0014,}19 \u0005(u7<zH%l;|{\u000fjk;<j\t321=`\u0012!r&|Y\u000f*x=%M\t*h7<z";
      t[10] = "pO\u000f(`\u0015nG\u0015g\u0007\u0014\u007f\\\u0018=!\u0012";
      t[11] = "\u0019V^u1s\u0012YO:P}\u0019RK`";
      t[12] = "b\u0012\"\u00031fb\u00125_=ixY5A=|\u007f(g\u0018m";
      t[13] = "}\u0004\u001f\u0000=\fa\u001e\u001d\\'\u0018q\u001dVM#\u0010w\u0018\f\u0000.\t{X\u001eK.\rg\u0004\u001d\u00008\u0010|\u0012\u0017Ya+w\u0005\u0011T*\u0018p\u001a\u001dy&\u0017v\u0019\u000f";
      t[14] = "&\u001f\f\u0003}p:\u0005\u000e_gd*\u0006ENcl,\u0003\u001f\u0003nu C\rHnq<\u001f\u000e\u0003xl'\t\u0004Z!R \u0003\u000fBx";
      t[15] = "\t\r<;\u0010aT\u0012\"0qeR\u0014.'\u0017rm\u001b>&\u0010hZrhr\u001b4\u000e\u000f=,\u0014j";
      t[16] = "s'u-.\u0011+$,eN\u0010!hi\u001cq\r<wxs+\u0004t|\u0015";
      t[17] = "(&\u0001 E\u0011u9\u001f+$\u0002s!78H\u0012u?\u0000Q\u001eF~cT,K\u0018q=";
      t[18] = "E3X\u000e<C\u0017b]\u0010S\u0019\u000fXJ\u001b2\n\u0015dH`hD\u0014|K\r5\u0000\nd'";
      t[19] = "`X\u001b%~\u00123QG)D\u001e!Q\u0003*8\u0018'<F|$N=[\u001e\u007f}\u0006]";
      t[20] = "<D\u0004DLFiG\t\u00172ɐ\u0006\u0006\b\u0014LIk[L\nT%";
      t[21] = "\u001f\u001aWMBjG\u0019\u000e\u0005\"mI^q\u0011Rq \u001e\u000b\u001c\\aMCO\u0002D\r";
      t[22] = "?R\\c\u000eajQQ0pŮ\u0005\u0010P3\u000enhM\u0014-\u0016\u0002";
      t[23] = "Jr\u0016X0VJtC>j^NHMDfSL\u0013\u001d\u0002aID~@F\u007fQ(";
      t[24] = "%\u0011C{tXpK\u001e2\u0004Uq\u0006&h~]x\u001e:mjAq\u0006}9<P&A\u0000lb_xz";
      t[25] = "\bYUma1\b_\u0000\u000b+;\u0010_\u0001o:9\u00108\\`n(\u001aZ\t:3a";
      t[26] = "A?2;6%A9g]h)_\u0015e;{)E\"B0f+C\"\u0002g?.\u0019e\u007f2a!G^";
      t[27] = "8s\r>;\u001d8uXXr\u00067lx1z|`*Wb1\u00015tX<";
      t[28] = "\f}F^M$^?B\u0012t\u0003q\u0004ak.G\f}F^M$^?B\u0012";
      t[29] = "4`0h \u0012ac=;^\u001ai\u007f|58\rJx{$^Lj{fb3\u001fc'j";
      t[30] = "{\u001fC\u0011s,9N_\fH~(\u000ec\u0011)~%\u000e#Fp{\u007fI^\u0013.t!r";
      t[31] = "GY c\u0001H\u0005\b<~:\u0014\u0002t'pW\u000f\u0014X@4\u0002\u001fC\u000f=a\\\u0010\u001d4z6POBI/h_\u0011y\u000f|nD\u0019\u0014R8p\\u";
      t[32] = "6D1\u0004*gcG<WTkaAAY5klA\u0001\u000eln6\u0006|[2ah=";
      t[33] = "%l\\:\u0000\u000b%j\t\\]\u0010.b 1U\u0016.\\lf\t\u0000}6\u00113W\u000f#";
      t[34] = "?jS\u0013vs?l\u0006u<r:v\u0007\u0019\u000eo!l!\b\"j\u0001l)\u0012;n:ncN{r#g\u000e\u0013?l;\u000b";
      t[35] = "D)1Ac@\u0006x-\\X\u0012\u00178\u000eM>\u0011\u001d;QE4\u000f@y*L#\u0004GD";
      t[36] = "@\u001b\u000b]\u0001W@\u001d^;Z6\u0012\u001eVV\tKBCEZ0\u0006F\u0017V\u0002MV\u001b\u0004Z;";
      t[37] = "JPkcGp\u001f\n6*7y\u0017R0c7)O[+wZt\u000bE3\u001b\r*\u0019\u0001nfXt\u0016_U!\u000fxI\u0000(tQw\u0017;nbEo\u0019X>%Z,s";
      t[38] = "@\u001e\u0011(Jt@\u0018DN\u001ann\u0005H!\u0014tD\u0010z%\u0001rF\u001bK'\u0001ZX\u001eYN@)B\u0001M#\u001dm\\\u0019";
      t[39] = "|!5m\u0011;){h$a\".0lq\u0005Y\u007fra/Z$*,nqaby*uy\f?=4m\u0015Z 77av\ng(t\u000b";
   }

   private static Class n(long var0, long var2) {
      Class var5 = null;
      int var4 = m(var0, var2);
      Object var6 = t[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(u[var4]);
            t[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field g(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field h(Class var0, String var1, Class var2) {
      Field var3 = g(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = h(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field o(long var0, long var2) {
      int var4 = m(var0, var2);
      Object var5 = t[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = u[var4];
         int var7 = var6.indexOf(8);
         Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = n(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = g(var12, var10, var11);
            if (var13 != null) {
               t[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = h(var14[var15], var10, var11);
                  if (var13 != null) {
                     t[var4] = var13;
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
               var12 = n(792532494492357L, 0L);
            }
         }
      }
   }

   private static Method g(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method h(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = g(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = h(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method p(long var0, long var2) {
      int var4 = m(var0, var2);
      Object var5 = t[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = u[var4];
         int var7 = var6.indexOf(8);
         Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = n(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = g(var23, var10, var15, var13, var14);
            if (var26 != null) {
               t[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = n(792532494492357L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = h(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     t[var4] = var19;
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
               var23 = n(792532494492357L, 0L);
            }
         }
      }
   }

   private static MethodHandle d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 249 && var8 != 240 && var8 != 'q' && var8 != 'V') {
            var11 = p(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'k') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 193) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 249) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 240) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'q') {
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

   private static Object d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = d(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite f(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/api/ui/window/view/ScrollableView" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
