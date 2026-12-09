package org.rusherhack.client.api.ui.window.content.component;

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
import java.util.function.Consumer;
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public final class ComboBoxComponent extends WindowContent {
   private boolean ю;
   private final ArrayList<String> ѽ;
   private String Ȏ;
   private double œ;
   private Consumer<String> Ǫ;
   private static final long a = C_D10D50.a(8375282091955369428L, 6526558902662229660L, MethodHandles.lookup().lookupClass()).a(112026469366605L);
   private static final Object[] c = new Object[41];
   private static final String[] d = new String[41];

   @Override
   public void renderContent(double var1, double var3, WindowView var5) {
   }

   public void setHeight(double var1) {
      long var3 = a ^ 116372288819796L;
      long var10002 = 8362655468084135027L;
      this.œ = var1;
   }

   public void setOpen(boolean var1) {
      long var2 = a ^ 134832689214637L;
      long var10002 = -3245948330697436432L;
      this.ю = var1;
   }

   public boolean isOpen() {
      long var1 = a ^ 48052829344011L;
      long var10001 = 8598007369057204054L;
      return this.ю;
   }

   public List<String> getOptions() {
      long var1 = a ^ 134717960538109L;
      long var10001 = 7037382096591569625L;
      return this.ѽ;
   }

   public ComboBoxComponent(Window var1, String... var2) {
      this(var1, var2, null);
   }

   public void setCallback(Consumer<String> var1) {
      long var2 = a ^ 123663800642355L;
      long var10002 = 965688600470122761L;
      this.Ǫ = var1;
   }

   @Override
   public void unfocus() {
      long var1 = a ^ 27761536774106L;
      int var10001 = 3 >> 2;
      boolean var10003 = true;
      long var10002 = 688903984968317578L;
      this.setOpen((boolean)var10001);
   }

   public ComboBoxComponent(Window var1, Enum<?> var2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.struct.gen.VarType.isGeneric()" because "newRet" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.InvocationExprent.getInferredExprType(InvocationExprent.java:634)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.InvocationExprent.getInferredExprType(InvocationExprent.java:500)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.InvocationExprent.getInferredExprType(InvocationExprent.java:339)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.InvocationExprent.toJava(InvocationExprent.java:773)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.FunctionExprent.wrapOperandString(FunctionExprent.java:745)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.FunctionExprent.wrapOperandString(FunctionExprent.java:714)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.FunctionExprent.toJava(FunctionExprent.java:610)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1018)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.InvocationExprent.appendParamList(InvocationExprent.java:1153)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.InvocationExprent.toJava(InvocationExprent.java:902)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.RootStatement.toJava(RootStatement.java:36)
      //   at org.jetbrains.java.decompiler.main.ClassWriter.writeMethod(ClassWriter.java:1283)
      //
      // Bytecode:
      // 00: aload 0
      // 01: aload 2
      // 02: astore 0
      // 03: astore 2
      // 04: aload 2
      // 05: aload 1
      // 06: aload 0
      // 07: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
      // 0a: invokevirtual java/lang/Class.getEnumConstants ()[Ljava/lang/Object;
      // 0d: checkcast [Ljava/lang/Enum;
      // 10: invokestatic java/util/Arrays.stream ([Ljava/lang/Object;)Ljava/util/stream/Stream;
      // 13: invokedynamic apply ()Ljava/util/function/Function; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, java/lang/Enum.name ()Ljava/lang/String;, (Ljava/lang/Enum;)Ljava/lang/String; ]
      // 18: invokeinterface java/util/stream/Stream.map (Ljava/util/function/Function;)Ljava/util/stream/Stream; 2
      // 1d: invokeinterface java/util/stream/Stream.toArray ()[Ljava/lang/Object; 1
      // 22: checkcast [Ljava/lang/String;
      // 25: aconst_null
      // 26: invokespecial org/rusherhack/client/api/ui/window/content/component/ComboBoxComponent.<init> (Lorg/rusherhack/client/api/feature/window/Window;[Ljava/lang/String;Ljava/util/function/Consumer;)V
      // 29: return
   }

   public Consumer<String> getCallback() {
      long var1 = a ^ 121836992197264L;
      long var10001 = 6108515096514865322L;
      return this.Ǫ;
   }

   @Override
   public double getHeight() {
      long var1 = a ^ 121593528213078L;
      long var10001 = -573054916490983311L;
      return this.œ;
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
      // 00: getstatic org/rusherhack/client/api/ui/window/content/component/ComboBoxComponent.a J
      // 03: ldc2_w 57137510995524
      // 06: lxor
      // 07: lstore 1
      // 08: aload 0
      // 09: astore 6
      // 0b: ldc2_w 8075577624782140184
      // 0e: lload 1
      // 0f: pop2
      // 10: pop2
      // 11: invokestatic org/rusherhack/client/api/ui/window/content/component/TextComponent.æ ()[I
      // 14: dconst_0
      // 15: dstore 4
      // 17: astore 3
      // 18: aload 6
      // 1a: ldc2_w 8075100135348884320
      // 1d: lload 1
      // 1e: pop2
      // 1f: pop2
      // 20: getfield org/rusherhack/client/api/ui/window/content/component/ComboBoxComponent.ѽ Ljava/util/ArrayList;
      // 23: ldc2_w 8075637275325733266
      // 26: lload 1
      // 27: pop2
      // 28: pop2
      // 29: invokevirtual java/util/ArrayList.iterator ()Ljava/util/Iterator;
      // 2c: astore 0
      // 2d: aload 0
      // 2e: ldc2_w 8079187031016676344
      // 31: lload 1
      // 32: pop2
      // 33: pop2
      // 34: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 39: ifeq a1
      // 3c: aload 0
      // 3d: ldc2_w 8075009681875181835
      // 40: lload 1
      // 41: pop2
      // 42: pop2
      // 43: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 48: checkcast java/lang/String
      // 4b: astore 7
      // 4d: aload 6
      // 4f: ldc2_w 8078897128005698609
      // 52: lload 1
      // 53: pop2
      // 54: pop2
      // 55: invokevirtual org/rusherhack/client/api/ui/window/content/WindowContent.getFontRenderer ()Lorg/rusherhack/client/api/render/font/IFontRenderer;
      // 58: aload 7
      // 5a: ldc2_w 8075267252201445569
      // 5d: lload 1
      // 5e: pop2
      // 5f: pop2
      // 60: checkcast java/lang/String
      // 63: invokeinterface org/rusherhack/client/api/render/font/IFontRenderer.getStringWidth (Ljava/lang/String;)D 2
      // 68: dup2
      // 69: dstore 8
      // 6b: aload 3
      // 6c: ifnonnull a3
      // 6f: aload 3
      // 70: ifnonnull 9b
      // 73: goto 83
      // 76: ldc2_w 8079367164553827333
      // 79: lload 1
      // 7a: pop2
      // 7b: pop2
      // 7c: checkcast net/minecraft/class_151
      // 7f: invokestatic org/rusherhack/client/api/ui/window/content/component/ComboBoxComponent.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 82: athrow
      // 83: dload 4
      // 85: dcmpl
      // 86: ifle 2d
      // 89: goto 99
      // 8c: ldc2_w 8079367164553827333
      // 8f: lload 1
      // 90: pop2
      // 91: pop2
      // 92: checkcast net/minecraft/class_151
      // 95: invokestatic org/rusherhack/client/api/ui/window/content/component/ComboBoxComponent.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 98: athrow
      // 99: dload 8
      // 9b: dstore 4
      // 9d: aload 3
      // 9e: ifnull 2d
      // a1: dload 4
      // a3: dreturn
   }

   @Override
   public boolean charTyped(char var1) {
      int var10000 = 5 >> 3;
      boolean var10002 = true;
      return (boolean)var10000;
   }

   @Override
   public boolean mouseScrolled(double var1, double var3, double var5) {
      int var10000 = 3 ^ 3;
      boolean var10002 = true;
      return (boolean)var10000;
   }

   @Override
   public boolean keyTyped(int var1, int var2, int var3) {
      int var10000 = 3 >> 2;
      boolean var10002 = true;
      return (boolean)var10000;
   }

   public String getSelected() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/ui/window/content/component/ComboBoxComponent.a J
      // 03: ldc2_w 133057762772633
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -2247439266791562299
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/api/ui/window/content/component/TextComponent.æ ()[I
      // 11: astore 3
      // 12: aload 0
      // 13: ldc2_w -2247599929004486604
      // 16: lload 1
      // 17: pop2
      // 18: pop2
      // 19: getfield org/rusherhack/client/api/ui/window/content/component/ComboBoxComponent.Ȏ Ljava/lang/String;
      // 1c: aload 3
      // 1d: ifnonnull 67
      // 20: ifnull 4b
      // 23: goto 33
      // 26: ldc2_w -2250982509115669288
      // 29: lload 1
      // 2a: pop2
      // 2b: pop2
      // 2c: checkcast net/minecraft/class_151
      // 2f: invokestatic org/rusherhack/client/api/ui/window/content/component/ComboBoxComponent.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 32: athrow
      // 33: aload 0
      // 34: ldc2_w -2247599929004486604
      // 37: lload 1
      // 38: pop2
      // 39: pop2
      // 3a: getfield org/rusherhack/client/api/ui/window/content/component/ComboBoxComponent.Ȏ Ljava/lang/String;
      // 3d: areturn
      // 3e: ldc2_w -2250982509115669288
      // 41: lload 1
      // 42: pop2
      // 43: pop2
      // 44: checkcast net/minecraft/class_151
      // 47: invokestatic org/rusherhack/client/api/ui/window/content/component/ComboBoxComponent.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4a: athrow
      // 4b: aload 0
      // 4c: ldc2_w -2247913870544256067
      // 4f: lload 1
      // 50: pop2
      // 51: pop2
      // 52: getfield org/rusherhack/client/api/ui/window/content/component/ComboBoxComponent.ѽ Ljava/util/ArrayList;
      // 55: bipush 3
      // 56: bipush 3
      // 57: ixor
      // 58: bipush 1
      // 59: dup
      // 5a: pop2
      // 5b: ldc2_w -2247300673945064296
      // 5e: lload 1
      // 5f: pop2
      // 60: pop2
      // 61: invokevirtual java/util/ArrayList.get (I)Ljava/lang/Object;
      // 64: checkcast java/lang/String
      // 67: areturn
   }

   public ComboBoxComponent(Window var1, String[] var2, Consumer<String> var3) {
      long var4 = a ^ 73009047554164L;
      int var10002 = 2 & 5;
      super(var1);
      this.ѽ = new ArrayList<>();
      long var10005 = -1286955680593764647L;
      this.Ȏ = null;
      boolean var10004 = true;
      long var10003 = -1284321976905437655L;
      this.ю = (boolean)var10002;
      long var10001 = -1287759718101660336L;
      ArrayList var8 = this.ѽ;
      List var9 = a<"Ö">(var2, -1287856252486618519L, var4);
      long var10 = -1287972015056224561L;
      var8.addAll(var9);
      int var10007 = 3 ^ 3;
      boolean var10009 = true;
      String var10006 = var2[var10007];
      long var13 = -1286955680593764647L;
      this.Ȏ = var10006;
      var10005 = -1284030127313412525L;
      this.œ = 12.0;
      var10003 = -1287498753915579826L;
      this.Ǫ = var3;
   }

   public String getSelectedOption() {
      long var1 = a ^ 131350950143295L;
      long var10001 = -4367182613823490201L;
      return this.getSelected();
   }

   public void setSelected(String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/ui/window/content/component/ComboBoxComponent.a J
      // 03: ldc2_w 106639167169
      // 06: lxor
      // 07: lstore 2
      // 08: aload 0
      // 09: aload 1
      // 0a: astore 0
      // 0b: astore 1
      // 0c: ldc2_w 2924811979619052445
      // 0f: lload 2
      // 10: pop2
      // 11: pop2
      // 12: invokestatic org/rusherhack/client/api/ui/window/content/component/TextComponent.æ ()[I
      // 15: aload 1
      // 16: ldc2_w 2924444905207401445
      // 19: lload 2
      // 1a: pop2
      // 1b: pop2
      // 1c: getfield org/rusherhack/client/api/ui/window/content/component/ComboBoxComponent.ѽ Ljava/util/ArrayList;
      // 1f: ldc2_w 2924910658296922391
      // 22: lload 2
      // 23: pop2
      // 24: pop2
      // 25: invokevirtual java/util/ArrayList.iterator ()Ljava/util/Iterator;
      // 28: astore 5
      // 2a: astore 4
      // 2c: aload 5
      // 2e: ldc2_w 2925714830608974717
      // 31: lload 2
      // 32: pop2
      // 33: pop2
      // 34: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 39: ifeq 6b
      // 3c: aload 5
      // 3e: ldc2_w 2924245088751712654
      // 41: lload 2
      // 42: pop2
      // 43: pop2
      // 44: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 49: checkcast java/lang/String
      // 4c: dup
      // 4d: astore 6
      // 4f: aload 0
      // 50: ldc2_w 2924223496215802072
      // 53: lload 2
      // 54: pop2
      // 55: pop2
      // 56: checkcast java/lang/String
      // 59: invokevirtual java/lang/String.equalsIgnoreCase (Ljava/lang/String;)Z
      // 5c: ifeq 2c
      // 5f: aload 6
      // 61: astore 0
      // 62: aload 1
      // 63: aload 4
      // 65: ifnonnull 49
      // 68: goto 6c
      // 6b: aload 1
      // 6c: ldc2_w 2924444905207401445
      // 6f: lload 2
      // 70: pop2
      // 71: pop2
      // 72: getfield org/rusherhack/client/api/ui/window/content/component/ComboBoxComponent.ѽ Ljava/util/ArrayList;
      // 75: aload 0
      // 76: ldc2_w 2925024212227907135
      // 79: lload 2
      // 7a: pop2
      // 7b: pop2
      // 7c: invokevirtual java/util/ArrayList.contains (Ljava/lang/Object;)Z
      // 7f: ifne 90
      // 82: return
      // 83: ldc2_w 2925824968796458112
      // 86: lload 2
      // 87: pop2
      // 88: pop2
      // 89: checkcast net/minecraft/class_151
      // 8c: invokestatic org/rusherhack/client/api/ui/window/content/component/ComboBoxComponent.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 8f: athrow
      // 90: aload 1
      // 91: dup
      // 92: aload 0
      // 93: ldc2_w 2924686494010529900
      // 96: lload 2
      // 97: pop2
      // 98: pop2
      // 99: putfield org/rusherhack/client/api/ui/window/content/component/ComboBoxComponent.Ȏ Ljava/lang/String;
      // 9c: ldc2_w 2925756012125445750
      // 9f: lload 2
      // a0: pop2
      // a1: pop2
      // a2: invokevirtual org/rusherhack/client/api/ui/window/content/component/ComboBoxComponent.getCallback ()Ljava/util/function/Consumer;
      // a5: aload 4
      // a7: ifnonnull d7
      // aa: ifnull ec
      // ad: goto bd
      // b0: ldc2_w 2925824968796458112
      // b3: lload 2
      // b4: pop2
      // b5: pop2
      // b6: checkcast net/minecraft/class_151
      // b9: invokestatic org/rusherhack/client/api/ui/window/content/component/ComboBoxComponent.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // bc: athrow
      // bd: aload 1
      // be: ldc2_w 2925756012125445750
      // c1: lload 2
      // c2: pop2
      // c3: pop2
      // c4: invokevirtual org/rusherhack/client/api/ui/window/content/component/ComboBoxComponent.getCallback ()Ljava/util/function/Consumer;
      // c7: goto d7
      // ca: ldc2_w 2925824968796458112
      // cd: lload 2
      // ce: pop2
      // cf: pop2
      // d0: checkcast net/minecraft/class_151
      // d3: invokestatic org/rusherhack/client/api/ui/window/content/component/ComboBoxComponent.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // d6: athrow
      // d7: aload 1
      // d8: ldc2_w 2926168868087984833
      // db: lload 2
      // dc: pop2
      // dd: pop2
      // de: invokevirtual org/rusherhack/client/api/ui/window/content/component/ComboBoxComponent.getSelectedOption ()Ljava/lang/String;
      // e1: ldc2_w 2926073171277514506
      // e4: lload 2
      // e5: pop2
      // e6: pop2
      // e7: invokeinterface java/util/function/Consumer.accept (Ljava/lang/Object;)V 2
      // ec: return
   }

   @Override
   public boolean mouseClicked(double var1, double var3, int var5) {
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
               case 0 -> 16;
               case 1 -> 36;
               case 2 -> 38;
               case 3 -> 60;
               case 4 -> 51;
               case 5 -> 0;
               case 6 -> 33;
               case 7 -> 11;
               case 8 -> 21;
               case 9 -> 52;
               case 10 -> 25;
               case 11 -> 43;
               case 12 -> 41;
               case 13 -> 20;
               case 14 -> 35;
               case 15 -> 31;
               case 16 -> 42;
               case 17 -> 56;
               case 18 -> 50;
               case 19 -> 62;
               case 20 -> 45;
               case 21 -> 40;
               case 22 -> 61;
               case 23 -> 49;
               case 24 -> 32;
               case 25 -> 29;
               case 26 -> 59;
               case 27 -> 46;
               case 28 -> 24;
               case 29 -> 63;
               case 30 -> 55;
               case 31 -> 30;
               case 32 -> 39;
               case 33 -> 7;
               case 34 -> 26;
               case 35 -> 5;
               case 36 -> 9;
               case 37 -> 37;
               case 38 -> 57;
               case 39 -> 28;
               case 40 -> 54;
               case 41 -> 58;
               case 42 -> 14;
               case 43 -> 48;
               case 44 -> 23;
               case 45 -> 13;
               case 46 -> 10;
               case 47 -> 4;
               case 48 -> 44;
               case 49 -> 3;
               case 50 -> 17;
               case 51 -> 15;
               case 52 -> 6;
               case 53 -> 12;
               case 54 -> 8;
               case 55 -> 53;
               case 56 -> 19;
               case 57 -> 18;
               case 58 -> 1;
               case 59 -> 22;
               case 60 -> 34;
               case 61 -> 27;
               case 62 -> 47;
               default -> 2;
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
      c[0] = "gOTuz2{UV)`&kV\u001d8d.mSGui7a\u0013F2&0aSW4\u007fikR]/m)|\u0013P4e7gSV5|iKR^9g\u0005gEp4e7gSV5|";
      c[1] = "R,\\9_DL$Fv\u0017DV.^1\u001e_\u0016\u000eE6\u0002DU(X";
      c[2] = "y%|5jNr*mz\u0017Va-d3";
      c[3] = "q7Fb\u0003\"m-D>\u00196}.\u000f/\u001d>{+Ub\u0010'wkT%_ w+E#\u0006y}*O8\u00149jkB#\u001c'q+D\"\u0005yJ Y828s5N\"\u00149j";
      c[4] = "\u0014f";
      c[5] = "b\"\u0016\u001dC%|*\fR,\"z\"\u00190\u0004#|";
      c[6] = int.class;
      d[6] = "java/lang/Integer";
      c[7] = "Wu/ Nf\\z>o/hWq:5";
      c[8] = "'\t$\t\b '\t3U\u0004/=B3K\u0004::3a\u0012T";
      c[9] = "2\u0010XW95,\u0018B\u0018T/4\u001dKUc)7\u001f";
      c[10] = boolean.class;
      d[10] = "java/lang/Boolean";
      c[11] = "N\fN\u000b|xP\u0004TD\u0013\u007fV\fA\u0019";
      c[12] = "X\u0004\u000b\u001f\u000bY-$\u0000\u0010\u001a\u0016L*\u000b\u001b\u001eL8";
      c[13] = "M9`z\u001a\u0002S1z5x\u001eT,";
      c[14] = double.class;
      d[14] = "java/lang/Double";
      c[15] = "\u000bAV\u0015=j\u0015ILZZk\u0004RA\u0000|m";
      c[16] = "w\u001bfHu[k\u0001d\u0014oO{\u0002/\u0005kG}\u0007uHf^qGs\u0003iJ}\u001b/\u0000h@lGH h@l;d\bcKj\fs";
      c[17] = "\u000f[,-\u000b2\u0013A.q\u0011&\u0003Be`\u0015.\u0005G?-\u00187\t\u0007>jW0\tG/l\u000ei\u0003F%w\u001c)\u0014\u0007\u001cj\u0017#\u000f^\bl\u00173\u0005G?";
      c[18] = void.class;
      d[18] = "java/lang/Void";
      c[19] = "gK\u0014,^o+\u000f\u0015CȱTl\fN\u007f[=$T\u00142";
      c[20] = "^YYKR\u0016\u0006ZT\u0014<\u000f\u0019F_E@\t\u001f+LW\u0005\nXM\u001dQ\u0006\u0007e";
      c[21] = "\u0015\bA*\u001f\u0001O\u0002\u0000&a\u0094/\u0003\u00161\u001f\u0018_\u0002\u0006?Zz";
      c[22] = "Rm\u0014FU\u0003\nn\u0019\u0019;\u0010\u000ey\u0014HZ\u001d\u0012\u001fU\u001fD\u0004Wo\u0007[I\ti \bE\u0007\u001c\u0012%XHT{";
      c[23] = "@rEccO\u0018qH<\rX\u0016|98jS\u0011<\u0002btHJ\u0000\u0004:rHEpV~\u007fE{";
      c[24] = "&bW\u00177@j&Vx%\u0016k[\u0016\u00158{(|\nD9\u0000-,\u0007\u0017^\u0010gu\b\u001a%\u0000fl\u0017x";
      c[25] = "col\u001deqsy \u0012\u001b\u007fd\u007f\n\baqol\u000e\u0015wli\u0003kMx,ej#\u0015\"a\tj`Ebisq3E{\u0010";
      c[26] = "liB\u000bO$$1\u0018F# /-HSX\f96FMN\u0006?+L7\u0019t5lM^Q,o!!\bC)j7Z\r\u0013$9P";
      c[27] = "/\u0013\u0006\u0012-\u000ecW\u0007}Ʀ5a\u0003\u0001G'[a\u0015F";
      c[28] = "/F8\u0013G\u0018wE5L)\txX\r\u0010M`*U\u007f\tF\r(V\"\u0014)_tPx\u0013RZ$]+t";
      c[29] = "7\u0001x\u00037\u0012f\u0007{\u000e\n\u00123\n=g7J!\u0005\u007f\u0017e\u000e,\bA";
      c[30] = "\u0016R\u0013&V8P]\u00170<+Rk\b'@B\u0019@\u0013:D8T\u0014\u000fl<sO\u001f\fbSyDT\u0014\\";
      c[31] = "\n*\u0015A[XFn\u0014.чc\u0000&PI\\\u001bX%]\u0016";
      c[32] = "3QSa/v\u007f\u0015R\u000e) ~d\u0003j\"'kD\t\u000e9#<\u0015\t`95{/";
      c[33] = "\u00035fh/\\R3ee\u0012Z\u00035\u0019abFjq?h.]\u0011toe}:";
      c[34] = "i\u0018\u000260G%\\\u0003Y6\u0011$=V=4\u0017$\u000bWYcE;ZW0+\u001da\u0017;";
      c[35] = ")._^'#ej^1'\u0018% [Cut)>_XN%hm\u0014\n\")vi\u000f1";
      c[36] = "\u0001NVz\u0001GM\nW\u0015ĳ|Y\u0001^l\u0011\u0006BR^u";
      c[37] = "WGdLH\u0018PJ1\u00113\u001ePK\u0011GU\rgZ9L^\u000bPM_J_LTI>ZI\u0000[7";
      c[38] = "\u0015\u0007-yFuYC,\u0016@#X\"yrB%X\u0014xQW2E\u001er\u0016\u0015wGEx\u007f]/\u001d\b\u0014";
      c[39] = "0\u001f5w'c0\trM-f$\u001cs1D0q\u000ets4b5\u0003yM/}&\u0017i6?|?\b\u000b";
      c[40] = "}\f2=;[1H3RД`s\u0012on5\u001bvBb=";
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
               var12 = f(527304172079807L, 0L);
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
               var23 = f(527304172079807L, 0L);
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
               var23 = f(527304172079807L, 0L);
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
         if (var8 != 227 && var8 != 239 && var8 != 244 && var8 != 'D') {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 251) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 214) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 227) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 239) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 244) {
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
         throw new RuntimeException("org/rusherhack/client/api/ui/window/content/component/ComboBoxComponent" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
