package org.rusherhack.client.impl;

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
import org.rusherhack.client.api.ui.panel.PanelBase;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.feature.IFeatureConfigurable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public abstract class C_D22D0D extends C_CB2D30 {
   private final IFeature Ӎ;
   private static int ʬ;
   private static final long h = C_D10D50.a(3713968355883768702L, 725590100513427263L, MethodHandles.lookup().lookupClass()).a(55285015780994L);
   private static final Object[] N = new Object[46];
   private static final String[] O = new String[46];

   @Override
   public boolean mouseClicked(double param1, double param3, int param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_D22D0D.h J
      // 03: ldc2_w 139055520454290
      // 06: lxor
      // 07: lstore 6
      // 09: ldc2_w -2780728798885643409
      // 0c: lload 6
      // 0e: pop2
      // 0f: pop2
      // 10: invokestatic org/rusherhack/client/impl/C_254901.ʲ ()I
      // 13: istore 8
      // 15: aload 0
      // 16: astore 9
      // 18: aload 9
      // 1a: dload 1
      // 1b: dload 3
      // 1c: ldc2_w -2781283574092141338
      // 1f: lload 6
      // 21: pop2
      // 22: pop2
      // 23: invokevirtual org/rusherhack/client/impl/C_007646.ͷ (DD)Z
      // 26: iload 8
      // 28: ifne c3
      // 2b: ifeq ba
      // 2e: goto 3f
      // 31: ldc2_w -2781150706883493944
      // 34: lload 6
      // 36: pop2
      // 37: pop2
      // 38: checkcast net/minecraft/class_151
      // 3b: invokestatic org/rusherhack/client/impl/C_D22D0D.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3e: athrow
      // 3f: iload 5
      // 41: iload 8
      // 43: ifne c3
      // 46: goto 57
      // 49: ldc2_w -2781150706883493944
      // 4c: lload 6
      // 4e: pop2
      // 4f: pop2
      // 50: checkcast net/minecraft/class_151
      // 53: invokestatic org/rusherhack/client/impl/C_D22D0D.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 56: athrow
      // 57: ifne ba
      // 5a: goto 6b
      // 5d: ldc2_w -2781150706883493944
      // 60: lload 6
      // 62: pop2
      // 63: pop2
      // 64: checkcast net/minecraft/class_151
      // 67: invokestatic org/rusherhack/client/impl/C_D22D0D.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6a: athrow
      // 6b: aload 9
      // 6d: ldc2_w -2780381063752808916
      // 70: lload 6
      // 72: pop2
      // 73: pop2
      // 74: invokevirtual org/rusherhack/client/impl/C_D22D0D.Y ()Lorg/rusherhack/core/feature/IFeature;
      // 77: dup
      // 78: astore 0
      // 79: instanceof org/rusherhack/core/interfaces/IToggleable
      // 7c: iload 8
      // 7e: ifne c3
      // 81: ifeq ba
      // 84: goto 95
      // 87: ldc2_w -2781150706883493944
      // 8a: lload 6
      // 8c: pop2
      // 8d: pop2
      // 8e: checkcast net/minecraft/class_151
      // 91: invokestatic org/rusherhack/client/impl/C_D22D0D.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 94: athrow
      // 95: aload 0
      // 96: checkcast org/rusherhack/core/interfaces/IToggleable
      // 99: ldc2_w -2780613610848967936
      // 9c: lload 6
      // 9e: pop2
      // 9f: pop2
      // a0: invokeinterface org/rusherhack/core/interfaces/IToggleable.toggle ()V 1
      // a5: bipush 3
      // a6: bipush 5
      // a7: iand
      // a8: dup
      // a9: dup
      // aa: pop2
      // ab: ireturn
      // ac: ldc2_w -2781150706883493944
      // af: lload 6
      // b1: pop2
      // b2: pop2
      // b3: checkcast net/minecraft/class_151
      // b6: invokestatic org/rusherhack/client/impl/C_D22D0D.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // b9: athrow
      // ba: aload 9
      // bc: dload 1
      // bd: dload 3
      // be: iload 5
      // c0: invokespecial org/rusherhack/client/impl/C_CB2D30.mouseClicked (DDI)Z
      // c3: ireturn
   }

   @Override
   public boolean ф() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_D22D0D.h J
      // 03: ldc2_w 62919863614214
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -796351179675235946
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_254901.Ȁ ()I
      // 11: istore 3
      // 12: aload 0
      // 13: astore 4
      // 15: aload 4
      // 17: ldc2_w -792651234934229903
      // 1a: lload 1
      // 1b: pop2
      // 1c: pop2
      // 1d: getfield org/rusherhack/client/impl/C_D22D0D.Ӎ Lorg/rusherhack/core/feature/IFeature;
      // 20: dup
      // 21: astore 0
      // 22: instanceof org/rusherhack/core/interfaces/IToggleable
      // 25: iload 3
      // 26: ifeq 5d
      // 29: ifeq 59
      // 2c: goto 3c
      // 2f: ldc2_w -796264761232076196
      // 32: lload 1
      // 33: pop2
      // 34: pop2
      // 35: checkcast net/minecraft/class_151
      // 38: invokestatic org/rusherhack/client/impl/C_D22D0D.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3b: athrow
      // 3c: aload 0
      // 3d: checkcast org/rusherhack/core/interfaces/IToggleable
      // 40: ldc2_w -793519879992679495
      // 43: lload 1
      // 44: pop2
      // 45: pop2
      // 46: invokeinterface org/rusherhack/core/interfaces/IToggleable.isToggled ()Z 1
      // 4b: ireturn
      // 4c: ldc2_w -796264761232076196
      // 4f: lload 1
      // 50: pop2
      // 51: pop2
      // 52: checkcast net/minecraft/class_151
      // 55: invokestatic org/rusherhack/client/impl/C_D22D0D.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 58: athrow
      // 59: bipush 1
      // 5a: dup
      // 5b: dup
      // 5c: pop2
      // 5d: ireturn
   }

   public C_D22D0D(PanelBase<?> var1, C_007646 var2, IFeature var3) {
      long var4 = h ^ 97383576581660L;
      long var10000 = 8783984145448786913L;
      int var6 = C_254901.ʲ();
      IFeature var12 = var3;
      super(var1, var2);
      this.Ӎ = var3;
      if (var6 == 0) {
         try {
            if (!(var12 instanceof IFeatureConfigurable)) {
               return;
            }

            var12 = var3;
         } catch (class_151 var7) {
            long var10001 = 8784685328468959046L;
            throw b(var7);
         }
      }

      IFeatureConfigurable var9 = (IFeatureConfigurable)var12;
      long var10002 = 8783841538227768481L;
      List var13 = var9.getSettings();
      var10002 = 8784218247453196550L;
      this.ы(var13);
   }

   @Override
   public boolean isVisible() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_D22D0D.h J
      // 03: ldc2_w 104379662242069
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -2386436089900391547
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_254901.Ȁ ()I
      // 11: istore 3
      // 12: aload 0
      // 13: astore 4
      // 15: aload 4
      // 17: ldc2_w -2383380356027490718
      // 1a: lload 1
      // 1b: pop2
      // 1c: pop2
      // 1d: getfield org/rusherhack/client/impl/C_D22D0D.Ӎ Lorg/rusherhack/core/feature/IFeature;
      // 20: dup
      // 21: astore 0
      // 22: instanceof org/rusherhack/core/interfaces/IHideable
      // 25: iload 3
      // 26: ifeq 86
      // 29: ifeq 72
      // 2c: goto 3c
      // 2f: ldc2_w -2386768454520145841
      // 32: lload 1
      // 33: pop2
      // 34: pop2
      // 35: checkcast net/minecraft/class_151
      // 38: invokestatic org/rusherhack/client/impl/C_D22D0D.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3b: athrow
      // 3c: aload 0
      // 3d: checkcast org/rusherhack/core/interfaces/IHideable
      // 40: ldc2_w -2386563834881263386
      // 43: lload 1
      // 44: pop2
      // 45: pop2
      // 46: invokeinterface org/rusherhack/core/interfaces/IHideable.isHidden ()Z 1
      // 4b: iload 3
      // 4c: ifeq 8b
      // 4f: goto 5f
      // 52: ldc2_w -2386768454520145841
      // 55: lload 1
      // 56: pop2
      // 57: pop2
      // 58: checkcast net/minecraft/class_151
      // 5b: invokestatic org/rusherhack/client/impl/C_D22D0D.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5e: athrow
      // 5f: ifne 87
      // 62: goto 72
      // 65: ldc2_w -2386768454520145841
      // 68: lload 1
      // 69: pop2
      // 6a: pop2
      // 6b: checkcast net/minecraft/class_151
      // 6e: invokestatic org/rusherhack/client/impl/C_D22D0D.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 71: athrow
      // 72: bipush 1
      // 73: dup
      // 74: dup
      // 75: pop2
      // 76: goto 86
      // 79: ldc2_w -2386768454520145841
      // 7c: lload 1
      // 7d: pop2
      // 7e: pop2
      // 7f: checkcast net/minecraft/class_151
      // 82: invokestatic org/rusherhack/client/impl/C_D22D0D.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 85: athrow
      // 86: ireturn
      // 87: bipush 0
      // 88: bipush 1
      // 89: dup
      // 8a: pop2
      // 8b: ireturn
   }

   public C_D22D0D(PanelBase<?> var1, IFeature var2) {
      this(var1, null, var2);
   }

   public IFeature Y() {
      long var1 = h ^ 50391394259638L;
      long var10001 = -2499503240219894335L;
      return this.Ӎ;
   }

   @Override
   public String Қ() {
      long var1 = h ^ 88278181335232L;
      long var10001 = -6973394566128525385L;
      var10001 = -6974830134231817846L;
      return this.Ӎ.getDisplayName();
   }

   public void ы(List<Setting<?>> param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_D22D0D.h J
      // 003: ldc2_w 99056420889668
      // 006: lxor
      // 007: lstore 2
      // 008: aload 0
      // 009: astore 6
      // 00b: ldc2_w -1463482976143173932
      // 00e: lload 2
      // 00f: pop2
      // 010: pop2
      // 011: invokestatic org/rusherhack/client/impl/C_254901.Ȁ ()I
      // 014: aload 6
      // 016: ldc2_w -1463200754318235619
      // 019: lload 2
      // 01a: pop2
      // 01b: pop2
      // 01c: invokevirtual org/rusherhack/client/api/ui/panel/PanelItemBase.getPanel ()Lorg/rusherhack/client/api/ui/panel/PanelBase;
      // 01f: astore 5
      // 021: istore 4
      // 023: aload 1
      // 024: ldc2_w -1459263688111209629
      // 027: lload 2
      // 028: pop2
      // 029: pop2
      // 02a: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 02f: astore 1
      // 030: aload 1
      // 031: ldc2_w -1459693161365784189
      // 034: lload 2
      // 035: pop2
      // 036: pop2
      // 037: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 03c: ifeq 335
      // 03f: aload 1
      // 040: ldc2_w -1459397794239913707
      // 043: lload 2
      // 044: pop2
      // 045: pop2
      // 046: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 04b: checkcast org/rusherhack/core/setting/Setting
      // 04e: dup
      // 04f: astore 0
      // 050: instanceof org/rusherhack/core/setting/BooleanSetting
      // 053: iload 4
      // 055: ifeq 097
      // 058: ifeq 093
      // 05b: goto 06b
      // 05e: ldc2_w -1463253963166921442
      // 061: lload 2
      // 062: pop2
      // 063: pop2
      // 064: checkcast net/minecraft/class_151
      // 067: invokestatic org/rusherhack/client/impl/C_D22D0D.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 06a: athrow
      // 06b: aload 0
      // 06c: checkcast org/rusherhack/core/setting/BooleanSetting
      // 06f: astore 7
      // 071: aload 0
      // 072: new org/rusherhack/client/impl/C_23D10B
      // 075: aload 6
      // 077: dup_x1
      // 078: dup
      // 079: pop2
      // 07a: dup
      // 07b: aload 5
      // 07d: aload 6
      // 07f: aload 7
      // 081: invokespecial org/rusherhack/client/impl/C_23D10B.<init> (Lorg/rusherhack/client/api/ui/panel/PanelBase;Lorg/rusherhack/client/impl/C_007646;Lorg/rusherhack/core/setting/BooleanSetting;)V
      // 084: ldc2_w -1463125996005268960
      // 087: lload 2
      // 088: pop2
      // 089: pop2
      // 08a: checkcast org/rusherhack/client/api/ui/panel/IPanelItem
      // 08d: invokevirtual org/rusherhack/client/api/ui/panel/PanelItemBase.addSubItem (Lorg/rusherhack/client/api/ui/panel/IPanelItem;)V
      // 090: goto 1b3
      // 093: aload 0
      // 094: instanceof org/rusherhack/core/setting/NumberSetting
      // 097: iload 4
      // 099: ifeq 0db
      // 09c: ifeq 0d7
      // 09f: goto 0af
      // 0a2: ldc2_w -1463253963166921442
      // 0a5: lload 2
      // 0a6: pop2
      // 0a7: pop2
      // 0a8: checkcast net/minecraft/class_151
      // 0ab: invokestatic org/rusherhack/client/impl/C_D22D0D.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ae: athrow
      // 0af: aload 0
      // 0b0: checkcast org/rusherhack/core/setting/NumberSetting
      // 0b3: astore 8
      // 0b5: aload 0
      // 0b6: new org/rusherhack/client/impl/C_5228D6
      // 0b9: aload 6
      // 0bb: dup_x1
      // 0bc: dup
      // 0bd: pop2
      // 0be: dup
      // 0bf: aload 5
      // 0c1: aload 6
      // 0c3: aload 8
      // 0c5: invokespecial org/rusherhack/client/impl/C_5228D6.<init> (Lorg/rusherhack/client/api/ui/panel/PanelBase;Lorg/rusherhack/client/impl/C_007646;Lorg/rusherhack/core/setting/NumberSetting;)V
      // 0c8: ldc2_w -1463125996005268960
      // 0cb: lload 2
      // 0cc: pop2
      // 0cd: pop2
      // 0ce: checkcast org/rusherhack/client/api/ui/panel/IPanelItem
      // 0d1: invokevirtual org/rusherhack/client/api/ui/panel/PanelItemBase.addSubItem (Lorg/rusherhack/client/api/ui/panel/IPanelItem;)V
      // 0d4: goto 1b3
      // 0d7: aload 0
      // 0d8: instanceof org/rusherhack/core/setting/EnumSetting
      // 0db: iload 4
      // 0dd: ifeq 131
      // 0e0: aload 0
      // 0e1: swap
      // 0e2: ifeq 11e
      // 0e5: goto 0f5
      // 0e8: ldc2_w -1463253963166921442
      // 0eb: lload 2
      // 0ec: pop2
      // 0ed: pop2
      // 0ee: checkcast net/minecraft/class_151
      // 0f1: invokestatic org/rusherhack/client/impl/C_D22D0D.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0f4: athrow
      // 0f5: checkcast org/rusherhack/core/setting/EnumSetting
      // 0f8: astore 9
      // 0fa: aload 0
      // 0fb: new org/rusherhack/client/impl/C_2BDEC8
      // 0fe: aload 6
      // 100: dup_x1
      // 101: dup
      // 102: pop2
      // 103: dup
      // 104: aload 5
      // 106: aload 6
      // 108: aload 9
      // 10a: invokespecial org/rusherhack/client/impl/C_2BDEC8.<init> (Lorg/rusherhack/client/api/ui/panel/PanelBase;Lorg/rusherhack/client/impl/C_007646;Lorg/rusherhack/core/setting/EnumSetting;)V
      // 10d: ldc2_w -1463125996005268960
      // 110: lload 2
      // 111: pop2
      // 112: pop2
      // 113: checkcast org/rusherhack/client/api/ui/panel/IPanelItem
      // 116: invokevirtual org/rusherhack/client/api/ui/panel/PanelItemBase.addSubItem (Lorg/rusherhack/client/api/ui/panel/IPanelItem;)V
      // 119: iload 4
      // 11b: ifne 1b3
      // 11e: instanceof org/rusherhack/core/setting/StringSetting
      // 121: goto 131
      // 124: ldc2_w -1463253963166921442
      // 127: lload 2
      // 128: pop2
      // 129: pop2
      // 12a: checkcast net/minecraft/class_151
      // 12d: invokestatic org/rusherhack/client/impl/C_D22D0D.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 130: athrow
      // 131: ifeq 1b2
      // 134: aload 0
      // 135: checkcast org/rusherhack/core/setting/StringSetting
      // 138: dup
      // 139: astore 10
      // 13b: iload 4
      // 13d: ifeq 196
      // 140: ldc2_w -1460198061142576978
      // 143: lload 2
      // 144: pop2
      // 145: pop2
      // 146: invokevirtual org/rusherhack/core/setting/StringSetting.getOptions ()Ljava/util/LinkedHashSet;
      // 149: ldc2_w -1459961677772076799
      // 14c: lload 2
      // 14d: pop2
      // 14e: pop2
      // 14f: invokevirtual java/util/HashSet.isEmpty ()Z
      // 152: aload 6
      // 154: swap
      // 155: ifne 199
      // 158: goto 168
      // 15b: ldc2_w -1463253963166921442
      // 15e: lload 2
      // 15f: pop2
      // 160: pop2
      // 161: checkcast net/minecraft/class_151
      // 164: invokestatic org/rusherhack/client/impl/C_D22D0D.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 167: athrow
      // 168: new org/rusherhack/client/impl/C_2BDEC8
      // 16b: aload 6
      // 16d: dup
      // 16e: pop2
      // 16f: dup
      // 170: aload 5
      // 172: aload 6
      // 174: aload 10
      // 176: invokespecial org/rusherhack/client/impl/C_2BDEC8.<init> (Lorg/rusherhack/client/api/ui/panel/PanelBase;Lorg/rusherhack/client/impl/C_007646;Lorg/rusherhack/core/setting/StringSetting;)V
      // 179: ldc2_w -1463125996005268960
      // 17c: lload 2
      // 17d: pop2
      // 17e: pop2
      // 17f: checkcast org/rusherhack/client/api/ui/panel/IPanelItem
      // 182: invokevirtual org/rusherhack/client/api/ui/panel/PanelItemBase.addSubItem (Lorg/rusherhack/client/api/ui/panel/IPanelItem;)V
      // 185: aload 0
      // 186: goto 196
      // 189: ldc2_w -1463253963166921442
      // 18c: lload 2
      // 18d: pop2
      // 18e: pop2
      // 18f: checkcast net/minecraft/class_151
      // 192: invokestatic org/rusherhack/client/impl/C_D22D0D.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 195: athrow
      // 196: goto 1b3
      // 199: new org/rusherhack/client/impl/C_7CE98F
      // 19c: dup
      // 19d: aload 5
      // 19f: aload 6
      // 1a1: aload 10
      // 1a3: invokespecial org/rusherhack/client/impl/C_7CE98F.<init> (Lorg/rusherhack/client/api/ui/panel/PanelBase;Lorg/rusherhack/client/impl/C_007646;Lorg/rusherhack/core/setting/StringSetting;)V
      // 1a6: ldc2_w -1463125996005268960
      // 1a9: lload 2
      // 1aa: pop2
      // 1ab: pop2
      // 1ac: checkcast org/rusherhack/client/api/ui/panel/IPanelItem
      // 1af: invokevirtual org/rusherhack/client/api/ui/panel/PanelItemBase.addSubItem (Lorg/rusherhack/client/api/ui/panel/IPanelItem;)V
      // 1b2: aload 0
      // 1b3: instanceof org/rusherhack/core/setting/OptionSetting
      // 1b6: aload 0
      // 1b7: swap
      // 1b8: iload 4
      // 1ba: ifeq 1fb
      // 1bd: ifeq 1f6
      // 1c0: goto 1d0
      // 1c3: ldc2_w -1463253963166921442
      // 1c6: lload 2
      // 1c7: pop2
      // 1c8: pop2
      // 1c9: checkcast net/minecraft/class_151
      // 1cc: invokestatic org/rusherhack/client/impl/C_D22D0D.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1cf: athrow
      // 1d0: checkcast org/rusherhack/core/setting/OptionSetting
      // 1d3: astore 7
      // 1d5: new org/rusherhack/client/impl/C_2BDEC8
      // 1d8: aload 6
      // 1da: dup_x1
      // 1db: dup
      // 1dc: pop2
      // 1dd: dup
      // 1de: aload 5
      // 1e0: aload 6
      // 1e2: aload 7
      // 1e4: invokespecial org/rusherhack/client/impl/C_2BDEC8.<init> (Lorg/rusherhack/client/api/ui/panel/PanelBase;Lorg/rusherhack/client/impl/C_007646;Lorg/rusherhack/core/setting/OptionSetting;)V
      // 1e7: ldc2_w -1463125996005268960
      // 1ea: lload 2
      // 1eb: pop2
      // 1ec: pop2
      // 1ed: checkcast org/rusherhack/client/api/ui/panel/IPanelItem
      // 1f0: invokevirtual org/rusherhack/client/api/ui/panel/PanelItemBase.addSubItem (Lorg/rusherhack/client/api/ui/panel/IPanelItem;)V
      // 1f3: goto 030
      // 1f6: instanceof org/rusherhack/client/api/setting/ColorSetting
      // 1f9: aload 0
      // 1fa: swap
      // 1fb: iload 4
      // 1fd: ifeq 253
      // 200: ifeq 239
      // 203: goto 213
      // 206: ldc2_w -1463253963166921442
      // 209: lload 2
      // 20a: pop2
      // 20b: pop2
      // 20c: checkcast net/minecraft/class_151
      // 20f: invokestatic org/rusherhack/client/impl/C_D22D0D.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 212: athrow
      // 213: checkcast org/rusherhack/client/api/setting/ColorSetting
      // 216: astore 8
      // 218: new org/rusherhack/client/impl/C_64E3A0
      // 21b: aload 6
      // 21d: dup_x1
      // 21e: dup
      // 21f: pop2
      // 220: dup
      // 221: aload 5
      // 223: aload 6
      // 225: aload 8
      // 227: invokespecial org/rusherhack/client/impl/C_64E3A0.<init> (Lorg/rusherhack/client/api/ui/panel/PanelBase;Lorg/rusherhack/client/impl/C_007646;Lorg/rusherhack/client/api/setting/ColorSetting;)V
      // 22a: ldc2_w -1463125996005268960
      // 22d: lload 2
      // 22e: pop2
      // 22f: pop2
      // 230: checkcast org/rusherhack/client/api/ui/panel/IPanelItem
      // 233: invokevirtual org/rusherhack/client/api/ui/panel/PanelItemBase.addSubItem (Lorg/rusherhack/client/api/ui/panel/IPanelItem;)V
      // 236: goto 030
      // 239: instanceof org/rusherhack/client/api/setting/BindSetting
      // 23c: iload 4
      // 23e: ifeq 27f
      // 241: aload 0
      // 242: swap
      // 243: goto 253
      // 246: ldc2_w -1463253963166921442
      // 249: lload 2
      // 24a: pop2
      // 24b: pop2
      // 24c: checkcast net/minecraft/class_151
      // 24f: invokestatic org/rusherhack/client/impl/C_D22D0D.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 252: athrow
      // 253: ifeq 27c
      // 256: checkcast org/rusherhack/client/api/setting/BindSetting
      // 259: astore 9
      // 25b: new org/rusherhack/client/impl/C_E7F300
      // 25e: aload 6
      // 260: dup_x1
      // 261: dup
      // 262: pop2
      // 263: dup
      // 264: aload 5
      // 266: aload 6
      // 268: aload 9
      // 26a: invokespecial org/rusherhack/client/impl/C_E7F300.<init> (Lorg/rusherhack/client/api/ui/panel/PanelBase;Lorg/rusherhack/client/impl/C_007646;Lorg/rusherhack/client/api/setting/BindSetting;)V
      // 26d: ldc2_w -1463125996005268960
      // 270: lload 2
      // 271: pop2
      // 272: pop2
      // 273: checkcast org/rusherhack/client/api/ui/panel/IPanelItem
      // 276: invokevirtual org/rusherhack/client/api/ui/panel/PanelItemBase.addSubItem (Lorg/rusherhack/client/api/ui/panel/IPanelItem;)V
      // 279: goto 030
      // 27c: instanceof org/rusherhack/core/setting/ListSetting
      // 27f: iload 4
      // 281: ifeq 30b
      // 284: ifeq 2f2
      // 287: goto 297
      // 28a: ldc2_w -1463253963166921442
      // 28d: lload 2
      // 28e: pop2
      // 28f: pop2
      // 290: checkcast net/minecraft/class_151
      // 293: invokestatic org/rusherhack/client/impl/C_D22D0D.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 296: athrow
      // 297: aload 0
      // 298: checkcast org/rusherhack/core/setting/ListSetting
      // 29b: dup
      // 29c: astore 10
      // 29e: iload 4
      // 2a0: ifeq 2f3
      // 2a3: ldc2_w -1459751753815981039
      // 2a6: lload 2
      // 2a7: pop2
      // 2a8: pop2
      // 2a9: invokevirtual org/rusherhack/core/setting/ListSetting.getPossibleElements ()Ljava/util/Collection;
      // 2ac: ifnull 2f2
      // 2af: goto 2bf
      // 2b2: ldc2_w -1463253963166921442
      // 2b5: lload 2
      // 2b6: pop2
      // 2b7: pop2
      // 2b8: checkcast net/minecraft/class_151
      // 2bb: invokestatic org/rusherhack/client/impl/C_D22D0D.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2be: athrow
      // 2bf: new org/rusherhack/client/impl/C_4E4229
      // 2c2: aload 6
      // 2c4: dup_x1
      // 2c5: dup
      // 2c6: pop2
      // 2c7: dup
      // 2c8: aload 5
      // 2ca: aload 6
      // 2cc: aload 10
      // 2ce: invokespecial org/rusherhack/client/impl/C_4E4229.<init> (Lorg/rusherhack/client/api/ui/panel/PanelBase;Lorg/rusherhack/client/impl/C_007646;Lorg/rusherhack/core/setting/ListSetting;)V
      // 2d1: ldc2_w -1463125996005268960
      // 2d4: lload 2
      // 2d5: pop2
      // 2d6: pop2
      // 2d7: checkcast org/rusherhack/client/api/ui/panel/IPanelItem
      // 2da: invokevirtual org/rusherhack/client/api/ui/panel/PanelItemBase.addSubItem (Lorg/rusherhack/client/api/ui/panel/IPanelItem;)V
      // 2dd: iload 4
      // 2df: ifne 030
      // 2e2: goto 2f2
      // 2e5: ldc2_w -1463253963166921442
      // 2e8: lload 2
      // 2e9: pop2
      // 2ea: pop2
      // 2eb: checkcast net/minecraft/class_151
      // 2ee: invokestatic org/rusherhack/client/impl/C_D22D0D.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2f1: athrow
      // 2f2: aload 0
      // 2f3: iload 4
      // 2f5: ifeq 30f
      // 2f8: instanceof org/rusherhack/core/setting/NullSetting
      // 2fb: goto 30b
      // 2fe: ldc2_w -1463253963166921442
      // 301: lload 2
      // 302: pop2
      // 303: pop2
      // 304: checkcast net/minecraft/class_151
      // 307: invokestatic org/rusherhack/client/impl/C_D22D0D.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 30a: athrow
      // 30b: ifeq 030
      // 30e: aload 0
      // 30f: checkcast org/rusherhack/core/setting/NullSetting
      // 312: astore 0
      // 313: new org/rusherhack/client/impl/C_A80DA6
      // 316: aload 6
      // 318: dup_x1
      // 319: dup
      // 31a: pop2
      // 31b: dup
      // 31c: aload 5
      // 31e: aload 6
      // 320: aload 0
      // 321: invokespecial org/rusherhack/client/impl/C_A80DA6.<init> (Lorg/rusherhack/client/api/ui/panel/PanelBase;Lorg/rusherhack/client/impl/C_007646;Lorg/rusherhack/core/setting/Setting;)V
      // 324: ldc2_w -1463125996005268960
      // 327: lload 2
      // 328: pop2
      // 329: pop2
      // 32a: checkcast org/rusherhack/client/api/ui/panel/IPanelItem
      // 32d: invokevirtual org/rusherhack/client/api/ui/panel/PanelItemBase.addSubItem (Lorg/rusherhack/client/api/ui/panel/IPanelItem;)V
      // 330: iload 4
      // 332: ifne 030
      // 335: return
   }

   public static void Ά(int var0) {
      ʬ = var0;
   }

   public static int ծ() {
      return ʬ;
   }

   public static int į() {
      int var0 = ծ();

      try {
         return var0 == 0 ? 97 : 0;
      } catch (class_151 var1) {
         throw b(var1);
      }
   }

   static {
      long var0 = h ^ 119716493230704L;
      h();
      long var10000 = -3636283249052557570L;
      if (į() != 0) {
         long var10001 = -3637500523453845325L;
         Ά(97);
      }
   }

   private static class_151 b(class_151 var0) {
      return var0;
   }

   private static int y(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (O[var4] != null) {
         return var4;
      } else {
         Object var5 = N[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 17;
               case 1 -> 57;
               case 2 -> 23;
               case 3 -> 49;
               case 4 -> 47;
               case 5 -> 60;
               case 6 -> 48;
               case 7 -> 19;
               case 8 -> 15;
               case 9 -> 41;
               case 10 -> 34;
               case 11 -> 45;
               case 12 -> 52;
               case 13 -> 2;
               case 14 -> 22;
               case 15 -> 11;
               case 16 -> 3;
               case 17 -> 24;
               case 18 -> 4;
               case 19 -> 50;
               case 20 -> 59;
               case 21 -> 5;
               case 22 -> 42;
               case 23 -> 56;
               case 24 -> 39;
               case 25 -> 28;
               case 26 -> 12;
               case 27 -> 30;
               case 28 -> 35;
               case 29 -> 18;
               case 30 -> 44;
               case 31 -> 33;
               case 32 -> 51;
               case 33 -> 61;
               case 34 -> 1;
               case 35 -> 10;
               case 36 -> 9;
               case 37 -> 7;
               case 38 -> 62;
               case 39 -> 43;
               case 40 -> 55;
               case 41 -> 14;
               case 42 -> 53;
               case 43 -> 40;
               case 44 -> 0;
               case 45 -> 54;
               case 46 -> 16;
               case 47 -> 29;
               case 48 -> 26;
               case 49 -> 36;
               case 50 -> 21;
               case 51 -> 25;
               case 52 -> 37;
               case 53 -> 27;
               case 54 -> 20;
               case 55 -> 38;
               case 56 -> 13;
               case 57 -> 31;
               case 58 -> 63;
               case 59 -> 46;
               case 60 -> 58;
               case 61 -> 32;
               case 62 -> 8;
               default -> 6;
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

            O[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void h() {
      N[0] = "n\nAcQqr\u0010C?Keb\u0013\b.Omd\u0016RcJiq\u0014\b\u0558";
      N[1] = "\u0014`{gkf\u0014`l;gi\u000e+l%g|\tZ>|7";
      N[2] = ";l\"k/M'v 75Y7uk&2J10,+)]&x$&8KzW\r,9]5|) ";
      N[3] = boolean.class;
      O[3] = "java/lang/Boolean";
      N[4] = "m\u000fh\u0010\u00151q\u0015jL\u000f%a\u0016!]\u000b-g\u0013{\u0010\u000e)r\u0011!Я";
      N[5] = int.class;
      O[5] = "java/lang/Integer";
      N[6] = "G/K\u001e\u000bf[5IB\u0011rK6\u0002S\u0016aMsJU\u0018g]/I\u001e0UM<XE\u000bv";
      N[7] = "GVH\u007f S[LJ#:GKO\u00012=TM\nF?&CZBN27U\u0006m{>5ADAN3>C";
      N[8] = "\r{sRF<\u0013si\u001d$ \u0014n";
      N[9] = void.class;
      O[9] = "java/lang/Void";
      N[10] = "vz8B.\u001cj`:\u001e4\bzcq\u000f3\u001b|&9\t=\u001dlz:B\u0015/|i+\u0019.\fZg1\n5\u000elz>\u000e0\f";
      N[11] = "4iPh}((sR4g<8p\u0019%c4>uChf0+w\u0019ě";
      N[12] = double.class;
      O[12] = "java/lang/Double";
      N[13] = "F= \u0017zSZ'\"K`GJ$iZdOL!3\u0017iV@a2P&VH!\"U&vH!\"UARL\"\u0005X{C";
      N[14] = "bBn 9;~Xl|#/n['m''h^} *>d\u001e|ge>l^lbe\u0007]Qgk'\u0007yUd";
      N[15] = "\u001aBy\\D\u0005\u0006X{\u0000^\u0011\u0016[0\u0011Z\u0019\u0010^j\\W\u0000\u001c\u001ek\u001b\u0018\u0000\u0014^{\u001e\u0018 \u0014^{\u001et\u0011\u0006U";
      N[16] = "y\u00077[\u000f\u0007g\u000f-\u0014h\u0006v\u0014 NN\u0000";
      N[17] = "g@\u000f\b8ylO\u001eGYwgD\u001a\u001d";
      N[18] = "2Rj!~!,Zpn\u001c=6Xy$\u00185+[O%$";
      N[19] = "=:\u0010|s^! \u0012 iJ1#Y1nY7f\u00047u_;&\u0010|MB!<$7u_;&\u0010";
      N[20] = "Xd2xi\u001eFl(7\u0004\u0004^i!z3\u0002]k";
      N[21] = "r|Zy\u0007?nfX%\u001d+~e\u00134\u001a8x N2\u0001>t`Zy&>ogS0&/izT9\u0012";
      N[22] = "K8<_[\u0005W\">\u0003A\u0011G!u\u0012F\u0002Ad2\u001f]\u0015V,:\u0012L\u0003\n\u0003\u0015\u0010D\u0015@";
      N[23] = "_rl$CvT}}k>nGzt\"";
      N[24] = ".BYHX\u007f N\u0005uX\u001e}AR\u0004Bs\"AS\u00112'z\u0013O\u0005_xz\u0012Zu";
      N[25] = "\u007f~\u0006:]\u001cqrZ\u0007ι}.=\u0019j\rFv-\u001fi7Cs=\u0010uEC,1Q\u0007";
      N[26] = "xl\u001bz&uy-\u001c=\u001aw%8<8p_59\u0002Es.s$\u001f p}\")g{|`8&\u0015{#lyT";
      N[27] = "\u0010TPAZr\u0011\u0015W\u0006fvL\u0010t\u0017\u0000tElE\u0013\rt\u0010\u0016CA\ft!";
      N[28] = "WoZ\u0017\u0019QCr[\u0017dOT~.H\u001fX]k\u0013o\rET\u0002\fX\u0003\u001c[z\u0002PY_9";
      N[29] = "Y}g@T#\u001e6u\u0002*?\u001bLo\u0013F3\u0006\f4DK7\u0004`s\u0015\u001bb`";
      N[30] = "\u001a<-\u00123AOv|\u0006U̎*=;\u000b+M\u0011m*\t6q\u001av)\u001ciJJg+\u0001UK\u0011l)\u00069\f@<|b";
      N[31] = "=p>A\u0015yeko\u0002iɊ\u00075\u007f\u0004\u0004x<mo\u0002\u0007B";
      N[32] = "!cU*KD|m\u001f+3\\z|\u0001.^ #u\u0010;AR#*\u001cz3";
      N[33] = "W\"(2r{L`$\u007f\u0019pP+)Bsd\u0000%(3ksM0U";
      N[34] = "fwk4^]h{7\tѷ<1-3gZMaw3j4\u0002j4}{F\u000258<\t";
      N[35] = "UR\u001a\u001aQC\u0005\b\u001a\u0017?S\u0014X_\u001dCU\u00125O\rBB\u0003XTON\u000fh";
      N[36] = "m_x\u00019\u000bnZ5P_\\?OQ\u0007#O3Ue\u0011_\u000e5\fd\u0004.^o\fij";
      N[37] = "\u0014\u0006S%oy\u000fD_h\u0004t\u0017\u0004h8th~E\u00154mp\u0012\u0002Dd8\u0014";
      N[38] = "I\u00183|mP\u0011\u0003b?\u0011ˑs]r9|QH\u0005b?\u007fk";
      N[39] = "\u0017dn|xJJj$}\u0000OPH2soJFxU&;OBp9aj\u001f\u0017\u0014";
      N[40] = "Nt?\"w\u0005@xc\u001fĺd\u001f7 r'_G'&q\u001d";
      N[41] = "bB\u00034,K2[K*I[rp\u001f65K\t\u0007A/ ^e@\u0010\u007fu:";
      N[42] = "9\u00057\u0004gz5\u0011pF]{8\u0017U\\&o4\u0001iV\u0010p8\u000e`]!oU\u00061\u0003=p5[mD;\u0014";
      N[43] = "--,b ,#!p_ҏM{ $52<-u{0";
      N[44] = "\u0015u\u0018\u0016w\\Fa]\u0001\n\u0002\u0015lg\u0010v\f\u001fv[ha\u0012\u0001jE\u00191\u000bIt ";
      N[45] = "V\u001dE&vJX\u0011\u0019\u001bM+\u0000\u0010MqdZVE\u0012t\u001c";
   }

   private static Class z(long var0, long var2) {
      Class var5 = null;
      int var4 = y(var0, var2);
      Object var6 = N[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(O[var4]);
            N[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field m(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field n(Class var0, String var1, Class var2) {
      Field var3 = m(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = n(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field A(long var0, long var2) {
      int var4 = y(var0, var2);
      Object var5 = N[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = O[var4];
         int var7 = var6.indexOf(8);
         Class var8 = z(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = z(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = m(var12, var10, var11);
            if (var13 != null) {
               N[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = n(var14[var15], var10, var11);
                  if (var13 != null) {
                     N[var4] = var13;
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
               var12 = z(1216359543941328L, 0L);
            }
         }
      }
   }

   private static Method m(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method n(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = m(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = n(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method B(long var0, long var2) {
      int var4 = y(var0, var2);
      Object var5 = N[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = O[var4];
         int var7 = var6.indexOf(8);
         Class var8 = z(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = z(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = m(var23, var10, var15, var13, var14);
            if (var26 != null) {
               N[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = z(1216359543941328L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = n(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     N[var4] = var19;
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
               var23 = z(1216359543941328L, 0L);
            }
         }
      }
   }

   private static MethodHandle g(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 186 && var8 != 'e' && var8 != 222 && var8 != 'f') {
            var11 = B(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'U') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'r') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = A(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 186) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'e') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 222) {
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

   private static Object g(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = g(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite j(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("g".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_D22D0D" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
