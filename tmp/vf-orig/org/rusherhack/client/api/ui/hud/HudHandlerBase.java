package org.rusherhack.client.api.ui.hud;

import java.awt.Color;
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
import org.rusherhack.client.api.feature.hud.HudElement;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.ui.ElementHandlerBase;
import org.rusherhack.client.api.ui.panel.PanelHandlerBase;
import org.rusherhack.client.impl.yd;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public abstract class HudHandlerBase extends ElementHandlerBase<HudElement> {
   private IFontRenderer ì;
   public boolean shouldResortLists;
   private static Setting[] Ӥ;
   private static final long b = yd.a(9060464199495027275L, -749554048293501582L, MethodHandles.lookup().lookupClass()).a(25002482747729L);
   private static final Object[] k = new Object[119];
   private static final String[] l = new String[119];

   public void renderElement(HudElement param1, RenderContext param2, double param3, double param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/api/ui/hud/HudHandlerBase.b J
      // 003: ldc2_w 57587219424340
      // 006: lxor
      // 007: lstore 7
      // 009: aload 0
      // 00a: aload 1
      // 00b: astore 0
      // 00c: astore 1
      // 00d: ldc2_w -2184899607459853382
      // 010: lload 7
      // 012: invokedynamic r (JJ)[Lorg/rusherhack/core/setting/Setting; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 017: aload 2
      // 018: ldc2_w -2183767220190376916
      // 01b: lload 7
      // 01d: invokedynamic Ç (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 022: astore 10
      // 024: astore 9
      // 026: aload 1
      // 027: aload 10
      // 029: aload 0
      // 02a: ldc2_w -2184183721416270496
      // 02d: lload 7
      // 02f: invokedynamic Ç (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 034: dstore 11
      // 036: ldc2_w -2183480941021059022
      // 039: lload 7
      // 03b: invokedynamic Ç (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 040: aload 10
      // 042: aload 0
      // 043: ldc2_w -2181584372008401268
      // 046: lload 7
      // 048: invokedynamic Ç (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04d: d2f
      // 04e: aload 0
      // 04f: ldc2_w -2182687563891239284
      // 052: lload 7
      // 054: invokedynamic Ç (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 059: d2f
      // 05a: ldc2_w -2183601197512359593
      // 05d: lload 7
      // 05f: invokedynamic Ç (Ljava/lang/Object;FFJJ)Lorg/joml/Matrix3x2f; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 064: aload 10
      // 066: dload 11
      // 068: d2f
      // 069: dload 11
      // 06b: d2f
      // 06c: ldc2_w -2183347334675451924
      // 06f: lload 7
      // 071: invokedynamic Ç (Ljava/lang/Object;FFJJ)Lorg/joml/Matrix3x2f; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: pop
      // 077: pop2
      // 078: aload 9
      // 07a: ifnull 0b9
      // 07d: ldc2_w -2181130293817408591
      // 080: lload 7
      // 082: invokedynamic Ç (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 087: ifeq 0b8
      // 08a: goto 098
      // 08d: ldc2_w -2183750048405738416
      // 090: lload 7
      // 092: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 097: athrow
      // 098: aload 10
      // 09a: aload 1
      // 09b: aload 0
      // 09c: aload 2
      // 09d: dload 3
      // 09e: dload 5
      // 0a0: ldc2_w -2185892109439657279
      // 0a3: lload 7
      // 0a5: invokedynamic Ç (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;DDJJ)V bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: goto 0ca
      // 0ad: ldc2_w -2183750048405738416
      // 0b0: lload 7
      // 0b2: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b7: athrow
      // 0b8: aload 1
      // 0b9: aload 0
      // 0ba: aload 2
      // 0bb: dload 3
      // 0bc: dload 5
      // 0be: ldc2_w -2180789312450844588
      // 0c1: lload 7
      // 0c3: invokedynamic Ç (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;DDJJ)V bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c8: aload 10
      // 0ca: ldc2_w -2182972444991526732
      // 0cd: lload 7
      // 0cf: invokedynamic Ç (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d4: pop
      // 0d5: aload 0
      // 0d6: aload 9
      // 0d8: ifnull 0fe
      // 0db: instanceof org/rusherhack/client/api/feature/hud/ListHudElement
      // 0de: ifeq 129
      // 0e1: goto 0ef
      // 0e4: ldc2_w -2183750048405738416
      // 0e7: lload 7
      // 0e9: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ee: athrow
      // 0ef: aload 0
      // 0f0: goto 0fe
      // 0f3: ldc2_w -2183750048405738416
      // 0f6: lload 7
      // 0f8: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fd: athrow
      // 0fe: checkcast org/rusherhack/client/api/feature/hud/ListHudElement
      // 101: astore 0
      // 102: aload 1
      // 103: ldc2_w -2181054741034174704
      // 106: lload 7
      // 108: invokedynamic Ð (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10d: ifeq 129
      // 110: aload 0
      // 111: ldc2_w -2182275477645873635
      // 114: lload 7
      // 116: invokedynamic Ç (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b: goto 129
      // 11e: ldc2_w -2183750048405738416
      // 121: lload 7
      // 123: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: athrow
      // 129: aload 9
      // 12b: ifnonnull 163
      // 12e: ldc2_w -2184622864959626908
      // 131: lload 7
      // 133: invokedynamic r (JJ)Z bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 138: ifeq 158
      // 13b: goto 149
      // 13e: ldc2_w -2183750048405738416
      // 141: lload 7
      // 143: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 148: athrow
      // 149: bipush 0
      // 14a: goto 159
      // 14d: ldc2_w -2183750048405738416
      // 150: lload 7
      // 152: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 157: athrow
      // 158: bipush 1
      // 159: ldc2_w -2184414236968548289
      // 15c: lload 7
      // 15e: invokedynamic r (ZJJ)V bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 163: return
      // try (24 -> 57): 58 net/minecraft/class_151
      // try (53 -> 72): 72 net/minecraft/class_151
      // try (85 -> 94): 95 net/minecraft/class_151
      // try (92 -> 100): 101 net/minecraft/class_151
      // try (107 -> 116): 117 net/minecraft/class_151
      // try (121 -> 127): 128 net/minecraft/class_151
      // try (123 -> 134): 134 net/minecraft/class_151
   }

   public boolean keyTyped(int param1, int param2, int param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/ui/hud/HudHandlerBase.b J
      // 03: ldc2_w 31154519420609
      // 06: lxor
      // 07: lstore 4
      // 09: aload 0
      // 0a: astore 7
      // 0c: ldc2_w 3114385754133283119
      // 0f: lload 4
      // 11: invokedynamic r (JJ)[Lorg/rusherhack/core/setting/Setting; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16: aload 7
      // 18: dup
      // 19: iload 1
      // 1a: iload 2
      // 1b: iload 3
      // 1c: invokespecial org/rusherhack/client/api/ui/ElementHandlerBase.keyTyped (III)Z
      // 1f: istore 0
      // 20: ldc2_w 3108008375193304415
      // 23: lload 4
      // 25: invokedynamic Ç (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/ui/panel/PanelHandlerBase; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a: astore 8
      // 2c: astore 6
      // 2e: iload 0
      // 2f: aload 6
      // 31: ifnull 7c
      // 34: ifne 7b
      // 37: goto 45
      // 3a: ldc2_w 3108867834975446725
      // 3d: lload 4
      // 3f: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44: athrow
      // 45: aload 8
      // 47: aload 6
      // 49: ifnull 6d
      // 4c: goto 5a
      // 4f: ldc2_w 3108867834975446725
      // 52: lload 4
      // 54: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: athrow
      // 5a: ifnull 7b
      // 5d: goto 6b
      // 60: ldc2_w 3108867834975446725
      // 63: lload 4
      // 65: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a: athrow
      // 6b: aload 8
      // 6d: iload 1
      // 6e: iload 2
      // 6f: iload 3
      // 70: ldc2_w 3108424923591351288
      // 73: lload 4
      // 75: invokedynamic Ç (Ljava/lang/Object;IIIJJ)Z bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a: istore 0
      // 7b: iload 0
      // 7c: ireturn
      // try (21 -> 25): 26 net/minecraft/class_151
      // try (24 -> 33): 34 net/minecraft/class_151
      // try (30 -> 39): 40 net/minecraft/class_151
   }

   public void tick() {
      long var1 = b ^ 27370220881170L;
      Setting[] var3 = c<"r">(66289447104015100L, var1);
      HudHandlerBase var4 = this;
      PanelHandlerBase var6;
      PanelHandlerBase var10000 = var6 = c<"Ç">(var4, 68356188538853004L, var1);

      label21: {
         label20: {
            try {
               if (var3 == null) {
                  break label20;
               }

               if (var10000 == null) {
                  break label21;
               }
            } catch (class_151 var5) {
               throw c<"r">(var5, 69786424307764502L, var1);
            }

            var10000 = var6;
         }

         c<"Ç">(var10000, 68009600052843239L, var1);
      }

      var4.tick();
   }

   public HudHandlerBase(boolean var1) {
      long var2 = b ^ 41870249933758L;
      boolean var4 = var1;
      HudHandlerBase var5 = this;
      int var10001 = 5 >> 3;
      var5./* $VF: Unable to resugar constructor */<init>(var4);
      c<"ë">(var5, null, -4732859019933882789L, var2);
      boolean var10003 = true;
      c<"ë">(var5, (var10001 != 0), -4732926758554720006L, var2);
   }

   public void render(RenderContext param1, double param2, double param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/ui/hud/HudHandlerBase.b J
      // 03: ldc2_w 132797002263718
      // 06: lxor
      // 07: lstore 6
      // 09: ldc2_w -6242022321405344952
      // 0c: lload 6
      // 0e: invokedynamic r (JJ)[Lorg/rusherhack/core/setting/Setting; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 8
      // 15: aload 0
      // 16: astore 10
      // 18: aload 10
      // 1a: ldc2_w -6249103246051213512
      // 1d: lload 6
      // 1f: invokedynamic Ç (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/ui/panel/PanelHandlerBase; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: dup
      // 25: astore 9
      // 27: ifnull db
      // 2a: aload 10
      // 2c: dup
      // 2d: ldc2_w -6243953171919588988
      // 30: lload 6
      // 32: invokedynamic Ç (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/IRenderer2D; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: astore 0
      // 38: ldc2_w -6248003501821174486
      // 3b: lload 6
      // 3d: invokedynamic Ç (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/font/IFontRenderer; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42: astore 11
      // 44: aload 1
      // 45: ldc2_w -6249870452952578850
      // 48: lload 6
      // 4a: invokedynamic Ç (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: pop
      // 50: aload 0
      // 51: ldc2_w -6250460666790127483
      // 54: lload 6
      // 56: invokedynamic Ç (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: dup
      // 5c: istore 12
      // 5e: aload 8
      // 60: ifnull bf
      // 63: ifne 9a
      // 66: goto 74
      // 69: ldc2_w -6249995445864700766
      // 6c: lload 6
      // 6e: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 73: athrow
      // 74: aload 0
      // 75: aload 1
      // 76: ldc2_w -6242157310442764380
      // 79: lload 6
      // 7b: invokedynamic Ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_332; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 80: aload 11
      // 82: ldc2_w -6244059306867493065
      // 85: lload 6
      // 87: invokedynamic Ç (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8c: goto 9a
      // 8f: ldc2_w -6249995445864700766
      // 92: lload 6
      // 94: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 99: athrow
      // 9a: aload 9
      // 9c: aload 1
      // 9d: dload 2
      // 9e: dload 4
      // a0: ldc2_w -6242737808983558620
      // a3: lload 6
      // a5: invokedynamic Ç (Ljava/lang/Object;Ljava/lang/Object;DDJJ)V bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // aa: aload 8
      // ac: ifnull eb
      // af: iload 12
      // b1: goto bf
      // b4: ldc2_w -6249995445864700766
      // b7: lload 6
      // b9: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // be: athrow
      // bf: ifne db
      // c2: aload 0
      // c3: ldc2_w -6243079930554000260
      // c6: lload 6
      // c8: invokedynamic Ç (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cd: goto db
      // d0: ldc2_w -6249995445864700766
      // d3: lload 6
      // d5: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // da: athrow
      // db: aload 10
      // dd: aload 1
      // de: dload 2
      // df: dload 4
      // e1: ldc2_w -6248623503897626128
      // e4: lload 6
      // e6: invokedynamic Ç (Ljava/lang/Object;Ljava/lang/Object;DDJJ)V bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // eb: return
      // try (38 -> 41): 42 net/minecraft/class_151
      // try (40 -> 55): 56 net/minecraft/class_151
      // try (60 -> 70): 71 net/minecraft/class_151
      // try (75 -> 80): 81 net/minecraft/class_151
   }

   public PanelHandlerBase<?> getHudManagerPanel() {
      long var1 = b ^ 45686004932923L;
      return c<"Ç">(c<"Ç">(c<"Ç">(c<"r">(7260918567728863394L, var1), 7268387430561034417L, var1), 7268681498798998065L, var1), 7267658604975338149L, var1);
   }

   public void mouseMoved(double var1, double var3) {
      long var5 = b ^ 55619181746033L;
      Setting[] var7 = c<"r">(1335505958220396703L, var5);
      HudHandlerBase var8 = this;
      PanelHandlerBase var10;
      PanelHandlerBase var10000 = var10 = c<"Ç">(var8, 1338118733907346671L, var5);

      label21: {
         label20: {
            try {
               if (var7 == null) {
                  break label20;
               }

               if (var10000 == null) {
                  break label21;
               }
            } catch (class_151 var9) {
               throw c<"r">(var9, 1338910576979173237L, var5);
            }

            var10000 = var10;
         }

         c<"Ç">(var10000, var1, var3, 1335659264569543788L, var5);
      }

      c<"Ç">(var8, var1, var3, 1337941664234993355L, var5);
   }

   public void setDefaultPositions() {
      long var1 = b ^ 123933241919215L;
      Setting[] var3 = c<"r">(4834308215613860097L, var1);
      HudHandlerBase var4 = this;
      PanelHandlerBase var6;
      PanelHandlerBase var10000 = var6 = c<"Ç">(var4, 4832276383593502065L, var1);

      label20: {
         try {
            if (var3 == null) {
               break label20;
            }

            if (var10000 == null) {
               return;
            }
         } catch (class_151 var5) {
            throw c<"r">(var5, 4830821098601123563L, var1);
         }

         var10000 = var6;
      }

      c<"Ç">(var10000, 4832602894171051446L, var1);
   }

   public Color getBackgroundColor(HudElement var1, double var2, double var4) {
      long var6 = b ^ 50794171377333L;
      return c<"Ç">(c<"r">(-6680161703090903275L, var6), -6676516420117101450L, var6);
   }

   public boolean charTyped(char param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/ui/hud/HudHandlerBase.b J
      // 03: ldc2_w 75217533208195
      // 06: lxor
      // 07: lstore 2
      // 08: aload 0
      // 09: astore 5
      // 0b: ldc2_w 250756180651010413
      // 0e: lload 2
      // 0f: invokedynamic r (JJ)[Lorg/rusherhack/core/setting/Setting; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14: aload 5
      // 16: dup
      // 17: iload 1
      // 18: invokespecial org/rusherhack/client/api/ui/ElementHandlerBase.charTyped (C)Z
      // 1b: istore 0
      // 1c: ldc2_w 244185156659500317
      // 1f: lload 2
      // 20: invokedynamic Ç (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/ui/panel/PanelHandlerBase; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25: astore 6
      // 27: astore 4
      // 29: iload 0
      // 2a: aload 4
      // 2c: ifnull 71
      // 2f: ifne 70
      // 32: goto 3f
      // 35: ldc2_w 245079966168927879
      // 38: lload 2
      // 39: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e: athrow
      // 3f: aload 6
      // 41: aload 4
      // 43: ifnull 65
      // 46: goto 53
      // 49: ldc2_w 245079966168927879
      // 4c: lload 2
      // 4d: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52: athrow
      // 53: ifnull 70
      // 56: goto 63
      // 59: ldc2_w 245079966168927879
      // 5c: lload 2
      // 5d: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62: athrow
      // 63: aload 6
      // 65: iload 1
      // 66: ldc2_w 247486353456987414
      // 69: lload 2
      // 6a: invokedynamic Ç (Ljava/lang/Object;CJJ)Z bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: istore 0
      // 70: iload 0
      // 71: ireturn
      // try (19 -> 23): 24 net/minecraft/class_151
      // try (22 -> 31): 32 net/minecraft/class_151
      // try (28 -> 37): 38 net/minecraft/class_151
   }

   public IFontRenderer getFontRenderer() {
      long var1 = b ^ 117119777089639L;
      return c<"Ç">(c<"r">(-5940606166054460799L, var1), -5937464467572944756L, var1);
   }

   public boolean mouseScrolled(double param1, double param3, double param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/ui/hud/HudHandlerBase.b J
      // 03: ldc2_w 90417294462091
      // 06: lxor
      // 07: lstore 7
      // 09: aload 0
      // 0a: astore 10
      // 0c: ldc2_w -3930856075175058587
      // 0f: lload 7
      // 11: invokedynamic r (JJ)[Lorg/rusherhack/core/setting/Setting; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16: aload 10
      // 18: dup
      // 19: dload 1
      // 1a: dload 3
      // 1b: dload 5
      // 1d: ldc2_w -3931923169436771808
      // 20: lload 7
      // 22: invokedynamic Ç (Ljava/lang/Object;DDDJJ)Z bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27: istore 0
      // 28: ldc2_w -3932887911410557163
      // 2b: lload 7
      // 2d: invokedynamic Ç (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/ui/panel/PanelHandlerBase; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: astore 11
      // 34: astore 9
      // 36: iload 0
      // 37: aload 9
      // 39: ifnull 85
      // 3c: ifne 84
      // 3f: goto 4d
      // 42: ldc2_w -3932024291415128945
      // 45: lload 7
      // 47: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: athrow
      // 4d: aload 11
      // 4f: aload 9
      // 51: ifnull 75
      // 54: goto 62
      // 57: ldc2_w -3932024291415128945
      // 5a: lload 7
      // 5c: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61: athrow
      // 62: ifnull 84
      // 65: goto 73
      // 68: ldc2_w -3932024291415128945
      // 6b: lload 7
      // 6d: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72: athrow
      // 73: aload 11
      // 75: dload 1
      // 76: dload 3
      // 77: dload 5
      // 79: ldc2_w -3934590968570309602
      // 7c: lload 7
      // 7e: invokedynamic Ç (Ljava/lang/Object;DDDJJ)Z bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 83: istore 0
      // 84: iload 0
      // 85: ireturn
      // try (23 -> 27): 28 net/minecraft/class_151
      // try (26 -> 35): 36 net/minecraft/class_151
      // try (32 -> 41): 42 net/minecraft/class_151
   }

   public void renderPrimitiveHudElement(HudElement param1, RenderContext param2, double param3, double param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/api/ui/hud/HudHandlerBase.b J
      // 003: ldc2_w 101084324879301
      // 006: lxor
      // 007: lstore 7
      // 009: aload 0
      // 00a: aload 1
      // 00b: astore 0
      // 00c: astore 1
      // 00d: aload 0
      // 00e: dup
      // 00f: ldc2_w -2433590297160300825
      // 012: lload 7
      // 014: invokedynamic Ç (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/IRenderer2D; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 019: astore 10
      // 01b: ldc2_w -2432028975668505264
      // 01e: lload 7
      // 020: invokedynamic Ç (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/font/IFontRenderer; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 025: astore 11
      // 027: ldc2_w -2432855373276761045
      // 02a: lload 7
      // 02c: invokedynamic r (JJ)[Lorg/rusherhack/core/setting/Setting; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 031: aload 1
      // 032: aload 10
      // 034: ldc2_w -2440172494946095130
      // 037: lload 7
      // 039: invokedynamic Ç (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03e: istore 12
      // 040: aload 0
      // 041: dload 3
      // 042: dload 5
      // 044: ldc2_w -2439978408404155447
      // 047: lload 7
      // 049: invokedynamic Ç (Ljava/lang/Object;Ljava/lang/Object;DDJJ)Ljava/awt/Color; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e: astore 13
      // 050: astore 9
      // 052: aload 9
      // 054: ifnull 0ba
      // 057: iload 12
      // 059: ifne 091
      // 05c: goto 06a
      // 05f: ldc2_w -2440760330745310271
      // 062: lload 7
      // 064: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 069: athrow
      // 06a: aload 10
      // 06c: aload 2
      // 06d: ldc2_w -2432992908168597305
      // 070: lload 7
      // 072: invokedynamic Ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_332; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 077: aload 11
      // 079: ldc2_w -2433203787015159724
      // 07c: lload 7
      // 07e: invokedynamic Ç (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 083: goto 091
      // 086: ldc2_w -2440760330745310271
      // 089: lload 7
      // 08b: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 090: athrow
      // 091: aload 11
      // 093: dup
      // 094: aload 0
      // 095: ldc2_w -2438452356516056982
      // 098: lload 7
      // 09a: invokedynamic Ç (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09f: ldc2_w -2433045469030987211
      // 0a2: lload 7
      // 0a4: invokedynamic Ç (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a9: dstore 3
      // 0aa: ldc2_w -2437527414817261217
      // 0ad: lload 7
      // 0af: invokedynamic Ç (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b4: ldc2_w 2.0
      // 0b7: dadd
      // 0b8: dstore 5
      // 0ba: aload 0
      // 0bb: dup
      // 0bc: ldc2_w -2439706792196020732
      // 0bf: lload 7
      // 0c1: invokedynamic Ç (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6: dstore 14
      // 0c8: ldc2_w -2438202439530862813
      // 0cb: lload 7
      // 0cd: invokedynamic Ç (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2: dstore 16
      // 0d4: dload 14
      // 0d6: dload 3
      // 0d7: dcmpl
      // 0d8: aload 9
      // 0da: ifnull 0f6
      // 0dd: ifle 0f1
      // 0e0: goto 0ee
      // 0e3: ldc2_w -2440760330745310271
      // 0e6: lload 7
      // 0e8: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: athrow
      // 0ee: dload 14
      // 0f0: dstore 3
      // 0f1: dload 16
      // 0f3: dload 5
      // 0f5: dcmpl
      // 0f6: aload 9
      // 0f8: ifnull 153
      // 0fb: ifle 115
      // 0fe: goto 10c
      // 101: ldc2_w -2440760330745310271
      // 104: lload 7
      // 106: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10b: athrow
      // 10c: dload 16
      // 10e: dstore 5
      // 110: goto 115
      // 113: astore 14
      // 115: aload 1
      // 116: aload 0
      // 117: aload 2
      // 118: aload 10
      // 11a: dload 3
      // 11b: dload 5
      // 11d: aload 13
      // 11f: ldc2_w -2437793086932347318
      // 122: lload 7
      // 124: invokedynamic Ç (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 129: ldc2_w -2437045378203857212
      // 12c: lload 7
      // 12e: invokedynamic Ç (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;DDIJJ)V bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 133: iload 12
      // 135: aload 11
      // 137: aload 0
      // 138: ldc2_w -2438452356516056982
      // 13b: lload 7
      // 13d: invokedynamic Ç (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 142: dconst_0
      // 143: dup2
      // 144: bipush -1
      // 145: bipush 1
      // 146: dup
      // 147: pop2
      // 148: ldc2_w -2432298671544116897
      // 14b: lload 7
      // 14d: invokedynamic Ç (Ljava/lang/Object;Ljava/lang/Object;DDIJJ)D bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 152: pop2
      // 153: ifne 170
      // 156: aload 10
      // 158: ldc2_w -2432158436220851425
      // 15b: lload 7
      // 15d: invokedynamic Ç (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 162: goto 170
      // 165: ldc2_w -2440760330745310271
      // 168: lload 7
      // 16a: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16f: athrow
      // 170: return
      // try (100 -> 103): 104 java/lang/Throwable
      // try (84 -> 90): 91 java/lang/Throwable
      // try (37 -> 53): 54 java/lang/Throwable
      // try (35 -> 39): 40 java/lang/Throwable
      // try (74 -> 110): 111 java/lang/Throwable
      // try (141 -> 146): 147 java/lang/Throwable
   }

   public boolean mouseClicked(double param1, double param3, int param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/ui/hud/HudHandlerBase.b J
      // 03: ldc2_w 72170495007892
      // 06: lxor
      // 07: lstore 6
      // 09: aload 0
      // 0a: astore 9
      // 0c: ldc2_w -2779327206835276934
      // 0f: lload 6
      // 11: invokedynamic r (JJ)[Lorg/rusherhack/core/setting/Setting; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16: aload 9
      // 18: dup
      // 19: dload 1
      // 1a: dload 3
      // 1b: iload 5
      // 1d: ldc2_w -2778513579373003424
      // 20: lload 6
      // 22: invokedynamic Ç (Ljava/lang/Object;DDIJJ)Z bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27: istore 0
      // 28: ldc2_w -2777453438249595126
      // 2b: lload 6
      // 2d: invokedynamic Ç (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/ui/panel/PanelHandlerBase; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: astore 10
      // 34: astore 8
      // 36: iload 0
      // 37: aload 8
      // 39: ifnull 85
      // 3c: ifne 84
      // 3f: goto 4d
      // 42: ldc2_w -2778238124629781360
      // 45: lload 6
      // 47: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c: athrow
      // 4d: aload 10
      // 4f: aload 8
      // 51: ifnull 75
      // 54: goto 62
      // 57: ldc2_w -2778238124629781360
      // 5a: lload 6
      // 5c: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61: athrow
      // 62: ifnull 84
      // 65: goto 73
      // 68: ldc2_w -2778238124629781360
      // 6b: lload 6
      // 6d: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72: athrow
      // 73: aload 10
      // 75: dload 1
      // 76: dload 3
      // 77: iload 5
      // 79: ldc2_w -2775419954247718009
      // 7c: lload 6
      // 7e: invokedynamic Ç (Ljava/lang/Object;DDIJJ)Z bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 83: istore 0
      // 84: iload 0
      // 85: ireturn
      // try (23 -> 27): 28 net/minecraft/class_151
      // try (26 -> 35): 36 net/minecraft/class_151
      // try (32 -> 41): 42 net/minecraft/class_151
   }

   public boolean isElementHovered(HudElement param1, double param2, double param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/ui/hud/HudHandlerBase.b J
      // 03: ldc2_w 63364481569018
      // 06: lxor
      // 07: lstore 6
      // 09: aload 0
      // 0a: aload 1
      // 0b: astore 0
      // 0c: astore 1
      // 0d: ldc2_w 6125916540964224788
      // 10: lload 6
      // 12: invokedynamic r (JJ)[Lorg/rusherhack/core/setting/Setting; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17: aload 0
      // 18: dup
      // 19: dup2
      // 1a: ldc2_w 6131502816592589346
      // 1d: lload 6
      // 1f: invokedynamic Ç (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24: dstore 9
      // 26: ldc2_w 6132641521405665826
      // 29: lload 6
      // 2b: invokedynamic Ç (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30: dstore 11
      // 32: ldc2_w 6131624867123553186
      // 35: lload 6
      // 37: invokedynamic Ç (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: dstore 13
      // 3e: ldc2_w 6132217780014819610
      // 41: lload 6
      // 43: invokedynamic Ç (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48: dstore 15
      // 4a: astore 8
      // 4c: dload 2
      // 4d: dload 9
      // 4f: dcmpl
      // 50: aload 8
      // 52: ifnull fc
      // 55: iflt f8
      // 58: goto 66
      // 5b: ldc2_w 6133848986163026174
      // 5e: lload 6
      // 60: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65: athrow
      // 66: dload 2
      // 67: dload 9
      // 69: dload 13
      // 6b: dadd
      // 6c: dcmpg
      // 6d: aload 8
      // 6f: ifnull fc
      // 72: goto 80
      // 75: ldc2_w 6133848986163026174
      // 78: lload 6
      // 7a: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f: athrow
      // 80: ifgt f8
      // 83: goto 91
      // 86: ldc2_w 6133848986163026174
      // 89: lload 6
      // 8b: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 90: athrow
      // 91: dload 4
      // 93: dload 11
      // 95: dcmpl
      // 96: aload 8
      // 98: ifnull fc
      // 9b: goto a9
      // 9e: ldc2_w 6133848986163026174
      // a1: lload 6
      // a3: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a8: athrow
      // a9: iflt f8
      // ac: goto ba
      // af: ldc2_w 6133848986163026174
      // b2: lload 6
      // b4: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b9: athrow
      // ba: dload 4
      // bc: dload 11
      // be: dload 15
      // c0: dadd
      // c1: dcmpg
      // c2: aload 8
      // c4: ifnull fc
      // c7: goto d5
      // ca: ldc2_w 6133848986163026174
      // cd: lload 6
      // cf: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d4: athrow
      // d5: ifgt f8
      // d8: goto e6
      // db: ldc2_w 6133848986163026174
      // de: lload 6
      // e0: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e5: athrow
      // e6: bipush 5
      // e7: bipush 2
      // e8: ishr
      // e9: dup
      // ea: dup
      // eb: pop2
      // ec: ireturn
      // ed: ldc2_w 6133848986163026174
      // f0: lload 6
      // f2: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // f7: athrow
      // f8: bipush 0
      // f9: bipush 1
      // fa: dup
      // fb: pop2
      // fc: ireturn
      // try (31 -> 37): 38 net/minecraft/class_151
      // try (36 -> 49): 50 net/minecraft/class_151
      // try (42 -> 55): 56 net/minecraft/class_151
      // try (54 -> 65): 66 net/minecraft/class_151
      // try (60 -> 71): 72 net/minecraft/class_151
      // try (70 -> 83): 84 net/minecraft/class_151
      // try (76 -> 89): 90 net/minecraft/class_151
      // try (88 -> 101): 101 net/minecraft/class_151
   }

   public void initialize() {
      long var1 = b ^ 123147357966352L;
      Setting[] var3 = c<"r">(-3032636677241683970L, var1);
      HudHandlerBase var4 = this;
      PanelHandlerBase var6;
      PanelHandlerBase var10000 = var6 = c<"Ç">(var4, -3030727438607645810L, var1);

      label20: {
         try {
            if (var3 == null) {
               break label20;
            }

            if (var10000 == null) {
               return;
            }
         } catch (class_151 var5) {
            throw c<"r">(var5, -3029367260800116716L, var1);
         }

         var10000 = var6;
      }

      c<"Ç">(var10000, -3030118401379196502L, var1);
   }

   public void renderHudElementBackground(HudElement var1, RenderContext var2, IRenderer2D var3, double var4, double var6, int var8) {
      long var9 = b ^ 111562298368603L;
      HudElement var11 = var1;
      c<"Ç">(var3, 0.0, 0.0, c<"Ç">(var11, 2862693978738827162L, var9), c<"Ç">(var11, 2862034626462441149L, var9), 1.0F, var8, var8, 2863314080350464782L, var9);
   }

   public void renderElements(RenderContext param1, double param2, double param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/api/ui/hud/HudHandlerBase.b J
      // 003: ldc2_w 75861572353201
      // 006: lxor
      // 007: lstore 6
      // 009: ldc2_w 8739479155149935455
      // 00c: lload 6
      // 00e: invokedynamic r (JJ)[Lorg/rusherhack/core/setting/Setting; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: astore 8
      // 015: aload 0
      // 016: astore 10
      // 018: aload 10
      // 01a: dup
      // 01b: dup_x1
      // 01c: ldc2_w 8740987242538394003
      // 01f: lload 6
      // 021: invokedynamic Ç (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/IRenderer2D; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 026: astore 9
      // 028: ldc2_w 8745319580160396605
      // 02b: lload 6
      // 02d: invokedynamic Ç (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/font/IFontRenderer; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 032: astore 0
      // 033: aload 8
      // 035: ifnull 12e
      // 038: ldc2_w 8745470245137444853
      // 03b: lload 6
      // 03d: invokedynamic Ð (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 042: ifne 107
      // 045: goto 053
      // 048: ldc2_w 8742809006463726773
      // 04b: lload 6
      // 04d: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 052: athrow
      // 053: aload 10
      // 055: dup
      // 056: ldc2_w 8745677280285270356
      // 059: lload 6
      // 05b: invokedynamic Ð (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/font/IFontRenderer; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 060: aload 8
      // 062: ifnull 0b1
      // 065: goto 073
      // 068: ldc2_w 8742809006463726773
      // 06b: lload 6
      // 06d: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 072: athrow
      // 073: ifnull 0f9
      // 076: goto 084
      // 079: ldc2_w 8742809006463726773
      // 07c: lload 6
      // 07e: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 083: athrow
      // 084: aload 10
      // 086: aload 8
      // 088: ifnull 0c5
      // 08b: goto 099
      // 08e: ldc2_w 8742809006463726773
      // 091: lload 6
      // 093: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 098: athrow
      // 099: ldc2_w 8745677280285270356
      // 09c: lload 6
      // 09e: invokedynamic Ð (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/font/IFontRenderer; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: goto 0b1
      // 0a6: ldc2_w 8742809006463726773
      // 0a9: lload 6
      // 0ab: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: athrow
      // 0b1: aload 0
      // 0b2: if_acmpeq 0f9
      // 0b5: aload 10
      // 0b7: goto 0c5
      // 0ba: ldc2_w 8742809006463726773
      // 0bd: lload 6
      // 0bf: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: athrow
      // 0c5: ldc2_w 8745534261638470484
      // 0c8: lload 6
      // 0ca: invokedynamic Ç (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cf: aload 8
      // 0d1: ifnull 0fa
      // 0d4: ifne 0f9
      // 0d7: goto 0e5
      // 0da: ldc2_w 8742809006463726773
      // 0dd: lload 6
      // 0df: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e4: athrow
      // 0e5: bipush 3
      // 0e6: bipush 1
      // 0e7: ishr
      // 0e8: dup
      // 0e9: dup
      // 0ea: pop2
      // 0eb: goto 0fd
      // 0ee: ldc2_w 8742809006463726773
      // 0f1: lload 6
      // 0f3: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f8: athrow
      // 0f9: bipush 0
      // 0fa: bipush 1
      // 0fb: dup
      // 0fc: pop2
      // 0fd: ldc2_w 8745470245137444853
      // 100: lload 6
      // 102: invokedynamic ë (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 107: aload 10
      // 109: aload 9
      // 10b: aload 1
      // 10c: aload 10
      // 10e: aload 0
      // 10f: ldc2_w 8745677280285270356
      // 112: lload 6
      // 114: invokedynamic ë (Ljava/lang/Object;Lorg/rusherhack/client/api/render/font/IFontRenderer;JJ)V bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 119: ldc2_w 8739334884683962291
      // 11c: lload 6
      // 11e: invokedynamic Ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_332; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 123: aload 0
      // 124: ldc2_w 8741373752681899808
      // 127: lload 6
      // 129: invokedynamic Ç (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12e: ldc2_w 8741666584014620940
      // 131: lload 6
      // 133: invokedynamic Ç (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 138: ldc2_w 8739754875032408060
      // 13b: lload 6
      // 13d: invokedynamic Ç (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 142: dup
      // 143: astore 0
      // 144: ldc2_w 8745250332288027990
      // 147: lload 6
      // 149: invokedynamic Ç (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14e: ifeq 1bd
      // 151: aload 0
      // 152: ldc2_w 8742471754161406109
      // 155: lload 6
      // 157: invokedynamic Ç (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15c: checkcast org/rusherhack/client/api/feature/hud/HudElement
      // 15f: astore 11
      // 161: aload 8
      // 163: ifnull 1c9
      // 166: aload 10
      // 168: aload 11
      // 16a: aload 8
      // 16c: ifnull 1ab
      // 16f: goto 17d
      // 172: ldc2_w 8742809006463726773
      // 175: lload 6
      // 177: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17c: athrow
      // 17d: ldc2_w 8742247701248372742
      // 180: lload 6
      // 182: invokedynamic Ç (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 187: ifne 1a7
      // 18a: goto 198
      // 18d: ldc2_w 8742809006463726773
      // 190: lload 6
      // 192: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 197: athrow
      // 198: aload 0
      // 199: goto 144
      // 19c: ldc2_w 8742809006463726773
      // 19f: lload 6
      // 1a1: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a6: athrow
      // 1a7: aload 10
      // 1a9: aload 11
      // 1ab: aload 1
      // 1ac: dload 2
      // 1ad: dload 4
      // 1af: ldc2_w 8743845314269501501
      // 1b2: lload 6
      // 1b4: invokedynamic Ç (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;DDJJ)V bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b9: aload 0
      // 1ba: goto 144
      // 1bd: aload 9
      // 1bf: ldc2_w 8740118915461581931
      // 1c2: lload 6
      // 1c4: invokedynamic Ç (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c9: return
      // try (21 -> 27): 28 net/minecraft/class_151
      // try (23 -> 39): 40 net/minecraft/class_151
      // try (32 -> 45): 46 net/minecraft/class_151
      // try (44 -> 53): 54 net/minecraft/class_151
      // try (50 -> 61): 62 net/minecraft/class_151
      // try (66 -> 69): 70 net/minecraft/class_151
      // try (74 -> 80): 81 net/minecraft/class_151
      // try (79 -> 92): 92 net/minecraft/class_151
      // try (136 -> 142): 143 net/minecraft/class_151
      // try (138 -> 151): 152 net/minecraft/class_151
      // try (147 -> 158): 158 net/minecraft/class_151
   }

   public void mouseReleased(double var1, double var3, int var5) {
      long var6 = b ^ 81218807870688L;
      Setting[] var8 = c<"r">(3538088626536045326L, var6);
      HudHandlerBase var9 = this;
      PanelHandlerBase var11;
      PanelHandlerBase var10000 = var11 = c<"Ç">(var9, 3530972388671154046L, var6);

      label21: {
         label20: {
            try {
               if (var8 == null) {
                  break label20;
               }

               if (var10000 == null) {
                  break label21;
               }
            } catch (class_151 var10) {
               throw c<"r">(var10, 3532439869793533156L, var6);
            }

            var10000 = var11;
         }

         c<"Ç">(var10000, var1, var3, var5, 3532664379866586193L, var6);
      }

      c<"Ç">(var9, var1, var3, var5, 3532308694391863308L, var6);
   }

   public boolean shouldRenderPrimitively() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/ui/hud/HudHandlerBase.b J
      // 03: ldc2_w 108698371343159
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -4121079676796326695
      // 0b: lload 1
      // 0c: invokedynamic r (JJ)[Lorg/rusherhack/core/setting/Setting; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: ldc2_w -4116631233258881639
      // 15: lload 1
      // 16: invokedynamic A (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b: aload 3
      // 1c: ifnull 4e
      // 1f: ldc2_w -4119611595938149545
      // 22: lload 1
      // 23: invokedynamic Ð (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28: ifnull 5a
      // 2b: goto 38
      // 2e: ldc2_w -4120067590653048013
      // 31: lload 1
      // 32: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: athrow
      // 38: ldc2_w -4116631233258881639
      // 3b: lload 1
      // 3c: invokedynamic A (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: goto 4e
      // 44: ldc2_w -4120067590653048013
      // 47: lload 1
      // 48: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: athrow
      // 4e: ldc2_w -4121181746069754306
      // 51: lload 1
      // 52: invokedynamic Ð (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: ifnonnull 69
      // 5a: bipush 1
      // 5b: dup
      // 5c: dup
      // 5d: pop2
      // 5e: ireturn
      // 5f: ldc2_w -4120067590653048013
      // 62: lload 1
      // 63: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68: athrow
      // 69: bipush 0
      // 6a: bipush 1
      // 6b: dup
      // 6c: pop2
      // 6d: ireturn
      // try (8 -> 17): 18 net/minecraft/class_151
      // try (13 -> 25): 26 net/minecraft/class_151
      // try (30 -> 39): 39 net/minecraft/class_151
   }

   public List<HudElement> getElements() {
      long var1 = b ^ 55184429397493L;
      return c<"r">(c<"Ç">(c<"r">(-5761422993127623595L, var1), -5758860499451610495L, var1), -5756813152702833665L, var1);
   }

   public boolean consumeElementMouseClick(HudElement param1, double param2, double param4, int param6) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/ui/hud/HudHandlerBase.b J
      // 03: ldc2_w 124072230536658
      // 06: lxor
      // 07: lstore 7
      // 09: ldc2_w 4624046547012463164
      // 0c: lload 7
      // 0e: invokedynamic r (JJ)[Lorg/rusherhack/core/setting/Setting; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 9
      // 15: aload 0
      // 16: aload 1
      // 17: astore 0
      // 18: astore 1
      // 19: aload 0
      // 1a: dload 2
      // 1b: dload 4
      // 1d: ldc2_w 4624562510760553410
      // 20: lload 7
      // 22: invokedynamic Ç (Ljava/lang/Object;DDJJ)Z bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27: aload 9
      // 29: ifnull 81
      // 2c: ifeq 7d
      // 2f: goto 3d
      // 32: ldc2_w 4627314826315763158
      // 35: lload 7
      // 37: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: athrow
      // 3d: aload 1
      // 3e: aload 0
      // 3f: dload 2
      // 40: dload 4
      // 42: iload 6
      // 44: invokespecial org/rusherhack/client/api/ui/ElementHandlerBase.consumeElementMouseClick (Lorg/rusherhack/client/api/ui/ElementBase;DDI)Z
      // 47: aload 9
      // 49: ifnull 81
      // 4c: goto 5a
      // 4f: ldc2_w 4627314826315763158
      // 52: lload 7
      // 54: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: athrow
      // 5a: ifeq 7d
      // 5d: goto 6b
      // 60: ldc2_w 4627314826315763158
      // 63: lload 7
      // 65: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a: athrow
      // 6b: bipush 2
      // 6c: bipush 3
      // 6d: ixor
      // 6e: dup
      // 6f: dup
      // 70: pop2
      // 71: ireturn
      // 72: ldc2_w 4627314826315763158
      // 75: lload 7
      // 77: invokedynamic r (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/ui/hud/HudHandlerBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c: athrow
      // 7d: bipush 0
      // 7e: bipush 1
      // 7f: dup
      // 80: pop2
      // 81: ireturn
      // try (12 -> 21): 22 net/minecraft/class_151
      // try (20 -> 34): 35 net/minecraft/class_151
      // try (26 -> 40): 41 net/minecraft/class_151
      // try (39 -> 52): 52 net/minecraft/class_151
   }

   public void moveElementToTop(HudElement var1) {
      long var2 = b ^ 51168289413363L;
      HudElement var4 = var1;
      c<"Ç">(c<"r">(-2518272052781819565L, var2), var4, -2519417353716307678L, var2);
   }

   public void renderHudElement(HudElement var1, RenderContext var2, double var3, double var5) {
      long var7 = b ^ 86066054609511L;
      HudHandlerBase var10 = this;
      c<"r">(-4639033875561294455L, var7);
      IRenderer2D var16 = c<"Ç">(var1, -4640903143625447611L, var7);
      IFontRenderer var11 = c<"Ç">(var1, -4639368279301278478L, var7);
      RenderContext var10000 = var2;
      boolean var12 = c<"Ç">(var16, -4647484320794718652L, var7);

      try {
         c<"Ç">(var10000, -4646930389981179361L, var7);
         if (!var12) {
            c<"Ç">(var16, c<"Ç">(var2, -4639182062030778011L, var7), var11, -4640515602152562186L, var7);
         }
      } catch (class_151 var15) {
         throw c<"r">(var15, -4646948728977624477L, var7);
      }

      HudHandlerBase var18 = var10;
      int var17 = c<"Ç">(c<"Ç">(var10, var1, var3, var5, -4647326438789684629L, var7), -4645131293050996760L, var7);

      try {
         c<"Ç">(
            var18, var1, var2, var16, c<"Ç">(var1, -4645887219203700826L, var7), c<"Ç">(var1, -4644382857351936383L, var7), var17, -4643222714830770330L, var7
         );
         c<"Ç">(var1, var2, var3, var5, -4638924110444009902L, var7);
         if (!var12) {
            c<"Ç">(var16, -4639506546608551235L, var7);
         }
      } catch (class_151 var14) {
         throw c<"r">(var14, -4646948728977624477L, var7);
      }

      try {
         if (c<"r">(-4639319825313693865L, var7)) {
            c<"r">(new Setting[1], -4646110101213881501L, var7);
         }
      } catch (class_151 var13) {
         throw c<"r">(var13, -4646948728977624477L, var7);
      }
   }

   public static void ɻ(Setting[] var0) {
      Ӥ = var0;
   }

   public static Setting[] ŧ() {
      return Ӥ;
   }

   static {
      long var0 = b ^ 79544727951406L;
      c();
      if (c<"r">(-2461268484945463360L, var0) == null) {
         c<"r">(new Setting[5], -2464395454874994390L, var0);
      }
   }

   private static Throwable a(Throwable var0) {
      return var0;
   }

   private static int m(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (l[var4] != null) {
         return var4;
      }

      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      int var6 = 0;

      var6 = switch ((int)(var0 >>> 42 & 63L)) {
         case 0 -> 22;
         case 1 -> 50;
         case 2 -> 45;
         case 3 -> 55;
         case 4 -> 46;
         case 5 -> 51;
         case 6 -> 19;
         case 7 -> 36;
         case 8 -> 53;
         case 9 -> 54;
         case 10 -> 42;
         case 11 -> 52;
         case 12 -> 57;
         case 13 -> 29;
         case 14 -> 44;
         case 15 -> 60;
         case 16 -> 11;
         case 17 -> 4;
         case 18 -> 25;
         case 19 -> 63;
         case 20 -> 13;
         case 21 -> 24;
         case 22 -> 34;
         case 23 -> 3;
         case 24 -> 59;
         case 25 -> 21;
         case 26 -> 43;
         case 27 -> 48;
         case 28 -> 56;
         case 29 -> 35;
         case 30 -> 5;
         case 31 -> 6;
         case 32 -> 20;
         case 33 -> 2;
         case 34 -> 58;
         case 35 -> 38;
         case 36 -> 28;
         case 37 -> 7;
         case 38 -> 30;
         case 39 -> 18;
         case 40 -> 31;
         case 41 -> 10;
         case 42 -> 33;
         case 43 -> 27;
         case 44 -> 8;
         case 45 -> 41;
         case 46 -> 16;
         case 47 -> 61;
         case 48 -> 17;
         case 49 -> 14;
         case 50 -> 62;
         case 51 -> 1;
         case 52 -> 39;
         case 53 -> 23;
         case 54 -> 49;
         case 55 -> 0;
         case 56 -> 47;
         case 57 -> 40;
         case 58 -> 32;
         case 59 -> 37;
         case 60 -> 12;
         case 61 -> 15;
         case 62 -> 9;
         default -> 26;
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

      l[var4] = new String(var13);
      return var4;
   }

   private static void c() {
      k[0] = "V\u0003\u001e\u0012m{J\u0019\u001cNwoZ\u001aW_sg\\\u001f\r\u0012~~P_\u000bYqj\\\u0003WuMkW\u0015\u001cN~lU\u0014Kx";
      k[1] = "k<1\u0001|iw&3]f}g%xLbua \"\u0001olm`$J`xa<xf\\yj*3]kn6\n";
      k[2] = "\\\u0004`@3<@\u001eb\u001c)(P\u001d)\r- V\u0018s@ 9ZXa\u000b =F\u0004b@)<WXO\u001b%\f_\u0013j\u000b/=";
      k[3] = "\u0018Y\u0003\u0007Y\u000f\u0004C\u0001[C\u001b\u0014@JJG\u0013\u0012E\u0010\u0007J\n\u001e\u0005\u0016LE\u001e\u0012YJOD\u0014\u0003\u0005-oD\u0014\u0003y\u0001GO\u001f\u0005N\u0016";
      k[4] = "\u0019n\u0000Gp\u0007\u0019n\u0017\u001b|\b\u0003%\u0017\u0005|\u001d\u0004TGZ/";
      k[5] = void.class;
      l[5] = "java/lang/Void";
      k[6] = "F\u001631\b\u0010[\u0003k\u0013I\u001dC\u0005";
      k[7] = int.class;
      l[7] = "java/lang/Integer";
      k[8] = "\\#\u0017qhF@9\u0015-rRP:^<vZV?\u0004q{CZ\u007f\u0002:tWV#^\r\u007f]W4\u0002\u001cu]G4\b+";
      k[9] = "b[\b\u0018IW~A\nDSCnBAUWKhG\u001b\u0018ZRd\u0007\u001a_\u0015JxMA~NFEH\u0001RWG\u007fk\u000eE^";
      k[10] = "?v\rzD\u00174y\u001c5>\u0013'x\fz\b\u00170";
      k[11] = ">f3i\u0005)5i\"&x1&n+o";
      k[12] = double.class;
      l[12] = "java/lang/Double";
      k[13] = "'\u0016j'X\b\u000e/v=ZT\u0014;f>\u0011E\u0013(`{LC\b.l;X\b/?q!VH\u001ba";
      k[14] = boolean.class;
      l[14] = "java/lang/Boolean";
      k[15] = "'\r\u0005z(|;\u0017\u0007&2h+\u0014L76`-\u0011\u0016z;y!Q\u0017=tL$\u001a\u000f14}\n\u001e\u00111";
      k[16] = "k]nV\r\u000ewGl\n\u0017\u001agD'\u001b\u0013\u0012aA}V\u001e\u000bm\u0001|\u0011Q\u000beAl\u0014Q+eAl\u00147\u001ajKe\u001d\r9e\\l";
      k[17] = "kiMmJ\u001ewsO1P\ngp\u0004 T\u0002au^mY\u001bm5_*\u0016.h~G&V\u001fLzD'T\u000evYK0]";
      k[18] = "$\"P'\f3&<\u0019D\u0007(99O:\u001en-\u0003Ch\u00057";
      k[19] = "Sd--i*z]17kv`I!4 ggZ'q}a|\\+1i*[M6+gjo\u0013";
      k[20] = "Ovj+8}Slhw\"iCo#f%zE*~`>|Ijj+\u0019mTpdk-";
      k[21] = "!8Dl6K=\"F0,_-!\r!(W+$Wl%N'dq77V+8k#'U\u000f\u001aj";
      k[22] = "\u001b1\u0012\u001dE\r\u0007+\u0010A_\u0019\u0017([P[\u0011\u0011-\u0001\u001dV\b\u001dm\u0006JD\f\u0011.[z\u007f\r\u0010\u000e\u0014]V\u001f\u00111";
      k[23] = "\u0013\fajOx\u000f\u0016c6Ul\u001f\u0015('Qd\u0019\u0010rj\\}\u0015Ps-\u0013y\u0014\u001bk!\u0013D(\u0016c)X@\u001d\u0010g#X\u007f";
      k[24] = "s\t8\f7Lo\u0013:P-X\u007f\u0010qA)Py\u0015+\f$IuU*KkMt\u001e2GkpH\u0013:O ";
      k[25] = char.class;
      l[25] = "java/lang/Character";
      k[26] = "{\u0005\u0002nmUw\r\u0003%$Yw\u0007\u0002/d\u0014{\u0005\u0003,oYlD&-gOl\u000b\r,ovq\u0019\u001b";
      k[27] = "w-8@Mu|\")\u000f*mx>/C\u000f|";
      k[28] = "`\u0000\u0007S)q|\u001a\u0005\u000f3el\u0019N\u001e4vj\\\u0006\u0018:pz\u0000\u0005S\u0012Bj\u0013\u0014\b)aB\u0013\u000e\u001c<a}";
      k[29] = "x9-I,Hd#/\u00156\\t d\u00042Tr%>I?M~e,\u0002?Ib9/I6Hse\u0006\u000e-I_>.\"2Xz.$\u0013";
      k[30] = float.class;
      l[30] = "java/lang/Float";
      k[31] = "C.P\u0018B\\A0\u0019{IG^5O\u0005P\u0001J";
      k[32] = "v\u0001j\u0006\u0003~j\u001bhZ\u0019jz\u0018#K\u001db|\u001dy\u0006\u0010{p]~Q\u0002\u007f|\u001e#n\u001eem\u0000";
      k[33] = "\u007fB\u000e\u001f\u0003*cX\fC\u0019>s[GR\u001d6u^\u001d\u001f\u0010/y\u001e\u001cX_\fsQ\u0005T\u0015\u001a|U\u0004T\u001f+RQ\u001aT";
      k[34] = "='<_`$#/&\u0010\u00028$2";
      k[35] = "\u001cL\f)Ws\u0002D\u0016f0r\u0013_\u001b<\u0016t";
      k[36] = "\b\u000emLoC\u0003\u0001|\u0003\u000eM\b\nxY";
      k[37] = "z9gL3?z9p\u0010?0`rp\u000e?%g\u0003 Sn";
      k[38] = "}!^]5\u001c}!I\u00019\u0013gjI\u001f9\u0006`\u001b\u001dGn";
      k[39] = "\u00065AZ\u0000/\u00065V\u0006\f \u001c~V\u0018\f5\u001b\u000f\u0003GU";
      k[40] = "\u0019)\u0013~\bB\u00053\u0011\"\u0012V\u00150Z3\u0016^\u00135\u0000~\u001bG\u001fu3<\u0015U\u00177\u0007";
      k[41] = "\u0013\u0014\u0007%\u0018 \u0018\u001fYTL4\ttQ2O4\u000fCFT\u001a0\u000b^R>Ma\u0004V<";
      k[42] = ",U\u0014(mf4G\u0006'\u0004x+X8!jj;@\b\u0014cx'X\u0015+bxF\u001f\u0014*te!\u001c\u000f<v\u0003";
      k[43] = "g\u001b\u00072'\u000f:\u000b\u00074^\r%4[43\u00163\u0018<z\"V,\u001fPz\"S>t\f6d\u001e5\u0018\f6a\f^EN;'\\gHS51l";
      k[44] = "pjMD$\u00062uMO@@#qCH:b4vJD<[0zoX,w*zJH&FN.@\u001e8C-sP\u001e>:p.^L?\u0003un\u0017\u001a@\n2-]N,\n2(O%pFteDIpFqw/\u001e \\>qH\u001d;J<\u0017";
      k[45] = "B7G;(iT;A3E}B(x>)WF2Q,(h/:\b={*V0^9*\u0012";
      k[46] = "9G@\u0016+\u00157\u0001\u0002\u000eH\u00031\u0005z\u0013$\";\u001fF4%\n0\u0014@\u00032lfG^\u0014!\u0012cGB\rH";
      k[47] = "#D\reZ\u0006t\u0015\u0002m4\u0006wB\u0012s4Wp\u0017\u0015)P\\vB\u0015\u0015\u000eR~W\u001ak\u000bRbNs.T\njK\u0014-O\u001ch-";
      k[48] = "s@$\rNbv\u0000m[147\u0010-\u0004P06yn\u000e\u000b=q\u001de\b^=M";
      k[49] = "a\u0004\u0012C\b0d\u0004\u000eZa!6F-E\u001b/=U)X\r2;:F\u0000\u0011$>\u0003\u0019\u0004\u00196[\n\n\u0003\u0013%7\n\n\u0006\u0001N";
      k[50] = "FT^\u001cZI\u0004K^\u0017>ĚxE[\u0003@\u0017\u0015\u0010X\u001dEu";
      k[51] = "\u000b\u000b#d\u0007\bO\u0001 g?\u0004\u0013W~yhSL\n%\u0015E\u0005\u0012H`(O\u001aN\u0004";
      k[52] = "\b\r\u001c<j[\u0010\u001f\u000e3\u0003[\u0005\u0001\u00075FY\u001c\u0011\u0010X3BX\u000e\u001743B]\u001c|h\u007f\u0004\u0010\u0017\u0010h\u007f\u0001\u0002|G8eN\u0004\u001bD#sLb";
      k[53] = "S \u0012\\av\u000e0\u0012Z\u0018o\u0007)EIb\u0015TvXMg,Q6\u0011\u001b\u0018%\u0016u[Ot%\u0016pI$(iP=BH(iU/)\u001fxs\u001a)N\u001cce\u0018O";
      k[54] = "y\u0003\u0016m4Eu\fGoSOc\b\u0001|/Iee\u001c{6Nv\u001aEp5N\u001f";
      k[55] = "$_DH\u001d\u001f2SB@p\u000b$@gP\u001d\u0001$yRV\u0019\u000b$F;_K\u001b8\u0004[IJ\rw<";
      k[56] = "AEOOk.YW]@\u00021FRCFxK\u0015\r^B}r\u0010M\u0017\u0014\u0002{W\u000e]@n{W\u000bO+27\u0011FDG27\u0014T/\u0010b-[RH\u0013y;Y4";
      k[57] = "\u000e\u0019:\u00006u\u0006Nz\u0007Nǽc\u00199\u001f7)Z\u0014$\u0011!\u0019XH-\u001e(~[S;\u001cN";
      k[58] = "\u00180U\\-IZ/UWI\u0014]\u0000SP,\u0018@1wZ7\u0018\\ [=p\u001a\u001d5N^-\n\u001d37\r5OT&[\r5JFM\u0007As\u0007M!\u0007Av\u0015&|EL0E\u001fqXB&u";
      k[59] = "~R\u000e,\u00071{R\u00125n#>\u0005\u0015\r\u00125%\n\u0005V^v4\u0006\u000fo\u0001r<\u0014jf\u0012u6\u0007\u0006f\u0012p$lZ*T=/\u0000Z*Q/DQ\u00050\u0010~zPUn\u0014Ot\u0010P$\u0005#t\u0010U6n";
      k[60] = "\u0002>\u000fK\u0005\u0000\bh\u000b\u001a=\u001c\u000bp\u001c)Z%\u000bvqLRB\u0014w\u0012\u0011BB\u0012\u000eJ\u0015[\t\niI\u000eM\u000bl";
      k[61] = "\u0004\u0004:\u000e3xSU5\u0006]\u007f[\u0001DE=tM\u000b#F&bOm";
      k[62] = "\u000br-U\u001fW\u0003%mRgԺfr.J\u001e\u000b_\u007f3D\b;";
      k[63] = "S#\u0000\n\u0007+\u000e3\u0000\f~'\u00070u\u0015\u001840!]\u001e\u00132\u00076;H@,\u0010%EM@0\tL";
      k[64] = "\u001cEf\u001a\u001dn\u0004Wt\u0015t`\u0011R}\u0003\u0011f3S{\u0005\u0019Q\u001bPk\u0017\u000ffv\u0004zD\u0006`\u001a\u0004zA\u0014\u000bFH<\f\u001fgFH9\u001et6\u0019RxOJ7I\f|~Ok\u0010D`\u0019Lp\u0006F\u0006";
      k[65] = "+iLl \u000f=hZ#\u0018\u0000).\u007fpv\u000696OAx\u0002!?3r`R?n\u0002\u007f\u007f\u000e6R";
      k[66] = "\u007f%q\b.:ze8^Q{&gma=?.bx\\ o.-\u0000";
      k[67] = "Y\u0010\u00047`V\u001b\u000f\u0004<\u0004\u0003gRX=~\u000e\u0015S\bnejXS\r,`\u0018Y\u0003^7\u0004";
      k[68] = "Gdk]3a\u001atk[Jm\u0013w\u000bN#f\u0013\u000b`Ypp\u0015g`Yub~";
      k[69] = "\u0010\u00179Wx<\b\u0005+X\u00112\u001d\u0000\"Nt4?\u0001$H|\u0002\u0011\u001c>WuYJ\u001acAz5J\u001afS\u0011i\u0006\\+X}i\u0006Y93!%@\u00142_!%E\u0006Y\u0002c(\u0003V`\u000f~&\u0015f";
      k[70] = "0aKB\u001aY=~\u0017K&\u00072e6DJ(6\u007f\u001a]K\u0012_'\u000b[G\fce\u0014[Lh";
      k[71] = "\rV\u001a<O\n\u0015D\b3&\u0004\u0000A\u0001%C\u0002\"@\u0007#K$\u0003F\u0011;&_\u001b\u001d\b3J_\u001b\u0018\u001aX\u0016\u0013]U\u00114\u0016\u0013XGzeI\t\u0019\u0016Dd\u0019W\u001d'K*W\u0016W\u001eF7Y\u0000g";
      k[72] = "17f\t\u001a.,gfFbh6bm\u001abw063\u0007\u0010im7iw\u0006~`1y\u0005\u0018#ak\t\u0012_rdl8\u0010\u0007p!\u000b";
      k[73] = "Jq ,.\u0000\bn 'JW\u0013j90/Q9h/('Z\bI%01Q?h#&)<Mcy53_\u0010sy3J\f\b60&&\f\b3\"Mz@N~)!z@KlBp%Z\n=|qu\u0004\u000e\fs?;ED5~\"5St";
      k[74] = "q^\u001d%7&&\u000f\u0012-Y-3}\u001e4= )Q\fUh>9NSle#7Xc";
      k[75] = "KdhZ\u0012\u0019\u001c5gR|\u001f\bdip\u0011\u0018\u000edpE\u0018\u001er=j\u0010\u000e\u0018\u001e=j\u0015\u001csBq,X\u0017\u001fBq)J|C\u000e7dA\u0010C\u000e2v*L\u000fH\u007f}FL\u000fMm\u0016N\u0011NH}dPLO\u0012\r+E\u001a\rC3*\u0015D\tr0yL\u0002BL1)\u0012\u0006sImpZ\u001a\u0014JvfX|";
      k[76] = ";L\u0018\fkqyS\u0018\u0007\u000f\"hM0\u0004d.jK\u001d\u0010i!NV\u001e\nuM<^A\u0015v.aNA\u0013\u000f}y\u000b\b\u0006c}y\u000e\u001am?1?C\u0011\u0001?1:QzQfutJ\u001d\u001d6<g1";
      k[77] = "\u0000k-\u0011KE\u001d;-^3\u0004\u0016>$\u0014W\u0011\u0010:B\u000b^EV'0\u0015\u0003D\fW&\u0002\u000eB\u001c%8_\u000f\u0018l2\u007f\u000e\n\u001f]0'\fOx";
      k[78] = "&o\u001eg\u000fJ;?\u001e(w\u000f7(\u0011\\\u001e\u000b02\u0001\u0019\u001bK%-\t$\u0006\u001b%bq";
      k[79] = "1 i\r(^)2{\u0002A^<,r\u0004\u001bV?<`\u0012,W[auS3P7auV!;k-3\u001b*Wk-6\tA\u000647wX\u007f\u0007disiz[=!o\u000ey@+#\t";
      k[80] = "\u0006W=\\B\u0014P\u000fx^?\u001c\u0002O\u001b@S\u000f\u000f3t]\u0005\u0001\u0004_t]\u0000\u0013o";
      k[81] = "xp[Z\u00020\u007fmN\u0003{8wp|P\u0012+gv_F{5 rC\u0003\u0014l$5\u000e=";
      k[82] = "y-S\u001c@\u001b$=S\u001a9\u0017->3\u0018P\u0002<\u0013hTEB2)\u0004TEG B";
      k[83] = "\u0001I\u001dPT\u0014CV\u001d[0GRH2U]MRR\u0003J0NYY\u0007V[BV\b\u00051";
      k[84] = "Rr{\u001c~[\r.o\u0001D\u000eYo[\u000e-\u0005Y\u007f@\b%\u000eTo\u0000U8[FxlU8^T\u0013";
      k[85] = "\u000eMI\u0018ly\u0016_[\u0017\u0005w\u0003ZR\u0001`q![T\u0007hY\u0003BD|5`^NB\u00105`[\\)Ly&\u0016WELy#\u0004<\u0012\u001ccl\u0002[\u0011\u0007und";
      k[86] = "::xpz8'jx?\u0002}1~Rg~\u007f7v\u0017b>j(~*\u007fnjg\u0006";
      k[87] = "Yg^'wn\u001bx^,\u0013=\nf|;\u007f\u0017\u000e|U)~(?sZ+wR\r!Rx,)\u0007p\u0000&\u0013";
      k[88] = "nmCw;vnvF#\nm`p\u001ddv\u00176k\u001cnlp5p\nl\n";
      k[89] = "{?)&>b?5*%\u0006ncct;Q9=4,W\u007fd~ap.k99h";
      k[90] = "\u0015A\f[C\u0013\rS\u001eT*\n\u001e[\u000f?\u0011\u0016\u0019@\nX\u0012\r\u000fBl";
      k[91] = "\"\u000f5\u0015b^:\u001d'\u001a\u000bZ333\u0018a_%\u0012U\u0018oB5\u00032N7\u00077~d\u0003zBxGi\u001etTH";
      k[92] = "u\u0019C`&Z,\u0012@`OC\u007f\u0007Z\u00007E*\u001a]mvFh\f&";
      k[93] = " _I\u000b)^8M[\u0004@X'_u\u001e8V&.\u0014\u0000&E{\u0010\u0015PxAJ\u0013F\t>\nt\u0012\u0016W:;wAO\u0011q\u0005v\u0011\u0011\u0015@\n8_P_y\u0007%QFo";
      k[94] = "F\"72&C^0%=OGJ2+7&BM!:VtFJ#11w]\\!W";
      k[95] = "YK9\u001eCc\u001bT9\u0015'ȬgZ<\u0001Y=\n\u000f?\u001f\\_\\V=\u000fA8_M+\r'";
      k[96] = "\u0016:)h\u0010y\u001cl-9(o\u0015v\u001d?Cc\u0017p0+Nl3m31R\u0000Dco'Sg\b3&4(";
      k[97] = "\u0014I ?2IIY 9KE@Z@;\"PQv\u001bw7\u0010_Mww7\u0015M&";
      k[98] = "\u00025_F=!_%_@D-V&(_?:_3\u0015x-'VZT\u00074(^c\u000b\u0003<:;";
      k[99] = "\u0007M0.t4X\u0011$3Na\fP\u0010<'j\f@\u00146\"r\u0001,{+t|\n@{+qna";
      k[100] = "7\u001cXj4\bn\u0017[j]\u00179\t{g-\u000bPCO{$GiNRu2w";
      k[101] = ",\u0003d`\u001664\u0011vo\u007f8&\u001b~X\u000e++\u001e\u0004d\u0007#z\rx{Oh/r5v\u000e*vK8k\u0000<F";
      k[102] = "mcHR!\u001a;;\rP\\\u0012i{qB=\u0012d{1\u001f Gvl]\u001f Bd\u0007";
      k[103] = "lY;S[|.F;X?/?X\u0017UY<\bI?^R:?^Y\b\u0001$(M'\r\u000181$";
      k[104] = "ky\u0018Bbn)f\u0018I\u0006)5c\u0007Gj\b8b\u0016N|\n/e\u001fBz3+i\u001eR\u0006c'u\u0003\u0013?n:{\u0015#";
      k[105] = "\u0019b\u0019\u0004\u001eB[}\u0019\u000fz\u0005Gx\u0006\u0001\u0016$Jd\u001c\u001f\u0006:Fd\u0007\u001ezOUn\u0002UCBH`\u0014";
      k[106] = "}\u007fK\fJ2?`K\u0007.êC8\u0017\tTg==\u0017\u0015M";
      k[107] = "+M5@=03_'OT0&A.I\u001f1 W6I8Uq@oV?9q@jDTe=\u0006'O8e=\u00035$i:'Bd\u001ahjyFU\u0015&$8\fl\u0018;*.<";
      k[108] = "u\u0016Q}\u0002D7\tQvf\u0002&\r_q\u001c5/\u0006Vq\u0000\u00040k\r%\u0017\u00114R\be^GK[O&\u0014\u0013'[O#\u0006x{\u0017\tn\r\u0014{\u0017\f|fC+\rCz\u0001@0\u001bA\u001c";
      k[109] = "!dK\u0017&Pm4\u0002\u0004]Xpq))\u00177 b\u0015\u0018l\t!2K\u001c]";
      k[110] = "\u000bEO\b'\u000fQME\u0011K\b\r\rF2%c\bOI\u0004u\fQK\u000eIK\u0002Z\rJ\u0019'XR\u0007Su";
      k[111] = "i7NLB$q%\\C+$d;UEp*y!JLF-\u0003vR\u0012Y*ovR\u0017KA3:\u0014Z@-3:\u0011H+q\u007f|\\CGq\u007fyN(\u001a3r?\u001e\u0011\u0017.|).";
      k[112] = "Nvx/`w\fix$\u00041\u001dmv#~\u0006\u0014f\u007f#b7p2uu|2\u0013oeuzKN2k'{rKr\"q\u0004{\f1h%h{\f4zN47Jyq\"47Ok\u001aud-\u0000m}v\u007f;\u0002\u000b";
      k[113] = "\u001e(u0wA\u001b(i)\u001ePIj_-xCd{p%~C$&mplTH&mu~?";
      k[114] = "P\f\u0019s;R\u0017\u0015\u0013a]WAv\u001b dC\u0012\u0014_*g@";
      k[115] = "qV\u0002W\u0012\u001fgZ\u0004_\u007f\n{S\u0001T\u007f\u0001\"O\u0005L\u0006\u000fd\r\u001d/";
      k[116] = "n8n{Ny,'np* 7;aWN(5(jfv\"\f\"t\u001a\u0013*k=uyN:k;\f!J# #k\"Q5\"E";
      k[117] = ")h@v7\tkw@}SOzsNz)ujyos>Pzs^\u0017jZ,m[t7J,k\")jD~j\u001b,*\r(\u0015\u0012kiG|y\u0012klU\u0017%^-!^{%^(35,uDg5R/nReS";
      k[118] = "q=rQ}P3\"rZ\u0019\u0016\"&|]c,2,]Tt\t\"&lzp\u0007,/jWd\n#@)_\"\u00146#tO\"\u0012O~)Ap\u0013v{i\b&lv)n@w\u0006!xaH\u0019\\3zb[u\\3\u007fp0)\u0010u2{\\)\u0010p \u0010\rv\n1q.\f&T5@+P\u007f\u001c)'(Ki\u001eO";
   }

   private static Class n(long var0, long var2) {
      Class var5 = null;
      int var4 = m(var0, var2);
      Object var6 = k[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(l[var4]);
            k[var4] = var5;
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
      }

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

   private static Field o(long var0, long var2) {
      int var4 = m(var0, var2);
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      }

      String var6 = l[var4];
      int var7 = var6.indexOf(8);
      Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
      int var9 = var6.indexOf(8, ++var7);
      String var10 = var6.substring(var7, var9);
      Class var11 = n(Long.parseLong(var6.substring(++var9), 36), 0L);
      Class var12 = var8;

      while (true) {
         Field var13 = g(var12, var10, var11);
         if (var13 != null) {
            k[var4] = var13;
            return var13;
         }

         Class[] var14 = var12.getInterfaces();
         if (var14 != null) {
            for (int var15 = 0; var15 < var14.length; var15++) {
               var13 = h(var14[var15], var10, var11);
               if (var13 != null) {
                  k[var4] = var13;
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
            var12 = n(2586989976730984L, 0L);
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
      }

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

   private static Method p(long var0, long var2) {
      int var4 = m(var0, var2);
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      }

      String var6 = l[var4];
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
            k[var4] = var26;
            return var26;
         }

         if (var23.getName().equals("java.lang.Object")) {
            break;
         }

         if ((var23 = var23.getSuperclass()) == null) {
            var23 = n(2586989976730984L, 0L);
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
                  k[var4] = var19;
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
            var23 = n(2586989976730984L, 0L);
         }
      }
   }

   private static MethodHandle d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      int var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 208 && var8 != 235 && var8 != 65 && var8 != 211) {
            var11 = p(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 199) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 114) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 208) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 235) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 65) {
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

   private static Object d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = d(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/api/ui/hud/HudHandlerBase" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
