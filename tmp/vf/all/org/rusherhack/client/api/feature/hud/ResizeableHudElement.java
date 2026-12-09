package org.rusherhack.client.api.feature.hud;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.client.impl.render.C_1DE792;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public abstract class ResizeableHudElement extends HudElement {
   private double љ;
   private boolean Î;
   private double ă;
   public final NumberSetting<Double> scale;
   private double պ;
   private static final long c = C_D10D50.a(-7240178898483248459L, 1807576047986650758L, MethodHandles.lookup().lookupClass()).a(239451225441706L);
   private static final String[] f;
   private static final String[] g;
   private static final Map m = new HashMap(13);
   private static final Object[] t = new Object[51];
   private static final String[] u = new String[51];

   public ResizeableHudElement(String var1) {
      long var2 = c ^ 72499395142513L;
      int var10001 = 5 >> 2;
      int var10010 = 5 >> 3;
      super(var1);
      boolean var10012 = true;
      long var10011 = 6772447872293663746L;
      this.Î = (boolean)var10010;
      long var10009 = 6771775888295963363L;
      this.ă = 1.0;
      long var10007 = 6772907670324738534L;
      this.պ = 0.0;
      long var10005 = 6772649064483006502L;
      this.љ = 0.0;
      short var11 = 28286;
      long var10006 = 471025161652037315L ^ var2;
      var10006 = 6771946233708980608L;
      String var12 = "Scale";
      short var17 = 5127;
      var10007 = 6933771387195759803L ^ var2;
      var10007 = 6768971981233092537L;
      String var18 = C_1DE792.Ǥ("<enc:5091456c>");
      long var10008 = 6769815910011845342L;
      Double var21 = 1.0;
      var10009 = 6769815910011845342L;
      Double var22 = 0.25;
      long var24 = 6769815910011845342L;
      NumberSetting var10003 = new NumberSetting<>(var12, var18, var21, var22, 4.0);
      long var10004 = 6772411708552832452L;
      var10003 = var10003.clampMin();
      var10005 = 6772613746665708626L;
      this.scale = var10003.incremental(0.01);
      boolean var8 = true;
      Setting[] var6 = new Setting[var10001];
      boolean var9 = true;
      int var10 = 3 ^ 3;
      boolean var14 = true;
      var10005 = 6773194773785280436L;
      var6[var10] = this.scale;
      e<"M">(this, var6, 6773071691660528415L, var2);
   }

   @Override
   public double getScale() {
      long var1 = c ^ 6503672396939L;
      double var10000 = super.getScale();
      long var10002 = -4466026185836175282L;
      var10002 = -4464815950225803005L;
      Double var10001 = this.scale.getValue();
      var10002 = -4466422268983258401L;
      return var10000 * var10001;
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
      // 00: getstatic org/rusherhack/client/api/feature/hud/ResizeableHudElement.c J
      // 03: ldc2_w 128425504024550
      // 06: lxor
      // 07: lstore 6
      // 09: ldc2_w -2780991648565699375
      // 0c: lload 6
      // 0e: pop2
      // 0f: pop2
      // 10: invokestatic org/rusherhack/client/api/feature/hud/HudElement.ŗ ()[I
      // 13: astore 8
      // 15: aload 0
      // 16: iload 5
      // 18: istore 0
      // 19: astore 5
      // 1b: iload 0
      // 1c: aload 8
      // 1e: ifnonnull fa
      // 21: ifne f2
      // 24: goto 35
      // 27: ldc2_w -2780743140853069767
      // 2a: lload 6
      // 2c: pop2
      // 2d: pop2
      // 2e: checkcast net/minecraft/class_151
      // 31: invokestatic org/rusherhack/client/api/feature/hud/ResizeableHudElement.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 34: athrow
      // 35: aload 5
      // 37: dload 1
      // 38: dload 3
      // 39: ldc2_w -2781531342123217337
      // 3c: lload 6
      // 3e: pop2
      // 3f: pop2
      // 40: invokevirtual org/rusherhack/client/api/feature/hud/ResizeableHudElement.isHoveredOverIndicator (DD)Z
      // 43: aload 8
      // 45: ifnonnull fa
      // 48: goto 59
      // 4b: ldc2_w -2780743140853069767
      // 4e: lload 6
      // 50: pop2
      // 51: pop2
      // 52: checkcast net/minecraft/class_151
      // 55: invokestatic org/rusherhack/client/api/feature/hud/ResizeableHudElement.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 58: athrow
      // 59: ifeq f2
      // 5c: goto 6d
      // 5f: ldc2_w -2780743140853069767
      // 62: lload 6
      // 64: pop2
      // 65: pop2
      // 66: checkcast net/minecraft/class_151
      // 69: invokestatic org/rusherhack/client/api/feature/hud/ResizeableHudElement.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6c: athrow
      // 6d: aload 5
      // 6f: dup
      // 70: ldc2_w -2780957377975977181
      // 73: lload 6
      // 75: pop2
      // 76: pop2
      // 77: getfield org/rusherhack/client/api/feature/hud/ResizeableHudElement.scale Lorg/rusherhack/core/setting/NumberSetting;
      // 7a: ldc2_w -2781895622430301586
      // 7d: lload 6
      // 7f: pop2
      // 80: pop2
      // 81: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 84: checkcast java/lang/Double
      // 87: ldc2_w -2780579439249798734
      // 8a: lload 6
      // 8c: pop2
      // 8d: pop2
      // 8e: invokevirtual java/lang/Double.doubleValue ()D
      // 91: ldc2_w -2779535194144493964
      // 94: lload 6
      // 96: pop2
      // 97: pop2
      // 98: putfield org/rusherhack/client/api/feature/hud/ResizeableHudElement.ă D
      // 9b: bipush 3
      // 9c: bipush 5
      // 9d: iand
      // 9e: dup
      // 9f: aload 5
      // a1: dup_x1
      // a2: dload 3
      // a3: dload 1
      // a4: aload 5
      // a6: dup_x2
      // a7: ldc2_w -2781319124429678771
      // aa: lload 6
      // ac: pop2
      // ad: pop2
      // ae: invokevirtual org/rusherhack/client/api/feature/hud/HudElement.getStartX ()D
      // b1: dsub
      // b2: ldc2_w -2780684039751402127
      // b5: lload 6
      // b7: pop2
      // b8: pop2
      // b9: putfield org/rusherhack/client/api/feature/hud/ResizeableHudElement.պ D
      // bc: aload 5
      // be: ldc2_w -2780212183279441294
      // c1: lload 6
      // c3: pop2
      // c4: pop2
      // c5: invokevirtual org/rusherhack/client/api/feature/hud/HudElement.getStartY ()D
      // c8: dsub
      // c9: ldc2_w -2780272047650394959
      // cc: lload 6
      // ce: pop2
      // cf: pop2
      // d0: putfield org/rusherhack/client/api/feature/hud/ResizeableHudElement.љ D
      // d3: bipush 1
      // d4: dup
      // d5: pop2
      // d6: ldc2_w -2779947714621443947
      // d9: lload 6
      // db: pop2
      // dc: pop2
      // dd: putfield org/rusherhack/client/api/feature/hud/ResizeableHudElement.Î Z
      // e0: bipush 1
      // e1: dup
      // e2: pop2
      // e3: ireturn
      // e4: ldc2_w -2780743140853069767
      // e7: lload 6
      // e9: pop2
      // ea: pop2
      // eb: checkcast net/minecraft/class_151
      // ee: invokestatic org/rusherhack/client/api/feature/hud/ResizeableHudElement.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // f1: athrow
      // f2: aload 5
      // f4: dload 1
      // f5: dload 3
      // f6: iload 0
      // f7: invokespecial org/rusherhack/client/api/feature/hud/HudElement.mouseClicked (DDI)Z
      // fa: ireturn
   }

   @Override
   public void render(RenderContext param1, double param2, double param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/feature/hud/ResizeableHudElement.c J
      // 03: ldc2_w 85391770015700
      // 06: lxor
      // 07: lstore 6
      // 09: ldc2_w -6244848154119000861
      // 0c: lload 6
      // 0e: pop2
      // 0f: pop2
      // 10: invokestatic org/rusherhack/client/api/feature/hud/HudElement.ŗ ()[I
      // 13: astore 8
      // 15: aload 0
      // 16: aload 1
      // 17: astore 0
      // 18: astore 1
      // 19: aload 1
      // 1a: aload 8
      // 1c: ifnonnull d3
      // 1f: ldc2_w -6243523757597698396
      // 22: lload 6
      // 24: pop2
      // 25: pop2
      // 26: invokevirtual org/rusherhack/client/api/feature/hud/ResizeableHudElement.isResizing ()Z
      // 29: ifeq d2
      // 2c: goto 3d
      // 2f: ldc2_w -6243420939274733557
      // 32: lload 6
      // 34: pop2
      // 35: pop2
      // 36: checkcast net/minecraft/class_151
      // 39: invokestatic org/rusherhack/client/api/feature/hud/ResizeableHudElement.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3c: athrow
      // 3d: aload 1
      // 3e: aload 8
      // 40: ifnonnull d3
      // 43: goto 54
      // 46: ldc2_w -6243420939274733557
      // 49: lload 6
      // 4b: pop2
      // 4c: pop2
      // 4d: checkcast net/minecraft/class_151
      // 50: invokestatic org/rusherhack/client/api/feature/hud/ResizeableHudElement.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 53: athrow
      // 54: ldc2_w -6245169704629573523
      // 57: lload 6
      // 59: pop2
      // 5a: pop2
      // 5b: invokevirtual org/rusherhack/client/api/feature/hud/HudElement.getAlignment ()Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment;
      // 5e: ldc2_w -6244893083405237849
      // 61: lload 6
      // 63: pop2
      // 64: pop2
      // 65: getstatic org/rusherhack/client/api/feature/hud/HudElement$Alignment.TOP_LEFT Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment;
      // 68: ldc2_w -6244591942527674423
      // 6b: lload 6
      // 6d: pop2
      // 6e: pop2
      // 6f: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 72: ifne d2
      // 75: goto 86
      // 78: ldc2_w -6243420939274733557
      // 7b: lload 6
      // 7d: pop2
      // 7e: pop2
      // 7f: checkcast net/minecraft/class_151
      // 82: invokestatic org/rusherhack/client/api/feature/hud/ResizeableHudElement.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 85: athrow
      // 86: aload 1
      // 87: dup
      // 88: dup_x1
      // 89: ldc2_w -6245169704629573523
      // 8c: lload 6
      // 8e: pop2
      // 8f: pop2
      // 90: invokevirtual org/rusherhack/client/api/feature/hud/HudElement.getAlignment ()Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment;
      // 93: ldc2_w -6244893083405237849
      // 96: lload 6
      // 98: pop2
      // 99: pop2
      // 9a: getstatic org/rusherhack/client/api/feature/hud/HudElement$Alignment.TOP_LEFT Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment;
      // 9d: ldc2_w -6243561377890205862
      // a0: lload 6
      // a2: pop2
      // a3: pop2
      // a4: checkcast org/rusherhack/client/api/feature/hud/HudElement$Alignment
      // a7: checkcast org/rusherhack/client/api/feature/hud/HudElement$Alignment
      // aa: invokevirtual org/rusherhack/client/api/feature/hud/HudElement.correctPosition (Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment;Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment;)V
      // ad: ldc2_w -6244893083405237849
      // b0: lload 6
      // b2: pop2
      // b3: pop2
      // b4: getstatic org/rusherhack/client/api/feature/hud/HudElement$Alignment.TOP_LEFT Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment;
      // b7: ldc2_w -6242169847044591770
      // ba: lload 6
      // bc: pop2
      // bd: pop2
      // be: putfield org/rusherhack/client/api/feature/hud/HudElement.alignment Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment;
      // c1: goto d2
      // c4: ldc2_w -6243420939274733557
      // c7: lload 6
      // c9: pop2
      // ca: pop2
      // cb: checkcast net/minecraft/class_151
      // ce: invokestatic org/rusherhack/client/api/feature/hud/ResizeableHudElement.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // d1: athrow
      // d2: aload 1
      // d3: aload 0
      // d4: dload 2
      // d5: dload 4
      // d7: invokespecial org/rusherhack/client/api/feature/hud/HudElement.render (Lorg/rusherhack/client/api/render/RenderContext;DD)V
      // da: return
   }

   @Override
   public void mouseMoved(double var1, double var3) {
      long var5 = c ^ 8775652731907L;
      long var10000 = 1333802034428385076L;
      int[] var7 = HudElement.ŗ();

      label21: {
         label20: {
            try {
               var15 = this;
               if (var7 != null) {
                  break label21;
               }

               long var19 = 1337243076060625776L;
               if (!this.Î) {
                  break label20;
               }
            } catch (class_151 var12) {
               long var10001 = 1336904911106638812L;
               throw a(var12);
            }

            long var10002 = 1334111985670528168L;
            double var16 = var1 - this.getStartX();
            var10002 = 1336572585565042324L;
            double var8 = var16 - this.պ;
            var10002 = 1337499311248744855L;
            double var17 = var3 - this.getStartY();
            var10002 = 1337303539117746004L;
            double var10 = var17 - this.љ;
            var10002 = 1337447899093744103L;
            double var18 = var8 / this.getWidth();
            long var10003 = 1337130237328288092L;
            double var20 = var10 / this.getHeight();
            var10002 = 1333692344922427465L;
            var8 = Math.min(var18, var20);
            var10002 = 1335431921814463889L;
            var20 = this.ă + var8;
            var10003 = 1333971054371845550L;
            var8 = Math.max(var20, 0.25);
            long var22 = 1336864070163804358L;
            boolean var31 = true;
            int var32 = 2 ^ 3;
            int var29 = 2 ^ 3;
            long var10004 = 1337191954428733015L;
            this.scale.setValue(var8, (boolean)var29, (boolean)var32);
         }

         var15 = this;
      }

      var15.mouseMoved(var1, var3);
   }

   public boolean isHoveredOverIndicator(double param1, double param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/api/feature/hud/ResizeableHudElement.c J
      // 003: ldc2_w 103072466875308
      // 006: lxor
      // 007: lstore 5
      // 009: ldc2_w -3662051399784216421
      // 00c: lload 5
      // 00e: pop2
      // 00f: pop2
      // 010: invokestatic org/rusherhack/client/api/feature/hud/HudElement.ŗ ()[I
      // 013: aload 0
      // 014: ldc2_w -3662291207044447481
      // 017: lload 5
      // 019: pop2
      // 01a: pop2
      // 01b: invokevirtual org/rusherhack/client/api/feature/hud/HudElement.getStartX ()D
      // 01e: aload 0
      // 01f: dup_x2
      // 020: ldc2_w -3664916900024769877
      // 023: lload 5
      // 025: pop2
      // 026: pop2
      // 027: invokevirtual org/rusherhack/client/api/ui/ScaledElementBase.getScaledWidth ()D
      // 02a: dadd
      // 02b: ldc2_w 6.0
      // 02e: dsub
      // 02f: dstore 8
      // 031: ldc2_w -3665759892123124168
      // 034: lload 5
      // 036: pop2
      // 037: pop2
      // 038: invokevirtual org/rusherhack/client/api/feature/hud/HudElement.getStartY ()D
      // 03b: aload 0
      // 03c: ldc2_w -3661885788538293309
      // 03f: lload 5
      // 041: pop2
      // 042: pop2
      // 043: invokevirtual org/rusherhack/client/api/ui/ScaledElementBase.getScaledHeight ()D
      // 046: dadd
      // 047: ldc2_w 6.0
      // 04a: dsub
      // 04b: dstore 10
      // 04d: astore 7
      // 04f: dload 1
      // 050: dload 8
      // 052: dcmpl
      // 053: aload 7
      // 055: ifnonnull 117
      // 058: iflt 113
      // 05b: goto 06c
      // 05e: ldc2_w -3665092631130317709
      // 061: lload 5
      // 063: pop2
      // 064: pop2
      // 065: checkcast net/minecraft/class_151
      // 068: invokestatic org/rusherhack/client/api/feature/hud/ResizeableHudElement.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 06b: athrow
      // 06c: dload 1
      // 06d: dload 8
      // 06f: ldc2_w 6.0
      // 072: dadd
      // 073: dcmpg
      // 074: aload 7
      // 076: ifnonnull 117
      // 079: goto 08a
      // 07c: ldc2_w -3665092631130317709
      // 07f: lload 5
      // 081: pop2
      // 082: pop2
      // 083: checkcast net/minecraft/class_151
      // 086: invokestatic org/rusherhack/client/api/feature/hud/ResizeableHudElement.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 089: athrow
      // 08a: ifgt 113
      // 08d: goto 09e
      // 090: ldc2_w -3665092631130317709
      // 093: lload 5
      // 095: pop2
      // 096: pop2
      // 097: checkcast net/minecraft/class_151
      // 09a: invokestatic org/rusherhack/client/api/feature/hud/ResizeableHudElement.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 09d: athrow
      // 09e: dload 3
      // 09f: dload 10
      // 0a1: dcmpl
      // 0a2: aload 7
      // 0a4: ifnonnull 117
      // 0a7: goto 0b8
      // 0aa: ldc2_w -3665092631130317709
      // 0ad: lload 5
      // 0af: pop2
      // 0b0: pop2
      // 0b1: checkcast net/minecraft/class_151
      // 0b4: invokestatic org/rusherhack/client/api/feature/hud/ResizeableHudElement.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b7: athrow
      // 0b8: iflt 113
      // 0bb: goto 0cc
      // 0be: ldc2_w -3665092631130317709
      // 0c1: lload 5
      // 0c3: pop2
      // 0c4: pop2
      // 0c5: checkcast net/minecraft/class_151
      // 0c8: invokestatic org/rusherhack/client/api/feature/hud/ResizeableHudElement.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0cb: athrow
      // 0cc: dload 3
      // 0cd: dload 10
      // 0cf: ldc2_w 6.0
      // 0d2: dadd
      // 0d3: dcmpg
      // 0d4: aload 7
      // 0d6: ifnonnull 117
      // 0d9: goto 0ea
      // 0dc: ldc2_w -3665092631130317709
      // 0df: lload 5
      // 0e1: pop2
      // 0e2: pop2
      // 0e3: checkcast net/minecraft/class_151
      // 0e6: invokestatic org/rusherhack/client/api/feature/hud/ResizeableHudElement.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e9: athrow
      // 0ea: ifgt 113
      // 0ed: goto 0fe
      // 0f0: ldc2_w -3665092631130317709
      // 0f3: lload 5
      // 0f5: pop2
      // 0f6: pop2
      // 0f7: checkcast net/minecraft/class_151
      // 0fa: invokestatic org/rusherhack/client/api/feature/hud/ResizeableHudElement.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0fd: athrow
      // 0fe: bipush 3
      // 0ff: bipush 1
      // 100: ishr
      // 101: dup
      // 102: dup
      // 103: pop2
      // 104: ireturn
      // 105: ldc2_w -3665092631130317709
      // 108: lload 5
      // 10a: pop2
      // 10b: pop2
      // 10c: checkcast net/minecraft/class_151
      // 10f: invokestatic org/rusherhack/client/api/feature/hud/ResizeableHudElement.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 112: athrow
      // 113: bipush 0
      // 114: bipush 1
      // 115: dup
      // 116: pop2
      // 117: ireturn
   }

   @Override
   public boolean shouldUpdateAlignment() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/feature/hud/ResizeableHudElement.c J
      // 03: ldc2_w 75136608259471
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -5544249660199291208
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/api/feature/hud/HudElement.ŗ ()[I
      // 11: astore 3
      // 12: aload 0
      // 13: invokespecial org/rusherhack/client/api/feature/hud/HudElement.shouldUpdateAlignment ()Z
      // 16: aload 3
      // 17: ifnonnull 76
      // 1a: ifeq 72
      // 1d: goto 2d
      // 20: ldc2_w -5547906684027067824
      // 23: lload 1
      // 24: pop2
      // 25: pop2
      // 26: checkcast net/minecraft/class_151
      // 29: invokestatic org/rusherhack/client/api/feature/hud/ResizeableHudElement.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2c: athrow
      // 2d: aload 0
      // 2e: ldc2_w -5548006175906509569
      // 31: lload 1
      // 32: pop2
      // 33: pop2
      // 34: invokevirtual org/rusherhack/client/api/feature/hud/ResizeableHudElement.isResizing ()Z
      // 37: aload 3
      // 38: ifnonnull 76
      // 3b: goto 4b
      // 3e: ldc2_w -5547906684027067824
      // 41: lload 1
      // 42: pop2
      // 43: pop2
      // 44: checkcast net/minecraft/class_151
      // 47: invokestatic org/rusherhack/client/api/feature/hud/ResizeableHudElement.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4a: athrow
      // 4b: ifne 72
      // 4e: goto 5e
      // 51: ldc2_w -5547906684027067824
      // 54: lload 1
      // 55: pop2
      // 56: pop2
      // 57: checkcast net/minecraft/class_151
      // 5a: invokestatic org/rusherhack/client/api/feature/hud/ResizeableHudElement.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5d: athrow
      // 5e: bipush 4
      // 5f: bipush 5
      // 60: ixor
      // 61: dup
      // 62: dup
      // 63: pop2
      // 64: ireturn
      // 65: ldc2_w -5547906684027067824
      // 68: lload 1
      // 69: pop2
      // 6a: pop2
      // 6b: checkcast net/minecraft/class_151
      // 6e: invokestatic org/rusherhack/client/api/feature/hud/ResizeableHudElement.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 71: athrow
      // 72: bipush 0
      // 73: bipush 1
      // 74: dup
      // 75: pop2
      // 76: ireturn
   }

   public boolean isResizing() {
      long var1 = c ^ 107026761262249L;
      long var10001 = -2727859957716323366L;
      return this.Î;
   }

   @Override
   public void mouseReleased(double param1, double param3, int param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/feature/hud/ResizeableHudElement.c J
      // 03: ldc2_w 137099081338770
      // 06: lxor
      // 07: lstore 6
      // 09: ldc2_w 3536423749386450085
      // 0c: lload 6
      // 0e: pop2
      // 0f: pop2
      // 10: invokestatic org/rusherhack/client/api/feature/hud/HudElement.ŗ ()[I
      // 13: astore 8
      // 15: aload 0
      // 16: iload 5
      // 18: istore 0
      // 19: astore 5
      // 1b: aload 5
      // 1d: aload 8
      // 1f: ifnonnull 7a
      // 22: ldc2_w 3539737180019792097
      // 25: lload 6
      // 27: pop2
      // 28: pop2
      // 29: getfield org/rusherhack/client/api/feature/hud/ResizeableHudElement.Î Z
      // 2c: ifeq 78
      // 2f: goto 40
      // 32: ldc2_w 3538941610779713613
      // 35: lload 6
      // 37: pop2
      // 38: pop2
      // 39: checkcast net/minecraft/class_151
      // 3c: invokestatic org/rusherhack/client/api/feature/hud/ResizeableHudElement.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3f: athrow
      // 40: iload 0
      // 41: ifne 78
      // 44: goto 55
      // 47: ldc2_w 3538941610779713613
      // 4a: lload 6
      // 4c: pop2
      // 4d: pop2
      // 4e: checkcast net/minecraft/class_151
      // 51: invokestatic org/rusherhack/client/api/feature/hud/ResizeableHudElement.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 54: athrow
      // 55: aload 5
      // 57: bipush 2
      // 58: bipush 5
      // 59: iand
      // 5a: bipush 1
      // 5b: dup
      // 5c: pop2
      // 5d: ldc2_w 3539737180019792097
      // 60: lload 6
      // 62: pop2
      // 63: pop2
      // 64: putfield org/rusherhack/client/api/feature/hud/ResizeableHudElement.Î Z
      // 67: goto 78
      // 6a: ldc2_w 3538941610779713613
      // 6d: lload 6
      // 6f: pop2
      // 70: pop2
      // 71: checkcast net/minecraft/class_151
      // 74: invokestatic org/rusherhack/client/api/feature/hud/ResizeableHudElement.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 77: athrow
      // 78: aload 5
      // 7a: dload 1
      // 7b: dload 3
      // 7c: iload 0
      // 7d: invokespecial org/rusherhack/client/api/feature/hud/HudElement.mouseReleased (DDI)V
      // 80: return
   }

   static {
      k();
      long var0 = c ^ 112055452299244L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[2];
      int var7 = 0;
      String var6 = ":\u008aµ\u0084sòìQ¢\u0092#jòàØ¥8\u0081\u0083\u001e¥¶~Mx¡Ü\u009ad<Y\u0085Ã\u0094Àá+¤\u0087\u008d\u0093\u0090\\ºÊÌ\u0091f¨\u000fU?±}PðE\u000b\u0098>s0\u008fÚ4ë\u0015\u0017×#\f:Ü";
      int var8 = ":\u008aµ\u0084sòìQ¢\u0092#jòàØ¥8\u0081\u0083\u001e¥¶~Mx¡Ü\u009ad<Y\u0085Ã\u0094Àá+¤\u0087\u008d\u0093\u0090\\ºÊÌ\u0091f¨\u000fU?±}PðE\u000b\u0098>s0\u008fÚ4ë\u0015\u0017×#\f:Ü"
         .length();
      char var5 = 16;
      int var4 = -1;

      while (true) {
         byte[] var10 = var2.doFinal(var6.substring(++var4, var4 + var5).getBytes("ISO-8859-1"));
         String var13 = d(var10).intern();
         byte var10001 = -1;
         var9[var7++] = var13;
         if ((var4 += var5) >= var8) {
            f = var9;
            g = new String[2];
            return;
         }

         var5 = var6.charAt(var4);
      }
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static String d(byte[] var0) {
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

   private static String b(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 21835;
      if (g[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])m.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               m.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/api/feature/hud/ResizeableHudElement", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = f[var5].getBytes("ISO-8859-1");
         g[var5] = d(((Cipher)var4[0]).doFinal(var9));
      }

      return g[var5];
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = b(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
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
         throw new RuntimeException("org/rusherhack/client/api/feature/hud/ResizeableHudElement" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int O(long var0, long var2) {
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
               case 0 -> 36;
               case 1 -> 7;
               case 2 -> 45;
               case 3 -> 16;
               case 4 -> 47;
               case 5 -> 46;
               case 6 -> 2;
               case 7 -> 49;
               case 8 -> 42;
               case 9 -> 54;
               case 10 -> 48;
               case 11 -> 63;
               case 12 -> 40;
               case 13 -> 60;
               case 14 -> 52;
               case 15 -> 14;
               case 16 -> 43;
               case 17 -> 53;
               case 18 -> 28;
               case 19 -> 17;
               case 20 -> 4;
               case 21 -> 12;
               case 22 -> 29;
               case 23 -> 51;
               case 24 -> 22;
               case 25 -> 38;
               case 26 -> 18;
               case 27 -> 44;
               case 28 -> 39;
               case 29 -> 32;
               case 30 -> 13;
               case 31 -> 19;
               case 32 -> 27;
               case 33 -> 31;
               case 34 -> 0;
               case 35 -> 33;
               case 36 -> 10;
               case 37 -> 1;
               case 38 -> 55;
               case 39 -> 34;
               case 40 -> 6;
               case 41 -> 37;
               case 42 -> 58;
               case 43 -> 25;
               case 44 -> 35;
               case 45 -> 56;
               case 46 -> 50;
               case 47 -> 41;
               case 48 -> 20;
               case 49 -> 15;
               case 50 -> 11;
               case 51 -> 23;
               case 52 -> 61;
               case 53 -> 62;
               case 54 -> 59;
               case 55 -> 30;
               case 56 -> 57;
               case 57 -> 5;
               case 58 -> 8;
               case 59 -> 9;
               case 60 -> 3;
               case 61 -> 26;
               case 62 -> 21;
               default -> 24;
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

   private static void k() {
      t[0] = "\u001e-x/u\u0005\u00027zso\u0011\u001241bk\u0019\u00141k/f\u0000\u0018qjh)#\u0012>sdc5\u001d:rdi\u00043>ld";
      t[1] = double.class;
      u[1] = "java/lang/Double";
      t[2] = "e.JJM[y4H\u0016WOi7\u0003\u0007SGo2YJ^^crK\u0001^Z\u007f.HJW[nre\u0011[kf9@\u0001QZ";
      t[3] = "^\t";
      t[4] = "\fp$dS$\u0010j&8I0\u0000im)M8\u0006l7d@!\n,%/@%\u0016p&dI$\u0007,\u0011/R8\u0019g\"(M4+w'\u000fM4\u000eg->";
      t[5] = ",\u0000Bw\u0014E,\u0000U+\u0018J6KU5\u0018_1:\u0007lH";
      t[6] = boolean.class;
      u[6] = "java/lang/Boolean";
      t[7] = "+Av\u0017\f\u00017[tK\u0016\u0015'X?Z\u0012\u001d!]e\u0017\u001f\u0004-\u001dw\\\u001f\u00001At\u0017\u0016\u0001 \u001dYL\u001a1(V|\\\u0010\u0000`r}P\u0019\u001a)V\u007fM";
      t[8] = "`J\u0006XU[kE\u0017\u00174U`N\u0013M";
      t[9] = void.class;
      u[9] = "java/lang/Void";
      t[10] = "\u007f\u001al\u0014K\u0013c\u0000nHQ\u0007s\u0003%YV\u0014uFx_M\u0012y\u0006l\u0014j\u0003d\u001cbT^";
      t[11] = ":AUOP]1ND\u0000:^%BOK";
      t[12] = "lId7\u0012\u000epSfk\b\u001a`P-z\u000f\tf\u0015p|\u0014\u000fjUd7.\u000enYfk3\u001ewOjw\u0007";
      t[13] = "\u0006\u0010%.ZG\r\u001f4a9J\u0018\u0019";
      t[14] = "US\u0003\u0001N-II\u0001]T9YJJLP1_O\u0010\u0001](S\u000f\u0011F\u0012\u001dVD\tJR,x@\u0017J";
      t[15] = "\bq[5Il\u0014kYiSx\u0004h\u0012xWp\u0002mH5Rt\u0017o\u0012i^w\u0003fN5Ԛ";
      t[16] = "0\u0017O[\rM;\u0018^\u0014pU(\u001fW]";
      t[17] = "& 9;\nN::;g\u0010Z*9pv\u0017I,|8p\u0019O< ;;1},3*`\n^\n=0s\u0011\\< ?w\u0014^";
      t[18] = "_\\\"1b-ve>+`qlq.(+`kb(mvfpd$-b-Wu97lmc+";
      t[19] = "qR\u001a5^]mH\u0018iDI}KSx@A{N\t5MXw\u000e\u001b~M\\kR\u00185OGsM\u001cuH\u0006\u007fR\u001a5|D\u007fY\u0018i~MxE\u000f~BK{";
      t[20] = "&DN0;Fy\f\u0004\r&I4m_d-I$vYl&D46\raxV1\u000eRgpYH";
      t[21] = "\u0018\u0016#M\u0014I\u0011E`E+\u000bALeGl\u001b(\u0011t\u001bY\f\u0010Nr\u0013Vu\u0018\u0016#M\u0014I\u0011E`E+";
      t[22] = "[d\u0017\u0012!\u0012\u000f&\u0007\nC\r\u001f!\u0013\u001c8`[%\u001a\u001bs\n\u0004d\u0002\tC\\\u000f#\b\u00032\f\u0006g\u001cx";
      t[23] = "Mo-/W\u0011\u0010di;i\u001d\u001f|\t\"\r\u000f\u001f\u0000j2\t\u0011Bj5s\u0011\u0003r";
      t[24] = "+n@0)\u0013srC2PM{h8m<\u0019hw\u00002:\u0011g\u000e\u00018aZc6^>iU\u001a7Te\"Q\"hRm-(";
      t[25] = "I\u0018>]!XN\u001e?\u0016Kǚ \u0011}\u000e9\u000fP\u0003z\nu6JE*\u0015rFXB.YK";
      t[26] = "\u0016>\u001d}\u0005dO \u001c%zŀ/u\u0003m\u001c\"M~\u000ft\u0016\u001f";
      t[27] = "\u001b#k+yLOa{3\u001bbaCQ\u0005Vpz\u001b;yvTDio;fL";
      t[28] = "1\u0002Q\u00076\u0010i\u001eR\u0005ONi\u0012)Z#\u001ar\u001b\u0011\u0005%\u0012}b\u0010\u000f~YyZO\tvV\u0000[ER=R8\u0004CZ2+";
      t[29] = "\t\t-\u0005zMH\u0011%\u001f\u000b\u0012I /\u0011f\t_\f\u000f\u0011f\ts\u0006$\u000e`\u001aN\u00072o2\u001f\u0003\u00121Wm\u0019\u000b\u001dHVgB@\u0019p\taJO`t\u0006t\u0001I\u0011$\u000f0\u00152";
      t[30] = "WQp%\n~\u000eOq}uj\u0003\\Z;\u001c\u007f\u0012p\u0001~\u00194\u001cY9!\u001f<\u0013 ";
      t[31] = "wQ\u0016T\u0000@.O\u0017\f\u007fT#\\.R\u001eT(E\nP\u0003;s\u0018\n\\\u001dI'Z\u001aD\u007f";
      t[32] = "OmE\t\\)F>\u0006\u0001cy\u0018.\u0014\n\u000eK\u00167\u0003\u0003c,\u0013b\f\u0017[s\u0015j\u0003n";
      t[33] = "'\u001e0-jmf\u000687\u001bԡ\u001cN9vi*$\u0011?~f";
      t[34] = "\u001cI\u0010V5v\u000eI\u0010F\f2\u001bY\u001cCp%\fm\u0010Dp)\u0010Y\u00068g/\u000b]\u0012Tk#\u0010\u0006}\u0006ex\u0014\\\u0004Sv(L6";
      t[35] = "~\u001b(G&\u0017!Sbz;\u0018l29\u00130\u0018|63\u0016(\u0015\u0010P>K&\f(\u000f8C)u";
      t[36] = "v12F\n)//3\u001eu9(:9I\u001e.\u0017'8E\t3(&C\u0019M?%\"1M\u000f/=@~\u001c\u00188-2*^\b O~*\u0014\u001786+9DOR";
      t[37] = "'*\u000f3J\u0007f2\u0007);Bw*\u000e4;\tp{\u0006'J\ty?\u0007";
      t[38] = "DBO\nax\u0005ZG\u0010\u0010/\u007f\u0010PP!wF\u0016\u0013\r)FDQ\u001aQ!\u007fB\u0012GY\u0010";
      t[39] = "$&L3\u001cke>D)m4d\u0015D\"\f'~)FYQ<`=R(\u00015$))";
      t[40] = "\u00108\ro\u001fR\u00101InaHD=P{$BFT\u0005oYO^%\u0005f\u001dN ";
      t[41] = "\u0005\u000b<WxD\b\u001e;\u0014DJY\u0007\u0005\u0005%JT\u0007EQ(\u0014F\u0002}\u000e.\u001cI{";
      t[42] = "\u0014\u001ac]De\u0014\u0013'\\:oI\n\u0005X^iIvb]\u000bf]N=[\u0003i$J2NHoU\u001a;\n\\\u0014\u0018\u001f$CAeH\u0016`W:*MF9[C\u007f^\u0016a1";
      t[43] = "=\u007f\u001a#7Y|g\u00129F¡\u0006*\u001664\u001cwz\u001fr ";
      t[44] = "\u0016\u0011{\u0001$tW\ts\u001bUЛ-ArZ'3\u0015\u001etR(";
      t[45] = "<^QO&\b<W\u0015NX\u0018jY\u0013N=\u0014jN\u0000GX@`\u0003\u001bZ`\u001ff\u000b\u0014#h\u00154^\u0017Rh\u001cp_i";
      t[46] = "\u0007S|qd4\nF{2X:[_Z/4)V#<\"i'O\u001bc$a(6";
      t[47] = "[.OQ\u0014c\u00020N\tkw\u000f#eO\u0002b\u001e\u000e>\n\u0007)\u0010&\u0006U\u0001!\u001f_";
      t[48] = "*D[X\u0015xsZZ\u0000jjwTE\\\u000fnuI*\u0007RnyWXS\u0010~a";
      t[49] = "d^N (N%FF:YŻ_\u000eG{+\tgQAs$";
      t[50] = "\u0015%C>G#\u0017+\u001c|7iy/\u001e+E|\t=\u0019/\tE\u0013{I0\u000e5\u0001|M|7";
   }

   private static Class P(long var0, long var2) {
      Class var5 = null;
      int var4 = O(var0, var2);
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

   private static Field u(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field v(Class var0, String var1, Class var2) {
      Field var3 = u(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = v(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field Q(long var0, long var2) {
      int var4 = O(var0, var2);
      Object var5 = t[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = u[var4];
         int var7 = var6.indexOf(8);
         Class var8 = P(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = P(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = u(var12, var10, var11);
            if (var13 != null) {
               t[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = v(var14[var15], var10, var11);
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
               var12 = P(582524870464870L, 0L);
            }
         }
      }
   }

   private static Method u(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method v(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = u(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = v(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method R(long var0, long var2) {
      int var4 = O(var0, var2);
      Object var5 = t[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = u[var4];
         int var7 = var6.indexOf(8);
         Class var8 = P(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = P(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = u(var23, var10, var15, var13, var14);
            if (var26 != null) {
               t[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = P(582524870464870L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = v(var27[var18], var10, var15, var13, var14);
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
               var23 = P(582524870464870L, 0L);
            }
         }
      }
   }

   private static MethodHandle k(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 197 && var8 != 222 && var8 != 's' && var8 != 234) {
            var11 = R(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'M') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'K') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = Q(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 197) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 222) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 's') {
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

   private static Object k(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = k(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("k".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/api/feature/hud/ResizeableHudElement" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
