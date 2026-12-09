package org.rusherhack.client.impl;

import java.awt.Color;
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
import java.util.function.BooleanSupplier;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_11659;
import net.minecraft.class_1297;
import net.minecraft.class_151;
import org.rusherhack.client.api.events.render.EventRenderEntity;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NullSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Module_45F40C extends ToggleableModule {
   private final Setting_68FECE Ԏ;
   private final BooleanSetting Ƽ;
   private final EnumSetting<Enum_BB40E5> ĭ;
   private final ColorSetting î;
   private final NullSetting ί;
   public static Module_45F40C Ρ;
   private final NumberSetting<Integer> ƚ;
   private final EnumSetting<Enum_AB86CB> ă;
   private static final long a = C_D10D50.a(8852140547959883608L, 5869040323325967299L, MethodHandles.lookup().lookupClass()).a(86977923074016L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map i;
   private static final Object[] j = new Object[81];
   private static final String[] k = new String[81];

   private boolean Ђ(class_1297 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_45F40C.a J
      // 03: ldc2_w 72634935545080
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -5797016626681782084
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_1796C2.Շ ()Ljava/lang/String;
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 0
      // 18: ifnull 6e
      // 1b: aload 1
      // 1c: ldc2_w -5796377011554926268
      // 1f: lload 2
      // 20: pop2
      // 21: pop2
      // 22: getfield org/rusherhack/client/impl/Module_45F40C.Ԏ Lorg/rusherhack/client/impl/Setting_68FECE;
      // 25: aload 0
      // 26: ldc2_w -5795842663524287809
      // 29: lload 2
      // 2a: pop2
      // 2b: pop2
      // 2c: checkcast net/minecraft/class_1297
      // 2f: invokevirtual org/rusherhack/client/impl/Setting_68FECE.f (Lnet/minecraft/class_1297;)Z
      // 32: aload 4
      // 34: ifnull 72
      // 37: goto 47
      // 3a: ldc2_w -5795252549830042145
      // 3d: lload 2
      // 3e: pop2
      // 3f: pop2
      // 40: checkcast net/minecraft/class_151
      // 43: invokestatic org/rusherhack/client/impl/Module_45F40C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 46: athrow
      // 47: ifeq 6e
      // 4a: goto 5a
      // 4d: ldc2_w -5795252549830042145
      // 50: lload 2
      // 51: pop2
      // 52: pop2
      // 53: checkcast net/minecraft/class_151
      // 56: invokestatic org/rusherhack/client/impl/Module_45F40C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 59: athrow
      // 5a: bipush 5
      // 5b: bipush 2
      // 5c: ishr
      // 5d: dup
      // 5e: dup
      // 5f: pop2
      // 60: ireturn
      // 61: ldc2_w -5795252549830042145
      // 64: lload 2
      // 65: pop2
      // 66: pop2
      // 67: checkcast net/minecraft/class_151
      // 6a: invokestatic org/rusherhack/client/impl/Module_45F40C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6d: athrow
      // 6e: bipush 0
      // 6f: bipush 1
      // 70: dup
      // 71: pop2
      // 72: ireturn
   }

   @Subscribe(
      stage = Stage.ON
   )
   private void ʟ(EventRenderEntity param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_45F40C.a J
      // 03: ldc2_w 40164154914509
      // 06: lxor
      // 07: lstore 2
      // 08: aload 0
      // 09: astore 5
      // 0b: ldc2_w 1565487539031038601
      // 0e: lload 2
      // 0f: pop2
      // 10: pop2
      // 11: invokestatic org/rusherhack/client/impl/Module_1796C2.Շ ()Ljava/lang/String;
      // 14: aload 1
      // 15: ldc2_w 1560371972907065995
      // 18: lload 2
      // 19: pop2
      // 1a: pop2
      // 1b: invokevirtual org/rusherhack/client/api/events/render/EventRenderEntity.getEntity ()Lnet/minecraft/class_1297;
      // 1e: astore 0
      // 1f: astore 4
      // 21: aload 5
      // 23: aload 0
      // 24: aload 4
      // 26: ifnull 5b
      // 29: ldc2_w 1565609311592725514
      // 2c: lload 2
      // 2d: pop2
      // 2e: pop2
      // 2f: checkcast net/minecraft/class_1297
      // 32: invokevirtual org/rusherhack/client/impl/Module_45F40C.Ђ (Lnet/minecraft/class_1297;)Z
      // 35: ifeq 81
      // 38: goto 48
      // 3b: ldc2_w 1560011331809290218
      // 3e: lload 2
      // 3f: pop2
      // 40: pop2
      // 41: checkcast net/minecraft/class_151
      // 44: invokestatic org/rusherhack/client/impl/Module_45F40C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 47: athrow
      // 48: aload 5
      // 4a: aload 0
      // 4b: goto 5b
      // 4e: ldc2_w 1560011331809290218
      // 51: lload 2
      // 52: pop2
      // 53: pop2
      // 54: checkcast net/minecraft/class_151
      // 57: invokestatic org/rusherhack/client/impl/Module_45F40C.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5a: athrow
      // 5b: aload 1
      // 5c: dup_x2
      // 5d: ldc2_w 1559923835298908921
      // 60: lload 2
      // 61: pop2
      // 62: pop2
      // 63: invokevirtual org/rusherhack/client/api/events/render/EventRenderEntity.getNodeCollector ()Lnet/minecraft/class_11659;
      // 66: ldc2_w 1558635018710690099
      // 69: lload 2
      // 6a: pop2
      // 6b: pop2
      // 6c: checkcast net/minecraft/class_11659
      // 6f: checkcast net/minecraft/class_1297
      // 72: invokevirtual org/rusherhack/client/impl/Module_45F40C.ɞ (Lnet/minecraft/class_1297;Lnet/minecraft/class_11659;)Lnet/minecraft/class_11659;
      // 75: ldc2_w 1558774789970270812
      // 78: lload 2
      // 79: pop2
      // 7a: pop2
      // 7b: checkcast net/minecraft/class_11659
      // 7e: invokevirtual org/rusherhack/client/api/events/render/EventRenderEntity.setNodeCollector (Lnet/minecraft/class_11659;)V
      // 81: return
   }

   public Module_45F40C() {
      long var1 = a ^ 29746787774505L;
      int var10002 = 24968;
      long var10003 = 841082976243279820L ^ var1;
      short var17 = 6671;
      long var10004 = 364866173185104975L ^ var1;
      var10004 = 5999914485224879344L;
      super("Chams", "Change the way models are rendered", ModuleCategory.RENDER);
      short var40 = 32016;
      long var10005 = 1563410888561818460L ^ var1;
      var10005 = 6000644228048702593L;
      String var41 = "Mode";
      var10005 = 6007685555541281850L;
      this.ĭ = new EnumSetting<>(var41, Enum_BB40E5.FILL);
      short var18 = 20227;
      var10004 = 558076967238519105L ^ var1;
      var10004 = 6007741605733786990L;
      int var44 = 3 & 5;
      int var10006 = 3 & 5;
      var10005 = 6006989118264283657L;
      BooleanSetting var10001 = new BooleanSetting("Glint", Boolean.valueOf((boolean)var44));
      BooleanSupplier var10 = () -> {
         long var1x = a ^ 126044586454407L;
         long var10001x = -8146440066137536723L;
         var10001x = -8149196891748025533L;
         Enum_BB40E5 var10000x = this.ĭ.getValue();
         var10001x = -8147984352882364386L;
         long var10002x = -8148839647411937753L;
         return var10000x.equals(Enum_BB40E5.NORMAL);
      };
      var10003 = 5999243195192320586L;
      this.Ƽ = var10001.setVisibility(var10);
      var10002 = (short)7449;
      var10003 = 6113901384571525980L ^ var1;
      var10003 = 6000644228048702593L;
      NullSetting var3 = new NullSetting("Fill Settings");
      BooleanSupplier var12 = () -> {
         long var1x = a ^ 103276669183233L;
         long var10001x = -8758330685753667669L;
         var10001x = -8760042421296352315L;
         Enum_BB40E5 var10000x = this.ĭ.getValue();
         var10001x = -8757301363797305070L;
         long var10002x = -8759590553923397983L;
         return var10000x.equals(Enum_BB40E5.FILL);
      };
      var10003 = 6006872461394043914L;
      this.ί = var3.setVisibility(var12);
      short var45 = 2639;
      var10005 = 6286310556847705100L ^ var1;
      var10005 = 6007741605733786990L;
      var10005 = 6006900304419129560L;
      this.ă = new EnumSetting<>("ColorMode", Enum_AB86CB.STATIC);
      short var23 = 4263;
      var10004 = 8645227583108191978L ^ var1;
      var10004 = 6000644228048702593L;
      String var24 = "Color";
      var10004 = 6000093653940015012L;
      ColorSetting var4 = new ColorSetting(var24, Color.CYAN);
      BooleanSupplier var13 = () -> {
         long var1x = a ^ 16740644832162L;
         long var10001x = -2248094655458816629L;
         var10001x = -2248069167102470810L;
         Enum_AB86CB var10000x = this.ă.getValue();
         var10001x = -2247908335663002545L;
         long var10002x = -2246401995392304331L;
         return var10000x.equals(Enum_AB86CB.CUSTOM);
      };
      var10003 = 6000935785523152237L;
      ColorSetting var5 = var4.setVisibility(var13);
      var10002 = 3 & 4;
      boolean var49 = true;
      var10003 = 6000803720810890160L;
      ColorSetting var6 = var5.setAlphaAllowed((boolean)var10002);
      var10002 = 3 >> 1;
      int var50 = 3 >> 1;
      var10003 = 5999133632726649264L;
      this.î = var6.setThemeSync((boolean)var10002);
      short var60 = 18445;
      long var77 = 7619189944999333452L ^ var1;
      long var78 = 6007741605733786990L;
      var10006 = d<"l">(17140, 6481315007589347916L ^ var1);
      int var10008 = 1;
      long var10007 = 6000387769945526448L;
      Integer var80 = var10006;
      int var86 = 3 & 4;
      boolean var10009 = true;
      long var92 = 6000387769945526448L;
      Integer var87 = var86;
      var10008 = d<"l">(9017, 4203565570309919616L ^ var1);
      boolean var10010 = true;
      long var96 = 6000387769945526448L;
      this.ƚ = new NumberSetting<>("Alpha", var80, var87, var10008);
      short var81 = 10678;
      var10007 = 1483454622659162097L ^ var1;
      var10007 = 6000644228048702593L;
      String var82 = "Entities";
      short var90 = 715;
      long var94 = 2045570714210993293L ^ var1;
      long var95 = 6007741605733786990L;
      C_8023C9 var28 = new C_8023C9(this, var82, "Configure the entity types");
      int var51 = 3 >> 2;
      boolean var83 = true;
      int var61 = 4 ^ 5;
      int var91 = 4 ^ 5;
      long var84 = 6006729465954125103L;
      Setting_68FECE var29 = var28.Є((boolean)var51, (boolean)var61);
      var10004 = 6000889918670261077L;
      Setting_68FECE var30 = var29.ő();
      int var53 = 3 >> 1;
      int var85 = 3 >> 1;
      var10005 = 5999516821356085995L;
      this.Ԏ = var30.ӿ((boolean)var53);
      long var16 = 6007526135107918148L;
      Ρ = this;
      long var7 = 5998950719692880261L;
      NullSetting var10000 = this.ί;
      boolean var31 = true;
      Setting[] var8 = new Setting[3];
      boolean var32 = true;
      int var33 = 3 & 4;
      boolean var63 = true;
      var10005 = 6000551611928935936L;
      var8[var33] = this.ă;
      int var34 = 5 >> 2;
      int var65 = 5 >> 2;
      var10005 = 5999663440087370864L;
      var8[var34] = this.î;
      boolean var67 = true;
      var10005 = 5999730377389754116L;
      var8[2] = this.ƚ;
      e<"Ë">(var10000, var8, 6000208500523418531L, var1);
      boolean var35 = true;
      Setting[] var9 = new Setting[4];
      boolean var36 = true;
      int var37 = 5 >> 3;
      boolean var69 = true;
      var10005 = 6006797246000405123L;
      var9[var37] = this.ĭ;
      int var38 = 3 & 5;
      int var71 = 3 & 5;
      var10005 = 6007196368002919300L;
      var9[var38] = this.Ƽ;
      boolean var73 = true;
      var10005 = 5998950719692880261L;
      var9[2] = this.ί;
      boolean var75 = true;
      var10005 = 6007371804337290645L;
      var9[3] = this.Ԏ;
      e<"Ë">(this, var9, 5999368462234052534L, var1);
   }

   private class_11659 ɞ(class_1297 param1, class_11659 param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_45F40C.a J
      // 003: ldc2_w 137762111013708
      // 006: lxor
      // 007: lstore 3
      // 008: ldc2_w 6933541572355141384
      // 00b: lload 3
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Ͱ.Շ ()Ljava/lang/String;
      // 011: astore 5
      // 013: aload 0
      // 014: astore 6
      // 016: aload 6
      // 018: ldc2_w 6933581914026617318
      // 01b: lload 3
      // 01c: invokedynamic Þ (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/EnumSetting; bsm=org/rusherhack/client/impl/Module_45F40C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 021: ldc2_w 6927437218052691336
      // 024: lload 3
      // 025: pop2
      // 026: pop2
      // 027: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 02a: checkcast org/rusherhack/client/impl/Enum_BB40E5
      // 02d: ldc2_w 6928652299644214997
      // 030: lload 3
      // 031: pop2
      // 032: pop2
      // 033: getstatic org/rusherhack/client/impl/ҳ.NORMAL Lorg/rusherhack/client/impl/ҳ;
      // 036: ldc2_w 6927255771006218476
      // 039: lload 3
      // 03a: pop2
      // 03b: pop2
      // 03c: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 03f: aload 5
      // 041: ifnull 0cc
      // 044: ifeq 091
      // 047: goto 054
      // 04a: ldc2_w 6928541487828095595
      // 04d: lload 3
      // 04e: invokedynamic ¢ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_45F40C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053: athrow
      // 054: new org/rusherhack/client/impl/render/C_A9D0D1
      // 057: dup
      // 058: aload 2
      // 059: bipush 3
      // 05a: bipush 3
      // 05b: ixor
      // 05c: bipush 1
      // 05d: dup
      // 05e: pop2
      // 05f: bipush -1
      // 060: bipush 1
      // 061: dup
      // 062: pop2
      // 063: aload 6
      // 065: ldc2_w 6933501642215233761
      // 068: lload 3
      // 069: invokedynamic Þ (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_45F40C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06e: ldc2_w 6927437218052691336
      // 071: lload 3
      // 072: pop2
      // 073: pop2
      // 074: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 077: checkcast java/lang/Boolean
      // 07a: ldc2_w 6927672294109215729
      // 07d: lload 3
      // 07e: pop2
      // 07f: pop2
      // 080: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 083: invokespecial org/rusherhack/client/impl/render/C_A9D0D1.<init> (Lnet/minecraft/class_11659;ZIZ)V
      // 086: areturn
      // 087: ldc2_w 6928541487828095595
      // 08a: lload 3
      // 08b: invokedynamic ¢ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_45F40C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 090: athrow
      // 091: aload 6
      // 093: aload 5
      // 095: ifnull 0fa
      // 098: ldc2_w 6927481398310522213
      // 09b: lload 3
      // 09c: invokedynamic Þ (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/EnumSetting; bsm=org/rusherhack/client/impl/Module_45F40C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a1: ldc2_w 6927437218052691336
      // 0a4: lload 3
      // 0a5: pop2
      // 0a6: pop2
      // 0a7: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0aa: checkcast org/rusherhack/client/impl/Enum_AB86CB
      // 0ad: ldc2_w 6933760323049601981
      // 0b0: lload 3
      // 0b1: pop2
      // 0b2: pop2
      // 0b3: getstatic org/rusherhack/client/impl/ʡ.STATIC Lorg/rusherhack/client/impl/ʡ;
      // 0b6: ldc2_w 6934803708235037659
      // 0b9: lload 3
      // 0ba: pop2
      // 0bb: pop2
      // 0bc: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 0bf: goto 0cc
      // 0c2: ldc2_w 6928541487828095595
      // 0c5: lload 3
      // 0c6: invokedynamic ¢ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_45F40C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: athrow
      // 0cc: ifeq 0f8
      // 0cf: ldc2_w 6928073250436922344
      // 0d2: lload 3
      // 0d3: pop2
      // 0d4: pop2
      // 0d5: invokestatic org/rusherhack/client/api/RusherHackAPI.colors ()Lorg/rusherhack/client/api/system/Colors;
      // 0d8: aload 1
      // 0d9: ldc2_w 6933876710920889226
      // 0dc: lload 3
      // 0dd: pop2
      // 0de: pop2
      // 0df: getstatic org/rusherhack/client/api/system/Colors$ColorMode.STATIC Lorg/rusherhack/client/api/system/Colors$ColorMode;
      // 0e2: ldc2_w 6934402617232846700
      // 0e5: lload 3
      // 0e6: invokedynamic Ë (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/awt/Color; bsm=org/rusherhack/client/impl/Module_45F40C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb: goto 10c
      // 0ee: ldc2_w 6928541487828095595
      // 0f1: lload 3
      // 0f2: invokedynamic ¢ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_45F40C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f7: athrow
      // 0f8: aload 6
      // 0fa: ldc2_w 6928348611781164821
      // 0fd: lload 3
      // 0fe: invokedynamic Þ (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/setting/ColorSetting; bsm=org/rusherhack/client/impl/Module_45F40C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 103: ldc2_w 6926972547510221890
      // 106: lload 3
      // 107: pop2
      // 108: pop2
      // 109: invokevirtual org/rusherhack/client/api/setting/ColorSetting.getValue ()Ljava/awt/Color;
      // 10c: astore 0
      // 10d: new org/rusherhack/client/impl/render/C_A9D0D1
      // 110: dup
      // 111: aload 2
      // 112: bipush 2
      // 113: bipush 3
      // 114: ixor
      // 115: dup
      // 116: dup
      // 117: pop2
      // 118: aload 0
      // 119: aload 6
      // 11b: ldc2_w 6928283055851893857
      // 11e: lload 3
      // 11f: invokedynamic Þ (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/Module_45F40C.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 124: ldc2_w 6927437218052691336
      // 127: lload 3
      // 128: pop2
      // 129: pop2
      // 12a: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 12d: checkcast java/lang/Integer
      // 130: ldc2_w 6928152922048387346
      // 133: lload 3
      // 134: pop2
      // 135: pop2
      // 136: invokevirtual java/lang/Integer.intValue ()I
      // 139: ldc2_w 6934310056835468361
      // 13c: lload 3
      // 13d: pop2
      // 13e: pop2
      // 13f: checkcast java/awt/Color
      // 142: invokestatic org/rusherhack/core/utils/ColorUtils.transparency (Ljava/awt/Color;I)Ljava/awt/Color;
      // 145: ldc2_w 6933339828020880737
      // 148: lload 3
      // 149: pop2
      // 14a: pop2
      // 14b: invokevirtual java/awt/Color.getRGB ()I
      // 14e: bipush 3
      // 14f: bipush 2
      // 150: ishr
      // 151: bipush 1
      // 152: dup
      // 153: pop2
      // 154: invokespecial org/rusherhack/client/impl/render/C_A9D0D1.<init> (Lnet/minecraft/class_11659;ZIZ)V
      // 157: areturn
   }

   static {
      b();
      long var11 = a ^ 122576692284076L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)((int)(var11 << var14 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[10];
      int var18 = 0;
      String var17 = "\u0083`7lðF\nðEÝÔ\u0087(ÖC\"·÷=0_\u0005ñâ\u0001\u009a.ç×S]æ\u0010¸WíÑ¿¯Rõ\u008cLA\u008eïÑÃ\u009e\u0018\u001b[¥2É3\u009f©2õ\u009cÝ)¥þ±hÍ\u0006jÌ-\u008f\u000f8\u0019\u008fË\u00ad\u000e\u0097c~¤\u001cÙUMI\u0010\n\u0016ÇN¶\u0013Ò\"`\u00867ÒrÕ\u001ct\u0081\u009báÐÅ\u008d~\nCu\u00894.\u0012\\q=·&\u0011\u0088\u0005íÙ\u008f\u0010û=Ïã\u0019§Ï\bRH\u008d´²¹è\u009c85¦\u009e\u0003±\u0081ýD\u00058FØm?Ö>ÀÕvÏ|\f«X\u0086Üß\u009f_]\u0083R\u008aÏb%ùäå\u0019üPgïè{\u0088þ\u009f\u0010\u008a¸ä\u009aZÛ\u0018\u0016\u001b_\u001c)ô\u0098\u001cþ[§ÇCIDxÒ®/këµCW\u0010>¤¢ì\u0083\u009cSì8=ÉÅ±\u0000\u001f\u0086";
      int var19 = "\u0083`7lðF\nðEÝÔ\u0087(ÖC\"·÷=0_\u0005ñâ\u0001\u009a.ç×S]æ\u0010¸WíÑ¿¯Rõ\u008cLA\u008eïÑÃ\u009e\u0018\u001b[¥2É3\u009f©2õ\u009cÝ)¥þ±hÍ\u0006jÌ-\u008f\u000f8\u0019\u008fË\u00ad\u000e\u0097c~¤\u001cÙUMI\u0010\n\u0016ÇN¶\u0013Ò\"`\u00867ÒrÕ\u001ct\u0081\u009báÐÅ\u008d~\nCu\u00894.\u0012\\q=·&\u0011\u0088\u0005íÙ\u008f\u0010û=Ïã\u0019§Ï\bRH\u008d´²¹è\u009c85¦\u009e\u0003±\u0081ýD\u00058FØm?Ö>ÀÕvÏ|\f«X\u0086Üß\u009f_]\u0083R\u008aÏb%ùäå\u0019üPgïè{\u0088þ\u009f\u0010\u008a¸ä\u009aZÛ\u0018\u0016\u001b_\u001c)ô\u0098\u001cþ[§ÇCIDxÒ®/këµCW\u0010>¤¢ì\u0083\u009cSì8=ÉÅ±\u0000\u001f\u0086"
         .length();
      char var16 = ' ';
      int var23 = -1;

      label45:
      while (true) {
         String var24 = var17.substring(++var23, var23 + var16);
         int var10001 = -1;

         while (true) {
            byte[] var21 = var13.doFinal(var24.getBytes("ISO-8859-1"));
            String var33 = a(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var33;
                  if ((var23 += var16) >= var19) {
                     b = var20;
                     c = new String[10];
                     i = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var11 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[2];
                     int var3 = 0;
                     String var4 = "Ê'\u0096#\u00advP\u009d¶ù9\u0086¹\u0089Ã-";
                     int var5 = "Ê'\u0096#\u00advP\u009d¶ù9\u0086¹\u0089Ã-".length();
                     byte var2 = 0;

                     do {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        var10001 = var3++;
                        long var8 = ((long)var7[0] & 255L) << 56
                           | ((long)var7[1] & 255L) << 48
                           | ((long)var7[2] & 255L) << 40
                           | ((long)var7[3] & 255L) << 32
                           | ((long)var7[4] & 255L) << 24
                           | ((long)var7[5] & 255L) << 16
                           | ((long)var7[6] & 255L) << 8
                           | (long)var7[7] & 255L;
                        byte[] var10 = var0.doFinal(
                           new byte[]{
                              (byte)((int)(var8 >>> 56)),
                              (byte)((int)(var8 >>> 48)),
                              (byte)((int)(var8 >>> 40)),
                              (byte)((int)(var8 >>> 32)),
                              (byte)((int)(var8 >>> 24)),
                              (byte)((int)(var8 >>> 16)),
                              (byte)((int)(var8 >>> 8)),
                              (byte)((int)var8)
                           }
                        );
                        long var10004 = ((long)var10[0] & 255L) << 56
                           | ((long)var10[1] & 255L) << 48
                           | ((long)var10[2] & 255L) << 40
                           | ((long)var10[3] & 255L) << 32
                           | ((long)var10[4] & 255L) << 24
                           | ((long)var10[5] & 255L) << 16
                           | ((long)var10[6] & 255L) << 8
                           | (long)var10[7] & 255L;
                        byte var38 = -1;
                        var6[var10001] = var10004;
                     } while (var2 < var5);

                     f = var6;
                     g = new Integer[2];
                     return;
                  }

                  var16 = var17.charAt(var23);
                  break;
               default:
                  var20[var18++] = var33;
                  if ((var23 += var16) < var19) {
                     var16 = var17.charAt(var23);
                     continue label45;
                  }

                  var17 = "\u0093 }ÂÓ¶}&ùs@æý,\u0018\u009e\u00101 G\u0084\u009b\u008bT\u0090a8õ^iy¾\u009e";
                  var19 = "\u0093 }ÂÓ¶}&ùs@æý,\u0018\u009e\u00101 G\u0084\u009b\u008bT\u0090a8õ^iy¾\u009e".length();
                  var16 = 16;
                  var23 = -1;
            }

            var24 = var17.substring(++var23, var23 + var16);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 21769;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_45F40C", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_45F40C" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 25588;
      if (g[var3] == null) {
         byte[] var4 = new byte[]{
            (byte)((int)(var1 >>> 56)),
            (byte)((int)(var1 >>> 48)),
            (byte)((int)(var1 >>> 40)),
            (byte)((int)(var1 >>> 32)),
            (byte)((int)(var1 >>> 24)),
            (byte)((int)(var1 >>> 16)),
            (byte)((int)(var1 >>> 8)),
            (byte)((int)var1)
         };
         long var5 = f[var3];
         byte[] var7 = new byte[]{
            (byte)((int)(var5 >>> 56)),
            (byte)((int)(var5 >>> 48)),
            (byte)((int)(var5 >>> 40)),
            (byte)((int)(var5 >>> 32)),
            (byte)((int)(var5 >>> 24)),
            (byte)((int)(var5 >>> 16)),
            (byte)((int)(var5 >>> 8)),
            (byte)((int)var5)
         };
         Long var8 = Thread.currentThread().threadId();
         Object[] var9 = (Object[])i.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               i.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("org/rusherhack/client/impl/Module_45F40C", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         g[var3] = var15;
      }

      return g[var3];
   }

   private static int d(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = d(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/Module_45F40C" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int C(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (k[var4] != null) {
         return var4;
      } else {
         Object var5 = j[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 62;
               case 1 -> 33;
               case 2 -> 37;
               case 3 -> 2;
               case 4 -> 4;
               case 5 -> 27;
               case 6 -> 28;
               case 7 -> 38;
               case 8 -> 63;
               case 9 -> 53;
               case 10 -> 15;
               case 11 -> 14;
               case 12 -> 30;
               case 13 -> 5;
               case 14 -> 56;
               case 15 -> 17;
               case 16 -> 25;
               case 17 -> 21;
               case 18 -> 57;
               case 19 -> 58;
               case 20 -> 61;
               case 21 -> 40;
               case 22 -> 36;
               case 23 -> 50;
               case 24 -> 22;
               case 25 -> 24;
               case 26 -> 39;
               case 27 -> 20;
               case 28 -> 18;
               case 29 -> 3;
               case 30 -> 42;
               case 31 -> 13;
               case 32 -> 9;
               case 33 -> 7;
               case 34 -> 44;
               case 35 -> 34;
               case 36 -> 52;
               case 37 -> 23;
               case 38 -> 32;
               case 39 -> 55;
               case 40 -> 35;
               case 41 -> 51;
               case 42 -> 1;
               case 43 -> 54;
               case 44 -> 19;
               case 45 -> 46;
               case 46 -> 43;
               case 47 -> 0;
               case 48 -> 26;
               case 49 -> 45;
               case 50 -> 59;
               case 51 -> 10;
               case 52 -> 29;
               case 53 -> 12;
               case 54 -> 11;
               case 55 -> 49;
               case 56 -> 8;
               case 57 -> 6;
               case 58 -> 16;
               case 59 -> 48;
               case 60 -> 31;
               case 61 -> 41;
               case 62 -> 47;
               default -> 60;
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

            k[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      j[0] = "0_r\u0018\r\u0005,EpD\u0017\u0011<F;U\u0013\u0019:Ca\u0018\u0016\u001d/A;ë";
      j[1] = "e\\A$x9e\\Vxt6\u007f\u0017Vft#xf\u00048,g";
      j[2] = "\u001e2n\u0004*\u000e\u001e2yX&\u0001\u0004yyF&\u0014\u0003\b+\u001bqRI";
      j[3] = "R\u000f6p1=N\u00154,+)^\u0016\u007f=/!X\u0013%p\"8TS4(&&I\u000e\u007f,&&Y\u0018#p\u0006>X\u0013%\f&&Y\u0018#\u001b-<T\t(";
      j[4] = void.class;
      k[4] = "java/lang/Void";
      j[5] = "Ct:\u0005\fM_n8Y\u0016YOmsH\u0012QIh)\u0005\u0017U\\js͛";
      j[6] = "\u0007\u0019\u0003C4)\f\u0016\u0012\fI1\u001f\u0011\u001bE";
      j[7] = boolean.class;
      k[7] = "java/lang/Boolean";
      j[8] = "!bO\u0004Vy!bXXZv;)XFZc<X\n\u001f\n";
      j[9] = "GHJ8\u000fd[RHd\u0015pKQ\u0003u\u0012cM\u0014^s\teATJ88\u007f]W~s\teATJ";
      j[10] = "bBp=\u0004 ~Xra\u001e4n[9p\u0019'h\u001edv\u0002!d^p=%0yD~}\u0011";
      j[11] = "c#PtG:h,A;&4c'Ea";
      j[12] = "{.X\rqfg4ZQkrw7\u0011@ozq2K\rj~d0\u0011Ґ";
      j[13] = "\b\u000fY\u001b\u000b&\u0015\u001a\u00019J+\r\u001c";
      j[14] = ":\u0019j#K0\u0013 v9Il\t4f:\u0002}\u000e'`\u007f_{\u0015!l?K020q%Ep\u0006n";
      j[15] = "&d\"\u0002BY-k3M%[8`3\u0006\u001e";
      j[16] = int.class;
      k[16] = "java/lang/Integer";
      j[17] = "\u0010j\u0017\u0006\u0010=\fp\u0015Z\n)\u001cs^K\u000e!\u001av\u0004\u0006\u00038\u00166\u0005\\\u000b$\f6\u001fJ\b-\u001cl\u0003\u00062$\u001ea\u0015Z+&\u000fm\u0004";
      j[18] = "g\u0017)\fFR{\r+P\\Fk\u000e`AXNm\u000b:\fUWaK=G@Sa\u000b)\fwHd\n<qQS|\f E";
      j[19] = "\u0007Ty\u001eex\u001bN{B\u007fl\u000bM0S{d\rHj\u001e~`\u0018J0ȷ";
      j[20] = "Hh\u0014HV-V`\u000e\u0007\u001e-Lj\u0016@\u00176\fK\rF\u0014=Cg1\\\b(N`\u0007[";
      j[21] = "\u00027,i=V\u001e-.5'B\u000e.e$ Q\bk8\";W\u0004+,i\u0001V\u0001)\u0018\";W\u0004+,";
      j[22] = ";\u001f_R_O'\u0005]\u000eE[7\u0006\u0016\u001fBH1CK\u0019YN=\u0003_RoU;\u0001]\u001dCi1\u0019L\u0015C]";
      j[23] = "X,Su\u0003\u0015D6Q)\u0019\u0001T5\u001a8\u001d\tR0@u\u0010\u0010^pR>\u0010\u0014B,Qu\u001c\u000fS+X>_-X:A7\u0014";
      j[24] = "W\r\u0014E\u000e\t~4\b_\fUd \u0018\\GDc3\u001e\u0019\u001aBx5\u0012Y\u000e\t_$\u000fC\u0000Ikz";
      j[25] = "\u0015GBc0[\t]@?*O\u0019^\u000b.-\\\u001f\u001bV(6Z\u0013[Bc\f[\u0017W@?\u0011K\u000eAL#%";
      j[26] = "O\u0011 \rB\tS\u000b\"QX\u001dC\bi@\\\u0015E\r3\rQ\fIM!FQ\bU\u0011\"\r]\u0013D\u0016+F\u001e1O\u00072OU?A\u0017\"D_\u000eY";
      j[27] = "_!<C}bC;>\u001fgvS8u\u000ec~U=/Cfz@?uˌ";
      j[28] = "c}X\f\u0006\u0012hrICj\u0011fpK\fF";
      j[29] = "8\u0012t!Kx$\bv}Ql4\u000b=lV\u007f2Np`T`6\u000ew!\\u4\u0005c{Pb9\u0013=LV`:\u0001}k|u4\u0005c{Pb9";
      j[30] = "=<[(Bf!&YtXr1%\u0012e\\z7 H(Qc;`nsC{7<tgSx\u0013\u001eu";
      j[31] = "\u00000\u000f\u001b><\u001c*\rG$(\f)FV  \n,\u001c\u001b-9\u0006l\u001bL?=\n/Fv#%\u00000\u001b";
      j[32] = "TAs\u000e\u001a\u0006H[qR\u0000\u0012XX:C\u0004\u001a^]`\u000e\t\u0003R\u001dgY\u001b\u0007^^:c\u0007\u001fTAg\u0004+\u001cW\\fm\u0007\u0017^";
      j[33] = "\u0010BvIut\fXt\u0015o`\u001c[?\u0004hs\u001a\u001ed\u0013nm\f\u001eR\bkn\ree\u000ekr";
      j[34] = "\u0014 }\n6WZ*8\t\rwt\bFs<]X8;\u0018rW\u001d;";
      j[35] = "}V\u0000\u001cV\u000b-\u001d\u001e\u0004:\u0002|\u00110\u0010^\u0010|m_\u0018G\u0014*\u0006\u0011\u0012\u0002\u0017\u0011";
      j[36] = "ex\u0017%K!ep\u0006vt+6w>6\u001e\u00197g\u0019*\u0012-!\u001b\n,\u000e\" `]%E!Z YzN/ci\u001dsJB";
      j[37] = "\tgJ`H4[|K[ɢVMkU<Oj\u000exB[\u000elV;\u001d1\f=Lf'a\u000e0\u000f>Mc_*R\u0004";
      j[38] = "\u007f_%zg1fT!u\\?\u007fB<y\u001b/\u0016L*+e*kF.z,A\u007f_%zg1fT!u\\";
      j[39] = "F0fxsg\u00133r<\n$\u0011(J f273h#g4\u00003vG0e\u001ak6-24\u00006\f|6nF955rgBT";
      j[40] = "bg-#HD0|,\u0018Ŀ&eg!vRVbbxz";
      j[41] = "p5M0p\u0016p=\\cO\u001a\"*a7+\b\"V\u000fb\u007f\u001br8\u0002n$\u0010O";
      j[42] = "0g\bIcf0kAA\u00002Z)\u000f\u0016c}jx\bBm\u001ef*\u000bNc.7-_@\u0000";
      j[43] = "\u0002^\u0000@uy\u0007\t\u0007\u0012\u0016\u000e=l!6SE\u0002^\u0000@uy\u0007\t\u0007\u0012";
      j[44] = "y\nS`w\u0000)AMx\u001b\u001dxMtac\u0006|xYa|\u0019x]=8v[-V@4vV-1Q>u\u0003yW\u0001uk\u001b\u0015";
      j[45] = "\u0016M=\u000bE=\u0000I}\u000b+ŝzF#B\u001bjCP'\u0002\u001b\u0004";
      j[46] = "i6\u0010}qd9}\u000ee\u001dyhq yfcol\u001ayas\u0005`Eubet=Bs&\u0002i6\u0010}qd9}\u000ee\u001d";
      j[47] = "z~?\fxMq$7@\u0013Z3f&\u0019h7z'\u007f\u0013.Yw+$\u0018\u0013\n'&w\u001an\u0006'+w}";
      j[48] = "~i\tvh\"+l\u00077\u0019x}3Qwb\u0013~)\bl~pj7[<\u0019";
      j[49] = "3 BW\u000bT%$\u0002We\u0003_:T\u0015\u0002\u0016cyG\u0002eP2z\u0003\u0000\u0018\\2w\u0003g";
      j[50] = "Y~#C8*\u000be\"xϣH\r{#\u0001-p\u001fo+\u001b";
      j[51] = "\\h\u0007\u0012UWEc\u0003\u001dnFSm=\u0015\nZX\u0011\t\u0017Q\u001e^l\u0003\u0013\u0000W5";
      j[52] = "i\u0011E1\u0019*9Z[)u7hVw4\u0018)hqZ2\u001eL8G\u0016l\u001214G\u001blu >DN8\u0013puZVT";
      j[53] = "fE\u0006=S8i_\u0010t) cR\u0006!@,Z\\\u00061DJ9X_tN75XRt)";
      j[54] = "wgO07Wvp_>J\u0015tvo01\u000fskU06\u001f\u0019g\n<5\th:\r:qnwgO07Wvp_>J";
      j[55] = "w1\u0005$`\u0014\"2\u0011`\u0019C ))|uA\u00062\u000b\u007ftG12\u0015\u001b#\u0016+jUq!G17o";
      j[56] = "1W)\u0000=n0\f!\u0018@+3\u0006\"\u001c<<$2.\u001b<08\u00068g/6$\t9\u001cx?o\nC\\|`d\u0004z\u00158i`i";
      j[57] = "K*s\u0018\u0015U\u00191r#\u00007O2{QX[\u001d* Ai\n\t,l\u0012\u0005X\u0011w|#";
      j[58] = "z-bV\nAl)\"Vdҏ\u0016wv[\\\u001fk{vV\\xz-bV\nAl)\"Vd";
      j[59] = "\\s~F.>W)v\nE\u0002+LK~\u0001D\\s~F.>W)v\n";
      j[60] = "C\u001b\u0006/VJ\u0011\u0000\u0007\u0014Ì(\u0016C\u0005qFNF\b\u001bi";
      j[61] = "Q\nY?\u0002|\u0003\u0011X\u0004Ǭ\u001e\b\u0003Hz\u0011q\u0016TVn";
      j[62] = "O#_0\u001f\u0013\u001a KtfD\u0018;xi\u001aJ\t65r\tY\u0012<\t1\u001aNu";
      j[63] = ">t:kA`bu3~.A\u0012]\u0014Ot\u001b>t:kA`bu3~";
      j[64] = ")JM\u000b}c?N\r\u000b\u0013іE\u0010Y\u0006+=8\u001cY\u000b+Zx@\t\u0003t't@\u0004\u0003\u00136\"T\u0004U* &\u0014\u0004;";
      j[65] = "^o/0\tS\ft.\u000bŐ1Yo#e\u0013A^jzi";
      j[66] = "}}k/\u000fvoic5f5}gX7\u001d/zzb7\u001a?\u0010v=;\u0019)a+:=]N}}k/\u000fvoic5f";
      j[67] = "YOVxvN\\\u0018Q*\u0015)gow\b^rYOVxvN\\\u0018Q*";
      j[68] = ";Z#b\f;4@5+v70N:~1'Y\u0017*.N.$\u001b*#NI;Z#b\f;4@5+v";
      j[69] = "_XkwBL\u0011R.tyH\u0003ELA3'\u0004R)7\u0012Z\u000eVx~y";
      j[70] = "p\u0019\u000f[\u001a\u0006,\u001a\u000e\nzԲK^K\\\u0019\u001e{\u000fL\b\u0017}";
      j[71] = "h\u0012jt\u0011V:\tkOǙ4?\u001cy.\u0010\r>\u000bi ";
      j[72] = "J\u0017DSCl\u0018\fEhе\u000e\u000e\u001b[\u000fD2M\bLh\u0002cNLN\u0015\u000ecCL)";
      j[73] = "e\u0018TS.<7\u0003UhՔ^0\u001c@X<g&\u0018\u0000X";
      j[74] = "Gz\u000e[\u0011NSd]\u000bvBNx}\\\nL_u{]\u0012JY\u0004MU\u0004JX8\u000eF\u0013-F4NF\u0012\u0016\u001cfZ]v\u001cByI\u0001\u001dRH<J:";
      j[75] = "Igj!KEI`\u007f4'CVpb&_VVtb6V?\u001dxy$\u001cTSr<''UG&=6Z_Cwt]\u0016^Q`?6XT\u0014c\u0004";
      j[76] = "wI\u0018y\u001b\t%R\u0019BώkwI\u0018y\u001b\t%R\u0019";
      j[77] = "\u0019\t P\u0016%C[4KrE p\u0002m9\u001e\u0019\t P\u0016%C[4K";
      j[78] = "Pj7z}$[0?6\u0016\u0010!K\u0003\u000b&;\u0010~,q-a\u00182";
      j[79] = "PgWVJ\u001bVbY_7Q3#W\u0006T\u001e\u0003rPRZ}\u000f S^TM^'\u0007P7";
      j[80] = "7sd\rYY2$c_:\b,gpXAee&)R\u0007\u000bh*rY:X8'![GT8*!<";
   }

   private static Class D(long var0, long var2) {
      Class var5 = null;
      int var4 = C(var0, var2);
      Object var6 = j[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(k[var4]);
            j[var4] = var5;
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
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = k[var4];
         int var7 = var6.indexOf(8);
         Class var8 = D(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = D(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = o(var12, var10, var11);
            if (var13 != null) {
               j[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = p(var14[var15], var10, var11);
                  if (var13 != null) {
                     j[var4] = var13;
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
               var12 = D(824423985794182L, 0L);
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
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = k[var4];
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
               j[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = D(824423985794182L, 0L);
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
                     j[var4] = var19;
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
               var23 = D(824423985794182L, 0L);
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
         if (var8 != 222 && var8 != 'w' && var8 != 'f' && var8 != 'Y') {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 203) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 162) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 222) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'w') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'f') {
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

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("h".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/Module_45F40C" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
