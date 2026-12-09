package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_3965;
import org.rusherhack.client.C_D4316F;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.client.input.EventInputTick;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.events.player.EventTravel;
import org.rusherhack.client.api.events.render.EventRenderEntity$State;
import org.rusherhack.client.api.system.IRotationManager;
import org.rusherhack.client.api.utils.RotationUtils;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class C_89894F implements IRotationManager, Globals {
   private boolean ȉ;
   private float Ժ;
   private boolean м;
   private float ҋ;
   private boolean Ə;
   private float Ӝ;
   public float ѳ;
   private float ŧ;
   private boolean Ѵ;
   public float ɓ;
   private boolean ɔ;
   public float ű;
   private long ϋ;
   public float ȁ;
   private static int Ԑ;
   private static final long b = C_D10D50.a(-781206256670647260L, 4930470302880073742L, MethodHandles.lookup().lookupClass()).a(217759671831533L);
   private static final Object[] e = new Object[153];
   private static final String[] f = new String[153];

   public boolean Ί() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_89894F.b J
      // 03: ldc2_w 124554661729544
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 4250781270653876963
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_89894F.Ģ ()I
      // 11: istore 3
      // 12: aload 0
      // 13: ldc2_w 4236788070209976654
      // 16: lload 1
      // 17: pop2
      // 18: pop2
      // 19: getfield org/rusherhack/client/impl/C_89894F.м Z
      // 1c: iload 3
      // 1d: ifeq 78
      // 20: ifne 64
      // 23: goto 33
      // 26: ldc2_w 4237309325290786913
      // 29: lload 1
      // 2a: pop2
      // 2b: pop2
      // 2c: checkcast net/minecraft/class_151
      // 2f: invokestatic org/rusherhack/client/impl/C_89894F.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 32: athrow
      // 33: aload 0
      // 34: ldc2_w 4250837651515485046
      // 37: lload 1
      // 38: pop2
      // 39: pop2
      // 3a: getfield org/rusherhack/client/impl/C_89894F.ɔ Z
      // 3d: iload 3
      // 3e: ifeq 7d
      // 41: goto 51
      // 44: ldc2_w 4237309325290786913
      // 47: lload 1
      // 48: pop2
      // 49: pop2
      // 4a: checkcast net/minecraft/class_151
      // 4d: invokestatic org/rusherhack/client/impl/C_89894F.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 50: athrow
      // 51: ifeq 79
      // 54: goto 64
      // 57: ldc2_w 4237309325290786913
      // 5a: lload 1
      // 5b: pop2
      // 5c: pop2
      // 5d: checkcast net/minecraft/class_151
      // 60: invokestatic org/rusherhack/client/impl/C_89894F.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 63: athrow
      // 64: bipush 1
      // 65: dup
      // 66: dup
      // 67: pop2
      // 68: goto 78
      // 6b: ldc2_w 4237309325290786913
      // 6e: lload 1
      // 6f: pop2
      // 70: pop2
      // 71: checkcast net/minecraft/class_151
      // 74: invokestatic org/rusherhack/client/impl/C_89894F.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 77: athrow
      // 78: ireturn
      // 79: bipush 0
      // 7a: bipush 1
      // 7b: dup
      // 7c: pop2
      // 7d: ireturn
   }

   @Override
   public void updateRotation(float param1, float param2, float param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_89894F.b J
      // 003: ldc2_w 6815012136544
      // 006: lxor
      // 007: lstore 4
      // 009: ldc2_w -8531991034430191078
      // 00c: lload 4
      // 00e: pop2
      // 00f: pop2
      // 010: invokestatic org/rusherhack/client/impl/C_89894F.Ω ()I
      // 013: istore 6
      // 015: aload 0
      // 016: astore 7
      // 018: aload 7
      // 01a: dup
      // 01b: dup_x1
      // 01c: fload 2
      // 01d: aload 7
      // 01f: dup_x2
      // 020: fload 1
      // 021: ldc2_w -8530597857007392522
      // 024: lload 4
      // 026: pop2
      // 027: pop2
      // 028: invokestatic net/minecraft/class_3532.method_15393 (F)F
      // 02b: ldc2_w -8530464642258454884
      // 02e: lload 4
      // 030: pop2
      // 031: pop2
      // 032: putfield org/rusherhack/client/impl/C_89894F.Ӝ F
      // 035: ldc2_w -8530597857007392522
      // 038: lload 4
      // 03a: pop2
      // 03b: pop2
      // 03c: invokestatic net/minecraft/class_3532.method_15393 (F)F
      // 03f: ldc2_w -8529796034568071988
      // 042: lload 4
      // 044: pop2
      // 045: pop2
      // 046: putfield org/rusherhack/client/impl/C_89894F.ҋ F
      // 049: ldc2_w -8533852852137144422
      // 04c: lload 4
      // 04e: pop2
      // 04f: pop2
      // 050: getfield org/rusherhack/client/impl/C_89894F.Ժ F
      // 053: fstore 1
      // 054: ldc2_w -8536497543316787264
      // 057: lload 4
      // 059: pop2
      // 05a: pop2
      // 05b: getfield org/rusherhack/client/impl/C_89894F.ŧ F
      // 05e: fstore 2
      // 05f: ldc2_w -8533852852137144422
      // 062: lload 4
      // 064: pop2
      // 065: pop2
      // 066: getfield org/rusherhack/client/impl/C_89894F.Ժ F
      // 069: ldc2_w -8530597857007392522
      // 06c: lload 4
      // 06e: pop2
      // 06f: pop2
      // 070: invokestatic net/minecraft/class_3532.method_15393 (F)F
      // 073: aload 7
      // 075: ldc2_w -8530464642258454884
      // 078: lload 4
      // 07a: pop2
      // 07b: pop2
      // 07c: getfield org/rusherhack/client/impl/C_89894F.Ӝ F
      // 07f: ldc2_w -8532214288010277177
      // 082: lload 4
      // 084: pop2
      // 085: pop2
      // 086: invokestatic net/minecraft/class_3532.method_15381 (FF)F
      // 089: dup
      // 08a: fstore 0
      // 08b: fconst_0
      // 08c: fcmpl
      // 08d: iload 6
      // 08f: ifne 0d3
      // 092: ifle 0ba
      // 095: goto 0a6
      // 098: ldc2_w -8528263968155311351
      // 09b: lload 4
      // 09d: pop2
      // 09e: pop2
      // 09f: checkcast net/minecraft/class_151
      // 0a2: invokestatic org/rusherhack/client/impl/C_89894F.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0a5: athrow
      // 0a6: fload 1
      // 0a7: fload 0
      // 0a8: fload 3
      // 0a9: ldc2_w -8532357255238449520
      // 0ac: lload 4
      // 0ae: pop2
      // 0af: pop2
      // 0b0: invokestatic java/lang/Math.min (FF)F
      // 0b3: fadd
      // 0b4: fstore 1
      // 0b5: aload 7
      // 0b7: goto 0f9
      // 0ba: fload 0
      // 0bb: fconst_0
      // 0bc: iload 6
      // 0be: ifne 0f5
      // 0c1: fcmpg
      // 0c2: goto 0d3
      // 0c5: ldc2_w -8528263968155311351
      // 0c8: lload 4
      // 0ca: pop2
      // 0cb: pop2
      // 0cc: checkcast net/minecraft/class_151
      // 0cf: invokestatic org/rusherhack/client/impl/C_89894F.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d2: athrow
      // 0d3: ifge 0f7
      // 0d6: fload 1
      // 0d7: fload 0
      // 0d8: fload 3
      // 0d9: fneg
      // 0da: ldc2_w -8533382626159915468
      // 0dd: lload 4
      // 0df: pop2
      // 0e0: pop2
      // 0e1: invokestatic java/lang/Math.max (FF)F
      // 0e4: goto 0f5
      // 0e7: ldc2_w -8528263968155311351
      // 0ea: lload 4
      // 0ec: pop2
      // 0ed: pop2
      // 0ee: checkcast net/minecraft/class_151
      // 0f1: invokestatic org/rusherhack/client/impl/C_89894F.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0f4: athrow
      // 0f5: fadd
      // 0f6: fstore 1
      // 0f7: aload 7
      // 0f9: ldc2_w -8536497543316787264
      // 0fc: lload 4
      // 0fe: pop2
      // 0ff: pop2
      // 100: getfield org/rusherhack/client/impl/C_89894F.ŧ F
      // 103: ldc2_w -8530597857007392522
      // 106: lload 4
      // 108: pop2
      // 109: pop2
      // 10a: invokestatic net/minecraft/class_3532.method_15393 (F)F
      // 10d: aload 7
      // 10f: ldc2_w -8529796034568071988
      // 112: lload 4
      // 114: pop2
      // 115: pop2
      // 116: getfield org/rusherhack/client/impl/C_89894F.ҋ F
      // 119: ldc2_w -8532214288010277177
      // 11c: lload 4
      // 11e: pop2
      // 11f: pop2
      // 120: invokestatic net/minecraft/class_3532.method_15381 (FF)F
      // 123: dup
      // 124: fstore 0
      // 125: fconst_0
      // 126: fcmpl
      // 127: iload 6
      // 129: ifne 16d
      // 12c: ifle 154
      // 12f: goto 140
      // 132: ldc2_w -8528263968155311351
      // 135: lload 4
      // 137: pop2
      // 138: pop2
      // 139: checkcast net/minecraft/class_151
      // 13c: invokestatic org/rusherhack/client/impl/C_89894F.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 13f: athrow
      // 140: fload 2
      // 141: fload 0
      // 142: fload 3
      // 143: ldc2_w -8532357255238449520
      // 146: lload 4
      // 148: pop2
      // 149: pop2
      // 14a: invokestatic java/lang/Math.min (FF)F
      // 14d: fadd
      // 14e: fstore 2
      // 14f: aload 7
      // 151: goto 193
      // 154: fload 0
      // 155: fconst_0
      // 156: iload 6
      // 158: ifne 18f
      // 15b: fcmpg
      // 15c: goto 16d
      // 15f: ldc2_w -8528263968155311351
      // 162: lload 4
      // 164: pop2
      // 165: pop2
      // 166: checkcast net/minecraft/class_151
      // 169: invokestatic org/rusherhack/client/impl/C_89894F.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 16c: athrow
      // 16d: ifge 191
      // 170: fload 2
      // 171: fload 0
      // 172: fload 3
      // 173: fneg
      // 174: ldc2_w -8533382626159915468
      // 177: lload 4
      // 179: pop2
      // 17a: pop2
      // 17b: invokestatic java/lang/Math.max (FF)F
      // 17e: goto 18f
      // 181: ldc2_w -8528263968155311351
      // 184: lload 4
      // 186: pop2
      // 187: pop2
      // 188: checkcast net/minecraft/class_151
      // 18b: invokestatic org/rusherhack/client/impl/C_89894F.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 18e: athrow
      // 18f: fadd
      // 190: fstore 2
      // 191: aload 7
      // 193: fload 1
      // 194: ldc2_w -8533440084630857664
      // 197: lload 4
      // 199: pop2
      // 19a: pop2
      // 19b: putfield org/rusherhack/client/impl/C_89894F.ȁ F
      // 19e: aload 7
      // 1a0: dup
      // 1a1: dup_x1
      // 1a2: bipush 3
      // 1a3: bipush 1
      // 1a4: ishr
      // 1a5: aload 7
      // 1a7: dup_x2
      // 1a8: fload 2
      // 1a9: ldc2_w -8535959399478108459
      // 1ac: lload 4
      // 1ae: pop2
      // 1af: pop2
      // 1b0: putfield org/rusherhack/client/impl/C_89894F.ѳ F
      // 1b3: bipush 1
      // 1b4: dup
      // 1b5: pop2
      // 1b6: ldc2_w -8536313776575965926
      // 1b9: lload 4
      // 1bb: pop2
      // 1bc: pop2
      // 1bd: putfield org/rusherhack/client/impl/C_89894F.Ѵ Z
      // 1c0: ldc2_w -8528417708343905898
      // 1c3: lload 4
      // 1c5: pop2
      // 1c6: pop2
      // 1c7: invokestatic java/lang/System.currentTimeMillis ()J
      // 1ca: ldc2_w -8533302098043510784
      // 1cd: lload 4
      // 1cf: pop2
      // 1d0: pop2
      // 1d1: putfield org/rusherhack/client/impl/C_89894F.ϋ J
      // 1d4: ldc2_w -8527870203120807142
      // 1d7: lload 4
      // 1d9: pop2
      // 1da: pop2
      // 1db: invokevirtual org/rusherhack/client/impl/C_89894F.ǹ ()Z
      // 1de: ldc2_w -8528569508237620698
      // 1e1: lload 4
      // 1e3: pop2
      // 1e4: pop2
      // 1e5: putfield org/rusherhack/client/impl/C_89894F.м Z
      // 1e8: iload 6
      // 1ea: ifeq 228
      // 1ed: ldc2_w -8535839636230175399
      // 1f0: lload 4
      // 1f2: pop2
      // 1f3: pop2
      // 1f4: invokestatic org/rusherhack/core/setting/Setting.ԉ ()Z
      // 1f7: ifeq 21d
      // 1fa: goto 20b
      // 1fd: ldc2_w -8528263968155311351
      // 200: lload 4
      // 202: pop2
      // 203: pop2
      // 204: checkcast net/minecraft/class_151
      // 207: invokestatic org/rusherhack/client/impl/C_89894F.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 20a: athrow
      // 20b: bipush 0
      // 20c: goto 21e
      // 20f: ldc2_w -8528263968155311351
      // 212: lload 4
      // 214: pop2
      // 215: pop2
      // 216: checkcast net/minecraft/class_151
      // 219: invokestatic org/rusherhack/client/impl/C_89894F.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 21c: athrow
      // 21d: bipush 1
      // 21e: ldc2_w -8530936122485201732
      // 221: lload 4
      // 223: pop2
      // 224: pop2
      // 225: invokestatic org/rusherhack/core/setting/Setting.Ǭ (Z)V
      // 228: return
   }

   @Subscribe
   private void Љ(EventInputTick param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_89894F.b J
      // 003: ldc2_w 76951871986171
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -5328044508630895088
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_89894F.Ģ ()I
      // 011: istore 4
      // 013: aload 0
      // 014: astore 6
      // 016: aload 6
      // 018: ldc2_w -5327887268789805850
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: invokevirtual org/rusherhack/client/impl/C_89894F.Ԅ ()Z
      // 021: iload 4
      // 023: ifeq 054
      // 026: ifeq 08a
      // 029: goto 039
      // 02c: ldc2_w -5314591890144174958
      // 02f: lload 2
      // 030: pop2
      // 031: pop2
      // 032: checkcast net/minecraft/class_151
      // 035: invokestatic org/rusherhack/client/impl/C_89894F.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 038: athrow
      // 039: aload 6
      // 03b: ldc2_w -5314479584935479875
      // 03e: lload 2
      // 03f: pop2
      // 040: pop2
      // 041: getfield org/rusherhack/client/impl/C_89894F.м Z
      // 044: goto 054
      // 047: ldc2_w -5314591890144174958
      // 04a: lload 2
      // 04b: pop2
      // 04c: pop2
      // 04d: checkcast net/minecraft/class_151
      // 050: invokestatic org/rusherhack/client/impl/C_89894F.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 053: athrow
      // 054: iload 4
      // 056: ifeq 087
      // 059: ifne 08b
      // 05c: goto 06c
      // 05f: ldc2_w -5314591890144174958
      // 062: lload 2
      // 063: pop2
      // 064: pop2
      // 065: checkcast net/minecraft/class_151
      // 068: invokestatic org/rusherhack/client/impl/C_89894F.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 06b: athrow
      // 06c: aload 6
      // 06e: ldc2_w -5328542420008228987
      // 071: lload 2
      // 072: pop2
      // 073: pop2
      // 074: getfield org/rusherhack/client/impl/C_89894F.ɔ Z
      // 077: goto 087
      // 07a: ldc2_w -5314591890144174958
      // 07d: lload 2
      // 07e: pop2
      // 07f: pop2
      // 080: checkcast net/minecraft/class_151
      // 083: invokestatic org/rusherhack/client/impl/C_89894F.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 086: athrow
      // 087: ifne 08b
      // 08a: return
      // 08b: aload 1
      // 08c: ldc2_w -5330591362240791704
      // 08f: lload 2
      // 090: pop2
      // 091: pop2
      // 092: invokevirtual org/rusherhack/client/api/events/client/input/EventInputTick.getInput ()Lorg/rusherhack/client/api/utils/objects/PlayerInput$Builder;
      // 095: astore 5
      // 097: ldc2_w -5315513096846520277
      // 09a: lload 2
      // 09b: pop2
      // 09c: pop2
      // 09d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0a0: ldc2_w -5331433274221347853
      // 0a3: lload 2
      // 0a4: pop2
      // 0a5: pop2
      // 0a6: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0a9: ldc2_w -5315007259627257895
      // 0ac: lload 2
      // 0ad: pop2
      // 0ae: pop2
      // 0af: invokevirtual net/minecraft/class_1297.method_36454 ()F
      // 0b2: dup
      // 0b3: fstore 0
      // 0b4: ldc 3.1415927
      // 0b6: fmul
      // 0b7: ldc 180.0
      // 0b9: fdiv
      // 0ba: f2d
      // 0bb: ldc2_w -5315742323021694451
      // 0be: lload 2
      // 0bf: pop2
      // 0c0: pop2
      // 0c1: invokestatic net/minecraft/class_3532.method_15374 (D)F
      // 0c4: fstore 7
      // 0c6: fload 0
      // 0c7: ldc 3.1415927
      // 0c9: fmul
      // 0ca: ldc 180.0
      // 0cc: fdiv
      // 0cd: f2d
      // 0ce: ldc2_w -5327413403755768688
      // 0d1: lload 2
      // 0d2: pop2
      // 0d3: pop2
      // 0d4: invokestatic net/minecraft/class_3532.method_15362 (D)F
      // 0d7: fstore 0
      // 0d8: aload 6
      // 0da: aload 5
      // 0dc: dup
      // 0dd: ldc2_w -5314688947455341583
      // 0e0: lload 2
      // 0e1: pop2
      // 0e2: pop2
      // 0e3: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput$Builder.x ()F
      // 0e6: fstore 5
      // 0e8: ldc2_w -5328038930299392598
      // 0eb: lload 2
      // 0ec: pop2
      // 0ed: pop2
      // 0ee: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput$Builder.y ()F
      // 0f1: fstore 8
      // 0f3: fload 5
      // 0f5: fload 0
      // 0f6: fmul
      // 0f7: fload 8
      // 0f9: fload 7
      // 0fb: fmul
      // 0fc: fsub
      // 0fd: fstore 9
      // 0ff: fload 8
      // 101: fload 0
      // 102: fmul
      // 103: fload 5
      // 105: fload 7
      // 107: fmul
      // 108: fadd
      // 109: fstore 5
      // 10b: iload 4
      // 10d: ifeq 149
      // 110: ldc2_w -5326729119500293503
      // 113: lload 2
      // 114: pop2
      // 115: pop2
      // 116: getfield org/rusherhack/client/impl/C_89894F.Ѵ Z
      // 119: ifeq 147
      // 11c: goto 12c
      // 11f: ldc2_w -5314591890144174958
      // 122: lload 2
      // 123: pop2
      // 124: pop2
      // 125: checkcast net/minecraft/class_151
      // 128: invokestatic org/rusherhack/client/impl/C_89894F.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 12b: athrow
      // 12c: aload 6
      // 12e: ldc2_w -5329901603730118693
      // 131: lload 2
      // 132: pop2
      // 133: pop2
      // 134: getfield org/rusherhack/client/impl/C_89894F.ȁ F
      // 137: goto 152
      // 13a: ldc2_w -5314591890144174958
      // 13d: lload 2
      // 13e: pop2
      // 13f: pop2
      // 140: checkcast net/minecraft/class_151
      // 143: invokestatic org/rusherhack/client/impl/C_89894F.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 146: athrow
      // 147: aload 6
      // 149: ldc2_w -5315696281916061395
      // 14c: lload 2
      // 14d: pop2
      // 14e: pop2
      // 14f: getfield org/rusherhack/client/impl/C_89894F.ɓ F
      // 152: fstore 0
      // 153: fload 0
      // 154: ldc 3.1415927
      // 156: fmul
      // 157: ldc 180.0
      // 159: fdiv
      // 15a: f2d
      // 15b: ldc2_w -5315742323021694451
      // 15e: lload 2
      // 15f: pop2
      // 160: pop2
      // 161: invokestatic net/minecraft/class_3532.method_15374 (D)F
      // 164: fstore 7
      // 166: fload 0
      // 167: ldc 3.1415927
      // 169: fmul
      // 16a: ldc 180.0
      // 16c: fdiv
      // 16d: f2d
      // 16e: ldc2_w -5327413403755768688
      // 171: lload 2
      // 172: pop2
      // 173: pop2
      // 174: invokestatic net/minecraft/class_3532.method_15362 (D)F
      // 177: fstore 0
      // 178: bipush 3
      // 179: bipush 1
      // 17a: dup
      // 17b: pop2
      // 17c: newarray 10
      // 17e: bipush 1
      // 17f: dup
      // 180: pop2
      // 181: dup
      // 182: bipush 3
      // 183: bipush 3
      // 184: ixor
      // 185: bipush 1
      // 186: dup
      // 187: pop2
      // 188: bipush -1
      // 189: bipush 1
      // 18a: dup
      // 18b: pop2
      // 18c: iastore
      // 18d: dup
      // 18e: bipush 1
      // 18f: dup
      // 190: pop2
      // 191: bipush 3
      // 192: bipush 2
      // 193: ishr
      // 194: bipush 2
      // 195: bipush 3
      // 196: ixor
      // 197: dup_x1
      // 198: dup
      // 199: pop2
      // 19a: iastore
      // 19b: dup
      // 19c: bipush 2
      // 19d: bipush 1
      // 19e: dup
      // 19f: pop2
      // 1a0: bipush 3
      // 1a1: bipush 5
      // 1a2: iand
      // 1a3: dup
      // 1a4: dup
      // 1a5: pop2
      // 1a6: iastore
      // 1a7: astore 8
      // 1a9: ldc 3.4028235E38
      // 1ab: fstore 10
      // 1ad: bipush 3
      // 1ae: bipush 4
      // 1af: iand
      // 1b0: bipush 1
      // 1b1: dup
      // 1b2: pop2
      // 1b3: istore 11
      // 1b5: bipush 2
      // 1b6: bipush 5
      // 1b7: iand
      // 1b8: bipush 1
      // 1b9: dup
      // 1ba: pop2
      // 1bb: istore 12
      // 1bd: bipush 3
      // 1be: bipush 4
      // 1bf: iand
      // 1c0: bipush 1
      // 1c1: dup
      // 1c2: pop2
      // 1c3: istore 13
      // 1c5: bipush 3
      // 1c6: bipush 4
      // 1c7: iand
      // 1c8: bipush 1
      // 1c9: dup
      // 1ca: pop2
      // 1cb: istore 14
      // 1cd: aload 8
      // 1cf: dup
      // 1d0: astore 15
      // 1d2: arraylength
      // 1d3: istore 16
      // 1d5: bipush 3
      // 1d6: bipush 3
      // 1d7: ixor
      // 1d8: bipush 1
      // 1d9: dup
      // 1da: pop2
      // 1db: dup
      // 1dc: istore 17
      // 1de: iload 16
      // 1e0: if_icmpge 37b
      // 1e3: aload 8
      // 1e5: aload 15
      // 1e7: iload 17
      // 1e9: iaload
      // 1ea: istore 18
      // 1ec: dup
      // 1ed: astore 19
      // 1ef: arraylength
      // 1f0: istore 20
      // 1f2: iload 4
      // 1f4: ifeq 3b2
      // 1f7: bipush 5
      // 1f8: bipush 3
      // 1f9: ishr
      // 1fa: bipush 1
      // 1fb: dup
      // 1fc: pop2
      // 1fd: dup
      // 1fe: istore 21
      // 200: iload 20
      // 202: if_icmpge 373
      // 205: aload 19
      // 207: iload 21
      // 209: iaload
      // 20a: istore 22
      // 20c: iload 18
      // 20e: i2f
      // 20f: fload 0
      // 210: fmul
      // 211: iload 22
      // 213: i2f
      // 214: fload 7
      // 216: fmul
      // 217: fsub
      // 218: fstore 23
      // 21a: iload 22
      // 21c: i2f
      // 21d: fload 0
      // 21e: fmul
      // 21f: iload 18
      // 221: i2f
      // 222: fload 7
      // 224: fmul
      // 225: fadd
      // 226: fstore 24
      // 228: fload 9
      // 22a: fload 23
      // 22c: fsub
      // 22d: fstore 23
      // 22f: fload 5
      // 231: fload 24
      // 233: fsub
      // 234: fstore 24
      // 236: fload 23
      // 238: dup
      // 239: fmul
      // 23a: fload 24
      // 23c: dup
      // 23d: fmul
      // 23e: fadd
      // 23f: ldc2_w -5331644430107719310
      // 242: lload 2
      // 243: pop2
      // 244: pop2
      // 245: invokestatic net/minecraft/class_3532.method_15355 (F)F
      // 248: dup
      // 249: fstore 23
      // 24b: fload 10
      // 24d: fcmpg
      // 24e: iload 4
      // 250: ifeq 378
      // 253: iload 4
      // 255: ifeq 370
      // 258: goto 268
      // 25b: ldc2_w -5314591890144174958
      // 25e: lload 2
      // 25f: pop2
      // 260: pop2
      // 261: checkcast net/minecraft/class_151
      // 264: invokestatic org/rusherhack/client/impl/C_89894F.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 267: athrow
      // 268: ifge 36b
      // 26b: goto 27b
      // 26e: ldc2_w -5314591890144174958
      // 271: lload 2
      // 272: pop2
      // 273: pop2
      // 274: checkcast net/minecraft/class_151
      // 277: invokestatic org/rusherhack/client/impl/C_89894F.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 27a: athrow
      // 27b: fload 23
      // 27d: fstore 10
      // 27f: iload 22
      // 281: bipush 5
      // 282: bipush 2
      // 283: ishr
      // 284: dup
      // 285: dup
      // 286: pop2
      // 287: iload 4
      // 289: ifeq 2b7
      // 28c: if_icmpne 2b5
      // 28f: goto 29f
      // 292: ldc2_w -5314591890144174958
      // 295: lload 2
      // 296: pop2
      // 297: pop2
      // 298: checkcast net/minecraft/class_151
      // 29b: invokestatic org/rusherhack/client/impl/C_89894F.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 29e: athrow
      // 29f: bipush 4
      // 2a0: bipush 5
      // 2a1: ixor
      // 2a2: dup
      // 2a3: dup
      // 2a4: pop2
      // 2a5: goto 2b9
      // 2a8: ldc2_w -5314591890144174958
      // 2ab: lload 2
      // 2ac: pop2
      // 2ad: pop2
      // 2ae: checkcast net/minecraft/class_151
      // 2b1: invokestatic org/rusherhack/client/impl/C_89894F.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2b4: athrow
      // 2b5: bipush 0
      // 2b6: bipush 1
      // 2b7: dup
      // 2b8: pop2
      // 2b9: istore 11
      // 2bb: iload 22
      // 2bd: bipush -1
      // 2be: bipush 1
      // 2bf: dup
      // 2c0: pop2
      // 2c1: iload 4
      // 2c3: ifeq 2f1
      // 2c6: if_icmpne 2ef
      // 2c9: goto 2d9
      // 2cc: ldc2_w -5314591890144174958
      // 2cf: lload 2
      // 2d0: pop2
      // 2d1: pop2
      // 2d2: checkcast net/minecraft/class_151
      // 2d5: invokestatic org/rusherhack/client/impl/C_89894F.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2d8: athrow
      // 2d9: bipush 3
      // 2da: bipush 5
      // 2db: iand
      // 2dc: dup
      // 2dd: dup
      // 2de: pop2
      // 2df: goto 2f3
      // 2e2: ldc2_w -5314591890144174958
      // 2e5: lload 2
      // 2e6: pop2
      // 2e7: pop2
      // 2e8: checkcast net/minecraft/class_151
      // 2eb: invokestatic org/rusherhack/client/impl/C_89894F.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2ee: athrow
      // 2ef: bipush 0
      // 2f0: bipush 1
      // 2f1: dup
      // 2f2: pop2
      // 2f3: istore 12
      // 2f5: iload 18
      // 2f7: bipush 2
      // 2f8: bipush 3
      // 2f9: ixor
      // 2fa: dup
      // 2fb: dup
      // 2fc: pop2
      // 2fd: iload 4
      // 2ff: ifeq 32d
      // 302: if_icmpne 32b
      // 305: goto 315
      // 308: ldc2_w -5314591890144174958
      // 30b: lload 2
      // 30c: pop2
      // 30d: pop2
      // 30e: checkcast net/minecraft/class_151
      // 311: invokestatic org/rusherhack/client/impl/C_89894F.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 314: athrow
      // 315: bipush 2
      // 316: bipush 3
      // 317: ixor
      // 318: dup
      // 319: dup
      // 31a: pop2
      // 31b: goto 32f
      // 31e: ldc2_w -5314591890144174958
      // 321: lload 2
      // 322: pop2
      // 323: pop2
      // 324: checkcast net/minecraft/class_151
      // 327: invokestatic org/rusherhack/client/impl/C_89894F.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 32a: athrow
      // 32b: bipush 0
      // 32c: bipush 1
      // 32d: dup
      // 32e: pop2
      // 32f: istore 13
      // 331: iload 18
      // 333: bipush -1
      // 334: bipush 1
      // 335: dup
      // 336: pop2
      // 337: iload 4
      // 339: ifeq 367
      // 33c: if_icmpne 365
      // 33f: goto 34f
      // 342: ldc2_w -5314591890144174958
      // 345: lload 2
      // 346: pop2
      // 347: pop2
      // 348: checkcast net/minecraft/class_151
      // 34b: invokestatic org/rusherhack/client/impl/C_89894F.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 34e: athrow
      // 34f: bipush 3
      // 350: bipush 5
      // 351: iand
      // 352: dup
      // 353: dup
      // 354: pop2
      // 355: goto 369
      // 358: ldc2_w -5314591890144174958
      // 35b: lload 2
      // 35c: pop2
      // 35d: pop2
      // 35e: checkcast net/minecraft/class_151
      // 361: invokestatic org/rusherhack/client/impl/C_89894F.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 364: athrow
      // 365: bipush 0
      // 366: bipush 1
      // 367: dup
      // 368: pop2
      // 369: istore 14
      // 36b: iinc 21 1
      // 36e: iload 21
      // 370: goto 200
      // 373: iinc 17 1
      // 376: iload 17
      // 378: goto 1de
      // 37b: aload 1
      // 37c: ldc2_w -5330591362240791704
      // 37f: lload 2
      // 380: pop2
      // 381: pop2
      // 382: invokevirtual org/rusherhack/client/api/events/client/input/EventInputTick.getInput ()Lorg/rusherhack/client/api/utils/objects/PlayerInput$Builder;
      // 385: iload 11
      // 387: ldc2_w -5331760595747816228
      // 38a: lload 2
      // 38b: pop2
      // 38c: pop2
      // 38d: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput$Builder.forward (Z)Lorg/rusherhack/client/api/utils/objects/PlayerInput$Builder;
      // 390: iload 12
      // 392: ldc2_w -5315844861926141667
      // 395: lload 2
      // 396: pop2
      // 397: pop2
      // 398: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput$Builder.backwards (Z)Lorg/rusherhack/client/api/utils/objects/PlayerInput$Builder;
      // 39b: iload 13
      // 39d: ldc2_w -5315287234923220144
      // 3a0: lload 2
      // 3a1: pop2
      // 3a2: pop2
      // 3a3: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput$Builder.left (Z)Lorg/rusherhack/client/api/utils/objects/PlayerInput$Builder;
      // 3a6: iload 14
      // 3a8: ldc2_w -5329605967906402193
      // 3ab: lload 2
      // 3ac: pop2
      // 3ad: pop2
      // 3ae: invokevirtual org/rusherhack/client/api/utils/objects/PlayerInput$Builder.right (Z)Lorg/rusherhack/client/api/utils/objects/PlayerInput$Builder;
      // 3b1: pop
      // 3b2: return
   }

   public void ř(class_243 param1, class_2338 param2, class_2350 param3, float param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_89894F.b J
      // 003: ldc2_w 132512116665174
      // 006: lxor
      // 007: lstore 5
      // 009: aload 0
      // 00a: astore 8
      // 00c: ldc2_w 4946015375978349757
      // 00f: lload 5
      // 011: invokedynamic Þ (JJ)I bsm=org/rusherhack/client/impl/C_89894F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 016: aload 2
      // 017: aload 3
      // 018: ldc2_w 4941101545733251952
      // 01b: lload 5
      // 01d: invokedynamic Þ (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/impl/C_89894F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 022: astore 0
      // 023: istore 7
      // 025: aload 1
      // 026: aload 0
      // 027: ldc2_w 4942453364138877151
      // 02a: lload 5
      // 02c: invokedynamic Þ (Ljava/lang/Object;Ljava/lang/Object;JJ)[F bsm=org/rusherhack/client/impl/C_89894F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 031: astore 0
      // 032: aload 8
      // 034: aload 0
      // 035: dup
      // 036: bipush 2
      // 037: bipush 5
      // 038: iand
      // 039: bipush 1
      // 03a: dup
      // 03b: pop2
      // 03c: faload
      // 03d: fstore 0
      // 03e: bipush 4
      // 03f: bipush 5
      // 040: ixor
      // 041: dup
      // 042: dup
      // 043: pop2
      // 044: faload
      // 045: fstore 9
      // 047: ldc2_w 4940613227330166316
      // 04a: lload 5
      // 04c: invokedynamic ø (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_89894F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 051: ifeq 1a7
      // 054: ldc2_w 4942344866527715974
      // 057: lload 5
      // 059: invokedynamic G (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/C_89894F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05e: ldc2_w 4949399739478853982
      // 061: lload 5
      // 063: invokedynamic õ (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/C_89894F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 068: ldc2_w 4940572445851618676
      // 06b: lload 5
      // 06d: invokedynamic ø (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/C_89894F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 072: dup
      // 073: fstore 10
      // 075: ldc2_w 4942344866527715974
      // 078: lload 5
      // 07a: invokedynamic G (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/C_89894F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07f: ldc2_w 4949399739478853982
      // 082: lload 5
      // 084: invokedynamic õ (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/C_89894F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: ldc2_w 4940572445851618676
      // 08c: lload 5
      // 08e: invokedynamic ø (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/C_89894F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093: ldc_w 360.0
      // 096: fadd
      // 097: fcmpg
      // 098: ifge 1a7
      // 09b: aload 8
      // 09d: iload 7
      // 09f: ifeq 1a9
      // 0a2: goto 0b0
      // 0a5: ldc2_w 4941569938022346303
      // 0a8: lload 5
      // 0aa: invokedynamic Þ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_89894F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0af: athrow
      // 0b0: aload 1
      // 0b1: aload 2
      // 0b2: fload 10
      // 0b4: fload 9
      // 0b6: ldc2_w 4948497097379890659
      // 0b9: lload 5
      // 0bb: invokedynamic ø (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;FFJJ)Lnet/minecraft/class_3965; bsm=org/rusherhack/client/impl/C_89894F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c0: dup
      // 0c1: astore 11
      // 0c3: ldc2_w 4953927382241200544
      // 0c6: lload 5
      // 0c8: invokedynamic ø (Ljava/lang/Object;JJ)Lnet/minecraft/class_239$class_240; bsm=org/rusherhack/client/impl/C_89894F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd: ldc2_w 4948463412325911494
      // 0d0: lload 5
      // 0d2: invokedynamic G (JJ)Lnet/minecraft/class_239$class_240; bsm=org/rusherhack/client/impl/C_89894F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d7: iload 7
      // 0d9: ifeq 157
      // 0dc: if_acmpeq 12a
      // 0df: goto 0ed
      // 0e2: ldc2_w 4941569938022346303
      // 0e5: lload 5
      // 0e7: invokedynamic Þ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_89894F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: athrow
      // 0ed: aload 3
      // 0ee: iload 7
      // 0f0: ifeq 113
      // 0f3: goto 101
      // 0f6: ldc2_w 4941569938022346303
      // 0f9: lload 5
      // 0fb: invokedynamic Þ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_89894F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: athrow
      // 101: ifnull 122
      // 104: goto 112
      // 107: ldc2_w 4941569938022346303
      // 10a: lload 5
      // 10c: invokedynamic Þ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_89894F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 111: athrow
      // 112: aload 3
      // 113: aload 11
      // 115: ldc2_w 4946788295181919540
      // 118: lload 5
      // 11a: invokedynamic ø (Ljava/lang/Object;JJ)Lnet/minecraft/class_2350; bsm=org/rusherhack/client/impl/C_89894F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11f: if_acmpne 12a
      // 122: fload 10
      // 124: fstore 0
      // 125: aload 8
      // 127: goto 1a9
      // 12a: aload 8
      // 12c: aload 1
      // 12d: aload 2
      // 12e: fload 10
      // 130: ldc_w 45.0
      // 133: fsub
      // 134: fload 9
      // 136: ldc2_w 4948497097379890659
      // 139: lload 5
      // 13b: invokedynamic ø (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;FFJJ)Lnet/minecraft/class_3965; bsm=org/rusherhack/client/impl/C_89894F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 140: dup
      // 141: astore 11
      // 143: ldc2_w 4953927382241200544
      // 146: lload 5
      // 148: invokedynamic ø (Ljava/lang/Object;JJ)Lnet/minecraft/class_239$class_240; bsm=org/rusherhack/client/impl/C_89894F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14d: ldc2_w 4948463412325911494
      // 150: lload 5
      // 152: invokedynamic G (JJ)Lnet/minecraft/class_239$class_240; bsm=org/rusherhack/client/impl/C_89894F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 157: if_acmpeq 19b
      // 15a: aload 3
      // 15b: iload 7
      // 15d: ifeq 180
      // 160: goto 16e
      // 163: ldc2_w 4941569938022346303
      // 166: lload 5
      // 168: invokedynamic Þ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_89894F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16d: athrow
      // 16e: ifnull 18f
      // 171: goto 17f
      // 174: ldc2_w 4941569938022346303
      // 177: lload 5
      // 179: invokedynamic Þ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_89894F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17e: athrow
      // 17f: aload 3
      // 180: aload 11
      // 182: ldc2_w 4946788295181919540
      // 185: lload 5
      // 187: invokedynamic ø (Ljava/lang/Object;JJ)Lnet/minecraft/class_2350; bsm=org/rusherhack/client/impl/C_89894F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18c: if_acmpne 19b
      // 18f: fload 10
      // 191: ldc_w 45.0
      // 194: fsub
      // 195: fstore 0
      // 196: aload 8
      // 198: goto 1a9
      // 19b: fload 10
      // 19d: ldc_w 90.0
      // 1a0: fadd
      // 1a1: dup
      // 1a2: fstore 10
      // 1a4: goto 075
      // 1a7: aload 8
      // 1a9: fload 0
      // 1aa: fload 9
      // 1ac: fload 4
      // 1ae: ldc2_w 4945652338625008287
      // 1b1: lload 5
      // 1b3: invokedynamic ø (Ljava/lang/Object;FFFJJ)V bsm=org/rusherhack/client/impl/C_89894F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b8: return
   }

   @Subscribe(
      priority = -999
   )
   private void Ȟ(EventPlayerUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_89894F.b J
      // 003: ldc2_w 53423388686143
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -2825288766557398828
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_89894F.Ģ ()I
      // 011: istore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 1
      // 018: iload 4
      // 01a: ifeq 0a3
      // 01d: ldc2_w -2824883228143160798
      // 020: lload 2
      // 021: pop2
      // 022: pop2
      // 023: invokevirtual org/rusherhack/client/impl/C_89894F.Ԅ ()Z
      // 026: ifeq 072
      // 029: goto 039
      // 02c: ldc2_w -2811737383627869610
      // 02f: lload 2
      // 030: pop2
      // 031: pop2
      // 032: checkcast net/minecraft/class_151
      // 035: invokestatic org/rusherhack/client/impl/C_89894F.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 038: athrow
      // 039: aload 0
      // 03a: aload 1
      // 03b: dup_x1
      // 03c: aload 0
      // 03d: aload 1
      // 03e: ldc2_w -2824856681345332961
      // 041: lload 2
      // 042: pop2
      // 043: pop2
      // 044: getfield org/rusherhack/client/impl/C_89894F.ȁ F
      // 047: ldc2_w -2824037135773809830
      // 04a: lload 2
      // 04b: pop2
      // 04c: pop2
      // 04d: invokevirtual org/rusherhack/client/api/events/player/EventPlayerUpdate.setYaw (F)V
      // 050: ldc2_w -2822322640750309494
      // 053: lload 2
      // 054: pop2
      // 055: pop2
      // 056: getfield org/rusherhack/client/impl/C_89894F.ѳ F
      // 059: ldc2_w -2811447030893025712
      // 05c: lload 2
      // 05d: pop2
      // 05e: pop2
      // 05f: invokevirtual org/rusherhack/client/api/events/player/EventPlayerUpdate.setPitch (F)V
      // 062: goto 0d3
      // 065: ldc2_w -2811737383627869610
      // 068: lload 2
      // 069: pop2
      // 06a: pop2
      // 06b: checkcast net/minecraft/class_151
      // 06e: invokestatic org/rusherhack/client/impl/C_89894F.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 071: athrow
      // 072: aload 1
      // 073: dup
      // 074: ldc2_w -2810258905993396497
      // 077: lload 2
      // 078: pop2
      // 079: pop2
      // 07a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 07d: ldc2_w -2826425732594215625
      // 080: lload 2
      // 081: pop2
      // 082: pop2
      // 083: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 086: ldc2_w -2812154486180605667
      // 089: lload 2
      // 08a: pop2
      // 08b: pop2
      // 08c: invokevirtual net/minecraft/class_1297.method_36454 ()F
      // 08f: dup_x1
      // 090: ldc2_w -2824856681345332961
      // 093: lload 2
      // 094: pop2
      // 095: pop2
      // 096: putfield org/rusherhack/client/impl/C_89894F.ȁ F
      // 099: ldc2_w -2827551112396150845
      // 09c: lload 2
      // 09d: pop2
      // 09e: pop2
      // 09f: putfield org/rusherhack/client/impl/C_89894F.Ӝ F
      // 0a2: aload 1
      // 0a3: dup
      // 0a4: ldc2_w -2810258905993396497
      // 0a7: lload 2
      // 0a8: pop2
      // 0a9: pop2
      // 0aa: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0ad: ldc2_w -2826425732594215625
      // 0b0: lload 2
      // 0b1: pop2
      // 0b2: pop2
      // 0b3: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0b6: ldc2_w -2812408541424981045
      // 0b9: lload 2
      // 0ba: pop2
      // 0bb: pop2
      // 0bc: invokevirtual net/minecraft/class_1297.method_36455 ()F
      // 0bf: dup_x1
      // 0c0: ldc2_w -2822322640750309494
      // 0c3: lload 2
      // 0c4: pop2
      // 0c5: pop2
      // 0c6: putfield org/rusherhack/client/impl/C_89894F.ѳ F
      // 0c9: ldc2_w -2810486860978944621
      // 0cc: lload 2
      // 0cd: pop2
      // 0ce: pop2
      // 0cf: putfield org/rusherhack/client/impl/C_89894F.ҋ F
      // 0d2: aload 1
      // 0d3: aload 0
      // 0d4: ldc2_w -2824298789721539014
      // 0d7: lload 2
      // 0d8: pop2
      // 0d9: pop2
      // 0da: invokevirtual org/rusherhack/client/api/events/player/EventPlayerUpdate.getYaw ()F
      // 0dd: ldc2_w -2810258905993396497
      // 0e0: lload 2
      // 0e1: pop2
      // 0e2: pop2
      // 0e3: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0e6: ldc2_w -2826425732594215625
      // 0e9: lload 2
      // 0ea: pop2
      // 0eb: pop2
      // 0ec: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0ef: ldc2_w -2812154486180605667
      // 0f2: lload 2
      // 0f3: pop2
      // 0f4: pop2
      // 0f5: invokevirtual net/minecraft/class_1297.method_36454 ()F
      // 0f8: fcmpl
      // 0f9: iload 4
      // 0fb: ifeq 173
      // 0fe: ifne 15f
      // 101: goto 111
      // 104: ldc2_w -2811737383627869610
      // 107: lload 2
      // 108: pop2
      // 109: pop2
      // 10a: checkcast net/minecraft/class_151
      // 10d: invokestatic org/rusherhack/client/impl/C_89894F.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 110: athrow
      // 111: aload 0
      // 112: ldc2_w -2825391650482996614
      // 115: lload 2
      // 116: pop2
      // 117: pop2
      // 118: invokevirtual org/rusherhack/client/api/events/player/EventPlayerUpdate.getPitch ()F
      // 11b: ldc2_w -2810258905993396497
      // 11e: lload 2
      // 11f: pop2
      // 120: pop2
      // 121: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 124: ldc2_w -2826425732594215625
      // 127: lload 2
      // 128: pop2
      // 129: pop2
      // 12a: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 12d: ldc2_w -2812408541424981045
      // 130: lload 2
      // 131: pop2
      // 132: pop2
      // 133: invokevirtual net/minecraft/class_1297.method_36455 ()F
      // 136: fcmpl
      // 137: iload 4
      // 139: ifeq 177
      // 13c: goto 14c
      // 13f: ldc2_w -2811737383627869610
      // 142: lload 2
      // 143: pop2
      // 144: pop2
      // 145: checkcast net/minecraft/class_151
      // 148: invokestatic org/rusherhack/client/impl/C_89894F.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 14b: athrow
      // 14c: ifeq 176
      // 14f: goto 15f
      // 152: ldc2_w -2811737383627869610
      // 155: lload 2
      // 156: pop2
      // 157: pop2
      // 158: checkcast net/minecraft/class_151
      // 15b: invokestatic org/rusherhack/client/impl/C_89894F.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 15e: athrow
      // 15f: bipush 1
      // 160: dup
      // 161: dup
      // 162: pop2
      // 163: goto 173
      // 166: ldc2_w -2811737383627869610
      // 169: lload 2
      // 16a: pop2
      // 16b: pop2
      // 16c: checkcast net/minecraft/class_151
      // 16f: invokestatic org/rusherhack/client/impl/C_89894F.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 172: athrow
      // 173: goto 17a
      // 176: bipush 0
      // 177: bipush 1
      // 178: dup
      // 179: pop2
      // 17a: ldc2_w -2824243812625735711
      // 17d: lload 2
      // 17e: pop2
      // 17f: pop2
      // 180: putfield org/rusherhack/client/impl/C_89894F.ȉ Z
      // 183: aload 0
      // 184: aload 1
      // 185: dup_x1
      // 186: aload 0
      // 187: ldc2_w -2824298789721539014
      // 18a: lload 2
      // 18b: pop2
      // 18c: pop2
      // 18d: invokevirtual org/rusherhack/client/api/events/player/EventPlayerUpdate.getYaw ()F
      // 190: ldc2_w -2824147637885526331
      // 193: lload 2
      // 194: pop2
      // 195: pop2
      // 196: putfield org/rusherhack/client/impl/C_89894F.Ժ F
      // 199: ldc2_w -2825391650482996614
      // 19c: lload 2
      // 19d: pop2
      // 19e: pop2
      // 19f: invokevirtual org/rusherhack/client/api/events/player/EventPlayerUpdate.getPitch ()F
      // 1a2: ldc2_w -2821661218465251681
      // 1a5: lload 2
      // 1a6: pop2
      // 1a7: pop2
      // 1a8: putfield org/rusherhack/client/impl/C_89894F.ŧ F
      // 1ab: return
   }

   @Override
   public void updateRotation(class_2338 var1, class_2350 var2, float var3) {
      long var4 = b ^ 60639224790695L;
      class_243 var7 = b<"ø">(b<"õ">(b<"G">(-3357446878948247689L, var4), -3360103732332471121L, var4), -3361296602655237174L, var4);
      b<"ø">(this, var7, var1, var2, var3, -3359705173665409136L, var4);
   }

   @Override
   public void updateRotation(class_3965 param1, float param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_89894F.b J
      // 03: ldc2_w 42249295757641
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w 3364583670443420979
      // 0b: lload 3
      // 0c: invokedynamic Þ (JJ)I bsm=org/rusherhack/client/impl/C_89894F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: istore 5
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 0
      // 18: ldc2_w 3364987244270396293
      // 1b: lload 3
      // 1c: invokedynamic ø (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/impl/C_89894F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21: dup
      // 22: astore 6
      // 24: ldc2_w 3368024346810345776
      // 27: lload 3
      // 28: invokedynamic G (JJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/impl/C_89894F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d: ldc2_w 3368327995819523779
      // 30: lload 3
      // 31: invokedynamic ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_89894F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36: iload 5
      // 38: ifne 88
      // 3b: ifne 8b
      // 3e: goto 4b
      // 41: ldc2_w 3354237539789718560
      // 44: lload 3
      // 45: invokedynamic Þ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_89894F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: athrow
      // 4b: aload 6
      // 4d: iload 5
      // 4f: ifne b7
      // 52: goto 5f
      // 55: ldc2_w 3354237539789718560
      // 58: lload 3
      // 59: invokedynamic Þ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_89894F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: athrow
      // 5f: aload 0
      // 60: ldc2_w 3353328277946636876
      // 63: lload 3
      // 64: invokedynamic ø (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=org/rusherhack/client/impl/C_89894F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 69: ldc2_w 3367800003719833438
      // 6c: lload 3
      // 6d: invokedynamic Þ (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/impl/C_89894F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72: ldc2_w 3368327995819523779
      // 75: lload 3
      // 76: invokedynamic ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_89894F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b: goto 88
      // 7e: ldc2_w 3354237539789718560
      // 81: lload 3
      // 82: invokedynamic Þ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_89894F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 87: athrow
      // 88: ifeq b5
      // 8b: aload 1
      // 8c: aload 0
      // 8d: ldc2_w 3353328277946636876
      // 90: lload 3
      // 91: invokedynamic ø (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=org/rusherhack/client/impl/C_89894F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 96: aload 0
      // 97: ldc2_w 3366963362180140843
      // 9a: lload 3
      // 9b: invokedynamic ø (Ljava/lang/Object;JJ)Lnet/minecraft/class_2350; bsm=org/rusherhack/client/impl/C_89894F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a0: fload 2
      // a1: ldc2_w 3360763597145042231
      // a4: lload 3
      // a5: invokedynamic ø (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;FJJ)V bsm=org/rusherhack/client/impl/C_89894F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // aa: return
      // ab: ldc2_w 3354237539789718560
      // ae: lload 3
      // af: invokedynamic Þ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_89894F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b4: athrow
      // b5: aload 6
      // b7: ldc2_w 3367284031166370673
      // ba: lload 3
      // bb: invokedynamic Þ (Ljava/lang/Object;JJ)[F bsm=org/rusherhack/client/impl/C_89894F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c0: astore 0
      // c1: aload 1
      // c2: aload 0
      // c3: bipush 3
      // c4: bipush 4
      // c5: iand
      // c6: bipush 1
      // c7: dup
      // c8: pop2
      // c9: faload
      // ca: aload 0
      // cb: bipush 3
      // cc: bipush 5
      // cd: iand
      // ce: dup
      // cf: dup
      // d0: pop2
      // d1: faload
      // d2: fload 2
      // d3: ldc2_w 3367885966238988416
      // d6: lload 3
      // d7: invokedynamic ø (Ljava/lang/Object;FFFJJ)V bsm=org/rusherhack/client/impl/C_89894F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // dc: return
   }

   @Override
   public void updateRotation(class_1297 var1, float var2) {
      long var3 = b ^ 195760288331L;
      int var10003 = 5 >> 2;
      class_243 var8 = b<"Þ">(var1, (boolean)(5 >> 2), -2481971719641867132L, var3);
      long var10001 = -2469986088581029773L;
      float[] var6 = RotationUtils.getRotations(var8);
      int var10002 = 2 & 5;
      boolean var10004 = true;
      float var9 = var6[var10002];
      int var10005 = 3 & 5;
      float var10 = var6[3 & 5];
      long var11 = -2468249465500316798L;
      this.updateRotation(var9, var10, var2);
   }

   @Deprecated
   public boolean j(class_1297 var1, float var2, float var3) {
      long var4 = b ^ 46358607726727L;
      return b<"Þ">(var1, var2, var3, -6377205464799740882L, var4);
   }

   public class_3965 Ζ(class_2338 var1, float var2, float var3) {
      long var4 = b ^ 120539238466752L;
      class_243 var7 = b<"ø">(b<"õ">(b<"G">(-6124709273289765616L, var4), -6108611782642391352L, var4), -6107694682063527507L, var4);
      return b<"ø">(this, var7, var1, var2, var3, -6108426176605672843L, var4);
   }

   @Subscribe(
      stage = Stage.ALL,
      priority = -999
   )
   private void Δ(EventPacket$Send param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_89894F.b J
      // 003: ldc2_w 1542945537238
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 5990842092246750013
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_89894F.Ģ ()I
      // 011: istore 4
      // 013: aload 0
      // 014: astore 6
      // 016: aload 1
      // 017: ldc2_w 5993096417781114705
      // 01a: lload 2
      // 01b: pop2
      // 01c: pop2
      // 01d: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 020: dup
      // 021: astore 0
      // 022: iload 4
      // 024: ifeq 04e
      // 027: instanceof net/minecraft/class_2828
      // 02a: ifeq 151
      // 02d: goto 03d
      // 030: ldc2_w 5986271603565935039
      // 033: lload 2
      // 034: pop2
      // 035: pop2
      // 036: checkcast net/minecraft/class_151
      // 039: invokestatic org/rusherhack/client/impl/C_89894F.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 03c: athrow
      // 03d: aload 0
      // 03e: goto 04e
      // 041: ldc2_w 5986271603565935039
      // 044: lload 2
      // 045: pop2
      // 046: pop2
      // 047: checkcast net/minecraft/class_151
      // 04a: invokestatic org/rusherhack/client/impl/C_89894F.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 04d: athrow
      // 04e: checkcast net/minecraft/class_2828
      // 051: dup
      // 052: astore 5
      // 054: ldc2_w 5997994695022930375
      // 057: lload 2
      // 058: pop2
      // 059: pop2
      // 05a: invokevirtual net/minecraft/class_2828.method_36172 ()Z
      // 05d: iload 4
      // 05f: ifeq 0a1
      // 062: ifeq 151
      // 065: goto 075
      // 068: ldc2_w 5986271603565935039
      // 06b: lload 2
      // 06c: pop2
      // 06d: pop2
      // 06e: checkcast net/minecraft/class_151
      // 071: invokestatic org/rusherhack/client/impl/C_89894F.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 074: athrow
      // 075: aload 1
      // 076: ldc2_w 5990719237766016024
      // 079: lload 2
      // 07a: pop2
      // 07b: pop2
      // 07c: invokevirtual org/rusherhack/core/event/type/Event.getStage ()Lorg/rusherhack/core/event/stage/Stage;
      // 07f: ldc2_w 5998281632495920899
      // 082: lload 2
      // 083: pop2
      // 084: pop2
      // 085: getstatic org/rusherhack/core/event/stage/Stage.PRE Lorg/rusherhack/core/event/stage/Stage;
      // 088: ldc2_w 5992482714547113639
      // 08b: lload 2
      // 08c: pop2
      // 08d: pop2
      // 08e: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 091: goto 0a1
      // 094: ldc2_w 5986271603565935039
      // 097: lload 2
      // 098: pop2
      // 099: pop2
      // 09a: checkcast net/minecraft/class_151
      // 09d: invokestatic org/rusherhack/client/impl/C_89894F.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0a0: athrow
      // 0a1: iload 4
      // 0a3: ifeq 0e9
      // 0a6: ifeq 120
      // 0a9: goto 0b9
      // 0ac: ldc2_w 5986271603565935039
      // 0af: lload 2
      // 0b0: pop2
      // 0b1: pop2
      // 0b2: checkcast net/minecraft/class_151
      // 0b5: invokestatic org/rusherhack/client/impl/C_89894F.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b8: athrow
      // 0b9: aload 6
      // 0bb: iload 4
      // 0bd: ifeq 122
      // 0c0: goto 0d0
      // 0c3: ldc2_w 5986271603565935039
      // 0c6: lload 2
      // 0c7: pop2
      // 0c8: pop2
      // 0c9: checkcast net/minecraft/class_151
      // 0cc: invokestatic org/rusherhack/client/impl/C_89894F.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0cf: athrow
      // 0d0: ldc2_w 5991886226783441928
      // 0d3: lload 2
      // 0d4: pop2
      // 0d5: pop2
      // 0d6: getfield org/rusherhack/client/impl/C_89894F.ȉ Z
      // 0d9: goto 0e9
      // 0dc: ldc2_w 5986271603565935039
      // 0df: lload 2
      // 0e0: pop2
      // 0e1: pop2
      // 0e2: checkcast net/minecraft/class_151
      // 0e5: invokestatic org/rusherhack/client/impl/C_89894F.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e8: athrow
      // 0e9: ifeq 120
      // 0ec: aload 5
      // 0ee: checkcast org/rusherhack/client/api/accessors/packet/IMixinServerboundMovePlayerPacket
      // 0f1: astore 0
      // 0f2: aload 6
      // 0f4: aload 0
      // 0f5: dup_x1
      // 0f6: aload 6
      // 0f8: ldc2_w 5991948448850613548
      // 0fb: lload 2
      // 0fc: pop2
      // 0fd: pop2
      // 0fe: getfield org/rusherhack/client/impl/C_89894F.Ժ F
      // 101: ldc2_w 5986805631901269747
      // 104: lload 2
      // 105: pop2
      // 106: pop2
      // 107: invokeinterface org/rusherhack/client/api/accessors/packet/IMixinServerboundMovePlayerPacket.setYaw (F)V 2
      // 10c: ldc2_w 5998306399971669366
      // 10f: lload 2
      // 110: pop2
      // 111: pop2
      // 112: getfield org/rusherhack/client/impl/C_89894F.ŧ F
      // 115: ldc2_w 5994251482214840668
      // 118: lload 2
      // 119: pop2
      // 11a: pop2
      // 11b: invokeinterface org/rusherhack/client/api/accessors/packet/IMixinServerboundMovePlayerPacket.setPitch (F)V 2
      // 120: aload 6
      // 122: ldc_w -999.0
      // 125: aload 6
      // 127: aload 5
      // 129: dup_x2
      // 12a: ldc_w -999.0
      // 12d: ldc2_w 5986383356136793024
      // 130: lload 2
      // 131: pop2
      // 132: pop2
      // 133: invokevirtual net/minecraft/class_2828.method_12271 (F)F
      // 136: ldc2_w 5987429046739381248
      // 139: lload 2
      // 13a: pop2
      // 13b: pop2
      // 13c: putfield org/rusherhack/client/impl/C_89894F.ɓ F
      // 13f: ldc2_w 5992563224052350986
      // 142: lload 2
      // 143: pop2
      // 144: pop2
      // 145: invokevirtual net/minecraft/class_2828.method_12270 (F)F
      // 148: ldc2_w 5993494322292241548
      // 14b: lload 2
      // 14c: pop2
      // 14d: pop2
      // 14e: putfield org/rusherhack/client/impl/C_89894F.ű F
      // 151: return
   }

   @Subscribe
   private void Ԋ(EventPacket$Receive param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_89894F.b J
      // 03: ldc2_w 61816931235903
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 1714330473210124244
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_89894F.Ģ ()I
      // 11: istore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 0
      // 18: ldc2_w 1712203692054160312
      // 1b: lload 2
      // 1c: pop2
      // 1d: pop2
      // 1e: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 21: dup
      // 22: astore 0
      // 23: iload 4
      // 25: ifeq 4f
      // 28: instanceof net/minecraft/class_2708
      // 2b: ifeq 63
      // 2e: goto 3e
      // 31: ldc2_w 1727899090165726550
      // 34: lload 2
      // 35: pop2
      // 36: pop2
      // 37: checkcast net/minecraft/class_151
      // 3a: invokestatic org/rusherhack/client/impl/C_89894F.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3d: athrow
      // 3e: aload 0
      // 3f: goto 4f
      // 42: ldc2_w 1727899090165726550
      // 45: lload 2
      // 46: pop2
      // 47: pop2
      // 48: checkcast net/minecraft/class_151
      // 4b: invokestatic org/rusherhack/client/impl/C_89894F.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4e: athrow
      // 4f: checkcast net/minecraft/class_2708
      // 52: pop
      // 53: aload 1
      // 54: bipush 3
      // 55: bipush 4
      // 56: iand
      // 57: bipush 1
      // 58: dup
      // 59: pop2
      // 5a: ldc2_w 1715393828665020641
      // 5d: lload 2
      // 5e: pop2
      // 5f: pop2
      // 60: putfield org/rusherhack/client/impl/C_89894F.ȉ Z
      // 63: return
   }

   @Override
   public boolean isLookingAt(class_2338 param1, class_2350 param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_89894F.b J
      // 03: ldc2_w 90070232554024
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w 8489303449998947922
      // 0b: lload 3
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_89894F.Ω ()I
      // 11: istore 5
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 1
      // 18: aload 0
      // 19: ldc2_w 8491012154048812581
      // 1c: lload 3
      // 1d: pop2
      // 1e: pop2
      // 1f: checkcast net/minecraft/class_2338
      // 22: invokevirtual org/rusherhack/client/impl/C_89894F.getLookRaycast (Lnet/minecraft/class_2338;)Lnet/minecraft/class_3965;
      // 25: dup
      // 26: astore 0
      // 27: ldc2_w 8485287314266945758
      // 2a: lload 3
      // 2b: pop2
      // 2c: pop2
      // 2d: invokevirtual net/minecraft/class_3965.method_17783 ()Lnet/minecraft/class_239$class_240;
      // 30: ldc2_w 8489936408698895032
      // 33: lload 3
      // 34: pop2
      // 35: pop2
      // 36: getstatic net/minecraft/class_239$class_240.field_1333 Lnet/minecraft/class_239$class_240;
      // 39: if_acmpeq 85
      // 3c: aload 2
      // 3d: iload 5
      // 3f: ifne 66
      // 42: goto 52
      // 45: ldc2_w 8497679805418905409
      // 48: lload 3
      // 49: pop2
      // 4a: pop2
      // 4b: checkcast net/minecraft/class_151
      // 4e: invokestatic org/rusherhack/client/impl/C_89894F.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 51: athrow
      // 52: ifnull 73
      // 55: goto 65
      // 58: ldc2_w 8497679805418905409
      // 5b: lload 3
      // 5c: pop2
      // 5d: pop2
      // 5e: checkcast net/minecraft/class_151
      // 61: invokestatic org/rusherhack/client/impl/C_89894F.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 64: athrow
      // 65: aload 2
      // 66: aload 0
      // 67: ldc2_w 8491727111943607370
      // 6a: lload 3
      // 6b: pop2
      // 6c: pop2
      // 6d: invokevirtual net/minecraft/class_3965.method_17780 ()Lnet/minecraft/class_2350;
      // 70: if_acmpne 85
      // 73: bipush 1
      // 74: dup
      // 75: dup
      // 76: pop2
      // 77: ireturn
      // 78: ldc2_w 8497679805418905409
      // 7b: lload 3
      // 7c: pop2
      // 7d: pop2
      // 7e: checkcast net/minecraft/class_151
      // 81: invokestatic org/rusherhack/client/impl/C_89894F.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 84: athrow
      // 85: bipush 0
      // 86: bipush 1
      // 87: dup
      // 88: pop2
      // 89: ireturn
   }

   public boolean ǹ() {
      long var1 = b ^ 92802947623033L;
      long var10000 = 541030805443412361L;
      long var10001 = 540828522511030803L;
      var10001 = 543778095759793693L;
      Boolean var3 = (Boolean)Module_7CFFA3.Έ.ү.getValue();
      var10001 = 545694661942262182L;
      return var3;
   }

   @Override
   public class_3965 getLookRaycast(class_2338 var1) {
      long var2 = b ^ 100873010473152L;
      return b<"ø">(this, var1, b<"õ">(this, -4106785710624917482L, var2), b<"õ">(this, -4090550983334027110L, var2), -4105105940306557175L, var2);
   }

   @Subscribe(
      priority = -999
   )
   private void l(EventTravel param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_89894F.b J
      // 003: ldc2_w 73700970835024
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -8959908784303013846
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_89894F.Ω ()I
      // 011: istore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 1
      // 018: ldc2_w -8965494767608938474
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/client/impl/C_89894F.м Z
      // 021: iload 4
      // 023: ifne 085
      // 026: ifne 06b
      // 029: goto 039
      // 02c: ldc2_w -8965048177579660999
      // 02f: lload 2
      // 030: pop2
      // 031: pop2
      // 032: checkcast net/minecraft/class_151
      // 035: invokestatic org/rusherhack/client/impl/C_89894F.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 038: athrow
      // 039: aload 1
      // 03a: ldc2_w -8960421505278275026
      // 03d: lload 2
      // 03e: pop2
      // 03f: pop2
      // 040: getfield org/rusherhack/client/impl/C_89894F.ɔ Z
      // 043: iload 4
      // 045: ifne 085
      // 048: goto 058
      // 04b: ldc2_w -8965048177579660999
      // 04e: lload 2
      // 04f: pop2
      // 050: pop2
      // 051: checkcast net/minecraft/class_151
      // 054: invokestatic org/rusherhack/client/impl/C_89894F.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 057: athrow
      // 058: ifeq 138
      // 05b: goto 06b
      // 05e: ldc2_w -8965048177579660999
      // 061: lload 2
      // 062: pop2
      // 063: pop2
      // 064: checkcast net/minecraft/class_151
      // 067: invokestatic org/rusherhack/client/impl/C_89894F.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 06a: athrow
      // 06b: aload 1
      // 06c: ldc2_w -8960883173585835699
      // 06f: lload 2
      // 070: pop2
      // 071: pop2
      // 072: invokevirtual org/rusherhack/client/impl/C_89894F.Ԅ ()Z
      // 075: goto 085
      // 078: ldc2_w -8965048177579660999
      // 07b: lload 2
      // 07c: pop2
      // 07d: pop2
      // 07e: checkcast net/minecraft/class_151
      // 081: invokestatic org/rusherhack/client/impl/C_89894F.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 084: athrow
      // 085: ifeq 138
      // 088: aload 0
      // 089: aload 1
      // 08a: iload 4
      // 08c: ifne 0d6
      // 08f: goto 09f
      // 092: ldc2_w -8965048177579660999
      // 095: lload 2
      // 096: pop2
      // 097: pop2
      // 098: checkcast net/minecraft/class_151
      // 09b: invokestatic org/rusherhack/client/impl/C_89894F.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 09e: athrow
      // 09f: ldc2_w -8955215523652198614
      // 0a2: lload 2
      // 0a3: pop2
      // 0a4: pop2
      // 0a5: getfield org/rusherhack/client/impl/C_89894F.Ѵ Z
      // 0a8: ifeq 0d5
      // 0ab: goto 0bb
      // 0ae: ldc2_w -8965048177579660999
      // 0b1: lload 2
      // 0b2: pop2
      // 0b3: pop2
      // 0b4: checkcast net/minecraft/class_151
      // 0b7: invokestatic org/rusherhack/client/impl/C_89894F.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ba: athrow
      // 0bb: aload 1
      // 0bc: ldc2_w -8961208599356337552
      // 0bf: lload 2
      // 0c0: pop2
      // 0c1: pop2
      // 0c2: getfield org/rusherhack/client/impl/C_89894F.ȁ F
      // 0c5: goto 0df
      // 0c8: ldc2_w -8965048177579660999
      // 0cb: lload 2
      // 0cc: pop2
      // 0cd: pop2
      // 0ce: checkcast net/minecraft/class_151
      // 0d1: invokestatic org/rusherhack/client/impl/C_89894F.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d4: athrow
      // 0d5: aload 1
      // 0d6: ldc2_w -8966142811177583482
      // 0d9: lload 2
      // 0da: pop2
      // 0db: pop2
      // 0dc: getfield org/rusherhack/client/impl/C_89894F.ɓ F
      // 0df: ldc2_w -8954325902393725753
      // 0e2: lload 2
      // 0e3: pop2
      // 0e4: pop2
      // 0e5: invokevirtual org/rusherhack/client/api/events/player/EventTravel.setYaw (F)V
      // 0e8: aload 0
      // 0e9: aload 1
      // 0ea: iload 4
      // 0ec: ifne 126
      // 0ef: ldc2_w -8955215523652198614
      // 0f2: lload 2
      // 0f3: pop2
      // 0f4: pop2
      // 0f5: getfield org/rusherhack/client/impl/C_89894F.Ѵ Z
      // 0f8: ifeq 125
      // 0fb: goto 10b
      // 0fe: ldc2_w -8965048177579660999
      // 101: lload 2
      // 102: pop2
      // 103: pop2
      // 104: checkcast net/minecraft/class_151
      // 107: invokestatic org/rusherhack/client/impl/C_89894F.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 10a: athrow
      // 10b: aload 1
      // 10c: ldc2_w -8954727176658463515
      // 10f: lload 2
      // 110: pop2
      // 111: pop2
      // 112: getfield org/rusherhack/client/impl/C_89894F.ѳ F
      // 115: goto 12f
      // 118: ldc2_w -8965048177579660999
      // 11b: lload 2
      // 11c: pop2
      // 11d: pop2
      // 11e: checkcast net/minecraft/class_151
      // 121: invokestatic org/rusherhack/client/impl/C_89894F.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 124: athrow
      // 125: aload 1
      // 126: ldc2_w -8958951360907484150
      // 129: lload 2
      // 12a: pop2
      // 12b: pop2
      // 12c: getfield org/rusherhack/client/impl/C_89894F.ű F
      // 12f: ldc2_w -8958545239348016761
      // 132: lload 2
      // 133: pop2
      // 134: pop2
      // 135: invokevirtual org/rusherhack/client/api/events/player/EventTravel.setPitch (F)V
      // 138: return
   }

   @Override
   public boolean isLookingAt(class_1297 var1) {
      long var2 = b ^ 79462878324117L;
      long var10002 = -8478914856075168445L;
      long var10004 = -8471725587649106481L;
      return b<"ø">(this, var1, this.ɓ, this.ű, -8478604077716413349L, var2);
   }

   public C_89894F() {
      long var1 = b ^ 18643487126651L;
      long var10000 = 6594204017205008385L;
      int var6 = Ω();
      int var10002 = 3 >> 2;
      int var10004 = 3 & 4;
      int var10006 = 3 & 4;
      int var10010 = 3 >> 2;
      int var10012 = 2 & 5;
      super();
      boolean var10014 = true;
      long var10013 = 6598896186733053697L;
      this.Ѵ = (boolean)var10012;
      boolean var13 = true;
      long var10011 = 6596061232771389034L;
      this.Ə = (boolean)var10010;
      long var10009 = 6595671404711555611L;
      this.ϋ = 0L;
      boolean var10008 = true;
      long var10007 = 6596196020406623397L;
      this.ȉ = (boolean)var10006;
      boolean var12 = true;
      long var10005 = 6611136856334080061L;
      this.м = (boolean)var10004;
      boolean var11 = true;
      long var10003 = 6597038905610783237L;
      this.ɔ = (boolean)var10002;
      int var3 = var6;

      try {
         var10000 = 6595468640256116940L;
         long var10 = 6595899620399844388L;
         C_D4316F.Վ.subscribe(this);
         var10000 = 6598210875692209986L;
         if (Setting.ԉ()) {
            var3++;
            long var9 = 6610358709701283032L;
            ӣ(var3);
         }
      } catch (class_151 var4) {
         long var10001 = 6610883882358878482L;
         throw b(var4);
      }
   }

   private class_3965 Ї(class_243 param1, class_2338 param2, float param3, float param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_89894F.b J
      // 003: ldc2_w 103755551244958
      // 006: lxor
      // 007: lstore 5
      // 009: ldc2_w -5952035549134016796
      // 00c: lload 5
      // 00e: invokedynamic Þ (JJ)I bsm=org/rusherhack/client/impl/C_89894F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: istore 7
      // 015: aload 0
      // 016: fload 3
      // 017: fstore 0
      // 018: astore 3
      // 019: fload 4
      // 01b: fload 0
      // 01c: ldc2_w -5951152434204835849
      // 01f: lload 5
      // 021: invokedynamic Þ (FFJJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/impl/C_89894F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 026: aload 1
      // 027: dup_x1
      // 028: dup_x2
      // 029: aload 2
      // 02a: ldc2_w -5950472872605178743
      // 02d: lload 5
      // 02f: invokedynamic Þ (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/impl/C_89894F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 034: ldc2_w -5947311808172606553
      // 037: lload 5
      // 039: invokedynamic ø (Ljava/lang/Object;Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_89894F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03e: ldc2_w -5953452532726459706
      // 041: lload 5
      // 043: invokedynamic ø (Ljava/lang/Object;DJJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/impl/C_89894F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 048: ldc2_w -5953666967295062245
      // 04b: lload 5
      // 04d: invokedynamic ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/impl/C_89894F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 052: dup
      // 053: astore 0
      // 054: ldc2_w -5954151636900328626
      // 057: lload 5
      // 059: invokedynamic G (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/C_89894F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05e: ldc2_w -5953176606964183478
      // 061: lload 5
      // 063: invokedynamic õ (Ljava/lang/Object;JJ)Lnet/minecraft/class_638; bsm=org/rusherhack/client/impl/C_89894F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 068: aload 2
      // 069: dup_x1
      // 06a: ldc2_w -5949370152465772065
      // 06d: lload 5
      // 06f: invokedynamic ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2680; bsm=org/rusherhack/client/impl/C_89894F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074: ldc2_w -5955941819763034349
      // 077: lload 5
      // 079: invokedynamic G (JJ)Lnet/minecraft/class_3959$class_3960; bsm=org/rusherhack/client/impl/C_89894F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07e: ldc2_w -5951070568964137273
      // 081: lload 5
      // 083: invokedynamic G (JJ)Lnet/minecraft/class_3959$class_242; bsm=org/rusherhack/client/impl/C_89894F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 088: ldc2_w -5954151636900328626
      // 08b: lload 5
      // 08d: invokedynamic G (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/C_89894F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 092: ldc2_w -5951531034239655786
      // 095: lload 5
      // 097: invokedynamic õ (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/C_89894F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: ldc2_w -5953383449093091819
      // 09f: lload 5
      // 0a1: invokedynamic Þ (Ljava/lang/Object;JJ)Lnet/minecraft/class_3726; bsm=org/rusherhack/client/impl/C_89894F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a6: ldc2_w -5952079971061797206
      // 0a9: lload 5
      // 0ab: invokedynamic Þ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_3965; bsm=org/rusherhack/client/impl/C_89894F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: dup
      // 0b1: astore 2
      // 0b2: iload 7
      // 0b4: ifne 101
      // 0b7: ifnonnull 100
      // 0ba: goto 0c8
      // 0bd: ldc2_w -5954922588526295049
      // 0c0: lload 5
      // 0c2: invokedynamic Þ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_89894F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c7: athrow
      // 0c8: aload 1
      // 0c9: aload 0
      // 0ca: ldc2_w -5949751714422922912
      // 0cd: lload 5
      // 0cf: invokedynamic ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/impl/C_89894F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d4: ldc2_w -5951293786584730653
      // 0d7: lload 5
      // 0d9: invokedynamic Þ (Ljava/lang/Object;JJ)Lnet/minecraft/class_2350; bsm=org/rusherhack/client/impl/C_89894F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0de: aload 0
      // 0df: dup_x1
      // 0e0: ldc2_w -5947793563404399522
      // 0e3: lload 5
      // 0e5: invokedynamic Þ (Ljava/lang/Object;JJ)Lnet/minecraft/class_2338; bsm=org/rusherhack/client/impl/C_89894F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: ldc2_w -5949601463093576561
      // 0ed: lload 5
      // 0ef: invokedynamic Þ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_3965; bsm=org/rusherhack/client/impl/C_89894F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4: areturn
      // 0f5: ldc2_w -5954922588526295049
      // 0f8: lload 5
      // 0fa: invokedynamic Þ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_89894F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff: athrow
      // 100: aload 2
      // 101: areturn
   }

   @Subscribe
   private void ѵ(EventRenderEntity$State param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_89894F.b J
      // 03: ldc2_w 21406512630936
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -2062558394689199902
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_89894F.Ω ()I
      // 11: istore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 0
      // 18: ldc2_w -2063008214615249015
      // 1b: lload 2
      // 1c: pop2
      // 1d: pop2
      // 1e: invokevirtual org/rusherhack/client/api/events/render/EventRenderEntity$State.getEntity ()Lnet/minecraft/class_1297;
      // 21: dup
      // 22: astore 5
      // 24: instanceof net/minecraft/class_746
      // 27: iload 4
      // 29: ifne 6c
      // 2c: ifeq b0
      // 2f: goto 3f
      // 32: ldc2_w -2063334373970507279
      // 35: lload 2
      // 36: pop2
      // 37: pop2
      // 38: checkcast net/minecraft/class_151
      // 3b: invokestatic org/rusherhack/client/impl/C_89894F.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3e: athrow
      // 3f: aload 5
      // 41: ldc2_w -2064663464648080056
      // 44: lload 2
      // 45: pop2
      // 46: pop2
      // 47: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 4a: ldc2_w -2062183346984915312
      // 4d: lload 2
      // 4e: pop2
      // 4f: pop2
      // 50: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 53: ldc2_w -2058699193241128976
      // 56: lload 2
      // 57: pop2
      // 58: pop2
      // 59: invokevirtual net/minecraft/class_1297.equals (Ljava/lang/Object;)Z
      // 5c: goto 6c
      // 5f: ldc2_w -2063334373970507279
      // 62: lload 2
      // 63: pop2
      // 64: pop2
      // 65: checkcast net/minecraft/class_151
      // 68: invokestatic org/rusherhack/client/impl/C_89894F.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6b: athrow
      // 6c: ifeq b0
      // 6f: aload 0
      // 70: ldc2_w -2061969751310658360
      // 73: lload 2
      // 74: pop2
      // 75: pop2
      // 76: invokevirtual org/rusherhack/client/api/events/render/EventRenderEntity$State.getRenderState ()Lnet/minecraft/class_10017;
      // 79: dup
      // 7a: astore 0
      // 7b: iload 4
      // 7d: ifne a7
      // 80: instanceof net/minecraft/class_10042
      // 83: ifeq b0
      // 86: goto 96
      // 89: ldc2_w -2063334373970507279
      // 8c: lload 2
      // 8d: pop2
      // 8e: pop2
      // 8f: checkcast net/minecraft/class_151
      // 92: invokestatic org/rusherhack/client/impl/C_89894F.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 95: athrow
      // 96: aload 0
      // 97: goto a7
      // 9a: ldc2_w -2063334373970507279
      // 9d: lload 2
      // 9e: pop2
      // 9f: pop2
      // a0: checkcast net/minecraft/class_151
      // a3: invokestatic org/rusherhack/client/impl/C_89894F.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // a6: athrow
      // a7: checkcast net/minecraft/class_10042
      // aa: astore 6
      // ac: aload 1
      // ad: goto b1
      // b0: return
      // b1: ldc2_w -2059028739846616699
      // b4: lload 2
      // b5: pop2
      // b6: pop2
      // b7: invokevirtual org/rusherhack/client/impl/C_89894F.Ԅ ()Z
      // ba: ifeq f6
      // bd: aload 1
      // be: aload 6
      // c0: dup_x1
      // c1: aload 1
      // c2: ldc2_w -2059494962985438536
      // c5: lload 2
      // c6: pop2
      // c7: pop2
      // c8: getfield org/rusherhack/client/impl/C_89894F.ȁ F
      // cb: ldc2_w -2060734179365259175
      // ce: lload 2
      // cf: pop2
      // d0: pop2
      // d1: putfield net/minecraft/class_10042.field_53446 F
      // d4: ldc2_w -2057516742681873363
      // d7: lload 2
      // d8: pop2
      // d9: pop2
      // da: getfield org/rusherhack/client/impl/C_89894F.ѳ F
      // dd: ldc2_w -2062350031668164341
      // e0: lload 2
      // e1: pop2
      // e2: pop2
      // e3: putfield net/minecraft/class_10042.field_53448 F
      // e6: goto f6
      // e9: ldc2_w -2063334373970507279
      // ec: lload 2
      // ed: pop2
      // ee: pop2
      // ef: checkcast net/minecraft/class_151
      // f2: invokestatic org/rusherhack/client/impl/C_89894F.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // f5: athrow
      // f6: return
   }

   public boolean Ԅ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_89894F.b J
      // 03: ldc2_w 100866056087894
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 5093037734070142252
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_89894F.Ω ()I
      // 11: istore 3
      // 12: aload 0
      // 13: ldc2_w 5097712312957753900
      // 16: lload 1
      // 17: pop2
      // 18: pop2
      // 19: getfield org/rusherhack/client/impl/C_89894F.Ѵ Z
      // 1c: iload 3
      // 1d: ifne 78
      // 20: ifne 64
      // 23: goto 33
      // 26: ldc2_w 5085646538697813055
      // 29: lload 1
      // 2a: pop2
      // 2b: pop2
      // 2c: checkcast net/minecraft/class_151
      // 2f: invokestatic org/rusherhack/client/impl/C_89894F.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 32: athrow
      // 33: aload 0
      // 34: ldc2_w 5090371557223320391
      // 37: lload 1
      // 38: pop2
      // 39: pop2
      // 3a: getfield org/rusherhack/client/impl/C_89894F.Ə Z
      // 3d: iload 3
      // 3e: ifne 7d
      // 41: goto 51
      // 44: ldc2_w 5085646538697813055
      // 47: lload 1
      // 48: pop2
      // 49: pop2
      // 4a: checkcast net/minecraft/class_151
      // 4d: invokestatic org/rusherhack/client/impl/C_89894F.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 50: athrow
      // 51: ifeq 79
      // 54: goto 64
      // 57: ldc2_w 5085646538697813055
      // 5a: lload 1
      // 5b: pop2
      // 5c: pop2
      // 5d: checkcast net/minecraft/class_151
      // 60: invokestatic org/rusherhack/client/impl/C_89894F.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 63: athrow
      // 64: bipush 1
      // 65: dup
      // 66: dup
      // 67: pop2
      // 68: goto 78
      // 6b: ldc2_w 5085646538697813055
      // 6e: lload 1
      // 6f: pop2
      // 70: pop2
      // 71: checkcast net/minecraft/class_151
      // 74: invokestatic org/rusherhack/client/impl/C_89894F.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 77: athrow
      // 78: ireturn
      // 79: bipush 0
      // 7a: bipush 1
      // 7b: dup
      // 7c: pop2
      // 7d: ireturn
   }

   @Subscribe(
      priority = 1000,
      stage = Stage.PRE
   )
   private void Դ(EventUpdate var1) {
      long var2 = b ^ 18680519505258L;
      int var10002 = 5 >> 3;
      long var10005 = -7313004568928811504L;
      var10005 = -7306832320289859717L;
      this.Ə = this.Ѵ;
      boolean var10004 = true;
      long var7 = -7306134521530196556L;
      this.ȉ = (boolean)var10002;
      long var5 = -7313004568928811504L;
      this.Ѵ = (boolean)var10002;
      int var4 = 3 ^ 3;
      long var8 = -7300763839180646100L;
      long var9 = -7305854650747778284L;
      this.ɔ = this.м;
      boolean var10003 = true;
      long var6 = -7300763839180646100L;
      this.м = (boolean)var4;
   }

   public static void ӣ(int var0) {
      Ԑ = var0;
   }

   public static int Ģ() {
      return Ԑ;
   }

   public static int Ω() {
      int var0 = Ģ();

      try {
         return var0 == 0 ? 45 : 0;
      } catch (class_151 var1) {
         throw b(var1);
      }
   }

   static {
      long var0 = b ^ 56107640214035L;
      c();
      long var10000 = -151278210236154376L;
      if (Ģ() == 0) {
         long var10001 = -156335390150874448L;
         ӣ(99);
      }
   }

   private static class_151 b(class_151 var0) {
      return var0;
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (f[var4] != null) {
         return var4;
      } else {
         Object var5 = e[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 31;
               case 1 -> 1;
               case 2 -> 5;
               case 3 -> 21;
               case 4 -> 24;
               case 5 -> 37;
               case 6 -> 16;
               case 7 -> 60;
               case 8 -> 42;
               case 9 -> 32;
               case 10 -> 8;
               case 11 -> 27;
               case 12 -> 0;
               case 13 -> 47;
               case 14 -> 44;
               case 15 -> 25;
               case 16 -> 36;
               case 17 -> 46;
               case 18 -> 14;
               case 19 -> 52;
               case 20 -> 15;
               case 21 -> 43;
               case 22 -> 4;
               case 23 -> 33;
               case 24 -> 13;
               case 25 -> 29;
               case 26 -> 10;
               case 27 -> 28;
               case 28 -> 53;
               case 29 -> 19;
               case 30 -> 30;
               case 31 -> 62;
               case 32 -> 40;
               case 33 -> 17;
               case 34 -> 41;
               case 35 -> 54;
               case 36 -> 26;
               case 37 -> 35;
               case 38 -> 38;
               case 39 -> 58;
               case 40 -> 12;
               case 41 -> 48;
               case 42 -> 51;
               case 43 -> 56;
               case 44 -> 34;
               case 45 -> 39;
               case 46 -> 59;
               case 47 -> 49;
               case 48 -> 6;
               case 49 -> 18;
               case 50 -> 45;
               case 51 -> 50;
               case 52 -> 55;
               case 53 -> 20;
               case 54 -> 63;
               case 55 -> 9;
               case 56 -> 22;
               case 57 -> 11;
               case 58 -> 57;
               case 59 -> 7;
               case 60 -> 2;
               case 61 -> 3;
               case 62 -> 23;
               default -> 61;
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

            f[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void c() {
      e[0] = "\nSy1\u0018<\nSnm\u00143\u0010\u0018ns\u0014&\u0017i>&C`";
      e[1] = "{FS=)T{FDa%[a\rD\u007f%Nf|\u0015 }\u0019vOF`7b'\u0017\u0017";
      e[2] = "\u0011GoR \u0003\r]m\u000e:\u0017\u001d^&\u001f>\u001f\u001b[|R;\u001b\u000eY&Ĩ";
      e[3] = int.class;
      f[3] = "java/lang/Integer";
      e[4] = "==g\rQ ==pQ]/'vpO]: \u0007!\u0010\ty";
      e[5] = "\u00199\u00189Ej\u00199\u000feIe\u0003r\u000f{Ip\u0004\u0003^$\u001b;";
      e[6] = "\u001fN\u000eRss\u001fN\u0019\u000e\u007f|\u0005\u0005\u0019\u0010\u007fi\u0002tKI/";
      e[7] = float.class;
      f[7] = "java/lang/Float";
      e[8] = "*71kQQ6-37KE&.x&LV k% WP,+1kpA11?+D";
      e[9] = boolean.class;
      f[9] = "java/lang/Boolean";
      e[10] = "d`\tEWIoo\u0018\n*\\}u\u001aI";
      e[11] = long.class;
      f[11] = "java/lang/Long";
      e[12] = ")\\\u0003]\f:)\\\u0014\u0001\u000053\u0017\u0014\u001f\u0000 4fDFRa";
      e[13] = "kllm\u0004p`c}\"g}ue";
      e[14] = void.class;
      f[14] = "java/lang/Void";
      e[15] = "\u001cRm\u001dq)\u001cRzA}&\u0006\u0019z_}3\u0001h+\u0007/";
      e[16] = "T8'R\u0005IT80\u000e\tFNs0\u0010\tSI\u0002aOP\u0012";
      e[17] = "~JLm\u0019VuE]\"xX~NYx";
      e[18] = "=h\u0004~\u0018J!r\u0006\"\u0002^1qM3\u0006V7t\u0017~\u000bO;4\u0016$\u0003S!41?\u001e^&s\f>?K;v\u0010";
      e[19] = "A9";
      e[20] = "nb\u000by*\u007frx\t%0kb{B44cd~\u0018y9zh>\t!=ducB9=~v\u007f\u001e<vOwu\u0002#\bkb{\t#";
      e[21] = "8^Xzh=8^O&d2\"\u0015O8d'%d\u001ea<b";
      e[22] = "h8&!NQh81}B^rs1cBKu\u0002d<\u001b";
      e[23] = "2K!\u0012\n\f2K6N\u0006\u0003(\u00006P\u0006\u0016/qg\n_U";
      e[24] = "z1\u0003;|\u007fz1\u0014gpp`z\u0014ypeg\u000bD,$/07\u001btbeKfC'";
      e[25] = double.class;
      f[25] = "java/lang/Double";
      e[26] = ".?.=\u0011D.?9a\u001dK4t9\u007f\u001d^3\u0005i\"L";
      e[27] = "\u001a\b_\u0016+m\u001a\bHJ'b\u0000CHT'w\u00072\u001c\fp";
      e[28] = "Yv\u0019O[MYv\u000e\u0013WBC=\u000e\rWWDL_R\u0001\u0010";
      e[29] = "\u000e.F\u001e2\u0004\u000e.QB>\u000b\u0014eQ\\>\u001e\u0013\u0014\u0001\u0007m[";
      e[30] = "HpG8J>HpPdF1R;PzF$UJ\u0002$\u001e`";
      e[31] = "o\t^*\f*o\tIv\u0000%uBIh\u00000r3\u0019=Tz%\u000fFe\u00120^_\u00132Q";
      e[32] = ">]\"D <\"G \u0018:(2Dk\t> 4A1DД";
      e[33] = "\u001f?b{9 \u0003%`'#4\u0013&+6'<\u0015#q{*%\u0019cB9$7\u0011!v";
      e[34] = "=\u001b1)Q\u001b!\u00013uK\u000f1\u0002xdL\u001c7G3qF\u0000&G\u0013qF\u0000&+#t";
      e[35] = "-b/`h)1x-<r=!{f-v5'~<`х";
      e[36] = "\u007fsJN(!\u007fs]\u0012$.e8]\f$;bI\u000fPu|#";
      e[37] = "ec,s^\byy./D\u001cize>@\u0014o\u007f?sM\rc?.+I\u0013~be/I\u0013nt9si\u000bo\u007f?\u000fI\u0013nt9\u0018B\tce2y\u007f\tke.";
      e[38] = "L\u0015w\u00047oL\u0015`X;`V^`F;uQ/2\u001aj7\u0015";
      e[39] = "?w2{\u0018r#m0'\u0002f3n{6\u0006n5k!{\u000bw9+0#\u000fi$v{%\u0006f)`'{/q5k!\u0005\u0006f)`'\u0000\u001ac1q0";
      e[40] = "\u001b\u001c";
      e[41] = "U\u0000\u001a\u001d:\u0005I\u001a\u0018A \u0011Y\u0019SP$\u0019_\u001c\t\u001d)\u0000S\\\u0018E-\u001eN\u0001SC$\u0011C\u0017\u000f\u001d\r\u0006_\u001c\tg:\u0011L\u0017\u0011";
      e[42] = "+\u000e\u0004\bM\r7\u0014\u0006TW\u0019'\u0017MES\u0011!\u0012\u0017\b^\b-R\u0016RV\u00147R\fDU\u001d'\b\u0010\bo\u0014%\u0005\u0006Tv\u00164\t\u0017\u0002}\r-\u0010\u0007CM";
      e[43] = "c\bJW@X\u007f\u0012H\u000bZLo\u0011\u0003\u001a^Di\u0014YWS]eTH\u000fWCx\t\u0003\u001a^Di\u0014YW[C|\u000fYWw[i\u0014Y0\\]y\u000ey\u0010QF";
      e[44] = "\u0000\u001fLwQ\u0007\u001c\u0005N+K\u0013\f\u0006\u0005:O\u001b\n\u0003_wJ\u001f\u001f\u0001\u0005ԍ";
      e[45] = "\u0017-\u0013#\u0002\t\u000b7\u0011\u007f\u0018\u001d\u001b4Zn\u001f\u000e\u001dq\u0007h\u0004\b\u00111\u0013#2\u0013\u00173\u0011l\u001e/\u001d+\u0000d\u001e\u001b";
      e[46] = "O\bSNn,D\u0007B\u0001\u0002/J\u0005@N.";
      e[47] = "\t(b>\u0005\u001f\u00152`b\u001f\u000b\u00051+s\u0018\u0018\u0003t`f\u0012\u0004\u0012tqi\u0007\u000fH\u001fsu\u0019\u001e";
      e[48] = "_\u001c\u0018Xo0C\u0006\u001a\u0004u$S\u0005Q\u0015r7U@\u001a\u0000x+D@\f\u0002|\"U@,\u0002|\"U";
      e[49] = "c^\u0004\ne$\u007fD\u0006V\u007f0oGMG{8iB\u0017\nv!e\u0002\u0002Gt4\u007f_\fVd\u007f|M\u0000Or%\"e.Mo8b\u007f\u0006Va4~N\fQy5AC\u0015AG=mU\u0006VG0oG\u0006P";
      e[50] = "1RM 1v1RZ|=y+\u0019Zb=l,h\u000b6n'";
      e[51] = "=\u00150\u0000/2)\u00181k03*\u00138\u0007\u0002giLoPU 3\u001db\u0013$b-\b_";
      e[52] = "\\ \u0015\u0010\u0015T\f$LH$łe\u007f\u0015\u001a]A\u0018?L\t@";
      e[53] = "4\u0006_S4\u0017&\u0005LARr\u001e6'R/R5\u001d\u001a@,A'";
      e[54] = "\u00063g[)\u0007V7>\u0003\u0018Ђ?o:Y'\u0015D?>\u0007}";
      e[55] = "\u0013'\u001d4\\'\u0016/[2,>\u00175\u00074@\fCq]i,2\u00143\u0000#P7\u001cu\u0006SL8J\"\u00030E \u00118g";
      e[56] = "\r\u0002sbX\u0013HWp-5M\\Do:Y\u007f\r\t1f\u0005(SJ\u007f$Q\u0012\u000fX?/5\u0014\u000bD00\u000eQ^G\u007f]";
      e[57] = "3\u007f=>ys!;`4I-,:0=%\u001fzxiesH\u007f$2e\"3/ l?I";
      e[58] = "\u0002\u0019p\u0017!\"\u0000\u0016n\u0007\\p\u001a\u0012s\u00055|#\u001cs\u00151\u001aC\u0017uW7a\u0013\u0013+\r\\";
      e[59] = "\f`\u0007A\u0016\u0000Na\u001b\u0011)F\u001a`-\u0014V=J#\u0016\u0004E@\nz\u0005\u0019)T\u001e \u0011\r\u0013@Kr\u0019}";
      e[60] = "}\u007fM6DJ<n\u001f`=\u0013 mA?Q!t,\u001af\u0007v-r\u00113Y\u0015$jJ)=Kr{X4@\u000b+hEX";
      e[61] = "\u001aF:oCmJBc7rѯ#\u0019:e\u000bx^Ycv\u0016";
      e[62] = "S\u00162<]\t\u0003\u0012kdl\r\u0012\u0018d \u0001*\r\bd \r\u0017\ft1f\u0010O\u0007Ot3\u0013\u0000jN\u007f6\u000b\u001c[\u0014qf]pWKg%\u0000\r\u0017\u0012t8l\u0019\u0003H`,V\rV\u001ah\\";
      e[63] = "WTq\u0019n1\u0015Uj\\\nՌj\u0017sA5&\u0011Gw\u001foM";
      e[64] = "c\"=\r\u0002\u0010x.5\u0013~Dq8\n\b\u0017DqD!\t\u0006Zzy3\n\u0015H\u001c";
      e[65] = "86~!\u001b1;jz/ d//\u001c?\\`\"SyaJr..98YoB";
      e[66] = "\u0014xP8\b;\u0011p\u0016>x\"\u0010jJ8\u0014\u0010G*\u001bbCG\u0017tKf\t.\ftC0x.\u0013lM/\u0004+\u001b*K_";
      e[67] = "g;Xqx>7?\u0001)Iŭ^c\u0006~qx%f\u000b)$G";
      e[68] = ":P\u001f#wy>\u0013\ne\u0005sF\u0016Os|n;V\u0016`a\u0002";
      e[69] = "`\u0005jI&n0\u00013\u0011\u0017j!\u000b<UzM>\u001b<Uvp?gh\u0016}n5\u001a(OnsYZjCn{$\u001a3Ps\u0017dX?P{j$\u0001,M\u0017~0[8Y-je\t0)";
      e[70] = "6+iO\u001b4f/0\u0017*Ձ\u000fw4M\u0015&t'0\u0013OM";
      e[71] = "blLl\u0001rgd\njq`joRg&70?\r\u000b\u0018`qeFw\u001dh7c";
      e[72] = "n_[&#2/N\tpZk3MW/6Yg\f\fxc\u000ec\u000e]16s#WN,Z3a[N$'s8HSHg14H[5'h'U7";
      e[73] = "]q?0\u007f\u001aXyy6\u000f\u0003Yc%0c1\r'~o\u000f[\u000bu<;r\u001bRf!W2Y^f)*r\u0000M{E>a\u001cSo9;iZU\u001f";
      e[74] = "\u0001 \u000fNsm\u000f:\u0019\rHs\u000f2\u0004\u001c\u001f$UcPp'b\u0001a[\u0000)x\u0017\"";
      e[75] = "z\u007fTIe\u0018\u007fw\u0012O\u0015\tjlGJndx/IEw\u0015y|\u0013\u0015\u0015Zqs\u0011En\nu-K.";
      e[76] = "(4\u0018eG\u0007x0A=vȢ\u0011hEgI\u0015j8A9\u0013";
      e[77] = "s0X \\?v/[sl=i2\\t\u0017P{qR{\u000e!z\"\b+lnr-\n{\u0017>vsP\u0010";
      e[78] = "\u0015\u0003`^A\n]Q#Up\u0002E\u000b\u0012\u0019O\r]\u0001oY\u0016\u001e@m/\u001b\u001a\u001eH\u0010oB\t\u0003$P-N\t\u000bY\u0010t]\u0014g";
      e[79] = "'s}:B8}}-l.lp}w:B^ 1-`\u0017\ttom:^uqg+<.3okp1\u001fia;&]";
      e[80] = "`I\u0000\u000bOR0MYS~ȪY\u0015]\tA@\"EYW\u001b";
      e[81] = "\t\u001e=i,\u0000\nB9g\u0017U\u001e\u0007V\u007fh:NDmo{G\u000e\u001d~r\u0017";
      e[82] = "#>Y\u001a,\u001eq?_\u0002I\u0001 ,T\u0014%3}k\u000eKIXw,\u000b\u001er\u001d\"/Ds&\u000bw9\r\u0014)\\};4";
      e[83] = "\u001cmsNf\u0003Li*\u0016WՈ%2sD.\u0016Xr*W3";
      e[84] = "zz\u00003on\u007frF5\u001fw~h\u001a3sE*,@l\u001f{}n\u001d$c~u(\u001bTv|is\n(st/uz";
      e[85] = "MhOF?gN4KH\u0004&Zq$P{]\n2\u001f@h Jk\f]\u00044^1\u0018I> \u000bc\u00109";
      e[86] = "70*#o\u0005#=+Hp\u0004 6\"$BPciup\u0015S.<\"$$\t ltH";
      e[87] = "/\u0001:h\u0014S;\f;\u0003\u000bR8\u00072o9\u0006{Xj3nV*\u001d2s\u0012S\"[4\u0003TM.\u000092\u000eC~VU?TC{\nnz\u0001@4g>e\u0001T>\u000b*h\u0000?";
      e[88] = "GS\n+Yg\u000f\u0001I ho\u001fMxlW`\u000fQ\u0005,\u000es\u0012=En\u0002s\u001a@\u00057\u0011nv\u0000G;\u0011f\u000b@\u001e(\f\n";
      e[89] = " K\u000e\fFPpOWTwȠ\u0019\u0014\u000e\u0006\u000eEdTW\u0015\u0013";
      e[90] = "}\u0010&2?N,\u000e)|BK{\b\u0018+>Mj\u0015%*9$\u007f\u001a8+2Xz\u0012~-B^fN(v9\u0018q\rxL";
      e[91] = "9z\u0006N/9i~_\u0016\u001e\u0383\u0000'_^d=z!\u0000M{";
      e[92] = "~\u0015+>3$kN{<\rcdCo8wysD\u001483\u007frKe9`%\")}:1ui\u0013ioc}\u0019";
      e[93] = ")\u0004\b|bN-G\u001d:\u0010O4\u0010\u0007:\u0010\u000b7\u001dX-k[3C\u0002FlN:E\u0015=h\r/\u0003g";
      e[94] = "k8;.XK;<bviƵRdf,VY)4br\f";
      e[95] = "4)4}\u0010>v(/8t-d(\n.\u0010?dT?y\u0013)k%>*Iy\t";
      e[96] = ")W\u0001v\u0019U*\r\u000b&x\u000e&\u0012\u0011x\u0014<pUL Ak\"\u0000\u000bx\b\u0017'\bM~x";
      e[97] = "iL<\u001aO[(]nL6\u00024^0\u0013Z0`\u001fkE\rgd\u001d:\rZ\u001a$D)\u00106ZfH)\u0018K\u001a?[4t";
      e[98] = "JGh\t\u000eS\u001cRu^0UJWT\r[YJW\f\t@[\u001e\u00160\u001f\u000b__+";
      e[99] = "\u0000\u001aOY~\u0013P\u001e\u0016\u0001OҾ9EOS6\u0006D\u0005\u0016@+";
      e[100] = "Z2\u0016~KS\u00079\u0002/6OZ1\u0002ra\u0018\u0005lY\u001eXOV5\u0003d\nNP-";
      e[101] = "\u0010oFEQhRn]\u00005ǰ-,D\u001d\n\u007fV|@CP\u0014D{\u001a\u0012E.P.H\u001a5";
      e[102] = "\u0010^\t8X!\u0015K\u001f;cՙwID|\u000e!K\\\u001f,\f";
      e[103] = "Aw\t\u0015`@\u0003v\u0015E_\u0006Ww*H#\u0016Z\u000bO\u00165\u0004Vv\u000fO&\u0019:b\u001b\u00152\r\u0000vNG:}";
      e[104] = "\\gA~\u001cVYo\u0007xlOXu[~\u0000}\f1\u0001 lJV9P}\u000fCNbJ\u0019\u0005DOnKe\u0000L\th;";
      e[105] = "HJ>\t]+\u001aX-O\"?F[7\u0012N\r\u0012\u0019nD\u001fZHX:E\u00125MG9\u0016\"9FN+\nSkT]mu";
      e[106] = "\\\u0010'kSMNTzac\u0013CU*h\u000f!\u0017\u0013p0[v\u0013\u0016 v\u000f\u000bSO3kcK\u0011C3c\u001e\u000bHP.\u000f";
      e[107] = "n_&\u001eV$|\\5\f0tg_7\u000bK\u0019u\u001c9\u0004RhtOcT0'|@a\u0004Kwx\u001e;o";
      e[108] = "<\u000bDv\u001b2l\u000f\u001d.*$h\u0015?qM(_\u0000\n}C0yiG,VthR\u0002yU;\u0005\u0002\u001dyA1i\u0016\u0010x*";
      e[109] = "\u0010cL\u0005B\"\u0015k\n\u00032;\u0014qV\u0005^\t@5\u000fS27\u0017wQ\u0012N2\u001f1Wb[0\u0003jF\u001e^8El6";
      e[110] = ",q\tfO\u0011e\u007fIas\u000f5vS3$\\o'\u000bas\\kqN3\u000e\u001c2bS";
      e[111] = ")i\u0000'\\(j,Dy`#9-;.\u00181(Q\u00063\u000fv&*\u0002p\u001a0T";
      e[112] = "\u0006]+\u0005\u0017`GLySn9[O'\f\u0002\u000b\u000f\u000e|VS\\\u000b\f-\u0012\u0002!KU>\u000fna\tY>\u0007\u0013!PJ#k";
      e[113] = "R\rn-\u0002 \u001b\u0003.*>>K\n4xim\u0011[l$>m\u0015\r)xC-L\u001e4";
      e[114] = "'a[,Z]:fH0+M;s}5W]6\u000f\u0018kAO:rX2RRVfLhFFlr\u0019:N6";
      e[115] = "I\u0007Qu\u0011L\u0014\fE$lPI\u0004Ey;\u0007\u0017S\u001d\u0015\u000e\u0007X\u0000@+\r]RP";
      e[116] = "a{>\u001c^\u000e1\u007fgDoϖX#`\u0013WH#&mD\u0002w";
      e[117] = "5\u00062EXquJ.Y?ҤH\t*_Qe6\u0006*I\u0002";
      e[118] = "gKedeP7O<<TŸ^@4~3Y\"E<85)b\u0013&;9\u0012'F%tT\u0013,C=heI\"\u0013k\u0004i\u00164P6y)O'MZm=\u00153Y`yhG;)";
      e[119] = "\u0013kb\u001fJqJ?o\u001bwΚv7~\u001dG-\u00192a\u001e\u0014\u001dKkk\t\u001b`\u000b2x\u0014w I>x\u001c\n`\u0010-epI\u007f\u0014kj\u000b\u0019{J1\u0001";
      e[120] = "XX\f\"\u001b\u0007\u0018\u0014\u0010>|ϵ%T\u00069\u001c\u0012W\u0014J%\u0000";
      e[121] = "V\u000f_\u001b\"z\u0006\u000b\u0006C\u0013źoP_\u0011jo\u0012\u0010\u0006\u0002w";
      e[122] = "L:\u0006n\u0005bX7\u0007\u0005\u001ac[<\u000ei(7\u0018cY9\u007fgI&\u000eu\u0003bA`\b\u0005";
      e[123] = "pD[,`{)\u0010V(]ϓ\u0015\u0012V9:gi\u0017^\u007f<\u0017|\u0015B$-ky\u001d\u0004\"]+/\u0007\u0007.fnz\u0004HC2x/\u0012\u0001$=/%\u00108'=|vD\u0001$6lm{W<2).\u000bY&$j\u0015\u0018U*!hdJG9g\u0017~\u001dW('{j\u0010VC";
      e[124] = "\u0012\u001b!\u001cCJSA \u0011;\u001e\u0006VK\u001a]\u001d\u0006PJ\u000bR\r\u0006*h\u0011DA\u0011\u0013w\u001c\u0006\u001ak";
      e[125] = ">\fn-q!|\u0012{\u0010g1-\rlG0k{R\u0000nl>}\u0011q,r+";
      e[126] = "9i\u001d_`VimD\u0007QР\u0000bLE6_|gD\u00030/<1^\u0000<\u0014yd]OQ\u0012?a[S,RfrF?l\u0010jrNB,Iyo\"T7@kqN@:A\u0000";
      e[127] = "ffX;pDb%M}\u0002Q}gHhxS\u001a#Uc=TasQ=g?ffX;pDb%M}\u0002";
      e[128] = "nG>iWn7\u00133mjʠ\u000b\u001b\"kZ2d\u001e=h\t\u00025\u001a?9\u0001ye\u001eacjke\u0002:v\u0016nmD<\u0006";
      e[129] = "\u000b-P\u0003=H\u000fnEEOCwk\u0000S6_\n+Y@+3";
      e[130] = "\u001d\u00133!\u0001x\u000fWn+1&\u0002V>\"]\u0014V\u0010dz\bCR\u00154<]>\u0012L'!1~P@')L>\tS:E";
      e[131] = "\u001cX&JspL\\\u007f\u0012Bc%\u0006\u007f@\"y_\nc@'\t\u0019\\sJ2s\u0015@sOB";
      e[132] = "Y7p8K\u007f\t3)`zв`k-:Em\u001b;)d\u001f";
      e[133] = ")?c\u0017.kpkn\u0013\u0013ҰL<:\u0004,jwyo\u0007c\u0007vrj\u001f\u007f6,|:I\u0013n\"zg\bok*<ax";
      e[134] = ":)a58\u0015<<teB\u000ex<b3$\u0019Y'}3\u0007\u0004a\"y%BZc6b#8\\<%}^";
      e[135] = "\\\b^\\E1_TZR~pK\u0011<B\u0002`FmY\u001c\u0014rJ\u0010\u0019E\u0007o&\u0004\r\u001f\u0013{\u001c\u0010XM\u001b\u000b";
      e[136] = "\u000e,4\"\f&\rv>rm}\u0001i$,\u0001OW+xvP\u0018Q*.2\u0001e\u0011s=/m";
      e[137] = "gKhv\u0014Ac\b}0f^v^{LXXy\u000fl7\b\\'U\u00070\u001dU!B|4^@g0";
      e[138] = "tb9dVj$f`<g\u038dM<<xX~vyi{\u0017\u0013p?l}\u000bn0f\u007f`g.rj\u007fh\u001an+yb\u0004\fu\"k|h\u0018x#\u0000";
      e[139] = "O\u0018r1\u00111\u001f\u001c+i ңv@,>\u0018w\rE!iMH\u001f\u0013q<Pr\u000bF#4 ";
      e[140] = "4\u0010B\u0001\u0004V7\u001bR\u001a;\u00011\u001dM\u000elVoM\u0014S;\u000b0\u001bJ]\u0002\b;\u000bQ";
      e[141] = "MT\u0014f\u001e\u001dN\u000e\u001e6\u007fFB\u0011\u0004h\u0013t\u0014SX2C#\u0012R\u000ev\u0013^R\u000b\u001dk\u007f";
      e[142] = "baL\u00035\u00072e\u0015[\u0004Ə[=\u0011\u0001;\u0015 m\u0015_a~";
      e[143] = "\u000btFb\u0017qJ.Goo%\u001f9;o\u0013+\u000e4vj\u0010'Bu\u0019o\u000f$\u0011E";
      e[144] = "i\u0005p6\\/8\u001b\u007fx!*o\u001dN/],~\u0000s.ZEk\u000fn/Q9n\u0007()!,l\u001bs8])d]uH[58\u000b.3\u001d\"{[\u0014";
      e[145] = "!WPMc=%\u0014E\u000b\u0011,4G\\\bx<1W?Is$bGD\u0019wz8,C\f~|/WGOk:]";
      e[146] = "`DNr\u000fM!U\u001c$v\u0014=VB{\u001a&i\u0017\u0019#Jq0I\u0012w\u0012\u00129QImvLo@[p\u000b\f6SF\u001c";
      e[147] = "&HX\u0014^mvL\u0001Loɏ\u001f\u0017X\u001e\u0016xbW\u0001\r\u000b";
      e[148] = "2[\n_\u0013<&V\u000b4\f=%]\u0002X>if\u0002Z\u000bilcAZYR)6B\u00154";
      e[149] = "\tbnH<eYf7\u0010\rҟ0=nBtpM}7Qi";
      e[150] = "X\u0001z;\"X\u0006\b:kHDUj+o8AC\u0018vd,\u0010";
      e[151] = "MQ\\<jS\u001dU\u0005d[HtP\u001c1k\u001a\u001bU\u000328*I\f\t%7W\tU\u001a8[\u0017KY\u001a0&W\u0012J\u0007\\eH\u0016\f\b'5LHVc";
      e[152] = "%/'o?H8(4sNX9=\b~1#i~3n\"^)' sNJ=}4gt^h/<\u0017";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4]);
            e[var4] = var5;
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
      } else {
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
   }

   private static Field k(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = f[var4];
         int var7 = var6.indexOf(8);
         Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = e(var12, var10, var11);
            if (var13 != null) {
               e[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = f(var14[var15], var10, var11);
                  if (var13 != null) {
                     e[var4] = var13;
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
               var12 = j(1237554207287895L, 0L);
            }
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
      } else {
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
   }

   private static Method l(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = f[var4];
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
               e[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = j(1237554207287895L, 0L);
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
                     e[var4] = var19;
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
               var23 = j(1237554207287895L, 0L);
            }
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 245 && var8 != 193 && var8 != 'G' && var8 != 'w') {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 248) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 222) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 245) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 193) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'G') {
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

   private static Object c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = c(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_89894F" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
