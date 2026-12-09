package org.rusherhack.client.api.ui.window;

import com.google.common.collect.ImmutableList;
import java.awt.Color;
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
import net.minecraft.class_151;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.system.Colors;
import org.rusherhack.client.api.system.IWindowManager;
import org.rusherhack.client.api.ui.ElementHandlerBase;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public abstract class WindowHandlerBase extends ElementHandlerBase<Window> {
   private static final long b = C_D10D50.a(3174940661003371804L, 2423059284467103040L, MethodHandles.lookup().lookupClass()).a(131070808487346L);
   private static final Object[] p = new Object[102];
   private static final String[] q = new String[102];

   @Override
   public void initialize() {
   }

   public void renderElement(Window param1, RenderContext param2, double param3, double param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/api/ui/window/WindowHandlerBase.b J
      // 003: ldc2_w 95587186187105
      // 006: lxor
      // 007: lstore 7
      // 009: aload 0
      // 00a: aload 2
      // 00b: astore 0
      // 00c: astore 2
      // 00d: ldc2_w -7455458032122463523
      // 010: lload 7
      // 012: invokedynamic Õ (JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/ui/window/WindowHandlerBase.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 017: aload 2
      // 018: ldc2_w -7451563482107401310
      // 01b: lload 7
      // 01d: invokedynamic n (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/IRenderer2D; bsm=org/rusherhack/client/api/ui/window/WindowHandlerBase.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 022: astore 10
      // 024: aload 0
      // 025: ldc2_w -7453733807599847090
      // 028: lload 7
      // 02a: invokedynamic n (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=org/rusherhack/client/api/ui/window/WindowHandlerBase.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02f: pop
      // 030: astore 9
      // 032: aload 10
      // 034: ldc2_w -7453545256967798801
      // 037: lload 7
      // 039: invokedynamic n (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/ui/window/WindowHandlerBase.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03e: dup
      // 03f: istore 11
      // 041: ifne 074
      // 044: aload 10
      // 046: aload 0
      // 047: ldc2_w -7451810424613129891
      // 04a: lload 7
      // 04c: invokedynamic n (Ljava/lang/Object;JJ)Lnet/minecraft/class_332; bsm=org/rusherhack/client/api/ui/window/WindowHandlerBase.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 051: aload 2
      // 052: ldc2_w -7452077300451991312
      // 055: lload 7
      // 057: invokedynamic n (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/font/IFontRenderer; bsm=org/rusherhack/client/api/ui/window/WindowHandlerBase.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05c: ldc2_w -7451962376396778435
      // 05f: lload 7
      // 061: invokedynamic n (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/ui/window/WindowHandlerBase.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 066: goto 074
      // 069: ldc2_w -7454711280516317124
      // 06c: lload 7
      // 06e: invokedynamic Õ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/ui/window/WindowHandlerBase.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 073: athrow
      // 074: aload 1
      // 075: dup
      // 076: dup_x1
      // 077: dup2
      // 078: ldc2_w -7452121420078333469
      // 07b: lload 7
      // 07d: invokedynamic n (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/ui/window/view/WindowView; bsm=org/rusherhack/client/api/ui/window/WindowHandlerBase.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: astore 0
      // 083: aload 2
      // 084: dup
      // 085: dup_x1
      // 086: aload 1
      // 087: dload 3
      // 088: dload 5
      // 08a: ldc2_w -7455281544172985155
      // 08d: lload 7
      // 08f: invokedynamic n (Ljava/lang/Object;Ljava/lang/Object;DDJJ)V bsm=org/rusherhack/client/api/ui/window/WindowHandlerBase.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: ldc2_w -7455864641132919858
      // 097: lload 7
      // 099: invokedynamic U (JJ)Lorg/rusherhack/client/api/ui/window/WindowHandlerBase$WindowSide; bsm=org/rusherhack/client/api/ui/window/WindowHandlerBase.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09e: ldc2_w -7455706077755137336
      // 0a1: lload 7
      // 0a3: invokedynamic n (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/api/ui/window/WindowHandlerBase.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: istore 1
      // 0a9: ldc2_w -7454427412439816568
      // 0ac: lload 7
      // 0ae: invokedynamic U (JJ)Lorg/rusherhack/client/api/ui/window/WindowHandlerBase$WindowSide; bsm=org/rusherhack/client/api/ui/window/WindowHandlerBase.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: ldc2_w -7455706077755137336
      // 0b6: lload 7
      // 0b8: invokedynamic n (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/api/ui/window/WindowHandlerBase.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bd: istore 12
      // 0bf: ldc2_w -7453507656716328825
      // 0c2: lload 7
      // 0c4: invokedynamic n (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/ui/window/WindowHandlerBase.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c9: iload 1
      // 0ca: i2d
      // 0cb: dadd
      // 0cc: dstore 13
      // 0ce: ldc2_w -7455982313914026478
      // 0d1: lload 7
      // 0d3: invokedynamic n (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/ui/window/WindowHandlerBase.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: iload 12
      // 0da: i2d
      // 0db: dadd
      // 0dc: dstore 15
      // 0de: ldc2_w -7453222706437294480
      // 0e1: lload 7
      // 0e3: invokedynamic n (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/ui/window/WindowHandlerBase.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e8: iload 1
      // 0e9: i2d
      // 0ea: dsub
      // 0eb: aload 2
      // 0ec: ldc2_w -7455304570625537596
      // 0ef: lload 7
      // 0f1: invokedynamic U (JJ)Lorg/rusherhack/client/api/ui/window/WindowHandlerBase$WindowSide; bsm=org/rusherhack/client/api/ui/window/WindowHandlerBase.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f6: ldc2_w -7455706077755137336
      // 0f9: lload 7
      // 0fb: invokedynamic n (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/api/ui/window/WindowHandlerBase.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: i2d
      // 101: dsub
      // 102: dstore 17
      // 104: ldc2_w -7454192667118731989
      // 107: lload 7
      // 109: invokedynamic n (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/ui/window/WindowHandlerBase.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: iload 12
      // 110: i2d
      // 111: dsub
      // 112: aload 2
      // 113: ldc2_w -7451535222612665003
      // 116: lload 7
      // 118: invokedynamic U (JJ)Lorg/rusherhack/client/api/ui/window/WindowHandlerBase$WindowSide; bsm=org/rusherhack/client/api/ui/window/WindowHandlerBase.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11d: ldc2_w -7455706077755137336
      // 120: lload 7
      // 122: invokedynamic n (Ljava/lang/Object;Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/api/ui/window/WindowHandlerBase.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 127: i2d
      // 128: dsub
      // 129: dstore 19
      // 12b: iload 11
      // 12d: aload 0
      // 12e: dload 13
      // 130: ldc2_w -7455785979118184490
      // 133: lload 7
      // 135: invokedynamic n (Ljava/lang/Object;DJJ)D bsm=org/rusherhack/client/api/ui/window/WindowHandlerBase.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13a: aload 0
      // 13b: dload 15
      // 13d: ldc2_w -7452197655869792984
      // 140: lload 7
      // 142: invokedynamic n (Ljava/lang/Object;DJJ)D bsm=org/rusherhack/client/api/ui/window/WindowHandlerBase.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 147: aload 2
      // 148: dload 19
      // 14a: aload 0
      // 14b: dup_x2
      // 14c: dload 17
      // 14e: ldc2_w -7452917991070832573
      // 151: lload 7
      // 153: invokedynamic n (Ljava/lang/Object;DJJ)V bsm=org/rusherhack/client/api/ui/window/WindowHandlerBase.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 158: ldc2_w -7453035867330124132
      // 15b: lload 7
      // 15d: invokedynamic n (Ljava/lang/Object;DJJ)V bsm=org/rusherhack/client/api/ui/window/WindowHandlerBase.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 162: aload 10
      // 164: dup_x1
      // 165: dload 13
      // 167: dload 15
      // 169: dload 17
      // 16b: dload 19
      // 16d: ldc2_w -7455121462151566147
      // 170: lload 7
      // 172: invokedynamic n (Ljava/lang/Object;DDDDJJ)V bsm=org/rusherhack/client/api/ui/window/WindowHandlerBase.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 177: ldc2_w -7455632542746071339
      // 17a: lload 7
      // 17c: invokedynamic n (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/ui/window/WindowContentHandlerBase; bsm=org/rusherhack/client/api/ui/window/WindowHandlerBase.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 181: aload 0
      // 182: dload 3
      // 183: dload 5
      // 185: aconst_null
      // 186: ldc2_w -7452767559279006922
      // 189: lload 7
      // 18b: invokedynamic n (Ljava/lang/Object;Ljava/lang/Object;DDLjava/lang/Object;JJ)V bsm=org/rusherhack/client/api/ui/window/WindowHandlerBase.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 190: ldc2_w -7454445426948593476
      // 193: lload 7
      // 195: invokedynamic n (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/ui/window/WindowHandlerBase.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19a: pop2
      // 19b: pop2
      // 19c: ifne 1b9
      // 19f: aload 10
      // 1a1: ldc2_w -7452851993429306376
      // 1a4: lload 7
      // 1a6: invokedynamic n (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/ui/window/WindowHandlerBase.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ab: goto 1b9
      // 1ae: ldc2_w -7454711280516317124
      // 1b1: lload 7
      // 1b3: invokedynamic Õ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/ui/window/WindowHandlerBase.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b8: athrow
      // 1b9: aload 9
      // 1bb: ifnonnull 1f3
      // 1be: ldc2_w -7453331860269580380
      // 1c1: lload 7
      // 1c3: invokedynamic Õ (JJ)Z bsm=org/rusherhack/client/api/ui/window/WindowHandlerBase.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c8: ifeq 1e8
      // 1cb: goto 1d9
      // 1ce: ldc2_w -7454711280516317124
      // 1d1: lload 7
      // 1d3: invokedynamic Õ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/ui/window/WindowHandlerBase.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d8: athrow
      // 1d9: bipush 0
      // 1da: goto 1e9
      // 1dd: ldc2_w -7454711280516317124
      // 1e0: lload 7
      // 1e2: invokedynamic Õ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/ui/window/WindowHandlerBase.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e7: athrow
      // 1e8: bipush 1
      // 1e9: ldc2_w -7452375681117139671
      // 1ec: lload 7
      // 1ee: invokedynamic Õ (ZJJ)V bsm=org/rusherhack/client/api/ui/window/WindowHandlerBase.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f3: return
   }

   public boolean isElementHovered(Window param1, double param2, double param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/api/ui/window/WindowHandlerBase.b J
      // 003: ldc2_w 105233031334338
      // 006: lxor
      // 007: lstore 6
      // 009: aload 0
      // 00a: aload 1
      // 00b: astore 0
      // 00c: astore 1
      // 00d: ldc2_w 732940161179281534
      // 010: lload 6
      // 012: pop2
      // 013: pop2
      // 014: invokestatic org/rusherhack/client/api/ui/window/WindowViewHandlerBase.y ()Ljava/lang/String;
      // 017: aload 0
      // 018: dup
      // 019: dup2
      // 01a: ldc2_w 733201753061749284
      // 01d: lload 6
      // 01f: pop2
      // 020: pop2
      // 021: invokevirtual org/rusherhack/client/api/ui/ElementBase.getX ()D
      // 024: dstore 9
      // 026: ldc2_w 730725309392594097
      // 029: lload 6
      // 02b: pop2
      // 02c: pop2
      // 02d: invokevirtual org/rusherhack/client/api/ui/ElementBase.getY ()D
      // 030: dstore 11
      // 032: ldc2_w 735173285185676499
      // 035: lload 6
      // 037: pop2
      // 038: pop2
      // 039: invokevirtual org/rusherhack/client/api/feature/window/Window.getWidth ()D
      // 03c: dstore 13
      // 03e: ldc2_w 733640448071200648
      // 041: lload 6
      // 043: pop2
      // 044: pop2
      // 045: invokevirtual org/rusherhack/client/api/feature/window/Window.getHeight ()D
      // 048: dstore 15
      // 04a: astore 8
      // 04c: dload 2
      // 04d: dload 9
      // 04f: dcmpl
      // 050: aload 8
      // 052: ifnull 114
      // 055: iflt 110
      // 058: goto 069
      // 05b: ldc2_w 731978754625032863
      // 05e: lload 6
      // 060: pop2
      // 061: pop2
      // 062: checkcast net/minecraft/class_151
      // 065: invokestatic org/rusherhack/client/api/ui/window/WindowHandlerBase.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 068: athrow
      // 069: dload 2
      // 06a: dload 9
      // 06c: dload 13
      // 06e: dadd
      // 06f: dcmpg
      // 070: aload 8
      // 072: ifnull 114
      // 075: goto 086
      // 078: ldc2_w 731978754625032863
      // 07b: lload 6
      // 07d: pop2
      // 07e: pop2
      // 07f: checkcast net/minecraft/class_151
      // 082: invokestatic org/rusherhack/client/api/ui/window/WindowHandlerBase.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 085: athrow
      // 086: ifgt 110
      // 089: goto 09a
      // 08c: ldc2_w 731978754625032863
      // 08f: lload 6
      // 091: pop2
      // 092: pop2
      // 093: checkcast net/minecraft/class_151
      // 096: invokestatic org/rusherhack/client/api/ui/window/WindowHandlerBase.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 099: athrow
      // 09a: dload 4
      // 09c: dload 11
      // 09e: dcmpl
      // 09f: aload 8
      // 0a1: ifnull 114
      // 0a4: goto 0b5
      // 0a7: ldc2_w 731978754625032863
      // 0aa: lload 6
      // 0ac: pop2
      // 0ad: pop2
      // 0ae: checkcast net/minecraft/class_151
      // 0b1: invokestatic org/rusherhack/client/api/ui/window/WindowHandlerBase.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b4: athrow
      // 0b5: iflt 110
      // 0b8: goto 0c9
      // 0bb: ldc2_w 731978754625032863
      // 0be: lload 6
      // 0c0: pop2
      // 0c1: pop2
      // 0c2: checkcast net/minecraft/class_151
      // 0c5: invokestatic org/rusherhack/client/api/ui/window/WindowHandlerBase.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c8: athrow
      // 0c9: dload 4
      // 0cb: dload 11
      // 0cd: dload 15
      // 0cf: dadd
      // 0d0: dcmpg
      // 0d1: aload 8
      // 0d3: ifnull 114
      // 0d6: goto 0e7
      // 0d9: ldc2_w 731978754625032863
      // 0dc: lload 6
      // 0de: pop2
      // 0df: pop2
      // 0e0: checkcast net/minecraft/class_151
      // 0e3: invokestatic org/rusherhack/client/api/ui/window/WindowHandlerBase.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e6: athrow
      // 0e7: ifgt 110
      // 0ea: goto 0fb
      // 0ed: ldc2_w 731978754625032863
      // 0f0: lload 6
      // 0f2: pop2
      // 0f3: pop2
      // 0f4: checkcast net/minecraft/class_151
      // 0f7: invokestatic org/rusherhack/client/api/ui/window/WindowHandlerBase.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0fa: athrow
      // 0fb: bipush 2
      // 0fc: bipush 3
      // 0fd: ixor
      // 0fe: dup
      // 0ff: dup
      // 100: pop2
      // 101: ireturn
      // 102: ldc2_w 731978754625032863
      // 105: lload 6
      // 107: pop2
      // 108: pop2
      // 109: checkcast net/minecraft/class_151
      // 10c: invokestatic org/rusherhack/client/api/ui/window/WindowHandlerBase.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 10f: athrow
      // 110: bipush 0
      // 111: bipush 1
      // 112: dup
      // 113: pop2
      // 114: ldc2_w 734614029707071222
      // 117: lload 6
      // 119: pop2
      // 11a: pop2
      // 11b: invokestatic org/rusherhack/core/setting/Setting.ԉ ()Z
      // 11e: ifeq 141
      // 121: ldc "azaIVb"
      // 123: ldc2_w 731891061417097908
      // 126: lload 6
      // 128: pop2
      // 129: pop2
      // 12a: checkcast java/lang/String
      // 12d: invokestatic org/rusherhack/client/api/ui/window/WindowViewHandlerBase.Ъ (Ljava/lang/String;)V
      // 130: goto 141
      // 133: ldc2_w 731978754625032863
      // 136: lload 6
      // 138: pop2
      // 139: pop2
      // 13a: checkcast net/minecraft/class_151
      // 13d: invokestatic org/rusherhack/client/api/ui/window/WindowHandlerBase.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 140: athrow
      // 141: ireturn
   }

   @Override
   public boolean charTyped(char var1) {
      long var2 = b ^ 13644335972488L;
      long var10000 = 243685779233726772L;
      String var4 = WindowViewHandlerBase.y();
      var10000 = 247320286146514863L;
      IWindowManager var9 = RusherHackAPI.getWindowManager();
      long var10001 = 243715596766518751L;
      Window var7;
      Window var10 = var7 = var9.getFocusedWindow();

      label22: {
         label21: {
            try {
               if (var4 == null) {
                  break label22;
               }

               if (var10 == null) {
                  break label21;
               }
            } catch (class_151 var6) {
               var10001 = 243987201785977813L;
               throw a(var6);
            }

            var10 = var7;
            break label22;
         }

         boolean var10002 = true;
         return false;
      }

      long var12 = 252014684055782702L;
      return var10.charTyped(var1);
   }

   public boolean consumeElementMouseRelease(Window var1, double var2, double var4, int var6) {
      long var7 = b ^ 53703808631609L;
      int var10000 = 3 >> 2;
      int var10002 = 3 >> 2;
      long var10007 = 4671766865571305623L;
      var1.mouseReleased(var2, var4, var6);
      boolean var10004 = true;
      long var10005 = 4668866060705626889L;
      var1.setDragging((boolean)var10002, 0.0, 0.0);
      boolean var9 = true;
      return (boolean)var10000;
   }

   @Override
   public void tick() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/ui/window/WindowHandlerBase.b J
      // 03: ldc2_w 88942395163417
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 67802898605040293
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/api/ui/window/WindowViewHandlerBase.y ()Ljava/lang/String;
      // 11: astore 3
      // 12: aload 0
      // 13: astore 4
      // 15: ldc2_w 72045435984858174
      // 18: lload 1
      // 19: pop2
      // 1a: pop2
      // 1b: invokestatic org/rusherhack/client/api/RusherHackAPI.getWindowManager ()Lorg/rusherhack/client/api/system/IWindowManager;
      // 1e: ldc2_w 69367608341772691
      // 21: lload 1
      // 22: pop2
      // 23: pop2
      // 24: invokeinterface org/rusherhack/client/api/system/IWindowManager.getVisibleWindows ()Ljava/util/List; 1
      // 29: ldc2_w 66155104509027699
      // 2c: lload 1
      // 2d: pop2
      // 2e: pop2
      // 2f: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 34: dup
      // 35: astore 0
      // 36: ldc2_w 68515054645001706
      // 39: lload 1
      // 3a: pop2
      // 3b: pop2
      // 3c: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 41: ifeq 9c
      // 44: aload 0
      // 45: ldc2_w 68679960943587017
      // 48: lload 1
      // 49: pop2
      // 4a: pop2
      // 4b: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 50: checkcast org/rusherhack/client/api/feature/window/Window
      // 53: astore 5
      // 55: aload 3
      // 56: ifnull 98
      // 59: aload 4
      // 5b: aload 5
      // 5d: ldc2_w 69163918001250314
      // 60: lload 1
      // 61: pop2
      // 62: pop2
      // 63: checkcast org/rusherhack/client/api/ui/ElementBase
      // 66: invokevirtual org/rusherhack/client/api/ui/ElementHandlerBase.isEnabled (Lorg/rusherhack/client/api/ui/ElementBase;)Z
      // 69: ifne 8d
      // 6c: goto 7c
      // 6f: ldc2_w 68554126637914180
      // 72: lload 1
      // 73: pop2
      // 74: pop2
      // 75: checkcast net/minecraft/class_151
      // 78: invokestatic org/rusherhack/client/api/ui/window/WindowHandlerBase.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 7b: athrow
      // 7c: aload 0
      // 7d: goto 36
      // 80: ldc2_w 68554126637914180
      // 83: lload 1
      // 84: pop2
      // 85: pop2
      // 86: checkcast net/minecraft/class_151
      // 89: invokestatic org/rusherhack/client/api/ui/window/WindowHandlerBase.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 8c: athrow
      // 8d: aload 5
      // 8f: ldc2_w 67845360377016810
      // 92: lload 1
      // 93: pop2
      // 94: pop2
      // 95: invokevirtual org/rusherhack/client/api/feature/window/Window.tick ()V
      // 98: aload 0
      // 99: goto 36
      // 9c: return
   }

   @Override
   public void consumeMouseRelease(double var1, double var3, int var5) {
      long var6 = b ^ 132935551704806L;
      WindowHandlerBase var9 = this;
      String var10000 = e<"Õ">(-2517571138019606694L, var6);
      Iterator var11 = e<"n">(e<"n">(e<"Õ">(-2521772856164478527L, var6), -2519384131223559060L, var6), -2516333839842920308L, var6);
      String var8 = var10000;

      while (e<"n">(var11, -2518565421860691947L, var6)) {
         Window var10 = (Window)e<"n">(var11, -2518875532553997514L, var6);

         while (e<"n">(var9, var10, var1, var3, var5, -2518167778271563298L, var6)) {
            if (var8 != null) {
               return;
            }
         }
      }
   }

   public WindowHandlerBase() {
      int var10001 = 3 & 4;
      boolean var10003 = true;
      super((boolean)var10001);
   }

   @Override
   public boolean keyTyped(int var1, int var2, int var3) {
      long var4 = b ^ 92726624626890L;
      long var10000 = 3108581955759982966L;
      String var6 = WindowViewHandlerBase.y();
      var10000 = 3111125600841754605L;
      IWindowManager var11 = RusherHackAPI.getWindowManager();
      long var10001 = 3108471336443622813L;
      Window var9;
      Window var12 = var9 = var11.getFocusedWindow();

      label22: {
         label21: {
            try {
               if (var6 == null) {
                  break label22;
               }

               if (var12 == null) {
                  break label21;
               }
            } catch (class_151 var8) {
               var10001 = 3107634566911292311L;
               throw a(var8);
            }

            var12 = var9;
            break label22;
         }

         boolean var10002 = true;
         return false;
      }

      long var10004 = 3111205622340469148L;
      return var12.keyTyped(var1, var2, var3);
   }

   @Override
   public List<Window> getElements() {
      long var1 = b ^ 134348789134334L;
      long var10000 = -5757607872098435879L;
      IWindowManager var3 = RusherHackAPI.getWindowManager();
      long var10001 = -5759812724459918950L;
      Iterable var4 = var3.getFeatures();
      var10001 = -5758172140846180257L;
      return ImmutableList.copyOf(var4);
   }

   public abstract void renderWindowFrame(Window var1, double var2, double var4);

   public abstract WindowContentHandlerBase getContentHandler();

   public abstract WindowViewHandlerBase getViewHandler();

   @Override
   public void consumeMouseMove(double var1, double var3) {
      long var5 = b ^ 21599690887434L;
      long var10000 = -7862263361014992714L;
      String var7 = WindowViewHandlerBase.y();
      var10000 = -7859705280279781843L;
      IWindowManager var12 = RusherHackAPI.getWindowManager();
      long var10001 = -7862223068061103011L;
      Window var10;
      Window var13 = var10 = var12.getFocusedWindow();

      label20: {
         try {
            if (var7 == null) {
               break label20;
            }

            if (var13 == null) {
               return;
            }
         } catch (class_151 var9) {
            var10001 = -7863057500871177641L;
            throw a(var9);
         }

         var13 = var10;
      }

      long var10003 = -7855842194149952812L;
      var13.mouseMoved(var1, var3);
   }

   public boolean consumeElementMouseClick(Window param1, double param2, double param4, int param6) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/ui/window/WindowHandlerBase.b J
      // 03: ldc2_w 126455219676868
      // 06: lxor
      // 07: lstore 7
      // 09: ldc2_w 7290696155798964088
      // 0c: lload 7
      // 0e: pop2
      // 0f: pop2
      // 10: invokestatic org/rusherhack/client/api/ui/window/WindowViewHandlerBase.y ()Ljava/lang/String;
      // 13: astore 9
      // 15: aload 0
      // 16: aload 1
      // 17: astore 0
      // 18: astore 1
      // 19: aload 0
      // 1a: dload 2
      // 1b: dload 4
      // 1d: ldc2_w 7291126210509482351
      // 20: lload 7
      // 22: pop2
      // 23: pop2
      // 24: invokevirtual org/rusherhack/client/api/feature/window/Window.isHovered (DD)Z
      // 27: aload 9
      // 29: ifnull 8a
      // 2c: ifeq 86
      // 2f: goto 40
      // 32: ldc2_w 7290956691331333529
      // 35: lload 7
      // 37: pop2
      // 38: pop2
      // 39: checkcast net/minecraft/class_151
      // 3c: invokestatic org/rusherhack/client/api/ui/window/WindowHandlerBase.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3f: athrow
      // 40: bipush 4
      // 41: bipush 5
      // 42: ixor
      // 43: aload 1
      // 44: aload 0
      // 45: dup_x1
      // 46: dup_x2
      // 47: ldc2_w 7291307710873154530
      // 4a: lload 7
      // 4c: pop2
      // 4d: pop2
      // 4e: checkcast org/rusherhack/client/api/feature/window/Window
      // 51: invokevirtual org/rusherhack/client/api/ui/window/WindowHandlerBase.moveElementToTop (Lorg/rusherhack/client/api/feature/window/Window;)V
      // 54: bipush 2
      // 55: bipush 3
      // 56: ixor
      // 57: dup
      // 58: dup
      // 59: pop2
      // 5a: ldc2_w 7290994818044996709
      // 5d: lload 7
      // 5f: pop2
      // 60: pop2
      // 61: invokevirtual org/rusherhack/client/api/feature/window/Window.setFocused (Z)V
      // 64: dload 2
      // 65: dload 4
      // 67: iload 6
      // 69: ldc2_w 7291363249631240399
      // 6c: lload 7
      // 6e: pop2
      // 6f: pop2
      // 70: invokevirtual org/rusherhack/client/api/feature/window/Window.mouseClicked (DDI)Z
      // 73: pop
      // 74: bipush 1
      // 75: dup
      // 76: pop2
      // 77: ireturn
      // 78: ldc2_w 7290956691331333529
      // 7b: lload 7
      // 7d: pop2
      // 7e: pop2
      // 7f: checkcast net/minecraft/class_151
      // 82: invokestatic org/rusherhack/client/api/ui/window/WindowHandlerBase.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 85: athrow
      // 86: bipush 0
      // 87: bipush 1
      // 88: dup
      // 89: pop2
      // 8a: ireturn
   }

   public Color getWindowColor(Window var1) {
      long var2 = b ^ 34649708320817L;
      long var10000 = -2603756330117866613L;
      Colors var7 = RusherHackAPI.colors();
      long var10001 = -2611862838842963950L;
      ColorSetting var8 = var7.primaryColor();
      var10001 = -2610338489136960807L;
      Color var6 = var8.getValue();

      try {
         var10001 = -2610403385260640560L;
         if (var1.isFocused()) {
            return var6;
         }
      } catch (class_151 var5) {
         var10001 = -2604273578653056148L;
         throw a(var5);
      }

      var10001 = -2611540586248638962L;
      return var6.darker();
   }

   public void moveElementToTop(Window var1) {
      long var2 = b ^ 69153130889316L;
      long var10000 = -4358751128129433789L;
      IWindowManager var4 = RusherHackAPI.getWindowManager();
      long var10002 = -4358632629791765823L;
      var4.moveToTop(var1);
   }

   @Override
   public void renderElements(RenderContext var1, double var2, double var4) {
      long var6 = b ^ 14288375249594L;
      WindowHandlerBase var8 = this;
      Iterator var11;
      Iterator var10000 = var11 = e<"n">(e<"n">(e<"Õ">(8745050305827812765L, var6), 8742944153231966256L, var6), 8739335879091264720L, var6);

      while (e<"n">(var10000, 8741546310546015305L, var6)) {
         Window var9;
         Window var12 = var9 = (Window)e<"n">(var11, 8743558450138814314L, var6);

         try {
            if (e<"n">(var12, 8739498557808187789L, var6)) {
               var10000 = var11;
               continue;
            }
         } catch (class_151 var10) {
            throw e<"Õ">(var10, 8741717255156048359L, var6);
         }

         e<"n">(var8, var9, var1, var2, var4, 8743064833572362287L, var6);
         var10000 = var11;
      }
   }

   @Override
   public void setDefaultPositions() {
   }

   @Override
   public boolean consumeMouseClick(double param1, double param3, int param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/api/ui/window/WindowHandlerBase.b J
      // 003: ldc2_w 52462055393664
      // 006: lxor
      // 007: lstore 6
      // 009: aload 0
      // 00a: astore 9
      // 00c: ldc2_w -8473068382559934404
      // 00f: lload 6
      // 011: invokedynamic Õ (JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/ui/window/WindowHandlerBase.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 016: ldc2_w -8473932114534644057
      // 019: lload 6
      // 01b: invokedynamic Õ (JJ)Lorg/rusherhack/client/api/system/IWindowManager; bsm=org/rusherhack/client/api/ui/window/WindowHandlerBase.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 020: ldc2_w -8471536797760703734
      // 023: lload 6
      // 025: invokedynamic n (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/api/ui/window/WindowHandlerBase.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02a: dup
      // 02b: ldc2_w -8469743169687853514
      // 02e: lload 6
      // 030: invokedynamic n (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/api/ui/window/WindowHandlerBase.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 035: ldc2_w -8470857340491897867
      // 038: lload 6
      // 03a: invokedynamic n (Ljava/lang/Object;IJJ)Ljava/util/ListIterator; bsm=org/rusherhack/client/api/ui/window/WindowHandlerBase.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03f: astore 0
      // 040: astore 8
      // 042: bipush 3
      // 043: bipush 4
      // 044: iand
      // 045: bipush 1
      // 046: dup
      // 047: pop2
      // 048: istore 10
      // 04a: aload 0
      // 04b: ldc2_w -8471925250921588120
      // 04e: lload 6
      // 050: invokedynamic n (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/ui/window/WindowHandlerBase.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 055: ifeq 12b
      // 058: aload 0
      // 059: ldc2_w -8471329608032120215
      // 05c: lload 6
      // 05e: invokedynamic n (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/api/ui/window/WindowHandlerBase.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 063: checkcast org/rusherhack/client/api/feature/window/Window
      // 066: dup
      // 067: astore 11
      // 069: ldc2_w -8470482641880552777
      // 06c: lload 6
      // 06e: invokedynamic n (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/ui/window/WindowHandlerBase.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 073: aload 8
      // 075: ifnull 12f
      // 078: aload 8
      // 07a: ifnull 0ad
      // 07d: goto 08b
      // 080: ldc2_w -8472692777336941859
      // 083: lload 6
      // 085: invokedynamic Õ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/ui/window/WindowHandlerBase.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: athrow
      // 08b: ifeq 0ab
      // 08e: goto 09c
      // 091: ldc2_w -8472692777336941859
      // 094: lload 6
      // 096: invokedynamic Õ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/ui/window/WindowHandlerBase.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b: athrow
      // 09c: aload 0
      // 09d: goto 04b
      // 0a0: ldc2_w -8472692777336941859
      // 0a3: lload 6
      // 0a5: invokedynamic Õ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/ui/window/WindowHandlerBase.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: athrow
      // 0ab: iload 10
      // 0ad: aload 8
      // 0af: ifnull 0e3
      // 0b2: ifne 114
      // 0b5: goto 0c3
      // 0b8: ldc2_w -8472692777336941859
      // 0bb: lload 6
      // 0bd: invokedynamic Õ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/ui/window/WindowHandlerBase.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: athrow
      // 0c3: aload 9
      // 0c5: aload 11
      // 0c7: dload 1
      // 0c8: dload 3
      // 0c9: iload 5
      // 0cb: ldc2_w -8470199389010501527
      // 0ce: lload 6
      // 0d0: invokedynamic n (Ljava/lang/Object;Ljava/lang/Object;DDIJJ)Z bsm=org/rusherhack/client/api/ui/window/WindowHandlerBase.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: goto 0e3
      // 0d8: ldc2_w -8472692777336941859
      // 0db: lload 6
      // 0dd: invokedynamic Õ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/ui/window/WindowHandlerBase.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2: athrow
      // 0e3: aload 8
      // 0e5: ifnull 10d
      // 0e8: ifeq 114
      // 0eb: goto 0f9
      // 0ee: ldc2_w -8472692777336941859
      // 0f1: lload 6
      // 0f3: invokedynamic Õ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/ui/window/WindowHandlerBase.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f8: athrow
      // 0f9: bipush 5
      // 0fa: bipush 2
      // 0fb: ishr
      // 0fc: dup
      // 0fd: dup
      // 0fe: pop2
      // 0ff: goto 10d
      // 102: ldc2_w -8472692777336941859
      // 105: lload 6
      // 107: invokedynamic Õ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/ui/window/WindowHandlerBase.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c: athrow
      // 10d: istore 10
      // 10f: aload 8
      // 111: ifnonnull 04a
      // 114: aload 11
      // 116: bipush 3
      // 117: bipush 2
      // 118: ishr
      // 119: bipush 1
      // 11a: dup
      // 11b: pop2
      // 11c: ldc2_w -8472804046773239007
      // 11f: lload 6
      // 121: invokedynamic n (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/api/ui/window/WindowHandlerBase.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 126: aload 8
      // 128: ifnonnull 04a
      // 12b: bipush 0
      // 12c: bipush 1
      // 12d: dup
      // 12e: pop2
      // 12f: ireturn
   }

   public abstract int getFramePadding(WindowHandlerBase$WindowSide var1);

   static {
      c();
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static int m(long var0, long var2) {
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
               case 0 -> 6;
               case 1 -> 25;
               case 2 -> 61;
               case 3 -> 52;
               case 4 -> 56;
               case 5 -> 41;
               case 6 -> 19;
               case 7 -> 60;
               case 8 -> 9;
               case 9 -> 29;
               case 10 -> 10;
               case 11 -> 22;
               case 12 -> 23;
               case 13 -> 38;
               case 14 -> 33;
               case 15 -> 55;
               case 16 -> 53;
               case 17 -> 0;
               case 18 -> 20;
               case 19 -> 1;
               case 20 -> 36;
               case 21 -> 42;
               case 22 -> 27;
               case 23 -> 18;
               case 24 -> 31;
               case 25 -> 32;
               case 26 -> 40;
               case 27 -> 4;
               case 28 -> 62;
               case 29 -> 14;
               case 30 -> 16;
               case 31 -> 28;
               case 32 -> 35;
               case 33 -> 58;
               case 34 -> 15;
               case 35 -> 48;
               case 36 -> 11;
               case 37 -> 45;
               case 38 -> 57;
               case 39 -> 3;
               case 40 -> 51;
               case 41 -> 13;
               case 42 -> 5;
               case 43 -> 49;
               case 44 -> 26;
               case 45 -> 54;
               case 46 -> 46;
               case 47 -> 7;
               case 48 -> 63;
               case 49 -> 47;
               case 50 -> 17;
               case 51 -> 8;
               case 52 -> 39;
               case 53 -> 43;
               case 54 -> 59;
               case 55 -> 24;
               case 56 -> 2;
               case 57 -> 44;
               case 58 -> 12;
               case 59 -> 30;
               case 60 -> 34;
               case 61 -> 21;
               case 62 -> 37;
               default -> 50;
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

   private static void c() {
      p[0] = "t<BTwAh&@\bmUx%\u000b\u0019i]~ QTdDr`C\u001fd@n<@Tr]u*J\r+cr A\u0015r";
      p[1] = double.class;
      q[1] = "java/lang/Double";
      p[2] = boolean.class;
      q[2] = "java/lang/Boolean";
      p[3] = "(:&>Il4 $bSx$#osWp\"&5>Zi.f4y\u0015n.&%\u007fL7\u0010!/tTn\u000f)/tW|5\n c^";
      p[4] = void.class;
      q[4] = "java/lang/Void";
      p[5] = int.class;
      q[5] = "java/lang/Integer";
      p[6] = "$D\u001e\u0003Gh8^\u001c_]|(]WNYt.X\r\u0003Tm\"\u0018\fD\u001bj\"X\u001dBB3\u001c_\u0017IZj\u001d_\u001cZ}|%R\u0015HG_*E\u001c";
      p[7] = " :\tWs7+5\u0018\u0018\u000e/82\u0011Q";
      p[8] = "3L\u0007\u007f@V3L\u0010#LY)\u0007\u0010=LL.vBd\u001c";
      p[9] = "bA\u000b\u0002CD~[\t^YPnXBO]Xh]\u0018\u0002PAd\u001d\u001fUBEh^BefXcW\u0003[|PcR\u000bIC";
      p[10] = "\u000e(-J\u001ah\u0010 7\u0005xt\u0017=";
      p[11] = "4!8OH;*)\"\u0000*'-4\u0007Z\u0003<?4!\\";
      p[12] = "\u0018\u0010>CK\u000b\u0013\u001f/\f*\u0005\u0018\u0014+V";
      p[13] = "D\n\u001fl+4X\u0010\u001d01 H\u0013V!5(N\u0016\fl81BV*7*)N\n0#:*j(1";
      p[14] = "u*B\u0012)\u001bi0@N3\u000fy3\u000b_4\u001c\u007fvVY/\u001as6B\u0012\b\u000bn,LR<";
      p[15] = "*yy\\-z6c{\u00007n&`0\u00113f ej\\>\u007f,%k\u001bqJ)ns\u00171{\u0007jm\u0017";
      p[16] = "[,l)(JG6nu2^W5%d6VQ0\u007f);O]p~ntzX;fb4K|?ec6ZF\u001cjt?";
      p[17] = "\u0019V]\u000e\u0005\u000e\u0007^GAb\u000f\u0016EJ\u001bD\t";
      p[18] = "NJK|JHRPI P\\BS\u00021TTDVX|YMH\u0016^7VYDJ\u0002\u001bjXO\\I Y_M]\u001e\u0016";
      p[19] = "\u001b4.F\u000f\u0005\u0007.,\u001a\u0015\u0011\u0017-g\u000b\u0011\u0019\u0011(=F\u001c\u0000\u001dh;\r\u0013\u0014\u00114g!/\u0015\u001a\",\u001a\u0018\u0002F\u0002";
      p[20] = "@\u0017\u0005\fk1\\\r\u0007Pq%L\u000eLAu-J\u000b\u0016\fx4FK\u0017K73F\u000b\u0006Mnjx\f\fFv3g\u0004\fFu!]'\u0003Q|`x\f\fFv3|\f\u0006G";
      p[21] = "ZIjt\u007faZI}(sn@\u0002}6s{Gs-i ";
      p[22] = "P\u0017\u0012IaDL\r\u0010\u0015{P\\\u000e[\u0004\u007fXZ\u000b\u0001IrAVK\u0007\u0002}UZ\u0017[\u0001|_KK<!|_K7\u0010\twTM\u0000\u0007";
      p[23] = "([$bY^4A&>CJ$Bm/GB\"G7bJ[.\u00071)EO\"[m\u001eNE#L1\u000fDE3L;8";
      p[24] = "\u0010cU\u000f\u001aq\fyWS\u0000e\u001cz\u001cB\u0004m\u001a\u007fF\u000f\tt\u0016?@D\u0006`\u001ac\u001ch;g\u0016bAN\u001ae\u001d}W";
      p[25] = "v,yuL%j6{)V1z508R9|0ju_ ppk2\u0010'p0z4I~z1p/[>mpI2P4v)]4P$|0j";
      p[26] = "e;k?l\u000fy!icv\u001bi\"\"rr\u0013o'x?\u007f\ncgyx0\rc'h~iT| if0-c'h~i,c,{";
      p[27] = "\u0004b|3n^\u0018x~otJ\b{5~pB\u000e~o3}[\u0002>nt2\\\u0002~\u007frk\u0005<yuys\\(\u007fuiyE\u001fXzsxG\u000ebY|oN";
      p[28] = "3\bIazx1\u0016\u0000\u0002qc.\u0013V|h%:)Z.s|";
      p[29] = char.class;
      q[29] = "java/lang/Character";
      p[30] = "(\t~-:\u00004\u0013|q \u0014$\u00107`$\u001c\"\u0015m-)\u0005.Ujf<\u0001.\u0015~-\u000b\u001a+\u0014kP-\u00013\u0012wd";
      p[31] = "M?0yv\u0004P*h[7\tH,";
      p[32] = "r=Za\u0015Jn'X=\u000f^~$\u0013,\u000bVx!Ia\u0006OtaN6\u0014Kx\"\u0013\f\bSr=N";
      p[33] = "s4\u0004&U\u000f\u007f<\u0005m\u001c\u0003\u007f6\u0004g\\Ns4\u0005dW\u0003du e_\u0015d:\u000bdW,y(\u001d";
      p[34] = "`r\u0013O\u00171k}\u0002\u0000p)oa\u0004LU8";
      p[35] = "Pp-t\u001daLj/(\u0007u\\id9\u0000fZ,,?\u000e`Jp/t&RZc>/\u001dqrc$;\bqM";
      p[36] = "Fb\u0002S`F]=\u000b#7HJ{3R$EO\u0001\f\u0013$RGhUQ-O#;U\u001flCJsR\u001c<(";
      p[37] = "\u000eqN\u0010+\u0004\u0014bN\u0006K\u0010\u0007`+\u0001/\u0002\u0007\u001c\u0011\u0015{\u0012W\u007f\u0018R2\u0001j";
      p[38] = "L\u001f\u0003=,Q\u001b\u0007\u0002>QWJ\u0003%47TJ\u0005\u0012#QTD\u0014\r3#Y\u001eG\u0014Y";
      p[39] = "\u0001_=\u0000M\t\u000e\n>\u0005r{+<Z-71\u0001_=\u0000M\t\u000e\n>\u0005";
      p[40] = "[',PL\u0004@x% \u0015\rC?,k\u0014\u000bU',Lp\u001aB*%\u001aN\u000eO6AP\f\u0004Z~\u007fD\u0001\u0018>\u007f'\u0019M\u0005\u0004txB\bj\u0004~}\u0010\u001b\u0003Ly~@p";
      p[41] = "\u0005F<q\u0017\u0004\b\u001coh}\u001c\u0004J6e}\u001b\r\u001e-c\u0014\u0013\u0014[n\u0003\u0013\u0018\u0016B2hF\u001b\u0003JW8\u0017\f\u0017Cld\u0010\u0017\u0012%";
      p[42] = "\u0002\u0000\u001b\u001f\u001d\b\u0019_\u0012o@\u001d)\u0004\u001d\u0012Z\u000b\u000bcLU\u001dV\f\n\u0004R\u001e\u0006g";
      p[43] = "G9cfS`W6p!,tR0c=MpSYv9\u0017aH0~ R\"(";
      p[44] = "\u000e0z\fax_bw]\u0013xP/}<(e\b`\u007f\u0006#:S%\u0010";
      p[45] = "M\u001c=\f\u0018 \u0015\u001a`\u0016cd@\u0001\u000fm\u0013cC\u0019dS\u0007n_}.\u0011\r{\u0017C:\u001c\u0011\u001f";
      p[46] = "2i\u0018\u001eK/)6\u0011n\u0018,+P\u0012\t\u000b\u001f6g\nn\u0016pof\u000f\u0002\u0014\u007ff1u";
      p[47] = "\u0012qV\u007f>+EiW|C-\u0014md|%>#|Lw.8\u0014k*u-=\u001etA .(\u0016\u0011";
      p[48] = "?\u0015i;u+nGdj\u00071|\u0015yb{7zxiu?`yC|3co\u0000";
      p[49] = "uZbFQZn\u0005k6\u0016Yluu_\u0002[q_`6W\u000e,\td_\u001f\t/Y\u000fF\u0011Zt\u00031R\u001cF\u0010IsX\t\u000e.]~Dm\u000fzCqPVS}Xt6";
      p[50] = "-9|<\b\"6fuLU7\b;} Y*H`+p\u0004'!(,sTL";
      p[51] = "\u0018\u0013\u000bE~Q\u0001T\u0012G\u0012ǉq\u0012HD\"F\u0018ZOGr-JB\b\u0006t\u0016\u0016E\u0013\u0003\u0012";
      p[52] = "\u001b:[I\u0017<\u0016`\bP}#\u001150\u0000\u00174\t?\u000b\\\u0010/\fY";
      p[53] = "rT2\rQ\u0017(\u0010{DkMzOe\u0018\u0006w~Oe\u0011\u0011ftOu\u0011\rQ\u0013Ih\u001f\nV,\u0011nB\u0010-cUg\u0018Q\u0013wX{|\u001bQ}M3B\u000f\\a)hMSAiEjBZ\u0016\u0013\u0012c\u0006\u0015K(Nd\u001d\u0010-";
      p[54] = "6\u0017,d+tbC)zGqk\u001c(c\"wA\u001e>{*|p?4c<wG\u001e2u$\u001ai\u0019>n{trF7\u001e7fb\u001ei #k~z#b)~6D7o5\u001a7\u001cj#( <C1fG 6Fcu.h1E3\u001e";
      p[55] = "x}-A\u001cMa:4Cp\u0530\u0011|n@@Zx4iC\u00101";
      p[56] = "\u0019z~f\u0002p\u0002%w\u0016[y\u0001b~SY`\u0011u\u0013fBp\u0018#-rOl|ioxZ$B}bd>%\u0016cmp\u0005y\u0011xh\u0016";
      p[57] = "\u0010\"fn/\u0000\u0012-o9U\u0017\u001co\u0000c8\u00131~?m5\u0010qc\"l1VOw/pUW\u001bi dn\u000b\u001cr%\u0002";
      p[58] = "2#\u0001Dk_;dHWVP?$RD,<2#\u0001Dk_;dHWV";
      p[59] = "e{D0>#gtMgD4i6\"=)0[+\u0010 $Ot6\u00128~q`;\u000e\\\u007f%~4\u001ag#\"e1|";
      p[60] = "\u0017A37m<F\u0013>f\u001f#IW%Fc*RE%`eG\u0013J`:p}\u0018\u0015;\u007f\u001fxUE<>c\u007fQQ)\u0007";
      p[61] = "SIp-.CJ\u000ei/BϤ:H3,rTS\u00004/\"?";
      p[62] = "~x:oXQ%iqlfTab$j\u001c]Pd%d\u001c,\u007fnz{\u0006We}zmf";
      p[63] = " l8\\x8;31,+;9P4@86E\u007f)B l{k$^D";
      p[64] = ")mA\u001dGM9bRZ8N!vT&ZN#wULT_!o9";
      p[65] = "\u0012]bZb~F\tgD\u000eqS}yMk}NL]Gp}R]q ksE@!Np,L0m\\`t\u0012\u000eyQ|\u0010XLsD4.LAo 4*\u0014\u0000vI|-\u0017P\u001d";
      p[66] = "$\u001a|\"\u007fE)@/;\u0015V33j1q[)\u001fxP/\rtI|9g\nw\u0019\u0017";
      p[67] = "Rr\u0010k\u0018t^nDg`wVw\u007f\u0001\u0010dUo\u0015?\u0004iI\u000b";
      p[68] = "=\u0018Z\b\"\u0000f@\u001c\\\u001a\u001e7\u0000,^s\r'\u0006\u000fH\u001a\u0017+\u0011\bS*K:\r\u00033";
      p[69] = "C\\=Q8\"LY-\tB+\u0010G\u001aQ9%\u0017_)o#\"\u0011\\;KB{\u0010QtB9*B\\%0";
      p[70] = "mYUHN\u0012j]A]w\u0016(IBL\u0010\u0013)$\fLM\u0016mD[G\r\u001cR";
      p[71] = "\u000fG2bN5[\u00137|\"!XL!uX\u0016QG(uD'5O.uRg[Tq|\"4URvgY$ZA1\u0018R'[Nw&F*G*=dL?\u000f\u0014)iP[\u000e@7fD`RG,c\"";
      p[72] = "x!,_Guc~%/\u001e|`9,u\u0016\u007fp+:B\u0017\u001bm>/KA%y33/\u000bgs&{\u0011\u001fjoBzIB&rxq\u0016\u0019c\u001dy+U\u0005}&%,N\u0000\u001b";
      p[73] = "\u0012^0]\u001b~\t\u00019-H}\u000b}0LHp\u000b=-QItM\u00039\\U\u0010";
      p[74] = "cO\t){\r7\u001e\u0015i\u0006Sr?\u000b<lVd\u001em<\u007f\rc\n\u00010cYorWo:\u0002b\u001b\u001fh9R\t";
      p[75] = "RZ\u001a\u000e\u0012\u0004\u000fUA@p_\u0004ZMD\u000b4\u0006EQRNI]T\u001aQp";
      p[76] = "BlyD8(W*%KAuEb=tqr\u0012j~\u0014&yR`A";
      p[77] = "(a\u0015G&v$>\bLIt/&\"F(w39\u0003g.|He\u0013W7js9\u0014L2\f";
      p[78] = "%r\u00191F<*'\u001a4yX\u000f\u0015\"6F?\"r\u001a9\u0013<'";
      p[79] = "\u0005~#\u0014>q\u0002z7\u0001\u0007mSx\u0012\u000bjs[d7\n\u00077\u0000?z\u001an\u007f\u0007<*q";
      p[80] = "(pB,=_h,\u001a/Lс\u0014rGtr[r-U+ c/%Q3*Xs\"J6L";
      p[81] = "P%\u001c\u001cM|Ec@\u00134'S bAD;:a\u001e\u0010\u0004,S)\u0019\u0013TG";
      p[82] = "f3pL`\u00102guR\f\u0017\\cv\u000fw\u0003\" \u007fSb~a'6Mq\u0000\".jX\f";
      p[83] = "2Mg\u001d25)\u0012nmu6+`m\u0006s :B\nW4ggEc\u001f3d7.1\u0007t%1\u0015m\u0000o W";
      p[84] = "\u000ed`aL\u0017\u0002;}j#\u0016\u0005:wpD\u0017$<|\u000bS\u0011\u0000?65G\u001c\u001c[|wM\tTehzQm\u001e'bo\u0019S\n*~\u000bS\u0011\u0000?65G\u001c\u001c[7aY\u0013\b`kfB\u0016n";
      p[85] = "pj,;nqk5%K3dUn?&(ry\t17<{/7%: \u001feu//h!qx3Kh%)9*\" \"*iA";
      p[86] = ">\u0003}UDkjWxK(nc\byRMhI\noJEcx+eRSh^\u0003fBA~ingLEu8\u0000|\u0013L\u0005t\u0012lK\u0012;`\u001fp/Xyj\n8\u0011Ltvn9I\u00118kT2\u0016J}\u0004T8\u0013\u0018nm\u001c?\u0010H\u0005";
      p[87] = "|3E4fK(g@*\n@! W\u0003nH#3\\2VB\u001a9BNoF+.\u0006 t\u0019\"^\u0001$p[ e]#k^F";
      p[88] = "\u0018h\u000f\\\u001e3\u00037\u0006,^<\u0016hb\u0017H'\u0003mYKO<\u0006\u000b";
      p[89] = "+pT1S-$%W4lO\u0007\u0000/\u0007lxyt\u0005dTw,w\u0000";
      p[90] = "\u00072\u007f\u0007[\u000fSfz\u00197\u001bP9l\u0010M>\\9l\u001aH/G6e\u00107\u0004^2pAY\u001f\u0001;\u0000\rK\u000fYe>\u0019F\u0013=/|\u0013S[\u0003;q\u000f7ZW%~\u001b\f\u0006P>{}";
      p[91] = "5`a\u007fT,n!~s:\"7ihWTI6`tzZyjqhq:,!iv~_w`vz\u0010";
      p[92] = "_~Op\\}\u000b*Jn0|\bo~pYv\bKYf\\r\u0003|0g\u000f(\u000f,\bhZ+\n\u0013\u000bl\t.\n)\u00003Rke";
      p[93] = "\u0018l\u000bq5IL8\u000eoYHO}?l?[Og\bK0ANe\u0019qYF_:\u00051c\u001c\u001bsL\u000b";
      p[94] = "iN:>HHfK*f2A:U\r8YS,D/\u0000SH;N<_WM:Y\u007f1L\u00123)";
      p[95] = "m\u000f1\tf)-Si\n\u0017dQ\r4Q)-7R&\u000e{\u0015";
      p[96] = "\u000f\teI:\u001e\u0003\u00151EB\u001d\u000b\f\u000b#2\u000e\b\u0014`\u001d&\u0003\u0014p";
      p[97] = "y\u001d1\u001e\u0005}vH2\u001b:\u0001YlVtWz/H5LX/,M";
      p[98] = "B{mRb\u000b\u001a}0H\u0019OOf^3iHL~4\r}EP\u001a~OwP\u0018$jBk4";
      p[99] = "7DC1\u0011\u0003jK\u0018\u007fs\\k\\,`\u0015_a_6h\u0015ZiM\t\u0001MT\u007fA\tgBQo\u0019s";
      p[100] = "\nKaX\fm\u0011\u0014h(Sn\u001et}P]oo\u0013j\u0011\rlU\u00185JH\u0003TN5\u0015_9_\u0011nP08\t\u00111G\n3VJt(\n9S\u0018gAB>PH\f";
      p[101] = "P\u0006\u0004W&s_\u0003\u0014\u000f\\p\t\u001f\u0010j;I\t\u0019}S?x\u001e]\u0013H`qnZ\u0017L\"sU\u0006\u0010W'\u0015";
   }

   private static Class n(long var0, long var2) {
      Class var5 = null;
      int var4 = m(var0, var2);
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
      Object var5 = p[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = q[var4];
         int var7 = var6.indexOf(8);
         Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = n(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = g(var12, var10, var11);
            if (var13 != null) {
               p[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = h(var14[var15], var10, var11);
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
               var12 = n(863471232519839L, 0L);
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
      Object var5 = p[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = q[var4];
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
               p[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = n(863471232519839L, 0L);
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
               var23 = n(863471232519839L, 0L);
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
         if (var8 != 228 && var8 != 224 && var8 != 'U' && var8 != 208) {
            var11 = p(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'n') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 213) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 228) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 224) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'U') {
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

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/api/ui/window/WindowHandlerBase" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
