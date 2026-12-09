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
import net.minecraft.class_151;
import net.minecraft.class_437;
import org.rusherhack.client.api.events.render.EventRender2D;
import org.rusherhack.client.api.events.render.EventRenderScreen;
import org.rusherhack.client.api.feature.command.ModuleCommand;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NullSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Module_84B487 extends ToggleableModule {
   private final BooleanSetting Ը;
   private final BooleanSetting Ȣ;
   private final BooleanSetting о;
   private final BooleanSetting Ӕ;
   private final BooleanSetting ү;
   private final C_374F11 ϛ;
   private final BooleanSetting Ǟ;
   private final NullSetting ä;
   private final C_362CA9 ϴ;
   private final BooleanSetting н;
   private final C_1D9649 ɦ;
   private static final long a = C_D10D50.a(2474600233524926064L, -2458248083070873655L, MethodHandles.lookup().lookupClass()).a(38034280132356L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final long f;
   private static final Object[] g = new Object[76];
   private static final String[] i = new String[76];

   public ModuleCommand Ԓ() {
      return new C_F63897(this, this);
   }

   @Subscribe(
      priority = 1000
   )
   private void ӓ(EventRender2D param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_84B487.a J
      // 003: ldc2_w 39720176357583
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -193676736574676722
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_0737C0.ʋ ()[Lorg/rusherhack/core/setting/Setting;
      // 011: astore 4
      // 013: aload 0
      // 014: astore 5
      // 016: ldc2_w -191908473325748371
      // 019: lload 2
      // 01a: pop2
      // 01b: pop2
      // 01c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 01f: ldc2_w -195798742803443137
      // 022: lload 2
      // 023: pop2
      // 024: pop2
      // 025: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 028: ifnonnull 039
      // 02b: return
      // 02c: ldc2_w -194920078420488041
      // 02f: lload 2
      // 030: pop2
      // 031: pop2
      // 032: checkcast net/minecraft/class_151
      // 035: invokestatic org/rusherhack/client/impl/Module_84B487.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 038: athrow
      // 039: ldc2_w -192301413784801410
      // 03c: lload 2
      // 03d: pop2
      // 03e: pop2
      // 03f: invokestatic org/rusherhack/client/api/RusherHackAPI.getRenderer2D ()Lorg/rusherhack/client/api/render/IRenderer2D;
      // 042: astore 0
      // 043: aload 5
      // 045: ldc2_w -195661625222525037
      // 048: lload 2
      // 049: pop2
      // 04a: pop2
      // 04b: getfield org/rusherhack/client/impl/Module_84B487.ɦ Lorg/rusherhack/client/impl/C_1D9649;
      // 04e: ldc2_w -193950275534446160
      // 051: lload 2
      // 052: pop2
      // 053: pop2
      // 054: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 057: checkcast java/lang/Boolean
      // 05a: ldc2_w -195871556662887254
      // 05d: lload 2
      // 05e: pop2
      // 05f: pop2
      // 060: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 063: aload 4
      // 065: ifnull 124
      // 068: ifeq 104
      // 06b: goto 07b
      // 06e: ldc2_w -194920078420488041
      // 071: lload 2
      // 072: pop2
      // 073: pop2
      // 074: checkcast net/minecraft/class_151
      // 077: invokestatic org/rusherhack/client/impl/Module_84B487.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 07a: athrow
      // 07b: aload 5
      // 07d: ldc2_w -191908473325748371
      // 080: lload 2
      // 081: pop2
      // 082: pop2
      // 083: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 086: ldc2_w -195522606281258258
      // 089: lload 2
      // 08a: pop2
      // 08b: pop2
      // 08c: getfield net/minecraft/class_310.field_1755 Lnet/minecraft/class_437;
      // 08f: ldc2_w -194958992046551338
      // 092: lload 2
      // 093: pop2
      // 094: pop2
      // 095: checkcast net/minecraft/class_437
      // 098: invokevirtual org/rusherhack/client/impl/Module_84B487.Ӊ (Lnet/minecraft/class_437;)Z
      // 09b: aload 4
      // 09d: ifnull 124
      // 0a0: goto 0b0
      // 0a3: ldc2_w -194920078420488041
      // 0a6: lload 2
      // 0a7: pop2
      // 0a8: pop2
      // 0a9: checkcast net/minecraft/class_151
      // 0ac: invokestatic org/rusherhack/client/impl/Module_84B487.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0af: athrow
      // 0b0: ifeq 104
      // 0b3: goto 0c3
      // 0b6: ldc2_w -194920078420488041
      // 0b9: lload 2
      // 0ba: pop2
      // 0bb: pop2
      // 0bc: checkcast net/minecraft/class_151
      // 0bf: invokestatic org/rusherhack/client/impl/Module_84B487.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c2: athrow
      // 0c3: aload 5
      // 0c5: ldc2_w -195661625222525037
      // 0c8: lload 2
      // 0c9: pop2
      // 0ca: pop2
      // 0cb: getfield org/rusherhack/client/impl/Module_84B487.ɦ Lorg/rusherhack/client/impl/C_1D9649;
      // 0ce: bipush 3
      // 0cf: bipush 3
      // 0d0: ixor
      // 0d1: bipush 1
      // 0d2: dup
      // 0d3: pop2
      // 0d4: bipush 3
      // 0d5: bipush 2
      // 0d6: ishr
      // 0d7: bipush 1
      // 0d8: dup
      // 0d9: pop2
      // 0da: aload 1
      // 0db: ldc2_w -194295370319658411
      // 0de: lload 2
      // 0df: pop2
      // 0e0: pop2
      // 0e1: invokevirtual org/rusherhack/client/api/events/render/EventRender2D.getRenderContext ()Lorg/rusherhack/client/api/render/RenderContext;
      // 0e4: aload 0
      // 0e5: ldc2_w -192393997681706614
      // 0e8: lload 2
      // 0e9: pop2
      // 0ea: pop2
      // 0eb: checkcast org/rusherhack/client/api/render/IRenderer2D
      // 0ee: checkcast org/rusherhack/client/api/render/RenderContext
      // 0f1: invokevirtual org/rusherhack/client/impl/C_1D9649.Ή (IILorg/rusherhack/client/api/render/RenderContext;Lorg/rusherhack/client/api/render/IRenderer2D;)V
      // 0f4: goto 104
      // 0f7: ldc2_w -194920078420488041
      // 0fa: lload 2
      // 0fb: pop2
      // 0fc: pop2
      // 0fd: checkcast net/minecraft/class_151
      // 100: invokestatic org/rusherhack/client/impl/Module_84B487.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 103: athrow
      // 104: aload 5
      // 106: ldc2_w -195013098293133217
      // 109: lload 2
      // 10a: pop2
      // 10b: pop2
      // 10c: getfield org/rusherhack/client/impl/Module_84B487.ϴ Lorg/rusherhack/client/impl/C_362CA9;
      // 10f: ldc2_w -193950275534446160
      // 112: lload 2
      // 113: pop2
      // 114: pop2
      // 115: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 118: checkcast java/lang/Boolean
      // 11b: ldc2_w -195871556662887254
      // 11e: lload 2
      // 11f: pop2
      // 120: pop2
      // 121: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 124: aload 4
      // 126: ifnull 21d
      // 129: ifeq 1fd
      // 12c: goto 13c
      // 12f: ldc2_w -194920078420488041
      // 132: lload 2
      // 133: pop2
      // 134: pop2
      // 135: checkcast net/minecraft/class_151
      // 138: invokestatic org/rusherhack/client/impl/Module_84B487.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 13b: athrow
      // 13c: aload 5
      // 13e: aload 4
      // 140: ifnull 1ce
      // 143: goto 153
      // 146: ldc2_w -194920078420488041
      // 149: lload 2
      // 14a: pop2
      // 14b: pop2
      // 14c: checkcast net/minecraft/class_151
      // 14f: invokestatic org/rusherhack/client/impl/Module_84B487.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 152: athrow
      // 153: ldc2_w -194464717286487697
      // 156: lload 2
      // 157: pop2
      // 158: pop2
      // 159: getfield org/rusherhack/client/impl/Module_84B487.Ȣ Lorg/rusherhack/core/setting/BooleanSetting;
      // 15c: ldc2_w -193950275534446160
      // 15f: lload 2
      // 160: pop2
      // 161: pop2
      // 162: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 165: checkcast java/lang/Boolean
      // 168: ldc2_w -195871556662887254
      // 16b: lload 2
      // 16c: pop2
      // 16d: pop2
      // 16e: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 171: ifne 1cc
      // 174: goto 184
      // 177: ldc2_w -194920078420488041
      // 17a: lload 2
      // 17b: pop2
      // 17c: pop2
      // 17d: checkcast net/minecraft/class_151
      // 180: invokestatic org/rusherhack/client/impl/Module_84B487.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 183: athrow
      // 184: aload 5
      // 186: ldc2_w -191908473325748371
      // 189: lload 2
      // 18a: pop2
      // 18b: pop2
      // 18c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 18f: ldc2_w -195522606281258258
      // 192: lload 2
      // 193: pop2
      // 194: pop2
      // 195: getfield net/minecraft/class_310.field_1755 Lnet/minecraft/class_437;
      // 198: ldc2_w -194958992046551338
      // 19b: lload 2
      // 19c: pop2
      // 19d: pop2
      // 19e: checkcast net/minecraft/class_437
      // 1a1: invokevirtual org/rusherhack/client/impl/Module_84B487.Ӊ (Lnet/minecraft/class_437;)Z
      // 1a4: aload 4
      // 1a6: ifnull 21d
      // 1a9: goto 1b9
      // 1ac: ldc2_w -194920078420488041
      // 1af: lload 2
      // 1b0: pop2
      // 1b1: pop2
      // 1b2: checkcast net/minecraft/class_151
      // 1b5: invokestatic org/rusherhack/client/impl/Module_84B487.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1b8: athrow
      // 1b9: ifeq 1fd
      // 1bc: goto 1cc
      // 1bf: ldc2_w -194920078420488041
      // 1c2: lload 2
      // 1c3: pop2
      // 1c4: pop2
      // 1c5: checkcast net/minecraft/class_151
      // 1c8: invokestatic org/rusherhack/client/impl/Module_84B487.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1cb: athrow
      // 1cc: aload 5
      // 1ce: ldc2_w -195013098293133217
      // 1d1: lload 2
      // 1d2: pop2
      // 1d3: pop2
      // 1d4: getfield org/rusherhack/client/impl/Module_84B487.ϴ Lorg/rusherhack/client/impl/C_362CA9;
      // 1d7: bipush 3
      // 1d8: bipush 3
      // 1d9: ixor
      // 1da: bipush 1
      // 1db: dup
      // 1dc: pop2
      // 1dd: bipush 3
      // 1de: bipush 2
      // 1df: ishr
      // 1e0: bipush 1
      // 1e1: dup
      // 1e2: pop2
      // 1e3: aload 1
      // 1e4: ldc2_w -194295370319658411
      // 1e7: lload 2
      // 1e8: pop2
      // 1e9: pop2
      // 1ea: invokevirtual org/rusherhack/client/api/events/render/EventRender2D.getRenderContext ()Lorg/rusherhack/client/api/render/RenderContext;
      // 1ed: aload 0
      // 1ee: ldc2_w -191822017288239118
      // 1f1: lload 2
      // 1f2: pop2
      // 1f3: pop2
      // 1f4: checkcast org/rusherhack/client/api/render/IRenderer2D
      // 1f7: checkcast org/rusherhack/client/api/render/RenderContext
      // 1fa: invokevirtual org/rusherhack/client/impl/C_362CA9.Ή (IILorg/rusherhack/client/api/render/RenderContext;Lorg/rusherhack/client/api/render/IRenderer2D;)V
      // 1fd: aload 5
      // 1ff: ldc2_w -192378744980826052
      // 202: lload 2
      // 203: pop2
      // 204: pop2
      // 205: getfield org/rusherhack/client/impl/Module_84B487.ϛ Lorg/rusherhack/client/impl/C_374F11;
      // 208: ldc2_w -193950275534446160
      // 20b: lload 2
      // 20c: pop2
      // 20d: pop2
      // 20e: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 211: checkcast java/lang/Boolean
      // 214: ldc2_w -195871556662887254
      // 217: lload 2
      // 218: pop2
      // 219: pop2
      // 21a: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 21d: aload 4
      // 21f: ifnull 265
      // 222: ifeq 2e1
      // 225: goto 235
      // 228: ldc2_w -194920078420488041
      // 22b: lload 2
      // 22c: pop2
      // 22d: pop2
      // 22e: checkcast net/minecraft/class_151
      // 231: invokestatic org/rusherhack/client/impl/Module_84B487.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 234: athrow
      // 235: aload 5
      // 237: ldc2_w -191908473325748371
      // 23a: lload 2
      // 23b: pop2
      // 23c: pop2
      // 23d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 240: ldc2_w -195522606281258258
      // 243: lload 2
      // 244: pop2
      // 245: pop2
      // 246: getfield net/minecraft/class_310.field_1755 Lnet/minecraft/class_437;
      // 249: ldc2_w -194958992046551338
      // 24c: lload 2
      // 24d: pop2
      // 24e: pop2
      // 24f: checkcast net/minecraft/class_437
      // 252: invokevirtual org/rusherhack/client/impl/Module_84B487.Ӊ (Lnet/minecraft/class_437;)Z
      // 255: goto 265
      // 258: ldc2_w -194920078420488041
      // 25b: lload 2
      // 25c: pop2
      // 25d: pop2
      // 25e: checkcast net/minecraft/class_151
      // 261: invokestatic org/rusherhack/client/impl/Module_84B487.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 264: athrow
      // 265: aload 4
      // 267: ifnull 2aa
      // 26a: ifeq 2e1
      // 26d: goto 27d
      // 270: ldc2_w -194920078420488041
      // 273: lload 2
      // 274: pop2
      // 275: pop2
      // 276: checkcast net/minecraft/class_151
      // 279: invokestatic org/rusherhack/client/impl/Module_84B487.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 27c: athrow
      // 27d: ldc2_w -191908473325748371
      // 280: lload 2
      // 281: pop2
      // 282: pop2
      // 283: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 286: ldc2_w -192000867585614976
      // 289: lload 2
      // 28a: pop2
      // 28b: pop2
      // 28c: invokevirtual net/minecraft/class_310.method_22683 ()Lnet/minecraft/class_1041;
      // 28f: pop
      // 290: ldc2_w -193759202988765937
      // 293: lload 2
      // 294: pop2
      // 295: pop2
      // 296: invokestatic org/rusherhack/client/api/utils/InputUtils.getMouseX ()D
      // 299: d2i
      // 29a: goto 2aa
      // 29d: ldc2_w -194920078420488041
      // 2a0: lload 2
      // 2a1: pop2
      // 2a2: pop2
      // 2a3: checkcast net/minecraft/class_151
      // 2a6: invokestatic org/rusherhack/client/impl/Module_84B487.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2a9: athrow
      // 2aa: istore 6
      // 2ac: ldc2_w -195342682032904063
      // 2af: lload 2
      // 2b0: pop2
      // 2b1: pop2
      // 2b2: invokestatic org/rusherhack/client/api/utils/InputUtils.getMouseY ()D
      // 2b5: d2i
      // 2b6: istore 7
      // 2b8: aload 5
      // 2ba: ldc2_w -192378744980826052
      // 2bd: lload 2
      // 2be: pop2
      // 2bf: pop2
      // 2c0: getfield org/rusherhack/client/impl/Module_84B487.ϛ Lorg/rusherhack/client/impl/C_374F11;
      // 2c3: iload 6
      // 2c5: iload 7
      // 2c7: aload 1
      // 2c8: ldc2_w -194295370319658411
      // 2cb: lload 2
      // 2cc: pop2
      // 2cd: pop2
      // 2ce: invokevirtual org/rusherhack/client/api/events/render/EventRender2D.getRenderContext ()Lorg/rusherhack/client/api/render/RenderContext;
      // 2d1: aload 0
      // 2d2: ldc2_w -195483743995578905
      // 2d5: lload 2
      // 2d6: pop2
      // 2d7: pop2
      // 2d8: checkcast org/rusherhack/client/api/render/IRenderer2D
      // 2db: checkcast org/rusherhack/client/api/render/RenderContext
      // 2de: invokevirtual org/rusherhack/client/impl/C_374F11.Ή (IILorg/rusherhack/client/api/render/RenderContext;Lorg/rusherhack/client/api/render/IRenderer2D;)V
      // 2e1: return
   }

   @Subscribe(
      stage = Stage.ON
   )
   private void Ϻ(EventRenderScreen param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_84B487.a J
      // 003: ldc2_w 96609393437610
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -8779028647099573653
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_0737C0.ʋ ()[Lorg/rusherhack/core/setting/Setting;
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: ldc2_w -8776592362855693304
      // 01a: lload 2
      // 01b: pop2
      // 01c: pop2
      // 01d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 020: aload 4
      // 022: ifnull 05a
      // 025: ldc2_w -8778340405777733286
      // 028: lload 2
      // 029: pop2
      // 02a: pop2
      // 02b: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 02e: ifnonnull 0d7
      // 031: goto 041
      // 034: ldc2_w -8777811695277659150
      // 037: lload 2
      // 038: pop2
      // 039: pop2
      // 03a: checkcast net/minecraft/class_151
      // 03d: invokestatic org/rusherhack/client/impl/Module_84B487.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 040: athrow
      // 041: ldc2_w -8776592362855693304
      // 044: lload 2
      // 045: pop2
      // 046: pop2
      // 047: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 04a: goto 05a
      // 04d: ldc2_w -8777811695277659150
      // 050: lload 2
      // 051: pop2
      // 052: pop2
      // 053: checkcast net/minecraft/class_151
      // 056: invokestatic org/rusherhack/client/impl/Module_84B487.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 059: athrow
      // 05a: ldc2_w -8778590154158804597
      // 05d: lload 2
      // 05e: pop2
      // 05f: pop2
      // 060: getfield net/minecraft/class_310.field_1755 Lnet/minecraft/class_437;
      // 063: ifnull 0d7
      // 066: aload 1
      // 067: aload 0
      // 068: ldc2_w -8778808353019313057
      // 06b: lload 2
      // 06c: pop2
      // 06d: pop2
      // 06e: invokevirtual org/rusherhack/client/api/events/render/EventRenderScreen.getScreen ()Lnet/minecraft/class_437;
      // 071: ldc2_w -8778027866465012301
      // 074: lload 2
      // 075: pop2
      // 076: pop2
      // 077: checkcast net/minecraft/class_437
      // 07a: invokevirtual org/rusherhack/client/impl/Module_84B487.Ӊ (Lnet/minecraft/class_437;)Z
      // 07d: aload 4
      // 07f: ifnull 0d4
      // 082: goto 092
      // 085: ldc2_w -8777811695277659150
      // 088: lload 2
      // 089: pop2
      // 08a: pop2
      // 08b: checkcast net/minecraft/class_151
      // 08e: invokestatic org/rusherhack/client/impl/Module_84B487.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 091: athrow
      // 092: ifeq 0d7
      // 095: goto 0a5
      // 098: ldc2_w -8777811695277659150
      // 09b: lload 2
      // 09c: pop2
      // 09d: pop2
      // 09e: checkcast net/minecraft/class_151
      // 0a1: invokestatic org/rusherhack/client/impl/Module_84B487.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0a4: athrow
      // 0a5: ldc2_w -8776592362855693304
      // 0a8: lload 2
      // 0a9: pop2
      // 0aa: pop2
      // 0ab: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0ae: ldc2_w -8778590154158804597
      // 0b1: lload 2
      // 0b2: pop2
      // 0b3: pop2
      // 0b4: getfield net/minecraft/class_310.field_1755 Lnet/minecraft/class_437;
      // 0b7: aload 0
      // 0b8: ldc2_w -8778808353019313057
      // 0bb: lload 2
      // 0bc: pop2
      // 0bd: pop2
      // 0be: invokevirtual org/rusherhack/client/api/events/render/EventRenderScreen.getScreen ()Lnet/minecraft/class_437;
      // 0c1: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 0c4: goto 0d4
      // 0c7: ldc2_w -8777811695277659150
      // 0ca: lload 2
      // 0cb: pop2
      // 0cc: pop2
      // 0cd: checkcast net/minecraft/class_151
      // 0d0: invokestatic org/rusherhack/client/impl/Module_84B487.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d3: athrow
      // 0d4: ifne 0d8
      // 0d7: return
      // 0d8: ldc2_w -8777026254737091557
      // 0db: lload 2
      // 0dc: pop2
      // 0dd: pop2
      // 0de: invokestatic org/rusherhack/client/api/RusherHackAPI.getRenderer2D ()Lorg/rusherhack/client/api/render/IRenderer2D;
      // 0e1: astore 5
      // 0e3: new org/rusherhack/client/api/render/RenderContext
      // 0e6: dup
      // 0e7: aload 0
      // 0e8: ldc2_w -8777505684255855633
      // 0eb: lload 2
      // 0ec: pop2
      // 0ed: pop2
      // 0ee: invokevirtual org/rusherhack/client/api/events/render/EventRenderScreen.getGraphics ()Lnet/minecraft/class_332;
      // 0f1: aload 0
      // 0f2: ldc2_w -8778909182323759707
      // 0f5: lload 2
      // 0f6: pop2
      // 0f7: pop2
      // 0f8: invokevirtual org/rusherhack/client/api/events/render/EventRenderScreen.getPartialTick ()F
      // 0fb: invokespecial org/rusherhack/client/api/render/RenderContext.<init> (Lnet/minecraft/class_332;F)V
      // 0fe: astore 6
      // 100: aload 1
      // 101: ldc2_w -8778169657946475274
      // 104: lload 2
      // 105: pop2
      // 106: pop2
      // 107: getfield org/rusherhack/client/impl/Module_84B487.ɦ Lorg/rusherhack/client/impl/C_1D9649;
      // 10a: ldc2_w -8778781498565371179
      // 10d: lload 2
      // 10e: pop2
      // 10f: pop2
      // 110: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 113: checkcast java/lang/Boolean
      // 116: ldc2_w -8778241184719829041
      // 119: lload 2
      // 11a: pop2
      // 11b: pop2
      // 11c: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 11f: aload 4
      // 121: ifnull 18f
      // 124: ifeq 170
      // 127: goto 137
      // 12a: ldc2_w -8777811695277659150
      // 12d: lload 2
      // 12e: pop2
      // 12f: pop2
      // 130: checkcast net/minecraft/class_151
      // 133: invokestatic org/rusherhack/client/impl/Module_84B487.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 136: athrow
      // 137: aload 1
      // 138: ldc2_w -8778169657946475274
      // 13b: lload 2
      // 13c: pop2
      // 13d: pop2
      // 13e: getfield org/rusherhack/client/impl/Module_84B487.ɦ Lorg/rusherhack/client/impl/C_1D9649;
      // 141: bipush 2
      // 142: bipush 5
      // 143: iand
      // 144: bipush 1
      // 145: dup
      // 146: pop2
      // 147: bipush 5
      // 148: bipush 3
      // 149: ishr
      // 14a: bipush 1
      // 14b: dup
      // 14c: pop2
      // 14d: aload 6
      // 14f: aload 5
      // 151: ldc2_w -8777223959082908945
      // 154: lload 2
      // 155: pop2
      // 156: pop2
      // 157: checkcast org/rusherhack/client/api/render/IRenderer2D
      // 15a: checkcast org/rusherhack/client/api/render/RenderContext
      // 15d: invokevirtual org/rusherhack/client/impl/C_1D9649.Ή (IILorg/rusherhack/client/api/render/RenderContext;Lorg/rusherhack/client/api/render/IRenderer2D;)V
      // 160: goto 170
      // 163: ldc2_w -8777811695277659150
      // 166: lload 2
      // 167: pop2
      // 168: pop2
      // 169: checkcast net/minecraft/class_151
      // 16c: invokestatic org/rusherhack/client/impl/Module_84B487.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 16f: athrow
      // 170: aload 1
      // 171: ldc2_w -8777973742775829702
      // 174: lload 2
      // 175: pop2
      // 176: pop2
      // 177: getfield org/rusherhack/client/impl/Module_84B487.ϴ Lorg/rusherhack/client/impl/C_362CA9;
      // 17a: ldc2_w -8778781498565371179
      // 17d: lload 2
      // 17e: pop2
      // 17f: pop2
      // 180: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 183: checkcast java/lang/Boolean
      // 186: ldc2_w -8778241184719829041
      // 189: lload 2
      // 18a: pop2
      // 18b: pop2
      // 18c: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 18f: aload 4
      // 191: ifnull 214
      // 194: ifeq 1e0
      // 197: goto 1a7
      // 19a: ldc2_w -8777811695277659150
      // 19d: lload 2
      // 19e: pop2
      // 19f: pop2
      // 1a0: checkcast net/minecraft/class_151
      // 1a3: invokestatic org/rusherhack/client/impl/Module_84B487.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1a6: athrow
      // 1a7: aload 1
      // 1a8: ldc2_w -8777973742775829702
      // 1ab: lload 2
      // 1ac: pop2
      // 1ad: pop2
      // 1ae: getfield org/rusherhack/client/impl/Module_84B487.ϴ Lorg/rusherhack/client/impl/C_362CA9;
      // 1b1: bipush 3
      // 1b2: bipush 2
      // 1b3: ishr
      // 1b4: bipush 1
      // 1b5: dup
      // 1b6: pop2
      // 1b7: bipush 3
      // 1b8: bipush 4
      // 1b9: iand
      // 1ba: bipush 1
      // 1bb: dup
      // 1bc: pop2
      // 1bd: aload 6
      // 1bf: aload 5
      // 1c1: ldc2_w -8776406156773098345
      // 1c4: lload 2
      // 1c5: pop2
      // 1c6: pop2
      // 1c7: checkcast org/rusherhack/client/api/render/IRenderer2D
      // 1ca: checkcast org/rusherhack/client/api/render/RenderContext
      // 1cd: invokevirtual org/rusherhack/client/impl/C_362CA9.Ή (IILorg/rusherhack/client/api/render/RenderContext;Lorg/rusherhack/client/api/render/IRenderer2D;)V
      // 1d0: goto 1e0
      // 1d3: ldc2_w -8777811695277659150
      // 1d6: lload 2
      // 1d7: pop2
      // 1d8: pop2
      // 1d9: checkcast net/minecraft/class_151
      // 1dc: invokestatic org/rusherhack/client/impl/Module_84B487.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1df: athrow
      // 1e0: aload 1
      // 1e1: ldc2_w -8776957734801743015
      // 1e4: lload 2
      // 1e5: pop2
      // 1e6: pop2
      // 1e7: getfield org/rusherhack/client/impl/Module_84B487.ϛ Lorg/rusherhack/client/impl/C_374F11;
      // 1ea: aload 4
      // 1ec: ifnull 231
      // 1ef: ldc2_w -8778781498565371179
      // 1f2: lload 2
      // 1f3: pop2
      // 1f4: pop2
      // 1f5: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1f8: checkcast java/lang/Boolean
      // 1fb: ldc2_w -8778241184719829041
      // 1fe: lload 2
      // 1ff: pop2
      // 200: pop2
      // 201: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 204: goto 214
      // 207: ldc2_w -8777811695277659150
      // 20a: lload 2
      // 20b: pop2
      // 20c: pop2
      // 20d: checkcast net/minecraft/class_151
      // 210: invokestatic org/rusherhack/client/impl/Module_84B487.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 213: athrow
      // 214: ifeq 258
      // 217: aload 1
      // 218: ldc2_w -8776957734801743015
      // 21b: lload 2
      // 21c: pop2
      // 21d: pop2
      // 21e: getfield org/rusherhack/client/impl/Module_84B487.ϛ Lorg/rusherhack/client/impl/C_374F11;
      // 221: goto 231
      // 224: ldc2_w -8777811695277659150
      // 227: lload 2
      // 228: pop2
      // 229: pop2
      // 22a: checkcast net/minecraft/class_151
      // 22d: invokestatic org/rusherhack/client/impl/Module_84B487.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 230: athrow
      // 231: aload 0
      // 232: ldc2_w -8777418931369908839
      // 235: lload 2
      // 236: pop2
      // 237: pop2
      // 238: invokevirtual org/rusherhack/client/api/events/render/EventRenderScreen.getMouseX ()I
      // 23b: aload 0
      // 23c: ldc2_w -8777758599587969513
      // 23f: lload 2
      // 240: pop2
      // 241: pop2
      // 242: invokevirtual org/rusherhack/client/api/events/render/EventRenderScreen.getMouseY ()I
      // 245: aload 6
      // 247: aload 5
      // 249: ldc2_w -8778373912425345406
      // 24c: lload 2
      // 24d: pop2
      // 24e: pop2
      // 24f: checkcast org/rusherhack/client/api/render/IRenderer2D
      // 252: checkcast org/rusherhack/client/api/render/RenderContext
      // 255: invokevirtual org/rusherhack/client/impl/C_374F11.Ή (IILorg/rusherhack/client/api/render/RenderContext;Lorg/rusherhack/client/api/render/IRenderer2D;)V
      // 258: return
   }

   public Module_84B487() {
      long var1 = a ^ 26532212867001L;
      int var10012 = 9182;
      long var10013 = 2629960126002675445L ^ var1;
      short var73 = 25605;
      long var10014 = 4947919502059534634L ^ var1;
      var10014 = 1314189903453084869L;
      super("Background", "Cool additions to the background of GUIs", ModuleCategory.CLIENT);
      this.ϛ = new C_374F11();
      this.ϴ = new C_362CA9();
      var10012 = (short)13378;
      var10013 = 3528086085795916143L ^ var1;
      var10013 = 1313082226765743857L;
      int var76 = 3 ^ 3;
      boolean var10015 = true;
      var10014 = 1314486641094376311L;
      this.Ȣ = new BooleanSetting("AlwaysOn", Boolean.valueOf((boolean)var76));
      this.ɦ = new C_1D9649();
      int var10010 = 5593;
      long var10011 = 5725636103836403957L ^ var1;
      var10011 = 1306314265941841997L;
      this.ä = new NullSetting("Visibility");
      int var10009 = 23445;
      long var63 = 5178152619557766835L ^ var1;
      long var64 = 1313082226765743857L;
      var10010 = 5 >> 2;
      var10012 = 5 >> 2;
      var10011 = 1314486641094376311L;
      this.о = new BooleanSetting("ClickGui", Boolean.valueOf((boolean)var10010));
      int var10008 = 6329;
      long var58 = 5423948047388116369L ^ var1;
      long var59 = 1306314265941841997L;
      var10009 = 3 >> 1;
      int var70 = 3 >> 1;
      long var66 = 1314486641094376311L;
      this.Ӕ = new BooleanSetting("HudEditor", Boolean.valueOf((boolean)var10009));
      int var10007 = 31150;
      long var53 = 7145927279550751881L ^ var1;
      long var54 = 1313082226765743857L;
      var10008 = 4 ^ 5;
      var10010 = 4 ^ 5;
      long var61 = 1314486641094376311L;
      this.н = new BooleanSetting("Windows", Boolean.valueOf((boolean)var10008));
      int var10006 = 14564;
      long var48 = 6889355046021014986L ^ var1;
      long var49 = 1306314265941841997L;
      var10007 = 4 ^ 5;
      var10009 = 4 ^ 5;
      long var56 = 1314486641094376311L;
      this.Ը = new BooleanSetting("Chat", Boolean.valueOf((boolean)var10007));
      int var10005 = 13604;
      long var44 = 6384052036009928717L ^ var1;
      long var45 = 1313082226765743857L;
      var10006 = 3 >> 1;
      var10008 = 3 >> 1;
      long var51 = 1314486641094376311L;
      this.Ǟ = new BooleanSetting("MainMenu", Boolean.valueOf((boolean)var10006));
      short var10004 = 402;
      long var19 = 5875573428076125368L ^ var1;
      long var20 = 1306314265941841997L;
      var10005 = 4 ^ 5;
      var10007 = 4 ^ 5;
      long var47 = 1314486641094376311L;
      this.ү = new BooleanSetting("Others", Boolean.valueOf((boolean)var10005));
      long var10001 = 1314224942919675689L;
      C_362CA9 var10000 = this.ϴ;
      int var10003 = 5 >> 2;
      Setting[] var4 = new Setting[5 >> 2];
      int var9 = 1;
      var9 = 5 >> 3;
      int var22 = 1;
      long var23 = 1313682607855445529L;
      var4[var9] = this.Ȣ;
      d<"Á">(var10000, var4, 1313858316932775327L, var1);
      var10001 = 1315005756541163342L;
      NullSetting var3 = this.ä;
      int var6 = (int)f;
      int var11 = 1;
      Setting[] var7 = new Setting[var6];
      var11 = (boolean)1;
      var11 = 3 ^ 3;
      var22 = (boolean)1;
      long var25 = 1314838401865398882L;
      var7[var11] = this.о;
      var11 = 2 ^ 3;
      var22 = 2 ^ 3;
      long var27 = 1306167701255725306L;
      var7[var11] = this.Ӕ;
      int var28 = 1;
      long var29 = 1307099109952942953L;
      var7[2] = this.н;
      var28 = (boolean)1;
      long var31 = 1312952687718909120L;
      var7[3] = this.Ը;
      var28 = (boolean)1;
      long var33 = 1314110356161879533L;
      var7[4] = this.Ǟ;
      var28 = (boolean)1;
      long var35 = 1313160889787519780L;
      var7[5] = this.ү;
      d<"Á">(var3, var7, 1313858316932775327L, var1);
      int var15 = 1;
      Setting[] var8 = new Setting[4];
      var15 = (boolean)1;
      var15 = 3 ^ 3;
      var28 = (boolean)1;
      long var37 = 1306805361370134346L;
      var8[var15] = this.ϛ;
      var15 = 5 >> 2;
      var28 = 5 >> 2;
      long var39 = 1314224942919675689L;
      var8[var15] = this.ϴ;
      boolean var40 = true;
      long var41 = 1314737491142533349L;
      var8[2] = this.ɦ;
      var40 = true;
      long var43 = 1315005756541163342L;
      var8[3] = this.ä;
      d<"Á">(this, var8, 1314683742733561728L, var1);
   }

   private boolean Ӊ(class_437 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_84B487.a J
      // 003: ldc2_w 96196581625787
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -2144945608695824774
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_0737C0.ʋ ()[Lorg/rusherhack/core/setting/Setting;
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 0
      // 018: aload 4
      // 01a: ifnull 045
      // 01d: ifnonnull 044
      // 020: goto 030
      // 023: ldc2_w -2143728380955799581
      // 026: lload 2
      // 027: pop2
      // 028: pop2
      // 029: checkcast net/minecraft/class_151
      // 02c: invokestatic org/rusherhack/client/impl/Module_84B487.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 02f: athrow
      // 030: bipush 2
      // 031: bipush 5
      // 032: iand
      // 033: bipush 1
      // 034: dup
      // 035: pop2
      // 036: ireturn
      // 037: ldc2_w -2143728380955799581
      // 03a: lload 2
      // 03b: pop2
      // 03c: pop2
      // 03d: checkcast net/minecraft/class_151
      // 040: invokestatic org/rusherhack/client/impl/Module_84B487.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 043: athrow
      // 044: aload 0
      // 045: instanceof org/rusherhack/client/impl/C_A5A566
      // 048: aload 4
      // 04a: ifnull 091
      // 04d: ifeq 08d
      // 050: goto 060
      // 053: ldc2_w -2143728380955799581
      // 056: lload 2
      // 057: pop2
      // 058: pop2
      // 059: checkcast net/minecraft/class_151
      // 05c: invokestatic org/rusherhack/client/impl/Module_84B487.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 05f: athrow
      // 060: aload 1
      // 061: ldc2_w -2144432694758061472
      // 064: lload 2
      // 065: pop2
      // 066: pop2
      // 067: getfield org/rusherhack/client/impl/Module_84B487.о Lorg/rusherhack/core/setting/BooleanSetting;
      // 06a: ldc2_w -2145261410131820860
      // 06d: lload 2
      // 06e: pop2
      // 06f: pop2
      // 070: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 073: checkcast java/lang/Boolean
      // 076: ldc2_w -2144719995667323938
      // 079: lload 2
      // 07a: pop2
      // 07b: pop2
      // 07c: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 07f: ireturn
      // 080: ldc2_w -2143728380955799581
      // 083: lload 2
      // 084: pop2
      // 085: pop2
      // 086: checkcast net/minecraft/class_151
      // 089: invokestatic org/rusherhack/client/impl/Module_84B487.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 08c: athrow
      // 08d: aload 0
      // 08e: instanceof org/rusherhack/client/impl/C_ECFE96
      // 091: aload 4
      // 093: ifnull 0da
      // 096: ifeq 0d6
      // 099: goto 0a9
      // 09c: ldc2_w -2143728380955799581
      // 09f: lload 2
      // 0a0: pop2
      // 0a1: pop2
      // 0a2: checkcast net/minecraft/class_151
      // 0a5: invokestatic org/rusherhack/client/impl/Module_84B487.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0a8: athrow
      // 0a9: aload 1
      // 0aa: ldc2_w -2152087549703401224
      // 0ad: lload 2
      // 0ae: pop2
      // 0af: pop2
      // 0b0: getfield org/rusherhack/client/impl/Module_84B487.Ӕ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0b3: ldc2_w -2145261410131820860
      // 0b6: lload 2
      // 0b7: pop2
      // 0b8: pop2
      // 0b9: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0bc: checkcast java/lang/Boolean
      // 0bf: ldc2_w -2144719995667323938
      // 0c2: lload 2
      // 0c3: pop2
      // 0c4: pop2
      // 0c5: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0c8: ireturn
      // 0c9: ldc2_w -2143728380955799581
      // 0cc: lload 2
      // 0cd: pop2
      // 0ce: pop2
      // 0cf: checkcast net/minecraft/class_151
      // 0d2: invokestatic org/rusherhack/client/impl/Module_84B487.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d5: athrow
      // 0d6: aload 0
      // 0d7: instanceof org/rusherhack/client/impl/C_0DF0B1
      // 0da: aload 4
      // 0dc: ifnull 123
      // 0df: ifeq 11f
      // 0e2: goto 0f2
      // 0e5: ldc2_w -2143728380955799581
      // 0e8: lload 2
      // 0e9: pop2
      // 0ea: pop2
      // 0eb: checkcast net/minecraft/class_151
      // 0ee: invokestatic org/rusherhack/client/impl/Module_84B487.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0f1: athrow
      // 0f2: aload 1
      // 0f3: ldc2_w -2152174254413216917
      // 0f6: lload 2
      // 0f7: pop2
      // 0f8: pop2
      // 0f9: getfield org/rusherhack/client/impl/Module_84B487.н Lorg/rusherhack/core/setting/BooleanSetting;
      // 0fc: ldc2_w -2145261410131820860
      // 0ff: lload 2
      // 100: pop2
      // 101: pop2
      // 102: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 105: checkcast java/lang/Boolean
      // 108: ldc2_w -2144719995667323938
      // 10b: lload 2
      // 10c: pop2
      // 10d: pop2
      // 10e: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 111: ireturn
      // 112: ldc2_w -2143728380955799581
      // 115: lload 2
      // 116: pop2
      // 117: pop2
      // 118: checkcast net/minecraft/class_151
      // 11b: invokestatic org/rusherhack/client/impl/Module_84B487.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 11e: athrow
      // 11f: aload 0
      // 120: instanceof net/minecraft/class_408
      // 123: aload 4
      // 125: ifnull 16c
      // 128: ifeq 168
      // 12b: goto 13b
      // 12e: ldc2_w -2143728380955799581
      // 131: lload 2
      // 132: pop2
      // 133: pop2
      // 134: checkcast net/minecraft/class_151
      // 137: invokestatic org/rusherhack/client/impl/Module_84B487.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 13a: athrow
      // 13b: aload 1
      // 13c: ldc2_w -2145185808847620926
      // 13f: lload 2
      // 140: pop2
      // 141: pop2
      // 142: getfield org/rusherhack/client/impl/Module_84B487.Ը Lorg/rusherhack/core/setting/BooleanSetting;
      // 145: ldc2_w -2145261410131820860
      // 148: lload 2
      // 149: pop2
      // 14a: pop2
      // 14b: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 14e: checkcast java/lang/Boolean
      // 151: ldc2_w -2144719995667323938
      // 154: lload 2
      // 155: pop2
      // 156: pop2
      // 157: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 15a: ireturn
      // 15b: ldc2_w -2143728380955799581
      // 15e: lload 2
      // 15f: pop2
      // 160: pop2
      // 161: checkcast net/minecraft/class_151
      // 164: invokestatic org/rusherhack/client/impl/Module_84B487.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 167: athrow
      // 168: aload 0
      // 169: instanceof net/minecraft/class_442
      // 16c: aload 4
      // 16e: ifnull 1d0
      // 171: ifeq 1b1
      // 174: goto 184
      // 177: ldc2_w -2143728380955799581
      // 17a: lload 2
      // 17b: pop2
      // 17c: pop2
      // 17d: checkcast net/minecraft/class_151
      // 180: invokestatic org/rusherhack/client/impl/Module_84B487.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 183: athrow
      // 184: aload 1
      // 185: ldc2_w -2144022161810248209
      // 188: lload 2
      // 189: pop2
      // 18a: pop2
      // 18b: getfield org/rusherhack/client/impl/Module_84B487.Ǟ Lorg/rusherhack/core/setting/BooleanSetting;
      // 18e: ldc2_w -2145261410131820860
      // 191: lload 2
      // 192: pop2
      // 193: pop2
      // 194: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 197: checkcast java/lang/Boolean
      // 19a: ldc2_w -2144719995667323938
      // 19d: lload 2
      // 19e: pop2
      // 19f: pop2
      // 1a0: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 1a3: ireturn
      // 1a4: ldc2_w -2143728380955799581
      // 1a7: lload 2
      // 1a8: pop2
      // 1a9: pop2
      // 1aa: checkcast net/minecraft/class_151
      // 1ad: invokestatic org/rusherhack/client/impl/Module_84B487.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1b0: athrow
      // 1b1: aload 1
      // 1b2: ldc2_w -2145112537472670938
      // 1b5: lload 2
      // 1b6: pop2
      // 1b7: pop2
      // 1b8: getfield org/rusherhack/client/impl/Module_84B487.ү Lorg/rusherhack/core/setting/BooleanSetting;
      // 1bb: ldc2_w -2145261410131820860
      // 1be: lload 2
      // 1bf: pop2
      // 1c0: pop2
      // 1c1: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1c4: checkcast java/lang/Boolean
      // 1c7: ldc2_w -2144719995667323938
      // 1ca: lload 2
      // 1cb: pop2
      // 1cc: pop2
      // 1cd: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 1d0: ireturn
   }

   static {
      b();
      long var5 = a ^ 138265902121347L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var5 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)((int)(var5 << var8 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var14 = new String[10];
      int var12 = 0;
      String var11 = "Í\u0016>\u008b~SjÝ\u001dßGuh³Ú\u0083È*!¼\u009aê\u0001\u0000F\r\u0087i\u009dáp7i\u0083t\u009cÃÿê\u009ay¯VêYî´§\\\u008cG×Û\u009f«x·ì\u00ad6¾`ìYb\u001d¨$\u0011Ä¿K\u0010õªlï$Ï¼l©Ë\u0083\r{\u0010ß\f\u0018dóÆ\u0083¦\u0080\u0097\b\u0083\u008cD4õ§8\u0080\u0010µbâCCø¸\u0018VÐ=\u0002Ñ\rxÊW\u0085ésáB\u0017Gºóuf~\u009f\u008az ?\u007f\u000fÞèN¾\u001d\u001d\u0012rX\u0016\u0014[9\t\u0084^º\u0011<BPº\u00922+Ì×F\u009c\u0010)g\u001c¯ñH Cä\u008e\f h)<g 7©\u008e§Õ\u0090Ô\u0013\u0094\u0000½w¸5Ò\u000eÕ\u0094\u008d°\u0098ªê\\ÓÇjZè7\u007fj\u0018l½Ë\u008e\bý\u0084G+\u0015®\u0086º+\u0080¼\u0010cíóS§Yn";
      int var13 = "Í\u0016>\u008b~SjÝ\u001dßGuh³Ú\u0083È*!¼\u009aê\u0001\u0000F\r\u0087i\u009dáp7i\u0083t\u009cÃÿê\u009ay¯VêYî´§\\\u008cG×Û\u009f«x·ì\u00ad6¾`ìYb\u001d¨$\u0011Ä¿K\u0010õªlï$Ï¼l©Ë\u0083\r{\u0010ß\f\u0018dóÆ\u0083¦\u0080\u0097\b\u0083\u008cD4õ§8\u0080\u0010µbâCCø¸\u0018VÐ=\u0002Ñ\rxÊW\u0085ésáB\u0017Gºóuf~\u009f\u008az ?\u007f\u000fÞèN¾\u001d\u001d\u0012rX\u0016\u0014[9\t\u0084^º\u0011<BPº\u00922+Ì×F\u009c\u0010)g\u001c¯ñH Cä\u008e\f h)<g 7©\u008e§Õ\u0090Ô\u0013\u0094\u0000½w¸5Ò\u000eÕ\u0094\u008d°\u0098ªê\\ÓÇjZè7\u007fj\u0018l½Ë\u008e\bý\u0084G+\u0015®\u0086º+\u0080¼\u0010cíóS§Yn"
         .length();
      char var10 = 'H';
      int var17 = -1;

      label37:
      while (true) {
         String var18 = var11.substring(++var17, var17 + var10);
         byte var10001 = -1;

         while (true) {
            byte[] var15 = var7.doFinal(var18.getBytes("ISO-8859-1"));
            String var26 = a(var15).intern();
            switch (var10001) {
               case 0:
                  var14[var12++] = var26;
                  if ((var17 += var10) >= var13) {
                     b = var14;
                     c = new String[10];
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var5 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var5 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = -7765761824110812398L;
                     byte[] var4 = var0.doFinal(
                        new byte[]{
                           (byte)((int)(var2 >>> 56)),
                           (byte)((int)(var2 >>> 48)),
                           (byte)((int)(var2 >>> 40)),
                           (byte)((int)(var2 >>> 32)),
                           (byte)((int)(var2 >>> 24)),
                           (byte)((int)(var2 >>> 16)),
                           (byte)((int)(var2 >>> 8)),
                           (byte)((int)var2)
                        }
                     );
                     long var30 = ((long)var4[0] & 255L) << 56
                        | ((long)var4[1] & 255L) << 48
                        | ((long)var4[2] & 255L) << 40
                        | ((long)var4[3] & 255L) << 32
                        | ((long)var4[4] & 255L) << 24
                        | ((long)var4[5] & 255L) << 16
                        | ((long)var4[6] & 255L) << 8
                        | (long)var4[7] & 255L;
                     var10001 = -1;
                     f = var30;
                     return;
                  }

                  var10 = var11.charAt(var17);
                  break;
               default:
                  var14[var12++] = var26;
                  if ((var17 += var10) < var13) {
                     var10 = var11.charAt(var17);
                     continue label37;
                  }

                  var11 = "-9p\r\u008fCÚMY\u0096\u0089§Þ&û\u008f ^Ê\u0088¤Ç\u00ad\u009eìÜ\u008f\u001cS¢\u0097H±/dË\u0085\u0086NÀ\u0005ª\u0082ê\u0012¶Íb5";
                  var13 = "-9p\r\u008fCÚMY\u0096\u0089§Þ&û\u008f ^Ê\u0088¤Ç\u00ad\u009eìÜ\u008f\u001cS¢\u0097H±/dË\u0085\u0086NÀ\u0005ª\u0082ê\u0012¶Íb5"
                     .length();
                  var10 = 16;
                  var17 = -1;
            }

            var18 = var11.substring(++var17, var17 + var10);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 3869;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_84B487", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_84B487" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int C(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (i[var4] != null) {
         return var4;
      } else {
         Object var5 = g[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 1;
               case 1 -> 21;
               case 2 -> 48;
               case 3 -> 8;
               case 4 -> 3;
               case 5 -> 15;
               case 6 -> 59;
               case 7 -> 25;
               case 8 -> 32;
               case 9 -> 57;
               case 10 -> 4;
               case 11 -> 44;
               case 12 -> 27;
               case 13 -> 60;
               case 14 -> 16;
               case 15 -> 47;
               case 16 -> 6;
               case 17 -> 29;
               case 18 -> 26;
               case 19 -> 24;
               case 20 -> 31;
               case 21 -> 42;
               case 22 -> 18;
               case 23 -> 28;
               case 24 -> 36;
               case 25 -> 13;
               case 26 -> 2;
               case 27 -> 49;
               case 28 -> 46;
               case 29 -> 33;
               case 30 -> 17;
               case 31 -> 40;
               case 32 -> 63;
               case 33 -> 56;
               case 34 -> 19;
               case 35 -> 10;
               case 36 -> 30;
               case 37 -> 12;
               case 38 -> 53;
               case 39 -> 0;
               case 40 -> 51;
               case 41 -> 14;
               case 42 -> 23;
               case 43 -> 9;
               case 44 -> 11;
               case 45 -> 55;
               case 46 -> 54;
               case 47 -> 61;
               case 48 -> 52;
               case 49 -> 62;
               case 50 -> 50;
               case 51 -> 45;
               case 52 -> 5;
               case 53 -> 7;
               case 54 -> 58;
               case 55 -> 38;
               case 56 -> 43;
               case 57 -> 39;
               case 58 -> 35;
               case 59 -> 41;
               case 60 -> 22;
               case 61 -> 34;
               case 62 -> 20;
               default -> 37;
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

            i[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      g[0] = "Bn7()6^t5t3\"Nw~e7*Hr$(:3D26c:7Xn5(6,Ii<cu\u000eBx%j>\u0000Lh5a41T";
      g[1] = "\u001f\u0005T~K\u001f\u0003\u001fV\"Q\u000b\u0013\u001c\u001d3U\u0003\u0015\u0019G~P\u0007\u0000\u001b\u001dľ";
      g[2] = "\u0004}%/Kn\u0018g'sQz\bdlbVi\u000e!1dMo\u0002a%/{t\u0004c'`WH\u000e{6hW|";
      g[3] = "n>\u001d\u001c#:r$\u001f@9.b'TQ>=db\tW%;h\"\u001d\u001c\u0002*u8\u0013\\6";
      g[4] = "h]/U]\u0012Ad3O_N[p#L\u0014_\\c%\tIYGe)I]\u0012`t4SSRT*";
      g[5] = void.class;
      i[5] = "java/lang/Void";
      g[6] = "\u007fu8t-oco:(7{slq93sui+t6w`kqъ";
      g[7] = "GH\u000et:\u0003LG\u001f;V\u0000BE\u001dtz";
      g[8] = boolean.class;
      i[8] = "java/lang/Boolean";
      g[9] = "0Ca\u001cF\b,Yc@\\\u001c<Z(QX\u0014:_r\u001cU\r6\u001fs[\u001a\n6_b]CS\bXhV[\n\tXcE|\u001c1UjWF?>Bc";
      g[10] = "dUrh|ioZc'\u0001q|]jn";
      g[11] = "\u0004+=\u0003J\u001d\u00181?_P\t\b2tNT\u0001\u000e7.\u0003Q\u0005\u001b5tç";
      g[12] = "E }B\u0017yY:\u007f\u001e\rmI94\u000f\teO<nB\faZ>4ϴ";
      g[13] = " 4Q\u0000T\u001a<.S\\N\u000e,-\u0018MJ\u0006*(B\u0000G\u001f&hPKG\u001b:4S\u0000K\u0000+3ZK\b\" \"CBC";
      g[14] = "9Z7*\u000fc\u0010c+0\r?\nw;3F.\rd=v\u001b(\u0016b16\u000fc1s,,\u0001#\u0005-";
      g[15] = "c[\tD@A\u007fA\u000b\u0018ZUoB@\t]Fi\u0007\u001d\u000fF@eG\tD|A`E=\u000fF@eG\t";
      g[16] = "?{$\u0003fZ#a&_|N3bmNxF5g7\u0003u_9'6D:j<l.Hz[\u0012h0H";
      g[17] = "+\u0013R12? \u001cC~S1+\u0017G$";
      g[18] = "u5@\u0003$Vi/B_>By,\tN:J\u007f)S\u0003?Nj+\tɴ";
      g[19] = "\u000b%\u001e\u0006l\t\"\u001c\u0002\u001cnU8\b\u0012\u001f%D?\u001b\u0014ZxB$\u001d\u0018\u001al\t\u0003\f\u0005\u0000bI7R";
      g[20] = "\u000b\u007f,dUC\u000b\u007f;8YL\u00114;&YY\u0016Ei\u007f\t";
      g[21] = "W\u000eR#{jK\u0014P\u007fa~[\u0017\u001bnev]\u0012A#hoQRP{lqL\u000f\u001b\u007flq\\\u0019G#Li]\u0012A_lq\\\u0019G^jm]\u0019[";
      g[22] = float.class;
      i[22] = "java/lang/Float";
      g[23] = "mal[Kpma{\u0007G\u007fw*{\u0019Gjp[,F\u0011";
      g[24] = int.class;
      i[24] = "java/lang/Integer";
      g[25] = "3qT4p5/kVhj!?h\u001dyn)9mG4c05-A\u007fl$9q\u001dHg.8fAYm.(fKn";
      g[26] = "\u0010A&::D\f[$f P\u001cXow$X\u001a]5:)A\u0016\u001d3q&U\u001aAo]\u001aT\u0011W$f-CMw";
      g[27] = "Y %A6FY 2\u001d:ICk2\u0003:\\D\u001ab^k";
      g[28] = "iM$f\u0015,iM3:\u0019#s\u00063$\u00196twf{@";
      g[29] = "f\u001dF\u0010\r/z\u0007DL\u0017;j\u0004\u000f]\u00133l\u0001U\u0010\u001e*`AsK\f2l\u001di_\u001c1H?h";
      g[30] = "Z\r\u001d(QWZ\r\nt]X@F\nj]MG7Z5\u000e";
      g[31] = "\u0019S\u0011B`D\u0005I\u0013\u001ezP\u0015JX\u000f~X\u0013O\u0002BsA\u001f\u000f1\u0000}S\u0017M\u0005";
      g[32] = "F&Ki=\u0006Z<I5'\u0012J?\u0002$#\u001aL:Xi.\u0003@zI1*\u001d]'\u00025*\u001dM1^i\n\u0005L:X\u0015*\u001dM1^u\u000b";
      g[33] = "@7w#w\u0012\\-u\u007fm\u0006L.>ni\u000eJ+d#d\u0017Fkeyl\u000b\\kYcu\u0012[\u0010ddi\u0014";
      g[34] = double.class;
      i[34] = "java/lang/Double";
      g[35] = "\u001bolE=\u007f\u001bo{\u00191p\u0001${\u00071e\u0006U)[d'";
      g[36] = "F\u0013#\u00106FZ\t!L,RJ\nj](ZL\u000f0\u0010%C@O\"[%G\\\u0013!\u0010'\\D\f%P \u001dd\u000e K(Vj\u000e)S%]M";
      g[37] = "'2\u0001\u001a\u0012]38\u001d&Ʉ!g+\u0010\u0016\u0017Y>+\u0005A";
      g[38] = "q\u000e\t\u0006t\"r\u0006\u000fKD{'\u0006.\u0007.I&\u0016\t\u001b\"}0j\u0019G6{4Q\u000b\u00179)KQ\u000f\u001c>`7SH\b&\u0012";
      g[39] = "\u001f3\u0006v&W\u001en\b9Y\u0003\u0017/,+?\u0000\u0017)=!?\u0010\u0017#\nF9\n\u000b.\u000799\\\u0005(v";
      g[40] = "ID*KalWN{\u000b\u001f3J\u0002BRe F\u0017~g~7D~tCo<N\u0012~\u0005d>'";
      g[41] = "s\u0001rJ%um\u000b#\n[*pG\u0019Q!(p]BU:+tW<\u0001 x\";";
      g[42] = "\u0011if\u001f9\u0004\u0012a`R\t[FqD\nmIF\rp\u0018y\rP6}\u0003f\u0005+";
      g[43] = "~\u000b\u000e\u0019\rJj\u0001\u0012%Ձ6>\u0012\u001f\u0015\bNg\u0012\nB";
      g[44] = "V0/1uaB:3\rҮ\u001d\u0016)>=peO)+j";
      g[45] = "I6x*`G\u0012631\u0007\rwd1>xHG?336!I(><n\u0011\u0012*3r\u0007";
      g[46] = "\u001eqtv4z\u000bhia\u000bʞu`$bbbNrtm0\u001d";
      g[47] = "fT\u001cn<1}K\u001f:Q#nZdl,7nv!m)%~_Ju.<j&";
      g[48] = "\bAy^|\u001d\u0014\bv\u0002G\n\u000b\u0015\u007f\u0002\u0010]TH$n$^\n@{P)\u000e\u0015D";
      g[49] = "s1%d9\u001b%p$(\t\u000e)n-y`\u0002\u0010`-iddp5 ,g\u0016vo*n\t";
      g[50] = "\"\u007fS::46uO\u0006ȨHkwOjw(ad\u001ca";
      g[51] = "B]j\u0018\u0006(\bS4Nol\u001e_6\u000e\u0013{\tk:\t\u0013w\u0015_,u\u0003+\u0001Y(N\u0011{\u000e\u000bWN\u0015p\tB+LRd\u00110";
      g[52] = "z\u001bi\u001fXWfRfCc@yOoC4\u0017'\u001f6/\fOvKgQXU%\u001d";
      g[53] = "0W\u000bY[[$]\u0017eБ'pN\u001aU^_)N\u000f\u0002";
      g[54] = "\u001a\t\b;~\b\u000e\u0003\u0014\u0007ît\n\u0015\u001fviI\u0018UKm";
      g[55] = "H\u0005\u0014\u000e]2\u001e\u001d\u001aTgΈw\u0014\f\u0006\u001aqO\u001fJ\u000f\u0003\t\u0018\u0000\u001a\u0016\u001f1\u0013F\u0013\u000fgi\u0011\n\n\u001a\u0018iG\u0004\fk\u00064\u001d\u0001\fZ\u0019rJDwP\u001do\r\t\u000bRZ{\u0015{";
      g[56] = "\u0012mgP1E\fg6\u0010O\u001a\u0011+\u0012G2\u000e\u0011\u0006WO4\u0018\u0001/oDr\u0011\u0018W";
      g[57] = "j1jJoQq.i\u001e\u0002Cb?\u0012H\u007fWb\u0012WIzEr:<Q}\\fC";
      g[58] = "\u0019m,:\u000f3\u0012?\"E$\r<B\u001a\u0019o-\u001f\u007f#%\u0015&Mq";
      g[59] = "bo\tH\u0000@ve\u0015tƪ<\"v\u0018D\u0005D{v\r\u0013";
      g[60] = "t\u0001\u0007\u0013\u0017z`\u000b\u001b/Ҫ\u0006b\u0006\u0017F\u0007x6\u001cD\u0010k81\u000eAA\u0019>k\u0004\u0003/";
      g[61] = "\u007f)Vs\u001c}k#JOΜ\u0001:&N)\u0005xw.L ";
      g[62] = "\u0005`\u0001a#yS!\u0000-\u0013xQ<\u0010|Th8fQx+hJ`\u000bri\u0006\u0005`\u0001a#yS!\u0000-\u0013";
      g[63] = "\u0003szVME\u0017yfjX9\u0017t8\u000e\u0000[\u001c~9T1T\u001b)`[S_\u0011(:j";
      g[64] = "f\u0001wi8.l\u0012$b\tϏV\u0000nht6n\u000b(amN9\u0014xxqv2Rqa\t.0\u001ehtv.f\u0010n\u0005hs<\u0015n4w5kP\u0015>s(,\u001di<4<4o";
      g[65] = "|+P#@Eh!L\u001fԦ9}\"\u0013z_\u0007xrIq<";
      g[66] = "R8\u0019\u0001\u0018s\t;\t\bfc\\+/\u001c\u0000`\\-\u0018\u000b\\@16H\u001b\u001cw\u0000)\u000eLY\f";
      g[67] = "\f;\u0014\u001eQ'\u00181\b\"Ͼ[J#\tG\u0017`\u001c;\u0007\u001d";
      g[68] = "\u0000\u0019,\u0002%~\u001e\u0013}B[!\u0003_S\b26\u000eBw\t[-\u001cAx\u001d+7\u0013N r";
      g[69] = "r:m ^!l0<` ~q|\u00187]jqP]?[|axe4\u001dux\u0000";
      g[70] = "B6\u0016orI^\u007f\u00193IUMs\u00148%g\u001a5Jor0GlE\",Q\u001e\u007f\u0004oI";
      g[71] = "RU0kTMF_,WН1\u0012L!gQIKL40";
      g[72] = "a\u001b\n~!Lu\u0011\u0016Bҁ0!\u0002\u001br$Hx\u0002\u000e%";
      g[73] = "Y`:\u001f\u000bZ\u0001|:\u001fvNV\u0011#O\u0014\u001b\u0006h?\u0006\u001bG";
      g[74] = "0r&>-vbi|%_fZ*5& #jq7+nJdf:$6z?d7j_";
      g[75] = "y5lm>e4=nd[ΝE3qf&d}87o?\u001c*'gv#$!ano[|#-wz$|u#q\u000b:!/&q:%gxc\n0!z?.v2fn'\\";
   }

   private static Class D(long var0, long var2) {
      Class var5 = null;
      int var4 = C(var0, var2);
      Object var6 = g[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4]);
            g[var4] = var5;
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = D(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = D(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = o(var12, var10, var11);
            if (var13 != null) {
               g[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = p(var14[var15], var10, var11);
                  if (var13 != null) {
                     g[var4] = var13;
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
               var12 = D(1198740494192985L, 0L);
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = i[var4];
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
               g[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = D(1198740494192985L, 0L);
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
                     g[var4] = var19;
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
               var23 = D(1198740494192985L, 0L);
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
         if (var8 != 249 && var8 != 226 && var8 != 203 && var8 != 236) {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 193) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 212) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 249) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 226) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 203) {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_84B487" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
