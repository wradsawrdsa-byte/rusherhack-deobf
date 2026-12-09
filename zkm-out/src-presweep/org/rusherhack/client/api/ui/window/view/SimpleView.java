package org.rusherhack.client.api.ui.window.view;

import java.util.Iterator;
import java.util.List;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.window.content.WindowContent;

public class SimpleView extends WindowView {
   public double topPadding;
   public double contentPadding;
   public double leftPadding;
   public SimpleView$Alignment horizontalAlignment;
   private double ArgImpl11;
   public SimpleView$VerticalAlignment verticalAlignment;

   public double getContentWidth() {
      SimpleView var6 = this;
      WindowContent var4 = 0.0;
      WindowView.Ť();
      List var10001 = var6.contentList;
      Iterator var8 = List.iterator();
      List var3 = var10001;

      Object var10002;
      while (true) {
         if (Iterator.hasNext()) {
            var10002 = var8;
            WindowContent var7 = (WindowContent)Iterator.next();
            WindowContent var10004 = WindowContent.getWidth();
            if (var3 != false) {
               break;
            }

            if (var3 == false) {
               if (var10004 <= var4) {
                  continue;
               }

               var10004 = var7;
               WindowContent.getWidth();
            }

            var4 = var10004;
            if (var3 == false) {
               continue;
            }
         }

         var10002 = var4;
         break;
      }

      return (double)var10002;
   }

   public double getLeftOffset() {
      return 0.0;
   }

   public double getTopOffset() {
      return 0.0;
   }

   public void setAlignment(SimpleView$Alignment var1) {
      SimpleView$Alignment var9 = var1;
      SimpleView var10 = this;
      SimpleView$Alignment var8 = var9;
      var10.horizontalAlignment = var8;
   }

   public void setViewWidthModifier(double var1) {
      double var9 = var1;
      this.ArgImpl11 = var9;
   }

   public void setContentPadding(double var1) {
      double var9 = var1;
      this.contentPadding = var9;
   }

   public SimpleView(String var1, Window var2, List<? extends WindowContent> var3) {
      List var20 = var3;
      SimpleView var21 = this;
      this(var1, var2, var20);
      SimpleView$Alignment var10 = SimpleView$Alignment.LEFT;
      var21.horizontalAlignment = var10;
      SimpleView$VerticalAlignment var11 = SimpleView$VerticalAlignment.TOP;
      var21.verticalAlignment = var11;
      double var12 = 2.0;
      var21.topPadding = var12;
      double var14 = 2.0;
      var21.leftPadding = var14;
      double var16 = 1.0;
      var21.contentPadding = var16;
      double var18 = 0.0;
      var21.ArgImpl11 = var18;
   }

   public double getContentHeight() {
      SimpleView var6 = this;
      boolean var10000 = WindowView.Ť();
      Object var4 = 0.0;
      boolean var3 = var10000;
      Iterator var8 = List.iterator();

      Iterator var10002;
      while (true) {
         if (!Iterator.hasNext()) {
            var10002 = (Iterator)var4;
            break;
         }

         var10002 = var8;
         WindowContent var7 = (WindowContent)Iterator.next();
         Object var10004 = var7 + (WindowContent.getHeight() + var6.contentPadding);
         if (var3) {
            break;
         }

         var4 = var10004;
      }

      return (double)var10002;
   }

   public void setTopPadding(double var1) {
      double var9 = var1;
      this.topPadding = var9;
   }

   @Override
   public double getViewWidth() {
      double var10000 = super.getViewWidth() + this.ArgImpl11 - this.leftPadding * 2.0;
      return this - getLeftOffset();
   }

   public SimpleView(Window var1, List<? extends WindowContent> var2) {
      List var19 = var2;
      SimpleView var20 = this;
      this(var1, var19);
      SimpleView$Alignment var9 = SimpleView$Alignment.LEFT;
      var20.horizontalAlignment = var9;
      SimpleView$VerticalAlignment var10 = SimpleView$VerticalAlignment.TOP;
      var20.verticalAlignment = var10;
      double var11 = 2.0;
      var20.topPadding = var11;
      double var13 = 2.0;
      var20.leftPadding = var13;
      double var15 = 1.0;
      var20.contentPadding = var15;
      double var17 = 0.0;
      var20.ArgImpl11 = var17;
   }

   public void setLeftPadding(double var1) {
      double var9 = var1;
      this.leftPadding = var9;
   }

   @Override
   public void renderViewContent(double param1, double param3) {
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
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:47)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:327)
      //
      // Bytecode:
      // 000: invokestatic org/rusherhack/client/api/ui/window/view/WindowView.Rusherhack$155 ()Z
      // 003: istore 7
      // 005: aload 0
      // 006: astore 11
      // 008: aload 11
      // 00a: iload 7
      // 00c: ifeq 07a
      // 00f: checkcast org/rusherhack/client/api/ui/window/view/SimpleView
      // 012: getfield org/rusherhack/client/api/ui/window/view/SimpleView.verticalAlignment Lorg/rusherhack/client/api/ui/window/view/SimpleView$VerticalAlignment;
      // 015: invokestatic org/rusherhack/client/api/ui/window/view/SimpleView$VerticalAlignment.ordinal ()I
      // 018: tableswitch 35 0 2 52 96 80
      // 034: checkcast java/lang/MatchException
      // 037: invokestatic org/rusherhack/client/api/ui/window/view/SimpleView.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 03a: athrow
      // 03b: new java/lang/MatchException
      // 03e: dup
      // 03f: aconst_null
      // 040: dup
      // 041: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 044: athrow
      // 045: checkcast java/lang/MatchException
      // 048: invokestatic org/rusherhack/client/api/ui/window/view/SimpleView.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 04b: athrow
      // 04c: aload 11
      // 04e: bipush 0
      // 04f: ifne 04e
      // 052: invokestatic org/rusherhack/client/api/ui/window/view/SimpleView.getTopOffset ()D
      // 055: aload 11
      // 057: checkcast org/rusherhack/client/api/ui/window/view/SimpleView
      // 05a: getfield org/rusherhack/client/api/ui/window/view/SimpleView.topPadding D
      // 05d: dadd
      // 05e: goto 08d
      // 061: checkcast java/lang/MatchException
      // 064: invokestatic org/rusherhack/client/api/ui/window/view/SimpleView.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 067: athrow
      // 068: aload 11
      // 06a: invokestatic org/rusherhack/client/api/ui/window/view/SimpleView.getViewHeight ()D
      // 06d: aload 11
      // 06f: invokestatic org/rusherhack/client/api/ui/window/view/SimpleView.getContentHeight ()D
      // 072: dsub
      // 073: dconst_1
      // 074: dsub
      // 075: goto 08d
      // 078: aload 11
      // 07a: invokestatic org/rusherhack/client/api/ui/window/view/SimpleView.getViewHeight ()D
      // 07d: ldc2_w 2.0
      // 080: ddiv
      // 081: aload 11
      // 083: invokestatic org/rusherhack/client/api/ui/window/view/SimpleView.getContentHeight ()D
      // 086: ldc2_w 2.0
      // 089: ddiv
      // 08a: dsub
      // 08b: dconst_1
      // 08c: dsub
      // 08d: dstore 8
      // 08f: aload 11
      // 091: invokestatic org/rusherhack/client/api/ui/window/view/WindowView.getContent ()Ljava/util/List;
      // 094: invokestatic java/util/List.iterator ()Ljava/util/Iterator;
      // 097: dup
      // 098: astore 10
      // 09a: invokestatic java/util/Iterator.hasNext ()Z
      // 09d: ifeq 240
      // 0a0: aload 10
      // 0a2: invokestatic java/util/Iterator.next ()Ljava/lang/Object;
      // 0a5: checkcast org/rusherhack/client/api/ui/window/content/WindowContent
      // 0a8: astore 0
      // 0a9: aload 11
      // 0ab: invokestatic org/rusherhack/client/api/ui/window/content/WindowContent.getX ()D
      // 0ae: aload 11
      // 0b0: dup_x2
      // 0b1: invokestatic org/rusherhack/client/api/ui/window/view/SimpleView.getLeftOffset ()D
      // 0b4: dadd
      // 0b5: aload 11
      // 0b7: checkcast org/rusherhack/client/api/ui/window/view/SimpleView
      // 0ba: getfield org/rusherhack/client/api/ui/window/view/SimpleView.leftPadding D
      // 0bd: dadd
      // 0be: dstore 12
      // 0c0: checkcast org/rusherhack/client/api/ui/window/view/SimpleView
      // 0c3: getfield org/rusherhack/client/api/ui/window/view/SimpleView.horizontalAlignment Lorg/rusherhack/client/api/ui/window/view/SimpleView$Alignment;
      // 0c6: invokestatic org/rusherhack/client/api/ui/window/view/SimpleView$Alignment.ordinal ()I
      // 0c9: tableswitch 115 0 2 27 59 97
      // 0e4: aload 0
      // 0e5: goto 0ef
      // 0e8: checkcast java/lang/MatchException
      // 0eb: invokestatic org/rusherhack/client/api/ui/window/view/SimpleView.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0ee: athrow
      // 0ef: bipush 0
      // 0f0: ifne 120
      // 0f3: dup
      // 0f4: dload 12
      // 0f6: invokestatic org/rusherhack/client/api/ui/window/content/WindowContent.setX (D)D
      // 0f9: pop2
      // 0fa: goto 13d
      // 0fd: checkcast java/lang/MatchException
      // 100: invokestatic org/rusherhack/client/api/ui/window/view/SimpleView.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 103: athrow
      // 104: aload 0
      // 105: dup
      // 106: dload 12
      // 108: aload 11
      // 10a: invokestatic org/rusherhack/client/api/ui/window/view/SimpleView.getViewWidth ()D
      // 10d: aload 0
      // 10e: invokestatic org/rusherhack/client/api/ui/window/content/WindowContent.getWidth ()D
      // 111: dsub
      // 112: ldc2_w 2.0
      // 115: ddiv
      // 116: dadd
      // 117: invokestatic org/rusherhack/client/api/ui/window/content/WindowContent.setX (D)D
      // 11a: pop2
      // 11b: iload 7
      // 11d: ifne 13d
      // 120: goto 0ef
      // 123: checkcast java/lang/MatchException
      // 126: invokestatic org/rusherhack/client/api/ui/window/view/SimpleView.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 129: athrow
      // 12a: aload 0
      // 12b: dload 12
      // 12d: aload 11
      // 12f: invokestatic org/rusherhack/client/api/ui/window/view/SimpleView.getViewWidth ()D
      // 132: dadd
      // 133: aload 0
      // 134: invokestatic org/rusherhack/client/api/ui/window/content/WindowContent.getWidth ()D
      // 137: dsub
      // 138: invokestatic org/rusherhack/client/api/ui/window/content/WindowContent.setX (D)D
      // 13b: pop2
      // 13c: aload 0
      // 13d: aload 11
      // 13f: invokestatic org/rusherhack/client/api/ui/window/content/WindowContent.getY ()D
      // 142: dload 8
      // 144: dadd
      // 145: invokestatic org/rusherhack/client/api/ui/window/content/WindowContent.setY (D)D
      // 148: pop2
      // 149: aload 0
      // 14a: invokestatic org/rusherhack/client/api/ui/window/content/WindowContent.getY ()D
      // 14d: aload 0
      // 14e: invokestatic org/rusherhack/client/api/ui/window/content/WindowContent.getHeight ()D
      // 151: dadd
      // 152: aload 11
      // 154: invokestatic org/rusherhack/client/api/ui/window/content/WindowContent.getY ()D
      // 157: dcmpg
      // 158: iload 7
      // 15a: ifeq 1a4
      // 15d: iflt 196
      // 160: goto 16a
      // 163: checkcast java/lang/MatchException
      // 166: invokestatic org/rusherhack/client/api/ui/window/view/SimpleView.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 169: athrow
      // 16a: aload 0
      // 16b: invokestatic org/rusherhack/client/api/ui/window/content/WindowContent.getY ()D
      // 16e: aload 11
      // 170: invokestatic org/rusherhack/client/api/ui/window/content/WindowContent.getY ()D
      // 173: aload 11
      // 175: invokestatic org/rusherhack/client/api/ui/window/view/WindowView.getHeight ()D
      // 178: dadd
      // 179: dcmpl
      // 17a: iload 7
      // 17c: ifeq 1a8
      // 17f: goto 189
      // 182: checkcast java/lang/MatchException
      // 185: invokestatic org/rusherhack/client/api/ui/window/view/SimpleView.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 188: athrow
      // 189: ifle 1a7
      // 18c: goto 196
      // 18f: checkcast java/lang/MatchException
      // 192: invokestatic org/rusherhack/client/api/ui/window/view/SimpleView.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 195: athrow
      // 196: bipush 1
      // 197: dup
      // 198: dup
      // 199: pop2
      // 19a: goto 1a4
      // 19d: checkcast java/lang/MatchException
      // 1a0: invokestatic org/rusherhack/client/api/ui/window/view/SimpleView.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1a3: athrow
      // 1a4: goto 1ab
      // 1a7: bipush 0
      // 1a8: bipush 1
      // 1a9: dup
      // 1aa: pop2
      // 1ab: istore 12
      // 1ad: iload 7
      // 1af: ifeq 23b
      // 1b2: iload 12
      // 1b4: ifne 229
      // 1b7: goto 1c1
      // 1ba: checkcast java/lang/MatchException
      // 1bd: invokestatic org/rusherhack/client/api/ui/window/view/SimpleView.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1c0: athrow
      // 1c1: aload 0
      // 1c2: iload 7
      // 1c4: ifeq 1ec
      // 1c7: goto 1d1
      // 1ca: checkcast java/lang/MatchException
      // 1cd: invokestatic org/rusherhack/client/api/ui/window/view/SimpleView.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1d0: athrow
      // 1d1: instanceof org/rusherhack/client/api/ui/window/view/WindowView
      // 1d4: ifeq 207
      // 1d7: goto 1e1
      // 1da: checkcast java/lang/MatchException
      // 1dd: invokestatic org/rusherhack/client/api/ui/window/view/SimpleView.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1e0: athrow
      // 1e1: aload 0
      // 1e2: goto 1ec
      // 1e5: checkcast java/lang/MatchException
      // 1e8: invokestatic org/rusherhack/client/api/ui/window/view/SimpleView.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1eb: athrow
      // 1ec: checkcast org/rusherhack/client/api/ui/window/view/WindowView
      // 1ef: astore 14
      // 1f1: aload 11
      // 1f3: aload 14
      // 1f5: dup_x1
      // 1f6: aload 11
      // 1f8: invokestatic org/rusherhack/client/api/ui/window/view/SimpleView.getViewWidth ()D
      // 1fb: invokestatic org/rusherhack/client/api/ui/window/view/WindowView.setViewWidth (D)V
      // 1fe: invokestatic org/rusherhack/client/api/ui/window/view/SimpleView.getViewHeight ()D
      // 201: dload 8
      // 203: dsub
      // 204: invokestatic org/rusherhack/client/api/ui/window/view/WindowView.setViewHeight (D)V
      // 207: aload 11
      // 209: invokestatic org/rusherhack/client/api/ui/window/view/WindowView.getHandler ()Lorg/rusherhack/client/api/ui/window/WindowHandlerBase;
      // 20c: invokestatic org/rusherhack/client/api/ui/window/WindowHandlerBase.getContentHandler ()Lorg/rusherhack/client/api/ui/window/WindowContentHandlerBase;
      // 20f: aload 0
      // 210: dload 1
      // 211: dload 3
      // 212: aload 11
      // 214: dstore 19
      // 216: dstore 21
      // 218: astore 23
      // 21a: checkcast org/rusherhack/client/api/ui/window/content/WindowContent
      // 21d: aload 23
      // 21f: dload 21
      // 221: dload 19
      // 223: checkcast org/rusherhack/client/api/ui/window/view/WindowView
      // 226: invokestatic org/rusherhack/client/api/ui/window/WindowContentHandlerBase.handleRenderContent (Lorg/rusherhack/client/api/ui/window/content/WindowContent;DDLorg/rusherhack/client/api/ui/window/view/WindowView;)V
      // 229: dload 8
      // 22b: aload 0
      // 22c: invokestatic org/rusherhack/client/api/ui/window/content/WindowContent.getHeight ()D
      // 22f: aload 11
      // 231: checkcast org/rusherhack/client/api/ui/window/view/SimpleView
      // 234: getfield org/rusherhack/client/api/ui/window/view/SimpleView.contentPadding D
      // 237: dadd
      // 238: dadd
      // 239: dstore 8
      // 23b: aload 10
      // 23d: goto 09a
      // 240: return
   }

   @Override
   public double getViewHeight() {
      double var10000 = super.getViewHeight() - this.topPadding * 2.0;
      return this - getTopOffset();
   }

   public void setVerticalAlignment(SimpleView$VerticalAlignment var1) {
      SimpleView$VerticalAlignment var9 = var1;
      SimpleView var10 = this;
      SimpleView$VerticalAlignment var8 = var9;
      var10.verticalAlignment = var8;
   }

   private static MatchException a(MatchException var0) {
      return var0;
   }
}
