package org.rusherhack.client.api.feature.hud;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.constant.Constable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.class_1041;
import net.minecraft.class_310;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.bind.IBindManager;
import org.rusherhack.client.api.feature.command.ToggleableFeatureCommand;
import org.rusherhack.client.api.feature.command.arg.BlockReference;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.system.Fonts;
import org.rusherhack.client.api.system.IHudManager;
import org.rusherhack.client.api.ui.ScaledElementBase;
import org.rusherhack.client.api.ui.hud.HudHandlerBase;
import org.rusherhack.client.api.ui.theme.IThemeManager;
import org.rusherhack.core.bind.IBindable;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.CommandUtils;
import org.rusherhack.core.event.listener.EventListener;
import org.rusherhack.core.feature.IFeatureConfigurable;
import org.rusherhack.core.logging.ILog;
import org.rusherhack.core.logging.ILoggable;
import org.rusherhack.core.logging.ILogger;
import org.rusherhack.core.setting.Setting;

public abstract class HudElement extends ScaledElementBase implements IHudElement, IBindable, EventListener, ILoggable, Globals {
   private double Λ;
   private boolean Ӏ;
   public final ILogger logger;
   public HudElement$SnapPoint snapPoint;
   private final String δ;
   private double ŭ;
   public HudElement$Alignment alignment;
   private final List<Setting<?>> ResizeableHudElementImpl4;
   private String Rusherhack$80;
   private String ResizeableWindowImpl7;
   public boolean dragging;
   private static int[] EventCancellableImpl5;
   private static final Map l = new HashMap(13);

   @Override
   public IFontRenderer getFontRenderer() {
      RusherHackAPI.fonts();
      return Fonts.getHudFontRenderer();
   }

   public void setStartX(double param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.modules.decompiler.exps.Exprent.getAllExprents()" because "exprent" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:255)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:256)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:147)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:47)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:440)
      //
      // Bytecode:
      // 00: aload 0
      // 01: invokestatic org/rusherhack/client/api/feature/hud/HudElement.getAlignment ()Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment;
      // 04: invokestatic org/rusherhack/client/api/feature/hud/HudElement$Alignment.ordinal ()I
      // 07: tableswitch 70 0 4 33 33 60 33 60
      // 28: aload 0
      // 29: goto 33
      // 2c: checkcast java/lang/Throwable
      // 2f: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 32: athrow
      // 33: bipush 0
      // 34: ifne 33
      // 37: dload 1
      // 38: invokestatic org/rusherhack/client/api/feature/hud/HudElement.setX (D)V
      // 3b: return
      // 3c: checkcast java/lang/Throwable
      // 3f: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 42: athrow
      // 43: aload 0
      // 44: dload 1
      // 45: aload 0
      // 46: invokestatic org/rusherhack/client/api/ui/ScaledElementBase.getScaledWidth ()D
      // 49: dadd
      // 4a: invokestatic org/rusherhack/client/api/feature/hud/HudElement.setX (D)V
      // 4d: return
   }

   public void setStartY(double param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.modules.decompiler.exps.Exprent.getAllExprents()" because "exprent" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:255)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:256)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:147)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:47)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:440)
      //
      // Bytecode:
      // 00: aload 0
      // 01: invokestatic org/rusherhack/client/api/feature/hud/HudElement.getAlignment ()Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment;
      // 04: invokestatic org/rusherhack/client/api/feature/hud/HudElement$Alignment.ordinal ()I
      // 07: tableswitch 70 0 4 33 33 33 60 60
      // 28: aload 0
      // 29: goto 33
      // 2c: checkcast java/lang/Throwable
      // 2f: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 32: athrow
      // 33: bipush 0
      // 34: ifne 33
      // 37: dload 1
      // 38: invokestatic org/rusherhack/client/api/feature/hud/HudElement.setY (D)V
      // 3b: return
      // 3c: checkcast java/lang/Throwable
      // 3f: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 42: athrow
      // 43: aload 0
      // 44: dload 1
      // 45: aload 0
      // 46: invokestatic org/rusherhack/client/api/ui/ScaledElementBase.getScaledHeight ()D
      // 49: dadd
      // 4a: invokestatic org/rusherhack/client/api/feature/hud/HudElement.setY (D)V
      // 4d: return
   }

   public void setDescription(String var1) {
      String var9 = var1;
      HudElement var10 = this;
      String var8 = var9;
      var10.Rusherhack$80 = var8;
   }

   @Override
   public boolean reset() {
      HudElement var3 = this;
      boolean var4 = var3.reset();
      setStartX(100.0);
      setStartY(100.0);
      return var4;
   }

   public double getStartX() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.modules.decompiler.exps.Exprent.getAllExprents()" because "exprent" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:255)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:256)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:147)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:47)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:440)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: invokestatic org/rusherhack/client/api/feature/hud/HudElement.getX ()D
      // 05: dstore 3
      // 06: invokestatic org/rusherhack/client/api/feature/hud/HudElement.getAlignment ()Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment;
      // 09: invokestatic org/rusherhack/client/api/feature/hud/HudElement$Alignment.ordinal ()I
      // 0c: tableswitch 63 0 4 36 36 56 36 56
      // 30: dload 3
      // 31: goto 3b
      // 34: checkcast java/lang/Throwable
      // 37: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 3a: athrow
      // 3b: bipush 0
      // 3c: ifne 3b
      // 3f: dconst_0
      // 40: dadd
      // 41: dup2
      // 42: dstore 3
      // 43: dreturn
      // 44: dload 3
      // 45: aload 0
      // 46: invokestatic org/rusherhack/client/api/ui/ScaledElementBase.getScaledWidth ()D
      // 49: dsub
      // 4a: dstore 3
      // 4b: dload 3
      // 4c: dreturn
   }

   @Override
   public String getName() {
      return this.δ;
   }

   public HudElement(String var1) {
      String var18 = var1;
      HudElement var19 = this;
      int var10008 = 5 >> 3;
      int var10016 = 3 & 4;
      super();
      boolean var10018 = true;
      int var8 = var10016;
      var19.Ӏ = (var8 != 0);
      String var9 = "";
      var19.Rusherhack$80 = var9;
      var19.ResizeableHudElementImpl4 = new ArrayList<>();
      Object var10 = null;
      var19.snapPoint = (HudElement$SnapPoint)var10;
      HudElement$Alignment var11 = HudElement$Alignment.TOP_LEFT;
      var19.alignment = var11;
      boolean var10010 = true;
      int var12 = var10008;
      var19.dragging = (var12 != 0);
      double var13 = 0.0;
      var19.ŭ = var13;
      double var15 = 0.0;
      var19.Λ = var15;
      String var17;
      String var10001 = var17 = var18;
      var19.ResizeableWindowImpl7 = var17;
      var19.δ = var10001;
      var19.logger = RusherHackAPI.createLogger(getName());
      0.25.setX((double)var19);
      0.25.setY((double)var19);
      RusherHackAPI.getBindManager();
      IBindManager.register(var19);
   }

   public static HudElement$Alignment calculateAlignment(HudElement param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.modules.decompiler.exps.Exprent.getAllExprents()" because "exprent" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:255)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:256)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:147)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:47)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:440)
      //
      // Bytecode:
      // 00: invokestatic org/rusherhack/client/api/feature/hud/HudElement.Rusherhack$67 ()[I
      // 03: astore 3
      // 04: aload 0
      // 05: aload 3
      // 06: ifnonnull 83
      // 09: checkcast org/rusherhack/client/api/feature/hud/HudElement
      // 0c: getfield org/rusherhack/client/api/feature/hud/HudElement.snapPoint Lorg/rusherhack/client/api/feature/hud/HudElement$SnapPoint;
      // 0f: ifnull 82
      // 12: goto 1c
      // 15: checkcast java/lang/Throwable
      // 18: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1b: athrow
      // 1c: aload 0
      // 1d: checkcast org/rusherhack/client/api/feature/hud/HudElement
      // 20: getfield org/rusherhack/client/api/feature/hud/HudElement.snapPoint Lorg/rusherhack/client/api/feature/hud/HudElement$SnapPoint;
      // 23: invokestatic org/rusherhack/client/api/feature/hud/HudElement$SnapPoint.ordinal ()I
      // 26: tableswitch 41 0 4 58 73 77 81 88
      // 48: checkcast java/lang/Throwable
      // 4b: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 4e: athrow
      // 4f: new java/lang/MatchException
      // 52: dup
      // 53: aconst_null
      // 54: dup
      // 55: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 58: athrow
      // 59: checkcast java/lang/Throwable
      // 5c: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 5f: athrow
      // 60: getstatic org/rusherhack/client/api/feature/hud/HudElement$Alignment.TOP_LEFT Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment;
      // 63: bipush 0
      // 64: ifne 7b
      // 67: areturn
      // 68: checkcast java/lang/Throwable
      // 6b: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 6e: athrow
      // 6f: getstatic org/rusherhack/client/api/feature/hud/HudElement$Alignment.TOP_CENTER Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment;
      // 72: areturn
      // 73: getstatic org/rusherhack/client/api/feature/hud/HudElement$Alignment.TOP_RIGHT Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment;
      // 76: areturn
      // 77: getstatic org/rusherhack/client/api/feature/hud/HudElement$Alignment.BOTTOM_LEFT Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment;
      // 7a: areturn
      // 7b: goto 63
      // 7e: getstatic org/rusherhack/client/api/feature/hud/HudElement$Alignment.BOTTOM_RIGHT Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment;
      // 81: areturn
      // 82: aload 0
      // 83: invokestatic org/rusherhack/client/api/ui/ScaledElementBase.getScaledHeight ()D
      // 86: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 89: invokestatic net/minecraft/class_310.method_22683 ()Lnet/minecraft/class_1041;
      // 8c: invokestatic net/minecraft/class_1041.method_4502 ()I
      // 8f: i2d
      // 90: aload 3
      // 91: ifnonnull c2
      // 94: dcmpl
      // 95: ifle b1
      // 98: goto a2
      // 9b: checkcast java/lang/Throwable
      // 9e: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // a1: athrow
      // a2: aload 0
      // a3: checkcast org/rusherhack/client/api/feature/hud/HudElement
      // a6: getfield org/rusherhack/client/api/feature/hud/HudElement.alignment Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment;
      // a9: areturn
      // aa: checkcast java/lang/Throwable
      // ad: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // b0: athrow
      // b1: aload 0
      // b2: invokestatic org/rusherhack/client/api/feature/hud/HudElement.getX ()D
      // b5: aload 0
      // b6: invokestatic org/rusherhack/client/api/feature/hud/HudElement.getStartY ()D
      // b9: aload 0
      // ba: invokestatic org/rusherhack/client/api/ui/ScaledElementBase.getScaledHeight ()D
      // bd: ldc2_w 2.0
      // c0: ddiv
      // c1: dadd
      // c2: invokestatic org/rusherhack/client/api/feature/hud/HudElement.calculateAlignment (DD)Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment;
      // c5: areturn
   }

   @Override
   public void setToggled(boolean var1) {
      int[] var4 = Rusherhack$67();
      boolean var11 = var1;
      HudElement var12 = this;
      if (var12.Ӏ != var11) {
         try {
            if (var11) {
               onEnable();
            } else {
               onDisable();
            }
         } catch (Throwable var10) {
            getLogger();
            BlockReference.$("\u0012\u001c%\u0001%N \u0006>\u00022N#\u00010\t;\u00079\tw\u0006\"\nw\u000b;\u000b:\u000b9\u001aw\u0015g\u0013");
            int var10005 = 1;
            Object[] var10003 = new Object[2];
            var10005 = true;
            var10005 = 2 & 5;
            boolean var10007 = true;
            ((Object[])var10005)[var12] = (int)getName();
            int var10008 = 4 ^ 5;
            var10003[4 ^ 5] = var10;
            Object[] var9 = var10003;
            ILog.error((String)var10003, var9);
         }
      }
   }

   @Override
   public boolean mouseClicked(double var1, double var3, int var5) {
      int[] var8 = Rusherhack$67();
      int var19 = var5;
      HudElement var20 = this;
      if (var19 == 0) {
         int var21 = 2 ^ 3;
         Object var10004 = 2 ^ 3;
         double var13 = var20 - getStartX();
         ((HudElement)var1).ŭ = var13;
         double var15 = var20 - getStartY();
         var20.Λ = var15;
         boolean var10008 = true;
         double var17 = var3;
         var20.dragging = (boolean)var17;
         Object var18 = var10004;
         var20.snapPoint = (HudElement$SnapPoint)var18;
         var10004 = true;
         return null;
      } else {
         boolean var10002 = true;
         return false;
      }
   }

   @Override
   public void onKeybindEvent() {
      toggle();
   }

   public static HudElement$Alignment calculateAlignment(double param0, double param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: Invalid argument: OBJECT
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ConstExprent.getZeroConstant(ConstExprent.java:614)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:391)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:256)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:147)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:47)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:327)
      //
      // Bytecode:
      // 00: invokestatic org/rusherhack/client/api/feature/hud/HudElement.Rusherhack$67 ()[I
      // 03: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 06: invokestatic net/minecraft/class_310.method_22683 ()Lnet/minecraft/class_1041;
      // 09: astore 7
      // 0b: astore 6
      // 0d: dload 0
      // 0e: aload 7
      // 10: invokestatic net/minecraft/class_1041.method_4486 ()I
      // 13: i2f
      // 14: fconst_2
      // 15: fdiv
      // 16: f2d
      // 17: dcmpg
      // 18: aload 6
      // 1a: ifnonnull 2d
      // 1d: ifge 2c
      // 20: goto 23
      // 23: bipush 3
      // 24: bipush 1
      // 25: ishr
      // 26: dup
      // 27: dup
      // 28: pop2
      // 29: goto 30
      // 2c: bipush 0
      // 2d: bipush 1
      // 2e: dup
      // 2f: pop2
      // 30: istore 1
      // 31: dload 2
      // 32: aload 7
      // 34: invokestatic net/minecraft/class_1041.method_4502 ()I
      // 37: i2f
      // 38: fconst_2
      // 39: fdiv
      // 3a: f2d
      // 3b: dcmpg
      // 3c: aload 6
      // 3e: ifnonnull 51
      // 41: ifgt 50
      // 44: goto 47
      // 47: bipush 4
      // 48: bipush 5
      // 49: ixor
      // 4a: dup
      // 4b: dup
      // 4c: pop2
      // 4d: goto 54
      // 50: bipush 0
      // 51: bipush 1
      // 52: dup
      // 53: pop2
      // 54: istore 7
      // 56: iload 1
      // 57: aload 6
      // 59: ifnonnull 77
      // 5c: ifeq 76
      // 5f: goto 62
      // 62: iload 7
      // 64: aload 6
      // 66: ifnonnull 77
      // 69: goto 6c
      // 6c: ifeq 76
      // 6f: goto 72
      // 72: getstatic org/rusherhack/client/api/feature/hud/HudElement$Alignment.TOP_LEFT Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment;
      // 75: areturn
      // 76: iload 1
      // 77: aload 6
      // 79: ifnonnull 88
      // 7c: ifeq 86
      // 7f: goto 82
      // 82: getstatic org/rusherhack/client/api/feature/hud/HudElement$Alignment.BOTTOM_LEFT Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment;
      // 85: areturn
      // 86: iload 7
      // 88: ifeq 8f
      // 8b: getstatic org/rusherhack/client/api/feature/hud/HudElement$Alignment.TOP_RIGHT Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment;
      // 8e: areturn
      // 8f: getstatic org/rusherhack/client/api/feature/hud/HudElement$Alignment.BOTTOM_RIGHT Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment;
      // 92: areturn
   }

   @Override
   public String getReferenceKey() {
      return "feature.hud_element." + IHudElement.super.getReferenceKey();
   }

   public JsonElement serialize() {
      int[] var3;
      HudElement var4;
      String var20;
      String var21;
      label54: {
         var4 = this;
         int[] var10000 = Rusherhack$67();
         var19 = new JsonObject();
         var3 = var10000;
         String var10001 = ">O,Q";
         String var10003 = "\u0017";
         String var10009 = CommandUtils.$("#@ D");
         String var12 = var4.δ;
         JsonObject.addProperty(var10009, var12);
         String var10008 = BlockReference.$((String)var19);
         Boolean var13 = var4.Ӏ;
         JsonObject.addProperty(var10008, var13);
         var21 = CommandUtils.$("\u001a8\t0\u00022\n");
         Double var14 = var4.getX();
         JsonObject.addProperty(var21, var14);
         var20 = BlockReference.$((String)var19);
         Double var15 = var4.getY();
         JsonObject.addProperty(var20, var15);
         CommandUtils.$("Y");
         var20 = var4.snapPoint;
         var21 = var3;
         if (var3 == null) {
            if (var4.snapPoint == null) {
               var20 = BlockReference.$("9\u001b;\u0002");
               break label54;
            }

            var20 = var4.snapPoint;
         }

         var21 = HudElement$SnapPoint.name();
      }

      Constable var22;
      Object var23;
      label48: {
         Object var16 = var21;
         JsonObject.addProperty(var20, (String)var16);
         CommandUtils.$("@!H*O D#U");
         var22 = var4.alignment;
         var23 = var3;
         if (var3 == null) {
            if (var4.alignment == null) {
               var22 = BlockReference.$("9\u001b;\u0002");
               break label48;
            }

            var22 = var4.alignment;
         }

         var23 = HudElement$Alignment.name();
      }

      Object var17 = var23;
      JsonObject.addProperty((String)var22, (String)var17);
      if (!List.isEmpty()) {
         JsonArray var5 = new JsonArray();
         Iterator var6 = List.iterator();

         label39:
         while (true) {
            Iterator var10011 = Iterator.hasNext();

            int var10013;
            do {
               if (var10011 == false) {
                  break label39;
               }

               var10011 = var6;
               Setting var7 = (Setting)Iterator.next();
               var10013 = 3 & 4;
               boolean var10015 = true;
            } while (var3 != null);

            if (Setting.shouldSerialize((var10013 != 0))) {
               JsonArray.add(Setting.serialize());
               if (var3 != null) {
                  break;
               }
            }
         }

         String var10012 = CommandUtils.$(">D9U$O*R");
         JsonArray var18 = var5;
         JsonObject.add(var10012, (JsonElement)var18);
      }

      return var19;
   }

   public HudElement$SnapPoint getSnapPoint() {
      return this.snapPoint;
   }

   public boolean shouldUpdateAlignment() {
      int var10002 = 3 & 5;
      return true & true;
   }

   @Override
   public boolean isListening() {
      return this.Ӏ;
   }

   public AbstractCommand createCommand() {
      return new ToggleableFeatureCommand(this);
   }

   @Override
   public void onEnable() {
      int var7 = 3 >> 1;
      this.Ӏ = (var7 != 0);
   }

   @Override
   public ILogger getLogger() {
      return this.logger;
   }

   @Override
   public boolean isDragging() {
      return this.dragging;
   }

   public HudElement$Alignment getAlignment() {
      return this.alignment;
   }

   @Override
   public void setX(double var1) {
      HudElement var5 = this;
      class_1041 var6 = class_310.method_22683();
      var1 = var6 / class_1041.method_4486();
      var5.setX(var1);
   }

   @Override
   public boolean isToggled() {
      return this.Ӏ;
   }

   @Override
   public String getDescription() {
      return this.Rusherhack$80;
   }

   public double getStartY() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: dup
      // 02: invokestatic org/rusherhack/client/api/feature/hud/HudElement.getY ()D
      // 05: dstore 3
      // 06: invokestatic org/rusherhack/client/api/feature/hud/HudElement.getAlignment ()Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment;
      // 09: invokestatic org/rusherhack/client/api/feature/hud/HudElement$Alignment.ordinal ()I
      // 0c: tableswitch 63 0 4 36 36 36 56 56
      // 30: dload 3
      // 31: goto 3b
      // 34: checkcast java/lang/Throwable
      // 37: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 3a: athrow
      // 3b: bipush 0
      // 3c: ifne 3b
      // 3f: dconst_0
      // 40: dadd
      // 41: dup2
      // 42: dstore 3
      // 43: dreturn
      // 44: dload 3
      // 45: aload 0
      // 46: invokestatic org/rusherhack/client/api/ui/ScaledElementBase.getScaledHeight ()D
      // 49: dsub
      // 4a: dstore 3
      // 4b: dload 3
      // 4c: dreturn
   }

   @Override
   public String getDisplayName() {
      return this.ResizeableWindowImpl7;
   }

   public void setSnapPoint(HudElement$SnapPoint var1) {
      HudElement$SnapPoint var9 = var1;
      HudElement var10 = this;
      HudElement$SnapPoint var8 = var9;
      var10.snapPoint = var8;
   }

   @Override
   public String getBindReference() {
      CommandUtils.$("+D,U8S(~%T)D!D D#U\u0012U\"F*M(~hR");
      int var10003 = 5 >> 2;
      Object[] var10001 = new Object[5 >> 2];
      boolean var8 = true;
      var8 = (3 >> 2 != 0);
      boolean var10005 = true;
      ((Object[])this)[getName()] = String.toLowerCase();
      Object var7 = var8;
      return String.format((String)var10001, (Object[])var7);
   }

   public boolean deserialize(JsonElement var1) {
      int[] var4 = Rusherhack$67();
      HudElement var21 = this;
      boolean var10001 = JsonElement.isJsonObject();
      if (var4 == null) {
         if (var10001 && (var4 != null || !JsonElement.isJsonNull())) {
            JsonObject var19 = JsonElement.getAsJsonObject();
            boolean var27 = JsonObject.has(BlockReference.$("9\u000f:\u000b"));
            if (var4 == null) {
               if (var27) {
                  JsonObject.get(CommandUtils.$("#@ D"));
                  JsonElement.getAsString();
                  boolean var10006 = String.equalsIgnoreCase(var21.δ);
                  if (var4 != null) {
                     return (boolean)var19;
                  }

                  if (var10006) {
                     JsonObject var10007 = JsonObject.has(BlockReference.$("\u001a8\t0\u00022\n"));
                     if (var4 == null) {
                        if (var10007 != false) {
                           JsonElement var10009 = JsonObject.get(CommandUtils.$("U\"F*M(E"));
                           boolean var11 = JsonElement.getAsBoolean();
                           ((HudElement)var10009).Ӏ = var11;
                        }

                        var10007 = var19;
                        JsonObject.has(BlockReference.$("\u0016"));
                     }

                     if (var4 == null) {
                        if (var10007 != false) {
                           JsonObject.get(CommandUtils.$("Y")).setX(JsonElement.getAsDouble());
                        }

                        var10007 = var19;
                        JsonObject.has(BlockReference.$("\u0017"));
                     }

                     label184: {
                        String var10008;
                        label185: {
                           if (var4 == null) {
                              if (var10007 != false) {
                                 JsonObject.get(CommandUtils.$("X")).setY(JsonElement.getAsDouble());
                              }

                              var10007 = var19;
                              var10008 = BlockReference.$("$\u00006\u001e");
                              if (var4 != null) {
                                 break label185;
                              }

                              JsonObject.has(var10008);
                           }

                           if (var10007 == false) {
                              break label184;
                           }

                           var10008 = CommandUtils.$(">O,Q");
                        }

                        JsonObject.get(var10008);
                        String var5 = JsonElement.getAsString();

                        try {
                           HudElement$SnapPoint var12 = HudElement$SnapPoint.valueOf(var5);
                           var21.snapPoint = var12;
                        } catch (IllegalArgumentException var18) {
                           Object var13 = null;
                           var21.snapPoint = (HudElement$SnapPoint)var13;
                        }
                     }

                     label138: {
                        label187: {
                           Object var10010 = BlockReference.$("\u000f;\u00070\u0000:\u000b9\u001a");
                           if (var4 == null) {
                              if (!JsonObject.has((String)var10010)) {
                                 break label187;
                              }

                              var10010 = var19;
                              CommandUtils.$("@!H*O D#U");
                           }

                           JsonObject.get((String)var10010);
                           String var22 = JsonElement.getAsString();

                           try {
                              HudElement$Alignment var14 = HudElement$Alignment.valueOf(var22);
                              var21.alignment = var14;
                              break label138;
                           } catch (IllegalArgumentException var17) {
                              Object var15 = null;
                              var21.alignment = (HudElement$Alignment)var15;
                              if (var4 == null) {
                                 break label138;
                              }
                           }
                        }

                        Object var10002 = getX();
                        HudElement$Alignment var16 = calculateAlignment((double)var21, getY());
                        ((HudElement)var10002).alignment = var16;
                     }

                     var10001 = JsonObject.has(BlockReference.$("$\u000b#\u001a>\u00000\u001d"));
                     if (var4 == null) {
                        if (var10001) {
                           JsonObject.get(CommandUtils.$(">D9U$O*R"));
                           JsonArray var23 = JsonElement.getAsJsonArray();
                           Iterator var6 = JsonArray.iterator();

                           while (Iterator.hasNext()) {
                              JsonElement var20 = (JsonElement)Iterator.next();
                              if (var4 == null) {
                                 boolean var29 = JsonElement.isJsonObject();
                                 if (var4 != null) {
                                    return (boolean)var19;
                                 }

                                 if (!var29) {
                                    continue;
                                 }

                                 JsonElement.getAsJsonObject();
                                 JsonObject.get(BlockReference.$("9\u000f:\u000b"));
                              }

                              String var24 = JsonElement.getAsString();
                              Setting var25;
                              if (var4 != null || (var25 = IFeatureConfigurable.getSetting(var24)) != null) {
                                 Setting.deserialize(var20);
                                 if (var4 != null) {
                                    break;
                                 }
                              }
                           }
                        }

                        var10001 = true;
                        var27 = true;
                     }

                     return var10001;
                  }
               }

               var27 = false;
               boolean var10005 = true;
            }

            return var27;
         }

         var10001 = false;
         boolean var10003 = true;
      }

      return var10001;
   }

   @Override
   public double getX() {
      HudElement var3 = this;
      class_310.method_22683();
      int var4 = class_1041.method_4486();
      return var3.getX() * var4;
   }

   @Override
   public double getY() {
      HudElement var3 = this;
      class_310.method_22683();
      int var4 = class_1041.method_4502();
      return var3.getY() * var4;
   }

   public void correctPosition(HudElement$Alignment var1, HudElement$Alignment var2) {
      int[] var5;
      double var6;
      double var8;
      HudElement$Alignment var10003;
      var5 = Rusherhack$67();
      var14 = var1;
      var6 = ScaledElementBase.getScaledWidth();
      var8 = ScaledElementBase.getScaledHeight();
      var10003 = HudElement$Alignment.equals(HudElement$Alignment.TOP_LEFT);
      label297:
      if (var5 == null) {
         label294:
         if (var10003 == false) {
            var10003 = var14;
            boolean var10004 = HudElement$Alignment.equals(HudElement$Alignment.BOTTOM_LEFT);
            if (var5 == null) {
               if (var10004) {
                  break label294;
               }

               var10004 = false;
            }

            boolean var10006 = true;
            break label297;
         }

         var10003 = true;
         boolean var10005 = true;
      }

      HudElement$Alignment var10;
      HudElement$Alignment var20;
      var10 = var10003;
      var20 = HudElement$Alignment.equals(HudElement$Alignment.TOP_RIGHT);
      label286:
      if (var5 == null) {
         label283:
         if (var20 == false) {
            var20 = var14;
            boolean var21 = HudElement$Alignment.equals(HudElement$Alignment.BOTTOM_RIGHT);
            if (var5 == null) {
               if (var21) {
                  break label283;
               }

               var21 = false;
            }

            boolean var10007 = true;
            break label286;
         }

         var20 = true;
         boolean var24 = true;
      }

      HudElement$Alignment var11;
      HudElement$Alignment var23;
      var11 = var20;
      var23 = HudElement$Alignment.equals(HudElement$Alignment.TOP_LEFT);
      label275:
      if (var5 == null) {
         label272:
         if (var23 == false) {
            var23 = var14;
            boolean var25 = HudElement$Alignment.equals(HudElement$Alignment.TOP_RIGHT);
            if (var5 == null) {
               if (var25) {
                  break label272;
               }

               var25 = false;
            }

            boolean var10008 = true;
            break label275;
         }

         var23 = true;
         boolean var29 = true;
      }

      HudElement$Alignment var12;
      HudElement$Alignment var27;
      var12 = var23;
      var27 = HudElement$Alignment.equals(HudElement$Alignment.BOTTOM_LEFT);
      label264:
      if (var5 == null) {
         label261:
         if (var27 == false) {
            var27 = var14;
            boolean var30 = HudElement$Alignment.equals(HudElement$Alignment.BOTTOM_RIGHT);
            if (var5 == null) {
               if (var30) {
                  break label261;
               }

               var30 = false;
            }

            boolean var10009 = true;
            break label264;
         }

         var27 = true;
         boolean var34 = true;
      }

      HudElement$Alignment var13;
      boolean var32;
      label253: {
         label324: {
            var13 = var27;
            label250:
            if (var5 == null) {
               if (var11 != false) {
                  var32 = HudElement$Alignment.equals(HudElement$Alignment.TOP_LEFT);
                  if (var5 != null) {
                     break label253;
                  }

                  if (var32) {
                     break label324;
                  }

                  boolean var35 = HudElement$Alignment.equals(HudElement$Alignment.BOTTOM_LEFT);
                  if (var5 != null) {
                     break label250;
                  }

                  if (var35) {
                     break label324;
                  }
               }

               boolean var28 = false;
            }

            var32 = true;
            boolean var36 = true;
            break label253;
         }

         var32 = true;
         boolean var39 = true;
      }

      boolean var37;
      label236: {
         label325: {
            var15 = var32;
            label233:
            if (var5 == null) {
               if (var10 != false) {
                  var37 = HudElement$Alignment.equals(HudElement$Alignment.TOP_RIGHT);
                  if (var5 != null) {
                     break label236;
                  }

                  if (var37) {
                     break label325;
                  }

                  boolean var40 = HudElement$Alignment.equals(HudElement$Alignment.BOTTOM_RIGHT);
                  if (var5 != null) {
                     break label233;
                  }

                  if (var40) {
                     break label325;
                  }
               }

               var32 = false;
            }

            var37 = true;
            boolean var41 = true;
            break label236;
         }

         var37 = true;
         boolean var10010 = true;
      }

      boolean var42;
      label219: {
         label326: {
            var16 = var37;
            label216:
            if (var5 == null) {
               if (var13 != false) {
                  var42 = HudElement$Alignment.equals(HudElement$Alignment.TOP_LEFT);
                  if (var5 != null) {
                     break label219;
                  }

                  if (var42) {
                     break label326;
                  }

                  boolean var44 = HudElement$Alignment.equals(HudElement$Alignment.TOP_RIGHT);
                  if (var5 != null) {
                     break label216;
                  }

                  if (var44) {
                     break label326;
                  }
               }

               var37 = false;
            }

            var42 = true;
            boolean var45 = true;
            break label219;
         }

         var42 = true;
         boolean var10011 = true;
      }

      boolean var46;
      label202: {
         label327: {
            var17 = var42;
            label199:
            if (var5 == null) {
               if (var12 != false) {
                  var46 = HudElement$Alignment.equals(HudElement$Alignment.BOTTOM_LEFT);
                  if (var5 != null) {
                     break label202;
                  }

                  if (var46) {
                     break label327;
                  }

                  boolean var48 = HudElement$Alignment.equals(HudElement$Alignment.BOTTOM_RIGHT);
                  if (var5 != null) {
                     break label199;
                  }

                  if (var48) {
                     break label327;
                  }
               }

               var42 = false;
            }

            var46 = true;
            boolean var49 = true;
            break label202;
         }

         var46 = true;
         boolean var10012 = true;
      }

      boolean var18 = var46;
      var46 = var15;
      if (var5 == null) {
         if (var15) {
            setX(getX() - var6);
         }

         var46 = var16;
      }

      if (var5 == null) {
         if (var46) {
            setX(getX() + var6);
         }

         var46 = var17;
      }

      if (var5 == null) {
         if (var46) {
            setY(getY() - var8);
         }

         var46 = var18;
      }

      if (var46) {
         setY(getY() + var8);
      }
   }

   @Override
   public void onDisable() {
      int var10001 = 3 & 4;
      boolean var10003 = true;
      int var7 = var10001;
      this.Ӏ = (var7 != 0);
   }

   @Override
   public void mouseReleased(double var1, double var3, int var5) {
      int[] var8 = Rusherhack$67();
      int var14 = var5;
      HudElement var15 = this;
      if (isDragging() && var14 == 0) {
         int var10002 = 3 >> 2;
         boolean var10004 = true;
         int var13 = var10002;
         var15.dragging = (var13 != 0);
      }
   }

   @Override
   public boolean isHovered(double var1, double var3) {
      RusherHackAPI.getThemeManager();
      IThemeManager.getHudHandler();
      double var11 = var3;
      double var13 = var1;
      return HudHandlerBase.isElementHovered(this, var13, var11);
   }

   public void setDisplayName(String var1) {
      String var9 = var1;
      HudElement var10 = this;
      String var8 = var9;
      var10.ResizeableWindowImpl7 = var8;
   }

   @Override
   public void mouseMoved(double var1, double var3) {
      if (isDragging()) {
         setStartX(var1 - this.ŭ);
         setStartY(this - this.Λ);
      }
   }

   public HudElement(String var1, String var2) {
      String var3 = var2;
      HudElement var4 = this;
      this(var1);
      setDescription(var3);
   }

   @Override
   public void setY(double var1) {
      HudElement var5 = this;
      class_1041 var6 = class_310.method_22683();
      var1 = var6 / class_1041.method_4502();
      var5.setY(var1);
   }

   @Override
   public double getScale() {
      RusherHackAPI.getHudManager();
      return IHudManager.getScale();
   }

   @Override
   public List<Setting<?>> getSettings() {
      return this.ResizeableHudElementImpl4;
   }

   @Override
   public void render(RenderContext var1, double var2, double var4) {
      int[] var8 = Rusherhack$67();
      HudElement var9 = this;
      if (var8 == null && shouldUpdateAlignment()) {
         HudElement$Alignment var19 = calculateAlignment(var9);
         if (var8 == null && !HudElement$Alignment.equals(var19)) {
            HudElement$Alignment var14 = var19;
            correctPosition(var9.alignment, var14);
            HudElement var15 = var9;
            ((HudElement)var19).alignment = var15;
         }
      }

      double var16 = var4;
      double var18 = var2;
      IHudElement.renderContent(var1, var18, var16);
   }

   @Override
   public void toggle() {
      int[] var3 = Rusherhack$67();
      int var10002;
      if (!isToggled()) {
         var10002 = 2 ^ 3;
         int var10004 = 2 ^ 3;
      } else {
         var10002 = 0;
         boolean var4 = true;
      }

      setToggled((var10002 != 0));
   }

   public static void Rusherhack$111(int[] var0) {
      EventCancellableImpl5 = var0;
   }

   public static int[] Rusherhack$67() {
      return EventCancellableImpl5;
   }

   static {
      Rusherhack$111((int[])null);
   }

   private static Throwable a(Throwable var0) {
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
            int var6 = (char)((char)(var5 & 31) << 6);
            var5 = var0[++var4];
            var6 = (char)(var6 | (char)(var5 & 63));
            var3[var1++] = (char)var6;
         } else if (var4 < var2 - 2) {
            int var12 = (char)((char)(var5 & 15) << '\f');
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63) << 6);
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63));
            var3[var1++] = (char)var12;
         }
      }

      return new String(var3, 0, var1);
   }
}
