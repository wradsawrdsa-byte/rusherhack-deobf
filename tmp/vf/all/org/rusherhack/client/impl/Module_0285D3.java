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
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.render.C_1DE792;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Module_0285D3 extends ToggleableModule {
   private final BooleanSetting Þ;
   private boolean Ƕ;
   private final BooleanSetting Ρ;
   public final NumberSetting<Float> Ǵ;
   public static Module_0285D3 Ϛ;
   private final BooleanSetting ϙ;
   private final BooleanSetting Ѩ;
   private static final long a = C_D10D50.a(-203129162662169854L, -4859946190193437509L, MethodHandles.lookup().lookupClass()).a(63153505594870L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[60];
   private static final String[] g = new String[60];

   public Module_0285D3() {
      long var1 = a ^ 47129572109504L;
      int var10007 = 32726;
      long var10008 = 5426904076982975514L ^ var1;
      String var26 = C_1DE792.Ǥ("f/\\6R");
      short var34 = 26026;
      long var10009 = 7526553501517538915L ^ var1;
      var10009 = -3900911903021546401L;
      super(var26, "Modify swinging", ModuleCategory.PLAYER);
      short var42 = 8211;
      long var10010 = 1327941078979945438L ^ var1;
      var10010 = -3900459271519380846L;
      String var43 = C_1DE792.Ǥ("f(P=Q");
      long var10011 = -3900717307928253437L;
      Float var51 = 1.0F;
      long var10012 = -3900717307928253437L;
      Float var54 = 0.1F;
      long var10013 = -3900717307928253437L;
      NumberSetting var27 = new NumberSetting<>(var43, var51, var54, 2.0F);
      var10009 = -3901460814903246405L;
      this.Ǵ = var27.incremental(0.1F);
      short var35 = 9844;
      var10009 = 7974413287069164986L ^ var1;
      var10009 = -3901023962754676254L;
      int var47 = 5 >> 2;
      int var55 = 5 >> 2;
      var10010 = -3901628146363081054L;
      this.Ѩ = new BooleanSetting("NoSwing", Boolean.valueOf((boolean)var47));
      var10007 = (short)1506;
      var10008 = 5584179881925543466L ^ var1;
      var10008 = -3900459271519380846L;
      String var29 = C_1DE792.Ǥ("<enc:45ec7633>");
      int var38 = 2 & 5;
      boolean var53 = true;
      var10009 = -3901628146363081054L;
      this.Ρ = new BooleanSetting(var29, Boolean.valueOf((boolean)var38));
      int var10006 = 7493;
      long var30 = 5318969863298555534L ^ var1;
      long var31 = -3901023962754676254L;
      var10007 = 3 ^ 3;
      boolean var49 = true;
      var10008 = -3901628146363081054L;
      this.ϙ = new BooleanSetting("Strict", Boolean.valueOf((boolean)var10007));
      short var10005 = 22443;
      long var23 = 6283918150910465121L ^ var1;
      long var24 = -3900459271519380846L;
      String var12 = C_1DE792.Ǥ("z>S0T6Q");
      var10006 = 3 >> 2;
      boolean var40 = true;
      long var33 = -3901628146363081054L;
      this.Þ = new BooleanSetting(var12, Boolean.valueOf((boolean)var10006));
      long var10002 = -3902272469180472390L;
      Ϛ = this;
      long var10001 = -3902175172946146022L;
      BooleanSetting var10000 = this.Ѩ;
      int var10003 = 1;
      Setting[] var3 = new Setting[2];
      var10003 = (boolean)1;
      var10003 = 3 >> 2;
      int var13 = 1;
      long var14 = -3901776566298861497L;
      var3[var10003] = this.Ρ;
      var10003 = 2 ^ 3;
      var13 = 2 ^ 3;
      long var16 = -3901371594053281908L;
      var3[var10003] = this.ϙ;
      d<"R">(var10000, var3, -3904105682372600406L, var1);
      int var8 = 1;
      Setting[] var4 = new Setting[3];
      var8 = (boolean)1;
      var8 = 3 ^ 3;
      int var17 = 1;
      long var18 = -3900379354611563787L;
      var4[var8] = this.Ǵ;
      var8 = 3 >> 1;
      var17 = 3 >> 1;
      long var20 = -3902175172946146022L;
      var4[var8] = this.Ѩ;
      boolean var21 = true;
      long var22 = -3901108383471902385L;
      var4[2] = this.Þ;
      d<"R">(this, var4, -3901227493957697913L, var1);
   }

   @Subscribe
   private void έ(EventUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_0285D3.a J
      // 03: ldc2_w 24016698921837
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 8534453773009959273
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_9EA2A6.ς ()I
      // 11: istore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 1
      // 18: ldc2_w 8535886243359879863
      // 1b: lload 2
      // 1c: pop2
      // 1d: pop2
      // 1e: getfield org/rusherhack/client/impl/Module_0285D3.Ѩ Lorg/rusherhack/core/setting/BooleanSetting;
      // 21: ldc2_w 8537908550400166662
      // 24: lload 2
      // 25: pop2
      // 26: pop2
      // 27: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2a: checkcast java/lang/Boolean
      // 2d: ldc2_w 8535052519560818872
      // 30: lload 2
      // 31: pop2
      // 32: pop2
      // 33: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 36: iload 4
      // 38: ifeq bf
      // 3b: ifeq a0
      // 3e: goto 4e
      // 41: ldc2_w 8535201475115781810
      // 44: lload 2
      // 45: pop2
      // 46: pop2
      // 47: checkcast net/minecraft/class_151
      // 4a: invokestatic org/rusherhack/client/impl/Module_0285D3.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4d: athrow
      // 4e: ldc2_w 8535943065601769457
      // 51: lload 2
      // 52: pop2
      // 53: pop2
      // 54: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 57: ldc2_w 8535300485496053858
      // 5a: lload 2
      // 5b: pop2
      // 5c: pop2
      // 5d: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 60: bipush 3
      // 61: bipush 2
      // 62: ishr
      // 63: bipush 1
      // 64: dup
      // 65: pop2
      // 66: ldc2_w 8536405620608829550
      // 69: lload 2
      // 6a: pop2
      // 6b: pop2
      // 6c: putfield net/minecraft/class_1309.field_6279 I
      // 6f: ldc2_w 8535943065601769457
      // 72: lload 2
      // 73: pop2
      // 74: pop2
      // 75: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 78: ldc2_w 8535300485496053858
      // 7b: lload 2
      // 7c: pop2
      // 7d: pop2
      // 7e: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 81: bipush 3
      // 82: bipush 3
      // 83: ixor
      // 84: bipush 1
      // 85: dup
      // 86: pop2
      // 87: ldc2_w 8536504179491015770
      // 8a: lload 2
      // 8b: pop2
      // 8c: pop2
      // 8d: putfield net/minecraft/class_1309.field_6252 Z
      // 90: goto a0
      // 93: ldc2_w 8535201475115781810
      // 96: lload 2
      // 97: pop2
      // 98: pop2
      // 99: checkcast net/minecraft/class_151
      // 9c: invokestatic org/rusherhack/client/impl/Module_0285D3.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 9f: athrow
      // a0: aload 1
      // a1: ldc2_w 8534679266429918946
      // a4: lload 2
      // a5: pop2
      // a6: pop2
      // a7: getfield org/rusherhack/client/impl/Module_0285D3.Þ Lorg/rusherhack/core/setting/BooleanSetting;
      // aa: ldc2_w 8537908550400166662
      // ad: lload 2
      // ae: pop2
      // af: pop2
      // b0: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // b3: checkcast java/lang/Boolean
      // b6: ldc2_w 8535052519560818872
      // b9: lload 2
      // ba: pop2
      // bb: pop2
      // bc: invokevirtual java/lang/Boolean.booleanValue ()Z
      // bf: ifeq f6
      // c2: ldc2_w 8535943065601769457
      // c5: lload 2
      // c6: pop2
      // c7: pop2
      // c8: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // cb: ldc2_w 8535300485496053858
      // ce: lload 2
      // cf: pop2
      // d0: pop2
      // d1: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // d4: ldc2_w 8534501953493821020
      // d7: lload 2
      // d8: pop2
      // d9: pop2
      // da: getstatic net/minecraft/class_1268.field_5810 Lnet/minecraft/class_1268;
      // dd: ldc2_w 8536281178670083950
      // e0: lload 2
      // e1: pop2
      // e2: pop2
      // e3: putfield net/minecraft/class_1309.field_6266 Lnet/minecraft/class_1268;
      // e6: goto f6
      // e9: ldc2_w 8535201475115781810
      // ec: lload 2
      // ed: pop2
      // ee: pop2
      // ef: checkcast net/minecraft/class_151
      // f2: invokestatic org/rusherhack/client/impl/Module_0285D3.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // f5: athrow
      // f6: return
   }

   @Subscribe
   private void ŭ(EventPacket$Send param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_0285D3.a J
      // 003: ldc2_w 33529604275903
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 6602386504086494893
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_9EA2A6.Ō ()I
      // 011: istore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 1
      // 018: ldc2_w 6603735285879648824
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/client/impl/Module_0285D3.Ρ Lorg/rusherhack/core/setting/BooleanSetting;
      // 021: ldc2_w 6606416982729778900
      // 024: lload 2
      // 025: pop2
      // 026: pop2
      // 027: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 02a: checkcast java/lang/Boolean
      // 02d: ldc2_w 6602438281786400106
      // 030: lload 2
      // 031: pop2
      // 032: pop2
      // 033: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 036: iload 4
      // 038: ifne 07d
      // 03b: ifne 080
      // 03e: goto 04e
      // 041: ldc2_w 6602605997758522208
      // 044: lload 2
      // 045: pop2
      // 046: pop2
      // 047: checkcast net/minecraft/class_151
      // 04a: invokestatic org/rusherhack/client/impl/Module_0285D3.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 04d: athrow
      // 04e: aload 1
      // 04f: ldc2_w 6604393585027833701
      // 052: lload 2
      // 053: pop2
      // 054: pop2
      // 055: getfield org/rusherhack/client/impl/Module_0285D3.Ѩ Lorg/rusherhack/core/setting/BooleanSetting;
      // 058: ldc2_w 6606416982729778900
      // 05b: lload 2
      // 05c: pop2
      // 05d: pop2
      // 05e: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 061: checkcast java/lang/Boolean
      // 064: ldc2_w 6602438281786400106
      // 067: lload 2
      // 068: pop2
      // 069: pop2
      // 06a: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 06d: goto 07d
      // 070: ldc2_w 6602605997758522208
      // 073: lload 2
      // 074: pop2
      // 075: pop2
      // 076: checkcast net/minecraft/class_151
      // 079: invokestatic org/rusherhack/client/impl/Module_0285D3.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 07c: athrow
      // 07d: ifne 081
      // 080: return
      // 081: aload 0
      // 082: ldc2_w 6602759811842998896
      // 085: lload 2
      // 086: pop2
      // 087: pop2
      // 088: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 08b: dup
      // 08c: astore 5
      // 08e: instanceof net/minecraft/class_2846
      // 091: iload 4
      // 093: ifne 116
      // 096: ifeq 109
      // 099: goto 0a9
      // 09c: ldc2_w 6602605997758522208
      // 09f: lload 2
      // 0a0: pop2
      // 0a1: pop2
      // 0a2: checkcast net/minecraft/class_151
      // 0a5: invokestatic org/rusherhack/client/impl/Module_0285D3.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0a8: athrow
      // 0a9: aload 5
      // 0ab: checkcast net/minecraft/class_2846
      // 0ae: iload 4
      // 0b0: ifne 113
      // 0b3: goto 0c3
      // 0b6: ldc2_w 6602605997758522208
      // 0b9: lload 2
      // 0ba: pop2
      // 0bb: pop2
      // 0bc: checkcast net/minecraft/class_151
      // 0bf: invokestatic org/rusherhack/client/impl/Module_0285D3.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c2: athrow
      // 0c3: ldc2_w 6602544460265474142
      // 0c6: lload 2
      // 0c7: pop2
      // 0c8: pop2
      // 0c9: invokevirtual net/minecraft/class_2846.method_12363 ()Lnet/minecraft/class_2846$class_2847;
      // 0cc: ldc2_w 6603481251740422444
      // 0cf: lload 2
      // 0d0: pop2
      // 0d1: pop2
      // 0d2: getstatic net/minecraft/class_2846$class_2847.field_12973 Lnet/minecraft/class_2846$class_2847;
      // 0d5: if_acmpne 109
      // 0d8: goto 0e8
      // 0db: ldc2_w 6602605997758522208
      // 0de: lload 2
      // 0df: pop2
      // 0e0: pop2
      // 0e1: checkcast net/minecraft/class_151
      // 0e4: invokestatic org/rusherhack/client/impl/Module_0285D3.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e7: athrow
      // 0e8: aload 0
      // 0e9: aload 1
      // 0ea: bipush 5
      // 0eb: bipush 2
      // 0ec: ishr
      // 0ed: dup
      // 0ee: dup
      // 0ef: pop2
      // 0f0: ldc2_w 6604292999627384139
      // 0f3: lload 2
      // 0f4: pop2
      // 0f5: pop2
      // 0f6: putfield org/rusherhack/client/impl/Module_0285D3.Ƕ Z
      // 0f9: goto 16f
      // 0fc: ldc2_w 6602605997758522208
      // 0ff: lload 2
      // 100: pop2
      // 101: pop2
      // 102: checkcast net/minecraft/class_151
      // 105: invokestatic org/rusherhack/client/impl/Module_0285D3.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 108: athrow
      // 109: aload 0
      // 10a: ldc2_w 6602759811842998896
      // 10d: lload 2
      // 10e: pop2
      // 10f: pop2
      // 110: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 113: instanceof net/minecraft/class_2885
      // 116: iload 4
      // 118: ifne 14b
      // 11b: ifne 14e
      // 11e: goto 12e
      // 121: ldc2_w 6602605997758522208
      // 124: lload 2
      // 125: pop2
      // 126: pop2
      // 127: checkcast net/minecraft/class_151
      // 12a: invokestatic org/rusherhack/client/impl/Module_0285D3.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 12d: athrow
      // 12e: aload 0
      // 12f: ldc2_w 6602759811842998896
      // 132: lload 2
      // 133: pop2
      // 134: pop2
      // 135: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 138: instanceof net/minecraft/class_2824
      // 13b: goto 14b
      // 13e: ldc2_w 6602605997758522208
      // 141: lload 2
      // 142: pop2
      // 143: pop2
      // 144: checkcast net/minecraft/class_151
      // 147: invokestatic org/rusherhack/client/impl/Module_0285D3.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 14a: athrow
      // 14b: ifeq 16e
      // 14e: aload 1
      // 14f: bipush 5
      // 150: bipush 2
      // 151: ishr
      // 152: dup
      // 153: dup
      // 154: pop2
      // 155: ldc2_w 6604292999627384139
      // 158: lload 2
      // 159: pop2
      // 15a: pop2
      // 15b: putfield org/rusherhack/client/impl/Module_0285D3.Ƕ Z
      // 15e: goto 16e
      // 161: ldc2_w 6602605997758522208
      // 164: lload 2
      // 165: pop2
      // 166: pop2
      // 167: checkcast net/minecraft/class_151
      // 16a: invokestatic org/rusherhack/client/impl/Module_0285D3.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 16d: athrow
      // 16e: aload 0
      // 16f: ldc2_w 6602759811842998896
      // 172: lload 2
      // 173: pop2
      // 174: pop2
      // 175: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 178: instanceof net/minecraft/class_2879
      // 17b: iload 4
      // 17d: ifne 1ad
      // 180: ifeq 23a
      // 183: goto 193
      // 186: ldc2_w 6602605997758522208
      // 189: lload 2
      // 18a: pop2
      // 18b: pop2
      // 18c: checkcast net/minecraft/class_151
      // 18f: invokestatic org/rusherhack/client/impl/Module_0285D3.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 192: athrow
      // 193: aload 1
      // 194: ldc2_w 6604292999627384139
      // 197: lload 2
      // 198: pop2
      // 199: pop2
      // 19a: getfield org/rusherhack/client/impl/Module_0285D3.Ƕ Z
      // 19d: goto 1ad
      // 1a0: ldc2_w 6602605997758522208
      // 1a3: lload 2
      // 1a4: pop2
      // 1a5: pop2
      // 1a6: checkcast net/minecraft/class_151
      // 1a9: invokestatic org/rusherhack/client/impl/Module_0285D3.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1ac: athrow
      // 1ad: iload 4
      // 1af: ifne 209
      // 1b2: ifeq 20c
      // 1b5: goto 1c5
      // 1b8: ldc2_w 6602605997758522208
      // 1bb: lload 2
      // 1bc: pop2
      // 1bd: pop2
      // 1be: checkcast net/minecraft/class_151
      // 1c1: invokestatic org/rusherhack/client/impl/Module_0285D3.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1c4: athrow
      // 1c5: aload 1
      // 1c6: iload 4
      // 1c8: ifne 22b
      // 1cb: goto 1db
      // 1ce: ldc2_w 6602605997758522208
      // 1d1: lload 2
      // 1d2: pop2
      // 1d3: pop2
      // 1d4: checkcast net/minecraft/class_151
      // 1d7: invokestatic org/rusherhack/client/impl/Module_0285D3.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1da: athrow
      // 1db: ldc2_w 6603613609210021363
      // 1de: lload 2
      // 1df: pop2
      // 1e0: pop2
      // 1e1: getfield org/rusherhack/client/impl/Module_0285D3.ϙ Lorg/rusherhack/core/setting/BooleanSetting;
      // 1e4: ldc2_w 6606416982729778900
      // 1e7: lload 2
      // 1e8: pop2
      // 1e9: pop2
      // 1ea: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1ed: checkcast java/lang/Boolean
      // 1f0: ldc2_w 6602438281786400106
      // 1f3: lload 2
      // 1f4: pop2
      // 1f5: pop2
      // 1f6: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 1f9: goto 209
      // 1fc: ldc2_w 6602605997758522208
      // 1ff: lload 2
      // 200: pop2
      // 201: pop2
      // 202: checkcast net/minecraft/class_151
      // 205: invokestatic org/rusherhack/client/impl/Module_0285D3.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 208: athrow
      // 209: ifne 22a
      // 20c: aload 0
      // 20d: bipush 3
      // 20e: bipush 1
      // 20f: ishr
      // 210: dup
      // 211: dup
      // 212: pop2
      // 213: ldc2_w 6603264105117414057
      // 216: lload 2
      // 217: pop2
      // 218: pop2
      // 219: invokevirtual org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // 21c: return
      // 21d: ldc2_w 6602605997758522208
      // 220: lload 2
      // 221: pop2
      // 222: pop2
      // 223: checkcast net/minecraft/class_151
      // 226: invokestatic org/rusherhack/client/impl/Module_0285D3.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 229: athrow
      // 22a: aload 1
      // 22b: bipush 2
      // 22c: bipush 5
      // 22d: iand
      // 22e: bipush 1
      // 22f: dup
      // 230: pop2
      // 231: ldc2_w 6604292999627384139
      // 234: lload 2
      // 235: pop2
      // 236: pop2
      // 237: putfield org/rusherhack/client/impl/Module_0285D3.Ƕ Z
      // 23a: return
   }

   static {
      b();
      long var0 = a ^ 2480713448673L;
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
      String var6 = "òL8I¦\u008fåý#¶[\tbÏÊÌy¾ûùÅs\u00055 P¡tsÿ\u0005Ó\u0089\u0013ÑHë£\u001b¶VóO\u00966MîØÉ\u0084ÒN9»×¾\u001f\u0010\u0018_1\u0089^\u0097WtèMbA±è\u0016å\u0010\u0085å8>ar\u0000éÃêáÐî±\u00809\u0010\u009b~]¦r\u000fÙ\u0099Î¬yR\u0098±Hó";
      int var8 = "òL8I¦\u008fåý#¶[\tbÏÊÌy¾ûùÅs\u00055 P¡tsÿ\u0005Ó\u0089\u0013ÑHë£\u001b¶VóO\u00966MîØÉ\u0084ÒN9»×¾\u001f\u0010\u0018_1\u0089^\u0097WtèMbA±è\u0016å\u0010\u0085å8>ar\u0000éÃêáÐî±\u00809\u0010\u009b~]¦r\u000fÙ\u0099Î¬yR\u0098±Hó"
         .length();
      char var5 = 24;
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

                  var6 = "Ùd\u0090:\u0099Afìµ(\u001dR5Çé\u00ad\u0010@Ff\u0096ª«ÜÇÇ\u0086dô>ån¤";
                  var8 = "Ùd\u0090:\u0099Afìµ(\u001dR5Çé\u00ad\u0010@Ff\u0096ª«ÜÇÇ\u0086dô>ån¤".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 18974;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_0285D3", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_0285D3" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 45;
               case 1 -> 55;
               case 2 -> 49;
               case 3 -> 29;
               case 4 -> 16;
               case 5 -> 59;
               case 6 -> 37;
               case 7 -> 13;
               case 8 -> 14;
               case 9 -> 33;
               case 10 -> 9;
               case 11 -> 24;
               case 12 -> 58;
               case 13 -> 8;
               case 14 -> 2;
               case 15 -> 15;
               case 16 -> 10;
               case 17 -> 43;
               case 18 -> 44;
               case 19 -> 41;
               case 20 -> 22;
               case 21 -> 40;
               case 22 -> 20;
               case 23 -> 28;
               case 24 -> 62;
               case 25 -> 11;
               case 26 -> 60;
               case 27 -> 39;
               case 28 -> 42;
               case 29 -> 51;
               case 30 -> 63;
               case 31 -> 46;
               case 32 -> 1;
               case 33 -> 38;
               case 34 -> 57;
               case 35 -> 26;
               case 36 -> 19;
               case 37 -> 54;
               case 38 -> 25;
               case 39 -> 3;
               case 40 -> 5;
               case 41 -> 0;
               case 42 -> 47;
               case 43 -> 35;
               case 44 -> 27;
               case 45 -> 23;
               case 46 -> 18;
               case 47 -> 36;
               case 48 -> 6;
               case 49 -> 61;
               case 50 -> 53;
               case 51 -> 50;
               case 52 -> 56;
               case 53 -> 7;
               case 54 -> 4;
               case 55 -> 30;
               case 56 -> 31;
               case 57 -> 32;
               case 58 -> 52;
               case 59 -> 12;
               case 60 -> 34;
               case 61 -> 17;
               case 62 -> 48;
               default -> 21;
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
      f[0] = "R\u0013(9\u0007\u0015N\t*e\u001d\u0001^\nat\u001a\u0012XO<r\u0001\u0014T\u000f(9&\u0005I\u0015&y\u0012";
      f[1] = "K=\u0003\\>2@2\u0012\u0013_<K9\u0016I";
      f[2] = "&\u001bjC)&:\u0001h\u001f32*\u0002#\u000e7:,\u0007yC2>9\u0005#Μ";
      f[3] = "8\u00177&\n\u001a$\r5z\u0010\u000e4\u000e~k\u0017\u001d2K#m\f\u001b>\u000b7&:\u00008\t5i\u0016<2\u0011$a\u0016\b";
      f[4] = "\u001d\"f\u0013p\u0000\u001d\"qO|\u000f\u0007iqQ|\u001a\u0000\u0018#\b,";
      f[5] = "\u0007\u0010ev%(\u0007\u0010r*)'\u001d[r4)2\u001a*#`|wM\u0016}9;26G)l\u007f";
      f[6] = ".s%\"\r:2i'~\u0017.\"jlo\u0013&$o6\"\u001e?(/'z\u001a!5rlb\u001a;6n0gQ\n7d,x/.\"j'x";
      f[7] = "k\u001e\u0007\n>!k\u001e\u0010V2.qU\u0010H2;v$A\u0011j~";
      f[8] = "&\ti\u0002\tv:\u0013k^\u0013b*\u0010 O\u0017j,\u0015z\u0002\u0012n9\u0017 ȴ";
      f[9] = int.class;
      g[9] = "java/lang/Integer";
      f[10] = "\u000b\u0001;Z\u0016s\u000b\u0001,\u0006\u001a|\u0011J,\u0018\u001ai\u0016;}LO,";
      f[11] = "6E\u001a\u001b\u0014f=J\u000bTxe3H\t\u001bT";
      f[12] = boolean.class;
      g[12] = "java/lang/Boolean";
      f[13] = "\u007fB@\b\u0005icXBT\u001f}s[\tE\u0018nu\u001eBP\u0012rd\u001eS_\u0007y>uQC\u0019hSQIE\u0012p|QEJ\u0012";
      f[14] = void.class;
      g[14] = "java/lang/Void";
      f[15] = "pVWV^&pV@\nR)j\u001d@\u0014R<ml\u0012J\u0005w";
      f[16] = "WM~CUvWMi\u001fYyM\u0006i\u0001YlJw=Y\u000e";
      f[17] = "'BWJ:\u0010'B@\u00166\u001f=\t@\b6\n:x\u0010Ug";
      f[18] = "86CTO+$,A\bU?4/\n\u0019Q72*PT\\.>jc\u0016R<6(W";
      f[19] = "@-,Vj\u001eK\"=\u0019\u0002\u001eE-.";
      f[20] = float.class;
      g[20] = "java/lang/Float";
      f[21] = "f+pUWjO\u0012lOU6U\u0006|L\u001e'R\u0015z\tC!I\u0013vIWjn\u0002kSY*Z\\";
      f[22] = "IZ'p%HU@%,?\\ECn=;TCF4p>PVDn,2SBM2pն";
      f[23] = "TZJ3XT_U[|%LLRR5";
      f[24] = "\u0002J#WdM\u001eP!\u000b~Y\u000eSj\u001ayJ\b\u00167\u001cbL\u0004V#WXM\u0000Z!\u000bE]\u0019L-\u0017q";
      f[25] = double.class;
      g[25] = "java/lang/Double";
      f[26] = "\u001aq-\u001dQJ\u0006k/AK^\u0016hdPOV\u0010m>\u001dBO\u001c-,VBK\u0000q/\u001dNP\u0011v&V\rr\u001ag?_F";
      f[27] = "WQ9I \u007f~h%S\"#d|5Pi2co3\u001544xi?U \u007f_x\"O.?k&";
      f[28] = "\u007f\b4\u0017q>c\u00126Kk*s\u0011}Zl9uT0Vn&q\u00147\u0017b9w\u000f>\\m?>)'Kj%w92Iw>b\u001f";
      f[29] = "d`d\u000fkfxzfSqrhy-Buzn|w\u000fxcb<eDxg~`f\u000ft|ogoD7^dvvM|PjffFvar";
      f[30] = "5O[\u001et(:^\u0013%d=5y\u0017OV<%^\u000bCb*Y@WXv:2\u0013VWuQhS\u0013\u001e2`$DVD\r";
      f[31] = "A4\u000f\u000b;<N%G0-(Q\u0007WT?(-'CA2\u007fD(]\fB";
      f[32] = "%\u0007pJrd%\u0013mP\u0015l/\u0005jZB;qR26\u007fk~X>\u000byc,\u001a";
      f[33] = "=rMG\u0005\to|LPn_\u0004'JA\u0013Jkp\u0007\u0003\r6>aKA\u0012Yi,\t_n";
      f[34] = ";\u001d\u0000~}Zh\u0001\u0001s\u0003ǍU\nR=3\u001f-\n\u0014<x!:Z\u0013s=Y:\u001c\u00128\u0003";
      f[35] = "T]\u001e3;P\u0018\bO`\u000bN\u0005Nzf`B\u0005N\"22EWW\u001dj;^P2";
      f[36] = "]\u0002|G\u0015\u001a\u0004Wx\u0006zĠc\f/\u0011\u0005X\u0011Pz\u0016\bd";
      f[37] = "':nu9Pu4obRƓ\u001e5.i2\u001fcijl6";
      f[38] = "G\u0015`\u0002m4@\u001c}\n\u000b>\u0015\ny]g\fAL\"\u00040[C\n~\u00064&\u001b\u0007#\\\u000b";
      f[39] = "?X5l\rG{[;0gGgD/0\u000eK^J/ \n-0Zs!\u000b@q\u001bt2g";
      f[40] = "9Wi\\G[kYhK,²\u0000\u0002uKM\u001e`VxJK";
      f[41] = "\u0012\u0003'\u0002Wf\u000f\u0003r\u00113l\u001eV(\u0012O{\tb$\u0015Ow\u0015V2iQ+\u000eB\"\u0002\u0002*\u0001AIXBoH\u0006x\u0014U*\u00129";
      f[42] = "\u0003\u0013L[> \u0013\u001fL\u001bT4a\u001aO[d&\u0019\u001a\tZ/\u0018\u000eJ\u000e\u0015j`\u000e\f\u000f^T";
      f[43] = "+\b7v\u0019=|\u0003}|(=w\u0012FsN-w\niwDF*\u00175fD+kV2u(wk\u00176%\u0019;|Rl\u001a";
      f[44] = "O*\u001f>hu\u0016\u007f\u001b\u007f\u0007ρq$Lhx7\u0003x\u0019ou\u000b";
      f[45] = "L:\\W\u0005\u0006_yM\f{1k\tb%!iL:\\W\u0005\u0006_yM\f";
      f[46] = "JNOU~#BZ\f\u0016C#OW\t\t\u00043&^H\u0004$,\u001e\n\u0005\b)]JNOU~#BZ\f\u0016C";
      f[47] = "\u000e\u0016X\u001et>\u001d\u0005\f\u0010\tn\u0006\u0001P\u0011^=WU\f}`z\u000b\u000fICsi_\u0001";
      f[48] = "\u0006\u0013N\u001dV2\u0000\u001b\u001c_fa\r\u0017\u001aA11VEO-Xd\n\u0005B_\u00041\r\b";
      f[49] = "M_zFvd\u001fQ{Q\u001dϲt\nfQ|!\u0014^kPz";
      f[50] = "eS\u001f\u000bvNc[MIF\u001dnWKW\u0011M5\u0007\u0015;v\n7FCV7K0U";
      f[51] = "nUY\u0005H\u0012*VWY\"\u00068JZYe\u0016Q\u001e^\f^\u0014<_\u001f\u000bMxnUY\u0005H\u0012*VWY\"";
      f[52] = "P\"DrS!\b/\u0019(l2\n3G\";eQo\u001culg\u00179\u001fq\u0011?\u001adE";
      f[53] = "u-d\t~\u0016)ia\r\u000e\ns}y\u0004k\u0006sjj\r\u000e\u000bqp8\u00161W{p\u007finPrvs\u00142\u0014wr\u0003";
      f[54] = "^'dX/OX/6\u001a\u001f\u001cU#0\u0004HL\u000epjhv\bX-)Ve\u001b\f#";
      f[55] = "o\u0014Ixy\u000f=\u001aHo\u0012ϡVAUosJ6\u0015Xnu";
      f[56] = "4\u0017' _cf\u0019&74Ύ\rA3 O72\u0013=!X";
      f[57] = "cWvC\u0011`1YwTzơZ\bt\u0000\u000637I5\u0007\u0015";
      f[58] = "Q\u001d\u0005\u0011\u001eSFZ^\u0005e\tQbT\u000f\u001b\u0010]\u0004T\u001b\u0006\n";
      f[59] = "\t[ 67 [U!!\\ѿ0\u000e<!=ePZ1 ;";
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
               var12 = D(89881341907828L, 0L);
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
               var23 = D(89881341907828L, 0L);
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
               var23 = D(89881341907828L, 0L);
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
         if (var8 != 'o' && var8 != 'P' && var8 != 200 && var8 != 'Y') {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'R') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 244) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'o') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'P') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 200) {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_0285D3" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
