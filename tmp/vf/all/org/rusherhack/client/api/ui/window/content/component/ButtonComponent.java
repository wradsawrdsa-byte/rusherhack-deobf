package org.rusherhack.client.api.ui.window.content.component;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.function.Predicate;
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.local.LocalAccess;

public final class ButtonComponent extends WindowContent implements INamed {
   private boolean ŵ;
   private double ɤ;
   private Runnable ʶ;
   private Predicate<ButtonComponent> ӄ;
   private double Ϝ;
   private String Ƨ;
   private static final long a = C_D10D50.a(1931723117609071720L, 2334479523905318119L, MethodHandles.lookup().lookupClass()).a(238975295354341L);
   private static final Object[] c = new Object[28];
   private static final String[] d = new String[28];

   @Override
   public double getHeight() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/ui/window/content/component/ButtonComponent.a J
      // 03: ldc2_w 16476805998522
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -574610537161908092
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/api/ui/window/content/component/TextComponent.æ ()[I
      // 11: astore 3
      // 12: aload 0
      // 13: ldc2_w -575450774261324704
      // 16: lload 1
      // 17: pop2
      // 18: pop2
      // 19: getfield org/rusherhack/client/api/ui/window/content/component/ButtonComponent.ɤ D
      // 1c: dconst_0
      // 1d: aload 3
      // 1e: ifnonnull 65
      // 21: dcmpl
      // 22: ifle 4d
      // 25: goto 35
      // 28: ldc2_w -576398107689517348
      // 2b: lload 1
      // 2c: pop2
      // 2d: pop2
      // 2e: checkcast net/minecraft/class_151
      // 31: invokestatic org/rusherhack/client/api/ui/window/content/component/ButtonComponent.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 34: athrow
      // 35: aload 0
      // 36: ldc2_w -575450774261324704
      // 39: lload 1
      // 3a: pop2
      // 3b: pop2
      // 3c: getfield org/rusherhack/client/api/ui/window/content/component/ButtonComponent.ɤ D
      // 3f: dreturn
      // 40: ldc2_w -576398107689517348
      // 43: lload 1
      // 44: pop2
      // 45: pop2
      // 46: checkcast net/minecraft/class_151
      // 49: invokestatic org/rusherhack/client/api/ui/window/content/component/ButtonComponent.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4c: athrow
      // 4d: aload 0
      // 4e: ldc2_w -575592442459085959
      // 51: lload 1
      // 52: pop2
      // 53: pop2
      // 54: invokevirtual org/rusherhack/client/api/ui/window/content/WindowContent.getFontRenderer ()Lorg/rusherhack/client/api/render/font/IFontRenderer;
      // 57: ldc2_w -576213065410667890
      // 5a: lload 1
      // 5b: pop2
      // 5c: pop2
      // 5d: invokeinterface org/rusherhack/client/api/render/font/IFontRenderer.getFontHeight ()D 1
      // 62: ldc2_w 3.0
      // 65: dadd
      // 66: dreturn
   }

   public void onClick() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/ui/window/content/component/ButtonComponent.a J
      // 03: ldc2_w 102444401437582
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -850405093541434192
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/api/ui/window/content/component/TextComponent.æ ()[I
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnonnull 44
      // 17: ldc2_w -849157582751677762
      // 1a: lload 1
      // 1b: pop2
      // 1c: pop2
      // 1d: getfield org/rusherhack/client/api/ui/window/content/component/ButtonComponent.ʶ Ljava/lang/Runnable;
      // 20: ifnull 95
      // 23: goto 33
      // 26: ldc2_w -849936601903107352
      // 29: lload 1
      // 2a: pop2
      // 2b: pop2
      // 2c: checkcast net/minecraft/class_151
      // 2f: invokestatic org/rusherhack/client/api/ui/window/content/component/ButtonComponent.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 32: athrow
      // 33: aload 0
      // 34: goto 44
      // 37: ldc2_w -849936601903107352
      // 3a: lload 1
      // 3b: pop2
      // 3c: pop2
      // 3d: checkcast net/minecraft/class_151
      // 40: invokestatic org/rusherhack/client/api/ui/window/content/component/ButtonComponent.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 43: athrow
      // 44: aload 3
      // 45: ifnonnull 81
      // 48: ldc2_w -849770168942294404
      // 4b: lload 1
      // 4c: pop2
      // 4d: pop2
      // 4e: getfield org/rusherhack/client/api/ui/window/content/component/ButtonComponent.ӄ Ljava/util/function/Predicate;
      // 51: aload 0
      // 52: ldc2_w -850053951568703790
      // 55: lload 1
      // 56: pop2
      // 57: pop2
      // 58: invokeinterface java/util/function/Predicate.test (Ljava/lang/Object;)Z 2
      // 5d: ifeq 95
      // 60: goto 70
      // 63: ldc2_w -849936601903107352
      // 66: lload 1
      // 67: pop2
      // 68: pop2
      // 69: checkcast net/minecraft/class_151
      // 6c: invokestatic org/rusherhack/client/api/ui/window/content/component/ButtonComponent.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6f: athrow
      // 70: aload 0
      // 71: goto 81
      // 74: ldc2_w -849936601903107352
      // 77: lload 1
      // 78: pop2
      // 79: pop2
      // 7a: checkcast net/minecraft/class_151
      // 7d: invokestatic org/rusherhack/client/api/ui/window/content/component/ButtonComponent.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 80: athrow
      // 81: ldc2_w -849157582751677762
      // 84: lload 1
      // 85: pop2
      // 86: pop2
      // 87: getfield org/rusherhack/client/api/ui/window/content/component/ButtonComponent.ʶ Ljava/lang/Runnable;
      // 8a: ldc2_w -849812060597155655
      // 8d: lload 1
      // 8e: pop2
      // 8f: pop2
      // 90: invokeinterface java/lang/Runnable.run ()V 1
      // 95: return
   }

   public void setHeight(double var1) {
      long var3 = a ^ 137922910844607L;
      long var10002 = -6267069917810494107L;
      this.ɤ = var1;
   }

   @Override
   public void renderContent(double var1, double var3, WindowView var5) {
   }

   @Override
   public boolean keyTyped(int var1, int var2, int var3) {
      int var10000 = 2 & 5;
      boolean var10002 = true;
      return (boolean)var10000;
   }

   public ButtonComponent(Window var1, String var2, Runnable var3) {
      this(var1, var2, -1.0, -1.0, var3);
   }

   public void setPressed(boolean var1) {
      long var2 = a ^ 19425678141375L;
      long var10002 = -575169493752651560L;
      this.ŵ = var1;
   }

   public boolean isEnabled() {
      long var1 = a ^ 12133117936035L;
      long var10001 = -7054795716962557871L;
      long var10002 = -7054512458679720705L;
      return this.ӄ.test(this);
   }

   @Override
   public String getName() {
      long var1 = a ^ 47394124481174L;
      long var10001 = -7121807884777627487L;
      return this.Ƨ;
   }

   public void setPredicate(Predicate<ButtonComponent> var1) {
      long var2 = a ^ 56603706431100L;
      long var10000 = 5314440273697116482L;
      int[] var4 = TextComponent.æ();
      Predicate var6 = var1;
      ButtonComponent var7 = this;

      Predicate var10;
      label22: {
         label21: {
            try {
               var9 = var7;
               var10 = var6;
               if (var4 != null) {
                  break label22;
               }

               if (var6 == null) {
                  break label21;
               }
            } catch (class_151 var5) {
               long var10001 = 5315942452237881114L;
               throw a(var5);
            }

            var10 = var1;
            break label22;
         }

         var10 = var0 -> {
            int var10002x = 3 & 5;
            return (boolean)(3 & 5);
         };
      }

      long var10002 = 5316337593296631694L;
      var9.ӄ = var10;
   }

   public void setWidth(double var1) {
      long var3 = a ^ 2733127213162L;
      long var10002 = 9211811159288778196L;
      this.Ϝ = var1;
   }

   public boolean isPressed() {
      long var1 = a ^ 36830794755568L;
      long var10001 = -987512413099234665L;
      return this.ŵ;
   }

   @Override
   public boolean mouseScrolled(double var1, double var3, double var5) {
      int var10000 = 5 >> 3;
      boolean var10002 = true;
      return (boolean)var10000;
   }

   @Override
   public void mouseReleased(double var1, double var3, int var5) {
      long var6 = a ^ 81393686998698L;
      int var10001 = 3 ^ 3;
      super.mouseReleased(var1, var3, var5);
      boolean var10003 = true;
      long var10002 = 3535833443928811981L;
      this.ŵ = (boolean)var10001;
   }

   public ButtonComponent(Window var1, String var2, double var3, double var5, Runnable var7) {
      long var8 = a ^ 3765776444040L;
      super(var1);
      Predicate var10001 = var0 -> {
         int var10002x = 3 >> 1;
         return (boolean)(3 >> 1);
      };
      long var10002 = -5389862313348772998L;
      this.ӄ = var10001;
      int var10009 = 3 & 4;
      boolean var10011 = true;
      long var10010 = -5389818494988964369L;
      this.ŵ = (boolean)var10009;
      long var10008 = -5389567404505249601L;
      this.Ƨ = var2;
      long var10006 = -5389422948443175114L;
      this.Ϝ = var3;
      long var10004 = -5390356849021064878L;
      this.ɤ = var5;
      var10002 = -5390402013946346568L;
      this.ʶ = var7;
   }

   public void setLabel(String var1) {
      long var2 = a ^ 1982753460999L;
      long var10002 = 917445289909186864L;
      this.Ƨ = var1;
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
      // 00: getstatic org/rusherhack/client/api/ui/window/content/component/ButtonComponent.a J
      // 03: ldc2_w 73097311553246
      // 06: lxor
      // 07: lstore 6
      // 09: ldc2_w -2782417228385648160
      // 0c: lload 6
      // 0e: pop2
      // 0f: pop2
      // 10: invokestatic org/rusherhack/client/api/ui/window/content/component/TextComponent.æ ()[I
      // 13: astore 8
      // 15: aload 0
      // 16: iload 5
      // 18: istore 0
      // 19: astore 5
      // 1b: aload 5
      // 1d: dload 1
      // 1e: dload 3
      // 1f: ldc2_w -2781654128011844356
      // 22: lload 6
      // 24: pop2
      // 25: pop2
      // 26: invokevirtual org/rusherhack/client/api/ui/window/content/WindowContent.isHovered (DD)Z
      // 29: aload 8
      // 2b: ifnonnull e5
      // 2e: ifeq e1
      // 31: goto 42
      // 34: ldc2_w -2781970582867779656
      // 37: lload 6
      // 39: pop2
      // 3a: pop2
      // 3b: checkcast net/minecraft/class_151
      // 3e: invokestatic org/rusherhack/client/api/ui/window/content/component/ButtonComponent.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 41: athrow
      // 42: iload 0
      // 43: aload 8
      // 45: ifnonnull e5
      // 48: goto 59
      // 4b: ldc2_w -2781970582867779656
      // 4e: lload 6
      // 50: pop2
      // 51: pop2
      // 52: checkcast net/minecraft/class_151
      // 55: invokestatic org/rusherhack/client/api/ui/window/content/component/ButtonComponent.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 58: athrow
      // 59: ifne e1
      // 5c: goto 6d
      // 5f: ldc2_w -2781970582867779656
      // 62: lload 6
      // 64: pop2
      // 65: pop2
      // 66: checkcast net/minecraft/class_151
      // 69: invokestatic org/rusherhack/client/api/ui/window/content/component/ButtonComponent.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6c: athrow
      // 6d: aload 5
      // 6f: ldc2_w -2781784347423103188
      // 72: lload 6
      // 74: pop2
      // 75: pop2
      // 76: getfield org/rusherhack/client/api/ui/window/content/component/ButtonComponent.ӄ Ljava/util/function/Predicate;
      // 79: aload 5
      // 7b: ldc2_w -2782064343729659006
      // 7e: lload 6
      // 80: pop2
      // 81: pop2
      // 82: invokeinterface java/util/function/Predicate.test (Ljava/lang/Object;)Z 2
      // 87: aload 8
      // 89: ifnonnull e5
      // 8c: goto 9d
      // 8f: ldc2_w -2781970582867779656
      // 92: lload 6
      // 94: pop2
      // 95: pop2
      // 96: checkcast net/minecraft/class_151
      // 99: invokestatic org/rusherhack/client/api/ui/window/content/component/ButtonComponent.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 9c: athrow
      // 9d: ifeq e1
      // a0: goto b1
      // a3: ldc2_w -2781970582867779656
      // a6: lload 6
      // a8: pop2
      // a9: pop2
      // aa: checkcast net/minecraft/class_151
      // ad: invokestatic org/rusherhack/client/api/ui/window/content/component/ButtonComponent.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // b0: athrow
      // b1: aload 5
      // b3: dup
      // b4: bipush 5
      // b5: bipush 2
      // b6: ishr
      // b7: dup_x2
      // b8: bipush 1
      // b9: dup
      // ba: pop2
      // bb: ldc2_w -2781599813100879431
      // be: lload 6
      // c0: pop2
      // c1: pop2
      // c2: putfield org/rusherhack/client/api/ui/window/content/component/ButtonComponent.ŵ Z
      // c5: ldc2_w -2781107529767759012
      // c8: lload 6
      // ca: pop2
      // cb: pop2
      // cc: invokevirtual org/rusherhack/client/api/ui/window/content/component/ButtonComponent.onClick ()V
      // cf: bipush 1
      // d0: dup
      // d1: pop2
      // d2: ireturn
      // d3: ldc2_w -2781970582867779656
      // d6: lload 6
      // d8: pop2
      // d9: pop2
      // da: checkcast net/minecraft/class_151
      // dd: invokestatic org/rusherhack/client/api/ui/window/content/component/ButtonComponent.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // e0: athrow
      // e1: bipush 0
      // e2: bipush 1
      // e3: dup
      // e4: pop2
      // e5: ireturn
   }

   public void setAction(Runnable var1) {
      long var2 = a ^ 102032705500855L;
      long var10002 = 7570038932252090247L;
      this.ʶ = var1;
   }

   @Override
   public double getWidth() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/ui/window/content/component/ButtonComponent.a J
      // 03: ldc2_w 91936462385064
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 8076308331410565270
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/api/ui/window/content/component/TextComponent.æ ()[I
      // 11: astore 3
      // 12: aload 0
      // 13: ldc2_w 8076287360932643350
      // 16: lload 1
      // 17: pop2
      // 18: pop2
      // 19: getfield org/rusherhack/client/api/ui/window/content/component/ButtonComponent.Ϝ D
      // 1c: dconst_0
      // 1d: aload 3
      // 1e: ifnonnull 72
      // 21: dcmpl
      // 22: ifle 4d
      // 25: goto 35
      // 28: ldc2_w 8075628787417544398
      // 2b: lload 1
      // 2c: pop2
      // 2d: pop2
      // 2e: checkcast net/minecraft/class_151
      // 31: invokestatic org/rusherhack/client/api/ui/window/content/component/ButtonComponent.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 34: athrow
      // 35: aload 0
      // 36: ldc2_w 8076287360932643350
      // 39: lload 1
      // 3a: pop2
      // 3b: pop2
      // 3c: getfield org/rusherhack/client/api/ui/window/content/component/ButtonComponent.Ϝ D
      // 3f: dreturn
      // 40: ldc2_w 8075628787417544398
      // 43: lload 1
      // 44: pop2
      // 45: pop2
      // 46: checkcast net/minecraft/class_151
      // 49: invokestatic org/rusherhack/client/api/ui/window/content/component/ButtonComponent.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4c: athrow
      // 4d: aload 0
      // 4e: ldc2_w 8075315702855510891
      // 51: lload 1
      // 52: pop2
      // 53: pop2
      // 54: invokevirtual org/rusherhack/client/api/ui/window/content/WindowContent.getFontRenderer ()Lorg/rusherhack/client/api/render/font/IFontRenderer;
      // 57: aload 0
      // 58: ldc2_w 8076143740518534559
      // 5b: lload 1
      // 5c: pop2
      // 5d: pop2
      // 5e: getfield org/rusherhack/client/api/ui/window/content/component/ButtonComponent.Ƨ Ljava/lang/String;
      // 61: ldc2_w 8075933592273309456
      // 64: lload 1
      // 65: pop2
      // 66: pop2
      // 67: checkcast java/lang/String
      // 6a: invokeinterface org/rusherhack/client/api/render/font/IFontRenderer.getStringWidth (Ljava/lang/String;)D 2
      // 6f: ldc2_w 4.0
      // 72: dadd
      // 73: dreturn
   }

   @Override
   public boolean charTyped(char var1) {
      int var10000 = 5 >> 3;
      boolean var10002 = true;
      return (boolean)var10000;
   }

   static {
      b();
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (d[var4] != null) {
         return var4;
      } else {
         Object var5 = c[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 30;
               case 1 -> 3;
               case 2 -> 36;
               case 3 -> 13;
               case 4 -> 34;
               case 5 -> 27;
               case 6 -> 46;
               case 7 -> 29;
               case 8 -> 22;
               case 9 -> 43;
               case 10 -> 0;
               case 11 -> 54;
               case 12 -> 51;
               case 13 -> 7;
               case 14 -> 53;
               case 15 -> 24;
               case 16 -> 33;
               case 17 -> 58;
               case 18 -> 26;
               case 19 -> 10;
               case 20 -> 61;
               case 21 -> 40;
               case 22 -> 56;
               case 23 -> 55;
               case 24 -> 14;
               case 25 -> 52;
               case 26 -> 2;
               case 27 -> 8;
               case 28 -> 16;
               case 29 -> 5;
               case 30 -> 12;
               case 31 -> 41;
               case 32 -> 28;
               case 33 -> 21;
               case 34 -> 42;
               case 35 -> 9;
               case 36 -> 38;
               case 37 -> 20;
               case 38 -> 17;
               case 39 -> 11;
               case 40 -> 62;
               case 41 -> 1;
               case 42 -> 44;
               case 43 -> 23;
               case 44 -> 31;
               case 45 -> 37;
               case 46 -> 60;
               case 47 -> 19;
               case 48 -> 25;
               case 49 -> 39;
               case 50 -> 4;
               case 51 -> 15;
               case 52 -> 18;
               case 53 -> 48;
               case 54 -> 35;
               case 55 -> 59;
               case 56 -> 63;
               case 57 -> 45;
               case 58 -> 32;
               case 59 -> 57;
               case 60 -> 6;
               case 61 -> 50;
               case 62 -> 49;
               default -> 47;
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

            d[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      c[0] = "\tOQ\u0004\u001dS\u0015USX\u0007G\u0005V\u0018I\u0003O\u0003SB\u0004\u000eV\u000f\u0013CCAQ\u000fSRE\u0018\b\u0005RX^\nH\u0012\u0013UE\u0002V\tSSD\u001b\b$HB^\u0000H%R[Z\u0000H\u0003SB";
      c[1] = "&\\9'(w-S(hUo>T!!";
      c[2] = "=\u0004!;\u0005k!\u001e#g\u001f\u007f1\u001dhv\u001bw7\u00182;\u0016n;X3|Yi;\u0018\"z\u000001\u0019(a\u0012p&X%z\u001an=\u0018#{\u00030\u0006\u0013>a4q?\u0006){\u0012p&";
      c[3] = "\u0003P";
      c[4] = double.class;
      d[4] = "java/lang/Double";
      c[5] = "s_\th``oE\u000b4zt\u007fF@%~|yC\u001ahseu\u0003\u001c#|qy_@ }{h\u0003'\u0000}{h\u007f\u000b(vpnH\u001c";
      c[6] = "-\u0015}J=5-\u0015j\u00161:7^j\b1/0/8Qa";
      c[7] = "\u000e\u0017:\rHV\u0012\r8QRB\u0002\u000es@VJ\u0004\u000b)\r[S\bK(J\u0014T\b\u000b9LM\r\u0002\n3W_M\u0015K\nJTG\u000e\u0012\u001eLTW\u0004\u000b)";
      c[8] = boolean.class;
      d[8] = "java/lang/Boolean";
      c[9] = "sA\u0010['\"mI\n\u0014o\"wC\u0012Sf97p\u0014_m>zA\u0012_";
      c[10] = "OX,y#\bDW=6B\u0006O\\9l";
      c[11] = void.class;
      d[11] = "java/lang/Void";
      c[12] = "\u0010(Wk&Y\u001b'F$Z@\u0014'@hdP";
      c[13] = "w#3\u0000\b3y5!cǞ\u000e'h2\u0004\u001c6{14R";
      c[14] = "v\u001dX\u0014@\u0007\"\u001bK\u000f.\u0090OBKA\u0016E(\u001d\u0014\u000e@~";
      c[15] = "\u001a~j/Z}\u0014hxLϷ@Ha01[xO\u007fot";
      c[16] = "O;A\u0003\u0012h\u0011:[\nv`\u0019;b\u0010\fn\u0012(f\r\u001as\u0014G\u0000V\u0017h\u0019\u007f\\\u000f\u0011>t|WV\u000bwL{I\tN\u000f";
      c[17] = "\u000b[s-4#\u0005MaNҁ\u001e\\N}<\"p\u001f\u0011}6";
      c[18] = "v\u0019GZmvx\u000fU9ũK\"\u0017F\u0000v{}\u0013\u001cA";
      c[19] = "V,\u001c.-]\u0010uZ-C\u0004\u0010PC:.\u001f\u0006|$\u007f-_\u0016h\u001cx3\u0000S\u0010\u001f*y\u0018\u0013(\u00184&]k-[%z\u0007[r_\u007f;e";
      c[20] = "o>WTwga(E7gZ:2\fZ28`+FQ\u000ef{tZ\u000bl<b>Q7";
      c[21] = "p\u0002>lYJ3]>f6X#\u001d,\u001e\bV6\u0004ocO\u001c<\nP#IEw\u0004`|M\u001f6f";
      c[22] = "YM\u0005\u000fdU\u0018L\n\u001fU\u001e\u0014MwMm\\QA\u0016\r4\u000e\u0003+";
      c[23] = "Z9\u001a\u0005`=\u00048\u0000\f\u00045\f9,\rb&!(\u0003\u0005d&a~\fPy\"Yy\u0012\u000f<Z";
      c[24] = ":#yMn~|z?N\u0000)jc\u000f@f:]r'Km<jeA\u001c|>h{&B}$a\u001f";
      c[25] = "\u0014\u000e\u001fc,J\u001a\u0018\r\u0000˫wM\u0019\rrdF\f\u0018\u0002b";
      c[26] = "&@!qVa(V3\u0012Ƀ\\t_{oWdsA$*";
      c[27] = "qM#\b\u001c#\u007f[1k\u0002xSX\"\u0000\u0006\u001e(\u0004{S\u000f\u007fh])\u0001e";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(d[var4]);
            c[var4] = var5;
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = d[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               c[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     c[var4] = var13;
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
               var12 = f(710099524604281L, 0L);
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = d[var4];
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
               c[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f(710099524604281L, 0L);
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
                     c[var4] = var19;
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
               var23 = f(710099524604281L, 0L);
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
         if (var8 != 'f' && var8 != 234 && var8 != 162 && var8 != 'H') {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'L') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 192) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'f') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 234) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 162) {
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

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/api/ui/window/content/component/ButtonComponent" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
