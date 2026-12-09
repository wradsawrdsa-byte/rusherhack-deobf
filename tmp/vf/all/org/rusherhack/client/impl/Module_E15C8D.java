package org.rusherhack.client.impl;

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
import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_238;
import net.minecraft.class_638;
import net.minecraft.class_746;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.input.EventInputTick;
import org.rusherhack.client.api.events.player.EventMove;
import org.rusherhack.client.api.events.player.EventMove$Mount;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.events.game.C_3EE415;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Module_E15C8D extends ToggleableModule {
   private final BooleanSetting Ҩ;
   private final BooleanSetting Ă;
   public static Module_E15C8D Ř;
   public boolean Ӷ;
   private final BooleanSetting Κ;
   private final BooleanSetting ʁ;
   public boolean ҵ;
   private static final long a = C_D10D50.a(3865665440829547531L, 6198952947378076977L, MethodHandles.lookup().lookupClass()).a(51626008609619L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[82];
   private static final String[] g = new String[82];

   @Subscribe(
      priority = -69
   )
   private void ͷ(EventMove$Mount param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_E15C8D.a J
      // 03: ldc2_w 120946189303339
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 1177160204212194815
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 1
      // 18: aload 4
      // 1a: ifnull 5f
      // 1d: ldc2_w 1174875796062480631
      // 20: lload 2
      // 21: pop2
      // 22: pop2
      // 23: getfield org/rusherhack/client/impl/Module_E15C8D.Ă Lorg/rusherhack/core/setting/BooleanSetting;
      // 26: ldc2_w 1174916794568866817
      // 29: lload 2
      // 2a: pop2
      // 2b: pop2
      // 2c: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2f: checkcast java/lang/Boolean
      // 32: ldc2_w 1173357649891000679
      // 35: lload 2
      // 36: pop2
      // 37: pop2
      // 38: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 3b: ifeq 79
      // 3e: goto 4e
      // 41: ldc2_w 1177553884076951774
      // 44: lload 2
      // 45: pop2
      // 46: pop2
      // 47: checkcast net/minecraft/class_151
      // 4a: invokestatic org/rusherhack/client/impl/Module_E15C8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4d: athrow
      // 4e: aload 1
      // 4f: goto 5f
      // 52: ldc2_w 1177553884076951774
      // 55: lload 2
      // 56: pop2
      // 57: pop2
      // 58: checkcast net/minecraft/class_151
      // 5b: invokestatic org/rusherhack/client/impl/Module_E15C8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5e: athrow
      // 5f: aload 0
      // 60: ldc2_w 1176632391590862933
      // 63: lload 2
      // 64: invokedynamic Ã (Ljava/lang/Object;JJ)Lnet/minecraft/class_1297; bsm=org/rusherhack/client/impl/Module_E15C8D.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69: aload 0
      // 6a: bipush 3
      // 6b: bipush 2
      // 6c: ishr
      // 6d: bipush 1
      // 6e: dup
      // 6f: pop2
      // 70: ldc2_w 1174175958440109165
      // 73: lload 2
      // 74: invokedynamic Ã (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/Module_E15C8D.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 79: return
   }

   public static boolean ӓ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_E15C8D.a J
      // 03: ldc2_w 17149755291664
      // 06: lxor
      // 07: lstore 0
      // 08: ldc2_w 1616087062669118404
      // 0b: lload 0
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 11: astore 2
      // 12: ldc2_w 1617373452722242712
      // 15: lload 0
      // 16: pop2
      // 17: pop2
      // 18: getstatic org/rusherhack/client/impl/Module_E15C8D.Ř Lorg/rusherhack/client/impl/Module_E15C8D;
      // 1b: ldc2_w 1617580642429698239
      // 1e: lload 0
      // 1f: pop2
      // 20: pop2
      // 21: getfield org/rusherhack/client/impl/Module_E15C8D.Ӷ Z
      // 24: aload 2
      // 25: ifnull 8c
      // 28: ifeq 88
      // 2b: goto 3b
      // 2e: ldc2_w 1615914184925368037
      // 31: lload 0
      // 32: pop2
      // 33: pop2
      // 34: checkcast net/minecraft/class_151
      // 37: invokestatic org/rusherhack/client/impl/Module_E15C8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3a: athrow
      // 3b: ldc2_w 1617373452722242712
      // 3e: lload 0
      // 3f: pop2
      // 40: pop2
      // 41: getstatic org/rusherhack/client/impl/Module_E15C8D.Ř Lorg/rusherhack/client/impl/Module_E15C8D;
      // 44: ldc2_w 1617724096216434266
      // 47: lload 0
      // 48: pop2
      // 49: pop2
      // 4a: getfield org/rusherhack/client/impl/Module_E15C8D.ҵ Z
      // 4d: aload 2
      // 4e: ifnull 8c
      // 51: goto 61
      // 54: ldc2_w 1615914184925368037
      // 57: lload 0
      // 58: pop2
      // 59: pop2
      // 5a: checkcast net/minecraft/class_151
      // 5d: invokestatic org/rusherhack/client/impl/Module_E15C8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 60: athrow
      // 61: ifeq 88
      // 64: goto 74
      // 67: ldc2_w 1615914184925368037
      // 6a: lload 0
      // 6b: pop2
      // 6c: pop2
      // 6d: checkcast net/minecraft/class_151
      // 70: invokestatic org/rusherhack/client/impl/Module_E15C8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 73: athrow
      // 74: bipush 3
      // 75: bipush 5
      // 76: iand
      // 77: dup
      // 78: dup
      // 79: pop2
      // 7a: ireturn
      // 7b: ldc2_w 1615914184925368037
      // 7e: lload 0
      // 7f: pop2
      // 80: pop2
      // 81: checkcast net/minecraft/class_151
      // 84: invokestatic org/rusherhack/client/impl/Module_E15C8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 87: athrow
      // 88: bipush 0
      // 89: bipush 1
      // 8a: dup
      // 8b: pop2
      // 8c: ireturn
   }

   public boolean ɶ(class_1297 var1, double var2, double var4, double var6) {
      long var8 = a ^ 25354085427243L;
      long var10000 = 456721276776946103L;
      class_638 var10 = d<"ó">(Globals.mc, 454638666022813144L, var8);
      class_238 var10002 = d<"Ã">(var1, 456242047680098362L, var8);
      long var10006 = 453434632163081046L;
      return d<"Ã">(var10, var1, var10002.method_989(var2, var4, var6), 456953175105814585L, var8);
   }

   public Module_E15C8D() {
      long var1 = a ^ 110114635540276L;
      int var10006 = 24785;
      long var10007 = 6130974628148367808L ^ var1;
      short var24 = 9670;
      long var10008 = 7401202031420216529L ^ var1;
      var10008 = 671782563768920066L;
      super("Safewalk", "Prevents you from walking off the edge of blocks", ModuleCategory.MOVEMENT);
      short var31 = 29483;
      long var10009 = 5932069091924951611L ^ var1;
      var10009 = 673259286350875897L;
      int var38 = 2 ^ 3;
      int var10011 = 2 ^ 3;
      long var10010 = 672267896783440687L;
      this.Κ = new BooleanSetting("Slabs", Boolean.valueOf((boolean)var38));
      short var25 = 24897;
      var10008 = 2278376915720589394L ^ var1;
      var10008 = 670764139572207235L;
      short var34 = 9329;
      var10009 = 3182121177966056805L ^ var1;
      var10009 = 673259286350875897L;
      int var41 = 3 & 5;
      var10011 = 3 & 5;
      var10010 = 672267896783440687L;
      this.Ă = new BooleanSetting("Riding", "Prevents the entity you are riding from walking off blocks", Boolean.valueOf((boolean)var41));
      var10006 = (short)23857;
      var10007 = 169906437823523879L ^ var1;
      var10007 = 670764139572207235L;
      String var20 = "Tjbel";
      int var28 = 4 ^ 5;
      int var42 = 4 ^ 5;
      var10008 = 672267896783440687L;
      this.Ҩ = new BooleanSetting(var20, Boolean.valueOf((boolean)var28));
      short var10005 = 26004;
      long var21 = 2672401856989648001L ^ var1;
      long var22 = 673259286350875897L;
      var10006 = 3 >> 1;
      int var36 = 3 >> 1;
      var10007 = 672267896783440687L;
      this.ʁ = new BooleanSetting("Strict", Boolean.valueOf((boolean)var10006));
      long var10002 = 672860610161417148L;
      Ř = this;
      long var10001 = 672507010679953929L;
      BooleanSetting var10000 = this.Ҩ;
      int var10003 = 4 ^ 5;
      Setting[] var3 = new Setting[4 ^ 5];
      int var5 = 1;
      var5 = 2 & 5;
      int var11 = 1;
      long var12 = 669413763997731317L;
      var3[var5] = this.ʁ;
      d<"Ã">(var10000, var3, 671736032923435178L, var1);
      int var7 = 1;
      Setting[] var4 = new Setting[3];
      var7 = (boolean)1;
      var7 = 3 ^ 3;
      var11 = (boolean)1;
      long var14 = 669552900613520100L;
      var4[var7] = this.Κ;
      var7 = 3 >> 1;
      var11 = 3 >> 1;
      long var16 = 671870419520205288L;
      var4[var7] = this.Ă;
      boolean var17 = true;
      long var18 = 672507010679953929L;
      var4[2] = this.Ҩ;
      d<"Ã">(this, var4, 672752513031876709L, var1);
   }

   public void Ы(class_1297 param1, EventMove param2, boolean param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_E15C8D.a J
      // 003: ldc2_w 137677795146146
      // 006: lxor
      // 007: lstore 4
      // 009: ldc2_w -2891579033814857098
      // 00c: lload 4
      // 00e: pop2
      // 00f: pop2
      // 010: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 013: astore 6
      // 015: aload 0
      // 016: astore 15
      // 018: aload 1
      // 019: ldc2_w -2898475968467054587
      // 01c: lload 4
      // 01e: invokedynamic Ã (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_E15C8D.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 023: aload 6
      // 025: ifnull 05a
      // 028: ifeq 073
      // 02b: goto 03c
      // 02e: ldc2_w -2891711403608174761
      // 031: lload 4
      // 033: pop2
      // 034: pop2
      // 035: checkcast net/minecraft/class_151
      // 038: invokestatic org/rusherhack/client/impl/Module_E15C8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 03b: athrow
      // 03c: aload 2
      // 03d: ldc2_w -2891800293305877056
      // 040: lload 4
      // 042: pop2
      // 043: pop2
      // 044: invokevirtual org/rusherhack/client/api/events/player/EventMove.getY ()D
      // 047: dconst_0
      // 048: dcmpl
      // 049: goto 05a
      // 04c: ldc2_w -2891711403608174761
      // 04f: lload 4
      // 051: pop2
      // 052: pop2
      // 053: checkcast net/minecraft/class_151
      // 056: invokestatic org/rusherhack/client/impl/Module_E15C8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 059: athrow
      // 05a: aload 6
      // 05c: ifnull 097
      // 05f: ifle 074
      // 062: goto 073
      // 065: ldc2_w -2891711403608174761
      // 068: lload 4
      // 06a: pop2
      // 06b: pop2
      // 06c: checkcast net/minecraft/class_151
      // 06f: invokestatic org/rusherhack/client/impl/Module_E15C8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 072: athrow
      // 073: return
      // 074: aload 15
      // 076: ldc2_w -2892256809798048654
      // 079: lload 4
      // 07b: pop2
      // 07c: pop2
      // 07d: getfield org/rusherhack/client/impl/Module_E15C8D.Κ Lorg/rusherhack/core/setting/BooleanSetting;
      // 080: ldc2_w -2898290308894803064
      // 083: lload 4
      // 085: pop2
      // 086: pop2
      // 087: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 08a: checkcast java/lang/Boolean
      // 08d: ldc2_w -2899884571358574866
      // 090: lload 4
      // 092: pop2
      // 093: pop2
      // 094: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 097: ifeq 0ae
      // 09a: ldc2_w -0.5
      // 09d: goto 0b1
      // 0a0: ldc2_w -2891711403608174761
      // 0a3: lload 4
      // 0a5: pop2
      // 0a6: pop2
      // 0a7: checkcast net/minecraft/class_151
      // 0aa: invokestatic org/rusherhack/client/impl/Module_E15C8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ad: athrow
      // 0ae: ldc2_w -1.0
      // 0b1: dstore 7
      // 0b3: aload 1
      // 0b4: aload 2
      // 0b5: dup
      // 0b6: ldc2_w -2892321876303134928
      // 0b9: lload 4
      // 0bb: pop2
      // 0bc: pop2
      // 0bd: invokevirtual org/rusherhack/client/api/events/player/EventMove.getX ()D
      // 0c0: dstore 9
      // 0c2: ldc2_w -2892068306751836189
      // 0c5: lload 4
      // 0c7: pop2
      // 0c8: pop2
      // 0c9: invokevirtual org/rusherhack/client/api/events/player/EventMove.getZ ()D
      // 0cc: dstore 11
      // 0ce: ldc2_w 0.05
      // 0d1: dstore 13
      // 0d3: ldc2_w -2891324513558673346
      // 0d6: lload 4
      // 0d8: pop2
      // 0d9: pop2
      // 0da: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0dd: ldc2_w -2898265857675695538
      // 0e0: lload 4
      // 0e2: invokedynamic ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_E15C8D.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: ldc2_w -2898078608241732782
      // 0ea: lload 4
      // 0ec: invokedynamic Ã (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_E15C8D.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: aload 6
      // 0f3: ifnull 164
      // 0f6: ifeq 2dc
      // 0f9: goto 10a
      // 0fc: ldc2_w -2891711403608174761
      // 0ff: lload 4
      // 101: pop2
      // 102: pop2
      // 103: checkcast net/minecraft/class_151
      // 106: invokestatic org/rusherhack/client/impl/Module_E15C8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 109: athrow
      // 10a: iload 3
      // 10b: aload 15
      // 10d: dup_x1
      // 10e: dup_x2
      // 10f: aload 15
      // 111: ldc2_w -2891324513558673346
      // 114: lload 4
      // 116: pop2
      // 117: pop2
      // 118: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 11b: ldc2_w -2898265857675695538
      // 11e: lload 4
      // 120: invokedynamic ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_E15C8D.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 125: dload 9
      // 127: dload 7
      // 129: dload 11
      // 12b: ldc2_w -2899534994371881059
      // 12e: lload 4
      // 130: invokedynamic Ã (Ljava/lang/Object;Ljava/lang/Object;DDDJJ)Z bsm=org/rusherhack/client/impl/Module_E15C8D.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 135: ldc2_w -2899968713122723864
      // 138: lload 4
      // 13a: pop2
      // 13b: pop2
      // 13c: putfield org/rusherhack/client/impl/Module_E15C8D.ҵ Z
      // 13f: ldc2_w -2900107426339307251
      // 142: lload 4
      // 144: pop2
      // 145: pop2
      // 146: putfield org/rusherhack/client/impl/Module_E15C8D.Ӷ Z
      // 149: ldc2_w -2899968713122723864
      // 14c: lload 4
      // 14e: pop2
      // 14f: pop2
      // 150: getfield org/rusherhack/client/impl/Module_E15C8D.ҵ Z
      // 153: goto 164
      // 156: ldc2_w -2891711403608174761
      // 159: lload 4
      // 15b: pop2
      // 15c: pop2
      // 15d: checkcast net/minecraft/class_151
      // 160: invokestatic org/rusherhack/client/impl/Module_E15C8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 163: athrow
      // 164: aload 6
      // 166: ifnull 17e
      // 169: ifne 2dc
      // 16c: goto 17d
      // 16f: ldc2_w -2891711403608174761
      // 172: lload 4
      // 174: pop2
      // 175: pop2
      // 176: checkcast net/minecraft/class_151
      // 179: invokestatic org/rusherhack/client/impl/Module_E15C8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 17c: athrow
      // 17d: iload 3
      // 17e: ifeq 2dc
      // 181: ldc2_w -2891324513558673346
      // 184: lload 4
      // 186: pop2
      // 187: pop2
      // 188: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 18b: ldc2_w -2898265857675695538
      // 18e: lload 4
      // 190: invokedynamic ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_E15C8D.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 195: ldc2_w -2900107002947139803
      // 198: lload 4
      // 19a: invokedynamic Ã (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/impl/Module_E15C8D.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19f: new net/minecraft/class_243
      // 1a2: dup
      // 1a3: dload 9
      // 1a5: dconst_0
      // 1a6: dload 11
      // 1a8: invokespecial net/minecraft/class_243.<init> (DDD)V
      // 1ab: ldc2_w -2891324513558673346
      // 1ae: lload 4
      // 1b0: pop2
      // 1b1: pop2
      // 1b2: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1b5: ldc2_w -2898265857675695538
      // 1b8: lload 4
      // 1ba: invokedynamic ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_E15C8D.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bf: bipush 4
      // 1c0: bipush 5
      // 1c1: ixor
      // 1c2: dup
      // 1c3: dup
      // 1c4: pop2
      // 1c5: ldc2_w -2899704550407756273
      // 1c8: lload 4
      // 1ca: invokedynamic Ö (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IJJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/impl/Module_E15C8D.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cf: astore 3
      // 1d0: ldc2_w -2891324513558673346
      // 1d3: lload 4
      // 1d5: pop2
      // 1d6: pop2
      // 1d7: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1da: ldc2_w -2898265857675695538
      // 1dd: lload 4
      // 1df: invokedynamic ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_E15C8D.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e4: ldc2_w -2898561934081192688
      // 1e7: lload 4
      // 1e9: invokedynamic Ã (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/Module_E15C8D.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ee: fstore 0
      // 1ef: aload 3
      // 1f0: dload 9
      // 1f2: aload 6
      // 1f4: ifnull 221
      // 1f7: dconst_0
      // 1f8: dcmpl
      // 1f9: fload 0
      // 1fa: swap
      // 1fb: ifle 224
      // 1fe: goto 20f
      // 201: ldc2_w -2891711403608174761
      // 204: lload 4
      // 206: pop2
      // 207: pop2
      // 208: checkcast net/minecraft/class_151
      // 20b: invokestatic org/rusherhack/client/impl/Module_E15C8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 20e: athrow
      // 20f: f2d
      // 210: goto 221
      // 213: ldc2_w -2891711403608174761
      // 216: lload 4
      // 218: pop2
      // 219: pop2
      // 21a: checkcast net/minecraft/class_151
      // 21d: invokestatic org/rusherhack/client/impl/Module_E15C8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 220: athrow
      // 221: goto 226
      // 224: fneg
      // 225: f2d
      // 226: ldc2_w -2891324513558673346
      // 229: lload 4
      // 22b: pop2
      // 22c: pop2
      // 22d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 230: ldc2_w -2898265857675695538
      // 233: lload 4
      // 235: invokedynamic ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_E15C8D.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23a: ldc2_w -2898187672362718684
      // 23d: lload 4
      // 23f: invokedynamic Ã (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/Module_E15C8D.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 244: f2d
      // 245: dload 11
      // 247: aload 6
      // 249: ifnull 276
      // 24c: dconst_0
      // 24d: dcmpl
      // 24e: fload 0
      // 24f: swap
      // 250: ifle 279
      // 253: goto 264
      // 256: ldc2_w -2891711403608174761
      // 259: lload 4
      // 25b: pop2
      // 25c: pop2
      // 25d: checkcast net/minecraft/class_151
      // 260: invokestatic org/rusherhack/client/impl/Module_E15C8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 263: athrow
      // 264: f2d
      // 265: goto 276
      // 268: ldc2_w -2891711403608174761
      // 26b: lload 4
      // 26d: pop2
      // 26e: pop2
      // 26f: checkcast net/minecraft/class_151
      // 272: invokestatic org/rusherhack/client/impl/Module_E15C8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 275: athrow
      // 276: goto 27b
      // 279: fneg
      // 27a: f2d
      // 27b: ldc2_w -2898412515269669056
      // 27e: lload 4
      // 280: pop2
      // 281: pop2
      // 282: invokevirtual net/minecraft/class_243.method_1031 (DDD)Lnet/minecraft/class_243;
      // 285: astore 0
      // 286: aload 15
      // 288: ldc2_w -2891324513558673346
      // 28b: lload 4
      // 28d: pop2
      // 28e: pop2
      // 28f: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 292: ldc2_w -2898531120433746863
      // 295: lload 4
      // 297: invokedynamic ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/Module_E15C8D.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29c: ldc2_w -2891324513558673346
      // 29f: lload 4
      // 2a1: pop2
      // 2a2: pop2
      // 2a3: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2a6: ldc2_w -2898265857675695538
      // 2a9: lload 4
      // 2ab: invokedynamic ó (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_E15C8D.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b0: new net/minecraft/class_238
      // 2b3: dup
      // 2b4: aload 3
      // 2b5: aload 0
      // 2b6: invokespecial net/minecraft/class_238.<init> (Lnet/minecraft/class_243;Lnet/minecraft/class_243;)V
      // 2b9: dload 7
      // 2bb: dconst_0
      // 2bc: dup2_x2
      // 2bd: ldc2_w -2899325997153031457
      // 2c0: lload 4
      // 2c2: pop2
      // 2c3: pop2
      // 2c4: invokevirtual net/minecraft/class_238.method_989 (DDD)Lnet/minecraft/class_238;
      // 2c7: ldc2_w -2891867016086908496
      // 2ca: lload 4
      // 2cc: invokedynamic Ã (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_E15C8D.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d1: ldc2_w -2899968713122723864
      // 2d4: lload 4
      // 2d6: pop2
      // 2d7: pop2
      // 2d8: putfield org/rusherhack/client/impl/Module_E15C8D.ҵ Z
      // 2db: return
      // 2dc: dload 9
      // 2de: dconst_0
      // 2df: dcmpl
      // 2e0: ifeq 3ce
      // 2e3: aload 15
      // 2e5: aload 1
      // 2e6: dload 9
      // 2e8: dload 7
      // 2ea: dconst_0
      // 2eb: ldc2_w -2899534994371881059
      // 2ee: lload 4
      // 2f0: invokedynamic Ã (Ljava/lang/Object;Ljava/lang/Object;DDDJJ)Z bsm=org/rusherhack/client/impl/Module_E15C8D.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f5: aload 6
      // 2f7: ifnull 3d2
      // 2fa: goto 30b
      // 2fd: ldc2_w -2891711403608174761
      // 300: lload 4
      // 302: pop2
      // 303: pop2
      // 304: checkcast net/minecraft/class_151
      // 307: invokestatic org/rusherhack/client/impl/Module_E15C8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 30a: athrow
      // 30b: aload 6
      // 30d: ifnull 34b
      // 310: goto 321
      // 313: ldc2_w -2891711403608174761
      // 316: lload 4
      // 318: pop2
      // 319: pop2
      // 31a: checkcast net/minecraft/class_151
      // 31d: invokestatic org/rusherhack/client/impl/Module_E15C8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 320: athrow
      // 321: ifeq 3ce
      // 324: goto 335
      // 327: ldc2_w -2891711403608174761
      // 32a: lload 4
      // 32c: pop2
      // 32d: pop2
      // 32e: checkcast net/minecraft/class_151
      // 331: invokestatic org/rusherhack/client/impl/Module_E15C8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 334: athrow
      // 335: dload 9
      // 337: dload 13
      // 339: dcmpg
      // 33a: goto 34b
      // 33d: ldc2_w -2891711403608174761
      // 340: lload 4
      // 342: pop2
      // 343: pop2
      // 344: checkcast net/minecraft/class_151
      // 347: invokestatic org/rusherhack/client/impl/Module_E15C8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 34a: athrow
      // 34b: aload 6
      // 34d: ifnull 3b5
      // 350: ifge 39b
      // 353: goto 364
      // 356: ldc2_w -2891711403608174761
      // 359: lload 4
      // 35b: pop2
      // 35c: pop2
      // 35d: checkcast net/minecraft/class_151
      // 360: invokestatic org/rusherhack/client/impl/Module_E15C8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 363: athrow
      // 364: dload 9
      // 366: dload 13
      // 368: dneg
      // 369: dcmpl
      // 36a: aload 6
      // 36c: ifnull 3b5
      // 36f: goto 380
      // 372: ldc2_w -2891711403608174761
      // 375: lload 4
      // 377: pop2
      // 378: pop2
      // 379: checkcast net/minecraft/class_151
      // 37c: invokestatic org/rusherhack/client/impl/Module_E15C8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 37f: athrow
      // 380: iflt 39b
      // 383: goto 394
      // 386: ldc2_w -2891711403608174761
      // 389: lload 4
      // 38b: pop2
      // 38c: pop2
      // 38d: checkcast net/minecraft/class_151
      // 390: invokestatic org/rusherhack/client/impl/Module_E15C8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 393: athrow
      // 394: dconst_0
      // 395: dup2
      // 396: dstore 9
      // 398: goto 2de
      // 39b: dload 9
      // 39d: dconst_0
      // 39e: aload 6
      // 3a0: ifnull 3c9
      // 3a3: dcmpl
      // 3a4: goto 3b5
      // 3a7: ldc2_w -2891711403608174761
      // 3aa: lload 4
      // 3ac: pop2
      // 3ad: pop2
      // 3ae: checkcast net/minecraft/class_151
      // 3b1: invokestatic org/rusherhack/client/impl/Module_E15C8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3b4: athrow
      // 3b5: ifle 3c3
      // 3b8: dload 9
      // 3ba: dload 13
      // 3bc: dsub
      // 3bd: dup2
      // 3be: dstore 9
      // 3c0: goto 2de
      // 3c3: dload 9
      // 3c5: dload 13
      // 3c7: dadd
      // 3c8: dup2
      // 3c9: dstore 9
      // 3cb: goto 2de
      // 3ce: dload 11
      // 3d0: dconst_0
      // 3d1: dcmpl
      // 3d2: ifeq 4c0
      // 3d5: aload 15
      // 3d7: aload 1
      // 3d8: dconst_0
      // 3d9: dload 7
      // 3db: dload 11
      // 3dd: ldc2_w -2899534994371881059
      // 3e0: lload 4
      // 3e2: invokedynamic Ã (Ljava/lang/Object;Ljava/lang/Object;DDDJJ)Z bsm=org/rusherhack/client/impl/Module_E15C8D.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e7: aload 6
      // 3e9: ifnull 4c4
      // 3ec: goto 3fd
      // 3ef: ldc2_w -2891711403608174761
      // 3f2: lload 4
      // 3f4: pop2
      // 3f5: pop2
      // 3f6: checkcast net/minecraft/class_151
      // 3f9: invokestatic org/rusherhack/client/impl/Module_E15C8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3fc: athrow
      // 3fd: aload 6
      // 3ff: ifnull 43d
      // 402: goto 413
      // 405: ldc2_w -2891711403608174761
      // 408: lload 4
      // 40a: pop2
      // 40b: pop2
      // 40c: checkcast net/minecraft/class_151
      // 40f: invokestatic org/rusherhack/client/impl/Module_E15C8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 412: athrow
      // 413: ifeq 4c0
      // 416: goto 427
      // 419: ldc2_w -2891711403608174761
      // 41c: lload 4
      // 41e: pop2
      // 41f: pop2
      // 420: checkcast net/minecraft/class_151
      // 423: invokestatic org/rusherhack/client/impl/Module_E15C8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 426: athrow
      // 427: dload 11
      // 429: dload 13
      // 42b: dcmpg
      // 42c: goto 43d
      // 42f: ldc2_w -2891711403608174761
      // 432: lload 4
      // 434: pop2
      // 435: pop2
      // 436: checkcast net/minecraft/class_151
      // 439: invokestatic org/rusherhack/client/impl/Module_E15C8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 43c: athrow
      // 43d: aload 6
      // 43f: ifnull 4a7
      // 442: ifge 48d
      // 445: goto 456
      // 448: ldc2_w -2891711403608174761
      // 44b: lload 4
      // 44d: pop2
      // 44e: pop2
      // 44f: checkcast net/minecraft/class_151
      // 452: invokestatic org/rusherhack/client/impl/Module_E15C8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 455: athrow
      // 456: dload 11
      // 458: dload 13
      // 45a: dneg
      // 45b: dcmpl
      // 45c: aload 6
      // 45e: ifnull 4a7
      // 461: goto 472
      // 464: ldc2_w -2891711403608174761
      // 467: lload 4
      // 469: pop2
      // 46a: pop2
      // 46b: checkcast net/minecraft/class_151
      // 46e: invokestatic org/rusherhack/client/impl/Module_E15C8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 471: athrow
      // 472: iflt 48d
      // 475: goto 486
      // 478: ldc2_w -2891711403608174761
      // 47b: lload 4
      // 47d: pop2
      // 47e: pop2
      // 47f: checkcast net/minecraft/class_151
      // 482: invokestatic org/rusherhack/client/impl/Module_E15C8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 485: athrow
      // 486: dconst_0
      // 487: dup2
      // 488: dstore 11
      // 48a: goto 3d0
      // 48d: dload 11
      // 48f: dconst_0
      // 490: aload 6
      // 492: ifnull 4bb
      // 495: dcmpl
      // 496: goto 4a7
      // 499: ldc2_w -2891711403608174761
      // 49c: lload 4
      // 49e: pop2
      // 49f: pop2
      // 4a0: checkcast net/minecraft/class_151
      // 4a3: invokestatic org/rusherhack/client/impl/Module_E15C8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4a6: athrow
      // 4a7: ifle 4b5
      // 4aa: dload 11
      // 4ac: dload 13
      // 4ae: dsub
      // 4af: dup2
      // 4b0: dstore 11
      // 4b2: goto 3d0
      // 4b5: dload 11
      // 4b7: dload 13
      // 4b9: dadd
      // 4ba: dup2
      // 4bb: dstore 11
      // 4bd: goto 3d0
      // 4c0: dload 9
      // 4c2: dconst_0
      // 4c3: dcmpl
      // 4c4: ifeq 654
      // 4c7: dload 11
      // 4c9: dconst_0
      // 4ca: dcmpl
      // 4cb: aload 6
      // 4cd: ifnull 519
      // 4d0: goto 4e1
      // 4d3: ldc2_w -2891711403608174761
      // 4d6: lload 4
      // 4d8: pop2
      // 4d9: pop2
      // 4da: checkcast net/minecraft/class_151
      // 4dd: invokestatic org/rusherhack/client/impl/Module_E15C8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4e0: athrow
      // 4e1: ifeq 654
      // 4e4: goto 4f5
      // 4e7: ldc2_w -2891711403608174761
      // 4ea: lload 4
      // 4ec: pop2
      // 4ed: pop2
      // 4ee: checkcast net/minecraft/class_151
      // 4f1: invokestatic org/rusherhack/client/impl/Module_E15C8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4f4: athrow
      // 4f5: aload 15
      // 4f7: aload 1
      // 4f8: dload 9
      // 4fa: dload 7
      // 4fc: dload 11
      // 4fe: ldc2_w -2899534994371881059
      // 501: lload 4
      // 503: invokedynamic Ã (Ljava/lang/Object;Ljava/lang/Object;DDDJJ)Z bsm=org/rusherhack/client/impl/Module_E15C8D.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 508: goto 519
      // 50b: ldc2_w -2891711403608174761
      // 50e: lload 4
      // 510: pop2
      // 511: pop2
      // 512: checkcast net/minecraft/class_151
      // 515: invokestatic org/rusherhack/client/impl/Module_E15C8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 518: athrow
      // 519: aload 6
      // 51b: ifnull 548
      // 51e: ifeq 654
      // 521: goto 532
      // 524: ldc2_w -2891711403608174761
      // 527: lload 4
      // 529: pop2
      // 52a: pop2
      // 52b: checkcast net/minecraft/class_151
      // 52e: invokestatic org/rusherhack/client/impl/Module_E15C8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 531: athrow
      // 532: dload 9
      // 534: dload 13
      // 536: dcmpg
      // 537: goto 548
      // 53a: ldc2_w -2891711403608174761
      // 53d: lload 4
      // 53f: pop2
      // 540: pop2
      // 541: checkcast net/minecraft/class_151
      // 544: invokestatic org/rusherhack/client/impl/Module_E15C8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 547: athrow
      // 548: aload 6
      // 54a: ifnull 5b3
      // 54d: ifge 599
      // 550: goto 561
      // 553: ldc2_w -2891711403608174761
      // 556: lload 4
      // 558: pop2
      // 559: pop2
      // 55a: checkcast net/minecraft/class_151
      // 55d: invokestatic org/rusherhack/client/impl/Module_E15C8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 560: athrow
      // 561: dload 9
      // 563: dload 13
      // 565: dneg
      // 566: dcmpl
      // 567: aload 6
      // 569: ifnull 5b3
      // 56c: goto 57d
      // 56f: ldc2_w -2891711403608174761
      // 572: lload 4
      // 574: pop2
      // 575: pop2
      // 576: checkcast net/minecraft/class_151
      // 579: invokestatic org/rusherhack/client/impl/Module_E15C8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 57c: athrow
      // 57d: iflt 599
      // 580: goto 591
      // 583: ldc2_w -2891711403608174761
      // 586: lload 4
      // 588: pop2
      // 589: pop2
      // 58a: checkcast net/minecraft/class_151
      // 58d: invokestatic org/rusherhack/client/impl/Module_E15C8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 590: athrow
      // 591: dconst_0
      // 592: dstore 9
      // 594: dload 11
      // 596: goto 5cb
      // 599: dload 9
      // 59b: dconst_0
      // 59c: aload 6
      // 59e: ifnull 5c6
      // 5a1: dcmpl
      // 5a2: goto 5b3
      // 5a5: ldc2_w -2891711403608174761
      // 5a8: lload 4
      // 5aa: pop2
      // 5ab: pop2
      // 5ac: checkcast net/minecraft/class_151
      // 5af: invokestatic org/rusherhack/client/impl/Module_E15C8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5b2: athrow
      // 5b3: ifle 5c2
      // 5b6: dload 9
      // 5b8: dload 13
      // 5ba: dsub
      // 5bb: dstore 9
      // 5bd: dload 11
      // 5bf: goto 5cb
      // 5c2: dload 9
      // 5c4: dload 13
      // 5c6: dadd
      // 5c7: dstore 9
      // 5c9: dload 11
      // 5cb: dload 13
      // 5cd: dcmpg
      // 5ce: aload 6
      // 5d0: ifnull 639
      // 5d3: ifge 61f
      // 5d6: goto 5e7
      // 5d9: ldc2_w -2891711403608174761
      // 5dc: lload 4
      // 5de: pop2
      // 5df: pop2
      // 5e0: checkcast net/minecraft/class_151
      // 5e3: invokestatic org/rusherhack/client/impl/Module_E15C8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5e6: athrow
      // 5e7: dload 11
      // 5e9: dload 13
      // 5eb: dneg
      // 5ec: dcmpl
      // 5ed: aload 6
      // 5ef: ifnull 639
      // 5f2: goto 603
      // 5f5: ldc2_w -2891711403608174761
      // 5f8: lload 4
      // 5fa: pop2
      // 5fb: pop2
      // 5fc: checkcast net/minecraft/class_151
      // 5ff: invokestatic org/rusherhack/client/impl/Module_E15C8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 602: athrow
      // 603: iflt 61f
      // 606: goto 617
      // 609: ldc2_w -2891711403608174761
      // 60c: lload 4
      // 60e: pop2
      // 60f: pop2
      // 610: checkcast net/minecraft/class_151
      // 613: invokestatic org/rusherhack/client/impl/Module_E15C8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 616: athrow
      // 617: dconst_0
      // 618: dstore 11
      // 61a: dload 9
      // 61c: goto 4c2
      // 61f: dload 11
      // 621: dconst_0
      // 622: aload 6
      // 624: ifnull 64c
      // 627: dcmpl
      // 628: goto 639
      // 62b: ldc2_w -2891711403608174761
      // 62e: lload 4
      // 630: pop2
      // 631: pop2
      // 632: checkcast net/minecraft/class_151
      // 635: invokestatic org/rusherhack/client/impl/Module_E15C8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 638: athrow
      // 639: ifle 648
      // 63c: dload 11
      // 63e: dload 13
      // 640: dsub
      // 641: dstore 11
      // 643: dload 9
      // 645: goto 4c2
      // 648: dload 11
      // 64a: dload 13
      // 64c: dadd
      // 64d: dstore 11
      // 64f: dload 9
      // 651: goto 4c2
      // 654: aload 2
      // 655: dload 11
      // 657: aload 2
      // 658: dload 9
      // 65a: ldc2_w -2892196645100364716
      // 65d: lload 4
      // 65f: pop2
      // 660: pop2
      // 661: invokevirtual org/rusherhack/client/api/events/player/EventMove.setX (D)V
      // 664: ldc2_w -2891455781052943266
      // 667: lload 4
      // 669: pop2
      // 66a: pop2
      // 66b: invokevirtual org/rusherhack/client/api/events/player/EventMove.setZ (D)V
      // 66e: return
   }

   @Subscribe
   private void Ѭ(EventInputTick param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_E15C8D.a J
      // 03: ldc2_w 49816239011154
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -7264486204209903994
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 1
      // 18: ldc2_w -7263337561013139345
      // 1b: lload 2
      // 1c: pop2
      // 1d: pop2
      // 1e: getfield org/rusherhack/client/impl/Module_E15C8D.Ҩ Lorg/rusherhack/core/setting/BooleanSetting;
      // 21: ldc2_w -7262225747904399496
      // 24: lload 2
      // 25: pop2
      // 26: pop2
      // 27: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2a: checkcast java/lang/Boolean
      // 2d: ldc2_w -7263784886125655522
      // 30: lload 2
      // 31: pop2
      // 32: pop2
      // 33: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 36: aload 4
      // 38: ifnull 68
      // 3b: ifeq 95
      // 3e: goto 4e
      // 41: ldc2_w -7264653964567297113
      // 44: lload 2
      // 45: pop2
      // 46: pop2
      // 47: checkcast net/minecraft/class_151
      // 4a: invokestatic org/rusherhack/client/impl/Module_E15C8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4d: athrow
      // 4e: aload 1
      // 4f: ldc2_w -7263904152131302632
      // 52: lload 2
      // 53: pop2
      // 54: pop2
      // 55: getfield org/rusherhack/client/impl/Module_E15C8D.ҵ Z
      // 58: goto 68
      // 5b: ldc2_w -7264653964567297113
      // 5e: lload 2
      // 5f: pop2
      // 60: pop2
      // 61: checkcast net/minecraft/class_151
      // 64: invokestatic org/rusherhack/client/impl/Module_E15C8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 67: athrow
      // 68: ifeq 95
      // 6b: aload 0
      // 6c: ldc2_w -7266213497133128067
      // 6f: lload 2
      // 70: pop2
      // 71: pop2
      // 72: invokevirtual org/rusherhack/client/api/events/client/input/EventInputTick.getInput ()Lorg/rusherhack/client/api/utils/objects/PlayerInput$Builder;
      // 75: bipush 2
      // 76: bipush 3
      // 77: ixor
      // 78: dup
      // 79: dup
      // 7a: pop2
      // 7b: ldc2_w -7264726330144038209
      // 7e: lload 2
      // 7f: pop2
      // 80: pop2
      // 81: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput$Builder.sneak (Z)Lorg/rusherhack/client/api/utils/objects/PlayerInput$Builder;
      // 84: pop
      // 85: goto 95
      // 88: ldc2_w -7264653964567297113
      // 8b: lload 2
      // 8c: pop2
      // 8d: pop2
      // 8e: checkcast net/minecraft/class_151
      // 91: invokestatic org/rusherhack/client/impl/Module_E15C8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 94: athrow
      // 95: return
   }

   @Override
   public void onDisable() {
      long var1 = a ^ 87735692011573L;
      int var10002 = 5 >> 3;
      boolean var10004 = true;
      long var4 = -4154696733667766118L;
      this.Ӷ = (boolean)var10002;
      long var3 = -4155116916492347777L;
      this.ҵ = (boolean)var10002;
   }

   @Subscribe(
      priority = -69
   )
   public void О(EventMove var1) {
      long var2 = a ^ 123846382070564L;
      int var10001 = 3 & 4;
      boolean var10003 = true;
      long var10002 = 4992011786302281070L;
      this.ҵ = (boolean)var10001;
      long var6 = 4997304781664574136L;
      class_746 var7 = d<"ó">(Globals.mc, 4990348040290597064L, var2);
      long var10004 = 4997351544823727589L;
      var10004 = 4990333381545863438L;
      Boolean var8 = (Boolean)this.ʁ.getValue();
      var10004 = 4992108022693614696L;
      d<"Ã">(this, var7, var1, var8, 4991289714630340962L, var2);
   }

   @Subscribe
   private void ɦ(C_3EE415 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_E15C8D.a J
      // 003: ldc2_w 97035506906904
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 1829914209245611212
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 1
      // 018: ldc2_w 1835950076521549751
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/client/impl/Module_E15C8D.Ӷ Z
      // 021: aload 4
      // 023: ifnull 0fa
      // 026: ifeq 0db
      // 029: goto 039
      // 02c: ldc2_w 1829788266787029485
      // 02f: lload 2
      // 030: pop2
      // 031: pop2
      // 032: checkcast net/minecraft/class_151
      // 035: invokestatic org/rusherhack/client/impl/Module_E15C8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 038: athrow
      // 039: aload 1
      // 03a: ldc2_w 1836088377421269330
      // 03d: lload 2
      // 03e: pop2
      // 03f: pop2
      // 040: getfield org/rusherhack/client/impl/Module_E15C8D.ҵ Z
      // 043: aload 4
      // 045: ifnull 0fa
      // 048: goto 058
      // 04b: ldc2_w 1829788266787029485
      // 04e: lload 2
      // 04f: pop2
      // 050: pop2
      // 051: checkcast net/minecraft/class_151
      // 054: invokestatic org/rusherhack/client/impl/Module_E15C8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 057: athrow
      // 058: ifeq 0db
      // 05b: goto 06b
      // 05e: ldc2_w 1829788266787029485
      // 061: lload 2
      // 062: pop2
      // 063: pop2
      // 064: checkcast net/minecraft/class_151
      // 067: invokestatic org/rusherhack/client/impl/Module_E15C8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 06a: athrow
      // 06b: aload 0
      // 06c: ldc2_w 1835763363451178738
      // 06f: lload 2
      // 070: pop2
      // 071: pop2
      // 072: invokevirtual org/rusherhack/client/impl/events/game/C_B136F3.Ŷ ()Lnet/minecraft/class_304;
      // 075: ldc2_w 1830105060555425412
      // 078: lload 2
      // 079: pop2
      // 07a: pop2
      // 07b: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 07e: ldc2_w 1830644311536839029
      // 081: lload 2
      // 082: pop2
      // 083: pop2
      // 084: getfield net/minecraft/class_310.field_1690 Lnet/minecraft/class_315;
      // 087: ldc2_w 1836169008737634221
      // 08a: lload 2
      // 08b: pop2
      // 08c: pop2
      // 08d: getfield net/minecraft/class_315.field_1867 Lnet/minecraft/class_304;
      // 090: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 093: aload 4
      // 095: ifnull 0fa
      // 098: goto 0a8
      // 09b: ldc2_w 1829788266787029485
      // 09e: lload 2
      // 09f: pop2
      // 0a0: pop2
      // 0a1: checkcast net/minecraft/class_151
      // 0a4: invokestatic org/rusherhack/client/impl/Module_E15C8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0a7: athrow
      // 0a8: ifeq 0db
      // 0ab: goto 0bb
      // 0ae: ldc2_w 1829788266787029485
      // 0b1: lload 2
      // 0b2: pop2
      // 0b3: pop2
      // 0b4: checkcast net/minecraft/class_151
      // 0b7: invokestatic org/rusherhack/client/impl/Module_E15C8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ba: athrow
      // 0bb: aload 0
      // 0bc: bipush 3
      // 0bd: bipush 2
      // 0be: ishr
      // 0bf: bipush 1
      // 0c0: dup
      // 0c1: pop2
      // 0c2: ldc2_w 1835638458568696466
      // 0c5: lload 2
      // 0c6: pop2
      // 0c7: pop2
      // 0c8: invokevirtual org/rusherhack/client/impl/events/game/C_3EE415.Ļ (Z)V
      // 0cb: goto 0db
      // 0ce: ldc2_w 1829788266787029485
      // 0d1: lload 2
      // 0d2: pop2
      // 0d3: pop2
      // 0d4: checkcast net/minecraft/class_151
      // 0d7: invokestatic org/rusherhack/client/impl/Module_E15C8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0da: athrow
      // 0db: aload 1
      // 0dc: ldc2_w 1835504881308191269
      // 0df: lload 2
      // 0e0: pop2
      // 0e1: pop2
      // 0e2: getfield org/rusherhack/client/impl/Module_E15C8D.Ҩ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0e5: ldc2_w 1836643080773039410
      // 0e8: lload 2
      // 0e9: pop2
      // 0ea: pop2
      // 0eb: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0ee: checkcast java/lang/Boolean
      // 0f1: ldc2_w 1836253893515839572
      // 0f4: lload 2
      // 0f5: pop2
      // 0f6: pop2
      // 0f7: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0fa: aload 4
      // 0fc: ifnull 12c
      // 0ff: ifeq 1a4
      // 102: goto 112
      // 105: ldc2_w 1829788266787029485
      // 108: lload 2
      // 109: pop2
      // 10a: pop2
      // 10b: checkcast net/minecraft/class_151
      // 10e: invokestatic org/rusherhack/client/impl/Module_E15C8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 111: athrow
      // 112: aload 1
      // 113: ldc2_w 1836088377421269330
      // 116: lload 2
      // 117: pop2
      // 118: pop2
      // 119: getfield org/rusherhack/client/impl/Module_E15C8D.ҵ Z
      // 11c: goto 12c
      // 11f: ldc2_w 1829788266787029485
      // 122: lload 2
      // 123: pop2
      // 124: pop2
      // 125: checkcast net/minecraft/class_151
      // 128: invokestatic org/rusherhack/client/impl/Module_E15C8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 12b: athrow
      // 12c: aload 4
      // 12e: ifnull 191
      // 131: ifeq 1a4
      // 134: goto 144
      // 137: ldc2_w 1829788266787029485
      // 13a: lload 2
      // 13b: pop2
      // 13c: pop2
      // 13d: checkcast net/minecraft/class_151
      // 140: invokestatic org/rusherhack/client/impl/Module_E15C8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 143: athrow
      // 144: aload 0
      // 145: aload 4
      // 147: ifnull 195
      // 14a: goto 15a
      // 14d: ldc2_w 1829788266787029485
      // 150: lload 2
      // 151: pop2
      // 152: pop2
      // 153: checkcast net/minecraft/class_151
      // 156: invokestatic org/rusherhack/client/impl/Module_E15C8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 159: athrow
      // 15a: ldc2_w 1835763363451178738
      // 15d: lload 2
      // 15e: pop2
      // 15f: pop2
      // 160: invokevirtual org/rusherhack/client/impl/events/game/C_B136F3.Ŷ ()Lnet/minecraft/class_304;
      // 163: ldc2_w 1830105060555425412
      // 166: lload 2
      // 167: pop2
      // 168: pop2
      // 169: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 16c: ldc2_w 1830644311536839029
      // 16f: lload 2
      // 170: pop2
      // 171: pop2
      // 172: getfield net/minecraft/class_310.field_1690 Lnet/minecraft/class_315;
      // 175: ldc2_w 1830071091393555759
      // 178: lload 2
      // 179: pop2
      // 17a: pop2
      // 17b: getfield net/minecraft/class_315.field_1832 Lnet/minecraft/class_304;
      // 17e: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 181: goto 191
      // 184: ldc2_w 1829788266787029485
      // 187: lload 2
      // 188: pop2
      // 189: pop2
      // 18a: checkcast net/minecraft/class_151
      // 18d: invokestatic org/rusherhack/client/impl/Module_E15C8D.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 190: athrow
      // 191: ifeq 1a4
      // 194: aload 0
      // 195: bipush 3
      // 196: bipush 1
      // 197: ishr
      // 198: dup
      // 199: dup
      // 19a: pop2
      // 19b: ldc2_w 1835638458568696466
      // 19e: lload 2
      // 19f: pop2
      // 1a0: pop2
      // 1a1: invokevirtual org/rusherhack/client/impl/events/game/C_3EE415.Ļ (Z)V
      // 1a4: return
   }

   static {
      b();
      long var0 = a ^ 33339794958707L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[7];
      int var7 = 0;
      String var6 = "Jãc ²ÅsVÿ\u001aP{Üc7ZhG¤Ô±NÝ\u000f$`Ü&U¶rö¢ësôfPøÙ))¢©§\u0087\u0093ü>8\u0090³\u0094·rNb$ìhÎ\u009cÞÔ8\u0086\u001d\u0007ê\u0098\u001fVnp\u008dZÙÕ\u0011E¨\u00ad'Ú÷l\u009d\u0003½\u0082ù^Ï×[»K¹?\u0090Ö\u009a÷ÍØaRðòý&$Ø$\u009d\u0094+lÆ\u0089\n`zn½>g\u0098m*O\u0096\r5\u0082AE\u009dÎ\u0003wöM:\u0083G\u0002iÈ\u0005§¥ªô|ZIÒ¤ònÁ\u008eÇ\u0099\\\u008dò Û\u009d\u0006S§4D\u0010tê¾m-W\fÞ\u008cDÚ\u009dý\u0002\u0099\u008fp\u0084ûî÷¾\u0010¬á\u001c»*\u001cWì\u007fp8Ð\"È\u0089\u0006Æ§\u00107\u0094·4¨gåIéx(ø\u0097£\u0019\u0084 ²RÒ,\u0018c²º$\u0088¸hta;\u008eÏxlöÊ\u008b,\u001dq{iÏ\u001cs¹;";
      int var8 = "Jãc ²ÅsVÿ\u001aP{Üc7ZhG¤Ô±NÝ\u000f$`Ü&U¶rö¢ësôfPøÙ))¢©§\u0087\u0093ü>8\u0090³\u0094·rNb$ìhÎ\u009cÞÔ8\u0086\u001d\u0007ê\u0098\u001fVnp\u008dZÙÕ\u0011E¨\u00ad'Ú÷l\u009d\u0003½\u0082ù^Ï×[»K¹?\u0090Ö\u009a÷ÍØaRðòý&$Ø$\u009d\u0094+lÆ\u0089\n`zn½>g\u0098m*O\u0096\r5\u0082AE\u009dÎ\u0003wöM:\u0083G\u0002iÈ\u0005§¥ªô|ZIÒ¤ònÁ\u008eÇ\u0099\\\u008dò Û\u009d\u0006S§4D\u0010tê¾m-W\fÞ\u008cDÚ\u009dý\u0002\u0099\u008fp\u0084ûî÷¾\u0010¬á\u001c»*\u001cWì\u007fp8Ð\"È\u0089\u0006Æ§\u00107\u0094·4¨gåIéx(ø\u0097£\u0019\u0084 ²RÒ,\u0018c²º$\u0088¸hta;\u008eÏxlöÊ\u008b,\u001dq{iÏ\u001cs¹;"
         .length();
      char var5 = 16;
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var6.substring(++var12, var12 + var5);
         byte var10001 = -1;

         while (true) {
            byte[] var10 = var2.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = a(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var19;
                  if ((var12 += var5) >= var8) {
                     b = var9;
                     c = new String[7];
                     return;
                  }

                  var5 = var6.charAt(var12);
                  break;
               default:
                  var9[var7++] = var19;
                  if ((var12 += var5) < var8) {
                     var5 = var6.charAt(var12);
                     continue label27;
                  }

                  var6 = "/\u007fÐ\u0005ÑZÀ\u008e\u0007t\u000f\u0013\u0090\u00877'\u0010évÒ\u0087°Î ¥;ËËbÔÝ\rY";
                  var8 = "/\u007fÐ\u0005ÑZÀ\u008e\u0007t\u000f\u0013\u0090\u00877'\u0010évÒ\u0087°Î ¥;ËËbÔÝ\rY".length();
                  var5 = 16;
                  var12 = -1;
            }

            var13 = var6.substring(++var12, var12 + var5);
            var10001 = 0;
         }
      }
   }

   private static class_151 a(class_151 var0) {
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

   private static String c(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 14414;
      if (c[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])e.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               e.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/Module_E15C8D", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = b[var5].getBytes("ISO-8859-1");
         c[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return c[var5];
   }

   private static Object c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = c(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/Module_E15C8D" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int C(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (g[var4] != null) {
         return var4;
      } else {
         Object var5 = f[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 48;
               case 1 -> 55;
               case 2 -> 28;
               case 3 -> 18;
               case 4 -> 30;
               case 5 -> 43;
               case 6 -> 36;
               case 7 -> 61;
               case 8 -> 20;
               case 9 -> 32;
               case 10 -> 10;
               case 11 -> 21;
               case 12 -> 40;
               case 13 -> 42;
               case 14 -> 50;
               case 15 -> 53;
               case 16 -> 17;
               case 17 -> 37;
               case 18 -> 27;
               case 19 -> 8;
               case 20 -> 0;
               case 21 -> 15;
               case 22 -> 51;
               case 23 -> 63;
               case 24 -> 22;
               case 25 -> 2;
               case 26 -> 11;
               case 27 -> 41;
               case 28 -> 26;
               case 29 -> 34;
               case 30 -> 24;
               case 31 -> 16;
               case 32 -> 44;
               case 33 -> 47;
               case 34 -> 25;
               case 35 -> 14;
               case 36 -> 46;
               case 37 -> 9;
               case 38 -> 7;
               case 39 -> 56;
               case 40 -> 58;
               case 41 -> 33;
               case 42 -> 6;
               case 43 -> 54;
               case 44 -> 45;
               case 45 -> 38;
               case 46 -> 57;
               case 47 -> 13;
               case 48 -> 35;
               case 49 -> 1;
               case 50 -> 62;
               case 51 -> 49;
               case 52 -> 60;
               case 53 -> 31;
               case 54 -> 29;
               case 55 -> 59;
               case 56 -> 4;
               case 57 -> 52;
               case 58 -> 3;
               case 59 -> 39;
               case 60 -> 19;
               case 61 -> 12;
               case 62 -> 5;
               default -> 23;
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

            g[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      f[0] = "TU$?VMHO&cLYXLmrHQ^I7?MUKKmÙ";
      f[1] = boolean.class;
      g[1] = "java/lang/Boolean";
      f[2] = "X\u007f\u001e'\u0016aDe\u001c{\fuTfWj\b}Rc\r'\ryGaWl\u0012qYy\n'\u0003uZhWM";
      f[3] = void.class;
      g[3] = "java/lang/Void";
      f[4] = "kn(>'>wt*b=*gwas9\"ar;><&tpau#.jh<>2*iya֖";
      f[5] = "\u0004\u001fFU\f1\u0004\u001fQ\t\u0000>\u001eTQ\u0017\u0000+\u0019%\u0001KU";
      f[6] = "/\b^o3=3\u0012\\3))#\u0011\u0017\".:%TJ$5<)\u0014^o\u0012-4\u000eP/&";
      f[7] = "x-@H[\u0001s\"Q\u0007:\u000fx)U]";
      f[8] = "\bQ\u001e\u000e!\u0006\bQ\tR-\t\u0012\u001a\tL-\u001c\u0015kY\u0011|";
      f[9] = "\u0005\u0001fy?\r\u0005\u0001q%3\u0002\u001fJq;3\u0017\u0018;!fg";
      f[10] = "IZ[C\nWBUJ\ffTLWHCJ";
      f[11] = "@_\u0017\n\r\b\\E\u0015V\u0017\u001cLF^G\u0013\u0014JC\u0004\n\u0016\u0010_A^Ŕ";
      f[12] = "DZL2IxmcP(K$ww@+\u00005pdFn]3kbJ.IxLsW4G8x-";
      f[13] = "\u000b\u0000d;Mq\u0017\u001afgWe\u0007\u0019-vSm\u0001\u001cw;^t\r\\DyPf\u0005\u001ep";
      f[14] = "\u00031[\bu&\u001f+YTo2\u000f(\u0012Eh!\tmOCs'\u0005-[\bE<\u0003/YGi\u0000\t7HOi4";
      f[15] = "OKcoW'OKt3[(U\u0000t-[=Rq&t\u000b";
      f[16] = "W48\u0016%\u0018W4/J)\u0017M\u007f/T)\u0002J\u000e~\u000bp";
      f[17] = double.class;
      g[17] = "java/lang/Double";
      f[18] = "\u0012<1b{0\u0012<&>w?\bw& w*\u000f\u0006t~/n";
      f[19] = "Q'N\u0014f\u000fQ'YHj\u0000KlYVj\u0015L\u001d\f\t3";
      f[20] = "5Sj)*'5S}u&(/\u0018}k&=(i)3q";
      f[21] = "y9{qs4e#y-i u 2<m(s%hq`1\u007fey)d/b82/m o.nqD7s%h\u0012n7s";
      f[22] = "\u001ce\u0000|1M\u0000\u007f\u0002 +Y\u0010|I1/Q\u0016y\u0013|\"H\u001a9\u0012&*T\u00009\b0)]\u0010c\u0014|\u0013T\u0012n\u0002 \nV\u0003b\u0013v\u0001M\u001a{\u000371";
      f[23] = ">`'\u0006A\t\"z%Z[\u001d2ynK_\u00154|4\u0006R\f8<%^V\u0012%anK_\u00154|4\u0006Z\u0012!g4\u0006v\n4|4a]\f$f\u0014AP\u0017";
      f[24] = "i3\u001bA&m@\n\u0007[$1Z\u001e\u0017Xo ]\r\u0011\u001d2&F\u000b\u001d]&ma\u001a\u0000G(-UD";
      f[25] = "\u0003+\u0006S\u0010e\u001f1\u0004\u000f\nq\u000f2O\u001e\u000ey\t7\u0015S\u0003`\u0005w\u0007\u0018\u0003d\u0019+\u0004S\u000f\u007f\b,\r\u0018L]\u0003=\u0014\u0011\u0007S\r-\u0004\u001a\rb\u0015";
      f[26] = "\u0012A-:KD\u000e[/fQP\u001eXdwVC\u0018\u001d(}WUSq#z]|\u001c]+s\\C?R9q";
      f[27] = "}\u001b@O}*v\u0014Q\u0000\u00002e\u0013XI";
      f[28] = "US\u0002\u000b\u0005dII\u0000W\u001fpYJKF\u001bx_O\u0011\u000b\u0016aS\u000f\u0003@\u0016eOS\u0000\u000b\u001a~^T\t@Y\\UE\u0010I\u0012";
      f[29] = "hl\u0005]\u0007]AU\u0019G\u0005\u0001[A\tDN\u0010\\R\u000f\u0001\u0013\u0016GT\u0003A\u0007]`E\u001e[\t\u001dT\u001b";
      f[30] = "\"We(dO>Mgt~[.N,ezS(Kv(wJ$\u000bpcx^(W,Bd[:hmbs";
      f[31] = float.class;
      g[31] = "java/lang/Float";
      f[32] = "ePG\\qEePP\u0000}J\u007f\u001bP\u001e}_xj\u0001F/";
      f[33] = "Rdj!\u0015\u0003N~h}\u000f\u0017^}#l\u000b\u001fXxy!ѱ";
      f[34] = "9w1C-<9w&\u001f!3#<&\u0001!&$Mt^pl";
      f[35] = int.class;
      g[35] = "java/lang/Integer";
      f[36] = "\"CJ-Wy>YHqMm.Z\u0003`Ie(_Y-D|$\u001fHu@b9B\u0003sIm4T_-`z(_YNJz(\u0015`lPb9";
      f[37] = "(;'\u0006gF{kg\u0000\u001b\u0010x;L\u001cq\"y+k\u0000}\u0016oWt\u001bx\u001bh9k_*\u0007\u0014m']wD\u007f8~\u001e*y";
      f[38] = "A\u0004!\u001aG-@\u0018b\u0002!\rf7\u0017-l\u000e}i:\u0005Z:G\f;\u0019\u0019\"";
      f[39] = "\u0011d\b!6gG,\u0017OŖ\u001eIgP(bc@&\fr";
      f[40] = ";\u0002\u0011x\\\"hRQ~ rj\u0012\u007fvD`jn\u001c!Or;QA&L!\u0007";
      f[41] = "a$Ty\u001d\u000ba&\n!c\u0015=3S(4Bcd\u000bD\u000e\u0011$cR*\n\u0012ab";
      f[42] = ":fW47.>e\u00125R%:pOn>\u0017n3\u00119h@26Qwi\"+7C4R";
      f[43] = "o\u001a\u000bTQJ?\u0011\u001fDn\u0019z\\\rQ\u0015t>\u001f\u000bZRKc\u0018\b\tn\u000f;S\tN\t\u001fq]d";
      f[44] = "d=+\u0012t'`>n\u0013\u0011,d+3H}\u001e0hm\u001f(Ilm-Q*+ul?\u0012\u0011";
      f[45] = "FZ*%8\u000bFXt}F\u0015\u001aM-t\u0011BE\u0010v\u0018*\u0000\u001f\u0010$t*\u0004B\u001f";
      f[46] = "*f=J5\rzm)Z\nV+!2Lfd|ab\u0011:3=e FqT-/.+";
      f[47] = "\u0010IN\u0017y\u0015KY]E\u0016\u0017\u0018HB\u001bz%L\f\u0019E\u0016\u0019N\r\u0013\u001a(\t\t_Z|}IL\u0005DBm\u000e\u001eL\"\u0017-KDR\u001c\u0007j\u0019\r4G\u0001z\u0019\u001aS\u001c\u0011iKu";
      f[48] = "JJ.>fx\u001c\u00021Pұ\u0001\u0000K9=wf\u0010\u00017";
      f[49] = "<TKLRv~OGC+&cAQ_|q2\u0012\n3\u0010)=PM]S+s\\";
      f[50] = "F\u001f~c|gG\u0010vy\u001dt\u001e\u0019~htx'\u0017~xp\u001e\u0002Fhhfy\u0012\ff\u0005";
      f[51] = "\u0018\u0004\u001a\u0003:\u000eG\r\u0010\u0019E@y\t\u0004E<\u001dHV\u0002\u0018=l\u0018\u0011C\u00024]G\u0017\u001e\u0003E";
      f[52] = "\b\u0019P_8{\u0011\u001e^\u0019@f\u0007\u0016]\u0019<q\u0010\"Q\u001e<}\f\u0016Gb#f\t\u001b@\f<\"[\u0007<Xp \u0006DW\r)c[y";
      f[53] = "Z>\nkt)\fv\u0015\u0005ŎPZ>\nkt)\fv\u0015";
      f[54] = "\u001e2+=vVHz4SӢ/T3<>gHDy2";
      f[55] = "MK\u0002lx:IHGm\u001d1M]\u001a6q\u0003\u001f\u001aCa,TE\\\u0016:r3\u001eL\u0005h\u001d";
      f[56] = "CY\n\u001e\u0019V\u0015\u0011\u0015pӓ/\u001bZR\u0017MR\u0012\u001b\u000eM";
      f[57] = "~)h`%\f4h>eFćDkk*+O#{!$F\u000et,?e-[-obX";
      f[58] = "3\u001d\rn:\n)^\u001biE\b4]\u0001j):h\u0011P\r.V`\u0010\u00073>\u00112Yaf~ThG_v9\u0006!!\n6|\\?\u001f\u001aq.\u0015YK]a&\u0012>Q\u001ew!m";
      f[59] = "\u0005\u00191\u0004HuWUlX#ŷ>\u0013`W_qPPb\u0019S\t";
      f[60] = "=%c[P)*g\u007f\u001b7Ư[xxM\\y<#h^\u000e\u0016>`iJXqepz\u00187p&y<SX{9$5!Pwgl}\u001aX-'`\u0005DJz0rb\u001fZib\u001d";
      f[61] = ":1_F\u0015\u001d;>W\\t\u001al4FM3\n\u0005+\u0003R\u0019\u001fb;I\\t[d4]A\rZk<G ";
      f[62] = "lZg*%y:\u0012xDѬ\u00001Xm%p>aSy5Om>\n~}/cb\u0019gD48/\u000ey#$r!c8tsl`\bm-01]";
      f[63] = "\u001cA\ni\u000bHJ\t\u0015\u0007ȟ1AC\u0000f^\u000f\u0011H\u0014vaZ\u0016A^a_JQ\u0013\u0017\u0007\n\n\u0014I\t9\u001aMF\u0000olZ\b\u001c\u001eQ|\u001dZUx\u0014?\u0013\\V\u001f\u0004u\u001d1";
      f[64] = "}R\tF[[tNH\u00044\nhOx\u0019H\u0004yB5\u0013\u000f\nd\f\u000bC\u0004\u001et3";
      f[65] = "^a-ci~P=>zPq^~\u0016\u001f;%\n3\"!+bXzD";
      f[66] = "hQ#\u0014\u0004s8Z7\u0004;(i\u0016,\u0012W\u001a9ZvD;'8\u0006/\n\\={\u0010(u";
      f[67] = "C\u001fbQR>C\u001d<\t, \u001f\be\u0000{w@T9l\u00126\u0000\u001axRP-\f\u0015";
      f[68] = "8\u001a\u000fZ\u0001anR\u00104ˢ\u0018`\u0019WSUeiX\u000b\t";
      f[69] = "\r\u001c\u007fd#V\u0003@l}\u001aY\r\u0003F\u0018q\rYNp&aJ\u000b\u0007\u0016";
      f[70] = "}%Is<G+mV\u001dτ>%&\u0011zhC,gM ";
      f[71] = "6\u0002bOA\u001a8^qVx\u00016\u001d[3\u0013AbPm\r\u0003\u00060\u0019\u000b\tHF7\\`\\\u0011\u0005ja";
      f[72] = "9=chj0rlbx\u0001Ê\t7|dc}g(86\u007f\u0001";
      f[73] = "Dh\u0005=\u001d\u0010J4\u0016$$\u000bDw>AOK\u0010:\n\u007f_\fBsl{\u0014LE6\u0007.M\u000f\u0018\u000b";
      f[74] = "r\rjk6\u00010\u0016fdOQ-\u0018px\u0018\u0006|N.\u0014t^s\tlz7\\=\u0005";
      f[75] = "\u0006&\f\u0012_E\r\u007fM\u00116\u001f\\F\u000e\u0019UGI6\u000e\u001b\u000b\u001f";
      f[76] = "1G\f\r\u000111CQ\u0002l80@\bZ\u0000\nm\u0001X\u0002l1fS\t\u0002RamG\u0019=\u0006a1_\u0017Z\u001c\"'XhFT/0G\u000fV\u001e!]";
      f[77] = ",G)b\u0003\u0003\"\u001b:{:\f,X\u0011\u001eQXx\u0015& A\u001f*\\@";
      f[78] = "\u0012\u0010VLr\bDXI\"qqJLJC)\u001c\u0019R\u000f^\u0018\u0018FPR\u0013uKX\u0015O\"";
      f[79] = "4ip}V(dxrc7=<z%x7=be!`P-(kLuIz<v\"%Xx\"\u0017";
      f[80] = "\u0011 \u001f\u0015bY\u000e!\u000bD\u0007\u001cr=\u001dD~ACb\u001b\u0019\u007f0\u0013%Z\u0003v\u0001L#\u0007\u0002\u0007";
      f[81] = "6Ce[\u000e2)\u001diC3f4\u0007\u0015]Kt%{:E\u000fo8\u0015jT\rqY";
   }

   private static Class D(long var0, long var2) {
      Class var5 = null;
      int var4 = C(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4]);
            f[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field o(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field p(Class var0, String var1, Class var2) {
      Field var3 = o(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = p(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field E(long var0, long var2) {
      int var4 = C(var0, var2);
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = g[var4];
         int var7 = var6.indexOf(8);
         Class var8 = D(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = D(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = o(var12, var10, var11);
            if (var13 != null) {
               f[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = p(var14[var15], var10, var11);
                  if (var13 != null) {
                     f[var4] = var13;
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
               var12 = D(526015352346664L, 0L);
            }
         }
      }
   }

   private static Method o(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method p(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = o(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = p(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method F(long var0, long var2) {
      int var4 = C(var0, var2);
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = g[var4];
         int var7 = var6.indexOf(8);
         Class var8 = D(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = D(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = o(var23, var10, var15, var13, var14);
            if (var26 != null) {
               f[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = D(526015352346664L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = p(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     f[var4] = var19;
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
               var23 = D(526015352346664L, 0L);
            }
         }
      }
   }

   private static MethodHandle h(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 243 && var8 != 202 && var8 != 234 && var8 != 163) {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 195) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 214) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 243) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 202) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 234) {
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

   private static Object h(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = h(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("h".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/Module_E15C8D" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
