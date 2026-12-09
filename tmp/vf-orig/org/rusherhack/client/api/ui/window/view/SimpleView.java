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
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.view.SimpleView.Alignment;
import org.rusherhack.client.api.ui.window.view.SimpleView.VerticalAlignment;
import org.rusherhack.client.impl.yd;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public class SimpleView extends WindowView {
   public double topPadding;
   public double contentPadding;
   public double leftPadding;
   public Alignment horizontalAlignment;
   private double ѥ;
   public VerticalAlignment verticalAlignment;
   private static Setting[] Ʌ;
   private static final long d = yd.a(4145380047604700825L, -738104238984624796L, MethodHandles.lookup().lookupClass()).a(37863263865920L);
   private static final Object[] r = new Object[54];
   private static final String[] s = new String[54];

   public double getContentWidth() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/ui/window/view/SimpleView.d J
      // 03: ldc2_w 56085573504714
      // 06: lxor
      // 07: lstore 1
      // 08: aload 0
      // 09: astore 6
      // 0b: dconst_0
      // 0c: dstore 4
      // 0e: ldc2_w 3214182801886984449
      // 11: lload 1
      // 12: invokedynamic þ (JJ)Z bsm=org/rusherhack/client/api/ui/window/view/SimpleView.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17: aload 6
      // 19: ldc2_w 3213855595062347121
      // 1c: lload 1
      // 1d: invokedynamic M (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/api/ui/window/view/SimpleView.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: ldc2_w 3212270363472874431
      // 25: lload 1
      // 26: invokedynamic k (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=org/rusherhack/client/api/ui/window/view/SimpleView.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: astore 0
      // 2c: istore 3
      // 2d: aload 0
      // 2e: ldc2_w 3212340782541663355
      // 31: lload 1
      // 32: invokedynamic k (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/ui/window/view/SimpleView.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: ifeq 8c
      // 3a: aload 0
      // 3b: ldc2_w 3212562015500222748
      // 3e: lload 1
      // 3f: invokedynamic k (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/api/ui/window/view/SimpleView.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: checkcast org/rusherhack/client/api/ui/window/content/WindowContent
      // 47: dup
      // 48: astore 7
      // 4a: ldc2_w 3213674666659105335
      // 4d: lload 1
      // 4e: invokedynamic k (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/ui/window/view/SimpleView.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 53: iload 3
      // 54: ifne 8e
      // 57: iload 3
      // 58: ifne 86
      // 5b: goto 68
      // 5e: ldc2_w 3213458482687409620
      // 61: lload 1
      // 62: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/api/ui/window/view/SimpleView.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67: athrow
      // 68: dload 4
      // 6a: dcmpl
      // 6b: ifle 2d
      // 6e: goto 7b
      // 71: ldc2_w 3213458482687409620
      // 74: lload 1
      // 75: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/api/ui/window/view/SimpleView.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a: athrow
      // 7b: aload 7
      // 7d: ldc2_w 3213674666659105335
      // 80: lload 1
      // 81: invokedynamic k (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/ui/window/view/SimpleView.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 86: dstore 4
      // 88: iload 3
      // 89: ifeq 2d
      // 8c: dload 4
      // 8e: dreturn
      // try (32 -> 39): 40 java/lang/MatchException
      // try (37 -> 47): 48 java/lang/MatchException
   }

   public double getLeftOffset() {
      return 0.0;
   }

   public double getTopOffset() {
      return 0.0;
   }

   public void setAlignment(Alignment var1) {
      long var2 = d ^ 75013483776813L;
      Alignment var4 = var1;
      SimpleView var5 = this;
      e<"Ð">(var5, var4, 7599834909530904795L, var2);
   }

   public void setViewWidthModifier(double var1) {
      long var3 = d ^ 125179449009515L;
      e<"Ð">(this, var1, -4092484427522036079L, var3);
   }

   public void setContentPadding(double var1) {
      long var3 = d ^ 30340549202403L;
      e<"Ð">(this, var1, -883087575672600407L, var3);
   }

   public SimpleView(String var1, Window var2, List<? extends WindowContent> var3) {
      long var4 = d ^ 133057645694959L;
      List var6 = var3;
      SimpleView var7 = this;
      var7./* $VF: Unable to resugar constructor */<init>(var1, var2, var6);
      e<"Ð">(var7, e<"Ù">(7907917399078020303L, var4), 7906690022890986521L, var4);
      e<"Ð">(var7, e<"Ù">(7904247520554011189L, var4), 7908093855086653858L, var4);
      e<"Ð">(var7, 2.0, 7904050366131248285L, var4);
      e<"Ð">(var7, 2.0, 7908134688903035890L, var4);
      e<"Ð">(var7, 1.0, 7904598121871955621L, var4);
      e<"Ð">(var7, 0.0, 7903988607346050069L, var4);
   }

   public double getContentHeight() {
      long var1 = d ^ 100759032118380L;
      SimpleView var6 = this;
      boolean var10000 = e<"þ">(-7044339435204637785L, var1);
      double var4 = 0.0;
      boolean var3 = var10000;
      Iterator var8;
      Iterator var9 = var8 = e<"k">(e<"M">(var6, -7043770539832674345L, var1), -7047519606219572967L, var1);

      while (true) {
         if (!e<"k">(var9, -7047308449413341475L, var1)) {
            var10 = var4;
            break;
         }

         WindowContent var7 = (WindowContent)e<"k">(var8, -7047226867850185798L, var1);
         var10 = var4 + (e<"k">(var7, -7043655290571097194L, var1) + e<"M">(var6, -7047600442976492250L, var1));
         if (var3) {
            break;
         }

         var4 = var10;
         var9 = var8;
      }

      return var10;
   }

   public void setTopPadding(double var1) {
      long var3 = d ^ 100323333738818L;
      e<"Ð">(this, var1, 3683365961031991856L, var3);
   }

   public double getViewWidth() {
      long var1 = d ^ 137601841172529L;
      return super.getViewWidth()
         + e<"M">(this, -5589354282010715189L, var1)
         - e<"M">(this, -5593098278948592596L, var1) * 2.0
         - e<"k">(this, -5589531359424709074L, var1);
   }

   public SimpleView(Window var1, List<? extends WindowContent> var2) {
      long var3 = d ^ 56005099887497L;
      List var5 = var2;
      SimpleView var6 = this;
      var6./* $VF: Unable to resugar constructor */<init>(var1, var5);
      e<"Ð">(var6, e<"Ù">(4168322341267075241L, var3), 4169347282424793215L, var3);
      e<"Ð">(var6, e<"Ù">(4168025180838501971L, var3), 4168497732140590532L, var3);
      e<"Ð">(var6, 2.0, 4167685641308326139L, var3);
      e<"Ð">(var6, 2.0, 4168395322376269716L, var3);
      e<"Ð">(var6, 1.0, 4167111620843307715L, var3);
      e<"Ð">(var6, 0.0, 4167747404121624691L, var3);
   }

   public void setLeftPadding(double var1) {
      long var3 = d ^ 89431914497948L;
      e<"Ð">(this, var1, 7335377308268131201L, var3);
   }

   public void renderViewContent(double param1, double param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/api/ui/window/view/SimpleView.d J
      // 003: ldc2_w 43674779696454
      // 006: lxor
      // 007: lstore 5
      // 009: ldc2_w 2240564255944813907
      // 00c: lload 5
      // 00e: invokedynamic þ (JJ)Z bsm=org/rusherhack/client/api/ui/window/view/SimpleView.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: istore 7
      // 015: aload 0
      // 016: astore 11
      // 018: aload 11
      // 01a: iload 7
      // 01c: ifeq 0b7
      // 01f: ldc2_w 2240100792749900555
      // 022: lload 5
      // 024: invokedynamic M (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/ui/window/view/SimpleView$VerticalAlignment; bsm=org/rusherhack/client/api/ui/window/view/SimpleView.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 029: ldc2_w 2239376508549569513
      // 02c: lload 5
      // 02e: invokedynamic k (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/api/ui/window/view/SimpleView.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 033: tableswitch 36 0 2 57 130 100
      // 04c: ldc2_w 2239533439736434264
      // 04f: lload 5
      // 051: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/api/ui/window/view/SimpleView.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 056: athrow
      // 057: new java/lang/MatchException
      // 05a: dup
      // 05b: aconst_null
      // 05c: dup
      // 05d: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 060: athrow
      // 061: ldc2_w 2239533439736434264
      // 064: lload 5
      // 066: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/api/ui/window/view/SimpleView.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06b: athrow
      // 06c: aload 11
      // 06e: bipush 0
      // 06f: ifne 06e
      // 072: ldc2_w 2239720716599481843
      // 075: lload 5
      // 077: invokedynamic k (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/ui/window/view/SimpleView.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07c: aload 11
      // 07e: ldc2_w 2240977686040342068
      // 081: lload 5
      // 083: invokedynamic M (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/ui/window/view/SimpleView.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 088: dadd
      // 089: goto 0d8
      // 08c: ldc2_w 2239533439736434264
      // 08f: lload 5
      // 091: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/api/ui/window/view/SimpleView.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: athrow
      // 097: aload 11
      // 099: ldc2_w 2239464508400505451
      // 09c: lload 5
      // 09e: invokedynamic k (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/ui/window/view/SimpleView.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: aload 11
      // 0a5: ldc2_w 2238933884830036558
      // 0a8: lload 5
      // 0aa: invokedynamic k (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/ui/window/view/SimpleView.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af: dsub
      // 0b0: dconst_1
      // 0b1: dsub
      // 0b2: goto 0d8
      // 0b5: aload 11
      // 0b7: ldc2_w 2239464508400505451
      // 0ba: lload 5
      // 0bc: invokedynamic k (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/ui/window/view/SimpleView.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1: ldc2_w 2.0
      // 0c4: ddiv
      // 0c5: aload 11
      // 0c7: ldc2_w 2238933884830036558
      // 0ca: lload 5
      // 0cc: invokedynamic k (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/ui/window/view/SimpleView.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: ldc2_w 2.0
      // 0d4: ddiv
      // 0d5: dsub
      // 0d6: dconst_1
      // 0d7: dsub
      // 0d8: dstore 8
      // 0da: aload 11
      // 0dc: ldc2_w 2239161316887850873
      // 0df: lload 5
      // 0e1: invokedynamic k (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/api/ui/window/view/SimpleView.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e6: ldc2_w 2240631365182027827
      // 0e9: lload 5
      // 0eb: invokedynamic k (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=org/rusherhack/client/api/ui/window/view/SimpleView.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f0: dup
      // 0f1: astore 10
      // 0f3: ldc2_w 2240701715566321655
      // 0f6: lload 5
      // 0f8: invokedynamic k (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/ui/window/view/SimpleView.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd: ifeq 383
      // 100: aload 10
      // 102: ldc2_w 2240897724181967504
      // 105: lload 5
      // 107: invokedynamic k (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/api/ui/window/view/SimpleView.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c: checkcast org/rusherhack/client/api/ui/window/content/WindowContent
      // 10f: astore 0
      // 110: aload 11
      // 112: ldc2_w 2241375531802566055
      // 115: lload 5
      // 117: invokedynamic k (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/ui/window/view/SimpleView.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11c: aload 11
      // 11e: dup_x2
      // 11f: ldc2_w 2241284406129120089
      // 122: lload 5
      // 124: invokedynamic k (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/ui/window/view/SimpleView.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 129: dadd
      // 12a: aload 11
      // 12c: ldc2_w 2239986809168464219
      // 12f: lload 5
      // 131: invokedynamic M (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/ui/window/view/SimpleView.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 136: dadd
      // 137: dstore 12
      // 139: ldc2_w 2239250073957740208
      // 13c: lload 5
      // 13e: invokedynamic M (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/ui/window/view/SimpleView$Alignment; bsm=org/rusherhack/client/api/ui/window/view/SimpleView.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 143: ldc2_w 2240329758057556146
      // 146: lload 5
      // 148: invokedynamic k (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/api/ui/window/view/SimpleView.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14d: tableswitch 176 0 2 27 74 137
      // 168: aload 0
      // 169: goto 177
      // 16c: ldc2_w 2239533439736434264
      // 16f: lload 5
      // 171: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/api/ui/window/view/SimpleView.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 176: athrow
      // 177: bipush 0
      // 178: ifne 1c8
      // 17b: dup
      // 17c: dload 12
      // 17e: ldc2_w 2239326265571936923
      // 181: lload 5
      // 183: invokedynamic k (Ljava/lang/Object;DJJ)D bsm=org/rusherhack/client/api/ui/window/view/SimpleView.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 188: pop2
      // 189: goto 1fe
      // 18c: ldc2_w 2239533439736434264
      // 18f: lload 5
      // 191: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/api/ui/window/view/SimpleView.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 196: athrow
      // 197: aload 0
      // 198: dup
      // 199: dload 12
      // 19b: aload 11
      // 19d: ldc2_w 2241174236850936179
      // 1a0: lload 5
      // 1a2: invokedynamic k (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/ui/window/view/SimpleView.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a7: aload 0
      // 1a8: ldc2_w 2239785104433379771
      // 1ab: lload 5
      // 1ad: invokedynamic k (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/ui/window/view/SimpleView.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b2: dsub
      // 1b3: ldc2_w 2.0
      // 1b6: ddiv
      // 1b7: dadd
      // 1b8: ldc2_w 2239326265571936923
      // 1bb: lload 5
      // 1bd: invokedynamic k (Ljava/lang/Object;DJJ)D bsm=org/rusherhack/client/api/ui/window/view/SimpleView.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c2: pop2
      // 1c3: iload 7
      // 1c5: ifne 1fe
      // 1c8: goto 177
      // 1cb: ldc2_w 2239533439736434264
      // 1ce: lload 5
      // 1d0: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/api/ui/window/view/SimpleView.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d5: athrow
      // 1d6: aload 0
      // 1d7: dload 12
      // 1d9: aload 11
      // 1db: ldc2_w 2241174236850936179
      // 1de: lload 5
      // 1e0: invokedynamic k (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/ui/window/view/SimpleView.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e5: dadd
      // 1e6: aload 0
      // 1e7: ldc2_w 2239785104433379771
      // 1ea: lload 5
      // 1ec: invokedynamic k (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/ui/window/view/SimpleView.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f1: dsub
      // 1f2: ldc2_w 2239326265571936923
      // 1f5: lload 5
      // 1f7: invokedynamic k (Ljava/lang/Object;DJJ)D bsm=org/rusherhack/client/api/ui/window/view/SimpleView.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fc: pop2
      // 1fd: aload 0
      // 1fe: aload 11
      // 200: ldc2_w 2241389932998292751
      // 203: lload 5
      // 205: invokedynamic k (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/ui/window/view/SimpleView.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20a: dload 8
      // 20c: dadd
      // 20d: ldc2_w 2240822848611835816
      // 210: lload 5
      // 212: invokedynamic k (Ljava/lang/Object;DJJ)D bsm=org/rusherhack/client/api/ui/window/view/SimpleView.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 217: pop2
      // 218: aload 0
      // 219: ldc2_w 2241389932998292751
      // 21c: lload 5
      // 21e: invokedynamic k (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/ui/window/view/SimpleView.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 223: aload 0
      // 224: ldc2_w 2239860002655238844
      // 227: lload 5
      // 229: invokedynamic k (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/ui/window/view/SimpleView.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22e: dadd
      // 22f: aload 11
      // 231: ldc2_w 2241389932998292751
      // 234: lload 5
      // 236: invokedynamic k (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/ui/window/view/SimpleView.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23b: dcmpg
      // 23c: iload 7
      // 23e: ifeq 2ad
      // 241: iflt 29b
      // 244: goto 252
      // 247: ldc2_w 2239533439736434264
      // 24a: lload 5
      // 24c: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/api/ui/window/view/SimpleView.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 251: athrow
      // 252: aload 0
      // 253: ldc2_w 2241389932998292751
      // 256: lload 5
      // 258: invokedynamic k (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/ui/window/view/SimpleView.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25d: aload 11
      // 25f: ldc2_w 2241389932998292751
      // 262: lload 5
      // 264: invokedynamic k (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/ui/window/view/SimpleView.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 269: aload 11
      // 26b: ldc2_w 2239573065806744420
      // 26e: lload 5
      // 270: invokedynamic k (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/ui/window/view/SimpleView.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 275: dadd
      // 276: dcmpl
      // 277: iload 7
      // 279: ifeq 2b1
      // 27c: goto 28a
      // 27f: ldc2_w 2239533439736434264
      // 282: lload 5
      // 284: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/api/ui/window/view/SimpleView.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 289: athrow
      // 28a: ifle 2b0
      // 28d: goto 29b
      // 290: ldc2_w 2239533439736434264
      // 293: lload 5
      // 295: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/api/ui/window/view/SimpleView.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29a: athrow
      // 29b: bipush 1
      // 29c: dup
      // 29d: dup
      // 29e: pop2
      // 29f: goto 2ad
      // 2a2: ldc2_w 2239533439736434264
      // 2a5: lload 5
      // 2a7: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/api/ui/window/view/SimpleView.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ac: athrow
      // 2ad: goto 2b4
      // 2b0: bipush 0
      // 2b1: bipush 1
      // 2b2: dup
      // 2b3: pop2
      // 2b4: istore 12
      // 2b6: iload 7
      // 2b8: ifeq 37e
      // 2bb: iload 12
      // 2bd: ifne 361
      // 2c0: goto 2ce
      // 2c3: ldc2_w 2239533439736434264
      // 2c6: lload 5
      // 2c8: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/api/ui/window/view/SimpleView.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2cd: athrow
      // 2ce: aload 0
      // 2cf: iload 7
      // 2d1: ifeq 305
      // 2d4: goto 2e2
      // 2d7: ldc2_w 2239533439736434264
      // 2da: lload 5
      // 2dc: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/api/ui/window/view/SimpleView.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e1: athrow
      // 2e2: instanceof org/rusherhack/client/api/ui/window/view/WindowView
      // 2e5: ifeq 33c
      // 2e8: goto 2f6
      // 2eb: ldc2_w 2239533439736434264
      // 2ee: lload 5
      // 2f0: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/api/ui/window/view/SimpleView.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f5: athrow
      // 2f6: aload 0
      // 2f7: goto 305
      // 2fa: ldc2_w 2239533439736434264
      // 2fd: lload 5
      // 2ff: invokedynamic þ (Ljava/lang/Object;JJ)Ljava/lang/MatchException; bsm=org/rusherhack/client/api/ui/window/view/SimpleView.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 304: athrow
      // 305: checkcast org/rusherhack/client/api/ui/window/view/WindowView
      // 308: astore 14
      // 30a: aload 11
      // 30c: aload 14
      // 30e: dup_x1
      // 30f: aload 11
      // 311: ldc2_w 2241174236850936179
      // 314: lload 5
      // 316: invokedynamic k (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/ui/window/view/SimpleView.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31b: ldc2_w 2240144435225492953
      // 31e: lload 5
      // 320: invokedynamic k (Ljava/lang/Object;DJJ)V bsm=org/rusherhack/client/api/ui/window/view/SimpleView.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 325: ldc2_w 2239464508400505451
      // 328: lload 5
      // 32a: invokedynamic k (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/ui/window/view/SimpleView.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32f: dload 8
      // 331: dsub
      // 332: ldc2_w 2240192453613861169
      // 335: lload 5
      // 337: invokedynamic k (Ljava/lang/Object;DJJ)V bsm=org/rusherhack/client/api/ui/window/view/SimpleView.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33c: aload 11
      // 33e: ldc2_w 2241152775849768619
      // 341: lload 5
      // 343: invokedynamic k (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/ui/window/WindowHandlerBase; bsm=org/rusherhack/client/api/ui/window/view/SimpleView.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 348: ldc2_w 2239654192790348220
      // 34b: lload 5
      // 34d: invokedynamic k (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/ui/window/WindowContentHandlerBase; bsm=org/rusherhack/client/api/ui/window/view/SimpleView.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 352: aload 0
      // 353: dload 1
      // 354: dload 3
      // 355: aload 11
      // 357: ldc2_w 2240434190211742599
      // 35a: lload 5
      // 35c: invokedynamic k (Ljava/lang/Object;Ljava/lang/Object;DDLjava/lang/Object;JJ)V bsm=org/rusherhack/client/api/ui/window/view/SimpleView.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 361: dload 8
      // 363: aload 0
      // 364: ldc2_w 2239860002655238844
      // 367: lload 5
      // 369: invokedynamic k (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/ui/window/view/SimpleView.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36e: aload 11
      // 370: ldc2_w 2241553085735085068
      // 373: lload 5
      // 375: invokedynamic M (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/ui/window/view/SimpleView.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37a: dadd
      // 37b: dadd
      // 37c: dstore 8
      // 37e: aload 10
      // 380: goto 0f3
      // 383: return
      // try (10 -> 20): 20 java/lang/MatchException
      // try (13 -> 30): 30 java/lang/MatchException
      // try (35 -> 46): 46 java/lang/MatchException
      // try (113 -> 121): 122 java/lang/MatchException
      // try (126 -> 135): 135 java/lang/MatchException
      // try (139 -> 161): 161 java/lang/MatchException
      // try (182 -> 209): 210 java/lang/MatchException
      // try (208 -> 230): 231 java/lang/MatchException
      // try (214 -> 236): 237 java/lang/MatchException
      // try (235 -> 245): 246 java/lang/MatchException
      // try (256 -> 260): 261 java/lang/MatchException
      // try (258 -> 268): 269 java/lang/MatchException
      // try (265 -> 275): 276 java/lang/MatchException
      // try (273 -> 281): 282 java/lang/MatchException
   }

   public double getViewHeight() {
      long var1 = d ^ 87393382520820L;
      return super.getViewHeight() - e<"M">(this, -744248880887167866L, var1) * 2.0 - e<"k">(this, -745487699804078271L, var1);
   }

   public void setVerticalAlignment(VerticalAlignment var1) {
      long var2 = d ^ 39328636456936L;
      VerticalAlignment var4 = var1;
      SimpleView var5 = this;
      e<"Ð">(var5, var4, 7906187555248320933L, var2);
   }

   public static void Ϧ(Setting[] var0) {
      Ʌ = var0;
   }

   public static Setting[] ȣ() {
      return Ʌ;
   }

   static {
      long var0 = d ^ 2501775553271L;
      c();
      if (e<"þ">(-3410695331024254710L, var0) != null) {
         e<"þ">(new Setting[5], -3412844734314130649L, var0);
      }
   }

   private static MatchException a(MatchException var0) {
      return var0;
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (s[var4] != null) {
         return var4;
      }

      Object var5 = r[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      int var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 37;
         case 1 -> 57;
         case 2 -> 61;
         case 3 -> 45;
         case 4 -> 14;
         case 5 -> 32;
         case 6 -> 53;
         case 7 -> 35;
         case 8 -> 47;
         case 9 -> 23;
         case 10 -> 25;
         case 11 -> 54;
         case 12 -> 21;
         case 13 -> 10;
         case 14 -> 40;
         case 15 -> 20;
         case 16 -> 18;
         case 17 -> 39;
         case 18 -> 4;
         case 19 -> 0;
         case 20 -> 22;
         case 21 -> 43;
         case 22 -> 58;
         case 23 -> 50;
         case 24 -> 31;
         case 25 -> 48;
         case 26 -> 30;
         case 27 -> 44;
         case 28 -> 15;
         case 29 -> 52;
         case 30 -> 42;
         case 31 -> 46;
         case 32 -> 17;
         case 33 -> 3;
         case 34 -> 29;
         case 35 -> 2;
         case 36 -> 11;
         case 37 -> 41;
         case 38 -> 12;
         case 39 -> 60;
         case 40 -> 5;
         case 41 -> 62;
         case 42 -> 63;
         case 43 -> 59;
         case 44 -> 26;
         case 45 -> 33;
         case 46 -> 24;
         case 47 -> 7;
         case 48 -> 28;
         case 49 -> 56;
         case 50 -> 8;
         case 51 -> 13;
         case 52 -> 19;
         case 53 -> 49;
         case 54 -> 9;
         case 55 -> 6;
         case 56 -> 27;
         case 57 -> 38;
         case 58 -> 34;
         case 59 -> 36;
         case 60 -> 1;
         case 61 -> 55;
         case 62 -> 16;
         default -> 51;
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

      s[var4] = new String(var13);
      return var4;
   }

   private static void c() {
      r[0] = "\nZHP\u0011S\u0016@J\f\u000bG\u0006C\u0001\u001d\u000fO\u0000F[P\u0002V\f\u0006Z\u0017MQ\fFK\u0011\u0014\b\u0013AJ\tMu\fE_\u0012\u0006p\fMX";
      r[1] = double.class;
      s[1] = "java/lang/Double";
      r[2] = "w\bm_7\u0019k\u0012o\u0003-\r{\u0011$\u0012)\u0005}\u0014~_$\u001cqT\u007f\u0018k\u001bq\u0014n\u001e2Bn\u0013o\u0006k?q\u0017z\u001d :q\u001f}U\u0004\u0000q\u001dd\u001c \u0002l";
      r[3] = "n\u000bal?\u0017r\u0011c0%\u0003b\u0012(!!\u000bd\u0017rl,\u0012hWs+c\u0015h\u0017b-:Lw\u0010c5c5h\u0017b-:4h\u001cq";
      r[4] = "\\7\\LU2B?F\u00037.E\"";
      r[5] = "\u00147H>4<\b-Jb.(\u0018.\u0001s* \u001e+[>'9\u0012kZyh>\u0012+K\u007f1g\u0018*Ad#'\u000fkxy(-\u00142l\u007f(=\u001e+[";
      r[6] = "\u001aA\u0002S7\u0010\u0004I\u0018\u001cP\u0011\u0015R\u0015Fv\u0017";
      r[7] = "\u001f@\u0005FE^\u0014O\u0014\t$P\u001fD\u0010S";
      r[8] = boolean.class;
      s[8] = "java/lang/Boolean";
      r[9] = "-9\u0010wl`1#\u0012+vt! Y:r|'%\u0003w\u007fe+e\u000200b+%\u00136i;\u0015\"\u0019=qb\n*\u0019=rp0\t\u0016*{";
      r[10] = int.class;
      s[10] = "java/lang/Integer";
      r[11] = "}*\u000f\u0006oCa0\rZuWq3FKq_w6\u001c\u0006|F{v\u001dA3A{6\fGj\u0018E1\u0006LrAQ7\u0006\\xXf\u0010\tFyZw**InS";
      r[12] = void.class;
      s[12] = "java/lang/Void";
      r[13] = "F\u00185-\u001e\nZ\u00027q\u0004\u001eJ\u0001|`\u0000\u0016L\u0004&-\r\u000f@D'jB\b@\u00046l\u001bQ_\u00037tB,@\u0007\"o\t)@\u000f%':\u001a[\u001e;`\r\u0013h\u0006;d\u0002\u0012L\u0004&";
      r[14] = "x\t\u001ezIRs\u0006\u000f5*_f\u000b\u0000^\u001f]w\u0018\u001cr\bP";
      r[15] = "\u000e`\u0007*jQ'Y\u001b0h\r=M\u000b3#\u001c:^\rv~\u001a!X\u00016jQ\u0006I\u001c,d\u00112\u0017";
      r[16] = "4$T>mt\u001d\u001dH$o(\u0007\tX'$9\u0000\u001a^by?\u001b\u001cR\"mt<\rO8c4\bS";
      r[17] = "\u001bu bC9_\u007f++(;Mm\u001c[WkLw,`M4Y\u0011";
      r[18] = "\u0004R!\u0010^pF\u0005uwȋ\u0011QPdH\u001c~_Na\u0019 ";
      r[19] = ")6L[\"\u0018ka\u0018<7\u001ep,\u001aZ !\u007f<\u001b]:\u0016\u0016/HP:\u0018-5\u0017E";
      r[20] = "u\u00050\u0005\u0001>7Rdb\u001026=j\u000f\u0000\u0000+\u000fw\u0002\u007f u\u000fm\u0003D:*\u001a\u000b";
      r[21] = "&jH\r\u0019pg{D\r)eqvcTOfxgY=\u0017tz5]ZYf%`#";
      r[22] = "\u001d[@$aPYQKm\nRKC}\u001du\u0002JYL&o]_?";
      r[23] = "\u001b\u0010\u001fm\u0011|YGK\n\u0000pX2Id\u0013ZJ\u0018_g\u0013\u001d[IHl\u000e&A\u0016]\n";
      r[24] = "\tYzk;vJJdfYkXTf\u0019d=DVy&7\u007fVC\u001a";
      r[25] = "\u0006x\u0016#\u0011MBr\u001djz[P`*\u001a\u0005\u001fQz\u001a!\u001f@D\u001c\u0004%\u0016F\\'\u001ez\u0003 ";
      r[26] = "m\u0015nmDk/B:\nї\n-L9l[17\u0013,";
      r[27] = "|pL/Y\u0011>'\u0018H[\u0017;N\u001e$K\u0011%yw7\u0018\u001c%wL-G\t";
      r[28] = "COL-,\u001b\u0000\u001bX&\u0017\u0014\u0004\u001aS!k\u0012\u0002w\u00155w\u0007\u001a\fV&i\nx";
      r[29] = "|\u0004\u0011\f\fn=\u0015\u001d\f<ɡFY\u0004ZQl*U@LA\u0014";
      r[30] = "\u001c\u001a-j!'KX2{\u0018\u0010j\u007fB0%#F\u001e)gg<W";
      r[31] = "7%jd\f>t6tin%b#L{\u001e9\u000betp\u0003=gi0f\u0013E";
      r[32] = "q[\u0018\u000f/`%J]\u001bRw2GF\u0004;tH\u0014NX8*#I\u001aX-\u0010";
      r[33] = "b& 2O,#7,2\u007fĺX{5d\u0012.4wqr\u0002V";
      r[34] = "$^#\u000b~\npOf\u001f\u0003>P`@f:\n\"Ca\u0016n\u001bgW";
      r[35] = "(u\u001cyR\u001a|!\u001a3-\u001cq*Kg@&u*KnW7\u007f*[nK\u0000\u0018wCn\u0014\u0017u3Ie]|gsKeLG},^\u0003RCt*F8H\u001caL\u001dcFL(6\\rJL\u0018|EeT@x>\u001b;L|";
      r[36] = "=Z1Cc\u0018\u007f\re$c\u0014x@kOt\u001dKXkK{\u001coZv$,DmW3O{\u0006rF";
      r[37] = "\u0011\u0011;qtsSFo\u0016n\u007f@\u000bX\u007ff~O\u0011o\u0016u-B\u0011a-orW";
      r[38] = "%}Z\u000e\nfdlV\u000e:grao_Wc_pPQZ`\u001fb\u000eR\\}$xQG:,}{H\u0002Zn#%P>";
      r[39] = "',\u0016%'Rf=\u001a%\u0017Sp0#tzWB-\u0011iw(bs\u0011sv\u0013x,\u0004\u0015'J{5Aue\u0014%-}";
      r[40] = "!&CC}\u0010e,H\n\u0016\u0012w>q\u001bz\u0001zBQEz\u001b{yK\u001ao}";
      r[41] = "W?F<\u0013U\u0015h\u0012[\u0002Y\u0014\u0005\u001a#*Z\u0006\"\u0010'mKW5\u001b:VQ\b }";
      r[42] = "gmCIi\u0012&|OIY\u0003:kT\u0014?\u0014\u0019lS\u0005YSehMB7\u00101|F";
      r[43] = "\u0014V\u001blF\u0018P\\\u0010%-\u001aBN68L\u001aONv*\u0012\u0019ISM0M\f/";
      r[44] = "O~.\u0007\u001b{\r)z`\f\u001aAe([\u0007v\u001c|,\u000be+\r%.\u0002\tv\u0014!~`";
      r[45] = "r\u0013M\u007f\u001e+0D\u0019\u0018\u000f'1+\u0017u\u001f\n \u0014\u0019x\u001cJ2J\u001a~\u0001q(\u0015\u000f\u0018";
      r[46] = "\u001e@H`H\u000bPR\u001756\u0003MBe8P\u0010MXR\u001f_\nLZC%6\\\u0019\u0005T P\bM\u0003\u001e_";
      r[47] = "I\\\t3M:\bM\u00053}/\u001e@\"n\u001c/\u0013@b|B,\u0015]Yf\u001d9s";
      r[48] = "Vb\nZX\u0013\u00145^=F\u0015\u0013eCZ@\u000e\u0000`xYG\u001d\u000fa\\[ZrPt\u000eP[\u0002\u0004eKD";
      r[49] = "Se<wz:\u0012t0wJ/\u0004y\u001c ,<\u0004c+Gqx\f`l)2,\u0018kW";
      r[50] = "\u0002T\u0011\u0018\u007fXU\u0016\u000e\tFTI\u0005\u001f\u0015/W3V\u0017I,\tX\u000bCI93";
      r[51] = "\n\u001b=KF\u001bN\u00116\u0002-\r\\\u0003\u0000rRI]\u00191IH\u0016H\u007f/MA\u0010PD5\u0012Tv";
      r[52] = "k\u001f.;D@)Hz\\UL(2r:FL2\u0005U1[N4\u0005\u0015#\u0005M2\u0018.9ZXT";
      r[53] = "iL6\u007f%<+\u001bb\u0018ε]<Ns'g22Pvv[m4Lt$;/j\u0012l\u0018";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = r[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(s[var4]);
            r[var4] = var5;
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
      }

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

   private static Field k(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = r[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      }

      String var6 = s[var4];
      int var7 = var6.indexOf(8);
      Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = e(var12, var10, var11);
         if (var13 != null) {
            r[var4] = var13;
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = f(var14[var15], var10, var11);
               if (var13 != null) {
                  r[var4] = var13;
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
            var12 = j(533110453389528L, 0L);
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
      }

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

   private static Method l(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = r[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      }

      String var6 = s[var4];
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
            r[var4] = var26;
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = j(533110453389528L, 0L);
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
                  r[var4] = var19;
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
            var23 = j(533110453389528L, 0L);
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      int var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 77 && var8 != 208 && var8 != 217 && var8 != 101) {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 107) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 254) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 77) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 208) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 217) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments(var9, var3.parameterCount() - 2, long.class, long.class);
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

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/api/ui/window/view/SimpleView" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
